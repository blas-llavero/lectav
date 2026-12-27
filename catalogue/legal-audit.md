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
