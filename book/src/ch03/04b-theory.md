### ঘনের যোগফল ও বিয়োগফল: সূত্র ৮ ও ৯

অনুসিদ্ধান্ত ৯ ও ১০-এর ডানপক্ষের দুই পদেই $(a+b)$ বা $(a-b)$ আছে। সেটি সাধারণ নিলেই $a^3+b^3$ ও $a^3-b^3$ গুণফল আকারে চলে আসে।

::: formula সূত্র ৮
$$a^3+b^3=(a+b)(a^2-ab+b^2)$$
:::

**প্রমাণ:**

$$\begin{aligned}
a^3+b^3 &= (a+b)^3-3ab(a+b) \qquad [\text{অনুসিদ্ধান্ত ৯}] \\
&= (a+b)\{(a+b)^2-3ab\} \\
&= (a+b)(a^2+2ab+b^2-3ab) \\
&= (a+b)(a^2-ab+b^2)
\end{aligned}$$

**(প্রমাণিত)**

::: formula সূত্র ৯
$$a^3-b^3=(a-b)(a^2+ab+b^2)$$
:::

**প্রমাণ:**

$$\begin{aligned}
a^3-b^3 &= (a-b)^3+3ab(a-b) \qquad [\text{অনুসিদ্ধান্ত ১০}] \\
&= (a-b)\{(a-b)^2+3ab\} \\
&= (a-b)(a^2-2ab+b^2+3ab) \\
&= (a-b)(a^2+ab+b^2)
\end{aligned}$$

**(প্রমাণিত)**

::: concept সূত্র ৯-এর ছবি
$a$ ধারের ঘনকের এক কোণ থেকে $b$ ধারের ছোট ঘনক কেটে নিলে ($a>b>0$) বাকি আয়তন $a^3-b^3$। বাকি অংশকে তিনটি আয়তাকার টুকরো করা যায়, আর তিনটিরই একটি ধার $(a-b)$:
$$\begin{aligned}
a^3-b^3 &= a^2(a-b)+ab(a-b)+b^2(a-b) \\
&= (a-b)(a^2+ab+b^2)
\end{aligned}$$
:::

::: fig চিত্র: $a^3-b^3$ আয়তনকে তিন টুকরো করা
<svg viewBox="0 0 640 250" width="540" class="anim">
<polygon points="64.0,62.7 174.0,62.7 205.0,40.4 95.0,40.4" class="fillA sA"/>
<polygon points="174.0,172.7 205.0,150.4 205.0,40.4 174.0,62.7" class="fillA sA"/>
<polygon points="64.0,172.7 174.0,172.7 174.0,62.7 64.0,62.7" class="fillA sA"/>
<polygon points="40.0,80.0 102.0,80.0 126.0,62.7 64.0,62.7" class="fillB sB"/>
<polygon points="102.0,190.0 126.0,172.7 126.0,62.7 102.0,80.0" class="fillB sB"/>
<polygon points="40.0,190.0 102.0,190.0 102.0,80.0 40.0,80.0" class="fillB sB"/>
<polygon points="102.0,128.0 150.0,128.0 174.0,110.7 126.0,110.7" class="fillC sC"/>
<polygon points="150.0,190.0 174.0,172.7 174.0,110.7 150.0,128.0" class="fillC sC"/>
<polygon points="102.0,190.0 150.0,190.0 150.0,128.0 102.0,128.0" class="fillC sC"/>
<line x1="150.0" y1="128.0" x2="150.0" y2="80.0" class="dash thin"/>
<line x1="102.0" y1="80.0" x2="150.0" y2="80.0" class="dash thin"/>
<line x1="150.0" y1="80.0" x2="174.0" y2="62.7" class="dash thin"/>
<text x="71.0" y="207.0" class="lbl" text-anchor="middle">a − b</text>
<text x="126.0" y="207.0" class="lbl" text-anchor="middle">b</text>
<text x="28.0" y="139.0" class="lbl" text-anchor="middle">a</text>
<text x="171.0" y="193.4" class="lbl" text-anchor="middle">b</text>
<text x="196.5" y="174.6" class="lbl" text-anchor="start">a − b</text>
<text x="118.0" y="234.0" class="bn b" text-anchor="middle">আয়তন a³ − b³</text>
<line x1="222.0" y1="125.0" x2="250.0" y2="125.0" class="arrow s1"/>
<polygon points="272.0,80.0 382.0,80.0 413.0,57.7 303.0,57.7" class="fillA sA s1"/>
<polygon points="382.0,190.0 413.0,167.7 413.0,57.7 382.0,80.0" class="fillA sA s1"/>
<polygon points="272.0,190.0 382.0,190.0 382.0,80.0 272.0,80.0" class="fillA sA s1"/>
<text x="330.0" y="234.0" class="num b tA s1" text-anchor="middle">a·a·(a − b)</text>
<polygon points="420.0,80.0 482.0,80.0 506.0,62.7 444.0,62.7" class="fillB sB s2"/>
<polygon points="482.0,190.0 506.0,172.7 506.0,62.7 482.0,80.0" class="fillB sB s2"/>
<polygon points="420.0,190.0 482.0,190.0 482.0,80.0 420.0,80.0" class="fillB sB s2"/>
<text x="454.0" y="234.0" class="num b tB s2" text-anchor="middle">a·b·(a − b)</text>
<polygon points="530.0,128.0 578.0,128.0 602.0,110.7 554.0,110.7" class="fillC sC s3"/>
<polygon points="578.0,190.0 602.0,172.7 602.0,110.7 578.0,128.0" class="fillC sC s3"/>
<polygon points="530.0,190.0 578.0,190.0 578.0,128.0 530.0,128.0" class="fillC sC s3"/>
<text x="557.0" y="234.0" class="num b tC s3" text-anchor="middle">b·b·(a − b)</text>
</svg>
:::

::: tip চিহ্ন মনে রাখার উপায়
প্রথম বন্ধনীর চিহ্ন বাঁ পাশের চিহ্নের **সমান**, দ্বিতীয় বন্ধনীর মাঝের পদের চিহ্ন তার **বিপরীত**, আর শেষ পদ $b^2$ **সর্বদা ধনাত্মক**।
:::

::: warn
সূত্র ৮ ও ৯-এর দ্বিতীয় বন্ধনীতে মাঝের পদ $ab$, $2ab$ নয়। $a^2-ab+b^2$ আর $(a-b)^2=a^2-2ab+b^2$ আলাদা রাশি।
:::

::: example অতিরিক্ত উদাহরণ: সূত্র ৮ ও ৯ দিয়ে গুণ
গুণফল নির্ণয় করো: (ক) $(2x+5)(4x^2-10x+25)$  (খ) $(3p-q)(9p^2+3pq+q^2)$

::: sol
**(ক)** $4x^2=(2x)^2$, $10x=2x\cdot5$, $25=5^2$; তাই $a=2x$, $b=5$ ধরে সূত্র ৮ খাটে।
$$\begin{aligned}
(2x+5)(4x^2-10x+25) &= (2x+5)\{(2x)^2-2x\cdot5+5^2\} \\
&= (2x)^3+5^3 \\
&= 8x^3+125
\end{aligned}$$

**(খ)** $a=3p$, $b=q$ ধরে সূত্র ৯:
$$\begin{aligned}
(3p-q)(9p^2+3pq+q^2) &= (3p-q)\{(3p)^2+3p\cdot q+q^2\} \\
&= (3p)^3-q^3 \\
&= 27p^3-q^3
\end{aligned}$$
**উত্তর:** (ক) $8x^3+125$; (খ) $27p^3-q^3$
:::
:::

### মান নির্ণয়: কোন সূত্র কখন

মান নির্ণয়ের প্রশ্নে লক্ষ্য একটাই: চাওয়া রাশিকে দেওয়া যোগফল (বা বিয়োগফল) ও গুণফল দিয়ে প্রকাশ করা।

::: compare কী দেওয়া আছে, কী চাই
| দেওয়া আছে | চাই | যা ব্যবহার করবে |
|---|---|---|
| $a+b,\ ab$ | $a^3+b^3$ | $(a+b)^3-3ab(a+b)$ |
| $a-b,\ ab$ | $a^3-b^3$ | $(a-b)^3+3ab(a-b)$ |
| $a+b,\ ab$ | $a^2+b^2$ | $(a+b)^2-2ab$ |
| $a-b,\ ab$ | $(a+b)^2$ | $(a-b)^2+4ab$ |
| $a+b,\ ab$ | $(a-b)^2$ | $(a+b)^2-4ab$ |
:::

::: example উদাহরণ ১৫
$x-y=8$ এবং $xy=5$ হলে $x^3-y^3+8(x+y)^2$ এর মান কত?

::: sol
$x^3-y^3$ ও $(x+y)^2$ দুটিকেই $x-y$ ও $xy$ দিয়ে লিখি, তারপর মান বসাই।
$$\begin{aligned}
x^3-y^3+8(x+y)^2 &= (x-y)^3+3xy(x-y)+8\{(x-y)^2+4xy\} \\
&= 8^3+3\cdot5\cdot8+8(8^2+4\cdot5) \\
&= 512+120+8(64+20) \\
&= 632+8\times84 \\
&= 632+672 \\
&= 1304
\end{aligned}$$
**উত্তর:** $1304$
:::
:::

::: formula গুণফল ১ হলে: $a$ ও $\dfrac1a$-এর ঘন
$b=\dfrac1a$ হলে $ab=1$ $(a\neq0)$, তাই অনুসিদ্ধান্ত ৯ ও ১০ থেকে
$$a^3+\frac1{a^3}=\left(a+\frac1a\right)^3-3\left(a+\frac1a\right)$$
$$a^3-\frac1{a^3}=\left(a-\frac1a\right)^3+3\left(a-\frac1a\right)$$
:::

::: example উদাহরণ ১৬
$a=\sqrt3+\sqrt2$ হলে প্রমাণ করো যে, $a^3+\dfrac1{a^3}=18\sqrt3$।

::: sol
**ধাপ ১: $\dfrac1a$ নির্ণয়।** লব ও হরকে $(\sqrt3-\sqrt2)$ দিয়ে গুণ করে হর থেকে মূল সরাই।
$$\begin{aligned}
\frac1a &= \frac1{\sqrt3+\sqrt2} \\[4pt]
&= \frac{\sqrt3-\sqrt2}{(\sqrt3+\sqrt2)(\sqrt3-\sqrt2)} \\[4pt]
&= \frac{\sqrt3-\sqrt2}{(\sqrt3)^2-(\sqrt2)^2} \\[4pt]
&= \frac{\sqrt3-\sqrt2}{3-2}=\sqrt3-\sqrt2
\end{aligned}$$

**ধাপ ২: যোগফল।**
$$a+\frac1a=(\sqrt3+\sqrt2)+(\sqrt3-\sqrt2)=2\sqrt3$$

**ধাপ ৩: ঘনের সূত্র।**
$$\begin{aligned}
a^3+\frac1{a^3} &= \left(a+\frac1a\right)^3-3\cdot a\cdot\frac1a\left(a+\frac1a\right) \\
&= (2\sqrt3)^3-3\cdot2\sqrt3 \\
&= 8\cdot3\sqrt3-6\sqrt3 \qquad [\because (\sqrt3)^3=3\sqrt3] \\
&= 24\sqrt3-6\sqrt3 \\
&= 18\sqrt3
\end{aligned}$$
**(প্রমাণিত)**
:::
:::

::: example অতিরিক্ত উদাহরণ: বিয়োগের রূপ
$x-\dfrac1x=3$ হলে $x^3-\dfrac1{x^3}$ এর মান নির্ণয় করো।

::: sol
$$\begin{aligned}
x^3-\frac1{x^3} &= \left(x-\frac1x\right)^3+3\cdot x\cdot\frac1x\left(x-\frac1x\right) \\
&= 3^3+3\cdot3 \\
&= 27+9=36
\end{aligned}$$
**উত্তর:** $36$
:::
:::

::: example উদাহরণ ১৭
$x+y=5$, $xy=6$ এবং $x>y$ হলে মান নির্ণয় করো:

(ক) $2(x^2+y^2)$  (খ) $x^3-y^3-3(x^2+y^2)$  (গ) $x^5+y^5$

::: sol
**(ক)**
$$\begin{aligned}
2(x^2+y^2) &= 2\{(x+y)^2-2xy\} \\
&= 2(5^2-2\cdot6) \\
&= 2\times13=26
\end{aligned}$$

**(খ)** $x^3-y^3$-এর জন্য আগে $x-y$ দরকার।
$$(x-y)^2=(x+y)^2-4xy=5^2-4\cdot6=25-24=1$$
$x>y$ বলে $x-y$ ধনাত্মক, তাই $x-y=1$। আবার (ক) থেকে $x^2+y^2=13$।
$$\begin{aligned}
x^3-y^3-3(x^2+y^2) &= (x-y)^3+3xy(x-y)-3(x^2+y^2) \\
&= 1^3+3\cdot6\cdot1-3\cdot13 \\
&= 1+18-39 \\
&= -20
\end{aligned}$$

**(গ)** $x+y=5$ এবং $x-y=1$।

যোগ করে, $2x=6$, অর্থাৎ $x=3$; বিয়োগ করে, $2y=4$, অর্থাৎ $y=2$।
$$x^5+y^5=3^5+2^5=243+32=275$$

**উত্তর:** (ক) $26$; (খ) $-20$; (গ) $275$
:::
:::

::: tip $x$, $y$ বের না করেও $x^5+y^5$
$(x^2+y^2)(x^3+y^3)=x^5+y^5+x^2y^2(x+y)$, তাই
$$x^5+y^5=(x^2+y^2)(x^3+y^3)-(xy)^2(x+y)$$
উদাহরণ ১৭-এ $x^3+y^3=5^3-3\cdot6\cdot5=35$; সুতরাং
$$x^5+y^5=13\times35-6^2\times5=455-180=275$$
$x$, $y$ পূর্ণসংখ্যা না হলে এই পথই সহজ।
:::

::: warn
$(x-y)^2=1$ থেকে $x-y=\pm1$ — দুটি মান হয়। কোনটি নেবে তা শর্ত ($x>y$ বা $x<y$) দেখে ঠিক করো এবং উত্তরে কারণটি লেখো।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৫৩)
(ক) $x=-2$ হলে $27x^3-54x^2+36x-8$ এর মান কত?

(খ) $a+b=5$ এবং $ab=6$ হলে $a^3+b^3+4(a-b)^2$ এর মান নির্ণয় করো।

(গ) $x=\sqrt5+\sqrt3$ হলে $x^3+\dfrac8{x^3}$ এর মান নির্ণয় করো।

::: sol
**(ক)** প্রান্তের পদ $27x^3=(3x)^3$ ও $8=2^3$; চিহ্ন $+\,-\,+\,-$। মাঝের পদ $3\cdot(3x)^2\cdot2=54x^2$ ও $3\cdot3x\cdot2^2=36x$ মিলেছে।
$$\begin{aligned}
27x^3-54x^2+36x-8 &= (3x)^3-3\cdot(3x)^2\cdot2+3\cdot3x\cdot2^2-2^3 \\
&= (3x-2)^3 \\
&= \{3\times(-2)-2\}^3 \\
&= (-8)^3 \\
&= -512
\end{aligned}$$

**(খ)**
$$\begin{aligned}
a^3+b^3+4(a-b)^2 &= (a+b)^3-3ab(a+b)+4\{(a+b)^2-4ab\} \\
&= 5^3-3\cdot6\cdot5+4(5^2-4\cdot6) \\
&= 125-90+4(25-24) \\
&= 35+4 \\
&= 39
\end{aligned}$$

**(গ)** $\dfrac8{x^3}=\left(\dfrac2x\right)^3$, তাই $\dfrac1x$ নয়, সরাসরি $\dfrac2x$ বের করি।
$$\begin{aligned}
\frac2x &= \frac2{\sqrt5+\sqrt3} \\[4pt]
&= \frac{2(\sqrt5-\sqrt3)}{(\sqrt5+\sqrt3)(\sqrt5-\sqrt3)} \\[4pt]
&= \frac{2(\sqrt5-\sqrt3)}{5-3}=\sqrt5-\sqrt3
\end{aligned}$$
$$\therefore x+\frac2x=(\sqrt5+\sqrt3)+(\sqrt5-\sqrt3)=2\sqrt5$$
এখন $a=x$, $b=\dfrac2x$ ধরলে $ab=2$। অনুসিদ্ধান্ত ৯ থেকে,
$$\begin{aligned}
x^3+\frac8{x^3} &= \left(x+\frac2x\right)^3-3\cdot x\cdot\frac2x\left(x+\frac2x\right) \\
&= (2\sqrt5)^3-3\cdot2\cdot2\sqrt5 \\
&= 8\cdot5\sqrt5-12\sqrt5 \\
&= 40\sqrt5-12\sqrt5 \\
&= 28\sqrt5
\end{aligned}$$

**উত্তর:** (ক) $-512$; (খ) $39$; (গ) $28\sqrt5$
:::
:::
