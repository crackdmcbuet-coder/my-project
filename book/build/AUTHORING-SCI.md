# বিজ্ঞান (ষষ্ঠ–অষ্টম শ্রেণি) বইগুলোর জন্য বাড়তি নিয়ম (addendum to AUTHORING.md)

Everything in `AUTHORING.md` applies (voice, file rules, boxes, infographics, figures, animation, tools).
`sample.md` shows the syntax. This page says what is different for this book.

## Readers

- These books are for children of class 6, 7 or 8 (about 11-14 years old). Write shorter sentences and friendlier
  comparisons than for the SSC books; one idea per paragraph; never assume knowledge the textbook has not given yet.
  The depth is the textbook's depth — do not pull in class 9-10 material.

## Content

- The textbook mixes life science, physical science, chemistry and earth science and is organised in **পাঠ**
  (lessons) inside each chapter. Follow its order. For every topic give: an everyday picture (`concept` box) →
  what it is (one-line definition in a `formula` box titled with the term) → the labelled figure → how it works (a
  `steps` box or an animated figure) → why it matters in daily life → how it differs from its neighbour (`compare`).
- Laws, formulas and simple calculations (speed, density, pressure, work, electric circuits …): `formula` box with a
  small table "প্রতীক | অর্থ | একক"; every worked example of the textbook restated and solved in an `example` box
  (**দেওয়া আছে** → **সূত্র** → হিসাব → **উত্তর** with unit), plus one similar example of your own.
- Keep every fact consistent with the textbook: its numbers, its terms and Bengali spellings, its definitions, its
  examples. Do not add facts from outside that contradict it; where other books differ, the textbook wins.
  Extra facts beyond the textbook are allowed only if certainly correct and clearly useful — keep them few.
- Give the English term in brackets the first time: ত্বরণ (acceleration). Explain in your own words; never copy the
  textbook's sentences.
- Memory aids: a `tip` box with a mnemonic (ছন্দ / সংকেত) where a list must be memorised; a `warn` box for the
  confusions students really have; a `compare` box for every pair the exam likes to contrast.
- Textbook "কাজ" / "একক কাজ" / "দলগত কাজ" / "নিজে করো" / "অনুসন্ধান" boxes and experiments (পরীক্ষণ): explain what to do,
  what is observed and the conclusion in a `task` box (title cites the printed page).

## Formulas and numbers

- Chemical formulas and equations use math: `$\mathrm{CO_2}$`, `$\mathrm{H_2O}$`,
  `$$\mathrm{6CO_2 + 6H_2O} \xrightarrow[\text{ক্লোরোফিল}]{\text{সূর্যালোক}} \mathrm{C_6H_{12}O_6 + 6O_2}$$` — written
  exactly as the textbook writes them, and balanced.
- Quantities as math with the unit outside in Bengali or upright inside: `$100^\circ$ সে.`, `$5\,\mathrm{m\,s^{-1}}$`,
  `$10$ মিটার`. Digits in math are 0-9. Scientific names in italics via HTML: `<i>Oryza sativa</i>`.

## Figures

- Draw clean schematic SVG — simple, recognisable shapes, not attempts at photo-realism. Never copy a textbook
  photograph; redraw the idea as a labelled diagram.
- Colour them: fill classes `fillA fillB fillC fillD fillY fillR fillN fillGray` (light blue / orange / green / violet /
  yellow / pink / tan / gray), strong fills `fillRed fillBlue fillGreen fillGold`, strokes `sA sB sC sD sR sG sN`,
  `nostroke`. For any other colour use an inline style: `style="fill:#f4a8a8;stroke:#b54848"`.
- Labels: Bengali text (`class="bn"`) placed in the left/right margin of the drawing, each joined to its part by a
  leader line (`<line … class="lead"/>`) that ends ON the part. Labels must not overlap each other or the drawing.
  Leave ~120px of margin on a side that carries labels; `width` up to 520.
- Flow diagrams / cycles: rounded cards (`<rect rx="8" class="fillA sA"/>`) joined by `arrow` lines, text inside the
  card centred (`text-anchor="middle"`), card wide enough for its text (Bengali needs about 9-10px per character at
  14px size — measure and leave slack; check the contact sheet).
- Processes and anything that happens in an order are animated (class `anim`, steps `s1…`); the step order must
  follow the real order.
- Typical figures: cells and tissues, parts of a plant / flower / leaf, organ systems, life cycles, food chains,
  the water cycle, states of matter as particles, atoms (shell diagrams), simple circuits with standard symbols,
  light rays (reflection, refraction, mirrors, lenses), forces and simple machines, the solar system, phases of the
  moon, eclipses, layers of the earth, weather and climate diagrams. Convention: oxygen-rich blood red,
  oxygen-poor blood blue, plant parts green, nucleus violet, water blue, heat red/orange.

## Questions

- The textbook ends each chapter with **অনুশীলনী** (বহুনির্বাচনি, সৃজনশীল, সংক্ষিপ্ত-উত্তর …). That section's heading is
  exactly `## অনুশীলনীর প্রশ্ন ও উত্তর` and each group gets a `###` heading (`### বহুনির্বাচনি প্রশ্ন`, `### সৃজনশীল প্রশ্ন`, …).
  Number the badges as in the textbook, restarting per group the way the textbook does.
- MCQ: options in the `q` box; in `sol` say why the right option is right (and, when instructive, why a tempting one
  is wrong), then `**উত্তর:** (গ)`. For "i, ii ও iii" types judge each statement separately.
- সৃজনশীল প্রশ্ন: restate the stem (উদ্দীপক; redraw its figure/table) and the four parts in one `q` box. Answer in
  `sol` under **(ক)** জ্ঞানমূলক: one accurate sentence · **(খ)** অনুধাবনমূলক: 3-5 sentences that explain ·
  **(গ)** প্রয়োগমূলক: tie the knowledge to the stem · **(ঘ)** উচ্চতর দক্ষতা: analyse/evaluate with a reasoned
  conclusion. Write them as a top student would in the exam.
- Numerical parts (গাণিতিক সমস্যা) are worked in full inside the `sol`: **দেওয়া আছে** (each quantity with symbol and
  unit) → **নির্ণেয়** → **সূত্র** → the substitution and arithmetic in an aligned display → **উত্তর** with unit.
  Recompute every number with python before writing it.
- সংক্ষিপ্ত-উত্তর প্রশ্ন: 2-5 sentences. রচনামূলক প্রশ্ন: a structured answer with sub-headings, a figure where the
  question asks for one, and a concluding line.
- Extra practice written by us (not from the textbook) sits under a heading that says so, e.g.
  `### নিজেকে যাচাই করো` at the end of a theory section: 4-6 quick questions (জ্ঞানমূলক / অনুধাবনমূলক) and 4-6 MCQs,
  each as `q` + `sol`, badges `ক্যু ১`, `ক্যু ২` … for short questions and `MCQ ১`, `MCQ ২` … for MCQs.
- "নিজে করো" / "প্রজেক্ট" / "কাজ" items at the end of the chapter cannot have a single right answer. Put each in a
  `task` box: what to prepare, the steps, what the student will probably observe, and what to write in the report.
