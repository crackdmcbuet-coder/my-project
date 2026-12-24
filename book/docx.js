#!/usr/bin/env node
/* Word (.docx) সংস্করণ:  node docx.js [--book <slug>]
 * build.js --docx দিয়ে গণিত TeX রেখে HTML বানায়, চিত্রগুলো PNG করে, তারপর pandoc দিয়ে docx (গণিত = Word সমীকরণ)। */
const fs = require('fs');
const path = require('path');
const { execFileSync } = require('child_process');
const { chromium } = require('playwright');

(async () => {
  const i = process.argv.indexOf('--book');
  const bookArgs = i > -1 ? ['--book', process.argv[i + 1]] : [];
  const out = execFileSync('node', [path.join(__dirname, 'build.js'), '--docx', ...bookArgs], { encoding: 'utf8' });
  const htmlPath = /HTML: (.*)/.exec(out)[1].trim();
  const work = htmlPath.replace(/\.html$/, '-docx');
  fs.mkdirSync(work, { recursive: true });

  const browser = await chromium.launch();
  const page = await browser.newPage({ deviceScaleFactor: 2.5, viewport: { width: 700, height: 900 } });
  await page.goto('file://' + htmlPath);
  await page.evaluate(() => document.fonts.ready);
  await page.addStyleTag({ content: '.cover,.toc{display:none!important} figure.fig svg{background:#fff}' });
  const figs = await page.$$('figure.fig > svg');
  for (let k = 0; k < figs.length; k++) {
    const box = await figs[k].boundingBox();
    await figs[k].screenshot({ path: path.join(work, `fig-${k}.png`) });
    await figs[k].evaluate(
      (el, a) => {
        const im = document.createElement('img');
        im.src = a.src;
        im.setAttribute('width', a.w);
        el.replaceWith(im);
      },
      { src: `fig-${k}.png`, w: Math.round(box.width) }
    );
  }
  const html = await page.evaluate(() => {
    document.querySelectorAll('.cover,.toc,.pgmark,style,link,script').forEach((e) => e.remove());
    document.querySelectorAll('.box-title,.q-no,.sol-title,.ch-num').forEach((e) => {
      const p = document.createElement('p');
      const b = document.createElement('strong');
      b.textContent = e.textContent.trim();
      p.appendChild(b);
      e.replaceWith(p);
    });
    document.querySelectorAll('.box,.q').forEach((e) => {
      const b = document.createElement('blockquote');
      b.innerHTML = e.innerHTML;
      e.replaceWith(b);
    });
    return '<!DOCTYPE html><html lang="bn"><head><meta charset="utf-8"><title>' + document.title + '</title></head><body>' + document.body.innerHTML + '</body></html>';
  });
  await browser.close();
  const clean = path.join(work, 'book.html');
  // Word-এর সমীকরণে যা চলে না: কাটা-চিহ্ন (\cancel) ও সারির বাড়তি ফাঁক (\\[4pt])
  fs.writeFileSync(clean, html.replace(/\\b?cancel(?=\{)/g, '').replace(/\\def\\arraystretch\{[^}]*\}/g, '').replace(/\\hline/g, '').replace(/\\\\\[[^\]<]{1,8}\]/g, '\\\\'));
  const docx = htmlPath.replace(/\.html$/, '.docx');
  execFileSync('pandoc', ['-f', 'html+tex_math_single_backslash', '-t', 'docx', '--resource-path', work, '--toc', '--toc-depth=2', '-o', docx, clean], { stdio: 'inherit' });
  console.log(`${docx}  (${figs.length}টি চিত্র, ${(fs.statSync(docx).size / 1e6).toFixed(1)} MB)`);
})().catch((e) => {
  console.error(e);
  process.exit(1);
});
