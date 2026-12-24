# Brief: "সমাধান ও সহজ ব্যাখ্যা" pages for NCTB প্রাথমিক গণিত (Class 1–3)

We are making a companion edition of the Bangladesh NCTB primary maths textbooks. Every original
page stays untouched; right after it we insert a page titled **সমাধান ও সহজ ব্যাখ্যা** that gives,
for that page, the answer to every question / blank / exercise plus a short, easy explanation in
simple Bengali — written so a parent can read it out to a Class 1–3 child.

You write the data for one range of PDF pages into ONE text file. A build script renders it later.
Do NOT run `build.mjs` and do NOT edit any file other than your own output file (many agents work
in parallel).

## How to read the book
The PDFs have no text layer. View pages with the Read tool and its `pages` parameter, 4–6 pages at a
time (e.g. `pages: "14-18"`). When digits or small objects are hard to read or count, zoom in:
`pdftoppm -r 150 -f N -l N -png <pdf> /tmp/claude-0/s/007396964763/scratchpad/zoom/<yourname>_N`
(make the folder first) and Read the PNG. Count pictured objects carefully — recount before writing.

## Reference
Read `/home/user/my-project/briefs/math_sample.txt` first. It is a finished block for two pages of
the Class 1 book (PDF pages 69–70 of `source/math1.pdf`); imitate its style, density and tone.

## File format
One block per PDF page, in page order, blank line between blocks.

```
=== <pdf page number> | <label>
```
`label` = the page number printed at the bottom of the page, written in ASCII digits (e.g. `62`).
For pages without a printed number use a short Bengali label: `নামপত্র`, `প্রকাশনা তথ্য`,
`প্রসঙ্গ কথা`, `সূচিপত্র`, `শেষ প্রচ্ছদ` …

Line types (one entry per line):
- `T: text` — title of the page: chapter name and the topic of this page. One per page, first line.
- `E: text` — easy explanation paragraph: what this page teaches, the rule/idea in child-friendly
  words, or how a worked example on the page was done. Keep it to 1–3 sentences.
- `C: text` — small caption that repeats a section heading or instruction printed on the page
  (e.g. `C: যোগ করি`, `C: খালি ঘরে সংখ্যা লিখি`). Put it before the Q lines of that section.
- `Q: label | question | answer | explanation` — one question. EXACTLY 4 fields.
  - label: the question's number/letter as printed, in Bengali (১, ২, ক, খ …). If the book gives
    none, use `•` (or `?` for the question in the page's "?" box). Never leave it empty.
  - question: the question as printed, shortened if long (keep all numbers). Blanks as `___`, an
    empty answer box as `☐`.
  - answer: the final answer only, short (e.g. `১৩`, `৩৫ টাকা`, `বড়: ৮, ছোট: ৩`).
  - explanation: how to get it, in one short sentence or a compact working, e.g.
    `৮ + ২ = ১০, বাকি ৩ → ১৩` or `একক: ৪ + ৫ = ৯; দশক: ২ + ১ = ৩ → ৩৯`. May be left empty only
    when there is truly nothing to explain (e.g. tracing a digit).
- `N: text` — a tip, a caution, or what to do on an activity page (drawing, colouring, games,
  group work). For open tasks give a sample answer and say `নমুনা উত্তর`.
- `>>>` on its own line — page break inside one page's block (see "Length").

Rules:
- Fields are separated by exactly ` | ` (space, pipe, space). Never use the pipe character inside text.
- To force a line break inside an E or Q field write ` ↵ `.
- Lines starting with `//` are comments.
- Use Bengali digits (০–৯) everywhere in the text; only the `===` header uses ASCII digits.
- Write sums in one line: `২৩ + ৪৫ = ৬৮`. Vertical sums in the book are written the same way.

## What must be covered
- EVERY PDF page in your range gets a block, even pages with nothing to solve — for those write a
  `T:` line and one or two `E:`/`N:` lines saying what the page is and how to use it. Exception:
  PDF page 1 (the front cover) gets NO block.
- Front matter (title page, publisher page, প্রসঙ্গ কথা, সূচিপত্র): a `T:` line and a short `N:`
  summary are enough. Do not copy the long preface.
- Every numbered question, every blank, every `☐`, every "কতটি?"-type question, every exercise in
  "নিজে করি" pages: one `Q:` line each, with the correct answer and a short explanation.
- Teaching pages (worked examples, speech bubbles): `E:` lines that retell the idea simply, plus
  `Q:` lines for any question the page asks.
- Word problems: state the operation and the working, e.g. `মোট = ১২ + ৭ = ১৯টি`.
- Answers that depend on the child (their own age, measuring their desk …): say so and give a sample.
- If an answer depends on counting a picture you could not count with confidence even after
  zooming, say so in the explanation (`ছবি গুনে মিলিয়ে নাও`) instead of guessing silently.

## Accuracy
Every answer must be mathematically correct. Recompute each sum once after writing it. Read Bengali
digits carefully (৩/৬, ১/৯, ৫/৬, ৭/৯ are easy to confuse) — zoom when unsure.

## Length
The build shrinks text to fit one page, so do not overfill. Guide: about 26 short `Q:` lines (they
are laid out two per row when short) or about 14 long ones fit one part. If a page needs more, split
its block into exactly **3** parts with two `>>>` lines (the number of parts must be odd: 1 or 3).
Keep explanations short rather than splitting whenever you can.

## Before you finish
Run `python3 /home/user/my-project/tools/check_data.py <your file> <first pdf page> <last pdf page>`
(if your range starts at PDF page 1, pass 2 as the first page) and fix everything it reports.

Final reply: the file path, the list of PDF pages with their labels, and a short list of anything
you were unsure about (page + what).
