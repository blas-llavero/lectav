package com.blasllavero.lectav

import org.json.JSONObject
import org.junit.Test
import org.junit.Assert.*
import java.io.File

class CataloguePacksTest {
    private val dir=File("src/main/assets/packs")
    private val entries=CataloguePacks.entries(JSONObject(File("../catalogue/distribution-hold.json").readText()).getJSONObject("held"))
    private fun load(e:CataloguePacks.Entry)=TerritoryPacks.parse(JSONObject(File(dir,e.file).readText()))

    @Test fun emptyPublicIndex() { assertEquals(0,JSONObject(File(dir,"index.json").readText()).length()) }

    @Test fun allPacksHaveValidTerritoriesAndSubjects() {
        val geo=WorldTerritoryCatalogue.loadFromJson(File(dir.parentFile,"geo/country-regions.json").readText())
        val valid=geo.keys+geo.values.flatMap { it.second.map { area -> area.code } }
        val ids=mutableSetOf<String>()
        for(e in entries) {
            assertTrue(e.territory,e.territory in valid)
            val pack=load(e)
            assertEquals(pack.stages.map { it.id }.toSet(),pack.programmes.map { it.pathway }.toSet())
            for(p in pack.programmes) {
                assertTrue(ids.add(e.territory+"|"+p.pathway+"|"+p.id))
                assertTrue(p.name.isNotBlank() && p.subjects.all { it.name.isNotBlank() })
            }
        }
        assertTrue(ids.size>=53)
    }

    @Test fun regionRetainsNationalAndLocalCourses() {
        val national=load(entries.first { it.id=="es-bach" })
        val madrid=load(entries.first { it.id=="madrid-primaria" })
        val both=CataloguePacks.combine(national,madrid)
        assertTrue(both.programmes.any { it.pathway=="batx" })
        assertTrue(both.programmes.any { it.pathway=="primaria" })
        assertEquals(both.programmes.size,CataloguePacks.combine(both,madrid).programmes.size)
        assertFalse(national.programmes.any { it.id.startsWith("md-") })
    }

    @Test fun activeRevisionIsFrozenWhileNewPacksAndNewYearsLoad() {
        assertEquals(1,CataloguePacks.version(2026,2026,1,2))
        assertEquals(2,CataloguePacks.version(2026,2027,1,2))
        assertEquals(2,CataloguePacks.version(-1,2026,0,2))
        assertEquals(3,CataloguePacks.version(2026,2027,3,2))
    }

    @Test fun hourlyChecksDoNotReplaceAnActiveCurriculum() {
        assertTrue(CataloguePacks.due(0,100))
        assertFalse(CataloguePacks.due(100,3600099))
        assertTrue(CataloguePacks.due(100,3600100))
        assertTrue(CataloguePacks.due(100,99))
        assertEquals(1,CataloguePacks.version(2026,2026,1,2))
    }

    @Test fun certifiedHoursMatchModuleTotals() {
        val courses=load(entries.first { it.id=="es-cert-ifc" }).programmes
        assertTrue(courses.size>=11)
        for(course in courses) {
            val total=course.subjects.sumOf { it.schedule!!.hours }
            assertTrue(total>0 && course.subjects.all { it.schedule!!.courseHours==total })
        }
        assertEquals(560,courses.single { it.id=="ifcd0110" }.subjects.sumOf { it.schedule!!.hours })
        assertEquals(590,courses.single { it.id=="ifcd0210" }.subjects.sumOf { it.schedule!!.hours })
    }
}
