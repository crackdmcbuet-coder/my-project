// Renders each figure of a book's web edition to BOOK/fig/<lang>-<name>[-N].png for the PDF build.
// Usage: node shots.js BOOK_FOLDER [review-dir]
// Run build_web.py for the book first. The figures that book.py lists in WEB_ONLY get no image.
const { chromium } = require('playwright');
const { execFileSync } = require('child_process');
const { pathToFileURL } = require('url');
const path = require('path');
const fs = require('fs');
(async () => {
  if (!process.argv[2]) {
    console.error('usage: node shots.js BOOK_FOLDER [review-dir]');
    process.exit(2);
  }
  const book = path.resolve(process.argv[2]);
  const review = process.argv[3] && path.resolve(process.argv[3]);
  const index = path.join(book, 'web', 'index.html');
  if (!fs.existsSync(index)) {
    console.error('no ' + index + '; run build_web.py for this book first');
    process.exit(2);
  }
  // the web-only figures are named in the book's book.py; build_web.py reads it for us
  const info = JSON.parse(execFileSync('python3', [path.join(__dirname, 'build_web.py'), '--info', book], { encoding: 'utf8' }));
  const webOnly = new Set(info.web_only);
  const browser = await chromium.launch();
  const url = pathToFileURL(index).href;
  const errors = [];
  let written = 0;
  // start from an empty set, so an image left by an earlier run is never taken for a figure state
  const figDir = path.join(book, 'fig');
  fs.mkdirSync(figDir, { recursive: true });
  for (const f of fs.readdirSync(figDir)) if (/^(bn|en)-.*\.png$/.test(f)) fs.unlinkSync(path.join(figDir, f));
  for (const lang of ['bn', 'en']) {
    const page = await browser.newPage({ viewport: { width: 700, height: 900 }, deviceScaleFactor: 2 });
    page.on('pageerror', e => errors.push(String(e)));
    await page.emulateMedia({ colorScheme: 'light', reducedMotion: 'reduce' });
    await page.goto(url + '#' + lang + '-0');
    await page.addStyleTag({ content: '.bar{display:none}' });
    await page.evaluate(() => document.fonts.ready.then(() => true));
    await page.waitForTimeout(400);
    for (const fig of await page.$$('.lang-' + lang + ' .fig')) {
      const name = (await fig.getAttribute('id')).replace(lang + '-fig-', '');
      if (webOnly.has(name)) continue; // for the web edition only
      // a figure with states gets one image per state, each labelled with the state's name
      const buttons = await fig.$$('.seg button');
      const count = Math.max(buttons.length, 1);
      for (let i = 0; i < count; i++) {
        let label = '';
        let state = null;
        if (buttons.length) {
          label = await buttons[i].textContent();
          state = await buttons[i].getAttribute('data-val');
        }
        await fig.evaluate((el, s) => {
          if (s.state) {
            // through the control, so that what the page's script does on a change (a counter's cards) is done too
            el.querySelectorAll('.seg button')[s.i].click();
            el.dataset.state = s.state;
          }
          el.classList.add('shot');
          el.classList.toggle('shot-nohead', s.i > 0);
          el.classList.toggle('shot-nocap', s.i < s.count - 1);
          let tag = el.querySelector('.shot-label');
          if (!tag && s.label) {
            tag = document.createElement('p');
            tag.className = 'shot-label';
            el.querySelector('header').after(tag);
          }
          if (tag) tag.textContent = s.label;
        }, { i, count, label, state });
        const file = lang + '-' + name + (i ? '-' + (i + 1) : '') + '.png';
        await fig.screenshot({ path: path.join(figDir, file) });
        written++;
      }
    }
    await page.close();
  }
  console.log('wrote', written, 'images to', figDir);
  if (review) {
    fs.mkdirSync(review, { recursive: true });
    // the second and third views open on a chapter further in (the sixth, or the last of a shorter book)
    const probe = await browser.newPage();
    await probe.goto(url);
    const last = await probe.evaluate(() => document.querySelectorAll('.lang-bn [data-ch]').length - 1);
    await probe.close();
    const ch = Math.max(Math.min(5, last), 0);
    const shots = [['desk-bn', 1200, 'light', 'bn-0'], ['desk-en-dark', 1200, 'dark', 'en-' + ch], ['phone-bn', 390, 'light', 'bn-' + ch]];
    for (const [name, width, scheme, hash] of shots) {
      const page = await browser.newPage({ viewport: { width, height: 900 }, deviceScaleFactor: 1 });
      page.on('pageerror', e => errors.push(String(e)));
      await page.emulateMedia({ colorScheme: scheme });
      await page.goto(url + '#' + hash);
      await page.waitForTimeout(1200);
      await page.screenshot({ path: path.join(review, name + '.png') });
      const wide = await page.evaluate(() => document.documentElement.scrollWidth - window.innerWidth);
      console.log(name, 'horizontal overflow px:', wide);
      await page.close();
    }
  }
  console.log('page errors:', errors.length ? errors : 'none');
  if (errors.length) process.exitCode = 1;
  await browser.close();
})();
