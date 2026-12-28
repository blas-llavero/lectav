// Offline comparison of existing labels. No fetch, import or distribution.
import assert from 'node:assert/strict'
import {readFileSync} from 'node:fs'
import {createHash} from 'node:crypto'
import {join} from 'node:path'

function pinned(path, sha) {
  const bytes = readFileSync(path)
  assert.equal(createHash('sha256').update(bytes).digest('hex'), sha, 'Changed input: ' + path)
  return bytes.toString('utf8')
}
const dir = process.argv[2]
assert.ok(dir, 'Supply CLDR JSON 49.0.0 cldr-localenames-full/main/en directory')
function names(key, sha) {
  return JSON.parse(pinned(join(dir, key + '.json'), sha)).main.en.localeDisplayNames[key]
}
const languages = names('languages', '6180f817207decbc0f9cd0deb34ed0bad3256ff4d03c3c4252706285e8636b88')
const scripts = names('scripts', '614a57f49733751c5b2d8df4bd880e5354582ee8362e47e3a2633bedc13b2403')
const root = new URL('../app/src/main/', import.meta.url)
pinned(new URL('assets/UNICODE-LICENSE.txt', root),
  '220ba0e1c43b99530d2d5bdb892a99dca0989414f51ab695ecd90163eaa1ec3b')
const source = pinned(new URL('java/com/blasllavero/lectav/CountryLanguage.kt', root),
  '57857c20153c02a38373d979e299df261671c2be668902a67b46ae6eadc7ab01')
const used = new Set([...source.matchAll(/add\("([a-zA-Z-]+)", "/g)].map(m => m[1]))
assert.equal(used.size, 102)
let exact = 0
const composite = [], unknown = []
for (const [, tag, label] of source.matchAll(/"([a-zA-Z-]+)" to "([^"]+)"/g)) {
  assert.ok(used.delete(tag), 'Duplicate or unused label ' + tag)
  const [base, script] = tag.split('-')
  if (languages[tag] === label) exact++
  else if (languages[base] && scripts[script] &&
           label === languages[base] + ' (' + scripts[script] + ' script)') composite.push(tag)
  else unknown.push(tag)
}
assert.equal(used.size, 0)
assert.equal(exact, 98)
assert.deepEqual(composite.sort(), ['ms-Arab', 'sr-Latn'])
assert.deepEqual(unknown.sort(), ['apc', 'mey'])
console.log({exact, composite, unknown})
console.error('HOLD: text matches cannot establish provenance or database rights.')
process.exitCode = 1
