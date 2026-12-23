/*
 * LECTAV — territory/curriculum selection, explicit AI refresh and sources.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import kotlinx.coroutines.CancellationException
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
    planningRepository:CoursePlanningRepository,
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
    var confirmPolicy by remember { mutableStateOf(false) }
    var confirmAuto by remember { mutableStateOf(false) }
    var autoRefresh by remember {
        mutableStateOf(TerritoryCurriculumPolicy.autoEnabled(context))
    }
    var savingConfig by remember { mutableStateOf(false) }
    var loadingConfig by remember { mutableStateOf(false) }

    var familyFocus by remember(settings.regionCode,pathway) {
        mutableStateOf("")
    }
    var familyMenu by remember { mutableStateOf(false) }
    val policyRevision=TerritoryCurriculumPolicy.revision
    val policy=remember(settings.countryCode,settings.regionCode,policyRevision) {
        TerritoryCurriculumPolicy.effective(context,
            settings.countryCode,settings.regionCode)
    }
    val version=RegionalCurriculumCatalogue.revision
    val existing=remember(settings.countryCode,settings.regionCode,version) {
        RegionalCurriculumCatalogue.load(context,settings.countryCode,settings.regionCode)
    }
    // Android's file picker opens Download/Lectav/Configuracions on request
    // and grants access only to the specific JSON selected by the user.
    val configPicker=rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if(uri!=null && !loadingConfig) {
            loadingConfig=true
            scope.launch {
                try {
                    val loaded=CurriculumConfigurationArchive.restore(
                        context.applicationContext,uri,repository,planningRepository)
                    country=loaded.country;region=loaded.region
                    message=AppLanguageSupport.status(context,
                        "Configuració recuperada: ","Configuration restored: ",
                        "Configuración recuperada: ")+loaded.country+" / "+loaded.region
                } catch(e:CancellationException) {
                    throw e
                } catch(e:Exception) {
                    message=e.localizedMessage ?:"No s'ha pogut importar la configuració."
                } finally { loadingConfig=false }
            }
        }
    }
    // Paid web search only runs automatically after explicit, persistent
    // opt-in. Cached national/region references display immediately.
    LaunchedEffect(settings.countryCode,settings.regionCode,
        autoRefresh,authorised) {
        if(autoRefresh && authorised &&
            !AutomaticRunControl.running && !AutomaticRunControl.planning &&
            TerritoryCurriculumPolicy.shouldRefresh(context,
                settings.countryCode,settings.regionCode)) {
            busy=true
            try {
                RegionCurriculumSync.refreshTerritory(context.applicationContext,
                    settings.countryCode,settings.regionCode,usageGuard)
                TerritoryCurriculumPolicy.markRefreshed(context,
                    settings.countryCode,settings.regionCode)
                message=AppLanguageSupport.status(context,
                    "Normativa i itineraris actualitzats. Escull una etapa.",
                    "Regional laws and pathways updated. Choose a pathway.",
                    "Normativa e itinerarios actualizados. Selecciona una etapa.")
            } catch(e:CancellationException) {
                throw e
            } catch(e:Exception) {
                message=e.localizedMessage.orEmpty()
            } finally { busy=false }
        }
    }
    LaunchedEffect(settings.countryCode,settings.regionCode,pathway,
        autoRefresh,authorised,policyRevision) {
        if(pathway.isNotBlank() && autoRefresh && authorised &&
            TerritoryCurriculumPolicy.allowedPathways(context,
                settings.countryCode,settings.regionCode).any {
                    it.id==pathway
                } &&
            TerritoryCurriculumPolicy.shouldRefresh(context,
                settings.countryCode,settings.regionCode,pathway) &&
            !AutomaticRunControl.running && !AutomaticRunControl.planning) {
            busy=true
            try {
                RegionCurriculumSync.refresh(context.applicationContext,
                    settings.countryCode,settings.regionCode,pathway,
                    usageGuard,familyFocus)
                TerritoryCurriculumPolicy.markRefreshed(context,
                    settings.countryCode,settings.regionCode,pathway)
                message=AppLanguageSupport.status(context,
                    "Cursos i matèries carregats per al territori.",
                    "Programmes and subjects loaded for this region.",
                    "Cursos y materias cargados para esta región.")
            } catch(e:CancellationException) { throw e }
            catch(e:Exception) { message=e.localizedMessage.orEmpty() }
            finally {busy=false}
        }
    }
    Text(AppLanguageSupport.status(context,
        "País i comunitat autònoma / regió",
        "Country and state / region",
        "País y comunidad autónoma / región"),
        style=MaterialTheme.typography.titleMedium)
    WorldTerritoryPicker(
        country=country,region=region,
        enabled=!busy && !AutomaticRunControl.running &&
            !AutomaticRunControl.planning,
        onSelected={ selectedCountry,selectedRegion ->
            // The picker commits both codes together. Existing saved
            // programmes remain stored in their original territory.
            country=selectedCountry
            region=selectedRegion
            message=""
            scope.launch {
                runCatching {
                    repository.chooseTerritory(selectedCountry,selectedRegion)
                }.onFailure { message=it.localizedMessage.orEmpty() }
            }
        }
    )
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value=country,
            onValueChange={ entered ->
                val updated=WorldTerritoryCatalogue.cleanedCountry(entered)
                if(country!=updated) {
                    country=updated
                    // Do not retain a stale code such as US-CA when the
                    // selected country becomes ES.
                    region=updated
                }
            },
            enabled=!busy && !AutomaticRunControl.running &&
                !AutomaticRunControl.planning,
            label={Text("País (ISO 2)")},
            modifier=Modifier.weight(1f),singleLine=true
        )
        OutlinedTextField(
            value=region,
            onValueChange={ entered ->
                val updated=entered.trim().uppercase(java.util.Locale.ROOT).take(36)
                region=updated
                WorldTerritoryCatalogue.countryFromArea(updated)?.let {
                    country=it
                }
            },
            enabled=!busy && !AutomaticRunControl.running &&
                !AutomaticRunControl.planning,
            label={Text(AppLanguageSupport.status(context,
                "Regió (codi)","Region code","Región (código)"))},
            modifier=Modifier.weight(2f),singleLine=true
        )
    }
    Text(AppLanguageSupport.status(context,
        "Selecciona un territori a la llista o escriu-ne els codis. Per exemple, ES-CT mostra Espanya — Catalunya. Els codis manuals s'apliquen amb el botó inferior.",
        "Select a country and area, or enter codes manually. For example, ES-CT displays Spain — Catalonia. Apply manual codes using the button below.",
        "Selecciona un país y región o escribe los códigos. Por ejemplo, ES-CT muestra España — Cataluña. Aplica los códigos manuales con el botón inferior."),
        style=MaterialTheme.typography.bodySmall)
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
        WorldTerritoryCatalogue.isCountry(context,country) &&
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
