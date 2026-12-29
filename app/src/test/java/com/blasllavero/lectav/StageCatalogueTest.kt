package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class StageCatalogueTest {
    @Test fun noHeldProgrammesInLocalOrPackagedCatalogue() {
        for(country in listOf("ES","FR","GB"))
            for(stage in supportedStages)
                assertTrue(StageCatalogue.local(country,"",stage).isEmpty())
        val root=org.json.JSONObject(java.io.File("build/reviewedAssets/territories.json").readText())
        assertEquals(setOf("ES"),root.keys().asSequence().toSet())
        val pack=TerritoryPacks.parse(root.getJSONObject("ES"))
        val courses=pack.programmes
        assertEquals(listOf("es-ei-ciclo-1","es-ei-ciclo-2","es-ep-ciclo-1",
            "es-ep-ciclo-2","es-ep-ciclo-3"),courses.map { it.id })
        assertEquals(listOf(3,4,7,7,8),courses.map { it.subjects.size })
        assertEquals(listOf(0,0,1030,1035,1085),courses.map { p ->
            p.subjects.sumOf { it.schedule!!.hours }
        })
        val selected=courses.single { it.pathway=="primaria" && it.id=="es-ep-ciclo-2" }
        val maths=selected.subjects.single { it.id=="ep-7" }
        assertEquals("Matemáticas",maths.name)
        assertEquals(185,maths.schedule!!.hours)
        assertTrue(courses.none { it.pathway=="cert" })
        val notices=java.io.File("build/reviewedAssets/catalogue-notices.txt").readText()
        for(p in courses) assertTrue(notices.contains(p.sourceUrl))
    }

    @Test fun mergingPersonalSubjectsPreservesAdditionalModules() {
        val raw="""{"country":"ES","region":"ES-CT","programmes":[
            {"id":"own-test","name":"Demo","pathway":"cert",
            "modules":[{"code":"abc01","name":"Module A"},{"code":"abc02","name":"Module B"}]}]}"""
        val local=RegionalCurriculumCatalogue.parseResponse(raw,"ES","ES-CT").programmes
        val base=local.single()
        assertEquals(2,base.subjects.size)
        val edited=base.copy(subjects=listOf(base.subjects.first().copy(name="Updated")))
        val merged=StageCatalogue.combine(local,listOf(edited)).single()
        assertEquals(listOf("Updated","Module B"),merged.subjects.map { it.name })
    }

    @Test fun restoreOnlyPersonalProgrammes() {
        val raw=org.json.JSONObject("""{"ownSchema":1,"country":"ES","region":"ES-CT",
            "programmes":[{"id":"own-test","name":"Test course","pathway":"eso","family":"Personal",
            "subjects":[{"id":"own-0","name":"Test subject"}]}]}""")
        assertEquals("own-test",RegionalCurriculumCatalogue.checkedPersonal(raw).programmes.single().id)
        raw.getJSONArray("programmes").getJSONObject(0).put("id","archived")
        assertThrows(IllegalArgumentException::class.java) { RegionalCurriculumCatalogue.checkedPersonal(raw) }
    }
}
