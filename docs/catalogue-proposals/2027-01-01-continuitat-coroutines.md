# 1 de gener de 2027 · Continuïtat de matèries, pas de curs i coroutines

[Lot anterior](2027-01-01-estades-recursos-bc.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/fd9cf4af4dbe5a770a90f2b562f85f21d50240f7). Text original sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Fonts i components de tercers exclosos d’aquesta llicència. Codi GPL-3.0-or-later.

## Auditoria retroactiva del paquet Android

He comparat cinc entrades fora d’assets en cadascun dels quinze APK disponibles de les versions 0.9.50–60 i 0.9.91–94. En tots coincideixen les rutes i els bytes descomprimits. Empremta conjunta SHA-256 segons la funció inventory del [control d’APK](../../catalogue/check-apk.py), `5de57c001ece245e209242da13484bb6c5f8873d2d0a01af038ee8cf0afebb66`.

| Fitxers | Abast i prova |
|---|---|
| META-INF/kotlinx_coroutines_android.version i META-INF/kotlinx_coroutines_core.version | Tots dos indiquen 1.8.1. El control contrasta Android i core-jvm amb [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) i la [llicència Apache-2.0 de la versió](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/LICENSE.txt). |
| META-INF/services/kotlinx.coroutines.CoroutineExceptionHandler i META-INF/services/kotlinx.coroutines.internal.MainDispatcherFactory | Els proveïdors declarats coincideixen amb els [dos descriptors originals](https://github.com/Kotlin/kotlinx.coroutines/tree/1.8.1/ui/kotlinx-coroutines-android/resources/META-INF/services) de la mateixa versió. |
| DebugProbesKt.bin | El [codi de l’agent](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/kotlinx-coroutines-core/jvm/src/debug/AgentPremain.kt) identifica el recurs. L’empremta comprova continuïtat entre distribucions. |

Les [quatre proves noves](../../catalogue/test-apk-inventory.py) eliminen un descriptor, alteren el binari, canvien una versió i afegeixen un servei en còpies temporals. Cap nova restricció no comercial confirmada.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Core JVM](https://central.sonatype.com/artifact/org.jetbrains.kotlinx/kotlinx-coroutines-core-jvm/1.8.1) | No s’ha contrastat el binari individual amb el JAR original en aquesta execució. | Comparar l’entrada amb el JAR resolt a Actions. |
| [Bouncy Castle i distribucions històriques](2027-01-01-dansa-projectes-bc.md) | POM, JAR i avisos adjunts pendents. | Verificar artefactes i coordinar qualsevol retirada amb desenvolupament i el xat del projecte. |

## Tarragona, 0 km · Propostes per al selector ES-CT

**Humanitats i ciències socials.** He contrastat els [itineraris](../../catalogue/approved/es-ct-itineraris-batx-1.json) amb assets/territories.json de la .94 i les [instruccions catalanes de batxillerat, p. 6, 8 i 38–39](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=6). Les dues alternatives de modalitat ocupen una franja de quatre hores setmanals per curs. La denominació varia entre nivells.

| Primer, ct-bat-hs-1 | Segon, ct-bat-hs-2 |
|---|---|
| ct-bat-26 · Llatí I | ct-bat-32 · Llengua i Cultura Llatines II |
| ct-bat-27 · Matemàtiques Aplicades a les Ciències Socials I | ct-bat-19 · Matemàtiques Aplicades a les Ciències Socials II |

Proposta de prova de canvi entre files. Si es passa de ct-bat-27 a ct-bat-32, mantenir la tria de primer i no donar per superada ct-bat-26. Dins la mateixa modalitat, l’[article 21.2 del RD 243/2022](https://www.boe.es/buscar/act.php?id=BOE-A-2022-5521#a21) preveu la valoració docent quan no s’ha cursat la primera part. Si és desfavorable, cal cursar-la com a pendent. Distingir aquest cas d’una primera part cursada i suspesa. El mateix ct-bat-19 apareix a ct-bat-ct-2 amb una altra regla de tria. No duplicar la matèria ni fusionar les modalitats.

**SMX, ASIX, DAM i DAW.** Les [instruccions d’FP, p. 16–17](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=16) distingeixen les hores al centre del nombre de mòduls. Els [blocs IFC](../../catalogue/approved/es-ct-vies-fp-ifc-2.json) contenen 1709 i 1710 als dos graus. No contenen tot el denominador de primer. Mantenir el pas de curs sense determinar.

Proves proposades amb valors ficticis, sense atribuir hores a cap cicle.

- 600 de 1.000 hores de centre no superen el 60 %. Es poden considerar mòduls de segon compatibles si hi ha places i el projecte del centre ho permet.
- 601 de 1.000 superen el llindar. Cal conservar els pendents i comprovar les excepcions del centre.
- Si només resta l’estada a l’empresa i tots els RA estan assolits, tractar el cas PQ separadament. La nova matrícula del mòdul conserva les qualificacions dels RA.

Síntesi pròpia dels documents de la Generalitat de Catalunya, Departament d’Educació i Formació Professional, de 6 de juliol i 10 de juny de 2026 respectivament. CC BY 4.0 expressa a la pàgina 2 de cada document. La [secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) comprèn els drets de base de dades que pugui concedir el llicenciant. Sense importar bases, expedients ni annexos externs.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [ct-bat-51](2027-01-01-avisos-modalitat.md) | Discrepància de música. | Confirmar l’equivalència aplicable. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) · [annexos](2027-01-01-convalidacions-browser.md) | NC-ND a 6102 i 6109. Altres drets no verificats. | Verificar hores i RA per perfil i document. |
| [SOC, IFCT0610](https://serveiocupacio.gencat.cat/web/.content/20_millorar-el-perfil/programes-formatius/ca/IFCT0610_cat.pdf) | La cerca de llicència al PDF no acredita permisos ni vigència. | Confirmar règim transitori i condicions exactes. |
| [URV](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | No queda acreditada la taula de reconeixements 2026–27. | Contrastar 1723, RUCT i drets. |
| [Reus, uns 12 km](https://www2.insbaixcamp.org/preinscripcio-i-matricula/) | La matrícula no acredita excepcions curriculars. | Consultar les normes vigents del centre. |

## Continuació des de 424,83 km

Mostra parcial amb un buit interior a Saze. Distàncies municipals aproximades per Haversine des de Tarragona (41,1189 N, 1,2445 E), radi terrestre de 6.371 km. Sense nova subdivisió FR.

| Punt i font | Motiu | Pas pendent |
|---|---|---|
| [Saze, 421,59 km](https://www.voldoiseau.com/commune/saze/) · [0300838Y](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Les Angles, 427,74 km](https://www.voldoiseau.com/commune/les-angles-30/) · [0300935D](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de maternelle FR. | Verificar oferta, variació curricular i drets. |
| [Tavel, 428,40 km](https://www.voldoiseau.com/commune/tavel/) · [0301038R](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Avinyó, 429,07 km](https://www.voldoiseau.com/commune/avignon/) · [universitat](https://formations.univ-avignon.fr/wp-content/uploads/syllabus/LICENCE-INFORMATIQUE.pdf) | Vigència i reutilització incertes. | Comprovar acreditació, versió, semestres i drets. |
| [Villeneuve-lès-Avignon, 429,77 km](https://www.voldoiseau.com/commune/villeneuve-les-avignon/) · [0301722J](https://www.ac-montpellier.fr/media/17369/download#page=10) | Possible duplicat de lycée FR. | Verificar oferta, variació curricular i drets. |
| [Lirac, 429,77 km](https://www.voldoiseau.com/commune/lirac/) · [0300497C](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Saint-Laurent-des-Arbres, 431,72 km](https://www.voldoiseau.com/commune/saint-laurent-des-arbres/) · [0301023Z](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Pujaut, 432,02 km](https://www.voldoiseau.com/commune/pujaut/) · [0300635C](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Sauveterre, 434,51 km](https://www.voldoiseau.com/commune/sauveterre-30/) · [0301473N](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de maternelle FR. | Verificar oferta, variació curricular i drets. |
| [Roquemaure, 435,91 km](https://www.voldoiseau.com/commune/roquemaure-30/) · [0301662U](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |

## Controls i represa

[0.9.94 (112), compilació correcta](https://github.com/blas-llavero/lectav/actions/runs/53094216543). SHA-256 `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 79 recursos revisats i 29 casos invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Sense altes ni canvi funcional d’Android. Cap recompilació ni prova física. Reprendre ES-CT, altres famílies, CFA, JAR, avisos històrics, signatura diferent de la .93, STAV i buits fins a 435,91 km.
