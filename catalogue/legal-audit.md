# Initial legal inventory · 2026-12-27

57 active indexed packs, 1,575 course entries, 41 degree/master entries, 351 distinct curriculum source URLs. All were inventoried from their current indexed versions, with source URLs and blob SHA references per country. No source-specific permission was verified in this inventory. Historical packages, raw importer inputs, base assets, coverage inventories, releases and caches still require review; this is not a full legal clearance. Prioritize university and bulk sources, and pause new distributions pending clearance. No existing package or history was deleted by creating this register.


## 2026-12-27 · Retroactive audit 1 · HOLD

Baseline 367926fe32628676bd4145f5bde9cd38037369ed. All 57 original ID/version/scope tuples moved out of the remote discovery index into distribution-hold.json. Files, course IDs, app state and history untouched. No release authorized. Do not treat a zero-entry active check as clearance. Run both commands before any release, including a manual build:

- node catalogue/check-data-rights.mjs
- node catalogue/check-held-rights.mjs

The second runs the same validator on held references via temporary symlinks and fails while a hold exists. Neither test clears embedded assets. Original check on original snapshot: exit 1, 353 pack/URL failures. With reviewed registers on that snapshot: exit 1, 211. Empty remote index: zero active checks, held check still fails with the same 211. Confirmed all 57 Git blob hashes against country registers. The counts below are exact URL strings, including page fragments, not independent licences.

| Scope | verified | link_only | blocked | pending |
|---|---:|---:|---:|---:|
| Original 351 |142|60|12|137|
| Additional 160 |2|2|7|149|
| Total 511 |144|62|19|286|

All 249 registers checked structurally. 502 URLs in coverage.json include 159 outside the original set. Three distinct URLs in territories.json (five ES rows, five FR) include two BOE links already in coverage and one additional Eduscol URL. Metadata discovery is not review. The coverage file remains historical and queues are frozen. No curricular data copied into this audit.

### Decisions and limits

- Spain. [Xunta terms](https://www.xunta.gal/aviso-legal-do-portal-da-xunta) linked from the [DOG](https://www.xunta.gal/diario-oficial-galicia) include the electronic gazette and allow commercial modification and redistribution with citation and fidelity. [TRLPI arts. 13 and 133](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930) distinguish regulations from database rights. [Law 37/2007 art. 4.1 and 4.4](https://www.boe.es/buscar/act.php?id=BOE-A-2007-19814#a4) addresses commercial reuse and public-sector database claims. Verified narrowly for the two direct DOG orders in ATTRIBUTIONS.md, 58+84 page references and two document URLs. No third-party assets, portal-wide crawl or endorsement. Check the exact transformed rows and user-facing credits before lifting any hold.
- import-galicia.mjs and galicia-20261217: fp22/23 use those direct documents. fp21/24 use education mirrors. Link only for 60 page references and two mirror roots. Official [basic](https://www.xunta.gal/dog/Publicados/2026/20261217/AnuncioG0761-111126-0002_gl.pdf) and [specialization](https://www.xunta.gal/dog/Publicados/2026/20261217/AnuncioG0761-111126-0001_gl.pdf) orders identified, but no verified mirror terms or equivalence. Hash manifests do not confer permission. Keep all inputs/outputs on hold.
- University packs: cat-upc-plans (20), cat-universitats (6), uv-gei (4), canarias-escuela-ull (11 university entries within a mixed pack). [UPC](https://www.upc.edu/ca/avis-legal) requires permission for institutional use. Block import-upc.mjs data reuse, upc-20261227.json and corresponding inventory compilations. [UOC section 3](https://www.uoc.edu/ca/avis-legal) excludes commercial exploitation from private authorization. [ULL](https://www.ull.es/informacion-sobre-web-institucional/) requires authority or legal basis for copying and adaptation. Blocked flags mean no compatible clearance documented, not an opinion on individual facts. No applicable notice established for UV, URV or UEx (80 inventory codes). Keep pending. Do not extrapolate service-specific terms.
- [BOE conditions](https://www.boe.es/informacion/aviso_legal/) permit qualifying adaptations with prescribed acknowledgment, link and additional conditions. Check each specific document, exclusions, updates and consolidated-text notice before clearing. FR base pending.

### Residual distribution risk and next work

Index comparisons at 81c0415, bb458fa and 1166fb6 found 50, 51 and 57 entries respectively, all matching baseline tuples. This does not establish historical byte identity or exclude other versions. CataloguePacks.kt merges embedded, preference and remote indices additively. Older clients may still request known raw paths and reuse cached bodies and pinned versions. Empty remote discovery cannot revoke them. Assets remain accessible via Git and may be bundled even with an empty index. No APK, history rewrite, user cache purge or artifact deletion. android-debug.yml includes manual builds and app path triggers. This audit skips CI. Do not build until independent release controls cover assets and caches.

Next: resolve UV, URV and UEx terms, verify Galicia mirror provenance, BOE and Eduscol, then remaining pending records. Audit Kotlin material, geographic attribution and unindexed input files, compare older blobs and enumerate existing releases, tags and action artifacts. Coordinate client-side denylisting, cache exclusion without loss of user work and controlled artifact withdrawal. Do not reactivate from the hold automatically. This is a risk-control record, not legal advice.

## 2026-12-27 · Retroactive audit 2 · HOLD

Baseline 5a598b9139b92a41d3de33ea0541a15d957940d0. No distribution, new catalogue entries or client changes. Source permissions are narrowly scoped decisions. Package compliance, factual fidelity and delivery of notices remain separate requirements.

| Exact URL records | verified | link_only | blocked | pending |
|---|---:|---:|---:|---:|
| Previous 511 after review |165|64|20|262|
| Two Kotlin references |0|2|0|0|
| Total 513 |165|66|20|262|

24 pending records classified. Reviewed 16 separate BOE URLs (including aliases and editions), three GOV.UK pages, one Australian overview and one Éduscol page for limited reuse. See [attribution evidence](ATTRIBUTIONS.md) and country records. All remain on hold.

- [UV terms II, VI, VIII](https://www.uv.es/uvweb/universidad/es/aviso-legal/aviso-legal-1285919088090.html) cover www.uv.es and restrict partial reproduction. Block uv-gei v1 (four entries). The URV catalogue host did not respond and the UEx www notice does not establish scope for alumnado.unex.es. Both remain pending. No new copy of either offer.
- [BOE](https://www.boe.es/informacion/aviso_legal/) I–V: direct regulations, outside Biblioteca Jurídica Digital. Distinguish original and consolidated editions. Check actual snapshot dates and mandatory credits in every output, especially the 2026 update to RD 243/2022. No clearance of separate editorial works. [TRLPI art. 13](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a13) and [Ley 37/2007 art. 4.4](https://www.boe.es/buscar/act.php?id=BOE-A-2007-19814#a4) address different rights.
- Base territories.json: ES five rows, 49 subject relations, primary and ESO BOE annex references. FR five rows, 32 relations. [Éduscol notice](https://eduscol.education.gouv.fr/4656/mentions-legales) excludes third-party material. The page gives weekly hours. French 10/8 weekly hours appear as 360/288 in the base. Verify the annualization basis and label transformations before any use.
- England: page footers directly identify OGL v3, not every linked publication. Australia: only the department overview's eight labels, no ACARA resources. Portugal: [collection terms](https://www.dge.mec.pt/node/881) surfaced via official search excerpt but direct notice unavailable. No permission inferred for pt-escola, 12 entries. Keep both landing pages link-only while scope is investigated.
- All four existing Galicia TSV hashes match tables.json. This verifies internal integrity, not equivalence to the education mirrors, acquisition rights, or end-user attribution. UPC importer consumes local tables and coverage, not an independent rights grant. Neither importer run.
- Manual review of CurriculumCatalogue.kt found two unregistered XTEC URLs. No grant covering the whole pages, embeds and separate documents was established. Register as links only, audit underlying hard-coded lists independently. RegionalCurriculumCatalogue.kt, TerritoryPacks.kt and CataloguePacks.kt still require cache and downstream review.
- Historical sample: [run 50900381639](https://github.com/blas-llavero/lectav/actions/runs/50900381639) at d088e9227a7525462eaf443ebcc0afae24a7bb75, versionName 0.9.36, succeeded. Artifact 17481805681 lectav-debug-apk reported unexpired, created 2026-12-21T21:14:48Z, expiry 2026-12-28T21:13:04Z. At this SHA the pack index returned 404 but CurriculumCatalogue.kt matched current text including both XTEC URLs. This is source-level exposure only. Binary not downloaded or inspected. Release list inaccessible. No deletion. Current android-debug.yml builds and uploads without invoking the rights checks. Keep release freeze, including manual builds and cached clients. Do not assume expiry withdraws copies.

Validation: 249 registers, 513 unique references and 57 original blob hashes matched. Active gate exit 0 on empty index. Unmodified gate via held check exit 1, 198 failures versus 211 previously. Next prioritize remaining university notices, mirror provenance, embedded curriculum and references in other Kotlin files, historical releases and cache controls, then pending DE and DJ records. This audit is not legal advice.

## 2026-12-27 · Retroactive audit 3 · HOLD

Baseline b86d69e0c1ad28c6dac314d768d8ff21b4fc2c61. 88 previously pending URL records triaged. Three overlooked references registered, no new data acquired. The 516 unique records now comprise 169 verified for limited purposes, 145 link_only, 26 blocked and 176 pending. A link-only decision restricts use, without certifying the file, granting extraction rights or confirming that a referenced file still exists. No release clearance.

### Independent annual downloads and local copies

MainActivity.kt invokes AnnualCatalogue.refresh for SOC, FP and SCHOOL. AnnualCatalogue.kt first loads an AtomicFile named catalogue-ES-CT-$feed.json, can reuse an existing cycle offline, and downloads separately from the pack index. The index quarantine cannot suspend these paths on installed clients. The same applies to direct Git links. Keep all builds and imports on hold. Coordinate a client-side source check before both cache reads and downloads, isolating imported content without deleting user materials. No client or cache changed here.

- catalogue/ES-CT.json contains 18 entries. The [XTEC site notice](https://xtec.gencat.cat/ca/avis-legal/) restricts use to personal noncommercial purposes and disallows modification. Block the two xtec.gencat.cat sources (six early years and six primary entries). The separate projectes.xtec.cat references (four ESO and two Batxillerat) stay link-only. A restriction on the portal does not determine the rights in independently published legislation.
- SOC eed3-6eca and FP qa4t-5ptr were missing from the register. Only metadata and terms reviewed. No live dataset query. The [SOC record](https://datos.gob.es/es/catalogo/a09002970-especialidades-formativas-y-unidades-formativas-del-servicio-publico-de-empleo) identifies [ODC-By](https://opendatacommons.org/licenses/by/1-0/), including database use but excluding separate rights in individual content under §2.4. The [FP record](https://datos.gob.es/es/catalogo/a09002970-catalogo-de-formacion-profesional-lomloe) refers to [Catalan reuse terms](https://administraciodigital.gencat.cat/ca/dades/dades-obertes/informacio-practica/llicencies/) requiring source, updates and fidelity. Specific terms prevail. Both remain pending for descriptive fields, current API conditions and delivery of notices. TodoFP certificate links constructed by the client are not evidence of origin for SOC data.
- The importers were inspected without execution. Galicia has two link-only education mirror roots and two scoped DOG references. No new proof of mirror equivalence. All 12 UPC study references remain blocked. URV and UEx remain pending without catalogue-specific grants.

### Other jurisdictions

- Andalusia: four BOJA regulations, five pack/URL pairs. Limited to regulatory facts present in HTML. [TRLPI art. 13](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a13) and [Ley 37/2007 art. 4.4](https://www.boe.es/buscar/act.php?id=BOE-A-2007-19814#a4). Check each timetable against the signed edition and provenance before considering release. Ten Gobierno de Canarias URLs limited to references because its [general reproduction notice](https://www.gobiernodecanarias.org/principal/avisolegal.html) leaves exceptions and commercial adaptation unresolved.
- Germany: [TGBBZ I](https://tgbbz1.de/impressum/) requires consent for commercial use. Block all four references including the inventory URL. [REVOSax](https://www.revosax.sachsen.de/impressum) identifies the publisher and cooperation with a private publisher. Cross-checked 53 DE-SN plan mappings against 36 annex labels in the [parent instrument](https://www.revosax.sachsen.de/vorschrift/17744-VwV-Stundentafeln). This checks labels, not attachment identity. Those attachments and two parent/administrative references stay link-only, as do three Bavaria, five Berlin and three Lower Saxony references. Distinguish [official works](https://www.gesetze-im-internet.de/urhg/__5.html) from [database protection](https://www.gesetze-im-internet.de/urhg/__87b.html). No portal-wide extraction permission inferred.
- Djibouti: 20 CRIPEN references limited to links on publisher-level evidence, not PDF clearance. Two access challenges unresolved. [Law 154/AN/06/5ème L](https://www.journalofficiel.dj/texte-juridique/loi-n154-an-06-5eme-l-relative-a-la-protection-du-droit-dauteur-et-du-droit-voisin/) arts. 4 and 8 distinguish original compilation from specified official acts. Do not equate educational guides with legislation.

### Historical exposure and tests

- [Run 51873786004](https://github.com/blas-llavero/lectav/actions/runs/51873786004), af46dfe, artifact 17882573599, reported expiry 2027-01-02 00:54 UTC. No index found at this commit but both feed IDs and the school path were present.
- [Run 51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126), ef6d62e, artifact 17912360650, reported expiry 2027-01-02 12:29 UTC. All nine indexed Git blobs match the held baseline. Both commits have identical ES-CT.json to current main. Artifact 17481805681 also reported unexpired. These are source and workflow observations only. No binary inspected or removed. Other releases, branches and copies remain unaccounted for.
- Checked 249 registers and all 57 original pack hashes. node catalogue/check-data-rights.mjs exits 0 on empty index. node catalogue/check-held-rights.mjs exits 1 with 193 failures (previously 198). New offline node catalogue/audit-unindexed.mjs exits 1. Its selected inventory, embedded, importer and feed routes reference 508 unique URLs, all registered, including 174 pending. Counts overlap the pack register. This additional check does not exercise every code path or replace either original gate.
- Next: verify direct feed access and field permissions, remaining university and mirror evidence, additional historical artifacts, other client URLs and release safeguards, then remaining pending records. Keep curriculum queues frozen. No global rights conclusion.

## 2026-12-27 · Retroactive audit 4 · HOLD

Baseline b3903ac. All 249 registers, 516 distinct URLs. Reviewed 19 pending source dispositions against official notices. Totals now 171 verified within recorded scope, 155 link_only, 33 blocked, 157 pending. No new sources or curriculum entries. Negative decisions concern the proposed catalogue use, not ownership of individual facts. Document-specific exceptions still need evidence. Dates, terms, evidence URLs and limits are in the ES, DE and IT registers.

- ES: Galicia DOG 110 school calendar facts for publicly funded schools only. Check client credit and faithful rendering before release. Four Extremadura DOE documents and four Balearic files remain references only. Separate legislative text from portal rights and resolve the scope and version of share-alike terms. Three Educastur compilations blocked under user obligations item 6 pending separate authority.
- DE: two Hessen and two KMK records blocked for the proposed adaptation and republication. Two Bavarian pages limited to references pending statutory classification.
- IT: regional office's Slovenian-language education overview only, CC BY 3.0 IT. The older timetable PDF on a different host remains pending.
- University priority: no usable catalogue-specific evidence from the URV degree page or alumnado.unex.es/aviso-legal/ on retry. Both remain pending. Castilla-La Mancha document attempts also inconclusive. Socrata token guidance only clarifies throttling. SOC and FP field permissions and automated access remain unresolved. No live feed extraction.
- Unindexed scan: 508 unique URLs, 167 scoped verified, 155 pending, 33 blocked and 153 link_only. Includes four ES-CT asset references (two blocked and two link_only), 12 blocked UPC plan references and two link_only plus two scoped verified Galicia importer references. Overlaps the register. No importer run.

### Older push runs and possible exposure

GitHub reported the following artifacts unexpired at inspection. Dates are UTC, not proof of withdrawal. Compared source snapshots, not binaries.

| Commit | Run | Artifact | Reported expiry | Source observation |
|---|---|---|---|---|
| 29865cc | [51257461818](https://github.com/blas-llavero/lectav/actions/runs/51257461818) | 17630348619 | 2026-12-30 05:34 | A |
| f039a58 | [51263458769](https://github.com/blas-llavero/lectav/actions/runs/51263458769) | 17633348447 | 2026-12-30 06:12 | A |
| a2c473f | [51869616102](https://github.com/blas-llavero/lectav/actions/runs/51869616102) | 17881825199 | 2027-01-02 00:16 | A |
| 65dd012 | [51877063070](https://github.com/blas-llavero/lectav/actions/runs/51877063070) | 17884211051 | 2027-01-02 01:23 | B |
| bbd2ace | [51940686851](https://github.com/blas-llavero/lectav/actions/runs/51940686851) | none returned | — | C, failed run |
| 257e8da | [51945502507](https://github.com/blas-llavero/lectav/actions/runs/51945502507) | 17911091557 | 2027-01-02 12:08 | C |
| edbb881 | [51946606906](https://github.com/blas-llavero/lectav/actions/runs/51946606906) | 17911815950 | 2027-01-02 12:18 | D |

A: current index, ES-CT and AnnualCatalogue paths not found. Inspect alternative legacy paths before drawing conclusions. B: no index at current path, identical ES-CT asset and SOC ID in earlier annual client. C: no index at current path, identical ES-CT and annual client to baseline. D: same asset and client, plus six indexed blobs matching held versions, including cat-universitats. Emptying the remote index does not revoke these copies or annual feeds. No artifacts or history removed.

### Controls and next checks

57 original blob hashes matched. Active check exits 0 on empty index. Held check exits 1 with 193 issues. Unindexed check exits 1. No clearance for distribution. Next review legacy asset paths, releases, cached copies and feed disablement, outstanding university and API terms, then remaining unresolved source scopes. Keep both curriculum queues frozen.

## 2026-12-27 · Retroactive audit 5 · HOLD

Baseline 5d7f853. Of 157 pending records, 12 moved to link_only and 10 to blocked. Seven previously unregistered URLs already present in Android sources added to the rights register only. Across 249 registers, 523 distinct URLs: 174 verified within stated scope, 167 link_only, 47 blocked, 135 pending. No new course, institution, feed or package. Decision details and official notices in ES and DE sources.json.

### Embedded and historical routes

- Compared [0.9.42 source](https://github.com/blas-llavero/lectav/tree/a2c473f8db4e85cae83a19176e9c2694ed702da5/app/src/main/java/com/blasllavero/lectav) to baseline. StageCatalogue.kt already held five source literals including two restricted XTEC references. Three previously untracked AEBOE sources checked directly against RD 686/2011 annexes I–VI and national RD 95/2022 and 157/2022. AEBOE reuse conditions III–V apply. Verify actual mappings, translations, amendments, certificate validity and rendered attribution before release. National minima do not establish regional curricula.
- FpCatalunyaCatalogue.kt is identical at both commits. Three XTEC references and one Tria educativa reference were missing from the register. Both site notices limit use to personal noncommercial use and prohibit changes. Block reuse of portal contents. Distinguish references from proof of copying. Trace the independently authored or statutory basis of each hardcoded family, title and module before release.
- The previous check of run 51869616102 therefore understates potential exposure if limited to the pack index and ES-CT asset. CurriculumConfigurationArchive.kt serializes an optional catalogue into an export via temporary storage and public downloads. AnnualCatalogue.kt at baseline can reuse local snapshots. Index withdrawal cannot recall those files. No binary inspected or removed. Keep exports, caches, direct Git paths and existing artifacts under review without deleting user materials.
- URV catalogue and UEx admissions searches returned official search results but no substantiated catalogue reuse licence. No status change. SOC and FP feeds remain pending. No live feed or Galicia importer executed.

### Decisions and checks

- Castilla y León education portal (5) and La Rioja (5): official notices distinguish guidance from authentic publications. References only pending document-specific permissions. BOPV (2): inspected both decree headers and the dataset licence target. The legacy notice does not establish a blanket grant. Distinguish statutory facts from adaptations. The 17 held entries include 11 citing Decreto 77/2023. Reconcile [correction 2023/3691](https://www.euskadi.eus/bopv2/datos/2023/07/2303691a.pdf) replacing annexes II–IV before reuse.
- Rheinland-Pfalz (5) and Schleswig-Holstein (5): block portal content for proposed use under the respective notices. Educational sharing or private copying is insufficient. Verify any independent statutory exceptions separately. Thüringen notice returned a CAPTCHA. No attempt to bypass. Saarland and Hamburg scope unresolved.
- Rechecked all 57 baseline blob hashes. Unmodified check-data-rights exits 0 on empty index. Unmodified check-held-rights exits 1 with 193 issues. Extended audit-unindexed exits 1 on 515 distinct tracked URLs (170 scoped verified, 165 link_only, 47 blocked, 133 pending, none missing). Includes existing coverage, importer and embedded routes with overlaps. The two added Kotlin checks cover literal HTTPS URLs only.
- Next: trace remaining Kotlin and historical references, derived URLs and archive restore paths, verify university and feed permissions, and reconcile outstanding source versions. Keep all distributions and curricular queues suspended. These checks do not certify legal compliance.

## 2026-12-27 · Retroactive audit 6 · HOLD

Baseline 0c21247. 20 previously pending records assessed. ES and DE register evidence and decision fields updated. 249 registers, 523 distinct URLs. 179 scoped verified (+5), 176 link_only (+9), 53 blocked (+6), 115 pending. No new content or catalogue changes.

- Galicia: checked Política Social notice and individual documents. DOG 172, Decreto 150/2022 covers the regulatory areas referenced by ga-ei-0 through ga-ei-5 and the second-cycle minimum. DOG 50, AGASS resolution p. 5 confirms 4 September 2026 opening and December closures. Technical criteria p. 4 support room age bands only. Do not infer curricular routes or broader rights.
- Andalucía: checked Cádiz and Almería official resolutions against the portal distinction for official acts and TRLPI art. 13. Calendar facts only. Almería explicitly excludes first-cycle infantil. No inference for Jaén or independent school blogs.
- ANPE mirror material and Sachsen-Anhalt education ministry portal compilations blocked for proposed use. Trace independent official acts separately. Madrid transparency (2), ministry portal and subdomain (2), separate Sachsen-Anhalt hosts (3) and BASS NRW pages (2) limited to references. For the latter hosts evidence does not establish a document-specific reuse grant. No inference for the older schul-welt host.
- Priority attempts: URV catalogue and UEx admissions PDF unavailable directly. Separate registration and electronic office terms cannot clear those resources. SOC and FP dataset IDs yielded no additional field-level terms. No endpoint query. Existing Galicia importer constructs page references from source URLs. The three Política Social decisions do not clear FP mirrors. No importer executed.

### Restore and artifact exposure

Compared CurriculumConfigurationArchive.kt and RegionalCurriculumCatalogue.kt at a2c473f (0.9.42) and baseline. Both restore an optional catalogue via mergePortable with preserved timestamps. In current code the archive checks territory and programme structure. The merge combines previous and incoming subjects by ID and can retain an earlier programme URL. Neither the empty remote index nor an HTTPS check proves permission for each merged subject. Separate user-created data from catalogue-derived material, verify each version before merging or displaying it and preserve user files. No device cache modified.

Rechecked [run 51869616102](https://github.com/blas-llavero/lectav/actions/runs/51869616102) and [run 51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126). Artifacts 17881825199 and 17912360650 still reported unexpired. No binary inspected or removed. Remaining releases and downloaded copies unresolved.

57 baseline blob hashes matched. Active check exits 0 on empty index. Held check exits 1 with 192 issues (previously 193). Unindexed check exits 1 with 515 distinct tracked URLs, 175 scoped verified, 174 link_only, 53 blocked and 113 pending. Counts overlap. Next review remaining original publication and mirror pairs, educational portal exceptions, unresolved institution and feed permissions and distribution paths. No release clearance.

## 2026-12-27 · Retroactive audit 7 · HOLD

Baseline 71c2739. 18 pending decisions across DJ and DE. Of 523 distinct URLs in 249 registers, 182 scoped verified (+3), 187 link_only (+11), 57 blocked (+4), 97 pending. See country records for source-specific scope and evidence. No curriculum changes.

- Djibouti: checked all 13 remaining targets. Law 113/AN/24 art. 2 establishes national programme responsibility only. Law 154/AN/06 arts. 4, 8 and 10 distinguish statutes from protected works and compilations. Keep both presidential decree references link-only pending exact scope. The SDEF adoption act links the annex but does not settle rights in its components. Seven CRIPEN and education portal items and one ADI report remain references only. The Arta plan PDF remains pending despite its official directory listing. This does not resolve regional equivalence or validity.
- Germany: checked the four subject headings in BW GBl. 114/2025 annex 1 p. 25 and five areas in Bremen Erlass 3/2025. UrhG §5(1) assessment only for regulatory facts. Verify teacher-hour units separately before any release. The BW Orientierungsplan imprint p. 305 explicitly reserves rights to Verlag Herder. Ministry parent guide and holiday portal material also held. Bremen education portal default BY-NC-ND does not cover the proposed commercial adaptations. Individual holiday page unavailable for override review.
- No new rights evidence for URV, UEx, SOC or FP from targeted searches. No importers or live feed queries run.

### Import and distribution evidence

Compared 17 Git blob IDs against source commits [81c0415](https://github.com/blas-llavero/lectav/commit/81c0415b04564c6f76929741fde0f236744c3d24), [bb458fa](https://github.com/blas-llavero/lectav/commit/bb458faf0c16f790521ac8d9cb37673e7dc45349) and [1166fb6](https://github.com/blas-llavero/lectav/commit/1166fb670e38f685bb872554caa067986a72171d). All nine pack files changed in those commits and eight importer/input files match baseline. GitHub returned no push runs for these three commits. No claim about every historical version or binary. AnnualCatalogue still requests ES-CT.json directly. Empty index cannot revoke direct copies, installed assets or caches.

New offline check: node catalogue/audit-import-inputs.mjs compares nine UPC input keys (205 rows) with inventory and held pack URLs. It verifies all four Galicia TSV hashes against tables.json and checks held references against importer roots and page numbers. A temporary altered fp21 copy correctly failed SHA-256 validation. Restored test input matched. This checks internal consistency only, not correspondence with external originals or rights. Of 398 already held rows, 20 UPC blocked, 92 Galicia link_only and 286 Galicia scoped verified with release holds. Exit 1. Do not add these counts to URL totals.

All 57 baseline hashes matched. Active check exits 0 on empty index. Held check exits 1 with 190 issues. Unindexed check exits 1 with 515 distinct URLs (178 scoped verified, 185 link_only, 57 blocked and 95 pending). Continue with original publication and mirror evidence, institution and feed permissions, outstanding Arta file and release paths. No distribution clearance.

## 2026-12-27 · Retroactive audit 8 · HOLD

Baseline 9bd742e. Reviewed 22 previously pending dispositions. 249 registers, 523 distinct URLs. 192 scoped verified (+10), 199 link_only (+12), 57 blocked, 75 pending. Register entries separate factual statutory uses from protected portal and editorial layers. No release clearance.

- Cantabria: checked BOC notice, statutory originals and CVEs. Decreto 66/2022 on Educantabria matches the issue listing by title and identifier. The infantil 25-hour rule including recess is in EDU/30/2022. It cannot establish primary hours. Keep STEC copies of EDU/31, 40 and 41 as references only. The official correction to EDU/40 supplies the omitted Annex II. Decreto 73/2022 does not independently clear secondary timetables or diversification. Madrid: only isolated calendar facts from BOCM 131 under Orden 2034/2026. Preserve centre distinctions.
- Canary Islands: seat notice restricts alteration and direct commercial use. Keep the calendar reference, annotated Libro Azul and school mirror link-only. Reconcile Decreto 196/2022 with BOC 214 correction 3245. Navarra: LexNavarra 55042 redirected to the home page despite an indexed PDF. 54955 had encoding errors and the linked legal notice was inaccessible. Keep both as references.
- Brandenburg: followed the current GV §7 and VV-Schulbetrieb links to the exact registered annexes. Restrict use to statutory subjects, paired allocations and holiday facts including variable dates. NRW: legacy 19662 redirected to the ministry decree. Do not extend this assessment to the combined 6181 edition. Hamburg publications and Schleswig-Holstein parliamentary reply remain references only.
- No new source-specific university grants located for URV or UEx. General Generalitat dataset metadata guidance cannot resolve SOC or FP content rights. Unavailable Aragón URLs, DOGV and Murcia originals remain pending. No systematic extraction or importer execution.

### Cross-check of held rows against inventory context

Run node catalogue/audit-held-context.mjs --details offline. This additional check joins held rows to plans by exact territory, stage and expected ID. It considers the matched plan and shared stage metadata, excluding sibling plans. It flags candidates for review, not proof that each source was copied or that every matching ID is correct. It never authorizes release.

Of 1,575 held rows, primary URL statuses are 486 scoped verified, 602 link_only, 295 pending and 192 blocked. 1,527 exact inventory matches. 1,222 matched rows have at least one other reference without verified status, including 352 with a scoped verified primary URL. Cantabria has 19 such flags (6 primary and 13 ESO). These overlap prior counts. Check stage context and actual material before making row-level decisions.

48 unmatched rows: australia-f10 11, england-school 11, pt-escola 12, br-fundamental 9, it-fvg-sl-scienze 5. Next trace their original inventory keys and sources without changing IDs or assuming absence of rights. Continue reviewing remaining mirrors, university terms and distribution controls.

### Distribution and validation

CataloguePacks.kt is byte-for-byte identical as retrieved from ef6d62e and baseline. The pinned earlier version may be retried if the selected file is missing. Cached preferences, embedded assets and direct downloads remain possible. [Run 51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) reported success and artifact 17912360650 unexpired, expiry 2027-01-02 12:29 UTC. No binary inspected or removed.

57 held blob hashes matched. Active gate exits 0 on empty index. Held gate exits 1 with 187 issues. Unindexed gate exits 1 with 515 distinct tracked URLs (188 verified within scope, 197 link_only, 57 blocked, 73 pending). Import input gate remains on hold across 398 rows. New context check exits 1 as intended. Detailed count assertions passed and unmatched rows were independently counted. No catalogue or APK changes.

## 2026-12-27 · Retroactive audit 9 · HOLD

Baseline 4c2e293. 249 registers, 523 distinct URLs. Of 75 pending records, 10 moved to blocked and 7 to link_only. Totals: 192 scoped verified, 206 link_only, 67 blocked, 58 pending. No new grants. Decisions concern commercial adaptation and distribution in LECTAV. They do not determine rights in every underlying fact.

### Historical packs and missing plan inventories

Extended audit-held-context.mjs to distinguish missing territory, stage and expected ID and to check independent packCourses membership. All 48 unmatched tuples occur exactly once in packCourses. None has a corresponding territory key in inventories. No duplicate territory/stage/ID among 1,575 held rows. The five files match the historical GitHub contents at the indicated commits. This does not establish curriculum completeness or permission.

| Pack | Rows | Primary source status | Commit inspected |
|---|---:|---|---|
| australia-f10 | 11 | scoped verified | ef6d62e |
| england-school | 11 | scoped verified | ef6d62e |
| pt-escola | 12 | link_only | ef6d62e |
| br-fundamental | 9 | link_only | ef6d62e |
| it-fvg-sl-scienze | 5 | pending | 949a4ff |

- BR: inspected the registered [MEC PDF](https://basenacionalcomum.mec.gov.br/images/BNCC_EI_EF_110518_versaofinal_site.pdf#page=29) redirected to the ministry CDN, the adopting resolution and [Lei 9.610 arts. 7–8](https://www.planalto.gov.br/ccivil_03/leis/l9610.htm). Separate official provisions and facts from the publication and its selection and arrangement. No blanket reuse grant established.
- IT: the [USR directory](https://usrfvg.regione.fvg.it/it/home/menu/uffici/ufficio-scuole-slovene/presentazione/quadri-orario) links an Allegato F on a different host with the same path. Annual sums for all five held rows match the linked PDF. The legacy file remains unavailable. Do not assign the current site licence to that copy or infer identity from totals.
- ES: [UEx data terms](https://opendata.unex.es/terminos) specify a CC BY 3.0 default for datasets there. The separate admissions PDF and compilation have no demonstrated connection to that grant. No matching URV catalogue grant located. SOC and FP feeds held. No importer or live feed run.

### German publications

Source-specific evidence and exceptions are in the DE register. Restricted materials include the Hamburg preschool programme and two school timetables, Hessen BEP, the Nohfelden and Wehrheim school publications, the Thüringen educational plan, Mecklenburg-Vorpommern guidance, Saxony portal material, and the Herder NRW publication. The MV exception for local institutional work is not a general distribution grant. Thüringen imprint evidence came from official indexed excerpts only. No challenge bypassed. The unofficial school ordinance reading edition stays link-only. Other link-only decisions concern Hamburg's Kita guide and overview, Rheinland-Pfalz guidance, the Lebach gazette mirror and the Niedersachsen guide. Direct access to the Brandenburg PDF and Kita Saar target remained unresolved.

### Controls and next steps

All 57 held blob hashes matched. Active check exits 0 on empty index. Held check exits 1 with 187 issues. Unindexed scan exits 1 with 515 distinct tracked URLs (188 scoped verified, 203 link_only, 67 blocked, 57 pending). Import input check exits 1 across 398 already held rows. Context scan exits 1 with 1,527 exact plan matches and 48 unmatched. Detailed output assertions passed. The 352 primary-verified rows with additional unverified references remain review candidates. Counts overlap.

[Run 51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) reported success and artifact 17912360650 unexpired. No push runs returned for 949a4ff. No binary inspected or removed. Continue with blocked host evidence, remaining Spanish and German originals, separate institutional rights and distribution safeguards. Keep catalogues and APKs suspended.

## 2026-12-27 · Retroactive audit 10 · HOLD

Seven DE decisions from individual official indexed excerpts and statutory text. See [register](countries/DE/sources.json) for evidence URLs and limits. 523 distinct references across 249 registers. 193 scoped verified, 209 link_only, 70 blocked, 51 pending.

- Block Brandenburg Bildungsplan (held bb-kita, PDF imprint p. 2, written permission for electronic reuse), Rheinland-Pfalz BEE (same publication imprint p. 6, digital copying restricted, target p. 67 inaccessible) and ministry holiday webpage text (prior arrangements required). No determination about independent facts from other sources.
- Link only to Kiel RHS timetable (school publication), ThürKigaG reading edition and Thüringen school FAQ. The website credit, underlying law and commentary are distinct.
- Thüringen Amtsblatt 12/2022, PDF pp. 5–6. Official holiday determination under §45(3) ThürSchulG. Matched all five 2026/27 ranges, the single non-teaching day and two flexible days in DE-TH primary inventory. Scope under [UrhG §5(1)](https://www.gesetze-im-internet.de/urhg/__5.html) restricted to these facts. No clearance for gazette compilation or systematic extraction.
- Searches for exact URV and UEx catalogue terms and Kita Saar 22.03.2024 still inconclusive. Do not substitute a different school handbook. Prioritize these, SOC/FP dataset terms and unresolved regional documents next.

### Distribution exposure

[Run 51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) still lists artifact 17912360650 as unexpired. Compared the [build revision index](https://github.com/blas-llavero/lectav/blob/ef6d62e10f623f724a48b2f2e8af5d089f288d2e/app/src/main/assets/packs/index.json) and each of its nine Git blobs with the hold baseline. All nine match ID, scope, revision and blob (ES, PT, BR, GB, AU). This establishes source exposure only. Binary contents, other assets, tags, mirrors and installed copies remain open. No artifact downloaded or deleted. CataloguePacks.load merges saved indexes and can read saved bodies before assets. An empty upstream index cannot revoke those copies. Keep release suspended pending coordinated cache handling and artifact review. No push runs returned for baa80d3.

### Checks

Run `node catalogue/audit-hold-integrity.mjs` separately on the full checkout. On the staged audit inputs all 57 registered blobs and 1,575 rows matched. A temporary byte change was rejected and the restored input passed. This checks identity only. Active rights gate passed on empty index. Held gate still failed with 187 issues. Unindexed scan failed (515 distinct, 189 scoped verified, 206 link_only, 70 blocked, 50 pending). Import review remains held for 398 overlapping UPC and Galicia rows. Context review remains held with 48 unmatched and 352 primary-verified rows with unresolved additional references. No release or coverage changes.

## 2026-12-27 · Retroactive audit 11 · HOLD

[ES register](countries/ES/sources.json) records 14 decisions on previously pending references. Across 249 registers and 523 URLs, 203 scoped verified, 213 link_only, 70 blocked and 37 pending. Official indexed excerpts were used where direct document access failed. Evidence anchors identify the instrument, not complete field verification.

- [TRLPI art. 13](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a13) applies here only to isolated facts of identified regulations. [Art. 133](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a133) requires a separate database assessment. No clearance of teaching material, compilations or systematic access.
- Aragón ECD/853/2022, ECD/866/2024 and ECD/1112/2022 Annex III. Reconcile amendments before using minutes. Keep the 2026/27 graphic link-only. Madrid Order 190/2023 is distinct from the ESO explanatory page (eight rows, link only). Transparency portal terms do not establish education path rights. Both Navarra references are link-only under the [department notice](https://www.educacion.navarra.es/web/dpto/aviso-legal). The language page locale remains unresolved.
- Castilla-La Mancha decrees 19/2024, 31/2024, 80/2024 and 81/2022, orders 166/2022 and 79/2026. Compare the [CFGS correction](https://educacion.castillalamancha.es/sites/default/files/normativas/2025-09/Correccion%20de%20errores%20DECRETO%2080-2024.pdf#page=1) before mapping the 15 FP rows. Separate virtual itineraries pending. Six Infantil rows still pending because the identified 80/2022 file has a different suffix.
- URV five held rows unresolved. [UEx admissions](https://alumnado.unex.es/preinscripcion/preinscripcion/) confirms the offering context only. No exact PDF permission. Reviewed UPC and Galicia input paths without running importers. No changes to their rights.

### Distribution and tests

[Run 51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) still lists unexpired artifact 17912360650. Build revision ef6d62e and 18d9c18 have byte-identical AnnualCatalogue.kt and CataloguePacks.kt. [AnnualCatalogue](https://github.com/blas-llavero/lectav/blob/ef6d62e10f623f724a48b2f2e8af5d089f288d2e/app/src/main/java/com/blasllavero/lectav/AnnualCatalogue.kt) independently selects 13 SOC or eight FP columns with grouped paging. It also reads ES-CT.json separately. Refresh restores local snapshots before checking connectivity and persists raw response data. Review these paths and cached files independently of pack withdrawal. No feed query, binary inspection or deletion. No push runs for 18d9c18.

Active check passed on empty index. Integrity passed for 57 held revisions and 1,575 rows. Held check failed with 179 issues (previously 187). Unindexed scan failed for unresolved reviews among 515 URLs (199 scoped verified, 210 link_only, 70 blocked, 36 pending). Import check still held for 398 overlapping rows. Context check failed with 48 unmatched and 360 primary-verified rows with unresolved secondary sources. Next investigate URV, UEx, SOC/FP, regional mirrors, Kita Saar and old distribution channels. No release.

## 2026-12-28 · Retroactive audit 12 · HOLD

15 previously pending decisions across [ES](countries/ES/sources.json) and [DE](countries/DE/sources.json), based on individually indexed official excerpts and legal notices. 523 distinct URLs in 249 registers. 206 scoped verified, 223 link_only, 72 blocked, 22 pending.

- Exact URV Computer Engineering entry located. Five held rows limited to a reference pending rights in the plan and specialisations. No grant found for the UEx admissions PDF or separate SOC/FP content. No live query. Galicia page references and UPC input remain on hold.
- [BlogsAverroes](https://blogsaverroes.juntadeandalucia.es/condiciones-de-uso/) requires prior authorization for reproduction. Block the Jaén calendar and Bachillerato copy from this channel. Compare [BOJA 104/37](https://www.juntadeandalucia.es/boja/2023/104/37) independently. This decision does not extend to the underlying regulation. Link only for the Castilla y León school mirror and two school notices, Asturias standalone annex and Ceuta school calendar.
- Germany, [UrhG §5](https://www.gesetze-im-internet.de/urhg/__5.html) and [§87b](https://www.gesetze-im-internet.de/urhg/__87b.html). Matched all six DE-SL fixed periods in the inventory to the February 2023 holiday decree, including summer 2026 from the preceding school year. Local flexible dates excluded. Scope limited to normative facts for the Saarland Gemeinschaftsschule ordinance and MV §15 amendment. No change to future applicability. Link only for the Saarland IT timetable, mixed primary document, integration strategy and Niedersachsen holiday overview. No confirmation for Kita Saar, Bremen or MV service downloads.

### Legacy exposure and checks

[Build source ef6d62e](https://github.com/blas-llavero/lectav/tree/ef6d62e10f623f724a48b2f2e8af5d089f288d2e/app/src/main/java/com/blasllavero/lectav) and dd9283a matched byte for byte for CurriculumCatalogue.kt (8a29a0e3), StageCatalogue.kt (8025aae2) and FpCatalunyaCatalogue.kt (3bd91fc4). Review embedded references independently of the empty pack index. [Run 51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) still lists artifact 17912360650 as unexpired. No binary inspected or removed. No push runs returned for dd9283a.

Active gate passed on empty index. Integrity passed for 57 held revisions and 1,575 rows. Held check failed with 179 issues. Unindexed check failed (515 URLs, 202 scoped verified, 220 link_only, 72 blocked, 21 pending). Import check failed for unresolved conditions across 398 overlapping rows. Context check failed with 48 unmatched and 360 primary-verified rows with unresolved supplemental references. Continue with UEx, SOC/FP, remaining regional originals, cached and archived copies. No release.

## 2026-12-28 · Retroactive audit 13 · HOLD

Eight [ES decisions](countries/ES/sources.json) from official indexed excerpts and licence notices. 523 distinct URLs across 249 registers, 210 scoped verified, 227 link_only, 72 blocked and 14 pending. Status describes source scope only. It does not remove copies or switch off clients.

- Confirmed the precise UEx 2026/27 admissions PDF (page 1). Existing ES-EX inventory contains 80 distinct codes and zero plans. The count is internal, not a row-by-row comparison. No grant found for this compilation. TodoFP repertoire (page 20) also remains reference only. The search application notice cannot establish rights in a separate publication.
- SOC and FP restricted to individual references for the actual AnnualCatalogue.kt queries. The [SOC database terms §2.4](https://opendatacommons.org/licenses/by/1-0/) and [Catalan licence](https://web.gencat.cat/ca/generalitat/dades-indicadors/dades-obertes/llicencies) separate individual content. The queries include descriptions and learning outcome names. No feed queried. Resolve access, fields, credits, persisted snapshots and older clients before release. No change to UPC or Galicia importer inputs.
- [TRLPI arts. 13 and 133](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a13). Limited to isolated facts of four official calendar decisions. Matched Murcia general teaching bounds and two breaks (BORM 2748, Annex I), Asturias teaching bounds (BOPA 2026-04361), and Basque public Infantil/Primaria and ESO bounds. The latter are limits, not fixed dates. The secondary resolution excludes integrated FP centres and distinguishes FP starts. Other stages, local exceptions, amended versions and unexamined fields remain on hold.

### Historical distribution and controls

Compared all 57 indexed pack ID, scope and version tuples and Git blob SHAs from [1166fb6](https://github.com/blas-llavero/lectav/commit/1166fb670e38f685bb872554caa067986a72171d) against the held registers. All match. No inference about other revisions or binaries. Runs [51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) and [50900381639](https://github.com/blas-llavero/lectav/actions/runs/50900381639) still list unexpired artifacts 17912360650 and 17481805681 respectively. Neither downloaded nor removed. No push runs returned for 3bc23d9.

Active gate passed on empty index. Integrity passed for 57 held revisions and 1,575 rows. Held check failed with 179 issues. Unindexed check failed (515 URLs, 206 scoped verified, 224 link_only, 72 blocked, 13 pending). Import check still held across 398 overlapping rows. Context check failed with 48 unmatched and 360 primary-verified rows with unresolved supplementary references. Next prioritize remaining Spanish and German originals, other historical revisions and cache exposure. No release.

## 2026-12-28 · Retroactive audit 14 · HOLD

Seven decisions using individual official indexed excerpts after direct access failed. Across 249 registers and 523 URLs, 213 scoped verified, 230 link_only, 73 blocked and seven pending.

- [Italy](countries/IT/sources.json). Exact legacy Allegato F found. The [legacy notice](https://usrfvg.gov.it/it/home/note-legali.html) states both a CC BY default and a written permission requirement for profitable document use. Block all five rows pending clarification. No transfer from the current host.
- [Germany](countries/DE/sources.json). Limited [§5(1)](https://www.gesetze-im-internet.de/urhg/__5.html) findings for the Bremen public primary ordinance, MV timetable regulation and second holiday amendment. No clearance of entire tables, editorial material, school choices or subsequent amendments. The Willibrord handbook remains reference only.
- [Djibouti](countries/DJ/sources.json). Exact Arta planning PDF located. Link only, no current applicability established. [Spain](countries/ES/sources.json). Twelve ASIR virtual rows from guidance limited to reference. Pending originals are Infantil in Castilla-La Mancha (different suffix), Murcia 189853 and 180807 (different routes), Galicia curriculum landing page and DOGV 2022/7571, 2026/20810 and 2026/21223. Confirm original versions, access and rights. Do not equate search failure with withdrawal.

### Distribution and tests

Compared every indexed tuple and Git blob SHA at [81c0415](https://github.com/blas-llavero/lectav/commit/81c0415b04564c6f76929741fde0f236744c3d24) (50/50) and [bb458fa](https://github.com/blas-llavero/lectav/commit/bb458faf0c16f790521ac8d9cb37673e7dc45349) (51/51) to held registers. Overlapping snapshots. [51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) and [50900381639](https://github.com/blas-llavero/lectav/actions/runs/50900381639) still list unexpired artifacts. No binary inspected or removed. No push runs for 67a27fc. Cached index merge and saved bodies still require separate review. UPC and Galicia source mapping inspected without executing importers.

Active gate passed on empty index. Integrity passed for 57 held revisions and 1,575 rows. Held check failed with 177 issues. Unindexed review failed (515 URLs, 209 scoped verified, 227 link_only, 72 blocked, seven pending). Import check still held across 398 overlapping rows. Context review failed with 48 unmatched and 364 primary-verified rows carrying unresolved secondary references. No release. Continue with the seven ES originals and outstanding rights, cache and distribution work.

## 2026-12-28 · Retroactive audit 15 · HOLD

[ES register](countries/ES/sources.json). Two scoped decisions, 523 distinct references across 249 registers. 215 scoped verified, 230 link_only, 73 blocked and five pending.

### Murcia · held revision 1

Individual official indexed excerpts identified the instruments independently. CARM archive 189853 matches both Blob and descarga references by filename and key despite different RASTRO. For 180807 the Blob key matches the registered descarga ID and filename. Original route bytes remain unconfirmed. The [art. 13 exclusion](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a13) is limited to the regulatory facts checked below. No clearance for PDF copies, entire tables, editorial additions or repeated database extraction ([art. 133](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a133)).

- [BORM 255, art. 9](https://www.borm.es/services/boletin/ano/2022/numero/255/pdf#page=8). Three common areas across both cycles. Leave hours and optional provisions on hold.
- [BORM 267, Annex I](https://www.borm.es/eli/es-mc/d/2022/11/17/209/dof/spa/pdf#page=27). Matched populated area and hour cells across six primary grades. Each has 22.5 weekly teaching hours plus 2.5 recess, consistent with 25. Check programme exceptions, sign language substitution and later amendments separately.
- Pending: Castilla-La Mancha original vs different suffix, Galicia curriculum landing path, three DOGV originals. Third-party citations and alternate filenames alone cannot resolve them.

### Offline renderer assets · separate from educational data

The preparation script at 879804a and both historical build revisions ef6d62e and d088e92 has Git blob 71fde95ae98ae174f236a3bf79039edbad481d73. It copies the minified renderers, CSS, fonts and first matching top-level licence per dependency. Checked upstream package versions and MIT grants for [KaTeX 0.16.47](https://github.com/KaTeX/KaTeX/blob/v0.16.47/LICENSE) (Khan Academy and contributors, licence blob 37c6433e3bedca7a97e08fe35d98582a5f7bac0c) and [markdown-it 14.3.0](https://github.com/markdown-it/markdown-it/blob/14.3.0/LICENSE) (Vitaly Puzrin and Alex Kocharin, 7ffa058cb78f8fb9beb974d9fd429004d2d2e585). Modification and commercial redistribution of covered software require retaining copyright and permission notices. Check actual bundles, transitive notices and font provenance independently. [Font project notice](https://github.com/KaTeX/katex-fonts/blob/master/LICENSE) is a lead only. No package install or build.

[51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) and [50900381639](https://github.com/blas-llavero/lectav/actions/runs/50900381639) still list unexpired artifacts. No binary inspected or removed. Manifest disables backup but cannot establish deletion of installed caches. Manual build path remains a risk. No push runs returned for 879804a.

Active gate passed on empty index. Integrity passed for 57 held revisions and 1,575 rows. Held check failed with 175 issues. Unindexed review failed (515 URLs, 211 scoped verified, 227 link_only, 72 blocked, five pending). UPC and Galicia input review remains held across 398 overlapping rows. Context review failed with 48 unmatched and 364 primary-verified rows carrying unresolved secondary references. No release. Continue with the five originals, ancillary rights and distribution safeguards.

## 2026-12-28 · Retroactive audit 16 · HOLD

[ES register](countries/ES/sources.json). One additional scoped decision across 523 URLs and 249 registers. 216 scoped verified, 230 link_only, 73 blocked and four pending.

The [regional library](https://educacion.castillalamancha.es/biblioteca-normativa/educacion-infantil/educacion-infantil/curriculo/decreto-802022-de-12-de-julio) lists the exact registered filename. Indexed excerpts of [DOCM 134, Decreto 80/2022, arts. 9 and 11.3](https://docm.jccm.es/docm/eli/es-cm/d/2022/07/12/80/dof/spa/pdf#page=5) independently support the three common areas in six held Infantil rows and second-cycle foreign language minima (90 minutes weekly per course, sessions of at least 20 minutes). [TRLPI art. 13](https://www.boe.es/buscar/act.php?id=BOE-A-1996-8930#a13) limited to those facts. No byte identity assumed for the inaccessible route or alternate suffix. No PDF, full table or database grant. Galicia landing path and three DOGV documents remain unresolved after direct attempts and official searches. No new import.

### APK distribution

The workflows at afa2dd9 and the two earlier builds [51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) and [50900381639](https://github.com/blas-llavero/lectav/actions/runs/50900381639) matched (blob 14a0cc1615a6d282c154441e460fa4381c27b56f). They lacked a rights check before assembly. Both artifacts still reported unexpired. No push runs for afa2dd9. No download or removal. Cached bodies and saved indices can survive upstream withdrawal.

Added a mandatory step before assembleDebug and artifact upload in android-debug.yml. Parsed the YAML and executed its check block locally. Active gate passed on empty index, then held gate stopped the shell with exit 1 and 174 issues. No validator changed. This protects future runs of the updated workflow only. Historical reruns, other build routes, Git objects and installed caches remain open.

Separately, 57 held revisions and 1,575 rows passed integrity. Unindexed review failed (515 URLs, 212 scoped verified, 227 link_only, 72 blocked, four pending). UPC and Galicia import checks still held across 398 overlapping rows. Context review failed with 48 unmatched and 364 primary-verified rows carrying unresolved secondary references. No primary rows remain pending, but 713 link_only and 222 blocked primary rows still require exclusion or permission. Next examine the four remaining references and release paths. No APK or catalogue release.

## 2026-12-28 · Retroactive audit 17 · HOLD

[Cross-country reference assets](ATTRIBUTIONS.md#offline-reference-assets--2026-12-28) reviewed separately from the 523 educational URLs. No status changes. Direct retrieval of the three DOGV originals and Galicia landing page failed. Official searches returned other publications or the different Galicia curriculum path. Keep all four pending. Counts remain 216 scoped verified, 230 link_only, 73 blocked and four pending.

### Provenance outside the pack index

The [geography file](https://github.com/blas-llavero/lectav/commit/2847a09d0b73e2cf120614b54cef0e61f1e689a2) and [accompanying notice](https://github.com/blas-llavero/lectav/commit/781f41d013027260e09853c003ad42f5b67c232f) entered separately. GitHub returned 422 for the stated upstream commit fef8434c1d8b41a0f2fe298712afb6bea13bdce1 and 404 for LICENSE.txt at that ref. This does not establish that it never existed. The MIT notice text matches comparison blob 09c3a5aeaec08fa1076683317affc61a2a20d81f. Locate the original snapshot or reliable revision mapping before clearance. The [language mapping change](https://github.com/blas-llavero/lectav/commit/257e8da68587b3fb09d2a86e4d5f12335dad0f51) includes Unicode notice blob f56d93a38302cbedd632a983d2d2eaa8ac34970a, matching upstream 49.0.0. Verify derivation separately.

New standalone audit `node catalogue/audit-reference-assets.mjs` checks four source fingerprints, 249 codes, 4,219 region rows and 247 distinct language suggestions. AQ and HM have no mapping. An altered temporary notice was rejected. The restored baseline passes identity checks but returns 1 for the documented provenance hold. No automatic release on matching hashes.

[51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) and [50900381639](https://github.com/blas-llavero/lectav/actions/runs/50900381639) still list unexpired artifacts. All four reference files matched 25e87bd at the first build source. All four paths returned 404 at the second. No binaries downloaded or removed. No push runs for 25e87bd. Cached pack bodies and annual snapshots remain separate concerns.

Active gate passed on empty index. Integrity passed for 57 held revisions and 1,575 rows. Held check failed with 174 issues. Unindexed review failed across 515 URLs. Import check still held across 398 overlapping UPC and Galicia rows. Context review failed with 48 unmatched and 364 primary-verified rows carrying unresolved additional references. No new data, builds or releases.

## 2026-12-28 · Retroactive audit 18 · HOLD

### Geographic provenance correction

Audit 17 queried a file object as a commit. The [upstream commit](https://github.com/country-regions/country-region-data/commit/1f21157a8d4e184fcfe0e85b3e9cd773d8a08053) contains data.json with exactly the recorded Git blob ID fef8434c1d8b41a0f2fe298712afb6bea13bdce1. Independently computed the same ID from file bytes. The [README](https://github.com/country-regions/country-region-data/blob/1f21157a8d4e184fcfe0e85b3e9cd773d8a08053/README.md) identifies data.json as the source. Reviewed the MIT notice and package declaration before comparison. The bundled notice retains the upstream copyright and permission text. Corrected the two identifier labels without changing geography, adding source data or asserting a unique download revision.

Run `node catalogue/audit-reference-assets.mjs /path/to/reviewed-checkout` with that local upstream revision. The offline comparison matched every country name and code and all retained region pairs. Of 4,429 original region rows, 178 lacked codes across 31 countries. Spain's 55 were replaced with 19, and four UK entries precede the original 217. Result: 4,219. The test rejected independent byte changes to the source file and licence. A successful match still exits 1 on the separate distribution hold. Verify the local additions, database rights, language derivation and actual packaged notices before release.

### Outstanding reviews

[51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) used the earlier notice at source level. [50900381639](https://github.com/blas-llavero/lectav/actions/runs/50900381639) returned 404 for that path. Both artifacts remained unexpired. No binary inspected or removed. No push runs returned for abb1414. Saved pack bodies and independent annual feeds remain open.

The Galicia path and three DOGV URLs were unavailable directly. Search returned a different Xunta landing path and no matching DOGV originals. No status change. Across 249 registers and 523 URLs, 216 scoped verified, 230 link_only, 73 blocked and four pending. Active check passed on empty index. Integrity passed on 57 held revisions and 1,575 rows. Held check failed with 174 issues, unindexed review failed across 515 URLs, UPC and Galicia input review remained held across 398 overlapping rows and context review failed with 48 unmatched and 364 primary-verified rows with unresolved secondary references. Continue with the four originals and remaining release conditions. No APK or catalogue release.

## 2026-12-28 · Retroactive audit 19 · HOLD

### Cross-country language suggestions · pending

Unicode, Inc. (US), CLDR JSON 49.0.0, [territoryInfo](https://github.com/unicode-org/cldr-json/blob/a4b67247b446fd51b475991017a2481911210c60/cldr-json/cldr-core/supplemental/territoryInfo.json), blob 4bee3ddc0c987adcf4d66130c74fb1e973a314d6. The [release licence](https://github.com/unicode-org/cldr-json/blob/a4b67247b446fd51b475991017a2481911210c60/LICENSE) matches the bundled notice byte for byte. [Terms](https://www.unicode.org/copyright.html) cover GitHub products and defer to specific exceptions. Section 9 specifies US and California law, California venues and local compliance. Unicode-3.0 allows adaptation, redistribution and commercial sale of covered data subject to notice retention and promotion restrictions (see [attributions](ATTRIBUTIONS.md)). No separate database grant confirmed. Only individual file review. No clearance for automated collection, other files or redistribution of the application.

Run `node catalogue/audit-language-origin.mjs /path/to/territoryInfo.json` offline with the pinned file. A changed byte failed the digest check. Original comparison reached the intended exit 1 hold. Of 247 existing mappings, 237 uniquely maximize population percentage, three more follow by preferring official or de facto official entries. BA, MW, NO, NU, RS, SD and TL remain tied after that preference. Each choice is consistent with the candidates but the final rule is undocumented. AQ and HM only have undetermined language. This does not establish historical acquisition or provenance of the English display labels. Review those labels and outstanding exceptions next.

### Distribution and education sources

[51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) has the identical Kotlin mapping at its source revision. [50900381639](https://github.com/blas-llavero/lectav/actions/runs/50900381639) returned 404 for this path. Artifacts 17912360650 and 17481805681 reported unexpired. Binary contents unconfirmed. No push runs returned for a992901. CataloguePacks still merges the saved index and reads saved bodies from lectav_pack_files. The empty shipped index cannot clear these copies. Preserve the hold pending cache, annual feed and artifact review.

Four original ES URLs remain inaccessible via the review tool. The [Xunta landing page](https://www.edu.xunta.gal/fp/curriculos) does not establish identity with the recorded FP path. DOGV 2022/7571, 2026/20810 and 2026/21223 remain unconfirmed. No reclassification. Integrity passed for 249 registers, 523 sources (216 scoped verified, 230 link_only, 73 blocked, 4 pending), 57 held revisions and 1,575 rows. Active metadata passed on the empty index. Held check failed with 174 issues. Unindexed review remains held across 515 URLs. UPC and Galicia local inputs cover 398 overlapping held rows. Context check found 48 unmatched and 364 primary-verified rows with unresolved secondary sources. No imports or releases.

## 2026-12-28 · Retroactive audit 20 · HOLD

### English labels in CountryLanguage.kt · pending

Cross-country reference material outside the educational source counts. Compared two individual files from Unicode, Inc. (US), CLDR JSON 49.0.0, [languages](https://github.com/unicode-org/cldr-json/blob/a4b67247b446fd51b475991017a2481911210c60/cldr-json/cldr-localenames-full/main/en/languages.json) and [scripts](https://github.com/unicode-org/cldr-json/blob/a4b67247b446fd51b475991017a2481911210c60/cldr-json/cldr-localenames-full/main/en/scripts.json). The pinned [release licence](https://github.com/unicode-org/cldr-json/blob/a4b67247b446fd51b475991017a2481911210c60/LICENSE) matches the asset. [Terms](https://www.unicode.org/copyright.html) specify US and California law and release-specific exceptions. [Unicode-3.0](https://www.unicode.org/license.txt) permits modification, redistribution and commercial sale of covered data with notice retention. Keep [attribution](ATTRIBUTIONS.md) and respect promotional restrictions. Separate database rights, acquisition path and packaging remain unresolved. No systematic retrieval or release clearance.

Run `node catalogue/audit-language-labels.mjs /path/to/cldr-localenames-full/main/en` offline. All 102 used tags have one label. 98 exact matches, two consistent with language plus script names (ms-Arab and sr-Latn), two absent by key (apc and mey). The two individual SIL code pages were unavailable through the review tool. Trace those labels to the original generation inputs next. A text match alone cannot attribute a label. Both single-file mutation tests rejected modified bytes. Original inputs reached the intended exit 1 hold.

### Historical annual cache exposure

[Run 51947877126](https://github.com/blas-llavero/lectav/actions/runs/51947877126) had the same AnnualCatalogue.kt blob d69891a294d97f97420b02a5f85cf213650a7072 as 409e6bd. [Run 50900381639](https://github.com/blas-llavero/lectav/actions/runs/50900381639) returned 404 for that source path. Both artifacts reported unexpired. Binary inclusion and device state unknown. The source loads saved raw responses from catalogue-ES-CT-{feed}.json before checking connectivity and returns on a matching cycle. This bypasses any change to the pack index. SOC eed3-6eca and FP qa4t-5ptr remain link_only. School reads ES-CT.json with two blocked and two link_only references. Review callers and offline reuse before any release. No live feed queries or deletions.

The Xunta FP original and all three DOGV originals remain inaccessible here. No permission inferred. Integrity passed across 249 registers, 523 sources (216 scoped verified, 230 link_only, 73 blocked and four pending), 57 held revisions and 1,575 rows. Active check passed on {}. Held check failed with 174 issues. Unindexed review remains held across 515 URLs. UPC and Galicia inputs overlap 398 held rows. Context check still reports 48 unmatched and 364 primary-verified rows with unresolved secondary references.
