package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class StageCatalogueTest {
    @Test fun allLocalStagesHaveSubjects() {
        for(stage in listOf("infantil","primaria"))
            assertTrue(StageCatalogue.local("ES","ES-CT",stage).isEmpty())
        for(stage in listOf("cert")) {
            val courses=StageCatalogue.local("ES","ES-CT",stage)
            assertEquals(6,courses.distinctBy { it.id }.size)
            courses.forEach { p ->
                assertTrue(p.subjects.isNotEmpty())
                assertEquals(p.subjects.size,p.subjects.distinctBy { it.id }.size)
                assertTrue(p.subjects.all { it.reference.startsWith("https://") })
            }
            assertTrue(StageCatalogue.local("GB","GB-ENG",stage).isEmpty())
        }
        assertEquals(listOf(6,5,4,4,5,4),StageCatalogue.local("ES","ES-CT","cert").map { it.subjects.size })
        for(stage in listOf("cfgm","cfgs"))
            assertTrue(FpCatalunyaCatalogue.cycles(stage).all { it.moduleHints.isNotEmpty() })
    }

    @Test fun partialImportDoesNotHideCertificateModules() {
        val raw="""{"country":"ES","region":"ES-CT","programmes":[
            {"id":"IFCT0109","name":"Seguretat informàtica","pathway":"cert",
            "modules":[{"code":"MF0486_3","name":"Seguretat en equips"}]}]}"""
        val r=RegionalCurriculumCatalogue.parseResponse(raw,"ES","ES-CT")
        val merged=StageCatalogue.combine(StageCatalogue.local("ES","ES-CT","cert"),r.programmes)
        val modules=merged.single { it.id=="ifct0109" }.subjects
        assertEquals(6,modules.size)
        assertEquals("Seguretat en equips",modules.first().name)
        assertTrue(modules.any { it.id=="mp0175" })
    }
}
