# 2 de gener de 2027 · Projectes intermodulars i signatura

[Lot anterior](2027-01-02-exempcions-lifecycle.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/8b6b4d216ad04dd4072bf8888083ffabcdecc0e8). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya, CC BY 4.0 a la p. 2 de cada guia. [Seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en), adaptació i redistribució comercial amb atribució i indicació de canvis, inclosos els drets de base de dades que el titular pot concedir.

- [Batxillerat, 6 de juliol de 2026, pp. 13–14](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=13). Proposta per als [itineraris existents](../../catalogue/approved/es-ct-itineraris-batx-2.json). Distingir la matrícula de la superació. Per a les matèries amb continuïtat, comprovar la superació de primer abans de donar per superat el nivell II. Si es canvia de modalitat, preveure l’excepció per cursar el nivell II sense haver cursat el primer. No marcar automàticament el nivell I com a superat.
- [FP, 10 de juny de 2026, pp. 6–7](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=6). En el règim de dos cursos revisat, un únic projecte intermodular a segon. Separar hores curriculars de l’alumnat i còmput de plantilla. La tutoria de grup no se suma a les hores curriculars. Els [12 projectes](../../catalogue/approved/es-ct-vies-projectes-1.json) ja són a l’APK. SMX, ASIX, DAM i DAW tenen respectivament els identificadors interns ct-pi-smr, ct-pi-asir, ct-pi-dam i ct-pi-daw. El codi 1713 compartit per diversos cicles no identifica tot sol un itinerari. Cap extrapolació de les [referències estatals](../../catalogue/approved/es-fp-informatica-1.json) a hores o RA locals.

Les [vuit proves noves](../../catalogue/test-release-assets.mjs) recalculen les empremtes en una còpia temporal i comproven el rebuig de canvis de curs, duplicació, substitució de DAM per DAW, hores inventades, col·lisió d’identificador, nombre de blocs, font i grau. El [validador](../../catalogue/approved.mjs) identifica l’error específic. No s’han modificat els paquets.

## Revisió retroactiva i actualització

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara Activity, Activity Compose i Activity KTX 1.11.0 sota Apache-2.0. [Publicació oficial](https://developer.android.com/jetpack/androidx/releases/activity#1.11.0). La [capçalera de ComponentActivity.kt](https://android.googlesource.com/platform/frameworks/support/%2B/2b38677f59ad4782da6958320a96b30d1089354a/activity/activity/src/main/java/androidx/activity/ComponentActivity.kt) confirma Apache-2.0 en aquesta revisió de la font. Els tres marcadors META-INF/androidx.activity_activity*.version dels APK .94 i .95 indiquen 1.11.0. Tots dos contenen el descriptor ComponentActivity a classes.dex, classes3.dex i classes4.dex. La presència del descriptor no demostra identitat binària.

Empremtes SHA-256 dels certificats X.509 extrets dels blocs APK v2 i contrastades amb OpenSSL.

| APK | Certificat |
|---|---|
| 0.9.94 | `678ab32695fb95a4c2c6ffab6ae04cc0797837ecfa36f986654f07849dffca56` |
| 0.9.95 | `fb04894908a3f365d4ca1e7e2693f20ccb94e403874635aa40709482cfbe28b2` |

En ambdues còpies només s’han observat els blocs 0x7109871a i 0x42726577. Sense prova de rotació observada, aquestes còpies no compleixen la [condició de continuïtat de signatura d’Android](https://developer.android.com/google/play/app-updates). Cal coordinar amb desenvolupament una signatura estable i comprovar la migració amb dades de prova. No desinstal·lar per forçar el canvi. Sense modificacions dels canals, les claus o les dades personals.

## Restriccions confirmades

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Catàleg web d’optatives XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/moduls-prof-hores-optatius/) · [Avís legal](https://xtec.gencat.cat/ca/avis-legal/) | Ús personal no comercial i modificació prohibida per al contingut web subjecte a l’avís. | Verificar per separat cada document, titular i permís de base de dades o trobar una font oberta equivalent. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |

## Drets o vigència pendents

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Activity 1.11.0](https://developer.android.com/jetpack/androidx/releases/activity#1.11.0) | La revisió de la capçalera no acredita la correspondència amb la versió distribuïda. | Contrastar els tres AAR, les fonts exactes, empremtes i avisos. |
| [Gràfics i arxius anteriors](2027-01-02-exempcions-lifecycle.md) | Drets encara sense verificar. | Coordinar qualsevol retirada amb desenvolupament i el xat. |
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
| [cordon, 686,51 km](https://www.voldoiseau.com/commune/cordon/) · [referència departamental](https://www.ac-grenoble.fr/documents/PIAL/74_1323879.pdf) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [domancy, 688,29 km](https://www.voldoiseau.com/commune/domancy/) · [referència departamental](https://www.ac-grenoble.fr/documents/PIAL/74_1323879.pdf) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [passy-74, 690,89 km](https://www.voldoiseau.com/commune/passy-74/) · [referència departamental](https://www.ac-grenoble.fr/documents/PIAL/74_1323879.pdf) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [les-houches, 693,97 km](https://www.voldoiseau.com/commune/les-houches/) · [referència departamental](https://www.ac-grenoble.fr/documents/PIAL/74_1323879.pdf) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [servoz, 695,68 km](https://www.voldoiseau.com/commune/servoz/) · [referència departamental](https://www.ac-grenoble.fr/documents/PIAL/74_1323879.pdf) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [magland, 695,90 km](https://www.voldoiseau.com/commune/magland/) · [referència departamental](https://www.ac-grenoble.fr/documents/PIAL/74_1323879.pdf) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [araches-la-frasse, 698,32 km](https://www.voldoiseau.com/commune/araches-la-frasse/) · [referència departamental](https://www.ac-grenoble.fr/documents/PIAL/74_1323879.pdf) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |
| [chamonix-mont-blanc, 700,43 km](https://www.voldoiseau.com/commune/chamonix-mont-blanc/) · [referència departamental](https://www.ac-grenoble.fr/documents/PIAL/74_1323879.pdf) | Possible duplicació de la base FR. | Verificar UAI per seu, oferta vigent, diferència normativa i permisos. |

## Proves i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. SHA-256 de l’APK `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos i 48 casos negatius d’APK. Cada entrada aprovada apareix exactament una vegada al territori corresponent de la .95 (282 ES, 73 ES-CT i 35 FR). Sense prova física ni nova compilació, perquè només canvien proves, diagnòstic i documentació.

Radi parcial de 689,68 a 700,43 km amb revisió interior de Cordon i Domancy. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als punts municipals. Reprendre ES-CT, certificats, URV, arxius, buits interiors i fronterers abans de [Vallorcine, 712,73 km](https://www.voldoiseau.com/commune/vallorcine/).
