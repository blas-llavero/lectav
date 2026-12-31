# LECTAV · 31/12/2026 · Conciliació dels 57 paquets històrics

[Informe anterior](2026-12-31-0923-historic-56-urv.md) · [main de partida](https://github.com/blas-llavero/lectav/tree/a275fbab99dcee1662b983fa70b2555b8215c244). [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) per a les aportacions originals. Fonts i components amb drets propis. Codi GPL-3.0-or-later.

## Resultat de l’auditoria

L’[índex original](https://github.com/blas-llavero/lectav/blob/367926fe32628676bd4145f5bde9cd38037369ed/app/src/main/assets/packs/index.json) i [held](../../catalogue/distribution-hold.json) coincideixen en els 57 identificadors, territoris i revisions. A la [revisió 205a01c](https://github.com/blas-llavero/lectav/tree/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs) l’índex ja era buit, però el text dels 57 JSON coincidia amb l’original. La [comparació amb main](https://github.com/blas-llavero/lectav/compare/205a01c6cf7f841a3846435555dc0f7c3e6296b4...a275fbab99dcee1662b983fa70b2555b8215c244) confirma les 57 retirades. Cap retirada addicional ni canvi d’historial. Cal coordinar qualsevol intervenció amb desenvolupament i el xat del projecte.

Encreuament literal de courses[][3] amb source_url dels [registres](../../catalogue/countries). 249 països, 584 entrades de fonts. Les 1.575 files antigues remeten a 351 URL diferents, totes localitzades.

| Motiu | URL | Files | Pas pendent |
|---|---:|---:|---|
| verified amb release_hold | 178 | 640 | Verificar versió, abast, drets del conjunt i atribució de cada adaptació. |
| link_only amb release_hold | 69 | 621 | Mantenir només l’enllaç i comprovar permisos. |
| link_only sense marca individual | 60 | 92 | Respectar el bloqueig del paquet i verificar permisos. |
| blocked amb release_hold | 32 | 190 | Examinar la causa registrada abans de qualsevol revisió. |
| blocked sense marca individual | 12 | 32 | Mantenir l’exclusió i identificar la restricció concreta. |

Les 124 files sense marca individual continuen excloses. La classificació blocked no demostra per si sola una llicència no oberta. Per reproduir el contrast cal creuar l’índex de retirada amb els registres fins i tot quan manca release_hold. Els recomptes són de files històriques, sense deduplicar, i no representen cursos nous.

## Dependències i compilacions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Gradle anterior a .50](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/build.gradle.kts) · [execució 52250623072](https://github.com/blas-llavero/lectav/actions/runs/52250623072) | La revisió declara 0.9.48. L’execució consultada d’una altra revisió .48 no retorna artefactes. No s’ha acreditat una .49. | Rastrejar altres compilacions i comprovar els binaris de VoxSherpa-TTS v2.11.1 i sherpa-onnx 1.13.4 contra les fonts GPLv3 i Apache-2.0. |
| [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) | Arch Core common i runtime 2.2.0 declarats Apache-2.0. | Contrastar els dos POM, els artefactes resolts i els avisos. |

## Tarragona 0 km i Reus ≈12,1 km

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Batxillerat](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=11) | Remissió a la intranet per a l’estada. | Contrastar la durada per curs i modalitat abans d’assignar hores. |
| [SMX](https://repositori.educacio.gencat.cat/bitstream/handle/20.500.12694/6109/orientacions_centres_educatius_organitzar_cicle_formatiu_grau_mitja_sistemes_microinformatics_xarxes.pdf?isAllowed=y&sequence=1) · [ASIX](https://repositori.educacio.gencat.cat/bitstream/handle/20.500.12694/6111/orientacions_centres_educatius_organitzar_cicle_formatiu_grau_superior_administracio_sistemes_informatics_xarxa.pdf?isAllowed=y&sequence=1) · [DAM](https://repositori.educacio.gencat.cat/bitstream/handle/20.500.12694/6101/orientacions_centres_educatius_organitzar_cicle_formatiu_grau_superior_desenvolupament_aplicacions_multiplataforma.pdf?isAllowed=y&sequence=1) | No s’ha acreditat una llicència aplicable als tres documents del repositori. | Verificar metadades de cada dipòsit, cohort, hores i RA sense aplicar-hi automàticament les condicions del portal XTEC. |
| [DAW](https://repositori.educacio.gencat.cat/bitstream/handle/20.500.12694/6104/orientacions_centres_educatius_organitzar_cicle_formatiu_grau_superior_desenvolupament_aplicacions_web_perfil_professional_bioinformatica.pdf?isAllowed=y&sequence=1) | Possible confusió d’un perfil específic amb el cicle general. | Localitzar l’edició general i verificar les dues autoritzacions per separat. |
| [Grau URV](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) · [registre ES](../../catalogue/countries/ES/sources.json) | El paquet universitari antic combina cinc files només enllaçables i una bloquejada. | Verificar per institució el RUCT, la cohort i els drets de cada pla. |

### Restricció comercial confirmada

[Avís XTEC](https://xtec.gencat.cat/ca/avis-legal/) · Ús personal no comercial per al material subjecte a l’avís. Excloure’l i verificar els permisos específics de les fonts independents.

### Certificats d’informàtica · comprovació de versions

El [RD 1531/2011, anàlisi jurídica](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503#analisis) estableix dotze certificats. El paquet històric es-cert-ifc conté onze files. La diferència no permet afirmar que falti un únic certificat. Cal contrastar els codis amb les referències estatals actuals, la [modificació transversal de 2013](https://www.boe.es/buscar/doc.php?id=BOE-A-2013-3092), les [actualitzacions dels annexos I–IV, VII–IX i XII](https://www.boe.es/buscar/doc.php?id=BOE-A-2013-9707) i la [de l’annex XI](https://www.boe.es/buscar/doc.php?id=BOE-A-2014-7654). Mantenir el bloqueig fins a comprovar substitucions i vigència individual.

Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Contrast i agrupació propis a 31/12/2026, sense aval oficial. [Condicions I–V](https://www.boe.es/informacion/aviso_legal/index.php) per a documents coberts, incloent extracció, adaptació i reutilització comercial amb citació, preservació del sentit i indicació de canvis. Sense importar bases ni estendre el permís a tercers.

## Tram parcial 280–285 km

[Fleury, 281,6 km](https://www.voldoiseau.com/commune/fleury-11/) · [Sectorització, pàg. 10](https://www.ac-montpellier.fr/media/41761/download#page=10) · [Centre 0110023R](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0110023R). Buit interior del tram. Mateixa destinació que Salles-d’Aude, 281,8 km. Contrastar l’oferta 2026–27 una sola vegada per centre i conservar la base FR. Haversine amb radi 6.371 km des de 41,1189 N, 1,2445 E fins a la seu municipal.

## Controls i represa

Cap alta ni canvi funcional. [Actions 0.9.91 (109)](https://github.com/blas-llavero/lectav/actions/runs/52843135150) correcta. SHA-256 d5fbf476d2e414c2ab231951c4b5472601176a8ceba2ad3627a2a979683ce249. Han passat node catalogue/check-data-rights.mjs, node catalogue/release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py sobre l’entorn reconstruït anteriorment. 79 recursos comprovats, 20 casos negatius rebutjats. Sense repetir compilació, Gradle ni selector en dispositiu. Pendent la continuïtat del certificat.

Reprendre ES-CT, PFI, altres famílies, correspondències de certificats, URV, CFA i STAV, completar 280–285 km i revisar les versions anteriors a .48. Preservar els trams parcials.

## Annex · motius d’exclusió per fitxer

Cada columna remet al pas de verificació de la taula inicial. Els enllaços identifiquen la revisió històrica.

| Fitxer històric | verified retingudes | link_only | blocked |
|---|---:|---:|---:|
| [andalucia-escuela-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/andalucia-escuela-1.json) | 10 | 0 | 0 |
| [andalucia-infantil-bach-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/andalucia-infantil-bach-1.json) | 37 | 0 | 0 |
| [aragon-infantil-primaria-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/aragon-infantil-primaria-1.json) | 38 | 0 | 0 |
| [asturias-infantil-eso-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/asturias-infantil-eso-1.json) | 0 | 0 | 31 |
| [australia-f10-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/australia-f10-1.json) | 11 | 0 | 0 |
| [balears-escola-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/balears-escola-1.json) | 0 | 12 | 0 |
| [br-fundamental-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/br-fundamental-1.json) | 0 | 9 | 0 |
| [canarias-escuela-ull-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/canarias-escuela-ull-1.json) | 0 | 61 | 11 |
| [cantabria-infantil-eso-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/cantabria-infantil-eso-1.json) | 25 | 0 | 0 |
| [castilla-leon-escuela-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/castilla-leon-escuela-1.json) | 0 | 28 | 0 |
| [castilla-mancha-escuela-fp-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/castilla-mancha-escuela-fp-1.json) | 59 | 12 | 0 |
| [cat-universitats-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/cat-universitats-1.json) | 0 | 5 | 1 |
| [cat-upc-plans-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/cat-upc-plans-1.json) | 0 | 0 | 20 |
| [de-bb-kita-grundschule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-bb-kita-grundschule-1.json) | 6 | 0 | 1 |
| [de-be-kita-grundschule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-be-kita-grundschule-1.json) | 0 | 25 | 0 |
| [de-bw-kita-grundschule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-bw-kita-grundschule-1.json) | 1 | 0 | 7 |
| [de-by-kita-grundschule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-by-kita-grundschule-1.json) | 0 | 17 | 0 |
| [de-dual-it-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-dual-it-1.json) | 0 | 0 | 15 |
| [de-hb-kita-grundschule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-hb-kita-grundschule-1.json) | 5 | 0 | 0 |
| [de-he-kita-grundschule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-he-kita-grundschule-1.json) | 0 | 0 | 9 |
| [de-hh-kita-grundschule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-hh-kita-grundschule-1.json) | 0 | 5 | 8 |
| [de-hh-mittlerer-landweg-klasse2-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-hh-mittlerer-landweg-klasse2-1.json) | 0 | 0 | 1 |
| [de-mv-schule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-mv-schule-1.json) | 39 | 0 | 1 |
| [de-ni-schule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-ni-schule-1.json) | 0 | 32 | 0 |
| [de-nw-schule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-nw-schule-1.json) | 0 | 81 | 1 |
| [de-rp-schule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-rp-schule-1.json) | 0 | 1 | 23 |
| [de-sh-schule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-sh-schule-1.json) | 0 | 0 | 38 |
| [de-sl-schule-beruf-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-sl-schule-beruf-1.json) | 0 | 41 | 13 |
| [de-sn-schule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-sn-schule-1.json) | 0 | 107 | 2 |
| [de-st-schule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-st-schule-1.json) | 0 | 5 | 17 |
| [de-th-schule-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/de-th-schule-1.json) | 0 | 30 | 2 |
| [dj-fondamental-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/dj-fondamental-1.json) | 0 | 11 | 0 |
| [england-school-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/england-school-1.json) | 11 | 0 | 0 |
| [es-bach-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/es-bach-1.json) | 10 | 0 | 0 |
| [es-cert-ifc-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/es-cert-ifc-1.json) | 11 | 0 | 0 |
| [es-grado-c-ifc-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/es-grado-c-ifc-1.json) | 14 | 0 | 0 |
| [es-infantil-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/es-infantil-1.json) | 6 | 0 | 0 |
| [es-mefd-bach-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/es-mefd-bach-1.json) | 25 | 0 | 0 |
| [es-mefd-fp-ifc-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/es-mefd-fp-ifc-1.json) | 8 | 0 | 0 |
| [euskadi-escuela-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/euskadi-escuela-1.json) | 0 | 17 | 0 |
| [extremadura-escuela-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/extremadura-escuela-1.json) | 0 | 12 | 0 |
| [galicia-fp-cm-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/galicia-fp-cm-1.json) | 116 | 0 | 0 |
| [galicia-fp-cs-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/galicia-fp-cs-1.json) | 170 | 0 | 0 |
| [galicia-fp-gb-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/galicia-fp-gb-1.json) | 0 | 56 | 0 |
| [galicia-fp-gm-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/galicia-fp-gm-1.json) | 0 | 8 | 0 |
| [galicia-fp-gs-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/galicia-fp-gs-1.json) | 0 | 28 | 0 |
| [galicia-infantil-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/galicia-infantil-1.json) | 6 | 0 | 0 |
| [it-fvg-sl-scienze-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/it-fvg-sl-scienze-1.json) | 0 | 0 | 5 |
| [madrid-infantil-eso-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/madrid-infantil-eso-1.json) | 2 | 14 | 0 |
| [madrid-primaria-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/madrid-primaria-1.json) | 0 | 6 | 0 |
| [melilla-escuela-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/melilla-escuela-1.json) | 18 | 0 | 0 |
| [murcia-escuela-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/murcia-escuela-1.json) | 12 | 0 | 0 |
| [navarra-escuela-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/navarra-escuela-1.json) | 0 | 66 | 0 |
| [pt-escola-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/pt-escola-1.json) | 0 | 12 | 0 |
| [rioja-escuela-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/rioja-escuela-1.json) | 0 | 12 | 0 |
| [uv-gei-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/uv-gei-1.json) | 0 | 0 | 4 |
| [valencia-escola-1.json](https://github.com/blas-llavero/lectav/blob/205a01c6cf7f841a3846435555dc0f7c3e6296b4/app/src/main/assets/packs/valencia-escola-1.json) | 0 | 0 | 12 |
