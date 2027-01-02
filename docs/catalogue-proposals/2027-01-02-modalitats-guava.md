# 2 de gener de 2027 · Tria de modalitat, estada d’FP i Guava

[Represa](2027-01-02-blocs-annotations.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/45c6a77553e1027a7ae793ca6bf04c341bff8763). Aportacions originals de l’informe sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

Cap alta. Adaptació de regles de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) cobreixen adaptació, redistribució i ús comercial amb atribució i indicació dels canvis, inclosos els drets de base de dades que pugui concedir el titular. Sense extracció d’altres bases ni d’infografies.

**Batxillerat diürn.** [Guia del 6 de juliol de 2026, apartats 1.3.1–2, p. 5–8](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=5). El [control d’exportació](../../catalogue/approved.mjs) valida les deu combinacions de via i curs del [paquet v2](../../catalogue/approved/es-ct-itineraris-batx-2.json). Cada fila de la taula següent identifica la tria obligatòria de quatre hores setmanals per curs. S’indica el sufix dels identificadors ct-bat-.

| Via | Primer | Segon |
|---|---|---|
| Ciències i tecnologia | 7 | 18 o 19 |
| Humanitats i ciències socials | 26 o 27 | 32 o 19 |
| Arts plàstiques, imatge i disseny | 39 | 44 |
| Música i arts escèniques | 49 o 50 | 53 o 54 |
| General | 58 | 60 |

El 19 comparteix identificador i denominació entre dues vies. A humanitats i a música l’alternativa descartada com a obligatòria pot ser matèria de modalitat. El control conserva l’etiqueta específica de cada via. Sis [proves](../../catalogue/test-release-assets.mjs) recalculen les empremtes en còpies temporals i exigeixen el rebuig de l’omissió d’una opció, el doble còmput setmanal, la substitució del codi compartit, la imputació anual, el canvi de curs i una obligatòria addicional. El control actua en exportar, sense modificar la interfície.

**SMX, ASIX, DAM i DAW.** [Guia d’FP, p. 6](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=6). Proposta per distingir dos casos quan se suspèn l’itinerari personal per a l’ocupabilitat I després d’haver començat l’estada. Permetre completar l’acord vigent i bloquejar l’alta d’un acord nou fins que s’assoleixi el RA2 en repetir el mòdul. L’[avís de 1709](../../catalogue/approved/es-ct-vies-fp-ifc-2.json) descriu el requisit inicial. Sense afegir hores ni inferir la situació individual.

## Auditoria retroactiva

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara com.google.guava:listenablefuture:1.0, Apache-2.0 oberta. El [POM de l’artefacte](https://central.sonatype.com/artifact/com.google.guava/listenablefuture/1.0) identifica guava-parent 26.0-android i distingeix aquest artefacte del substitut buit. Contrast amb [ListenableFuture.java](https://github.com/google/guava/blob/v26.0/guava/src/com/google/common/util/concurrent/ListenableFuture.java) i [COPYING](https://github.com/google/guava/blob/v26.0/COPYING) de v26.0. La versió del projecte pare no és la versió de la dependència.

A cadascun dels 16 APK de prova 0.9.50–60 i 0.9.91–95, els índexs class_defs, type_ids i string_ids de tots els DEX identifiquen una sola definició sota com/google/common/, la de util/concurrent/ListenableFuture. En tots es troba el cos de les condicions Apache fins al final de la secció 9 ignorant blancs en entrades amb «licen» al nom. Onze (.56–60 i .91–95) declaren també la coordenada exacta al registre. Aquesta prova no identifica els bytes del JAR ni exclou codi reubicat.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [JAR 1.0](https://central.sonatype.com/artifact/com.google.guava/listenablefuture/1.0) | Procedència binària històrica incompleta, especialment .50–55. | Contrastar artefactes, empremtes i avisos. Coordinar qualsevol retirada amb desenvolupament i el xat. |
| [Annexos 6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternativa oberta. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets incerts. | Verificar hores i RA per perfil. |
| [COMPETIC 3](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13) · [antecedent](https://xtec.gencat.cat/web/.content/curriculum/educacioadults/trobades-pedagogiques/Presentacio-Municipals_-15-de-novembre-de-201611.pdf#page=80) | El total del nivell i una presentació antiga no acrediten la distribució vigent. | Verificar codis, durades i llicència per competència. |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/web/.content/01_SOC/02_Com-ens-organitzem/Centres-propis-de-formacio-CIFO-i-CFPA/01_Centres-dInnovacio-i-Formacio-Ocupacional-CIFO/CIFO-Tarragona/Oferta-formativa-CIFO-Tarragona/Programacio-CIFOTarragona2026.pdf#page=2) | Programació de 2026. | Contrastar edició de 2027, certificats, equivalències i drets. |
| [URV 2025–26](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/CURS%202025%202026/CFGS%20curs%202025-26.pdf#page=95) | Taula posterior a la de 2023–24 però insuficient per validar 2026–27. | Confirmar 1723, RUCT 2501674, correspondències i drets del pla vigent. |
| [Bédoin, 463,98 km](https://www.voldoiseau.com/commune/bedoin/) · [0840784W](https://buldep84.ac-aix-marseille.fr/uploads/BD84/BD16S/NS%20mvt%202020%20ANNEXES.pdf#page=17) | Referència històrica de primària. | Confirmar vigència, variació respecte de FR i drets. |
| [Malaucène, 465,22 km](https://www.voldoiseau.com/commune/malaucene/) · [0840132M](https://buldep84.ac-aix-marseille.fr/uploads/BD84/BD35S/BDS35.pdf?ts=1773343860#page=9) | Referència històrica de maternelle. | Confirmar vigència, variació i drets. |
| [Flassan, 465,56 km](https://www.voldoiseau.com/commune/flassan/) · [0840506U](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0840506U&code_postal=84410&selection=Ecole+primaire+FLASSAN&type_etablissement=Ecole) | Possible duplicat de primària FR. | Contrastar oferta i drets. |
| [Vaison-la-Romaine, 467,40 km](https://www.voldoiseau.com/commune/vaison-la-romaine/) · [0841041A](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0841041A&code_postal=84110&selection=Ecole+maternelle+Jules+Ferry&type_etablissement=Ecole) | Possible duplicat de maternelle FR. | Contrastar oferta i drets. |
| [Entrechaux, 468,94 km](https://www.voldoiseau.com/commune/entrechaux/) · [0840704J](https://buldep84.ac-aix-marseille.fr/uploads/BD84/BD35S/BDS35.pdf?ts=1773343860#page=12) | Referència històrica de primària. | Confirmar vigència, variació i drets. |

## Proves i represa

[0.9.95 (113), Actions correcta](https://github.com/blas-llavero/lectav/actions/runs/53203082401). SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos controlats i 32 casos invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Només s’han modificat controls, proves i documentació. Sense recompilació ni prova física. Pendent continuïtat del certificat amb .94.

Radi parcial fins a 468,94 km. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als ajuntaments. Reprendre ES-CT, altres famílies, certificats, graus i màsters, JAR, STAV, buits interiors i [Mollans-sur-Ouvèze, 473,47 km](https://www.voldoiseau.com/commune/mollans-sur-ouveze/).
