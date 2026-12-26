// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.content.Context
import org.json.JSONObject


/** Immutable files shared by regional calendars. A new pack is immediately
 * available, but a revision of an existing pack waits for each local rollover. */
internal object CataloguePacks {
    const val INTERVAL=60L*60*1000
    fun due(last:Long,now:Long)=last<=0 || now<last || now-last>=INTERVAL
    private const val base="https://raw.githubusercontent.com/blas-llavero/lectav/main/app/src/main/assets/packs/"
    data class Entry(val id:String,val territory:String,val version:Int) {
        val file get()="$id-$version.json"
    }
    fun entries(json:JSONObject)=json.keys().asSequence().map { id ->
        val row=json.getJSONArray(id)
        val area=row.getString(0)
        val revision=row.getInt(1)
        require(id.matches(Regex("[a-z0-9-]{2,60}")) &&
            area.matches(Regex("[A-Z]{2}(-[A-Z0-9]{1,6})?")) && revision>0)
        Entry(id,area,revision)
    }.sortedBy { it.id }.toList()

    fun combine(basePack:TerritoryPack?,addition:TerritoryPack):TerritoryPack {
        if(basePack==null)return addition
        return TerritoryPack(listOf(basePack.scope,addition.scope).distinct().joinToString(" · "),
            (addition.stages+basePack.stages).distinctBy { it.id },
            (addition.programmes+basePack.programmes).distinctBy { it.pathway to it.id })
    }

    fun version(pinYear:Int,year:Int,pinned:Int,available:Int)=
        if(pinYear==year && pinned>0)pinned else maxOf(pinned,available)

    fun load(context:Context,online:Boolean,areas:Map<String,List<String>>,
             packs:MutableMap<String,TerritoryPack>,cycle:(String,String)->Int) {
        val prefs=context.getSharedPreferences("lectav_pack_files",Context.MODE_PRIVATE)
        fun asset(file:String)=context.assets.open("packs/"+file).bufferedReader().use { it.readText() }
        val index=JSONObject(asset("index.json"))
        fun merge(incoming:JSONObject) {
            for(e in entries(incoming)) {
                val old=index.optJSONArray(e.id)
                if(old==null || (old.getString(0)==e.territory && old.getInt(1)<e.version))
                    index.put(e.id,incoming.getJSONArray(e.id))
            }
        }
        runCatching { merge(JSONObject(prefs.getString("index","{}")!!)) }
        val editor=prefs.edit()
        val now=System.currentTimeMillis()
        if(online && due(prefs.getLong("checkedMillis",0),now)) {
            runCatching {
                merge(JSONObject(AnnualCatalogue.read(base+"index.json")))
                editor.putString("index",index.toString()).putLong("checkedMillis",now)
            }
        }
        val files=mutableMapOf<String,TerritoryPack?>()
        fun read(file:String):TerritoryPack? {
            if(file in files)return files[file]
            val pack=runCatching {
                val raw=prefs.getString(file,null) ?: runCatching { asset(file) }.getOrNull()
                val body=raw ?: if(online)AnnualCatalogue.read(base+file) else return@runCatching null
                val result=TerritoryPacks.parse(JSONObject(body))
                if(!prefs.contains(file))editor.putString(file,body)
                result
            }.getOrNull()
            files[file]=pack
            return pack
        }
        val joined=mutableMapOf<Pair<String,String>,TerritoryPack>()
        val identities=java.util.IdentityHashMap<TerritoryPack,String>()
        val signatures=mutableMapOf<String,String>()
        for(e in entries(index).sortedBy { it.territory.length }) {
            val c=e.territory.substringBefore('-')
            val regions=areas[c].orEmpty().distinct()
            for(r in regions) {
                if(e.territory!=c && e.territory!=r)continue
                val key="$c|$r"
                val pin="$key|${e.id}"
                val year=cycle(c,r)
                val old=prefs.getInt(pin,0)
                val selected=version(prefs.getInt("year-$pin",-1),year,old,e.version)
                var file=e.copy(version=selected).file
                var pack=read(file)
                if(pack==null && old>0) {
                    file=e.copy(version=old).file
                    pack=read(file)
                } else if(pack!=null && (old!=selected || year!=prefs.getInt("year-$pin",-1))) {
                    editor.putInt(pin,selected).putInt("year-$pin",year)
                }
                val extra=pack ?:continue
                val before=packs[key]
                val signature=signatures[key] ?:before?.let { identities.getOrPut(it) { identities.size.toString() } }.orEmpty()
                packs[key]=joined.getOrPut(signature to file) { combine(before,extra) }
                signatures[key]="$signature|$file"
                if(c==r)packs[c]=packs.getValue(key)
            }
        }
        editor.apply()
    }
}
