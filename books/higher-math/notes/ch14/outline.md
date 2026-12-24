# অধ্যায় ১৪ «সম্ভাবনা (Probability)» — outline

Chapter proper: PDF 311-320 (printed ৩০৬-৩১৫). PDF 321-332 is NOT chapter text: it is the book's answer key
«অনুশীলনীর উত্তর» for all chapters (অনুশীলনী ১৪ entries on PDF 331-332, transcribed in answers.md).
All pages 311-332 were read. There are no উপপাদ্য, অনুসিদ্ধান্ত or সম্পাদ্য in this chapter.
Printed page = PDF page − 5.

Layout: theory PDF 311-317 → «অনুশীলনী ১৪» (10 questions, PDF 318-319) → «নমুনা প্রশ্ন» (6 questions, own numbering
১-৬, PDF 319-320).

## (a) THEORY

### PDF 311 — chapter opening
- Title: অধ্যায় ১৪, সম্ভাবনা (Probability).
- Intro paragraph: everyday use of the word (SSC pass chance, Asia Cup, temperature, rain); probability is talked about
  only where there is uncertainty; the chapter gives it a numerical value; নিশ্চিত, অসম্ভব, সম্ভাব্য ঘটনা.
- Learning outcomes (৫টি): (1) explain the idea of probability; (2) describe নিশ্চিত ঘটনা, অসম্ভব ঘটনা and সম্ভাব্য ঘটনা with
  daily examples; (3) describe the possible outcomes when the same event is repeated; (4) find probability when the same
  event is repeated; (5) solve simple, real-life probability problems.
- Heading **«সম্ভাবনার সাথে জড়িত কিছু ধারণা»**
  - Definition: **দৈব পরীক্ষা (Random Experiment)** — all possible outcomes known in advance, but the outcome of a
    particular trial cannot be told with certainty; example: tossing a coin.
  - Definition: **ঘটনা (Event)** — an outcome or a collection of outcomes; example: getting 3 on a die; getting an even number.
  - Definition: **সমসম্ভাব্য ঘটনাবলী (Equally Likely Events)** — starts here, ends on PDF 312; example: head/tail of an
    unbiased (নিরপেক্ষ) coin.

### PDF 312
- Definition: **পরস্পর বিচ্ছিন্ন ঘটনাবলি (Mutually Exclusive Events)** — if one happens the other(s) cannot; example: head
  and tail of one coin cannot come together.
- Definition: **অনুকূল ফলাফল (Favourable Outcomes)** — outcomes in favour of an event; example: odd number on a die has 3.
- Definition: **নমুনাক্ষেত্র (Sample Space) ও নমুনা বিন্দু (Sample Point)** — set of all possible outcomes, written $S$;
  one coin $S=\{H,T\}$; two coins together $S=\{HH,HT,TH,TT\}$; each element is a sample point.
- Heading **«যুক্তিভিত্তিক সম্ভাবনা নির্ণয়»**
  - **উদাহরণ ১** — unbiased die, probability of 5; answer $\dfrac16$; notation $P(5)=\dfrac16$ is introduced here.
  - **উদাহরণ ২** — unbiased die, probability of an even number; answer $P(\text{জোড়সংখ্যা})=\dfrac36$ (left unreduced).

### PDF 313
- **Formula / definition of probability:**
  কোনো ঘটনা ঘটার সম্ভাবনা $=\dfrac{\text{উক্ত ঘটনার অনুকূল ফলাফল}}{\text{সমগ্র সম্ভাব্য ফলাফল}}$.
- **Range rule:** favourable outcomes are at least $0$ and at most $n$ (all outcomes) ⇒ the probability lies from $0$ to $1$.
- Sub-heading **«দুইটি বিশেষ ধরনের ঘটনা»**
  - **নিশ্চিত ঘটনা** — must happen; probability $1$. Examples: sun rises in the east tomorrow; sun sets in the west today;
    sun not seen at night; $H$ or $T$ on a coin; even or odd on a die.
  - **অসম্ভব ঘটনা** — can never happen; probability $0$. Examples: sun rises in the west / sets in the east; sun seen at
    night; getting 7 on a die.
- **উদাহরণ ৩** — bag with 4 red, 5 white, 6 black balls, one ball at random; (ক) red $P(R)=\dfrac{4}{15}$,
  (খ) white $P(W)=\dfrac{5}{15}=\dfrac13$, (গ) black $P(B)=\dfrac{6}{15}=\dfrac25$.

### PDF 314
- **কাজ box** (2 parts, 4 items each):
  - ক) unbiased die: (i) getting 4 (ii) odd number (iii) 4 or more than 4 (iv) a number less than 5.
  - খ) bag with 6 black, 5 red, 8 white marbles of the same kind, one drawn at random: (i) red (ii) black (iii) white (iv) not black.
- Heading **«তথ্যভিত্তিক সম্ভাবনা নির্ণয়»**
  - Why needed: outcomes are not always equally likely / cannot always be counted; forecasts such as rain $30\%$,
    Brazil winning the World Cup $40\%$, Bangladesh winning the Asia Cup $60\%$ come from past statistics.
  - **আপেক্ষিক গণসংখ্যা (relative frequency):** coin tossed $1000$ times, $523$ heads → $\dfrac{523}{1000}=0.523$;
    $2000$ times, $1030$ heads → $\dfrac{1030}{2000}=0.515$; as the experiment is repeated more, the relative frequency
    approaches the probability of head in one toss — this is তথ্যভিত্তিক সম্ভাবনা.
  - **উদাহরণ ৪** — rain on 21 days of July in Dhaka; probability of rain on 8 July $=\dfrac{21}{31}$.
  - **উদাহরণ ৫** — survey: প্রথম আলো 65, ভোরের কাগজ 40, জনকণ্ঠ 45, যুগান্তর 52 (total $202$); P(reads যুগান্তর) $=\dfrac{52}{202}$
    (unreduced in the book; $=\dfrac{26}{101}$); continues on PDF 315.

### PDF 315
- উদাহরণ ৫ (end) — P(does not read প্রথম আলো) $=\dfrac{202-65}{202}=\dfrac{137}{202}$.
- **কাজ box** — university first-year admissions: অর্থনীতি 284, ইতিহাস 106, সমাজবিজ্ঞান 253, ইংরেজি 169; one student at
  random; probability that the student is NOT from সমাজবিজ্ঞান.
- Heading **«নমুনাক্ষেত্র এবং Probability Tree দ্বারা সম্ভাবনা নির্ণয়»**
  - Idea: sample spaces can be large; counting sample points by hand is slow and error-prone; a probability tree builds
    the sample space and gives the probabilities.
  - **উদাহরণ ৬** — two unbiased coins tossed once together: tree (প্রথম মুদ্রার পিঠ → দ্বিতীয় মুদ্রার পিঠ), sample space
    $\{HH,HT,TH,TT\}$, each point $\dfrac14$; $P(HT)=\dfrac14$. FIGURE: 2-level tree.
  - **উদাহরণ ৭** (statement starts) — three coins tossed once.

### PDF 316
- **উদাহরণ ৭** — three unbiased coins: tree of 3 levels, sample space
  $\{HHH,HHT,HTH,HTT,THH,THT,TTH,TTT\}$ (8 points, each $\dfrac18$); (ক) exactly one tail $P(1T)=\dfrac38$
  (favourable $\{THH,HHT,HTH\}$); (খ) all three heads $P(HHH)=\dfrac18$; (গ) at least one tail $=\dfrac78$. FIGURE: 3-level tree.
- **উদাহরণ ৮** (statement + first lines) — one unbiased die and one coin tossed once.

### PDF 317
- **উদাহরণ ৮** — tree: ছক্কা (6 branches 1-6) → মুদ্রা ($H$/$T$); sample space
  $\{1H,1T,2H,2T,3H,3T,4H,4T,5H,5T,6H,6T\}$, 12 points; $P(5H)=\dfrac{1}{12}$. FIGURE: 6×2 tree.
- **উদাহরণ ৯** — Dhaka→Khulna by bus with probability $\dfrac25$, Khulna→Rajshahi by train with probability $\dfrac58$;
  tree with probabilities written on the branches (বাসে $\frac25$ / বাসে নয় $\frac35$; ট্রেনে $\frac58$ / ট্রেনে নয় $\frac38$);
  $P[\text{খুলনা বাস, রাজশাহী ট্রেনে নয়}]=\dfrac25\times\dfrac38=\dfrac{6}{40}=\dfrac{3}{20}$. This is the only place the
  "multiply along the branches" rule appears — it is used without being stated as a rule. FIGURE: weighted tree.
- **কাজ box** (2 parts):
  - ক) with a probability tree write all outcomes of three coin tosses and the sample space; from it find the probability
    of (i) the same result on all 3 tosses (ii) at least $2T$ (iii) at most $2T$.
  - খ) draw the probability tree for tossing 1 die and 2 coins.

## (b) EXERCISES

### অনুশীলনী ১৪ — PDF 318-319 — 10 questions (১-১০)

| Q | Type | Description | Sub-parts | PDF | Key |
|---|---|---|---|---|---|
| ১ | short / word problem | 30 tickets numbered 1-30: even; divisible by 4; less than 4; greater than 22 | 4 (ক-ঘ) | 318 | yes |
| ২ | word problem | lottery, 570 tickets sold, Rahim has 15: first prize | 1 | 318 | yes |
| ৩ | word problem (data-based) | babies: low weight 155, normal 386, overweight 98; P(overweight) | 1 | 318 | yes |
| ৪ | word problem with table | factory staff by job type (157, 52, 1473, 215): three probabilities | 3 (ক-গ) | 318 | yes |
| ৫ | word problem with table | 2000 drivers, traffic-law violations (1910, 46, 18, 12, 9, 5) | 2 (ক-খ) | 318 | yes |
| ৬ | drawing | probability tree for 1 coin and 1 die | 1 | 318 | no |
| ৭ | table completion | coin tossed 1, 2, 3 times: all outcomes and 5 probabilities | 1 (table: 3 rows, 5 probabilities) | 319 | no |
| ৮ | word problem + tree | Dhaka→Rajshahi train $\frac59$, Rajshahi→Dinajpur bus $\frac27$ | 2 (ক-খ) | 319 | yes |
| ৯ | word problem + tree | Dhaka→Chattogram (train/bus/plane), →Cox's Bazar (bus/car) | 1 | 319 | yes |
| ১০ | creative (ক-খ-গ) | two-taka coin tossed 4 times, sides $L$ and $C$ | 3 (ক-গ) | 319 | no |

Exact data:
- **১.** ৩০টি টিকিটে $1$ থেকে $30$ পর্যন্ত ক্রমিক নম্বর; একটি টিকিট দৈবভাবে নেওয়া হলো; ক্রমিক নম্বর ক) জোড় সংখ্যা খ) $4$ দ্বারা বিভাজ্য
  গ) $4$ এর চেয়ে ছোটো ঘ) $22$ এর চেয়ে বড়ো হওয়ার সম্ভাবনা।
- **৪.** table «শ্রেণিকরণ | সংখ্যা»: ব্যবস্থাপনায় 157; পরিদর্শক হিসেবে 52; উৎপাদন কাজে 1473; অফিসিয়াল কাজে 215. ক) ব্যবস্থাপনায়
  নিয়োজিত; খ) ব্যবস্থাপনায় অথবা উৎপাদন কাজে নিয়োজিত; গ) উৎপাদন কাজে নিয়োজিত নয়।
- **৫.** table «ট্রাফিক আইন ভঙ্গের সংখ্যা | ড্রাইভারের সংখ্যা»: 0 → 1910; 1 → 46; 2 → 18; 3 → 12; 4 → 9; 4 এর অধিক → 5
  (sum 2000). ক) breaks the law exactly 1 time; খ) more than 4 times.
- **৭.** table columns «মুদ্রা নিক্ষেপ | সকল সম্ভাব্য ফলাফল | সম্ভাবনা»; rows: একবার মুদ্রা নিক্ষেপ → $P(T)=$; দুইবার মুদ্রা নিক্ষেপ →
  $P(1H)=$, $P(HT)=$; তিনবার মুদ্রা নিক্ষেপ → $P(HHT)=$, $P(2H)=$. ($P(1H)$, $P(2H)$ = exactly one / exactly two heads,
  matching the book's $P(1T)$ = "কেবল একটা টেল" in উদাহরণ ৭.)
- **৮.** ক) not by train to Rajshahi AND by bus to Dinajpur; খ) by train to Rajshahi but NOT by bus to Dinajpur.
- **৯.** Dhaka→Chattogram: train $\dfrac29$, bus $\dfrac37$, plane $\dfrac19$; Chattogram→Cox's Bazar: bus $\dfrac25$,
  car $\dfrac37$. Find P(train to Chattogram and bus to Cox's Bazar).
- **১০.** stem: একটি দুই টাকার মুদ্রা চার বার নিক্ষেপ করা হলো (শাপলার পিঠ $L$, প্রাথমিক শিক্ষার শিশুর পিঠ $C$). ক) if tossed twice
  instead of four times: probability of «একটি $L$ আসার» and of «একটি $C$ না আসার»; খ) draw the probability tree of the
  possible events and write the sample space (4 tosses, 16 points); গ) show that $n$ tosses give $2^n$ events.

### নমুনা প্রশ্ন — PDF 319-320 — 6 questions (numbering restarts at ১), no printed answers

Printed sub-headings: «বহুনির্বাচনি প্রশ্ন» (১-৪), «সৃজনশীল প্রশ্ন» (৫), «সংক্ষিপ্ত-উত্তর প্রশ্ন» (৬).

| Q | Type | Description | Sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | die: probability of 3; options ক) $\frac16$ খ) $\frac13$ গ) $\frac23$ ঘ) $\frac12$ | 1 | 319 |
| ২ | MCQ (i-ii-iii type) | two coins: (i) at most one $H$ $=0.75$ (ii) at least one $H$ $=0.75$ (iii) HH is a sample point; options ক) $i, ii$ খ) $i, iii$ গ) $ii, iii$ ঘ) $i, ii, iii$ | 1 | 319-320 |
| ৩ | MCQ (shared stem) | bag: blue 12, white 16, black 20; P(blue); options ক) $\frac{1}{16}$ খ) $\frac{1}{12}$ গ) $\frac18$ ঘ) $\frac14$ | 1 | 320 |
| ৪ | MCQ (shared stem) | same bag; P(not white); options ক) $\frac13$ খ) $\frac23$ গ) $\frac{1}{16}$ ঘ) $\frac{1}{48}$ | 1 | 320 |
| ৫ | creative (ক-খ-গ) | basket: 8 red, 10 white, 7 black marbles; (ক) prove $0\le P(A)\le1$; (খ) (১) red, (২) not white; (গ) four marbles one by one without replacement, all white | 3 | 320 |
| ৬ | short answer | (ক) die: even or divisible by three; (খ) coin tossed 3 times: at most $2T$; (গ) die + coin: 5 and $H$; (ঘ) 20 tickets 1-20: number is a factor (গুণনীয়ক) of 20 | 4 (ক-ঘ) | 320 |

Shared stem for ৩ and ৪ (PDF 320): «নিচের তথ্য থেকে ৩ ও ৪ নম্বর প্রশ্নের উত্তর দাও: একটি থলিতে নীল বল 12টি, সাদা বল 16টি এবং কালো
বল 20টি আছে। দৈবভাবে একটা বল নেওয়া হলো।»

## Notes for writers

- Printed answers: see answers.md (key on PDF 331-332 covers অনুশীলনী ১৪ Q১-৫, ৮, ৯ only).
- Key prints Q১(গ) as $\dfrac{3}{30}$ (unreduced); give $\dfrac{3}{30}=\dfrac{1}{10}$.
- Q৯: the given probabilities do not add up to $1$ ($\frac29+\frac37+\frac19=\frac{16}{21}$; $\frac25+\frac37=\frac{29}{35}$),
  so the tree needs an "অন্য উপায়ে" branch ($\frac{5}{21}$ and $\frac{6}{35}$) or must say that only the given branches
  are drawn. The asked answer $\frac29\times\frac25=\frac{4}{45}$ does not depend on this.
- Q১০(ক) wording is ambiguous («একটি $C$ না আসার সম্ভাবনা»): exactly one $L$ → $\frac12$; "not exactly one $C$" → $\frac12$;
  "no $C$ at all" → $\frac14$. State the interpretation.
- Misprints: PDF 316 «ক্ষ) কেবল একটা টেল» should be «ক)»; PDF 318 Q১ «একটি টিকিটে দৈবভাবে নেওয়া হলো» should be «একটি টিকিট».
- উদাহরণ ৯ and Q৮, Q৯, নমুনা ৫(গ) need the product rule along tree branches; the book never states it as a formula, so
  the theory part on trees must explain it (and নমুনা ৫(গ) uses it with changing fractions — without replacement).
- Figures: every probability tree (উদাহরণ ৬, ৭, ৮, ৯; কাজ PDF 317 ক and খ — 24 leaves; Q৬ — 12 leaves; Q৭; Q৮; Q৯;
  Q১০(খ) — 16 leaves; নমুনা ৬(খ), ৬(গ)) must be redrawn; they are ideal animated figures (level by level). The 16- and
  24-leaf trees need a wide viewBox (width up to 560) and small leaf labels.
