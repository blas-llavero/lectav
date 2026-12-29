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

    private val lock=Mutex()
    private var data by mutableStateOf<Map<String,TerritoryPack>>(emptyMap())
    var revision by mutableIntStateOf(0)
        private set
    fun lookup(country:String,region:String)=select(data,country,region)

    internal fun select(packs:Map<String,TerritoryPack>,country:String,region:String):TerritoryPack? {
        val national=packs[country]
        val regional=packs[region]?.takeIf { region.startsWith("$country-") } ?: return national
        if(national==null) return regional
        // Keep the original IDs and evidence available to existing saved courses.
        return regional.copy(
            stages=(regional.stages+national.stages).distinctBy { it.id },
            programmes=regional.programmes+national.programmes.map {
                it.copy(name=it.name+" · "+national.scope)
            })
    }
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


    // Only the reviewed directory generated at build time. Never merge saved or remote JSON.
    suspend fun start(context:Context,online:Boolean)=lock.withLock {
        if(data.isEmpty()) {
            data=withContext(Dispatchers.IO) {
                val root=JSONObject(context.assets.open(ASSET).bufferedReader().use { it.readText() })
                root.keys().asSequence().associateWith { parse(root.getJSONObject(it)) }
            }
            revision++
        }
    }
}
