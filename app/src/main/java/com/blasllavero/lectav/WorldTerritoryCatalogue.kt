/*
 * LECTAV — offline global country and administrative area selector.
 * SPDX-License-Identifier: GPL-3.0-or-later
 * The bundled country-region-data snapshot is MIT licensed.
 * See app/src/main/assets/geo/LICENSE_country-region-data.txt.
 */
package com.blasllavero.lectav

import android.content.Context
import org.json.JSONObject
import java.text.Collator
import java.text.Normalizer
import java.util.Locale

internal data class TerritoryCountry(val code:String,val name:String)
internal data class TerritoryArea(val code:String,val name:String)

internal object WorldTerritoryCatalogue {
    private const val DATA="geo/country-regions.json"
    @Volatile private var cached:Map<String,Pair<String,List<TerritoryArea>>>?=null

    internal fun loadFromJson(text:String):Map<String,Pair<String,List<TerritoryArea>>> {
        val root=JSONObject(text)
        val raw=root.getJSONArray("countries")
        val result=linkedMapOf<String,Pair<String,List<TerritoryArea>>>()
        for(i in 0 until raw.length()) {
            val item=raw.getJSONObject(i)
            val country=item.getString("c").uppercase(Locale.ROOT)
            if(!country.matches(Regex("[A-Z]{2}")))continue
            val regions=item.getJSONArray("r")
            val areas=buildList {
                for(j in 0 until regions.length()) {
                    val region=regions.getJSONArray(j)
                    val code=region.getString(0).uppercase(Locale.ROOT)
                    val name=region.getString(1).trim()
                    if(code.matches(Regex("[A-Z0-9]{1,6}")) && name.isNotEmpty())
                        add(TerritoryArea(country+"-"+code,name))
                }
            }.distinctBy { it.code }
            result[country]=item.getString("n") to areas
        }
        require(result.size>=240) { "El catàleg de països està incomplet." }
        return result
    }

    private fun data(context:Context):Map<String,Pair<String,List<TerritoryArea>>> =
        cached ?: synchronized(this) {
            cached ?: context.applicationContext.assets.open(DATA)
                .bufferedReader(Charsets.UTF_8).use {
                    loadFromJson(it.readText())
                }.also { cached=it }
        }

    private fun displayLocale(context:Context):Locale =
        Locale.forLanguageTag(AppLanguageSupport.languageCode(context))

    fun countries(context:Context):List<TerritoryCountry> {
        val locale=displayLocale(context)
        val collator=Collator.getInstance(locale)
        return data(context).map { (code,record) ->
            val translated=Locale("",code).getDisplayCountry(locale)
            TerritoryCountry(code,translated.takeIf {
                it.isNotBlank() && !it.equals(code,true)
            } ?: record.first)
        }.sortedWith(Comparator { a,b ->
            collator.compare(a.name,b.name)
        })
    }

    fun areas(context:Context,country:String):List<TerritoryArea> {
        val locale=displayLocale(context)
        val collator=Collator.getInstance(locale)
        return data(context)[country.uppercase(Locale.ROOT)]?.second.orEmpty()
            .sortedWith(Comparator { a,b ->
                collator.compare(a.name,b.name)
            })
    }

    fun isCountry(context:Context,country:String):Boolean =
        data(context).containsKey(country.uppercase(Locale.ROOT))

    fun countryLabel(context:Context,country:String):String =
        countries(context).firstOrNull {
            it.code==country.uppercase(Locale.ROOT)
        }?.name ?:country

    fun areaLabel(context:Context,country:String,area:String):String {
        val c=country.uppercase(Locale.ROOT)
        val a=area.uppercase(Locale.ROOT)
        if(a==c)return AppLanguageSupport.status(context,
            "Tot el país","Whole country","Todo el país")
        return areas(context,c).firstOrNull { it.code==a }?.name ?:area
    }

    fun label(context:Context,country:String,region:String):String {
        if(country.isBlank())return ""
        val c=countryLabel(context,country)
        val r=if(region.isBlank())"" else areaLabel(context,country,region)
        return if(r.isBlank())c else "$c — $r"
    }

    fun cleanedCountry(input:String):String=input.trim()
        .uppercase(Locale.ROOT).take(2)

    // If the user types "ES-CT" directly in the region field, also
    // update the country selector to Spain. No unrecognized ISO code is
    // silently remapped, and old saved courses remain untouched.
    fun countryFromArea(input:String):String? {
        val normalized=input.trim().uppercase(Locale.ROOT)
        return Regex("""^([A-Z]{2})-[A-Z0-9]{1,6}$""")
            .matchEntire(normalized)?.groupValues?.get(1)
    }

    fun searchKey(input:String):String =
        Normalizer.normalize(input,Normalizer.Form.NFD)
            .replace(Regex("""\p{M}+"""),"")
            .lowercase(Locale.ROOT).trim()

    fun matches(query:String,name:String,code:String):Boolean {
        val q=searchKey(query)
        return q.isBlank() || searchKey(name).contains(q) ||
            searchKey(code).contains(q)
    }
}
