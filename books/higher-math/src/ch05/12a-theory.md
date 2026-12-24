## ৫.৬ দুই চলকবিশিষ্ট সূচক সমীকরণ জোট

৫.৩ অনুচ্ছেদে সূচকে একটিমাত্র অজানা ছিল, তাই একটি সমীকরণই যথেষ্ট ছিল। এবার অজানা দুটি, $x$ ও $y$; তাই সমীকরণও লাগবে দুটি। দুটি সমীকরণকেই সিদ্ধ করে এমন প্রতিটি জোড়া $(x,y)$ জোটটির একটি **সমাধান**।

::: concept সূচক নামিয়ে আনলেই চেনা জোট
ধরো $2^x\cdot 2^y=2^5$ এবং $2^x\div 2^y=2^1$। দেখতে নতুন, কিন্তু দুই পাশের ভিত্তিই $2$। তাই শুধু সূচকের হিসাবটুকু দেখলেই চলে:

$$x+y=5,\qquad x-y=1$$

এ তো চেনা সরল সহসমীকরণ! সমাধান $x=3,\ y=2$। যাচাই: $2^3\cdot2^2=32=2^5$ এবং $2^3\div2^2=2$।

অর্থাৎ মূল কাজ একটাই — **ভিত্তি মিলিয়ে সূচকগুলোকে নিচে নামিয়ে আনা**। এরপর যা থাকে তা আগের শেখা বীজগণিত।
:::

::: formula যে নিয়মগুলো লাগবে
1. **ভিত্তি সমান হলে সূচক সমান:** $a>0,\ a\neq1$ হলে, $a^m=a^n$ থেকে $m=n$।
2. **সূচক সমান হলে ভিত্তি সমান:** $a>0,\ b>0,\ m\neq0$ হলে, $a^m=b^m$ থেকে $a=b$।
3. **ভিত্তি মেলানোর হাতিয়ার:** $a^m\cdot a^n=a^{m+n}$, $\ \dfrac{a^m}{a^n}=a^{m-n}$, $\ (a^m)^n=a^{mn}$, $\ a^{-n}=\dfrac1{a^n}$ (এখানে $a>0$; সূচক পূর্ণসংখ্যা হলে $a\neq0$ হলেই চলে)
:::

::: cards জোট দেখে ধরন চেনো
- **ভিত্তি সংখ্যা বা ধ্রুবক**
  যেমন $3^{3y-1}=9^{x+y}$। একই ভিত্তিতে এনে সূচক সমান করো; $x,y$ এর সাধারণ জোট পাবে। (উদাহরণ ২৭, ২৮, ৩১)
- **চলক ভিত্তিতেও, সূচকেও**
  যেমন $x^y=y^2$। একটি থেকে মান বসাও, অথবা দুই পক্ষে উপযুক্ত ঘাত নিয়ে একটি চলক সরাও। (উদাহরণ ২৯, ৩০)
- **লুকানো দ্বিঘাত বা পূর্ণবর্গ**
  যেমন $18y^x-y^{2x}=81$। $y^x$ কে একটি রাশি ধরো, আগে তার মান বের করো। (উদাহরণ ৩২)
- **দুই রকম ভিত্তির যোগ-বিয়োগ**
  যেমন $2^x+3^y=17$। $2^x=p,\ 3^y=q$ ধরো। (নিচের বাড়তি উদাহরণ)
:::

::: steps সমাধানের সাধারণ পথ
1. **ভিত্তি মেলাও:** $4,8,16$ কে $2$ এর ঘাতে, $9,27,81$ কে $3$ এর ঘাতে লেখো।
2. **সূচক সমান করো:** প্রতিটি সমীকরণ থেকে সূচকবিহীন একটি সমীকরণ পাও।
3. **জোট সমাধান করো:** আড়গুণন, অপনয়ন বা প্রতিস্থাপন — যেটি সহজ।
4. **জোড়া মেলাও:** প্রতিটি $x$ এর সাথে তার নিজের $y$ বসাও।
5. **যাচাই করো:** মূল দুটি সমীকরণেই মান বসিয়ে দেখো।
:::

### আড়গুণন পদ্ধতি: একটু মনে করি

সূচক নামিয়ে আনার পর প্রায়ই দুটি একঘাত (সরল) সমীকরণ পাওয়া যায়। এগুলো সমাধানের একটি দ্রুত উপায় আড়গুণন।

::: formula আড়গুণন পদ্ধতি
$a_1x+b_1y+c_1=0$ এবং $a_2x+b_2y+c_2=0$ হলে,

$$\frac{x}{b_1c_2-b_2c_1}=\frac{y}{c_1a_2-c_2a_1}=\frac{1}{a_1b_2-a_2b_1}$$

**শর্ত:** $a_1b_2-a_2b_1\neq0$; তখন সমাধান একটিই। (কোনো হর $0$ হলে তার উপরের চলকটির মান $0$ ধরা হয়।)
:::

**কেন সত্যি?** প্রথম সমীকরণকে $b_2$ দিয়ে, দ্বিতীয়টিকে $b_1$ দিয়ে গুণ করে বিয়োগ করলে $y$ চলে যায়:

$$\begin{aligned}
(a_1b_2-a_2b_1)x+(b_2c_1-b_1c_2) &= 0 \\
\therefore\ x &= \frac{b_1c_2-b_2c_1}{a_1b_2-a_2b_1}
\end{aligned}$$

একইভাবে $x$ সরিয়ে $y=\dfrac{c_1a_2-c_2a_1}{a_1b_2-a_2b_1}$ পাওয়া যায়। দুটি ফল একসাথে লিখলেই সূত্রটি।

::: fig চিত্র: আড়গুণনের ছক। মোটা (নিচে নামা) তিরের গুণফল থেকে ড্যাশ (উপরে ওঠা) তিরের গুণফল বিয়োগ করলে $x$, $y$ ও $1$ এর হর মেলে
<svg viewBox="0 0 500 215" width="430" class="anim">
<circle cx="70" cy="40" r="19" class="fillW s1"/><text x="70" y="45" class="lbl s1" text-anchor="middle">b<tspan dy="4" font-size="10">1</tspan></text>
<circle cx="70" cy="130" r="19" class="fillW s1"/><text x="70" y="135" class="lbl s1" text-anchor="middle">b<tspan dy="4" font-size="10">2</tspan></text>
<circle cx="190" cy="40" r="19" class="fillA s1"/><text x="190" y="45" class="lbl s1" text-anchor="middle">c<tspan dy="4" font-size="10">1</tspan></text>
<circle cx="190" cy="130" r="19" class="fillA s1"/><text x="190" y="135" class="lbl s1" text-anchor="middle">c<tspan dy="4" font-size="10">2</tspan></text>
<circle cx="310" cy="40" r="19" class="fillA s1"/><text x="310" y="45" class="lbl s1" text-anchor="middle">a<tspan dy="4" font-size="10">1</tspan></text>
<circle cx="310" cy="130" r="19" class="fillA s1"/><text x="310" y="135" class="lbl s1" text-anchor="middle">a<tspan dy="4" font-size="10">2</tspan></text>
<circle cx="430" cy="40" r="19" class="fillW s1"/><text x="430" y="45" class="lbl s1" text-anchor="middle">b<tspan dy="4" font-size="10">1</tspan></text>
<circle cx="430" cy="130" r="19" class="fillW s1"/><text x="430" y="135" class="lbl s1" text-anchor="middle">b<tspan dy="4" font-size="10">2</tspan></text>
<line x1="86" y1="52" x2="173" y2="117" class="sA arrow thick s2"/>
<line x1="86" y1="118" x2="173" y2="53" class="sA arrow dash s2"/>
<rect x="105.0" y="165" width="50" height="32" rx="6" class="fillA sA s2"/><text x="130.0" y="186" class="lbl tA b s2" text-anchor="middle">x</text>
<line x1="206" y1="52" x2="293" y2="117" class="sB arrow thick s3"/>
<line x1="206" y1="118" x2="293" y2="53" class="sB arrow dash s3"/>
<rect x="225.0" y="165" width="50" height="32" rx="6" class="fillB sB s3"/><text x="250.0" y="186" class="lbl tB b s3" text-anchor="middle">y</text>
<line x1="326" y1="52" x2="413" y2="117" class="sC arrow thick s4"/>
<line x1="326" y1="118" x2="413" y2="53" class="sC arrow dash s4"/>
<rect x="345.0" y="165" width="50" height="32" rx="6" class="fillC sC s4"/><text x="370.0" y="186" class="num tC b s4" text-anchor="middle">1</text>
</svg>
:::

::: tip ছকটি মনে রাখার উপায়
সহগগুলো $b,\ c,\ a,\ b$ ক্রমে দুই সারিতে লেখো — শুরুও $b$ দিয়ে, শেষও $b$ দিয়ে। লেখার আগে দেখে নাও দুটি সমীকরণেরই ডানপক্ষ $0$ কি না; না হলে $c_1,c_2$ এর চিহ্ন উল্টে যাবে।
:::

### ধরন ১: একই ভিত্তিতে এনে একঘাত জোট

::: example উদাহরণ ২৭
সমাধান করো: $a^{x+2}\cdot a^{2y+1}=a^{10},\quad a^{2x}\cdot a^{y+1}=a^{9}\quad (a\neq1)$

::: sol
দুটি সমীকরণেই ভিত্তি $a$। গুণের সময় সূচক যোগ হয়।

**প্রথম সমীকরণ থেকে:**
$$\begin{aligned}
a^{(x+2)+(2y+1)} &= a^{10} \\
\text{বা, } a^{x+2y+3} &= a^{10} \\
\text{বা, } x+2y+3 &= 10 \qquad [\because a\neq1] \\
\text{বা, } x+2y-7 &= 0 \qquad\cdots(1)
\end{aligned}$$

**দ্বিতীয় সমীকরণ থেকে:**
$$\begin{aligned}
a^{2x+y+1} &= a^{9} \\
\text{বা, } 2x+y+1 &= 9 \\
\text{বা, } 2x+y-8 &= 0 \qquad\cdots(2)
\end{aligned}$$

**আড়গুণন:** এখানে $a_1=1,\ b_1=2,\ c_1=-7$ এবং $a_2=2,\ b_2=1,\ c_2=-8$।
$$\begin{aligned}
\frac{x}{2(-8)-1(-7)} &= \frac{y}{(-7)(2)-(-8)(1)}=\frac{1}{1\cdot1-2\cdot2} \\
\text{বা, } \frac{x}{-9} &= \frac{y}{-6}=\frac{1}{-3} \\
\therefore\ x &= \frac{-9}{-3}=3,\qquad y=\frac{-6}{-3}=2
\end{aligned}$$

**যাচাই:** $a^{5}\cdot a^{5}=a^{10}$ এবং $a^{6}\cdot a^{3}=a^{9}$; দুটিই ঠিক।

**উত্তর:** $(x,y)=(3,2)$
:::
:::

::: warn $a\neq1$ শর্তটি কেন দরকার
$1$ এর যেকোনো ঘাতই $1$। তাই $a=1$ হলে দুটি সমীকরণই $1=1$ হয়ে যায়, আর যেকোনো $x,y$ খাটে; সূচক সমান করার যুক্তি তখন অচল। একইভাবে ধরে নিতে হয় $a>0$, যাতে $a$ এর সব বাস্তব ঘাত অর্থপূর্ণ থাকে।
:::

::: fig চিত্র: উদাহরণ ২৭ এর সূচক থেকে পাওয়া দুটি সরলরেখা একটিমাত্র বিন্দু $(3,2)$ তে ছেদ করে, তাই সমাধানও একটি
<svg viewBox="0 0 440 300" width="400" class="anim">
<line x1="30" y1="270" x2="30" y2="30" class="grid"/>
<line x1="70" y1="270" x2="70" y2="30" class="grid"/>
<line x1="110" y1="270" x2="110" y2="30" class="grid"/>
<line x1="150" y1="270" x2="150" y2="30" class="grid"/>
<line x1="190" y1="270" x2="190" y2="30" class="grid"/>
<line x1="230" y1="270" x2="230" y2="30" class="grid"/>
<line x1="270" y1="270" x2="270" y2="30" class="grid"/>
<line x1="310" y1="270" x2="310" y2="30" class="grid"/>
<line x1="350" y1="270" x2="350" y2="30" class="grid"/>
<line x1="390" y1="270" x2="390" y2="30" class="grid"/>
<line x1="30" y1="270" x2="390" y2="270" class="grid"/>
<line x1="30" y1="230" x2="390" y2="230" class="grid"/>
<line x1="30" y1="190" x2="390" y2="190" class="grid"/>
<line x1="30" y1="150" x2="390" y2="150" class="grid"/>
<line x1="30" y1="110" x2="390" y2="110" class="grid"/>
<line x1="30" y1="70" x2="390" y2="70" class="grid"/>
<line x1="30" y1="30" x2="390" y2="30" class="grid"/>
<line x1="22" y1="230" x2="404" y2="230" class="axis arrow"/>
<line x1="70" y1="278" x2="70" y2="16" class="axis arrow"/>
<text x="110" y="245" class="num small" text-anchor="middle">1</text>
<text x="150" y="245" class="num small" text-anchor="middle">2</text>
<text x="190" y="245" class="num small" text-anchor="middle">3</text>
<text x="230" y="245" class="num small" text-anchor="middle">4</text>
<text x="270" y="245" class="num small" text-anchor="middle">5</text>
<text x="310" y="245" class="num small" text-anchor="middle">6</text>
<text x="350" y="245" class="num small" text-anchor="middle">7</text>
<text x="390" y="245" class="num small" text-anchor="middle">8</text>
<text x="64" y="194" class="num small" text-anchor="end">1</text>
<text x="64" y="154" class="num small" text-anchor="end">2</text>
<text x="64" y="114" class="num small" text-anchor="end">3</text>
<text x="64" y="74" class="num small" text-anchor="end">4</text>
<text x="64" y="34" class="num small" text-anchor="end">5</text>
<text x="412" y="235" class="lbl">x</text><text x="80" y="22" class="lbl">y</text>
<line x1="30" y1="70" x2="390" y2="250.0" pathLength="1" class="thick sA draw s1"/>
<line x1="130.0" y1="30" x2="250.0" y2="270" pathLength="1" class="thick sB draw s2"/>
<text x="278.0" y="176.0" class="num tA s1">x + 2y = 7</text>
<text x="154.0" y="56.0" class="num tB s2">2x + y = 8</text>
<line x1="190" y1="150" x2="190" y2="230" class="dash thin s3"/><line x1="190" y1="150" x2="70" y2="150" class="dash thin s3"/>
<circle cx="190" cy="150" r="4.5" class="dot s3"/><text x="200" y="142" class="num b s3">(3, 2)</text>
</svg>
:::

::: example উদাহরণ ২৮
সমাধান করো: $3^{3y-1}=9^{x+y},\quad 4^{x+3y}=16^{2x+3}$

::: sol
এবার প্রতিটি সমীকরণের দুই পাশের ভিত্তি আলাদা। তবে $9=3^2$ আর $16=4^2$, তাই মেলানো যায়।

**প্রথম সমীকরণ থেকে:**
$$\begin{aligned}
3^{3y-1} &= (3^2)^{x+y}=3^{2x+2y} \\
\text{বা, } 3y-1 &= 2x+2y \\
\text{বা, } 2x-y+1 &= 0 \qquad\cdots(1)
\end{aligned}$$

**দ্বিতীয় সমীকরণ থেকে:**
$$\begin{aligned}
4^{x+3y} &= (4^2)^{2x+3}=4^{4x+6} \\
\text{বা, } x+3y &= 4x+6 \\
\text{বা, } 3x-3y+6 &= 0 \\
\text{বা, } x-y+2 &= 0 \qquad\cdots(2) \qquad[3\text{ দিয়ে ভাগ করে}]
\end{aligned}$$

**আড়গুণন:** $a_1=2,\ b_1=-1,\ c_1=1$ এবং $a_2=1,\ b_2=-1,\ c_2=2$।
$$\begin{aligned}
\frac{x}{(-1)(2)-(-1)(1)} &= \frac{y}{1\cdot1-2\cdot2}=\frac{1}{2(-1)-1(-1)} \\
\text{বা, } \frac{x}{-1} &= \frac{y}{-3}=\frac{1}{-1} \\
\therefore\ x &= 1,\qquad y=3
\end{aligned}$$

**যাচাই:** $3^{8}=9^{4}$ (দুটিই $6561$) এবং $4^{10}=16^{5}$।

**উত্তর:** $(x,y)=(1,3)$
:::
:::

::: warn পুরো সূচকটিকে গুণ করো
$(4^2)^{2x+3}=4^{2(2x+3)}=4^{4x+6}$; একে $4^{4x+3}$ লেখা ভুল। সূচকে একাধিক পদ থাকলে আগে বন্ধনী দাও, তারপর গুণ করো।
:::
