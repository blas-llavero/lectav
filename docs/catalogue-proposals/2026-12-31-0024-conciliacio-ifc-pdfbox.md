# Conciliació d’IFC i dels recursos de PDFBox · 31/12/2026

[Represa de la 0.9.91](2026-12-30-2223-grau-basic-091.md) · [main revisada](https://github.com/blas-llavero/lectav/tree/d452ded6af37b8febc0eb698ec4b4b7387209168) · Aportacions originals sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Fonts i components amb drets propis. Codi GPL-3.0-or-later.

## Resultat

Cap alta ni retirada. Els **14 identificadors** de grau C IFC coincideixen exactament amb els 14 del [paquet aprovat](../../catalogue/approved/es-ifc-referencias-1.json). Comparació de conjunts de codis IFC_C, sense emprar els noms com a clau ni inferir equivalència de continguts. Es mantenen a ES segons el [RD 207/2025, annex I.3](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-6797). No es duplica l’oferta a ES-CT.

## Auditoria retroactiva

Cinc empremtes Git concorden amb el [registre inicial](https://github.com/blas-llavero/lectav/blob/367926fe32628676bd4145f5bde9cd38037369ed/catalogue/countries/ES/sources.json). Les sis URL que aleshores figuraven pendents tenen ara verificació limitada a fets curriculars al [registre ES](../../catalogue/countries/ES/sources.json). Les [condicions AEBOE I–V](https://www.boe.es/informacion/aviso_legal/) admeten reutilització comercial i adaptació amb atribució i condicions. No s’estén la verificació a seleccions antigues, altres bases ni components de tercers. Es mantenen les [exclusions](../../catalogue/distribution-hold.json).

| Fitxer històric pendent | Motiu | Pas pendent |
|---|---|---|
| [es-bach-1.json](https://github.com/blas-llavero/lectav/blob/367926fe32628676bd4145f5bde9cd38037369ed/app/src/main/assets/packs/es-bach-1.json) | Possible solapament amb batxillerat ES-CT. | Separar mínims i desplegament per modalitat. |
| [es-mefd-bach-1.json](https://github.com/blas-llavero/lectav/blob/367926fe32628676bd4145f5bde9cd38037369ed/app/src/main/assets/packs/es-mefd-bach-1.json) | Àmbit ministerial. | Delimitar aplicació i vigència. |
| [es-mefd-fp-ifc-1.json](https://github.com/blas-llavero/lectav/blob/367926fe32628676bd4145f5bde9cd38037369ed/app/src/main/assets/packs/es-mefd-fp-ifc-1.json) | Les ordres [657](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-13179) i [659](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-13181) són de gestió ministerial. | Contrastar amb les normes específiques catalanes. |
| [es-cert-ifc-1.json](https://github.com/blas-llavero/lectav/blob/367926fe32628676bd4145f5bde9cd38037369ed/app/src/main/assets/packs/es-cert-ifc-1.json) | El [RD 1531/2011](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) no acredita la vigència de cada fitxa. | Revisar substitucions i transitorietat per codi. |
| [es-grado-c-ifc-1.json](https://github.com/blas-llavero/lectav/blob/367926fe32628676bd4145f5bde9cd38037369ed/app/src/main/assets/packs/es-grado-c-ifc-1.json) | Duplicació per codi. | Comparar revisions de mòduls abans de qualsevol canvi. |

## Dependències i APK

[Actions 52843135150](https://github.com/blas-llavero/lectav/actions/runs/52843135150) correcta. Revalidat l’APK 0.9.91 (109) amb SHA-256 `d5fbf476d2e414c2ab231951c4b5472601176a8ceba2ad3627a2a979683ce249`. Reexecució local amb 249 registres de país de main i recursos recuperats de l’APK. Han passat `node catalogue/check-data-rights.mjs` i `node catalogue/release-assets.mjs`. Deu mutacions rebutjades amb empremta recalculada. Els 79 recursos regenerats coincideixen byte a byte, inclosos avisos i 389 registres (72 ES-CT). Els recursos reutilitzats com a entrada no són una verificació independent de procedència.

Dels 115 recursos addicionals, els 112 sota `assets/com/tom_roush/` coincideixen per identificador Git de blob amb [PdfBox-Android v2.0.27.0](https://github.com/TomRoush/PdfBox-Android/tree/45da92629dad5b3c9887eceefecc89a1423f5457/library/src/main/assets/com/tom_roush). També coincideixen [LICENSE.txt](https://github.com/TomRoush/PdfBox-Android/blob/45da92629dad5b3c9887eceefecc89a1423f5457/LICENSE.txt) i [NOTICE.txt](https://github.com/TomRoush/PdfBox-Android/blob/45da92629dad5b3c9887eceefecc89a1423f5457/NOTICE.txt) amb els dos avisos PDFBox de l’APK.

| Ruta dins del component | Abast i prova |
|---|---|
| fontbox/resources/cmap/* | 92 fitxers. Condicions permissives Adobe amb conservació d’avisos i clàusula de no promoció, LICENSE.txt § CMaps. |
| pdfbox/resources/afm/* | 14 mètriques. Condicions específiques Adobe AFM, avís adjunt i modificacions a identificar. |
| pdfbox/resources/ttf/LiberationSans-Regular.ttf | 2.1.5, [SIL OFL 1.1](https://openfontlicense.org/open-font-license-official-text/), metadades i [OFL.txt](../../app/src/main/assets/licenses/OFL.txt). Distribució amb programari, amb avís i llicència. |

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Glyphlist, text i unicode](https://github.com/TomRoush/PdfBox-Android/tree/45da92629dad5b3c9887eceefecc89a1423f5457/library/src/main/assets/com/tom_roush) | L’Apache-2.0 del component no resol per si sola els cinc fitxers. | Conciliar additional.txt, glyphlist.txt, zapfdingbats.txt, BidiMirroring.txt i Scripts.txt amb les edicions i avisos. |
| [Veus](../../app/build.gradle.kts) | lectav-voices.zip i avisos lectav-espeak-license.txt i lectav-ucd-license.txt fora de l’exportació curricular. | Reconciliar cada component intern amb l’origen. |
| [Arch Core](https://developer.android.com/jetpack/androidx/releases/arch-core) | 62/63 marcadors concorden. El de core-runtime conté una expressió Gradle. [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt) declara 2.2.0 Apache-2.0. | Verificar l’AAR i el [POM](https://dl.google.com/dl/android/maven2/androidx/arch/core/core-runtime/2.2.0/core-runtime-2.2.0.pom), inaccessible en aquesta consulta. |

Cap nova restricció no oberta confirmada. Coordinar qualsevol retirada amb desenvolupament i el xat abans de modificar main. Continua pendent la signatura estable i la prova física.

## Represa geogràfica

Tarragona 0 km i Reus uns 12,1 km. Prioritat ES-CT. Distàncies municipals orientatives per Haversine des de 41,1189 N, 1,2445 E, radi terrestre 6.371 km.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Batxillerat, pàg. 12](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=12) | L’opció de segon remet a especificacions internes, amb possible repetició de primer. | Localitzar criteri públic de compatibilitat i periodicitat per modalitat. |
| [SMX, ASIX, DAM i DAW](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) | Les orientacions NC-ND del lot anterior continuen excloses. Els permisos dels altres fitxers no estan acreditats individualment. | Contrastar cada document posterior al canvi de 2024 amb hores i RA vigents, sense extrapolar llicències. |
| [PFI](https://xtec.gencat.cat/web/.content/curriculum/professionals/pfi/curriculum-a-partir-de-2024-2025/documents/Fitxa-IC01.pdf) · [URV](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | Drets dels annexos sense verificar. | Validar cohort, pla i drets de base de dades. |
| [salses-le-chateau · 235,5 km](https://www.voldoiseau.com/commune/salses-le-chateau/) · [0660397Y](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0660397Y) | Possible duplicat de la base FR. | Verificar oferta específica i diferències normatives abans de crear cap variant. |
| [opoul-perillos · 236,5 km](https://www.voldoiseau.com/commune/opoul-perillos/) · [0660392T](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0660392T) | Possible duplicat de la base FR. | Verificar oferta específica i diferències normatives abans de crear cap variant. |
| [le-barcares · 237,5 km](https://www.voldoiseau.com/commune/le-barcares/) · [0660513Z](https://data.education.gouv.fr/pages/fiche-etablissement/?code_etab=0660513Z) | Possible duplicat de la base FR. | Verificar oferta específica i diferències normatives abans de crear cap variant. |

Tram 235–240 km parcial. Reprendre els buits locals, grau bàsic, certificats, CFA, STAV, arxius i trams parcials abans de 240–245 km. Sense canvis funcionals, no es repeteix la compilació.
