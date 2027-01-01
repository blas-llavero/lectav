# 1 de gener de 2027 · Diccionaris, recursos històrics i revisió curricular

[Informe anterior](2027-01-01-ra2-094.md) · [Base](https://github.com/blas-llavero/lectav/tree/a543127d6a93285b8c5589cbd4d101d480e1f071). Text original sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Codi GPL-3.0-or-later. Les fonts i els components mantenen els seus drets.

## Auditoria de l’APK

La comparació de les versions .50, .51, .52, .93 i .94 amplia la dels avisos. Els cinc APK coincideixen en els 66 fitxers d’assets/math/ i els dos d’assets/geo/. Prefixos SHA-256 respectius `84c87d6ee97f3baf` i `8218143cf3616c99`, calculats per directori amb el mètode inventory de [check-apk.py](../../catalogue/check-apk.py). Els avisos MIT de KaTeX, markdown-it i country-region-data consten al [lot anterior](2027-01-01-ra2-094.md). Això permet reutilitzar la comparació binària. Els drets de cada font tipogràfica i dependència s’han de contrastar separadament amb els avisos de cada versió.

[app/speech/build.sh](../../app/speech/build.sh) fixa eSpeak NG 1.52.0. [compiledict.c](https://github.com/espeak-ng/espeak-ng/blob/4870adfa25b1a32b4361592f1be8a40337c58d6c/src/libespeak-ng/compiledict.c#L1186-L1195), GPL-3.0-or-later segons capçalera. En cas d’empat de noms el comparador utilitza adreces de memòria. És una hipòtesi per a la variabilitat de l’ordre, pendent de reproducció en compilacions independents. La llicència del compilador no resol per si sola la procedència de les dades.

Dins assets/lectav-voices.zip, de .93 a .94 es reprodueix exactament la diferència amb dues rotacions cap a l’esquerra. Posicions en bytes des de zero, extrem final exclòs.

| Fitxer dins espeak-ng-data | Interval | Desplaçament | SHA-256 inicial i final, prefixos |
|---|---|---:|---|
| th_dict | [1457, 2207) | 17 | 8b217bf8 → 7df6b06b |
| chr_dict | [1225, 1292) | 32 | 355ab1db → 67458195 |

El verificador registra l’empremta del conjunt i dels dos fitxers. [Dues proves noves](../../catalogue/test-apk-inventory.py) generen combinacions mixtes en còpies temporals i exigeixen que es rebutgin. Les dues empremtes globals admeses es mantenen intactes. No s’ha demostrat equivalència de pronunciació ni s’ha recuperat el primer APK fallit. Reprendre amb dues compilacions netes del generador de dades i contrastar els empats abans de proposar cap canvi a desenvolupament. Cap retirada en aquest lot.

## Tarragona i Reus

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Nocturn, 0 km, p. 19](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=19) | L’opció de dos anys no determina la seqüència dels tres blocs ja registrats. | Verificar pla per curs i modalitat abans de desglossar hores. |
| [SMX, ASIX, DAM i DAW, 0 km](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Exclusió del contingut web per [ús personal no comercial i prohibició de modificar](https://xtec.gencat.cat/ca/avis-legal/). | Revisar cada annex amb llicència pròpia sense traslladar-li automàticament la restricció del portal. |
| [FP, 0 km](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=7) · [IFCT0610](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) | Optatives locals i còmput del certificat pendents. | Verificar les variacions de centre, les hores de pràctiques i la norma successora. |
| [URV, Reus, uns 12 km](https://www.urv.cat/media/upload/arxius/masters/M%C3%A0ster%20Envelliment%20i%20Salut/Envelliment-salut-master-calendari.pdf) | El calendari 2026–27 no acredita la correspondència completa amb 4312575 ni els drets de les guies. | Enllaçar el pla vigent amb el registre i comprovar els permisos per component. |
| [STAV](https://chlorofil.fr/diplomes/secondaire/bac-techno) | Transició curricular diferent per curs. | Verificar el calendari 2026–27 i 2027–28 per matèria i drets de cada annex abans de vincular-lo a FR. |

## Tram posterior a Mèze

Haversine des de 41,1189 N, 1,2445 E fins als ajuntaments, radi terrestre de 6.371 km. Distàncies aproximades. Els identificadors de centre no justifiquen per si sols una variant regional.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Sète, 324,23 km](https://www.voldoiseau.com/commune/sete/) · [0340075X, 0340076Y, 0340078A, 0340088L, 0341523W](https://www.ac-montpellier.fr/media/20041/download#page=12) | Possible duplicat FR. | Contrastar oferta vigent, norma diferencial i drets. |
| [Loupian, 324,23 km](https://www.voldoiseau.com/commune/loupian/) · [0341076K](https://www.ac-montpellier.fr/media/20041/download#page=13) | Possible duplicat FR. | Contrastar oferta vigent, norma diferencial i drets. |
| [Bouzigues, 326,28 km](https://www.voldoiseau.com/commune/bouzigues/) · [0340246H](https://www.ac-montpellier.fr/media/20041/download#page=13) | Possible duplicat FR. | Contrastar oferta vigent, norma diferencial i drets. |
| [Balaruc-les-Bains, 326,92 km](https://www.voldoiseau.com/commune/balaruc-les-bains/) · [0340177H, 0341355N, 0341287P, 0341356P](https://www.ac-montpellier.fr/media/20041/download#page=13) | Possible duplicat FR. | Contrastar oferta vigent, norma diferencial i drets. |
| [Balaruc-le-Vieux, 328,68 km](https://www.voldoiseau.com/commune/balaruc-le-vieux/) · [0341683V, 0340180L](https://www.ac-montpellier.fr/media/20041/download#page=13) | Possible duplicat FR. | Contrastar oferta vigent, norma diferencial i drets. |
| [Frontignan, 331,08 km](https://www.voldoiseau.com/commune/frontignan/) · [0340348U, 0340352Y](https://www.ac-montpellier.fr/media/20041/download#page=13) | Possible duplicat FR. | Contrastar oferta vigent, norma diferencial i drets. |

## Estat i represa

[0.9.94 (112), segon intent correcte](https://github.com/blas-llavero/lectav/actions/runs/53094216543/job/164451325949). APK SHA-256 `7d03d72e46cf23b5475f2160452a4414d1e82d9e2e6b15f201cfc193f3380a18`. Revalidats 390 registres, 79 recursos, avisos i els dos grups IFC. Han passat node catalogue/check-data-rights.mjs, node catalogue/release-assets.mjs, node catalogue/test-release-assets.mjs, python catalogue/check-apk.py i python catalogue/test-apk-inventory.py amb 16 casos negatius. Cap alta ni canvi a l’aplicació. Sense recompilació ni prova física.

Reprendre l’auditoria de les fonts i els diccionaris, ES-CT, altres famílies, CFA, certificats i URV. Revisar el [collège de Loupian](https://www.ac-montpellier.fr/media/20041/download#page=14) per possible duplicació de FR i els buits fins a Frontignan abans de superar el radi parcial de 331,08 km.
