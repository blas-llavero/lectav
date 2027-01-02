# 2 de gener de 2027 · Grau bàsic i evidències Maven

[Lot anterior](2027-01-02-cfa-coroutines.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/dd6aac10568f5cce797f68e620e80666477d79dd). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptació i redistribució comercial amb atribució i indicació dels canvis, inclosos els drets de base de dades que pugui concedir el titular.

- [Batxillerat, 6 de juliol de 2026, p. 11](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=11). Per a l’estada a l’empresa de primer, proposar una única opció amb període anual o trimestral segons la franja del centre. No duplicar la matèria ni pressuposar el calendari del centre.
- [FP, 10 de juny de 2026, p. 6](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=6). Per a SMX, ASIX, DAM i DAW, validar que els RA d’un mateix mòdul no quedin dividits entre primer i segon. Modelar separadament la data d’estada. En casos excepcionals, com la mobilitat, una estada vinculada a un mòdul de primer es pot fer a segon. No traslladar-hi el mòdul ni duplicar les hores. Els [blocs IFC](../../catalogue/approved/es-ct-vies-fp-ifc-2.json) continuen parcials, sense incorporar els mínims estatals.
- [Grau bàsic, 10 de juny de 2026, pp. 5–6](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FPGB.pdf#page=5). Els tres identificadors [ct-gb-1, ct-gb-2 i ct-gb-ef](../../catalogue/approved/es-ct-vies-tronc-gb-1.json) ja són a l’APK. Educació física forma part de ciències aplicades. Les 66 hores corresponen al conjunt del cicle i el centre les pot concentrar en un curs o repartir-les. Cap repartiment automàtic de 33 hores per curs.

El [validador](../../catalogue/approved.mjs) comprova la font de cada fila de grau bàsic. Les [vuit proves](../../catalogue/test-release-assets.mjs) alteren en còpies temporals la font, l’abast, el total, el nombre de blocs, la duplicació del detall anual, el repartiment injustificat, l’avaluabilitat de tutoria o la identitat del bloc. Es recalculen les empremtes de prova per comprovar el criteri curricular.

## Revisió retroactiva de dependències

El [registre de compilació 0.9.95](https://github.com/blas-llavero/lectav/actions/runs/53203082401/job/164754467580) aporta les empremtes següents. El [control d’aquella revisió](https://github.com/blas-llavero/lectav/blob/524603e1af12ace3d6d4591ac40516a396488505/catalogue/check-apk.py) va comparar els JAR amb Maven Central i va comprovar coordenades i llicència Apache-2.0 dels POM. Coincideixen amb [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt), la [llicència de Coroutines](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/LICENSE.txt) i la [de Serialization](https://github.com/Kotlin/kotlinx.serialization/blob/v1.7.3/LICENSE.txt). Per identificar els artefactes publicats cal usar aquestes versions i empremtes, sense inferir-les de les propietats SNAPSHOT del codi font.

| Artefacte org.jetbrains.kotlinx | SHA-256 del POM | SHA-256 del JAR |
|---|---|---|
| [kotlinx-coroutines-android 1.8.1](https://repo.maven.apache.org/maven2/org/jetbrains/kotlinx/kotlinx-coroutines-android/1.8.1/kotlinx-coroutines-android-1.8.1.pom) | `88e8c7ede4d29b8027a2da6ea9e3ce550c556a4213633f8f6de28bb9fb201c90` | `a134dacf4e6578b29b32e97aa50548d09cb45e3cb3551ce77ac27e55e265d8f5` |
| [kotlinx-coroutines-core-jvm 1.8.1](https://repo.maven.apache.org/maven2/org/jetbrains/kotlinx/kotlinx-coroutines-core-jvm/1.8.1/kotlinx-coroutines-core-jvm-1.8.1.pom) | `47c6a50b14151e8faf7f350a95235c37d12abc38bfb055b668974293172daf2c` | `f3d4f5de1c391bbcc20f3b3435ccbac013521e76b6902d7d59635ec15c1f797e` |
| [kotlinx-serialization-core-jvm 1.7.3](https://repo.maven.apache.org/maven2/org/jetbrains/kotlinx/kotlinx-serialization-core-jvm/1.7.3/kotlinx-serialization-core-jvm-1.7.3.pom) | `734f5f749208dd0bef3d98caa594cf9222afdf0fee5b6843347a8fe64e240427` | `f0adde45864144475385cf4aa7e0b7feb27f61fcf9472665ed98cc971b06b1eb` |

A les còpies 0.9.94 i 0.9.95, DebugProbesKt.bin té SHA-256 `86fecd0235d45839845081c1f91c9a58b40b0ae787f242bdba8f9150da45d0eb`, igual al recurs del JAR Core JVM verificat a Actions. La coincidència només acredita aquest recurs de la .94. No acredita tot el DEX ni resol els drets d’altres components. Sense retirades.

## Restriccions confirmades

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Catàleg web d’optatives XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/moduls-prof-hores-optatius/) · [Avís legal](https://xtec.gencat.cat/ca/avis-legal/) | Ús personal no comercial i modificació prohibida per al contingut web subjecte a l’avís. | Verificar per separat cada document, titular i permís de base de dades o trobar una font oberta equivalent. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |

## Drets o vigència pendents

| Enllaç | Motiu | Pas pendent |
|---|---|---|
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
| [saint-jean-d-aulps, 715,83 km](https://www.voldoiseau.com/commune/saint-jean-d-aulps/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [le-biot, 717,12 km](https://www.voldoiseau.com/commune/le-biot/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [la-baume, 717,96 km](https://www.voldoiseau.com/commune/la-baume/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [Finhaut, 719,11 km](https://mapcarta.com/es/26917330) · [escola municipal](https://www.finhaut.ch/fr/ecole-de-finhaut-fp1059) | La ubicació no prova cap variació curricular. | Contrastar base suïssa, normativa del Valais, pla vigent i drets. |
| [bonnevaux-74, 721,95 km](https://www.voldoiseau.com/commune/bonnevaux-74/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [abondance, 722,96 km](https://www.voldoiseau.com/commune/abondance/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [chevenoz, 724,08 km](https://www.voldoiseau.com/commune/chevenoz/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [vacheresse, 724,41 km](https://www.voldoiseau.com/commune/vacheresse/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [la-chapelle-d-abondance, 727,55 km](https://www.voldoiseau.com/commune/la-chapelle-d-abondance/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [bernex, 727,65 km](https://www.voldoiseau.com/commune/bernex/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [chatel, 727,75 km](https://www.voldoiseau.com/commune/chatel/) · [referència acadèmica](https://ecole-inclusive.web.ac-grenoble.fr/sites/default/files/inline-images/gb3Nd183rlIkm5oV1iCSJs0IJxDdjOv3eOtsa8qrDnAQrHLgYE.pdf#page=27) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |

## Proves i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. SHA-256 de l’APK `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Cada entrada aprovada apareix una sola vegada al territori corresponent (282 ES, 73 ES-CT i 35 FR). Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos i 48 casos negatius d’APK. Sense nova compilació ni prova física. La signatura temporal continua pendent de coordinació amb desenvolupament.

Radi parcial de 714,52 a 727,75 km. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als punts municipals aproximats. Reprendre ES-CT, certificats, URV, arxius i buits interiors i transfronterers abans de [Thollon-les-Mémises, 731,36 km](https://www.voldoiseau.com/commune/thollon-les-memises/).
