/*
 * LECTAV — verified automatic export to Android document tree folders.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.provider.MediaStore
import android.content.Intent
import android.net.Uri
import androidx.documentfile.provider.DocumentFile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import java.security.MessageDigest
import kotlin.coroutines.coroutineContext

/** SAF grants stay on the device: never put tree URIs in portable backups. */
internal object AutomaticExportFolder {
    private const val PREFS="lectav_automatic_export"
    private const val TREE="treeUri"
    private fun prefs(ctx: Context)=ctx.getSharedPreferences(PREFS,Context.MODE_PRIVATE)

    fun selectedTree(ctx: Context): Uri? {
        val raw=prefs(ctx).getString(TREE,"").orEmpty()
        if(raw.isBlank())return null
        val tree=Uri.parse(raw)
        return if(ctx.contentResolver.persistedUriPermissions.any {
            it.uri==tree && it.isReadPermission && it.isWritePermission
        }) tree else null
    }

    fun saveTree(ctx: Context,tree: Uri) {
        require(tree.scheme=="content") { "Choose a folder using the Android picker." }
        ctx.contentResolver.takePersistableUriPermission(tree,
            Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
        check(prefs(ctx).edit().putString(TREE,tree.toString()).commit())
    }

    fun clear(ctx:Context) {
        check(prefs(ctx).edit().remove(TREE).commit())
    }

    /** Public app-created downloads need no broad storage permission on Android 10+. */
    private const val PUBLIC_FOLDER = "Download/Lectav/"
    private fun publicRelativePath(parts:List<String>):String =
        PUBLIC_FOLDER + parts.joinToString("/") + "/"

    /** Verify content before publishing a visible download. */
    private suspend fun publishDownload(ctx:Context,source:Uri,
        relative:List<String>,fileName:String,mime:String):Uri {
        check(Build.VERSION.SDK_INT>=Build.VERSION_CODES.Q)
        val resolver=ctx.contentResolver
        val root=MediaStore.Downloads.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)
        val path=publicRelativePath(relative)
        val sourceHash=hash(ctx,source)
        val originalBase=fileName.substringBeforeLast('.',fileName)
        val ext=fileName.substringAfterLast('.', "").lowercase()
        var name=fileName
        var revision=2
        while(true) {
            coroutineContext.ensureActive()
            var identical:Uri?=null
            var conflicting=false
            resolver.query(root,arrayOf(MediaStore.MediaColumns._ID),
                "${MediaStore.MediaColumns.RELATIVE_PATH}=? AND ${MediaStore.MediaColumns.DISPLAY_NAME}=?",
                arrayOf(path,name),null)?.use { cursor ->
                while(cursor.moveToNext()) {
                    val candidate=android.content.ContentUris.withAppendedId(
                        root,cursor.getLong(0))
                    val candidateHash=runCatching { hash(ctx,candidate) }.getOrNull()
                    if(candidateHash!=null && candidateHash.first==sourceHash.first &&
                        candidateHash.second.contentEquals(sourceHash.second)) {
                        identical=candidate
                        break
                    }
                    conflicting=true
                }
            }
            if(identical!=null)return identical!!
            if(!conflicting)break
            require(revision<=99) { "Too many export revisions." }
            name=originalBase.take(80)+"_revision_"+revision+++"."+ext
        }
        val values=ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME,name)
            put(MediaStore.MediaColumns.MIME_TYPE,mime)
            put(MediaStore.MediaColumns.RELATIVE_PATH,path)
            put(MediaStore.MediaColumns.IS_PENDING,1)
        }
        val dest=resolver.insert(root,values)
            ?:throw IOException("Cannot create the LECTAV download file.")
        var committed=false
        try {
            val input=ctx.contentResolver.openInputStream(source)
                ?:throw IOException("Cannot open source material.")
            input.use { original ->
                resolver.openOutputStream(dest,"w")?.use { out ->
                    val bytes=ByteArray(65536)
                    while(true) {
                        coroutineContext.ensureActive()
                        val count=original.read(bytes)
                        if(count<0)break
                        out.write(bytes,0,count)
                    }
                    out.flush()
                } ?:throw IOException("Cannot write the downloaded file.")
            }
            val copied=hash(ctx,dest)
            check(copied.first==sourceHash.first &&
                copied.second.contentEquals(sourceHash.second)) {
                "Downloaded file failed SHA-256 verification."
            }
            val published=ContentValues().apply {
                put(MediaStore.MediaColumns.IS_PENDING,0)
            }
            check(resolver.update(dest,published,null,null)>0) {
                "Cannot publish the downloaded file."
            }
            committed=true
            return dest
        } finally {
            if(!committed)resolver.delete(dest,null,null)
        }
    }

    private fun safeSegment(input:String):String=input.trim()
        .replace(Regex("""[\\/:*?"<>|\u0000-\u001F]"""),"_")
        .replace(Regex("""\s+"""),"_")
        .trim('.', '_',' ').take(72).ifBlank{"Unspecified"}

    /** Localized labels are applied only to newly generated folder paths. */
    private fun termLabel(language:String):String=when(language) {
        "ca","es","pt" -> "Trimestre"
        "fr" -> "Trimestre"
        "de" -> "Trimester"
        "ar" -> "الفصل"
        "hi" -> "तिमाही"
        "zh" -> "学期"
        "ja" -> "学期"
        else -> "Term"
    }
    private fun sessionLabel(language:String):String=when(language) {
        "ca" -> "Sessio"
        "es" -> "Sesion"
        "fr" -> "Seance"
        "pt" -> "Sessao"
        "de" -> "Sitzung"
        "ar" -> "جلسة"
        "hi" -> "सत्र"
        "zh" -> "课时"
        "ja" -> "授業"
        else -> "Session"
    }
    private fun indexLabel(language:String):String=when(language) {
        "ca","es","pt" -> "Index"
        "fr" -> "Index"
        "de" -> "Inhaltsverzeichnis"
        "ar" -> "فهرس"
        "hi" -> "सूची"
        "zh" -> "目录"
        "ja" -> "目次"
        else -> "Index"
    }
    private fun termIndexFile(language:String,term:Int):String =
        indexLabel(language)+"_"+termLabel(language)+"_"+term+".pdf"

    private fun pathwayName(pathway:String,language:String):String =
        when(pathway) {
            "eso" -> "ESO"
            "batx" -> when(language) {
                "ca" -> "Batxillerat"
                "es" -> "Bachillerato"
                "fr" -> "Baccalaureat"
                "pt" -> "Bacharelado"
                "de" -> "Abitur"
                "ar" -> "البكالوريا"
                "hi" -> "स्नातक_पूर्व"
                "zh" -> "高中"
                "ja" -> "高校"
                else -> "Baccalaureate"
            }
            else -> safeSegment(pathway)
        }

    private fun courseName(course:SavedCourse,language:String):String {
        val number=course.course.lastOrNull()?.digitToIntOrNull()
        return if(number!=null && course.course.startsWith("eso"))
            when(language) {
                "ca" -> "${number}"+when(number) { 1,3 -> "r"; 2 -> "n"; else -> "t" }+"_ESO"
                "es" -> "${number}_ESO"
                else -> "ESO_${number}"
            }
        else if(number!=null && course.course.startsWith("batx"))
            when(language) {
                "ca" -> "${number}r_Batxillerat"
                "es" -> "${number}_Bachillerato"
                else -> "Baccalaureate_${number}"
            }
        else safeSegment(course.course)
    }

    private fun subjectName(ctx:Context?,course:SavedCourse):String {
        val catalogue=ctx?.let { context ->
            catalogueSubjectsFor(course.course).firstOrNull {
                it.id==course.subject || it.officialNameCa==course.subject
            }?.displayName(context)
        }
        return safeSegment(catalogue ?: course.subject)
    }

    fun relativePath(course:SavedCourse,unit:TopicPlan,index:Int,n:Int,
        language:String="ca",ctx:Context?=null):List<String> {
        require(index>=0 && n in 1..unit.sessions)
        return listOf(pathwayName(course.pathway,language),
            courseName(course,language),subjectName(ctx,course),
            termLabel(language)+"_"+unit.trimester,
            "UD"+(index+1),
            sessionLabel(language)+"_"+n.toString().padStart(2,'0'))
    }

    /** A human-readable folder path; private app storage is not visible to file explorers. */
    fun displayFolder(ctx:Context,relative:List<String>):String {
        val tree=selectedTree(ctx)
        return if(tree==null)
            if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.Q)
                PUBLIC_FOLDER + relative.joinToString("/")
            else File(ctx.filesDir,"automatic_exports").absolutePath + "/" +
                relative.joinToString("/")
        else AppLanguageSupport.status(ctx,
            "Carpeta seleccionada d'Android (","Selected Android folder (",
            "Carpeta seleccionada de Android (")+
            tree.lastPathSegment.orEmpty()+") / "+relative.joinToString("/")
    }

    /** Opens the chosen external folder in Android's document picker.
     * Private folders cannot be opened externally: use the in-app material list. */
    fun openExportFolder(ctx:Context,relative:List<String>):Boolean {
        val tree=selectedTree(ctx) ?: return false
        var folder=DocumentFile.fromTreeUri(ctx,tree) ?: return false
        for(segment in relative) {
            folder=folder.findFile(segment)?.takeIf { it.isDirectory } ?: return false
        }
        val intent=Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
            putExtra(android.provider.DocumentsContract.EXTRA_INITIAL_URI,folder.uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        return try {
            ctx.startActivity(intent)
            true
        } catch (_:android.content.ActivityNotFoundException) {
            false
        }
    }

    /** Resolve each saved file to its export directory without trusting
     * the user-visible filename or any untrusted URI path. */
    fun openMaterialFolder(ctx:Context, material:LocalMaterial,
        courses:List<SavedCourse>, plans:List<CoursePlan>):Boolean {
        val course=courses.firstOrNull { courseKey(it)==material.courseKey }
            ?: return false
        val plan=plans.firstOrNull { it.courseKey==material.courseKey }
            ?: return false
        val parts=material.sessionKey.split('|')
        if(parts.size!=3) return false
        val index=plan.topics.indexOfFirst {
            it.trimester.toString()==parts[0] && it.id==parts[1]
        }
        if(index<0) return false
        val session=parts[2].toIntOrNull() ?: return false
        if(session !in 1..plan.topics[index].sessions) return false
        return openExportFolder(ctx,relativePath(course,plan.topics[index],index,session,AppLanguageSupport.languageCode(ctx),ctx))
    }

    private fun ensureFolder(parent:DocumentFile,name:String):DocumentFile {
        val found=parent.findFile(name)
        if(found!=null) {
            require(found.isDirectory) { "An export file conflicts with folder: "+name }
            return found
        }
        return parent.createDirectory(name) ?:
            throw IOException("Could not create the export folder: "+name)
    }

    fun wasExported(ctx:Context,item:LocalMaterial):Boolean {
        val last=item.lastExportUri
        if(last.startsWith("file://")) {
            val file=runCatching { File(Uri.parse(last).path ?: "") }.getOrNull() ?:return false
            val root=File(ctx.filesDir,"automatic_exports").canonicalFile
            return runCatching {
                file.canonicalFile.toPath().startsWith(root.toPath()) &&
                    file.isFile && file.length()>0 &&
                    prefs(ctx).getString("saved_"+item.id,"")==last
            }.getOrDefault(false)
        }
        if(!last.startsWith("content://"))return false
        if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.Q &&
            last.startsWith("content://media/")) {
            // A newly selected folder takes priority over an old public export.
            if(selectedTree(ctx)!=null)return false
            if(prefs(ctx).getString("saved_"+item.id,"")!=
                "public|"+last) return false
            return runCatching {
                ctx.contentResolver.openInputStream(Uri.parse(last)).use {
                    it!=null && it.read()>=0
                }
            }.getOrDefault(false)
        }
        val tree=selectedTree(ctx)?:return false
        if(prefs(ctx).getString("saved_"+item.id,"")!=tree.toString()+"|"+last)
            return false
        return runCatching {
            ctx.contentResolver.openInputStream(Uri.parse(last)).use {
                it!=null && it.read()>=0
            }
        }.getOrDefault(false)
    }

    private suspend fun hash(ctx:Context,uri:Uri):Pair<Long,ByteArray> =
        withContext(Dispatchers.IO) {
            val digest=MessageDigest.getInstance("SHA-256")
            var length=0L
            val input=if(uri.scheme=="file") {
                File(uri.path ?: throw IOException("Missing local file path.")).inputStream()
            } else ctx.contentResolver.openInputStream(uri)
                ?:throw IOException("A material is no longer readable.")
            input.use {
                val bytes=ByteArray(65536)
                while(true) {
                    coroutineContext.ensureActive()
                    val n=it.read(bytes)
                    if(n<0)break
                    digest.update(bytes,0,n)
                    length+=n
                }
            }
            require(length>0) { "Cannot export an empty material." }
            length to digest.digest()
        }

    /** App-owned verified exports; no user-selected directory is required. */
    private suspend fun exportInternal(ctx:Context,library:MaterialLibrary,
        material:LocalMaterial,course:SavedCourse,unit:TopicPlan,
        unitIndex:Int,session:Int):Uri {
        val root=File(ctx.filesDir,"automatic_exports").canonicalFile
        var dir=root
        for(segment in relativePath(course,unit,unitIndex,session,AppLanguageSupport.languageCode(ctx),ctx)) {
            coroutineContext.ensureActive()
            dir=File(dir,segment)
            require(dir.isDirectory || dir.mkdirs()) { "Cannot create internal export folder." }
        }
        val raw=material.name.trim()
        val ext=raw.substringAfterLast('.', "").lowercase()
        require(ext in setOf("pdf","wav","mp3","mp4")) { "Unsupported material extension." }
        val base=safeSegment(raw.substringBeforeLast('.',raw))
        val source=Uri.parse(material.uri)
        val sourceHash=hash(ctx,source)
        var target=File(dir,base+"."+ext)
        var revision=2
        fun fileHash(file:File):ByteArray {
            val digest=MessageDigest.getInstance("SHA-256")
            file.inputStream().buffered().use { input ->
                val buffer=ByteArray(65536)
                while(true) {
                    val n=input.read(buffer)
                    if(n<0)break
                    digest.update(buffer,0,n)
                }
            }
            return digest.digest()
        }
        while(target.exists()) {
            coroutineContext.ensureActive()
            require(target.isFile) { "Export destination is not a file." }
            if(target.length()==sourceHash.first &&
                fileHash(target).contentEquals(sourceHash.second))break
            require(revision<=99) { "Too many export revisions." }
            target=File(dir,base.take(90)+"_revision_"+revision+"."+ext)
            revision++
        }
        if(!target.exists()) {
            val temp=File.createTempFile("lectav_",".part",dir)
            try {
                val input=ctx.contentResolver.openInputStream(source)
                    ?:throw IOException("Source material is inaccessible.")
                input.use { original ->
                    temp.outputStream().buffered().use { dest ->
                        val buffer=ByteArray(65536)
                        while(true) {
                            coroutineContext.ensureActive()
                            val n=original.read(buffer)
                            if(n<0)break
                            dest.write(buffer,0,n)
                        }
                    }
                }
                require(temp.length()==sourceHash.first &&
                    fileHash(temp).contentEquals(sourceHash.second)) {
                    "Internal export failed SHA-256 verification."
                }
                check(temp.renameTo(target)) { "Cannot commit internal export." }
            } finally { if(temp.exists())temp.delete() }
        }
        val uri=Uri.fromFile(target)
        library.recordExport(material.id,uri.toString())
        check(prefs(ctx).edit().putString("saved_"+material.id,uri.toString()).commit())
        return uri
    }

    /** Save a verified PDF copy of the automatically generated trimester index. */
    suspend fun exportTrimesterIndex(
        ctx: Context, course: SavedCourse, term: Int, units: List<TopicPlan>
    ): Uri {
        require(term in 1..3 && units.isNotEmpty())
        val markdown=buildString {
            appendLine("# Índex didàctic — Trimestre $term")
            appendLine()
            appendLine("Curs: ${course.course}")
            appendLine()
            appendLine("Matèria: ${course.subject}")
            appendLine()
            appendLine("Programació generada automàticament; revisió docent recomanada.")
            appendLine()
            units.forEachIndexed { index, unit ->
                appendLine("## Unitat ${index+1}: ${unit.title}")
                appendLine()
                unit.sessionTitles.forEachIndexed { n,title ->
                    appendLine("${n+1}. $title")
                }
                appendLine()
            }
        }
        val source=TypesetPdfExporter.save(ctx,
            "Index_${course.course}_T$term",markdown)
        AutomaticRunControl.destinationPath=displayFolder(ctx,listOf(
            pathwayName(course.pathway,AppLanguageSupport.languageCode(ctx)),
            courseName(course,AppLanguageSupport.languageCode(ctx)),subjectName(ctx,course),
            termLabel(AppLanguageSupport.languageCode(ctx))+"_"+term
        ))
        return withContext(Dispatchers.IO) {
            val checksum=hash(ctx,source)
            val path=listOf(
                pathwayName(course.pathway,AppLanguageSupport.languageCode(ctx)),
                courseName(course,AppLanguageSupport.languageCode(ctx)),subjectName(ctx,course),
                termLabel(AppLanguageSupport.languageCode(ctx))+"_"+term
            )
            val tree=selectedTree(ctx)
            if(tree==null && Build.VERSION.SDK_INT>=Build.VERSION_CODES.Q) {
                return@withContext publishDownload(ctx,source,path,
                    termIndexFile(AppLanguageSupport.languageCode(ctx),term),"application/pdf")
            }
            if(tree==null) {
                var folder=File(ctx.filesDir,"automatic_exports")
                path.forEach {
                    folder=File(folder,it)
                    require(folder.isDirectory || folder.mkdirs())
                }
                var target=File(folder,"Index_Trimestre_$term.pdf")
                var revision=2
                while(target.exists()) {
                    val current=hash(ctx,Uri.fromFile(target))
                    if(current.first==checksum.first &&
                        current.second.contentEquals(checksum.second)) {
                        return@withContext Uri.fromFile(target)
                    }
                    require(revision<=99)
                    target=File(folder,termIndexFile(AppLanguageSupport.languageCode(ctx),term).removeSuffix(".pdf")+"_revision_${revision++}.pdf")
                }
                val temp=File.createTempFile("lectav_index_",".part",folder)
                try {
                    ctx.contentResolver.openInputStream(source)?.use { input ->
                        temp.outputStream().use { out -> input.copyTo(out) }
                    } ?: error("No es pot llegir el PDF de l'índex.")
                    val verified=hash(ctx,Uri.fromFile(temp))
                    check(verified.first==checksum.first &&
                        verified.second.contentEquals(checksum.second))
                    check(temp.renameTo(target))
                } finally { temp.delete() }
                Uri.fromFile(target)
            } else {
                var folder=DocumentFile.fromTreeUri(ctx,tree)
                    ?: error("La carpeta de destinació no està disponible.")
                for(segment in path) folder=ensureFolder(folder,segment)
                var name="Index_Trimestre_$term.pdf"
                var revision=2
                while(true) {
                    val existing=folder.findFile(name) ?: break
                    val current=hash(ctx,existing.uri)
                    if(current.first==checksum.first &&
                        current.second.contentEquals(checksum.second)) {
                        return@withContext existing.uri
                    }
                    require(revision<=99)
                    name="Index_Trimestre_${term}_revision_${revision++}.pdf"
                }
                val target=folder.createFile("application/pdf",name)
                    ?: error("No es pot crear el PDF a la carpeta seleccionada.")
                var verified=false
                try {
                    ctx.contentResolver.openInputStream(source)?.use { input ->
                        ctx.contentResolver.openOutputStream(target.uri,"wt")?.use { out ->
                            input.copyTo(out)
                        } ?: error("No es pot escriure el PDF de l'índex.")
                    } ?: error("No es pot llegir el PDF de l'índex.")
                    val result=hash(ctx,target.uri)
                    check(result.first==checksum.first &&
                        result.second.contentEquals(checksum.second))
                    verified=true
                    target.uri
                } finally { if(!verified) target.delete() }
            }
        }
    }

    suspend fun exportIndexed(ctx:Context,library:MaterialLibrary,item:LocalMaterial,
        courses:List<SavedCourse>,plans:List<CoursePlan>):Uri {
        val course=courses.firstOrNull { courseKey(it)==item.courseKey }
            ?:error("The material's saved course could not be found.")
        val plan=plans.firstOrNull { it.courseKey==item.courseKey }
            ?:error("The material does not have a saved course plan.")
        val fields=item.sessionKey.split('|')
        require(fields.size==3) { "The material is not linked to a session." }
        val term=fields[0].toIntOrNull()
        val n=fields[2].toIntOrNull()
        val index=plan.topics.indexOfFirst {
            it.id==fields[1] && it.trimester==term
        }
        require(index>=0 && n!=null) { "Saved session not found for this material." }
        val relative=relativePath(course,plan.topics[index],index,n,AppLanguageSupport.languageCode(ctx),ctx)
        AutomaticRunControl.destinationPath=displayFolder(ctx,relative)
        val destination=export(ctx,library,item,course,plan.topics[index],index,n)
        AutomaticRunControl.destinationPath=if(destination.scheme=="file")
            File(destination.path.orEmpty()).parent.orEmpty()
        else displayFolder(ctx,relative)
        AutomaticRunControl.lastSavedMaterialId=item.id
        AutomaticRunControl.lastSavedName=item.name
        return destination
    }

    /**
     * Validates destination bytes; never overwrites an earlier different
     * document and never deletes a source. Retries reuse identical files.
     */
    suspend fun export(ctx:Context,library:MaterialLibrary,material:LocalMaterial,
        course:SavedCourse,unit:TopicPlan,unitIndex:Int,session:Int):Uri =
        withContext(Dispatchers.IO) {
            val tree=selectedTree(ctx)
            if(tree==null && Build.VERSION.SDK_INT>=Build.VERSION_CODES.Q) {
                val name=material.name.trim()
                val ext=name.substringAfterLast('.', "").lowercase()
                require(ext in setOf("pdf","wav","mp3","mp4")) {
                    "Unsupported export file extension."
                }
                val safeName=safeSegment(name.substringBeforeLast('.',name))+"."+ext
                val result=publishDownload(ctx,Uri.parse(material.uri),
                    relativePath(course,unit,unitIndex,session,AppLanguageSupport.languageCode(ctx),ctx),safeName,
                    materialMime(material.type,name))
                library.recordExport(material.id,result.toString())
                check(prefs(ctx).edit().putString("saved_"+material.id,
                    "public|"+result).commit())
                return@withContext result
            }
            if(tree==null) {
                return@withContext exportInternal(ctx,library,material,course,unit,unitIndex,session)
            }
            var dir=DocumentFile.fromTreeUri(ctx,tree)
                ?: error("Cannot open the selected export folder.")
            require(dir.isDirectory && dir.canWrite()) {
                "The export folder cannot be written to; select it again."
            }
            for(name in relativePath(course,unit,unitIndex,session,AppLanguageSupport.languageCode(ctx),ctx)) {
                coroutineContext.ensureActive()
                dir=ensureFolder(dir,name)
            }
            val source=Uri.parse(material.uri)
            val sourceHash=hash(ctx,source)
            val raw=material.name.trim()
            val ext=raw.substringAfterLast('.', "").lowercase()
            require(ext in setOf("pdf","wav","mp3","mp4")) {
                "This material has an unsupported file extension."
            }
            val base=safeSegment(raw.substringBeforeLast('.',raw))
            val mime=materialMime(material.type,raw)
            var name=base+"."+ext
            var revision=2
            var existing:DocumentFile?=null
            while(true) {
                coroutineContext.ensureActive()
                val candidate=dir.findFile(name) ?:break
                require(candidate.isFile) { "An export name conflicts with a folder." }
                val same=runCatching {
                    val check=hash(ctx,candidate.uri)
                    check.first==sourceHash.first &&
                        check.second.contentEquals(sourceHash.second)
                }.getOrDefault(false)
                if(same) {existing=candidate;break}
                require(revision<=99) { "Too many files with the same name." }
                name=base.take(90)+"_revision_"+revision+"."+ext
                revision++
            }
            val target=existing ?: dir.createFile(mime,name)
                ?:throw IOException("Cannot create a file in the export folder.")
            if(existing==null) {
                var finished=false
                try {
                    val input=ctx.contentResolver.openInputStream(source)
                        ?:throw IOException("The source file cannot be opened.")
                    input.use { original ->
                        val output=ctx.contentResolver.openOutputStream(target.uri,"wt")
                            ?:throw IOException("The export destination cannot be opened.")
                        output.use { dest ->
                            val bytes=ByteArray(65536)
                            var count=0L
                            while(true) {
                                coroutineContext.ensureActive()
                                val n=original.read(bytes)
                                if(n<0)break
                                dest.write(bytes,0,n)
                                count+=n
                            }
                            require(count==sourceHash.first) {
                                "Source length changed while exporting."
                            }
                            dest.flush()
                        }
                    }
                    val check=hash(ctx,target.uri)
                    require(check.first==sourceHash.first &&
                        check.second.contentEquals(sourceHash.second)) {
                        "The exported file failed SHA-256 verification."
                    }
                    finished=true
                } finally {
                    if(!finished)runCatching { target.delete() }
                }
            }
            library.recordExport(material.id,target.uri.toString())
            check(prefs(ctx).edit().putString("saved_"+material.id,
                tree.toString()+"|"+target.uri).commit()) {
                "Export succeeded but could not record completion."
            }
            target.uri
        }
}
