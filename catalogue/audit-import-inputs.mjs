#!/usr/bin/env node
// Offline provenance only. Never fetch, run an importer, or clear a release.
import { readFileSync } from 'node:fs'
import { createHash } from 'node:crypto'
import assert from 'node:assert/strict'
const read = path => readFileSync(new URL(path, import.meta.url))
const json = path => JSON.parse(read(path))
const packs = '../app/src/main/assets/packs/'
const registry = new Map(json('countries/ES/sources.json').sources.map(s => [s.source_url,s]))
const held = json('distribution-hold.json').held
const counts = {}
function inspect(id, allowed) {
  const [scope,version] = held[id]
  assert(scope.startsWith('ES-'))
  const rows = json(packs + id + '-' + version + '.json').courses
  assert(rows.length)
  const seen = new Set()
  for (const row of rows) {
    const url = row[3]
    assert(allowed.has(url), id + ': unexpected source ' + url)
    seen.add(url)
    const source = registry.get(url)
    assert(source, id + ': unregistered ' + url)
    counts[source.status] = (counts[source.status] ?? 0) + 1
    if (source.status !== 'verified' || source.release_hold) process.exitCode = 1
  }
  console.log(id, rows.length, 'rows,', seen.size, 'source URLs')
  return seen
}
const plans = json('coverage.json').inventories['ES-CT']
const upc = json('upc-20261227.json')
const urls = new Set()
for (const stage of ['grau','master']) for (const plan of plans[stage].plans) {
  const code = plan.source?.match(/^https:\/\/www\.upc\.edu\/(?:grau|master)\/ca\/(\d+)[./]/)?.[1]
  if (code && Object.hasOwn(upc,code)) {
    assert(Array.isArray(upc[code]) && upc[code].length)
    urls.add(plan.source)
  }
}
assert.equal(urls.size,Object.keys(upc).length)
assert.deepEqual(inspect('cat-upc-plans',urls),urls)
const manifest = json('galicia-20261217/tables.json')
const roots = new Map([...read('import-galicia.mjs').toString().matchAll(/"(fp\d+)":\s*"(https:\/\/[^"]+)"/g)].map(m=>[m[1],m[2]]))
const targets = {fp21:['gb'],fp22:['cm'],fp23:['cs'],fp24:['gm','gs']}
assert.deepEqual(Object.keys(manifest).sort(),Object.keys(targets).sort())
assert.equal(roots.size,Object.keys(targets).length)
for (const [file,ids] of Object.entries(targets)) {
  const bytes = read('galicia-20261217/'+file+'.tsv')
  assert.equal(createHash('sha256').update(bytes).digest('hex'),manifest[file],file)
  assert(roots.has(file))
  const pages = new Set(bytes.toString().trimEnd().split('\n').map(line => {
    const page = line.split('\t',1)[0]
    assert(/^[1-9]\d*$/.test(page))
    return roots.get(file)+'#page='+page
  }))
  for (const id of ids) inspect('galicia-fp-'+id,pages)
}
console.log('Overlapping held pack row counts by source status', counts)
if (process.exitCode) console.error('HOLD: unresolved source or release conditions.')
