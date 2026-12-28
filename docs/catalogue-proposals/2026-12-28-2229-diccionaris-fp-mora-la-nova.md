# LECTAV · Diccionaris, hores d’FP i tram de 45 a 50 km

28/12/2026 · [Lot anterior](2026-12-28-2124-grau-c-ofl-vilanova.md) · [Estat examinat](https://github.com/blas-llavero/lectav/tree/423011ed58dae67f0547eb4a92beb95f1ceb2761)

[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.ca) per a les aportacions originals. Citeu LECTAV, l’informe, la llicència i els canvis. Queden fora les fonts i els components de tercers. Es manté GPLv3 o posterior per al codi. Cap alta ni retirada executada.

## Traspàs prioritari a desenvolupament

Abans de la propera distribució, comprovar l’atribució i les condicions dels dos diccionaris següents. Si no es poden acreditar, excloure els components afectats de la compilació i comprovar el resultat dins del ZIP. Revisar també les llistes de base abans de donar per suficient desactivar els extres. Preservar el motor obert. No hi ha una nova prohibició comercial confirmada en aquesta mostra. Revalidar main i coordinar cada canvi amb desenvolupament per evitar retirades simultànies.

[Compilació de LECTAV](https://github.com/blas-llavero/lectav/blob/423011ed58dae67f0547eb4a92beb95f1ceb2761/app/speech/build.sh) i [regles de dades d’eSpeak NG 1.52.0](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/cmake/data.cmake). La compilació activa per defecte els diccionaris addicionals disponibles i empaqueta el directori de dades. El fitxer assets/lectav-espeak-license.txt de [l’APK 0.9.54](https://github.com/blas-llavero/lectav/actions/runs/52294483890) coincideix amb [COPYING](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/COPYING), GPLv3. Això acredita el text del motor. Cada font addicional requereix la seva pròpia comprovació.

A assets/lectav-voices.zip hi ha **114 fitxers amb sufix _dict**. S’han verificat dos fitxers dins d’espeak-ng-data, yue_dict (563.571 bytes) i cmn_dict (1.566.347 bytes). Per a cada llista extra s’han seleccionat claus úniques d’un sol caràcter Han absents de la llista base, en ordre de primera aparició. Mostra de 100 des de l’índex zero amb pas igual a la part entera del nombre de claus dividit per 100. Coincidència UTF-8 de 100/100 en cada binari. És un indici de presència, sense validar totes les entrades ni la pronunciació. APK SHA-256 `4082dfef671d37c75e1cf3e6031f790203367af2c0b75c2bddc733bb6db7d19b`.

| Enllaç | Motiu de retenció | Pas de verificació |
|---|---|---|
| [yue_listx](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/dictsource/extra/yue_listx) · [base](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/dictsource/yue_list) · [CC BY-SA 3.0, secció 4](https://creativecommons.org/licenses/by-sa/3.0/legalcode.en) | La capçalera declara llicència oberta amb atribució i compartir igual. No s’ha localitzat el marcador by-sa/3.0 ni CC BY-SA en la inspecció textual dels fitxers de l’APK i del ZIP. | Verificar crèdits, text o URI, canvis, llicència aplicable al binari i separació de la col·lecció. Comprovar també avisos accessibles fora del binari. |
| [cmn_listx](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/dictsource/extra/cmn_listx) · [base](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/dictsource/cmn_list) · [Unihan](https://www.unicode.org/license.txt) · [CC-CEDICT](https://www.mdbg.net/chinese/dictionary?page=cedict) | Es combinen fonts. No s’ha trobat el marcador CC-CEDICT. La [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/legalcode.en) publicada avui pel proveïdor no acredita la versió històrica incorporada. | Identificar els dos lliuraments originals i les correccions, comprovar atribució, drets de base de dades, adaptació i condicions de redistribució del conjunt. |

## Grau C i cicles formatius

**0 km** per la regla estatal aplicable a Tarragona i Reus. Els horaris ministerials es contrasten com a auditoria de fitxers ja existents. No es projecten a Catalunya.

Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Comparació pròpia no oficial a 28/12/2026. [Condicions de reutilització](https://www.boe.es/informacion/aviso_legal/index.php) amb ús comercial i transformació dels documents coberts, atribució, dates, identificació de canvis, fidelitat i conservació de metadades. Només s’han comparat fets normatius, sense estendre les condicions a materials externs ni a altres bases de dades.

L’[article 7.3 del RD 659/2023](https://www.boe.es/buscar/act.php?id=BOE-A-2023-16889#a7) i l’[article 29 del RD 207/2025](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-6797#a29) relacionen les durades dins del mateix àmbit. L’article 29.2 fa prescriptius els totals de l’annex I per al MEFD. Els horaris següents són dels cicles de grau D segons les ordres originals. Les hores setmanals i el curs no es poden traslladar automàticament als certificats.

| Certificat IFC_C_ | Mòdul | Hores | Cicle de contrast | Curs i hores setmanals | Ordre |
|---|---|---:|---|---|---|
| 002_4B | 0224 | 220 | SMR | 2n · 7 | [EFD/657/2024](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-13179) |
| 003_4B | 0228 | 160 | SMR | 2n · 5 | [EFD/657/2024](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-13179) |
| 002_5B | 0370 | 170 | ASIR | 1r · 5 | [EFD/659/2024](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-13181) |
| 007_5B | 0373 | 130 | DAW | 1r · 4 | [EFD/659/2024](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-13181) |
| 007_5B i 008_5B | 0485 | 220 | DAW | 1r · 7 | [EFD/659/2024](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-13181) |

Les sis assignacions tenen ara corroboració indirecta per cinc codis. Es mantenen separades de les 50 acreditades directament al lot anterior. No hi ha sis certificats nous. Els [certificats](https://github.com/blas-llavero/lectav/blob/423011ed58dae67f0547eb4a92beb95f1ceb2761/app/src/main/assets/packs/es-grado-c-ifc-1.json) i els [cicles](https://github.com/blas-llavero/lectav/blob/423011ed58dae67f0547eb4a92beb95f1ceb2761/app/src/main/assets/packs/es-mefd-fp-ifc-1.json) coincideixen amb les versions històriques [C](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/app/src/main/assets/packs/es-grado-c-ifc-1.json) i [D](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/app/src/main/assets/packs/es-mefd-fp-ifc-1.json). Les 36 assignacions tècniques de 4B i 5B tenen coincidència de codi i hores al paquet de cicles. Les sis de 3B pertanyen a un nivell que aquest paquet no cobreix. Les 22 files dels dos paquets consten íntegrament tant a ES-CE com a ES-ML dins assets/territories.json. Reutilitzar una base i referències d’àmbit.

| Enllaç | Motiu | Pas de verificació |
|---|---|---|
| [Registre ES](https://github.com/blas-llavero/lectav/blob/423011ed58dae67f0547eb4a92beb95f1ceb2761/catalogue/countries/ES/sources.json) | Les tres publicacions 2024-13179, 2024-13181 i 2025-6797 tenen verified i release_hold. Són tres de les onze retencions anteriors. | Mantenir l’exclusió recomanada fins a validar versions vigents, correspondència normativa, drets i avisos de la distribució concreta. |

## Tram de 45 a 50 km

Distàncies aproximades entre nuclis des de Tarragona (41,1189 N, 1,2445 E), Haversine amb radi terrestre 6.371 km. Cap subdivisió curricular nova.

| Enllaç | Motiu | Pas de verificació |
|---|---|---|
| [Vilafranca del Penedès · 45,6 km](https://serveiseducatius.xtec.cat/altpenedes/comunitat/centres-educatius-mapa/educacio-secundaria/) · [avís municipal](https://www.vilafranca.cat/avis-legal) | L’avís municipal no acredita drets sobre el directori XTEC ni habilitació oberta del conjunt. | Verificar condicions pròpies del directori, codis i oferta de cada centre. |
| [Sitges · 49,2 km](https://www.sitges.cat/serveis/ensenyament) | La consulta directa no ha permès acreditar les condicions del portal. | Contrastar l’oferta amb una distribució oficial oberta i datada. |
| [Móra la Nova · 49,7 km](https://www.moralanova.cat/entitats/categoria/educacio/) · [avís](https://www.moralanova.cat/avis-legal/) | Avís inaccessible durant la verificació. | Comprovar permisos, àmbit i codis mitjançant una font alternativa oberta. |

## Represa

Radi explorat fins a 50 km amb buits. Continuar de 50 a 55 km, començant per Móra d’Ebre (aprox. 50,8 km). Recuperar el buit de Sant Pere de Ribes (46,9 km) quan hi hagi una font verificable. Prioritzar els altres diccionaris, les dependències de markdown-it i les variants vigents dels horaris. Mantenir obertes les comprovacions de Tarragona, Reus i la URV.
