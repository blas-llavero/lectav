/*
 * LECTAV — teacher-editable syllabus and local learner progress.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first
import org.json.JSONArray
import org.json.JSONObject

private val Context.learningStore by preferencesDataStore("lectav_learning_plan")

internal data class TopicPlan(
    val id: String,
    val title: String,
    val sessions: Int,
    val source: String,
    val completedSessions: Set<Int> = emptySet(),
    val trimester: Int = 1,
    val sessionTitles: List<String> = emptyList()
) {
    fun sessionTitle(number: Int): String =
        sessionTitles.getOrNull(number - 1)?.takeIf { it.isNotBlank() }
            ?: "Sessió ${number} · Contingut pendent de concretar"
}

// The decree defines competences/sabers, NOT one mandated first topic.
// These are proposed teacher-editable didactic units, never an official order.
// No preloaded, subject-specific curricular index. Each course and
// trimester can receive an explicitly approved AI-generated proposal.
internal fun starterTopicsFor(course: SavedCourse): List<TopicPlan> = emptyList()

internal data class CoursePlan(
    val courseKey: String,
    val topics: List<TopicPlan>
)

/** A recovered unit is anchored by the exported UD number, not by a guess about PDF text. */
internal data class RecoveredUnit(
    val courseKey:String, val trimester:Int, val unitNumber:Int,
    val id:String, val title:String, val sessionTitles:Map<Int,String>
)

private fun decodePlans(raw: String): List<CoursePlan> = runCatching {
    val array = JSONArray(raw)
    buildList {
        for (i in 0 until minOf(100, array.length())) {
            val entry = array.optJSONObject(i) ?: continue
            val key = entry.optString("key")
            if (key.isBlank()) continue
            val topicsArray = entry.optJSONArray("topics") ?: JSONArray()
            val topics = buildList {
                for (j in 0 until minOf(100, topicsArray.length())) {
                    val t = topicsArray.optJSONObject(j) ?: continue
                    val id = t.optString("id")
                    val title = t.optString("title").take(150)
                    val sessions = t.optInt("sessions", 1).coerceIn(1, 60)
                    if (id.isBlank() || title.isBlank()) continue
                    val completed = t.optJSONArray("done") ?: JSONArray()
                    val done = (0 until completed.length())
                        .map { completed.optInt(it) }
                        .filter { it in 1..sessions }.toSet()
                    val lessonArray = t.optJSONArray("lessons") ?: JSONArray()
                    val lessons = (0 until minOf(sessions,lessonArray.length()))
                        .map { n -> lessonArray.optString(n).take(150) }
                    add(TopicPlan(
                        id, title, sessions, t.optString("source","teacher"),
                        done, t.optInt("trimester",1).coerceIn(1,3), lessons
                    ))
                }
            }
            add(CoursePlan(key, topics))
        }
    }
}.getOrDefault(emptyList())

private fun encodePlans(plans: List<CoursePlan>): String {
    val arr = JSONArray()
    plans.forEach { plan ->
        val topics = JSONArray()
        plan.topics.forEach { topic ->
            topics.put(JSONObject().apply {
                put("id", topic.id)
                put("title", topic.title)
                put("sessions", topic.sessions)
                put("source", topic.source)
                put("trimester",topic.trimester)
                put("lessons",JSONArray().apply { topic.sessionTitles.forEach { put(it) } })
                put("done", JSONArray().apply { topic.completedSessions.sorted().forEach { put(it) } })
            })
        }
        arr.put(JSONObject().put("key", plan.courseKey).put("topics", topics))
    }
    return arr.toString()
}

internal class CoursePlanningRepository(context: Context) {
    private val store = context.applicationContext.learningStore
    private val key = stringPreferencesKey("plans_v1")
    val plans = store.data.map { decodePlans(it[key] ?: "[]") }

    suspend fun snapshotRaw(): String =
        encodePlans(plans.first())

    /** Merge plans by courseKey; never erase programs in unselected courses. */
    suspend fun mergeBackup(raw: String) {
        require(raw.length <= 350_000)
        val incoming=decodePlans(raw)
        require(raw.trim()=="[]" || incoming.isNotEmpty())
        store.edit { prefs ->
            val previous=decodePlans(prefs[key] ?: "[]")
            val merged=LinkedHashMap<String,CoursePlan>()
            previous.forEach { merged[it.courseKey]=it }
            incoming.forEach { merged[it.courseKey]=it }
            require(merged.size<=100)
            prefs[key]=encodePlans(merged.values.toList())
        }
    }

    /**
     * Merge recovered exported units without replacing existing teacher plans.
     * Preserve unit identifiers referenced by saved session materials.
     */
    suspend fun mergeRecoveredUnits(units:List<RecoveredUnit>) {
        if(units.isEmpty())return
        require(units.size<=100 && units.all {
            it.courseKey.length in 1..200 && it.trimester in 1..3 &&
                it.unitNumber in 1..100 && it.id.isNotBlank() &&
                it.title.isNotBlank() && it.sessionTitles.keys.all { n -> n in 1..60 }
        })
        store.edit { prefs ->
            val previous=decodePlans(prefs[key] ?: "[]")
            val merged=previous.associateBy { it.courseKey }.toMutableMap()
            for((courseKey,recovered) in units.groupBy { it.courseKey }) {
                val current=merged[courseKey]
                val topics=current?.topics.orEmpty().toMutableList()
                for(unit in recovered.sortedWith(compareBy<RecoveredUnit> { it.trimester }
                    .thenBy { it.unitNumber })) {
                    val known=topics.getOrNull(unit.unitNumber-1)
                        ?.takeIf { it.trimester==unit.trimester }
                        ?:topics.firstOrNull { it.id==unit.id && it.trimester==unit.trimester }
                    val end=unit.sessionTitles.keys.maxOrNull() ?:continue
                    if(known!=null) {
                        val count=maxOf(known.sessions,end).coerceAtMost(60)
                        val names=(1..count).map { number ->
                            val old=known.sessionTitles.getOrNull(number-1).orEmpty()
                            if(old.isNotBlank() && !old.contains(
                                "Contingut pendent de concretar")) old
                            else unit.sessionTitles[number] ?: old.ifBlank {
                                "Sessió "+number+" · Contingut pendent de concretar"
                            }
                        }
                        val index=topics.indexOfFirst { it.id==known.id }
                        if(index>=0)topics[index]=known.copy(sessions=count,sessionTitles=names)
                    } else {
                        if(topics.size>=100) continue
                        val sessions=end.coerceAtMost(60)
                        topics.add(TopicPlan(
                            id=unit.id,title=unit.title.take(150),
                            sessions=sessions,source="recovered",
                            trimester=unit.trimester,
                            sessionTitles=(1..sessions).map { number ->
                                unit.sessionTitles[number]?.take(150) ?:
                                    "Sessió "+number+" · Contingut pendent de concretar"
                            }
                        ))
                    }
                }
                merged[courseKey]=CoursePlan(courseKey,topics)
            }
            require(merged.size<=100) { "S'ha superat el límit de programacions." }
            prefs[key]=encodePlans(merged.values.toList())
        }
    }

    suspend fun restoreBackup(raw: String) {
        require(raw.length <= 350_000) { "El pla curricular supera el límit." }
        val valid = decodePlans(raw)
        require(raw.trim() == "[]" || valid.isNotEmpty()) {
            "El pla curricular és invàlid."
        }
        store.edit { it[key] = encodePlans(valid) }
    }

    /** Remove displayed/queued unit plans, not previously exported PDFs. */
    suspend fun clearVisiblePlans() {
        store.edit { it[key]="[]" }
    }

    suspend fun initialize(course: SavedCourse): Boolean {
        val defaults = starterTopicsFor(course)
        if (defaults.isEmpty()) return false
        store.edit { prefs ->
            val existing = decodePlans(prefs[key] ?: "[]")
            if (existing.none { it.courseKey == courseKey(course) })
                prefs[key] = encodePlans(existing + CoursePlan(courseKey(course), defaults))
        }
        return true
    }

    /**
     * Explicit teacher approval replaces a course programme with the reviewed
     * AI proposal. Existing completed-session marks are intentionally reset;
     * callers must show an explicit replacement confirmation in the UI.
     */
    suspend fun saveReviewedProposal(course: SavedCourse, approved: List<TopicPlan>) {
        require(course.role == "teacher") {
            "Només el professor pot modificar la programació compartida."
        }
        require(approved.size in 1..16 && approved.all {
            it.title.isNotBlank() && it.title.length <= 150 &&
                it.sessions in 1..60
        }) { "La proposta de temari és incompleta." }
        store.edit { prefs ->
            val old = decodePlans(prefs[key] ?: "[]")
            val newPlan = CoursePlan(courseKey(course), approved)
            prefs[key] = encodePlans(old.filterNot {
                it.courseKey == newPlan.courseKey
            } + newPlan)
        }
    }

    /**
     * Save only the selected trimester; another trimester remains intact.
     * Existing progress within the replaced trimester is reset only after
     * the user has confirmed replacement in the visible interface.
     */
    suspend fun saveTrimesterProposal(
        course: SavedCourse,
        trimester: Int,
        proposed: List<TopicPlan>,
        reviewed: Boolean = true
    ) {
        require(course.role == "teacher")
        require(trimester in 1..3)
        require(proposed.size in 2..8 && proposed.all { topic ->
            topic.trimester == trimester &&
                topic.title.length in 3..150 &&
                topic.sessions in 1..30 &&
                topic.sessionTitles.size == topic.sessions &&
                topic.sessionTitles.all { it.length in 3..150 }
        })
        require(proposed.sumOf { it.sessions } in 6..48) {
            "El trimestre ha de tenir entre 6 i 48 sessions."
        }
        store.edit { prefs ->
            val existing = decodePlans(prefs[key] ?: "[]")
            val index = existing.indexOfFirst { it.courseKey == courseKey(course) }
            val old = existing.getOrNull(index)
            val combined = old?.topics.orEmpty().filterNot { it.trimester == trimester } +
                proposed.mapIndexed { index, t ->
                    t.copy(
                        // A regenerated trimester must get *new* unit IDs.
                        // Otherwise PDFs from the previous programme could
                        // silently appear attached to a different lesson.
                        id = "t${trimester}-u${index+1}-" +
                            java.util.UUID.randomUUID().toString().take(8),
                        completedSessions = emptySet(),
                        source = if (reviewed) "ai-reviewed" else "ai-generated-unreviewed"
                    )
                }
            val ordered = combined.sortedWith(
                compareBy<TopicPlan> { it.trimester }.thenBy { it.id }
            )
            require(ordered.size <= 30)
            val updated = CoursePlan(courseKey(course), ordered)
            prefs[key] = encodePlans(existing.filterNot {
                it.courseKey == updated.courseKey
            } + updated)
        }
    }

    suspend fun saveSessionTitle(
        course: SavedCourse, topicId: String, session: Int, title: String
    ) {
        require(course.role == "teacher")
        val cleaned = title.trim().take(150)
        require(cleaned.length >= 3)
        store.edit { prefs ->
            prefs[key] = encodePlans(decodePlans(prefs[key] ?: "[]").map { plan ->
                if (plan.courseKey != courseKey(course)) plan else plan.copy(
                    topics = plan.topics.map { unit ->
                        if (unit.id != topicId || session !in 1..unit.sessions) unit
                        else {
                            val previous = (1..unit.sessions)
                                .map { unit.sessionTitle(it) }.toMutableList()
                            previous[session - 1] = cleaned
                            unit.copy(sessionTitles = previous, source = "teacher")
                        }
                    }
                )
            })
        }
    }

    suspend fun saveTopicTitle(course: SavedCourse, id: String, title: String) {
        val cleaned = title.trim().take(150)
        if (cleaned.isBlank()) return
        store.edit { prefs ->
            prefs[key] = encodePlans(decodePlans(prefs[key] ?: "[]").map { plan ->
                if (plan.courseKey == courseKey(course)) plan.copy(
                    topics = plan.topics.map { t ->
                        if (t.id == id) t.copy(title = cleaned, source = "teacher") else t
                    }
                ) else plan
            })
        }
    }

    suspend fun setSessionDone(course: SavedCourse, topicId: String, session: Int, done: Boolean) {
        store.edit { prefs ->
            prefs[key] = encodePlans(decodePlans(prefs[key] ?: "[]").map { plan ->
                if (plan.courseKey == courseKey(course)) plan.copy(
                    topics = plan.topics.map { t ->
                        if (t.id == topicId && session in 1..t.sessions) t.copy(
                            completedSessions = if (done) t.completedSessions + session
                                else t.completedSessions - session
                        ) else t
                    }
                ) else plan
            })
        }
    }
}
