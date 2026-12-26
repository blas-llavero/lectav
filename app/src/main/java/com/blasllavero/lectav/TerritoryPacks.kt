// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.content.Context
import androidx.compose.runtime.*
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.json.JSONObject
import java.time.LocalDate

internal data class TerritoryPack(val scope:String,val stages:List<TerritoryStage>,
    val programmes:List<RegionalProgramme>)

internal object TerritoryPacks {
    private const val ASSET="territories.json"
    private const val URL="https://raw.githubusercontent.com/blas-llavero/lectav/main/app/src/main/assets/territories.json"
    private val lock=Mutex()
    private var data by mutableStateOf<Map<String,TerritoryPack>>(emptyMap())
    var revision by mutableIntStateOf(0)
        private set
    fun lookup(country:String,region:String)=data["$country|$region"] ?:data[region] ?:data[country]
    fun parse(obj:JSONObject):TerritoryPack {
        val scope=obj.getString("scope")
        val labels=obj.getJSONObject("stages")
        val stages=labels.keys().asSequence().map { id ->
            require(id in supportedStages)
            TerritoryStage(id,labels.getString(id))
        }.toList()
        val rows=obj.getJSONArray("courses")
        val courses=List(rows.length()) { i ->
            val row=rows.getJSONArray(i)
            val stage=row.getString(0)
            val id=row.getString(1)
            val url=row.getString(3)
            require(labels.has(stage) && id.matches(Regex("[a-z0-9_-]{2,40}")) && url.startsWith("https://"))
            val subjects=row.getJSONArray(4)
            val modules=List(subjects.length()) { j ->
                val m=subjects.getJSONArray(j)
                val title=m.getString(0)
                val timing=TeachingSchedule.parse(m.optJSONObject(2),scope) ?:
                    TeachingSchedule(hours=m.optInt(1),evidence="$scope · bloc orientatiu")
                RegionalSubject(m.optString(3,"s-"+title.hashCode().toUInt().toString(16)),title,scope,"",url,timing)
            }
            require(modules.isNotEmpty() && modules.distinctBy { it.id }.size==modules.size)
            RegionalProgramme(id,row.getString(2),stage,scope,modules,url,false)
        }
        require(courses.isNotEmpty() && courses.distinctBy { it.pathway+"|"+it.id }.size==courses.size)
        return TerritoryPack(scope,stages,courses)
    }

    // One public bundle. Each territory keeps its own last successful academic cycle.
    suspend fun start(context:Context,online:Boolean)=lock.withLock {
        val result=withContext(Dispatchers.IO) {
            val prefs=context.getSharedPreferences("lectav_country_packs",Context.MODE_PRIVATE)
            val today=LocalDate.now()
            val bundled=JSONObject(context.assets.open(ASSET).bufferedReader().use { it.readText() })
            val known=WorldTerritoryCatalogue.countries(context).map { it.code }
            val areas=known.associateWith { c -> WorldTerritoryCatalogue.areas(context,c).map { it.code }+c }
            fun cycle(c:String,r:String)=AnnualCatalogue.cycle(today,
                TerritoryCurriculumPolicy.academicCalendar(context,c,r).end,
                TerritoryCurriculumPolicy.exactEnd(context,c,r))
            val local=JSONObject(prefs.getString("directory",null) ?:bundled.toString())
            val due=local.keys().asSequence().any { code ->
                val c=code.substringBefore("-")
                areas[c].orEmpty().any { r -> prefs.getInt("year-$c-$r",-1)!=cycle(c,r) }
            }
            val fresh=if(online && (due || prefs.getLong("discovery",0)<today.toEpochDay()-30))
                runCatching { JSONObject(AnnualCatalogue.read(URL)).also { root ->
                    require(root.length()>0)
                    root.keys().forEach { parse(root.getJSONObject(it)) }
                } }.getOrNull() else null
            val directory=fresh ?:local
            val editor=prefs.edit()
            if(fresh!=null)editor.putString("directory",fresh.toString()).putLong("discovery",today.toEpochDay())
            val packs=mutableMapOf<String,TerritoryPack>()
            val parsed=mutableMapOf<String,TerritoryPack>()
            for((country,regions) in areas) {
                for(region in regions.distinct()) {
                    val raw=directory.optJSONObject(region) ?:directory.optJSONObject(country) ?:continue
                    val year=cycle(country,region)
                    val key="$country-$region"
                    val old=prefs.getString("data-$key",null)
                    val renew=fresh!=null && prefs.getInt("year-$key",-1)!=year
                    val json=if(old==null || renew)raw.toString() else old
                    val pack=parsed.getOrPut(json) { parse(JSONObject(json)) }
                    if(renew)editor.putInt("year-$key",year).putString("data-$key",json)
                    packs["$country|$region"]=pack
                    if(region==country)packs[country]=pack
                }
            }
            editor.apply()
            CataloguePacks.load(context,online,today,areas,packs,::cycle)
            packs
        }
        data=result
        revision++
    }
}
