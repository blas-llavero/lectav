// SPDX-License-Identifier: GPL-3.0-or-later
// node catalogue/import-galicia.mjs [directori de sortida]
// Entrada TSV UTF-8: pàgina PDF, tabulador, línia de taula DOG. Conservar
// l'annex i la família, cada títol i des de 1) fins a la capçalera 2).
// Per actualitzar, contrastar les ordres a https://www.edu.xunta.gal/fp/curriculos-vixentes-formacion-profesional
// i revisar altes, baixes i canvis de nom abans de versionar els paquets afectats.
import { readFileSync,writeFileSync,mkdirSync,existsSync } from 'node:fs'
import { join } from 'node:path'
import { createHash } from 'node:crypto'

function extract(pages) {
  const plans = []
  let current, year, pending = '', family, annex
  for (const [page, raw] of pages) {
    const line = raw.trim().replace(/\s+/g,' ').replace(/\u0002/g,'')
    if (!line || /^(ISSN|DOG Núm|CVE-|Curso Módulo|Código Módulo)/.test(line)) continue
    if (/^ANEXO [IVXL]+$/.test(line)) { annex=line; family=null; continue }
    if (annex && !family) { family=line; continue }
    const header = line.match(/^(?:[A-Z]\) )?(CM|CS|GB|GM|GS) (.+)$/)
    if (header) {
      if (current) throw Error('Taula oberta '+current.name)
      current={page,annex,family,level:header[1],name:header[2],years:[]}
      continue
    }
    if (!current) continue
    if (/^1\) /.test(line)) {
      current.name=current.name.replace(/\.$/,'')
      year={modules:[]}
      continue
    }
    if (!year) { current.name+=' '+line; continue }
    if (/^2\) /.test(line)) {
      if (pending || year.modules.length || !current.years.length) throw Error(current.name)
      plans.push(current)
      year=current=null
      continue
    }
    if (/^Total /.test(line)) {
      year.total=Number(line.slice(6).replaceAll('.',''))
      current.years.push(year)
      year={modules:[]}
      continue
    }
    pending=(pending+' '+line).trim()
    const row=pending.match(/^(?:([123])º )?([A-Z]{2}\d{4}) (.+) (\d+)$/)
    if (!row) continue
    if (Number(row[1]||1)!==current.years.length+1) throw Error(pending)
    year.modules.push([row[2],row[3],Number(row[4])])
    pending=''
  }
  if (current || !plans.length) throw Error('Extracció incompleta')
  return plans
}

function generate(inputs) {
  const sources = {
  "fp21": "https://www.edu.xunta.gal/fp/webfm_send/12021",
  "fp22": "https://www.xunta.gal/dog/Publicados/2026/20261217/AnuncioG0761-111126-0003_gl.pdf",
  "fp23": "https://www.xunta.gal/dog/Publicados/2026/20261217/AnuncioG0761-111126-0004_gl.pdf",
  "fp24": "https://www.edu.xunta.gal/fp/webfm_send/12024"
}
  const counts = {fp21:28,fp22:58,fp23:84,fp24:36}
  const levels = {GB:'Grao básico',CM:'Grao medio',CS:'Grao superior',GM:'Especialización GM',GS:'Especialización GS'}
  const labels = {cfgm:'FP · básica, media e especialización GM',cfgs:'FP · superior e especialización GS'}
  const packs = {}, inventory = {cfgm:[],cfgs:[]}, ids = new Set(), common = new Map()
  // Stable across table reordering and changes in hours. Check renamed programmes separately.
  function key(s) {
    return [...s.normalize('NFC').toLowerCase()].reduce((h,c)=>Math.imul(h^c.codePointAt(0),16777619)>>>0,2166136261).toString(36)
  }
  const queue=[]
  for (const [file,url] of Object.entries(sources)) {
    const lines=inputs[file].trimEnd().split('\n').map(l=>{
      const [page,raw]=l.split('\t')
      if (!/^[1-9]\d*$/.test(page) || !raw) throw Error(l)
      return [Number(page),raw]
    })
    const plans=extract(lines)
    if (plans.length!==counts[file]) throw Error('Revisar DOG '+file)
    for (const p of plans) {
      const level=p.level, stage=['CS','GS'].includes(level)?'cfgs':'cfgm'
      const id='ga-'+level.toLowerCase()+'-'+key(p.name)
      const source=url+'#page='+p.page
      const totals=p.years.map(y=>y.total)
      const pattern=level==='GB'?'910,1030':level==='CM'?'960,1040':level==='CS' && p.years.length===3?'1110,1380,50':level==='CS'?'960,1040':null
      if (pattern ? totals.join()!==pattern : totals.length!==1) throw Error(id)
      const expected=totals.map((_,i)=>id+'-'+(i+1))
      if (ids.has(id)) throw Error(id)
      ids.add(id)
      const name=levels[level]+' · '+p.name
      inventory[stage].push({name,family:p.family,source,expected,hours:totals})
      queue.push({p,stage,name,source,expected})
    }
  }
  for (const {p,stage,name,source,expected} of queue) {
    const code='galicia-fp-'+p.level.toLowerCase()
    const pack=packs[code]??={scope:'Galicia · DOG 241/2026 · '+levels[p.level]+' · horas do currículo',stages:{[stage]:labels[stage]},courses:[]}
    p.years.forEach(({modules,total},i)=>{
      if (!Number.isInteger(total) || total<=0 || modules.reduce((s,m)=>s+m[2],0)!==total ||
          new Set(modules.map(m=>m[0])).size!==modules.length) throw Error(name)
      const subjects=modules.map(([code,title,hours])=>{
        if (!title.trim() || !Number.isInteger(hours) || hours<1) throw Error(code)
        const label=code+' · '+title+(code.startsWith('MO')?' · optativo':'')
        const k=JSON.stringify([label,hours])
        if (!common.has(k)) common.set(k,[label,hours,null,'ga-'+code.toLowerCase()])
        return common.get(k)
      })
      pack.courses.push([stage,expected[i],name+(expected.length>1?' · '+(i+1)+'º':''),source,subjects])
    })
  }
  return {inventory,packs}
}

const dir=process.argv[2]||'out-galicia'
const files=['fp21','fp22','fp23','fp24']
const inputs=Object.fromEntries(files.map(k=>[k,readFileSync(new URL('./galicia-20261217/'+k+'.tsv',import.meta.url),'utf8')]))
const {inventory,packs}=generate(inputs)
const sha=s=>createHash('sha256').update(s).digest('hex')
const manifest=Object.fromEntries(files.map(k=>[k,sha(inputs[k])]))
mkdirSync(dir,{recursive:true})
function emit(file,obj) {
  const path=join(dir,file)
  const json=JSON.stringify(obj,null,1)+'\n'
  if (existsSync(path) && readFileSync(path,'utf8')===json) return
  writeFileSync(path,json)
  console.log(file,sha(json))
}
emit('inventory.json',inventory)
for (const [k,p] of Object.entries(packs)) emit(k+'.json',p)
emit('tables.json',manifest)
