/*
 * LECTAV — exactly one automatic curricular lookup per territory and
 * academic year. School calendars are territory-specific and editable.
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.util.Locale

internal data class AcademicCalendarMonths(val start:Int,val end:Int) {
    init { require(start in 1..12 && end in 1..12) }
}

/** Null outside teaching months: do not request an update during holidays. */
internal object AcademicCurriculumRefresh {
    fun defaults(country:String):AcademicCalendarMonths=when(country.uppercase()) {
        "AU","NZ"->AcademicCalendarMonths(2,12)
        "JP"->AcademicCalendarMonths(4,3)
        "US","CA"->AcademicCalendarMonths(8,6)
        "GB"->AcademicCalendarMonths(9,7)
        else->AcademicCalendarMonths(9,6)
    }
    fun cycle(date:LocalDate,calendar:AcademicCalendarMonths):String? {
        val month=date.monthValue
        val inSchool=if(calendar.start<=calendar.end)
            month in calendar.start..calendar.end
        else month>=calendar.start || month<=calendar.end
        if(!inSchool)return null
        val startYear=if(calendar.start>calendar.end && month<calendar.start)
            date.year-1 else date.year
        return startYear.toString()+"-"+(startYear+1)
    }
    fun cycleFromTimestamp(milliseconds:Long,
        calendar:AcademicCalendarMonths,zone:ZoneId=ZoneId.systemDefault()
    ):String? {
        if(milliseconds<=0L)return null
        return cycle(Instant.ofEpochMilli(milliseconds).atZone(zone).toLocalDate(),calendar)
    }
    fun currentCycle(calendar:AcademicCalendarMonths):String? =
        cycle(LocalDate.now(),calendar)

    fun isDue(calendar:AcademicCalendarMonths,now:LocalDate,
        storedCycle:String?,cachedAt:Long,zone:ZoneId=ZoneId.systemDefault()
    ):Boolean {
        val cycle=cycle(now,calendar) ?:return false
        // Previous successful web search, including before this feature
        // existed, is enough to reuse a same-academic-year cached result.
        return storedCycle!=cycle &&
            cycleFromTimestamp(cachedAt,calendar,zone)!=cycle
    }
}
