#!/usr/bin/env python3
"""The engine of the web edition, shared by every book built with this kit.

A book is a folder holding bn.txt, en.txt and book.py. This module reads the
two manuscripts, wraps the figures that book.py defines, writes
web/index.html into the book folder and copies the kit's style.css and
app.js beside it, so the web folder can be published as it is.

It also holds the generic figure kinds (step_flow, do_dont, compare, path,
switch_panels, card_grid, counter). A book.py calls them with plain data and
needs no CSS or JavaScript of its own. Every text in that data is a
(Bangla, English) pair; a plain string is used for both languages.

build_web.py is the command line. README.md describes book.py.
"""
import html
import importlib.util
import os
import re
import shutil
import sys

KIT = os.path.dirname(os.path.abspath(__file__))
ASSETS = ("style.css", "app.js")
LANGS = ("bn", "en")
BN_DIGITS = str.maketrans("0123456789", "০১২৩৪৫৬৭৮৯")
TICK = '<svg viewBox="0 0 20 20" aria-hidden="true"><path d="M4 10.5l4 4 8-9"/></svg>'
CROSS = '<svg viewBox="0 0 20 20" aria-hidden="true"><path d="M5 5l10 10M15 5L5 15"/></svg>'


# --------------------------------------------------------------------------
# Helpers
# --------------------------------------------------------------------------
def dg(n, lang):
    return str(n).translate(BN_DIGITS) if lang == "bn" else str(n)


def quotes(s):
    s = re.sub(r'(^|[\s(\[—])"', r"\1“", s).replace('"', "”")
    s = re.sub(r"(^|[\s(\[—“-])'", r"\1‘", s).replace("'", "’")
    return s


def esc(s):
    return html.escape(quotes(s), quote=False)


def pick(lang):
    """The function figures receive as t: t(bangla, english) -> the text of this language."""
    return lambda bn, en: bn if lang == "bn" else en


def tr(pair, lang):
    """One text of a figure's data: a (Bangla, English) pair, or a string used for both."""
    if isinstance(pair, str):
        return pair
    bn, en = pair
    return bn if lang == "bn" else en


# --------------------------------------------------------------------------
# Components. They take ready strings of one language and return HTML.
# --------------------------------------------------------------------------
def seg(options, label):
    """Segmented control. options: [(value, text)], the first is selected."""
    out = [f'<div class="seg" role="group" aria-label="{html.escape(label)}">']
    for i, (val, text) in enumerate(options):
        out.append(f'<button type="button" data-val="{val}" aria-pressed="{"true" if i == 0 else "false"}">{esc(text)}</button>')
    return "".join(out) + "</div>"


def when(pairs):
    """Alternatives shown by the figure's state. pairs: [(states, html)], states separated by spaces."""
    return "".join(f'<span data-when="{k}">{v}</span>' for k, v in pairs)


def step_nodes(items, lang, arrow="arr"):
    """Numbered nodes joined by arrows. items: [(heading, text or None)]."""
    out = ['<div class="flow steps">']
    for i, (head, sub) in enumerate(items, 1):
        if i > 1:
            out.append(f'<span class="{arrow}" aria-hidden="true"></span>')
        small = f"<small>{esc(sub)}</small>" if sub else ""
        out.append(f'<div class="node"><span class="n">{dg(i, lang)}</span><b>{esc(head)}</b>{small}</div>')
    return "".join(out) + "</div>"


def chips(items, tone, label=None):
    """A row of chips. tone "yes": things to keep; tone "no": things struck through."""
    lab = f'<span class="lab">{esc(label)}</span>' if label else ""
    return f'<div class="chips {tone}">{lab}' + "".join(f"<span>{esc(c)}</span>" for c in items) + "</div>"


# --------------------------------------------------------------------------
# Generic figure kinds. Each takes the language and plain data, and returns
# (body_html, caption, initial_state) as the figure wrapper expects.
# --------------------------------------------------------------------------
STATES = "abcdef"  # the states style.css knows for switching panels
AVOID = ("এভাবে নয়", "Not like this")


def fig(kind, **data):
    """Bind a kind to its data: fig(step_flow, steps=[...]) is a figure function for FIGURES."""
    return lambda t, lang: kind(lang, **data)


def step_flow(lang, steps, result=None, keep=None, keep_label=None, avoid=None, avoid_label=AVOID, caption=None):
    """A numbered step flow.

    steps: [(heading, text)], text may be None. result: a closing bar under the steps.
    keep: chips for conditions to observe, with keep_label before them.
    avoid: struck-through chips, with avoid_label ("Not like this") before them.
    """
    body = step_nodes([(tr(h, lang), tr(s, lang) if s else None) for h, s in steps], lang)
    if result:
        body += f'<div class="bar-end">{esc(tr(result, lang))}</div>'
    if keep:
        body += chips([tr(c, lang) for c in keep], "yes", tr(keep_label, lang) if keep_label else None)
    if avoid:
        body += chips([tr(c, lang) for c in avoid], "no", tr(avoid_label, lang) if avoid_label else None)
    return body, _cap(caption, lang), None


def do_dont(lang, do, dont, caption=None):
    """Two lists side by side, ticks and crosses. do, dont: (heading, [items])."""
    out = ['<div class="two">']
    for cls, (head, items), icon in (("y", do, TICK), ("x", dont, CROSS)):
        out.append(f'<div class="col {cls}"><h6>{esc(tr(head, lang))}</h6><ul>')
        out += [f"<li>{icon}<span>{esc(tr(i, lang))}</span></li>" for i in items]
        out.append("</ul></div>")
    out.append("</div>")
    return "".join(out), _cap(caption, lang), None


def compare(lang, columns, rows, caption=None):
    """A comparison table, one framed column per thing compared.

    columns: two or three of (heading, badge or None, tone); tone is "good", "bad" or None.
    rows: [(label, cell, cell, ...)], one cell per column.
    """
    if len(columns) not in (2, 3):
        raise ValueError("compare: two or three columns")
    body = '<div class="two">' if len(columns) == 2 else '<div class="two c3">'
    for idx, (head, badge, tone) in enumerate(columns, 1):
        cls = {"good": " y", "bad": " x", None: " plain"}[tone]
        body += f'<div class="col{cls}"><h6>{esc(tr(head, lang))}</h6>'
        if badge:
            body += f'<span class="badge">{esc(tr(badge, lang))}</span>'
        body += "<dl>" + "".join(
            f"<div><dt>{esc(tr(r[0], lang))}</dt><dd>{esc(tr(r[idx], lang))}</dd></div>" for r in rows) + "</dl></div>"
    body += "</div>"
    return body, _cap(caption, lang), None


def path(lang, nodes, outcome, links=None, alarm=False, note=None, caption=None):
    """A path of linked nodes that ends in an outcome.

    nodes: [(role, text)] or [(role, text, "dim")]; role is the small label, may be None.
    outcome: (role, text, tone), the last node; tone is "good" or "bad".
    links: one word per arrow, "open" (default), "cut" (barred) or "off" (faded).
    alarm: draw the arrows in the warning colour. note: one chip under the path.
    """
    links = list(links or [])
    links += ["open"] * (len(nodes) - len(links))
    if len(links) != len(nodes) or any(k not in ("open", "cut", "off") for k in links):
        raise ValueError("path: one link (open, cut or off) after each node")
    stack = " stack" if len(nodes) > 2 else ""  # more than three boxes: stacked when printed
    body = f'<div class="flow path{stack}">'
    for node, link in zip(nodes, links):
        role, text = node[0], node[1]
        dim = " dim" if len(node) > 2 and node[2] == "dim" else ""
        kick = f'<span class="k">{esc(tr(role, lang))}</span>' if role else ""
        body += f'<div class="node{dim}">{kick}<b>{esc(tr(text, lang))}</b></div>'
        cls = "arr" + (" s" if alarm else "") + ("" if link == "open" else " " + link)
        body += f'<span class="{cls}" aria-hidden="true"></span>'
    role, text, tone = outcome
    box, word = {"good": ("ok", "good"), "bad": ("stop", "bad")}[tone]
    kick = f'<span class="k">{esc(tr(role, lang))}</span>' if role else ""
    body += f'<div class="node {box}">{kick}<b><span class="{word}">{esc(tr(text, lang))}</span></b></div></div>'
    if note:
        body += chips([tr(note, lang)], "yes")
    return body, _cap(caption, lang), None


def switch_panels(lang, label, panels, caption=None):
    """A segmented control that switches between panels; shots.js photographs each state.

    label: the control's accessible name. panels: two to six of (button text, figure function);
    the function is any figure without a control of its own, for example fig(step_flow, ...).
    A panel's own caption is not shown: give the caption here.
    """
    if not 2 <= len(panels) <= len(STATES):
        raise ValueError(f"switch_panels: 2 to {len(STATES)} panels")
    body = seg([(STATES[i], tr(name, lang)) for i, (name, _) in enumerate(panels)], tr(label, lang))
    for i, (_, make) in enumerate(panels):
        inner, _, state = make(pick(lang), lang)
        if state:
            raise ValueError("switch_panels: a panel cannot hold a figure with its own control")
        body += f'<div class="panel" data-when="{STATES[i]}">{inner}</div>'
    return body, _cap(caption, lang), STATES[0]


def card_grid(lang, cards, columns=3, numbered=False, caption=None):
    """A grid of labelled cards.

    cards: [(title, text)] or [(title, text, tone)]; text may be None;
    tone is None, "on" (highlighted), "stop" (warning) or "dim" (faded).
    columns: 2, 3 or 4. numbered: put a running number on each card.
    """
    if columns not in (2, 3, 4):
        raise ValueError("card_grid: 2, 3 or 4 columns")
    body = '<div class="cards solo">' if columns == 3 else f'<div class="cards solo c{columns}">'
    for i, card in enumerate(cards, 1):
        title, text = card[0], card[1]
        tone = card[2] if len(card) > 2 else None
        if tone not in (None, "on", "stop", "dim"):
            raise ValueError(f"card_grid: unknown tone {tone!r}")
        body += f'<div class="card {tone}">' if tone else '<div class="card">'
        if numbered:
            body += f'<span class="n">{dg(i, lang)}</span>'
        body += f"<b>{esc(tr(title, lang))}</b>" + (f"<small>{esc(tr(text, lang))}</small>" if text else "") + "</div>"
    body += "</div>"
    return body, _cap(caption, lang), None


def counter(lang, slots, items, label=("সময় বেছে নিন", "Choose a time"), hint=("গুনতে কার্ডে চাপ দিন।", "Tap a card to count."),
            reset=("নতুন করে শুরু", "Start again"), caption=None):
    """The tap counter with time-of-day slots.

    slots: [(key, button text)], the first is shown at the start; a key is a lower-case word.
    items: [(name, arabic, {key: count}, note or None)]; arabic is "" when there is none,
    count 0 means no fixed number, and an item appears only in the slots it names.
    """
    keys = [k for k, _ in slots]
    for k in keys:
        if not re.fullmatch(r"[a-z]{2,}", k):
            raise ValueError(f"counter: slot key {k!r} must be a lower-case word")
    body = seg([(k, tr(text, lang)) for k, text in slots], tr(label, lang))
    body += f'<p class="hint">{esc(tr(hint, lang))}</p><div class="wird">'
    for name, ar, counts, note in items:
        if not counts or any(k not in keys for k in counts):
            raise ValueError(f"counter: {tr(name, 'en')!r} needs counts for known slots")
        attrs = "".join(f' data-{k}="{v}"' for k, v in counts.items())
        first = counts.get(keys[0])
        hidden = "" if first is not None else " hidden"
        tally = f"{dg(0, lang)}/{dg(first, lang)}" if first else dg(0, lang)
        body += (f'<button type="button" class="w-item"{attrs}{hidden}>'
                 f'<svg viewBox="0 0 46 46" role="img" aria-label="{tally}"><circle class="trk" cx="23" cy="23" r="18"/>'
                 f'<circle class="prg" cx="23" cy="23" r="18"/><text x="23" y="23">{tally}</text></svg>'
                 f"<span><b>{esc(tr(name, lang))}</b>"
                 + (f'<span class="wa" lang="ar">{html.escape(ar, quote=False)}</span>' if ar else "")
                 + (f"<small>{esc(tr(note, lang))}</small>" if note else "") + "</span></button>")
    body += f'</div><button type="button" class="reset">{esc(tr(reset, lang))}</button>'
    return body, _cap(caption, lang), keys[0]


def _cap(caption, lang):
    return tr(caption, lang) if caption else None


# --------------------------------------------------------------------------
# The book: its folder and what its book.py declares
# --------------------------------------------------------------------------
class Book:
    """A book folder. book.py may be absent for a book without figures."""

    def __init__(self, folder):
        self.folder = os.path.abspath(folder)
        if not os.path.isdir(self.folder):
            raise SystemExit(f"not a book folder: {folder}")
        path_py = os.path.join(self.folder, "book.py")
        mod = None
        if os.path.exists(path_py):
            if KIT not in sys.path:
                sys.path.insert(0, KIT)  # book.py imports this module by name
            spec = importlib.util.spec_from_file_location("book", path_py)
            mod = importlib.util.module_from_spec(spec)
            keep, sys.dont_write_bytecode = sys.dont_write_bytecode, True  # leave no __pycache__ in the book folder
            try:
                spec.loader.exec_module(mod)
            finally:
                sys.dont_write_bytecode = keep
        self.page = dict(getattr(mod, "PAGE", {}))
        self.order, self.titles, self.short, self.make = [], {}, {}, {}
        for name, title, short, make in getattr(mod, "FIGURES", []):
            if not re.fullmatch(r"[a-z][a-z0-9]*", name) or name in self.make:
                raise SystemExit(f"book.py: figure name {name!r} must be unique, lower-case letters and digits")
            self.order.append(name)
            self.titles[name], self.short[name], self.make[name] = title, short, make
        self.web_only = set(getattr(mod, "WEB_ONLY", ()))
        unknown = self.web_only - set(self.order)
        if unknown:
            raise SystemExit(f"book.py: WEB_ONLY names no figure: {sorted(unknown)}")

    def figure(self, name, lang):
        if name not in self.make:
            raise SystemExit(f'{lang}.txt: "@fig: {name}" is not defined in book.py')
        t = pick(lang)
        body, cap, state = self.make[name](t, lang)
        no = self.order.index(name) + 1
        st = f' data-state="{state}"' if state else ""
        caption = f"<figcaption>{esc(cap)}</figcaption>" if cap else ""
        return (f'<figure class="fig fig-{name}" id="{lang}-fig-{name}"{st}>'
                f'<header><span class="no">{esc(t("চিত্র", "Figure"))} {dg(no, lang)}</span><h5>{esc(tr(self.titles[name], lang))}</h5></header>'
                f"{body}{caption}</figure>")


# --------------------------------------------------------------------------
# Manuscript -> HTML
# --------------------------------------------------------------------------
def load(book, lang):
    meta, lines, notes = {}, [], {}
    path_txt = os.path.join(book.folder, f"{lang}.txt")
    if not os.path.exists(path_txt):
        raise SystemExit(f"missing manuscript: {path_txt}")
    with open(path_txt, encoding="utf-8") as f:
        text = f.read()
    for raw in text.split("\n"):
        m = re.match(r"^%(\w+):\s*(.*)$", raw)
        if m:
            if m.group(1) != "toc":
                meta[m.group(1)] = m.group(2).strip()
            continue
        m = re.match(r"^\[\^(\w+)\]:\s*(.*)$", raw)
        if m:
            notes[m.group(1)] = m.group(2).strip()
            continue
        lines.append(raw.strip())
    if "title" not in meta:
        raise SystemExit(f"{path_txt}: no %title line")
    return meta, lines, notes


def hero(book, meta, lang, placed):
    """The opening block: the title-page fields of the manuscript and the links to the figures."""
    t = pick(lang)
    out = '<header class="hero">'
    if "title_ar" in meta:
        out += f'<p class="hero-ar" lang="ar" dir="rtl">{html.escape(meta["title_ar"], quote=False)}</p>'
    out += f'<h1>{esc(meta["title"])}</h1>'
    if "subtitle" in meta:
        out += f'<p class="sub">{esc(meta["subtitle"])}</p>'
    credit = []
    if "author" in meta:
        words = [esc(meta["authorlabel"])] if "authorlabel" in meta else []
        words.append(f'<strong>{esc(meta["author"])}</strong>')
        if "extra" in meta:
            words.append(esc(meta["extra"]))
        credit.append(" ".join(words))
    if "translator" in meta:
        lab = f'{esc(meta["translabel"])}: ' if "translabel" in meta else ""
        credit.append(f'{lab}<strong>{esc(meta["translator"])}</strong>')
    if "publisher" in meta:
        credit.append(esc(meta["publisher"]))
    if credit:
        out += '<p class="credit">' + "".join(f"<span>{c}</span>" for c in credit) + "</p>"
    links = "".join(f'<a href="#{lang}-fig-{n}">{esc(tr(book.short[n], lang))}</a>' for n in book.order if n in placed)
    if links:
        out += (f'<nav class="figindex" aria-label="{esc(t("চিত্রসূচি", "Figures"))}">'
                f'<span>{esc(t("চিত্র", "Figures"))}</span>{links}</nav>')
    return out + "</header>"


def render(book, lang):
    meta, lines, notes = load(book, lang)
    out, toc, buf, items, placed = [], [], [], [], []
    ch = {"n": -1, "fn": [], "open": False}

    def inline(text):
        s = esc(text)
        s = re.sub(r"\*\*(.+?)\*\*", r"<strong>\1</strong>", s)

        def note(m):
            if m.group(1) not in notes:
                raise SystemExit(f"{lang}.txt: missing footnote [^{m.group(1)}]")
            ch["fn"].append(notes[m.group(1)])
            n = len(ch["fn"])
            return f'<sup><a href="#{lang}-n{ch["n"]}-{n}" id="{lang}-r{ch["n"]}-{n}">{dg(n, lang)}</a></sup>'

        return re.sub(r"\[\^(\w+)\]", note, s)

    def flush():
        if buf:
            out.append(f"<p>{inline(' '.join(buf))}</p>")
            buf.clear()
        if items:
            out.append('<ul class="li">' + "".join(items) + "</ul>")
            items.clear()

    def close():
        flush()
        if not ch["open"]:
            return
        if ch["fn"]:
            out.append('<aside class="notes"><ol>' + "".join(
                f'<li id="{lang}-n{ch["n"]}-{i}"><b><a href="#{lang}-r{ch["n"]}-{i}">{dg(i, lang)}</a></b><span>{esc(n)}</span></li>'
                for i, n in enumerate(ch["fn"], 1)) + "</ol></aside>")
        out.append("</section>")
        ch["fn"], ch["open"] = [], False

    for s in lines:
        if not s:
            if buf:
                flush()
            continue
        if s.startswith("# "):
            close()
            ch["n"] += 1
            ch["open"] = True
            title = s[2:]
            eyebrow, _, rest = title.partition(": ")
            if not rest:
                eyebrow, rest = "", title
            cid = f"{lang}-{ch['n']}"
            toc.append((cid, title))
            out.append(f'<section class="chapter" id="{cid}" data-ch="{ch["n"]}">'
                       + (f'<p class="eyebrow">{esc(eyebrow)}</p>' if eyebrow else "") + f"<h2>{esc(rest)}</h2>")
        elif s.startswith("@li:"):
            if buf:
                flush()
            mk, _, body = s[4:].strip().partition(" ")
            items.append(f'<li><span class="mk">{esc(mk)}</span><span>{inline(body)}</span></li>')
        elif not s.startswith(("## ", "@sub:", "@ar:", "@center:", "@fig:")):
            if items:
                flush()
            buf.append(s)
        else:
            flush()
            if s.startswith("## "):
                out.append(f"<h3>{inline(s[3:])}</h3>")
            elif s.startswith("@sub:"):
                out.append(f"<h4>{inline(s[5:].strip())}</h4>")
            elif s.startswith("@ar:"):
                out.append(f'<p class="ar" lang="ar" dir="rtl">{html.escape(s[4:].strip())}</p>')
            elif s.startswith("@center:"):
                out.append(f'<p class="tr">{inline(s[8:].strip())}</p>')
            elif s.startswith("@fig:"):
                name = s[5:].strip()
                if name in placed:
                    raise SystemExit(f'{lang}.txt: "@fig: {name}" is placed twice')
                placed.append(name)
                out.append(book.figure(name, lang))
            else:
                buf.append(s)
    close()

    unplaced = [name for name in book.order if name not in placed]
    if unplaced:
        raise SystemExit(f'{lang}.txt: no "@fig: {unplaced[0]}" line for a figure of book.py '
                         f'(not placed: {", ".join(unplaced)}); place it or take it out of FIGURES')
    toc_html = f'<ol class="lang-{lang}">' + "".join(f'<li><a href="#{c}">{esc(tt)}</a></li>' for c, tt in toc) + "</ol>"
    return meta, hero(book, meta, lang, placed) + "\n".join(out), toc_html


def build(folder):
    """Write web/index.html for the book in folder and copy the kit's style.css and app.js beside it."""
    book = Book(folder)
    bn_meta, bn_body, bn_toc = render(book, "bn")
    en_meta, en_body, en_toc = render(book, "en")
    title = book.page.get("title") or en_meta["title"]
    search = book.page.get("search")
    search = f'\n<meta name="claude:search" content="{html.escape(search)}">' if search else ""
    page = f"""<!DOCTYPE html>
<html lang="bn" data-lang="bn">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>{html.escape(title, quote=False)}</title>{search}
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Amiri:wght@400;700&family=Anek+Bangla:wdth,wght@75..125,400..800&family=Tiro+Bangla:ital@0;1&display=swap">
<link rel="stylesheet" href="style.css">
<noscript><style>html[data-lang="bn"] main > .lang-en {{ display: block; }} .bar .seg, .tocbtn {{ display: none; }}</style></noscript>
</head>
<body>
<div class="bar">
  <span class="brand"><span class="lang-bn">{html.escape(bn_meta["title"])}</span><span class="lang-en">{html.escape(en_meta["title"])}</span></span>
  <button type="button" class="tocbtn" id="tocbtn" aria-controls="toc" aria-expanded="false"><span class="lang-bn">সূচিপত্র</span><span class="lang-en">Contents</span></button>
  <div class="seg" role="group" aria-label="ভাষা / Language">
    <button type="button" data-setlang="bn" lang="bn" aria-pressed="true">বাংলা</button>
    <button type="button" data-setlang="en" lang="en" aria-pressed="false">English</button>
  </div>
</div>
<div class="shell">
<nav class="toc" id="toc" aria-label="সূচিপত্র / Contents">
{bn_toc}
{en_toc}
</nav>
<main>
<div class="lang-bn" lang="bn">
{bn_body}
</div>
<div class="lang-en" lang="en">
{en_body}
</div>
</main>
</div>
<script src="app.js"></script>
</body>
</html>
"""
    web = os.path.join(book.folder, "web")
    os.makedirs(web, exist_ok=True)
    dest = os.path.join(web, "index.html")
    with open(dest, "w", encoding="utf-8") as f:
        f.write(page)
    for name in ASSETS:
        shutil.copyfile(os.path.join(KIT, "web", name), os.path.join(web, name))
    print(f"built {dest} ({len(page) // 1024} KB), copied {' and '.join(ASSETS)}")
    return dest
