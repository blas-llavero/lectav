# LECTAV · Veus, horaris de batxillerat i tram de 30 a 35 km

28/12/2026, 19.24 h · [Lot anterior](2026-12-28-1824-pdfbox-galicia-vendrell.md) · [Estat de main examinat](https://github.com/blas-llavero/lectav/tree/d7578639b773601ab11bb78de08d44c611102e12)

Redacció original de LECTAV sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.ca). Citeu LECTAV, enllaceu l’informe i la llicència i indiqueu els canvis. Les fonts externes, models, bases de dades i programes conserven les seves condicions. Cap alta al catàleg.

## Prioritats per a desenvolupament

1. **Revisar les sis descàrregues opcionals abans de continuar oferint-les.** Si no es pot documentar la versió i el permís aplicable a cada paquet, retirar temporalment les opcions afectades del selector i de la instal·lació automàtica. No esborrar fitxers personals. Els motors de codi obert i les veus integrades segueixen una via diferent.
2. **Mantenir obertes les onze incidències anteriors.** A l’APK de prova, les deu URL diferents d’assets/territories.json i una altra URL del BOE dels avisos continuen marcades alhora com a verified i amb release_hold en [ES](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/catalogue/countries/ES/sources.json) i [FR](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/catalogue/countries/FR/sources.json). El [generador](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/catalogue/release-assets.mjs) continua sense consultar aquest camp. Resoldre l’autorització per versió o excloure les entrades afectades abans de redistribuir. És un bloqueig intern, no una llicència no oberta.
3. **Avisos PDFBox.** La [compilació històrica](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/app/build.gradle.kts) i [l’actual](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/build.gradle.kts) declaren la mateixa versió 2.0.27.0. El paquet 0.9.54 conté les 14 mètriques AFM. Aplicar la [comprovació anterior](2026-12-28-1824-pdfbox-galicia-vendrell.md) als binaris antics si es recuperen. La coincidència de dependència per si sola no demostra què contenia cada APK.

Aquest informe i el resum del projecte recullen el traspàs. No s’ha modificat cap paquet, flux de distribució, llicència ni fitxer de codi. Abans d’una retirada cal comprovar de nou main per evitar canvis concurrents.

## Comprovació del motor i dels models

[APK 0.9.54](https://github.com/blas-llavero/lectav/actions/runs/52294483890) · SHA-256 `4082dfef671d37c75e1cf3e6031f790203367af2c0b75c2bddc733bb6db7d19b`. Inspecció estàtica sense descarregar els models. S’han comptat 790 entrades a l’APK i 401 dins d’assets/lectav-voices.zip. En aquests dos nivells no hi ha entrades amb extensió .onnx, .ort, .tflite o .bz2. Els sis identificadors de veu apareixen als DEX. Això acredita referències de descàrrega, no la inclusió dels pesos.

- El [script de compilació](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/speech/build.sh) fixa [eSpeak NG](https://github.com/espeak-ng/espeak-ng/tree/4870adfa25b1a32b4361592f1be8a40337c58d6c) i empaqueta els diccionaris. El motor és GPLv3 o posterior. [BuiltinSpeech.kt](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/src/main/java/com/blasllavero/lectav/BuiltinSpeech.kt) defineix vint codis lingüístics amb dues variants. Pendent comprovar la procedència individual dels diccionaris.
- Els sis noms d’arxiu de [la revisió històrica](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/app/src/main/java/com/blasllavero/lectav/EmbeddedSpeech.kt) coincideixen amb els de [main](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/src/main/java/com/blasllavero/lectav/EmbeddedSpeech.kt#L23-L34). [La instal·lació](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/src/main/java/com/blasllavero/lectav/EmbeddedSpeech.kt#L160-L193) utilitza la [distribució de sherpa-onnx](https://github.com/k2-fsa/sherpa-onnx/releases/tag/tts-models). No hi ha una empremta SHA-256 esperada per model en aquest fitxer. [AutomaticCourseScreen.kt](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/src/main/java/com/blasllavero/lectav/AutomaticCourseScreen.kt#L237-L273) evita la descàrrega quan ja hi ha prou veus locals.
- [Piper](https://github.com/OHF-Voice/piper1-gpl/blob/main/docs/VOICES.md) remet a cada fitxa. La llicència del motor o una etiqueta del repositori no resol automàticament els drets de les gravacions, dels pesos o de les conversions. Per habilitar una descàrrega cal enllaçar la fitxa exacta amb l’arxiu efectiu, la versió, l’empremta i els avisos exigibles.

### Restricció acreditada sobre el material d’origen

| Referència | Motiu | Pas pendent |
|---|---|---|
| [Lessac](https://www.cstr.ed.ac.uk/projects/blizzard/2013/lessac_blizzard2013/license.html) · [fitxa](https://huggingface.co/rhasspy/piper-voices/blob/main/en/en_US/lessac/medium/MODEL_CARD) | El contracte del corpus limita els materials a recerca i exclou l’ús comercial. No s’atribueix automàticament aquesta limitació als pesos. | Excloure el corpus. Exigir prova específica de la llicència del model i del paquet convertit abans d’oferir-lo. |

### Drets de distribució del paquet sense acreditar

| Referència | Motiu | Pas pendent |
|---|---|---|
| [Ona](https://huggingface.co/rhasspy/piper-voices/resolve/main/ca/ca_ES/upc_ona/x_low/MODEL_CARD) i [Pau](https://huggingface.co/rhasspy/piper-voices/blob/main/ca/ca_ES/upc_pau/x_low/MODEL_CARD) | Les fitxes indiquen CC BY-SA 3.0 ES per al corpus. No acrediten per si soles les conversions INT8. | Verificar autoria, atribució, drets del conjunt i eventual obligació de compartir igual en cada conversió. |
| [Sharvard](https://huggingface.co/rhasspy/piper-voices/blob/main/es/es_ES/sharvard/medium/MODEL_CARD) | CC BY 3.0 declarat per a les dades, amb un model previ i requisits de versió. | Verificar el model de partida i la correspondència entre la fitxa i l’arxiu INT8. |
| [Amy](https://huggingface.co/rhasspy/piper-voices/blob/main/en/en_US/amy/low/MODEL_CARD) · [Mimic 3](https://github.com/MycroftAI/mimic3-voices) | Remissió a un repositori general sense localitzar l’avís individual aplicable. | Identificar la versió original i els permisos de conversió i distribució. |
| [Miro](https://huggingface.co/rhasspy/piper-voices/blob/main/es/es_ES/miro/high/MODEL_CARD) | Fitxa exacta inaccessible en aquesta comprovació. | Verificar l’origen i les condicions dels pesos, de la conversió i de l’ús comercial. |
| [Dades de pronunciació externes](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/src/main/java/com/blasllavero/lectav/EmbeddedSpeech.kt#L164-L181) | Arxiu descarregable diferent del construït amb l’APK. | Identificar-ne la revisió, els diccionaris inclosos, els permisos i l’empremta. |

## Base comuna ES · contrast de batxillerat aplicable a Tarragona, 0 km

[RD 243/2022, article 11 i annex IV](https://www.boe.es/buscar/act.php?id=BOE-A-2022-5521#aiv). Text consolidat merament informatiu, actualització publicada el 02/07/2026. Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Contrast propi no oficial, subjecte a les [condicions de reutilització](https://www.boe.es/informacion/aviso_legal/index.php) sobre atribució, data, conservació del sentit i identificació de les adaptacions. La comprovació de la norma no aixeca la retenció interna.

- El [paquet estatal](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/src/main/assets/packs/es-bach-1.json) coincideix amb el [fitxer històric](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/app/src/main/assets/packs/es-bach-1.json). Les 89 relacions de les 10 files tenen el camp horari a zero, sense tercer camp. Es repeteixen per herència a ES-CE i ES-ML. No comptar tres vegades ni interpretar zero com a absència de docència.
- L’annex fixa 87,5 hores per cadascuna de les sis matèries de modalitat escollides al conjunt de l’etapa. A la via de ciències i tecnologia, Matemáticas I a primer i l’elecció entre Matemáticas II i Matemáticas Aplicadas a las Ciencias Sociales II a segon no impliquen cursar totes dues alternatives. No assignar 87,5 hores indiscriminadament a totes les opcions ni traslladar aquests mínims com a horari efectiu català.
- [TerritoryPacks.kt](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/src/main/java/com/blasllavero/lectav/TerritoryPacks.kt#L38-L43) llegeix un enter quan no hi ha calendari estructurat. [TeachingSchedule.kt](https://github.com/blas-llavero/lectav/blob/d7578639b773601ab11bb78de08d44c611102e12/app/src/main/java/com/blasllavero/lectav/TeachingSchedule.kt) separa hores enteres i durada de sessió. Per a la prova de desenvolupament es proposa conservar exactament 5.250 minuts per matèria i 31.500 en total per les sis. Evitar truncar a 87 o arrodonir a 88. No s’ha introduït cap horari.

## Cerca geogràfica

Distàncies aproximades en línia recta des de Tarragona (41,1189 N, 1,2445 E), Haversine amb radi terrestre 6.371 km. Punts orientatius de nucli, no coordenades dels centres. Calafell i Montblanc queden dins del radi anterior en recalcular-los. Es revisen com a buits.

| Nucli | Enllaç i motiu | Pas pendent |
|---|---|---|
| Calafell · 28,5 km (41,199, 1,568) | [Portal municipal](https://calafell.cat/avis-legal) amb autorització escrita prèvia. [Calafell Treball](https://treball.calafell.cat/avis-legal) té condicions diferents per als continguts propis. | Comprovar llicència de cada fitxa, finalitats comercials i drets de conjunt. No extrapolar el permís a [Calafell Ocupació](https://ocupacio.calafell.cat/?p=3273). |
| Montblanc · 29,4 km (41,376, 1,161) | [Avís municipal](https://www.montblanc.cat/avis-legal) inaccessible. | Cercar una font primària oberta vigent per als ensenyaments i els codis de centre. |
| Segur de Calafell · 31,1 km (41,193, 1,603) | [Directori de secundària](https://calafell.cat/temes-i-serveis/ensenyament/educacio-secundaria) sota el portal municipal restringit. | Contrastar identificadors en una font independent reutilitzable. No crear cap regió per nucli. |
| L’Espluga de Francolí · 34,7 km (41,409, 1,092) | [Avís legal municipal](https://www.esplugadefrancoli.cat/avis-legal-i-politica-de-privacitat/) inaccessible. | Comprovar drets, centres i oferta del curs en una distribució oberta del Departament. |

## Represa

Tram següent de 35 a 40 km, prioritzant els centres més propers de cada banda del radi. Continuar l’auditoria de les dades lingüístiques, les onze retencions i els avisos de distribució. Reprendre en paral·lel els certificats de Tarragona i Reus i les equivalències URV. Cap subdivisió proposada. Cobertura parcial.
