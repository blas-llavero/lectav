# 1 de gener de 2027 · Avisos AndroidX i canvi de via a segon

[Lot anterior](2027-01-01-musica-diccionaris.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/4cca6f6ce48d667a0933a9ef78df547933fab39b). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts i els components de tercers conserven els seus drets.

## Revisió retroactiva i controls

He comparat els cinc avisos sota `META-INF/androidx/` en quinze versions conservades, 0.9.50–60 i 0.9.91–94. Els 75 fitxers coincideixen byte a byte amb `assets/licenses/Apache-2.0.txt` de la .94. SHA-256 `809fa1ed21450f59827d1e9aec720bbc4b687434fa22283c6cb5dd82a47ab9c0`. La [llicència Apache 2.0](https://www.apache.org/licenses/LICENSE-2.0) permet ús comercial i modificacions amb les condicions de redistribució de la secció 4.

| Ruta relativa | Versió a assets/licenses/Runtime.txt de la .94 |
|---|---|
| annotation/annotation/LICENSE.txt | 1.9.1 |
| collection/collection/LICENSE.txt | 1.5.0 |
| collection/collection-ktx/LICENSE.txt | 1.5.0 |
| lifecycle/lifecycle-common/LICENSE.txt | 2.9.0 |
| lifecycle/lifecycle-common-java8/LICENSE.txt | 2.9.0 |

El [control](../../catalogue/check-apk.py) exigeix aquestes rutes, correspondència única de coordenada, versió i llicència i igualtat amb el text d’Apache que ja protegeix el registre d’empremtes. Les [proves](../../catalogue/test-apk-inventory.py) retiren o alteren l’avís de collection-ktx en còpies temporals. L’abast històric es limita als avisos. Cal verificar separadament les versions dels binaris i els seus components. Cap nova restricció no comercial confirmada ni retirada. Coordinar qualsevol retirada amb desenvolupament i el xat del projecte.

## Continuïtat d’instal·lació

Les quinze versions tenen quinze empremtes diferents del primer certificat de signatura v2. Cap bloc [v3](https://source.android.com/docs/security/features/apksigning/v3) en aquesta mostra. Els manifests de [.93](https://github.com/blas-llavero/lectav/actions/runs/53082101639) i [.94](https://github.com/blas-llavero/lectav/actions/runs/53094216543) contenen el mateix identificador com.blasllavero.lectav. La verificació de signatura individual del flux debug no comprova la [compatibilitat entre versions](https://developer.android.com/studio/publish/app-signing). No donar per compatible l’actualització directa. Desenvolupament ha de contrastar el certificat amb la versió instal·lada i provar la conservació de dades abans de proposar una migració. Cap canvi de claus, paquet o canal.

## Tarragona, 0 km · Variacions ES-CT

Síntesi i proposta pròpies a partir dels documents de la Generalitat de Catalunya, Departament d’Educació i Formació Professional, amb CC BY 4.0 a la pàgina 2. La [secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) cobreix els drets de base de dades que el llicenciant pugui concedir. No s’importen taules de centres.

- [Simultaneïtat amb música, 6 de juliol de 2026, apartat 2.5.4](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_musica.pdf#page=17). L’article 36 del Decret 171/2022 s’aplica aquí a la gestió de matrícula. En entrar a l’opció professional a segon des d’una altra modalitat, conservar les comunes de primer i distingir l’autorització individual si el centre no ofereix la via. En sortir-ne, comprovar les matèries de modalitat dels dos cursos i les convalidacions concedides. Reutilitzar els identificadors de [primer i segon](../../catalogue/approved/es-ct-itineraris-batx-1.json). El canvi de via no crea un curs nou. No esborrar l’historial ni simular convalidacions.
- [FP, 10 de juny de 2026, pàgines 7–8](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=7). Una optativa de 99 hores i dues de 66 i 33 poden sumar el mateix sense ser equivalents. Tres de 33 exigeixen autorització. Per comparar propostes cal distingir codi, currículum, centre i autorització. Cap repartiment automàtic per curs ni cap RA inferit.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [SMX, ASIX, DAM i DAW](2027-01-01-reproduccio-058.md) · [Reus, uns 12 km](https://insbaixcamp.org/el-centre-ins-baix-camp/) | Les opcions generals no identifiquen els mòduls locals ni n’acrediten els drets. | Contrastar annexos per perfil, hores d’empresa i drets de cada component amb els blocs IFC i projectes existents. |
| [CFA](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=6) · [FP](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=57) · [art. 109.2](https://www.boe.es/buscar/act.php?id=BOE-A-2023-16889#a109) | Els dos documents catalans coincideixen però el còmput supera el màxim estatal fins i tot sense tutoria. | Resoldre l’abast de la Resolució EDU/1855/2024 abans d’assignar hores. |
| [IFCT0610](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) | Equivalència actual sense verificar. | Contrastar disposicions transitòries i identificadors de grau C. |
| [URV Tarragona](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) · [URV Reus](https://www.urv.cat/media/upload/arxius/orientacio/MKT/Cataleg_FEE_2627.pdf) | Drets del conjunt i de les guies sense confirmar. | Contrastar el pla oficial amb les versions docents i els permisos de cada guia. |

## Tram parcial fins a 375,47 km

Dos buits anteriors a Lunel i cinc punts posteriors. Haversine amb radi terrestre 6.371 km des de 41,1189 N i 1,2445 E fins a cada ajuntament. No són distàncies exactes als centres. Es manté la base FR.

| Punt municipal i registre acadèmic | Motiu | Pas pendent |
|---|---|---|
| [Saint-Nazaire-de-Pézan, 366,91 km](https://www.voldoiseau.com/commune/saint-nazaire-de-pezan/) · [0340717V](https://www.ac-montpellier.fr/media/20041/download#page=39) | Possible duplicat FR. | Verificar oferta, variació normativa i drets. |
| [Saint-Just, 367,65 km](https://www.voldoiseau.com/commune/saint-just-34/) · [0340706H](https://www.ac-montpellier.fr/media/20041/download#page=39) | Possible duplicat FR. | Verificar oferta, variació normativa i drets. |
| [Marsillargues, 371,76 km](https://www.voldoiseau.com/commune/marsillargues/) · [0340034C](https://www.ac-montpellier.fr/media/20041/download#page=39) | Possible duplicat FR. | Verificar oferta, variació normativa i drets. |
| [Saturargues, 373,08 km](https://www.voldoiseau.com/commune/saturargues/) · [0340739U](https://www.ac-montpellier.fr/media/20041/download#page=39) | Possible duplicat FR. | Verificar oferta, variació normativa i drets. |
| [Saint-Sériès, 373,54 km](https://www.voldoiseau.com/commune/saint-series/) · [0340730J](https://www.ac-montpellier.fr/media/20041/download#page=39) | Possible duplicat FR. | Verificar oferta, variació normativa i drets. |
| [Boisseron, 374,75 km](https://www.voldoiseau.com/commune/boisseron/) · [0340237Y](https://www.ac-montpellier.fr/media/20041/download#page=35) | Possible duplicat FR. | Verificar oferta, variació normativa i drets. |
| [Villetelle, 375,47 km](https://www.voldoiseau.com/commune/villetelle/) · [0340828R](https://www.ac-montpellier.fr/media/20041/download#page=39) | Possible duplicat FR. | Verificar oferta, variació normativa i drets. |

## Controls i represa

0.9.94 (112), compilació correcta. SHA-256 de l’APK `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 79 recursos, 22 alteracions rebutjades i RA2 contrastat als dos grups IFC. 282 entrades ES, 73 ES-CT i 35 FR. Sense prova física nova. Cap alta ni canvi funcional de l’app. Sense recompilació.

Reprendre ES-CT, convalidacions parcials, IFC, altres famílies, CFA, certificats, URV, versions històriques d’AndroidX, signatura, STAV i buits fins a 375,47 km.
