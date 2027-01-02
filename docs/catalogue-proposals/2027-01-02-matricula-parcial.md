# 2 de gener de 2027 · Matrícula parcial i fitxers auxiliars de l’APK

[Lot anterior](2027-01-02-inventari-natiu.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/0c536163d27e877cfd8292768cc62795311b25ae). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptació i redistribució comercial amb reconeixement i indicació de canvis, inclosos els drets de base de dades que pugui concedir el titular. Sense material extern.

- [Batxillerat, 6 de juliol de 2026, pp. 11–12](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=11). Contrast amb les [optatives aprovades](../../catalogue/approved/es-ct-optatives-2.json). A primer ja consta l’Estada a l’Empresa anual o trimestral segons el centre. A segon ja consta amb horari per confirmar. Reutilitzar les dues entrades i evitar extrapolar la periodicitat de primer a segon o duplicar-les per modalitat.
- [FP, 10 de juny de 2026, p. 32](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=32). Per a SMX, ASIX, DAM i DAW, distingir la matrícula parcial per vacants després de la matrícula ordinària en centres sostinguts amb fons públics de l’oferta específica per a un col·lectiu. Proposta de prova per al selector ES-CT — permetre una selecció de mòduls de diversos cicles sense crear un títol nou ni marcar els cicles com a completats. Verificar l’oferta del centre abans de mostrar disponibilitat. Aquesta regla no aporta hores ni resultats d’aprenentatge.
- [Adults, 10 de juny de 2026, p. 12](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=12). Representar la superació del nivell 3 de llengua estrangera d’un CFA com a via d’accés a tercer d’EOI sense prova de nivell. No donar per superat el curs de destinació ni fusionar els dos identificadors.

## Auditoria retroactiva i control

El [control](../../catalogue/check-apk.py) compara ara les rutes i els bytes descomprimits de 89 fitxers auxiliars. Els APK 0.9.94 i 0.9.95 donen el mateix SHA-256 agregat `19fa6bbdfe86c1cd42cef5ca8c7fb46e6bf6616663e8ac3c7581d320c48690ed` segons la funció inventory. Cobertura de 73 fitxers META-INF, 8 de kotlin/, 7 d’org/bouncycastle/ i DebugProbesKt.bin. Es mantenen els controls específics d’avisos i recursos.

- META-INF/com/android/build/gradle/app-metadata.properties indica AGP 8.13.2 en ambdós APK, coherent amb [build.gradle.kts](../../build.gradle.kts) i les [notes oficials](https://developer.android.com/build/releases/agp-8-13-0-release-notes). És una dada de compilació, sense atribuir la llicència de l’eina al catàleg.
- [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara Okio 3.4.0 sota Apache-2.0. En tots dos APK, classes5.dex conté el descriptor d’okio.Buffer i assets/licenses/Apache-2.0.txt té SHA-256 `809fa1ed21450f59827d1e9aec720bbc4b687434fa22283c6cb5dd82a47ab9c0`. La coincidència no identifica la versió binària.
- Les [sis proves noves](../../catalogue/test-apk-inventory.py) rebutgen dades a l’arrel, a META-INF, en una ruta DEX imprevista i en tres rutes de recursos no admeses. A res/ es valida el format de la ruta, no el contingut de cada recurs. L’empremta acredita continuïtat, no permisos.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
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
| [Bardonecchia, 624,57 km](https://www.tuttitalia.it/piemonte/84-bardonecchia/) · [Primaria](https://direzionedidatticalambert.edu.it/la-scuola/organizzazione/25-scuola-primaria-di-bardonecchia) | El directori no acredita drets curriculars. | Verificar codi, base italiana vigent, equivalències i drets abans de crear cap variant. |
| [Fourneaux, 630,17 km](https://www.voldoiseau.com/commune/fourneaux-73/) · [Académie de Grenoble](https://www1.ac-grenoble.fr/media/16912/download#page=17) | Possible duplicat FR. | Verificar UAI, etapa, vigència i drets. |
| [Modane, 632,12 km](https://www.voldoiseau.com/commune/modane/) · [0730049G](https://www1.ac-grenoble.fr/media/24044/download#page=89) | Registre administratiu insuficient per acreditar diferència curricular. | Contrastar oferta actual amb FR i llicència. |

## Proves i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. APK SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos controlats i 43 casos negatius d’APK. 282 ES, 73 ES-CT i 35 FR. Sense canvi funcional ni recompilació. Pendents prova física i continuïtat de signatura amb .94.

Radi parcial de 614,96 a 632,12 km per Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als punts municipals. Reprendre ES-CT, altres famílies, certificats, URV, STAV i buits interiors, inclòs [Saint-André, 629,07 km](https://www.voldoiseau.com/commune/saint-andre-73/), abans de [Villarodin-Bourget, 634,41 km](https://www.voldoiseau.com/commune/villarodin-bourget/) i [Avrieux, 635,86 km](https://www.voldoiseau.com/commune/avrieux/).
