## ৬.৬ চতুর্ভুজ

*(পাঠ্যবই পৃষ্ঠা ১১৭–১২০)*

তিনটি রেখাংশে ঘেরা চিত্র হলো ত্রিভুজ। এবার আর একটি রেখাংশ বাড়াও — চারটি রেখাংশে ঘেরা চিত্র পাবে।

::: concept চারদিক ঘেরা চিত্র
বইয়ের পৃষ্ঠা, দরজা, ঘুড়ি, ক্যারম বোর্ড — সবগুলোর কিনারা চারটি সোজা দাগ। দাগ চারটি মাথায় মাথায় জুড়ে একটি জায়গাকে ঘিরে রেখেছে, কোথাও ফাঁক নেই। এমন চিত্রই **চতুর্ভুজ** ("চতুঃ" মানে চার, "ভুজ" মানে বাহু)।
:::

::: fig চিত্র: চতুর্ভুজ $ABCD$ — আগে চারটি বাহু, পরে দুটি কর্ণ
<svg viewBox="0 0 345 240" width="320" class="anim">
<line x1="45" y1="205" x2="300" y2="205" pathLength="1" class="draw s1"/>
<line x1="300" y1="205" x2="255" y2="62" pathLength="1" class="draw s2"/>
<line x1="255" y1="62" x2="82" y2="40" pathLength="1" class="draw s3"/>
<line x1="82" y1="40" x2="45" y2="205" pathLength="1" class="draw s4"/>
<text x="32.2" y="217.8" class="lbl s1" text-anchor="middle">A</text>
<text x="312.9" y="217.7" class="lbl s1" text-anchor="middle">B</text>
<text x="266.8" y="57.8" class="lbl s2" text-anchor="middle">C</text>
<text x="71.4" y="34.4" class="lbl s3" text-anchor="middle">D</text>
<line x1="45" y1="205" x2="255" y2="62" class="s5 dash aux"/>
<line x1="300" y1="205" x2="82" y2="40" class="s6 dash hl"/>
<text x="132" y="125" class="bn small tA s5" text-anchor="middle">কর্ণ AC</text>
<text x="210" y="181" class="bn small tB s6" text-anchor="middle">কর্ণ BD</text>
</svg>
:::

::: formula চতুর্ভুজ ও তার অংশ
চারটি রেখাংশ দিয়ে আবদ্ধ চিত্রকে **চতুর্ভুজ** বলে। $ABCD$ চতুর্ভুজকে প্রতীকে $\square ABCD$ লেখা হয়।

- **বাহু ($4$টি):** $AB,\ BC,\ CD,\ DA$
- **শীর্ষবিন্দু বা কৌণিক বিন্দু ($4$টি):** $A,\ B,\ C,\ D$
- **কোণ ($4$টি):** $\angle DAB,\ \angle ABC,\ \angle BCD,\ \angle CDA$
- **কর্ণ ($2$টি):** $AC$ ও $BD$ — মুখোমুখি দুই শীর্ষের সংযোগ রেখাংশ
:::

::: cards পাশাপাশি না মুখোমুখি?
- **সন্নিহিত বাহু**
  একই শীর্ষে মিলেছে: যেমন $AB$ ও $BC$।
- **বিপরীত বাহু**
  কোনো শীর্ষে মেলেনি: $AB$ ও $CD$; $BC$ ও $DA$।
- **বিপরীত কোণ**
  মুখোমুখি শীর্ষের কোণ: $\angle A$ ও $\angle C$; $\angle B$ ও $\angle D$।
:::

::: warn নাম লেখার নিয়ম
চতুর্ভুজের নাম লিখতে হয় শীর্ষগুলো **পরপর ঘুরে** — $ABCD$, $BCDA$ বা $DCBA$। উপরের চিত্রটিকে $ACBD$ লেখা ভুল, কারণ $A$-এর পাশের শীর্ষ $C$ নয়; $AC$ তো কর্ণ।
:::

::: example উদাহরণ: অংশগুলোর নাম
$\square PQRS$-এর বাহু, কর্ণ, বিপরীত বাহু ও বিপরীত কোণগুলোর নাম লেখো।

::: sol
শীর্ষগুলো পরপর $P, Q, R, S$; তারপর আবার $P$।

- বাহু: পাশাপাশি অক্ষর জোড়া দিয়ে $PQ,\ QR,\ RS,\ SP$।
- কর্ণ: একটি অক্ষর বাদ দিয়ে $PR$ ও $QS$।
- বিপরীত বাহু: $PQ$ ও $RS$; $QR$ ও $SP$।
- বিপরীত কোণ: $\angle P$ ও $\angle R$; $\angle Q$ ও $\angle S$।
:::
:::

### চতুর্ভুজের চার কোণের যোগফল

::: concept চার কোনা ছিঁড়ে দেখো
কাগজে একটি চতুর্ভুজ কেটে নাও। চারটি কোনা ছিঁড়ে তাদের ডগা একই বিন্দুতে বসাও। দেখবে, কোনাগুলো বিন্দুটির চারপাশ ঠিক ভরে ফেলেছে — ফাঁকও নেই, একটার উপর আরেকটাও ওঠেনি। এক বিন্দুর চারপাশে পুরো এক পাক $=360^\circ$।
:::

::: fig চিত্র: চার কোনা ছিঁড়ে এক বিন্দুতে বসালে পুরো এক পাক
<svg viewBox="0 0 480 225" width="430" class="anim">
<polygon points="45,190 225,190 215.8,85.4 68.4,57.1" class=""/>
<text x="32.3" y="203" class="lbl " text-anchor="middle">A</text>
<text x="237.4" y="203.5" class="lbl " text-anchor="middle">B</text>
<text x="228.8" y="82.8" class="lbl " text-anchor="middle">C</text>
<text x="58.1" y="51.2" class="lbl " text-anchor="middle">D</text>
<path d="M45 190 L50.2 160.5 A30 30 0 0 1 75 190 Z" class="fillA sA"/>
<text x="79.5" y="165.1" class="num small" text-anchor="middle">80°</text>
<path d="M225 190 L195 190 A30 30 0 0 1 222.4 160.1 Z" class="fillB sB"/>
<text x="191.8" y="163.6" class="num small" text-anchor="middle">85°</text>
<path d="M215.8 85.4 L218.5 115.3 A30 30 0 0 1 186.4 79.7 Z" class="fillC sC"/>
<text x="182.4" y="119.5" class="num small" text-anchor="middle">106°</text>
<path d="M68.4 57.1 L97.9 62.7 A30 30 0 0 1 63.2 86.6 Z" class="fillD sD"/>
<text x="94" y="98.1" class="num small" text-anchor="middle">89°</text>
<path d="M390 115 L452 115 A62 62 0 0 0 400.8 53.9 Z" class="fillA sA s1"/>
<text x="419.1" y="95.6" class="lbl s1" text-anchor="middle">A</text>
<path d="M390 115 L400.8 53.9 A62 62 0 0 0 330.1 99 Z" class="fillB sB s2"/>
<text x="369.6" y="88" class="lbl s2" text-anchor="middle">B</text>
<path d="M390 115 L330.1 99 A62 62 0 0 0 391.1 177 Z" class="fillC sC s3"/>
<text x="360.1" y="143.4" class="lbl s3" text-anchor="middle">C</text>
<path d="M390 115 L391.1 177 A62 62 0 0 0 452 115 Z" class="fillD sD s4"/>
<text x="417.1" y="146.6" class="lbl s4" text-anchor="middle">D</text>
<line x1="258" y1="115" x2="312" y2="115" class="s1 arrow"/>
<text x="390" y="210" class="bn b s5" text-anchor="middle">মোট 360°</text>
</svg>
:::

::: formula চতুর্ভুজের কোণের যোগফল
যেকোনো চতুর্ভুজের চার কোণের যোগফল চার সমকোণ:
$$\angle A+\angle B+\angle C+\angle D=360^\circ$$
:::

**কেন হয়?** ত্রিভুজের তিন কোণ মেপে যোগ করলে $180^\circ$ হয় — আগেই দেখেছ। এখন একটি কর্ণ টানো।

::: fig চিত্র: কর্ণ $AC$ চতুর্ভুজকে দুটি ত্রিভুজে ভাগ করে
<svg viewBox="0 0 335 215" width="300" class="anim">
<polygon points="45,185 290,185 245,50" class="fillA s2"/>
<polygon points="45,185 245,50 80,40" class="fillB s2"/>
<polygon points="45,185 290,185 245,50 80,40" class=""/>
<text x="32" y="197.6" class="lbl " text-anchor="middle">A</text>
<text x="303.1" y="197.3" class="lbl " text-anchor="middle">B</text>
<text x="256.6" y="45.5" class="lbl " text-anchor="middle">C</text>
<text x="68.8" y="35.1" class="lbl " text-anchor="middle">D</text>
<line x1="45" y1="185" x2="245" y2="50" class="s1 dash aux"/>
<text x="200" y="145" class="num s3" text-anchor="middle">180°</text>
<text x="118" y="87" class="num s3" text-anchor="middle">180°</text>
</svg>
:::

কর্ণ $AC$ চতুর্ভুজটিকে $\triangle ABC$ ও $\triangle ACD$-এ ভাগ করেছে। দুই ত্রিভুজের কোণগুলো মিলেই চতুর্ভুজের চার কোণ। তাই যোগফল $180^\circ+180^\circ=360^\circ$।

::: example উদাহরণ: চতুর্থ কোণ বের করা
একটি চতুর্ভুজের তিনটি কোণ $70^\circ$, $95^\circ$ ও $110^\circ$। চতুর্থ কোণটি কত?

::: sol
$$\begin{aligned}
\text{তিন কোণের যোগফল} &= 70^\circ+95^\circ+110^\circ = 275^\circ \\
\text{চতুর্থ কোণ} &= 360^\circ-275^\circ = 85^\circ
\end{aligned}$$
**উত্তর:** $85^\circ$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১১৮)
১। চাঁদার সাহায্যে একটি চতুর্ভুজ আঁকো। (ক) বাহু চারটির দৈর্ঘ্য মেপে খাতায় লেখো। (খ) কোণ চারটি মেপে খাতায় লেখো এবং তাদের যোগফল বের করো।

::: sol
তুমি যেকোনো মাপে আঁকতে পারো। নিচে একটি নমুনা।

**আঁকার ধাপ:**

1. রুলার দিয়ে $AB=6$ সেমি আঁকো।
2. $A$ বিন্দুতে চাঁদা বসিয়ে $80^\circ$ কোণ আঁকো। সেই রশ্মি থেকে $AD=4.5$ সেমি কেটে নাও।
3. $B$ বিন্দুতে (একই পাশে) $85^\circ$ কোণ আঁকো। সেই রশ্মি থেকে $BC=3.5$ সেমি কেটে নাও।
4. $C$ ও $D$ যোগ করো। $\square ABCD$ আঁকা হলো।

::: fig চিত্র: চাঁদা ও রুলার দিয়ে আঁকা চতুর্ভুজ $ABCD$
<svg viewBox="-15 0 370 275" width="330" class="anim">
<line x1="45" y1="235" x2="297" y2="235" pathLength="1" class="draw s1"/>
<text x="171" y="257" class="num small s1" text-anchor="middle">6 সেমি</text>
<path d="M49.2 211.4 A24 24 0 0 1 69 235" class="arc s2"/>
<text x="75.6" y="213.3" class="num small s2" text-anchor="middle">80°</text>
<line x1="45" y1="235" x2="77.8" y2="48.9" pathLength="1" class="draw s3"/>
<text x="33.8" y="141.1" class="num small s3" text-anchor="middle">4.5 সেমি</text>
<path d="M273 235 A24 24 0 0 1 294.9 211.1" class="arc s4"/>
<text x="267.5" y="212" class="num small s4" text-anchor="middle">85°</text>
<line x1="297" y1="235" x2="284.2" y2="88.6" pathLength="1" class="draw s5"/>
<text x="320.5" y="163.2" class="num small s5" text-anchor="middle">3.5 সেমি</text>
<line x1="284.2" y1="88.6" x2="77.8" y2="48.9" pathLength="1" class="draw s6 hl"/>
<text x="184.4" y="55" class="num small s7" text-anchor="middle">5 সেমি</text>
<path d="M285.9 108.5 A20 20 0 0 1 264.5 84.8" class="arc s7"/>
<text x="257.5" y="116.7" class="num small s7" text-anchor="middle">106°</text>
<path d="M97.5 52.6 A20 20 0 0 1 74.3 68.6" class="arc s7"/>
<text x="98.2" y="82.5" class="num small s7" text-anchor="middle">89°</text>
<text x="32.3" y="248" class="lbl s1" text-anchor="middle">A</text>
<text x="309.4" y="248.5" class="lbl s1" text-anchor="middle">B</text>
<text x="297.1" y="86" class="lbl s5" text-anchor="middle">C</text>
<text x="67.5" y="43" class="lbl s3" text-anchor="middle">D</text>
</svg>
:::

**(ক) বাহুর মাপ:** $AB=6$ সেমি, $BC=3.5$ সেমি, $CD=5$ সেমি (মেপে পাওয়া), $DA=4.5$ সেমি।

**(খ) কোণের মাপ:**

| $\angle A$ | $\angle B$ | $\angle C$ | $\angle D$ | যোগফল |
|---|---|---|---|---|
| $80^\circ$ | $85^\circ$ | $106^\circ$ | $89^\circ$ | $360^\circ$ |

$$80^\circ+85^\circ+106^\circ+89^\circ=360^\circ$$

**উত্তর:** কোণ চারটির যোগফল $360^\circ$। অন্য মাপের চতুর্ভুজ আঁকলেও যোগফল একই থাকবে।
:::
:::

::: tip
মেপে যোগফল $359^\circ$ বা $361^\circ$ এলে ঘাবড়িয়ো না — চাঁদায় $1^\circ$ এদিক-ওদিক হতেই পারে। কিন্তু $350^\circ$ বা $370^\circ$ এলে আবার মাপো; সম্ভবত চাঁদার ভুল দিকের স্কেল পড়েছ।
:::

### চতুর্ভুজের প্রকারভেদ

সব চতুর্ভুজ একরকম নয়। বাহু সমান্তরাল কি না, বাহু সমান কি না, কোণ সমকোণ কি না — এই তিনটি প্রশ্নের উত্তর দেখে চতুর্ভুজের নাম ঠিক হয়। আগে পুরো ছবিটি একবার দেখে নাও, তারপর একটি একটি করে বুঝব।

::: fig চিত্র: একটি করে শর্ত যোগ হয়, নতুন নাম পাওয়া যায়
<svg viewBox="0 0 480 330" width="460" class="anim">
<rect x="165" y="10" width="150" height="42" rx="7" class="fillW s1"/>
<polygon points="177,41 211,43 203,22 183,18" class="fillW s1"/>
<text x="262" y="36" class="bn b s1" text-anchor="middle">চতুর্ভুজ</text>
<line x1="240" y1="52" x2="240" y2="98" class="s2 arrow"/>
<text x="335" y="80" class="bn small s2" text-anchor="middle">বিপরীত বাহু সমান্তরাল</text>
<rect x="165" y="100" width="150" height="42" rx="7" class="fillA sA s2"/>
<polygon points="185,131 215,131 207,111 177,111" class="fillW s2"/>
<text x="262" y="126" class="bn b s2" text-anchor="middle">সামান্তরিক</text>
<line x1="205" y1="142" x2="125" y2="188" class="s3 arrow"/>
<line x1="275" y1="142" x2="355" y2="188" class="s4 arrow"/>
<text x="95" y="165" class="bn small s3" text-anchor="middle">সব বাহু সমান</text>
<text x="398" y="165" class="bn small s4" text-anchor="middle">সব কোণ সমকোণ</text>
<rect x="40" y="190" width="140" height="42" rx="7" class="fillB sB s3"/>
<polygon points="52,211 71,224 90,211 71,198" class="fillW s3"/>
<text x="132" y="216" class="bn b s3" text-anchor="middle">রম্বস</text>
<rect x="300" y="190" width="140" height="42" rx="7" class="fillC sC s4"/>
<polygon points="312,221 348,221 348,201 312,201" class="fillW s4"/>
<text x="392" y="216" class="bn b s4" text-anchor="middle">আয়ত</text>
<line x1="125" y1="232" x2="205" y2="278" class="s5 arrow"/>
<line x1="355" y1="232" x2="275" y2="278" class="s5 arrow"/>
<text x="92" y="267" class="bn small s5" text-anchor="middle">সব কোণ সমকোণ</text>
<text x="392" y="267" class="bn small s5" text-anchor="middle">সব বাহু সমান</text>
<rect x="170" y="280" width="140" height="42" rx="7" class="fillD sD s5"/>
<polygon points="186,313 210,313 210,289 186,289" class="fillW s5"/>
<text x="262" y="306" class="bn b s5" text-anchor="middle">বর্গ</text>
</svg>
:::

### সামান্তরিক

::: concept হেলে পড়া আয়ত
একটি দেশলাই বাক্সের খোলটি ধরো, যার দুই মুখ খোলা। এক পাশে আলতো চাপ দিলে মুখের আয়তটি হেলে যায়। কোণগুলো বদলায়, কিন্তু মুখোমুখি বাহু দুটি তখনও সমান্তরাল থাকে। এই হেলানো চিত্রটি একটি সামান্তরিক।
:::

::: formula সামান্তরিকের সংজ্ঞা
যে চতুর্ভুজের বিপরীত বাহুগুলো পরস্পর সমান্তরাল, তাকে **সামান্তরিক** বলে। অর্থাৎ $AB\parallel DC$ **এবং** $AD\parallel BC$ — দুই জোড়াই সমান্তরাল হতে হবে।
:::

::: fig চিত্র: সামান্তরিক $ABCD$ — একই দাগ মানে সমান
<svg viewBox="0 0 335 225" width="310" class="anim">
<line x1="85" y1="190" x2="305" y2="190" pathLength="1" class="draw s1"/>
<line x1="25" y1="60" x2="245" y2="60" pathLength="1" class="draw s1"/>
<line x1="85" y1="190" x2="25" y2="60" pathLength="1" class="draw s2"/>
<line x1="305" y1="190" x2="245" y2="60" pathLength="1" class="draw s2"/>
<text x="73.4" y="204.5" class="lbl s2" text-anchor="middle">A</text>
<text x="318.6" y="201.3" class="lbl s2" text-anchor="middle">B</text>
<text x="256.6" y="55.5" class="lbl s2" text-anchor="middle">C</text>
<text x="11.4" y="58.7" class="lbl s2" text-anchor="middle">D</text>
<path d="M195 195 L195 185" class="s3"/>
<path d="M135 65 L135 55" class="s3"/>
<path d="M60.6 125.2 L51.5 129.4 M58.5 120.6 L49.4 124.8" class="s3"/>
<path d="M280.6 125.2 L271.5 129.4 M278.5 120.6 L269.4 124.8" class="s3"/>
<path d="M77.5 173.7 A18 18 0 0 1 103 190" class="arc s4"/>
<path d="M252.5 76.3 A18 18 0 0 1 227 60" class="arc s4"/>
<path d="M283 190 A22 22 0 0 1 295.8 170" class="arc s5"/>
<path d="M287 190 A18 18 0 0 1 297.5 173.7" class="arc s5"/>
<path d="M47 60 A22 22 0 0 1 34.2 80" class="arc s5"/>
<path d="M43 60 A18 18 0 0 1 32.5 76.3" class="arc s5"/>
</svg>
:::

রুলার ও চাঁদা দিয়ে মাপলে দুটি বৈশিষ্ট্য ধরা পড়ে; কর্ণ দুটি এঁকে মাপলে পাওয়া যায় তৃতীয়টি।

::: fig চিত্র: $AO=OC$ এবং $BO=OD$
<svg viewBox="0 0 335 225" width="310" class="anim">
<polygon points="85,190 305,190 245,60 25,60" class=""/>
<text x="73.4" y="204.5" class="lbl " text-anchor="middle">A</text>
<text x="318.6" y="201.3" class="lbl " text-anchor="middle">B</text>
<text x="256.6" y="55.5" class="lbl " text-anchor="middle">C</text>
<text x="11.4" y="58.7" class="lbl " text-anchor="middle">D</text>
<line x1="85" y1="190" x2="245" y2="60" pathLength="1" class="draw s1 aux"/>
<line x1="305" y1="190" x2="25" y2="60" pathLength="1" class="draw s2 hl"/>
<circle cx="165" cy="125" r="2.5" class="dot s3"/>
<text x="165" y="148" class="lbl s3" text-anchor="middle">O</text>
<path d="M128.2 161.4 L121.8 153.6" class="s4"/>
<path d="M208.2 96.4 L201.8 88.6" class="s4"/>
<path d="M239.4 154 L235.2 163.1 M234.8 151.9 L230.6 161" class="s5"/>
<path d="M99.4 89 L95.2 98.1 M94.8 86.9 L90.6 96" class="s5"/>
</svg>
:::

::: formula সামান্তরিকের বৈশিষ্ট্য
1. **বিপরীত বাহু সমান:** $AB=CD$ এবং $BC=AD$
2. **বিপরীত কোণ সমান:** $\angle DAB=\angle BCD$ এবং $\angle ABC=\angle CDA$
3. **কর্ণদ্বয় পরস্পরকে সমদ্বিখণ্ডিত করে:** কর্ণ দুটি $O$ বিন্দুতে ছেদ করলে $AO=OC$ এবং $BO=OD$
:::

::: warn
"সমদ্বিখণ্ডিত" মানে প্রতিটি কর্ণ **নিজে** সমান দুই ভাগ হয়। এর মানে এই নয় যে কর্ণ দুটি পরস্পর সমান। সাধারণ সামান্তরিকে একটি কর্ণ লম্বা, অন্যটি খাটো; তাই $AO=OC$, কিন্তু $AO$ আর $BO$ সমান নয়।
:::

::: steps দুটি সেটস্কোয়ারে সামান্তরিক আঁকা
1. **একই রকম দুটি নাও:** $30^\circ$-$60^\circ$ সেটস্কোয়ার হলে সুবিধা।
2. **ধার মেলাও:** সমকোণের পাশের লম্বা ধার দুটি পুরোপুরি লাগিয়ে বসাও, একটি উপরে, অন্যটি নিচে।
3. **উল্টো দিকে রাখো:** একটির সমকোণ বাঁ মাথায়, অন্যটির সমকোণ ডান মাথায় থাকবে।
4. **দাগ টানো:** বাইরের চারটি ধার বরাবর পেন্সিল চালাও।
:::

::: fig চিত্র: দুটি সেটস্কোয়ারে সামান্তরিক $ABCD$
<svg viewBox="0 0 310 315" width="270" class="anim">
<polygon points="45,154.7 45,30 261,154.7" class="fillA sA s1"/>
<polygon points="70.1,129.6 70.1,73.5 167.3,129.6" class="fillW s1"/>
<path d="M45 145.7 L50 145.7 M45 136.7 L50 136.7 M45 127.7 L50 127.7 M45 118.7 L50 118.7 M45 109.7 L53 109.7 M45 100.7 L50 100.7 M45 91.7 L50 91.7 M45 82.7 L50 82.7 M45 73.7 L50 73.7 M45 64.7 L53 64.7 M45 55.7 L50 55.7 M54 154.7 L54 149.7 M63 154.7 L63 149.7 M72 154.7 L72 149.7 M81 154.7 L81 149.7 M90 154.7 L90 146.7 M99 154.7 L99 149.7 M108 154.7 L108 149.7 M117 154.7 L117 149.7 M126 154.7 L126 149.7 M135 154.7 L135 146.7 M144 154.7 L144 149.7 M153 154.7 L153 149.7 M162 154.7 L162 149.7 M171 154.7 L171 149.7 M180 154.7 L180 146.7 M189 154.7 L189 149.7 M198 154.7 L198 149.7 M207 154.7 L207 149.7 M216 154.7 L216 149.7 M225 154.7 L225 146.7 M234 154.7 L234 149.7 M243 154.7 L243 149.7" class="thin s1"/>
<polygon points="261,154.7 261,279.4 45,154.7" class="fillB sB s2"/>
<polygon points="235.9,179.8 235.9,235.9 138.7,179.8" class="fillW s2"/>
<path d="M261 163.7 L256 163.7 M261 172.7 L256 172.7 M261 181.7 L256 181.7 M261 190.7 L256 190.7 M261 199.7 L253 199.7 M261 208.7 L256 208.7 M261 217.7 L256 217.7 M261 226.7 L256 226.7 M261 235.7 L256 235.7 M261 244.7 L253 244.7 M261 253.7 L256 253.7 M252 154.7 L252 159.7 M243 154.7 L243 159.7 M234 154.7 L234 159.7 M225 154.7 L225 159.7 M216 154.7 L216 162.7 M207 154.7 L207 159.7 M198 154.7 L198 159.7 M189 154.7 L189 159.7 M180 154.7 L180 159.7 M171 154.7 L171 162.7 M162 154.7 L162 159.7 M153 154.7 L153 159.7 M144 154.7 L144 159.7 M135 154.7 L135 159.7 M126 154.7 L126 162.7 M117 154.7 L117 159.7 M108 154.7 L108 159.7 M99 154.7 L99 159.7 M90 154.7 L90 159.7 M81 154.7 L81 162.7 M72 154.7 L72 159.7 M63 154.7 L63 159.7" class="thin s2"/>
<polygon points="45,30 261,154.7 261,279.4 45,154.7" class="thick hl s3"/>
<text x="35.2" y="23.7" class="lbl s4" text-anchor="middle">A</text>
<text x="276" y="159.7" class="lbl s4" text-anchor="middle">B</text>
<text x="270.8" y="295.8" class="lbl s4" text-anchor="middle">C</text>
<text x="30" y="159.7" class="lbl s4" text-anchor="middle">D</text>
</svg>
:::

ছবিতে $AD$ ও $BC$ দুটি সেটস্কোয়ারের একই খাটো ধার, তাই সমান। $AB$ ও $CD$ দুটির একই তির্যক ধার, তাই সেগুলোও সমান। কোণ দেখো: $\angle A=\angle C=60^\circ$, আর $\angle B=\angle D=90^\circ+30^\circ=120^\circ$। মোট $60^\circ+120^\circ+60^\circ+120^\circ=360^\circ$।

::: example উদাহরণ: সামান্তরিকের অজানা মাপ
$ABCD$ সামান্তরিকে $AB=7$ সেমি, $BC=5$ সেমি, $\angle A=68^\circ$। কর্ণ $AC=10$ সেমি এবং কর্ণ দুটি $O$ বিন্দুতে ছেদ করে। $CD$, $AD$, $AO$ এবং বাকি তিনটি কোণ বের করো।

::: sol
**বাহু:** বিপরীত বাহু সমান, তাই $CD=AB=7$ সেমি এবং $AD=BC=5$ সেমি।

**কর্ণের অংশ:** $O$ বিন্দুতে $AC$ সমান দুই ভাগ হয়, তাই $AO=10\div 2=5$ সেমি।

**কোণ:** বিপরীত কোণ সমান, তাই $\angle C=\angle A=68^\circ$।
$$\begin{aligned}
\angle B+\angle D &= 360^\circ-(68^\circ+68^\circ) \\
&= 224^\circ
\end{aligned}$$
$\angle B$ ও $\angle D$-ও বিপরীত কোণ, তাই সমান। প্রতিটি $=224^\circ\div 2=112^\circ$।

**উত্তর:** $CD=7$ সেমি, $AD=5$ সেমি, $AO=5$ সেমি; $\angle B=112^\circ$, $\angle C=68^\circ$, $\angle D=112^\circ$
:::
:::

### রম্বস

::: concept চার কাঠির ফ্রেম
সমান মাপের চারটি কাঠি মাথায় মাথায় জুড়ে ফ্রেম বানাও, তারপর একটু হেলিয়ে দাও। কোণ বদলালেও চার বাহু সমানই থাকে। তাসের রুইতন চিহ্নের মতো এই চিত্রই রম্বস।
:::

::: formula রম্বসের সংজ্ঞা ও বৈশিষ্ট্য
যে সামান্তরিকের সব বাহু সমান, তাকে **রম্বস** বলে। তাই প্রত্যেক রম্বস একটি সামান্তরিক।

1. **চার বাহু সমান:** $AB=BC=CD=DA$; বিপরীত বাহু সমান্তরাল
2. **বিপরীত কোণ সমান:** $\angle A=\angle C$ এবং $\angle B=\angle D$
3. **কর্ণদ্বয় সমকোণে সমদ্বিখণ্ডিত করে:** $AO=OC$, $BO=OD$ এবং
$$\angle AOB=\angle BOC=\angle COD=\angle DOA=90^\circ$$
:::

::: fig চিত্র: রম্বস $ABCD$ ও তার কর্ণদ্বয়
<svg viewBox="0 0 320 250" width="290" class="anim">
<line x1="30" y1="125" x2="160" y2="222.5" pathLength="1" class="draw s1"/>
<line x1="160" y1="222.5" x2="290" y2="125" pathLength="1" class="draw s1"/>
<line x1="290" y1="125" x2="160" y2="27.5" pathLength="1" class="draw s1"/>
<line x1="160" y1="27.5" x2="30" y2="125" pathLength="1" class="draw s1"/>
<text x="16" y="130" class="lbl s1" text-anchor="middle">A</text>
<text x="160" y="241.5" class="lbl s1" text-anchor="middle">B</text>
<text x="304" y="130" class="lbl s1" text-anchor="middle">C</text>
<text x="160" y="18.5" class="lbl s1" text-anchor="middle">D</text>
<path d="M92 177.8 L98 169.8" class="s2"/>
<path d="M228 177.8 L222 169.8" class="s2"/>
<path d="M228 72.2 L222 80.2" class="s2"/>
<path d="M92 72.2 L98 80.2" class="s2"/>
<line x1="30" y1="125" x2="290" y2="125" pathLength="1" class="draw s3 aux"/>
<line x1="160" y1="222.5" x2="160" y2="27.5" pathLength="1" class="draw s4 hl"/>
<path d="M171 125 L171 114 L160 114" class="thin s5"/>
<text x="148" y="145" class="lbl s5" text-anchor="middle">O</text>
<path d="M92.5 130 L92.5 120 M97.5 130 L97.5 120" class="s6"/>
<path d="M222.5 130 L222.5 120 M227.5 130 L227.5 120" class="s6"/>
<path d="M165 178.8 L155 178.8 M165 173.8 L155 173.8 M165 168.8 L155 168.8" class="s6"/>
<path d="M165 81.2 L155 81.2 M165 76.2 L155 76.2 M165 71.2 L155 71.2" class="s6"/>
</svg>
:::

**সমকোণ কেন হয়, ভাঁজ করে দেখো।** কাগজের রম্বসটি $AC$ বরাবর ভাঁজ করো। $B$ গিয়ে $D$-এর উপর পড়ে, তাই $\angle AOB$ ঠিক $\angle AOD$-এর উপর বসে — কোণ দুটি সমান। আবার $BD$ সরলরেখা, তাই কোণ দুটির যোগফল $180^\circ$। অতএব প্রতিটি $180^\circ\div 2=90^\circ$।

::: steps চারটি সেটস্কোয়ারে রম্বস আঁকা
1. **একই রকম চারটি নাও:** $30^\circ$-$60^\circ$ সেটস্কোয়ার, চারটির মাপই এক।
2. **সমকোণ এক বিন্দুতে:** চারটির সমকোণের মাথা এক বিন্দুতে মেলাও; $4\times 90^\circ=360^\circ$, তাই চারপাশ ভরে যায়।
3. **সমান ধার পাশাপাশি:** লম্বা ধারের সাথে লম্বা, খাটো ধারের সাথে খাটো ধার মেলাও। এজন্য পাশাপাশি দুটির একটিকে **উল্টে** নিতে হবে।
4. **দাগ টানো:** বাইরের চারটি তির্যক ধার বরাবর দাগ দাও।
:::

::: fig চিত্র: একই রকম চারটি সেটস্কোয়ারে রম্বস $ABCD$
<svg viewBox="0 0 370 232" width="330" class="anim">
<polygon points="185,115.1 185,25 29,115.1" class="fillA sA s1"/>
<polygon points="166.9,96.9 166.9,56.4 96.7,96.9" class="fillW s1"/>
<path d="M185 106.1 L180 106.1 M185 97.1 L180 97.1 M185 88.1 L180 88.1 M185 79.1 L180 79.1 M185 70.1 L177 70.1 M185 61.1 L180 61.1 M185 52.1 L180 52.1 M185 43.1 L180 43.1 M176 115.1 L176 110.1 M167 115.1 L167 110.1 M158 115.1 L158 110.1 M149 115.1 L149 110.1 M140 115.1 L140 107.1 M131 115.1 L131 110.1 M122 115.1 L122 110.1 M113 115.1 L113 110.1 M104 115.1 L104 110.1 M95 115.1 L95 107.1 M86 115.1 L86 110.1 M77 115.1 L77 110.1 M68 115.1 L68 110.1 M59 115.1 L59 110.1 M50 115.1 L50 107.1" class="thin s1"/>
<polygon points="185,115.1 185,25 341,115.1" class="fillB sB s2"/>
<polygon points="203.1,96.9 203.1,56.4 273.3,96.9" class="fillW s2"/>
<path d="M185 106.1 L190 106.1 M185 97.1 L190 97.1 M185 88.1 L190 88.1 M185 79.1 L190 79.1 M185 70.1 L193 70.1 M185 61.1 L190 61.1 M185 52.1 L190 52.1 M185 43.1 L190 43.1 M194 115.1 L194 110.1 M203 115.1 L203 110.1 M212 115.1 L212 110.1 M221 115.1 L221 110.1 M230 115.1 L230 107.1 M239 115.1 L239 110.1 M248 115.1 L248 110.1 M257 115.1 L257 110.1 M266 115.1 L266 110.1 M275 115.1 L275 107.1 M284 115.1 L284 110.1 M293 115.1 L293 110.1 M302 115.1 L302 110.1 M311 115.1 L311 110.1 M320 115.1 L320 107.1" class="thin s2"/>
<polygon points="185,115.1 185,205.1 341,115.1" class="fillC sC s3"/>
<polygon points="203.1,133.2 203.1,173.7 273.3,133.2" class="fillW s3"/>
<path d="M185 124.1 L190 124.1 M185 133.1 L190 133.1 M185 142.1 L190 142.1 M185 151.1 L190 151.1 M185 160.1 L193 160.1 M185 169.1 L190 169.1 M185 178.1 L190 178.1 M185 187.1 L190 187.1 M194 115.1 L194 120.1 M203 115.1 L203 120.1 M212 115.1 L212 120.1 M221 115.1 L221 120.1 M230 115.1 L230 123.1 M239 115.1 L239 120.1 M248 115.1 L248 120.1 M257 115.1 L257 120.1 M266 115.1 L266 120.1 M275 115.1 L275 123.1 M284 115.1 L284 120.1 M293 115.1 L293 120.1 M302 115.1 L302 120.1 M311 115.1 L311 120.1 M320 115.1 L320 123.1" class="thin s3"/>
<polygon points="185,115.1 185,205.1 29,115.1" class="fillD sD s4"/>
<polygon points="166.9,133.2 166.9,173.7 96.7,133.2" class="fillW s4"/>
<path d="M185 124.1 L180 124.1 M185 133.1 L180 133.1 M185 142.1 L180 142.1 M185 151.1 L180 151.1 M185 160.1 L177 160.1 M185 169.1 L180 169.1 M185 178.1 L180 178.1 M185 187.1 L180 187.1 M176 115.1 L176 120.1 M167 115.1 L167 120.1 M158 115.1 L158 120.1 M149 115.1 L149 120.1 M140 115.1 L140 123.1 M131 115.1 L131 120.1 M122 115.1 L122 120.1 M113 115.1 L113 120.1 M104 115.1 L104 120.1 M95 115.1 L95 123.1 M86 115.1 L86 120.1 M77 115.1 L77 120.1 M68 115.1 L68 120.1 M59 115.1 L59 120.1 M50 115.1 L50 123.1" class="thin s4"/>
<polygon points="29,115.1 185,205.1 341,115.1 185,25" class="thick hl s5"/>
<text x="15" y="120.1" class="lbl s6" text-anchor="middle">A</text>
<text x="185" y="224.1" class="lbl s6" text-anchor="middle">B</text>
<text x="355" y="120.1" class="lbl s6" text-anchor="middle">C</text>
<text x="185" y="16" class="lbl s6" text-anchor="middle">D</text>
</svg>
:::

বাইরের চারটি ধারই একই তির্যক ধার, তাই চার বাহু সমান। ভেতরের ধারগুলো কর্ণ দুটি বানিয়েছে, আর মাঝখানে চারটি সমকোণ।

::: warn
রম্বসের কর্ণ দুটি লম্বভাবে কাটে, কিন্তু সাধারণত সমান **নয়**। উপরের ছবিতে একটি কর্ণ লম্বা, অন্যটি খাটো। কর্ণ দুটি সমান হলে রম্বসটি বর্গ হয়ে যায়।
:::

::: example উদাহরণ: রম্বসের অজানা মাপ
$ABCD$ রম্বসে $AB=5$ সেমি, $AC=8$ সেমি, $BD=6$ সেমি; কর্ণ দুটি $O$ বিন্দুতে ছেদ করে। (ক) চার বাহুর যোগফল, (খ) $AO$ ও $BO$, (গ) $\angle AOB$ কত?

::: sol
**(ক)** চার বাহুই $5$ সেমি। যোগফল $=4\times 5=20$ সেমি।

**(খ)** কর্ণ সমদ্বিখণ্ডিত হয়। তাই $AO=8\div 2=4$ সেমি এবং $BO=6\div 2=3$ সেমি।

**(গ)** রম্বসের কর্ণদ্বয় সমকোণে ছেদ করে। তাই $\angle AOB=90^\circ$।

**উত্তর:** (ক) $20$ সেমি (খ) $AO=4$ সেমি, $BO=3$ সেমি (গ) $90^\circ$
:::
:::
