/*
 * LECTAV — quick access to generated course materials.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

internal fun isPlayableMaterial(item:LocalMaterial):Boolean =
    item.type in setOf("audio","podcast","video")

/** Never hand an unverified file:// private-path URI to external apps.
 * All generated content:// URIs are opened with Android read permission. */
@Composable
internal fun MaterialQuickActions(
    item:LocalMaterial,
    onOpen:()->Unit,
    onOpenFolder:()->Unit
) {
    val context=LocalContext.current
    var playbackError by remember(item.id) { mutableStateOf(false) }
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick={
            if(isPlayableMaterial(item)) onOpenFolder() else onOpen()
        }) {
            Text(if(AppLanguageSupport.languageCode(context)=="ca") "Obre"
                else if(AppLanguageSupport.languageCode(context)=="es") "Abrir"
                else "Open")
        }
        if(isPlayableMaterial(item)) {
            OutlinedButton(onClick={
                val mime=if(item.type=="video") "video/mp4" else "audio/wav"
                try {
                    context.startActivity(Intent(Intent.ACTION_VIEW).apply {
                        setDataAndType(Uri.parse(item.uri),mime)
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    })
                    playbackError=false
                } catch (_:Exception) {
                    // In-app viewer remains available on devices without an
                    // external audio/video playback handler.
                    playbackError=true
                    onOpen()
                }
            }) {
                Text(if(AppLanguageSupport.languageCode(context)=="ca") "Reprodueix"
                    else if(AppLanguageSupport.languageCode(context)=="es") "Reproducir"
                    else "Play")
            }
        }
    }
    if(playbackError) Text(
        if(AppLanguageSupport.languageCode(context)=="ca")
            "No hi ha reproductor extern compatible; s'ha obert el visor de LECTAV."
        else "No compatible external player; opened LECTAV's viewer.",
        color=MaterialTheme.colorScheme.error
    )
}
