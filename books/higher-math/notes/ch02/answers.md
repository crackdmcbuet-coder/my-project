# অধ্যায় ২ «বীজগাণিতিক রাশি» — পাঠ্যবইয়ে ছাপা উত্তর (answer key transcription)

## A. What the textbook prints

**The textbook prints NO answers for this chapter.**

- The book has no collected উত্তরমালা (PDF pp 338-342 are an appendix, not a key).
- অনুশীলনী ২ (PDF pp 65-66, questions 1-8) — no answers are printed beside or after the questions.
- নমুনা প্রশ্ন (PDF pp 66-67, questions 1-7: বহুনির্বাচনি 1-4, সৃজনশীল 5-6, সংক্ষিপ্ত-উত্তর 7) — no answers printed, the MCQs
  have no marked option.
- The কাজ boxes (PDF pp 45, 52-53, 54, 58, 60, 65) have no printed answers either.

So **every** question below has NO entry in any key: অনুশীলনী ২ → 1, 2(ক-ছ), 3, 4, 5(ক-গ), 6(ক-ঙ), 7(ক-গ), 8(ক-গ);
নমুনা প্রশ্ন → 1, 2, 3, 4, 5(ক-গ), 6(ক-গ), 7(ক-গ). Nothing was illegible ([?] not needed anywhere).

The only "printed results" in the chapter are those of the worked examples (উদাহরণ ১-২৯); they are listed in outline.md.

## B. UNOFFICIAL reference values (NOT from the textbook)

Computed by the mapping agent with sympy (script: /tmp/claude-0/s/518729737290/scratchpad/work-hmath/ch02/py/chk.py).
They are only a cross-check target. Each writer must still derive every result step by step and verify it independently.

### অনুশীলনী ২

| Q | result |
|---|---|
| 1 | proof (uses $P(x)=x^5P(1/x)$; $r\neq 0$ because $P(0)=a\neq 0$) |
| 2 ক | $(x+1)^2(x+2)(x+3)$ |
| 2 খ | $(x+1)(x^2+x+1)$ |
| 2 গ | $(x+y+z)(xy+yz+zx)$ |
| 2 ঘ | $(x-y)(y-z)(x-z) = -(x-y)(y-z)(z-x)$ |
| 2 ঙ | $-(a-b)(b-c)(c-a)(a+b)(b+c)(c+a)$ |
| 2 চ | $(3x+4y-2)(5x-6y+3)$ |
| 2 ছ | $(3x+4y-2z)(5x-6y+3z)$ |
| 3 | proof (put $x=\frac1a$ etc.; $x^3+y^3+z^3-3xyz=0$) |
| 4 | proof (identity holds; difference expands to $0$) |
| 5 ক | $0$ |
| 5 খ | $\dfrac{x}{(x-a)(x-b)(x-c)}$ |
| 5 গ | $\dfrac{1}{x-1}$ |
| 6 ক | $\dfrac{2}{x}+\dfrac{3}{x+2}$ |
| 6 খ | $\dfrac{6}{x-4}-\dfrac{5}{x-3}$ |
| 6 গ | $\dfrac{1}{x}-\dfrac{2}{x-2}+\dfrac{2}{x+3}$ |
| 6 ঘ | $-\dfrac{2}{5(x+1)}+\dfrac{7x-27}{5(x^2+4)}$ |
| 6 ঙ | $\dfrac{1}{25(2x+1)}+\dfrac{12}{25(x+3)}-\dfrac{9}{5(x+3)^2}$ |
| 7 ক | proof |
| 7 খ | $F=(x+y+z)(x^2+y^2+z^2-xy-yz-zx)$; then proof |
| 7 গ | proof ($F(x,y,z)=4F(a,b,c)$, same identity as Q4) |
| 8 ক | $P(x)=4x^4+12x^3+7x^2-3x-a$, মুখ্যসহগ $4$ |
| 8 খ | $a=2$ |
| 8 গ | with $a=2$: $P(x)=(x+1)(x+2)(2x-1)(2x+1)$, $Q(x)=(x+2)(6x^2-11x+13)$; common factor $(x+2)$ |

### নমুনা প্রশ্ন

| Q | result |
|---|---|
| 1 | ক ($a+b+c$) |
| 2 | ঘ ($i$, $ii$, $iii$ all true; $P(1,-2,1)=1-8+1+6=0$) |
| 3 | ঘ ($x-1$; $P(x)=(x-1)(x^2+x+1)(x^2-x+1)$) |
| 4 | ক ($-63$) |
| 5 ক | $P(a,b,c)$ is both চক্রক্রমিক and প্রতিসম |
| 5 খ | proof (cf. অনুশীলনী ২ Q3) |
| 5 গ | proof ($(a+b+c)(ab+bc+ca)-abc=(a+b)(b+c)(c+a)=0$) |
| 6 ক | degree of quotient $=4-3=1$ |
| 6 খ | $b=15$ |
| 6 গ | $Q(x)=(x+1)(x+2)(2x-1)(2x+1)$; $\dfrac{8x^2-2}{Q(x)}=\dfrac{2}{(x+1)(x+2)}=\dfrac{2}{x+1}-\dfrac{2}{x+2}$ |
| 7 ক | proof ($P(2)=4-a=0$) |
| 7 খ | $(a+1)(a+2)(2a-1)(2a+1)$ |
| 7 গ | $1$ |

### কাজ boxes

- p45 ঘ: $P(5)=53$, $P(6)=75$, $P(\tfrac12)=\tfrac72$.
- p52 ক ($P(x)=2x^4-6x^3+5x-2$): remainders $-1,\ -8,\ 68,\ 307,\ -\tfrac18,\ -\tfrac{29}{8}$ for (১)-(৬).
- p52 খ: $28,\ -9,\ -64,\ 19$.
- p53 ঘ: $a=-18$. চ: remainder $2$.
- p53 জ: (১) $(x+1)(x-2)(x+3)$ (২) $(x-1)(x+2)(x+3)$ (৩) $(a+1)(a+2)(a-4)$ (৪) $(x+1)(x^3+2x^2+3x+5)$
  (the cubic has no rational root) (৫) $-(x-2y-2)(2x+3y-4)=(x-2y-2)(-2x-3y+4)$.
- p58 ক: (১) $(a-b)(b-c)(c-a)$ (২) $-(a-b)(b-c)(c-a)$ (৩) $(a-b)(b-c)(c-a)(a+b+c)$ (৪) $-(a-b)(b-c)(c-a)(a+b+c)$
  (৫) $-(a-b)(b-c)(c-a)(a^2+b^2+c^2+ab+bc+ca)$ (৬) $(a-b)(b-c)(c-a)(ab+bc+ca)$
  (৭) $-(x-y)(y-z)(z-x)(x+y)(y+z)(z+x)$ (৮) $-(a-b)(b-c)(c-a)(a+b+c)$ (same expression as উদাহরণ ১৬).
- p60: ক $0$, খ $a+b+c$, গ $d$, ঘ $a+b+c+1$, ঙ $2$.
- p65: ক $-\dfrac{1}{6x}+\dfrac{7}{10(x-2)}+\dfrac{7}{15(x+3)}$; খ $\dfrac{1}{6(x-1)}-\dfrac{1}{6(x+1)}+\dfrac{2}{3(x^2+2)}$;
  গ $\dfrac{2x}{x^2+2}-\dfrac{x}{x^2+1}$; ঘ $-\dfrac{4}{x-1}-\dfrac{3}{(x-1)^2}-\dfrac{1}{(x-1)^3}+\dfrac{4}{x-2}$;
  ঙ $\dfrac{1}{3(1-x)}+\dfrac{x+2}{3(x^2+x+1)}$; চ $-\dfrac{1}{2(x+1)}+\dfrac{x-1}{2(x^2+1)}+\dfrac{x+1}{(x^2+1)^2}$.
