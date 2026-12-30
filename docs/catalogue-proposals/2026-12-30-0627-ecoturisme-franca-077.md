# LECTAV 0.9.77 · Ecoturisme, palmeres i primària francesa · 30 de desembre de 2026

[Informe anterior](2026-12-30-0522-hostaleria-enoturisme-076.md) · [Canvi funcional](https://github.com/blas-llavero/lectav/commit/87cade90a83913f3d01ed013aba3643147c63491) · [GitHub Actions](https://github.com/blas-llavero/lectav/actions/runs/52687224977).

Aportacions originals de l’informe sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Les fonts conserven els seus drets i el codi manté GPL-3.0-or-later.

## Base comuna ES · dues altes

Aplicabilitat des de Tarragona, 0 km, i Reus, 12,1 km. Els 260 certificats acumulats tenen combinacions diferents de codis de mòdul fins i tot ignorant l’ordre. No s’infereixen equivalències entre títols, oferta en cap centre ni horaris específics de Catalunya.

- [RD 1127/2025](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-25700), articles 2 i 8, amb la disposició final primera del [RD 490/2026](https://www.boe.es/buscar/doc.php?id=BOE-A-2026-13296) vigent des del 09/07/2026. Per a Ecoturismo s’aplica la taula substitutiva de l’annex III. El mòdul 0171 passa de 130 a 100 hores i el total de 890 a 860. S’utilitza la denominació rectificada del 1714.
- [RD 490/2026](https://www.boe.es/buscar/doc.php?id=BOE-A-2026-13296), articles 2 i 8 i annex III. S’han contrastat els sis identificadors amb la relació de mòduls, la taula i les durades individuals. Total de 530 hores per a Cultivo y trabajos en palmeras.

### HOT_C_016_5B · Ecoturismo · grado C estatal

| Mòdul | Hores estatals |
|---|---:|
| 1714 · Avistamiento e interpretación de fauna en espacios naturales | 200 |
| 1715 · Observación e interpretación de flora en espacios naturales | 200 |
| 1716 · Interpretación del medio abiótico en espacios naturales | 200 |
| 0171 · Estructura del mercado turístico | 100 |
| 0020 · Primeros auxilios | 60 |
| 0179 · Inglés Profesional (GS) | 70 |
| 1782 · Prevención de riesgos laborales | 30 |

### AGA_C_011_4B · Cultivo y trabajos en palmeras · grado C estatal

| Mòdul | Hores estatals |
|---|---:|
| 1793 · Cultivo de plantas leñosas y palmeras | 90 |
| 1794 · Labores de mantenimiento en palmeras | 120 |
| 1795 · Producción de palma blanca, dátiles, guarapo y otros aprovechamientos agrícolas de las palmeras | 90 |
| 1796 · Operaciones de postcosecha, trasplante y transporte de palmeras | 110 |
| 1797 · Confección de composiciones con palma blanca y elaboraciones con otros subproductos de la palmera | 90 |
| 1782 · Prevención de riesgos laborales | 30 |

Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/), BOE-A-2025-25700, 16/12/2025, i BOE-A-2026-13296, 19/06/2026. [Condicions AEBOE I–V](https://www.boe.es/informacion/aviso_legal/index.php), [TRLPI, art. 13](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a13) i [Llei 37/2007, art. 4.4](https://www.boe.es/buscar/act.php?id=BOE-A-2007-19814#a4). La clàusula III permet ús comercial, redistribució, adaptació, extracció i reordenació. Mantenir font, enllaç, data, condicions i sentit. Només s’han seleccionat fets de les disposicions originals, sense incorporar altres bases ni continguts gràfics. LECTAV ha normalitzat espais i puntuació i ha creat identificadors interns. Síntesi sense aval oficial.

## Base comuna FR · cinc altes

Es reprèn la referència de Bourg-Madame, aproximadament 157,4 km. Una sola base per a França. La classe de sixième queda fora del tram elemental del cicle 3. Els identificadors interns mantenen separats els cinc cursos. Els àmbits i les mitjanes setmanals es comparteixen dins de cada cicle. No s’ha duplicat l’educació moral i cívica ni s’han convertit hores setmanals en hores anuals. Cada curs suma 24 hores setmanals. El selector mostra la durada al costat del nom i deixa sense assignar la durada de bloc.

### CP, CE1, CE2

- Français · 10 h/semaine
- Mathématiques · 5 h/semaine
- Langues vivantes (étrangères ou régionales) · 1 h 30/semaine
- EPS · 3 h/semaine
- Enseignements artistiques · 2 h/semaine
- Questionner le monde / EMC · 2 h 30/semaine

### CM1, CM2

- Français · 8 h/semaine
- Mathématiques · 5 h/semaine
- Langues vivantes · 1 h 30/semaine
- EPS · 3 h/semaine
- Sciences et technologie · 2 h/semaine
- Enseignements artistiques · 2 h/semaine
- Histoire et géographie / EMC · 2 h 30/semaine

Font de les dades i atribució — Ministère de l’Éducation nationale, DGESCO, [Éduscol, L’école élémentaire](https://eduscol.education.gouv.fr/5229/l-ecole-elementaire), febrer de 2026. [Permís de reproducció](https://eduscol.education.gouv.fr/4656/mentions-legales) i [Licence Ouverte Etalab 2.0](https://github.com/etalab/licence-ouverte/blob/master/LO.md). Permet extracció, adaptació, redistribució i explotació comercial, inclosos els drets de productor de base que té el concedent. Preservar font, data i sentit. Només fets de la pàgina ministerial, sense recursos de tercers. LECTAV ha normalitzat etiquetes, abreviatures i durades i creat identificadors. Sense aval oficial. Contrast amb l’[ordre de 9 de novembre de 2015](https://www.education.gouv.fr/bo/15/Hebdo44/MENE1526553A.htm) i [Légifrance](https://www.legifrance.gouv.fr/loda/article_lc/LEGIARTI000031519250). El registre antic de territories.json es conserva amb el bloqueig a historicalSources. La revisió independent només aprova el nou paquet.

## Controls i auditoria

[Registre ES](../../catalogue/countries/ES/sources.json) · [Registre FR](../../catalogue/countries/FR/sources.json) · [Empremtes](../../catalogue/release-pins.json)

- [es-referencias-rd490 v1](../../catalogue/approved/es-referencias-rd490-1.json) SHA-256 `7331340f7f3b0b82a9ab854bc74a1b20d67c6c4a3f061da478545300c5f1558a`
- [fr-elementaire v1](../../catalogue/approved/fr-elementaire-1.json) SHA-256 `a316c7b259a2a28bb1098d7ced7fdd9ca9c0da777a3a7225b0107c39e6c1ca94`

Les proves negatives locals amb registres reduïts han rebutjat la retirada del bloqueig històric francès, la manca de la font del RD 490/2026 i la restauració de les 130 hores del 0171 fins i tot recalculant l’empremta del paquet de prova.

[APK de prova](https://github.com/blas-llavero/lectav/actions/runs/52687224977/artifacts/18214636525) 0.9.77 (95), 36.931.695 bytes. SHA-256 `6515eeba3082555ea4081a2a87ce5f26388e53798a8146e764138abb1fd15948`. GitHub Actions ha superat `node catalogue/check-data-rights.mjs`, `node catalogue/release-assets.mjs`, les proves de selecció i la compilació. 79 recursos comprovats, sense paquets històrics ni claus de memòria cau. S’ha obert l’APK i s’han contrastat manifest, catàleg, avisos i 11 recursos amb empremta fixada. En treure les set altes de la comparació, el catàleg coincideix amb el de la 0.9.76. ES suma 280 blocs i 1.510 entrades. ES-CT manté els 28 blocs i 314 entrades. FR aporta 5 blocs i 32 entrades. Total de 313 blocs i 1.856 entrades.

La [signatura de prova](https://developer.android.com/studio/publish/app-signing) ha canviat respecte de la [0.9.76](https://github.com/blas-llavero/lectav/actions/runs/52678790924). Android rebutjarà l’actualització directa. Conservar la instal·lació i fer còpia dels cursos i materials. Desenvolupament ha de revisar la continuïtat de la signatura. Sense prova física.

[Dependència declarada](../../app/build.gradle.kts) i [registre de llicències](../../app/src/main/assets/licenses/Runtime.txt) contrastats amb els marcadors `META-INF/androidx.appcompat_appcompat.version` i `META-INF/androidx.appcompat_appcompat-resources.version` dels dos APK. Coincideixen amb [AndroidX AppCompat 1.7.1](https://developer.android.com/jetpack/androidx/releases/appcompat) i l’avís Apache-2.0 del [projecte AndroidX](https://android.googlesource.com/platform/frameworks/support/+/androidx-main/LICENSE.txt). La comprovació de versió no equival a comparar byte a byte els AAR. El flux ha validat 92 artefactes per configuració. Cap nova retirada confirmada a la branca actual en aquesta mostra. Mantenir les exclusions i coordinar qualsevol retirada amb desenvolupament. L’auditoria continua oberta.

## Pendents i exclusions

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Guia de batxillerat](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=6) · [Infografia](https://educacio.gencat.cat/web/.content/home/departament/publicacions/infografies/batxillerat_2n.pdf) | Les opcions de segon d’humanitats no coincideixen. | Confirmar règim transitori i permís de cada font. |
| [SMX](https://repositori.educacio.gencat.cat/handle/20.500.12694/6109) · [DAM](https://repositori.educacio.gencat.cat/handle/20.500.12694/6101) · [DAW](https://repositori.educacio.gencat.cat/handle/20.500.12694/6103) · [Gestió administrativa](https://repositori.educacio.gencat.cat/handle/20.500.12694/6232) | CC BY-NC-ND registrada anteriorment. | Cercar fonts normatives obertes per al desplegament català. |
| [ASIX](https://repositori.educacio.gencat.cat/handle/20.500.12694/6111) · [XTEC](https://xtec.gencat.cat/ca/avis-legal/) | Permís específic sense verificar. XTEC restringeix ús comercial i modificació. | Verificar llicència independent per a cada component. |
| [URV](https://www.etse.urv.cat/media/upload/domain_1979/arxius/qualitat/titulacions/impresion_sede_mesiia.pdf) · [BOE](https://www.boe.es/diario_boe/txt.php?id=BOE-A-2026-17374) | Els identificadors RUCT de plans amb denominacions similars difereixen. | Mantenir separats i comprovar vigència, seu, equivalència i drets de cada pla. |
| [andalucia-infantil-bach-1.json](https://github.com/blas-llavero/lectav/blob/13684c0e249bdadc6cb3f9a4a242687adb2cbbc6/app/src/main/assets/packs/andalucia-infantil-bach-1.json) · [Registre ES](../../catalogue/countries/ES/sources.json) | Empremta coincident, 37 registres. L’article 13 del TRLPI per als fets normatius de tres fonts no acredita transformacions. | Contrastar els camps derivats, drets del conjunt i diferències amb ES. |
| [asturias-infantil-eso-1.json](https://github.com/blas-llavero/lectav/blob/13684c0e249bdadc6cb3f9a4a242687adb2cbbc6/app/src/main/assets/packs/asturias-infantil-eso-1.json) · [Educastur](https://www.educastur.es/condiciones-de-uso) | Empremta coincident, 31 registres. Tres fonts bloquejades al registre. Avís inaccessible, sense nova confirmació de la llicència. | Mantenir l’exclusió i cercar originals normatius independents. |
| [cantabria-infantil-eso-1.json](https://github.com/blas-llavero/lectav/blob/13684c0e249bdadc6cb3f9a4a242687adb2cbbc6/app/src/main/assets/packs/cantabria-infantil-eso-1.json) | Empremta coincident, 25 registres. L’article 13 del TRLPI per a dues fonts no acredita els camps derivats. | Verificar diferències amb ES, vigència i drets del conjunt. |
| [es-mefd-bach-1.json](https://github.com/blas-llavero/lectav/blob/13684c0e249bdadc6cb3f9a4a242687adb2cbbc6/app/src/main/assets/packs/es-mefd-bach-1.json) · [BOE](https://www.boe.es/buscar/act.php?id=BOE-A-2022-13173) | Empremta coincident, 25 registres. Les condicions AEBOE I–V no resolen l’abast territorial. | Separar l’àmbit ministerial i verificar solapaments amb ES. |
| [Cassà de la Selva, 160,7 km](https://www.cassa.cat/images/fitxers/elpoble/educacio/D%C3%ADptic%20Centres%20Educatius%20Cass%C3%A0%20de%20la%20Selva.pdf#page=1) · [Camprodon, 162,4 km](https://www.camprodon.cat/ajuntament/equipaments-municipals/escola-publica-dr-robert/) | La documentació municipal no acredita drets curriculars. | Verificar plans, coincidències amb ES-CT i permisos. |
| [Girona, 162,7 km](https://web.girona.cat/educacio/centres) · [UdG](https://www.udg.edu/ca/estudia/oferta-formativa/graus/fitxes/ide/504/id/3105g0710) | La fitxa docent no acredita per si sola la llicència de cada component. | Contrastar RUCT, versió, coincidències i drets de base i assignatures. |
| [Saillagouse, 162,8 km](https://www.voldoiseau.com/commune/saillagouse/) · [Académie de Montpellier](https://data.occitanie.education.gouv.fr/explore/assets/fr-en-ac-montpellier-liste-des-ecoles-par-circo/explore/) | La ubicació no prova cap canvi de pla. | Verificar oferta i possibles duplicats amb FR. |
| [Borriol, 163,3 km](https://www.borriol.es/ceip-lhereu/) · [AEMET](https://www.aemet.es/es/eltiempo/prediccion/municipios/borriol-id12031) | El directori no acredita diferències curriculars. | Contrastar DOGV, base ES i drets. |

## Represa

Tram 160–165 km parcial. Distàncies municipals estimades per Haversine amb radi terrestre de 6.371 km des de 41,1189 N, 1,2445 E i [posicions d’Idescat](https://www.idescat.cat/pub/?by=mun&id=inddt&n=4699), AEMET i estimacions municipals franceses. Cap subdivisió nova. Prioritzar ES-CT i URV. Continuar amb els [RD 488 i 489/2026](https://www.boe.es/boe/dias/2026/06/19/), collège francès, auditoria i tram 165–170 km. Cobertura mundial pendent.
