# অধ্যায় ৯ «ত্রিকোণমিতিক অনুপাত» — উত্তরমালা (answer key) transcription

Source: answer key «অনুশীলনীর উত্তর», PDF pages 350–359 (printed ৩৪৫–৩৫৪). All ten pages were looked at.
Chapter 9's answers are on **PDF 355 (printed ৩৫০, bottom: অনুশীলনী ৯.১ nos. ২, ৩, ৪)** and
**PDF 356 (printed ৩৫১, top: অনুশীলনী ৯.১ nos. ২২, ২৩, ২৪, then অনুশীলনী ৯.২)**. Everything was legible; no [?] marks.
The key has **no heading and no entry for "নমুনা প্রশ্ন"** of this chapter (after ৯.২ it goes straight to অনুশীলনী ১০).

---

## PART 1 — FAITHFUL TRANSCRIPTION OF THE PRINTED KEY

### অনুশীলনী ৯.১ (key: PDF 355–356)

| প্রশ্ন | উত্তরমালার উত্তর |
|---|---|
| ২ | $\cos A=\dfrac{\sqrt7}{4},\ \tan A=\dfrac{3}{\sqrt7},\ \cot A=\dfrac{\sqrt7}{3},\ \sec A=\dfrac{4}{\sqrt7},\ \operatorname{cosec} A=\dfrac{4}{3}$ |
| ৩ | $\sin A=\dfrac{15}{17},\ \sec A=\dfrac{17}{8}$ |
| ৪ | $\sin\theta=\dfrac{5}{13},\ \cos\theta=\dfrac{12}{13},\ \tan\theta=\dfrac{5}{12}$ |
| ২২ | $\dfrac{1}{2}$ |
| ২৩ | $\dfrac{3}{4}$ |
| ২৪ | $\dfrac{a^2-b^2}{a^2+b^2}$ |

**NO entry in the key for অনুশীলনী ৯.১:** ১ (ক, খ, গ, ঘ — true/false with reasons), ৫ (verify a statement),
৬–২১ (all proofs), ২৫ (ক, খ, গ — creative question).

### অনুশীলনী ৯.২ (key: PDF 356)

| প্রশ্ন | উত্তরমালার উত্তর |
|---|---|
| ৫ | $\dfrac{1}{2}$ |
| ৬ | $\dfrac{3}{4}$ |
| ৭ | $\dfrac{23}{5}$ |
| ৮ | $\dfrac{2\sqrt2}{3}$ |
| ১৬ | $A=30^\circ,\ B=30^\circ$ |
| ১৭ | $A=30^\circ$ |
| ১৮ | $A=37\dfrac12^\circ,\ B=7\dfrac12^\circ$ |
| ২০ | $\theta=90^\circ$ |
| ২১ | $\theta=60^\circ$ |
| ২২ | $\theta=60^\circ$ |
| ২৩ | $\theta=45^\circ,\ 60^\circ$ |
| ২৪ | $\dfrac{7}{2}$ |

**NO entry in the key for অনুশীলনী ৯.২:** ১–৪ (MCQ), ৯–১৫ ("দেখাও যে"), ১৯ ("দেখাও যে"), ২৫ (ক, খ, গ — creative),
২৬, ২৭ (proofs).

### নমুনা প্রশ্ন (PDF 201)

**NO entry in the key for any question:** ১–৪ (MCQ), ৫ (ক, খ, গ), ৬ (ক, খ, গ, ঘ).

---

## PART 2 — CHECK OF THE KEY (mapper's verification with sympy; writers must still re-derive)

All printed key values were re-computed and **agree**, with ONE exception:

- **অনুশীলনী ৯.২, প্রশ্ন ২০** — $\sin\theta+\cos\theta=1$, $0^\circ\le\theta\le90^\circ$. The key prints only $\theta=90^\circ$,
  but $\theta=0^\circ$ also satisfies it ($\sin0^\circ+\cos0^\circ=0+1=1$) and $0^\circ$ is inside the stated range.
  Correct answer: $\theta=0^\circ$ অথবা $90^\circ$. (Squaring gives $2\sin\theta\cos\theta=0$, so $\sin\theta=0$ or $\cos\theta=0$;
  both roots check in the original equation.) Writer: keep both, and add the one-line note
  `(পাঠ্যবইয়ের উত্তরমালায় শুধু $\theta=90^\circ$ দেওয়া আছে।)`.

Notes on agreeing entries:
- ৯.১/৪: right angle at $C$, hypotenuse $AB=13$, $BC=12$ ⇒ $AC=5$; for $\theta=\angle ABC$: opposite $AC$, adjacent $BC$.
- ৯.২/১৬: $\cos(A-B)=1\Rightarrow A-B=0^\circ$; $A+B=60^\circ$ ⇒ $A=B=30^\circ$.
- ৯.২/১৭: differs from উদাহরণ ১৪(খ) (there the right side is $\frac{1-\sqrt3}{1+\sqrt3}$, answer $60^\circ$); here it is
  $\frac{\sqrt3-1}{\sqrt3+1}$ ⇒ $\cot A=\sqrt3$ ⇒ $A=30^\circ$.
- ৯.২/২২: $2\cos^2\theta-3\cos\theta+1=0\Rightarrow\cos\theta=1$ or $\frac12$; $\theta$ acute ⇒ only $60^\circ$ ($0^\circ$ rejected).
- ৯.২/২৩: $(\tan\theta-1)(\tan\theta-\sqrt3)=0$ ⇒ $45^\circ$, $60^\circ$ (no restriction printed; both acute).
- ৯.২/২৪: $3\cdot\frac13+\frac14\cdot4+5\cdot\frac12-4\cdot\frac14=1+1+\frac52-1=\frac72$.

---

## PART 3 — MAPPER'S REFERENCE VALUES for questions WITHOUT a key entry (NOT from the textbook; re-derive before use)

### অনুশীলনী ৯.১
- ১ (ক) মিথ্যা — e.g. $\tan60^\circ=\sqrt3>1$ (in a right triangle the opposite side can exceed the adjacent side).
- ১ (খ) মিথ্যা — $\cot A$ is one symbol for a ratio of the angle $A$; "cot" alone has no meaning.
- ১ (গ) সত্য — $\sec A=\dfrac{\text{অতিভুজ}}{\text{সন্নিহিত}}\ge1$ and $\dfrac{12}{5}>1$: a right triangle with hypotenuse $12$, adjacent $5$
  (opposite $\sqrt{119}$) exists.
- ১ (ঘ) মিথ্যা — cos is short for cosine; cotangent is abbreviated cot.
- ৫ সত্য: $\tan A=\sqrt3$ ⇒ opposite $\sqrt3a$, adjacent $a$, hypotenuse $2a$; $\sin A=\frac{\sqrt3}{2}$, $\cos A=\frac12$;
  $\sqrt3\cdot\frac{\sqrt3}{2}\cdot\frac12=\frac34$.
- ৬–২১: all identities checked true with sympy (৭(গ) = উদাহরণ ৭, ১৬ = উদাহরণ ৯, ১৯ = উদাহরণ ১০ of the textbook).
- ২১: $\sin A=(\sqrt2-1)\cos A$ ⇒ $\cos A-\sin A=(2-\sqrt2)\cos A=\sqrt2(\sqrt2-1)\cos A=\sqrt2\sin A$.
- ২৫ (ক) $\sec\theta=\dfrac{13}{12}$ (opposite $5$, hypotenuse $13$, adjacent $12$; $\theta$ here is unrelated to the stem's $A$).
- ২৫ (খ) proof: $xy=\operatorname{cosec}^2A-\cot^2A=1$; $x=\dfrac{1-\cos A}{\sin A}$ ⇒
  $x^2=\dfrac{(1-\cos A)^2}{1-\cos^2A}=\dfrac{1-\cos A}{1+\cos A}$ ⇒ $\dfrac{1+x^2}{1-x^2}=\dfrac{2}{2\cos A}=\sec A$.
- ২৫ (গ) $A=30^\circ$: $\dfrac xy=\dfrac{1-\cos A}{1+\cos A}=7-4\sqrt3$ ⇒ (যোজন-বিয়োজন)
  $\cos A=\dfrac{1-(7-4\sqrt3)}{1+(7-4\sqrt3)}=\dfrac{4\sqrt3-6}{8-4\sqrt3}=\dfrac{\sqrt3}{2}$.

### অনুশীলনী ৯.২
- ১ → (ক) $\dfrac1{\sqrt3}$ ($\theta=60^\circ$).
- ২ → (ঘ) $\dfrac13$ ($\cos^4\theta-\sin^4\theta=(\cos^2\theta-\sin^2\theta)(\cos^2\theta+\sin^2\theta)$).
- ৩ → (গ) $1$ ($\theta-30^\circ=60^\circ\Rightarrow\theta=90^\circ$).
- ৪ → (গ) $20^\circ$ ($3A=60^\circ$).
- ৯–১৪, ১৯: each side evaluated and equal (৯: $\frac12$; ১০: $1$; ১১: $\frac{\sqrt3}{2}$; ১২: $\frac1{\sqrt2}$; ১৩: $1$; ১৪: $\sqrt3$; ১৯: $0$).
- ১৫: $A+B=60^\circ$, $A-B=30^\circ$ ⇒ $A=45^\circ$, $B=15^\circ$ ✓.
- ২৫ (ক) $AC=13$ সেমি; (খ) $\sin\theta+\cos\theta=\dfrac5{13}+\dfrac{12}{13}=\dfrac{17}{13}$ ($\theta=\angle C$: opposite $AB=5$, adjacent $BC=12$);
  (গ) from the triangle: $\sec A=\dfrac{13}{5}$, $\operatorname{cosec}A=\dfrac{13}{12}$; both sides $=\dfrac{28561}{3600}$
  ($\frac{169}{25}+\frac{169}{144}=\frac{169\cdot169}{3600}$).
- ২৬: $AB=BC$, $\angle B=90^\circ$ ⇒ $\angle A=\angle C=45^\circ$, $\cos B=0$; expression $=\dfrac{BC\cos C}{-AC\cos A}+\cos C=-\dfrac{BC}{AC}+\dfrac{BC}{AC}=0$.
- ২৭: $\cot B=\cot90^\circ=0$, $\cot A=\dfrac{AB}{BC}$, $\cot C=\dfrac{BC}{AB}$ ⇒ $AB^2=2BC^2$; $AC^2=AB^2+BC^2=3BC^2$ ⇒ $AC^2+BC^2=4BC^2=2AB^2$.

### নমুনা প্রশ্ন
- ১ → (ঘ) $1$.
- ২ → (গ) $i$ ও $ii$ ($\sin C=\frac12\Rightarrow C=30^\circ$; $BC=\sqrt3$, $\tan A=\sqrt3$; $\sin(A+C)=\sin90^\circ=1\ne0$).
- ৩ → (ঘ) $\dfrac1{\sqrt3}$ ($\tan C=\dfrac{AB}{BC}=\dfrac1{\sqrt3}$).
- ৪ → (ক) $\dfrac12$ ($\sin^2A-\cos^2A=\frac34-\frac14$, $A=60^\circ$).
- ৫ (ক) $\theta=30^\circ$ ($r=\sqrt{3^{-1}}=\frac1{\sqrt3}$); (খ) $\theta=45^\circ$ (square: $1+2pq=2\Rightarrow2\sin\theta\cos\theta=1\Rightarrow(\sin\theta-\cos\theta)^2=0\Rightarrow\tan\theta=1$);
  (গ) $7\sin^2\theta+3(1-\sin^2\theta)=4\Rightarrow\sin\theta=\frac12$, $\cos\theta=\frac{\sqrt3}2$, $\tan\theta=\frac1{\sqrt3}$.
- ৬ (ক) identity ✓ ($\tan^2A-\sin^2A=\sin^2A(\sec^2A-1)$); (খ) $AC=10$, $\sin A=\dfrac{BC}{AC}=\dfrac35$;
  (গ) **as printed** $\sin^2A=1+\cos^2A$ ⇒ $2\cos^2A=0$ ⇒ $A=90^\circ$, which is NOT acute — see outline.md "misprints";
  (ঘ) $3A=45^\circ$, $\cos45^\circ=\sin45^\circ$ ⇒ cubes equal ($=\frac1{2\sqrt2}$).

### কাজ boxes (theory) — reference values
- PDF 185: $AC=20$, $\cos\theta=\frac{21}{29}$, $\sin\theta=\frac{20}{29}$, $\cos^2\theta-\sin^2\theta=\dfrac{41}{841}$.
- PDF 193: $\operatorname{cosec}\theta=\frac53$ ⇒ $\cot\theta=\frac43$ ⇒ $\operatorname{cosec}\theta-\cot\theta=\dfrac13$.
