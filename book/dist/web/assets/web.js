// Web edition: hash router, chapter loader, figure step-animations, solution toggles.
// Chapters are plain script files (ch/chNN.js) that call BOOK.load(id, html), so the book also works from file://.
(function () {
  const meta = window.BOOK_META; // { title, chapters:[{id,bn,title,en,sections:[{id,title,ex}]}] }
  const view = document.getElementById('view');
  const home = document.getElementById('home');
  const drawer = document.getElementById('drawer');
  const scrim = document.getElementById('scrim');
  const bar = document.getElementById('progress');
  const practiceBtn = document.getElementById('practice');
  const cache = {};
  const waiting = {};
  const reduced = matchMedia('(prefers-reduced-motion: reduce)').matches;
  const STEP = 0.8; // seconds between figure steps

  window.BOOK = {
    load(id, html) { cache[id] = html; (waiting[id] || []).forEach((f) => f(html)); delete waiting[id]; },
  };
  function fetchChapter(id) {
    return new Promise((resolve, reject) => {
      if (cache[id]) return resolve(cache[id]);
      (waiting[id] = waiting[id] || []).push(resolve);
      if (waiting[id].length > 1) return;
      const s = document.createElement('script');
      s.src = 'ch/' + id + '.js';
      s.onerror = () => { delete waiting[id]; reject(new Error('load failed')); };
      document.head.appendChild(s);
    });
  }

  let practice = false;
  try { practice = localStorage.getItem('book-practice') === '1'; } catch (e) { /* storage may be unavailable */ }

  function setPractice(on) {
    practice = on;
    practiceBtn.setAttribute('aria-pressed', on ? 'true' : 'false');
    try { localStorage.setItem('book-practice', on ? '1' : '0'); } catch (e) { /* ignore */ }
    document.querySelectorAll('.box.q + .sol-toggle').forEach((b) => setSol(b, !on));
  }
  function setSol(btn, show) {
    const sol = btn.nextElementSibling;
    if (!sol || !sol.classList.contains('sol')) return;
    sol.classList.toggle('hidden-sol', !show);
    btn.textContent = show ? 'সমাধান লুকাও' : 'সমাধান দেখো';
    btn.setAttribute('aria-expanded', show ? 'true' : 'false');
  }

  function playFigure(svg) {
    svg.classList.remove('play');
    svg.querySelectorAll('[class]').forEach((el) => {
      const m = el.getAttribute('class').match(/(?:^|\s)s(\d+)(?:\s|$)/);
      if (!m) return;
      const draw = /(?:^|\s)draw(?:\s|$)/.test(el.getAttribute('class'));
      el.style.animation = 'none';
      void el.getBoundingClientRect();
      el.style.animation = (draw ? 'fig-draw .9s' : 'fig-in .5s') + ' ease ' + ((Number(m[1]) - 1) * STEP).toFixed(2) + 's both';
    });
    svg.classList.add('play');
  }

  let io = null;
  function enhance(root) {
    // wide tables scroll inside their own wrapper
    root.querySelectorAll('table').forEach((t) => {
      if (t.parentElement.classList.contains('tablewrap')) return;
      const w = document.createElement('div'); w.className = 'tablewrap';
      t.replaceWith(w); w.appendChild(t);
    });
    // solutions of exercise questions can be hidden for practice
    root.querySelectorAll('.box.q').forEach((q) => {
      const sol = q.nextElementSibling;
      if (!sol || !sol.classList.contains('sol')) return;
      const b = document.createElement('button');
      b.type = 'button'; b.className = 'sol-toggle';
      q.after(b);
      setSol(b, !practice);
      b.addEventListener('click', () => setSol(b, sol.classList.contains('hidden-sol')));
    });
    // animated figures: replay button, and one automatic run when first scrolled into view
    root.querySelectorAll('svg.anim').forEach((svg) => {
      const b = document.createElement('button');
      b.type = 'button'; b.className = 'replay'; b.textContent = '▶ ধাপে ধাপে দেখো';
      b.addEventListener('click', () => playFigure(svg));
      (svg.closest('.box.fig') || svg.parentElement).appendChild(b);
    });
    if (io) io.disconnect();
    if (!reduced && 'IntersectionObserver' in window) {
      io = new IntersectionObserver((entries) => {
        entries.forEach((e) => {
          if (!e.isIntersecting) return;
          io.unobserve(e.target);
          if (e.target.tagName.toLowerCase() === 'svg') playFigure(e.target);
          else e.target.classList.add(e.target.dataset.rise);
        });
      }, { threshold: 0.35 });
      root.querySelectorAll('svg.anim').forEach((s) => io.observe(s));
      root.querySelectorAll('.box.steps > .box-body > ol, .box.cards > .box-body > ul').forEach((l) => { l.dataset.rise = 'rise-kids'; io.observe(l); });
      root.querySelectorAll('.box.tree, .box.compare').forEach((l) => { l.dataset.rise = 'rise'; io.observe(l); });
    }
  }

  function chapterOf(hash) {
    const m = /^#?(ch\d\d)(-s\d+)?$/.exec(hash || '');
    return m ? { id: m[1], target: m[2] ? m[1] + m[2] : null } : null;
  }
  function esc(s) { return s.replace(/&/g, '&amp;').replace(/</g, '&lt;'); }

  let shown = null;
  async function route() {
    const r = chapterOf(location.hash);
    drawer.querySelectorAll('a').forEach((a) => a.classList.toggle('cur', !!r && a.getAttribute('href') === '#' + r.id));
    if (!r) {
      shown = null; view.hidden = true; home.hidden = false; document.title = meta.title; window.scrollTo(0, 0); return;
    }
    const i = meta.chapters.findIndex((c) => c.id === r.id);
    const ch = meta.chapters[i];
    if (!ch) { location.hash = ''; return; }
    home.hidden = true; view.hidden = false;
    if (shown !== r.id) {
      view.innerHTML = '<div class="loading">অধ্যায় ' + ch.bn + ' খোলা হচ্ছে…</div>';
      let html;
      try { html = await fetchChapter(r.id); } catch (e) {
        view.innerHTML = '<div class="loading">অধ্যায়টি খোলা গেল না। ইন্টারনেট সংযোগ দেখে পাতাটি আবার খোলো।</div>'; return;
      }
      if (chapterOf(location.hash)?.id !== r.id) return; // navigated away meanwhile
      const prev = meta.chapters[i - 1], next = meta.chapters[i + 1];
      view.innerHTML =
        '<header class="chapter-head"><div class="eyebrow">অধ্যায় ' + ch.bn + '</div><h1>' + esc(ch.title) + '</h1><div class="en">' + esc(ch.en) + '</div>' +
        '<nav class="chips" aria-label="এই অধ্যায়ের অংশ">' + ch.sections.map((s) => '<a class="' + (s.ex ? 'ex' : '') + '" href="#' + s.id + '">' + esc(s.title) + '</a>').join('') + '</nav></header>' +
        '<section class="chapter">' + html + '</section>' +
        '<nav class="pager">' +
        (prev ? '<a href="#' + prev.id + '"><small>← আগের অধ্যায়</small>' + esc(prev.title) + '</a>' : '<span></span>') +
        (next ? '<a class="next" href="#' + next.id + '"><small>পরের অধ্যায় →</small>' + esc(next.title) + '</a>' : '<span></span>') + '</nav>';
      shown = r.id;
      document.title = 'অধ্যায় ' + ch.bn + ' ' + ch.title;
      enhance(view);
      if (!r.target) window.scrollTo(0, 0);
    }
    if (r.target) { const el = document.getElementById(r.target); if (el) el.scrollIntoView(); }
  }

  function closeDrawer() { drawer.classList.remove('open'); scrim.classList.remove('open'); }
  document.getElementById('menu').addEventListener('click', () => { drawer.classList.toggle('open'); scrim.classList.toggle('open'); });
  scrim.addEventListener('click', closeDrawer);
  drawer.addEventListener('click', (e) => { if (e.target.closest('a')) closeDrawer(); });
  addEventListener('keydown', (e) => { if (e.key === 'Escape') closeDrawer(); });
  practiceBtn.addEventListener('click', () => setPractice(!practice));
  practiceBtn.setAttribute('aria-pressed', practice ? 'true' : 'false');
  addEventListener('scroll', () => {
    const h = document.documentElement;
    bar.style.width = (h.scrollHeight > h.clientHeight ? (h.scrollTop / (h.scrollHeight - h.clientHeight)) * 100 : 0) + '%';
  }, { passive: true });
  addEventListener('hashchange', route);
  route();
})();
