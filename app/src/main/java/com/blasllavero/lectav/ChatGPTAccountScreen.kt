/*
 * LECTAV — local generation.
 * Copyright (C) 2026 Blas Llavero. SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun ChatGPTAccountScreen(
    status: ChatGPTAuthState,
    usageGuard: ChatGPTUsageGuard,
    onSignOut: () -> Unit
) {
    val context=LocalContext.current
    var address by remember { mutableStateOf("http://127.0.0.1:11434") }
    var error by remember { mutableStateOf("") }
    var consent by remember(status.email) {
        mutableStateOf(AutoGenerationConfig.isChatGPTAuthorized(context,status.email))
    }
    Text("Ollama",style=MaterialTheme.typography.titleLarge)
    ChatGPTUsageControls(usageGuard)
    if (!status.connected) {
        OutlinedTextField(value=address,onValueChange={address=it.take(120)},
            label={ Text("HTTP · IPv4 LAN / localhost") },singleLine=true,modifier=Modifier.fillMaxWidth())
        Button(onClick={
            error=""
            runCatching { ChatGPTAuth.connect(address) }.onFailure { error=it.message.orEmpty() }
        }) { Text(AppLanguageSupport.status(context,"Desa","Save","Guardar")) }
    } else {
        Text(status.email)
        Row {
            Checkbox(checked=consent,onCheckedChange={ checked ->
                runCatching {
                    AutoGenerationConfig.setChatGPTAuthorized(context,status.email,checked)
                    consent=checked
                    error=""
                }.onFailure { error=it.message.orEmpty() }
            })
            Text(AppLanguageSupport.status(context,"Autoritzo l’enviament de peticions i materials al servidor local.",
                "Allow sending prompts and materials to this local server.",
                "Autorizo el envío de peticiones y materiales al servidor local."))
        }
        OutlinedButton(onClick=onSignOut) {
            Text(AppLanguageSupport.status(context,"Desconnecta","Disconnect","Desconectar"))
        }
    }
    if(error.isNotBlank()) Text(error,color=MaterialTheme.colorScheme.error)
}
