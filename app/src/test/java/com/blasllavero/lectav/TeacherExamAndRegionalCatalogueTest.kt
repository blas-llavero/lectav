package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class TeacherExamAndRegionalCatalogueTest {
    @Test fun catalanFpSeedIncludesConfirmedMiddleAndHigherGradeCycles() {
        assertTrue(FpCatalunyaCatalogue.cycles("cfgm").any { it.id=="ic10" })
        assertTrue(FpCatalunyaCatalogue.cycles("cfgs").any { it.id=="ica0" })
        assertTrue(FpCatalunyaCatalogue.families.contains("Sanitat"))
        assertTrue(FpCatalunyaCatalogue.cycles("cfgm").all {
            it.officialUrl.startsWith("https://xtec.gencat.cat/")
        })
    }

    @Test fun internationalCatalogueCannotReplaceTerritoryOrFabricateRawLearningOutcomes() {
        val data="""{"country":"GB","region":"GB-ENG","programmes":[
          {"id":"course_a","name":"Example Technical Programme",
           "pathway":"cfgm","family":"Example family",
           "sourceUrl":"https://www.gov.uk/",
           "subjects":[{"id":"mod_a","name":"Example applied module",
            "raSummary":"","criteriaSummary":"",
            "sourceUrl":"https://www.gov.uk/"}]}
        ]}"""
        val parsed=RegionalCurriculumCatalogue.parseResponse(data,"GB","GB-ENG")
        assertEquals(1,parsed.programmes.size)
        assertTrue(parsed.programmes.first().aiProposal)
        assertEquals("",parsed.programmes.first().subjects.first().raSummary)
        assertThrows(IllegalArgumentException::class.java) {
            RegionalCurriculumCatalogue.parseResponse(data,"ES","ES-CT")
        }
    }

    @Test fun teacherExamSimulationSeparatesIdoneityAndOppositionFormats() {
        val course=SavedCourse("teacher|ES-CT|cfgm|ic10|example_1","teacher",
            "cfgm","ic10","example_1",0)
        val eligibility=TeacherExamReferences.prompt(course,"Xarxes",
            "idoneitat","oral","Dispositius de xarxa","Català","")
        val opposition=TeacherExamReferences.prompt(course,"Xarxes",
            "oposicions","escrita","Dispositius de xarxa","Català","")
        assertTrue(eligibility.contains("90 min"))
        assertTrue(eligibility.contains("30 min"))
        assertTrue(opposition.contains("CONVOCATÒRIA"))
        assertTrue(eligibility.contains("RA"))
        assertFalse(opposition.contains("90 min"))
    }

    @Test fun fpPlansDoNotClaimThirtyMandatorySessions() {
        assertTrue(AutomaticIndexGenerator.validSessionCount("cfgm",12))
        assertTrue(AutomaticIndexGenerator.validSessionCount("cfgs",24))
        assertFalse(AutomaticIndexGenerator.validSessionCount("cfgm",30))
        assertTrue(AutomaticIndexGenerator.validSessionCount("eso",30))
        assertFalse(AutomaticIndexGenerator.validSessionCount("eso",12))
    }

    @Test fun rejectsUnsafeTerritoryCodes() {
        assertTrue(RegionalCurriculumCatalogue.validTerritory("ES","ES-CT"))
        assertTrue(RegionalCurriculumCatalogue.validTerritory("US","US-CA"))
        assertFalse(RegionalCurriculumCatalogue.validTerritory("UK","../../tmp"))
        assertFalse(RegionalCurriculumCatalogue.validTerritory("ES/","ES-CT"))
    }
}
