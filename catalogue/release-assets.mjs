// SPDX-License-Identifier: GPL-3.0-or-later
// Generate a separate Android asset tree. No remote access, no changes to the archive.
import fs from 'node:fs'
import assert from 'node:assert/strict'
import {createHash} from 'node:crypto'
import {execFileSync} from 'node:child_process'
import {fileURLToPath} from 'node:url'
process.chdir(fileURLToPath(new URL('../',import.meta.url)))
const read=p=>fs.readFileSync(p,'utf8')
const json=p=>JSON.parse(read(p))
const root='app/src/main/assets/'
const dest='app/build/reviewedAssets/'
const pins=json('catalogue/release-pins.json')
const checked=p=>{
  const hash=createHash('sha256').update(fs.readFileSync(p)).digest('hex')
  assert.equal(hash,pins[p],'Unreviewed change: '+p)
  return read(p)
}
execFileSync(process.execPath,['catalogue/check-data-rights.mjs'],{stdio:'inherit'})
assert.deepEqual(json(root+'packs/index.json'),{})
for(const p of Object.keys(pins))checked(p)
const kt='app/src/main/java/com/blasllavero/lectav/'
const credits=new Set()
function verify(country,url){
  const reg=json('catalogue/countries/'+country+'/sources.json')
  const s=reg.sources.find(x=>x.source_url===url)
  assert.equal(s?.status,'verified',url)
  for(const key of ['redistribution_allowed','adaptation_allowed','commercial_use_allowed'])assert.equal(s[key],true,url)
  for(const key of ['license','license_url','rights_holder','jurisdiction','scope','legal_basis','access_terms','database_rights','attribution','evidence_url','last_verified'])
    assert(s[key]?.trim()&&!/^(unknown|pending|n\/a|tbd)$/i.test(s[key]),url+' '+key)
  assert(!/\b(NC|ND)\b/i.test(s.license))
  assert(/^https:\/\//.test(s.license_url)&&/^https:\/\//.test(s.evidence_url))
  credits.add([s.attribution,url,s.license,s.license_url].join('\n'))
}
const data=JSON.parse(checked(root+'territories.json'))
assert.deepEqual(Object.keys(data).sort(),['ES','FR'])
const stage=checked(kt+'StageCatalogue.kt')
verify('ES',stage.match(/const val boe="([^"]+)"/)[1])
assert.equal(stage.match(/certificate\("IFCT/g)?.length,6)
const regional=[]
for(const id of ['es-bach','es-cert-ifc','es-infantil','es-mefd-fp-ifc','es-mefd-bach','es-grado-c-ifc']){
  const pack=JSON.parse(checked(root+'packs/'+id+'-1.json'))
  if(id.startsWith('es-mefd-')||id==='es-grado-c-ifc')regional.push(pack)
  else {
    Object.assign(data.ES.stages,pack.stages)
    for(const row of pack.courses){
      row[2]+=' · BOE'
      data.ES.courses.push(row)
    }
  }
}
data.ES.scope='BOE · referència estatal · mínims per cicle i plans de referència, no oferta regional'
data.FR.scope='Éduscol · adaptation LECTAV · heures annuelles indicatives sur 36 semaines'
const ids=new Set()
const validate=(cc,pack)=>{
  for(const [stage,id,name,url,modules] of pack.courses){
    assert(pack.stages[stage]&&name&&modules.length)
    const key=[cc,stage,id].join('/')
    assert(!ids.has(key),key)
    ids.add(key)
    verify(cc,url)
  }
}
validate('ES',data.ES)
validate('FR',data.FR)
const ministry={stages:{},courses:[]}
for(const p of regional){
  validate('ES',p)
  Object.assign(ministry.stages,p.stages)
  ministry.courses.push(...p.courses)
}
for(const area of ['ES-CE','ES-ML']){
  data[area]={scope:'BOE · estatal + MEFD · '+area,stages:{...data.ES.stages,...ministry.stages},
    courses:[...data.ES.courses,...ministry.courses]}
}
assert.equal(ids.size,84)
console.log(ids.size+' directory programmes + 6 statutory certificate plans, '+credits.size+' sources')
fs.rmSync(dest,{recursive:true,force:true})
fs.mkdirSync(dest+'geo',{recursive:true})
for(const p of ['geo/country-regions.json','geo/LICENSE_country-region-data.txt','UNICODE-LICENSE.txt']){
  checked(root+p)
  fs.copyFileSync(root+p,dest+p)
}
fs.cpSync(root+'math',dest+'math',{recursive:true})
fs.writeFileSync(dest+'territories.json',JSON.stringify(data))
fs.writeFileSync(dest+'catalogue-notices.txt','LECTAV · selecció, traducció i adaptació no oficial. Reviseu la vigència i les opcions del centre.\nFrance · conversion indicative sur 36 semaines.\n\n'+[...credits].join('\n\n'))
