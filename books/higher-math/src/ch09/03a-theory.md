## ৯.৩ সূচকের সূত্রের প্রয়োগ

সূচকের সূত্রগুলো তোমার জানা হয়ে গেছে। এবার কাজ হলো কোন অঙ্কে কোনটি, কীভাবে লাগবে তা চেনা। এই অংশের প্রায় সব সমস্যা অল্প কয়েকটি কৌশলে সমাধান হয়।

::: cards অঙ্ক দেখে কৌশল চেনো
- **সমান ঘাত দেওয়া থাকলে**
  $a^x=b^y=c^z$ দেখলে সবগুলোকে $k$ ধরো, তারপর $a,b,c$ কে $k$ এর ঘাতে লেখো।
- **ভিত্তি মেলানো**
  দুই পক্ষকে একই ভিত্তির ঘাতে আনো, তারপর সূচক দুটি সমান করো।
- **প্রতিস্থাপন**
  সমীকরণে $a^{2x}$ ও $a^x$ দুটোই থাকলে $a^x=y$ ধরো; দ্বিঘাত সমীকরণ পাবে।
- **ঘন করা**
  $2^{\frac13}$, $2^{\frac23}$ এর মতো পদ থাকলে সেগুলো এক পাশে রেখে ঘন করো।
- **লব ও হরকে একই ঘাত দিয়ে গুণ**
  $\dfrac{1}{1+a^{y-z}+a^{y-x}}$ ধরনের ভগ্নাংশে লব ও হরকে $a^{-y}$ দিয়ে গুণ করো; বাকি ভগ্নাংশগুলোতেও নিজ নিজ ঘাত দিয়ে গুণ করলে সব হর সমান হয়।
- **চক্রীয় গুণফল**
  প্রতিটি অংশকে $x$ এর একটি ঘাতে আনো; সূচকগুলো যোগ করলে কাটাকাটি হয়ে $0$ হয়।
:::

::: formula সূচক তুলনার চারটি তথ্য
ভিত্তি ধনাত্মক হলে

| যদি | শর্ত | তবে |
|---|---|---|
| $a^x=1$ | $a>0,\ a\neq1$ | $x=0$ |
| $a^x=1$ | $a>0,\ x\neq0$ | $a=1$ |
| $a^x=a^y$ | $a>0,\ a\neq1$ | $x=y$ |
| $a^x=b^x$ | $a>0,\ b>0,\ x\neq0$ | $a=b$ |
:::

::: warn শর্ত $a\neq1$ কেন দরকার?
$1^3=1^7$, কিন্তু $3\neq7$। ভিত্তি $1$ হলে সূচক তুলনা করা যায় না। প্রমাণের অঙ্কে বইয়ে শর্তটি অনেক সময় লেখা থাকে না, ধরে নেওয়া হয়; উত্তরে তুমি "$a\neq1$" লিখে দেবে।
:::

### একই ভিত্তিতে ফিরে আসা

::: concept চক্র ঘুরে নিজের কাছে ফেরা
$a$ কে $x$ ঘাতে তুললে $b$, $b$ কে $y$ ঘাতে তুললে $c$, আবার $c$ কে $z$ ঘাতে তুললে $a$। পরপর তিনবার ঘাতে তোলা মানে একবারে $xyz$ ঘাতে তোলা, কারণ $(a^m)^n=a^{mn}$। পুরো চক্র শেষে সংখ্যাটি বদলায়নি, তাই মোট ঘাত অবশ্যই $1$।

যেমন $2^2=4$, $4^{\frac32}=8$, $8^{\frac13}=2$ এবং $2\times\dfrac32\times\dfrac13=1$।
:::

::: fig চিত্র: তিন ধাপে চক্র পূর্ণ, মোট ঘাত $xyz=1$
<svg viewBox="0 0 400 250" width="340" class="anim">
<circle cx="200" cy="50" r="24" class="fillA sA"/>
<text x="200" y="56" class="lbl big" text-anchor="middle">a</text>
<line x1="214.8" y1="70.2" x2="292.3" y2="175.8" pathLength="1" class="draw arrow s1"/>
<text x="270" y="116" class="bn s1" text-anchor="start">ঘাত x</text>
<circle cx="310" cy="200" r="24" class="fillB sB s2"/>
<text x="310" y="206" class="lbl big s2" text-anchor="middle">b</text>
<line x1="285" y1="200" x2="120" y2="200" pathLength="1" class="draw arrow s3"/>
<text x="200" y="224" class="bn s3" text-anchor="middle">ঘাত y</text>
<circle cx="90" cy="200" r="24" class="fillC sC s4"/>
<text x="90" y="206" class="lbl big s4" text-anchor="middle">c</text>
<line x1="104.8" y1="179.8" x2="182.3" y2="74.2" pathLength="1" class="draw arrow s5"/>
<text x="130" y="116" class="bn s5" text-anchor="end">ঘাত z</text>
<text x="200" y="152" class="num b tD s6" text-anchor="middle">xyz = 1</text>
</svg>
:::

::: example উদাহরণ ৯
$a^x=b$, $b^y=c$ এবং $c^z=a$ হলে দেখাও যে, $xyz=1$।

::: sol
এখানে $a,b,c$ ধনাত্মক এবং $1$ নয়। $a$ থেকে শুরু করে চক্রটি ঘুরি।

$$\begin{aligned}
a &= c^z \\
&= (b^y)^z = b^{yz} && [\because c=b^y] \\
&= (a^x)^{yz} = a^{xyz} && [\because b=a^x]
\end{aligned}$$

অর্থাৎ $a^1=a^{xyz}$। ভিত্তি একই এবং $a\neq1$, তাই সূচক সমান।

$\therefore xyz=1$ **(দেখানো হলো)**
:::
:::

::: example উদাহরণ ১০
$a^b=b^a$ হলে দেখাও যে, $\left(\dfrac ab\right)^{\frac ab}=a^{\frac ab-1}$। এ থেকে প্রমাণ করো যে, $a=2b$ হলে $b=2$।

::: sol
**প্রথম অংশ:** এখানে $a,b$ ধনাত্মক। ডানপক্ষে শুধু $a$ ভিত্তি আছে, তাই $b$ কে $a$ এর ঘাতে লিখতে হবে।

$a^b=b^a$ এর উভয়পক্ষের ঘাত $\dfrac1a$ নিলে $b=a^{\frac ba}$।

$$\begin{aligned}
\text{বামপক্ষ} &= \left(\frac ab\right)^{\frac ab} = \left(\frac{a}{a^{\frac ba}}\right)^{\frac ab} \\
&= \left(a^{1-\frac ba}\right)^{\frac ab} \\
&= a^{\left(1-\frac ba\right)\cdot\frac ab} \\
&= a^{\frac ab-1} = \text{ডানপক্ষ}
\end{aligned}$$

**(দেখানো হলো)**

**দ্বিতীয় অংশ:** $a=2b$ হলে $\dfrac ab=2$। প্রমাণিত সম্পর্কে বসাই।

$$\begin{aligned}
2^2 &= (2b)^{2-1} \\
4 &= 2b \\
b &= 2
\end{aligned}$$

**(প্রমাণিত)**

**যাচাই:** তখন $a=4$, আর $4^2=16=2^4$; শর্ত $a^b=b^a$ খাটে।
:::
:::

::: tip কোন ভিত্তিতে যাব?
যা প্রমাণ করতে হবে সেদিকে তাকাও। ডানপক্ষে যে অক্ষরটি ভিত্তি হয়ে আছে, বামপক্ষের বাকি সব অক্ষরকে তার ঘাতে লিখে ফেলো।
:::

::: example উদাহরণ ১১
$x^{x\sqrt x}=(x\sqrt x)^x$ হলে $x$ এর মান নির্ণয় করো।

::: sol
$\sqrt x$ আছে এবং $x$ নিজেই ভিত্তি, তাই $x>0$। প্রথমে ডানপক্ষের ভিত্তিকে $x$ এর ঘাতে আনি।

$$x\sqrt x = x^1\cdot x^{\frac12}=x^{\frac32}$$

$$\begin{aligned}
x^{x\sqrt x} &= \left(x^{\frac32}\right)^x \\
x^{x\sqrt x} &= x^{\frac32x}
\end{aligned}$$

**ভিত্তি $x\neq1$ হলে** সূচক দুটি সমান।

$$\begin{aligned}
x\sqrt x &= \frac32x \\
\sqrt x &= \frac32 && [x>0,\text{ তাই } x \text{ দিয়ে ভাগ করা যায়}] \\
x &= \frac94
\end{aligned}$$

**ভিত্তি $x=1$ হলে** বামপক্ষ $=1^1=1$ এবং ডানপক্ষ $=(1\cdot1)^1=1$। কাজেই $x=1$ মানটিও সমীকরণকে সিদ্ধ করে।

**উত্তর:** $x=\dfrac94$ অথবা $x=1$

(পাঠ্যবইয়ে শুধু $x=\dfrac94$ দেওয়া আছে; সেখানে $x\neq1$ ধরে সূচক তুলনা করা হয়েছে।)
:::
:::

::: warn চলকই যখন ভিত্তি
$x^m=x^n$ থেকে সরাসরি $m=n$ লিখলে $x=1$ সমাধানটি হারিয়ে যেতে পারে। ভিত্তিতে চলক থাকলে $x=1$ আলাদা করে বসিয়ে দেখো।
:::

### সমান ঘাত: সবগুলোকে $k$ ধরা

::: concept সবার জন্য একটি সাধারণ ভিত্তি
$a^x=b^y=c^z$ বলছে, তিনটি আলাদা ভিত্তি থেকে একই মান পাওয়া যাচ্ছে। সেই মানকে $k$ ধরলে $a$, $b$, $c$ তিনটিই $k$ এর ঘাত হয়ে যায়। তখন $a,b,c$ এর গুণ মানে $k$ এর সূচকগুলোর যোগ।

যেমন $8^2=4^3=2^6=64$। এখানে $k=64$, আর $8=64^{\frac12}$, $4=64^{\frac13}$, $2=64^{\frac16}$।
:::

::: steps $k$ পদ্ধতির ধাপ
1. **$k$ ধরো:** সমান রাশিগুলোর সাধারণ মানকে $k$ লেখো।
2. **উল্টে লেখো:** $a^x=k$ থেকে $a=k^{\frac1x}$; আর $a^{\frac1x}=k$ থেকে $a=k^x$।
3. **অন্য শর্তে বসাও:** $b^2=ac$ বা $abc=1$ এর মতো শর্তে মানগুলো বসিয়ে দুই পক্ষকে $k$ এর একটি করে ঘাতে আনো।
4. **সূচক সমান করো:** $k\neq1$ হলে সূচক দুটি সমান।
:::

::: example উদাহরণ ১২
$a^x=b^y=c^z$ এবং $b^2=ac$ হলে প্রমাণ করো যে, $\dfrac1x+\dfrac1z=\dfrac2y$।

::: sol
ধরি, $a^x=b^y=c^z=k$, যেখানে $k>0,\ k\neq1$ এবং $x,y,z$ কোনোটিই $0$ নয়।

$$a=k^{\frac1x},\qquad b=k^{\frac1y},\qquad c=k^{\frac1z}$$

এখন $b^2=ac$ শর্তে মান বসাই।

$$\begin{aligned}
\left(k^{\frac1y}\right)^2 &= k^{\frac1x}\cdot k^{\frac1z} \\
k^{\frac2y} &= k^{\frac1x+\frac1z}
\end{aligned}$$

$k\neq1$, তাই সূচক সমান।

$\therefore \dfrac1x+\dfrac1z=\dfrac2y$ **(প্রমাণিত)**
:::
:::

::: example উদাহরণ ১৪
$a^{\frac1x}=b^{\frac1y}=c^{\frac1z}$ এবং $abc=1$ হলে দেখাও যে, $x+y+z=0$।

::: sol
ধরি, $a^{\frac1x}=b^{\frac1y}=c^{\frac1z}=k$, যেখানে $k>0,\ k\neq1$।

প্রতিটিকে যথাক্রমে $x$, $y$, $z$ ঘাতে তুলি: $a=k^x$, $b=k^y$, $c=k^z$।

$$\begin{aligned}
abc &= 1 \\
k^x\cdot k^y\cdot k^z &= 1 \\
k^{x+y+z} &= k^0
\end{aligned}$$

$\therefore x+y+z=0$ **(দেখানো হলো)**
:::
:::

::: fig চিত্র: তিনটি রাশিকে একই ভিত্তি $k$-তে আনা (উদাহরণ ১৪)
<svg viewBox="0 0 440 210" width="400" class="anim">
<rect x="180" y="12" width="80" height="34" rx="6" class="fillD sD"/>
<text x="220" y="34" class="bn b tD" text-anchor="middle">ভিত্তি k</text>
<line x1="190" y1="48" x2="88" y2="82" class="arrow s1"/>
<line x1="220" y1="48" x2="220" y2="82" class="arrow s1"/>
<line x1="250" y1="48" x2="352" y2="82" class="arrow s1"/>
<rect x="30" y="86" width="100" height="34" rx="6" class="fillA sA s1"/>
<text x="80" y="109" class="lbl s1" text-anchor="middle">a = k<tspan dy="-6" font-size="11">x</tspan></text>
<rect x="170" y="86" width="100" height="34" rx="6" class="fillB sB s1"/>
<text x="220" y="109" class="lbl s1" text-anchor="middle">b = k<tspan dy="-6" font-size="11">y</tspan></text>
<rect x="310" y="86" width="100" height="34" rx="6" class="fillC sC s1"/>
<text x="360" y="109" class="lbl s1" text-anchor="middle">c = k<tspan dy="-6" font-size="11">z</tspan></text>
<line x1="80" y1="122" x2="160" y2="160" class="arrow s2"/>
<line x1="220" y1="122" x2="220" y2="160" class="arrow s2"/>
<line x1="360" y1="122" x2="280" y2="160" class="arrow s2"/>
<rect x="110" y="164" width="220" height="36" rx="6" class="fillW s2"/>
<text x="220" y="188" class="lbl s2" text-anchor="middle">abc = k<tspan dy="-6" font-size="11">x+y+z</tspan><tspan dy="6" class="num"> = 1 = </tspan><tspan>k</tspan><tspan dy="-6" font-size="11">0</tspan></text>
</svg>
:::

### চক্রীয় গুণফল

::: concept ঘুরে ঘুরে কাটাকাটি
$(b-c)+(c-a)+(a-b)$ যোগ করে দেখো: প্রতিটি অক্ষর একবার যোগ, একবার বিয়োগ হয়; তাই শেষে কিছুই থাকে না, যোগফল $0$ হয়। চক্রীয় গুণফলের অঙ্কে সূচকগুলো ঠিক এভাবেই $0$ হয়, আর $x^0=1$ বলে উত্তর $1$ আসে।
:::

::: example উদাহরণ ১৩
প্রমাণ করো যে, $\left(\dfrac{x^b}{x^c}\right)^{b+c}\times\left(\dfrac{x^c}{x^a}\right)^{c+a}\times\left(\dfrac{x^a}{x^b}\right)^{a+b}=1$।

::: sol
এখানে $x>0$। আগে প্রথম উৎপাদকটি সরল করি।

$$\left(\frac{x^b}{x^c}\right)^{b+c}=\left(x^{b-c}\right)^{b+c}=x^{(b-c)(b+c)}=x^{b^2-c^2}$$

একইভাবে বাকি দুটি $x^{c^2-a^2}$ ও $x^{a^2-b^2}$।

$$\begin{aligned}
\text{বামপক্ষ} &= x^{b^2-c^2}\times x^{c^2-a^2}\times x^{a^2-b^2} \\
&= x^{b^2-c^2+c^2-a^2+a^2-b^2} \\
&= x^0 = 1 = \text{ডানপক্ষ}
\end{aligned}$$

**(প্রমাণিত)**
:::
:::

::: tip সূচকে কোন সূত্র আসবে?
ভিতরে $x^{a-b}$ আর বাইরের ঘাত $a+b$ হলে সূচক $a^2-b^2$। বাইরের ঘাত $a^2+ab+b^2$ হলে সূচক $a^3-b^3$। দুই ক্ষেত্রেই তিনটি সূচকের যোগফল $0$।
:::
