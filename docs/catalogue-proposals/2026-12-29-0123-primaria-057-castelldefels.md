# LECTAV · Verificació de 0.9.57, primària i tram de 60 a 65 km

29/12/2026 · [Últim lot geogràfic](2026-12-29-0032-infantil-unicode-asco.md) · [Retirada de 0.9.55](2026-12-29-release-0.9.55.md) · [Estat examinat](https://github.com/blas-llavero/lectav/tree/c659a89728b148be2ef02e8d84a86bb519e428b8)

[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.ca) només per a les aportacions originals. Citeu LECTAV, l’informe, la llicència i els canvis. Les fonts conserven els seus drets. Codi GPLv3 o posterior sense canvis. Cap alta.

## Traspàs a desenvolupament

**Retirada comprovada en la compilació examinada.** Els 57 noms i versions de [distribution-hold.json](https://github.com/blas-llavero/lectav/blob/c659a89728b148be2ef02e8d84a86bb519e428b8/catalogue/distribution-hold.json) coincideixen amb les 57 rutes de paquets del [canvi de retirada](https://github.com/blas-llavero/lectav/commit/608ee3dca8d38346c71c7df3616d6b967bd0785c). L’[índex](https://github.com/blas-llavero/lectav/blob/c659a89728b148be2ef02e8d84a86bb519e428b8/app/src/main/assets/packs/index.json) és buit. El [generador](https://github.com/blas-llavero/lectav/blob/c659a89728b148be2ef02e8d84a86bb519e428b8/catalogue/release-assets.mjs) exigeix que només hi hagi l’índex al directori i que no hi hagi el fitxer curricular antic. No repetir les retirades. Els bloquejos de les fonts continuen sent rellevants si es proposa recuperar contingut històric.

S’ha inspeccionat l’artefacte 18099214722 de [GitHub Actions 52415474724](https://github.com/blas-llavero/lectav/actions/runs/52415474724). SHA-256 de l’APK de prova 0.9.57 `a7efb39fdb3339aa48b872f1d72d9a6f903a7ae87ae7bfcbf46e53c2a3430293`, coincident amb el registre de compilació. El ZIP de l’APK passa la comprovació d’integritat, assets/territories.json és un objecte buit, no hi ha entrades a assets/packs/ ni fitxers ONNX. Les onze empremtes de recursos d’[aquest manifest](https://github.com/blas-llavero/lectav/blob/c659a89728b148be2ef02e8d84a86bb519e428b8/catalogue/release-pins.json) coincideixen amb els bytes de l’APK. La integració opcional de ChatGPT es manté al projecte. No s’ha utilitzat l’API ni modificat la distribució.

### Dependències i avisos

- [Runtime.txt](https://github.com/blas-llavero/lectav/blob/c659a89728b148be2ef02e8d84a86bb519e428b8/app/src/main/assets/licenses/Runtime.txt) conté 128 coordenades diferents, 125 etiquetades Apache-2.0 i 3 MIT. La [comprovació Gradle](https://github.com/blas-llavero/lectav/blob/c659a89728b148be2ef02e8d84a86bb519e428b8/app/build.gradle.kts) ha registrat 92 artefactes per variant debug i release. El nombre d’entrades autoritzades no equival al nombre de binaris distribuïts. La comprovació de pertinença a la llista no verifica per si sola tots els drets.
- Les entrades MIT corresponen a bcpkix, bcprov i bcutil jdk15to18 1.72. [BouncyCastle.txt](https://github.com/blas-llavero/lectav/blob/c659a89728b148be2ef02e8d84a86bb519e428b8/app/src/main/assets/licenses/BouncyCastle.txt) coincideix amb l’APK i amb la [llicència de la versió](https://github.com/bcgit/bc-java/blob/r1rv72/LICENSE.html) després de retirar les etiquetes HTML i ignorar espais. Cap restricció no comercial acreditada en aquest contrast de llicències.
- L’avís assets/lectav-ucd-license.txt coincideix byte a byte amb [COPYING.UCD](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/src/ucd-tools/COPYING.UCD). El [script](https://github.com/blas-llavero/lectav/blob/c659a89728b148be2ef02e8d84a86bb519e428b8/app/speech/build.sh) desactiva els dos extres. Dels 114 diccionaris de [0.9.54](https://github.com/blas-llavero/lectav/actions/runs/52294483890), 112 coincideixen byte a byte, yue_dict és absent i cmn_dict passa d’1.566.347 a 72.543 bytes. Hi ha 113 diccionaris a 0.9.57. Es tanca la comprovació de presència de l’avís UCD i de retirada dels extres.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Anotacions de veu](2026-12-29-0032-infantil-unicode-asco.md) | L’avís UCD no acredita la procedència individual de les anotacions. | Identificar la versió CLDR i les aportacions per llengua. |
| [Dependències de Markdown](2026-12-28-2322-markdown-urv-mora-ebre.md) | Els avisos ara són presents. Encara manca atribuir versions exactes al codi minificat. | Comparar el mapa de fonts original amb la distribució concreta. |

## Base comuna ES · 0 km a Tarragona

Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Contrast propi no oficial del [RD 157/2022, annex IV original](https://www.boe.es/buscar/doc.php?id=BOE-A-2022-3296) i del [consolidat informatiu](https://www.boe.es/buscar/act.php?id=BOE-A-2022-3296#ai-4), última actualització indicada el 02/03/2022. [Condicions de reutilització del BOE](https://www.boe.es/informacion/aviso_legal/index.php) amb ús comercial, adaptació i redistribució dels documents coberts, atribució, fidelitat, dates, identificació de canvis i conservació de metadades. Limitat a fets normatius, sense estendre la reutilització a altres bases ni a materials de centre.

Les tres files del [directori històric](https://github.com/blas-llavero/lectav/blob/13684c0e249bdadc6cb3f9a4a242687adb2cbbc6/app/src/main/assets/territories.json) coincideixen amb les de 0.9.54 a ES, ES-CE i ES-ML. Són tres cicles compartits. Coincideixen les **22 associacions positives d’àrea, cicle i hores** dels dos textos del BOE i del fitxer. Els dos zeros de valors cívics dels primers cicles no són assignacions positives. Sumes calculades per cicle complet, sense convertir-les en hores anuals ni en l’horari individual d’un alumne.

| ID històric local | Cicle | Àrees amb hores | Hores de la taula | Matemàtiques |
|---|---|---:|---:|---:|
| boe-1 | 1r | 7 | 1.030 | 180 |
| boe-2 | 2n | 7 | 1.035 | 185 |
| boe-3 | 3r | 8 | 1.085 | 180 |

L’annex preveu un marge del 10 % per organitzar la llengua cooficial, amb un límit de detracció del 30 % per matèria. No es pot inferir la distribució catalana concreta d’aquesta regla. La disposició addicional primera recull la tria de religió. No tractar les hores de la taula com una obligació de cursar-la. Cap subdivisió creada.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Registre ES](https://github.com/blas-llavero/lectav/blob/c659a89728b148be2ef02e8d84a86bb519e428b8/catalogue/countries/ES/sources.json) · [annex IV](https://www.boe.es/buscar/act.php?id=BOE-A-2022-3296#ai-4) | La font continua amb verified i release_hold. El fragment històric #aiv difereix de l’actual #ai-4. | Vincular els dos localitzadors al mateix identificador documental, mantenir el bloqueig i validar atribució, dret de conjunt i concreció curricular vigent abans de cap alta. |

## Tram de 60 a 65 km

Haversine amb radi terrestre 6.371 km, des de Tarragona (41,1189 N, 1,2445 E). Punts municipals aproximats de Cervera (41,670 N, 1,272 E) i Castelldefels (41,280 N, 1,976 E). No s’han mesurat trajectes fins a edificis.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Cervera · 61,3 km](https://pee.cervera.cat/recursos-educatius-de-la-zona/centres-educatius) · [avís](https://pee.cervera.cat/avis-legal) | Avís no recuperable directament. Drets sense verificar. | Contrastar identificadors, curs i llicència de conjunt al directori oficial. |
| [Castelldefels · 63,8 km](https://www.castelldefels.org/ca/serveis/guia-educativa/centres-educatius) · [avís](https://www.castelldefels.org/ca/avis-legal) | La consulta parcial no acredita redistribució, adaptació ni ús comercial. | Verificar permisos de cada fitxa i drets sobre la selecció. |
| [EETAC · 63,8 km · català](https://www.upc.edu/ca/graus/enginyeria-de-satel-lits-castelldefels-eetac) · [castellà](https://www.upc.edu/es/grados/ingenieria-de-satelites-castelldefels-eetac) · [avís UPC](https://www.upc.edu/ca/avis-legal) | Permís escrit exigit amb caràcter general. Possible duplicat de l’[inventari històric](https://github.com/blas-llavero/lectav/blob/13684c0e249bdadc6cb3f9a4a242687adb2cbbc6/catalogue/coverage.json). | Buscar la publicació normativa i el codi RUCT, comprovar el desplegament i les optatives i vincular les versions lingüístiques. |

## Represa

Tram explorat fins a 65 km amb buits. Continuar de 65 a 70 km amb Gandesa i altres nuclis per distància. Prioritzar la verificació dels horaris històrics d’ESO, els avisos dels components transitius i les comprovacions obertes de Tarragona, Reus i la URV. No s’ha modificat cap fitxer de desenvolupament.
