# 1 de gener de 2027 · Nocturn, optativitat d’FP i JSpecify

[Represa](2027-01-01-recerca-095.md) · [Estat revisat](https://github.com/blas-llavero/lectav/tree/a6c34ff25248f467bd126ec8e278c8b3ceb16bbd). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Tarragona (0 km) i Reus (uns 12 km)

Cap alta. Les dues propostes següents són comprovacions curriculars per a ES-CT. Síntesi adaptada de les guies 2026–27 del Departament d’Educació i Formació Professional de la Generalitat de Catalunya, CC BY 4.0 a la p. 2 de cadascuna. [Seccions 2–4](https://creativecommons.org/licenses/by/4.0/legalcode.en) per a adaptació, redistribució, ús comercial i drets de base de dades que pugui concedir el titular. Sense extreure taules ni recursos externs.

1. [Batxillerat, p. 18–19](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=18). En el nocturn de tres blocs el Treball de Recerca es pot situar al I o al II. Cal validar una única elecció. La parella obligatòria I i II de modalitat ha d’ocupar dos blocs diferents que determina el centre. Els tres blocs de comunes fixes de [nocturn](../../catalogue/approved/es-ct-nocturn-1.json) no s’amplien amb una assignació arbitrària. En el règim general, quatre [proves permanents](../../catalogue/test-release-assets.mjs) comproven que, fins i tot recalculant l’empremta, es rebutgen 70 hores numèriques anuals, una etiqueta anual, el trasllat a primer i la duplicació entre cursos.
2. [FP, p. 7–8](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=7). Per a SMX, ASIX, DAM i DAW, validar l’oferta concreta abans de sumar optatives. Un mòdul de 66 o 99 hores i la combinació 66 + 33 són configuracions diferents. Tres de 33 exigeixen autorització. No deduir equivalència només de la suma, ni traslladar automàticament l’estada del mòdul d’origen quan es pren com a optatiu d’un altre cicle del mateix nivell. Els dos blocs parcials IFC es mantenen separats de les referències ES.

## Revisió retroactiva

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara org.jspecify:jspecify:1.0.0 sota [Apache-2.0](https://github.com/jspecify/jspecify/blob/v1.0.0/LICENSE), oberta. Comprovades les capçaleres de [Nullable.java](https://github.com/jspecify/jspecify/blob/v1.0.0/src/main/java/org/jspecify/annotations/Nullable.java), [NonNull.java](https://github.com/jspecify/jspecify/blob/v1.0.0/src/main/java/org/jspecify/annotations/NonNull.java), [NullMarked.java](https://github.com/jspecify/jspecify/blob/v1.0.0/src/main/java/org/jspecify/annotations/NullMarked.java) i [NullUnmarked.java](https://github.com/jspecify/jspecify/blob/v1.0.0/src/main/java/org/jspecify/annotations/NullUnmarked.java).

Els DEX dels 16 APK de prova 0.9.50–60 i 0.9.91–95 tenen quatre definicions sota org/jspecify (class_defs → type_ids → string_ids). A .95 corresponen als quatre fitxers anteriors. Onze APK (.56–60 i .91–95) declaren la coordenada exacta. La coincidència de noms no identifica el JAR històric.

A main, [Apache-2.0.txt](../../app/src/main/assets/licenses/Apache-2.0.txt) coincideix amb el cos de la llicència fins al final de les condicions, ignorant espais i línies buides. L’apèndix d’aplicació és present amb el text complet a [PDFBox-LICENSE.txt](../../app/src/main/assets/licenses/PDFBox-LICENSE.txt). En eliminar els blancs de les entrades ZIP amb «licen» al nom, s’ha trobat el text complet de referència en 11 APK (.55–60 i .91–95). Aquesta coincidència textual no atribueix la dependència a PDFBox.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Històric](2027-01-01-recerca-095.md) | .50–54 sense coincidència completa pel mètode indicat, .50–55 sense coordenada confirmada. | Comprovar JAR, avisos i materials externs amb desenvolupament i el xat abans de qualsevol retirada. |
| [6102 i 6109](2027-01-01-convalidacions-browser.md) | NC-ND confirmada. | Localitzar alternatives obertes. |
| [XTEC](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Altres drets i abast sense verificar. | Contrastar identificador, hores, RA i autorització per oferta. |
| [CIFO Tarragona](https://serveiocupacio.gencat.cat/es/soc/com-ens-organitzem/centres-propis-formacio-cifo-cfpa/centres-dinnovacio-i-formacio-ocupacional-cifo/cifo-tarragona/cifo-tarragona-oferta-formativa/) | Oferta de 2026, vigència actual incerta. | Contrastar edició 2027, mòduls, drets i possibles duplicats de grau C. |
| [URV](https://seuelectronica.urv.cat/media/upload/pdf/20260219_norm_acad_grau_master_26_27_cat_editora_4_1_5847.pdf) | La normativa acadèmica no acredita per si sola el pla ni la reutilització. | Verificar 1723, RUCT 2501674 i els plans de màster de Reus amb registre i drets específics. |
| [Courthézon, 444,70 km](https://www.voldoiseau.com/commune/courthezon/) · [0840246L](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0840246L&code_postal=84350&selection=Ecole+maternelle+Val+Seille&type_etablissement=Ecole) | Possible duplicat de maternelle FR. | Verificar oferta, variació i drets. |
| [Monteux, 446,48 km](https://www.voldoiseau.com/commune/monteux/) · [0840698C](https://bulacad.ac-aix-marseille.fr/uploads/BA/BA981/BA_981.pdf#page=80) | Referència històrica de collège. | Confirmar vigència, diferències i drets. |
| [Jonquières, 447,67 km](https://www.voldoiseau.com/commune/jonquieres-84/) · [0840558A](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0840558A&code_postal=84150&selection=Ecole+%C3%A9l%C3%A9mentaire+priv%C3%A9e+de+Causans&type_etablissement=Ecole) | Possible duplicat de primària FR. | Verificar pla i drets. |
| [Sarrians, 449,03 km](https://www.voldoiseau.com/commune/sarrians/) · [0841003J](https://bulacad.ac-aix-marseille.fr/uploads/BA/BA981/BA_981.pdf#page=80) | Referència històrica de maternelle. | Confirmar vigència, diferències i drets. |
| [Carpentras, 451,15 km](https://www.voldoiseau.com/commune/carpentras/) · [0840499L](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0840499L&code_postal=84200&selection=Ecole+elementaire+Gandie&type_etablissement=Ecole) | Possible duplicat de primària FR. | Verificar pla i drets. |

## Represa

[0.9.95 (113), Actions correcta](https://github.com/blas-llavero/lectav/actions/runs/53203082401). SHA-256 `5b505360c2760092047404bc2683ea4a87a00dabaa9cdd5d4b187992a817690b`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 81 recursos controlats, 32 casos d’APK invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Sense nova compilació ni prova física. Pendent continuïtat del certificat amb .94.

Reprendre ES-CT, JAR, CFA, STAV, buits interiors i [Mazan, 455,63 km](https://www.voldoiseau.com/commune/mazan/). Radi parcial fins a 451,15 km, Haversine amb R de 6.371 km des de 41,1189 N i 1,2445 E fins als ajuntaments.
