# 2 de gener de 2027 · Formació d’adults i Coroutines

[Lot anterior](2027-01-02-projectes-signatura.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/b83bc922da0fce3996f3222b2559faf3b973902e). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptació i redistribució comercial amb atribució i indicació dels canvis, inclosos els drets de base de dades que pugui concedir el titular.

- [Batxillerat, 6 de juliol de 2026, p. 8](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=8). Proposta per al selector de primer de les cinc vies existents. Comprovar les sis hores setmanals d’optatives en dues o tres franges, amb oferta anual i trimestral. Permetre repetir una matèria trimestral amb temes diferents. Distingir els períodes dins del mateix identificador per evitar duplicar matèries. No aplicar aquest còmput a segon.
- [FP, 10 de juny de 2026, pp. 5–6](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=5). Els [dos blocs transversals](../../catalogue/approved/es-ct-vies-fp-ifc-2.json) de SMX i d’ASIX, DAM i DAW ja figuren a la 0.9.95. En dual general, comptar l’estada dins dels mòduls associats als estàndards de competència sense tornar-la a sumar al total. Cap atribució d’hores estatals o RA a ES-CT.
- [Adults, 10 de juny de 2026, pp. 12–13](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=12). Els tres nivells ja presents de COMPETIC (inicial, 1 i 2) tenen 105, 105 i 140 h. Proposta de calendari opcional per als nivells 1 i 2 quan el centre els organitza per quadrimestres. Passar de 3 a 6 i de 4 a 8 h setmanals respectivament, mantenint totals i identificadors. No generar cursos nous per aquesta variació ni aplicar-la a inicial. Per al nivell 3, l’accés requereix COMPETIC 2 o ACTIC mitjà. L’oferta mínima de tres competències sobre cinc no determina quines ofereix cada centre ni la durada individual.

El [validador](../../catalogue/approved.mjs) comprova ara explícitament la font de cada fila de llengües i COMPETIC. Les [deu proves noves](../../catalogue/test-release-assets.mjs) alteren en còpies temporals de cadascun dels dos paquets de CFA (instrumental i llengües/COMPETIC) la font, hores, nombre de blocs, identificador o setmanes. S’han rebutjat fins i tot recalculant les empremtes. Les propostes de calendari i selector no s’han activat a l’app.

## Revisió retroactiva i signatura

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara Android, BOM, Core JVM i Core de Kotlin Coroutines 1.8.1 sota Apache-2.0. La [llicència de l’etiqueta](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/LICENSE.txt) confirma aquesta llicència oberta del projecte. A les còpies 0.9.94 i 0.9.95, META-INF/kotlinx_coroutines_android.version i META-INF/kotlinx_coroutines_core.version indiquen 1.8.1. El descriptor HandlerDispatcher apareix a classes4.dex. El BOM és informació de gestió de dependències.

El [flux de la compilació](https://github.com/blas-llavero/lectav/blob/524603e1af12ace3d6d4591ac40516a396488505/.github/workflows/android-debug.yml) coincideix amb main. Executa assembleDebug en un entorn temporal i documenta la clau efímera. La verificació amb apksigner valida cada APK individualment. Això explica la [discontinuïtat observada](2027-01-02-projectes-signatura.md). [Documentació Android](https://developer.android.com/studio/publish/app-signing). Cal coordinar amb desenvolupament la continuïtat de signatura i provar la migració amb dades de prova. No s’han canviat claus ni canals, ni retirat fitxers.

## Restriccions confirmades

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Catàleg web d’optatives XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/moduls-prof-hores-optatius/) · [Avís legal](https://xtec.gencat.cat/ca/avis-legal/) | Ús personal no comercial i modificació prohibida per al contingut web subjecte a l’avís. | Verificar per separat cada document, titular i permís de base de dades o trobar una font oberta equivalent. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |

## Drets o vigència pendents

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Coroutines](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/gradle.properties) | La propietat 1.8.1-SNAPSHOT de l’etiqueta no identifica els binaris publicats. | Contrastar metadades de publicació, POM, JAR, empremtes i avisos. |
| [Arxius i dependències anteriors](2027-01-02-projectes-signatura.md) | Revisió incompleta. | Contrastar gràfics, dependències i històric abans de coordinar possibles retirades amb desenvolupament i el xat. |
| [DAW, 4764](https://repositori.educacio.gencat.cat/handle/20.500.12694/4764) | Vigència i permisos sense acreditar. | Verificar versió curricular, drets del document i dels components abans de comparar mòduls i RA. |
| [GESO, art. 7 i annex 1](https://portaljuridic.gencat.cat/eli/es-ct/d/2009/10/27/161) | La guia no identifica per si sola tots els mòduls. | Contrastar text consolidat, opcionals, codis i règim de reutilització. |
| [Accés a grau mitjà, Adults p. 6](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=6) · [FP p. 57](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=57) · [RD 659/2023, art. 109.2](https://www.boe.es/eli/es/rd/2023/07/18/659/con#a109) | Les dues guies indiquen 429 h més tutoria davant un màxim estatal de 400 h. | Verificar el còmput i les possibles excepcions a la Resolució EDU/1855/2024 i les modificacions vigents. No extrapolar a grau superior, art. 113. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets incerts. | Verificar hores i RA per perfil. |
| [COMPETIC 3](https://gencat.cat/ensenyament/eac/pdf/FANR____COM3_ES.pdf) | Sense permís específic verificat per a la fitxa. | Verificar drets, codis i hores per competència amb la [guia vigent](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13). |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/es/soc/com-ens-organitzem/centres-propis-formacio-cifo-cfpa/centres-dinnovacio-i-formacio-ocupacional-cifo/cifo-tarragona/cifo-tarragona-oferta-formativa/) | Oferta de 2026. | Contrastar certificats de 2027 i drets. |
| [URV](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/CURS%202025%202026/CFGS%20curs%202025-26.pdf#page=95) | Taula antiga. | Verificar 1723, RUCT 2501674, màsters de Reus i drets de 2026–27. |
| [URV Reus](https://catalegestudis.urv.cat/es/centres/facultad-de-economia-y-empresa/) | El directori no acredita drets dels plans. | Verificar pla vigent i RUCT per màster. |
| [URV Tarragona](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | Drets del pla sense verificar. | Confirmar 1723, RUCT i versió docent vigent. |
| [STAV](https://chlorofil.fr/diplomes/secondaire/bac-techno) | [Avís](https://chlorofil.fr/mentions-legales) insuficient per validar tots els components. | Contrastar annexos normatius i drets per versió. |
| [URV, FEE 2026–27](https://www.urv.cat/media/upload/arxius/orientacio/MKT/Cataleg_FEE_2627.pdf) | La informació d’orientació no acredita els drets del pla. | Contrastar el pla docent, l’identificador i els permisos de cada component. |
| [Courmayeur, 694,83 km](https://mapcarta.com/Courmayeur) · [primària](https://www.valdignemb.edu.it/luoghi?id=287) · [secundària](https://www.valdignemb.edu.it/luoghi?id=291) | Les seus no acrediten cap diferència curricular. | Contrastar base italiana, normativa vigent, identificadors i permisos per component. |
| [taninges, 701,72 km](https://www.voldoiseau.com/commune/taninges/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |
| [la-riviere-enverse, 702,79 km](https://www.voldoiseau.com/commune/la-riviere-enverse/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |
| [morillon, 703,93 km](https://www.voldoiseau.com/commune/morillon/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |
| [verchaix, 704,99 km](https://www.voldoiseau.com/commune/verchaix/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |
| [samoens, 706,51 km](https://www.voldoiseau.com/commune/samoens/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |
| [sixt-fer-a-cheval, 706,53 km](https://www.voldoiseau.com/commune/sixt-fer-a-cheval/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |
| [les-gets, 710,04 km](https://www.voldoiseau.com/commune/les-gets/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |
| [vallorcine, 712,73 km](https://www.voldoiseau.com/commune/vallorcine/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |
| [morzine, 713,70 km](https://www.voldoiseau.com/commune/morzine/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |
| [montriond, 714,52 km](https://www.voldoiseau.com/commune/montriond/) · [referència acadèmica](https://www1.ac-grenoble.fr/media/14292/download) | Possible duplicació de la base FR. | Verificar UAI, etapa, vigència, variació normativa i drets per seu. |

## Proves i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. SHA-256 de l’APK `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos i 48 casos negatius d’APK. Cada entrada aprovada apareix una sola vegada al territori corresponent de la .95 (282 ES, 73 ES-CT i 35 FR). Sense prova física ni nova compilació, només canvien controls, proves i documentació.

Radi parcial de 700,43 a 714,52 km, amb revisió interior a Itàlia. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als punts municipals aproximats. Reprendre ES-CT, certificats, URV, arxius i buits interiors i transfronterers abans de [Châtel, 727,75 km](https://www.voldoiseau.com/commune/chatel/).
