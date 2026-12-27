#!/usr/bin/env node
// Offline supplementary audit. Never downloads data or authorizes distribution.
import fs from 'node:fs'
const root=new URL('../',import.meta.url)
const read=p=>fs.readFileSync(new URL(p,root),'utf8')
const json=p=>JSON.parse(read(p))
const kt='app/src/main/java/com/blasllavero/lectav/'
const refs=new Map()
function track(url,location) {
  if(typeof url!=='string'||!url.startsWith('https://')) throw Error(location)
  if(!refs.has(url)) refs.set(url,new Set())
  refs.get(url).add(location)
}
function visit(obj,loc) {
  if(typeof obj==='string' && obj.startsWith('https://')) track(obj,loc)
  else if(obj && typeof obj==='object') for(const v of Object.values(obj)) visit(v,loc)
}
const registry=new Map()
for(const {c} of json('app/src/main/assets/geo/country-regions.json').countries) {
  for(const s of json('catalogue/countries/'+c+'/sources.json').sources) {
    if(registry.has(s.source_url)) throw Error('Cross-register duplicate: '+s.source_url)
    registry.set(s.source_url,s)
  }
}
const coverage=json('catalogue/coverage.json')
visit(coverage,'coverage')
for(const p of json('catalogue/ES-CT.json').programmes) track(p.sourceUrl,'ES-CT')
for(const t of Object.values(json('app/src/main/assets/territories.json')))
  for(const row of t.courses) track(row[3],'base')
const annual=read(kt+'AnnualCatalogue.kt')
function constant(key) {
  const match=annual.match(new RegExp('const val '+key+'\\s*=\\s*"([^"]+)"'))
  if(!match) throw Error('Review AnnualCatalogue.kt: '+key)
  return match[1]
}
for(const feed of ['SOC','FP']) track(constant('portal')+'/d/'+constant(feed),feed)
for(const [,url] of read(kt+'CurriculumCatalogue.kt').matchAll(/"(https:\/\/[^"]+)"/g)) track(url,'Kotlin')
for(const [,url] of read('catalogue/import-galicia.mjs').matchAll(/"fp\d+":\s*"(https:\/\/[^"]+)"/g)) track(url,'Galicia')
for(const stage of ['grau','master']) for(const plan of coverage.inventories['ES-CT'][stage].plans)
  if(plan.source?.startsWith('https://www.upc.edu/')) track(plan.source,'UPC')
for(const [,url] of read(kt+'StageCatalogue.kt').matchAll(/"(https:\/\/[^"]+)"/g)) track(url,'StageCatalogue')
for(const [,url] of read(kt+'FpCatalunyaCatalogue.kt').matchAll(/"(https:\/\/[^"]+)"/g)) track(url,'FpCatalunyaCatalogue')
const counts={}
for(const [url,locations] of refs) {
  const s=registry.get(url)
  const status=s?.status??'missing'
  for(const key of ['unique',...locations]) {
    const row=counts[key]??={}
    row[status]=(row[status]??0)+1
  }
  if(!s) console.error('Missing register entry',url)
  if(status!=='verified'||s?.release_hold) process.exitCode=1
}
console.log(JSON.stringify(counts))
if(process.exitCode) console.error('HOLD: unindexed source or release reviews remain open.')
