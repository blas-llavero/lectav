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
        assertEquals("3er",path[1])
        assertEquals("Matemàtiques",path[2])
        assertEquals("Trimestre_1",path[3])
        assertEquals("UD1",path[4])
        assertEquals("Sessió_02",path[5])
        assertEquals("UD2",AutomaticExportFolder.relativePath(course,unit,1,1,"ca")[4])
        assertEquals("Trimester_1",
            AutomaticExportFolder.relativePath(course,unit,0,2,"en")[3])
    }

    @get:org.junit.Rule val temporary = org.junit.rules.TemporaryFolder()

    @Test fun legacyAndLocalizedDownloadsCoexistWithoutMovingSavedFiles() {
        val course=SavedCourse("id","teacher","eso","eso3","Demo",0L)
        val unit=TopicPlan(id="a",title="Demo",sessions=2,source="teacher",trimester=1)
        val root=temporary.newFolder("Lectav")
        val old=root.resolve("ESO/3er/Demo/Trimestre_1/UD1/Session_02/demo.pdf")
        assertTrue(old.parentFile.mkdirs())
        old.writeText("old")
        val saved=old.toURI()
        val legacy=AutomaticExportFolder.relativePath(course,unit,0,2,"ca",legacySession=true)
        assertEquals(old.parentFile,root.resolve(legacy.joinToString("/")))
        val fresh=AutomaticExportFolder.relativePath(course,unit,0,2,"ca")
        val target=root.resolve(fresh.joinToString("/")).resolve("demo.pdf")
        assertEquals("Sessió_02",target.parentFile.name)
        assertTrue(target.parentFile.mkdirs())
        target.writeText("new")
        assertEquals("old",java.io.File(saved).readText())
        assertEquals("new",target.readText())
        assertEquals("Session_02",AutomaticExportFolder.relativePath(course,unit,0,2,"en").last())
    }

    @Test fun maliciousPathSymbolsAreSanitized() {
        val course=SavedCourse("id","teacher","eso","eso3",
            "../Maths: Unit / A",0L)
        val unit=TopicPlan(id="../../escape",title="Title",
            sessions=1,source="teacher",trimester=1)
        val path=AutomaticExportFolder.relativePath(course,unit,0,1,"ca")
        assertTrue(path.all { ".." !in it && '/' !in it && '\\' !in it })
        assertEquals(6,path.size)
    }
}
