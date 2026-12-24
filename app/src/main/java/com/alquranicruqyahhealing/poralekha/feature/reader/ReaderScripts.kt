package com.alquranicruqyahhealing.poralekha.feature.reader

import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode

/**
 * The app's theme as a site page understands it: [mode] is what the site stores under
 * `poralekha_theme` (auto|light|dark), [dark] the scheme that is actually on screen.
 */
data class PageTheme(val mode: String, val dark: Boolean) {
    val scheme: String get() = if (dark) "dark" else "light"

    companion object {
        fun of(themeMode: ThemeMode, dark: Boolean) = PageTheme(themeMode.name.lowercase(), dark)
    }
}

/** JavaScript the reader injects into pages of the study site (and only there). */
object ReaderScripts {
    /** Name of the object pages post messages to; see ReaderSession for how it is exposed. */
    const val BRIDGE_NAME = "PoralekhaBridge"
    const val STYLE_ID = "poralekha-app-style"
    const val THEME_KEY = "poralekha_theme"

    /** The cloud-login pill of /assets/study-sync.js: Google sign-in cannot work in a WebView. */
    const val HIDE_CSS = "#ss-pill,#ss-box{display:none!important;visibility:hidden!important;pointer-events:none!important}"

    /**
     * Runs at document start and again when a page has loaded or the app theme changes. It is
     * idempotent: the storage observer is installed once per document, the theme and the CSS
     * are simply applied again. Nothing in it can throw into page code, and page scripts keep
     * calling the real `localStorage.setItem` with their own arguments.
     *
     * What it does:
     * 1. hides the "☁ লগইন" pill (#ss-pill, #ss-box);
     * 2. writes the app theme to `localStorage.poralekha_theme` and `<html data-theme>`;
     * 3. in the top frame, reports a submitted test: when a page stores a state whose
     *    `submittedAt` just became a number, it posts that state with the page's answer key
     *    (`EXAM[i].a`) and `META` to the bridge. Scoring and validation happen in Kotlin.
     */
    fun siteScript(theme: PageTheme): String = """
(function () {
  'use strict';
  try {
    var w = window, d = document;
    var app = w.__poralekhaApp;
    if (!app) {
      app = {};
      try { Object.defineProperty(w, '__poralekhaApp', { value: app, enumerable: false }); } catch (e) { w.__poralekhaApp = app; }
    }
    app.mode = ${js(theme.mode)};
    app.scheme = ${js(theme.scheme)};

    app.apply = function () {
      try {
        var ls = w.localStorage;
        if (ls.getItem(${js(THEME_KEY)}) !== app.mode) ls.setItem(${js(THEME_KEY)}, app.mode);
      } catch (e) {}
      var root = d.documentElement;
      if (!root) return false;
      try {
        if (root.getAttribute('data-theme') !== app.scheme) root.setAttribute('data-theme', app.scheme);
      } catch (e) {}
      if (!d.head) return false;
      try {
        if (!d.getElementById(${js(STYLE_ID)})) {
          var style = d.createElement('style');
          style.id = ${js(STYLE_ID)};
          style.textContent = ${js(HIDE_CSS)};
          d.head.appendChild(style);
        }
      } catch (e) {}
      return true;
    };

    if (!app.installed) {
      app.installed = true;

      if (!app.apply()) {
        try {
          var mo = new MutationObserver(function () { if (app.apply()) mo.disconnect(); });
          mo.observe(d, { childList: true, subtree: true });
          d.addEventListener('DOMContentLoaded', function () { mo.disconnect(); }, { once: true });
        } catch (e) {}
      }
      d.addEventListener('DOMContentLoaded', function () { app.apply(); }, { once: true });

      var post = function (message) {
        var bridge = w[${js(BRIDGE_NAME)}];
        if (bridge && typeof bridge.postMessage === 'function') bridge.postMessage(JSON.stringify(message));
      };

      var onSet = function (key, before, value) {
        if (value.length > 100000 || value.indexOf('"submittedAt"') < 0) return;
        var state = JSON.parse(value);
        if (!state || typeof state.submittedAt !== 'number' || !Array.isArray(state.answers)) return;
        var previous = null;
        try { previous = before ? JSON.parse(before) : null; } catch (e) {}
        if (previous && typeof previous.submittedAt === 'number') return;
        var exam = typeof EXAM !== 'undefined' ? EXAM : null;
        var meta = typeof META !== 'undefined' ? META : null;
        if (!Array.isArray(exam) || !meta || typeof meta !== 'object') return;
        post({
          type: 'exam',
          key: key,
          state: {
            answers: state.answers, startedAt: state.startedAt, submittedAt: state.submittedAt,
            neg: state.neg, auto: state.auto === true
          },
          answerKey: exam.map(function (q) { return q ? q.a : null; }),
          meta: { id: meta.id, title: meta.title, minutes: meta.minutes }
        });
      };

      var isTop = false;
      try { isTop = w.top === w; } catch (e) {}
      var proto = w.Storage && w.Storage.prototype;
      if (isTop && proto && typeof proto.setItem === 'function') {
        var rawSet = proto.setItem, rawGet = proto.getItem;
        proto.setItem = function (key, value) {
          var local = false, before = null;
          try {
            local = this === w.localStorage;
            if (local) before = rawGet.call(this, key);
          } catch (e) {}
          var result = rawSet.apply(this, arguments);
          if (local) { try { onSet(String(key), before, String(value)); } catch (e) {} }
          return result;
        };
      }
    } else {
      app.apply();
    }
  } catch (e) {}
})();
""".trim()

    /**
     * Scrolls a freshly loaded page back to where the student stopped, unless the page already
     * moved by itself (an #anchor, or the WebView restoring a history entry).
     */
    fun restoreScrollScript(percent: Int): String = """
(function () {
  try {
    var root = document.documentElement, body = document.body;
    var height = Math.max(root ? root.scrollHeight : 0, body ? body.scrollHeight : 0) - window.innerHeight;
    if (height > 0 && (window.pageYOffset || 0) < 2) window.scrollTo(0, Math.round(height * ${percent.coerceIn(0, 100)} / 100));
  } catch (e) {}
})();
""".trim()

    /** A JavaScript string literal for [value], safe inside a script (quotes, newlines, </script>). */
    fun js(value: String): String {
        val out = StringBuilder(value.length + 2).append('\'')
        for (ch in value) {
            when (ch) {
                '\\' -> out.append("\\\\")
                '\'' -> out.append("\\'")
                '"' -> out.append("\\\"")
                '\n' -> out.append("\\n")
                '\r' -> out.append("\\r")
                '<', '>', '&', '\u2028', '\u2029' -> out.append(unicodeEscape(ch))
                else -> if (ch.code < 0x20) out.append(unicodeEscape(ch)) else out.append(ch)
            }
        }
        return out.append('\'').toString()
    }

    private fun unicodeEscape(ch: Char): String = "\\u" + ch.code.toString(16).padStart(4, '0')
}
