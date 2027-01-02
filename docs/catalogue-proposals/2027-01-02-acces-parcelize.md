# 2 de gener de 2027 · Accés a grau superior i Parcelize

[Lot anterior](2027-01-02-escola-dex.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/fb8d2fecff8d951e7a9e988d377f2c29f1249945). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Les 73 entrades dels 14 paquets catalans tornen a coincidir amb assets/territories.json de la 0.9.95. El [curs preparatori](../../catalogue/approved/es-ct-preparacio-gs-1.json) ja té l’identificador ct-prep-gs. No crear un curs per cada família.

Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. [Seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) per a ús comercial, adaptació i redistribució amb reconeixement, inclosos els drets de base de dades que pugui concedir el titular. Sense material extern.

### Propostes per al selector

- [Batxillerat, §1.11, p. 17](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=17), 6 de juliol de 2026. Distingir la doble titulació simultània amb ensenyaments esportius o arts plàstiques i disseny de grau mitjà. Els tres cursos requereixen una distribució pròpia d’un centre o agrupació autoritzada. No derivar-la repartint els dos cursos ordinaris.
- [FP, p. 13 i 21](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=13). A SMX, ASIX, DAM i DAW distingir l’exempció de l’estada d’una convalidació de mòdul. En el pla iniciat el 2024–25, l’exempció total de les estades no altera la qualificació final del mòdul. Les reduccions parcials afecten la pràctica de l’alumne i no modifiquen la durada curricular comuna.
- [Adults, p. 7–9](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=7), 10 de juny de 2026. Contrast visual de les columnes de la [taula de la p. 9](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=9). Per a Informàtica i comunicacions de grau superior, orientar cap a A o C. Per a Sanitat, B. Per a Seguretat i medi ambient, B o C. En cada cas seleccionar dues matèries de la mateixa opció. Aquest mapa d’accés no assigna hores ni RA a cap cicle i no s’aplica a SMX.

### Control d’exportació

[Validador](../../catalogue/approved.mjs) i [proves](../../catalogue/test-release-assets.mjs). Es protegeixen les quatre comunes, les tres alternatives de cadascun dels grups A, B i C, l’obligatòria de D i la tutoria. D reutilitza una de les tres de B. El recorregut individual ordinari suma 18 hores setmanals de matèries i una de tutoria no avaluable. Les 594 hores del curs exclouen la tutoria. Les quinze files disponibles no s’han de sumar.

Vuit alteracions rebutjades després de recalcular l’empremta temporal. Es cobreixen durada, font, confusió d’hores setmanals amb anuals, nombre de matèries d’A, vincle B–D, substitució de B per C, avaluació de tutoria i duplicació d’una opció. No s’ha modificat el selector Android ni la base estatal.

## Auditoria retroactiva

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara kotlin-parcelize-runtime i kotlin-android-extensions-runtime 1.9.22 d’org.jetbrains.kotlin sota Apache-2.0 oberta. [Llicència del projecte](https://github.com/JetBrains/kotlin/blob/v1.9.22/license/LICENSE.txt). La [configuració de Parcelize](https://github.com/JetBrains/kotlin/blob/v1.9.22/plugins/parcelize/parcelize-runtime/build.gradle.kts) declara com a dependència [Android Extensions](https://github.com/JetBrains/kotlin/blob/v1.9.22/plugins/android-extensions/android-extensions-runtime/build.gradle.kts). Conservar les dues atribucions.

En cadascun dels 16 APK de 0.9.50–60 i 0.9.91–95, nou descriptors amb prefix `Lkotlinx/parcelize/` i dotze amb `Lkotlinx/android/`, sense duplicats. Recorregut class_defs, type_ids i string_ids de tots els DEX. SHA-256 dels 21 descriptors ordenats per bytes i units amb LF sense salt final `86ded13210153a1e888fec914af2fbcd21e888e29716e2bf4df3d235d733a62d`. Tots contenen el [text Apache](../../app/src/main/assets/licenses/Apache-2.0.txt) ignorant blancs en almenys una entrada amb «licen» al nom. Onze (.56–60 i .91–95) declaren les dues coordenades a Runtime.txt. No s’han fet retirades.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Parcelize](https://github.com/JetBrains/kotlin/blob/v1.9.22/plugins/parcelize/parcelize-runtime/) | Els noms de classe no acrediten la identitat dels JAR ni els avisos, especialment .50–55. | Contrastar binaris i NOTICE abans de coordinar possibles retirades amb desenvolupament i el xat. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets incerts. | Verificar hores i RA per perfil. |
| [COMPETIC 3](https://gencat.cat/ensenyament/eac/pdf/FANR____COM3_ES.pdf) | Sense permís específic verificat per a la fitxa. | Verificar drets, codis i hores per competència amb la [guia vigent](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13). |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/es/soc/com-ens-organitzem/centres-propis-formacio-cifo-cfpa/centres-dinnovacio-i-formacio-ocupacional-cifo/cifo-tarragona/cifo-tarragona-oferta-formativa/) | Oferta de 2026. | Contrastar certificats de 2027 i drets. |
| [URV](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/CURS%202025%202026/CFGS%20curs%202025-26.pdf#page=95) | Taula antiga. | Verificar 1723, RUCT 2501674, màsters de Reus i drets de 2026–27. |
| [URV Reus](https://catalegestudis.urv.cat/es/centres/facultad-de-economia-y-empresa/) | El directori no acredita drets dels plans. | Verificar pla vigent i RUCT per màster. |
| [URV Tarragona](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | Drets del pla sense verificar. | Confirmar 1723, RUCT i versió docent vigent. |
| [STAV](https://chlorofil.fr/diplomes/secondaire/bac-techno) | [Avís](https://chlorofil.fr/mentions-legales) insuficient per validar tots els components. | Contrastar annexos normatius i drets per versió. |
| [Trescléoux, 512,05 km](https://www.voldoiseau.com/commune/trescleoux/) · [0050067W](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Referència antiga, possible duplicat FR. | Confirmar UAI vigent, oferta, diferències i drets. |
| [Sisteron, 514,23 km](https://www.voldoiseau.com/commune/sisteron/) · [sector antic](https://www.ac-aix-marseille.fr/media/15700/download#page=15) | Referència antiga, possible duplicat FR. | Confirmar UAI vigent, oferta, diferències i drets. |
| [Mison, 514,46 km](https://www.voldoiseau.com/commune/mison/) · [xarxa antiga](https://bulacad.ac-aix-marseille.fr/uploads/BA/BA389S/BASPE_389.pdf?ts=1775012673#page=27) | Referència antiga, possible duplicat FR. | Confirmar UAI vigent, oferta, diferències i drets. |
| [Garde-Colombe, 515,04 km](https://www.voldoiseau.com/commune/garde-colombe/) | Adscripció sense confirmar. | Confirmar UAI vigent, oferta, diferències i drets. |
| [Laragne-Montéglin, 515,74 km](https://www.voldoiseau.com/commune/laragne-monteglin/) · [0050468G](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Referència antiga, possible duplicat FR. | Confirmar UAI vigent, oferta, diferències i drets. |
| [Le Poët, 518,55 km](https://www.voldoiseau.com/commune/le-poet/) · [0050414Y](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Referència antiga, possible duplicat FR. | Confirmar UAI vigent, oferta, diferències i drets. |
| [Lazer, 519,11 km](https://www.voldoiseau.com/commune/lazer/) | Adscripció sense confirmar. | Confirmar UAI vigent, oferta, diferències i drets. |
| [Ventavon, 524,85 km](https://www.voldoiseau.com/commune/ventavon/) · [0050078H](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Referència antiga, possible duplicat FR. | Confirmar UAI vigent, oferta, diferències i drets. |

## Proves i represa

[0.9.95 (113), Actions correcta](https://github.com/blas-llavero/lectav/actions/runs/53203082401). SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos controlats i 32 casos invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Només s’han modificat controls, proves i documentació. Sense recompilació ni prova física. Pendent continuïtat del certificat amb .94.

Radi parcial de 508,12 a 524,85 km. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als ajuntaments. Reprendre ES-CT, altres famílies, certificats, URV, STAV i buits interiors abans d’[Aspres-sur-Buëch, 527,38 km](https://www.voldoiseau.com/commune/aspres-sur-buech/) i [Monêtier-Allemont, 528,24 km](https://www.voldoiseau.com/commune/monetier-allemont/).
