// Behaviour for the web edition of every book of the kit: language switch, contents rail, figure controls, tap counter.
(function () {
  var root = document.documentElement;
  var BN = "০১২৩৪৫৬৭৮৯";
  function num(n) {
    var s = String(n);
    return root.dataset.lang === "bn" ? s.replace(/\d/g, function (d) { return BN[d]; }) : s;
  }
  function store(key, value) {
    try {
      if (value === undefined) return localStorage.getItem(key);
      localStorage.setItem(key, value);
    } catch (e) { return null; }
  }

  // ---- language -------------------------------------------------------
  // Where the reader is: the chapter under the top bar and how far through it, from 0 to 1.
  function place() {
    var list = document.querySelectorAll(".lang-" + root.dataset.lang + " [data-ch]");
    var best = null;
    list.forEach(function (el) {
      if (el.getBoundingClientRect().top < 80) best = el;
    });
    if (!best) return null;
    var r = best.getBoundingClientRect();
    return { ch: best.dataset.ch, part: Math.min(Math.max((80 - r.top) / r.height, 0), 1) };
  }
  function jump(y) {
    window.scrollTo({ top: y, behavior: "instant" });
  }
  function setLang(lang, keepPlace) {
    var at = keepPlace ? place() : null;
    root.dataset.lang = lang;
    root.lang = lang;
    document.querySelectorAll("[data-setlang]").forEach(function (b) {
      b.setAttribute("aria-pressed", String(b.dataset.setlang === lang));
    });
    store("ruqyah-book-lang", lang);
    if (keepPlace) {
      // keep the address in step with the chosen language, so a reload or a copied link stays in it
      var h = /^#(bn|en)(-[a-z0-9-]+)$/.exec(location.hash);
      if (h && h[1] !== lang) { try { history.replaceState(null, "", "#" + lang + h[2]); } catch (e) {} }
      // carry each figure's chosen state and the dhikr tally over to its copy in the other language
      var other = lang === "bn" ? "en" : "bn";
      document.querySelectorAll(".lang-" + other + " .fig[data-state]").forEach(function (from) {
        var to = document.getElementById(lang + from.id.slice(2));
        if (!to) return;
        to.dataset.state = from.dataset.state;
        to.querySelectorAll(".seg button").forEach(function (x) {
          x.setAttribute("aria-pressed", String(x.dataset.val === from.dataset.state));
        });
        var src = from.querySelectorAll(".w-item");
        to.querySelectorAll(".w-item").forEach(function (item, i) { if (src[i]) item.dataset.n = src[i].dataset.n || 0; });
      });
    }
    document.querySelectorAll(".w-item").forEach(paint);
    if (at) {
      var target = document.querySelector(".lang-" + lang + ' [data-ch="' + at.ch + '"]');
      if (target) {
        var r = target.getBoundingClientRect();
        jump(window.scrollY + r.top - 80 + at.part * r.height);
      }
    }
  }
  document.querySelectorAll("[data-setlang]").forEach(function (b) {
    b.addEventListener("click", function () { if (b.dataset.setlang !== root.dataset.lang) setLang(b.dataset.setlang, true); });
  });

  // ---- contents rail --------------------------------------------------
  var toc = document.getElementById("toc");
  var tocBtn = document.getElementById("tocbtn");
  tocBtn.addEventListener("click", function () {
    tocBtn.setAttribute("aria-expanded", String(toc.classList.toggle("open")));
  });
  toc.addEventListener("click", function (e) {
    if (e.target.closest("a")) { toc.classList.remove("open"); tocBtn.setAttribute("aria-expanded", "false"); }
  });
  if ("IntersectionObserver" in window) {
    var spy = new IntersectionObserver(function (entries) {
      entries.forEach(function (en) {
        if (!en.isIntersecting) return;
        toc.querySelectorAll("a").forEach(function (a) {
          a.classList.toggle("on", a.getAttribute("href") === "#" + en.target.id);
        });
      });
    }, { rootMargin: "-20% 0px -70% 0px" });
    document.querySelectorAll("[data-ch]").forEach(function (s) { spy.observe(s); });

    // replay a figure's entrance animation when it scrolls into view
    var seen = new IntersectionObserver(function (entries) {
      entries.forEach(function (en) {
        if (en.isIntersecting) { en.target.classList.add("in"); seen.unobserve(en.target); }
      });
    }, { threshold: 0.35 });
    document.querySelectorAll(".fig").forEach(function (f) { seen.observe(f); });
  }

  // ---- segmented controls inside figures -------------------------------
  document.querySelectorAll(".fig .seg button").forEach(function (b) {
    b.addEventListener("click", function () {
      var fig = b.closest(".fig");
      fig.dataset.state = b.dataset.val;
      b.parentNode.querySelectorAll("button").forEach(function (x) {
        x.setAttribute("aria-pressed", String(x === b));
      });
      if (fig.querySelector(".w-item")) resetWird(fig); // a counter starts again when its slot changes
    });
  });

  // ---- dhikr counter ---------------------------------------------------
  function target(item) {
    var t = item.getAttribute("data-" + item.closest(".fig").dataset.state);
    return t === null ? null : Number(t); // 0 means no fixed number
  }
  function paint(item) {
    var t = target(item);
    item.hidden = t === null;
    if (t === null) return;
    var n = Number(item.dataset.n || 0);
    item.style.setProperty("--p", t ? Math.min(n / t, 1) : (n ? 1 : 0));
    item.classList.toggle("done", t > 0 && n >= t);
    var label = t ? num(n) + "/" + num(t) : num(n);
    var text = item.querySelector("text");
    text.textContent = label;
    // A tally wider than its 46-unit box would be cut off (three-digit counts, wide Bangla digits): set it smaller, inside the ring.
    if (text.style.fontSize) text.style.fontSize = "";
    var wide = text.getComputedTextLength ? text.getComputedTextLength() : 0;
    if (wide > 44) text.style.fontSize = (parseFloat(getComputedStyle(text).fontSize) * 30 / wide).toFixed(2) + "px";
    item.querySelector("svg").setAttribute("aria-label", label);
  }
  function resetWird(fig) {
    fig.querySelectorAll(".w-item").forEach(function (item) { item.dataset.n = 0; paint(item); });
  }
  document.querySelectorAll(".w-item").forEach(function (item) {
    item.addEventListener("click", function () {
      var t = target(item);
      var n = Number(item.dataset.n || 0);
      if (t && n >= t) return;
      item.dataset.n = n + 1;
      paint(item);
    });
  });
  document.querySelectorAll(".reset").forEach(function (b) {
    b.addEventListener("click", function () { resetWird(b.closest(".fig")); });
  });

  // ---- start -----------------------------------------------------------
  var saved = store("ruqyah-book-lang");
  var fromHash = /^#en-/.test(location.hash) ? "en" : /^#bn-/.test(location.hash) ? "bn" : null;
  setLang(fromHash || (saved === "en" ? "en" : "bn"), false);
  // a tally is fitted to its ring by measuring it, so measure again once the web fonts are in
  if (document.fonts && document.fonts.ready) document.fonts.ready.then(function () { document.querySelectorAll(".w-item").forEach(paint); });
  // A link into the other language arrives while that language is still hidden, so go there by hand.
  function toHash() {
    var m = /^#(bn|en)-[a-z0-9-]+$/.exec(location.hash);
    if (!m) return;
    if (m[1] !== root.dataset.lang) setLang(m[1], false);
    var el = document.getElementById(location.hash.slice(1));
    if (el) jump(window.scrollY + el.getBoundingClientRect().top - 72);
  }
  if (fromHash) toHash();
  // Web fonts arrive after the first scroll and move the text; land on the link again unless the reader has moved.
  if (fromHash && document.fonts && document.fonts.ready) {
    var touched = false;
    ["wheel", "touchstart", "keydown", "mousedown"].forEach(function (ev) {
      window.addEventListener(ev, function () { touched = true; }, { once: true, passive: true });
    });
    document.fonts.ready.then(function () { if (!touched) toHash(); });
  }
  window.addEventListener("hashchange", function () {
    var m = /^#(bn|en)-/.exec(location.hash);
    if (m && m[1] !== root.dataset.lang) toHash();
  });
})();
