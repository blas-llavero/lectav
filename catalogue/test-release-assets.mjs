// SPDX-License-Identifier: GPL-3.0-or-later
// Run after preparing the offline renderer. Never mutate the checkout.
import assert from 'node:assert/strict'
import fs from 'node:fs'
import {createHash} from 'node:crypto'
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
  const holdPath=join(cwd,'catalogue/distribution-hold.json')
  const holdOriginal=fs.readFileSync(holdPath)
  const hold=JSON.parse(holdOriginal)
  assert(Object.hasOwn(hold.held,'cat-universitats'))
  delete hold.held['cat-universitats']
  fs.writeFileSync(holdPath,JSON.stringify(hold,null,2)+'\n')
  for(const script of ['check-data-rights.mjs','release-assets.mjs']){
    const result=spawnSync(process.execPath,['catalogue/'+script],{cwd,encoding:'utf8'})
    assert.equal(result.status,1)
    assert.match(result.stderr,/Unreviewed distribution hold change/)
  }
  fs.writeFileSync(holdPath,holdOriginal)
  const registry=join(cwd,'catalogue/countries/ES/sources.json')
  const original=fs.readFileSync(registry,'utf8')
  for(const alias of [null,'https://hdl.handle.net/20.500.12694/6111',
    'https://repositori.educacio.gencat.cat/handle/20.500.12694/6111?show=full',
    'https://repositori.educacio.gencat.cat/bitstream/handle/20.500.12694/6111/file.pdf']){
    const data=JSON.parse(original)
    const item=data.sources.find(s=>s.source_url.endsWith('/6111'))
    if(alias)data.sources.push({source_url:alias,status:'verified'})
    else item.status='verified'
    fs.writeFileSync(registry,JSON.stringify(data))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,/Unverified RDE item: 6111/)
    if(!alias)assert.match(result.stderr,/Missing pending RDE hold: 6111/)
  }
  for(const alias of [null,'handle/20.500.12694/6109?show=full','bitstream/handle/20.500.12694/6109/file.pdf#page=2']){
    const data=JSON.parse(original)
    if(alias)data.sources.push({source_url:'https://repositori.educacio.gencat.cat/'+alias,status:'verified'})
    else data.sources=data.sources.filter(s=>!s.source_url.endsWith('/6109'))
    fs.writeFileSync(registry,JSON.stringify(data))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,alias?/Restricted RDE item: 6109/:/Missing RDE exclusion: 6109/)
  }
  fs.writeFileSync(registry,original)
  for(const [id,field,value] of [
    ['2691','release_hold','  '],
    ['2933','license_url','https://creativecommons.org/licenses/by/4.0/'],
    ['4758','adaptation_allowed',true],
    ['4764','commercial_use_allowed',true],
    ['6102','evidence_url','https://repositori.educacio.gencat.cat/handle/20.500.12694/6109'],
    ['6109','redistribution_allowed',true],
    ['6296','evidence_url','']
  ]){
    const data=JSON.parse(original)
    data.sources.find(s=>s.source_url.endsWith('/'+id)&&s.status==='blocked')[field]=value
    fs.writeFileSync(registry,JSON.stringify(data))
    const result=run()
    assert.equal(result.status,1)
    assert(result.stderr.includes('Missing RDE exclusion: '+id),result.stderr)
  }
  fs.writeFileSync(registry,original)
  for(const id of ['2933','6102','6296']){
    for(const host of ['repositori.educacio.gencat.cat/bitstream/handle','hdl.handle.net']){
      const data=JSON.parse(original)
      data.sources.push({source_url:'https://'+host+'/20.500.12694/'+id,status:'verified'})
      fs.writeFileSync(registry,JSON.stringify(data))
      const result=run()
      assert.equal(result.status,1)
      assert(result.stderr.includes('Restricted RDE item: '+id),result.stderr)
    }
  }
  fs.writeFileSync(registry,original)
  for(const page of ['batxillerat/estadaempresa','professionals/fp/cursos-despecialitzacio','professionals/fp/titolsloe/moduls-prof-hores-optatius']){
    const base='https://xtec.gencat.cat/ca/curriculum/'+page
    for(const alias of [null,'?lang=ca','/#top']){
      const data=JSON.parse(original)
      if(alias)data.sources.push({source_url:base+alias,status:'verified'})
      else data.sources=data.sources.filter(s=>s.source_url!==base+'/')
      fs.writeFileSync(registry,JSON.stringify(data))
      const result=run()
      assert.equal(result.status,1)
      assert.match(result.stderr,alias?/Restricted XTEC page/:/Missing XTEC exclusion/)
    }
  }
  fs.writeFileSync(registry,original)
  const sources=[
    ...['1654','3296','4975'].map(id=>'https://www.boe.es/buscar/doc.php?id=BOE-A-2022-'+id),
    'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf',
    'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=5'
  ]
  for(const url of sources){
    for(const action of ['remove','change']){
      const data=JSON.parse(original)
      const idx=data.sources.findIndex(s=>s.source_url===url)
      assert(idx>=0)
      if(action==='remove')data.sources.splice(idx,1)
      else data.sources[idx].attribution+=' (test)'
      fs.writeFileSync(registry,JSON.stringify(data))
      const rejected=run()
      assert.equal(rejected.status,1)
      assert.match(rejected.stderr,/Rights register mismatch/)
    }
  }
  fs.writeFileSync(registry,original)
  // Simulate a reviewed hash update in the temporary copy to exercise the independent curriculum checks.
  const pinFile=join(cwd,'catalogue/release-pins.json')
  const pinBytes=fs.readFileSync(pinFile)
  for(const [path,error,mutations] of [
    ['catalogue/approved/es-ct-vies-tronc-gb-1.json',/Unexpected FPGB/,[
      c=>{c[0][3]+='0'},
      c=>{c[2][2]=c[2][2].replace('conjunt del cicle','1r')},
      c=>{c[2][4][0][1]=c[2][4][0][2].hours=132},
      c=>{c[2][4][0][2].count=2},
      c=>{c[0][4].push(...c[2][4])},
      c=>{c[1][4][1][1]=c[1][4][1][2].hours=33},
      c=>{c[1][4][2][0]=c[1][4][2][0].replace('no avaluable','avaluable')},
      c=>{c[1][4][0][3]=c[0][4][0][3]}
    ]],
    ...['instrumental','cfa'].map(key=>[
      'catalogue/approved/es-ct-transversal-'+key+'-1.json',/Unexpected CFA/,[
        c=>{c.at(-1)[3]+='0'},
        c=>{c.at(-1)[4][0][1]=c.at(-1)[4][0][2].hours=35},
        c=>{c[1][4][0][2].count=3},
        c=>{c[2][4][0][3]=c[1][4][0][3]},
        c=>{c[0][4][0][0]=c[0][4][0][0].replace('35 setmanes','30 setmanes')}
      ]
    ]),
    ['catalogue/approved/es-ct-vies-projectes-1.json',/Unexpected intermodular project/,[
      c=>{c[0][2]=c[0][2].replace('2n','1r')},
      c=>{c[1][4].push(...c[1][4])},
      c=>{c[2][4]=c[3][4]},
      c=>{c[3][4][0][1]=c[3][4][0][2].hours=66},
      c=>{c[4][1]=c[0][1]},
      c=>{c[5][4][0][2].count=2},
      c=>{c[6][3]+='0'},
      c=>{c[7][0]='cfgs'}
    ]],
    ...['pfi','pfi-comu'].map(key=>[
      'catalogue/approved/es-ct-via-'+key+'-1.json',/Unexpected PFI/,[
        c=>{c[0][3]+='0'},
        c=>{c[0][2]=c[0][2].replace('bloc parcial','cicle complet')},
        c=>{c[0][4][0][1]=c[0][4][0][2].hours=595},
        c=>{c[0][4][0][2].count=3},
        c=>{c[0][4][1][3]=c[0][4][0][3]},
        c=>{c[0][4].push(['Estada',200,{kind:'bloc',count:1,hours:200},'ct-pfi-extra'])}
      ]
    ]),
    ['catalogue/approved/es-ct-via-geso-1.json',/Unexpected (GESO|ES-CT pathway source)/,[
      c=>{c[0][3]=c[0][3].replace('page=5','page=6')},
      c=>{c[0][2]=c[1][2]},
      c=>{c[1][4][0][0]=c[1][4][0][0].replace('17','34')},
      c=>{c[0][4][0][1]=c[0][4][0][2].hours=35},
      c=>{c[1][4][0][2].count=3},
      c=>{c[1][4][0][3]=c[0][4][0][3]}
    ]],
    ['catalogue/approved/es-ct-via-batxibac-1.json',/Unexpected (Batxibac|ES-CT pathway source)/,[
      c=>{c[0][3]+='0'},
      c=>{c[1][2]=c[0][2]},
      c=>{c[0][4].pop()},
      c=>{c[1][4][0][0]=c[1][4][0][0].split(' · ')[0]},
      c=>{c[0][4][1][1]=c[0][4][1][2].hours=70},
      c=>{c[1][4][1][3]=c[0][4][1][3]}
    ]],
    ...['gestion-comercio','ventas-logistica'].map(key=>[
      'catalogue/approved/es-fp-'+key+'-1.json',/Unexpected national business FP reference/,[
        c=>{c[0][0]='cfgs'},
        c=>{c[1][3]=c[0][3]},
        c=>{c[2][4].pop()},
        c=>{c[3][4][1]=c[0][4][1]},
        c=>{c[1][2]=c[1][2].replace('estatales','ES-CT')},
        c=>{c[0][4][0][1]=c[0][4][0][2].hours=66}
      ]
    ]),
    ['catalogue/approved/es-ifc-referencias-1.json',/Unexpected national IFC certificate/,[
      c=>{c.pop()},
      c=>{c[0][1]=c[1][1]},
      c=>{c[0][2]=c[0][2].replace('estatal','ES-CT')},
      c=>{c[0][3]+='#anexo-iii'},
      c=>{c[0][4][0]=c[1][4][0]},
      c=>{c[0][4][0][1]=c[0][4][0][2].hours=740},
      c=>{c[1][4][2][0]+=' test'},
      c=>{c[13][4].pop()}
    ]],
    ['catalogue/approved/es-ct-preparacio-gs-1.json',/Unexpected ES-CT preparatory course/,[
      c=>{c[0][2]=c[0][2].replace('594','627')},
      c=>{c[0][3]=c[0][3].replace('Adults','FP')},
      c=>{c[0][4][0][1]=c[0][4][0][2].hours=3},
      c=>{c[0][4][4][0]=c[0][4][4][0].replace('tria’n 2','tria’n 3')},
      c=>{c[0][4][7][0]=c[0][4][7][0].replace(' o D · tria’n 1','')},
      c=>{c[0][4][13][0]=c[0][4][13][0].replace('de B','de C')},
      c=>{c[0][4][14][0]=c[0][4][14][0].replace('no avaluable','avaluable')},
      c=>{c[0][4].push([...c[0][4][7].slice(0,3),'ct-ps-d-2'])}
    ]],
    ['catalogue/approved/es-ct-escola-1.json',/Unexpected ES-CT school allocation/,[
      c=>{c[0][4][0][1]=c[0][4][0][2].hours=1},
      c=>{c[2][4][0][1]=c[2][4][0][2].hours=588},
      c=>{c[5][4].push(c[6][4][7])},
      c=>{c[6][4][7][0]='Valors · 35 h anuals'},
      c=>{c[8][4][0][1]=c[8][4][0][2].hours=245},
      c=>{c[10][4][0][0]='Llengua catalana · 245 h anuals'},
      c=>{c[11][3]=c[8][3]},
      c=>{c[11][4][10][1]=c[11][4][10][2].hours=210},
      c=>{c[11][2]=c[11][2].replace('tres','dues')}
    ]],
    ['catalogue/approved/es-fp-informatica-1.json',/Unexpected national IFC reference/,[
      c=>{c[0][3]=c[1][3]},
      c=>{c[1][4].find(m=>m[3]==='0373')[0]+=' test'},
      c=>{c[2][4].find(m=>m[3]==='0486')[3]='0612'},
      c=>{c[3][4].pop()},
      c=>{c[0][4][0][1]=c[0][4][0][2].hours=50}
    ]],
    ['catalogue/approved/es-ct-vies-fp-ifc-2.json',/Unexpected ES-CT IFC module/,[
      c=>{c[0][4][0]=c[1][4][0]},
      c=>{c[1][4][1]=c[0][4][1]},
      c=>{c[1][4][2][1]=c[1][4][2][2].hours=30},
      c=>{c[0][4][3][0]=c[0][4][3][0].replace('RA2','RA1')},
      c=>{c[1][4][4][0]=c[1][4][4][0].replace('2n curs','1r curs')}
    ]]
  ]){
    const location=join(cwd,path)
    const originalPack=fs.readFileSync(location)
    for(const mutate of mutations){
      const pack=JSON.parse(originalPack)
      mutate(pack.courses)
      const bytes=JSON.stringify(pack)
      const pins=JSON.parse(pinBytes)
      pins[path]=createHash('sha256').update(bytes).digest('hex')
      fs.writeFileSync(location,bytes)
      fs.writeFileSync(pinFile,JSON.stringify(pins))
      const result=run()
      assert.equal(result.status,1)
      assert.match(result.stderr,error)
    }
    fs.writeFileSync(location,originalPack)
    fs.writeFileSync(pinFile,pinBytes)
  }
  const research='catalogue/approved/es-ct-itineraris-batx-2.json'
  const researchFile=join(cwd,research)
  const researchBytes=fs.readFileSync(researchFile)
  for(const mutate of [
    m=>{m[1]=m[2].hours=70},
    m=>{m[0]=m[0].replace('70 h totals','70 h anuals')},
    (m,first,second)=>first.push(...second.splice(second.indexOf(m),1)),
    (m,first)=>first.push(m)
  ]){
    const pack=JSON.parse(researchBytes)
    const modules=year=>pack.courses.find(c=>c[1]==='ct-bat-ct-'+year)[4]
    const second=modules(2)
    mutate(second.find(m=>m[3]==='ct-bat-17'),modules(1),second)
    const bytes=JSON.stringify(pack)
    const pins=JSON.parse(pinBytes)
    pins[research]=createHash('sha256').update(bytes).digest('hex')
    fs.writeFileSync(researchFile,bytes)
    fs.writeFileSync(pinFile,JSON.stringify(pins))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,/Unexpected research hours or placement/)
  }
  fs.writeFileSync(researchFile,researchBytes)
  fs.writeFileSync(pinFile,pinBytes)
  // Re-pin only in the temporary sandbox. Curriculum checks must still reject changes.
  for(const mutate of [
    get=>get('ct-2').splice(8,1),
    get=>{get('mu-1')[6][0]=get('mu-1')[6][0].replace('4 h','8 h')},
    get=>{get('hs-2')[8][3]='ct-bat-99'},
    get=>{get('ge-2')[7][1]=get('ge-2')[7][2].hours=4},
    get=>{get('ap-1')[6]=get('ap-2')[7]},
    get=>{get('ct-1')[7][0]+=' · obligatòria de modalitat'}
  ]){
    const pack=JSON.parse(researchBytes)
    mutate(suffix=>pack.courses.find(c=>c[1]==='ct-bat-'+suffix)[4])
    const bytes=JSON.stringify(pack)
    const pins=JSON.parse(pinBytes)
    pins[research]=createHash('sha256').update(bytes).digest('hex')
    fs.writeFileSync(researchFile,bytes)
    fs.writeFileSync(pinFile,JSON.stringify(pins))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,/Unexpected compulsory pathway choice/)
  }
  fs.writeFileSync(researchFile,researchBytes)
  fs.writeFileSync(pinFile,pinBytes)
  const night='catalogue/approved/es-ct-nocturn-1.json'
  const nightFile=join(cwd,night)
  const nightBytes=fs.readFileSync(nightFile)
  for(const [mutate,error] of [
    [c=>{[c[0][4][0],c[1][4][0]]=[c[1][4][0],c[0][4][0]]}],
    [c=>{c[0][2]=c[0][2].replace('7 h','17 h')}],
    [c=>{c[1][4][1][1]=c[1][4][1][2].hours=3}],
    [c=>{c[2][4][2][0]=c[2][4][2][0].replace('3 h','4 h')}],
    [c=>{c[0][4].push(['TR',0,{kind:'bloc',count:1,hours:0},'ct-bat-17'])}],
    [c=>{c[2][4][2][0]='Test · 3 h/setm.'},/Inconsistent shared nocturn subject/]
  ]){
    const pack=JSON.parse(nightBytes)
    mutate(pack.courses)
    const bytes=JSON.stringify(pack)
    const pins=JSON.parse(pinBytes)
    pins[night]=createHash('sha256').update(bytes).digest('hex')
    fs.writeFileSync(nightFile,bytes)
    fs.writeFileSync(pinFile,JSON.stringify(pins))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,error??/Unexpected nocturn block or timetable/)
  }
  fs.writeFileSync(nightFile,nightBytes)
  fs.writeFileSync(pinFile,pinBytes)
  const elective='catalogue/approved/es-ct-optatives-2.json'
  const packFile=join(cwd,elective)
  const packBytes=fs.readFileSync(packFile)
  for(const mutate of [
    (first,second)=>{[first[0],second[0]]=[second[0],first[0]]},
    first=>{first[0][0]+=' · 6 h/setm.'},
    first=>{first[7][0]=first[7][0].replace('Arts','Ciències i tecnologia')},
    (_,second)=>{second[1][0]=second[1][0].replace('trimestral','anual')}
  ]){
    const pack=JSON.parse(packBytes)
    mutate(...pack.courses.map(c=>c[4]))
    const bytes=JSON.stringify(pack)
    const pins=JSON.parse(pinBytes)
    pins[elective]=createHash('sha256').update(bytes).digest('hex')
    fs.writeFileSync(packFile,bytes)
    fs.writeFileSync(pinFile,JSON.stringify(pins))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,/Wrong elective year or timetable/)
  }
  fs.writeFileSync(packFile,packBytes)
  fs.writeFileSync(pinFile,pinBytes)
  // Update only the fixture pin to exercise the independent notice checks.
  const runtime='app/src/main/assets/licenses/Runtime.txt'
  const file=join(cwd,runtime)
  const notices=fs.readFileSync(file,'utf8')
  const browser='androidx.browser:browser:1.10.0 Apache-2.0'
  assert(notices.includes(browser+'\n'))
  for(const [replacement,error] of [
    ['',/Unexpected AndroidX attribution/],
    [browser+' extra\n',/Invalid runtime attribution/],
    [browser+'\n'+browser.replace('1.10.0','1.9.0')+'\n',/Duplicate runtime module/],
    [browser.replace('Apache-2.0','MIT')+'\n',/Unexpected AndroidX attribution/],
    [browser.replace('1.10.0','1.9.0')+'\n',/Unexpected AndroidX attribution/]
  ]){
    const bytes=notices.replace(browser+'\n',replacement)
    const pins=JSON.parse(pinBytes)
    pins[runtime]=createHash('sha256').update(bytes).digest('hex')
    fs.writeFileSync(file,bytes)
    fs.writeFileSync(pinFile,JSON.stringify(pins))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,error)
  }
  for(const [from,to] of [
    ['com.google.guava:listenablefuture:1.0','com.google.guava:guava:1.0'],
    ['okio:okio:3.4.0','okio:okio:3.5.0'],
    ['okio:okio-jvm:3.4.0 Apache-2.0','okio:okio-jvm:3.4.0 MIT'],
    ['org.jetbrains.kotlinx:kotlinx-serialization-bom:1.7.3 Apache-2.0\n',''],
    ['serialization-core:1.7.3','serialization-core:1.7.2'],
    ['serialization-core-jvm:1.7.3','serialization-core-jvm:1.8.0'],
    ['org.jetbrains:annotations:23.0.0','org.jetbrains:annotations:24.0.0'],
    ['org.jspecify:jspecify:1.0.0 Apache-2.0','org.jspecify:jspecify:1.0.0 MIT'],
    ['org.jspecify:', 'org.jspecify:extra:1.0 Apache-2.0\norg.jspecify:']
  ]){
    const bytes=notices.replace(from,to)
    assert.notEqual(bytes,notices)
    const pins=JSON.parse(pinBytes)
    pins[runtime]=createHash('sha256').update(bytes).digest('hex')
    fs.writeFileSync(file,bytes)
    fs.writeFileSync(pinFile,JSON.stringify(pins))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,/Unexpected reviewed runtime attribution/)
  }
  const provider='org.bouncycastle:bcprov-jdk15to18:1.72 MIT'
  assert(notices.includes(provider+'\n'))
  for(const [replacement,error] of [
    ['',/Unexpected Bouncy Castle modules/],
    [provider+'\n'+provider.replace('bcprov','bctest')+'\n',/Unexpected Bouncy Castle modules/],
    [provider.replace('1.72','1.70')+'\n',/Unexpected Bouncy Castle attribution/],
    [provider.replace('MIT','Apache-2.0')+'\n',/Unexpected Bouncy Castle attribution/]
  ]){
    const bytes=notices.replace(provider+'\n',replacement)
    const pins=JSON.parse(pinBytes)
    pins[runtime]=createHash('sha256').update(bytes).digest('hex')
    fs.writeFileSync(file,bytes)
    fs.writeFileSync(pinFile,JSON.stringify(pins))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,error)
  }
  fs.writeFileSync(file,notices)
  fs.writeFileSync(pinFile,pinBytes)
  const fullTexts=['licenses/Apache-2.0.txt','licenses/BouncyCastle.txt','licenses/ThreeTenBP.txt','licenses/Boost.txt','licenses/LECTAV-GPL-3.0.txt']
  for(const name of [...fullTexts,'math/katex-LICENSE.txt','math/markdown-it-LICENSE.txt',
    'licenses/Markdown-dependencies.txt','geo/LICENSE_country-region-data.txt']){
    const path='app/src/main/assets/'+name
    const location=join(cwd,path)
    const original=fs.readFileSync(location,'utf8')
    const pins=JSON.parse(pinBytes)
    if(fullTexts.includes(name)){
      const truncated=original.slice(0,200)
      pins[path]=createHash('sha256').update(truncated).digest('hex')
      fs.writeFileSync(location,truncated)
      fs.writeFileSync(pinFile,JSON.stringify(pins))
      const changed=run()
      assert.equal(changed.status,1)
      assert.match(changed.stderr,/Changed license text/)
    }
    delete pins[path]
    fs.unlinkSync(location)
    fs.writeFileSync(pinFile,JSON.stringify(pins))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,/Missing required attribution/)
    fs.writeFileSync(location,original)
    fs.writeFileSync(pinFile,pinBytes)
  }
  // MIT clause counts alone cannot detect missing BSD terms or a swapped URL.
  const mdPath='app/src/main/assets/licenses/Markdown-dependencies.txt'
  const mdFile=join(cwd,mdPath)
  const md=fs.readFileSync(mdFile,'utf8')
  for(const [bytes,error] of [
    [md.slice(0,md.indexOf('https://github.com/fb55/')),/Unexpected Markdown notice count/],
    [md.replace('Redistributions in binary form','Test'),/Changed Markdown license/],
    [md.replace('mdurl/blob/2.0.0','mdurl/blob/0.0.0'),/Unexpected Markdown source/],
    [md.replace('Copyright Joyent','Test'),/Changed Markdown license/]
  ]){
    const pins=JSON.parse(pinBytes)
    pins[mdPath]=createHash('sha256').update(bytes).digest('hex')
    fs.writeFileSync(mdFile,bytes)
    fs.writeFileSync(pinFile,JSON.stringify(pins))
    const result=run()
    assert.equal(result.status,1)
    assert.match(result.stderr,error)
  }
  fs.writeFileSync(mdFile,md)
  fs.writeFileSync(pinFile,pinBytes)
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
  console.log('Clean export passed, hold deletion rejected by both gates, thirty-five register mutations, four pending RDE mutations, eight preparatory mutations, nine school mutations, eight FPGB mutations, ten CFA mutations, eight intermodular project mutations, twelve PFI mutations, six GESO mutations, six Batxibac mutations, twelve business FP mutations, ten IFC cycle mutations, eight IFC certificate mutations, six pathway mutations, six nocturn mutations, four research mutations, four elective mutations, eighteen runtime mutations, nine removed attributions, five truncated licenses, four Markdown mutations and six invalid asset trees rejected.')
} finally {
  fs.rmSync(cwd,{recursive:true,force:true})
}
