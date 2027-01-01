// SPDX-License-Identifier: GPL-3.0-or-later
// Read-only historical comparison. No export, execution of old code or release approval.
// node catalogue/audit-053-054.mjs <historical checkout> <archived APK>
import fs from 'node:fs'
import path from 'node:path'
import {createHash} from 'node:crypto'
import {execFileSync} from 'node:child_process'
import assert from 'node:assert/strict'

const [root, apk] = process.argv.slice(2)
assert(root && apk, 'Expected historical checkout and archived APK')
const hash = bytes => createHash('sha256').update(bytes).digest('hex')
const read = file => fs.readFileSync(path.resolve(root, file))
const pins = read('catalogue/release-pins.json')
assert.equal(hash(pins), '4fdbfc5f4efaf73ce2323eaa096f941e19062b8bc2b6f5aa58dee23f7c73112d')
assert.equal(hash(read('catalogue/release-assets.mjs')), '987c3ec133286d4b83d045a491258fa87c3fb290b8135a52a1e786c3337b86ca')
const inventory = JSON.parse(pins)
function checked(file) {
  const bytes = read(file)
  assert.equal(hash(bytes), inventory[file], file)
  return bytes.toString('utf8')
}
const asset = file => JSON.parse(checked('app/src/main/assets/' + file))
const data = asset('territories.json')
const regional = {stages:{}, courses:[]}
for (const id of ['es-bach','es-cert-ifc','es-infantil','es-mefd-fp-ifc','es-mefd-bach','es-grado-c-ifc']) {
  const pack = asset('packs/' + id + '-1.json')
  const target = id.startsWith('es-mefd-') || id === 'es-grado-c-ifc' ? regional : data.ES
  Object.assign(target.stages, pack.stages)
  for (const row of pack.courses) {
    if (target === data.ES) row[2] += ' · BOE'
    target.courses.push(row)
  }
}
data.ES.scope = 'BOE · referència estatal · mínims per cicle i plans de referència, no oferta regional'
data.FR.scope = 'Éduscol · adaptation LECTAV · heures annuelles indicatives sur 36 semaines'
const registers = {
  ES:'620ee4825f966e1a6e4cd64b514ec49f90becf6132042c8e89d5dbcabe937fc5',
  FR:'a727b43ff5b15b72b03d200a4ceb59ef01eadb17ef7566ebf3e9bb83fb3cea82'
}
const sources = new Map()
const credits = new Set()
function credit(country, url) {
  if (!sources.has(country)) {
    const bytes = read('catalogue/countries/' + country + '/sources.json')
    assert.equal(hash(bytes), registers[country], country)
    sources.set(country, JSON.parse(bytes).sources)
  }
  const record = sources.get(country).find(x => x.source_url === url)
  assert(record, 'Missing historical source')
  credits.add([record.attribution,url,record.license,record.license_url].join('\n'))
}
const stage = checked('app/src/main/java/com/blasllavero/lectav/StageCatalogue.kt')
credit('ES', stage.match(/const val boe="([^"]+)"/)[1])
for (const [country, group] of [['ES',data.ES],['FR',data.FR],['ES',regional]]) {
  for (const row of group.courses) credit(country,row[3])
}
for (const area of ['ES-CE','ES-ML']) {
  data[area] = {scope:'BOE · estatal + MEFD · ' + area, stages:{...data.ES.stages,...regional.stages},
    courses:[...data.ES.courses,...regional.courses]}
}
const notices = 'LECTAV · selecció, traducció i adaptació no oficial. Reviseu la vigència i les opcions del centre.\nFrance · conversion indicative sur 36 semaines.\n\n' + [...credits].join('\n\n')
for (const [file, value] of [['territories.json',JSON.stringify(data)],['catalogue-notices.txt',notices]]) {
  const bytes = execFileSync('unzip',['-p',path.resolve(apk),'assets/' + file],{stdio:['ignore','pipe','ignore']})
  assert.equal(hash(bytes), hash(value), file)
  console.log(file,hash(bytes))
}
console.log('Historical match only. No rights or release decision.')
