# 2 de gener de 2027 · Aigle i metadades Gradle

[Lot anterior](2027-01-02-maven-leman.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/e72f640b51c8f1b5440eb735e6d7aa8c7e31d7de). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya, CC BY 4.0 a la p. 2 de cada guia. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptació i redistribució comercial amb atribució i indicació de canvis, inclosos els drets de base de dades que pugui concedir el titular.

- [Batxillerat, 6 de juliol de 2026, apartat 1.5, p. 14](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=14). Proposta per al selector de centres ordinaris. Si l’organització del centre impedeix cursar-hi una matèria de modalitat, la segona llengua estrangera o una optativa anual pròpia de ciències i tecnologia, distingir la impartició a distància o semipresencial dins del mateix identificador. El límit conjunt és de dues matèries per alumne i curs acadèmic. Cas de prova — una de cada tipus ja esgota el límit. No duplicar la modalitat ni aplicar aquesta regla al batxillerat íntegrament a distància.
- [FP, 10 de juny de 2026, pp. 7–8](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=7). Per a SMX, ASIX, DAM i DAW, separar la proposta de centre del [bloc transversal](../../catalogue/approved/es-ct-vies-fp-ifc-2.json). Un mòdul de 99 h i la combinació de 66 i 33 h sumen igual però no són equivalents automàticament. Tres mòduls de 33 h requereixen autorització específica. Si canvia el centre, conservar les optatives prèviament superades i distingir la sol·licitud de convalidació de la decisió de la direcció de destinació. No assignar cap d’aquestes distribucions a un cicle concret sense evidència pròpia, ni importar hores estatals o RA.

## Revisió retroactiva i control de compilació

Les 16 empremtes SHA-256 del [registre](../../catalogue/maven_pins.py) apareixen tant al [segon intent reeixit de 0.9.94](https://github.com/blas-llavero/lectav/actions/runs/53094216543/job/164451325949) com a la [compilació de 0.9.95](https://github.com/blas-llavero/lectav/actions/runs/53203082401/job/164754467580). Als nou POM, quatre JAR i un AAR del lot anterior s’afegeixen els dos descriptors de variants de Gradle. [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara Apache-2.0 per a les dues biblioteques. Les metadades vinculen el JAR a la versió publicada. No confereixen permisos sobre altres components.

| Descriptor de Maven Central | Llicència del projecte | SHA-256 del descriptor |
|---|---|---|
| [kotlinx-coroutines-core-jvm-1.8.1.module](https://repo.maven.apache.org/maven2/org/jetbrains/kotlinx/kotlinx-coroutines-core-jvm/1.8.1/kotlinx-coroutines-core-jvm-1.8.1.module) | [Apache-2.0](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/LICENSE.txt) | `09b81c9d11c2deebf133ad87b707927c1f04099cb611ef008c7725b3eb308329` |
| [kotlinx-serialization-core-jvm-1.7.3.module](https://repo.maven.apache.org/maven2/org/jetbrains/kotlinx/kotlinx-serialization-core-jvm/1.7.3/kotlinx-serialization-core-jvm-1.7.3.module) | [Apache-2.0](https://github.com/Kotlin/kotlinx.serialization/blob/v1.7.3/LICENSE.txt) | `73bb4c02793f87c29ef64bea4ba0258076f4d4c963fcda633d1248ef24b4b4ef` |

El [control](../../catalogue/check-apk.py) valida els bytes de tots dos descriptors abans d’interpretar-los, tant des de la memòria cau com des de Maven Central. Manté la comprovació de coordenades i de l’empremta del JAR declarat. Les [proves](../../catalogue/test-apk-inventory.py) exigeixen els tres fitxers per biblioteca i rebutgen 16 alteracions i una entrada desconeguda. A les dues còpies d’APK el recurs DebugProbesKt.bin coincideix amb el del [lot de grau bàsic](2027-01-02-fpgb-maven.md). Això no acredita tot el DEX. Sense retirades.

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
| [ASIX 6111](https://repositori.educacio.gencat.cat/handle/20.500.12694/6111) · [document](https://repositori.educacio.gencat.cat/bitstream/handle/20.500.12694/6111/orientacions_centres_educatius_organitzar_cicle_formatiu_grau_superior_administracio_sistemes_informatics_xarxa.pdf?isAllowed=y&sequence=1) | No s’ha pogut verificar l’avís de drets de la versió concreta. | Contrastar metadades, llicència de cada component, drets de base de dades i vigència abans de comparar mòduls, hores i RA. |
| [Bex, 735,04 km](https://mapcarta.com/N861109552) · [directori cantonal](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/alpes-vaudoises) | La seu no acredita una variació curricular. | Verificar centre de referència, base suïssa, normativa de Vaud, identificadors i drets del pla. |
| [Ollon, 737,95 km](https://mapcarta.com/17664276) · [directori cantonal](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/alpes-vaudoises) | La seu no acredita una variació curricular. | Verificar centre de referència, base suïssa, normativa de Vaud, identificadors i drets del pla. |
| [Aigle, 738,32 km](https://mapcarta.com/26915762) · [directori cantonal](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/alpes-vaudoises) | La seu no acredita una variació curricular. | Verificar centre de referència, base suïssa, normativa de Vaud, identificadors i drets del pla. |
| [Roche, 739,77 km](https://mapcarta.com/es/26919524) · [directori cantonal](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/alpes-vaudoises) | La seu no acredita una variació curricular. | Verificar centre de referència, base suïssa, normativa de Vaud, identificadors i drets del pla. |
| [Villeneuve, 742,89 km](https://mapcarta.com/17661924) · [directori cantonal](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/alpes-vaudoises) | La seu no acredita una variació curricular. | Verificar centre de referència, base suïssa, normativa de Vaud, identificadors i drets del pla. |
| [Leysin, 743,42 km](https://mapcarta.com/26918364) · [directori cantonal](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/alpes-vaudoises) | La seu no acredita una variació curricular. | Verificar centre de referència, base suïssa, normativa de Vaud, identificadors i drets del pla. |
| [Vevey, 744,95 km](https://mapcarta.com/26920566) · [directori cantonal](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/lavaux-riviera/vevey) | La seu no acredita una variació curricular. | Verificar centre de referència, base suïssa, normativa de Vaud, identificadors i drets del pla. |

## Proves i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. SHA-256 de l’APK `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Cada entrada aprovada apareix una sola vegada al territori corresponent (282 ES, 73 ES-CT i 35 FR). Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos, 48 casos negatius d’APK i 17 de Maven. Pendent executar el control nou amb Gradle real en la pròxima compilació. Sense canvis funcionals a l’app, nova compilació ni prova física. La signatura temporal continua pendent de coordinació amb desenvolupament.

Radi parcial de 736,64 a 744,95 km amb revisió interior de Bex. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als punts municipals aproximats. Reprendre ES-CT, ASIX 6111, certificats, URV, arxius i buits interiors i transfronterers abans de [Montreux, 745,26 km](https://mapcarta.com/es/Montreux) i contrastar el [directori cantonal](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/lavaux-riviera/montreux).
