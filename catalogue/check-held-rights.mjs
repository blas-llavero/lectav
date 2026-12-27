#!/usr/bin/env node
// Run the unmodified gate on held and active references without copying pack data.
import fs from 'node:fs'
import path from 'node:path'
import os from 'node:os'
import {fileURLToPath} from 'node:url'
import {spawnSync} from 'node:child_process'
const root=fileURLToPath(new URL('../',import.meta.url))
const read=p=>JSON.parse(fs.readFileSync(path.join(root,p),'utf8'))
const {held}=read('catalogue/distribution-hold.json')
const packs='app/src/main/assets/packs'
const index=read(packs+'/index.json')
const tmp=fs.mkdtempSync(path.join(os.tmpdir(),'lectav-rights-'))
try {
  fs.mkdirSync(path.join(tmp,packs),{recursive:true})
  fs.mkdirSync(path.join(tmp,'catalogue'))
  const link=p=>fs.symlinkSync(path.join(root,p),path.join(tmp,p))
  link('catalogue/countries')
  link('app/src/main/assets/geo')
  const gate='catalogue/check-data-rights.mjs'
  fs.copyFileSync(path.join(root,gate),path.join(tmp,gate))
  for (const id of Object.keys(held)) if (Object.hasOwn(index,id)) throw Error('Held ID still indexed: '+id)
  const all={...held,...index}
  for (const [id,[,v]] of Object.entries(all)) {
    if (!/^[a-z0-9-]+$/.test(id)||!Number.isInteger(v)) throw Error('Invalid pack reference')
    link(packs+'/'+id+'-'+v+'.json')
  }
  fs.writeFileSync(path.join(tmp,packs,'index.json'),JSON.stringify(all))
  const result=spawnSync(process.execPath,[gate],{cwd:tmp,stdio:'inherit'})
  if (result.status!==0) process.exitCode=1
  if (Object.keys(held).length) {
    console.error('DISTRIBUTION HOLD: '+Object.keys(held).length+' packs. Check non-indexed assets and attribution separately.')
    process.exitCode=1
  }
} finally {
  fs.rmSync(tmp,{recursive:true,force:true})
}
