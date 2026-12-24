## ৪.৩ সূচক

একই সংখ্যা বারবার যোগ করলে আমরা ছোট করে গুণ লিখি: $2+2+2=3\times 2$। কিন্তু একই সংখ্যা বারবার **গুণ** করলে ছোট করে লিখব কীভাবে? সেই সংক্ষেপে লেখার নিয়মই সূচক।

### একই সংখ্যার বারবার গুণ

::: concept কাগজ ভাঁজের খেলা
একটি কাগজ মাঝখানে ভাঁজ করো — $2$ স্তর হলো। আবার ভাঁজ করো — $4$ স্তর। প্রতি ভাঁজে স্তর আগের $2$ গুণ হয়। অর্থাৎ যতবার ভাঁজ, ততগুলো $2$ একসাথে গুণ হয়।
:::

::: fig চিত্র: প্রতি ভাঁজে কাগজের স্তর দ্বিগুণ হয়
<svg viewBox="0 0 520 190" width="500" class="anim">
<rect x="34" y="130" width="72" height="5" class="fillA sA thin s1"/>
<rect x="34" y="124" width="72" height="5" class="fillB sB thin s1"/>
<text x="70" y="114" class="num b s1" text-anchor="middle">2<tspan dy="-8" font-size="11">1</tspan><tspan dy="8"> = 2</tspan></text>
<text x="70" y="158" class="bn s1" text-anchor="middle">১ ভাঁজ</text>
<text x="70" y="178" class="bn small s1" text-anchor="middle">২ স্তর</text>
<line x1="114" y1="133" x2="152" y2="133" class="aux arrow s2"/>
<rect x="161" y="130" width="72" height="5" class="fillA sA thin s2"/>
<rect x="161" y="124" width="72" height="5" class="fillB sB thin s2"/>
<rect x="161" y="118" width="72" height="5" class="fillA sA thin s2"/>
<rect x="161" y="112" width="72" height="5" class="fillB sB thin s2"/>
<text x="197" y="102" class="num b s2" text-anchor="middle">2<tspan dy="-8" font-size="11">2</tspan><tspan dy="8"> = 4</tspan></text>
<text x="197" y="158" class="bn s2" text-anchor="middle">২ ভাঁজ</text>
<text x="197" y="178" class="bn small s2" text-anchor="middle">৪ স্তর</text>
<line x1="241" y1="133" x2="279" y2="133" class="aux arrow s3"/>
<rect x="288" y="130" width="72" height="5" class="fillA sA thin s3"/>
<rect x="288" y="124" width="72" height="5" class="fillB sB thin s3"/>
<rect x="288" y="118" width="72" height="5" class="fillA sA thin s3"/>
<rect x="288" y="112" width="72" height="5" class="fillB sB thin s3"/>
<rect x="288" y="106" width="72" height="5" class="fillA sA thin s3"/>
<rect x="288" y="100" width="72" height="5" class="fillB sB thin s3"/>
<rect x="288" y="94" width="72" height="5" class="fillA sA thin s3"/>
<rect x="288" y="88" width="72" height="5" class="fillB sB thin s3"/>
<text x="324" y="78" class="num b s3" text-anchor="middle">2<tspan dy="-8" font-size="11">3</tspan><tspan dy="8"> = 8</tspan></text>
<text x="324" y="158" class="bn s3" text-anchor="middle">৩ ভাঁজ</text>
<text x="324" y="178" class="bn small s3" text-anchor="middle">৮ স্তর</text>
<line x1="368" y1="133" x2="406" y2="133" class="aux arrow s4"/>
<rect x="415" y="130" width="72" height="5" class="fillA sA thin s4"/>
<rect x="415" y="124" width="72" height="5" class="fillB sB thin s4"/>
<rect x="415" y="118" width="72" height="5" class="fillA sA thin s4"/>
<rect x="415" y="112" width="72" height="5" class="fillB sB thin s4"/>
<rect x="415" y="106" width="72" height="5" class="fillA sA thin s4"/>
<rect x="415" y="100" width="72" height="5" class="fillB sB thin s4"/>
<rect x="415" y="94" width="72" height="5" class="fillA sA thin s4"/>
<rect x="415" y="88" width="72" height="5" class="fillB sB thin s4"/>
<rect x="415" y="82" width="72" height="5" class="fillA sA thin s4"/>
<rect x="415" y="76" width="72" height="5" class="fillB sB thin s4"/>
<rect x="415" y="70" width="72" height="5" class="fillA sA thin s4"/>
<rect x="415" y="64" width="72" height="5" class="fillB sB thin s4"/>
<rect x="415" y="58" width="72" height="5" class="fillA sA thin s4"/>
<rect x="415" y="52" width="72" height="5" class="fillB sB thin s4"/>
<rect x="415" y="46" width="72" height="5" class="fillA sA thin s4"/>
<rect x="415" y="40" width="72" height="5" class="fillB sB thin s4"/>
<text x="451" y="30" class="num b s4" text-anchor="middle">2<tspan dy="-8" font-size="11">4</tspan><tspan dy="8"> = 16</tspan></text>
<text x="451" y="158" class="bn s4" text-anchor="middle">৪ ভাঁজ</text>
<text x="451" y="178" class="bn small s4" text-anchor="middle">১৬ স্তর</text>
</svg>
:::

$2, 4, 8, 16$ সংখ্যাগুলোকে মৌলিক উৎপাদকে ভাঙলে শুধু $2$ পাওয়া যায়। কতগুলো $2$ আছে, গুনে দেখো:

| সংখ্যা | $2$ এর গুণ আকারে | $2$ আছে কত বার | ছোট করে লেখা |
|---|---|---|---|
| $2$ | $2$ | $1$ বার | $2^1$ |
| $4$ | $2\times2$ | $2$ বার | $2^2$ |
| $8$ | $2\times2\times2$ | $3$ বার | $2^3$ |
| $16$ | $2\times2\times2\times2$ | $4$ বার | $2^4$ |

::: formula সূচক ও ভিত্তি
কোনো রাশিতে একই উৎপাদক গুণ আকারে বারবার থাকলে —

- যে উৎপাদকটি বারবার গুণ হচ্ছে, সেটি **ভিত্তি**;
- সেটি যতবার আছে, সেই সংখ্যাটি **সূচক**।

সূচক লেখা হয় ভিত্তির ডান পাশে, একটু উপরে, ছোট করে।
:::

::: fig চিত্র: $8=2^3$ এর ভিত্তি $2$ ও সূচক $3$
<svg viewBox="0 0 340 170" width="320" class="anim">
<rect x="10" y="10" width="320" height="150" rx="8" class="fillW sA thin"/>
<text x="62" y="98" font-size="40" style="font-size:40px" class="num">8 =</text>
<text x="142" y="98" style="font-size:44px" class="num tA b">2</text>
<text x="170" y="70" style="font-size:26px" class="num tB b">3</text>
<line x1="190" y1="61" x2="226" y2="61" class="sB arrow s1"/>
<text x="234" y="66" class="bn tB b s1">সূচক</text>
<text x="234" y="84" class="bn small s1">কত বার</text>
<line x1="154" y1="106" x2="154" y2="126" class="sA arrow s2"/>
<text x="154" y="146" class="bn tA b s2" text-anchor="middle">ভিত্তি (কাকে গুণ)</text>
</svg>
:::

::: warn
$2^3$ মানে $2\times3$ নয়। $2^3=2\times2\times2=8$, কিন্তু $2\times3=6$। সূচক বলে দেয় ভিত্তিটি **কত বার** লিখে গুণ করতে হবে।
:::

::: example বাড়তি উদাহরণ: সূচক আকারে লেখা
(ক) $5\times5\times5$ কে সূচক আকারে লিখে ভিত্তি ও সূচক বলো। &emsp;(খ) $81$ কে $3$ এর সূচক আকারে লেখো।

::: sol
**(ক)** $5$ আছে $3$ বার। তাই $5\times5\times5=5^3$। এখানে ভিত্তি $5$, সূচক $3$।

<div style="break-inside:avoid">

**(খ)** $81$ কে বারবার $3$ দিয়ে ভাগ করি: $81\div3=27$, $27\div3=9$, $9\div3=3$, $3\div3=1$। মোট $4$ বার ভাগ গেল।

$$81=3\times3\times3\times3=3^4$$

</div>

**উত্তর:** (ক) $5^3$, ভিত্তি $5$, সূচক $3$ &emsp;(খ) $3^4$
:::
:::

### ঘাত বা শক্তি

সংখ্যার জায়গায় অক্ষর থাকলেও নিয়ম একই। $a$ যে সংখ্যাই হোক, $a\times a$ কে লিখি $a^2$।

| গুণ আকারে | ছোট করে | নাম | কীভাবে পড়ি | সূচক | ভিত্তি |
|---|---|---|---|---|---|
| $a\times a$ | $a^2$ | $a$ এর দ্বিতীয় ঘাত | $a$ এর বর্গ | $2$ | $a$ |
| $a\times a\times a$ | $a^3$ | $a$ এর তৃতীয় ঘাত | $a$ এর ঘন | $3$ | $a$ |
| $a\times a\times a\times a$ | $a^4$ | $a$ এর চতুর্থ ঘাত | $a$ এর চতুর্থ ঘাত | $4$ | $a$ |

::: formula $a$ এর $n$ তম ঘাত
$$\underbrace{a\times a\times a\times\cdots\times a}_{n\text{ বার } a}=a^n$$
$a^n$ হলো $a$ এর $n$ তম **ঘাত বা শক্তি**, $n$ হলো ঘাতের **সূচক**, আর $a$ হলো **ভিত্তি**। এখানে $n$ একটি স্বাভাবিক সংখ্যা: $1, 2, 3, \ldots$

পাঠ্যবইয়ে কোথাও কোথাও সূচককেও "ঘাত" বলা হয়েছে, যেমন "$a^2$ এর ক্ষেত্রে $a$ এর ঘাত বা সূচক $2$"। তখন ঘাত মানে উপরের ছোট সংখ্যাটি।
:::

::: concept "বর্গ" আর "ঘন" নাম কেন?
$3$ সারিতে $3$টি করে ছোট ঘর সাজালে একটি **বর্গ** হয়, ঘর লাগে $3^2=9$টি। আর $2$টি করে লম্বা, চওড়া ও উঁচু করে ছোট বাক্স সাজালে একটি **ঘনক** হয়, বাক্স লাগে $2^3=8$টি।
:::

::: fig চিত্র: $3^2$ দিয়ে বর্গ, $2^3$ দিয়ে ঘনক
<svg viewBox="0 0 440 200" width="420" class="anim">
<rect x="50" y="50" width="32" height="32" class="fillA sA s1"/>
<rect x="82" y="50" width="32" height="32" class="fillA sA s1"/>
<rect x="114" y="50" width="32" height="32" class="fillA sA s1"/>
<rect x="50" y="82" width="32" height="32" class="fillA sA s2"/>
<rect x="82" y="82" width="32" height="32" class="fillA sA s2"/>
<rect x="114" y="82" width="32" height="32" class="fillA sA s2"/>
<rect x="50" y="114" width="32" height="32" class="fillA sA s3"/>
<rect x="82" y="114" width="32" height="32" class="fillA sA s3"/>
<rect x="114" y="114" width="32" height="32" class="fillA sA s3"/>
<text x="98" y="38" class="num s1" text-anchor="middle">3</text>
<text x="36" y="103" class="num s1" text-anchor="middle">3</text>
<text x="98" y="180" class="num s3" text-anchor="middle">3<tspan dy="-8" font-size="11">2</tspan><tspan dy="8"> = 3 × 3 = 9</tspan></text>
<rect x="270" y="70" width="38" height="38" class="fillB sB s4"/>
<rect x="270" y="108" width="38" height="38" class="fillB sB s4"/>
<rect x="308" y="70" width="38" height="38" class="fillB sB s4"/>
<rect x="308" y="108" width="38" height="38" class="fillB sB s4"/>
<polygon points="270,70 308,70 322,56 284,56" class="fillC sC s5"/>
<polygon points="284,56 322,56 336,42 298,42" class="fillC sC s5"/>
<polygon points="308,70 346,70 360,56 322,56" class="fillC sC s5"/>
<polygon points="322,56 360,56 374,42 336,42" class="fillC sC s5"/>
<polygon points="346,70 360,56 360,94 346,108" class="fillD sD s6"/>
<polygon points="360,56 374,42 374,80 360,94" class="fillD sD s6"/>
<polygon points="346,108 360,94 360,132 346,146" class="fillD sD s6"/>
<polygon points="360,94 374,80 374,118 360,132" class="fillD sD s6"/>
<text x="256" y="113" class="num s4" text-anchor="middle">2</text>
<text x="336" y="32" class="num s5" text-anchor="middle">2</text>
<text x="370" y="148" class="num s6" text-anchor="middle">2</text>
<text x="318" y="180" class="num s6" text-anchor="middle">2<tspan dy="-8" font-size="11">3</tspan><tspan dy="8"> = 2 × 2 × 2 = 8</tspan></text>
</svg>
:::

::: warn
**অক্ষর গোনো, গুণ চিহ্ন নয়।** $a\times a\times a$ তে গুণ চিহ্ন $2$টি, কিন্তু $a$ আছে $3$টি। তাই এটি $a^3$, $a^2$ নয়। সূচক = $a$ মোট কত বার লেখা আছে।
:::

### সূচক $1$ লেখা হয় না

$a$ একা থাকলে $a$ আছে $1$ বার। তাই সূচক $1$, কিন্তু আমরা তা লিখি না — যেমন $1x$ না লিখে শুধু $x$ লিখি।

::: formula সূচক $1$
$$a=a^1,\qquad x=x^1,\qquad 2=2^1$$
কোথাও সূচক লেখা না থাকলে সূচক $1$ ধরবে।
:::

### সংখ্যার ঘাত ও অক্ষরের ঘাত

::: compare সংখ্যা বনাম অক্ষর
| বিষয় | ভিত্তি সংখ্যা | ভিত্তি অক্ষর |
|---|---|---|
| উদাহরণ | $2^4$ | $a^4$ |
| ভাঙলে | $2\times2\times2\times2$ | $a\times a\times a\times a$ |
| শেষ ফল | $16$ — সূচক আর থাকে না | $a^4$ — সূচক থেকেই যায় |
| কারণ | গুণ করে ফেলা যায় | $a$ এর মান জানা নেই |
:::

::: example পাঠ্যবইয়ের উদাহরণ: সংখ্যা ও অক্ষরের ঘাত একসাথে
মান বা সরল রূপ বের করো: (ক) $2^3+3^2$ &emsp;(খ) $a^4+2^4$

::: sol

<div style="break-inside:avoid">

**(ক)**
$$\begin{aligned}
2^3+3^2 &= 2\times2\times2+3\times3 \\
&= 8+9 \\
&= 17
\end{aligned}$$

</div>

<div style="break-inside:avoid">

**(খ)** $a$ এর মান জানা নেই, তাই $a^4$ যেমন আছে তেমনই থাকবে।
$$\begin{aligned}
a^4+2^4 &= a^4+2\times2\times2\times2 \\
&= a^4+16
\end{aligned}$$

</div>

**উত্তর:** (ক) $17$ &emsp;(খ) $a^4+16$
:::
:::
