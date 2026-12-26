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

    /** 24 families linked from Tria Educativa. A family is not itself a cycle. */
    val families=listOf(
        "Activitats físiques i esportives",
        "Administració i gestió","Agrària","Arts gràfiques",
        "Comerç i màrqueting","Edificació i obra civil",
        "Electricitat i electrònica","Energia i aigua","Fabricació mecànica",
        "Fusta, moble i suro","Hoteleria i turisme","Imatge i so",
        "Imatge personal","Indústries alimentàries","Indústries extractives",
        "Informàtica i comunicacions","Instal·lació i manteniment",
        "Maritimopesquera","Química","Sanitat","Seguretat i medi ambient",
        "Serveis socioculturals i a la comunitat","Tèxtil, confecció i pell",
        "Transport i manteniment de vehicles"
    )

    // Confirmed names/codes from the official XTEC Informàtica i comunicacions
    // cycle listing. Modules are only examples; the official curriculum must
    // be consulted for the current RA/criteria and the 2024+ reorganization.
    val verifiedProgrammes=listOf(
        FpProgramme("ic10","Sistemes microinformàtics i xarxes","cfgm",
            "Informàtica i comunicacions",INFO_SOURCE,listOf(
                "Muntatge i manteniment d'equips",
                "Sistemes operatius monolloc",
                "Aplicacions ofimàtiques",
                "Sistemes operatius en xarxa",
                "Xarxes locals",
                "Seguretat informàtica",
                "Serveis en xarxa",
                "Aplicacions web"
            )),
        FpProgramme("ica0","Administració de sistemes informàtics en xarxa",
            "cfgs","Informàtica i comunicacions",INFO_SOURCE),
        FpProgramme("ica1","Administració de sistemes informàtics en xarxa, perfil ciberseguretat",
            "cfgs","Informàtica i comunicacions",INFO_SOURCE),
        FpProgramme("icb0","Desenvolupament d'aplicacions multiplataforma",
            "cfgs","Informàtica i comunicacions",INFO_SOURCE),
        FpProgramme("icb1","Desenvolupament d'aplicacions multiplataforma, perfil logística",
            "cfgs","Informàtica i comunicacions",INFO_SOURCE),
        FpProgramme("icb2","Desenvolupament d'aplicacions multiplataforma, perfil videojocs i oci digital",
            "cfgs","Informàtica i comunicacions",INFO_SOURCE),
        FpProgramme("icc0","Desenvolupament d'aplicacions web",
            "cfgs","Informàtica i comunicacions",INFO_SOURCE),
        FpProgramme("icc1","Desenvolupament d'aplicacions web, perfil bioinformàtica",
            "cfgs","Informàtica i comunicacions",INFO_SOURCE)
    )
    // Shared technical subjects only. Specialisation modules come from regional plans.
    private val asix=listOf("Implantació de sistemes operatius","Planificació i administració de xarxes",
        "Fonaments de maquinari","Gestió de bases de dades","Llenguatges de marques i sistemes de gestió d'informació",
        "Administració de sistemes operatius","Serveis de xarxa i Internet","Implantació d'aplicacions web",
        "Administració de sistemes gestors de bases de dades","Seguretat i alta disponibilitat")
    private val development=listOf("Sistemes informàtics","Bases de dades","Programació",
        "Llenguatges de marques i sistemes de gestió d'informació","Entorns de desenvolupament")
    private val dam=development+listOf("Accés a dades","Desenvolupament d'interfícies",
        "Programació multimèdia i dispositius mòbils","Programació de serveis i processos","Sistemes de gestió empresarial")
    private val daw=development+listOf("Desenvolupament web en entorn client","Desenvolupament web en entorn servidor",
        "Desplegament d'aplicacions web","Disseny d'interfícies web")
    fun cycles(grade:String)=verifiedProgrammes.filter { it.grade==grade }.map { p ->
        p.copy(moduleHints=when(p.id.take(3)) {
            "ica" -> asix
            "icb" -> dam
            "icc" -> daw
            else -> p.moduleHints
        })
    }
    fun officialLink(grade:String,programme:String)=
        verifiedProgrammes.firstOrNull { it.grade==grade && it.id==programme }?.officialUrl
            ?: FP_SOURCE
}
