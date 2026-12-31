# LECTAV · 31/12/2026 · Tres identificadors de màster URV i retirada històrica

[Informe anterior](2026-12-31-0728-ruct-historic.md) · [main de partida](https://github.com/blas-llavero/lectav/tree/551b99cabb98efa82f709e2899039ac4086375ce). Aportacions originals de l’informe sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Fonts i components amb drets propis. Codi GPL-3.0-or-later.

## Proposta verificada per evitar duplicats · Tarragona, 0 km

Utilitzar ES i el codi RUCT per distingir els tres títols. La data de publicació no indica l’any d’implantació. Aquest contrast documenta les identitats i les càrregues publicades, sense declarar oberta la matrícula actual ni incorporar cursos.

| RUCT | Títol oficial al BOE | Implantació | ECTS del pla consultat |
|---|---|---|---:|
| 4311416 | Seguridad Informática y Sistemas Inteligentes | 2010–11 | 120 a l’itinerari de recerca en enginyeria de la seguretat |
| 4313878 | Ingeniería Informática: Seguridad Informática y Sistemas Inteligentes | 2013–14 | 90 |
| 4315875 | Ingeniería de la Seguridad Informática e Inteligencia Artificial | 2016–17 | 60 |

Els dos primers codis i càrregues consten als annexos de la [resolució del 07/07/2026, publicada el 08/08/2026](https://www.boe.es/diario_boe/txt.php?id=BOE-A-2026-17374). Per al tercer, [inscripció del 24/10/2017](https://www.boe.es/diario_boe/txt.php?id=BOE-A-2017-12135) i [pla publicat el 07/06/2022, annex I](https://www.boe.es/diario_boe/txt.php?id=BOE-A-2022-9363). Comprovació del tercer pla de primer curs amb 8 assignatures obligatòries de 4,5 ECTS, 15 d’optativitat i 9 de treball final. Total 60. No convertir els crèdits en hores lectives ni assignar semestres per inferència.

Basado en datos de la [Agencia Estatal Boletín Oficial del Estado](https://www.boe.es/). Selecció, comparació i càlcul propis sense aval oficial. [Condicions AEBOE I–V](https://www.boe.es/informacion/aviso_legal/index.php), especialment III–IV, permeten ús comercial, redistribució, adaptació i extracció amb preservació del sentit, citació, enllaç i indicació de canvis i actualització quan consti. [Llei 37/2007, art. 4.4](https://www.boe.es/buscar/act.php?id=BOE-A-2007-19814#a4) dins del seu àmbit. No s’han extret bases de dades de la URV ni del RUCT.

## Revisió dels APK 0.9.53, 0.9.54 i 0.9.55

Les dues primeres còpies tenen el mateix assets/territories.json generat, identificador Git calculat sobre els bytes `646b7ed5d7c6485656fe8c77c4581f9fef9c778a`. Cal comparar el resultat del [generador històric](https://github.com/blas-llavero/lectav/blob/56a565159030afe74ee2678ee6f6741afb09f3e8/catalogue/release-assets.mjs) amb l’APK. El fitxer d’entrada per si sol no inclou tots els paquets.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Registre ES](../../catalogue/countries/ES/sources.json) · [retirada .55](https://github.com/blas-llavero/lectav/commit/608ee3dca8d38346c71c7df3616d6b967bd0785c) | 190 files per APK de .53 i .54 vinculades a nou URL AEBOE amb release_hold. Les 79 files ES-CE coincideixen íntegrament amb les 79 ES-ML. El bloqueig intern no prova prohibició comercial. | Mantenir l’exclusió. Revisar equivalències i abast abans de reutilitzar cap camp. |
| [Registre FR](../../catalogue/countries/FR/sources.json) | Cinc files per APK amb una URL registrada com a Licence Ouverte Etalab 2.0. Identificadors antics diferents. | Contrastar equivalència semàntica amb la base actual abans de comptar novetats. |

Les nou URL bloquejades no apareixen literalment a assets/territories.json ni a assets/catalogue-notices.txt de la .55 i la .91. La .55 té un catàleg buit. Això no descarta còpies sense URL. No s’ha retirat cap fitxer de main ni s’ha modificat l’historial.

### Dependències històriques

[Gradle de la .54](https://github.com/blas-llavero/lectav/blob/56a565159030afe74ee2678ee6f6741afb09f3e8/app/build.gradle.kts) declara [VoxSherpa-TTS v2.11.1, GPLv3](https://github.com/techempower-org/VoxSherpa-TTS/blob/v2.11.1/LICENSE) i [sherpa-onnx 1.13.4, Apache-2.0](https://github.com/k2-fsa/sherpa-onnx/blob/v1.13.4/LICENSE). Llicències obertes del codi. Els avisos no cobreixen automàticament models ni veus de tercers.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [libsherpa-onnx-c-api.so, libsherpa-onnx-cxx-api.so i libsherpa-onnx-jni.so](https://github.com/k2-fsa/sherpa-onnx/tree/v1.13.4) · [libonnxruntime.so](https://github.com/microsoft/onnxruntime/blob/main/LICENSE) | 16 fitxers amb onnx al nom per APK .53 i .54, zero a .55 i .91. La llicència MIT del projecte ONNX Runtime no identifica la versió binària. | Conciliar AAR, ABI, avisos i empremtes amb cada revisió exacta abans de tancar l’auditoria. |

## Represa curricular · tram parcial 275–280 km

Tarragona i normes aplicables a 0 km, Reus a uns 12,1 km. Haversine amb radi terrestre 6.371 km des de 41,1189 N, 1,2445 E fins a la seu municipal.

| Enllaç | Motiu | Pas pendent |
|---|---|---|
| [Batxillerat](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=12) | Especificacions internes de l’Estada a l’Empresa. | Verificar compatibilitat de primer i segon, durada i modalitat. |
| [SMX, ASIX, DAM i DAW](https://xtec.gencat.cat/ca/curriculum/professionals/fp/titolsloe/infcomunicacions/) · [avís](https://xtec.gencat.cat/ca/avis-legal/) | Ús personal no comercial confirmat per al portal. | Contrastar per separat les llicències dels annexos, cohorts, hores i RA. |
| [Seguiment ETSE](https://www.etse.urv.cat/media/upload/domain_1979/arxius/qualitat/seguiment_acreditacions/acreditacions_titulacions/etse_autoinforme_acreditacio_mei_mecmat_metse.pdf#page=4) · [acreditació](https://www.etse.urv.cat/media/upload/domain_1979/arxius/qualitat/titulacions/etse_mesiia_certificat_acreditacio.pdf) | Indici d’extinció del 4311416. L’acreditació històrica del 4315875 no fixa l’oferta actual. | Contrastar estat dels tres RUCT, modificacions, docència, optatives 2026–27 i drets de guies. |
| [Vinassan, 276,5 km](https://www.voldoiseau.com/commune/vinassan/) · [Acadèmia de Montpeller](https://www.ac-montpellier.fr/media/41761/download#page=28) | Adscripció escolar sense prova de variació respecte de FR. | Verificar itineraris específics del centre de destinació a Narbona. |

## Resultat

Cap alta ni canvi funcional. Sense compilació duplicada. [0.9.91 (109) · Actions correcta](https://github.com/blas-llavero/lectav/actions/runs/52843135150), SHA-256 `d5fbf476d2e414c2ab231951c4b5472601176a8ceba2ad3627a2a979683ce249`. ES 282, ES-CT 72, FR 35. Han passat node catalogue/check-data-rights.mjs, node catalogue/release-assets.mjs, la verificació dels 79 recursos i 20 proves negatives. Còpia reconstruïda amb recursos recuperats parcialment de l’APK. Sense repetir Gradle ni la prova en dispositiu. Continua pendent la continuïtat del certificat.

Reprendre ES-CT, PFI, altres famílies, certificats, URV, CFA i STAV abans de 280–285 km. Mantenir els trams parcials i revisar .56 si és accessible i .52 i anteriors. Coordinar retirades amb desenvolupament i el xat del projecte.
