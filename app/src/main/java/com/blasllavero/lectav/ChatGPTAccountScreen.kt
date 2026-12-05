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
    Text("Compte ChatGPT", style = MaterialTheme.typography.titleLarge)
    Text(
        "La connexió amb ChatGPT és opcional. Els teus cursos, documents i " +
        "el registre local continuen disponibles sense compte.",
        style = MaterialTheme.typography.bodyMedium
    )
    HorizontalDivider()
    if (!status.connected) {
        Text(
            "Si tens un compte compatible, pots autoritzar LECTAV a generar " +
            "teoria, programacions, exercicis i solucionaris. El navegador " +
            "d'OpenAI gestionarà l'accés: LECTAV no et demanarà contrasenyes " +
            "ni claus API.",
            style = MaterialTheme.typography.bodyMedium
        )
        Button(
            enabled = !status.busy,
            modifier = Modifier.fillMaxWidth(),
            onClick = onSignIn
        ) { Text("Continua amb ChatGPT") }
    } else {
        Text(
            "Compte: " + status.email.ifBlank { "Identitat validada" },
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            if (status.inferenceAllowed)
                "Has autoritzat la generació amb el teu pla ChatGPT. " +
                "Els models disponibles es consultaran quan obris el generador."
            else "Has iniciat sessió, però falta autoritzar l'ús del pla " +
                "per generar continguts.",
            style = MaterialTheme.typography.bodyMedium
        )
        if (!status.inferenceAllowed) {
            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                enabled = !status.busy,
                onClick = onSignIn
            ) { Text("Autoritza la generació amb ChatGPT") }
        }
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            enabled = !status.busy,
            onClick = onSignOut
        ) { Text("Desconnecta ChatGPT") }
    }
    HorizontalDivider()
    Text("Autorització persistent de ChatGPT",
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
                        ?: "No s'ha pogut desar l'autorització."
                }
            }
        )
        Text(stringResource(R.string.chatgpt_persistent_checkbox),
            modifier=Modifier.weight(1f))
    }
    Text(stringResource(R.string.chatgpt_persistent_consent_explanation),
        style=MaterialTheme.typography.bodySmall)
    Text(
        "Aquesta autorització només es conserva en aquest dispositiu, " +
        "per al compte connectat i els modes manual i automàtic. " +
        "Es pot desactivar quan vulguis. " +
        "LECTAV no pot consultar el saldo real dels crèdits.",
        style=MaterialTheme.typography.bodySmall
    )
    if(!status.connected || !status.inferenceAllowed) Text(
        "Connecta i habilita ChatGPT abans d'autoritzar la generació persistent.",
        color=MaterialTheme.colorScheme.error)
    if(consentError.isNotBlank()) Text(consentError,
        color=MaterialTheme.colorScheme.error)
    if (status.busy) {
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        Text(
            "Completa el procés al navegador. LECTAV intentarà recuperar el focus; " +
            "si Android no ho permet, utilitza el botó de retorn.",
            style = MaterialTheme.typography.bodySmall
        )
    }
    if (status.message.isNotBlank()) {
        Text(status.message, style = MaterialTheme.typography.bodySmall)
    }
    HorizontalDivider()
    Text(
        "Privacitat: la sessió es desa xifrada al dispositiu. Quan utilitzes " +
        "ChatGPT per generar un document, el tema i la petició s'envien " +
        "a OpenAI. No hi incorporis dades personals d'alumnes ni " +
        "informació confidencial. Els documents només es guarden " +
        "a LECTAV quan tu ho confirmes.",
        style = MaterialTheme.typography.bodySmall
    )
    Text(
        "Els límits d'ús depenen del compte i del pla. Els vídeos de " +
        "l'avatar no es generen amb aquesta connexió: necessitaran " +
        "un motor audiovisual separat.",
        style = MaterialTheme.typography.bodySmall
    )
}
