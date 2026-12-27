// node catalogue/import-upc.mjs catalogue/upc-20261227.json > pack.json
// Entrada revisada per fitxa UPC: [quadrimestre, assignatura, ECTS, tipus].
// Només cursos consecutius sense elecció d'optatives de 30 ECTS per quadrimestre.
import { readFileSync } from 'node:fs'
function build(inventories, tables) {
  const courses = []
  const stages = {}
  for (const stage of ['grau','master']) {
    for (const plan of inventories['ES-CT'][stage].plans) {
      const match = plan.source.match(/^https:\/\/www\.upc\.edu\/(?:grau|master)\/ca\/(\d+)[./]/)
      if (!match || !Object.hasOwn(tables, match[1])) continue
      const rows = tables[match[1]]
      delete tables[match[1]]
      const last = Math.max(...rows.map(r => r[0]))
      if (!rows.length || last * 30 > plan.ects || (last % 2 && last * 30 !== plan.ects)) throw Error(plan.name)
      for (const [q, name, credits, type] of rows) {
        if (!Number.isInteger(q) || q < 1 || !name.trim() || !Number.isFinite(credits) || credits <= 0 ||
            !['Obligatòria','Projecte','Optativa'].includes(type)) throw Error(plan.name + ' ' + name)
      }
      for (let q = 1; q <= last; q++) {
        const term = rows.filter(r => r[0] === q && r[3] !== 'Optativa')
        if (term.reduce((sum,r) => sum + r[2],0) !== 30) throw Error(plan.name + ' Q' + q)
      }
      for (let y = 0; y < Math.ceil(last / 2); y++) {
        const id = plan.expected[y]
        const year = rows.filter(r => Math.ceil(r[0]/2) === y+1)
        if (!id || courses.some(c => c[1] === id) || new Set(year.map(r => r[1])).size !== year.length) throw Error(plan.name)
        const subjects = year.map(([q,name,credits,type]) => [name+' · Q'+q+' · '+credits+' ECTS · '+type,0])
        stages[stage] = stage === 'grau' ? 'Graus universitaris' : 'Màsters universitaris'
        courses.push([stage,id,plan.name+' · '+['1r','2n','3r','4t'][y],plan.source,subjects])
      }
    }
  }
  if (Object.keys(tables).length || !courses.length) throw Error('Revisa inventari i fitxes UPC')
  return {scope:'UPC · plans universitaris seleccionats',stages,courses}
}
const coverage = JSON.parse(readFileSync(new URL('./coverage.json',import.meta.url)))
const input = JSON.parse(readFileSync(process.argv[2]))
console.log(JSON.stringify(build(coverage.inventories,input),null,1))
