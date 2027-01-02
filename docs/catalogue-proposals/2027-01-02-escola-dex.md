# 2 de gener de 2027 · Hores d’etapa i classes de coroutines

[Lot anterior](2027-01-02-canvis-serialization.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/18b06184835fac0920bbf0493b06722843d19711). Text original sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** A assets/territories.json de la 0.9.95 cada fila dels 14 paquets es-ct de [dades aprovades](../../catalogue/approved) apareix exactament una vegada dins ES-CT. Comparació dels registres sencers, incloent-hi font, període i matèries. De les 73 entrades, les deu combinacions de curs i via de batxillerat contenen 116 relacions. Els dos blocs parcials d’informàtica en contenen deu. Es manté separada la referència estatal de SMR, ASIR, DAM i DAW. Aquest recompte no implica quatre plans catalans complets.

### Propostes per al selector

Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. [Seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) per a ús comercial, adaptació i redistribució amb reconeixement, inclosos els drets de base de dades que pugui concedir el titular. No s’han extret fitxes de tercers.

- [Batxillerat, p. 11](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=11). Per a l’estada a l’empresa de primer, representar la durada anual o trimestral segons l’organització del centre. Evitar duplicar l’optativa o convertir una possibilitat en una durada fixa.
- [FP, p. 20–21](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=20). A SMX, ASIX, DAM i DAW, separar la coincidència dels identificadors d’IPO I i II de la convalidació sol·licitada. Conservar les qualificacions de procedència. Per al pla en extinció comprovar conjuntament FOL i EIE abans de proposar la convalidació total dels dos mòduls.
- [Adults, p. 13](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13). Per a COMPETIC 3, representar COMPETIC 2 superat i ACTIC mitjà com a vies alternatives d’accés. No crear un itinerari diferent per cada via.

### Controls aplicats a les dades ja distribuïdes

[Paquet escolar v1](../../catalogue/approved/es-ct-escola-1.json) · [registre ES](../../catalogue/countries/ES/sources.json) · [validador](../../catalogue/approved.mjs) · [proves](../../catalogue/test-release-assets.mjs).

El control contrasta els tres enllaços normatius del paquet (decrets 21/2023, 175/2022 i 480/2024), els identificadors i els períodes de 143 relacions. En els dos cicles d’infantil, sis cursos de primària i tres primers d’ESO es conserva a zero el camp d’hores anuals sense desglossament. Això indica manca d’assignació anual al paquet. A quart d’ESO es comproven les hores de cada opció i la tria de tres entre quinze. Nou alteracions amb empremta recalculada en còpies temporals han estat rebutjades. No s’ha modificat cap dada ni s’ha deduït cap permís d’aquest resultat.

## Auditoria retroactiva

Ampliació de [l’anàlisi de cinc recursos](2027-01-01-continuitat-coroutines.md) als DEX. [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara kotlinx-coroutines-android, bom, core i core-jvm del grup org.jetbrains.kotlinx a 1.8.1. Apache-2.0 oberta al [projecte](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/LICENSE.txt) i a la [configuració de publicació](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/buildSrc/src/main/kotlin/Publishing.kt). [Mòduls](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/settings.gradle.kts). El BOM gestiona versions.

Mostra 0.9.50–60 i 0.9.91–95. En cadascun dels 16 APK, dos marcadors de coroutines a 1.8.1 i 877 descriptors diferents sense duplicats amb prefix `Lkotlinx/coroutines/`. Recorregut class_defs, type_ids i string_ids de tots els DEX. SHA-256 dels descriptors ordenats per bytes i units amb LF sense salt final `3cc836ce2abb72e42cca1a49cbf2ee727d785d5762ddcaf7d03562aed3606c8c`. Tots contenen el [text Apache](../../app/src/main/assets/licenses/Apache-2.0.txt) ignorant blancs en almenys una entrada amb «licen» al nom. Onze (.56–60 i .91–95) declaren les quatre coordenades a Runtime.txt. No s’ha identificat cap nova restricció comercial ni efectuat retirades.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Coroutines](../../catalogue/check-apk.py) | Noms i marcadors no acrediten identitat binària ni suficiència dels avisos, especialment .50–55. | Contrastar JAR i NOTICE de cada versió i coordinar eventuals retirades amb desenvolupament i el xat. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets incerts. | Verificar hores i RA per perfil. |
| [COMPETIC 3](https://gencat.cat/ensenyament/eac/pdf/FANR____COM3_ES.pdf) | Sense permís específic verificat per a la fitxa. | Verificar drets, codis i hores per competència amb la [guia vigent](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13). |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/es/soc/com-ens-organitzem/centres-propis-formacio-cifo-cfpa/centres-dinnovacio-i-formacio-ocupacional-cifo/cifo-tarragona/cifo-tarragona-oferta-formativa/) | Oferta de 2026. | Contrastar certificats de 2027 i drets. |
| [URV](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/CURS%202025%202026/CFGS%20curs%202025-26.pdf#page=95) | Taula antiga. | Verificar 1723, RUCT 2501674, màsters de Reus i drets de 2026–27. |
| [URV Reus](https://catalegestudis.urv.cat/es/centres/facultad-de-economia-y-empresa/) | El directori no acredita drets dels plans. | Verificar pla vigent i RUCT per màster. |
| [URV Tarragona](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | Drets del pla sense verificar. | Confirmar 1723, RUCT i versió docent vigent. |
| [Verclause, 498,07 km](https://www.voldoiseau.com/commune/verclause/) | Centre sense confirmar. | Contrastar adscripció vigent i drets. |
| [Cornillon-sur-l’Oule, 500,94 km](https://www.voldoiseau.com/commune/cornillon-sur-l-oule/) | Adscripció incerta. | Verificar centre de referència, oferta i drets. |
| [Rosans, 501,31 km](https://www.voldoiseau.com/commune/rosans/) · [0050416A](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24. | Actualitzar identificador i comprovar duplicat FR i drets. |
| [Saint-André-de-Rosans, 502,67 km](https://www.voldoiseau.com/commune/saint-andre-de-rosans/) | Centre sense confirmar. | Verificar adscripció i drets. |
| [La Motte-Chalancon, 503,92 km](https://www.voldoiseau.com/commune/la-motte-chalancon/) · [inspecció](https://ien-crest.web.ac-grenoble.fr/les-ecoles-de-la-circonscription/la-motte-chalencon) | Possible duplicat FR. | Verificar UAI, variacions i drets. |
| [Orpierre, 508,12 km](https://www.voldoiseau.com/commune/orpierre/) · [0050229X](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24. | Actualitzar identificador i comprovar duplicat FR i drets. |

## Proves i represa

[0.9.95 (113), Actions correcta](https://github.com/blas-llavero/lectav/actions/runs/53203082401). SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos controlats i 32 casos invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Només s’han modificat controls, proves i documentació. Sense recompilació ni prova física. Pendent continuïtat del certificat amb .94.

Radi parcial de 496,59 a 508,12 km. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als ajuntaments. Reprendre ES-CT, altres famílies, certificats, URV, STAV i buits interiors abans de [Trescléoux, 512,05 km](https://www.voldoiseau.com/commune/trescleoux/) i [Laragne-Montéglin, 515,74 km](https://www.voldoiseau.com/commune/laragne-monteglin/).
