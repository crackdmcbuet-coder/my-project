# অধ্যায় ১৩ «ঘন জ্যামিতি (Solid Geometry)» — outline

Source: উচ্চতর গণিত (নবম-দশম, ২০২৬), PDF pages 292-310 (printed 287-305; printed = PDF − 5). All 19 pages read.
Theory runs PDF 292-307, **অনুশীলনী ১৩** is on PDF 308-309 (21 questions), followed by a **নমুনা প্রশ্ন** block on
PDF 309-310 (7 questions, numbering restarts at ১). There is no উপপাদ্য, no অনুসিদ্ধান্ত and no সম্পাদ্য in this
chapter. 10 worked examples (উদাহরণ ১-১০), 6 কাজ boxes. No answers are printed anywhere (see answers.md).

The textbook evaluates $\pi$ as $3.1416$ and rounds to 2-4 decimals with "(প্রায়)"; it never uses $\frac{22}{7}$.
Units are written সে.মি., মি., বর্গ সে.মি., ঘন সে.মি., বর্গ একক, ঘন একক.

## (a) THEORY

### Chapter opening — PDF 292
- Intro paragraph: regular (সুষম) and irregular (বিষম) solids; chapter treats volume and surface area of regular
  solids and of compound solids made of two regular solids.
- Learning goals (5 bullets): draw symbolic pictures of solids; volume + surface area of prism, pyramid-shaped
  objects, sphere and right circular cone; solve problems with solid geometry; measure volume/surface of compound
  solids; apply solid geometry in practice.

### মৌলিক ধারণা — PDF 292 (figure at top of PDF 293)
Point, line and plane are the primitive notions. Five numbered statements:
1. মাত্রা (dimension): length, breadth, height of an object.
2. বিন্দু — no length/breadth/height, a "position"; শূন্য মাত্রিক.
3. রেখা — only length; একমাত্রিক (e.g. $AB$ in the figure).
4. তল — length and breadth; দ্বিমাত্রিক (e.g. $ABGF$).
5. ঘনবস্তু — length, breadth, height; ত্রিমাত্রিক (e.g. $ABCDEFG$).

Figure (PDF 293, top): a cube with labelled vertices — top face: $G$ (back-left), $F$ (back-right), $B$ (front-left),
$A$ (front-right); bottom: $C$ (front-left), $D$ (front-right), $E$ (back-right); the hidden back-left bottom vertex
is NOT labelled. Hidden edges dashed. Definitions 1, 4-8 all refer to this figure.

### কতিপয় প্রাথমিক সংজ্ঞা — PDF 293-296 (16 numbered definitions)
| # | Term (English as printed) | PDF | Content / figure reference |
|---|---|---|---|
| 1 | সমতল (Plane surface) | 293 | line joining any two points of the surface lies wholly in it; still pond water; a floor is only roughly plane; $ABCD$, $ADEF$, $ABGF$ are planes. **দ্রষ্টব্য:** lines and planes are taken as infinite/unbounded; hence if part of a line lies in a plane no other part can lie outside it |
| 2 | বক্রতল (Curved surface) | 293 | joining line not wholly in the surface; surface of a sphere |
| 3 | ঘন জ্যামিতি (Solid geometry) | 293 | branch studying solids, surfaces, lines, points; also called জাগতিক জ্যামিতি (geometry of space) or ত্রিমাত্রিক জ্যামিতি (geometry of three dimensions) |
| 4 | একতলীয় রেখা (Coplanar straight lines) | 293 | lines in one plane / through which one plane can be drawn; $AB$ and $CD$ coplanar, $EF$ not coplanar with them |
| 5 | নৈকতলীয় রেখা (Skew or non coplanar lines) | 293-294 | not in one plane; $AB$ and $EF$; two pencils tied as a plus/cross sign |
| 6 | সমান্তরাল সরলরেখা (Parallel lines) | 294 | two coplanar lines with no common point; $AB \parallel CD$ |
| 7 | সমান্তরাল তল (Parallel planes) | 294 | two planes with no common line; $ABCD$ and the opposite face $EFG$ |
| 8 | সমতলের সমান্তরাল রেখা (Parallel to a plane) | 294 | a line and a plane that never meet; $CD$ is parallel to plane $ABGF$ |
| 9 | তলের লম্ব রেখা (Normal or perpendicular to a plane) | 294 | line perpendicular to every line of the plane through its foot; figure (left): plane $QR$, lines $AB$, $CD$, $EF$ through $O$, $OP \perp$ plane |
| 10 | তির্যক (Oblique) রেখা | 294 | neither parallel nor perpendicular to the plane; figure (right): line $MN$ oblique to plane $ST$ |
| 11 | উল্লম্ব (Vertical) রেখা বা তল | 294 (fig. 295) | parallel to a hanging plumb-line (ওলন); figure (PDF 295, left): $ABCD$ vertical plane, $PR$ vertical line |
| 12 | অনুভূমিক (Horizontal) তল ও রেখা | 295 | plane perpendicular to a vertical line = শয়ান/অনুভূমিক তল; any line in it is horizontal; $ABEF$ horizontal plane, $PQ$ horizontal line |
| 13 | সমতল (Planar) ও নৈকতলীয় (Skew) চতুর্ভুজ | 295 | all sides in one plane / not; in a skew quadrilateral two adjacent sides lie in one plane and the other two in another, so opposite sides are skew; figure (right): $ABEF$ planar, $BCFE$ skew |
| 14 | নৈকতলীয় রেখার (Skew lines) অন্তর্গত কোণ | 295 | angle between one line and a parallel to the other drawn through a point on it; or between parallels to both through any point. Figure: skew $AB$, $CD$; $OP \parallel AB$, $OQ \parallel CD$, so $\angle POQ$; also $\angle BRQ$ with $R$ on $AB$, $RQ \parallel CD$ |
| 15 | দ্বিতল কোণ (Dihedral angle) | 295-296 | two planes meeting in a line; from a point of that line draw in each plane a perpendicular to the line; the angle between them. Figure (PDF 296): planes $AB$ and $CD$ meet in $AC$; $OM$ (in $AB$), $ON$ (in $CD$) $\perp AC$ at $O$; $\angle MON$. Dihedral angle $=90^\circ$ ⇒ the planes are perpendicular |
| 16 | অভিক্ষেপ (Projection) | 296 | foot of the perpendicular from a point to a line/plane = পাতন/অভিক্ষেপ; projection of a line or curve = set of the feet; লম্ব অভিক্ষেপ (orthogonal projection). Figure: plane $XY$, curve $AB \to ab$, line $CD \to cd$ |

### দুটি সরলরেখার মধ্যে সম্পর্ক — PDF 296
- ক) coplanar ⇒ parallel or meeting in one point. খ) skew ⇒ neither parallel nor meeting.

### স্বতঃসিদ্ধ — PDF 296-297
- ক) the line through two points of a plane lies wholly in the plane even when produced; so a line and a plane with
  two common points have infinitely many common points along that line.
- খ) infinitely many planes can be drawn through two given points or through one line.

### সরলরেখা ও সমতলের মধ্যে সম্পর্ক — PDF 297
- ক) line parallel to plane ⇒ no common point. খ) line cuts plane ⇒ exactly one common point.
- গ) two common points ⇒ the whole line lies in the plane.

### দুটি সমতলের মধ্যে সম্পর্ক — PDF 297
- ক) parallel planes ⇒ no common point. খ) intersecting planes ⇒ they meet in a straight line, infinitely many common points.

### ঘনবস্তু — PDF 297
- Examples (book, brick, box, ball; stone, wood, coal, clay lump = irregular solids).
- Definition: ঘনবস্তু (solid) = body occupying a part of space bounded by plane or curved surfaces. At least 3
  lines enclose a plane region; at least 4 planes enclose a region of space. পৃষ্ঠতল (surface), ধার (edge).
  A box/brick has 6 faces and 12 edges; a cricket ball is bounded by one curved surface.
- **কাজ (PDF 297):** ক) name one regular and one irregular solid each; খ) write some uses of them.

### সুষম ঘনবস্তুর আয়তন ও তলের ক্ষেত্রফল — PDF 298-307 (seven numbered items)

**১. আয়তিক ঘন বা আয়তাকার ঘনবস্তু (Rectangular Parallelopiped) — PDF 298**
- Figure: box $ABCD$ (bottom), $A'B'C'D'$ (top), one space diagonal $BD'$ and the face diagonal $BD$ dashed.
- সামান্তরিক ঘনবস্তু: bounded by three pairs of parallel planes; each of the six faces a parallelogram, opposite
  faces congruent; 12 edges. আয়তাকার ঘনবস্তু: faces are rectangles. ঘনক: faces are squares.
- Faces $ABCD$, $A'B'C'D'$, $BCC'B'$, $ADD'A'$, $ABB'A'$, $DCC'D'$; edges $AB$, $A'B'$, $CD$, $C'D'$, $BC$, $B'C'$,
  $AD$, $A'D'$, $AA'$, $BB'$, $CC'$, $DD'$. Only diagonal $BD'$ drawn; the others are similar.
- With $AB=a$, $AD=b$, $AA'=c$:
  - ক) সমগ্র তলের ক্ষেত্রফল $=2(ab+bc+ca)$ বর্গ একক (sum of six faces, derivation shown).
  - খ) আয়তন $=abc$ ঘন একক.
  - গ) কর্ণ $BD'=\sqrt{BD^2+DD'^2}=\sqrt{AB^2+AD^2+DD'^2}=\sqrt{a^2+b^2+c^2}$ একক.

**২. ঘনক (Cube) আকৃতির ঘনবস্তু — PDF 298-299**
- $a=b=c$: ক) সমগ্র তল $=6a^2$; খ) আয়তন $=a^3$; গ) কর্ণ $=\sqrt3\,a$.
- **উদাহরণ ১ (PDF 299):** cuboid with sides $4:3:2$, total surface $468$ m² → diagonal and volume.
- **কাজ (PDF 299):** measure a small cardboard box (carton / medicine pack); find volume, area of six faces, diagonal.

**৩. প্রিজম (Prism) — PDF 299-300**
- Definition: two ends congruent parallel polygons, other faces parallelograms. ভূমি, পার্শ্বতল. খাড়া বা সমপ্রিজম
  (all lateral faces rectangles) vs তীর্যক প্রিজম. Named after the base: ত্রিভুজাকার, চতুর্ভুজাকার, পঞ্চভুজাকার প্রিজম.
- Figure: a triangular prism and a pentagonal prism lying on their sides, base shaded, "উচ্চতা" marked on a lateral edge.
- সুষম প্রিজম (regular prism: base a regular polygon) / বিষম প্রিজম (irregular). Cuboid and cube are prisms.
  Glass triangular prism disperses light.
- ক) সমগ্রতলের ক্ষেত্রফল $=2(\text{ভূমির ক্ষেত্রফল})+\text{ভূমির পরিসীমা}\times\text{উচ্চতা}$.
- খ) আয়তন $=\text{ভূমির ক্ষেত্রফল}\times\text{উচ্চতা}$.
- **উদাহরণ ২ (PDF 300):** triangular prism, base $3,4,5$ cm, height $8$ cm → surface, volume.

**৪. পিরামিড (Pyramid) — PDF 300-301** (the item number is printed as "8." — a font glitch for ৪)
- Definition: solid on a polygon with one apex (শীর্ষবিন্দু), every lateral face a triangle. Figure: three pyramids
  (square base with "শীর্ষ" and shaded "ভূমি", pentagonal, hexagonal).
- সুষম পিরামিড: regular polygon base and congruent lateral triangles. ধার (apex to base vertex), উচ্চতা
  (perpendicular from apex to base). "পিরামিড" usually means square base with four congruent triangles.
- সুষম চতুস্তলক (regular tetrahedron): bounded by four equilateral triangles; $3+3=6$ edges, $4$ vertices; the
  perpendicular from the apex meets the base at its centroid (ভরকেন্দ্র).
- ক) সমগ্রতলের ক্ষেত্রফল $=$ ভূমির ক্ষেত্রফল $+$ পার্শ্বতলগুলোর ক্ষেত্রফল; when the lateral faces are congruent,
  $=$ ভূমির ক্ষেত্রফল $+\frac12(\text{ভূমির পরিধি}\times\text{হেলানো উচ্চতা})$.
  With height $h$, in-radius of base $r$, slant height $l$: $l=\sqrt{h^2+r^2}$.
- খ) আয়তন $=\frac13\times$ ভূমির ক্ষেত্রফল $\times$ উচ্চতা.
- **উদাহরণ ৩ (PDF 301):** pyramid on $10$ cm square, height $12$ cm → surface, volume.
- **কাজ (PDF 301):** ক) draw one regular and one irregular (১) prism, (২) pyramid; খ) where possible find total
  surface area and volume of the drawn solid.

**৫. সমবৃত্তভূমিক কোণক (Right circular cone) — PDF 301-302**
- Definition: right triangle revolved once about one side containing the right angle (অক্ষ, axis).
- Figure (PDF 302): cone $ABC$, apex $A$, base centre $O$, $OA=h$ (dashed), $OC=r$, $AC=l$, $\angle OAC=\theta$ =
  অর্ধশীর্ষকোণ (semi vertical angle), right-angle mark at $O$.
- ক) বক্রতলের ক্ষেত্রফল $=\frac12\times$ ভূমির পরিধি $\times$ হেলানো উচ্চতা $=\frac12\cdot2\pi r\cdot l=\pi rl$.
- খ) সমগ্রতলের ক্ষেত্রফল $=\pi rl+\pi r^2=\pi r(r+l)$.
- গ) আয়তন $=\frac13\times$ ভূমির ক্ষেত্রফল $\times$ উচ্চতা $=\frac13\pi r^2h$ (derivation deferred to higher classes).
- (Implicit, used in the examples: $l=\sqrt{h^2+r^2}$.)
- **উদাহরণ ৪ (PDF 302):** cone height $12$, base diameter $10$ → slant, curved, total, volume.
- **কাজ (PDF 302):** take a cone-shaped party cap; find its curved surface area and volume.

**৬. গোলক (Sphere) — PDF 303-305**
- Definition: semicircular region revolved once about its diameter; centre of the semicircle = centre of the sphere.
- Figure (three drawings): a circle; a circle with diameter $AC$, centre $O$ and semicircular arcs suggesting the
  rotation; sphere $CQAR$ with centre $O$, plane section circle $QBR$ with centre $P$ on $OA$, $OP=h$, $OB=r$.
- Section by a plane at distance $h$ from the centre, perpendicular to $OA$: $OB^2=OP^2+PB^2 \Rightarrow PB^2=r^2-h^2$.
- ক) পৃষ্ঠতলের ক্ষেত্রফল $=4\pi r^2$. খ) আয়তন $=\frac43\pi r^3$. গ) radius of the section at height $h$ $=\sqrt{r^2-h^2}$.
- **কাজ (PDF 303):** take a toy ball/football; find its radius and volume.
- **উদাহরণ ৫ (PDF 303-304):** iron sphere of diameter $4$ beaten into a disc $\frac23$ cm thick → disc radius.
- **উদাহরণ ৬ (PDF 304):** cone, hemisphere, cylinder on equal bases with equal heights → volumes $1:2:3$.
- **উদাহরণ ৭ (PDF 304):** slab $10\times8\times5\frac12$ melted into balls of radius $\frac12$ → how many.
- **উদাহরণ ৮ (PDF 304-305):** cone with semi-vertical angle $\alpha$: show $S=\dfrac{\pi h^2\tan\alpha}{\cos\alpha}=\dfrac{\pi r^2}{\sin\alpha}$,
  $V=\dfrac13\pi h^3\tan^2\alpha=\dfrac{\pi r^3}{3\tan\alpha}$ (figure on PDF 305 = the cone figure with $\alpha$ at the apex).
- NOTE: the cylinder (সমবৃত্তভূমিক সিলিন্ডার: $V=\pi r^2h$, curved surface $2\pi rh$) is NOT defined in this chapter but
  is used in উদাহরণ ৬, ৯, অনুশীলনী ১৩ প্রশ্ন ৯ and নমুনা প্রশ্ন ৩, ৪, ৬ — it is prior knowledge from the general
  mathematics book; the companion should recall the two formulas in one line.

**৭. যৌগিক ঘনবস্তু (Compound solid) — PDF 305-307**
- Definition: solid formed from two solids. Examples: ক) cuboid with a right prism set on its top face;
  খ) prism with a tetrahedron (চতুস্তলক) on a congruent base; গ) hemisphere with a cone of equal base radius on it;
  ঘ) ক্যাপসুল = two hemispheres + a right circular cylinder. More than two solids also possible (buildings, gym tools).
- Figure (PDF 306): capsule; cuboid with a square pyramid on top; cuboid with a triangular prism (wedge-shaped roof).
- **কাজ (PDF 306):** each draw a compound solid, describe it, write formulas for its surface areas and volume if possible.
- **উদাহরণ ৯ (PDF 306):** capsule of length $15$, cylinder radius $3$ → total surface area, volume.
- **উদাহরণ ১০ (PDF 306-307, creative style ক-খ-গ):** hollow iron sphere, outer diameter $15$, thickness $2$:
  ক) volume of the hollow; খ) surface of the solid sphere recast from the iron; গ) unoccupied volume of the cube it fits.

## (b) EXERCISES

### অনুশীলনী ১৩ — PDF 308-309 — 21 questions, all computational word problems (no MCQ, no proofs)
| Q | PDF | Type | Sub-parts | Description |
|---|---|---|---|---|
| 1 | 308 | word problem | 1 (3 results) | cuboid $16\times12\times4.5$ m: surface, diagonal, volume |
| 2 | 308 | word problem | 1 (2 results) | tank $2.5\times1\times0.4$ m: volume, inner surface area |
| 3 | 308 | word problem | 1 (2 results) | hostel for $70$ students: width and height |
| 4 | 308 | word problem | 1 | cone $h=24$, $V=1232$: slant height |
| 5 | 308 | word problem | 1 | right triangle $5$, $3.5$ revolved: cone volume |
| 6 | 308 | word problem | 1 | spheres $6,8,r$ melted into radius $9$: find $r$ |
| 7 | 308 | word problem | 1 | hollow sphere (diam. $13$, thick $2$) → solid sphere diameter |
| 8 | 308 | word problem | 1 | solid sphere $r=4$ → hollow sphere outer $5$: thickness |
| 9 | 308 | word problem | 1 | sphere $r=6$ into cylinders ($8$ long, diam. $6$): how many |
| 10 | 308 | word problem | 1 | ball of radius $\frac{22}{\pi}$ in a cube: unoccupied volume |
| 11 | 308 | word problem | 1 | sphere $r=13$ cut $12$ from centre: section area |
| 12 | 308 | word problem | 1 (2 results) | lidded wooden box, inner surface area and painting cost |
| 13 | 308 | word problem | 1 | wall round $120\times90$ m garden: number of bricks |
| 14 | 309 | word problem | 1 | cuboid, ratio $4:3$, volume $2304$, base-coating cost: dimensions |
| 15 | 309 | word problem | 1 | conical tent $h=7.5$ m covering $2000$ m²: canvas |
| 16 | 309 | word problem | 1 (2 results) | regular hexagonal prism, side $4$, height $5$ |
| 17 | 309 | word problem | 1 (2 results) | pyramid on regular hexagon side $6$, height $10$ |
| 18 | 309 | word problem | 1 (2 results) | regular tetrahedron of edge $8$ |
| 19 | 309 | word problem | 1 (2 results) | structure: cuboid ($3$ m high) + regular pyramid (base $2$, height $3$) |
| 20 | 309 | word problem | 1 | gable-roofed warehouse $25\times18$, walls $5$, roof slope $14$: volume |
| 21 | 309 | creative (ক-খ-গ) | 3 | conical tent $h=8$ m, base diameter $50$ m: slant; land + space; canvas cost |

### নমুনা প্রশ্ন — PDF 309-310 — 7 questions (numbering restarts at ১; three printed sub-headings)
| Q | PDF | Type | Sub-parts | Description |
|---|---|---|---|---|
| বহুনির্বাচনি 1 | 309 | MCQ | 4 options | diagonal of cuboid $5,4,3$ cm; options ক) $5\sqrt2$ খ) $12$ গ) $2\sqrt5$ ঘ) $50$ সে.মি. |
| 2 | 309-310 | MCQ (i, ii, iii) | 3 statements, 4 options | right triangle legs $4$, $3$ revolved about the longer; options (PDF 310): ক) $i$ খ) $ii$ গ) $i$ ও $iii$ ঘ) $ii$ ও $iii$ |
| 3 | 310 | MCQ, shared stem with 4 | 4 options | stem: ball of diameter $2$ fits a cylinder; cylinder volume; options $2\pi,4\pi,6\pi,8\pi$ ঘন সে.মি. |
| 4 | 310 | MCQ, shared stem | 4 options | unoccupied volume; options $\frac{\pi}{3},\frac{2\pi}{3},\frac{4\pi}{3},\frac{3\pi}{3}$ ঘন সে.মি. |
| সৃজনশীল 5 | 310 | creative (ক-খ-গ) | 3 | figure: cuboid $8\times5\times3$ cm; ক) surface; খ) cube with edge = diagonal melted into spheres of diameter $1.8$; গ) cone with height = length, volume = volume: total surface |
| 6 | 310 | creative (ক-খ-গ) | 3 | iron sphere diameter $12$; cylinders $8$ long, diameter $6$; ক) sphere surface; খ) number of cylinders; গ) unoccupied volume of the cube |
| সংক্ষিপ্ত-উত্তর 7 | 310 | short (ক-খ-গ, independent) | 3 | ক) cube with edge = diagonal of $5,4,3$: surface; খ) cone $h=8$, $r=6$: surface, volume; গ) triangular prism $6,8,10$, height $12$: volume |

## (c) NOTES — ambiguities, misprints, figures

1. **প্রশ্ন ১০ (PDF 308)** really prints the radius as $\dfrac{22}{\pi}$ সে.মি. (checked at 400 dpi). The answer is therefore an
   expression in $\pi$: $\left(\frac{44}{\pi}\right)^3-\frac43\pi\left(\frac{22}{\pi}\right)^3=\frac{42592(6-\pi)}{3\pi^3}\approx1308.82$ ঘন সে.মি.
2. **প্রশ্ন ২:** "অভ্যন্তরীণ তলের ক্ষেত্রফল" of a tank standing on the ground — the natural reading is an open tank
   (floor + four walls $=5.3$ m²); a closed box would give $7.8$ m². The solution should state its reading and
   mention the other value in one line.
3. **প্রশ্ন ৪:** $r^2=\dfrac{154}{\pi}$; only $\pi=\frac{22}{7}$ gives the intended $r=7$, $l=25$ সে.মি. (with $\pi=3.1416$: $l\approx25.0004$).
4. **প্রশ্ন ৫ and নমুনা ২:** "দুটি বাহু" are the two sides containing the right angle (নমুনা ২ says so explicitly); revolving
   about the longer one gives a cone with $h$ = longer side, $r$ = shorter side.
5. **প্রশ্ন ১২:** the box has a lid, so all three inner dimensions lose $2\times3$ cm: $1.54\times1.14\times0.74$ m.
   "ভিতরের তলের ক্ষেত্রফল" = all six inner faces.
6. **প্রশ্ন ১৩:** outer dimensions given (বহির্মাপ), so the wall lies inside the $120\times90$ rectangle:
   base area of wall $=120\times90-119.5\times89.5$.
7. **প্রশ্ন ১৪:** "তলায় সীসার প্রলেপ" = coating the bottom face only ($1920\div10=192$ বর্গ সে.মি.).
8. **প্রশ্ন ১৫, ২১(গ):** canvas = curved surface only.
9. **প্রশ্ন ১৯:** the cuboid's cross-section is the pyramid's $2\times2$ m base (not stated separately). "সমগ্রতল" —
   decide and state whether the ground face is counted ($28+4\sqrt{10}$ with it, $24+4\sqrt{10}$ without); the joined
   face is never counted.
10. **প্রশ্ন ২০:** দোচালা roof = triangular prism: gable triangle base $18$, equal sides $14$, height $\sqrt{14^2-9^2}=\sqrt{115}$, length $25$.
11. **নমুনা ৫(খ):** asks for the number of spheres "নিকটতম পূর্ণসংখ্যায়"; the quotient is $\approx317.70$ → $318$ by rounding,
    although only $317$ whole spheres can physically be made — say both in the solution.
12. **নমুনা ৫ figure (PDF 310):** cuboid $ABCD$-$A'B'C'D'$ with $AB=8$ সে.মি., $BC=5$ সে.মি., $CC'=3$ সে.মি. (labels along the edges);
    the question has no text stem, only the figure. In ৫(গ) "দৈর্ঘ্য" means $AB=8$ সে.মি. নমুনা ৬ and ৭(গ) print "সেমি." without dots.
13. **নমুনা ২:** the question line "ওপরের তথ্যের আলোকে নিচের কোনটি সঠিক?" and its options are at the top of PDF 310.
    The shared stem for ৩-৪ is printed before question ৩ on PDF 310.
14. **নমুনা ৬** repeats অনুশীলনী ১৩ প্রশ্ন ৯ (sphere radius $6$ = diameter $12$) and adds two parts.
15. PDF 293, definition 3: the bracket after "ঘন জ্যামিতি" is printed "(geometry of space)" twice — the first is the
    heading term Solid geometry. PDF 300: item "৪. পিরামিড" is printed "8.". PDF 302 and 304 footers are printer's
    form marks (ফর্মা-৩৮ …), not content.
16. Figures the writers will need: labelled cube (PDF 293); perpendicular / oblique line to a plane (294);
    vertical & horizontal planes, skew quadrilateral (295); angle between skew lines (295); dihedral angle (296);
    projection (296); cuboid with diagonal (298); prisms (299); pyramids (300); cone (302); sphere with plane
    section (303); compound solids (306). Exercise figures worth drawing: Q7/Q8 hollow sphere cross-section, Q11
    sphere section, Q13 wall plan, Q16-Q18 hexagonal prism / pyramid / tetrahedron, Q19 composite, Q20 gable roof,
    Q21 cone tent, নমুনা ৩-৪ ball in cylinder, নমুনা ৫ cuboid.

## (d) Mapper's reference values (NOT from the textbook — computed once with sympy; writers must re-derive and verify)

অনুশীলনী ১৩: 1) $636$ বর্গ মি., $20.5$ মি., $864$ ঘন মি. · 2) $1$ ঘন মি.; $5.3$ বর্গ মি. (open top) [$7.8$ if closed] ·
3) প্রস্থ $8.75$ মি., উচ্চতা $3.2$ মি. · 4) $25$ সে.মি. ($\pi=\frac{22}{7}$) · 5) $\frac13\pi(3.5)^2(5)\approx64.14$ ঘন সে.মি. ·
6) $r=1$ · 7) $2\sqrt[3]{183.5}\approx11.37$ সে.মি. · 8) $5-\sqrt[3]{61}\approx1.06$ সে.মি. · 9) $4$ টি · 10) $\approx1308.82$ ঘন সে.মি. ·
11) $25\pi\approx78.54$ বর্গ সে.মি. · 12) $7.4776$ বর্গ মি., $\approx107.98$ টাকা · 13) $83800$ টি · 14) $16$, $12$, $12$ সে.মি. ·
15) $\approx2086.49$ বর্গ মি. · 16) $48\sqrt3+120\approx203.14$ বর্গ সে.মি., $120\sqrt3\approx207.85$ ঘন সে.মি. ·
17) $54\sqrt3+18\sqrt{127}\approx296.38$ বর্গ সে.মি., $180\sqrt3\approx311.77$ ঘন সে.মি. · 18) $64\sqrt3\approx110.85$ বর্গ সে.মি., $\frac{128\sqrt2}{3}\approx60.34$ ঘন সে.মি. ·
19) $28+4\sqrt{10}\approx40.65$ বর্গ মি. (with ground face), $16$ ঘন মি. · 20) $2250+225\sqrt{115}\approx4662.86$ ঘন মি. ·
21) ক) $\sqrt{689}\approx26.25$ মি.; খ) $625\pi\approx1963.50$ বর্গ মি., $\frac{5000\pi}{3}\approx5235.99$ ঘন মি.; গ) $\approx257697$ টাকা.

নমুনা প্রশ্ন: 1) ক · 2) গ · 3) ক · 4) খ · 5) ক) $158$ বর্গ সে.মি.; খ) $\approx317.70\to318$ টি; গ) $r^2=\frac{45}{\pi}$, $\approx150.23$ বর্গ সে.মি. ·
6) ক) $144\pi\approx452.39$ বর্গ সে.মি.; খ) $4$ টি; গ) $1728-288\pi\approx823.22$ ঘন সে.মি. ·
7) ক) $300$ বর্গ সে.মি.; খ) $96\pi\approx301.59$ বর্গ সে.মি., $96\pi\approx301.59$ ঘন সে.মি.; গ) $288$ ঘন সে.মি.

## (e) Naming used in the plan

- The exercise is printed as **অনুশীলনী ১৩** → plan name `অনুশীলনী ১৩`.
- The second block is printed only as **নমুনা প্রশ্ন** (own big heading on PDF 309, numbers restart at ১, so it cannot be
  merged into অনুশীলনী ১৩). As in the other chapters of this book it is named `অনুশীলনী ১৩ — নমুনা প্রশ্ন` so that the heading
  `## অনুশীলনী ১৩ — নমুনা প্রশ্ন` starts with "অনুশীলনী" and is styled/indexed as an exercise. Inside it keep the textbook's
  three sub-headings (`###` বহুনির্বাচনি প্রশ্ন / সৃজনশীল প্রশ্ন / সংক্ষিপ্ত-উত্তর প্রশ্ন) and the shared stem before ৩-৪.

## (f) Planned parts (reading order, nothing skipped, nothing twice)

1. theory `১৩.১ মৌলিক ধারণা ও তল-রেখার প্রাথমিক সংজ্ঞা` — PDF 292-294: chapter opening, মৌলিক ধারণা ১-৫, definitions ১-১০
   (up to তির্যক রেখা). Includes the goals box and a big-picture infographic of the chapter.
2. theory `১৩.২ উল্লম্ব-অনুভূমিক, দ্বিতল কোণ, অভিক্ষেপ ও রেখা-তলের সম্পর্ক` — PDF 294-297: definitions ১১-১৬, দুটি সরলরেখার মধ্যে
   সম্পর্ক, স্বতঃসিদ্ধ, সরলরেখা ও সমতলের মধ্যে সম্পর্ক, দুটি সমতলের মধ্যে সম্পর্ক (stops before the heading ঘনবস্তু on PDF 297).
3. theory `১৩.৩ ঘনবস্তু, আয়তাকার ঘনবস্তু, ঘনক ও প্রিজম` — PDF 297-300: ঘনবস্তু + কাজ, items ১-৩, উদাহরণ ১, ২, কাজ (PDF 299)
   (stops before পিরামিড on PDF 300).
4. theory `১৩.৪ পিরামিড ও সমবৃত্তভূমিক কোণক` — PDF 300-302: items ৪-৫, উদাহরণ ৩, ৪, কাজ (PDF 301), কাজ (PDF 302).
5. theory `১৩.৫ গোলক ও আরও উদাহরণ` — PDF 303-305: item ৬, কাজ (PDF 303), উদাহরণ ৫-৮ (stops before যৌগিক ঘনবস্তু on PDF 305).
6. theory `১৩.৬ যৌগিক ঘনবস্তু` — PDF 305-307: item ৭, কাজ (PDF 306), উদাহরণ ৯, ১০; ends with the chapter summary box.
7. exercise `অনুশীলনী ১৩` questions 1-8 — PDF 308.
8. exercise `অনুশীলনী ১৩` questions 9-15 — PDF 308-309.
9. exercise `অনুশীলনী ১৩` questions 16-21 — PDF 309.
10. exercise `অনুশীলনী ১৩ — নমুনা প্রশ্ন` questions 1-7 — PDF 309-310.
