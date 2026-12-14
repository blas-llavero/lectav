package com.blasllavero.lectav

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AutomaticExportPathTest {
    @Test fun courseUnitAndSessionDirectoriesAreStable() {
        val course=SavedCourse(
            id="teacher|ES-CT|eso|eso3|matemat",role="teacher",
            pathway="eso",course="eso3",subject="Matemàtiques",
            lastOpenedAt=0L
        )
        val unit=TopicPlan(
            id="t1-u1-a1b2c3d4",title="Fractions",sessions=3,
            source="teacher",trimester=1
        )
        val path=AutomaticExportPath.relativePath("ca",course,unit,0,2)
        assertEquals("ESO",path[0])
        assertEquals("3er",path[1])
        assertEquals("Matemàtiques",path[2])
        assertEquals("Trimestre_1",path[3])
        assertEquals("UD1",path[4])
        assertEquals("Sessió_02",path[5])
        assertEquals(path.take(5)+"Session_02",
            AutomaticExportPath.relativePath("ca",course,unit,0,2,legacySession=true))
        assertEquals(
            listOf("ESO","3er","Matemàtiques","Trimester_1","UD1","Session_02"),
            AutomaticExportPath.relativePath("en",course,unit,0,2)
        )
        assertEquals("UD2",AutomaticExportPath.relativePath("ca",course,unit,1,1)[4])
    }

    @Test fun localizedDownloadsKeepTheSessionNumberAndCustomTreesKeepTheirSpelling() {
        val course=SavedCourse("id","teacher","eso","eso3","Maths",0L)
        val unit=TopicPlan("id","Title",100,"teacher")
        for((code,label) in mapOf("ca" to "Sessió","es" to "Sesión","fr" to "Séance",
            "pt" to "Sessão","de" to "Sitzung","ar" to "جلسة","hi" to "सत्र",
            "zh" to "课时","ja" to "授業","en" to "Session","unknown" to "Session")) {
            assertEquals("${label}_100",AutomaticExportPath.relativePath(code,course,unit,0,100).last())
            assertEquals("Session_01",
                AutomaticExportPath.relativePath(code,course,unit,0,1,legacySession=true).last())
        }
    }

    @Test fun maliciousPathSymbolsAreSanitized() {
        val course=SavedCourse("id","teacher","eso","eso3",
            "../Maths: Unit / A",0L)
        val unit=TopicPlan(id="../../escape",title="Title",
            sessions=1,source="teacher",trimester=1)
        val path=AutomaticExportPath.relativePath("ca",course,unit,0,1)
        assertTrue(path.all { ".." !in it && '/' !in it && '\\' !in it })
        assertEquals(6,path.size)
    }
}
