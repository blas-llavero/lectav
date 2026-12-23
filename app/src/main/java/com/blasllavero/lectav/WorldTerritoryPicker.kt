/*
 * LECTAV — accessible, searchable world country / subdivision dropdown.
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
internal fun WorldTerritoryPicker(
    country:String,region:String,enabled:Boolean,
    onSelected:(String,String)->Unit
) {
    val context=LocalContext.current
    var show by remember { mutableStateOf(false) }
    val summary=remember(context,country,region) {
        WorldTerritoryCatalogue.label(context,country,region)
    }
    Box(modifier=Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value=summary,onValueChange={},
            readOnly=true,enabled=enabled,
            label={Text(AppLanguageSupport.status(context,
                "País — comunitat autònoma / regió",
                "Country — state / region",
                "País — comunidad autónoma / región"))},
            trailingIcon={Text("▾")},
            modifier=Modifier.fillMaxWidth(),
            singleLine=true
        )
        Box(modifier=Modifier.matchParentSize().clickable(enabled=enabled) {
            show=true
        })
    }

    if(show && enabled) {
        var stage by remember { mutableStateOf("country") }
        var chosenCountry by remember { mutableStateOf(country) }
        var query by remember(stage) { mutableStateOf("") }
        val choices=remember(context) { WorldTerritoryCatalogue.countries(context) }
        val filteredCountries=remember(choices,query) {
            choices.filter {
                WorldTerritoryCatalogue.matches(query,it.name,it.code)
            }
        }
        val areas=remember(context,chosenCountry) {
            WorldTerritoryCatalogue.areas(context,chosenCountry)
        }
        val filteredAreas=remember(areas,query) {
            areas.filter {
                WorldTerritoryCatalogue.matches(query,it.name,it.code)
            }
        }
        AlertDialog(
            onDismissRequest={show=false},
            title={
                Text(if(stage=="country")
                    AppLanguageSupport.status(context,
                        "Selecciona un país (tots els països)",
                        "Select a country (worldwide)",
                        "Selecciona un país (todo el mundo)")
                    else WorldTerritoryCatalogue.countryLabel(context,chosenCountry)+
                        " — "+AppLanguageSupport.status(context,
                            "selecciona la regió","select the area",
                            "selecciona la región"))
            },
            text={
                Column(verticalArrangement=Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value=query,onValueChange={query=it},
                        label={Text(AppLanguageSupport.status(context,
                            "Cerca pel nom o el codi",
                            "Search by name or code",
                            "Buscar por nombre o código"))},
                        modifier=Modifier.fillMaxWidth(),
                        singleLine=true
                    )
                    if(stage=="country") {
                        Text(AppLanguageSupport.status(context,
                            "Catàleg mundial; disponible sense connexió.",
                            "Worldwide catalogue available offline.",
                            "Catálogo mundial disponible sin conexión."),
                            style=MaterialTheme.typography.bodySmall)
                        LazyColumn(modifier=Modifier.fillMaxWidth()
                            .heightIn(max=320.dp)) {
                            items(filteredCountries,key={it.code}) { choice ->
                                Row(modifier=Modifier.fillMaxWidth().clickable {
                                    chosenCountry=choice.code
                                    stage="region"
                                }.padding(vertical=11.dp,horizontal=6.dp),
                                    horizontalArrangement=Arrangement.spacedBy(10.dp)) {
                                    Text(choice.name,modifier=Modifier.weight(1f))
                                    Text(choice.code,
                                        style=MaterialTheme.typography.bodySmall)
                                }
                                HorizontalDivider()
                            }
                        }
                    } else {
                        Text(AppLanguageSupport.status(context,
                            "Tria una comunitat autònoma, estat, província o regió. Si no n'hi ha, selecciona tot el país.",
                            "Choose an autonomous community, state, province or area. Use whole country if not listed.",
                            "Elige una comunidad autónoma, estado, provincia o región; si no existe, usa todo el país."),
                            style=MaterialTheme.typography.bodySmall)
                        LazyColumn(modifier=Modifier.fillMaxWidth()
                            .heightIn(max=320.dp)) {
                            if(WorldTerritoryCatalogue.matches(query,
                                AppLanguageSupport.status(context,
                                    "Tot el país","Whole country","Todo el país"),
                                chosenCountry)) {
                                item(key="whole") {
                                    Row(modifier=Modifier.fillMaxWidth().clickable {
                                        onSelected(chosenCountry,chosenCountry)
                                        show=false
                                    }.padding(vertical=12.dp,horizontal=6.dp),
                                        horizontalArrangement=Arrangement.spacedBy(10.dp)) {
                                        Text(AppLanguageSupport.status(context,
                                            "Tot el país (sense regió específica)",
                                            "Whole country (no specific region)",
                                            "Todo el país (sin región específica)"),
                                            modifier=Modifier.weight(1f))
                                        Text(chosenCountry)
                                    }
                                    HorizontalDivider()
                                }
                            }
                            items(filteredAreas,key={it.code}) { area ->
                                Row(modifier=Modifier.fillMaxWidth().clickable {
                                    onSelected(chosenCountry,area.code)
                                    show=false
                                }.padding(vertical=11.dp,horizontal=6.dp),
                                    horizontalArrangement=Arrangement.spacedBy(10.dp)) {
                                    Text(area.name,modifier=Modifier.weight(1f))
                                    Text(area.code,
                                        style=MaterialTheme.typography.bodySmall)
                                }
                                HorizontalDivider()
                            }
                            if(filteredAreas.isEmpty() && query.isNotBlank()) {
                                item(key="not_found") {
                                    Text(AppLanguageSupport.status(context,
                                        "Regió no trobada. Pots escriure el codi manualment.",
                                        "Region not found. Enter its code manually.",
                                        "Región no encontrada. Introduce el código manualmente."),
                                        modifier=Modifier.padding(8.dp))
                                }
                            }
                        }
                    }
                }
            },
            confirmButton={
                if(stage=="region") TextButton(onClick={stage="country"}) {
                    Text(AppLanguageSupport.status(context,
                        "Canvia país","Change country","Cambiar país"))
                }
            },
            dismissButton={
                TextButton(onClick={show=false}) {
                    Text(AppLanguageSupport.status(context,
                        "Cancel·la","Cancel","Cancelar"))
                }
            }
        )
    }
}
