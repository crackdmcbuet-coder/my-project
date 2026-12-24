# অধ্যায় ১৬ «পরিমিতি (Mensuration)» — chapter map

PDF pages 299–330 (printed ২৯৪–৩২৫; printed = PDF − 5). PDF 331 is already অধ্যায় ১৭.
Answer key: PDF 359 (printed ৩৫৪) — see `answers.md` in this directory.

Structure (four theory blocks, each followed by its exercise, then a closing sample-question set):

| block | PDF pages | content |
|---|---|---|
| Theory A | 299–305 | intro + ত্রিভুজক্ষেত্রের ক্ষেত্রফল (5 cases), উদাহরণ ১–৭ |
| **অনুশীলনী ১৬.১** | 305–306 | 10 questions (১–৯ word problems, ১০ creative) |
| Theory B1 | 306–311 | চতুর্ভুজক্ষেত্রের ক্ষেত্রফল (আয়ত, বর্গ, সামান্তরিক ×2, রম্বস, ট্রাপিজিয়াম), উদাহরণ ৮–১৪ |
| Theory B2 | 312–315 | সুষম বহুভুজের ক্ষেত্রফল (derivation), উদাহরণ ১৫–১৭ |
| **অনুশীলনী ১৬.২** | 315–317 | 16 questions (১–১৩ word problems, ১৪ creative, ১৫–১৬ figure problems) |
| Theory C | 317–322 | বৃত্ত সংক্রান্ত পরিমাপ (পরিধি, চাপের দৈর্ঘ্য, বৃত্তক্ষেত্র ও বৃত্তকলা), উদাহরণ ১৮–২৭, 2 কাজ |
| **অনুশীলনী ১৬.৩** | 322–323 | 10 questions (১–৯ word problems, ১০ four shaded figures) |
| Theory D | 323–328 | ঘনবস্তু: আয়তাকার ঘনবস্তু, ঘনক, বেলন; উদাহরণ ২৮–৩৩, 3 কাজ |
| **অনুশীলনী ১৬.৪** | 328–329 | 12 questions (১–২ MCQ, ৩–১০ word problems, ১১–১২ creative) |
| **নমুনা প্রশ্ন** | 329–330 | 6 questions, numbering restarts at ১ (১–৪ MCQ, ৫ creative, ৬ short with ক–ঘ) |

The chapter has NO theorems (উপপাদ্য), NO corollaries (অনুসিদ্ধান্ত), NO constructions (সম্পাদ্য). It is a formula chapter:
each formula is derived in the text, then applied. The book uses $\pi = 3.1416$ everywhere and writes "(প্রায়)" after
rounded values. Units in the book are written "সে.মি.", "মিটার", "বর্গ সে.মি.", "বর্গমিটার", "ঘন সে.মি.".

---

## (a) THEORY

### PDF 299 (printed ২৯৪) — chapter opening

- **Chapter title**: অধ্যায় ১৬ পরিমিতি (Mensuration).
- **Intro paragraph**: lengths of lines, areas of surfaces, volumes of solids are measured for practical needs; a fixed
  quantity of the same kind is taken as the **একক**; the measure is the ratio.
- **Definition/formula**: পরিমাপ $=\dfrac{\text{পরিমাপকৃত রাশি}}{\text{একক রাশি}}$ — a measure is a *number* saying how many times the
  unit the quantity is. Example in text: a bench is $5$ metres long → metre is the unit, the bench is $5$ times it.
- **Learning outcomes (6 bullets)**: (1) areas of polygon regions using triangle & quadrilateral area formulas, and related
  problems; (2) circumference and arc length; (3) area of a circle; (4) area of a circular region and its parts, related
  problems; (5) surface area [and volume] of rectangular solid, cube, cylinder and problems; (6) surface area of regular
  and compound solids.
- **Heading: ত্রিভুজক্ষেত্রের ক্ষেত্রফল** — recall from earlier class: ক্ষেত্রফল $=\dfrac12\times$ ভূমি $\times$ উচ্চতা.

### PDF 300 (printed ২৯৫)

- **১. সমকোণী ত্রিভুজ**: $\triangle ABC$, legs $BC=a$, $AB=b$ (right angle at $B$): area $=\dfrac12 ab$.
  Figure: right triangle, $C$ left, $B$ right (right angle), $A$ top-right; base $a$, height $b$.
- **২. দুই বাহু ও এদের অন্তর্ভুক্ত কোণ দেওয়া আছে**: $BC=a$, $CA=b$, $AB=c$; $AD\perp BC$, $AD=h$;
  $\dfrac{AD}{CA}=\sin C \Rightarrow h=b\sin C$; area $=\dfrac12 ab\sin C$; similarly $=\dfrac12 bc\sin A=\dfrac12 ca\sin B$.
  Figure: triangle $ABC$ with altitude $AD=h$, sides $c$, $b$, base $a$.
- **৩. তিন বাহু দেওয়া আছে** (Heron's formula, derivation starts): perimeter $2s=a+b+c$; $AD\perp BC$; $BD=x$,
  $CD=a-x$; $AD^2=AB^2-BD^2=AC^2-CD^2$ → $c^2-x^2=b^2-(a-x)^2$ → $2ax=c^2+a^2-b^2$ → $x=\dfrac{c^2+a^2-b^2}{2a}$.
  Figure: triangle with altitude $h$, segments $x$ and $a-x$.

### PDF 301 (printed ২৯৬)

- Derivation (cont.): $AD^2=c^2-x^2=c^2-\left(\dfrac{c^2+a^2-b^2}{2a}\right)^2$ → difference of squares →
  $\dfrac{\{(c+a)^2-b^2\}\{b^2-(c-a)^2\}}{4a^2}$ → $\dfrac{(c+a+b)(c+a-b)(b+c-a)(b-c+a)}{4a^2}$ →
  $\dfrac{2s(2s-2b)(2s-2a)(2s-2c)}{4a^2}=\dfrac{4s(s-a)(s-b)(s-c)}{a^2}$;
  $AD=\dfrac{2}{a}\sqrt{s(s-a)(s-b)(s-c)}$.
- **Formula**: $\triangle ABC$ এর ক্ষেত্রফল $=\sqrt{s(s-a)(s-b)(s-c)}$ (the book does not name it "Heron"; $s$ = অর্ধপরিসীমা).
- **৪. সমবাহু ত্রিভুজ**: side $a$; $AD\perp BC$, $BD=CD=\dfrac a2$; $AD^2=a^2-\dfrac{a^2}{4}=\dfrac{3a^2}{4}$,
  $AD=\dfrac{\sqrt3a}{2}$; **area $=\dfrac{\sqrt3}{4}a^2$**. Figure: equilateral triangle with altitude $AD$, half-base $\frac a2$.

### PDF 302 (printed ২৯৭)

- **৫. সমদ্বিবাহু ত্রিভুজ**: $AB=AC=a$, $BC=b$; $AD\perp BC$, $BD=CD=\dfrac b2$; $AD=\dfrac{\sqrt{4a^2-b^2}}{2}$;
  **area $=\dfrac{b}{4}\sqrt{4a^2-b^2}$**. Figure: isosceles triangle with altitude.
- **উদাহরণ ১** — right triangle, legs $6$ সে.মি. and $8$ সে.মি. → area $24$ বর্গ সে.মি. (figure).
- **উদাহরণ ২** — two sides $9$, $10$ সে.মি., included angle $60^\circ$ → $\frac12\cdot9\cdot10\cdot\frac{\sqrt3}{2}=38.97$ বর্গ সে.মি. (প্রায়) (figure).
- **উদাহরণ ৩** (statement; solution continues on PDF 303) — sides $7$, $8$, $9$ সে.মি. → area.

### PDF 303 (printed ২৯৮)

- উদাহরণ ৩ (cont.): $s=12$; $\sqrt{12\cdot5\cdot4\cdot3}=\sqrt{720}=26.83$ বর্গ সে.মি. (প্রায়) (figure).
- **উদাহরণ ৪** — equilateral triangle: each side $+1$ মি. raises area by $3\sqrt3$ বর্গমিটার → side.
  $\frac{\sqrt3}{4}\{(a+1)^2-a^2\}=3\sqrt3$ → $2a=11$ → $a=5.5$ মিটার. Figure: nested equilateral triangles, $a$ and $(a+1)$.
- **উদাহরণ ৫** (continues to PDF 304) — isosceles triangle, base $60$ সে.মি., area $1200$ বর্গ সে.মি. → equal sides.
  $\frac{60}{4}\sqrt{4a^2-3600}=1200$ → $4a^2=10000$ …

### PDF 304 (printed ২৯৯)

- উদাহরণ ৫ (cont.): $a^2=2500$, $a=50$ সে.মি.
- **উদাহরণ ৬** — two roads at $120^\circ$ from one point; two people at $10$ and $8$ কি.মি./ঘণ্টা for $5$ hours → straight
  distance. $AB=50$, $AC=40$, $\angle BAC=120^\circ$; $CD\perp$ extended $BA$; $\angle DAC=60^\circ$; $CD=20\sqrt3$, $AD=20$;
  $BC^2=(50+20)^2+(20\sqrt3)^2=6100$; $BC=78.1$ কি.মি. (প্রায়). Figure: $B$—$A$—$D$ horizontal, $C$ above $D$, angles $120^\circ$, $60^\circ$.
  (Method: no cosine rule — drop a perpendicular and use Pythagoras.)
- **উদাহরণ ৭** (creative style ক-খ-গ; continues PDF 305) — figure: right triangle $ABC$, right angle at $B$, $AB=15$ সে.মি.
  (vertical), $AC=25$ সে.মি. (hypotenuse), $BD\perp AC$. (ক) $BC$; (খ) $BD$; (গ) ratio of areas $\triangle ABD:\triangle BCD$.
  (ক) $BC=\sqrt{25^2-15^2}=20$.

### PDF 305 (printed ৩০০)

- উদাহরণ ৭ (cont.): (খ) $\frac12 AC\cdot BD=\frac12 BC\cdot AB$ → $25\,BD=300$ → $BD=12$; (গ) $AD=9$, $CD=16$;
  $\triangle ABD:\triangle BCD=9:16$.
- **অনুশীলনী ১৬.১** starts (questions ১–৫ on this page).

### PDF 306 (printed ৩০১) — bottom third

- (top: অনুশীলনী ১৬.১ questions ৬–১০)
- **Heading: চতুর্ভুজক্ষেত্রের ক্ষেত্রফল**
- **১. আয়তক্ষেত্রের ক্ষেত্রফল**: $AB=a$, $BC=b$, diagonal $AC=d$; the diagonal splits it into two equal triangles;
  area $=2\times\frac12ab=ab$; পরিসীমা $s=2(a+b)$; $d=\sqrt{a^2+b^2}$. Figure: rectangle $ABCD$ with diagonal $d$.

### PDF 307 (printed ৩০২)

- **২. বর্গক্ষেত্রের ক্ষেত্রফল**: side $a$, diagonal $d$; area $=a^2=(\text{বাহুর দৈর্ঘ্য})^2$; পরিসীমা $s=4a$; $d=\sqrt2a$.
- **৩. সামান্তরিকক্ষেত্রের ক্ষেত্রফল**
  - (ক) ভূমি ও উচ্চতা দেওয়া আছে: base $AB=b$, height $DE=h$; diagonal $BD$ splits into two equal triangles; **area $=bh$**.
  - (খ) একটি কর্ণ এবং বিপরীত কৌণিক বিন্দু থেকে ঐ কর্ণের উপর লম্ব দেওয়া আছে: $AC=d$, $DE=h$ ($DE\perp AC$); **area $=dh$**.
- **৪. রম্বসের ক্ষেত্রফল**: diagonals $AC=d_1$, $BD=d_2$ meet at $O$; diagonals bisect each other at right angles; height of
  $\triangle ACD$ is $\frac{d_2}{2}$; **area $=\dfrac12d_1d_2$**.
  (Four figures on the page: square, two parallelograms, rhombus.)

### PDF 308 (printed ৩০৩)

- **৫. ট্রাপিজিয়ামক্ষেত্রের ক্ষেত্রফল**: parallel sides $AB=a$, $CD=b$, distance $CE=AF=h$; diagonal $AC$ splits into
  $\triangle ABC$ and $\triangle ACD$; area $=\frac12ah+\frac12bh=$ **$\dfrac{h(a+b)}{2}$**. Figure: trapezium with $CE\perp AB$, $AF\perp$ extended $CD$.
- **উদাহরণ ৮** — rectangular room, length $=\frac32\times$ width, area $384$ বর্গমিটার → width $16$, length $24$; পরিসীমা $80$ মিটার,
  কর্ণ $\sqrt{832}=28.84$ মিটার (প্রায়).
- **উদাহরণ ৯** (continues PDF 309) — rectangle, area $2000$ বর্গমিটার; if length were $10$ m less it would be a square →
  $x(x-10)=2000$ …

### PDF 309 (printed ৩০৪)

- উদাহরণ ৯ (cont.): $x=50$ (reject $-40$), $y=40$ → $50$ মিটার, $40$ মিটার.
- **উদাহরণ ১০** — square field with a $4$ m wide road *inside* all around; road area $1$ হেক্টর → area inside the road.
  Uses **$1$ হেক্টর $=10000$ বর্গমিটার**; $x^2-(x-8)^2=10000$ → $x=629$; $(621)^2=385641$ বর্গমিটার $=38.56$ হেক্টর (প্রায়). Figure.
- **উদাহরণ ১১** — parallelogram, area $120$ বর্গ সে.মি., one diagonal $24$ সে.মি. → perpendicular from the opposite vertex $=5$ সে.মি. Figure.
- **উদাহরণ ১২** (statement; solution PDF 310) — parallelogram sides $12$ মি., $8$ মি., shorter diagonal $10$ মি. → other diagonal.

### PDF 310 (printed ৩০৫)

- উদাহরণ ১২ (solution): $\triangle ABD$ ($12,10,8$): $s=15$, area $\sqrt{1575}=39.68$; $DF=6.61$; $BE^2=8^2-6.61^2=20.31$,
  $BE=4.5$; $AE=16.5$; $AC^2=16.5^2+6.61^2=315.94$; $AC=17.77$ মিটার (প্রায়). Figure: parallelogram, $DF\perp AB$, $CE\perp$ extended $AB$.
  (Exact: $AC=\sqrt{2(12^2+8^2)-10^2}=\sqrt{316}\approx17.78$ — the book's $17.77$ comes from rounded intermediates.)
- **উদাহরণ ১৩** (continues PDF 311) — rhombus, one diagonal $10$ মি., area $120$ বর্গমিটার → other diagonal $24$ মি.

### PDF 311 (printed ৩০৬)

- উদাহরণ ১৩ (cont.): half-diagonals $5$, $12$ → side $13$ → পরিসীমা $52$ মিটার.
- **উদাহরণ ১৪** — trapezium, parallel sides $91$ and $51$ সে.মি., other sides $37$ and $13$ সে.মি. → area. $DE, CF\perp AB$;
  $AE=x$, $BF=40-x$; $x^2+h^2=169$, $(40-x)^2+h^2=1369$ → $x=5$, $h=12$; area $=\frac12(91+51)\cdot12=852$ বর্গ সে.মি. Figure.

### PDF 312 (printed ৩০৭)

- **Heading: সুষম বহুভুজের ক্ষেত্রফল** — a regular polygon has equal sides and equal angles; joining the centre to the
  vertices of an $n$-sided regular polygon gives $n$ congruent isosceles triangles → area $=n\times$ (area of one triangle).
- Derivation: centre $O$, side $a$, $ON=h$ = height of $\triangle AOB$, $\angle OAB=\theta$; each vertex angle $=2\theta$; sum of the
  $n$ vertex angles $=2\theta n$; angle at centre $=4$ সমকোণ; total $(2\theta n+4)$ সমকোণ [the book's loose notation — means
  $2\theta n+4$ right angles]; the $n$ triangles have angle sum $2n$ সমকোণ → $2\theta n=(2n-4)$ সমকোণ →
  $\theta=\left(1-\dfrac2n\right)\times90^\circ=90^\circ-\dfrac{180^\circ}{n}$; $\tan\theta=\dfrac{h}{a/2}$ → $h=\dfrac a2\tan\theta$.
  Figure: regular hexagon $ABCDEF$ with $\triangle OAB$, $ON=h$.

### PDF 313 (printed ৩০৮)

- $\triangle OAB=\frac12ah=\dfrac{a^2}{4}\tan\left(90^\circ-\dfrac{180^\circ}{n}\right)=\dfrac{a^2}{4}\cot\dfrac{180^\circ}{n}$.
- **Formula**: $n$ বাহুবিশিষ্ট সুষম বহুভুজের ক্ষেত্রফল $=\dfrac{na^2}{4}\cot\dfrac{180^\circ}{n}$.
- **উদাহরণ ১৫** — regular pentagon, side $4$ সে.মি. → $20\cot36^\circ=20\times1.376=27.528$ বর্গ সে.মি. (প্রায়) (calculator). Figure.
- **উদাহরণ ১৬** — regular hexagon, centre-to-vertex distance $4$ মি. → six triangles, $\angle COD=60^\circ$,
  each $\frac12\cdot4\cdot4\sin60^\circ=4\sqrt3$ → $24\sqrt3$ বর্গমিটার. Figure. (Method: $\frac12a\cdot a\sin\frac{360^\circ}{n}$ per triangle
  when the circum-radius is given.)

### PDF 314 (printed ৩০৯)

- **উদাহরণ ১৭** (creative ক-খ-গ; continues PDF 315) — figure: rectangle $ABCD$ ($AB=14$, $BC=50$, units সে.মি.) with an
  isosceles triangle $ADE$ on top ($AD=AE$, tick marks), $\angle DAE=73.74^\circ$.
  (ক) diagonal of the rectangle $=\sqrt{50^2+14^2}=51.92$ সে.মি. (প্রায়);
  (খ) whole area as an integer: $700+\frac12\cdot50\cdot50\sin73.74^\circ=700+1200=1900$ বর্গ সে.মি.;
  (গ) admissible perimeter of the isosceles triangle: $\frac b4\sqrt{4a^2-b^2}=1200$ with $a=50$ → $b^4-10000b^2+23040000=0$
  → $b=80$ or $60$ …

### PDF 315 (printed ৩১০)

- উদাহরণ ১৭ (গ) cont.: $b=80$ → $\sin\angle ADE=0.6$, $\angle ADE=36.87^\circ$, angle sum $147.48^\circ\neq180^\circ$ → reject;
  $b=60$ → $\sin\angle ADE=0.8$, $53.13^\circ$, sum $180^\circ$ ✓ → পরিসীমা $160$ সে.মি.
- **অনুশীলনী ১৬.২** starts (questions ১–৬ on this page).

### PDF 317 (printed ৩১২) — lower two-thirds

- (top: অনুশীলনী ১৬.২ question ১৬ with four figures)
- **Heading: বৃত্ত সংক্রান্ত পরিমাপ**
- **১. বৃত্তের পরিধি**: the length of a circle is its পরিধি; **$c=2\pi r$**; $\pi=3.14159265\ldots$ is অমূলদ; use $\pi\approx3.1416$.
  Figure: circle with radius $r$.
- **উদাহরণ ১৮** — diameter $26$ সে.মি. → পরিধি $2\times3.1416\times13=81.68$ সে.মি. (প্রায়).
- **২. বৃত্তাংশের দৈর্ঘ্য** (= length of an arc; the book's heading says "বৃত্তাংশ" but the text says "বৃত্তচাপ"): arc $AB=s$ subtends
  $\theta^\circ$ at the centre; the central angle is proportional to the arc: $\dfrac{\theta}{360^\circ}=\dfrac{s}{2\pi r}$ →
  **$s=\dfrac{\pi r\theta}{180^\circ}$**. Figure: circle, radii $OA$, $OB$, angle $\theta$, arc $S$.

### PDF 318 (printed ৩১৩)

- **৩. বৃত্তক্ষেত্র ও বৃত্তকলা ক্ষেত্রফল**
  - Definition **বৃত্তক্ষেত্র**: the region enclosed by a circle; the circle is its সীমারেখা.
  - Definition **বৃত্তকলা** (sector): the region bounded by an arc and the two radii to its end-points. Figure: shaded sector $AOB$.
  - Recall: **বৃত্তের ক্ষেত্রফল $=\pi r^2$**.
  - Accepted statement: in the same circle, the areas of two sectors are proportional to the arcs they stand on.
  - Derivation: sector $AOB$ on arc $APB$ of $\theta$ degrees; $OC\perp OA$; $\dfrac{\text{বৃত্তকলা }AOB}{\text{বৃত্তকলা }AOC}=\dfrac{\theta}{90^\circ}$;
    sector $AOC=\frac14\pi r^2$ → **বৃত্তকলার ক্ষেত্রফল $=\dfrac{\theta}{360^\circ}\times\pi r^2$**. Figure: circle with $OA$, $OB$, $OC$, point $P$.
- **উদাহরণ ১৯** (continues PDF 319) — $r=8$ সে.মি., central angle $56^\circ$ → arc length and sector area.

### PDF 319 (printed ৩১৪)

- উদাহরণ ১৯ (cont.): $s=\frac{3.1416\times8\times56}{180}=7.82$ সে.মি. (প্রায়); area $=\frac{56}{360}\times3.1416\times8^2=31.28$ বর্গ সে.মি. (প্রায়).
  (The book here writes "বৃত্তাংশের ক্ষেত্রফল" for the sector area.)
- **উদাহরণ ২০** — difference of circumference and diameter $90$ সে.মি. → $2r(\pi-1)=90$ → $r=\frac{45}{2.1416}=21.01$ সে.মি. (প্রায়).
- **উদাহরণ ২১** — circular field, diameter $124$ মি., $6$ m wide road along the boundary (outside) → $r=62$, $R=68$;
  road $=\pi(R^2-r^2)=3.1416\times780=2450.44$ বর্গমিটার (প্রায়) [exact product $2450.448$ — the book truncates]. Figure: two concentric circles.
- **কাজ box (PDF 319)**: a circle has পরিধি $440$ মিটার; find the side of the square inscribed in it.
  [$r\approx70.03$, side $=\sqrt2r\approx99.03$ মিটার]
- **উদাহরণ ২২** (continues PDF 320) — $r=12$ সে.মি., arc $14$ সে.মি. → central angle.

### PDF 320 (printed ৩১৫)

- উদাহরণ ২২ (cont.): $\theta=\dfrac{180\times14}{3.1416\times12}=66.84^\circ$ (প্রায়).
- **উদাহরণ ২৩** — wheel diameter $4.5$ মি.; number of turns to cover $360$ মি. → $n=\frac{360}{2\pi r}=25.46$ → about $25$ times.
- **উদাহরণ ২৪** — two wheels turn $32$ and $48$ times over $211$ মিটার $20$ সে.মি. ($=21120$ সে.মি.) → difference of radii:
  $R=105.04$, $r=70.03$ সে.মি. → $35.01$ সে.মি. $=0.35$ মি (প্রায়).
- **উদাহরণ ২৫** (continues PDF 321) — circle $r=14$ সে.মি.; a square has the same area → side.

### PDF 321 (printed ৩১৬)

- উদাহরণ ২৫ (cont.): $a=\sqrt{\pi}\,r=\sqrt{3.1416}\times14=24.81$ সে.মি. (প্রায়).
- **উদাহরণ ২৬** — figure: square $ABCD$ of side $22$ মি. with semicircle $AED$ on top (diameter $AD$) → total area
  $22^2+\frac12\times3.1416\times11^2=674.07$ বর্গমিটার (প্রায়).
- **উদাহরণ ২৭** (last line on PDF 322) — figure: rectangle $ABCD$ ($AD=12$ মি. on top, $DC=10$ মি.) and sector $DAE$ with centre $A$,
  radius $AD=12$, angle $30^\circ$ → arc $DE=\frac{3.1416\times12\times30}{180}=6.28$ মিটার (প্রায়); sector $=37.7$ বর্গমিটার (প্রায়);
  rectangle $120$; total $157.7$ বর্গমিটার (প্রায়).

### PDF 322 (printed ৩১৭) — top

- উদাহরণ ২৭ last line (answer $157.7$ বর্গমিটার).
- **কাজ box (PDF 322)**: find the area of the shaded figure — a right triangle (right angle bottom-left, horizontal leg
  $15$ সে.মি., hypotenuse $20$ সে.মি.) with a semicircle drawn on the hypotenuse (hypotenuse = diameter); everything shaded.
  [other leg $\sqrt{175}=5\sqrt7\approx13.229$; triangle $\approx99.22$; semicircle ($r=10$) $157.08$; total $\approx256.30$ বর্গ সে.মি.]
- **অনুশীলনী ১৬.৩** starts (questions ১–৯ on this page).

### PDF 323 (printed ৩১৮) — lower two-thirds

- (top: অনুশীলনী ১৬.৩ question ১০ with four figures)
- **Heading: ঘনবস্তু (Solids)**
- **Sub-heading: আয়তাকার ঘনবস্তু (Rectangular solid)** — Definition: a solid bounded by three pairs of parallel rectangular
  planes/faces. $ABCDEFGH$ with দৈর্ঘ্য $AB=a$, প্রস্থ $BC=b$, উচ্চতা $AH=c$.
  - **১. কর্ণ নির্ণয়**: diagonal $AF$; in $\triangle ABC$: $AC^2=a^2+b^2$; in $\triangle AFC$ ($FC\perp AC$): $AF^2=AC^2+CF^2$;
    **কর্ণ $=\sqrt{a^2+b^2+c^2}$**. Figures: shaded box "আয়তাকার ঘনবস্তু" and wire-frame box with $AC$, $AF$.
  - **২. সমগ্র তলের ক্ষেত্রফল** (starts; 6 faces, opposite faces equal) …

### PDF 324 (printed ৩১৯)

- (cont.) **সমগ্র তলের ক্ষেত্রফল $=2(ab+bc+ca)$**. Figure: the net (unfolded box) with faces labelled.
- **৩. আয়তন $=$ দৈর্ঘ্য $\times$ প্রস্থ $\times$ উচ্চতা $=abc$**.
- **উদাহরণ ২৮** — box $25\times20\times15$ সে.মি. → surface $2350$ বর্গ সে.মি., volume $7500$ ঘন সে.মি.,
  diagonal $\sqrt{1250}=35.363$ সে.মি. (প্রায়) [exact $35.355$; see notes].
- **কাজ box (PDF 324)**: measure the length, width, height (thickness) of your maths book and find its volume, total
  surface area and diagonal. (Practical — writer supplies a sample measurement.)
- **Sub-heading: ঘনক (Cube)** — Definition: a rectangular solid with length = width = height ($=a$).
  **১. কর্ণ $=\sqrt3a$; ২. সমগ্র তলের ক্ষেত্রফল $=6a^2$; ৩. আয়তন $=a^3$**. Figure: cube $ABCDEFGH$.

### PDF 325 (printed ৩২০)

- **উদাহরণ ২৯** — cube, total surface $96$ বর্গমিটার → $a=4$ → diagonal $4\sqrt3=6.928$ মিটার (প্রায়).
- **কাজ box (PDF 325)**: three metal cubes of edges $3$, $4$, $5$ সে.মি. are melted into one new cube; find its total surface
  area and diagonal. [volume $216$ → edge $6$; surface $216$ বর্গ সে.মি.; diagonal $6\sqrt3\approx10.392$ সে.মি.]
- **Sub-heading: বেলন (Cylinder)** — Definition: rotating a rectangle about one of its sides as axis generates a
  **সমবৃত্তভূমিক বেলন / সিলিন্ডার**; the two ends are বৃত্তাকার তল, the curved surface is বক্রপৃষ্ঠ, the whole surface is পৃষ্ঠতল;
  the rotating side parallel to the axis is the **সৃজক / উৎপাদক রেখা**. Figures: rectangle rotating about its axis (labels সৃজক,
  অক্ষ, উচ্চতা); cylinder unrolled into two circles (area $\pi r^2$ each) and a rectangle $2\pi r\times h$ (area $2\pi rh$).
- **Formulas** (base radius $r$, height $h$): **১. ভূমির ক্ষেত্রফল $=\pi r^2$; ২. বক্রপৃষ্ঠের ক্ষেত্রফল $=$ ভূমির পরিধি $\times$ উচ্চতা $=2\pi rh$;
  ৩. সমগ্র তলের (পৃষ্ঠতলের) ক্ষেত্রফল $=2\pi r(r+h)$; ৪. আয়তন $=$ ভূমির ক্ষেত্রফল $\times$ উচ্চতা $=\pi r^2h$**.

### PDF 326 (printed ৩২১)

- **উদাহরণ ৩০** — cylinder $h=10$ সে.মি., $r=7$ সে.মি. → volume $3.1416\times49\times10=1539.38$ ঘন সে.মি. (প্রায়);
  total surface $2\times3.1416\times7\times17=747.7$ [printed with the wrong unit "বর্গমিটার" — should be বর্গ সে.মি.].
- **কাজ box (PDF 326)**: roll a rectangular sheet of paper into a right circular cylinder; find its surface area and volume.
  (Practical — writer supplies sample dimensions; rolled length = circumference $2\pi r$.)
- **উদাহরণ ৩১** (creative ক-খ-গ; continues PDF 327) — a box with lid, outer measures $10$, $9$, $7$ সে.মি.; inner total surface
  $262$ বর্গ সে.মি.; uniform thickness. (ক) volume (outer) $=630$ ঘন সে.মি.; (খ) thickness $x$:
  $(10-2x)(9-2x)+(9-2x)(7-2x)+(7-2x)(10-2x)=131$ → $3x^2-26x+23=0$ …

### PDF 327 (printed ৩২২)

- উদাহরণ ৩১ (cont.): (খ) $(x-1)(3x-23)=0$ → $x=1$ (reject $\frac{23}{3}\approx7.67$: thickness cannot exceed an outer measure) → $1$ সে.মি.;
  (গ) rhombus with side $=$ the largest measure ($10$ সে.মি.), one diagonal $16$ সে.মি. → half-diagonals $8$, $6$ → other diagonal $12$ →
  area $\frac12\cdot16\cdot12=96$ বর্গ সে.মি. Figure: rhombus $ABCD$ with centre $O$.
- **উদাহরণ ৩২** — cube whose face diagonal is $8\sqrt2$ সে.মি. → $a=8$; space diagonal $8\sqrt3=13.856$ সে.মি. (প্রায়); volume $512$ ঘন সে.মি.
  (uses face diagonal $=\sqrt2a$).
- **উদাহরণ ৩৩** (statement; solution PDF 328) — rectangle $12$ সে.মি. $\times$ $5$ সে.মি. rotated about its longer side → surface area and volume.

### PDF 328 (printed ৩২৩) — top

- উদাহরণ ৩৩ (solution): cylinder $h=12$, $r=5$ → পৃষ্ঠতল $2\times3.1416\times5\times17=534.071$ বর্গ সে.মি. (প্রায়);
  আয়তন $3.1416\times25\times12=942.48$ ঘন সে.মি. (প্রায়).
- **অনুশীলনী ১৬.৪** starts (questions ১–৬ on this page).

### Summary of formulas the chapter establishes (for the "এক নজরে" box)

| shape | formulas |
|---|---|
| ত্রিভুজ | $\frac12\times$ভূমি$\times$উচ্চতা; সমকোণী $\frac12ab$; $\frac12ab\sin C$; $\sqrt{s(s-a)(s-b)(s-c)}$; সমবাহু $\frac{\sqrt3}{4}a^2$ (উচ্চতা $\frac{\sqrt3}{2}a$); সমদ্বিবাহু $\frac b4\sqrt{4a^2-b^2}$ |
| আয়তক্ষেত্র | ক্ষেত্রফল $ab$, পরিসীমা $2(a+b)$, কর্ণ $\sqrt{a^2+b^2}$ |
| বর্গক্ষেত্র | $a^2$, পরিসীমা $4a$, কর্ণ $\sqrt2a$ |
| সামান্তরিক | $bh$ ; $dh$ |
| রম্বস | $\frac12d_1d_2$ |
| ট্রাপিজিয়াম | $\frac12h(a+b)$ |
| সুষম বহুভুজ | $\frac{na^2}{4}\cot\frac{180^\circ}{n}$; প্রতি শীর্ষকোণের অর্ধেক $\theta=90^\circ-\frac{180^\circ}{n}$ |
| বৃত্ত | পরিধি $2\pi r$; চাপ $s=\frac{\pi r\theta}{180}$; ক্ষেত্রফল $\pi r^2$; বৃত্তকলা $\frac{\theta}{360}\pi r^2$; বলয় (রাস্তা) $\pi(R^2-r^2)$ |
| আয়তাকার ঘনবস্তু | কর্ণ $\sqrt{a^2+b^2+c^2}$; সমগ্রতল $2(ab+bc+ca)$; আয়তন $abc$ |
| ঘনক | কর্ণ $\sqrt3a$; সমগ্রতল $6a^2$; আয়তন $a^3$ |
| বেলন | ভূমি $\pi r^2$; বক্রপৃষ্ঠ $2\pi rh$; সমগ্রতল $2\pi r(r+h)$; আয়তন $\pi r^2h$ |
| একক | $1$ হেক্টর $=10000$ বর্গমিটার |

---

## (b) EXERCISES

### অনুশীলনী ১৬.১ — PDF 305–306 (printed ৩০০–৩০১) — 10 questions; key has ১–৯

| # | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | word problem | right triangle, hypotenuse $25$ মি., one leg $\frac34$ of other → legs | 0 | 305 |
| ২ | word problem | $20$ মি. ladder upright on wall; slide foot so top drops $4$ মি. | 0 | 305 |
| ৩ | word problem | isosceles triangle, perimeter $16$ মি., equal side $\frac56$ of base → area | 0 | 305 |
| ৪ | word problem | sides $25$, $27$ সে.মি., perimeter $84$ সে.মি. → area (Heron) | 0 | 305 |
| ৫ | word problem | equilateral: side $+2$ মি. → area $+6\sqrt3$ বর্গমিটার → side | 0 | 305 |
| ৬ | word problem | sides $26$, $28$ মি., area $182$ বর্গমিটার → included angle | 0 | 306 |
| ৭ | word problem | isosceles, equal sides $10$ মি., area $48$ বর্গমিটার → base (two answers) | 0 | 306 |
| ৮ | word problem | roads at $135^\circ$; speeds $7$, $5$ কি.মি./ঘণ্টা; after $4$ h → distance | 0 | 306 |
| ৯ | word problem | equilateral; perpendiculars $6,7,8$ সে.মি. from interior point → side, area | 0 | 306 |
| ১০ | creative | right triangle: লম্ব $=\frac{11}{12}$ভূমি $-6$, অতিভুজ $=\frac43$ভূমি $-3$ | 3 (ক, খ, গ) | 306 |

Q১০ parts: (ক) with base $x$, express the area in terms of $x$; (খ) find the base; (গ) if the base is $12$ সে.মি., area of the
equilateral triangle with the same perimeter.
Figures a writer should draw: Q২ (two ladder positions), Q৮ (like উদাহরণ ৬: perpendicular dropped to the extended road),
Q৯ (equilateral triangle with interior point joined to the three vertices → three small triangles).

### অনুশীলনী ১৬.২ — PDF 315–317 (printed ৩১০–৩১২) — 16 questions; key has ১–১৩

| # | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | word problem | rectangle, length $=2\times$ width, area $512$ বর্গমিটার → perimeter | 0 | 315 |
| ২ | word problem | $80\times60$ মি. land, pond in the middle, bank width $4$ মি. → bank area | 0 | 315 |
| ৩ | word problem | $40\times30$ মি. garden, pond with equal bank, pond $=\frac12$ garden → pond sides | 0 | 315 |
| ৪ | word problem | square field, $5$ মি. road outside, road area $500$ বর্গমিটার → field area | 0 | 315 |
| ৫ | word problem | square & rectangle equal perimeters; rectangle $l=3w$, area $768$; $40$ সে.মি. square stones → count | 0 | 315 |
| ৬ | word problem | rectangle area $160$ বর্গমিটার; length $-6$ মি. → square → sides | 0 | 315 |
| ৭ | word problem | parallelogram, base $=\frac34$ height, area $363$ বর্গমিটার → base, height | 0 | 316 |
| ৮ | word problem | parallelogram (base $125$, height $5$ মি.) = square in area → square's diagonal | 0 | 316 |
| ৯ | word problem | parallelogram sides $30$, $26$ সে.মি., shorter diagonal $28$ → other diagonal | 0 | 316 |
| ১০ | word problem | rhombus, perimeter $180$ সে.মি., shorter diagonal $54$ → other diagonal, area | 0 | 316 |
| ১১ | word problem | trapezium: parallel sides differ by $8$ সে.মি., distance $24$, area $312$ → sides | 0 | 316 |
| ১২ | word problem | trapezium: parallel sides $31$, $11$ সে.মি.; other sides $10$, $12$ → area | 0 | 316 |
| ১৩ | word problem | regular octagon, centre-to-vertex $1.5$ মি. → area | 0 | 316 |
| ১৪ | creative | rectangular plot $150$ মি. long, area $15000$; $3$ মি. road outside; isosceles vegetable plot | 3 (ক, খ, গ) | 316 |
| ১৫ | figure problem | square of side $22$ সে.মি. with four triangles (height $12$) → polygon area | 0 (1 figure) | 316 |
| ১৬ | figure problem | areas of four given polygons (figures) | 4 figures | 317 |

Q১৪ stem: a rectangular plot of length $150$ মিটার and area $15000$ বর্গমিটার; a $3$ মিটার wide road outside all round; inside
the plot an isosceles-triangle-shaped piece with base equal to the plot's length is used for vegetables; the triangle's area is
half the rectangle's. Parts: (ক) area of a regular hexagon of side $5$ সে.মি. (independent of the stem); (খ) area of the road;
(গ) perimeter of the vegetable plot.

Q১৫ figure (PDF 316 bottom): a square (tick marks on its sides, bottom side labelled "$22$ সে.মি.") with a triangle on each
side; outer apexes $A$ (top), $B$ (left), $C$ (bottom), $D$ (right). From $A$ a vertical segment is drawn down to the top side
of the square, labelled "$12$ সে.মি." (the height of the top triangle). The four triangles are meant to be congruent.

Q১৬ figures (PDF 317 top), left to right:
1. Quadrilateral $ABCD$: right angle at $A$; $AB=4$ সে.মি. (bottom), $AD=2$ সে.মি. (left, vertical), $DC=1.5$ সে.মি. (top), $CB=3$ সে.মি.
   (slant). Drawn like a right trapezium but **no parallel marks** — see notes.
2. Quadrilateral $ABCD$: right angle at $A$; $AB=18$ সে.মি. (bottom), $AD=10$ সে.মি. (left), $DC=12$ সে.মি. (top, slanting down to the right);
   $AD$ and $CB$ carry the same double tick → $CB=AD=10$ সে.মি.
3. Polygon $ABCDE$ fan of three right triangles with common vertex $A$ (bottom-left): $AB$ vertical; $\triangle ABC$ with
   $\angle ABC=60^\circ$, $BC=\sqrt2$ cm, right angle at $C$; $\triangle ACD$ with right angle at $D$, $\angle CAD=30^\circ$;
   $\triangle ADE$ with right angle at $E$, $\angle DAE=30^\circ$, $AE$ horizontal.
4. Square (all four sides ticked, labelled "$25$ সে.মি.") with a triangle on each side; outer vertices $A$ (top), $B$ (left), $C$ (bottom),
   $D$ (right); the outer lines pass straight through the square's corners (outer figure = square $ABCD$). No height printed.

### অনুশীলনী ১৬.৩ — PDF 322–323 (printed ৩১৭–৩১৮) — 10 questions; key has ১–৯

| # | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | word problem | arc with central angle $30^\circ$, diameter $126$ সে.মি. → arc length | 0 | 322 |
| ২ | word problem | horse at $66$ মি./মিনিট circles a field in $1\frac12$ min → diameter | 0 | 322 |
| ৩ | word problem | sector area $77$ বর্গমিটার, $r=21$ মি. → central angle | 0 | 322 |
| ৪ | word problem | $r=14$ সে.মি., central angle $75^\circ$ → sector area | 0 | 322 |
| ৫ | word problem | road round a circular field; outer − inner circumference $44$ মি. → width | 0 | 322 |
| ৬ | word problem | circular park diameter $26$ মি., $2$ মি. path outside → path area | 0 | 322 |
| ৭ | word problem | wheels of diameter $28$ and $35$ সে.মি. over $88$ মি. → extra whole turns | 0 | 322 |
| ৮ | word problem | circumference $220$ মি. → side of inscribed square | 0 | 322 |
| ৯ | word problem | circle circumference = equilateral triangle perimeter → ratio of areas | 0 | 322 |
| ১০ | figure problem | areas of four shaded figures | 4 figures | 323 |

Q১০ figures (PDF 323 top), left to right — all shaded regions:
1. A triangle with a semicircle on its top side: top side (= diameter of the semicircle) $9$ সে.মি., left vertical side $8$ সে.মি.,
   slant side $10$ সে.মি.; triangle + semicircle both shaded. (Sides $9,8,10$ do not form a right triangle → Heron.)
2. A square of side $4$ সে.মি. (equal-side ticks, right-angle mark at bottom-right) with a semicircle on its top side; all shaded.
3. A rectangle $12$ সে.মি. (bottom) by $10$ সে.মি. (right side, right-angle mark) from which a semicircle on the bottom side (diameter $12$)
   is removed; the part of the rectangle outside the semicircle is shaded.
4. A square of side $12$ সে.মি. with its inscribed circle (centre dot); the four corner regions outside the circle are shaded.

### অনুশীলনী ১৬.৪ — PDF 328–329 (printed ৩২৩–৩২৪) — 12 questions; key has ৩–১০

| # | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | parallelogram adjacent sides $7$, $5$ সে.মি. → half of perimeter | 4 options | 328 |
| ২ | MCQ (i/ii/iii) | three statements of plane geometry about triangles | 4 options | 328 |
| ৩ | word problem | box $16\times12\times4.5$ মি. → surface, diagonal, volume | 0 | 328 |
| ৪ | word problem | box edges in ratio $21:16:12$, diagonal $87$ সে.মি. → surface area | 0 | 328 |
| ৫ | word problem | box on $48$ বর্গমিটার base, height $3$, diagonal $13$ মি. → length, width | 0 | 328 |
| ৬ | word problem | wooden box outer $8\times6\times4$ সে.মি., inner surface $88$ → thickness | 0 | 328 |
| ৭ | word problem | wall $25$ মি.$\times6$ মি.$\times30$ সে.মি.; brick $10\times5\times3$ সে.মি. → number of bricks | 0 | 329 |
| ৮ | word problem | cylinder height $12$, radius $5$ সে.মি. → surface, volume | 0 | 329 |
| ৯ | word problem | cylinder curved surface $100$ বর্গ সে.মি., volume $150$ ঘন সে.মি. → $h$, $r$ | 0 | 329 |
| ১০ | word problem | iron pipe, inner/outer diameter $12$/$14$ সে.মি., $5$ মি. long, $7.2$ g/cm³ → weight | 0 | 329 |
| ১১ | creative | figure: square of side $12$ + sector of $30^\circ$ | 3 (ক, খ, গ) | 329 |
| ১২ | creative | parallelogram $ABCD$ and rectangle $BCEF$ on the same base $BC$ | 3 (ক, খ, গ) | 329 |

Q১ options: (ক) $12$ (খ) $20$ (গ) $24$ (ঘ) $28$.
Q২ statements ("সমতলীয় জ্যামিতিতে—"): (i) each angle of an equilateral triangle is less than one right angle; (ii) the two acute
angles of a right triangle sum to one right angle; (iii) if any side of a triangle is produced, the exterior angle is greater
than each of the opposite interior angles. Options: (ক) i ও ii (খ) i ও iii (গ) ii ও iii (ঘ) i, ii ও iii.
Q১১ ("চিত্রটি বর্গক্ষেত্র ও বৃত্তকলায় বিভক্ত।") figure: square $ABCD$ ($A$ top-left, $D$ top-right, $B$ bottom-left, $C$ bottom-right,
right-angle mark at $C$, equal ticks on all sides), top side $AD$ labelled "$12$" (no unit printed); sector $DAE$ with centre $A$,
$\angle DAE=30^\circ$, arc $DE$ labelled "বৃত্তচাপ", $E$ above-right of $D$. Parts: (ক) diagonal and perimeter of the square;
(খ) area of the whole figure; (গ) a regular hexagon whose side equals the side of the square is inscribed in a circle — find the
area of the part of the circle not occupied (circle − hexagon).
Q১২ parts: (ক) taking the same height, draw the parallelogram and the rectangle; (খ) show that the perimeter of $ABCD$ is
greater than that of $BCEF$; (গ) the rectangle's length : width $=5:3$ and its perimeter is $48$ মিটার → area of the parallelogram.
((খ) is a short proof: the slant side $AB$ is a hypotenuse, so $AB>BF$; a non-rectangular parallelogram is intended.)

### নমুনা প্রশ্ন — PDF 329–330 (printed ৩২৪–৩২৫) — 6 questions, numbering restarts at ১; NOT in the key

Printed heading «নমুনা প্রশ্ন» with three sub-headings: বহুনির্বাচনি প্রশ্ন (১–৪), সৃজনশীল প্রশ্ন (৫), সংক্ষিপ্ত-উত্তর প্রশ্ন (৬).

| # | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | equilateral triangle side $6$ সে.মি. → area | 4 options | 329 |
| ২ | MCQ (i/ii/iii) | square: side $a$, diagonal $d$ — three statements | 4 options | 329 |
| ৩ | MCQ (figure) | diagonal of rectangle $ABCD$ ($12\times8$) | 4 options | 330 |
| ৪ | MCQ (figure) | "পরিধি" of semicircle $AGB$ (diameter $12$) | 4 options | 330 |
| ৫ | creative | দৃশ্যকল্প ১: rectangle area $1200$; দৃশ্যকল্প ২: square of side $40$ in a circle | 3 (ক, খ, গ) | 330 |
| ৬ | short answer | four independent one-step problems | 4 (ক, খ, গ, ঘ) | 330 |

Q১ options: (ক) $3\sqrt3$ (খ) $4\sqrt3$ (গ) $6\sqrt3$ (ঘ) $9\sqrt3$.
Q২: (i) ক্ষেত্রফল $a^2$ বর্গ একক (ii) পরিসীমা $2ad$ একক (iii) $d=\sqrt2a$. Options: (ক) i ও ii (খ) i ও iii (গ) ii ও iii (ঘ) i, ii ও iii.
Figure for Q৩–৪ ("চিত্রের তথ্য অনুসারে নিচের ৩ ও ৪ নং প্রশ্নের উত্তর দাও", PDF 330 top): rectangle $ABCD$ ($A$ bottom-left, $B$ bottom-right,
$C$ top-right, $D$ top-left), $AB=12$ সে.মি., $BC=8$ সে.মি. (single ticks on $AB$, $DC$; double ticks on $AD$, $BC$); triangle $DEC$ on top with
apex $E$ and height $10$ সে.মি. (vertical from $E$ to the midpoint of $DC$); triangle $AFD$ on the left with apex $F$, angle $30^\circ$ marked
at $A$ ($\angle FAD$); semicircle $AGB$ below on diameter $AB$ (labelled "অর্ধবৃত্ত").
Q৩ options: (ক) $13$ (খ) $14$ (গ) $14.4$ (ঘ) $15$. Q৪ options: (ক) $18$ (খ) $18.85$ (প্রায়) (গ) $37.7$ (প্রায়) (ঘ) $96$.
Q৫: দৃশ্যকল্প ১: a rectangle has area $1200$ বর্গ সে.মি.; reducing its length by $10$ সে.মি. makes it a square. দৃশ্যকল্প ২: a square
inscribed in a circle has side $40$ সে.মি. Parts: (ক) a rectangular solid has length $5$ সে.মি., width $4$ সে.মি., diagonal $5\sqrt2$ সে.মি. →
height; (খ) perimeter of the rectangle; (গ) length of the arc that a side of the square of দৃশ্যকল্প ২ cuts off from the circle.
Q৬: (ক) the distance from the centre of a regular quadrilateral (সুষম চতুর্ভুজ = square) to any vertex is $4$ সে.মি. → its area;
(খ) a parallelogram has a diagonal $6$ সে.মি. and area $18$ বর্গ সে.মি. → perpendicular from the opposite vertex to that diagonal;
(গ) a cube-shaped object has surface area $2400$ বর্গ সে.মি. → its diagonal; (ঘ) a right circular cylinder has curved surface $4400$ বর্গ সে.মি.
and height $30$ সে.মি. → total surface area.

---

## Notes for writers (misprints, ambiguities, figure dependencies)

1. **$\pi=3.1416$** is the book's value; keep it so answers match the key. Several printed values are truncated, not rounded:
   উদাহরণ ২১ ($2450.448\to2450.44$), উদাহরণ ৩৩ and ১৬.৪ প্রশ্ন ৮ ($534.072$ with $3.1416$; printed $534.071$ = true-$\pi$ value),
   ১৬.১ প্রশ্ন ৮ (key $44.44$, correctly $44.45$), ১৬.২ প্রশ্ন ৮ (key $35.35$, correctly $35.36$), ১৬.২ প্রশ্ন ১৩ (key $6.363$, correctly $6.364$).
2. **উদাহরণ ৭ (ক)** prints "$\sqrt{(25)^{-}(15)^2}$" — means $\sqrt{25^2-15^2}$.
3. **উদাহরণ ২৮** prints "$\sqrt{624+400+225}$" (should be $625$) and the result "$35.363$" — $\sqrt{1250}=35.355$. Do not copy $35.363$.
4. **উদাহরণ ৩০** prints the total surface area with unit "বর্গমিটার" — the data are in সে.মি., so it is $747.7$ বর্গ সে.মি.
5. **উদাহরণ ১২**: the book's $17.77$ uses rounded intermediates; exact $\sqrt{316}\approx17.78$. A cleaner route: sum of squares of
   diagonals $=2(a^2+b^2)$ — but the textbook method (Heron → height → Pythagoras) should be the one shown; the same method is
   expected in ১৬.২ প্রশ্ন ৯ (key $48.66=\sqrt{2368}$).
6. **Terminology**: the book uses "বৃত্তাংশ" loosely — "বৃত্তাংশের দৈর্ঘ্য" means arc length, "বৃত্তাংশের ক্ষেত্রফল" (উদাহরণ ১৯, ১৬.৩ প্রশ্ন ৩, ৪)
   means sector area; "বৃত্তকলা" = sector, "বৃত্তচাপ" = arc.
7. **সুষম বহুভুজ derivation (PDF 312)** writes "$(2\theta n+4)$ সমকোণ" mixing $\theta$ (an angle) with counts of right angles — explain it
   cleanly in degrees: $n\cdot2\theta+360^\circ=n\cdot180^\circ$.
8. **১৬.১ প্রশ্ন ৬**: $\sin\theta=\frac12$ gives $30^\circ$ (key) — $150^\circ$ is also mathematically possible; mention it in one line.
9. **১৬.১ প্রশ্ন ৯** prints "…একটি বিন্দু থেকে তিনটির উপর অঙ্কিত লম্বের দৈর্ঘ্য…" — the word বাহু is missing ("বাহু তিনটির উপর").
10. **১৬.১ প্রশ্ন ১০ (খ)**: the quadratic $x^2-48x+432=0$ has two valid roots, $12$ and $36$ (triangles $12,5,13$ and $36,27,45$); part (গ)
    then fixes the base at $12$ সে.মি.
11. **১৬.২ প্রশ্ন ১৪ (ক)** is unrelated to the stem. (গ) needs the triangle's height $=100$ মি. (= the plot's width).
12. **১৬.২ প্রশ্ন ১৫**: the "$12$ সে.মি." is the height of the top triangle; the four triangles are assumed congruent → $1012$ বর্গ সে.মি.
    State the assumption.
13. **১৬.২ প্রশ্ন ১৬, চিত্র ১**: the data are inconsistent with a trapezium (if $DC\parallel AB$ then $CB=\sqrt{2.5^2+2^2}\approx3.20\neq3$).
    Only the right angle at $A$ is marked. Consistent solution: diagonal $BD=\sqrt{20}$, $\triangle ABD=4$, $\triangle BCD$ by Heron
    $\approx0.527$ → $\approx4.53$ বর্গ সে.মি. (The triangle $BCD$ is nearly degenerate: $1.5+3=4.5$ vs $BD\approx4.472$.) Mention in one
    line that treating it as a trapezium would give $5.5$.
    **চিত্র ২**: $CB=AD=10$ from the tick marks; diagonal $BD=\sqrt{424}$; total $90+\sqrt{1575}\approx129.69$ বর্গ সে.মি.
    **চিত্র ৩**: unit printed as "cm" ($\sqrt2$cm); total $\frac{37\sqrt3}{16}\approx4.005$ বর্গ সে.মি.
    **চিত্র ৪**: no height given — take the outer figure as a square through the inner square's corners → $1250$ বর্গ সে.মি.; state the assumption.
14. **১৬.৩ প্রশ্ন ১০, চিত্র ১**: sides $9$, $8$, $10$ — not a right triangle (a right triangle with legs $9$, $8$ would have hypotenuse
    $\approx12.04$); use Heron ($s=13.5$).
15. **১৬.৪ প্রশ্ন ১১**: the figure gives "$12$" without a unit (উদাহরণ ২৭, the same figure type, uses মিটার); answer in "একক" or say
    "ধরি একক সে.মি./মিটার". **১৬.৪ প্রশ্ন ১২ (খ)** assumes $ABCD$ is not itself a rectangle.
16. **নমুনা প্রশ্ন ৪**: "অর্ধবৃত্তের পরিধি" must be read as the curved arc only ($\pi r=18.85$); including the diameter ($30.85$) matches no option.
    **নমুনা প্রশ্ন ৫**: part (ক) is independent of both scenarios. **নমুনা প্রশ্ন ৬ (ঘ)**: $r=\frac{4400}{60\pi}$ is not a round number
    ($\approx23.34$); total $\approx7823.59$ বর্গ সে.মি. with $\pi=3.1416$.
17. **Figures the solutions depend on** (must be redrawn as SVG): উদাহরণ ৬, ৭, ১৭, ২৬, ২৭; কাজ PDF 322; ১৬.২ প্রশ্ন ১৫, ১৬ (4);
    ১৬.৩ প্রশ্ন ১০ (4); ১৬.৪ প্রশ্ন ১১; নমুনা প্রশ্ন ৩–৪ (shared figure). Zoomed crops are in
    `/tmp/claude-0/s/518729737290/scratchpad/work/ch16/zoom/` (c316.jpg, c317.jpg, c317b.jpg, c323.jpg, c323b.jpg, c322.jpg, c329.jpg, c330.jpg).
18. Good candidates for animated figures: Heron derivation (altitude splitting the base), parallelogram → two triangles by a
    diagonal, regular polygon → $n$ triangles from the centre, sector as a fraction of the circle, cylinder unrolling into
    rectangle + two circles, box net, rectangle rotating into a cylinder, space diagonal of a box (two right triangles).

---

## Work packages (as returned in the structured plan)

| # | kind | title | PDF | questions |
|---|---|---|---|---|
| 1 | theory | ১৬.১ ত্রিভুজক্ষেত্রের ক্ষেত্রফল | 299–305 | — |
| 2 | exercise | অনুশীলনী ১৬.১ | 305–306 | ১–১০ |
| 3 | theory | ১৬.২ চতুর্ভুজক্ষেত্রের ক্ষেত্রফল | 306–311 | — |
| 4 | theory | ১৬.৩ সুষম বহুভুজের ক্ষেত্রফল | 312–315 | — |
| 5 | exercise | অনুশীলনী ১৬.২ | 315–316 | ১–৯ |
| 6 | exercise | অনুশীলনী ১৬.২ | 316–317 | ১০–১৬ |
| 7 | theory | ১৬.৪ বৃত্ত সংক্রান্ত পরিমাপ | 317–322 | — |
| 8 | exercise | অনুশীলনী ১৬.৩ | 322–323 | ১–১০ |
| 9 | theory | ১৬.৫ ঘনবস্তু: আয়তাকার ঘনবস্তু, ঘনক ও বেলন | 323–328 | — |
| 10 | exercise | অনুশীলনী ১৬.৪ | 328–329 | ১–৭ |
| 11 | exercise | অনুশীলনী ১৬.৪ | 329 | ৮–১২ |
| 12 | exercise | নমুনা প্রশ্ন | 329–330 | ১–৬ |
