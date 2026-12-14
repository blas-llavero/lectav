/*
 * LECTAV — automatic export path components.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

internal object AutomaticExportPath {
    fun safeSegment(input:String):String=input.trim()
        .replace(Regex("""[\\/:*?"<>|\u0000-\u001F]"""),"_")
        .replace(Regex("""\s+"""),"_")
        .trim('.', '_',' ').take(72).ifBlank{"Unspecified"}

    // Export folder names are user-facing, but the internal course identifiers
    // remain unchanged (course keys, saved courses and plans must not migrate).
    fun gradeFolder(course:SavedCourse):String=when(course.course) {
        "eso1" -> "1er"
        "eso2" -> "2on"
        "eso3" -> "3er"
        "eso4" -> "4rt"
        "batx1" -> "1er"
        "batx2" -> "2on"
        else -> safeSegment(course.course)
    }

    fun courseFolder(course:SavedCourse):List<String> {
        val pathway=when(course.pathway) {
            "eso" -> "ESO"
            "batx" -> "Batxillerat"
            else -> safeSegment(course.pathway)
        }
        return listOf(pathway,gradeFolder(course),safeSegment(course.subject))
    }

    // Export folder terminology follows the app's selected/device language.
    // Course identifiers and trimester numbers in the database do not change.
    fun termFolder(languageCode:String,term:Int):String {
        require(term in 1..3)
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

    fun relativePath(languageCode:String,course:SavedCourse,unit:TopicPlan,index:Int,n:Int,
        legacySession:Boolean=false):List<String> {
        require(index>=0 && n in 1..unit.sessions)
        // A selected document tree is reopened by reconstructing its exact path.
        // Keep its historical spelling. Downloads reopen by stored URI instead.
        val label=if(legacySession) "Session" else when(languageCode) {
            "ca" -> "Sessió"
            "es" -> "Sesión"
            "fr" -> "Séance"
            "pt" -> "Sessão"
            "de" -> "Sitzung"
            "ar" -> "جلسة"
            "hi" -> "सत्र"
            "zh" -> "课时"
            "ja" -> "授業"
            else -> "Session"
        }
        return courseFolder(course)+listOf(
            termFolder(languageCode,unit.trimester),"UD"+(index+1),
            "${label}_"+n.toString().padStart(2,'0'))
    }
}
