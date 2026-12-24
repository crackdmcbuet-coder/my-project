# ruqyah-bookkit

Build tools shared by the bilingual (Bangla + English) books of this repository.
One manuscript pair gives a web edition, figure images, and an A5 PDF and DOCX.

## Layout

```
ruqyah-bookkit/
  build_web.py    command line of the web edition
  webkit.py       the engine: manuscript to HTML, the figure wrapper, the generic figure kinds
  shots.js        photographs each figure of the web edition for the printed book
  build_book.py   manuscripts to PDF and DOCX through LibreOffice
  web/style.css   styles of every book's web edition
  web/app.js      behaviour of every book's web edition

some-book/
  bn.txt, en.txt  the manuscripts (markup: see the top of build_book.py)
  book.py         this book's page texts, figures and web-only figures
  fig/            figure images, written by shots.js
  web/            generated: index.html and copies of style.css and app.js; publish this folder as it is
  out/            PDF and DOCX
```

Do not edit a book's `web/` or `fig/` by hand; the next build replaces them.
A change to `web/style.css`, `web/app.js` or `webkit.py` reaches every book, so rebuild each book and compare.

## Commands

Run them in this order, from any directory. `BOOK` is the book folder.

```
python3 ruqyah-bookkit/build_web.py BOOK                              # BOOK/web/
node ruqyah-bookkit/shots.js BOOK [review-dir]                        # BOOK/fig/<lang>-<name>[-N].png
python3 ruqyah-bookkit/build_book.py BOOK/out/Name BOOK/bn.txt [BOOK/en.txt]   # BOOK/out/Name.pdf and .docx
```

- `shots.js` deletes the book's old images first and writes one image per figure, or one per state for a figure with a control. With `review-dir` it also saves three page views there and prints the horizontal overflow of each.
- `build_book.py` takes one manuscript for a single-language edition or both for the combined one.
- Each manuscript starts with `%lang: bn` or `%lang: en` and a `%title:` line. Without `%lang` a manuscript is taken as Bangla (Bangla digits, the `bn-` images).
- The builds stop with a message, and write nothing, when the manuscripts and `book.py` disagree: a `@fig:` line that `book.py` does not define, a figure of `book.py` that a manuscript does not place, or (in `build_book.py`) a placed figure without its image in `fig/`. Run the three commands again in order after any change to a figure.
- Needs Python 3, Node with Playwright (Chromium), LibreOffice (`soffice`), `pdfinfo` and `pdftotext`, and the fonts Tiro Bangla, Hind Siliguri and Amiri.

## Writing a book.py

```python
from webkit import card_grid, compare, counter, do_dont, fig, path, step_flow, switch_panels

PAGE = {
    "title": "Short title for the browser tab",
    "search": "One paragraph that describes the page, for search.",
}

# name, title, short title for the figure index, figure function; the order gives the numbering
FIGURES = [
    ("prepare", ("প্রস্তুতির ধাপ", "Steps of preparation"), ("প্রস্তুতি", "Preparation"),
     fig(step_flow, steps=[(("প্রথম", "First"), ("বিবরণ", "Detail")), (("দ্বিতীয়", "Second"), None)])),
]

WEB_ONLY = set()        # names of figures that get no image and are left out of the PDF and DOCX
```

- A figure's name is lower-case letters and digits. Place it with a line `@fig: name` in both manuscripts; every figure of `FIGURES` must be placed once in each.
- Every text is a `(Bangla, English)` pair. A plain string is used for both languages.
- `fig(kind, ...)` binds a kind to its data. A figure function can also be written by hand:
  `def fig_x(t, lang)` returns `(body_html, caption, initial_state)`, where `t(bangla, english)` picks the language.
  Use the helpers `esc`, `dg`, `seg`, `when`, `step_nodes` and `chips` and the existing classes of `style.css`.
- Without a `PAGE` title the English book title is used. A book without figures needs no `book.py`.

## Figure kinds

Each kind takes an optional `caption=(bn, en)`.

Print is narrower than the screen, so in the images `step_flow` and a `path` of more than two nodes run downwards, and four columns of cards become two. An unbroken word longer than its box is broken where it would leave the box. An image is printed 11.2 cm wide; one that would be taller than the page (16.2 cm) is scaled down to fit and `build_book.py` says so: split such a figure in two if its text gets too small. Look at the images in `fig/` after every change.

**step_flow**: numbered steps, an optional closing bar, optional chip rows.

```python
fig(step_flow,
    steps=[(("শুনুন", "Listen"), ("রোগীর কথা", "To the patient")), (("লিখুন", "Write"), None)],
    result=("শেষ কথা", "The closing line"),
    keep=[("একবারই", "Once only")], keep_label=("শর্ত", "Conditions"),
    avoid=[("অনুমান", "Guessing")])            # the "Not like this" row; avoid_label changes its label
```

**do_dont**: two lists side by side with ticks and crosses.

```python
fig(do_dont,
    do=(("যা করবেন", "Do"), [("প্রথম কাজ", "First thing"), ("দ্বিতীয় কাজ", "Second thing")]),
    dont=(("যা করবেন না", "Do not"), [("প্রথম ভুল", "First mistake")]))
```

**compare**: a comparison table, rows by two or three columns. A column is `(heading, badge or None, tone)`; tone is `"good"`, `"bad"` or `None`.

```python
fig(compare,
    columns=[(("প্রথম", "First"), ("ভিত্তি আছে", "Has a basis"), "good"), (("দ্বিতীয়", "Second"), None, "bad")],
    rows=[(("কে", "Who"), ("রোগী", "The patient"), ("অন্য কেউ", "Someone else")),
          (("ফল", "Result"), ("উপকার", "Benefit"), ("ক্ষতি", "Harm"))])
```

**path**: linked nodes that end in an outcome. A node is `(role, text)` or `(role, text, "dim")`; the outcome is `(role, text, "good" or "bad")`. A role is the small label over the text and may be `None`.

```python
fig(path,
    nodes=[(("কারণ", "Cause"), ("যা ঘটে", "What happens")), (("মাধ্যম", "Means"), ("যা বহন করে", "What carries it"))],
    links=["open", "cut"],                   # one per arrow: "open", "cut" (barred) or "off" (faded)
    alarm=True,                              # arrows in the warning colour
    outcome=(("ফল", "Outcome"), ("নিরাপদ", "Safe"), "good"),
    note=("নিচের এক লাইনের টীকা", "A one-line note underneath"))
```

**switch_panels**: a segmented control over two to six panels; each panel is another kind without a control of its own (not a `counter` or another `switch_panels`). `shots.js` makes one image per panel, labelled with the button text. A panel's own caption is not shown; give the caption to `switch_panels`.

```python
fig(switch_panels,
    label=("অবস্থা বেছে নিন", "Choose the case"),
    panels=[(("আগে", "Before"), fig(path, nodes=[...], outcome=...)),
            (("পরে", "After"), fig(card_grid, cards=[...]))])
```

**card_grid**: a grid of labelled cards in 2, 3 or 4 columns. A card is `(title, text)` or `(title, text, tone)`; tone is `"on"`, `"stop"` or `"dim"`.

```python
fig(card_grid, columns=3, numbered=True,
    cards=[(("শিরোনাম", "Title"), ("বিবরণ", "Detail"), "on"), (("আরেকটি", "Another"), None)])
```

**counter**: the tap counter with time-of-day slots. A slot is `(key, button text)`; the key is a lower-case word of letters only. An item is `(name, arabic or "", {slot: count}, note or None)`; count 0 means no fixed number; an item shows only in the slots it names. `label`, `hint` and `reset` change the control's name, the line under it and the reset button. Usually listed in `WEB_ONLY`; if it is not, the book gets one image per slot, each showing the cards at zero.

```python
fig(counter,
    slots=[("morning", ("সকাল", "Morning")), ("evening", ("সন্ধ্যা", "Evening"))],
    items=[(("তাহলীল", "Tahlil"), "لا إله إلا الله", {"morning": 10, "evening": 10}, None),
           (("ইস্তিগফার", "Seeking forgiveness"), "", {"evening": 0}, ("বেশি বেশি", "Abundantly"))])
```

## Rules the page keeps

- The page runs in a sandboxed frame: no alert, confirm or print; `localStorage` only inside try/catch; links are plain `#hash`.
- The `.shot` rules of `style.css` are only for `shots.js`.
- `build_book.py` gives the body paragraphs next to a figure a style without widow and orphan control, on purpose.
