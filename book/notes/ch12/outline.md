# অধ্যায় ১২ — দুই চলকবিশিষ্ট সরল সহসমীকরণ (Simple Simultaneous Equations in Two Variables) — OUTLINE

PDF pages 229–253 (printed ২২৪–২৪৮; printed = PDF − 5). Chapter 13 starts on PDF 254.
Structure: theory A (consistency) → অনুশীলনী ১২.১ → theory B (substitution, elimination, cross-multiplication) →
অনুশীলনী ১২.২ → theory C (graphical method) → অনুশীলনী ১২.৩ → theory D (word problems) → অনুশীলনী ১২.৪ → নমুনা প্রশ্ন.
No theorems (উপপাদ্য), corollaries or constructions (সম্পাদ্য) in this chapter. 15 worked examples, 5 কাজ boxes.
Answer key: PDF 357–358 (see `answers.md` in this directory).

| block | PDF pages |
|---|---|
| Chapter opener + learning goals | 229 |
| সরল সহসমীকরণ (idea of a common solution) | 229–230 |
| দুই চলকবিশিষ্ট সরল সহসমীকরণের সমাধান যোগ্যতা | 230–233 |
| **অনুশীলনী ১২.১** (10 questions) | 233 (bottom) – 234 (top) |
| সরল সহসমীকরণের সমাধান: প্রতিস্থাপন ও অপনয়ন | 234–236 (top) |
| আড়গুণন পদ্ধতি | 236–240 |
| **অনুশীলনী ১২.২** (15 questions) | 241 (top half) |
| লৈখিক পদ্ধতি (Graphical Method) | 241 (bottom half) – 247 |
| **অনুশীলনী ১২.৩** (10 questions) | 247 (bottom) |
| বাস্তবভিত্তিক সমস্যার সহসমীকরণ গঠন ও সমাধান | 248–251 (top) |
| **অনুশীলনী ১২.৪** (16 questions) | 251–252 |
| **নমুনা প্রশ্ন** (6 questions, numbering restarts at ১) | 252 (bottom) – 253 |

---

## (a) THEORY

### A. Chapter opener — PDF 229
- Title: অধ্যায় ১২, দুই চলকবিশিষ্ট সরল সহসমীকরণ (Simple Simultaneous Equations in Two Variables).
- Intro: class 6–7 simple equations in one variable; class 8 simultaneous equations by substitution, elimination and
  graphs, plus forming equations from real problems; this chapter extends it with a new method.
- Learning goals (5 bullets): (1) test the consistency (সঙ্গতি) of two simple simultaneous equations in two variables;
  (2) test the mutual dependence (পরস্পর নির্ভরশীলতা) of two such equations; (3) explain the cross-multiplication method
  (আড়গুণন পদ্ধতি); (4) form and solve simultaneous equations for real-life problems; (5) solve simultaneous equations
  with graphs (লেখচিত্র).

### B. সরল সহসমীকরণ — PDF 229–230
- Definition: সরল সহসমীকরণ = two simple (linear) equations in two variables presented together, the two variables having the
  same meaning in both; also called সরল সমীকরণজোট.
- One equation alone has infinitely many solutions. Table for $2x+y=12$ (PDF 230): $x=-2,0,3,5$ → $y=16,12,6,2$;
  solutions $(-2,16),(0,12),(3,6),(5,2)$, … (অসংখ্য সমাধান).
- Table for $x-y=3$ (PDF 230): $x=-2,0,3,5$ → $y=-5,-3,0,2$; solutions $(-2,-5),(0,-3),(3,0),(5,2)$, …
- Taken together as a pair, only $(5,2)$ satisfies both simultaneously → solution of the pair $2x+y=12$, $x-y=3$ is
  $(x,y)=(5,2)$.
- **কাজ (PDF 230):** for $x-2y+1=0$ and $2x+y-3=0$ write five solutions of each so that the common solution is among them.
  [common solution $(1,1)$]

### C. দুই চলকবিশিষ্ট সরল সহসমীকরণের সমাধান যোগ্যতা — PDF 230–233
- Case ক) (PDF 230–231): $2x+y=12,\ x-y=3$ has a unique (অনন্য, একটি মাত্র) solution → called সমঞ্জস্য (consistent).
  Coefficient ratios $\frac21\neq\frac{1}{-1}$; one equation cannot be expressed through the other → পরস্পর অনির্ভরশীল
  (independent). For a consistent & independent pair the ratios (of coefficients) are unequal; constants need not be compared.
- Case খ) (PDF 231): $2x-y=6,\ 4x-2y=12$. Multiplying eq. 1 by $2$ gives eq. 2 (dividing eq. 2 by $2$ gives eq. 1) →
  পরস্পর নির্ভরশীল (dependent); both have the same infinitely many solutions → সমঞ্জস্য ও পরস্পর নির্ভরশীল, অসংখ্য সমাধান.
  Ratios: $\frac24=\frac{-1}{-2}=\frac{6}{12}\left(=\frac12\right)$ — all equal.
- Case গ) (PDF 231): $2x+y=12,\ 4x+2y=5$. Eq. 1 × 2: $4x+2y=24$; subtracting eq. 2 gives $0=19$, impossible → cannot be
  solved → অসমঞ্জস্য (inconsistent) ও পরস্পর অনির্ভরশীল; no solution. Ratios: $\frac24=\frac12\neq\frac{12}{5}$ — coefficient
  ratios equal but not equal to the ratio of constants.
- General table (PDF 232) for $a_1x+b_1y=c_1,\ a_2x+b_2y=c_2$:

  | | সহগ ও ধ্রুবক পদ তুলনা | সমঞ্জস্য/অসমঞ্জস্য | নির্ভরশীল/অনির্ভরশীল | সমাধান |
  |---|---|---|---|---|
  | (i) | $\frac{a_1}{a_2}\neq\frac{b_1}{b_2}$ | সমঞ্জস্য | অনির্ভরশীল | আছে (একটিমাত্র) |
  | (ii) | $\frac{a_1}{a_2}=\frac{b_1}{b_2}=\frac{c_1}{c_2}$ | সমঞ্জস্য | নির্ভরশীল | আছে (অসংখ্য) |
  | (iii) | $\frac{a_1}{a_2}=\frac{b_1}{b_2}\neq\frac{c_1}{c_2}$ | অসমঞ্জস্য | অনির্ভরশীল | নেই |

- Special case (PDF 232): no constant terms in either equation, $c_1=c_2=0$: by (i) if $\frac{a_1}{a_2}\neq\frac{b_1}{b_2}$ the
  pair is always consistent & independent with exactly one solution; by (ii) if $\frac{a_1}{a_2}=\frac{b_1}{b_2}$ it is
  consistent & dependent with infinitely many solutions. (So a pair with $c_1=c_2=0$ is never inconsistent.)
- **উদাহরণ ১ (PDF 232–233)** — classify three pairs and give the number of solutions:
  ক) $x+3y=1,\ 2x+6y=2$: $\frac12=\frac36=\frac12$ → সমঞ্জস্য, নির্ভরশীল, অসংখ্য;
  খ) $2x-5y=3,\ x+3y=1$: $\frac21\neq\frac{-5}{3}$ → সমঞ্জস্য, অনির্ভরশীল, একটিমাত্র;
  গ) $3x-5y=7,\ 6x-10y=15$: $\frac36=\frac{-5}{-10}\neq\frac{7}{15}$ → অসমঞ্জস্য, অনির্ভরশীল, সমাধান নেই.
- **কাজ (PDF 233):** check whether $x-2y+1=0,\ 2x+y-3=0$ is consistent, whether mutually dependent, and how many
  solutions it can have. [$\frac12\neq\frac{-2}{1}$ → সমঞ্জস্য, অনির্ভরশীল, একটিমাত্র সমাধান $(1,1)$]

### D. সরল সহসমীকরণের সমাধান: প্রতিস্থাপন ও অপনয়ন — PDF 234–236
- Only consistent & independent pairs are solved (they have exactly one solution).
- Four methods listed (PDF 234): ১. প্রতিস্থাপন পদ্ধতি ২. অপনয়ন পদ্ধতি ৩. আড়গুণন পদ্ধতি ৪. লৈখিক পদ্ধতি.
  (Substitution and elimination are revision from class 8; one example each.)
- **উদাহরণ ২ (PDF 234–235)** — substitution: $2x+y=8,\ 3x-2y=5$ → $y=8-2x$; $3x-2(8-2x)=5$ → $x=3$, $y=2$;
  solution $(x,y)=(3,2)$.
- Rule — প্রতিস্থাপন পদ্ধতি (Substitution method) (PDF 235): from a convenient equation express one variable in terms of
  the other, substitute in the other equation to get a one-variable equation, solve it; put the value in either given
  equation (easiest: in the expression already made) to get the other variable.
- **উদাহরণ ৩ (PDF 235)** — elimination, same pair $2x+y=8,\ 3x-2y=5$ (দ্রষ্টব্য: same equations chosen on purpose to show
  the difference between the two methods): eq.(1)×2 → $4x+2y=16$; add to (2): $7x=21$, $x=3$; then $y=2$.
- Rule — অপনয়ন পদ্ধতি (Elimination method) (PDF 235–236): multiply one or both equations by suitable numbers so that the
  absolute values (পরমমান) of the coefficients of one variable become equal; add or subtract to eliminate (অপনীত/অপসারিত)
  that variable; solve for the remaining variable; substitute into either given equation for the other.

### E. আড়গুণন পদ্ধতি (Cross multiplication method) — PDF 236–240
- Also called বজ্রগুণন পদ্ধতি (PDF 236).
- Derivation (PDF 236): $a_1x+b_1y+c_1=0\ (1)$, $a_2x+b_2y+c_2=0\ (2)$. (1)×$b_2$, (2)×$b_1$, subtract →
  $(a_1b_2-a_2b_1)x=b_1c_2-b_2c_1$ → $\dfrac{x}{b_1c_2-b_2c_1}=\dfrac{1}{a_1b_2-a_2b_1}$ (5). (1)×$a_2$, (2)×$a_1$, subtract →
  $\dfrac{y}{c_1a_2-c_2a_1}=\dfrac{1}{a_1b_2-a_2b_1}$ (8).
- **Formula (boxed, PDF 236):** $\dfrac{x}{b_1c_2-b_2c_1}=\dfrac{y}{c_1a_2-c_2a_1}=\dfrac{1}{a_1b_2-a_2b_1}$.
- Solution formula (PDF 237): $(x,y)=\left(\dfrac{b_1c_2-b_2c_1}{a_1b_2-a_2b_1},\ \dfrac{c_1a_2-c_2a_1}{a_1b_2-a_2b_1}\right)$.
- "মনে রাখার চিত্র" (PDF 237) — memory diagram: header row $x\quad y\quad 1$; under it two rows
  $a_1\mid b_1\ \ c_1\ \ a_1\ \ b_1$ and $a_2\mid b_2\ \ c_2\ \ a_2\ \ b_2$ (cross-multiply neighbouring columns: under $x$ use
  $b,c$; under $y$ use $c,a$; under $1$ use $a,b$; "down-right product minus up-right product"). The textbook repeats this
  diagram with numbers beside every example (৪–৭).
- দ্রষ্টব্য (PDF 237): the method can also be applied keeping the constants on the right side, but then some signs change;
  the solution is the same.
- **কাজ (PDF 237):** write $4x-y-7=0,\ 3x+y=0$ in the form $a_1x+b_1y+c_1=0,\ a_2x+b_2y+c_2=0$ and find
  $a_1,b_1,c_1,a_2,b_2,c_2$. [$4,-1,-7,3,1,0$; the pair's solution is $(1,-3)$]
- **উদাহরণ ৪ (PDF 237–238)** — $6x-y=1,\ 3x+2y=13$: move constants ($6x-y-1=0$, $3x+2y-13=0$), read off
  $a_1=6,b_1=-1,c_1=-1,a_2=3,b_2=2,c_2=-13$; $\frac{x}{15}=\frac{y}{75}=\frac{1}{15}$ → $(1,5)$.
- **উদাহরণ ৫ (PDF 238–239)** — one equation has zero constant: $3x-4y=0,\ 2x-3y=-1$ → $3x-4y+0=0$, $2x-3y+1=0$;
  $\frac{x}{-4}=\frac{y}{-3}=\frac{1}{-1}$ → $(4,3)$.
- **উদাহরণ ৬ (PDF 239–240)** — fractional coefficients: $\frac x2+\frac y3=8,\ \frac{5x}{4}-3y=-3$ → clear fractions:
  $3x+2y-48=0$, $5x-12y+12=0$; $\frac{x}{-552}=\frac{y}{-276}=\frac{1}{-46}$ → $(12,6)$; followed by
  **সমাধানের শুদ্ধি পরীক্ষা** (checking the solution in both original equations: $6+2=8$, $15-18=-3$).
- **উদাহরণ ৭ (PDF 240)** — literal coefficients written as a chain: $ax-by=ab=bx-ay$ → $ax-by-ab=0$, $bx-ay-ab=0$;
  $\frac{x}{ab(a-b)}=\frac{y}{-ab(a-b)}=\frac{1}{(a+b)(a-b)}$ → $(x,y)=\left(\dfrac{ab}{a+b},\dfrac{-ab}{a+b}\right)$.

### F. লৈখিক পদ্ধতি (Graphical Method) — PDF 241–247
- (PDF 241) The relation between $x$ and $y$ in a two-variable simple equation can be shown by a picture = লেখচিত্র; it has
  infinitely many points; plot a few and join them. The graph of each simple equation is a straight line (সরলরেখা); every
  point on it satisfies the equation; two or more points fix the graph (the book always takes three).
- **Coincident lines (PDF 241–242):** $2x+y=3\ (1)$, $4x+2y=6\ (2)$. Tables: (1) $y=3-2x$: $(-1,5),(0,3),(3,-3)$;
  (2) $y=\frac{6-4x}{2}$: $(-2,7),(0,3),(6,-9)$. Axes $XOX'$, $YOY'$, origin $O$; scale: side of one smallest square = 1 unit.
  Graph (PDF 242): both lines fall on each other (সমাপতিত) — one line. Reason: eq.(2) ÷ 2 = eq.(1). Conclusion: a
  consistent & dependent pair has infinitely many solutions and its graph is a single straight line.
- **Parallel lines (PDF 242–243):** $2x-y=4\ (1)$, $4x-2y=12\ (2)$. Tables: (1) $y=2x-4$: $(-1,-6),(0,-4),(4,4)$;
  (2) $2x-y=6$, $y=2x-6$: $(0,-6),(3,0),(6,6)$. Graph (PDF 243): two parallel lines (সমান্তরাল), never meet, no common
  point → no solution; such a pair is inconsistent & independent.
- **Intersecting lines (PDF 243):** the graphs of two consistent & independent equations cut at one point; the
  coordinates of that intersection point satisfy both → it is the solution.
- **উদাহরণ ৮ (PDF 243–244)** — "solve and show the solution on a graph": $2x+y=8,\ 3x-2y=5$ solved by cross
  multiplication ($\frac{x}{-21}=\frac{y}{-14}=\frac{1}{-7}$ → $(3,2)$), then the single point $(3,2)$ is plotted
  (scale: two sides of the smallest square = 1 unit; figure shows the point with dropped perpendiculars).
- **উদাহরণ ৯ (PDF 244–245)** — graphical solution of $3x-y=3,\ 5x+y=21$: tables $y=3x-3$: $(-1,-6),(0,-3),(3,6)$;
  $y=21-5x$: $(3,6),(4,1),(5,-4)$; scale 1 small square = 1 unit; lines meet at $P(3,6)$ → $(x,y)=(3,6)$.
- **উদাহরণ ১০ (PDF 245–246)** — graphical solution with a fractional answer: $2x+5y=-14,\ 4x-5y=17$;
  $y=\frac{-2x-14}{5}$: $(3,-4),\left(\frac12,-3\right),(-2,-2)$; $y=\frac{4x-17}{5}$: $(3,-1),\left(\frac12,-3\right),(-2,-5)$;
  scale: two sides of the smallest square = 1 unit; $P\left(\frac12,-3\right)$ → $(x,y)=\left(\frac12,-3\right)$.
- **উদাহরণ ১১ (PDF 246–247)** — one-variable equation solved by a graph: $3-\frac32x=8-4x$. Put
  $y=3-\frac32x\ (1)$ and $y=8-4x\ (2)$; tables $(-2,6),(0,3),(2,0)$ and $(1,4),(2,0),(3,-4)$; lines meet at $P(2,0)$;
  the answer is the abscissa only: $x=2$.
- **কাজ (PDF 247):** for $2x-y-3=0$ find four points on the graph with a table, plot them on graph paper with a chosen
  unit and join them; is the graph a straight line? [e.g. $(-1,-5),(0,-3),(2,1),(3,3)$; yes]

### G. বাস্তবভিত্তিক সমস্যার সহসমীকরণ গঠন ও সমাধান — PDF 248–251
- (PDF 248) Method: from the condition(s) of the problem take two symbols (mainly $x,y$) for the two unknown quantities;
  form two equations; solving them gives the two unknowns.
- **উদাহরণ ১২ (PDF 248)** — two-digit number: (digit sum) + 5 = 3 × tens digit; reversing the digits gives a number 9 less.
  Tens $x$, units $y$, number $10x+y$: $x+y+5=3x$, $10y+x=(10x+y)-9$ → $x=4,y=3$ → $43$.
- **উদাহরণ ১৩ (PDF 248–249)** — ages: 8 years ago father = 8 × son; 10 years later father = 2 × son.
  $x-8=8(y-8)$, $x+10=2(y+10)$ → father $32$, son $11$.
- **উদাহরণ ১৪ (PDF 249–250)** — creative-style (ক-খ-গ), rectangular garden: twice the breadth is 10 m more than the length,
  perimeter 100 m; a 2 m wide road all round outside; bricking costs 110 টাকা per sq. m.
  ক) $2y=x+10$, $2(x+y)=100$; খ) $x=30$, $y=20$; গ) road area $=34\times24-30\times20=216$ বর্গমিটার, cost $=23760$ টাকা.
  Figures: rectangle labelled $x$ মিটার / $y$ মিটার (PDF 249); garden inside a larger rectangle with labels $30$, $20$, $2$,
  $34$, $24$ মিটার (PDF 250).
- **উদাহরণ ১৫ (PDF 250–251)** — clock: how many times do the hour and minute hands coincide, and when? At $x$ o'clock
  $y$ minutes ($x=0,1,\ldots,11$, $0$ meaning 12); the minute hand is 12 times as fast; in $y$ minutes the hour hand moves
  $\frac{y}{12}$ minute-divisions: $5x+\frac{y}{12}=y$ → $y=\frac{60}{11}x$. $x=0$: 12টা; $x=1$: 1টা $5\frac{5}{11}$ মিনিট;
  $x=2$: 2টা $10\frac{10}{11}$ মিনিট; …; $x=11$: 11টা 60 মিনিট = 12টা. First and last are the same instant → the hands meet
  $11$ times (in 12 hours), at $x$টা $\frac{60}{11}x$ মিনিট.
- **কাজ (PDF 251):** in triangle $ABC$, $\angle B=2x^\circ$, $\angle C=x^\circ$, $\angle A=y^\circ$ and
  $\angle A=\angle B+\angle C$; find $x$ and $y$. [$y=3x$, $3x+y=180$ → $x=30$, $y=90$]

---

## (b) EXERCISES

### অনুশীলনী ১২.১ — PDF 233–234 — 10 questions (all in key)
Common instruction (PDF 233): state with reasons whether each pair is সমঞ্জস্য/অসমঞ্জস্য, পরস্পর নির্ভরশীল/অনির্ভরশীল, and give
the number of solutions.

| নং | type | equations | sub-parts | PDF |
|---|---|---|---|---|
| ১ | short (classify) | $x-y=4,\ x+y=10$ | 1 | 233 |
| ২ | short (classify) | $2x+y=3,\ 4x+2y=6$ | 1 | 233 |
| ৩ | short (classify) | $x-y-4=0,\ 3x-3y-10=0$ | 1 | 233 |
| ৪ | short (classify, $c_1=c_2=0$) | $3x+2y=0,\ 6x+4y=0$ | 1 | 233 |
| ৫ | short (classify, $c_1=c_2=0$) | $3x+2y=0,\ 9x-6y=0$ | 1 | 233 |
| ৬ | short (classify, fractional coefficient) | $5x-2y-16=0,\ 3x-\frac65y=2$ | 1 | 233 |
| ৭ | short (classify, fractional coefficient) | $-\frac12x+y=-1,\ x-2y=2$ | 1 | 234 |
| ৮ | short (classify, fractional coefficient) | $-\frac12x-y=0,\ x-2y=0$ | 1 | 234 |
| ৯ | short (classify, fractional coefficient) | $-\frac12x+y=-1,\ x+y=5$ | 1 | 234 |
| ১০ | short (classify, literal coefficients) | $ax-cy=0,\ cx-ay=c^2-a^2$ | 1 | 234 |

### অনুশীলনী ১২.২ — PDF 241 — 15 questions (all in key)

| নং | type | equations | sub-parts | PDF |
|---|---|---|---|---|
| — | instruction | «প্রতিস্থাপন পদ্ধতিতে সমাধান করো (১ - ৩)» | | 241 |
| ১ | short (substitution) | $7x-3y=31,\ 9x-5y=41$ | 1 | 241 |
| ২ | short (substitution, fractions) | $\frac x2+\frac y3=1,\ \frac x3+\frac y2=1$ | 1 | 241 |
| ৩ | short (substitution, literal) | $\frac xa+\frac yb=2,\ ax+by=a^2+b^2$ | 1 | 241 |
| — | instruction | «অপনয়ন পদ্ধতিতে সমাধান করো (৪ - ৬)» | | 241 |
| ৪ | short (elimination) | $7x-3y=31,\ 9x-5y=41$ (same pair as ১) | 1 | 241 |
| ৫ | short (elimination) | $7x-8y=-9,\ 5x-4y=-3$ | 1 | 241 |
| ৬ | short (elimination, literal) | $ax+by=c,\ a^2x+b^2y=c^2$ | 1 | 241 |
| — | instruction | «আড়গুণন পদ্ধতিতে সমাধান করো (৭ - ১৫)» | | 241 |
| ৭ | short (cross-multiplication) | $2x+3y+5=0,\ 4x+7y+6=0$ | 1 | 241 |
| ৮ | short (cross-multiplication) | $3x-5y+9=0,\ 5x-3y-1=0$ | 1 | 241 |
| ৯ | short (cross-multiplication) | $x+2y=7,\ 2x-3y=0$ | 1 | 241 |
| ১০ | short (cross-mult., one equation has no $y$) | $4x+3y=-12,\ 2x=5$ | 1 | 241 |
| ১১ | short (cross-multiplication) | $-7x+8y=9,\ 5x-4y=-3$ | 1 | 241 |
| ১২ | short (cross-multiplication) | $3x-y-7=0,\ 2x+y-3=0$ | 1 | 241 |
| ১৩ | short (cross-mult., literal) | $ax+by=a^2+b^2,\ 2bx-ay=ab$ | 1 | 241 |
| ১৪ | short (cross-mult., expand first; $xy$ cancels) | $y(3+x)=x(6+y),\ 3(3+x)=5(y-1)$ | 1 | 241 |
| ১৫ | short (cross-mult., expand first; $xy$ cancels) | $(x+2)(y-3)=y(x-1),\ 5x-11y-8=0$ | 1 | 241 |

Hints for solvers: ১৪ → $3y=6x$ i.e. $2x-y=0$ and $3x-5y+14=0$; ১৫ → $-3x+3y-6=0$ i.e. $x-y+2=0$ and $5x-11y-8=0$;
১০ → write $2x+0\cdot y-5=0$; ৩, ৬, ১৩ need $a\neq0$, $b\neq0$ (and $a\neq b$ in ৬; $a^2+2b^2\neq0$ in ১৩).

### অনুশীলনী ১২.৩ — PDF 247 — 10 questions (all in key)
Common instruction: «লেখচিত্রের সাহায্যে সমাধান করো». Every question needs its own graph (two lines + intersection point).

| নং | type | equations | answer shape | PDF |
|---|---|---|---|---|
| ১ | graph | $3x+4y=14,\ 4x-3y=2$ | integer point $(2,2)$ | 247 |
| ২ | graph | $2x-y=1,\ 5x+y=13$ | $(2,3)$ | 247 |
| ৩ | graph | $2x+5y=1,\ x+3y=2$ | $(-7,3)$ — wide window needed | 247 |
| ৪ | graph | $3x-2y=2,\ 5x-3y=5$ | $(4,5)$ — lines cross at a small angle | 247 |
| ৫ | graph (fractions) | $\frac x2+\frac y3=2,\ 2x+3y=13$ | $(2,3)$ | 247 |
| ৬ | graph | $3x+y=6,\ 5x+3y=12$ | $\left(\frac32,\frac32\right)$ — use 2 squares = 1 unit | 247 |
| ৭ | graph | $3x+2y=4,\ 3x-4y=1$ | $\left(1,\frac12\right)$ — use 2 squares = 1 unit | 247 |
| ৮ | graph (fractions) | $\frac x2+\frac y3=3,\ x+\frac y6=3$ | $(2,6)$ | 247 |
| ৯ | graph (one-variable equation, like উদাহরণ ১১) | $3x+2=x-2$ | $x=-2$ [lines $y=3x+2$, $y=x-2$ meet at $(-2,-4)$] | 247 |
| ১০ | graph (one-variable equation) | $3x-7=3-2x$ | $x=2$ [lines $y=3x-7$, $y=3-2x$ meet at $(2,-1)$] | 247 |

### অনুশীলনী ১২.৪ — PDF 251–252 — 16 questions (key has ৫–১১, ১৩–১৬; NOT ১–৪, ১২)

| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | condition for $ax+by+c=0$, $px+qy+r=0$ to be consistent & independent; ক) $\frac ap\neq\frac bq$ খ) $\frac ap=\frac bq=\frac cr$ গ) $\frac ap=\frac bq\neq\frac cr$ ঘ) $\frac ap=\frac bq$ | 4 options | 251 |
| ২ | MCQ | $x+y=4,\ x-y=2$ → $(x,y)$: ক) $(2,4)$ খ) $(4,2)$ গ) $(3,1)$ ঘ) $(1,3)$ | 4 options | 251 |
| ৩ | MCQ (table) | which equation fits the table $x: 0,2,4$; $y: -4,0,4$: ক) $y=x-4$ খ) $y=8-x$ গ) $y=4-2x$ ঘ) $y=2x-4$ | 4 options | 251 |
| ৪ | MCQ | $2x-y=8$ and $x-2y=4$ → $x+y=$: ক) $0$ খ) $4$ গ) $8$ ঘ) $12$ | 4 options | 251 |
| — | instruction | «সহসমীকরণ গঠন করে সমাধান করো (৫ -১১)» | | 251 |
| ৫ | word (fraction) | add 1 to numerator and denominator → $\frac45$; subtract 5 from each → $\frac12$; find the fraction | 1 | 251 |
| ৬ | word (fraction) | numerator − 1, denominator + 2 → $\frac12$; numerator − 7, denominator − 2 → $\frac13$; find the fraction | 1 | 251 |
| ৭ | word (two-digit number) | units digit is 1 more than 3 × tens digit; reversed number = 8 × (digit sum); find the number | 1 | 251 |
| ৮ | word (two-digit number) | digits differ by 4; reversed number + original = 110; find the number (two answers) | 1 | 252 |
| ৯ | word (ages) | mother's age = 4 × sum of two daughters' ages; 5 years later = 2 × that sum; mother's present age | 1 | 252 |
| ১০ | word (rectangle) | length − 5 m & breadth + 3 m → area 9 sq. m less; length + 3 m & breadth + 2 m → area 67 sq. m more; find length, breadth | 1 | 252 |
| ১১ | word (salary) | garment worker with fixed yearly increment: monthly pay 4500 after 4 years, 5000 after 8 years; starting pay and yearly increment | 1 | 252 |
| ১২ | creative (ক-খ-গ) | fraction: numerator + 7 → value is the integer 2; denominator − 2 → value is the integer 1. ক) form the pair taking the fraction as $\frac xy$; খ) solve by cross-multiplication, find $(x,y)$ and the fraction; গ) draw the graphs and verify the $(x,y)$ found | 3 | 252 |
| ১৩ | word (hard, ratio) | a task may be done alone or by a boy–girl pair; $\frac23$ of the boys and $\frac35$ of the girls worked in pairs; what part of the class worked alone? | 1 | 252 |
| ১৪ | word (relative speed) | trains of 100 m and 200 m at uniform speeds: pass each other in 5 s when head-on, in 15 s when moving the same way; find both speeds | 1 | 252 |
| ১৫ | word (number theory) | least number of consecutive integers whose product is necessarily divisible by 5040 | 1 | 252 |
| ১৬ | word (clock, like উদাহরণ ১৫) | how many times do the hour and minute hands make an angle of 30 degrees; find the times | 1 (count + list of times) | 252 |

### নমুনা প্রশ্ন — PDF 252–253 — 6 questions (own numbering ১–৬; NO key entries)
Printed under the big heading «নমুনা প্রশ্ন» with three sub-headings: বহুনির্বাচনি প্রশ্ন (১–৪), সৃজনশীল প্রশ্ন (৫),
সংক্ষিপ্ত-উত্তর প্রশ্ন (৬).

| নং | sub-heading / type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | বহুনির্বাচনি (MCQ) | $x+y=6$ ও $2x=4$ হলে $y$ মান কত? ক) $2$ খ) $4$ গ) $6$ ঘ) $8$ | 4 options | 252 |
| ২ | বহুনির্বাচনি (multiple-statement MCQ) | $x-y-4=0$ এবং $3x-3y-10=0$ সমীকরণদ্বয়— $(i)$ পরস্পর নির্ভরশীল। $(ii)$ পরস্পর সমঞ্জস্য। $(iii)$ সমাধানযোগ্য নয়। options ক) $ii$ খ) $iii$ গ) $i$ ও $iii$ ঘ) $ii$ ও $iii$ | 4 options | 253 |
| — | shared stem for ৩ ও ৪ | «নিচের তথ্যের আলোকে ৩ ও ৪ নং প্রশ্নের উত্তর দাও।» rectangular room floor: length is 2 m more than breadth, perimeter of floor 20 m; mosaic costs 900 টাকা per sq. m | — | 253 |
| ৩ | বহুনির্বাচনি (MCQ) | length of the floor in metres: ক) $10$ খ) $8$ গ) $6$ ঘ) $4$ | 4 options | 253 |
| ৪ | বহুনির্বাচনি (MCQ) | total mosaic cost: ক) $72000$ খ) $43200$ গ) $28800$ ঘ) $21600$ | 4 options | 253 |
| ৫ | সৃজনশীল (creative ক-খ-গ) | stem: the pair $x+y=10,\ 3x-2y=0$. ক) check whether it is consistent; খ) solve by cross-multiplication; গ) solve with a graph | 3 | 253 |
| ৬ | সংক্ষিপ্ত-উত্তর (short) | ক) boat rows 15 km/h downstream and 5 km/h upstream — speed of the boat; খ) two polygons have 17 sides and 53 diagonals altogether — sides of each; গ) check whether $-x+2y=1,\ 2x+y=4$ is consistent; ঘ) sum and difference of two numbers are 31 and 13 — the larger number | 4 | 253 |

---

## Misprints / oddities noticed
1. **Key error:** অনুশীলনী ১২.৪ প্রশ্ন ১৩ — key prints $\frac{29}{57}$ ভাগ; the correct answer is $\frac{7}{19}$ ($=\frac{21}{57}$; "29" is
   evidently a misprint of "21"). The solver should keep $\frac{7}{19}$ and add the standard note about the key.
2. PDF 231, case খ): the textbook prints "সামঞ্জস্য" twice where it means "সমঞ্জস্য" (and "অনুপাতগুলো" is smudged in the line
   above). Use সমঞ্জস্য throughout. নমুনা প্রশ্ন ৬(গ) prints "সমঞ্জস" for সমঞ্জস্য.
3. অনুশীলনী ১২.১ প্রশ্ন ১০ ($ax-cy=0$, $cx-ay=c^2-a^2$): the key's "একটি সমাধান" assumes $a^2\neq c^2$ (i.e. $a\neq\pm c$); if
   $a=\pm c$ (non-zero) the two equations become the same and the pair is dependent. Solution when $a^2\neq c^2$: $(c,a)$.
4. অনুশীলনী ১২.২: প্রশ্ন ১ and প্রশ্ন ৪ are the same pair (different methods). Literal questions ৩, ৬, ১৩ silently assume
   non-zero denominators.
5. অনুশীলনী ১২.৪ প্রশ্ন ৯: the sum of the two daughters' ages comes out as $7\frac12$ years (mother $30$) — fine, not an error.
6. অনুশীলনী ১২.৪ প্রশ্ন ১৪: "সমবেগে" means each train moves with uniform speed (not that the two speeds are equal);
   distance to clear each other $=100+200=300$ m; $u+v=60$, $u-v=20$.
7. অনুশীলনী ১২.৪ প্রশ্ন ১৫ is not a simultaneous-equations problem: $5040=7!$, the product of $n$ consecutive integers is
   always divisible by $n!$, and $1\cdot2\cdots6=720$ is not divisible by $5040$ → $7$.
8. অনুশীলনী ১২.৪ প্রশ্ন ১৬: key "22 বার" counts one 12-hour round (consistent with উদাহরণ ১৫'s "11 বার"); in 24 hours it is 44.
   With the time written as $x$টা $y$ মিনিট: $\left|30x-\frac{11}{2}y\right|=30$ → $y=\frac{60(x-1)}{11}$ or $\frac{60(x+1)}{11}$.
9. নমুনা প্রশ্ন ৬(খ) leads to a quadratic-type system ($n+m=17$, $\frac{n(n-3)}{2}+\frac{m(m-3)}{2}=53$ → $nm=66$ → $6$ and $11$),
   not a linear pair. ৬(ক): "নৌকার বেগ" = speed in still water $=\frac{15+5}{2}=10$ কিমি/ঘণ্টা.
10. উদাহরণ ৮ is "solve, then show the solution on the graph" — the textbook plots only the point $(3,2)$, not the two lines.
11. Graph scales used in the book: 1 smallest square = 1 unit (theory graphs, উদাহরণ ৯, ১১); 2 squares = 1 unit
    (উদাহরণ ৮, ১০). In উদাহরণ ১০'s text "বহুর" is a typo for "বাহুর".
12. Figures the content depends on: 6 graphs in the graphical-method section (PDF 242, 243, 244, 245, 246, 247), the
    memory diagram for cross-multiplication (PDF 237, repeated with numbers on 238–240), two rectangle sketches for
    উদাহরণ ১৪ (PDF 249, 250). No exercise question refers to a printed figure; নমুনা প্রশ্ন ৩–৪ share a text stem and
    অনুশীলনী ১২.৪ প্রশ্ন ৩ depends on a small printed table ($x: 0,2,4$; $y:-4,0,4$).
13. The heading «নমুনা প্রশ্ন» does not start with "অনুশীলনী"; `render.mjs` treats headings starting with "নমুনা প্রশ্ন" as
    exercises too, so the heading `## নমুনা প্রশ্ন` is fine. Its questions ১–৬ are NOT questions of অনুশীলনী ১২.৪.

## Suggested work packages (same as the structured plan)

| # | kind | title | PDF | questions |
|---|---|---|---|---|
| 1 | theory | ১২.১ সরল সহসমীকরণ ও সমাধান যোগ্যতা | 229–233 | |
| 2 | exercise | অনুশীলনী ১২.১ | 233–234 | ১–১০ |
| 3 | theory | ১২.২ সমাধানের পদ্ধতি: প্রতিস্থাপন ও অপনয়ন | 234–236 | |
| 4 | theory | ১২.৩ আড়গুণন পদ্ধতি | 236–240 | |
| 5 | exercise | অনুশীলনী ১২.২ | 241 | ১–৬ |
| 6 | exercise | অনুশীলনী ১২.২ | 241 | ৭–১৫ |
| 7 | theory | ১২.৪ লৈখিক পদ্ধতি: লেখচিত্র ও সমাধানের সংখ্যা | 241–243 | |
| 8 | theory | ১২.৫ লৈখিক পদ্ধতিতে সমাধান | 243–247 | |
| 9 | exercise | অনুশীলনী ১২.৩ | 247 | ১–৫ |
| 10 | exercise | অনুশীলনী ১২.৩ | 247 | ৬–১০ |
| 11 | theory | ১২.৬ বাস্তবভিত্তিক সমস্যার সহসমীকরণ গঠন ও সমাধান | 248–251 | |
| 12 | exercise | অনুশীলনী ১২.৪ | 251–252 | ১–৮ |
| 13 | exercise | অনুশীলনী ১২.৪ | 252 | ৯–১৬ |
| 14 | exercise | নমুনা প্রশ্ন | 252–253 | ১–৬ |
