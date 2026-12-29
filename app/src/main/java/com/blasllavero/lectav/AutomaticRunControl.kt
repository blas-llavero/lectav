/*
 * LECTAV — process-local automatic course controls.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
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
    var manualRunRequest by mutableStateOf(0)
    var manualCourseKey by mutableStateOf("")
        private set
    var keepAlive by mutableStateOf(false)
    // Unlike the in-memory Job, the user's intent to continue survives a
    // process restart. A paused or manually stopped queue never auto-starts.
    private const val PREFS="lectav_automatic_execution"
    private const val KEY_STATE="execution_state"
    private var applicationContext:Context?=null
    var resumeOnOpen by mutableStateOf(false)
        private set

    fun initialize(context:Context) {
        // Do not reset a live coroutine after Activity recreation/rotation.
        if(applicationContext!=null) return
        applicationContext=context.applicationContext
        val state=context.getSharedPreferences(PREFS,Context.MODE_PRIVATE)
            .getString(KEY_STATE,null)
            ?: if(AutoGenerationConfig.homeMode(context)=="automatic") "running"
                else "stopped"
        resumeOnOpen=state=="running"
        paused=state=="paused"
        stoppedByUser=state=="stopped"
        keepAlive=state=="running" || state=="paused"
        if(resumeOnOpen) {
            currentStage="Reprenent la generació automàtica des dels fitxers desats."
        }
    }

    private fun saveExecutionState(state:String) {
        applicationContext?.getSharedPreferences(PREFS,Context.MODE_PRIVATE)
            ?.edit()?.putString(KEY_STATE,state)?.commit()
    }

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

    /** Reset the visible queue and checkpoints, without deleting any files. */
    fun resetVisibleProgress() {
        stop()
        completedInRun=0
        totalInRun=0
        currentTaskProgress=0f
        currentStage="Preparat per generar continguts."
        lastSavedMaterialId=""
        lastSavedName=""
        lastError=""
        serviceConnectionWarning=""
        destinationPath="Encara no s’ha exportat cap fitxer."
    }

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
        resumeOnOpen=true
        keepAlive=true
        saveExecutionState("running")
        if(restarting) runRequest++
    }
    // The Activity can be backgrounded without Android killing its process.
    // Retry an idle, previously automatic queue when it comes to foreground,
    // but never interrupt a still-running request or override Pause/Stop.
    fun requestForegroundResume() {
        if(resumeOnOpen && !running && !planning && !paused && !stoppedByUser)
            runRequest++
    }

    /** Manual mode runs only the teacher's explicitly checked course units/sessions.
     * It never auto-restarts after app process death; saved files remain resumable.
     */
    fun requestManualBatch(courseKey:String) {
        require(courseKey.isNotBlank())
        if(running || planning) return
        manualCourseKey=courseKey
        stoppedByUser=false
        paused=false
        resumeOnOpen=false
        keepAlive=true
        saveExecutionState("stopped")
        runRequest++
        manualRunRequest++
    }

    fun pause() {
        if(running || planning) {
            paused=true
            resumeOnOpen=false
            keepAlive=true
            saveExecutionState("paused")
        }
    }
    fun stop() {
        manualCourseKey=""
        stoppedByUser=true
        resumeOnOpen=false
        keepAlive=false
        saveExecutionState("stopped")
        job?.cancel()
        planningJob?.cancel()
        paused=false
    }
}
