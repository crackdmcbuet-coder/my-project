# অধ্যায় ১১ «স্থানাঙ্ক জ্যামিতি (Coordinate Geometry)» — outline

PDF pages 244-275 (printed pages 239-270; printed = PDF − 5). Chapter 12 starts on PDF 276.
Headings in the textbook are **un-numbered**. The chapter has **no উপপাদ্য, no সম্পাদ্য**, exactly **one অনুসিদ্ধান্ত**
(অনুসিদ্ধান্ত ১, PDF 247), **one কাজ box** (PDF 260), **25 worked examples** (উদাহরণ ১-২৫), **four exercises**
(অনুশীলনী ১১.১, ১১.২, ১১.৩, ১১.৪) and a final block **নমুনা প্রশ্ন** (own numbering ১-৭).
Units throughout: lengths in «একক», areas in «বর্গ একক». Almost every example has a point-plot on a square grid
(axes $X'OX$, $Y'OY$) — the companion book should redraw these as `fig` graphs (grid → axes → points → segments).

## (a) THEORY

### PDF 244 (printed 239) — chapter opening
- Title: অধ্যায় ১১ স্থানাঙ্ক জ্যামিতি (Coordinate Geometry).
- Intro: the part of geometry that studies the algebraic expression of বিন্দু, সরলরেখা, বক্ররেখা is স্থানাঙ্ক জ্যামিতি, also
  called বিশ্লেষণ জ্যামিতি (Analytic Geometry). Plotting points in a plane lets one show lines, curves, triangles,
  quadrilaterals, circles. Introduced by the French mathematician Rene Descartes (ডেকার্তে); hence কার্তেসীয় স্থানাঙ্ক
  (Cartesian Coordinates); Descartes = প্রবর্তক of analytic geometry.
- Road map: part 1 Cartesian coordinates + distance between two points; part 2 area of any triangle / quadrilateral
  formed by straight lines; part 3 slope of a line + equation of the line through two points. Curves are not treated.
- Learning goals (8 bullets): কার্তেসীয় স্থানাঙ্কের ধারণা; দুই বিন্দুর মধ্যবর্তী দূরত্ব; সরলরেখার ঢালের ধারণা; সরলরেখার সমীকরণ;
  স্থানাঙ্কের মাধ্যমে ত্রিভুজের ক্ষেত্রফল; বাহুর দৈর্ঘ্য নির্ণয়ের মাধ্যমে ত্রিভুজ ও চতুর্ভুজের ক্ষেত্রফল; বিন্দুপাতনের মাধ্যমে ত্রিভুজ ও চতুর্ভুজ
  সংক্রান্ত জ্যামিতিক অঙ্কন; সরলরেখার সমীকরণ লেখচিত্রে উপস্থাপন।

### PDF 245 (printed 240) — heading «আয়তাকার কার্তেসীয় স্থানাঙ্ক (Rectangular Cartesian Coordinates)»
- সমতল vs বক্রতল: table top, floor, book cover, sheet of paper are planes; surface of a football or a bottle is curved.
- To fix a point in a plane one needs its distances from two intersecting lines drawn in that plane.
- Definitions: two perpendicular lines $XOX'$ and $YOY'$; $XOX'$ = $x$ অক্ষ ($x$-axis), $YOY'$ = $y$ অক্ষ ($y$-axis),
  intersection $O$ = মূলবিন্দু (origin).
- Figure: point $P(x,y)$ with perpendiculars $PM$ (to the $x$-axis) and $PN$ (to the $y$-axis).
- ভুজ (abscissa) / $x$ স্থানাঙ্ক ($x$-coordinate) = distance from the $y$-axis $= NP = OM = x$.
- কোটি (ordinate) / $y$ স্থানাঙ্ক ($y$-coordinate) = distance from the $x$-axis $= MP = ON = y$.
- ভুজ and কোটি together = স্থানাঙ্ক; written $P(x,y)$.
- $(x,y)$ is a ক্রমজোড় (ordered pair): first = ভুজ, second = কোটি; if $x\neq y$ then $(x,y)$ and $(y,x)$ are different points.
- Definition of আয়তাকার কার্তেসীয় স্থানাঙ্ক (coordinates with respect to a pair of perpendicular axes).
- Sign rules: right of the $y$-axis ভুজ positive, left negative; above the $x$-axis কোটি positive, below negative;
  on the $x$-axis কোটি $=0$, on the $y$-axis ভুজ $=0$ (sentence runs on to PDF 246).

### PDF 246 (printed 241)
- Positive ভুজ / কোটি are measured along $OX$ / $OY$ (or parallel to them), negative along $OX'$ / $OY'$.
- চতুর্ভাগ (quadrant): the axes divide the plane into $XOY$, $YOX'$, $X'OY'$, $Y'OX$; $XOY$ is the first, then second,
  third, fourth anticlockwise. Figure with signs: ১ম $(+,+)$, ২য় $(-,+)$, ৩য় $(-,-)$, ৪র্থ $(+,-)$.
- Heading «দুটি বিন্দুর মধ্যবর্তী দূরত্ব (Distance between two points)»: derivation. $P(x_1,y_1)$, $Q(x_2,y_2)$;
  perpendiculars $PM$, $QN$ on the $x$-axis and $PR\perp QN$. $PR=MN=ON-OM=x_2-x_1$, $QR=NQ-NR=y_2-y_1$;
  right triangle $PQR$ with hypotenuse $PQ$; Pythagoras: $PQ^2=PR^2+QR^2$.
- **Formula (distance):** $PQ=\sqrt{(x_2-x_1)^2+(y_2-y_1)^2}$; the negative root is discarded because a distance is
  never negative.

### PDF 247 (printed 242)
- $QP=\sqrt{(x_1-x_2)^2+(y_1-y_2)^2}=PQ$ (the distance is the same in both directions).
- **অনুসিদ্ধান্ত ১:** distance of $P(x,y)$ from the origin $(0,0)$ is $\sqrt{x^2+y^2}$.
- **উদাহরণ ১** — plot $(1,1)$ and $(2,2)$, distance $=\sqrt2$.
- **উদাহরণ ২** — $O(0,0)$, $P(3,0)$, $Q(0,3)$: the three distances ($3$, $3$, $3\sqrt2$); figure is a সমদ্বিবাহু ত্রিভুজ and why.
- **উদাহরণ ৩** (statement) — triangle $A(2,0)$, $B(7,0)$, $C(3,4)$: plot, draw, perimeter to five decimals.

### PDF 248 (printed 243)
- উদাহরণ ৩ solution: $AB=5$, $BC=4\sqrt2$, $AC=\sqrt{17}$; perimeter $5+4\sqrt2+\sqrt{17}=14.77996$ একক (প্রায়).
- **উদাহরণ ৪** — show $(0,-1)$, $(-2,3)$, $(6,7)$, $(8,3)$ are the vertices of an আয়তক্ষেত্র: opposite sides equal
  ($2\sqrt5$, $4\sqrt5$) ⇒ সামান্তরিক; diagonal $BD=10$ and $AB^2+AD^2=BD^2$ ⇒ $\angle BAD$ is a right angle ⇒ rectangle.

### PDF 249 (printed 244)
- **উদাহরণ ৫** — show $(-3,-3)$, $(0,0)$, $(3,3)$ cannot form a triangle: $AB+BC=AC$ (two sides together equal the
  third), and the plot shows the three points on one line.
- **অনুশীলনী ১১.১** begins (Q1-4).

### PDF 250 (printed 245)
- অনুশীলনী ১১.১ Q5-9.
- Heading «ত্রিভুজক্ষেত্রের ক্ষেত্রফল (Area of triangles)»: three non-collinear points joined give a triangle; one single
  formula gives the area of any triangle from its side lengths; a quadrilateral is split into two triangles; the
  side-length method matters for measuring triangular / quadrilateral land whose corner coordinates are unknown.
  Two methods will be used.
- Sub-heading «পদ্ধতি ১: বাহুর দৈর্ঘ্য ও পরিসীমার সাহায্যে ক্ষেত্রফল নির্ণয়»; «ক্ষেত্রফল নির্ণয়ের সূত্র» starts:
  $A(x_1,y_1)$, $B(x_2,y_2)$, $C(x_3,y_3)$.

### PDF 251 (printed 246)
- Notation (figure of $\triangle ABC$): $c=AB=\sqrt{(x_1-x_2)^2+(y_1-y_2)^2}$, $a=BC=\sqrt{(x_2-x_3)^2+(y_2-y_3)^2}$,
  $b=AC=\sqrt{(x_1-x_3)^2+(y_1-y_3)^2}$.
- Perimeter $2s=a+b+c$, $s=\frac12(a+b+c)$ = half the perimeter (অর্ধপরিসীমা).
- **Formula «ত্রিভুজ ক্ষেত্রের ক্ষেত্রফল নির্ণয়ের সূত্র»:** area of $\triangle ABC=\sqrt{s(s-a)(s-b)(s-c)}$ বর্গ একক (proof: general
  mathematics book, পরিমিতি chapter).
- লক্ষণীয়: there are several area formulas, but this one works for every triangle.
- **উদাহরণ ৬** (statement) — $A(2,5)$, $B(-1,1)$, $C(2,1)$: rough sketch, area from perimeter and sides; guess the type of
  triangle from the picture and justify.

### PDF 252 (printed 247)
- উদাহরণ ৬ solution: $c=5$, $a=3$, $b=4$, $s=6$, area $6$; right-angled by the converse of Pythagoras
  ($BC^2+CA^2=AB^2$; $AB$ hypotenuse, $\angle ACB$ right).
- **উদাহরণ ৭** — $A(2,-4)$, $B(-4,4)$, $C(3,3)$: draw, area via side lengths, name the triangle with reasons.
  $c=10$, $a=b=5\sqrt2$, $s=5+5\sqrt2$ (continues).

### PDF 253 (printed 248)
- উদাহরণ ৭ end: area $=5\sqrt{(5\sqrt2)^2-5^2}=25$; সমদ্বিবাহু ($BC=CA$) and সমকোণী ($AB^2=BC^2+CA^2$).
- **উদাহরণ ৮** — $A(-2,0)$, $B(5,0)$, $C(1,4)$: side lengths and area. $c=7$, $a=4\sqrt2$, $b=5$, $s=6+2\sqrt2$ (continues).

### PDF 254 (printed 249)
- উদাহরণ ৮ end: area $=\sqrt{(6^2-(2\sqrt2)^2)((2\sqrt2)^2-1^2)}=\sqrt{28\cdot7}=14$; বিষমবাহু.
- লক্ষণীয়: the three triangles were right-angled, isosceles right-angled and scalene — one formula handled all.
- **উদাহরণ ৯** — quadrilateral $A(1,0)$, $B(0,1)$, $C(-1,0)$, $D(0,-1)$: draw; area from two sides and a diagonal.
  All sides $\sqrt2$ ⇒ বর্গ বা রম্বস; $AB^2+BC^2=AC^2$ ⇒ বর্গক্ষেত্র; area $=2\times\triangle ABC$; $s=1+\sqrt2$ (continues).

### PDF 255 (printed 250)
- উদাহরণ ৯ end: $\triangle ABC=1$, $ABCD=2$ বর্গ একক. মন্তব্য: side² works for a square, length × breadth for a rectangle,
  but neither works for an arbitrary quadrilateral.
- **উদাহরণ ১০** — irregular quadrilateral $A(-1,1)$, $B(2,-1)$, $C(3,3)$, $D(1,6)$: every side and one diagonal, area by two
  Heron triangles with decimals ($\triangle ABC$: $s=6.1004$, area $7$; $\triangle ACD$: $s=6.7315$, area $7.9983$; total
  $14.998\approx15$). মন্তব্য: neither square, rectangle, parallelogram nor rhombus — the method suits irregular plots.
  (Exact value is $15$: $\triangle ABC=7$, $\triangle ACD=8$.)

### PDF 256 (printed 251)
- **উদাহরণ ১১** (three parts) — $A(2,-3)$, $B(3,0)$, $C(0,1)$, $D(-1,-2)$: (ক) show $ABCD$ is a রম্বস (all sides
  $\sqrt{10}$); (খ) lengths of $AC$, $BD$ ($\sqrt{20}$ each) and test whether it is a বর্গ ($AB^2+BC^2=AC^2$, $\angle ABC$
  right ⇒ square); (গ) area through triangles: $s=\sqrt{10}+\sqrt5$ (continues).

### PDF 257 (printed 252)
- উদাহরণ ১১ (গ) end: $\triangle ABC=\sqrt{5\cdot((\sqrt{10})^2-(\sqrt5)^2)}=5$; $ABCD=10$. মন্তব্য: easy way $(\sqrt{10})^2=10$.
- Sub-heading «পদ্ধতি ২: শীর্ষবিন্দুর স্থানাঙ্কের সাহায্যে ক্ষেত্রফল নির্ণয়»: area straight from vertex coordinates (triangle
  and any polygon); not usable in practice for land because corner coordinates are unknown while sides can be
  measured (then method 1) — so both methods must be known.
- «ত্রিভুজক্ষেত্রের ক্ষেত্রফল নির্ণয়ের সাধারণ সূত্র»: $A(x_1,y_1)$, $B(x_2,y_2)$, $C(x_3,y_3)$ arranged **anticlockwise**
  (ঘড়ির কাঁটার বিপরীত দিকে). Figure: feet $D(x_3,0)$, $E(x_2,0)$, $F(x_1,0)$ on the $x$-axis; polygon $ABCDF$ =
  $\triangle ABC$ + trapezium $ACDF$ = trapezium $ABEF$ + trapezium $BCDE$.

### PDF 258 (printed 253)
- Derivation: $\triangle ABC=$ trap $ABEF$ + trap $BCDE$ − trap $ACDF$
  $=\frac12(y_2+y_1)(x_1-x_2)+\frac12(y_3+y_2)(x_2-x_3)-\frac12(y_3+y_1)(x_1-x_3)$
  $=\frac12(x_1y_2+x_2y_3+x_3y_1-x_2y_1-x_3y_2-x_1y_3)$.
- Memory picture: the array $\begin{vmatrix}x_1&x_2&x_3&x_1\\y_1&y_2&y_3&y_1\end{vmatrix}$ with ↘ products taken positive
  ($x_1y_2+x_2y_3+x_3y_1$) and ↗ products negative ($-x_2y_1-x_3y_2-x_1y_3$).
- **Formula (boxed):** $\triangle ABC$ এর ক্ষেত্রফল $=\dfrac12\begin{vmatrix}x_1&x_2&x_3&x_1\\y_1&y_2&y_3&y_1\end{vmatrix}$ বর্গ একক.
- মন্তব্য (rule): the vertices MUST be taken anticlockwise.
- **উদাহরণ ১২** — area of $A(2,3)$, $B(5,6)$, $C(-1,4)$ by the formula: $\frac12(12+20-3-15+6-8)=6$.

### PDF 259 (printed 254)
- **উদাহরণ ১৩** — $A(1,3)$, $B(5,1)$, $C(3,r)$ with area $4$: area $=(2r-4)$, $\lvert 2r-4\rvert=4$ ⇒ $r=0,\ 4$.
- Sub-heading «চতুর্ভুজক্ষেত্রের ক্ষেত্রফল»: $A(x_1,y_1)$, $B(x_2,y_2)$, $C(x_3,y_3)$, $D(x_4,y_4)$ anticlockwise; figure with
  diagonal $AC$; $ABCD=\triangle ABC+\triangle ACD$.

### PDF 260 (printed 255)
- Derivation by adding the two triangle arrays.
- **Formula (quadrilateral):** $\dfrac12\begin{vmatrix}x_1&x_2&x_3&x_4&x_1\\y_1&y_2&y_3&y_4&y_1\end{vmatrix}$
  $=\frac12(x_1y_2+x_2y_3+x_3y_4+x_4y_1-x_2y_1-x_3y_2-x_4y_3-x_1y_4)$ বর্গ একক.
- **Formula (pentagon):** $ABCDE$ anticlockwise $=\triangle ABC+\triangle ACD+\triangle ADE$
  $=\dfrac12\begin{vmatrix}x_1&x_2&x_3&x_4&x_5&x_1\\y_1&y_2&y_3&y_4&y_5&y_1\end{vmatrix}$ বর্গ একক; same idea for any বহুভুজ.
  Figure: pentagon with diagonals $AC$, $AD$ dotted.
- **কাজ box (PDF 260):** derive the area formula of a ষড়ভুজ (hexagon) using the method used for the quadrilateral.
- **উদাহরণ ১৪** (statement) — area of quadrilateral $A(1,4)$, $B(-4,3)$, $C(1,-2)$, $D(4,0)$.

### PDF 261 (printed 256)
- উদাহরণ ১৪ solution: $\frac12(3+8+0+16+16-3+8-0)=24$ বর্গ একক.
- **অনুশীলনী ১১.২** begins (Q1-8).

### PDF 262 (printed 257)
- অনুশীলনী ১১.২ Q9.
- Heading «সরলরেখার ঢাল (Gradient or slope of a straight line)»: overview of the last part — slope, algebraic form
  of a line, line through two points, intersection points and triangles formed by three lines; a linear equation in
  two variables represents a straight line and a common solution is the intersection point.
- Sub-heading «ঢাল (Gradient or slope)»: line $AB$ through $A(2,3)$, $B(6,7)$ makes angle $\theta$ with the positive
  $x$-axis; $m=\dfrac{y\text{ স্থানাঙ্কের পরিবর্তন}}{x\text{ স্থানাঙ্কের পরিবর্তন}}=\dfrac{7-3}{6-2}=1$ (figure with rise $4$, run $4$).
- **Formula (slope):** $m=\dfrac{y_2-y_1}{x_2-x_1}=\dfrac{rise}{run}=\dfrac{\text{ওঠা}}{\text{হাঁটা}}$.
- **Relation:** $m=\tan\theta$ ($\theta$ = angle with the positive direction of the $x$-axis); here $\tan\theta=1$, $\theta=45^\circ$.

### PDF 263 (printed 258)
- General figure of a line through $A(x_1,y_1)$, $B(x_2,y_2)$ with angle $\theta$.
- **উদাহরণ ১৫** — slopes: (ক) $A(2,3)$, $B(3,6)$ → $3$; (খ) $A'(2,1)$, $B'(-1,4)$ → $-1$.
- লক্ষণীয় (rule): positive slope ⇔ the line makes a সূক্ষ্মকোণ with the positive $x$-axis; negative slope ⇔ স্থূলকোণ.
- **উদাহরণ ১৬** (statement) — $A(2,2)$, $B(5,2)$, $C(2,7)$: draw $AB$, $AC$; find their slopes if possible (angle $0$ / right angle).

### PDF 264 (printed 259)
- উদাহরণ ১৬ solution: $AB\parallel x$-axis, slope $0$; $AC\parallel y$-axis, slope cannot be found ($x_1=x_2$).
- **Rule:** $m=\dfrac{y_2-y_1}{x_2-x_1}=\dfrac{y_1-y_2}{x_1-x_2}$ provided $x_1\neq x_2$.
- লক্ষ করি: if $x_1=x_2$ the line is parallel to the $y$-axis (perpendicular to the $x$-axis); no "run" along a vertical
  line, so no slope.
- মন্তব্য: every point of $AB$ has $y=2$, every point of $AC$ has $x=2$; equations $y=2$ and $x=2$.
- **উদাহরণ ১৭** — slope through $A(-3,2)$, $B(3,-2)$: $\dfrac{4}{-6}=\dfrac{2}{-3}$; negative ⇒ obtuse angle (figure marks $\theta>90^\circ$).

### PDF 265 (printed 260)
- **উদাহরণ ১৮** — $A(1,-1)$, $B(2,2)$, $C(4,t)$ collinear (equal slopes of $AB$ and $BC$) ⇒ $t=8$.
- **উদাহরণ ১৯** — $A(t,3t)$, $B(t^2,2t)$, $C(t-2,t)$, $D(1,1)$ distinct, $AB\parallel CD$ (equal slopes):
  $m_1=\dfrac{1}{1-t}$, $m_2=\dfrac{1-t}{3-t}$ ⇒ $t^2-t-2=0$ ⇒ $t=-1,\ 2$.
- (Implicit rules used: collinear points ⇔ equal slopes; parallel lines ⇔ equal slopes.)
- **অনুশীলনী ১১.৩** begins (Q1-2).

### PDF 266 (printed 261)
- অনুশীলনী ১১.৩ Q3-6.
- Heading «সরলরেখার সমীকরণ»: line $L$ through $A(3,4)$, $B(5,7)$; $m_1=\dfrac{7-4}{5-3}=\dfrac32$ (1); for a point $P(x,y)$ on $L$,
  slope of $AP$ is $m_2=\dfrac{y-4}{x-3}$ (2); $m_1=m_2$ ⇒ $3x-9=2y-8$ ⇒ $y=\dfrac32x-\dfrac12$ (3); slope of $PB$
  $m_3=\dfrac{7-y}{5-x}$ (4).

### PDF 267 (printed 262)
- $m_1=m_3$ gives the same equation (5); (3)/(5) is the কার্তেসীয় সমীকরণ of $L$.
- **Statement:** a first-degree (একঘাত) equation in $x$ and $y$ always represents a straight line.
- Rewriting: $\dfrac{y-4}{x-3}=m$ or $\dfrac{y-7}{x-5}=m$.
- **General:** for $A(x_1,y_1)$, $B(x_2,y_2)$ on the line, $m=\dfrac{y_2-y_1}{x_2-x_1}$ and
  $\dfrac{y-y_1}{x-x_1}=m$ (6), $\dfrac{y-y_2}{x-x_2}=m$ (7).
- **Formula (point-slope):** $y-y_1=m(x-x_1)$ (8), $y-y_2=m(x-x_2)$ (9) — line with slope $m$ through a given point.
- (10): $m=\dfrac{y-y_1}{x-x_1}=\dfrac{y-y_2}{x-x_2}$.

### PDF 268 (printed 263)
- **Formula (two-point), (11):** $\dfrac{y-y_1}{x-x_1}=\dfrac{y_1-y_2}{x_1-x_2}$ or $\dfrac{y-y_2}{x-x_2}=\dfrac{y_2-y_1}{x_2-x_1}$.
- **উদাহরণ ২০** — line through $A(3,4)$, $B(6,7)$ done three ways ((8), (9), (11)): $y=x+1$; any of the three may be used.
- **উদাহরণ ২১** — slope $3$ through $(-2,-3)$: $y=3x+3$ (ends on PDF 269).

### PDF 269 (printed 264)
- **উদাহরণ ২২** — $y=3x+3$ passes through $P(t,4)$ ⇒ $t=\frac13$; meets the $x$-axis at $A(-1,0)$ (put $y=0$) and the
  $y$-axis at $B(0,3)$ (put $x=0$); draw; **definitions:** $x$ ছেদক ($x$-intercept) $=-1$, $y$ ছেদক ($y$-intercept) $=3$.
- **Formula (boxed, slope-intercept):** $y=mx+c$ for a non-vertical line; $m$ = slope, $c$ = $y$-intercept.
- **Rules:** a line parallel to the $y$-axis (perpendicular to the $x$-axis) is $x=a$; a line parallel to the $x$-axis is $y=b$.

### PDF 270 (printed 265)
- Three-panel figure: (ক) $c>0$, $m=\tan\theta>0$, $x=a$ ($a>0$), $y=b$ ($b>0$); (খ) the same with $a<0$, $b<0$, $c<0$;
  (গ) $y=mx$ ($m>0$ and $m<0$) through the origin, $x=0$, $y=0$.
- **Rules:** $c=0$ ⇒ $y=mx$ passes through the origin; $a=0$ ⇒ the line is the $y$-axis, $b=0$ ⇒ the $x$-axis;
  equation of the $x$-axis is $y=0$, of the $y$-axis $x=0$.
- **উদাহরণ ২৩** — slope and intercept of $y-2x+3=0$ ($y=2x-3$: $m=2$, $c=-3$); meets axes at $A\left(\frac32,0\right)$,
  $B(0,-3)$; draw the line.
- **উদাহরণ ২৪** (statement) — line joining $A(-1,3)$, $B(5,15)$ meets the axes at $P$, $Q$; equation of $PQ$ and length $PQ$.

### PDF 271 (printed 266)
- উদাহরণ ২৪ solution: $AB$: $y=2x+5$; $P\left(-\frac52,0\right)$, $Q(0,5)$; $PQ$: $y=2x+5$ (same line); $PQ=\dfrac{5\sqrt5}{2}$.
- **উদাহরণ ২৫** (creative-type, ক-খ-গ) — $A(3,4)$, $B(-4,2)$, $C(6,-1)$, $D(k,3)$ taken anticlockwise:
  (ক) show $AB$ makes an acute angle with the $x$-axis (slope $\frac27>0$); (খ) $P(x,y)$ equidistant from $A$, $B$ ⇒
  $14x+4y=5$; (গ) area $ABCD=3\times$ area $\triangle ABC$ ⇒ find $k$.

### PDF 272 (printed 267)
- উদাহরণ ২৫ (খ), (গ) solutions: $ABCD=\frac12(23+5k)$, $\triangle ABC=\frac{41}{2}$, $k=20$.
- **অনুশীলনী ১১.৪** begins (Q1-2).

### PDF 273-275 — exercises only (see below).

## (b) EXERCISES

### অনুশীলনী ১১.১ — PDF 249-250 — 9 questions, no printed answers

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| ১ | 249 | short | distance between two given points: ক) $(2,3)$, $(4,6)$ খ) $(-3,7)$, $(-7,3)$ গ) $(a,b)$, $(b,a)$ ঘ) $(0,0)$, $(\sin\theta,\cos\theta)$ ঙ) $\left(-\frac32,-1\right)$, $\left(\frac12,2\right)$ | 5 (ক-ঙ) |
| ২ | 249 | proof + drawing | triangle $A(2,-4)$, $B(-4,4)$, $C(3,3)$: draw, show isosceles | 0 |
| ৩ | 249 | proof + drawing | triangle $A(2,5)$, $B(-1,1)$, $C(2,1)$: draw, show right-angled | 0 |
| ৪ | 249 | short | do $A(1,2)$, $B(-3,5)$, $C(5,-1)$ form a triangle? | 0 |
| ৫ | 250 | proof + numeric | $A(2,2)$, $B(-2,-2)$, $C(-2\sqrt3,2\sqrt3)$ equilateral; perimeter to 3 dp | 0 |
| ৬ | 250 | proof | $A(-5,0)$, $B(5,0)$, $C(5,5)$, $D(-5,5)$ vertices of a rectangle | 0 |
| ৭ | 250 | short | $A(-2,-1)$, $B(5,4)$, $C(6,7)$, $D(-1,2)$: parallelogram or rectangle? | 0 |
| ৮ | 250 | short | of $A(10,5)$, $B(7,6)$, $C(-3,5)$ which is nearest / farthest from $P(3,-2)$ | 0 |
| ৯ | 250 | proof | $P(x,y)$ equidistant from the $y$-axis and $Q(3,2)$ ⇒ $y^2-4y-6x+13=0$ | 0 |

### অনুশীলনী ১১.২ — PDF 261-262 — 9 questions, no printed answers

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| ১ | 261 | short | $\triangle ABC$, $A(-2,0)$, $B(5,0)$, $C(1,4)$: ক) sides and perimeter খ) area | 2 (ক-খ) |
| ২ | 261 | short | area of $\triangle ABC$: ক) $A(2,3)$, $B(5,6)$, $C(-1,4)$ খ) $A(5,2)$, $B(1,6)$, $C(-2,-3)$ | 2 (ক-খ) |
| ৩ | 261 | proof + numeric | $A(1,1)$, $B(4,4)$, $C(4,8)$, $D(1,5)$ parallelogram; diagonals $AC$, $BD$; area via triangles to 3 dp | 0 (three tasks) |
| ৪ | 261 | proof + numeric | $A(0,-1)$, $B(-2,3)$, $C(6,7)$, $D(8,3)$ rectangle; both diagonals; area | 0 (three tasks) |
| ৫ | 261 | short | $A(-2,1)$, $B(10,6)$, $C(a,-6)$, $AB=BC$: values of $a$; area of each triangle | 0 (two tasks) |
| ৬ | 261 | short | $A(a,a+1)$, $B(-6,-3)$, $C(5,-1)$, $AB=2\,AC$: values of $a$; describe the triangle | 0 (two tasks) |
| ৭ | 261 | short | quadrilateral areas by method 2: ক) $(0,0)$, $(-2,4)$, $(6,4)$, $(4,1)$ খ) $(1,4)$, $(-4,3)$, $(1,-2)$, $(4,0)$ গ) $(0,1)$, $(-3,-3)$, $(4,3)$, $(5,1)$ | 3 (ক-গ) |
| ৮ | 261 | proof | pentagon $A(2,-3)$, $B(3,-1)$, $C(2,0)$, $D(-1,1)$, $E(-2,-1)$ has area $11$ | 0 |
| ৯ | 262 | short | $A(3,4)$, $B(-4,2)$, $C(6,-1)$, $D(p,3)$ anticlockwise, area $ABCD=2\times\triangle ABC$: find $p$ | 0 |

### অনুশীলনী ১১.৩ — PDF 265-266 — 6 questions, no printed answers

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| ১ | 265 | short | slope of the line through $A$, $B$: ক) $A(5,-2)$, $B(2,1)$ খ) $A(3,5)$, $B(-1,-1)$ গ) $A(t,t)$, $B(t^2,t)$ ঘ) $A(t,t+1)$, $B(3t,5t+1)$ | 4 (ক-ঘ) |
| ২ | 265 | proof | $A(0,-3)$, $B(4,-2)$, $C(16,1)$ collinear | 0 |
| ৩ | 266 | short | $A(1,-1)$, $B(t,2)$, $C(t^2,t+3)$ collinear: possible $t$ | 0 |
| ৪ | 266 | short | slope of line through $A(3,3p)$, $B(4,p^2+1)$ is $-1$: find $p$ | 0 |
| ৫ | 266 | proof | $A(a,0)$, $B(0,b)$, $C(1,1)$ collinear if $\frac1a+\frac1b=1$ | 0 |
| ৬ | 266 | proof | $A(a,b)$, $B(b,a)$, $C\left(\frac1a,\frac1b\right)$ collinear ⇒ $a+b=0$ | 0 |

### অনুশীলনী ১১.৪ — PDF 272-274 — 20 questions, no printed answers

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| ১ | 272 | MCQ | meaning of $s$ in $\sqrt{s(s-a)(s-b)(s-c)}$; options ক) ত্রিভুজের ক্ষেত্রফল খ) বৃত্তের ক্ষেত্রফল গ) ত্রিভুজের অর্ধ পরিসীমা ঘ) বৃত্তের অর্ধ পরিধি | 0 |
| ২ | 272 | MCQ (figure) | slope of segment $A(1,1)$, $B(3,-3)$; options ক) $2$ খ) $-2$ গ) $0$ ঘ) $6$ | 0 |
| ৩ | 273 | MCQ (figure) | area of right triangle, $AB=3$, $AC=5$, right angle at $B$; options ক) $12$ খ) $15$ গ) $6$ ঘ) $60$ বর্গ একক | 0 |
| ৪ | 273 | MCQ | $y=\frac x2+2$ and $5x-10y+20=0$; options ক) দুটি ভিন্ন রেখা নির্দেশ করে খ) একই রেখা নির্দেশ করে গ) রেখাদ্বয় সমান্তরাল ঘ) রেখাদ্বয় পরস্পরচ্ছেদী | 0 |
| ৫ | 273 | MCQ | intersection of $y=x-3$, $y=-x+3$; options ক) $(0,0)$ খ) $(0,3)$ গ) $(3,0)$ ঘ) $(-3,3)$ | 0 |
| ৬ | 273 | MCQ | intersection of $x=1$, $y=1$; options ক) $(0,1)$ খ) $(1,0)$ গ) $(0,0)$ ঘ) $(1,1)$ | 0 |
| ৭ | 273 | MCQ | area enclosed by $x=1$, $y=1$ and the axes; options ক) $\frac12$ খ) $1$ গ) $2$ ঘ) $4$ বর্গ একক | 0 |
| ৮ | 273 | short | equation of line through: ক) $A(1,5)$, $B(2,4)$ খ) $A(3,0)$, $B(0,-3)$ গ) $A(a,0)$, $B(2a,3a)$ | 3 (ক-গ) |
| ৯ | 273 | short + graph | line with: ক) slope $3$, $y$-intercept $5$ খ) $3$, $-5$ গ) $-3$, $5$ ঘ) $-3$, $-5$; then draw all four on one plane (which quadrants, by signs) | 4 (ক-ঘ) + drawing |
| ১০ | 273 | short + graph | axis intercepts, then draw: ক) $y=3x-3$ খ) $2y=5x+6$ গ) $3x-2y-4=0$ | 3 (ক-গ) |
| ১১ | 273 | short | line through $(k,0)$ with slope $k$ in terms of $k$; passes through $(5,6)$ ⇒ $k$ | 0 (two tasks) |
| ১২ | 274 | short | line through $(k^2,2k)$ with slope $\frac1k$; passes through $(-2,1)$ ⇒ possible $k$ | 0 (two tasks) |
| ১৩ | 274 | short | line through $A(-2,3)$ with slope $\frac12$ also through $(3,k)$: find $k$ | 0 |
| ১৪ | 274 | short (ক-খ) | slope-$3$ line through $A(-1,6)$ meets $x$-axis at $B$; another line through $A$ meets $x$-axis at $C(2,0)$: ক) equations of $AB$, $AC$ খ) area of $\triangle ABC$ | 2 (ক-খ) |
| ১৫ | 274 | proof + graph | $y-2x+4=0$ and $3y=6x+10$ do not intersect; draw and explain why no solution | 0 |
| ১৬ | 274 | short + graph | $y=x+5$, $y=-x+5$, $y=2$ are the sides of a triangle: draw, area | 0 |
| ১৭ | 274 | short + graph | intersection of $y=3x+4$, $3x+y=10$; draw; area of triangle formed with the $x$-axis | 0 |
| ১৮ | 274 | proof | $2y-x=2$, $y+x=7$, $y=2x-5$ concurrent (সমবিন্দু) | 0 |
| ১৯ | 274 | short + graph | $y=x+3$, $y=x-3$, $y=-x+3$, $y=-x-3$ form a quadrilateral: draw; area by three different methods | 0 |
| ২০ | 274 | creative (ক-খ-গ) | quadrilateral $P(5,2)$, $Q(-3,2)$, $R(4,-1)$, $S(-2,-1)$: ক) equation of $PS$ খ) diagonal of the square with the same area as $PQRS$ গ) area of the part of $PQRS$ in the 2nd quadrant | 3 (ক-গ) |

### নমুনা প্রশ্ন — PDF 274-275 — 7 questions (numbering restarts at ১), no printed answers

Printed sub-headings: «বহুনির্বাচনি প্রশ্ন» (Q1-4), «সৃজনশীল প্রশ্ন» (Q5-6), «সংক্ষিপ্ত-উত্তর প্রশ্ন» (Q7).
Shared stem printed before Q3 (PDF 275): "$P(6,-3)$ এবং $Q(-1,4)$ বিন্দুগামী রেখাটি $y$ অক্ষকে $R$ বিন্দুতে ছেদ করে। উপরের
তথ্যের আলোকে ৩ ও ৪ নং প্রশ্নের উত্তর দাও:"

| Q | PDF | type | description | sub-parts |
|---|---|---|---|---|
| ১ | 274 | MCQ | product of the slopes of $x-2y-10=0$ and $2x+y-3=0$; options ক) $-2$ খ) $2$ গ) $1$ ঘ) $-1$ | 0 |
| ২ | 275 | MCQ (i-ii-iii) | $A(-1,3)$, $B(2,5)$: (i) length $\sqrt{13}$ একক (ii) slope $\frac23$ (iii) equation $2x-3y=11$; options ক) i, ii খ) i, iii গ) ii, iii ঘ) i, ii ও iii | 0 |
| ৩ | 275 | MCQ (shared stem) | angle the line makes with the positive $x$-axis; options (ক) $30^\circ$ (খ) $45^\circ$ (গ) $90^\circ$ (ঘ) $135^\circ$ | 0 |
| ৪ | 275 | MCQ (shared stem) | coordinates of $R$; options (ক) $(0,3)$ (খ) $(0,-3)$ (গ) $(-3,0)$ (ঘ) $(3,0)$ | 0 |
| ৫ | 275 | creative (ক-খ-গ) | quadrilateral $A(-4,13)$, $B(8,8)$, $C(13,-4)$, $D(1,1)$: ক) angle $BD$ makes with the $x$-axis খ) nature of $ABCD$ গ) area of the triangle cut off by the $x$-axis | 3 (ক-গ) |
| ৬ | 275 | creative (ক-খ-গ) | $A(3,4)$, $B(-4,2)$, $C(6,-1)$, $D(t,3)$ anticlockwise: (ক) $(a,0)$, $(0,b)$, $(1,1)$ collinear ⇒ $a+b=ab$ (খ) area $ABCD=3\times\triangle ABC$ ⇒ $t$ (গ) area of the part of $\triangle ABC$ in the 4th quadrant | 3 (ক-গ) |
| ৭ | 275 | short answer | (ক) $(-5,5)$ and $(5,k)$ equidistant from the origin ⇒ $k$ (খ) area of quadrilateral $A(-a,0)$, $B(0,-a)$, $C(a,0)$, $D(0,a)$ (গ) distinct points $A(t,1)$, $B(2,4)$, $C(1,t)$ collinear ⇒ $t$ (ঘ) line through $(2,-1)$ with slope $2$ | 4 (ক-ঘ) |

## (c) Things to watch (misprints, traps, figure dependencies)

1. **No answer key** — see answers.md. Section D of answers.md holds mapper's sanity values (not from the book).
2. **অনুশীলনী ১১.২ Q7 (গ)**: in the printed order $(0,1)$, $(-3,-3)$, $(4,3)$, $(5,1)$ the sides cross (a bow-tie) and the
   array gives $0$. The simple quadrilateral has cyclic (anticlockwise) order $(0,1)$, $(-3,-3)$, $(5,1)$, $(4,3)$, area
   $15$. Plot the points first, reorder, and say so in the solution.
3. **অনুশীলনী ১১.২ Q7 (ক)**: the printed order $(0,0)$, $(-2,4)$, $(6,4)$, $(4,1)$ is clockwise (array gives $-21$); take
   the vertices anticlockwise as $(0,0)$, $(4,1)$, $(6,4)$, $(-2,4)$ → $21$. Q7 (খ) is উদাহরণ ১৪ again ($24$).
4. **অনুশীলনী ১১.২ Q4 and Q5**: the lettered order is clockwise too (signed values $-40$; $-\frac{119}{2}$, $-\frac{169}{2}$) —
   reorder anticlockwise or use Heron / base × height. Q4 repeats the points of উদাহরণ ৪.
5. **অনুশীলনী ১১.২ Q3**: asks the area "ত্রিভুজের মাধ্যমে তিন দশমিক স্থান পর্যন্ত" — Heron with $3\sqrt2$, $4$, $\sqrt{58}$ in decimals;
   the exact area is $12$, so the answer is $12.000$.
6. **অনুশীলনী ১১.২ Q6**: two values $a=2$ and $a=\frac{16}{3}$; describe the triangle for each (for $a=2$ it is right-angled
   at $A$ with sides $10$, $5$, $5\sqrt5$).
7. **অনুশীলনী ১১.২ Q1 = উদাহরণ ৮**, **Q2 (ক) = উদাহরণ ১২**, **অনুশীলনী ১১.১ Q2 = উদাহরণ ৭ data**, **Q3 = উদাহরণ ৬ data**;
   **অনুশীলনী ১১.২ Q9** and **নমুনা প্রশ্ন Q6 (খ)** reuse উদাহরণ ২৫ (গ) (Q6 (খ) is identical with $t$ for $k$ → $20$).
   নমুনা প্রশ্ন Q6 (ক) is অনুশীলনী ১১.৩ Q5 in another form.
8. **অনুশীলনী ১১.৩ Q3**: $t=1$ gives three points on the vertical line $x=1$ (slope undefined but still collinear);
   $t=\frac12$ is the other value. Do not lose $t=1$ by cancelling $(t-1)$; handle it separately.
9. **অনুশীলনী ১১.৩ Q1 (গ), (ঘ)**: state the restrictions ($t\neq0,1$; $t\neq0$) that make $A\neq B$.
   **Q6** needs $a\neq b$ and $ab\neq1$ (otherwise two of the points coincide).
10. **অনুশীলনী ১১.৪ Q2 and Q3 depend on small figures** (PDF 272: segment with end labels $A(1,1)$, $B(3,-3)$;
    PDF 273: right triangle $ABC$, $A$ top, $B$ bottom-left with the right-angle mark, $C$ bottom-right, $AB=3$, $AC=5$).
    Both must be redrawn in the `q` box.
11. **অনুশীলনী ১১.৪ Q18** is printed "…একই বিন্দু দ্বারা অতিক্রম করো" (typo for করে).
12. **অনুশীলনী ১১.৪ Q20**: in the printed order $P(5,2)$, $Q(-3,2)$, $R(4,-1)$, $S(-2,-1)$ the sides $QR$ and $SP$ cross.
    The quadrilateral is the trapezium with cyclic order $P$, $Q$, $S$, $R$ ($PQ\parallel SR$, lengths $8$ and $6$, height $3$),
    area $21$; hence square side $\sqrt{21}$, diagonal $\sqrt{42}$. $PS$ is then a diagonal of the trapezium:
    $3x-7y-1=0$. 2nd-quadrant part: trapezium $(-3,2)$, $(0,2)$, $(0,0)$, $\left(-\frac73,0\right)$, area $\frac{16}{3}$.
    Explain the reordering in the solution.
13. **অনুশীলনী ১১.৪ Q19** wants the area by three different methods (e.g. side² of the square of side $3\sqrt2$;
    two Heron triangles / half product of diagonals $6\times6$; the vertex-coordinate array) → $18$.
14. **নমুনা প্রশ্ন Q2**: statement (iii) as printed ($2x-3y=11$) is false — the line is $2x-3y+11=0$. So only (i) and
    (ii) hold → option (ক).
15. **নমুনা প্রশ্ন Q7 (গ)** says "তিনটি ভিন্ন বিন্দু": $t^2-6t+5=0$ gives $t=1,5$, and $t=1$ makes $A=C$, so $t=5$.
    **Q7 (ক)**: $k=\pm5$.
16. **নমুনা প্রশ্ন Q5**: lettered order $A,B,C,D$ is clockwise; rhombus with side $13$. (গ): only $C(13,-4)$ lies below the
    $x$-axis, so the triangle is cut from the corner $C$ by sides $BC$ and $CD$.
17. Theory slips in the book (do not copy): অনুসিদ্ধান্ত ১ (PDF 247) writes "$PQ=\ldots$" for the distance $OP$;
    উদাহরণ ১৭ (PDF 264) leaves the slope as $\dfrac{2}{-3}$; উদাহরণ ১০ (PDF 255) rounds to $14.998\approx15$ although the
    exact area is $15$; উদাহরণ ১৩ writes "$2r=0$ বা, $8$" then $r=0,4$.
18. Textbook wording for the determinant-like array: it is NOT called a determinant in the book; it is a memory
    device (↘ products positive, ↗ products negative). KaTeX: `\begin{vmatrix} … \end{vmatrix}`.
19. Terminology to keep: ভুজ, কোটি, মূলবিন্দু, চতুর্ভাগ, ক্রমজোড়, ঢাল, ওঠা/হাঁটা (rise/run), $x$ ছেদক, $y$ ছেদক, সমরেখ, সমবিন্দু,
    ঘড়ির কাঁটার বিপরীত দিকে, অর্ধপরিসীমা, বিষমবাহু / সমদ্বিবাহু / সমবাহু / সমকোণী.

## (d) Naming used in the plan

- Exercises as printed: `অনুশীলনী ১১.১`, `অনুশীলনী ১১.২`, `অনুশীলনী ১১.৩`, `অনুশীলনী ১১.৪`.
- The last block is printed as **নমুনা প্রশ্ন** (own heading on PDF 274, numbering restarts at ১, so it cannot be merged
  into অনুশীলনী ১১.৪). Plan name: `নমুনা প্রশ্ন` — `render.mjs` treats a `##` title starting with «অনুশীলনী» **or**
  «নমুনা প্রশ্ন» as an exercise, so `## নমুনা প্রশ্ন` is styled and indexed correctly. Keep the three printed sub-headings
  as `###` (বহুনির্বাচনি প্রশ্ন / সৃজনশীল প্রশ্ন / সংক্ষিপ্ত-উত্তর প্রশ্ন) and the shared stem before Q3-4.

## (e) Planned parts (reading order)

1. theory `১১.১ আয়তাকার কার্তেসীয় স্থানাঙ্ক ও দুই বিন্দুর মধ্যবর্তী দূরত্ব` — PDF 244-249 (to the end of উদাহরণ ৫).
2. exercise `অনুশীলনী ১১.১` Q1-9 — PDF 249-250.
3. theory `১১.২ ত্রিভুজক্ষেত্রের ক্ষেত্রফল: বাহুর দৈর্ঘ্য ও পরিসীমার সাহায্যে (পদ্ধতি ১)` — PDF 250-257 (from the heading on 250 to
   the মন্তব্য after উদাহরণ ১১ on 257).
4. theory `১১.৩ শীর্ষবিন্দুর স্থানাঙ্কের সাহায্যে ক্ষেত্রফল (পদ্ধতি ২): ত্রিভুজ, চতুর্ভুজ ও বহুভুজ` — PDF 257-261 (from «পদ্ধতি ২»
   on 257 to the end of উদাহরণ ১৪ on 261).
5. exercise `অনুশীলনী ১১.২` Q1-5 — PDF 261.
6. exercise `অনুশীলনী ১১.২` Q6-9 — PDF 261-262.
7. theory `১১.৪ সরলরেখার ঢাল` — PDF 262-265 (to the end of উদাহরণ ১৯).
8. exercise `অনুশীলনী ১১.৩` Q1-6 — PDF 265-266.
9. theory `১১.৫ সরলরেখার সমীকরণ` — PDF 266-272 (to the end of উদাহরণ ২৫).
10. exercise `অনুশীলনী ১১.৪` Q1-10 — PDF 272-273.
11. exercise `অনুশীলনী ১১.৪` Q11-15 — PDF 273-274.
12. exercise `অনুশীলনী ১১.৪` Q16-20 — PDF 274.
13. exercise `নমুনা প্রশ্ন` Q1-7 — PDF 274-275.
