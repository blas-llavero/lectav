/*
 * LECTAV — stable session and content-type identity for exported materials.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

/**
 * A title is mutable: a new wording or Android "(1)" download suffix
 * must not hide another copy of the exact same PDF, WAV or avatar.
 * The key is used ONLY to compare file hashes before exporting.
 * Distinct file contents are always retained, never silently overwritten.
 */
internal object ExportDuplicateKeys {
    private val canonical=Regex(
        """(?i)^(U\d{1,3}_S\d{1,3})_.+_(Teoria|Theory|Exercicis|Ejercicios|Exercises|Solucions|Soluciones|Solutions|Transcripcio|Transcripció|Transcript|Audio|Àudio|Avatar|Podcast)(?:_revision_\d+|\s*\(\d+\))?\.(pdf|wav|mp3|mp4)$"""
    )
    private val index=Regex(
        """(?i)^Index_(?:Trimestre|Trimester)_([123])(?:_revision_\d+|\s*\(\d+\))?\.pdf$"""
    )
    fun key(name:String):String? {
        val n=name.trim()
        index.matchEntire(n)?.let { return "index|${it.groupValues[1]}|pdf" }
        val m=canonical.matchEntire(n) ?:return null
        val type=when(m.groupValues[2].lowercase()) {
            "teoria","theory" -> "lesson"
            "exercicis","ejercicios","exercises" -> "exercise"
            "solucions","soluciones","solutions" -> "solutions"
            "transcripcio","transcripció","transcript" -> "transcript"
            "audio","àudio" -> "audio"
            "avatar" -> "video"
            "podcast" -> "podcast"
            else -> return null
        }
        return m.groupValues[1].lowercase()+"|"+type+"|"+m.groupValues[3].lowercase()
    }
}
