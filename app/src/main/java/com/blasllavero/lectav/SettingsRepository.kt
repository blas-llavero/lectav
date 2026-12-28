/*
 * LECTAV — stored settings
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import androidx.datastore.preferences.SharedPreferencesMigration
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first
import java.io.IOException
import org.json.JSONArray
import org.json.JSONObject

// Single DataStore instance. Preserves the previous subtitle calibration.
private val Context.lectavDataStore by preferencesDataStore(
    name = "lectav_settings",
    produceMigrations = { context ->
        listOf(SharedPreferencesMigration(context, "lectav_preferences"))
    }
)

// Stable (non-translated) identifiers. These represent saved course selections,
// not actual generated PDFs, course enrollments or learning records.
internal data class SavedCourse(
    val id: String,
    val role: String,
    val pathway: String,
    val course: String,
    val subject: String,
    val lastOpenedAt: Long,
    val countryCode: String = "ES",
    val regionCode: String = "ES-CT",
    val materialLanguage: String = ""
)

private fun bookmarkId(role: String, region: String, pathway: String,
    course: String, subject: String) =
    "$role|$region|$pathway|$course|$subject"

private fun readSavedCourses(serialized: String): List<SavedCourse> = runCatching {
    val array = JSONArray(serialized)
    buildList {
        for (index in 0 until minOf(array.length(), 500)) {
            val item = array.optJSONObject(index) ?: continue
            val role = item.optString("role")
            val pathway = item.optString("pathway")
            val course = item.optString("course")
            val subject = item.optString("subject")
            if (role !in listOf("teacher", "student") ||
                pathway !in supportedStages ||
                subject.isBlank() || course.isBlank()
            ) continue
            add(
                SavedCourse(
                    id = bookmarkId(role,item.optString("regionCode","ES-CT"),
                        pathway,course,subject),
                    role = role,
                    pathway = pathway,
                    course = course,
                    subject = subject,
                    lastOpenedAt = item.optLong("lastOpenedAt", 0L),
                    countryCode=item.optString("countryCode","ES"),
                    regionCode=item.optString("regionCode","ES-CT"),
                    materialLanguage=item.optString("materialLanguage","")
                )
            )
        }
    }.distinctBy { it.id }
}.getOrDefault(emptyList())

private fun writeSavedCourses(items: List<SavedCourse>): String {
    val array = JSONArray()
    items.forEach { entry ->
        array.put(JSONObject().apply {
            put("role", entry.role)
            put("pathway", entry.pathway)
            put("course", entry.course)
            put("subject", entry.subject)
            put("countryCode",entry.countryCode)
            put("regionCode",entry.regionCode)
            put("materialLanguage",entry.materialLanguage)
            put("lastOpenedAt", entry.lastOpenedAt)
        })
    }
    return array.toString()
}

internal data class SavedSettings(
    val countryCode: String = "ES",
    val regionCode: String = "ES-CT",
    val pathway: String = "",
    val course: String = "",
    val subject: String = "",
    val subtitleHeight: Float = 0.25f,
    val activeRole: String = "teacher",
    val savedCourses: List<SavedCourse> = emptyList()
)

internal class SettingsRepository(context: Context) {
    private val appContext=context.applicationContext
    private val store = context.applicationContext.lectavDataStore
    private object Keys {
        val country = stringPreferencesKey("country_code")
        val region = stringPreferencesKey("region_code")
        val pathway = stringPreferencesKey("pathway")
        val course = stringPreferencesKey("course")
        val subject = stringPreferencesKey("subject")
        val subtitle = floatPreferencesKey("subtitle_height")
        val activeRole = stringPreferencesKey("active_role")
        val bookmarks = stringPreferencesKey("bookmarks_json_v1")
    }
    val settings: Flow<SavedSettings> = store.data
        .catch { if (it is IOException) emit(emptyPreferences()) else throw it }
        .map { p ->
            SavedSettings(
                countryCode = p[Keys.country] ?: "ES",
                regionCode = p[Keys.region] ?: "ES-CT",
                pathway = p[Keys.pathway] ?: "",
                course = p[Keys.course] ?: "",
                subject = p[Keys.subject] ?: "",
                subtitleHeight = (p[Keys.subtitle] ?: 0.25f).coerceIn(0f, 1f),
                activeRole = (p[Keys.activeRole] ?: "teacher").let {
                    if (it == "student") "student" else "teacher"
                },
                savedCourses = readSavedCourses(p[Keys.bookmarks] ?: "[]")
            )
        }

    suspend fun snapshot(): SavedSettings = settings.first()

    /**
     * Selective backups merge only the chosen courses/subjects. Keep device-wide
     * preferences, other courses and the current user's active selection intact.
     */
    suspend fun mergeBackupCourses(courses: List<SavedCourse>) {
        require(courses.size <= 500)
        store.edit { p ->
            val previous = readSavedCourses(p[Keys.bookmarks] ?: "[]")
            val byId = LinkedHashMap<String, SavedCourse>()
            previous.forEach { byId[it.id] = it }
            courses.forEach { byId[it.id] = it }
            require(byId.size <= 500) { "S'ha superat el límit de cursos." }
            p[Keys.bookmarks] = writeSavedCourses(byId.values.toList())
        }
    }

    suspend fun restoreBackup(value: SavedSettings) {
        require(value.activeRole in setOf("teacher", "student"))
        require(value.savedCourses.size <= 500)
        store.edit { p ->
            p[Keys.country] = value.countryCode.take(12)
            p[Keys.region] = value.regionCode.take(24)
            p[Keys.pathway] = value.pathway.take(40)
            p[Keys.course] = value.course.take(40)
            p[Keys.subject] = value.subject.take(100)
            p[Keys.subtitle] = value.subtitleHeight.coerceIn(0f, 1f)
            p[Keys.activeRole] = value.activeRole
            p[Keys.bookmarks] = writeSavedCourses(value.savedCourses)
        }
    }

    suspend fun choosePathway(pathway: String) {
        store.edit {
            it[Keys.pathway] = pathway
            it[Keys.course] = ""
            it[Keys.subject] = ""
        }
    }
    suspend fun chooseTerritory(country:String,region:String,restoredLanguage:String?=null) {
        require(RegionalCurriculumCatalogue.validTerritory(country,region))
        store.edit {
            val language=restoredLanguage ?: CountryLanguage.change(it[Keys.country] ?: "ES",country)
            if(language!=null)AppLanguageSupport.setContentLanguage(appContext,language)
            it[Keys.country]=country
            it[Keys.region]=region
            it[Keys.pathway]=""
            it[Keys.course]=""
            it[Keys.subject]=""
        }
    }
    // Publish the bookmarks and selection together, so the queue never sees a partial programme.
    suspend fun chooseProgramme(stage:String,course:String):Boolean {
        var success=false
        store.edit { p ->
            val country=p[Keys.country] ?: "ES"
            val region=p[Keys.region] ?: "ES-CT"
            if(p[Keys.pathway]!=stage || (p[Keys.activeRole] ?: "teacher")!="teacher")return@edit
            val programme=RegionalCurriculumCatalogue.programmes(appContext,country,region,stage)
                .firstOrNull { it.id==course } ?:return@edit
            val first=programme.subjects.firstOrNull() ?:return@edit
            val courses=readSavedCourses(p[Keys.bookmarks] ?: "[]").associateBy { it.id }.toMutableMap()
            for(module in programme.subjects) {
                val id=bookmarkId("teacher",region,stage,course,module.id)
                courses.getOrPut(id) { SavedCourse(id,"teacher",stage,course,module.id,
                    System.currentTimeMillis(),country,region) }
            }
            if(courses.size>500)return@edit
            p[Keys.bookmarks]=writeSavedCourses(courses.values.toList())
            p[Keys.course]=course
            p[Keys.subject]=first.id
            success=true
        }
        return success
    }
    suspend fun chooseCourse(course: String) {
        store.edit {
            it[Keys.course] = course
            it[Keys.subject] = ""
        }
    }
    suspend fun chooseSubject(subject: String) {
        store.edit { it[Keys.subject] = subject }
    }
    suspend fun saveSubtitleHeight(height: Float) {
        store.edit { it[Keys.subtitle] = height.coerceIn(0f, 1f) }
    }
    /** Reset editable app choices while retaining the user's saved courses.
     * Never delete any PDFs, audio or other exported content.
     */
    /** Full in-app reset clears course bookmarks as well as options.
     * It never accesses public Downloads or deletes any generated document.
     */
    suspend fun resetOptionsAndSavedCourses() {
        store.edit { p ->
            p[Keys.country]="ES"
            p[Keys.region]="ES-CT"
            p[Keys.pathway]=""
            p[Keys.course]=""
            p[Keys.subject]=""
            p[Keys.subtitle]=0.25f
            p[Keys.activeRole]="teacher"
            p[Keys.bookmarks]="[]"
        }
    }

    suspend fun resetOptionsKeepingCourses() {
        store.edit { p ->
            p[Keys.country]="ES"
            p[Keys.region]="ES-CT"
            p[Keys.pathway]=""
            p[Keys.course]=""
            p[Keys.subject]=""
            p[Keys.subtitle]=0.25f
            p[Keys.activeRole]="teacher"
            // Intentionally keep Keys.bookmarks.
        }
    }

    suspend fun clearSelection() {
        store.edit {
            it[Keys.pathway] = ""
            it[Keys.course] = ""
            it[Keys.subject] = ""
        }
    }
    suspend fun setActiveRole(role: String) {
        require(role in listOf("teacher", "student"))
        store.edit { it[Keys.activeRole] = role }
    }

    suspend fun saveCurrentCourse() {
        store.edit { prefs ->
            val role = (prefs[Keys.activeRole] ?: "teacher").let {
                if (it == "student") "student" else "teacher"
            }
            val pathway = prefs[Keys.pathway] ?: ""
            val course = prefs[Keys.course] ?: ""
            val subject = prefs[Keys.subject] ?: ""
            val country=prefs[Keys.country] ?: "ES"
            val region=prefs[Keys.region] ?: "ES-CT"
            val allowed=if(country=="ES" && region=="ES-CT" &&
                pathway in setOf("eso","batx"))
                catalogueSubjectsFor(course).any { it.id==subject } ||
                    RegionalCurriculumCatalogue.getSubject(appContext,country,region,pathway,course,subject)!=null
            else RegionalCurriculumCatalogue.getSubject(appContext,country,region,
                pathway,course,subject)!=null
            if (pathway !in supportedStages ||
                course.isBlank() || subject.isBlank() || !allowed
            ) return@edit

            val id = bookmarkId(role,region,pathway,course,subject)
            val saved = readSavedCourses(prefs[Keys.bookmarks] ?: "[]")
            val updated = SavedCourse(
                id = id, role = role, pathway = pathway, course = course,
                subject = subject, lastOpenedAt = System.currentTimeMillis(),
                countryCode=country,regionCode=region,
                materialLanguage=AppLanguageSupport.contentLanguageCode(appContext)
            )
            prefs[Keys.bookmarks] = writeSavedCourses(
                if(saved.any { it.id==id }) saved.map { if(it.id==id)updated else it } else saved + updated
            )
        }
    }

    suspend fun openSavedCourse(id: String,asRole:String?=null) {
        store.edit { prefs ->
            val saved = readSavedCourses(prefs[Keys.bookmarks] ?: "[]")
            val selected = saved.firstOrNull { it.id == id } ?: return@edit
            val language = selected.materialLanguage.takeIf { it in AppLanguageSupport.contentNames }
                ?: CountryLanguage.change(prefs[Keys.country] ?: "ES",selected.countryCode)
            language?.let {
                AppLanguageSupport.setContentLanguage(appContext,it)
            }
            prefs[Keys.country] = selected.countryCode
            prefs[Keys.region] = selected.regionCode
            prefs[Keys.pathway] = selected.pathway
            prefs[Keys.course] = selected.course
            prefs[Keys.subject] = selected.subject
            prefs[Keys.activeRole] = if(asRole=="student")"student" else selected.role
            prefs[Keys.bookmarks] = writeSavedCourses(saved.map {
                if (it.id == id) it.copy(lastOpenedAt = System.currentTimeMillis())
                else it
            })
        }
    }

    suspend fun removeSavedCourse(id: String) {
        store.edit { prefs ->
            val list = readSavedCourses(prefs[Keys.bookmarks] ?: "[]")
            prefs[Keys.bookmarks] = writeSavedCourses(list.filterNot { it.id == id })
            // Deliberately keep the last selected subject: removing a bookmark
            // must not erase educational settings or future generated material.
        }
    }

}
