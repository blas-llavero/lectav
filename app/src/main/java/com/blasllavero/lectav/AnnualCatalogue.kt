// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.content.Context
import android.util.AtomicFile
import androidx.compose.runtime.*
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.net.URLEncoder
import java.time.LocalDate
import java.io.File
import java.text.Normalizer

internal object AnnualCatalogue {
    const val SOC="eed3-6eca"
    const val FP="qa4t-5ptr"
    const val SCHOOL="school"
    private const val portal="https://analisi.transparenciacatalunya.cat"
    private val locks=listOf(SOC,FP,SCHOOL).associateWith { Mutex() }
    private data class Snapshot(val cycle:Int,val courses:List<RegionalProgramme>) {
        val stages=courses.groupBy { it.pathway }
    }
    var version by mutableIntStateOf(0)
        private set
    private val cache=mutableStateMapOf<String,Snapshot>()
    fun key(stage:String)=when(stage) {
        "cert" -> SOC
        "cfgm","cfgs" -> FP
        else -> SCHOOL
    }
    fun get(stage:String)=cache[key(stage)]?.stages?.get(stage).orEmpty()
    fun cycle(date:LocalDate,end:Int,exact:LocalDate?=null):Int {
        if(exact!=null && date.year==exact.year)return if(date>exact)date.year else date.year-1
        return if(date.monthValue>end)date.year else date.year-1
    }

    private fun read(url:String):String {
        val conn=URL(url).openConnection() as javax.net.ssl.HttpsURLConnection
        conn.connectTimeout=15000
        conn.readTimeout=35000
        conn.setRequestProperty("User-Agent","LECTAV/0.9 Android educational catalogue")
        try {
            check(conn.responseCode==200)
            return conn.inputStream.bufferedReader().use { it.readText() }
        } finally { conn.disconnect() }
    }

    // Only public columns. No account, search terms or student data are sent.
    fun download(feed:String,year:Int):String {
        if(feed==SCHOOL)return read("https://raw.githubusercontent.com/blas-llavero/lectav/main/catalogue/ES-CT.json")
        val columns=if(feed==SOC)
            "codiespecialitat,desccat,desccas,famprofdesccat,certprof,modulformcodi,modulformdesccat,modulformdesccas,hores,modulformdurada,unitformcodi,unitformdesccat,unitformdurada"
        else "codi_cicle_formatiu,nom_cicle_formatiu,nom_familia_professional,codi_modul,nom_modul,hores_modul,codi_ra_em,nom_ra_em"
        val where=if(feed==SOC)"certprof is not null AND certprof != 'undefined'"
            else "curs='$year/${year+1}'"
        fun query(q:String):JSONArray {
            val encoded=URLEncoder.encode(q,"UTF-8").replace("+","%20")
            return JSONArray(read("$portal/resource/$feed.json?%24query=$encoded"))
        }
        fun count()=query("select count(*) as total where $where").getJSONObject(0).getInt("total")
        val expected=count()
        require(expected>0)
        val rows=JSONArray()
        var received=0
        do {
            val page=query("select $columns, count(*) as n where $where group by $columns order by $columns limit 2000 offset ${rows.length()}")
            require(page.length()>0)
            for(i in 0 until page.length()) {
                val row=page.getJSONObject(i)
                received+=row.getInt("n")
                rows.put(row)
            }
        } while(received<expected)
        check(received==expected && count()==expected)
        return rows.toString()
    }

    private fun String.id()=lowercase().replace(Regex("[^a-z0-9_-]+"),"-").trim('-')
    fun parse(feed:String,raw:String):List<RegionalProgramme> {
        if(feed==SCHOOL)return RegionalCurriculumCatalogue.parseResponse(raw,"ES","ES-CT").programmes
        val rows=JSONArray(raw)
        val programmes=linkedMapOf<String,RegionalProgramme>()
        val modules=mutableMapOf<String,MutableMap<String,RegionalSubject>>()
        val cert=feed==SOC
        for(i in 0 until rows.length()) {
            val row=rows.getJSONObject(i)
            fun field(k:String)=row.optString(k).trim().takeUnless { it=="null" || it=="undefined" }.orEmpty()
            val full=field(if(cert)"codiespecialitat" else "codi_cicle_formatiu")
            val stage=when {
                cert -> "cert"
                full.startsWith("CFPM") -> "cfgm"
                full.startsWith("CFPS") -> "cfgs"
                else -> continue
            }
            val code=if(cert)full else full.drop(4).trim()
            val title=if(cert)field("desccat").ifBlank { field("desccas") } else field("nom_cicle_formatiu")
            val family=field(if(cert)"famprofdesccat" else "nom_familia_professional")
            val module=field(if(cert)"modulformcodi" else "codi_modul")
            val name=if(cert)field("modulformdesccat").ifBlank { field("modulformdesccas") } else field("nom_modul")
            if(code.id().isEmpty() || title.isBlank())continue
            val url=if(cert && code.matches(Regex("[A-Z]{4}[0-9]{4}")))
                "https://www.todofp.es/buscadorcertificados/fichaCP?codCertificado=$code"
                else "$portal/d/$feed"
            val k=stage+"|"+code.id()
            programmes.getOrPut(k) { RegionalProgramme(code.id(),"$code · $title",stage,family,emptyList(),url,false) }
            if(name.isBlank())continue
            val moduleId=module.id().ifEmpty { "name-"+name.hashCode().toUInt().toString(16) }
            val group=modules.getOrPut(k) { linkedMapOf() }
            val old=group[moduleId]
            fun hours(key:String)=field(key).toIntOrNull()?.takeIf { it in 1..5000 } ?:0
            val h=hours(if(cert)"modulformdurada" else "hores_modul")
            val titleUnit=field(if(cert)"unitformdesccat" else "nom_ra_em")
            val unit=field(if(cert)"unitformcodi" else "codi_ra_em")
            val duration=hours("unitformdurada")
            val detail=if(titleUnit.isBlank())"" else "$unit $titleUnit"+if(duration>0)" ($duration h)" else ""
            val facts=(old?.raSummary.orEmpty().lines()+detail).filter { it.isNotBlank() }.distinct().joinToString("\n")
            val timing=if(h>0)TeachingSchedule(h,evidence=if(cert)"SOC · bloc orientatiu" else "FP · bloc orientatiu",
                courseHours=hours("hores")) else old?.schedule
            group[moduleId]=RegionalSubject(moduleId,if(module.isBlank())name else "$module · $name",facts,"",url,timing)
        }
        return programmes.map { (k,p) -> p.copy(subjects=modules[k]?.values.orEmpty().toList()) }
            .sortedBy { it.name }
    }

    suspend fun refresh(context:Context,feed:String,year:Int,online:Boolean):Boolean=locks.getValue(feed).withLock {
        val file=AtomicFile(File(context.filesDir,"catalogue-ES-CT-$feed.json"))
        if(cache[feed]==null) {
            val old=withContext(Dispatchers.IO) {
                runCatching {
                    val json=JSONObject(file.readFully().toString(Charsets.UTF_8))
                    Snapshot(if(json.optInt("schema")==2)json.getInt("cycle") else -1,parse(feed,json.getString("data")))
                }.getOrNull()
            }
            if(old!=null) { cache[feed]=old;version++ }
        }
        if(cache[feed]?.cycle==year)return@withLock true
        if(!online)return@withLock false
        val fresh=withContext(Dispatchers.IO) {
            val raw=download(feed,year)
            val courses=parse(feed,raw)
            check(courses.isNotEmpty())
            if(feed==SOC)check(courses.map { it.family }.distinct().size>1)
            if(feed==FP)check(courses.map { it.pathway }.toSet()==setOf("cfgm","cfgs"))
            val bytes=JSONObject().put("schema",2).put("cycle",year).put("data",raw).toString().toByteArray()
            val stream=file.startWrite()
            try { stream.write(bytes);file.finishWrite(stream) }
            catch(t:Throwable) { file.failWrite(stream);throw t }
            Snapshot(year,courses)
        }
        cache[feed]=fresh;version++
        true
    }

    private fun fold(s:String)=Normalizer.normalize(s.lowercase(),Normalizer.Form.NFD)
        .replace(Regex("\\p{M}+"),"").replace("paginas","pagines")
    fun matches(p:RegionalProgramme,query:String):Boolean {
        if(query.isBlank())return true
        val data=fold(p.name+" "+p.family+" "+p.subjects.joinToString(" ") { it.name })
        return fold(query).trim().split(Regex("\\s+")).all { it in data }
    }
}
