## ১.৪ সাধারণ ভগ্নাংশ: প্রকারভেদ, তুলনা, যোগ ও বিয়োগ

এতক্ষণ ছিল পুরো পুরো সংখ্যা। কিন্তু একটি রুটির অর্ধেক, বা একটি কেকের তিন ভাগের দুই ভাগ লিখতে হলে লাগে **ভগ্নাংশ**।

### ভগ্নাংশ কী

::: concept একটি ফিতা, পাঁচটি সমান টুকরো
একটি ফিতাকে **সমান** $5$ টুকরো করো। সেখান থেকে $3$ টুকরো নিলে তুমি পেলে ফিতাটির $\dfrac35$ অংশ।

- নিচের সংখ্যা $5$ হলো **হর**: পুরো জিনিসটি কয়টি সমান ভাগ হয়েছে।
- উপরের সংখ্যা $3$ হলো **লব**: তার মধ্যে কয়টি ভাগ নেওয়া হয়েছে।

ভাগগুলো সমান না হলে ভগ্নাংশ বলা যাবে না। আর হর কখনো $0$ হয় না, কারণ কোনো কিছুকে শূন্যটি ভাগে ভাগ করা যায় না।
:::

### সাধারণ ভগ্নাংশের তিন প্রকার

::: tree সাধারণ ভগ্নাংশ
- **সাধারণ ভগ্নাংশ**
  - **প্রকৃত** — লব হরের চেয়ে ছোট; যেমন $\dfrac35$
  - **অপ্রকৃত** — লব হরের চেয়ে বড়; যেমন $\dfrac85$
  - **মিশ্র** — পূর্ণ সংখ্যা ও প্রকৃত ভগ্নাংশ একসাথে; যেমন $1\dfrac23$
:::

::: fig চিত্র: তিন রকম ভগ্নাংশ, প্রতিটি পুরো ফিতা $=1$
<svg viewBox="0 0 480 212" width="480" class="anim">
<text x="12" y="40" class="bn b s1" text-anchor="start">প্রকৃত</text>
<text x="98" y="31" class="num s1" text-anchor="middle">3</text>
<line x1="91.5" y1="36" x2="104.5" y2="36" class="thin s1"/>
<text x="98" y="51" class="num s1" text-anchor="middle">5</text>
<rect x="130.00" y="20" width="30.00" height="32" class="fillA thin s1"/>
<rect x="160.00" y="20" width="30.00" height="32" class="fillA thin s1"/>
<rect x="190.00" y="20" width="30.00" height="32" class="fillA thin s1"/>
<rect x="220.00" y="20" width="30.00" height="32" class="thin s1"/>
<rect x="250.00" y="20" width="30.00" height="32" class="thin s1"/>
<rect x="130" y="20" width="150" height="32" class="s1"/>
<text x="296" y="41" class="bn s2" text-anchor="start">1 এর চেয়ে ছোট</text>
<text x="12" y="108" class="bn b s3" text-anchor="start">অপ্রকৃত</text>
<text x="98" y="99" class="num s3" text-anchor="middle">8</text>
<line x1="91.5" y1="104" x2="104.5" y2="104" class="thin s3"/>
<text x="98" y="119" class="num s3" text-anchor="middle">5</text>
<rect x="130.00" y="88" width="30.00" height="32" class="fillB thin s3"/>
<rect x="160.00" y="88" width="30.00" height="32" class="fillB thin s3"/>
<rect x="190.00" y="88" width="30.00" height="32" class="fillB thin s3"/>
<rect x="220.00" y="88" width="30.00" height="32" class="fillB thin s3"/>
<rect x="250.00" y="88" width="30.00" height="32" class="fillB thin s3"/>
<rect x="130" y="88" width="150" height="32" class="s3"/>
<rect x="296.00" y="88" width="30.00" height="32" class="fillB thin s3"/>
<rect x="326.00" y="88" width="30.00" height="32" class="fillB thin s3"/>
<rect x="356.00" y="88" width="30.00" height="32" class="fillB thin s3"/>
<rect x="386.00" y="88" width="30.00" height="32" class="thin s3"/>
<rect x="416.00" y="88" width="30.00" height="32" class="thin s3"/>
<rect x="296" y="88" width="150" height="32" class="s3"/>
<text x="12" y="176" class="bn b s4" text-anchor="start">মিশ্র</text>
<text x="102" y="167" class="num s4" text-anchor="middle">2</text>
<line x1="95.5" y1="172" x2="108.5" y2="172" class="thin s4"/>
<text x="102" y="187" class="num s4" text-anchor="middle">3</text>
<text x="91.5" y="177" class="num s4" text-anchor="end">1</text>
<rect x="130" y="156" width="150" height="32" class="fillC s4"/>
<rect x="296.00" y="156" width="50.00" height="32" class="fillC thin s4"/>
<rect x="346.00" y="156" width="50.00" height="32" class="fillC thin s4"/>
<rect x="396.00" y="156" width="50.00" height="32" class="thin s4"/>
<rect x="296" y="156" width="150" height="32" class="s4"/>
<text x="205" y="204" class="bn s5" text-anchor="middle">পূর্ণ 1</text>
<text x="371" y="204" class="bn s5" text-anchor="middle">প্রকৃত অংশ</text>
</svg>
:::

ছবিটি দেখো। একটি ফিতায় পাঁচ ভাগের আট ভাগ আঁটে না, তাই $\dfrac85$ আঁকতে দুটি ফিতা লাগে। আর $1\dfrac23$ মানে $1+\dfrac23$: একটি পুরো ফিতা, সাথে আরেকটির তিন ভাগের দুই ভাগ।

::: compare তিন প্রকার ভগ্নাংশ চেনার উপায়
| বৈশিষ্ট্য | প্রকৃত | অপ্রকৃত | মিশ্র |
|---|---|---|---|
| লব ও হর | লব $<$ হর | লব $>$ হর | পাশে একটি পূর্ণ সংখ্যা থাকে |
| মান | $1$ এর চেয়ে ছোট | $1$ এর চেয়ে বড় | $1$ এর চেয়ে বড় |
| উদাহরণ | $\dfrac27,\ \dfrac9{10}$ | $\dfrac73,\ \dfrac{11}4$ | $2\dfrac13,\ 5\dfrac34$ |
:::

::: tip
লব ও হর সমান হলে ভগ্নাংশটির মান ঠিক $1$; যেমন $\dfrac55=1$। এটি $1$ এর চেয়ে ছোট নয়, তাই একে প্রকৃত ভগ্নাংশ বলা হয় না; সাধারণত অপ্রকৃত ভগ্নাংশের দলেই ধরা হয়।
:::

### সমতুল ভগ্নাংশ

::: concept টুকরো বেশি, কিন্তু খাবার একই
একটি রুটির অর্ধেক খেলে $\dfrac12$ অংশ খাওয়া হয়। রুটিটি $4$ টুকরো করে $2$ টুকরো খেলেও ঠিক ততটুকুই খাওয়া হয়। তাই $\dfrac12=\dfrac24$। এভাবে দেখতে আলাদা কিন্তু মান সমান, এমন ভগ্নাংশকে বলে **সমতুল ভগ্নাংশ**।
:::

::: fig চিত্র: $\dfrac57$ ও $\dfrac{15}{21}$: ভাগ বেড়েছে, রঙিন অংশ একই আছে
<svg viewBox="0 0 470 170" width="470" class="anim">
<text x="28" y="35" class="num s1" text-anchor="middle">5</text>
<line x1="21.5" y1="40" x2="34.5" y2="40" class="thin s1"/>
<text x="28" y="55" class="num s1" text-anchor="middle">7</text>
<rect x="60.00" y="22" width="54.00" height="36" class="fillA thin s1"/>
<rect x="114.00" y="22" width="54.00" height="36" class="fillA thin s1"/>
<rect x="168.00" y="22" width="54.00" height="36" class="fillA thin s1"/>
<rect x="222.00" y="22" width="54.00" height="36" class="fillA thin s1"/>
<rect x="276.00" y="22" width="54.00" height="36" class="fillA thin s1"/>
<rect x="330.00" y="22" width="54.00" height="36" class="thin s1"/>
<rect x="384.00" y="22" width="54.00" height="36" class="thin s1"/>
<rect x="60" y="22" width="378" height="36" class="s1"/>
<text x="28" y="109" class="num s3" text-anchor="middle">15</text>
<line x1="17" y1="114" x2="39" y2="114" class="thin s3"/>
<text x="28" y="129" class="num s3" text-anchor="middle">21</text>
<rect x="60.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="78.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="96.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="114.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="132.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="150.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="168.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="186.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="204.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="222.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="240.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="258.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="276.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="294.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="312.00" y="96" width="18.00" height="36" class="fillB thin s3"/>
<rect x="330.00" y="96" width="18.00" height="36" class="thin s3"/>
<rect x="348.00" y="96" width="18.00" height="36" class="thin s3"/>
<rect x="366.00" y="96" width="18.00" height="36" class="thin s3"/>
<rect x="384.00" y="96" width="18.00" height="36" class="thin s3"/>
<rect x="402.00" y="96" width="18.00" height="36" class="thin s3"/>
<rect x="420.00" y="96" width="18.00" height="36" class="thin s3"/>
<rect x="60" y="96" width="378" height="36" class="s3"/>
<line x1="330" y1="10" x2="330" y2="144" class="dash hl s4"/>
<text x="249" y="82" class="bn s2" text-anchor="middle">প্রতিটি ঘরকে 3 টুকরো করি</text>
<text x="330" y="162" class="bn s4" text-anchor="middle">দুই ফিতায় রং একই দাগে শেষ</text>
</svg>
:::

<div style="break-inside:avoid">

উপরের ফিতার $7$টি ঘরের প্রতিটিকে $3$ টুকরো করলে মোট টুকরো হয় $7\times3=21$টি, আর রঙিন টুকরো হয় $5\times3=15$টি। রঙিন জায়গা কিন্তু একটুও বদলায়নি। তাই লব ও হরকে একই সংখ্যা দিয়ে গুণ করলে মান একই থাকে:

$$\dfrac57=\dfrac{5\times3}{7\times3}=\dfrac{15}{21}\qquad\text{উল্টো দিকে}\qquad \dfrac{15}{21}=\dfrac{15\div3}{21\div3}=\dfrac57$$

</div>

::: formula সমতুল ভগ্নাংশ পাওয়ার নিয়ম
কোনো ভগ্নাংশের লব ও হর দুটিকেই **শূন্য ছাড়া একই সংখ্যা** দিয়ে গুণ বা ভাগ করলে সমতুল ভগ্নাংশ পাওয়া যায়।
:::

::: formula সমতুল কি না, পরীক্ষা (আড়গুণন)
প্রথমটির লব $\times$ দ্বিতীয়টির হর $=$ প্রথমটির হর $\times$ দ্বিতীয়টির লব হলে ভগ্নাংশ দুটি সমতুল। গুণফল দুটি আলাদা হলে সমতুল নয়।
:::

**আড়গুণন কেন কাজ করে?** $\dfrac57$ ও $\dfrac{15}{21}$ এর হর এক করতে প্রথমটির লব-হরকে $21$ দিয়ে আর দ্বিতীয়টির লব-হরকে $7$ দিয়ে গুণ করো। দুটিরই হর তখন $7\times21$, আর লব হয় $5\times21$ ও $15\times7$। হর যখন এক, তখন লব সমান হলেই ভগ্নাংশ সমান। আড়গুণনে আমরা শুধু ওই দুটি লবই মিলিয়ে দেখি।

::: example সমতুল কি না যাচাই
(ক) $\dfrac57$ ও $\dfrac{15}{21}$  (খ) $\dfrac34$ ও $\dfrac{10}{12}$ সমতুল কি না দেখো।

::: sol
**(ক)** $5\times21=105$ এবং $7\times15=105$। গুণফল দুটি সমান, তাই ভগ্নাংশ দুটি সমতুল।

**(খ)** $3\times12=36$ এবং $4\times10=40$। $36\neq40$, তাই ভগ্নাংশ দুটি সমতুল নয়।

**উত্তর:** (ক) সমতুল; (খ) সমতুল নয়।
:::
:::

::: warn
লব ও হরে একই সংখ্যা **যোগ** বা **বিয়োগ** করলে সাধারণত ভগ্নাংশের মান বদলে যায়, তাই সমতুল ভগ্নাংশ পাওয়ার জন্য এটি করা যাবে না। যেমন $\dfrac12$ এর লব ও হরে $1$ যোগ করলে হয় $\dfrac23$, কিন্তু $\dfrac12\neq\dfrac23$ (কারণ $1\times3\neq2\times2$)। শুধু শূন্য ছাড়া একই সংখ্যা দিয়ে গুণ বা ভাগ চলবে।
:::

::: tip লঘিষ্ঠ আকার
লব ও হরকে তাদের গ.সা.গু. দিয়ে ভাগ করলে ভগ্নাংশটি সবচেয়ে ছোট সংখ্যায় লেখা যায়; একে **লঘিষ্ঠ আকার** বলে। যেমন $18$ ও $24$ এর গ.সা.গু. $6$, তাই $\dfrac{18}{24}=\dfrac{18\div6}{24\div6}=\dfrac34$। উত্তর সবসময় লঘিষ্ঠ আকারে লেখো।
:::

### মিশ্র ভগ্নাংশ ও অপ্রকৃত ভগ্নাংশের অদলবদল

::: fig চিত্র: $2\dfrac25$ কে পাঁচ ভাগের টুকরোয় ভাঙা
<svg viewBox="0 0 480 140" width="480" class="anim">
<rect x="10.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="38.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="66.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="94.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="122.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="10" y="30" width="140" height="36" class="s1"/>
<rect x="170.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="198.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="226.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="254.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="282.00" y="30" width="28.00" height="36" class="fillA thin s1"/>
<rect x="170" y="30" width="140" height="36" class="s1"/>
<rect x="330.00" y="30" width="28.00" height="36" class="fillB thin s2"/>
<rect x="358.00" y="30" width="28.00" height="36" class="fillB thin s2"/>
<rect x="386.00" y="30" width="28.00" height="36" class="thin s2"/>
<rect x="414.00" y="30" width="28.00" height="36" class="thin s2"/>
<rect x="442.00" y="30" width="28.00" height="36" class="thin s2"/>
<rect x="330" y="30" width="140" height="36" class="s2"/>
<text x="80" y="20" class="bn s1" text-anchor="middle">পূর্ণ 1</text>
<text x="240" y="20" class="bn s1" text-anchor="middle">পূর্ণ 1</text>
<text x="80" y="88" class="bn s3" text-anchor="middle">5 টুকরো</text>
<text x="240" y="88" class="bn s3" text-anchor="middle">5 টুকরো</text>
<text x="400" y="88" class="bn s3" text-anchor="middle">2 টুকরো রঙিন</text>
<text x="240" y="124" class="bn s4" text-anchor="middle">5 + 5 + 2 = 12 টুকরো, প্রতিটি টুকরো 5 ভাগের 1 ভাগ</text>
</svg>
:::

প্রতিটি পুরো ফিতায় $5$টি করে টুকরো। দুটি পুরো ফিতায় $2\times5=10$টি, আর বাড়তি $2$টি; মোট $12$টি টুকরো। প্রতিটি টুকরো $\dfrac15$, তাই $2\dfrac25=\dfrac{12}5$।

::: formula মিশ্র ভগ্নাংশ থেকে অপ্রকৃত ভগ্নাংশ
$$\text{মিশ্র ভগ্নাংশ}=\dfrac{\text{পূর্ণসংখ্যা}\times\text{হর}+\text{লব}}{\text{হর}}$$
:::

::: example উদাহরণ ১
$2\dfrac25$ কে সাধারণ ভগ্নাংশে (অপ্রকৃত আকারে) লেখো।

::: sol

<div style="break-inside:avoid">

এখানে পূর্ণসংখ্যা $2$, লব $2$, হর $5$। সূত্রে বসাই:

$$\begin{aligned}
2\dfrac25&=\dfrac{2\times5+2}{5}\\[8pt]
&=\dfrac{10+2}5\\[8pt]
&=\dfrac{12}5
\end{aligned}$$

</div>

<div style="break-inside:avoid">

**কেন এমন হয়:** $2\dfrac25$ মানে $2+\dfrac25$। পূর্ণ সংখ্যা $2$ কে $\dfrac21$ লিখে হর $5$ বানাই:

$$\begin{aligned}
2+\dfrac25&=\dfrac21+\dfrac25\\[8pt]
&=\dfrac{2\times5}{1\times5}+\dfrac25\\[8pt]
&=\dfrac{10}5+\dfrac25\\[8pt]
&=\dfrac{12}5
\end{aligned}$$

</div>

**উত্তর:** $\dfrac{12}5$
:::
:::

উল্টো কাজটি করতে লাগে ভাগ। লবকে হর দিয়ে ভাগ করলে ভাগফল বলে কয়টি পুরো জিনিস হলো, আর ভাগশেষ বলে কয় টুকরো বেঁচে রইল।

<div style="break-inside:avoid">

::: steps অপ্রকৃত ভগ্নাংশ থেকে মিশ্র ভগ্নাংশ
1. **ভাগ করো:** লবকে হর দিয়ে ভাগ করো।
2. **পূর্ণ অংশ লেখো:** ভাগফলটি হবে পূর্ণসংখ্যা।
3. **ভগ্নাংশ অংশ লেখো:** ভাগশেষ হবে লব; হর আগেরটাই থাকবে।
:::

</div>

::: example অপ্রকৃত থেকে মিশ্র
$\dfrac{17}5$ কে মিশ্র ভগ্নাংশে লেখো।

::: sol

<div style="break-inside:avoid">

$17$ কে $5$ দিয়ে ভাগ করলে ভাগফল $3$, ভাগশেষ $2$; কারণ $5\times3=15$ এবং $17-15=2$।

$$\dfrac{17}5=3\dfrac25$$

</div>

**যাচাই:** $\dfrac{3\times5+2}5=\dfrac{17}5$, মিলে গেছে।

**উত্তর:** $3\dfrac25$
:::
:::

::: warn
$2\dfrac25$ মানে $2\times\dfrac25$ নয়; এর মানে $2+\dfrac25$। মাঝে একটি $+$ লুকিয়ে আছে, এটি মনে রেখো।
:::
