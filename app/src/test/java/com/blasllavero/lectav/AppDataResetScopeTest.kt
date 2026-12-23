package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class AppDataResetScopeTest {
    @Test fun optionsOnlyKeepsVisibleMaterialsAndSavedCourseBookMarks() {
        val scope=AppResetMode.OPTIONS_ONLY
        assertTrue(scope.clearsOptions)
        assertFalse(scope.clearsVisibleContent)
        assertFalse(scope.clearsCurriculumCache)
        assertFalse(scope.clearsSavedCourses)
    }

    @Test fun contentOnlyPreservesPreferencesCourseListAndAnnualCache() {
        val scope=AppResetMode.CONTENT_ONLY
        assertTrue(scope.clearsVisibleContent)
        assertFalse(scope.clearsOptions)
        assertFalse(scope.clearsCurriculumCache)
        assertFalse(scope.clearsSavedCourses)
    }

    @Test fun fullInAppResetClearsOptionsContentCataloguesAndBookmarks() {
        val scope=AppResetMode.EVERYTHING
        assertTrue(scope.clearsVisibleContent)
        assertTrue(scope.clearsOptions)
        assertTrue(scope.clearsCurriculumCache)
        assertTrue(scope.clearsSavedCourses)
    }
}
