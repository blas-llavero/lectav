# 2 de gener de 2027 · Segona modalitat, FP i auditoria de DataStore

[Informe anterior](2027-01-02-exclusions-rde.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/f4ce2214e8c4b06b75de320a5c40e82cf8674402). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts i els components de tercers conserven els seus drets.

**Cap alta.** A Tarragona (0 km) i Reus (uns 12 km) les dues propostes afecten la selecció dins d’ES-CT. No justifiquen duplicar els itineraris ni crear subdivisions.

## Propostes verificades per al selector

Síntesi i casos de prova propis a partir de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptar i redistribuir amb ús comercial, reconeixement i indicació dels canvis, inclosos els drets de base de dades que pugui concedir el titular. No s’hi incorporen materials externs.

- [Batxillerat, 6 de juliol de 2026, apartats 6.2.4 i 6.2.5, p. 42](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=42). Distingir el canvi de règim durant el curs de l’obtenció d’una altra modalitat després de titular-se. En passar de diürn a nocturn o a distància, aplicar el currículum de destinació i mantenir curs i còmput de superades i pendents. Per a una segona modalitat, validar tres matèries de primer i tres de segon, amb l’obligatòria de cada curs. Si es fan en un sol any, conservar les dependències de primer. Cursar matèries soltes per accedir a FP no ha d’activar automàticament la segona modalitat.
- [FP, 10 de juny de 2026, pp. 8–9](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=8). A SMX, ASIX, DAM i DAW, distingir l’idioma de les activitats de la llengua de la interfície. El centre planifica activitats en anglès en almenys un mòdul diferent dels de llengua anglesa o segona llengua estrangera. Provar que dos centres puguin escollir mòduls diferents sense duplicar el cicle ni crear hores o resultats d’aprenentatge.

## Controls de distribució

Els [controls compartits](../../catalogue/approved.mjs) del generador comproven ara la versió 1, territori ES sense regió, fonts ordenades, grau, identificadors i seqüència de mòduls dels paquets [gestió i comerç](../../catalogue/approved/es-fp-gestion-comercio-1.json) i [vendes i logística](../../catalogue/approved/es-fp-ventas-logistica-1.json). Els codis compartits entre cicles no equivalen a itineraris duplicats. Les hores a zero indiquen que aquestes referències no distribueixen hores. No se’n dedueix cap horari català.

Les [dotze proves noves](../../catalogue/test-release-assets.mjs) alteren grau, font, presència o substitució de mòduls, etiqueta territorial i hores amb empremtes recalculades. Totes rebutjades. No atorguen permisos nous.

## Revisió retroactiva

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) de main i assets/licenses/Runtime.txt dels APK 0.9.94 i 0.9.95 coincideixen (SHA-256 `e7759d4bd77859809bd043f15733ad126096a984be67c1c4861737e1c4345029`). Declaren dotze coordenades DataStore 1.1.7. Els quatre marcadors META-INF d’AndroidX DataStore dels dos APK indiquen 1.1.7. [Versió publicada](https://developer.android.com/jetpack/androidx/releases/datastore#1.1.7) i [Apache-2.0 del projecte](https://github.com/androidx/androidx/blob/41307043626e328f7f20c58bbb2136326b9473c1/LICENSE.txt), oberta per al codi cobert. Comparació directa de lib/ABI/libdatastore_shared_counter.so descomprimit, idèntic per arquitectura entre les dues versions.

| ABI | SHA-256 |
|---|---|
| arm64-v8a | `d3e48717c9aa147e0ab21063ba0e8e0211cabf8bf40b222640829519edbf58e1` |
| armeabi-v7a | `716c5d8d2cac8ca0edf65da8f139c7886b726ac79d542a14edeb94994ba6d3dc` |
| x86 | `cd4a1649e2c8350703146f94a6ee2bf4c3c8c9f172159f805b61a4a2abdf0659` |
| x86_64 | `fb6c9208988c49ae94943bc3236fa763ba584722e044fa4ea9a12d2941027105` |

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [DataStore](https://developer.android.com/jetpack/androidx/releases/datastore) | Procedència exacta dels binaris i avisos específics sense verificar. | Comparar amb AAR, JAR, NOTICE i versions històriques. Coordinar qualsevol retirada amb desenvolupament i el xat. |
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
| [chateauroux-les-alpes, 579,40 km](https://www.voldoiseau.com/commune/chateauroux-les-alpes/) · [0050128M](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [risoul, 588,85 km](https://www.voldoiseau.com/commune/risoul/) · [0050141B](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [eygliers, 589,55 km](https://www.voldoiseau.com/commune/eygliers/) · [0050129N](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [guillestre, 590,53 km](https://www.voldoiseau.com/commune/guillestre/) · [0050137X i 0050159W](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [la-roche-de-rame, 592,79 km](https://www.voldoiseau.com/commune/la-roche-de-rame/) · [0050101H](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [saint-martin-de-queyrieres, 599,80 km](https://www.voldoiseau.com/commune/saint-martin-de-queyrieres/) · [0050256B](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |

## Verificació i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. APK SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Cada fila dels 36 paquets aprovats apareix una sola vegada al territori corresponent. 282 ES, 73 ES-CT i 35 FR. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos i 32 casos negatius d’APK. Sense canvi funcional ni recompilació. Queden pendents la prova en dispositiu i la continuïtat del certificat amb .94.

Radi parcial de 574,27 a 599,80 km per Haversine amb R de 6.371 km, des de 41,1189 N i 1,2445 E fins als ajuntaments. Reprendre primer ES-CT, certificats, URV, STAV i buits interiors. Després [Puy-Saint-Pierre, 605,76 km](https://www.voldoiseau.com/commune/puy-saint-pierre/) i [Briançon, 607,46 km](https://www.voldoiseau.com/commune/briancon/).
