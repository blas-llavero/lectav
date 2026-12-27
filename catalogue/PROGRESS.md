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
