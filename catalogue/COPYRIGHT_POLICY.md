# LECTAV · Copyright and data reuse policy

Effective 2026-12-27. Code and third-party data have separate rights. The repository's existing GPL-3.0 LICENSE remains unchanged. This policy is a conservative publication process, not a legal opinion.

## Before acquisition or publication

1. Check the original source, rights holder, applicable jurisdiction, license/permission scope and terms of access; distinguish facts, copyrighted expression, database structure, and substantial or repeated extraction. Public availability, an official URL, educational purpose or a public university do not alone grant reuse.
2. Do not scrape or store substantial/repeated datasets, source tables, PDFs, or copied teaching guides without documented permission or another established legal basis. Respect access terms and technical restrictions. Never circumvent access controls.
3. Record evidence at `countries/CC/sources.json` for the precise source and the actual material being reused. Review copyright and database rights separately. Use a documented license or legal basis allowing redistribution, adaptation and commercial use; do not assume a license for one page covers another. Prefer CC0, CC BY or compatible open data. Assess share-alike obligations separately and preserve license notices. No NC or ND data in the reusable catalogue.
4. Unknown or ambiguous rights: mark pending/link_only; use only individual factual references and links without reproducing substantial lists or content. Forbidden: blocked. Do not put pending, link_only or blocked content in downloadable packs, source imports, inventories, or APKs. Do not imply links are always lawful if knowingly directed to infringing material.
5. For verified reusable material, include attribution (creator/rightsholder, title, source, license/permission, changes), license URL or authoritative legal basis, jurisdiction, scope, access terms, database rights assessment, review date and evidence URL. Only use independently written descriptions or licensed text. A machine check validates metadata, not legal correctness.
6. Apply the same review to every data source, historical version, base assets, import input/output and coverage inventory. A source may be verified for limited facts but not for mass extraction. Never transfer GPL rights to third-party content unilaterally.

## Existing data and incident response

The initial source register is an inventory of CURRENT indexed packs, not approval. All imported records begin pending. Review university and bulk import sources first, then all others. Record results in the country register. Existing pending packs are not certified; do not republish, build new APK distributions containing them, or copy data into new locations. Prioritize a coordinated release/index/cache remediation and consult maintainers on historical copies and releases. An index removal does not erase public Git objects, tags, released APKs or cached copies. Do not rewrite history without specific authorization.

For credible rights complaints, document the affected source, pause redistribution, assess/remove the disputed data and all affected versions and release artifacts, retain only permitted references, and report resolution. Contact the repository maintainer through GitHub (avoid posting private or protected evidence publicly).

## Validation

Run `node catalogue/check-data-rights.mjs` before publishing a catalogue or release. The check fails if any active indexed pack source lacks complete verified metadata; it is deliberately fail-closed. It does not evaluate the truth of evidence, non-indexed content, or local law. Review those manually. No bypass to meet catalogue targets.
