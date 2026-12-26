package com.blasllavero.lectav
import java.time.LocalDate

import org.junit.Test
import org.junit.Assert.*

class TeachingScheduleTest {
    @Test fun unequalPeriodsAndShortLastLesson() {
        val s=TeachingSchedule(17,60,"període",3,distribution=listOf(4,8,5))
        assertEquals(listOf(4,8,5),(1..3).map(s::target))
        assertEquals(s.copy(evidence="Centre"),TeachingSchedule.parse(s.json(),"Centre"))
        val t=TeachingSchedule(17,50,"semestre",2)
        assertEquals(21,t.sessions)
        assertEquals(20,t.last)
        assertEquals(20,t.sessionMinutes(2,10))
        assertEquals(50,t.sessionMinutes(1,10))
        val end=LocalDate.parse("2027-06-21")
        assertEquals(2026,AnnualCatalogue.cycle(end,6,end))
        assertEquals(2027,AnnualCatalogue.cycle(end.plusDays(1),6,end))
        assertEquals(11,t.target(1))
        assertEquals(10,t.target(2))
    }
    @Test fun batchesDoNotLoseHours() {
        for(n in listOf(1,4,8,17,37,48,99,240,500)) {
            val batches=AutomaticIndexGenerator.batches(n)
            assertEquals(n,batches.sum())
            assertTrue(batches.all { it in 1..36 })
        }
    }
    @Test fun moduleHoursAreNotCourseHoursOrSummedTwice() {
        val row="""{"codiespecialitat":"TEST","desccat":"Curs","hores":"630",
            "modulformcodi":"MF01","modulformdesccat":"Mòdul","modulformdurada":"240",
            "unitformcodi":"UF01","unitformdesccat":"Unitat","unitformdurada":"90"}"""
        val m=AnnualCatalogue.parse(AnnualCatalogue.SOC,"[$row,$row]").single().subjects.single()
        assertEquals(240,m.schedule?.sessions)
        assertEquals(630,m.schedule?.courseHours)
        assertEquals("UF01 Unitat (90 h)",m.raSummary)
    }
}
