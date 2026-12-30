// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.content.Context

internal val supportedStages=setOf("infantil","primaria","eso","batx","cfgm","cfgs","cert","grau","master","adults","pfi","cfgb")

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
    // Only personal programmes until a version has cleared the rights gate.
    fun local(country:String,region:String,stage:String):List<RegionalProgramme> = emptyList()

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
