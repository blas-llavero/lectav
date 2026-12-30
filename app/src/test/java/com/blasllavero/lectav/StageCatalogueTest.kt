package com.blasllavero.lectav

import org.junit.Assert.*
import org.junit.Test

class StageCatalogueTest {
    @Test fun noHeldProgrammesInLocalOrPackagedCatalogue() {
        for(country in listOf("ES","FR","GB"))
            for(stage in supportedStages)
                assertTrue(StageCatalogue.local(country,"",stage).isEmpty())
        val root=org.json.JSONObject(java.io.File("build/reviewedAssets/territories.json").readText())
        assertEquals(setOf("ES","ES-CT"),root.keys().asSequence().toSet())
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
            "es-map-c-008-5b"),courses.map { it.id })
        assertEquals(listOf(3,4,7,7,8,11,17,1,15,16,15,16,14,16,16,15,16,16,15,16,
            3,3,3,3,5,3,3,4,5,5,4,4,6,5,
            4,4,4,3,5,5,3,6,6,5,5,5,
            4,5,3,4,4,3,3,9,6,4,6,4,5,3,3,3,6,4,6,6,4,5,4,4,5,
            4,5,4,5,5,4,4,5,6,5,6,6,4,5,5,5,5,6,5,5,6,6,
            4,4,5,5,6,5,5,5,5,5,
            5,4,5,5,6,6,5,6,5,4,5,4,5,6,6,6,4,5,5,4,8,6,5,6,7,7,5,5,6,7,6),courses.map { it.subjects.size })
        assertEquals(listOf(0,0,1030,1035,1085),courses.take(5).map { p ->
            p.subjects.sumOf { it.schedule!!.hours }
        })
        val selected=courses.single { it.pathway=="primaria" && it.id=="es-ep-ciclo-2" }
        val maths=selected.subjects.single { it.id=="ep-7" }
        assertEquals("Matemáticas",maths.name)
        assertEquals(185,maths.schedule!!.hours)
        val (seaSport,previousCerts)=courses.filter { it.pathway=="cert" }.partition {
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
        assertNull(TerritoryPacks.select(packs,"FR","ES-CT"))
        val all=TerritoryPacks.select(packs,"ES","ES-CT")!!.programmes
        val regional=packs.getValue("ES-CT").programmes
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
        assertTrue(regional.filter { it.pathway=="cfgm" || it.pathway=="cfgs" }==listOf(prep))
        val certs=all.filter { it.pathway=="cert" }
        assertEquals(114,certs.size)
        assertEquals(8,certs.count { it.id.startsWith("es-afd-c-") })
        assertEquals(23,certs.count { it.id.startsWith("es-map-c-") })
        assertEquals(22,certs.count { it.id.startsWith("es-com-c-") })
        assertEquals(10,certs.count { it.id.startsWith("es-mam-c-") })
        assertEquals(25,certs.count { it.id.startsWith("es-aga-c-") })
        assertEquals(12,certs.count { it.id.startsWith("es-adg-c-") })
        assertEquals(14,certs.count { it.id.startsWith("es-ifc-c-") })
        assertTrue(certs.all { it.name.endsWith(national.scope) && it !in regional })
        assertTrue(certs.none { it.id.startsWith("ifc_") })
        val nationalFp=all.filter { (it.pathway=="cfgm" || it.pathway=="cfgs") && it.id!=prep.id }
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
        val (electives,batx)=day.partition { it.id.startsWith("ct-bat-opt-") }
        assertEquals(listOf("ct-bat-opt-1","ct-bat-opt-2"),electives.map { it.id })
        assertEquals(listOf(27,4),electives.map { it.subjects.size })
        assertEquals(31,electives.flatMap { it.subjects }.map { it.id }.distinct().size)
        assertTrue(electives.flatMap { it.subjects }.all { it.schedule!!.hours==0 })
        assertTrue(electives.first().subjects.any { it.name=="Programació · anual" })
        assertTrue(electives.first().subjects.any { it.name=="Robòtica · trimestral" })
        assertEquals(3,electives.last().subjects.count { it.name.endsWith("trimestral · 4 h/setm.") })
        assertTrue(electives.last().subjects.all { it.name.endsWith("4 h/setm.") })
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
}
