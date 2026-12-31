# LECTAV · 31/12/2026 · Exportació, versions inicials i tram parcial 265–270 km

[Informe anterior](2026-12-31-0524-registre-base.md) · [main examinada](https://github.com/blas-llavero/lectav/tree/1eba50a6c625ad7fca20cf60b4725c4523cb9b98). Aportacions originals de l’informe sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Fonts i components amb drets propis. Codi GPL-3.0-or-later.

## Resultat

Cap alta ni retirada. [0.9.91 (109) · Actions correcta](https://github.com/blas-llavero/lectav/actions/runs/52843135150). 282 registres ES, 72 ES-CT i 35 FR. SHA-256 `d5fbf476d2e414c2ab231951c4b5472601176a8ceba2ad3627a2a979683ce249`. Sense canvis de funcionament ni de dades distribuïdes, no es repeteix la compilació.

El [control de l’APK](../../catalogue/check-apk.py) abans prenia la llista de fitxers esperats directament del directori exportat. Una incorporació simultània a aquest directori i a l’APK podia passar inadvertida. Ara contrasta les rutes i les empremtes amb [release-pins.json](../../catalogue/release-pins.json), rebutja enllaços simbòlics i conserva la verificació separada de les dues sortides generades, catàleg i avisos.

Han passat node catalogue/check-data-rights.mjs, node catalogue/release-assets.mjs, [12 casos negatius d’exportació](../../catalogue/test-release-assets.mjs), la verificació dels 79 recursos i [8 casos negatius de l’APK o de la carpeta exportada](../../catalogue/test-apk-inventory.py). Els tres casos nous cobreixen una base afegida a tots dos llocs, un enllaç i un avís alterat. Còpia reconstruïda amb recursos recuperats parcialment de l’APK. Sense repetir Gradle ni la selecció en dispositiu. Es mantenen les proves ES-CT, la separació estatal i l’API opcional. Pendent continuïtat del certificat de la .90 a la .91.

## Auditoria retroactiva

Comparació de còpies locals amb la .91 per territori, identificador i fila JSON completa d’assets/territories.json. Cap fila absent o modificada a la .91 respecte de les tres mostres.

| Versió | ES | ES-CT |
|---|---:|---:|
| 0.9.57 | 0 | 0 |
| 0.9.58 | 5 | 0 |
| 0.9.60 | 8 | 12 |

En cada mostra coincideixen les 194 rutes d’assets i 191 continguts byte per byte. Les diferències són territories.json, catalogue-notices.txt i lectav-voices.zip. En descomprimir les veus, les 400 entrades coincideixen amb la primera empremta de [VOICE_SETS](../../catalogue/check-apk.py). Els 12 binaris natius també coincideixen byte per byte per ruta a arm64-v8a, armeabi-v7a, x86 i x86_64.

| Fitxer sota lib per arquitectura | Abast i prova |
|---|---|
| libandroidx.graphics.path.so | [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara graphics-path 1.0.1, Apache-2.0. [Capçalera del component](https://android.googlesource.com/platform/frameworks/support/%2B/8565e93419663642b605c5c5d0b6630ff916f7dd/graphics/graphics-path/src/main/cpp/pathway.cpp). |
| libdatastore_shared_counter.so | Mateix registre, datastore-core-android 1.1.7, Apache-2.0. [Interfície del comptador](https://android.googlesource.com/platform/frameworks/support/%2B/a258f64f59784a3f19709c5d515d2dc55af1734f/datastore/datastore-core/src/androidMain/kotlin/androidx/datastore/core/SharedCounter.android.kt). |
| liblectavvoice.so | [Compilació](../../app/speech/build.sh) i [revisió de veu](2026-12-31-0222-veus-historic.md). GPL-3.0-or-later per al codi propi i eSpeak NG. Avís Unicode separat. |

Les capçaleres acrediten la llicència del codi consultat. Queda pendent reproduir els binaris des de les revisions exactes. Cap nova restricció no comercial identificada en aquestes mostres. Coordinar qualsevol retirada amb desenvolupament i el xat del projecte.

## Represa curricular

Tarragona i normes aplicables a 0 km, Reus a uns 12,1 km. Haversine amb radi terrestre 6.371 km des de 41,1189 N, 1,2445 E fins a la seu municipal.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Batxillerat](https://documents.espai.educacio.gencat.cat/documents_publics/Infografia_canvis_Decret_Batxillerat_2026.pdf) | La informació de primer no resol l’oferta de segon. | Verificar Estada a l’Empresa per curs i modalitat abans de repetir l’opció. |
| [XTEC](https://xtec.gencat.cat/ca/avis-legal/) | Ús personal no comercial del portal. | Separar els permisos de cada document extern. |
| [SMX](https://repositori.educacio.gencat.cat/handle/20.500.12694/6109) · [ASIX](https://repositori.educacio.gencat.cat/handle/20.500.12694/6111) · [DAM](https://repositori.educacio.gencat.cat/handle/20.500.12694/6101) · [DAW](https://repositori.educacio.gencat.cat/handle/20.500.12694/4764) | Drets específics i vigència dels annexos sense confirmar. | Contrastar metadades, cohort i normativa de mòduls, hores i RA. |
| [DAW, perfil](https://repositori.educacio.gencat.cat/handle/20.500.12694/6104) | Possible solapament amb el títol general. | Verificar diferències del perfil i permisos propis. |
| [Certificats SOC](https://serveiocupacio.gencat.cat/ca/persones/vull-formar-me/cercadors-formacio-especialitats/cercador-integrat/) | Una oferta formativa no acredita equivalència amb el grau C. | Conciliar codi, norma i mòduls amb les referències IFC. |
| [Canal Universitats](https://universitats.gencat.cat/ca/detalls/oferta/1421-Enginyeria-Informatica) · [AQU](https://estudis.aqu.cat/euc/ca/Titulacions/Fitxa?titulacioId=9816) · [BOE](https://www.boe.es/diario_boe/txt.php?id=BOE-A-2013-8368) | Risc de confondre identificadors d’oferta, avaluació i titulació. | Verificar RUCT, modificacions i drets del pla vigent de la URV. |
| [Bages, Aude, 265,4 km](https://www.voldoiseau.com/commune/bages-11/) · [Acadèmia de Montpeller](https://www.ac-montpellier.fr/media/41761/download#page=2) | L’adscripció escolar no acredita una variant de la base FR. | Distingir el municipi homònim dels Pirineus Orientals i verificar oferta pròpia. |

Reprendre ES-CT, altres famílies, PFI, certificats, URV, CFA, STAV i trams parcials abans de 270–275 km. Completar la mostra amb la .59 i les .61–73 si són accessibles.
