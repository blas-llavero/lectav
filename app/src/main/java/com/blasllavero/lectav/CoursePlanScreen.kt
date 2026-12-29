/*
 * LECTAV — indexed three-term, teacher-editable lessons and learner progress.
 * Copyright (C) 2026 Blas Llavero. SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

@Composable
internal fun CoursePlanScreen(
    course: SavedCourse,
    plan: CoursePlan?,
    files: List<LocalMaterial>,
    onRename: (String, String) -> Unit,
    onRenameSession: (String, Int, String) -> Unit,
    onDone: (String, Int, Boolean) -> Unit,
    onGenerateMaterial: (String, String, String) -> Unit,
    onOpenMaterial: (String) -> Unit,
    onStudyMaterial: (String) -> Unit,
    onLinkMaterial: (String, String) -> Unit,
    onImportVideo: (String, String, String) -> Unit,
    onImportAudio: (String, String, String, String) -> Unit,
    onGenerateSpeech: (String, String, String, String) -> Unit,
    onGenerateAvatar: suspend (String, String) -> Unit,
    onCurriculum: () -> Unit,
    onAiProgramme: () -> Unit,
    onGenerateBatch: () -> Unit
) {
    val context = LocalContext.current
    val automaticMode=AutoGenerationConfig.homeMode(context)=="automatic"
    val selectionRevision=GenerationSelectionStore.revision
    val canChangeSelection=course.role=="teacher" &&
        !AutomaticRunControl.running && !AutomaticRunControl.planning
    val scope = rememberCoroutineScope()
    var generatingAvatarKey by remember { mutableStateOf("") }
    var avatarError by remember { mutableStateOf("") }
    var openFolderLabel by remember { mutableStateOf("") }
    var folderFiles by remember { mutableStateOf(emptyList<LocalMaterial>()) }
    var folderRelative by remember { mutableStateOf(emptyList<String>()) }
    var folderError by remember { mutableStateOf("") }

    var pendingVideoKey by remember { mutableStateOf("") }
    var pendingVideoName by remember { mutableStateOf("") }
    var pendingAudioKey by remember { mutableStateOf("") }
    var pendingAudioName by remember { mutableStateOf("") }
    var pendingAudioType by remember { mutableStateOf("podcast") }
    var importError by remember { mutableStateOf("") }
    var autoModels by remember { mutableStateOf(emptyList<ChatGPTModel>()) }
    var modelVersion by remember { mutableIntStateOf(0) }
    LaunchedEffect(ChatGPTAuth.state.value.inferenceAllowed) {
        if(ChatGPTAuth.state.value.inferenceAllowed) {
            runCatching { ChatGPTInference.availableModels() }
                .onSuccess { autoModels=it }
        }
    }
    val videoPicker=rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if(uri!=null && pendingVideoKey.isNotBlank()) {
            val result=runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
                val kind=context.contentResolver.getType(uri).orEmpty()
                require(kind=="video/mp4" ||
                    uri.toString().lowercase().endsWith(".mp4")) {
                    "Selecciona un vídeo en format MP4."
                }
                onImportVideo(uri.toString(), pendingVideoName, pendingVideoKey)
            }
            importError=result.exceptionOrNull()?.localizedMessage.orEmpty()
        }
        pendingVideoKey=""
        pendingVideoName=""
    }
    val audioPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null && pendingAudioKey.isNotBlank()) {
            val result = runCatching {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                val mime = context.contentResolver.getType(uri).orEmpty()
                require(mime in setOf("audio/mpeg","audio/mp3","audio/wav","audio/x-wav")) {
                    "Selecciona un fitxer d’àudio MP3 o WAV."
                }
                onImportAudio(uri.toString(), pendingAudioName, pendingAudioKey, pendingAudioType)
            }
            importError = result.exceptionOrNull()?.localizedMessage.orEmpty()
        }
        pendingAudioKey = ""
        pendingAudioName = ""
    }
    if(openFolderLabel.isNotBlank()) {
        AlertDialog(
            onDismissRequest={openFolderLabel=""},
            title={Text(openFolderLabel)},
            text={
                Column(
                    modifier=Modifier.heightIn(max=450.dp).verticalScroll(rememberScrollState()),
                    verticalArrangement=Arrangement.spacedBy(6.dp)) {
                    Text("Carpeta: "+AutomaticExportFolder.displayFolder(
                        context,folderRelative),style=MaterialTheme.typography.bodySmall)
                    if(folderError.isNotBlank()) Text(folderError,
                        color=MaterialTheme.colorScheme.error)
                    if(folderFiles.isEmpty()) Text("Encara no hi ha materials desats.")
                    folderFiles.forEach { material ->
                        TextButton(onClick={
                            openFolderLabel=""
                            onOpenMaterial(material.id)
                        }) { Text("Obre · "+material.name) }
                    }
                    TextButton(onClick={
                        if(!AutomaticExportFolder.openExportFolder(context,folderRelative))
                            folderError="La carpeta interna no es pot obrir amb " +
                                "l'explorador d'Android. Obre els fitxers de la llista " +
                                "anterior o selecciona una carpeta pública a Configuració."
                    }) { Text("Obre carpeta a Android") }
                }
            },
            confirmButton={TextButton(onClick={openFolderLabel=""}) {
                Text("Tanca")
            }}
        )
    }
    val currentModelVersion = modelVersion
    if(currentModelVersion == -1) Text("Model anterior")
    Text("Programació didàctica · Índex de sessions",
        style = MaterialTheme.typography.titleLarge)
    if(!automaticMode) Text(
        "Per a cada sessió pots crear teoria, exercicis, solucions i " +
        "àudio, i després un avatar MP4 a partir del WAV.",
        style = MaterialTheme.typography.bodySmall
    )
    if(automaticMode) Text(
        "Mode automàtic: LECTAV genera i desa els materials seleccionats a Configuració " +
            "sense haver de triar el model ni prémer Genera a cada sessió.",
        style=MaterialTheme.typography.bodySmall
    )
    if(importError.isNotBlank()) Text(
        importError, color=MaterialTheme.colorScheme.error
    )
    if(avatarError.isNotBlank()) Text(
        avatarError, color=MaterialTheme.colorScheme.error
    )
    if (course.role == "teacher" && !automaticMode) {
        Button(onClick = onAiProgramme, modifier = Modifier.fillMaxWidth()) {
            Text("Genera una programació per períodes amb ChatGPT")
        }
    }
    OutlinedButton(onClick = onCurriculum, modifier = Modifier.fillMaxWidth()) {
        Text("Consulta el currículum oficial de la matèria")
    }
    if (plan == null || plan.topics.isEmpty()) {
        Text(
            if (course.role == "teacher")
                "Encara no hi ha cap programació. Selecciona un període i " +
                "demana a ChatGPT que proposi les unitats i les sessions, " +
                "sense continguts precarregats."
            else "Aquest curs encara no té cap programació desada en " +
                "aquest dispositiu.",
            style = MaterialTheme.typography.bodyMedium
        )
        return
    }
    if(course.role=="teacher") {
        val key=courseKey(course)
        val selectedCount=remember(plan,selectionRevision) {
            GenerationSelectionStore.selectedCount(context,key,plan)
        }
        Text(AppLanguageSupport.status(context,
            "Selecció de continguts: ","Content selection: ","Selección de contenidos: ")+
            selectedCount+" / "+plan.topics.sumOf { it.sessions }+
            AppLanguageSupport.status(context,
                " sessions marcades"," selected sessions"," sesiones seleccionadas"),
            style=MaterialTheme.typography.titleSmall)
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                enabled=canChangeSelection,
                onClick={GenerationSelectionStore.setAll(context,key,plan,true)}
            ) { Text(AppLanguageSupport.status(context,
                "Marca-ho tot","Select all","Seleccionar todo")) }
            OutlinedButton(
                enabled=canChangeSelection,
                onClick={GenerationSelectionStore.setAll(context,key,plan,false)}
            ) { Text(AppLanguageSupport.status(context,
                "Desmarca-ho tot","Clear all","Deseleccionar todo")) }
        }
        if(!automaticMode) {
            Button(
                enabled=canChangeSelection && selectedCount>0,
                onClick=onGenerateBatch,
                modifier=Modifier.fillMaxWidth()
            ) {
                Text(AppLanguageSupport.status(context,
                    "Genera els materials de les sessions marcades",
                    "Generate selected sessions' materials",
                    "Generar los materiales de las sesiones seleccionadas"))
            }
            Text(AppLanguageSupport.status(context,
                "Pots marcar una sola sessió, una unitat completa o tot el curs. Es generaran només els materials pendents de la selecció, amb les dependències necessàries.",
                "Select one session, an entire unit or all sessions. Only pending selected materials and their dependencies will be generated.",
                "Selecciona una sesión, una unidad o todas. Solo se generarán materiales pendientes y sus dependencias."),
                style=MaterialTheme.typography.bodySmall)
        } else {
            Text(AppLanguageSupport.status(context,
                "La cua automàtica respecta aquestes caselles. Per modificar-les durant una generació, atura-la i torna a iniciar-la.",
                "The automatic queue respects these checkboxes. Stop a running queue before changing selection.",
                "La cola automática respeta estas casillas. Detén la generación para cambiar la selección."),
                style=MaterialTheme.typography.bodySmall)
        }
    }
    val total = plan.topics.sumOf { it.sessions }
    val done = plan.topics.sumOf { it.completedSessions.size }
    Text("Progrés: $done de $total sessions", style = MaterialTheme.typography.titleMedium)
    LinearProgressIndicator(
        progress = { if (total == 0) 0f else done.toFloat() / total },
        modifier = Modifier.fillMaxWidth()
    )

    val timing=Timing.resolve(context,course)
    Text(timing.summary())
    for (term in 1..maxOf(timing.count,plan.topics.maxOfOrNull { it.trimester } ?:1)) {
        val units = plan.topics.filter { it.trimester == term }
        val title = if(term<=timing.count)timing.label(term) else "Període desat $term"
        HorizontalDivider()
        Text(title, style = MaterialTheme.typography.titleMedium)
        if (units.isEmpty()) {
            Text("Encara no s'han generat unitats per a aquest període.",
                style = MaterialTheme.typography.bodySmall)
        }
        units.forEachIndexed { unitIndex, unit ->
            val trimesterSessionOffset = units.take(unitIndex).sumOf { it.sessions }
            var titleEdit by remember(unit.id,unit.title) { mutableStateOf(unit.title) }
            var expanded by remember(unit.id) { mutableStateOf(false) }
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
                        if(course.role=="teacher") {
                            val count=remember(selectionRevision,unit.id,unit.sessions) {
                                GenerationSelectionStore.selectedCount(
                                    context,courseKey(course),unit)
                            }
                            Checkbox(
                                enabled=canChangeSelection,
                                checked=count==unit.sessions,
                                onCheckedChange={ checked ->
                                    GenerationSelectionStore.setUnit(
                                        context,courseKey(course),unit,checked)
                                }
                            )
                        }
                        Column {
                            Text("UD${plan.topics.indexOfFirst { it.id==unit.id }+1} · ${unit.title}",
                                style=MaterialTheme.typography.titleSmall)
                            if(course.role=="teacher") {
                                val count=GenerationSelectionStore.selectedCount(
                                    context,courseKey(course),unit)
                                Text("$count / ${unit.sessions} "+
                                    AppLanguageSupport.status(context,
                                        "sessions seleccionades",
                                        "selected sessions",
                                        "sesiones seleccionadas"),
                                    style=MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                    TextButton(onClick={
                        val globalIndex=plan.topics.indexOfFirst { it.id==unit.id }
                        val relative=AutomaticExportFolder.relativePath(
                            context,course,unit,globalIndex,1).dropLast(1)
                        folderRelative=relative
                        folderFiles=files.filter { file ->
                            file.sessionKey.startsWith("$term|${unit.id}|")
                        }
                        folderError=""
                        openFolderLabel="Carpeta UD${globalIndex+1}"
                    }) { Text("Obre carpeta de la unitat") }
                    if (course.role == "teacher") {
                        OutlinedTextField(
                            value = titleEdit,
                            onValueChange = { titleEdit = it.take(150) },
                            label = { Text("Nom de la unitat") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        if (titleEdit.trim() != unit.title) {
                            OutlinedButton(
                                enabled = titleEdit.trim().length >= 3,
                                onClick = { onRename(unit.id, titleEdit) }
                            ) { Text("Actualitza el nom de la unitat") }
                        }
                    }
                    Text("${unit.completedSessions.size} de ${unit.sessions} sessions completades")
                    OutlinedButton(onClick = { expanded = !expanded }) {
                        Text(if (expanded) "Amaga l'índex de sessions"
                            else "Mostra l'índex de sessions")
                    }
                    if (expanded) {
                        (1..unit.sessions).forEach { number ->
                            val lesson = unit.sessionTitle(number)
                            var editing by remember(unit.id,number) { mutableStateOf(false) }
                            var edited by remember(unit.id,number,lesson) {
                                mutableStateOf(lesson)
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Row(verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
                                    if(course.role=="teacher") {
                                        Checkbox(
                                            enabled=canChangeSelection,
                                            checked=GenerationSelectionStore.isSelected(
                                                context,courseKey(course),unit.id,number),
                                            onCheckedChange={ selected ->
                                                GenerationSelectionStore.setSession(
                                                    context,courseKey(course),unit.id,number,
                                                    selected)
                                            }
                                        )
                                    }
                                    Text("Sessió ${trimesterSessionOffset + number} · $lesson",
                                        style=MaterialTheme.typography.bodyMedium)
                                }
                                val sessionNumber=trimesterSessionOffset + number
                                val sessionId="$term|${unit.id}|$number"
                                val sessionTopic="Sessió $sessionNumber - $lesson"
                                val unitNumber = plan.topics.indexOfFirst { it.id == unit.id } + 1
                                val fileStem = MaterialFileNames.sessionStem(unitNumber,sessionNumber,lesson)
                                val attached=files.filter {
                                    it.sessionKey == sessionId
                                }
                                attached.firstOrNull {
                                    it.type=="lesson" && it.name.endsWith(".pdf",true)
                                }?.let { theory ->
                                    OutlinedButton(
                                        onClick={onStudyMaterial(theory.id)},
                                        modifier=Modifier.fillMaxWidth()
                                    ) {
                                        Text(AppLanguageSupport.status(context,
                                            "Repassa la sessió amb un test interactiu",
                                            "Practice this session with an interactive quiz",
                                            "Repasa la sesión con un test interactivo"))
                                    }
                                }
                                TextButton(onClick={
                                    folderRelative=AutomaticExportFolder.relativePath(
                                        context,course,unit,unitNumber-1,number)
                                    folderFiles=attached
                                    folderError=""
                                    openFolderLabel="Carpeta UD$unitNumber · Sessió $sessionNumber"
                                }) { Text("Obre carpeta de la sessió") }
                                Text(
                                    "Materials: " + listOf(
                                        "Teoria ${attached.count { it.type=="lesson" }}",
                                        "Exercicis ${attached.count { it.type=="exercise" }}",
                                        "Solucions ${attached.count { it.type=="solutions" }}",
                                        "Àudio ${attached.count { it.type=="audio" }}",
                                        "Avatar ${attached.count { it.type=="video" }}",
                                        "Podcast ${attached.count { it.type=="podcast" }}",
                                        "Transcripció ${attached.count { it.type=="transcript" }}"
                                    ).joinToString(" · "),
                                    style=MaterialTheme.typography.bodySmall
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    if (course.role == "student") {
                                        Checkbox(
                                            checked = number in unit.completedSessions,
                                            onCheckedChange = { onDone(unit.id, number, it) }
                                        )
                                    }
                                    if (course.role == "teacher") {
                                        TextButton(onClick = { editing = !editing }) {
                                            Text(if (editing) "Tanca" else "Edita el tema")
                                        }
                                    }
                                }
                                // Each saved material is accessible directly
                                // from the originating session, independently
                                // of its filename or later lesson title edits.
                                listOf(
                                    "lesson" to "Teoria",
                                    "exercise" to "Exercicis",
                                    "solutions" to "Solucions",
                                    "audio" to "Àudio",
                                    "video" to "Avatar",
                                    "podcast" to "Podcast",
                                    "transcript" to "Transcripció"
                                ).forEach { (type, label) ->
                                    val matching=attached.filter { it.type==type }
                                    val latest=matching.lastOrNull()
                                    Row(
                                        modifier=Modifier.fillMaxWidth(),
                                        horizontalArrangement=Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(label, modifier=Modifier.weight(1f),
                                            style=MaterialTheme.typography.bodyMedium)
                                        if(latest!=null) {
                                            Button(onClick={onOpenMaterial(latest.id)}) {
                                                Text("Obre")
                                            }
                                            if(type in setOf("audio","podcast","video")) {
                                                OutlinedButton(onClick={
                                                    val intent=Intent(Intent.ACTION_VIEW).apply {
                                                        setDataAndType(Uri.parse(latest.uri),
                                                            materialMime(latest.type,latest.name))
                                                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                    }
                                                    try { context.startActivity(intent) }
                                                    catch (_:android.content.ActivityNotFoundException) {
                                                        avatarError="No hi ha cap reproductor compatible. " +
                                                            "Utilitza Obre per reproduir el fitxer."
                                                    }
                                                }) { Text("Reprodueix") }
                                            }
                                        }
                                        if(course.role=="teacher" && !automaticMode) {
                                            var expandedModel by remember(sessionId,type) {
                                                mutableStateOf(false)
                                            }
                                            val configured=AutoGenerationConfig.explicitOverride(
                                                context,courseKey(course),sessionId,type)
                                            val inherited=AutoGenerationConfig.resolvedModel(
                                                context,courseKey(course),sessionId,type)
                                            Box {
                                                OutlinedButton(
                                                    enabled=autoModels.isNotEmpty(),
                                                    onClick={expandedModel=true}
                                                ) { Text((if(configured.isBlank()) "IA" else configured.take(9))+" ▾") }
                                                DropdownMenu(
                                                    expanded=expandedModel,
                                                    onDismissRequest={expandedModel=false}
                                                ) {
                                                    DropdownMenuItem(
                                                        text={Text("Hereta el model global o del tipus")},
                                                        onClick={
                                                            AutoGenerationConfig.setOverride(
                                                                context,courseKey(course),sessionId,type,"")
                                                            modelVersion++
                                                            expandedModel=false
                                                        }
                                                    )
                                                    autoModels.forEach { entry ->
                                                        DropdownMenuItem(
                                                            text={Text(entry.name)},
                                                            onClick={
                                                                AutoGenerationConfig.setOverride(
                                                                    context,courseKey(course),sessionId,
                                                                    type,entry.slug)
                                                                modelVersion++
                                                                expandedModel=false
                                                            }
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                        if(!automaticMode && (type=="lesson" || type=="exercise" || type=="solutions" || type=="transcript")) {
                                            OutlinedButton(onClick={
                                                onGenerateMaterial(sessionId,sessionTopic,type)
                                            }) {
                                                Text(if(latest==null) "Genera" else "Nou")
                                            }
                                        } else if(!automaticMode && type in setOf("audio","podcast") && course.role=="teacher") {
                                            OutlinedButton(onClick={
                                                onGenerateSpeech(sessionId,fileStem,sessionTopic,type)
                                            }) {
                                                Text(if(latest==null) "Genera" else "Nou")
                                            }
                                        } else if(!automaticMode && type=="video" && course.role=="teacher") {
                                            val wavReady=attached.any {
                                                it.type=="audio" && it.name.endsWith(".wav",true)
                                            }
                                            OutlinedButton(
                                                enabled=generatingAvatarKey.isBlank() && wavReady,
                                                onClick={
                                                    generatingAvatarKey=sessionId
                                                    avatarError=""
                                                    scope.launch {
                                                        try {
                                                            onGenerateAvatar(sessionId,fileStem)
                                                        } catch(e: CancellationException) {
                                                            throw e
                                                        } catch(e: Exception) {
                                                            avatarError=e.localizedMessage
                                                                ?: "No s'ha pogut generar l'avatar MP4."
                                                        } finally {
                                                            generatingAvatarKey=""
                                                        }
                                                    }
                                                }
                                            ) {
                                                Text(if(generatingAvatarKey==sessionId)
                                                    "Generant MP4…" else
                                                    if(latest==null) "Genera" else "Nou")
                                            }
                                            if(!wavReady) Text(
                                                "Cal generar primer l'àudio WAV.",
                                                style=MaterialTheme.typography.bodySmall)
                                        } else if(latest==null && !automaticMode) {
                                            Text("Pendent",style=MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                    // Older versions remain accessible; no
                                    // automatically overwritten PDF/MP4 files.
                                    matching.forEach { file ->
                                        TextButton(onClick={onOpenMaterial(file.id)}) {
                                            Text(file.name)
                                        }
                                    }
                                }
                                if(course.role=="teacher") {
                                    val available=files.filter { it.sessionKey.isBlank() }
                                    if(available.isNotEmpty()) {
                                        var showAssign by remember(sessionId) {
                                            mutableStateOf(false)
                                        }
                                        Box(modifier=Modifier.fillMaxWidth()) {
                                            OutlinedButton(
                                                onClick={showAssign=true},
                                                modifier=Modifier.fillMaxWidth()
                                            ) { Text("Vincula un document anterior a aquesta sessió") }
                                            DropdownMenu(
                                                expanded=showAssign,
                                                onDismissRequest={showAssign=false}
                                            ) {
                                                available.take(40).forEach { previous ->
                                                    DropdownMenuItem(
                                                        text={Text(previous.name)},
                                                        onClick={
                                                            showAssign=false
                                                            onLinkMaterial(previous.id,sessionId)
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                                OutlinedButton(
                                    modifier=Modifier.fillMaxWidth(),
                                    onClick={
                                        pendingVideoKey=sessionId
                                        pendingVideoName=MaterialFileNames.forSessionStem(fileStem,"video")
                                        videoPicker.launch(arrayOf("video/mp4"))
                                    }
                                ) { Text("Importa un vídeo de l'avatar (MP4)") }
                                if(course.role == "teacher") {
                                    listOf("audio" to "àudio", "podcast" to "podcast").forEach { (type, label) ->
                                        OutlinedButton(
                                            modifier=Modifier.fillMaxWidth(),
                                            onClick={
                                                pendingAudioKey=sessionId
                                                pendingAudioType=type
                                                pendingAudioName=MaterialFileNames.forSessionStem(fileStem,type)
                                                audioPicker.launch(arrayOf("audio/*"))
                                            }
                                        ) { Text("Importa un $label (MP3/WAV)") }
                                    }
                                }

                                if (course.role == "teacher" && editing) {
                                    OutlinedTextField(
                                        value = edited,
                                        onValueChange = { edited = it.take(150) },
                                        label = { Text("Tema que s'impartirà") },
                                        modifier = Modifier.fillMaxWidth(),
                                        maxLines = 3
                                    )
                                    OutlinedButton(
                                        enabled = edited.trim().length >= 3,
                                        onClick = {
                                            onRenameSession(unit.id,number,edited)
                                            editing = false
                                        }
                                    ) { Text("Desa el tema de la sessió") }
                                }
                            }
                            if (number != unit.sessions) HorizontalDivider()
                        }
                    }
                }
            }
        }
    }
}
