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
// Keep the full reviewed license texts even if a pin is removed or refreshed.
for(const [name,digest] of Object.entries({
  'Apache-2.0.txt':'809fa1ed21450f59827d1e9aec720bbc4b687434fa22283c6cb5dd82a47ab9c0',
  'ThreeTenBP.txt':'d1bc53b493a3ab387b42717ed5c4b1976a5048996f81154278100bff86d39331',
  'Boost.txt':'8d8291caf1cee26d23acf3eb67c9f9a2d58f1c681b16a4fbe8cbfb9e3c0b5a9b',
  'BouncyCastle.txt':'3e1a5fdedc7b9b26fadd781c3df2bb74b8153b23d1587032d2a58dde11515cb5',
  'LECTAV-GPL-3.0.txt':'3972dc9744f6499f0f9b2dbf76696f2ae7ad8af9b23dde66d6af86c9dfb36986'
})){
  const path=root+'licenses/'+name
  assert(Object.hasOwn(pins,path),'Missing required attribution: '+path)
  assert.equal(pins[path],digest,'Changed license text: '+name)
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
// mdurl includes two MIT notices. The fifth package (entities) is BSD-2-Clause.
// Pin the trimmed upstream text for each source as well as the entire asset.
const markdownNotices=[
  ['https://github.com/markdown-it/linkify-it/blob/5.0.2/LICENSE',
   '655fb7baa3721defda72c48e7e4e0e12ee0699c13f4697bbc5fc1704839a252f'],
  ['https://github.com/markdown-it/mdurl/blob/2.0.0/LICENSE',
   'a094e8da18394b1d8eee1098a6a0d69d189db0a81c2bdf29711eea4d3695e560'],
  ['https://github.com/markdown-it/uc.micro/blob/2.1.0/LICENSE.txt',
   'e7f14c40a4fc6bcd3ac4cbbabe5b6a2fd9c4063f4fe124e3a5222fb3ce13f479'],
  ['https://github.com/mathiasbynens/punycode.js/blob/v2.3.1/LICENSE-MIT.txt',
   'e7f14c40a4fc6bcd3ac4cbbabe5b6a2fd9c4063f4fe124e3a5222fb3ce13f479'],
  ['https://github.com/fb55/entities/blob/v4.5.0/LICENSE',
   '0e57eeaccc07eadeb2c7f720ab2601ef37e02fbc6a86cd6667caf7bf5c614de6']
]
const sections=checked(root+'licenses/Markdown-dependencies.txt').toString('utf8').split(/(?=^https:\/\/github\.com\/)/m)
assert.equal(sections.length,markdownNotices.length,'Unexpected Markdown notice count')
for(const [i,[url,hash]] of markdownNotices.entries()){
  const [source,...body]=sections[i].split('\n')
  assert.equal(source,url,'Unexpected Markdown source')
  assert.equal(createHash('sha256').update(body.join('\n').trim()).digest('hex'),hash,'Changed Markdown license')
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
// Audit these families as sets, including multiplatform metadata and the BOM.
const reviewedFamilies=/^(com\.google\.guava:|com\.squareup\.okio:|org\.jetbrains:annotations$|org\.jspecify:|org\.jetbrains\.kotlinx:kotlinx-serialization-)/
assert.deepEqual([...runtime].filter(([name])=>reviewedFamilies.test(name)).sort(),[
  ['com.google.guava:listenablefuture','1.0 Apache-2.0'],
  ['com.squareup.okio:okio','3.4.0 Apache-2.0'],
  ['com.squareup.okio:okio-jvm','3.4.0 Apache-2.0'],
  ['org.jetbrains.kotlinx:kotlinx-serialization-bom','1.7.3 Apache-2.0'],
  ['org.jetbrains.kotlinx:kotlinx-serialization-core','1.7.3 Apache-2.0'],
  ['org.jetbrains.kotlinx:kotlinx-serialization-core-jvm','1.7.3 Apache-2.0'],
  ['org.jetbrains:annotations','23.0.0 Apache-2.0'],
  ['org.jspecify:jspecify','1.0.0 Apache-2.0']
].sort(),'Unexpected reviewed runtime attribution')
// The reviewed MIT notice covers these three coordinates as a set.
const bcModules=[...runtime.keys()].filter(name=>name.startsWith('org.bouncycastle:')).sort()
assert.deepEqual(bcModules,[
  'org.bouncycastle:bcpkix-jdk15to18',
  'org.bouncycastle:bcprov-jdk15to18',
  'org.bouncycastle:bcutil-jdk15to18'
],'Unexpected Bouncy Castle modules')
for(const name of bcModules)assert.equal(runtime.get(name),'1.72 MIT','Unexpected Bouncy Castle attribution')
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
