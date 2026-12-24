### ফাংশন (Function)

::: concept ফাংশন যেন একটি যন্ত্র
জুসের যন্ত্রে আম দিলে আমের জুসই বের হয়; একই আম দিয়ে একবার আমের, আরেকবার লেবুর জুস পাওয়া যায় না। ফাংশনও তেমন: একটি নিয়ম, যাতে $x$-এর একটি মান দিলে $y$-এর **একটিমাত্র** নির্দিষ্ট মান পাওয়া যায়।

যেমন নিয়মটি যদি হয় "$2$ যোগ করো", অর্থাৎ $y=x+2$, তবে $1$ দিলে $3$, $2$ দিলে $4$ এবং $3$ দিলে $5$।
:::

::: fig চিত্র: ফাংশন-যন্ত্র $y=f(x)=x+2$
<svg viewBox="0 0 440 140" width="400" class="anim">
<rect x="150" y="50" width="130" height="70" rx="12" class="fillD sD"/>
<text x="215" y="81" class="lbl b big tD" text-anchor="middle">f</text>
<text x="215" y="105" class="bn" text-anchor="middle">2 যোগ করো</text>
<line x1="84" y1="85" x2="142" y2="85" class="arrow sA s1"/>
<line x1="288" y1="85" x2="356" y2="85" class="arrow sB s2"/>
<text x="50" y="65" class="lbl tA s1" text-anchor="middle">x</text>
<text x="385" y="65" class="num tB s2" text-anchor="middle">y = x + 2</text>
<text x="50" y="91" class="num s1" text-anchor="middle">1, 2, 3</text>
<text x="385" y="91" class="num s2" text-anchor="middle">3, 4, 5</text>
<text x="50" y="115" class="bn small tA s1" text-anchor="middle">যা দিলে</text>
<text x="385" y="115" class="bn small tB s2" text-anchor="middle">যা পেলে</text>
</svg>
:::

$A=\{1,2,3\}$ থেকে $B=\{3,4,5\}$ সেটে এই নিয়মের তীরচিত্র আঁকলে দেখা যায়, $A$-এর প্রতিটি উপাদান থেকে ঠিক একটি করে তীর বের হয়েছে।

::: fig চিত্র: $y=x+2$ দিয়ে $A$ থেকে $B$ সেটে ফাংশন
<svg viewBox="0 0 340 220" width="320" class="anim">
<ellipse cx="90" cy="117.0" rx="42" ry="74.0" class="fillA sA"/>
<ellipse cx="250" cy="117.0" rx="42" ry="74.0" class="fillB sB"/>
<text x="90" y="80" class="num" text-anchor="middle">1</text>
<text x="90" y="122" class="num" text-anchor="middle">2</text>
<text x="90" y="164" class="num" text-anchor="middle">3</text>
<text x="250" y="80" class="num" text-anchor="middle">3</text>
<text x="250" y="122" class="num" text-anchor="middle">4</text>
<text x="250" y="164" class="num" text-anchor="middle">5</text>
<line x1="104.0" y1="75.0" x2="234.0" y2="75.0" class="arrow hl s2"/>
<line x1="104.0" y1="117.0" x2="234.0" y2="117.0" class="arrow hl s3"/>
<line x1="104.0" y1="159.0" x2="234.0" y2="159.0" class="arrow hl s4"/>
<text x="90" y="211" class="lbl tA" text-anchor="middle">A</text>
<text x="250" y="211" class="lbl tB" text-anchor="middle">B</text>
<path d="M 104 34 Q 170 4 234 32" class="arrow sD s1"/>
<text x="170" y="38" class="lbl tD s1" text-anchor="middle">f</text>
</svg>
:::

::: formula ফাংশনের সংজ্ঞা
দুটি চলক $x$ ও $y$ যদি এমনভাবে সম্পর্কযুক্ত হয় যে, $x$-এর **যেকোনো একটি মানের জন্য $y$-এর একটিমাত্র মান** পাওয়া যায়, তবে $y$-কে $x$-এর **ফাংশন** বলে।

$x$-এর ফাংশনকে $y$, $f(x)$, $g(x)$, $F(x)$ ইত্যাদি দিয়ে প্রকাশ করা হয়।
:::

তীরচিত্র দেখে ফাংশন চেনার সময় শুধু *বাঁ দিকের* উপাদানগুলো দেখো: কোনো উপাদান থেকে দুটি তীর বের হলে সেটি ফাংশন নয়। ডান দিকের একটি উপাদানে একাধিক তীর এসে মিললে কোনো অসুবিধা নেই। আর নিয়মটিকে $A$ থেকে $B$ সেটে ফাংশন বলতে হলে $A$-এর প্রতিটি উপাদান থেকেই একটি তীর বের হতে হবে।

::: fig চিত্র: কোনটি ফাংশন, কোনটি নয়
<svg viewBox="0 0 570 206" width="540" class="anim">
<ellipse cx="45" cy="83.0" rx="27" ry="70.0" class="fillA sA"/>
<ellipse cx="145" cy="83.0" rx="27" ry="70.0" class="fillB sB"/>
<text x="45" y="50" class="num" text-anchor="middle">1</text>
<text x="45" y="88" class="num" text-anchor="middle">2</text>
<text x="45" y="126" class="num" text-anchor="middle">3</text>
<text x="145" y="50" class="num" text-anchor="middle">3</text>
<text x="145" y="88" class="num" text-anchor="middle">4</text>
<text x="145" y="126" class="num" text-anchor="middle">5</text>
<line x1="59.0" y1="45.0" x2="129.0" y2="45.0" class="arrow sC s1"/>
<line x1="59.0" y1="83.0" x2="129.0" y2="83.0" class="arrow sC s2"/>
<line x1="59.0" y1="121.0" x2="129.0" y2="121.0" class="arrow sC s3"/>
<text x="95" y="176" class="bn b tC s3" text-anchor="middle">ফাংশন</text>
<text x="95" y="196" class="bn small s3" text-anchor="middle">প্রতি x-এ একটি তীর</text>
<ellipse cx="235" cy="83.0" rx="27" ry="70.0" class="fillA sA"/>
<ellipse cx="335" cy="83.0" rx="27" ry="70.0" class="fillB sB"/>
<text x="235" y="50" class="num" text-anchor="middle">1</text>
<text x="235" y="88" class="num" text-anchor="middle">2</text>
<text x="235" y="126" class="num" text-anchor="middle">3</text>
<text x="335" y="50" class="num" text-anchor="middle">3</text>
<text x="335" y="88" class="num" text-anchor="middle">4</text>
<text x="335" y="126" class="num" text-anchor="middle">5</text>
<line x1="249.0" y1="45.0" x2="319.0" y2="45.0" class="arrow sC s4"/>
<line x1="248.1" y1="78.0" x2="320.0" y2="50.7" class="arrow sC s5"/>
<line x1="249.0" y1="121.0" x2="319.0" y2="121.0" class="arrow sC s6"/>
<text x="285" y="176" class="bn b tC s6" text-anchor="middle">ফাংশন</text>
<text x="285" y="196" class="bn small s6" text-anchor="middle">দুটি x-এর একই y, চলবে</text>
<ellipse cx="425" cy="83.0" rx="27" ry="70.0" class="fillA sA"/>
<ellipse cx="525" cy="83.0" rx="27" ry="70.0" class="fillB sB"/>
<text x="425" y="69" class="num" text-anchor="middle">1</text>
<text x="425" y="107" class="num" text-anchor="middle">2</text>
<text x="525" y="50" class="num" text-anchor="middle">3</text>
<text x="525" y="88" class="num" text-anchor="middle">4</text>
<text x="525" y="126" class="num" text-anchor="middle">5</text>
<line x1="438.8" y1="61.4" x2="509.3" y2="48.0" class="arrow hl s7"/>
<line x1="438.8" y1="66.6" x2="509.3" y2="80.0" class="arrow hl s8"/>
<line x1="438.8" y1="104.6" x2="509.3" y2="118.0" class="arrow hl s9"/>
<text x="475" y="176" class="bn b tB s9" text-anchor="middle">ফাংশন নয়</text>
<text x="475" y="196" class="bn small s9" text-anchor="middle">1 থেকে দুটি তীর</text>
</svg>
:::

::: compare অন্বয় বনাম ফাংশন
| বৈশিষ্ট্য | যেকোনো অন্বয় | ফাংশন |
|---|---|---|
| একটি $x$-এর জন্য $y$-এর মান | এক বা একাধিক হতে পারে | ঠিক একটি |
| একই প্রথম উপাদানের দুটি আলাদা জোড়া | থাকতে পারে | থাকতে পারে না |
| একই দ্বিতীয় উপাদানের দুটি আলাদা জোড়া | থাকতে পারে | থাকতে পারে |
| উদাহরণ | $\{(1,3),(1,4),(2,5)\}$ | $\{(1,3),(2,3),(3,5)\}$ |
| সম্পর্ক | সব অন্বয় ফাংশন নয় | সব ফাংশনই অন্বয় |
:::

::: example অতিরিক্ত উদাহরণ: ফাংশন কি না যাচাই
নিচের কোন অন্বয়টি ফাংশন? কারণসহ লেখো।

(i) $R_1=\{(-1,1),(0,0),(1,1)\}$&emsp;&emsp;(ii) $R_2=\{(4,2),(4,-2),(9,3)\}$

::: sol
(i) প্রথম উপাদানগুলো $-1, 0, 1$; কোনোটি দুবার আসেনি। তাই প্রতিটি $x$-এর জন্য $y$ একটিই। $R_1$ একটি ফাংশন। ($-1$ ও $1$ দুটির জন্যই $y=1$, এতে সমস্যা নেই।)

(ii) $x=4$-এর জন্য $y=2$ এবং $y=-2$, দুটি মান পাওয়া যাচ্ছে। তাই $R_2$ ফাংশন নয়।

**উত্তর:** $R_1$ ফাংশন, $R_2$ ফাংশন নয়।
:::
:::

### স্বাধীন চলক ও অধীন চলক

$y=x^2-2x+3$ ফাংশনটি নাও। $x$-এর মান তুমি নিজের ইচ্ছায় বেছে নিতে পারো, কিন্তু $x$ বেছে নেওয়ার পর $y$ কত হবে তা নিয়মটিই ঠিক করে দেয়।

| $x$ (ইচ্ছামতো) | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|
| $y=x^2-2x+3$ | $6$ | $3$ | $2$ | $3$ | $6$ |

::: cards দুই রকম চলক
- **স্বাধীন চলক**
  যার মান ইচ্ছামতো বসানো যায়। এখানে $x$।
- **অধীন চলক**
  যার মান স্বাধীন চলকের মানের ওপর নির্ভর করে। এখানে $y$।
:::

### ফাংশনের মান নির্ণয়

$f(x)$ লেখাটি পড়তে হয় "এফ অব এক্স"। $f(-1)$ মানে, নিয়মটিতে যেখানে যেখানে $x$ আছে, সবখানে $-1$ বসালে যে মান পাওয়া যায়।

::: example উদাহরণ ১৮
$f(x)=x^2-4x+3$ হলে $f(-1)$ নির্ণয় করো।

::: sol
সব $x$-এর জায়গায় $(-1)$ বসাই, বন্ধনীসহ:

$$\begin{aligned}
f(-1)&=(-1)^2-4(-1)+3\\
&=1+4+3\\
&=8
\end{aligned}$$

**উত্তর:** $f(-1)=8$
:::
:::

::: warn বন্ধনী ছাড়া বসালে ভুল হয়
- $(-1)^2=1$, কিন্তু $-1^2=-1$। ঋণাত্মক সংখ্যা সবসময় বন্ধনীতে বসাও।
- $f(x)$ মানে $f\times x$ নয়। এটি একটি মাত্র প্রতীক: "$x$-এ $f$-এর মান"।
:::

::: example উদাহরণ ১৯
$g(x)=x^3+ax^2-3x-6$ হলে $a$-এর কোন মানের জন্য $g(-2)=0$ হবে?

::: sol
$x=-2$ বসাই:

$$\begin{aligned}
g(-2)&=(-2)^3+a(-2)^2-3(-2)-6\\
&=-8+4a+6-6\\
&=4a-8
\end{aligned}$$

শর্ত অনুযায়ী $g(-2)=0$। সুতরাং

$$\begin{aligned}
4a-8&=0\\
4a&=8\\
a&=2
\end{aligned}$$

**যাচাই:** $a=2$ হলে $g(-2)=-8+2\times4+6-6=0$, শর্ত মিলেছে।

**উত্তর:** $a=2$
:::
:::

$x$-এর জায়গায় শুধু সংখ্যা নয়, অন্য কোনো রাশিও বসানো যায়; নিয়ম একই।

::: example অতিরিক্ত উদাহরণ: রাশি বসানো
$h(x)=\dfrac{x^2+1}{x}$ (যেখানে $x\neq0$) হলে দেখাও যে, $h\!\left(\dfrac1x\right)=h(x)$।

::: sol
সব $x$-এর জায়গায় $\dfrac1x$ বসাই। মনে রাখো, $\dfrac1x$ দিয়ে ভাগ করা মানে $x$ দিয়ে গুণ করা।

$$\begin{aligned}
h\!\left(\frac1x\right)&=\frac{\left(\dfrac1x\right)^2+1}{\dfrac1x}\\[4pt]
&=\left(\frac{1}{x^2}+1\right)\times x\\[4pt]
&=\frac{1+x^2}{x^2}\times x\\[4pt]
&=\frac{x^2+1}{x}=h(x)
\end{aligned}$$

$\therefore h\!\left(\dfrac1x\right)=h(x)$ **(দেখানো হলো)**
:::
:::

### ডোমেন (Domain) ও রেঞ্জ (Range)

::: concept কারা তীর ছুড়ল, কারা তীর পেল
তীরচিত্রে যেসব উপাদান থেকে তীর **বের হয়েছে**, তাদের সেট ডোমেন। যেসব উপাদানে তীর **এসে পৌঁছেছে**, তাদের সেট রেঞ্জ। যে উপাদানের গায়ে কোনো তীর নেই, সে কোনোটিতেই নেই।
:::

::: formula ডোমেন ও রেঞ্জ
$R$ যদি $A$ থেকে $B$ সেটে একটি অন্বয় হয় ($R\subseteq A\times B$), তবে

- $R$-এর ক্রমজোড়গুলোর **প্রথম** উপাদানসমূহের সেট হলো $R$-এর **ডোমেন**; লেখা হয় ডোম $R$।
- $R$-এর ক্রমজোড়গুলোর **দ্বিতীয়** উপাদানসমূহের সেট হলো $R$-এর **রেঞ্জ**; লেখা হয় রেঞ্জ $R$।

তাই ডোম $R\subseteq A$ এবং রেঞ্জ $R\subseteq B$।
:::

::: example উদাহরণ ২০
$S=\{(2,1),(2,2),(3,2),(4,5)\}$ অন্বয়টির ডোমেন ও রেঞ্জ নির্ণয় করো।

::: sol
ক্রমজোড়গুলোর প্রথম উপাদান যথাক্রমে $2,2,3,4$ এবং দ্বিতীয় উপাদান যথাক্রমে $1,2,2,5$।

সেটে একই উপাদান একবারই লেখা হয়। তাই প্রথম তালিকায় $2$ এবং দ্বিতীয় তালিকায়ও $2$ একবার করে লিখব।

**উত্তর:** ডোম $S=\{2,3,4\}$ এবং রেঞ্জ $S=\{1,2,5\}$
:::
:::

::: fig চিত্র: উদাহরণ ২০-এর অন্বয়, ডোমেন ও রেঞ্জ
<svg viewBox="0 0 340 196" width="330" class="anim">
<ellipse cx="90" cy="87.0" rx="42" ry="74.0" class="fillA sA"/>
<ellipse cx="250" cy="87.0" rx="42" ry="74.0" class="fillB sB"/>
<text x="90" y="50" class="num" text-anchor="middle">2</text>
<text x="90" y="92" class="num" text-anchor="middle">3</text>
<text x="90" y="134" class="num" text-anchor="middle">4</text>
<text x="250" y="50" class="num" text-anchor="middle">1</text>
<text x="250" y="92" class="num" text-anchor="middle">2</text>
<text x="250" y="134" class="num" text-anchor="middle">5</text>
<line x1="104.0" y1="45.0" x2="234.0" y2="45.0" class="arrow hl s1"/>
<line x1="103.5" y1="48.6" x2="234.5" y2="82.9" class="arrow hl s2"/>
<line x1="104.0" y1="87.0" x2="234.0" y2="87.0" class="arrow hl s3"/>
<line x1="104.0" y1="129.0" x2="234.0" y2="129.0" class="arrow hl s4"/>
<text x="90" y="182" class="bn tA s5" text-anchor="middle">ডোম S = {2, 3, 4}</text>
<text x="250" y="182" class="bn tB s6" text-anchor="middle">রেঞ্জ S = {1, 2, 5}</text>
</svg>
:::

::: example উদাহরণ ২১
$A=\{0,1,2,3\}$ এবং $R=\{(x,y): x\in A,\ y\in A \text{ এবং } y=x+1\}$ হলে $R$-কে তালিকা পদ্ধতিতে প্রকাশ করো এবং ডোম $R$ ও রেঞ্জ $R$ নির্ণয় করো।

::: sol
$A$-এর প্রতিটি $x$-এর জন্য $y=x+1$ বের করি, তারপর দেখি $y$-ও $A$-তে আছে কি না:

| $x$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|
| $y=x+1$ | $1$ | $2$ | $3$ | $4$ |
| $y\in A$ কি? | হ্যাঁ | হ্যাঁ | হ্যাঁ | না |

$4\notin A$, কাজেই $(3,4)\notin R$।

$$\therefore R=\{(0,1),(1,2),(2,3)\}$$

প্রথম উপাদানগুলো নিয়ে ডোম $R=\{0,1,2\}$, দ্বিতীয় উপাদানগুলো নিয়ে রেঞ্জ $R=\{1,2,3\}$।

**উত্তর:** $R=\{(0,1),(1,2),(2,3)\}$, ডোম $R=\{0,1,2\}$, রেঞ্জ $R=\{1,2,3\}$
:::
:::

::: fig চিত্র: $A$-এর অন্বয় $y=x+1$; $3$ থেকে তীর $A$-এর বাইরে চলে যায়
<svg viewBox="0 0 490 156" width="440" class="anim">
<circle cx="50" cy="90" r="17" class="fillA sA"/>
<text x="50" y="95" class="num" text-anchor="middle">0</text>
<circle cx="140" cy="90" r="17" class="fillA sA"/>
<text x="140" y="95" class="num" text-anchor="middle">1</text>
<circle cx="230" cy="90" r="17" class="fillA sA"/>
<text x="230" y="95" class="num" text-anchor="middle">2</text>
<circle cx="320" cy="90" r="17" class="fillA sA"/>
<text x="320" y="95" class="num" text-anchor="middle">3</text>
<circle cx="430" cy="90" r="17" class="dash s4"/>
<text x="430" y="95" class="num s4" text-anchor="middle">4</text>
<path d="M 58 72 Q 94 34 130 70" class="arrow hl s1"/>
<path d="M 148 72 Q 184 34 220 70" class="arrow hl s2"/>
<path d="M 238 72 Q 274 34 310 70" class="arrow hl s3"/>
<path d="M 328 72 Q 374 34 420 70" class="arrow dash s4"/>
<rect x="20" y="28" width="334" height="92" rx="14" class="thin"/>
<text x="187" y="142" class="num tA" text-anchor="middle">A = {0, 1, 2, 3}</text>
<text x="430" y="142" class="bn small tB s4" text-anchor="middle">4 ∉ A, তাই বাদ</text>
</svg>
:::

::: warn ডোমেন মানেই পুরো $A$ নয়
উদাহরণ ২১-এ $3\in A$, কিন্তু $3$ কোনো ক্রমজোড়ের প্রথম উপাদান নয়, তাই $3\notin$ ডোম $R$। একইভাবে $0\notin$ রেঞ্জ $R$। আগে $R$-কে তালিকা পদ্ধতিতে লেখো, তারপর সেখান থেকে ডোমেন ও রেঞ্জ পড়ে নাও।
:::

::: example অতিরিক্ত উদাহরণ: ফাংশনের রেঞ্জ
$f(x)=x^2$ ফাংশনের ডোমেন $\{-2,-1,0,1,2\}$ হলে রেঞ্জ নির্ণয় করো।

::: sol
| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|
| $f(x)=x^2$ | $4$ | $1$ | $0$ | $1$ | $4$ |

$f(x)$-এর মানগুলো $4,1,0,1,4$; পুনরাবৃত্তি বাদ দিলে থাকে $0,1,4$।

**উত্তর:** রেঞ্জ $=\{0,1,4\}$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৩৫)
(ক) $S=\{(-3,8),(-2,3),(-1,0),(0,-1),(1,0),(2,3)\}$ হলে $S$-এর ডোমেন ও রেঞ্জ নির্ণয় করো।

(খ) $S=\{(x,y): x,y\in A \text{ এবং } y-x=1\}$, যেখানে $A=\{-3,-2,-1,0\}$ হলে ডোম $S$ ও রেঞ্জ $S$ নির্ণয় করো।

::: sol
**(ক)** প্রথম উপাদানগুলো: $-3,-2,-1,0,1,2$। সব আলাদা।

দ্বিতীয় উপাদানগুলো: $8,3,0,-1,0,3$। এখানে $0$ ও $3$ দুবার করে আছে, একবার করে লিখব।

**উত্তর:** ডোম $S=\{-3,-2,-1,0,1,2\}$, রেঞ্জ $S=\{-1,0,3,8\}$

**(খ)** $y-x=1$ বা, $y=x+1$। $A$-এর প্রতিটি $x$-এর জন্য:

| $x$ | $-3$ | $-2$ | $-1$ | $0$ |
|---|---|---|---|---|
| $y=x+1$ | $-2$ | $-1$ | $0$ | $1$ |
| $y\in A$ কি? | হ্যাঁ | হ্যাঁ | হ্যাঁ | না |

$1\notin A$, তাই $(0,1)\notin S$।

$$\therefore S=\{(-3,-2),(-2,-1),(-1,0)\}$$

**উত্তর:** ডোম $S=\{-3,-2,-1\}$, রেঞ্জ $S=\{-2,-1,0\}$
:::
:::

::: steps ডোমেন ও রেঞ্জ বের করার ধাপ
1. **তালিকা করো:** অন্বয়টি শর্ত দিয়ে দেওয়া থাকলে আগে ক্রমজোড়গুলো লেখো।
2. **আলাদা করো:** প্রথম উপাদানগুলো এক জায়গায়, দ্বিতীয় উপাদানগুলো আরেক জায়গায় লেখো।
3. **পুনরাবৃত্তি বাদ দাও:** একই উপাদান একবার রেখে দুটি সেট লেখো: ডোম $R$ ও রেঞ্জ $R$।
:::
