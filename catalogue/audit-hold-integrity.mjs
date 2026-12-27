#!/usr/bin/env node
// Audit only. A matching Git blob identifies a revision, never a permission.
import assert from 'node:assert/strict'
import {readFileSync, readdirSync} from 'node:fs'
import {createHash} from 'node:crypto'
import {fileURLToPath} from 'node:url'
import {join} from 'node:path'

const root = fileURLToPath(new URL('../', import.meta.url))
const read = file => JSON.parse(readFileSync(join(root, file), 'utf8'))
const {held} = read('catalogue/distribution-hold.json')
const packs = 'app/src/main/assets/packs'
const index = read(packs + '/index.json')
const countries = read('app/src/main/assets/geo/country-regions.json').countries
const ids = new Set()
const files = new Set(['index.json'])
const urls = new Set()
const totals = {verified: 0, link_only: 0, blocked: 0, pending: 0}
let rows = 0

for (const {c} of countries) {
  const register = read('catalogue/countries/' + c + '/sources.json')
  for (const {source_url, status} of register.sources) {
    assert.ok(Object.hasOwn(totals, status), c + ' unknown status')
    assert.ok(source_url && !urls.has(source_url), c + ' missing or duplicate source')
    urls.add(source_url)
    totals[status]++
  }
  for (const {id, scope, version, blobSha, courses} of register.initialIndexedPacks) {
    assert.ok(/^[a-z0-9-]+$/.test(id) && Number.isInteger(version) && version > 0)
    assert.equal(scope.split('-')[0], c, id)
    assert.ok(!ids.has(id) && !Object.hasOwn(index, id), id + ' duplicated or active')
    assert.deepEqual(held[id], [scope, version], id)
    const file = id + '-' + version + '.json'
    const bytes = readFileSync(join(root, packs, file))
    const blob = createHash('sha1').update('blob ' + bytes.length + '\0').update(bytes).digest('hex')
    assert.equal(blob, blobSha, file + ' revision mismatch')
    assert.equal(JSON.parse(bytes).courses.length, courses, file)
    ids.add(id)
    files.add(file)
    rows += courses
  }
}
assert.deepEqual(ids, new Set(Object.keys(held)))
assert.deepEqual(new Set(readdirSync(join(root, packs))), files, 'Unexpected pack directory contents')
assert.deepEqual(index, {}, 'Distribution hold requires empty index')
console.log({countries: countries.length, sources: urls.size, totals, held: ids.size, rows})
