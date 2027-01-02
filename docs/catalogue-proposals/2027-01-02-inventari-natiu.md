# 2 de gener de 2027 · Continuïtat de matèries i inventari natiu

[Lot anterior](2027-01-02-comerc-datastore.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/9ed521039d3175b735c094025f4f247444db5b7c). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

**Cap alta.** Tarragona (0 km) i Reus (uns 12 km) comparteixen aquestes regles ES-CT. Les propostes següents són casos de prova per al selector. No creen cursos, variants territorials ni hores noves.

## Casos curriculars

Síntesi pròpia de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptar i redistribuir amb ús comercial, reconeixement i indicació de canvis, inclosos els drets de base de dades que pugui concedir el titular. Sense material extern.

- [Batxillerat, 6 de juliol de 2026, pp. 38–39](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=38). En humanitats i ciències socials, provar el pas de Matemàtiques Aplicades a les Ciències Socials I a Llengua i Cultura Llatines II i el recorregut invers. No imposar automàticament la continuació d’una matèria de modalitat. Una pendent de primer continua pendent si no es recupera o se’n formalitza la substitució. Si s’accedeix excepcionalment a la segona part sense haver cursat la primera, preveure orientació del centre.
- [FP, 10 de juny de 2026, p. 9](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=9). Per a SMX, ASIX, DAM i DAW, separar la temporització del mòdul de la durada estimada de cada activitat. Una activitat vinculada a diversos resultats d’aprenentatge ha de comptar una sola vegada. La guia acredita l’estructura de la programació, però no proporciona per si sola el detall reutilitzable de cada títol.
- [Adults, 10 de juny de 2026, p. 13](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13). A COMPETIC 3, distingir l’oferta anual mínima del centre de la matrícula trimestral. Admetre més d’una competència al mateix trimestre quan l’organització, les vacants i la prioritat de la llista d’espera ho permetin. No dividir les 105 hores uniformement entre competències.

## Auditoria de les versions 0.9.94 i 0.9.95

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara androidx.graphics:graphics-path:1.0.1 sota Apache-2.0. [Publicació de la versió, 1 de maig de 2024](https://developer.android.com/jetpack/androidx/releases/graphics). El [CMakeLists.txt](https://github.com/androidx/androidx/blob/41307043626e328f7f20c58bbb2136326b9473c1/graphics/graphics-path/src/main/cpp/CMakeLists.txt) de la revisió inspeccionada associa libandroidx.graphics.path.so a [Conic.cpp](https://github.com/androidx/androidx/blob/41307043626e328f7f20c58bbb2136326b9473c1/graphics/graphics-path/src/main/cpp/Conic.cpp), [PathIterator.cpp](https://github.com/androidx/androidx/blob/41307043626e328f7f20c58bbb2136326b9473c1/graphics/graphics-path/src/main/cpp/PathIterator.cpp), [pathway.cpp](https://github.com/androidx/androidx/blob/41307043626e328f7f20c58bbb2136326b9473c1/graphics/graphics-path/src/main/cpp/pathway.cpp). Les tres capçaleres indiquen Apache-2.0, llicència oberta. Aquesta prova es limita a la revisió enllaçada.

Comparació byte a byte de lib/ABI/libandroidx.graphics.path.so descomprimit. Els quatre fitxers coincideixen entre els dos APK.

| ABI | SHA-256 |
|---|---|
| arm64-v8a | `41e9a793c43a0f4fddb19e33f346bace464f30f888ba7b9eaf96294ea115bfb6` |
| armeabi-v7a | `41399eba6fc2a60f6f14642375c1824f3cf25eb8fec7397d753730a3ceda3e2b` |
| x86 | `eb0570b41fd3bff25d8204a967c03bd7550719e768b791f680cc40cbe35f29af` |
| x86_64 | `4e56c996f13670e70082658de7880c4020eabf4f25e43387f88ed78a713fc9f0` |

El [control](../../catalogue/check-apk.py) exigeix les dotze rutes natives, contrasta els vuit binaris de Graphics Path i DataStore amb l’inventari observat i comprova la capçalera ELF de la veu compilada per a cada ABI. La capçalera no acredita autoria ni integritat del codi. Les [cinc proves noves](../../catalogue/test-apk-inventory.py) cobreixen una biblioteca afegida, una d’absent, una modificació de cada dependència i una arquitectura intercanviada.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Graphics Path](https://developer.android.com/jetpack/androidx/releases/graphics) | No està acreditada la correspondència exacta entre la revisió i els binaris. | Contrastar AAR 1.0.1, fonts de la versió i avisos abans de coordinar possibles retirades amb desenvolupament i el xat. |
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
| [villar-saint-pancrace, 604,81 km](https://www.voldoiseau.com/commune/villar-saint-pancrace/) · [0050461Z](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [puy-saint-pierre, 605,76 km](https://www.voldoiseau.com/commune/puy-saint-pierre/) · [0050244N](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [briancon, 607,46 km](https://www.voldoiseau.com/commune/briancon/) · [0050412W, 0050483Y, 0050127L, 0050152N, 0050091X, 0050411V, 0050493J i 0050151M](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [val-des-pres, 613,32 km](https://www.voldoiseau.com/commune/val-des-pres/) · [0050070Z](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [nevache, 614,76 km](https://www.voldoiseau.com/commune/nevache/) · [0050222P](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |
| [montgenevre, 614,96 km](https://www.voldoiseau.com/commune/montgenevre/) · [0050595V i 0050140A](https://www.ac-aix-marseille.fr/media/31053/download#page=22) | Possible duplicat FR, registre de 2023–24. | Confirmar UAI, oferta vigent, diferència curricular i drets. |

## Proves i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. APK SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos i 37 casos negatius d’APK. Les files dels 36 paquets aprovats apareixen una vegada cadascuna al territori corresponent. 282 ES, 73 ES-CT i 35 FR. Sense recompilació ni canvis funcionals. Pendents prova física i continuïtat de signatura amb .94.

Radi parcial de 599,80 a 614,96 km per Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als ajuntaments. Reprendre ES-CT, altres famílies, certificats, URV, STAV i buits interiors i transfronterers abans de [Fourneaux, 630,17 km](https://www.voldoiseau.com/commune/fourneaux-73/) i [Modane, 632,12 km](https://www.voldoiseau.com/commune/modane/).
