# 1 de gener de 2027 · Dansa, Projecte Intermodular i avisos històrics

[Informe anterior](2027-01-01-cor-digitalitzacio.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/d251cbf0d663bbf75c6121a5b69fde9e98b04d53). Text original sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Auditoria retroactiva

He cercat els tres textos de llicència del lot anterior dins de les entrades descomprimides dels APK, unificant espais i salts de línia i comprovant també indicis en UTF-16LE. Resultats en nombre d’entrades amb el text de referència complet. Per a Apache, el patró acaba al final de les condicions, sense l’apèndix.

| Versions comprovades | Apache-2.0.txt | BouncyCastle.txt (MIT) | LECTAV-GPL-3.0.txt |
|---|---:|---:|---:|
| 0.9.50 a 0.9.54, cadascuna | 5 | 0 | 0 |
| 0.9.55 | 6 | 0 | 0 |
| 0.9.56 i 0.9.94, cadascuna | 7 | 1 | 1 |

A les sis primeres hi ha còpies de les condicions Apache a META-INF, per exemple a androidx/annotation/annotation/LICENSE.txt. La .55 també les inclou a assets/licenses/PDFBox-LICENSE.txt. Les vuit mostres contenen referències org/bouncycastle en dos DEX cadascuna i recursos del paquet. El recompte no determina totes les versions ni cobreix traduccions, arxius niats o documentació separada.

[Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara bcpkix, bcprov i bcutil de la línia jdk15to18 1.72 sota MIT. L’[avís](../../app/src/main/assets/licenses/BouncyCastle.txt) correspon a la [llicència de l’etiqueta](https://github.com/bcgit/bc-java/blob/r1rv72/LICENSE.html). El [proveïdor](https://github.com/bcgit/bc-java/blob/r1rv72/prov/src/main/java/org/bouncycastle/jce/provider/BouncyCastleProvider.java) indica 1.72. El [generador](../../catalogue/release-assets.mjs) exigeix exactament aquestes tres coordenades dins del grup org.bouncycastle. Quatre [proves](../../catalogue/test-release-assets.mjs) rebutgen supressió, addició, canvi de versió i canvi de llicència encara que es recalculi l’empremta del registre. Això protegeix l’inventari, sense autenticar els binaris.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Distribucions .50–55](2027-01-01-cor-digitalitzacio.md) | No s’han trobat els textos complets MIT de Bouncy Castle i GPL amb aquest mètode. Cap restricció comercial nova confirmada. | Comprovar documents adjunts i variants dels avisos amb desenvolupament i el xat del projecte abans de retirar res. |
| [Gradle de l’etiqueta](https://github.com/bcgit/bc-java/blob/r1rv72/build.gradle) · [Maven](https://central.sonatype.com/artifact/org.bouncycastle/bcprov-jdk15to18/1.72) | El fitxer de construcció conté 1.70 i la consulta dels tres POM no s’ha pogut completar. | Comparar manifestos, POM i empremtes dels tres artefactes resolts per Gradle amb els publicats. |

## Tarragona, 0 km · Contrast amb assets/territories.json de la .94

**Batxillerat.** Les parelles ct-bat-mu-1 / ct-bat-50 i ct-bat-mu-2 / ct-bat-54 identifiquen Arts Escèniques I i II als [itineraris actuals](../../catalogue/approved/es-ct-itineraris-batx-1.json). Les [instruccions de dansa, p. 12](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_dansa.pdf#page=12) i l’[annex III del RD 242/2009](https://www.boe.es/eli/es/rd/2009/02/27/242/con) concorden en el curs d’origen. Per exemple, primer de Dansa Clàssica correspon a I i segon a II. Proposta de prova negativa per a una sol·licitud de II amb només primer. L’annex V tracta el sentit invers i requereix una comprovació diferent. Cap nova modalitat ni convalidació automàtica.

**FP.** La [guia de cicles, p. 6 i 12](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=6) situa el projecte únic a segon i preveu que l’equip docent valori conjuntament els RA. L’avaluació de l’estada segueix un procediment diferent. El [bloc català](../../catalogue/approved/es-ct-vies-projectes-1.json) ja identifica els projectes. Proposta per al selector i la persistència de cursos personals, conservar la clau formada per territori, itinerari i mòdul. Comprovació directa de les parelles presents al paquet.

| Itinerari | Referència ES | ES-CT | Mòdul |
|---|---|---|---|
| SMX | es-fp-smr | ct-pi-smr | 1713 |
| ASIX | es-fp-asir | ct-pi-asir | 0379 |
| DAM | es-fp-dam | ct-pi-dam | 0492 |
| DAW | es-fp-daw | ct-pi-daw | 0616 |
| Gestió administrativa | es-fp-ga | ct-pi-ga | 1713 |
| Activitats comercials | es-fp-ac | ct-pi-ac | 1713 |

Deduplicar només per 1713 fusionaria tres itineraris. No s’han traslladat hores estatals ni atribuït RA específics. Síntesis pròpies amb atribució a la Generalitat de Catalunya, Departament d’Educació i Formació Professional, simultaneïtat amb dansa (6 de juliol de 2026) i cicles d’FP (10 de juny de 2026). CC BY 4.0 a la p. 2 de cada document. La [secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) comprèn els drets de base de dades que pugui concedir el llicenciant. Sense reutilitzar annexos externs.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [ct-bat-51](2027-01-01-avisos-modalitat.md) | La concordança de dansa no resol la discrepància de música. | Confirmar la matèria d’origen. |
| [IFC](2027-01-01-convalidacions-browser.md) | 6102 i 6109 amb NC-ND. Altres annexos sense drets verificats. | Verificar hores i RA en fonts alternatives obertes. |
| [IFCT0610 i CFA](2027-01-01-androidx-canvi-via.md) | Equivalència i durada pendents. | Verificar règim transitori i resolució. |
| [URV](https://www.urv.cat/media/upload/arxius/normatives/propia/activitat_universitaria/docencia_estudi/2026_27/20260219_norm_acad_grau_master_26_27_cat.pdf) | La norma general de grau i màster no acredita la taula específica de 1723. | Contrastar RUCT, taula 2026–27 i drets. |
| [Reus, uns 12 km](https://insbaixcamp.org/convalidacionscf/) | El procediment local no valida un pla propi. | Comprovar cohort i tipus d’estada. |

## Continuació parcial de França des de 407,22 km

Distàncies municipals aproximades per Haversine amb origen 41,1189 N, 1,2445 E i radi terrestre de 6.371 km. Sense subdivisió territorial.

| Punt i font | Motiu | Pas pendent |
|---|---|---|
| [Beaucaire, 408,75 km](https://www.voldoiseau.com/commune/beaucaire-30/) · [0301208A](https://www.ac-montpellier.fr/media/17369/download#page=3) | Possible duplicat de collège FR. | Verificar oferta vigent, diferència curricular i drets. |
| [Tarascon, 409,39 km](https://www.voldoiseau.com/commune/tarascon/) · [0130164H](https://bulacad.ac-aix-marseille.fr/uploads/BA/BA1060/DACES1060-59.pdf?ts=1758867884) | Possible duplicat de lycée FR. | Verificar oferta vigent, diferència curricular i drets. |
| [Lédenon, 410,07 km](https://www.voldoiseau.com/commune/ledenon/) · [0300492X](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta vigent, diferència curricular i drets. |
| [Meynes, 410,40 km](https://www.voldoiseau.com/commune/meynes/) · [0300522E](https://www.ac-montpellier.fr/media/17369/download#page=63) | Possible duplicat de primària FR. | Verificar oferta vigent, diferència curricular i drets. |
| [Montfrin, 411,52 km](https://www.voldoiseau.com/commune/montfrin/) · [0300553N](https://www.ac-montpellier.fr/media/17369/download#page=63) | Possible duplicat de maternelle FR. | Verificar oferta vigent, diferència curricular i drets. |
| [Remoulins, 415,10 km](https://www.voldoiseau.com/commune/remoulins/) · [0300642K](https://www.ac-montpellier.fr/media/17369/download#page=25) | Possible duplicat de primària FR. | Verificar oferta vigent, diferència curricular i drets. |

## Controls i represa

[0.9.94 (112), compilació correcta](https://github.com/blas-llavero/lectav/actions/runs/53094216543). SHA-256 `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 79 recursos, RA2 als dos grups IFC, 22 alteracions rebutjades. 282 entrades ES, 73 ES-CT i 35 FR. Sense altes ni canvi funcional d’Android. Cap recompilació ni prova física. Reprendre ES-CT, POM, avisos externs, signatura diferent de la .93, STAV i buits fins a 415,10 km.
