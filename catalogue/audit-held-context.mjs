#!/usr/bin/env node
// Offline triage. Shared stage references are candidates, not proof of derivation.
import fs from 'node:fs'
import assert from 'node:assert/strict'
const read = p => JSON.parse(fs.readFileSync(new URL(p,import.meta.url)))
const {inventories,packCourses} = read('coverage.json')
const gaps = {}
const seen = new Set()
const packs = '../app/src/main/assets/packs/'
const registry = new Map()
for (const {c} of read('../app/src/main/assets/geo/country-regions.json').countries) {
  for (const item of read('countries/'+c+'/sources.json').sources) {
    assert(!registry.has(item.source_url), 'duplicate source')
    registry.set(item.source_url,item)
  }
}
function collect(value,refs) {
  if (typeof value === 'string' && value.startsWith('https://')) refs.add(value)
  else if (value && typeof value === 'object')
    for (const child of Object.values(value)) collect(child,refs)
}
const totals = {rows:0,matched:0,unmatched:0,additionalUnverified:0,primaryVerifiedWithOtherUnverified:0}
const primary = {}
for (const [pack,[territory,version]] of Object.entries(read('distribution-hold.json').held)) {
  const rows = read(packs+pack+'-'+version+'.json').courses
  process.exitCode = 1 // a held pack is never a release candidate here
  for (const [stage,id,,url] of rows) {
    totals.rows++
    const key = JSON.stringify([territory,stage,id])
    assert(!seen.has(key), 'duplicate held ID '+key)
    seen.add(key)
    const status = registry.get(url)?.status ?? 'missing'
    primary[status] = (primary[status]??0)+1
    const inventory = inventories[territory]?.[stage]
    const plans = inventory?.plans?.filter(p => Array.isArray(p.expected) && p.expected.includes(id)) ?? []
    if (!plans.length) {
      totals.unmatched++
      const reason = !inventories[territory] ? 'territoryAbsent' :
        !inventory ? 'stageAbsent' : 'planIdAbsent'
      const listed = (packCourses[territory]?.[stage] ?? []).filter(x => x === id).length
      const gap = gaps[pack] ??= {territory,rows:0,listedOnce:0,reasonCounts:{},sourceStatus:{}}
      gap.rows++
      if (listed === 1) gap.listedOnce++
      gap.reasonCounts[reason] = (gap.reasonCounts[reason]??0)+1
      gap.sourceStatus[status] = (gap.sourceStatus[status]??0)+1
      if (process.argv.includes('--details')) console.log(JSON.stringify({pack,territory,stage,id,status,reason,listed,unmatched:true}))
      continue
    }
    totals.matched++
    const refs = new Set()
    collect({...inventory,plans},refs)
    refs.delete(url)
    const unresolved = [...refs].filter(u => registry.get(u)?.status !== 'verified')
    if (!unresolved.length) continue
    totals.additionalUnverified++
    if (status === 'verified') totals.primaryVerifiedWithOtherUnverified++
    if (process.argv.includes('--details')) console.log(JSON.stringify({pack,stage,id,status,
      other:unresolved.map(u=>({status:registry.get(u)?.status??'missing',origin:registry.get(u)?.origin??u}))}))
  }
}
console.log(JSON.stringify({primary,totals,gaps}))
if (process.exitCode) console.error('HOLD: inspect secondary references and release conditions separately.')
