# LECTAV · Batxillerat, Okio i tram de 70 a 75 km

29/12/2026 · [Lot anterior](2026-12-29-0627-eso-gandesa.md) · [Estat examinat](https://github.com/blas-llavero/lectav/tree/951cf9ed5e789af37fe221cde51ae7c32e67400b)

**Cap alta.** Aportacions originals de LECTAV sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.ca). Citeu l’informe, enllaceu la llicència i indiqueu els canvis. Les fonts conserven els seus drets. Codi GPLv3 o posterior sense canvis.

## Auditoria retroactiva i traspàs a desenvolupament

El [paquet històric es-bach-1.json](https://github.com/blas-llavero/lectav/blob/13684c0e249bdadc6cb3f9a4a242687adb2cbbc6/app/src/main/assets/packs/es-bach-1.json) conté deu identificadors combinant els sufixos ct, hs, ap, mu i gen amb els cursos 1 i 2. A [0.9.54](https://github.com/blas-llavero/lectav/actions/runs/52294483890), dins de `assets/territories.json`, cada bloc ES, ES-CE i ES-ML reprodueix els deu identificadors amb la mateixa etapa, URL i parelles de matèria i hores. El camp de títol difereix del paquet en els deu casos. Fer servir una base ES amb deu registres de referència evita triplicar-los. El sufix ct d’aquest paquet identifica *Ciencias y Tecnología*.

El [registre estatal](https://github.com/blas-llavero/lectav/blob/951cf9ed5e789af37fe221cde51ae7c32e67400b/catalogue/countries/ES/sources.json) indica verificació de la font i reserva de distribució. [es-bach, revisió 1](https://github.com/blas-llavero/lectav/blob/951cf9ed5e789af37fe221cde51ae7c32e67400b/catalogue/distribution-hold.json) continua retirat. L’[índex actual](https://github.com/blas-llavero/lectav/blob/951cf9ed5e789af37fe221cde51ae7c32e67400b/app/src/main/assets/packs/index.json) i `assets/territories.json` de [0.9.57](https://github.com/blas-llavero/lectav/actions/runs/52415474724) contenen cadascun un objecte buit. Cap retirada addicional identificada en aquesta mostra. Mantenir l’exclusió fins que es comprovin les regles d’elecció, les hores i les atribucions del paquet resultant.

## Base comuna ES · aplicable a Tarragona a 0 km

Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Síntesi pròpia no oficial del [RD 243/2022](https://www.boe.es/buscar/doc.php?id=BOE-A-2022-5521), [correcció de 14/10/2022](https://www.boe.es/buscar/doc.php?id=BOE-A-2022-16754) i [consolidació de 02/07/2026](https://www.boe.es/buscar/act.php?id=BOE-A-2022-5521), consultats el 29/12/2026. La modificació de juliol afecta l’article 23.4.

Les 89 aparicions de matèries del paquet tenen correspondència nominal als articles 9 a 13 en el curs i la via respectius, normalitzant majúscules, espais i puntuació. **Les 89 tenen hores a zero.** Tractar el zero històric com a dada absent. El recompte inclou matèries comunes repetides entre vies.

| Àmbit de l’[annex IV](https://www.boe.es/buscar/act.php?id=BOE-A-2022-5521#ai-4) | Hores mínimes de referència | Criteri |
|---|---:|---|
| 1r · Educación Física i Filosofía | 35 + 70 | Una vegada cadascuna |
| 2n · Historia de España i Historia de la Filosofía | 70 + 70 | Una vegada cadascuna |
| Etapa · Lengua Castellana y Literatura i Lengua Extranjera | 210 + 210 | Conservar el total de cada llengua sense inventar el repartiment anual |
| Modalitat | 6 × 87,5 = 525 | Tres seleccions diferents per curs. Preservar la mitja hora |
| Total de control | 1.190 | Sense optatives ni l’assignació addicional de Religió |

Per a qui cursa Religió, mínim de 70 h en el conjunt de l’etapa. El marge del 10 % per llengua cooficial, amb un màxim del 30 % de detracció per matèria, no determina una graella catalana. Cap nova subdivisió.

- **General, article 12.** El paquet només enumera dues matèries per curs. A primer es cursa *Matemáticas Generales* i a segon *Ciencias Generales*. En cada curs cal triar dues matèries de modalitat de l’oferta del centre. L’obligació d’oferir l’altra matèria específica no obliga l’alumne a escollir-la.
- **Arts i humanitats, articles 10 i 13.** Quan la parella inicial també apareix al conjunt d’elecció, cal impedir repetir la mateixa matèria i mantenir disponible l’altra quan pertoqui.
- **Continuïtat, article 21.2 i [annex V](https://www.boe.es/buscar/act.php?id=BOE-A-2022-5521#av).** Per a *Matemáticas Aplicadas a las Ciencias Sociales II* hi ha dues vies prèvies admeses. Conservar l’excepció de matrícula per criteri docent dins de la mateixa modalitat.

[AEBOE, condicions generals III](https://www.boe.es/informacion/aviso_legal/index.php). Per als documents coberts es permeten redistribució, ús comercial, extracció, reordenació i adaptació. Respectar sentit, origen, enllaç, dates d’actualització i metadades disponibles. Aquesta verificació afecta la disposició i els fets normatius citats. No s’estén a bases externes, presentació gràfica ni aportacions de tercers.

## Dependències de main

[Runtime.txt](https://github.com/blas-llavero/lectav/blob/951cf9ed5e789af37fe221cde51ae7c32e67400b/app/src/main/assets/licenses/Runtime.txt) declara Apache-2.0 per a [okio 3.4.0](https://central.sonatype.com/artifact/com.squareup.okio/okio/3.4.0) i [okio-jvm 3.4.0](https://central.sonatype.com/artifact/com.squareup.okio/okio-jvm/3.4.0). Els dos POM publicats declaren aquesta mateixa llicència i el primer referencia el segon. Evitar comptar les dues coordenades com a prova de dos binaris. [Text local](https://github.com/blas-llavero/lectav/blob/951cf9ed5e789af37fe221cde51ae7c32e67400b/app/src/main/assets/licenses/Apache-2.0.txt) · [condicions de redistribució, secció 4](https://www.apache.org/licenses/LICENSE-2.0). Cap llicència no oberta confirmada en aquestes declaracions.

- [Okio](https://github.com/square/okio) · Els POM no identifiquen la revisió exacta ni proven els avisos del binari. Contrastar la revisió amb els artefactes resolts i comprovar LICENSE i NOTICE aplicables al paquet final.

## Tram geogràfic

Estimacions municipals per Haversine des de 41,1189 N, 1,2445 E amb radi terrestre de 6.371 km.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Sant Boi de Llobregat · 71,3 km](https://www.santboi.cat/formacio-professional) | [Ús personal no comercial i modificació prohibida](https://santboi.cat/avislegal). | Cercar una font oficial independent amb llicència compatible per a l’oferta i la base. |
| [Cornellà de Llobregat · 73,9 km](https://www.cornella.cat/ca/viure-a-cornella/cornella-humana/educacio/cicles-formatius) · [castellà](https://www.cornella.cat/es/vivir-en-cornella/cornella-humana/educacion/formacion-profesional) | Possible duplicat lingüístic i [drets de reutilització sense acreditar](https://www.cornella.cat/ca/legal). | Verificar llicència, centre, codi i curs abans de vincular les versions. |
| [El Prat de Llobregat · 74,7 km](https://www.elprat.cat/educacio/estudiar-al-prat/formacio-professional?page=1) | [Condició de no alterar el contingut](https://www.elprat.cat/avis-legal-i-politica-de-privacitat). | Verificar si el conjunt específic permet adaptació, ús comercial i extracció de la base. |

## Represa

Tram explorat fins a 75 km amb buits. Continuar de 75 a 80 km amb l’Hospitalet de Llobregat i altres nuclis per proximitat. Prioritzar els certificats històrics d’ES a partir d’IFCD0110, verificar substitucions i vigència, i reprendre les comprovacions de la URV a Tarragona, Reus i Tortosa. Només s’ha modificat documentació.
