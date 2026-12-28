# LECTAV · Dependències de Markdown, URV i tram de 50 a 55 km

28/12/2026 · [Lot anterior](2026-12-28-2229-diccionaris-fp-mora-la-nova.md) · [Estat examinat](https://github.com/blas-llavero/lectav/tree/e76774083221a66d7d75d062d53c587343ef98a5)

[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.ca) únicament per a les aportacions originals. Citeu LECTAV, l’informe, la llicència i els canvis. Les fonts conserven els seus drets. Cap alta ni retirada executada. Es manté GPLv3 o posterior per al codi.

## Traspàs a desenvolupament

**Revisar els avisos de cinc dependències abans de redistribuir el renderitzador.** Les cinc llicències de referència són obertes. La incidència afecta la traçabilitat i els avisos. Identificar les versions integrades a la distribució, conservar els avisos aplicables i verificar l’APK resultant. Si no es poden acreditar, excloure el component afectat fins a resoldre-ho. Revalidar main abans d’intervenir. Es mantenen les retencions i els dos diccionaris del lot anterior.

El [script actual](https://github.com/blas-llavero/lectav/blob/e76774083221a66d7d75d062d53c587343ef98a5/scripts/prepare_pdf_math_assets.sh) coincideix amb [l’històric](https://github.com/blas-llavero/lectav/blob/1166fb670e38f685bb872554caa067986a72171d/scripts/prepare_pdf_math_assets.sh). Copia la distribució precompilada i l’avís principal de markdown-it 14.3.0. El [procés de construcció original](https://github.com/markdown-it/markdown-it/blob/14.3.0/support/build-dist.mjs) integra les dependències de la variant UMD minificada. Els imports d’[index](https://github.com/markdown-it/markdown-it/blob/14.3.0/lib/index.mjs) i [utils](https://github.com/markdown-it/markdown-it/blob/14.3.0/lib/common/utils.mjs) identifiquen cinc biblioteques. No s’ha comptat argparse només perquè figuri al [manifest](https://github.com/markdown-it/markdown-it/blob/14.3.0/package.json).

[APK 0.9.54](https://github.com/blas-llavero/lectav/actions/runs/52294483890) · assets/math/markdown-it.min.js · 124.782 bytes · SHA-256 `70fe17bd06c7fa819f03a1ed10957904318103624198845dc893b309bf495e28`.

Les versions següents són les de referència dels rangs declarats. Les coincidències de contingut no identifiquen necessàriament una versió única.

| Component i llicència | Prova a l’APK |
|---|---|
| [entities 4.5.0 · BSD de dues clàusules](https://github.com/fb55/entities/blob/v4.5.0/LICENSE) | Coincideixen les 15.242 unitats UTF-16 de la [taula HTML](https://github.com/fb55/entities/blob/v4.5.0/src/generated/decode-data-html.ts) amb la cadena del constructor Uint16Array un cop descodificats els escapaments. |
| [uc.micro 2.1.0 · MIT](https://github.com/markdown-it/uc.micro/blob/2.1.0/LICENSE.txt) | Coincidència literal de l’expressió regular de la [categoria P](https://github.com/markdown-it/uc.micro/blob/2.1.0/categories/P/regex.mjs). |
| [mdurl 2.0.0 · MIT](https://github.com/markdown-it/mdurl/blob/2.0.0/LICENSE) | Referència mdurl al paquet i import directe. La llicència conté dos avisos, inclòs el de la base del parser. |
| [linkify-it 5.0.2 · MIT](https://github.com/markdown-it/linkify-it/blob/5.0.2/LICENSE) | Import directe i coincidència del diagnòstic de validació d’esquemes. |
| [punycode.js 2.3.1 · MIT](https://github.com/mathiasbynens/punycode.js/blob/v2.3.1/LICENSE-MIT.txt) | Import directe i coincidència del diagnòstic de desbordament. |

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Avisos de la compilació](https://github.com/blas-llavero/lectav/blob/e76774083221a66d7d75d062d53c587343ef98a5/scripts/prepare_pdf_math_assets.sh) | Cap de les sis línies de copyright de referència apareix literalment als fitxers descomprimits de primer nivell de l’APK, ignorant majúscules i espais als extrems. Això no descarta avisos reformatejats ni documentació externa. | Recuperar el mapa de fonts de la distribució original, comprovar versions, atribucions i condicions BSD en la documentació lliurada. Verificar també la procedència de les taules generades. |

## Reus · control de coherència de la URV

Aproximadament 13 km des de Tarragona. Revisió local pendent. Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Contrast propi no oficial de l’[acord de 2024](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-19392) i la [resolució de 17/11/2025](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-24364). [Condicions del BOE](https://www.boe.es/informacion/aviso_legal/index.php) amb atribució, fidelitat, dates, identificació dels canvis i conservació de metadades. Limitat a fets dels documents coberts. No s’ha importat cap guia docent ni base universitària.

| Enllaç | Motiu d’exclusió | Pas de verificació |
|---|---|---|
| [RUCT 1500284, annex](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-24364) · [Grau en Estudis d’Arquitectura](https://catalegestudis.urv.cat/grau/grau-en-estudis-darquitectura/) | El quadre global del BOE assigna 199 ECTS obligatoris i 7 al TFG. El detall, separant les matèries mixtes, dona 196 i 10 respectivament. Amb 78 bàsics i 16 optatius tots dos sumen 300. La suma total amaga la discrepància. | Exigir rectificació o versió oficial coherent, vigència, drets del pla i vinculació de les versions lingüístiques. No sumar tota l’oferta optativa ni duplicar les pràctiques. |
| [Registre ES](https://github.com/blas-llavero/lectav/blob/e76774083221a66d7d75d062d53c587343ef98a5/catalogue/countries/ES/sources.json) · [cobertura](https://github.com/blas-llavero/lectav/blob/e76774083221a66d7d75d062d53c587343ef98a5/catalogue/coverage.json) | No s’hi ha localitzat literalment 1500284 ni BOE-A-2025-24364. Pot haver-hi antecedents amb identificadors locals. | Comprovar centre, curs d’implantació i equivalències amb el pla anterior abans d’admetre cap proposta. |

## Directori comú i tram de 50 a 55 km

Distàncies aproximades entre nuclis amb Haversine, radi de 6.371 km i origen Tarragona (41,1189 N, 1,2445 E). El directori és una via de comprovació de centres, sense crear regions ni itineraris nous.

| Enllaç | Motiu | Pas de verificació |
|---|---|---|
| [Directori de la Generalitat](https://educacio.gencat.cat/ca/serveis-tramits/directoris-centres/index.html) · [metadades](https://analisi.transparenciacatalunya.cat/api/views/kvmv-ahh4) · [fitxa estatal](https://datos.gob.es/es/catalogo/a09002970-directorio-de-centros-docentes1) · [condicions](https://administraciodigital.gencat.cat/ca/dades/dades-obertes/informacio-practica/llicencies/) | kvmv-ahh4 remet a condicions d’ús. La llicència general permet distribució i transformació amb atribució, data i preservació del sentit, però no cobreix automàticament cada component. | Verificar excepcions, drets de conjunt i ús comercial per camp i curs. Tractar els formats d’exportació com una sola font i contrastar els codis sense dades personals. |
| [Móra d’Ebre · 50,8 km](https://www.moradebre.cat/equipament/tipus/educatiu/) · [avís](https://www.moradebre.cat/avis-legal/) | Avís inaccessible en la consulta directa. | Contrastar identificadors i oferta amb el directori oficial. |
| [Benissanet · 51,7 km](https://www.benissanet.cat/avis-legal/) | Prohibició expressa de reproducció sense permís escrit. | Excloure el portal i buscar dades independents amb llicència oberta. |
| [Ginestar · 52,0 km](https://www.ginestar.cat/) · [avís](https://www.ginestar.cat/avis-legal/) | Condicions no verificables en la consulta directa. | Cercar la fitxa oficial del centre i comprovar la vigència de les etapes. |

## Represa

Tram explorat fins a 55 km amb buits. Continuar de 55 a 60 km, incloent-hi Ascó, i recuperar els centres pendents des del directori comú. Prioritzar les versions i avisos del paquet JavaScript, els diccionaris de veu restants i la discrepància de la URV. Cap canvi de visibilitat, paquets, aplicació ni distribució.
