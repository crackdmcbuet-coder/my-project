# অধ্যায় ১২ «সমতলীয় ভেক্টর» — পাঠ্যবইয়ে ছাপা উত্তর (answer key transcription)

## A. What the textbook prints

**The textbook prints NO answers for the exercises of this chapter.**

- There is no উত্তরমালা at the back of the book (PDF 338-342 is an appendix).
- অনুশীলনী ১২ (PDF 289-290, questions ১-১০): no answer is printed beside or after any question.
- নমুনা প্রশ্ন (PDF 290-291, questions ১-৭): no answer is printed beside or after any question.
- The MCQ options carry no tick / bold mark for the correct option.
- Nothing in the exercise pages was illegible (PDF 289, 290, 291 re-read at 200 dpi); no [?] marks are needed.

**Questions with NO entry in any key: ALL of them** —
অনুশীলনী ১২: ১, ২, ৩, ৪, ৫(ক-খ), ৬(ক-গ), ৭, ৮, ৯, ১০;
নমুনা প্রশ্ন: ১, ২, ৩, ৪, ৫(ক-গ), ৬(ক-গ), ৭(ক-ঘ).
Every answer in the companion book therefore rests on the writer's own working and must be verified twice by
independent means (sympy with coordinates/position vectors plus a second derivation).

## B. Results the textbook itself prints inside the theory pages (method references, transcribed faithfully)

| where | item | printed result |
|---|---|---|
| ত্রিভুজবিধি, PDF 278-279 | $\overrightarrow{AB}=\underline{u},\ \overrightarrow{BC}=\underline{v}$ | $\overrightarrow{AC}=\underline{u}+\underline{v}$ |
| সামান্তরিক বিধি, PDF 279 | $OACB$ সামান্তরিক, $\overrightarrow{OA}=\underline{u}$, $\overrightarrow{OB}=\underline{v}$ | $\overrightarrow{OC}=\underline{u}+\underline{v}$ |
| বিয়োগের ত্রিভুজবিধি, PDF 280 | $\underline{u}=\overrightarrow{AB}$, $\underline{v}=\overrightarrow{AC}$ | $\underline{u}-\underline{v}=\overrightarrow{CB}$, i.e. $\overrightarrow{AB}-\overrightarrow{AC}=\overrightarrow{CB}$ |
| শূন্য ভেক্টর, PDF 280-281 | $\underline{u}=\overrightarrow{AB}$ | $\underline{u}-\underline{u}=\overrightarrow{AB}+\overrightarrow{BA}=\overrightarrow{AA}=\underline{0}$ |
| অনুসিদ্ধান্ত ১, PDF 282 | triangle $OAB$ (figure of the associative law) | $\overrightarrow{OB}+\overrightarrow{BA}+\overrightarrow{AO}=\underline{0}$ |
| স্কেলার গুণিতক, PDF 282-283 | $\overrightarrow{AB}=\overrightarrow{BC}=\cdots=\overrightarrow{FG}=\underline{u}$ | $\overrightarrow{AG}=6\underline{u}$; $2(3\underline{u})=3(2\underline{u})=2\times 3(\underline{u})$ |
| দ্রষ্টব্য, PDF 283 | $AB\parallel CD$ | $\overrightarrow{AB}=m\overrightarrow{CD}$, $\lvert m\rvert=\dfrac{\lvert\overrightarrow{AB}\rvert}{\lvert\overrightarrow{CD}\rvert}=\dfrac{AB}{CD}$ |
| অবস্থান ভেক্টর, PDF 285 | $\overrightarrow{OA}=\underline{a}$, $\overrightarrow{OB}=\underline{b}$ | $\overrightarrow{AB}=\underline{b}-\underline{a}$ |
| উদাহরণ ১(ক), PDF 286 | — | $-(-\underline{a})=\underline{a}$ |
| উদাহরণ ১(খ), PDF 286 | — | $(-m)\underline{a}=m(-\underline{a})=-m\underline{a}$ |
| উদাহরণ ১(গ), PDF 286 | $\underline{a}\neq\underline{0}$ | $\hat{a}=\dfrac{1}{\lvert\underline{a}\rvert}\underline{a}$, $\lvert\hat{a}\rvert=1$ |
| উদাহরণ ২(ক), PDF 287 | সামান্তরিক $ABCD$ | $\overrightarrow{AC}=\overrightarrow{AD}+\overrightarrow{AB}$; $\overrightarrow{BD}=\overrightarrow{AD}-\overrightarrow{AB}$ |
| উদাহরণ ২(খ), PDF 287 | সামান্তরিক $ABCD$ | $\overrightarrow{AB}=\dfrac12\overrightarrow{AC}-\dfrac12\overrightarrow{BD}$; $\overrightarrow{AD}=\dfrac12\overrightarrow{AC}+\dfrac12\overrightarrow{BD}$ |
| উদাহরণ ৩, PDF 287-288 | $D$, $E$ = midpoints of $AB$, $AC$ | $\overrightarrow{DE}=\dfrac12\overrightarrow{BC}$, $DE=\dfrac12BC$, $DE\parallel BC$ |
| উদাহরণ ৪, PDF 288 | সামান্তরিক $ABCD$, diagonals meet at $O$ | $\underline{a}=\underline{c}$, $\underline{b}=\underline{d}$ ⇒ $\lvert\underline{a}\rvert=\lvert\underline{c}\rvert$, $\lvert\underline{b}\rvert=\lvert\underline{d}\rvert$ |
| উদাহরণ ৫, PDF 288-289 | $P,Q,R,S$ midpoints of the sides of $ABCD$ | $\overrightarrow{PQ}=\dfrac12(\underline{a}+\underline{b})=\overrightarrow{SR}$ ⇒ $PQRS$ সামান্তরিক |

## C. Mapper's own working (NOT from the textbook — a cross-check for the writers; sympy-verified with coordinates)

অনুশীলনী ১২
- ১ → (খ) $ii$ (PDF 279 দ্রষ্টব্য খ: parallel vectors — parallelogram law not applicable, triangle law always applicable;
  lengths need not be equal).
- ২ → intended (ক) $\overrightarrow{AB}=\overrightarrow{CD}$. Strictly $AB=CD$, $AB\parallel CD$ gives
  $\overrightarrow{AB}=\pm\overrightarrow{CD}$; (খ) and (ঘ) are impossible because $\lvert m\rvert=\dfrac{AB}{CD}=1$, not $>1$;
  (গ) is meaningless (vectors are not ordered). So (ক) is the only option that can hold (same sense). See outline notes.
- ৩ → (ঘ) $\overrightarrow{AB}+\overrightarrow{BC}+\overrightarrow{CA}=\underline{0}$ (অনুসিদ্ধান্ত ১).
  [(ক) should be $\overrightarrow{AC}$; (গ) gives $2\overrightarrow{CA}$.]
- ৪ → $\overrightarrow{AB}=\overrightarrow{AD}-\overrightarrow{BD}$, $\overrightarrow{AC}=2\overrightarrow{AD}-\overrightarrow{BD}$;
  then $\overrightarrow{AC}+\overrightarrow{BD}=2\overrightarrow{AD}=2\overrightarrow{BC}$ and
  $\overrightarrow{AC}-\overrightarrow{BD}=2(\overrightarrow{AD}-\overrightarrow{BD})=2\overrightarrow{AB}$.
- ৫, ৬ → identities (proofs from the rules list on PDF 284-285).
- ৭-১০ → proofs. For a trapezium $ABCD$ with $AD\parallel BC$, $\overrightarrow{AD}=k\overrightarrow{BC}$ ($k>0$):
  midpoints $P$, $Q$ of $AB$, $DC$ give $\overrightarrow{PQ}=\dfrac12(\overrightarrow{AD}+\overrightarrow{BC})=\dfrac{1+k}{2}\overrightarrow{BC}$;
  midpoints $M$, $N$ of $AC$, $BD$ give $\overrightarrow{MN}=\dfrac12(\overrightarrow{AD}-\overrightarrow{BC})=\dfrac{k-1}{2}\overrightarrow{BC}$.

নমুনা প্রশ্ন
- ১ → (গ) $m=n=0$ (note: once $m=n=0$, statements (ক) and (খ) are also true; (গ) is the complete/best answer).
- ২ → (ক) $i$ only.
- ৩ → (ঘ) $\dfrac{\underline{a}+\underline{b}}{2}$.
- ৪ → (খ) $\dfrac12(\overrightarrow{BC}+\overrightarrow{AD})$.
- ৫ (ক) $\overrightarrow{AD}+\overrightarrow{DE}=\overrightarrow{AE}=\dfrac12\overrightarrow{AC}$; (খ) proof (= উদাহরণ ৩);
  (গ) proof: with $M$, $N$ the midpoints of $BE$, $CD$: $\overrightarrow{MN}=\dfrac14\overrightarrow{BC}=\dfrac12(\overrightarrow{BC}-\overrightarrow{DE})$.
- ৬ (ক) $\overrightarrow{AB}=-\dfrac43\overrightarrow{BE}-\dfrac23\overrightarrow{CF}=-\dfrac23\left(2\overrightarrow{BE}+\overrightarrow{CF}\right)$;
  (খ) proof; (গ) proof ($\overrightarrow{FE}=\dfrac12\overrightarrow{BC}$).
- ৭ (ক)-(গ) proofs; (ঘ) the three conditions of the definition of বিপরীত ভেক্টর (PDF 278): equal lengths, same or
  parallel supports, opposite directions (equivalently $\underline{u}+\underline{v}=\underline{0}$, i.e. $\underline{v}=-\underline{u}$).

কাজ boxes (no printed answers either)
- PDF 277 (ক) $3$ কিমি/ঘণ্টা, দক্ষিণ দিকে; (খ) $3\div\dfrac{20}{60}=9$ কিমি/ঘণ্টা, উত্তর দিকে.
- PDF 285: numerical verification of $(m+n)\underline{u}=m\underline{u}+n\underline{u}$ (writer chooses values, incl. a negative one).
- PDF 286: drawing activity (five points and their position vectors from $O$).
