# অধ্যায় ১৫ «ক্ষেত্রফল সম্পর্কিত উপপাদ্য ও সম্পাদ্য» — উত্তরমালা (answer key) transcription

## A. What the printed answer key contains

**The textbook answer key (উত্তরমালা, «অনুশীলনীর উত্তর», PDF pages 350-359) has NO entry at all for chapter 15.**

- All ten key pages (350-359) were checked. On PDF p.358 (printed ৩৫৩) the last heading is **অনুশীলনী ১৩.২**; the very next
  heading, at the top of PDF p.359 (printed ৩৫৪), is **অনুশীলনী ১৬.১**, followed by ১৬.২, ১৬.৩, ১৬.৪ and ১৭.
  Chapters 14 and 15 are skipped entirely (as are the other geometry chapters 6, 7, 8).
- Therefore:
  - **অনুশীলনী ১৫** (PDF 296-297) — questions ১-১৪ (all sub-parts): NO entry in the key.
  - **নমুনা প্রশ্ন** (PDF 297-298) — questions ১-৬ (all sub-parts): NO entry in the key.
- Nothing was illegible; there is simply nothing to transcribe. No `[?]` marks.

Consequence for writers: there is no key to compare with. Do NOT write the line
"(পাঠ্যবইয়ের উত্তরমালায় … দেওয়া আছে।)" anywhere in this chapter. Verify every numeric/algebraic result yourself (python/sympy).

## B. Reference answers computed by the mapper (NOT from the textbook key)

Independently computed/checked (sympy) so that writers and reviewers have something to compare with. They are not printed in the book.

### অনুশীলনী ১৫

| প্রশ্ন | উত্তর / মূল ধারণা (computed) | কারণ |
|---|---|---|
| ১ (MCQ) | (গ) $5$ সে.মি., $7$ সে.মি., $9$ সে.মি. | $5^2+7^2=74\neq 81=9^2$; the others: $3^2+4^2=5^2$, $6^2+8^2=10^2$, $5^2+12^2=13^2$ |
| ২ | proof | the two triangles have equal bases (half of the side) and the same height (same vertex) |
| ৩ | proof | side $a$: area $a^2$; diagonal$^2=a^2+a^2=2a^2$ (উপপাদ্য ৩৮), so square $=\dfrac12\times$ square on the diagonal |
| ৪ | proof | diagonals bisect each other at $O$; $AO$, $BO$, … are medians → use Q২ repeatedly: $\triangle AOB=\triangle BOC=\triangle COD=\triangle DOA$ (areas) |
| ৫ | proof | equal area + same base ⇒ equal height ⇒ both lie between the same parallels; the slant side of the parallelogram is a hypotenuse, longer than the rectangle's perpendicular side; so perimeter is greater (strictly, when the parallelogram is not itself a rectangle) |
| ৬ | proof | join $C,X$ (or $B,Y$): $\triangle AXC=\dfrac12\triangle ABC$ (median $CX$), $\triangle AXY=\dfrac12\triangle AXC$ (median $XY$) ⇒ $\dfrac14$ |
| ৭ | $\dfrac12\,(AB+CD)\times h$, where $h$ = perpendicular distance between $AB$ and $CD$ | no numbers are given — the "answer" is the formula; split by a diagonal into two triangles of height $h$ |
| ৮ | proof | through $P$ draw a line parallel to $AB$; each triangle is half of the parallelogram strip it sits in (অনুসিদ্ধান্ত ২) |
| ৯ | proof | $\triangle DBC$, $\triangle EBC$: same base $BC$, between parallels $BC\parallel DE$ (উপপাদ্য ৩৬); $\triangle DBE$, $\triangle CDE$: same base $DE$, same parallels |
| ১০ | proof | $BC^2=AB^2+AC^2$, $BD^2=AB^2+AD^2$; subtract/add |
| ১১ | proof | $\angle A=90^\circ$, $AB=AC$, $BC$ hypotenuse. Checked with coordinates $A(0,0)$, $B(a,0)$, $C(0,a)$, $P(a-t,t)$: $PB^2+PC^2=2t^2+2(a-t)^2=2PA^2$ ✓ (synthetic: draw $AM\perp BC$, $M$ midpoint, $AM=BM=CM$) |
| ১২ | proof | $D$ is on $BC$ produced beyond $C$; $BD=BC+CD$; $AB^2=AD^2+BD^2=(AD^2+CD^2)+BC^2+2BC\cdot CD=AC^2+BC^2+2BC\cdot CD$ ✓ |
| ১৩ | proof | main case $D$ between $B$ and $C$: $BD=BC-CD$; $AB^2=AD^2+BD^2=AC^2+BC^2-2BC\cdot CD$ ✓ (also true when $\angle B$ is right, $D=B$, or obtuse, $BD=CD-BC$) |
| ১৪ (ক) | construction | $75^\circ=60^\circ+15^\circ$ (bisect the $30^\circ$ between the $60^\circ$ and $90^\circ$ rays) with ruler and compass |
| ১৪ (খ) | construction (সম্পাদ্য ১৪) | draw parallelogram $ABCD$ ($AB=5$, $AD=4$, $\angle BAD=75^\circ$); join $D,B$; through $C$ draw $CE\parallel DB$ meeting $AB$ produced at $E$; $\triangle AED$. Check: $A(0,0)$, $B(5,0)$ ⇒ $E(10,0)$, i.e. $AE=10$ সে.মি. $=2AB$ |
| ১৪ (গ) | construction (সম্পাদ্য ১৩ on $\triangle AED$, or সম্পাদ্য ১৫ on $ABCD$) | midpoint $P$ of $AE$ ($AP=5$ সে.মি.; $P$ coincides with $B$); $\angle PAL=60^\circ$ at $A$; line through $D$ parallel to $AE$ (the line $DC$) meets $AL$ at $L$; $PM\parallel AL$ meets it at $M$; $APML$ |

Numbers for Q১৪ (for checking a drawn figure; not asked in the question): area of $ABCD=5\times 4\sin 75^\circ=5(\sqrt6+\sqrt2)\approx 19.32$ বর্গ সে.মি.;
height $=4\sin75^\circ\approx 3.86$ সে.মি.; $AL=\dfrac{4\sin75^\circ}{\sin60^\circ}\approx 4.46$ সে.মি.; $\triangle AED=\dfrac12\times 10\times 3.86\approx 19.32$ ✓; $APML=5\times 3.86\approx 19.32$ ✓.

### নমুনা প্রশ্ন

| প্রশ্ন | উত্তর (computed) | কারণ |
|---|---|---|
| ১ (MCQ) | (ঘ) $5$ | $5^2+12^2=13^2$; if $12$, $13$ were the legs the third side would be $\sqrt{313}\approx 17.69$ (not $17$); $15$, $9$ do not work |
| ২ (MCQ) | (খ) $i$ ও $iii$ | $ii$ is false (equal area does not imply congruence — PDF p.291) |
| ৩ (MCQ) | (ক) $1$ | in an equilateral triangle the altitude bisects the base: $BD=\dfrac{2}{2}=1$ |
| ৪ (MCQ) | (খ) $\sqrt3$ | $AD=\sqrt{2^2-1^2}=\sqrt3$ |
| ৫ (ক) | $1:1$ | $AD\perp BC$ in equilateral $\triangle ABC$ ⇒ $BD=CD$, same height $AD$ |
| ৫ (খ) | proof (Apollonius) | $D$ midpoint of $PR$; draw $QE\perp PR$; checked with $P(-m,0)$, $R(m,0)$, $D(0,0)$, $Q(x,y)$: $PQ^2+QR^2=2(m^2+x^2+y^2)$ ✓ (can also be obtained by adding the results of অনুশীলনী ১৫ Q১২ and Q১৩ applied to $\triangle QDP$ and $\triangle QDR$) |
| ৫ (গ) | proof | equilateral: $PD=\dfrac12 PQ$, $QD\perp PR$ ⇒ $QD^2=PQ^2-\dfrac14PQ^2$ ⇒ $4QD^2=3PQ^2$ ✓ (or put $QR=PQ$, $PD=\dfrac12PQ$ in (খ)) |
| ৬ (ক) | $1:2$ | $b_1h=\dfrac12 b_2h$ ⇒ $b_1:b_2=1:2$ (same parallels ⇒ same height) |
| ৬ (খ) | $1:2$ | $a^2:(\sqrt2a)^2=a^2:2a^2$ |
| ৬ (গ) | $1:1$ | $\triangle ABD\cong\triangle ACD$ (RHS: $AB=AC$, $AD$ common) ⇒ equal areas |
| ৬ (ঘ) | $24$ বর্গ সে.মি. | other side $=\sqrt{10^2-8^2}=6$ সে.মি.; area $=\dfrac12\times8\times6$ |
