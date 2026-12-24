# অধ্যায় ৭ «ব্যবহারিক জ্যামিতি (Practical Geometry)» — outline

PDF pages 141-156 (printed pages 136-151; printed = PDF − 5). Chapter 8 starts on PDF p.157.
The chapter has no উপপাদ্য and no অনুসিদ্ধান্ত; it has 5 সম্পাদ্য, 4 উদাহরণ, 5 কাজ boxes, 2 numbered exercises and a
"নমুনা প্রশ্ন" block. The answer key has no entries for this chapter (see answers.md).

## (a) THEORY

### Chapter opening — PDF p.141
- Title: অধ্যায় ৭ ব্যবহারিক জ্যামিতি (Practical Geometry).
- Intro idea: earlier, figures for theorems did not have to be exact; an architect drawing a house plan or an engineer
  drawing machine parts needs exact figures; such geometric drawing uses only স্কেল (ruler) and পেন্সিল কম্পাস.
  Earlier classes: triangles and quadrilaterals with ruler and compass; this chapter: special triangle and quadrilateral constructions.
- Learning goals (3 bullets): (1) explain triangles and quadrilaterals with figures; (2) construct a triangle from given data;
  (3) construct a quadrilateral, parallelogram (সামান্তরিক), trapezium (ট্রাপিজিয়াম) from given data.

### Heading «ত্রিভুজ অঙ্কন» — PDF p.141-143
- p.141: a triangle has 3 sides + 3 angles, but not all six are needed to fix its shape and size; angle sum = দুই সমকোণ,
  so two angles give the third; from the congruence theorems, three suitable parts fix a unique (অনন্য) triangle.
- The six basic data sets learnt in class 7, each with a small figure showing the given segments/angles and the finished
  construction with arcs (p.141-142):
  1. তিনটি বাহু ($a, b, c$) — p.141 (figure: $BC=a$ on ray $BD$, arcs of radii $c$ and $b$ meet at $A$).
  2. দুইটি বাহু ও এদের অন্তর্ভুক্ত কোণ ($a, b, \angle x$) — p.142 (figure: $CB=a$, $\angle C=x$, $CA=b$ on ray $CE$).
  3. দুইটি কোণ ও এদের সংলগ্ন বাহু ($a, \angle x, \angle y$) — p.142 (figure: $BC=a$, $\angle B=x$, $\angle C=y$, rays $BE$, $CF$ meet at $A$).
  4. দুইটি কোণ ও একটির বিপরীত বাহু ($a, \angle x, \angle y$) — p.142 (figure: $BC=a$ on ray $BD$; $\angle CBF=x$; at $C$ the angle
     $\angle DCE=x$ so that $CE\parallel BF$, then $\angle ECG=y$; $CG$ meets $BF$ at $A$, so $\angle BAC=y$ by alternate angles).
  5. দুইটি বাহু ও এদের একটির বিপরীত কোণ ($a, c, \angle x$) — p.142 (figure: ray $BD$, $\angle DBE=x$, $BA=c$, arc of radius $a$
     from $A$ cuts $BD$ at $C$ and $C'$ — two possible triangles).
  6. সমকোণী ত্রিভুজের অতিভুজ ও অপর একটি বাহু ($b$ = hypotenuse, $c$) — p.142 (figure: right angle at $B$, $BA=c$, arc of radius $b$
     from $A$ cuts the other arm at $C$).
- Remark (p.142 bottom): in each case three parts are fixed, but not ANY three parts fix a triangle — three angles give
  infinitely many triangles of different sizes (called সদৃশ ত্রিভুজ). A definite triangle needs **তিনটি অনির্ভরশীল উপাত্ত**
  (three independent data).
- p.143 top: figure illustrating that remark — angles $x, y, z$ given; two triangles $ABC$ of different sizes with the same angles.
- p.143: lead-in sentence: often three data are given from which the triangle can be fixed through further construction;
  such সম্পাদ্য follow.

### সম্পাদ্য ১ — PDF p.143 (alternative method p.143-144)
- Statement: ত্রিভুজের ভূমি, ভূমি সংলগ্ন একটি কোণ ও অপর দুই বাহুর সমষ্টি দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।
- Given: base $a$, base angle $\angle x$, sum of the other two sides $s$.
- অঙ্কন (4 steps): (1) from ray $BE$ cut $BC=a$; at $B$ draw $\angle CBF=\angle x$. (2) from $BF$ cut $BD=s$.
  (3) join $C, D$; at $C$, on the side of $DC$ where $B$ lies, draw $\angle DCG=\angle BDC$. (4) $CG$ meets $BD$ at $A$.
  $\triangle ABC$ is the required triangle.
- প্রমাণ: in $\triangle ACD$, $\angle ADC=\angle ACD$ ⇒ $AC=AD$; $\angle ABC=\angle x$, $BC=a$,
  $BA+AC=BA+AD=BD=s$.
- **বিকল্প পদ্ধতি** (p.143 bottom – p.144): steps 1-2 the same; (3) join $C, D$ and draw the perpendicular bisector $PQ$ of $CD$;
  (4) $PQ$ meets $BD$ at $A$ and $CD$ at $R$; join $A, C$. প্রমাণ: $\triangle ACR\cong\triangle ADR$ ($CR=DR$, $AR$ common,
  included right angles) ⇒ $AC=AD$; rest as before.
- Figures: p.143 (rays $BE$, $BF$; points $C$, $D$, $A$, $G$; given $a$, $s$, $\angle x$) and p.144 (with $P$, $Q$, $R$).

### সম্পাদ্য ২ — PDF p.144-145
- Statement: ত্রিভুজের ভূমি, ভূমি সংলগ্ন একটি সূক্ষ্মকোণ ও অপর দুই বাহুর অন্তর দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।
- Given: base $a$, acute base angle $\angle x$, difference of the other two sides $d$.
- অঙ্কন (3 steps + conclusion): (1) from ray $BF$ cut $BC=a$; at $B$ draw $\angle CBE=\angle x$. (2) from $BE$ cut $BD=d$.
  (3) join $C, D$; at $C$, on the side of $DC$ where $E$ lies, draw $\angle DCA=\angle EDC$. $CA$ meets $BE$ at $A$.
- প্রমাণ (p.144 bottom – p.145 top): $\angle ACD=\angle ADC$ ⇒ $AD=AC$; so $AB-AC=AB-AD=BD=d$; $BC=a$, $\angle ABC=\angle x$.
- Figure p.144 (ray $BF$, ray $BE$, $D$ between $B$ and $A$, given $a$, $d$, $\angle x$).

### কাজ box — PDF p.145 (printed p.140), two parts
- ক) If the given angle is not acute, the construction by the above method is not possible. Why? Find a way to draw the triangle in that case.
- খ) Base, an acute base angle and the difference of the other two sides are given — construct the triangle by an alternative method.

### সম্পাদ্য ৩ — PDF p.145-146
- Statement: ত্রিভুজের ভূমি সংলগ্ন দুইটি কোণ ও পরিসীমা দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।
- Given: perimeter $p$, base angles $\angle x$, $\angle y$.
- অঙ্কন (4 steps): (1) from ray $DF$ cut $DE=p$; at $D$ and $E$, on the same side of $DE$, draw $\angle EDL=\angle x$ and
  $\angle DEM=\angle y$. (2) draw their bisectors $DG$ and $EH$. (3) let $DG$, $EH$ meet at $A$; at $A$ draw
  $\angle DAB=\angle ADE$ and $\angle EAC=\angle AED$. (4) $AB$ and $AC$ meet $DE$ at $B$ and $C$.
- প্রমাণ (p.145 bottom – p.146 top): $\angle ADB=\angle DAB$ ⇒ $AB=DB$; $\angle AEC=\angle EAC$ ⇒ $CA=CE$;
  $AB+BC+CA=DB+BC+CE=DE=p$; $\angle ABC=\angle ADB+\angle DAB=\tfrac12\angle x+\tfrac12\angle x=\angle x$;
  $\angle ACB=\angle AEC+\angle EAC=\tfrac12\angle y+\tfrac12\angle y=\angle y$.
- Figures p.145: given $p$, $\angle x$, $\angle y$; two stages of the construction (first with $L$, $M$, $H$, $G$, $A$; then with $B$, $C$ added).

### কাজ box — PDF p.146 (printed p.141)
- Two acute base angles and the perimeter are given — construct the triangle by an alternative method.
  (Hint for the solver: উদাহরণ ১ right below uses exactly such an alternative — perpendicular bisectors of $PA$, $QA$.)

### উদাহরণ ১ — PDF p.146
- Construct $\triangle ABC$ with $\angle B=60^\circ$, $\angle C=45^\circ$, perimeter $AB+BC+CA=11$ সে.মি.
- Method (5 steps): (1) $PQ=11$; (2) $\angle QPL=60^\circ$, $\angle PQM=45^\circ$ on the same side; (3) bisectors $PG$, $QH$ meet at $A$;
  (4) perpendicular bisectors of $PA$ and $QA$ meet $PQ$ at $B$ and $C$; (5) join $A,B$ and $A,C$.
- No proof is printed. Figure shows $60^\circ$ built with compass, $45^\circ$ as half of a constructed right angle at $Q$.

### কাজ box — PDF p.147 (printed p.142)
- A side adjacent to the right angle of a right triangle, and the difference between the hypotenuse and the other side, are given. Draw the triangle.

### উদাহরণ ২ (creative style, ক-খ-গ) — PDF p.147-148
- Stem: triangle with base $a=3$ সে.মি., acute base angle $45^\circ$, sum of the other two sides $s=6$ সে.মি.
- ক) show the data in a figure (segments $a=3$, $s=6$ and a constructed $45^\circ$ angle — bisected right angle).
- খ) construct the triangle (সম্পাদ্য ১ method with letters $A$, $B$, $X$, $E$, $D$, $C$: $AB=a$ on ray $AX$,
  $\angle XAE=x$, $AD=s$, $\angle DBC=\angle ADB$, $BC$ meets $AD$ at $C$).
- গ) construct a square whose perimeter is $2s$ (p.148): $p=2s$; bisect twice to get $\tfrac14p$; $AB=\tfrac14p$ on ray $AX$;
  $AE\perp AB$; $AD=AB$; arcs of radius $\tfrac14p$ from $B$ and $D$ inside $\angle BAD$ meet at $C$; $ABCD$ is the square.

### Heading «চতুর্ভুজ অঙ্কন» — PDF p.149-150
- p.149: three data often fix a triangle, but four sides alone do not fix a quadrilateral; a definite quadrilateral needs
  **পাঁচটি অনির্ভরশীল উপাত্ত** (five independent data). The five data sets (class 8):
  1. চারটি বাহু ও একটি কোণ
  2. চারটি বাহু ও একটি কর্ণ
  3. তিনটি বাহু ও দুইটি কর্ণ
  4. তিনটি বাহু ও এদের অন্তর্ভুক্ত দুইটি কোণ
  5. দুইটি বাহু ও তিনটি কোণ
- Technique remark (p.149): sometimes the quadrilateral is drawn directly, sometimes through triangles — a diagonal splits the
  quadrilateral into two triangles, so when one or two diagonals are given it is built from triangles.
- Small figures of the five basic constructions: no. 1 on p.149 ($a,b,c,d,\angle x$: $BC=a$, $\angle B=x$, $BA=b$, arcs $c$ from $A$
  and $d$ from $C$ meet at $D$); nos. 2-5 on p.150 (no. 2: $a,b,c,d$ + diagonal $e=BD$; no. 3: $a,b,c$ + diagonals $d$, $e$;
  no. 4: $a,b,c$ + $\angle x,\angle y$; no. 5: $a,b$ + $\angle x,\angle y,\angle z$).
- p.150 paragraph: for special quadrilaterals fewer data are stated because the rest follow — a parallelogram from two adjacent
  sides and the included angle (three data only); a square from just one side (four equal sides + a right angle = five data).

### সম্পাদ্য ৪ — PDF p.150-151
- Statement: সামান্তরিকের দুইটি কর্ণ ও এদের অন্তর্ভুক্ত একটি কোণ দেওয়া আছে। সামান্তরিকটি আঁকতে হবে।
- Given: diagonals $a$, $b$ and the angle $\angle x$ between them.
- অঙ্কন (p.151): from ray $AE$ take $AC=a$; find midpoint $O$ of $AC$; at $O$ draw $\angle AOP=\angle x$; draw the opposite ray $OQ$ of $OP$;
  from $OP$ and $OQ$ cut $OB=OD=\tfrac12 b$; join $A,B$; $A,D$; $C,B$; $C,D$.
- প্রমাণ: $\triangle AOB\cong\triangle COD$ ($OA=OC=\tfrac12a$, $OB=OD=\tfrac12b$, vertically opposite angles) ⇒ $AB=CD$ and
  $\angle ABO=\angle CDO$ (alternate angles) ⇒ $AB\parallel CD$; similarly $AD$, $BC$ equal and parallel; diagonals
  $AC=a$, $BD=b$, $\angle AOB=\angle x$.

### সম্পাদ্য ৫ — PDF p.151-152
- Statement: সামান্তরিকের দুইটি কর্ণ ও একটি বাহু দেওয়া আছে। সামান্তরিকটি আঁকতে হবে।
- Given: diagonals $a$, $b$ and a side $c$.
- অঙ্কন (p.151): bisect $a$ and $b$; from ray $AX$ take $AB=c$; with centres $A$, $B$ and radii $\tfrac a2$, $\tfrac b2$ draw arcs on the same
  side of $AB$ meeting at $O$; join $A,O$ and $B,O$; produce $AO$ along $AE$ and $BO$ along $BF$; cut $OC=\tfrac a2$ from $OE$ and
  $OD=\tfrac b2$ from $OF$; join $A,D$; $D,C$; $B,C$.
- প্রমাণ (p.152): $\triangle AOB\cong\triangle COD$ ⇒ $AB=CD$, alternate angles equal ⇒ $AB\parallel CD$; similarly $AD\parallel BC$, $AD=BC$.
- (Implicit condition worth a `warn`: needs $\tfrac a2+\tfrac b2>c$ and $\lvert\tfrac a2-\tfrac b2\rvert<c$ for the arcs to meet.)

### উদাহরণ ৩ — PDF p.152
- Construct a trapezium given its two parallel sides and the two angles adjacent to the longer one.
- Given: parallel sides $a>b$, angles $\angle x$, $\angle y$ on side $a$.
- অঙ্কন: $AB=a$ on ray $AX$; $\angle BAY=\angle x$ at $A$, $\angle ABZ=\angle y$ at $B$; cut $AE=b$ from $AB$; draw $EC\parallel AY$
  meeting $BZ$ at $C$; draw $CD\parallel BA$ meeting $AY$ at $D$.
- প্রমাণ: $AECD$ is a parallelogram ⇒ $CD=AE=b$; $AB=a$, $AB\parallel CD$, $\angle BAD=\angle x$, $\angle ABC=\angle y$.

### কাজ box — PDF p.153 (printed p.148)
- The perimeter and one angle of a rhombus are given. Draw the rhombus.

### উদাহরণ ৪ (creative style, ক-খ-গ) — PDF p.153-154
- Stem: $\triangle ABC$ with $\angle B=60^\circ$, $\angle C=45^\circ$, perimeter $p=13$ সে.মি.
- ক) draw $\angle B$ and $\angle C$ with ruler and compass ($60^\circ$; $45^\circ$ = half of a right angle).
- খ) construct the triangle (p.153): $RQ=p$ on ray $RX$; at $R$ and $Q$ draw $\angle ERX=\tfrac12\angle B$ and $\angle FQR=\tfrac12\angle C$;
  $ER$, $FQ$ meet at $A$; at $A$ draw $\angle RAB=\tfrac12\angle B$ and $\angle QAC=\tfrac12\angle C$; $AB$, $AC$ meet $RQ$ at $B$, $C$.
- গ) construct a rhombus with side $\tfrac p3$ and one angle equal to $\angle B$ (p.154): trisect $p$ (figure: three equal parts via
  parallel lines); $BA=\tfrac13p$ on ray $BX$; $\angle ABE=60^\circ$; $BC=AB$ on $BE$; arcs of radius $\tfrac13p$ from $A$ and $C$
  inside $\angle ABC$ meet at $D$; join $A,D$; $C,D$.

## (b) EXERCISES

### অনুশীলনী ৭.১ — PDF p.148-149 (7 questions; all constructions)

| নং | type | description | sub-parts | PDF page |
|---|---|---|---|---|
| ১ | construction | triangle from numeric data, six basic cases | 6 (ক-চ) | 148 |
| ২ | construction | triangle by সম্পাদ্য ১, ২, ৩ with numbers | 3 (ক-গ) | 148 |
| ৩ | construction (general) | two base angles and altitude to base | 1 | 149 |
| ৪ | construction (general) | right triangle: hypotenuse and sum of legs | 1 | 149 |
| ৫ | construction (general) | base angle, height, sum of other sides | 1 | 149 |
| ৬ | construction (general) | equilateral triangle from its perimeter | 1 | 149 |
| ৭ | construction (general) | base, obtuse base angle, difference of sides | 1 | 149 |

Exact data:
- ১. নিম্নে প্রদত্ত উপাত্ত নিয়ে ত্রিভুজ অঙ্কন করো:
  - ক) তিনটি বাহুর দৈর্ঘ্য যথাক্রমে $3$ সে.মি., $3.5$ সে.মি., $2.8$ সে.মি.
  - খ) দুইটি বাহুর দৈর্ঘ্য $4$ সে.মি., $3$ সে.মি. এবং অন্তর্ভুক্ত কোণ $60^\circ$
  - গ) দুইটি কোণ $60^\circ$ ও $45^\circ$ এবং এদের সংলগ্ন বাহুর দৈর্ঘ্য $5$ সে.মি.
  - ঘ) দুইটি কোণ $60^\circ$ ও $45^\circ$ এবং $45^\circ$ কোণের বিপরীত বাহুর দৈর্ঘ্য $5$ সে.মি.
  - ঙ) দুইটি বাহুর দৈর্ঘ্য যথাক্রমে $4.5$ সে.মি. ও $3.5$ সে.মি. এবং দ্বিতীয় বাহুর বিপরীত কোণ $30^\circ$ (two triangles possible)
  - চ) সমকোণী ত্রিভুজের অতিভুজ ও একটি বাহুর দৈর্ঘ্য যথাক্রমে $6$ সে.মি. ও $4$ সে.মি.
- ২. নিম্নে প্রদত্ত উপাত্ত নিয়ে ত্রিভুজ অঙ্কন করো।
  - ক) ভূমি $3.5$ সে.মি., ভূমি সংলগ্ন একটি কোণ $60^\circ$ ও অপর দুই বাহুর সমষ্টি $8$ সে.মি.
  - খ) ভূমি $5$ সে.মি., ভূমি সংলগ্ন একটি কোণ $45^\circ$ ও অপর দুই বাহুর অন্তর $1$ সে.মি.
  - গ) ভূমি সংলগ্ন কোণ দুইটি যথাক্রমে $60^\circ$ ও $45^\circ$ ও পরিসীমা $12$ সে.মি.
- ৩. একটি ত্রিভুজের ভূমি সংলগ্ন দুইটি কোণ এবং শীর্ষ থেকে ভূমির উপর অঙ্কিত লম্বের দৈর্ঘ্য দেওয়া আছে। ত্রিভুজটি আঁকো।
- ৪. সমকোণী ত্রিভুজের অতিভুজ ও অপর দুই বাহুর সমষ্টি দেওয়া আছে। ত্রিভুজটি আঁকো।
- ৫. ত্রিভুজের ভূমি সংলগ্ন একটি কোণ, উচ্চতা ও অপর দুই বাহুর সমষ্টি দেওয়া আছে। ত্রিভুজটি আঁকো।
- ৬. সমবাহু ত্রিভুজের পরিসীমা দেওয়া আছে। ত্রিভুজটি আঁকো।
- ৭. ত্রিভুজের ভূমি, ভূমি সংলগ্ন একটি স্থূলকোণ ও অপর দুই বাহুর অন্তর দেওয়া আছে। ত্রিভুজটি আঁকো।

### অনুশীলনী ৭.২ — PDF p.154-155 (13 questions)

| নং | type | description | sub-parts | PDF page |
|---|---|---|---|---|
| ১ | MCQ | which acute-angle pair suits a right triangle | 4 options | 154 |
| ২ | MCQ | third side when two sides are 4, 9 | 4 options | 154 |
| ৩ | MCQ (i/ii/iii) | data sets that fix a quadrilateral | 3 statements, 4 options | 154 |
| ৪ | construction | quadrilateral from numeric data, four cases | 4 (ক-ঘ) | 155 |
| ৫ | construction | parallelogram from diagonals (সম্পাদ্য ৪, ৫) | 2 (ক-খ) | 155 |
| ৬ | construction (general) | quadrilateral: two sides, three angles | 1 | 155 |
| ৭ | construction | quadrilateral from four diagonal segments, angle | 1 | 155 |
| ৮ | construction | rhombus: side 3.5 cm, angle 45° | 1 | 155 |
| ৯ | construction (general) | rhombus from a side and a diagonal | 1 | 155 |
| ১০ | construction (general) | rhombus from its two diagonals | 1 | 155 |
| ১১ | construction (general) | square from its perimeter | 1 | 155 |
| ১২ | creative (ক-খ-গ) | right triangle 5, 4; square of same perimeter | 3 | 155 |
| ১৩ | creative (ক-খ-গ) | quadrilateral ABCD; angle D; parallelogram | 3 | 155 |

Exact data:
- ১. সমকোণী ত্রিভুজের সূক্ষ্মকোণ দুইটির পরিমাণ দেওয়া থাকলে নিম্নের কোন ক্ষেত্রে ত্রিভুজ অঙ্কন করা সম্ভব?
  ক) $60^\circ$ ও $36^\circ$ খ) $40^\circ$ ও $50^\circ$ গ) $30^\circ$ ও $70^\circ$ ঘ) $80^\circ$ ও $20^\circ$
- ২. একটি ত্রিভুজের দুইটি বাহুর দৈর্ঘ্য যথাক্রমে $4$ সে.মি. ও $9$ সে.মি. হলে তৃতীয় বাহুর দৈর্ঘ্য কত সে.মি.?
  ক) $4$ খ) $5$ গ) $6$ ঘ) $13$
- ৩. নির্দিষ্ট একটি চতুর্ভুজ আঁকা সম্ভব যদি দেয়া থাকে — ($i$) চারটি বাহু ও একটি কোণ ($ii$) তিনটি বাহু ও এদের অন্তর্ভুক্ত দুইটি কোণ
  ($iii$) দুইটি বাহু ও তিনটি কোণ। নিচের কোনটি সঠিক? ক) $i$ খ) $ii$ গ) $i, ii$ ঘ) $i, ii$ ও $iii$
- ৪. নিম্নে প্রদত্ত উপাত্ত নিয়ে চতুর্ভুজ অঙ্কন করো:
  - ক) চারটি বাহুর দৈর্ঘ্য $3$ সে.মি., $3.5$ সে.মি., $2.5$ সে.মি. ও $3$ সে.মি. এবং একটি কোণ $45^\circ$
  - খ) চারটি বাহুর দৈর্ঘ্য $3.5$ সে.মি., $4$ সে.মি., $2.5$ সে.মি. ও $3.5$ সে.মি. এবং একটি কর্ণ $5$ সে.মি.
  - গ) তিনটি বাহুর দৈর্ঘ্য $3.2$ সে.মি., $3$ সে.মি., $3.5$ সে.মি. এবং দুইটি কর্ণ $2.8$ সে.মি. ও $4.5$ সে.মি.
  - ঘ) তিনটি বাহুর দৈর্ঘ্য $3$ সে.মি., $3.5$ সে.মি., $4$ সে.মি. এবং দুইটি কোণ $60^\circ$ ও $135^\circ$
- ৫. নিম্নে প্রদত্ত উপাত্ত নিয়ে সামান্তরিক অঙ্কন করো:
  - ক) দুইটি কর্ণের দৈর্ঘ্য $4$ সে.মি., $6.5$ সে.মি. এবং এদের অন্তর্ভুক্ত কোণ $45^\circ$
  - খ) একটি বাহুর দৈর্ঘ্য $4$ সে.মি. এবং দুইটি কর্ণের দৈর্ঘ্য $5$ সে.মি., $6.5$ সে.মি.
- ৬. $ABCD$ চতুর্ভুজের $AB$ ও $BC$ বাহু এবং $\angle B$, $\angle C$ ও $\angle D$ কোণ দেওয়া আছে। চতুর্ভুজটি আঁকো।
- ৭. $ABCD$ চতুর্ভুজের কর্ণ দুইটির ছেদবিন্দু দ্বারা কর্ণ দুইটির চারটি খণ্ডিত অংশ এবং এদের অন্তর্ভুক্ত একটি কোণ যথাক্রমে
  $OA=4$ সে.মি., $OB=5$ সে.মি., $OC=3.5$ সে.মি., $OD=4.5$ সে.মি. ও $\angle AOB=80^\circ$ দেওয়া আছে। চতুর্ভুজটি আঁকো।
  ($80^\circ$ is not a ruler-compass angle — a চাঁদা/protractor is needed, or treat the angle as a given $\angle x$.)
- ৮. রম্বসের একটি বাহুর দৈর্ঘ্য $3.5$ সে.মি. ও একটি কোণ $45^\circ$; রম্বসটি আঁকো।
- ৯. রম্বসের একটি বাহু এবং একটি কর্ণের দৈর্ঘ্য দেওয়া আছে। রম্বসটি আঁকো।
- ১০. রম্বসের দুইটি কর্ণের দৈর্ঘ্য দেওয়া আছে। রম্বসটি আঁকো।
- ১১. বর্গক্ষেত্রের পরিসীমা দেওয়া আছে। বর্গক্ষেত্রটি আঁকো।
- ১২. একটি সমকোণী ত্রিভুজের অতিভুজ $5$ সে.মি. ও এক বাহুর দৈর্ঘ্য $4$ সে.মি.। উপরের তথ্যের আলোকে নিচের প্রশ্নগুলোর উত্তর দাও:
  ক) ত্রিভুজটির অপর বাহুর দৈর্ঘ্য কত? খ) ত্রিভুজটি অঙ্কন করো। (অঙ্কনের চিহ্ন আবশ্যক)
  গ) ত্রিভুজটির পরিসীমার সমান পরিসীমাবিশিষ্ট একটি বর্গ অঙ্কন করো। (অঙ্কনের চিহ্ন আবশ্যক)
- ১৩. $ABCD$ চতুর্ভুজের $AB=4$ সে.মি., $BC=5$ [unit not printed; clearly সে.মি.], $\angle A=85^\circ$, $\angle B=80^\circ$ এবং
  $\angle C=95^\circ$। উপরের তথ্যের আলোকে নিচের প্রশ্নগুলোর উত্তর দাও।
  ক) $\angle D$ এর মান নির্ণয় করো। খ) প্রদত্ত তথ্য অনুযায়ী $ABCD$ চতুর্ভুজটি অঙ্কন করো। (অঙ্কনের চিহ্ন আবশ্যক)
  গ) প্রদত্ত বাহু দুইটিকে একটি সামান্তরিকের বাহু এবং $\angle B=80^\circ$ ধরে সামান্তরিকটি অঙ্কন করো। (অঙ্কনের চিহ্ন আবশ্যক)
  ($85^\circ$, $80^\circ$, $95^\circ$ need a protractor.)

### নমুনা প্রশ্ন — PDF p.156 (6 questions; numbering restarts at ১)

Printed heading «নমুনা প্রশ্ন» with three sub-headings: বহুনির্বাচনি প্রশ্ন (১-৪), সৃজনশীল প্রশ্ন (৫), সংক্ষিপ্ত-উত্তর প্রশ্ন (৬).

| নং | type | description | sub-parts | PDF page |
|---|---|---|---|---|
| ১ | MCQ | area of isosceles right triangle, legs 18 | 4 options | 156 |
| ২ | MCQ (i/ii/iii) | properties of a rhombus | 3 statements, 4 options | 156 |
| ৩ | MCQ (shared figure) | diagonal BD of rectangle (misprint) | 4 options | 156 |
| ৪ | MCQ (shared figure) | area of the same rectangle | 4 options | 156 |
| ৫ | creative (ক-খ-গ) | trapezium 4, 6, 60°, 50°; triangle; parallelogram | 3 | 156 |
| ৬ | short answer | three small constructions | 3 (ক-গ) | 156 |

Exact data:
- ১. একটি সমদ্বিবাহু সমকোণী ত্রিভুজের সমান বাহুদ্বয়ের প্রতিটির দৈর্ঘ্য $18$ সে.মি. হলে ত্রিভুজটির ক্ষেত্রফল কত বর্গসে.মি.?
  ক) $36$ খ) $81$ গ) $162$ ঘ) $324$
- ২. রম্বসের — ($i$) চারটি বাহু পরস্পর সমান ($ii$) বিপরীত কোণ সমান ($iii$) কর্ণদ্বয় পরস্পরকে সমকোণে সমদ্বিখণ্ডিত করে।
  নিচের কোনটি সঠিক? ক) $i, ii$ খ) $i, iii$ গ) $ii, iii$ ঘ) $i, ii$ ও $iii$
- Shared stem for ৩ and ৪: "নিচের চিত্রের আলোকে ৩ ও ৪ নং প্রশ্নের উত্তর দাও। চিত্রে, $ABCD$ একটি আয়তক্ষেত্রের কর্ণদ্বয় পরস্পরকে $E$ বিন্দুতে
  ছেদ করেছে। $BF=2$ সে.মি. এবং $EF=3$ সে.মি."
  Figure: rectangle with $A$ top-left, $D$ top-right, $B$ bottom-left, $C$ bottom-right; diagonals $AC$, $BD$ meet at $E$;
  $F$ on side $AB$ with $EF\perp AB$ (right-angle mark at $F$). The figure must be redrawn in the book.
- ৩. $BD$ কর্ণের দৈর্ঘ্য কত সে.মি.? ক) $1$ খ) $\sqrt5$ গ) $\sqrt{13}$ ঘ) $5$
  (true $BD=2\sqrt{13}$ is not an option; $BE=\sqrt{13}$ — see answers.md)
- ৪. আয়তক্ষেত্রটির ক্ষেত্রফল কত বর্গসে.মি.? ক) $8\sqrt5$ খ) $24$ গ) $12\sqrt5$ ঘ) $32\sqrt5$
- ৫. একটি ট্রাপিজিয়ামের সমান্তরাল দুইটি বাহুর দৈর্ঘ্য $4$ সে.মি. ও $6$ সে.মি. এবং বৃহত্তম বাহু সংলগ্ন দুইটি কোণ $\angle x=60^\circ$ এবং $\angle y=50^\circ$।
  ক) $5$ সে.মি. বাহুবিশিষ্ট একটি সমবাহু ত্রিভুজ অঙ্কন করো।
  খ) ট্রাপিজিয়ামটি আঁক। (অঙ্কনের চিহ্ন ও বিবরণ আবশ্যক)
  গ) উদ্দীপকের বাহু দুইটিকে সামান্তরিকের দুইটি কর্ণ ও $\angle y$ কে অন্তর্ভুক্ত কোণ বিবেচনা করে সামান্তরিকটি আঁক। (অঙ্কনের চিহ্ন ও বিবরণ আবশ্যক)
  ($50^\circ$ needs a protractor; খ follows উদাহরণ ৩, গ follows সম্পাদ্য ৪.)
- ৬. ক) $\triangle DEF$-এর $DE=DF=4$ সে.মি. ও $\angle EDF=50^\circ$ হলে, $\triangle DEF$ অঙ্কন করো।
  খ) $\triangle PQR$-এর $PQ=PR=5$ সে.মি. এবং $QR=6$ সে.মি. হলে, $\triangle PQR$ টি অঙ্কন করো।
  গ) রুলার-কম্পাসের সাহায্যে $MN=7$ সে.মি রেখাংশের $Q$ বিন্দুতে সমদ্বিখণ্ডক $PQ$ অঙ্কন করো যেন $\angle PQN=45^\circ$ হয়।
  (i.e. $Q$ is the midpoint of $MN$; the line $PQ$ through $Q$ makes $45^\circ$ with $QN$ — bisect $MN$, then bisect the right angle at $Q$.)

## Suggested split into work packages (same as the structured plan)

1. theory «৭.১ ত্রিভুজ অঙ্কন: তিনটি উপাত্ত ও ছয়টি মৌলিক অঙ্কন» — PDF 141-143
2. theory «৭.২ ত্রিভুজ সংক্রান্ত সম্পাদ্য ১ ও ২» — PDF 143-145
3. theory «৭.৩ সম্পাদ্য ৩ এবং উদাহরণ ১ ও ২» — PDF 145-148
4. exercise অনুশীলনী ৭.১, questions ১-২ — PDF 148
5. exercise অনুশীলনী ৭.১, questions ৩-৭ — PDF 149
6. theory «৭.৪ চতুর্ভুজ অঙ্কন ও সামান্তরিক সংক্রান্ত সম্পাদ্য ৪ ও ৫» — PDF 149-152
7. theory «৭.৫ ট্রাপিজিয়াম ও রম্বস অঙ্কন: উদাহরণ ৩ ও ৪» — PDF 152-154
8. exercise অনুশীলনী ৭.২, questions ১-৫ — PDF 154-155
9. exercise অনুশীলনী ৭.২, questions ৬-১১ — PDF 155
10. exercise অনুশীলনী ৭.২, questions ১২-১৩ — PDF 155
11. exercise নমুনা প্রশ্ন, questions ১-৬ — PDF 156
