// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import java.io.EOFException
import java.io.IOException
import java.net.SocketException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

// Only transient transport failures are retryable. HTTP quota, consent,
// authentication, model and content errors must never be retried automatically.
private fun isRetryableTransportFailure(cause:Throwable):Boolean {
    var current:Throwable?=cause
    var depth=0
    while(current!=null && depth++<6) {
        if(current is SocketException || current is SocketTimeoutException ||
            current is UnknownHostException || current is EOFException) return true
        if(current is IOException) return true
        current=current.cause
    }
    return cause.message?.contains("La connexió s'ha interromput abans de completar",ignoreCase=true)==true
}

// Wrap only the current request, never PDF creation, indexing or export.
internal suspend fun generateWithTransportRetry(
    paused: () -> Boolean,
    stopped: () -> Boolean,
    reportRetry: (Int, Int) -> Unit,
    waitMs: suspend (Long) -> Unit = { delay(it) },
    generate: suspend () -> String
): String {
    val backoff = longArrayOf(2_000L, 5_000L, 10_000L)
    var retries = 0
    while (true) {
        currentCoroutineContext().ensureActive()
        if (stopped()) throw CancellationException("Generation stopped by user")
        if (paused()) {
            waitMs(180L)
            continue
        }
        try {
            return generate()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            currentCoroutineContext().ensureActive()
            if (retries >= backoff.size || !isRetryableTransportFailure(e)) throw e
            reportRetry(retries + 1, backoff.size)
            waitMs(backoff[retries++])
        }
    }
}
