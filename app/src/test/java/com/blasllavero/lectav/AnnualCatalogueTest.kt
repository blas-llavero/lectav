package com.blasllavero.lectav

import java.time.LocalDate
import org.json.*
import org.junit.Assert.*
import org.junit.Test

class AnnualCatalogueTest {
    @Test fun noTruncationOrDuplicateTrainingUnits() {
        val rows=JSONArray()
        repeat(610) { i ->
            val item=JSONObject().put("codiespecialitat","CODE$i").put("desccat","Pàgines web")
                .put("famprofdesccat","Família $i").put("modulformcodi","MF0950_2")
                .put("modulformdesccat","Construcció")
            rows.put(item).put(item)
        }
        val list=AnnualCatalogue.parse(AnnualCatalogue.SOC,rows.toString())
        assertEquals(610,list.size)
        assertTrue(list.all { it.subjects.size==1 })
        for(q in listOf("pagines web","mf0950","familia","code"))
            assertTrue(AnnualCatalogue.matches(list.first(),q))
    }
    @Test fun distinctStagesAndRollover() {
        val data="""[{"codi_cicle_formatiu":"CFPM    AR60","nom_cicle_formatiu":"Activitats",
            "codi_modul":"1329_AR60","nom_modul":"Itineraris"},
            {"codi_cicle_formatiu":"CFPS    ICA0","nom_cicle_formatiu":"Sistemes",
            "codi_modul":"0369_ICA0","nom_modul":"Sistemes"}]"""
        assertEquals(setOf("cfgm","cfgs"),AnnualCatalogue.parse(AnnualCatalogue.FP,data).map { it.pathway }.toSet())
        assertEquals(2026,AnnualCatalogue.cycle(LocalDate.parse("2027-06-30"),6))
        assertEquals(2027,AnnualCatalogue.cycle(LocalDate.parse("2027-07-01"),6))
    }
    @Test fun schoolCatalogue() {
        val file=java.io.File("../catalogue/ES-CT.json")
        val courses=AnnualCatalogue.parse(AnnualCatalogue.SCHOOL,file.readText())
        assertEquals(setOf("primaria","infantil","eso","batx"),courses.map { it.pathway }.toSet())
    }

    // Public endpoints can be unavailable. Report live coverage separately from deterministic tests.
    @Test fun publicDataSmokeCheck() {
        if(System.getenv("CI")!="true")return
        for(feed in listOf(AnnualCatalogue.SOC,AnnualCatalogue.FP,AnnualCatalogue.SCHOOL)) {
            val result=runCatching {
                val data=AnnualCatalogue.download(feed,AnnualCatalogue.cycle(LocalDate.now(),6))
                val list=AnnualCatalogue.parse(feed,data)
                "programmes=${list.size} families=${list.map { it.family }.distinct().size} "+
                    "noHours=${list.sumOf { p -> p.subjects.count { it.schedule==null } }} empty=${list.filter { it.subjects.isEmpty() }.map { it.name }.take(5)} web=${list.find { it.id=="ifcd0110" }?.subjects?.map { it.id+"="+it.schedule?.hours }}"
            }.getOrElse { it.toString().take(180) }
            println("LECTAV catalogue $feed $result")
        }
    }
}
