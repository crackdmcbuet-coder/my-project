## ৭.৪ স্থানাঙ্কের ধারণা

এতক্ষণ সমীকরণ সমাধান করেছ হিসাব করে। এবার শিখবে ছবি এঁকে সমাধান করা। তার প্রথম ধাপ হলো, একটি বিন্দু ঠিক কোথায় আছে তা সংখ্যা দিয়ে বলতে পারা।

### লেখচিত্র কী, কেন লাগে

::: concept হিসাবকে ছবিতে দেখা
ক্রিকেট খেলায় কোন ওভারে কত রান হলো, তা সংখ্যার তালিকায় পড়তে সময় লাগে। একই তথ্য ছবিতে আঁকা থাকলে এক নজরে বোঝা যায় রান কখন বেশি উঠেছে। সংখ্যা বা সমীকরণের তথ্যকে ছক কাগজে বিন্দু ও রেখা দিয়ে আঁকলে যে ছবি পাওয়া যায়, সেটিই **লেখচিত্র**।

লেখচিত্র আঁকতে হলে প্রতিটি বিন্দুকে তার ঠিক জায়গায় বসাতে হয়। সেই জায়গার "ঠিকানা" হলো **স্থানাঙ্ক**।
:::

### আসন খুঁজে বের করা

::: concept একটি সংখ্যা দিয়ে আসন চেনা যায় না
একটি শ্রেণিকক্ষে পাশাপাশি $10$টি কলাম আর নিচ থেকে উপরে $7$টি সারি। মোট আসন $10\times 7=70$টি।

- কেউ বলল, "লিজা $3$ নম্বর কলামে বসে।" ওই কলামে $7$টি আসন, তাই কোনটি লিজার তা বোঝা গেল না।
- কেউ বলল, "লিজা $2$ নম্বর সারিতে বসে।" ওই সারিতে $10$টি আসন, এবারও বোঝা গেল না।
- দুটি তথ্য একসাথে জানলে, অর্থাৎ $3$ নম্বর কলাম **এবং** $2$ নম্বর সারি, আসন পাওয়া যায় মাত্র একটি।
:::

::: fig চিত্র: শ্রেণিকক্ষের আসনবিন্যাস ($10\times 7$); রঙিন কলাম ও সারি যেখানে মিলেছে, সেটি লিজার আসন
<svg viewBox="0 0 440 310" width="430" class="anim">
<rect x="130" y="40" width="30" height="210" class="fillA s1" style="stroke:none"/>
<rect x="70" y="190" width="300" height="30" class="fillC s2" style="stroke:none"/>
<rect x="130" y="190" width="30" height="30" class="fillB sB s3"/>
<line x1="70" y1="40" x2="70" y2="250" class="thin"/>
<line x1="100" y1="40" x2="100" y2="250" class="thin"/>
<line x1="130" y1="40" x2="130" y2="250" class="thin"/>
<line x1="160" y1="40" x2="160" y2="250" class="thin"/>
<line x1="190" y1="40" x2="190" y2="250" class="thin"/>
<line x1="220" y1="40" x2="220" y2="250" class="thin"/>
<line x1="250" y1="40" x2="250" y2="250" class="thin"/>
<line x1="280" y1="40" x2="280" y2="250" class="thin"/>
<line x1="310" y1="40" x2="310" y2="250" class="thin"/>
<line x1="340" y1="40" x2="340" y2="250" class="thin"/>
<line x1="370" y1="40" x2="370" y2="250" class="thin"/>
<line x1="70" y1="250" x2="370" y2="250" class="thin"/>
<line x1="70" y1="220" x2="370" y2="220" class="thin"/>
<line x1="70" y1="190" x2="370" y2="190" class="thin"/>
<line x1="70" y1="160" x2="370" y2="160" class="thin"/>
<line x1="70" y1="130" x2="370" y2="130" class="thin"/>
<line x1="70" y1="100" x2="370" y2="100" class="thin"/>
<line x1="70" y1="70" x2="370" y2="70" class="thin"/>
<line x1="70" y1="40" x2="370" y2="40" class="thin"/>
<text x="85" y="267" class="num" text-anchor="middle">1</text>
<text x="115" y="267" class="num" text-anchor="middle">2</text>
<text x="145" y="267" class="num b tA" text-anchor="middle">3</text>
<text x="175" y="267" class="num" text-anchor="middle">4</text>
<text x="205" y="267" class="num" text-anchor="middle">5</text>
<text x="235" y="267" class="num" text-anchor="middle">6</text>
<text x="265" y="267" class="num" text-anchor="middle">7</text>
<text x="295" y="267" class="num" text-anchor="middle">8</text>
<text x="325" y="267" class="num" text-anchor="middle">9</text>
<text x="355" y="267" class="num" text-anchor="middle">10</text>
<text x="58" y="240" class="num" text-anchor="middle">1</text>
<text x="58" y="210" class="num b tC" text-anchor="middle">2</text>
<text x="58" y="180" class="num" text-anchor="middle">3</text>
<text x="58" y="150" class="num" text-anchor="middle">4</text>
<text x="58" y="120" class="num" text-anchor="middle">5</text>
<text x="58" y="90" class="num" text-anchor="middle">6</text>
<text x="58" y="60" class="num" text-anchor="middle">7</text>
<circle cx="145" cy="205" r="4" class="dot s3"/>
<text x="220" y="294" class="bn" text-anchor="middle">অনুভূমিক (শয়ান) দিক: কলাম নম্বর</text>
<text x="150" y="19" class="bn" text-anchor="middle" transform="rotate(-90 150 145)">উল্লম্ব (খাড়া) দিক: সারি নম্বর</text>
</svg>
:::

ছকে দুটি দিক ব্যবহার করেছি। দিক দুটির নাম মনে রাখো।

::: compare দুই রকম রেখা
| বৈশিষ্ট্য | অনুভূমিক রেখা | উল্লম্ব রেখা |
|---|---|---|
| অন্য নাম | শয়ান রেখা | খাড়া রেখা |
| কোন দিকে যায় | বাঁ থেকে ডানে | নিচ থেকে উপরে |
| চেনা উদাহরণ | ঘরের মেঝের কিনারা | দরজার খাড়া পাশ |
| এই দিক বরাবর গুনলে জানা যায় | কত নম্বর কলাম | কত নম্বর সারি |
:::

### রেনে দেকার্তের ধারণা

ফরাসি গণিতবিদ **রেনে দেকার্তে** (Rene Descartes, $1596$–$1650$) প্রথম স্থানাঙ্কের ধারণা দেন। তিনি দেখান, দুটি রেখা পরস্পরকে লম্বভাবে ছেদ করলে তাদের সাহায্যে যেকোনো বিন্দুর অবস্থান দুটি সংখ্যা দিয়ে বলা যায়।

::: formula বিন্দুর অবস্থান লেখার নিয়ম
দুটি রেখা $O$ বিন্দুতে পরস্পরকে লম্বভাবে ছেদ করেছে: একটি অনুভূমিক রেখা $OX$, অন্যটি উল্লম্ব রেখা $OY$। $O$ থেকে যাত্রা শুরু করে কোনো বিন্দুতে পৌঁছাতে

- প্রথমে $OX$ বরাবর ডানদিকে $a$ একক,
- তারপর $OY$ এর সমান্তরাল রেখা বরাবর উপরদিকে $b$ একক

যেতে হলে বিন্দুটির অবস্থান $(a,\ b)$।
:::

ডানদিক আর উপরদিক ছাড়া অন্য দিকেও বিন্দু থাকতে পারে। সেগুলোর কথা আসবে পরের অংশে (৭.৫)।

### লিজার অবস্থান $L(3,2)$

লিজাকে একটি বিন্দু $L$ ধরি। শ্রেণিকক্ষের একটি নির্দিষ্ট বিন্দু $O$ থেকে লিজার কাছে যেতে হবে।

প্রতিটি আসনের মাঝখানকে একটি বিন্দু ভাবো। পাশাপাশি বা উপর-নিচ দুটি আসনের মাঝখানের দূরত্ব $1$ একক। $O$ বিন্দুটি এমন জায়গায় নিই, যেন $1$ নম্বর কলাম তার $1$ একক ডানে এবং $1$ নম্বর সারি তার $1$ একক উপরে থাকে। তাহলে $3$ নম্বর কলাম $O$ থেকে $3$ একক ডানে, আর $2$ নম্বর সারি $2$ একক উপরে।

::: steps $O$ থেকে $L$ এ পৌঁছানো
1. **শুরু:** $O$ বিন্দুতে দাঁড়াও।
2. **ডানে চলো:** $OX$ বরাবর $3$ একক গেলে $M$ বিন্দু পাবে।
3. **উপরে চলো:** $M$ থেকে $OY$ এর সমান্তরাল রেখা বরাবর $2$ একক উঠলে $L$ বিন্দু পাবে।
4. **লেখো:** আগে ডানের সংখ্যা, পরে উপরের সংখ্যা। অবস্থান $(3,2)$, আর নামসহ লিখলে $L(3,2)$।
:::

::: fig চিত্র: $O$ থেকে $3$ একক ডানে $M$, সেখান থেকে $2$ একক উপরে $L(3,2)$
<svg viewBox="0 0 390 265" width="380" class="anim">
<line x1="125" y1="200" x2="125" y2="65" class="grid"/>
<line x1="170" y1="200" x2="170" y2="65" class="grid"/>
<line x1="215" y1="200" x2="215" y2="65" class="grid"/>
<line x1="260" y1="200" x2="260" y2="65" class="grid"/>
<line x1="305" y1="200" x2="305" y2="65" class="grid"/>
<line x1="80" y1="155" x2="305" y2="155" class="grid"/>
<line x1="80" y1="110" x2="305" y2="110" class="grid"/>
<line x1="80" y1="65" x2="305" y2="65" class="grid"/>
<line x1="42" y1="200" x2="329" y2="200" class="axis arrow2 s1"/>
<line x1="80" y1="238" x2="80" y2="41" class="axis arrow2 s1"/>
<text x="341" y="205" class="lbl s1" text-anchor="middle">X</text>
<text x="80" y="33" class="lbl s1" text-anchor="middle">Y</text>
<text x="30" y="205" class="lbl s1" text-anchor="middle">X′</text>
<text x="80" y="256" class="lbl s1" text-anchor="middle">Y′</text>
<text x="69" y="217" class="lbl s1" text-anchor="middle">O</text>
<text x="125" y="217" class="num small s1" text-anchor="middle">1</text>
<text x="170" y="217" class="num small s1" text-anchor="middle">2</text>
<text x="215" y="217" class="num small s1" text-anchor="middle">3</text>
<text x="260" y="217" class="num small s1" text-anchor="middle">4</text>
<text x="305" y="217" class="num small s1" text-anchor="middle">5</text>
<text x="69" y="159" class="num small s1" text-anchor="middle">1</text>
<text x="69" y="114" class="num small s1" text-anchor="middle">2</text>
<text x="69" y="69" class="num small s1" text-anchor="middle">3</text>
<circle cx="80" cy="200" r="3.5" class="dot s1"/>
<line x1="80" y1="200" x2="215" y2="200" pathLength="1" class="draw s2 thick sA"/>
<circle cx="215" cy="200" r="3.5" class="dot s3"/>
<text x="229" y="193" class="lbl s3" text-anchor="middle">M</text>
<text x="147.5" y="191" class="bn small tA s2" text-anchor="middle">3 একক</text>
<line x1="215" y1="200" x2="215" y2="110" pathLength="1" class="draw s4 thick sB"/>
<text x="224" y="141.5" class="bn small tB s4">2 একক</text>
<circle cx="215" cy="110" r="4.5" class="dot s5"/>
<text x="225" y="102" class="num b s5"><tspan class="lbl">L</tspan>(3, 2)</text>
<line x1="215" y1="110" x2="80" y2="110" class="dash aux s6"/>
</svg>
:::

চিত্রে $OX$ রেখাকে বাঁদিকে বাড়ালে $OX'$ আর $OY$ রেখাকে নিচের দিকে বাড়ালে $OY'$ পাওয়া যায়।

::: tip
মনে রাখার কৌশল: **"আগে হাঁটো, পরে ওঠো"**। প্রথম সংখ্যাটি হাঁটার (ডানে), দ্বিতীয়টি ওঠার (উপরে)।
:::

### সংখ্যা দুটির ক্রম বদলানো যায় না

::: concept $(3,2)$ আর $(2,3)$ কি একই জায়গা?
$(3,2)$ মানে $3$ একক ডানে, তারপর $2$ একক উপরে। $(2,3)$ মানে $2$ একক ডানে, তারপর $3$ একক উপরে। একই সংখ্যা দুটি, কিন্তু পথ আলাদা, তাই পৌঁছানোর জায়গাও আলাদা।
:::

::: fig চিত্র: $L(3,2)$ ও $K(2,3)$ দুটি আলাদা বিন্দু
<svg viewBox="0 -16 330 251" width="320" class="anim">
<line x1="87" y1="205" x2="87" y2="37" class="grid"/>
<line x1="129" y1="205" x2="129" y2="37" class="grid"/>
<line x1="171" y1="205" x2="171" y2="37" class="grid"/>
<line x1="213" y1="205" x2="213" y2="37" class="grid"/>
<line x1="255" y1="205" x2="255" y2="37" class="grid"/>
<line x1="45" y1="163" x2="255" y2="163" class="grid"/>
<line x1="45" y1="121" x2="255" y2="121" class="grid"/>
<line x1="45" y1="79" x2="255" y2="79" class="grid"/>
<line x1="45" y1="37" x2="255" y2="37" class="grid"/>
<line x1="45" y1="205" x2="279" y2="205" class="axis arrow s1"/>
<line x1="45" y1="205" x2="45" y2="13" class="axis arrow s1"/>
<text x="291" y="210" class="lbl s1" text-anchor="middle">X</text>
<text x="45" y="5" class="lbl s1" text-anchor="middle">Y</text>
<text x="34" y="222" class="lbl s1" text-anchor="middle">O</text>
<text x="87" y="222" class="num small s1" text-anchor="middle">1</text>
<text x="129" y="222" class="num small s1" text-anchor="middle">2</text>
<text x="171" y="222" class="num small s1" text-anchor="middle">3</text>
<text x="213" y="222" class="num small s1" text-anchor="middle">4</text>
<text x="255" y="222" class="num small s1" text-anchor="middle">5</text>
<text x="34" y="167" class="num small s1" text-anchor="middle">1</text>
<text x="34" y="125" class="num small s1" text-anchor="middle">2</text>
<text x="34" y="83" class="num small s1" text-anchor="middle">3</text>
<text x="34" y="41" class="num small s1" text-anchor="middle">4</text>
<path d="M45 205 H171 V121" pathLength="1" class="draw s2 thick sA"/>
<circle cx="171" cy="121" r="4.5" class="dot s3"/>
<text x="180" y="114" class="num b tA s3"><tspan class="lbl">L</tspan>(3, 2)</text>
<path d="M45 202 H129 V79" pathLength="1" class="draw s4 thick sB"/>
<circle cx="129" cy="79" r="4.5" class="dot s5"/>
<text x="138" y="72" class="num b tB s5"><tspan class="lbl">K</tspan>(2, 3)</text>
</svg>
:::

::: warn
$(3,2)$ লেখার জায়গায় $(2,3)$ লিখলে অন্য একটি বিন্দু বোঝায়। বন্ধনীর ভেতরে প্রথমে সবসময় অনুভূমিক দিকের সংখ্যা, পরে উল্লম্ব দিকের সংখ্যা লিখবে। দুটি সংখ্যা সমান হলে, যেমন $(4,4)$, কেবল তখনই অদলবদলে কিছু বদলায় না।
:::

### কয়েকটি উদাহরণ

::: example বাড়তি উদাহরণ ১: ছবি দেখে অবস্থান লেখা
নিচের চিত্রে প্রতি ঘর $1$ একক। $A$, $B$, $C$ ও $D$ বিন্দুর অবস্থান লেখো।

::: fig চিত্র: ছকে চারটি বিন্দু
<svg viewBox="0 0 360 265" width="340">
<line x1="81" y1="235" x2="81" y2="55" class="grid"/>
<line x1="117" y1="235" x2="117" y2="55" class="grid"/>
<line x1="153" y1="235" x2="153" y2="55" class="grid"/>
<line x1="189" y1="235" x2="189" y2="55" class="grid"/>
<line x1="225" y1="235" x2="225" y2="55" class="grid"/>
<line x1="261" y1="235" x2="261" y2="55" class="grid"/>
<line x1="297" y1="235" x2="297" y2="55" class="grid"/>
<line x1="45" y1="199" x2="297" y2="199" class="grid"/>
<line x1="45" y1="163" x2="297" y2="163" class="grid"/>
<line x1="45" y1="127" x2="297" y2="127" class="grid"/>
<line x1="45" y1="91" x2="297" y2="91" class="grid"/>
<line x1="45" y1="55" x2="297" y2="55" class="grid"/>
<line x1="45" y1="235" x2="321" y2="235" class="axis arrow"/>
<line x1="45" y1="235" x2="45" y2="31" class="axis arrow"/>
<text x="333" y="240" class="lbl" text-anchor="middle">X</text>
<text x="45" y="23" class="lbl" text-anchor="middle">Y</text>
<text x="34" y="252" class="lbl" text-anchor="middle">O</text>
<text x="81" y="252" class="num small" text-anchor="middle">1</text>
<text x="117" y="252" class="num small" text-anchor="middle">2</text>
<text x="153" y="252" class="num small" text-anchor="middle">3</text>
<text x="189" y="252" class="num small" text-anchor="middle">4</text>
<text x="225" y="252" class="num small" text-anchor="middle">5</text>
<text x="261" y="252" class="num small" text-anchor="middle">6</text>
<text x="297" y="252" class="num small" text-anchor="middle">7</text>
<text x="34" y="203" class="num small" text-anchor="middle">1</text>
<text x="34" y="167" class="num small" text-anchor="middle">2</text>
<text x="34" y="131" class="num small" text-anchor="middle">3</text>
<text x="34" y="95" class="num small" text-anchor="middle">4</text>
<text x="34" y="59" class="num small" text-anchor="middle">5</text>
<circle cx="81" cy="91" r="4.5" class="dot"/>
<text x="93" y="84" class="lbl b" text-anchor="middle">A</text>
<circle cx="189" cy="199" r="4.5" class="dot"/>
<text x="201" y="192" class="lbl b" text-anchor="middle">B</text>
<circle cx="261" cy="127" r="4.5" class="dot"/>
<text x="273" y="120" class="lbl b" text-anchor="middle">C</text>
<circle cx="189" cy="55" r="4.5" class="dot"/>
<text x="201" y="48" class="lbl b" text-anchor="middle">D</text>
</svg>
:::

::: sol
প্রতিটি বিন্দুর জন্য $O$ থেকে কত একক ডানে এবং কত একক উপরে, তা গুনি।

| বিন্দু | ডানে | উপরে | অবস্থান |
|---|---|---|---|
| $A$ | $1$ | $4$ | $(1,4)$ |
| $B$ | $4$ | $1$ | $(4,1)$ |
| $C$ | $6$ | $3$ | $(6,3)$ |
| $D$ | $4$ | $5$ | $(4,5)$ |

$A$ ও $B$ তে একই দুটি সংখ্যা আছে, কিন্তু ক্রম আলাদা বলে বিন্দু দুটিও আলাদা।

**উত্তর:** $A(1,4)$, $B(4,1)$, $C(6,3)$, $D(4,5)$
:::
:::

::: example বাড়তি উদাহরণ ২: অবস্থান জেনে পথ বলা
একটি বিন্দু $P$ এর অবস্থান $(5,7)$। $O$ থেকে $P$ তে কীভাবে যাবে?

::: sol
প্রথম সংখ্যা $5$, তাই $O$ থেকে $OX$ বরাবর $5$ একক ডানে যাব।

দ্বিতীয় সংখ্যা $7$, তাই সেখান থেকে $OY$ এর সমান্তরাল রেখা বরাবর $7$ একক উপরে উঠব।

**উত্তর:** $5$ একক ডানে, তারপর $7$ একক উপরে।
:::
:::

::: example বাড়তি উদাহরণ ৩: একজনের সাপেক্ষে আরেকজন
লিজার অবস্থান $(3,2)$। রাফি বসে লিজার থেকে $4$ একক ডানে ও $3$ একক উপরে। রাফির অবস্থান কত?

::: sol
$$\begin{aligned}
O \text{ থেকে ডানে মোট দূরত্ব} &= 3+4 = 7 \text{ একক} \\
O \text{ থেকে উপরে মোট দূরত্ব} &= 2+3 = 5 \text{ একক}
\end{aligned}$$

ডানের সংখ্যার সাথে ডানের সংখ্যা, উপরের সংখ্যার সাথে উপরের সংখ্যা যোগ করেছি।

**উত্তর:** রাফির অবস্থান $(7,5)$
:::
:::
