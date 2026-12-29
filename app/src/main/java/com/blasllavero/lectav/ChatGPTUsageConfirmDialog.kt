package com.blasllavero.lectav



import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
internal fun ChatGPTUsageConfirmDialog(
    @Suppress("UNUSED_PARAMETER") guard: ChatGPTUsageGuard,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(onDismissRequest=onDismiss,title={ Text("Ollama") },
        text={ ChatGPTUsageControls(guard) },
        confirmButton={ TextButton(onClick=onConfirm) { Text("OK") } },
        dismissButton={ TextButton(onClick=onDismiss) { Text(androidx.compose.ui.res.stringResource(android.R.string.cancel)) } })
}
