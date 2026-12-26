/*
 * LECTAV — Open Learning Avatar
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Intent
import android.net.Uri
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.content.Context
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import android.os.Handler
import android.os.Looper
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import kotlinx.coroutines.coroutineScope
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalConfiguration
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

private data class Choice(val id: String, @StringRes val label: Int)

private fun coursesFor(pathway: String): List<Choice> = when (pathway) {
    "eso" -> listOf(
        Choice("eso1", R.string.eso_1), Choice("eso2", R.string.eso_2),
        Choice("eso3", R.string.eso_3), Choice("eso4", R.string.eso_4)
    )
    "batx" -> listOf(Choice("batx1", R.string.batx_1), Choice("batx2", R.string.batx_2))
    else -> emptyList() // Will be loaded from the verified official catalogue.
}

class MainActivity : AppCompatActivity() {
    private var wasBackgrounded=false
    private var foreground by mutableStateOf(false)

    override fun onPause() {
        foreground=false
        wasBackgrounded=true
        super.onPause()
    }

    override fun onResume() {
        super.onResume()
        foreground=true
        if(wasBackgrounded) {
            wasBackgrounded=false
            AutomaticRunControl.requestForegroundResume()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Recreate the queue intent before the first Compose frame. Finished
        // files remain in MaterialLibrary; no in-memory Job can be restored.
        AutomaticRunControl.initialize(applicationContext)
        enableEdgeToEdge()
        setContent { LectavApp(foreground) }
    }
}

@Composable
private fun ButtonTextActive(label:String) {
    Surface(color=MaterialTheme.colorScheme.primary,
        shape=RoundedCornerShape(8.dp)) {
        Text(label,
            modifier=Modifier.padding(horizontal=10.dp,vertical=6.dp),
            color=MaterialTheme.colorScheme.onPrimary,
            style=MaterialTheme.typography.labelLarge)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LectavApp(foreground:Boolean) {
    val context = LocalContext.current
    val connectivity = remember(context.applicationContext) {
        context.applicationContext.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    }
    fun hasValidatedInternet():Boolean {
        val caps=connectivity.getNetworkCapabilities(connectivity.activeNetwork)
        return caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)==true &&
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
    var internetAvailable by remember { mutableStateOf(hasValidatedInternet()) }
    LaunchedEffect(internetAvailable) {
        AutomaticRunControl.internetAvailable=internetAvailable
        if(!internetAvailable) {
            AutomaticRunControl.serviceConnectionWarning=""
        }
    }
    DisposableEffect(connectivity) {
        val handler=Handler(Looper.getMainLooper())
        val callback=object:ConnectivityManager.NetworkCallback() {
            private fun refresh() {
                handler.post { internetAvailable=hasValidatedInternet() }
            }
            override fun onAvailable(network:Network) { refresh() }
            override fun onLost(network:Network) { refresh() }
            override fun onCapabilitiesChanged(network:Network, caps:NetworkCapabilities) {
                refresh()
            }
        }
        connectivity.registerDefaultNetworkCallback(callback)
        internetAvailable=hasValidatedInternet()
        onDispose {
            connectivity.unregisterNetworkCallback(callback)
            handler.removeCallbacksAndMessages(null)
        }
    }
    remember(context.applicationContext) { ChatGPTAuth.initialize(context.applicationContext); true }
    val chatGPTStatus by ChatGPTAuth.state.collectAsState()
    val chatGPTGuard = remember(context.applicationContext) {
        ChatGPTUsageGuard(context.applicationContext)
    }
    val repository = remember(context.applicationContext) { SettingsRepository(context.applicationContext) }
    val saved by repository.settings.collectAsState(initial = null)
    val scope = rememberCoroutineScope()
    var defaultExportFolderError by remember { mutableStateOf("") }
    val legacyStoragePermission=rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if(granted) {
            scope.launch {
                runCatching {
                    PublicDownloadsStore.ensureRoot(context.applicationContext)
                    if(AutomaticExportFolder.selectedTree(context)==null) {
                        PublicDownloadsStore.migrateLegacyGradeFolders(context.applicationContext)
                    }
                }
                    .onFailure { defaultExportFolderError=it.localizedMessage.orEmpty() }
            }
        } else {
            defaultExportFolderError=AppLanguageSupport.status(context,
                "Cal permetre l'emmagatzematge per crear Download/Lectav.",
                "Storage permission is required to create Download/Lectav.",
                "Se necesita permiso de almacenamiento para crear Download/Lectav.")
        }
    }
    LaunchedEffect(context.applicationContext) {
        if(AutomaticExportFolder.selectedTree(context)==null &&
            !AutomaticRunControl.running && !AutomaticRunControl.planning) {
            AutomaticRunControl.destinationPath=PublicDownloadsStore.displayPath(emptyList())
        }
        if(Build.VERSION.SDK_INT <= Build.VERSION_CODES.P &&
            ContextCompat.checkSelfPermission(context,Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            legacyStoragePermission.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
        } else {
            runCatching {
                    PublicDownloadsStore.ensureRoot(context.applicationContext)
                    if(AutomaticExportFolder.selectedTree(context)==null) {
                        PublicDownloadsStore.migrateLegacyGradeFolders(context.applicationContext)
                    }
                }
                .onFailure { defaultExportFolderError=it.localizedMessage.orEmpty() }
        }
    }
    val fileRepository = remember(context.applicationContext) { MaterialLibrary(context.applicationContext) }
    val files by fileRepository.files.collectAsState(initial=emptyList())
    // Never start the restored queue against the initial empty placeholder
    // values: DataStore needs to emit its persisted library and plan first.
    var filesHydrated by remember(fileRepository) { mutableStateOf(false) }
    LaunchedEffect(fileRepository) {
        fileRepository.files.first()
        filesHydrated=true
    }
    val planningRepository = remember(context.applicationContext) {
        CoursePlanningRepository(context.applicationContext)
    }
    val allPlans by planningRepository.plans.collectAsState(initial=emptyList())
    var importFolderBusy by remember { mutableStateOf(false) }
    var importFolderProgress by remember { mutableIntStateOf(0) }
    var importFolderMessage by remember { mutableStateOf("") }
    val recoveredFolderPicker=rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocumentTree()
    ) { uri ->
        if(uri!=null && !importFolderBusy) {
            val granted=runCatching {
                // A persistent read grant is essential: otherwise restored
                // PDFs stop opening after the process/device restarts.
                context.contentResolver.takePersistableUriPermission(
                    uri,Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            }
            if(granted.isFailure) {
                importFolderMessage=AppLanguageSupport.status(context,
                    "No s'ha pogut conservar l'accés a la carpeta: ",
                    "Unable to keep access to the folder: ",
                    "No se ha podido conservar el acceso a la carpeta: ")+
                    (granted.exceptionOrNull()?.localizedMessage.orEmpty())
            } else {
                importFolderBusy=true
                importFolderProgress=0
                importFolderMessage=""
                scope.launch {
                    try {
                        val report=RecoveredCourseFolderImporter.importTree(
                            context.applicationContext,uri,repository,
                            planningRepository,fileRepository
                        ) { scanned -> importFolderProgress=scanned }
                        importFolderMessage=AppLanguageSupport.status(context,
                            "Importació acabada: ",
                            "Import completed: ",
                            "Importación terminada: ")+report.courses+
                            AppLanguageSupport.status(context,
                                " cursos, "," courses, "," cursos, ")+report.units+
                            AppLanguageSupport.status(context,
                                " unitats, "," units, "," unidades, ")+report.sessions+
                            AppLanguageSupport.status(context,
                                " sessions, "," sessions, "," sesiones, ")+report.addedMaterials+
                            AppLanguageSupport.status(context,
                                " fitxers nous. "," new files. "," archivos nuevos. ")+
                            report.duplicates+
                            AppLanguageSupport.status(context,
                                " ja existien. "," already present. "," ya existían. ")+
                            report.unrecognized+
                            AppLanguageSupport.status(context,
                                " no reconeguts."," unrecognized."," no reconocidos.")
                    } catch(e:kotlinx.coroutines.CancellationException) {
                        throw e
                    } catch(e:Exception) {
                        importFolderMessage=AppLanguageSupport.status(context,
                            "No s'ha pogut completar la importació: ",
                            "Import could not be completed: ",
                            "No se ha podido completar la importación: ")+
                            (e.localizedMessage ?: e.javaClass.simpleName)
                    } finally {
                        importFolderBusy=false
                    }
                }
            }
        }
    }
    var plansHydrated by remember(planningRepository) { mutableStateOf(false) }
    LaunchedEffect(planningRepository) {
        planningRepository.plans.first()
        plansHydrated=true
    }
    var speechSessionKey by rememberSaveable { mutableStateOf("") }
    var speechFileStem by rememberSaveable { mutableStateOf("") }
    var speechSessionTitle by rememberSaveable { mutableStateOf("") }
    var speechMode by rememberSaveable { mutableStateOf("audio") }
    var suggestedSessionTopic by rememberSaveable { mutableStateOf("") }
    var requestedMaterialKind by rememberSaveable { mutableStateOf("lesson") }
    var requestedSessionKey by rememberSaveable { mutableStateOf("") }
    var generatorBackScreen by rememberSaveable { mutableStateOf("materials") }
    var viewerBackScreen by rememberSaveable { mutableStateOf("materials") }
    var searchPage by rememberSaveable { mutableIntStateOf(0) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedCourseId by rememberSaveable { mutableStateOf("") }
    var selectedFileId by rememberSaveable { mutableStateOf("") }
    var studyFileId by rememberSaveable { mutableStateOf("") }
    var screen by rememberSaveable { mutableStateOf("home") }
    val screenHistory=remember { mutableStateListOf("home") }
    LaunchedEffect(screen) {
        if(screen!="viewer") { searchPage=0;searchQuery="" }
        if(screen=="home") {
            screenHistory.clear()
            screenHistory.add("home")
        } else if(screenHistory.lastOrNull()!=screen) {
            // Navigation history is captured for every screen transition.
            screenHistory.add(screen)
        }
    }
    fun navigateBack() {
        if(screenHistory.size>1) {
            screenHistory.removeAt(screenHistory.lastIndex)
            screen=screenHistory.last()
        } else {
            screen="home"
        }
    }
    var authReturnScreen by rememberSaveable { mutableStateOf("settings") }
    var settingsReturnScreen by rememberSaveable { mutableStateOf("home") }
    // Refresh the global default once per app launch or authenticated account.
    // Explicit per-material and per-session preferences remain intact.
    var startupModelReady by remember(chatGPTStatus.email, chatGPTStatus.inferenceAllowed) {
        mutableStateOf(!chatGPTStatus.inferenceAllowed)
    }
    LaunchedEffect(chatGPTStatus.email, chatGPTStatus.inferenceAllowed) {
        if (chatGPTStatus.inferenceAllowed) {
            runCatching { ChatGPTInference.availableModels() }.onSuccess { models ->
                AutoGenerationConfig.strongestAvailableModel(models)?.let { best ->
                    AutoGenerationConfig.setGlobalModel(context, best.slug)
                }
            }
            startupModelReady = true
        }
    }
    var subtitleHeight by remember { mutableFloatStateOf(0.25f) }
    LaunchedEffect(saved?.subtitleHeight) {
        saved?.let { subtitleHeight = it.subtitleHeight }
    }
    // Keep Home visible so users can choose and save a course. Automatic mode
    // is the default selection but the screen doesn't unexpectedly navigate.
    var homeMode by remember { mutableStateOf(AutoGenerationConfig.homeMode(context)) }
    var playError by remember { mutableStateOf("") }
    var lastAutoSelection by remember { mutableStateOf("") }
    val pathway = saved?.pathway ?: ""
    val course = saved?.course ?: ""
    val subject = saved?.subject ?: ""
    // The local ESO/Batx selection is reviewed. FP and other territories
    // are retrieved from a separate provenance-labelled curriculum catalogue.
    val catalonia=saved?.countryCode=="ES" && saved?.regionCode=="ES-CT"
    val needCatalogue=saved!=null
    val statuses=remember { mutableStateMapOf<String,String>() }
    var retry by remember { mutableIntStateOf(0) }
    val policyVersion=TerritoryCurriculumPolicy.revision
    val packRevision=TerritoryPacks.revision
    LaunchedEffect(policyVersion) {
        try { TerritoryPacks.start(context.applicationContext,false) }
        catch(e:kotlinx.coroutines.CancellationException) { throw e }
        catch(e:Exception) { statuses["directory"]="pending" }
    }
    LaunchedEffect(foreground,internetAvailable,policyVersion) {
        if(!foreground || !internetAvailable)return@LaunchedEffect
        while(true) {
            try {
                TerritoryPacks.start(context.applicationContext,true)
            } catch(e:kotlinx.coroutines.CancellationException) { throw e }
            catch(e:Exception) { statuses["directory"]="pending" }
            kotlinx.coroutines.delay(CataloguePacks.INTERVAL)
        }
    }
    LaunchedEffect(needCatalogue,internetAvailable,retry,policyVersion) {
        if(needCatalogue) {
            val end=TerritoryCurriculumPolicy.academicCalendar(context,"ES","ES-CT").end
            val cycle=AnnualCatalogue.cycle(java.time.LocalDate.now(),end,
                TerritoryCurriculumPolicy.exactEnd(context,"ES","ES-CT"))
            coroutineScope {
                listOf(AnnualCatalogue.SOC,AnnualCatalogue.FP,AnnualCatalogue.SCHOOL).forEach { feed ->
                    launch {
                        statuses[feed]="loading"
                        val ok=try { AnnualCatalogue.refresh(context.applicationContext,feed,cycle,internetAvailable) }
                            catch(e:kotlinx.coroutines.CancellationException) { throw e }
                            catch(e:Exception) { false }
                        statuses[feed]=if(ok)"ready" else "pending"
                    }
                }
            }
        }
    }
    val downloaded=if(catalonia)AnnualCatalogue.get(pathway) else emptyList()
    val catalogueRevision=RegionalCurriculumCatalogue.revision
    val isCatalanGeneral=saved?.countryCode=="ES" &&
        saved?.regionCode=="ES-CT" && pathway in setOf("eso","batx") && downloaded.isEmpty()
    val regionalProgrammes=remember(saved?.countryCode,saved?.regionCode,
        pathway,catalogueRevision,downloaded,packRevision) {
        RegionalCurriculumCatalogue.programmes(
            context,saved?.countryCode ?: "ES",saved?.regionCode ?: "ES-CT",pathway)
    }
    val courses = if(isCatalanGeneral) coursesFor(pathway) else emptyList()
    val subjects = if(isCatalanGeneral) catalogueSubjectsFor(course) else
        regionalProgrammes.firstOrNull { it.id==course }?.subjects.orEmpty()
            .map { entry -> SubjectOption(entry.id,entry.name,
                catalogueSubjectsFor(course).firstOrNull { it.id==entry.id }?.kind ?: SubjectKind.COMMON,entry.reference.ifBlank {
                    regionalProgrammes.firstOrNull { p -> p.id==course }
                        ?.sourceUrl.orEmpty()
                }) }
    var homeFolderRevision by remember { mutableIntStateOf(0) }
    var homeFolderError by remember { mutableStateOf("") }
    val homeFolderPicker=rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocumentTree()
    ) { uri ->
        if(uri!=null) runCatching {
            AutomaticExportFolder.saveTree(context,uri)
        }.onSuccess {
            homeFolderRevision++
            homeFolderError=""
        }.onFailure {
            homeFolderError=it.localizedMessage
                ?: context.getString(R.string.settings_folder_error)
        }
    }
    // The automatic switch only starts work after the three selectors are valid.
    // Save the selected course before opening its queue. No click on Start needed.
    LaunchedEffect(homeMode,pathway,course,subject,saved?.activeRole,
        chatGPTStatus.connected,chatGPTStatus.inferenceAllowed,
        chatGPTStatus.email,subjects) {
        val autoSelection="$pathway|$course|$subject"
        if (screen=="home" && homeMode=="automatic" &&
            autoSelection!=lastAutoSelection &&
            saved?.activeRole=="teacher" && pathway.isNotBlank() &&
            course.isNotBlank() && subject.isNotBlank() &&
            subjects.any { it.id==subject } &&
            chatGPTStatus.connected && chatGPTStatus.inferenceAllowed &&
            AutoGenerationConfig.isChatGPTAuthorized(
                context,chatGPTStatus.email)) {
            repository.saveCurrentCourse()
            lastAutoSelection=autoSelection
            screen="automatic"
        }
    }

    // Each destination starts at its top instead of retaining the scroll
    // position of the previous (often long) page.
    // Persisted library remains the source of truth across pause, stop,
    // navigation and process recreation.
    val recentFiles=files.asSequence().filter { it.origin=="generated" }
        .sortedWith(compareByDescending<LocalMaterial> { it.createdAt }
            .thenByDescending { it.id }).take(2).toList()
    fun openMaterial(item:LocalMaterial) {
        selectedFileId=item.id
        viewerBackScreen=screen
        screen="viewer"
        scope.launch { fileRepository.update(item.id,opened=true) }
    }
    var inspectedFolder by remember { mutableStateOf<LocalMaterial?>(null) }
    fun openMaterialFolder(item:LocalMaterial) {
        if(!AutomaticExportFolder.openMaterialFolder(
                context,item,saved?.savedCourses.orEmpty(),allPlans)) {
            // Android blocks external browsing of app-private folders. The
            // in-app folder view shows exactly this session's saved files.
            inspectedFolder=item
        }
    }
    val pageScrollState=remember(screen) { ScrollState(0) }
    MaterialTheme {
        inspectedFolder?.let { source ->
            val sameFolder=files.filter {
                it.courseKey==source.courseKey && it.sessionKey==source.sessionKey
            }.sortedWith(compareBy<LocalMaterial> { it.createdAt }.thenBy { it.name })
            AlertDialog(
                onDismissRequest={inspectedFolder=null},
                title={Text(stringResource(R.string.session_folder_title))},
                text={
                    Column(
                        modifier=Modifier.heightIn(max=450.dp)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement=Arrangement.spacedBy(8.dp)
                    ) {
                        Text(source.sessionKey,style=MaterialTheme.typography.bodySmall)
                        sameFolder.forEach { item ->
                            Column(verticalArrangement=Arrangement.spacedBy(3.dp)) {
                                Text(item.name,style=MaterialTheme.typography.bodySmall)
                                MaterialQuickActions(item,
                                    onOpen={
                                        inspectedFolder=null
                                        openMaterial(item)
                                    },
                                    onOpenFolder={
                                        inspectedFolder=null
                                        openMaterial(item)
                                    })
                                HorizontalDivider()
                            }
                        }
                    }
                },
                confirmButton={
                    TextButton(onClick={inspectedFolder=null}) {
                        Text(stringResource(R.string.library_cancel))
                    }
                }
            )
        }
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                Column {
                TopAppBar(
                    title = { Text(stringResource(R.string.app_name)) },
                    actions = {
                        if(screen!="home") {
                            TextButton(onClick={
                                screenHistory.clear()
                                screenHistory.add("home")
                                screen="home"
                            }) { Text(stringResource(R.string.home)) }
                            TextButton(onClick={navigateBack()}) {
                                Text(stringResource(R.string.back))
                            }
                        }
                    }
                )
                // The menu scrolls within its own area; transport controls
                // keep their reserved space on the far right of the header.
                Row(
                    modifier=Modifier.fillMaxWidth().padding(start=8.dp, end=0.dp),
                    verticalAlignment=Alignment.CenterVertically
                ) {
                    Row(
                        modifier=Modifier.weight(1f)
                            .horizontalScroll(rememberScrollState()),
                        verticalAlignment=Alignment.CenterVertically
                    ) {
                        TextButton(onClick={screen="library"}) {
                            Text(stringResource(R.string.library_title))
                        }
                        TextButton(onClick={screen="about"}) {
                            Text(stringResource(R.string.about))
                        }
                        TextButton(onClick={screen="help"}) {
                            Text(stringResource(R.string.help))
                        }
                        TextButton(onClick={
                            settingsReturnScreen=screen
                            screen="settings"
                        }) { Text(stringResource(R.string.settings)) }
                    }
                // Visible separation prevents long translated menu labels
                // from appearing underneath Play, Pause and Stop.
                Spacer(modifier=Modifier.width(20.dp))
                Row(
                    modifier=Modifier.padding(end=0.dp),
                    horizontalArrangement=Arrangement.spacedBy(2.dp),
                    verticalAlignment=Alignment.CenterVertically
                ) {
                    TextButton(onClick={
                        val hasSelection=saved?.activeRole=="teacher" &&
                            pathway.isNotBlank() && course.isNotBlank() &&
                            subject.isNotBlank() &&
                            subjects.any { it.id==subject }
                        val hasSelectedSavedCourse=selectedCourseId.isNotBlank() &&
                            saved?.savedCourses.orEmpty().any {
                                it.id==selectedCourseId && it.role=="teacher"
                            }
                        when {
                            homeMode!="automatic" -> playError=
                                context.getString(R.string.play_enable_auto)
                            !hasSelection && !hasSelectedSavedCourse -> {
                                playError=context.getString(R.string.play_select_course)
                                screen="home"
                            }
                            !chatGPTStatus.connected ||
                                !chatGPTStatus.inferenceAllowed -> {
                                playError=context.getString(R.string.play_connect_chatgpt)
                            }
                            !AutoGenerationConfig.isChatGPTAuthorized(
                                context,chatGPTStatus.email) -> {
                                playError=context.getString(R.string.play_authorize_chatgpt)
                            }
                            else -> {
                                playError=""
                                AutomaticRunControl.play()
                                if(!AutomaticRunControl.running &&
                                    !AutomaticRunControl.planning)
                                    screen="automatic"
                            }
                        }
                    }, enabled=!(AutomaticRunControl.running && !AutomaticRunControl.paused) &&
                            !(AutomaticRunControl.planning && !AutomaticRunControl.paused)) {
                        if((AutomaticRunControl.running ||
                                AutomaticRunControl.planning) &&
                            !AutomaticRunControl.paused &&
                            !AutomaticRunControl.stoppedByUser)
                            ButtonTextActive("▶ Play")
                        else Text("▶ Play")
                    }
                    TextButton(
                        enabled=(AutomaticRunControl.running ||
                            AutomaticRunControl.planning) &&
                            !AutomaticRunControl.paused,
                        onClick={AutomaticRunControl.pause()}
                    ) {
                        if(AutomaticRunControl.paused)
                            ButtonTextActive(stringResource(R.string.pause_action))
                        else Text(stringResource(R.string.pause_action))
                    }
                    TextButton(
                        enabled=(AutomaticRunControl.running ||
                            AutomaticRunControl.planning) &&
                            !AutomaticRunControl.stoppedByUser,
                        onClick={AutomaticRunControl.stop()}
                    ) {
                        if(AutomaticRunControl.stoppedByUser)
                            ButtonTextActive(stringResource(R.string.stop_action))
                        else Text(stringResource(R.string.stop_action))
                    }
                }
                }
                val operation=if(AutomaticRunControl.currentStage=="Preparat per generar continguts.")
                    stringResource(R.string.process_ready)
                    else AutomaticRunControl.currentStage
                val runStatus=when {
                    AutomaticRunControl.stoppedByUser -> stringResource(R.string.status_stopped)
                    AutomaticRunControl.paused -> stringResource(R.string.status_paused)
                    AutomaticRunControl.running || AutomaticRunControl.planning ->
                        stringResource(R.string.status_generating)
                    else -> stringResource(R.string.status_ready)
                }
                Row(
                    modifier=Modifier.fillMaxWidth()
                        .padding(horizontal=16.dp,vertical=2.dp),
                    horizontalArrangement=Arrangement.spacedBy(12.dp),
                    verticalAlignment=Alignment.CenterVertically
                ) {
                    Text(stringResource(R.string.status_current,runStatus,operation),
                        modifier=Modifier.weight(1f),
                        style=MaterialTheme.typography.bodySmall)
                    Text(
                        if(AutomaticRunControl.totalInRun==0 &&
                            (!internetAvailable ||
                                AutomaticRunControl.serviceConnectionWarning.isNotBlank()))
                            AppLanguageSupport.status(context,
                                "Pendent de connexió",
                                "Waiting for connection",
                                "Esperando conexión")
                        else stringResource(R.string.auto_completed,
                            AutomaticRunControl.completedInRun,
                            AutomaticRunControl.totalInRun),
                        style=MaterialTheme.typography.bodySmall,
                        textAlign=TextAlign.End
                    )
                }
                // Exactly one bar: a bounded completion ratio for document
                // generation (including verified PDF pages within one task).
                // Use activity animation only for syllabus planning, when the
                // total number of jobs is still unknown.
                val isProcessing=AutomaticRunControl.running ||
                    AutomaticRunControl.planning
                val total=AutomaticRunControl.totalInRun
                val fraction=AutomaticRunControl.generationFraction()
                // Preserve the last known completion after a network error,
                // stop, or navigation instead of making progress disappear.
                if(isProcessing || AutomaticRunControl.paused || total>0) {
                    if(total>0) {
                        // A single bar whose purple fill grows from the LEFT.
                        // Material3's default stop indicator draws a second
                        // purple dot at the right even at 0%; do not use it
                        // for overall document completion.
                        Box(
                            modifier=Modifier.fillMaxWidth()
                                .padding(horizontal=16.dp,vertical=2.dp)
                                .height(5.dp)
                                .background(
                                    MaterialTheme.colorScheme.primary.copy(alpha=0.16f),
                                    RoundedCornerShape(50))
                        ) {
                            if(fraction>0f) {
                                Box(
                                    modifier=Modifier.fillMaxWidth(fraction.coerceIn(0f,1f))
                                        .fillMaxHeight()
                                        .background(MaterialTheme.colorScheme.primary,
                                            RoundedCornerShape(50))
                                )
                            } else {
                                Box(modifier=Modifier.size(5.dp)
                                    .background(MaterialTheme.colorScheme.primary,
                                        RoundedCornerShape(50)))
                            }
                        }
                        Text(
                            String.format(java.util.Locale.forLanguageTag(
                                if(AppLanguageSupport.languageCode(context)=="ca") "ca-ES"
                                else if(AppLanguageSupport.languageCode(context)=="es") "es-ES"
                                else "en-US"),"%.1f %%",fraction*100f),
                            modifier=Modifier.padding(horizontal=16.dp),
                            style=MaterialTheme.typography.labelSmall,
                            color=MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        // Index planning has no known denominator yet: show
                        // an empty bar with ONLY the start marker.
                        Box(
                            modifier=Modifier.fillMaxWidth()
                                .padding(horizontal=16.dp,vertical=2.dp)
                                .height(5.dp)
                                .background(
                                    MaterialTheme.colorScheme.primary.copy(alpha=0.16f),
                                    RoundedCornerShape(50))
                        ) {
                            Box(modifier=Modifier.size(5.dp)
                                .background(MaterialTheme.colorScheme.primary,
                                    RoundedCornerShape(50)))
                        }
                    }
                }
                // Network status stays directly under the single progress bar.
                // This reports Android's validated connectivity, not ChatGPT
                // server availability. Avoid falsely showing a working request.
                if(internetAvailable &&
                    AutomaticRunControl.serviceConnectionWarning.isNotBlank()) {
                    Text(
                        AutomaticRunControl.serviceConnectionWarning,
                        modifier=Modifier.padding(horizontal=16.dp,vertical=4.dp),
                        color=MaterialTheme.colorScheme.tertiary,
                        style=MaterialTheme.typography.bodySmall
                    )
                }
                if(!internetAvailable) {
                    Text(
                        AppLanguageSupport.status(context,
                            "Connexió a Internet interrompuda. La generació que necessita xarxa pot quedar pendent; comprova la Wi-Fi o les dades mòbils.",
                            "Internet connection lost. Network-dependent generation may be pending; check Wi-Fi or mobile data.",
                            "Conexión a Internet interrumpida. La generación que necesita red puede quedar pendiente; comprueba el Wi-Fi o los datos móviles."),
                        modifier=Modifier.padding(horizontal=16.dp,vertical=4.dp),
                        color=MaterialTheme.colorScheme.error,
                        style=MaterialTheme.typography.bodySmall
                    )
                }
                if(defaultExportFolderError.isNotBlank()) {
                    Text(defaultExportFolderError,
                        modifier=Modifier.padding(horizontal=16.dp,vertical=4.dp),
                        color=MaterialTheme.colorScheme.error,
                        style=MaterialTheme.typography.bodySmall)
                }
                Text(stringResource(R.string.label_saved_folder,
                    if(AutomaticRunControl.destinationPath=="Encara no s’ha exportat cap fitxer.")
                        stringResource(R.string.no_files_exported)
                    else AutomaticRunControl.destinationPath),
                    modifier=Modifier.padding(horizontal=16.dp,vertical=2.dp),
                    style=MaterialTheme.typography.bodySmall)
                recentFiles.forEachIndexed { index,item ->
                    Row(
                        modifier=Modifier.fillMaxWidth().padding(horizontal=16.dp),
                        verticalAlignment=Alignment.CenterVertically,
                        horizontalArrangement=Arrangement.spacedBy(8.dp)
                    ) {
                        Text(stringResource(
                            if(index==0) R.string.status_latest_file
                            else R.string.status_previous_file,item.name),
                            style=MaterialTheme.typography.bodySmall,
                            modifier=Modifier.weight(1f),maxLines=2)
                        MaterialQuickActions(item,
                            onOpen={openMaterial(item)},
                            onOpenFolder={openMaterialFolder(item)})
                    }
                }
                if(AutomaticRunControl.lastError.isNotBlank()) Text(
                    AutomaticRunControl.lastError,
                    modifier=Modifier.padding(horizontal=16.dp,vertical=2.dp),
                    color=MaterialTheme.colorScheme.error,
                    style=MaterialTheme.typography.bodySmall)
                if(playError.isNotBlank()) Text(
                    playError,
                    modifier=Modifier.padding(horizontal=16.dp,vertical=4.dp),
                    color=MaterialTheme.colorScheme.error,
                    style=MaterialTheme.typography.bodySmall
                )
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
                    .verticalScroll(pageScrollState)
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                when (screen) {
                    "about" -> AboutScreen()
                    "help" -> HelpScreen()
                    "library" -> saved?.let {
                        val visibleKeys=it.libraryCourses().map { entry -> courseKey(entry) }.toSet()
                        LibrarySearch(files.filter { doc -> doc.courseKey in visibleKeys }) { id,page,query ->
                            selectedFileId=id
                            searchPage=page
                            searchQuery=query
                            viewerBackScreen="library"
                            screen="viewer"
                            scope.launch { fileRepository.update(id,opened=true) }
                        }
                        SavedCoursesScreen(
                            settings = it,
                            files = files,
                            onMaterials = { id ->
                                selectedCourseId = id
                                screen = "materials"
                            },
                            onPlan = { id ->
                                selectedCourseId = id
                                screen = "course-plan"
                                scope.launch {
                                    val coursePlan = saved?.savedCourses?.firstOrNull { it.id==id }
                                    if (coursePlan != null) planningRepository.initialize(coursePlan)
                                }
                            },
                            onRoleChange = { role ->
                                scope.launch { repository.setActiveRole(role) }
                            },
                            onOpen = { id ->
                                scope.launch {
                                    repository.openSavedCourse(id,it.activeRole)
                                    screen = "home"
                                }
                            },
                            onRemove = { id ->
                                scope.launch { repository.removeSavedCourse(id) }
                            },
                            onPickCourse = { screen = "home" },
                            onImportFolder = { recoveredFolderPicker.launch(null) },
                            importing = importFolderBusy,
                            importedProgress = importFolderProgress,
                            importMessage = importFolderMessage,
                            onAiProgramme = { id ->
                                selectedCourseId = id
                                screen = "term-plan"
                            },
                            onTeacherPrep = { id ->
                                selectedCourseId=id
                                screen="teacher-preparation"
                            }
                        )
                    }
                    "materials" -> saved?.let { state ->
                        val chosen = state.libraryCourses().firstOrNull { it.id == selectedCourseId }
                        if(chosen != null) MaterialsScreen(
                            course = chosen,
                            files = files.filter { it.courseKey == courseKey(chosen) },
                            plan = allPlans.firstOrNull { it.courseKey==courseKey(chosen) },
                            onGenerate = {
                                suggestedSessionTopic=""
                                requestedMaterialKind="lesson"
                                requestedSessionKey=""
                                generatorBackScreen="materials"
                                screen = "generator"
                            },
                            onAdd = { uri,name,kind ->
                                fileRepository.add(chosen,uri,name,kind)
                            },
                            onOpen = { id ->
                                selectedFileId = id
                                viewerBackScreen="materials"
                                screen = "viewer"
                                scope.launch { fileRepository.update(id,opened=true) }
                            },
                            onStudy = { id ->
                                studyFileId=id
                                screen="study"
                                scope.launch { fileRepository.update(id,opened=true) }
                            },
                            onUpdate = { id,value ->
                                scope.launch { fileRepository.update(id,completed=value) }
                            },
                            onRemove = { id -> scope.launch { fileRepository.remove(id) } },
                            onExported = { id, destination ->
                                scope.launch { fileRepository.recordExport(id, destination) }
                            }
                        ) else Text(stringResource(R.string.material_unavailable))
                    }
                    "course-plan" -> saved?.let { state ->
                        val selected = state.libraryCourses().firstOrNull { it.id==selectedCourseId }
                        if (selected == null) Text("Curs no disponible")
                        else CoursePlanScreen(
                            course=selected,
                            plan=allPlans.firstOrNull { it.courseKey==courseKey(selected) },
                            files=files.filter { it.courseKey==courseKey(selected) },
                            onRename={ id, title ->
                                scope.launch { planningRepository.saveTopicTitle(selected,id,title) }
                            },
                            onRenameSession={ id, number, title ->
                                scope.launch {
                                    planningRepository.saveSessionTitle(selected,id,number,title)
                                }
                            },
                            onDone={ id, session, done ->
                                scope.launch {
                                    planningRepository.setSessionDone(selected,id,session,done)
                                }
                            },
                            onGenerateMaterial={ sessionId, title, kind ->
                                suggestedSessionTopic=title
                                requestedMaterialKind=kind
                                requestedSessionKey=sessionId
                                generatorBackScreen="course-plan"
                                screen="generator"
                            },
                            onOpenMaterial={ id ->
                                selectedFileId=id
                                viewerBackScreen="course-plan"
                                screen="viewer"
                                scope.launch { fileRepository.update(id,opened=true) }
                            },
                            onStudyMaterial={ id ->
                                studyFileId=id
                                screen="study"
                                scope.launch { fileRepository.update(id,opened=true) }
                            },
                            onLinkMaterial={ id,sessionId ->
                                scope.launch {
                                    fileRepository.linkExistingToSession(selected,id,sessionId)
                                }
                            },
                            onGenerateSpeech={ sessionId, filenameStem, title, kind ->
                                speechMode=kind
                                speechSessionKey=sessionId
                                speechFileStem=filenameStem
                                speechSessionTitle=title
                                screen="session-speech"
                            },
                            onImportAudio={ uri, name, sessionId, type ->
                                scope.launch { fileRepository.add(selected,uri,name,type,"imported",sessionId) }
                            },
                            onImportVideo={ uri, name, sessionId ->
                                scope.launch {
                                    fileRepository.add(
                                        selected,uri,name,"video","imported",sessionId
                                    )
                                }
                            },
                            onGenerateAvatar={ sessionId, filenameStem ->
                                val audio=fileRepository.files.first().lastOrNull {
                                    it.courseKey==courseKey(selected) &&
                                    it.sessionKey==sessionId &&
                                    it.type=="audio" && it.name.endsWith(".wav",true)
                                } ?: error("Genera primer l'àudio WAV d'aquesta sessió.")
                                val mp4Uri=AvatarVideoRenderer.render(context,audio.uri)
                                val name=MaterialFileNames.forSessionStem(filenameStem,"video")
                                check(fileRepository.add(
                                    selected,mp4Uri,name,"video","generated",sessionId
                                )) { "No s'ha pogut registrar el vídeo de l'avatar." }
                                val newVideo=fileRepository.files.first().lastOrNull {
                                    it.courseKey==courseKey(selected) &&
                                    it.sessionKey==sessionId && it.type=="video" &&
                                    it.uri==mp4Uri
                                } ?: error("No s'ha trobat l'avatar generat a la biblioteca.")
                                AutomaticExportFolder.exportIndexed(
                                    context,fileRepository,newVideo,
                                    repository.settings.first().savedCourses,
                                    planningRepository.plans.first()
                                )
                            },

                            onCurriculum={ screen="curriculum" },
                            onAiProgramme={ screen="term-plan" },
                            onGenerateBatch={
                                val count=allPlans.firstOrNull {
                                    it.courseKey==courseKey(selected)
                                }?.let {
                                    GenerationSelectionStore.selectedCount(
                                        context,courseKey(selected),it)
                                } ?:0
                                if(count>0) {
                                    AutomaticRunControl.requestManualBatch(courseKey(selected))
                                    screen="automatic"
                                }
                            }
                        )
                    }
                    "session-speech" -> saved?.let { state ->
                        val selected=state.savedCourses.firstOrNull { it.id==selectedCourseId }
                        if(selected!=null) SessionSpeechScreen(
                            sessionTitle=speechSessionTitle,
                            filenameStem=speechFileStem,
                            sessionKey=speechSessionKey,
                            initialMode=speechMode,
                            materials=files.filter {
                                it.courseKey==courseKey(selected) && it.sessionKey==speechSessionKey
                            },
                            onSaved={ uri,name,kind ->
                                scope.launch {
                                    fileRepository.add(selected,uri,name,kind,"generated",speechSessionKey)
                                }
                            }
                        ) else Text("Curs no disponible")
                    }
                    "term-plan" -> saved?.let { state ->
                        val selected = state.savedCourses.firstOrNull {
                            it.id == selectedCourseId
                        } ?: run {
                            val role = state.activeRole
                            val currentId = "$role|${state.regionCode}|${state.pathway}|" +
                                "${state.course}|${state.subject}"
                            if(currentId == selectedCourseId && state.subject.isNotBlank())
                                SavedCourse(
                                    currentId, role, state.pathway, state.course,
                                    state.subject, System.currentTimeMillis(),
                                    state.countryCode,state.regionCode
                                )
                            else null
                        }
                        if (selected == null) Text("Curs no disponible")
                        else {
                            val subjectName = catalogueSubjectsFor(selected.course)
                                .firstOrNull { it.id == selected.subject }?.displayName(context)
                                ?: selected.programme(context)?.subjects?.firstOrNull { it.id==selected.subject }?.name ?: selected.subject
                            val levelName = coursesFor(selected.pathway)
                                .firstOrNull { it.id == selected.course }
                                ?.let { stringResource(it.label) } ?: selected.programme(context)?.name ?: selected.course
                            TrimesterPlanGeneratorScreen(
                                course = selected,
                                courseTitle = levelName,
                                subjectTitle = subjectName,
                                currentPlan = allPlans.firstOrNull {
                                    it.courseKey == courseKey(selected)
                                },
                                chatGPTStatus = chatGPTStatus,
                                usageGuard = chatGPTGuard,
                                onConnect = {
                                    authReturnScreen = "term-plan"
                                    screen = "chatgpt"
                                },
                                onSave = { trimester, units ->
                                    scope.launch {
                                        planningRepository.saveTrimesterProposal(
                                            selected, trimester, units
                                        )
                                        screen = "course-plan"
                                    }
                                },
                                onAutoSaveAndContinue = { trimester, units ->
                                    if(trimester in 1..12) {
                                        AutomaticExportFolder.exportTrimesterIndex(
                                            context,selected,trimester,units)
                                        if(GenerationSelectionStore.reviewSelectionAfterIndex(context)) {
                                            GenerationSelectionStore.setReviewPending(
                                                context,courseKey(selected),trimester,true)
                                        }
                                        planningRepository.saveTrimesterProposal(
                                            selected,trimester,units,reviewed=false)
                                    }
                                    screen="automatic"
                                }
                            )
                        }
                    }
                    "teacher-preparation" -> saved?.let { state ->
                        val chosen=state.savedCourses.firstOrNull {
                            it.id==selectedCourseId && it.role=="teacher"
                        }
                        if(chosen!=null) TeacherExamPreparationScreen(
                            course=chosen,usageGuard=chatGPTGuard)
                        else Text("Selecciona una assignatura del teu espai de professor.")
                    }
                    "curriculum" -> saved?.let { state ->
                        val selected = state.savedCourses.firstOrNull { it.id==selectedCourseId }
                        if (selected == null) {
                            Text("Curs no disponible")
                        } else {
                            val title = catalogueSubjectsFor(selected.course)
                                .firstOrNull { it.id == selected.subject }?.displayName(context)
                                ?: selected.programme(context)?.subjects?.firstOrNull { it.id==selected.subject }?.name ?: selected.subject
                            val level = coursesFor(selected.pathway)
                                .firstOrNull { it.id == selected.course }
                                ?.let { stringResource(it.label) } ?: selected.programme(context)?.name ?: selected.course
                            CurriculumSourceScreen(
                                course=selected,
                                courseTitle=level,
                                subjectTitle=title,
                                hasExistingPlan=allPlans.any {
                                    it.courseKey==courseKey(selected)
                                },
                                chatGPTStatus=chatGPTStatus,
                                usageGuard=chatGPTGuard,
                                onChatGPT={
                                    authReturnScreen="curriculum"
                                    screen="chatgpt"
                                },
                                onApplyPlan={ topics ->
                                    scope.launch {
                                        planningRepository.saveReviewedProposal(selected, topics)
                                        screen="course-plan"
                                    }
                                }
                            )
                        }
                    }
                    "generator" -> saved?.let { state ->
                        val chosen = state.savedCourses.firstOrNull { it.id == selectedCourseId }
                        if (chosen != null) {
                            val title = catalogueSubjectsFor(chosen.course)
                                .firstOrNull { it.id == chosen.subject }?.displayName(context)
                                ?: chosen.programme(context)?.subjects?.firstOrNull { it.id==chosen.subject }?.name ?: chosen.subject
                            val level = coursesFor(chosen.pathway)
                                .firstOrNull { it.id == chosen.course }
                                ?.let { stringResource(it.label) } ?: chosen.programme(context)?.name ?: chosen.course
                            GenerateScreen(
                                course = chosen,
                                subjectTitle = title,
                                courseTitle = level,
                                sessionDuration=allPlans.firstOrNull { it.courseKey==courseKey(chosen) }?.let { plan ->
                                    val parts=requestedSessionKey.split('|')
                                    val period=parts.first().toIntOrNull() ?:return@let null
                                    val n=parts.getOrNull(2)?.toIntOrNull() ?:return@let null
                                    val offset=plan.topics.filter { it.trimester==period }.takeWhile { it.id!=parts[1] }.sumOf { it.sessions }
                                    Timing.resolve(context,chosen).sessionMinutes(period,offset+n)
                                },
                                chatGPTStatus = chatGPTStatus,
                                usageGuard = chatGPTGuard,
                                onChatGPT = {
                                    authReturnScreen = "generator"
                                    screen = "chatgpt"
                                },
                                preferredKind = requestedMaterialKind,
                                sessionKey = requestedSessionKey,
                                sessionFileStem = allPlans.firstOrNull {
                                    it.courseKey == courseKey(chosen)
                                }?.let { plan ->
                                    val parts=requestedSessionKey.split('|')
                                    val term=parts.getOrNull(0)?.toIntOrNull()
                                    val unit=plan.topics.firstOrNull {
                                        it.trimester==term && it.id==parts.getOrNull(1)
                                    }
                                    val local=parts.getOrNull(2)?.toIntOrNull()
                                    if(unit!=null && local!=null && local in 1..unit.sessions) {
                                        val units=plan.topics.filter { it.trimester==term }
                                        val index=plan.topics.indexOf(unit)+1
                                        val number=units.takeWhile { it.id!=unit.id }.sumOf { it.sessions }+local
                                        MaterialFileNames.sessionStem(index,number,unit.sessionTitle(local))
                                    } else ""
                                }.orEmpty(),
                                suggestedTopic = suggestedSessionTopic.ifBlank {
                                    allPlans.firstOrNull { it.courseKey==courseKey(chosen) }
                                        ?.topics?.sortedBy { it.trimester }?.firstOrNull()
                                        ?.let { unit ->
                                            unit.sessionTitles.firstOrNull()
                                                ?.takeIf { it.isNotBlank() } ?: unit.title
                                        }.orEmpty()
                                },
                                onSaved = { uri, name, kind, origin, sessionId ->
                                    scope.launch {
                                        fileRepository.add(
                                            chosen, uri, name, kind, origin, sessionId
                                        )
                                    }
                                }
                            )
                        } else Text(stringResource(R.string.material_unavailable))
                    }
                    "study" -> {
                        val material=files.firstOrNull { it.id==studyFileId }
                        if(material!=null && material.name.endsWith(".pdf",true)) {
                            StudentStudyScreen(
                                source=material,
                                relatedFiles=files.filter {
                                    it.courseKey==material.courseKey &&
                                        it.sessionKey==material.sessionKey
                                },
                                usageGuard=chatGPTGuard)
                        } else Text(AppLanguageSupport.status(context,
                            "No hi ha cap PDF per repassar.",
                            "No PDF available for study.",
                            "No hay PDF para repasar."))
                    }
                    "viewer" -> {
                        val file = files.firstOrNull { it.id == selectedFileId }
                        if(file != null) MaterialViewer(
                            file,
                            plan = allPlans.firstOrNull { it.courseKey==file.courseKey },
                            relatedMaterials=files,initialPage=searchPage,initialQuery=searchQuery,
                            onExported = { destination ->
                                scope.launch { fileRepository.recordExport(file.id, destination) }
                            },
                            onStudy = {
                                studyFileId=file.id
                                screen="study"
                            },
                            onHide = {
                                selectedFileId=""
                                screen=viewerBackScreen.takeUnless { it=="viewer" } ?: "home"
                            }
                        )
                        else Text(stringResource(R.string.material_unavailable))
                    }
                    "chatgpt" -> ChatGPTAccountScreen(
                        status = chatGPTStatus,
                        usageGuard = chatGPTGuard,
                        onSignIn = { ChatGPTAuth.signIn(context,
                            requestConsent = chatGPTStatus.connected &&
                                !chatGPTStatus.inferenceAllowed) },
                        onSignOut = { ChatGPTAuth.signOut() }
                    )
                    "automatic" -> Unit
                    "backup" -> BackupScreen(
                        settingsRepo = repository,
                        plansRepo = planningRepository,
                        library = fileRepository,
                        usageGuard = chatGPTGuard
                    )
                    "settings" -> saved?.let {
                        SettingsScreen(
                            settings = it,
                            chatGPTStatus=chatGPTStatus,
                            startupModelReady=startupModelReady && (!needCatalogue || (statuses.size>=3 && statuses.values.none { it=="loading" })),
                            onClear = { scope.launch { repository.clearSelection() } },
                            onCalibration = { screen = "calibration" },
                            onChatGPT = {
                                authReturnScreen = "settings"
                                screen = "chatgpt"
                            },
                            onBackup = { screen = "backup" },
                            onResetFinished={ mode ->
                                homeMode=AutoGenerationConfig.homeMode(context)
                                lastAutoSelection=""
                                playError=""
                                selectedCourseId=""
                                requestedSessionKey=""
                                screenHistory.clear()
                                screen="home"
                                if(mode!=AppResetMode.CONTENT_ONLY) {
                                    AppCompatDelegate.setApplicationLocales(
                                        LocaleListCompat.getEmptyLocaleList())
                                }
                            }
                        )
                    }
                    "calibration" -> CalibrationScreen(
                        subtitleHeight = subtitleHeight,
                        onSubtitleHeight = { subtitleHeight = it },
                        onFinish = { scope.launch { repository.saveSubtitleHeight(subtitleHeight) } }
                    )
                    else -> {
                        if (saved == null) {
                            CircularProgressIndicator()
                        } else {
                        Image(
                            painter = painterResource(R.drawable.lectav_logo_approved),
                            contentDescription = "LECTAV: avatar docent amb tauleta i recursos educatius",
                            modifier = Modifier.fillMaxWidth().heightIn(max = 320.dp),
                            contentScale = ContentScale.Fit
                        )
                        Text(
                            stringResource(R.string.tagline),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(stringResource(R.string.introduction))
                        Text(stringResource(R.string.work_mode),style=MaterialTheme.typography.titleMedium)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(stringResource(R.string.manual_mode))
                            Switch(
                                checked = homeMode=="automatic",
                                onCheckedChange = { enabled ->
                                    val selected = if(enabled) "automatic" else "manual"
                                    AutoGenerationConfig.saveHomeMode(context,selected)
                                    homeMode=selected
                                    if(enabled) AutomaticRunControl.play()
                                    else AutomaticRunControl.stop()
                                }
                            )
                            Text(stringResource(R.string.automatic_mode))
                        }
                        Text(stringResource(R.string.work_mode_explanation),
                            style=MaterialTheme.typography.bodySmall)
                        TerritoryCatalogueControls(
                            settings=saved!!,pathway=pathway,
                            repository=repository,usageGuard=chatGPTGuard,
                            planningRepository=planningRepository,
                            authorised=chatGPTStatus.inferenceAllowed
                        )

                        if(!catalonia) {
                            val pack=TerritoryPacks.lookup(saved!!.countryCode,saved!!.regionCode)
                            Text(pack?.scope ?: AppLanguageSupport.status(context,
                                "Sense catàleg automàtic verificat. Es conserven les dades territorials disponibles.",
                                "No verified automatic catalogue. Available local data is retained.",
                                "Sin catálogo automático verificado. Se conservan los datos disponibles."),
                                style=MaterialTheme.typography.bodySmall)
                        }
                        val stageRevision=TerritoryCurriculumPolicy.revision
                        val territorialStages=remember(saved?.countryCode,
                            saved?.regionCode,stageRevision,packRevision) {
                            TerritoryCurriculumPolicy.allowedPathways(context,
                                saved?.countryCode ?: "ES",
                                saved?.regionCode ?: "ES-CT")
                        }
                        run {
                            var stagesExpanded by remember { mutableStateOf(false) }
                            Box(modifier=Modifier.fillMaxWidth()) {
                                OutlinedButton(
                                    enabled=territorialStages.isNotEmpty(),
                                    onClick={stagesExpanded=true},
                                    modifier=Modifier.fillMaxWidth()
                                ) {
                                    Text(territorialStages.firstOrNull {
                                        it.id==pathway
                                    }?.name ?: AppLanguageSupport.status(context,
                                        "Selecciona un itinerari del territori",
                                        "Select a pathway available in this region",
                                        "Selecciona un itinerario del territorio"))
                                }
                                DropdownMenu(expanded=stagesExpanded,
                                    onDismissRequest={stagesExpanded=false}) {
                                    territorialStages.forEach { stage ->
                                        DropdownMenuItem(
                                            text={Text(stage.name)},
                                            onClick={
                                                stagesExpanded=false
                                                scope.launch {
                                                    repository.choosePathway(stage.id)
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                            if(territorialStages.isEmpty())Text(
                                AppLanguageSupport.status(context,
                                    "Actualitza primer la normativa del territori per carregar els itineraris disponibles.",
                                    "Refresh this region's legislation to load available pathways.",
                                    "Actualiza primero la normativa territorial para cargar itinerarios."),
                                style=MaterialTheme.typography.bodySmall)
                        }
                        if(isCatalanGeneral) {
                            ChoiceDropdown(
                                label = stringResource(R.string.select_course),
                                choices = courses,
                                selectedId = course,
                                enabled = courses.isNotEmpty(),
                                onChoose = { value ->
                                    scope.launch { repository.chooseCourse(value) }
                                }
                            )
                        } else {
                            var regionalCourseMenu by remember(pathway,saved?.regionCode) { mutableStateOf(false) }
                            var search by remember(pathway,regionalCourseMenu) { mutableStateOf("") }
                            if(catalonia && pathway.isNotEmpty() && pathway !in setOf("grau","master")) {
                                val feed=AnnualCatalogue.key(pathway)
                                val source=when(feed) {
                                    AnnualCatalogue.SOC -> "SOC"
                                    AnnualCatalogue.FP -> "FP · Generalitat"
                                    else -> "LECTAV · XTEC"
                                }
                                when(statuses[feed]) {
                                    "ready" -> Text("$source · ${downloaded.size} · "+
                                        AppLanguageSupport.status(context,"Desat al dispositiu","Saved on device","Guardado en el dispositivo"))
                                    "pending" -> TextButton(onClick={retry++},enabled=internetAvailable) {
                                        Text("$source · "+AppLanguageSupport.status(context,
                                            "Actualització pendent · Torna-ho a provar","Update pending · Retry","Actualización pendiente · Reintentar"))
                                    }
                                    else -> LinearProgressIndicator(modifier=Modifier.fillMaxWidth())
                                }
                            }
                            val vocational=pathway in setOf("cert","cfgs","cfgm","grau","master")
                            var wholeProgramme by remember(pathway,saved?.regionCode,homeMode) { mutableStateOf(pathway !in setOf("grau","master")) }
                            if(vocational && homeMode=="automatic" && saved?.activeRole=="teacher") {
                                Row(verticalAlignment=Alignment.CenterVertically) {
                                    Checkbox(checked=wholeProgramme,onCheckedChange={ wholeProgramme=it })
                                    Text(AppLanguageSupport.status(context,"Genera tots els mòduls del programa seleccionat",
                                        "Generate all modules in the selected programme","Generar todos los módulos del programa seleccionado"))
                                }
                            }
                            Box(modifier=Modifier.fillMaxWidth()) {
                                OutlinedButton(
                                    enabled=regionalProgrammes.isNotEmpty(),
                                    onClick={regionalCourseMenu=true},
                                    modifier=Modifier.fillMaxWidth()
                                ) {
                                    Text(regionalProgrammes.firstOrNull {
                                        it.id==course
                                    }?.name ?: AppLanguageSupport.status(context,
                                        "Selecciona un cicle o curs",
                                        "Select a programme or grade",
                                        "Selecciona un ciclo o curso"))
                                }
                                if(regionalCourseMenu) androidx.compose.ui.window.Dialog(
                                    onDismissRequest={regionalCourseMenu=false}) {
                                    Surface(shape=RoundedCornerShape(16.dp)) {
                                    Column(Modifier.fillMaxWidth().padding(12.dp)) {
                                    val results=remember(search,regionalProgrammes) {
                                        regionalProgrammes.filter { AnnualCatalogue.matches(it,search) }
                                    }
                                    OutlinedTextField(value=search,onValueChange={search=it},singleLine=true,
                                        modifier=Modifier.fillMaxWidth(),label={Text(AppLanguageSupport.status(context,
                                            "Codi, nom, família o mòdul","Code, name, family or module","Código, nombre, familia o módulo"))})
                                    Text("${results.size} / ${regionalProgrammes.size}")
                                    LazyColumn(Modifier.weight(1f,fill=false).fillMaxWidth()) {
                                    items(results,key={it.id}) { p ->
                                        DropdownMenuItem(
                                            text={Text(listOf(p.name,p.family,"(${p.subjects.size})").filter { it.isNotBlank() }.joinToString(" · "))},
                                            onClick={
                                                regionalCourseMenu=false
                                                val batch=p.subjects.isNotEmpty() && vocational && wholeProgramme && homeMode=="automatic" && saved?.activeRole=="teacher"
                                                scope.launch {
                                                    if(batch) {
                                                        if(!repository.chooseProgramme(pathway,p.id)) {
                                                            playError=AppLanguageSupport.status(context,
                                                                "Revisa el catàleg o el límit de 500 cursos.",
                                                                "Check the catalogue or the 500-course limit.",
                                                                "Revisa el catálogo o el límite de 500 cursos.")
                                                        }
                                                    } else repository.chooseCourse(p.id)
                                                }
                                            }
                                        )
                                    }
                                    }
                                    TextButton(onClick={regionalCourseMenu=false}) {
                                        Text(stringResource(android.R.string.cancel))
                                    }
                                    }
                                    }
                                }
                            }
                        }
                        SubjectDropdown(
                            label = when(pathway) {
                                "cert","cfgm","cfgs" -> AppLanguageSupport.status(context,"Mòdul professional","Professional module","Módulo profesional")
                                "infantil" -> AppLanguageSupport.status(context,"Eix o àrea","Learning area","Eje o área")
                                else -> stringResource(R.string.select_subject)
                            },
                            choices = subjects,
                            selectedId = subject,
                            enabled = subjects.isNotEmpty(),
                            onChoose = { value -> scope.launch { repository.chooseSubject(value) } }
                        )
                        if(subject.isNotBlank() && subjects.any { it.id==subject }) {
                            val state=saved!!
                            val selected=SavedCourse("${state.regionCode}|$pathway|$course|$subject",
                                state.activeRole,pathway,course,subject,0L,state.countryCode,state.regionCode)
                            ScheduleEditor(context,selected)
                        }
                        // Same persisted SAF directory as the picker in Settings.
                        val selectedHomeFolder=AutomaticExportFolder.selectedTree(context)
                        if(homeFolderRevision == -1) Text("")
                        Text(stringResource(R.string.settings_folder_heading),
                            style=MaterialTheme.typography.labelLarge)
                        Text(selectedHomeFolder?.let {
                            stringResource(R.string.settings_folder_selected,
                                it.lastPathSegment.orEmpty())
                        } ?: stringResource(R.string.settings_folder_private),
                            style=MaterialTheme.typography.bodySmall)
                        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick={homeFolderPicker.launch(null)}) {
                                Text(stringResource(R.string.settings_folder_select))
                            }
                            if(selectedHomeFolder!=null) OutlinedButton(onClick={
                                AutomaticExportFolder.clear(context)
                                homeFolderRevision++
                            }) { Text(stringResource(R.string.settings_folder_default)) }
                        }
                        if(homeFolderError.isNotBlank()) Text(homeFolderError,
                            color=MaterialTheme.colorScheme.error)
                        if (pathway.isNotBlank() && course.isNotBlank() && subject.isNotBlank()) {
                            val alreadySaved = saved?.savedCourses?.any { entry ->
                                entry.role == saved?.activeRole &&
                                entry.pathway == pathway &&
                                entry.countryCode == saved?.countryCode &&
                                entry.regionCode == saved?.regionCode &&
                                entry.course == course &&
                                entry.subject == subject
                            } == true
                            OutlinedButton(
                                enabled = !alreadySaved,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = { scope.launch { repository.saveCurrentCourse() } }
                            ) {
                                Text(
                                    stringResource(
                                        if (alreadySaved) R.string.library_saved
                                        else R.string.library_save
                                    )
                                )
                            }

                        }
                        if (!isCatalanGeneral && pathway.isNotBlank() && (course.isNotBlank() || regionalProgrammes.isEmpty()) && subjects.isEmpty()) {
                            Text(AppLanguageSupport.status(context,
                                "El catàleg no indica els mòduls d’aquest programa. Consulta la fitxa oficial.",
                                "The catalogue lists no modules for this programme. Check the official record.",
                                "El catálogo no indica los módulos de este programa. Consulta la ficha oficial."),
                                style=MaterialTheme.typography.bodySmall)
                            downloaded.firstOrNull { it.id==course }?.let { record ->
                                TextButton(onClick={
                                    runCatching { context.startActivity(Intent(Intent.ACTION_VIEW,Uri.parse(record.sourceUrl))) }
                                }) { Text(stringResource(R.string.catalogue_source_button)) }
                            }
                        } else {
                            Text(
                                if(isCatalanGeneral)
                                    stringResource(R.string.catalogue_scope_note)
                                else AppLanguageSupport.status(context,
                                    "Currículum territorial: les propostes d'IA s'han de contrastar amb els RA, mòduls i normes del país seleccionat.",
                                    "Regional curriculum: verify AI suggestions against official learning outcomes, modules and regulations.",
                                    "Currículo territorial: contrasta las propuestas de IA con los módulos, RA y normativa oficial."),
                                style = MaterialTheme.typography.bodySmall
                            )
                            if (course == "batx2") {
                                Text(stringResource(R.string.catalogue_batx2_note), style = MaterialTheme.typography.bodySmall)
                            }
                            val chosen = subjects.find { it.id == subject }
                            if (chosen != null) {
                                Text(
                                    (if(isCatalanGeneral) chosen.displayName(context)
                                      else chosen.officialNameCa)+" · "+
                                      (if(isCatalanGeneral) stringResource(chosen.kind.labelRes)
                                       else AppLanguageSupport.status(context,
                                          "Provisional / confirma RA oficials",
                                          "Provisional / verify official outcomes",
                                          "Provisional / verificar RA oficiales")),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                TextButton(onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(chosen.sourceUrl)))
                                    }
                                }) {
                                    Text(stringResource(R.string.catalogue_source_button))
                                }
                                if (saved?.activeRole == "teacher" &&
                                    homeMode=="manual") {
                                    Button(
                                        modifier = Modifier.fillMaxWidth(),
                                        onClick = {
                                            scope.launch {
                                                // Persist the selected subject before
                                                // opening its own term planner.
                                                repository.saveCurrentCourse()
                                                selectedCourseId =
                                                    "${saved?.activeRole ?: "teacher"}|${saved?.regionCode ?: "ES-CT"}|" +
                                                    "$pathway|$course|$subject"
                                                screen = "term-plan"
                                            }
                                        }
                                    ) {
                                        Text(stringResource(R.string.generate_trimester_plan))
                                    }
                                    Text(
                                        "En mode manual pots revisar l'índex abans de desar-lo.",
                                        style=MaterialTheme.typography.bodySmall
                                    )
                                } else if(saved?.activeRole=="teacher" &&
                                    homeMode=="automatic") {
                                    Text(
                                        "Mode automàtic: LECTAV crea l'índex, les sessions " +
                                        "i els PDF sense haver de prémer Genera.",
                                        style=MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                        HorizontalDivider()
                        OutlinedButton(
                            onClick={
                                settingsReturnScreen="home"
                                screen="settings"
                            },
                            modifier=Modifier.fillMaxWidth()
                        ) {
                            Text(stringResource(R.string.settings))
                        }
                        Text(stringResource(R.string.future_features), fontWeight = FontWeight.SemiBold)
                        Button(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.generate_lesson_pdf))
                        }
                        Button(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.generate_exercise_pdf))
                        }
                        Button(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.start_avatar))
                        }
                        Text(stringResource(R.string.not_yet_available), style = MaterialTheme.typography.bodySmall)
                        Text(stringResource(R.string.saved_selection_message), style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                // A single, stable composition keeps the automatic state machine
                // mounted while the user visits other app screens.
                if((screen=="automatic" || AutomaticRunControl.keepAlive) &&
                    filesHydrated && plansHydrated) {
                    saved?.let { snapshot ->
                        Box(
                            modifier=if(screen=="automatic") Modifier.fillMaxWidth()
                                else Modifier.size(0.dp).clipToBounds()
                        ) {
                            // Without a Column, Compose places all emitted Text
                            // components at the same origin (the overlap in the screenshot).
                            Column(
                                modifier=Modifier.fillMaxWidth(),
                                verticalArrangement=Arrangement.spacedBy(12.dp)
                            ) {
                            AutomaticCourseScreen(
                                courses=snapshot.savedCourses,
                                plans=allPlans,
                                planningRepository=planningRepository,
                                files=files,
                                library=fileRepository,
                                usageGuard=chatGPTGuard,
                                connected=chatGPTStatus.connected,
                                accountEmail=chatGPTStatus.email,
                                inferenceAllowed=chatGPTStatus.inferenceAllowed,
                                startupModelReady=startupModelReady && (!needCatalogue || (statuses.size>=3 && statuses.values.none { it=="loading" })),
                                onSettings={
                                    settingsReturnScreen="automatic"
                                    authReturnScreen="automatic"
                                    screen="chatgpt"
                                },
                                onConnect={
                                    authReturnScreen="automatic"
                                    screen="chatgpt"
                                },
                                onOpenMaterial={ openMaterial(it) },
                                onOpenMaterialFolder={ openMaterialFolder(it) }
                            )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChoiceDropdown(
    label: String,
    choices: List<Choice>,
    selectedId: String,
    enabled: Boolean = true,
    onChoose: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selected = choices.find { it.id == selectedId }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                enabled = enabled,
                onClick = { expanded = true }
            ) {
                Text(if (selected != null) stringResource(selected.label) else stringResource(R.string.please_select))
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                choices.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(stringResource(item.label)) },
                        onClick = { onChoose(item.id); expanded = false }
                    )
                }
            }
        }
    }
}


@Composable
private fun SubjectDropdown(
    label: String,
    choices: List<SubjectOption>,
    selectedId: String,
    enabled: Boolean = true,
    onChoose: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selected = choices.find { it.id == selectedId }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                enabled = enabled,
                onClick = { expanded = true }
            ) {
                Text(selected?.displayName(androidx.compose.ui.platform.LocalContext.current) ?: stringResource(R.string.please_select))
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                choices.forEach { item ->
                    DropdownMenuItem(
                        text = {
                            Column {
                                Text(item.displayName(androidx.compose.ui.platform.LocalContext.current))
                                Text(
                                    stringResource(item.kind.labelRes),
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        },
                        onClick = { onChoose(item.id); expanded = false }
                    )
                }
            }
        }
    }
}



@Composable
private fun SavedCoursesScreen(
    settings: SavedSettings,
    files: List<LocalMaterial>,
    onMaterials: (String) -> Unit,
    onPlan: (String) -> Unit,
    onRoleChange: (String) -> Unit,
    onOpen: (String) -> Unit,
    onRemove: (String) -> Unit,
    onPickCourse: () -> Unit,
    onImportFolder: () -> Unit,
    importing: Boolean,
    importedProgress: Int,
    importMessage: String,
    onAiProgramme: (String) -> Unit,
    onTeacherPrep: (String) -> Unit
) {
    var pendingRemoval by remember { mutableStateOf<SavedCourse?>(null) }
    val entries = settings.libraryCourses()
        .sortedWith(
            compareByDescending<SavedCourse> { entry ->
                if(settings.activeRole=="teacher") files.count {
                    it.courseKey==courseKey(entry) && it.origin=="generated"
                } else 0
            }.thenByDescending { it.lastOpenedAt }
                .thenBy { it.course }
                .thenBy { it.subject }
        )

    Text(stringResource(R.string.library_title), style = MaterialTheme.typography.titleLarge)
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        FilterChip(
            selected = settings.activeRole == "teacher",
            onClick = { onRoleChange("teacher") },
            label = { Text(stringResource(R.string.library_teacher)) }
        )
        FilterChip(
            selected = settings.activeRole == "student",
            onClick = { onRoleChange("student") },
            label = { Text(stringResource(R.string.library_student)) }
        )
    }
    Text(
        stringResource(R.string.library_intro),
        style = MaterialTheme.typography.bodySmall
    )
    Button(onClick = onPickCourse, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.library_choose_course))
    }
    OutlinedButton(
        modifier=Modifier.fillMaxWidth(),
        enabled=!importing && !AutomaticRunControl.running &&
            !AutomaticRunControl.planning,
        onClick=onImportFolder
    ) {
        Text(AppLanguageSupport.status(
            androidx.compose.ui.platform.LocalContext.current,
            "Importa tots els cursos d'una carpeta",
            "Import all courses from a folder",
            "Importa todos los cursos de una carpeta"))
    }
    Text(AppLanguageSupport.status(
        androidx.compose.ui.platform.LocalContext.current,
        "Selecciona la carpeta Lectav o una carpeta superior. S'exploraran totes les subcarpetes, es reconstruiran els cursos, les unitats i les sessions i es conservaran els materials existents. No es copiaran ni s'esborraran els originals.",
        "Select the Lectav folder or a parent folder. All subfolders will be scanned to recover courses, units and sessions while preserving existing materials. Originals are not copied or deleted.",
        "Selecciona la carpeta Lectav o una carpeta superior. Se explorarán las subcarpetas para recuperar cursos, unidades y sesiones sin borrar los materiales existentes."),
        style=MaterialTheme.typography.bodySmall)
    if(importing) {
        Text(AppLanguageSupport.status(
            androidx.compose.ui.platform.LocalContext.current,
            "Explorant la carpeta: ",
            "Scanning folder: ",
            "Explorando carpeta: ")+importedProgress,
            style=MaterialTheme.typography.bodyMedium)
    }
    if(importMessage.isNotBlank()) {
        Text(importMessage,style=MaterialTheme.typography.bodyMedium)
    }
    if (entries.isEmpty()) {
        Text(stringResource(R.string.library_empty))
    } else {
        Text(
            stringResource(if(settings.activeRole=="teacher")
                R.string.material_sort_note else R.string.library_sort_note),
            style = MaterialTheme.typography.bodySmall
        )
        entries.forEach { entry ->
            val title = catalogueSubjectsFor(entry.course)
                .firstOrNull { it.id == entry.subject }?.displayName(androidx.compose.ui.platform.LocalContext.current)
                ?:RegionalCurriculumCatalogue.getSubject(
                    androidx.compose.ui.platform.LocalContext.current,
                    entry.countryCode,entry.regionCode,entry.pathway,
                    entry.course,entry.subject)?.name ?: entry.subject
            val level = coursesFor(entry.pathway)
                .firstOrNull { it.id == entry.course }?.let { stringResource(it.label) }
                ?: entry.course
            val related = files.filter { it.courseKey==courseKey(entry) }
            val generatedCount = related.count { it.origin=="generated" }
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Text(level, style = MaterialTheme.typography.bodyMedium)
                    Text(
                        stringResource(R.string.material_counts,
                            related.count { it.type != "video" },
                            related.count { it.type == "video" }) +
                            " · $generatedCount PDF generats",
                        style = MaterialTheme.typography.bodySmall
                    )
                    if (settings.activeRole == "teacher") {
                        OutlinedButton(
                            onClick = { onAiProgramme(entry.id) },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text(stringResource(R.string.generate_trimester_plan)) }
                        OutlinedButton(
                            onClick={onTeacherPrep(entry.id)},
                            modifier=Modifier.fillMaxWidth()
                        ) {
                            Text(AppLanguageSupport.status(
                                androidx.compose.ui.platform.LocalContext.current,
                                "Prepara proves d'idoneïtat i oposicions",
                                "Prepare teacher eligibility and examinations",
                                "Preparar pruebas de idoneidad y oposiciones"))
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(onClick = { onMaterials(entry.id) }) {
                            Text(stringResource(R.string.materials_title))
                        }
                        OutlinedButton(onClick = { onPlan(entry.id) }) {
                            Text(stringResource(R.string.syllabus))
                        }
                        OutlinedButton(onClick = { onOpen(entry.id) }) {
                            Text(stringResource(R.string.library_open))
                        }
                        if(settings.savedCourses.any { it.id==entry.id && it.role==settings.activeRole })
                        OutlinedButton(onClick = { pendingRemoval = entry }) {
                            Text(stringResource(R.string.library_remove))
                        }
                    }
                }
            }
        }
    }
    Text(stringResource(R.string.library_offline_note), style = MaterialTheme.typography.bodySmall)
    pendingRemoval?.let { entry ->
        AlertDialog(
            onDismissRequest = { pendingRemoval = null },
            title = { Text(stringResource(R.string.library_remove_title)) },
            text = { Text(stringResource(R.string.library_remove_confirm)) },
            confirmButton = {
                TextButton(onClick = {
                    onRemove(entry.id)
                    pendingRemoval = null
                }) { Text(stringResource(R.string.library_remove)) }
            },
            dismissButton = {
                TextButton(onClick = { pendingRemoval = null }) {
                    Text(stringResource(R.string.library_cancel))
                }
            }
        )
    }
}

private data class AppLanguage(val code: String, val name: String)
private val appLanguages = listOf(
    AppLanguage("en", "English"),
    AppLanguage("ca", "Català"),
    AppLanguage("es", "Español"),
    AppLanguage("fr", "Français"),
    AppLanguage("pt", "Português"),
    AppLanguage("de", "Deutsch"),
    AppLanguage("ar", "العربية"),
    AppLanguage("hi", "हिन्दी"),
    AppLanguage("zh-CN", "简体中文"),
    AppLanguage("ja", "日本語")
)

@Composable
private fun SettingsScreen(
    settings: SavedSettings,
    chatGPTStatus: ChatGPTAuthState,
    startupModelReady: Boolean,
    onClear: () -> Unit,
    onCalibration: () -> Unit,
    onChatGPT: () -> Unit,
    onBackup: () -> Unit,
    onResetFinished: (AppResetMode)->Unit
) {
    // Subscribe to configuration changes so the picker refreshes after locale changes.
    val config = LocalConfiguration.current
    val currentTag = AppCompatDelegate.getApplicationLocales()
        .toLanguageTags().substringBefore(",")
    val activeLanguage = if (currentTag.startsWith("zh", ignoreCase = true)) "zh-CN"
        else appLanguages.firstOrNull { it.code.equals(currentTag, ignoreCase = true) }?.code
            ?: "system"
    var expanded by remember { mutableStateOf(false) }
    val context=LocalContext.current
    val resetScope=rememberCoroutineScope()
    var resetRequest by remember { mutableStateOf<AppResetMode?>(null) }
    var resetBusy by remember { mutableStateOf(false) }
    var resetMessage by remember { mutableStateOf("") }
    var voicePackExpanded by remember { mutableStateOf(false) }
    var voiceDownloadingId by remember { mutableStateOf("") }
    var voiceDownloadMessage by remember { mutableStateOf("") }
    var voiceInstalledRevision by remember { mutableIntStateOf(0) }
    val installedVoiceIds=remember(voiceInstalledRevision) {
        EmbeddedSpeech.installed(context).map { it.id }.toSet()
    }
    var models by remember { mutableStateOf(emptyList<ChatGPTModel>()) }
    var modelError by remember { mutableStateOf("") }
    var revision by remember { mutableIntStateOf(0) }
    var savedRequestLimit by remember { mutableIntStateOf(AutoGenerationConfig.maxRequests(context)) }
    var requestLimitInput by rememberSaveable { mutableStateOf(savedRequestLimit.toString()) }
    val requestedLimit = requestLimitInput.toIntOrNull()
    val validRequestLimit = requestedLimit != null && requestedLimit in 1..500
    var exportFolderRevision by remember { mutableIntStateOf(0) }
    var exportFolderError by remember { mutableStateOf("") }
    val autoFolderPicker=rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocumentTree()
    ) { uri ->
        if(uri!=null)runCatching {
            AutomaticExportFolder.saveTree(context,uri)
        }.onSuccess {
            exportFolderRevision++
            exportFolderError=""
        }.onFailure { exportFolderError=it.localizedMessage ?: context.getString(R.string.settings_folder_error) }
    }
    LaunchedEffect(chatGPTStatus.inferenceAllowed, startupModelReady) {
        if(chatGPTStatus.inferenceAllowed && startupModelReady) {
            runCatching { ChatGPTInference.availableModels() }
                .onSuccess {
                    models=it;modelError=""
                    if(it.none { model -> model.slug == AutoGenerationConfig.globalModel(context) }) {
                        AutoGenerationConfig.strongestAvailableModel(it)?.let { best ->
                            AutoGenerationConfig.setGlobalModel(context,best.slug)
                            revision++
                        }
                    }
                }
                .onFailure { modelError=it.localizedMessage ?: context.getString(R.string.settings_model_error) }
        }
    }

    Text(stringResource(R.string.settings_title), style = MaterialTheme.typography.titleLarge)
    Text(stringResource(R.string.settings_saved_note))
    Text(stringResource(R.string.interface_language), style = MaterialTheme.typography.labelLarge)
    Box(modifier = Modifier.fillMaxWidth()) {
        OutlinedButton(modifier = Modifier.fillMaxWidth(), onClick = { expanded = true }) {
            Text(appLanguages.firstOrNull { it.code == activeLanguage }?.name
                ?: stringResource(R.string.language_system))
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.language_system)) },
                onClick = {
                    expanded = false
                    AppCompatDelegate.setApplicationLocales(LocaleListCompat.getEmptyLocaleList())
                }
            )
            appLanguages.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item.name) },
                    onClick = {
                        expanded = false
                        AppCompatDelegate.setApplicationLocales(
                            LocaleListCompat.forLanguageTags(item.code)
                        )
                    }
                )
            }
        }
    }
    Text(stringResource(R.string.language_help), style = MaterialTheme.typography.bodySmall)
    // The application locale controls buttons, menus and status text ONLY.
    // Course language is separately persisted and reused by every generator.
    val contentOptions=remember(config.locales) {
        val existing=appLanguages.map { it.copy(code=it.code.substringBefore("-")) }
        existing + AppLanguageSupport.contentNames.filterKeys { code -> existing.none { it.code==code } }
            .map { (code,name) ->
                val label=java.util.Locale.forLanguageTag(code).getDisplayName(config.locales[0])
                AppLanguage(code,label.takeIf { it.isNotBlank() && !it.equals(code,true) } ?: name)
            }.sortedBy { it.name.lowercase() }
    }
    var contentLanguage by remember(settings.countryCode) {
        mutableStateOf(AppLanguageSupport.selectedContentLanguage(context))
    }
    var contentLanguageExpanded by remember { mutableStateOf(false) }
    Text(AppLanguageSupport.status(context,
        "Idioma del contingut dels cursos",
        "Course content language",
        "Idioma del contenido de los cursos"),
        style=MaterialTheme.typography.labelLarge)
    Box(modifier=Modifier.fillMaxWidth()) {
        OutlinedButton(
            modifier=Modifier.fillMaxWidth(),
            enabled=!AutomaticRunControl.running && !AutomaticRunControl.planning,
            onClick={contentLanguageExpanded=true}
        ) {
            Text(if(contentLanguage=="interface")
                AppLanguageSupport.status(context,
                    "Igual que l'idioma de l'aplicació",
                    "Same as application language",
                    "Igual que el idioma de la aplicación")
            else contentOptions.firstOrNull {
                it.code==contentLanguage
            }?.name ?: contentLanguage)
        }
        DropdownMenu(expanded=contentLanguageExpanded,
            onDismissRequest={contentLanguageExpanded=false}) {
            DropdownMenuItem(
                text={Text(AppLanguageSupport.status(context,
                    "Igual que l'aplicació","Same as app","Igual que la aplicación"))},
                onClick={
                    AppLanguageSupport.setContentLanguage(context,"interface")
                    contentLanguage="interface"
                    contentLanguageExpanded=false
                })
            contentOptions.forEach { lang ->
                val code=lang.code
                DropdownMenuItem(text={Text(lang.name)},onClick={
                    AppLanguageSupport.setContentLanguage(context,code)
                    contentLanguage=code
                    contentLanguageExpanded=false
                })
            }
        }
    }
    Text(AppLanguageSupport.status(context,
        "Quan canvies de país, se selecciona l’idioma amb més parlants estimats. Pots canviar-lo aquí. Només afecta el material nou.",
        "Changing country selects the language with the most estimated speakers. You can override it here. Only new materials are affected.",
        "Al cambiar de país se selecciona el idioma con más hablantes estimados. Puedes cambiarlo aquí. Solo afecta al material nuevo."),
        style=MaterialTheme.typography.bodySmall)
    var reviewAfterIndex by remember {
        mutableStateOf(GenerationSelectionStore.reviewSelectionAfterIndex(context))
    }
    Row(verticalAlignment=Alignment.CenterVertically) {
        Checkbox(checked=reviewAfterIndex,onCheckedChange={ checked ->
            GenerationSelectionStore.setReviewSelectionAfterIndex(context,checked)
            reviewAfterIndex=checked
        })
        Text(AppLanguageSupport.status(context,
            "Pausa la generació després de cada índex per seleccionar unitats i sessions",
            "Pause after each new index to select units and sessions",
            "Pausar después de cada índice para seleccionar unidades y sesiones"),
            style=MaterialTheme.typography.bodyMedium)
    }
    Text(AppLanguageSupport.status(context,
        "Per defecte, el mode automàtic continua amb totes les sessions. Si marques aquesta opció, esperarà que confirmis les caselles després de generar un índex nou.",
        "By default automatic generation continues with every session. Enable this to confirm checkboxes after each new index.",
        "Por defecto el modo automático continúa con todas las sesiones. Actívalo para confirmar la selección después de cada índice."),
        style=MaterialTheme.typography.bodySmall)
    // Voice packs are optional offline assets. Selecting a pack here starts its
    // installation immediately, independently of automatic course generation.
    // Previously installed and verified ONNX files are reused on future runs.
    Text(AppLanguageSupport.status(context,
        "Paquets de veu locals (català, castellà i anglès)",
        "Offline voice packs (Catalan, Spanish and English)",
        "Paquetes de voz locales (catalán, castellano e inglés)"),
        style=MaterialTheme.typography.titleSmall)
    Text(AppLanguageSupport.status(context,
        "Selecciona un paquet per descarregar-lo ara. Quedarà instal·lat al dispositiu i LECTAV no el tornarà a descarregar quan generi àudio o podcasts.",
        "Select a pack to download it now. It stays installed on this device and will be reused when generating audio or podcasts.",
        "Selecciona un paquete para descargarlo ahora. Quedará instalado en el dispositivo y se reutilizará para generar audio o pódcasts."),
        style=MaterialTheme.typography.bodySmall)
    Box(modifier=Modifier.fillMaxWidth()) {
        OutlinedButton(
            modifier=Modifier.fillMaxWidth(),
            enabled=voiceDownloadingId.isBlank(),
            onClick={voicePackExpanded=true}
        ) {
            Text(if(voiceDownloadingId.isNotBlank())
                AppLanguageSupport.status(context,
                    "Descarregant el paquet de veu…",
                    "Downloading voice pack…",
                    "Descargando paquete de voz…")
                else AppLanguageSupport.status(context,
                    "Selecciona el paquet de veu",
                    "Choose a voice pack",
                    "Selecciona el paquete de voz"))
        }
        DropdownMenu(
            expanded=voicePackExpanded,
            onDismissRequest={voicePackExpanded=false}
        ) {
            EmbeddedSpeech.catalog.forEach { pack ->
                DropdownMenuItem(
                    text={
                        Text(pack.label + if(pack.id in installedVoiceIds)
                            AppLanguageSupport.status(context,
                                " · Instal·lat", " · Installed", " · Instalado")
                            else "")
                    },
                    onClick={
                        voicePackExpanded=false
                        if(pack.id in installedVoiceIds) {
                            if(pack.id.substringBefore('-')==
                                AppLanguageSupport.languageCode(context)) {
                                EmbeddedSpeech.setPreferredVoiceId(context,pack.id)
                            }
                            voiceDownloadMessage=AppLanguageSupport.status(context,
                                "Aquest paquet de veu ja està instal·lat i es reutilitzarà.",
                                "This voice pack is already installed and will be reused.",
                                "Este paquete de voz ya está instalado y se reutilizará.")
                        } else {
                            voiceDownloadingId=pack.id
                            voiceDownloadMessage=""
                            // Keep the transfer running while the user
                            // navigates between screens in the same process.
                            AutomaticRunControl.scope.launch {
                                try {
                                    EmbeddedSpeech.install(context.applicationContext,pack.id)
                                    if(pack.id.substringBefore('-')==
                                        AppLanguageSupport.languageCode(context)) {
                                        EmbeddedSpeech.setPreferredVoiceId(context,pack.id)
                                    }
                                    voiceInstalledRevision++
                                    voiceDownloadMessage=AppLanguageSupport.status(context,
                                        "Paquet instal·lat correctament: ",
                                        "Voice pack installed successfully: ",
                                        "Paquete instalado correctamente: ")+pack.label
                                } catch(e:kotlinx.coroutines.CancellationException) {
                                    throw e
                                } catch(e:Exception) {
                                    voiceDownloadMessage=AppLanguageSupport.status(context,
                                        "No s'ha pogut descarregar el paquet de veu: ",
                                        "Could not download the voice pack: ",
                                        "No se pudo descargar el paquete de voz: ")+
                                        (e.localizedMessage ?: e.javaClass.simpleName)
                                } finally {
                                    voiceDownloadingId=""
                                }
                            }
                        }
                    }
                )
            }
        }
    }
    if(voiceDownloadingId.isNotBlank()) {
        // Keep the single global course-progress bar. Voice downloads use a
        // text status, not another potentially confusing full-width bar.
        Text(EmbeddedSpeech.catalog.firstOrNull {
            it.id==voiceDownloadingId
        }?.label.orEmpty(),style=MaterialTheme.typography.bodySmall)
    }
    if(voiceDownloadMessage.isNotBlank()) {
        Text(voiceDownloadMessage,
            color=if(voiceDownloadMessage.startsWith("No ") ||
                voiceDownloadMessage.startsWith("Could not"))
                MaterialTheme.colorScheme.error
            else MaterialTheme.colorScheme.onSurfaceVariant,
            style=MaterialTheme.typography.bodySmall)
    }
    HorizontalDivider()
    OutlinedButton(onClick = onChatGPT, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.settings_chatgpt_account))
    }
    HorizontalDivider()
    Text(stringResource(R.string.automatic_generation_settings),style=MaterialTheme.typography.titleMedium)
    Text(stringResource(R.string.automatic_storage_info))
    Text(stringResource(R.string.settings_folder_heading),style=MaterialTheme.typography.titleSmall)
    val selectedExportFolder=AutomaticExportFolder.selectedTree(context)
    Text(
        selectedExportFolder?.let {
            stringResource(R.string.settings_folder_selected,it.lastPathSegment.orEmpty())
        } ?: stringResource(R.string.settings_folder_private),
        style=MaterialTheme.typography.bodySmall
    )
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick={autoFolderPicker.launch(null)}) {
            Text(stringResource(R.string.settings_folder_select))
        }
        if(selectedExportFolder!=null) {
            OutlinedButton(onClick={
                AutomaticExportFolder.clear(context)
                exportFolderRevision++
            }) { Text(stringResource(R.string.settings_folder_default)) }
        }
    }
    if(exportFolderRevision==-1)Text("")
    if(exportFolderError.isNotBlank())Text(exportFolderError,
        color=MaterialTheme.colorScheme.error)

    Text(stringResource(R.string.auto_material_types_heading),
        style=MaterialTheme.typography.titleSmall)
    Text(stringResource(R.string.auto_material_types_description),
        style=MaterialTheme.typography.bodySmall)
    var selectedMaterialRevision by remember { mutableIntStateOf(0) }
    if(selectedMaterialRevision == -1) Text("")
    listOf(
        "lesson" to R.string.auto_type_theory,
        "exercise" to R.string.auto_type_exercises,
        "solutions" to R.string.auto_type_solutions,
        "transcript" to R.string.auto_type_transcript,
        "audio" to R.string.auto_type_audio,
        "video" to R.string.auto_type_avatar,
        "podcast" to R.string.auto_type_podcast
    ).chunked(2).forEach { pair ->
        Row(modifier=Modifier.fillMaxWidth(),
            horizontalArrangement=Arrangement.spacedBy(8.dp)) {
            pair.forEach { (kind,label) ->
                Row(
                    modifier=Modifier.weight(1f),
                    verticalAlignment=Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked=AutoGenerationConfig.automaticTypeEnabled(context,kind),
                        onCheckedChange={ checked ->
                            AutoGenerationConfig.setAutomaticTypeEnabled(context,kind,checked)
                            selectedMaterialRevision++
                        }
                    )
                    Text(stringResource(label),style=MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
    Text(stringResource(R.string.auto_podcast_unavailable),
        style=MaterialTheme.typography.bodySmall)

    Text(stringResource(R.string.settings_model_explanation))
    if(modelError.isNotBlank()) Text(modelError,color=MaterialTheme.colorScheme.error)
    Text(stringResource(R.string.settings_saved_model_changes,revision),
        style=MaterialTheme.typography.bodySmall)
    listOf("global" to "video", "lesson" to "audio",
        "exercise" to "podcast", "solutions" to "transcript").forEach { (left, right) ->
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top) {
            listOf(left, right).forEach { kind ->
                key(kind) {
                    Column(modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        if (kind == "global") {
                            ModelChoice(stringResource(R.string.global_chatgpt_model), models,
                                AutoGenerationConfig.globalModel(context).ifBlank {
                                    AutoGenerationConfig.strongestAvailableModel(models)?.slug.orEmpty()
                                }, enabled = models.isNotEmpty(),
                                onSelect = { AutoGenerationConfig.setGlobalModel(context, it); revision++ })
                        } else {
                            ModelChoice(stringResource(when(kind) {
                                "lesson" -> R.string.auto_type_theory
                                "exercise" -> R.string.auto_type_exercises
                                "solutions" -> R.string.auto_type_solutions
                                "transcript" -> R.string.auto_type_transcript
                                "audio" -> R.string.auto_type_audio
                                "video" -> R.string.auto_type_avatar
                                "podcast" -> R.string.auto_type_podcast
                                else -> R.string.global_chatgpt_model
                            }), models,
                                AutoGenerationConfig.kindModel(context, kind),
                                enabled = models.isNotEmpty(), allowInherit = true,
                                onSelect = { AutoGenerationConfig.setKindModel(context, kind, it); revision++ })
                        }
                    }
                }
            }
        }
    }
    Text(stringResource(R.string.settings_max_block,savedRequestLimit),
        style = MaterialTheme.typography.titleSmall)
    OutlinedTextField(
        value = requestLimitInput,
        onValueChange = { input ->
            if (input.length <= 3 && input.all { it in '0'..'9' }) requestLimitInput = input
        },
        label = { Text(stringResource(R.string.settings_max_requests)) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        isError = !validRequestLimit,
        supportingText = { Text(stringResource(R.string.settings_limit_range)) },
        modifier = Modifier.fillMaxWidth()
    )
    listOf(listOf(20, 40, 50, 100), listOf(150, 200, 300, 500)).forEach { limits ->
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            limits.forEach { limit ->
                OutlinedButton(onClick = { requestLimitInput = limit.toString() },
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp)) {
                    Text(limit.toString())
                }
            }
        }
    }
    Button(onClick = {
        requestedLimit?.takeIf { it in 1..500 }?.let { limit ->
            AutoGenerationConfig.setMaxRequests(context, limit)
            savedRequestLimit = limit
            requestLimitInput = limit.toString()
        }
    }, enabled = validRequestLimit && requestedLimit != savedRequestLimit,
        modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.settings_save_limit)) }
    Text(stringResource(R.string.settings_limit_disclaimer),
        style=MaterialTheme.typography.bodySmall)
    HorizontalDivider()
    Text(stringResource(R.string.saved_education), style = MaterialTheme.typography.titleMedium)
    Text("${stringResource(R.string.settings_country)}: "+
        WorldTerritoryCatalogue.countryLabel(context,settings.countryCode))
    Text("${stringResource(R.string.settings_territory)}: "+
        WorldTerritoryCatalogue.areaLabel(context,
            settings.countryCode,settings.regionCode))
    Text(AppLanguageSupport.status(context,
        "La normativa i els itineraris corresponen al país i regió seleccionats.",
        "The applicable curriculum is determined by the selected country and region.",
        "La normativa depende del país y región seleccionados."),
        style=MaterialTheme.typography.bodySmall)
    val p=TerritoryCurriculumPolicy.allowedPathways(context,
        settings.countryCode,settings.regionCode).firstOrNull {
            it.id==settings.pathway
        }?.name ?: stringResource(R.string.please_select)
    val selectionProgrammes=RegionalCurriculumCatalogue.programmes(context,
        settings.countryCode,settings.regionCode,settings.pathway)
    val c=selectionProgrammes.firstOrNull { it.id==settings.course }?.name
        ?:coursesFor(settings.pathway).firstOrNull { it.id==settings.course }
            ?.let { stringResource(it.label) }
        ?: stringResource(R.string.please_select)
    val s=selectionProgrammes.firstOrNull { it.id==settings.course }
        ?.subjects?.firstOrNull { it.id==settings.subject }?.name
        ?:catalogueSubjectsFor(settings.course).firstOrNull {
            it.id==settings.subject
        }?.displayName(context)
        ?:stringResource(R.string.please_select)
    Text("${stringResource(R.string.select_pathway)}: $p")
    Text("${stringResource(R.string.select_course)}: $c")
    Text("${stringResource(R.string.select_subject)}: $s")
    OutlinedButton(
        onClick = onClear, enabled = settings.pathway.isNotEmpty(),
        modifier = Modifier.fillMaxWidth()
    ) { Text(stringResource(R.string.clear_selection)) }
    OutlinedButton(onClick = onCalibration, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.calibrate_subtitles))
    }
    HorizontalDivider()
    OutlinedButton(onClick = onBackup, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.settings_backup_button))
    }
    Text(
        stringResource(R.string.settings_backup_help),
        style = MaterialTheme.typography.bodySmall
    )
    Text(stringResource(R.string.settings_local_only), style = MaterialTheme.typography.bodySmall)
    HorizontalDivider()
    Text(AppLanguageSupport.status(context,
        "Reinicia opcions i continguts de LECTAV",
        "Reset LECTAV settings and content",
        "Reiniciar opciones y contenidos de LECTAV"),
        style=MaterialTheme.typography.titleMedium)
    Text(AppLanguageSupport.status(context,
        "Els tres reinicis només afecten dades internes de l'aplicació. Mai esborren PDF, àudios, vídeos ni configuracions de Download/Lectav. Es podran tornar a importar.",
        "All three resets affect only internal app data. PDFs, audio, video and backups in Download/Lectav are never deleted and can be re-imported.",
        "Los tres reinicios solo afectan a datos internos. Nunca borran PDF, audios, vídeos ni copias de Download/Lectav."),
        style=MaterialTheme.typography.bodySmall)
    val canReset=!resetBusy && !AutomaticRunControl.running &&
        !AutomaticRunControl.planning
    OutlinedButton(
        modifier=Modifier.fillMaxWidth(),enabled=canReset,
        onClick={resetRequest=AppResetMode.OPTIONS_ONLY}) {
        Text(AppLanguageSupport.status(context,
            "Reinicia només la configuració",
            "Reset settings only",
            "Reiniciar solo la configuración"))
    }
    OutlinedButton(
        modifier=Modifier.fillMaxWidth(),enabled=canReset,
        onClick={resetRequest=AppResetMode.CONTENT_ONLY}) {
        Text(AppLanguageSupport.status(context,
            "Esborra només el contingut visible",
            "Clear visible content only",
            "Borrar solo el contenido visible"))
    }
    OutlinedButton(
        modifier=Modifier.fillMaxWidth(),enabled=canReset,
        onClick={resetRequest=AppResetMode.EVERYTHING}) {
        Text(AppLanguageSupport.status(context,
            "Reinicia opcions i esborra contingut de l'app",
            "Reset settings and clear in-app content",
            "Reiniciar opciones y borrar contenido de la app"))
    }
    if(resetBusy)CircularProgressIndicator()
    if(resetMessage.isNotBlank())Text(resetMessage,
        style=MaterialTheme.typography.bodySmall)
    resetRequest?.let { mode ->
        val heading=when(mode) {
            AppResetMode.OPTIONS_ONLY->AppLanguageSupport.status(context,
                "Reiniciar només opcions?",
                "Reset settings only?",
                "¿Reiniciar solo las opciones?")
            AppResetMode.CONTENT_ONLY->AppLanguageSupport.status(context,
                "Buidar els continguts visibles?",
                "Clear visible content?",
                "¿Borrar contenidos visibles?")
            AppResetMode.EVERYTHING->AppLanguageSupport.status(context,
                "Reiniciar opcions i continguts interns?",
                "Reset all in-app settings and content?",
                "¿Reiniciar opciones y contenido interno?")
        }
        val explanation=when(mode) {
            AppResetMode.OPTIONS_ONLY->AppLanguageSupport.status(context,
                "Es reiniciaran idiomes, models, opcions de generació, territori actiu i preferències. Els cursos desats i materials de l'app es conservaran.",
                "Languages, models, generation choices and active region return to defaults. Saved courses and visible materials stay.",
                "Idiomas, modelos, generación y región vuelven a valores iniciales. Se conservan cursos y materiales.")
            AppResetMode.CONTENT_ONLY->AppLanguageSupport.status(context,
                "S'esborraran els registres de materials, programacions, qüestionaris resolts i esborranys visibles. Es mantindran les opcions i la llista de cursos desats.",
                "Material entries, lesson plans, quiz answers and drafts will disappear from the app. Settings and saved course list remain.",
                "Se borrarán registros de materiales, programaciones, respuestas y borradores. Se mantienen opciones y cursos.")
            AppResetMode.EVERYTHING->AppLanguageSupport.status(context,
                "S'esborraran opcions, seleccions, cursos desats, materials visibles, programacions, respostes i esborranys. No es tancarà la sessió ChatGPT.",
                "Settings, selections, saved courses, visible materials, lesson plans and drafts are cleared. ChatGPT stays signed in.",
                "Se borrarán opciones, cursos, materiales visibles, programaciones y borradores. La sesión ChatGPT permanece.")
        }
        AlertDialog(
            onDismissRequest={resetRequest=null},
            title={Text(heading)},
            text={Text(explanation+"\n\n"+AppLanguageSupport.status(context,
                "Tots els fitxers de Download/Lectav es conserven.",
                "All Download/Lectav files are preserved.",
                "Se conservan todos los archivos de Download/Lectav."))},
            confirmButton={
                Button(
                    onClick={
                        resetRequest=null
                        resetBusy=true
                        resetScope.launch {
                            try {
                                AppDataReset.apply(context.applicationContext,mode)
                                onResetFinished(mode)
                            } catch(e:kotlinx.coroutines.CancellationException) {
                                throw e
                            } catch(e:Exception) {
                                resetMessage=e.localizedMessage.orEmpty()
                            } finally {resetBusy=false}
                        }
                    }
                ) {Text(AppLanguageSupport.status(context,
                    "Confirma el reinici","Confirm reset","Confirmar reinicio"))}
            },
            dismissButton={
                TextButton(onClick={resetRequest=null}) {
                    Text(AppLanguageSupport.status(context,
                        "Cancel·la","Cancel","Cancelar"))
                }
            }
        )
    }
}

@Composable
private fun AboutScreen() {
    Text(stringResource(R.string.about_title), style = MaterialTheme.typography.titleLarge)
    Text(stringResource(R.string.about_body))
    Text(stringResource(R.string.author))
    Text("https://blasllavero.com")
    Text(stringResource(R.string.open_source_statement))
}

@Composable
private fun HelpScreen() {
    Text(stringResource(R.string.help_title), style = MaterialTheme.typography.titleLarge)
    Text(stringResource(R.string.help_body))
    Text(stringResource(R.string.help_demo))
    HorizontalDivider()
    Text("On trobar els documents generats",
        style=MaterialTheme.typography.titleMedium)
    Text("Els meus cursos → selecciona el curs → Temari → " +
        "Mostra l'índex de sessions → selecciona la sessió → obre el material.")
    Text("Els documents exportats a Download/Lectav es desen a la memòria " +
        "pública del dispositiu, fora de la carpeta privada de l'app. " +
        "Per això es conserven quan desinstal·les LECTAV, sempre que no " +
        "esborris manualment Download/Lectav ni formategis el dispositiu. " +
        "En canvi, els esborranys encara no exportats i les preferències " +
        "internes d'Android poden desaparèixer en desinstal·lar.", 
        style=MaterialTheme.typography.bodySmall)
    Text("Per recuperar els cursos després d'una reinstal·lació: " +
        "Els meus cursos → Importa tots els cursos d'una carpeta → " +
        "selecciona Download/Lectav. Es reconstruiran les unitats, " +
        "les sessions i els materials compatibles sense esborrar els originals.",
        style=MaterialTheme.typography.bodySmall)
    Text("Si has configurat una carpeta personalitzada, comprova que sigui " +
        "pública i no estigui dins Android/data o una carpeta privada d'una app. " +
        "Per a més seguretat, fes una còpia dels materials importants en un altre suport.",
        style=MaterialTheme.typography.bodySmall)
    Text("En mode manual, primer genera l'àudio WAV d'una sessió, " +
        "després pots generar el vídeo MP4 de l'avatar. " +
        "Per al podcast necessites dues veus locals diferents.",
        style=MaterialTheme.typography.bodySmall)
}

@Composable
private fun CalibrationScreen(
    subtitleHeight: Float,
    onSubtitleHeight: (Float) -> Unit,
    onFinish: () -> Unit
) {
    Text(stringResource(R.string.calibration_title), style = MaterialTheme.typography.titleLarge)
    Text(stringResource(R.string.calibration_instructions))
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp))
    ) {
        Text(
            stringResource(R.string.avatar_preview),
            modifier = Modifier.align(Alignment.Center),
            textAlign = TextAlign.Center
        )
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 12.dp)
                .padding(bottom = (12f + subtitleHeight * 140f).dp),
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.inverseSurface
        ) {
            Text(
                stringResource(R.string.subtitle_preview),
                modifier = Modifier.padding(10.dp),
                color = MaterialTheme.colorScheme.inverseOnSurface,
                textAlign = TextAlign.Center
            )
        }
    }
    Slider(
        value = subtitleHeight,
        onValueChange = onSubtitleHeight,
        onValueChangeFinished = onFinish,
        valueRange = 0f..1f
    )
    Text(stringResource(R.string.calibration_saved), style = MaterialTheme.typography.bodySmall)
}
