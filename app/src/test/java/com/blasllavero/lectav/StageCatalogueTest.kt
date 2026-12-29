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
            "es-ep-ciclo-2","es-ep-ciclo-3","es-eso-1-3","es-eso-4","es-eso-etapa"),courses.map { it.id })
        assertEquals(listOf(3,4,7,7,8,11,17,1),courses.map { it.subjects.size })
        assertEquals(listOf(0,0,1030,1035,1085),courses.take(5).map { p ->
            p.subjects.sumOf { it.schedule!!.hours }
        })
        val selected=courses.single { it.pathway=="primaria" && it.id=="es-ep-ciclo-2" }
        val maths=selected.subjects.single { it.id=="ep-7" }
        assertEquals("Matemáticas",maths.name)
        assertEquals(185,maths.schedule!!.hours)
        assertTrue(courses.none { it.pathway=="cert" })
        val eso=courses.filter { it.pathway=="eso" }
        val first=eso.single { it.id=="es-eso-1-3" }.subjects
        assertEquals(1840,first.sumOf { it.schedule!!.hours })
        assertEquals(260,first.single { it.name=="Matemáticas" }.schedule!!.hours)
        val fourth=eso.single { it.id=="es-eso-4" }.subjects
        val options=fourth.filter { it.name.endsWith("(elegir 3 de 10)") }
        assertEquals(10,options.size)
        assertTrue(options.all { it.schedule!!.hours==65 })
        val alternatives=fourth.filter { it.id.startsWith("eso-mat-") }
        assertEquals(setOf("eso-mat-a","eso-mat-b"),alternatives.map { it.id }.toSet())
        for (math in alternatives) {
            val plan=(fourth-options-alternatives)+math+options.take(3)
            assertEquals(645,plan.sumOf { it.schedule!!.hours })
        }
        val values=eso.flatMap { it.subjects }.single { it.id=="eso-12" }
        assertEquals(35,values.schedule!!.hours)
        assertEquals(values,eso.single { it.id=="es-eso-etapa" }.subjects.single())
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
