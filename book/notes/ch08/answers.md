# অধ্যায় ৮ «বৃত্ত» — উত্তরমালা (answer key) transcription

Source checked: every answer-key page, PDF 350–359 (printed pages ৩৪৫–৩৫৪, heading "অনুশীলনীর উত্তর").

## RESULT: THE KEY HAS NO ENTRY FOR ANY EXERCISE OF CHAPTER 8

The printed key lists, in order: অনুশীলনী-১, ২.১, ২.২, ৩.১, ৩.২, ৩.৩, ৩.৪, ৩.৫, ৪.১, ৪.২, ৪.৩, ৫.১, ৫.২,
then jumps **directly to ৯.১** (PDF p. 355, printed ৩৫০), and continues ৯.২, ১০, ১১.১, ১১.২, ১২.১–১২.৪, ১৩.১, ১৩.২,
১৬.১–১৬.৪, ১৭. There is nothing for chapters 6, 7, 8 (geometry), 14 or 15.

So for this chapter NOTHING can be "compared with the key". Every question below has **NO entry in the key**:

| Exercise | Questions (all without a key entry) |
|---|---|
| অনুশীলনী ৮.১ (PDF 160–161) | ১, ২, ৩, ৪, ৫, ৬, ৭, ৮ (ক, খ, গ), ৯, ১০, ১১, ১২ |
| অনুশীলনী ৮.২ (PDF 165) | ১, ২, ৩, ৪ (ক, খ, গ), ৫ |
| অনুশীলনী ৮.৩ (PDF 167–168) | ১, ২, ৩, ৪, ৫ (ক, খ, গ), ৬, ৭ |
| অনুশীলনী ৮.৪ (PDF 171–172) | ১, ২, ৩, ৪, ৫ (ক, খ, গ), ৬ |
| অনুশীলনী ৮.৫ (PDF 175–177) | ১, ২, ৩ (MCQ), ৪, ৫, ৬, ৭, ৮, ৯, ১০, ১১, ১২ (ক, খ, গ), ১৩ (ক, খ, গ) |
| নমুনা প্রশ্ন (PDF 177–178) | ১, ২, ৩, ৪ (MCQ), ৫ (ক, খ, গ), ৬ (ক, খ, গ, ঘ) |

Writers: do NOT write "(পাঠ্যবইয়ের উত্তরমালায় … দেওয়া আছে।)" anywhere in this chapter — there is no key value to cite.

---

## Mapper's own reference values (NOT from the textbook key — computed/verified with sympy; re-derive before use)

These are only the questions that have a numeric / choice answer. Everything else is a proof or a construction.

### অনুশীলনী ৮.১
- ৮ (ক): $\angle QOS = 60^\circ$. (Figure: $P$–$O$–$S$ is a straight line through the centre, $\angle OQR = 30^\circ$ is marked at $Q$;
  $OP = OQ \Rightarrow \angle OPQ = \angle OQP = 30^\circ$; exterior angle $\angle QOS = 30^\circ + 30^\circ = 60^\circ$.)
- ৮ (গ): $x = 6 + 2\sqrt{3} \approx 9.46$ সেমি.
  Trig-free route: $\angle QOS = 60^\circ$, $OQ = OS \Rightarrow \triangle OQS$ equilateral, $QS = r$; $O$, $R$ are midpoints of $PS$, $PQ$
  $\Rightarrow OR = \tfrac12 QS = \tfrac r2$; $\angle PQS = 90^\circ$ (angle in a semicircle) $\Rightarrow PQ^2 = (2r)^2 - r^2 = 3r^2$, so $x = \sqrt3\,r$.
  Then $\tfrac x2 - 2 = \tfrac r2 = \tfrac{x}{2\sqrt3} \Rightarrow x = \dfrac{4\sqrt3}{\sqrt3 - 1} = 6 + 2\sqrt3$.
  (Equivalent: in right $\triangle ORQ$ with $\angle OQR = 30^\circ$, $RQ = \sqrt3\cdot OR$, i.e. $\tfrac x2 = \sqrt3\left(\tfrac x2 - 2\right)$.)
  Check: $\tfrac x2 = 3+\sqrt3$, $OR = 1+\sqrt3$, $\sqrt3\,(1+\sqrt3) = 3+\sqrt3$ ✓.

### অনুশীলনী ৮.২
- ৪ (ক): radius $OB = 2.5$ সেমি, পরিধি $= 2\pi r = 5\pi \approx 15.708$ সেমি (with $\pi \approx 3.1416$).

### অনুশীলনী ৮.৩
- ৫ (ক): $AD = 4$ সেমি. (In the figure $D$–$O$–$B$ is a diameter, so $BD = 5$ সেমি and $\angle BAD = 90^\circ$;
  $AD = \sqrt{5^2 - 3^2} = 4$.)

### অনুশীলনী ৮.৫
- ১: (ক) সূক্ষ্মকোণ (অনুসিদ্ধান্ত ৫).
- ২: (ক) $40^\circ$. ($\angle ECD$ is the exterior angle of cyclic quadrilateral $ABCD$ at $C$, equal to the opposite interior
  angle $\angle BAD = 80^\circ$; half of it is $40^\circ$.)
- ৩: (ঘ) $120^\circ$. ($\angle BOC = 2\angle BAC = 2\times 60^\circ$.)
- ৭: the radius is to be MEASURED from the construction; the exact value is
  $R = \dfrac{abc}{4\,\Delta}$ with $a=3,\ b=4,\ c=4.5$: $s = 5.75$, $\Delta = \sqrt{5.75\times2.75\times1.75\times1.25} = \dfrac{\sqrt{8855}}{16} \approx 5.881$ বর্গ সেমি,
  $R = \dfrac{54}{4\times 5.881} \approx 2.30$ সেমি (so the measured answer should be "প্রায় $2.3$ সেমি").
- ১৩: (construction; no numeric answer asked.) For figure accuracy: triangle $4,5,6$ has $\Delta = \dfrac{15\sqrt7}{4}$, circumradius
  $R = \dfrac{8}{\sqrt7} \approx 3.02$ সেমি.

### নমুনা প্রশ্ন
- ১: (ক) $126^\circ$. ($\angle BAD = \tfrac12\times108^\circ = 54^\circ$; $x = \angle BCD = 180^\circ - 54^\circ = 126^\circ$.)
- ২: (গ) $8$. (ব্যাস $8$ সেমি $\Rightarrow$ ব্যাসার্ধ $4$ সেমি; বহিঃস্পর্শ: কেন্দ্রদ্বয়ের দূরত্ব $= 4 + 4 = 8$ সেমি.)
- ৩: (গ) $120^\circ$. ($\angle OBA = \angle OCA = 90^\circ$, so $\angle BOC = 360^\circ - 90^\circ - 90^\circ - 60^\circ = 120^\circ$.)
- ৪: (ঘ) $i$, $ii$ ও $iii$. ($\angle BDC = \tfrac12\angle BOC = 60^\circ = \angle BAC$; $\angle BAC = 60^\circ = \tfrac12\cdot120^\circ$;
  $\angle DBC + \angle BCD = 180^\circ - 60^\circ = 120^\circ = \angle BOC$. All three hold.)
- ৫ (ক): $\angle PSR = 180^\circ - 110^\circ = 70^\circ$ (উপপাদ্য ২৩).
- ৬ (ক): the question as printed is a misprint (it gives $OP = 3$ সেমি and then asks for "$OP$-এর দৈর্ঘ্য").
  The intended quantity is evidently the radius: $BP = \tfrac12 BC = 4$ সেমি, $OB = \sqrt{4^2 + 3^2} = 5$ সেমি.
