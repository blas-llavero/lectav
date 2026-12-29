package com.blasllavero.lectav



import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource

@Composable
internal fun ChatGPTUsageControls(@Suppress("UNUSED_PARAMETER") guard: ChatGPTUsageGuard) {
    Text(AppLanguageSupport.status(LocalContext.current,
        "Utilitza només un servidor propi de confiança amb HTTP sense xifrar i un model obert instal·lat. Desactiva el núvol al servidor amb OLLAMA_NO_CLOUD=1.",
        "Use only a trusted server you control with unencrypted HTTP and an installed open model. Disable cloud features on the server with OLLAMA_NO_CLOUD=1.",
        "Usa solo un servidor propio de confianza con HTTP sin cifrar y un modelo abierto instalado. Desactiva la nube en el servidor con OLLAMA_NO_CLOUD=1."))
}
