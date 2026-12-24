// Word (.docx) edition, one file per chapter, made from the same chapter sources as the PDF.
//   node docx.mjs                 -> ../dist/word/<slug>-chNN.docx for every chapter that has sources
//   node docx.mjs --only 3        -> chapter 3 only
//   node docx.mjs --skip 8,9      -> leave these chapters out
//   node docx.mjs --out /dir      -> write into another folder
// Text stays editable, formulas become Word equations (pandoc), figures become PNG pictures.
// Needs: pandoc, python3 with python-docx and Pillow (for make-reference-docx.py and the PNG shrink step).
import fs from 'node:fs';
import path from 'node:path';
import os from 'node:os';
import { createRequire } from 'node:module';
import { execFileSync, spawnSync } from 'node:child_process';
import { pathToFileURL } from 'node:url';
import { here, chapters, chId, listChapterFiles, book, distDir } from './render.mjs';

const require = createRequire(import.meta.url);
const args = process.argv.slice(2);
const opt = (name) => { const i = args.indexOf(name); return i >= 0 ? args[i + 1] : null; };
const only = opt('--only') ? Number(opt('--only')) : null;
const skip = new Set((opt('--skip') || '').split(',').filter(Boolean).map(Number));
const outDir = opt('--out') || path.join(distDir, 'word');
fs.mkdirSync(outDir, { recursive: true });

const LABEL = {
  goals: 'এই অধ্যায়ে যা শিখবে', concept: 'সহজ ভাষায়', formula: 'সূত্র', tip: 'মনে রাখো', warn: 'সাবধান! সাধারণ ভুল',
  example: 'উদাহরণ', task: 'কাজ', q: 'প্রশ্ন', sol: 'সমাধান', fig: '', summary: 'এক নজরে',
  steps: 'ধাপে ধাপে', cards: 'এক ঝলকে', tree: 'শ্রেণিবিন্যাস', compare: 'তুলনা',
};
const nm = (p) => pathToFileURL(path.join(here, 'node_modules', p)).href;
const fontFace = (family, pkg, subset, weight) => `@font-face{font-family:"${family}";font-weight:${weight};
  src:url("${nm(`@fontsource/${pkg}/files/${pkg}-${subset}-${weight}-normal.woff2`)}") format("woff2");}`;
let fonts = '';
for (const w of [400, 600, 700]) for (const s of ['bengali', 'latin']) {
  fonts += fontFace('Noto Sans Bengali', 'noto-sans-bengali', s, w) + fontFace('Noto Serif Bengali', 'noto-serif-bengali', s, w);
}

const tmpRoot = fs.mkdtempSync(path.join(os.tmpdir(), 'book-docx-'));
const refDoc = path.join(tmpRoot, 'reference.docx');
execFileSync('python3', [path.join(here, 'make-reference-docx.py'), refDoc], { stdio: 'inherit' });

const { chromium } = require('playwright');
const browser = await chromium.launch();
const page = await browser.newPage({ viewport: { width: 760, height: 1000 }, deviceScaleFactor: 2 });

// Some Word-compatible apps (LibreOffice and viewers built on it) show a placeholder mark where a sign has nothing on one
// side of it (a formula or table cell that starts with =, an ion charge such as ^{2+}) and in empty cells of aligned blocks.
// Writing such a sign as text, and putting an empty text in empty cells, avoids that and looks the same in Word.
const O = '\uE000'; const C = '\uE001';
function protectSigns(texIn) {
  // words inside \text{...} are left alone
  const kept = [];
  let tex = texIn;
  for (const c of ['textbf', 'textit', 'textrm', 'text']) tex = replaceCommand(tex, c, (a) => { kept.push(`\\${c}{${a}}`); return `\uE010${kept.length - 1}\uE011`; });
  let t = tex.replace(/\{\}\s*(?=[+\-=<>]|\\times|\\div|\\pm)/g, '');
  t = t.replace(/\{\s*([+\-=<>])\s*\}/g, (m, op) => `{${O}${op}${C}}`);
  t = t.replace(/\(\s*([+\-=<>])\s*\)/g, (m, op) => `(${O}${op}${C})`);
  t = t.replace(/([\^_])\s*([+\-])/g, (m, a, op) => `${a}{${O}${op}${C}}`);
  t = t.replace(/([+\-=<>])(\s*)(?=\}|\)|&|\\\\|$)/g, (m, op, sp, at) => {
    const prev = at > 0 ? t[at - 1] : '';
    if (prev === '\\' || prev === O) return m;
    const next = t[at + m.length] || '';
    return `${next === '}' || next === ')' ? '' : '\\;'}${O}${op}${C}${sp}`;
  });
  t = t.replace(/(^|\{|\(|&|\\\\(?:\[[^\]]*\])?)(\s*)([=<>])(?!=)/g, (m, lead, sp, op) => `${lead}${sp}${O}${op}${C}\\;`);
  t = t.replace(/\\(times|div)(\s*)(?=&|\\\\|$)/g, (m, r, sp) => `\\;${O}${r === 'times' ? '\u00d7' : '\u00f7'}${C}${sp}`);
  t = t.replace(new RegExp(`${O}(.)${C}`, 'g'), (m, op) => `\\text{${op === '-' ? '\u2212' : op}}`);
  return t.replace(/\uE010(\d+)\uE011/g, (m, k) => kept[Number(k)]);
}
function splitTop(body, sepRe) { // split on separators that are not inside braces
  const parts = []; let depth = 0; let cur = '';
  for (let i = 0; i < body.length; i++) {
    const c = body[i];
    if (depth === 0) { const m = body.slice(i).match(sepRe); if (m && m.index === 0) { parts.push(cur); cur = ''; i += m[0].length - 1; continue; } }
    if (c === '\\' && i + 1 < body.length) { cur += c + body[i + 1]; i++; continue; }
    if (c === '{') depth++; else if (c === '}') depth--;
    cur += c;
  }
  parts.push(cur);
  return parts;
}
function fillCells(tex) {
  const envRe = /\\begin\{(aligned|align\*?|split|array|matrix|pmatrix|bmatrix|vmatrix)\}(\{[^{}]*\})?([\s\S]*?)\\end\{\1\}/g;
  return tex.replace(envRe, (m, env, spec, bodyIn) => {
    const body = env === 'array' ? bodyIn : (spec || '') + bodyIn;
    if (/\\begin\{/.test(body)) return m; // nested blocks: leave as written
    const rows = splitTop(body, /^\\\\(\[[^\]]*\])?/).filter((r, i, a) => r.trim() || i < a.length - 1);
    const parsed = rows.map((row) => {
      const lead = (row.match(/^(\s*\\hline\s*)+/) || [''])[0];
      const rest = row.slice(lead.length);
      return { lead, cells: rest.trim() ? splitTop(rest, /^&/).map((cell) => (cell.replace(/\{\}/g, '').trim() ? cell : '\\text{}')) : null };
    });
    const width = Math.max(0, ...parsed.map((r) => (r.cells ? r.cells.length : 0)));
    const out = parsed.map((r) => {
      if (!r.cells) return r.lead;
      while (r.cells.length < width) r.cells.push('\\text{}'); // short rows would get empty cells
      return r.lead + r.cells.join(' & ');
    });
    const name = /^(align\*?|split)$/.test(env) ? 'aligned' : env;
    return `\\begin{${name}}${env === 'array' ? spec || '' : ''}${out.join(' \\\\ ')}\\end{${name}}`;
  });
}

// Commands the Word converter does not know: spacing struts, colours and strike-through marks.
function braceArg(tex, i) { // tex[i] === '{' -> [content, index after the closing brace]
  let depth = 0;
  for (let j = i; j < tex.length; j++) {
    if (tex[j] === '\\') { j++; continue; }
    if (tex[j] === '{') depth++;
    else if (tex[j] === '}' && --depth === 0) return [tex.slice(i + 1, j), j + 1];
  }
  return null;
}
function replaceCommand(tex, name, fn) {
  const re = new RegExp(`\\\\${name}(?![A-Za-z])\\s*`, 'g');
  let out = ''; let last = 0; let m;
  while ((m = re.exec(tex))) {
    const at = m.index + m[0].length;
    if (tex[at] !== '{') continue;
    const arg = braceArg(tex, at);
    if (!arg) continue;
    out += tex.slice(last, m.index) + fn(arg[0]);
    last = arg[1]; re.lastIndex = last;
  }
  return out + tex.slice(last);
}
function strike(content) {
  const plain = content.replace(/\\vert/g, '|').replace(/\\[,;:! ]/g, '').replace(/\\text\{([^{}]*)\}/g, '$1').trim();
  if (/^[0-9A-Za-z|+\-=.,\u0980-\u09ff ]+$/.test(plain)) return `\\text{${[...plain].map((c) => (c === ' ' ? c : c + '\u0336')).join('')}}`;
  return `{${content}}`;
}
function sanitize(tex) {
  let t = tex
    .replace(/\\rule\s*(\[[^\]]*\])?\s*\{[^{}]*\}\s*\{[^{}]*\}/g, '')
    .replace(/\\(color|textcolor|htmlClass|htmlId)\s*\{[^{}]*\}/g, '')
    .replace(/\\(mathllap|mathrlap|llap|rlap)(?![A-Za-z])/g, '')
    .replace(/\\hphantom(?![A-Za-z])/g, '\\phantom')
    .replace(/\\(tiny|scriptsize|footnotesize|small|normalsize|large|Large|LARGE|huge|Huge)(?![A-Za-z])/g, '')
    .replace(/\\(kern|mkern|hskip|mskip)\s*(-?)[\d.]+\s*(em|ex|pt|mu|px)/g, (m, c, neg) => (neg ? '' : '\\;'))
    .replace(/\\def\s*\\arraystretch\s*\{[^{}]*\}/g, '')
    .replace(/\\renewcommand\s*\{?\\arraystretch\}?\s*\{[^{}]*\}/g, '')
    .replace(/\\(b|x)?cancel\s*([0-9A-Za-z])/g, '\\$1cancel{$2}');
  t = t.replace(/\\cosec(?![A-Za-z])/g, '\\operatorname{cosec}').replace(/\\[dt]binom(?![A-Za-z])/g, '\\binom')
    .replace(/\\(xrightleftharpoons|xleftrightarrow)\s*\[[^\]]*\]/g, '\\xrightleftharpoons');
  t = replaceCommand(t, 'xleftrightarrow', (a) => `\\overset{${a}}{\\leftrightarrow}`);
  t = replaceCommand(t, 'xrightleftharpoons', (a) => `\\overset{${a}}{\\rightleftharpoons}`);
  t = replaceCommand(t, 'vphantom', () => '');
  for (const c of ['textbf', 'textit']) t = replaceCommand(t, c, (a) => `\\${c}{${a.replace(/\\text\{([^{}]*)\}/g, '$1')}}`);
  for (const c of ['bcancel', 'xcancel', 'cancel', 'sout']) t = replaceCommand(t, c, strike);
  return t;
}
function fixMath(texIn) {
  return protectSigns(fillCells(sanitize(texIn)));
}
function fixAllMath(text) {
  return text.replace(/\$\$([\s\S]+?)\$\$|\$((?:\\.|[^$\\\n])+?)\$/g, (m, disp, inl) => (disp !== undefined ? `$$${fixMath(disp)}$$` : `$${fixMath(inl)}$`));
}

// Turn the chapter's markdown into pandoc markdown; collect the figures on the way.
function convert(text, figs, figDir, tag) {
  const out = [];
  const stack = [];
  const lines = text.split('\n');
  let svg = null;
  for (let ln of lines) {
    if (svg !== null) {
      svg += ln + '\n';
      if (/<\/svg>/.test(ln)) {
        const name = `${tag}-${String(figs.length + 1).padStart(3, '0')}.png`;
        figs.push({ name, src: svg });
        out.push('', `![](${path.join(figDir, name)}){#FIG${figs.length}}`, '');
        svg = null;
      }
      continue;
    }
    if (/^<svg/.test(ln)) {
      svg = ln.replace(/^<svg/, '<svg data-fig') + '\n';
      if (/<\/svg>/.test(ln)) { // one-line figure
        const name = `${tag}-${String(figs.length + 1).padStart(3, '0')}.png`;
        figs.push({ name, src: svg }); out.push('', `![](${path.join(figDir, name)}){#FIG${figs.length}}`, ''); svg = null;
      }
      continue;
    }
    const m = ln.match(/^\s*:{3,}\s*(.*)$/);
    if (m) {
      const info = m[1].trim();
      if (info) {
        const sp = info.indexOf(' ');
        const type = sp < 0 ? info : info.slice(0, sp);
        const title = sp < 0 ? '' : info.slice(sp + 1).trim();
        const known = Object.prototype.hasOwnProperty.call(LABEL, type);
        stack.push({ type: known ? type : 'concept', title });
        out.push('', `::: {custom-style="Box ${known ? type : 'concept'}"}`, '');
        const label = known ? LABEL[type] : '';
        let head = '';
        if (type === 'q') head = `প্রশ্ন ${title}`.trim() + '.';
        else if (type === 'sol') head = 'সমাধান:';
        else if (type === 'fig') head = '';
        else if (title && label && !title.startsWith(label)) head = `${label}: ${title}`;
        else head = title || label;
        if (head) out.push(`**${head.replace(/\*/g, '')}**`, '');
      } else if (stack.length) {
        const b = stack.pop();
        if (b.type === 'fig' && b.title) out.push('', `*${/^চিত্র/.test(b.title) ? b.title : 'চিত্র: ' + b.title}*`, '');
        out.push('', ':::', '');
      }
      continue;
    }
    if (ln.includes('(ক)') && !ln.trimStart().startsWith('|')) ln = ln.replace(/(?:[ \t]{2,}|[ \t]*(?:&emsp;|\u2003)+[ \t]*)\((খ|গ|ঘ)\)/g, ' \u2003\u2002($1)');
    out.push(ln);
  }
  while (stack.length) { stack.pop(); out.push('', ':::', ''); }
  return fixAllMath(out.join('\n'));
}

async function renderFigs(figs, dir) {
  if (!figs.length) return [];
  const cells = figs.map((f, k) => `<div class="cell" id="f${k}">${f.src}</div>`).join('\n');
  const html = `<!doctype html><meta charset="utf-8"><style>${fonts}</style>
<link rel="stylesheet" href="${nm('katex/dist/katex.min.css')}">
<link rel="stylesheet" href="${pathToFileURL(path.join(here, 'style.css')).href}">
<style>body{margin:0;background:#fff;width:665px}.cell{display:inline-block;padding:4px;background:#fff;max-width:665px}
.cell svg{max-width:657px;height:auto;display:block}</style>
${fs.readFileSync(path.join(here, 'figdefs.html'), 'utf8')}${cells}`.replace(/<(animate|animateTransform|animateMotion|set)\b[^>]*\/>/g, '');
  const tmp = path.join(dir, '_figs.html');
  fs.writeFileSync(tmp, html);
  await page.goto(pathToFileURL(tmp).href);
  await page.evaluate(() => document.fonts.ready);
  const widths = [];
  for (let k = 0; k < figs.length; k++) {
    const el = page.locator(`#f${k}`);
    const box = await el.boundingBox();
    widths.push(box ? box.width : 400);
    await el.screenshot({ path: path.join(dir, figs[k].name) });
  }
  fs.rmSync(tmp);
  return widths;
}

const list = chapters.filter((c) => (only ? c.n === only : !skip.has(c.n)));
let warnTotal = 0;
for (const ch of list) {
  const files = listChapterFiles(ch.n, '');
  if (!files.length) continue;
  const work = path.join(tmpRoot, chId(ch.n));
  fs.mkdirSync(work, { recursive: true });
  const figs = [];
  let md = `---\ntitle: "অধ্যায় ${ch.bn}: ${ch.title}"\nsubtitle: "${book.docTitle}"\nlang: bn\n---\n\n`;
  for (const f of files) md += convert(fs.readFileSync(f, 'utf8'), figs, work, chId(ch.n)) + '\n\n';
  const widths = await renderFigs(figs, work);
  // picture width in inches (96 px per inch), at most the text column
  md = md.replace(/\{#FIG(\d+)\}/g, (m, k) => `{width=${Math.min(6.3, (widths[k - 1] || 400) / 96).toFixed(2)}in}`);
  if (figs.length) execFileSync('python3', ['-c', `
import sys, glob
from PIL import Image
for f in glob.glob(sys.argv[1] + '/*.png'):
    im = Image.open(f).convert('RGB')
    im.quantize(colors=128, method=Image.Quantize.MEDIANCUT, dither=Image.Dither.NONE).save(f, optimize=True)
`, work]);
  const mdPath = path.join(work, 'chapter.md');
  fs.writeFileSync(mdPath, md);
  const out = path.join(outDir, `${book.slug}-${chId(ch.n)}.docx`);
  const r = spawnSync('pandoc', [mdPath, '-f',
    'markdown+tex_math_dollars+fenced_divs+bracketed_spans+pipe_tables+lists_without_preceding_blankline+raw_html+native_divs+link_attributes-implicit_figures-smart',
    '-t', 'docx', '--reference-doc', refDoc, '-o', out], { encoding: 'utf8', maxBuffer: 1 << 28 });
  if (r.status !== 0) { console.log(`${chId(ch.n)}: pandoc FAILED\n${(r.stderr || '').slice(0, 600)}`); continue; }
  const warns = (r.stderr || '').split('\n').filter((l) => /Could not convert TeX math/.test(l)).length;
  warnTotal += warns;
  if (warns && process.env.DOCX_DEBUG) console.log((r.stderr || '').slice(0, 6000));
  console.log(`${chId(ch.n)}: ${files.length} files, ${figs.length} figures, ${warns} formulas left as TeX -> ${path.basename(out)} (${(fs.statSync(out).size / 1e6).toFixed(1)} MB)`);
  fs.rmSync(work, { recursive: true, force: true });
}
await browser.close();
fs.rmSync(tmpRoot, { recursive: true, force: true });
if (warnTotal) console.log(`note: ${warnTotal} formulas could not be converted to Word equations and are left as TeX text`);
