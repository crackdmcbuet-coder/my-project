// Markdown (+ LaTeX math, containers, inline SVG) -> HTML fragment.
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import MarkdownIt from 'markdown-it';
import container from 'markdown-it-container';
import texmath from 'markdown-it-texmath';
import katex from 'katex';

export const here = path.dirname(fileURLToPath(import.meta.url));
// One build serves several books. BOOK=<dir> selects a book directory holding book.json, src/ and dist/;
// without it the original math book next to this folder is built.
export const bookRoot = process.env.BOOK ? path.resolve(process.env.BOOK) : path.join(here, '..');
export const srcDir = path.join(bookRoot, 'src');
export const distDir = path.join(bookRoot, 'dist');
const bookJson = path.join(bookRoot, 'book.json');
export const book = fs.existsSync(bookJson)
  ? JSON.parse(fs.readFileSync(bookJson, 'utf8'))
  : { ...JSON.parse(fs.readFileSync(path.join(here, 'book-math.json'), 'utf8')), chapters: JSON.parse(fs.readFileSync(path.join(here, 'chapters.json'), 'utf8')) };
export const chapters = book.chapters;

const BN = '০১২৩৪৫৬৭৮৯';
export const bn = (x) => String(x).replace(/[0-9]/g, (d) => BN[d]);
export const chId = (n) => 'ch' + String(n).padStart(2, '0');

// Box types. The text after the type name becomes the box title.
const BOXES = {
  goals:   { label: 'এই অধ্যায়ে যা শিখবে' },
  concept: { label: 'সহজ ভাষায়' },
  formula: { label: 'সূত্র' },
  tip:     { label: 'মনে রাখো' },
  warn:    { label: 'সাবধান! সাধারণ ভুল' },
  example: { label: 'উদাহরণ' },
  task:    { label: 'কাজ' },
  q:       { label: '' },
  sol:     { label: 'সমাধান' },
  fig:     { label: '' },
  summary: { label: 'এক নজরে' },
  // infographic boxes (HTML, text wraps by itself)
  steps:   { label: 'ধাপে ধাপে' },
  cards:   { label: 'এক ঝলকে' },
  tree:    { label: 'শ্রেণিবিন্যাস' },
  compare: { label: 'তুলনা' },
};

export function makeRenderer({ strict = false } = {}) {
  const errors = [];
  const katexShim = {
    renderToString(tex, opts) {
      try {
        return katex.renderToString(tex, {
          ...opts,
          throwOnError: true,
          strict: 'ignore',
          trust: false,
          output: 'html',
        });
      } catch (e) {
        errors.push({ tex: tex.slice(0, 160), message: String(e.message || e) });
        if (strict) return `<code class="math-error">${tex.replace(/</g, '&lt;')}</code>`;
        return katex.renderToString(tex, { ...opts, throwOnError: false, strict: 'ignore', output: 'html' });
      }
    },
  };

  const md = new MarkdownIt({ html: true, typographer: false, linkify: false });
  md.use(texmath, { engine: katexShim, delimiters: 'dollars', katexOptions: {} });

  for (const [name, def] of Object.entries(BOXES)) {
    md.use(container, name, {
      validate: (params) => params.trim().split(/\s+/)[0] === name,
      render(tokens, idx) {
        const tok = tokens[idx];
        if (tok.nesting !== 1) return '</div></div>\n';
        const title = tok.info.trim().slice(name.length).trim();
        const t = md.renderInline(title);
        if (name === 'q') {
          return `<div class="box q"><div class="qnum">${t || '•'}</div><div class="box-body">\n`;
        }
        if (name === 'fig') {
          return `<div class="box fig"><div class="box-body" data-caption="${title.replace(/"/g, '&quot;')}">\n`;
        }
        const head =
          name === 'sol'
            ? `<div class="box-head">${t || def.label}</div>`
            : `<div class="box-head"><span class="tag">${def.label}</span>${t ? `<span class="ttl">${t}</span>` : ''}</div>`;
        return `<div class="box ${name}">${head}<div class="box-body">\n`;
      },
    });
  }

  // figure captions: emit after the body
  const origFigClose = md.renderer.rules['container_fig_close'];
  md.renderer.rules['container_fig_close'] = (tokens, idx, opts, env, self) => {
    // find the matching open token to read the caption
    let depth = 0, cap = '';
    for (let i = idx; i >= 0; i--) {
      if (tokens[i].type === 'container_fig_close') depth++;
      if (tokens[i].type === 'container_fig_open') { depth--; if (depth === 0) { cap = tokens[i].info.trim().slice(3).trim(); break; } }
    }
    return (cap ? `<div class="figcap">${md.renderInline(cap)}</div>` : '') + '</div></div>\n';
  };

  return { md, errors };
}

export function listChapterFiles(n, prefix = '') {
  const dir = path.join(srcDir, chId(n));
  if (!fs.existsSync(dir)) return [];
  return fs.readdirSync(dir).filter((f) => f.endsWith('.md') && f.startsWith(prefix)).sort().map((f) => path.join(dir, f));
}

// Authors write every container with exactly three colons and close it with a bare ":::".
// markdown-it-container needs an outer container to use MORE colons than anything nested in it,
// so re-number the fences by nesting height here. Also tags figure <svg> so CSS can tell them from KaTeX's.
export function preprocess(text) {
  const lines = text.split('\n');
  const stack = [];
  const fences = []; // {open, close, height}
  let inFence = false;
  lines.forEach((ln, i) => {
    if (/^```/.test(ln)) inFence = !inFence;
    if (inFence) return;
    // chapter numbers in headings carry Bengali digits ("অধ্যায় 9" -> "অধ্যায় ৯")
    if (/^#{1,4}\s.*অধ্যায় \d/.test(ln)) {
      lines[i] = ln = ln.replace(/অধ্যায় (\d+)/g, (m, n) => 'অধ্যায় ' + n.replace(/\d/g, (d) => '০১২৩৪৫৬৭৮৯'[d]));
    }
    // answer options written on one line: "(ক) ...  (খ) ..." — keep a wide gap (plain double spaces collapse)
    if (ln.includes('(ক)') && !ln.trimStart().startsWith('<') && !ln.trimStart().startsWith('|')) {
      lines[i] = ln = ln.replace(/(?:[ \t]{2,}|[ \t]*(?:&emsp;|\u2003)+[ \t]*)\((খ|গ|ঘ)\)/g, ' &emsp;&ensp;($1)');
    }
    const m = ln.match(/^:{3,}\s*(.*)$/);
    if (!m) return;
    if (m[1].trim()) {
      const f = { open: i, close: -1, height: 0, info: m[1].trim() };
      stack.forEach((a, k) => { a.height = Math.max(a.height, stack.length - k); });
      stack.push(f); fences.push(f);
    } else if (stack.length) {
      stack.pop().close = i;
    } else {
      lines[i] = ''; // stray closer
    }
  });
  for (const f of fences) {
    const colons = ':'.repeat(3 + f.height);
    lines[f.open] = `${colons} ${f.info}`;
    if (f.close >= 0) lines[f.close] = colons; else lines.push('', colons);
  }
  return lines.join('\n').replace(/^<svg(?=[\s>])/gm, '<svg data-fig');
}

// The PDF shows the finished state of every figure: drop SMIL animation elements.
export const stripSmil = (html) => html
  .replace(/<(animate|animateTransform|animateMotion|set)\b[^>]*\/>/g, '')
  .replace(/<(animate|animateTransform|animateMotion|set)\b[^>]*>[\s\S]*?<\/\1>/g, '');

// Render one chapter. Returns { html, sections:[{id,title,isExercise}], errors, stats }
export function renderChapter(ch, { strict = false, prefix = '', web = false } = {}) {
  const files = listChapterFiles(ch.n, prefix);
  const { md, errors } = makeRenderer({ strict });
  const sections = [];
  let h2 = 0;
  md.renderer.rules.heading_open = (tokens, idx, opts, env, self) => {
    const tok = tokens[idx];
    if (tok.tag === 'h2') {
      h2++;
      const title = tokens[idx + 1].content;
      const id = `${chId(ch.n)}-s${h2}`;
      const isExercise = /^\s*(অনুশীলনী|নমুনা প্রশ্ন)/.test(title);
      sections.push({ id, title, isExercise });
      tok.attrSet('id', id);
      if (isExercise) tok.attrJoin('class', 'exercise-head');
    }
    return self.renderToken(tokens, idx, opts);
  };
  let html = '';
  const stats = { files: files.length, q: 0, sol: 0, svg: 0 };
  for (const f of files) {
    let text = fs.readFileSync(f, 'utf8');
    stats.q += (text.match(/^:::\s*q(\s|$)/gm) || []).length;
    stats.sol += (text.match(/^:::\s*sol(\s|$)/gm) || []).length;
    stats.svg += (text.match(/<svg/g) || []).length;
    html += `\n<div class="srcfile" data-file="${path.basename(f)}">\n` + md.render(preprocess(text)) + '\n</div>';
  }
  if (!web) html = stripSmil(html);
  return { html, sections, errors, stats, files };
}
