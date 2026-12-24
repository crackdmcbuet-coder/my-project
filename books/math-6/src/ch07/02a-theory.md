## ৭.২ লম্ব

দেয়াল মেঝের উপর সোজা দাঁড়িয়ে থাকে, খুঁটি মাটির উপর খাড়া থাকে। এই "খাড়া" থাকাকে জ্যামিতিতে বলে **লম্ব**। এই অংশে শিখবে লম্ব কী, আর কীভাবে নিখুঁতভাবে লম্ব আঁকতে হয়।

### লম্ব কাকে বলে

::: concept বইয়ের কোনায় লম্ব লুকিয়ে আছে
তোমার গণিত বইটির একটি কোনা দেখো। পাশের ধার আর নিচের ধার যেখানে মিলেছে, সেখানে কোণটি ঠিক $90^\circ$, অর্থাৎ **সমকোণ**। তাই ধার দুটি একে অপরের উপর লম্ব। খাতা, দরজা ও জানালার কোনাতেও এমন লম্ব দেখা যায়।
:::

::: fig চিত্র: বইয়ের ধার, পরস্পর লম্ব দুটি রেখা এবং লম্ব নয় এমন দুটি রেখা
<svg viewBox="0 22 540 181" width="520">
<polygon points="20,40 120,40 120,150 20,150" class="fillA"/>
<line x1="30" y1="40" x2="30" y2="150" class="thin"/>
<path d="M109 150 v-11 h11" class="thin hl"/>
<path d="M109 40 v11 h11" class="thin hl"/>
<text x="75" y="100" class="bn" text-anchor="middle">বই</text>
<text x="75" y="185" class="bn" text-anchor="middle">বইয়ের ধার</text>
<line x1="175" y1="100" x2="315" y2="100" class="arrow2"/>
<line x1="245" y1="30" x2="245" y2="170" class="arrow2"/>
<path d="M256 100 v-11 h-11" class="thin hl"/>
<text x="172" y="120" class="lbl" text-anchor="middle">A</text>
<text x="318" y="120" class="lbl" text-anchor="middle">B</text>
<text x="258" y="36" class="lbl" text-anchor="middle">C</text>
<text x="258" y="172" class="lbl" text-anchor="middle">D</text>
<text x="233" y="117" class="lbl" text-anchor="middle">O</text>
<text x="245" y="198" class="bn tC" text-anchor="middle">পরস্পর লম্ব (90°)</text>
<line x1="375" y1="100" x2="515" y2="100" class="arrow2"/>
<line x1="410" y1="35" x2="480" y2="165" class="arrow2"/>
<path d="M 465 100 A 20 20 0 0 0 435.5 82.4" class="arc"/>
<text x="445" y="198" class="bn tB" text-anchor="middle">লম্ব নয়</text>
<text x="470" y="82" class="num" text-anchor="middle">118°</text>
</svg>
:::

::: formula লম্বের সংজ্ঞা
দুটি সরলরেখা (বা রশ্মি বা রেখাংশ) পরস্পরকে ছেদ করলে যদি তাদের মধ্যের কোণগুলো **সমকোণ** ($90^\circ$) হয়, তবে রেখা দুটি **পরস্পর লম্ব**।

লম্ব বোঝাতে $\perp$ চিহ্ন ব্যবহার করি। $AB$ ও $CD$ পরস্পর লম্ব হলে লিখি $AB\perp CD$; পড়ি "$AB$ লম্ব $CD$"।
:::

::: example নিজেদের উদাহরণ: একটি কোণ মাপলেই কি চলবে?
$AB$ ও $CD$ সরলরেখা $O$ বিন্দুতে ছেদ করেছে। মেপে দেখা গেল $\angle AOC=90^\circ$। বাকি তিনটি কোণ কত?

::: sol
$AOB$ একটি সরলরেখা, তাই $O$ বিন্দুতে $\angle AOC$ ও $\angle COB$ মিলে এক সরলকোণ, অর্থাৎ $180^\circ$।

$$\begin{aligned}
\angle COB &= 180^\circ-\angle AOC \\
&= 180^\circ-90^\circ = 90^\circ
\end{aligned}$$

বিপ্রতীপ কোণ সমান। তাই $\angle BOD=\angle AOC=90^\circ$ এবং $\angle AOD=\angle COB=90^\circ$।

**উত্তর:** বাকি তিনটি কোণই $90^\circ$। অর্থাৎ একটি কোণ সমকোণ হলেই রেখা দুটি পরস্পর লম্ব।
:::
:::

::: warn
লম্ব মানেই "উপর-নিচ" রেখা নয়। বই কাত করে ধরলেও তার ধার দুটি লম্বই থাকে। দেখতে হবে শুধু একটি জিনিস: রেখা দুটির মধ্যের কোণ $90^\circ$ কি না।
:::

### নিজে করি: কাগজ ভাঁজ করে লম্ব

::: task নিজে করি (পাঠ্যবই পৃষ্ঠা ১২৮)
এক টুকরো কাগজ পরপর দুবার মাঝ বরাবর ভাঁজ করে খোলো। ভাঁজের দাগ দুটি পরস্পর লম্ব কি না দেখো।

::: sol
::: fig চিত্র: দুবার ভাঁজ করলে ভাঁজের দাগ দুটি পরস্পর লম্ব হয়
<svg viewBox="0 24 550 126" width="520" class="anim">
<polygon points="20,30 130,30 130,120 20,120" class="fillA"/>
<text x="75" y="145" class="bn" text-anchor="middle">১. কাগজ</text>
<polygon points="190,30 245,30 245,120 190,120" class="fillB s1"/>
<line x1="190" y1="30" x2="190" y2="120" class="thick hl s1"/>
<text x="217" y="145" class="bn s1" text-anchor="middle">২. প্রথম ভাঁজ</text>
<polygon points="310,75 365,75 365,120 310,120" class="fillC s2"/>
<line x1="310" y1="75" x2="365" y2="75" class="thick aux s2"/>
<line x1="310" y1="75" x2="310" y2="120" class="thick hl s2"/>
<text x="337" y="145" class="bn s2" text-anchor="middle">৩. দ্বিতীয় ভাঁজ</text>
<polygon points="420,30 530,30 530,120 420,120" class="fillA s3"/>
<line x1="475" y1="30" x2="475" y2="120" class="dash hl s3"/>
<line x1="420" y1="75" x2="530" y2="75" class="dash aux s3"/>
<path d="M486 75 v-11 h-11" class="thin hl s4"/>
<text x="475" y="145" class="bn s3" text-anchor="middle">৪. খুলে দেখো</text>
</svg>
:::

1. কাগজটি মাঝ বরাবর ভাঁজ করো। ভাঁজের ধারটি একটি সোজা দাগ।
2. ভাঁজ করা কাগজটি আবার মাঝ বরাবর ভাঁজ করো, যেন **প্রথম ভাঁজের ধারটি নিজের উপরই পড়ে**।
3. কাগজ খুলে ফেলো। দুটি দাগ মাঝখানে কাটাকাটি করেছে।

**কেন লম্ব?** দাগ দুটি মাঝখানে চারটি কোণ তৈরি করে। ভাঁজ করা অবস্থায় চারটি কোণ একটির উপর আরেকটি ঠিক মিলে ছিল, তাই চারটি কোণ সমান। একটি বিন্দুর চারদিকে মোট $360^\circ$, তাই প্রতিটি কোণ $360^\circ\div 4=90^\circ$।

**উত্তর:** ভাঁজের দাগ দুটি পরস্পর লম্ব।
:::
:::

### কোন অবস্থায় কোন পদ্ধতি

লম্ব আঁকার আগে দেখে নাও বিন্দুটি কোথায়: রেখার **উপরে**, নাকি রেখার **বাইরে**।

::: tree লম্ব আঁকার সব পদ্ধতি
- **লম্ব আঁকা**
  - **সম্পাদ্য ৪** — বিন্দু রেখার উপরে
    - **পদ্ধতি ১** — ত্রিকোণী ও রুলার
    - **পদ্ধতি ২** — রুলার-কম্পাস
    - **পদ্ধতি ৩** — রুলার-কম্পাস, একই ব্যাসার্ধ
  - **সম্পাদ্য ৫** — বিন্দু রেখার বাইরে
    - **পদ্ধতি ১** — রুলার ও ত্রিকোণী সরিয়ে
    - **পদ্ধতি ২** — রুলার-কম্পাস
:::

### সম্পাদ্য ৪: রেখার উপরের বিন্দুতে লম্ব

::: formula সম্পাদ্য ৪
একটি সরলরেখার উপরের একটি নির্দিষ্ট বিন্দুতে ঐ রেখার উপর একটি লম্ব আঁকতে হবে।
:::

**বিশেষ নির্বচন:** $AB$ একটি সরলরেখা এবং $P$ তার উপর একটি বিন্দু। $P$ বিন্দুতে $AB$-এর উপর লম্ব $PQ$ আঁকতে হবে।

#### পদ্ধতি ১: ত্রিকোণী ও রুলার

ত্রিকোণীর (সেটস্কোয়ার) একটি কোণ সবসময় $90^\circ$। সেই কোনাটি $P$-তে বসাতে পারলেই কাজ প্রায় শেষ।

::: fig চিত্র: ত্রিকোণী ও রুলার দিয়ে $P$ বিন্দুতে লম্ব
<svg viewBox="0 17 490 267" width="480" class="anim">
<line x1="15" y1="85" x2="225" y2="85" class="arrow2"/>
<circle cx="165" cy="85" r="2.8" class="dot"/>
<text x="30" y="77" class="lbl" text-anchor="middle">A</text>
<text x="212" y="77" class="lbl" text-anchor="middle">B</text>
<text x="176" y="77" class="lbl" text-anchor="middle">P</text>
<text x="120" y="135" class="bn" text-anchor="middle">১. রেখা ও P বিন্দু</text>
<line x1="265" y1="85" x2="475" y2="85" class="arrow2 s2"/>
<circle cx="415" cy="85" r="2.8" class="dot s2"/>
<text x="280" y="77" class="lbl s2" text-anchor="middle">A</text>
<text x="462" y="77" class="lbl s2" text-anchor="middle">B</text>
<text x="426" y="77" class="lbl s2" text-anchor="middle">P</text>
<polygon points="280,85 460,85 460,111 280,111" class="fillA s2"/>
<text x="370" y="103" class="bn small s2" text-anchor="middle">রুলার</text>
<polygon points="365,85 290,85 365,23" class="fillB s2"/>
<polygon points="356,76 317,76 356,43.8" class="fillW thin s2"/>
<circle cx="415" cy="85" r="2.8" class="dot s2"/>
<text x="370" y="135" class="bn s2" text-anchor="middle">২. রুলার ধরো, ত্রিকোণী বসাও</text>
<line x1="15" y1="230" x2="225" y2="230" class="arrow2 s3"/>
<circle cx="165" cy="230" r="2.8" class="dot s3"/>
<text x="30" y="222" class="lbl s3" text-anchor="middle">A</text>
<text x="212" y="222" class="lbl s3" text-anchor="middle">B</text>
<text x="176" y="222" class="lbl s3" text-anchor="middle">P</text>
<polygon points="30,230 210,230 210,256 30,256" class="fillA s3"/>
<text x="120" y="248" class="bn small s3" text-anchor="middle">রুলার</text>
<polygon points="165,230 90,230 165,168" class="fillB s3"/>
<polygon points="156,221 117,221 156,188.8" class="fillW thin s3"/>
<circle cx="165" cy="230" r="2.8" class="dot s3"/>
<text x="120" y="280" class="bn s3" text-anchor="middle">৩. সমকোণের কোনা P-তে আনো</text>
<line x1="265" y1="230" x2="475" y2="230" class="arrow2 s4"/>
<circle cx="415" cy="230" r="2.8" class="dot s4"/>
<text x="280" y="222" class="lbl s4" text-anchor="middle">A</text>
<text x="462" y="222" class="lbl s4" text-anchor="middle">B</text>
<text x="426" y="247" class="lbl s4" text-anchor="middle">P</text>
<line x1="415" y1="230" x2="415" y2="160" pathLength="1" class="draw hl thick s4"/>
<path d="M404 230 v-11 h11" class="thin hl s4"/>
<text x="427" y="165" class="lbl s4" text-anchor="middle">Q</text>
<text x="370" y="280" class="bn s4" text-anchor="middle">৪. ধার ধরে PQ টানো</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. $AB$ সরলরেখা আঁকি এবং তার উপর $P$ বিন্দু নিই।
2. রুলারের একটি ধার $AB$ রেখা বরাবর বসিয়ে শক্ত করে ধরে রাখি।
3. ত্রিকোণীর সমকোণের একটি ধার রুলারের গায়ে লাগাই। ত্রিকোণীটি রুলার বরাবর সরিয়ে সমকোণের কোনাটি $P$ বিন্দুতে মেলাই।
4. ত্রিকোণী চেপে ধরে তার খাড়া ধার বরাবর $PQ$ রেখাংশ আঁকি। তাহলে $PQ\perp AB$।

**কেন ঠিক:** ত্রিকোণীর এক ধার $AB$ বরাবর, অন্য ধার $PQ$ বরাবর। দুই ধারের মধ্যের কোণ $90^\circ$, তাই $\angle QPA=90^\circ$।

::: warn
ত্রিকোণীর তিনটি কোনার মাত্র **একটি** সমকোণ। $45^\circ$, $30^\circ$ বা $60^\circ$ কোনা $P$-তে বসালে লম্ব হবে না।
:::

::: task কাজ ১ (পাঠ্যবই পৃষ্ঠা ১২৯)
ত্রিকোণী ও রুলার দিয়ে রেখাংশের একটি নির্দিষ্ট বিন্দুতে লম্ব আঁকো। চাঁদা দিয়ে যাচাই করো যে লম্বটি $90$ দাগ বরাবর গেছে।

::: sol
**আঁকা:**

1. রুলার দিয়ে $AB=8$ সেমি রেখাংশ আঁকি। $A$ থেকে $4$ সেমি দূরে $P$ বিন্দু নিই। (অন্য মাপ নিলেও হবে।)
2. রুলার $AB$ বরাবর ধরে ত্রিকোণীর সমকোণের কোনাটি $P$-তে বসাই।
3. ত্রিকোণীর খাড়া ধার বরাবর $PQ$ আঁকি।

**যাচাই:**

1. চাঁদার কেন্দ্র $P$ বিন্দুতে বসাই।
2. চাঁদার সোজা ধার $AB$ বরাবর মেলাই।
3. $PQ$ কোন দাগ দিয়ে গেছে পড়ি। প্রয়োজনে $PQ$ একটু লম্বা করে নিই।

::: fig চিত্র: চাঁদার $90$ দাগ বরাবর $PQ$ গেছে
<svg viewBox="0 11 340 163" width="320" class="anim">
<path d="M 65 150 A 105 105 0 0 1 275 150 Z" class="fillA"/>
<line x1="275" y1="150" x2="264" y2="150" class="thin"/>
<line x1="273.4" y1="131.8" x2="267.5" y2="132.8" class="thin"/>
<line x1="268.7" y1="114.1" x2="263" y2="116.1" class="thin"/>
<line x1="260.9" y1="97.5" x2="251.4" y2="103" class="thin"/>
<text x="240.1" y="113.5" class="num small" text-anchor="middle">30</text>
<line x1="250.4" y1="82.5" x2="245.8" y2="86.4" class="thin"/>
<line x1="237.5" y1="69.6" x2="233.6" y2="74.2" class="thin"/>
<line x1="222.5" y1="59.1" x2="217" y2="68.6" class="thin"/>
<text x="210.5" y="83.9" class="num small" text-anchor="middle">60</text>
<line x1="205.9" y1="51.3" x2="203.9" y2="57" class="thin"/>
<line x1="188.2" y1="46.6" x2="187.2" y2="52.5" class="thin"/>
<line x1="170" y1="45" x2="170" y2="56" class="thin"/>
<line x1="151.8" y1="46.6" x2="152.8" y2="52.5" class="thin"/>
<line x1="134.1" y1="51.3" x2="136.1" y2="57" class="thin"/>
<line x1="117.5" y1="59.1" x2="123" y2="68.6" class="thin"/>
<text x="129.5" y="83.9" class="num small" text-anchor="middle">120</text>
<line x1="102.5" y1="69.6" x2="106.4" y2="74.2" class="thin"/>
<line x1="89.6" y1="82.5" x2="94.2" y2="86.4" class="thin"/>
<line x1="79.1" y1="97.5" x2="88.6" y2="103" class="thin"/>
<text x="99.9" y="113.5" class="num small" text-anchor="middle">150</text>
<line x1="71.3" y1="114.1" x2="77" y2="116.1" class="thin"/>
<line x1="66.6" y1="131.8" x2="72.5" y2="132.8" class="thin"/>
<line x1="65" y1="150" x2="76" y2="150" class="thin"/>
<text x="255" y="144" class="num small" text-anchor="middle">0</text>
<text x="87" y="144" class="num small" text-anchor="middle">180</text>
<line x1="20" y1="150" x2="320" y2="150" class="arrow2"/>
<circle cx="170" cy="150" r="2.8" class="dot"/>
<line x1="170" y1="150" x2="170" y2="20" pathLength="1" class="draw hl thick s1"/>
<text x="183" y="25" class="lbl s1" text-anchor="middle">Q</text>
<text x="170" y="170" class="lbl" text-anchor="middle">P</text>
<text x="30" y="170" class="lbl" text-anchor="middle">A</text>
<text x="310" y="170" class="lbl" text-anchor="middle">B</text>
<text x="184" y="76" class="num b tB s2" text-anchor="middle">90</text>
<path d="M181 150 v-11 h-11" class="thin hl s2"/>
</svg>
:::

**উত্তর:** $PQ$ চাঁদার $90$ দাগ বরাবর গেছে। তাই $\angle BPQ=90^\circ$, অর্থাৎ $PQ\perp AB$।
:::
:::
