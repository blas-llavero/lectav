/*
 * LECTAV — consistent, portable filenames for session resources.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

internal object MaterialFileNames {
    // File labels are localized at creation/export time. Existing files are not renamed.
    private val labels = mapOf(
        "ca" to listOf("Teoria","Exercicis","Solucions","Avatar","Audio","Podcast","Transcripcio","Material"),
        "es" to listOf("Teoria","Ejercicios","Soluciones","Avatar","Audio","Podcast","Transcripcion","Material"),
        "en" to listOf("Theory","Exercises","Solutions","Avatar","Audio","Podcast","Transcript","Material"),
        "fr" to listOf("Theorie","Exercices","Solutions","Avatar","Audio","Podcast","Transcription","Document"),
        "pt" to listOf("Teoria","Exercicios","Solucoes","Avatar","Audio","Podcast","Transcricao","Material"),
        "de" to listOf("Theorie","Uebungen","Loesungen","Avatar","Audio","Podcast","Transkript","Material"),
        "ar" to listOf("النظرية","التمارين","الحلول","الصورة_الرمزية","الصوت","بودكاست","النص","مادة"),
        "hi" to listOf("सिद्धांत","अभ्यास","समाधान","अवतार","ऑडियो","पॉडकास्ट","प्रतिलेख","सामग्री"),
        "zh" to listOf("理论","练习","答案","虚拟形象","音频","播客","文字稿","资料"),
        "ja" to listOf("理論","演習","解答","アバター","音声","ポッドキャスト","文字起こし","教材")
    )
    private fun typeLabel(type:String, languageCode:String="ca"):String {
        val index=when(type) {
            "lesson" -> 0; "exercise" -> 1; "solutions" -> 2
            "video" -> 3; "audio" -> 4; "podcast" -> 5
            "transcript" -> 6; else -> 7
        }
        return labels.getValue(languageCode.take(2).takeIf { it in labels } ?: "en")[index]
    }

    private fun extension(type: String): String = when (type) {
        "video" -> ".mp4"
        "audio", "podcast" -> ".mp3"
        else -> ".pdf"
    }

    private val sessionPrefix = Regex("""(?i)^Sessió\s+\d+\s*[-–—]\s*.+""")
    private val oldPrefix = Regex(
        """(?i)^(LECTAV|Temari|Teoria|Exercicis|Solucions|Vídeo|Video|Avatar|Audio|Àudio|Podcast|Transcripció|Transcripcio|Material)\s*[-–—]\s*"""
    )
    private val oldSuffix = Regex(
        """(?i)\s*[-–—]\s*(Teoria|Exercicis|Solucions|Avatar|Audio|Àudio|Podcast|Transcripció|Transcripcio)$"""
    )
    private val canonicalSuffix = Regex(
        """(?i)^(U\d{2,}_S\d{2,}_.+?)_(Teoria|Exercicis|Solucions|Avatar|Audio|Podcast|Transcripcio)$"""
    )

    private fun safeStem(name: String): String = name.trim()
        .replace(Regex("""(?i)\.(pdf|mp4|mp3|wav)$"""), "")
        .replace(oldPrefix, "")
        .replace(Regex("""\s*:\s*"""), " - ")
        .replace(Regex("""[\\/*?"<>|\u0000-\u001F]"""), "_")
        .replace(Regex("""\s{2,}"""), " ")
        .trim(' ', '-', '–', '—')
        .take(124).ifBlank { "Document" }

    /** Course-wide unit number, trimester-local visible session number. */
    fun sessionStem(unitNumber: Int, sessionNumber: Int, sessionTitle: String): String {
        require(unitNumber > 0 && sessionNumber > 0)
        val title = safeStem(sessionTitle)
            .replace(Regex("""[\s_]+"""), "_")
            .trim('_')
            .take(88)
            .trimEnd('_')
            .ifBlank { "Sessio" }
        return "U${unitNumber.toString().padStart(2, '0')}_S${sessionNumber.toString().padStart(2, '0')}_$title"
    }

    fun forSessionStem(stem: String, type: String, languageCode: String = "ca"): String =
        "${stem}_${typeLabel(type,languageCode)}${extension(type)}"

    fun forSession(unitNumber: Int, sessionNumber: Int, title: String, type: String, languageCode: String = "ca"): String =
        forSessionStem(sessionStem(unitNumber, sessionNumber, title), type, languageCode)

    /**
     * Regenerate the suggested export name from the current curriculum position.
     * Historical files are not renamed or overwritten; their saved session key
     * is used only to suggest a name when the user exports a new copy.
     */
    fun forMaterial(material: LocalMaterial, plan: CoursePlan?, languageCode: String = "ca"): String {
        fun adjustExt(s: String) = if(material.type in setOf("audio","podcast") &&
            material.name.endsWith(".wav",ignoreCase=true)) s.removeSuffix(".mp3")+".wav" else s
        val parts = material.sessionKey.split('|')
        if (parts.size == 3 && plan != null) {
            val trimester = parts[0].toIntOrNull()
            val localNumber = parts[2].toIntOrNull()
            val unitIndex = plan.topics.indexOfFirst {
                it.id == parts[1] && it.trimester == trimester
            }
            if (unitIndex >= 0 && localNumber != null && localNumber in 1..plan.topics[unitIndex].sessions) {
                val unit = plan.topics[unitIndex]
                val termUnits = plan.topics.filter { it.trimester == trimester }
                val termIndex = termUnits.indexOfFirst { it.id == unit.id }
                if (termIndex >= 0) {
                    val sessionNumber = termUnits.take(termIndex).sumOf { it.sessions } + localNumber
                    return adjustExt(forSession(unitIndex + 1, sessionNumber, unit.sessionTitle(localNumber), material.type, languageCode))
                }
            }
        }
        return adjustExt(forExport(material.name, material.type, languageCode))
    }

    fun forDraft(topic: String, type: String, languageCode: String = "ca"): String = forExport(topic, type, languageCode)

    fun forExport(original: String, type: String, languageCode: String = "ca"): String {
        val ext = if(type in setOf("audio","podcast") && original.endsWith(".wav",true)) ".wav" else extension(type)
        val base = safeStem(original)
        val canonical = canonicalSuffix.matchEntire(base)
        if (canonical != null) {
            return "${canonical.groupValues[1]}_${typeLabel(type,languageCode)}$ext"
        }
        val withoutSuffix = base.replace(oldSuffix, "").trim()
        val label = typeLabel(type,languageCode)
        return if (sessionPrefix.matches(withoutSuffix)) {
            "$withoutSuffix - $label$ext"
        } else {
            "$label - $withoutSuffix$ext"
        }
    }
}
