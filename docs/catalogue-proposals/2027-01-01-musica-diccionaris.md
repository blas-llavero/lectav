# 1 de gener de 2027 · Música professional i inventari dels diccionaris

[Lot anterior](2027-01-01-reproduccio-058.md) · [Base](https://github.com/blas-llavero/lectav/tree/b696048f81219bc6a2216249bdbf01c85d9e185a). Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts conserven els seus drets.

## Auditoria retroactiva

[Compilació de LECTAV](../../app/speech/build.sh) i [regles d’eSpeak NG 1.52.0](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/cmake/data.cmake). He comparat els noms de la llista de compilació amb els fitxers espeak-ng-data/*_dict dins d’assets/lectav-voices.zip i les empremtes SHA-256 dels fitxers descomprimits. Mostra d’onze versions.

| Còpies | Resultat |
|---|---|
| 0.9.54 | 114 noms coincidents. Avís GPL present, avís UCD separat absent. |
| 0.9.55–60 i 0.9.91–93 | Mateixos 113 diccionaris entre aquestes nou versions. Respecte de .54 falta yue i canvia cmn. |
| 0.9.94 | 113 noms. Canvien només th i chr respecte de .93, amb les mateixes mides. [Contrast dels blocs](2027-01-01-diccionaris.md). |

- assets/lectav-espeak-license.txt coincideix a les onze versions amb [COPYING](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/COPYING), GPLv3 del motor. SHA-256 `8ceb4b9ee5adedde47b31e975c1d90c73ad27b6b165a1dcd80c7c545eb65b903`.
- assets/lectav-ucd-license.txt coincideix a les deu versions posteriors a .54 amb [COPYING.UCD](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/src/ucd-tools/COPYING.UCD), permís Unicode per a les dades que cobreix. SHA-256 `be029c50df83105a810e391778b6edcb522d6cb4b4e142332aca54437a499bf7`.
- La compilació actual desactiva EXTRA_cmn i EXTRA_yue i elimina yue_dict. SHA-256 de cmn_dict en les deu còpies posteriors a .54 `704dc0596f1e6e949971df00b393c1cab37304243b4e98935c4c9a09be22a043`. Les [proves noves](../../catalogue/test-apk-inventory.py) exigeixen rebutjar l’absència de l’avís GPL i una alteració sintètica de cmn_dict.

Cap nova llicència no comercial confirmada en aquesta mostra. Cap retirada. Cal coordinar qualsevol retirada amb desenvolupament i el xat del projecte.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Llistes històriques](2027-01-01-ofl-053-055.md) | Els noms i els avisos no proven els drets de cada entrada de tercers. | Mantenir les exclusions i contrastar procedència i llicències per fitxer font. |

## Tarragona, 0 km · Proposta de selecció per curs

[RD 243/2022, art. 23.3](https://www.boe.es/buscar/act.php?id=BOE-A-2022-5521#a2-5) i [Generalitat de Catalunya, Departament d’Educació i Formació Professional, simultaneïtat amb música, apartat 2.5, pàg. 13–17](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_musica.pdf#page=13). Síntesi pròpia de les instruccions de 6 de juliol de 2026, CC BY 4.0 a la pàgina 2. La [secció 4](https://creativecommons.org/licenses/by/4.0/legalcode.ca) cobreix els drets de base de dades que pugui concedir el llicenciant. Sense importar guies ni repertoris de conservatoris.

La possibilitat d’obtenir el títol d’arts amb música professional i les comunes ja és estatal. L’aplicació catalana de l’article 36 del Decret 171/2022 preveu la sol·licitud durant cinquè o sisè professional i l’autorització individual si el centre no ofereix la via. No hi ha correspondència automàtica de cinquè amb primer ni de sisè amb segon.

Proposta per al [selector existent](../../catalogue/approved/es-ct-itineraris-batx-1.json) quan s’acrediti l’opció. Reutilitzar ct-bat-1 a ct-bat-5 de ct-bat-mu-1 i ct-bat-12 a ct-bat-16 de ct-bat-mu-2. Separar la tutoria de les matèries de titulació. En aquest supòsit ct-bat-17 no compta com a comuna. No substituir la via ordinària ni duplicar els dos cursos. Cap alta.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Canvis de via](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Simultaneitat_musica.pdf#page=17) | Canviar a segon pot afectar les obligacions de primer. | Validar els dos sentits del canvi i distingir-los de convalidacions parcials abans d’activar el filtre. |
| [Vidal i Barraquer](https://www.vidalibarraquer.cat/informatica-i-comunicacions/) · [annexos SMX, ASIX, DAM i DAW](2027-01-01-reproduccio-058.md) | L’oferta de centre no acredita hores normatives ni permisos dels annexos. | Verificar versió, RA i hores centre/empresa per codi i perfil. |
| [IFCT0610](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) | Risc de duplicar un certificat en transició. | Comprovar derogacions i equivalències amb graus C. |
| [URV Tarragona](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | Drets del pla i de les guies sense acreditar. | Vincular la versió vigent amb 2501674 i comprovar drets per component. |
| [Baix Camp, Reus, uns 12 km](https://insbaixcamp.org/curs-actual/) · [URV Reus](https://www.urv.cat/media/upload/arxius/orientacio/MKT/Cataleg_FEE_2627.pdf) | La documentació de curs i d’orientació no acredita la reutilització del pla. | Verificar codis, campus, períodes i drets abans de comparar plans. |

## Continuació parcial des de 358,76 km

Haversine des de 41,1189 N i 1,2445 E fins a cada ajuntament, radi terrestre de 6.371 km. Distàncies orientatives. Cap regió afegida.

| Municipi i referència acadèmica | Motiu | Pas pendent |
|---|---|---|
| [Vendargues, 360,14 km](https://www.voldoiseau.com/commune/vendargues/) · [0341404S](https://www.ac-montpellier.fr/media/20041/download#page=52) | Possible duplicat FR. | Contrastar oferta actual, diferències curriculars i drets. |
| [Baillargues, 362,70 km](https://www.voldoiseau.com/commune/baillargues/) · [0341577E](https://www.ac-montpellier.fr/media/20041/download#page=39) | Possible duplicat FR. | Contrastar oferta actual, diferències curriculars i drets. |
| [Castries, 362,73 km](https://www.voldoiseau.com/commune/castries/) · [0341172P](https://www.ac-montpellier.fr/media/20041/download#page=74) | Possible duplicat FR. | Contrastar oferta actual, diferències curriculars i drets. |
| [Mudaison, 363,17 km](https://www.voldoiseau.com/commune/mudaison/) · [0341489J](https://www.ac-montpellier.fr/media/20041/download#page=39) | Possible duplicat FR. | Contrastar oferta actual, diferències curriculars i drets. |
| [Lansargues, 364,97 km](https://www.voldoiseau.com/commune/lansargues/) · [0340383G](https://www.ac-montpellier.fr/media/20041/download#page=38) | Possible duplicat FR. | Contrastar oferta actual, diferències curriculars i drets. |
| [Lunel-Viel, 368,32 km](https://www.voldoiseau.com/commune/lunel-viel/) · [0341299C](https://www.ac-montpellier.fr/media/20041/download#page=72) | Possible duplicat FR. | Contrastar oferta actual, diferències curriculars i drets. |
| [Lunel, 370,41 km](https://www.voldoiseau.com/commune/lunel/) · [0340030Y](https://www.ac-montpellier.fr/media/20041/download#page=39) | Possible duplicat FR. | Contrastar oferta actual, diferències curriculars i drets. |

## Distribució i represa

Les còpies de [.93](https://github.com/blas-llavero/lectav/actions/runs/53082101639) i [.94](https://github.com/blas-llavero/lectav/actions/runs/53094216543) coincideixen byte a byte amb els APK dels respectius ZIP. Els certificats extrets del bloc v2 són diferents. [Compatibilitat d’actualització Android](https://developer.android.com/studio/publish/app-signing). Cal comprovar amb desenvolupament la continuïtat de la signatura i provar l’actualització conservant dades. Sense prova física ni canvi de claus.

0.9.94 (112), compilació correcta. Han passat check-data-rights.mjs, release-assets.mjs, test-release-assets.mjs, check-apk.py i test-apk-inventory.py. 20 casos rebutjats, 79 recursos comprovats, 282 entrades ES, 73 ES-CT i 35 FR. S’ha comprovat RA2 als dos grups IFC. Sense canvis funcionals ni nova compilació.

Reprendre la transició de modalitat, IFC i altres famílies, CFA, certificats, URV, dependències transitives, STAV i buits fins a 370,41 km.
