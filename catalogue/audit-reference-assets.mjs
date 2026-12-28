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
  '556815164176e2e805693c69eb919edfff0e35918276600df379266378d32f26')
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
console.log({countries: codes.size,
  regionRows: geo.countries.reduce((n, row) => n + row.r.length, 0),
  languageMappings: mapped.size, unmapped,
  claimedRevision: notice.match(/Original commit: ([a-f0-9]{40})/)[1]})
console.error('HOLD: upstream geographic revision unresolved. Check actual packaged notices separately.')
process.exitCode = 1
