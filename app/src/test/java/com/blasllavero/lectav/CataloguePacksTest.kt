package com.blasllavero.lectav

import org.json.JSONObject
import org.junit.Test
import org.junit.Assert.*
import java.io.File

class CataloguePacksTest {
    private val dir=File("src/main/assets/packs")
    private val entries=CataloguePacks.entries(JSONObject(File("../catalogue/distribution-hold.json").readText()).getJSONObject("held"))
    private fun sample(stage:String)=TerritoryPacks.parse(JSONObject("""
        {"scope":"test","stages":{"$stage":"Test"},"courses":[["$stage","test-$stage","Demo","https://example.org/",
        [["Demo A",10,{"kind":"bloc","hours":10,"count":1,"courseHours":30}],
         ["Demo B",20,{"kind":"bloc","hours":20,"count":1,"courseHours":30}]]]]}
    """))

    @Test fun emptyPublicIndex() { assertEquals(0,JSONObject(File(dir,"index.json").readText()).length()) }

    @Test fun heldPacksAreAbsent() {
        assertTrue(entries.isNotEmpty())
        for(e in entries) assertFalse(e.file,File(dir,e.file).exists())
        assertEquals(setOf("index.json"),dir.list()!!.toSet())
    }

    @Test fun regionRetainsNationalAndLocalCourses() {
        val national=sample("batx")
        val madrid=sample("primaria")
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
        val courses=sample("cert").programmes
        assertEquals(1,courses.size)
        for(course in courses) {
            val total=course.subjects.sumOf { it.schedule!!.hours }
            assertTrue(total>0 && course.subjects.all { it.schedule!!.courseHours==total })
        }
        assertEquals(30,courses.single().subjects.sumOf { it.schedule!!.hours })
    }
}
