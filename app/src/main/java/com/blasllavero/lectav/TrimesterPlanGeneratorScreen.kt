/*
 * LECTAV — on-demand, subject-specific trimester and per-session AI plan.
 * Copyright (C) 2026 Blas Llavero. SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.Job
import org.json.JSONObject

@Composable
internal fun TrimesterPlanGeneratorScreen(
    course: SavedCourse,
    courseTitle: String,
    subjectTitle: String,
    currentPlan: CoursePlan?,
    chatGPTStatus: ChatGPTAuthState,
    usageGuard: ChatGPTUsageGuard,
    onConnect: () -> Unit,
    onSave: (Int, List<TopicPlan>) -> Unit,
    onAutoSaveAndContinue: suspend (Int, List<TopicPlan>) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val timing=Timing.resolve(context,course)
    var trimester by rememberSaveable(course.id,timing) { mutableIntStateOf(1) }
    var sessionsWanted by rememberSaveable(course.id,timing,trimester) { mutableStateOf(timing.target(trimester).takeIf { it>0 }?.toString().orEmpty()) }
    var academicYear by rememberSaveable(course.id) { mutableStateOf(TerritoryCurriculumPolicy.academicYear(context,course.countryCode,course.regionCode) ?: java.time.LocalDate.now().year.toString()) }
    var models by remember { mutableStateOf(emptyList<ChatGPTModel>()) }
    var chosenModel by remember { mutableStateOf("") }
    var menuOpen by remember { mutableStateOf(false) }
    var modelBusy by remember { mutableStateOf(false) }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var saveDialog by remember { mutableStateOf(false) }
    var proposal by remember { mutableStateOf(emptyList<TopicPlan>()) }
    val usage by usageGuard.state.collectAsState()
    var official by remember(course.id) {
        mutableStateOf(CurriculumDocumentLoader.cached(context, course))
    }
    var sourceBusy by remember { mutableStateOf(false) }
    var sourceError by remember { mutableStateOf("") }

    // Download the known official curriculum document on demand. This is
    // local text extraction and does not consume any ChatGPT plan usage.
    LaunchedEffect(course.id) {
        if(official == null) {
            val url = CurriculumDocumentLoader.initialUrl(course)
            if(url.isNotBlank()) {
                sourceBusy = true
                val fetched = runCatching {
                    CurriculumDocumentLoader.initialize(context)
                    CurriculumDocumentLoader.retrieve(url)
                }
                fetched.onSuccess {
                    if(CurriculumDocumentLoader.save(context, course, it)) {
                        official = it
                    } else {
                        sourceError = "No s'ha pogut desar la font oficial."
                    }
                }.onFailure {
                    sourceError = "No s'ha pogut carregar el PDF oficial. " +
                        "La proposta sense font serà orientativa."
                }
                sourceBusy = false
            }
        }
    }
    val automaticMode = AutoGenerationConfig.homeMode(context)=="automatic"
    var automaticError by remember(course.id) { mutableStateOf("") }
    var automaticBusy by remember(course.id) { mutableStateOf(false) }
    // Entering this screen in automatic mode is sufficient to create and save
    // the missing index. The subsequent session queue is opened immediately.
    LaunchedEffect(automaticMode,course.id,models,chatGPTStatus.inferenceAllowed,
        chatGPTStatus.email,currentPlan?.topics,AutomaticRunControl.stoppedByUser) {
        if(!automaticMode || !chatGPTStatus.inferenceAllowed ||
            AutomaticRunControl.stoppedByUser ||
            models.isEmpty() || automaticBusy) return@LaunchedEffect
        if(!AutoGenerationConfig.isChatGPTAuthorized(context,chatGPTStatus.email))
            return@LaunchedEffect
        automaticBusy=true
        AutomaticRunControl.planning=true
        AutomaticRunControl.planningJob=currentCoroutineContext()[Job]
        try {
            while(AutomaticRunControl.paused) {
                delay(180)
                currentCoroutineContext().ensureActive()
            }
            if(AutomaticRunControl.stoppedByUser) return@LaunchedEffect
            val next=(1..timing.count).firstOrNull { t ->
                currentPlan?.topics?.none { it.trimester==t } != false
            }
            if(next!=null) {
                val units=AutomaticIndexGenerator.generate(
                    context,course,next,models,usageGuard)
                onAutoSaveAndContinue(next,units)
            } else {
                onAutoSaveAndContinue(0,emptyList())
            }
        } catch(e: Exception) {
            if(e is kotlinx.coroutines.CancellationException) throw e
            automaticError=e.localizedMessage ?: "No s'ha pogut generar l'índex."
        } finally {
            automaticBusy=false
            AutomaticRunControl.planning=false
            AutomaticRunControl.planningJob=null
        }
    }
    if(automaticMode) {
        Text("Programació automàtica",style=MaterialTheme.typography.titleLarge)
        if(automaticBusy || modelBusy) LinearProgressIndicator(
            modifier=Modifier.fillMaxWidth())
        if(automaticError.isNotBlank()) Text(automaticError,
            color=MaterialTheme.colorScheme.error)
        if(!chatGPTStatus.inferenceAllowed) OutlinedButton(onClick=onConnect) {
            Text("Connecta ChatGPT")
        }
        Text("Els temes i les sessions es generen i es desen automàticament " +
            "sense haver de prémer Genera ni Revisa i desa. " +
            "LECTAV obrirà la cua de materials de les sessions.")
        return
    }

    val existingForTerm = currentPlan?.topics.orEmpty()
        .count { it.trimester == trimester }

    LaunchedEffect(chatGPTStatus.inferenceAllowed) {
        if (chatGPTStatus.inferenceAllowed) {
            modelBusy = true
            val result = runCatching { ChatGPTInference.availableModels() }
            models = result.getOrDefault(emptyList())
            chosenModel = models.firstOrNull { it.slug == AutoGenerationConfig.globalModel(context) }?.slug
                ?: AutoGenerationConfig.strongestAvailableModel(models)?.slug.orEmpty()
            error = result.exceptionOrNull()?.localizedMessage.orEmpty()
            modelBusy = false
        }
    }

    Text("Programació didàctica amb ChatGPT",
        style = MaterialTheme.typography.titleLarge)
    Text("$courseTitle · $subjectTitle", style = MaterialTheme.typography.titleMedium)
    Text(
        "LECTAV proposarà un índex per període amb unitats i el tema específic " +
        "de cada sessió. No cal precarregar continguts de Biologia, Matemàtiques " +
        "ni cap altra matèria. Revisa els títols abans de desar-los.",
        style = MaterialTheme.typography.bodySmall
    )
    Text(timing.summary())
    Text(timing.kind, style = MaterialTheme.typography.titleSmall)
    Row(Modifier.horizontalScroll(rememberScrollState()),horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        (1..timing.count).forEach { t ->
            FilterChip(
                selected = trimester == t,
                enabled = !loading,
                onClick = {
                    trimester = t
                    proposal = emptyList()
                    message = ""
                    error = ""
                },
                label = { Text("${t}r".replace("2r","2n").replace("3r","3r")) }
            )
        }
    }
    OutlinedTextField(
        value = academicYear,
        onValueChange = { academicYear = it.take(15) },
        label = { Text("Curs acadèmic") },
        modifier = Modifier.fillMaxWidth(), singleLine = true
    )
    OutlinedTextField(
        value = sessionsWanted,
        readOnly=timing.hours>0,
        onValueChange = { sessionsWanted = it.filter(Char::isDigit).take(5) },
        label = { Text("Nombre previst de sessions del període") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth(), singleLine = true
    )
    if (sourceBusy) {
        LinearProgressIndicator(modifier=Modifier.fillMaxWidth())
        Text("Consultant i llegint la font oficial al dispositiu…",
            style=MaterialTheme.typography.bodySmall)
    }
    if (sourceError.isNotBlank()) {
        Text(sourceError, color=MaterialTheme.colorScheme.error)
    }
    Text(
        if (official != null)
            "Font curricular descarregada disponible: ${official?.sourceUrl.orEmpty()}. " +
            "S'emprarà un extracte local. Verifica'n la vigència i el curs concret."
        else "No hi ha cap currículum oficial adjunt a aquest curs. " +
            "ChatGPT elaborarà una proposta orientativa i no normativa. " +
            "Pots consultar i importar una font oficial a l'apartat Currículum.",
        style = MaterialTheme.typography.bodySmall
    )
    if (existingForTerm > 0) Text(
        "Aquest període ja conté $existingForTerm unitats desades. " +
        "La substitució requerirà una confirmació i reiniciarà el progrés " +
        "d'aquest període.",
        style = MaterialTheme.typography.bodySmall
    )
    if (!chatGPTStatus.inferenceAllowed) {
        OutlinedButton(onClick = onConnect, modifier = Modifier.fillMaxWidth()) {
            Text("Connecta o autoritza el teu compte ChatGPT")
        }
    } else {
        Text(
            "LECTAV no limita els intents locals. La quota real i " +
            "els crèdits del teu compte es gestionen des de ChatGPT.",
            style = MaterialTheme.typography.bodySmall
        )
        if (modelBusy) CircularProgressIndicator()
        if (models.isNotEmpty()) {
            Box(Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = { menuOpen = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(models.firstOrNull { it.slug == chosenModel }?.name
                        ?: "Selecciona un model")
                }
                DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                    models.forEach { model ->
                        DropdownMenuItem(
                            text = { Text(model.name) },
                            onClick = { chosenModel = model.slug; menuOpen = false }
                        )
                    }
                }
            }
        }
        val authorized=AutoGenerationConfig.isChatGPTAuthorized(
            context,chatGPTStatus.email)
        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = !loading && !modelBusy && !sourceBusy &&
                authorized && models.any { it.slug == chosenModel } &&
                (sessionsWanted.toIntOrNull() ?: 0) in 1..20000 &&
                academicYear.length >= 4 && course.role == "teacher",
            onClick = {
                AutoGenerationConfig.requireChatGPTAuthorized(context,chatGPTStatus.email)
                loading = true
                proposal = emptyList()
                error = ""; message = ""
                val term = trimester
                val target = sessionsWanted.toIntOrNull() ?: 0
                val model = models.firstOrNull { it.slug == chosenModel }
                scope.launch {
                    val result = runCatching {
                        require(model != null) { "Selecciona un model." }
                        AutomaticIndexGenerator.generate(context,course,term,listOf(model),usageGuard,
                            targetOverride=target,existing=academicYear+" · "+currentPlan?.topics.orEmpty()
                                .filter { it.trimester!=term }.joinToString { it.title })
                    }
                    result.onSuccess { units ->
                        proposal = units
                        message = "Proposta generada: ${units.size} unitats i " +
                            "${units.sumOf { it.sessions }} sessions. " +
                            "Revisa-la abans de desar-la."
                    }.onFailure {
                        error = it.localizedMessage ?:
                            "La resposta de la IA no té un format de programació vàlid."
                    }
                    loading = false
                }
            }
        ) {
            Text(if (loading) "Generant programació…" else
                "Genera els temes i les sessions del període amb ChatGPT")
        }
        if(!authorized) Text(
            "Activa l'autorització persistent de ChatGPT a Configuració.",
            color=MaterialTheme.colorScheme.error)
    }
    if (loading) {
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        Text("ChatGPT està preparant les unitats i els títols de les sessions…")
    }
    if (error.isNotBlank()) Text(error, color = MaterialTheme.colorScheme.error)
    if (message.isNotBlank()) Text(message, style = MaterialTheme.typography.bodyMedium)

    if (proposal.isNotEmpty()) {
        HorizontalDivider()
        Text("Índex proposat · ${timing.label(trimester)}",
            style = MaterialTheme.typography.titleMedium)
        Text(
            "Revisa els noms. Després de desar, podràs editar tant les unitats " +
            "com els temes de cada sessió des de la pantalla «Programació i sessions».",
            style = MaterialTheme.typography.bodySmall
        )
        proposal.forEachIndexed { index, unit ->
            var expanded by remember(unit.id) { mutableStateOf(index == 0) }
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text("Unitat ${index + 1} · ${unit.title}",
                        style = MaterialTheme.typography.titleSmall)
                    Text("${unit.sessions} sessions")
                    TextButton(onClick = { expanded = !expanded }) {
                        Text(if (expanded) "Amaga" else "Mostra sessions")
                    }
                    if (expanded) unit.sessionTitles.forEachIndexed { n, lesson ->
                        Text("Sessió ${n + 1}. $lesson")
                    }
                }
            }
        }
        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = !loading && course.role == "teacher",
            onClick = { saveDialog = true }
        ) { Text("Revisa i desa aquest període") }
    }
    if (saveDialog) {
        AlertDialog(
            onDismissRequest = { saveDialog = false },
            title = { Text("Desar programació del període $trimester?") },
            text = {
                Text(
                    if (existingForTerm > 0)
                        "Substituiràs només les unitats del període $trimester i " +
                        "perdràs les marques de progrés d'aquest període. " +
                        "Els PDF i MP4 antics es conservaran a Materials, però " +
                        "no s'assignaran automàticament a sessions noves. " +
                        "Els altres períodes es conservaran."
                    else "Desaràs ${proposal.size} unitats i " +
                        "${proposal.sumOf { it.sessions }} sessions d'aquest període. " +
                        "Els títols es podran editar després."
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    saveDialog = false
                    onSave(trimester, proposal)
                    proposal = emptyList()
                }) { Text("Desa la programació") }
            },
            dismissButton = {
                TextButton(onClick = { saveDialog = false }) { Text("Cancel·la") }
            }
        )
    }
}
