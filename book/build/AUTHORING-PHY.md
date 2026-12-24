# পদার্থবিজ্ঞান বইয়ের জন্য বাড়তি নিয়ম (addendum to AUTHORING.md)

Everything in `AUTHORING.md` applies (voice, file rules, boxes, infographics, figures, animation, tools).
`sample.md` shows the syntax. This page says what is different for this book.

## Content

- Physics is learnt by *seeing the idea, stating the law exactly, and then using it on numbers*. For every topic give:
  an everyday picture (`concept` box) → the exact definition or law (`formula` box titled with its name) → the
  formula with a small table "প্রতীক | অর্থ | একক (SI)" for every symbol → where it comes from (the derivation, step by
  step, whenever the textbook derives it) → worked examples → where it shows up in real life.
- Every worked example of the textbook ("গাণিতিক উদাহরণ" / "উদাহরণ") is restated with the textbook's data and solved in
  an `example` box (title "উদাহরণ ২.৩ (পাঠ্যবই পৃষ্ঠা ৪১)") with a nested `sol`: **দেওয়া আছে** → **নির্ণেয়** → **সূত্র** →
  হিসাব → **উত্তর** with unit. After the textbook's examples add one or two similar ones of your own
  (title "বাড়তি উদাহরণ").
- Keep every fact consistent with the textbook: its numbers, its terms and Bengali spellings, its definitions, its
  examples. Do not add facts from outside that contradict it; where other books differ, the textbook wins.
  Extra facts beyond the textbook are allowed only if certainly correct and clearly useful — keep them few.
- Give the English term in brackets the first time: ত্বরণ (acceleration). Explain in your own words; never copy the
  textbook's sentences.
- Memory aids: a `tip` box with a mnemonic (ছন্দ / সংকেত) where a list must be memorised; a `warn` box for the
  confusions students really have; a `compare` box for every pair the exam likes to contrast.
- Textbook "কাজ" / "একক কাজ" / "দলগত কাজ" / "নিজে করো" / "অনুসন্ধান" boxes and experiments (পরীক্ষণ): explain what to do,
  what is observed and the conclusion in a `task` box (title cites the printed page).

## Symbols, units and numbers

- Quantities, symbols and units are math, with upright units and a thin space: `$v = 20\,\mathrm{m\,s^{-1}}$`,
  `$g = 9.8\,\mathrm{m\,s^{-2}}$`, `$R = 5\,\Omega$`, `$3\times10^8\,\mathrm{m\,s^{-1}}$`, `$30^\circ$`.
  Use the unit style the textbook uses (it writes `ms⁻¹`, `kg m⁻³`, `J`, `W`, `Pa` …). Digits in math are 0-9.
- Vectors as the textbook writes them (`$\vec{F}$`). Keep the textbook's sign conventions (mirrors, lenses) and
  its value of constants (`$g$`, speed of light, specific heats …).
- Multi-step calculations go in an aligned display, one operation per line, the unit carried through; state the
  final answer in a sentence. Significant figures as in the textbook's own answers.
- Chemical or nuclear equations: `$\mathrm{^{238}_{92}U \to {}^{234}_{90}Th + {}^{4}_{2}He}$`.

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
- Physics figures to draw (and usually animate): motion diagrams and distance–time / velocity–time graphs (axes
  with `axis`, ticks and units; plot built up point by point), free-body force diagrams (arrows from the body,
  length ∝ magnitude), simple machines, pressure in liquids, wave shapes (wavelength, amplitude marked), ray
  diagrams for mirrors and lenses (principal axis, F, C/2F, the two standard rays drawn in order, image marked;
  real rays solid, virtual rays `dash`), refraction and total internal reflection, electric circuits with the
  standard symbols (cell, resistor, lamp, ammeter in series, voltmeter in parallel, switch), field lines, electric
  motor / generator / transformer schematics, atom and decay schematics.
- A graph or ray diagram must be numerically right: compute the coordinates (python) instead of guessing them.

## Questions

- The textbook ends each chapter with **নমুনা প্রশ্ন** (বহুনির্বাচনি, সৃজনশীল, সংক্ষিপ্ত-উত্তর …). That section's heading is
  exactly `## নমুনা প্রশ্ন ও উত্তর` and each group gets a `###` heading (`### বহুনির্বাচনি প্রশ্ন`, `### সৃজনশীল প্রশ্ন`, …).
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
