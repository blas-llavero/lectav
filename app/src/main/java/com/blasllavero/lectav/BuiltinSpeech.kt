// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.content.Context
import java.io.File
import java.util.zip.ZipInputStream

/** No service, external app or network. A versioned directory separates the
 * built-in dictionaries from data downloaded by the optional neural engine. */
internal object BuiltinSpeech {
    val languages = "ca es en fr pt de ar hi zh ja it nl pl ru tr ro sv el uk ko".split(" ")
    fun supports(id: String) = id.endsWith("-basicA") || id.endsWith("-basicB")
    fun pair(code: String) = listOf("$code-basicA", "$code-basicB")

    private external fun render(root: String, voice: String, utf8: ByteArray): ByteArray?
    private val loaded by lazy { System.loadLibrary("lectavvoice") }
    private var ready: File? = null

    @Synchronized fun prepare(context: Context): File {
        ready?.let { return it }
        val parent = context.noBackupFilesDir
        val root = File(parent, "lectav-voice-1.52.0-v2")
        if (!File(root, "espeak-ng-data/phontab").isFile) {
            val tmp = File(parent, root.name + ".tmp")
            tmp.deleteRecursively()
            check(tmp.mkdirs())
            try {
                ZipInputStream(context.assets.open("lectav-voices.zip").buffered()).use { zip ->
                    while (true) {
                        val entry = zip.nextEntry ?: break
                        if (entry.isDirectory) continue
                        val file = File(tmp, entry.name).canonicalFile
                        require(file.toPath().startsWith(tmp.canonicalFile.toPath()))
                        file.parentFile?.mkdirs()
                        file.outputStream().buffered().use { zip.copyTo(it) }
                    }
                }
                check(File(tmp,"espeak-ng-data/phontab").length() > 0)
                root.deleteRecursively()
                check(tmp.renameTo(root))
            } finally { tmp.deleteRecursively() }
        }
        loaded
        ready = root
        return root
    }

    @Synchronized fun pcm(context: Context, id: String, text: String): ByteArray {
        val code = id.substringBefore('-')
        require(code in languages && id in pair(code))
        val lang = if (code == "zh") "cmn" else code
        val variant = if (id.endsWith("A")) "+f3" else "+m3"
        return checkNotNull(render(prepare(context).absolutePath, lang + variant,
            (text.replace('\u0000',' ') + '\u0000').toByteArray(Charsets.UTF_8))) {
            "eSpeak NG: $lang"
        }
    }
}
