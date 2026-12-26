// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.content.Context
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.json.JSONObject
import java.time.LocalDate

internal data class TeachingSchedule(
    val hours:Int=0, val minutes:Int=60, val kind:String="bloc", val count:Int=1,
    val evidence:String="", val courseHours:Int=0, val until:String="",
    val distribution:List<Int> = emptyList()
) {
    init {
        require(hours in 0..5000 && minutes in 15..240 && count in 1..12)
        require(hours==0 || sessions>=count)
        require(distribution.isEmpty() || (distribution.size==count && distribution.all { it>0 } && distribution.sum()==sessions))
    }
    val sessions:Int get()=(hours*60+minutes-1)/minutes
    val last:Int get()=if(hours==0)0 else hours*60-(sessions-1)*minutes
    fun target(term:Int):Int {
        require(term in 1..count)
        return distribution.getOrNull(term-1) ?: sessions/count+if(term<=sessions%count)1 else 0
    }
    fun sessionMinutes(term:Int,position:Int)=
        if(hours>0 && term==count && position==target(term))last else minutes
    fun label(term:Int)=kind.replaceFirstChar { it.uppercase() }+" $term/$count"
    fun summary()=buildString {
        if(courseHours>0)append("Curs: $courseHours h · ")
        if(hours>0) {
            append("$hours h · $sessions sessions de $minutes min")
            if(last!=minutes)append(" (última de $last min)")
        } else append("Durada pendent de confirmar")
        append(" · $count × $kind · $evidence")
        if(until.isNotBlank())append(" · $until")
    }
    fun json()=JSONObject().put("hours",hours).put("minutes",minutes).put("kind",kind)
        .put("count",count).put("until",until).put("courseHours",courseHours)
        .put("distribution",org.json.JSONArray(distribution))
    companion object {
        val kinds=listOf("bloc","trimestre","semestre","quadrimestre","període")
        fun parse(j:JSONObject?,source:String):TeachingSchedule?=runCatching {
            if(j==null)return null
            val end=j.optString("until")
            if(end.isNotEmpty() && LocalDate.now()>LocalDate.parse(end))return null
            val kind=j.getString("kind")
            require(kind in kinds)
            val a=j.optJSONArray("distribution")
            TeachingSchedule(j.optInt("hours"),j.optInt("minutes",60),kind,j.getInt("count"),
                source,j.optInt("courseHours"),end,List(a?.length() ?:0) { a!!.getInt(it) })
        }.getOrNull()
    }
}

internal object Timing {
    var revision by mutableIntStateOf(0)
        private set
    private fun prefs(c:Context)=c.getSharedPreferences("teaching_schedule",Context.MODE_PRIVATE)
    private fun id(s:SavedCourse)=s.countryCode+"|"+s.regionCode+"|"+s.pathway+"|"+s.course+"|"+s.subject
    fun resolve(c:Context,s:SavedCourse):TeachingSchedule {
        revision
        val stored=prefs(c).getString(id(s),null)
        val override=stored?.let { TeachingSchedule.parse(JSONObject(it),"Centre") }
        if(override!=null)return override
        val m=RegionalCurriculumCatalogue.getSubject(c,s.countryCode,s.regionCode,s.pathway,s.course,s.subject)
        m?.schedule?.let { return it }
        return if(s.countryCode!="ES" || s.pathway in setOf("cert","cfgm","cfgs"))
            TeachingSchedule(evidence="Bloc orientatiu")
        else TeachingSchedule(kind="trimestre",count=3,evidence="Distribució orientativa")
    }
    fun clear(c:Context) {
        prefs(c).edit().clear().apply()
        revision++
    }
    fun save(c:Context,s:SavedCourse,v:TeachingSchedule?) {
        prefs(c).edit().putString(id(s),v?.json()?.toString()).apply()
        revision++
    }
}

@Composable
internal fun ScheduleEditor(c:Context,s:SavedCourse) {
    val plan=Timing.resolve(c,s)
    var edit by remember(s.id) { mutableStateOf(false) }
    Text(plan.summary(),style=MaterialTheme.typography.bodyMedium)
    TextButton(onClick={edit=!edit},enabled=!AutomaticRunControl.running && !AutomaticRunControl.planning) {
        Text("Temporització del centre")
    }
    if(!edit)return
    var hours by remember { mutableStateOf(plan.hours.takeIf { it>0 }?.toString().orEmpty()) }
    var minutes by remember { mutableStateOf(plan.minutes.toString()) }
    var kind by remember { mutableStateOf(plan.kind) }
    var count by remember { mutableStateOf(plan.count.toString()) }
    var distribution by remember { mutableStateOf(plan.distribution.joinToString(",")) }
    val month=TerritoryCurriculumPolicy.academicCalendar(c,s.countryCode,s.regionCode).end
    val today=LocalDate.now()
    var end by remember { mutableStateOf(plan.until.ifBlank {
        TerritoryCurriculumPolicy.exactEnd(c,s.countryCode,s.regionCode)?.takeIf { it>=today }?.toString()
            ?: java.time.YearMonth.of(if(today.monthValue>month)today.year+1 else today.year,month).atEndOfMonth().toString()
    }) }
    var menu by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick={menu=true}) { Text(kind) }
        DropdownMenu(expanded=menu,onDismissRequest={menu=false}) {
            TeachingSchedule.kinds.forEach { k -> DropdownMenuItem(text={Text(k)},onClick={
                kind=k;count=when(k) { "bloc"->"1";"trimestre"->"3";else->"2" };distribution="";menu=false
            }) }
        }
    }
    OutlinedTextField(hours,{hours=it.filter(Char::isDigit).take(4)},label={Text("Hores de la matèria o mòdul")})
    OutlinedTextField(minutes,{minutes=it.filter(Char::isDigit).take(3)},label={Text("Minuts per sessió (15–240)")})
    OutlinedTextField(count,{count=it.filter(Char::isDigit).take(2)},label={Text("Nombre de períodes (1–12)")})
    OutlinedTextField(distribution,{distribution=it},label={Text("Sessions per període, opcional (p. ex. 18,22)")})
    OutlinedTextField(end,{end=it},label={Text("Fi de curs (AAAA-MM-DD)")})
    val candidate=runCatching {
        require(!LocalDate.parse(end).isBefore(today))
        TeachingSchedule(hours.toInt(),minutes.toInt(),kind,count.toInt(),"Centre",plan.courseHours,end,
            if(distribution.isBlank())emptyList() else distribution.split(",").map { it.trim().toInt() })
    }.getOrNull()
    Text(candidate?.summary() ?: "Revisa les hores, la data i la suma de sessions.")
    Text("S’aplica als índexs nous. Es conserven els materials i les unitats ja desades.")
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
        Button(enabled=candidate!=null && !AutomaticRunControl.running && !AutomaticRunControl.planning,
            onClick={Timing.save(c,s,candidate);edit=false}) { Text("Desa") }
        TextButton(onClick={Timing.save(c,s,null);edit=false}) { Text("Restaura el catàleg") }
    }
}
