# LECTAV 0.9.62 · Optatives de batxillerat i tram de 90 a 95 km

Text original de LECTAV sota [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Les fonts conserven els seus drets. El codi manté GPL-3.0-or-later.

[Lot anterior](2026-12-29-1131-batx-061-sabadell.md) · [Base revisada](https://github.com/blas-llavero/lectav/tree/cee53bc965c4dd88ed0a70ce3230098b557be634) · [Canvis del lot](https://github.com/blas-llavero/lectav/commit/f52cfb84a37230e8f1407387f614392b792b9b69). Actualització condicionada a la coincidència del cap de main. [Compilació anterior correcta](https://github.com/blas-llavero/lectav/actions/runs/52502142215).

## Altes reals a ES-CT · Tarragona 0 km i Reus 12,1 km

[Paquet v1](../../catalogue/approved/es-ct-optatives-1.json) · [Registre ES](../../catalogue/countries/ES/sources.json) · [Empremtes](../../catalogue/release-pins.json). SHA-256 del paquet `6c3f21f39699d284002bac7be538c0af896be75ea45b5f3d05973f52b29a2301`.

La [base estatal, art. 14](https://www.boe.es/buscar/act.php?id=BOE-A-2022-5521#a14) atribueix la regulació de les optatives a l’administració educativa. Catalunya concreta l’oferta i les franges en el marc del [Decret 171/2022 modificat pel 103/2026](https://governobert.gencat.cat/ca/transparencia/normativa-i-informacio-interes-juridic/normativa/normativa-en-tramit/edu/en-tramit/dbatxilleratmod). Es manté ES-CT sense subdivisions municipals ni duplicació per via.

Font de les dades adaptades per LECTAV amb identificadors locals, noms, periodicitat i agrupacions. Generalitat de Catalunya, Departament d’Educació i Formació Professional, [Concreció i desenvolupament del currículum del batxillerat](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=8), 06/07/2026, apartats 1.3.3 i 1.3.4, pàg. 8–12. La pàgina 2 atorga [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/legalcode.ca), amb adaptació, redistribució i ús comercial amb atribució i indicació dels canvis. La secció 4 cobreix els drets de base de dades que pugui concedir el titular. Cap reutilització dels webs enllaçats. L’ancoratge de pàgina delimita l’abast revisat dins la mateixa guia. Síntesi parcial del curs 2026–27 fora de l’Aran, sense aval oficial.

| Bloc compartit entre vies | Seleccions | Interpretació |
|---|---:|---|
| `ct-bat-opt-1` | 27 | 14 anuals, 12 trimestrals i una estada de periodicitat variable. S’indica la modalitat si escau. Les 6 h/setm. corresponen al conjunt de la tria. |
| `ct-bat-opt-2` | 4 | Una anual i tres trimestrals alternatives. Una sola franja de 4 h/setm. L’oferta depèn del centre. |

Són **31 optatives en dos blocs**, cap titulació nova. Cap coincidència de nom base o identificador amb les 116 entrades de les deu combinacions de batxillerat existents. Les matèries de modalitat que poden ocupar una franja optativa no es tornen a crear. El camp d’hores anuals queda a zero com a indicador de durada anual no assignada. No se sumen les alternatives.

## Revisió retroactiva i traspàs a desenvolupament

[Registre d’avisos](../../app/src/main/assets/licenses/Markdown-dependencies.txt). Comparació de textos complets normalitzant espais amb les versions d’origen. Coincideixen [linkify-it 5.0.2](https://github.com/markdown-it/linkify-it/blob/5.0.2/LICENSE), [mdurl 2.0.0](https://github.com/markdown-it/mdurl/blob/2.0.0/LICENSE), [uc.micro 2.1.0](https://github.com/markdown-it/uc.micro/blob/2.1.0/LICENSE.txt) i [punycode.js 2.3.1](https://github.com/mathiasbynens/punycode.js/blob/v2.3.1/LICENSE-MIT.txt) amb permisos MIT i [entities 4.5.0](https://github.com/fb55/entities/blob/v4.5.0/LICENSE) amb BSD de dues clàusules. Cal conservar els avisos i exempcions. La comparació acredita els avisos d’aquestes versions, sense certificar tot l’arbre transitiu.

[Generador de recursos](../../scripts/prepare_pdf_math_assets.sh) · [KaTeX 0.16.47](https://github.com/KaTeX/KaTeX/blob/v0.16.47/LICENSE) i [markdown-it 14.3.0](https://github.com/markdown-it/markdown-it/blob/14.3.0/LICENSE), MIT per al codi. Els dos textos de llicència inclosos a l’APK coincideixen amb els originals després de treure els espais dels extrems. Les fonts tipogràfiques requereixen comprovació separada.

## Exclusions i comprovacions pendents

| Enllaç | Motiu | Pas següent |
|---|---|---|
| [Guia d’FP, pàg. 5](https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=5) | CC BY 4.0 a la pàg. 2, però el marc general no acredita la distribució de cada títol. | Contrastar identificadors, hores d’empresa i RA amb cada disposició vigent. |
| [SMX](https://repositori.educacio.gencat.cat/handle/20.500.12694/6109) · [DAM](https://repositori.educacio.gencat.cat/handle/20.500.12694/6101) · [DAW](https://repositori.educacio.gencat.cat/handle/20.500.12694/6103) | CC BY-NC-ND 4.0 documentada al lot anterior. | Mantenir l’exclusió i cercar fonts normatives obertes independents. |
| [ASIX](https://repositori.educacio.gencat.cat/handle/20.500.12694/6111) · [XTEC](https://xtec.gencat.cat/ca/avis-legal/) | Fitxa i document sense drets verificats. L’avís general de XTEC restringeix ús comercial i modificacions. | Comprovar permís específic de la versió aplicable. |
| [Gestió administrativa](https://repositori.educacio.gencat.cat/handle/20.500.12694/6232) | CC BY-NC-ND 4.0 confirmada. | Cercar una font alternativa oberta. |
| [Perfil jurídic](https://repositori.educacio.gencat.cat/handle/20.500.12694/6233) | Llicència no verificada i possible solapament. | Comprovar permís i variacions curriculars abans de separar el perfil. |
| [IFCM0110 i IFCM0210](https://www.boe.es/buscar/doc.php?id=BOE-A-2011-19503) · [històric es-cert-ifc-1.json](https://github.com/blas-llavero/lectav/blob/13684c0e249bdadc6cb3f9a4a242687adb2cbbc6/app/src/main/assets/packs/es-cert-ifc-1.json) | El [permís AEBOE](https://www.boe.es/informacion/aviso_legal/) per a dades normatives originals no valida el paquet antic. El mòdul de pràctiques separat requereix revisió per les [transitòries primera i sisena](https://www.boe.es/buscar/act.php?id=BOE-A-2023-16889). | Mantenir la retirada. Verificar règim dual, equivalències i redistribució d’hores per convocatòria. |
| [URV · Tarragona, màsters](https://catalegestudis.urv.cat/branca-master/enginyeria/) · [Reus, grau](https://catalegestudis.urv.cat/centres/escola-tecnica-superior-darquitectura/) | Sense correspondència íntegra de seu, pla i drets. | Confrontar RUCT, [resolució de grau](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-24364), modificacions i llicències de cada guia. |
| [Badalona, 91,3 km](https://www.badalona.cat/ca/serveis-ajuntament/educacio-i-formacio/escolaritzacio/preinscripcio-escolar-curs-2025-26/guia-educativa-2026-2027-1.pdf#page=104) · [segona versió](https://www.badalona.cat/ca/serveis-ajuntament/educacio-i-formacio/escolaritzacio/preinscripcio-escolar-curs-2025-26/preinscripcio-escolar_guiaeducativa_2026-2027.pdf#page=53) | Possibles duplicats. L’[avís general](https://www.badalona.cat/ca/avis-legal) dona preferència als permisos particulars. | Verificar edició, drets dels components i diferències amb ES-CT. |

## Verificació del binari i represa

[GitHub Actions 52510637409](https://github.com/blas-llavero/lectav/actions/runs/52510637409) · [Artefacte ZIP](https://github.com/blas-llavero/lectav/actions/runs/52510637409/artifacts/18139028834) · [Proves de selecció](../../app/src/test/java/com/blasllavero/lectav/StageCatalogueTest.kt). Versió 0.9.62, codi 80. Un únic APK acumulatiu de 36.901.347 bytes, SHA-256 `3baf030b5621775bb9dd0fbd4d1bcb0c8b752b0974b2dd6196ccf3cc7642ef92`.

Han passat `node catalogue/check-data-rights.mjs`, `node catalogue/release-assets.mjs`, les proves JVM del selector i dels cursos personals, la compilació, la verificació de signatura i els controls de 92 artefactes per variant i 79 recursos. S’han conservat els controls d’aprovació existents. Comprovació independent sobre la descàrrega amb les cinc empremtes de paquets, integritat ZIP, coincidència de dades i avisos i absència de paquets històrics. Resultat de 24 blocs ES-CT amb 290 entrades i 8 referències ES amb 58 entrades. Sense prova tàctil en dispositiu físic. Sense canvis a l’API opcional ni a l’emmagatzematge.

**Desenvolupament.** El certificat de prova és diferent del de 0.9.61. [Android comprova la compatibilitat de signatures](https://developer.android.com/studio/publish/app-signing). Cal resoldre la continuïtat de signatura abans d’una actualització directa. Evitar desinstal·lar sense còpia verificada dels cursos i materials. Cap retirada addicional acreditada a main en aquesta mostra. Mantenir el bloqueig dels arxius antics, sense reescriure l’historial.

Distàncies aproximades en línia recta des de 41,1189 N, 1,2445 E per Haversine amb radi de 6.371 km. Badalona estimada a 41,45 N, 2,245 E. Tram 90–95 km iniciat, amb buits. Reprendre primer les fonts normatives d’FP a Tarragona i Reus i la discrepància de Matemàtiques II del lot anterior. Continuar amb IFCT0310, llicències de tipografies i la resta del tram fins a 95 km. Cobertura mundial pendent.
