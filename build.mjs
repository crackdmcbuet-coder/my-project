// Builds the "উচ্চারণ ও অর্থ" companion pages from data/*.txt and renders them to PDF.
// Usage: node build.mjs            -> output/annotations.pdf + output/annotations.json
// Then:  python3 merge.py <original.pdf>
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath, pathToFileURL } from 'node:url';
import { createRequire } from 'node:module';

const require = createRequire(import.meta.url);
const { chromium } = require('playwright');

const ROOT = path.dirname(fileURLToPath(import.meta.url));
// Defaults are for the Class One book; override with DATA_DIR / OUT_DIR / PAGE_W / PAGE_H for another book.
const DATA = path.join(ROOT, process.env.DATA_DIR || 'data');
const OUT = path.join(ROOT, process.env.OUT_DIR || 'output');
const PAGE_W = Number(process.env.PAGE_W || 526.267), PAGE_H = Number(process.env.PAGE_H || 691.2); // pt, same as the original book

// MODE=math: companion pages are "solutions with easy explanations" (T/Q/E lines) instead of pronunciation + meaning.
const MATH = process.env.MODE === 'math';
const esc = (s) => s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
// English cell: a trailing Bengali "(speaker)" tag becomes a small chip
const enCell = (s) => {
  const m = s.match(/^(.*?)\s*\(([\u0980-\u09FF\s\d/,-]+)\)$/);
  return m && m[1] ? `${esc(m[1])} <span class="who">${esc(m[2])}</span>` : esc(s);
};
// maths text: "↵" = line break; "৩/৫" is drawn as a stacked fraction
// a stacked fraction stays on one line with a bracket or punctuation mark that touches it
const frac = (h) => h.replace(/([(\[]\s?)?([০-৯]+)\/([০-৯]+)(\s?[)\]][।,.;:?]?|[।,.;:?])?/g, (m, pre = '', a, b, post = '') =>
  `<span style="white-space:nowrap">${pre}<span class="frac"><span>${a}</span><span>${b}</span></span>${post}</span>`);
const br = (s) => frac(esc(s)).replace(/\s*↵\s*/g, '<br>');
const bnDigits = (n) => String(n).replace(/\d/g, (d) => '০১২৩৪৫৬৭৮৯'[d]);

// ---------- parse ----------
function parse() {
  const files = fs.readdirSync(DATA).filter((f) => f.endsWith('.txt')).sort();
  const pages = []; // {pdf, label, parts:[ [blocks] ]}
  let cur = null;
  for (const f of files) {
    const lines = fs.readFileSync(path.join(DATA, f), 'utf8').split('\n');
    lines.forEach((raw, i) => {
      const line = raw.trim();
      if (!line || line.startsWith('//')) return;
      const where = `${f}:${i + 1}`;
      if (line.startsWith('===')) {
        const [pdf, label] = line.slice(3).split('|').map((s) => s.trim());
        cur = { pdf: Number(pdf), label: label || '', parts: [[]] };
        if (!Number.isInteger(cur.pdf)) throw new Error(`${where}: bad page header`);
        pages.push(cur);
        return;
      }
      if (!cur) throw new Error(`${where}: content before first page`);
      if (line === '>>>') { cur.parts.push([]); return; }
      const m = line.match(/^([HSIWPNCTQE]):\s*(.*)$/);
      if (!m) throw new Error(`${where}: unknown line: ${line}`);
      const type = m[1];
      const f2 = m[2].split(/ \|(?: |$)/).map((s) => s.trim());
      const need = { H: 3, S: 4, I: 3, W: 3, P: 3, N: 1, C: 1, T: 1, Q: 4, E: 1 }[type];
      if (f2.length !== need) throw new Error(`${where}: ${type} needs ${need} fields, got ${f2.length}: ${line}`);
      cur.parts[cur.parts.length - 1].push({ type, f: f2 });
    });
  }
  pages.sort((a, b) => a.pdf - b.pdf);
  const seen = new Set();
  for (const p of pages) {
    if (seen.has(p.pdf)) throw new Error(`duplicate page ${p.pdf}`);
    seen.add(p.pdf);
  }
  return pages;
}

// ---------- render ----------
function triple(en, pr, bn) {
  return `<div class="en">${esc(en)}</div><div class="pr"><b>উচ্চারণ:</b> ${esc(pr)}</div><div class="bn"><b>অর্থ:</b> ${esc(bn)}</div>`;
}

function renderBlocks(blocks) {
  let html = '';
  let i = 0;
  while (i < blocks.length) {
    const b = blocks[i];
    if (b.type === 'H') {
      html += `<div class="head">${triple(...b.f)}</div>`;
      i++;
    } else if (b.type === 'S') {
      const [letter, en, pr, bn] = b.f;
      html += `<div class="inst"><span class="badge">${esc(letter)}</span><div class="instbody">${triple(en, pr, bn)}</div></div>`;
      i++;
    } else if (b.type === 'I') {
      html += '<table class="tbl"><tbody>';
      while (i < blocks.length && blocks[i].type === 'I') {
        const [en, pr, bn] = blocks[i].f;
        html += `<tr><td class="en">${enCell(en)}</td><td class="pr">${esc(pr)}</td><td class="bn">${esc(bn)}</td></tr>`;
        i++;
      }
      html += '</tbody></table>';
    } else if (b.type === 'W') {
      let tight = true;
      let cards = '';
      while (i < blocks.length && blocks[i].type === 'W') {
        const [en, pr, bn] = blocks[i].f;
        if (bn) tight = false;
        cards += `<div class="card"><div class="en">${esc(en)}</div><div class="pr">${esc(pr)}</div>${bn ? `<div class="bn">${esc(bn)}</div>` : ''}</div>`;
        i++;
      }
      html += `<div class="grid${tight ? ' tight' : ''}">${cards}</div>`;
    } else if (b.type === 'P') {
      html += `<div class="para">${triple(...b.f)}</div>`;
      i++;
    } else if (b.type === 'T') {
      html += `<div class="head"><div class="en">${br(b.f[0])}</div></div>`;
      i++;
    } else if (b.type === 'Q') {
      // label | question | answer | explanation ("↵" = line break). Runs of short items share a two-column grid.
      let cards = '';
      let short = true;
      while (i < blocks.length && blocks[i].type === 'Q') {
        const [label, q, a, x] = blocks[i].f;
        if ((q + a + x).length > 62 || /↵/.test(q + a + x)) short = false;
        cards += `<div class="qa">${label ? `<span class="badge">${esc(label)}</span>` : ''}<div class="qbody"><div class="qline">`
          + (q ? `<span class="en">${br(q)}</span>` : '')
          + (a ? `<span class="bn"><b>উত্তর:</b> ${br(a)}</span>` : '') + '</div>'
          + (x ? `<div class="pr">${br(x)}</div>` : '') + '</div></div>';
        i++;
      }
      html += `<div class="qgrid${short ? ' two' : ''}">${cards}</div>`;
    } else if (b.type === 'E') {
      html += `<div class="explain">${br(b.f[0])}</div>`;
      i++;
    } else if (b.type === 'N') {
      html += `<div class="note">${MATH ? br(b.f[0]) : esc(b.f[0])}</div>`;
      i++;
    } else if (b.type === 'C') {
      html += `<div class="cap">${MATH ? br(b.f[0]) : esc(b.f[0])}</div>`;
      i++;
    }
  }
  return html;
}

function renderHTML(pages) {
  const font = (w) => pathToFileURL(require.resolve(`@fontsource/hind-siliguri/${w}.css`)).href;
  // Hind Siliguri's 400/500/600 weights draw the digit ১ wrongly (a small teardrop), so all Bengali digits
  // (U+09E6-09EF) are taken from Noto Sans Bengali instead, at every weight, so that digits match each other.
  const digitFont = (w) => pathToFileURL(require.resolve(`@fontsource/noto-sans-bengali/files/noto-sans-bengali-bengali-${w}-normal.woff2`)).href;
  const digitFaces = [400, 500, 600, 700].map((w) =>
    `@font-face { font-family: 'BnDigits'; font-weight: ${w}; font-style: normal; src: url('${digitFont(w)}') format('woff2'); unicode-range: U+09E6-09EF; }`).join('\n');
  let body = '';
  const manifest = [];
  for (const p of pages) {
    p.parts.forEach((blocks, k) => {
      const multi = p.parts.length > 1 ? ` (${bnDigits(k + 1)}/${bnDigits(p.parts.length)})` : '';
      const label = !p.label ? 'মূল পৃষ্ঠা' : /^[\d০-৯]+$/.test(p.label) ? `বইয়ের পৃষ্ঠা ${MATH ? bnDigits(p.label) : esc(p.label)}` : esc(p.label);
      body += `
<div class="page" data-pdf="${p.pdf}">
  <div class="band">
    <div class="tag">${MATH ? 'সমাধান ও সহজ ব্যাখ্যা' : 'উচ্চারণ ও অর্থ'}</div>
    <div class="legend">${MATH ? '<span class="k en">প্রশ্ন</span><span class="k bn">উত্তর</span><span class="k pr">ব্যাখ্যা</span>' : '<span class="k en">English</span><span class="k pr">উচ্চারণ</span><span class="k bn">অর্থ</span>'}</div>
    <div class="pno">◀ ${label}${multi}</div>
  </div>
  <div class="content">${renderBlocks(blocks)}</div>
</div>`;
      manifest.push(p.pdf);
    });
  }
  const css = `
@page { size: ${PAGE_W}pt ${PAGE_H}pt; margin: 0; }
* { box-sizing: border-box; }
html, body { margin: 0; padding: 0; }
${digitFaces}
body { font-family: 'BnDigits', 'Hind Siliguri', sans-serif; color: #1d2540; -webkit-print-color-adjust: exact; print-color-adjust: exact; }
.page { width: ${PAGE_W}pt; height: ${PAGE_H}pt; position: relative; overflow: hidden; page-break-after: always; break-after: page;
  background: #fffdf6; padding: 0; --fs: 12pt; }
.band { height: 34pt; display: flex; align-items: center; gap: 10pt; padding: 0 26pt; background: linear-gradient(90deg,#0a8f4d,#0b79b8); color: #fff; }
.band .tag { font-weight: 700; font-size: 14pt; letter-spacing: .3pt; }
.band .legend { display: flex; gap: 5pt; margin-left: 6pt; }
.band .k { font-size: 7.5pt; font-weight: 600; padding: 1pt 6pt; border-radius: 8pt; background: #fff; }
.band .k.en { color: #1d2540; } .band .k.pr { color: #c2185b; } .band .k.bn { color: #0a7a3c; }
.band .pno { margin-left: auto; font-size: 9.5pt; font-weight: 600; background: rgba(255,255,255,.18); padding: 2pt 9pt; border-radius: 10pt; }
.content { position: absolute; left: 26pt; right: 26pt; top: 44pt; bottom: 16pt; font-size: var(--fs); line-height: 1.38; }
.inner { }
.en { color: #1d2540; font-weight: 600; }
.pr { color: #c2185b; font-weight: 500; }
.bn { color: #0a7a3c; font-weight: 500; }
.pr b, .bn b { font-weight: 700; font-size: .82em; opacity: .8; margin-right: .2em; }
.head { border-left: 4pt solid #0a8f4d; background: #eaf7ee; border-radius: 0 6pt 6pt 0; padding: .35em .7em; margin-bottom: .6em; }
.head .en { font-size: 1.22em; font-weight: 700; color: #0a8f4d; }
.inst { display: flex; gap: .6em; align-items: flex-start; margin: .75em 0 .3em; }
.inst:first-child { margin-top: 0; }
.badge { flex: none; min-width: 1.55em; height: 1.55em; padding: 0 .3em; border-radius: .8em; background: #e3262e; color: #fff; font-weight: 700;
  display: inline-flex; align-items: center; justify-content: center; font-size: 1.05em; line-height: 1; }
.instbody .en { font-weight: 700; }
.tbl { width: 100%; border-collapse: separate; border-spacing: 0; margin: .25em 0 .35em; border: .6pt solid #d8dbe6; border-radius: 5pt; overflow: hidden; background: #fff; }
.tbl td { width: 33.33%; padding: .22em .55em; vertical-align: top; border-top: .6pt solid #e6e8f0; border-left: .6pt solid #eef0f5; }
.tbl tr:first-child td { border-top: 0; } .tbl td:first-child { border-left: 0; }
.tbl tr:nth-child(even) td { background: #f7f8fc; }
.who { font-size: .8em; font-weight: 600; color: #5b6079; background: #eceef6; border-radius: 1em; padding: .05em .55em; white-space: nowrap; vertical-align: .08em; }
.grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(8.6em, 1fr)); gap: .4em; margin: .3em 0 .4em; }
.grid.tight { grid-template-columns: repeat(auto-fill, minmax(4.6em, 1fr)); }
.card { border: .6pt solid #d8dbe6; border-radius: 6pt; background: #fff; padding: .25em .5em; text-align: center; line-height: 1.28; }
.card .en { font-size: 1.12em; font-weight: 700; }
.para { margin: 0 0 .55em; padding: .3em .6em; background: #fff; border: .6pt solid #e2e4ee; border-radius: 5pt; }
.note { margin: .3em 0 .4em; padding: .25em .6em; font-size: .9em; color: #6a4a00; background: #fff4cf; border-radius: 5pt; border-left: 3pt solid #f2b100; }
.qgrid { display: grid; grid-template-columns: 1fr; gap: .28em .5em; margin: .2em 0 .4em; }
.qgrid.two { grid-template-columns: 1fr 1fr; }
.qa { display: flex; gap: .45em; align-items: flex-start; padding: .2em .5em; background: #fff; border: .6pt solid #e2e4ee; border-radius: 6pt; line-height: 1.3; }
.qa .badge { font-size: .78em; min-width: 1.6em; height: 1.6em; background: #0b79b8; margin-top: .12em; }
.qa .qbody { flex: 1; min-width: 0; }
.qa .qline { display: flex; flex-wrap: wrap; gap: 0 .8em; align-items: baseline; }
.qa .bn { font-weight: 700; }
.qa .pr { color: #7a3a8f; font-weight: 400; font-size: .92em; }
.frac { display: inline-flex; flex-direction: column; vertical-align: middle; text-align: center; font-size: .78em; line-height: 1.05; margin: 0 .12em; }
.frac span:first-child { border-bottom: .7pt solid currentColor; padding: 0 .18em; }
.frac span:last-child { padding: 0 .18em; }
.explain { margin: .3em 0 .45em; padding: .35em .7em; background: #eef6ff; border-left: 3pt solid #0b79b8; border-radius: 0 6pt 6pt 0; color: #1d3a5c; }
.cap { margin: .6em 0 .15em; font-size: .88em; font-weight: 700; color: #0b79b8; }
`;
  return { manifest, html: `<!doctype html><html lang="bn"><head><meta charset="utf-8">
${[400, 500, 600, 700].map((w) => `<link rel="stylesheet" href="${font(w)}">`).join('\n')}
<style>${css}</style></head><body>${body}
<script>
window.fit = async () => {
  await document.fonts.ready;
  const report = [];
  for (const page of document.querySelectorAll('.page')) {
    const c = page.querySelector('.content');
    const inner = document.createElement('div');
    inner.className = 'inner';
    while (c.firstChild) inner.appendChild(c.firstChild);
    c.appendChild(inner);
    let lo = 5, hi = 13.5;
    const fits = (fs) => { page.style.setProperty('--fs', fs + 'pt'); return inner.getBoundingClientRect().height <= c.clientHeight; };
    if (!fits(hi)) {
      for (let k = 0; k < 14; k++) { const mid = (lo + hi) / 2; if (fits(mid)) lo = mid; else hi = mid; }
      fits(lo);
      report.push([Number(page.dataset.pdf), +lo.toFixed(2)]);
    } else report.push([Number(page.dataset.pdf), hi]);
  }
  return report;
};
</script></body></html>` };
}

// ---------- auto-split ----------
// A one-part page whose text would have to shrink below AUTO_SPLIT pt is cut into 3 balanced parts
// (always an odd number of companion pages, so the originals keep their side of the spread).
const AUTO_SPLIT = Number(process.env.AUTO_SPLIT || 9);
const weight = (b) => {
  const len = (k) => Math.max(...b.f.slice(k).map((x) => x.length));
  switch (b.type) {
    case 'H': return 3.6;
    case 'T': return 2;
    case 'S': return 3 * Math.ceil(len(1) / 62) + 0.8;
    case 'P': return 3 * Math.ceil(len(0) / 70) + 0.8;
    case 'I': return Math.ceil(len(0) / 21) + 0.35;
    case 'W': return 0.75;
    case 'Q': return b.f.join('').length > 62 ? Math.ceil(b.f.join('').length / 70) + 1.1 : 1.1;
    case 'C': return 1.5;
    default: return Math.ceil(b.f[0].length / 78) + 0.7; // N, E
  }
};
function splitThree(blocks) {
  const n = blocks.length;
  if (n < 6) return null;
  const pre = [0];
  blocks.forEach((b) => pre.push(pre[pre.length - 1] + weight(b)));
  const total = pre[n];
  // a cut before index j must not leave a heading-like line at the end of a part
  const ok = (j) => !'HSCT'.includes(blocks[j - 1].type);
  const pen = (j) => (blocks[j - 1].type === blocks[j].type && 'IWQ'.includes(blocks[j].type) ? 0.6 : 0)
    + ('SCT'.includes(blocks[j].type) ? -0.8 : 0);
  let best = null;
  for (let i = 1; i < n - 1; i++) {
    if (!ok(i)) continue;
    for (let j = i + 1; j < n; j++) {
      if (!ok(j)) continue;
      const parts = [pre[i], pre[j] - pre[i], total - pre[j]];
      const cost = Math.max(...parts) - Math.min(...parts) * 0.25 + pen(i) + pen(j);
      if (!best || cost < best.cost) best = { cost, i, j };
    }
  }
  return best && [blocks.slice(0, best.i), blocks.slice(best.i, best.j), blocks.slice(best.j)];
}

const pages = parse();
fs.mkdirSync(OUT, { recursive: true });
const htmlPath = path.join(OUT, 'annotations.html');
const browser = await chromium.launch();
const page = await browser.newPage();
let report, manifest;
const autoSplit = [];
for (let pass = 0; pass < 2; pass++) {
  const r = renderHTML(pages);
  manifest = r.manifest;
  fs.writeFileSync(htmlPath, r.html);
  await page.goto(pathToFileURL(htmlPath).href, { waitUntil: 'networkidle' });
  report = await page.evaluate(() => window.fit());
  if (pass) break;
  for (const p of pages) {
    if (p.parts.length !== 1) continue;
    const size = report.find(([pdf]) => pdf === p.pdf)[1];
    if (size >= AUTO_SPLIT) continue;
    const parts = splitThree(p.parts[0]);
    if (parts) { p.parts = parts; autoSplit.push(p.pdf); }
  }
  if (!autoSplit.length) break;
}
await page.pdf({ path: path.join(OUT, 'annotations.pdf'), preferCSSPageSize: true, printBackground: true });
await browser.close();

fs.writeFileSync(path.join(OUT, 'annotations.json'), JSON.stringify(manifest));
const small = report.filter(([, fs]) => fs < 8.5);
console.log(`pages with data: ${pages.length}, annotation pages: ${manifest.length}`);
if (autoSplit.length) console.log(`auto-split into 3 parts (text was under ${AUTO_SPLIT}pt): ${autoSplit.join(' ')}`);
console.log('font sizes:', report.map(([p, s]) => `${p}:${s}`).join(' '));
if (small.length) console.log('WARNING small font on pages:', small.map(([p, s]) => `${p}(${s}pt)`).join(', '));
