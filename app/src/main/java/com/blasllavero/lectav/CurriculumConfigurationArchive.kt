/*
 * LECTAV — user-controlled, portable curriculum setting snapshots.
 * Backups exclude tokens, OAuth credentials and student information.
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.first
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

internal data class CurriculumArchiveContent(
    val country:String,val region:String,val pathway:String,
    val course:String,val subject:String,val selectedLanguage:String,
    val policy:String,val catalogue:String?,val plans:String,
    val courses:List<SavedCourse>,
    val academicCalendar:AcademicCalendarMonths?=null
)

internal object CurriculumConfigurationArchive {
    private const val FORMAT="lectav-territory-configuration"
    private const val VERSION=1
    private const val MAX_BYTES=750_000

    fun makeSnapshot(settings:SavedSettings,policy:TerritoryPolicy,
        catalogueRaw:String?,plansRaw:String,contentLanguage:String,
        calendar:AcademicCalendarMonths=AcademicCurriculumRefresh.defaults(
            settings.countryCode)):String {
        require(policy.country==settings.countryCode &&
            policy.region==settings.regionCode)
        val matching=settings.savedCourses.filter {
            it.countryCode==settings.countryCode &&
                it.regionCode==settings.regionCode
        }
        val regionalPlans=JSONArray()
        val plans=JSONArray(plansRaw)
        for(i in 0 until plans.length()) {
            val obj=plans.getJSONObject(i)
            val key=obj.optString("key")
            if(key.startsWith(settings.regionCode+"|"))
                regionalPlans.put(obj)
        }
        val courses=JSONArray().apply { matching.forEach {
            put(JSONObject().put("role",it.role).put("pathway",it.pathway)
                .put("course",it.course).put("subject",it.subject)
                .put("lastOpenedAt",it.lastOpenedAt))
        } }
        val result=JSONObject()
            .put("format",FORMAT).put("version",VERSION)
            .put("country",settings.countryCode)
            .put("region",settings.regionCode)
            .put("pathway",settings.pathway)
            .put("course",settings.course)
            .put("subject",settings.subject)
            .put("language",contentLanguage)
            .put("academicCalendar",JSONObject()
                .put("start",calendar.start).put("end",calendar.end))
            .put("policy",JSONObject(TerritoryCurriculumPolicy.toJson(policy)))
            .put("catalogue",catalogueRaw?.let { JSONObject(it) })
            .put("savedCourses",courses)
            .put("plans",regionalPlans)
            .put("exportedAt",System.currentTimeMillis())
            .toString(2)
        require(result.toByteArray(Charsets.UTF_8).size<=MAX_BYTES) {
            "La configuració supera 750 KB: exporta itineraris separadament."
        }
        return result
    }

    /** Parse fully before any persistent mutation: no executable content. */
    fun parse(text:String):CurriculumArchiveContent {
        require(text.toByteArray(Charsets.UTF_8).size in 80..MAX_BYTES) {
            "El fitxer de configuració és massa gran o buit."
        }
        val root=JSONObject(text)
        require(root.optString("format")==FORMAT && root.optInt("version")==VERSION)
        val country=root.getString("country")
        val region=root.getString("region")
        require(RegionalCurriculumCatalogue.validTerritory(country,region))
        val policy=root.getJSONObject("policy").toString()
        // Validation of both normative and catalog sections before writing.
        val checked=TerritoryCurriculumPolicy.parseResponse(policy,country,region)
        require(checked.country==country && checked.region==region)
        val catalogue=root.optJSONObject("catalogue")?.toString()
        if(catalogue!=null) {
            require(catalogue.length<=350_000)
            val o=JSONObject(catalogue)
            require(o.optString("country")==country &&
                o.optString("region")==region)
            require(o.optJSONArray("programmes")!=null)
        }
        val courses=root.optJSONArray("savedCourses") ?: JSONArray()
        require(courses.length()<=250)
        val restored=(0 until courses.length()).map { i ->
            val o=courses.getJSONObject(i)
            val role=o.getString("role")
            val pathway=o.getString("pathway")
            val course=o.getString("course")
            val subject=o.getString("subject")
            require(role in setOf("teacher","student") &&
                pathway in setOf("eso","batx","cfgm","cfgs","cert") &&
                course.matches(Regex("""[A-Za-z0-9._-]{1,60}""")) &&
                subject.matches(Regex("""[A-Za-z0-9._-]{1,100}""")))
            SavedCourse(role+"|"+region+"|"+pathway+"|"+course+"|"+subject,
                role,pathway,course,subject,o.optLong("lastOpenedAt"),
                country,region)
        }
        val savedPlans=root.optJSONArray("plans") ?:JSONArray()
        require(savedPlans.length()<=100)
        for(i in 0 until savedPlans.length()) {
            require(savedPlans.getJSONObject(i).optString("key")
                .startsWith(region+"|"))
        }
        val language=root.optString("language","interface")
        require(language=="interface" || language in setOf(
            "ca","es","en","fr","de","pt","zh","ja","ar","hi"))
        val months=root.optJSONObject("academicCalendar")?.let {
            AcademicCalendarMonths(it.getInt("start"),it.getInt("end"))
        }
        val stage=root.optString("pathway","")
        require(stage.isEmpty() || stage in setOf("eso","batx","cfgm","cfgs","cert"))
        return CurriculumArchiveContent(country,region,stage,
            root.optString("course").take(60),
            root.optString("subject").take(100),language,policy,
            catalogue,savedPlans.toString(),restored,months)
    }

    suspend fun export(context:Context,settings:SavedSettings,
        repository:CoursePlanningRepository):String=withContext(Dispatchers.IO) {
        val policy=TerritoryCurriculumPolicy.effective(context,
            settings.countryCode,settings.regionCode)
            ?:error("Primer cal carregar la normativa del territori.")
        val raw=makeSnapshot(settings,policy,
            RegionalCurriculumCatalogue.snapshotRaw(context,
                settings.countryCode,settings.regionCode),
            repository.snapshotRaw(),
            AppLanguageSupport.selectedContentLanguage(context),
            TerritoryCurriculumPolicy.academicCalendar(
                context,settings.countryCode,settings.regionCode))
        val temp=File.createTempFile("lectav_curriculum_",".json",context.cacheDir)
        try {
            temp.writeText(raw,Charsets.UTF_8)
            val timestamp=SimpleDateFormat("yyyyMMdd_HHmmss",
                Locale.ROOT).format(Date())
            val segments=listOf("Configuracions",settings.countryCode,
                settings.regionCode)
            val name="Lectav_config_"+settings.regionCode+"_"+timestamp+".json"
            PublicDownloadsStore.export(context,Uri.fromFile(temp),name,
                "application/json",segments)
            PublicDownloadsStore.displayPath(segments)+"/"+name
        } finally {temp.delete()}
    }

    suspend fun restore(context:Context,uri:Uri,
        settingsRepository:SettingsRepository,
        planningRepository:CoursePlanningRepository
    ):CurriculumArchiveContent=withContext(Dispatchers.IO) {
        val bytes=ByteArrayOutputStream()
        context.contentResolver.openInputStream(uri)?.use { stream ->
            val buffer=ByteArray(8192)
            while(true) {
                val n=stream.read(buffer)
                if(n<0)break
                require(bytes.size()+n<=MAX_BYTES) {
                    "Configuració massa gran."
                }
                bytes.write(buffer,0,n)
            }
        } ?:error("No es pot obrir el fitxer de configuració.")
        val snapshot=parse(bytes.toString("UTF-8"))
        // Never import API secrets, app login, tokens or automatic paid-search consent.
        snapshot.academicCalendar?.let {
            TerritoryCurriculumPolicy.setAcademicCalendar(context,
                snapshot.country,snapshot.region,it)
        }
        TerritoryCurriculumPolicy.restore(context,snapshot.policy,
            snapshot.country,snapshot.region)
        if(snapshot.catalogue!=null) {
            RegionalCurriculumCatalogue.mergePortable(context,
                snapshot.country,snapshot.region,snapshot.catalogue)
        }
        settingsRepository.mergeBackupCourses(snapshot.courses)
        planningRepository.mergeBackup(snapshot.plans)
        AppLanguageSupport.setContentLanguage(context,snapshot.selectedLanguage)
        settingsRepository.chooseTerritory(snapshot.country,snapshot.region)
        if(snapshot.pathway.isNotBlank()) {
            settingsRepository.choosePathway(snapshot.pathway)
            if(snapshot.course.isNotBlank()) {
                settingsRepository.chooseCourse(snapshot.course)
                if(snapshot.subject.isNotBlank())
                    settingsRepository.chooseSubject(snapshot.subject)
            }
        }
        snapshot
    }
}
