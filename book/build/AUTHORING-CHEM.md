# রসায়ন বইয়ের জন্য বাড়তি নিয়ম (addendum to AUTHORING.md)

Everything in `AUTHORING.md` applies (voice, file rules, boxes, infographics, figures, animation, tools).
`sample.md` shows the syntax. This page says what is different for this book.

## Content

- Chemistry is learnt by *picturing the particles, writing the formula or equation exactly, and then calculating*.
  For every topic give: an everyday picture (`concept` box) → the exact definition / rule (`formula` box titled with
  the term) → the particle-level picture (figure) → the equation(s) → worked examples → uses in daily life and
  industry → safety where relevant.
- Every worked example / "সমস্যা" the textbook solves is restated with its data and solved in an `example` box with
  a nested `sol` (**দেওয়া আছে** → **সূত্র** → হিসাব → **উত্তর** with unit); then add one or two similar ones of your
  own (title "বাড়তি উদাহরণ").
- Keep every fact consistent with the textbook: its numbers, its terms and Bengali spellings, its definitions, its
  examples. Do not add facts from outside that contradict it; where other books differ, the textbook wins.
  Extra facts beyond the textbook are allowed only if certainly correct and clearly useful — keep them few.
- Give the English term in brackets the first time: ত্বরণ (acceleration). Explain in your own words; never copy the
  textbook's sentences.
- Memory aids: a `tip` box with a mnemonic (ছন্দ / সংকেত) where a list must be memorised; a `warn` box for the
  confusions students really have; a `compare` box for every pair the exam likes to contrast.
- Textbook "কাজ" / "একক কাজ" / "দলগত কাজ" / "নিজে করো" / "অনুসন্ধান" boxes and experiments (পরীক্ষণ): explain what to do,
  what is observed and the conclusion in a `task` box (title cites the printed page).

## Formulas, equations and numbers

- Formulas and equations are math with upright symbols: `$\mathrm{H_2SO_4}$`, `$\mathrm{Ca^{2+}}$`,
  `$\mathrm{SO_4^{2-}}$`, `$\mathrm{^{35}_{17}Cl}$`,
  `$$\mathrm{2H_2(g) + O_2(g) \longrightarrow 2H_2O(l)}$$`,
  `$$\mathrm{N_2 + 3H_2} \rightleftharpoons \mathrm{2NH_3}$$`,
  conditions over the arrow: `\xrightarrow[\text{প্রভাবক}]{\Delta}`. Every equation must be BALANCED (count the
  atoms of each element and the charge on both sides) and carry state symbols where the textbook gives them.
- Electron configurations: `$\mathrm{1s^2\,2s^2\,2p^6\,3s^1}$`; shells as `2, 8, 1`.
- Quantities as math with upright units: `$22.4\,\mathrm{L}$`, `$6.023\times10^{23}$` (use the textbook's value
  of each constant and its atomic masses), `$0.1\,\mathrm{M}$`, `$25^\circ\mathrm{C}$`. Digits in math are 0-9.
- Mole and stoichiometry calculations: write the balanced equation first, the mole ratio under it, then the
  proportion in an aligned display, unit carried through. Recompute with python.
- Names: the textbook's Bengali names and spellings for elements, compounds and apparatus; IUPAC name in Latin
  letters where the textbook gives it.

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
- Chemistry figures to draw (and animate where there is an order): particle pictures of solid / liquid / gas and
  of changes of state, heating and cooling curves, diffusion, atomic models and shell diagrams (nucleus violet,
  electrons as dots on rings), dot-and-cross diagrams of ionic and covalent bonding (electron transfer / sharing
  shown step by step), a periodic-table strip with the groups or periods under discussion coloured, structural
  formulas of organic molecules (bonds as lines, atoms as text), energy-profile diagrams (exothermic / endothermic,
  activation energy), electrolytic and galvanic cells (anode / cathode, ion and electron flow as animated arrows),
  the pH scale as a colour band, laboratory apparatus set-ups (flask, burner, delivery tube, gas jar) with labels,
  industrial flow charts (blast furnace, contact process …) as card-and-arrow diagrams, hazard symbols as simple
  schematic signs.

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
