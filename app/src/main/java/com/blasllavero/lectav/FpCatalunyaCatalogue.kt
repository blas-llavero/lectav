/*
 * LECTAV — official FP catalogue pointers, Catalunya.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 *
 * These are verified programme names/official XTEC links, NOT cached copies
 * of all RA, evaluation criteria or the complete national catalogue.
 */
package com.blasllavero.lectav

internal data class FpProgramme(
    val id:String, val title:String, val grade:String, val family:String,
    val officialUrl:String, val moduleHints:List<String> = emptyList()
)

internal object FpCatalunyaCatalogue {
    const val FP_SOURCE="https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/"
    const val MODEL_SOURCE="https://xtec.gencat.cat/ca/curriculum/professionals/fp/modelcurricular/"
    const val INFO_SOURCE="https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/"
    const val OFFICIAL_CYCLES="https://triaeducativa.gencat.cat/ca/fp/grau-mitja/families-professionals/"

    val families=emptyList<String>()
    fun cycles(grade:String)=emptyList<FpProgramme>()
    fun officialLink(grade:String,programme:String)=FP_SOURCE
}
