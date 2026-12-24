// Contact sheets of every figure in a chapter, so they can be eyeballed quickly.
//   node figs.mjs 6 [outDir] [filePrefix]   -> outDir/ch06-figs-1.png, -2.png ... (9 figures per sheet, numbered in source order)
import fs from 'node:fs';
import path from 'node:path';
import os from 'node:os';
import { createRequire } from 'node:module';
import { pathToFileURL } from 'node:url';
import { here, chapters, chId, listChapterFiles } from './render.mjs';

const require = createRequire(import.meta.url);
const n = Number(process.argv[2]);
const ch = chapters.find((c) => c.n === n);
if (!ch) { console.error('usage: node figs.mjs <chapter number> [outDir]'); process.exit(1); }
const outDir = process.argv[3] || path.join(os.tmpdir(), 'book-figs');
fs.mkdirSync(outDir, { recursive: true });

const figs = [];
const prefix = process.argv[4] || '';
for (const f of listChapterFiles(n, prefix)) {
  const lines = fs.readFileSync(f, 'utf8').split('\n');
  let cur = null;
  lines.forEach((ln, i) => {
    if (cur === null && /^<svg/.test(ln)) cur = { file: path.basename(f), line: i + 1, src: '' }, ln = ln.replace(/^<svg/, '<svg data-fig');
    if (cur) { cur.src += ln + '\n'; if (/<\/svg>/.test(ln)) { figs.push(cur); cur = null; } }
  });
}
if (!figs.length) { console.log('no figures'); process.exit(0); }

const nm = (p) => pathToFileURL(path.join(here, 'node_modules', p)).href;
const per = 9;
const { chromium } = require('playwright');
const browser = await chromium.launch();
const page = await browser.newPage({ viewport: { width: 1500, height: 1500 }, deviceScaleFactor: 1 });
for (let s = 0; s * per < figs.length; s++) {
  const cells = figs.slice(s * per, s * per + per).map((f, k) =>
    `<div class="cell"><div class="cap">#${s * per + k + 1} — ${f.file}:${f.line}</div>${f.src}</div>`).join('');
  const html = `<!doctype html><meta charset="utf-8"><link rel="stylesheet" href="${nm('katex/dist/katex.min.css')}">
<link rel="stylesheet" href="${pathToFileURL(path.join(here, 'style.css')).href}">
<style>body{margin:10px;background:#fff;font-family:sans-serif}.sheet{display:grid;grid-template-columns:repeat(3,1fr);gap:8px}
.cell{border:1px solid #999;padding:4px;display:flex;flex-direction:column;align-items:center;justify-content:center;height:480px;overflow:hidden}
.cell svg{max-width:100%;max-height:440px;width:auto;height:auto}.cap{font:12px monospace;color:#b00;align-self:flex-start}</style>
${fs.readFileSync(path.join(here, 'figdefs.html'), 'utf8')}<div class="sheet">${cells}</div>`.replace(/<(animate|animateTransform|animateMotion|set)\b[^>]*\/>/g, '');
  const tmp = path.join(outDir, `_${chId(n)}-${s}.html`);
  fs.writeFileSync(tmp, html);
  await page.goto(pathToFileURL(tmp).href);
  await page.evaluate(() => document.fonts.ready);
  const out = path.join(outDir, `${chId(n)}-figs-${s + 1}.png`);
  await page.screenshot({ path: out, fullPage: true });
  fs.rmSync(tmp);
  console.log(out);
}
await browser.close();
console.log(`${figs.length} figures`);
