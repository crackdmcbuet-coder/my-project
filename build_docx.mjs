// Builds an editable Word (.docx) edition of one book: every original page as a picture,
// followed by its companion content (উচ্চারণ ও অর্থ, or সমাধান ও সহজ ব্যাখ্যা) as real, editable text.
// Usage (see make_docx.sh):
//   DATA_DIR=data_m1 MODE=math BOOK_TITLE="…" node build_docx.mjs source/math1.pdf out.docx
import fs from 'node:fs';
import os from 'node:os';
import path from 'node:path';
import { execFileSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';
import { createRequire } from 'node:module';

const require = createRequire(import.meta.url);
const {
  Document, Packer, Paragraph, TextRun, ImageRun, Table, TableRow, TableCell, WidthType, AlignmentType,
  BorderStyle, ShadingType, HeadingLevel, VerticalAlign, TableLayoutType, LineRuleType,
} = require('docx');

const ROOT = path.dirname(fileURLToPath(import.meta.url));
const DATA = path.join(ROOT, process.env.DATA_DIR || 'data');
const MATH = process.env.MODE === 'math';
const TITLE = process.env.BOOK_TITLE || 'বই';
const DPI = Number(process.env.IMG_DPI || 110);
const [SRC, OUTFILE] = process.argv.slice(2);
if (!SRC || !OUTFILE) { console.error('usage: node build_docx.mjs <original.pdf> <out.docx>'); process.exit(2); }

// ---------- parse (same file format as build.mjs; ">>>" part marks are ignored: Word flows the text itself) ----------
function parse() {
  const pages = new Map();
  let cur = null;
  for (const f of fs.readdirSync(DATA).filter((x) => x.endsWith('.txt')).sort()) {
    fs.readFileSync(path.join(DATA, f), 'utf8').split('\n').forEach((raw, i) => {
      const line = raw.trim();
      if (!line || line.startsWith('//') || line === '>>>') return;
      if (line.startsWith('===')) {
        const [pdf, label] = line.slice(3).split('|').map((s) => s.trim());
        cur = { pdf: Number(pdf), label: label || '', blocks: [] };
        pages.set(cur.pdf, cur);
        return;
      }
      const m = line.match(/^([HSIWPNCTQE]):\s*(.*)$/);
      if (!m || !cur) throw new Error(`${f}:${i + 1}: cannot read line: ${line}`);
      cur.blocks.push({ type: m[1], f: m[2].split(/ \|(?: |$)/).map((s) => s.trim()) });
    });
  }
  return pages;
}

// ---------- page geometry (A4, so the file prints on ordinary paper) ----------
const PAGE_W = 11906, PAGE_H = 16838, MARGIN = 794;            // DXA; margin = 1.4 cm
const CONTENT_W = PAGE_W - 2 * MARGIN;                           // 10318 DXA
const EN = '1D2540', PR = 'C2185B', BN = '0A7A3C', EX = '7A3A8F', BLUE = '0B79B8', GREEN = '0A8F4D';
const FONT = { ascii: 'Calibri', hAnsi: 'Calibri', cs: 'Nirmala UI', eastAsia: 'Calibri' };
const bnDigits = (n) => String(n).replace(/\d/g, (d) => '০১২৩৪৫৬৭৮৯'[d]);

// SCALES: optional JSON file {"<pdf page>": 0.88, ...} written by tools/fit_docx.py; it shrinks the text of a
// section slightly when that saves a nearly empty last page. K is the scale of the section being rendered.
const SCALES = process.env.SCALES && fs.existsSync(process.env.SCALES) ? JSON.parse(fs.readFileSync(process.env.SCALES, 'utf8')) : {};
let K = 1;
const run = (text, o = {}) => {
  const r = { text, font: FONT, size: 24, color: EN, ...o };
  return new TextRun({ ...r, size: Math.max(19, Math.round(r.size * K)) }); // never under 9.5pt
};
// "↵" in maths text = line break
const runs = (text, o = {}) => text.split(/\s*↵\s*/).map((t, k) => run(t, { ...o, ...(k ? { break: 1 } : {}) }));
// line pitch: at least 1.42 x the text size (Word enlarges it when the font needs more)
const LS = (size = 24) => ({ line: Math.round(size * 10 * 1.42 * K), lineRule: LineRuleType.AT_LEAST });
// number/letter labels: one font for digits, letters and brackets, so the coloured background is one clean block
const BADGE = { ascii: 'Nirmala UI', hAnsi: 'Nirmala UI', cs: 'Nirmala UI', eastAsia: 'Nirmala UI' };
const NB = '\u00A0';
const para = (children, o = {}) => new Paragraph({ children, spacing: { before: 0, after: 60, ...LS() }, ...o });
const NONE = { style: BorderStyle.NONE, size: 0, color: 'FFFFFF' };
const LINE = { style: BorderStyle.SINGLE, size: 4, color: 'D8DBE6' };
const box = (fill, color) => ({
  shading: { type: ShadingType.CLEAR, color: 'auto', fill },
  border: { left: { style: BorderStyle.SINGLE, size: 18, color, space: 6 }, right: { style: BorderStyle.SINGLE, size: 6, color: fill, space: 6 } },
  indent: { left: 120, right: 140 },
});

function cell(children, width, o = {}) {
  return new TableCell({
    children, width: { size: width, type: WidthType.DXA }, verticalAlign: VerticalAlign.TOP,
    margins: { top: 50, bottom: 50, left: 90, right: 90 },
    borders: { top: LINE, bottom: LINE, left: LINE, right: LINE }, ...o,
  });
}
function table(rows, widths) {
  return new Table({
    rows, columnWidths: widths, layout: TableLayoutType.FIXED,
    width: { size: widths.reduce((a, b) => a + b, 0), type: WidthType.DXA },
  });
}
const gap = () => Object.assign(new Paragraph({ children: [], spacing: { before: 0, after: 0, line: 120 } }), { isGap: true });

// English cell: a trailing Bengali "(speaker)" tag is shown small and grey
function enRuns(s, o = {}) {
  const m = s.match(/^(.*?)\s*\(([\u0980-\u09FF\s\d/,-]+)\)$/);
  if (m && m[1]) return [run(m[1], { bold: true, ...o }), run(`  (${m[2]})`, { size: 19, color: '5B6079' })];
  return [run(s, { bold: true, ...o })];
}
const triple = (en, pr, bn, o = {}) => [
  para([run(en, { bold: true, ...o })], { spacing: { before: 0, after: 0, ...LS() } }),
  para([run(`উচ্চারণ:${NB}`, { bold: true, color: PR, size: 20 }), run(pr, { color: PR })], { spacing: { before: 0, after: 0, ...LS() } }),
  para([run(`অর্থ:${NB}`, { bold: true, color: BN, size: 20 }), run(bn, { color: BN })], { spacing: { before: 0, after: 80, ...LS() } }),
];
const boxed = (ps, fill, color, keepLast = false) => ps.map((p, k) => new Paragraph({
  children: p.children, ...box(fill, color),
  spacing: { before: k ? 0 : 60, after: k === ps.length - 1 ? 120 : 0, ...LS() }, keepNext: k < ps.length - 1 || keepLast,
}));

const keepRow = (r, n) => r < n - 1 && (n <= 7 || r === 0 || r >= n - 3);

function gridTable(items, cols, render) {
  const n = Math.ceil(items.length / cols);
  const w = Math.floor(CONTENT_W / cols);
  const rows = [];
  for (let i = 0; i < items.length; i += cols) {
    const cells = [];
    for (let k = 0; k < cols; k++) {
      const it = items[i + k];
      const kn = keepRow(i / cols, n);
      cells.push(it ? cell(render(it, kn), w) : cell([para([], { keepNext: kn })], w, { borders: { top: NONE, bottom: NONE, left: NONE, right: NONE } }));
    }
    rows.push(new TableRow({ children: cells, cantSplit: true }));
  }
  return table(rows, Array(cols).fill(w));
}

function renderBlocks(blocks) {
  const out = [];
  let i = 0;
  const center = { alignment: AlignmentType.CENTER, spacing: { before: 0, after: 0, ...LS() } };
  while (i < blocks.length) {
    const b = blocks[i];
    const lead = ['Q', 'I', 'W'].includes(blocks[i + 1]?.type); // a box right before a table stays on the table's page
    if (b.type === 'H') {
      const [en, pr, bn] = b.f;
      out.push(...boxed([
        { children: [run(en, { bold: true, size: 28, color: GREEN })] },
        { children: [run(`উচ্চারণ:${NB}`, { bold: true, color: PR, size: 20 }), run(pr, { color: PR })] },
        { children: [run(`অর্থ:${NB}`, { bold: true, color: BN, size: 20 }), run(bn, { color: BN })] },
      ], 'EAF7EE', GREEN, lead));
      i++;
    } else if (b.type === 'S') {
      const [letter, en, pr, bn] = b.f;
      out.push(para([run(` ${letter} `, { bold: true, color: 'FFFFFF', shading: { type: ShadingType.CLEAR, color: 'auto', fill: 'E3262E' } }),
        run('  '), run(en, { bold: true })], { spacing: { before: 160, after: 0, ...LS() }, keepNext: true }));
      out.push(para([run(`উচ্চারণ:${NB}`, { bold: true, color: PR, size: 20 }), run(pr, { color: PR })], { indent: { left: 420 }, spacing: { before: 0, after: 0, ...LS() }, keepNext: true }));
      out.push(para([run(`অর্থ:${NB}`, { bold: true, color: BN, size: 20 }), run(bn, { color: BN })], { indent: { left: 420 }, spacing: { before: 0, after: 80, ...LS() }, keepNext: i + 1 < blocks.length }));
      i++;
    } else if (b.type === 'I') {
      const w = [Math.floor(CONTENT_W / 3), Math.floor(CONTENT_W / 3), CONTENT_W - 2 * Math.floor(CONTENT_W / 3)];
      const items = [];
      while (i < blocks.length && blocks[i].type === 'I') { items.push(blocks[i].f); i++; }
      const rows = items.map(([en, pr, bn], r) => {
        const fill = r % 2 ? { shading: { type: ShadingType.CLEAR, color: 'auto', fill: 'F7F8FC' } } : {};
        const o = { spacing: { before: 0, after: 0, ...LS() }, keepNext: keepRow(r, items.length) };
        return new TableRow({ cantSplit: true, children: [
          cell([para(enRuns(en), o)], w[0], fill),
          cell([para([run(pr, { color: PR })], o)], w[1], fill),
          cell([para([run(bn, { color: BN })], o)], w[2], fill),
        ] });
      });
      out.push(table(rows, w), gap());
    } else if (b.type === 'W') {
      const items = [];
      while (i < blocks.length && blocks[i].type === 'W') { items.push(blocks[i].f); i++; }
      const tight = items.every(([, , bn]) => !bn);
      out.push(gridTable(items, tight ? 6 : 4, ([en, pr, bn], kn) => [
        para([run(en, { bold: true, size: 26 })], { ...center, keepNext: kn }),
        para([run(pr, { color: PR })], { ...center, keepNext: kn }),
        ...(bn ? [para([run(bn, { color: BN })], { ...center, keepNext: kn })] : []),
      ]), gap());
    } else if (b.type === 'P') {
      out.push(...boxed(triple(...b.f).map((p, k) => ({ children: k === 0 ? [run(b.f[0], { bold: true })]
        : k === 1 ? [run(`উচ্চারণ:${NB}`, { bold: true, color: PR, size: 20 }), run(b.f[1], { color: PR })]
          : [run(`অর্থ:${NB}`, { bold: true, color: BN, size: 20 }), run(b.f[2], { color: BN })] })), 'FFFFFF', 'D8DBE6'));
      i++;
    } else if (b.type === 'T') {
      out.push(...boxed([{ children: runs(b.f[0], { bold: true, size: 30, color: GREEN }) }], 'EAF7EE', GREEN, lead));
      i++;
    } else if (b.type === 'Q') {
      const items = [];
      let short = true;
      while (i < blocks.length && blocks[i].type === 'Q') {
        const f = blocks[i].f;
        if ((f[1] + f[2] + f[3]).length > 62 || /↵/.test(f.join(''))) short = false;
        items.push(f);
        i++;
      }
      out.push(gridTable(items, short ? 2 : 1, ([label, q, a, x], kn) => [
        para([
          ...(label ? [run(`${NB}${label}${NB}`, { bold: true, color: 'FFFFFF', size: 19, font: BADGE, shading: { type: ShadingType.CLEAR, color: 'auto', fill: BLUE } }), run('  ')] : []),
          ...(q ? runs(q, { bold: true }) : []),
          ...(a ? [run(q ? `    উত্তর:${NB}` : `উত্তর:${NB}`, { bold: true, color: BN, size: 20 }), ...runs(a.length <= 18 ? a.replace(/ /g, NB) : a, { bold: true, color: BN })] : []),
        ], { spacing: { before: 0, after: 0, ...LS() }, keepNext: kn }),
        ...(x ? [para(runs(x, { color: EX, size: 22 }), { spacing: { before: 0, after: 0, ...LS() }, keepNext: kn })] : []),
      ]), gap());
    } else if (b.type === 'E') {
      out.push(...boxed([{ children: runs(b.f[0], { color: '1D3A5C' }) }], 'EEF6FF', BLUE, lead));
      i++;
    } else if (b.type === 'N') {
      out.push(...boxed([{ children: runs(b.f[0], { color: '6A4A00', size: 22 }) }], 'FFF4CF', 'F2B100', lead));
      i++;
    } else if (b.type === 'C') {
      out.push(para(runs(b.f[0], { bold: true, color: BLUE, size: 22 }), { spacing: { before: 140, after: 40, ...LS() }, keepNext: true }));
      i++;
    }
  }
  while (out.length && out[out.length - 1].isGap) out.pop(); // a spacer at the very end can spill onto an empty page
  return out;
}

// ---------- original pages as pictures ----------
const tmp = fs.mkdtempSync(path.join(os.tmpdir(), 'bookdocx-'));
execFileSync('pdftoppm', ['-r', String(DPI), '-jpeg', '-jpegopt', 'quality=74', SRC, path.join(tmp, 'p')]);
const imgs = fs.readdirSync(tmp).filter((f) => f.endsWith('.jpg')).sort((a, b) => parseInt(a.match(/(\d+)\.jpg$/)[1], 10) - parseInt(b.match(/(\d+)\.jpg$/)[1], 10));
const jpegSize = (buf) => { // read width/height from the JPEG's SOF marker
  let o = 2;
  while (o < buf.length) {
    const marker = buf[o + 1], len = buf.readUInt16BE(o + 2);
    if (marker >= 0xc0 && marker <= 0xc3) return [buf.readUInt16BE(o + 7), buf.readUInt16BE(o + 5)];
    o += 2 + len;
  }
  throw new Error('not a JPEG');
};

const pages = parse();
const tag = MATH ? 'সমাধান ও সহজ ব্যাখ্যা' : 'উচ্চারণ ও অর্থ';
const children = [];
const maxWpx = (CONTENT_W / 1440) * 96, maxHpx = ((PAGE_H - 2 * MARGIN) / 1440) * 96 - 8;
imgs.forEach((f, k) => {
  const pdf = k + 1;
  const data = fs.readFileSync(path.join(tmp, f));
  const [w, h] = jpegSize(data);
  const s = Math.min(maxWpx / w, maxHpx / h);
  children.push(new Paragraph({
    alignment: AlignmentType.CENTER, pageBreakBefore: k > 0, spacing: { before: 0, after: 0 },
    children: [new ImageRun({ type: 'jpg', data, transformation: { width: Math.round(w * s), height: Math.round(h * s) },
      altText: { title: `মূল পৃষ্ঠা ${bnDigits(pdf)}`, description: `মূল বইয়ের পৃষ্ঠা (PDF পৃষ্ঠা ${pdf})`, name: `page${pdf}` } })],
  }));
  const p = pages.get(pdf);
  if (!p) return;
  const label = !p.label ? `মূল পৃষ্ঠা ${bnDigits(pdf)}` : /^[\d০-৯]+$/.test(p.label) ? `বইয়ের পৃষ্ঠা ${MATH ? bnDigits(p.label) : p.label}` : p.label;
  children.push(new Paragraph({
    heading: HeadingLevel.HEADING_1, pageBreakBefore: true, keepNext: true,
    shading: { type: ShadingType.CLEAR, color: 'auto', fill: GREEN }, spacing: { before: 0, after: 200, ...LS(28) },
    border: { top: { style: BorderStyle.SINGLE, size: 24, color: GREEN, space: 1 }, bottom: { style: BorderStyle.SINGLE, size: 24, color: GREEN, space: 1 } },
    children: [run(` ${tag}`, { bold: true, size: 28, color: 'FFFFFF' }), run(`      —  ${label}`, { bold: true, size: 21, color: 'FFFFFF' })],
  }));
  K = SCALES[pdf] || 1;
  children.push(...renderBlocks(p.blocks));
  K = 1;
});

const doc = new Document({
  title: TITLE, description: `${TITLE} — মূল পৃষ্ঠার ছবি ও সম্পাদনাযোগ্য ${tag}`, creator: 'NCTB সহায়ক বই',
  styles: {
    default: {
      document: { run: { font: FONT, size: 24 } },
      heading1: { run: { font: FONT, size: 28, bold: true, color: 'FFFFFF' }, paragraph: { spacing: { before: 0, after: 160 }, keepNext: true } },
    },
  },
  sections: [{
    properties: { page: { size: { width: PAGE_W, height: PAGE_H }, margin: { top: MARGIN, bottom: MARGIN, left: MARGIN, right: MARGIN } } },
    children,
  }],
});
fs.mkdirSync(path.dirname(path.resolve(OUTFILE)), { recursive: true });
fs.writeFileSync(OUTFILE, await Packer.toBuffer(doc));
fs.rmSync(tmp, { recursive: true, force: true });
try { execFileSync('zip', ['-dq', OUTFILE, '*/'], { stdio: 'ignore' }); } catch { /* no folder entries */ }
console.log(`wrote ${OUTFILE}: ${imgs.length} original pages, ${pages.size} companion sections, ${(fs.statSync(OUTFILE).size / 1048576).toFixed(1)} MB`);
