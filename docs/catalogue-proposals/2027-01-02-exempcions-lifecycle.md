# 2 de gener de 2027 · Exempcions, optatives i AndroidX Lifecycle

[Lot anterior](2027-01-02-pfi-optatives.md) · [Estat de main revisat](https://github.com/blas-llavero/lectav/tree/084af035e96f0f42a7f5bfe37cda215179639f47). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). El codi manté GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

**Cap alta.** Adaptació i contrast de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya, CC BY 4.0 a la p. 2 de cadascuna. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptar i redistribuir comercialment amb atribució i indicació dels canvis, inclosos els drets de base de dades que pugui concedir el titular. No s’ha extret cap directori.

- [Batxillerat, 6 de juliol de 2026, apartat 1.3.1, pp. 5–6](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=5). Els [deu identificadors](../../catalogue/approved/es-ct-itineraris-batx-2.json) ja cobreixen les cinc vies per curs. Contrast de la plaça obligatòria de modalitat de 4 h setmanals. A arts plàstiques i general hi ha una matèria fixada a cada curs. A música i arts escèniques i a humanitats i ciències socials hi ha dues alternatives per curs. A ciències i tecnologia hi ha una matèria fixada a primer i dues alternatives a segon. Proposta de prova del selector per a ct-bat-ct-2 — triar una alternativa ha de comptar 4 h en aquesta plaça. No sumar-ne 8 ni crear una tercera via.
- [FP, 10 de juny de 2026, p. 13](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=13). Proposta per al pla iniciat el 2024–25. En cas d’exempció total, reflectir-la a cada estada afectada sense alterar la nota final del mòdul. Si és parcial (25 % o 50 %), mantenir la reducció sobre la durada total de pràctiques del cicle a l’expedient individual. No aplicar el percentatge a cada mòdul ni modificar les hores curriculars compartides.
- A SMX, ASIX, DAM i DAW, els [blocs comuns](../../catalogue/approved/es-ct-vies-fp-ifc-2.json) i els [quatre projectes](../../catalogue/approved/es-ct-vies-projectes-1.json) són parcials. Mantenir separades les [referències ES](../../catalogue/approved/es-fp-informatica-1.json). No s’han deduït hores ni resultats d’aprenentatge locals.

## Control de distribució i revisió retroactiva

El [registre ES](../../catalogue/countries/ES/sources.json) incorpora l’exclusió de la pàgina d’optatives. El [control](../../catalogue/check-data-rights.mjs) invocat pel [generador](../../catalogue/release-assets.mjs) exigeix que es mantingui. Les [proves](../../catalogue/test-release-assets.mjs) simulen l’eliminació del bloqueig i dues falses aprovacions amb consulta o fragment. L’abast es limita a la pàgina.

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara androidx.lifecycle:lifecycle-livedata-core:2.9.0 sota Apache-2.0. Les [notes de publicació](https://developer.android.com/jetpack/androidx/releases/lifecycle#2.9.0) enllacen la revisió amb [LiveData.java](https://github.com/androidx/androidx/blob/ac0ac96d77785db18140c9bad8f1de95f2418806/lifecycle/lifecycle-livedata-core/src/main/java/androidx/lifecycle/LiveData.java) i [llicència oberta Apache-2.0](https://github.com/androidx/androidx/blob/ac0ac96d77785db18140c9bad8f1de95f2418806/LICENSE.txt). La capçalera confirma la llicència del fitxer font. Als APK 0.9.94 i 0.9.95, META-INF/androidx.lifecycle_lifecycle-livedata-core.version indica 2.9.0, classes4.dex conté el descriptor LiveData i assets/licenses/Runtime.txt coincideix amb el fitxer local (SHA-256 e7759d4bd77859809bd043f15733ad126096a984be67c1c4861737e1c4345029). Revisió parcial, sense retirades.

## Restriccions confirmades

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Catàleg web d’optatives XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/moduls-prof-hores-optatius/) · [Avís legal](https://xtec.gencat.cat/ca/avis-legal/) | Ús personal no comercial i modificació prohibida per al contingut web subjecte a l’avís. | Verificar per separat cada document, titular i permís de base de dades o trobar una font oberta equivalent. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |

## Drets o vigència pendents

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Lifecycle](https://developer.android.com/jetpack/androidx/releases/lifecycle) | Els marcadors no autentiquen el binari. | Contrastar AAR, empremta i avisos amb les còpies històriques. |
| [Pendents anteriors](2027-01-02-pfi-optatives.md) | Drets dels gràfics i dependències encara sense resoldre. | Coordinar qualsevol retirada amb desenvolupament i el xat. |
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
| [praz-sur-arly, 677,97 km](https://www.voldoiseau.com/commune/praz-sur-arly/) · [directori acadèmic](https://portail-ressources-education-dsden74.web.ac-grenoble.fr/saint-gervais-la-circonscription/annuaire-des-ecoles) | Possible duplicació de la base FR. | Contrastar UAI, etapa, vigència, diferències curriculars i drets per seu. |
| [megeve, 681,91 km](https://www.voldoiseau.com/commune/megeve/) · [directori acadèmic](https://portail-ressources-education-dsden74.web.ac-grenoble.fr/saint-gervais-la-circonscription/annuaire-des-ecoles) | Possible duplicació de la base FR. | Contrastar UAI, etapa, vigència, diferències curriculars i drets per seu. |
| [les-contamines-montjoie, 684,68 km](https://www.voldoiseau.com/commune/les-contamines-montjoie/) · [directori acadèmic](https://portail-ressources-education-dsden74.web.ac-grenoble.fr/saint-gervais-la-circonscription/annuaire-des-ecoles) | Possible duplicació de la base FR. | Contrastar UAI, etapa, vigència, diferències curriculars i drets per seu. |
| [combloux, 686,46 km](https://www.voldoiseau.com/commune/combloux/) · [directori acadèmic](https://portail-ressources-education-dsden74.web.ac-grenoble.fr/saint-gervais-la-circonscription/annuaire-des-ecoles) | Possible duplicació de la base FR. | Contrastar UAI, etapa, vigència, diferències curriculars i drets per seu. |
| [sallanches, 689,24 km](https://www.voldoiseau.com/commune/sallanches/) · [directori acadèmic](https://portail-ressources-education-dsden74.web.ac-grenoble.fr/saint-gervais-la-circonscription/annuaire-des-ecoles) | Possible duplicació de la base FR. | Contrastar UAI, etapa, vigència, diferències curriculars i drets per seu. |
| [saint-gervais-les-bains, 689,68 km](https://www.voldoiseau.com/commune/saint-gervais-les-bains/) · [directori acadèmic](https://portail-ressources-education-dsden74.web.ac-grenoble.fr/saint-gervais-la-circonscription/annuaire-des-ecoles) | Possible duplicació de la base FR. | Contrastar UAI, etapa, vigència, diferències curriculars i drets per seu. |

## Verificació i represa

[Actions de 0.9.95 (113)](https://github.com/blas-llavero/lectav/actions/runs/53203082401) correcta. SHA-256 de l’APK 5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b. Cada entrada aprovada apareix una sola vegada al seu territori (282 ES, 73 ES-CT, 35 FR). Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py (81 recursos i 48 casos negatius d’APK). Sense canvis funcionals a l’app ni nova compilació. Pendents prova física i continuïtat del certificat amb 0.9.94.

Radi parcial de 674,17 a 689,68 km. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als punts municipals. Reprendre primer ES-CT i els pendents anteriors, inclosos els buits interiors i fronterers, després [Passy, 690,89 km](https://www.voldoiseau.com/commune/passy-74/) i [Les Houches, 693,97 km](https://www.voldoiseau.com/commune/les-houches/).
