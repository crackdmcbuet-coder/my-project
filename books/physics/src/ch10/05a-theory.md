## ১০.৫ তড়িৎ ক্ষেত্র ও বলরেখা

কুলম্বের সূত্র দিয়ে দুটি চার্জের মধ্যকার বল বের করা যায়। কিন্তু প্রতিবার নতুন চার্জ এনে পুরো সূত্রটি আবার কষতে হয়। এই ঝামেলা কমায় একটি নতুন রাশি, তার নাম **তড়িৎ ক্ষেত্র** (Electric Field)।

### চেনা একটি উপমা: মাধ্যাকর্ষণজনিত ত্বরণ

::: concept একবার হিসাব, বারবার ব্যবহার
পৃথিবীর টানে কোনো বস্তুর ওপর কত বল, তা জানতে তুমি প্রতিবার মহাকর্ষ সূত্র কষো না। একবার মাধ্যাকর্ষণজনিত ত্বরণ $g$ বের করে রেখেছ, তারপর যে বস্তুই আসুক, তার ভর $m$ দিয়ে গুণ করলেই বল: $F = mg$।

তড়িৎ বলের বেলায়ও একই কৌশল। কোনো জায়গার $E$ একবার জেনে নাও, তারপর সেখানে যে চার্জই রাখো, তার মান দিয়ে গুণ করলেই বল।
:::

::: fig চিত্র: $g$ যেমন ভরের জন্য, $E$ তেমন চার্জের জন্য
<svg viewBox="0 0 480 250" width="480" class="anim">
<rect x="8" y="8" width="224" height="234" rx="10" class="fillC nostroke"/>
<rect x="248" y="8" width="224" height="234" rx="10" class="fillB nostroke"/>
<text x="120" y="30" class="bn b tC" text-anchor="middle">মহাকর্ষের বেলায়</text>
<text x="360" y="30" class="bn b tB" text-anchor="middle">তড়িতের বেলায়</text>
<circle cx="120" cy="176" r="34" style="fill:#8fc7a2;stroke:#18794e"/>
<text x="120" y="181" class="bn small" text-anchor="middle">পৃথিবী</text>
<circle cx="120" cy="66" r="12" class="fillN sN s1"/>
<text x="100" y="71" class="lbl s1" text-anchor="end">m</text>
<line x1="120" y1="80" x2="120" y2="122" class="sC thick arrow s2"/>
<text x="130" y="106" class="lbl tC s2" text-anchor="start">F = mg</text>
<circle cx="360" cy="176" r="20" class="" style="fill:#f9b9b3;stroke:#b42318"/>
<line x1="350" y1="176" x2="370" y2="176" class="" style="stroke:#b42318;stroke-width:2.2"/>
<line x1="360" y1="166" x2="360" y2="186" class="" style="stroke:#b42318;stroke-width:2.2"/>
<text x="388" y="181" class="lbl" text-anchor="start">q</text>
<circle cx="360" cy="104" r="10" class="s1" style="fill:#f9b9b3;stroke:#b42318"/>
<line x1="355" y1="104" x2="365" y2="104" class="s1" style="stroke:#b42318;stroke-width:2.2"/>
<line x1="360" y1="99" x2="360" y2="109" class="s1" style="stroke:#b42318;stroke-width:2.2"/>
<text x="342" y="108" class="lbl s1" text-anchor="end">q<tspan font-size="11" dy="4">0</tspan></text>
<line x1="360" y1="92" x2="360" y2="48" class="sB thick arrow s2"/>
<text x="370" y="70" class="lbl tB s2" text-anchor="start">F = q<tspan font-size="11" dy="4">0</tspan><tspan dy="-4">E</tspan></text>
<text x="120" y="232" class="bn small s3" text-anchor="middle">আগে g জানো, পরে m দিয়ে গুণ</text>
<text x="360" y="232" class="bn small s3" text-anchor="middle">আগে E জানো, পরে q<tspan font-size="9" dy="3">0</tspan><tspan dy="-3"> দিয়ে গুণ</tspan></text>
</svg>
:::

::: compare মহাকর্ষ ও তড়িতের মিল-অমিল
| বিষয় | মহাকর্ষ | তড়িৎ |
|---|---|---|
| কে ক্ষেত্র তৈরি করে | পৃথিবীর ভর $M$ | চার্জ $q$ |
| কে বল অনুভব করে | কাছে রাখা ভর $m$ | কাছে রাখা চার্জ $q_0$ |
| আগে থেকে জানা রাশি | $g$ | $E$ |
| বলের সূত্র | $F = mg$ | $F = q_0E$ |
| জানা রাশির একক | $\mathrm{N/kg}$ (বা $\mathrm{m\,s^{-2}}$) | $\mathrm{N/C}$ |
| বলের ধরন | শুধু আকর্ষণ | আকর্ষণ বা বিকর্ষণ |
:::

### তড়িৎ ক্ষেত্র কী

যেকোনো চার্জ তার চারপাশের জায়গাটিকে বদলে দেয়। সেখানে অন্য একটি চার্জ আনলেই সেটি বল অনুভব করে। চারপাশের এই প্রভাবটিই হলো চার্জটির তৈরি তড়িৎ ক্ষেত্র।

::: formula তড়িৎ ক্ষেত্র (Electric Field)
কোনো চার্জের চারপাশে যে অঞ্চলে অন্য একটি চার্জ আনলে সেটি তড়িৎ বল অনুভব করে, সেই অঞ্চলে চার্জটির তড়িৎ ক্ষেত্র আছে।

কোনো বিন্দুতে তড়িৎ ক্ষেত্রের মান $E$ হলো সেই বিন্দুতে রাখা **একক ধনাত্মক চার্জের ওপর ক্রিয়াশীল বল**:
$$E = \frac{F}{q_0}$$
$E$-কে **ক্ষেত্র প্রাবল্য** বা **তড়িৎ তীব্রতা**ও বলা হয়। তিনটি নামে একই রাশি বোঝায়।
:::

::: steps ক্ষেত্রের ধারণাটি দুই ধাপে ভাবো
1. **ক্ষেত্র তৈরি:** চার্জ $q$ তার চারপাশে তড়িৎ ক্ষেত্র $E$ তৈরি করে। অন্য চার্জ না থাকলেও এই ক্ষেত্র থাকে।
2. **বল অনুভব:** সেই ক্ষেত্রে আরেকটি চার্জ $q_0$ আনলে সেটি $F = q_0E$ বল অনুভব করে।
:::

### $E = k\dfrac{q}{r^2}$ সূত্রটি কোথা থেকে আসে

ধরো, $q$ চার্জ থেকে $r$ দূরত্বে $q_0$ চার্জ রাখা হলো।

::: steps কুলম্বের সূত্র থেকে প্রতিপাদন
1. **বল লেখো:** কুলম্বের সূত্র থেকে $q_0$-এর ওপর বল $F = k\dfrac{q\,q_0}{r^2}$।
2. **একক চার্জের বল নাও:** দুই পাশকে $q_0$ দিয়ে ভাগ করো, $\dfrac{F}{q_0} = k\dfrac{q}{r^2}$।
3. **নাম দাও:** বাঁ পাশের $\dfrac{F}{q_0}$-ই হলো $E$। তাই $E = k\dfrac{q}{r^2}$।
4. **উল্টো করে ব্যবহার করো:** $E$ জানা থাকলে যেকোনো চার্জের ওপর বল $F = q_0E$।
:::

::: formula তড়িৎ ক্ষেত্রের দুটি সূত্র
$$E = k\frac{q}{r^2} \qquad\qquad F = Eq$$

| প্রতীক | অর্থ | একক (SI) |
|:---|:---|:---|
| $E$ | তড়িৎ ক্ষেত্র / ক্ষেত্র প্রাবল্য / তড়িৎ তীব্রতা | $\mathrm{N/C}$ |
| $q$ (প্রথম সূত্রে) | যে চার্জ ক্ষেত্রটি তৈরি করছে | $\mathrm{C}$ |
| $r$ | ওই চার্জ থেকে বিন্দুটির দূরত্ব | $\mathrm{m}$ |
| $k$ | ধ্রুবক, মান $9\times10^9$ | $\mathrm{N\,m^2/C^2}$ |
| $F$ | ক্ষেত্রে রাখা চার্জের ওপর বল | $\mathrm{N}$ |
| $q$ (দ্বিতীয় সূত্রে) | যে চার্জ বল অনুভব করছে | $\mathrm{C}$ |
:::

::: warn দুই সূত্রের $q$ এক নয়
পাঠ্যবইয়ে দুই সূত্রেই $q$ লেখা। $E = kq/r^2$-এ $q$ হলো ক্ষেত্রের **উৎস**। $F = Eq$-তে $q$ হলো সেই ক্ষেত্রে **এনে রাখা** চার্জ। গুলিয়ে না ফেলতে আমরা দ্বিতীয়টিকে $q_0$ লিখছি।
:::

### দূরত্ব বাড়লে $E$ কীভাবে কমে

সূত্রে $r^2$ আছে হরে। তাই দূরত্ব $2$ গুণ হলে $E$ হয় $\dfrac14$, দূরত্ব $3$ গুণ হলে $\dfrac19$।

::: fig চিত্র: চার্জ থেকে যত দূরে, তড়িৎ ক্ষেত্র তত দুর্বল
<svg viewBox="0 0 460 200" width="460" class="anim">
<circle cx="50" cy="80" r="16" class="" style="fill:#f9b9b3;stroke:#b42318"/>
<line x1="42" y1="80" x2="58" y2="80" class="" style="stroke:#b42318;stroke-width:2.2"/>
<line x1="50" y1="72" x2="50" y2="88" class="" style="stroke:#b42318;stroke-width:2.2"/>
<text x="50" y="48" class="lbl" text-anchor="middle">q</text>
<line x1="155" y1="80" x2="243" y2="80" class="sB arrow s1" style="stroke-width:1.5"/>
<circle cx="155" cy="80" r="3" class="dot s1"/>
<line x1="155" y1="90" x2="155" y2="112" class="dash thin s1"/>
<line x1="50" y1="112" x2="155" y2="112" class="thin sG arrow2 s1"/>
<text x="102.5" y="107" class="lbl s1" text-anchor="middle">r</text>
<text x="159" y="64" class="lbl tB s1" text-anchor="start">E</text>
<line x1="260" y1="80" x2="282" y2="80" class="sB arrow s2" style="stroke-width:1.5"/>
<circle cx="260" cy="80" r="3" class="dot s2"/>
<line x1="260" y1="90" x2="260" y2="134" class="dash thin s2"/>
<line x1="50" y1="134" x2="260" y2="134" class="thin sG arrow2 s2"/>
<text x="207.5" y="129" class="lbl s2" text-anchor="middle"><tspan style="font-family:KaTeX_Main,serif;font-style:normal">2</tspan>r</text>
<text x="264" y="64" class="lbl tB s2" text-anchor="start">E/<tspan style="font-family:KaTeX_Main,serif;font-style:normal">4</tspan></text>
<line x1="365" y1="80" x2="374.8" y2="80" class="sB arrow s3" style="stroke-width:1.5"/>
<circle cx="365" cy="80" r="3" class="dot s3"/>
<line x1="365" y1="90" x2="365" y2="156" class="dash thin s3"/>
<line x1="50" y1="156" x2="365" y2="156" class="thin sG arrow2 s3"/>
<text x="312.5" y="151" class="lbl s3" text-anchor="middle"><tspan style="font-family:KaTeX_Main,serif;font-style:normal">3</tspan>r</text>
<text x="369" y="64" class="lbl tB s3" text-anchor="start">E/<tspan style="font-family:KaTeX_Main,serif;font-style:normal">9</tspan></text>
<line x1="50" y1="98" x2="50" y2="162" class="dash thin"/>
<text x="230" y="190" class="bn small" text-anchor="middle">কমলা তীর = E; তীরের দৈর্ঘ্য E-এর মানের সমানুপাতে আঁকা</text>
</svg>
:::

::: fig চিত্র: $E$ বনাম $r$ লেখচিত্র; কাছে খুব খাড়া, দূরে প্রায় সমতল
<svg viewBox="0 0 440 246" width="420" class="anim">
<line x1="70" y1="160" x2="392.5" y2="160" class="grid"/>
<line x1="70" y1="120" x2="392.5" y2="120" class="grid"/>
<line x1="70" y1="80" x2="392.5" y2="80" class="grid"/>
<line x1="70" y1="40" x2="392.5" y2="40" class="grid"/>
<line x1="145" y1="200" x2="145" y2="24" class="grid"/>
<line x1="220" y1="200" x2="220" y2="24" class="grid"/>
<line x1="295" y1="200" x2="295" y2="24" class="grid"/>
<line x1="370" y1="200" x2="370" y2="24" class="grid"/>
<line x1="70" y1="200" x2="415" y2="200" class="axis arrow"/>
<line x1="70" y1="200" x2="70" y2="11.2" class="axis arrow"/>
<text x="62" y="45" class="num" text-anchor="end">E</text>
<text x="62" y="125" class="num" text-anchor="end">E/2</text>
<text x="62" y="165" class="num" text-anchor="end">E/4</text>
<text x="145" y="218" class="num" text-anchor="middle">r</text>
<text x="220" y="218" class="num" text-anchor="middle">2r</text>
<text x="295" y="218" class="num" text-anchor="middle">3r</text>
<text x="370" y="218" class="num" text-anchor="middle">4r</text>
<path d="M142.8 30L145.8 43.2L148.8 54.9L151.8 65.3L154.8 74.7L157.8 83.1L160.8 90.7L163.8 97.6L166.8 103.9L169.8 109.5L172.8 114.8L175.8 119.5L178.8 123.9L181.8 127.9L184.8 131.7L187.8 135.1L190.8 138.3L193.8 141.2L196.8 144L199.8 146.5L202.8 148.9L205.8 151.2L208.8 153.3L211.8 155.2L214.8 157L217.8 158.8L220.7 160.4L223.8 161.9L226.8 163.4L229.8 164.7L232.8 166L235.8 167.2L238.8 168.4L241.8 169.5L244.8 170.5L247.8 171.5L250.8 172.5L253.8 173.3L256.8 174.2L259.8 175L262.8 175.8L265.8 176.5L268.8 177.2L271.8 177.9L274.8 178.5L277.8 179.1L280.8 179.7L283.8 180.3L286.8 180.8L289.8 181.4L292.8 181.9L295.8 182.3L298.8 182.8L301.8 183.2L304.8 183.7L307.8 184.1L310.8 184.5L313.8 184.9L316.8 185.2L319.8 185.6L322.8 185.9L325.8 186.2L328.8 186.6L331.8 186.9L334.8 187.2L337.8 187.4L340.8 187.7L343.8 188L346.8 188.2L349.8 188.5L352.8 188.7L355.7 189L358.8 189.2L361.8 189.4L364.8 189.6L367.8 189.8L370.8 190L373.8 190.2L376.8 190.4L379.8 190.6L382.8 190.8L385.8 191L388.8 191.1L391.8 191.3" pathLength="1" class="draw s1 sB thick"/>
<circle cx="145" cy="40" r="4" class="fillRed nostroke s2"/>
<text x="158" y="57" class="bn small s2" text-anchor="start">r দূরত্বে E</text>
<circle cx="220" cy="160" r="4" class="fillRed nostroke s3"/>
<text x="228" y="151" class="bn small s3" text-anchor="start">2r-এ E/4</text>
<circle cx="295" cy="182.2" r="4" class="fillRed nostroke s4"/>
<text x="303" y="173.2" class="bn small s4" text-anchor="start">3r-এ E/9</text>
<circle cx="370" cy="190" r="4" class="fillRed nostroke s5"/>
<text x="378" y="181" class="bn small s5" text-anchor="start">4r-এ E/16</text>
<text x="242.5" y="238" class="bn" text-anchor="middle">চার্জ থেকে দূরত্ব</text>
<text x="82" y="16" class="bn" text-anchor="start">তড়িৎ ক্ষেত্রের মান</text>
</svg>
:::

### তড়িৎ ক্ষেত্র ভেক্টর রাশি

$F = Eq$ সূত্রে বল $F$ ভেক্টর, চার্জ $q$ স্কেলার। কাজেই $E$-কে ভেক্টর হতেই হবে। এর মান ও দিক দুটিই আছে।

::: cards $E$-এর পরিচয়
- **দিক**
  একটি ধনাত্মক চার্জ রাখলে সেটি যেদিকে বল পেত, সেটিই $E$-এর দিক।
- **$+$ চার্জের ক্ষেত্র**
  চার্জ থেকে বাইরের দিকে।
- **$-$ চার্জের ক্ষেত্র**
  চার্জের দিকে, ভেতরমুখী।
- **একক**
  $E = F/q$, তাই একক $\mathrm{N/C}$ (অন্যভাবে $\mathrm{N\,C^{-1}}$)।
:::

::: fig চিত্র: একই ক্ষেত্রে $+$ ও $-$ চার্জের ওপর বলের দিক বিপরীত
<svg viewBox="0 0 460 168" width="460" class="anim">
<line x1="20" y1="30" x2="205" y2="30" class="sA thin arrow"/>
<line x1="20" y1="58" x2="205" y2="58" class="sA thin arrow"/>
<line x1="20" y1="102" x2="205" y2="102" class="sA thin arrow"/>
<line x1="20" y1="130" x2="205" y2="130" class="sA thin arrow"/>
<line x1="255" y1="30" x2="440" y2="30" class="sA thin arrow"/>
<line x1="255" y1="58" x2="440" y2="58" class="sA thin arrow"/>
<line x1="255" y1="102" x2="440" y2="102" class="sA thin arrow"/>
<line x1="255" y1="130" x2="440" y2="130" class="sA thin arrow"/>
<text x="200" y="22" class="lbl tA" text-anchor="middle">E</text>
<text x="435" y="22" class="lbl tA" text-anchor="middle">E</text>
<circle cx="85" cy="80" r="12" class="s1" style="fill:#f9b9b3;stroke:#b42318"/>
<line x1="79" y1="80" x2="91" y2="80" class="s1" style="stroke:#b42318;stroke-width:2.2"/>
<line x1="85" y1="74" x2="85" y2="86" class="s1" style="stroke:#b42318;stroke-width:2.2"/>
<line x1="99" y1="80" x2="165" y2="80" class="sB thick arrow s2"/>
<text x="172" y="85" class="lbl tB s2" text-anchor="start">F</text>
<circle cx="380" cy="80" r="12" class="s3" style="fill:#bcdcfa;stroke:#1b6ca8"/>
<line x1="374" y1="80" x2="386" y2="80" class="s3" style="stroke:#1b6ca8;stroke-width:2.2"/>
<line x1="366" y1="80" x2="300" y2="80" class="sB thick arrow s4"/>
<text x="293" y="85" class="lbl tB s4" text-anchor="end">F</text>
<text x="112" y="156" class="bn s2" text-anchor="middle">+ চার্জ: বল E-এর দিকে</text>
<text x="347" y="156" class="bn s4" text-anchor="middle">− চার্জ: বল E-এর উল্টো দিকে</text>
</svg>
:::

::: tip মান আর দিক আলাদা করে বের করো
হিসাবের সময় সূত্রে চার্জের শুধু **মান** বসাও। এরপর চিহ্ন দেখে দিক লেখো। **$E$-এর দিক:** উৎস চার্জ $+$ হলে বাইরের দিকে, $-$ হলে চার্জের দিকে। **$F$-এর দিক:** রাখা চার্জ $+$ হলে $E$-এর দিকে, $-$ হলে $E$-এর উল্টো দিকে।
:::

::: compare তড়িৎ ক্ষেত্র $E$ বনাম তড়িৎ বল $F$
| বৈশিষ্ট্য | তড়িৎ ক্ষেত্র $E$ | তড়িৎ বল $F$ |
|---|---|---|
| কী বোঝায় | একক ধনাত্মক চার্জের ওপর বল | রাখা চার্জটির ওপর মোট বল |
| সূত্র | $E = kq/r^2$ | $F = q_0E$ |
| একক | $\mathrm{N/C}$ | $\mathrm{N}$ |
| কয়টি চার্জ লাগে | একটিই যথেষ্ট | অন্তত দুটি |
| $q_0$-এর ওপর নির্ভরতা | নির্ভর করে না | $q_0$ যত বড়, বল তত বেশি |
| দিক | $+$ চার্জে বলের দিক | $q_0$ ধনাত্মক হলে $E$-এর দিকে, ঋণাত্মক হলে উল্টো দিকে |
:::

### গাণিতিক উদাহরণ

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ২৮৬): চার্জ থেকে ক্ষেত্র
$5\,\mathrm{C}$ চার্জ থেকে $10\,\mathrm{m}$ দূরে তড়িৎ ক্ষেত্রের মান কত?

::: sol
**দেওয়া আছে:** চার্জ $q = 5\,\mathrm{C}$, দূরত্ব $r = 10\,\mathrm{m}$, $k = 9\times10^9\,\mathrm{N\,m^2/C^2}$

**নির্ণেয়:** তড়িৎ ক্ষেত্র $E$

**সূত্র:** $E = k\dfrac{q}{r^2}$

$$\begin{aligned}
E &= \frac{9\times10^9\times5}{10^2}\,\mathrm{N/C} \\
&= \frac{45\times10^9}{100}\,\mathrm{N/C} \\
&= 4.5\times10^8\,\mathrm{N/C}
\end{aligned}$$

**উত্তর:** $4.5\times10^8\,\mathrm{N/C}$
:::
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ২৮৬): বল থেকে ক্ষেত্র
$3\,\mathrm{C}$ চার্জের একটি বস্তু কোনো জায়গায় $10\,\mathrm{N}$ বল অনুভব করছে। সেখানে তড়িৎ ক্ষেত্রের মান কত?

::: sol
**দেওয়া আছে:** বল $F = 10\,\mathrm{N}$, চার্জ $q = 3\,\mathrm{C}$

**নির্ণেয়:** তড়িৎ ক্ষেত্র $E$

**সূত্র:** $F = qE$, কাজেই $E = \dfrac{F}{q}$

$$\begin{aligned}
E &= \frac{10\,\mathrm{N}}{3\,\mathrm{C}} \\
&= 3.33\,\mathrm{N/C}
\end{aligned}$$

**উত্তর:** $3.33\,\mathrm{N/C}$
:::
:::

::: tip কোন সূত্র কখন
প্রশ্নে **দূরত্ব** দেওয়া থাকলে $E = kq/r^2$। প্রশ্নে **বল** দেওয়া থাকলে $E = F/q$।
:::

::: example বাড়তি উদাহরণ ১: ক্ষেত্র, তারপর বল
$+2\times10^{-6}\,\mathrm{C}$ চার্জ থেকে $0.3\,\mathrm{m}$ দূরের একটি বিন্দুতে (ক) তড়িৎ ক্ষেত্র কত? (খ) সেখানে $-3\times10^{-9}\,\mathrm{C}$ চার্জ রাখলে কত বল, কোন দিকে?

::: sol
**দেওয়া আছে:** $q = 2\times10^{-6}\,\mathrm{C}$, $r = 0.3\,\mathrm{m}$, $q_0$-এর মান $3\times10^{-9}\,\mathrm{C}$ (ঋণাত্মক), $k = 9\times10^9\,\mathrm{N\,m^2/C^2}$

**নির্ণেয়:** ক্ষেত্র $E$, বল $F$ ও এদের দিক

**(ক)** সূত্র $E = k\dfrac{q}{r^2}$
$$\begin{aligned}
E &= \frac{9\times10^9\times2\times10^{-6}}{(0.3)^2}\,\mathrm{N/C} \\
&= \frac{18\times10^3}{0.09}\,\mathrm{N/C} \\
&= 2\times10^5\,\mathrm{N/C}
\end{aligned}$$
উৎস ধনাত্মক, তাই দিক চার্জ থেকে বাইরের দিকে।

**(খ)** সূত্র $F = q_0E$
$$\begin{aligned}
F &= 3\times10^{-9}\times2\times10^5\,\mathrm{N} \\
&= 6\times10^{-4}\,\mathrm{N}
\end{aligned}$$
$q_0$ ঋণাত্মক, তাই বল $E$-এর উল্টো দিকে, অর্থাৎ উৎস চার্জের দিকে (আকর্ষণ)।

**উত্তর:** (ক) $2\times10^5\,\mathrm{N/C}$, বাইরের দিকে; (খ) $6\times10^{-4}\,\mathrm{N}$, উৎস চার্জের দিকে
:::
:::
