# LECTAV 0.9.58 · Cicles estatals, revisió de certificats i tram de 75 a 80 km

29/12/2026 · [Lot anterior](2026-12-29-0725-batxillerat-okio-sant-boi.md) · [Estat de partida](https://github.com/blas-llavero/lectav/tree/5fc77111654cfb9768569c6090878dfe15c1b2e3) · [Integració](https://github.com/blas-llavero/lectav/commit/85daecd48e1dfd7a274e77d5d3e528a421bd66a3)

[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.ca) només per a les aportacions originals d’aquest informe. Citeu LECTAV, l’informe, la llicència i els canvis. Les fonts conserven els seus drets. El codi continua sota GPLv3 o posterior.

## Base comuna ES · Tarragona i Reus

A 0 km per aplicació de la norma estatal. [Paquet es-ciclos-base, versió 1](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/catalogue/approved/es-ciclos-base-1.json) · [empremta SHA-256](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/catalogue/release-pins.json). Una única base en castellà per a ES. La referència estatal no fixa l’horari definitiu dels centres catalans. Cap subdivisió ni canvi d’idioma de la interfície.

Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Síntesi pròpia no oficial. Els codis locals, agrupacions, trams d’edat i indicacions de voluntarietat són adaptacions de LECTAV. Cada cicle té un identificador únic i les àrees compartides mantenen el mateix identificador dins de l’etapa.

| Itinerari | Identificadors locals | Entrades seleccionables | Període i hores |
|---|---|---|---|
| Educación Infantil | es-ei-ciclo-1, es-ei-ciclo-2 | 3 i 4 | Fins als 3 anys i de 3 a 6 anys. El primer cicle té referents orientatius. Sense hores prescrites per àrea. |
| Educación Primaria | es-ep-ciclo-1, es-ep-ciclo-2, es-ep-ciclo-3 | 7, 7 i 8 | Dos cursos per cicle. Sumes de l’annex de 1.030, 1.035 i 1.085 h respectivament, inclosa la franja opcional. |

Les 29 entrades inclouen repeticions entre cicles. Religió figura com a opcional a partir del segon cicle d’infantil. No s’hi incorporen continguts confessionals. A infantil el zero tècnic indica durada sense determinar. A primària els valors són per cicle, sense repartir-los a parts iguals entre cursos.

- [RD 95/2022, publicat el 02/02/2022](https://www.boe.es/buscar/doc.php?id=BOE-A-2022-1654) · [contrast de vigència](https://www.boe.es/buscar/act.php?id=BOE-A-2022-1654). Articles 3, 8, 9 i 11 i disposició addicional primera. [Antecedents](2026-12-29-0032-infantil-unicode-asco.md).
- [RD 157/2022, publicat el 02/03/2022](https://www.boe.es/buscar/doc.php?id=BOE-A-2022-3296) · [contrast de vigència](https://www.boe.es/buscar/act.php?id=BOE-A-2022-3296). Article 3, annex IV i disposició addicional primera. [Antecedents](2026-12-29-0123-primaria-057-castelldefels.md).

Consulta del 29/12/2026. Els textos consolidats tenen caràcter merament informatiu. S’han revisat els originals publicats per a aquesta extracció concreta. [Condicions AEBOE III](https://www.boe.es/informacion/aviso_legal/index.php), [TRLPI art. 13](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a13) i [Llei 37/2007 art. 4.4](https://www.boe.es/buscar/act.php?id=BOE-A-2007-19814#a4). Redistribució, adaptació, reordenació, extracció i ús comercial permesos per als documents coberts. Es conserven font, dates, abast, sentit, atribució i avisos. Sense aval oficial. S’exclouen la presentació, marques, bases alienes i elements de tercers. Es mantenen les retencions del [registre anterior](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/catalogue/countries/ES/sources.json) i dels [57 paquets](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/catalogue/distribution-hold.json).

## Control de distribució

El [generador](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/catalogue/release-assets.mjs) només exporta els cursos del [registre aprovat](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/catalogue/approved.mjs). L’empremta cobreix conjuntament dades, versió, fonts i condicions. L’índex històric es manté buit. El [control de l’APK](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/catalogue/check-apk.py) compara el catàleg i els avisos amb una nova lectura dels fitxers aprovats. Els cursos personals continuen per separat.

Proves locals amb registre ES mínim. S’han rebutjat una empremta incorrecta i sis variants amb empremta recalculada però amb aprovació absent, retenció, prohibició comercial, curs repetit, àrea duplicada o evidència buida. [Prova Android sobre dades generades](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/app/src/test/java/com/blasllavero/lectav/StageCatalogueTest.kt) amb els cinc identificadors, recompte, hores, fonts i selecció de Matemàtiques de segon cicle. No s’ha fet una prova tàctil en dispositiu.

[GitHub Actions 52472914324](https://github.com/blas-llavero/lectav/actions/runs/52472914324) · [artefacte ZIP amb un únic APK](https://github.com/blas-llavero/lectav/actions/runs/52472914324/artifacts/18124461629). Proves JVM, compilació, signatura de depuració i control de 79 recursos correctes. 92 artefactes de dependències contrastats per variant amb la llista admesa. Verificació independent del binari descarregat de 36.895.003 bytes. Catàleg i avisos coincidents, cinc cicles incorporats, cap carpeta de paquets històrics i cap identificador IFCD0110 als DEX. SHA-256 de l’APK `5a88c8c131d4ca4124fe990fa038fcd3852f98c09cd7765843d9eca3cbba08d2`.

## Auditoria retroactiva i traspàs

- [Runtime.txt](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/app/src/main/assets/licenses/Runtime.txt) · bcprov, bcpkix i bcutil jdk15to18 1.72. El [text MIT distribuït](https://github.com/blas-llavero/lectav/blob/85daecd48e1dfd7a274e77d5d3e528a421bd66a3/app/src/main/assets/licenses/BouncyCastle.txt) coincideix amb la [llicència de la revisió r1rv72](https://github.com/bcgit/bc-java/blob/r1rv72/LICENSE.html) després de treure etiquetes HTML i espais. Cal preservar l’avís de drets i el permís. Cap llicència tancada confirmada en aquesta mostra.
- [Paquet històric es-cert-ifc-1](https://github.com/blas-llavero/lectav/blob/13684c0e249bdadc6cb3f9a4a242687adb2cbbc6/app/src/main/assets/packs/es-cert-ifc-1.json) · [APK 0.9.54](https://github.com/blas-llavero/lectav/actions/runs/52294483890). Els onze identificadors i llistes de mòduls es repetien a ES, ES-CE i ES-ML amb pràctiques separades. Mantenir la retirada i verificar per certificat la substitució, els mòduls i la distribució dual segons les [transitòries primera i sisena del RD 659/2023](https://www.boe.es/buscar/act.php?id=BOE-A-2023-16889).
- [IFCD0110](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) · [TodoFP](https://www.todofp.es/buscadorgradosfp/ficha?grado=C&id=776). El pla antic no justifica la distribució vigent. Comprovar-ne l’oferta actual, la redistribució oficial de les hores i la font de cada component abans de reconsiderar-lo.

## Fonts pendents per proximitat

Estimacions municipals per Haversine amb radi terrestre de 6.371 km des de 41,1189 N, 1,2445 E.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [URV Tarragona · 0 km](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) · [castellà](https://catalegestudis.urv.cat/es/grau/grado-en-ingenieria-informatica/) | Possible duplicat lingüístic. La [publicació de 2013](https://www.boe.es/diario_boe/txt.php?id=BOE-A-2013-8368) sola no acredita el pla actual. | Contrastar RUCT, modificacions, seus, períodes i drets abans de vincular les dues versions. |
| [Esplugues · 76,2 km](https://www.esplugues.cat/curs-2026-2027/curs-2026-2027-infantil-primaria-secundaria-batxillerat-i-cicles-formatius/) | [Abast de l’avís sense verificar](https://www.esplugues.cat/es/aviso-legal). | Verificar llicència del conjunt i codis vigents amb el registre educatiu. |
| [L’Hospitalet · 76,4 km](https://www.ub.edu/guiaacademica/?codEnsenyament=TG1050&curs=2026&idioma=CAT) · [campus](https://web.ub.edu/es/web/facultat-infermeria/campus) | Possible solapament de plans entre seus i drets de la guia sense acreditar. | Comparar identificador oficial, pla, assignatures i permís de reutilització de la base. |

## Represa

Tram explorat fins a 80 km amb buits. Continuar de 80 a 85 km incloent Barcelona per proximitat. Reprendre IFCT0210, verificar l’oferta dual d’IFCD0110 i contrastar els plans universitaris de Tarragona, Reus i Tortosa. Mantenir separades les alternatives i les hores d’etapa d’ESO i batxillerat abans de qualsevol alta.
