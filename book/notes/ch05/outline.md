# অধ্যায় ৫ «এক চলকবিশিষ্ট সমীকরণ» (Equations in One Variable) — outline

PDF pages 98–115 (printed ৯৩–১১০). Printed page = PDF page − 5. Answer key: PDF 355 (see answers.md).
The chapter has NO theorems, corollaries or constructions; no section numbers are printed (headings are un-numbered).
Structure: theory A (linear) → অনুশীলনী ৫.১ → theory B (quadratic) → অনুশীলনী ৫.২ → নমুনা প্রশ্ন.

## (a) THEORY

### PDF 98 — chapter opening
- Chapter title, intro paragraph (what was learnt before; this chapter: একঘাত ও দ্বিঘাত সমীকরণ, অভেদ, বাস্তব সমস্যা).
- Learning outcomes (6 bullets): চলকের ধারণা; সমীকরণ ও অভেদের পার্থক্য; একঘাত সমীকরণের সমাধান; বাস্তবভিত্তিক সমস্যার একঘাত
  সমীকরণ গঠন ও সমাধান; দ্বিঘাত সমীকরণের সমাধান ও সমাধান সেট; বাস্তবভিত্তিক সমস্যার দ্বিঘাত সমীকরণ গঠন ও সমাধান.
- Heading **চলক (Variable)** (PDF 98–99):
  - $x+3=5$: unknown $x$ is the চলক. In $x+a=5$: solving for $x$ → $x$ চলক, $a$ ধ্রুবক; solving for $a$ ($a=5-x$) → $a$ চলক, $x$ ধ্রুবক.
  - Convention: unless told otherwise $x$ is the variable; last letters $x,y,z$ = চলক, first letters $a,b,c$ = ধ্রুবক.

### PDF 99
- Definition: **এক চলকবিশিষ্ট সমীকরণ** — an equation with only one unknown (book also says "বা সরল সমীকরণ").
  Examples printed: $x+3=5,\ x^2-5x+b=0,\ 2y^2+5y-3=0$ (the "$b$" is printed so; probably a misprint for $6$).
- Variable as a set element: $S=\{x: x\in R,\ 1\le x\le 10\}$ → a letter that stands for an element of a set is a চলক.
- Definition **সমীকরণের ঘাত**: highest power of the variable. ঘাত 1: $x+1=5,\ 2x-1=x+5,\ y+7=2y-3$ (একঘাত).
  ঘাত 2: $x^2+5x+6=0,\ y^2-y=12,\ 4x^2-2x=3-6x$ (দ্বিঘাত). ঘাত 3: $2x^3-x^2-4x+4=0$ (ত্রিঘাত).
- Heading **সমীকরণ ও অভেদ (Equation and Identity)**:
  - **সমীকরণ**: two polynomials on the two sides (or zero on one side, usually the right); degrees of the two sides may differ;
    number of values = highest degree; these values are the **মূল** (roots), they satisfy (সিদ্ধ) the equation; roots may be equal
    or unequal. Examples: $x^2-5x+6=0$ → roots $2,3$; $(x-3)^2=0$ → roots $3,3$.
  - **অভেদ**: two polynomials of the same degree; true for more values than the degree — in fact for all values.
    Example $(x+1)^2-(x-1)^2=4x$. Every algebraic formula is an identity: $(a+b)^2=a^2+2ab+b^2$, $(a-b)^2=a^2-2ab+b^2$,
    $a^2-b^2=(a+b)(a-b)$, $(a+b)^3=a^3+3a^2b+3ab^2+b^3$.
  - Not every equation is an identity; the sign $\equiv$ is used for identities; every identity is an equation, so $=$ is usually used.

### PDF 100
- Comparison table **সমীকরণ বনাম অভেদ** (5 rows each):
  1. two polynomials on two sides or zero on one side | two polynomials on the two sides
  2. degrees of the two sides may be unequal | degrees of both sides equal
  3. true for one or more values of the variable | true for all values of the base set (মূল সেট)
  4. number of values can equal the highest degree | true for all possible values
  5. not every equation is an identity | every algebraic identity is an equation
- **কাজ (PDF 100)** — 2 parts: ক) degree and number of roots of (১) $3x+1=5$, (২) $\dfrac{2y}{5}-\dfrac{y-1}{3}=\dfrac{3y}{2}$;
  খ) write three identities.
- Heading **একঘাত সমীকরণের সমাধান (Solving Linear Equations)**:
  - 4 rules: adding / subtracting the same number on both sides, multiplying / dividing both sides by the same NON-ZERO number.
  - In symbols: if $x=a$ and $c\neq 0$: (i) $x+c=a+c$ (ii) $x-c=a-c$ (iii) $xc=ac$ (iv) $\dfrac xc=\dfrac ac$.
  - **পক্ষান্তর বিধি**: $a=b+c \Rightarrow a-b=c$; $a+c=b \Rightarrow a=b-c$.

### PDF 101
- Remark: fractional terms with degree-1 numerators and constant denominators → still a linear equation.
- **উদাহরণ ১** — $\dfrac{5x}{7}-\dfrac45=\dfrac x5-\dfrac27$ → $x=1$ (linear, numeric fractions, পক্ষান্তর).
- Remark: equations that look quadratic / have the variable in a denominator reduce to $ax=b$ after simplification.
- **উদাহরণ ২** — $(y-1)(y+2)=(y+4)(y-2)$ → $y=6$ (products expand, $y^2$ cancels).
- **উদাহরণ ৩** (PDF 101–102) — solve and write the solution set: $\dfrac{6x+1}{15}-\dfrac{2x-4}{7x-1}=\dfrac{2x-1}{5}$ → $x=28$,
  $S=\{28\}$ (variable in denominator, আড়গুণন).

### PDF 102
- **উদাহরণ ৪** — $\dfrac1{x-3}+\dfrac1{x-4}=\dfrac1{x-2}+\dfrac1{x-5}$ → $x=\dfrac72$ (equal numerators $2x-7$, unequal denominators
  ⇒ numerator must be $0$ — the key idea to explain).
- **কাজ (PDF 102)** — 1 part: $(\sqrt5+1)x+4=4\sqrt5$ হলে দেখাও যে $x=6-2\sqrt5$ (rationalising the denominator).
- Heading **একঘাত সমীকরণের ব্যবহার**: method for word problems — take the unknown as a variable, form the equation from the
  given condition, solve.

### PDF 103
- **উদাহরণ ৫** — two-digit number: units digit 2 more than tens digit; reversed number = twice the number − 6 → $24$.
- **উদাহরণ ৬** — benches: 4 per bench → 3 benches empty; 3 per bench → 6 students standing → $60$ students
  (equation $\dfrac x4+3=\dfrac{x-6}{3}$).
- **উদাহরণ ৭** (PDF 103–104) — investment: $56000$ টাকা partly at $12\%$, rest at $10\%$, total yearly profit $6400$ → $40000$ at $12\%$.

### PDF 104
- **কাজ (PDF 104)** — "সমীকরণ গঠন করে সমাধান করো", 3 parts: ক) what number added to both numerator and denominator of
  $\dfrac35$ gives $\dfrac45$; খ) two consecutive natural numbers, difference of squares $151$; গ) $120$ coins of 1-taka and
  2-taka, total $180$ টাকা — how many of each.
- **অনুশীলনী ৫.১** starts (bottom of PDF 104).

### PDF 106 — second theory block
- Heading **এক চলকবিশিষ্ট দ্বিঘাত সমীকরণ (Quadratic Equations in One Variable)**:
  - Standard form $ax^2+bx+c=0$ ($a,b,c$ ধ্রুবক, $a\neq0$); left side a degree-2 polynomial, right side zero.
  - Motivating example WITH FIGURE (a rectangle, inside "12 বর্গ সে.মি.", bottom "$x$ সে.মি.", right side "$(x-1)$ সে.মি."):
    area $x(x-1)=12 \Rightarrow x^2-x-12=0$; one variable, highest power 2 → দ্বিঘাত সমীকরণ (definition).

### PDF 107
- Link to class 8 factorisation of $x^2+px+q$ and $ax^2+bx+c$; method = factorise the left side.
- **Zero-product property** of real numbers: $ab=0 \Rightarrow a=0$ বা $b=0$ (অথবা উভয়ই).
- **উদাহরণ ৮** — $(x+2)(x-3)=0$ → $x=-2$ অথবা $x=3$.
- **উদাহরণ ৯** — solution set of $y^2=\sqrt3\,y$ → $\{0,\sqrt3\}$ (do NOT divide by $y$).
- **উদাহরণ ১০** (PDF 107–108) — solve and write the solution set: $x-4=\dfrac{x-4}{x}$ → $\{1,4\}$ (common factor $(x-4)$ taken out, not cancelled).

### PDF 108
- **উদাহরণ ১১** — $\left(\dfrac{x+a}{x-a}\right)^2-5\left(\dfrac{x+a}{x-a}\right)+6=0$; substitution $y=\dfrac{x+a}{x-a}$,
  $y^2-5y+6=0$, $y=2,3$ → $x=3a$ অথবা $x=2a$.

### PDF 109
- **কাজ (PDF 109)** — 2 parts: ক) compare $x^2-1=0$ with $ax^2+bx+c=0$, write $a,b,c$; খ) "$(x-1)^2$ সমীকরণটির ঘাত কত? এর মূল
  কয়টি ও কী কী?" (printed without "$=0$" — misprint; treat as $(x-1)^2=0$).
- Heading **দ্বিঘাত সমীকরণের ব্যবহার**: real problems → form a quadratic equation from the condition → solve; reject roots
  that do not fit the problem.
- **উদাহরণ ১২** — proper fraction, denominator = numerator + 4; squared fraction has denominator = numerator + 40 → $\dfrac37$
  (the $x^2$ cancels; ends up linear).
- **উদাহরণ ১৩** (PDF 109–110) — garden $50$ মি. × $40$ মি. with a path of equal width inside all round; remaining area
  $1200$ বর্গমিটার → path $5$ মিটার ($x=40$ rejected). FIGURE on PDF 110: outer rectangle with inner rectangle, labels "50 মি.",
  "40 মি.", "$x$ মি.".

### PDF 110–111
- **উদাহরণ ১৪** — pens for $240$ টাকা; one more pen for the same money would make each pen $1$ টাকা cheaper → $15$ pens
  ($x=-16$ rejected).
- **কাজ (PDF 111)** — "সমীকরণ গঠন করে সমাধান করো", 2 parts: ক) a natural number whose square plus itself equals nine times
  the next natural number; খ) circle of radius $10$ সে.মি.; perpendicular from the centre to a chord is $2$ সে.মি. less than
  the half-chord; draw a rough figure and find the chord length.
- **উদাহরণ ১৫** (PDF 111–112) — creative-style, 3 parts: $x$ students, total marks $1950$; a new student with $34$ marks lowers
  the average by $1$. ক) the two averages in terms of $x$; খ) show $x^2+35x-1950=0$; গ) find $x$ and both averages
  → $x=30$, averages $65$ and $64$.
- **অনুশীলনী ৫.২** starts at the bottom of PDF 112.

## (b) EXERCISES

### অনুশীলনী ৫.১ — 24 questions, PDF 104–106

Instruction lines printed: "সমাধান করো (১ - ৮)", "সমাধান সেট নির্ণয় করো (৯ - ১৪)", "সমীকরণ গঠন করে সমাধান করো (১৫ - ২৪)".

| নং | type | description (exact statement) | sub-parts | PDF |
|---|---|---|---|---|
| ১ | short | $\dfrac{ay}{b}-\dfrac{by}{a}=a^2-b^2$ | 0 | 104 |
| ২ | short | $(z+1)(z-2)=(z-4)(z+2)$ | 0 | 104 |
| ৩ | short | $\dfrac{4}{2x+1}+\dfrac{9}{3x+2}=\dfrac{25}{5x+4}$ | 0 | 104 |
| ৪ | short | $\dfrac{1}{x+1}+\dfrac{1}{x+4}=\dfrac{1}{x+2}+\dfrac{1}{x+3}$ | 0 | 104 |
| ৫ | short | $\dfrac{a}{x-a}+\dfrac{b}{x-b}=\dfrac{a+b}{x-a-b}$ | 0 | 104 |
| ৬ | short | $\dfrac{x-a}{b}+\dfrac{x-b}{a}+\dfrac{x-3a-3b}{a+b}=0$ | 0 | 105 |
| ৭ | short | $\dfrac{x-a}{a^2-b^2}=\dfrac{x-b}{b^2-a^2}$ | 0 | 105 |
| ৮ | short | $(3+\sqrt3)z+2=5+3\sqrt3$ (surd coefficient) | 0 | 105 |
| ৯ | short (solution set) | $2x+\sqrt2=3x-4-3\sqrt2$ | 0 | 105 |
| ১০ | short (solution set) | $\dfrac{z-2}{z-1}=2-\dfrac{1}{z-1}$ (extraneous root → $\varnothing$) | 0 | 105 |
| ১১ | short (solution set) | $\dfrac1x+\dfrac1{x+1}=\dfrac2{x-1}$ | 0 | 105 |
| ১২ | short (solution set) | $\dfrac{m}{m-x}+\dfrac{n}{n-x}=\dfrac{m+n}{m+n-x}$ | 0 | 105 |
| ১৩ | short (solution set) | $\dfrac1{x+2}+\dfrac1{x+5}=\dfrac1{x+3}+\dfrac1{x+4}$ | 0 | 105 |
| ১৪ | short (solution set) | $\dfrac{2t-6}{9}+\dfrac{15-2t}{12-5t}=\dfrac{4t-15}{18}$ | 0 | 105 |
| ১৫ | word problem | one number is $\frac25$ of another, sum $98$ | 0 | 105 |
| ১৬ | word problem | proper fraction, numerator/denominator differ by $1$; $-2$ / $+2$ gives $\frac16$ | 0 | 105 |
| ১৭ | word problem | two-digit number, digit sum $9$, reversed is $45$ less | 0 | 105 |
| ১৮ | proof (দেখাও যে) | tens digit twice the units digit ⇒ number $=7\times$ digit sum | 0 | 105 |
| ১৯ | word problem | $5600$ টাকা, $5\%$ and $4\%$ profit, total $256$ | 0 | 105 |
| ২০ | word problem | benches: 6 per bench → 2 empty; 5 per bench → 6 standing; find benches | 0 | 105 |
| ২১ | word problem | launch, $47$ passengers, cabin fare double deck fare $30$, total $1680$ | 0 | 106 |
| ২২ | word problem | $120$ coins of 25 and 50 paisa, total $35$ টাকা | 0 | 106 |
| ২৩ | word problem | car: $60$ and $40$ কি.মি./ঘণ্টা, $240$ কি.মি. in $5$ hours | 0 | 106 |
| ২৪ | word problem | Sajal (rickshaw 6) and Kajal (walking 4), $12$ কি.মি., 30-min rest, meeting point | 0 | 106 |

Full statements of the word problems (for cross-checking the writer's transcription):
- ১৫. একটি সংখ্যা অপর একটি সংখ্যার $\frac25$ গুণ। সংখ্যা দুইটির সমষ্টি $98$ হলে, সংখ্যা দুইটি নির্ণয় করো।
- ১৬. একটি প্রকৃত ভগ্নাংশের লব ও হরের অন্তর $1$; লব থেকে $2$ বিয়োগ ও হরের সাথে $2$ যোগ করলে যে ভগ্নাংশ পাওয়া যাবে তা $\frac16$ এর সমান। ভগ্নাংশটি নির্ণয় করো।
- ১৭. দুই অঙ্কবিশিষ্ট একটি সংখ্যার অঙ্কদ্বয়ের সমষ্টি $9$; অঙ্ক দুইটি স্থান বিনিময় করলে যে সংখ্যা পাওয়া যাবে তা প্রদত্ত সংখ্যা হতে $45$ কম হবে। সংখ্যাটি কত?
- ১৮. দুই অঙ্কবিশিষ্ট একটি সংখ্যার দশক স্থানীয় অঙ্ক একক স্থানীয় অঙ্কের দ্বিগুণ। দেখাও যে, সংখ্যাটি অঙ্কদ্বয়ের সমষ্টির সাতগুণ।
- ১৯. একজন ক্ষুদ্র ব্যবসায়ী $5600$ টাকা বিনিয়োগ করে এক বছর পর কিছু টাকার উপর $5\%$ এবং অবশিষ্ট টাকার উপর $4\%$ লাভ করলেন। মোট $256$ টাকা লাভ করলে, তিনি কত টাকার উপর $5\%$ লাভ করলেন?
- ২০. একটি বালিকা বিদ্যালয়ের একটি শ্রেণিকক্ষে প্রতিবেঞ্চে $6$ জন করে ছাত্রী বসালে $2$টি বেঞ্চ খালি থাকে। কিন্তু প্রতি বেঞ্চে $5$ জন করে ছাত্রী বসালে $6$ জন ছাত্রীকে দাঁড়িয়ে থাকতে হয়। ঐ শ্রেণির বেঞ্চের সংখ্যা নির্ণয় করো।
- ২১. একটি লঞ্চে যাত্রী সংখ্যা $47$। মাথাপিছু কেবিনের ভাড়া ডেকের ভাড়ার দ্বিগুণ। ডেকের ভাড়া মাথাপিছু $30$ টাকা এবং মোট ভাড়া প্রাপ্তি $1680$ টাকা হলে, কেবিনের যাত্রী সংখ্যা কত?
- ২২. মোট $120$টি পঁচিশ পয়সার মুদ্রা ও পঞ্চাশ পয়সার মুদ্রায় মোট $35$ টাকা হলে, কোন প্রকারের মুদ্রার সংখ্যা কয়টি?
- ২৩. একটি গাড়ি ঘণ্টায় $60$ কি.মি. বেগে কিছু পথ এবং ঘণ্টায় $40$ কি.মি. বেগে অবশিষ্ট পথ অতিক্রম করলো। গাড়িটি মোট $5$ ঘণ্টায় $240$ কি.মি. পথ অতিক্রম করলে, ঘণ্টায় $60$ কি.মি. বেগে কতদূর গিয়েছে?
- ২৪. ঢাকার নিউমার্কেট থেকে গাবতলীর দূরত্ব $12$ কি.মি.। সজল নিউমার্কেট থেকে রিক্সায় ঘণ্টায় $6$ কি.মি. বেগে এবং কাজল একই স্থান থেকে পায়ে হেঁটে ঘণ্টায় $4$ কি.মি. বেগে গাবতলীর দিকে রওনা হলো। সজল গাবতলী পৌঁছে সেখানে $30$ মিনিট বিশ্রাম নিয়ে আবার নিউমার্কেটের দিকে একই বেগে রওনা হলো। তারা নিউমার্কেট থেকে কতদূরে মিলিত হবে?

### অনুশীলনী ৫.২ — 26 questions, PDF 112–114

Instruction lines printed: (১–৫ are MCQ, no instruction line), "সমাধান করো (৬ - ১২)", "সমাধান সেট নির্ণয় করো (১৩ - ১৭)",
"সমীকরণ গঠন করে সমাধান করো (১৮ - ২৬)".

| নং | type | description (exact statement) | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | $x$ কে চলক ধরে $a^2x+b=0$ সমীকরণটির ঘাত নিচের কোনটি? ক) $3$ খ) $2$ গ) $1$ ঘ) $0$ | 4 options | 112 |
| ২ | MCQ | নিচের কোনটি অভেদ? ক) $(x+1)^2+(x-1)^2=4x$ খ) $(x+1)^2+(x-1)^2=2(x^2+1)$ গ) $(a+b)^2+(a-b)^2=2ab$ ঘ) $(a-b)^2=a^2+2ab+b^2$ | 4 options | 112 |
| ৩ | MCQ | $x^2-x-12=0$ সমীকরণের মূলদ্বয় নিচের কোনটি? ক) $3,4$ খ) $3,-4$ গ) $-3,4$ ঘ) $-3,-4$ | 4 options | 113 |
| ৪ | MCQ | $3x^2-x+5=0$ সমীকরণে $x$ এর সহগ কত? ক) $3$ খ) $2$ গ) $1$ ঘ) $-1$ | 4 options | 113 |
| ৫ | MCQ | $x^2-(a+b)x+ab=0$ সমীকরণের সমাধান সেট নিচের কোনটি? ক) $\{a,b\}$ খ) $\{a,-b\}$ গ) $\{-a,b\}$ ঘ) $\{-a,-b\}$ | 4 options | 113 |
| ৬ | short | $(y+5)(y-5)=24$ | 0 | 113 |
| ৭ | short | $(\sqrt2x+3)(\sqrt3x-2)=0$ | 0 | 113 |
| ৮ | short | $2(z^2-9)+9z=0$ | 0 | 113 |
| ৯ | short | $\dfrac{3}{2z+1}+\dfrac{4}{5z-1}=2$ | 0 | 113 |
| ১০ | short | $\dfrac{x-2}{x+2}+\dfrac{6(x-2)}{x-6}=1$ | 0 | 113 |
| ১১ | short | $\dfrac xa+\dfrac ax=\dfrac xb+\dfrac bx$ | 0 | 113 |
| ১২ | short | $\dfrac{x-a}{x-b}+\dfrac{x-b}{x-a}=\dfrac ab+\dfrac ba$ | 0 | 113 |
| ১৩ | short (solution set) | $\dfrac3x+\dfrac4{x+1}=2$ | 0 | 113 |
| ১৪ | short (solution set) | $\dfrac{x+7}{x+1}+\dfrac{2x+6}{2x+1}=5$ | 0 | 113 |
| ১৫ | short (solution set) | $\dfrac1x+\dfrac1a+\dfrac1b=\dfrac1{x+a+b}$ | 0 | 113 |
| ১৬ | short (solution set) | $x+\dfrac1x=2$ (repeated root) | 0 | 113 |
| ১৭ | short (solution set) | $\dfrac{(x+1)^3-(x-1)^3}{(x+1)^2-(x-1)^2}=2$ | 0 | 113 |
| ১৮ | word problem | two-digit number, digit sum $15$, digit product $56$ | 0 | 113 |
| ১৯ | word problem | floor area $192$; length $-4$, width $+4$, area unchanged | 0 | 114 |
| ২০ | word problem | right triangle, hypotenuse $15$, legs differ by $3$ | 0 | 114 |
| ২১ | word problem | triangle base $=2\times$height $+6$, area $810$ | 0 | 114 |
| ২২ | word problem | each pays as many টাকা as number of classmates, total $420$ | 0 | 114 |
| ২৩ | word problem | each pays (number of students $+30$) paisa, total $70$ টাকা | 0 | 114 |
| ২৪ | creative (ক-খ-গ) | two scenarios: digit problem; $6400$ টাকা at $8\%$ / $9\%$ for 2 years | 3 | 114 |
| ২৫ | word problem | ages of Nabil and Shuvo, sum $63$ later | 0 | 114 |
| ২৬ | word problem | bus queue: people in front / behind Sohag | 0 | 114 |

Full statements of ১৮–২৬:
- ১৮. দুই অঙ্কবিশিষ্ট কোনো সংখ্যার অঙ্কদ্বয়ের সমষ্টি $15$ এবং এদের গুণফল $56$; সংখ্যাটি কত?
- ১৯. একটি আয়তাকার ঘরের মেঝের ক্ষেত্রফল $192$ বর্গমিটার। মেঝের দৈর্ঘ্য $4$ মিটার কমালে ও প্রস্থ $4$ মিটার বাড়ালে ক্ষেত্রফল অপরিবর্তিত থাকে। মেঝের দৈর্ঘ্য ও প্রস্থ নির্ণয় করো।
- ২০. একটি সমকোণী ত্রিভুজের অতিভুজের দৈর্ঘ্য $15$ সে.মি. ও অপর বাহুদ্বয়ের দৈর্ঘ্যের অন্তর $3$ সে.মি.। ঐ বাহুদ্বয়ের দৈর্ঘ্য নির্ণয় করো।
- ২১. একটি ত্রিভুজের ভূমি তার উচ্চতার দ্বিগুণ অপেক্ষা $6$ সে.মি. বেশি। ত্রিভুজ ক্ষেত্রটির ক্ষেত্রফল $810$ বর্গ সে.মি. হলে, এর উচ্চতা কত?
- ২২. একটি শ্রেণিতে যতজন ছাত্র-ছাত্রী পড়ে প্রত্যেকে তার সহপাঠীর সংখ্যার সমান টাকা চাঁদা দেওয়ায় মোট $420$ টাকা চাঁদা উঠল। ঐ শ্রেণির ছাত্র-ছাত্রীর সংখ্যা কত এবং প্রত্যেকে কত টাকা করে চাঁদা দিল?
- ২৩. একটি শ্রেণিতে যতজন ছাত্র-ছাত্রী পড়ে, প্রত্যেকে তত পয়সার চেয়ে আরও $30$ পয়সা বেশি করে চাঁদা দেওয়াতে মোট $70$ টাকা উঠল। ঐ শ্রেণির ছাত্র-ছাত্রীর সংখ্যা কত?
- ২৪. দৃশ্যকল্প ১: দুই অঙ্কবিশিষ্ট একটি সংখ্যার অঙ্কদ্বয়ের সমষ্টি $7$; অঙ্কদ্বয়ের স্থান বিনিময় করলে যে সংখ্যা পাওয়া যায় তা প্রদত্ত সংখ্যা থেকে $9$ বেশি।
  দৃশ্যকল্প ২: করিম সাহেব $6400$ টাকার কিছু টাকা বিনিয়োগ করেন বার্ষিক $8\%$ মুনাফায় এবং বার্ষিক $9\%$ মুনাফায় অবশিষ্ট টাকা বিনিয়োগ করেন। $2$ বছর পরে তিনি $1092$ টাকা মুনাফা পান।
  ক) সমাধান সেট নির্ণয় করো: $\dfrac3x+\dfrac4{x+1}=2$  খ) দুই অঙ্কবিশিষ্ট সংখ্যাটি নির্ণয় করো।  গ) বার্ষিক $8\%$ ও $9\%$ মুনাফায় বিনিয়োগ করা মূলধনের অনুপাত নির্ণয় করো।
- ২৫. নাবিলের বয়স যখন শুভর বর্তমান বয়সের সমান ছিল তখন শুভর যে বয়স ছিল নাবিলের বর্তমান বয়স তার দ্বিগুণ। শুভর বয়স যখন নাবিলের বর্তমান বয়সের সমান হবে তখন তাদের দুইজনের বয়সের যোগফল $63$ হলে প্রত্যেকের বর্তমান বয়স কত?
- ২৬. বাসে ওঠার লাইনে সোহাগের পিছনে যতজন দাঁড়িয়ে আছে সামনে তার থেকে দুইজন বেশি দাঁড়িয়ে আছে। তার পিছনে যতজন দাঁড়িয়ে আছে সম্পূর্ণ লাইনে তার তিনগুণ যাত্রী। লাইনে কতজন যাত্রী দাঁড়িয়ে আছে?

### নমুনা প্রশ্ন — 6 questions, PDF 114–115 (printed heading is just "নমুনা প্রশ্ন"; numbering restarts at ১; no answer key)

Sub-headings printed: "বহুনির্বাচনি প্রশ্ন" (১–৪), "সৃজনশীল প্রশ্ন" (৫), "সংক্ষিপ্ত-উত্তর প্রশ্ন" (৬).

| নং | type | description (exact statement) | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | $(x-4)^2=0$ সমীকরণের মূল কয়টি? ক) $1$ টি খ) $2$ টি গ) $3$ টি ঘ) $4$ টি | 4 options | 114 |
| ২ | MCQ (multiple-statement) | দুইটি বীজগাণিতিক রাশি $x$ ও $y$ এর গুণফল $xy=0$ হলে — (i) $x=0$ অথবা $y=0$ (ii) $x=0$, যখন $y\neq0$ (iii) $y=0$, যখন $x\neq0$। নিচের কোনটি সঠিক? ক) i ও ii খ) i ও iii গ) ii ও iii ঘ) i, ii ও iii | 3 statements, 4 options | 115 |
| ৩ | MCQ (shared stem) | stem: দুই অঙ্কবিশিষ্ট একটি সংখ্যার দশক স্থানীয় অঙ্ক একক স্থানীয় অঙ্কের দ্বিগুণ। সংখ্যাটির একক স্থানীয় অঙ্ক $x$। (for ৩ ও ৪) — সংখ্যাটি কত? ক) $2x$ খ) $3x$ গ) $12x$ ঘ) $21x$ | 4 options | 115 |
| ৪ | MCQ (shared stem) | অঙ্কদ্বয় স্থান বিনিময় করলে সংখ্যাটি কত হবে? ক) $3x$ খ) $4x$ গ) $12x$ ঘ) $21x$ | 4 options | 115 |
| ৫ | creative (ক-খ-গ) | land area $192$, length $-4$/width $+4$; circle of diameter $20$ সে.মি., chord | 3 | 115 |
| ৬ | short (ক-খ-গ, three independent items) | fraction equation; integer problem; digit problem | 3 | 115 |

Full statements:
- ৫. একটি জমির ক্ষেত্রফল $192$ বর্গমিটার। জমিটির দৈর্ঘ্য $4$ মিটার কমালে এবং প্রস্থ $4$ মিটার বাড়ালে ক্ষেত্রফল অপরিবর্তিত থাকে। আবার জমিটির মাঝখানে $20$ সে.মি. ব্যাস বিশিষ্ট একটি বৃত্ত আঁকা হলো। বৃত্তটির কেন্দ্র থেকে একটি জ্যা এর উপর অঙ্কিত লম্ব ঐ জ্যা এর অর্ধেকের চেয়ে $2$ সে.মি. কম।
  ক) সমাধান করো: $\dfrac{3x}{2}-\dfrac53=\dfrac{2x}{3}$।  খ) জমিটির পরিসীমা নির্ণয় করো।  গ) বৃত্তটির জ্যা এর দৈর্ঘ্য নির্ণয় করো।
- ৬. ক) সমাধান করো: $\dfrac1{x+1}+\dfrac1{x+2}=\dfrac2{x+3}$।
  খ) একটি ধনাত্মক পূর্ণসংখ্যা অপর একটি ধনাত্মক পূর্ণ সংখ্যার $\dfrac25$ অংশ থেকে $3$ বেশি হলে, সংখ্যাটি নির্ণয় করো।
  গ) দুই অঙ্কবিশিষ্ট কোনো সংখ্যার অঙ্কদ্বয়ের সমষ্টি $7$ এবং গুণফল $10$ হলে, সংখ্যাটি নির্ণয় করো।

## Notes / oddities for writers

1. PDF 99: example list for "এক চলকবিশিষ্ট সমীকরণ" prints $x^2-5x+b=0$ — almost certainly a misprint for $x^2-5x+6=0$
   (with $b$ a constant it is still a one-variable equation, so no harm; do not copy the oddity, use your own examples).
   The same sentence calls every one-variable equation a "সরল সমীকরণ" although two of its examples are quadratic — explain
   carefully: one variable ≠ degree one.
2. PDF 109 কাজ খ): "$(x-1)^2$ সমীকরণটির ঘাত কত?" — "$=0$" is missing in print; solve it as $(x-1)^2=0$ and say so in one line.
3. Key vs. correct answer, অনুশীলনী ৫.২ প্রশ্ন ১১: key gives $\sqrt{ab}$ only; full answer $x=\pm\sqrt{ab}$ (see answers.md).
4. অনুশীলনী ৫.২ প্রশ্ন ২৪(ক) repeats প্রশ্ন ১৩ verbatim ($\frac3x+\frac4{x+1}=2$). প্রশ্ন ২৪(গ): profit is for $2$ years (simple):
   $2\left(\frac{8x}{100}+\frac{9(6400-x)}{100}\right)=1092$ → $3000$ and $3400$ → $15:17$.
5. নমুনা প্রশ্ন ৬(খ) is ill-posed as printed: "one positive integer is 3 more than $\frac25$ of ANOTHER positive integer" has
   infinitely many solutions ($x=\frac{2y}{5}+3$: $(y,x)=(5,5),(10,7),(15,9),\ldots$). The intended reading is very probably
   "a positive integer is 3 more than $\frac25$ of itself": $x=\frac{2x}{5}+3 \Rightarrow x=5$ (and $y=5$ gives $x=5$ too).
   Writer: solve with the intended reading, and state the ambiguity in one honest line.
6. নমুনা প্রশ্ন ৫: the land is in metres, the circle in centimetres — parts (খ) and (গ) are independent. (খ) reuses the data of
   অনুশীলনী ৫.২ প্রশ্ন ১৯; (গ) is the same as the কাজ (খ) on PDF 111 (radius $10$ সে.মি.).
7. নমুনা প্রশ্ন ২: statements (ii) and (iii) are both true consequences of $xy=0$, so all three hold → (ঘ).
8. Figures in the textbook: only two — the rectangle on PDF 106 ($x$ by $x-1$, area $12$) and the garden-with-path on PDF 110
   (উদাহরণ ১৩). No exercise question depends on a printed figure. Good places for the writer's own figures/animations:
   balance-scale picture of an equation, পক্ষান্তর, zero-product rule, garden path (উদাহরণ ১৩), chord/perpendicular
   (কাজ PDF 111 খ, নমুনা ৫ গ), right triangle (৫.২ প্রশ্ন ২০), floor rectangle (৫.২ প্রশ্ন ১৯), meeting-point timeline (৫.১ প্রশ্ন ২৪),
   bus queue (৫.২ প্রশ্ন ২৬), age timeline (৫.২ প্রশ্ন ২৫).
9. Domain restrictions matter and should be stated in solutions: ৫.১ প্রশ্ন ১০ ($z\neq1$ → $\varnothing$); denominators in
   ৫.১ প্রশ্ন ৩–৫, ১১–১৪ and ৫.২ প্রশ্ন ৯–১৭; rejected negative roots in the word problems (৫.২ প্রশ্ন ১৯–২৩).
10. The "নমুনা প্রশ্ন" heading does not start with "অনুশীলনী", so the build would not style/index it as an exercise; the plan
    names that part "অনুশীলনী ৫ (নমুনা প্রশ্ন)" (it mixes linear and quadratic items of the whole chapter) — the printed
    heading is only "নমুনা প্রশ্ন". Its questions ১–৬ are NOT questions ১–৬ of অনুশীলনী ৫.২.
