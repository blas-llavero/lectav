package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class GenerationSelectionPolicyTest {
    private val unit=TopicPlan("unit-1","Fraccions",3,"teacher",
        trimester=1,sessionTitles=listOf("Introducció","Operacions","Pràctica"))

    @Test fun oldCoursesDefaultToAllSessionsSelected() {
        assertEquals(listOf(1,2,3),
            GenerationSelectionPolicy.chosenSessions(unit) { true })
    }

    @Test fun manualGenerationCanTargetJustOneSession() {
        val result=GenerationSelectionPolicy.pendingTypes(unit,
            listOf("lesson","exercise","solutions"),
            selected={ it==2 },
            exists={ _,_ ->false })
        assertEquals(listOf(2 to "lesson",2 to "exercise",2 to "solutions"),result)
    }

    @Test fun automaticGenerationHonorsOneSelectedUnitAndExistingFiles() {
        val another=TopicPlan("unit-2","Nombres",2,"teacher")
        assertEquals(listOf(1,2),
            GenerationSelectionPolicy.chosenSessions(unit) { it!=3 })
        assertTrue(GenerationSelectionPolicy.chosenSessions(another) { false }.isEmpty())
        val result=GenerationSelectionPolicy.pendingTypes(unit,
            listOf("lesson","exercise"),{ it!=3 },{ n,kind ->
                n==1 && kind=="lesson"
            })
        assertEquals(listOf(1 to "exercise",2 to "lesson",2 to "exercise"),result)
    }

    @Test fun clearedSelectionNeverGeneratesAnyMaterial() {
        assertTrue(GenerationSelectionPolicy.pendingTypes(unit,
            listOf("lesson","exercise"),{false},{_,_->false}).isEmpty())
    }
}
