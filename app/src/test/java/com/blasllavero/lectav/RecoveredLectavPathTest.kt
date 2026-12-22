package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class RecoveredLectavPathTest {
    @Test fun recoversCatalanExportedSessionAndMaterialType() {
        val root=listOf("Download","Lectav","ESO","3er","matematiques",
            "Trimestre_1","UD2","Session_09")
        val item=RecoveredLectavPath.parse(root,
            "U02_S09_Operacions_combinades_amb_fraccions_Teoria.pdf")
        assertNotNull(item)
        assertEquals("eso",item!!.pathway)
        assertEquals("eso3",item.course)
        assertEquals("matematiques",item.subjectFolder)
        assertEquals(1,item.term)
        assertEquals(2,item.unitNumber)
        assertEquals(9,item.sessionNumber)
        assertEquals("lesson",item.materialType)
        assertEquals("Operacions combinades amb fraccions",item.sessionTitle)
    }

    @Test fun recoversLegacyAndLocalizedPathsWithMedia() {
        val old=listOf("Download","Lectav","ESO","eso3","matematiques",
            "Trimester_2","UD3","Session_01")
        assertEquals("audio",RecoveredLectavPath.parse(
            old,"U03_S01_Exemple_Audio.wav")?.materialType)
        assertEquals("video",RecoveredLectavPath.parse(
            old,"U03_S01_Exemple_Avatar.mp4")?.materialType)
        assertEquals("solutions",RecoveredLectavPath.parse(
            old,"U03_S01_Exemple_Solucions.pdf")?.materialType)
        assertEquals(2,RecoveredLectavPath.parse(
            old,"U03_S01_Exemple_Audio.wav")?.term)
    }

    @Test fun androidDuplicateSuffixStillRecognizesTheoryAndCleanSessionTitle() {
        val root=listOf("Download","Lectav","ESO","3er","matematiques",
            "Trimestre_1","UD1","Session_01")
        val parsed=RecoveredLectavPath.parse(root,
            "U01_S01_Dels_nombres_enters_als_nombres_racionals_Teoria (1).pdf")
        assertEquals("lesson",parsed?.materialType)
        assertEquals("Dels nombres enters als nombres racionals",parsed?.sessionTitle)
    }

    @Test fun identifiesTermIndexAndBatxMaterials() {
        val root=listOf("Download","Lectav","Batxillerat","1er","fisica","Trimestre_3")
        val index=RecoveredLectavPath.parse(root,"Index_Trimestre_3.pdf")
        assertEquals("index",index?.materialType)
        assertEquals("batx1",index?.course)
        assertNull(index?.unitNumber)
        val session=RecoveredLectavPath.parse(root+listOf("UD1","Session_02"),
            "U01_S02_Cinematica_Exercicis.pdf")
        assertEquals("exercise",session?.materialType)
        assertEquals(2,session?.sessionNumber)
    }

    @Test fun recoversRegionalFpCourseWithoutMixingCountries() {
        val folders=listOf("Download","Lectav","US","US-CA","cfgm",
            "course_a","mod_a","Trimestre_1","UD1","Session_02")
        val item=RecoveredLectavPath.parse(folders,
            "U01_S02_Introduccio_a_les_xarxes_Teoria.pdf")
        assertNotNull(item)
        assertEquals("US",item!!.countryCode)
        assertEquals("US-CA",item.regionCode)
        assertEquals("cfgm",item.pathway)
        assertEquals("course_a",item.course)
        assertEquals("mod_a",item.subjectFolder)
        assertEquals(2,item.sessionNumber)
    }

    @Test fun recoversCatalanMiddleGradeWithoutRegionPrefix() {
        val folders=listOf("Download","Lectav","cfgm","ic10",
            "example_1","Trimestre_2","UD1","Session_03")
        val item=RecoveredLectavPath.parse(folders,
            "U01_S03_Muntatge_dequips_Exercicis.pdf")
        assertEquals("ES-CT",item?.regionCode)
        assertEquals("cfgm",item?.pathway)
        assertEquals("exercise",item?.materialType)
    }

    @Test fun rejectsUnrelatedFoldersAndMismatchedFiles() {
        assertNull(RecoveredLectavPath.parse(
            listOf("Photos","Vacation"),"any.pdf"))
        assertNull(RecoveredLectavPath.parse(
            listOf("Download","Lectav","ESO","3er","matematiques",
                "Trimestre_1","UD1","Session_01"),"readme.txt"))
        assertNull(RecoveredLectavPath.parse(
            listOf("Download","Lectav","ESO","3er","matematiques",
                "Trimestre_1","UD1","Session_01"),"U01_S01_Audio.mp4"))
    }
}
