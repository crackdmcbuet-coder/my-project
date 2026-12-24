# অধ্যায় ১ «বাস্তব সংখ্যা (Real Numbers)» — outline

PDF pages 6–25 (printed ১–২০; printed = PDF − 5). Theory: PDF 6–23. Exercise «অনুশীলনী-১»: PDF 23–25. «নমুনা প্রশ্ন»: PDF 25.
Answer key: PDF 350 only (see answers.md). The chapter has **no উপপাদ্য / অনুসিদ্ধান্ত / সম্পাদ্য numbering and no geometric figures**; the only
diagram is the classification tree on PDF 8. Many "figures" are long-division layouts (PDF 11, 12, 22, 23) and column additions (PDF 17–19).

Notation: `a.b\dot{c}d\dot{e}` = recurring dots exactly as printed (checked at 200–500 dpi).

---

## (a) THEORY

### Chapter opening — PDF 6 (printed ১)
- Title «অধ্যায় ১ বাস্তব সংখ্যা (Real Numbers)»; two paragraphs of history of numbers (Aristotle/Egypt, Indian zero and place value,
  Arab/Muslim mathematicians and decimal fractions, irrationals as square roots, Greek √2, 19th-century formalisation).
- Learning goals (৮ bullets): classify real numbers; express reals as decimals and find approximate values; classify decimal fractions;
  explain recurring decimals and convert fractions to recurring decimals; convert recurring decimals to common fractions;
  explain non-terminating non-recurring decimals; explain similar/dissimilar recurring decimals; add, subtract, multiply, divide
  recurring decimals and solve related problems.

### Section «বাস্তব সংখ্যার শ্রেণিবিন্যাস (Classification of Real Numbers)» — PDF 7–8
Definitions (each a bold run-in heading):
| # | item | content | PDF |
|---|---|---|---|
| D1 | স্বাভাবিক সংখ্যা (Natural Number) | $1,2,3,4,\ldots$ = ধনাত্মক অখণ্ড সংখ্যা; মৌলিক $2,3,5,7,\ldots$; যৌগিক $4,6,8,9,\ldots$; সহমৌলিক = গ.সা.গু. $1$ (e.g. $6$ ও $35$) | 7 |
| D2 | পূর্ণসংখ্যা (Integer) | $\ldots,-3,-2,-1,0,1,2,3,\ldots$ | 7 |
| D3 | ভগ্নাংশ সংখ্যা (Fractional Number) | $\frac pq$ with $q\neq0$, $q\neq1$, $q$ does not divide $p$; examples $\frac12,\frac32,\frac{-5}{3},\frac46$; প্রকৃত ($p<q$): $\frac12,\frac13,\frac23,\frac14$; অপ্রকৃত ($p>q$): $\frac32,\frac43,\frac53,\frac54$ | 7 |
| D4 | মূলদ সংখ্যা (Rational Number) | $\frac pq$, $p,q$ integers, $q\neq0$; $\frac31=3$, $\frac{11}{2}=5.5$, $\frac53=1.666\ldots$; can be written as ratio of two coprime numbers; all integers and fractions are rational | 7 |
| D5 | অমূলদ সংখ্যা (Irrational Number) | cannot be written as $\frac pq$; square root of any non-perfect-square natural number (or its fraction): $\sqrt2=1.414213\ldots$, $\sqrt3=1.732\ldots$, $\frac{\sqrt5}{2}=1.118\ldots$ | 7 |
| D6 | দশমিক ভগ্নাংশ সংখ্যা (Decimal Fractional Number) | rationals/irrationals written with decimals: $3=3.0$, $\frac52=2.5$, $\frac{10}{3}=3.3333\ldots$, $\sqrt3=1.732\ldots$; সসীম ($0.52$, $3.4152$) / অসীম ($\frac43=1.333\ldots$, $\sqrt5=2.2360679\ldots$); অসীম আবৃত্ত ($\frac{122}{99}=1.2323\ldots$, $5.1\dot65\dot4$) / অসীম অনাবৃত্ত ($0.523050056\ldots$, $2.12340314\ldots$) | 7–8 |
| D7 | বাস্তব সংখ্যা (Real Number) | all rationals and irrationals; list: $0,\pm1,\pm2,\pm3,\ldots$; $\pm\frac12,\pm\frac32,\pm\frac43,\ldots$; $\sqrt2,\sqrt3,\sqrt5,\sqrt7,\ldots$; $1.23,\ 0.415,\ 1.3333\ldots,\ 0.\dot6\dot2,\ 4.120345061\ldots$ | 8 |
| D8 | ধনাত্মক সংখ্যা (Positive Number) | reals greater than $0$ | 8 |
| D9 | ঋণাত্মক সংখ্যা (Negative Number) | reals less than $0$ | 8 |
| D10 | অঋণাত্মক সংখ্যা (Non-negative Number) | $0$ and all positives: $0,\ 3,\ \frac12,\ 0.612,\ 1.\dot3,\ 2.120345\ldots$ | 8 |
- **Diagram (PDF 8): classification tree** — বাস্তব সংখ্যা → {মূলদ, অমূলদ}; মূলদ → {পূর্ণসংখ্যা, ভগ্নাংশ}; পূর্ণসংখ্যা → {ধনাত্মক, 0, ঋণাত্মক};
  ধনাত্মক → {মৌলিক, 1, যৌগিক}; ভগ্নাংশ → {সাধারণ, দশমিক}; সাধারণ → {প্রকৃত, অপ্রকৃত ↔ মিশ্র}; দশমিক → {সসীম, অসীম আবৃত্ত};
  অমূলদ → {অসীম অনাবৃত্ত দশমিক}.
- **কাজ (PDF 8):** show the position in the classification of $\frac34,\ 5,\ -7,\ \sqrt{13},\ 0,\ 1,\ \frac97,\ 12,\ 2\frac45,\ 1.1234,\ 0.3\dot2\dot3$ (11 numbers; last one has dots on the 2 and the final 3).

### Example, basic laws, irrationality proof — PDF 9–10
- **উদাহরণ ১ (PDF 9):** find two irrational numbers between $\sqrt3$ and $4$ (answer $a=\sqrt3+1$, $b=\sqrt3+2$; মন্তব্য: infinitely many exist).
- **বাস্তব সংখ্যার যোগ ও গুণন প্রক্রিয়ার মৌলিক বিধি (PDF 9)** — rules ১–৬:
  1. closure: $a+b$ and $ab$ are real
  2. commutative: $a+b=b+a$, $ab=ba$
  3. associative: $(a+b)+c=a+(b+c)$, $(ab)c=a(bc)$
  4. identities: only two reals $0$ and $1$ with $0\neq1$, $a+0=0+a=a$, $a\cdot1=1\cdot a=a$
  5. inverses: $a+(-a)=0$; $a\neq0\Rightarrow a\cdot\frac1a=1$
  6. distributive: $a(b+c)=ab+ac$
- **বাস্তব সংখ্যার অসমতা সংক্রান্ত বিধি (PDF 9)** — rules ৭–৯ (numbering continues):
  7. trichotomy: $a<b$ or $a=b$ or $a>b$
  8. $a<b\Rightarrow a+c<b+c$
  9. $a<b$: (i) $ac<bc$ when $c>0$, (ii) $ac>bc$ when $c<0$
- **প্রতিজ্ঞা: $\sqrt2$ একটি অমূলদ সংখ্যা (PDF 9–10)** — proof by contradiction: assume $\sqrt2=\frac pq$, $p,q$ coprime naturals, $q>1$;
  square: $2=\frac{p^2}{q^2}$, so $2q=\frac{p^2}{q}$; $2q$ is an integer but $\frac{p^2}{q}$ is not (coprime, $q>1$) ⇒ contradiction.
- **কাজ (PDF 10), 2 parts:** ১. prove $\sqrt3$ is irrational; ২. prove $\sqrt6$ is irrational.
- **উদাহরণ ২ (PDF 10):** prove product of four consecutive naturals plus $1$ is a perfect square
  ($x(x+1)(x+2)(x+3)+1=(x^2+3x+1)^2$, substitution $a=x^2+3x$).

### Section «দশমিক ভগ্নাংশ (Decimal Fractions)» — PDF 10–11
- Every real number can be written as a decimal ($2=2.0$, $\frac25=0.4$, $\frac13=0.333\ldots$). Three kinds: সসীম, আবৃত্ত, অসীম.
- **সসীম দশমিক ভগ্নাংশ** (PDF 10): finite digits after the point — $0.12,\ 1.023,\ 7.832,\ 54.67$.
- **আবৃত্ত দশমিক ভগ্নাংশ** (PDF 10): all or a consecutive block of digits repeats — $3.333\ldots,\ 2.454545\ldots,\ 5.12765765\ldots$.
- **অসীম দশমিক ভগ্নাংশ** (PDF 11): digits never end and never repeat — $\sqrt2=1.4142135624\ldots$, $\sqrt7=2.6457513111\ldots$.
- **মন্তব্য (PDF 11):** terminating and recurring decimals are rational; non-terminating (non-recurring) decimals are irrational; an irrational
  number can be computed to any desired number of places; a fraction whose numerator and denominator can be written as naturals is rational.
- **কাজ (PDF 11):** classify with reasons $1.723,\ 5.2333\ldots,\ 0.0025,\ 2.1356124\ldots,\ 0.01050105\ldots,\ 0.450123\ldots$ (6 numbers).

### Sub-section «আবৃত্ত দশমিক ভগ্নাংশ» — PDF 11–12
- Long division of $\frac{23}{6}$ → $3.8333\ldots$ (division layout `6)23(3.833`, remainders 5, 2, 2, 2) — the quotient digit 3 repeats (PDF 11).
- Definition of আবৃত্ত (পৌনঃপুনিক) দশমিক ভগ্নাংশ; **আবৃত্ত অংশ** and **অনাবৃত্ত অংশ** (PDF 11).
- Notation — পৌনঃপুনিক বিন্দু: one repeating digit → dot on it; several → dots on first and last only. $2.555\ldots=2.\dot5$, $3.124124124\ldots=3.\dot12\dot4$ (PDF 11).
- **বিশুদ্ধ পৌনঃপুনিক** ($1.\dot3$) vs **মিশ্র পৌনঃপুনিক** ($4.235\dot11\dot2$) (PDF 11).
- Why recurrence happens (PDF 12): if the denominator has a prime factor other than $2,5$ the division never ends; remainders can only be
  $1,2,\ldots,9$ [sic — the book says this; in general $1$ to (divisor − 1)], so they must repeat; the number of recurring digits is always less than the denominator.
- **উদাহরণ ৩ (PDF 12):** express $\frac{3}{11}$ and $\frac{95}{37}$ as decimals by long division → $0.\dot2\dot7$ and $2.\dot56\dot7$
  (two division layouts `11)30(0.2727` and `37)95(2.567567`; side note explains why $0$ and the point are written first for $3\div11$).

### Sub-section «আবৃত্ত দশমিক ভগ্নাংশকে সাধারণ ভগ্নাংশে পরিবর্তন» — PDF 12–15
- **উদাহরণ ৪ (PDF 12–13):** convert $0.\dot3$, $0.\dot2\dot4$, $42.34\dot7\dot8$ to fractions by the multiply-and-subtract method
  ($\times10-\times1$; $\times100-\times1$; $\times10000-\times100$) → $\frac13$, $\frac8{33}$, $42\frac{287}{825}$ ($=\frac{419244}{9900}=\frac{34937}{825}$).
- **ব্যাখ্যা (PDF 13–14), 5 bullets:** multiply by $1$ followed by as many zeros as there are digits after the point; multiply by $1$ followed by as
  many zeros as non-recurring digits; subtract second product from first → integer on the right (= number without point and dots minus the
  non-recurring-part number); divide by (as many 9s as recurring digits followed by as many 0s as non-recurring digits); summary of
  denominator and numerator.
- **মন্তব্য (PDF 14):** every recurring decimal can be converted to a fraction; all recurring decimals are rational.
- **উদাহরণ ৫ (PDF 14):** convert $5.23\dot45\dot7$ ($\times100000-\times100$, difference $522934$) → $\frac{522934}{99900}=\frac{261467}{49950}=5\frac{11717}{49950}$; with ব্যাখ্যা
  (the book's text prints "$(100000-1000)=99900$" — a slip, confirmed at 300 dpi; it should be $100000-100=99900$).
- **Rule box «আবৃত্ত দশমিক ভগ্নাংশকে সাধারণ ভগ্নাংশে রূপান্তরের নিয়ম» (PDF 14):**
  লব = (whole number obtained by dropping the decimal point and dots) − (whole number formed by the non-recurring part);
  হর = as many $9$s as recurring digits followed by as many $0$s as non-recurring digits after the point.
- **উদাহরণ ৬ (PDF 15):** $45.2\dot34\dot6$ by the rule → $\frac{452346-452}{9990}=\frac{451894}{9990}=\frac{225947}{4995}=45\frac{1172}{4995}$.
- **উদাহরণ ৭ (PDF 15):** $32.\dot56\dot7$ by the rule → $\frac{32567-32}{999}=\frac{32535}{999}=\frac{3615}{111}=\frac{1205}{37}=32\frac{21}{37}$.
- **কাজ (PDF 15), 4 numbers:** convert $0.\dot4\dot1,\ 3.04\dot62\dot3,\ 0.0\dot1\dot2,\ 3.3\dot12\dot4$ to common fractions
  (worked: $\frac{41}{99}$, $\frac{304319}{99900}=3\frac{4619}{99900}$, $\frac{2}{165}$, $\frac{33091}{9990}=3\frac{3121}{9990}$ — verify before use).

### Sub-section «সদৃশ আবৃত্ত দশমিক ও অসদৃশ আবৃত্ত দশমিক ভগ্নাংশ» — PDF 15
- Definition: সদৃশ = same number of non-recurring digits AND same number of recurring digits; otherwise অসদৃশ.
  সদৃশ: $12.\dot4\dot5$ ও $6.\dot3\dot2$; $9.45\dot3$ ও $125.89\dot7$. অসদৃশ: $0.3\dot45\dot6$ ও $7.45\dot78\dot9$; $6.43\dot5\dot7$ ও $2.89\dot34\dot5$.

### Sub-section «অসদৃশ আবৃত্ত দশমিক ভগ্নাংশগুলোকে সদৃশ আবৃত্ত দশমিক ভগ্নাংশে পরিবর্তন» — PDF 15–16
- Fact: writing the recurring digits repeatedly does not change the value:
  $6.45\dot3\dot7=6.45\dot373\dot7=6.453\dot7\dot3=6.4537\dot3\dot7$ ($=6.45373737\ldots$); shown by converting three of them to $\frac{63892}{9900}$
  ($\frac{64537-645}{9900}$, $\frac{6453737-645}{999900}$, $\frac{6453737-64537}{990000}$).
- Method, 3 bullets (PDF 15–16): count non-recurring digits; make every number's non-recurring count equal to the largest one; make every
  recurring part as long as the L.C.M. (ল.সা.গু.) of the recurring-digit counts.
- **উদাহরণ ৮ (PDF 16):** make $5.\dot6,\ 7.3\dot4\dot5,\ 10.78\dot42\dot3$ similar → non-recurring 2, recurring LCM$(1,2,3)=6$:
  $5.66\dot66666\dot6,\ 7.34\dot54545\dot4,\ 10.78\dot42342\dot3$.
- **উদাহরণ ৯ (PDF 16):** make $1.7643,\ 3.\dot2\dot4,\ 2.78\dot34\dot6$ similar (includes a terminating decimal) → non-recurring 4, recurring 6:
  $1.7643\dot00000\dot0,\ 3.2424\dot24242\dot4,\ 2.7834\dot63463\dot4$.
- **মন্তব্য (PDF 16):** for a terminating decimal append the needed zeros; the recurring part may be started from any digit after the non-recurring part.
- **কাজ (PDF 16):** make $3.467,\ 2.01\dot24\dot3,\ 7.52\dot5\dot6$ similar (non-recurring 3, recurring LCM$(3,2)=6$).

### Sub-section «আবৃত্ত দশমিক ভগ্নাংশের যোগ ও বিয়োগ» — PDF 16–19
- Rule (PDF 16–17): first make the decimals similar, then add/subtract like terminating decimals; that result is not yet the true one —
  the carry (হাতে) arising from the left-most recurring column must be added to (or, for subtraction, subtracted from) the right-most
  digit of the recurring part.
- **মন্তব্য ১ (PDF 17):** the sum/difference is again recurring; its non-recurring length = the largest non-recurring length (counting the
  digits of any terminating decimal), its recurring length = LCM of the recurring lengths.
- **মন্তব্য ২ (PDF 17):** alternative — convert to common fractions, add/subtract, convert back (takes longer).
- **উদাহরণ ১০ (PDF 17):** add $3.\dot8\dot9+2.1\dot7\dot8+5.89\dot79\dot8$ → column sum $11.97576574$, $+2$ (carry of $8+8+7+2=25$) → $11.97\dot57657\dot6$ or $11.97\dot57\dot6$;
  মন্তব্য ($576576$ ≡ $576$); **দ্রষ্টব্য (PDF 17–18):** the same sum redone with two extra digits beyond a vertical bar
  ($3.89\dot89898\dot9|89$ etc. → $11.97\dot57657\dot6|55$) to show where the carry comes from.
- **উদাহরণ ১১ (PDF 18):** add $8.9\dot47\dot8+2.346+4.\dot7\dot1$ (one terminating) → non-recurring 3, recurring 6; $16.011019564+1=16.011\dot01956\dot5$.
- **কাজ (PDF 18), 2 parts — যোগ করো:** ক) $2.09\dot7$ ও $5.12\dot76\dot8$; খ) $1.34\dot5,\ 0.31\dot57\dot6$ ও $8.05\dot67\dot8$.
- **উদাহরণ ১২ (PDF 18–19):** subtract $5.24\dot67\dot3$ from $8.2\dot4\dot3$ → $2.99669761-1=2.99\dot66976\dot0$; **মন্তব্য:** when, at the position where the
  recurring dots start, the subtrahend digit is larger than the minuend digit, always subtract $1$ from the right-most digit;
  **দ্রষ্টব্য (PDF 18–19):** redone with extra digits beyond a bar ($\ldots|34$, $\ldots|67$ → $2.99\dot66976\dot0|67$).
- **উদাহরণ ১৩ (PDF 19):** subtract $16.\dot43\dot7$ from $24.45\dot64\dot5$ → $8.01902-1=8.01\dot90\dot1$; **দ্রষ্টব্য:** bar version ($\ldots|64$, $\ldots|74$ → $8.01\dot90\dot1|90$).
- **কাজ (PDF 19), 2 parts — বিয়োগ করো:** ক) $13.12\dot78\dot4$ থেকে $10.418$; খ) $23.03\dot9\dot4$ থেকে $9.12\dot64\dot5$.

### Sub-section «আবৃত্ত দশমিক ভগ্নাংশের গুণ ও ভাগ» — PDF 19–21
- Rule (PDF 19): convert to common fractions, multiply/divide, convert the result back to a decimal; the same for terminating × recurring;
  for division, if dividend and divisor are both recurring, making them similar first makes the work a little easier.
- **উদাহরণ ১৪ (PDF 19):** $4.\dot3\times5.\dot7=\frac{13}{3}\times\frac{52}{9}=\frac{676}{27}=25.\dot03\dot7$.
- **উদাহরণ ১৫ (PDF 20):** $0.2\dot8\times42.\dot1\dot8=\frac{13}{45}\times\frac{464}{11}=\frac{6032}{495}=12.1\dot8\dot5$.
- **উদাহরণ ১৬ (PDF 20):** $2.5\times4.3\dot5\times1.2\dot3\dot4=\frac52\times\frac{392}{90}\times\frac{611}{495}=\frac{119756}{8910}=13.440628\ldots$ (answer given as "13.440628 (প্রায়)").
- **কাজ (PDF 20), 2 parts:** ক) $1.1\dot3$ কে $2.6$ দ্বারা গুণ করো; খ) $0.\dot2\times1.\dot1\dot2\times0.0\dot8\dot1=$ কত?
- **উদাহরণ ১৭ (PDF 20):** $7.\dot3\dot2\div0.2\dot7=\frac{725}{99}\div\frac{5}{18}=\frac{290}{11}=26.\dot3\dot6$.
- **উদাহরণ ১৮ (PDF 21):** $2.\dot271\dot8\div1.9\dot1\dot2=\frac{22716}{9999}\div\frac{1893}{990}=\frac{120}{101}=1.\dot188\dot1$.
- **উদাহরণ ১৯ (PDF 21):** $9.45\div2.8\dot6\dot3=\frac{945}{100}\div\frac{2835}{990}=\frac{33}{10}=3.3$ (terminating result).
- **মন্তব্য (PDF 21):** the product/quotient of recurring decimals need not be a recurring decimal.
- **কাজ (PDF 21), 2 parts:** ক) $0.\dot6$ কে $0.\dot9$ দ্বারা ভাগ করো; খ) $0.7\dot3\dot2$ কে $0.0\dot2\dot7$ দ্বারা ভাগ করো
  (dots confirmed at 450 dpi; worked: ক) $\frac23\div1=0.\dot6$; খ) $\frac{725}{990}\div\frac{27}{990}=\frac{725}{27}=26.\dot85\dot1$ — verify before use).

### Sub-section «অসীম দশমিক ভগ্নাংশ» — PDF 21–22
- Definition (PDF 21): digits never end and no block repeats; e.g. $5.134248513942301\ldots$; $\sqrt2$ is such a number.
- **Square root of 2 by the division method (PDF 22):** layout `1)2(1.4142135...` with trial divisors $24,\ 281,\ 2824,\ 28282,\ 282841,\ 2828423,\ 28284265$
  and remainders $100\to4\to119\to604\to3836\to100759\to1590631\to17641775$; conclusion $\sqrt2=1.4142135\ldots$ never ends.

### Sub-section «নির্দিষ্ট দশমিক স্থান পর্যন্ত মান এবং নির্দিষ্ট দশমিক স্থান পর্যন্ত আসন্ন মান» — PDF 22–23
- Distinction (PDF 22): "মান" up to $n$ places = truncate; "আসন্ন মান" up to $n$ places = round. $5.4325893\ldots$: 4-place মান $5.4325$, 4-place আসন্ন মান $5.4326$;
  2-place value and approximate value coincide. Applies to terminating decimals too.
- **মন্তব্য (PDF 22):** rounding rule — if the next digit is $5,6,7,8,9$ add $1$ to the last kept digit; if $0,1,2,3,4$ leave it. To get an
  approximate value to $n$ places, compute at least $n+1$ places.
- **উদাহরণ ২০ (PDF 22–23):** square root of $13$ by division (layout `3)13(3.605551...`, divisors $66,\ 7205,\ 72105,\ 721105,\ 7211101$) and its
  approximate value to 3 places → $3.605551\ldots$, $3.606$.
- **উদাহরণ ২১ (PDF 23):** values and approximate values of $4.4623845\ldots$ to $1,2,3,4,5$ places → $4.4/4.5$; $4.46/4.46$; $4.462/4.462$; $4.4623/4.4624$;
  5 places: printed "মান $4.462238$" (**misprint**, should be $4.46238$) and আসন্ন মান $4.46238$.
- **কাজ (PDF 23):** find $\sqrt{29}$ and write its value and approximate value to 2 places ($\sqrt{29}=5.3851648\ldots$ → $5.38$, $5.39$).

### Count of theory items
উদাহরণ ১–২১ (21 examples); কাজ boxes: 10 (PDF 8, 10, 11, 15, 16, 18, 19, 20, 21, 23); numbered rules ১–৯; one প্রতিজ্ঞা with proof; one diagram (tree).

---

## (b) EXERCISES

### অনুশীলনী-১ — PDF 23–25 (printed ১৮–২০), 16 questions
| নং | type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | MCQ | which is irrational: $0.\dot3$, $\sqrt{\frac{16}{9}}$, $\sqrt[3]{\frac{8}{27}}$, $\frac{5}{\sqrt3}$ | 4 options | 23 |
| ২ | MCQ | $a,b,c,d$ four consecutive naturals — which is a perfect square: $abcd$, $ab+cd$, $abcd+1$, $abcd-1$ | 4 options | 23 |
| ৩ | MCQ | number of primes from $1$ to $10$: $3,4,5,6$ | 4 options | 24 |
| ৪ | MCQ | what to add to $a^2+b^2$ for a perfect square: ক) $-ab$ খ) $ab$ গ) $2ab$ ঘ) $ab$ (খ and ঘ printed identical) | 4 options | 24 |
| ৫ | proof | prove each is irrational: ক) $\sqrt5$ খ) $\sqrt7$ গ) $\sqrt{10}$ | 3 | 24 |
| ৬ | short | ক) two irrationals between $0.31$ and $0.12$; খ) one rational and one irrational between $\frac{1}{\sqrt2}$ and $\sqrt2$ | 2 | 24 |
| ৭ | proof | product of two consecutive even numbers is divisible by $8$ | 1 | 24 |
| ৮ | short | express as recurring decimals: ক) $\frac16$ খ) $\frac7{11}$ গ) $3\frac29$ ঘ) $3\frac8{15}$ | 4 | 24 |
| ৯ | short | express as common fractions: ক) $0.\dot2$ খ) $0.\dot3\dot5$ গ) $0.1\dot3$ ঘ) $3.7\dot8$ ঙ) $6.2\dot30\dot9$ | 5 | 24 |
| ১০ | short | make similar recurring decimals: ক) $2.2\dot3,\ 5.2\dot3\dot5$ খ) $7.2\dot6,\ 4.23\dot7$ গ) $5.\dot7,\ 8.\dot3\dot4,\ 6.\dot24\dot5$ ঘ) $12.32,\ 2.1\dot9,\ 4.32\dot5\dot6$ | 4 | 24 |
| ১১ | short | add: ক) $0.4\dot5+0.1\dot3\dot4$ খ) $2.0\dot5+8.0\dot4+7.018$ গ) $0.00\dot6+0.\dot9\dot2+0.\dot13\dot4$ | 3 | 24 |
| ১২ | short | subtract: ক) $3.\dot4-2.1\dot3$ খ) $5.\dot1\dot2-3.4\dot5$ গ) $8.49-5.3\dot5\dot6$ ঘ) $19.34\dot5-13.2\dot34\dot9$ | 4 | 24 |
| ১৩ | short | multiply: ক) $0.\dot3\times0.\dot6$ খ) $2.\dot4\times0.\dot8\dot1$ গ) $0.6\dot2\times0.\dot3$ ঘ) $42.\dot1\dot8\times0.2\dot8$ | 4 | 24 |
| ১৪ | short | divide: ক) $0.\dot3\div0.\dot6$ খ) $0.3\dot5\div1.\dot7$ গ) $2.3\dot7\div0.4\dot5$ ঘ) $1.\dot18\dot5\div0.\dot2\dot4$ | 4 | 24 |
| ১৫ | short (long work) | square root to 4 decimal places and approximate value to 3 places: ক) $12$ খ) $0.\dot2\dot5$ গ) $1.\dot3\dot4$ ঘ) $5.1\dot30\dot2$ | 4 | 24 |
| ১৬ | short | rational or irrational: ক) $0.\dot4$ খ) $\sqrt9$ গ) $\sqrt{11}$ ঘ) $\frac{\sqrt6}{3}$ ঙ) $\frac{\sqrt8}{\sqrt7}$ চ) $\frac{\sqrt{27}}{\sqrt{48}}$ ছ) $\dfrac{\frac23}{\frac37}$ জ) $5.\dot63\dot9$ | 8 | 24–25 |

Total: 4 MCQ + 46 non-MCQ sub-parts (৫:3, ৬:2, ৭:1, ৮:4, ৯:5, ১০:4, ১১:3, ১২:4, ১৩:4, ১৪:4, ১৫:4, ১৬:8).
Key coverage: ৮–১৬ only (see answers.md; key misprints at ১০ক, ১১ক, ১১গ, ১২ঘ, ১৫গ).

### «নমুনা প্রশ্ন» — PDF 25 (printed ২০), numbering restarts at ১; 6 questions under three sub-headings
| নং | sub-heading / type | description | sub-parts | PDF |
|---|---|---|---|---|
| ১ | বহুনির্বাচনি (MCQ) | product of three consecutive naturals always divisible by: $5,6,7,11$ | 4 options | 25 |
| ২ | বহুনির্বাচনি (MCQ) | $a,b$ consecutive even numbers — which is odd: $a^2$, $b^2$, $a^2+1$, $b^2+2$ | 4 options | 25 |
| — | shared stem for ৩ ও ৪ | «নিচের তথ্যের আলোকে ৩ ও ৪ নং প্রশ্নের উত্তর দাও: $a=\sqrt3$ এবং $b=\sqrt{12}$» | — | 25 |
| ৩ | বহুনির্বাচনি (multiple-statement MCQ) | i. $ab$ মূলদ; ii. $\frac ab$ মূলদ; iii. $(a+b)$ বাস্তব — options ক) i ও ii খ) i ও iii গ) ii ও iii ঘ) i, ii ও iii | 4 options | 25 |
| ৪ | বহুনির্বাচনি (MCQ) | irrational number between $a$ and $b$: ক) $\frac{3\sqrt3}{2}$ খ) $\frac{3\sqrt3}{4}$ গ) $\frac{\sqrt3}{2}$ ঘ) $\frac{\sqrt3}{4}$ | 4 options | 25 |
| ৫ | সৃজনশীল (creative, ক-খ-গ) | stem $n=2m-1$, $m\in\mathbb N$; ক) add $0.\dot7+0.1\dot5$; খ) show $n^2-1$ is always divisible by $8$; গ) for $m=3$ prove $\sqrt n$ is irrational | 3 | 25 |
| ৬ | সংক্ষিপ্ত-উত্তর (short answer) | ক) $a=0.\dot2$, $b=0.\dot3$: show $(a+b)$ is rational; খ) without extracting the root show $\sqrt{10}$ lies between $3$ and $4$; গ) make $1.25\dot7\dot4$ and $0.3\dot61\dot2$ similar recurring decimals | 3 | 25 |

Neither the exercise nor the sample questions depend on any figure.
