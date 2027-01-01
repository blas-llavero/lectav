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
  assert(fs.lstatSync(p).isFile(),'Expected regular file: '+p)
  const bytes=fs.readFileSync(p)
  const hash=createHash('sha256').update(bytes).digest('hex')
  assert.equal(hash,pins[p],'Unreviewed change: '+p)
  return bytes
}
const approved=JSON.parse(execFileSync(process.execPath,['catalogue/check-data-rights.mjs','--export'],{encoding:'utf8',maxBuffer:32*1024*1024}))
assert.deepEqual(json(root+'packs/index.json'),{})
for(const p of Object.keys(pins))checked(p)
// Required even if a future inventory update removes both an input and its pin.
for(const [file,markers] of Object.entries({
  'PDFBox-LICENSE.txt':['Adobe Font Metrics (AFM)','CMaps for PDF Fonts'],
  'PDFBox-NOTICE.txt':['Apache PDFBox'],
  'OFL.txt':['Liberation Sans','SIL OPEN FONT LICENSE Version 1.1'],
  'Runtime.txt':['com.tom-roush:pdfbox-android:2.0.27.0 Apache-2.0']
})){
  const notice=checked(root+'licenses/'+file).toString('utf8')
  for(const marker of markers)assert(notice.includes(marker),'Missing attribution in '+file)
}
// Historical APKs included the renderer without all transitive notices.
// Check these independently of directory enumeration and the editable pin list.
for(const [path,count] of Object.entries({
  'math/katex-LICENSE.txt':1,
  'math/markdown-it-LICENSE.txt':1,
  'licenses/Markdown-dependencies.txt':5,
  'geo/LICENSE_country-region-data.txt':1
})){
  assert(Object.hasOwn(pins,root+path),'Missing required attribution: '+path)
  const notice=checked(root+path).toString('utf8')
  assert.equal((notice.match(/Permission is hereby granted/g)||[]).length,count,'Incomplete attribution: '+path)
  assert.equal((notice.match(/The above copyright notice and this permission notice/g)||[]).length,count,'Missing retention clause: '+path)
}
// Check the same coordinates before Gradle collapses the notices into a set.
// Pins remain mandatory. A syntactically valid line is not evidence of rights.
const runtime=new Map()
const lines=checked(root+'licenses/Runtime.txt').toString('utf8').split('\n')
if(lines.at(-1)==='')lines.pop()
for(const line of lines){
  const match=/^([A-Za-z0-9_.-]+:[A-Za-z0-9_.-]+):([A-Za-z0-9_.-]+) (Apache-2\.0|MIT)$/.exec(line)
  assert(match,'Invalid runtime attribution')
  const [,module,version,license]=match
  assert(!runtime.has(module),'Duplicate runtime module')
  runtime.set(module,version+' '+license)
}
for(const [module,version] of Object.entries({
  'androidx.annotation:annotation':'1.9.1',
  'androidx.browser:browser':'1.10.0',
  'androidx.collection:collection':'1.5.0',
  'androidx.collection:collection-ktx':'1.5.0',
  'androidx.lifecycle:lifecycle-common':'2.9.0',
  'androidx.lifecycle:lifecycle-common-java8':'2.9.0'
}))assert.equal(runtime.get(module),version+' Apache-2.0','Unexpected AndroidX attribution')
// Never copy the archival tree.
assert.deepEqual(fs.readdirSync(root+'packs'),['index.json'])
assert(!fs.existsSync(root+'territories.json'))
// Reject extra files and symbolic links before replacing a previous export.
// Copy the exact bytes that passed validation, including binary fonts.
const inputs=new Map()
function collect(dir){
  assert(fs.lstatSync(dir).isDirectory(),'Expected directory: '+dir)
  for(const entry of fs.readdirSync(dir,{withFileTypes:true})){
    const p=dir+'/'+entry.name
    if(entry.isDirectory()) collect(p)
    else inputs.set(p,checked(p))
  }
}
for(const dir of ['math','licenses']) collect(root+dir)
for(const name of ['geo/country-regions.json','geo/LICENSE_country-region-data.txt','UNICODE-LICENSE.txt']){
  inputs.set(root+name,checked(root+name))
}
assert.deepEqual([...inputs.keys()].sort(),Object.keys(pins).filter(p=>p.startsWith(root)).sort())
fs.rmSync(dest,{recursive:true,force:true})
for(const [p,bytes] of inputs){
  const output=dest+p.slice(root.length)
  fs.mkdirSync(output.slice(0,output.lastIndexOf('/')),{recursive:true})
  fs.writeFileSync(output,bytes)
}
fs.writeFileSync(dest+'territories.json',JSON.stringify(approved.territories))
fs.writeFileSync(dest+'catalogue-notices.txt',approved.notices)
