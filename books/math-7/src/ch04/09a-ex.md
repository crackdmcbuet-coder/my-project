::: q ২৫
প্রথম রাশিকে দ্বিতীয় রাশি দ্বারা ভাগ করো: $2a^2b^2+5abd+3d^2,\ \ ab+d$
:::
::: sol
রাশি দুটি $a$-এর ঘাতের অধঃক্রমে (বড় ঘাত থেকে ছোট ঘাতে) সাজানো আছে। তাই সরাসরি ভাগ শুরু করি। প্রতিবার গুণফলের নিচে বন্ধনীতে বদলানো চিহ্ন লিখে বিয়োগ করব।

$$\def\arraystretch{1.35}
\phantom{ab+d\,\big)\;}
\begin{array}{rrr}
\mathllap{ab+d\,\big)\;}2a^2b^2 & {}+5abd & {}+3d^2\mathrlap{\;\big(\,2ab+3d} \\
2a^2b^2 & {}+2abd &  \\
(-) & (-) &  \\
\hline
 & 3abd & {}+3d^2 \\
 & 3abd & {}+3d^2 \\
 & (-) & (-) \\
\hline
 &  & 0
\end{array}
\phantom{\;\big(\,2ab+3d}$$

| ধাপ | ভাগ করি (প্রথম পদ ÷ প্রথম পদ) | ভাজক দিয়ে গুণ করি | বিয়োগ করলে থাকে |
|---|---|---|---|
| ১ম | $2a^2b^2\div ab=2ab$ | $2a^2b^2+2abd$ | $3abd+3d^2$ |
| ২য় | $3abd\div ab=3d$ | $3abd+3d^2$ | $0$ |

::: fig চিত্র: ক্ষেত্রফল দিয়ে দেখা — চার টুকরোর যোগফল $2a^2b^2+5abd+3d^2$
<svg viewBox="0 0 400 220" width="370" class="anim">
<rect x="110" y="45" width="150" height="90" class="fillA s2"/>
<rect x="260" y="45" width="90" height="90" class="fillB s3"/>
<rect x="110" y="135" width="150" height="60" class="fillC s4"/>
<rect x="260" y="135" width="90" height="60" class="fillD s5"/>
<text x="185" y="34" class="lbl s1" text-anchor="middle">ab</text>
<text x="305" y="34" class="lbl s1" text-anchor="middle">d</text>
<text x="96" y="95" class="lbl s1" text-anchor="end"><tspan class="num">2</tspan>ab</text>
<text x="96" y="170" class="lbl s1" text-anchor="end"><tspan class="num">3</tspan>d</text>
<text x="185" y="95" class="lbl s2" text-anchor="middle"><tspan class="num">2</tspan>a²b²</text>
<text x="305" y="95" class="lbl s3" text-anchor="middle"><tspan class="num">2</tspan>abd</text>
<text x="185" y="170" class="lbl s4" text-anchor="middle"><tspan class="num">3</tspan>abd</text>
<text x="305" y="170" class="lbl s5" text-anchor="middle"><tspan class="num">3</tspan>d²</text>
<text x="230" y="14" class="bn tA s1" text-anchor="middle">ভাজক</text>
<text x="34" y="135" class="bn tB s1" text-anchor="middle">ভাগফল</text>
</svg>
:::

আয়তক্ষেত্রের এক বাহু ভাজক $ab+d$, অন্য বাহু ভাগফল $2ab+3d$। ভিতরের চার টুকরো যোগ করলে ভাজ্য ফিরে আসে: $2abd+3abd=5abd$।

**যাচাই:** ভাজক × ভাগফল
$$\begin{aligned}
&(ab+d)(2ab+3d) \\
&= 2ab(ab+d)+3d(ab+d) \\
&= 2a^2b^2+2abd+3abd+3d^2 \\
&= 2a^2b^2+5abd+3d^2
\end{aligned}$$
যা ভাজ্যের সমান।

**উত্তর:** $2ab+3d$
:::

::: q ২৬
প্রথম রাশিকে দ্বিতীয় রাশি দ্বারা ভাগ করো: $x^4y^4-1,\ \ x^2y^2+1$
:::
::: sol
রাশি দুটি $x$-এর ঘাতের অধঃক্রমে সাজানো আছে। ভাজ্যে $x^2y^2$-এর পদ নেই, তাই মাঝের ঘরটি ফাঁকা রাখি।

$$\def\arraystretch{1.35}
\phantom{x^2y^2+1\,\big)\;}
\begin{array}{rrr}
\mathllap{x^2y^2+1\,\big)\;}x^4y^4 &  & {}-1\mathrlap{\;\big(\,x^2y^2-1} \\
x^4y^4 & {}+x^2y^2 &  \\
(-) & (-) &  \\
\hline
 & {}-x^2y^2 & {}-1 \\
 & {}-x^2y^2 & {}-1 \\
 & (+) & (+) \\
\hline
 &  & 0
\end{array}
\phantom{\;\big(\,x^2y^2-1}$$

| ধাপ | ভাগ করি (প্রথম পদ ÷ প্রথম পদ) | ভাজক দিয়ে গুণ করি | বিয়োগ করলে থাকে |
|---|---|---|---|
| ১ম | $x^4y^4\div x^2y^2=x^2y^2$ | $x^4y^4+x^2y^2$ | $-x^2y^2-1$ |
| ২য় | $-x^2y^2\div x^2y^2=-1$ | $-x^2y^2-1$ | $0$ |

১ম ধাপে $x^2y^2$-এর ফাঁকা ঘর থেকে $x^2y^2$ বিয়োগ হয়েছে: $0-x^2y^2=-x^2y^2$।

**যাচাই:** ভাজক × ভাগফল
$$\begin{aligned}
&(x^2y^2+1)(x^2y^2-1) \\
&= x^2y^2(x^2y^2+1)-(x^2y^2+1) \\
&= x^4y^4+x^2y^2-x^2y^2-1 \\
&= x^4y^4-1
\end{aligned}$$
যা ভাজ্যের সমান।

**উত্তর:** $x^2y^2-1$
:::

::: q ২৭
প্রথম রাশিকে দ্বিতীয় রাশি দ্বারা ভাগ করো: $1-x^6,\ \ 1-x+x^2$
:::
::: sol
এখানে দুটি রাশিই $x$-এর ঘাতের **ঊর্ধ্বক্রমে** (ছোট ঘাত থেকে বড় ঘাতে) সাজানো আছে। দুটিই একই ক্রমে থাকলে এভাবেই ভাগ করা যায়। ভাজ্যে $x$ থেকে $x^5$ পর্যন্ত কোনো পদ নেই, তাই সেই ঘরগুলো ফাঁকা থাকে।

$$\def\arraystretch{1.35}
\phantom{1-x+x^2\,\big)\;}
\begin{array}{rrrrrrr}
\mathllap{1-x+x^2\,\big)\;}1 &  &  &  &  &  & {}-x^6\mathrlap{\;\big(\,1+x-x^3-x^4} \\
1 & {}-x & {}+x^2 &  &  &  &  \\
(-) & (+) & (-) &  &  &  &  \\
\hline
 & x & {}-x^2 &  &  &  & {}-x^6 \\
 & x & {}-x^2 & {}+x^3 &  &  &  \\
 & (-) & (+) & (-) &  &  &  \\
\hline
 &  &  & {}-x^3 &  &  & {}-x^6 \\
 &  &  & {}-x^3 & {}+x^4 & {}-x^5 &  \\
 &  &  & (+) & (-) & (+) &  \\
\hline
 &  &  &  & {}-x^4 & {}+x^5 & {}-x^6 \\
 &  &  &  & {}-x^4 & {}+x^5 & {}-x^6 \\
 &  &  &  & (+) & (-) & (+) \\
\hline
 &  &  &  &  &  & 0
\end{array}
\phantom{\;\big(\,1+x-x^3-x^4}$$

| ধাপ | ভাগ করি (প্রথম পদ ÷ প্রথম পদ) | ভাজক দিয়ে গুণ করি | বিয়োগ করলে থাকে |
|---|---|---|---|
| ১ম | $1\div 1=1$ | $1-x+x^2$ | $x-x^2-x^6$ |
| ২য় | $x\div 1=x$ | $x-x^2+x^3$ | $-x^3-x^6$ |
| ৩য় | $-x^3\div 1=-x^3$ | $-x^3+x^4-x^5$ | $-x^4+x^5-x^6$ |
| ৪র্থ | $-x^4\div 1=-x^4$ | $-x^4+x^5-x^6$ | $0$ |

::: tip অধঃক্রমে সাজালেও একই উত্তর
ভাজ্য $-x^6+1$ ও ভাজক $x^2-x+1$ লিখে ভাগ করলে ভাগফল আসে $-x^4-x^3+x+1$। এটি $1+x-x^3-x^4$-ই, শুধু পদগুলো উল্টো ক্রমে লেখা।
:::

**যাচাই:** ভাজক × ভাগফল
$$\begin{aligned}
&(1-x+x^2)(1+x-x^3-x^4) \\
&= (1-x+x^2)+x(1-x+x^2)-x^3(1-x+x^2)-x^4(1-x+x^2) \\
&= 1-x+x^2+x-x^2+x^3-x^3+x^4-x^5-x^4+x^5-x^6 \\
&= 1-x^6
\end{aligned}$$
যা ভাজ্যের সমান।

**উত্তর:** $1+x-x^3-x^4$
:::

::: q ২৮
প্রথম রাশিকে দ্বিতীয় রাশি দ্বারা ভাগ করো: $x^2-8abx+15a^2b^2,\ \ x-3ab$
:::
::: sol
রাশি দুটি $x$-এর ঘাতের অধঃক্রমে সাজানো আছে। $ab$-কে একটি সংখ্যার মতো ভাবলে ভাগটি সহজ হয়।

$$\def\arraystretch{1.35}
\phantom{x-3ab\,\big)\;}
\begin{array}{rrr}
\mathllap{x-3ab\,\big)\;}x^2 & {}-8abx & {}+15a^2b^2\mathrlap{\;\big(\,x-5ab} \\
x^2 & {}-3abx &  \\
(-) & (+) &  \\
\hline
 & {}-5abx & {}+15a^2b^2 \\
 & {}-5abx & {}+15a^2b^2 \\
 & (+) & (-) \\
\hline
 &  & 0
\end{array}
\phantom{\;\big(\,x-5ab}$$

| ধাপ | ভাগ করি (প্রথম পদ ÷ প্রথম পদ) | ভাজক দিয়ে গুণ করি | বিয়োগ করলে থাকে |
|---|---|---|---|
| ১ম | $x^2\div x=x$ | $x^2-3abx$ | $-5abx+15a^2b^2$ |
| ২য় | $-5abx\div x=-5ab$ | $-5abx+15a^2b^2$ | $0$ |

চিহ্ন খেয়াল করো: ১ম ধাপে $-8abx-(-3abx)=-8abx+3abx=-5abx$। ২য় ধাপে $(-5ab)\times(-3ab)=+15a^2b^2$।

**যাচাই:** ভাজক × ভাগফল
$$\begin{aligned}
&(x-3ab)(x-5ab) \\
&= x(x-3ab)-5ab(x-3ab) \\
&= x^2-3abx-5abx+15a^2b^2 \\
&= x^2-8abx+15a^2b^2
\end{aligned}$$
যা ভাজ্যের সমান।

**উত্তর:** $x-5ab$
:::

::: q ২৯
প্রথম রাশিকে দ্বিতীয় রাশি দ্বারা ভাগ করো: $x^3y-2x^2y^2+axy,\ \ x^2-2xy+a$
:::
::: sol
রাশি দুটি $x$-এর ঘাতের অধঃক্রমে সাজানো আছে।

$$\def\arraystretch{1.35}
\phantom{x^2-2xy+a\,\big)\;}
\begin{array}{rrr}
\mathllap{x^2-2xy+a\,\big)\;}x^3y & {}-2x^2y^2 & {}+axy\mathrlap{\;\big(\,xy} \\
x^3y & {}-2x^2y^2 & {}+axy \\
(-) & (+) & (-) \\
\hline
 &  & 0
\end{array}
\phantom{\;\big(\,xy}$$

প্রথম পদ ভাগ: $x^3y\div x^2=xy$। এটি দিয়ে পুরো ভাজককে গুণ করলে $x^3y-2x^2y^2+axy$, যা ভাজ্যের সমান। তাই ভাগশেষ $0$।

**যাচাই:** $xy(x^2-2xy+a)=x^3y-2x^2y^2+axy$, যা ভাজ্যের সমান।

**উত্তর:** $xy$
:::

::: q ৩০
প্রথম রাশিকে দ্বিতীয় রাশি দ্বারা ভাগ করো: $a^2bc+b^2ca+c^2ab,\ \ a+b+c$
:::
::: sol
গুণের বিনিময়বিধি অনুসারে $b^2ca=ab^2c$ এবং $c^2ab=abc^2$। তাই ভাজ্যকে $a$-এর ঘাতের অধঃক্রমে লেখা যায় $a^2bc+ab^2c+abc^2$।

$$\def\arraystretch{1.35}
\phantom{a+b+c\,\big)\;}
\begin{array}{rrr}
\mathllap{a+b+c\,\big)\;}a^2bc & {}+ab^2c & {}+abc^2\mathrlap{\;\big(\,abc} \\
a^2bc & {}+ab^2c & {}+abc^2 \\
(-) & (-) & (-) \\
\hline
 &  & 0
\end{array}
\phantom{\;\big(\,abc}$$

প্রথম পদ ভাগ: $a^2bc\div a=abc$। এটি দিয়ে পুরো ভাজককে গুণ করলে $a^2bc+ab^2c+abc^2$, যা ভাজ্যের সমান। তাই ভাগশেষ $0$।

**যাচাই:** $abc(a+b+c)=a^2bc+ab^2c+abc^2$, যা ভাজ্যের সমান।

**উত্তর:** $abc$
:::
