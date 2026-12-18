package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class ExportDuplicateKeysTest {
    @Test fun recognizesSameMaterialWithTwoDifferentSessionTitles() {
        val first="U01_S01_Els_nombres_enters_i_les_fraccions_en_situacions_quotidianes_Teoria.pdf"
        val second="U01_S01_Dels_nombres_enters_als_nombres_racionals_Teoria.pdf"
        assertEquals(ExportDuplicateKeys.key(first),ExportDuplicateKeys.key(second))
    }

    @Test fun recognizesAndroidNumericSuffixAndHistoricalRevisions() {
        val first="U01_S01_Dels_nombres_enters_als_nombres_racionals_Teoria.pdf"
        assertEquals(ExportDuplicateKeys.key(first),
            ExportDuplicateKeys.key("U01_S01_Dels_nombres_enters_als_nombres_racionals_Teoria (1).pdf"))
        assertEquals(ExportDuplicateKeys.key(first),
            ExportDuplicateKeys.key("U01_S01_Dels_nombres_enters_als_nombres_racionals_Teoria_revision_2.pdf"))
    }

    @Test fun neverConflatesDifferentKindOrSessionOrCodec() {
        val lesson="U01_S01_Exemple_Teoria.pdf"
        assertNotEquals(ExportDuplicateKeys.key(lesson),
            ExportDuplicateKeys.key("U01_S01_Exemple_Exercicis.pdf"))
        assertNotEquals(ExportDuplicateKeys.key(lesson),
            ExportDuplicateKeys.key("U01_S02_Exemple_Teoria.pdf"))
        assertNotEquals(ExportDuplicateKeys.key("U01_S01_Exemple_Audio.wav"),
            ExportDuplicateKeys.key("U01_S01_Exemple_Audio.mp3"))
    }

    @Test fun identifiesRepeatedTrimesterIndexFiles() {
        assertEquals(ExportDuplicateKeys.key("Index_Trimestre_1.pdf"),
            ExportDuplicateKeys.key("Index_Trimestre_1 (1).pdf"))
        assertEquals(ExportDuplicateKeys.key("Index_Trimestre_1.pdf"),
            ExportDuplicateKeys.key("Index_Trimestre_1_revision_2.pdf"))
    }
}
