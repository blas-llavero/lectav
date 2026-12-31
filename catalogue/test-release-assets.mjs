// SPDX-License-Identifier: GPL-3.0-or-later
// Run after preparing the offline renderer. Never mutate the checkout.
import assert from 'node:assert/strict'
import fs from 'node:fs'
import {tmpdir} from 'node:os'
import {join,dirname} from 'node:path'
import {fileURLToPath} from 'node:url'
import {spawnSync} from 'node:child_process'
const root=fileURLToPath(new URL('../',import.meta.url))
const cwd=fs.mkdtempSync(join(tmpdir(),'lectav-assets-'))
try {
  const copy=p=>{
    fs.mkdirSync(dirname(join(cwd,p)),{recursive:true})
    fs.cpSync(join(root,p),join(cwd,p),{recursive:true})
  }
  for(const name of ['release-assets.mjs','check-data-rights.mjs','approved.mjs',
    'release-pins.json','distribution-hold.json','countries','approved'])copy('catalogue/'+name)
  for(const p of Object.keys(JSON.parse(fs.readFileSync(join(root,'catalogue/release-pins.json')))))
    if(p.startsWith('app/'))copy(p)
  copy('app/src/main/assets/packs/index.json')
  const run=()=>spawnSync(process.execPath,['catalogue/release-assets.mjs'],{cwd,encoding:'utf8'})
  const clean=run()
  assert.equal(clean.status,0,clean.stderr)
  const asset=p=>join(cwd,'app/src/main/assets',p)
  for(const p of ['math/extra.json','licenses/extra.txt','math/fonts/extra.woff2']){
    fs.writeFileSync(asset(p),'test')
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,/Unreviewed change/)
    fs.unlinkSync(asset(p))
  }
  const link=asset('math/alias')
  fs.symlinkSync('katex.min.js',link)
  const linked=run()
  assert.equal(linked.status,1)
  assert.match(linked.stderr,/Expected regular file/)
  fs.unlinkSync(link)
  const target=asset('math/katex.min.js')
  fs.appendFileSync(target,' ')
  const changed=run()
  assert.equal(changed.status,1)
  assert.match(changed.stderr,/Unreviewed change/)
  fs.unlinkSync(target)
  const missing=run()
  assert.equal(missing.status,1)
  assert.match(missing.stderr,/ENOENT/)
  console.log('Clean export passed, six invalid asset trees rejected.')
} finally {
  fs.rmSync(cwd,{recursive:true,force:true})
}
