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
    authorised:Boolean,
    courseControls:@Composable ()->Unit,
    features:@Composable ()->Unit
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
    var confirmPolicy by remember { mutableStateOf(false) }
    val reviewed=remember(settings.countryCode,settings.regionCode,pathway,TerritoryPacks.revision) {
        TerritoryCurriculumPolicy.curated(settings.countryCode,settings.regionCode)
    }
    var autoRefresh by remember {
        mutableStateOf(TerritoryCurriculumPolicy.autoEnabled(context))
    }
    var savingConfig by remember { mutableStateOf(false) }
    var loadingConfig by remember { mutableStateOf(false) }

    var startMonthExpanded by remember { mutableStateOf(false) }
    var endMonthExpanded by remember { mutableStateOf(false) }
    val policyRevision=TerritoryCurriculumPolicy.revision
    val calendar=remember(settings.countryCode,settings.regionCode,policyRevision) {
        TerritoryCurriculumPolicy.academicCalendar(
            context,settings.countryCode,settings.regionCode)
    }
    val activeAcademicYear=AcademicCurriculumRefresh.currentCycle(calendar)
    val shouldUpdatePolicy=TerritoryCurriculumPolicy.shouldRefresh(
        context,settings.countryCode,settings.regionCode)
    val policy=remember(settings.countryCode,settings.regionCode,policyRevision) {
        TerritoryCurriculumPolicy.cached(context,
            settings.countryCode,settings.regionCode)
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
    // Automatic updates only use bundled references. Network lookups stay manual.
    val localRules=if(autoRefresh) reviewed else null
    val localStages=if(autoRefresh) TerritoryPacks.lookup(settings.countryCode,settings.regionCode)?.stages.orEmpty() else emptyList()
    val shownLaws=(localRules?.laws.orEmpty()+policy?.laws.orEmpty()).distinctBy { it.url }
    val shownStages=(localStages+localRules?.pathways.orEmpty()+policy?.pathways.orEmpty()).distinctBy { it.id }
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
            if(selectedCountry==settings.countryCode && selectedRegion==settings.regionCode) return@WorldTerritoryPicker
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
    fun commitCodes() {
        val c=country
        val r=region
        if(c==settings.countryCode && r==settings.regionCode) return
        if(!WorldTerritoryCatalogue.isCountry(context,c) ||
            !RegionalCurriculumCatalogue.validTerritory(c,r)) {
            country=settings.countryCode
            region=settings.regionCode
            return
        }
        scope.launch { repository.chooseTerritory(c,r) }
    }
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
            modifier=Modifier.weight(1f),singleLine=true,
            keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(
                imeAction=androidx.compose.ui.text.input.ImeAction.Done),
            keyboardActions=androidx.compose.foundation.text.KeyboardActions(onDone={ commitCodes() })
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
            modifier=Modifier.weight(2f),singleLine=true,
            keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(
                imeAction=androidx.compose.ui.text.input.ImeAction.Done),
            keyboardActions=androidx.compose.foundation.text.KeyboardActions(onDone={ commitCodes() })
        )
    }
    Text(AppLanguageSupport.status(context,
        "Territori actiu: ","Active territory: ","Territorio activo: ")+
        settings.countryCode+" / "+settings.regionCode,
        style=MaterialTheme.typography.bodySmall)
    courseControls()
    Text(AppLanguageSupport.status(context,
        "Actualització curricular anual",
        "Annual curriculum update",
        "Actualización curricular anual"),
        style=MaterialTheme.typography.titleMedium)
    Row(verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
        Checkbox(checked=autoRefresh && reviewed!=null,
            enabled=reviewed!=null && !AutomaticRunControl.running && !AutomaticRunControl.planning,
            onCheckedChange={ selected ->
                TerritoryCurriculumPolicy.setAutoEnabled(context,selected)
                autoRefresh=selected
            })
        Text(AppLanguageSupport.status(context,
            "Actualitza automàticament la normativa en canviar de territori o itinerari",
            "Auto-refresh laws and pathways when changing territory or stage",
            "Actualizar automáticamente la normativa al cambiar territorio o etapa"),
            style=MaterialTheme.typography.bodySmall)
    }
    Text(AppLanguageSupport.status(context,
        "Mesos aproximats d'inici i final de curs. Adapta'ls al calendari de l'autoritat educativa d'aquest territori.",
        "Approximate start and end of the academic year. Adjust to the local education authority's calendar.",
        "Meses aproximados de inicio y final del curso. Ajústalos al calendario de la autoridad educativa."),
        style=MaterialTheme.typography.bodySmall)
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
        listOf(true,false).forEach { isStart ->
            val selected=if(isStart)calendar.start else calendar.end
            val expanded=if(isStart)startMonthExpanded else endMonthExpanded
            Box(modifier=Modifier.weight(1f)) {
                OutlinedButton(
                    enabled=!busy && !AutomaticRunControl.running &&
                        !AutomaticRunControl.planning,
                    onClick={
                        if(isStart)startMonthExpanded=true
                        else endMonthExpanded=true
                    },modifier=Modifier.fillMaxWidth()
                ) {
                    val month=java.time.Month.of(selected).getDisplayName(
                        java.time.format.TextStyle.FULL,
                        java.util.Locale.forLanguageTag(
                            AppLanguageSupport.languageCode(context)))
                    Text((if(isStart)
                        AppLanguageSupport.status(context,
                            "Inici: ","Start: ","Inicio: ")
                        else AppLanguageSupport.status(context,
                            "Final: ","End: ","Final: "))+month)
                }
                DropdownMenu(expanded=expanded,onDismissRequest={
                    if(isStart)startMonthExpanded=false
                    else endMonthExpanded=false
                }) {
                    (1..12).forEach { monthNo ->
                        DropdownMenuItem(
                            text={Text(java.time.Month.of(monthNo).getDisplayName(
                                java.time.format.TextStyle.FULL,
                                java.util.Locale.forLanguageTag(
                                    AppLanguageSupport.languageCode(context))))},
                            onClick={
                                val newCalendar=if(isStart)
                                    AcademicCalendarMonths(monthNo,calendar.end)
                                else AcademicCalendarMonths(calendar.start,monthNo)
                                TerritoryCurriculumPolicy.setAcademicCalendar(
                                    context,settings.countryCode,
                                    settings.regionCode,newCalendar)
                                if(isStart)startMonthExpanded=false
                                else endMonthExpanded=false
                            }
                        )
                    }
                }
            }
        }
    }
    Text(AppLanguageSupport.status(context,
        "Curs acadèmic actiu: ","Active academic year: ",
        "Curso académico activo: ")+(activeAcademicYear ?:
        AppLanguageSupport.status(context,
            "fora del període lectiu","outside teaching months",
            "fuera del periodo lectivo")),
        style=MaterialTheme.typography.bodySmall)
    var exact by remember(settings.countryCode,settings.regionCode,policyRevision) {
        mutableStateOf(TerritoryCurriculumPolicy.exactEnd(context,settings.countryCode,settings.regionCode)?.toString().orEmpty())
    }
    OutlinedTextField(value=exact,onValueChange={exact=it.take(10)},singleLine=true,
        label={Text(AppLanguageSupport.status(context,"Fi de curs del centre (AAAA-MM-DD)",
            "School year end (YYYY-MM-DD)","Fin de curso del centro (AAAA-MM-DD)"))})
    val date=runCatching { java.time.LocalDate.parse(exact) }.getOrNull()
    TextButton(enabled=exact.isBlank() || (date!=null && !date.isBefore(java.time.LocalDate.now())),
        onClick={TerritoryCurriculumPolicy.setExactEnd(context,settings.countryCode,settings.regionCode,date)}) {
        Text(AppLanguageSupport.status(context,"Desa la data (en blanc per usar el mes)",
            "Save date (leave blank to use month)","Guardar fecha (en blanco para usar el mes)"))
    }
    features()
    Text(AppLanguageSupport.status(context,
        "Desa i recupera configuracions curriculars",
        "Save and restore curriculum configurations",
        "Guardar y recuperar configuraciones curriculares"),
        style=MaterialTheme.typography.titleMedium)
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
        OutlinedButton(
            enabled=(policy!=null || reviewed!=null) && !savingConfig && !loadingConfig,
            onClick={
                savingConfig=true
                scope.launch {
                    try {
                        message=CurriculumConfigurationArchive.export(
                            context.applicationContext,settings,planningRepository)
                    } catch(e:CancellationException) {throw e}
                    catch(e:Exception) {
                        message=e.localizedMessage.orEmpty()
                    } finally { savingConfig=false }
                }
            },modifier=Modifier.weight(1f)
        ) {Text(AppLanguageSupport.status(context,
            "Desa configuració","Save configuration","Guardar configuración"))}
        OutlinedButton(enabled=!savingConfig && !loadingConfig &&
            !AutomaticRunControl.running && !AutomaticRunControl.planning,
            onClick={
                configPicker.launch(arrayOf("application/json","text/plain"))
            },modifier=Modifier.weight(1f)) {
            Text(AppLanguageSupport.status(context,
                "Carrega configuració","Load configuration",
                "Cargar configuración"))
        }
    }
    Text("Download/Lectav/Configuracions/PAIS/REGIO/"+
        "Lectav_config_REGIO_DATA.json",
        style=MaterialTheme.typography.bodySmall)
    if(busy) CircularProgressIndicator()
    if(message.isNotBlank()) Text(message,style=MaterialTheme.typography.bodySmall)
    HorizontalDivider()
    CatalogueCredits()
    Text(AppLanguageSupport.status(context,
        "Normativa: ","Legislation: ","Normativa: ")+
        (if(shouldUpdatePolicy)
            AppLanguageSupport.status(context,
                "pendent d'actualització anual","annual refresh pending",
                "actualización anual pendiente")
         else AppLanguageSupport.status(context,
                "ja consultada aquest curs o fora del període",
                "already retrieved this year or outside term",
                "ya consultada este curso o fuera del periodo"))+
        " · "+AppLanguageSupport.status(context,
            "Itinerari: ","Pathway: ","Itinerario: ")+
        pathway.ifBlank { "—" },
        style=MaterialTheme.typography.bodySmall)
    Text(AppLanguageSupport.status(context,
        "Normativa aplicable al territori",
        "Applicable education regulations",
        "Normativa aplicable al territorio"),
        style=MaterialTheme.typography.titleMedium)
    if(shownLaws.isEmpty()) Text(AppLanguageSupport.status(context,
        "No hi ha normativa desada d'aquest territori. Consulta el portal educatiu oficial i actualitza la configuració abans de generar materials.",
        "No regulations have been saved for this territory. Check official education sources and refresh before generating.",
        "No hay normativa guardada para este territorio. Consulta fuentes oficiales y actualiza antes de generar."),
        style=MaterialTheme.typography.bodySmall)
    else {
        Text(AppLanguageSupport.status(context,
            "Enllaços de referència, no certificació automàtica de vigència. Verifica la versió consolidada de cada norma.",
            "Reference links, not automatic certification of current law. Verify consolidated regulations.",
            "Enlaces de referencia, no certificación automática de vigencia. Verifica la normativa consolidada."),
            style=MaterialTheme.typography.bodySmall)
        shownLaws.take(18).forEach { law ->
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                Text((if(law.scope=="national")"Estatal"
                    else if(law.scope=="regional")"Regional" else law.scope)+": "+
                    law.title,modifier=Modifier.weight(1f),
                    style=MaterialTheme.typography.bodySmall)
                TextButton(onClick={
                    context.startActivity(Intent(Intent.ACTION_VIEW,
                        Uri.parse(law.url)))
                }) {Text("Font")}
            }
        }
        Text(AppLanguageSupport.status(context,
            "Itineraris carregats: ",
            "Available mapped pathways: ",
            "Itinerarios cargados: ")+shownStages.joinToString(" · ") { it.name },
            style=MaterialTheme.typography.bodySmall)
    }
    Button(
        enabled=authorised && !busy && shouldUpdatePolicy &&
            !AutomaticRunControl.running &&
            !AutomaticRunControl.planning,
        onClick={confirmPolicy=true},modifier=Modifier.fillMaxWidth()
    ) {
        Text(AppLanguageSupport.status(context,
            "Consulta normativa i itineraris actualitzats",
            "Refresh legislation and educational pathways",
            "Actualizar normativa e itinerarios educativos"))
    }
    Text(AppLanguageSupport.status(context,
        "Només s’apliquen automàticament referències i itineraris locals revisats. Les consultes web requereixen confirmació i poden tenir cost.",
        "Only reviewed local references and pathways update automatically. Web searches require confirmation and may incur costs.",
        "Solo se actualizan automáticamente referencias e itinerarios locales revisados. Las búsquedas web requieren confirmación y pueden tener coste."),
        style=MaterialTheme.typography.bodySmall)
    if(confirmPolicy) ChatGPTUsageConfirmDialog(
        guard=usageGuard,
        onConfirm={
            confirmPolicy=false;busy=true;message=""
            val c=settings.countryCode;val r=settings.regionCode
            scope.launch {
                try {
                    val result=RegionCurriculumSync.refreshTerritory(
                        context.applicationContext,c,r,usageGuard)
                    TerritoryCurriculumPolicy.markRefreshed(context,c,r)
                    message=AppLanguageSupport.status(context,
                        "Normativa actualitzada: ","Regulations updated: ",
                        "Normativa actualizada: ")+result.laws.size
                } catch(e:CancellationException) {throw e}
                catch(e:Exception) {
                    message=e.localizedMessage.orEmpty()
                } finally {busy=false}
            }
        },onDismiss={confirmPolicy=false})
}
