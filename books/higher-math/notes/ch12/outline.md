# অধ্যায় ১২ «সমতলীয় ভেক্টর (Planar Vector)» — outline (PDF 276-291, printed 271-286)

Printed page = PDF page − 5. The chapter has 13½ pages of theory (PDF 276-289), then **অনুশীলনী ১২** (PDF 289-290,
10 questions) and a second block headed **নমুনা প্রশ্ন** (PDF 290-291, 7 questions, numbering restarts at ১).
There is no numbered উপপাদ্য and no সম্পাদ্য in this chapter; there is one অনুসিদ্ধান্ত (১), two numbered সূত্র (১, ২),
five উদাহরণ (১-৫) and three কাজ boxes. No answers are printed anywhere (see answers.md).

Notation of the book: a vector is written as an underlined letter ($\underline{u}$, $\underline{a}$) or as
$\overrightarrow{AB}$; length $\lvert\underline{u}\rvert$, $\lvert\overrightarrow{AB}\rvert$ or simply $AB$; zero vector
$\underline{0}$; unit vector $\hat{a}$. In KaTeX use `\underline{u}`, `\overrightarrow{AB}`, `\lvert\underline{u}\rvert`,
`\underline{0}`, `\hat{a}`.

## (a) THEORY

### PDF 276 (printed 271)
- Chapter title **সমতলীয় ভেক্টর (Planar Vector)**; intro: two kinds of quantities (magnitude only, with a + / − sign;
  magnitude and direction).
- Learning goals (8 bullets): স্কেলার ও ভেক্টর রাশি বর্ণনা; প্রতীকের সাহায্যে ব্যাখ্যা; সমান ভেক্টর, বিপরীত ভেক্টর ও অবস্থান
  ভেক্টর ব্যাখ্যা; ভেক্টরের যোগ ও যোগবিধি; বিয়োগবিধি; স্কেলার গুণিতক ও একক ভেক্টর; স্কেলার গুণিতক ও বণ্টনবিধি; ভেক্টরের সাহায্যে
  জ্যামিতিক সমস্যার সমাধান.
- Heading **স্কেলার রাশি ও ভেক্টর রাশি**: everyday measures ($5$ সেমি, $3$ মিনিট, $12$ টাকা, $5$ লিটার, $6^\circ$C);
  the walker who goes $4$ মি then $5$ মি — distance from the start cannot be found without the direction.
- Definition **স্কেলার বা অদিক বা নির্দিক রাশি (scalar quantity)**; examples দৈর্ঘ্য, ভর, আয়তন, দ্রুতি, তাপমাত্রা.

### PDF 277 (printed 272)
- Definition **ভেক্টর বা সদিক রাশি (vector quantity)**; examples সরণ, বেগ, ত্বরণ, ওজন, বল.
- Heading **ভেক্টর রাশির জ্যামিতিক প্রতিরূপ: দিক নির্দেশক রেখাংশ**: আদিবিন্দু (initial point), অন্তবিন্দু (terminal point),
  **দিক নির্দেশক রেখাংশ বা সদিক রেখাংশ (directed line segment)**, notation $\overrightarrow{AB}$, magnitude
  $\lvert\overrightarrow{AB}\rvert$ (briefly $AB$), direction from $A$ to $B$.
- Conversely every vector quantity can be drawn as a directed segment → **জ্যামিতিক ভেক্টর**; the discussion is limited to
  vectors in one plane; "scalar" here means a real number.
- Definition **ধারক রেখা বা ধারক (support)**.
- Notation $\underline{u}=\overrightarrow{AB}$ (underscore), $\lvert\underline{u}\rvert=\lvert\overrightarrow{AB}\rvert$.
- **কাজ (পাঠ্যবই পৃষ্ঠা ২৭২)**: ক) school $3$ কিমি due south, walking takes $1$ ঘণ্টা — velocity? খ) returning by cycle in
  $20$ মিনিট — velocity? (answers must include direction).
- Heading **ভেক্টরের সমতা ও বিপরীত ভেক্টর**; **সমান ভেক্টর** definition begins: ক) $\lvert\underline{u}\rvert=\lvert\underline{v}\rvert$.

### PDF 278 (printed 273)
- সমান ভেক্টর continued: খ) supports identical or parallel; গ) same direction. Figure: two layouts of
  $\overrightarrow{AB}=\underline{u}$, $\overrightarrow{CD}=\underline{v}$ (collinear, and parallel one above the other).
- Rules of equality: ক) $\underline{u}=\underline{u}$; খ) $\underline{u}=\underline{v}\Rightarrow\underline{v}=\underline{u}$;
  গ) $\underline{u}=\underline{v}$, $\underline{v}=\underline{w}\Rightarrow\underline{u}=\underline{w}$.
- Term **সমান্তরাল ভেক্টর** (supports identical or parallel).
- **দ্রষ্টব্য**: from any point $P$ a vector equal to a given $\underline{u}$ can be drawn ($\overrightarrow{PQ}=\underline{u}$) — how.
- **বিপরীত ভেক্টর** definition (ক equal length, খ same/parallel support, গ opposite direction); mutual; uniqueness
  ($\underline{v}$, $\underline{w}$ both opposite to $\underline{u}$ ⇒ $\underline{v}=\underline{w}$); notation $-\underline{u}$;
  $\underline{u}=\overrightarrow{AB}\Rightarrow-\underline{u}=\overrightarrow{BA}$.
- Heading **ভেক্টরের যোগ**: definition of $\underline{u}+\underline{v}$ (draw $\underline{v}$ from the end of $\underline{u}$);
  $\overrightarrow{AB}=\underline{u}$, $\overrightarrow{BC}=\underline{v}$ ⇒ $\overrightarrow{AC}=\underline{u}+\underline{v}$ (সমষ্টি).

### PDF 279 (printed 274)
- Figure: triangle $A$, $B$, $C$ with $\underline{u}$, $\underline{v}$, $\underline{u}+\underline{v}$.
- **ভেক্টর যোগের ত্রিভুজবিধি** (name explained).
- **ভেক্টর যোগের সামান্তরিক বিধি** (stated as a corollary of the triangle law) with figure $OACB$ and **প্রমাণ**
  ($\overrightarrow{AC}=\overrightarrow{OB}=\underline{v}$ by ভেক্টর স্থানান্তর; $\underline{u}+\underline{v}=\overrightarrow{OA}+\overrightarrow{AC}=\overrightarrow{OC}$).
- **দ্রষ্টব্য**: ক) the sum of two or more vectors is called their **লব্ধি** (resultant of forces/velocities);
  খ) for parallel vectors the parallelogram law does not apply, the triangle law applies in all cases.
- Heading **ভেক্টরের বিয়োগ**: $\underline{u}-\underline{v}=\underline{u}+(-\underline{v})$.

### PDF 280 (printed 275)
- Figure: triangle $A$, $B$, $C$ with $\underline{u}=\overrightarrow{AB}$, $\underline{v}=\overrightarrow{AC}$, $\underline{u}-\underline{v}=\overrightarrow{CB}$.
- **ভেক্টর বিয়োগের ত্রিভুজবিধি**: same initial point ⇒ difference = vector from the end of $\underline{v}$ to the end of
  $\underline{u}$; $\overrightarrow{AB}-\overrightarrow{AC}=\overrightarrow{CB}$. **প্রমাণ** with figure: extend $CA$ to $E$ with
  $AE=CA$, parallelogram $AEFB$, $\overrightarrow{AE}+\overrightarrow{AB}=\overrightarrow{AF}$, $AFBC$ a parallelogram ⇒
  $\overrightarrow{AF}=\overrightarrow{CB}$.
- Heading **শূন্য ভেক্টর**: definition; figure ($\underline{u}$ and $-\underline{u}$ on $AB$);
  $\underline{u}-\underline{u}=\overrightarrow{AB}+\overrightarrow{BA}=\overrightarrow{AA}$ — a বিন্দু ভেক্টর of length zero.

### PDF 281 (printed 276)
- Zero vector continued: notation $\underline{0}$, the only vector with no definite direction/support;
  $\underline{u}+(-\underline{u})=\underline{0}$, $\underline{u}+\underline{0}=\underline{0}+\underline{u}=\underline{u}$.
- Heading **ভেক্টর যোগের বিধিসমূহ** (বিনিময়, সংযোগ, বর্জন).
- **বিনিময়বিধি (Commutative law)** $\underline{u}+\underline{v}=\underline{v}+\underline{u}$ — figure $OACB$, **প্রমাণ**.
- **সংযোগবিধি (Associative law)** $(\underline{u}+\underline{v})+\underline{w}=\underline{u}+(\underline{v}+\underline{w})$ —
  figure $O$, $A$, $B$, $C$ ($\overrightarrow{OA}=\underline{u}$, $\overrightarrow{AB}=\underline{v}$, $\overrightarrow{BC}=\underline{w}$), **প্রমাণ**.

### PDF 282 (printed 277)
- **অনুসিদ্ধান্ত ১**: the three sides of a triangle taken in the same order give vectors whose sum is $\underline{0}$
  ($\overrightarrow{OB}+\overrightarrow{BA}+\overrightarrow{AO}=\underline{0}$ in the previous figure).
- **বর্জনবিধি (Cancellation law)**: $\underline{u}+\underline{v}=\underline{u}+\underline{w}\Rightarrow\underline{v}=\underline{w}$ —
  figure ($O$, $A$, $B$, $C$), **প্রমাণ** (add $-\underline{u}$ to both sides).
- Heading **ভেক্টরের সংখ্যা গুণিতক বা স্কেলার গুণিতক (Scalar multiple of a vector)**: meaning of $m\underline{u}$ —
  ১. $m=0$ ⇒ $\underline{0}$; ২. $m\neq0$ ⇒ length $\lvert m\rvert$ times, same support, (ক) $m>0$ same direction,
  (খ) $m<0$ opposite direction.
- **দ্রষ্টব্য**: ক) $m=0$ or $\underline{u}=\underline{0}$ ⇒ $m\underline{u}=\underline{0}$; খ) $1\underline{u}=\underline{u}$, $(-1)\underline{u}=-\underline{u}$.
- Rule $m(n\underline{u})=n(m\underline{u})=(mn)\underline{u}$ (all sign cases); illustration: points $A,B,\ldots,G$ on a line with
  $\overrightarrow{AB}=\overrightarrow{BC}=\cdots=\overrightarrow{FG}=\underline{u}$ ⇒ $\overrightarrow{AG}=6\underline{u}$.

### PDF 283 (printed 278)
- Illustration continued: $\overrightarrow{AG}=3(2\underline{u})=2(3\underline{u})$ ⇒ $2(3\underline{u})=3(2\underline{u})=2\times3(\underline{u})$.
- **দ্রষ্টব্য**: vectors with identical/parallel supports can be written as scalar multiples of each other;
  $AB\parallel CD$ ⇒ $\overrightarrow{AB}=m\overrightarrow{CD}$ with $\lvert m\rvert=\dfrac{AB}{CD}$; ক) $m>0$ সমমুখী, খ) $m<0$ বিপরীতমুখী.
- Heading **ভেক্টরের সাংখ্যগুণিতক সংক্রান্ত বণ্টন সূত্র**: ১. $(m+n)\underline{u}=m\underline{u}+n\underline{u}$;
  ২. $m(\underline{u}+\underline{v})=m\underline{u}+m\underline{v}$.
- **সূত্র ১** with figure ($A$, $B$, $C$ on a line) and **প্রমাণ**: cases $m$ or $n$ zero; both positive; both negative;
  one positive and one negative.

### PDF 284 (printed 279)
- **দ্রষ্টব্য**: three points $A$, $B$, $C$ are collinear iff $\overrightarrow{AC}$ is a scalar multiple of $\overrightarrow{AB}$.
- **মন্তব্য**: ক) **সদৃশ (similar) ভেক্টর** (same/parallel supports and same direction); খ) **একক ভেক্টর** (length $1$).
- **সূত্র ২** $m(\underline{u}+\underline{v})=m\underline{u}+m\underline{v}$ — two figures ($m$ positive: $O,A,C$ / $B,D$;
  $m$ negative: $C$ on the other side of $O$), **প্রমাণ** by similar triangles $OAB$, $OCD$. দ্রষ্টব্য: true for all $m$.
- List of the rules "ব্যবহারের সুবিধার্থে": ১. commutative ২. associative ৩. $\underline{u}+\underline{0}=\underline{u}$
  ৪. $\underline{u}+(-\underline{u})=\underline{0}$ ৫. cancellation …

### PDF 285 (printed 280)
- … ৬. $m(n\underline{u})=n(m\underline{u})=(mn)\underline{u}$ ৭. $0\underline{u}=\underline{0}$ ৮. $1\underline{u}=\underline{u}$
  ৯. $(-1)\underline{u}=-\underline{u}$ ১০. $(m+n)\underline{u}=m\underline{u}+n\underline{u}$.
  (The printed list has only these ten items; $m(\underline{u}+\underline{v})=m\underline{u}+m\underline{v}$ is not repeated in it.)
- **কাজ (পাঠ্যবই পৃষ্ঠা ২৮০)**: verify $(m+n)\underline{u}=m\underline{u}+n\underline{u}$ for various numerical $m$, $n$.
- Heading **অবস্থান ভেক্টর**: definition ($\overrightarrow{OP}$ w.r.t. $O$), **ভেক্টর মূলবিন্দু (origin)**; figure $O\to P$;
  $\overrightarrow{OA}=\underline{a}$, $\overrightarrow{OB}=\underline{b}$ ⇒ $\overrightarrow{AB}=\underline{b}-\underline{a}$ (figure: triangle $OAB$);
  rule in words: vector joining two points = position vector of the end point minus that of the start point.
- **দ্রষ্টব্য**: position vectors depend on the origin; within one problem all are taken w.r.t. the same origin.

### PDF 286 (printed 281)
- **কাজ (পাঠ্যবই পৃষ্ঠা ২৮১)**: take a point $O$ as origin, five more points, mark their position vectors.
- Heading **কতিপয় উদাহরণ**.
- **উদাহরণ ১** — three basic identities: ক) $-(-\underline{a})=\underline{a}$; খ) $-m(\underline{a})=m(-\underline{a})=-(m\underline{a})$;
  গ) $\dfrac{1}{\lvert\underline{a}\rvert}\underline{a}$ is a unit vector in the direction of $\underline{a}$. Full solution on this page.
- **উদাহরণ ২** (statement) — parallelogram $ABCD$: ক) express the diagonals $\overrightarrow{AC}$, $\overrightarrow{BD}$ through
  $\overrightarrow{AB}$, $\overrightarrow{AD}$; খ) express $\overrightarrow{AB}$, $\overrightarrow{AD}$ through the diagonals.

### PDF 287 (printed 282)
- উদাহরণ ২ figure (parallelogram $ABCD$, diagonals meet at $O$) and solution.
- **উদাহরণ ৩** — midpoint theorem by vectors: the segment joining the midpoints of two sides of a triangle is parallel to
  the third side and half of it. Figure (triangle $ABC$, $D$ on $AB$, $E$ on $AC$); solution up to $DE=\dfrac12BC$.

### PDF 288 (printed 283)
- উদাহরণ ৩ ends (supports parallel ⇒ $DE\parallel BC$).
- **উদাহরণ ৪** — diagonals of a parallelogram bisect each other (vector method): figure with
  $\overrightarrow{AO}=\underline{a}$, $\overrightarrow{BO}=\underline{b}$, $\overrightarrow{OC}=\underline{c}$, $\overrightarrow{OD}=\underline{d}$;
  $\underline{a}-\underline{c}=\underline{b}-\underline{d}$, different supports ⇒ both zero.
- **উদাহরণ ৫** (statement) — midpoints of the adjacent sides of any quadrilateral form a parallelogram.

### PDF 289 (printed 284)
- উদাহরণ ৫ figure ($ABCD$ with midpoints $P$ of $AB$, $Q$ of $BC$, $R$ of $CD$, $S$ of $DA$, diagonal $AC$) and solution
  ($\overrightarrow{PQ}=\dfrac12(\underline{a}+\underline{b})=\overrightarrow{SR}$).
- Heading **অনুশীলনী ১২** — questions ১-৩ on this page.

## (b) EXERCISES

### অনুশীলনী ১২ — PDF 289-290 — 10 questions, no printed answers

| প্রশ্ন | PDF | type | what it asks | sub-parts |
|---|---|---|---|---|
| ১ | 289 | MCQ (i/ii/iii statements) | which statements hold for two parallel vectors | 3 statements, 4 options |
| ২ | 289 | MCQ | $AB=CD$, $AB\parallel CD$: which relation is correct | 4 options |
| ৩ | 289 | MCQ | correct vector relation in $\triangle ABC$ | 4 options |
| ৪ | 290 | short / show | parallelogram: $\overrightarrow{AB}$, $\overrightarrow{AC}$ via $\overrightarrow{AD}$, $\overrightarrow{BD}$; two identities | 1 (three tasks) |
| ৫ | 290 | short proof (দেখাও যে) | $-(\underline{a}+\underline{b})=-\underline{a}-\underline{b}$; transposition $\underline{a}=\underline{c}-\underline{b}$ | 2 (ক, খ) |
| ৬ | 290 | short proof (দেখাও যে) | $\underline{a}+\underline{a}=2\underline{a}$; $(m-n)\underline{a}$; $m(\underline{a}-\underline{b})$ | 3 (ক, খ, গ) |
| ৭ | 290 | proof (vector) | line through a midpoint parallel to a side bisects the third side | 1 |
| ৮ | 290 | proof (vector) | diagonals bisect each other ⇒ parallelogram | 1 |
| ৯ | 290 | proof (vector) | trapezium: mid-segment of legs parallel, half the sum | 1 |
| ১০ | 290 | proof (vector) | trapezium: midpoints of diagonals, half the difference | 1 |

Exact wording to keep:
- ১. দুটি ভেক্টর সমান্তরাল হলে (i) এদের যোগের ক্ষেত্রে সামান্তরিক বিধি প্রযোজ্য (ii) এদের যোগের ক্ষেত্রে ত্রিভুজবিধি প্রযোজ্য
  (iii) এদের দৈর্ঘ্য সর্বদা সমান। ক) $i$ খ) $ii$ গ) $i$ ও $ii$ ঘ) $i$, $ii$ ও $iii$
- ২. $AB=CD$ এবং $AB\parallel CD$ হলে: ক) $\overrightarrow{AB}=\overrightarrow{CD}$ খ) $\overrightarrow{AB}=m\cdot\overrightarrow{CD}$, যেখানে $m>1$
  গ) $\overrightarrow{AB}+\overrightarrow{DC}<\underline{0}$ ঘ) $\overrightarrow{AB}+m\overrightarrow{CD}=\underline{0}$, যেখানে $m>1$
- ৩. $\triangle ABC$: ক) $\overrightarrow{AB}+\overrightarrow{BC}=\overrightarrow{CA}$ খ) $\overrightarrow{AB}+\overrightarrow{AC}=\overrightarrow{BC}$
  গ) $\overrightarrow{CB}+\overrightarrow{BA}+\overrightarrow{CA}=\underline{0}$ ঘ) $\overrightarrow{AB}+\overrightarrow{BC}+\overrightarrow{CA}=\underline{0}$
- ৪. $ABCD$ সামান্তরিকের কর্ণদ্বয় $\overrightarrow{AC}$ ও $\overrightarrow{BD}$ হলে $\overrightarrow{AB}$ ও $\overrightarrow{AC}$ ভেক্টরদ্বয়কে
  $\overrightarrow{AD}$ ও $\overrightarrow{BD}$ এর মাধ্যমে প্রকাশ করো এবং দেখাও যে, $\overrightarrow{AC}+\overrightarrow{BD}=2\overrightarrow{BC}$ এবং
  $\overrightarrow{AC}-\overrightarrow{BD}=2\overrightarrow{AB}$।
- ৫. ক) $-(\underline{a}+\underline{b})=-\underline{a}-\underline{b}$ খ) $\underline{a}+\underline{b}=\underline{c}$ হলে $\underline{a}=\underline{c}-\underline{b}$
- ৬. ক) $\underline{a}+\underline{a}=2\underline{a}$ খ) $(m-n)\underline{a}=m\underline{a}-n\underline{a}$ গ) $m(\underline{a}-\underline{b})=m\underline{a}-m\underline{b}$
- ৭. ত্রিভুজের এক বাহুর মধ্যবিন্দু থেকে অঙ্কিত অপর বাহুর সমান্তরাল রেখা তৃতীয় বাহুর মধ্যবিন্দুগামী।
- ৮. কোনো চতুর্ভুজের কর্ণদ্বয় পরস্পরকে সমদ্বিখণ্ডিত করলে তা একটি সামান্তরিক হয়।
- ৯. ট্রাপিজিয়ামের অসমান্তরাল বাহুদ্বয়ের মধ্যবিন্দুর সংযোজক সরলরেখা সমান্তরাল বাহুদ্বয়ের সমান্তরাল ও তাদের যোগফলের অর্ধেক।
- ১০. ট্রাপিজিয়ামের কর্ণদ্বয়ের মধ্যবিন্দুর সংযোজক সরলরেখা সমান্তরাল বাহুদ্বয়ের সমান্তরাল এবং তাদের বিয়োগফলের অর্ধেক।

### নমুনা প্রশ্ন — PDF 290-291 — 7 questions (numbering restarts at ১; three printed sub-headings), no printed answers

| প্রশ্ন | PDF | sub-heading | type | what it asks | sub-parts |
|---|---|---|---|---|---|
| ১ | 290 | বহুনির্বাচনি প্রশ্ন | MCQ | $m\underline{a}+n\underline{b}=\underline{0}$, non-parallel non-zero $\underline{a}$, $\underline{b}$ | 4 options |
| ২ | 290 | বহুনির্বাচনি প্রশ্ন | MCQ (i/ii/iii) | $AB\parallel DC$: which vector statements follow | 3 statements, 4 options |
| ৩ | 291 | বহুনির্বাচনি প্রশ্ন | MCQ (shared stem + figure) | position vector of midpoint $P$ | 4 options |
| ৪ | 291 | বহুনির্বাচনি প্রশ্ন | MCQ (shared stem + figure) | $\overrightarrow{PQ}$ of a trapezium's mid-segment | 4 options |
| ৫ | 291 | সৃজনশীল প্রশ্ন | creative ক-খ-গ | triangle midpoints $D$, $E$; trapezium $BCED$ | 3 |
| ৬ | 291 | সৃজনশীল প্রশ্ন | creative ক-খ-গ | medians $AD$, $BE$, $CF$ as vectors | 3 |
| ৭ | 291 | সংক্ষিপ্ত-উত্তর প্রশ্ন | short | four short proofs / answers | 4 (ক, খ, গ, ঘ) |

Exact wording to keep:
- ১. $\underline{a}$, $\underline{b}$ অশূন্য অসমান্তরাল ভেক্টর এবং $m\underline{a}+n\underline{b}=\underline{0}$ হলে, নিচের কোনটি সঠিক?
  (ক) $m\underline{a}=\underline{0}$ (খ) $m\underline{b}=\underline{0}$ (গ) $m=n=0$ (ঘ) $m=n\neq0$
- ২. $AB\parallel DC$ হলে (i) $\overrightarrow{AB}=m\cdot\overrightarrow{DC}$ যেখানে $m$ একটি স্কেলার রাশি (ii) $\overrightarrow{AB}=\overrightarrow{DC}$
  (iii) $\overrightarrow{AB}=\overrightarrow{CD}$। ক) $i$ খ) $ii$ গ) $i$ ও $ii$ ঘ) $i$, $ii$ ও $iii$
- Shared stem for ৩ and ৪ (PDF 291, printed above question ৩ with a figure): trapezium drawn with $A$ top-left,
  $D$ top-right, $B$ bottom-left, $C$ bottom-right (top side $AD$ shorter than bottom side $BC$); $P$ a dot on $AB$,
  $Q$ a dot on $DC$. «চিত্রে, $P$ ও $Q$ যথাক্রমে $AB$ ও $DC$ এর মধ্যবিন্দু এবং $AD\parallel BC$। $A$, $B$, $C$ ও $D$ বিন্দুর অবস্থান
  ভেক্টর যথাক্রমে $\underline{a}$, $\underline{b}$, $\underline{c}$ এবং $\underline{d}$। উপরের তথ্যের আলোকে ৩ ও ৪ নং প্রশ্নের উত্তর দাও:»
- ৩. $P$ বিন্দুর অবস্থান ভেক্টর কোনটি? (ক) $\dfrac{a+b-c}{2}$ (খ) $\dfrac{a-b}{2}$ (গ) $\dfrac{b-a}{2}$ (ঘ) $\dfrac{a+b}{2}$
  (the options are printed without underlines)
- ৪. $\overrightarrow{PQ}=$ কত? (ক) $\dfrac12(\overrightarrow{AD}-\overrightarrow{BC})$ (খ) $\dfrac12(\overrightarrow{BC}+\overrightarrow{AD})$
  (গ) $(\overrightarrow{AD}-\overrightarrow{BC})$ (ঘ) $(\overrightarrow{BC}+\overrightarrow{AD})$
- ৫. $\triangle ABC$ এর $AB$ ও $AC$ বাহুর মধ্যবিন্দু যথাক্রমে $D$ ও $E$। ক) $(\overrightarrow{AD}+\overrightarrow{DE})$ কে $\overrightarrow{AC}$
  ভেক্টরের মাধ্যমে প্রকাশ করো। খ) ভেক্টরের সাহায্যে প্রমাণ করো যে, $BC\parallel DE$ এবং $DE=\dfrac12BC$
  গ) $BCED$ ট্রাপিজিয়ামের কর্ণদ্বয়ের মধ্যবিন্দু $M$ ও $N$ হলে ভেক্টরের সাহায্যে প্রমাণ করো যে, $MN\parallel DE\parallel BC$ এবং
  $MN=\dfrac12(BC-DE)$
- ৬. $\triangle ABC$ এর $BC$, $CA$ ও $AB$ বাহুর মধ্যবিন্দু যথাক্রমে $D$, $E$, $F$। ক) $\overrightarrow{AB}$ ভেক্টরকে $\overrightarrow{BE}$ ও
  $\overrightarrow{CF}$ ভেক্টরের মাধ্যমে প্রকাশ করো। খ) প্রমাণ করো যে, $\overrightarrow{AD}+\overrightarrow{BE}+\overrightarrow{CF}=\underline{0}$
  গ) ভেক্টরের সাহায্যে প্রমাণ করো যে, $F$ বিন্দু দিয়ে অঙ্কিত $BC$ এর সমান্তরাল রেখা অবশ্যই $E$ বিন্দুগামী হবে।
- ৭. ক) দেখাও যে $\underline{a}$, $\underline{b}$ প্রত্যেকে অশূন্য ভেক্টর হলে, $\underline{a}=m\underline{b}$ হতে পারে কেবলমাত্র যদি
  $\underline{a}$, $\underline{b}$ এর সমান্তরাল হয়। খ) $A$, $B$, $C$, $D$ বিন্দুগুলোর অবস্থান ভেক্টর যথাক্রমে $\underline{a}$, $\underline{b}$,
  $\underline{c}$, $\underline{d}$ হলে দেখাও যে, $ABCD$ সামান্তরিক হবে যদি এবং কেবল যদি $\underline{b}-\underline{a}=\underline{c}-\underline{d}$ হয়।
  গ) $\triangle ABC$ এ $BC$ এর মধ্যবিন্দু $D$। দেখাও যে, $\overrightarrow{AB}+\overrightarrow{AC}=2\overrightarrow{AD}$
  ঘ) কোন কোন শর্তে $\underline{u}$ এবং $\underline{v}$ কে বিপরীত ভেক্টর বলা যাবে?

## (c) Naming used in the plan

- The first exercise is printed as **অনুশীলনী ১২** → plan name `অনুশীলনী ১২`.
- The second block is printed only as **নমুনা প্রশ্ন** (its own big heading on PDF 290; numbering restarts at ১, so it
  cannot be merged into অনুশীলনী ১২). In the plan it is named `অনুশীলনী ১২ — নমুনা প্রশ্ন` (the same convention as
  chapter 7 of this book) so that the heading `## অনুশীলনী ১২ — নমুনা প্রশ্ন` starts with "অনুশীলনী" and the build styles
  and indexes it as an exercise. Inside it keep the three printed sub-headings as `###`
  (বহুনির্বাচনি প্রশ্ন / সৃজনশীল প্রশ্ন / সংক্ষিপ্ত-উত্তর প্রশ্ন) and the shared stem + figure before ৩-৪.

## (d) Planned parts

1. theory `১২.১ স্কেলার ও ভেক্টর রাশি, সমান ও বিপরীত ভেক্টর` — PDF 276-278 (up to, not including, the heading ভেক্টরের যোগ).
2. theory `১২.২ ভেক্টরের যোগ, বিয়োগ, শূন্য ভেক্টর ও যোগের বিধিসমূহ` — PDF 278-282 (from ভেক্টরের যোগ at the bottom of 278
   to the end of the বর্জনবিধি proof on 282).
3. theory `১২.৩ স্কেলার গুণিতক, বণ্টন সূত্র ও অবস্থান ভেক্টর` — PDF 282-286 (from the heading স্কেলার গুণিতক on 282 to the
   কাজ box at the top of 286).
4. theory `১২.৪ ভেক্টরের সাহায্যে জ্যামিতিক প্রমাণ: উদাহরণ ১-৫` — PDF 286-289 (heading কতিপয় উদাহরণ to the end of উদাহরণ ৫);
   also carries the end-of-chapter `summary`.
5. exercise `অনুশীলনী ১২` questions 1-6 — PDF 289-290.
6. exercise `অনুশীলনী ১২` questions 7-10 — PDF 290.
7. exercise `অনুশীলনী ১২ — নমুনা প্রশ্ন` questions 1-7 — PDF 290-291.

## (e) Notes: misprints, loose wording, figure dependencies

1. **অনুশীলনী ১২ প্রশ্ন ২ has no strictly correct option.** $AB=CD$ and $AB\parallel CD$ only give
   $\overrightarrow{AB}=\pm\overrightarrow{CD}$. (খ) and (ঘ) need $\lvert m\rvert=1$, not $m>1$; (গ) compares a vector with
   $\underline{0}$ by "<", which is meaningless. The intended answer is (ক) $\overrightarrow{AB}=\overrightarrow{CD}$ (the two
   segments taken in the same sense). The solution should give (ক) and say in one line that it presumes the same
   direction (if the directions were opposite, $\overrightarrow{AB}=-\overrightarrow{CD}$).
2. **নমুনা প্রশ্ন ১**: the complete answer is (গ) $m=n=0$; (ক) $m\underline{a}=\underline{0}$ and (খ) $m\underline{b}=\underline{0}$
   then also hold as consequences. Give (গ) and mention this briefly.
3. **নমুনা প্রশ্ন ৩-৪ depend on the figure and stem on PDF 291** (trapezium $A$ top-left, $D$ top-right, $B$ bottom-left,
   $C$ bottom-right, $AD\parallel BC$, $P$, $Q$ midpoints of $AB$, $DC$). The options of ৩ are printed without the vector
   underline ($\frac{a+b}{2}$ etc.). The stem and options are typeset in a different font; all clearly legible.
4. **নমুনা প্রশ্ন ৫(গ)**: the diagonals of trapezium $BCED$ are $BE$ and $CD$; the book does not say which midpoint is $M$
   and which is $N$ — the writer must fix a choice (e.g. $M$ on $BE$, $N$ on $CD$); then $\overrightarrow{MN}=\dfrac14\overrightarrow{BC}$.
   ৫(খ) is exactly উদাহরণ ৩; ৫(গ) is অনুশীলনী ১২ প্রশ্ন ১০ applied to $BCED$.
5. **নমুনা প্রশ্ন ৬(গ)** is the same statement as অনুশীলনী ১২ প্রশ্ন ৭ for a named triangle; ৬(ক) answer by mapper:
   $\overrightarrow{AB}=-\dfrac43\overrightarrow{BE}-\dfrac23\overrightarrow{CF}$ (sympy-verified; must be re-derived by the writer).
6. **নমুনা প্রশ্ন ৭(ক)** wording «$\underline{a}$, $\underline{b}$ এর সমান্তরাল হয়» means "$\underline{a}$ is parallel to $\underline{b}$".
   ৭(খ): "$ABCD$ সামান্তরিক" with vertices in order means $\overrightarrow{AB}=\overrightarrow{DC}$ (assume the four points are
   not collinear).
7. অনুশীলনী ১২ প্রশ্ন ৯ prints «প্রমাণ কর যে» (others «করো»); প্রশ্ন ৮ does not say "ভেক্টরের সাহায্যে", but the chapter expects
   a vector proof.
8. উদাহরণ ১(খ) is stated as $-m(\underline{a})=m(-\underline{a})=-(m\underline{a})$ but the printed solution proves
   $(-m)\underline{a}=m(-\underline{a})=-m\underline{a}$. উদাহরণ ১(গ) omits the condition $\underline{a}\neq\underline{0}$ in the
   statement (the solution assumes it).
9. সূত্র ২ proof (PDF 284) writes the ratio $\dfrac{\lvert\overrightarrow{OC}\rvert}{\lvert\overrightarrow{OA}\rvert}=\cdots=m$; for
   the negative-$m$ figure the ratio of lengths is $\lvert m\rvert$ — explain with $\lvert m\rvert$ and directions.
10. দ্রষ্টব্য on PDF 284 reads «$A$, $B$, $C$ সমরেখ হবে যদি এবং কেবল যদি $\overrightarrow{AC}$, $\overrightarrow{AB}$ এর সাংখ্য গুণিতক হয়».
11. In the position-vector figures on PDF 285 the labels $p$, $a$, $b$, $b-a$ are printed without underlines; the
    text uses $\underline{a}$, $\underline{b}$.
12. উদাহরণ ৪ (PDF 288) takes $\overrightarrow{AO}=\underline{a}$, $\overrightarrow{BO}=\underline{b}$,
    $\overrightarrow{OC}=\underline{c}$, $\overrightarrow{OD}=\underline{d}$ (note the mixed directions) and proves
    $\underline{a}=\underline{c}$, $\underline{b}=\underline{d}$.
13. Figures that the theory needs (all should be redrawn, most animated): equal/opposite vectors; triangle law;
    parallelogram law $OACB$; subtraction triangle + proof figure $AEFB$; commutative, associative, cancellation
    figures; scalar multiples on a line $A\ldots G$; distributive law ২ (two similar-triangle figures); position
    vectors $O$, $A$, $B$; উদাহরণ ২, ৩, ৪, ৫ figures. Exercise figures needed: অনুশীলনী ১২ প্রশ্ন ৪, ৭, ৮, ৯, ১০;
    নমুনা প্রশ্ন ৩-৪ (shared), ৫, ৬, ৭(খ), ৭(গ).
14. No illegible spots anywhere in PDF 276-291.
