/*
 * LECTAV — process-local automatic course controls.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob

/**
 * One shared queue controller across screens. Jobs survive navigation
 * within the same process, but Android may still kill the app.
 * Generated files are checkpointed after each completed material.
 */
internal object AutomaticRunControl {
    val scope=CoroutineScope(SupervisorJob()+Dispatchers.Main.immediate)
    var running by mutableStateOf(false)
    var planning by mutableStateOf(false)
    var planningJob: Job? = null
    var paused by mutableStateOf(false)
    var stoppedByUser by mutableStateOf(false)
    var runRequest by mutableStateOf(0)
    var keepAlive by mutableStateOf(false)
    var currentStage by mutableStateOf("Preparat per generar continguts.")
    var destinationPath by mutableStateOf("Encara no s’ha exportat cap fitxer.")
    var lastSavedMaterialId by mutableStateOf("")
    var lastSavedName by mutableStateOf("")
    var lastError by mutableStateOf("")
    // Updated by Android's default-network callback. Network-dependent work
    // remains pending until a validated connection is available again.
    var internetAvailable by mutableStateOf(true)
    var serviceConnectionWarning by mutableStateOf("")
    // Shared progress remains visible across all screens, including Home.
    var completedInRun by mutableStateOf(0)
    var totalInRun by mutableStateOf(0)
    // Progress within the current material, advanced only after a real stage
    // completes (ChatGPT response, rendered PDF page, saved file). Its maximum
    // is below 1 until the material has been verified and counted as completed.
    var currentTaskProgress by mutableStateOf(0f)

    fun generationFraction():Float {
        val total=totalInRun
        if(total<=0)return 0f
        return ((completedInRun.toFloat()+currentTaskProgress.coerceIn(0f,0.99f))/
            total.toFloat()).coerceIn(0f,1f)
    }
    fun report(step: String) { currentStage=step }
    fun fail(reason: String) {
        lastError="Error durant: $currentStage. Detall: $reason"
    }
    fun fail(error: Throwable) {
        val cause=generateSequence(error) { it.cause }.last()
        val message=cause.localizedMessage?.takeIf {
            it.isNotBlank() && it!="Failed requirement."
        } ?: cause.javaClass.simpleName
        // Only show a source location from LECTAV; omit full traces and URLs.
        val location=cause.stackTrace.firstOrNull {
            it.className.startsWith("com.blasllavero.lectav.") &&
                it.lineNumber>0
        }?.let { " (${it.fileName}:${it.lineNumber})" }.orEmpty()
        fail(message+location)
    }
    var job: Job? = null
    fun play() {
        val restarting=stoppedByUser || (!running && !planning)
        stoppedByUser=false
        lastError=""
        paused=false
        keepAlive=true
        if(restarting) runRequest++
    }
    fun pause() { if(running || planning) paused=true }
    fun stop() {
        stoppedByUser=true
        keepAlive=false
        job?.cancel()
        planningJob?.cancel()
        paused=false
    }
}
