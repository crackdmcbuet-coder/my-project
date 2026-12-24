// Build the book PDF.
//   node build.mjs                 -> ../dist/class-9-10-math-all-in-one.pdf (whole book, 2 passes for TOC page numbers)
//   node build.mjs --only 3        -> preview PDF of chapter 3 only (no cover/TOC)
//   node build.mjs --only 3 --part 02 -> only files of chapter 3 whose name starts with "02"
//   node build.mjs --out /path.pdf -> custom output path
//   node build.mjs --html-only     -> write the HTML and stop
import fs from 'node:fs';
import path from 'node:path';
import { createRequire } from 'node:module';
import { execFileSync } from 'node:child_process';
import { pathToFileURL } from 'node:url';
import { here, chapters, bn, chId, renderChapter, book, distDir } from './render.mjs';

const require = createRequire(import.meta.url);
const args = process.argv.slice(2);
const opt = (name) => { const i = args.indexOf(name); return i >= 0 ? args[i + 1] : null; };
const only = opt('--only') ? Number(opt('--only')) : null;
const htmlOnly = args.includes('--html-only');
const part = opt('--part') || '';
const outPdf = opt('--out') || (only
  ? path.join(distDir, 'preview', `${chId(only)}.pdf`)
  : path.join(distDir, `${book.slug}.pdf`));
fs.mkdirSync(path.dirname(outPdf), { recursive: true });

const nm = (p) => pathToFileURL(path.join(here, 'node_modules', p)).href;
const fontFace = (family, pkg, slug, subset, weight, range) => `
@font-face { font-family: "${family}"; font-style: normal; font-weight: ${weight}; font-display: block;
  src: url("${nm(`@fontsource/${pkg}/files/${slug}-${subset}-${weight}-normal.woff2`)}") format("woff2");
  unicode-range: ${range}; }`;
const BENG = 'U+0951-0952, U+0964-0965, U+0980-09FE, U+1CD0, U+1CD2, U+1CD5-1CD6, U+1CD8, U+1CE1, U+1CEA, U+1CED, U+1CF2, U+1CF5-1CF7, U+200C-200D, U+20B9, U+25CC, U+A8F1';
const LATIN = 'U+0000-00FF, U+0131, U+0152-0153, U+02BB-02BC, U+02C6, U+02DA, U+02DC, U+0304, U+0308, U+0329, U+2000-206F, U+20AC, U+2122, U+2191, U+2193, U+2212, U+2215, U+FEFF, U+FFFD';
let fonts = '';
for (const w of [400, 600, 700]) {
  fonts += fontFace('Noto Serif Bengali', 'noto-serif-bengali', 'noto-serif-bengali', 'bengali', w, BENG);
  fonts += fontFace('Noto Serif Bengali', 'noto-serif-bengali', 'noto-serif-bengali', 'latin', w, LATIN);
  fonts += fontFace('Noto Sans Bengali', 'noto-sans-bengali', 'noto-sans-bengali', 'bengali', w, BENG);
  fonts += fontFace('Noto Sans Bengali', 'noto-sans-bengali', 'noto-sans-bengali', 'latin', w, LATIN);
}

const list = only ? chapters.filter((c) => c.n === only) : chapters;
const rendered = [];
let totalErrors = 0;
for (const ch of list) {
  const r = renderChapter(ch, { prefix: part });
  if (!r.files.length) { console.log(`ch${ch.n}: (no source yet, skipped)`); continue; }
  totalErrors += r.errors.length;
  console.log(`ch${ch.n}: ${r.stats.files} files, ${r.stats.q} questions, ${r.stats.sol} solutions, ${r.stats.svg} figures, ${r.errors.length} math errors`);
  rendered.push({ ch, ...r });
}
if (!rendered.length) { console.error('nothing to build'); process.exit(1); }

const esc = (s) => s.replace(/&/g, '&amp;').replace(/</g, '&lt;');
const stripMath = (s) => esc(s.replace(/\$/g, ''));

function chapterHtml({ ch, html, sections }, pages) {
  const items = sections.map((s) => {
    const pg = pages[s.id] ? `<span class="pg">${bn(pages[s.id])}</span>` : '';
    return `<li class="${s.isExercise ? 'ex' : ''}"><a href="#${s.id}">${stripMath(s.title)}</a>${pg}</li>`;
  }).join('');
  const opener = `
<div class="chopen" id="${chId(ch.n)}">
  <div class="strip"></div><div class="lab">অধ্যায়</div><div class="bignum">${ch.bn}</div>
  <div class="main">
    <h1>${ch.title}</h1><div class="en">${ch.en}</div>
    <div class="inside"><h5>এই অধ্যায়ে যা আছে</h5><ol>${items}</ol></div>
  </div>
  <div class="src">মূল পাঠ্যবই: ${book.source}, পৃষ্ঠা ${bn(ch.pdf[0] - book.pageOffset)}–${bn(ch.pdf[1] - book.pageOffset)}</div>
</div>`;
  return `${opener}\n<section class="chapter ${chId(ch.n)}">\n${html}\n</section>`;
}

function frontHtml(pages) {
  const fill = (t) => t.replace(/\{\{title\}\}/g, book.title).replace(/\{\{tagline\}\}/g, book.tagline)
    .replace(/\{\{subject\}\}/g, book.subject).replace(/\{\{band\}\}/g, book.band || 'নবম-দশম শ্রেণি · এসএসসি').replace(/\{\{classLabel\}\}/g, book.classLabel || 'নবম-দশম শ্রেণি').replace(/\{\{chips\}\}/g, book.chips.map((c) => `<span>${c}</span>`).join(''));
  const cover = fill(fs.readFileSync(path.join(here, 'front-cover.html'), 'utf8'));
  const intro = fill(fs.readFileSync(path.join(here, 'front-intro.html'), 'utf8'));
  let toc = '<div class="front"><h1>সূচিপত্র</h1><div class="toc">';
  for (const { ch, sections } of rendered) {
    const pg = (id) => `<span class="pg">${pages[id] ? bn(pages[id]) : ''}</span>`;
    toc += `<div class="chblock"><div class="row chrow"><a href="#${chId(ch.n)}"><span class="no">অধ্যায় ${ch.bn}</span>${ch.title}</a><span class="dots"></span>${pg(chId(ch.n))}</div>`;
    for (const s of sections.filter((s) => s.isExercise)) {
      toc += `<div class="row subrow"><a href="#${s.id}">${stripMath(s.title)}</a><span class="dots"></span>${pg(s.id)}</div>`;
    }
    toc += '</div>';
  }
  toc += '</div></div>';
  return cover + intro + toc;
}

function fullHtml(pages) {
  const body = (only ? '' : frontHtml(pages)) + rendered.map((r) => chapterHtml(r, pages)).join('\n');
  return `<!doctype html><html lang="bn"><head><meta charset="utf-8">
<title>${book.docTitle}</title>
<link rel="stylesheet" href="${nm('katex/dist/katex.min.css')}">
<link rel="stylesheet" href="${nm('markdown-it-texmath/css/texmath.css')}">
<style>${fonts}</style>
<link rel="stylesheet" href="${pathToFileURL(path.join(here, 'style.css')).href}">
</head><body>${fs.readFileSync(path.join(here, 'figdefs.html'), 'utf8')}${body}</body></html>`;
}

const htmlPath = outPdf.replace(/\.pdf$/, '.html');
async function pdf(pages) {
  fs.writeFileSync(htmlPath, fullHtml(pages));
  if (htmlOnly) return;
  const { chromium } = require('playwright');
  const browser = await chromium.launch();
  const page = await browser.newPage();
  await page.goto(pathToFileURL(htmlPath).href, { waitUntil: 'load', timeout: 600000 });
  await page.evaluate(() => document.fonts.ready);
  await page.pdf({ path: outPdf, preferCSSPageSize: true, printBackground: true, outline: true, tagged: true, timeout: 1200000 });
  await browser.close();
}
function pageMap() {
  const out = execFileSync('python3', [path.join(here, 'pagemap.py'), outPdf], { encoding: 'utf8', maxBuffer: 1 << 26 });
  return JSON.parse(out);
}

await pdf({});
if (!htmlOnly) {
  if (!only) {
    const pm = pageMap();
    await pdf(pm.dests); // second pass: fill in page numbers
    const pm2 = pageMap();
    console.log(`pages: ${pm2.pages}`);
  } else {
    console.log(`pages: ${pageMap().pages}`);
  }
  fs.rmSync(htmlPath, { force: true });
  console.log(`wrote ${outPdf} (${(fs.statSync(outPdf).size / 1e6).toFixed(1)} MB)`);
}
if (totalErrors) console.log(`WARNING: ${totalErrors} math errors (run check.mjs)`);
