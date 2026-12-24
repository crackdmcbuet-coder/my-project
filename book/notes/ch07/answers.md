# অধ্যায় ৭ «ব্যবহারিক জ্যামিতি» — উত্তরমালা (answer key) transcription

## A. What the printed answer key contains

**The textbook answer key (উত্তরমালা, PDF pages 350-359) has NO entry at all for chapter 7.**

- All ten key pages (350-359) were checked. The headings run: অনুশীলনী-১, ২.১, ২.২, ৩.১ … ৩.৫, ৪.১ … ৪.৩, ৫.১, ৫.২
  (PDF p.355), and the very next heading on the same page is **অনুশীলনী ৯.১**. Chapters 6, 7 and 8 (geometry) are skipped
  entirely; the key then continues ৯.২, ১০, ১১.১ … ১৭.
- Therefore:
  - **অনুশীলনী ৭.১** — questions ১-৭ (all sub-parts): NO entry in the key.
  - **অনুশীলনী ৭.২** — questions ১-১৩ (all sub-parts): NO entry in the key.
  - **নমুনা প্রশ্ন** (PDF p.156) — questions ১-৬: NO entry in the key.
- Nothing was illegible; there is simply nothing to transcribe. No `[?]` marks.

Consequence for writers: there is no key to compare with. Do NOT write the line
"(পাঠ্যবইয়ের উত্তরমালায় … দেওয়া আছে।)" anywhere in this chapter. Verify every numeric result yourself (python/sympy).

## B. Reference answers computed by the mapper (NOT from the textbook key)

These are independently computed (python) so that writers and reviewers have something to check against.
They are not printed in the book.

### অনুশীলনী ৭.২ — MCQ and numeric sub-parts

| প্রশ্ন | উত্তর (computed) | কারণ |
|---|---|---|
| ১ | (খ) $40^\circ$ ও $50^\circ$ | সমকোণী ত্রিভুজের সূক্ষ্মকোণ দুইটির সমষ্টি $90^\circ$; only $40+50=90$ ($60+36=96$, $30+70=100$, $80+20=100$) |
| ২ | (গ) $6$ | third side $x$ must satisfy $9-4 < x < 9+4$, i.e. $5 < x < 13$; of $4, 5, 6, 13$ only $6$ works |
| ৩ | (ঘ) $i$, $ii$ ও $iii$ | all three are in the textbook's list of five data sets that fix a quadrilateral (PDF p.149) |
| ১২ (ক) | $3$ সেমি | $\sqrt{5^2-4^2}=3$ |
| ১২ (গ) | square of side $3$ সেমি | perimeter of the triangle $=3+4+5=12$ সেমি, so side $=12\div 4=3$ সেমি |
| ১৩ (ক) | $\angle D = 100^\circ$ | $360^\circ-(85^\circ+80^\circ+95^\circ)$ |

### নমুনা প্রশ্ন (PDF p.156) — MCQ

| প্রশ্ন | উত্তর (computed) | কারণ |
|---|---|---|
| ১ | (গ) $162$ | $\dfrac12\times 18\times 18=162$ বর্গ সেমি |
| ২ | (ঘ) $i$, $ii$ ও $iii$ | all three are properties of a rhombus |
| ৩ | (গ) $\sqrt{13}$ — **with a caveat** | $BE=\sqrt{BF^2+EF^2}=\sqrt{2^2+3^2}=\sqrt{13}$. The question as printed asks for the diagonal $BD$, and $BD=2BE=2\sqrt{13}$, which is NOT among the options (ক) $1$ (খ) $\sqrt5$ (গ) $\sqrt{13}$ (ঘ) $5$. Evidently a misprint: either $BE$ was meant or the option should be $2\sqrt{13}$. The writer must say this explicitly. |
| ৪ | (খ) $24$ | $F$ is the midpoint of $AB$ ($EF\perp AB$, $E$ the centre), so $AB=2BF=4$ সেমি, $BC=2EF=6$ সেমি, area $=4\times 6=24$ বর্গ সেমি |

### Lengths useful for checking figures (computed, approximate)

All other questions of the chapter are constructions — their "answer" is the figure + অঙ্কনের বিবরণ (+ প্রমাণ).
The numbers below let a writer check that a drawn figure is true to scale (1 সেমি = any fixed number of px).

**অনুশীলনী ৭.১**

- ১(ক) sides $3,\ 3.5,\ 2.8$ — a valid triangle.
- ১(খ) sides $4,\ 3$, included angle $60^\circ$ → third side $=\sqrt{13}\approx 3.61$.
- ১(গ) angles $60^\circ, 45^\circ$ on a side of $5$ → third angle $75^\circ$; other sides $\approx 4.48$ (opposite $60^\circ$) and $\approx 3.66$ (opposite $45^\circ$).
- ১(ঘ) angles $60^\circ, 45^\circ$, side opposite $45^\circ$ is $5$ → third angle $75^\circ$; side opposite $60^\circ\approx 6.12$, side opposite $75^\circ\approx 6.83$.
- ১(ঙ) sides $4.5$ and $3.5$, angle opposite the $3.5$ side is $30^\circ$: since $4.5\sin 30^\circ=2.25 < 3.5 < 4.5$ the arc cuts the ray in **two** points → **two triangles** (third side $\approx 6.58$ or $\approx 1.22$; the angle opposite $4.5$ is $\approx 40.0^\circ$ or $\approx 140.0^\circ$). Same situation as the textbook's basic figure no. 5 (points $C$ and $C'$).
- ১(চ) hypotenuse $6$, one side $4$ → other side $=\sqrt{20}=2\sqrt5\approx 4.47$.
- ২(ক) base $3.5$, base angle $60^\circ$, sum of other two sides $8$ → the side on the $60^\circ$ angle $=4.14$, the other $=3.86$.
- ২(খ) base $5$, base angle $45^\circ$, difference $1$ → the side on the $45^\circ$ angle $\approx 4.73$, the other $\approx 3.73$.
- ২(গ) base angles $60^\circ, 45^\circ$, perimeter $12$ → base $\approx 4.57$, side opposite $60^\circ\approx 4.09$, side opposite $45^\circ\approx 3.34$.

**Textbook examples (for the theory writers)**

- উদাহরণ ১: $\angle B=60^\circ$, $\angle C=45^\circ$, perimeter $11$ → $BC\approx 4.18$, $CA\approx 3.75$, $AB\approx 3.06$.
- উদাহরণ ২: base $3$, base angle $45^\circ$, sum $6$ → side on the $45^\circ$ angle $\approx 3.48$, the other $\approx 2.52$; (গ) square of perimeter $2s=12$, side $3$.
- উদাহরণ ৪: $\angle B=60^\circ$, $\angle C=45^\circ$, perimeter $13$ → $BC\approx 4.95$, $CA\approx 4.43$, $AB\approx 3.62$; (গ) rhombus side $\dfrac{13}{3}\approx 4.33$, angle $60^\circ$.

**অনুশীলনী ৭.২**

- ৪(ক) with $BC=3$, $BA=3.5$, $\angle B=45^\circ$: $AC\approx 2.53$; then $AD=2.5$, $CD=3$ is possible ($2.5+3 > 2.53$).
- ৪(খ) sides $3.5, 4, 2.5, 3.5$, diagonal $5$: triangles $(5, 3.5, 4)$ and $(5, 2.5, 3.5)$ both exist.
- ৪(গ) sides $3.2, 3, 3.5$, diagonals $2.8, 4.5$: with $AB=3.2$, $AD=3$, $BD=4.5$, then $DC=3.5$, $AC=2.8$ gives a convex quadrilateral (fourth side $BC\approx 1.06$); the other assignment $BD=2.8$, $AC=4.5$ also works ($BC\approx 1.31$). The question does not say which diagonal is which — the writer must state the assumption.
- ৪(ঘ) e.g. $BC=3$, $BA=3.5$, $CD=4$, $\angle B=60^\circ$, $\angle C=135^\circ$ → $AD\approx 4.08$.
- ৫(ক) diagonals $4$ and $6.5$, angle $45^\circ$ → sides $\approx 2.32$ and $\approx 4.87$.
- ৫(খ) side $4$, diagonals $5$ and $6.5$ (halves $2.5$, $3.25$; $2.5+3.25 > 4$) → other side $\approx 4.20$, angle between the diagonals $\approx 87.1^\circ$.
- ৭ $OA=4$, $OB=5$, $OC=3.5$, $OD=4.5$, $\angle AOB=80^\circ$ → $AB\approx 5.84$, $BC\approx 6.58$, $CD\approx 5.20$, $DA\approx 6.52$.
- ৮ rhombus side $3.5$, angle $45^\circ$ → diagonals $\approx 2.68$ and $\approx 6.47$.
- ১৩(খ) $AB=4$, $BC=5$, $\angle A=85^\circ$, $\angle B=80^\circ$, $\angle C=95^\circ$ → $AD\approx 4.70$, $CD\approx 2.73$, $\angle D=100^\circ$.
- ১৩(গ) parallelogram with sides $4$, $5$ and included angle $80^\circ$ → diagonals $\approx 5.84$ and $\approx 6.92$.

**নমুনা প্রশ্ন**

- ৫(খ) trapezium, parallel sides $6$ and $4$, angles $60^\circ$ and $50^\circ$ on the longer side → height $\approx 1.41$, slant sides $\approx 1.63$ (at the $60^\circ$ angle) and $\approx 1.84$ (at the $50^\circ$ angle).
- ৫(গ) parallelogram with diagonals $4$ and $6$, angle between them $50^\circ$ → sides $\approx 2.30$ and $\approx 4.55$.
- ৬(ক) $DE=DF=4$, $\angle EDF=50^\circ$ → $EF\approx 3.38$, base angles $65^\circ$.
- ৬(খ) $PQ=PR=5$, $QR=6$ → height from $P$ is $4$.
