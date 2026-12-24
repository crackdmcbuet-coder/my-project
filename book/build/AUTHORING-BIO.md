# জীববিজ্ঞান বইয়ের জন্য বাড়তি নিয়ম (addendum to AUTHORING.md)

Everything in `AUTHORING.md` applies (voice, file rules, boxes, infographics, figures, animation, tools).
`sample.md` shows the syntax. This page says what is different for the biology book.

## Content

- Biology is learnt by *understanding a structure or a process and then recalling it accurately*. For every topic give:
  what it is (one-line definition in a `formula` box titled with the term) → where it is / what it is made of
  (labelled figure) → how it works (a `steps` box or an animated figure for a process) → why it matters →
  how it differs from its neighbour (a `compare` box).
- Keep every fact consistent with the textbook: its numbers, its terms and Bengali spellings, its classification, its
  examples. Do not add facts from outside that contradict it; where modern usage differs, the textbook wins.
  Extra facts beyond the textbook are allowed only if certainly correct and clearly useful — keep them few.
- Give the English term in brackets the first time: কোষপ্রাচীর (cell wall). Scientific names in italics with Latin
  letters via HTML: `<i>Oryza sativa</i>`.
- Memory aids: add a `tip` box with a mnemonic (ছন্দ / সংকেত) where a list must be memorised.
- Common confusions (mitosis vs meiosis, artery vs vein, xylem vs phloem, DNA vs RNA …) get a `compare` box and a
  `warn` box.
- Textbook "কাজ" / "একক কাজ" / "দলগত কাজ" and practical experiments (পরীক্ষণ): explain what to do and what is observed,
  with the conclusion, in a `task` box (title cites the printed page).

## Chemistry and numbers

- Chemical formulas and equations use math: `$\mathrm{CO_2}$`, `$\mathrm{C_6H_{12}O_6}$`,
  `$$\mathrm{6CO_2 + 12H_2O} \xrightarrow[\text{ক্লোরোফিল}]{\text{আলো}} \mathrm{C_6H_{12}O_6 + 6O_2 + 6H_2O}$$`.
- Quantities as math with Bengali units outside: `$37^\circ$ সে.`, `$120/80$ মিমি পারদ`. Digits in math are 0-9.

## Figures

- Biology needs many labelled diagrams: cells and organelles, tissues, organs and organ systems, life cycles, cycles
  of matter, crosses in genetics, food chains and webs. Draw them as clean schematic SVG — simple, recognisable
  shapes (ellipses, rounded paths, tubes, layers), not attempts at photo-realism.
- Colour them: fill classes `fillA fillB fillC fillD fillY fillR fillN fillGray` (light blue / orange / green / violet /
  yellow / pink / tan / gray), strong fills `fillRed fillBlue fillGreen fillGold`, strokes `sA sB sC sD sR sG sN`,
  `nostroke`. For any other colour use an inline style: `style="fill:#f4a8a8;stroke:#b54848"`.
  Convention: oxygen-rich blood red, oxygen-poor blood blue, chlorophyll/plant parts green, nucleus violet.
- Labels: Bengali text (`class="bn"`) placed in the left/right margin of the drawing, each joined to its part by a
  leader line (`<line … class="lead"/>`) that ends ON the part. Labels must not overlap each other or the drawing.
  Leave ~120px of margin on a side that carries labels; `width` up to 520.
- Processes are animated (class `anim`, steps `s1…`): cell-division phases, osmosis/diffusion, photosynthesis and
  respiration flow, digestion path, blood circulation, breathing, urine formation, reflex arc, pollination and
  fertilisation, DNA replication, genetic crosses filling a Punnett square, energy flow in a food chain. Step order
  must follow the real order of the process.
- Flow diagrams / cycles: rounded cards (`<rect rx="8" class="fillA sA"/>`) joined by `arrow` lines, text inside the
  card centred (`text-anchor="middle"`), card wide enough for its text (Bengali needs about 9-10px per character at
  14px size — measure and leave slack; check the contact sheet).
- Genetics crosses: use a markdown table for the Punnett square (or an SVG grid), genotypes as math `$Tt$`.

## Questions

- The textbook ends each chapter with **নমুনা প্রশ্ন** (বহুনির্বাচনি, সৃজনশীল, সংক্ষিপ্ত উত্তর, রচনামূলক …). That section's
  heading is exactly `## নমুনা প্রশ্ন ও উত্তর` and each group gets a `###` heading (`### বহুনির্বাচনি প্রশ্ন`, …).
  Number the badges as in the textbook, restarting per group the way the textbook does.
- MCQ: options in the `q` box; in `sol` say why the right option is right (and, when instructive, why a tempting one
  is wrong), then `**উত্তর:** (গ)`.
- সৃজনশীল প্রশ্ন: restate the stem (উদ্দীপক; redraw its figure/table) and the four parts in one `q` box. Answer in
  `sol` under **(ক)** জ্ঞানমূলক: one accurate sentence · **(খ)** অনুধাবনমূলক: 3-5 sentences that explain ·
  **(গ)** প্রয়োগমূলক: tie the knowledge to the stem, about 10-12 lines · **(ঘ)** উচ্চতর দক্ষতা: analyse/evaluate with a
  reasoned conclusion, about 12-15 lines. Write them as a top student would in the SSC exam.
- সংক্ষিপ্ত উত্তর প্রশ্ন: 2-5 sentences. রচনামূলক প্রশ্ন: a structured answer with sub-headings, a figure where the
  question asks for one, and a concluding line.
- Extra practice written by us (not from the textbook) sits under a heading that says so, e.g.
  `### নিজেকে যাচাই করো` at the end of a theory section: 4-6 quick questions (জ্ঞানমূলক / অনুধাবনমূলক) and 4-6 MCQs,
  each as `q` + `sol`, badges `ক্যু ১`, `ক্যু ২` … for short questions and `MCQ ১`, `MCQ ২` … for MCQs.
