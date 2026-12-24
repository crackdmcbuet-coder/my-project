# অধ্যায় ৭ «অসীম ধারা» — পাঠ্যবইয়ে ছাপা উত্তর (answer key transcription)

## A. What the textbook prints

**The textbook prints NO answers for this chapter.**

- There is no উত্তরমালা at the back of the book (PDF 338-342 is an appendix).
- অনুশীলনী ৭ (PDF 148-149, questions ১-১১): no answer is printed beside or after any question.
- নমুনা প্রশ্ন (PDF 150, questions ১-৬): no answer is printed beside or after any question.
- The MCQ options carry no tick/bold mark for the correct option.

**Questions with NO entry in any key: ALL of them** — অনুশীলনী ৭: ১, ২, ৩, ৪(ক-ঙ), ৫(ক-গ), ৬(ক-ঘ), ৭(ক-খ), ৮, ৯(ক-গ),
১০(ক-গ), ১১(ক-গ); নমুনা প্রশ্ন: ১, ২, ৩, ৪, ৫(ক-গ), ৬(ক-ঘ). Every answer in the companion book therefore rests on the
writer's own working and must be verified twice by independent means.

The only results the textbook itself prints are inside the worked examples of the theory pages (useful as method
references, transcribed here faithfully):

| where | item | printed result |
|---|---|---|
| উদাহরণ ১(ক), PDF 143 | $1+2+3+4+\ldots$ | $S_n=\dfrac{n(n+1)}{2}$; $S_{10}=55$, $S_{1000}=500500$, $S_{100000}=5000050000$; কোনো সমষ্টি নাই |
| উদাহরণ ১(খ), PDF 143 | $1-1+1-1+\ldots$ | $S_1=1,\ S_2=0,\ S_3=1,\ S_4=0$; $n$ বিজোড় হলে $S_n=1$, জোড় হলে $S_n=0$; সমষ্টি নাই |
| উদাহরণ ২(ক), PDF 145 | $\frac13+\frac1{3^2}+\frac1{3^3}+\ldots$ | $a=\frac13,\ r=\frac13$, $S_\infty=\dfrac12$ |
| উদাহরণ ২(খ), PDF 145 | $1+0.1+0.01+0.001+\ldots$ | $r=\frac1{10}$, $S_\infty=\dfrac{10}{9}=1\dfrac19$ |
| উদাহরণ ২(গ), PDF 145 | $1+\frac1{\sqrt2}+\frac12+\frac1{2\sqrt2}+\frac14+\ldots$ | $r=\frac1{\sqrt2}$, $S_\infty=\dfrac{\sqrt2}{\sqrt2-1}=3.414$ (আসন্ন) |
| উদাহরণ ৩(ক), PDF 146 | $0.\dot5$ | $\dfrac59$ |
| উদাহরণ ৩(খ), PDF 146 | $0.\dot1\dot2$ | $\dfrac{4}{33}$ |
| উদাহরণ ৩(গ), PDF 146 | $1.\dot23\dot1$ | $1+\dfrac{231}{999}=\dfrac{410}{333}$ |
| উদাহরণ ৪(ক), PDF 146 | $x=1$ | সাধারণ অনুপাত $r=\dfrac13$ |
| উদাহরণ ৪(খ), PDF 147 | $x=\frac32$ | পঞ্চম পদ $=\dfrac{1}{4^5}$; প্রথম দশ পদের সমষ্টি $=\dfrac13\left(1-\dfrac{1}{4^{10}}\right)$ |
| উদাহরণ ৪(গ), PDF 147-148 | শর্ত ও সমষ্টি | শর্ত $x<-1$ অথবা $x>0$; $S_\infty=\dfrac{1}{2x}$ |

Nothing on these pages was illegible; no `[?]` marks are needed.

---

## B. NOT FROM THE TEXTBOOK — mapper's own reference values (sympy-checked once)

These are **not** printed anywhere in the textbook. They are given only as a cross-check target for writers and
verifiers, who must still derive and verify every answer independently (script: `mapcheck.py` in this directory).

### কাজ boxes
- কাজ PDF 142 (ক): (১) $(-1)^{n+1}\dfrac{n}{n+1}$; (২) $\dfrac{2n-1}{2n}$; (৩) $\dfrac{n}{2^n}$ (second term $\frac{2}{2^2}=\frac12$ is printed reduced); (৪) $\sqrt n$.
- কাজ PDF 142 (খ): (১) $0,2,0,2,\ldots$; (২) $2,0,2,0,\ldots$; (৩) $\frac12,\frac54,\frac78,\frac{17}{16},\ldots$; (৪) $\frac{1}{\pi},\frac{4}{\sqrt\pi},\frac{9}{\sqrt[3]{\pi}},\frac{16}{\sqrt[4]{\pi}},\ldots$; (৫) $0,\frac{\ln2}{2},\frac{\ln3}{3},\frac{\ln4}{4},\ldots$; (৬) $0,-1,0,1,0,-1,\ldots$. (গ) open-ended.
- কাজ PDF 145 (ক): (১) $S_\infty=8$; (২) $\frac32$; (৩) $r=3$, সমষ্টি নেই; (৪) $\frac{500}{99}$; (৫) $\frac79$; (৬) $\frac{243}{4}$. (খ) open-ended.

### অনুশীলনী ৭
- ১: (গ) $23$. ২: (গ) $\frac1{12}$. ৩: (ঘ) $i, ii, iii$ (10th term $0$, 15th term $2$, sum of first 12 terms $=12$).
- ৪: (ক) $u_n=2n$: $20,\ 30,\ 2r$. (খ) $\frac1{110},\ \frac1{240},\ \frac1{r(r+1)}$. (গ) $u_n=\frac{1+(-1)^n}{2}$: $1,\ 0,\ \frac{1+(-1)^r}{2}$.
  (ঘ) $u_n=\frac{5}{3^{n-1}}$: $\frac5{3^9},\ \frac5{3^{14}},\ \frac5{3^{r-1}}$. (ঙ) $0,\ 1,\ \frac{1-(-1)^{3r}}{2}$ $\left(=\frac{1-(-1)^r}{2}\right)$.
- ৫: (ক) $n>10^5$; (খ) $n<10^5$ (i.e. $n=1,2,\ldots,99999$); (গ) প্রান্তীয় মান $0$.
- ৬: (ক) $2$; (খ) $\frac{32}{3}$; (গ) $r=2>1$, সমষ্টি নেই; (ঘ) $\frac13$.
- ৭: (ক) $\frac{7}{81}\left(10^{n+1}-9n-10\right)$; (খ) $\frac{5}{81}\left(10^{n+1}-9n-10\right)$.
- ৮: শর্ত $x<-2$ অথবা $x>0$; $S_\infty=\frac1x$.
- ৯: (ক) $0.\dot2\dot7=\frac{3}{11}$; (খ) $0.0\dot12\dot3=\frac{123}{9990}=\frac{41}{3330}$; (গ) $3.0\dot40\dot3=3+\frac{403}{9990}=\frac{30373}{9990}$.
- ১০: three terms $\frac ar, a, ar$: (ক) $\frac ar+a+ar=\frac{124}{5}$, $a^3=64$; (খ) $a=4$, $r=5$ or $\frac15$ → terms $\frac45,4,20$ or $20,4,\frac45$; first term $\frac45$ (with $r=5$) or $20$ (with $r=\frac15$); (গ) $r=\frac15$, first term $20$: $S_\infty=25$.
- ১১: (ক) dogs spiral in to the centre of the square; each runs $\frac12\left(1+\frac1{\sqrt2}+\frac12+\ldots\right)=\frac{2+\sqrt2}{2}=1+\frac{1}{\sqrt2}\approx1.707$ km.
  (খ) ratio of successive squares' sides $\frac{\sqrt{k^2-2k+2}}{k}$; distance $=\frac{1}{k-\sqrt{k^2-2k+2}}$ km; still the centre.
  (গ) triangle, half: sides halve each time, distance $=\frac12\cdot\frac{1}{1-\frac12}=1$ km, meet at the centroid; with $\frac1k$: ratio $\frac{\sqrt{k^2-3k+3}}{k}$, distance $=\frac{1}{k-\sqrt{k^2-3k+3}}$ km.
  (A numerical simulation agrees with these for $k=2,3$.)

### নমুনা প্রশ্ন
- ১: (ক) $0$. ২: (ক) $iii$ only ($n>10^4$). ৩: (খ) $\frac{4}{3^9}$. ৪: (গ) $6$.
- ৫: (ক) $ab^6$; (খ) $2$; (গ) $3+33+333+\ldots$: $S_n=\frac{1}{27}\left(10^{n+1}-9n-10\right)$.
- ৬: (ক) $\frac{15}{2}$; (খ) $a=\frac15,\ r=-\frac25$: $S_\infty=\frac17$; (গ) $2.\dot30\dot5=2+\frac{305}{999}=\frac{2303}{999}$; (ঘ) $r=-\frac12$.
