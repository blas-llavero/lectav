# 2 de gener de 2027 · Montreux, Blonay i revisió ASIX

[Informe anterior](2027-01-02-aigle-gradle.md) · [Estat inicial](https://github.com/blas-llavero/lectav/tree/2866636a431e5794e899ba599808b23194d6d9a4). Originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Les fonts mantenen els seus drets. Codi GPL-3.0-or-later.

## Tarragona, 0 km, i Reus, uns 12 km

**0 altes.** Dues propostes de comprovació per a ES-CT. Síntesi i casos de prova propis a partir de les guies 2026–27 del Departament d’Educació i Formació Professional, Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptar i redistribuir comercialment amb atribució i indicació de canvis, inclosos els drets de base de dades que pugui concedir el titular. No s’estén als documents enllaçats.

1. [Batxillerat, 6 de juliol de 2026, pp. 30–31](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=30). Per a qui passa a segon amb una o dues pendents de ciències de primer de 2025–26, conservar la matèria original per recuperar-la. Cas de prova per als [identificadors ct-bat-ct-1 i ct-bat-ct-2](../../catalogue/approved/es-ct-itineraris-batx-2.json) de 2026–27. Una Física I pendent no s’ha de fusionar amb Física i Química ni convertir en una nova alta de primer. Comprovar també que Física II no es confongui amb una recuperació per coincidència parcial del nom.
2. [FP, 10 de juny de 2026, apartat 7.1, p. 28](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=28). En SMX, ASIX, DAM i DAW, si un alumne de segon repeteix un mòdul de primer i el centre l’eximeix excepcionalment d’assistir-hi, conservar l’identificador i la càrrega curricular. No crear un mòdul de zero hores o una equivalència amb un altre cicle. Els [blocs ct-ifc-gm i ct-ifc-gs](../../catalogue/approved/es-ct-vies-fp-ifc-2.json) continuen sent transversals. Cap mínim estatal traslladat a Catalunya.

## Revisió retroactiva

Les 16 empremtes del [registre Maven](../../catalogue/maven_pins.py) apareixen als registres de compilació de [0.9.92](https://github.com/blas-llavero/lectav/actions/runs/52964319388/job/163984552938) i [0.9.93](https://github.com/blas-llavero/lectav/actions/runs/53082101639/job/164374026816). Ambdues execucions van acabar bé. Abast de la comprovació segons [avisos](../../app/src/main/assets/licenses/Runtime.txt), [POM](2027-01-02-maven-leman.md) i [descriptors](2027-01-02-aigle-gradle.md) de les mateixes versions.

| Fitxers contrastats | Llicència de la biblioteca | Abast |
|---|---|---|
| kotlinx-coroutines-android-1.8.1.jar i kotlinx-coroutines-core-jvm-1.8.1.jar | [Apache-2.0](https://github.com/Kotlin/kotlinx.coroutines/blob/1.8.1/LICENSE.txt) | Android i JVM |
| kotlinx-serialization-core-jvm-1.7.3.jar | [Apache-2.0](2027-01-02-fpgb-maven.md) | Nucli JVM |
| annotations-23.0.0.jar | [Apache-2.0](https://repo.maven.apache.org/maven2/org/jetbrains/annotations/23.0.0/annotations-23.0.0.pom) | Anotacions |
| core-runtime-2.2.0.aar | [Apache-2.0](https://dl.google.com/dl/android/maven2/androidx/arch/core/core-runtime/2.2.0/core-runtime-2.2.0.pom) | AndroidX Arch Core |

Les altres onze empremtes corresponen a nou POM i dos descriptors Gradle. La coincidència identifica entrades de compilació i no acredita tot el DEX. Els APK .94 i .95 contenen 282 entrades ES, 73 ES-CT i 35 FR cadascun. Ni el catàleg ni els avisos dels dos inclouen el handle 6111. Només el fitxer de batxillerat difereix en comparar les entrades aprovades actuals amb .94. A .95 cada entrada aprovada apareix exactament una vegada al territori corresponent.

## Restriccions confirmades

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [DAW 4764](https://repositori.educacio.gencat.cat/handle/20.500.12694/4764) · [registre ES](../../catalogue/countries/ES/sources.json) | Correcció del lot anterior. Consta bloquejat per CC BY-NC-ND 4.0 des del 31/12/2026. La fitxa no ha estat accessible per revalidar-la avui. | Mantenir l’exclusió i cercar una alternativa oberta vigent. |
| [Catàleg web d’optatives XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/moduls-prof-hores-optatius/) · [Avís legal](https://xtec.gencat.cat/ca/avis-legal/) | Ús personal no comercial i modificació prohibida per al contingut web subjecte a l’avís. | Verificar per separat cada document, titular i permís de base de dades o trobar una font oberta equivalent. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |

## Drets o vigència pendents

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [ASIX 6111](https://repositori.educacio.gencat.cat/handle/20.500.12694/6111) · [document](https://repositori.educacio.gencat.cat/bitstream/handle/20.500.12694/6111/orientacions_centres_educatius_organitzar_cicle_formatiu_grau_superior_administracio_sistemes_informatics_xarxa.pdf?isAllowed=y&sequence=1) | No s’ha pogut verificar l’avís de drets de la versió concreta. | Contrastar metadades, llicència de cada component, drets de base de dades i vigència abans de comparar mòduls, hores i RA. |
| [Arxius i dependències anteriors](2027-01-02-projectes-signatura.md) | Revisió incompleta. | Contrastar gràfics, dependències i històric abans de coordinar possibles retirades amb desenvolupament i el xat. |
| [Accés a grau mitjà, Adults p. 6](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=6) · [FP p. 57](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=57) · [RD 659/2023, art. 109.2](https://www.boe.es/eli/es/rd/2023/07/18/659/con#a109) | Les dues guies indiquen 429 h més tutoria davant un màxim estatal de 400 h. | Verificar el còmput i les possibles excepcions a la Resolució EDU/1855/2024 i les modificacions vigents. No extrapolar a grau superior, art. 113. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets incerts. | Verificar hores i RA per perfil. |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/es/soc/com-ens-organitzem/centres-propis-formacio-cifo-cfpa/centres-dinnovacio-i-formacio-ocupacional-cifo/cifo-tarragona/cifo-tarragona-oferta-formativa/) | Oferta de 2026. | Contrastar certificats de 2027 i drets. |
| [URV Reus](https://catalegestudis.urv.cat/es/centres/facultad-de-economia-y-empresa/) | El directori no acredita drets dels plans. | Verificar pla vigent i RUCT per màster. |
| [URV Tarragona](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | Drets del pla sense verificar. | Confirmar 1723, RUCT i versió docent vigent. |
| [Montreux, 745,26 km](https://mapcarta.com/es/Montreux) · [directori](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/lavaux-riviera/montreux) | El directori no acredita drets curriculars. | Contrastar identificadors i [PER](https://www.vd.ch/formation/enseignement-obligatoire-et-pedagogie-specialisee/deroulement-de-lecole-obligatoire-dans-le-canton-de-vaud/plan-detudes-romand-per) amb la base suïssa i els permisos de cada component. |
| [Blonay, 747,31 km](https://mapcarta.com/17668614) · [directori](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/lavaux-riviera/blonay-saint-legier) | Possible pla compartit amb Montreux. | Comprovar diferències normatives, equivalències i drets abans de crear cap variant. |

## Controls i represa

El [control](../../catalogue/check-data-rights.mjs) separa 6111 pendent dels set recursos NC-ND. Les [proves](../../catalogue/test-release-assets.mjs) rebutgen l’aprovació de la fitxa, la consulta de metadades, el PDF i el resolutor extern. Han passat check-data-rights.mjs, release-assets.mjs i test-release-assets.mjs. Després d’un primer intent interromput durant l’edició del registre, check-apk.py i test-apk-inventory.py han validat 81 recursos i rebutjat 48 casos d’APK i 17 de Maven. [0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) conserva SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Sense canvis funcionals, compilació nova, prova física ni retirades. Pendent validar el control Gradle en la pròxima compilació i coordinar la signatura amb desenvolupament.

Radi parcial de 744,95 a 747,31 km, Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als punts de població aproximats. Reprendre ES-CT, certificats, URV, compilació .91 i buits interiors i transfronterers abans de [Château-d’Œx, 759,61 km](https://mapcarta.com/es/Ch%C3%A2teau-d%27%C5%92x) · [directori](https://www.vd.ch/def/dgeo/les-etablissements-scolaires/alpes-vaudoises/chateau-doex-pays-denhaut).
