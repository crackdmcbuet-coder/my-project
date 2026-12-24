## ৩.৫ মহাকর্ষ বল ও দ্বিতীয় সূত্রের প্রয়োগ

দ্বিতীয় সূত্র থেকে জেনেছ, বল মাপা যায় ভর আর ত্বরণের গুণফল দিয়ে। এবার একটি সত্যিকারের বলের সাথে পরিচিত হও: **মহাকর্ষ বল** (পাঠ্যবইয়ের অনুচ্ছেদ ৩.৭)। প্রথমে এর সূত্র, তারপর সেখান থেকে $g$ ও ওজন, শেষে কপিকল ও সুতার সমস্যায় দ্বিতীয় সূত্রের ব্যবহার।

::: steps এই অংশের পথরেখা
1. **মহাকর্ষ সূত্র:** যেকোনো দুটি ভরের আকর্ষণ, $F=G\dfrac{m_1m_2}{r^2}$
2. **ওজন:** একটি ভর পৃথিবী হলে $F=G\dfrac{mM}{R^2}$
3. **$g$ এর মান:** $g=\dfrac{GM}{R^2}=9.8\,\mathrm{m/s^2}$, তাই ওজন $=mg$
4. **প্রয়োগ:** সুতা ও কপিকলে বাঁধা বস্তুর ত্বরণ বের করা
5. **নিজের হাতে:** রাবার ব্যান্ড দিয়ে ভর ও ওজন মাপা
:::

### মহাকর্ষ বল (Gravitational Force)

::: concept অদৃশ্য টান, সবার মাঝে
হাত থেকে কলম ছাড়লে সেটি মাটিতে পড়ে, কারণ পৃথিবী কলমকে টানে। এই টান শুধু পৃথিবীর একার নয়। যার **ভর আছে**, সে-ই অন্য ভরকে নিজের দিকে টানে: পৃথিবী কলমকে, কলম পৃথিবীকে, এমনকি তুমি তোমার বন্ধুকেও। তুমি আর বন্ধু সেটা টের পাও না, কারণ দুজনের ভর পৃথিবীর তুলনায় অতি সামান্য, টানটাও তাই অতি সামান্য।
:::

::: fig চিত্র: দুটি ভরের ভেতর মহাকর্ষীয় বল (পাঠ্যবইয়ের চিত্র ৩.০৭ অবলম্বনে); দুটি বলের মান সমান, দিক বিপরীত
<svg viewBox="0 0 520 180" width="520" class="anim">
<circle cx="110" cy="85" r="28" class="fillA sA"/>
<text x="110" y="91" class="lbl tA" text-anchor="middle">m<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<circle cx="410" cy="85" r="36" class="fillB sB"/>
<text x="410" y="91" class="lbl tB" text-anchor="middle">m<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<line x1="110" y1="121" x2="110" y2="158" class="thin dash sG s1"/>
<line x1="410" y1="125" x2="410" y2="158" class="thin dash sG s1"/>
<line x1="110" y1="150" x2="410" y2="150" class="arrow2 sG s1"/>
<text x="260" y="143" class="lbl s1" text-anchor="middle">r</text>
<line x1="138" y1="85" x2="218" y2="85" class="sR thick arrow s2"/>
<text x="178" y="76" class="lbl tR s2" text-anchor="middle">F</text>
<text x="182" y="38" class="bn s2" text-anchor="middle">m<tspan dy="4" font-size="11">2</tspan><tspan dy="-4">&#8203;</tspan> এর টান</text>
<line x1="180" y1="44" x2="180" y2="60" class="lead s2"/>
<line x1="374" y1="85" x2="294" y2="85" class="sR thick arrow s3"/>
<text x="334" y="76" class="lbl tR s3" text-anchor="middle">F</text>
<text x="334" y="38" class="bn s3" text-anchor="middle">m<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">&#8203;</tspan> এর টান</text>
<line x1="334" y1="44" x2="334" y2="60" class="lead s3"/>
</svg>
:::

::: formula মহাকর্ষ বলের সূত্র
$m_1$ ও $m_2$ ভরের দুটি বস্তুর মাঝের দূরত্ব $r$ হলে তাদের মধ্যে আকর্ষণ বল

$$\vec{F}=G\,\frac{m_1m_2}{r^2}\,\hat{r}$$

শুধু মান চাইলে $F=G\dfrac{m_1m_2}{r^2}$।

| প্রতীক | অর্থ | একক (SI) |
|---|:---|---|
| $F$ | দুই ভরের মাঝে মহাকর্ষ বল | $\mathrm{N}$ |
| $G$ | মহাকর্ষীয় ধ্রুবক, মান $6.67\times10^{-11}$ | $\mathrm{N\,m^2\,kg^{-2}}$ |
| $m_1,\ m_2$ | বস্তু দুটির ভর | $\mathrm{kg}$ |
| $r$ | বস্তু দুটির মাঝের দূরত্ব | $\mathrm{m}$ |
| $\hat{r}$ | বলের দিক দেখানো বিশেষ ভেক্টর | একক নেই |
:::

সূত্রটি থেকে তিনটি কথা পড়ে নেওয়া যায়।

::: cards সূত্রটি যা বলে
- **ভর বাড়লে বল বাড়ে**
  $F\propto m_1m_2$; একটি ভর $2$ গুণ করলে বলও $2$ গুণ।
- **দূরত্ব বাড়লে বল দ্রুত কমে**
  $F\propto\dfrac{1}{r^2}$; দূরত্ব $2$ গুণ করলে বল $4$ ভাগের $1$ ভাগ।
- **টান দুই দিকেই সমান**
  $m_1$ যত বলে $m_2$ কে টানে, $m_2$ ঠিক তত বলেই $m_1$ কে টানে।
:::

::: fig চিত্র: দূরত্ব বাড়লে মহাকর্ষ বল কীভাবে কমে
<svg viewBox="0 0 520 272" width="470" class="anim">
<line x1="145" y1="30" x2="145" y2="220" class="grid"/>
<text x="145" y="238" class="num" text-anchor="middle">r</text>
<line x1="220" y1="30" x2="220" y2="220" class="grid"/>
<text x="220" y="238" class="num" text-anchor="middle">2r</text>
<line x1="295" y1="30" x2="295" y2="220" class="grid"/>
<text x="295" y="238" class="num" text-anchor="middle">3r</text>
<line x1="370" y1="30" x2="370" y2="220" class="grid"/>
<text x="370" y="238" class="num" text-anchor="middle">4r</text>
<line x1="70" y1="50" x2="400" y2="50" class="grid"/>
<text x="62" y="54" class="num" text-anchor="end">F</text>
<line x1="70" y1="177.5" x2="400" y2="177.5" class="grid"/>
<text x="62" y="181.5" class="num" text-anchor="end">F/4</text>
<line x1="70" y1="201.111" x2="400" y2="201.111" class="grid"/>
<text x="62" y="205.111" class="num" text-anchor="end">F/9</text>
<line x1="70" y1="220" x2="415" y2="220" class="axis arrow"/>
<line x1="70" y1="220" x2="70" y2="20" class="axis arrow"/>
<text x="240" y="262" class="bn" text-anchor="middle">দুই ভরের দূরত্ব</text>
<text x="28" y="125" class="bn" text-anchor="middle" transform="rotate(-90 28 125)">আকর্ষণ বল</text>
<polyline points="145.0,50.0 148.8,65.8 152.5,79.5 156.2,91.5 160.0,101.9 163.8,111.2 167.5,119.4 171.2,126.7 175.0,133.3 178.8,139.1 182.5,144.4 186.2,149.2 190.0,153.6 193.8,157.6 197.5,161.2 201.2,164.5 205.0,167.5 208.8,170.3 212.5,172.9 216.2,175.3 220.0,177.5 223.8,179.5 227.5,181.5 231.3,183.2 235.0,184.9 238.8,186.4 242.5,187.9 246.2,189.2 250.0,190.5 253.8,191.7 257.5,192.8 261.2,193.9 265.0,194.9 268.8,195.8 272.5,196.7 276.2,197.5 280.0,198.3 283.8,199.1 287.5,199.8 291.2,200.5 295.0,201.1 298.8,201.7 302.5,202.3 306.2,202.9 310.0,203.4 313.8,203.9 317.5,204.4 321.2,204.9 325.0,205.3 328.8,205.7 332.5,206.1 336.2,206.5 340.0,206.9 343.8,207.2 347.5,207.6 351.2,207.9 355.0,208.2 358.8,208.5 362.5,208.8 366.2,209.1 370.0,209.4 373.8,209.6 377.5,209.9 381.2,210.1 385.0,210.4" class="sR thick draw s4" pathLength="1"/>
<circle cx="145" cy="50" r="4" class="fillRed s1"/>
<circle cx="220" cy="177.5" r="4" class="fillRed s2"/>
<circle cx="295" cy="201.111" r="4" class="fillRed s3"/>
<text x="158" y="48" class="bn s1" text-anchor="start">দূরত্ব r</text>
<text x="232" y="168" class="bn small s2" text-anchor="start">দূরত্ব 2 গুণ, বল 4 ভাগের 1 ভাগ</text>
<text x="307" y="193" class="bn small s3" text-anchor="start">দূরত্ব 3 গুণ, বল 9 ভাগের 1 ভাগ</text>
</svg>
:::

::: warn বড় ভর কি বেশি বলে টানে?
না। পৃথিবী তোমাকে যত বলে টানে, তুমিও পৃথিবীকে ঠিক তত বলে টানো। তবে $a=\dfrac{F}{m}$, তাই একই বলে ছোট ভরের ত্বরণ হয় বেশি আর বিশাল পৃথিবীর ত্বরণ হয় প্রায় শূন্য। এজন্যই কলমকে পড়তে দেখি, পৃথিবীকে উঠে আসতে দেখি না।
:::

::: example বাড়তি উদাহরণ: দুই বন্ধুর আকর্ষণ
$50\,\mathrm{kg}$ ভরের দুই বন্ধু পরস্পর থেকে $1\,\mathrm{m}$ দূরে আছে। তাদের মাঝে মহাকর্ষ বল কত? (বস্তু দুটিকে বিন্দুর মতো ধরো।)

::: sol
**দেওয়া আছে:** $m_1=m_2=50\,\mathrm{kg}$, $r=1\,\mathrm{m}$, $G=6.67\times10^{-11}\,\mathrm{N\,m^2\,kg^{-2}}$

**নির্ণেয়:** $F$

**সূত্র:** $F=G\dfrac{m_1m_2}{r^2}$

$$\begin{aligned}
F &= 6.67\times10^{-11}\times\frac{50\times50}{1^2}\,\mathrm{N} \\
&= 1.67\times10^{-7}\,\mathrm{N}
\end{aligned}$$

**উত্তর:** প্রায় $1.67\times10^{-7}\,\mathrm{N}$, এত ছোট যে অনুভব করা যায় না।
:::
:::

### পৃথিবীর আকর্ষণই বস্তুর ওজন

এবার দুটি ভরের একটিকে পৃথিবী ধরো, ভর $M$। তার পৃষ্ঠে $m$ ভরের একটি বস্তু আছে। পৃথিবী বস্তুটিকে নিজের **কেন্দ্রের দিকে** টানবে, আর এই টানের নামই বস্তুর **ওজন** (weight)।

::: formula পৃথিবীপৃষ্ঠে বস্তুর ওজন
$$F=G\,\frac{mM}{R^2}$$

এখানে $M$ পৃথিবীর ভর, $m$ বস্তুর ভর এবং $R$ পৃথিবীর **কেন্দ্র থেকে** বস্তু পর্যন্ত দূরত্ব।
:::

::: fig চিত্র: পৃথিবী ও তার পৃষ্ঠে রাখা $m$ ভরের বস্তু; $R$ মাপা হয় কেন্দ্র থেকে
<svg viewBox="0 0 520 265" width="520" class="anim">
<circle cx="170" cy="155" r="95" class="fillA sA"/>
<path d="M95 185 q25 -30 55 -14 q-6 28 -28 34 q-20 6 -27 -20 z" class="fillC sC thin"/>
<path d="M190 190 q26 -16 44 2 q-14 26 -36 24 q-14 -8 -8 -26 z" class="fillC sC thin"/>
<rect x="156" y="34" width="28" height="26" rx="3" class="fillB sB s1"/>
<text x="170" y="53" class="lbl s1" text-anchor="middle">m</text>
<line x1="170" y1="115" x2="170" y2="155" class="dash sG s2"/>
<circle cx="170" cy="155" r="4" class="dot s2"/>
<line x1="170" y1="60" x2="170" y2="112" class="sR thick arrow s3"/>
<line x1="152" y1="60" x2="152" y2="155" class="arrow2 sD s4"/>
<text x="138" y="113" class="lbl tD s4" text-anchor="middle">R</text>
<text x="330" y="40" class="bn s1" text-anchor="start">m ভরের বস্তু</text>
<line x1="326" y1="36" x2="185" y2="45" class="lead s1"/>
<text x="330" y="92" class="bn tR s3" text-anchor="start">আকর্ষণ বল F = বস্তুর ওজন</text>
<line x1="326" y1="88" x2="173" y2="88" class="lead s3"/>
<text x="330" y="152" class="bn s2" text-anchor="start">পৃথিবীর কেন্দ্র</text>
<line x1="326" y1="148" x2="175" y2="155" class="lead s2"/>
<text x="330" y="206" class="bn tA" text-anchor="start">পৃথিবী, ভর M</text>
<line x1="326" y1="202" x2="255" y2="190" class="lead"/>
</svg>
:::

::: warn $R$ মাপতে গিয়ে ভুল
বস্তু মাটিতে রাখা আছে বলে দূরত্ব শূন্য, এমন ভেবো না। $R$ মাপা হয় পৃথিবীর কেন্দ্র থেকে, পৃষ্ঠ থেকে নয়। পৃথিবীর ব্যাসার্ধ প্রায় $6370\,\mathrm{km}$, তাই গাছ বা দালানের মতো ছোটখাটো উচ্চতা যোগ করলে $R$ কার্যত বদলায় না; সেটা বাদ দেওয়া চলে।
:::

**কেন কেন্দ্র থেকে?** পৃথিবীর প্রতিটি অংশ আলাদাভাবে $m$ ভরকে টানে: কাছের অংশ বেশি, দূরের অংশ কম, কেউ একটু ডানে, কেউ একটু বামে। সবগুলো টান যোগ করলে ফল দাঁড়ায় এমন, যেন পৃথিবীর পুরো ভর একটি বিন্দুতে, অর্থাৎ কেন্দ্রে, জমা আছে। যেকোনো **সুষম গোলাকার** বস্তুর জন্যই এ কথা খাটে এবং এটি প্রমাণ করা যায়।

::: fig চিত্র: সুষম গোলকের সব অংশের মিলিত টান, কেন্দ্রে জমা সমান ভরের টানের সমান
<svg viewBox="0 0 520 285" width="440" class="anim">
<circle cx="120" cy="170" r="78" class="fillA sA"/>
<rect x="108" y="24" width="24" height="22" rx="3" class="fillB sB"/>
<text x="120" y="40" class="lbl" text-anchor="middle">m</text>
<line x1="120" y1="46" x2="77.5908" y2="134.588" class="sR thin arrow s1"/>
<circle cx="75" cy="140" r="3.5" class="dot s1"/>
<line x1="120" y1="46" x2="120" y2="119" class="sR thin arrow s1"/>
<circle cx="120" cy="125" r="3.5" class="dot s1"/>
<line x1="120" y1="46" x2="162.409" y2="134.588" class="sR thin arrow s1"/>
<circle cx="165" cy="140" r="3.5" class="dot s1"/>
<line x1="120" y1="46" x2="67.2076" y2="179.421" class="sR thin arrow s1"/>
<circle cx="65" cy="185" r="3.5" class="dot s1"/>
<line x1="120" y1="46" x2="120" y2="194" class="sR thin arrow s1"/>
<circle cx="120" cy="200" r="3.5" class="dot s1"/>
<line x1="120" y1="46" x2="172.792" y2="179.421" class="sR thin arrow s1"/>
<circle cx="175" cy="185" r="3.5" class="dot s1"/>
<text x="260" y="150" class="big b s2" text-anchor="middle">=</text>
<circle cx="400" cy="170" r="78" class="dash sA s2"/>
<rect x="388" y="24" width="24" height="22" rx="3" class="fillB sB s2"/>
<text x="400" y="40" class="lbl s2" text-anchor="middle">m</text>
<circle cx="400" cy="170" r="9" class="fillBlue sA s2"/>
<text x="420" y="175" class="lbl tA s2" text-anchor="start">M</text>
<line x1="400" y1="46" x2="400" y2="122" class="sR thick arrow s3"/>
<text x="412" y="86" class="lbl tR s3" text-anchor="start">F</text>
<text x="120" y="274" class="bn s1" text-anchor="middle">প্রতিটি অংশ আলাদা টানে</text>
<text x="400" y="274" class="bn s2" text-anchor="middle">যেন সব ভর কেন্দ্রে জমা</text>
</svg>
:::

### মাধ্যাকর্ষণজনিত ত্বরণ $g$ কোথা থেকে আসে

মুক্তভাবে পড়া বস্তুর ত্বরণকে $a$ না লিখে $g$ লেখা হয়। তাই পৃথিবীর টানের জন্য $F=ma$ হয়ে যায় $F=mg$। আগের অধ্যায়ে $g=9.8\,\mathrm{m/s^2}$ মেনে নিয়েছিলে, এবার মানটি নিজেই বের করো।

::: steps $g$ এর সূত্র প্রতিপাদন
1. **মহাকর্ষ সূত্র থেকে বল:** $F=G\dfrac{mM}{R^2}$
2. **দ্বিতীয় সূত্র থেকে একই বল:** $F=mg$
3. **দুটি সমান লেখো:** $G\dfrac{mM}{R^2}=mg$
4. **দুই পাশ থেকে $m$ কেটে দাও:** $g=\dfrac{GM}{R^2}$
:::

::: formula মাধ্যাকর্ষণজনিত ত্বরণ
$$g=\frac{GM}{R^2}$$

| প্রতীক | অর্থ | মান ও একক |
|---|:---|---|
| $g$ | পৃথিবীপৃষ্ঠে মাধ্যাকর্ষণজনিত ত্বরণ | $9.8\,\mathrm{m/s^2}$ |
| $G$ | মহাকর্ষীয় ধ্রুবক | $6.67\times10^{-11}\,\mathrm{N\,m^2\,kg^{-2}}$ |
| $M$ | পৃথিবীর ভর | $5.98\times10^{24}\,\mathrm{kg}$ |
| $R$ | পৃথিবীর ব্যাসার্ধ | $6.37\times10^{6}\,\mathrm{m}$ |
:::

মান বসিয়ে পাই

$$\begin{aligned}
g &= \frac{6.67\times10^{-11}\times5.98\times10^{24}}{(6.37\times10^{6})^2}\,\mathrm{m/s^2} \\
&= \frac{3.99\times10^{14}}{4.06\times10^{13}}\,\mathrm{m/s^2} \\
&= 9.8\,\mathrm{m/s^2}
\end{aligned}$$

::: tip সূত্রে $m$ নেই, এর মানে কী?
$g=\dfrac{GM}{R^2}$ সূত্রে বস্তুর নিজের ভর $m$ কাটা পড়ে গেছে। তাই বাতাসের বাধা না থাকলে ভারী পাথর আর হালকা পালক একই ত্বরণে পড়ে।
:::

$g$ জানা থাকলে আর $G$, $M$, $R$ নিয়ে হিসাব করতে হয় না:

::: formula ওজনের সহজ সূত্র
$$F=G\,\frac{mM}{R^2}=m\left(\frac{GM}{R^2}\right)=mg$$
:::

যেমন $50\,\mathrm{kg}$ ভরের মানুষের ওজন $50\times9.8=490\,\mathrm{N}$।

::: compare $G$ বনাম $g$
| বৈশিষ্ট্য | $G$ | $g$ |
|---|---|---|
| নাম | মহাকর্ষীয় ধ্রুবক | মাধ্যাকর্ষণজনিত ত্বরণ |
| মান | $6.67\times10^{-11}$ | পৃথিবীপৃষ্ঠে $9.8$ |
| একক | $\mathrm{N\,m^2\,kg^{-2}}$ | $\mathrm{m/s^2}$ |
| স্থানভেদে | সব জায়গায় একই | বদলায়, উপরে উঠলে কমে |
| রাশির ধরন | স্কেলার | ভেক্টর, দিক কেন্দ্রের দিকে |
| কিসের উপর নির্ভর করে | কোনো বস্তুর উপর নয় | গ্রহের ভর ও কেন্দ্র থেকে দূরত্ব |
:::

::: compare ভর বনাম ওজন
| বৈশিষ্ট্য | ভর | ওজন |
|---|---|---|
| কী বোঝায় | বস্তুতে পদার্থের পরিমাণ | বস্তুর উপর পৃথিবীর আকর্ষণ বল |
| একক | $\mathrm{kg}$ | $\mathrm{N}$ |
| রাশির ধরন | স্কেলার | ভেক্টর |
| স্থানভেদে | বদলায় না | $g$ বদলালে বদলায় |
| সম্পর্ক | $m$ | $w=mg$ |
:::

### উপরে উঠলে $g$ কত হয়

::: example উদাহরণ: স্পেস স্টেশনে $g$ (পাঠ্যবই পৃষ্ঠা ৮০)
পৃথিবীপৃষ্ঠ থেকে স্পেস স্টেশনের উচ্চতা আনুমানিক $100\,\mathrm{km}$ ধরলে সেখানে $g$ এর মান কত?

::: fig চিত্র: স্পেস স্টেশনের অবস্থান (উচ্চতা বোঝার সুবিধার জন্য বড় করে আঁকা, স্কেল অনুযায়ী নয়)
<svg viewBox="0 0 520 352" width="520" class="anim">
<circle cx="165" cy="195" r="110" class="fillA sA"/>
<circle cx="165" cy="195" r="150" class="dash sG"/>
<circle cx="165" cy="195" r="4" class="dot"/>
<line x1="165" y1="195" x2="165" y2="86" class="arrow2 sD s1"/>
<text x="155" y="146" class="lbl tD s1" text-anchor="end">R</text>
<line x1="165" y1="85" x2="165" y2="54" class="sB thick s2"/>
<text x="155" y="75" class="lbl tB s2" text-anchor="end">r</text>
<rect x="155" y="34" width="20" height="20" rx="3" class="fillGray s2"/>
<rect x="123" y="38" width="28" height="12" rx="0" class="fillBlue s2"/>
<rect x="179" y="38" width="28" height="12" rx="0" class="fillBlue s2"/>
<line x1="151" y1="44" x2="155" y2="44" class="s2"/>
<line x1="175" y1="44" x2="179" y2="44" class="s2"/>
<line x1="257.349" y1="76.7984" x2="237.648" y2="102.015" class="sR thick arrow s4"/>
<line x1="271.252" y1="166.53" x2="240.342" y2="174.812" class="sC thick arrow s3"/>
<text x="345" y="30" class="bn s2" text-anchor="start">স্পেস স্টেশন</text>
<line x1="341" y1="26" x2="208" y2="42" class="lead s2"/>
<text x="345" y="72" class="bn tB s2" text-anchor="start">উচ্চতা r = 100 km</text>
<line x1="341" y1="68" x2="168" y2="70" class="lead s2"/>
<text x="345" y="118" class="bn tR s4" text-anchor="start">g′ = 9.49 m/s²</text>
<line x1="341" y1="114" x2="249.499" y2="89.4066" class="lead s4"/>
<text x="345" y="170" class="bn tC s3" text-anchor="start">পৃষ্ঠে g = 9.8 m/s²</text>
<line x1="341" y1="166" x2="257.797" y2="170.671" class="lead s3"/>
<text x="345" y="222" class="bn tD s1" text-anchor="start">ব্যাসার্ধ R = 6370 km</text>
<line x1="341" y1="218" x2="168" y2="165" class="lead s1"/>
<text x="345" y="268" class="bn" text-anchor="start">পৃথিবীর কেন্দ্র</text>
<line x1="341" y1="264" x2="169" y2="198" class="lead"/>
</svg>
:::

::: sol
**দেওয়া আছে:** ব্যাসার্ধ $R=6370\,\mathrm{km}$, উচ্চতা $r=100\,\mathrm{km}$, পৃষ্ঠে $g=9.8\,\mathrm{m/s^2}$

**নির্ণেয়:** স্পেস স্টেশনে মাধ্যাকর্ষণজনিত ত্বরণ $g'$

**সূত্র:** কেন্দ্র থেকে স্টেশনের দূরত্ব $R+r$, তাই $g'=\dfrac{GM}{(R+r)^2}$ (এখানে $r$ পৃষ্ঠ থেকে উচ্চতা, মহাকর্ষ সূত্রের দুই ভরের মাঝের দূরত্ব নয়)

হর থেকে $R^2$ বের করে নিলে পরিচিত $\dfrac{GM}{R^2}=g$ চলে আসে:

$$\begin{aligned}
g' &= \frac{GM}{(R+r)^2} \\
&= \frac{GM}{R^2\left(1+\dfrac{r}{R}\right)^2} \\
&= \frac{g}{\left(1+\dfrac{r}{R}\right)^2}
\end{aligned}$$

এখন $\dfrac{r}{R}=\dfrac{100}{6370}=0.016$, তাই

$$\begin{aligned}
g' &= \frac{9.8}{(1.016)^2}\,\mathrm{m/s^2} \\
&= 9.49\,\mathrm{m/s^2}
\end{aligned}$$

**উত্তর:** $9.49\,\mathrm{m/s^2}$, অর্থাৎ পৃষ্ঠের মানের চেয়ে সামান্যই কম।
:::
:::

::: tip অনুপাতের কৌশল
উচ্চতার অঙ্কে $G$ ও $M$ এর মান বসানোর দরকার নেই। $g'=\dfrac{g}{(1+r/R)^2}$ ব্যবহার করো। $r$ ও $R$ একই এককে থাকলেই চলে, কারণ একক কাটাকাটি যায়।
:::

::: example বাড়তি উদাহরণ: পৃথিবীর ব্যাসার্ধের সমান উচ্চতায়
পৃথিবীপৃষ্ঠ থেকে $6370\,\mathrm{km}$ উপরে $g$ কত? সেখানে $50\,\mathrm{kg}$ ভরের বস্তুর ওজন কত?

::: sol
**দেওয়া আছে:** $r=R=6370\,\mathrm{km}$, $g=9.8\,\mathrm{m/s^2}$, $m=50\,\mathrm{kg}$

**নির্ণেয়:** $g'$ এবং ওজন $w'$

**সূত্র:** $g'=\dfrac{g}{(1+r/R)^2}$, $w'=mg'$

$$\begin{aligned}
g' &= \frac{9.8}{(1+1)^2} = 2.45\,\mathrm{m/s^2} \\
w' &= 50\times2.45 = 122.5\,\mathrm{N}
\end{aligned}$$

**উত্তর:** $g'=2.45\,\mathrm{m/s^2}$ এবং ওজন $122.5\,\mathrm{N}$ (পৃষ্ঠের $490\,\mathrm{N}$ এর চার ভাগের এক ভাগ)। ভর কিন্তু $50\,\mathrm{kg}$-ই থাকে।
:::
:::

### তাহলে মহাকাশচারী ওজনহীন অনুভব করেন কেন?

পাঠ্যবই প্রশ্নটি রেখে দিয়েছে: $g'$ তো শূন্য নয়, তবু মহাকাশচারীরা ভেসে বেড়ান কেন (চিত্র ৩.০৮)? উত্তর হলো, তাঁরা স্টেশনসহ **মুক্তভাবে পড়ছেন**।

::: concept ওজন আমরা টের পাই মেঝের ঠেলা থেকে
তুমি দাঁড়িয়ে থাকলে পৃথিবী তোমাকে নিচে টানে আর মেঝে তোমাকে উপরে ঠেলে। শরীর টের পায় এই **ঠেলাটাই**। ভাবো, লিফটের দড়ি ছিঁড়ে গেছে: তুমি আর লিফট একই $g$ ত্বরণে পড়ছ। মেঝে তোমার পা থেকে সরে যাচ্ছে একই হারে, তাই তোমাকে আর ঠেলছে না। পায়ের নিচের ওজন মাপার মেশিন তখন দেখাবে শূন্য।
:::

::: fig চিত্র: $50\,\mathrm{kg}$ ভরের মানুষ, একবার স্থির লিফটে, একবার মুক্তভাবে পড়তে থাকা লিফটে
<svg viewBox="0 0 520 290" width="520" class="anim">
<text x="125" y="20" class="bn b tA" text-anchor="middle">লিফট স্থির</text>
<line x1="125" y1="28" x2="125" y2="50" class="thick"/>
<rect x="55" y="50" width="140" height="178" rx="4" class="fillA sA"/>
<circle cx="105" cy="115" r="10" class="fillN sN "/>
<line x1="105" y1="125" x2="105" y2="161" class="thick "/>
<line x1="105" y1="135" x2="90" y2="151" class="thick "/>
<line x1="105" y1="135" x2="120" y2="151" class="thick "/>
<line x1="105" y1="161" x2="95" y2="191" class="thick "/>
<line x1="105" y1="161" x2="115" y2="191" class="thick "/>
<rect x="80" y="192" width="50" height="20" rx="3" class="fillGray"/>
<text x="105" y="207" class="num small" text-anchor="middle">490 N</text>
<line x1="150" y1="115" x2="150" y2="172" class="sR thick arrow s1"/>
<text x="158" y="150" class="lbl tR s1" text-anchor="start">mg</text>
<line x1="66" y1="192" x2="66" y2="135" class="sC thick arrow s1"/>
<text x="76" y="132" class="lbl tC s1" text-anchor="start">N</text>
<text x="125" y="254" class="bn" text-anchor="middle">মেশিন ঠেলে, N = mg</text>
<text x="125" y="276" class="bn" text-anchor="middle">ওজন অনুভূত হয়</text>
<text x="390" y="20" class="bn b tB s2" text-anchor="middle">লিফট মুক্তভাবে পড়ছে</text>
<rect x="320" y="50" width="140" height="178" rx="4" class="fillB sB s2"/>
<circle cx="370" cy="107" r="10" class="fillN sN s2"/>
<line x1="370" y1="117" x2="370" y2="153" class="thick s2"/>
<line x1="370" y1="127" x2="355" y2="143" class="thick s2"/>
<line x1="370" y1="127" x2="385" y2="143" class="thick s2"/>
<line x1="370" y1="153" x2="360" y2="183" class="thick s2"/>
<line x1="370" y1="153" x2="380" y2="183" class="thick s2"/>
<rect x="345" y="192" width="50" height="20" rx="3" class="fillGray s2"/>
<text x="370" y="207" class="num small s2" text-anchor="middle">0 N</text>
<line x1="415" y1="107" x2="415" y2="164" class="sR thick arrow s3"/>
<text x="423" y="142" class="lbl tR s3" text-anchor="start">mg</text>
<line x1="485" y1="110" x2="485" y2="167" class="sA thick arrow s3"/>
<text x="493" y="144" class="lbl tA s3" text-anchor="start">g</text>
<text x="390" y="254" class="bn s4" text-anchor="middle">মেশিন ঠেলে না, N = 0</text>
<text x="390" y="276" class="bn s4" text-anchor="middle">ওজনহীন মনে হয়</text>
</svg>
:::

::: fig চিত্র: কক্ষপথে ঘোরা মানেই মুক্তভাবে পড়তে থাকা (ওয়েব সংস্করণে স্টেশনটি ঘোরে)
<svg viewBox="0 0 520 310" width="520" class="anim">
<circle cx="170" cy="160" r="75" class="fillA sA"/>
<text x="170" y="166" class="bn tA" text-anchor="middle">পৃথিবী</text>
<circle cx="170" cy="160" r="115" class="dash sG s1"/>
<g class=""><animateTransform attributeName="transform" type="rotate" from="0 170 160" to="360 170 160" dur="9s" repeatCount="indefinite"/><rect x="161" y="37" width="18" height="16" rx="3" class="fillGray"/><rect x="141" y="40" width="17" height="10" rx="0" class="fillBlue"/><rect x="182" y="40" width="17" height="10" rx="0" class="fillBlue"/><line x1="201" y1="45" x2="262" y2="45" class="sB thick arrow"/><line x1="170" y1="53" x2="170" y2="82" class="sR thick arrow"/></g>
<line x1="330" y1="50" x2="372" y2="50" class="sB thick arrow s2"/>
<text x="382" y="55" class="bn tB s2" text-anchor="start">কক্ষপথ বরাবর বেগ</text>
<line x1="350" y1="82" x2="350" y2="114" class="sR thick arrow s3"/>
<text x="382" y="103" class="bn tR s3" text-anchor="start">পৃথিবীর টান</text>
<line x1="330" y1="146" x2="372" y2="146" class="dash sG s4"/>
<text x="382" y="151" class="bn s4" text-anchor="start">আসল পথ</text>
<rect x="322" y="180" width="190" height="74" rx="8" class="fillY sN s5"/>
<text x="417" y="205" class="bn small s5" text-anchor="middle">টানে সব সময় পড়ছে, কিন্তু</text>
<text x="417" y="224" class="bn small s5" text-anchor="middle">সামনেও ছুটছে বলে</text>
<text x="417" y="243" class="bn small s5" text-anchor="middle">মাটিতে পৌঁছায় না</text>
</svg>
:::

::: steps কক্ষপথে ভেসে থাকার ব্যাখ্যা
1. **টান আছে:** $100\,\mathrm{km}$ উপরেও $g'=9.49\,\mathrm{m/s^2}$, তাই পৃথিবী স্টেশন ও মহাকাশচারী দুজনকেই টানে।
2. **দুজনেই পড়ছে:** একই জায়গায় একই ত্বরণ $g'$, তাই স্টেশন ও মহাকাশচারী একসাথে পৃথিবীর দিকে পড়ে।
3. **তবু মাটিতে পৌঁছায় না:** স্টেশন একই সাথে প্রচণ্ড বেগে সামনে ছোটে। যতটা পড়ে, গোল পৃথিবীর পৃষ্ঠও ততটা বেঁকে সরে যায়।
4. **মেঝের ঠেলা নেই:** একসাথে পড়ায় মেঝে মহাকাশচারীকে ঠেলে না, তাই তিনি নিজেকে ওজনহীন মনে করেন।
:::

::: warn ওজনহীন অনুভব করা আর মহাকর্ষ না থাকা এক নয়
"মহাকাশে মহাকর্ষ নেই, তাই মানুষ ভাসে", এই কথাটি ভুল। মহাকর্ষ না থাকলে স্টেশন পৃথিবীর চারদিকে ঘুরতই না, সোজা ছুটে চলে যেত।
:::
