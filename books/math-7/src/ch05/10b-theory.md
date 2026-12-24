### গ.সা.গু. নির্ণয়ের নিয়ম

::: steps গ.সা.গু. বের করার তিন ধাপ
1. **সাংখ্যিক সহগ:** রাশিগুলোর সংখ্যা-অংশের গ.সা.গু. পাটিগণিতের নিয়মে বের করো।
2. **মৌলিক উৎপাদক:** প্রতিটি রাশিকে মৌলিক উৎপাদকে ভাঙো। যে **অক্ষর বা বন্ধনীগুলো** সব রাশিতে আছে, সেগুলো বেছে নাও। (সংখ্যার মিল ১ম ধাপেই ধরা হয়ে গেছে, আবার ধরবে না।)
3. **গুণফল:** ১ম ধাপের গ.সা.গু. আর ২য় ধাপের সাধারণ উৎপাদকগুলো গুণ করো। এটিই নির্ণেয় গ.সা.গু.।
:::

::: example উদাহরণ ৩২
$8x^2yz^2$ ও $10x^3y^2z^3$ এর গ.সা.গু. নির্ণয় করো।

::: sol
**ধাপ ১ (সাংখ্যিক সহগ):** $8=2\times2\times2$ এবং $10=2\times5$। তাই $8$ ও $10$-এর গ.সা.গু. $2$।

**ধাপ ২ (উৎপাদক):** রাশি দুটি ভেঙে লিখি।
$$\begin{aligned}
8x^2yz^2 &= 2\times2\times2\times x\times x\times y\times z\times z \\
10x^3y^2z^3 &= 2\times5\times x\times x\times x\times y\times y\times z\times z\times z
\end{aligned}$$
দুটিতেই আছে: $x$ দুইবার, $y$ একবার, $z$ দুইবার। সংখ্যার মধ্যে মিল একটি $2$, যা ধাপ ১-এই পাওয়া গেছে।

::: fig চিত্র: একই উৎপাদক ওপর-নিচে মিলিয়ে সাজানো
<svg viewBox="0 0 540 180" width="520" class="anim">
<text x="78" y="34" class="num  s1" text-anchor="end">8x<tspan dy="-6" font-size="10">2</tspan><tspan dy="6">​</tspan>yz<tspan dy="-6" font-size="10">2</tspan><tspan dy="6">​</tspan></text>
<rect x="92" y="14" width="30" height="30" rx="5" class="fillB sB s1"/>
<text x="107" y="34" class="num tB s1" text-anchor="middle">2</text>
<rect x="128" y="14" width="30" height="30" rx="5" class="fillA sA s1"/>
<text x="143" y="34" class="num  s1" text-anchor="middle">2</text>
<rect x="164" y="14" width="30" height="30" rx="5" class="fillA sA s1"/>
<text x="179" y="34" class="num  s1" text-anchor="middle">2</text>
<rect x="236" y="14" width="30" height="30" rx="5" class="fillB sB s1"/>
<text x="251" y="34" class="lbl tB s1" text-anchor="middle">x</text>
<rect x="272" y="14" width="30" height="30" rx="5" class="fillB sB s1"/>
<text x="287" y="34" class="lbl tB s1" text-anchor="middle">x</text>
<rect x="344" y="14" width="30" height="30" rx="5" class="fillB sB s1"/>
<text x="359" y="34" class="lbl tB s1" text-anchor="middle">y</text>
<rect x="416" y="14" width="30" height="30" rx="5" class="fillB sB s1"/>
<text x="431" y="34" class="lbl tB s1" text-anchor="middle">z</text>
<rect x="452" y="14" width="30" height="30" rx="5" class="fillB sB s1"/>
<text x="467" y="34" class="lbl tB s1" text-anchor="middle">z</text>
<text x="78" y="78" class="num  s2" text-anchor="end">10x<tspan dy="-6" font-size="10">3</tspan><tspan dy="6">​</tspan>y<tspan dy="-6" font-size="10">2</tspan><tspan dy="6">​</tspan>z<tspan dy="-6" font-size="10">3</tspan><tspan dy="6">​</tspan></text>
<rect x="92" y="58" width="30" height="30" rx="5" class="fillB sB s2"/>
<text x="107" y="78" class="num tB s2" text-anchor="middle">2</text>
<rect x="200" y="58" width="30" height="30" rx="5" class="fillA sA s2"/>
<text x="215" y="78" class="num  s2" text-anchor="middle">5</text>
<rect x="236" y="58" width="30" height="30" rx="5" class="fillB sB s2"/>
<text x="251" y="78" class="lbl tB s2" text-anchor="middle">x</text>
<rect x="272" y="58" width="30" height="30" rx="5" class="fillB sB s2"/>
<text x="287" y="78" class="lbl tB s2" text-anchor="middle">x</text>
<rect x="308" y="58" width="30" height="30" rx="5" class="fillA sA s2"/>
<text x="323" y="78" class="lbl  s2" text-anchor="middle">x</text>
<rect x="344" y="58" width="30" height="30" rx="5" class="fillB sB s2"/>
<text x="359" y="78" class="lbl tB s2" text-anchor="middle">y</text>
<rect x="380" y="58" width="30" height="30" rx="5" class="fillA sA s2"/>
<text x="395" y="78" class="lbl  s2" text-anchor="middle">y</text>
<rect x="416" y="58" width="30" height="30" rx="5" class="fillB sB s2"/>
<text x="431" y="78" class="lbl tB s2" text-anchor="middle">z</text>
<rect x="452" y="58" width="30" height="30" rx="5" class="fillB sB s2"/>
<text x="467" y="78" class="lbl tB s2" text-anchor="middle">z</text>
<rect x="488" y="58" width="30" height="30" rx="5" class="fillA sA s2"/>
<text x="503" y="78" class="lbl  s2" text-anchor="middle">z</text>
<line x1="107" y1="92" x2="107" y2="112" class="hl arrow s3"/>
<rect x="92" y="116" width="30" height="30" rx="5" class="fillC sC s3"/>
<text x="107" y="136" class="num tC s3" text-anchor="middle">2</text>
<line x1="251" y1="92" x2="251" y2="112" class="hl arrow s3"/>
<rect x="236" y="116" width="30" height="30" rx="5" class="fillC sC s3"/>
<text x="251" y="136" class="lbl tC s3" text-anchor="middle">x</text>
<line x1="287" y1="92" x2="287" y2="112" class="hl arrow s3"/>
<rect x="272" y="116" width="30" height="30" rx="5" class="fillC sC s3"/>
<text x="287" y="136" class="lbl tC s3" text-anchor="middle">x</text>
<line x1="359" y1="92" x2="359" y2="112" class="hl arrow s3"/>
<rect x="344" y="116" width="30" height="30" rx="5" class="fillC sC s3"/>
<text x="359" y="136" class="lbl tC s3" text-anchor="middle">y</text>
<line x1="431" y1="92" x2="431" y2="112" class="hl arrow s3"/>
<rect x="416" y="116" width="30" height="30" rx="5" class="fillC sC s3"/>
<text x="431" y="136" class="lbl tC s3" text-anchor="middle">z</text>
<line x1="467" y1="92" x2="467" y2="112" class="hl arrow s3"/>
<rect x="452" y="116" width="30" height="30" rx="5" class="fillC sC s3"/>
<text x="467" y="136" class="lbl tC s3" text-anchor="middle">z</text>
<text x="78" y="136" class="bn tC s3" text-anchor="end">দুটিতেই আছে</text>
<text x="308" y="170" class="num tC b s4" text-anchor="middle">2 × x × x × y × z × z = 2x<tspan dy="-6" font-size="10">2</tspan><tspan dy="6">yz</tspan><tspan dy="-6" font-size="10">2</tspan></text>
</svg>
:::

**ধাপ ৩ (গুণফল):**
$$2\times x\times x\times y\times z\times z=2x^2yz^2$$

**যাচাই:** $8x^2yz^2\div2x^2yz^2=4$ এবং $10x^3y^2z^3\div2x^2yz^2=5xyz$। দুটিই নিঃশেষে বিভাজ্য। ভাগফল $4$ ও $5xyz$-এ আর কোনো মিল নেই, তাই এর চেয়ে বড় সাধারণ গুণনীয়ক পাওয়া যাবে না।

**উত্তর:** $2x^2yz^2$
:::
:::

::: tip সবচেয়ে ছোট ঘাতটি নাও
একপদী রাশিতে পুরোটা ভেঙে লেখার দরকার নেই। যে অক্ষর **সব রাশিতে** আছে, তার **সবচেয়ে ছোট ঘাত** নাও। $x^2$ ও $x^3$ থেকে $x^2$; $y$ ও $y^2$ থেকে $y$; $z^2$ ও $z^3$ থেকে $z^2$।

কারণ সহজ: একটিতে $x$ দুইবার আর অন্যটিতে তিনবার থাকলে দুটিতেই মিলবে মাত্র দুইবার।
:::

রাশিতে যোগ-বিয়োগ চিহ্ন থাকলে আগে সূত্র বা মধ্যপদ ভেঙে উৎপাদকে বিশ্লেষণ করতে হয়।

::: example উদাহরণ ৩৩
$2(a^2-b^2)$ ও $a^2-2ab+b^2$ এর গ.সা.গু. নির্ণয় করো।

::: sol
$$\begin{aligned}
\text{১ম রাশি} &= 2(a^2-b^2) \\
&= 2(a+b)(a-b) \\[4pt]
\text{২য় রাশি} &= a^2-2ab+b^2 \\
&= (a-b)^2 \\
&= (a-b)(a-b)
\end{aligned}$$

সাংখ্যিক সহগ $2$ ও $1$-এর গ.সা.গু. $1$।

::: fig চিত্র: দুই রাশির উৎপাদকের মিল
<svg viewBox="0 0 400 216" width="380" class="anim">
<circle cx="158" cy="110" r="76" pathLength="1" class="draw s1 sA"/>
<circle cx="242" cy="110" r="76" pathLength="1" class="draw s2 sB"/>
<text x="130" y="22" class="bn tA s1" text-anchor="middle">১ম রাশির উৎপাদক</text>
<text x="272" y="22" class="bn tB s2" text-anchor="middle">২য় রাশির উৎপাদক</text>
<text x="123" y="96" class="num s1" text-anchor="middle">2</text>
<text x="123" y="128" class="num s1" text-anchor="middle">(a + b)</text>
<text x="278" y="115" class="num s2" text-anchor="middle">(a − b)</text>
<text x="200" y="115" class="num tC b s3" text-anchor="middle">(a − b)</text>
<text x="200" y="205" class="bn tC s3" text-anchor="middle">মাঝের অংশই গ.সা.গু.</text>
</svg>
:::

$(a-b)$ প্রথম রাশিতে আছে একবার, দ্বিতীয়টিতে দুইবার। তাই মিল মাত্র একবার।

$\therefore$ গ.সা.গু. $=1\times(a-b)=a-b$

**উত্তর:** $a-b$
:::
:::

::: example উদাহরণ ৩৪
$x^2-4$, $2x+4$ ও $x^2+5x+6$ এর গ.সা.গু. নির্ণয় করো।

::: sol
**১ম রাশি:** দুই বর্গের অন্তর।
$$x^2-4=x^2-2^2=(x+2)(x-2)$$

**২য় রাশি:** $2$ সাধারণ উৎপাদক।
$$2x+4=2(x+2)$$

**৩য় রাশি:** গুণফল $6$, যোগফল $5$: সংখ্যা দুটি $2$ ও $3$।
$$\begin{aligned}
x^2+5x+6 &= x^2+2x+3x+6 \\
&= x(x+2)+3(x+2) \\
&= (x+2)(x+3)
\end{aligned}$$

সাংখ্যিক সহগ $1$, $2$ ও $1$-এর গ.সা.গু. $1$। তিনটিতেই আছে শুধু $(x+2)$।

$\therefore$ গ.সা.গু. $=1\times(x+2)=x+2$

**উত্তর:** $x+2$
:::
:::

সহগ আর বন্ধনী, দুটিতেই মিল থাকলে কী হয়, নিচের উদাহরণে দেখো।

::: example অতিরিক্ত উদাহরণ: সহগ ও বন্ধনী দুটিতেই মিল
$6a^2b+6ab^2$ ও $9a^2-9b^2$ এর গ.সা.গু. নির্ণয় করো।

::: sol
$$\begin{aligned}
6a^2b+6ab^2 &= 6ab(a+b) \\[4pt]
9a^2-9b^2 &= 9(a^2-b^2) \\
&= 9(a+b)(a-b)
\end{aligned}$$
সাংখ্যিক সহগ $6$ ও $9$-এর গ.সা.গু. $3$। সাধারণ উৎপাদক $(a+b)$। $a$ ও $b$ আলাদা উৎপাদক হিসেবে শুধু প্রথম রাশিতে আছে, তাই বাদ।

**উত্তর:** $3(a+b)$
:::
:::

::: warn যে তিনটি ভুল বেশি হয়
- **পদ কেটে মিল খোঁজা:** $x^2-4$ ও $x^2+5x+6$ দুটিতেই $x^2$ দেখা যায়, কিন্তু $x^2$ এখানে একটি **পদ**, উৎপাদক নয়। আগে উৎপাদকে ভাঙো, তারপর মেলাও।
- **দুটিতে মিললেই নেওয়া:** তিনটি রাশি থাকলে উৎপাদকটি **তিনটিতেই** থাকতে হবে।
- **মিল না পেয়ে $0$ লেখা:** $4x$ ও $9y$-এর কোনো সাধারণ মৌলিক উৎপাদক নেই। তখন গ.সা.গু. $1$, $0$ নয়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৮৩)
গ.সা.গু. নির্ণয় করো:

(১) $3x^3y^2,\ 2x^2y^3$

(২) $3xy,\ 6x^2y,\ 9xy^2$

(৩) $(x^2-25),\ (x-5)^2$

(৪) $x^2-9,\ x^2+7x+12,\ 3x+9$

::: sol
**(১)** সাংখ্যিক সহগ $3$ ও $2$-এর গ.সা.গু. $1$।
$$\begin{aligned}
3x^3y^2 &= 3\times x\times x\times x\times y\times y \\
2x^2y^3 &= 2\times x\times x\times y\times y\times y
\end{aligned}$$
দুটিতেই $x$ আছে দুইবার, $y$ আছে দুইবার।

$\therefore$ গ.সা.গু. $=1\times x\times x\times y\times y=x^2y^2$

**(২)** সাংখ্যিক সহগ $3$, $6$ ও $9$-এর গ.সা.গু. $3$।
$$\begin{aligned}
3xy &= 3\times x\times y \\
6x^2y &= 2\times3\times x\times x\times y \\
9xy^2 &= 3\times3\times x\times y\times y
\end{aligned}$$
তিনটিতেই $x$ একবার ও $y$ একবার আছে।

$\therefore$ গ.সা.গু. $=3\times x\times y=3xy$

**(৩)** দুটি রাশি উৎপাদকে ভাঙি।
$$\begin{aligned}
x^2-25 &= x^2-5^2 \\
&= (x+5)(x-5) \\[4pt]
(x-5)^2 &= (x-5)(x-5)
\end{aligned}$$
সাংখ্যিক সহগ দুটিই $1$। $(x-5)$ প্রথমটিতে একবার, দ্বিতীয়টিতে দুইবার আছে; তাই মিল একবার।

$\therefore$ গ.সা.গু. $=x-5$

**(৪)** তিনটি রাশি উৎপাদকে ভাঙি।
$$\begin{aligned}
x^2-9 &= x^2-3^2 \\
&= (x+3)(x-3) \\[4pt]
x^2+7x+12 &= x^2+3x+4x+12 \\
&= x(x+3)+4(x+3) \\
&= (x+3)(x+4) \\[4pt]
3x+9 &= 3(x+3)
\end{aligned}$$
সাংখ্যিক সহগ $1$, $1$ ও $3$-এর গ.সা.গু. $1$। তিনটিতেই আছে শুধু $(x+3)$।

$\therefore$ গ.সা.গু. $=x+3$

**উত্তর:** (১) $x^2y^2$; (২) $3xy$; (৩) $x-5$; (৪) $x+3$
:::
:::

::: tip উত্তর যাচাই করো
প্রতিটি রাশিকে তোমার গ.সা.গু. দিয়ে ভাগ করো। সব ভাগ মিলে গেলে, আর ভাগফলগুলোর মধ্যে সবার সাধারণ কোনো উৎপাদক ($1$ ছাড়া) না থাকলে উত্তর ঠিক। কাজ (৪)-এ ভাগফল $(x-3)$, $(x+4)$ ও $3$; কোনো মিল নেই।
:::
