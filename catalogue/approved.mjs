// SPDX-License-Identifier: GPL-3.0-or-later
import assert from 'node:assert/strict'
import {createHash} from 'node:crypto'
import fs from 'node:fs'

export function reviewed(root, valid, registers) {
  const read = p => fs.readFileSync(new URL('../'+p,root),'utf8')
  const pins = JSON.parse(read('catalogue/release-pins.json'))
  const holdPath = 'catalogue/distribution-hold.json'
  const holdBytes = fs.readFileSync(new URL('../'+holdPath,root))
  assert.equal(createHash('sha256').update(holdBytes).digest('hex'),pins[holdPath],
    'Unreviewed distribution hold change')
  const held = JSON.parse(holdBytes.toString('utf8')).held
  const territories = Object.create(null), notices = [], ids = new Set()
  const key = /^[a-z0-9_-]{2,40}$/
  const label = v => typeof v === 'string' && v.trim() && !/[\r\n]/.test(v)
  const regions = new Set(JSON.parse(read('app/src/main/assets/geo/country-regions.json')).countries
    .flatMap(({c,r})=>(r??[]).map(([code])=>c+'-'+code)))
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
    if (id==='es-ifc-referencias') {
      // RD 207/2025, annex I.3 a–n. Indicative totals are not module hours.
      const why='Unexpected national IFC certificate'
      const decree='https://www.boe.es/eli/es/rd/2025/03/18/207'
      assert.deepEqual([country,version,Object.hasOwn(pack,'region'),sources.map(s=>s.source_url)],
        ['ES',1,false,[decree]],why)
      const mapping=new Map([
        ['IFC_C_001_3B','3015 3029 1782'],
        ['IFC_C_002_3B','3016 3030 1782'],
        ['IFC_C_003_3B','3016 3029 1782'],
        ['IFC_C_001_4B','0221 0222 1782'],
        ['IFC_C_002_4B','0224 0225 0226 0227 1782'],
        ['IFC_C_003_4B','0223 0228 1782'],
        ['IFC_C_001_5B','0372 0377 1782'],
        ['IFC_C_002_5B','0370 0375 0378 1782'],
        ['IFC_C_003_5B','0369 0371 0374 0376 1782'],
        ['IFC_C_004_5B','0484 0485 0486 0491 1782'],
        ['IFC_C_005_5B','0484 0485 0488 1782'],
        ['IFC_C_006_5B','0483 0485 0490 1782'],
        ['IFC_C_007_5B','0373 0485 0612 0614 0615 1782'],
        ['IFC_C_008_5B','0483 0484 0485 0613 1782']
      ])
      const titles=new Map()
      for(const [stage,code,name,url,modules] of courses){
        const certificate=name.split(' · ')[0]
        assert(mapping.has(certificate),why)
        assert.deepEqual([stage,code,url],['cert','es-'+certificate.toLowerCase().replaceAll('_','-'),decree],why)
        assert(name.endsWith(' · grado C estatal'),why)
        assert.deepEqual(modules.map(m=>m[3]),mapping.get(certificate).split(' '),why)
        mapping.delete(certificate)
        for(const [title,hours,period,key] of modules){
          assert.deepEqual([hours,period],[0,{kind:'bloc',count:1,hours:0}],why)
          assert(title.startsWith(key+' · '),why)
          if(titles.has(key))assert.equal(title,titles.get(key),why)
          titles.set(key,title)
        }
      }
      assert.equal(mapping.size,0,why)
    }
    if (id==='es-ct-preparacio-gs') {
      // CUR_Adults 2026–27 pp. 7–9. Shared B/D choices, weekly loads only.
      const why='Unexpected ES-CT preparatory course'
      const guide='https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf'
      assert.deepEqual([country,pack.region,version,courses.length,sources.map(s=>s.source_url)],
        ['ES','ES-CT',1,1,[guide]],why)
      const [stage,code,title,url,subjects]=courses[0]
      assert.deepEqual([stage,code,url],['cfgs','ct-prep-gs',guide],why)
      assert(title.endsWith('594 h + tutoria · una opció A, B, C o D'),why)
      const expected=[]
      function group(key,names,choice){
        names.forEach((name,i)=>expected.push([name+' · '+choice+' · 3 h/setm.',0,
          {kind:'bloc',count:1,hours:0},'ct-ps-'+key+'-'+(i+1)]))
      }
      group('co',['Comunicació en Llengua Catalana','Comunicació en Llengua Castellana',
        'Comunicació en Llengua Estrangera','Matemàtiques'],'comuna')
      group('a',['Dibuix Tècnic','Física','Tecnologia Industrial'],'A · tria’n 2')
      group('b',['Biologia','Ciències de la Terra i del Medi Ambient','Química'],'B · tria’n 2 o D · tria’n 1')
      group('c',['Economia de l’Empresa','Geografia','Psicologia i Sociologia'],'C · tria’n 2')
      group('d',['Educació Física'],'D · obligatòria + 1 de B')
      expected.push(['Tutoria · no avaluable · 1 h/setm.',0,{kind:'bloc',count:1,hours:0},'ct-ps-tut'])
      assert.deepEqual(subjects,expected,why)
    }
    if (id==='es-ct-escola') {
      // Decret 480/2024, annex 3. Stage and span totals never become annual loads.
      const why='Unexpected ES-CT school allocation'
      assert.deepEqual([country,pack.region,version,courses.length],['ES','ES-CT',1,12],why)
      const urls=['2023/02/07/21','2022/09/27/175','2024/12/17/480'].map(s=>'https://portaljuridic.gencat.cat/eli/es-ct/d/'+s)
      assert.deepEqual(sources.map(s=>s.source_url),urls,why)
      const fourth='cat cast le mat ef geo val tut religio rec dans bio cient class dig eco emp exp fil fq fopp llati mus le2 tec'.split(' ')
      const hours=[105,105,105,140,70,70,35,35,35,0,...Array(15).fill(70)]
      for(const [i,[stage,code,title,url,subjects]] of courses.entries()){
        const group=i<2?'infantil':i<8?'primaria':'eso'
        const expected=i<2?'ct-ei-'+(i+1):i<8?'ct-ep-'+(i-1):'ct-eso-'+(i-7)
        assert.deepEqual([stage,code,url],[group,expected,urls[i<2?0:i===11?2:1]],why)
        const keys=i<2?'autonomia comunicacio entorn diversitat':
          i<8?'cat cast le mat ef medi art '+(i>=6?'val ':'')+'religio le2':
          'cat cast le mat ef geo bio fq mus plast tec tut religio le2 class emp rob sintesi'
        assert.deepEqual(subjects.map(s=>s[3]),(i===11?fourth:keys.split(' ')).map(k=>'ct-'+k),why)
        if(i===11)assert.match(title,/tria tres optatives/,why)
        for(const [j,[name,annual,period]] of subjects.entries()){
          const h=i===11?hours[j]:0
          assert.deepEqual([annual,period],[h,{kind:'bloc',count:1,hours:h}],why)
          if(i>=2 && i<8 && /\d+ h/.test(name))assert.match(name,/a tota primària|entre 5è i 6è/,why)
          if(i>=8 && i<11 && j<13)assert.match(name,/h entre 1r i 3r$/,why)
        }
      }
    }
    if (id==='es-fp-gestion-comercio' || id==='es-fp-ventas-logistica') {
      const reason='Unexpected national business FP reference'
      assert.equal(country,'ES',reason)
      assert(!Object.hasOwn(pack,'region'),reason)
      assert.equal(version,1,reason)
      const management=id==='es-fp-gestion-comercio'
      const urls=management
        ? ['499','500'].map(n=>'https://www.boe.es/eli/es/rd/2024/05/21/'+n)
        : ['10684','10685'].map(n=>'https://www.boe.es/diario_boe/txt.php?id=BOE-A-2024-'+n)
      assert.deepEqual(sources.map(s=>s.source_url),urls,reason)
      const specific=management ? {
        ga:'0437 0438 0439 0440 0441 0442 0443 0446 0448',
        ci:'0622 0623 0625 0627 0822 0823 0824 0825 0826 0827 0828',
        ad:'0180 0647 0648 0649 0650 0651 0661 0662 0663 0664',
        af:'0647 0648 0649 0650 0651 0652 0653 0654 0655 0656 0657'
      } : {
        ac:'1226 1227 1228 1229 1230 1231 1232 1233 1234 1235',
        mp:'0623 0930 0931 1007 1008 1009 1010 1011 1012 1109 1110',
        tl:'0621 0622 0623 0624 0625 0626 0627 0628 0629 0630',
        gvec:'0623 0625 0626 0926 0927 0928 0929 0930 0931 0932 1010'
      }
      assert.deepEqual(courses.map(c=>c[1]),Object.keys(specific).map(k=>'es-fp-'+k),reason)
      for (const [stage,code,name,url,modules] of courses) {
        const key=code.slice(6),gm=key==='ga'||key==='ac'
        assert.equal(stage,gm?'cfgm':'cfgs',reason)
        assert.equal(url,urls[gm?0:1],reason)
        assert.match(name,/ · módulos estatales sin optativas$/,reason)
        const common=gm?'0156 1664 1708 1709 1710 1713':'0179 1665 1708 1709 1710'
        assert.deepEqual(modules.map(m=>m[3]),(specific[key]+' '+common).split(' ').sort(),reason)
        for(const [label,hours,timing,mid] of modules){
          assert(label.startsWith(mid+' · ') && label.slice(7).trim(),reason)
          assert.deepEqual([hours,timing],[0,{kind:'bloc',count:1,hours:0}],reason)
        }
      }
    }
    if (id==='es-fp-informatica') {
      // RD 499/2024 VIII and RD 500/2024 XV, XVII, XIX. No regional hours.
      const reason='Unexpected national IFC reference'
      assert.equal(country,'ES',reason)
      assert(!Object.hasOwn(pack,'region'),reason)
      assert.equal(version,1,reason)
      const urls=['10684','10685'].map(n=>'https://www.boe.es/buscar/doc.php?id=BOE-A-2024-'+n)
      assert.deepEqual(sources.map(s=>s.source_url),urls,reason)
      const specific={
        smr:'0221 0222 0223 0224 0225 0226 0227 0228 1713',
        asir:'0369 0370 0371 0372 0373 0374 0375 0376 0377 0378 0379',
        dam:'0373 0483 0484 0485 0486 0487 0488 0489 0490 0491 0492',
        daw:'0373 0483 0484 0485 0487 0612 0613 0614 0615 0616'
      }
      const labels=new Map()
      assert.deepEqual(courses.map(c=>c[1]),Object.keys(specific).map(k=>'es-fp-'+k),reason)
      for (const [stage,code,name,url,modules] of courses) {
        const key=code.slice(6),gm=key==='smr'
        assert.equal(stage,gm?'cfgm':'cfgs',reason)
        assert.equal(url,urls[gm?0:1],reason)
        assert(name.startsWith(key.toUpperCase()+' · '),reason)
        const codes=[...specific[key].split(' '),gm?'0156':'0179',gm?'1664':'1665','1708','1709','1710']
        assert.deepEqual(modules.map(m=>m[3]),codes.sort(),reason)
        for (const [label,hours,timing,mid] of modules) {
          assert(label.startsWith(mid+' · ') && label.slice(7).trim(),reason)
          assert.deepEqual([hours,timing],[0,{kind:'bloc',count:1,hours:0}],reason)
          if (labels.has(mid)) assert.equal(label,labels.get(mid),reason)
          labels.set(mid,label)
        }
      }
    }
    if (id==='es-ct-itineraris-batx') {
      assert.equal(version,2)
      assert.equal(pack.region,'ES-CT')
      assert.deepEqual(sources.map(s=>[s.source_url,s.license]),[['https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf','CC BY 4.0']])
      const research=courses.flatMap(([stage,code,,,modules])=>modules
        .filter(m=>m[3]==='ct-bat-17' || m[0].startsWith('Treball de Recerca'))
        .map(m=>[stage,code,m]))
      assert.deepEqual(research,['ct','hs','ap','mu','ge'].map(track=>[
        'batx','ct-bat-'+track+'-2',
        ['Treball de Recerca · 70 h totals · inici de la tria al 2n semestre de 1r i avaluació a 2n',0,{kind:'bloc',count:1,hours:0},'ct-bat-17']
      ]),'Unexpected research hours or placement')
      // Section 1.3.1. A pair is a choice within one four-hour slot.
      const options={
        ct:[[[7,'Matemàtiques I']],[[18,'Matemàtiques II'],[19,'Matemàtiques Aplicades a les Ciències Socials II']]],
        hs:[[[26,'Llatí I'],[27,'Matemàtiques Aplicades a les Ciències Socials I']],
            [[32,'Llengua i Cultura Llatines II'],[19,'Matemàtiques Aplicades a les Ciències Socials II']]],
        ap:[[[39,'Dibuix Artístic I']],[[44,'Dibuix Artístic II']]],
        mu:[[[49,'Anàlisi Musical I'],[50,'Arts Escèniques I']],[[53,'Anàlisi Musical II'],[54,'Arts Escèniques II']]],
        ge:[[[58,'Matemàtiques Generals']],[[60,'Ciències Generals']]]
      }
      const reason='Unexpected compulsory pathway choice'
      const choiceIds=new Set(Object.values(options).flat(2).map(([n])=>'ct-bat-'+n))
      assert.deepEqual(courses.map(c=>c[1]),Object.keys(options).flatMap(track=>
        [1,2].map(year=>'ct-bat-'+track+'-'+year)),reason)
      for (const [stage,code,,,modules] of courses) {
        const [,,track,year]=code.split('-')
        const choices=options[track][Number(year)-1]
        const role=choices.length===1?'obligatòria de modalitat':
          track==='ct'?'tria’n una':'tria’n una, l’altra pot ser de modalitat'
        assert.equal(stage,'batx',reason)
        assert.deepEqual(modules.filter(m=>choiceIds.has(m[3]) ||
          / · (obligatòria de modalitat|tria’n una)/.test(m[0])),
          choices.map(([n,title])=>[title+' · 4 h/setm. · '+role,0,
            {kind:'bloc',count:1,hours:0},'ct-bat-'+n]),reason)
      }
    }
    if (id==='es-ct-nocturn') {
      assert.equal(version,1)
      assert.equal(pack.region,'ES-CT')
      assert.deepEqual(sources.map(s=>[s.source_url,s.license]),[
        ['https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=18','CC BY 4.0']
      ])
      // Section 1.12, pp. 18–19. Only the fixed common subjects belong here.
      const blocks=[
        [[2,2],[3,3],[5,2]],
        [[1,2],[14,3],[16,3]],
        [[12,2],[13,2],[15,3]]
      ]
      const reason='Unexpected nocturn block or timetable'
      assert.equal(courses.length,blocks.length,reason)
      blocks.forEach((block,i)=>{
        const [stage,code,name,,modules]=courses[i]
        const total=block.reduce((sum,[,hours])=>sum+hours,0)
        assert.deepEqual([stage,code,name],['batx','ct-bat-noc-'+(i+1),
          'Nocturn · bloc '+'I'.repeat(i+1)+' de tres · comunes fixes · '+total+' h/setm. · 2026–27'],reason)
        assert.deepEqual(modules.map(m=>m[3]),block.map(([n])=>'ct-bat-'+n),reason)
        modules.forEach(([title,hours,timing],j)=>{
          assert(title.endsWith(' · '+block[j][1]+' h/setm.'),reason)
          assert.deepEqual([hours,timing],[0,{kind:'bloc',count:1,hours:0}],reason)
        })
      })
    }
    if (id==='es-ct-optatives') {
      assert.equal(version,2)
      assert.equal(sources[0].license_url,'https://creativecommons.org/licenses/by/4.0/')
      assert.equal(pack.region,'ES-CT')
      assert.equal(sources.length,1)
      assert.equal(sources[0].license,'CC BY 4.0')
      assert.equal(sources[0].source_url,'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=8')
      assert(sources[0].attribution.includes('06/07/2026') && sources[0].attribution.includes(sources[0].rights_holder))
      assert.deepEqual(courses.map(c=>[c[0],c[1],c[4].length]),[['batx','ct-bat-opt-1',27],['batx','ct-bat-opt-2',5]])
      assert(courses.every(c=>c[4].every(m=>m[1]===0)))
      // A timetable slot is not an annual subject duration. Check both the year and the option group.
      const groups=[
        [['1a',7,'anual'],['1aa',3,'anual · Arts'],['1ac',4,'anual · Ciències i tecnologia'],
         ['1t',8,'trimestral'],['1ta',4,'trimestral · Arts'],['1e',1,'anual o trimestral segons el centre']],
        [['2a',1,'anual · 4 h/setm.'],['2t',3,'trimestral · 4 h/setm.'],['2e',1,'segons el centre · horari a confirmar']]
      ]
      for (const [year,group] of groups.entries()) {
        const expected=new Map(group.flatMap(([prefix,count,suffix])=>
          Array.from({length:count},(_,i)=>['ct-bat-opt-'+prefix+'-'+(i+1),suffix])))
        for (const [title,,,mid] of courses[year][4]) {
          assert(expected.has(mid) && title.slice(title.indexOf(' · ')+3)===expected.get(mid),
            'Wrong elective year or timetable: '+mid)
          expected.delete(mid)
        }
        assert.equal(expected.size,0)
      }
      assert.equal(courses[0][4].find(m=>m[3]==='ct-bat-opt-1e-1')[0],
        'Estada a l’Empresa · anual o trimestral segons el centre')
      assert.deepEqual(courses[1][4][4],['Estada a l’Empresa · segons el centre · horari a confirmar',0,{kind:'bloc',count:1,hours:0},'ct-bat-opt-2e-1'])
    }
    if (id==='es-ct-vies-tronc-gb') {
      assert.equal(country,'ES')
      assert.equal(pack.region,'ES-CT')
      assert.equal(version,1)
      assert.deepEqual(stages,{cfgb:'Formació professional de grau bàsic'})
      assert.equal(sources.length,1)
      const source=sources[0]
      assert.equal(source.source_url,'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FPGB.pdf#page=5')
      assert.equal(source.evidence_url,source.source_url)
      assert.equal(source.license,'CC BY 4.0')
      assert.equal(source.license_url,'https://creativecommons.org/licenses/by/4.0/')
      assert(source.attribution.includes('10/06/2026') && source.attribution.includes(source.rights_holder))
      assert.deepEqual(courses.map(c=>c[1]),['ct-gb-1','ct-gb-2','ct-gb-ef'])
    } else if (id==='es-ct-vies-projectes') {
      assert.equal(country,'ES')
      assert.equal(pack.region,'ES-CT')
      assert.equal(version,1)
      assert.deepEqual(stages,{"cfgm":"Formació professional de grau mitjà","cfgs":"Formació professional de grau superior"})
      assert.equal(sources.length,1)
      const source=sources[0]
      assert.equal(source.source_url,'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=6')
      assert.equal(source.evidence_url,source.source_url)
      assert.equal(source.license,'CC BY 4.0')
      assert.equal(source.license_url,'https://creativecommons.org/licenses/by/4.0/')
      assert(source.attribution.includes('10/06/2026') && source.attribution.includes(source.rights_holder))
      const titles=[
        ["smr","1713","SMX"],
        ["asir","0379","ASIX"],
        ["dam","0492","DAM"],
        ["daw","0616","DAW"],
        ["ga","1713","Gestió administrativa"],
        ["ad","0664","Assistència a la direcció"],
        ["af","0657","Administració i finances"],
        ["ac","1713","Activitats comercials"],
        ["ci","0828","Comerç internacional"],
        ["mp","1012","Màrqueting i publicitat"],
        ["tl","0630","Transport i logística"],
        ["gvec","0932","Gestió de vendes i espais comercials"]
      ]
      assert.deepEqual(courses,titles.map(([key,mid,title])=>[
        mid==='1713'?'cfgm':'cfgs','ct-pi-'+key,title+' · 2n · només Projecte Intermodular',
        source.source_url,[[mid+' · Projecte Intermodular · '+title,0,{kind:'bloc',count:1,hours:0},mid]]
      ]),'Unexpected intermodular project')
    } else if (id==='es-ct-vies-fp-ifc') {
      assert.equal(country,'ES')
      assert.equal(pack.region,'ES-CT')
      assert.equal(version,2)
      assert.deepEqual(stages,{"cfgm":"Formació professional de grau mitjà","cfgs":"Formació professional de grau superior"})
      assert.equal(sources.length,1)
      const source=sources[0]
      assert.equal(source.source_url,'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_FP.pdf#page=5')
      assert.equal(source.evidence_url,source.source_url)
      assert.equal(source.license,'CC BY 4.0')
      assert.equal(source.license_url,'https://creativecommons.org/licenses/by/4.0/')
      assert(source.attribution.includes('10/06/2026') && source.attribution.includes(source.rights_holder))
      assert(source.scope.includes('1709, RA2') && source.attribution.includes('RA2'))
      assert.deepEqual(courses.map(c=>c[1]),['ct-ifc-gm','ct-ifc-gs'])
    } else if (id==='es-ct-via-pfi' || id==='es-ct-via-pfi-comu') {
      const common=id==='es-ct-via-pfi-comu'
      assert.equal(country,'ES')
      assert.equal(pack.region,'ES-CT')
      assert.equal(version,1)
      assert.deepEqual(stages,{pfi:'Programes de formació i inserció · PFI'})
      assert.equal(sources.length,1)
      const source=sources[0]
      assert.equal(source.source_url,'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_PFI.pdf#page='+(common?5:6))
      assert.equal(source.evidence_url,source.source_url)
      assert.equal(source.license,'CC BY 4.0')
      assert.equal(source.license_url,'https://creativecommons.org/licenses/by/4.0/')
      assert(source.attribution.includes('14/07/2026') && source.attribution.includes(source.rights_holder))
      assert.deepEqual(courses.map(c=>c[1]),[common?'ct-pfi-comu':'ct-pfi-general'])
    } else if (id==='es-ct-via-geso') {
      assert.equal(country,'ES')
      assert.equal(pack.region,'ES-CT')
      assert.equal(version,1)
      assert.deepEqual(stages,{adults:'Formació de persones adultes · CFA'})
      assert.equal(sources.length,1)
      assert.equal(sources[0].source_url,'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=5')
      assert.equal(sources[0].license,'CC BY 4.0')
      assert.equal(sources[0].license_url,'https://creativecommons.org/licenses/by/4.0/')
      assert(sources[0].attribution.includes('10/06/2026'))
      assert.deepEqual(courses.map(c=>c[1]),['ct-cfa-geso-1','ct-cfa-geso-2'])
    } else if (id==='es-ct-via-batxibac') {
      assert.equal(country,'ES')
      assert.equal(pack.region,'ES-CT')
      assert.equal(version,1)
      assert.deepEqual(stages,{batx:'Batxillerat'})
      assert.equal(sources.length,1)
      assert.equal(sources[0].source_url,'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Batxillerat.pdf#page=10')
      assert.equal(sources[0].license,'CC BY 4.0')
      assert.equal(sources[0].license_url,'https://creativecommons.org/licenses/by/4.0/')
      assert(sources[0].attribution.includes('06/07/2026'))
      assert.deepEqual(courses.map(c=>c[1]),['ct-bat-bac-1','ct-bat-bac-2'])
    } else if (id==='es-ct-transversal-instrumental') {
      assert.equal(country,'ES')
      assert.equal(pack.region,'ES-CT')
      assert.equal(version,1)
      assert.deepEqual(stages,{adults:'Formació de persones adultes · CFA'})
      assert.equal(sources.length,1)
      assert.equal(sources[0].source_url,'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=15')
      assert.equal(sources[0].license,'CC BY 4.0')
      assert.equal(sources[0].license_url,'https://creativecommons.org/licenses/by/4.0/')
      assert(sources[0].attribution.includes('10/06/2026'))
      assert.deepEqual(courses.map(c=>c[1]),[1,2,3,4].map(n=>'ct-cfa-fi-'+n))
    } else if (id==='es-ct-transversal-cfa') {
      assert.equal(country,'ES')
      assert.equal(pack.region,'ES-CT')
      assert.equal(version,1)
      assert.deepEqual(stages,{adults:'Formació de persones adultes · CFA'})
      assert.equal(sources.length,1)
      assert.equal(sources[0].source_url,'https://documents.espai.educacio.gencat.cat/IPCNormativa/DOIGC/CUR_Adults.pdf#page=11')
      assert.equal(sources[0].license,'CC BY 4.0')
      assert.equal(sources[0].license_url,'https://creativecommons.org/licenses/by/4.0/')
      assert(sources[0].attribution.includes('10/06/2026'))
      assert.deepEqual(courses.map(c=>c[1]),['ca','es','oc','en','fr','tic'].flatMap(lang=>
        [0,1,2].map(n=>'ct-cfa-'+lang+'-'+(lang==='tic'?n:n+1))))
    } else if (id==='fr-cycle1-maternelle') {
      assert.equal(country,'FR')
      assert.equal(version,1)
      assert(!Object.hasOwn(pack,'region'))
      assert.equal(scope,'France · École maternelle · cycle 1 · 2026-2027')
      assert.deepEqual(stages,{infantil:'École maternelle'})
      assert.deepEqual(courses.map(c=>c[1]),['fr-mat-ps','fr-mat-ms','fr-mat-gs'])
      assert.equal(sources.length,1)
      assert.equal(sources[0].source_url,'https://eduscol.education.gouv.fr/5256/l-ecole-maternelle-une-ecole-de-l-epanouissement-et-des-premiers-apprentissages-scolaires')
      assert.equal(sources[0].license,'Licence Ouverte Etalab 2.0')
      assert.equal(sources[0].license_url,'https://github.com/etalab/licence-ouverte/blob/master/LO.md')
      assert(sources[0].attribution.includes('novembre 2026'))
    } else if (id==='fr-voie-technologique') {
      assert.equal(country,'FR')
      assert.equal(version,1)
      assert.equal(scope,'France · Lycée · année 2026-2027')
      assert(!Object.hasOwn(pack,'region'))
      assert.deepEqual(stages,{batx:'Lycée général et technologique'})
      assert.deepEqual(courses.map(c=>c[1]),["fr-sthr-2de","fr-sti2d-1re","fr-sti2d-tle","fr-st2s-1re","fr-st2s-tle","fr-stmg-1re","fr-stmg-tle","fr-stl-1re","fr-stl-tle","fr-std2a-1re","fr-std2a-tle","fr-sthr-1re","fr-sthr-tle","fr-s2tmd-1re","fr-s2tmd-tle"])
      assert.deepEqual(sources.map(s=>s.source_url),[
        "https://eduscol.education.gouv.fr/5667/horaires-de-la-serie-sciences-et-technologies-de-l-industrie-et-du-developpement-durable-sti2d",
        "https://eduscol.education.gouv.fr/5673/horaires-de-la-serie-sciences-et-technologies-de-la-sante-et-du-social-st2s",
        "https://eduscol.education.gouv.fr/5691/horaires-de-la-serie-sciences-et-technologies-du-management-et-de-la-gestion-stmg",
        "https://eduscol.education.gouv.fr/5679/horaires-de-la-serie-sciences-et-technologies-de-laboratoire-stl",
        "https://eduscol.education.gouv.fr/5685/horaires-de-la-serie-sciences-et-technologies-du-design-et-des-arts-appliques-std2a",
        "https://eduscol.education.gouv.fr/5658/horaires-de-la-serie-sciences-et-technologies-de-l-hotellerie-et-de-la-restauration-sthr",
        "https://eduscol.education.gouv.fr/5652/horaires-de-la-serie-sciences-et-techniques-du-theatre-de-la-musique-et-de-la-danse-s2tmd"
])
      assert(sources.every(s=>s.license==='Licence Ouverte Etalab 2.0'))
    } else if (id==='fr-voie-generale') {
      assert.equal(country,'FR')
      assert.equal(version,1)
      assert.equal(scope,'France · Lycée · année 2026-2027')
      assert(!Object.hasOwn(pack,'region'))
      assert.deepEqual(stages,{batx:'Lycée général et technologique'})
      assert.deepEqual(courses.map(c=>c[1]),['fr-2de-gt','fr-1re-g','fr-tle-g'])
      assert.deepEqual(sources.map(s=>s.source_url),['https://eduscol.education.gouv.fr/5466/seconde-generale-et-technologique','https://eduscol.education.gouv.fr/5418/cycle-terminal-de-la-voie-generale'])
      assert(sources.every(s=>s.license==='Licence Ouverte Etalab 2.0'))
    } else if (id==='fr-segpa-prepa') {
      assert.equal(country,'FR')
      assert.equal(version,1)
      assert(!Object.hasOwn(pack,'region'))
      assert.equal(scope,'France · Collège · SEGPA et prépa-métiers · 2026-2027')
      assert.deepEqual(stages,{eso:'Collège'})
      assert.deepEqual(courses.map(c=>c[1]),["fr-segpa-6e","fr-segpa-5e","fr-segpa-4e","fr-segpa-3e","fr-prepa-metiers-3e"])
      assert.deepEqual(courses.map(c=>c[2]),["Sixième SEGPA","Cinquième SEGPA","Quatrième SEGPA","Troisième SEGPA","Troisième prépa-métiers"])
      assert.deepEqual(sources.map(s=>s.source_url),["https://eduscol.education.gouv.fr/5412/sections-d-enseignement-general-et-professionnel-adapte","https://eduscol.education.gouv.fr/5214/la-classe-de-troisieme-dite-prepa-metiers"])
      assert(sources.every(s=>s.license==='Licence Ouverte Etalab 2.0' && s.license_url==='https://github.com/etalab/licence-ouverte/blob/master/LO.md' && s.attribution.includes('DGESCO')))
    } else if (id==='fr-secondaire') {
      assert.equal(country,'FR')
      assert.equal(version,1)
      assert.equal(scope,'France · Collège · horaires hebdomadaires communs')
      assert(!Object.hasOwn(pack,'region'))
      assert.deepEqual(stages,{eso:'Collège'})
      assert.deepEqual(courses.map(c=>c[1]),['fr-col-6e','fr-col-5e','fr-col-4e','fr-col-3e'])
      assert.equal(sources.length,1)
      assert.equal(sources[0].license,'Licence Ouverte Etalab 2.0')
      assert.equal(sources[0].source_url,'https://eduscol.education.gouv.fr/5208/l-organisation-des-enseignements-au-college')
    } else if (country==='FR') {
      assert.equal(id,'fr-elementaire')
      const history=JSON.parse(read('catalogue/countries/FR/sources.json')).historicalSources
      assert(history.some(s=>s.origin==='app/src/main/assets/territories.json' && s.release_hold && s.source_url===sources[0].source_url))
    }
    const area = pack.region ?? country
    if (Object.hasOwn(pack,'region')) {
      assert(typeof pack.region==='string' && pack.region.startsWith(country+'-') && regions.has(pack.region))
      assert(id.startsWith(area.toLowerCase()+'-'))
    }
    const displayScope=country==='FR' ? 'France · horaires globaux en maternelle, par matière ensuite' : scope
    const entry = territories[area] ??= {scope:displayScope,stages:Object.create(null),courses:[]}
    assert.equal(entry.scope,displayScope)
    const rights = new Map()
    for (const s of sources) {
      const prior = registers.get(country).get(s.source_url)
      assert.deepEqual(prior,s,'Rights register mismatch')
      assert(valid(s) && valid(prior) && s.last_verified===reviewDate && !rights.has(s.source_url))
      assert(s.source_url===s.evidence_url && s.jurisdiction===country)
      rights.set(s.source_url,s)
      notices.push([id+' v'+version+' · '+reviewDate,s.attribution,s.scope,s.source_url,s.license,s.license_url,s.access_terms,s.database_rights].join('\n'))
    }
    assert(Array.isArray(courses) && courses.length)
    for (const row of courses) {
      const [stage,code,name,url,modules] = row
      assert.equal(stage==='adults',id==='es-ct-transversal-cfa'||id==='es-ct-transversal-instrumental'||id==='es-ct-via-geso')
      assert.equal(code.startsWith('ct-bat-noc-'),id==='es-ct-nocturn')
      assert.equal(code.startsWith('ct-bat-opt-'),id==='es-ct-optatives')
      assert.equal(code.startsWith('ct-bat-bac-'),id==='es-ct-via-batxibac')
      assert.equal(code.startsWith('ct-cfa-geso-'),id==='es-ct-via-geso')
      assert.equal(stage==='pfi',id==='es-ct-via-pfi'||id==='es-ct-via-pfi-comu')
      assert.equal(code.startsWith('ct-pfi-'),stage==='pfi')
      assert.equal(code.startsWith('ct-pi-'),id==='es-ct-vies-projectes')
      assert.equal(/^es-fp-(smr|asir|dam|daw)$/.test(code),id==='es-fp-informatica')
      assert.equal(code.startsWith('ct-ifc-'),id==='es-ct-vies-fp-ifc')
      assert.equal(stage==='cfgb',id==='es-ct-vies-tronc-gb')
      assert.equal(code.startsWith('ct-gb-'),stage==='cfgb')
      if (stage==='cfgb') {
        assert.equal(url,sources[0].source_url,'Unexpected FPGB source')
        if (code==='ct-gb-ef') {
          assert.equal(name,'Grau bàsic · detall de ciències aplicades · conjunt del cicle','Unexpected FPGB scope')
          assert.deepEqual(modules,[["Educació física · 66 h totals de cicle · distribució del centre",66,{"kind":"bloc","count":1,"hours":66},"ct-gb-ef-total"]],'Unexpected FPGB cycle hours')
        } else {
          const first=code==='ct-gb-1'
          const level=first?'I':'II'
          assert.equal(name,'Grau bàsic · '+(first?'1r':'2n')+' · àmbits comuns i tutoria')
          assert.deepEqual(modules,[
            ['Comunicació i ciències socials '+level,'ccs'],
            ['Ciències aplicades '+level,'ca'],
            ['Tutoria '+level+' · no avaluable','tut']
          ].map(([label,key])=>[label,0,{kind:'bloc',count:1,hours:0},code+'-'+key]),'Unexpected FPGB annual block')
        }
      } else if (id==='es-ct-vies-fp-ifc') {
        const gm=code==='ct-ifc-gm'
        assert.equal(stage,gm?'cfgm':'cfgs')
        assert.equal(name,(gm?'SMX':'ASIX, DAM i DAW')+' · mòduls transversals · bloc parcial')
        const codes=[gm?'0156':'0179',gm?'1664':'1665','1708','1709','1710']
        const names=["Anglès professional","Digitalització aplicada als sectors productius","Sostenibilitat aplicada al sistema productiu","Itinerari personal per a l’ocupabilitat I · RA2 de PRL bàsica abans de l’estada · 1r curs","Itinerari personal per a l’ocupabilitat II · 2n curs"]
        assert.deepEqual(modules,codes.map((mid,i)=>[mid+' · '+names[i],0,{kind:'bloc',count:1,hours:0},mid]),'Unexpected ES-CT IFC module')
      } else if (id==='es-ct-via-pfi-comu') {
        assert.equal(url,sources[0].source_url,'Unexpected PFI source')
        assert.equal(name,'PFI ordinaris · PRL i Projecte · 55 h · bloc parcial','Unexpected PFI scope')
        assert.deepEqual(modules,[
          ['Prevenció de Riscos Laborals',30,{kind:'bloc',count:1,hours:30},'ct-pfi-prl'],
          ['Projecte',25,{kind:'bloc',count:1,hours:25},'ct-pfi-projecte']
        ],'Unexpected PFI modules')
      } else if (stage==='pfi') {
        assert.equal(url,sources[0].source_url,'Unexpected PFI source')
        assert.equal(name,'PFI · formació general · 315 h · bloc parcial','Unexpected PFI scope')
        assert.deepEqual(modules.map(m=>[m[0],m[1]]),[
          ["Estratègies i eines de comunicació",110],
          ["Entorn social i territorial",45],
          ["Estratègies i eines matemàtiques",110],
          ["Incorporació al món professional",50]
        ],'Unexpected PFI modules')
        assert.deepEqual(modules.map(m=>m[3]),[1,2,3,4].map(n=>code+'-'+n),'Unexpected PFI codes')
        assert(modules.every(m=>m.length===4 && m[2]?.kind==='bloc' && m[2].count===1 && m[2].hours===m[1]),'Unexpected PFI timing')
      } else if (id==='es-ct-via-geso') {
        const title='GESO · nivell '+(code.endsWith('-1')?'I':'II')
        const hours=17*35
        assert.equal(url,sources[0].source_url,'Unexpected ES-CT pathway source')
        assert.equal(name,title+' · 595 h','Unexpected GESO level')
        assert.deepEqual(modules,[[title+' · conjunt de 17 mòduls trimestrals de 35 h',hours,{kind:'bloc',count:1,hours},code+'-bloc']],'Unexpected GESO modules')
      } else if (id==='es-ct-via-batxibac') {
        const year=code.slice(-1)
        assert.equal(stage,'batx')
        assert.equal(url,sources[0].source_url,'Unexpected ES-CT pathway source')
        assert.equal(name,'Batxibac · '+(year==='1'?'1r':'2n')+' · matèries específiques · 2026–27','Unexpected Batxibac level')
        assert.deepEqual(modules,[
          ['Llengua i Literatura Franceses · Langue et littérature françaises',0,{kind:'bloc',count:1,hours:0},'ct-bac-llf-'+year],
          ['Història de França · Histoire de France',0,{kind:'bloc',count:1,hours:0},'ct-bac-hist-'+year]
        ],'Unexpected Batxibac subjects')
      } else if (id==='es-ct-transversal-instrumental') {
        const n=Number(code.slice(-1)), hours=[280,210,210,280][n-1]
        const title='Formació instrumental · nivell '+n
        assert.equal(url,sources[0].source_url,'Unexpected CFA source')
        assert.equal(name,title+' · '+hours+' h')
        assert.deepEqual(modules,[[title+' · '+hours/35+' h/setm. · 35 setmanes',hours,{kind:'bloc',count:1,hours},code+'-bloc']],'Unexpected CFA module')
      } else if (stage==='adults') {
        assert.equal(url,sources[0].source_url,'Unexpected CFA source')
        const [,,lang,n]=code.split('-')
        const hours=(lang==='tic'?n!=='2':n==='1')?105:140
        const title={ca:'Llengua catalana',es:'Llengua castellana',oc:'Llengua occitana',en:'Anglès',fr:'Francès',tic:'COMPETIC'}[lang]
        const levels=['en','fr'].includes(lang)?['A1','A2.1','A2.2']:['A1','A2','B1']
        const label=title+(lang==='tic'?' '+(n==='0'?'inicial':n):' · nivell '+n+' · '+levels[n-1])
        assert.equal(name,label+' · '+hours+' h')
        assert.deepEqual(modules,[[label+' · '+hours/35+' h/setm. · 35 setmanes',hours,{kind:'bloc',count:1,hours},code+'-bloc']],'Unexpected CFA module')
      } else if (id==='fr-cycle1-maternelle') {
        assert.equal(stage,'infantil')
        assert.equal(name,["Petite section · 24 h/semaine au total (aménagement possible)","Moyenne section · 24 h/semaine au total","Grande section · 24 h/semaine au total"][courses.indexOf(row)])
        assert.deepEqual(modules.map(m=>m[3]),["fr-mat-langage","fr-mat-physique","fr-mat-arts","fr-mat-maths","fr-mat-temps-espace","fr-mat-monde"])
        assert.deepEqual(modules.map(m=>m[0]),["Langage oral et écrit","Activité physique","Activités artistiques","Premiers outils mathématiques","Repérage dans le temps et l’espace","Vivant, matière et objets"])
        assert(modules.every(m=>m[1]===0),'No timetable by domain in cycle 1')
      } else if (id==='fr-voie-technologique') {
        assert.equal(stage,'batx')
        const [,series,year]=code.split('-')
        assert.equal(url,sources[["sti2d","st2s","stmg","stl","std2a","sthr","s2tmd"].indexOf(series)].source_url)
        const extra={
          sti2d:['it3 i2d9 pcm6','2i2d12 pcm6'],
          st2s:['pcs3 bph5 stss7','cbph8 stss8'],
          stmg:['sgn7 mg4 de4','msgn10 de6'],
          stl:['pcm5 bb4 labo1:9','pcm5 labo2:13'],
          std2a:['pc2 oln2 dma14','amd9 ccd9'],
          sthr:['esae3 stcs10 egh5','stcs-esae13 egh5'],
          s2tmd:['eds3 cs5.5 pra5.5','cs7 pra7']
        }
        const layout=year==='2de'?'math3 fr4 hg3 lv5 eps2 sc3 emc18 egh2 sts4 stc4'
          :(year==='1re'?'fr3':'philo2')+' hg1.5 emc18 etlv4 eps2 math3 '+extra[series][year==='1re'?0:1]
        assert.deepEqual(modules.map(m=>[m[3],m[0].split(' · ')[1],m[1]]),layout.split(' ').map(item=>{
          const [,key,value]=item.match(/^(.+?):?(\d+(?:\.5)?)$/)
          return ['fr-tech-'+key,key==='emc'?'18 h/an':Math.floor(value)+' h'+(value%1?' 30':'')+'/semaine',key==='emc'?18:0]
        }))
      } else if (id==='fr-voie-generale') {
        assert.equal(stage,'batx')
        const second=code==='fr-2de-gt', first=code==='fr-1re-g'
        assert.equal(url,sources[second?0:1].source_url)
        const common=[second||first?'fr':'philo','hg','lv','eps','emc']
        const extra=second ? ['ses','math','pc','svt','snt']
          : 'sc sp-arts sp-ep sp-hggsp sp-hlp sp-llcer sp-lca sp-math sp-nsi sp-pc sp-svt sp-si sp-ses'.split(' ')
        assert.deepEqual(modules.map(m=>m[3]),common.concat(extra).map(k=>'fr-ly-'+k))
        const times=['4 h','3 h',second?'5 h 30':first?'4 h 30':'4 h','2 h','18 h/an']
        if(second) times.push('1 h 30','4 h','3 h','1 h 30','1 h 30')
        else {
          times.push(first?'2 h + 1 h 30 de maths si spécialité mathématiques non choisie':'2 h')
          for(const k of extra.slice(1)) times.push(first?'4 h':k==='sp-si'?'6 h + 2 h de sciences physiques':'6 h')
        }
        assert.deepEqual(modules.map(m=>[m[0].split(' · ')[1],m[1]]),times.map((t,i)=>i===4?[t,18]:[t+'/semaine',0]))
      } else if (id==='fr-segpa-prepa') {
        const i=courses.indexOf(row), pm=i===4
        assert.equal(stage,'eso')
        assert.equal(url,sources[pm?1:0].source_url)
        const keys='eps arts fr hg-emc lv maths st dec aides'.split(' ')
        const minutes=[[240,120,270,180,240,270,180],[180,120,270,180,180,210,270,0,150],[180,120,270,180,180,210,180,360],[180,120,240,120,180,210,120,720],[180,60,300,180,330,270,180,300]][i]
        assert.equal(minutes.reduce((a,b)=>a+b),[1500,1560,1680,1890,1800][i])
        assert.deepEqual(modules.map(m=>[m[3],m[0].split(' · ')[1],m[1]]),minutes.flatMap((m,j)=>{
          if (!m) return []
          const annual=pm && j===7
          return [[(pm?'fr-pm-':'fr-segpa-')+keys[j],Math.floor(m/60)+' h'+(m%60?' 30':'')+'/semaine'+(annual?' (180 h/an)':''),annual?180:0]]
        }))
      } else if (id==='fr-secondaire') {
        assert.equal(stage,'eso')
        const sixth=code==='fr-col-6e', third=code==='fr-col-3e'
        const subjects=sixth ? 'eps arts musique francais hg-emc lv1 maths svt-pc'
          : 'eps arts musique francais hg-emc lv1 lv2 maths svt techno pc'
        const minutes=sixth ? [240,60,60,270,180,240,270,180]
          : [180,60,60,third?240:270,third?210:180,180,150,210,90,90,90]
        assert.deepEqual(modules.map(m=>m[3]),subjects.split(' ').map(k=>'fr-col-'+k))
        assert.deepEqual(modules.map(m=>m[0].split(' · ')[1]),minutes.map(n=>Math.floor(n/60)+' h'+(n%60?' 30':'')+'/semaine'))
        assert(modules.every(m=>m[1]===0))
      } else if (id==='fr-elementaire') {
        assert.equal(scope,'France · École élémentaire · horaires hebdomadaires moyens')
        assert.equal(country,'FR')
        assert(!pack.region)
        assert.equal(stage,'primaria')
        assert.equal(courses.length,5)
        assert.equal(sources.length,1)
        assert.equal(url,'https://eduscol.education.gouv.fr/5229/l-ecole-elementaire')
        assert.equal(sources[0].license,'Licence Ouverte Etalab 2.0')
        assert.match(code,/^fr-elem-(cp|ce[12]|cm[12])$/)
        const times=code.startsWith('fr-elem-cm') ? ['8','5','1 h 30','3','2','2','2 h 30'] : ['10','5','1 h 30','3','2','2 h 30']
        assert.deepEqual(modules.map(m=>m[0].split(' · ')[1]),times.map(t=>(t.includes('h')?t:t+' h')+'/semaine'))
        assert(modules.every(m=>m[1]===0))
      } else if (id==='es-referencias-rdjunio') {
        assert.equal(country,'ES')
        assert.equal(stage,'cert')
        assert.deepEqual(courses.map(c=>c[1]),["es-imp-c-012-5b","es-aga-c-010-5b"])
        assert.equal(sources.length,2)
        const imp=code==='es-imp-c-012-5b'
        assert.equal(url,imp?'https://www.boe.es/buscar/doc.php?id=BOE-A-2026-13294':'https://www.boe.es/buscar/doc.php?id=BOE-A-2026-13295')
        assert(name.startsWith(code.slice(3).replaceAll('-','_').toUpperCase()+' · '))
        assert(modules.every(m=>m[0].startsWith(m[3]+' · ')))
        assert.deepEqual(modules.map(m=>[m[3],m[1]]),imp
          ? [['1422',60],['1423',90],['1424',150],['1761',90],['1789',90],['1782',30]]
          : [['1776',60],['1777',120],['1778',210],['1779',120],['1780',90],['1781',60],['1782',30]])
      } else if (id==='es-referencias-rd490') {
        assert.equal(country,'ES')
        assert.equal(stage,'cert')
        assert.equal(courses.length,2)
        assert.equal(sources.length,2)
        assert(['es-hot-c-016-5b','es-aga-c-011-4b'].includes(code))
        const eco=code==='es-hot-c-016-5b'
        assert.equal(url,eco?'https://www.boe.es/buscar/doc.php?id=BOE-A-2025-25700':'https://www.boe.es/buscar/doc.php?id=BOE-A-2026-13296')
        assert(name.startsWith(code.slice(3).replaceAll('-','_').toUpperCase()+' · '))
        assert(modules.every(m=>m[0].startsWith(m[3]+' · ')))
        assert.deepEqual(modules.map(m=>[m[3],m[1]]),eco
          ? [['1714',200],['1715',200],['1716',200],['0171',100],['0020',60],['0179',70],['1782',30]]
          : [['1793',90],['1794',120],['1795',90],['1796',110],['1797',90],['1782',30]])
      } else if (id==='es-referencias-rd213') {
        assert.equal(courses.length,28)
        assert.equal(sources.length,2)
        assert.equal(stage,'cert')
        assert.match(code,/^es-hot-c-(?:00[1-7]-3|00[1-6]-4|0(?:0[1-9]|1[0-5])-5)b$/)
        assert(name.startsWith(code.slice(3).replaceAll('-','_').toUpperCase()+' · '))
        assert(modules.every(m=>/^\d{4}$/.test(m[3]) && m[0].startsWith(m[3]+' · ')))
        assert.equal(modules.filter(m=>m[3]==='1782').length,1)
        if (code==='es-hot-c-015-5b') {
          assert.equal(url,'https://www.boe.es/buscar/doc.php?id=BOE-A-2025-25701')
          assert.deepEqual(modules.map(m=>[m[3],m[1]]),[['1737',200],['1738',150],['1232',160],['0020',60],['0179',70],['1782',30]])
        } else {
          assert.equal(url,'https://www.boe.es/buscar/doc.php?id=BOE-A-2025-7295')
          assert(modules.every(m=>m[1]===0))
          assert.equal(modules.some(m=>m[3]==='0178'),code==='es-hot-c-003-5b')
        }
      } else if (id==='es-ifc-referencias' || id==='es-referencias-adg' || id==='es-referencias-aga' || id==='es-referencias-mam' || id==='es-referencias-com' || id==='es-referencias-mar-deporte' || id==='es-referencias-rd211' || id==='es-referencias-rd210') {
        assert.equal(stage,'cert')
        if (id==='es-ifc-referencias') assert.match(code,/^es-ifc-c-00[1-8]-[345]b$/)
        else if (id==='es-referencias-rd211') {
          assert.equal(courses.length,65)
          assert.equal(sources.length,4)
          assert.match(code,/^es-(?:ina-c-00(?:[1-3]-3|[1-5]-4|[1-8]-5)|sea-c-00[1-9]-5|tcp-c-00(?:[1-4]-3|[1-7]-4|[1-8]-5)|tmv-c-(?:00[1-5]-3|0(?:0[1-9]|1[0-4])-4|00[12]-5))b$/)
          const article = {ina:2,sea:7,tcp:10,tmv:19}[code.split('-')[1]]
          assert.equal(url,'https://www.boe.es/diario_boe/txt.php?id=BOE-A-2025-7096#a'+article)
          assert(!modules.some(m=>['1621','1622'].includes(m[3])))
        }
        else if (id==='es-referencias-rd210') {
          assert.equal(courses.length,51)
          assert.equal(sources.length,4)
          assert.match(code,/^es-(?:eoc-c-00(?:[12]-3|[1-8]-[45])|ele-c-(?:00[12]-3|00[1-4]-4|0(?:0[1-9]|1[01])-5)|ena-c-00(?:[12]-4|[1-8]-5)|iex-c-00[1-6]-4)b$/)
          const article = {eoc:2,ele:8,ena:16,iex:21}[code.split('-')[1]]
          assert.equal(url,'https://www.boe.es/diario_boe/txt.php?id=BOE-A-2025-7588#a'+article)
        }
        else if (id==='es-referencias-mar-deporte') {
          assert.equal(courses.length,31)
          assert.equal(sources.length,2)
          if (code.startsWith('es-afd-')) {
            assert.match(code,/^es-afd-c-00(?:[12]-3|[1-6]-4)b$/)
            assert.equal(url,'https://www.boe.es/diario_boe/txt.php?id=BOE-A-2025-7193#a2')
          } else {
            assert.match(code,/^es-map-c-(?:00[12]-3|0(?:0[1-9]|1[0-3])-4|00[1-8]-5)b$/)
            assert.equal(url,'https://www.boe.es/diario_boe/txt.php?id=BOE-A-2025-7193#a12')
            if (code==='es-map-c-005-5b') assert(!modules.some(m=>['0798','0799'].includes(m[3])))
          }
        }
        else if (id==='es-referencias-com') {
          assert.match(code,/^es-com-c-(?:00[1-3]-3|00[1-6]-4|0(?:0[1-9]|1[0-3])-5)b$/)
          assert.equal(courses.length,22)
          assert.equal(sources.length,2)
          const amended = /^es-com-c-00[1-4]-4b$/.test(code)
          assert.equal(url,amended?'https://www.boe.es/diario_boe/txt.php?id=BOE-A-2026-5869':'https://www.boe.es/diario_boe/txt.php?id=BOE-A-2025-7193')
          assert(!modules.some(m=>m[3]==='1233'))
          assert.equal(modules.some(m=>m[3]==='1614'),/^es-com-c-00[56]-4b$/.test(code))
        }
        else if (id==='es-referencias-mam') assert.match(code,/^es-mam-c-00(?:[12]-[35]|[1-6]-4)b$/)
        else if (id==='es-referencias-aga') assert.match(code,/^es-aga-c-00(?:[1-7]-3|[1-9]-[45])b$/)
        else assert.match(code,/^es-adg-c-00(?:[1-4]-3|[1-3]-4|[1-5]-5)b$/)
        assert(name.startsWith(code.slice(3).replaceAll('-','_').toUpperCase()+' · '))
        assert(modules.every(m=>m[1]===0 && /^\d{4}$/.test(m[3]) && m[0].startsWith(m[3]+' · ')))
        if (id==='es-referencias-rd210') {
          const prevention = code.startsWith('es-eoc-') ? '1724' : /^es-ena-c-00[34]-5b$/.test(code) ? '0671' : '1782'
          assert.deepEqual(modules.map(m=>m[3]).filter(x=>['1724','0671','1782'].includes(x)),[prevention])
        } else if (id==='es-referencias-rd211') {
          const prevention = /^es-tcp-c-00[24]-5b$/.test(code) ? '0165' : '1782'
          assert.deepEqual(modules.map(m=>m[3]).filter(x=>['0165','1782'].includes(x)),[prevention])
        } else assert(modules.some(m=>m[3]==='1782'))
      }
      assert(row.length===5 && rights.has(url) && label(name) && key.test(code))
      assert(['infantil','primaria','eso','batx','cfgm','cfgs','cert','grau','master','adults','pfi','cfgb'].includes(stage))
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
  for (const [stage,code,,,modules] of territories['ES-CT']?.courses??[]) {
    if (code.startsWith('ct-bat-noc-')) {
      for (const track of ['ct','hs','ap','mu','ge']) {
        const shared=territories['ES-CT'].courses
          .filter(c=>[1,2].some(year=>c[1]==='ct-bat-'+track+'-'+year))
          .flatMap(c=>c[4])
        for (const m of modules) assert.deepEqual(m,shared.find(x=>x[3]===m[3]),'Inconsistent shared nocturn subject')
      }
    }
    if (code.startsWith('ct-pi-')) {
      const base=territories.ES.courses.find(c=>c[0]===stage && c[1]==='es-fp-'+code.slice(6))
      assert(base && base[4].some(b=>b[3]===modules[0][3] && b[0].includes('Proyecto intermodular')))
    }
    if (!code.startsWith('ct-ifc-')) continue
    for (const title of stage==='cfgm'?['smr']:['asir','dam','daw']) {
      const base=territories.ES.courses.find(c=>c[0]===stage && c[1]==='es-fp-'+title)
      assert(base && modules.every(m=>base[4].some(b=>b[3]===m[3])))
    }
  }
  for (const [area,pack] of Object.entries(territories)) {
    if (!area.includes('-')) continue
    const base=territories[area.split('-')[0]]
    const baseIds=new Set(base?.courses.map(row=>row[1]))
    for (const row of pack.courses) assert(!baseIds.has(row[1]),'Duplicate country and regional ID')
  }
  return {territories,notices:notices.join('\n\n')+'\n'}
}
