# Brief: "উচ্চারণ ও অর্থ" pages for NCTB English for Today, Class Three

We are making a companion edition of the Bangladesh NCTB textbook "English for Today, Class Three".
Every original page stays untouched; right after it we insert a page that lists EVERY piece of
English text on that page with (a) its pronunciation written in Bengali script and (b) its Bengali
meaning. The same job is finished for Class One and Class Two — their data files are your reference.

You write the data for one range of PDF pages of `/home/user/my-project/source/english3.pdf` into
ONE text file. A build script renders it later. Do NOT run `build.mjs` and do NOT edit any file other
than your own output file (many agents work in parallel).

## How to read the book
The PDF has no usable text layer. View pages with the Read tool and its `pages` parameter, 5–8 pages
at a time. If small print is hard to read, zoom:
`pdftoppm -r 150 -f N -l N -png <pdf> /tmp/claude-0/s/007396964763/scratchpad/zoom/<yourname>_N`
(make the folder first) and Read the PNG.

## Reference (read first, imitate exactly)
- `/home/user/my-project/data2/06_pages_077_092.txt` — Class Two lesson pages (reading texts,
  questions with answers, unit opening pages).
- `/home/user/my-project/data2/02_pages_013_028.txt` — more lesson pages.
- Only if your range starts at PDF page 1: `/home/user/my-project/data2/01_pages_001_012.txt`
  (cover, title page, publisher page, preface, contents).

## File format
One block per PDF page, in page order, blank line between blocks.

```
=== <pdf page number> | <label>
```
`label` = the printed book page number from the bottom of the page (ASCII digits), or a short Bengali
label when none is printed: `প্রচ্ছদ ও নামপত্র`, `প্রকাশনা তথ্য`, `Preface (ভূমিকা)`,
`Contents (সূচিপত্র)`, `শেষ প্রচ্ছদ` …

Line types (one entry per line):
- `H: English | উচ্চারণ | অর্থ` — the page's lesson header, e.g.
  `H: Lesson 3 : How Are You? (1) — Unit 1 | লেসন থ্রি : হাউ আর ইউ? (ওয়ান) — ইউনিট ওয়ান | পাঠ ৩ : তুমি কেমন আছ? (১) — অধ্যায় ১`
  On a page that opens a unit, keep this normal lesson header and add one line right after it:
  `I: UNIT 8 — My Family, Friends and I | ইউনিট এইট — মাই ফ্যামিলি, ফ্রেন্ডস অ্যান্ড আই | অধ্যায় ৮ — আমার পরিবার, বন্ধুরা ও আমি`
- `S: A | English instruction | উচ্চারণ | অর্থ` — an activity instruction with its letter.
- `I: English | উচ্চারণ | অর্থ` — one table row: a sentence of a reading text, rhyme line, speech
  bubble, dialogue line, question, list entry. Reading passages: one `I:` line per sentence.
- `W: English | উচ্চারণ | অর্থ` — a small word card (single words, vocabulary).
- `P: English | উচ্চারণ | অর্থ` — a long sentence (stacked layout); use for preface-type prose.
- `N: Bengali note` — answers to questions / blanks / matching / true-false, or what a task asks.
- `C: Bengali caption` — caption before a group of W cards: `C: শব্দে শব্দে`,
  `C: ছবিতে যা যা দেখা যায়`.
- `>>>` on its own line — page break inside one page's block.

Rules:
- Fields separated by exactly ` | ` (space, pipe, space); never a pipe inside text. H/I/W/P need
  exactly 3 fields, S exactly 4, N and C exactly 1. No empty fields.
- Lines starting with `//` are comments.

## Content rules
- Transcribe the English EXACTLY as printed (spelling, capitals, punctuation), including misprints
  (add an `N:` line giving the correct form). Include everything: header, every instruction, every
  text/dialogue/rhyme line, every bubble, every table word, picture labels, "(Continue...)".
- Speaker of a bubble may be tagged at the END of the English field in Bengali parentheses, e.g.
  `Good morning. (শিক্ষক)` — only when obvious.
- Blanks: keep the blanks in the English and show the answer, or give answers in an `N:` line.
  Comprehension questions: `I:` lines for the questions, then one `N:` line with the answers
  (English answer + Bengali meaning). Answers you inferred yourself: mark `সম্ভাব্য` / `নমুনা উত্তর`.
- End most pages with `C: শব্দে শব্দে` plus `W:` cards for the new/important words of that page.
- Pronunciation = how the English is spoken, written in Bengali letters, standard Bangladeshi
  style: the→দ্য (দি before a vowel sound), a→আ, an→অ্যান, and→অ্যান্ড, are→আর, you→ইউ, your→ইয়োর,
  of→অব, with→উইথ, this→দিস, that→দ্যাট, what→হোয়াট, where→হোয়্যার, who→হু, is→ইজ, it→ইট, my→মাই,
  animal→অ্যানিম্যাল; numbers ওয়ান টু থ্রি …; letter names এ বি সি …. Years as spoken.
  Use the Bengali danda `।` for a full stop in the উচ্চারণ and অর্থ fields; keep ? and !.
- Meaning = natural, simple, correct Bengali (তুমি-form for instructions: দেখো, শোনো, বলো, লেখো).
  Person names in normal Bengali spelling.
- A page printed only in Bengali: one `N:` line saying what it is, plus W cards for any English
  words on it. A blank page: the `===` header and one `N:` line.
- PDF page 1 (front cover) gets NO block; fold its text into the block for PDF page 2 and end that
  block with the same closing `N:` note as the Class Two file. EVERY other page gets a block.
- Never invent text that is not on the page.

## Length
The build shrinks text to fit one page, so do not overfill. If one page's block is longer than about
32 lines, split it into exactly **3** parts with two `>>>` lines (5 parts for very long prose such
as the preface). The number of parts must be odd.

## Before you finish
Run `python3 /home/user/my-project/tools/check_data.py <your file> <first pdf page> <last pdf page>`
(if your range starts at PDF page 1, pass 2 as the first page) and fix everything it reports.

Final reply: the file path, the list of PDF pages with their labels, and a short list of anything
you were unsure about (page + what).
