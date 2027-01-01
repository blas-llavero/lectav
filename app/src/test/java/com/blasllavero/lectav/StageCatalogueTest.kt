package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class StageCatalogueTest {
    @Test fun noHeldProgrammesInLocalOrPackagedCatalogue() {
        for(country in listOf("ES","FR","GB"))
            for(stage in supportedStages)
                assertTrue(StageCatalogue.local(country,"",stage).isEmpty())
        val root=org.json.JSONObject(java.io.File("build/reviewedAssets/territories.json").readText())
        assertEquals(setOf("ES","ES-CT","FR"),root.keys().asSequence().toSet())
        val pack=TerritoryPacks.parse(root.getJSONObject("ES"))
        val courses=pack.programmes
        assertEquals(listOf("es-ei-ciclo-1","es-ei-ciclo-2","es-ep-ciclo-1",
            "es-ep-ciclo-2","es-ep-ciclo-3","es-eso-1-3","es-eso-4","es-eso-etapa",
            "es-fp-ga","es-fp-ci","es-fp-ad","es-fp-af",
            "es-fp-smr","es-fp-asir","es-fp-dam","es-fp-daw",
            "es-fp-ac","es-fp-mp","es-fp-tl","es-fp-gvec",
            "es-ifc-c-001-3b","es-ifc-c-002-3b","es-ifc-c-003-3b","es-ifc-c-001-4b","es-ifc-c-002-4b","es-ifc-c-003-4b",
            "es-ifc-c-001-5b","es-ifc-c-002-5b","es-ifc-c-003-5b","es-ifc-c-004-5b",
            "es-ifc-c-005-5b","es-ifc-c-006-5b","es-ifc-c-007-5b","es-ifc-c-008-5b",
            "es-adg-c-001-3b","es-adg-c-002-3b","es-adg-c-003-3b","es-adg-c-004-3b",
            "es-adg-c-001-4b","es-adg-c-002-4b","es-adg-c-003-4b","es-adg-c-001-5b",
            "es-adg-c-002-5b","es-adg-c-003-5b","es-adg-c-004-5b","es-adg-c-005-5b",
            "es-aga-c-001-3b","es-aga-c-002-3b","es-aga-c-003-3b","es-aga-c-004-3b",
            "es-aga-c-005-3b","es-aga-c-006-3b","es-aga-c-007-3b","es-aga-c-001-4b",
            "es-aga-c-002-4b","es-aga-c-003-4b","es-aga-c-004-4b","es-aga-c-005-4b",
            "es-aga-c-006-4b","es-aga-c-007-4b","es-aga-c-008-4b","es-aga-c-009-4b",
            "es-aga-c-001-5b","es-aga-c-002-5b","es-aga-c-003-5b","es-aga-c-004-5b",
            "es-aga-c-005-5b","es-aga-c-006-5b","es-aga-c-007-5b","es-aga-c-008-5b",
            "es-aga-c-009-5b",
            "es-com-c-001-3b",
            "es-com-c-002-3b",
            "es-com-c-003-3b",
            "es-com-c-001-4b",
            "es-com-c-002-4b",
            "es-com-c-003-4b",
            "es-com-c-004-4b",
            "es-com-c-005-4b",
            "es-com-c-006-4b",
            "es-com-c-001-5b",
            "es-com-c-002-5b",
            "es-com-c-003-5b",
            "es-com-c-004-5b",
            "es-com-c-005-5b",
            "es-com-c-006-5b",
            "es-com-c-007-5b",
            "es-com-c-008-5b",
            "es-com-c-009-5b",
            "es-com-c-010-5b",
            "es-com-c-011-5b",
            "es-com-c-012-5b",
            "es-com-c-013-5b",
            "es-mam-c-001-3b",
            "es-mam-c-002-3b",
            "es-mam-c-001-4b",
            "es-mam-c-002-4b",
            "es-mam-c-003-4b",
            "es-mam-c-004-4b",
            "es-mam-c-005-4b",
            "es-mam-c-006-4b",
            "es-mam-c-001-5b",
            "es-mam-c-002-5b",
            "es-afd-c-001-3b",
            "es-afd-c-002-3b",
            "es-afd-c-001-4b",
            "es-afd-c-002-4b",
            "es-afd-c-003-4b",
            "es-afd-c-004-4b",
            "es-afd-c-005-4b",
            "es-afd-c-006-4b",
            "es-map-c-001-3b",
            "es-map-c-002-3b",
            "es-map-c-001-4b",
            "es-map-c-002-4b",
            "es-map-c-003-4b",
            "es-map-c-004-4b",
            "es-map-c-005-4b",
            "es-map-c-006-4b",
            "es-map-c-007-4b",
            "es-map-c-008-4b",
            "es-map-c-009-4b",
            "es-map-c-010-4b",
            "es-map-c-011-4b",
            "es-map-c-012-4b",
            "es-map-c-013-4b",
            "es-map-c-001-5b",
            "es-map-c-002-5b",
            "es-map-c-003-5b",
            "es-map-c-004-5b",
            "es-map-c-005-5b",
            "es-map-c-006-5b",
            "es-map-c-007-5b",
            "es-map-c-008-5b",
            "es-eoc-c-001-3b",
            "es-eoc-c-002-3b",
            "es-eoc-c-001-4b",
            "es-eoc-c-002-4b",
            "es-eoc-c-003-4b",
            "es-eoc-c-004-4b",
            "es-eoc-c-005-4b",
            "es-eoc-c-006-4b",
            "es-eoc-c-007-4b",
            "es-eoc-c-008-4b",
            "es-eoc-c-001-5b",
            "es-eoc-c-002-5b",
            "es-eoc-c-003-5b",
            "es-eoc-c-004-5b",
            "es-eoc-c-005-5b",
            "es-eoc-c-006-5b",
            "es-eoc-c-007-5b",
            "es-eoc-c-008-5b",
            "es-ele-c-001-3b",
            "es-ele-c-002-3b",
            "es-ele-c-001-4b",
            "es-ele-c-002-4b",
            "es-ele-c-003-4b",
            "es-ele-c-004-4b",
            "es-ele-c-001-5b",
            "es-ele-c-002-5b",
            "es-ele-c-003-5b",
            "es-ele-c-004-5b",
            "es-ele-c-005-5b",
            "es-ele-c-006-5b",
            "es-ele-c-007-5b",
            "es-ele-c-008-5b",
            "es-ele-c-009-5b",
            "es-ele-c-010-5b",
            "es-ele-c-011-5b",
            "es-ena-c-001-4b",
            "es-ena-c-002-4b",
            "es-ena-c-001-5b",
            "es-ena-c-002-5b",
            "es-ena-c-003-5b",
            "es-ena-c-004-5b",
            "es-ena-c-005-5b",
            "es-ena-c-006-5b",
            "es-ena-c-007-5b",
            "es-ena-c-008-5b",
            "es-iex-c-001-4b",
            "es-iex-c-002-4b",
            "es-iex-c-003-4b",
            "es-iex-c-004-4b",
            "es-iex-c-005-4b",
            "es-iex-c-006-4b",
            "es-ina-c-001-3b","es-ina-c-002-3b","es-ina-c-003-3b","es-ina-c-001-4b","es-ina-c-002-4b",
            "es-ina-c-003-4b","es-ina-c-004-4b","es-ina-c-005-4b","es-ina-c-001-5b","es-ina-c-002-5b",
            "es-ina-c-003-5b","es-ina-c-004-5b","es-ina-c-005-5b","es-ina-c-006-5b","es-ina-c-007-5b",
            "es-ina-c-008-5b","es-sea-c-001-5b","es-sea-c-002-5b","es-sea-c-003-5b","es-sea-c-004-5b",
            "es-sea-c-005-5b","es-sea-c-006-5b","es-sea-c-007-5b","es-sea-c-008-5b","es-sea-c-009-5b",
            "es-tcp-c-001-3b","es-tcp-c-002-3b","es-tcp-c-003-3b","es-tcp-c-004-3b","es-tcp-c-001-4b",
            "es-tcp-c-002-4b","es-tcp-c-003-4b","es-tcp-c-004-4b","es-tcp-c-005-4b","es-tcp-c-006-4b",
            "es-tcp-c-007-4b","es-tcp-c-001-5b","es-tcp-c-002-5b","es-tcp-c-003-5b","es-tcp-c-004-5b",
            "es-tcp-c-005-5b","es-tcp-c-006-5b","es-tcp-c-007-5b","es-tcp-c-008-5b","es-tmv-c-001-3b",
            "es-tmv-c-002-3b","es-tmv-c-003-3b","es-tmv-c-004-3b","es-tmv-c-005-3b","es-tmv-c-001-4b",
            "es-tmv-c-002-4b","es-tmv-c-003-4b","es-tmv-c-004-4b","es-tmv-c-005-4b","es-tmv-c-006-4b",
            "es-tmv-c-007-4b","es-tmv-c-008-4b","es-tmv-c-009-4b","es-tmv-c-010-4b","es-tmv-c-011-4b",
            "es-tmv-c-012-4b","es-tmv-c-013-4b","es-tmv-c-014-4b","es-tmv-c-001-5b","es-tmv-c-002-5b",
            "es-hot-c-001-3b","es-hot-c-002-3b","es-hot-c-003-3b","es-hot-c-004-3b","es-hot-c-005-3b",
            "es-hot-c-006-3b","es-hot-c-007-3b","es-hot-c-001-4b","es-hot-c-002-4b","es-hot-c-003-4b",
            "es-hot-c-004-4b","es-hot-c-005-4b","es-hot-c-006-4b","es-hot-c-001-5b","es-hot-c-002-5b",
            "es-hot-c-003-5b","es-hot-c-004-5b","es-hot-c-005-5b","es-hot-c-006-5b","es-hot-c-007-5b",
            "es-hot-c-008-5b","es-hot-c-009-5b","es-hot-c-010-5b","es-hot-c-011-5b","es-hot-c-012-5b",
            "es-hot-c-013-5b","es-hot-c-014-5b","es-hot-c-015-5b","es-hot-c-016-5b","es-aga-c-011-4b","es-imp-c-012-5b","es-aga-c-010-5b"),courses.map { it.id })
        assertEquals(listOf(3,4,7,7,8,11,17,1,15,16,15,16,14,16,16,15,16,16,15,16,
            3,3,3,3,5,3,3,4,5,5,4,4,6,5,
            4,4,4,3,5,5,3,6,6,5,5,5,
            4,5,3,4,4,3,3,9,6,4,6,4,5,3,3,3,6,4,6,6,4,5,4,4,5,
            4,5,4,5,5,4,4,5,6,5,6,6,4,5,5,5,5,6,5,5,6,6,
            4,4,5,5,6,5,5,5,5,5,
            5,4,5,5,6,6,5,6,5,4,5,4,5,6,6,6,4,5,5,4,8,6,5,6,7,7,5,5,6,7,6,
            4,4,6,5,6,4,6,5,5,5,6,7,5,4,5,6,6,4,3,3,5,4,4,3,6,4,4,6,4,4,5,7,5,5,3,
            7,4,5,5,6,3,3,3,3,7,6,5,3,5,4,3,
            3,4,3,5,5,4,4,4,3,4,6,3,4,4,7,4,5,5,4,7,5,4,4,4,6,5,5,5,5,6,5,7,5,5,6,5,5,5,5,5,5,5,5,6,4,4,4,4,3,3,5,4,5,4,6,6,6,4,3,4,6,6,6,6,6,
            4,5,4,4,6,3,4,4,5,4,5,6,5,5,6,6,5,6,6,6,7,7,6,5,6,6,8,6,7,6,6,7),courses.map { it.subjects.size })
        assertEquals(listOf(0,0,1030,1035,1085),courses.take(5).map { p ->
            p.subjects.sumOf { it.schedule!!.hours }
        })
        val selected=courses.single { it.pathway=="primaria" && it.id=="es-ep-ciclo-2" }
        val maths=selected.subjects.single { it.id=="ep-7" }
        assertEquals("Matemáticas",maths.name)
        assertEquals(185,maths.schedule!!.hours)
        val (june,earlier)=courses.filter { it.pathway=="cert" }.partition { it.id in setOf("es-imp-c-012-5b","es-aga-c-010-5b") }
        assertEquals(listOf(510,690),june.map { c -> c.subjects.sumOf { it.schedule!!.hours } })
        assertEquals(listOf("1422 1423 1424 1761 1789 1782","1776 1777 1778 1779 1780 1781 1782"),june.map { c -> c.subjects.joinToString(" ") { it.id } })
        val (updated,previous)=earlier.partition { it.id in setOf("es-hot-c-016-5b","es-aga-c-011-4b") }
        assertEquals(listOf(860,530),updated.map { c -> c.subjects.sumOf { it.schedule!!.hours } })
        assertEquals(listOf("1714 1715 1716 0171 0020 0179 1782","1793 1794 1795 1796 1797 1782"),updated.map { c -> c.subjects.joinToString(" ") { it.id } })
        assertEquals(100,updated.first().subjects.single { it.id=="0171" }.schedule!!.hours)
        val (hot,older)=previous.partition { it.id.startsWith("es-hot-c-") }
        checkHospitality(hot.map { c -> c.id+" "+c.subjects.joinToString(" ") { it.id } })
        assertTrue(hot.dropLast(1).flatMap { it.subjects }.all { it.schedule!!.hours==0 })
        assertEquals(listOf(200,150,160,60,70,30),hot.last().subjects.map { it.schedule!!.hours })
        assertEquals(670,hot.last().subjects.sumOf { it.schedule!!.hours })
        val (rd211,priorCertificates)=older.partition {
            it.id.split("-")[1] in setOf("ina","sea","tcp","tmv")
        }
        checkRd211(rd211.map { c -> c.id+" "+c.subjects.joinToString(" ") { it.id } })
        assertTrue(rd211.flatMap { it.subjects }.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        val (technical,rest)=priorCertificates.partition {
            it.id.split("-")[1] in setOf("eoc","ele","ena","iex")
        }
        checkTechnicalCertificates(technical.map { c -> c.subjects.map { it.id } })
        assertTrue(technical.flatMap { it.subjects }.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        val (seaSport,previousCerts)=rest.partition {
            it.id.startsWith("es-afd-c-") || it.id.startsWith("es-map-c-")
        }
        val newModules=seaSport.flatMap { it.subjects }
        assertEquals(169,newModules.size)
        assertEquals(86,newModules.map { it.id }.distinct().size)
        assertTrue(newModules.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        assertEquals(listOf(
            "3148 3149 3150 3151 1782","3003 3004 3005 1782","1319 1320 1321 1322 1782",
            "1323 1324 1325 1326 1782","1325 1327 1328 1329 0020 1782","1328 1329 1333 1337 1339 1782",
            "1328 1329 1334 1337 1782","1328 1329 1336 1337 1338 1782",
            "3138 3141 3139 3143 1782","3142 3140 3143 1782","0703 0704 0707 0706 1782",
            "0703 0709 0706 1782","0703 0705 0708 0706 1782","1172 1177 0156 1032 1033 1782",
            "1173 1174 0156 1032 1033 1782","1175 1176 0156 1032 1033 1782","0758 0759 0763 1782",
            "0758 0760 0761 0763 1782","0758 0762 0763 1248 1782","0763 0764 0765 1782",
            "1027 1030 0156 1032 1033 1035 1036 1782","1029 0156 1032 1033 1034 1782","1028 0156 1032 1033 1782",
            "1015 1016 1019 1021 1020 1782","1015 1017 1018 1020 1021 1019 1782",
            "0798 0799 0800 0179 0802 0803 1782","0800 0179 0802 0805 1782","0800 0179 0802 0804 1782",
            "1308 1314 0179 0800 0802 1782","1309 1310 1313 0179 0800 0802 1782","1311 1312 0179 0800 0802 1782"),
            seaSport.map { it.subjects.joinToString(" ") { m -> m.id } })
        assertTrue(seaSport.single { it.id=="es-map-c-005-5b" }.subjects.none { it.id in setOf("0798","0799") })
        val (commerce,others)=previousCerts.partition { it.id.startsWith("es-com-c-") }
        val cm=commerce.flatMap { it.subjects }
        assertEquals(111,cm.size)
        assertEquals(54,cm.map { it.id }.distinct().size)
        assertTrue(cm.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") && it.id!="1233" })
        assertEquals(listOf("es-com-c-005-4b","es-com-c-006-4b"),
            commerce.filter { c -> c.subjects.any { it.id=="1614" } }.map { it.id })
        assertEquals(listOf(
            "3001 3002 3070 1782","3001 3002 3005 3006 1782","3001 3002 3069 1782",
            "1227 1229 1228 1235 1782","1230 1231 1232 1235 1782","0156 1234 1235 1782",
            "1606 1613 1615 1782","1610 1611 1612 1614 1782","0156 1608 1609 1613 1614 1782",
            "0930 0931 1010 1011 1782","0930 0931 1007 1008 1009 1782","0179 0623 0931 1109 1110 1782",
            "0621 0624 0629 1782","0179 0622 0627 0629 1782","0621 0623 0624 0628 1782",
            "0621 0622 0625 0626 1782","0926 0927 0929 0930 1782","0623 0625 0626 0927 0931 1782",
            "0928 0929 0930 1010 1782","0179 0627 0825 0826 1782","0179 0622 0623 0625 0827 1782",
            "0179 0822 0823 0824 0827 1782"),commerce.map { it.subjects.joinToString(" ") { m -> m.id } })
        val (wood,remaining)=others.partition { it.id.startsWith("es-mam-c-") }
        val woodModules=wood.flatMap { it.subjects }
        assertEquals(49,woodModules.size)
        assertEquals(32,woodModules.map { it.id }.distinct().size)
        assertTrue(woodModules.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        assertTrue(wood.all { it.name.startsWith("MAM_C_") && it.subjects.count { m -> m.id=="1782" }==1 })
        assertEquals(listOf(
            "3074 3075 3076 1782", "3077 3078 3005 1782",
            "0540 0541 0544 0545 1782", "0538 0542 0546 0547 1782",
            "0540 0542 0778 0780 0781 1782", "0541 0542 0778 0779 1782",
            "0538 1637 1638 1639 1782", "0538 1640 1641 1643 1782",
            "0984 0986 0989 0990 1782", "0985 0987 0988 0990 1782"),
            wood.map { it.subjects.joinToString(" ") { m -> m.id } })
        val (agrarian,otherCerts)=remaining.partition { it.id.startsWith("es-aga-c-") }
        assertEquals(25,agrarian.size)
        assertTrue(agrarian.all { it.name.startsWith("AGA_C_") && it.subjects.count { m -> m.id=="1782" }==1 })
        val agaModules=agrarian.flatMap { it.subjects }
        assertEquals(113,agaModules.size)
        assertEquals(67,agaModules.map { it.id }.distinct().size)
        assertTrue(agaModules.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        assertEquals(listOf(
            "3050 3051 3053 1782",
            "3050 3051 3055 3056 1782",
            "3054 3057 1782",
            "3051 3052 3111 1782",
            "3113 3114 3115 1782",
            "3119 3121 1782",
            "3118 3120 1782",
            "0404 0406 0407 0408 0409 0410 0412 0413 1782",
            "0405 0407 0408 0411 0413 1782",
            "0404 0408 0578 1782",
            "0404 0408 0407 0576 0577 1782",
            "0579 0580 0581 1782",
            "0832 0833 0836 0837 1782",
            "0404 0835 1782",
            "0409 0479 1782",
            "0834 0838 1782",
            "0690 0697 0693 0698 0694 1782",
            "0690 0691 0692 1782",
            "0692 0693 0694 0695 0696 1782",
            "0693 0694 0810 0814 0816 1782",
            "0811 0690 0692 1782",
            "0812 0813 0815 0790 1782",
            "1274 1275 1278 1782",
            "1276 1277 1278 1782",
            "1279 1280 1281 1282 1782"),agrarian.map { it.subjects.joinToString(" ") { m -> m.id } })
        val (admin,certificates)=otherCerts.partition { it.id.startsWith("es-adg-c-") }
        assertEquals(12,admin.size)
        assertTrue(admin.all { it.name.startsWith("ADG_C_") && it.subjects.count { m -> m.id=="1782" }==1 })
        val adgModules=admin.flatMap { it.subjects }
        assertEquals(55,adgModules.size)
        assertEquals(12,admin.map { c -> c.subjects.map { it.id }.toSet() }.distinct().size)
        assertEquals(30,adgModules.map { it.id }.distinct().size)
        assertTrue(adgModules.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        assertEquals(5,adgModules.count { it.id=="0649" && it.name.endsWith("Ofimática y proceso de la información") })
        assertEquals(listOf(
            "3001 3002 3004 1782",
            "3002 3003 3004 1782",
            "3001 3005 3006 1782",
            "3030 3031 1782",
            "0437 0438 0440 0156 1782",
            "0440 0441 0443 0448 1782",
            "0440 0442 1782",
            "0648 0649 0651 0663 0179 1782",
            "0649 0179 0180 0661 0662 1782",
            "0647 0649 0650 0651 1782",
            "0647 0648 0649 0652 1782",
            "0647 0649 0653 0654 1782"),admin.map { it.subjects.joinToString(" ") { m -> m.id } })
        assertEquals(14,certificates.size)
        assertTrue(certificates.all { it.id.startsWith("es-ifc-c-") && it.name.startsWith("IFC_C_") })
        assertTrue(certificates.all { it.subjects.count { m -> m.id=="1782" }==1 })
        val modules=certificates.flatMap { it.subjects }
        assertEquals(56,modules.size)
        assertEquals(34,modules.map { it.id }.distinct().size)
        assertTrue(modules.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        val expected=listOf(
            "3015 3029 1782",
            "3016 3030 1782",
            "3016 3029 1782",
            "0221 0222 1782",
            "0224 0225 0226 0227 1782",
            "0223 0228 1782",
            "0372 0377 1782",
            "0370 0375 0378 1782",
            "0369 0371 0374 0376 1782",
            "0484 0485 0486 0491 1782",
            "0484 0485 0488 1782",
            "0483 0485 0490 1782",
            "0373 0485 0612 0614 0615 1782",
            "0483 0484 0485 0613 1782")
        assertEquals(expected,certificates.map { it.subjects.joinToString(" ") { m -> m.id } })
        val eso=courses.filter { it.pathway=="eso" }
        val first=eso.single { it.id=="es-eso-1-3" }.subjects
        assertEquals(1840,first.sumOf { it.schedule!!.hours })
        assertEquals(260,first.single { it.name=="Matemáticas" }.schedule!!.hours)
        val fourth=eso.single { it.id=="es-eso-4" }.subjects
        val options=fourth.filter { it.name.endsWith("(elegir 3 de 10)") }
        assertEquals(10,options.size)
        assertTrue(options.all { it.schedule!!.hours==65 })
        val alternatives=fourth.filter { it.id.startsWith("eso-mat-") }
        assertEquals(setOf("eso-mat-a","eso-mat-b"),alternatives.map { it.id }.toSet())
        for (math in alternatives) {
            val plan=(fourth-options-alternatives)+math+options.take(3)
            assertEquals(645,plan.sumOf { it.schedule!!.hours })
        }
        val values=eso.flatMap { it.subjects }.single { it.id=="eso-12" }
        assertEquals(35,values.schedule!!.hours)
        assertEquals(values,eso.single { it.id=="es-eso-etapa" }.subjects.single())
        val notices=java.io.File("build/reviewedAssets/catalogue-notices.txt").readText()
        for(p in courses) assertTrue(notices.contains(p.sourceUrl))
    }

    @Test fun catalanSelectionAndFallback() {
        val root=org.json.JSONObject(java.io.File("build/reviewedAssets/territories.json").readText())
        val packs=root.keys().asSequence().associateWith { TerritoryPacks.parse(root.getJSONObject(it)) }
        val national=packs.getValue("ES")
        assertSame(national,TerritoryPacks.select(packs,"ES","ES-MD"))
        assertNull(TerritoryPacks.select(packs,"GB","ES-CT"))
        val france=packs.getValue("FR")
        assertSame(france,TerritoryPacks.select(packs,"FR","ES-CT"))
        assertSame(france,TerritoryPacks.select(packs,"FR",""))
        assertEquals(listOf("fr-mat-ps","fr-mat-ms","fr-mat-gs","fr-elem-cp","fr-elem-ce1","fr-elem-ce2","fr-elem-cm1","fr-elem-cm2","fr-col-6e","fr-col-5e","fr-col-4e","fr-col-3e","fr-segpa-6e","fr-segpa-5e","fr-segpa-4e","fr-segpa-3e","fr-prepa-metiers-3e","fr-2de-gt","fr-1re-g","fr-tle-g","fr-sthr-2de","fr-sti2d-1re","fr-sti2d-tle","fr-st2s-1re","fr-st2s-tle","fr-stmg-1re","fr-stmg-tle","fr-stl-1re","fr-stl-tle","fr-std2a-1re","fr-std2a-tle","fr-sthr-1re","fr-sthr-tle","fr-s2tmd-1re","fr-s2tmd-tle"),france.programmes.map { it.id })
        assertEquals(listOf(6,6,6,6,6,6,7,7,8,11,11,11,7,8,8,8,8,10,18,18,10,9,8,9,8,9,8,9,8,9,8,9,8,9,8),france.programmes.map { it.subjects.size })
        assertTrue(france.programmes.all { it !in national.programmes })
        assertTrue(france.programmes.drop(3).take(5).all { it.pathway=="primaria" })
        val notices=java.io.File("build/reviewedAssets/catalogue-notices.txt").readText()
        val maternelle=france.programmes.take(3)
        assertTrue(maternelle.all { it.pathway=="infantil" && it.name.contains("24 h/semaine au total") && notices.contains(it.sourceUrl) })
        assertTrue(maternelle.all { c -> c.subjects.map { it.id } == listOf("fr-mat-langage","fr-mat-physique","fr-mat-arts","fr-mat-maths","fr-mat-temps-espace","fr-mat-monde") })
        assertTrue(maternelle.flatMap { it.subjects }.all { it.schedule!!.hours==0 })
        assertTrue(notices.contains("864 h/an"))
        val college=france.programmes.drop(8).take(4)
        assertTrue(college.all { it.pathway=="eso" && notices.contains(it.sourceUrl) })
        assertEquals(listOf(1500,1560,1560,1560),college.map { c ->
            c.subjects.sumOf { subject ->
                val time=subject.name.substringAfterLast(" · ").substringBefore("/semaine")
                time.substringBefore(" h").toInt()*60 + time.substringAfter(" h","").trim().ifEmpty { "0" }.toInt()
            }
        })
        assertEquals("fr-col-svt-pc",college.first().subjects.last().id)
        assertTrue(college.drop(1).all { c -> c.subjects.any { it.id=="fr-col-techno" } })
        val routes=france.programmes.drop(12).take(5)
        assertTrue(routes.all { it.pathway=="eso" && notices.contains(it.sourceUrl) })
        assertEquals(listOf(1500,1560,1680,1890,1800),routes.map { c ->
            c.subjects.sumOf { m ->
                val t=m.name.substringAfterLast(" · ").substringBefore("/semaine")
                t.substringBefore(" h").toInt()*60 + t.substringAfter(" h","").trim().ifEmpty { "0" }.toInt()
            }
        })
        assertEquals("fr-segpa-aides",routes[1].subjects.last().id)
        assertEquals("fr-pm-dec",routes.last().subjects.last().id)
        assertEquals(listOf(0,0,0,0,180),routes.map { c -> c.subjects.sumOf { it.schedule!!.hours } })
        val tech=france.programmes.drop(20)
        assertTrue(tech.all { it.pathway=="batx" && notices.contains(it.sourceUrl) })
        assertEquals(7,tech.map { it.sourceUrl }.distinct().size)
        for (c in tech) {
            assertEquals(18,c.subjects.single { it.id=="fr-tech-emc" }.schedule!!.hours)
            assertTrue(c.subjects.filterNot { it.id=="fr-tech-emc" }.all { it.schedule!!.hours==0 && it.name.endsWith("/semaine") })
        }
        assertTrue(tech.single { it.id=="fr-sti2d-tle" }.subjects.single { it.id=="fr-tech-2i2d" }.name.endsWith("12 h/semaine"))
        assertTrue(tech.single { it.id=="fr-stmg-tle" }.subjects.single { it.id=="fr-tech-msgn" }.name.endsWith("10 h/semaine"))
        val lycee=france.programmes.drop(17).take(3)
        assertTrue(lycee.all { it.pathway=="batx" && notices.contains(it.sourceUrl) })
        assertEquals(listOf(0,12,12),lycee.map { c -> c.subjects.count { it.id.startsWith("fr-ly-sp-") } })
        for (c in lycee) {
            assertEquals(18,c.subjects.single { it.id=="fr-ly-emc" }.schedule!!.hours)
            assertTrue(c.subjects.filterNot { it.id=="fr-ly-emc" }.all { it.schedule!!.hours==0 && it.name.endsWith("/semaine") })
        }
        assertTrue(lycee[1].subjects.single { it.id=="fr-ly-sc" }.name.contains("1 h 30"))
        assertTrue(lycee[2].subjects.single { it.id=="fr-ly-sp-si" }.name.contains("6 h + 2 h"))
        assertTrue(france.programmes.drop(3).take(9).flatMap { it.subjects }.all { it.schedule!!.hours==0 && it.name.endsWith("/semaine") })
        val all=TerritoryPacks.select(packs,"ES","ES-CT")!!.programmes
        val regional=packs.getValue("ES-CT").programmes
        val localStages=TerritoryPacks.select(packs,"ES","ES-CT")!!.stages
        assertEquals(1,localStages.count { it.id=="pfi" })
        assertTrue(TerritoryPacks.select(packs,"ES","ES-MD")!!.stages.none { it.id=="pfi" })
        assertTrue(TerritoryPacks.select(packs,"FR","ES-CT")!!.stages.none { it.id=="pfi" })
        assertEquals(1,localStages.count { it.id=="cfgb" })
        val basicFp=all.filter { it.pathway=="cfgb" }
        assertEquals(listOf("ct-gb-1","ct-gb-2","ct-gb-ef"),basicFp.map { it.id })
        assertTrue(basicFp.all { it in regional && it.sourceUrl.endsWith("CUR_FPGB.pdf#page=5") && notices.contains(it.sourceUrl) })
        assertTrue((national.programmes+france.programmes).none { it.pathway=="cfgb" })
        basicFp.take(2).forEach { course ->
            assertEquals(listOf("ccs","ca","tut").map { course.id+"-"+it },course.subjects.map { it.id })
            assertTrue(course.subjects.all { it.schedule!!.hours==0 })
            assertTrue(course.subjects.last().name.endsWith("no avaluable"))
        }
        assertEquals(66,basicFp.last().subjects.single().schedule!!.hours)
        assertTrue(basicFp.last().name.endsWith("conjunt del cicle"))
        val pfiBlocks=all.filter { it.pathway=="pfi" }
        assertEquals(2,pfiBlocks.size)
        val commonPfi=pfiBlocks.single { it.id=="ct-pfi-comu" }
        assertTrue(commonPfi in regional && commonPfi.sourceUrl.endsWith("CUR_PFI.pdf#page=5"))
        assertTrue(notices.contains(commonPfi.sourceUrl))
        assertEquals(listOf("ct-pfi-prl","ct-pfi-projecte"),commonPfi.subjects.map { it.id })
        assertEquals(listOf(30,25),commonPfi.subjects.map { it.schedule!!.hours })
        val pfi=pfiBlocks.single { it.id=="ct-pfi-general" }
        assertTrue(pfi in regional && pfi.id=="ct-pfi-general")
        assertTrue(pfi.sourceUrl.endsWith("CUR_PFI.pdf#page=6") && notices.contains(pfi.sourceUrl))
        assertEquals((1..4).map { "ct-pfi-general-$it" },pfi.subjects.map { it.id })
        assertEquals(listOf(110,45,110,50),pfi.subjects.map { it.schedule!!.hours })
        assertTrue((national.programmes+france.programmes).none { it.pathway=="pfi" })
        val adults=all.filter { it.pathway=="adults" }
        assertEquals(24,adults.size)
        val geso=adults.filter { it.id.startsWith("ct-cfa-geso-") }
        assertEquals(listOf("ct-cfa-geso-1","ct-cfa-geso-2"),geso.map { it.id })
        assertTrue(geso.all { it.sourceUrl.endsWith("#page=5") && it.subjects.single().id==it.id+"-bloc" })
        assertTrue(geso.all { it.subjects.single().schedule!!.hours==17*35 })
        assertTrue(geso.all { it.subjects.single().name.endsWith("17 mòduls trimestrals de 35 h") })
        assertEquals(22,adults.size-geso.size)
        val fi=adults.filter { it.id.startsWith("ct-cfa-fi-") }
        assertEquals(18,adults.size-fi.size-geso.size)
        assertEquals((1..4).map { "ct-cfa-fi-$it" },fi.map { it.id })
        assertEquals(listOf(280,210,210,280),fi.map { it.subjects.single().schedule!!.hours })
        assertTrue(fi.all { it.sourceUrl.endsWith("#page=15") && it.subjects.single().id==it.id+"-bloc" })
        assertTrue(fi.all { it.subjects.single().name.endsWith("35 setmanes") })
        assertTrue(national.programmes.none { it.pathway=="adults" })
        assertTrue(france.programmes.none { it.pathway=="adults" })
        assertTrue(adults.all { it in regional && notices.contains(it.sourceUrl) })
        assertEquals(7,adults.count { it.subjects.single().schedule!!.hours==105 })
        assertEquals(11,adults.count { it.subjects.single().schedule!!.hours==140 })
        assertTrue(adults.single { it.id=="ct-cfa-tic-2" }.subjects.single().name.contains("4 h/setm."))
        assertTrue(adults.single { it.id=="ct-cfa-fr-3" }.name.contains("A2.2"))
        assertTrue(adults.single { it.id=="ct-cfa-ca-3" }.name.contains("B1"))
        assertTrue(adults.none { it.id=="ct-cfa-tic-3" })
        val prep=all.single { it.id=="ct-prep-gs" }
        assertEquals("cfgs",prep.pathway)
        assertTrue(prep in regional && national.programmes.none { it.id==prep.id })
        assertEquals(15,prep.subjects.size)
        assertTrue(prep.subjects.all { it.schedule!!.hours==0 })
        assertEquals(14,prep.subjects.count { it.name.endsWith("3 h/setm.") })
        assertEquals(4,prep.subjects.count { it.name.contains("· comuna ·") })
        assertTrue(prep.subjects.single { it.id=="ct-ps-co-4" }.name.startsWith("Matemàtiques"))
        assertTrue(prep.subjects.single { it.id=="ct-ps-tut" }.name.endsWith("1 h/setm."))
        for ((key,count) in mapOf("a" to 3,"b" to 3,"c" to 3,"d" to 1)) {
            assertEquals(count,prep.subjects.count { it.id.startsWith("ct-ps-$key-") })
        }
        val shared=all.filter { it.id.startsWith("ct-ifc-") }
        assertEquals(listOf("ct-ifc-gm","ct-ifc-gs"),shared.map { it.id })
        assertEquals(listOf("cfgm","cfgs"),shared.map { it.pathway })
        val projects=all.filter { it.id.startsWith("ct-pi-") }
        assertEquals(12,projects.size)
        assertEquals(listOf("1713","0379","0492","0616","1713","0664","0657","1713","0828","1012","0630","0932"),
            projects.map { it.subjects.single().id })
        assertTrue(projects.all { it.name.contains("2n · només Projecte Intermodular") &&
            it.sourceUrl.endsWith("CUR_FP.pdf#page=6") && notices.contains(it.sourceUrl) &&
            it.subjects.single().schedule!!.hours==0 })
        assertTrue((national.programmes+france.programmes).none { it.id.startsWith("ct-pi-") })
        projects.forEach { project ->
            val baseTitle=national.programmes.single { it.id=="es-fp-"+project.id.removePrefix("ct-pi-") }
            assertEquals(baseTitle.pathway,project.pathway)
            assertTrue(baseTitle.subjects.any { it.id==project.subjects.single().id })
        }
        assertEquals(listOf(prep)+shared+projects,regional.filter { it.pathway=="cfgm" || it.pathway=="cfgs" })
        assertTrue((national.programmes+france.programmes).none { it.id.startsWith("ct-ifc-") })
        assertTrue(notices.contains("es-ct-vies-fp-ifc v2") && notices.contains("1709, RA2"))
        shared.forEachIndexed { index,c ->
            assertEquals("1709 · Itinerari personal per a l’ocupabilitat I · RA2 de PRL bàsica abans de l’estada · 1r curs",c.subjects.single { it.id=="1709" }.name)
            assertEquals(1,c.subjects.count { it.name.contains("RA2") })
            val ids=if(index==0) listOf("0156","1664") else listOf("0179","1665")
            assertEquals(ids+listOf("1708","1709","1710"),c.subjects.map { it.id })
            assertTrue(c.subjects.all { it.schedule!!.hours==0 })
            assertTrue(c.subjects[3].name.endsWith("1r curs") && c.subjects[4].name.endsWith("2n curs"))
            assertTrue(c.sourceUrl.endsWith("CUR_FP.pdf#page=5") && notices.contains(c.sourceUrl))
        }
        val certs=all.filter { it.pathway=="cert" }
        assertEquals(262,certs.size)
        assertEquals(262,certs.map { c -> c.subjects.map { it.id }.toSet() }.distinct().size)
        assertEquals(18,certs.count { it.id.startsWith("es-eoc-c-") })
        assertEquals(17,certs.count { it.id.startsWith("es-ele-c-") })
        assertEquals(10,certs.count { it.id.startsWith("es-ena-c-") })
        assertEquals(6,certs.count { it.id.startsWith("es-iex-c-") })
        assertEquals(8,certs.count { it.id.startsWith("es-afd-c-") })
        assertEquals(23,certs.count { it.id.startsWith("es-map-c-") })
        assertEquals(22,certs.count { it.id.startsWith("es-com-c-") })
        assertEquals(10,certs.count { it.id.startsWith("es-mam-c-") })
        assertEquals(27,certs.count { it.id.startsWith("es-aga-c-") })
        assertEquals(12,certs.count { it.id.startsWith("es-adg-c-") })
        assertEquals(14,certs.count { it.id.startsWith("es-ifc-c-") })
        assertTrue(certs.all { it.name.endsWith(national.scope) && it !in regional })
        assertTrue(certs.none { it.id.startsWith("ifc_") })
        val nationalFp=all.filter { (it.pathway=="cfgm" || it.pathway=="cfgs") && it.id!=prep.id && it !in shared && it !in projects }
        assertEquals(12,nationalFp.size)
        assertTrue(nationalFp.all { it.name.endsWith(national.scope) && it !in regional })
        val codes=nationalFp.flatMap { it.subjects }.groupBy { it.id }
        assertEquals(109,codes.size)
        assertTrue(codes.values.all { group -> group.map { it.name }.distinct().size==1 })
        assertEquals(12,codes.getValue("1709").size)
        assertEquals(2,codes.getValue("0649").size)
        val business=nationalFp.take(4)
        assertEquals(listOf("cfgm","cfgs","cfgs","cfgs"),business.map { it.pathway })
        assertEquals(44,business.flatMap { it.subjects }.map { it.id }.distinct().size)
        assertTrue(business.flatMap { it.subjects }.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        for ((i,project) in listOf("1713","0828","0664","0657").withIndex()) {
            assertTrue(business[i].subjects.single { it.id==project }.name.contains("Proyecto intermodular"))
        }
        assertTrue(business[0].subjects.single { it.id=="0440" }.name.endsWith("Tratamiento informático de la información"))
        assertTrue(business[2].subjects.single { it.id=="0664" }.name.endsWith("asistencia a la dirección"))
        val sales=nationalFp.drop(8)
        assertEquals(listOf("cfgm","cfgs","cfgs","cfgs"),sales.map { it.pathway })
        assertEquals(43,sales.flatMap { it.subjects }.map { it.id }.distinct().size)
        assertEquals(4,codes.getValue("0623").size)
        assertTrue(sales.flatMap { it.subjects }.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        listOf("1713","1012","0630","0932").forEachIndexed { i,project ->
            assertTrue(sales[i].subjects.single { it.id==project }.name.contains("Proyecto intermodular"))
        }
        assertTrue(sales[0].subjects.single { it.id=="1235" }.name.endsWith("Comercio electrónico"))
        assertTrue(sales[2].subjects.single { it.id=="0628" }.name.endsWith("transporte de viajeros"))
        val fp=nationalFp.drop(4).take(4)
        assertEquals(listOf("cfgm","cfgs","cfgs","cfgs"),fp.map { it.pathway })
        assertTrue(fp.all { it.name.endsWith(national.scope) && it !in regional })
        assertTrue(fp.flatMap { it.subjects }.all { it.schedule!!.hours==0 && it.name.startsWith(it.id+" · ") })
        val byCode=fp.flatMap { it.subjects }.groupBy { it.id }
        assertEquals(42,byCode.size)
        assertTrue(byCode.values.all { group -> group.map { it.name }.distinct().size==1 })
        assertEquals(2,byCode.getValue("0485").size)
        assertEquals(3,byCode.getValue("0373").size)
        assertEquals(4,byCode.getValue("1709").size)
        for ((i,project) in listOf("1713","0379","0492","0616").withIndex()) {
            assertTrue(fp[i].subjects.single { it.id==project }.name.contains("Proyecto intermodular"))
        }
        assertTrue(fp.first().subjects.single { it.id=="0225" }.name.endsWith("Redes locales"))
        assertTrue(fp.last().subjects.single { it.id=="0613" }.name.endsWith("entorno servidor"))
        val ct=regional.take(12)
        assertEquals(ct,all.take(12))
        assertEquals(national.programmes.map { it.id },all.drop(regional.size).map { it.id })
        assertEquals(listOf(4,4,9,9,9,9,10,10,18,18,18,25),ct.map { it.subjects.size })
        assertTrue(ct.dropLast(1).flatMap { it.subjects }.all { it.schedule!!.hours==0 })
        assertTrue(ct.single { it.id=="ct-eso-3" }.subjects.any { it.id=="ct-tec" })
        assertEquals(regional,all.take(regional.size))
        val (night,day)=regional.filter { it.pathway=="batx" }.partition { it.id.startsWith("ct-bat-noc-") }
        assertEquals(listOf("ct-bat-noc-1","ct-bat-noc-2","ct-bat-noc-3"),night.map { it.id })
        assertEquals(listOf(listOf(2,3,5),listOf(1,14,16),listOf(12,13,15)),night.map { c ->
            c.subjects.map { it.id.removePrefix("ct-bat-").toInt() }
        })
        assertEquals(listOf(7,8,7),night.map { c ->
            c.subjects.sumOf { it.name.substringAfter(" · ").substringBefore(" h/setm.").toInt() }
        })
        assertTrue(night.flatMap { it.subjects }.all { m ->
            m.schedule!!.hours==0 && day.any { d -> d.subjects.any { it.id==m.id && it.name==m.name } }
        })
        assertEquals(9,night.flatMap { it.subjects }.map { it.id }.distinct().size)
        assertTrue(night.all { it.name.contains("comunes fixes") && it.name.contains("2026–27") })
        assertTrue(night.none { n -> n.subjects.any { it.id=="ct-bat-4" || it.id=="ct-bat-17" } })
        val (mixed,ordinary)=day.partition { it.id.startsWith("ct-bat-bac-") }
        assertEquals(listOf("ct-bat-bac-1","ct-bat-bac-2"),mixed.map { it.id })
        assertTrue(mixed.all { it in all && notices.contains(it.sourceUrl) && it.sourceUrl.endsWith("#page=10") })
        assertTrue(france.programmes.none { it.id.startsWith("ct-bat-bac-") })
        mixed.forEachIndexed { index,c ->
            val year=index+1
            assertEquals(listOf("ct-bac-llf-$year","ct-bac-hist-$year"),c.subjects.map { it.id })
            assertTrue(c.subjects.all { it.schedule!!.hours==0 })
            assertTrue(c.subjects.first().name.contains("Langue et littérature françaises"))
            assertTrue(c.subjects.last().name.contains("Histoire de France"))
        }
        val (electives,batx)=ordinary.partition { it.id.startsWith("ct-bat-opt-") }
        assertEquals(listOf("ct-bat-opt-1","ct-bat-opt-2"),electives.map { it.id })
        assertEquals(listOf(27,5),electives.map { it.subjects.size })
        assertEquals(32,electives.flatMap { it.subjects }.map { it.id }.distinct().size)
        assertTrue(electives.flatMap { it.subjects }.all { it.schedule!!.hours==0 })
        assertTrue(electives.first().subjects.any { it.name=="Programació · anual" })
        assertTrue(electives.first().subjects.any { it.name=="Robòtica · trimestral" })
        assertEquals(3,electives.last().subjects.count { it.name.endsWith("trimestral · 4 h/setm.") })
        val (placement,weekly)=electives.last().subjects.partition { it.id=="ct-bat-opt-2e-1" }
        assertEquals("Estada a l’Empresa · segons el centre · horari a confirmar",placement.single().name)
        assertEquals(4,weekly.size)
        assertTrue(weekly.all { it.name.endsWith("4 h/setm.") })
        assertTrue(notices.contains("es-ct-optatives v2"))
        assertEquals(10,batx.size)
        assertEquals(listOf(11,15,12,15,11,12,11,12,8,9),batx.map { it.subjects.size })
        assertTrue(batx.flatMap { it.subjects }.all { it.schedule!!.hours==0 })
        assertTrue(national.programmes.none { it.id.startsWith("ct-bat-") })
        for (track in listOf("ct","hs","ap","mu","ge")) for (year in 1..2) {
            val course=batx.single { it.id=="ct-bat-$track-$year" }
            assertEquals(year==2,course.subjects.any { it.name.startsWith("Treball de Recerca") })
            assertTrue(course.subjects.any { it.name.startsWith("Llengua Catalana i Literatura") })
        }
        val science=batx.single { it.id=="ct-bat-ct-1" }
        assertTrue(science.subjects.any { it.name.startsWith("Física i Química · 4 h/setm.") })
        val second=batx.single { it.id=="ct-bat-ct-2" }
        assertTrue(second.subjects.any { it.name.startsWith("Física II · 4 h/setm.") })
        val fourth=ct.last().subjects
        val (options,common)=fourth.partition { it.name.endsWith("· optativa") }
        assertEquals(15,options.size)
        assertTrue(options.all { it.schedule!!.hours==70 })
        assertEquals(1050,common.sumOf { it.schedule!!.hours }+3*70+140)
    }

    @Test fun mergingPersonalSubjectsPreservesAdditionalModules() {
        val raw="""{"country":"ES","region":"ES-CT","programmes":[
            {"id":"own-test","name":"Demo","pathway":"cert",
            "modules":[{"code":"abc01","name":"Module A"},{"code":"abc02","name":"Module B"}]}]}"""
        val local=RegionalCurriculumCatalogue.parseResponse(raw,"ES","ES-CT").programmes
        val base=local.single()
        assertEquals(2,base.subjects.size)
        val edited=base.copy(subjects=listOf(base.subjects.first().copy(name="Updated")))
        val merged=StageCatalogue.combine(local,listOf(edited)).single()
        assertEquals(listOf("Updated","Module B"),merged.subjects.map { it.name })
    }

    @Test fun restoreOnlyPersonalProgrammes() {
        val raw=org.json.JSONObject("""{"ownSchema":1,"country":"ES","region":"ES-CT",
            "programmes":[{"id":"own-test","name":"Test course","pathway":"eso","family":"Personal",
            "subjects":[{"id":"own-0","name":"Test subject"}]}]}""")
        assertEquals("own-test",RegionalCurriculumCatalogue.checkedPersonal(raw).programmes.single().id)
        raw.getJSONArray("programmes").getJSONObject(0).put("id","archived")
        assertThrows(IllegalArgumentException::class.java) { RegionalCurriculumCatalogue.checkedPersonal(raw) }
    }

    private fun checkHospitality(rows: List<String>) {
        assertEquals(listOf(
            "es-hot-c-001-3b 3034 3035 3036 1782",
            "es-hot-c-002-3b 3005 3036 3037 3038 1782",
            "es-hot-c-003-3b 3005 3036 3039 1782",
            "es-hot-c-004-3b 3005 3130 3131 1782",
            "es-hot-c-005-3b 3005 3131 3077 3093 3094 1782",
            "es-hot-c-006-3b 3007 3017 1782",
            "es-hot-c-007-3b 3005 3026 3133 1782",
            "es-hot-c-001-4b 0031 0046 0047 1782",
            "es-hot-c-002-4b 0026 0028 0031 0045 1782",
            "es-hot-c-003-4b 0031 0045 0048 1782",
            "es-hot-c-004-4b 0031 0151 0153 0156 1782",
            "es-hot-c-005-4b 0031 0045 0154 0155 0156 1782",
            "es-hot-c-006-4b 0031 0150 0152 0156 1782",
            "es-hot-c-001-5b 0172 0174 0176 0179 1782",
            "es-hot-c-002-5b 0172 0174 0175 0177 0179 1782",
            "es-hot-c-003-5b 0171 0172 0173 0178 0179 1782",
            "es-hot-c-004-5b 0173 0383 0397 0179 1782",
            "es-hot-c-005-5b 0171 0172 0397 0179 0180 1782",
            "es-hot-c-006-5b 0383 0398 0399 0179 0180 1782",
            "es-hot-c-007-5b 0383 0384 0386 0179 0180 1782",
            "es-hot-c-008-5b 0173 0179 0180 0384 0385 0387 1782",
            "es-hot-c-009-5b 0500 0501 0502 0503 0504 0179 1782",
            "es-hot-c-010-5b 0496 0497 0499 0501 0179 1782",
            "es-hot-c-011-5b 0496 0498 0501 0502 1782",
            "es-hot-c-012-5b 0179 0501 0502 0510 0512 1782",
            "es-hot-c-013-5b 0179 0501 0502 0509 0511 1782",
            "es-hot-c-014-5b 0179 0180 0496 0501 0503 0504 0512 1782",
            "es-hot-c-015-5b 1737 1738 1232 0020 0179 1782"
        ),rows)
    }

    private fun checkRd211(rows: List<String>) {
        assertEquals(listOf(
            "es-ina-c-001-3b 3135 3136 1782",
            "es-ina-c-002-3b 3133 3134 3135 1782",
            "es-ina-c-003-3b 3070 3135 1782",
            "es-ina-c-001-4b 0024 0025 0029 0031 1782",
            "es-ina-c-002-4b 0026 0027 0028 0031 1782",
            "es-ina-c-003-4b 0030 0031 0032 1782",
            "es-ina-c-004-4b 0031 0317 0319 1782",
            "es-ina-c-005-4b 0318 0320 0031 1782",
            "es-ina-c-001-5b 0086 0085 1782",
            "es-ina-c-002-5b 0081 0083 0085 1782",
            "es-ina-c-003-5b 0077 0078 0080 0082 0085 1782",
            "es-ina-c-004-5b 0084 0085 1782",
            "es-ina-c-005-5b 0086 0462 0468 1782",
            "es-ina-c-006-5b 0464 0467 0468 1782",
            "es-ina-c-007-5b 0191 0465 0466 0468 0469 0470 1782",
            "es-ina-c-008-5b 0084 0466 0468 1782",
            "es-sea-c-001-5b 0785 0790 0791 0017 1782",
            "es-sea-c-002-5b 0786 0789 0792 0793 1782",
            "es-sea-c-003-5b 0785 0787 0788 1782",
            "es-sea-c-004-5b 1501 1504 1505 1506 1507 1510 1782",
            "es-sea-c-005-5b 1501 1508 1509 1510 1782",
            "es-sea-c-006-5b 1501 1502 1503 1782",
            "es-sea-c-007-5b 1548 1551 1553 1782",
            "es-sea-c-008-5b 1548 1549 1552 1782",
            "es-sea-c-009-5b 1546 1547 1549 1550 1554 1782",
            "es-tcp-c-001-3b 3077 3095 3101 3005 1782",
            "es-tcp-c-002-3b 3077 3091 3092 3005 1782",
            "es-tcp-c-003-3b 3077 3100 3101 3005 1782",
            "es-tcp-c-004-3b 3077 3078 3099 3005 1782",
            "es-tcp-c-001-4b 0264 0265 0268 0270 0271 1782",
            "es-tcp-c-002-4b 0116 0275 0267 0269 1782",
            "es-tcp-c-003-4b 0116 0269 0604 0605 0606 0607 1782",
            "es-tcp-c-004-4b 0611 0267 0275 0603 1782",
            "es-tcp-c-005-4b 1040 1041 1042 1043 1782",
            "es-tcp-c-006-4b 0116 1041 1044 1046 1047 1782",
            "es-tcp-c-007-4b 0116 1041 1044 1045 1782",
            "es-tcp-c-001-5b 0283 0284 0285 0286 1782",
            "es-tcp-c-002-5b 0165 0276 0277 0278 0280",
            "es-tcp-c-003-5b 0283 0593 0594 0595 1782",
            "es-tcp-c-004-5b 0284 0280 0165 0596 0276",
            "es-tcp-c-005-5b 0279 0444 0445 0450 1782",
            "es-tcp-c-006-5b 0281 0282 0283 0447 1782",
            "es-tcp-c-007-5b 0586 0588 0590 0591 1782",
            "es-tcp-c-008-5b 0276 0585 0586 0587 0589 1782",
            "es-tmv-c-001-3b 3043 3046 3047 1782",
            "es-tmv-c-002-3b 3043 3044 3045 1782",
            "es-tmv-c-003-3b 3028 3040 3043 1782",
            "es-tmv-c-004-3b 3043 3048 3066 1782",
            "es-tmv-c-005-3b 3068 3043 1782",
            "es-tmv-c-001-4b 0257 0259 1782",
            "es-tmv-c-002-4b 0254 0255 0256 0258 1782",
            "es-tmv-c-003-4b 0452 0453 0260 1782",
            "es-tmv-c-004-4b 0456 0457 0458 0260 1782",
            "es-tmv-c-005-4b 0454 0455 0260 1782",
            "es-tmv-c-006-4b 0452 0742 0456 0718 0260 1782",
            "es-tmv-c-007-4b 0714 0715 0716 0717 0260 1782",
            "es-tmv-c-008-4b 0452 0742 0974 0978 0260 1782",
            "es-tmv-c-009-4b 0973 0975 0976 1782",
            "es-tmv-c-010-4b 0975 0977 1782",
            "es-tmv-c-011-4b 0540 0541 1633 1782",
            "es-tmv-c-012-4b 0540 1618 1630 1631 1632 1782",
            "es-tmv-c-013-4b 1175 1623 0156 1618 0260 1782",
            "es-tmv-c-014-4b 1619 1620 0156 1618 0260 1782",
            "es-tmv-c-001-5b 0291 0292 0293 0297 0309 1782",
            "es-tmv-c-002-5b 0294 0295 0296 0297 0309 1782"
        ),rows)
    }

    private fun checkTechnicalCertificates(rows: List<List<String>>) {
        assertEquals(240,rows.flatten().size)
        assertEquals(157,rows.flatten().distinct().size)
        assertEquals(listOf(
            "3082 3086 3087 1724","3083 3084 3085 1724","0996 0997 0998 1001 1003 1724",
            "0995 1001 1004 1005 1724","0995 0996 0999 1000 1001 1724","0995 1001 1002 1724",
            "0995 0996 1195 1197 1200 1724","0995 0996 1196 1200 1724","0995 1198 1199 1200 1724",
            "0995 1003 1194 1200 1724","0563 0569 0567 0568 0570 1724","0562 0564 0565 0566 0570 0571 1724",
            "0563 0770 0772 0773 1724","0563 0565 0771 1724","0564 0566 0772 0773 1724",
            "0565 1288 1290 1291 1293 1724","0562 0565 1289 1290 1292 1724","0564 0566 1287 1724",
            "3013 3014 1782","3015 3016 1782","0235 0236 0239 0240 1782","0232 0238 0240 1782",
            "0237 0360 0361 1782","0363 0364 1782","0519 0520 0522 0523 0524 1782","0518 0521 0602 1782",
            "0551 0554 0556 1782","0552 0553 0555 0601 0713 1782","0525 0557 0601 1782",
            "1052 1053 1054 1782","1055 1056 1057 1059 1782","0959 0960 0961 0963 0965 0967 1782",
            "0962 0964 0966 0968 1782","1588 1589 1590 1591 1782","1593 1594 1782",
            "1559 1562 1563 1565 1567 1568 1782","1560 1564 1566 1782","0349 0350 0351 0354 1782",
            "0122 0123 0352 0353 1782","0670 0671 0672 0673 0674 0675","0669 0670 0671",
            "0683 0684 1782","0681 0682 1782","1574 1575 1782","1572 1575 1577 1578 1579 1580 1782",
            "0887 0888 0889 0892 0895 1782","0890 0891 0893 0894 1782","0894 0896 1782",
            "0881 1031 1077 1078 1782","1079 1080 1081 1782","0847 0850 1782"),
            rows.map { it.joinToString(" ") })
    }
}
