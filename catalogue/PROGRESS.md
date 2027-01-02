# LECTAV · Cobertura curricular

## 2026-12-26 · Lot inicial

El selector té 249 territoris de primer nivell. La cobertura curricular és parcial.
La base anterior inclou dades estatals d’Espanya i França i fonts SOC, FP i escolars de Catalunya.
Els paquets nous aporten 53 entrades de cursos o itineraris i 502 relacions amb matèries. Les opcions no representen inscripcions obligatòries.

| Àmbit | Paquet | Cobertura i pendents |
|---|---|---|
| ES | es-bach | 10 combinacions de curs i via. RD 243/2022, articles 9–13. Falten horaris, llengües cooficials i opcions locals. |
| ES-MD | madrid-primaria | 6 cursos de centres públics. Tecnologia i segona llengua depenen del centre. |
| ES-CT | cat-universitats | Grau en Enginyeria Informàtica URV, quart parcial. Màster en Ciència de Dades UOC a temps complet, sense complements. No convertir ECTS en hores de classe. |
| GB-ENG | england-school | Years 1–11, currículum nacional, falten opcions de KS4. No extrapolar a tot el Regne Unit. |
| AU | australia-f10 | 11 nivells amb les vuit àrees del marc nacional. Cal concretar cada estat i oferta local. |
| BR | br-fundamental | 9 cursos del marc BNCC. Falten currículums estatals. |

Cada fila del fitxer de dades incorpora l’enllaç oficial concret. No s’han deduït dates ni hores a partir de la durada genèrica del curs.

## Continuació

Següent lot recomanat ES-VC i Itàlia, després ES-GA i Alemanya. Alternar subdivisions i països nous, revisar també FP, certificats, altres especialitats i universitats. Registrar els pendents i els territoris coberts a cada lot. Verificar sempre el catàleg geogràfic i les fonts de l’administració o universitat. No comptar una regió com a completa per herència del marc nacional.

Afegir a app/src/main/assets/packs/index.json un identificador estable associat a [codi territorial, versió entera positiva] i el fitxer id-versió.json al mateix directori en un únic commit. Per ampliar l’oferta crear paquets nous amb cursos nous. Per corregir un paquet existent publicar una versió superior completa sense eliminar l’anterior. L’app conserva la versió activa fins al canvi de curs local i comprova si hi ha paquets nous en obrir-se i cada hora en primer pla amb connexió a partir de 0.9.48.

Fer servir scope, stages i courses com als exemples. Cada curs conté [etapa, id estable, nom, URL oficial HTTPS, matèries]. Cada matèria conté [nom, hores lectives o 0 si desconegudes, temporització opcional, id opcional]. Conservar els identificadors. Les etapes admeses són infantil, primaria, eso, batx, cfgm, cfgs, cert, grau i master. Adaptar el nom visible al sistema educatiu local. Revisar la integració amb les fonts específiques de Catalunya. Validar amb CataloguePacksTest i la resta de proves Android abans de donar el lot per verificat.

## 2026-12-26 · Lot 2

33 entrades i 349 assignacions de matèries o mòduls. La detecció horària de paquets nous no substitueix les versions vigents fins a final de curs.

- ES-AN, andalucia-escuela. Sis cursos de primària i quatre d’ESO amb opcions. BOJA 104 de 2023, disposicions 39 i 36. Pendent de completar horaris i batxillerat autonòmic.
- PT, pt-escola. Nou cursos d’ensino básico i tres de secundari amb catàleg per any. DGE, Aprendizagens Essenciais. Pendent de separar modalitats de secundari i contrastar els currículums de Madeira i les Açores.
- ES, es-cert-ifc. Onze plans de referència del RD 1531/2011 amb 45 mòduls i hores contrastades dins de cada annex. No pressuposen convocatòries actives. IFCT0610 pendent de contrast amb la fitxa oficial actualitzada perquè les durades dels mòduls publicades sumen 650 hores i el total declarat és 680.

## 2026-12-26 · Lot 3

9 cursos i 109 relacions noves, incloses les opcions. Validació de dades dels 11 paquets amb el catàleg geogràfic, etapes, identificadors, noms i URL. Sense canvis al calendari, versions anteriors ni materials.

- ES-VC, uv-gei. [Universitat de València, pla per cursos](https://www.uv.es/uvweb/grau-enginyeria-informatica/ca/estudia/pla-estudis/pla-estudis/grau-enginyeria-informatica-1285930652402/Titulacio.html?id=1285847366789&p2=2&plantilla=GRAU_Eng_Informatica%2FPage%2FTPGDetaill). 4 cursos, 46 assignatures amb codi UV, incloses 12 optatives. 60 ECTS per curs, a quart 36 fixos i 24 a triar. Sense conversió a hores. Pendents els semestres, els horaris, els màsters i els ensenyaments no universitaris valencians.
- IT-36, it-fvg-sl-scienze. [USR Friuli Venezia Giulia, Allegato F](https://usrfvg.gov.it/export/sites/default/it/home/menu/uffici/ufficio-scuole-slovene/presentazione/QuadriorariITA/Licei/Liceo-scientifico-scienze-applicate.pdf#page=1). Liceo scientifico, opció de ciències aplicades, només escoles de llengua eslovena. 5 cursos, 63 relacions. Sumes anuals comprovades de 1023, 1023, 1122, 1122 i 1122 hores. Educació cívica transversal sense sumar hores addicionals. Pendent el pla ordinari italià, la resta de modalitats, els períodes i les dates locals.

Actions de la base ef6d62e correcte (execució 51947877126). El flux inclou la compilació d’APK. Lot de dades sense compilació ni nova execució de les proves Android. Revalidar amb CataloguePacksTest al següent canvi de l’app.

Següent territori ES-GA (prioritzar FP o infantil), després Alemanya. Mantenir Ceuta i Melilla com a àmbits diferenciats a la cua.

## 2026-12-26 · Control de cobertura mundial

[Registre de cobertura](coverage.json). El punt de partida inclou 249 països i territoris i 4.219 subdivisions. Cada clau de regions i cada subdivisió té totes les etapes de stages pendents per defecte. packCourses identifica els 95 cursos dels 11 paquets per àmbit i etapa. Cal revisar també les fonts integrades de l’aplicació. Cap inventari oficial es considera tancat.

**Filtre territorial vigent des del 27/12/2026.** Consultar subdivisionPolicy abans de recórrer les subdivisions. Comprovar primer l’abast de la normativa estatal i reutilitzar la mateixa font per a totes les subdivisions que cobreix. Afegir una subdivisió a packs/index.json només si hi ha evidència oficial de normativa educativa pròpia o d’una diferència en itineraris, matèries o mòduls. N’hi ha prou amb una condició. Un calendari diferent per si sol no justifica un paquet. Anotar motiu, àmbit, font i data. Si comparteix pla, referenciar-lo al registre i avançar sense duplicar-lo. Si falta prova, mantenir pending. Conservar geo, materials i identificadors. No donar per completa l’oferta institucional a partir d’aquesta classificació.

[Administracions educatives d’Espanya](https://educagob.educacionfpydeportes.gob.es/comunidad-educativa/administraciones-educativas.html) · revisar conjuntament Ceuta i Melilla, de gestió ministerial. Catalunya i les altres comunitats tenen administració autonòmica. La [KMK](https://www.kmk.org/bildungsministerkonferenz/bildungsthemen/allgemeinbildende-schulen.html) confirma la competència escolar dels 16 Länder. Per a cada paquet, comprovar la normativa concreta de l’etapa.

1. Reprendre next alternant Espanya i la resta del món. Després d’ES-GA i DE, recórrer cada cua per codi en ordre circular, incloent-hi l’àmbit estatal, Ceuta i Melilla. Dins de cada àmbit seguir stages i després els codis oficials d’itinerari i l’ordre dels cursos. Desar el punt exacte de represa a cada lot.
2. A inventories, per territori i etapa, registrar la font oficial de l’oferta, data de consulta, vigència, institucions, itineraris, modalitats, titulacions i tots els cursos esperats amb els identificadors publicats corresponents. Si cal, enllaçar fitxers per territori. Distingir obligatorietat, opcions, matèries, mòduls, hores, dates i períodes. Documentar també ensenyaments locals sense equivalència. Un total desconegut queda pendent.
3. Estats possibles pending, partial, blocked, verified i not_applicable. Justificar els dos darrers amb fonts. Registrar cada bloqueig amb motiu i revisió prevista, avançar i reintentar-lo a cada volta. Actualitzar packCourses i comprovar diferències amb geo, índex, paquets i oferta oficial a cada lot. Verificar per identificador els absents, duplicats i cursos incomplets. Només tancar un territori quan totes les etapes i subdivisions estiguin justificades i sense pendents.
4. blockedRegionCodes conserva 95 codis amb prefix de DK, FI, MA, PH i RO. WorldTerritoryCatalogue.loadFromJson descarta els codis amb guionet. Corregir i provar la normalització abans d’atribuir cobertura regional a aquestes entrades. No duplicar el prefix.

## 2026-12-26 · Lot 4 · ES-GA i DE

21 entrades i 78 relacions noves. 13 paquets, 116 cursos i 1.038 relacions. Inventaris parcials, sense declarar cap territori complet.

- ES-GA · [Decret 150/2022, art. 9 i annex II](https://politicasocial.xunta.gal/sites/default/files/arquivos/normativa/decreto_150_2022_cas.pdf#page=10). 6 de 6 franges anuals dels dos cicles, amb les tres àrees comunes del cicle. No s’ha deduït cap seqüència anual de continguts ni repartit el mínim de 25 hores setmanals del segon cicle. A coverage.json consten el [calendari 2026/27 dels centres amb finançament públic](https://www.xunta.gal/dog/Publicados/2026/20260615/AnuncioG0761-050626-0001_es.html) i separadament la [resolució específica de les escoles 0–3 de l’AGASS](https://politicasocial.xunta.gal/sites/default/files/arquivos/xeral/2026-agass-dog_gal.pdf#page=5). Dates d’avaluació parcial de centre. Pendents les variants locals i la resta d’etapes.
- DE · [KMK, 13.12.2019, pàg. 10–11](https://www.kmk.org/fileadmin/Dateien/pdf/Bildung/BeruflicheBildung/rlp/Fachinformatiker_19-12-13_EL.pdf). 15 de 15 cursos dels cinc itineraris del document, amb els dos primers anys comuns i tercer diferenciat. 320 + 280 + 280 = 880 unitats lectives orientatives per itinerari. Es conserven al nom del camp formatiu sense convertir-les en hores de rellotge. Pendents la formació en empresa, les matèries generals, altres professions i la concreció de cada Land.

Validació de geo, índex, etapes, IDs, fonts HTTPS, matèries i inventaris. Sense coincidències locals a territories.json. Continuen bloquejats els 95 codis amb prefix. Revisar a la següent volta. Actions 51947877126 correcte a ef6d62e, sense execució a fe772cb. Canvi de dades amb compilació APK omesa. Proves Android pendents.

Següents àmbits ES-IB i DE-BB, començant per l’inventari d’infantil de cada administració.

## 2026-12-26 · Lot 5 · ES-IB i DE-BB

19 entrades i 136 relacions noves. 15 paquets, 135 entrades i 1.174 relacions. Els quatre plans de referència tenen tots els identificadors previstos. Inventaris territorials parcials.

- ES-IB · [Infantil](https://www.caib.es/webgoib/documents/81190/1409116/Decret%2Bordenaci%C3%B3%2Bi%2Bcurr%C3%ADculum%2BEI.pdf/42fb8f57-0b64-ba84-7bf2-6157157b8d5c?t=1755587022612) i [primària](https://www.caib.es/webgoib/documents/81190/1409116/Decret%2Bordenaci%C3%B3%2Bi%2Bcurr%C3%ADculum%2BEP.pdf/e4029fa8-1518-433f-649b-6a3ccfb06f92). Sis franges d’edat amb àrees comunes per cicle i sis cursos ordinaris. Valors a cinquè o sisè segons el centre. [Horari](https://www.caib.es/sites/lomloe/f/522754) de 50 hores setmanals sumant els dos cursos de cada cicle, inclosos esplai i lliure disposició. [Calendari](https://www.caib.es/sites/planificacioicentres/f/549994) de 176 dies lectius amb adaptació local a infantil. Pendents centres integrats de música, variants locals i altres etapes.
- DE-BB · [Bildungsplan](https://mbjs.brandenburg.de/sixcms/media.php/102/bildungsplan.pdf) transversal amb deu àmbits en una entrada. [Grundschule, § 7](https://bravors.brandenburg.de/verordnungen/gv) amb sis cursos i oferta per parelles, inclòs el sorab segons centre. [Annex 1](https://bravors.brandenburg.de/fm/68/GVBl_II_01_2017_Anlage_1.pdf) amb 42, 51 i 62 unitats agregades, sense repartir entre cursos. [Calendari escolar](https://bravors.brandenburg.de/sixcms/media.php/66/VV-Schulbetrieb-Anlage-1-2025.pdf) només de primària en aquest lot. Pendents FLEX, programes bilingües i altres etapes.

Calendaris i horaris agrupats a coverage.json sense modificar el curs actiu. Comprovats geo, índex, base ES/FR, identificadors, totals, etapes i matèries. Persistència dels 95 codis bloquejats a revisar a la propera volta. Actions 51947877126 correcte a ef6d62e, sense execució a 11dfc9c. Flux amb APK omès per dades, proves Android pendents.

Següents àmbits ES-MC (Regió de Múrcia) i DE-BE (Berlín). Començar per infantil ordinària, primer nivell pendent de cada administració.

## 2026-12-26 · Lot 6 · ES-MC i DE-BE

37 entrades i 288 relacions incloses les alternatives. 17 paquets, 172 entrades i 1.462 relacions. Cap ID pendent dins dels plans delimitats en aquest lot. Inventaris territorials parcials.

- ES-MC · [Infantil](https://www.carm.es/web/Blob?ARCHIVO=2022-5585.pdf&CAMPOCLAVE=IDARCHIVO&CAMPOIMAGEN=ARCHIVO&IDTIPO=60&RASTRO=c792%24m3993%2C21258&TABLA=ARCHIVOS&VALORCLAVE=189853) amb sis franges anuals de dos cicles i [primària](https://www.carm.es/web/descarga?ALIAS=ARCH&ARCHIVO=Decreto+209-2022+Educacion+Primaria.pdf&IDCONTENIDO=180807&IDTIPO=60&RASTRO=c77%24m22725%2C22740%2C17798%2C3993%2C21259) amb sis cursos ordinaris. 22,5 h setmanals més 2,5 d’esbarjo. Les substitucions excepcionals de segona llengua a 5è i 6è no sumen hores. [Calendari](https://borm.es/services/anuncio/ano/2026/numero/2748/pdf?id=843430) amb final diferenciat de primer cicle de titularitat autonòmica. Pendents excepcions municipals, variants lingüístiques i altres etapes.
- DE-BE · [BBP 2026](https://www.berlin.de/sen/jugend/familie-und-kinder/kindertagesbetreuung/bbp.pdf?ts=1780394197) transversal amb set àmbits. [Primària](https://www.berlin.de/sen/bildung/schule/bildungswege/grundschule/wochenstundentafel-2019.pdf?ts=1702425645) ordinària i dues variants alemany-turc segons primera llengua. [SESB](https://www.berlin.de/sen/bildung/schule/besondere-schulangebote/staatliche-europaschule/anlage-6-sesb-stundentafel-primarstufe.pdf?ts=1732201711) amb repartiment orientatiu dels blocs de primer i segon. 4 × 6 entrades de primària. [Calendari](https://www.berlin.de/sen/bjf/service/kalender/ferien/ferienordnung-des-landes-berlin-2024_2025-bis-2029_2030.pdf) general escolar, sense extrapolació a Kita. Pendents les parelles lingüístiques, les concrecions de centre i la resta d’etapes.

Hores setmanals a les etiquetes i a coverage.json sense convertir a hores anuals. Validats totals, geo, base ES/FR, índex, etapes, IDs, URL HTTPS i matèries. Persistència dels 95 codis bloquejats, revisar a la següent volta. Actions 51947877126 correcte a ef6d62e, sense execució a ac52d99. Flux amb APK omès per dades, proves Android pendents.

Següents àmbits ES-MD i DE-BW. Començar per infantil ordinària i revisar madrid-primaria abans d’ampliar l’etapa següent.

## 2026-12-26 · Lot 7 · ES-MD i DE-BW

24 entrades i 279 relacions amb àrees, blocs, matèries i alternatives. Total de 19 paquets, 196 entrades i 1.741 relacions. Cap ID absent dins dels plans delimitats del lot. Tots dos territoris continuen parcials.

- ES-MD · [Infantil](https://www.comunidad.madrid/transparencia/sites/default/files/5-decreto_educ_infantil-bocm.pdf) amb sis franges anuals dels dos cicles. La llengua estrangera és un bloc de l’àrea III. [Primària](https://www.comunidad.madrid/transparencia/colegios-publicos-educacion-infantil-y-primaria) amb els sis IDs existents, sense duplicar-los. [ESO](https://www.comunidad.madrid/educacion/educacion-secundaria-obligatoria-comunidad-madrid) amb tres cursos inicials, cinc opcions de quart i dos cursos de [diversificació](https://www.comunidad.madrid/sites/default/files/aud/educacion/2023-02-07_orden_diversificacion.pdf). 30 hores setmanals per selecció. A quart cal escollir tres matèries d’opció diferents, una optativa i una sola modalitat de matemàtiques, B obligatòria a la científica. [Ordre del calendari](https://bocm.es/boletin/CM_Orden_BOCM/2026/06/04/BOCM-20260604-13.PDF), apartat 2.2.1, final lectiu el 30 de juliol de 2027 per als centres indicats. Pendents agrupacions per àmbits, variants bilingües, optatives locals, horaris de primària i altres etapes.
- DE-BW · [Orientierungsplan](https://km.baden-wuerttemberg.de/fileadmin/redaktion/m-km/intern/PDF/Dateien/Fr%C3%BChkindliche_Bildung/2025-07-14-Orientierungsplan_f%C3%BCr_Bildung_und_Erziehung_in_baden-w%C3%BCrttembergischen_Kin-dertageseinrichtungen_und_Kindertagespflege.pdf) transversal amb vuit camps. [Grundschule](https://km.baden-wuerttemberg.de/fileadmin/redaktion/m-km/intern/PDF/Publikationen/Grundschule/2025_Elterninfo_zum_Schulanfang_2026_bf.pdf) amb primer i segon comuns, tercer i quart amb francès a l’Oberrhein o anglès a la resta. [VKL](https://www.baden-wuerttemberg.de/index.php?dl=1&eID=dumpFile&fn=GBl._2025_Nr._114_vom_01.12.2025-signed.pdf&r=456193&t=r&token=2c59d8eb13689eeefd74cf0a3969899abcd4a65d) transversal de primària, 17–20 unitats docents setmanals de professorat, sense conversió a hores individuals. [Vacances](https://km.baden-wuerttemberg.de/de/service/ferien?highlight=Feiertage) a coverage.json. Pendents horaris locals, programes bilingües, Juniorklassen, Schulkindergärten i altres etapes.

Validats geo, índex, base ES/FR, identificadors, noms, matèries, enllaços HTTPS i totals setmanals de l’ESO. Revisar els 95 codis bloquejats a la següent volta. Actions 51947877126 correcte a ef6d62e, sense execució a 8947a63. Flux amb APK omès per dades, proves Android pendents.

Següents àmbits ES-ML (Melilla, normativa específica del Ministeri) i DE-BY (Baviera). Iniciar l’inventari d’infantil ordinària des del primer nivell.

## 2026-12-26 · Lot 8 · ES-ML i DE-BY

35 entrades i 311 relacions amb àrees, matèries i alternatives. Total de 21 paquets, 231 entrades i 2.052 relacions. Cap ID absent dels plans delimitats en aquest lot. Inventaris territorials parcials.

- ES-ML · Àmbit de gestió del Ministeri. [Infantil](https://www.boe.es/diario_boe/txt.php?id=BOE-A-2022-10958) amb sis franges anuals de dos cicles. [Primària](https://www.boe.es/buscar/act.php?id=BOE-A-2022-12066) amb sis cursos i 50 hores setmanals agregades per parella, inclosos esbarjo i lliure disposició. Valors només a sisè. [ESO](https://www.boe.es/buscar/act.php?id=BOE-A-2022-13172) amb quatre cursos i dos de diversificació. Annexos IV i V, 30 hores setmanals inclosa la lliure disposició. A quart triar tres matèries de deu i una optativa sense duplicar llengua. Pendent confirmar el calendari provincial 2026/27 a la propera volta, les ofertes de centre i la resta d’etapes. No s’han reutilitzat dates de 2025/26.
- DE-BY · [AVBayKiBiG](https://www.gesetze-bayern.de/Content/Document/BayAVKiBiG/true) §§ 4–13 en una entrada transversal. [GrSO](https://www.gesetze-bayern.de/Content/Document/BayVSO-ANL_1) amb quatre cursos ordinaris i quatre per cadascun dels [perfils bilingües](https://www.km.bayern.de/lernen/schularten/grundschule/schulprofile-und-programme). L’ensenyament bilingüe s’integra en matèries del pla comú. Francès addicional a tercer i quart. [Deutschklassen](https://www.gesetze-bayern.de/Content/Document/BayVSO/true) amb un mateix horari de referència per als nivells 1–4, 31 unitats més 5–8 de pràctica, sense pressuposar quatre anys de permanència. [Vacances](https://www.km.bayern.de/termine/ferien-und-feiertage) a coverage.json. Pendents Flexible Grundschule, música ampliada, concrecions locals i altres etapes.

Verificats geo, índex, base ES/FR, identificadors, noms, matèries, URL HTTPS i totals de primària i ESO de Melilla. Revisar els 95 codis bloquejats a la següent volta. Actions 51947877126 correcte a ef6d62e, sense execució a fe6bb5d. Flux amb APK omès per dades, proves Android pendents.

Següents àmbits ES-NC (Navarra) i DE-HB (Bremen). Iniciar l’inventari d’infantil ordinària des del primer nivell i distingir els models lingüístics.

## 2026-12-26 · Lot 9 · Navarra i Bremen

71 entrades noves i 692 relacions amb matèries. En total, 302 entrades i 2.744 relacions als paquets. Els recomptes inclouen variants de curs i plans transversals. L’oferta total de tots dos territoris continua oberta.

- ES-NC · [Infantil](https://www.lexnavarra.navarra.es/detalle.asp?d=1&r=55042) amb 3 trams comuns i 9 entrades de segon cicle G, A i D. [Primària](https://www.lexnavarra.navarra.es/detalle.asp?r=54955) amb 54 entrades, sis cursos per cadascuna de les nou combinacions de l’annex I. Les opcions A i B de segona llengua requereixen autorització i són diferents dels [models lingüístics](https://www.educacion.navarra.es/en/web/dpto/modelos-linguisticos). El model B té 3 i 6 identificadors provisionals pendents de confirmar per centre. Falten també l’annex II, les jornades específiques i altres etapes. [Calendari](https://www.educacion.navarra.es/web/dpto/calendario-escolar) per intervals a coverage.json.
- DE-HB · [Kita](https://www.bildung.bremen.de/sixcms/media.php/13/11118-Erlass%20003-2025%20BP%200-10%20Jahre.pdf) amb un pla transversal d’implantació progressiva i [Grundschule](https://www.transparenz.bremen.de/sixcms/detail.php?gsid=bremen2014_tp.c.175316.de&template=00_html_to_pdf_d) amb quatre cursos. Cap identificador pendent en aquests dos plans. Anglès des de tercer. Les 96 unitats setmanals sumen els quatre cursos. Distribució per centre, perfils locals i altres etapes pendents. [Vacances](https://www.bildung.bremen.de/ferientermine-3404) al registre.

Contrastats els identificadors previstos i integrats, l’índex, la base ES/FR, les matèries, els 28 períodes de cada variant de primària navarresa i els codis geogràfics. Persisteixen 95 codis bloquejats. Actions 51947877126 correcte a ef6d62e, sense execució a 42f8a0f. Flux amb APK omès per dades, proves Android pendents.

Següents àmbits ES-PV (País Basc) i DE-HE (Hessen). Iniciar l’inventari d’infantil ordinària des del primer nivell a les autoritats educatives respectives.

## 2026-12-26 · Lot 10 · País Basc i Hessen

26 entrades noves i 253 relacions amb matèries. Els 25 paquets sumen 328 entrades i 2.997 relacions. Els totals territorials continuen oberts.

- ES-PV · [Decret 75/2023](https://www.euskadi.eus/bopv2/datos/2023/06/2302727a.pdf) amb sis trams d’infantil. [Decret 77/2023](https://www.euskadi.eus/bopv2/datos/2023/06/2302729a.pdf) amb sis cursos de primària per àrees i cinc entrades d’ESO, diferenciant les matemàtiques A i B de quart. A quart triar tres matèries de deu i almenys una optativa. Annex VI per cicles a primària i per cursos a ESO. Les hores de referència no són assignacions universals. [Calendari públic d’infantil i primària](https://www2.irekia.euskadi.eus/contenidos/informacion/cee_organizacioncentros_calend/es_def/adjuntos/2026_2027/Resolucion-calendario-Primaria-2026_27-cast-.pdf) i [ESO](https://sede.euskadi.eus/contenidos/informacion/cee_organizacioncentros_calend/es_def/adjuntos/2026_2027/Egutegiaren-ebazpena-BH-2026-2027-CAST-_Lanbide-Heziketa-sartuta.pdf) amb límits, no dates fixes de centre. Pendents 12 entrades per àmbits a primària i 4 de diversificació a ESO, projectes lingüístics, optatives locals i altres etapes.
- DE-HE · [BEP](https://bep.hessen.de/sites/bep.hessen.de/files/2022-11/BEP_2019_Web.pdf) transversal de Kita amb 15 àrees, quatre cursos del [pla regional](https://kultus.hessen.de/schulsystem/schulformen-und-bildungsgaenge/grundschule/grundschule/unterricht-grundschule) amb llengua estrangera des de tercer i quatre de la [Limesschule Wehrheim](https://www.limesschule.de/wp-content/uploads/2026/01/Info-EA-Pakt-fuer-den-Ganztag-Januar-2026.pdf) amb 22, 23, 27 i 27 períodes setmanals. El matí és comú a les dues modalitats de jornada. [Vacances](https://kultus.hessen.de//schulsystem/ferien/ferientermine) i quatre dies mòbils. Cap identificador pendent dels tres plans llistats. Cal contrastar la distribució horària del Land, altres centres, perfils i etapes.

Verificats els tres totals de 50 de primària per cicle i els quatre de 30 d’ESO, horaris de Wehrheim, geo, índex, base ES/FR, identificadors, duplicats, matèries i fonts HTTPS. Persisteixen 95 codis bloquejats. Actions 51947877126 correcte a ef6d62e, sense execució a b18ecf3. Flux amb APK omès per dades, proves Android pendents.

Següents àmbits ES-RI (La Rioja) i DE-HH (Hamburg). Iniciar l’inventari d’infantil ordinària des del primer nivell a les autoritats educatives respectives.

## 2026-12-26 · Lot 11 · La Rioja i Hamburg

25 entrades noves i 195 relacions amb matèries. Els 27 paquets sumen 353 entrades i 3.192 relacions. Els totals territorials continuen oberts.

- ES-RI · [Infantil](https://www.larioja.org/larioja-client/cm/edu-orden-academica/images?idMmedia=1413513) amb sis trams. Annex V, repartiment orientatiu al segon cicle excepte l’hora de Religió o Educació Emocional i per a la Creativitat. [Primària](https://www.larioja.org/larioja-client/cm/edu-orden-academica/images?idMmedia=1417812) amb sis cursos ordinaris. Annex IV, pàgina 200, teatre a primer i segon, projectes des de tercer, valors i tutoria a cinquè i sisè. [Instruccions 2026/27](https://web.larioja.org/bor-portada/boranuncio?n=40196640-8-HTML-577030-X) i [calendari](https://www.larioja.org/larioja-client/cm/edu-orden-academica/tkContent?idContent=1763689&locale=es) amb [vacances](https://actualidad.larioja.org/noticia?n=not-el-proximo-curso-escolar-2026-2027-comenzara-en-la-rioja-el-9-de-septiembre-y-finalizara-el-22). Pendents quatre variants de projectes en segona llengua de tercer a sisè, centres, modalitats plurilingües, calendari de primer cicle i etapes posteriors.
- DE-HH · [Kita](https://dokumente.hamburg.de/resource/blob/1000044/3879c90cfad81ebb9e262586ab6c92bf/bildungsleitlinien-barrierefrei-data.pdf) i [Vorschulklasse](https://dokumente.hamburg.de/resource/blob/253666/62a48a7a93d95a207883b196e3244951/bildungsprogramm-vorschule-data.pdf) amb un pla transversal cadascuna. Quatre nivells de [Grundschule](https://www.hamburg.de/resource/blob/136184/69ad10852d90527097c7cc28fafd894b/apo-grundstgy-data.pdf) amb distribució de matèries segons centre. Annexos 2–3, mínims conjunts dels quatre cursos. Quatre cursos de [Ganztagsschule an der Elbe](https://gtselbe.hamburg.de/?page_id=90) i tres de [Schule Mittlerer Landweg](https://schule-mittlerer-landweg.hamburg.de/aus-unserem-schulleben/die-stundentafel/). Segon pendent perquè la casella de matemàtiques indica 56 i la suma declarada és 25. Revisar a la propera volta. [Vacances](https://www.hamburg.de/contentblob/16842556/5bc131bdd36a604f67b361d21f7df37e/data/ferienordnung-hamburg-2024-2030.pdf) al registre. Falten altres centres, perfils i etapes.

Verificats els nou horaris de 22,5 h més pati de La Rioja, els set de 25 períodes curriculars dels centres d’Hamburg i el total regional de 100 unitats de 45 minuts acumulades per setmana entre els quatre nivells. Contrastats geo, base ES/FR, índex, matèries, URL HTTPS, duplicats i inventaris. Persisteixen 95 codis bloquejats. Actions 51947877126 correcte a ef6d62e, sense execució a 43a4a89. Flux amb APK omès per dades, proves Android pendents.

Següents àmbits ES-VC (Comunitat Valenciana) i DE-MV (Mecklenburg-Vorpommern). Iniciar l’inventari d’infantil ordinària des del primer nivell a les autoritats educatives respectives.

## 2026-12-26 · Lot 12 · Comunitat Valenciana, Mecklenburg-Vorpommern i revisió d’Hamburg

53 entrades noves i 615 relacions amb matèries. Els 30 paquets sumen 406 entrades i 3.807 relacions. Cap territori tancat.

- ES-VC · Sis trams d’[infantil, Decret 100/2022](https://anpecomunidadvalenciana.es/openFile.php?link=notices%2Fatt%2F4%2F2022_7571_curriculo_infantil_comunidad_valenciana__t1660125944_4_1.pdf) i sis cursos de [primària, Decret 96/2026](https://anpecomunidadvalenciana.es/openFile.php?link=notices%2Fatt%2F4%2F2026_21223_decret_96-2026_primaria_t1782373151_4_1.pdf), DOGV 10391, pàg. 65–67. Horari vigent a partir de 2026/27, 1.350 minuts per setmana sense pati. [Calendari](https://anpecomunidadvalenciana.es/openFile.php?link=notices%2Fatt%2F4%2F2026_20810_calendarioescolar_26-27_t1781767874_4_2.pdf) del 09/09/2026 al 18/06/2027. S’han consultat còpies dels documents oficials publicades per ANPE perquè el DOGV directe no responia. El registre conserva també les referències del DOGV. [UV, Enginyeria Informàtica](https://www.uv.es/uvweb/grau-enginyeria-informatica/ca/estudia/pla-estudis/pla-estudis/grau-enginyeria-informatica-1285930652402/Titulacio.html?id=1285847366789&p2=2&plantilla=GRAU_Eng_Informatica%2FPage%2FTPGDetaill) amb quatre cursos previs i 46 codis contrastats, sense duplicar-los. Cap curs pendent dels plans llistats. Falten projectes lingüístics, centres, altres etapes i titulacions.
- DE-MV · [Kita](https://www.bildung-mv.de/export/sites/bildungsserver/.galleries/dokumente/kita/Bildungskonzeption_2025.pdf) transversal i [StdTafVO §§ 6, 8, 10–13, 15–16](https://www.regierung-mv.de/serviceassistent/download?id=1671683). Deu entrades de primària i 29 de secundària. A Grundschule, 43 + 0,5 períodes per al primer bloc i 54 per al segon. No repartir automàticament per any. Orientació 5–6, Gymnasium, música, esport, integrada i suport educatiu segons pla. El desè voluntari depèn del centre. Resten 8 de 37 entrades de secundària llistades, quatre de Regionale Schule (revisar AWT, la fila no suma el total imprès) i quatre de Kooperative Gesamtschule segons la via. Tres nivells de Berufsbildungsstufe pendents de correspondència, a banda. [Vacances](https://www.regierung-mv.de/serviceassistent/download?id=1681582) al registre. No avançar a este curs la [reforma de l’1 d’agost de 2027](https://mecklenburg-vorpommern.de/sites/default/files/2026-10/2.AK_Mitteilungsblatt_8_2026.pdf). Falten altres etapes, perfils i institucions.
- DE-HH · [Schule Mittlerer Landweg](https://schule-mittlerer-landweg.hamburg.de/aus-unserem-schulleben/die-stundentafel/) mostra 6 períodes de matemàtiques a segon. Total 25. Publicat hh-ml-2 en un paquet nou per preservar l’actiu. Quatre de quatre nivells del centre.

Verificats índex, base ES/FR, horaris, geo, inventaris, duplicats, identificadors i URL HTTPS. Continuen els 95 codis bloquejats. Actions 51947877126 correcte a ef6d62e, sense execució a 76c052c. Flux amb APK omès per dades, proves Android pendents.

Següents àmbits ES (retorn circular a l’àmbit estatal, infantil de primer cicle des de 0 anys, contrastar mínims i base abans d’afegir) i DE-NI (Niedersachsen, inventari de Kita des del primer grup).

## 2026-12-27 · Lot 13 · ES i DE-NI

60 entrades noves i 570 relacions. Els 34 paquets sumen 466 entrades i 4.377 relacions. Les subdivisions continuen al registre. El nou filtre s’ha aplicat als paquets del lot, sense retirar-ne cap d’anterior.

- ES · [Infantil](https://www.boe.es/buscar/act.php?id=BOE-A-2022-1654) amb sis trams, orientacions al primer cicle i mínims al segon. Inventariats els cinc blocs de primària i ESO de la base sense prorratejar hores, així com les deu entrades de [batxillerat](https://www.boe.es/eli/es/rd/2022/04/05/243/con). Pendents les opcions de General, les vies de tres anys i l’oferta de centre.
- ES · Informàtica i Comunicacions, gestió directa del MEFD. Dos cursos de [SMR](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-13179) i sis d’[ASIR, DAM i DAW](https://www.boe.es/buscar/doc.php?id=BOE-A-2024-13181), 2.000 hores per cicle. Hores anuals, seqüenciació i mòduls susceptibles d’oferta bilingüe. Cal concretar optatives, centres i altres famílies.
- ES · [RD 207/2025](https://www.boe.es/buscar/doc.php?id=BOE-A-2025-6797), annex I.3. Integrats 14 de 14 certificats de grau C d’aquest apartat, 56 relacions amb mòduls inclosa PRL 1782. Durades totals orientatives. Les hores de mòdul corresponen al Ministeri, contrastades amb l’annex II i les ordres dels cicles. Els graus A i B i les convocatòries resten pendents. [Repertori anterior](https://todofp.es/dam/jcr%3A8f2a81fd-baa8-4e46-b4c5-e92c08103c4f/repertoriocertificadoprofesionales.pdf) amb 11 de 23 plans IFC preexistents. Verificar la transició dels 12 restants abans de publicar. IFCT0610 continua amb 650 h sumades i 680 declarades.
- DE-NI · [Orientierungsplan](https://www.mk.niedersachsen.de/download/4491/Orientierungsplan_fuer_Bildung_und_Erziehung_im_Elementarbereich_niedersaechsischer_Tageseinrichtungen_fuer_Kinder_mit_den_Handlungsempfehlungen_fuer_Kinder_unter_3_Jahren_und_den_Handlungsempfehlungen_Sprachbildung_und_Sprachfoerderung.pdf) amb U3 i etapa elemental. [Grundschule](https://www.mk.niedersachsen.de/download/208883/Grundsatzerlass_Die_Arbeit_in_der_Grundschule.pdf) amb 4 de 4 cursos ordinaris, 22, 23, 26 i 26 períodes. Quatre distribucions de l’annex 2 pendents de concreció per centre. [Gymnasium](https://www.mk.niedersachsen.de/download/98074/Erlass_Die_Arbeit_in_den_Schuljahrgaengen_5_bis_10_des_Gymnasiums_v._01.082025.pdf) amb 26 entrades dels dos horaris i perfils des del curs on es diferencien. [Vacances](https://www.mk.niedersachsen.de/download/190058/Ferienuebersicht_2024_bis_2030.pdf) al registre. Les dues taules de [Hauptschule](https://www.mk.niedersachsen.de/download/231455/Die_Arbeit_in_der_Hauptschule_RdErl._d.MK_vom_18.08.2026.pdf) canvien l’1 d’agost de 2027. Queden 12 entrades pendents de contrastar amb els horaris del curs vigent, altres centres i etapes.

Verificats els totals dels cicles, certificats i horaris, elegibilitat de DE-NI, geo, índex, base ES/FR, inventaris, duplicats, identificadors i URL HTTPS. Persisteixen 95 codis bloquejats. Actions 51947877126 correcte a ef6d62e, sense execució a 9ff7b9c. Flux amb APK omès per dades, proves Android pendents.

Següents àmbits ES-AN (Andalusia, infantil des de 0 anys i reconciliar els deu cursos escolars existents) i DE-NW (Nordrhein-Westfalen, Kita des del primer grup). Aplicar el filtre territorial abans d’indexar.


## 2026-12-27 · Lot 14 · ES-AN i DE-NW

119 entrades i 1.421 relacions noves. Índex de 36 paquets amb 585 entrades i 5.798 relacions. Normativa pròpia acreditada als dos territoris. Cap alta provincial per diferències de calendari. Inventaris parcials, amb 0 identificadors pendents dels plans enumerats en aquest lot. Totals territorials desconeguts.

- Andalusia, 37 altes. [Infantil](https://www.juntadeandalucia.es/boja/2023/90/1) 6 trams dels dos cicles de 0 a 6 anys. [Primària](https://www.juntadeandalucia.es/boja/2023/104/39) 6 i [ESO](https://www.juntadeandalucia.es/boja/2023/104/36) 4 ordinaris preservats, més 2 cursos de diversificació curricular. [Batxillerat](https://www.juntadeandalucia.es/boja/2023/104/37) 10 ordinaris, 15 del fraccionament de l’art. 47 i 4 del Diploma Internacional. [Annex I](https://blogsaverroes.juntadeandalucia.es/orientacionacebuche/files/2023/06/Orden-de-30-de-mayo-de-2023-curr%C3%ADculo-BACH-Andaluc%C3%ADa.pdf) amb sessions setmanals, alternatives i mínims del BI. El fraccionament depèn de la tria de l’alumne. Calendaris de Cadis, Almeria i Jaén amb fonts a l’inventari d’infantil, només per a les etapes indicades. Falten la resta de calendaris, oferta de centres, Bachibac de 1r, simultaneïtat i adults.
- Nordrhein-Westfalen, 82 altes. [Kita](https://www.mkjfgfi.nrw/sites/default/files/documents/bildungsgrundsaetze_161219.pdf) 1 marc transversal amb 10 àrees. Grundschule 4 cursos, [taula nova](https://bass.schule.nrw/6181.htm) per a 1r i 2n i [anterior](https://bass.schul-welt.de/pdf/6181.pdf) per a 3r i 4t el 2026/27. [Vacances escolars](https://bass.schul-welt.de/pdf/19662.pdf) a primària. [Sekundarstufe I](https://bass.schule.nrw/12691.htm) 77 entrades dels annexos 1–9, inclosos 2a, 3a i 3b. Hores per blocs a l’inventari, distribució anual a càrrec dels centres. Pendents els perfils de llengües, Hauptschule 10 A/B, centres, itineraris especials i secundària superior.

Cal inventariar FP, certificats, graus i màsters dels dos territoris. Contrastats els codis geo, la base ES/FR, l’índex, els inventaris, les URL HTTPS i els duplicats. Continuen bloquejats 95 codis. Actions 51947877126 correcte a ef6d62e, cap execució a f415542. Flux Android amb APK omès per canvi de dades.

Següents àmbits ES-AR (Aragó, infantil de 0 anys) i DE-RP (Rheinland-Pfalz, Kita des del primer grup). Verificar abans la normativa i els materials existents.


## 2026-12-27 · Lot 15 · ES-AR i DE-RP

62 entrades noves i 620 relacions amb matèries i àmbits. 38 paquets, 647 entrades i 6.418 relacions. Normativa regional pròpia als dos territoris. Els recomptes només cobreixen els plans enumerats, amb totals territorials desconeguts.

- Aragó. [Infantil](https://educa.aragon.es/documents/20126/2730279/Orden%2BECD%2B853%2B2022%2Bde%2B13%2Bde%2Bjunio%2B%28BOA%2B17%2Bde%2Bjunio%29.pdf/a0b464d6-97e9-92cc-a4a4-b01d1c895836?disableGlobalInfoCollect=false&t=1658906295606) 6 de 6 trams, 25 hores amb descansos al segon cicle. [Primària](https://educa.aragon.es/documents/20126/4654798/Orden%2Bmodif.%2Bcurr.%2BPRIMARIA%2B-BOA%2B7-8-24.pdf/5cbfce38-dc34-69f7-059d-1f1fbc275cc7?t=1724059128587) 32 de 38 entrades previstes. Sis cursos comuns, 12 de llengües pròpies, 12 amb francès o alemany com a segona llengua del programa bilingüe i 2 de segona llengua voluntària. [Annex III](https://educa.aragon.es/documents/20126/2789386/%5B03%5D%2BAnexo%2BIII%2BHorario.pdf/51fc3c7b-49ba-c680-f266-283f0f92be0d?t=1661506541323) amb 1.200 minuts de referència més 150 d’autonomia, incloent-hi els programes. No sumar els màxims. [Calendari](https://educa.aragon.es/documents/20126/2820569/Calendario%2BEscolar%2B2026-2027%2B-%2BEducaragon.pdf/50447fc8-06ec-56ce-0fb0-3906719f4b18) del 8 de setembre de 2026 al 18 de juny de 2027, amb abast i vacances al registre. Reprendre 1r bilingüe anglès, sis pendents de concretar per centre. Falten combinacions, ESO i batxillerat.
- Renània-Palatinat. [Kita](https://kinderrechte.rlp.de/fileadmin/kinderrechte/Programme_und_Projekte/Projekt_Schlaglicht/Broschuere_Bildungs-_und_Erziehungsempfehlungen.pdf) un marc de 11 àmbits. [Grundschule](https://bildung.rlp.de/fileadmin/user_upload/grundschule.bildung.rlp.de/Rechtsgrundlagen/Verwaltungsvorschrift_Unterrichtsorganisation_in_der_Grundschule-2024.pdf) 4 de 4 cursos, 950, 1.050, 1.200 i 1.200 minuts setmanals. [Transició](https://bildung.rlp.de/grundschule/fortbildung-und-beratung/fremdsprachen/faqs-1) de llengües amb 100 minuts a tercer i 50 integrats a quart. [Vacances](https://bm.rlp.de/service/ferientermine/seite) a l’inventari. [Realschule plus](https://bildung.rlp.de/fileadmin/user_upload/realschuleplus.bildung.rlp.de/Service/Rechtliche_Grundlagen/VV_Stundentafel_RS_plus.pdf) 19 de 25 entrades, amb tronc comú, orientació, francès i tres opcions aplicades. Els blocs horaris no fixen la distribució anual de centre. Sis cursos de [perfil informàtic](https://bildung.rlp.de/informatik/projekte-und-themen/ips/unterrichtsorganisation) pendents des de Klasse 5 per confirmar la implantació. Falten combinacions, Gymnasium, IGS i secundària superior.

Pendent inventariar FP, certificats, graus i màsters als dos territoris. Validats horaris de primària, geo, base ES/FR, índex, inventaris, duplicats i enllaços HTTPS. Es mantenen 95 codis bloquejats. Sense execució d’Actions a a113ca2. S’omet el flux amb APK per canvi exclusiu de dades, proves Android pendents.

Següents àmbits ES-AS (Astúries, infantil des de 0 anys) i DE-SH (Schleswig-Holstein, Kita des del primer grup). Contrastar normativa i oferta vigent abans d’indexar.


## 2026-12-27 · Lot 16 · ES-AS i DE-SH

69 entrades i 731 relacions noves. Índex de 40 paquets amb 716 entrades i 7.149 relacions. Normativa pròpia acreditada als dos territoris. Els recomptes són dels plans inventariats i els totals territorials continuen oberts.

- Astúries, 31 de 31. [Infantil](https://www.educastur.es/documents/34868/38805/2022-08-con-sis-curriculo-infantil.pdf/91c446e5-8f7e-9847-00a2-adeb710561ce?t=1659971269149) amb 6 trams i 25 hores al segon cicle, inclosos els esbarjos. [Primària](https://www.educastur.es/documents/34868/907664/2023-02-LOMLOE-curriculo-educacion-primaria.pdf/0b63eb99-293e-acab-e7d9-e93453b68dc4?t=1676375306469&version=3.0) amb 18 entrades per les alternatives d’asturià, eonaviego i cultura asturiana. [Annex IV](https://www.asturias.es/documents/217090/1380560/2022%2B05%2B05%2Bhorario%2Beducacion%2Bprimaria%2B%28pdf%29.pdf/b1bf19bc-f7b3-64f1-2f68-e012faaaa63e?t=1651751438680) amb 45 hores setmanals més 5 d’esbarjo sumant els dos cursos de cada cicle. Valors només a sisè. [ESO](https://www.educastur.es/documents/34868/38871/2024-02-pub-curriculo-LOMLOE-ESO-llingua-ast.pdf/703cc2ce-d46e-4b6e-41e8-dc3761217c81?t=1708524226682) amb 7 entrades, incloses Matemàtiques A i B i els dos cursos de diversificació. Verificades les 30 sessions per itinerari. [Calendari](https://www.educastur.es/documents/34868/39577/calendario-26-27-vertical.pdf/9d3caf15-87c5-67c0-b910-351bf0ef944b?t=1781784596206) del 9 de setembre de 2026 al 23 de juny de 2027 des dels 3 anys, amb excepcions locals i vacances al registre. Falten horaris de les escoles de 0–3, programes bilingües, optatives de centre i variant eonaviega a ESO.
- Schleswig-Holstein, 38 de 49. [Kita](https://www.schleswig-holstein.de/DE/landesregierung/ministerien-behoerden/IV/Service/GVOBl/GVOBl/2019/gvobl_18_2019.pdf?__blob=publicationFile&v=3) amb sis àmbits del § 19, pendent contrastar el detall de la [guia de 2026](https://www.schleswig-holstein.de/DE/landesregierung/ministerien-behoerden/VIII/Service/Broschueren/Broschueren_VIII/Kita/bildungsleitlinien?nn=0c712d2d-e392-43a2-b19b-1c1fd9b92ad7). [Taules regionals](https://www.schleswig-holstein.de/DE/fachinhalte/S/schulrecht/Downloads/Erlasse/Downloads/Kontingentstundentafeln_2025_quer.pdf?__blob=publicationFile&v=3) amb 4 cursos de Grundschule, 18 entrades de Gemeinschaftsschule i 15 de Gymnasium G9 i G8. Aplicada la correcció del 22 de juliol de 2025. Les hores de bloc no indiquen assignació anual. [Optatives del Gymnasium](https://www.landtag.ltsh.de/infothek/wahl20/drucks/02600/drucksache-20-02676.pdf) diferenciades als dos últims cursos. [Vacances](https://www.schleswig-holstein.de/DE/fachinhalte/S/schulrecht/Downloads/Verordnungen/Downloads/Ferientermine_26_27.pdf?__blob=publicationFile&v=2) amb excepcions insulars. Pendents 11 entrades de la [Ricarda-Huch-Schule de Kiel](https://www.rhs-kiel.de/unterricht/kontingentstundentafel.php) des de cinquè ordinari i sisè bilingüe. Cal confirmar la vigència de la taula de juny de 2025 i aclarir la diferència de 28 a 29 hores a sisè sense desglossament bilingüe.

Pendent inventariar la secundària superior, FP, certificats, graus i màsters dels dos territoris. Contrastats geo, base ES/FR, inventaris, índex, identificadors, duplicats i format HTTPS. Es mantenen 95 codis bloquejats. Cap execució d’Actions a a744ac9. S’omet el flux amb APK per canvi de dades, proves Android pendents.

Següents àmbits ES-CB (Cantàbria, infantil des de 0 anys) i DE-SL (Saarland, Kita des del primer grup). Verificar les fonts regionals abans de publicar.


## 2026-12-27 · Lot 17 · ES-CB i DE-SL

79 entrades i 871 relacions noves. Índex de 42 paquets amb 795 entrades i 8.020 relacions. Normativa pròpia als dos territoris. El recompte es limita als plans enumerats. Les opcions de centre no acrediten oferta universal.

- Cantàbria, 25 de 35. [Infantil](https://aplicacionesweb.cantabria.es/boces/verAnuncioAction.do?idAnuBlob=374422) 6 trams, [primària](https://cantabriastec.org/wp-content/uploads/2022/07/orden-implantacion-primaria.pdf) 6 cursos amb horari de referència de 25 h inclòs l’esbarjo. [ESO](https://cantabriastec.org/wp-content/uploads/2022/08/BOC-12.00.22-ESO.pdf) 5 entrades ordinàries amb Matemàtiques A/B i [diversificació](https://cantabriastec.org/wp-content/uploads/2022/08/BOC-12.08.22-DIVER.pdf) 8 combinacions de curs i integració de llengua estrangera o tecnologia, de 30 h. La tutoria específica resta una hora a un àmbit. Contrastada la [correcció de l’annex II](https://boc.cantabria.es/boces/verAnuncioAction.do?idAnuBlob=375325). [Calendari](https://boc.cantabria.es/boces/verAnuncioAction.do?idAnuBlob=434226) amb jornades reduïdes i dies no lectius al registre. Deu entrades de [batxillerat](https://boc.cantabria.es/boces/verAnuncioAction.do?idAnuBlob=374886) pendents des de 1r d’Arts Plàstiques, Imatge i Disseny per revisar l’horari modificat i els centres. Falten programes locals i FP.
- Saarland, 54 de 64. Dues etapes segons el projecte de [St. Willibrord](https://www.kita-saar.de/fileadmin/user_upload/Benutzer/kita-saar-oberhauser/Paed._Konzeption_22.03.2024.pdf) i 4 cursos de [Nohfelden](https://www.grundschule-nohfelden.de/mobile/smartphone/downloads/infoflyer-schulneulinge_stand-06-2024.pdf) segons les publicacions de 2024. Pendent confirmar actualitzacions locals i altres centres. [Gymnasium G9](https://www.gsglebach.de/wp-content/uploads/2024/05/ads_30-2023_teil_I_468-519-Artikel-VO-G9.pdf) 36 entrades dels annexos 1–6, aplicables fins a 10è el 2026/27. Àmbit artístic compartit a 10è excepte en la via musical, que té una activitat obligatòria addicional. [Vacances](https://www.saarland.de/SharedDocs/Downloads/DE/mbk/Bildungsserver/allgemeine-informationen/ferienordnung_ab_2024_amtsblatt.pdf?__blob=publicationFile&v=1) al registre. Deu entrades de [Gemeinschaftsschule](https://www.saarland.de/SharedDocs/Downloads/DE/mbk/Schwerpunktthemen/Gemeinschaftsschulverordnung/dld_Gemeinschaftsschulverordnung.pdf?__blob=publicationFile&v=1) pendents des de 5è per concretar el repartiment de les 180 hores setmanals acumulades i els perfils locals.
- [TGBBZ I Saarbrücken](https://tgbbz1.de/informations-und-planungstechnik/) 12 de 12 cursos de Fachinformatik, quatre especialitats de tres anys. Els 12 mòduls de cada via sumen 320, 280 i 280 períodes per any. [Systemintegration](https://www.saarland.de/SharedDocs/Downloads/DE/mbk/Bildungsserver/unterricht.und-bildungsthemen/Stundentafeln/Ausbildungsberufe/F/Fachinformatiker_FR_Systemintegration_2020.pdf?__blob=publicationFile&v=2) té taula regional amb matèries generals i oferta complementària sense repartir per curs. Per a les altres tres, les hores són orientatives del [marc KMK](https://www.kmk.org/fileadmin/Dateien/pdf/Bildung/BeruflicheBildung/rlp/Fachinformatiker_19-12-13_EL.pdf) i cal confirmar-ne la distribució regional. La clau cfgm és tècnica, sense equiparació de títols. Falten altres famílies, institucions i secundària superior.

Pendent inventariar certificats, graus i màsters. Verificats els totals horaris, geo, base ES/FR, índex, inventaris, duplicats, identificadors i format HTTPS. Es mantenen 95 codis bloquejats. Cap execució d’Actions a d3cbcdd. Flux amb APK omès per canvi de dades, proves Android pendents.

Següents àmbits ES-CE (Ceuta, infantil des de 0 anys, contrastar l’àmbit ministerial i evitar duplicar paquets comuns) i DE-SN (Saxònia, Kita des del primer grup). Comprovar el filtre territorial i l’oferta abans de publicar.


## 2026-12-27 · Lot 18 · Ceuta, àmbit ministerial i Saxònia

134 entrades i 1.879 relacions noves. Índex de 44 paquets, 929 entrades i 9.899 relacions. Inventaris parcials, sense total territorial verificat.

- [Gestió comuna de Ceuta i Melilla](https://educagob.educacionfpydeportes.gob.es/comunidad-educativa/administraciones-educativas.html). Cap alta provincial. Els 18 identificadors de melilla-escuela corresponen a les mateixes ordres d’[infantil](https://boe.es/buscar/act.php?id=BOE-A-2022-10958), [primària](https://www.boe.es/buscar/pdf/2022/BOE-A-2022-12066-consolidado.pdf) i [ESO](https://www.boe.es/eli/es/o/2022/07/28/efp754). Referències a ES-CE sense comptar-los com a integrats a Ceuta. El paquet continua vinculat a ES-ML. Cal comprovar com donar-hi accés des de Ceuta sense duplicar dades. [Calendari provincial](https://eaceuta.educacion.es/documents/d/escuela-de-arte-de-ceuta/26-070-01-calendario-escolar-26-27-v1-1-pdf) del 8 de setembre de 2026 al 23 de juny de 2027, tancament acadèmic el 30 de juny. Vacances i altres inicis al registre.
- [Batxillerat ministerial](https://www.boe.es/buscar/act.php?id=BOE-A-2022-13173) EFP/755/2022, articles 10–16 i annexos IV–V. Paquet ES d’àmbit explícit, separat dels mínims estatals. 25 de 25 entrades noves, cinc vies amb 10 cursos ordinaris de 30 hores setmanals i 15 blocs de tres anys. En aquest règim es cursen dues optatives en blocs diferents. Cal contrastar els centres autoritzats, començant per 1r de Ciències i Tecnologia, i les titulacions locals d’FP, certificats i universitats.
- Saxònia, 109 de 205 entrades enumerades. [Pla infantil](https://www.kita.sachsen.de/bildungsinhalte-1897.html) 2 de 2, [taules vigents](https://www.revosax.sachsen.de/vorschrift/17744-VwV-Stundentafeln) primària 28 de 65, secundària I 75 de 134, Abendgymnasium i Kolleg 4 de 4 trams inicials. [Calendari](https://www.revosax.sachsen.de/vorschrift/21547-VwV-Bedarf-und-Schuljahresablauf-2026-2027) des del 17 d’agost de 2026. Pendents 85 entrades de les taules 2a–2s per validar l’educació especial, 7 d’aprofundiment segons centre (4b) i 4 per discrepàncies horàries. [LRS 2plus](https://www.revosax.sachsen.de/attachments/31904) suma 26/27 amb la substitució del bloc de l’annex 1b, la nota indica 25/26. [Gymnasium sòrab](https://www.revosax.sachsen.de/attachments/35176) a 10è suma 35/37 davant 34/36. Reprendre 2a, discapacitat visual, classe 1. Revisar Gemeinschaftsschulen, secundària superior, FP, certificats, graus i màsters.

Validats geo, base ES/FR, índex, inventaris i referències compartides, totals aplicables, identificadors, duplicats i format HTTPS. Es mantenen 95 codis bloquejats. Cap execució d’Actions a 386751b. Flux amb APK omès per canvi de dades, proves Android pendents.

Següents àmbits ES-CL (Castella i Lleó, infantil des de 0 anys) i DE-ST (Saxònia-Anhalt, Krippe). Verificar normativa, cobertura de base i oferta vigent.

## 2026-12-27 · Lot 19 · ES-CL i DE-ST

Curs 2026–27. Dos paquets per normativa educativa pròpia, sense rèpliques provincials. 50 entrades i 572 relacions noves. Els denominadors corresponen només als plans inventariats. Els totals regionals continuen oberts.

- Castella i Lleó (28/28, 315 relacions). [Infantil](https://www.educa.jcyl.es/es/educacion-primaria-curriculo-ordenacion.ficheros/1644883-Articulado%20Decreto%20de%20Ordenaci%C3%B3n%20y%20Curr%C3%ADculo_Educaci%C3%B3n%20Infantil.pdf) 6/6 amb oferta diària de 5 h. [Primària](https://www.educa.jcyl.es/es/educacion-primaria-curriculo-ordenacion/anexo-v-horario-lectivo-educacion-primaria.ficheros/1644902-AnexoVHorariolectivodeeducaci%C3%B3nprimaria.pdf) 6/6 amb 22,5 h i 2,5 de pati. [ESO](https://www.educa.jcyl.es/educacyl/cm/educacyl/images?idMmedia=1644985) 4/4 i [diversificació](https://iescomunerosdecastilla.centros.educa.jcyl.es/sitio/upload/BOCYL-D-29112023-2_LEGISLACION_CYL_DIVER.pdf) 2/2. [Batxillerat](https://www.educa.jcyl.es/es/informacion/sistema-educativo/bachillerato/bachillerato-decreto-ordenacion-curriculo/anexo-v-horario-semanal-organizacion-materias-modalidad.ficheros/1645051-AnexoVHorarioSemanalyOrganizaci%C3%83%C2%B3ndemateriaspormodalidadycurso.pdf) 10/10 en cinc vies. 30 períodes setmanals en ESO i batxillerat amb les eleccions indicades. [Calendari](https://www.educa.jcyl.es/en/calendario-escolar-e1c54) pendent de contrast íntegre per etapa. Dates locals de CRA San Rafael i IES Claudio Sánchez Albornoz a coverage.json. Reprendre primer cicle, 0–1 anys, ordre EDU/1063/2022, i oferta de centres des de 1r de cada etapa, inclòs General.
- Saxònia-Anhalt (22/23, 257 relacions). [Krippe i Kindergarten](https://ms.sachsen-anhalt.de/api/media/Familie_Kinderbetreuung_Bildungsprogamm_Sachsen_Anhalt_fortschreibung_2025.pdf?collection=document) 2/2, [Grundschule](https://bildung.sachsen-anhalt.de/fileadmin/Bibliothek/Landesjournal/Bildung_und_Wissenschaft/Erlasse/Unterrichtsorganisation_an_den_Grundschulen.pdf) 3/3 trams amb entrada flexible. [Sekundarschule i Gemeinschaftsschule](https://mb.sachsen-anhalt.de/fileadmin/Bibliothek/Landesjournal/Bildung_und_Wissenschaft/Erlasse/Unterrichtsorganisation_an_den_Sekundarschulen_und_an_den_Gemeinschaftsschulen.pdf) 12/12 segons § 1.2, amb hores conjuntes de 6è a 8è i excepció de segona llengua del punt 2.5.2. [Gymnasium](https://mb.sachsen-anhalt.de/fileadmin/Bibliothek/Landesjournal/Bildung_und_Wissenschaft/Erlasse/Unterrichtsorganisation_an_den_Gymnasien_und_Schulen_des_zweiten_Bildungsweges__Abendgymnasien_un.pdf) 5/5 de secundària I. Pendent 1/1 de la fase introductòria, 10è, per comprovar transició sense segona llengua continuada i optatives. Seguir amb [Gesamtschule](https://mb.sachsen-anhalt.de/fileadmin/Bibliothek/Landesjournal/Bildung_und_Wissenschaft/Erlasse/Unterrichtsorganisation_an_den_Gesamtschulen.pdf) 5è, educació especial, perfils locals, qualificació i segona via. [Calendari escolar](https://bildung.sachsen-anhalt.de/fileadmin/Bibliothek/Landesjournal/Bildung_und_Wissenschaft/Erlasse/Ferienregelung_2024_bis_2030.pdf) amb inici 17/08/2026, semestre fins al 29/01/2027 i butlletins finals 09/07/2027.

En tots dos territoris falta inventariar FP, certificats, graus i màsters per institució i pla. Cap exclusió per manca de dades. Validats base ES/FR, geo, 95 codis bloquejats sense canvis, índex, inventaris, duplicats, URL HTTPS i totals horaris aplicables. 46 paquets, 979 entrades i 10.471 relacions. Sense execucions de push al pare 58e07be. Canvi només de dades i registre, flux amb APK omès i proves Android pendents.

Següents àmbits ES-CM (Castella-la Manxa, infantil 0–1) i DE-TH (Turíngia, Krippe). Començar per oferta oficial i normativa pròpia.

## 2026-12-27 · Lot 20 · ES-CM i DE-TH

Curs 2026–27. Dos àmbits amb normativa pròpia. Cap còpia provincial. 103 entrades i 1.072 relacions afegides. Les xifres compten cursos per configuració curricular dels plans enumerats, sense inferir l’oferta de cada centre.

### Castella-la Manxa · 71/71 entrades enumerades

- [Infantil](https://educacion.castillalamancha.es/sites/default/files/normativas/2025-09/DECRETO%2080-2022%20ordenaci%C3%B3n%20y%20curr%C3%ADculo%20Educaci%C3%B3n%20Infantil.pdf) 6/6, primer cicle orientatiu i mínim de 90 minuts setmanals de llengua estrangera al segon. [Primària](https://educacion.castillalamancha.es/sites/default/files/normativas/2025-09/DECRETO%2081-2022%20ordenaci%C3%B3n%20y%20curr%C3%ADculo%20Educaci%C3%B3n%20primaria.pdf) 12/12 amb les dues taules de 30 sessions, segons si s’ofereix segona llengua.
- [ESO](https://educacion.castillalamancha.es/sites/default/files/normativas/2025-09/DECRETO%2031-2024%20modifica%20DECRETO%2082-20224.pdf) 4/4 i [diversificació](https://educacion.castillalamancha.es/sites/default/files/normativas/2025-09/ORDEN%20166-2022%20regula%20los%20programas%20de%20DIVER_0.pdf) 12/12 per les tres formes de cursar tecnologia i les dues de llengua estrangera. [Batxillerat](https://educacion.castillalamancha.es/sites/default/files/normativas/2025-09/DECRETO%2019-20024%20modificaci%C3%B3n%20Decreto%2083-2022.pdf) 10/10 en cinc vies. Optatives condicionades a l’oferta.
- [FP superior](https://educacion.castillalamancha.es/sites/default/files/normativas/2025-09/DECRETO%2080-2024%20modificaci%C3%B3n%20determinados%20curr%C3%ADculos%20CFGS.pdf) 15/15 dels annexos I i II per ASIR, DAW i DAM en dos i tres cursos, 2.000 h cadascun incloent una sola vegada el projecte de 55 h. [ASIR virtual](https://educacion.castillalamancha.es/sites/default/files/2026-05/Itinerarios%20formativos%20ASIR-virtual.pdf) 12/12 de tres propostes orientatives de 3, 4 i 5 cursos. Els mòduls generals flexibles indiquen hores de cicle. A l’opció 3, 0377 figura a tercer amb possibilitat de fer-lo a quart.
- [Ordre 79/2026](https://educacion.castillalamancha.es/sites/default/files/2026-06/Orden%2079-2026%20calendario%20escolar%20curso%2026-27.pdf) del 08/09/2026 al 22/06/2027 amb excepcions per escoles infantils autonòmiques i segon de batxillerat. Reprendre DAW virtual 1r, després DAM virtual. Falten centres, modalitats, altres famílies, grau bàsic i mitjà, certificats i universitats.

### Turíngia · 32/84 entrades enumerades amb etapa assignada

- [Pla educatiu](https://bildung.thueringen.de/fileadmin/bildung/bildungsplan/thueringer_bildungsplan_18_dasnetz.pdf) i [tipus de centres](https://bildung.thueringen.de/fileadmin/bildung/kindergarten/recht/2024-07-02_ThuerKigaG_Lesefassung.pdf) 2/2, Krippe i Kindergarten. Revisar centres mixtos i cura diürna. [Calendari](https://bildung.thueringen.de/fileadmin/ministerium/amtsblatt/2022/Amtsblatt_12_2022.pdf) amb vacances i dos dies flexibles.
- [ThürSchulO](https://schulamt.thueringen.de/fileadmin/ministerium/publikationen/thueringer_schulordnung.pdf) 12/12 de primària als annexos 1, 1a i 11. Secundària 18/67, classes 5 i 6 de nou vies amb contingents compartits. [Llengües](https://bildung.thueringen.de/fileadmin/schule/schulwesen/schulrecht/FAQ_AEnderungen_Thueringer_Schulordnungen.pdf) segons via. Pendents 49 de secundària i 3/3 d’accés a la superior. Reprendre Regelschule 7, contrastar el § 155.1 i el text de 31/07/2024 per a les cohorts anteriors abans d’aplicar les taules 7–8. Els 15 cursos de l’annex 12a, inclosos 13–15 voluntaris, queden a part pendents de correspondència d’etapa. Resten fase de qualificació, FP, certificats i institucions universitàries.

Validats 48 paquets amb 1.082 entrades i 11.543 relacions, identificadors, duplicats, inventaris, fonts HTTPS, horaris i base ES/FR. Geo coincideix amb el registre, inclosos els 95 codis bloquejats per prefix. Cap execució de push al pare e7aa933. Flux amb APK omès per canvi de dades, proves Android pendents.

Següents àmbits ES-CN (Canàries, infantil 0–1) i DJ (Djibouti, oferta nacional de primera infància abans de classificar les subdivisions). Cap total regional tancat.

## 2026-12-27 · Lot 21 · ES-CN i DJ

83 entrades, 1.072 relacions. Denominadors limitats als itineraris enumerats. Cap àmbit complet. Es conserven els paquets anteriors, els materials i el curs 2026–27.

### Canàries · 72/74 entrades enumerades

- Normativa pròpia. [Infantil](https://www3.gobiernodecanarias.org/libroazul/pdf/79146.pdf) 6/6 amb àrees globals. [Primària](https://www.gobiernodecanarias.org/cmsgob1/export/sites/educacion/web/_galerias/descargas/otros/20221123-horarios-ed-primaria-22.pdf) 12/12 amb models de 55 i 45 minuts i ajust de Religió a 60 minuts setmanals (art. 9.4). [ESO i diversificació](https://www.gobiernodecanarias.org/cmsweb/export/sites/educacion/web/secundaria/_galeria/descargas/ordenacion-curriculo-lomloe/anexo-5-decreto-30-ordenacion-curriculo-eso-bachillerato.pdf) 10/10 amb les cinc opcions de quart i [instruccions anuals](https://www.gobiernodecanarias.org/cmsgob1/export/sites/educacion/web/_galerias/descargas/otros/20260526-anexo-1-instrucciones-imparticion-materias-eso-26-27.pdf).
- [Batxillerat](https://www.gobiernodecanarias.org/cmsgob1/export/sites/educacion/web/bachillerato/_galerias/descargas/ordenacion-curriculo-lomloe/anexo-6-decreto-30-ordenacion-curriculo-eso-bachillerato.pdf) 25/25 en cinc vies de dos i tres anys. Aplicats els annexos [2a](https://www.gobiernodecanarias.org/cmsgob1/export/sites/educacion/web/_galerias/descargas/otros/20260526-anexo-2a-instrucciones-imparticion-materias-bachillerato-26-27.pdf) i [2b](https://www.gobiernodecanarias.org/cmsgob1/export/sites/educacion/web/_galerias/descargas/otros/20260526-anexo-2b-instrucciones-imparticion-materias-bachillerato-26-27.pdf) de la Resolució 760/2026, inclosa Història d’Espanya al tercer bloc flexible. [Calendari](https://sede.gobiernodecanarias.org/boc/boc-a-2026-061-1025.pdf) per etapa a coverage.json. Revisar l’oferta de centres i règims especials.
- [FP, annex VI](https://www.gobiernodecanarias.org/cmsgob1/export/sites/educacion/web/_galerias/descargas/otros/anexo-6-resolucion-instrucciones-implantacion-distribucion-horaria-curriculos-24.pdf) 2/2 de SMR i 6/6 d’ASIR, DAM i DAW. Cada curs suma 30 h setmanals i 1.000 h anuals. Inici 16/09/2026, final 22/06/2027 excepte segon de grau superior (27/05/2027). Reprendre SMR i ASIR de primer, modalitats i optatives. Inventariar la resta de famílies i certificats.
- Universitat de La Laguna, [Enginyeria Informàtica](https://www.ull.es/apps/guias/guias/view_degree/588/) 10/12 amb els dos primers cursos comuns, itineraris de tercer i quart i optatives. Pendents 3r i 4t de Sistemes d’Informació, vuit assignatures específiques sense docència. [Màster en Ciberseguretat i Intel·ligència de Dades](https://www.ull.es/apps/guias/guias/view_degree/587/) 1/1, 17 assignatures i 60 ECTS. Per als codis 835871202–204 preval la guia 2026–27 sobre la taula estàtica. [Quadrimestres](https://www.ull.es/portal/noticias/2026/04/10/el-consejo-de-gobierno-de-la-ull-aprueba-los-calendarios-academicos-de-grado-y-master-para-el-proximo-curso/). Resten altres titulacions i institucions.

### Djibouti · 11/30 entrades enumerades

- [Preescolar 1](https://cripen.dj/wp-content/uploads/2024/07/Guide-prescolaire-niveau-1.pdf) i [2](https://cripen.dj/wp-content/uploads/2024/07/Guide-prescolaire-niveau-2.pdf) 2/2, sis àmbits, cinc períodes i 22 h 30 setmanals per alumne. [Primària](https://cripen.dj/index.php/guides-de-lenseignement-de-base/) 5/11 i [ensenyament mitjà](https://cripen.dj/index.php/guides-de-lenseignement-de-moyen/) 4/4 amb les disciplines documentades al [CRIPEN](https://cripen.dj/index.php/curricula-de-base/) i al [pla nacional](https://www.journalofficiel.dj/wp-content/uploads/2024/08/schema_directeur_2021-2035.pdf). Graelles parcials. Pendent confirmar calendari anual, hores contradictòries d’EMCI, 1r bilingüe i cinc cursos en braille. Cap duplicació de les sis subdivisions sense evidència diferencial.
- [Secundària superior](https://cripen.dj/index.php/curricula-secondaire/) 0/13. Bloqueig en obrir el programa de seconde. Revisar-lo a la propera volta i contrastar les [sèries i especialitats](https://www.journalofficiel.dj/texte-juridique/decret-n2015-346-pr-menfop-portant-creation-organisation-et-definition-du-reglement-general-du-baccalaureat-de-lenseignement-secondaire-general/) abans de distribuir matèries. Queden batxillerat àrab, FP, certificats, graus i màsters.

Validats l’índex, 50 paquets, 1.165 entrades i 12.615 relacions, identificadors, duplicats, inventaris, fonts HTTPS, totals horaris aplicables, base ES/FR i geo. Es mantenen 95 codis bloquejats per prefix. Cap execució de push al pare 25bed50. Flux amb APK omès per canvi de dades, proves Android pendents.

Següents àmbits ES-CT (Catalunya, primer cicle 0–1, contrastar materials de base, SOC, URV i UOC) i DJ-AR (Arta, contrastar el pla nacional des de preescolar i l’oferta institucional abans d’indexar).

## 2026-12-27 · Lot 22 · ES-CT i DJ-AR

### Catalunya · UPC · 20 cursos nous i 205 relacions

[Graus UPC](https://www.upc.edu/ca/graus?set_language=ca) i fitxes oficials individuals enllaçades a coverage.json (també els cursos no importats). Inventari parcial de 12 plans UPC. Els cursos corresponen al pla publicat, sense assegurar matrícula oberta per a cada cohort.
- Graus UPC 16/24. Satèl·lits, Física, Materials i Elèctrica fins a 3r, Química i Sistemes TIC fins a 2n. Falten 8 cursos. Reprendre EETAC Satèl·lits 4t Q7, confirmar optatives i implantació.
- Màsters UPC 4/10. Intervenció Sostenible 1r, [Prevenció de Riscos Laborals](https://www.upc.edu/master/ca/62/master-universitari-en-seguretat-i-salut-en-el-treball-prevencio-de-riscos-laborals.pdf) 1r i 2n, Organització 1r. Falten 6 cursos. Reprendre FIB Innovació i Recerca 1r Q1 per especialitat. Incorporar també les opcions de segon d’Organització, Actius Immobiliaris i Enginyeria Informàtica.
- Amb els identificadors previs URV i UOC, 21/29 i 5/11 entrades enumerades. Falten censos, modalitats, mencions, calendaris i altres centres. [Infantil](https://xtec.gencat.cat/ca/curriculum/infantil/decret-21-2023) pendent des de 0–1. Conservar base i materials ES-CT, revisar també SOC i etapes escolars.
- Reproducció amb `node catalogue/import-upc.mjs catalogue/upc-20261227.json` des de l’arrel. Taules normalitzades revisades, 39 quadrimestres de 30 ECTS obligatoris o de projecte i Ètica optativa de 2 ECTS a Física Q3. No convertir treball total en hores lectives.

### Arta · cap alta regional

El [pla regional 2021–2025](https://decentralisation.gouv.dj/wp-content/uploads/2023/07/PDR-Arta-2021-2025.pdf) documenta serveis escolars i centres, sense acreditar una variant curricular vigent. Mantenir DJ com a referència. Reprendre preescolar 1 i verificar al MENFOP l’oferta actual d’hoteleria d’Arta i Damerjog. Totals desconeguts.

Validats 51 paquets, 1.185 entrades, 12.820 relacions, identificadors, duplicats, inventaris, geo i base ES/FR. Persisteixen 95 codis amb prefix bloquejats. Importació reproduïda amb Node, prova negativa de Q3 incomplet superada. Cap execució de push al pare 81c0415. CI amb APK omesa, proves Android pendents.

Següents territoris ES-EX (Extremadura, infantil 0–1, contrastar base) i DJ-AS (Ali Sabieh, preescolar 1, comprovar normativa i oferta diferencial).

## 2026-12-27 · Lot 23 · ES-EX, DJ-AS, ES-GA i DJ-DI fins a DJ-TA

### Extremadura

- [Infantil](https://doe.juntaex.es/otrosFormatos/html.php?anio=2022&doe=1430o&xml=2022040148) 6/6 agrupaments per edat dels dos cicles. Tres àrees comunes. Al segon cicle, llengua estrangera amb un mínim de dos períodes de 30 minuts i religió voluntària o atenció educativa.
- [Primària](https://doe.juntaex.es/pdfs/doe/2022/1510o/22040159C.pdf#page=268) 6/6 cursos ordinaris. Valors a 6è. [Decret 241/2023](https://doe.juntaex.es/otrosFormatos/html.php?anio=2023&doe=1800o&xml=2023040319) i annex IV, 50 hores setmanals sumant els dos cursos de cada cicle amb esbarjo. Repartiment per centre, sense dividir per dos. [Calendari 2026/27](https://doe.juntaex.es/pdfs/doe/2026/1160o/26061567.pdf) a coverage.json. Revisar variants bilingües i ESO 1r.
- [Universitat d’Extremadura](https://alumnado.unex.es/wp-content/uploads/sites/51/2026/05/OfertaTitGradoUEx_2026-27.pdf) 80 codis de grau i doble grau en 18 centres inventariats, cap curs publicat. Oferta de preinscripció, inclou 0724 condicionat. La pàgina general de graus no s’ha pogut obrir. Reprendre 0120 Biologia 1r. Falten durades, assignatures, itineraris, màsters, altres centres, FP i certificats.

### Galícia · FP

[Ordes vigents](https://www.edu.xunta.gal/fp/curriculos-vixentes-formacion-profesional) del DOG 241 de 17/12/2026, vigents des del 18/12. Cens dels annexos amb 206 plans i 378 cursos publicats, 2.927 relacions. Cap curs pendent dins les taules tractades. Sense inferir quins centres imparteixen cada pla.
- [Bàsica](https://www.edu.xunta.gal/fp/webfm_send/12021) 28 plans, 56 cursos. [Mitjana](https://www.xunta.gal/dog/Publicados/2026/20261217/AnuncioG0761-111126-0003_gl.pdf) 58 plans, 116 cursos. [Superior](https://www.xunta.gal/dog/Publicados/2026/20261217/AnuncioG0761-111126-0004_gl.pdf) 84 plans, 170 cursos, inclosos dos de manteniment aeromecànic amb tercer curs de projecte.
- [Especialització](https://www.edu.xunta.gal/fp/webfm_send/12024) 8 de grau mitjà i 28 de superior, 36 cursos. Claus tècniques cfgm per GB, CM i especialització GM i cfgs per CS i especialització GS. Nivell visible diferenciat, sense equiparar títols. Mòduls MO marcats optatius. [Calendari públic 2026/27](https://www.xunta.gal/dog/Publicados/2026/20260615/AnuncioG0761-050626-0001_es.html) per curs, pendent tercer aeronàutic. Revisar centres des del primer pla de cada nivell, dual, oferta modular, certificats, primària 1r i resta d’etapes.
- Reproduir amb `node catalogue/import-galicia.mjs` des de l’arrel. Entrada de taules oficials a catalogue/galicia-20261217, pàgina i línia. Extracció, inventari i paquets a out-galicia. Comparar tables.json amb les empremtes desades després de renovar els TSV. Revisar canvis de nom abans de versionar només paquets modificats. Segona execució sense escriptures, total alterat rebutjat. El portal antic remet a decrets derogats.

### Djibouti

Ali Sabieh, Dikhil, Djibouti, Obock i Tadjourah. La [Llei 113/2024, art. 2](https://www.journalofficiel.dj/arabe/texte-juridique/loi-n113-an-24-9eme-l-portant-reorganisation-du-ministere-de-leducation-nationale-et-de-la-formation-professionnelle/) atribueix al ministeri programes i horaris. El [Decret 2007-0099](https://decentralisation.gouv.dj/wp-content/uploads/2020/11/Djibouti-De%CC%81cret-2007-99-transfert-et-re%CC%81partition-de-compe%CC%81tences-entre-Etat-et-les-Collectivite%CC%81s-Territoriales.pdf) descriu competències locals de gestió. Referències als 11 cursos DJ de preescolar a ensenyament mitjà, sense duplicar paquets ni donar per tancades les variants. Verificar institucions des de preescolar 1 a cada subdivisió. Queden secundària superior, FP, certificats i universitats.

Control de dades de 57 paquets, 1.575 cursos i 15.820 relacions. Revisats referències, inventaris, duplicats, base ES/FR i geo. Continuen 95 codis amb prefix bloquejats. Cap execució de push al pare bb458fa. CI amb APK omesa, proves Android pendents. Següents ES-IB (infantil 0–1) i DK (preescolar, revisar prefixos abans d’indexar regions).

## 2026-12-27 · Pausa per auditoria de permisos

Cap alta ni APK. Índex remot en quarantena reversible, 57 paquets i 1.575 entrades històriques. Les cues ES-IB i DK queden congelades. Vegeu [auditoria](legal-audit.md) i [registre de retenció](distribution-hold.json). Cal comprovar també els actius integrats, les memòries cau i les distribucions prèvies.

## 2026-12-27 · Auditoria de permisos 2

Sense altes ni distribució. 513 referències registrades, 262 pendents. Els 57 paquets segueixen retinguts amb 198 incidències. Revisar els materials integrats també en versions anteriors a l’índex. Vegeu [l’auditoria](legal-audit.md). Les cues curriculars no avancen.

## 2026-12-27 · Auditoria de permisos 3

516 URL registrades, 176 pendents. Els 57 paquets continuen retinguts, amb 193 incidències. El control complementari de fonts no indexades també bloqueja la distribució. Les descàrregues anuals de Catalunya són independents de l’índex remot. Vegeu [l’auditoria](legal-audit.md). Sense canvis curriculars ni APK.

## 2026-12-27 · Auditoria de permisos 4

19 decisions noves a ES, DE i IT. De 516 fonts, 171 amb permís delimitat, 155 només com a enllaç, 33 bloquejades i 157 pendents. Sis artefactes antics més constaven sense caducar. Continuen retinguts els 57 paquets i les cues curriculars. Cal revisar rutes antigues, còpies locals, distribucions, universitats i descàrregues anuals. Vegeu [l’auditoria](legal-audit.md). Sense altes ni APK.

## 2026-12-27 · Auditoria de permisos 5

22 pendents classificats i 7 fonts ja integrades al codi antic incorporades al registre de drets. 523 URL úniques, 174 verificades amb abast limitat, 167 només com a enllaç, 47 bloquejades i 135 pendents. El control complementari ara inclou StageCatalogue i FpCatalunyaCatalogue. Revisar també les còpies exportades i els annexos corregits del País Basc. Els 57 paquets segueixen retinguts. Sense canvis curriculars ni APK. [Auditoria](legal-audit.md).

## 2026-12-27 · Auditoria de permisos 6

20 decisions noves a Espanya i Alemanya. De 523 fonts, 179 verificades amb abast limitat, 176 només com a enllaç, 53 bloquejades i 115 pendents. Els 57 paquets continuen retinguts amb 192 incidències. La restauració de còpies pot recuperar matèries antigues. Cal validar-ne la procedència abans de reactivar la distribució. [Auditoria](legal-audit.md). Sense canvis curriculars ni APK.

## 2026-12-27 · Auditoria de permisos 7

18 decisions a Djibouti i Alemanya. De 523 fonts, 182 verificades amb abast limitat, 187 només com a enllaç, 57 bloquejades i 97 pendents. Nou control de traçabilitat de 398 entrades ja retingudes de la UPC i Galícia. Els 57 paquets segueixen retinguts amb 190 incidències. Sense altes ni APK. [Auditoria](legal-audit.md).

## 2026-12-27 · Auditoria de permisos 8

22 decisions sobre fonts d’Espanya i Alemanya. De 523 URL, 192 verificades amb abast limitat, 199 només com a enllaç, 57 bloquejades i 75 pendents. Els 57 paquets continuen retinguts amb 187 incidències. El nou control de context detecta 48 entrades sense coincidència exacta i 352 amb font principal verificada i referències complementàries per revisar. Següent pas, rastrejar els cinc paquets sense coincidència i les fonts secundàries. [Auditoria](legal-audit.md). Sense altes ni APK.

## 2026-12-27 · Auditoria de permisos 9

17 decisions a Alemanya i el Brasil. De 523 fonts, 192 verificades amb abast limitat, 206 només com a enllaç, 67 bloquejades i 58 pendents. Els 48 identificadors antics consten una vegada a packCourses, però falten les cinc claus territorials a inventories. Verificats els totals anuals del Friül sense atribuir permisos a la còpia antiga. 57 paquets retinguts amb 187 incidències. Continuar amb les fonts pendents i la distribució. [Auditoria](legal-audit.md). Sense altes ni APK.

### 2026-12-27 · Auditoria 10 · Distribució suspesa

Set decisions a Alemanya (1 verificació limitada, 3 només amb enllaç i 3 bloquejos). De 523 fonts, 193 verificades amb límits, 209 només amb enllaç, 70 bloquejades i 51 pendents. Els nou fitxers indexats a la revisió ef6d62e coincideixen amb versions retingudes. Resta revisar el binari i les còpies locals. Control d’integritat nou per als 57 paquets, amb 187 incidències de drets encara obertes. Continuar amb URV, UEx, SOC/FP, Kita Saar i fonts regionals. [Proves i abast](legal-audit.md). Cues congelades, sense altes ni APK.

### 2026-12-27 · Auditoria 11 · Distribució suspesa

Aragó, Castella-la Manxa, Madrid i Navarra. De 523 fonts, 203 verificades amb abast limitat, 213 només amb enllaç, 70 bloquejades i 37 pendents. Les incidències dels 57 paquets passen de 187 a 179. Cal contrastar la correcció d’FP, la còpia d’infantil, les fonts URV i UEx i la memòria cau independent del SOC, FP i ES-CT. [Proves i pendents](legal-audit.md). Sense canvis de cobertura, altes ni APK.

### 2026-12-28 · Auditoria 12 · Distribució suspesa

15 decisions a Espanya i Alemanya. De 523 fonts, 206 verificades amb límits, 223 només amb enllaç, 72 bloquejades i 22 pendents. URV només amb enllaç i dues còpies de BlogsAverroes bloquejades. Es mantenen 179 incidències als 57 paquets. Continuar amb UEx, SOC/FP, originals regionals i distribucions antigues. [Proves](legal-audit.md). Sense altes ni APK.

### 2026-12-28 · Auditoria 13 · Distribució suspesa

Quatre resolucions de calendari verificades amb límits a Múrcia, Astúries i el País Basc. UEx, TodoFP, SOC i FP només com a referències. De 523 fonts, 210 verificades amb límits, 227 només amb enllaç, 72 bloquejades i 14 pendents. Els 57 fitxers de 1166fb6 coincideixen amb els retinguts. Queden 179 incidències. Continuar amb originals espanyols i alemanys, versions i memòries cau. [Auditoria](legal-audit.md). Sense altes ni APK.

### 2026-12-28 · Auditoria 14 · Distribució suspesa

Set decisions a Alemanya, Espanya, Djibouti i Itàlia. De 523 fonts, 213 verificades amb límits, 230 només amb enllaç, 73 bloquejades i set pendents. Els cinc cursos del Friül queden bloquejats. Les 57 revisions retingudes encara presenten 177 incidències. Continuar amb Castella-la Manxa, Múrcia, Galícia i la Comunitat Valenciana i les còpies antigues. [Auditoria](legal-audit.md). Sense altes ni APK.

### 2026-12-28 · Auditoria 15 · Distribució suspesa

Múrcia, verificació limitada de les àrees d’infantil i hores de primària. De 523 fonts, 215 verificades amb límits, 230 només amb enllaç, 73 bloquejades i cinc pendents. Queden 175 incidències als 57 paquets. Revisats els avisos dels dos motors de renderització per separat. Continuar amb Castella-la Manxa, Galícia, la Comunitat Valenciana i les distribucions antigues. [Auditoria](legal-audit.md). Sense altes ni APK.

### 2026-12-28 · Auditoria 16 · Distribució suspesa

Castella-la Manxa, verificació limitada de les àrees d’infantil i els mínims de llengua estrangera. De 523 fonts, 216 verificades amb límits, 230 només amb enllaç, 73 bloquejades i quatre pendents. El nou pas de control previ a l’APK s’ha aturat localment amb 174 incidències. Continuar amb Galícia, els tres originals del DOGV i les vies antigues de distribució. [Auditoria](legal-audit.md). Sense altes ni APK.

### 2026-12-28 · Auditoria 17 · Distribució suspesa

L’avís Unicode coincideix amb CLDR 49.0.0. GitHub no resol la revisió declarada del fitxer geogràfic. Control independent dels avisos i de 247 correspondències lingüístiques. De 523 fonts educatives, 216 verificades amb límits, 230 només amb enllaç, 73 bloquejades i quatre pendents. Continuen les 174 incidències. Cal recuperar la procedència geogràfica i contrastar els originals de Galícia i del DOGV. [Auditoria](legal-audit.md). Sense altes ni APK.

### 2026-12-28 · Auditoria 18 · Distribució suspesa

Identificat el fitxer geogràfic original i corregida l’atribució. L’identificador anterior era del fitxer, no del commit. Contrastats els 249 codis i les files conservades sense modificar dades. Queden pendents les adaptacions locals i els drets de base de dades. De 523 fonts educatives, 216 verificades amb límits, 230 només amb enllaç, 73 bloquejades i quatre pendents. Continuen les 174 incidències. Següent revisió a Galícia i la Comunitat Valenciana. [Auditoria](legal-audit.md). Sense altes ni APK.

### 2026-12-28 · Auditoria 19 · Distribució suspesa

Contrastades 247 assignacions lingüístiques amb CLDR 49. Queden set empats, els noms visibles, els drets de base de dades i les còpies distribuïdes per revisar. Continuen les quatre fonts pendents de Galícia i la Comunitat Valenciana i les 174 incidències dels paquets retirats. Cues congelades, sense altes ni APK. [Proves i següents passos](legal-audit.md).

### 2026-12-28 · Auditoria 20 · Distribució suspesa

Dels 102 noms de llengües, 98 coincideixen amb CLDR, dos combinen llengua i escriptura i dos queden sense correspondència. Cal rastrejar apc i mey i comprovar l’ús de la memòria cau anual catalana en mode fora de línia. Quatre fonts educatives pendents i 174 incidències. Sense canvis de cobertura ni APK. [Auditoria](legal-audit.md).

### 2026-12-28 · Proximitat 01 · Tarragona i Reus

Radi inicial de 15 km des de Tarragona, cobertura parcial. El cursor `proximity` té prioritat sobre les cues alfabètiques antigues. Només se separaran variants regionals si hi ha diferències curriculars documentades.

- URV · [Enginyeria Informàtica](https://catalegestudis.urv.cat/grau/grau-denginyeria-informatica/) i [Medicina](https://catalegestudis.urv.cat/grau/grau-de-medicina/) · ca · només referències. Pendent acreditar llicència oberta per als plans.
- [Tria educativa · FP superior](https://triaeducativa.gencat.cat/ca/ods/fp-gs/) · ca · exclosa per [restriccions d’ús i transformació](https://triaeducativa.gencat.cat/ca/ajuda/avis-legal/).
- Cap alta distribuïble. Cap canvi als recursos de l’aplicació. Següent pas: Tarragona / Reus · FP i ensenyaments escolars · dades obertes del Departament. Continuar amb centres del Camp de Tarragona per distància. No repetir les tres consultes sense noves evidències.

## 2026-12-29 · Catalunya · LECTAV 0.9.60

ES-CT, àmbit general fora de l’Aran. [Inventari i fonts](approved/es-ct-escola-1.json). Síntesi pròpia dels decrets [21/2023](https://portaljuridic.gencat.cat/eli/es-ct/d/2023/02/07/21), [175/2022](https://portaljuridic.gencat.cat/eli/es-ct/d/2022/09/27/175) i [480/2024](https://portaljuridic.gencat.cat/eli/es-ct/d/2024/12/17/480). Sense continguts de Tria Educativa.

Dos cicles d’infantil, sis cursos de primària i quatre d’ESO. Les hores de primària i del tram 1r–3r d’ESO figuren com a totals al nom. Zero al camp numèric indica absència de distribució anual verificada. A 4t cal triar tres optatives de 70 h entre les que ofereix el centre. La gestió autònoma del centre suma 140 h. Es mantenen els identificadors estatals i personals.

Cobertura parcial. Pendent la distribució específica de l’Aran, les opcions pròpies dels centres, batxillerat per modalitat, FP i certificats amb mòduls i RA, graus i màsters. Proper pas regional, contrastar batxillerat i FP informàtica. No es mou la cua geogràfica.


## 2026-12-29 · Catalunya · LECTAV 0.9.61

[Informe i represa](../docs/catalogue-proposals/2026-12-29-1131-batx-061-sabadell.md). Deu combinacions de curs i via de batxillerat a ES-CT, 116 entrades seleccionables, hores setmanals sense extrapolació anual. Cobertura parcial de comunes i modalitat. Pendent la tria de centre, la discrepància de Matemàtiques II i les fonts obertes per a FP. Radi explorat fins a 90 km amb buits.

## 2026-12-29 · Catalunya · LECTAV 0.9.62

[Informe, controls i represa](../docs/catalogue-proposals/2026-12-29-1226-optatives-062-badalona.md). Dos blocs compartits de batxillerat amb 27 optatives de primer i 4 de segon. APK verificat. Signatura de prova diferent de 0.9.61. Mantenir exclusions FP i certificats. Tram 90–95 km iniciat a Badalona, 91,3 km.

## 2026-12-29 · LECTAV 0.9.63 · FP informàtica

[Informe i represa](../docs/catalogue-proposals/2026-12-29-1323-fp-estatal-063.md). SMR, ASIR, DAM i DAW a la base estatal, 61 relacions i 42 codis de mòdul diferents. ES-CT sense altes, pendent de les variants locals. APK i tipografies verificats. Certificat diferent de la 0.9.62. Continuar amb IFCM0310, URV i tram de 95 a 100 km després dels buits catalans.

## 2026-12-29 · LECTAV 0.9.64 · Preparació per accedir a CFGS

[Informe i represa](../docs/catalogue-proposals/2026-12-29-1423-acces-cfgs-064.md). Alta ES-CT de ct-prep-gs als CFA, 15 entrades amb alternatives i tutoria. APK verificat. Certificat diferent de la 0.9.63. Revisió parcial del tram 95–100 km. Reprendre FP catalana, grau mitjà, IFCD0210, màsters URV i Lliçà de Vall.

## 2026-12-29 · LECTAV 0.9.65 · Administració i comerç

[Informe i represa](../docs/catalogue-proposals/2026-12-29-1723-gestio-comerc-065.md). Comprovació completada del binari anterior. Quatre cicles estatals, 62 relacions i 44 codis diferents. Cap alta ES-CT. Certificat diferent de la 0.9.64. Pendent contrastar marcador de core-runtime amb l’AAR. Tram 100–105 km parcial i represa dels certificats i les variants catalanes.

## 2026-12-29 · LECTAV 0.9.66 · Nocturn ES-CT

[Informe i represa](../docs/catalogue-proposals/2026-12-29-1826-nocturn-066.md). Tres blocs de comunes fixes i nou assignacions. Contrast de core-runtime amb AAR resolt. Compilació i APK comprovats al segon intent. Certificat diferent del de 0.9.65. Revisió parcial del tram 105–110 km, certificats històrics i URV. Reprendre els buits ES-CT i la revisió del grau C.

## 2026-12-29 · LECTAV 0.9.67 · Vendes i logística

[Informe i represa](../docs/catalogue-proposals/2026-12-29-1923-vendes-logistica-067.md). Quatre cicles estatals, 63 relacions i 31 codis nous. ES-CT sense canvis. APK verificat. Certificat diferent de la 0.9.66. Revisió parcial del tram 110–115 km, grau C, JSpecify i JetBrains Annotations. Reprendre els buits ES-CT i la revisió d’Okio.

## 2026-12-29 · LECTAV 0.9.68 · Certificats professionals d’informàtica

[Informe i represa](../docs/catalogue-proposals/2026-12-29-2023-certificats-ifc-068.md). 14 referències estatals de grau C sense hores, 56 relacions i 34 codis de mòdul diferents. Paquet històric bloquejat. ES-CT sense canvis. APK verificat. Certificat diferent de la 0.9.67. Revisió parcial del tram 115–120 km i dels POM d’Okio. Reprendre els buits ES-CT, Kotlinx, la URV i l’annex I.1 del RD 207/2025.

## 2026-12-29 · LECTAV 0.9.69 · Certificats professionals d’Administració i Gestió

[Informe i represa](../docs/catalogue-proposals/2026-12-29-2125-certificats-adg-069.md). 12 referències estatals de grau C sense hores, 55 relacions i 30 codis de mòdul diferents. ES-CT sense canvis. APK verificat al segon intent. Certificat diferent de la 0.9.68. Contrast dels dos components JVM de Kotlinx amb Maven Central i revisió del paquet històric ministerial. Tram 120–125 km parcial. Reprendre els buits ES-CT, la URV i l’annex I.2 del RD 207/2025.

## 2026-12-29 · LECTAV 0.9.70 · Certificats professionals agraris

[Informe i represa](../docs/catalogue-proposals/2026-12-29-2225-certificats-aga-070.md). 25 referències estatals de grau C sense hores, 113 relacions i 67 codis de mòdul diferents. ES-CT sense canvis. APK verificat, signatura de prova diferent de la 0.9.69. Revisió de Kotlinx Android i del batxillerat ministerial històric. Tram 125–130 km parcial. Reprendre ES-CT, URV, annex I.4 del RD 207/2025 i metadades Kotlinx.

## 2026-12-29 · LECTAV 0.9.71 · Fusta, moble i suro

[Informe i represa](../docs/catalogue-proposals/2026-12-29-2325-certificats-mam-071.md). 10 referències estatals de grau C sense hores, 49 relacions i 32 codis de mòdul diferents. ES-CT sense canvis. APK verificat, signatura de prova diferent de la 0.9.70. Revisió parcial de Kotlinx i de l’arxiu ministerial d’FP d’informàtica. Tram 130–135 km parcial. Reprendre ES-CT, URV, RD 212/2025, descriptors i BOM de Kotlinx i tram 135–140 km.

## 2026-12-30 · LECTAV 0.9.72 · Comerç i màrqueting

[Informe i represa](../docs/catalogue-proposals/2026-12-30-0025-certificats-com-072.md). 22 certificats estatals sense hores, 111 relacions i 54 codis de mòdul diferents després del RD 183/2026. ES-CT sense canvis. APK verificat, signatura de prova diferent de la 0.9.71. Set POM Kotlinx i tres arxius històrics revisats. Tram 135–140 km parcial i buits d’Aragó i del País Valencià. Reprendre ES-CT, URV, annex I.1 i I.3 del RD 212/2025, descriptors Gradle i tram 140–145 km.

## 2026-12-30 · LECTAV 0.9.73 · Activitats físiques i família maritimopesquera

[Informe i represa](../docs/catalogue-proposals/2026-12-30-0125-certificats-afd-map-073.md). 31 certificats estatals sense hores, 169 relacions i 86 codis de mòdul diferents. ES-CT sense canvis. APK verificat, signatura de prova diferent de la 0.9.72. Dos descriptors Gradle JVM contrastats i quatre arxius històrics revisats. Tram 140–145 km parcial. Reprendre ES-CT, URV, annex I.2 del RD 210/2025 amb les modificacions del RD 183/2026, auditoria i tram 145–150 km.

## 2026-12-30 · 0.9.74 · RD 210/2025

[Informe i represa](../docs/catalogue-proposals/2026-12-30-0225-certificats-rd210-074.md). 51 certificats estatals sense hores, 240 relacions i 157 codis de mòdul diferents. ES-CT sense canvis. APK verificat, signatura de prova diferent de la 0.9.73. POM i JAR d’annotations 23.0.0 contrastats i cinc arxius històrics revisats. Tram 145–150 km parcial. Reprendre ES-CT, URV, RD 211/2025, auditoria i tram 150–155 km.

## 2026-12-30 · 0.9.75 · RD 211/2025

[Informe i represa](../docs/catalogue-proposals/2026-12-30-0422-certificats-rd211-075.md). 65 certificats estatals sense hores, 310 relacions i 181 codis de mòdul diferents. ES-CT sense canvis. APK verificat, signatura de prova diferent de la 0.9.74. AndroidX Browser i quatre arxius històrics revisats. Tram 150–155 km parcial. Reprendre ES-CT, URV, RD 213/2025 i RD 1128/2025, auditoria i tram 155–160 km.

## 2026-12-30 · 0.9.76 · Hostaleria, turisme i enoturisme

[Informe i represa](../docs/catalogue-proposals/2026-12-30-0522-hostaleria-enoturisme-076.md). 28 certificats estatals, 150 relacions i 66 codis de mòdul diferents. Enoturisme amb 670 hores estatals. ES-CT sense canvis. APK verificat, signatura de prova diferent de la 0.9.75. AndroidX DocumentFile i quatre arxius històrics revisats. Tram 155–160 km parcial. Reprendre ES-CT, URV, RD 1127/2025, base comuna francesa, auditoria i tram 160–165 km.

## 2026-12-30 · 0.9.77 · Ecoturisme, palmeres i primària francesa

[Informe i represa](../docs/catalogue-proposals/2026-12-30-0627-ecoturisme-franca-077.md). Dos certificats estatals amb 860 i 530 hores, cinc cursos francesos amb 24 hores setmanals cadascun. ES-CT sense canvis. APK verificat, signatura de prova diferent de la 0.9.76. AppCompat, AppCompat Resources i quatre arxius històrics revisats. Tram 160–165 km parcial. Reprendre ES-CT, URV, RD 488 i 489/2026, collège francès, auditoria i tram 165–170 km.

## 2026-12-30 · 0.9.78 · Micropigmentació i assistència clínica veterinària

[Informe i represa](../docs/catalogue-proposals/2026-12-30-0725-certificats-078.md). RD 488 i 489/2026, dos certificats estatals, 510 i 690 hores. ES-CT sense canvis. APK verificat, signatura diferent de la 0.9.77. Revisats AndroidX Activity i quatre fitxers històrics. Reprendre ES-CT, URV, annexos de collège, paquets de Galícia, seus pendents de 165–170 km i tram 170–175 km.

## 2026-12-30 · 0.9.79 · Collège

[Informe i represa](../docs/catalogue-proposals/2026-12-30-0823-college-079.md). Quatre cursos comuns francesos i 41 relacions de matèria i curs. ES-CT sense canvis. APK verificat, signatura diferent de la 0.9.78. Revisats AndroidX Browser i DocumentFile i cinc fitxers històrics de Galícia. Reprendre ES-CT, URV, certificats, lycée, arxius universitaris i tram 175–180 km. Tram 170–175 km parcial.

## 2026-12-30 · 0.9.80 · Lycée

[Informe i represa](../docs/catalogue-proposals/2026-12-30-0930-lycee-080.md). Tres cursos i 46 relacions de matèria i curs. ES-CT sense canvis. APK verificat, signatura diferent de la 0.9.79. Revisats DataStore i tres fitxers històrics universitaris. Reprendre ES-CT, URV, certificats, sèries tecnològiques franceses, dependències transitives i tram 180–185 km. Tram 175–180 km parcial.

## 2026-12-30 · 0.9.81 · Via tecnològica francesa

[Informe i represa](../docs/catalogue-proposals/2026-12-30-1023-technologique-081.md). Quinze cursos de set sèries i 129 relacions de matèria i curs. ES-CT sense canvis. APK verificat, signatura diferent de la 0.9.80. Revisats Kotlinx Coroutines i tres fitxers històrics. Reprendre ES-CT, URV, certificats, STAV, avisos de Serialization i tram 185–190 km. Tram 180–185 km parcial.

## 2026-12-30 · 0.9.82 · École maternelle

[Informe i represa](../docs/catalogue-proposals/2026-12-30-1123-maternelle-082.md). Tres cursos i 18 relacions amb àmbits de cicle 1. APK verificat, signatura diferent de la 0.9.81. Sense canvis ES-CT. Revisats Serialization core i tres fitxers històrics. Reprendre ES-CT, certificats, URV, STAV, avisos JVM, ZER Montgrí i tram 190–195 km. Tram 185–190 km parcial.

## 2026-12-30 · 0.9.83 · SEGPA i prépa-métiers

[Informe i represa](../docs/catalogue-proposals/2026-12-30-1422-segpa-083.md). Recuperada i verificada la compilació pendent. Cinc cursos FR i 39 relacions, ES-CT intacte. Certificat diferent de la 0.9.82. Revisats Okio i tres arxius històrics. Reprendre ES-CT, URV, certificats, STAV, avisos JVM i tram 195–200 km. Tram 190–195 km parcial.

## 2026-12-30 · 0.9.84 · CFA

[Informe i represa](../docs/catalogue-proposals/2026-12-30-1524-adults-084.md). 18 altes ES-CT, 363 cursos acumulats. Segona execució correcta, APK contrastat. Certificat diferent del de la 0.9.83. Reprendre batxillerat i informàtica ES-CT, CFA, certificats, URV, STAV, POM de serialització i tram 200–205 km. Tram 195–200 km parcial.

## 2026-12-30 · 0.9.85 · Formació instrumental

[Informe i represa](../docs/catalogue-proposals/2026-12-30-1622-instrumental-085.md). Quatre nivells ES-CT, 367 cursos. APK verificat, certificat diferent del de la 0.9.84. Contrast resolt de les vuit opcions de modalitat de segon d’humanitats. Cinc paquets històrics gallecs retinguts. Reprendre ES-CT, certificats, URV, STAV, POM, centres del tram parcial 200–205 km i tram 205–210 km.

## 2026-12-30 · 0.9.86 · Batxibac

[Informe i represa](../docs/catalogue-proposals/2026-12-30-1723-batxibac-086.md). Complements de 1r i 2n a ES-CT, 369 registres. APK verificat, certificat diferent del de la 0.9.85. Cinc paquets estatals històrics retinguts. Reprendre ES-CT, FP, certificats, URV, CFA, STAV, POM, centres del tram parcial 205–210 km i tram 210–215 km.

## 2026-12-30 · 0.9.87 · GESO

[Informe i represa](../docs/catalogue-proposals/2026-12-30-1824-geso-087.md). Dos nivells globals de GESO a ES-CT, 371 registres. APK verificat, certificat diferent del de la 0.9.86. Contrastats 33 blobs històrics ES. Reprendre annex 1, batxillerat i FP ES-CT, certificats, URV, CFA, STAV, marcador Arch Core, POM, centres del tram parcial 210–215 km i tram 215–220 km.

## 2026-12-30 · 0.9.88 · PFI

[Informe i represa](../docs/catalogue-proposals/2026-12-30-1923-pfi-088.md). Un bloc parcial de formació general, quatre mòduls, 315 h. APK verificat, 372 registres. Certificat diferent del de la 0.9.87. Auditada la instantània inicial DE. Reprendre batxillerat i FP ES-CT, perfils PFI, certificats, URV, CFA, STAV, Arch Core, POM, trams parcials i 220–225 km.

## 2026-12-30 · 0.9.89 · FP d’informàtica ES-CT

[Informe i represa](../docs/catalogue-proposals/2026-12-30-2022-fp-ifc-089.md). Dos blocs parcials, set codis, 374 registres verificats a l’APK. Certificat diferent del de la 0.9.88. Contrastada la instantània inicial GB. Reprendre batxillerat, hores i RA d’FP, discrepància PFI, certificats, URV, CFA, STAV, Arch Core, POM, trams parcials i 225–230 km.

## 2026-12-30 · 0.9.90 · Projectes de segon ES-CT

[Informe i represa](../docs/catalogue-proposals/2026-12-30-2124-projectes-090.md). Dotze projectes per títol, deu codis, 386 registres verificats a l’APK. Certificat diferent del de la 0.9.89. Contrastada la instantània inicial IT. Reprendre batxillerat, hores i RA d’FP, discrepància PFI, certificats, URV, CFA, STAV, Arch Core, POM, trams parcials i 230–235 km.

## 2026-12-30 · 0.9.91 · Grau bàsic ES-CT

[Informe i represa](../docs/catalogue-proposals/2026-12-30-2223-grau-basic-091.md). Dos cursos parcials i un detall de cicle, 389 registres verificats a l’APK. Certificat diferent del de la 0.9.90. Contrastats AU, BR, PT i DJ i conciliades 57 exclusions inicials. Reprendre batxillerat, hores i RA d’FP, perfils de grau bàsic, PFI, certificats, URV, CFA, STAV, Arch Core, POM, altres revisions històriques, trams parcials i 235–240 km.

## 2026-12-31 · 0.9.92 (110)

[Informe i represa](../docs/catalogue-proposals/2026-12-31-1322-pfi-092.md). ES-CT, PFI ordinaris, un bloc parcial nou amb PRL i Projecte (30 + 25 h). 390 registres a l’APK. Certificat diferent de la 0.9.91. Revisades .33–38 i marcadors AndroidX. Reprendre .32 i anteriors, perfils PFI i altres buits ES-CT, certificats, URV, CFA, STAV i tram parcial 285–290 km.

## 2026-12-31 · Controls de PDFBox

[Informe i represa](../docs/catalogue-proposals/2026-12-31-1424-pdfbox-27-32.md). Sense altes. Contrastades .27–32 i 107 recursos en sis APK. Revisar avisos .50–52, .26 i anteriors, accés a grau mitjà, altres buits ES-CT i tram parcial 287,5–290 km.

## 2026-12-31 · AndroidX Browser i veus

[Informe i represa](../docs/catalogue-proposals/2026-12-31-1522-browser-17-26.md). Sense altes. Contrastades .17–26 i recuperada .57. Reprendre .16 i anteriors, ES-CT, CFA, certificats, URV, STAV i tram parcial 289,6–295 km.

## 2026-12-31 · Drets de quatre recursos RDE

[Informe i represa](../docs/catalogue-proposals/2026-12-31-1623-rde-00-16.md). Quatre exclusions confirmades. Contrastades .0–16 de la sèrie 0.9 i recuperades .59 i .60. Sense altes. Reprendre 0.8.x, buits ES-CT i tram parcial 293–295 km.

## 2027-01-01 · Revisió 0.8.x i drets d’FP

[Informe i represa](../docs/catalogue-proposals/2027-01-01-0222-rde-08.md). Tres exclusions RDE addicionals. Sense altes. Reprendre 0.7.x, ES-CT, grau E, CFA, certificats, URV, STAV i tram parcial fins a 299,9 km.

## 2027-01-01 · IC01 i auditoria 0.7.0

[Informe i represa](../docs/catalogue-proposals/2027-01-01-xtec-070.md). Dues exclusions XTEC, col·lisió PFI/EFPS i 16 revisions contrastades. Sense altes. Reprendre 0.6.0, ES-CT, CFA, certificats, URV, STAV i radi parcial de 307,32 km.

## 2027-01-01 · 0.9.93 (111) · Estada a l’Empresa

[Informe i represa](../docs/catalogue-proposals/2027-01-01-estada-093.md). Una opció de segon de batxillerat ES-CT, sense hores inferides. APK verificat. Signant diferent de la .92. Reprendre 0.4.0, FP, CFA, certificats, URV i tram parcial fins a Valros, 309,60 km.

## 2027-01-01 · Controls d’optatives i versions 0.1–0.4

[Informe i represa](../docs/catalogue-proposals/2027-01-01-optatives-010-040.md). Sense altes. Quatre proves negatives noves. Reprendre recursos i fluxos des de ~75, ES-CT, URV, certificats, STAV i tram parcial fins a 313,22 km.

## 2027-01-01 · 0.9.94 (112) · RA2 del mòdul 1709

[Informe i represa](../docs/catalogue-proposals/2027-01-01-ra2-094.md). Una precisió en dos grups IFC, cap alta. Reprendre inventari de veus, avisos històrics, ES-CT, URV, certificats, STAV i tram parcial fins a 321,80 km.

## 2027-01-01 · Diccionaris i recursos històrics

[Informe i represa](../docs/catalogue-proposals/2027-01-01-diccionaris.md). Dues proves noves de combinacions de veus rebutjades, 68 recursos coincidents en cinc APK. Sense altes. Reprendre ES-CT, URV, certificats, STAV, auditoria i radi parcial de 331,08 km.

## 2027-01-01 · OFL en onze APK

[Informe i represa](../docs/catalogue-proposals/2027-01-01-ofl-11-apk.md). 61 tipografies coincidents en onze versions. Sense altes. Reprendre .53–.55, diccionaris, dobles titulacions, IFC, CFA, certificats, URV, STAV i tram parcial fins a 344,01 km.

## 2027-01-01 · Versions .53–.55 i accés als cicles

[Informe i represa](../docs/catalogue-proposals/2027-01-01-ofl-053-055.md). 183 comprovacions de tipografies i dues proves negatives noves. Sense altes. Reprendre .58, generador històric, IFC, CFA, certificats, URV, STAV i tram parcial fins a 351,38 km.

## 2027-01-01 · Reproducció històrica i .58

[Informe i represa](../docs/catalogue-proposals/2027-01-01-reproduccio-058.md). Coincidència de catàleg i avisos .53–.54, 61 tipografies i cinc entrades de .58 contrastades. Sense altes. Reprendre ES-CT, IFC, CFA, certificats, URV, diccionaris, dependències i STAV. Radi parcial de 358,76 km.

## 2027-01-01 · Música professional i diccionaris

[Informe i represa](../docs/catalogue-proposals/2027-01-01-musica-diccionaris.md). Selecció condicionada de comunes, onze versions contrastades i vint proves negatives. Cap alta. Revisar signatura, ES-CT, dependències i tram parcial fins a 370,41 km.

## 2027-01-01 · AndroidX i canvi de via

[Informe i represa](../docs/catalogue-proposals/2027-01-01-androidx-canvi-via.md). 75 avisos contrastats, 22 proves negatives i 15 certificats diferents. Sense altes. Reprendre ES-CT, AndroidX històric, signatura, STAV i radi parcial de 375,47 km.

## 2027-01-01 · Convalidacions parcials i AndroidX Browser

[Informe i represa](../docs/catalogue-proposals/2027-01-01-convalidacions-browser.md). 944 marcadors contrastats i cinc proves noves del generador. Cap alta. Reprendre ES-CT, avisos .50–55, signatura, STAV i tram parcial fins a 382,45 km.

## 2027-01-01 · Avisos MIT i convalidacions de modalitat

[Informe i represa](../docs/catalogue-proposals/2027-01-01-avisos-modalitat.md). Discrepància ct-bat-51, avisos històrics .50–55 i quatre proves noves. Sense altes. Reprendre ES-CT, avisos alternatius, signatura, STAV i tram parcial fins a 395,69 km.

## 2027-01-01 · BSD-2-Clause i IPO

[Informe i represa](../docs/catalogue-proposals/2027-01-01-entities-ipo.md). Rectificació d’entities, cinc avisos verificats per separat i quatre proves noves. Sense altes. Reprendre ES-CT, documentació .50–54, signatura, STAV i tram parcial fins a 402,59 km.

## 2027-01-01 · Cor i digitalització

[Informe i represa](../docs/catalogue-proposals/2027-01-01-cor-digitalitzacio.md). Sis proves noves de llicències, contrast dels README .50–54 i regles direccionals. Cap alta. Reprendre ES-CT, avisos històrics, signatura, STAV i radi parcial de 407,22 km.

## 2027-01-01 · Dansa, projectes i Bouncy Castle

[Informe i represa](../docs/catalogue-proposals/2027-01-01-dansa-projectes-bc.md). Vuit APK contrastats, quatre proves noves i tres itineraris diferents amb 1713. Sense altes. Reprendre ES-CT, POM, avisos externs, signatura, STAV i tram parcial fins a 415,10 km.

## 2027-01-01 · Estades i recursos de Bouncy Castle

[Informe i represa](../docs/catalogue-proposals/2027-01-01-estades-recursos-bc.md). Set recursos coincidents en quinze APK i tres proves noves. Sense altes. Reprendre ES-CT, POM, avisos, signatura, STAV i radi parcial de 424,83 km.

## 2027-01-01 · Continuïtat i coroutines

[Informe i represa](../docs/catalogue-proposals/2027-01-01-continuitat-coroutines.md). Cinc recursos en quinze APK i quatre proves noves. Sense altes. Reprendre ES-CT, JAR, avisos, signatura, STAV i radi parcial de 435,91 km.

## 2027-01-01 · Treball de Recerca i Kotlin

[Informe i represa](../docs/catalogue-proposals/2027-01-01-recerca-kotlin.md). Prioritat a l’avís BSD de ThreeTenBP. Quinze APK contrastats i tres proves noves. Sense altes. Reprendre JAR, signatura, ES-CT, STAV i tram parcial fins a 438,79 km.

## 2027-01-01 · 0.9.95 (113)

[Informe i represa](../docs/catalogue-proposals/2027-01-01-recerca-095.md). Treball de Recerca en cinc opcions ES-CT, sense altes. Avisos ThreeTenBP i Boost dins l’APK verificat. Reprendre signatura, JAR, ES-CT, STAV i radi parcial de 444,45 km.

## 2027-01-01 · Nocturn i JSpecify

[Informe i represa](../docs/catalogue-proposals/2027-01-01-nocturn-jspecify.md). Quatre proves de batxillerat, optativitat d’FP i setze APK contrastats. Sense altes. Reprendre ES-CT, JAR, signatura, CFA, STAV i radi parcial de 451,15 km.

## 2027-01-02 · Blocs de nocturn i anotacions

[Informe i represa](../docs/catalogue-proposals/2027-01-02-blocs-annotations.md). Sis proves noves, contrast de nou matèries amb cinc vies diürnes i revisió de JetBrains Annotations en setze APK. Cap alta. Reprendre ES-CT, COMPETIC 3, JAR, signatura i radi parcial de 461,87 km.

## 2027-01-02 · Modalitats i Guava

[Informe i represa](../docs/catalogue-proposals/2027-01-02-modalitats-guava.md). Deu combinacions de via i curs, sis proves noves i setze APK contrastats. Sense altes. Reprendre ES-CT, URV, JAR, signatura, COMPETIC 3, STAV i radi parcial de 468,94 km.

## 2027-01-02 · Informàtica i Okio

[Informe i represa](../docs/catalogue-proposals/2027-01-02-ifc-okio.md). Deu proves noves sobre FP, 61 relacions estatals i 10 de catalanes contrastades a l’APK. Okio revisat en setze versions. Cap alta. Reprendre ES-CT, URV, JAR, signatura, COMPETIC 3, STAV i radi parcial de 480,81 km.

## 2027-01-02 · Canvis de via i Kotlin Serialization

[Informe i represa](../docs/catalogue-proposals/2027-01-02-canvis-serialization.md). Nou proves noves per a vuit coordenades. Setze APK revisats. Cap alta. Reprendre ES-CT, URV, JAR, signatura, COMPETIC 3, STAV i buits interiors fins a 496,59 km. Següent punt exterior a 500,94 km.

## 2027-01-02 · Hores d’etapa i classes de coroutines

[Informe i represa](../docs/catalogue-proposals/2027-01-02-escola-dex.md). Nou proves per a les 143 relacions escolars. Contrast dels 14 paquets ES-CT amb la 0.9.95 i dels DEX de setze APK. Cap alta. Reprendre ES-CT, URV, certificats, JAR, signatura, STAV i buits interiors fins a 508,12 km. Següent punt exterior a 512,05 km.

## 2027-01-02 · Accés a grau superior i Parcelize

[Informe i represa](../docs/catalogue-proposals/2027-01-02-acces-parcelize.md). Opcions A i C per a Informàtica i comunicacions del curs preparatori ja integrat. Vuit proves noves i setze APK revisats. Cap alta. Reprendre ES-CT, URV, certificats, JAR, signatura, STAV i buits interiors fins a 524,85 km. Següent punt exterior a 527,38 km.

## 2027-01-02 · Certificats IFC i AndroidX Core

[Informe i represa](../docs/catalogue-proposals/2027-01-02-ifc-core.md). Contrast de 14 certificats i 56 relacions, vuit proves noves, cap alta. Resoldre primer la discrepància entre l’art. 109.2 i les guies catalanes d’accés a grau mitjà. Reprendre ES-CT, URV, JAR i AAR, signatura, STAV i buits interiors fins a 546,90 km. Següent punt exterior a 549,11 km.

## 2027-01-02 · Exclusions del repositori educatiu i avisos de Kotlin

[Informe i represa](../docs/catalogue-proposals/2027-01-02-exclusions-rde.md). Set proves noves, 36 paquets contrastats amb la 0.9.95. Cap alta. Reprendre còmput de grau mitjà, ES-CT, URV, certificats, signatura, arxius històrics i STAV. Radi parcial de 574,27 km. Següent punt exterior a 590,53 km.

## 2027-01-02 · Administració, comerç i DataStore

[Informe i represa](../docs/catalogue-proposals/2027-01-02-comerc-datastore.md). Dotze casos nous per a vuit cicles estatals. Cap alta. Reprendre segona modalitat, FP, accés a grau mitjà, certificats, URV, AAR, signatura i STAV. Radi parcial de 599,80 km. Següent punt a 605,76 km.

## 2027-01-02 · Inventari natiu i continuïtat de matèries

[Informe i represa](../docs/catalogue-proposals/2027-01-02-inventari-natiu.md). Dotze biblioteques natives, cinc proves noves, cap alta. Reprendre ES-CT, certificats, URV, contrast dels AAR i signatura. Radi parcial de 614,96 km. Següent punt exterior a 630,17 km.

## 2027-01-02 · Matrícula parcial i fitxers auxiliars

[Informe i represa](../docs/catalogue-proposals/2027-01-02-matricula-parcial.md). Sis proves noves, 89 fitxers auxiliars contrastats, cap alta. Radi parcial de 632,12 km amb pas per Itàlia. Reprendre ES-CT, URV, certificats, arxius històrics, AAR, signatura, buits interiors i Villarodin-Bourget a 634,41 km.

## 2027-01-02 · Semipresencialitat i recursos Android

[Informe i represa](../docs/catalogue-proposals/2027-01-02-semipresencial.md). Cap alta. 353 recursos comparats i cinc proves noves. Reprendre ES-CT, annex 1 del Decret 161/2009, certificats, URV, drets gràfics, AAR i signatura. Radi parcial de 638,03 km. Següent referència municipal a 646,07 km.

## 2027-01-02 · GESO, Batxibac i Kotlin Serialization

[Informe i represa](../docs/catalogue-proposals/2027-01-02-geso-batxibac.md). Dotze proves noves, cap alta. Radi parcial de 666,90 km. Reprendre ES-CT, annex 1 del Decret 161/2009, FP, certificats, URV, gràfics, signatura, AAR i JAR, buits interiors i Val-d’Isère a 668,56 km.

## 2027-01-02 · PFI, optatives i JetBrains Annotations

[Informe i represa](../docs/catalogue-proposals/2027-01-02-pfi-optatives.md). Dotze proves noves, cap alta. Radi parcial de 674,17 km. Reprendre ES-CT, llicències individuals de les optatives, GESO, certificats, URV, gràfics, signatura, arxius i buits interiors abans de Les Contamines-Montjoie a 684,68 km.

## 2027-01-02 · Exempcions i AndroidX Lifecycle

[Informe i represa](../docs/catalogue-proposals/2027-01-02-exempcions-lifecycle.md). Exclusió específica d’optatives XTEC i tres proves. Cap alta. Radi parcial de 689,68 km. Reprendre ES-CT, drets per document, certificats, URV, arxius i buits interiors i transfronterers abans de Passy a 690,89 km.

## 2027-01-02 · Projectes intermodulars i signatura

[Informe i represa](../docs/catalogue-proposals/2027-01-02-projectes-signatura.md). Vuit proves noves, cap alta. Certificats diferents a .94 i .95, sense rotació observada. Reprendre ES-CT, certificats professionals, URV, revisió històrica i buits interiors i transfronterers. Radi parcial de 700,43 km. Següent punt identificat a Vallorcine, 712,73 km.

## 2027-01-02 · CFA i Coroutines

[Informe i represa](../docs/catalogue-proposals/2027-01-02-cfa-coroutines.md). Deu proves noves, cap alta. Clau temporal confirmada al flux de proves. Radi parcial de 714,52 km amb revisió interior de Courmayeur. Reprendre ES-CT, certificats, URV, arxius, buits interiors i transfronterers abans de Châtel a 727,75 km.

## 2027-01-02 · Grau bàsic i evidències Maven

[Informe i represa](../docs/catalogue-proposals/2027-01-02-fpgb-maven.md). Vuit proves de grau bàsic, cap alta. Empremtes de tres JAR i dels POM de la 0.9.95. Radi parcial de 727,75 km amb Finhaut a 719,11 km. Reprendre ES-CT, certificats, URV, arxius i buits transfronterers abans de Thollon-les-Mémises a 731,36 km.

## 2027-01-02 · Dependències i Léman

[Informe i represa](../docs/catalogue-proposals/2027-01-02-maven-leman.md). 14 empremtes de dependències i 15 casos negatius nous. Cap alta. Radi parcial de 736,64 km. Reprendre ES-CT, certificats, URV, arxius i buits interiors i transfronterers abans d’Aigle a 738,32 km.

## 2027-01-02 · Aigle i metadades Gradle

[Informe i represa](../docs/catalogue-proposals/2027-01-02-aigle-gradle.md). 16 empremtes coincidents entre les compilacions .94 i .95, dos descriptors nous al control. Cap alta. Radi parcial de 744,95 km. Reprendre ES-CT, ASIX 6111, certificats, URV, arxius i buits interiors i transfronterers abans de Montreux a 745,26 km.

## 2027-01-02 · Montreux, Blonay i ASIX

[Informe i represa](../docs/catalogue-proposals/2027-01-02-montreux-asix.md). 6111 pendent amb quatre proves, 4764 continua bloquejat. 16 empremtes contrastades a .92 i .93. Cap alta. Radi parcial de 747,31 km. Reprendre ES-CT, certificats, URV, .91 i buits interiors i transfronterers abans de Château-d’Œx a 759,61 km.
