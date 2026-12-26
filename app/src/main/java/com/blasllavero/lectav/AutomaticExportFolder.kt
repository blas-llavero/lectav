/*
 * LECTAV — verified automatic export to Android document tree folders.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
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

    /** Discard export bookkeeping for removed library records, never bytes. */
    fun clearExportTracking(ctx:Context) {
        val stored=prefs(ctx)
        val edit=stored.edit()
        stored.all.keys.filter { it.startsWith("saved_") }.forEach {
            edit.remove(it)
        }
        check(edit.commit())
    }

    fun clear(ctx:Context) {
        check(prefs(ctx).edit().remove(TREE).commit())
    }

    private fun safeSegment(input:String):String=input.trim()
        .replace(Regex("""[\\/:*?"<>|\u0000-\u001F]"""),"_")
        .replace(Regex("""\s+"""),"_")
        .trim('.', '_',' ').take(72).ifBlank{"Unspecified"}

    // Export folder names are user-facing, but the internal course identifiers
    // remain unchanged (course keys, saved courses and plans must not migrate).
    private fun gradeFolder(course:SavedCourse):String=when(course.course) {
        "eso1" -> "1er"
        "eso2" -> "2on"
        "eso3" -> "3er"
        "eso4" -> "4rt"
        "batx1" -> "1er"
        "batx2" -> "2on"
        else -> safeSegment(course.course)
    }

    private fun courseFolder(course:SavedCourse):List<String> {
        val pathway=when(course.pathway) {
            "eso" -> "ESO"
            "batx" -> "Batxillerat"
            else -> safeSegment(course.pathway)
        }
        val base=listOf(pathway,gradeFolder(course),safeSegment(course.subject))
        return if(course.regionCode=="ES-CT")base else
            listOf(safeSegment(course.countryCode),safeSegment(course.regionCode))+base
    }

    // Export folder terminology follows the app's selected/device language.
    // Course identifiers and trimester numbers in the database do not change.
    // A pure language-code variant is testable without an Android Context.
    fun termFolder(languageCode:String,term:Int):String {
        require(term in 1..12)
        val label=when(languageCode) {
            "ca", "es", "fr", "pt" -> "Trimestre"
            "de", "en" -> "Trimester"
            "ar" -> "الفصل"
            "hi" -> "तिमाही"
            "zh", "ja" -> "学期"
            else -> "Trimester"
        }
        return "${label}_$term"
    }

    fun termFolder(ctx:Context,term:Int):String =
        termFolder(AppLanguageSupport.languageCode(ctx),term)

    fun relativePath(course:SavedCourse,unit:TopicPlan,index:Int,n:Int,
        languageCode:String):List<String> {
        require(index>=0 && n in 1..unit.sessions)
        return courseFolder(course)+listOf(
            termFolder(languageCode,unit.trimester),"UD"+(index+1),
            "Session_"+n.toString().padStart(2,'0'))
    }

    fun relativePath(ctx:Context,course:SavedCourse,unit:TopicPlan,index:Int,n:Int):List<String> =
        relativePath(course,unit,index,n,AppLanguageSupport.languageCode(ctx)).toMutableList().apply {
            this[size-3]=periodFolder(ctx,course,unit.trimester)
        }

    private fun periodFolder(ctx:Context,course:SavedCourse,term:Int):String {
        val timing=Timing.resolve(ctx,course)
        return if(timing.kind=="trimestre")termFolder(ctx,term)
            else timing.kind.replaceFirstChar { it.uppercase() }+"_"+term
    }

    /** A human-readable folder path; private app storage is not visible to file explorers. */
    fun displayFolder(ctx:Context,relative:List<String>):String {
        val tree=selectedTree(ctx)
        return if(tree==null)
            PublicDownloadsStore.displayPath(relative)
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
        return openExportFolder(ctx,relativePath(ctx,course,plan.topics[index],index,session))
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
        // The user explicitly imported an already-exported file from a SAF
        // folder. There is NO per-material "saved_ID" preference because the
        // export happened before the import. Re-exporting it would create
        // another (1) / _revision_2 duplicate. Check readability instead.
        if(item.origin=="restored" && last==item.uri &&
            last.startsWith("content://")) {
            return runCatching {
                ctx.contentResolver.openInputStream(Uri.parse(last))?.use {
                    it.read()>=0
                } == true
            }.getOrDefault(false)
        }
        val tree=selectedTree(ctx)
        if(tree==null) {
            // Previous app-private copies are intentionally NOT considered
            // complete, so they are re-exported to the public Download/Lectav.
            if(prefs(ctx).getString("saved_"+item.id,"")!="downloads|"+last)
                return false
            if(last.startsWith("content://") &&
                PublicDownloadsStore.hasOutdatedExportPath(ctx,Uri.parse(last))) {
                // Previous versions used course IDs and English term folders.
                // Re-export under the current app language before marking done.
                return false
            }
            if(last.startsWith("file://")) {
                return runCatching {
                    val file=File(Uri.parse(last).path ?: "")
                    file.canonicalFile.toPath().startsWith(
                        PublicDownloadsStore.root().canonicalFile.toPath()) &&
                        file.isFile && file.length()>0
                }.getOrDefault(false)
            }
        } else {
            if(prefs(ctx).getString("saved_"+item.id,"")!=tree.toString()+"|"+last)
                return false
        }
        if(!last.startsWith("content://"))return false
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
        for(segment in relativePath(ctx,course,unit,unitIndex,session)) {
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
        require(term in 1..12 && units.isNotEmpty())
        val timing=Timing.resolve(ctx,course)
        val period=periodFolder(ctx,course,term)
        val markdown=buildString {
            appendLine("# Índex didàctic — ${timing.label(term)}")
            appendLine(timing.summary())
            appendLine("Sessions del període: ${units.sumOf { it.sessions }}")
            appendLine()
            appendLine("Curs: ${gradeFolder(course)} ${if(course.pathway=="eso") "ESO" else if(course.pathway=="batx") "Batxillerat" else course.pathway}")
            appendLine()
            appendLine("Matèria: ${course.subject}")
            appendLine()
            appendLine("Programació generada automàticament; revisió docent recomanada.")
            appendLine()
            var position=0
            units.forEachIndexed { index, unit ->
                appendLine("## Unitat ${index+1}: ${unit.title}")
                appendLine()
                unit.sessionTitles.forEachIndexed { n,title ->
                    position++
                    appendLine("${n+1}. $title (${timing.sessionMinutes(term,position)} min)")
                }
                appendLine()
            }
        }
        val source=TypesetPdfExporter.save(ctx,
            "Index_${gradeFolder(course)}_T$term",markdown)
        val path=courseFolder(course)+listOf(periodFolder(ctx,course,term))
        AutomaticRunControl.destinationPath=displayFolder(ctx,path)
        val exported=withContext(Dispatchers.IO) {
            val checksum=hash(ctx,source)
            val tree=selectedTree(ctx)
            if(tree==null) {
                // Place index PDFs in the same visible Downloads tree as sessions.
                PublicDownloadsStore.export(ctx,source,
                    "Index_$period.pdf","application/pdf",path)
            } else {
                var folder=DocumentFile.fromTreeUri(ctx,tree)
                    ?: error("La carpeta de destinació no està disponible.")
                for(segment in path) folder=ensureFolder(folder,segment)
                var name="Index_$period.pdf"
                var revision=2
                while(true) {
                    val existing=folder.findFile(name) ?: break
                    val current=hash(ctx,existing.uri)
                    if(current.first==checksum.first &&
                        current.second.contentEquals(checksum.second)) {
                        return@withContext existing.uri
                    }
                    require(revision<=99)
                    name="Index_${period}_revision_${revision++}.pdf"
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
        val library=MaterialLibrary(ctx)
        library.add(course,source.toString(),"Índex_${course.course}_${course.subject}_$period.pdf",
            "lesson",origin="generated",sessionKey="index|$term")
        return exported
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
        val relative=relativePath(ctx,course,plan.topics[index],index,n)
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
            if(tree==null) {
                val destination=PublicDownloadsStore.export(ctx,Uri.parse(material.uri),
                    material.name,materialMime(material.type,material.name),
                    relativePath(ctx,course,unit,unitIndex,session))
                library.recordExport(material.id,destination.toString())
                check(prefs(ctx).edit().putString("saved_"+material.id,
                    "downloads|"+destination.toString()).commit()) {
                    "Export succeeded but could not record completion."
                }
                return@withContext destination
            }
            var dir=DocumentFile.fromTreeUri(ctx,tree)
                ?: error("Cannot open the selected export folder.")
            require(dir.isDirectory && dir.canWrite()) {
                "The export folder cannot be written to; select it again."
            }
            for(name in relativePath(ctx,course,unit,unitIndex,session)) {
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
            // Treat renamed session materials as the same logical slot when
            // their CONTENT is identical. Never delete or replace older PDFs.
            val slot=ExportDuplicateKeys.key(base+"."+ext)
            if(slot!=null) {
                for(candidate in dir.listFiles()) {
                    coroutineContext.ensureActive()
                    if(!candidate.isFile ||
                        ExportDuplicateKeys.key(candidate.name.orEmpty())!=slot ||
                        candidate.length()!=sourceHash.first)continue
                    val digest=runCatching { hash(ctx,candidate.uri) }.getOrNull()
                    if(digest!=null && digest.first==sourceHash.first &&
                        digest.second.contentEquals(sourceHash.second)) {
                        library.recordExport(material.id,candidate.uri.toString())
                        check(prefs(ctx).edit().putString("saved_"+material.id,
                            tree.toString()+"|"+candidate.uri).commit())
                        return@withContext candidate.uri
                    }
                }
            }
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
