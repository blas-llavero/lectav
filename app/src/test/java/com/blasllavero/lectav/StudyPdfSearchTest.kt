package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class StudyPdfSearchTest {
    @Test fun findsWordAndAccuratePageInTextBasedPdf() {
        val pages=listOf("Unitat 1. Teoria dels enters.",
            "Fraccions equivalents i simplificació.",
            "Fraccions decimals i percentatges.")
        val matches=StudyPdfTools.search(StudyPdfIndex(pages,""),"fraccions")
        assertEquals(2,matches.size)
        assertEquals(2,matches[0].page)
        assertEquals(3,matches[1].page)
    }

    @Test fun generatedVisualPdfSearchesOriginalSourceWithoutFalsePage() {
        val index=StudyPdfIndex(emptyList(),
            "Unitat 2: multiplicació i divisió de nombres racionals.")
        val match=StudyPdfTools.search(index,"multiplicació").first()
        assertNull(match.page)
        assertTrue(match.excerpt.contains("multiplicació"))
    }

    @Test fun ignoresTooShortQueryAndLimitsResults() {
        val index=StudyPdfIndex(listOf("test test test test"),"")
        assertTrue(StudyPdfTools.search(index,"t").isEmpty())
        assertEquals(2,StudyPdfTools.search(index,"test",2).size)
    }
}
