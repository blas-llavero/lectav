# LECTAV · Cobertura curricular

## 2026-12-26 · Lot inicial

El selector té 249 territoris de primer nivell. La cobertura curricular és parcial.
La base anterior inclou dades estatals d’Espanya i França i fonts SOC, FP i escolars de Catalunya.
Els paquets nous aporten 53 entrades de cursos o itineraris i 502 relacions amb matèries. Les opcions no representen inscripcions obligatòries.

| Àmbit | Paquet | Cobertura i pendents |
|---|---|---|
| ES | es-bach | 10 combinacions de curs i via. RD 243/2022, articles 9–13. Falten horaris, llengües cooficials i opcions locals. |
| ES-MD | madrid-primaria | 6 cursos de centres públics. Tecnologia i segona llengua depenen del centre. |
| ES-CT | cat-universitats | Grau en Enginyeria Informàtica URV, quart parcial. Màster en Ciència de Dades UOC a temps complet, sense complements. No convertir ECTS en hores de classe. |
| GB-ENG | england-school | Years 1–11, currículum nacional, falten opcions de KS4. No extrapolar a tot el Regne Unit. |
| AU | australia-f10 | 11 nivells amb les vuit àrees del marc nacional. Cal concretar cada estat i oferta local. |
| BR | br-fundamental | 9 cursos del marc BNCC. Falten currículums estatals. |

Cada fila del fitxer de dades incorpora l’enllaç oficial concret. No s’han deduït dates ni hores a partir de la durada genèrica del curs.

## Continuació

Següent lot recomanat ES-VC i Itàlia, després ES-GA i Alemanya. Alternar subdivisions i països nous, revisar també FP, certificats, altres especialitats i universitats. Registrar els pendents i els territoris coberts a cada lot. Verificar sempre el catàleg geogràfic i les fonts de l’administració o universitat. No comptar una regió com a completa per herència del marc nacional.

Afegir a app/src/main/assets/packs/index.json un identificador estable associat a [codi territorial, versió entera positiva] i el fitxer id-versió.json al mateix directori en un únic commit. Per ampliar l’oferta crear paquets nous amb cursos nous. Per corregir un paquet existent publicar una versió superior completa sense eliminar l’anterior. L’app conserva la versió activa fins al canvi de curs local i comprova si hi ha paquets nous en obrir-se i cada hora en primer pla amb connexió a partir de 0.9.48.

Fer servir scope, stages i courses com als exemples. Cada curs conté [etapa, id estable, nom, URL oficial HTTPS, matèries]. Cada matèria conté [nom, hores lectives o 0 si desconegudes, temporització opcional, id opcional]. Conservar els identificadors. Les etapes admeses són infantil, primaria, eso, batx, cfgm, cfgs, cert, grau i master. Adaptar el nom visible al sistema educatiu local. Revisar la integració amb les fonts específiques de Catalunya. Validar amb CataloguePacksTest i la resta de proves Android abans de donar el lot per verificat.

## 2026-12-26 · Lot 2

33 entrades i 349 assignacions de matèries o mòduls. La detecció horària de paquets nous no substitueix les versions vigents fins a final de curs.

- ES-AN, andalucia-escuela. Sis cursos de primària i quatre d’ESO amb opcions. BOJA 104 de 2023, disposicions 39 i 36. Pendent de completar horaris i batxillerat autonòmic.
- PT, pt-escola. Nou cursos d’ensino básico i tres de secundari amb catàleg per any. DGE, Aprendizagens Essenciais. Pendent de separar modalitats de secundari i contrastar els currículums de Madeira i les Açores.
- ES, es-cert-ifc. Onze plans de referència del RD 1531/2011 amb 45 mòduls i hores contrastades dins de cada annex. No pressuposen convocatòries actives. IFCT0610 pendent de contrast amb la fitxa oficial actualitzada perquè les durades dels mòduls publicades sumen 650 hores i el total declarat és 680.
