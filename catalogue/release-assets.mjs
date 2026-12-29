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
const approved=JSON.parse(execFileSync(process.execPath,['catalogue/check-data-rights.mjs','--export'],{encoding:'utf8',maxBuffer:32*1024*1024}))
assert.deepEqual(json(root+'packs/index.json'),{})
for(const p of Object.keys(pins))checked(p)
// Never copy the archival tree.
assert.deepEqual(fs.readdirSync(root+'packs'),['index.json'])
assert(!fs.existsSync(root+'territories.json'))
fs.rmSync(dest,{recursive:true,force:true})
fs.mkdirSync(dest+'geo',{recursive:true})
for(const p of ['geo/country-regions.json','geo/LICENSE_country-region-data.txt','UNICODE-LICENSE.txt']){
  checked(root+p)
  fs.copyFileSync(root+p,dest+p)
}
fs.cpSync(root+'math',dest+'math',{recursive:true})
fs.cpSync(root+'licenses',dest+'licenses',{recursive:true})
fs.writeFileSync(dest+'territories.json',JSON.stringify(approved.territories))
fs.writeFileSync(dest+'catalogue-notices.txt',approved.notices)
