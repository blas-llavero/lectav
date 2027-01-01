# 1 de gener de 2027 · Avisos de Markdown i convalidació d’IPO

[Lot anterior corregit](2027-01-01-avisos-modalitat.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/d77b8ac92f4415afaef2cc7bbc868409d15049ce). Text original sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Es mantenen els drets de tercers.

## Rectificació i revisió històrica

El lot anterior classificava erròniament les cinc dependències com a MIT. He contrastat els cinc package.json i els textos de llicència de les etiquetes amb cada secció de [Markdown-dependencies.txt](../../app/src/main/assets/licenses/Markdown-dependencies.txt). Coincideixen després de treure els espais i salts de línia dels extrems. L’empremta del fitxer complet continua comprovant els bytes exactes.

| Dependència | Llicència i prova |
|---|---|
| linkify-it 5.0.2 | [MIT](https://github.com/markdown-it/linkify-it/blob/5.0.2/LICENSE) · [manifest](https://github.com/markdown-it/linkify-it/blob/5.0.2/package.json) |
| mdurl 2.0.0 | [MIT](https://github.com/markdown-it/mdurl/blob/2.0.0/LICENSE) · [manifest](https://github.com/markdown-it/mdurl/blob/2.0.0/package.json) |
| uc.micro 2.1.0 | [MIT](https://github.com/markdown-it/uc.micro/blob/2.1.0/LICENSE.txt) · [manifest](https://github.com/markdown-it/uc.micro/blob/2.1.0/package.json) |
| punycode.js 2.3.1 | [MIT](https://github.com/mathiasbynens/punycode.js/blob/v2.3.1/LICENSE-MIT.txt) · [manifest](https://github.com/mathiasbynens/punycode.js/blob/v2.3.1/package.json) |
| entities 4.5.0 | [BSD-2-Clause](https://github.com/fb55/entities/blob/v4.5.0/LICENSE) · [manifest](https://github.com/fb55/entities/blob/v4.5.0/package.json) |

mdurl inclou també l’avís de codi derivat de Node. Això explica les cinc clàusules MIT. La [BSD de dues clàusules](https://opensource.org/license/BSD-2-Clause) és oberta i compatible amb l’ús comercial. En la distribució binària cal acompanyar-la de l’avís de copyright, condicions i exempció de responsabilitat. La .94 ja els conté. El [generador](../../catalogue/release-assets.mjs) comprova ara l’origen i l’empremta de cada text. Les [proves](../../catalogue/test-release-assets.mjs) simulen la supressió de la secció BSD, l’alteració de la condició per a binaris, el canvi de versió de mdurl i la modificació de l’avís de Node, actualitzant només l’empremta global de cada còpia de prova.

He cercat les cinc URL i les sis línies de copyright de la versió revisada com a seqüències UTF-8 i UTF-16LE dins de cada entrada descomprimida dels APK. A .50–54 no hi ha coincidències en 3.918 entrades en total (780, 780, 784, 784 i 790). Els onze patrons apareixen tant a .55 com a .94. La cerca no cobreix variants de format, fitxers comprimits interns ni documentació externa. Cap nova llicència no comercial confirmada.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Distribucions .50–54](2027-01-01-avisos-modalitat.md) | No s’han localitzat els avisos exactes dins dels APK. | Revisar la documentació lliurada amb cada versió i coordinar qualsevol actuació amb desenvolupament i el xat del projecte abans de retirar res. |

## Tarragona, 0 km · Batxillerat i informàtica

[Generalitat de Catalunya, Departament d’Educació i Formació Professional, instruccions FP de 10 de juny de 2026, pàg. 20–21](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=20). Síntesi pròpia sota llicència CC BY 4.0 indicada a la pàgina 2. La [secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) s’aplica als drets de base de dades que pugui concedir el llicenciant.

Proposta per als [blocs IFC](../../catalogue/approved/es-ct-vies-fp-ifc-2.json). Mantenir 1709 a primer i 1710 a segon tant a ct-ifc-gm (SMX) com a ct-ifc-gs (ASIX, DAM i DAW). La convalidació entre ofertes té base comuna als [articles 98 i 126.5 del RD 659/2023](https://www.boe.es/buscar/act.php?id=BOE-A-2023-16889#a126). Les instruccions catalanes preveuen la sol·licitud i el trasllat de la qualificació. No marcar cap mòdul superat per coincidència de codi. El límit estatal de 30 hores per a un possible complement no és una càrrega lectiva catalana. Cap nova regió ni duplicació de cursos.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [ct-bat-51, instruccions catalanes](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_musica.pdf#page=12) · [RD 14/2023](https://www.boe.es/diario_boe/txt.php?id=BOE-A-2023-1190) · [annex II consolidat](https://www.boe.es/eli/es/rd/2009/02/27/242/con) | El text modificador i el consolidat coincideixen en segon de Llenguatge Musical. Les instruccions catalanes indiquen segon d’Instrument. | Confirmar el criteri aplicable sense activar l’equivalència. |
| [Annexos IFC](2027-01-01-convalidacions-browser.md) | NC i ND en 6109 i 6102. Altres annexos sense drets verificats. | Verificar fonts alternatives per perfil i RA. |
| [CFA i IFCT0610](2027-01-01-androidx-canvi-via.md) | Durada i equivalència pendents. | Contrastar resolució i règim transitori. |
| [URV, grau 1723](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/Curs%202023%202024/Corresp_CFGS_1723_E.%20inform%C3%A0tica.pdf) | Taula d’un curs anterior. | Localitzar versió 2026–27 i comprovar drets, sentit i pla. |
| [Reus, uns 12 km](https://insbaixcamp.org/convalidacionscf/) | Un tràmit de centre no acredita el currículum ni els drets dels annexos. | Verificar aplicació per cohort i codi. |

## Gard · Continuació des de 395,69 km

Haversine des de 41,1189 N i 1,2445 E fins als ajuntaments, radi terrestre de 6.371 km. Distàncies aproximades. Mostra parcial sense nova subdivisió FR.

| Punt i font | Motiu | Pas pendent |
|---|---|---|
| [Bouillargues, 396,15 km](https://www.voldoiseau.com/commune/bouillargues/) · [0301896Y](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0301896Y) | Possible duplicat FR. | Contrastar oferta i drets. |
| [Bellegarde, 397,23 km](https://www.voldoiseau.com/commune/bellegarde-30/) · [0301827Y](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0301827Y) | Possible duplicat de collège. | Verificar diferència curricular. |
| [Rodilhan, 398,63 km](https://www.voldoiseau.com/commune/rodilhan/) · [centre](https://epl.nimes.educagri.fr/fileadmin/user_upload/Fiche_formation_-_2nd_GT_.pdf) · [STAV](https://chlorofil.fr/fileadmin/user_upload/02-diplomes/referentiels/secondaire/bactechno/bac-techno-ref-072025_final.pdf) | La fitxa de seconde no acredita la sèrie completa ni la reutilització del referencial. | Confirmar oferta, versió, hores i drets per annex. |
| [Manduel, 400,30 km](https://www.voldoiseau.com/commune/manduel/) · [0301481X](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0301481X) | Possible duplicat de maternelle. | Verificar pla i drets. |
| [Marguerittes, 402,07 km](https://www.voldoiseau.com/commune/marguerittes/) · [0301245R](https://data.occitanie.education.gouv.fr/explore/assets/fr-en-ac-montpellier-liste-des-colleges/view/) | Possible duplicat de collège. | Contrastar oferta amb FR. |
| [Redessan, 402,59 km](https://www.voldoiseau.com/commune/redessan/) · [0301384S](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0301384S) | Possible duplicat de maternelle. | Comprovar vigència i drets. |

## Controls i represa

[0.9.94 (112)](https://github.com/blas-llavero/lectav/actions/runs/53094216543) correcta. APK SHA-256 `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 79 recursos, 22 alteracions d’APK rebutjades i RA2 contrastat als dos grups IFC. 282 entrades ES, 73 ES-CT i 35 FR. Sense altes ni canvi funcional de l’app. Sense recompilació ni prova física.

Reprendre ct-bat-51, IFC, altres famílies, CFA, certificats, URV, documentació externa .50–54, signatura, STAV i buits fins a 402,59 km.
