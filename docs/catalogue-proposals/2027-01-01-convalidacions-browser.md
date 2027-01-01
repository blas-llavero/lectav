# 1 de gener de 2027 · Convalidacions parcials i versions d’AndroidX

[Lot anterior](2027-01-01-androidx-canvi-via.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/5813414dbe4e79f47d72e9e3532be69621772894). Text original sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Es mantenen els drets de les fonts.

## Revisió retroactiva

He comparat els noms i bytes de tots els marcadors `META-INF/androidx.*.version` de quinze còpies d’APK. En total, 944 marcadors. La referència és la [0.9.94](https://github.com/blas-llavero/lectav/actions/runs/53094216543). L’empremta dels 63 marcadors amb l’algorisme inventory de [check-apk.py](../../catalogue/check-apk.py) és `4341913aca45c12b87b761a11561a199692cc081916920d8c3d8b5e5ad57b88e`.

| Versions | Comparació amb la .94 |
|---|---|
| .50–55 | 63 coincidències per APK. No hi ha assets/licenses/Runtime.txt. |
| .56 | 62 coincidències. Falta només META-INF/androidx.browser_browser.version. El registre té exactament una línia menys, la de Browser. |
| .57–60 i .91–94 | 63 coincidències per APK i el mateix Runtime.txt, SHA-256 `e7759d4bd77859809bd043f15733ad126096a984be67c1c4861737e1c4345029`. |

[Browser 1.10.0](https://developer.android.com/jetpack/androidx/releases/browser) figura com a Apache-2.0 al registre actual i a [Gradle](../../app/build.gradle.kts) com a dependència del navegador per a autenticació. [Abast dels cinc avisos Apache](2027-01-01-androidx-canvi-via.md). Coincidència de marcadors no implica identitat dels binaris. Cap nova restricció no comercial confirmada ni retirada. Coordinar qualsevol retirada amb desenvolupament i el xat del projecte.

El [generador](../../catalogue/release-assets.mjs) comprova ara la sintaxi de les 128 línies del registre i rebutja mòduls duplicats abans que Gradle els converteixi en un conjunt. Contrasta també les versions i la llicència de Browser i dels cinc mòduls del lot anterior. Les [proves](../../catalogue/test-release-assets.mjs) alteren en còpies aïllades tant el registre com la seva empremta. Es rebutgen absència, camp sobrer, duplicació, canvi de llicència i canvi de versió. MIT és oberta, però no és la llicència registrada per a Browser. Es mantenen els controls d’empremtes i l’aprovació independent.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Històric .50–55](2027-01-01-androidx-canvi-via.md) | No hi ha registre agregat dins d’aquests APK. | Contrastar els avisos individuals i les dependències efectives amb els fitxers de compilació de cada revisió. |
| [Signatura](2027-01-01-androidx-canvi-via.md) | Certificats diferents. | Provar amb desenvolupament la migració amb conservació de dades abans de donar per compatible una actualització directa. |

## Tarragona, 0 km · Batxillerat i FP

Síntesi original dels documents de la Generalitat de Catalunya, Departament d’Educació i Formació Professional, amb CC BY 4.0 a la pàgina 2. La [secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) s’aplica als drets de base de dades que pugui concedir el llicenciant. Sense importar guies ni formularis.

[Música](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_musica.pdf#page=9) i [dansa](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_dansa.pdf#page=8), 6 de juliol de 2026, apartats 2.1 i 2.2. Proposta de selecció condicionada a la resolució del centre, separada del canvi de via i de la doble titulació.

| Supòsit | Abast que cal distingir |
|---|---|
| Conservatori o centre professional de música | Optatives fins a 6 h/setmana a primer i 4 a segon. |
| Conservatori o centre professional de dansa | Els mateixos límits d’optatives i Educació Física quan correspon. |
| Escola de música autoritzada | Reconeixement amb els mateixos límits si es compleixen prova d’accés, formació instrumental i musical exigida i dedicació mínima de 4 h/setmana. |
| Escola de dansa autoritzada | De 7 a 10 h/setmana, només Educació Física. Per sobre de 10, també les optatives dins dels límits si s’acrediten la prova d’accés i els continguts exigits. |

En els [deu cursos de modalitat](../../catalogue/approved/es-ct-itineraris-batx-1.json), ct-bat-4 apareix a les cinc vies de primer i a cap de segon. Reutilitzar aquest identificador i [ct-bat-opt-1 i ct-bat-opt-2](../../catalogue/approved/es-ct-optatives-2.json). Els màxims corresponen al conjunt d’optatives de cada curs. No reduir automàticament hores ni duplicar cursos.

[FP, 10 de juny de 2026, pàgina 8](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=8). El centre determina almenys un mòdul amb activitats en anglès fora dels mòduls d’anglès o de segona llengua estrangera. No crear un altre mòdul 0156 o 0179 ni atribuir aquesta pràctica a un mòdul tècnic concret sense evidència del centre.

## Exclusions i pendents

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [6109](https://repositori.educacio.gencat.cat/handle/20.500.12694/6109?show=full) · [6102](https://repositori.educacio.gencat.cat/handle/20.500.12694/6102?show=full) | CC BY-NC-ND 4.0 segons el [registre ES](../../catalogue/countries/ES/sources.json). La consulta de metadades ha fallat avui. | Mantenir l’exclusió fins que consti un permís independent compatible. |
| [ASIX](https://repositori.educacio.gencat.cat/handle/20.500.12694/6111) · [DAM](https://repositori.educacio.gencat.cat/handle/20.500.12694/6101) · [DAW](https://repositori.educacio.gencat.cat/handle/20.500.12694/6104) | Metadades inaccessibles, drets sense verificar. | Comprovar llicència per annex, perfil i correspondència dels RA abans d’associar hores. |
| [CFA i IFCT0610](2027-01-01-androidx-canvi-via.md) | Còmput i equivalència pendents. | Confirmar règim transitori i resolució aplicable. |
| [URV Tarragona](https://www.urv.cat/media/upload/arxius/gestio_academica/normatives_master/seguretat_informatica_i_sistemes_inteligents_rd1393.pdf) | La normativa d’accés no acredita el pla actual. | Contrastar RUCT, pla vigent i drets per component. |
| [Reus, uns 12 km](https://www2.insbaixcamp.org/el-centre-ins-baix-camp/) | L’oferta no fixa el mòdul amb activitats en anglès. | Contrastar la programació i els permisos del centre amb els blocs IFC. |

## Gard · Mostra parcial des de 375,47 km

Haversine des de 41,1189 N i 1,2445 E fins als ajuntaments, radi terrestre de 6.371 km. Punts municipals aproximats. Es conserva una sola base FR.

| Punt i font acadèmica | Motiu | Pas pendent |
|---|---|---|
| [Gallargues-le-Montueux, 376,26 km](https://www.voldoiseau.com/commune/gallargues-le-montueux/) · [Acadèmia](https://pedagogie.ac-montpellier.fr/node/6366) | Possible duplicat FR. | Verificar UAI, oferta i diferència normativa. |
| [Sommières, 377,06 km](https://www.voldoiseau.com/commune/sommieres/) · [Acadèmia](https://www.ac-montpellier.fr/media/41794/download#page=6) | Identificació incompleta. | Contrastar el centre amb el registre vigent i els drets. |
| [Vauvert, 379,02 km](https://www.voldoiseau.com/commune/vauvert/) · [0301285J](https://www.ac-montpellier.fr/media/29570/download#page=14) | Referència històrica a una secció. | Verificar centre associat i evitar duplicar SEGPA. |
| [Vergèze, 380,38 km](https://www.voldoiseau.com/commune/vergeze/) · [0300050S](https://www.ac-montpellier.fr/media/29570/download#page=2) | Registre antic. | Confirmar oferta actual i diferència respecte de FR. |
| [Calvisson, 382,45 km](https://www.voldoiseau.com/commune/calvisson/) · [0301671D](https://www.ac-montpellier.fr/media/41794/download#page=4) | Possible duplicat FR. | Contrastar pla i drets de reutilització. |

## Controls i represa

[0.9.94 (112)](https://github.com/blas-llavero/lectav/actions/runs/53094216543) correcta. APK SHA-256 `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 79 recursos, 22 alteracions d’APK rebutjades i RA2 contrastat en els dos grups IFC. 282 entrades ES, 73 ES-CT i 35 FR. Cap alta ni canvi funcional de l’app. Sense recompilació ni prova física.

Reprendre ES-CT, convalidacions de modalitat, IFC, altres famílies, CFA, certificats, URV, avisos .50–55, signatura, STAV i buits del Gard fins a 382,45 km.
