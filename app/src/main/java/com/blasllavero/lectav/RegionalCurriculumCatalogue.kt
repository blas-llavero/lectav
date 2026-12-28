/*
 * LECTAV — regional FP and education curriculum suggestions.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest

internal data class RegionalSubject(
    val id:String,val name:String,val raSummary:String,
    val criteriaSummary:String,val reference:String,val schedule:TeachingSchedule?=null
)
internal data class RegionalProgramme(
    val id:String,val name:String,val pathway:String,
    val family:String,val subjects:List<RegionalSubject>,
    val sourceUrl:String,val aiProposal:Boolean
)
internal data class RegionalCatalogue(
    val country:String,val region:String,val fetchedAt:Long,
    val programmes:List<RegionalProgramme>,val status:String,
    val fetchedByPathway:Map<String,Long> = emptyMap()
)

internal object RegionalCurriculumCatalogue {
    var revision by mutableIntStateOf(0)
        private set
    private fun prefs(context:Context)=context.applicationContext
        .getSharedPreferences("lectav_user_courses_v1",Context.MODE_PRIVATE)
    private fun key(country:String,region:String):String {
        val raw=(country.uppercase()+"|"+region.uppercase())
        return "reg_"+MessageDigest.getInstance("SHA-256")
            .digest(raw.toByteArray()).take(12).joinToString("") {
                "%02x".format(it)
            }
    }
    fun validTerritory(country:String,region:String):Boolean =
        country.matches(Regex("""[A-Z]{2}""")) &&
        region.matches(Regex("""[A-Za-z0-9._-]{2,36}"""))
    fun load(context:Context,country:String,region:String):RegionalCatalogue? =
        runCatching {
            val obj=JSONObject(prefs(context).getString(key(country,region),"") ?: "")
            parse(obj,country,region,false)
        }.getOrNull()

    fun parseResponse(json:String,country:String,region:String):RegionalCatalogue {
        require(validTerritory(country,region))
        val fenced=Char(96).toString().repeat(3)
        val clean=json.trim().removePrefix(fenced+"json")
            .removePrefix(fenced).removeSuffix(fenced).trim()
        require(clean.length in 60..85_000) { "Resposta del catàleg massa curta o llarga." }
        return parse(JSONObject(clean),country,region,true)
    }
    private fun parse(root:JSONObject,country:String,region:String,
        fromModel:Boolean):RegionalCatalogue {
        if(fromModel) require(
            root.optString("country").uppercase()==country.uppercase() &&
            root.optString("region").equals(region,true)
        ) { "El catàleg generat correspon a un territori diferent." }
        val list=root.optJSONArray("programmes") ?:error("No hi ha cursos.")
        require(list.length() in 1..(if(fromModel)35 else 250))
        val programmes=(0 until list.length()).map { i ->
            val item=list.getJSONObject(i)
            val pathway=item.optString("pathway")
            require(pathway in supportedStages)
            val id=item.optString("id").trim().lowercase()
            val name=item.optString("name").trim()
            val family=item.optString("family").trim()
            val source=item.optString("sourceUrl").trim()
            require(id.matches(Regex("""[a-z0-9][a-z0-9_-]{1,39}""")) &&
                name.length in 4..140 && family.length<=120)
            require(source.isEmpty() || (source.startsWith("https://") &&
                source.length<=700 && !source.contains('@'))) {
                "Les fonts han de ser enllaços HTTPS sense credencials."
            }
            val modules=item.optJSONArray("subjects")?.takeIf { it.length()>0 }
                ?: item.optJSONArray("modules") ?: JSONArray()
            require(modules.length() in 1..40)
            val subjects=(0 until modules.length()).map { j ->
                val mod=modules.getJSONObject(j)
                val code=mod.optString("id").ifBlank { mod.optString("code") }.trim().lowercase()
                val title=mod.optString("name").trim()
                val reference=mod.optString("sourceUrl").trim()
                require(code.matches(Regex("""[a-z0-9][a-z0-9_-]{1,49}""")) &&
                    title.length in 3..150)
                require(reference.isEmpty() || reference.startsWith("https://"))
                RegionalSubject(code,title,
                    mod.optString("raSummary").take(1500),
                    mod.optString("criteriaSummary").take(1500),
                    reference.take(700),TeachingSchedule.parse(mod.optJSONObject("schedule"),"Proposta territorial"))
            }
            require(subjects.map { it.id }.distinct().size==subjects.size)
            RegionalProgramme(id,name,pathway,family,subjects,source,fromModel)
        }
        require(programmes.map { it.pathway+"|"+it.id }.distinct().size ==
            programmes.size)
        val at=if(fromModel)System.currentTimeMillis()
            else root.optLong("fetchedAt")
        val times=root.optJSONObject("fetchedByPathway")
        val byStage=if(times!=null) {
            supportedStages.mapNotNull { stage ->
                if(times.has(stage)) stage to times.optLong(stage).coerceAtLeast(0L)
                else null
            }.toMap()
        } else {
            // Migrate old per-territory caches as accurately as possible.
            programmes.map { it.pathway }.distinct().associateWith { at }
        }
        return RegionalCatalogue(country,region,at,programmes,
            "provisional",byStage)
    }
    /** Non-secret snapshot for portable Download/Lectav configurations. */
    fun snapshotRaw(context:Context,country:String,region:String):String? =
        prefs(context).getString(key(country,region),null)

    /** Import only matching country/region data and merge, never delete courses. */
    fun mergePortable(context:Context,country:String,region:String,raw:String) {
        require(raw.length in 60..350_000)
        val obj=JSONObject(raw)
        if(obj.optInt("ownSchema")!=1)return
        val value=checkedPersonal(obj)
        require(value.country==country && value.region==region)
        save(context,value,preserveFetchedAt=true)
    }
    fun checkedPersonal(obj:JSONObject):RegionalCatalogue {
        val country=obj.getString("country")
        val region=obj.getString("region")
        require(validTerritory(country,region) && obj.getInt("ownSchema")==1)
        val value=parse(obj,country,region,false)
        require(value.programmes.all { p ->
            p.id.startsWith("own-") && p.sourceUrl.isBlank() && p.family=="Personal" &&
                p.subjects.all { m -> m.reference.isBlank() && m.id.startsWith("own-") &&
                    m.raSummary.isEmpty() && m.criteriaSummary.isEmpty() && m.schedule==null }
        })
        return value
    }

    fun createOwn(context:Context,country:String,region:String,stage:String,
                  title:String,names:List<String>):RegionalProgramme {
        require(stage in supportedStages && title.trim().length in 4..140)
        require(names.size in 1..40 && names.all { it.length in 3..150 })
        val current=load(context,country,region)?.programmes.orEmpty()
        require(current.size < 250)
        val p=RegionalProgramme("own-"+java.util.UUID.randomUUID(),title.trim(),stage,
            "Personal",names.mapIndexed { i,name -> RegionalSubject("own-$i",name,"","","") },"",false)
        save(context,RegionalCatalogue(country,region,System.currentTimeMillis(),listOf(p),"personal"))
        return p
    }

    fun clearCached(context:Context) {
        check(prefs(context).edit().clear().commit())
        revision++
    }

    fun save(context:Context,value:RegionalCatalogue,
        preserveFetchedAt:Boolean=false) {
        require(validTerritory(value.country,value.region))
        val old=load(context,value.country,value.region)
        val merged=LinkedHashMap<String,RegionalProgramme>()
        (old?.programmes.orEmpty()+value.programmes).forEach { proposal ->
            val key=proposal.pathway+"|"+proposal.id
            val previous=merged[key]
            merged[key]=if(previous==null)proposal else proposal.copy(
                subjects=(previous.subjects+proposal.subjects)
                    .associateBy { it.id }.values.toList().take(40),
                // Never discard an official source URL because a later
                // incremental AI response has an empty sourceUrl.
                sourceUrl=proposal.sourceUrl.ifBlank { previous.sourceUrl })
        }
        require(merged.size<=250) { "Límit de 250 cursos propis per territori" }
        val programs=merged.values.toList()
        val stageTimes=old?.fetchedByPathway.orEmpty().toMutableMap()
        value.programmes.map { it.pathway }.distinct().forEach { stage ->
            val incomingTime=if(preserveFetchedAt)
                value.fetchedByPathway[stage] ?:value.fetchedAt
            else System.currentTimeMillis()
            stageTimes[stage]=maxOf(incomingTime,stageTimes[stage] ?:0L)
        }
        val obj=JSONObject().put("ownSchema",1)
            .put("country",value.country)
            .put("region",value.region)
            .put("fetchedAt",if(preserveFetchedAt)
                maxOf(value.fetchedAt,old?.fetchedAt ?:0L)
                else System.currentTimeMillis())
            .put("fetchedByPathway",JSONObject().apply {
                stageTimes.forEach { (stage,time) -> put(stage,time) }
            })
            .put("programmes",JSONArray().apply {
                programs.forEach { p ->
                    put(JSONObject().apply {
                        put("pathway",p.pathway);put("id",p.id)
                        put("name",p.name);put("family",p.family)
                        put("sourceUrl",p.sourceUrl)
                        put("subjects",JSONArray().apply {
                            p.subjects.forEach { m ->
                                put(JSONObject().put("id",m.id)
                                    .put("name",m.name)
                                    .put("raSummary",m.raSummary)
                                    .put("criteriaSummary",m.criteriaSummary)
                                    .put("sourceUrl",m.reference).put("schedule",m.schedule?.json()))
                            }
                        })
                    })
                }
            })
        check(prefs(context).edit().putString(key(value.country,value.region),
            obj.toString()).commit())
        revision++
    }
    fun programmes(context:Context,country:String,region:String,
        pathway:String):List<RegionalProgramme> {
        val regional=load(context,country,region)?.programmes.orEmpty()
            .filter { it.pathway==pathway }
        val reviewed=TerritoryPacks.lookup(country,region)?.programmes.orEmpty().filter {
            it.pathway==pathway
        }
        return regional+StageCatalogue.local(country,region,pathway)+reviewed
    }
    fun getSubject(context:Context,country:String,region:String,
        pathway:String,course:String,subject:String):RegionalSubject? =
        programmes(context,country,region,pathway).firstOrNull {
            it.id==course
        }?.subjects?.firstOrNull { it.id==subject }
}
