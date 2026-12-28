# LECTAV · Certificats professionals, llengua del curs i tram de 35 a 40 km

28/12/2026, 20.24 h · [Lot anterior](2026-12-28-1924-veus-batxillerat-espluga.md) · [Estat examinat](https://github.com/blas-llavero/lectav/tree/9946cf66e950bc0eae58ddc56c995cb24881282e/)

[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.ca) per a les aportacions originals. Citeu LECTAV, l’informe, la llicència i els canvis. Les fonts de tercers mantenen les seves condicions. Cap incorporació, retirada ni modificació de l’aplicació.

## Prioritats de desenvolupament

- Mantenir obertes les onze retencions de distribució. S’han tornat a confrontar les deu URL diferents de les files d’assets/territories.json i l’altra URL del BOE d’assets/catalogue-notices.txt de [l’APK 0.9.54](https://github.com/blas-llavero/lectav/actions/runs/52294483890) amb els registres [ES](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/catalogue/countries/ES/sources.json) i [FR](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/catalogue/countries/FR/sources.json). Les onze tenen alhora verified i release_hold. [El generador](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/catalogue/release-assets.mjs) continua sense consultar aquest camp. Contrastar cada autorització de versió i excloure de la redistribució allò que no estigui acreditat. No són onze incidències noves ni onze llicències tancades.
- [SettingsRepository.kt](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/app/src/main/java/com/blasllavero/lectav/SettingsRepository.kt) pot canviar l’idioma del material segons la població lingüística del país. En obrir un curs desat prioritza la llengua desada si és vàlida. En crear o canviar un curs, comprovar primer la llengua docent del programa o la versió oficial triada. Preservar la tria de l’usuari i no modificar l’idioma de la interfície.
- Cap prohibició comercial nova acreditada dins del paquet de certificats o de CLDR. Continuen pendents les accions dels informes de [PDFBox](2026-12-28-1824-pdfbox-galicia-vendrell.md) i [models de veu](2026-12-28-1924-veus-batxillerat-espluga.md). Aquest és el traspàs públic a desenvolupament. Cal tornar a comprovar main abans de qualsevol retirada.

## Base estatal aplicable a Tarragona i Reus

**0 km, àmbit estatal.** [RD 1531/2011](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503), annexos I a XII, i [RD 686/2011](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-10055), annex I. Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Contrast propi no oficial dels textos originals. [Condicions de reutilització](https://www.boe.es/informacion/aviso_legal/index.php) amb atribució, fidelitat, dates, identificació d’adaptacions i conservació de metadades. Només s’han contrastat dades curriculars normatives. No s’estén aquesta base a guies externes, a drets privats sobre bases de dades ni a l’oferta actual d’un centre.

El [paquet de certificats](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/app/src/main/assets/packs/es-cert-ifc-1.json) és idèntic al de la [revisió històrica](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/app/src/main/assets/packs/es-cert-ifc-1.json). Les onze files consten a ES en el directori de l’APK. Per als annexos I a XI s’ha contrastat cada codi MF o MP i la seva durada en la relació de mòduls de l’annex corresponent i se n’ha recalculat la suma. Coincideixen **45 de 45 parells codi–hores i 11 d’11 totals**. No s’han sumat dues vegades les unitats formatives incloses dins d’un mòdul. És una comprovació dels plans publicats, no una confirmació de vigència, calendari o equivalència automàtica amb el grau C.

| Identificador històric | Annex | Hores comprovades |
|---|---|---:|
| IFCD0110 | I | 560 |
| IFCT0210 | II | 600 |
| IFCT0110 | III | 530 |
| IFCM0110 | IV | 550 |
| IFCM0210 | V | 580 |
| IFCT0310 | VI | 650 |
| IFCM0310 | VII | 610 |
| IFCD0210 | VIII | 590 |
| IFCM0410 | IX | 680 |
| IFCT0410 | X | 610 |
| IFCT0510 | XI | 500 |

El certificat IFCT0109 ja té una entrada pròpia a [StageCatalogue.kt](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/app/src/main/java/com/blasllavero/lectav/StageCatalogue.kt). A l’annex I del RD 686/2011 els cinc mòduls formatius sumen 420 h i MP0175 aporta 80 h, total 500 h. No duplicar el pla en un segon paquet ni per idioma. Distingir els mòduls compartits de l’equivalència del títol complet.

| Enllaç de control | Motiu de l’exclusió | Pas pendent |
|---|---|---|
| [IFCT0610, annex XII](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) · [incidència preexistent](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/catalogue/coverage.json) | Reconfirmada la diferència de 30 h. El total publicat és 680 h i la suma és 150 + 210 + 210 + 80 = 650 h. L’apartat específic de MP0397 també diu 80 h. No consta al paquet d’onze ni a les seves files ES de l’APK. | Exigir correcció oficial o aclariment competent i validar transició de règim. No inventar 30 h ni substituir unilateralment el total. |
| [Fitxa ministerial](https://www.todofp.es/buscadorgradosfp/ficha?grado=C&id=875&navegar=0) | La vista accessible no aporta un desglossament que resolgui el conflicte. | Contrastar identificador, normativa posterior i oferta efectiva de Tarragona i Reus abans de cap alta. |

## Dades lingüístiques i drets

El fitxer [CountryLanguage.kt](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/app/src/main/java/com/blasllavero/lectav/CountryLanguage.kt) coincideix amb la [revisió històrica](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/app/src/main/java/com/blasllavero/lectav/CountryLanguage.kt). S’ha comparat amb [territoryInfo.json de CLDR 49.0.0](https://github.com/unicode-org/cldr-json/blob/49.0.0/cldr-json/cldr-core/supplemental/territoryInfo.json), blob Git 4bee3ddc0c987adcf4d66130c74fb1e973a314d6. La [llicència de la versió](https://github.com/unicode-org/cldr-json/blob/49.0.0/LICENSE) és Unicode License v3. Permet copiar, adaptar, publicar, distribuir i vendre els fitxers coberts amb l’avís corresponent. L’[avís de main](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/app/src/main/assets/UNICODE-LICENSE.txt) i el de l’APK coincideixen amb el text de la versió, ignorant espais als extrems. Conservar-lo. No s’ha acreditat cap necessitat de retirar CLDR per aquesta llicència.

- 247 assignacions territorials comparades amb el màxim numèric de languagePopulation, normalitzant el separador d’escriptura. Les 247 coincideixen amb algun màxim. Hi ha 10 empats. Aquesta mètrica inclou segones llengües.
- En **18 casos** la selecció no té marca d’oficialitat a CLDR tot i haver-hi una altra llengua marcada official. Codis BE, ET, BF, BQ, CV, DZ, LB, SY, MA, ML, MR, MU, NA, NE, SC, SL, YT i ZM. Són casos de prova, no dictàmens jurídics sobre la llengua de cada país. A ES el màxim és es, cosa que no acredita la llengua d’un curs concret de Catalunya.
- Dels 247 codis territorials assignats, 155 coincideixen literalment amb una de les 20 llengües de [BuiltinSpeech.kt](https://github.com/blas-llavero/lectav/blob/9946cf66e950bc0eae58ddc56c995cb24881282e/app/src/main/java/com/blasllavero/lectav/BuiltinSpeech.kt) i 92 no. Això no mesura la qualitat de síntesi ni les equivalències entre variants.
- [Noms anglesos CLDR 49](https://github.com/unicode-org/cldr-json/blob/49.0.0/cldr-json/cldr-localenames-full/main/en/languages.json). 98 de 102 etiquetes coincideixen literalment. Dues claus inclouen escriptura. Els codis apc i mey apareixen en les dades territorials, però aquest contrast no acredita la procedència exacta dels seus noms anglesos. Verificar les etiquetes amb una font oberta abans de reutilitzar-les en dades noves.

## Tram de 35 a 40 km

Punts aproximats dels nuclis en graus decimals. Distàncies en línia recta des de Tarragona (41,1189 N, 1,2445 E), Haversine amb radi terrestre 6.371 km. No són distàncies a edificis escolars. Cap nova divisió curricular.

| Nucli | Enllaç i motiu | Pas pendent |
|---|---|---|
| Vimbodí i Poblet · 35,2 km (41,400, 1,050) | [Ensenyament](https://www.vimbodiipoblet.cat/ensenyament) · [Avís](https://www.vimbodiipoblet.cat/avis-legal) inaccessible. Drets sense verificar. | Validar llicència de la fitxa i codis de centre en una font independent. |
| Falset · 35,7 km (41,145, 0,820) | [Ensenyament](https://www.falset.org/node/23) · [Condicions](https://www.falset.org/avis-legal) amb consentiment exprés per reproduir o distribuir. | Excloure els continguts del portal. Buscar una distribució autoritzada de l’oferta vigent. |
| Cubelles · 37,2 km (41,207, 1,673) | [Referència municipal](https://www.cubelles.cat/informacio-i-actualitat/noticies/ja-esta-disponible-la-guia-de-loferta-educativa-del-garraf-per-al-curs-2026-2027.html) · [Guia comarcal](https://www.ccgarraf.cat/guies-comarcals/oferta-educativa-del-garraf). Els avisos de [Cubelles](https://www.cubelles.cat/altres-continguts/avis-legal) i del [Garraf](https://www.ccgarraf.cat/altres-continguts/avis-legal) admeten transformació i distribució dels continguts propis amb atribució, data i preservació del sentit, amb prevalença de condicions particulars. | Verificar llicència de cada document, abast comercial i drets de conjunt. Un enllaç municipal a la guia comarcal no genera un segon pla. |

## Punt de represa

Radi explorat fins a 40 km, amb buits. Continuar de 40 a 45 km cap a Vilanova i la Geltrú i altres nuclis segons distància. Prioritzar els identificadors i les equivalències de certificats, els avisos dels recursos de veu i les retencions encara obertes. Mantenir en paral·lel la verificació dels centres de Tarragona, Reus i les seus de la URV. No s’han publicat còpies de les fonts excloses.
