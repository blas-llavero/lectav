# 2 de gener de 2027 · Blocs de nocturn, anglès a FP i anotacions

[Represa](2027-01-01-nocturn-jspecify.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/ea510d29a5125528b157e2e9665774345327a5fb). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona, 0 km, i Reus, uns 12 km

Cap alta. Síntesi i càlculs propis a partir de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya. Cada guia indica CC BY 4.0 a la p. 2. Les [seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) permeten adaptació, redistribució i ús comercial amb atribució i indicació dels canvis, inclosos els drets de base de dades que pugui concedir el titular. No s’incorporen annexos externs.

**Batxillerat.** Per al [nocturn presencial en tres blocs, p. 18–19](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=18), restar les hores de modalitat i optatives del total setmanal dona 17 − 4 − 6 = 7, 20 − 8 − 4 = 8 i 19 − 12 = 7. El [paquet](../../catalogue/approved/es-ct-nocturn-1.json) conté només les comunes fixes. El [control d’exportació](../../catalogue/approved.mjs) compara cadascuna de les nou matèries amb les cinc vies diürnes pel mateix identificador. Manté el curs d’origen independent del bloc de nocturn. La regla no s’extrapola al règim de dos anys.

Sis [proves](../../catalogue/test-release-assets.mjs) recalculen les empremtes en còpies temporals. El control rebutja intercanviar matèries de dos blocs amb igual durada, emprar la càrrega completa del bloc, convertir hores setmanals en anuals, canviar hores d’una matèria, fixar el Treball de Recerca en un sol bloc i alterar el nom compartit sense canviar hores ni identificador.

**SMX, ASIX, DAM i DAW.** La [guia d’FP, apartat 1.1.2, p. 8](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=8) requereix activitats en anglès en almenys un mòdul que no sigui el d’anglès ni el de segona llengua estrangera. El centre concreta on. Proposta de prova per als [blocs parcials](../../catalogue/approved/es-ct-vies-fp-ifc-2.json) de grau mitjà i superior. La presència de 0156 o 0179 sola ha de deixar la comprovació pendent. Cal una evidència del centre vinculada a un altre mòdul elegible. No crear un mòdul addicional ni sumar hores per idioma.

**CFA.** La [guia d’adults, p. 13](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13) diferencia la càrrega de referència de COMPETIC 3 (105 h) de l’oferta trimestral. El centre ofereix almenys tres de cinc competències i la matrícula pot incloure’n més d’una al trimestre. Proposta de modelatge per separar nivell, oferta i matrícula. No dividir automàticament 105 entre tres ni repetir el total per competència.

## Auditoria retroactiva

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara org.jetbrains:annotations:23.0.0 sota [Apache-2.0](https://github.com/JetBrains/java-annotations/blob/23.0.0/LICENSE.txt), llicència oberta. Contrastada la capçalera de [NotNull.java](https://github.com/JetBrains/java-annotations/blob/23.0.0/common/src/main/java/org/jetbrains/annotations/NotNull.java). A [Apache-2.0.txt](../../app/src/main/assets/licenses/Apache-2.0.txt) coincideixen les condicions fins al final de la secció 9 ignorant blancs. L’apèndix de la versió de JetBrains inclou una atribució específica.

Mostra de 16 APK de prova (0.9.50–60 i 0.9.91–95). En cada APK, el recorregut class_defs → type_ids → string_ids dels DEX identifica 30 noms de classe diferents sota org/jetbrains/annotations, inclosa NotNull. Onze (.56–60 i .91–95) declaren la coordenada exacta al registre. En tots setze es localitzen les condicions sense l’apèndix en almenys una entrada amb «licen» al nom, ignorant blancs. No s’ha trobat una coincidència íntegra que inclogui l’apèndix específic. Aquesta diferència no acredita una prohibició comercial ni identifica la versió de cada binari.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [JetBrains](https://github.com/JetBrains/java-annotations/tree/23.0.0) | Identitat dels JAR i materials d’acompanyament sense verificar, especialment .50–55. | Contrastar JAR, NOTICE i documentació externa. Coordinar qualsevol retirada amb desenvolupament i el xat. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Cercar alternatives obertes. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets incerts. | Verificar mòduls, hores i RA per perfil. |
| [COMPETIC 3](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=13) | Oferta variable. | Verificar identificadors, hores per competència i drets del desglossament. |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/es/soc/com-ens-organitzem/centres-propis-formacio-cifo-cfpa/centres-dinnovacio-i-formacio-ocupacional-cifo/cifo-tarragona/cifo-tarragona-oferta-formativa/) | Oferta de l’any anterior. | Verificar edició, certificats i drets de 2027. |
| [URV](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/Curs%202023%202024/Correspondencies_CFGS_General_Web_Curs%202023_2024.pdf#page=163) | Correspondència antiga. | Contrastar 1723, RUCT 2501674 i drets actuals sense duplicar plans. |
| [Malemort-du-Comtat, 454,76 km](https://www.voldoiseau.com/commune/malemort-du-comtat/) · [0840511Z](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0840511Z&code_postal=84570&selection=Ecole+elementaire+Felix+Gras&type_etablissement=Ecole) | Possible duplicat de primària FR. | Verificar pla, vigència i drets. |
| [Mazan, 455,63 km](https://www.voldoiseau.com/commune/mazan/) · [0841043C](https://bulacad.ac-aix-marseille.fr/uploads/BA/BA933/BA_933.pdf#page=22) | Referència històrica de collège. | Verificar oferta, variació i drets. |
| [Mormoiron, 459,78 km](https://www.voldoiseau.com/commune/mormoiron/) · [0840946X](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0840946X&code_postal=84570&selection=Ecole+maternelle+MORMOIRON&type_etablissement=Ecole) | Possible duplicat de maternelle FR. | Verificar pla i drets. |
| [Villes-sur-Auzon, 461,87 km](https://www.voldoiseau.com/commune/villes-sur-auzon/) · [agrupació](https://buldep84.ac-aix-marseille.fr/uploads/BD84/BD499/Annexe%203%20Regroupement%20de%20communes.pdf?ts=1775892606#page=4) | Agrupació insuficient per acreditar un pla. | Confirmar 0840317N, oferta i reutilització. |

## Proves i represa

[0.9.95 (113), Actions correcta](https://github.com/blas-llavero/lectav/actions/runs/53203082401). SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos controlats i 32 casos invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Només s’han modificat controls de preparació, proves i documentació. Sense recompilació ni prova física. Certificat diferent de .94.

Radi parcial fins a 461,87 km. Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als ajuntaments. Reprendre ES-CT, altres famílies, certificats, URV, JAR, signatura, STAV, buits interiors i [Bédoin, 463,98 km](https://www.voldoiseau.com/commune/bedoin/).
