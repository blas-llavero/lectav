# 1 de gener de 2027 · Avisos històrics i convalidacions de modalitat

[Lot anterior](2027-01-01-convalidacions-browser.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/54dae04bca716d8f8b0455991b289e7d5cebe091). Text original sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Auditoria de les còpies 0.9.50–55

He comparat els SHA-256 dels fitxers descomprimits amb [release-pins.json](../../catalogue/release-pins.json). En els sis APK coincideixen els tres recursos següents amb main, 18 comprovacions en total. Els avisos principals també coincideixen amb els de la .94. He verificat que contenen els textos de llicència de les revisions indicades, ignorant espais inicials i finals.

| Recurs sota assets/ | Avís sota assets/ | Llicència i prova |
|---|---|---|
| math/katex.min.js | math/katex-LICENSE.txt | [KaTeX 0.16.47, MIT](https://github.com/KaTeX/KaTeX/blob/v0.16.47/LICENSE). Les tipografies tenen llicència pròpia. |
| math/markdown-it.min.js | math/markdown-it-LICENSE.txt | [markdown-it 14.3.0, MIT](https://github.com/markdown-it/markdown-it/blob/14.3.0/LICENSE). |
| geo/country-regions.json | geo/LICENSE_country-region-data.txt | [country-region-data, MIT](https://github.com/country-regions/country-region-data/blob/1f21157a8d4e184fcfe0e85b3e9cd773d8a08053/LICENSE.txt). L’avís identifica les modificacions locals. Aquesta comparació no autoritza noves extraccions. |

En la .55 i la .94, assets/licenses/Markdown-dependencies.txt és idèntic i inclou els textos MIT de [linkify-it](https://github.com/markdown-it/linkify-it/blob/5.0.2/LICENSE), [mdurl](https://github.com/markdown-it/mdurl/blob/2.0.0/LICENSE), [uc.micro](https://github.com/markdown-it/uc.micro/blob/2.1.0/LICENSE.txt), [punycode.js](https://github.com/mathiasbynens/punycode.js/blob/v2.3.1/LICENSE-MIT.txt) i el text BSD-2-Clause d’[entities](https://github.com/fb55/entities/blob/v4.5.0/LICENSE). MIT permet l’ús comercial amb conservació dels avisos. Cap nova prohibició comercial confirmada.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Històric .50–54](2027-01-01-androidx-canvi-via.md) | No consta aquest fitxer separat de dependències malgrat coincidir el JavaScript. | Localitzar possibles avisos alternatius de cada distribució i coordinar amb desenvolupament i el xat del projecte abans de qualsevol actuació. |

Cap retirada ni reedició històrica. El [generador](../../catalogue/release-assets.mjs) exigeix els quatre fitxers d’avisos anteriors i comprova les clàusules de permís i conservació a més de les empremtes. Les [quatre proves noves](../../catalogue/test-release-assets.mjs) eliminen cada avís i el seu registre alhora en una còpia temporal. Totes fallen com correspon. La revisió del text i l’abast continua sent necessària.

## Tarragona, 0 km · Modalitat d’arts i FP

Síntesi pròpia dels documents de la Generalitat de Catalunya, Departament d’Educació i Formació Professional. CC BY 4.0 a la pàgina 2 de cada document. [Secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) per als drets de base de dades que pugui concedir el llicenciant. Sense importació de formularis.

[RD 242/2009, annexos II i III](https://www.boe.es/eli/es/rd/2009/02/27/242/con), [música](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_musica.pdf#page=12) i [dansa](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_dansa.pdf#page=12), documents de 6 de juliol de 2026. La direcció de la convalidació importa. Per als [cursos existents](../../catalogue/approved/es-ct-itineraris-batx-1.json), les correspondències d’Anàlisi Musical amb Harmonia respecten el nivell I o II (ct-bat-49 i ct-bat-53). També cal distingir el nivell de Cor i Tècnica Vocal (ct-bat-52 i ct-bat-55). Un contingut anàleg requereix valoració. Cap reconeixement automàtic ni duplicació d’itinerari. No aplicar els annexos inversos a batxillerat.

[FP, 10 de juny de 2026, pàg. 21](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=21). El Projecte Intermodular queda fora de la convalidació. L’estada admet una possible exempció, que cal tractar separadament. En els [dotze projectes](../../catalogue/approved/es-ct-vies-projectes-1.json) el codi 1713 es repeteix a SMX, gestió administrativa i activitats comercials. Conservar la clau del cicle amb el codi de mòdul. ASIX, DAM i DAW mantenen 0379, 0492 i 0616 respectivament. La via universitària per sol·licitar convalidacions de mòduls afecta grau superior i no permet tornar a aportar assignatures ja reconegudes.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [ct-bat-51, instruccions de música](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_musica.pdf#page=12) · [BOE, annex II](https://www.boe.es/eli/es/rd/2009/02/27/242/con) | Per a Llenguatge i Pràctica Musical el document català remet a segon d’Instrument i l’annex estatal a segon de Llenguatge Musical. | Verificar rectificació o criteri oficial aplicable abans d’enllaçar cap equivalència. Mantenir la matèria. |
| [Annexos IFC](2027-01-01-convalidacions-browser.md) | 6109 i 6102 amb restriccions NC i ND al registre. Altres annexos sense drets verificats. | Cercar fonts normatives obertes per mòdul i contrastar hores i RA sense generalitzar perfils. |
| [IFCT0610](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) · [CFA](2027-01-01-androidx-canvi-via.md) | Transició i còmput pendents. | Confirmar equivalència de grau C i límits de durada del preparatori. |
| [URV Tarragona](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) · [Reus, uns 12 km](https://www.fee.urv.cat/media/upload/domain_2078/arxius/Estudiants/presentacio_tutoria_matricula_juliol_2025.pdf#page=18) | El reconeixement de crèdits universitaris procedents de CFGS no acredita la relació inversa. | Contrastar pla, curs, direcció i permisos de cada taula. |

## Gard · Mostra parcial des de 382,45 km

Haversine des de 41,1189 N i 1,2445 E fins als ajuntaments, radi terrestre de 6.371 km. Distàncies municipals aproximades. Cap nova subdivisió.

| Municipi i referència | Motiu | Pas pendent |
|---|---|---|
| [Uchaud, 383,90 km](https://www.voldoiseau.com/commune/uchaud/) · [0301223S](https://data.occitanie.education.gouv.fr/explore/dataset/fr-en-occitanie-effectifs-eleves-ecoles/table/) | Les dades de matrícula no determinen el pla. | Verificar vigència i diferència respecte de FR. |
| [Bernis, 385,79 km](https://www.voldoiseau.com/commune/bernis/) · [0301683S](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0301683S) | Possible duplicat de primària. | Contrastar oferta i drets. |
| [Aubord, 386,59 km](https://www.voldoiseau.com/commune/aubord/) · [0300218Z](https://data.occitanie.education.gouv.fr/explore/assets/fr-en-adresse-et-geolocalisation-etablissements-premier-et-second-degre/view/) | La ubicació no prova cap variació. | Comprovar oferta actual i norma diferencial. |
| [Langlade, 387,14 km](https://www.voldoiseau.com/commune/langlade/) · [0300473B](https://data.occitanie.education.gouv.fr/explore/assets/fr-en-ac-montpellier-liste-des-ecoles-par-circo/explore/) | Possible duplicat FR. | Contrastar oferta i drets. |
| [Milhaud, 389,03 km](https://www.voldoiseau.com/commune/milhaud/) · [0301654K](https://www.ac-montpellier.fr/media/29570/download#page=6) | Referència històrica. | Verificar sèries vigents i especialitats. |
| [Nîmes, 395,69 km](https://www.voldoiseau.com/commune/nimes/) · [0300026R](https://www.ac-montpellier.fr/media/29570/download#page=6) | Referència històrica. | Contrastar sèries amb la base tecnològica FR i drets. |

## Controls i represa

[0.9.94 (112)](https://github.com/blas-llavero/lectav/actions/runs/53094216543) correcta. APK SHA-256 `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 79 recursos, 22 alteracions d’APK rebutjades i RA2 contrastat als dos grups IFC. 282 entrades ES, 73 ES-CT i 35 FR. Cap alta ni canvi funcional de l’app. Sense recompilació ni prova física.

Reprendre ct-bat-51, IFC, altres famílies, CFA, certificats, URV, avisos alternatius .50–54, signatura, STAV i buits del Gard fins a 395,69 km.
