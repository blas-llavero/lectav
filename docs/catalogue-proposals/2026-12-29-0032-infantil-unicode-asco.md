# LECTAV · Educació infantil, dades de veu i tram de 55 a 60 km

29/12/2026 · [Lot anterior](2026-12-28-2322-markdown-urv-mora-ebre.md) · [Estat examinat](https://github.com/blas-llavero/lectav/tree/fb9e6ab05cd8a8063644db746194b062a859c2f0)

[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.ca) només per a les aportacions originals. Citeu LECTAV, l’informe, la llicència i els canvis. Les fonts conserven els seus drets. Cap alta ni retirada executada. Codi GPLv3 o posterior sense canvis.

## Traspàs a desenvolupament

1. Mantenir la retenció del [paquet infantil](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/app/src/main/assets/packs/es-infantil-1.json) mentre consti release_hold al [registre ES](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/catalogue/countries/ES/sources.json). És una de les onze retencions anteriors. El [generador](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/catalogue/release-assets.mjs) encara no comprova aquest camp. Excloure el paquet de la propera distribució fins a resoldre l’autorització i la classificació de l’opció de religió en les tres destinacions.
2. Verificar l’avís Unicode històric de les dades de veu abans de redistribuir-les. No s’ha acreditat una nova prohibició comercial en les dependències revisades. Mantenir els seguiments de [Markdown](2026-12-28-2322-markdown-urv-mora-ebre.md) i [mandarí i cantonès](2026-12-28-2229-diccionaris-fp-mora-la-nova.md).
3. Revalidar main i les intervencions ja efectuades abans de qualsevol retirada. Aquesta revisió només publica documentació.

## Base estatal · 0 km

Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Síntesi pròpia no oficial del [RD 95/2022](https://www.boe.es/buscar/act.php?id=BOE-A-2022-1654), text consolidat informatiu amb última actualització indicada el 02/02/2022. [Condicions del BOE](https://www.boe.es/informacion/aviso_legal/index.php) amb reutilització comercial, distribució i transformació dels documents coberts, atribució, fidelitat, dates, identificació de canvis i conservació de metadades. Limitat a fets normatius. No s’estén a guies externes, bases alienes ni continguts confessionals.

El [paquet actual](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/app/src/main/assets/packs/es-infantil-1.json) coincideix amb [l’històric](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/app/src/main/assets/packs/es-infantil-1.json). Després d’aplicar el sufix de presentació del generador, les sis files coincideixen íntegrament amb cadascuna de les tres còpies ES, ES-CE i ES-ML d’assets/territories.json de [l’APK 0.9.54](https://github.com/blas-llavero/lectav/actions/runs/52294483890). Són **sis identificadors locals i dos cicles**, sense evidència de divuit plans diferents.

| Identificadors locals | Edat | Contrast amb els articles 3, 8, 9 i 11 |
|---|---|---|
| es-ei-1 a es-ei-3 | 0–3 anys | Tres àrees en cada tram. Els elements de l’annex II són orientatius al primer cicle. |
| es-ei-4 a es-ei-6 | 3–6 anys | Les mateixes tres àrees i una opció diferenciada. Els mínims són del segon cicle. |

Les 18 aparicions de les àrees coincideixen amb les denominacions de l’article 8. Els trams anuals són una desagregació de LECTAV. Reutilitzar una base per cicle. L’article 11 no dona una càrrega numèrica per àrea. Els 21 valors zero del paquet són tractats com a durada pendent a [TerritoryPacks.kt](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/app/src/main/java/com/blasllavero/lectav/TerritoryPacks.kt) i [TeachingSchedule.kt](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/app/src/main/java/com/blasllavero/lectav/TeachingSchedule.kt). No certifiquen zero hores lectives.

| Enllaç | Motiu | Pas de verificació |
|---|---|---|
| [Disposició addicional primera](https://www.boe.es/buscar/act.php?id=BOE-A-2022-1654) · [MainActivity.kt](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/app/src/main/java/com/blasllavero/lectav/MainActivity.kt) · [CurriculumCatalogue.kt](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/app/src/main/java/com/blasllavero/lectav/CurriculumCatalogue.kt) | Al segon cicle les famílies poden triar. A la conversió de matèries regionals, catalogueSubjectsFor retorna una llista buida i el valor per defecte és SubjectKind.COMMON fins i tot amb l’etiqueta opcional. | Provar es-ei-4, 5 i 6 amb i sense la tria i preservar el caràcter opcional. L’anàlisi estàtica no demostra una selecció forçada. |
| [Decret 21/2023](https://portaljuridic.gencat.cat/eli/es-ct/d/2023/02/07/21) · [XTEC](https://xtec.gencat.cat/ca/curriculum/infantil/) · [orientació oficial](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Infantil.pdf) | La guia indica una organització en quatre eixos. El text consolidat del portal jurídic no ha estat llegible en aquesta consulta. | Acreditar vigència, annex i drets exactes abans de proposar la diferència catalana. No duplicar les àrees estatals ni crear una nova subdivisió. |

## Dades de veu

APK SHA-256 `4082dfef671d37c75e1cf3e6031f790203367af2c0b75c2bddc733bb6db7d19b`. La [compilació de LECTAV](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/app/speech/build.sh) fixa eSpeak NG 1.52.0. El [motor](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/README.md) i [UCD Tools](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/src/ucd-tools/README.md) declaren GPLv3 o posterior. El [fitxer de llicència de les dades UCD](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/src/ucd-tools/COPYING.UCD) permet modificació, distribució i venda mantenint l’avís a les còpies o documentació associada.

Les quatre biblioteques liblectavvoice.so per a arm64-v8a, armeabi-v7a, x86 i x86_64 contenen les cadenes ucd_get_category, ucd_tolower i ucd_toupper. La [regla de dades](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/cmake/data.cmake) inclou les llistes de símbols quan existeixen. El [generador](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/tools/emoji) admet dades CLDR i anotacions pròpies.

A assets/lectav-voices.zip s’han contrastat els fitxers espeak-ng-data/*_dict amb [les llistes *_emoji](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/dictsource) per a ca, es, en, fr, de, it, pt, nl, pl i ru. Mostra de 50 claus úniques d’un sol caràcter superior a U+FFFF per llengua, excloent línies comentades, des de l’índex zero i amb pas igual a la part entera del nombre de claus dividit per 50. **500 de 500 coincidències UTF-8**. És una prova de presència de claus, sense acreditar l’origen ni la pronunciació de cada entrada.

| Enllaç | Motiu | Pas de verificació |
|---|---|---|
| [COPYING.UCD](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/src/ucd-tools/COPYING.UCD) · [avís de LECTAV](https://github.com/blas-llavero/lectav/blob/fb9e6ab05cd8a8063644db746194b062a859c2f0/app/src/main/assets/UNICODE-LICENSE.txt) · [termes Unicode](https://www.unicode.org/copyright.html) | El primer indica 1991–2018. L’avís V3 de l’APK indica 2015–2024. No s’ha trobat la seqüència literal 1991-2018 Unicode a les entrades descomprimides de primer nivell. | Verificar la versió de les dades incorporades, els avisos de la documentació lliurada i la cobertura de cada font. Conservar l’avís històric si és aplicable. |
| [Anotacions](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/tools/emoji) · [exemple català](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/dictsource/ca_emoji) | La mostra no identifica la versió de CLDR ni les aportacions pròpies. | Reconstruir la procedència per llista i comprovar drets sobre les dades i les adaptacions abans de donar-les per verificades. |

## Tram de 55 a 60 km

Distàncies aproximades en línia recta des de Tarragona (41,1189 N, 1,2445 E). Haversine amb radi terrestre 6.371 km i punts municipals arrodonits. Sense noves divisions curriculars.

| Enllaç | Motiu | Pas de verificació |
|---|---|---|
| [Ascó · 57,0 km](https://equipaments.asco.cat/equipaments/detall/10%26lang%3Dcat) · [avís](https://www.asco.cat/avis-legal/) | Avís inaccessible. No s’ha acreditat l’abast sobre el subdomini. | Verificar la fitxa de centre al directori oficial i els permisos específics. |
| [Flix · 59,4 km](https://www.flix.cat/entitats/categoria/educacio/) · [avís](https://www.flix.cat/avis-legal/) | Condicions no verificables en la consulta directa. | Contrastar identificadors i oferta del curs actual en una font oberta. |
| [Igualada · 59,8 km](https://www.igualada.cat/fitxers/regidories/ensenyament-i-universitats/pdf/EducaciInfantiliPrimaria.pdf) · [avís](https://www.igualada.cat/ca/avis-legal) | Restricció expressa de reproducció, comercialització i transformació no autoritzades, amb excepció personal i privada. | Excloure el document municipal. Buscar una distribució independent amb drets oberts de conjunt i de cada component. |

## Represa

Tram explorat fins a 60 km amb buits. Continuar de 60 a 65 km segons distància, contrastar les hores per cicle de primària i els avisos històrics Unicode. Mantenir obertes les comprovacions locals de Tarragona, Reus i la URV, inclosa la discrepància del RUCT 1500284.
