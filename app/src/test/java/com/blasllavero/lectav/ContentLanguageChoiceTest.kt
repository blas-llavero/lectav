package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class ContentLanguageChoiceTest {
    @Test fun explicitCatalanOverridesEnglishInterface() {
        assertEquals("ca",
            AppLanguageSupport.resolveContentLanguageCode("ca","en"))
    }

    @Test fun changingInterfaceDoesNotChangeExplicitCourseLanguage() {
        assertEquals("ca",
            AppLanguageSupport.resolveContentLanguageCode("ca","es"))
        assertEquals("ca",
            AppLanguageSupport.resolveContentLanguageCode("ca","en"))
    }

    @Test fun legacyInstallationStillFollowsInterfaceUnlessUserChoosesOtherwise() {
        assertEquals("en",
            AppLanguageSupport.resolveContentLanguageCode("interface","en"))
        assertEquals("es",
            AppLanguageSupport.resolveContentLanguageCode(null,"es"))
    }

    @Test fun unsupportedLanguageFallsBackSafely() {
        assertEquals("de",
            AppLanguageSupport.resolveContentLanguageCode("xx","de"))
        assertEquals("en",
            AppLanguageSupport.resolveContentLanguageCode("xx","yy"))
    }
}
