package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class StageCatalogueTest {
    @Test fun noHeldProgrammesInLocalOrPackagedCatalogue() {
        for(country in listOf("ES","FR","GB"))
            for(stage in supportedStages)
                assertTrue(StageCatalogue.local(country,"",stage).isEmpty())
        val root=org.json.JSONObject(java.io.File("build/reviewedAssets/territories.json").readText())
        assertEquals(0,root.length())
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
