// Renders each figure of the web edition to fig/<lang>-<name>.png for the PDF build.
// Usage: node shots.js [review-dir]
const { chromium } = require('playwright');
const path = require('path');
const fs = require('fs');
(async () => {
  const review = process.argv[2];
  const browser = await chromium.launch();
  const url = 'file://' + path.join(__dirname, 'web', 'index.html');
  const errors = [];
  // start from an empty set, so an image left by an earlier run is never taken for a figure state
  const figDir = path.join(__dirname, 'fig');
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
      if (name === 'wird') continue; // the tap counter is for the web edition only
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
          if (s.state) el.dataset.state = s.state;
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
        await fig.screenshot({ path: path.join(__dirname, 'fig', file) });
      }
    }
    await page.close();
  }
  if (review) {
    const shots = [['desk-bn', 1200, 'light', 'bn-0'], ['desk-en-dark', 1200, 'dark', 'en-5'], ['phone-bn', 390, 'light', 'bn-5']];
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
