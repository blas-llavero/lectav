// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.content.Context
import org.json.JSONObject


/** Immutable files shared by regional calendars. A new pack is immediately
 * available, but a revision of an existing pack waits for each local rollover. */
internal object CataloguePacks {
    const val INTERVAL=60L*60*1000
    fun due(last:Long,now:Long)=last<=0 || now<last || now-last>=INTERVAL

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

}
