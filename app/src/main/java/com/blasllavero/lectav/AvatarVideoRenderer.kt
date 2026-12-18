/*
 * LECTAV — offline 2D speaking-avatar video encoder.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 *
 * Android's on-device MediaCodec, EGL and MediaMuxer require no remote service.
 * Animation is driven by the actual WAV amplitude (not phoneme-accurate).
 */
package com.blasllavero.lectav

import android.content.Context
import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaExtractor
import android.media.MediaFormat
import android.media.MediaMuxer
import android.net.Uri
import android.opengl.EGL14
import android.opengl.EGLConfig
import android.opengl.EGLContext
import android.opengl.EGLExt
import android.opengl.EGLDisplay
import android.opengl.EGLSurface
import android.opengl.GLES20
import android.view.Surface
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.UUID
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

internal object AvatarVideoRenderer {
    private const val WIDTH = 640
    private const val HEIGHT = 368
    private const val FPS = 10
    // A teaching session may legitimately contain more than 15 minutes
    // of narration. Android's encoder has no fixed 900-second MP4 limit.
    // Keep a practical upper bound and the existing 100 MiB WAV safeguard.
    private const val MAX_VIDEO_SECONDS = 3600L

    internal fun supportsDuration(durationUs:Long):Boolean =
        durationUs in 100_000L..(MAX_VIDEO_SECONDS * 1_000_000L)

    private data class Wav(val pcm: ByteArray, val rate: Int) {
        val durationUs: Long get() = pcm.size.toLong() * 1_000_000L / (2L * rate)
        fun mouthAt(timeUs: Long): Float {
            val center = (timeUs * rate / 1_000_000L).toInt().coerceIn(0, pcm.size / 2)
            val lo = (center - rate / 24).coerceAtLeast(0)
            val hi = (center + rate / 24).coerceAtMost(pcm.size / 2)
            if (hi <= lo) return 0f
            var peak = 0
            var n = lo
            while (n < hi) {
                val j = n * 2
                val value = ((pcm[j + 1].toInt() shl 8) or
                    (pcm[j].toInt() and 255)).toShort().toInt()
                peak = maxOf(peak, abs(value))
                n += 80
            }
            return (peak / 12500f).coerceIn(0.06f, 0.85f)
        }
    }

    private fun readWav(ctx: Context, uri: String): Wav {
        // EmbeddedSpeech produces PCM16 mono RIFF with the standard 44-byte header.
        val bytes = ctx.contentResolver.openInputStream(Uri.parse(uri))
            ?.use { input ->
                val out = java.io.ByteArrayOutputStream()
                val block = ByteArray(32768)
                while (true) {
                    val count = input.read(block)
                    if (count < 0) break
                    check(out.size() + count <= 100 * 1024 * 1024) {
                        "L'àudio supera el límit local del motor d'avatar."
                    }
                    out.write(block, 0, count)
                }
                out.toByteArray()
            } ?: error("No es pot llegir el WAV de la sessió.")
        require(bytes.size > 44 && String(bytes, 0, 4, Charsets.US_ASCII) == "RIFF" &&
            String(bytes, 8, 4, Charsets.US_ASCII) == "WAVE" &&
            String(bytes, 12, 4, Charsets.US_ASCII) == "fmt " &&
            String(bytes, 36, 4, Charsets.US_ASCII) == "data") {
            "El motor d'avatar necessita el WAV PCM de LECTAV."
        }
        val bb = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
        val rate = bb.getInt(24)
        require(bb.getShort(20).toInt() == 1 && bb.getShort(22).toInt() == 1 &&
            bb.getShort(34).toInt() == 16 && rate in 8000..48000) {
            "Format WAV incompatible."
        }
        val size = bb.getInt(40)
        require(size > 0 && size % 2 == 0 && size <= bytes.size - 44)
        return Wav(bytes.copyOfRange(44, 44 + size), rate).also {
            require(supportsDuration(it.durationUs)) {
                "La durada de l'àudio d'avatar ha d'estar entre 0,1 segons i 60 minuts."
            }
        }
    }

    private data class Sample(val data: ByteArray, val pts: Long, val flags: Int)

    private fun encodeAudio(wav: Wav, checkpoint: () -> Unit): Pair<MediaFormat, List<Sample>> {
        val format = MediaFormat.createAudioFormat(MediaFormat.MIMETYPE_AUDIO_AAC, wav.rate, 1)
        format.setInteger(MediaFormat.KEY_AAC_PROFILE,
            MediaCodecInfo.CodecProfileLevel.AACObjectLC)
        format.setInteger(MediaFormat.KEY_BIT_RATE, 64000)
        format.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 16384)
        val codec = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_AUDIO_AAC)
        val packets = ArrayList<Sample>()
        try {
            codec.configure(format, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
            codec.start()
            var offset = 0
            var eof = false
            var finished = false
            var outputFormat: MediaFormat? = null
            val info = MediaCodec.BufferInfo()
            var noProgress = 0
            while (!finished) {
                checkpoint()
                if (!eof) {
                    val i = codec.dequeueInputBuffer(10000)
                    if (i >= 0) {
                        val input = codec.getInputBuffer(i) ?: error("AAC input absent.")
                        input.clear()
                        val size = minOf(input.remaining(), wav.pcm.size - offset)
                        if (size > 0) input.put(wav.pcm, offset, size)
                        val pts = offset.toLong() * 1_000_000L / (wav.rate * 2L)
                        codec.queueInputBuffer(i, 0, size, pts,
                            if (size == 0) MediaCodec.BUFFER_FLAG_END_OF_STREAM else 0)
                        offset += size
                        if (size == 0) eof = true
                    }
                }
                when (val i = codec.dequeueOutputBuffer(info, 10000)) {
                    MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> outputFormat = codec.outputFormat
                    MediaCodec.INFO_TRY_AGAIN_LATER -> {
                        if (++noProgress > 2000) error("El codificador AAC no respon.")
                    }
                    else -> if (i >= 0) {
                        noProgress = 0
                        if (info.size > 0 && info.flags and
                            MediaCodec.BUFFER_FLAG_CODEC_CONFIG == 0) {
                            val output = codec.getOutputBuffer(i) ?: error("AAC output absent.")
                            output.position(info.offset)
                            output.limit(info.offset + info.size)
                            val bytes = ByteArray(info.size)
                            output.get(bytes)
                            packets.add(Sample(bytes, info.presentationTimeUs, info.flags))
                        }
                        finished = info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0
                        codec.releaseOutputBuffer(i, false)
                    }
                }
            }
            return (outputFormat ?: error("Sense format AAC.")) to packets
        } finally {
            runCatching { codec.stop() }
            codec.release()
        }
    }

    private class GlAvatar(private val surface: Surface) : AutoCloseable {
        private val display: EGLDisplay = EGL14.eglGetDisplay(EGL14.EGL_DEFAULT_DISPLAY)
        private val context: EGLContext
        private val eglSurface: EGLSurface
        private val program: Int
        private val position: Int
        private val color: Int

        init {
            check(display != EGL14.EGL_NO_DISPLAY && EGL14.eglInitialize(
                display, IntArray(2), 0, IntArray(2), 0))
            val configAttrs = intArrayOf(
                EGL14.EGL_RED_SIZE, 8, EGL14.EGL_GREEN_SIZE, 8,
                EGL14.EGL_BLUE_SIZE, 8, EGL14.EGL_RENDERABLE_TYPE, 4,
                0x3142, 1, EGL14.EGL_NONE
            )
            val configs = arrayOfNulls<EGLConfig>(1)
            val num = IntArray(1)
            check(EGL14.eglChooseConfig(display, configAttrs, 0, configs, 0, 1,
                num, 0) && num[0] > 0)
            val cfg = requireNotNull(configs[0])
            context = EGL14.eglCreateContext(display, cfg, EGL14.EGL_NO_CONTEXT,
                intArrayOf(EGL14.EGL_CONTEXT_CLIENT_VERSION, 2, EGL14.EGL_NONE), 0)
            check(context != EGL14.EGL_NO_CONTEXT)
            eglSurface = EGL14.eglCreateWindowSurface(display, cfg, surface,
                intArrayOf(EGL14.EGL_NONE), 0)
            check(eglSurface != EGL14.EGL_NO_SURFACE &&
                EGL14.eglMakeCurrent(display, eglSurface, eglSurface, context))
            val vs = shader(GLES20.GL_VERTEX_SHADER,
                "attribute vec2 p; void main(){gl_Position=vec4(p,0.0,1.0);}")
            val fs = shader(GLES20.GL_FRAGMENT_SHADER,
                "precision mediump float; uniform vec4 c; void main(){gl_FragColor=c;}")
            program = GLES20.glCreateProgram()
            GLES20.glAttachShader(program, vs)
            GLES20.glAttachShader(program, fs)
            GLES20.glLinkProgram(program)
            val status = IntArray(1)
            GLES20.glGetProgramiv(program, GLES20.GL_LINK_STATUS, status, 0)
            check(status[0] == GLES20.GL_TRUE) { "Avatar GL link failed." }
            GLES20.glDeleteShader(vs)
            GLES20.glDeleteShader(fs)
            position = GLES20.glGetAttribLocation(program, "p")
            color = GLES20.glGetUniformLocation(program, "c")
        }
        private fun shader(type: Int, code: String): Int {
            val sh = GLES20.glCreateShader(type)
            GLES20.glShaderSource(sh, code)
            GLES20.glCompileShader(sh)
            val ok = IntArray(1)
            GLES20.glGetShaderiv(sh, GLES20.GL_COMPILE_STATUS, ok, 0)
            check(ok[0] == GLES20.GL_TRUE) { "Avatar GL shader failed." }
            return sh
        }
        private fun ellipse(x: Float, y: Float, rx: Float, ry: Float,
            red: Float, green: Float, blue: Float) {
            val verts = FloatArray(2 * 34)
            verts[0] = x; verts[1] = y
            for (i in 0..32) {
                val t = (i * 2.0 * PI / 32.0)
                verts[(i + 1) * 2] = x + (cos(t) * rx).toFloat()
                verts[(i + 1) * 2 + 1] = y + (sin(t) * ry).toFloat()
            }
            val buffer = ByteBuffer.allocateDirect(verts.size * 4)
                .order(ByteOrder.nativeOrder()).asFloatBuffer()
            buffer.put(verts).position(0)
            GLES20.glUniform4f(color, red, green, blue, 1f)
            GLES20.glEnableVertexAttribArray(position)
            GLES20.glVertexAttribPointer(position, 2, GLES20.GL_FLOAT,
                false, 0, buffer)
            GLES20.glDrawArrays(GLES20.GL_TRIANGLE_FAN, 0, 34)
            GLES20.glDisableVertexAttribArray(position)
        }
        fun draw(mouth: Float, timeUs: Long) {
            check(EGL14.eglMakeCurrent(display, eglSurface, eglSurface, context))
            GLES20.glViewport(0, 0, WIDTH, HEIGHT)
            GLES20.glClearColor(0.06f, 0.10f, 0.18f, 1f)
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT)
            GLES20.glUseProgram(program)
            // Purpose-built geometric avatar; mouth reacts to actual voice amplitude.
            ellipse(0f, -0.91f, 0.53f, 0.64f, 0.21f, 0.38f, 0.69f)
            ellipse(0f, 0.10f, 0.39f, 0.67f, 0.94f, 0.70f, 0.54f)
            ellipse(0f, 0.58f, 0.41f, 0.25f, 0.14f, 0.12f, 0.20f)
            ellipse(-0.15f, 0.17f, 0.054f, 0.052f, 1f, 1f, 1f)
            ellipse(0.15f, 0.17f, 0.054f, 0.052f, 1f, 1f, 1f)
            ellipse(-0.15f, 0.17f, 0.023f, 0.029f, 0.12f, 0.16f, 0.24f)
            ellipse(0.15f, 0.17f, 0.023f, 0.029f, 0.12f, 0.16f, 0.24f)
            ellipse(0f, -0.18f, 0.10f, 0.012f, 0.75f, 0.47f, 0.34f)
            ellipse(0f, -0.37f, 0.16f, 0.025f + 0.12f * mouth,
                0.36f, 0.10f, 0.14f)
            EGLExt.eglPresentationTimeANDROID(display, eglSurface, timeUs * 1000L)
            check(EGL14.eglSwapBuffers(display, eglSurface)) {
                "No s'ha pogut codificar un fotograma de l'avatar."
            }
        }
        override fun close() {
            GLES20.glDeleteProgram(program)
            EGL14.eglMakeCurrent(display, EGL14.EGL_NO_SURFACE,
                EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT)
            EGL14.eglDestroySurface(display, eglSurface)
            EGL14.eglDestroyContext(display, context)
            EGL14.eglTerminate(display)
            surface.release()
        }
    }

    suspend fun render(context: Context, wavUri: String,
        onProgress: (Float) -> Unit = {}): String =
        withContext(Dispatchers.IO) {
            val wav = readWav(context, wavUri)
            currentCoroutineContext().ensureActive()
            val coroutine = currentCoroutineContext()
            val (aacFormat, audioPackets) = encodeAudio(wav) { coroutine.ensureActive() }
            val dir = File(context.filesDir, "generated")
            check(dir.isDirectory || dir.mkdirs())
            val file = File(dir, "avatar_" + UUID.randomUUID() + ".mp4")
            val videoFormat = MediaFormat.createVideoFormat(
                MediaFormat.MIMETYPE_VIDEO_AVC, WIDTH, HEIGHT)
            videoFormat.setInteger(MediaFormat.KEY_COLOR_FORMAT,
                MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface)
            videoFormat.setInteger(MediaFormat.KEY_BIT_RATE, 650000)
            videoFormat.setInteger(MediaFormat.KEY_FRAME_RATE, FPS)
            videoFormat.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 2)
            val encoder = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_VIDEO_AVC)
            var gl: GlAvatar? = null
            var muxer: MediaMuxer? = null
            try {
                encoder.configure(videoFormat, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
                val input = encoder.createInputSurface()
                gl = GlAvatar(input)
                encoder.start()
                muxer = MediaMuxer(file.absolutePath,
                    MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4)
                val audioTrack = muxer.addTrack(aacFormat)
                var videoTrack = -1
                var started = false
                val info = MediaCodec.BufferInfo()
                var end = false
                var misses = 0
                fun drain(wait: Boolean) {
                    while (true) {
                        val i = encoder.dequeueOutputBuffer(info, if(wait) 10000 else 0)
                        when(i) {
                            MediaCodec.INFO_TRY_AGAIN_LATER -> {
                                if (wait && ++misses > 2000) {
                                    error("El codificador de vídeo no respon.")
                                }
                                return
                            }
                            MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> {
                                check(!started)
                                videoTrack = muxer!!.addTrack(encoder.outputFormat)
                                muxer!!.start()
                                started = true
                                for (packet in audioPackets) {
                                    val b = ByteBuffer.wrap(packet.data)
                                    val bi = MediaCodec.BufferInfo().apply {
                                        set(0, packet.data.size, packet.pts, packet.flags)
                                    }
                                    muxer!!.writeSampleData(audioTrack, b, bi)
                                }
                            }
                            else -> if(i >= 0) {
                                misses = 0
                                if (info.size > 0 && info.flags and
                                    MediaCodec.BUFFER_FLAG_CODEC_CONFIG == 0) {
                                    check(started && videoTrack >= 0)
                                    val output = encoder.getOutputBuffer(i)
                                        ?: error("No hi ha sortida de vídeo.")
                                    output.position(info.offset)
                                    output.limit(info.offset + info.size)
                                    muxer!!.writeSampleData(videoTrack, output, info)
                                }
                                end = info.flags and
                                    MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0
                                encoder.releaseOutputBuffer(i, false)
                                if(end) return
                            }
                        }
                    }
                }
                val frames = ((wav.durationUs * FPS + 999_999) / 1_000_000)
                    .toInt().coerceAtLeast(1)
                for (frame in 0 until frames) {
                    currentCoroutineContext().ensureActive()
                    val timeUs = frame.toLong() * 1_000_000L / FPS
                    gl.draw(wav.mouthAt(timeUs), timeUs)
                    drain(false)
                    // Throttle feedback to avoid flooding Compose while
                    // rendering tens of thousands of actual video frames.
                    if(frame % maxOf(FPS * 5,1) == 0) {
                        onProgress((frame + 1).toFloat() / frames)
                    }
                }
                encoder.signalEndOfInputStream()
                while(!end) {
                    currentCoroutineContext().ensureActive()
                    drain(true)
                }
                check(started && file.length() > 4096L)
                onProgress(0.98f)
                muxer.stop()
                muxer.release()
                muxer = null
                gl.close()
                gl = null
                val extractor = MediaExtractor()
                try {
                    extractor.setDataSource(file.absolutePath)
                    val types=(0 until extractor.trackCount).map {
                        extractor.getTrackFormat(it).getString(MediaFormat.KEY_MIME).orEmpty()
                    }
                    check(types.any { it.startsWith("video/") } &&
                        types.any { it.startsWith("audio/") }) {
                        "L'avatar MP4 no conté àudio i vídeo verificables."
                    }
                } finally {
                    extractor.release()
                }
                onProgress(1f)
                FileProvider.getUriForFile(context,
                    context.packageName + ".files", file).toString()
            } catch (e: Exception) {
                file.delete()
                throw e
            } finally {
                runCatching { gl?.close() }
                runCatching { muxer?.stop() }
                runCatching { muxer?.release() }
                runCatching { encoder.stop() }
                encoder.release()
            }
        }
}
