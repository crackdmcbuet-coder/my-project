// Build the web edition (animated figures, practice mode) into ../dist/web/.
//   node web.mjs
// Output: index.html, book-meta.js, ch/chNN.js (one per chapter), assets/ (css, js, fonts).
import fs from 'node:fs';
import path from 'node:path';
import { here, chapters, chId, renderChapter } from './render.mjs';

const out = path.join(here, '..', 'dist', 'web');
fs.rmSync(out, { recursive: true, force: true });
fs.mkdirSync(path.join(out, 'ch'), { recursive: true });
fs.mkdirSync(path.join(out, 'assets', 'fonts'), { recursive: true });

const esc = (s) => s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/"/g, '&quot;');
const plain = (s) => s.replace(/\$/g, '');

// ---- assets ----
const nm = (p) => path.join(here, 'node_modules', p);
let fontCss = '';
for (const [family, pkg] of [['Noto Serif Bengali', 'noto-serif-bengali'], ['Noto Sans Bengali', 'noto-sans-bengali']]) {
  for (const w of [400, 600, 700]) {
    for (const [subset, range] of [
      ['bengali', 'U+0951-0952, U+0964-0965, U+0980-09FE, U+1CD0, U+1CD2, U+1CD5-1CD6, U+1CD8, U+1CE1, U+1CEA, U+1CED, U+1CF2, U+1CF5-1CF7, U+200C-200D, U+20B9, U+25CC, U+A8F1'],
      ['latin', 'U+0000-00FF, U+0131, U+0152-0153, U+02BB-02BC, U+02C6, U+02DA, U+02DC, U+0304, U+0308, U+0329, U+2000-206F, U+20AC, U+2122, U+2191, U+2193, U+2212, U+2215, U+FEFF, U+FFFD'],
    ]) {
      const f = `${pkg}-${subset}-${w}-normal.woff2`;
      fs.copyFileSync(nm(`@fontsource/${pkg}/files/${f}`), path.join(out, 'assets', 'fonts', f));
      fontCss += `@font-face{font-family:"${family}";font-style:normal;font-weight:${w};font-display:swap;src:url("fonts/${f}") format("woff2");unicode-range:${range}}\n`;
    }
  }
}
// KaTeX: stylesheet + woff2 fonts only
let katexCss = fs.readFileSync(nm('katex/dist/katex.min.css'), 'utf8')
  .replace(/,url\(fonts\/[^)]+\.woff\) format\("woff"\)/g, '')
  .replace(/,url\(fonts\/[^)]+\.ttf\) format\("truetype"\)/g, '');
for (const f of fs.readdirSync(nm('katex/dist/fonts'))) {
  if (f.endsWith('.woff2')) fs.copyFileSync(nm(`katex/dist/fonts/${f}`), path.join(out, 'assets', 'fonts', f));
}
fs.writeFileSync(path.join(out, 'assets', 'fonts.css'), fontCss);
fs.writeFileSync(path.join(out, 'assets', 'katex.css'), katexCss);
fs.copyFileSync(nm('markdown-it-texmath/css/texmath.css'), path.join(out, 'assets', 'texmath.css'));
// shared component styles: the print sheet minus its page boxes
const bookCss = fs.readFileSync(path.join(here, 'style.css'), 'utf8').replace(/@page[^{]*\{(?:[^{}]|\{[^{}]*\})*\}/g, '');
fs.writeFileSync(path.join(out, 'assets', 'book.css'), bookCss);
fs.copyFileSync(path.join(here, 'web', 'web.css'), path.join(out, 'assets', 'web.css'));
fs.copyFileSync(path.join(here, 'web', 'web.js'), path.join(out, 'assets', 'web.js'));

// ---- chapters ----
const meta = { title: 'নবম-দশম গণিত অল-ইন-ওয়ান', chapters: [] };
let bytes = 0;
for (const ch of chapters) {
  const r = renderChapter(ch, { web: true });
  if (!r.files.length) continue;
  const id = chId(ch.n);
  const js = `BOOK.load(${JSON.stringify(id)}, ${JSON.stringify(r.html).replace(/<\/script/gi, '<\\/script')});\n`;
  fs.writeFileSync(path.join(out, 'ch', `${id}.js`), js);
  bytes += js.length;
  meta.chapters.push({ id, bn: ch.bn, title: ch.title, en: ch.en, sections: r.sections.map((s) => ({ id: s.id, title: plain(s.title), ex: s.isExercise })) });
  console.log(`${id}: ${(js.length / 1e6).toFixed(2)} MB, ${r.stats.svg} figures, ${r.errors.length} math errors`);
}
fs.writeFileSync(path.join(out, 'book-meta.js'), `window.BOOK_META = ${JSON.stringify(meta)};\n`);

// ---- index.html (home is complete at rest; chapters load on demand) ----
const cards = meta.chapters.map((c) => `
      <article class="chcard"><div class="no">${c.bn}</div><div class="body">
        <a class="t" href="#${c.id}">${esc(c.title)}</a><div class="en">${esc(c.en)}</div>
        <div class="chips">${c.sections.filter((s) => s.ex).map((s) => `<a class="ex" href="#${s.id}">${esc(s.title)}</a>`).join('')}</div>
      </div></article>`).join('');
const drawer = meta.chapters.map((c) => `<a href="#${c.id}"><span class="n">${c.bn}</span><span>${esc(c.title)}</span></a>`).join('\n      ');
const html = `<!DOCTYPE html>
<html lang="bn">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>${meta.title}</title>
<meta name="claude:search" content="নবম-দশম শ্রেণির গণিত পাঠ্যবইয়ের বাংলা সহায়ক বই: প্রতিটি অধ্যায়ের ধারণা সহজ ভাষায়, সূত্র, ইনফোগ্রাফিক, ধাপে ধাপে আঁকা অ্যানিমেটেড চিত্র এবং সব অনুশীলনীর পূর্ণ সমাধান। A Bengali study guide and solution book for the Bangladesh Class 9-10 (SSC) mathematics textbook, with chapter explanations, formulas, animated geometry figures and worked solutions; a practice mode hides the solutions.">
<link rel="stylesheet" href="assets/fonts.css">
<link rel="stylesheet" href="assets/katex.css">
<link rel="stylesheet" href="assets/texmath.css">
<link rel="stylesheet" href="assets/book.css">
<link rel="stylesheet" href="assets/web.css">
</head>
<body>
${fs.readFileSync(path.join(here, 'figdefs.html'), 'utf8')}
<div class="progress" id="progress"></div>
<header class="topbar">
  <button class="tb-btn" id="menu" type="button" aria-controls="drawer">☰ সূচি</button>
  <div class="ttl"><a href="#">${meta.title}</a></div>
  <button class="tb-btn" id="practice" type="button" aria-pressed="false" title="চালু করলে সব সমাধান লুকানো থাকে; আগে নিজে চেষ্টা করো">অনুশীলন মোড</button>
</header>
<nav class="drawer" id="drawer" aria-label="অধ্যায়ের তালিকা">
  <h2>অধ্যায়সমূহ</h2>
      <a href="#"><span class="n">⌂</span><span>শুরুর পাতা</span></a>
      ${drawer}
</nav>
<div class="scrim" id="scrim"></div>
<main>
  <div id="home">
    <header class="home-head">
      <span class="eyebrow">নবম-দশম শ্রেণি · এসএসসি</span>
      <h1>গণিত অল-ইন-ওয়ান</h1>
      <p>প্রতিটি ধারণার সহজ ব্যাখ্যা, দরকারি সব সূত্র, ধাপে ধাপে আঁকা চিত্র, আর পাঠ্যবইয়ের প্রতিটি অনুশীলনীর পূর্ণ সমাধান। এনসিটিবির ২০২৬ শিক্ষাবর্ষের “গণিত” বই অনুসরণে তৈরি একটি স্বতন্ত্র সহায়ক বই।</p>
    </header>
    <div class="chgrid">${cards}
    </div>
    <p class="howto">কমলা রঙের চিপে চাপ দিলে সরাসরি সেই অনুশীলনীতে যাবে। “অনুশীলন মোড” চালু করলে সমাধানগুলো লুকানো থাকে; নিজে চেষ্টা করে তারপর “সমাধান দেখো” চাপো। চিত্রের নিচে “ধাপে ধাপে দেখো” চাপলে আঁকাটি আবার চলে।</p>
  </div>
  <div id="view" hidden></div>
</main>
<script src="book-meta.js"></script>
<script src="assets/web.js"></script>
</body>
</html>
`;
fs.writeFileSync(path.join(out, 'index.html'), html);
const files = [];
(function walk(d) { for (const f of fs.readdirSync(d)) { const p = path.join(d, f); fs.statSync(p).isDirectory() ? walk(p) : files.push(p); } })(out);
console.log(`web edition: ${files.length} files, chapters ${(bytes / 1e6).toFixed(1)} MB -> ${out}`);
