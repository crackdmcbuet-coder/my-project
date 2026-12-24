# অধ্যায় ৪ «জ্যামিতিক অঙ্কন» — পাঠ্যবইয়ে ছাপা উত্তর (answer key transcription)

Source: PDF pages 87-100 (printed pages 82-95), read page by page; pages 89, 90, 98, 99, 100 re-read at 200 dpi.

## A. What the textbook prints

**The textbook prints NO answers for this chapter's exercises.**

- There is no উত্তরমালা at the back of the book (PDF 338-342 is an appendix).
- অনুশীলনী ৪ (PDF 98-99): questions 1-14 are printed with no answers beside or after them.
- নমুনা প্রশ্ন (PDF 99-100): MCQ 1-4, creative question 5 and short-answer question 6 are printed with no
  answers, no ticked options, no hints.

### Questions with NO entry in any key (= all of them)

| Exercise | Questions without a printed answer |
|---|---|
| অনুশীলনী ৪ | 1, 2, 3, 4, 5, 6, 7(ক), 7(খ), 8, 9, 10, 11, 12, 13(ক), 13(খ), 13(গ), 14(ক), 14(খ), 14(গ) |
| নমুনা প্রশ্ন | 1, 2, 3, 4 (MCQ); 5(ক), 5(খ), 5(গ) (creative); 6(ক), 6(খ), 6(গ) (short answer) |

### The only numeric result printed anywhere in the chapter (theory, not an exercise)

| Place | PDF page | Printed result |
|---|---|---|
| উদাহরণ 3 (tangents from a point $5$ cm from the centre of a circle of radius $2$ cm) | 98 | "পরিমাপ করে পাই" $PQ = PR = 4.6$ সে.মি. |

Nothing in this chapter was illegible; no [?] marks are needed.

---

## B. Reference values computed by the mapper — NOT textbook answers

These are my own results (sympy + an independent second check). They are given only so that writers have something
to compare against; each writer must still derive and verify independently. Never cite them as "the textbook answer".

### Theory items

| Item | Result | Check |
|---|---|---|
| উদাহরণ 1 ($BC=5$, $\angle B=60^\circ$, $AB+AC=7$) | $AB=\dfrac{8}{3}\approx 2.67$, $AC=\dfrac{13}{3}\approx 4.33$ সে.মি. | cosine rule: $(7-c)^2=25+c^2-5c \Rightarrow c=\dfrac83$ |
| উদাহরণ 2 ($BC=7.5$, $\angle B=45^\circ$, $AB-AC=2.5$) | $AB\approx 8.92$, $AC\approx 6.42$ সে.মি. | cosine rule |
| উদাহরণ 3 | exact tangent length $\sqrt{5^2-2^2}=\sqrt{21}\approx 4.58$ সে.মি. — agrees with the printed measured value $4.6$ | Pythagoras |
| কাজ PDF 93 (খ) ($BC=4.6$, $\angle B=45^\circ$, $AB+CA=8.2$) | $AB\approx 4.66$, $CA\approx 3.54$ সে.মি. | cosine rule |
| কাজ PDF 93 (গ) (legs $3$, $4$) | hypotenuse $=\sqrt{3^2+4^2}=5$ সে.মি. | Pythagoras |
| কাজ PDF 93 (ঘ) ($BC=4.5$, $\angle B=45^\circ$, $AB-AC=2.5$) | $AB\approx 10.26$, $AC\approx 7.76$ সে.মি. | cosine rule |
| কাজ PDF 93 (ঙ) (perimeter $12$, $\angle B=60^\circ$, $\angle C=45^\circ$) | $\angle A=75^\circ$; $BC\approx 4.57$, $CA\approx 4.09$, $AB\approx 3.34$ সে.মি. | sine rule, sum $=12$ |
| কাজ PDF 98 (ক) (sides $5, 12, 13$; incircle) | right triangle; inradius $r=\dfrac{\text{area}}{s}=\dfrac{30}{15}=2$ সে.মি. | also $r=\dfrac{5+12-13}{2}=2$ |
| কাজ PDF 98 (খ) (sides $6.5, 7, 7.5$; circumcircle) | area $=21$; circumradius $R=\dfrac{abc}{4K}=\dfrac{341.25}{84}=4.0625\approx 4.1$ সে.মি. | coordinates → same $R$ |

### অনুশীলনী ৪

Questions 1-12 are general constructions (no numbers): the "answer" is the construction + proof. Sketches of valid
constructions are in outline.md.

| Q | Result | Check |
|---|---|---|
| 12 | Required chord $CD$ = the chord through $P$ perpendicular to $OP$ (then $CP=PD$, and $CP\cdot PD=AP\cdot PB$ gives $CP^2=AP\cdot PB$) | intersecting-chords theorem |
| 13(খ) | circumradius $R=\dfrac{36}{\sqrt{119}}\approx 3.3$ সে.মি. (height $=\dfrac{\sqrt{119}}{2}\approx 5.45$, area $=\dfrac{5\sqrt{119}}{4}\approx 13.64$) | $R=\dfrac{abc}{4K}$ and coordinate computation both give $3.3001$ |
| 14(গ) | each tangent $=\sqrt{5^2-3^2}=4$ সে.মি.; sum of the two tangents $=8$ সে.মি. | Pythagoras in $\triangle OPT$ ($OP\perp PT$) |

### নমুনা প্রশ্ন

| Q | Result | Check |
|---|---|---|
| 1 | (গ) $27$ — sides of the triangle of centres are $3.5+4.5$, $4.5+5.5$, $5.5+3.5$; perimeter $=2(3.5+4.5+5.5)=27$ | direct sum $8+10+9=27$ |
| 2 | (ঘ) i, ii ও iii — $\angle C=30^\circ \Rightarrow \angle CBD=60^\circ$; $AD=AB\cos 60^\circ=\dfrac{AB}{2}$; both triangles have angles $30^\circ,60^\circ,90^\circ$ | each statement checked |
| 3 | (খ) $45^\circ$ — $AC=AE=6$, $CE=6\sqrt2 \Rightarrow \angle CAE=90^\circ$, so $\angle CAD=90^\circ$; with $AC=AD$, $\angle ADC=45^\circ$ | $6^2+6^2=(6\sqrt2)^2$ |
| 4 | (খ) $1:1$ — both areas $=\dfrac12\cdot 6\cdot 6=18$ | equal bases $AD=AE$ on line $DE$, same height from $C$ |
| 5(ক) | height $=\sqrt{5^2-3^2}=4$ সেমি | Pythagoras |
| 5(খ) | incircle; its radius (not asked, useful for the figure) $=\dfrac{12}{8}=1.5$ সেমি | area $12$, $s=8$ |
| 5(গ) | construction; the given circle has diameter $6$ সেমি, i.e. radius $3$ সেমি (সম্পাদ্য 7) | — |
| 6(ক) | circumcircle of the $4, 5, 6$ triangle; radius (not asked) $=\dfrac{8}{\sqrt7}\approx 3.02$ সেমি | $R=\dfrac{abc}{4K}$, $K=\dfrac{15\sqrt7}{4}$ |
| 6(খ) | construction (সম্পাদ্য 1 with $a=5$, $h=4$, $x=60^\circ$); $AB=\dfrac{4}{\sin 60^\circ}\approx 4.62$, foot of height $\approx 2.31$ from $B$ | trigonometry |
| 6(গ) | construction; circle radius $3$ সেমি; the external point is not specified — the writer chooses its distance (e.g. $5$ সেমি from the centre, tangent length $4$ সেমি) | — |
