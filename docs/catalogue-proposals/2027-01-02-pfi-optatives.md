# 2 de gener de 2027 · PFI, optatives i JetBrains Annotations

[Lot anterior](2027-01-02-geso-batxibac.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/bdb5410ac4d94d969d266b8a29e14c6f28427164). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptació i redistribució comercial amb reconeixement i indicació de canvis, inclosos els drets de base de dades que pugui concedir el titular.

- [Batxillerat, 6 de juliol de 2026, apartat 1.11, p. 17](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=17). Proposta per al selector de doble titulació amb grau mitjà esportiu o d’arts plàstiques i disseny. Comprovar l’autorització del centre o del conjunt de centres. Els dos primers anys combinen el cicle amb les matèries de primer de batxillerat. El tercer correspon a segon de batxillerat. Enllaçar els dos itineraris sense duplicar matèries ni extrapolar aquesta via a SMX.
- [FP, 10 de juny de 2026, pp. 7–8](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=7). Quan una optativa provingui d’un altre cicle, comprovar el mateix grau i les 33, 66 o 99 hores totals al cicle d’origen. Impartir-la al centre encara que tingui estada associada a l’origen. Cas de prova proposat per a ASIX, DAM i DAW — coincidir en grau i durada no acredita l’oferta ni permet traslladar automàticament hores d’empresa. Rebutjar el trasllat directe de grau superior a SMX per aquesta via.
- [PFI, 14 de juliol de 2026, pp. 5–6](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_PFI.pdf#page=5). Els blocs aprovats de [formació general](../../catalogue/approved/es-ct-via-pfi-1.json) i [PRL i Projecte](../../catalogue/approved/es-ct-via-pfi-comu-1.json) cobreixen 315 + 55 = 370 h. Les 595 h específiques ja inclouen les 200 h d’estada. Amb les 35 h de tutoria, el total és de 1.000 h. Cal superar PRL abans de començar l’estada. No confondre aquest mòdul amb el resultat d’aprenentatge de prevenció d’altres cicles.

Les [dotze proves noves](../../catalogue/test-release-assets.mjs) alteren la font, l’abast, les hores, el període, els identificadors i el còmput de l’estada als dos paquets PFI. El [validador](../../catalogue/approved.mjs) rebutja les còpies de prova amb empremtes recalculades. Les propostes de selector no s’han activat a l’aplicació.

## Revisió retroactiva

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara org.jetbrains:annotations:23.0.0 sota Apache-2.0. La [capçalera de NotNull.java](https://github.com/JetBrains/java-annotations/blob/23.0.0/common/src/main/java/org/jetbrains/annotations/NotNull.java) confirma aquesta llicència oberta per al fitxer. Tots dos APK, 0.9.94 i 0.9.95, contenen la coordenada una vegada, el descriptor de NotNull a classes5.dex i les condicions de [LICENSE.txt](https://github.com/JetBrains/java-annotations/blob/23.0.0/LICENSE.txt) a assets/licenses/Apache-2.0.txt, comparades per paraules fins a l’apèndix. El descriptor no identifica per si sol la versió binària.

Cap dels dos APK conté la cadena xtec.gencat.cat a assets/territories.json ni a assets/catalogue-notices.txt. Això no descarta còpies sense URL. No s’ha retirat cap fitxer.

## Restriccions confirmades

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Catàleg web d’optatives XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/moduls-prof-hores-optatius/) · [Avís legal](https://xtec.gencat.cat/ca/avis-legal/) | Ús personal no comercial i modificació prohibida per al contingut web subjecte a l’avís. | Verificar per separat cada document, titular i permís de base de dades o trobar una font oberta equivalent. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |

## Drets o vigència pendents

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [JetBrains Annotations](https://github.com/JetBrains/java-annotations/tree/23.0.0) | Identitat exacta del JAR pendent. | Contrastar metadades i empremta de la dependència resolta. |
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
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets incerts. | Verificar hores i RA per perfil. |
| [COMPETIC 3](https://gencat.cat/ensenyament/eac/pdf/FANR____COM3_ES.pdf) | Sense permís específic verificat per a la fitxa. | Verificar drets, codis i hores per competència amb la [guia vigent](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13). |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/es/soc/com-ens-organitzem/centres-propis-formacio-cifo-cfpa/centres-dinnovacio-i-formacio-ocupacional-cifo/cifo-tarragona/cifo-tarragona-oferta-formativa/) | Oferta de 2026. | Contrastar certificats de 2027 i drets. |
| [URV](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/CURS%202025%202026/CFGS%20curs%202025-26.pdf#page=95) | Taula antiga. | Verificar 1723, RUCT 2501674, màsters de Reus i drets de 2026–27. |
| [URV Reus](https://catalegestudis.urv.cat/es/centres/facultad-de-economia-y-empresa/) | El directori no acredita drets dels plans. | Verificar pla vigent i RUCT per màster. |
| [URV Tarragona](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | Drets del pla sense verificar. | Confirmar 1723, RUCT i versió docent vigent. |
| [STAV](https://chlorofil.fr/diplomes/secondaire/bac-techno) | [Avís](https://chlorofil.fr/mentions-legales) insuficient per validar tots els components. | Contrastar annexos normatius i drets per versió. |
| [les-chapelles, 665,79 km](https://www.voldoiseau.com/commune/les-chapelles/) · [directori acadèmic](https://www1.ac-grenoble.fr/media/16912/download#page=15) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència curricular i drets. |
| [val-d-isere, 668,56 km](https://www.voldoiseau.com/commune/val-d-isere/) · [directori acadèmic](https://www1.ac-grenoble.fr/media/16912/download#page=16) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència curricular i drets. |
| [bourg-saint-maurice, 670,34 km](https://www.voldoiseau.com/commune/bourg-saint-maurice/) · [directori acadèmic](https://www1.ac-grenoble.fr/media/16912/download#page=16) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència curricular i drets. |
| [seez, 672,33 km](https://www.voldoiseau.com/commune/seez/) · [directori acadèmic](https://www1.ac-grenoble.fr/media/16912/download#page=16) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència curricular i drets. |
| [villaroger, 673,86 km](https://www.voldoiseau.com/commune/villaroger/) · [directori acadèmic](https://www1.ac-grenoble.fr/media/16912/download#page=16) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència curricular i drets. |
| [montvalezan, 673,96 km](https://www.voldoiseau.com/commune/montvalezan/) · [directori acadèmic](https://www1.ac-grenoble.fr/media/16912/download#page=16) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència curricular i drets. |
| [sainte-foy-tarentaise, 674,17 km](https://www.voldoiseau.com/commune/sainte-foy-tarentaise/) · [directori acadèmic](https://www1.ac-grenoble.fr/media/16912/download#page=15) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència curricular i drets. |

## Proves i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. APK SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos de distribució i 48 casos negatius d’APK. Cada fila aprovada apareix una sola vegada al territori corresponent de la 0.9.95. 282 ES, 73 ES-CT i 35 FR. Sense recompilació ni canvis funcionals. Pendents prova física i continuïtat del certificat amb .94.

Radi parcial de 666,90 a 674,17 km amb revisió interior de Les Chapelles. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als punts municipals. Reprendre ES-CT, certificats, URV, STAV i buits interiors i transfronterers abans de [Les Contamines-Montjoie, 684,68 km](https://www.voldoiseau.com/commune/les-contamines-montjoie/) i [Saint-Gervais-les-Bains, 689,68 km](https://www.voldoiseau.com/commune/saint-gervais-les-bains/).
