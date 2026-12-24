## ৪.৬ বীজগণিতীয় রাশির বিয়োগ

রাশির যোগ শেখা হয়ে গেছে। বিয়োগের জন্য নতুন করে খুব বেশি কিছু শিখতে হবে না: একটি ছোট্ট কৌশলে প্রতিটি বিয়োগকে **যোগে বদলে** ফেলা যায়।

### বিয়োগ মানে বিপরীত রাশি যোগ

::: concept বন্ধনীর আগে বিয়োগ থাকলে কী ঘটে

<div style="break-inside:avoid">

তোমার কাছে $10$ টাকা আছে। একটি কলমের দাম $5$ টাকা, কিন্তু দোকানি $2$ টাকা ছাড় দিলেন। তাহলে খরচ $(5-2)$ টাকা, আর হাতে থাকবে
$$10-(5-2)=10-3=7 \text{ টাকা}$$

</div>

<div style="break-inside:avoid">

একই হিসাব অন্যভাবেও করা যায়। আগে পুরো $5$ টাকা দিয়ে দাও, তারপর $2$ টাকা ফেরত নাও:
$$10-5+2=7 \text{ টাকা}$$

</div>

খেয়াল করো, বন্ধনীর ভেতরের $5$ হয়েছে $-5$, আর $-2$ হয়েছে $+2$। অর্থাৎ যা বিয়োগ করছি, তার **প্রতিটি** অংশের চিহ্ন বদলে গেছে।
:::

::: fig চিত্র: $10-(5-2)=10-5+2=7$; বামে $5$ ঘর, তারপর ডানে $2$ ঘর
<svg viewBox="0 0 380 150" width="380" class="anim">
<line x1="20" y1="110" x2="362" y2="110" class="axis"/>
<path d="M30 105 v10 M56 105 v10 M82 105 v10 M108 105 v10 M134 105 v10 M160 105 v10 M186 105 v10 M212 105 v10 M238 105 v10 M264 105 v10 M290 105 v10 M316 105 v10 M342 105 v10" class="thin"/>
<text x="30" y="132" class="num" text-anchor="middle">0</text>
<text x="56" y="132" class="num" text-anchor="middle">1</text>
<text x="82" y="132" class="num" text-anchor="middle">2</text>
<text x="108" y="132" class="num" text-anchor="middle">3</text>
<text x="134" y="132" class="num" text-anchor="middle">4</text>
<text x="160" y="132" class="num" text-anchor="middle">5</text>
<text x="186" y="132" class="num" text-anchor="middle">6</text>
<text x="212" y="132" class="num tC b" text-anchor="middle">7</text>
<text x="238" y="132" class="num" text-anchor="middle">8</text>
<text x="264" y="132" class="num" text-anchor="middle">9</text>
<text x="290" y="132" class="num" text-anchor="middle">10</text>
<text x="316" y="132" class="num" text-anchor="middle">11</text>
<text x="342" y="132" class="num" text-anchor="middle">12</text>
<circle cx="290" cy="110" r="4" class="dot s1"/>
<line x1="290" y1="42" x2="290" y2="106" class="dash thin s1"/>
<text x="290" y="27" class="bn s1" text-anchor="middle">শুরু</text>
<line x1="290" y1="48" x2="162" y2="48" class="hl arrow s2"/>
<text x="225" y="38" class="num tB b s2" text-anchor="middle">−5</text>
<line x1="160" y1="42" x2="160" y2="106" class="dash thin s2"/>
<line x1="160" y1="82" x2="210" y2="82" class="sC arrow s3"/>
<text x="185" y="73" class="num tC b s3" text-anchor="middle">+2</text>
<line x1="212" y1="76" x2="212" y2="106" class="dash thin s3"/>
<circle cx="212" cy="110" r="4" class="dot s4"/>
</svg>
:::

যে রাশিটি বিয়োগ করা হয়, তার নাম **বিয়োজ্য**। বিয়োজ্যের প্রতিটি পদের চিহ্ন বদলালে যে রাশি পাই, সেটি তার **যোগাত্মক বিপরীত রাশি**। একটি রাশি আর তার যোগাত্মক বিপরীত রাশি যোগ করলে ফল সব সময় $0$।

| রাশি | যোগাত্মক বিপরীত রাশি | যোগ করলে |
|---|---|---|
| $b$ | $-b$ | $b+(-b)=0$ |
| $-4c$ | $4c$ | $-4c+4c=0$ |
| $2x-3y$ | $-2x+3y$ | $2x-3y-2x+3y=0$ |

::: formula বিয়োগের নিয়ম
$$a-b=a+(-b)$$

<div style="break-inside:avoid">

প্রথম রাশি থেকে দ্বিতীয় রাশি বিয়োগ করতে হলে, দ্বিতীয় রাশির (বিয়োজ্যের) **প্রতিটি পদের চিহ্ন বদলে** প্রথম রাশির সঙ্গে যোগ করতে হয়:
$$A-(x-y+z)=A-x+y-z$$

</div>

$+$ বদলে হয় $-$, আর $-$ বদলে হয় $+$। প্রথম রাশির কোনো চিহ্ন বদলায় না।
:::

::: warn শুধু প্রথম পদের চিহ্ন বদলানো ভুল
$8x-(3x-2y)$ এর বেলায়

- ভুল: $8x-3x-2y=5x-2y$
- সঠিক: $8x-3x+2y=5x+2y$

বিয়োগ চিহ্নটি পুরো বন্ধনীর জন্য, তাই ভেতরের সব পদের চিহ্ন বদলাবে। আর $3x$ এর আগে কোনো চিহ্ন লেখা নেই মানে সেটি $+3x$; বদলে হবে $-3x$।
:::

### কোনটি থেকে কোনটি বিয়োগ

"$10$ থেকে $3$ বিয়োগ করো" মানে $10-3$, $3-10$ নয়। রাশির বেলায়ও ঠিক তাই: "থেকে" শব্দটির আগে যে রাশি, সেটি প্রথমে বসে।

::: formula "থেকে" কথার অর্থ
$$A \text{ থেকে } B \text{ বিয়োগ} \;\Rightarrow\; A-B$$
এখানে $B$ হলো বিয়োজ্য; চিহ্ন বদলাবে শুধু $B$-এর পদগুলোর।
:::

::: compare ক্রম উল্টালে কী হয়? ($A=5x+3y$, $B=2x+y$)
| বিষয় | $A$ থেকে $B$ বিয়োগ | $B$ থেকে $A$ বিয়োগ |
|---|---|---|
| লেখা হয় | $A-B$ | $B-A$ |
| বিয়োজ্য | $B$ | $A$ |
| হিসাব | $5x+3y-2x-y$ | $2x+y-5x-3y$ |
| ফল | $3x+2y$ | $-3x-2y$ |
:::

ফল দুটি সমান নয়; একটি অন্যটির যোগাত্মক বিপরীত। তাই ক্রম ঠিক রাখা খুব জরুরি।

### বিয়োগ করার দুটি পদ্ধতি

::: steps রাশি বিয়োগের ধাপ
1. **চিনে নাও:** কোনটি প্রথম রাশি আর কোনটি বিয়োজ্য, ঠিক করো।
2. **চিহ্ন বদলাও:** বিয়োজ্যের প্রতিটি পদের চিহ্ন বদলে দাও।
3. **সদৃশ পদ মেলাও:** সদৃশ পদের নিচে সদৃশ পদ লেখো।
4. **যোগ করো:** চিহ্নসহ সহগ যোগ করো।
:::

::: example উদাহরণ ১৫
$5a+4b-5c$ থেকে $3a-4b-6c$ বিয়োগ করো।

::: sol
**পদ্ধতি ১: আগে চিহ্ন বদলে নতুন রাশি লেখা**

<div style="break-inside:avoid">

বিয়োজ্য $3a-4b-6c$ এর প্রতিটি পদের চিহ্ন বদলে পাই $-3a+4b+6c$। এবার প্রথম রাশির সঙ্গে এটি যোগ করি:

$$\begin{array}{rrr}
5a & +4b & -5c \\
-3a & +4b & +6c \\ \hline
2a & +8b & +c
\end{array}$$

</div>

**পদ্ধতি ২ (বিকল্প): নিচে বন্ধনীতে নতুন চিহ্ন লেখা**

<div style="break-inside:avoid">

বিয়োজ্যটি যেমন আছে তেমনই লিখি, আর প্রতিটি পদের নিচে বদলানো চিহ্নটি বন্ধনীতে বসাই:

$$\begin{array}{rrr}
5a & +4b & -5c \\
3a & -4b & -6c \\
(-)\phantom{a} & (+)\phantom{b} & (+)\phantom{c} \\ \hline
2a & +8b & +c
\end{array}$$

</div>

যোগের সময় বন্ধনীর চিহ্নটিই ধরতে হবে: $5-3=2$; $4+4=8$; $-5+6=1$।

**উত্তর:** $2a+8b+c$
:::
:::

::: fig চিত্র: উদাহরণ ১৫; বিয়োজ্যের চিহ্ন বদলে ঘরে ঘরে যোগ
<svg viewBox="0 0 460 262" width="440" class="anim">
<text x="14" y="42" class="bn">প্রথম রাশি</text>
<rect x="150" y="18" width="84" height="38" rx="6" class="fillA sA"/>
<rect x="250" y="18" width="84" height="38" rx="6" class="fillB sB"/>
<rect x="350" y="18" width="84" height="38" rx="6" class="fillC sC"/>
<text x="192" y="43" class="num" text-anchor="middle">5a</text>
<text x="292" y="43" class="num" text-anchor="middle">+4b</text>
<text x="392" y="43" class="num" text-anchor="middle">−5c</text>
<text x="14" y="98" class="bn s1">বিয়োজ্য</text>
<rect x="150" y="74" width="84" height="38" rx="6" class="fillW dash s1"/>
<rect x="250" y="74" width="84" height="38" rx="6" class="fillW dash s1"/>
<rect x="350" y="74" width="84" height="38" rx="6" class="fillW dash s1"/>
<text x="192" y="99" class="num s1" text-anchor="middle">3a</text>
<text x="292" y="99" class="num s1" text-anchor="middle">−4b</text>
<text x="392" y="99" class="num s1" text-anchor="middle">−6c</text>
<line x1="192" y1="113" x2="192" y2="132" class="arrow s2"/>
<line x1="292" y1="113" x2="292" y2="132" class="arrow s2"/>
<line x1="392" y1="113" x2="392" y2="132" class="arrow s2"/>
<text x="14" y="160" class="bn s2">চিহ্ন বদলে</text>
<rect x="150" y="136" width="84" height="38" rx="6" class="fillA sA s2"/>
<rect x="250" y="136" width="84" height="38" rx="6" class="fillB sB s2"/>
<rect x="350" y="136" width="84" height="38" rx="6" class="fillC sC s2"/>
<text x="192" y="161" class="num b s2" text-anchor="middle">−3a</text>
<text x="292" y="161" class="num b s2" text-anchor="middle">+4b</text>
<text x="392" y="161" class="num b s2" text-anchor="middle">+6c</text>
<line x1="150" y1="190" x2="434" y2="190" class="thick s3"/>
<text x="14" y="230" class="bn s3">বিয়োগফল</text>
<rect x="150" y="206" width="84" height="38" rx="6" class="fillD sD s3"/>
<rect x="250" y="206" width="84" height="38" rx="6" class="fillD sD s4"/>
<rect x="350" y="206" width="84" height="38" rx="6" class="fillD sD s5"/>
<text x="192" y="231" class="num b s3" text-anchor="middle">2a</text>
<text x="292" y="231" class="num b s4" text-anchor="middle">+8b</text>
<text x="392" y="231" class="num b s5" text-anchor="middle">+c</text>
</svg>
:::

::: tip উত্তর যাচাই করার সহজ উপায়

<div style="break-inside:avoid">

বিয়োগফলের সঙ্গে বিয়োজ্য যোগ করলে প্রথম রাশি ফিরে আসবে। উদাহরণ ১৫-তে
$$(2a+8b+c)+(3a-4b-6c)=5a+4b-5c$$

</div>

প্রথম রাশিই পাওয়া গেছে, তাই উত্তর ঠিক।
:::

::: example উদাহরণ ১৬
$5x^2-4x^2y+5xy^2$ থেকে $-3xy^2-4x^2y+5x^2$ বিয়োগ করো।

::: sol
বিয়োজ্যের প্রতিটি পদের চিহ্ন বদলে পাই $3xy^2+4x^2y-5x^2$।

<div style="break-inside:avoid">

বিয়োজ্যের পদগুলো প্রথম রাশির ক্রমে নেই। তাই সদৃশ পদ মিলিয়ে আবার সাজাই: $-5x^2+4x^2y+3xy^2$। এখন যোগ করি:

$$\begin{array}{rrr}
5x^2 & -4x^2y & +5xy^2 \\
-5x^2 & +4x^2y & +3xy^2 \\ \hline
0 & +0 & +8xy^2
\end{array}$$

</div>

প্রথম দুই ঘরে সহগের যোগফল $5-5=0$ ও $-4+4=0$। শূন্য পদ উত্তরে লিখতে হয় না।

**উত্তর:** $8xy^2$
:::
:::

::: warn $x^2y$ আর $xy^2$ এক নয়
$x^2y=x\times x\times y$, কিন্তু $xy^2=x\times y\times y$। এরা বিসদৃশ পদ, তাই একটির নিচে অন্যটি বসিয়ে যোগ-বিয়োগ করা যাবে না।
:::

::: example উদাহরণ ১৭
বিয়োগ করো:

(i) $4xy+2yz+5zx$ থেকে $3xy-yz+2zx$

(ii) $3ab+bc-4ca-5$ থেকে $2ab-2bc-5ca-6$

::: sol

<div style="break-inside:avoid">

**(i)** নিচে নিচে লিখে বন্ধনীতে বদলানো চিহ্ন বসাই:

$$\begin{array}{rrr}
4xy & +2yz & +5zx \\
3xy & -yz & +2zx \\
(-)\phantom{xy} & (+)\phantom{yz} & (-)\phantom{zx} \\ \hline
xy & +3yz & +3zx
\end{array}$$

</div>

সহগের হিসাব: $4-3=1$; $2+1=3$; $5-2=3$।

<div style="break-inside:avoid">

**(ii)** এখানে শেষের পদ দুটি শুধু সংখ্যা; এদেরও চিহ্ন বদলাবে।

$$\begin{array}{rrrr}
3ab & +bc & -4ca & -5 \\
2ab & -2bc & -5ca & -6 \\
(-)\phantom{ab} & (+)\phantom{bc} & (+)\phantom{ca} & (+) \\ \hline
ab & +3bc & +ca & +1
\end{array}$$

</div>

সহগের হিসাব: $3-2=1$; $1+2=3$; $-4+5=1$; $-5+6=1$।

**উত্তর:** (i) $xy+3yz+3zx$ &emsp;(ii) $ab+3bc+ca+1$
:::
:::

::: tip লক্ষ করো
সব উদাহরণে কাজ একটাই: প্রথম রাশি যেমন আছে তেমন, দ্বিতীয় রাশির প্রতিটি পদের চিহ্ন বদল, তারপর সদৃশ পদ নিচে নিচে রেখে **যোগ**। চিহ্ন একবারই বদলাবে; বদলানোর পর আবার বিয়োগ করলে উত্তর ভুল হবে।
:::

::: example বাড়তি উদাহরণ: সব পদের জোড়া না থাকলে
$4x+7$ থেকে $x-3y+2$ বিয়োগ করো।

::: sol

<div style="break-inside:avoid">

প্রথম রাশিতে $y$-এর কোনো পদ নেই। সেই ঘরটি ফাঁকা রাখি। চিহ্ন বদলে বিয়োজ্য হয় $-x+3y-2$।

$$\begin{array}{rrr}
4x &  & +7 \\
-x & +3y & -2 \\ \hline
3x & +3y & +5
\end{array}$$

</div>

ফাঁকা ঘর মানে $0$, তাই $0+3y=3y$।

**উত্তর:** $3x+3y+5$
:::
:::

