#!/usr/bin/env node
// Metadata-only fail-closed gate; human review of actual legal evidence remains mandatory.
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const read = p => JSON.parse(fs.readFileSync(path.join(root,p),'utf8'));
const geo=read('app/src/main/assets/geo/country-regions.json');
const index=read('app/src/main/assets/packs/index.json');
const errors=[];
const held=read('catalogue/distribution-hold.json').held;
for(const id of Object.keys(index)) if(Object.hasOwn(held,id)) errors.push('Held pack: '+id);
const records=new Map();
const required=['license','license_url','rights_holder','jurisdiction','scope','legal_basis','access_terms','database_rights','attribution','evidence_url','last_verified'];
const url = s => {try{return new URL(s).protocol==='https:'}catch{return false}};
for(const {c} of geo.countries){
  try{
    const register=read('catalogue/countries/'+c+'/sources.json');
    if(register.country!==c || !Array.isArray(register.sources)) throw Error('invalid country register');
    const map=new Map();
    for(const s of register.sources){
      if(!url(s.source_url)||map.has(s.source_url)) throw Error('invalid or duplicate source URL');
      if(!['pending','link_only','blocked','verified'].includes(s.status)) throw Error('invalid status');
      map.set(s.source_url,s);
    }
    records.set(c,map);
  }catch(e){errors.push(c+': '+e.message)}
}
// Bind these exclusions to the repository item, including its PDF and locale URLs.
const restrictedItems=new Set(['2691','2933','4758','4764','6102','6109','6296']);
const rde='repositori.educacio.gencat.cat';
// Unknown rights must stay distinct from confirmed NC-ND restrictions.
const pendingItems=new Set(['6111']);
for(const id of pendingItems){
  const item=records.get('ES')?.get('https://'+rde+'/handle/20.500.12694/'+id);
  if(item?.status!=='pending'||typeof item.release_hold!=='string'||!item.release_hold.trim())
    errors.push('Missing pending RDE hold: '+id);
}
for(const id of restrictedItems){
  const item=records.get('ES')?.get('https://'+rde+'/handle/20.500.12694/'+id);
  // A metadata link may select a language or the full record, never another item.
  if(item?.status!=='blocked'||item.license!=='CC BY-NC-ND 4.0'||
     item.license_url!=='https://creativecommons.org/licenses/by-nc-nd/4.0/'||
     typeof item.release_hold!=='string'||!item.release_hold.trim()||
     item.adaptation_allowed!==false||item.commercial_use_allowed!==false||
     (Object.hasOwn(item,'redistribution_allowed')&&item.redistribution_allowed!==false)||
     !url(item.evidence_url)||item.evidence_url.split(/[?#]/,1)[0]!==item.source_url)
    errors.push('Missing RDE exclusion: '+id);
}
// Limit exclusions to reviewed pages, leaving separately licensed documents independent.
const xtecPages=[
  'professionals/fp/titolsloe/moduls-prof-hores-optatius/',
  'batxillerat/estadaempresa/',
  'professionals/fp/cursos-despecialitzacio/',
  'infantil/decret-21-2023',
  'primaria/',
  'professionals/fp/titolsloe/',
  'professionals/fp/modelcurricular/',
  'professionals/fp/titolsloe/infcomunicacions/',
];
const xtecPaths=new Set();
for(const page of xtecPages){
  const pathName='/ca/curriculum/'+page;
  xtecPaths.add(pathName.replace(/\/$/,''));
  const item=records.get('ES')?.get('https://xtec.gencat.cat'+pathName);
  if(item?.status!=='blocked'||!item.release_hold||item.evidence_url!=='https://xtec.gencat.cat/ca/avis-legal/'||
     item.commercial_use_allowed!==false||item.adaptation_allowed!==false||item.redistribution_allowed!==false)
    errors.push('Missing XTEC exclusion: '+page);
}
for(const map of records.values()) for(const [address,record] of map){
  if(record.status!=='verified') continue;
  const u=new URL(address);
  const host=u.hostname.replace(/\.$/,'');
  if(host==='xtec.gencat.cat'&&xtecPaths.has(decodeURIComponent(u.pathname).replace(/\/+$/,'')))
    errors.push('Restricted XTEC page: '+address);
  if(![rde,'hdl.handle.net','handle.net'].includes(host)) continue;
  const id=decodeURIComponent(u.pathname).match(/\/20\.500\.12694\/(\d+)(?:\/|$)/)?.[1];
  if(pendingItems.has(id)) errors.push('Unverified RDE item: '+id);
  if(restrictedItems.has(id)) errors.push('Restricted RDE item: '+id);
}
const valid=s=>s?.status==='verified' && !s.release_hold && required.every(k=>typeof s[k]==='string'&&s[k].trim()&&!/^(unknown|pending|n\/a|tbd)$/i.test(s[k].trim())) && url(s.license_url)&&url(s.evidence_url)&&/^\d{4}-\d{2}-\d{2}$/.test(s.last_verified)&&s.redistribution_allowed===true&&s.adaptation_allowed===true&&s.commercial_use_allowed===true&&!/\b(?:NC|ND)\b/i.test(s.license);
for(const [id,[scope,version]] of Object.entries(index)){
  try{
    const pack=read('app/src/main/assets/packs/'+id+'-'+version+'.json');
    const sources=new Set(pack.courses.map(c=>c[3]));
    for(const source of sources) if(!valid(records.get(scope.split('-')[0])?.get(source))) errors.push(id+' '+scope+': unverified rights for '+source);
  }catch(e){errors.push(id+': '+e.message)}
}
import { reviewed } from './approved.mjs';
const approved = reviewed(import.meta.url,valid,records);
if(process.argv.includes('--export') && !errors.length) process.stdout.write(JSON.stringify(approved));
else if(errors.length){console.error(errors.join('\n'));console.error('BLOCKED: '+errors.length+' rights or register errors.');process.exitCode=1}
else console.log('Indexed pack rights metadata verified structurally; independently review evidence and non-indexed data.');
