// SPDX-License-Identifier: GPL-3.0-or-later
import assert from 'node:assert/strict'
import {createHash} from 'node:crypto'
import fs from 'node:fs'

export function reviewed(root, valid, registers) {
  const read = p => fs.readFileSync(new URL('../'+p,root),'utf8')
  const pins = JSON.parse(read('catalogue/release-pins.json'))
  const held = JSON.parse(read('catalogue/distribution-hold.json')).held
  const territories = Object.create(null), notices = [], ids = new Set()
  const key = /^[a-z0-9_-]{2,40}$/
  const label = v => typeof v === 'string' && v.trim() && !/[\r\n]/.test(v)
  const files = Object.keys(pins).filter(p=>p.startsWith('catalogue/approved/')).sort()
  assert.deepEqual(fs.readdirSync(new URL('approved/',root)).sort(),files.map(p=>p.slice(19)))
  for (const p of files) {
    assert.match(p,/^catalogue\/approved\/[a-z0-9-]+-[1-9]\d*\.json$/)
    const raw = read(p)
    assert.equal(createHash('sha256').update(raw).digest('hex'),pins[p],p)
    const pack = JSON.parse(raw)
    const {id,version,country,scope,stages,courses,sources,reviewDate} = pack
    assert(pack.approved===true && !Object.hasOwn(held,id) && key.test(id) && !ids.has(id))
    ids.add(id)
    assert(Number.isSafeInteger(version) && version>0 && p==='catalogue/approved/'+id+'-'+version+'.json')
    assert(/^[A-Z]{2}$/.test(country) && registers.has(country) && label(scope))
    const entry = territories[country] ??= {scope,stages:Object.create(null),courses:[]}
    assert.equal(entry.scope,scope)
    const rights = new Map()
    for (const s of sources) {
      const prior = registers.get(country).get(s.source_url)
      assert(valid(s) && (!prior || valid(prior)) && s.last_verified===reviewDate && !rights.has(s.source_url))
      assert(s.source_url===s.evidence_url && s.jurisdiction===country)
      rights.set(s.source_url,s)
      notices.push([id+' v'+version+' · '+reviewDate,s.attribution,s.scope,s.source_url,s.license,s.license_url,s.access_terms,s.database_rights].join('\n'))
    }
    assert(Array.isArray(courses) && courses.length)
    for (const row of courses) {
      const [stage,code,name,url,modules] = row
      assert(row.length===5 && rights.has(url) && label(name) && key.test(code))
      assert(['infantil','primaria','eso','batx','cfgm','cfgs','cert','grau','master'].includes(stage))
      assert(label(stages[stage]) && !entry.courses.some(x=>x[1]===code || (x[0]===stage && x[2]===name)))
      if (entry.stages[stage]) assert.equal(entry.stages[stage],stages[stage])
      entry.stages[stage]=stages[stage]
      assert(Array.isArray(modules) && modules.length)
      assert.equal(new Set(modules.map(m=>m[3])).size,modules.length)
      assert.equal(new Set(modules.map(m=>m[0])).size,modules.length)
      for (const m of modules) {
        const [title,hours,timing,mid]=m
        assert(m.length===4 && label(title) && key.test(mid) && Number.isInteger(hours) && hours>=0 && hours<=5000)
        assert.deepEqual(timing,{kind:'bloc',count:1,hours})
      }
      entry.courses.push(row)
    }
    assert.equal(new Set(courses.map(c=>c[3])).size,rights.size)
  }
  return {territories,notices:notices.join('\n\n')+'\n'}
}
