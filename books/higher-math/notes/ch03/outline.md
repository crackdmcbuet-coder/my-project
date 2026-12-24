# অধ্যায় ৩ «জ্যামিতি» — outline (উচ্চতর গণিত, নবম-দশম)

PDF pages 68-86 (printed page = PDF page − 5, i.e. printed 63-81). Chapter 4 starts on PDF 87.
There is **no "কাজ" box** anywhere in this chapter, **no সম্পাদ্য**, and only **one worked example** (উদাহরণ ১).
The textbook prints **no answers** for this chapter (see answers.md).

## (a) THEORY

### Block A — পিথাগোরাস সম্পর্কিত আলোচনা (PDF 68-70)

| PDF | Item |
|---|---|
| 68 | Chapter title «জ্যামিতি (Geometry)»; intro paragraph (why Pythagoras + লম্ব অভিক্ষেপ are needed) |
| 68 | Learning outcomes (5 bullets): লম্ব অভিক্ষেপের ধারণা; পিথাগোরাসভিত্তিক উপপাদ্য প্রমাণ ও প্রয়োগ; পরিকেন্দ্র-ভরকেন্দ্র-লম্ববিন্দু সম্পর্কিত উপপাদ্য; ব্রহ্মগুপ্তের উপপাদ্য; টলেমির উপপাদ্য |
| 68 | Heading **পিথাগোরাস সম্পর্কিত আলোচনা**; history: Pythagoras (খ্রিষ্টপূর্ব 570-495), about 600 BC; Egyptian land surveyors knew it about 1000 years earlier; the book gives NO proof here (two proofs were given in junior secondary) |
| 68 | **উপপাদ্য ১ (পিথাগোরাসের উপপাদ্য)** — statement only: অতিভুজের উপর বর্গক্ষেত্র = অপর দুই বাহুর উপর বর্গক্ষেত্রদ্বয়ের সমষ্টি |
| 69 | Figure: right triangle $ABC$, $\angle BAC = 90^\circ$, hypotenuse $BC = a$, $CA = b$, $AB = c$, with the three squares $BB'C''C$ (area $a^2$), $AA'B''B$ (area $c^2$), $CC'A''A$ (area $b^2$) drawn dashed; $BC^2 = AB^2 + AC^2$, i.e. $a^2 = b^2 + c^2$ |
| 69 | Numeric illustration: $b = 8$ সে.মি., $c = 6$ সে.মি. $\Rightarrow a = 10$ সে.মি.; any two sides give the third |
| 69 | **উপপাদ্য ২ (পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য)** — statement only + figure ($BC = a$, $CA = b$, $AB = c$, right angle at $A$): $BC^2 = AB^2 + AC^2 \Rightarrow \angle BAC$ সমকোণ |
| 69-70 | Numeric illustration of the converse: $AB = 6$, $BC = 10$, $CA = 8$ সে.মি.; $36 + 64 = 100 \Rightarrow \angle BAC = 90^\circ$ |
| 70 | **বিন্দুর লম্ব অভিক্ষেপ (Orthogonal Projection of a Point)** — definition: foot $P'$ of the perpendicular $PP'$ from $P$ to line $XY$; the projection of a point is a point. Figure: line $XY$ with $P \to P'$, $A \to A'$, $B \to B'$, and $C$ on $BB'$ with $AC \parallel XY$ |
| 70 | **রেখাংশের লম্ব অভিক্ষেপ (Orthogonal Projection of a Line)** — $A'B'$ is the projection of $AB$ on $XY$; if $AB \parallel XY$ then $AB = A'B'$; a line perpendicular to $XY$ projects to a single point (length $0$) |
| 70 | **দ্রষ্টব্য** (3 numbered facts): ১. foot of the perpendicular = projection of the point; ২. projection of a perpendicular segment is a point of length zero; ৩. projection of a parallel segment has the same length as the segment |

### Block B — কতিপয় গুরুত্বপূর্ণ উপপাদ্য (PDF 71-75)

| PDF | Item |
|---|---|
| 71 | Heading **কতিপয় গুরুত্বপূর্ণ উপপাদ্য** (theorems built on Pythagoras + projection) |
| 71 | **উপপাদ্য ৩** (স্থূলকোণী ত্রিভুজ; পিথাগোরাসের বিস্তৃতি) — statement, বিশেষ নির্বচন, figure ($\angle BCA$ স্থূলকোণ, $D$ on $BC$ produced, $AD \perp BD$, $CD$ = projection of $AC$ on $BC$ produced), full proof: $AB^2 = AC^2 + BC^2 + 2 \cdot BC \cdot CD$ |
| 71-72 | **উপপাদ্য ৪** (সূক্ষ্মকোণের বিপরীত বাহু) — statement (71); বিশেষ নির্বচন, bracketed note (the perpendicular could equally be drawn from $B$ to $AC$), TWO figures (left: $D$ between $C$ and $B$; right: $D$ on $CB$ produced beyond $B$), full proof with both cases $BD = BC - CD$ and $BD = CD - BC$: $AB^2 = AC^2 + BC^2 - 2 \cdot BC \cdot CD$ (72) |
| 72-73 | **মন্তব্য** ১. right angle $\Rightarrow$ projection $CD = 0$, so $AB^2 = AC^2 + BC^2$ (72); ২. উপপাদ্য ৩ ও ৪ are corollaries (অনুসিদ্ধান্ত) of উপপাদ্য ১ (73) |
| 73 | **গৃহীত সিদ্ধান্তসমূহ** for $\triangle ABC$: ক) $\angle ACB$ স্থূলকোণ $\Rightarrow AB^2 > AC^2 + BC^2$ [উপপাদ্য ৩]; খ) সমকোণ $\Rightarrow AB^2 = AC^2 + BC^2$ [উপপাদ্য ১]; গ) সূক্ষ্মকোণ $\Rightarrow AB^2 < AC^2 + BC^2$ [উপপাদ্য ৪] |
| 73 | History: Apollonius (খ্রিষ্টপূর্ব 240-190) |
| 73-74 | **উপপাদ্য ৫ (অ্যাপোলোনিয়াসের উপপাদ্য)** — statement, বিশেষ নির্বচন ($AD$ median, $BD = CD$), TWO figures (foot $E$ of the altitude inside $BC$ / on $BC$ produced), proof using উপপাদ্য ৩ on $\triangle ABD$ and উপপাদ্য ৪ on $\triangle ACD$: $AB^2 + AC^2 = 2(AD^2 + BD^2)$ |
| 74 | **ত্রিভুজের বাহু ও মধ্যমার সম্পর্ক** — figure with medians $AD = d$, $BE = e$, $CF = f$, sides $BC = a$, $CA = b$, $AB = c$; derivation $d^2 = \dfrac{2(b^2+c^2)-a^2}{4}$, $e^2 = \dfrac{2(c^2+a^2)-b^2}{4}$, $f^2 = \dfrac{2(a^2+b^2)-c^2}{4}$; sides known $\Rightarrow$ medians known |
| 74-75 | $d^2 + e^2 + f^2 = \dfrac34(a^2+b^2+c^2)$, i.e. $3(a^2+b^2+c^2) = 4(d^2+e^2+f^2)$ + its statement in words (75) |
| 75 | Right-triangle special case ($\angle ACB = 90^\circ$, $AB = c$ hypotenuse): $2(d^2+e^2+f^2) = 3c^2$ + statement in words |

### Block C — ত্রিভুজ ও বৃত্তবিষয়ক উপপাদ্য: সদৃশতা (PDF 76-78)

| PDF | Item |
|---|---|
| 76 | Heading **ত্রিভুজ ও বৃত্তবিষয়ক উপপাদ্য**; intro (similarity is prerequisite) |
| 76 | **কোণের ক্ষেত্রে সদৃশতা** — definition of সদৃশকোণী বহুভুজ |
| 76 | **বাহুর অনুপাতের ক্ষেত্রে সদৃশতা** — definition of সদৃশ (similar) বহুভুজ: ক) corresponding angles equal AND খ) corresponding sides proportional |
| 76 | Figure: rectangle $ABCD$ ($x \times 2x$), square $EFGH$ (side $x$), rhombus $KLMN$ (side $x$); observations ক) rectangle & square are equiangular but not similar; খ) square & rhombus have proportional sides but unequal angles, not similar |
| 76-77 | For triangles one condition forces the other. Terms **অনুরূপ কোণ**, **অনুরূপ বাহু**: ক) equiangular triangles; খ) triangles with two sides proportional; গ) triangles are named in order of corresponding vertices ($\triangle ABC$, $\triangle DEF$) (77) |
| 77 | **উপপাদ্য ৬** — দুটি ত্রিভুজ সদৃশকোণী হলে অনুরূপ বাহুগুলো সমানুপাতিক: $\dfrac{AB}{DE} = \dfrac{AC}{DF} = \dfrac{BC}{EF}$ (statement + figure only, no proof) |
| 77 | **অনুসিদ্ধান্ত ১** — সদৃশকোণী ত্রিভুজ সদৃশ; **মন্তব্য**: two equal angles are enough (angle sum = 2 right angles) |
| 77 | **উপপাদ্য ৭** — বাহুগুলো সমানুপাতিক হলে অনুরূপ বাহুর বিপরীত কোণগুলো সমান (statement + figure only); উপপাদ্য ৬ and ৭ are converses of each other |
| 78 | **উপপাদ্য ৮** — one angle equal and the sides containing it proportional $\Rightarrow$ similar ($\angle A = \angle D$, $\dfrac{AB}{DE} = \dfrac{AC}{DF}$) (statement + figure only) |
| 78 | **উপপাদ্য ৯** — ratio of areas of similar triangles = ratio of squares on corresponding sides: $\dfrac{\triangle ABC}{\triangle DEF} = \dfrac{BC^2}{EF^2} = \dfrac{AB^2}{DE^2} = \dfrac{AC^2}{DF^2}$ (statement + figure only) |

### Block D — ত্রিভুজের পরিকেন্দ্র, ভরকেন্দ্র ও লম্ববিন্দু (PDF 78-80)

| PDF | Item |
|---|---|
| 78 | Sub-heading **ত্রিভুজের পরিকেন্দ্র, ভরকেন্দ্র ও লম্ববিন্দু**; definitions: **পরিকেন্দ্র** (perpendicular bisectors of two sides meet; the third passes through it too), **ভরকেন্দ্র** (medians meet; divided $2:1$), **লম্ববিন্দু** (altitudes meet) |
| 79 | Stated fact (no proof): distance from the orthocentre to a vertex = $2 \times$ perpendicular distance from the circumcentre to the side opposite that vertex ($OA = 2SP$) |
| 79-80 | **উপপাদ্য ১০** — পরিকেন্দ্র, ভরকেন্দ্র ও লম্ববিন্দু সমরেখ. বিশেষ নির্বচন ($O$ = লম্ববিন্দু, $S$ = পরিকেন্দ্র, $AP$ median, $OS$ meets $AP$ at $G$, $SP \perp BC$); figure: circumcircle, altitudes $AD$ and $BE$, median $AP$, points $S, G, O, P, D, E$; proof via $AD \parallel SP$, $\triangle AGO \sim \triangle PGS$, $AG : GP = 2 : 1 \Rightarrow G$ is the centroid |
| 80 | **দ্রষ্টব্য** ক) **নববিন্দুবৃত্ত (Nine Point Circle)** — midpoints of the 3 sides, feet of the 3 altitudes, midpoints of the 3 segments joining vertices to the orthocentre lie on one circle; খ) its centre = midpoint of the segment joining orthocentre and circumcentre; গ) its radius = half the circumradius |

### Block E — ব্রহ্মগুপ্ত ও টলেমির উপপাদ্য, উদাহরণ ১ (PDF 80-84)

| PDF | Item |
|---|---|
| 80-81 | **উপপাদ্য ১১ (ব্রহ্মগুপ্তের উপপাদ্য)** — cyclic quadrilateral with perpendicular diagonals: the perpendicular from their intersection to one side bisects the opposite side. বিশেষ নির্বচন ($AC \perp BD$ at $M$, $ME \perp BC$, $EM$ produced meets $AD$ at $F$; prove $AF = FD$), figure (angle marks $x$, $y$), proof: $\angle CBD = \angle CAD$ (same arc $CD$), $\angle CBM = \angle CME$ (both complements of $\angle BME$), $\angle CME = \angle FMA$ (বিপ্রতীপ) $\Rightarrow AF = FM$; similarly $FD = FM$ |
| 81-82 | **উপপাদ্য ১২ (টলেমির উপপাদ্য)** — cyclic quadrilateral $ABCD$: $AC \cdot BD = AB \cdot CD + BC \cdot AD$. Figure, বিশেষ নির্বচন, construction inside the proof (taking $\angle BAC < \angle DAC$, draw $\angle DAP = \angle BAC$ with $P$ on $BD$), $\triangle ABP \sim \triangle ACD \Rightarrow AC \cdot BP = AB \cdot CD$ (1); $\triangle ABC \sim \triangle APD \Rightarrow AC \cdot PD = BC \cdot AD$ (2); add, $BP + PD = BD$ |
| 82-84 | **উদাহরণ ১** (creative-question format, the only worked example) — $\triangle PQR$, $\angle PQR = 90^\circ$, $D, E, F$ midpoints of $PQ, QR, PR$. ক) draw the figure and mark the centroid $G$; খ) prove $PR^2 = PE^2 + QE^2 + 2RE^2$; গ) if $QF \perp PR$ prove $QF^2 = PF \cdot RF$ (via $\triangle PQF \sim \triangle QFR$). Solution with three figures (82, 83, 83) |

## (b) EXERCISES

### অনুশীলনী ৩.১ — PDF 75 — 7 questions, all proofs, no figures printed

| No. | Type | Description | Sub-parts | PDF |
|---|---|---|---|---|
| ১ | proof | $\angle B = 60^\circ \Rightarrow AC^2 = AB^2 + BC^2 - AB \cdot BC$ | 0 | 75 |
| ২ | proof | $\angle B = 120^\circ \Rightarrow AC^2 = AB^2 + BC^2 + AB \cdot BC$ | 0 | 75 |
| ৩ | proof | $\angle C = 90^\circ$, $D$ midpoint of $BC$: $AB^2 = AD^2 + 3BD^2$ | 0 | 75 |
| ৪ | proof (দেখাও) | altitudes $AD \perp BC$, $BE \perp AC$: $BC \cdot CD = AC \cdot CE$ | 0 | 75 |
| ৫ | proof (hint given) | $P, Q$ trisect $BC$: $AB^2 + AC^2 = AP^2 + AQ^2 + 4PQ^2$ | 0 | 75 |
| ৬ | proof (hint given) | $AB = AC$, $P$ on base $BC$: $AB^2 - AP^2 = BP \cdot PC$ | 0 | 75 |
| ৭ | proof (hint given) | medians meet at $G$: $AB^2 + BC^2 + AC^2 = 3(GA^2 + GB^2 + GC^2)$ | 0 | 75 |

### অনুশীলনী ৩.২ — PDF 84-85 — 8 questions, no figures printed

| No. | Type | Description | Sub-parts | PDF |
|---|---|---|---|---|
| ১ | proof | $P$ on circumcircle, $PD \perp BC$, $PE \perp CA$, $ED$ meets $AB$ at $O$: $PO \perp AB$ (Simson line) | 0 | 84 |
| ২ | proof | $\angle C = 90^\circ$, $CD \perp$ hypotenuse: $CD^2 = AD \cdot BD$ | 0 | 84 |
| ৩ | proof (hint given) | altitudes meet at $O$: $AO \cdot OD = BO \cdot OE = CO \cdot OF$ | 0 | 84 |
| ৪ | proof | semicircle on diameter $AB$, chords $AC$, $BD$ meet at $P$: $AB^2 = AC \cdot AP + BD \cdot BP$ | 0 | 84 |
| ৫ | proof | isosceles $ABC$, altitude $AD$, circumradius $R$: $AB^2 = 2R \cdot AD$ | 0 | 84 |
| ৬ | proof (দেখাও) | bisector of $\angle A$ meets $BC$ at $D$, circumcircle at $E$: $AD^2 = AB \cdot AC - BD \cdot DC$ | 0 | 84 |
| ৭ | proof (দেখাও) | $BE \perp AC$, $CF \perp AB$: $\triangle ABC : \triangle AEF = AB^2 : AE^2$ | 0 | 85 |
| ৮ | creative (ক-খ-গ) | $\triangle PQR$, medians $PM, QN, RS$ meet at $O$: ক) name of $O$ and ratio on $PM$; খ) establish $PQ^2 + PR^2 = 2(PM^2 + QM^2)$; গ) sum of squares of sides $= 3 \times$ sum of squares of distances from $O$ to the vertices | 3 | 85 |

### নমুনা প্রশ্ন — PDF 85-86 — 6 questions (own numbering ১-৬, three printed sub-headings)

| No. | Type | Description | Sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ (বহুনির্বাচনি) | equilateral triangle, median $3$ সে.মি., find side; options ক) $4.5$ খ) $3.46$ গ) $3.35$ ঘ) $2.59$ সে.মি. | 0 | 85 |
| ২ | MCQ (i, ii, iii type) — **printed incomplete** | $\triangle ABC$: (i) স্থূলকোণ $\Rightarrow AB^2 > AC^2 + BC^2$; (ii) সমকোণ $\Rightarrow AB^2 = AC^2 + BC^2$; (iii) সূক্ষ্মকোণ $\Rightarrow AB^2 < AC^2 + BC^2$. The line "নিচের কোনটি সঠিক?" and the four options are NOT printed | 0 (3 statements) | 85 |
| — | shared stem for ৩-৪ | figure: $\triangle ABC$ in its circumcircle, $D, E, F$ midpoints of $BC, AC, AB$; $AD, BE, CF$ meet at $G$ | — | 85 |
| ৩ | MCQ | name of point $G$; options ক) লম্ববিন্দু খ) অন্তঃকেন্দ্র গ) ভরকেন্দ্র ঘ) পরিকেন্দ্র | 0 | 85 |
| ৪ | MCQ | which relation supports Apollonius; options ক) $AB^2+AC^2=BC^2$ খ) $AB^2+AC^2=2(AD^2+BD^2)$ গ) $AB^2+AC^2=2(AG^2+GD^2)$ ঘ) $AB^2+AC^2=2(BD^2+CD^2)$ | 0 | 86 |
| ৫ | creative (সৃজনশীল, ক-খ-গ) with figure | $S$ = পরিকেন্দ্র, $O$ = লম্ববিন্দু of $\triangle ABC$, $AP$ median, $BC = a$, $AC = b$, $AB = c$. ক) draw the figure and mark the projection of $BE$ on $BC$; খ) show $S, G, O$ are collinear; গ) if $\angle C$ acute establish $a \cdot CD = b \cdot CE$ | 3 | 86 |
| ৬ | short (সংক্ষিপ্ত-উত্তর) | ক) sides $4, 5, 6$ সেমি: sum of squares of the medians; খ) right triangle, sum of squares of medians $37.5$ বর্গ একক: hypotenuse; গ) equilateral triangle, circumradius $3$ সে.মি.: side | 3 | 86 |

## Notes for writers

1. **No কাজ boxes, no সম্পাদ্য, one উদাহরণ.** Do not invent `task` boxes.
2. **Theorems ১, ২, ৬, ৭, ৮, ৯ are stated without proof** in the textbook; উপপাদ্য ৩, ৪, ৫, ১০, ১১, ১২ have full proofs.
3. **উপপাদ্য ১০** relies on $OA = 2SP$, which the book states (PDF 79, top) but does not prove.
4. **উপপাদ্য ৪ and ৫ each have two figures / two cases** (foot of the perpendicular inside the side, or on the side produced).
5. **উদাহরণ ১ (গ):** in the stem $F$ is the midpoint of $PR$, but in part গ the textbook's solution redraws the
   triangle with $F$ as the foot of the perpendicular from $Q$ (not at the midpoint). The identity $QF^2 = PF \cdot RF$
   holds for the foot of the perpendicular in any right triangle.
6. **নমুনা প্রশ্ন ২ is printed without its question line and options** (PDF 85). All three statements are true.
7. **নমুনা প্রশ্ন ৩-৪ depend on the figure on PDF 85**; **নমুনা প্রশ্ন ৫ depends on the figure on PDF 86**
   (circumcircle; $R$ = foot of the perpendicular from $S$ to $AB$, $P$ = midpoint of $BC$ with $SP \perp BC$,
   $D$ = foot of the altitude from $A$, $E$ = foot of the altitude from $B$, $G$ on $AP$ and on $SO$).
8. **নমুনা প্রশ্ন ৫ (খ) is exactly উপপাদ্য ১০**; **অনুশীলনী ৩.২ প্রশ্ন ৮ (খ) is উপপাদ্য ৫** applied to $\triangle PQR$ with median $PM$;
   ৮ (গ) is the same fact as অনুশীলনী ৩.১ প্রশ্ন ৭.
9. The heading "নমুনা প্রশ্ন" does not start with "অনুশীলনী"; its questions are numbered ১-৬ continuously across the
   sub-headings বহুনির্বাচনি প্রশ্ন (১-৪), সৃজনশীল প্রশ্ন (৫), সংক্ষিপ্ত-উত্তর প্রশ্ন (৬).
10. Notation used by the book: $BC = a$, $CA = b$, $AB = c$; medians $AD = d$, $BE = e$, $CF = f$;
    $O$ = লম্ববিন্দু, $S$ = পরিকেন্দ্র, $G$ = ভরকেন্দ্র; products written $BC \cdot CD$.
