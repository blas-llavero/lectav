/*
 * LECTAV — public Downloads/Lectav exports without broad storage access.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.Manifest
import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.ContextCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.security.MessageDigest
import kotlin.coroutines.coroutineContext

/**
 * Export to Download/Lectav (visible in Files) by default. Android 10+
 * supports app-owned entries in MediaStore.Downloads without broad storage
 * permissions. Android 8/9 requires the legacy write permission.
 * Each file is verified and never replaces an existing different file.
 */
internal object PublicDownloadsStore {
    private const val ROOT_NAME = "Lectav"
    private const val MARKER_NAME = "LECTAV_INFO.txt"
    private const val MAX_REVISIONS = 99
    private val markerContent = (
        "LECTAV - generated educational materials\n" +
        "This public Download/Lectav folder is independent of the installed app.\n" +
        "Do not delete this folder when uninstalling or upgrading LECTAV.\n" +
        "Files are organized by pathway, course, subject, term, unit and session.\n" +
        "After reinstalling LECTAV: My courses > Import all courses from a folder > select Download/Lectav.\n" +
        "The app's internal preferences, quizzes and unsaved temporary drafts are not preserved by uninstalling.\n"
    ).toByteArray(Charsets.UTF_8)

    fun root(): File = File(
        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
        ROOT_NAME
    )

    fun displayPath(segments: List<String>): String =
        root().absolutePath + if (segments.isEmpty()) "" else "/" + segments.joinToString("/")

    private fun relativePath(segments: List<String>): String =
        Environment.DIRECTORY_DOWNLOADS + "/" + ROOT_NAME + "/" +
            if(segments.isEmpty()) "" else segments.joinToString("/") + "/"

    private fun safeFileName(raw: String): String {
        val ext = raw.substringAfterLast('.', "").lowercase()
        require(ext in setOf("pdf", "wav", "mp3", "mp4", "json")) { "Unsupported export file type." }
        val stem = raw.substringBeforeLast('.', raw).trim()
            .replace(Regex("""[\\/:*?"<>|\u0000-\u001F]"""), "_")
            .replace(Regex("""\s+"""), "_").trim('.', '_', ' ').take(120)
            .ifBlank { "Material" }
        return "$stem.$ext"
    }

    private fun checkLegacyPermission(ctx: Context) {
        if(Build.VERSION.SDK_INT <= Build.VERSION_CODES.P &&
            ContextCompat.checkSelfPermission(
                ctx, Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) != PackageManager.PERMISSION_GRANTED) {
            throw IOException("Allow storage access to save materials in Download/Lectav.")
        }
    }

    /**
     * Make the user-visible directory on startup. Android scoped storage
     * cannot reliably create empty public directories using File.mkdirs().
     * If needed, a small explanatory MediaStore download materializes it.
     */
    suspend fun ensureRoot(ctx: Context) = withContext(Dispatchers.IO) {
        if(root().isDirectory) return@withContext
        if(Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            checkLegacyPermission(ctx)
            check(root().isDirectory || root().mkdirs()) {
                "Could not create Download/Lectav."
            }
        } else {
            val collection=MediaStore.Downloads.getContentUri(
                MediaStore.VOLUME_EXTERNAL_PRIMARY
            )
            if(ownDownloads(ctx,collection,MARKER_NAME,relativePath(emptyList())).isNotEmpty())
                return@withContext
            val values=ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME,MARKER_NAME)
                put(MediaStore.MediaColumns.MIME_TYPE,"text/plain")
                put(MediaStore.MediaColumns.RELATIVE_PATH,relativePath(emptyList()))
                put(MediaStore.MediaColumns.IS_PENDING,1)
            }
            val uri=ctx.contentResolver.insert(collection,values)
                ?:throw IOException("Cannot initialize the public LECTAV folder.")
            var done=false
            try {
                ctx.contentResolver.openOutputStream(uri,"w")?.use { output ->
                    output.write(markerContent)
                    output.flush()
                } ?:throw IOException("Cannot write the LECTAV folder marker.")
                check(ctx.contentResolver.update(uri,ContentValues().apply {
                    put(MediaStore.MediaColumns.IS_PENDING,0)
                },null,null)>0) { "Cannot publish the LECTAV folder marker." }
                done=true
            } finally {
                if(!done)ctx.contentResolver.delete(uri,null,null)
            }
        }
    }

    private fun ownDownloads(ctx: Context, collection: Uri, name: String,
        relative: String): List<Uri> {
        val result=mutableListOf<Uri>()
        ctx.contentResolver.query(
            collection,
            arrayOf(MediaStore.MediaColumns._ID),
            "${MediaStore.MediaColumns.DISPLAY_NAME}=? AND ${MediaStore.MediaColumns.RELATIVE_PATH}=?",
            arrayOf(name,relative),null
        )?.use { cursor ->
            while(cursor.moveToNext()) {
                result.add(ContentUris.withAppendedId(collection,cursor.getLong(0)))
            }
        }
        return result
    }

    /**
     * Normalize paths created by previous versions to today's language-aware
     * folder hierarchy. Never change the stored internal course identifiers.
     */
    private fun normalizedSegments(ctx:Context,relative:String):List<String>? {
        val parts=relative.trim('/').split('/').filter { it.isNotBlank() }
        if(parts.size<4 || parts[0]!=Environment.DIRECTORY_DOWNLOADS ||
            parts[1]!=ROOT_NAME || parts[2] !in setOf("ESO","Batxillerat"))
            return null
        if(parts.any { it=="." || it==".." || it.contains('\\') })return null
        val pathway=parts[2]
        val gradeAliases=if(pathway=="ESO") mapOf(
            "eso1" to "1er","eso2" to "2on",
            "eso3" to "3er","eso4" to "4rt"
        ) else mapOf("batx1" to "1er","batx2" to "2on")
        val normalizedGrade=gradeAliases[parts[3]] ?: parts[3]
        val termPattern=Regex("""^(?:Trimester|Trimestre|الفصل|तिमाही|学期)_([123])$""")
        val remaining=parts.drop(4).map { segment ->
            val term=termPattern.matchEntire(segment)?.groupValues?.get(1)?.toIntOrNull()
            if(term!=null) AutomaticExportFolder.termFolder(ctx,term) else segment
        }
        val destination=listOf(pathway,normalizedGrade)+remaining
        return if(destination==parts.drop(2))null else destination
    }

    /**
     * Copy old grade/term paths to localized folders on startup. A checksum
     * check reuses identical files on subsequent runs; originals are retained.
     * This includes trimester index PDFs not indexed by MaterialLibrary.
     */
    suspend fun migrateLegacyGradeFolders(ctx:Context) = withContext(Dispatchers.IO) {
        suspend fun migrate(uri:Uri,name:String,mime:String,relative:String) {
            val destination=normalizedSegments(ctx,relative) ?: return
            val extension=name.substringAfterLast('.', "").lowercase()
            if(extension !in setOf("pdf","wav","mp3","mp4"))return
            export(ctx,uri,name,mime.ifBlank {
                if(extension=="pdf")"application/pdf" else "application/octet-stream"
            },destination)
        }
        if(Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            checkLegacyPermission(ctx)
            for(pathway in listOf("ESO","Batxillerat")) {
                val dir=File(root(),pathway)
                if(!dir.isDirectory)continue
                dir.walkTopDown().filter { it.isFile }.take(1000).forEach { file ->
                    coroutineContext.ensureActive()
                    val sub=file.parentFile?.relativeTo(root())
                        ?.invariantSeparatorsPath.orEmpty()
                    migrate(Uri.fromFile(file),file.name,"",
                        "${Environment.DIRECTORY_DOWNLOADS}/$ROOT_NAME/$sub/")
                }
            }
        } else {
            val collection=MediaStore.Downloads.getContentUri(
                MediaStore.VOLUME_EXTERNAL_PRIMARY
            )
            val prefix="${Environment.DIRECTORY_DOWNLOADS}/$ROOT_NAME/"
            val records=mutableListOf<Triple<Uri,Pair<String,String>,String>>()
            ctx.contentResolver.query(collection,arrayOf(
                MediaStore.MediaColumns._ID,
                MediaStore.MediaColumns.DISPLAY_NAME,
                MediaStore.MediaColumns.MIME_TYPE,
                MediaStore.MediaColumns.RELATIVE_PATH
            ),"${MediaStore.MediaColumns.RELATIVE_PATH} LIKE ?",
                arrayOf("$prefix%"),null)?.use { cursor ->
                while(cursor.moveToNext() && records.size<1000) {
                    records.add(Triple(
                        ContentUris.withAppendedId(collection,cursor.getLong(0)),
                        cursor.getString(1).orEmpty() to cursor.getString(2).orEmpty(),
                        cursor.getString(3).orEmpty()
                    ))
                }
            }
            for((uri,metadata,relative) in records) {
                coroutineContext.ensureActive()
                migrate(uri,metadata.first,metadata.second,relative)
            }
        }
    }

    fun hasOutdatedExportPath(ctx:Context,uri:Uri):Boolean {
        if(Build.VERSION.SDK_INT < Build.VERSION_CODES.Q || uri.scheme!="content")
            return false
        return runCatching {
            ctx.contentResolver.query(uri,
                arrayOf(MediaStore.MediaColumns.RELATIVE_PATH),
                null,null,null)?.use { cursor ->
                    cursor.moveToFirst() && normalizedSegments(ctx,
                        cursor.getString(0).orEmpty())!=null
                } ?: false
        }.getOrDefault(false)
    }

    private fun openSource(ctx:Context,uri:Uri): InputStream =
        if(uri.scheme=="file") File(uri.path
            ?:throw IOException("Source file path is missing.")).inputStream()
        else ctx.contentResolver.openInputStream(uri)
            ?:throw IOException("Cannot read the generated material.")

    private suspend fun sha256(ctx:Context,uri:Uri): Pair<Long,ByteArray> {
        val digest=MessageDigest.getInstance("SHA-256")
        var size=0L
        openSource(ctx,uri).buffered().use { input ->
            val bytes=ByteArray(65536)
            while(true) {
                coroutineContext.ensureActive()
                val n=input.read(bytes)
                if(n<0)break
                digest.update(bytes,0,n)
                size+=n
            }
        }
        require(size>0L) { "Cannot export an empty file." }
        return size to digest.digest()
    }

    private suspend fun copySource(ctx:Context,source:Uri,target:Uri): Unit {
        openSource(ctx,source).buffered().use { input ->
            val output=ctx.contentResolver.openOutputStream(target,"w")
                ?:throw IOException("Cannot write to Download/Lectav.")
            output.buffered().use { outputStream ->
                val bytes=ByteArray(65536)
                while(true) {
                    coroutineContext.ensureActive()
                    val n=input.read(bytes)
                    if(n<0)break
                    outputStream.write(bytes,0,n)
                }
                outputStream.flush()
            }
        }
    }

    suspend fun export(ctx:Context,source:Uri,rawName:String,mime:String,
        segments:List<String>):Uri = withContext(Dispatchers.IO) {
        val name=safeFileName(rawName)
        val expected=sha256(ctx,source)
        if(Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            checkLegacyPermission(ctx)
            val dir=segments.fold(root()) { parent,segment -> File(parent,segment) }
            check(dir.isDirectory || dir.mkdirs()) { "Cannot create Download/Lectav folder." }
            val stem=name.substringBeforeLast('.')
            val ext=name.substringAfterLast('.')
            // A re-generated lesson might have a new TITLE but the same
            // session/type. Reuse an identical export regardless of its name.
            val slot=ExportDuplicateKeys.key(name)
            if(slot!=null) {
                for(candidate in dir.listFiles().orEmpty()) {
                    coroutineContext.ensureActive()
                    if(!candidate.isFile || candidate.length()!=expected.first ||
                        ExportDuplicateKeys.key(candidate.name)!=slot)continue
                    val digest=runCatching {
                        sha256(ctx,Uri.fromFile(candidate))
                    }.getOrNull()
                    if(digest!=null && digest.first==expected.first &&
                        digest.second.contentEquals(expected.second))
                        return@withContext Uri.fromFile(candidate)
                }
            }
            var revision=1
            var target=File(dir,name)
            while(target.exists()) {
                coroutineContext.ensureActive()
                if(target.isFile && sha256(ctx,Uri.fromFile(target)).let {
                    it.first==expected.first && it.second.contentEquals(expected.second)
                }) return@withContext Uri.fromFile(target)
                if(++revision>MAX_REVISIONS)throw IOException("Too many export revisions.")
                target=File(dir,"${stem}_revision_${revision}.${ext}")
            }
            val temp=File.createTempFile("lectav_",".part",dir)
            try {
                openSource(ctx,source).use { input ->
                    temp.outputStream().use { output -> input.copyTo(output) }
                }
                val verified=sha256(ctx,Uri.fromFile(temp))
                check(verified.first==expected.first &&
                    verified.second.contentEquals(expected.second)) {
                    "Export checksum mismatch."
                }
                check(temp.renameTo(target)) { "Cannot finish the export." }
                Uri.fromFile(target)
            } finally { temp.delete() }
        } else {
            val collection=MediaStore.Downloads.getContentUri(
                MediaStore.VOLUME_EXTERNAL_PRIMARY
            )
            val directory=relativePath(segments)
            val stem=name.substringBeforeLast('.')
            val ext=name.substringAfterLast('.')
            // MediaStore normally exposes the app-owned Downloads records.
            // Compare size first, then SHA-256, to avoid reading huge PDFs
            // needlessly. Never infer identity from a filename alone.
            val slot=ExportDuplicateKeys.key(name)
            if(slot!=null) {
                val columns=arrayOf(MediaStore.MediaColumns._ID,
                    MediaStore.MediaColumns.DISPLAY_NAME,
                    MediaStore.MediaColumns.SIZE)
                val possible=mutableListOf<Uri>()
                ctx.contentResolver.query(collection,columns,
                    "${MediaStore.MediaColumns.RELATIVE_PATH}=?",
                    arrayOf(directory),null)?.use { cursor ->
                    while(cursor.moveToNext() && possible.size<1000) {
                        val candidateName=cursor.getString(1).orEmpty()
                        val size=if(cursor.isNull(2)) -1L else cursor.getLong(2)
                        if(size==expected.first &&
                            ExportDuplicateKeys.key(candidateName)==slot) {
                            possible.add(ContentUris.withAppendedId(
                                collection,cursor.getLong(0)))
                        }
                    }
                }
                for(candidate in possible) {
                    coroutineContext.ensureActive()
                    val digest=runCatching { sha256(ctx,candidate) }.getOrNull()
                    if(digest!=null && digest.first==expected.first &&
                        digest.second.contentEquals(expected.second))
                        return@withContext candidate
                }
            }
            var revision=1
            var requestedName=name
            while(true) {
                coroutineContext.ensureActive()
                val candidates=ownDownloads(ctx,collection,requestedName,directory)
                if(candidates.isNotEmpty()) {
                    for(candidate in candidates) {
                        val same=runCatching {
                            val found=sha256(ctx,candidate)
                            found.first==expected.first &&
                                found.second.contentEquals(expected.second)
                        }.getOrDefault(false)
                        if(same)return@withContext candidate
                    }
                    if(++revision>MAX_REVISIONS)throw IOException("Too many export revisions.")
                    requestedName="${stem}_revision_${revision}.${ext}"
                    continue
                }
                val values=ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME,requestedName)
                    put(MediaStore.MediaColumns.MIME_TYPE,mime)
                    put(MediaStore.MediaColumns.RELATIVE_PATH,directory)
                    put(MediaStore.MediaColumns.IS_PENDING,1)
                }
                val target=ctx.contentResolver.insert(collection,values)
                    ?:throw IOException("Cannot create file in Download/Lectav.")
                var committed=false
                try {
                    copySource(ctx,source,target)
                    val verified=sha256(ctx,target)
                    check(verified.first==expected.first &&
                        verified.second.contentEquals(expected.second)) {
                        "The downloaded export failed SHA-256 verification."
                    }
                    check(ctx.contentResolver.update(target,ContentValues().apply {
                        put(MediaStore.MediaColumns.IS_PENDING,0)
                    },null,null)>0) { "Cannot publish the saved file." }
                    committed=true
                    return@withContext target
                } finally {
                    if(!committed)ctx.contentResolver.delete(target,null,null)
                }
            }
            @Suppress("UNREACHABLE_CODE")
            throw IOException("No export destination was created.")
        }
    }
}
