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
