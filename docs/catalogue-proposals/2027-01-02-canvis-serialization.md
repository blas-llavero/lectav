# 2 de gener de 2027 · Canvis de via, avaluació i Kotlin Serialization

[Lot anterior](2027-01-02-ifc-okio.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/c93cf6ada2e7cf3f9bbca642be984e8c178e884e). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Les guies acrediten regles d’organització. No s’ha acreditat cap itinerari nou complet amb identificació, vigència, drets i equivalències resolts.

Propostes de comprovació per a ES-CT. Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya, CC BY 4.0 a la p. 2 de cadascuna. [Seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) per a ús comercial, adaptació, redistribució amb atribució i drets sobre bases de dades que pugui concedir el titular. Sense incorporar fitxes externes.

- [Batxillerat, §6.2.2, p. 40](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=40), 6 de juliol de 2026. A primer, distingir la sol·licitud durant el primer mes de l’aprovació de direcció. En passar de primer superat a segon amb canvi de via, comprovar el nombre global de matèries i almenys tres de segon superades de la nova via, inclosa l’obligatòria. Cas negatiu per al selector futur — tres optatives sense l’obligatòria no satisfan el requisit. Conservar l’historial personal.
- [FP, p. 12](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=12). Per a SMX, ASIX, DAM i DAW, distingir l’avaluació col·legiada del projecte de l’avaluació conjunta de l’estada. Evitar que aprovar l’estada marqui automàticament els RA del projecte. Es mantenen separats els dos blocs parcials catalans i les quatre referències estatals.
- [Adults, p. 13](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13). Per a COMPETIC 3, separar el mínim d’oferta anual del centre de la matrícula individual. Admetre simultaneïtat trimestral condicionada a organització, vacants i prioritat de la llista d’espera. No dividir les 105 hores entre les cinc opcions.

## Auditoria retroactiva

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara kotlinx-serialization-bom, core i core-jvm del grup org.jetbrains.kotlinx a 1.7.3. Apache-2.0 oberta al [projecte](https://github.com/Kotlin/kotlinx.serialization/blob/v1.7.3/LICENSE.txt), les [convencions de publicació](https://github.com/Kotlin/kotlinx.serialization/blob/v1.7.3/buildSrc/src/main/kotlin/publishing-conventions.gradle.kts) i el [POM de core](https://central.sonatype.com/artifact/org.jetbrains.kotlinx/kotlinx-serialization-core/1.7.3). El [BOM](https://github.com/Kotlin/kotlinx.serialization/blob/v1.7.3/bom/build.gradle.kts) agrupa versions. No comptar tres implementacions.

En cadascun dels 16 APK de 0.9.50–60 i 0.9.91–95 hi ha 257 definicions diferents amb prefix `Lkotlinx/serialization/` i cap descriptor duplicat. Recorregut de class_defs → type_ids → string_ids de tots els DEX. SHA-256 dels descriptors ordenats per bytes i units amb LF sense salt final `7523421c83ddaf77f5907c21ed36c1c36eca2b7156734465215ad43ce879e4d2`. Els setze contenen el [text Apache](../../app/src/main/assets/licenses/Apache-2.0.txt) ignorant blancs en almenys una entrada amb «licen» al nom. Onze (.56–60 i .91–95) tenen les tres línies al registre. La coincidència de noms no identifica el binari.

El [generador](../../catalogue/release-assets.mjs) comprova també el conjunt exacte de les tres coordenades, les dues d’Okio, listenablefuture, annotations i jspecify. [Nou casos nous](../../catalogue/test-release-assets.mjs) alteren la versió, la llicència o la composició i recalculen l’empremta temporal. Es mantenen els controls previs. Cap retirada.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Core JVM](https://central.sonatype.com/artifact/org.jetbrains.kotlinx/kotlinx-serialization-core-jvm/1.7.3) | JAR i NOTICE sense contrast complet, especialment .50–55. | Comparar amb les compilacions històriques i coordinar qualsevol retirada amb desenvolupament i el xat. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets incerts. | Verificar hores i RA per perfil. |
| [COMPETIC 3](https://gencat.cat/ensenyament/eac/pdf/FANR____COM3_ES.pdf) | Sense permís específic verificat per a la fitxa. | Verificar drets, codis i hores per competència amb la [guia vigent](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13). |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/es/soc/com-ens-organitzem/centres-propis-formacio-cifo-cfpa/centres-dinnovacio-i-formacio-ocupacional-cifo/cifo-tarragona/cifo-tarragona-oferta-formativa/) | Oferta de 2026. | Contrastar certificats de 2027 i drets. |
| [URV](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/CURS%202025%202026/CFGS%20curs%202025-26.pdf#page=95) | Taula antiga. | Verificar 1723, RUCT 2501674, màsters de Reus i drets de 2026–27. |
| [URV Reus](https://catalegestudis.urv.cat/es/centres/facultad-de-economia-y-empresa/) | El directori no acredita drets dels plans. | Verificar pla vigent i RUCT per màster. |
| [Aubres, 483,61 km](https://www.voldoiseau.com/commune/aubres/) i [Les Pilles, 484,80 km](https://www.voldoiseau.com/commune/les-pilles/) · [0260555M, art. 12](https://www1.ac-grenoble.fr/media/42385/download#page=4) | Canvi de nom amb el mateix UAI. | Evitar duplicat i contrastar oferta actual i drets. |
| [Sainte-Jalle, 487,14 km](https://www.voldoiseau.com/commune/sainte-jalle/) · [0260402W](https://ien-ash26.web.ac-grenoble.fr/sites/default/files/inline-images/k2v82TU4GMyqPxROHLRUhEaVjwlhIwliEy4GRD8CYNAkWdtJj0.pdf#page=1) | Possible duplicat de la base FR. | Verificar vigència, diferències per etapa i drets. |
| [Condorcet, 487,64 km](https://www.voldoiseau.com/commune/condorcet/) · [0261289K](https://ien-ash26.web.ac-grenoble.fr/sites/default/files/inline-images/k2v82TU4GMyqPxROHLRUhEaVjwlhIwliEy4GRD8CYNAkWdtJj0.pdf#page=1) | Possible duplicat de la base FR. | Verificar vigència, diferències per etapa i drets. |
| [Curnier, 487,74 km](https://www.voldoiseau.com/commune/curnier/) · [0260213R](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/owUNdxVf2H7LcPL0Pbk9SIpx5To6tn8wNZ3SjpDy4e2m5gOo3f.pdf#page=21) | Possible duplicat de la base FR. | Verificar vigència, diferències per etapa i drets. |
| [Sahune, 491,85 km](https://www.voldoiseau.com/commune/sahune/) · [0261297U i 0260378V](https://ien-ash26.web.ac-grenoble.fr/sites/default/files/inline-images/k2v82TU4GMyqPxROHLRUhEaVjwlhIwliEy4GRD8CYNAkWdtJj0.pdf#page=1) | Possible duplicat de la base FR. | Verificar vigència, diferències per etapa i drets. |
| [Rémuzat, 496,59 km](https://www.voldoiseau.com/commune/remuzat/) · [0261529W](https://ien-ash26.web.ac-grenoble.fr/sites/default/files/inline-images/k2v82TU4GMyqPxROHLRUhEaVjwlhIwliEy4GRD8CYNAkWdtJj0.pdf#page=1) | Possible duplicat de la base FR. | Verificar vigència, diferències per etapa i drets. |

## Distribució i represa

[0.9.95 (113), Actions correcta](https://github.com/blas-llavero/lectav/actions/runs/53203082401). SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos controlats i 32 casos invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Només s’han modificat controls, proves i documentació. Sense recompilació ni prova física. Pendent continuïtat del certificat amb .94.

Radi parcial de 480,81 a 496,59 km. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als ajuntaments. Reprendre ES-CT, altres famílies, certificats, URV i buits interiors abans de [Cornillon-sur-l’Oule, 500,94 km](https://www.voldoiseau.com/commune/cornillon-sur-l-oule/) i [Rosans, 501,31 km](https://www.voldoiseau.com/commune/rosans/).
