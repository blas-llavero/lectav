package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneOffset

class AcademicCurriculumRefreshTest {
    private val catalonia=AcademicCalendarMonths(9,6)
    private val southern=AcademicCalendarMonths(2,12)

    @Test fun septemberToJuneIsOneSchoolYearAcrossCalendarYears() {
        assertEquals("2026-2027",
            AcademicCurriculumRefresh.cycle(LocalDate.of(2026,9,1),catalonia))
        assertEquals("2026-2027",
            AcademicCurriculumRefresh.cycle(LocalDate.of(2027,6,30),catalonia))
        assertNull(AcademicCurriculumRefresh.cycle(
            LocalDate.of(2027,7,1),catalonia))
        assertNull(AcademicCurriculumRefresh.cycle(
            LocalDate.of(2027,8,31),catalonia))
        assertEquals("2027-2028",
            AcademicCurriculumRefresh.cycle(LocalDate.of(2027,9,1),catalonia))
    }

    @Test fun successfulYearIsReusedOnEveryRestartAndInsideSchoolTerm() {
        val today=LocalDate.of(2026,12,23)
        assertFalse(AcademicCurriculumRefresh.isDue(
            catalonia,today,"2026-2027",0L))
        assertTrue(AcademicCurriculumRefresh.isDue(
            catalonia,today,"2025-2026",0L))
        assertTrue(AcademicCurriculumRefresh.isDue(
            catalonia,today,null,0L))
    }

    @Test fun importedCurrentSchoolYearSnapshotSkipsFreshPaidLookup() {
        val oldFetch=LocalDate.of(2026,9,20)
            .atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
        val previousFetch=LocalDate.of(2025,9,20)
            .atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
        val today=LocalDate.of(2026,12,23)
        assertFalse(AcademicCurriculumRefresh.isDue(
            catalonia,today,null,oldFetch,ZoneOffset.UTC))
        assertTrue(AcademicCurriculumRefresh.isDue(
            catalonia,today,null,previousFetch,ZoneOffset.UTC))
    }

    @Test fun noAutomaticRequestsDuringSummerOrBeforeSchoolStarts() {
        assertFalse(AcademicCurriculumRefresh.isDue(
            catalonia,LocalDate.of(2026,7,15),null,0L))
        assertFalse(AcademicCurriculumRefresh.isDue(
            southern,LocalDate.of(2026,1,15),null,0L))
        assertTrue(AcademicCurriculumRefresh.isDue(
            southern,LocalDate.of(2026,2,15),null,0L))
    }

    @Test fun configurableCalendarSupportsAcademicYearEndingInMarch() {
        val japan=AcademicCalendarMonths(4,3)
        assertEquals("2026-2027",AcademicCurriculumRefresh.cycle(
            LocalDate.of(2027,3,1),japan))
        assertEquals("2027-2028",AcademicCurriculumRefresh.cycle(
            LocalDate.of(2027,4,1),japan))
    }

    @Test fun impossibleMonthPairRejected() {
        assertThrows(IllegalArgumentException::class.java) {
            AcademicCalendarMonths(0,15)
        }
    }
}
