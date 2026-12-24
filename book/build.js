#!/usr/bin/env node
/*
 * অষ্টম শ্রেণির গণিত — সহজ ব্যাখ্যা ও পূর্ণাঙ্গ সমাধান
 * Markdown (content/chNN/*.md) -> HTML -> PDF (Chromium)
 *
 *   node build.js                      পড়ার সংস্করণ (স্ক্রিন) -> dist/class-8-math-all-in-one.pdf
 *   node build.js --edition print      ছাপার সংস্করণ (ভেতরের পৃষ্ঠা, বাঁধাই-মার্জিনসহ) -> dist/class-8-math-print-interior.pdf
 *   node build.js --edition cover      ছাপার প্রচ্ছদ (সামনে + পেছনে, ৩ মিমি ব্লিডসহ) -> dist/class-8-math-print-cover.pdf
 *   node build.js --all                তিনটিই
 *   node build.js --only ch03 --png    শুধু একটি অধ্যায়ের প্রিভিউ -> dist/preview-ch03.pdf (+ পৃষ্ঠার PNG)
 *   node build.js --only ch04 --match '^[1-4]' --tag a --png   অধ্যায়ের কিছু ফাইলের প্রিভিউ -> dist/preview-ch04-a.pdf
 *   node build.js --check              শুধু গণিত/মার্কআপ ভুল খোঁজে, PDF বানায় না
 */
const fs = require('fs');
const path = require('path');
const { execFileSync } = require('child_process');
const MarkdownIt = require('markdown-it');
const mdContainer = require('markdown-it-container');
const katex = require('katex');

const ROOT = __dirname;
let CONTENT = path.join(ROOT, 'content');
let DIST = path.join(ROOT, 'dist');

/* বইয়ের তথ্য — লেখক/প্রকাশক/মূল্য বসালে নামপত্র ও প্রচ্ছদে দেখাবে; ফাঁকা রাখলে বাদ যাবে */
const BOOK = {
  klass: 'অষ্টম শ্রেণি',
  title: 'গণিত',
  subtitle: 'সহজ ব্যাখ্যা ও পূর্ণাঙ্গ সমাধান',
  tagline: 'প্রতিটি ধারণার সহজ ব্যাখ্যা · পাঠ্যবইয়ের সব উদাহরণ ও কাজ · সব অনুশীলনীর ধাপে ধাপে সমাধান',
  basis: 'জাতীয় শিক্ষাক্রম ও পাঠ্যপুস্তক বোর্ডের (এনসিটিবি) ২০২৬ শিক্ষাবর্ষের অষ্টম শ্রেণির গণিত পাঠ্যবই অনুসরণে',
  author: '',
  publisher: '',
  price: '',
  published: 'প্রথম প্রকাশ: ডিসেম্বর ২০২৬',
};
const OUT = { screen: 'class-8-math-all-in-one', print: 'class-8-math-print-interior', cover: 'class-8-math-print-cover' };

const CHAPTERS = [
  { n: 1, dir: 'ch01', title: 'প্যাটার্ন', tb: '১–১১' },
  { n: 2, dir: 'ch02', title: 'মুনাফা', tb: '১২–২৭' },
  { n: 3, dir: 'ch03', title: 'পরিমাপ', tb: '২৮–৪৬' },
  { n: 4, dir: 'ch04', title: 'বীজগণিতীয় সূত্রাবলি ও প্রয়োগ', tb: '৪৭–৭৪' },
  { n: 5, dir: 'ch05', title: 'বীজগণিতীয় ভগ্নাংশ', tb: '৭৫–৯৬' },
  { n: 6, dir: 'ch06', title: 'সরল সহসমীকরণ', tb: '৯৭–১১৪' },
  { n: 7, dir: 'ch07', title: 'সেট', tb: '১১৫–১২৪' },
  { n: 8, dir: 'ch08', title: 'চতুর্ভুজ', tb: '১২৫–১৪০' },
  { n: 9, dir: 'ch09', title: 'পিথাগোরাসের উপপাদ্য', tb: '১৪১–১৪৭' },
  { n: 10, dir: 'ch10', title: 'বৃত্ত', tb: '১৪৮–১৫৮' },
  { n: 11, dir: 'ch11', title: 'তথ্য ও উপাত্ত', tb: '১৫৯–১৭৪' },
];

// অন্য বই:  node build.js --book <slug> …  →  books/<slug>/book.json (book, out, chapters) ও books/<slug>/content/
const BOOK_EXTRA = {};
const BOOK_SLUG = (() => { const i = process.argv.indexOf('--book'); return i > -1 ? process.argv[i + 1] : null; })();
if (BOOK_SLUG) {
  const base = path.join(ROOT, 'books', BOOK_SLUG);
  const cfg = JSON.parse(fs.readFileSync(path.join(base, 'book.json'), 'utf8'));
  Object.assign(BOOK, cfg.book || {});
  Object.assign(OUT, cfg.out || {});
  CHAPTERS.length = 0; CHAPTERS.push(...cfg.chapters);
  CONTENT = path.join(base, 'content');
  if (cfg.coverArt) BOOK_EXTRA.coverArt = cfg.coverArt;
  if (cfg.css) BOOK_EXTRA.css = cfg.css;
  DIST = path.join(ROOT, 'dist', BOOK_SLUG);
}

const ORD = ['', 'প্রথম', 'দ্বিতীয়', 'তৃতীয়', 'চতুর্থ', 'পঞ্চম', 'ষষ্ঠ', 'সপ্তম', 'অষ্টম', 'নবম', 'দশম', 'একাদশ', 'দ্বাদশ', 'ত্রয়োদশ', 'চতুর্দশ', 'পঞ্চদশ', 'ষোড়শ', 'সপ্তদশ', 'অষ্টাদশ', 'ঊনবিংশ', 'বিংশ'];
const bn = (s) => String(s).replace(/[0-9]/g, (d) => '০১২৩৪৫৬৭৮৯'[d]);
const esc = (s) => String(s).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;');

const args = process.argv.slice(2);
const opt = (name) => (args.includes(name) ? args[args.indexOf(name) + 1] : null);
const only = opt('--only');
const wantPng = args.includes('--png');
const checkOnly = args.includes('--check');
const match = opt('--match') ? new RegExp(opt('--match')) : null; // ফাইলের নাম ছাঁকনি (প্রিভিউর জন্য)
const tag = opt('--tag'); // প্রিভিউ ফাইলের নামে বাড়তি অংশ
const editions = args.includes('--all') ? ['screen', 'print', 'cover'] : [opt('--edition') || 'screen'];

const DOCX = args.includes('--docx'); // Word রপ্তানি: গণিত TeX রেখে শুধু HTML লেখে (docx.js দেখো)
let problems = [];

/* ---------- Markdown ---------- */
const md = new MarkdownIt({ html: true, typographer: false, breaks: false });

// শিরোনামসহ রঙিন বাক্স
const BOXES = {
  easy: 'সহজ ভাষায়',
  def: 'সংজ্ঞা',
  formula: 'সূত্র',
  rule: 'নিয়ম',
  example: 'উদাহরণ',
  tip: 'মনে রাখো',
  warn: 'সাবধান',
  theorem: 'উপপাদ্য',
  work: 'কাজ',
  summary: 'এক নজরে',
  practice: 'নিজে করো',
};
for (const [name, label] of Object.entries(BOXES)) {
  md.use(mdContainer, name, {
    render(tokens, idx) {
      const t = tokens[idx];
      if (t.nesting === 1) {
        const extra = t.info.trim().slice(name.length).trim();
        const title = extra ? md.renderInline(extra) : label;
        const chip = extra && !['example', 'theorem', 'work'].includes(name) ? `<span class="box-tag">${label}</span>` : '';
        return `<div class="box ${name}"><div class="box-title">${chip}<span>${title}</span></div>\n`;
      }
      return '</div>\n';
    },
  });
}
// প্রশ্ন ও সমাধান
md.use(mdContainer, 'q', {
  render(tokens, idx) {
    const t = tokens[idx];
    if (t.nesting === 1) {
      const extra = t.info.trim().slice(1).trim();
      const label = extra ? (/^[০-৯0-9]/.test(extra) ? 'প্রশ্ন ' + extra : extra) : 'প্রশ্ন';
      return `<div class="q"><div class="q-no">${md.renderInline(label)}</div>\n`;
    }
    return '</div>\n';
  },
});
md.use(mdContainer, 'sol', {
  render(tokens, idx) {
    const t = tokens[idx];
    if (t.nesting === 1) {
      const extra = t.info.trim().slice(3).trim();
      return `<div class="sol"><div class="sol-title">${extra ? md.renderInline(extra) : 'সমাধান'}</div>\n`;
    }
    return '</div>\n';
  },
});

function renderMath(tex, display, file) {
  if (DOCX) return display ? `<span class="math display">\\[${esc(tex)}\\]</span>` : `<span class="math inline">\\(${esc(tex)}\\)</span>`;
  try {
    return katex.renderToString(tex, { displayMode: display, throwOnError: true, strict: false, output: 'html', trust: false });
  } catch (e) {
    problems.push(`${file}: গণিত ভুল: ${e.message.replace(/\n/g, ' ')}  ⟵ ${tex.slice(0, 80)}`);
    return `<code class="math-error">${esc(tex)}</code>`;
  }
}

// ভেতরে-ভেতরে বসানো ::: বাক্স: বাইরের বাক্সকে লম্বা বেড়া (::::) দেয়, যাতে লেখককে গুনতে না হয়
function fixFences(src, file) {
  const lines = src.split('\n');
  const stack = [];
  lines.forEach((line, i) => {
    const m = /^\s*:{3,}\s*(.*)$/.exec(line);
    if (!m) return;
    if (m[1].trim()) stack.push({ i, rest: m[1].trim(), height: 0 });
    else {
      const node = stack.pop();
      if (!node) return problems.push(`${file}: বাড়তি ::: (লাইন ${i + 1})`);
      const fence = ':'.repeat(3 + node.height);
      lines[node.i] = `${fence} ${node.rest}`;
      lines[i] = fence;
      if (stack.length) stack[stack.length - 1].height = Math.max(stack[stack.length - 1].height, node.height + 1);
    }
  });
  for (const n of stack) problems.push(`${file}: "::: ${n.rest}" বাক্স বন্ধ করা হয়নি (লাইন ${n.i + 1})`);
  return lines.join('\n');
}

function renderMarkdown(src, file) {
  const stash = [];
  const put = (html) => `XSTASHX${stash.push(html) - 1}XENDX`;

  // ১) SVG চিত্র
  src = src.replace(/<svg[\s\S]*?<\/svg>/g, (svg) => {
    const cap = /data-caption="([^"]*)"/.exec(svg);
    const clean = svg.replace(/\s*data-caption="[^"]*"/, '').replace(/\n\s*\n/g, '\n');
    return put(`<figure class="fig">${clean}${cap ? `<figcaption>${esc(cap[1])}</figcaption>` : ''}</figure>`);
  });
  if (/<svg|<\/svg>/.test(src)) problems.push(`${file}: অসম্পূর্ণ <svg> ট্যাগ`);

  // ২) গণিত: $$...$$ তারপর $...$
  src = src.replace(/\$\$([\s\S]+?)\$\$/g, (_, tex) => put(renderMath(tex.trim(), true, file)));
  src = src.replace(/(?<!\\)\$((?:\\.|[^$\\\n])+?)\$/g, (_, tex) => put(renderMath(tex.trim(), false, file)).replace('XSTASHX', 'XSTASHXI'));
  if (/(?<!\\)\$/.test(src)) {
    const line = src.split('\n').findIndex((l) => /(?<!\\)\$/.test(l));
    problems.push(`${file}: জোড়াহীন $ চিহ্ন (লাইন ${line + 1} এর কাছে)`);
  }
  src = src.replace(/\\\$/g, '$');

  let html = md.render(fixFences(src, file));
  // ইনলাইন গণিতের গায়ে লেগে থাকা যতিচিহ্ন/বিভক্তি (। , ? টি -এর …) যেন একা পরের লাইনে না যায়
  html = html.replace(/([(\[“‘]?)(XSTASHXI\d+XENDX)([^\s<X(]{1,8})?(?=[\s<]|$)/gm, (m, pre, ph, post) => (pre || post ? `<span class="nb">${pre}${ph}${post || ''}</span>` : m));
  html = html.replace(/XSTASHXI?(\d+)XENDX/g, (_, i) => stash[+i]);
  html = html.replace(/<p>\s*(<figure[\s\S]*?<\/figure>)\s*<\/p>/g, '$1');
  if (/:::/.test(html)) problems.push(`${file}: বন্ধ না-হওয়া বা ভুল ::: বাক্স আছে`);
  return html;
}

/* ---------- বই জোড়া লাগানো ---------- */
let markSeq = 0;
const toc = []; // {level, text, id}

function mark(level, text) {
  const id = 'm' + String(++markSeq).padStart(4, '0');
  toc.push({ level, text, id });
  return `<span class="pgmark" id="${id}">QZ${id}ZQ</span>`;
}

function buildChapter(ch) {
  const dir = path.join(CONTENT, ch.dir);
  const files = fs.existsSync(dir) ? fs.readdirSync(dir).filter((f) => f.endsWith('.md') && (!match || match.test(f))).sort() : [];
  const chMark = mark(1, `${ORD[ch.n]} অধ্যায়: ${ch.title}`); // অনুচ্ছেদগুলোর আগে, যাতে সূচিপত্রে অধ্যায়ের নাম ওপরে থাকে
  let body = '';
  for (const f of files) {
    let html = renderMarkdown(fs.readFileSync(path.join(dir, f), 'utf8'), `${ch.dir}/${f}`);
    // h2 -> সূচিপত্রে ওঠে
    html = html.replace(/<h2>([\s\S]*?)<\/h2>/g, (_, t) => {
      const plain = t.replace(/<span class="katex">[\s\S]*?<\/span><\/span><\/span>/g, '').replace(/<[^>]+>/g, '');
      return `<h2>${mark(2, plain)}${t}</h2>`;
    });
    const cls = /-ex-/.test(f) ? 'part part-ex' : /summary/.test(f) ? 'part part-sum' : 'part';
    body += `<section class="${cls}" data-file="${f}">\n${html}\n</section>\n`;
  }
  if (!files.length) problems.push(`${ch.dir}: কোনো .md ফাইল নেই`);
  const opener = `
<header class="ch-open">
  ${chMark}
  <div class="ch-big">${bn(ch.n)}</div>
  <div class="ch-num">${ORD[ch.n]} অধ্যায়</div>
  <h1>${ch.title}</h1>
  <div class="ch-meta">পাঠ্যবইয়ের পৃষ্ঠা ${ch.tb}</div>
</header>`;
  return `<article class="chapter ${ch.dir}">${opener}\n${body}</article>\n`;
}

/* প্রচ্ছদের নকশা: হালকা জ্যামিতিক চিত্র */
let COVER_ART = `
<svg class="cover-art" viewBox="0 0 400 400" aria-hidden="true">
  <g fill="none" stroke="#ffffff" stroke-opacity="0.34" stroke-width="1.6">
    <circle cx="255" cy="150" r="105"/>
    <line x1="255" y1="150" x2="345.9" y2="97.5"/>
    <line x1="150" y1="150" x2="360" y2="150" stroke-dasharray="5 5"/>
    <polygon points="70,330 250,330 250,210"/>
    <rect x="236" y="316" width="14" height="14"/>
    <rect x="290" y="270" width="76" height="76" transform="rotate(12 328 308)"/>
  </g>
  <g fill="#fbbf24"><circle cx="255" cy="150" r="4"/><circle cx="345.9" cy="97.5" r="4"/><circle cx="70" cy="330" r="3.5"/><circle cx="250" cy="210" r="3.5"/></g>
  <g fill="#ffffff" fill-opacity="0.6" font-family="KaTeX_Math, 'Times New Roman', serif" font-style="italic" font-size="19">
    <text x="296" y="116">r</text>
    <text x="148" y="352">a</text>
    <text x="258" y="276">b</text>
    <text x="140" y="262">c</text>
    <text x="6" y="26" font-size="21">(a + b)² = a² + 2ab + b²</text>
    <text x="30" y="392" font-size="20">a² + b² = c²</text>
    <text x="212" y="196" font-size="20">A = πr²</text>
  </g>
</svg>`;

function frontCover() {
  if (BOOK_EXTRA.coverArt) COVER_ART = BOOK_EXTRA.coverArt;
  return `
<section class="cover cover-front">
  ${COVER_ART}
  <div class="cover-band">${BOOK.klass}</div>
  <div class="cover-main">
    <div class="cover-title">${BOOK.title}</div>
    <div class="cover-sub">${BOOK.subtitle}</div>
    <div class="cover-rule"></div>
    <div class="cover-tag">${BOOK.tagline.split(' · ').map((t) => `<div>${t}</div>`).join('')}</div>
  </div>
  ${BOOK.author ? `<div class="cover-author">${esc(BOOK.author)}</div>` : ''}
  <div class="cover-foot">${BOOK.basis}${BOOK.publisher ? `<div class="cover-pub">${esc(BOOK.publisher)}</div>` : ''}</div>
</section>`;
}

const DEFAULT_FEATURES = [["সহজ ব্যাখ্যা", "প্রতিটি ধারণা চেনা উদাহরণ দিয়ে, নিজে পড়ে বোঝার মতো করে"], ["সূত্র ও নিয়ম", "আলাদা রঙের বাক্সে, কোথা থেকে এলো তা-সহ"], ["পাঠ্যবইয়ের সব উদাহরণ ও কাজ", "প্রতিটি ধাপের কারণসহ"], ["সব অনুশীলনীর পূর্ণ সমাধান", "বহুনির্বাচনি, সংক্ষিপ্ত-উত্তর ও সৃজনশীল প্রশ্নসহ"], ["এক নজরে", "অধ্যায় শেষে সব সূত্র এক জায়গায় ও বাড়তি অনুশীলন"]];

function backCover() {
  const chs = CHAPTERS.map((c) => `<li><span>${bn(c.n)}</span>${c.title}</li>`).join('');
  return `
<section class="cover cover-back">
  <div class="back-h">এই বইয়ে যা আছে</div>
  <ul class="back-feat">
    ${(BOOK.features || DEFAULT_FEATURES).map((f) => `<li><b>${f[0]}:</b> ${f[1]}</li>`).join('\n    ')}
  </ul>
  <div class="back-h2">অধ্যায়সমূহ</div>
  <ol class="back-ch">${chs}</ol>
  <div class="cover-foot">${BOOK.basis}${BOOK.price ? `<div class="cover-price">মূল্য: ${esc(BOOK.price)}</div>` : ''}</div>
</section>`;
}

function titlePages() {
  return `
<section class="titlepage">
  <div class="tp-class">${BOOK.klass}</div>
  <div class="tp-title">${BOOK.title}</div>
  <div class="tp-sub">${BOOK.subtitle}</div>
  <div class="tp-rule"></div>
  <div class="tp-tag">${BOOK.tagline.split(' · ').map((t) => `<div>${t}</div>`).join('')}</div>
  ${BOOK.author ? `<div class="tp-author">${esc(BOOK.author)}</div>` : ''}
  ${BOOK.publisher ? `<div class="tp-pub">${esc(BOOK.publisher)}</div>` : ''}
</section>
<section class="imprint">
  <div class="imp-body">
    <p class="imp-title">${BOOK.klass}র ${BOOK.title}: ${BOOK.subtitle}</p>
    ${BOOK.author ? `<p>রচনা: ${esc(BOOK.author)}</p>` : ''}
    ${BOOK.publisher ? `<p>প্রকাশক: ${esc(BOOK.publisher)}</p>` : ''}
    <p>${BOOK.published}</p>
    ${BOOK.price ? `<p>মূল্য: ${esc(BOOK.price)}</p>` : ''}
    <p>জাতীয় শিক্ষাক্রম ও পাঠ্যপুস্তক বোর্ড (এনসিটিবি) প্রকাশিত ২০২৬ শিক্ষাবর্ষের ${BOOK.source || 'অষ্টম শ্রেণির "গণিত"'} পাঠ্যবইয়ের অধ্যায়, অনুচ্ছেদ ও অনুশীলনীর ক্রম অনুসরণে রচিত।</p>
    <p>এটি একটি স্বতন্ত্র সহায়ক বই। জাতীয় শিক্ষাক্রম ও পাঠ্যপুস্তক বোর্ড এই বইয়ের প্রকাশক বা অনুমোদনকারী নয়। পাঠ্যবইয়ের প্রশ্ন ও উদাহরণের স্বত্ব সংশ্লিষ্ট কর্তৃপক্ষের; ব্যাখ্যা ও সমাধান এই বইয়ের নিজস্ব।</p>
  </div>
</section>`;
}

function tocPages(pageOf) {
  const rows = toc
    .map((t) => {
      const pg = pageOf && pageOf[t.id] ? bn(pageOf[t.id]) : '';
      return `<a class="toc-row lv${t.level}" href="#${t.id}"><span class="toc-text">${esc(t.text)}</span><span class="toc-dots"></span><span class="toc-pg">${pg}</span></a>`;
    })
    .join('\n');
  return `<section class="toc"><h1 class="toc-h">সূচিপত্র</h1>${rows}</section>`;
}

function prefacePage() {
  const p = path.join(CONTENT, 'preface.md');
  return fs.existsSync(p) ? `<section class="preface">${renderMarkdown(fs.readFileSync(p, 'utf8'), 'preface.md')}</section>` : '';
}

/* ---------- পৃষ্ঠার নিয়ম (সংস্করণভেদে) ---------- */
function pageCss(edition) {
  const box = `font-family: "Hind Siliguri", sans-serif; color: #64748b;`;
  const head = `${box} font-size: 8.5pt; vertical-align: bottom; padding-bottom: 2.2mm; border-bottom: 0.6pt solid #cbd5e1; margin-bottom: 4.5mm;`;
  const foot = `${box} font-size: 9.5pt; font-weight: 600; color: #334155; vertical-align: top; padding-top: 3mm;`;
  const rule = `content: ""; ${head}`;
  if (edition === 'cover') return `@page { size: 182mm 256mm; margin: 0; }\n:root { --cover-w: 182mm; --cover-h: 256mm; --bleed: 3mm; }`;
  let css = `:root { --cover-w: 176mm; --cover-h: 250mm; --bleed: 0mm; }
@page cover { margin: 0; }
@page front { margin-top: 18mm; }
`;
  if (edition === 'print') {
    css += `@page { size: 176mm 250mm; margin: 21mm 14mm 19mm 21mm; }
@page :left { margin-left: 14mm; margin-right: 21mm; @bottom-left { content: counter(page, bengali); ${foot} } }
@page :right { margin-left: 21mm; margin-right: 14mm; @bottom-right { content: counter(page, bengali); ${foot} } }
@page blank { @bottom-left { content: none; } @bottom-right { content: none; } }
`;
    for (const ch of CHAPTERS)
      css += `@page ${ch.dir}:left { @top-left { content: "${BOOK.klass}র ${BOOK.title}  ·  ${ORD[ch.n]} অধ্যায়"; ${head} } @top-center { ${rule} } @top-right { ${rule} } }
@page ${ch.dir}:right { @top-right { content: "${ch.title}"; ${head} } @top-center { ${rule} } @top-left { ${rule} } }
.chapter.${ch.dir} { page: ${ch.dir}; }
`;
  } else {
    css += `@page { size: 176mm 250mm; margin: 21mm 16mm 19mm 16mm; @bottom-center { content: counter(page, bengali); ${foot} } }
@page cover { @bottom-center { content: none; } }
@page blank { @bottom-center { content: none; } }
`;
    for (const ch of CHAPTERS)
      css += `@page ${ch.dir} { @top-left { content: "${ORD[ch.n]} অধ্যায়"; ${head} } @top-center { ${rule} } @top-right { content: "${ch.title}"; ${head} } }
.chapter.${ch.dir} { page: ${ch.dir}; }
`;
  }
  return css;
}

function fontLinks() {
  const fonts = [
    ['noto-serif-bengali', [400, 500, 600, 700]],
    ['hind-siliguri', [400, 500, 600, 700]],
  ];
  const links = [];
  for (const [name, weights] of fonts) for (const w of weights) links.push(`<link rel="stylesheet" href="../node_modules/@fontsource/${name}/${w}.css">`);
  links.push('<link rel="stylesheet" href="../node_modules/katex/dist/katex.min.css">');
  return links.join('\n');
}

function assemble(chapters, { edition, pageOf = null, preview = false, pad = 0 }) {
  markSeq = 0;
  toc.length = 0;
  let body;
  if (edition === 'cover') body = frontCover() + backCover();
  else {
    const main = chapters.map(buildChapter).join('\n');
    if (preview) body = main;
    else {
      const notes = Array.from({ length: pad }, () => `<section class="notes"><div class="notes-h">নোট</div>${'<div class="notes-line"></div>'.repeat(24)}</section>`).join('');
      body = (edition === 'screen' ? frontCover() : '') + titlePages() + prefacePage() + tocPages(pageOf) + main + notes;
    }
  }
  const css = fs.readFileSync(path.join(ROOT, process.env.BOOK_CSS || 'book.css'), 'utf8');
  return `<!DOCTYPE html>
<html lang="bn"><head><meta charset="utf-8">
<title>${BOOK.klass}র ${BOOK.title} — ${BOOK.subtitle}</title>
${fontLinks()}
<style>${pageCss(edition)}\n${css}\n${BOOK_EXTRA.css || ''}</style>
</head><body class="ed-${edition}">
${body}
</body></html>`;
}

let browser;
async function toPdf(htmlPath, pdfPath) {
  const { chromium } = require('playwright');
  browser = browser || (await chromium.launch());
  const page = await browser.newPage();
  await page.goto('file://' + htmlPath, { waitUntil: 'load', timeout: 0 });
  await page.evaluate(() => document.fonts.ready);
  await page.pdf({ path: pdfPath, preferCSSPageSize: true, printBackground: true, outline: true, tagged: true, timeout: 0 });
  await page.close();
}

const pageCount = (pdfPath) => +/Pages:\s+(\d+)/.exec(execFileSync('pdfinfo', [pdfPath]).toString())[1];

function pagesOfMarks(pdfPath) {
  const txt = execFileSync('pdftotext', ['-raw', pdfPath, '-'], { maxBuffer: 1 << 28 }).toString();
  const pageOf = {};
  txt.split('\f').forEach((pg, i) => {
    for (const m of pg.matchAll(/QZ(m\d{4})ZQ/g)) if (!pageOf[m[1]]) pageOf[m[1]] = i + 1;
  });
  return pageOf;
}

async function buildEdition(edition) {
  const chapters = only ? CHAPTERS.filter((c) => c.dir === only) : CHAPTERS.filter((c) => fs.existsSync(path.join(CONTENT, c.dir)));
  if (!chapters.length) throw new Error('কোনো অধ্যায় পাওয়া যায়নি: ' + only);
  const preview = !!only;
  const name = preview ? `preview-${only}${tag ? '-' + tag : ''}` : OUT[edition];
  const htmlPath = path.join(DIST, `${name}.html`);
  const pdfPath = path.join(DIST, `${name}.pdf`);

  problems = [];
  fs.writeFileSync(htmlPath, assemble(chapters, { edition, preview }));
  const report = () => {
    if (problems.length) console.log('⚠ সমস্যা (' + new Set(problems).size + '):\n' + [...new Set(problems)].join('\n'));
    else console.log('✓ মার্কআপ/গণিতে কোনো ভুল পাওয়া যায়নি');
  };
  if (checkOnly) return report();
  if (DOCX) return console.log('HTML: ' + htmlPath);

  await toPdf(htmlPath, pdfPath);
  if (!preview && edition !== 'cover') {
    // দ্বিতীয় পাস: সূচিপত্রে পৃষ্ঠা নম্বর বসানো; ছাপার সংস্করণে মোট পৃষ্ঠা ৮-এর গুণিতক করা
    const pageOf = pagesOfMarks(pdfPath);
    const first = [...problems];
    const missing = toc.filter((t) => !pageOf[t.id]).length;
    const n = pageCount(pdfPath);
    const pad = edition === 'print' ? (8 - (n % 8)) % 8 : 0;
    fs.writeFileSync(htmlPath, assemble(chapters, { edition, pageOf, pad }));
    await toPdf(htmlPath, pdfPath);
    problems = first;
    if (missing) problems.push(`সূচিপত্র: ${missing}টি শিরোনামের পৃষ্ঠা নম্বর পাওয়া যায়নি`);
    const again = pagesOfMarks(pdfPath);
    if (toc.some((t) => again[t.id] !== pageOf[t.id])) problems.push('সূচিপত্র: দ্বিতীয় পাসে পৃষ্ঠা নম্বর সরে গেছে');
  }
  console.log(`${path.relative(ROOT, pdfPath)}  —  ${bn(pageCount(pdfPath))} পৃষ্ঠা`);
  if (wantPng) {
    const out = path.join(DIST, name);
    fs.rmSync(out, { recursive: true, force: true });
    fs.mkdirSync(out, { recursive: true });
    execFileSync('pdftoppm', ['-r', '80', '-png', pdfPath, path.join(out, 'p')]);
    console.log(`PNG: ${path.relative(ROOT, out)}/  (${fs.readdirSync(out).length}টি)`);
  }
  report();
}

(async () => {
  fs.mkdirSync(DIST, { recursive: true });
  for (const ed of only ? ['screen'] : editions) await buildEdition(ed);
  if (browser) await browser.close();
})().catch((e) => {
  console.error(e);
  process.exit(1);
});
