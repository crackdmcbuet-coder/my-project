::: q ৯
মাতার বর্তমান বয়স তার দুই কন্যার বয়সের সমষ্টির চারগুণ। $5$ বছর পর মাতার বয়স ঐ দুই কন্যার বয়সের সমষ্টির দ্বিগুণ হবে। মাতার বর্তমান বয়স কত?
:::
::: sol
মনে করি, মাতার বর্তমান বয়স $x$ বছর এবং দুই কন্যার বর্তমান বয়সের সমষ্টি $y$ বছর।

| | এখন | $5$ বছর পর |
|---|---|---|
| মাতার বয়স | $x$ | $x+5$ |
| দুই কন্যার বয়সের সমষ্টি | $y$ | $y+5+5=y+10$ |

প্রশ্নমতে,
$$\begin{aligned}
x &= 4y \qquad\cdots(1) \\
x+5 &= 2(y+10) \qquad\cdots(2)
\end{aligned}$$

সমীকরণ $(2)$ এ $x=4y$ বসাই (প্রতিস্থাপন পদ্ধতি):
$$\begin{aligned}
4y+5 &= 2(y+10) \\
\text{বা, } 4y+5 &= 2y+20 \\
\text{বা, } 4y-2y &= 20-5 \\
\text{বা, } 2y &= 15 \\
\therefore\ y &= \frac{15}{2}
\end{aligned}$$

$y$ এর মান $(1)$ এ বসিয়ে পাই, $x=4\times\dfrac{15}{2}=30$

**শুদ্ধি পরীক্ষা:** $5$ বছর পর মাতার বয়স $35$ বছর, কন্যাদের বয়সের সমষ্টি $7.5+10=17.5$ বছর এবং $2\times17.5=35$।

::: warn
$5$ বছরে **প্রত্যেক** কন্যার বয়স $5$ বছর করে বাড়ে। তাই সমষ্টি বাড়ে $10$ বছর, $5$ বছর নয়।
:::

**উত্তর:** মাতার বর্তমান বয়স $30$ বছর।
:::

::: q ১০
একটি আয়তক্ষেত্রের দৈর্ঘ্য $5$ মিটার কম ও প্রস্থ $3$ মিটার বেশি হলে ক্ষেত্রফল $9$ বর্গমিটার কম হবে। আবার দৈর্ঘ্য $3$ মিটার বেশি ও প্রস্থ $2$ মিটার বেশি হলে ক্ষেত্রফল $67$ বর্গমিটার বেশি হবে। ক্ষেত্রটির দৈর্ঘ্য ও প্রস্থ নির্ণয় করো।
:::
::: sol
মনে করি, আয়তক্ষেত্রটির দৈর্ঘ্য $x$ মিটার ও প্রস্থ $y$ মিটার। তাহলে ক্ষেত্রফল $xy$ বর্গমিটার।

**প্রথম শর্ত:** দৈর্ঘ্য $(x-5)$ মিটার, প্রস্থ $(y+3)$ মিটার, ক্ষেত্রফল $(xy-9)$ বর্গমিটার।
$$\begin{aligned}
(x-5)(y+3) &= xy-9 \\
\text{বা, } xy+3x-5y-15 &= xy-9 \\
\text{বা, } 3x-5y &= 15-9 \\
\therefore\ 3x-5y &= 6 \qquad\cdots(1)
\end{aligned}$$

**দ্বিতীয় শর্ত:** দৈর্ঘ্য $(x+3)$ মিটার, প্রস্থ $(y+2)$ মিটার, ক্ষেত্রফল $(xy+67)$ বর্গমিটার।
$$\begin{aligned}
(x+3)(y+2) &= xy+67 \\
\text{বা, } xy+2x+3y+6 &= xy+67 \\
\text{বা, } 2x+3y &= 67-6 \\
\therefore\ 2x+3y &= 61 \qquad\cdots(2)
\end{aligned}$$

অপনয়ন পদ্ধতিতে $y$ বাদ দিতে $(1)$ কে $3$ দ্বারা ও $(2)$ কে $5$ দ্বারা গুণ করি:
$$\begin{aligned}
9x-15y &= 18 \qquad\cdots(3) \\
10x+15y &= 305 \qquad\cdots(4)
\end{aligned}$$

$(3)$ ও $(4)$ যোগ করে পাই,
$$\begin{aligned}
19x &= 323 \\
\therefore\ x &= \frac{323}{19}=17
\end{aligned}$$

$x$ এর মান $(2)$ এ বসিয়ে পাই,
$$\begin{aligned}
2\times17+3y &= 61 \\
\text{বা, } 3y &= 61-34 \\
\text{বা, } 3y &= 27 \\
\therefore\ y &= 9
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** মূল ক্ষেত্রফল $17\times9=153$ বর্গমিটার। প্রথম পরিবর্তনে $12\times12=144=153-9$ এবং দ্বিতীয় পরিবর্তনে $20\times11=220=153+67$।

::: fig চিত্র: তিনটি আয়তক্ষেত্র একই স্কেলে (ভিতরের সংখ্যা ক্ষেত্রফল, বর্গমিটারে)
<svg viewBox="0 0 560 180" width="540" class="anim">
<rect x="34.0" y="58.0" width="136.0" height="72.0" class="fillA sA s1"/>
<text x="102.0" y="148.0" class="num s1" text-anchor="middle">17 মি.</text>
<text x="29.0" y="99.0" class="num small s1" text-anchor="end">9 মি.</text>
<text x="102.0" y="99.0" class="num b s1" text-anchor="middle">153</text>
<text x="102.0" y="170.0" class="bn s1" text-anchor="middle">মূল ক্ষেত্র</text>
<rect x="228.0" y="34.0" width="96.0" height="96.0" class="fillB sB s2"/>
<text x="276.0" y="148.0" class="num s2" text-anchor="middle">12 মি.</text>
<text x="223.0" y="87.0" class="num small s2" text-anchor="end">12 মি.</text>
<text x="276.0" y="87.0" class="num b s2" text-anchor="middle">144</text>
<text x="276.0" y="170.0" class="bn s2" text-anchor="middle">প্রথম পরিবর্তন</text>
<rect x="382.0" y="42.0" width="160.0" height="88.0" class="fillC sC s3"/>
<text x="462.0" y="148.0" class="num s3" text-anchor="middle">20 মি.</text>
<text x="377.0" y="91.0" class="num small s3" text-anchor="end">11 মি.</text>
<text x="462.0" y="91.0" class="num b s3" text-anchor="middle">220</text>
<text x="462.0" y="170.0" class="bn s3" text-anchor="middle">দ্বিতীয় পরিবর্তন</text>
</svg>
:::

**উত্তর:** দৈর্ঘ্য $17$ মিটার ও প্রস্থ $9$ মিটার।
:::

::: q ১১
একজন গার্মেন্টস শ্রমিক মাসিক বেতনে চাকরি করেন। প্রতিবছর শেষে একটি নির্দিষ্ট বেতনবৃদ্ধি পান। তার মাসিক বেতন $4$ বছর পর $4500$ টাকা ও $8$ বছর পর $5000$ টাকা হয়। তার চাকরি শুরুর বেতন ও বার্ষিক বেতন বৃদ্ধির পরিমাণ নির্ণয় করো।
:::
::: sol
মনে করি, চাকরি শুরুর মাসিক বেতন $x$ টাকা এবং বার্ষিক বেতন বৃদ্ধি $y$ টাকা।

$4$ বছরে বেতন $4$ বার বাড়ে, অর্থাৎ বাড়ে $4y$ টাকা; $8$ বছরে বাড়ে $8y$ টাকা। প্রশ্নমতে,
$$\begin{aligned}
x+4y &= 4500 \qquad\cdots(1) \\
x+8y &= 5000 \qquad\cdots(2)
\end{aligned}$$

$(2)$ থেকে $(1)$ বিয়োগ করে পাই,
$$\begin{aligned}
4y &= 500 \\
\therefore\ y &= 125
\end{aligned}$$

$y$ এর মান $(1)$ এ বসিয়ে পাই,
$$\begin{aligned}
x+4\times125 &= 4500 \\
\text{বা, } x+500 &= 4500 \\
\therefore\ x &= 4000
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** $4000+4\times125=4500$ এবং $4000+8\times125=5000$।

**উত্তর:** চাকরি শুরুর মাসিক বেতন $4000$ টাকা এবং বার্ষিক বেতন বৃদ্ধি $125$ টাকা।
:::

::: q ১২
কোনো ভগ্নাংশের লবের সাথে $7$ যোগ করলে ভগ্নাংশটির মান পূর্ণসংখ্যা $2$ হয়। আবার হর হতে $2$ বিয়োগ করলে ভগ্নাংশটির মান পূর্ণসংখ্যা $1$ হয়।

(ক) ভগ্নাংশটি $\dfrac{x}{y}$ ধরে সমীকরণজোট গঠন করো।

(খ) সমীকরণজোটটি আড়গুণন পদ্ধতিতে সমাধান করে $(x,y)$ নির্ণয় করো। ভগ্নাংশটি কত?

(গ) সমীকরণজোটটির লেখ অঙ্কন করে $(x,y)$ এর প্রাপ্ত মানের সত্যতা যাচাই করো।
:::
::: sol
**(ক)** ভগ্নাংশটি $\dfrac{x}{y}$, অর্থাৎ লব $x$ ও হর $y$।

প্রথম শর্তমতে, $\dfrac{x+7}{y}=2$ বা, $x+7=2y$

$$\therefore\ x-2y+7=0 \qquad\cdots(1)$$

দ্বিতীয় শর্তমতে, $\dfrac{x}{y-2}=1$ বা, $x=y-2$

$$\therefore\ x-y+2=0 \qquad\cdots(2)$$

$(1)$ ও $(2)$ মিলেই নির্ণেয় সমীকরণজোট।

**(খ)** $a_1x+b_1y+c_1=0$ ও $a_2x+b_2y+c_2=0$ এর সাথে তুলনা করে পাই,

$a_1=1,\ b_1=-2,\ c_1=7$ এবং $a_2=1,\ b_2=-1,\ c_2=2$

$$\text{মনে রাখার ছক:}\qquad\begin{array}{r|rcrcrcr}
 & & x & & y & & 1 & \\
1 & -2 & & 7 & & 1 & & -2 \\
1 & -1 & & 2 & & 1 & & -1
\end{array}$$

আড়গুণন সূত্র $\dfrac{x}{b_1c_2-b_2c_1}=\dfrac{y}{c_1a_2-c_2a_1}=\dfrac{1}{a_1b_2-a_2b_1}$ থেকে পাই,
$$
\frac{x}{(-2)\times2-(-1)\times7}=\frac{y}{7\times1-2\times1}=\frac{1}{1\times(-1)-1\times(-2)}$$
বা, $\dfrac{x}{-4+7}=\dfrac{y}{7-2}=\dfrac{1}{-1+2}$

বা, $\dfrac{x}{3}=\dfrac{y}{5}=\dfrac{1}{1}$

সুতরাং, $x=3$ এবং $y=5$

$\therefore\ (x,y)=(3,5)$ এবং ভগ্নাংশটি $\dfrac{3}{5}$।

**(গ)** প্রতিটি সমীকরণ থেকে $y$ কে $x$ এর মাধ্যমে লিখে কয়েকটি বিন্দু নিই।

সমীকরণ $(1)$ থেকে, $2y=x+7$ বা, $y=\dfrac{x+7}{2}$

| $x$ | $-5$ | $-1$ | $3$ |
|---|---|---|---|
| $y$ | $1$ | $3$ | $5$ |

সমীকরণ $(2)$ থেকে, $y=x+2$

| $x$ | $-2$ | $0$ | $3$ |
|---|---|---|---|
| $y$ | $0$ | $2$ | $5$ |

ছক কাগজে $XOX'$ কে $x$-অক্ষ, $YOY'$ কে $y$-অক্ষ ও $O$ কে মূলবিন্দু ধরি এবং উভয় অক্ষ বরাবর ক্ষুদ্রতম বর্গের প্রতি বাহুর দৈর্ঘ্যকে $1$ একক ধরি। বিন্দুগুলো বসিয়ে যোগ করলে দুটি সরলরেখা পাওয়া যায়।

::: fig চিত্র: $x-2y+7=0$ ও $x-y+2=0$ এর লেখ
<svg viewBox="0 0 420 294" width="420" class="anim">
<line x1="28.0" y1="262.0" x2="28.0" y2="28.0" class="grid"/>
<line x1="54.0" y1="262.0" x2="54.0" y2="28.0" class="grid"/>
<line x1="80.0" y1="262.0" x2="80.0" y2="28.0" class="grid"/>
<line x1="106.0" y1="262.0" x2="106.0" y2="28.0" class="grid"/>
<line x1="132.0" y1="262.0" x2="132.0" y2="28.0" class="grid"/>
<line x1="158.0" y1="262.0" x2="158.0" y2="28.0" class="grid"/>
<line x1="184.0" y1="262.0" x2="184.0" y2="28.0" class="grid"/>
<line x1="210.0" y1="262.0" x2="210.0" y2="28.0" class="grid"/>
<line x1="236.0" y1="262.0" x2="236.0" y2="28.0" class="grid"/>
<line x1="262.0" y1="262.0" x2="262.0" y2="28.0" class="grid"/>
<line x1="288.0" y1="262.0" x2="288.0" y2="28.0" class="grid"/>
<line x1="314.0" y1="262.0" x2="314.0" y2="28.0" class="grid"/>
<line x1="340.0" y1="262.0" x2="340.0" y2="28.0" class="grid"/>
<line x1="366.0" y1="262.0" x2="366.0" y2="28.0" class="grid"/>
<line x1="392.0" y1="262.0" x2="392.0" y2="28.0" class="grid"/>
<line x1="28.0" y1="262.0" x2="392.0" y2="262.0" class="grid"/>
<line x1="28.0" y1="236.0" x2="392.0" y2="236.0" class="grid"/>
<line x1="28.0" y1="210.0" x2="392.0" y2="210.0" class="grid"/>
<line x1="28.0" y1="184.0" x2="392.0" y2="184.0" class="grid"/>
<line x1="28.0" y1="158.0" x2="392.0" y2="158.0" class="grid"/>
<line x1="28.0" y1="132.0" x2="392.0" y2="132.0" class="grid"/>
<line x1="28.0" y1="106.0" x2="392.0" y2="106.0" class="grid"/>
<line x1="28.0" y1="80.0" x2="392.0" y2="80.0" class="grid"/>
<line x1="28.0" y1="54.0" x2="392.0" y2="54.0" class="grid"/>
<line x1="28.0" y1="28.0" x2="392.0" y2="28.0" class="grid"/>
<line x1="20.0" y1="236.0" x2="400.0" y2="236.0" class="axis arrow2 s1"/>
<line x1="236.0" y1="270.0" x2="236.0" y2="20.0" class="axis arrow2 s1"/>
<text x="410.0" y="241.0" class="lbl s1" text-anchor="middle">X</text>
<text x="11.0" y="241.0" class="lbl s1" text-anchor="middle">X′</text>
<text x="250.0" y="18.0" class="lbl s1" text-anchor="middle">Y</text>
<text x="250.0" y="279.0" class="lbl s1" text-anchor="middle">Y′</text>
<text x="245.0" y="251.0" class="lbl s1" text-anchor="middle">O</text>
<text x="80.0" y="251.0" class="num small s1" text-anchor="middle">−6</text>
<text x="132.0" y="251.0" class="num small s1" text-anchor="middle">−4</text>
<text x="288.0" y="251.0" class="num small s1" text-anchor="middle">2</text>
<text x="340.0" y="251.0" class="num small s1" text-anchor="middle">4</text>
<text x="242.0" y="136.0" class="num small s1" text-anchor="start">4</text>
<text x="242.0" y="84.0" class="num small s1" text-anchor="start">6</text>
<circle cx="106.0" cy="210.0" r="3" class="dot s2"/>
<text x="100.0" y="202.0" class="num tA s2" text-anchor="end">(−5, 1)</text>
<circle cx="210.0" cy="158.0" r="3" class="dot s2"/>
<text x="204.0" y="150.0" class="num tA s2" text-anchor="end">(−1, 3)</text>
<circle cx="314.0" cy="106.0" r="3" class="dot s2"/>
<line x1="28.0" y1="249.0" x2="392.0" y2="67.0" pathLength="1" class="draw aux thick s3"/>
<text x="381.6" y="93.0" class="num b tA s3" text-anchor="middle">(1)</text>
<circle cx="184.0" cy="236.0" r="3" class="dot s4"/>
<text x="177.0" y="229.0" class="num tB s4" text-anchor="end">(−2, 0)</text>
<circle cx="236.0" cy="184.0" r="3" class="dot s4"/>
<text x="246.0" y="190.0" class="num tB s4" text-anchor="start">(0, 2)</text>
<line x1="158.0" y1="262.0" x2="392.0" y2="28.0" pathLength="1" class="draw hl thick s5"/>
<text x="358.2" y="43.6" class="num b tB s5" text-anchor="middle">(2)</text>
<circle cx="314.0" cy="106.0" r="7" class="arc s6"/>
<text x="323.0" y="126.0" class="num b s6" text-anchor="start">P(3, 5)</text>
</svg>
:::

লেখ থেকে দেখা যায়, সরলরেখা দুটি পরস্পর $P(3,5)$ বিন্দুতে ছেদ করে। ছেদবিন্দুটি উভয় রেখার উপর আছে, তাই এর স্থানাঙ্ক উভয় সমীকরণকে সিদ্ধ করে। সুতরাং সমাধান $(x,y)=(3,5)$, যা (খ)-এ পাওয়া মানের সমান। অর্থাৎ প্রাপ্ত মান সত্য।

**মূল শর্তে পরীক্ষা:** $\dfrac{3+7}{5}=\dfrac{10}{5}=2$ এবং $\dfrac{3}{5-2}=\dfrac33=1$।

**উত্তর:** (ক) $x-2y+7=0,\ x-y+2=0$; (খ) $(x,y)=(3,5)$, ভগ্নাংশটি $\dfrac35$; (গ) লেখ দুটির ছেদবিন্দু $(3,5)$, তাই মানটি সঠিক।
:::

::: q ১৩
শিক্ষক বললেন একটি কাজ একা অথবা ছাত্র-ছাত্রীর জুটি করতে পারবে। ছাত্রদের $\dfrac23$ এবং ছাত্রীদের $\dfrac35$ অংশ জুটি বেঁধে কাজটি করলো। শ্রেণির কত ভাগ ছাত্র-ছাত্রী একা কাজটি করলো?
:::
::: sol
মনে করি, শ্রেণিতে ছাত্র $x$ জন ও ছাত্রী $y$ জন। প্রতি জুটিতে $1$ জন ছাত্র ও $1$ জন ছাত্রী থাকে, তাই জুটি বাঁধা ছাত্রের সংখ্যা = জুটি বাঁধা ছাত্রীর সংখ্যা।
$$\begin{aligned}
\frac23x &= \frac35y \\
\text{বা, } 10x &= 9y \qquad [\text{উভয়পক্ষকে } 15 \text{ দ্বারা গুণ করে}] \\
\therefore\ y &= \frac{10x}{9} \qquad\cdots(1)
\end{aligned}$$

মোট ছাত্র-ছাত্রী:
$$x+y=x+\frac{10x}{9}=\frac{19x}{9}$$

একা কাজ করেছে ছাত্রদের $1-\dfrac23=\dfrac13$ অংশ এবং ছাত্রীদের $1-\dfrac35=\dfrac25$ অংশ। তাদের মোট সংখ্যা:
$$\begin{aligned}
\frac13x+\frac25y &= \frac x3+\frac25\times\frac{10x}{9} \qquad [(1) \text{ থেকে}] \\
&= \frac x3+\frac{4x}{9} \\
&= \frac{3x+4x}{9} \\
&= \frac{7x}{9}
\end{aligned}$$

$$\therefore\ \text{একা কাজ করা অংশ}=\frac{7x}{9}\div\frac{19x}{9}=\frac{7x}{9}\times\frac{9}{19x}=\frac{7}{19}$$

**ছবিতে মিলিয়ে দেখো:** $(1)$ অনুসারে ছাত্র : ছাত্রী $=9:10$। তাই $9$ জন ছাত্র ও $10$ জন ছাত্রী ধরলে $6$টি জুটি হয়, একা থাকে $3+4=7$ জন, মোট $19$ জন।

::: fig চিত্র: $9$ জন ছাত্র ও $10$ জন ছাত্রীর $6$টি জুটি
<svg viewBox="0 0 430 176" width="420" class="anim">
<text x="58.0" y="45.0" class="bn b tA" text-anchor="end">ছাত্র</text>
<text x="58.0" y="125.0" class="bn b tB" text-anchor="end">ছাত্রী</text>
<line x1="80.0" y1="51.0" x2="80.0" y2="109.0" class="thick sC s2"/>
<line x1="116.0" y1="51.0" x2="116.0" y2="109.0" class="thick sC s2"/>
<line x1="152.0" y1="51.0" x2="152.0" y2="109.0" class="thick sC s2"/>
<line x1="188.0" y1="51.0" x2="188.0" y2="109.0" class="thick sC s2"/>
<line x1="224.0" y1="51.0" x2="224.0" y2="109.0" class="thick sC s2"/>
<line x1="260.0" y1="51.0" x2="260.0" y2="109.0" class="thick sC s2"/>
<circle cx="80.0" cy="40.0" r="11" class="fillA sA s1"/>
<circle cx="116.0" cy="40.0" r="11" class="fillA sA s1"/>
<circle cx="152.0" cy="40.0" r="11" class="fillA sA s1"/>
<circle cx="188.0" cy="40.0" r="11" class="fillA sA s1"/>
<circle cx="224.0" cy="40.0" r="11" class="fillA sA s1"/>
<circle cx="260.0" cy="40.0" r="11" class="fillA sA s1"/>
<circle cx="296.0" cy="40.0" r="11" class="fillA sA s1"/>
<circle cx="332.0" cy="40.0" r="11" class="fillA sA s1"/>
<circle cx="368.0" cy="40.0" r="11" class="fillA sA s1"/>
<circle cx="80.0" cy="120.0" r="11" class="fillB sB s1"/>
<circle cx="116.0" cy="120.0" r="11" class="fillB sB s1"/>
<circle cx="152.0" cy="120.0" r="11" class="fillB sB s1"/>
<circle cx="188.0" cy="120.0" r="11" class="fillB sB s1"/>
<circle cx="224.0" cy="120.0" r="11" class="fillB sB s1"/>
<circle cx="260.0" cy="120.0" r="11" class="fillB sB s1"/>
<circle cx="296.0" cy="120.0" r="11" class="fillB sB s1"/>
<circle cx="332.0" cy="120.0" r="11" class="fillB sB s1"/>
<circle cx="368.0" cy="120.0" r="11" class="fillB sB s1"/>
<circle cx="404.0" cy="120.0" r="11" class="fillB sB s1"/>
<text x="170.0" y="162.0" class="bn tC s2" text-anchor="middle">জুটিতে: 6 + 6 = 12 জন</text>
<text x="350.0" y="162.0" class="bn tD s3" text-anchor="middle">একা: 3 + 4 = 7 জন</text>
<rect x="279.0" y="20" width="142.0" height="120" rx="8" class="dash sD s3"/>
</svg>
:::

**উত্তর:** শ্রেণির $\dfrac{7}{19}$ ভাগ ছাত্র-ছাত্রী একা কাজটি করলো।

(পাঠ্যবইয়ের উত্তরমালায় $\frac{29}{57}$ দেওয়া আছে, সেটি সঠিক নয়। একা কাজ করা অংশটি $\frac13$ ও $\frac25$ এর মাঝে থাকবে, অথচ $\frac{29}{57}$ অর্ধেকেরও বেশি। আমাদের উত্তর $\frac{7}{19}=\frac{21}{57}$; সম্ভবত $21$ এর জায়গায় $29$ ছাপা হয়েছে।)
:::

