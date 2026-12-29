/*
 * LECTAV — optional per-user ChatGPT sign-in controls.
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
    onSignIn: () -> Unit,
    onSignOut: () -> Unit
) {
    val context=LocalContext.current
    var consentRevision by remember { mutableIntStateOf(0) }
    var consentError by remember { mutableStateOf("") }
    val authorized=remember(status.email,status.inferenceAllowed,consentRevision) {
        AutoGenerationConfig.isChatGPTAuthorized(context,status.email)
    }
    ChatGPTUsageControls(usageGuard)
    Text(stringResource(R.string.account_title), style = MaterialTheme.typography.titleLarge)
    Text(
        stringResource(R.string.account_optional),
        style = MaterialTheme.typography.bodyMedium
    )
    HorizontalDivider()
    if (!status.connected) {
        Text(
            stringResource(R.string.account_sign_in_explainer),
            style = MaterialTheme.typography.bodyMedium
        )
        Button(
            enabled = !status.busy,
            modifier = Modifier.fillMaxWidth(),
            onClick = onSignIn
        ) { Text(stringResource(R.string.account_continue)) }
    } else {
        Text(
            stringResource(R.string.account_identity,
                if(status.email.isBlank())
                    stringResource(R.string.account_identity_verified)
                else status.email),
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            if (status.inferenceAllowed)
                stringResource(R.string.account_generation_authorized)
            else stringResource(R.string.account_generation_pending),
            style = MaterialTheme.typography.bodyMedium
        )
        if (!status.inferenceAllowed) {
            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                enabled = !status.busy,
                onClick = onSignIn
            ) { Text(stringResource(R.string.account_authorize)) }
        }
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            enabled = !status.busy,
            onClick = onSignOut
        ) { Text(stringResource(R.string.account_disconnect)) }
    }
    HorizontalDivider()
    Text(stringResource(R.string.account_persistent_heading),
        style=MaterialTheme.typography.titleMedium)
    Row(
        modifier=Modifier.fillMaxWidth(),
        verticalAlignment=androidx.compose.ui.Alignment.CenterVertically
    ) {
        Checkbox(
            checked=authorized,
            enabled=status.connected && status.inferenceAllowed,
            onCheckedChange={ checked ->
                runCatching {
                    AutoGenerationConfig.setChatGPTAuthorized(
                        context,status.email,checked)
                }.onSuccess {
                    consentRevision++
                    consentError=""
                }.onFailure {
                    consentError=it.localizedMessage
                        ?: context.getString(R.string.account_save_consent_failed)
                }
            }
        )
        Text(stringResource(R.string.chatgpt_persistent_checkbox),
            modifier=Modifier.weight(1f))
    }
    Text(stringResource(R.string.chatgpt_persistent_consent_explanation),
        style=MaterialTheme.typography.bodySmall)
    Text(
        stringResource(R.string.account_persistent_details),
        style=MaterialTheme.typography.bodySmall
    )
    if(!status.connected || !status.inferenceAllowed) Text(
        stringResource(R.string.account_connect_first),
        color=MaterialTheme.colorScheme.error)
    if(consentError.isNotBlank()) Text(consentError,
        color=MaterialTheme.colorScheme.error)
    if (status.busy) {
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        Text(
            stringResource(R.string.account_browser_return),
            style = MaterialTheme.typography.bodySmall
        )
    }
    if (status.message.isNotBlank()) {
        val translatedMessage=when {
            status.message.startsWith("ChatGPT connectat.") ->
                stringResource(R.string.auth_connected)
            status.message.startsWith("Compte connectat, però") ->
                stringResource(R.string.auth_connected_pending)
            status.message.startsWith("Obre el navegador") ->
                stringResource(R.string.auth_open_browser)
            status.message.startsWith("No s'ha completat la connexió.") ->
                stringResource(R.string.auth_connection_failed)
            status.message=="Desconnectant…" ->
                stringResource(R.string.auth_disconnecting)
            status.message=="Sessió local tancada." ->
                stringResource(R.string.auth_disconnected)
            status.message.startsWith("Sessió local tancada, però") ->
                stringResource(R.string.auth_disconnected_warning)
            else -> status.message
        }
        Text(translatedMessage, style = MaterialTheme.typography.bodySmall)
    }
    HorizontalDivider()
    Text(
        stringResource(R.string.account_privacy),
        style = MaterialTheme.typography.bodySmall
    )
    Text(
        stringResource(R.string.account_usage_avatar),
        style = MaterialTheme.typography.bodySmall
    )
}
