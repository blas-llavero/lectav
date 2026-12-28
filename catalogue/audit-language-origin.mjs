// Offline comparison only. Never fetch, import or authorize distribution.
import assert from 'node:assert/strict'
import {readFileSync} from 'node:fs'
import {createHash} from 'node:crypto'

function pinned(path, digest) {
  const bytes = readFileSync(path)
  assert.equal(createHash('sha256').update(bytes).digest('hex'), digest, 'Changed input: ' + path)
  return bytes.toString('utf8')
}
assert.ok(process.argv[2], 'Supply CLDR JSON 49.0.0 supplemental/territoryInfo.json')
const data = JSON.parse(pinned(process.argv[2],
  'c8aa7654c87de234118f14ada0e1466eb09467bed4048da7eab3e7e63ffe335d')).supplemental
assert.equal(data.version._cldrVersion, '49')
const root = new URL('../app/src/main/', import.meta.url)
pinned(new URL('assets/UNICODE-LICENSE.txt', root),
  '220ba0e1c43b99530d2d5bdb892a99dca0989414f51ab695ecd90163eaa1ec3b')
const language = pinned(new URL('java/com/blasllavero/lectav/CountryLanguage.kt', root),
  '57857c20153c02a38373d979e299df261671c2be668902a67b46ae6eadc7ab01')
const remaining = new Set(JSON.parse(pinned(new URL('assets/geo/country-regions.json', root),
  '1545521fa7e0622452bac3b9fee8afae96d3603acae188a2e4cb84409deb08d0')).countries.map(x => x.c))
let unique = 0, byStatus = 0
const ambiguous = []
for (const [, tag, group] of language.matchAll(/add\("([A-Za-z-]+)", "([A-Z ]+)"\)/g)) {
  for (const code of group.split(' ')) {
    assert.ok(remaining.delete(code), 'Unknown or duplicate country ' + code)
    const rows = Object.entries(data.territoryInfo[code].languagePopulation)
    const best = Math.max(...rows.map(([, x]) => Number(x._populationPercent)))
    const top = rows.filter(([, x]) => Number(x._populationPercent) === best)
    const official = top.filter(([, x]) => ['official', 'de_facto_official'].includes(x._officialStatus))
    const candidates = official.length ? official : top
    assert.ok(candidates.some(([key]) => key.replaceAll('_', '-') === tag), code)
    if (top.length === 1) unique++
    else if (candidates.length === 1) byStatus++
    else ambiguous.push(code)
  }
}
assert.deepEqual([...remaining].sort(), ['AQ', 'HM'])
for (const code of remaining) {
  assert.deepEqual(Object.keys(data.territoryInfo[code].languagePopulation), ['und'])
}
assert.equal(unique, 237)
assert.equal(byStatus, 3)
assert.deepEqual(ambiguous.sort(), ['BA', 'MW', 'NO', 'NU', 'RS', 'SD', 'TL'])
console.log({unique, byStatus, ambiguous, undetermined: remaining.size})
console.error('HOLD: unresolved tie rules, database rights and packaging evidence.')
process.exitCode = 1
