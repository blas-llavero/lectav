package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class CountryLanguageTest {
    @Test fun changesOnlyForAnotherCountryWithKnownLanguage() {
        assertNull(CountryLanguage.change("ES","ES"))
        assertNull(CountryLanguage.change("ES","AQ"))
        assertNull(CountryLanguage.change("ES","ZZ"))
        for((country,code) in mapOf("ES" to "es","AD" to "ca","BR" to "pt","FR" to "fr",
            "IT" to "it","JP" to "ja","DE" to "de","PL" to "pl","TW" to "zh-Hant")) {
            assertEquals(code,CountryLanguage.change("US",country))
            assertEquals(code,AppLanguageSupport.resolveContentLanguageCode(code,"en"))
        }
        assertEquals("ca",AppLanguageSupport.resolveContentLanguageCode("interface","ca"))
    }

    @Test fun everyPopulatedTerritoryHasASelectableLanguage() {
        val countries=WorldTerritoryCatalogue.loadFromJson(
            java.io.File("src/main/assets/geo/country-regions.json").readText())
        for(country in countries.keys - setOf("AQ","HM")) {
            val code=CountryLanguage.change("",country)
            assertTrue(country,code!=null && code in AppLanguageSupport.contentNames)
        }
    }
}
