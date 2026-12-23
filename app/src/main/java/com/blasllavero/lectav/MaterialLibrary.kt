package com.blasllavero.lectav

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

private val Context.lectavFiles by preferencesDataStore("lectav_files")

internal data class LocalMaterial(
    val id: String, val courseKey: String, val uri: String,
    val name: String, val type: String, val opened: Boolean, val completed: Boolean,
    val origin: String = "imported",
    val lastExportUri: String = "",
    val sessionKey: String = "",
    // Actual creation/import date from this app. Zero for older records with no timestamp.
    val createdAt: Long = 0L
)

internal fun courseKey(course: SavedCourse) =
    course.regionCode+"|"+course.pathway+"|"+course.course+"|"+course.subject

internal class MaterialLibrary(context: Context) {
    private val appContext = context.applicationContext
    private val store = appContext.lectavFiles
    private val key = stringPreferencesKey("files_json")
    private fun decode(json: String): List<LocalMaterial> = runCatching {
        val arr = JSONArray(json)
        (0 until minOf(arr.length(), 5000)).mapNotNull { i ->
            val j = arr.optJSONObject(i) ?: return@mapNotNull null
            val uri = j.optString("uri")
            if (!uri.startsWith("content://")) return@mapNotNull null
            LocalMaterial(j.optString("id"), j.optString("courseKey"), uri,
                j.optString("name"), j.optString("type"),
                j.optBoolean("opened"), j.optBoolean("completed"),
                j.optString("origin", "imported"), j.optString("lastExportUri"),
                j.optString("sessionKey"),
                j.optLong("createdAt", 0L).coerceAtLeast(0L))
        }
    }.getOrDefault(emptyList())
    private fun encode(items: List<LocalMaterial>): String {
        val arr = JSONArray()
        items.forEach { m ->
            arr.put(JSONObject().apply {
                put("id", m.id); put("courseKey",m.courseKey)
                put("uri",m.uri); put("name",m.name); put("type",m.type)
                put("opened",m.opened); put("completed",m.completed)
                put("origin",m.origin)
                put("lastExportUri",m.lastExportUri)
                put("sessionKey",m.sessionKey)
                put("createdAt",m.createdAt)
            })
        }
        return arr.toString()
    }
    val files = store.data.map { decode(it[key] ?: "[]") }
    /** Merge imported selected items; leave all other course materials intact. */
    suspend fun mergeBackup(items: List<LocalMaterial>) {
        require(items.size <= 5000)
        require(items.all {
            it.id.isNotBlank() && it.courseKey.length in 1..200 &&
                it.uri.startsWith("content://") && it.name.length in 1..160 &&
                it.type in listOf("lesson","exercise","solutions","video",
                    "audio","podcast","transcript") &&
                it.sessionKey.length<=150
        })
        store.edit { p ->
            val existing=decode(p[key] ?: "[]")
            val merged=LinkedHashMap<String,LocalMaterial>()
            existing.forEach { merged[it.id]=it }
            items.forEach { merged[it.id]=it }
            require(merged.size<=5000) { "La biblioteca supera els 5000 materials." }
            p[key]=encode(merged.values.toList())
        }
    }

    /**
     * Bulk import of already-exported materials; preserve existing generated
     * files and user flags. Re-running the same folder is idempotent.
     */
    suspend fun mergeRecoveredMaterials(incoming:List<LocalMaterial>):Int {
        require(incoming.size<=5000 && incoming.all {
            it.id.isNotBlank() && it.courseKey.length in 1..200 &&
                it.uri.startsWith("content://") && it.name.length in 1..160 &&
                it.type in setOf("lesson","exercise","solutions","transcript",
                    "audio","video","podcast") && it.sessionKey.length<=150
        })
        var added=0
        store.edit { prefs ->
            val old=decode(prefs[key] ?: "[]")
            val merged=old.toMutableList()
            val knownUris=old.map { it.uri }.toMutableSet()
            val knownNames=old.map {
                listOf(it.courseKey,it.sessionKey,it.type,it.name.lowercase())
            }.toMutableSet()
            for(entry in incoming) {
                val semantic=listOf(entry.courseKey,entry.sessionKey,entry.type,
                    entry.name.lowercase())
                if(entry.uri in knownUris || semantic in knownNames)continue
                require(merged.size<5000) { "La biblioteca supera els 5000 materials." }
                merged.add(entry)
                knownUris.add(entry.uri)
                knownNames.add(semantic)
                added++
            }
            if(added>0)prefs[key]=encode(merged)
        }
        return added
    }

    suspend fun restoreBackup(items: List<LocalMaterial>) {
        require(items.size <= 5000)
        require(items.all {
            it.id.isNotBlank() && it.courseKey.length in 1..200 &&
                it.uri.startsWith("content://") &&
                it.name.length in 1..160 &&
                it.type in listOf("lesson", "exercise", "solutions", "video", "audio", "podcast", "transcript") &&
                it.origin in listOf("generated", "restored") &&
                it.sessionKey.length <= 150
        }) { "La biblioteca restaurada conté elements invàlids." }
        store.edit { p ->
            p[key] = encode(items.distinctBy { it.id })
        }
    }

    /**
     * True only if this import created a new library entry. Import callers
     * use this result to avoid showing a false success message for duplicate
     * items or when the 5000-material limit is reached.
     */
    suspend fun add(course: SavedCourse, uri: String, name: String, type: String,
        origin: String = "imported", sessionKey: String = ""): Boolean {
        require(origin in listOf("imported","generated","restored")) {
            "Origen del material desconegut: $origin."
        }
        require(type in listOf("lesson","exercise","solutions","video","audio","podcast","transcript")) {
            "Tipus de material desconegut: $type."
        }
        require(uri.startsWith("content://")) {
            "El document generat no té un URI de contingut Android vàlid."
        }
        require(sessionKey.length <= 150) {
            "L'identificador de la sessió és massa llarg (${sessionKey.length} caràcters; màxim 150)."
        }
        var added = false
        store.edit { p ->
            val items=decode(p[key] ?: "[]")
            if(items.size >= 5000 || items.any {
                it.courseKey==courseKey(course) && it.uri==uri && it.type==type
            }) return@edit
            p[key]=encode(items+LocalMaterial(UUID.randomUUID().toString(),
                courseKey(course),uri,name.take(160),type,false,false,origin,
                sessionKey=sessionKey,createdAt=System.currentTimeMillis()))
            added = true
        }
        return added
    }
    suspend fun update(id: String, opened: Boolean? = null, completed: Boolean? = null) {
        store.edit { p ->
            p[key]=encode(decode(p[key] ?: "[]").map { m ->
                if(m.id==id) m.copy(opened=opened ?: m.opened,
                    completed=completed ?: m.completed) else m
            })
        }
    }
    /**
     * Attach existing unlinked files to a session after the teacher reviews
     * their contents. Do not silently guess their curriculum placement.
     */
    suspend fun linkExistingToSession(
        course: SavedCourse, materialId: String, newSessionKey: String
    ) {
        require(newSessionKey.matches(Regex("""[1-3]\|[^|]{1,120}\|\d{1,2}"""))) {
            "Identificador de sessió incorrecte."
        }
        store.edit { prefs ->
            val items=decode(prefs[key] ?: "[]")
            require(items.any {
                it.id == materialId && it.courseKey == courseKey(course) &&
                    it.sessionKey.isBlank()
            }) { "El material ja està associat o no pertany al curs." }
            prefs[key]=encode(items.map { material ->
                if(material.id==materialId)
                    material.copy(sessionKey=newSessionKey)
                else material
            })
        }
    }

    suspend fun recordExport(id: String, destination: String) {
        // User-selected folders return content:// URIs, whereas our verified
        // private automatic_exports directory returns file:// URIs.
        // Never allow arbitrary schemes or locations in an export record.
        val uri = android.net.Uri.parse(destination)
        require(uri.scheme == "content" || uri.scheme == "file") {
            "L'adreça del material exportat ha de ser content:// o file://."
        }
        if (uri.scheme == "file") {
            val root = java.io.File(appContext.filesDir, "automatic_exports")
                .canonicalFile.toPath()
            val path = java.io.File(
                uri.path ?: error("No s'ha indicat la ruta del fitxer exportat.")
            ).canonicalFile.toPath()
            require(path.startsWith(root) && java.nio.file.Files.isRegularFile(path)) {
                "El fitxer exportat no pertany a la carpeta interna segura de LECTAV."
            }
        }
        store.edit { p ->
            val items = decode(p[key] ?: "[]")
            check(items.any { it.id == id }) {
                "No existeix el material que s'intenta marcar com a exportat."
            }
            p[key] = encode(items.map { item ->
                if (item.id == id) item.copy(lastExportUri = destination) else item
            })
        }
    }
    /** Clear ONLY in-app library references (including restored/imported).
     * Public Download/Lectav files and private source bytes are untouched.
     */
    suspend fun clearVisibleMaterials() {
        store.edit { it[key]="[]" }
    }

    suspend fun remove(id: String) {
        store.edit { p ->
            p[key]=encode(decode(p[key] ?: "[]").filterNot { it.id==id })
        }
    }
}
