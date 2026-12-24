### ডোমেন দেওয়া থাকলে রেঞ্জ নির্ণয়

রেঞ্জ হলো সব প্রতিবিম্বের সেট। ডোমেনে কয়েকটিমাত্র সদস্য থাকলে প্রত্যেককে সূত্রে বসাও, আর যা পাও তা সেটে লেখো। একই মান দুবার এলে একবারই লিখবে।

::: example উদাহরণ ২৭
$f:x\to 2x^2+1$ ফাংশনের ডোমেন $X=\{1,2,3\}$ হলে রেঞ্জ নির্ণয় করো।

::: sol
$$\begin{aligned}
f(1)&=2(1)^2+1=2+1=3\\
f(2)&=2(2)^2+1=8+1=9\\
f(3)&=2(3)^2+1=18+1=19
\end{aligned}$$
**উত্তর:** রেঞ্জ $f=\{3,9,19\}$
:::
:::

::: warn
$2x^2$ মানে $2\times x^2$; আগে বর্গ, পরে $2$ দিয়ে গুণ। তাই $2(3)^2=2\times9=18$। একে $(2\times3)^2=36$ লিখলে ভুল হবে।
:::

### প্রতিবিম্ব ও প্রাক প্রতিবিম্ব থেকে হিসাব

::: cards কী জানা, কী চাই: তিন রকম প্রশ্ন
- **প্রতিবিম্ব চাই**
  $x$ জানা। সূত্রে $x$ এর মান বসিয়ে $f(x)$ বের করো।
- **প্রাক প্রতিবিম্ব চাই**
  $f(x)$ এর মান জানা। $f(x)=$ সেই মান লিখে সমীকরণ সমাধান করে $x$ বের করো।
- **সূত্রের ধ্রুবক চাই**
  প্রতিটি দেওয়া প্রতিবিম্ব থেকে একটি সমীকরণ লেখো, তারপর সমীকরণগুলো একসাথে সমাধান করো।
:::

::: example উদাহরণ ২৮
$f:x\to mx+c$ ফাংশনের অধীনে $2$ ও $4$ এর প্রতিবিম্ব যথাক্রমে $7$ ও $-1$। নির্ণয় করো:

(ক) $m$ ও $c$ এর মান

(খ) $f$ এর অধীনে $5$ এর প্রতিবিম্ব

(গ) $f$ এর অধীনে $3$ এর প্রাক প্রতিবিম্ব

::: sol
**(ক)** $f(x)=mx+c$।

$f(2)=7$ থেকে, $2m+c=7 \quad\cdots(1)$

$f(4)=-1$ থেকে, $4m+c=-1 \quad\cdots(2)$

$(2)$ থেকে $(1)$ বিয়োগ করলে $c$ বাদ যায়:
$$\begin{aligned}
(4m+c)-(2m+c)&=-1-7\\
2m&=-8\\
m&=-4
\end{aligned}$$
$(1)$ এ $m=-4$ বসিয়ে,
$$\begin{aligned}
2(-4)+c&=7\\
c&=7+8=15
\end{aligned}$$
সুতরাং $m=-4,\ c=15$ এবং $f(x)=-4x+15$।

যাচাই: $(2)$ এর বামপক্ষ $=4(-4)+15=-1$, ঠিক আছে।

**(খ)** $f(5)=-4\times5+15=-20+15=-5$

**(গ)** $3$ এর প্রাক প্রতিবিম্ব $x$ হলে $f(x)=3$।
$$\begin{aligned}
-4x+15&=3\\
-4x&=3-15=-12\\
x&=3
\end{aligned}$$
যাচাই: $f(3)=-4\times3+15=3$, ঠিক আছে।

**উত্তর:** (ক) $m=-4,\ c=15$ (খ) $-5$ (গ) $3$
:::

::: fig চিত্র: $f(x)=-4x+15$; প্রতিবিম্ব পেতে তীরের দিকে, প্রাক প্রতিবিম্ব পেতে তীরের উল্টো দিকে যাও
<svg viewBox="0 0 330 170" width="300" class="anim">
<ellipse cx="95" cy="92" rx="34" ry="64" class="fillA sA"/>
<ellipse cx="235" cy="92" rx="34" ry="64" class="fillC sC"/>
<text x="95" y="20" class="lbl" text-anchor="middle">x</text>
<text x="235" y="20" class="lbl" text-anchor="middle"><tspan>f</tspan><tspan class="num">(</tspan>x<tspan class="num">)</tspan></text>
<text x="95" y="56.5" class="num" text-anchor="middle">2</text>
<text x="95" y="83.5" class="num" text-anchor="middle">3</text>
<text x="95" y="110.5" class="num" text-anchor="middle">4</text>
<text x="95" y="137.5" class="num" text-anchor="middle">5</text>
<text x="235" y="56.5" class="num" text-anchor="middle">7</text>
<text x="235" y="83.5" class="num" text-anchor="middle">3</text>
<text x="235" y="110.5" class="num" text-anchor="middle">−1</text>
<text x="235" y="137.5" class="num" text-anchor="middle">−5</text>
<line x1="108" y1="51.5" x2="216" y2="51.5" class="arrow thin s1"/>
<line x1="108" y1="105.5" x2="216" y2="105.5" class="arrow thin s2"/>
<line x1="108" y1="132.5" x2="216" y2="132.5" class="arrow hl s3"/>
<line x1="108" y1="78.5" x2="216" y2="78.5" class="arrow hl s4"/>
</svg>
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৬)
$F=\{(-2,4),(-1,1),(0,0),(1,1),(2,4)\}$ অন্বয়টি কি ফাংশন? এর ডোমেন ও রেঞ্জ নির্ণয় করো। সম্ভব হলে $F$ এর জন্য একটি সূত্র নির্ণয় করো।

::: sol
**ফাংশন কি না:** ক্রমজোড়গুলোর প্রথম অংশক $-2,-1,0,1,2$; সবগুলো ভিন্ন। অর্থাৎ প্রত্যেক প্রথম অংশকের প্রতিবিম্ব একটিই। তাই $F$ **একটি ফাংশন**।

**ডোমেন:** প্রথম অংশকগুলোর সেট, ডোম $F=\{-2,-1,0,1,2\}$।

**রেঞ্জ:** দ্বিতীয় অংশক $4,1,0,1,4$; পুনরাবৃত্তি বাদ দিয়ে রেঞ্জ $F=\{0,1,4\}$।

::: fig চিত্র: $F$ এর তীরচিত্র
<svg viewBox="0 0 320 180" width="300" class="anim">
<ellipse cx="90" cy="98" rx="36" ry="68" class="fillA sA"/>
<ellipse cx="230" cy="98" rx="36" ry="68" class="fillC sC"/>
<text x="90" y="22" class="bn" text-anchor="middle">ডোম <tspan class="lbl">F</tspan></text>
<text x="230" y="22" class="bn" text-anchor="middle">রেঞ্জ <tspan class="lbl">F</tspan></text>
<text x="90" y="55" class="num" text-anchor="middle">−2</text>
<text x="90" y="79" class="num" text-anchor="middle">−1</text>
<text x="90" y="103" class="num" text-anchor="middle">0</text>
<text x="90" y="127" class="num" text-anchor="middle">1</text>
<text x="90" y="151" class="num" text-anchor="middle">2</text>
<text x="230" y="79" class="num" text-anchor="middle">4</text>
<text x="230" y="103" class="num" text-anchor="middle">1</text>
<text x="230" y="127" class="num" text-anchor="middle">0</text>
<line x1="103" y1="50" x2="217" y2="74" class="arrow thin s1"/>
<line x1="103" y1="146" x2="217" y2="74" class="arrow thin s2"/>
<line x1="103" y1="74" x2="217" y2="98" class="arrow thin s3"/>
<line x1="103" y1="122" x2="217" y2="98" class="arrow thin s4"/>
<line x1="103" y1="98" x2="217" y2="122" class="arrow thin s5"/>
</svg>
:::

**সূত্র:** দ্বিতীয় অংশকগুলো প্রথম অংশকের বর্গ:
$$(-2)^2=4,\quad (-1)^2=1,\quad 0^2=0,\quad 1^2=1,\quad 2^2=4$$
সুতরাং $F(x)=x^2$, যেখানে $x\in\{-2,-1,0,1,2\}$।

**উত্তর:** $F$ ফাংশন; ডোম $F=\{-2,-1,0,1,2\}$, রেঞ্জ $F=\{0,1,4\}$, সূত্র $F(x)=x^2$।
:::
:::

### ডোমেন উল্লেখ না থাকলে

::: concept যন্ত্রে কোন কোন সংখ্যা দেওয়া চলে?
ফাংশনকে একটি যন্ত্র ভাবো: $x$ ঢোকালে $F(x)$ বের হয়। ক্যালকুলেটরে $1\div0$ বা $\sqrt{-4}$ চাপলে "Error" আসে, কারণ বাস্তব সংখ্যায় এদের মান নেই। যেসব $x$ দিলে যন্ত্র আটকায় না, তারাই ডোমেনে থাকে।
:::

একটি ফাংশন পুরোপুরি ঠিক করতে দুটি জিনিস লাগে: **ডোমেন**, আর ডোমেনের প্রত্যেক $x$ এর **একটিমাত্র** প্রতিবিম্ব $F(x)$। অনেক সময় শুধু সূত্র দেওয়া থাকে, ডোমেন বলা থাকে না। তখন নিচের নিয়ম ধরা হয়।

::: formula ডোমেন উহ্য থাকলে
যেসব বাস্তব সংখ্যা $x$ এর জন্য $F(x)$ নির্ধারিত (বাস্তব মান আছে), তাদের **সবগুলোর** সেটই $F$ এর ডোমেন:
$$\text{ডোম } F=\{x\in\mathbb{R}: F(x)\in\mathbb{R}\}$$
:::

::: compare সূত্র দেখে ডোমেন
| সূত্রে যা আছে | শর্ত | নমুনা | ডোমেন |
|---|---|---|---|
| বহুপদী রাশি | কোনো বাধা নেই | $2x^2+1$ | $\mathbb{R}$ |
| হরে $x$ | হর $\neq0$ | $\dfrac{1}{x+3}$ | $\mathbb{R}\setminus\{-3\}$ |
| বর্গমূলের ভেতরে $x$ | ভেতরের রাশি $\geq0$ | $\sqrt{1-x}$ | $x\leq1$ |
| হরে বর্গমূল | ভেতরের রাশি $>0$ | $\dfrac{1}{\sqrt{x}}$ | $x>0$ |
:::

::: example উদাহরণ ২৯
$F(x)=\sqrt{1-x}$ ফাংশনের ডোমেন নির্ণয় করো। $F(-3),\ F(0),\ F\left(\dfrac12\right),\ F(1),\ F(2)$ এর মধ্যে যেগুলো সংজ্ঞায়িত, সেগুলোর মান বের করো।

::: sol
**ডোমেন:** বর্গমূলের মান বাস্তব হয় যদি ও কেবল যদি ভেতরের রাশি অঋণাত্মক হয়:
$$\begin{aligned}
1-x&\geq0\\
1&\geq x\\
\text{অর্থাৎ } x&\leq1
\end{aligned}$$
$\therefore$ ডোম $F=\{x\in\mathbb{R}: x\leq1\}$

**মান:** $-3,\ 0,\ \dfrac12,\ 1$ চারটিই $1$ এর সমান বা ছোটো, তাই ডোমেনে আছে।
$$\begin{aligned}
F(-3)&=\sqrt{1-(-3)}=\sqrt4=2\\
F(0)&=\sqrt{1-0}=\sqrt1=1\\
F\left(\tfrac12\right)&=\sqrt{1-\tfrac12}=\sqrt{\tfrac12}=\frac{1}{\sqrt2}\\
F(1)&=\sqrt{1-1}=0
\end{aligned}$$
$2>1$, তাই $2\notin$ ডোম $F$; $F(2)$ **সংজ্ঞায়িত নয়** ($\sqrt{1-2}=\sqrt{-1}$ বাস্তব সংখ্যা নয়)।

**উত্তর:** ডোম $F=\{x\in\mathbb{R}:x\leq1\}$; $F(-3)=2,\ F(0)=1,\ F\left(\dfrac12\right)=\dfrac{1}{\sqrt2},\ F(1)=0$; $F(2)$ সংজ্ঞায়িত নয়।
:::

**রেঞ্জও দেখে নাও:** বর্গমূলের মান কখনো ঋণাত্মক নয়, তাই $F(x)\geq0$। আবার যেকোনো $y\geq0$ নিলে $x=1-y^2\leq1$ ডোমেনে থাকে এবং $F(1-y^2)=\sqrt{y^2}=y$। তাই রেঞ্জ $F=\{y\in\mathbb{R}: y\geq0\}$।

::: fig চিত্র: $F(x)=\sqrt{1-x}$; লেখচিত্র $x=1$ এ শুরু হয়ে কেবল বাম দিকে গেছে
<svg viewBox="0 0 390 175" width="380" class="anim">
<line x1="60" y1="130" x2="60" y2="50" class="grid"/>
<line x1="100" y1="130" x2="100" y2="50" class="grid"/>
<line x1="140" y1="130" x2="140" y2="50" class="grid"/>
<line x1="180" y1="130" x2="180" y2="50" class="grid"/>
<line x1="220" y1="130" x2="220" y2="50" class="grid"/>
<line x1="260" y1="130" x2="260" y2="50" class="grid"/>
<line x1="300" y1="130" x2="300" y2="50" class="grid"/>
<line x1="340" y1="130" x2="340" y2="50" class="grid"/>
<line x1="60" y1="130" x2="340" y2="130" class="grid"/>
<line x1="60" y1="90" x2="340" y2="90" class="grid"/>
<line x1="60" y1="50" x2="340" y2="50" class="grid"/>
<line x1="52" y1="130" x2="356" y2="130" class="axis arrow"/>
<line x1="220" y1="138" x2="220" y2="34" class="axis arrow"/>
<text x="364" y="135" class="lbl" text-anchor="middle">x</text>
<text x="232" y="42" class="lbl" text-anchor="middle">y</text>
<text x="60" y="145" class="num small" text-anchor="middle">−4</text>
<text x="100" y="145" class="num small" text-anchor="middle">−3</text>
<text x="140" y="145" class="num small" text-anchor="middle">−2</text>
<text x="180" y="145" class="num small" text-anchor="middle">−1</text>
<text x="260" y="145" class="num small" text-anchor="middle">1</text>
<text x="300" y="145" class="num small" text-anchor="middle">2</text>
<text x="340" y="145" class="num small" text-anchor="middle">3</text>
<text x="213" y="103" class="num small" text-anchor="end">1</text>
<text x="213" y="54" class="num small" text-anchor="end">2</text>
<text x="213" y="145" class="lbl small" text-anchor="middle">O</text>
<line x1="260" y1="130" x2="44" y2="130" class="thick sA arrow s2"/>
<path d="M260.0 130.0 L259.9 128.0 L259.6 126.0 L259.1 124.0 L258.4 122.0 L257.5 120.0 L256.4 118.0 L255.1 116.0 L253.6 114.0 L251.9 112.0 L250.0 110.0 L247.9 108.0 L245.6 106.0 L243.1 104.0 L240.4 102.0 L237.5 100.0 L234.4 98.0 L231.1 96.0 L227.6 94.0 L223.9 92.0 L220.0 90.0 L215.9 88.0 L211.6 86.0 L207.1 84.0 L202.4 82.0 L197.5 80.0 L192.4 78.0 L187.1 76.0 L181.6 74.0 L175.9 72.0 L170.0 70.0 L163.9 68.0 L157.6 66.0 L151.1 64.0 L144.4 62.0 L137.5 60.0 L130.4 58.0 L123.1 56.0 L115.6 54.0 L107.9 52.0 L100.0 50.0 L91.9 48.0 L83.6 46.0 L75.1 44.0 L66.4 42.0 L57.5 40.0 L48.4 38.0" pathLength="1" class="draw hl thick s4"/>
<circle cx="100" cy="50" r="3.5" class="dot s3"/>
<text x="100" y="40" class="num small s3" text-anchor="middle">(−3, 2)</text>
<circle cx="220" cy="90" r="3.5" class="dot s3"/>
<text x="242" y="82" class="num small s3" text-anchor="middle">(0, 1)</text>
<circle cx="260" cy="130" r="3.5" class="dot s3"/>
<text x="280" y="120" class="num small s3" text-anchor="middle">(1, 0)</text>
<text x="140" y="164" class="bn small tA b s2" text-anchor="middle">ডোমেন: x ≤ 1</text>
<text x="308" y="164" class="bn small tB b s2" text-anchor="middle">এখানে F(x) নেই</text>
</svg>
:::
:::

::: warn
- $\sqrt4=2$, $\pm2$ নয়। $\sqrt{\phantom{x}}$ চিহ্ন সব সময় অঋণাত্মক মূলটি বোঝায়; তা না হলে $F$ ফাংশনই থাকত না।
- $-x\geq-1$ কে $-1$ দিয়ে গুণ করলে অসমতার চিহ্ন উল্টে $x\leq1$ হয়, $x\geq1$ নয়।
:::

::: example উদাহরণ: হরে চলক থাকলে ডোমেন ও রেঞ্জ
$F(x)=\dfrac{1}{x+3}$ ফাংশনের ডোমেন ও রেঞ্জ নির্ণয় করো।

::: sol
**ডোমেন:** হর শূন্য হলে মান থাকে না। $x+3=0$ হয় যখন $x=-3$। তাই ডোম $F=\mathbb{R}\setminus\{-3\}$।

**রেঞ্জ:** ধরি $y=\dfrac{1}{x+3}$। কোন কোন $y$ পাওয়া সম্ভব, তা জানতে $x$ কে $y$ দিয়ে প্রকাশ করি:
$$\begin{aligned}
y(x+3)&=1\\
x+3&=\frac1y\qquad(y\neq0)\\
x&=\frac1y-3
\end{aligned}$$
$y=0$ হলে প্রথম লাইনটি $0=1$ হয়ে যায়, যা অসম্ভব। আর $y\neq0$ হলে $x=\dfrac1y-3$ পাওয়া যায়, যা কখনো $-3$ নয় (কারণ $\dfrac1y\neq0$), তাই ডোমেনেই থাকে।

**উত্তর:** ডোম $F=\mathbb{R}\setminus\{-3\}$, রেঞ্জ $F=\mathbb{R}\setminus\{0\}$
:::
:::

::: steps সূত্র থেকে ডোমেন ও রেঞ্জ
1. **বাধা খোঁজো:** হরে বা বর্গমূলের ভেতরে $x$ আছে কি না দেখো।
2. **ডোমেন লেখো:** হর $\neq0$ ও বর্গমূলের ভেতর $\geq0$ শর্ত সমাধান করো।
3. **$y=F(x)$ ধরো:** সমীকরণ থেকে $x$ কে $y$ দিয়ে প্রকাশ করো।
4. **রেঞ্জ লেখো:** যেসব $y$ এর জন্য ডোমেনে এমন $x$ আছে যে $F(x)=y$, তাদের সেটই রেঞ্জ। বর্গ করে $x$ বের করলে $y\geq0$ শর্তটি আলাদা করে মনে রাখো; যেমন $y=\sqrt{1-x}$ থেকে $x=1-y^2$, কিন্তু $y$ ঋণাত্মক হতে পারে না।
:::
