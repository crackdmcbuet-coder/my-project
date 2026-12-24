// Lint chapter sources.
//   node check.mjs 3          -> chapter 3
//   node check.mjs 3 02       -> only files of chapter 3 whose name starts with "02"
//   node check.mjs            -> every chapter
//   add --no-layout to skip the (slower) browser layout check
// Reports: KaTeX errors, unbalanced ::: containers, bad <svg> blocks, Bengali digits in math,
// and anything wider than the printed page (formulas, tables, figures).
import fs from 'node:fs';
import os from 'node:os';
import path from 'node:path';
import { createRequire } from 'node:module';
import { pathToFileURL } from 'node:url';
import { here, chapters, chId, renderChapter, listChapterFiles } from './render.mjs';

const require = createRequire(import.meta.url);
const argv = process.argv.slice(2).filter((a) => !a.startsWith('--'));
const noLayout = process.argv.includes('--no-layout');
const want = argv[0] ? Number(argv[0]) : null;
const prefix = argv[1] || '';
const nm = (p) => pathToFileURL(path.join(here, 'node_modules', p)).href;

let browser = null;
async function layoutProblems(ch, html) {
  if (!browser) browser = await require('playwright').chromium.launch();
  const W = 665; // A4 minus margins, in CSS px
  const page = await browser.newPage({ viewport: { width: W, height: 900 } });
  const tmp = path.join(os.tmpdir(), `check-${chId(ch.n)}-${process.pid}.html`);
  fs.writeFileSync(tmp, `<!doctype html><html lang="bn"><meta charset="utf-8">
<link rel="stylesheet" href="${nm('katex/dist/katex.min.css')}"><link rel="stylesheet" href="${nm('markdown-it-texmath/css/texmath.css')}">
<link rel="stylesheet" href="${pathToFileURL(path.join(here, 'style.css')).href}"><body>${fs.readFileSync(path.join(here, 'figdefs.html'), 'utf8')}<section class="chapter">${html}</section></body></html>`);
  await page.emulateMedia({ media: 'print' });
  await page.goto(pathToFileURL(tmp).href);
  await page.evaluate(() => document.fonts.ready);
  const out = await page.evaluate((W) => {
    const res = [];
    const where = (el) => {
      const file = el.closest('.srcfile')?.dataset.file || '?';
      // nearest preceding question number / heading
      let ctx = '';
      const all = [...document.querySelectorAll('.qnum, h2, h3, .box-head .ttl')];
      for (const a of all) {
        if (a.compareDocumentPosition(el) & Node.DOCUMENT_POSITION_FOLLOWING) ctx = a.textContent.trim().slice(0, 40); else break;
      }
      return `${file} [near: ${ctx}]`;
    };
    const txt = (el) => el.textContent.replace(/\s+/g, ' ').trim().slice(0, 70);
    for (const d of document.querySelectorAll('.katex-display')) {
      const inner = d.querySelector('.katex-html'); if (!inner) continue;
      let lo = Infinity, hi = -Infinity;
      for (const b of inner.querySelectorAll(':scope > .base, :scope > .tag')) { const r = b.getBoundingClientRect(); lo = Math.min(lo, r.left); hi = Math.max(hi, r.right); }
      const over = (hi - lo) - d.clientWidth;
      if (over > 2) res.push(`display formula too wide by ${Math.round(over)}px — ${where(d)} :: ${txt(d)}`);
    }
    for (const k of document.querySelectorAll('.katex')) {
      if (k.closest('.katex-display')) continue;
      const blk = k.closest('p, li, td, th, .box-head, .figcap, div');
      const over = k.getBoundingClientRect().right - blk.getBoundingClientRect().right;
      if (over > 2) res.push(`inline formula sticks out by ${Math.round(over)}px — ${where(k)} :: ${txt(k)}`);
    }
    for (const t of document.querySelectorAll('table, svg[data-fig]')) {
      const over = t.getBoundingClientRect().width - t.parentElement.clientWidth;
      if (over > 2) res.push(`${t.tagName.toLowerCase()} too wide by ${Math.round(over)}px — ${where(t)} :: ${txt(t)}`);
    }
    for (const s of document.querySelectorAll('svg[data-fig]')) {
      const b = s.getBoundingClientRect();
      if (b.height > 700) res.push(`figure taller than 700px (${Math.round(b.height)}px) — ${where(s)}`);
      const vb = s.viewBox.baseVal;
      for (const t of s.querySelectorAll('text')) {
        const bb = t.getBBox();
        if (bb.x < vb.x - 1 || bb.y < vb.y - 1 || bb.x + bb.width > vb.x + vb.width + 1 || bb.y + bb.height > vb.y + vb.height + 1) {
          res.push(`figure label "${t.textContent.trim().slice(0, 12)}" falls outside the viewBox — ${where(s)}`); break;
        }
      }
    }
    const pageRight = document.querySelector('section.chapter').getBoundingClientRect().right;
    for (const e of document.querySelectorAll('.box')) {
      if (e.getBoundingClientRect().right > pageRight + 2) res.push(`box sticks out of the page — ${where(e)}`);
    }
    return res;
  }, W);
  await page.close();
  fs.rmSync(tmp, { force: true });
  return out;
}

let bad = 0;
for (const ch of chapters) {
  if (want && ch.n !== want) continue;
  const files = listChapterFiles(ch.n, prefix);
  if (!files.length) { if (want) console.log(`ch${ch.n}: no files`); continue; }
  const problems = [];
  for (const f of files) {
    const name = path.basename(f);
    const lines = fs.readFileSync(f, 'utf8').split('\n');
    const stack = [];
    let inSvg = false, inFence = false, svgAnim = false;
    lines.forEach((ln, i) => {
      if (/^```/.test(ln)) inFence = !inFence;
      if (inFence) return;
      if (/^#\s/.test(ln)) problems.push(`${name}:${i + 1} h1 heading not allowed (start at ##)`);
      const m = ln.match(/^(:{3,})\s*(\S*)/);
      if (m) {
        if (m[1].length !== 3) problems.push(`${name}:${i + 1} use exactly three colons`);
        if (m[2]) {
          if (!/^(goals|concept|formula|tip|warn|example|task|q|sol|fig|summary|steps|cards|tree|compare)$/.test(m[2])) problems.push(`${name}:${i + 1} unknown box type "${m[2]}"`);
          stack.push({ type: m[2], line: i + 1 });
        } else if (!stack.length) problems.push(`${name}:${i + 1} closing ::: without an opening`);
        else stack.pop();
      } else if (/^\s+:::/.test(ln)) problems.push(`${name}:${i + 1} ::: must start at column 0`);
      if (/<svg[\s>]/.test(ln)) {
        if (inSvg) problems.push(`${name}:${i + 1} nested/unclosed <svg>`);
        inSvg = true; svgAnim = /class="[^"]*\banim\b/.test(ln);
        if (!/^<svg/.test(ln)) problems.push(`${name}:${i + 1} <svg must start at column 0 on its own line`);
        if (!/viewBox=/.test(ln)) problems.push(`${name}:${i + 1} <svg needs a viewBox`);
        if (!stack.some((s) => s.type === 'fig')) problems.push(`${name}:${i + 1} <svg> must be inside a ::: fig box`);
      }
      if (inSvg && ln.trim() === '') problems.push(`${name}:${i + 1} blank line inside <svg> (breaks the HTML block)`);
      if (inSvg) {
        if (/<(style|script|foreignObject|image)\b/.test(ln)) problems.push(`${name}:${i + 1} <style>/<script>/<foreignObject>/<image> not allowed in figures`);
        if (/class="[^"]*\bdraw\b/.test(ln) && !/pathLength="1"/.test(ln)) problems.push(`${name}:${i + 1} class "draw" needs pathLength="1" on the same element`);
        if (/class="[^"]*\bdraw\b[^"]*\bdash\b|class="[^"]*\bdash\b[^"]*\bdraw\b/.test(ln)) problems.push(`${name}:${i + 1} do not combine "draw" with "dash"`);
        if (/class="[^"]*\bs\d+\b/.test(ln) && !svgAnim) problems.push(`${name}:${i + 1} step class sN used but the <svg> has no class="anim"`);
      }
      if (/<\/svg>/.test(ln)) inSvg = false;
      const noText = ln.replace(/\\text\{[^}]*\}/g, '');
      if (/\$[^$]*[০-৯][^$]*\$/.test(noText) && (noText.match(/\$/g) || []).length % 2 === 0) {
        // only flag when the digit really sits between an opening and a closing $
        const parts = noText.split('$');
        if (parts.some((p, k) => k % 2 === 1 && /[০-৯]/.test(p))) problems.push(`${name}:${i + 1} Bengali digit inside math (use 0-9 in math)`);
      }
    });
    for (const s of stack) problems.push(`${name}:${s.line} container "${s.type}" never closed`);
    if (inSvg) problems.push(`${name}: <svg> never closed`);
  }
  const r = renderChapter(ch, { strict: true, prefix });
  for (const e of r.errors) problems.push(`KaTeX: ${e.message}  ::  ${e.tex}`);
  if (/(^|>)\s*:::/m.test(r.html.replace(/<[^>]+>/g, '\n'))) problems.push('a literal ":::" shows up in the rendered text (a box fence is being read as plain text — check blank lines / nesting)');
  if (/\$\$|\\begin\{aligned\}|\\frac\{/.test(r.html.replace(/<span class="katex[\s\S]*?<\/span><\/span><\/span>/g, '').replace(/<[^>]+>/g, ''))) {
    problems.push('raw LaTeX shows up in the rendered text (unbalanced $ or $$ somewhere)');
  }
  if (!noLayout) problems.push(...(await layoutProblems(ch, r.html)));
  const notes = [];
  if (r.stats.q > r.stats.sol) notes.push(`${r.stats.q} q blocks but only ${r.stats.sol} sol blocks — every q needs a sol`);
  console.log(`ch${ch.n}${prefix ? ' [' + prefix + '*]' : ''}: ${r.stats.files} files, ${r.sections.length} sections, ${r.stats.q} q, ${r.stats.sol} sol, ${r.stats.svg} svg — ${problems.length} problems`);
  for (const p of [...problems, ...notes.map((x) => 'note: ' + x)]) console.log('  - ' + p);
  bad += problems.length;
}
if (browser) await browser.close();
process.exit(bad ? 1 : 0);
