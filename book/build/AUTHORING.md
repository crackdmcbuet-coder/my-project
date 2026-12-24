# লেখার নিয়মাবলি (Authoring spec)

This book is a Bengali "all-in-one" companion to the NCTB textbook **গণিত, নবম-দশম শ্রেণি (২০২৬ শিক্ষাবর্ষ)**.
Sources live in `book/src/chNN/*.md` (files are concatenated in filename order) and are rendered to PDF by
`book/build/build.mjs` (markdown-it + KaTeX + headless Chromium). A complete working example of every construct
is in `book/build/sample.md` — read it before writing.

## 1. Voice and content

- Reader: a 14–16 year old student in Bangladesh preparing for class tests and SSC. Write in clear, friendly,
  standard Bengali (চলিত), address the reader as **তুমি**, use the imperative **করো / দেখো / লেখো**.
- Use the textbook's own terminology (মূলদ, অমূলদ, উৎপাদক, সমানুপাত, অতিভুজ, বিশেষ নির্বচন, অঙ্কন, প্রমাণ …).
  Give the English term once in brackets when the textbook does.
- **Explain, don't copy.** Never reproduce the textbook's prose. Explain each idea in your own words:
  first the intuition (an everyday picture, a tiny numeric case), then the precise definition/rule, then how it is used.
- Exercise questions are restated faithfully (same numbers, same symbols, same sub-parts, same numbering) because the
  solution needs them — keep the wording tight.
- Be complete: every definition, formula, rule, theorem and construction of the textbook section must appear.
  Do not pad: no filler sentences, no repeating the same thing twice, no motivational fluff.
- Solutions are **step by step**; never skip an algebra step a student would have to guess. State which formula/rule
  is used when it is not obvious. End with `**উত্তর:** …`, or `(প্রমাণিত)` / `(দেখানো হলো)` for proofs.
- MCQ (বহুনির্বাচনি): list the options in the question, then give a 1–4 line justification and `**উত্তর:** (গ)` etc.
- Creative questions (সৃজনশীল, with ক/খ/গ): put the stem and all parts in one `q` box, answer in one `sol` box under
  bold labels **(ক)**, **(খ)**, **(গ)**.
- Geometry theorems / riders use the textbook layout: figure → **বিশেষ নির্বচন** → **অঙ্কন** (if any) → **প্রমাণ** as
  numbered steps with the reason for each step (a two-column table `ধাপ | যথার্থতা` is the house style).
- Constructions (সম্পাদ্য): figure with construction arcs → **অঙ্কনের বিবরণ** as numbered steps → **প্রমাণ**.
- Every numeric/algebraic result must be verified (python3 with sympy is installed). Compare every final answer with the
  textbook answer key (উত্তরমালা). If they differ, re-check your work AND the question transcription first. Only if
  you are certain the key is wrong keep your answer and add one line: `(পাঠ্যবইয়ের উত্তরমালায় … দেওয়া আছে।)`.

## 2. File rules

- Markdown, UTF-8. **No `#` (h1) headings.** `##` = a section or an exercise, `###` = sub-topic, `####` = minor heading.
- An exercise heading is exactly `## অনুশীলনী ৩.১` (the build styles and indexes anything starting with অনুশীলনী).
- Keep each file under ~400 lines; split into `03a-…md`, `03b-…md` when longer (same numeric prefix, reading order).
- Numbering in headings, question numbers, step numbers: **Bengali digits** (১, ২, ৩). Everything inside math: **0–9**.
  Quantities in running text are written as math: `$5$ সেমি`, `$250$ টাকা`, `$30\%$`.

## 3. Boxes

Every box opens with `::: type optional title` and closes with a bare `:::`. Always exactly three colons, at column 0,
with a blank line before the opening line. Boxes may be nested (e.g. `sol` inside `example`, `fig` inside `sol`).

| type | use for |
|---|---|
| `goals` | once, at the very top of a chapter: what the reader will learn (bullets) |
| `concept` | the intuitive explanation of an idea ("সহজ ভাষায়") — title = the idea |
| `formula` | a rule/formula/definition/theorem statement to remember — title = its name |
| `tip` | shortcut, technique, exam tip |
| `warn` | a common mistake and how to avoid it |
| `example` | a worked example; title like `উদাহরণ ৩`; put the solution in a nested `sol` |
| `task` | solution of a textbook "কাজ" box; title like `কাজ (পাঠ্যবই পৃষ্ঠা ৪৫)`; nested `sol` |
| `q` | an exercise question; the text after `q` is the badge: `::: q ১২` or `::: q ৩ (ক)` |
| `sol` | the solution, directly after its `q` (title defaults to "সমাধান") |
| `fig` | a figure; the text after `fig` is the caption; contains one `<svg>` |
| `summary` | end-of-chapter "এক নজরে" list |

Infographic boxes (plain markdown inside; text wraps by itself, so prefer these over drawing text-heavy SVG):

| type | content you write | renders as |
|---|---|---|
| `steps` | an ordered list `1. **ধাপের নাম:** বর্ণনা` | numbered flow of connected steps (methods, algorithms, "how to solve") |
| `cards` | a bullet list, each item `- **শিরোনাম**` + a line of text | a row/grid of coloured cards (types, cases, properties) |
| `tree` | a nested bullet list, every node `**নাম**` + optional ` — বর্ণনা` | a classification tree with connectors |
| `compare` | one markdown table (first column = the feature) | a coloured comparison chart |

Use them generously wherever the material is a process, a classification, a set of cases or a comparison —
aim for at least two or three infographics per theory section and one "big picture" infographic near the start of
each chapter. Do not force one where a sentence does the job.

Every `q` must be followed by its own `sol`. One `q` per textbook question number (sub-parts (ক), (খ)… inside it),
unless the sub-parts are long independent problems — then use `::: q ৫ (ক)`, `::: q ৫ (খ)`.

## 4. Math (KaTeX)

- Inline `$…$`, display `$$…$$`. Multi-step work goes in
  `$$\begin{aligned} … &= … \\ &= … \end{aligned}$$` — one transformation per line.
- **Width:** the text column is narrow (~170 mm). Break long lines; never put a whole long derivation on one line.
  `node check.mjs` reports anything too wide — fix every report.
- Bengali words inside math only via `\text{…}` (e.g. `\text{ বর্গ সেমি}`); prefer putting words outside the `$`.
- Fractions: `\dfrac` when a fraction stands in running text or is stacked; `\frac` inside exponents/small places.
- Useful: `\therefore`, `\because`, `\Rightarrow`, `\angle`, `\triangle`, `\perp`, `\parallel`, `\cong`, `\sim`,
  `^\circ`, `\sqrt[3]{x}`, `0.\dot{3}`, `2.3\dot{4}\dot{5}`, `\mathbb{N}, \mathbb{Z}, \mathbb{Q}, \mathbb{R}`,
  `\in, \notin, \subset, \subseteq, \cup, \cap, \varnothing, \setminus`, `\log_a x`, `\sin\theta`, `\overline{x}`,
  `\sum`, `\pi`, `\times`, `\div`, `\pm`, `\neq`, `\leq`, `\geq`, `\approx`, `\ldots`, `\cdots`.
- Inside a markdown table never type a raw `|` in math — use `\mid`, `\lvert x\rvert`, `\|`.
- `%` must be escaped in math: `30\%`. `<` and `>` in math are fine.
- "L.H.S./R.H.S." → বামপক্ষ / ডানপক্ষ.

## 5. Tables

Plain markdown tables. Cells are centred by default; use `|:---|` for left-aligned columns (proof tables, long text).
Keep tables to what fits the page (≈ 8 narrow columns); split wide statistical tables into two.

## 6. Figures (inline SVG)

````
::: fig চিত্র: সমদ্বিবাহু ত্রিভুজ $ABC$
<svg viewBox="0 0 320 240" width="300">
<polygon points="160,30 60,200 260,200" class="fillA"/>
<line x1="160" y1="30" x2="160" y2="200" class="dash aux"/>
<text x="160" y="20" class="lbl" text-anchor="middle">A</text>
</svg>
:::
````

Rules:
- `<svg` at column 0 on its own line, with a `viewBox` and a `width` (≈ 220–380 for geometry, up to 560 for graphs);
  **no blank lines** between `<svg …>` and `</svg>`; always inside a `fig` box. No `<style>`, no scripts, no external refs.
- Default look (already styled): shapes are drawn with a dark 1.5px stroke and **no fill**. Add classes:
  `dash` dashed · `thin` / `thick` · `aux` blue (construction/auxiliary lines) · `hl` orange (highlight) ·
  `arc` orange thin (angle arcs, compass arcs) · `fillA` / `fillB` / `fillC` light blue / orange / green fills ·
  `dot` filled point (`<circle r="2.5" class="dot"/>`) · `axis` and `grid` for graphs.
- Text classes: `lbl` italic math letters (A, B, x, θ) · `num` upright numbers/measures · `bn` Bengali words.
  Use `text-anchor="middle|start|end"`. Keep every label inside the viewBox and clear of the lines (offset 10–16px).
- y grows downward. **Compute coordinates** (python) rather than guessing: perpendicular feet, tangent points,
  circle intersections, parallel lines, equal lengths must be geometrically true in the picture.
- Right angle: a small square `<path d="M160 188 h12 v12" class="thin"/>` oriented correctly. Equal sides: short tick
  marks. Angles: `<path d="M x1 y1 A r r 0 0 1 x2 y2" class="arc"/>`.
- Graphs: draw `grid` lines first, then `axis` lines with arrowheads, tick labels (`num`), then the curve/points.
  Histograms/ogives/polygons: label both axes in Bengali (`bn`), state the scale.
- After writing figures, render and LOOK at them: `node figs.mjs <chapter> <outDir> <filePrefix>` writes contact-sheet
  PNGs; open them with the Read tool and fix anything wrong (misplaced labels, lines that do not meet, wrong shape).

### Animated figures (web edition)

The book also ships as a web edition where figures animate; the PDF shows the finished picture. Animate a figure when
*order matters*: geometric constructions, theorem proofs (given → construction → conclusion), drawing a graph
(axes → points → curve), building a diagram layer by layer.

- Put `class="anim"` on the `<svg>`. Give elements a step class `s1`, `s2`, … `s24`: step 1 appears first, then step 2
  (about 0.8 s apart). Several elements may share a step. Elements without a step class are visible from the start.
- A step element fades in. Add `draw` **and** the attribute `pathLength="1"` to have a line / path / circle / polygon
  drawn stroke-by-stroke instead (`<circle … pathLength="1" class="draw s3 arc"/>`). Do not combine `draw` with `dash`.
- Labels get the same step as the thing they label.
- The static picture (all steps visible) must be complete and correct on its own — that is what the PDF prints.
- Optional continuous motion (a point moving on a circle, a rotating radius) may use SMIL
  `<animate>`, `<animateTransform>`, `<animateMotion>` with `repeatCount="indefinite"`; these are removed in the PDF, so
  the un-animated attributes must already show a sensible position.
- More classes for diagram-style figures: `fillD` (violet), `fillW` (white) · stroke colours `sA sB sC sD`
  (blue/orange/green/violet) · text colours `tA tB tC tD` · text `b` bold, `big`, `small` ·
  `arrow` (arrowhead at the end of a line/path), `arrow2` (both ends). Rounded cards: `<rect rx="6" class="fillA sA"/>`.
- Aim to animate most geometry figures and graphs (roughly half of all figures or more); a plain labelled triangle
  for a one-line rider does not need it.

## 7. Tools (run from `book/build/`)

```
node check.mjs 3 02          # lint chapter 3, files starting with "02": KaTeX errors, box/svg mistakes, too-wide content
node figs.mjs 3 /tmp/x 02    # contact sheets of the figures in those files
node build.mjs --only 3 --part 02 --out /tmp/x/p.pdf   # preview PDF of just those files
pdftoppm -r 60 -png /tmp/x/p.pdf /tmp/x/pg             # then Read the PNGs to see the printed pages
```

`check.mjs` must report **0 problems** for your files before you finish.
