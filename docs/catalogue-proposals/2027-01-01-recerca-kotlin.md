# 1 de gener de 2027 · Treball de Recerca, avaluació d’FP i Kotlin

[Represa](2027-01-01-continuitat-coroutines.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/fc6c983e8d5d17ed629cb6a6b96c0724ad189866). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Auditoria retroactiva i avís a desenvolupament

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara kotlin-stdlib 2.3.21 sota [Apache-2.0](https://github.com/JetBrains/kotlin/blob/v2.3.21/license/LICENSE.txt). L’[inventari de tercers](https://github.com/JetBrains/kotlin/blob/v2.3.21/license/README.md) distingeix també codi de GWT i Guava sota Apache-2.0, ThreeTenBP sota BSD-3-Clause i Boost sota BSL-1.0. Són llicències obertes. No atribuir tota la llicència de la biblioteca a cada aportació.

He comprovat les definicions de classe dels DEX, a partir de class_defs, type_ids i string_ids, en quinze APK (0.9.50–60 i 0.9.91–94). En tots hi ha kotlin.time.Instant i kotlin.math.MathKt__MathJVMKt. La cerca en les entrades descomprimides no ha trobat els marcadors ASCII de ThreeTen, dels titulars de l’avís ni del títol de la llicència Boost. No cobreix arxius niats, altres codificacions ni documents externs. La versió de main no determina la versió de cada dependència històrica.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Instant.kt](https://github.com/JetBrains/kotlin/blob/v2.3.21/libraries/stdlib/src/kotlin/time/Instant.kt) · [avís ThreeTenBP](https://github.com/JetBrains/kotlin/blob/v2.3.21/license/third_party/threetenbp_license.txt) | El fitxer identifica la derivació. L’avís BSD per a binaris no s’ha localitzat dins dels APK. | Prioritat abans de distribuir. Comprovar els materials lliurats i garantir que incloguin l’avís, les condicions i l’exempció de responsabilitat. Coordinar qualsevol retirada amb desenvolupament i el xat del projecte. |
| [MathJVM.kt](https://github.com/JetBrains/kotlin/blob/v2.3.21/libraries/stdlib/jvm/src/kotlin/util/MathJVM.kt) · [Boost](https://github.com/JetBrains/kotlin/blob/v2.3.21/license/third_party/boost_LICENSE.txt) | L’excepció per a codi objecte té abast limitat. | Verificar separadament el format distribuït i els materials font. |
| [Bouncy Castle](2027-01-01-dansa-projectes-bc.md) | POM, JAR i documentació externa pendents. | Contrastar els artefactes resolts per Gradle. |

No s’ha retirat cap fitxer ni canviat cap canal. Cap nova llicència no comercial confirmada.

## Controls de l’APK

Els vuit recursos kotlin/**/*.kotlin_builtins de les quinze mostres comparteixen l’empremta conjunta SHA-256 `4091af58ab11c8303c44187ed478ef11015a2223545ad90216210adf269f9f9c` segons inventory del [verificador](../../catalogue/check-apk.py). Ara comprova també el registre de la biblioteca. Les [proves noves](../../catalogue/test-apk-inventory.py) eliminen, modifiquen i afegeixen un recurs en còpies temporals.

El [registre de compilació](https://github.com/blas-llavero/lectav/actions/runs/53094216543/job/164451325949) confirma per a kotlinx-coroutines-core-jvm 1.8.1 el SHA-256 del JAR `f3d4f5de1c391bbcc20f3b3435ccbac013521e76b6902d7d59635ec15c1f797e`. DebugProbesKt.bin de la .94 té SHA-256 `86fecd0235d45839845081c1f91c9a58b40b0ae787f242bdba8f9150da45d0eb`. El nou control d’Actions comprovarà que el JAR verificat contingui una sola entrada amb aquest nom i que coincideixi amb la de l’APK. Comparació pendent de la propera compilació perquè aquí no hi ha el JAR de Gradle.

## Tarragona, 0 km · Propostes ES-CT

**Treball de Recerca.** Les [instruccions de batxillerat, apartat 1.7, p. 15–16](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=15) precisen 70 hores totals de dedicació de l’alumne. La informació i la tria comencen al segon semestre de primer i l’avaluació correspon a segon. Proposta per al règim ordinari de dos cursos, mostrar una única dedicació global de 70 hores amb aquestes dues fites. No assignar 70 hores a segon ni transformar-les en hores setmanals.

En l’[oferta actual](../../catalogue/approved/es-ct-itineraris-batx-1.json), ct-bat-17 ja apareix a ct-bat-ct-2, ct-bat-hs-2, ct-bat-ap-2, ct-bat-mu-2 i ct-bat-ge-2. Reutilitzar l’identificador. Evitar confondre’l amb ct-rec de quart d’ESO. No hi ha una alta nova. Cal separar la dedicació de tota l’etapa de les hores de curs abans de codificar-la.

**SMX, ASIX, DAM i DAW.** Segons les [instruccions d’FP, p. 13–15](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=13), per als mòduls amb estada avaluada, la qualificació provisional del centre representa el 90 % i l’estada el 10 %. Aquests pesos no indiquen durades. Proposta de prova amb valors ficticis, un 8 al centre i un 4 a l’empresa donen 7,6 aritmèticament, però l’estada suspesa impedeix superar el mòdul. Comprovar també cada RA. No aplicar el càlcul a una exempció total ni inferir quins mòduls tenen estada des dels [blocs parcials](../../catalogue/approved/es-ct-vies-fp-ifc-2.json).

Síntesis pròpies dels documents de la Generalitat de Catalunya, Departament d’Educació i Formació Professional, de 6 de juliol i 10 de juny de 2026 respectivament. CC BY 4.0 expressa a la pàgina 2 de cada document. La [secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) comprèn els drets de base de dades que pugui concedir el llicenciant. Sense importar guies externes.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [ct-bat-51](2027-01-01-avisos-modalitat.md) | Discrepància de música. | Confirmar l’equivalència. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) · [annexos](2027-01-01-convalidacions-browser.md) | NC-ND a 6102 i 6109. Altres drets no verificats. | Verificar hores i RA per perfil. |
| [SOC](https://serveiocupacio.gencat.cat/web/.content/20_millorar-el-perfil/programes-formatius/ca/IFCT0610_cat.pdf) | Drets i transició pendents. | Contrastar el certificat vigent. |
| [URV](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/Curs%202023%202024/Correspondencies_CFGS_General_Web_Curs%202023_2024.pdf) | Taula anterior. | Verificar 1723, RUCT i drets de la versió 2026–27. |
| [Reus, uns 12 km](https://insbaixcamp.org/convalidacionscf/) | Un tràmit no acredita la distribució horària del centre. | Confirmar programació per cohort. |

## Gard · Quatre buits interiors i continuació des de 435,91 km

Referències municipals aproximades per Haversine des de Tarragona (41,1189 N, 1,2445 E), radi terrestre de 6.371 km. Mostra parcial sense nova regió.

| Punt i font | Motiu | Pas pendent |
|---|---|---|
| [Saint-Victor-la-Coste, 429,24 km](https://www.voldoiseau.com/commune/saint-victor-la-coste/) · [0301303D](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Saint-Paul-les-Fonts, 429,57 km](https://www.voldoiseau.com/commune/saint-paul-les-fonts/) · [0300916H](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Laudun-l’Ardoise, 433,82 km](https://www.voldoiseau.com/commune/laudun-l-ardoise/) · [0300481K](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de maternelle FR. | Verificar oferta, variació curricular i drets. |
| [Saint-Geniès-de-Comolas, 433,93 km](https://www.voldoiseau.com/commune/saint-genies-de-comolas/) · [0301575Z](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de maternelle FR. | Verificar oferta, variació curricular i drets. |
| [Montfaucon, 436,37 km](https://www.voldoiseau.com/commune/montfaucon-30/) · [0301194K](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Orsan, 436,56 km](https://www.voldoiseau.com/commune/orsan/) · [0300613D](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Bagnols-sur-Cèze, 436,66 km](https://www.voldoiseau.com/commune/bagnols-sur-ceze/) · [0301562K](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de maternelle FR. | Verificar oferta, variació curricular i drets. |
| [Codolet, 437,70 km](https://www.voldoiseau.com/commune/codolet/) · [0300337D](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Chusclan, 438,79 km](https://www.voldoiseau.com/commune/chusclan/) · [0300332Y](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |

## Represa

[0.9.94 (112), compilació correcta](https://github.com/blas-llavero/lectav/actions/runs/53094216543). SHA-256 `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Han passat localment check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 79 recursos revisats i 32 casos invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Sense altes ni canvi funcional d’Android. Cap recompilació ni prova física. Reprendre avisos BSD, JAR, signatura, ES-CT, CFA, STAV i buits fins a 438,79 km. Punt següent [Caderousse, 438,87 km](https://www.voldoiseau.com/commune/caderousse/).
