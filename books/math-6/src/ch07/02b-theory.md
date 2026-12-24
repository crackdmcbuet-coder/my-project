#### পদ্ধতি ২: রুলার-কম্পাস

ত্রিকোণী না থাকলেও কম্পাস দিয়ে লম্ব আঁকা যায়। বুদ্ধিটি সহজ: $P$-এর দুই পাশে **সমান দূরে** দুটি বিন্দু নাও, তারপর এমন একটি বিন্দু $Q$ খোঁজো যা ঐ দুটি থেকে সমান দূরে।

::: fig চিত্র: রুলার-কম্পাস দিয়ে $P$ বিন্দুতে লম্ব $PQ$
<svg viewBox="0 0 340 210" width="330" class="anim">
<line x1="30" y1="180" x2="310" y2="180" class="arrow2"/>
<circle cx="170" cy="180" r="2.8" class="dot"/>
<text x="170" y="198" class="lbl" text-anchor="middle">P</text>
<path d="M 250 180 A 80 80 0 0 0 90 180" pathLength="1" class="draw arc s1"/>
<circle cx="90" cy="180" r="2.8" class="dot s1"/>
<circle cx="250" cy="180" r="2.8" class="dot s1"/>
<text x="90" y="198" class="lbl s1" text-anchor="middle">A</text>
<text x="250" y="198" class="lbl s1" text-anchor="middle">B</text>
<path d="M 185.2 77.4 A 140 140 0 0 0 153.2 55.1" pathLength="1" class="draw arc s2"/>
<path d="M 154.8 77.4 A 140 140 0 0 1 186.8 55.1" pathLength="1" class="draw arc s3"/>
<circle cx="170" cy="65.1" r="2.8" class="dot s3"/>
<line x1="170" y1="180" x2="170" y2="45.1" pathLength="1" class="draw aux s4"/>
<path d="M181 180 v-11 h-11" class="thin hl s5"/>
<text x="193" y="70.1" class="lbl s3" text-anchor="middle">Q</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. একটি সরলরেখা আঁকি এবং তার ওপর $P$ বিন্দু নিই।
2. $P$-কে কেন্দ্র করে সুবিধামতো ব্যাসার্ধ নিয়ে একটি বৃত্তচাপ আঁকি। চাপটি রেখাকে $P$-এর দুই পাশে $A$ ও $B$ বিন্দুতে ছেদ করে।
3. কম্পাস $AB$-এর **অর্ধেকের বেশি** ফাঁক করি। $A$ ও $B$-কে কেন্দ্র করে এই একই ব্যাসার্ধে $AB$-এর একই পাশে দুটি বৃত্তচাপ আঁকি। চাপ দুটি $Q$ বিন্দুতে ছেদ করে।
4. $P$ ও $Q$ যোগ করি। তাহলে $PQ\perp AB$।

::: concept কেন $PQ$ লম্ব হয়
::: fig চিত্র: $PQ$ বরাবর ভাঁজ করলে $A$ গিয়ে $B$-এর ওপর পড়ে
<svg viewBox="0 0 340 220" width="290">
<polygon points="170,65.1 90,180 170,180" class="fillA"/>
<polygon points="170,65.1 250,180 170,180" class="fillB"/>
<line x1="30" y1="180" x2="310" y2="180" class="arrow2"/>
<line x1="170" y1="45.1" x2="170" y2="195" class="dash aux"/>
<text x="170" y="212" class="lbl" text-anchor="middle">P</text>
<text x="90" y="198" class="lbl" text-anchor="middle">A</text>
<text x="250" y="198" class="lbl" text-anchor="middle">B</text>
<text x="185" y="65.1" class="lbl" text-anchor="middle">Q</text>
<line x1="130" y1="175" x2="130" y2="185" class="thin hl"/>
<line x1="210" y1="175" x2="210" y2="185" class="thin hl"/>
<line x1="135.5" y1="123.4" x2="127.3" y2="117.6" class="thin hl"/>
<line x1="132.7" y1="127.5" x2="124.5" y2="121.7" class="thin hl"/>
<line x1="212.7" y1="117.6" x2="204.5" y2="123.4" class="thin hl"/>
<line x1="215.5" y1="121.7" x2="207.3" y2="127.5" class="thin hl"/>
</svg>
:::

- একই চাপের ব্যাসার্ধ বলে $PA=PB$।
- একই ব্যাসার্ধ নিয়েছি বলে $QA=QB$।

তাই $PQ$-এর বাম ও ডান দিক হুবহু একরকম। $PQ$ বরাবর কাগজ ভাঁজ করলে $A$ গিয়ে $B$-এর ওপর পড়ে, আর $\angle APQ$ মিলে যায় $\angle BPQ$-এর সঙ্গে। অর্থাৎ কোণ দুটি সমান।

আবার কোণ দুটি মিলে সরলকোণ, অর্থাৎ $180^\circ$। তাই প্রতিটি কোণ $180^\circ\div 2=90^\circ$।
:::

::: warn
ধাপ ৩-এ ব্যাসার্ধ $AB$-এর অর্ধেকের **বেশি** না হলে $Q$ বিন্দু পাবে না। যেমন $AB=6$ সেমি হলে ব্যাসার্ধ $3$ সেমির বেশি, ধরো $5$ সেমি, নাও।

::: fig চিত্র: $A$ ও $B$ থেকে আঁকা চাপের ব্যাসার্ধ কত হলে চাপ দুটি মিলবে
<svg viewBox="0 0 560 165" width="540">
<line x1="17" y1="110" x2="173" y2="110" class=""/>
<circle cx="35" cy="110" r="2.8" class="dot"/>
<circle cx="155" cy="110" r="2.8" class="dot"/>
<circle cx="95" cy="110" r="2.8" class="dot"/>
<text x="35" y="128" class="lbl" text-anchor="middle">A</text>
<text x="155" y="128" class="lbl" text-anchor="middle">B</text>
<text x="95" y="128" class="lbl" text-anchor="middle">P</text>
<path d="M 77 110 A 42 42 0 0 0 56 73.6" class="arc"/>
<path d="M 113 110 A 42 42 0 0 1 134 73.6" class="arc"/>
<text x="95" y="152" class="bn tB" text-anchor="middle">অর্ধেকের কম: মেলে না</text>
<line x1="202" y1="110" x2="358" y2="110" class=""/>
<circle cx="220" cy="110" r="2.8" class="dot"/>
<circle cx="340" cy="110" r="2.8" class="dot"/>
<circle cx="280" cy="110" r="2.8" class="dot"/>
<text x="220" y="128" class="lbl" text-anchor="middle">A</text>
<text x="340" y="128" class="lbl" text-anchor="middle">B</text>
<text x="280" y="128" class="lbl" text-anchor="middle">P</text>
<path d="M 280 110 A 60 60 0 0 0 250 58" class="arc"/>
<path d="M 280 110 A 60 60 0 0 1 310 58" class="arc"/>
<text x="280" y="152" class="bn tB" text-anchor="middle">ঠিক অর্ধেক: P-তেই ছোঁয়</text>
<line x1="387" y1="110" x2="543" y2="110" class=""/>
<circle cx="405" cy="110" r="2.8" class="dot"/>
<circle cx="525" cy="110" r="2.8" class="dot"/>
<circle cx="465" cy="110" r="2.8" class="dot"/>
<text x="405" y="128" class="lbl" text-anchor="middle">A</text>
<text x="525" y="128" class="lbl" text-anchor="middle">B</text>
<text x="465" y="128" class="lbl" text-anchor="middle">P</text>
<path d="M 482 73.9 A 85 85 0 0 0 447.4 36.3" class="arc"/>
<path d="M 448 73.9 A 85 85 0 0 1 482.6 36.3" class="arc"/>
<circle cx="465" cy="49.8" r="2.8" class="dot"/>
<text x="465" y="35.8" class="lbl" text-anchor="middle">Q</text>
<text x="465" y="152" class="bn tC" text-anchor="middle">অর্ধেকের বেশি: মেলে</text>
</svg>
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩০)
১। $6.8$ সেমি দৈর্ঘ্যের রেখাংশের মধ্যবিন্দুতে রুলার-কম্পাসের সাহায্যে একটি লম্ব আঁকো।

::: sol
মধ্যবিন্দু প্রান্ত থেকে $6.8\div 2=3.4$ সেমি দূরে।

::: fig চিত্র: $AB=6.8$ সেমি, $M$ মধ্যবিন্দু, $QM\perp AB$
<svg viewBox="0 0 340 236" width="330" class="anim">
<line x1="34" y1="180" x2="306" y2="180" class=""/>
<circle cx="34" cy="180" r="2.8" class="dot"/>
<circle cx="306" cy="180" r="2.8" class="dot"/>
<circle cx="170" cy="180" r="2.8" class="dot"/>
<text x="34" y="170" class="lbl" text-anchor="middle">A</text>
<text x="306" y="170" class="lbl" text-anchor="middle">B</text>
<text x="170" y="198" class="lbl" text-anchor="middle">M</text>
<line x1="36" y1="211" x2="167" y2="211" class="thin arrow2"/>
<line x1="173" y1="211" x2="304" y2="211" class="thin arrow2"/>
<text x="102" y="229" class="num" text-anchor="middle">3.4 সেমি</text>
<text x="238" y="229" class="num" text-anchor="middle">3.4 সেমি</text>
<path d="M 250 180 A 80 80 0 0 0 90 180" pathLength="1" class="draw arc s1"/>
<circle cx="90" cy="180" r="2.8" class="dot s1"/>
<circle cx="250" cy="180" r="2.8" class="dot s1"/>
<text x="90" y="198" class="lbl s1" text-anchor="middle">C</text>
<text x="250" y="198" class="lbl s1" text-anchor="middle">D</text>
<path d="M 185.2 77.4 A 140 140 0 0 0 153.2 55.1" pathLength="1" class="draw arc s2"/>
<path d="M 154.8 77.4 A 140 140 0 0 1 186.8 55.1" pathLength="1" class="draw arc s3"/>
<circle cx="170" cy="65.1" r="2.8" class="dot s3"/>
<line x1="170" y1="180" x2="170" y2="45.1" pathLength="1" class="draw aux s4"/>
<path d="M181 180 v-11 h-11" class="thin hl s5"/>
<text x="193" y="70.1" class="lbl s3" text-anchor="middle">Q</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. রুলার দিয়ে $AB=6.8$ সেমি রেখাংশ আঁকি।
2. $A$ থেকে $3.4$ সেমি দূরে $AB$-এর ওপর $M$ বিন্দু চিহ্নিত করি। $M$-ই মধ্যবিন্দু। (সম্পাদ্য ৩-এর নিয়মে কম্পাস দিয়েও $M$ পাওয়া যায়।)
3. $M$-কে কেন্দ্র করে $2$ সেমি ব্যাসার্ধের চাপ আঁকি। চাপটি $AB$-কে $C$ ও $D$ বিন্দুতে ছেদ করে। এখানে $CD=4$ সেমি।
4. $CD$-এর অর্ধেক $2$ সেমি। তাই তার চেয়ে বড় ব্যাসার্ধ, ধরো $3.5$ সেমি, নিয়ে $C$ ও $D$-কে কেন্দ্র করে $AB$-এর একই পাশে দুটি চাপ আঁকি। চাপ দুটি $Q$ বিন্দুতে ছেদ করে।
5. $Q$ ও $M$ যোগ করি।

**উত্তর:** $QM$ হলো $AB$ রেখাংশের মধ্যবিন্দু $M$-এ আঁকা লম্ব। চাঁদায় মাপলে $\angle QMB=90^\circ$ পাবে।
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩০)
২। $AB$ সরলরেখার $C$ বিন্দুতে $CD$ লম্ব আঁকো। $AB$-এর ওপর আরেকটি বিন্দু $E$ নিয়ে সেখানেও $AB$-এর ওপর লম্ব আঁকো। লম্ব দুটি দেখতে কেমন?

::: sol
::: fig চিত্র: $C$ ও $E$ বিন্দুতে $AB$-এর দুটি লম্ব — $CD\parallel EF$
<svg viewBox="0 0 360 210" width="340" class="anim">
<line x1="20" y1="180" x2="340" y2="180" class="arrow2"/>
<circle cx="110" cy="180" r="2.8" class="dot"/>
<circle cx="250" cy="180" r="2.8" class="dot"/>
<text x="32" y="198" class="lbl" text-anchor="middle">A</text>
<text x="328" y="198" class="lbl" text-anchor="middle">B</text>
<text x="110" y="198" class="lbl" text-anchor="middle">C</text>
<text x="250" y="198" class="lbl" text-anchor="middle">E</text>
<path d="M 150 180 A 40 40 0 0 0 70 180" pathLength="1" class="draw arc s1"/>
<path d="M 121.1 132.1 A 70 70 0 0 0 97.2 115.5" pathLength="1" class="draw arc s2"/>
<path d="M 98.9 132.1 A 70 70 0 0 1 122.8 115.5" pathLength="1" class="draw arc s3"/>
<circle cx="110" cy="122.6" r="2.8" class="dot s3"/>
<line x1="110" y1="180" x2="110" y2="82.6" pathLength="1" class="draw aux s4"/>
<path d="M121 180 v-11 h-11" class="thin hl s5"/>
<text x="124" y="88" class="lbl s4" text-anchor="middle">D</text>
<path d="M 290 180 A 40 40 0 0 0 210 180" pathLength="1" class="draw arc s6"/>
<path d="M 261.1 132.1 A 70 70 0 0 0 237.2 115.5" pathLength="1" class="draw arc s7"/>
<path d="M 238.9 132.1 A 70 70 0 0 1 262.8 115.5" pathLength="1" class="draw arc s8"/>
<circle cx="250" cy="122.6" r="2.8" class="dot s8"/>
<line x1="250" y1="180" x2="250" y2="82.6" pathLength="1" class="draw aux s9"/>
<path d="M261 180 v-11 h-11" class="thin hl s10"/>
<text x="264" y="88" class="lbl s9" text-anchor="middle">F</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. $AB$ সরলরেখা আঁকি ও তার ওপর $C$ বিন্দু নিই।
2. পদ্ধতি ২ অনুসারে $C$-এর দুই পাশে সমান দূরে চাপ কেটে, সেই দুই বিন্দু থেকে সমান ব্যাসার্ধের দুটি চাপ আঁকি। চাপ দুটির ছেদবিন্দু ও $C$ দিয়ে $CD$ আঁকি। তাহলে $CD\perp AB$।
3. $AB$-এর ওপর অন্য একটি বিন্দু $E$ নিই।
4. একইভাবে $E$ বিন্দুতে $EF\perp AB$ আঁকি।

**কেমন দেখায়:** দুটি লম্বই $AB$-এর সঙ্গে $90^\circ$ কোণ করে, তাই তারা একই দিকে সোজা চলে। রুলার দিয়ে কয়েক জায়গায় মাপলে দেখবে মাঝের দূরত্ব সব জায়গায় সমান, ঠিক রেললাইনের দুই পাতের মতো।

**উত্তর:** লম্ব দুটি **সমান্তরাল**: $CD\parallel EF$। যত বাড়ানোই হোক, তারা কখনও মিলবে না।
:::
:::

::: tip
একই রেখার ওপর যত লম্বই আঁকো, সবগুলো পরস্পর সমান্তরাল হয়।
:::

#### পদ্ধতি ৩: রুলার-কম্পাসের দ্বিতীয় পদ্ধতি

এই পদ্ধতিতে কম্পাস **একবারই** ফাঁক করতে হয়। প্রথম চাপ থেকে শেষ চাপ পর্যন্ত ব্যাসার্ধ একটুও বদলাবে না। $P$-এর এক পাশে রেখাটি খুব ছোট হলেও পদ্ধতিটি কাজে লাগে, কারণ রেখার ওপর শুধু একটি বিন্দু $C$ লাগে।

::: fig চিত্র: একই ব্যাসার্ধে সব চাপ এঁকে $P$ বিন্দুতে লম্ব
<svg viewBox="0 0 330 222" width="320" class="anim">
<line x1="30" y1="195" x2="300" y2="195" class="arrow2"/>
<circle cx="150" cy="195" r="2.8" class="dot"/>
<text x="150" y="213" class="lbl" text-anchor="middle">P</text>
<text x="42" y="213" class="lbl" text-anchor="middle">A</text>
<text x="288" y="213" class="lbl" text-anchor="middle">B</text>
<path d="M 230 195 A 80 80 0 0 0 87 145.7" pathLength="1" class="draw arc s1"/>
<circle cx="230" cy="195" r="2.8" class="dot s1"/>
<text x="235" y="213" class="lbl s1" text-anchor="middle">C</text>
<path d="M 205.3 118.9 A 80 80 0 0 0 176.5 135.5" pathLength="1" class="draw arc s2"/>
<circle cx="190" cy="125.7" r="2.8" class="dot s2"/>
<text x="187" y="145.7" class="lbl s2" text-anchor="middle">D</text>
<path d="M 111.7 109.1 A 80 80 0 0 0 111.7 142.4" pathLength="1" class="draw arc s3"/>
<circle cx="110" cy="125.7" r="2.8" class="dot s3"/>
<text x="93" y="129.7" class="lbl s3" text-anchor="middle">E</text>
<path d="M 162.5 65.3 A 80 80 0 0 0 136 50.1" pathLength="1" class="draw arc s4"/>
<path d="M 137.5 65.3 A 80 80 0 0 1 164 50.1" pathLength="1" class="draw arc s5"/>
<circle cx="150" cy="56.4" r="2.8" class="dot s5"/>
<text x="174" y="60.4" class="lbl s5" text-anchor="middle">Q</text>
<line x1="150" y1="195" x2="150" y2="36.4" pathLength="1" class="draw aux s6"/>
<path d="M139 195 v-11 h11" class="thin hl s7"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. $AB$ একটি সরলরেখা এবং $P$ তার ওপর একটি বিন্দু।
2. $P$-কে কেন্দ্র করে সুবিধামতো ব্যাসার্ধ নিয়ে একটি বড় বৃত্তচাপ আঁকি। চাপটি $AB$-কে $C$ বিন্দুতে ছেদ করে।
3. $C$-কে কেন্দ্র করে একই ব্যাসার্ধে চাপ এঁকে প্রথম চাপকে $D$ বিন্দুতে ছেদ করি। এবার $D$-কে কেন্দ্র করে একই ব্যাসার্ধে চাপ এঁকে প্রথম চাপকে $E$ বিন্দুতে ছেদ করি।
4. $E$ ও $D$-কে কেন্দ্র করে একই ব্যাসার্ধে একই দিকে দুটি চাপ আঁকি। চাপ দুটি $Q$ বিন্দুতে ছেদ করে।
5. $Q$ ও $P$ যোগ করি। তাহলে $QP\perp AB$।

::: concept কেন কোণটি $90^\circ$ হয়
::: fig চিত্র: তিনটি সমান বাহুর ত্রিভুজ; $60^\circ+30^\circ=90^\circ$
<svg viewBox="0 0 330 222" width="290">
<polygon points="150,195 230,195 190,125.7" class="fillA"/>
<polygon points="150,195 190,125.7 110,125.7" class="fillB"/>
<polygon points="150,56.4 190,125.7 110,125.7" class="fillC"/>
<line x1="30" y1="195" x2="300" y2="195" class="arrow2"/>
<line x1="150" y1="195" x2="150" y2="56.4" class="thick aux"/>
<text x="150" y="213" class="lbl" text-anchor="middle">P</text>
<text x="230" y="213" class="lbl" text-anchor="middle">C</text>
<text x="204" y="125.7" class="lbl" text-anchor="middle">D</text>
<text x="96" y="125.7" class="lbl" text-anchor="middle">E</text>
<text x="165" y="58.4" class="lbl" text-anchor="middle">Q</text>
<path d="M 174 195 A 24 24 0 0 0 162 174.2" class="arc"/>
<path d="M 169 162.1 A 38 38 0 0 0 150 157" class="arc"/>
<text x="187" y="180" class="num" text-anchor="middle">60°</text>
<text x="165" y="148" class="num" text-anchor="middle">30°</text>
</svg>
:::

- সব চাপের ব্যাসার্ধ সমান, তাই $PC=CD=DP$। তিন বাহু সমান হওয়ায় $\triangle PCD$-এর প্রতিটি কোণ $60^\circ$। অতএব $\angle CPD=60^\circ$।
- একই কারণে $\angle DPE=60^\circ$।
- $PD=PE$ এবং $QD=QE$। তাই $PQ$ বরাবর ভাঁজ করলে $D$ গিয়ে $E$-এর ওপর পড়ে। অর্থাৎ $PQ$ রেখা $\angle DPE$-কে সমান দুই ভাগ করে, আর $\angle DPQ=60^\circ\div 2=30^\circ$।

$$\angle CPQ=\angle CPD+\angle DPQ=60^\circ+30^\circ=90^\circ$$
:::

::: warn
মাঝপথে কম্পাসের ফাঁক একটু সরে গেলে $D$, $E$ ও $Q$ ভুল জায়গায় পড়বে। আঁকার সময় কম্পাসের মাথা ধরে ঘোরাও, পা ধরে নয়।
:::

::: compare সম্পাদ্য ৪-এর তিন পদ্ধতি
| বিষয় | পদ্ধতি ১ | পদ্ধতি ২ | পদ্ধতি ৩ |
|---|---|---|---|
| যন্ত্র | ত্রিকোণী ও রুলার | রুলার ও কম্পাস | রুলার ও কম্পাস |
| কম্পাসের ফাঁক | লাগে না | একবার বাড়াতে হয় | একবারও বদলায় না |
| সাহায্যকারী বিন্দু | লাগে না | $A,\ B,\ Q$ | $C,\ D,\ E,\ Q$ |
| মনে রাখার কথা | সমকোণের কোনা $P$-তে | ব্যাসার্ধ $AB$-এর অর্ধেকের বেশি | সব চাপে একই ব্যাসার্ধ |
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩১)
১। $4$ সেমি দৈর্ঘ্যের রেখাংশের মধ্যবিন্দুতে লম্ব আঁকো।

::: sol
মধ্যবিন্দু দুই প্রান্ত থেকে $4\div 2=2$ সেমি দূরে। এবার এমন উপায়ে আঁকি যাতে মধ্যবিন্দু ও লম্ব **একসঙ্গে** পাওয়া যায়।

::: fig চিত্র: $AB=4$ সেমি; $CD$ রেখা মধ্যবিন্দু $M$-এ $AB$-এর ওপর লম্ব
<svg viewBox="0 0 340 260" width="310" class="anim">
<line x1="80" y1="130" x2="260" y2="130" class=""/>
<circle cx="80" cy="130" r="2.8" class="dot"/>
<circle cx="260" cy="130" r="2.8" class="dot"/>
<text x="66" y="135" class="lbl" text-anchor="middle">A</text>
<text x="274" y="135" class="lbl" text-anchor="middle">B</text>
<text x="125" y="150" class="num" text-anchor="middle">2 সেমি</text>
<text x="215" y="150" class="num" text-anchor="middle">2 সেমি</text>
<path d="M 183.1 42.9 A 135 135 0 0 0 155.1 17.8" pathLength="1" class="draw arc s1"/>
<path d="M 183.1 217.1 A 135 135 0 0 1 155.1 242.2" pathLength="1" class="draw arc s1"/>
<path d="M 156.9 42.9 A 135 135 0 0 1 184.9 17.8" pathLength="1" class="draw arc s2"/>
<path d="M 156.9 217.1 A 135 135 0 0 0 184.9 242.2" pathLength="1" class="draw arc s2"/>
<circle cx="170" cy="29.4" r="2.8" class="dot s2"/>
<circle cx="170" cy="230.6" r="2.8" class="dot s2"/>
<text x="188" y="33.4" class="lbl s2" text-anchor="middle">C</text>
<text x="188" y="234.6" class="lbl s2" text-anchor="middle">D</text>
<line x1="170" y1="11.4" x2="170" y2="248.6" pathLength="1" class="draw aux s3"/>
<circle cx="170" cy="130" r="2.8" class="dot s4"/>
<text x="158" y="124" class="lbl s4" text-anchor="middle">M</text>
<path d="M181 130 v-11 h-11" class="thin hl s4"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. রুলার দিয়ে $AB=4$ সেমি রেখাংশ আঁকি।
2. $AB$-এর অর্ধেক $2$ সেমি। তার চেয়ে বড় ব্যাসার্ধ, ধরো $3$ সেমি, নিই। $A$-কে কেন্দ্র করে $AB$-এর উপরে ও নিচে দুটি চাপ আঁকি।
3. একই ব্যাসার্ধে $B$-কে কেন্দ্র করে উপরে ও নিচে আরও দুটি চাপ আঁকি। চাপগুলো $C$ ও $D$ বিন্দুতে ছেদ করে।
4. $C$ ও $D$ যোগ করি। $CD$ রেখা $AB$-কে $M$ বিন্দুতে ছেদ করে।

**কেন ঠিক:** $CA=CB$ এবং $DA=DB$, তাই $CD$ বরাবর ভাঁজ করলে $A$ ঠিক $B$-এর ওপর পড়ে। ফলে $AM=MB=2$ সেমি, আর $\angle AMC=\angle BMC=180^\circ\div 2=90^\circ$।

**উত্তর:** $M$ হলো $AB$-এর মধ্যবিন্দু এবং $CM\perp AB$।
:::
:::

::: tip মধ্যবিন্দুতে লম্ব চাইলে
রেখাংশ সমদ্বিখণ্ডিত করার অঙ্কনেই (সম্পাদ্য ৩) লম্ব তৈরি হয়ে যায়। আলাদা করে মধ্যবিন্দু মাপতে হয় না।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩১)
২। $AB$ সরলরেখার $C$ বিন্দুতে $CD$ লম্ব আঁকো। $CD$ রেখার ওপর একটি বিন্দু $E$ নাও। $E$ বিন্দুতে $CD$ রেখার ওপর লম্ব আঁকো।

::: sol
এবার দ্বিতীয় লম্বটি $AB$-এর ওপর নয়, $CD$-এর ওপর। খাতা একটু ঘুরিয়ে $CD$-কে শোয়ানো রেখা ভাবলে আঁকা সহজ হয়।

::: fig চিত্র: $CD\perp AB$ এবং $EF\perp CD$; তাই $EF\parallel AB$
<svg viewBox="0 0 350 240" width="330" class="anim">
<line x1="20" y1="210" x2="330" y2="210" class="arrow2"/>
<line x1="110" y1="210" x2="110" y2="20" class="aux"/>
<circle cx="110" cy="210" r="2.8" class="dot"/>
<path d="M121 210 v-11 h-11" class="thin hl"/>
<text x="32" y="228" class="lbl" text-anchor="middle">A</text>
<text x="318" y="228" class="lbl" text-anchor="middle">B</text>
<text x="110" y="228" class="lbl" text-anchor="middle">C</text>
<text x="96" y="28" class="lbl" text-anchor="middle">D</text>
<circle cx="110" cy="110" r="2.8" class="dot"/>
<text x="94" y="115" class="lbl" text-anchor="middle">E</text>
<path d="M 110 150 A 40 40 0 0 0 110 70" pathLength="1" class="draw arc s1"/>
<circle cx="110" cy="70" r="2.8" class="dot s1"/>
<circle cx="110" cy="150" r="2.8" class="dot s1"/>
<text x="94" y="75" class="lbl s1" text-anchor="middle">G</text>
<text x="94" y="155" class="lbl s1" text-anchor="middle">H</text>
<path d="M 179.4 121.6 A 75 75 0 0 0 165.5 99.6" pathLength="1" class="draw arc s2"/>
<path d="M 165.5 120.4 A 75 75 0 0 0 179.4 98.4" pathLength="1" class="draw arc s3"/>
<circle cx="173.4" cy="110" r="2.8" class="dot s3"/>
<text x="177.4" y="96" class="lbl s3" text-anchor="middle">F</text>
<line x1="110" y1="110" x2="290" y2="110" pathLength="1" class="draw hl thick s4"/>
<path d="M121 110 v-11 h-11" class="thin hl s5"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. $AB$ সরলরেখার $C$ বিন্দুতে পদ্ধতি ২ অনুসারে $CD\perp AB$ আঁকি।
2. $CD$-এর ওপর $E$ বিন্দু নিই।
3. $E$-কে কেন্দ্র করে একটি চাপ আঁকি। চাপটি $CD$-কে $G$ ও $H$ বিন্দুতে ছেদ করে।
4. $GH$-এর অর্ধেকের বেশি ব্যাসার্ধ নিয়ে $G$ ও $H$-কে কেন্দ্র করে $CD$-এর একই পাশে দুটি চাপ আঁকি। চাপ দুটি $F$ বিন্দুতে ছেদ করে।
5. $E$ ও $F$ যোগ করি।

**উত্তর:** $EF\perp CD$। লক্ষ করো, $AB$ ও $EF$ দুটিই $CD$-এর ওপর লম্ব, তাই $EF\parallel AB$।
:::
:::
