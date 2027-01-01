# 1 de gener de 2027 · Estades, optatives i recursos de Bouncy Castle

[Represa](2027-01-01-dansa-projectes-bc.md) · [Base](https://github.com/blas-llavero/lectav/tree/7dac4a011a3d6fc359bf1267d428e458b02d4d03). Text original sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Fonts i components de tercers exclosos d’aquesta llicència. Codi GPL-3.0-or-later.

## Auditoria retroactiva

Els set recursos de l’APK 0.9.94 sota org/bouncycastle/ coincideixen amb els objectes Git de l’etiqueta r1rv72. Comparació dels identificadors Git sobre els bytes descomprimits, sense recodificar els missatges. Els quinze APK examinats (0.9.50–60 i 0.9.91–94) tenen les mateixes set rutes i empremtes individuals SHA-256. No s’ha executat cap codi històric.

| Ruta relativa | Prova i abast |
|---|---|
| pqc/crypto/picnic/lowmc.properties | [Recurs core](https://github.com/bcgit/bc-java/tree/r1rv72/core/src/main/resources/org/bouncycastle/pqc/crypto/picnic) |
| pqc/crypto/sike/p434.properties, p503.properties, p610.properties i p751.properties | [Quatre recursos core](https://github.com/bcgit/bc-java/tree/r1rv72/core/src/main/resources/org/bouncycastle/pqc/crypto/sike) |
| x509/CertPathReviewerMessages.properties i CertPathReviewerMessages_de.properties | [Dos recursos prov](https://github.com/bcgit/bc-java/tree/r1rv72/prov/src/main/resources/org/bouncycastle/x509) |

[Llicència MIT del projecte](https://github.com/bcgit/bc-java/blob/r1rv72/LICENSE.html) · [Avís de main](../../app/src/main/assets/licenses/BouncyCastle.txt) · [Registre](../../app/src/main/assets/licenses/Runtime.txt). La coincidència prova continuïtat d’aquests recursos. No certifica els JAR sencers ni resol la distribució dels avisos antics.

El [control d’APK](../../catalogue/check-apk.py) ara exigeix set rutes úniques i l’empremta conjunta `635fee383d3ff0dbaf300b05eb3cfa49d19b173c6743369ac084863aeb63215a`. Per ordre de ruta, es calcula SHA-256 sobre les línies UTF-8 amb ruta, espai, SHA-256 hexadecimal del contingut descomprimit i salt LF. Les [proves](../../catalogue/test-apk-inventory.py) rebutgen supressió, modificació i addició en aquest directori fora d’assets.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Històric .50–55 i POM](2027-01-01-dansa-projectes-bc.md) | Avisos externs i procedència exacta dels artefactes pendents. Cap nova restricció no comercial confirmada. | Contrastar els tres JAR i POM amb la memòria cau de Gradle i coordinar amb desenvolupament i el xat abans de qualsevol retirada. |

## Tarragona, 0 km · ES-CT

**Batxillerat.** Les [instruccions de batxillerat de 6 de juliol de 2026, p. 11–12](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=11) i les [optatives aprovades](../../catalogue/approved/es-ct-optatives-2.json) ja distingeixen les dues entrades. Per a ct-bat-opt-1e-1 el centre pot organitzar l’estada anualment o trimestralment. Per a ct-bat-opt-2e-1 mantenir l’horari per confirmar. Evitar traslladar-hi el calendari de primer o crear una còpia per modalitat.

**FP.** Proposta de validació aplicable a SMX, ASIX, DAM i DAW i a les altres famílies del mateix règim. Segons les [instruccions de 10 de juny de 2026, p. 7–8 i 13](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=7), distingir dues decisions.

- El centre pot concretar l’optativitat en un mòdul de 66 o 99 hores o en dos de 66 i 33. La distribució en tres de 33 exigeix autorització. La suma de les hores no acredita aquesta autorització ni les assigna a cap perfil.
- Per al pla iniciat el curs 2024–25, l’exempció total de l’estada es registra en els mòduls afectats sense canviar-ne la nota final. Una reducció parcial del 25 % o 50 % es refereix a la durada total de pràctiques del cicle. No reduir les hores de cada mòdul ni modificar les del catàleg per una situació individual.

Síntesi pròpia dels dos documents de la Generalitat de Catalunya, Departament d’Educació i Formació Professional. CC BY 4.0 expressa a la pàgina 2 de cadascun. La [secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) comprèn els drets de base de dades que pugui concedir el llicenciant. Sense emprar la intranet, programes de centre ni recursos externs.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [ct-bat-51](2027-01-01-avisos-modalitat.md) | Discrepància entre música i Instrument. | Aclarir equivalència amb l’autoritat competent. |
| [Annexos IFC](2027-01-01-convalidacions-browser.md) | 6102 i 6109 amb NC-ND. Altres drets no verificats. | Verificar fonts obertes per mòdul, hores i RA. |
| [IFCT0610](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) · [CFA](2027-01-01-androidx-canvi-via.md) | Transició i durada pendents. | Confirmar correspondència vigent i resolució. |
| [URV, 1723](https://www.urv.cat/media/upload/arxius/CAE/orient%20professional/Correspond%C3%A8ncia_CFGS_1723_Enginyeria_Inform%C3%A0tica_web.pdf) | La referència no acredita la vigència 2026–27 ni la reutilització. | Verificar pla, RUCT i drets per component. |
| [Reus, uns 12 km](https://insbaixcamp.org/convalidacionscf/) | Un tràmit no acredita l’optativa concreta. | Confirmar l’oferta de centre, autorització quan calgui i llicència. |
| [STAV](https://chlorofil.fr/diplomes/secondaire/bac-techno) | Falta acreditar drets del referencial i annexos. | Verificar edició i règim per cohort. |

## Gard · Tres buits interiors i continuació des de 415,10 km

Distàncies municipals aproximades per Haversine des de Tarragona (41,1189 N, 1,2445 E), radi terrestre de 6.371 km. Mostra parcial sense nova regió.

| Punt i font | Motiu | Pas pendent |
|---|---|---|
| [Sernhac, 411,99 km](https://www.voldoiseau.com/commune/sernhac/) · [0301443F](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de maternelle FR. | Verificar oferta, variació curricular i drets. |
| [Saint-Bonnet-du-Gard, 413,09 km](https://www.voldoiseau.com/commune/saint-bonnet-du-gard/) · [0300687J](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Théziers, 414,81 km](https://www.voldoiseau.com/commune/theziers/) · [0301636R](https://www.ac-montpellier.fr/media/17369/download#page=32) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Vers-Pont-du-Gard, 415,25 km](https://www.voldoiseau.com/commune/vers-pont-du-gard/) · [0300900R](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Fournès, 415,94 km](https://www.voldoiseau.com/commune/fournes/) · [0300371R](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Castillon-du-Gard, 417,13 km](https://www.voldoiseau.com/commune/castillon-du-gard/) · [0300317G](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Aramon, 417,31 km](https://www.voldoiseau.com/commune/aramon/) · [0301304E](https://www.ac-montpellier.fr/media/17369/download#page=30) | Possible duplicat de maternelle FR. | Verificar oferta, variació curricular i drets. |
| [Domazan, 418,94 km](https://www.voldoiseau.com/commune/domazan/) · [0300358B](https://www.ac-montpellier.fr/media/17369/download#page=31) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Estézargues, 419,16 km](https://www.voldoiseau.com/commune/estezargues/) · [0301372D](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |
| [Rochefort-du-Gard, 424,83 km](https://www.voldoiseau.com/commune/rochefort-du-gard/) · [0301586L](https://www.ac-montpellier.fr/media/17369/download#page=26) | Possible duplicat de primària FR. | Verificar oferta, variació curricular i drets. |

## Controls i represa

[0.9.94 (112), compilació correcta](https://github.com/blas-llavero/lectav/actions/runs/53094216543). SHA-256 `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 79 recursos revisats, RA2 als dos grups IFC i 25 casos invàlids rebutjats. 282 entrades ES, 73 ES-CT i 35 FR. Sense altes ni canvi funcional d’Android. Cap recompilació ni prova física. Reprendre ES-CT, POM, avisos històrics, signatura diferent de la .93, STAV i buits fins a 424,83 km.
