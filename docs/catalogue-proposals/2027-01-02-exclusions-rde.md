# 2 de gener de 2027 · Exclusions del repositori educatiu i avisos de Kotlin

[Lot anterior](2027-01-02-ifc-core.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/fd9a648d5a905e3957d1fb51d1fee502f9f5b449). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** A l’APK 0.9.95, cada fila dels 36 paquets aprovats apareix una sola vegada al territori corresponent. No hi ha canvis en els cursos personals, el selector, els materials ni l’API opcional.

### Propostes per al selector ES-CT

Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. [Seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) per a ús comercial, adaptació i redistribució amb reconeixement, inclosos els drets de base de dades que pugui concedir el titular. Sense material extern.

- [Batxillerat, p. 33](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=33). A segon, distingir la matrícula de pendents de la repetició completa en règim diürn. En el segon supòsit, la renúncia no afecta el Treball de Recerca, l’Estada a l’Empresa ni les pendents de primer superades durant segon. Cas de prova per a totes les modalitats — el canvi de diürn a nocturn o a distància no ha d’activar aquesta opció de renúncia. Conservar les dades personals de l’usuari.
- [FP, p. 8](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=8). En trasllats de SMX, ASIX, DAM i DAW, mostrar les optatives del centre de destinació i conservar les superades al d’origen. Dues optatives similars permeten sol·licitar convalidació. Cal la decisió de la direcció abans de marcar-les com a equivalents. No incorporar una optativa local a tots els centres catalans.

## Control de drets i auditoria

El [control](../../catalogue/check-data-rights.mjs) comprova que les set exclusions RDE del [registre ES](../../catalogue/countries/ES/sources.json) conservin el motiu, la llicència i la referència al mateix recurs. Admet les variants de llengua i de visualització de metadades. Rebutja declaracions de permís incompatibles amb la política de distribució del catàleg. El control es limita als registres indicats i no estén la restricció a tot el domini. Les [set proves noves](../../catalogue/test-release-assets.mjs) alteren una propietat per recurs en còpies temporals. Les set han estat rebutjades.

En les versions 0.9.94 i 0.9.95, cap dels set identificadors persistents apareix en els bytes de territories.json ni de catalogue-notices.txt. La cerca no detecta còpies sense identificador. Els registres previs fonamenten les exclusions. No s’ha pogut tornar a obrir la fitxa completa 6109 en aquesta consulta.

### Avisos de tercers

Contrast directe de cada avís original de Kotlin v2.3.21 amb totes les entrades descomprimides del ZIP exterior de cada APK. Les dues coincidències de la 0.9.95 són exactes i coincideixen amb les [empremtes aprovades](../../catalogue/release-pins.json).

| Fitxer dins l’APK 0.9.95 | Llicència oberta i abast | SHA-256 |
|---|---|---|
| assets/licenses/Boost.txt | [BSL-1.0](https://github.com/JetBrains/kotlin/blob/v2.3.21/license/third_party/boost_LICENSE.txt), derivacions matemàtiques | `8d8291caf1cee26d23acf3eb67c9f9a2d58f1c681b16a4fbe8cbfb9e3c0b5a9b` |
| assets/licenses/ThreeTenBP.txt | [BSD-3-Clause](https://github.com/JetBrains/kotlin/blob/v2.3.21/license/third_party/threetenbp_license.txt), derivacions temporals | `d1bc53b493a3ab387b42717ed5c4b1976a5048996f81154278100bff86d39331` |

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [0.9.94 i avisos](2027-01-01-recerca-095.md) | No s’hi ha localitzat cap dels dos textos exactes. L’absència de coincidència literal no prova una infracció. | Verificar equivalents i avisos adjunts a la distribució històrica. Coordinar qualsevol retirada amb desenvolupament i el xat. |
| [Accés a grau mitjà, Adults p. 6](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=6) · [FP p. 57](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=57) · [RD 659/2023, art. 109.2](https://www.boe.es/eli/es/rd/2023/07/18/659/con#a109) | Les dues guies indiquen 429 h més tutoria davant un màxim estatal de 400 h. | Verificar el còmput i les possibles excepcions a la Resolució EDU/1855/2024 i les modificacions vigents. No extrapolar a grau superior, art. 113. |
| [AndroidX Core](https://developer.android.com/jetpack/androidx/releases/core) | Marcadors insuficients per identificar els AAR i els avisos específics, especialment .50–55. | Contrastar binaris i NOTICE abans de coordinar possibles retirades amb desenvolupament i el xat. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets incerts. | Verificar hores i RA per perfil. |
| [COMPETIC 3](https://gencat.cat/ensenyament/eac/pdf/FANR____COM3_ES.pdf) | Sense permís específic verificat per a la fitxa. | Verificar drets, codis i hores per competència amb la [guia vigent](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13). |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/es/soc/com-ens-organitzem/centres-propis-formacio-cifo-cfpa/centres-dinnovacio-i-formacio-ocupacional-cifo/cifo-tarragona/cifo-tarragona-oferta-formativa/) | Oferta de 2026. | Contrastar certificats de 2027 i drets. |
| [URV](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/CURS%202025%202026/CFGS%20curs%202025-26.pdf#page=95) | Taula antiga. | Verificar 1723, RUCT 2501674, màsters de Reus i drets de 2026–27. |
| [URV Reus](https://catalegestudis.urv.cat/es/centres/facultad-de-economia-y-empresa/) | El directori no acredita drets dels plans. | Verificar pla vigent i RUCT per màster. |
| [URV Tarragona](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | Drets del pla sense verificar. | Confirmar 1723, RUCT i versió docent vigent. |
| [STAV](https://chlorofil.fr/diplomes/secondaire/bac-techno) | [Avís](https://chlorofil.fr/mentions-legales) insuficient per validar tots els components. | Contrastar annexos normatius i drets per versió. |
| [Gap, 549,11 km](https://www.voldoiseau.com/commune/gap/) · [0050134U i 0050158V](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24, possible duplicat FR. | Confirmar UAI vigent, oferta per etapa, diferències i drets. |
| [La Bâtie-Neuve, 556,53 km](https://www.voldoiseau.com/commune/la-batie-neuve/) · [0050090W](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24, possible duplicat FR. | Confirmar UAI vigent, oferta per etapa, diferències i drets. |
| [Saint-Bonnet-en-Champsaur, 558,42 km](https://www.voldoiseau.com/commune/saint-bonnet-en-champsaur/) · [0050145F](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24, possible duplicat FR. | Confirmar UAI vigent, oferta per etapa, diferències i drets. |
| [Chorges, 559,69 km](https://www.voldoiseau.com/commune/chorges/) · [0050481W i 0050482X](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24, possible duplicat FR. | Confirmar UAI vigent, oferta per etapa, diferències i drets. |
| [Ancelle, 561,46 km](https://www.voldoiseau.com/commune/ancelle/) · [0050410U](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24, possible duplicat FR. | Confirmar UAI vigent, oferta per etapa, diferències i drets. |
| [Savines-le-Lac, 566,05 km](https://www.voldoiseau.com/commune/savines-le-lac/) · [0050579C](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24, possible duplicat FR. | Confirmar UAI vigent, oferta per etapa, diferències i drets. |
| [Crots, 570,63 km](https://www.voldoiseau.com/commune/crots/) · [0050093Z](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24, possible duplicat FR. | Confirmar UAI vigent, oferta per etapa, diferències i drets. |
| [Embrun, 574,27 km](https://www.voldoiseau.com/commune/embrun/) · [0050164B, 0050533C i 0050174M](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Registre 2023–24, possible duplicat FR. | Confirmar UAI vigent, oferta per etapa, diferències i drets. |

## Proves i represa

[0.9.95 (113), Actions correcta](https://github.com/blas-llavero/lectav/actions/runs/53203082401). SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos controlats i 32 casos invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Només s’han modificat controls, proves i documentació. Sense recompilació ni prova física. Pendent continuïtat del certificat amb .94.

Radi parcial de 546,90 a 574,27 km. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als ajuntaments. Reprendre ES-CT, altres famílies, certificats, URV, STAV i buits interiors abans de [Guillestre, 590,53 km](https://www.voldoiseau.com/commune/guillestre/) i [La Roche-de-Rame, 592,79 km](https://www.voldoiseau.com/commune/la-roche-de-rame/).
