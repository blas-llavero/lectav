package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class LocalModelTest {
    @Test fun localModelNames() {
        assertTrue(ChatGPTInference.isLocalCandidate("local/model:1.0"))
        for (name in listOf("x:cloud","y-CLOUD","embed:1","", "host?token=abc"))
            assertFalse(ChatGPTInference.isLocalCandidate(name))
    }
}
