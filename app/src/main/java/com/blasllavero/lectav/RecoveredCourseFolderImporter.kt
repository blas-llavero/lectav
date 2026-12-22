/*
 * LECTAV — non-destructive recursive import of legacy exported course trees.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import android.net.Uri
import android.provider.DocumentsContract
import androidx.documentfile.provider.DocumentFile
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader
import com.tom_roush.pdfbox.pdmodel.PDDocument
import com.tom_roush.pdfbox.text.PDFTextStripper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.text.Normalizer
import kotlin.coroutines.coroutineContext

/** Only metadata from the folder hierarchy, never a guess about PDF contents. */
internal data class RecoveredFolderEntry(
    val pathway:String, val course:String, val subjectFolder:String,
    val term:Int, val unitNumber:Int?, val sessionNumber:Int?,
    val materialType:String, val sessionTitle:String,
    val countryCode:String="ES",val regionCode:String="ES-CT"
)

internal object RecoveredLectavPath {
    private val gradeEso=mapOf(
        "eso1" to "eso1", "1er" to "eso1", "1r" to "eso1", "1º" to "eso1",
        "eso2" to "eso2", "2on" to "eso2", "2n" to "eso2", "2º" to "eso2",
        "eso3" to "eso3", "3er" to "eso3", "3r" to "eso3", "3º" to "eso3",
        "eso4" to "eso4", "4rt" to "eso4", "4t" to "eso4", "4º" to "eso4"
    )
    private val gradeBatx=mapOf(
        "batx1" to "batx1", "1er" to "batx1", "1r" to "batx1",
        "batx2" to "batx2", "2on" to "batx2", "2n" to "batx2"
    )
    private val term=Regex("""(?i)^(?:trimestre|trimester|الفصل|तिमाही|学期)[_ -]?([1-3])$""")
    private val unit=Regex("""(?i)^(?:UD|unitat|unidad|unit)[_ -]?(\d{1,2})$""")
    private val session=Regex("""(?i)^(?:session|sessio|sessió|sesion|sesión)[_ -]?(\d{1,2})$""")
    private val suffix=Regex(
        """(?i)[_ -](Teoria|Theory|Exercicis|Ejercicios|Exercises|Solucions|Soluciones|Solutions|Audio|Àudio|Avatar|Podcast|Transcripcio|Transcripció|Transcript)(?:_revision_\d+)?$"""
    )
    private val stem=Regex("""(?i)^U\d{1,3}_S\d{1,3}_(.+)$""")
    private val readable=mapOf(
        "teoria" to "lesson", "theory" to "lesson",
        "exercicis" to "exercise", "ejercicios" to "exercise", "exercises" to "exercise",
        "solucions" to "solutions", "soluciones" to "solutions", "solutions" to "solutions",
        "audio" to "audio", "àudio" to "audio",
        "avatar" to "video", "podcast" to "podcast",
        "transcripcio" to "transcript", "transcripció" to "transcript",
        "transcript" to "transcript"
    )
    fun normalize(value:String):String=Normalizer.normalize(value,Normalizer.Form.NFD)
        .replace(Regex("""\p{M}+"""),"").lowercase()
        .replace(Regex("""[^a-z0-9]+"""),"").trim()

    fun parse(segments:List<String>,filename:String):RecoveredFolderEntry? {
        val normalized=segments.map { it.trim() }
        val start=normalized.indexOfFirst {
            it.equals("ESO",true) || it.equals("Batxillerat",true) ||
                it.equals("Batx",true) || it.equals("cfgm",true) ||
                it.equals("cfgs",true) || it.equals("cert",true)
        }
        if(start<0 || normalized.size < start+4) return null
        val slice=normalized.drop(start)
        val pathway=when {
            slice[0].equals("ESO",true)->"eso"
            slice[0].equals("Batxillerat",true) ||
                slice[0].equals("Batx",true)->"batx"
            else->slice[0].lowercase()
        }
        val country=normalized.getOrNull(start-2)?.uppercase().orEmpty()
        val region=normalized.getOrNull(start-1).orEmpty()
        val tagged=RegionalCurriculumCatalogue.validTerritory(country,region)
        val countryCode=if(tagged)country else "ES"
        val regionCode=if(tagged)region else "ES-CT"
        val grade=when(pathway) {
            "eso"->gradeEso[slice[1].lowercase()]
            "batx"->gradeBatx[slice[1].lowercase()]
            else->slice[1].takeIf {
                it.matches(Regex("""[A-Za-z0-9_-]{2,40}"""))
            }
        }
        if(grade==null || slice[2].isBlank()) return null
        val trimester=term.matchEntire(slice[3])?.groupValues?.get(1)?.toIntOrNull()
            ?:return null
        val ext=filename.substringAfterLast('.', "").lowercase()
        if(ext !in setOf("pdf","wav","mp3","mp4"))return null
        // Android file managers may append "(1)", "(2)" and earlier LECTAV
        // builds appended "_revision_2". These indicate a copy/revision,
        // not a different kind of educational material.
        val name=filename.substringBeforeLast('.',filename)
            .replace(Regex("""\s*\(\d+\)$"""),"")
            .replace(Regex("""(?i)_revision_\d+$"""),"")
        val isIndex=name.startsWith("Index_",true) ||
            name.startsWith("Index-",true) || name.startsWith("Índex_",true)
        if(isIndex && ext=="pdf" && slice.size==4)
            return RecoveredFolderEntry(pathway,grade,slice[2],trimester,
                null,null,"index","",countryCode,regionCode)
        if(slice.size<6)return null
        val unitNo=unit.matchEntire(slice[4])?.groupValues?.get(1)?.toIntOrNull()
            ?:return null
        val localSession=session.matchEntire(slice[5])?.groupValues?.get(1)?.toIntOrNull()
            ?:return null
        if(unitNo !in 1..100 || localSession !in 1..60 || slice.size!=6)return null
        val detected=suffix.find(name)
        var kind=detected?.groupValues?.get(1)?.lowercase()?.let { readable[it] }
        if(kind==null) kind=when(ext) {
            "mp4"->"video";"wav","mp3"->"audio";else->"lesson"
        }
        // Reject misleading extensions but accept PDFs without a type label.
        if(ext=="pdf" && kind in setOf("audio","video","podcast"))return null
        if(ext=="mp4" && kind!="video")return null
        if(ext in setOf("wav","mp3") && kind !in setOf("audio","podcast"))return null
        val bare=if(detected!=null)name.substring(0,detected.range.first) else name
        val title=(stem.matchEntire(bare)?.groupValues?.get(1) ?: bare)
            .replace('_',' ').replace(Regex("""\s+""")," ")
            .trim().take(150).ifBlank { "Sessió "+localSession }
        return RecoveredFolderEntry(pathway,grade,slice[2],trimester,
            unitNo,localSession,kind,title,countryCode,regionCode)
    }
}

internal data class RecoverySummary(
    val courses:Int, val units:Int, val sessions:Int,
    val addedMaterials:Int, val indexes:Int, val duplicates:Int,
    val unrecognized:Int, val inspected:Int
)

internal object RecoveredCourseFolderImporter {
    private const val MAX_NODES=12000
    private const val MAX_DEPTH=18

    private data class Found(
        val descriptor:RecoveredFolderEntry, val document:DocumentFile
    )
    private fun subjectId(context:Context,grade:String,folder:String):String {
        val cleaned=RecoveredLectavPath.normalize(folder)
        return catalogueSubjectsFor(grade).firstOrNull {
            RecoveredLectavPath.normalize(it.id)==cleaned ||
                RecoveredLectavPath.normalize(it.displayName(context))==cleaned
        }?.id ?: folder.trim().take(100)
    }
    private fun indexUnitTitles(context:Context,document:DocumentFile):Map<Int,String> {
        if(document.length()>12_000_000L)return emptyMap()
        return runCatching {
            PDFBoxResourceLoader.init(context.applicationContext)
            context.contentResolver.openInputStream(document.uri)?.use { source ->
                PDDocument.load(source).use { pdf ->
                    val text=PDFTextStripper().getText(pdf)
                    val matches=Regex(
                        """(?im)^\s*(?:unitat|unidad|unit|unité)\s*(\d{1,2})\s*[:.\-–]\s*(.{3,150})\s*$"""
                    ).findAll(text).take(100)
                    matches.mapNotNull {
                        val index=it.groupValues[1].toIntOrNull()
                        val label=it.groupValues[2].trim().take(150)
                        if(index!=null && label.length>=3)index to label else null
                    }.toMap()
                }
            } ?: emptyMap()
        }.getOrDefault(emptyMap())
    }
    private fun initialPath(rootUri:Uri,root:DocumentFile):List<String> {
        val id=runCatching { DocumentsContract.getTreeDocumentId(rootUri) }.getOrNull()
        val path=id?.substringAfter(':',"")?.split('/')?.filter { it.isNotBlank() }
            .orEmpty()
        return if(path.isNotEmpty())path else listOfNotNull(root.name)
    }

    /**
     * The selected SAF grant is persisted in MainActivity before calling this.
     * This routine never moves, deletes, rewrites, or uploads user documents.
     * Reimports merge only new records and retain every existing curriculum.
     */
    suspend fun importTree(
        context:Context,tree:Uri,settings:SettingsRepository,
        plans:CoursePlanningRepository,library:MaterialLibrary,
        onProgress:(Int)->Unit={}
    ):RecoverySummary=withContext(Dispatchers.IO) {
        val root=DocumentFile.fromTreeUri(context,tree)
            ?:error("No es pot obrir la carpeta seleccionada.")
        require(root.isDirectory) { "Selecciona una carpeta, no un document." }
        val queue=ArrayDeque<Triple<DocumentFile,List<String>,Int>>()
        queue.add(Triple(root,initialPath(tree,root),0))
        val visited=mutableSetOf<String>()
        val recognized=ArrayList<Found>()
        var inspected=0
        var unsupported=0
        while(queue.isNotEmpty()) {
            coroutineContext.ensureActive()
            val (dir,path,depth)=queue.removeFirst()
            if(!visited.add(dir.uri.toString()))continue
            val children=dir.listFiles()
            for(child in children) {
                coroutineContext.ensureActive()
                inspected++
                check(inspected<=MAX_NODES) {
                    "Massa documents per a una sola importació. Selecciona una subcarpeta."
                }
                if(inspected%100==0)onProgress(inspected)
                if(child.isDirectory) {
                    if(depth<MAX_DEPTH) queue.add(Triple(child,path+listOfNotNull(child.name),depth+1))
                    else unsupported++
                } else if(child.isFile) {
                    val filename=child.name.orEmpty()
                    val meta=RecoveredLectavPath.parse(path,filename)
                    if(meta==null) {unsupported++;continue}
                    recognized.add(Found(meta,child))
                }
            }
        }
        if(recognized.isEmpty())return@withContext RecoverySummary(0,0,0,0,0,0,unsupported,inspected)
        // A folder may hold several historical revisions for the same
        // session and kind (different titles, or Android "(1)" copies).
        // Keep ONE current entry, favouring the newest file. The originals
        // stay intact on disk; no automatic deletion is ever performed.
        val selected=recognized.groupBy { found ->
            val d=found.descriptor
            listOf(d.countryCode,d.regionCode,d.pathway,d.course,
                RecoveredLectavPath.normalize(d.subjectFolder),
                d.term.toString(),d.unitNumber?.toString().orEmpty(),
                d.sessionNumber?.toString().orEmpty(),d.materialType)
        }.values.mapNotNull { alternatives ->
            alternatives.maxWithOrNull(
                compareBy<Found> { it.document.lastModified() }
                    .thenBy { !it.document.name.orEmpty().contains(Regex("""\(\d+\)""")) }
            )
        }
        val alternativeVersions=recognized.size-selected.size
        val existingCourses=settings.settings.first().savedCourses
        val existingPlans=plans.plans.first()
        val indexed=selected.groupBy { found ->
            val d=found.descriptor
            listOf(d.countryCode,d.regionCode,d.pathway,d.course,d.subjectFolder)
        }
        val restoredCourses=mutableListOf<SavedCourse>()
        val restoredUnits=mutableListOf<RecoveredUnit>()
        val entries=mutableListOf<LocalMaterial>()
        var indexCount=0
        for((courseDescriptor,docs) in indexed) {
            val (countryCode,regionCode,pathway,grade,subjectFolder)=courseDescriptor
            val subject=subjectId(context,grade,subjectFolder)
            val id="teacher|"+regionCode+"|"+pathway+"|"+grade+"|"+subject
            val course=existingCourses.firstOrNull { it.id==id } ?:
                SavedCourse(id,"teacher",pathway,grade,subject,
                    System.currentTimeMillis(),countryCode,regionCode)
            restoredCourses.add(course)
            val key=courseKey(course)
            val currentPlan=existingPlans.firstOrNull { it.courseKey==key }
            val termNames=docs.filter { it.descriptor.materialType=="index" }
                .groupBy { it.descriptor.term }
                .mapValues { (_,indexes) ->
                    indexes.firstNotNullOfOrNull {
                        val names=indexUnitTitles(context,it.document)
                        names.takeIf { result -> result.isNotEmpty() }
                    } ?: emptyMap()
                }
            val groups=docs.filter { it.descriptor.unitNumber!=null }
                .groupBy { it.descriptor.term to it.descriptor.unitNumber!! }
            val unitIds=mutableMapOf<Pair<Int,Int>,String>()
            for((locator,members) in groups.toSortedMap(compareBy<Pair<Int,Int>> { it.first }.thenBy { it.second })) {
                val (term,number)=locator
                val matched=currentPlan?.topics?.getOrNull(number-1)
                    ?.takeIf { it.trimester==term }
                val existingId=matched?.id ?: "recovered-t"+term+"-u"+number
                unitIds[locator]=existingId
                val sessions=members.filter { it.descriptor.sessionNumber!=null }
                    .groupBy { it.descriptor.sessionNumber!! }
                val titles=sessions.mapValues { (_,items) ->
                    items.firstOrNull { it.descriptor.materialType=="lesson" }
                        ?.descriptor?.sessionTitle
                        ?:items.first().descriptor.sessionTitle
                }
                if(titles.isEmpty())continue
                val suggested=termNames[term]?.get(number)
                    ?: matched?.title?.takeIf { it.isNotBlank() }
                    ?: "Unitat "+number
                restoredUnits.add(RecoveredUnit(key,term,number,existingId,
                    suggested,titles))
            }
            for(found in docs) {
                val d=found.descriptor
                val sessionKey=if(d.unitNumber!=null && d.sessionNumber!=null) {
                    val unitId=unitIds[d.term to d.unitNumber] ?:continue
                    d.term.toString()+"|"+unitId+"|"+d.sessionNumber
                } else ""
                if(d.materialType=="index")indexCount++
                val rawType=if(d.materialType=="index")"lesson" else d.materialType
                entries.add(LocalMaterial(
                    id=java.util.UUID.randomUUID().toString(),
                    courseKey=key,uri=found.document.uri.toString(),
                    name=found.document.name.orEmpty().take(160),
                    type=rawType,opened=false,completed=false,
                    // Recovered exports are already present in the selected folder.
                    // They must NOT be exported a second time on the next run.
                    origin=if(d.materialType=="index")"imported" else "restored",
                    lastExportUri=found.document.uri.toString(),
                    sessionKey=sessionKey,
                    createdAt=found.document.lastModified().coerceAtLeast(0L)
                ))
            }
        }
        // Capacity checks must happen BEFORE modifying any DataStore.
        // Otherwise an oversized folder could save plans but fail to attach
        // their files, making a partially imported course look complete.
        val existingFiles=library.files.first()
        val knownUris=existingFiles.map { it.uri }.toSet()
        val knownNames=existingFiles.map {
            listOf(it.courseKey,it.sessionKey,it.type,it.name.lowercase())
        }.toSet()
        val prospectiveNew=entries.distinctBy {
            listOf(it.courseKey,it.sessionKey,it.type,it.name.lowercase())
        }.count {
            it.uri !in knownUris &&
                listOf(it.courseKey,it.sessionKey,it.type,it.name.lowercase()) !in knownNames
        }
        require(entries.size<=5000 && existingFiles.size+prospectiveNew<=5000) {
            "La biblioteca admet 5000 fitxers. Selecciona una subcarpeta més petita."
        }
        require((existingCourses.map { it.id }+restoredCourses.map { it.id }).distinct().size<=500) {
            "S'ha superat el límit de 500 cursos."
        }
        settings.mergeBackupCourses(restoredCourses.filter { c ->
            existingCourses.none { it.id==c.id }
        })
        plans.mergeRecoveredUnits(restoredUnits)
        val added=library.mergeRecoveredMaterials(entries)
        RecoverySummary(restoredCourses.size,restoredUnits.size,
            restoredUnits.sumOf { it.sessionTitles.size },
            added,indexCount,entries.size-added+alternativeVersions,unsupported,inspected)
    }
}
