package com.blasllavero.lectav

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource

@Composable
internal fun ChatGPTUsageControls(@Suppress("UNUSED_PARAMETER") guard: ChatGPTUsageGuard) {
    val context = LocalContext.current
    HorizontalDivider()
    Text(stringResource(R.string.usage_title), style = MaterialTheme.typography.titleMedium)
    Text(
        stringResource(R.string.usage_explanation),
        style = MaterialTheme.typography.bodyMedium
    )
    Text(
        stringResource(R.string.usage_credits),
        style = MaterialTheme.typography.bodySmall
    )
    OutlinedButton(
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://chatgpt.com/")))
        }
    ) { Text(stringResource(R.string.usage_open)) }
    HorizontalDivider()
}
