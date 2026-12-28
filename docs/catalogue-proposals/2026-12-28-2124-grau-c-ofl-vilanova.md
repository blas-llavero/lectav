# LECTAV · Grau C, tipografies i Vilanova i la Geltrú

28/12/2026 · [Lot anterior](2026-12-28-2024-certificats-cldr-cubelles.md) · [Estat de main](https://github.com/blas-llavero/lectav/tree/532bbb4523642516ef2bd94ff9409720842617bb)

[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.ca) només per a les aportacions originals. Citeu LECTAV, l’informe, la llicència i els canvis. Les fonts conserven els seus drets. Codi GPLv3 o posterior sense canvis. **Cap alta ni retirada executada.**

## Traspàs a desenvolupament

1. El [registre ES](https://github.com/blas-llavero/lectav/blob/532bbb4523642516ef2bd94ff9409720842617bb/catalogue/countries/ES/sources.json) manté la retenció de distribució de BOE-A-2025-6797. És una de les onze ja comunicades. El [generador](https://github.com/blas-llavero/lectav/blob/532bbb4523642516ef2bd94ff9409720842617bb/catalogue/release-assets.mjs) selecciona el paquet sense consultar release_hold. Excloure’l del proper empaquetatge mentre duri la retenció i comprovar que desapareix de les dues destinacions. Revisar la resta de retencions del lot anterior abans de distribuir. La retenció interna no implica una llicència tancada del BOE.
2. Conservar les fonts obertes amb els avisos corresponents. Afegir el text OFL i els crèdits en un lloc accessible de l’aplicació per evitar dependre de l’enllaç antic incrustat. Cap nova dependència amb prohibició comercial confirmada en aquest lot.
3. Revalidar la punta de main i les actuacions ja fetes abans d’intervenir. Aquesta revisió només publica documentació. Continuen oberts els seguiments de [PDFBox](2026-12-28-1824-pdfbox-galicia-vendrell.md) i [veus](2026-12-28-1924-veus-batxillerat-espluga.md).

## Comprovació retroactiva del grau C · 0 km

El [paquet IFC](https://github.com/blas-llavero/lectav/blob/532bbb4523642516ef2bd94ff9409720842617bb/app/src/main/assets/packs/es-grado-c-ifc-1.json) coincideix amb la [versió històrica](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/app/src/main/assets/packs/es-grado-c-ifc-1.json). A assets/territories.json de [l’APK 0.9.54](https://github.com/blas-llavero/lectav/actions/runs/52294483890), SHA-256 `4082dfef671d37c75e1cf3e6031f790203367af2c0b75c2bddc733bb6db7d19b`, les 14 files de cadascun dels àmbits ES-CE i ES-ML coincideixen íntegrament amb el paquet. No hi ha altres files amb prefix ifc_c_ en aquest fitxer. Són 14 identificadors compartits, no 28 plans. Conservar una base ES amb referències d’àmbit. A Tarragona i Reus només es contrasta la part estatal. No traslladar-hi la distribució horària del MEFD.

Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Contrast propi no oficial del [RD 207/2025, publicació original del 04/04/2025](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-6797), annexos I.3, II.3 i IV. [Condicions del BOE](https://www.boe.es/informacion/aviso_legal/index.php) per a documents coberts, amb reutilització comercial, transformació i difusió, atribució, fidelitat, dates, identificació dels canvis i conservació de metadades. L’anàlisi es limita a dades normatives. No valida drets sobre bases externes, materials de tercers, vigència de cada oferta ni períodes lectius.

- Annex I.3. Coincideixen els 14 codis, les 14 sumes amb les durades orientatives i les 56 associacions certificat–codi de mòdul. Hi ha 34 codis de mòdul diferents. Conservar els zeros inicials. Compartir mòduls no implica equivalència de certificats.
- Annex II.3. De les 42 assignacions diferents de prevenció, 36 tenen el mateix codi i hores a la taula del certificat respectiu. L’annex IV acredita 30 h del mòdul 1782, present als 14 certificats. En total hi ha suport directe per a 50 de 56 assignacions horàries.
- La suma correcta no demostra per si sola la distribució entre mòduls. No s’ha utilitzat cap resta per validar hores.

| Enllaç | Motiu de retenció | Verificació pendent |
|---|---|---|
| [Annexos I i II, apartats 3.e, f i h](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-6797) | Les taules de competències no detallen 0224 a IFC_C_002_4B, 0228 a IFC_C_003_4B ni 0370 a IFC_C_002_5B. | Localitzar la disposició horària aplicable a cada mòdul, versió i àmbit. |
| [Annexos I i II, apartats 3.m i n](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-6797) | Falten a les taules respectives 0373 i 0485 a IFC_C_007_5B i 0485 a IFC_C_008_5B. | Verificar l’aplicació transversal de les hores i les modificacions posteriors. No extrapolar automàticament de 3.j–l. |

## Renderització de matemàtiques

El [script de preparació](https://github.com/blas-llavero/lectav/blob/532bbb4523642516ef2bd94ff9409720842617bb/scripts/prepare_pdf_math_assets.sh) coincideix amb [l’històric](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/scripts/prepare_pdf_math_assets.sh). A assets/math/ de la mateixa APK, katex-LICENSE.txt i markdown-it-LICENSE.txt coincideixen, ignorant espais als extrems, amb les llicències MIT de [KaTeX 0.16.47](https://github.com/KaTeX/KaTeX/blob/v0.16.47/LICENSE) i [markdown-it 14.3.0](https://github.com/markdown-it/markdown-it/blob/14.3.0/LICENSE). Preservar els avisos. Aquesta prova no certifica tot el codi transitiu.

Per als 20 TTF, 20 WOFF i 20 WOFF2 d’assets/math/fonts/ s’ha llegit amb fontTools la taula name, camp 13. Els 60 indiquen SIL Open Font License 1.1 i nom reservat. Són 20 dissenys en tres formats. La [OFL, condicions 1–5](https://openfontlicense.org/open-font-license-official-text/) permet distribuir amb programari comercial, preservant llicència i crèdits, amb restriccions de venda aïllada i de noms reservats en modificacions. No aplicar MIT a les tipografies.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [FAQ oficial OFL](https://openfontlicense.org/ofl-faq/) · [script](https://github.com/blas-llavero/lectav/blob/532bbb4523642516ef2bd94ff9409720842617bb/scripts/prepare_pdf_math_assets.sh) | Hi ha metadades amb enllaç i no hi ha text OFL separat a assets/math/. La FAQ admet enllaços en metadades i dona instruccions específiques per a mòbils. | Verificar accessibilitat dels crèdits i del text complet en Android. No es declara infracció confirmada. |
| [Dependències de markdown-it](https://github.com/markdown-it/markdown-it/blob/14.3.0/package.json) | El manifest no prova quines versions i porcions acaben a markdown-it.min.js. | Contrastar el paquet de distribució i els avisos dels components realment integrats. |

## Tram de 40 a 45 km

Vilanova i la Geltrú, **42,0 km**. Punt municipal aproximat (41,224 N, 1,726 E), des de Tarragona (41,1189 N, 1,2445 E), Haversine amb radi terrestre 6.371 km. No és una mesura fins a l’edifici de cada centre.

| Enllaç | Motiu d’exclusió | Pas pendent |
|---|---|---|
| [EPSEVG en català](https://epsevg.upc.edu/ca/estudis/grau-en-enginyeria-informatica) · [castellà](https://epsevg.upc.edu/es/escuela/es/estudios/grado-en-ingenieria-informatica) · [avís UPC](https://www.upc.edu/ca/avis-legal) | L’avís general exigeix permís escrit si no hi ha excepció. Les dues pàgines poden correspondre al mateix pla. | Verificar codi RUCT, versió, centre i coincidències amb [l’inventari](https://github.com/blas-llavero/lectav/blob/532bbb4523642516ef2bd94ff9409720842617bb/catalogue/coverage.json) mitjançant una font oberta. Vincular llengües si coincideixen. |
| [IMET](https://vilanova.cat/directori/detall?id=46729&id_tema=50000) · [Institut](https://www.vilanova.cat/directori/detall?id=2870&id_tema=3648) · [avís municipal](https://www.vilanova.cat/avis_legal) | Restriccions expresses de còpia, transformació i ús comercial llevat d’autorització o habilitació legal. | Buscar una distribució oberta independent amb drets de conjunt i de cada component, codis i oferta vigent. |

## Represa

Tram explorat fins a 45 km amb buits. Continuar de 45 a 50 km, ordenant els nuclis per distància, inclosa Móra la Nova (aprox. 49,7 km). Revisar els sis desglossaments pendents, dependències transitives i diccionaris de veu. Mantenir obertes les verificacions locals de Tarragona, Reus i la URV. Cap subdivisió nova ni cap candidat admès.
