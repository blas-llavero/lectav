package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class TerritoryCurriculumPolicyTest {
    private val ukSample = """
        {"country":"GB","region":"GB-ENG",
         "laws":[{"scope":"national",
          "title":"Sample education rule requiring teacher verification",
          "url":"https://www.gov.uk/education",
          "summary":"Provisional reference, not legally verified"}],
         "pathways":[{"id":"cert","name":"Locally mapped certification"}]}
    """.trimIndent()

    @Test fun curatedCataloniaShowsNationalAndRegionalReferenceLayers() {
        val p=TerritoryCurriculumPolicy.curated("ES","ES-CT")!!
        assertTrue(p.laws.any { it.scope=="national" &&
            it.url.contains("boe.es") })
        assertTrue(p.laws.any { it.scope=="regional" &&
            it.url.contains("xtec.gencat.cat") })
        assertEquals(supportedStages,p.pathways.map { it.id }.toSet())
        assertEquals("Formació de persones adultes · CFA",p.pathways.single { it.id=="adults" }.name)
        assertTrue(TerritoryCurriculumPolicy.curated("ES","ES-MD")!!.pathways.none { it.id=="adults" })
        assertTrue(p.status=="curated-links")
    }

    @Test fun otherCountriesMustNotReceiveSpanishCurriculum() {
        assertNull(TerritoryCurriculumPolicy.curated("US","US-CA"))
        val result=TerritoryCurriculumPolicy.parseResponse(
            ukSample,"GB","GB-ENG")
        assertEquals(listOf("cert"),result.pathways.map { it.id })
        assertEquals("provisional",result.status)
        assertFalse(result.laws.any { it.url.contains("boe.es") })
    }

    @Test fun rejectsMismatchedTerritoryAndInsecureLawUrls() {
        assertThrows(IllegalArgumentException::class.java) {
            TerritoryCurriculumPolicy.parseResponse(ukSample,"US","US-CA")
        }
        assertThrows(IllegalArgumentException::class.java) {
            TerritoryCurriculumPolicy.parseResponse(
                ukSample.replace("https://","http://"),"GB","GB-ENG")
        }
    }

    @Test fun territorySnapshotKeepsOnlyMatchingCourseAndPlans() {
        val c1=SavedCourse("teacher|ES-CT|eso|eso3|matematiques",
            "teacher","eso","eso3","matematiques",1,"ES","ES-CT")
        val c2=SavedCourse("teacher|US-CA|cert|test|sample",
            "teacher","cert","test","sample",1,"US","US-CA")
        val settings=SavedSettings(
            countryCode="ES",regionCode="ES-CT",
            pathway="eso",course="eso3",subject="matematiques",
            savedCourses=listOf(c1,c2))
        val plans="""[{"key":"ES-CT|eso|eso3|matematiques","topics":[]},
          {"key":"US-CA|cert|test|sample","topics":[]}]"""
        val backup=CurriculumConfigurationArchive.makeSnapshot(
            settings,TerritoryCurriculumPolicy.curated("ES","ES-CT")!!,
            null,plans,"ca")
        val parsed=CurriculumConfigurationArchive.parse(backup)
        assertEquals("ES-CT",parsed.region)
        assertEquals("ca",parsed.selectedLanguage)
        assertEquals(1,parsed.courses.size)
        assertTrue(parsed.plans.contains("ES-CT"))
        assertFalse(parsed.plans.contains("US-CA"))
        assertFalse(backup.contains("oauth"))
    }

    @Test fun exportedCountryCalendarIsRestoredWithoutRequiringApi() {
        val settings=SavedSettings(countryCode="ES",regionCode="ES-CT")
        val archived=CurriculumConfigurationArchive.makeSnapshot(
            settings,TerritoryCurriculumPolicy.curated("ES","ES-CT")!!,
            null,"[]","ca",AcademicCalendarMonths(10,5))
        val restored=CurriculumConfigurationArchive.parse(archived)
        assertEquals(10,restored.academicCalendar?.start)
        assertEquals(5,restored.academicCalendar?.end)
        assertEquals("ca",restored.selectedLanguage)
    }

    @Test fun unknownBackupVersionRejected() {
        val settings=SavedSettings()
        val backup=CurriculumConfigurationArchive.makeSnapshot(
            settings,TerritoryCurriculumPolicy.curated("ES","ES-CT")!!,
            null,"[]","interface")
        assertThrows(IllegalArgumentException::class.java) {
            CurriculumConfigurationArchive.parse(
                backup.replace("\"version\": 1","\"version\": 900"))
        }
    }
}
