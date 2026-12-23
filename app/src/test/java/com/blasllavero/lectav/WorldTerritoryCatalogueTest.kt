package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test
import java.io.File

class WorldTerritoryCatalogueTest {
    private fun snapshot():Map<String,Pair<String,List<TerritoryArea>>> {
        val locations=listOf(
            File("src/main/assets/geo/country-regions.json"),
            File("app/src/main/assets/geo/country-regions.json"))
        val source=locations.firstOrNull { it.isFile }
            ?:error("The offline world territory catalogue is not bundled.")
        return WorldTerritoryCatalogue.loadFromJson(source.readText(Charsets.UTF_8))
    }

    @Test fun allCountriesAndRegionOptionsAvailableOffline() {
        val data=snapshot()
        assertTrue("World country dataset incomplete",data.size>=249)
        assertTrue(data.values.sumOf { it.second.size }>=4_000)
        assertTrue(data.containsKey("ES"))
        assertTrue(data.containsKey("DE"))
        assertTrue(data.containsKey("JP"))
        assertTrue(data.containsKey("BR"))
        assertTrue(data.containsKey("NZ"))
        assertTrue(data.containsKey("US"))
    }

    @Test fun spainPickerUsesOnlyAutonomousCommunitiesAndAutonomousCities() {
        val regions=snapshot().getValue("ES").second
        assertEquals(19,regions.size)
        assertEquals("Catalunya",regions.first { it.code=="ES-CT" }.name)
        assertEquals("Comunitat de Madrid",
            regions.first { it.code=="ES-MD" }.name)
        assertTrue(regions.any { it.code=="ES-CE" })
        assertTrue(regions.any { it.code=="ES-ML" })
        assertFalse("Do not show provinces as autonomous communities",
            regions.any { it.code=="ES-T" })
    }

    @Test fun britishConstituentCountriesAndUsStatesKeepStableCodes() {
        val data=snapshot()
        assertTrue(data.getValue("GB").second.any { it.code=="GB-ENG" })
        assertTrue(data.getValue("GB").second.any { it.code=="GB-SCT" })
        assertTrue(data.getValue("US").second.any {
            it.code=="US-CA" && it.name=="California" })
    }

    @Test fun manualCodeCanUpdateCountryPickerWithoutApiLookup() {
        assertEquals("ES",WorldTerritoryCatalogue.countryFromArea("es-ct"))
        assertEquals("US",WorldTerritoryCatalogue.countryFromArea("US-NY"))
        assertEquals(null,WorldTerritoryCatalogue.countryFromArea("invalid"))
        assertEquals("ES",WorldTerritoryCatalogue.cleanedCountry("es"))
        assertTrue(WorldTerritoryCatalogue.matches("catà", "Catalunya", "ES-CT"))
        assertTrue(WorldTerritoryCatalogue.matches("es-ct", "Catalunya", "ES-CT"))
        assertTrue(WorldTerritoryCatalogue.matches("madrid", "Comunitat de Madrid", "ES-MD"))
    }
}
