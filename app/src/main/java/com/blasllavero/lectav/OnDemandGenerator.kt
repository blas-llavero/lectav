/*
 * LECTAV — on-demand drafts using optional privately hosted OSS AI.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.net.Uri
import java.net.HttpURLConnection
import java.net.Inet4Address
import java.net.InetAddress
import java.net.URL
import org.json.JSONObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

internal data class DraftRequest(
    val level: String,
    val subject: String,
    val topic: String,
    val language: String,
    val kind: String
)

internal object OnDemandGenerator {
    // Demonstration content, not AI. No textbook material and no fabricated
    // official curriculum validation; deliberately short so it is reviewable.
    fun demoDraft(request: DraftRequest): String = """
        DEMOSTRACIÓ LOCAL — NO GENERAT AMB IA
        Curs: ${request.level}
        Matèria: ${request.subject}
        Tema demanat: ${request.topic}
        Tipus: ${request.kind}
        Idioma: ${request.language}

        Aquest PDF demostra la generació local de documents, la vista prèvia i
        l'emmagatzematge privat. NO és una unitat didàctica completa.

        Comprova sempre les fonts curriculars oficials vigents i adapta
        explicacions, activitats i solucions abans de compartir-les.
    """.trimIndent()

    // Only literal numeric LAN hosts may be selected: no arbitrary domains,
    // redirects, user credentials or internet addresses. Explicit opt-in UI.
    internal fun localEndpoint(text: String): URL {
        val uri = Uri.parse(text.trim())
        require(uri.scheme == "http" && uri.userInfo == null && uri.query == null &&
            uri.fragment == null && uri.path.orEmpty().trim('/') .isEmpty()) {
            "Use http://<local-LAN-IP>:11434"
        }
        val host = uri.host.orEmpty()
        require(host.matches(Regex("""\d{1,3}(\.\d{1,3}){3}"""))) {
            "Use a numeric private IPv4 address"
        }
        val addr = InetAddress.getByName(host)
        require(addr is Inet4Address && (addr.isSiteLocalAddress || addr.isLoopbackAddress) &&
            !addr.isAnyLocalAddress) { "Only private LAN endpoints are allowed" }
        val port = if (uri.port == -1) 11434 else uri.port
        require(port in 1..65535) { "Invalid port" }
        return URL("http://$host:$port/api/generate")
    }

}
