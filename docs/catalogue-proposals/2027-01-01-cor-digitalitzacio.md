# 1 de gener de 2027 · Cor, digitalització i textos de llicència

[Represa](2027-01-01-entities-ipo.md) · [Base](https://github.com/blas-llavero/lectav/tree/f74df1d24014cc6a9f96bf6020f2ad33e74f5f77). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Fonts i components de tercers exclosos d’aquesta llicència. Codi GPL-3.0-or-later.

## Revisió retroactiva

| Fitxer a app/src/main/assets/licenses | Abast i prova |
|---|---|
| [Apache-2.0.txt](../../app/src/main/assets/licenses/Apache-2.0.txt) | Per als components Apache-2.0 de [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt). Coincideix fins al final de les condicions amb [Apache](https://github.com/apache/httpd/blob/trunk/LICENSE) després de retallar espais exteriors. L’[apèndix d’aplicació](https://www.apache.org/licenses/LICENSE-2.0.txt) no hi figura. Els avisos específics es revisen separadament. |
| [BouncyCastle.txt](../../app/src/main/assets/licenses/BouncyCastle.txt) | MIT per a bcpkix, bcprov i bcutil jdk15to18 1.72 del registre. Text coincident amb [r1rv72](https://github.com/bcgit/bc-java/blob/r1rv72/LICENSE.html) sense etiquetes HTML ni espais exteriors. |
| [LECTAV-GPL-3.0.txt](../../app/src/main/assets/licenses/LECTAV-GPL-3.0.txt) | Coincideix amb [LICENSE](../../LICENSE) després de retallar espais exteriors. El text de la GPLv3 acompanya el codi GPLv3 o posterior. |

Les tres llicències són obertes. Les tres rutes dins assets/licenses coincideixen byte a byte amb main als nou APK 0.9.56–60 i 0.9.91–94 examinats. El [generador](../../catalogue/release-assets.mjs) fixa les tres empremtes a més de validar l’inventari. Les [sis proves noves](../../catalogue/test-release-assets.mjs) rebutgen cada eliminació conjunta de fitxer i empremta i cada truncament amb empremta recalculada.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Històric .50–55](2027-01-01-avisos-modalitat.md) | Les tres rutes no hi consten. Això sol no determina el compliment. | Cercar textos equivalents en altres ubicacions i contrastar les versions de les dependències de cada APK. |
| README [.50](https://github.com/blas-llavero/lectav/blob/dc598ba5fb9c3665025cc5c9491a92d9ed2cab63/README.md) · [.50](https://github.com/blas-llavero/lectav/blob/7a5672cc80df682d8e38fe397d09e597d3c2406b/README.md) · [.51](https://github.com/blas-llavero/lectav/blob/c561f4ad1bae68f28f95443079930406a743e7cf/README.md) · [.52](https://github.com/blas-llavero/lectav/blob/0808b2b84fb1d247fe83ad3369475b72f68b90df/README.md) · [.53](https://github.com/blas-llavero/lectav/blob/7bd7a58d7393db69eb28acae78e5bf2c090c2b55/README.md) · [.54](https://github.com/blas-llavero/lectav/blob/56a565159030afe74ee2678ee6f6741afb09f3e8/README.md) | En les sis revisions, incloses dues .50, no s’hi troben els cinc noms de dependències transitives del [lot anterior](2027-01-01-entities-ipo.md) ni la frase inicial de la condició BSD per a binaris. | Revisar altres documents adjunts al lliurament. Coordinar qualsevol retirada amb desenvolupament i el xat del projecte. |

## Tarragona, 0 km · Propostes sense alta

**Batxillerat de música i arts escèniques.** Conservar per separat els dos cursos de Cor i Tècnica Vocal del [bloc català](../../catalogue/approved/es-ct-itineraris-batx-1.json). Els [annexos II i IV del RD 242/2009](https://www.boe.es/eli/es/rd/2009/02/27/242/con) tenen sentits diferents. Per convalidar la matèria de segon de batxillerat es considera segon de Cor o una assignatura anàloga. En sentit invers, la mateixa matèria de batxillerat pot servir per convalidar primer de Cor o d’una assignatura anàloga. Cal guardar origen i destí per separat. Per analogia a Catalunya cal l’informe previst a les [instruccions de simultaneïtat, p. 12](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_musica.pdf#page=12). Síntesi pròpia de la Generalitat de Catalunya, Departament d’Educació i Formació Professional, 6 de juliol de 2026, CC BY 4.0 segons p. 2. La [secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) cobreix els drets de base de dades que pugui concedir el titular.

**FP.** Proposta de proves sobre els [blocs IFC existents](../../catalogue/approved/es-ct-vies-fp-ifc-2.json) a partir de l’[article 126.3–4 del RD 659/2023](https://www.boe.es/buscar/act.php?id=BOE-A-2023-16889#a126). Mantenir la regla a la base ES. No importar taules ni crear una variant territorial.

- Entre SMX i ASIX, DAM o DAW, rebutjar la convalidació directa entre graus d’anglès (0156 i 0179) i digitalització (1664 i 1665).
- Entre ASIX, DAM i DAW, comprovar el mateix grau per a anglès i també la mateixa família per a digitalització i sostenibilitat. En canviar de família, per exemple a administració, no generalitzar la regla d’anglès als altres dos mòduls.
- La coincidència de 1708 entre els dos graus no acredita per si sola una convalidació. No assignar aprovats, hores ni RA a partir d’aquest contrast.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [ct-bat-51](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_musica.pdf#page=12) · [annex II](https://www.boe.es/eli/es/rd/2009/02/27/242/con) | Persisteix la discrepància entre Instrument i Llenguatge Musical. | Aclarir el criteri aplicable. |
| [IFC](2027-01-01-convalidacions-browser.md) | NC-ND confirmada a 6102 i 6109. Drets dels altres annexos sense verificar. | Buscar alternatives obertes per perfil i RA. |
| [IFCT0610](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) · [CFA](2027-01-01-androidx-canvi-via.md) | El text inicial no resol la transició ni la durada actual. | Contrastar equivalències vigents i resolució del CFA. |
| [URV](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) · [taula 2025–26](https://www.urv.cat/media/upload/arxius/gestio_academica/correspondencies-cfgs-grau/CURS%202025%202026/CFGS%20curs%202025-26.pdf) | La referència anterior no acredita 2026–27. | Confirmar 1723, RUCT, drets del conjunt i distinció entre grau i màster. |
| [Reus, uns 12 km](https://insbaixcamp.org/convalidacionscf/) | Un tràmit local no acredita un pla diferent. | Verificar cohort i resolució. |

## França · Mostra parcial

Haversine des de Tarragona (41,1189 N, 1,2445 E), radi terrestre de 6.371 km, referència municipal aproximada. Dos buits interiors i continuació des de 402,59 km. Sense subdivisió nova.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Arles, 397,50 km](https://www.voldoiseau.com/commune/arles/) · [0132807F](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0132807F) | Possible duplicat de primària FR. | Contrastar vigència, pla i drets. |
| [Sainte-Anastasie, 402,13 km](https://www.voldoiseau.com/commune/sainte-anastasie-30/) · [0301545S](https://www.ac-montpellier.fr/media/17369/download#page=62) | Possible duplicat de primària FR. | Contrastar vigència, pla i drets. |
| [Saint-Gervasy, 404,85 km](https://www.voldoiseau.com/commune/saint-gervasy/) · [0301511E](https://www.ac-montpellier.fr/media/17369/download#page=62) | Possible duplicat de maternelle FR. | Contrastar vigència, pla i drets. |
| [Poulx, 405,30 km](https://www.voldoiseau.com/commune/poulx/) · [0300632Z](https://www.ac-montpellier.fr/media/17369/download#page=62) | Possible duplicat de primària FR. | Contrastar vigència, pla i drets. |
| [Bezouce, 406,39 km](https://www.voldoiseau.com/commune/bezouce/) · [0301472M](https://www.ac-montpellier.fr/media/17369/download#page=62) | Possible duplicat de maternelle FR. | Contrastar vigència, pla i drets. |
| [Cabrières, 407,22 km](https://www.voldoiseau.com/commune/cabrieres-30/) · [0300294G](https://www.ac-montpellier.fr/media/17369/download#page=62) | Possible duplicat de primària FR. | Contrastar vigència, pla i drets. |

## Controls i represa

[0.9.94 (112), compilació correcta](https://github.com/blas-llavero/lectav/actions/runs/53094216543). SHA-256 de la còpia comprovada `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 79 recursos, 22 alteracions rebutjades, RA2 als dos grups IFC, 282 entrades ES, 73 ES-CT i 35 FR. Sense altes ni canvi funcional a Android. Cap recompilació ni prova física. La signatura difereix de la .93.

Reprendre els pendents ES-CT i històrics, la signatura, STAV i els buits fins a 407,22 km abans de continuar cap a [Beaucaire](https://www.voldoiseau.com/commune/beaucaire-30/) a uns 408,75 km.
