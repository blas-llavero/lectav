# 2 de gener de 2027 · GESO, Batxibac i Kotlin Serialization

[Lot anterior](2027-01-02-semipresencial.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/614b12c980f47ab374832b98bba30a8f6941006b). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptació i redistribució comercial amb reconeixement i indicació de canvis, inclosos els drets de base de dades que pugui concedir el titular.

- [Batxillerat, 6 de juliol de 2026, pp. 10, 12 i 16](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=10). El [Batxibac aprovat](../../catalogue/approved/es-ct-via-batxibac-1.json) ja inclou Llengua i Literatura Franceses i Història de França a primer i segon, amb els noms francesos vinculats. Són quatre relacions de curs i matèria, no quatre itineraris. Conservar les hores sense assignar i evitar crear una còpia per modalitat.
- [FP, 10 de juny de 2026, p. 21](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=21). Proposta per al selector de SMX, ASIX, DAM i DAW. No permetre marcar el Projecte Intermodular com a convalidat. Distingir l’exempció total o parcial de l’estada a l’empresa de la convalidació del mòdul. Una exempció parcial no ha de donar el mòdul per superat ni alterar les hores del pla compartit.
- [Adults, 10 de juny de 2026, p. 5](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=5). L’APK ofereix [dos blocs de GESO](../../catalogue/approved/es-ct-via-geso-1.json) de 595 h. Els 34 mòduls no són seleccionables individualment. Per als supòsits justificats de seguiment a l’IOC des del centre, comprovar el màxim del 50 % sobre els mòduls del trimestre. Exemple propi amb cinc mòduls matriculats en un trimestre. Dos a distància compleixen el límit i tres el superen. No calcular el percentatge sobre els 17 del nivell ni sobre les hores.

Les [dotze proves noves](../../catalogue/test-release-assets.mjs) canvien fonts, nivells, identificadors, durades, recompte, matèries i etiquetes bilingües en còpies temporals amb empremtes recalculades. El [validador](../../catalogue/approved.mjs) les rebutja totes. Els casos de matrícula i exempció descrits més amunt són propostes, sense canvis a la interfície.

## Revisió retroactiva

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara kotlinx-serialization-bom, kotlinx-serialization-core i kotlinx-serialization-core-jvm 1.7.3 sota Apache-2.0. El [fitxer KSerializer.kt](https://github.com/Kotlin/kotlinx.serialization/blob/v1.7.3/core/commonMain/src/kotlinx/serialization/KSerializer.kt) de l’etiqueta v1.7.3 remet a Apache-2.0, llicència oberta. El descriptor de la interfície és present a classes.dex, classes4.dex i classes5.dex de les versions 0.9.94 i 0.9.95. Les referències no demostren tres còpies de la implementació.

En tots dos APK, assets/licenses/Apache-2.0.txt coincideix amb les condicions de [LICENSE.txt](https://github.com/Kotlin/kotlinx.serialization/blob/v1.7.3/LICENSE.txt) fins al final dels termes, separant el text per espais en blanc. L’apèndix d’instruccions del fitxer original no forma part d’aquest avís. Aquest contrast no acredita la procedència exacta dels JAR.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Kotlin Serialization](https://github.com/Kotlin/kotlinx.serialization/blob/v1.7.3/gradle.properties) | La propietat de versió de l’etiqueta indica 1.7.4-SNAPSHOT. | Contrastar metadades de publicació, POM, JAR i avisos de 1.7.3 abans de concloure si hi ha discrepància. |
| [DAW, 4764](https://repositori.educacio.gencat.cat/handle/20.500.12694/4764) | Vigència i permisos sense acreditar. | Verificar versió curricular, drets del document i dels components abans de comparar mòduls i RA. |
| [lectav_logo_approved.webp](../../app/src/main/res/drawable-nodpi/lectav_logo_approved.webp) · [còpia de marca](../../assets/branding/lectav-logo-approved.webp) · [README](../../README.md) | Coincidència de l’objecte Git 605e0c41ed7458ce8fa352573b6a08da72bebf6f amb el recurs de l’APK. L’aprovació visual no concreta la llicència de la il·lustració. | Acreditar autoria i permís de redistribució, adaptació i ús comercial. Coordinar qualsevol retirada amb desenvolupament i el xat. |
| [lectav_launcher_foreground.webp](../../app/src/main/res/drawable-nodpi/lectav_launcher_foreground.webp) | Coincidència de l’objecte Git fdfbe74c83745c40f8a416dae289962cf58ca241 amb l’APK. Drets de la derivació sense verificar. | Contrastar l’original i la llicència específica abans de decidir amb desenvolupament. |
| [GESO, art. 7 i annex 1](https://portaljuridic.gencat.cat/eli/es-ct/d/2009/10/27/161) | La guia no identifica per si sola tots els mòduls. | Contrastar text consolidat, opcionals, codis i règim de reutilització. |
| [Okio](https://github.com/square/okio) | No s’ha recuperat la font exacta de 3.4.0 en aquesta consulta. | Contrastar JAR, etiqueta, llicència i avisos. |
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
| [Val Cenis, 646,07 km](https://www.voldoiseau.com/commune/val-cenis/) · [0730471R, 0730473T, 0730979T i 0731387L](https://www1.ac-grenoble.fr/media/16912/download#page=8) | Diverses seus, possible duplicació de FR. | Contrastar cada UAI, ubicació, vigència, etapa i drets. |
| [Bessans, 659,47 km](https://www.voldoiseau.com/commune/bessans/) · [directori](https://www1.ac-grenoble.fr/media/16912/download#page=16) | El municipi no identifica el pla. | Verificar UAI i diferències respecte de FR. |
| [Tignes, 666,17 km](https://www.voldoiseau.com/commune/tignes/) · [directori](https://www1.ac-grenoble.fr/media/16912/download#page=16) | Dues ubicacions, equivalència incerta. | Verificar UAI, etapes i drets. |
| [Bonneval-sur-Arc, 666,90 km](https://www.voldoiseau.com/commune/bonneval-sur-arc/) · [0730469N](https://www1.ac-grenoble.fr/media/16912/download#page=8) | Possible duplicat FR. | Confirmar oferta vigent i drets. |

## Proves i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. APK SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos de distribució i 48 casos negatius d’APK. Cada fila aprovada apareix una sola vegada al territori corresponent de la 0.9.95. 282 ES, 73 ES-CT i 35 FR. Sense recompilació ni canvis funcionals. Pendents prova física i continuïtat del certificat amb .94.

Radi parcial de 638,03 a 666,90 km. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als punts municipals. Reprendre ES-CT, certificats, URV, STAV i buits interiors i transfronterers abans de [Val-d’Isère, 668,56 km](https://www.voldoiseau.com/commune/val-d-isere/).
