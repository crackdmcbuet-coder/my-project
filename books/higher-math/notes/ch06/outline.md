# অধ্যায় ৬ «অসমতা (Inequality)» — outline

Textbook: উচ্চতর গণিত, নবম-দশম (২০২৬). PDF pages 128-140 = printed pages 123-135 (printed = PDF − 5).
Chapter 7 starts on PDF 141. No theorem / corollary / construction (উপপাদ্য, অনুসিদ্ধান্ত, সম্পাদ্য) occurs in
this chapter. The textbook prints no answers for the exercises (see answers.md).

Textbook headings are un-numbered; the companion book numbers its own sections ৬.১-৬.৪ as below.

## (a) THEORY

### Section ৬.১ — অসমতার ধারণা ও এক চলকের অসমতার সমাধান (PDF 128-131)

| PDF | Item |
|---|---|
| 128 | Chapter title «অসমতা (Inequality)»; intro sentence; 4 learning outcomes: (1) explain first-degree inequalities in one and two variables, (2) form and solve simple inequalities in two variables, (3) use inequalities in real-life problems, (4) solve one- and two-variable inequalities with graphs |
| 128 | Heading **অসমতার ধারণা**: class of $200$ students, attendance $x$ on a day gives $0 < x < 200$; other everyday situations (invited guests, garments, building materials, printing) where only estimates are possible |
| 128 | **Definition** (real numbers): $a > b$ iff $(a-b)$ is positive, i.e. $(a-b) > 0$; $a < b$ iff $(a-b)$ is negative, i.e. $(a-b) < 0$ |
| 128-129 | **অসমতার কয়েকটি বিধি:** (ক) $a < b \Leftrightarrow b > a$; (খ) if $a > b$ then for any $c$: $a + c > b + c$ and $a - c > b - c$; (গ) if $a > b$: $ac > bc$ and $\dfrac{a}{c} > \dfrac{b}{c}$ when $c > 0$; $ac < bc$ and $\dfrac{a}{c} < \dfrac{b}{c}$ when $c < 0$ (direction reverses) |
| 129 | **উদাহরণ ১** — from $x < 2$: add $2$, subtract $2$, multiply by $2$, multiply by $-3$ (gives $-3x > -6$) |
| 129 | **Meaning of symbols:** $a \ge b$ means $a > b$ or $a = b$; $a \le b$ means $a < b$ or $a = b$; $a < b < c$ means $a < b$ and $b < c$, hence $a < c$ |
| 129 | **উদাহরণ ২** — truth of $3 \ge 1$, $2 \le 4$, $2 < 3 < 4$ |
| 129 | **কাজ** box, 2 parts: (ক) express with inequalities the heights of classmates taller than $5$ feet and shorter than $5$ feet; (খ) total marks $1000$: express a candidate's obtained marks as an inequality |
| 129-130 | **উদাহরণ ৩** — solve $4x + 4 > 16$ and show on number line (result $x > 3$, $S = \{x \in R : x > 3\}$; figure: open circle at $3$, thick ray right, ticks $-1 \ldots 4$) |
| 130 | **উদাহরণ ৪** — solve $x - 9 > 3x + 1$, number line (divide by $-2$ reverses the sign; $x < -5$; figure: open circle at $-5$, ray left, ticks $-6 \ldots 1$) |
| 130 | **বিশেষ দ্রষ্টব্য** — the solution of an inequality is itself an inequality; the solution set is (usually) an infinite subset of the real numbers |
| 130 | **উদাহরণ ৫** — solve literal inequality $a(x + b) < c$, $a \ne 0$: two cases $a > 0$ ($x < \frac{c}{a} - b$) and $a < 0$ ($x > \frac{c}{a} - b$) |
| 131 | **বিশেষ দ্রষ্টব্য** — if $a = 0$ and $c$ positive the inequality holds for every $x$; if $a = 0$ and $c$ negative there is no solution (the book does not mention $a = 0$, $c = 0$: also no solution) |

Then অনুশীলনী ৬.১ (PDF 131).

### Section ৬.২ — অসমতার ব্যবহার (PDF 131-132)

| PDF | Item |
|---|---|
| 131 | Heading **অসমতার ব্যবহার**: word problems are set up with inequalities exactly as with equations |
| 131 | **উদাহরণ ৬** — exam marks of Rama ($5x$, $6x$) and Kumkum ($4x$, $84$); nobody below $40$ in any paper; Kumkum first: $5x + 6x < 4x + 84$ and $4x \ge 40$ give $10 \le x < 12$ |
| 131-132 | **উদাহরণ ৭** — $x$ pencils at $5$ taka and $(x+4)$ khata at $8$ taka, total at most $97$ taka: $5x + 8(x+4) \le 97$, $x \le 5$; at most $5$ pencils |
| 132 | **কাজ** box — Mr David buys $x$ kg apples at $140$ taka/kg, pays a $1000$-taka note, gets back the change including $x$ notes of $50$ taka; express as an inequality and find possible $x$ |

Then অনুশীলনী ৬.২ (PDF 132-133).

### Section ৬.৩ — দুই চলকবিশিষ্ট সরল একঘাত অসমতা (PDF 133-134)

| PDF | Item |
|---|---|
| 133 | Heading **দুই চলকবিশিষ্ট সরল একঘাত অসমতা**: recap — graph of $y = mx + c$ (general form $ax + by + c = 0$) is a straight line; a point on the graph satisfies the equation, a point off it makes $ax + by + c$ greater or less than $0$ |
| 133 | **Definition / notation $f(P)$**: the value of $ax + by + c$ at a point $P$ (abscissa, ordinate substituted). $P$ on the graph: $f(P) = 0$; $P$ outside: $f(P) > 0$ or $f(P) < 0$ |
| 133 | **Rule (half-planes)**: the line divides the remaining points of the plane into two half-planes (অর্ধতল); on one $f(P) > 0$ for every point, on the other $f(P) < 0$; on the line $f(P) = 0$ |
| 133-134 | **উদাহরণ ৮** — consider $x + y - 3 = 0$: $y = 3 - x$, table $(0,3), (3,0), (1,2)$, graph on squared paper (figure, PDF 134: line through $(0,3)$, $(1,2)$, $(3,0)$, sides labelled (ক) above and (খ) below) |
| 134 | The line separates the plane into **three parts**: (1) points on side (ক), (2) points on side (খ), (3) points on the line; (ক) = part above the line, (খ) = part below |
| 134 | Numeric check: on side (ক) points $(3,3), (4,1), (6,-1)$ give $x + y - 3 = 3, 2, 2$ (all positive); on side (খ) points $(0,0), (1,1), (-1,-1)$ give $-3, -1, -5$ (all negative) |
| 134 | **বিশেষ দ্রষ্টব্য (test-point rule)** — take one point on one side of $ax + by + c = 0$, evaluate $ax + by + c$ there; this decides the positive and negative sides of the line |

### Section ৬.৪ — দুই চলকবিশিষ্ট অসমতার লেখচিত্র (PDF 134-138)

| PDF | Item |
|---|---|
| 134-135 | Heading **দুই চলকবিশিষ্ট অসমতার লেখচিত্র**. **উদাহরণ ৯** — graph $x + y - 3 > 0$ or $x + y - 3 < 0$: first draw the line $x + y - 3 = 0$ (table $(0,3), (3,0), (1,2)$; figure 1: the line alone); test the origin: $-3 > 0$ false, so the shaded region of $x + y - 3 > 0$ is the side opposite to the origin (figure 2: region above the line hatched); $-3 < 0$ true, so $x + y - 3 < 0$ is the origin's side (figure 3: region below the line hatched) |
| 135-136 | **উদাহরণ ১০** — describe and draw the solution set of $2x - 3y + 6 \ge 0$: line $y = \frac{2x}{3} + 2$, table $(0,2), (-3,0), (3,4)$; at the origin the value is $6 > 0$; solution set = all points of the line plus all points on the origin's side (figure: region below/right of the line hatched, label $2x - 3y + 6 > 0$; boundary line included) |
| 136-137 | **উদাহরণ ১১** — graph of $-2x < 5$ in the $XY$ plane: rewrite $2x + 5 > 0$, $x > -\frac{5}{2}$; boundary = vertical line through $\left(-\frac{5}{2}, 0\right)$ parallel to the $Y$ axis; origin lies to its right and $0 > -\frac{5}{2}$, so the region to the right is the solution, boundary line NOT included (figure: half-plane right of $x = -2.5$ hatched) |
| 137-138 | **উদাহরণ ১২** — graph of $y \le 2x$: write $y - 2x \le 0$; line $y = 2x$, table $(0,0), (2,4), (-2,-4)$; the line passes through the origin, so the test point is $(1,0)$: $y - 2x = -2 < 0$; solution = the line together with its right side (figure: region right of the line hatched) |
| implicit | **Rules a writer must state** (used in the examples, not boxed in the book): strict $<$ / $>$ excludes the boundary line (draw it dashed), $\le$ / $\ge$ includes it (solid); if the line passes through the origin choose another test point; steps = draw the boundary line, test a point, shade the correct side |

Then অনুশীলনী ৬.৩ (PDF 138-139) and নমুনা প্রশ্ন (PDF 139-140).

## (b) EXERCISES

### অনুশীলনী ৬.১ — PDF 131 — 8 questions

Common instruction: «অসমতাগুলো সমাধান করো এবং সংখ্যারেখায় সমাধান সেট দেখাও». Every question needs a number-line figure.

| No. | Type | Description | Sub-parts | PDF |
|---|---|---|---|---|
| 1 | short | $y - 3 < 5$; solve, number line | 0 | 131 |
| 2 | short | $3(x - 2) < 6$; solve, number line | 0 | 131 |
| 3 | short | $3x - 2 > 2x - 1$; solve, number line | 0 | 131 |
| 4 | short | $z \le \dfrac{1}{2}z + 3$; solve, number line | 0 | 131 |
| 5 | short | $8 \ge 2 - 2x$; solve, number line | 0 | 131 |
| 6 | short | $x \le \dfrac{x}{3} + 4$; solve, number line | 0 | 131 |
| 7 | short | $5(3 - 2t) \le 3(4 - 3t)$; solve, number line | 0 | 131 |
| 8 | short | $\dfrac{x}{3} + \dfrac{x}{4} + \dfrac{x}{5} > \dfrac{47}{60}$; solve, number line | 0 | 131 |

### অনুশীলনী ৬.২ — PDF 132-133 — 11 questions

Instruction for 1-5: «১-৫ পর্যন্ত সমস্যাগুলো অসমতার মাধ্যমে প্রকাশ করো এবং $x$ এর সম্ভাব্য মান নির্ণয় করো».

| No. | Type | Description | Sub-parts | PDF |
|---|---|---|---|---|
| 1 | word problem | boy walks $3$ h at $x$ km/h, runs $\frac{1}{2}$ h at $(x+2)$ km/h; distance less than $29$ km | 0 | 132 |
| 2 | word problem | boarding: $4x$ kg rice and $(x-3)$ kg dal daily, together not more than $40$ kg | 0 | 132 |
| 3 | word problem | Sohrab buys $x$ kg mango at $70$ taka/kg, pays $500$ note, change includes $x$ notes of $20$ taka | 0 | 132 |
| 4 | word problem | car goes $x$ km in $4$ h and $(x+120)$ km in $5$ h; average speed not more than $100$ km/h | 0 | 132 |
| 5 | word problem | paper of area $40$ sq cm; rectangle $x$ cm by $5$ cm cut from it | 0 | 132 |
| 6 | word problem | son = one-third of mother's age, father $6$ years older than mother, sum at most $90$; father's age as inequality | 0 | 132 |
| 7 | word problem | Jenny: junior scholarship exam at $14$, SSC at $17$; present age as inequality | 0 | 132 |
| 8 | word problem | jet speed at most $300$ m/s; time needed to go $15$ km as inequality | 0 | 132 |
| 9 | word problem | Dhaka to Singapore $2900$ km, max speed $900$ km/h, headwind $100$ km/h; non-stop flight time as inequality | 0 | 132 |
| 10 | word problem | continuation of 9: return flight Singapore to Dhaka (tailwind); time as inequality | 0 | 133 |
| 11 | word problem | $5$ times a positive integer is less than twice it plus $15$; possible values as inequality | 0 | 133 |

### অনুশীলনী ৬.৩ — PDF 138-139 — 10 questions

| No. | Type | Description | Sub-parts | PDF |
|---|---|---|---|---|
| 1 | MCQ | solution set of $5x + 5 > 25$; options (ক) $S=\{x \in R : x > 4\}$ (খ) $x < 4$ (গ) $x \le 4$ (ঘ) $x \ge 4$ | 4 options | 138 |
| 2 | MCQ | in $x + y = -2$, value of $x$ making $y = 0$; options (ক) $2$ (খ) $0$ (গ) $4$ (ঘ) $-2$ | 4 options | 138 |
| 3 | graph drawing | draw the solution-set graph of each inequality: (ক) $x - y > -10$ (খ) $2x - y < 6$ (গ) $3x - y \ge 0$ (ঘ) $3x - 2y \le 12$ (ঙ) $y < -2$ (চ) $x \ge 4$ (ছ) $y > x + 2$ (জ) $y < x + 2$ (ঝ) $y \ge 2x$ (ঞ) $x + 3y < 0$ | 10 (ক-ঞ), one figure each | 138 |
| 4 | creative (ক-খ-গ) | two numbers: $3\times$ first $- 5\times$ second is greater than $5$; first $- 3\times$ second is at most $9$. (ক) write as inequalities; (খ) $5\times$ first is less than twice the first plus $15$: possible values; (গ) graph of the solution set of the pair from (ক) | 3 | 138 |
| 5 | word problem (reasoning) | pen + rubber + khata $= 100$ taka; khata $>$ $2$ pens, $3$ pens $>$ $4$ rubbers, $3$ rubbers $>$ khata; whole-taka prices; find each | 0 | 138 |
| 6 | word problem (reasoning) | three integers with product $720$: how large can the smallest be | 0 | 138 |
| 7 | word problem (geometry reasoning) | isosceles triangle split by an angle bisector into two isosceles triangles: how large / how small can an angle of the first triangle be | 2 asks | 138 |
| 8 | word problem (reasoning) | rectangular room holds $7$ tables of $1$ sq m each, perimeter $16$ m: possible length and width | 0 | 139 |
| 9 | word problem (existence) | is there a triangle with every altitude at most $1$ cm but area $100$ sq cm | 0 | 139 |
| 10 | word problem (reasoning) | twins Satej (walks half the distance, runs half) and Sajib (walks half the time, runs half): do they take equal time | 0 | 139 |

### নমুনা প্রশ্ন — PDF 139-140 — 6 questions (numbering restarts at ১ after অনুশীলনী ৬.৩ Q10)

Sub-headings as printed: **বহুনির্বাচনি প্রশ্ন** (1-4), **সৃজনশীল প্রশ্ন** (5), **সংক্ষিপ্ত-উত্তর প্রশ্ন** (6).

| No. | Type | Description | Sub-parts | PDF |
|---|---|---|---|---|
| 1 | MCQ | which points satisfy $2xy + y = 3$; options (ক) $(1,-1),(2,-1)$ (খ) $(1,1),(-1,-3)$ (গ) $(1,1),(-2,1)$ (ঘ) $(-1,1),(2,-1)$ | 4 options | 139 |
| 2 | MCQ (multiple statement) | $a, b, c$ real, $a > b$, $c \ne 0$: (i) $ac > bc$ when $c > 0$ (ii) $ac < bc$ when $c < 0$ (iii) $\frac{a}{c} > \frac{b}{c}$ when $c > 0$; options (ক) i, ii (খ) i, iii (গ) ii, iii (ঘ) i, ii ও iii | 4 options | 139 |
| 3 | MCQ (shared stem) | stem for 3-4: $x \le \dfrac{x}{4} + 3$. Q3: its solution set; options (ক) $S=\{x \in R : x > 4\}$ (খ) $x < 4$ (গ) $x \le 4$ (ঘ) $x \ge 4$ | 4 options | 139 |
| 4 | MCQ (figure options) | number line of that solution set; options are four number lines with ticks $-2 \ldots 6$: (ক) open circle at $4$ only, no ray; (খ) filled dot at $4$, thick ray to the right; (গ) filled dot at $4$, thick ray to the left; (ঘ) open circle at $4$, thick ray to the right | 4 options (figures) | 139-140 |
| 5 | creative (ক-খ-গ) | stem: Hazrat Shahjalal airport to Singapore airport $2900$ km, Bangladesh Biman max speed $500$ km/h, headwind $60$ km/h on the way to Singapore. (ক) solve $10(3 - 2x) \ge 6(4 - 3x)$ and show on number line; (খ) non-stop flight time Dhaka to Singapore, with number line; (গ) return flight time $x$: express as inequality and solve with a graph | 3 | 140 |
| 6 | short (4 independent parts) | (ক) graph of $y < 3$; (খ) ages of Rita, Mita, Bithi are $x$, $2x$, $3x$, sum at most $54$: Mita's greatest age; (গ) paper of $48$ sq cm, rectangle $x$ cm by $6$ cm cut out: possible $x$; (ঘ) $5$ times a natural number is less than $3$ times it plus $12$: possible values | 4 (ক-ঘ) | 140 |

## Notes for writers

- Misprint, নমুনা প্রশ্ন 5(খ) (PDF 140): the text says «১০ক তে বর্ণিত অসমতা থেকে নির্ণয় কর» although there is no
  question ১০ক; the question is a reworking of অনুশীলনী ৬.২ Q9-10 with new numbers. Treat it as: set up the
  inequality for the flight time from the stem ($2900$ km, effective top speed $500 - 60$ km/h), solve it and show the
  result on a number line. Restate the question faithfully and add one line about the stray reference.
- PDF 137, উদাহরণ ১২: stray wording «অঙ্কন করো হলো» (editing leftover) — irrelevant to the mathematics.
- অনুশীলনী ৬.২ Q2, Q3, Q5, Q7 and the কাজ on PDF 132 are open to interpretation about natural extra conditions
  ($x > 0$, $x - 3 \ge 0$, strict or non-strict sign). State the modelling assumption explicitly in the solution.
- অনুশীলনী ৬.৩ Q5-Q10 are open reasoning problems with no printed answers; they need careful, fully justified
  solutions (Q5 by bounding with the inequalities, Q7 by case analysis on which angle is bisected, Q9 by
  area $= \frac{1}{2} \times$ base $\times$ height, Q10 by comparing the two times algebraically).
- Figures needed: number lines for every question of অনুশীলনী ৬.১ and for নমুনা প্রশ্ন 4, 5(ক), 5(খ); half-plane
  graphs for অনুশীলনী ৬.৩ Q3 (10 graphs), Q4(গ) (intersection of two half-planes) and নমুনা প্রশ্ন 5(গ), 6(ক).

## Mapper's sanity values (NOT from the textbook — computed once with sympy; writers must re-derive and re-verify)

- ৬.১: 1) $y < 8$; 2) $x < 4$; 3) $x > 1$; 4) $z \le 6$; 5) $x \ge -3$; 6) $x \le 6$; 7) $t \ge 3$; 8) $x > 1$.
- ৬.২: 1) $3x + \frac{x+2}{2} < 29$ gives $x < 8$; 2) $4x + (x-3) \le 40$ gives $x \le \frac{43}{5}$; 3) $70x + 20x \le 500$
  gives $x \le \frac{50}{9}$; 4) $\frac{x + (x+120)}{9} \le 100$ gives $x \le 390$; 5) $5x \le 40$ gives $x \le 8$;
  6) mother $x$: $\frac{x}{3} + x + (x+6) \le 90$ gives $x \le 36$, father at most $42$; 7) $14 < x < 17$ (or with $\le$);
  8) $t \ge 50$ s; 9) $t \ge \frac{2900}{800} = \frac{29}{8}$ h; 10) $t \ge \frac{2900}{1000} = \frac{29}{10}$ h; 11) $5x < 2x + 15$ gives $x < 5$.
- কাজ (PDF 132): $140x + 50x \le 1000$ gives $x \le \frac{100}{19}$.
- ৬.৩: 1) (ক); 2) (ঘ); 4) (ক) $3x - 5y > 5$, $x - 3y \le 9$, (খ) $x < 5$; 5) pen $26$, rubber $19$, khata $55$ (unique by
  brute force); 6) $8$ (since $8 \cdot 9 \cdot 10 = 720$ and $9^3 > 720$); 7) only the triangles $90^\circ, 45^\circ, 45^\circ$ and
  $36^\circ, 72^\circ, 72^\circ$ work, so largest $90^\circ$, smallest $36^\circ$; 8) $l + w = 8$, $lw \ge 7$ gives $1 \le l \le 7$
  (whole-metre answer $7$ m by $1$ m); 9) yes, e.g. base $400$ cm with height $0.5$ cm (all sides at least $200$ cm);
  10) not equal: Sajib takes less time whenever running is faster than walking.
- নমুনা প্রশ্ন: 1) (খ); 2) (ঘ); 3) (গ); 4) (গ); 5) (ক) $x \le 3$, (খ) $t \ge \frac{2900}{440} = \frac{145}{22}$ h,
  (গ) $x \ge \frac{2900}{560} = \frac{145}{28}$ h; 6) (খ) $x \le 9$, Mita at most $18$ years, (গ) $0 < x \le 8$, (ঘ) $x < 6$, i.e. $1, 2, 3, 4, 5$.
