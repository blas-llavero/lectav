#!/usr/bin/env node
/*
 * LECTAV PDF regression tests: a complete activity must not be separated
 * from its own title, instructions, or first exercise by a page boundary.
 * Uses the actual paginator function with measured synthetic DOM rectangles.
 * No browser, Android emulator, or external dependencies required.
 */
"use strict";
const fs = require("node:fs");
const path = require("node:path");
const vm = require("node:vm");
const assert = require("node:assert/strict");

const source = fs.readFileSync(path.resolve(__dirname,
  "../app/src/main/assets/math/print-template.html"), "utf8");
const begin = source.indexOf("  function paginate() {");
const end = source.indexOf("\n  try {", begin);
assert.ok(begin >= 0 && end > begin, "Expected actual LECTAV PDF paginator");

function block(tagName, text, y1, y2, children = []) {
  const block = {
    tagName: tagName.toUpperCase(),
    textContent: text,
    children: children,
    getBoundingClientRect: () => ({ top: y1, bottom: y2 }),
    closest: () => null,
    matches: selector => selector === "ol, ul" &&
      ["OL", "UL"].includes(block.tagName),
    querySelector: selector => {
      if(selector.includes("strong") || selector.includes("b")) return null;
      if(selector.includes("li")) return children.find(x => x.tagName === "LI") || null;
      return null;
    }
  };
  return block;
}
function makeDocument(parts, totalHeight) {
  const title = block("H1", "LECTAV", 0, 40);
  const warning = block("P", "Esborrany", 50, 80);
  const content = { children: parts };
  return {
    documentElement: { clientWidth: 511, scrollHeight: totalHeight },
    body: { scrollHeight: totalHeight },
    getElementById: name => ({ title, warning, content })[name],
    querySelectorAll: () => [],
    createTreeWalker: () => ({ nextNode: () => null })
  };
}
function paginate(parts, totalHeight) {
  const sandbox = {
    document: makeDocument(parts, totalHeight),
    window: { innerWidth: 511, scrollY: 0 },
    NodeFilter: { SHOW_TEXT: 4 }
  };
  return vm.runInNewContext(
    "(" + source.slice(begin, end).trim() + ")()", sandbox);
}
function doesNotSplit(pages, begin, end) {
  const cuts = Array.from(pages.pages, pair => pair[1]).slice(0, -1);
  assert.ok(cuts.every(y => y <= begin || y >= end),
    "Unexpected page break within an activity: " + JSON.stringify(cuts));
  assert.ok(pages.pages.every(([a,b]) => b - a <= 744 + 0.1),
    "Page content exceeds the printable area");
}

// Matches reported screenshot: Activity 5 heading and instructions fit at
// the foot of a page, but the four equations were sent to the next page.
{
  const parts = [
    block("H2", "Unitat 2", 90, 130),
    block("P", "Introducció", 140, 580),
    block("H3", "Activitat 5. Troba el nombre que falta", 590, 635),
    block("P", "Calcula el valor de x en cada igualtat.", 645, 700),
    block("OL", "a) b) c) d)", 712, 1010),
    block("H3", "Activitat 6. Calcula", 1030, 1080),
    block("P", "Altres exemples", 1090, 1580)
  ];
  const result = paginate(parts, 1580);
  doesNotSplit(result, 590, 1010);
  assert.equal(result.pages[0][1], 590,
    "Entire fitting activity should start on the next PDF page");
}

// Oversized activities may span pages, but not between their heading,
// introductory text and first question/answer.
{
  const items = [];
  for(let i=0; i<10; i++) items.push(
    block("LI", "Resposta " + (i+1), 715 + i * 95, 805 + i * 95)
  );
  const parts = [
    block("H2", "Unitat 3", 90, 125),
    block("P", "Text previ", 140, 580),
    block("H3", "Activitat 8. Resol", 590, 635),
    block("P", "Calcula les fraccions", 645, 700),
    block("OL", "Preguntes", 710, 1680, items),
    block("H3", "Activitat 9. Final", 1700, 1730),
    block("P", "Darrer exemple", 1740, 1810)
  ];
  const result = paginate(parts, 1810);
  doesNotSplit(result, 590, 805);
  assert.equal(result.pages[0][1], 590,
    "Long activity's title and first answer must move together");
}

// Regression: many consecutive "keep with next" paragraphs create a huge
// group with no STRICT cut in the current page. Previously the entire term
// failed even though safe paragraph boundaries were visible within the page.
{
  const parts=[block("H2","Tema 1",90,115)];
  for(let i=0;i<8;i++) {
    const top=125+i*90;
    parts.push(block("P","Context breu:",top,top+75));
  }
  parts.push(block("P","Desenvolupament explicatiu normal",870,1290));
  const result=paginate(parts,1290);
  assert.ok(result.pages.length>=2);
  assert.ok(result.pages.every(([from,to])=>to-from<=744+0.1));
  assert.equal(result.pages[0][1],90,
    "The first strict cut must be preserved before the fallback is needed.");
  assert.ok(result.pages.some(([from,to])=>from===90 && to>90 && to<870),
    "Recover a safe paragraph boundary when the strict set is empty.");
}

console.log("LECTAV PDF pagination: activity headings protected and long linked paragraphs handled.");
