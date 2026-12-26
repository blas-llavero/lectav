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
    val shouldUpdateCatalogue=pathway.isNotBlank() &&
        TerritoryCurriculumPolicy.shouldRefresh(context,
            settings.countryCode,settings.regionCode,pathway)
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
        autoRefresh,authorised,policyRevision) {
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
        if(!(settings.countryCode=="ES" && settings.regionCode=="ES-CT") &&
            pathway.isNotBlank() && autoRefresh && authorised &&
            !TerritoryCurriculumPolicy.shouldRefresh(context,
                settings.countryCode,settings.regionCode) &&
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
    Text(AppLanguageSupport.status(context,
        "Actualització curricular anual",
        "Annual curriculum update",
        "Actualización curricular anual"),
        style=MaterialTheme.typography.titleMedium)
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
        (if(shouldUpdateCatalogue)"pendent" else "—"),
        style=MaterialTheme.typography.bodySmall)
    Text(AppLanguageSupport.status(context,
        "Normativa aplicable al territori",
        "Applicable education regulations",
        "Normativa aplicable al territorio"),
        style=MaterialTheme.typography.titleMedium)
    if(policy==null) Text(AppLanguageSupport.status(context,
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
        policy.laws.take(18).forEach { law ->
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
            "Itinerarios cargados: ")+policy.pathways.joinToString(" · ") { it.name },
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
    Row(verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
        Checkbox(checked=autoRefresh,
            enabled=authorised && !AutomaticRunControl.running &&
                !AutomaticRunControl.planning,
            onCheckedChange={ selected ->
                if(selected)confirmAuto=true
                else {
                    TerritoryCurriculumPolicy.setAutoEnabled(context,false)
                    autoRefresh=false
                }
            })
        Text(AppLanguageSupport.status(context,
            "Actualitza automàticament la normativa i les matèries en canviar de territori o itinerari",
            "Auto-refresh laws, pathways and subjects when changing territory or stage",
            "Actualizar automáticamente la normativa y asignaturas al cambiar territorio o etapa"),
            style=MaterialTheme.typography.bodySmall)
    }
    Text(AppLanguageSupport.status(context,
        "La cerca web amb l'API de ChatGPT requereix autorització i pot tenir cost. Un cop completada, la normativa i la llista de matèries es reutilitzen tot el curs acadèmic i en reobrir l'app, sense tornar a consultar.",
        "ChatGPT API web searches require opt-in and may incur costs. Once refreshed, rules, pathways and subjects are reused for the entire academic year, including after relaunch.",
        "La búsqueda web con la API de ChatGPT requiere autorización y puede tener coste. Una vez actualizada, la normativa y las materias se conservan durante todo el curso, incluso al reabrir."),
        style=MaterialTheme.typography.bodySmall)
    Text(AppLanguageSupport.status(context,
        "Desa i recupera configuracions curriculars",
        "Save and restore curriculum configurations",
        "Guardar y recuperar configuraciones curriculares"),
        style=MaterialTheme.typography.titleMedium)
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
        OutlinedButton(
            enabled=policy!=null && !savingConfig && !loadingConfig,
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
                shouldUpdateCatalogue &&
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
    if(confirmAuto) ChatGPTUsageConfirmDialog(
        guard=usageGuard,
        onConfirm={
            confirmAuto=false
            TerritoryCurriculumPolicy.setAutoEnabled(context,true)
            autoRefresh=true
        },onDismiss={confirmAuto=false})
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
