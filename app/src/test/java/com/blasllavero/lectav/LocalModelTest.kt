// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class LocalModelTest {
    @Test fun demoWorksWithoutAccountOrModel() {
        val request = DraftRequest("ESO","Matemàtiques","Fraccions","ca","Teoria")
        val draft = OnDemandGenerator.demoDraft(request)
        assertTrue(draft.contains("Fraccions"))
        assertTrue(draft.contains("NO GENERAT AMB IA"))
    }
}
