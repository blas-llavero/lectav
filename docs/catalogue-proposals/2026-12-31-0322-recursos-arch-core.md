# LECTAV · 31/12/2026 · Control dels recursos i conciliació d’Arch Core

[Represa](2026-12-31-0222-veus-historic.md) · [Canvi verificat](https://github.com/blas-llavero/lectav/commit/35ed17f58daaf329ade27c9091647e6334c8ad8f). Aportacions originals [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Fonts i components amb drets propis. Codi GPL-3.0-or-later.

## Resultat del lot

Cap alta ni retirada. La 0.9.91 (109) manté 282 registres ES, 72 ES-CT i 35 FR. S’ha modificat el control de compilació sense canviar els recursos resultants ni el comportament de l’app. Sense increment de versió ni APK duplicat. La instal·lació física i la continuïtat del certificat queden pendents.

El [generador](../../catalogue/release-assets.mjs) anterior copiava recursivament math i licenses. Un fitxer nou podia arribar a l’exportació sense empremta pròpia. Ara comprova els fitxers regulars i el conjunt exacte de rutes abans de substituir l’exportació. Escriu els mateixos bytes que ha validat. S’han conservat les exclusions i els controls d’aprovació curricular. El [verificador de l’APK](../../catalogue/check-apk.py) rebutja també fitxers afegits a aquests dos directoris després de generar els recursos.

S’han fixat [66 empremtes addicionals](../../catalogue/release-pins.json) dels recursos ja distribuïts, inclosos 60 fitxers de fonts. [Preparació](../../scripts/prepare_pdf_math_assets.sh) ajustada per no niar fonts/fonts en repeticions. Les 14 còpies històriques locals (0.9.74 i 0.9.79–91) coincideixen en el resum dels bytes de math concatenats per ordre de ruta. Aquesta comparació és d’integritat i no concedeix permisos.

| Fitxer | Llicència i prova |
|---|---|
| math/katex-LICENSE.txt | MIT, blob idèntic al de [KaTeX 0.16.47](https://github.com/KaTeX/KaTeX/blob/v0.16.47/LICENSE). Els fitxers tipogràfics tenen [avís OFL separat](../../app/src/main/assets/licenses/OFL.txt). |
| math/markdown-it-LICENSE.txt | MIT, blob idèntic al de [markdown-it 14.3.0](https://github.com/markdown-it/markdown-it/blob/14.3.0/LICENSE). Es preserven els [avisos de dependències](../../app/src/main/assets/licenses/Markdown-dependencies.txt). |
| [math/print-template.html](../../app/src/main/assets/math/print-template.html) | Plantilla del projecte, blob de main i APK coincidents, GPL-3.0-or-later per al codi propi. |

## Arch Core 2.2.0

El marcador de META-INF/androidx.arch.core_core-runtime.version conté una expressió de Gradle. S’ha resolt el dubte de procedència revisant els registres de [0.9.90](https://github.com/blas-llavero/lectav/actions/runs/52833390610) i [0.9.91](https://github.com/blas-llavero/lectav/actions/runs/52843135150/job/163581577555). El [control d’Actions](https://github.com/blas-llavero/lectav/blob/0af98bd12a1c7b893fa88df064c86b7668e7ace2/catalogue/check-apk.py) compara el marcador amb classes.jar dins l’AAR abans d’imprimir la seva empremta. Les dues execucions confirmen les coordenades del POM, Apache-2.0 i les mateixes empremtes SHA-256. L’abast és androidx.arch.core:core-runtime:2.2.0, identificat també a [Runtime.txt](../../app/src/main/assets/licenses/Runtime.txt).

- POM `0f953706598140d9d8735cdd5aeb1fa35933f4e2f31c0bf3eb81a053a4c8c1a5`
- AAR `a1be5e0caa2b07623862af6ae21b3ab0718123245184d0e30dea81b53f990a47`

## Proves locals

Han passat `node catalogue/check-data-rights.mjs`, `node catalogue/release-assets.mjs`, [sis proves negatives i una exportació neta](../../catalogue/test-release-assets.mjs) i el control de l’APK existent. Dues còpies temporals amb fitxers afegits a math o licenses han estat rebutjades. Els 79 recursos, inclosos el catàleg i els avisos, coincideixen byte per byte amb l’exportació anterior i l’APK. Cap paquet històric detectat. SHA-256 de l’APK `d5fbf476d2e414c2ab231951c4b5472601176a8ceba2ad3627a2a979683ce249`.

Còpia reconstruïda amb 249 registres i part dels recursos recuperats de l’APK. Validació de sintaxi Bash, sense reinstal·lar npm ni repetir Gradle o les proves Android. Repetir la preparació completa al proper lot funcional.

## Represa curricular

Tarragona 0 km i Reus uns 12,1 km. Haversine municipal des de 41,1189 N, 1,2445 E amb radi terrestre 6.371 km.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Batxillerat](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=12) | Les especificacions de l’Estada a l’Empresa remeten al portal intern. | Contrastar repetició, modalitat i durada amb instruccions públiques. |
| [SMX, ASIX, DAM i DAW](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) · [avís](https://xtec.gencat.cat/ca/avis-legal/) | Restricció comercial del portal. | Cercar normes independents per hores i RA. |
| [Perfil DAM](https://repositori.educacio.gencat.cat/handle/20.500.12694/6102) | Drets específics i equivalència amb el títol general pendents. | Verificar diferències del perfil, cohort i llicència de l’annex. |
| [AQU català](https://estudis.aqu.cat/euc/ca/Titulacions/Fitxa?titulacioId=9816) · [castellà](https://estudis.aqu.cat/euc/es/Titulacions/Fitxa?titulacioId=9816) · [URV](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) | Dues llengües del mateix identificador AQU. No acredita per si sol el codi RUCT. | Vincular pla vigent i drets de guies sense duplicar titulacions. |
| [Roquefort-des-Corbières, 251,5 km](https://www.voldoiseau.com/commune/roquefort-des-corbieres/) · [0110529R](https://fichiers.ac-montpellier.fr/dipes/degre1/Guide%20zonages.pdf#page=34) | Possible duplicat de la base FR. | Verificar adscripció vigent i programa específic. |
| [La Palme, 251,8 km](https://www.voldoiseau.com/commune/la-palme/) · [acadèmia](https://www.ac-montpellier.fr/media/35412/download#page=13) | La ubicació del centre no acredita variant curricular. | Contrastar UAI i normativa aplicable. |

Tram parcial de 250–255 km. Reprendre ES-CT, PFI, certificats, URV, STAV, veus i revisions intermèdies abans del tram 255–260 km. Coordinar qualsevol retirada amb desenvolupament i el xat del projecte.
