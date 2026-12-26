// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.content.Context

internal val supportedStages=setOf("infantil","primaria","eso","batx","cfgm","cfgs","cert","grau","master")

internal fun SavedCourse.programme(context:Context):RegionalProgramme? =
    RegionalCurriculumCatalogue.programmes(context,countryCode,regionCode,pathway)
        .firstOrNull { it.id==course }

internal fun SavedCourse.teachingLevel(context:Context):String {
    val name=programme(context)?.name ?:course
    return name+when(pathway) {
        "infantil" -> " · Propostes breus de joc, exploració i observació amb supervisió adulta, adaptades a l'edat. Sense exigir lectura, escriptura ni exàmens."
        "primaria" -> " · Llenguatge adequat al curs, exemples concrets, activitats manipulatives i suport gradual."
        else -> ""
    }
}

internal object StageCatalogue {
    private const val boe="https://www.boe.es/buscar/doc.php?id=BOE-A-2011-10055"
    private const val early="https://xtec.gencat.cat/ca/curriculum/infantil/decret-21-2023"
    private const val primary="https://xtec.gencat.cat/ca/curriculum/primaria/"
    private fun certificate(code:String,title:String,vararg modules:String)=
        RegionalProgramme(code.lowercase(),"$code · $title","cert","Informàtica i comunicacions",
            modules.map { RegionalSubject(it.substringBefore(' ').lowercase(),it,"","",boe) },boe,false)

    // RD 686/2011, annexes I–VI. Reference plans, not a list of active providers.
    private const val os="MF0219_2 Instal·lació i configuració de sistemes operatius"
    private const val services="MF0490_3 Gestió de serveis en el sistema informàtic"
    private val certificates=listOf(
        certificate("IFCT0109","Seguretat informàtica",
            "MF0486_3 Seguretat en equips informàtics","MF0487_3 Auditoria de seguretat informàtica",
            "MF0488_3 Gestió d'incidents de seguretat informàtica",
            "MF0489_3 Sistemes segurs d'accés i transmissió de dades",services,
            "MP0175 Pràctiques de seguretat informàtica"),
        certificate("IFCT0209","Sistemes microinformàtics",os,
            "MF0220_2 Implantació dels elements de la xarxa local",
            "MF0221_2 Instal·lació i configuració d'aplicacions informàtiques",
            "MF0222_2 Aplicacions microinformàtiques","MP0177 Pràctiques de sistemes microinformàtics"),
        certificate("IFCT0309","Muntatge i reparació de sistemes microinformàtics",
            "MF0953_2 Muntatge d'equips microinformàtics",os,
            "MF0954_2 Reparació d'equipament microinformàtic","MP0179 Pràctiques de muntatge i reparació"),
        certificate("IFCT0409","Domòtica, immòtica, control d'accessos i videovigilància",
            services,"MF1219_3 Implantació i manteniment de sistemes domòtics i immòtics",
            "MF1220_3 Implantació i manteniment de sistemes de control d'accessos, presència i videovigilància",
            "MP0236 Pràctiques de domòtica, control d'accessos i videovigilància"),
        certificate("IFCT0509","Administració de serveis d'Internet",
            "MF0495_3 Administració de serveis web","MF0496_3 Administració de serveis de missatgeria electrònica",
            "MF0497_3 Administració de serveis de transferència de fitxers i continguts multimèdia",
            services,"MP0267 Pràctiques d'administració de serveis d'Internet"),
        certificate("IFCT0609","Programació de sistemes informàtics",services,
            "MF0964_3 Desenvolupament de programari per a la gestió de sistemes",
            "MF0965_3 Desenvolupament de programari orientat a components",
            "MP0274 Pràctiques de programació de sistemes informàtics")
    )

    fun local(country:String,region:String,stage:String):List<RegionalProgramme> {
        if(country!="ES")return emptyList()
        if(stage=="cert")return certificates
        val cat=region=="ES-CT"
        val infant=stage=="infantil"
        if(!infant && stage!="primaria")return emptyList()
        val url=if(cat) { if(infant)early else primary }
            else if(infant)"https://www.boe.es/eli/es/rd/2022/02/01/95"
            else "https://www.boe.es/eli/es/rd/2022/03/01/157"
        val family=if(infant)"Educació infantil" else "Educació primària"
        val areas=when {
            infant && cat -> listOf("Autonomia i confiança","Comunicació amb diferents llenguatges",
                "Descoberta de l'entorn amb curiositat","Participació en la diversitat del món")
            infant -> listOf("Crecimiento en armonía","Descubrimiento y exploración del entorno",
                "Comunicación y representación de la realidad")
            cat -> listOf("Matemàtiques","Llengua catalana i literatura","Llengua castellana i literatura",
                "Llengua estrangera","Coneixement del medi natural, social i cultural","Educació artística","Educació física")
            else -> listOf("Matemáticas","Lengua castellana y literatura","Lengua extranjera",
                "Conocimiento del medio natural, social y cultural","Educación artística","Educación física")
        }
        return (0..5).map { i ->
            val year=if(infant)i else i+1
            val label=if(infant)"I$i ($i–${i+1} anys)" else listOf("1r","2n","3r","4t","5è","6è")[i]
            val names=if(!infant && year>=5)areas+if(cat)"Educació en valors cívics i ètics" else "Educación en valores cívicos y éticos" else areas
            RegionalProgramme(stage+year,"$family · $label",stage,family,
                names.mapIndexed { j,n -> RegionalSubject(stage+"_area_"+j,n,"","",url) },url,false)
        }
    }

    fun combine(local:List<RegionalProgramme>,remote:List<RegionalProgramme>):List<RegionalProgramme> {
        val byId=local.associateBy { it.id }.toMutableMap()
        for(p in remote) {
            val base=byId[p.id]
            val extras=base?.subjects.orEmpty().filter { m ->
                p.subjects.none { it.id==m.id || it.name.equals(m.name,true) }
            }
            byId[p.id]=p.copy(subjects=p.subjects+extras,sourceUrl=p.sourceUrl.ifBlank { base?.sourceUrl.orEmpty() })
        }
        return byId.values.filter { it.subjects.isNotEmpty() }
    }
}
