/*
 * LECTAV — territory/curriculum selection, explicit AI refresh and sources.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
internal fun TerritoryCatalogueControls(
    settings:SavedSettings, pathway:String,
    repository:SettingsRepository,usageGuard:ChatGPTUsageGuard,
    authorised:Boolean
) {
    val context=LocalContext.current
    val scope=rememberCoroutineScope()
    var country by remember(settings.countryCode) {
        mutableStateOf(settings.countryCode)
    }
    var region by remember(settings.regionCode) {
        mutableStateOf(settings.regionCode)
    }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf(false) }
    var presets by remember { mutableStateOf(false) }
    var familyFocus by remember(settings.regionCode,pathway) {
        mutableStateOf("")
    }
    var familyMenu by remember { mutableStateOf(false) }
    val version=RegionalCurriculumCatalogue.revision
    val existing=remember(settings.countryCode,settings.regionCode,version) {
        RegionalCurriculumCatalogue.load(context,settings.countryCode,settings.regionCode)
    }
    Text(AppLanguageSupport.status(context,
        "País i comunitat autònoma / regió",
        "Country and state / region",
        "País y comunidad autónoma / región"),
        style=MaterialTheme.typography.titleMedium)
    Box(modifier=Modifier.fillMaxWidth()) {
        OutlinedButton(onClick={presets=true},modifier=Modifier.fillMaxWidth()) {
            Text(AppLanguageSupport.status(context,
                "Territoris habituals","Common territories","Territorios habituales"))
        }
        DropdownMenu(expanded=presets,onDismissRequest={presets=false}) {
            listOf(
                Triple("ES","ES-CT","Espanya · Catalunya"),
                Triple("ES","ES-MD","Espanya · Madrid"),
                Triple("ES","ES-AN","Espanya · Andalusia"),
                Triple("GB","GB-ENG","Regne Unit · Anglaterra"),
                Triple("GB","GB-SCT","Regne Unit · Escòcia"),
                Triple("US","US-CA","Estats Units · Califòrnia"),
                Triple("US","US-NY","Estats Units · Nova York"),
                Triple("FR","FR-IDF","França · Illa de França"),
                Triple("DE","DE-BY","Alemanya · Baviera")
            ).forEach { (c,r,label) ->
                DropdownMenuItem(text={Text(label)},onClick={
                    country=c;region=r;presets=false
                })
            }
        }
    }
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value=country,onValueChange={country=it.uppercase().take(2)},
            label={Text("País (ISO 2)")},modifier=Modifier.weight(1f),
            singleLine=true)
        OutlinedTextField(
            value=region,onValueChange={region=it.take(36)},
            label={Text(AppLanguageSupport.status(context,
                "Regió (codi)","Region code","Región (código)"))},
            modifier=Modifier.weight(2f),singleLine=true)
    }
    Button(onClick={
        message=""
        scope.launch {
            try { repository.chooseTerritory(country,region) }
            catch(e:Exception) {
                message=e.localizedMessage.orEmpty()
            }
        }
    },enabled=!busy && !AutomaticRunControl.running &&
        !AutomaticRunControl.planning &&
        RegionalCurriculumCatalogue.validTerritory(country,region) &&
        (country!=settings.countryCode || region!=settings.regionCode),
        modifier=Modifier.fillMaxWidth()) {
        Text(AppLanguageSupport.status(context,
            "Aplica el territori","Apply territory","Aplicar territorio"))
    }
    Text(AppLanguageSupport.status(context,
        "Territori actiu: ","Active territory: ","Territorio activo: ")+
        settings.countryCode+" / "+settings.regionCode,
        style=MaterialTheme.typography.bodySmall)
    if(settings.countryCode=="ES" && settings.regionCode=="ES-CT") {
        Text(AppLanguageSupport.status(context,
            "ESO/Batxillerat: catàleg local revisat. FP: famílies i primers cicles verificats a XTEC; completa els mòduls i RA amb fonts oficials.",
            "ESO/Baccalaureate: curated local list. FP: families and initial verified XTEC cycles; expand modules and learning outcomes with official sources.",
            "ESO/Bachillerato: catálogo local revisado. FP: familias y primeros ciclos confirmados en XTEC; amplía módulos y RA con fuentes oficiales."),
            style=MaterialTheme.typography.bodySmall)
    }
    val available=existing?.programmes?.count { it.pathway==pathway } ?:0
    Text(AppLanguageSupport.status(context,
        "Propostes del catàleg territorial desades: ",
        "Saved regional catalogue suggestions: ",
        "Propuestas del catálogo territorial guardadas: ")+available,
        style=MaterialTheme.typography.bodySmall)
    if(pathway in setOf("cfgm","cfgs","cert")) {
        OutlinedTextField(
            value=familyFocus,onValueChange={familyFocus=it.take(120)},
            label={Text(AppLanguageSupport.status(context,
                "Família professional per completar el catàleg (opcional)",
                "Professional family to expand (optional)",
                "Familia profesional para ampliar el catálogo (opcional)"))},
            modifier=Modifier.fillMaxWidth(),singleLine=true)
        if(settings.countryCode=="ES" && settings.regionCode=="ES-CT") {
            Box(modifier=Modifier.fillMaxWidth()) {
                OutlinedButton(onClick={familyMenu=true},
                    modifier=Modifier.fillMaxWidth()) {
                    Text("Tria una de les 24 famílies professionals de Catalunya")
                }
                DropdownMenu(expanded=familyMenu,
                    onDismissRequest={familyMenu=false}) {
                    FpCatalunyaCatalogue.families.forEach { name ->
                        DropdownMenuItem(text={Text(name)},onClick={
                            familyFocus=name;familyMenu=false
                        })
                    }
                }
            }
        }
        TextButton(onClick={
            context.startActivity(Intent(Intent.ACTION_VIEW,
                Uri.parse(FpCatalunyaCatalogue.FP_SOURCE)))
        }) {Text("Catàleg oficial complet d'FP a la XTEC")}
    }
    if(pathway.isNotBlank()) {
        Button(
            enabled=!busy && !AutomaticRunControl.running &&
                !AutomaticRunControl.planning && authorised &&
                RegionalCurriculumCatalogue.validTerritory(
                settings.countryCode,settings.regionCode),
            onClick={confirm=true},modifier=Modifier.fillMaxWidth()
        ) {Text(AppLanguageSupport.status(context,
            "Consulta i actualitza currículum amb ChatGPT i fonts web",
            "Find and update curriculum with ChatGPT and web sources",
            "Consultar y actualizar currículo con ChatGPT y fuentes web"))}
        Text(AppLanguageSupport.status(context,
            "La consulta pot consumir crèdits d'API (inclosa la cerca web). Els resultats són provisionals: comprova cada cicle, mòdul, RA i criteri amb el document oficial abans d'elaborar materials.",
            "The API lookup (including web search) may incur charges. Results are provisional; verify every course, learning outcome and assessment criterion against official documents.",
            "La consulta de API (incluida la búsqueda web) puede tener coste. Los resultados son provisionales: comprueba los RA y criterios en la fuente oficial."),
            style=MaterialTheme.typography.bodySmall)
    }
    if(!authorised)Text(AppLanguageSupport.status(context,
        "Connecta i autoritza ChatGPT a Configuració per actualitzar el catàleg.",
        "Connect and authorise ChatGPT in Settings to refresh the catalogue.",
        "Conecta y autoriza ChatGPT en Configuración para actualizar el catálogo."),
        style=MaterialTheme.typography.bodySmall)
    if(busy) CircularProgressIndicator()
    if(message.isNotBlank()) Text(message,style=MaterialTheme.typography.bodySmall)
    if(existing!=null && available>0) {
        Text(AppLanguageSupport.status(context,
            "Dades suggerides per IA; font i vigència pendents de revisió docent.",
            "AI suggestions; sources and current validity require teacher review.",
            "Datos sugeridos por IA; fuentes y vigencia pendientes de revisión."),
            style=MaterialTheme.typography.bodySmall)
        existing.programmes.filter { it.pathway==pathway }.take(12).forEach { p ->
            Text(p.name,style=MaterialTheme.typography.labelMedium)
            if(p.sourceUrl.startsWith("https://"))TextButton(onClick={
                context.startActivity(Intent(Intent.ACTION_VIEW,Uri.parse(p.sourceUrl)))
            }) {Text(AppLanguageSupport.status(context,
                "Obre la font proposada","Open proposed source","Abrir fuente propuesta"))}
        }
    }
    if(confirm) ChatGPTUsageConfirmDialog(
        guard=usageGuard,
        onConfirm={
            confirm=false
            busy=true;message=""
            val c=settings.countryCode
            val r=settings.regionCode
            scope.launch {
                try {
                    val result=RegionCurriculumSync.refresh(
                        context.applicationContext,c,r,pathway,usageGuard,
                        familyFocus)
                    message=AppLanguageSupport.status(context,
                        "Propostes carregades: ","Suggestions loaded: ",
                        "Propuestas cargadas: ")+result.programmes.size
                } catch(e:Exception) {
                    message=e.localizedMessage ?: "No s'ha pogut actualitzar el catàleg."
                } finally {busy=false}
            }
        },
        onDismiss={confirm=false})
}
