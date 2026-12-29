package com.blasllavero.lectav

import org.json.JSONObject
import org.junit.Test
import org.junit.Assert.*

class SharedStudyTest {
    private val teacher=SavedCourse("teacher|ES-CT|eso|eso1|math","teacher","eso","eso1","math",0)
    @Test fun studentSeesTeacherContentWithoutCreatingDuplicates() {
        val settings=SavedSettings(activeRole="student",savedCourses=listOf(teacher))
        val view=settings.libraryCourses().single()
        assertEquals("student",view.role)
        assertEquals(courseKey(teacher),courseKey(view))
        assertEquals("teacher",settings.savedCourses.single().role)
        val student=view.copy(id="student|ES-CT|eso|eso1|math")
        assertEquals(student,settings.copy(savedCourses=listOf(teacher,student)).libraryCourses().single())
    }
    @Test fun videoRequiresBothCourseAndSession() {
        val pdf=LocalMaterial("p",courseKey(teacher),"content://p","doc.pdf","lesson",false,false,sessionKey="1|a|1")
        val clip=pdf.copy(id="v",type="video")
        assertEquals(clip,matchingAvatar(pdf,listOf(clip,clip.copy(sessionKey="2|a|1"),clip.copy(courseKey="other"))))
        assertNull(matchingAvatar(pdf.copy(sessionKey=""),listOf(clip.copy(sessionKey=""))))
    }
    @Test fun pageLookupPrefersPrintedLayout() {
        val pages=StudyPdfIndex(listOf("Document","Càlcul diferencial","Càlcul integral"),"Càlcul")
        assertEquals(listOf(1,2,3),StudyPdfTools.search(pages,"e",byPage=true).map { it.page })
        assertEquals(listOf(2,3),StudyPdfTools.search(pages,"CÀLCUL").map { it.page })
        assertEquals(3,StudyPdfTools.search(pages,"integral").single().page)
    }
    @Test fun nationalDataKeptSeparate() {
        assertFalse(java.io.File("src/main/assets/territories.json").exists())
        fun fixture(key:String, count:Int,hours:Int):JSONObject {
            val courses=org.json.JSONArray()
            repeat(count) { i ->
                courses.put(org.json.JSONArray().put("primaria").put("test-$key-$i").put("Demo")
                    .put("https://example.org/$key/$i")
                    .put(org.json.JSONArray().put(org.json.JSONArray().put("Example").put(hours))))
            }
            return JSONObject().put("scope",key).put("stages",JSONObject().put("primaria","Demo")).put("courses",courses)
        }
        val data=JSONObject().put("FR",fixture("fr",2,864)).put("ES",fixture("es",5,130))
        val fr=TerritoryPacks.parse(data.getJSONObject("FR"))
        assertTrue(fr.programmes.all { it.subjects.sumOf { m -> m.schedule!!.hours }==864 })
        val es=TerritoryPacks.parse(data.getJSONObject("ES"))
        assertEquals(5,es.programmes.size)
        assertTrue(es.programmes.all { it.sourceUrl.startsWith("https://example.org/es/") })
    }
}
