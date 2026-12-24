## ৪.৫ বীজগণিতীয় রাশির যোগ

সদৃশ পদ আর বিসদৃশ পদ চিনতে শিখেছ। এবার সেই জ্ঞান দিয়েই পুরো একটি রাশির সঙ্গে আরেকটি রাশি যোগ করব।

### যোগের মূল কথা

::: concept দুই দিনের বাজারের খরচ
ধরো, একটি আপেলের দাম $a$ টাকা আর একটি কলার দাম $b$ টাকা। প্রথম দিন কিনলে $2$টি আপেল ও $3$টি কলা, খরচ $2a+3b$ টাকা। দ্বিতীয় দিন কিনলে $3$টি আপেল ও $1$টি কলা, খরচ $3a+b$ টাকা।

দুই দিনে মোট আপেল $2+3=5$টি, মোট কলা $3+1=4$টি। তাই মোট খরচ $5a+4b$ টাকা।

আপেলের দামের সঙ্গে আপেলের দাম, কলার দামের সঙ্গে কলার দাম মিলেছে। $5a$ আর $4b$-কে আর এক পদে মেলানো যায় না, কারণ $a$ ও $b$ আলাদা দাম।
:::

::: fig চিত্র: $(2a+3b)+(3a+b)=5a+4b$; একই রকম পদ এক জায়গায় জড়ো হয়
<svg viewBox="0 0 480 220" width="440" class="anim">
<rect x="10" y="26" width="220" height="70" rx="8" class="fillW sA s1"/><text x="120" y="18" class="bn s1" text-anchor="middle">প্রথম দিনের খরচ</text>
<circle cx="60" cy="50" r="12" class="fillB sB s1"/><text x="60" y="55" class="lbl tB s1" text-anchor="middle">a</text>
<circle cx="90" cy="50" r="12" class="fillB sB s1"/><text x="90" y="55" class="lbl tB s1" text-anchor="middle">a</text>
<rect x="108" y="38" width="24" height="24" rx="4" class="fillC sC s1"/><text x="120" y="55" class="lbl tC s1" text-anchor="middle">b</text>
<rect x="138" y="38" width="24" height="24" rx="4" class="fillC sC s1"/><text x="150" y="55" class="lbl tC s1" text-anchor="middle">b</text>
<rect x="168" y="38" width="24" height="24" rx="4" class="fillC sC s1"/><text x="180" y="55" class="lbl tC s1" text-anchor="middle">b</text>
<text x="120" y="86" class="lbl s1" text-anchor="middle">2a + 3b</text>
<rect x="250" y="26" width="220" height="70" rx="8" class="fillW sA s2"/><text x="360" y="18" class="bn s2" text-anchor="middle">দ্বিতীয় দিনের খরচ</text>
<circle cx="315" cy="50" r="12" class="fillB sB s2"/><text x="315" y="55" class="lbl tB s2" text-anchor="middle">a</text>
<circle cx="345" cy="50" r="12" class="fillB sB s2"/><text x="345" y="55" class="lbl tB s2" text-anchor="middle">a</text>
<circle cx="375" cy="50" r="12" class="fillB sB s2"/><text x="375" y="55" class="lbl tB s2" text-anchor="middle">a</text>
<rect x="393" y="38" width="24" height="24" rx="4" class="fillC sC s2"/><text x="405" y="55" class="lbl tC s2" text-anchor="middle">b</text>
<text x="360" y="86" class="lbl s2" text-anchor="middle">3a + b</text>
<line x1="120" y1="98" x2="160" y2="124" class="arrow aux s3"/>
<line x1="360" y1="98" x2="320" y2="124" class="arrow aux s3"/>
<rect x="70" y="128" width="340" height="80" rx="8" class="fillA sA s3"/>
<circle cx="102" cy="156" r="12" class="fillB sB s4"/><text x="102" y="161" class="lbl tB s4" text-anchor="middle">a</text>
<circle cx="132" cy="156" r="12" class="fillB sB s4"/><text x="132" y="161" class="lbl tB s4" text-anchor="middle">a</text>
<circle cx="162" cy="156" r="12" class="fillB sB s4"/><text x="162" y="161" class="lbl tB s4" text-anchor="middle">a</text>
<circle cx="192" cy="156" r="12" class="fillB sB s4"/><text x="192" y="161" class="lbl tB s4" text-anchor="middle">a</text>
<circle cx="222" cy="156" r="12" class="fillB sB s4"/><text x="222" y="161" class="lbl tB s4" text-anchor="middle">a</text>
<rect x="276" y="144" width="24" height="24" rx="4" class="fillC sC s5"/><text x="288" y="161" class="lbl tC s5" text-anchor="middle">b</text>
<rect x="306" y="144" width="24" height="24" rx="4" class="fillC sC s5"/><text x="318" y="161" class="lbl tC s5" text-anchor="middle">b</text>
<rect x="336" y="144" width="24" height="24" rx="4" class="fillC sC s5"/><text x="348" y="161" class="lbl tC s5" text-anchor="middle">b</text>
<rect x="366" y="144" width="24" height="24" rx="4" class="fillC sC s5"/><text x="378" y="161" class="lbl tC s5" text-anchor="middle">b</text>
<text x="162" y="194" class="lbl tB s4" text-anchor="middle">5a</text>
<text x="246" y="194" class="num s5" text-anchor="middle">+</text>
<text x="333" y="194" class="lbl tC s5" text-anchor="middle">4b</text>
</svg>
:::

::: formula বীজগণিতীয় রাশি যোগের নিয়ম
দুই বা তার বেশি রাশি যোগ করতে হলে—

- **সদৃশ পদ:** সাংখ্যিক সহগগুলো **চিহ্নসহ** যোগ করো, তারপর যোগফলের ডান পাশে প্রতীকটি বসাও।
- **বিসদৃশ পদ:** যার সঙ্গে মেলানোর মতো সদৃশ পদ নেই, সেটি **নিজের চিহ্নসহ** যোগফলে বসাও।
:::

<div style="break-inside:avoid">

**কেন শুধু সহগ যোগ হয়?** $2a$ মানে $a+a$, আর $3a$ মানে $a+a+a$। তাহলে

$$2a+3a=(a+a)+(a+a+a)=5a$$

</div>

মোট কয়টি $a$ আছে, আমরা কেবল সেটিই গুনছি। তাই সহগ বদলায়, কিন্তু প্রতীক ও তার সূচক একই থাকে।

::: warn সূচক যোগ কোরো না
$2x^2+3x^2=5x^2$, কিন্তু $5x^4$ নয়। যোগের সময় শুধু সহগ যোগ হয়। সূচক যোগ হয় একই ভিত্তির **গুণে**: $x^2\times x^2=x^4$।
:::

### সহগ যোগে চিহ্নের খেয়াল

সহগ ধনাত্মক বা ঋণাত্মক দুটোই হতে পারে। তাই সহগ যোগ করতে হয় চিহ্নযুক্ত সংখ্যা যোগের নিয়মে। একেই বলে সহগগুলোর **বীজগণিতীয় যোগফল**।

::: cards চিহ্নযুক্ত সহগ যোগের তিন অবস্থা
- **দুটিই ধনাত্মক**
  $4b+2b=6b$; সংখ্যা দুটি যোগ, চিহ্ন $+$
- **দুটিই ঋণাত্মক**
  $-4b-2b=-6b$; সংখ্যা দুটি যোগ, চিহ্ন $-$
- **একটি ধনাত্মক, একটি ঋণাত্মক**
  $5c-6c=-c$; চিহ্ন না ধরে বড় সংখ্যা থেকে ছোটটি বাদ ($6-5=1$), চিহ্ন বড় সংখ্যাটির (এখানে $6$-এর $-$)
:::

তিনটি সদৃশ পদ থাকলে একে একে এগোও। যেমন $3b+4b-8b$-এর সহগগুলোর যোগফল $3+4-8=7-8=-1$, তাই যোগফল $-1b$, অর্থাৎ $-b$।

::: fig চিত্র: সংখ্যারেখায় $3+4-8=-1$; ডানে $4$ ঘর, তারপর বামে $8$ ঘর
<svg viewBox="0 0 480 130" width="440" class="anim">
<line x1="20" y1="80" x2="462" y2="80" class="axis"/>
<line x1="40" y1="75" x2="40" y2="85"/><text x="40" y="102" class="num" text-anchor="middle">−2</text>
<line x1="82" y1="75" x2="82" y2="85"/><text x="82" y="102" class="num" text-anchor="middle">−1</text>
<line x1="124" y1="75" x2="124" y2="85"/><text x="124" y="102" class="num" text-anchor="middle">0</text>
<line x1="166" y1="75" x2="166" y2="85"/><text x="166" y="102" class="num" text-anchor="middle">1</text>
<line x1="208" y1="75" x2="208" y2="85"/><text x="208" y="102" class="num" text-anchor="middle">2</text>
<line x1="250" y1="75" x2="250" y2="85"/><text x="250" y="102" class="num" text-anchor="middle">3</text>
<line x1="292" y1="75" x2="292" y2="85"/><text x="292" y="102" class="num" text-anchor="middle">4</text>
<line x1="334" y1="75" x2="334" y2="85"/><text x="334" y="102" class="num" text-anchor="middle">5</text>
<line x1="376" y1="75" x2="376" y2="85"/><text x="376" y="102" class="num" text-anchor="middle">6</text>
<line x1="418" y1="75" x2="418" y2="85"/><text x="418" y="102" class="num" text-anchor="middle">7</text>
<circle cx="250" cy="80" r="4" class="dot s1"/>
<line x1="250" y1="58" x2="418" y2="58" class="arrow aux s2"/><text x="334" y="50" class="num tA s2" text-anchor="middle">+4</text>
<line x1="418" y1="28" x2="82" y2="28" class="arrow hl s3"/><text x="250" y="20" class="num tB s3" text-anchor="middle">−8</text>
<line x1="418" y1="28" x2="418" y2="76" class="dash thin s3"/><line x1="250" y1="58" x2="250" y2="76" class="dash thin s2"/><line x1="82" y1="28" x2="82" y2="74" class="dash thin s4"/>
<circle cx="82" cy="80" r="4" class="dot s4"/>
<text x="250" y="122" class="bn s1" text-anchor="middle">শুরু</text><text x="82" y="122" class="bn tB s4" text-anchor="middle">শেষ</text>
</svg>
:::

::: formula চিহ্ন ও সহগ লেখা না থাকলে
- কোনো রাশি বা পদের আগে চিহ্ন না থাকলে সেখানে **যোগ ($+$)** চিহ্ন ধরা হয়: $7x$ মানে $+7x$।
- প্রতীকের আগে সংখ্যা না থাকলে সহগ $1$: $a=1a$ এবং $-c=-1c$।
:::

### যোগ করার দুটি পদ্ধতি

::: steps পাশাপাশি পদ্ধতি
1. **বন্ধনীতে লেখো:** প্রতিটি রাশি বন্ধনীতে রেখে মাঝে $+$ চিহ্ন দাও।
2. **সদৃশ পদ জড়ো করো:** একই জাতের পদগুলো চিহ্নসহ একটি বন্ধনীতে রাখো।
3. **সহগ যোগ করো:** প্রতিটি বন্ধনীর সহগ যোগ করে পাশে প্রতীক বসাও।
4. **বিসদৃশ পদ বসাও:** বাকি পদগুলো চিহ্নসহ লেখো।
:::

::: steps নিচে নিচে পদ্ধতি (বিকল্প পদ্ধতি)
1. **ঘর সাজাও:** প্রথম রাশি লেখো। পরের রাশির প্রতিটি পদ তার সদৃশ পদের ঠিক নিচে, চিহ্নসহ বসাও।
2. **ঘর ফাঁকা রাখো:** কোনো রাশিতে ঐ পদ না থাকলে জায়গাটি খালি রাখো।
3. **ঘরে ঘরে যোগ করো:** দাগ টেনে প্রতিটি ঘরের সহগ যোগ করে নিচে লেখো।
:::

::: example উদাহরণ ১২ (ক)
যোগ করো: $2a+4b+5c,\ \ 3a+2b-6c$

::: sol

<div style="break-inside:avoid">

**পাশাপাশি পদ্ধতি:**

$$\begin{aligned}
&(2a+4b+5c)+(3a+2b-6c) \\
&= (2a+3a)+(4b+2b)+(5c-6c) \\
&= (2+3)a+(4+2)b+(5-6)c \\
&= 5a+6b-c
\end{aligned}$$

</div>

এখানে $5-6=-1$, আর $-1c$-কে লেখা হয় $-c$।

<div style="break-inside:avoid">

**নিচে নিচে পদ্ধতি:**

$$\begin{array}{rrr}
2a & +4b & +5c \\
3a & +2b & -6c \\ \hline
5a & +6b & -c
\end{array}$$

</div>

দুই পদ্ধতিতেই একই ফল এসেছে।

**উত্তর:** $5a+6b-c$
:::
:::

::: example উদাহরণ ১২ (খ)
যোগ করো: $3a+6b+c,\ \ 5a+2b+d$

::: sol
$a$ ও $b$-এর সদৃশ পদ দুই রাশিতেই আছে। কিন্তু $c$ শুধু প্রথমটিতে, $d$ শুধু দ্বিতীয়টিতে। এরা বিসদৃশ, তাই চিহ্নসহ যেমন আছে তেমনই বসবে।

$$\begin{aligned}
&(3a+6b+c)+(5a+2b+d) \\
&= (3a+5a)+(6b+2b)+c+d \\
&= 8a+8b+c+d
\end{aligned}$$

<div style="break-inside:avoid">

নিচে নিচে লিখলে $c$ ও $d$-এর জন্য আলাদা ঘর লাগে:

$$\begin{array}{rrrr}
3a & +6b & +c &  \\
5a & +2b &  & +d \\ \hline
8a & +8b & +c & +d
\end{array}$$

</div>

**উত্তর:** $8a+8b+c+d$
:::
:::

::: warn বিসদৃশ পদ জোর করে মেলানো যাবে না
- $c+d$-কে $cd$ বা $2cd$ লেখা ভুল। $c=2,\ d=3$ হলে $c+d=5$, কিন্তু $cd=6$ আর $2cd=12$।
- $8a+8b$-কে $16ab$ লেখাও ভুল। $a$ ও $b$ আলাদা প্রতীক, তাই পদ দুটি আলাদাই থাকবে।
:::

::: tip লক্ষ করো
প্রতিটি যোগে আসলে একই কাজ হচ্ছে: সদৃশ পদের সহগগুলোর বীজগণিতীয় যোগফল বের করা, আর তার পাশে ঐ পদের প্রতীক বসানো। এভাবে পাওয়া সব পদ একসঙ্গে মিলেই পুরো যোগফল।
:::

### তিনটি রাশির যোগ

রাশি তিনটি হলেও নিয়ম একই। তখন নিচে নিচে পদ্ধতিটি বেশি সুবিধার, কারণ কোনো পদ সহজে বাদ পড়ে না।

::: example উদাহরণ ১৩
যোগ করো: $5a+3b-c^2,\ \ -3a+4b+4c^2,\ \ a-8b+2c^2$

::: sol

<div style="break-inside:avoid">

সদৃশ পদগুলো এক ঘরে নিচে নিচে সাজাই:

$$\begin{array}{rrr}
5a & +3b & -c^2 \\
-3a & +4b & +4c^2 \\
a & -8b & +2c^2 \\ \hline
3a & -b & +5c^2
\end{array}$$

</div>

::: fig চিত্র: ঘরে ঘরে সহগ যোগ
<svg viewBox="0 0 460 230" width="420" class="anim">
<text x="88" y="60" class="bn s1" text-anchor="end">প্রথম রাশি</text>
<text x="88" y="95" class="bn s1" text-anchor="end">দ্বিতীয় রাশি</text>
<text x="88" y="130" class="bn s1" text-anchor="end">তৃতীয় রাশি</text>
<text x="88" y="185" class="bn s5 b" text-anchor="end">যোগফল</text>
<rect x="112" y="34" width="76" height="108" rx="8" class="fillB sB s2"/><text x="150" y="24" class="bn tB s2" text-anchor="middle">a-এর ঘর</text>
<text x="150" y="60" class="lbl big  s1" text-anchor="middle">5a</text>
<text x="150" y="95" class="lbl big  s1" text-anchor="middle">−3a</text>
<text x="150" y="130" class="lbl big  s1" text-anchor="middle">+a</text>
<text x="150" y="185" class="lbl big tB s5" text-anchor="middle">3a</text>
<rect x="212" y="34" width="76" height="108" rx="8" class="fillC sC s3"/><text x="250" y="24" class="bn tC s3" text-anchor="middle">b-এর ঘর</text>
<text x="250" y="60" class="lbl big  s1" text-anchor="middle">+3b</text>
<text x="250" y="95" class="lbl big  s1" text-anchor="middle">+4b</text>
<text x="250" y="130" class="lbl big  s1" text-anchor="middle">−8b</text>
<text x="250" y="185" class="lbl big tC s5" text-anchor="middle">−b</text>
<rect x="312" y="34" width="76" height="108" rx="8" class="fillD sD s4"/><text x="350" y="24" class="bn tD s4" text-anchor="middle">c²-এর ঘর</text>
<text x="350" y="60" class="lbl big  s1" text-anchor="middle">−c²</text>
<text x="350" y="95" class="lbl big  s1" text-anchor="middle">+4c²</text>
<text x="350" y="130" class="lbl big  s1" text-anchor="middle">+2c²</text>
<text x="350" y="185" class="lbl big tD s5" text-anchor="middle">+5c²</text>
<line x1="104" y1="156" x2="396" y2="156" class="thick s5"/>
<text x="150" y="214" class="num small s5" text-anchor="middle">5−3+1=3</text>
<text x="250" y="214" class="num small s5" text-anchor="middle">3+4−8=−1</text>
<text x="350" y="214" class="num small s5" text-anchor="middle">−1+4+2=5</text>
</svg>
:::

- $a$-এর ঘর: $5-3+1=3$, তাই $3a$ (তৃতীয় রাশির $a$ মানে $1a$)
- $b$-এর ঘর: $3+4-8=-1$, তাই $-b$
- $c^2$-এর ঘর: $-1+4+2=5$, তাই $+5c^2$

**উত্তর:** $3a-b+5c^2$
:::
:::

::: example উদাহরণ ১৪ (i)
যোগ করো: $7x-5y+7z,\ \ 2x-3z+7y,\ \ 8x+2y-3z$

::: sol

<div style="break-inside:avoid">

দ্বিতীয় রাশিতে $z$-এর পদ আগে, $y$-এর পদ পরে আছে। তাই চিহ্নসহ জায়গা বদলে $2x+7y-3z$ লিখে নিই।

$$\begin{array}{rrr}
7x & -5y & +7z \\
2x & +7y & -3z \\
8x & +2y & -3z \\ \hline
17x & +4y & +z
\end{array}$$

</div>

- $x$: $7+2+8=17$
- $y$: $-5+7+2=4$
- $z$: $7-3-3=1$, তাই শুধু $z$

**উত্তর:** $17x+4y+z$
:::
:::

::: example উদাহরণ ১৪ (ii)
যোগ করো: $4x^2-3y+7z,\ \ 8x^2+5y-3z,\ \ y+2z$

::: sol

<div style="break-inside:avoid">

তৃতীয় রাশিতে $x^2$-এর পদ নেই, তাই ঐ ঘর ফাঁকা থাকবে। আর $y$-এর আগে চিহ্ন নেই, তাই সেটি $+y$।

$$\begin{array}{rrr}
4x^2 & -3y & +7z \\
8x^2 & +5y & -3z \\
 & +y & +2z \\ \hline
12x^2 & +3y & +6z
\end{array}$$

</div>

- $x^2$: $4+8=12$
- $y$: $-3+5+1=3$
- $z$: $7-3+2=6$

**উত্তর:** $12x^2+3y+6z$
:::
:::

::: warn পদ সরালে চিহ্নও সঙ্গে যাবে
$2x-3z+7y$ সাজালে হয় $2x+7y-3z$। $2x-7y+3z$ লিখলে ভুল হবে, কারণ $-$ চিহ্নটি $3z$-এর, $7y$-এর নয়। চিহ্ন সব সময় তার ডান পাশের পদের সঙ্গে থাকে।
:::

::: example বাড়তি উদাহরণ: যোগে একটি পদ মিলিয়ে গেলে
যোগ করো: $6x+2y,\ \ -6x+3y$

::: sol
$$\begin{aligned}
&(6x+2y)+(-6x+3y) \\
&= (6x-6x)+(2y+3y) \\
&= 0+5y \\
&= 5y
\end{aligned}$$

$x$-এর সহগ $6-6=0$। তাই $x$-এর পদটি যোগফলে আর লিখতে হয় না।

**উত্তর:** $5y$
:::
:::

::: compare কোন পদ্ধতি কখন?
| বিষয় | পাশাপাশি | নিচে নিচে |
|---|---|---|
| সাজানো | সদৃশ পদ এক বন্ধনীতে | সদৃশ পদ এক ঘরে |
| সুবিধা | ছোট দুটি রাশিতে দ্রুত হয় | তিন বা বেশি রাশিতে পরিষ্কার থাকে |
| সাবধানতা | কোনো পদ যেন বাদ না পড়ে | ভুল ঘরে যেন পদ না বসে |
| ফল | একই | একই |
:::

::: tip নিজেই উত্তর যাচাই করো
সব প্রতীকের জায়গায় $1$ বসাও। উদাহরণ ১২ (ক)-তে প্রথম রাশি $2+4+5=11$, দ্বিতীয় রাশি $3+2-6=-1$; মোট $11-1=10$। যোগফল $5a+6b-c$ থেকেও $5+6-1=10$। না মিললে বুঝবে, কোথাও ভুল আছে।

মিললেও প্রতীক ও সূচক ঠিক আছে কি না দেখে নিয়ো, কারণ $1$ বসালে সেই ভুল ধরা পড়ে না।
:::

### পাঠ্যবইয়ের কাজ

::: task কাজ ১ (পাঠ্যবই পৃষ্ঠা ৮৯)
সদৃশ ও বিসদৃশ পদের কয়েকটি বীজগণিতীয় রাশি তৈরি করো।

::: sol
এর উত্তর নানা রকম হতে পারে। কয়েকটি নমুনা:

| রাশি | সদৃশ পদ | বিসদৃশ পদ |
|---|---|---|
| $3x+5x-2x$ | $3x,\ 5x,\ -2x$ (সব পদ) | নেই |
| $4a+7b-c$ | নেই | $4a,\ 7b,\ -c$ (সব পদ) |
| $2x+3y+6x$ | $2x$ ও $6x$ | $3y$ অন্যগুলোর থেকে আলাদা |
| $5a^2-3a+a^2$ | $5a^2$ ও $a^2$ | $-3a$ অন্যগুলোর থেকে আলাদা |

শেষ রাশিতে $a^2$ ও $a$-এর প্রতীক এক হলেও সূচক আলাদা, তাই তারা বিসদৃশ।
:::
:::

::: task কাজ ২ (পাঠ্যবই পৃষ্ঠা ৮৯)
যোগ করো:

(i) $a+4b-c,\ \ 7a-5b+4c$

(ii) $3x+7y+4z,\ \ y+4z,\ \ 9x+3y+6z$

(iii) $2x^2+y^2-8z^2,\ \ -x^2+y^2+z^2,\ \ 4x^2-y^2+4z^2$

::: sol

<div style="break-inside:avoid">

**(i)** সদৃশ পদ নিচে নিচে সাজাই:

$$\begin{array}{rrr}
a & +4b & -c \\
7a & -5b & +4c \\ \hline
8a & -b & +3c
\end{array}$$

</div>

সহগের হিসাব: $1+7=8$; $4-5=-1$; $-1+4=3$।

**উত্তর:** $8a-b+3c$

<div style="break-inside:avoid">

**(ii)** দ্বিতীয় রাশিতে $x$-এর পদ নেই, তাই ঘরটি ফাঁকা:

$$\begin{array}{rrr}
3x & +7y & +4z \\
 & +y & +4z \\
9x & +3y & +6z \\ \hline
12x & +11y & +14z
\end{array}$$

</div>

সহগের হিসাব: $3+9=12$; $7+1+3=11$; $4+4+6=14$।

**উত্তর:** $12x+11y+14z$

<div style="break-inside:avoid">

**(iii)** সব প্রতীকের সূচক $2$; যোগফলেও সূচক $2$-ই থাকবে:

$$\begin{array}{rrr}
2x^2 & +y^2 & -8z^2 \\
-x^2 & +y^2 & +z^2 \\
4x^2 & -y^2 & +4z^2 \\ \hline
5x^2 & +y^2 & -3z^2
\end{array}$$

</div>

সহগের হিসাব: $2-1+4=5$; $1+1-1=1$; $-8+1+4=-3$।

**উত্তর:** $5x^2+y^2-3z^2$
:::
:::

::: task কাজ ৩ (পাঠ্যবই পৃষ্ঠা ৮৯)
যোগ ও বিয়োগ চিহ্ন আছে, এমন তিনটি সদৃশ ও বিসদৃশ পদের বীজগণিতীয় রাশি তৈরি করো এবং তাদের যোগফল নির্ণয় করো।

::: sol

<div style="break-inside:avoid">

তুমি নিজের পছন্দমতো রাশি নিতে পারো। একটি নমুনা:

$$4x+3y-2,\qquad -x+5y+z,\qquad 2x-6y+7$$

</div>

<div style="break-inside:avoid">

এখানে $x$-এর পদগুলো সদৃশ, $y$-এর পদগুলো সদৃশ, আর $-2$ ও $7$ শুধু সংখ্যা বলে একসঙ্গে যোগ হবে। $z$ আছে কেবল একটি রাশিতে; তার কোনো সদৃশ পদ নেই।

$$\begin{array}{rrrr}
4x & +3y &  & -2 \\
-x & +5y & +z &  \\
2x & -6y &  & +7 \\ \hline
5x & +2y & +z & +5
\end{array}$$

</div>

সহগের হিসাব: $4-1+2=5$; $3+5-6=2$; $z$ একাই বসে; $-2+7=5$।

**উত্তর:** নমুনা রাশি তিনটির যোগফল $5x+2y+z+5$
:::
:::
