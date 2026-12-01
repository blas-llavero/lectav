/*
 * LECTAV — generate missing trimester indices automatically.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import org.json.JSONObject

internal object AutomaticIndexGenerator {
    suspend fun generate(
        context: Context,
        course: SavedCourse,
        trimester: Int,
        models: List<ChatGPTModel>,
        usageGuard: ChatGPTUsageGuard
    ): List<TopicPlan> {
        require(trimester in 1..3)
        val model = models.firstOrNull {
            it.slug == AutoGenerationConfig.globalModel(context)
        } ?: AutoGenerationConfig.strongestAvailableModel(models)
            ?: error("No hi ha cap model ChatGPT disponible.")
        val subject = catalogueSubjectsFor(course.course)
            .firstOrNull { it.id == course.subject }?.officialNameCa
            ?: course.subject
        val language = AutoGenerationConfig.generationLanguage(context)
        val prompt = """
            Create an original educational course index in $language.
            Educational level: ${course.course}. Subject: $subject.
            Trimester: $trimester of 3.
            Return exactly 30 different lesson titles distributed among 3 to 6
            learning units in a pedagogically logical order.
            This is a DRAFT learning plan, not an official approved curriculum.
            Do not claim legal or curricular verification without a source.
            Return ONLY strict JSON without Markdown in this structure:
            {"units":[{"title":"Unit title",
            "sessions":["First session","Second session"]}]}
            Each title must have 3 to 150 characters. The units list must
            contain 3 to 6 items. The total session count must be exactly 30.
        """.trimIndent()
        val response = ChatGPTInference.generate(
            model,
            DraftRequest(course.course,subject,
                "Index trimester $trimester",language,"course planning"),
            usageGuard,
            customPrompt=prompt
        )
        val cleaned=response.trim().removePrefix("```json")
            .removePrefix("```JSON").removePrefix("```")
            .removeSuffix("```").trim()
        val arr=JSONObject(cleaned).getJSONArray("units")
        require(arr.length() in 3..6) { "Nombre d'unitats invàlid." }
        val topics=(0 until arr.length()).map { i ->
            val item=arr.getJSONObject(i)
            val title=item.getString("title").trim()
            require(title.length in 3..150)
            val sessions=item.getJSONArray("sessions")
            require(sessions.length() in 1..24)
            val names=(0 until sessions.length()).map { j ->
                sessions.getString(j).trim().also {
                    require(it.length in 3..150)
                }
            }
            TopicPlan(
                id="automatic-t$trimester-u${i+1}",
                title=title,
                sessions=names.size,
                source="ai-generated-unreviewed",
                trimester=trimester,
                sessionTitles=names
            )
        }
        require(topics.sumOf { it.sessions }==30) {
            "La programació generada no conté exactament 30 sessions."
        }
        return topics
    }
}
