// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import java.net.SocketException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class AutomaticTransportRetryTest {
    @Test fun closedSocketWaitsForResumeBeforeRetry() = runBlocking {
        var requests = 0
        var paused = false
        val waits = mutableListOf<Long>()
        val result = generateWithTransportRetry(
            paused = { paused }, stopped = { false },
            reportRetry = { i, limit -> assertEquals(1 to 3, i to limit) },
            waitMs = {
                waits.add(it)
                check(waits.size <= 2)
                paused = waits.size == 1
            }
        ) {
            assertFalse(paused)
            if (++requests == 1) throw IllegalStateException(SocketException("Socket closed"))
            "exercises"
        }
        assertEquals("exercises", result)
        assertEquals(2, requests)
        assertEquals(listOf(2000L, 180L), waits)
    }

    @Test fun persistentFailureStopsAfterThreeRetries() = runBlocking {
        val waits = mutableListOf<Long>()
        var requests = 0
        val failure = SocketException("Socket closed")
        val caught = runCatching {
            generateWithTransportRetry({ false }, { false },
                { i, limit -> assertEquals(requests to 3, i to limit) },
                { waits.add(it) }) {
                check(++requests <= 4)
                throw failure
            }
        }.exceptionOrNull()
        assertSame(failure, caught)
        assertEquals(4, requests)
        assertEquals(listOf(2000L, 5000L, 10000L), waits)
    }

    @Test fun stopDuringBackoffPreventsNextRequest() = runBlocking {
        var stopped = false
        var requests = 0
        val caught = runCatching {
            generateWithTransportRetry({ false }, { stopped }, { _, _ -> }, { stopped = true }) {
                requests++
                throw SocketException("Socket closed")
            }
        }.exceptionOrNull()
        assertTrue(caught is CancellationException)
        assertEquals(1, requests)
    }

    @Test fun cancelledJobDoesNotRetryEvenIfWaitReturnsNormally() = runBlocking {
        var requests = 0
        val job = launch {
            generateWithTransportRetry({ false }, { false }, { _, _ -> }, { cancel() }) {
                requests++
                throw SocketException("Socket closed")
            }
        }
        job.join()
        assertTrue(job.isCancelled)
        assertEquals(1, requests)
    }

    @Test fun cancellationAndValidationErrorsPropagateImmediately() = runBlocking {
        for (error in listOf(CancellationException().apply { initCause(SocketException()) },
                IllegalArgumentException("Invalid content"))) {
            val caught = runCatching {
                generateWithTransportRetry({ false }, { false }, { _, _ -> fail() }, { fail() }) {
                    throw error
                }
            }.exceptionOrNull()
            assertSame(error, caught)
        }
    }
}
