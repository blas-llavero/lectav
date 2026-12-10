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
        val path=AutomaticExportFolder.relativePath(course,unit,0,2,"ca")
        assertEquals("ESO",path[0])
        assertEquals("3n_ESO",path[1])
        assertEquals("Matemàtiques",path[2])
        assertEquals("Trimestre_1",path[3])
        assertEquals("UD1",path[4])
        assertEquals("Sessio_02",path[5])
        assertEquals("UD2",AutomaticExportFolder.relativePath(course,unit,1,1)[4])
    }

    @Test fun englishAndSpanishExportsUseLocalizedDirectories() {
        val course=SavedCourse(
            id="teacher|ES-CT|eso|eso3|matemat",role="teacher",
            pathway="eso",course="eso3",subject="Matemàtiques",
            lastOpenedAt=0L
        )
        val unit=TopicPlan(
            id="t1-u1-a1b2c3d4",title="Fractions",sessions=3,
            source="teacher",trimester=1
        )
        val english=AutomaticExportFolder.relativePath(course,unit,0,2,"en")
        assertEquals("ESO_3",english[1])
        assertEquals("Term_1",english[3])
        assertEquals("Session_02",english[5])
        val spanish=AutomaticExportFolder.relativePath(course,unit,0,2,"es")
        assertEquals("3_ESO",spanish[1])
        assertEquals("Trimestre_1",spanish[3])
        assertEquals("Sesion_02",spanish[5])
    }

    @Test fun maliciousPathSymbolsAreSanitized() {
        val course=SavedCourse("id","teacher","eso","eso3",
            "../Maths: Unit / A",0L)
        val unit=TopicPlan(id="../../escape",title="Title",
            sessions=1,source="teacher",trimester=1)
        val path=AutomaticExportFolder.relativePath(course,unit,0,1)
        assertTrue(path.all { ".." !in it && '/' !in it && '\\' !in it })
        assertEquals(6,path.size)
    }
}
