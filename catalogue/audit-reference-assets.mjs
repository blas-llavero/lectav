#!/usr/bin/env node
// Offline source identity check. A match does not authorize distribution.
import {readFileSync} from 'node:fs'
import {createHash} from 'node:crypto'
import assert from 'node:assert/strict'

const root = new URL('../app/src/main/', import.meta.url)
function checked(file, digest) {
  const bytes = readFileSync(new URL(file, root))
  assert.equal(createHash('sha256').update(bytes).digest('hex'), digest,
    'Review changed reference or notice: ' + file)
  return bytes.toString('utf8')
}

const geo = JSON.parse(checked('assets/geo/country-regions.json',
  '1545521fa7e0622452bac3b9fee8afae96d3603acae188a2e4cb84409deb08d0'))
const notice = checked('assets/geo/LICENSE_country-region-data.txt',
  '77e2bc5e3611278ac22cc9aa638fcb2c7446be8be68718945b17bd10bbd05e8c')
checked('assets/UNICODE-LICENSE.txt',
  '220ba0e1c43b99530d2d5bdb892a99dca0989414f51ab695ecd90163eaa1ec3b')
const language = checked('java/com/blasllavero/lectav/CountryLanguage.kt',
  '57857c20153c02a38373d979e299df261671c2be668902a67b46ae6eadc7ab01')
const codes = new Set(geo.countries.map(row => row.c))
assert.equal(codes.size, geo.countries.length)
const mapped = new Set()
for (const [, group] of language.matchAll(/add\("[A-Za-z-]+", "([A-Z ]+)"\)/g)) {
  for (const code of group.split(' ')) {
    assert.ok(codes.has(code) && !mapped.has(code), 'Unexpected mapping: ' + code)
    mapped.add(code)
  }
}
const unmapped = [...codes].filter(code => !mapped.has(code)).sort()
assert.deepEqual(unmapped, ['AQ', 'HM'])
const revision = notice.match(/Verified upstream commit: ([a-f0-9]{40})/)[1]
const blob = notice.match(/Original data.json blob: ([a-f0-9]{40})/)[1]
assert.equal(revision, '1f21157a8d4e184fcfe0e85b3e9cd773d8a08053')
assert.equal(blob, 'fef8434c1d8b41a0f2fe298712afb6bea13bdce1')

// Optional local checkout of the reviewed MIT dataset. No network or import.
const args = process.argv.slice(2)
assert.ok(args.length <= 1, 'Expected at most one upstream directory')
if (args.length) {
  const raw = readFileSync(args[0] + '/data.json')
  const licence = readFileSync(args[0] + '/LICENSE.txt')
  assert.equal(createHash('sha256').update(licence).digest('hex'),
    'a02cfcf8c0671fd1322ef45356e027407104305fc5222bf6a13a534e2f82e1b5')
  assert.ok(notice.includes(licence.toString('utf8').trim()))
  assert.equal(createHash('sha1').update('blob ' + raw.length + '\0').update(raw).digest('hex'), blob)
  const source = JSON.parse(raw)
  assert.equal(source.length, codes.size)
  const remaining = new Set(codes)
  let omitted = 0
  for (const country of source) {
    const code = country.countryShortCode
    assert.ok(remaining.delete(code), 'Unknown or duplicate country ' + code)
    const local = geo.countries.find(row => row.c === code)
    assert.equal(local.n, country.countryName)
    const regions = country.regions.filter(row => row.shortCode).map(row => [row.shortCode, row.name])
    omitted += country.regions.length - regions.length
    if (code === 'ES') {
      assert.equal(regions.length, 55)
      assert.equal(local.r.length, 19)
      continue // replacement list is covered by the local fingerprint only
    }
    const offset = code === 'GB' ? 4 : 0
    if (offset) assert.deepEqual(local.r.slice(0, offset).map(row => row[0]), ['ENG','SCT','WLS','NIR'])
    assert.deepEqual(local.r.slice(offset), regions, 'Region mismatch in ' + code)
  }
  assert.equal(remaining.size, 0)
  assert.equal(omitted, 178)
  console.log('Upstream blob, notice and retained rows matched')
}
console.log({countries: codes.size,
  regionRows: geo.countries.reduce((n, row) => n + row.r.length, 0),
  languageMappings: mapped.size, unmapped, revision, blob})
console.error('HOLD: review local adaptations, database rights and packaged notices separately.')
process.exitCode = 1
