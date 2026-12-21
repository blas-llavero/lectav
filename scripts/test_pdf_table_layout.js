#!/usr/bin/env node
/*
 * LECTAV PDF regression: wide lesson tables may not silently lose their
 * rightmost columns when drawn into an A4 PdfDocument canvas.
 */
"use strict";
const fs=require("node:fs");
const path=require("node:path");
const assert=require("node:assert/strict");
const html=fs.readFileSync(path.resolve(__dirname,
    "../app/src/main/assets/math/print-template.html"),"utf8");
const exporter=fs.readFileSync(path.resolve(__dirname,
    "../app/src/main/java/com/blasllavero/lectav/TypesetPdfExporter.kt"),"utf8");

function selectorRule(selector) {
  const pos=html.indexOf(selector+" {");
  assert.ok(pos>=0,"Missing CSS selector "+selector);
  const end=html.indexOf("}",pos);
  return html.slice(pos,end+1);
}
const table=selectorRule("#content table");
assert.match(table,/width:\s*100%\s*;/);
assert.match(table,/max-width:\s*100%\s*;/);
assert.match(table,/table-layout:\s*fixed\s*;/);
const cells=selectorRule("#content th, #content td");
assert.match(cells,/white-space:\s*normal\s*;/);
assert.match(cells,/overflow-wrap:\s*anywhere\s*;/);
assert.match(cells,/box-sizing:\s*border-box\s*;/);
const headers=selectorRule("#content th");
assert.doesNotMatch(headers,/white-space:\s*nowrap/);
assert.match(html,/function fitTablesToPage\(\)/);
assert.match(html,/table\.scrollWidth\s*>\s*table\.clientWidth/);
assert.match(html,/cell\.scrollWidth\s*>\s*cell\.clientWidth/);
// Font reflow and width checks must happen before the row splitter
// decides if a table fits onto a page.
const render=html.slice(html.indexOf("Promise.resolve(document.fonts.ready)"));
assert.match(render,/fitTablesToPage\(\);[\s\S]*splitLongTables\(\);/);
assert.match(render,/splitLongTables\(\);[\s\S]*fitTablesToPage\(\);[\s\S]*paginate\(\)/);
// The actual content language must govern word hyphenation, not the UI.
assert.match(html,/<html lang="__LECTAV_LANG__">/);
assert.match(exporter,/\.replace\("__LECTAV_LANG__",\s*AppLanguageSupport\.contentLanguageCode\(context\)\)/);
console.log("LECTAV PDF table layout: fixed A4 width, wrapping headers, overflow checks and content locale.");
