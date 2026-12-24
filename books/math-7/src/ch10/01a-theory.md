::: goals
- নানা আকৃতির ভিড় থেকে কোনগুলো সর্বসম আর কোনগুলো সদৃশ, তা চিনে আলাদা করতে পারবে।
- সর্বসমতা ও সদৃশতার পার্থক্য উদাহরণ দিয়ে বলতে পারবে।
- দুটি ত্রিভুজ সর্বসম কেন, তা যুক্তি দিয়ে ধাপে ধাপে প্রমাণ করতে পারবে।
- দুটি ত্রিভুজ বা দুটি চতুর্ভুজ কখন সদৃশ হয়, তা ব্যাখ্যা করতে পারবে।
- সর্বসমতা ও সদৃশতার বৈশিষ্ট্য কাজে লাগিয়ে সহজ সমস্যার সমাধান করতে পারবে।
:::

## ১০.১ সর্বসমতা ও বাহু-কোণ-বাহু উপপাদ্য

তোমার আর তোমার বন্ধুর গণিত বই পাশাপাশি রাখো: মলাটের মাপ হুবহু এক। এবার একটি গাছের দুটি পাতা নাও: দেখতে একই রকম, কিন্তু একটি বড়, একটি ছোট। প্রথম জোড়াটি **সর্বসম**, দ্বিতীয় জোড়াটি **সদৃশ**। এই দুটি ধারণা নিয়েই পুরো অধ্যায়। (এই অংশে পাঠ্যবইয়ের ১০.১ অনুচ্ছেদ এবং ১০.২ অনুচ্ছেদের শুরু থেকে উপপাদ্য ২ পর্যন্ত আছে।)

::: fig চিত্র: সর্বসম ও সদৃশ — বই, পাতা আর ফটোকপি দিয়ে চেনা
<svg viewBox="0 0 560 300" width="540" class="anim">
<rect x="5" y="5" width="270" height="290" rx="10" class="fillA sA s1"/>
<rect x="285" y="5" width="270" height="290" rx="10" class="fillC sC s4"/>
<text x="140" y="30" class="bn b tA s1" text-anchor="middle">সর্বসম: হুবহু সমান</text>
<text x="420" y="30" class="bn b tC s4" text-anchor="middle">সদৃশ: দেখতে এক, মাপে আলাদা</text>
<rect x="72" y="48" width="54" height="70" rx="3" class="fillW s2"/>
<line x1="80" y1="48" x2="80" y2="118" class="thin s2"/>
<text x="103" y="88" class="bn small s2" text-anchor="middle">গণিত</text>
<rect x="154" y="48" width="54" height="70" rx="3" class="fillW s2"/>
<line x1="162" y1="48" x2="162" y2="118" class="thin s2"/>
<text x="185" y="88" class="bn small s2" text-anchor="middle">গণিত</text>
<text x="140" y="140" class="bn small s2" text-anchor="middle">একই শ্রেণির দুটি গণিত বই</text>
<path d="M 350 114 C 331 104 336.4 88 350 80 C 363.6 88 369 104 350 114 Z" class="fillW sC s5"/>
<line x1="350" y1="120" x2="350" y2="86" class="thin sC s5"/>
<path d="M 410 111.3 C 382.4 96.8 390.3 73.6 410 62 C 429.7 73.6 437.6 96.8 410 111.3 Z" class="fillW sC s5"/>
<line x1="410" y1="120" x2="410" y2="70.7" class="thin sC s5"/>
<path d="M 480 108.6 C 443.8 89.6 454.2 59.2 480 44 C 505.8 59.2 516.2 89.6 480 108.6 Z" class="fillW sC s5"/>
<line x1="480" y1="120" x2="480" y2="55.4" class="thin sC s5"/>
<text x="420" y="140" class="bn small s5" text-anchor="middle">একই গাছের পাতা</text>
<rect x="50" y="200" width="60" height="45" rx="2" class="fillW s3"/>
<polygon points="55,240 72,213 84,231 91,221 104,240" class="fillB thin s3"/>
<circle cx="96" cy="210" r="5" class="fillB thin s3"/>
<rect x="170" y="200" width="60" height="45" rx="2" class="fillW s3"/>
<polygon points="175,240 192,213 204,231 211,221 224,240" class="fillB thin s3"/>
<circle cx="216" cy="210" r="5" class="fillB thin s3"/>
<text x="80" y="264" class="bn small s3" text-anchor="middle">মূল ছবি</text>
<text x="200" y="264" class="bn small s3" text-anchor="middle">সমান মাপের কপি</text>
<line x1="118" y1="222" x2="162" y2="222" class="aux arrow s3"/>
<rect x="300" y="200" width="60" height="45" rx="2" class="fillW s6"/>
<polygon points="305,240 322,213 334,231 341,221 354,240" class="fillB thin s6"/>
<circle cx="346" cy="210" r="5" class="fillB thin s6"/>
<rect x="385" y="220.2" width="33" height="24.8" rx="2" class="fillW s6"/>
<polygon points="387.8,242.2 397.1,227.4 403.7,237.3 407.6,231.8 414.7,242.2" class="fillB thin s6"/>
<circle cx="410.3" cy="225.8" r="2.8" class="fillB thin s6"/>
<rect x="438" y="170.8" width="99" height="74.2" rx="2" class="fillW s6"/>
<polygon points="446.2,236.8 474.3,192.2 494.1,221.9 505.6,205.4 527.1,236.8" class="fillB thin s6"/>
<circle cx="513.9" cy="187.2" r="8.2" class="fillB thin s6"/>
<text x="330" y="264" class="bn small s6" text-anchor="middle">মূল ছবি</text>
<text x="401" y="264" class="bn small s6" text-anchor="middle">ছোট কপি</text>
<text x="487" y="264" class="bn small s6" text-anchor="middle">বড় কপি</text>
<text x="140" y="285" class="bn tA s3" text-anchor="middle">আকৃতি এক, মাপও এক</text>
<text x="420" y="285" class="bn tC s6" text-anchor="middle">আকৃতি এক, মাপ আলাদা</text>
</svg>
:::

::: compare সর্বসম বনাম সদৃশ
| কী দেখছি | সর্বসম | সদৃশ |
|---|---|---|
| আকৃতি (দেখতে কেমন) | একই | একই |
| আকার (কত বড়) | অবশ্যই সমান | সমান না-ও হতে পারে |
| ফটোকপির উদাহরণ | মূল মাপের কপি | বড় বা ছোট করা কপি |
| একটির উপর অন্যটি রাখলে | পুরোপুরি ঢেকে যায় | সাধারণত ঢাকে না |
| চিহ্ন | $\cong$ | $\sim$ (এই বইয়ে কথায় “সদৃশ” লেখা হয়) |
:::

::: tree এক ছবিতে পুরো অধ্যায়
- **সর্বসমতা ও সদৃশতা**
  - **সর্বসমতা** — আকৃতি ও আকার দুটোই সমান
    - **রেখাংশ ও কোণ** — দৈর্ঘ্য বা পরিমাপ সমান
    - **ত্রিভুজ** — বাহু-কোণ-বাহু, বাহু-বাহু-বাহু, কোণ-বাহু-কোণ, অতিভুজ-বাহু
  - **সদৃশতা** — আকৃতি এক, আকার আলাদা হতে পারে
    - **ত্রিভুজ** — চারটি শর্ত
    - **চতুর্ভুজ** — কোণ সমান ও বাহু সমানুপাতিক
:::

::: tip
সর্বসম চিত্রগুলো সব সময় সদৃশও হয়, কারণ তাদের আকৃতি এক। কিন্তু সদৃশ হলেই সর্বসম হয় না; তার জন্য মাপও সমান হতে হবে।
:::

### উপরিপাতন: সর্বসমতা যাচাইয়ের উপায় (পাঠ্যবই ১০.১)

::: concept উপরে বসিয়ে মিলিয়ে দেখা
দুটি বিস্কুট একই ছাঁচে কাটা কি না, কীভাবে বুঝবে? একটিকে অন্যটির উপর বসাও। কোথাও বেরিয়ে না থাকলে আর কোথাও ফাঁকা না থাকলে দুটি একই মাপের। জ্যামিতিতে এই কাজটির নাম **উপরিপাতন পদ্ধতি**: "উপরি" মানে উপরে, "পাতন" মানে ফেলা বা বসানো।
:::

::: formula সর্বসম চিত্র
একটি চিত্রের হুবহু কপি অন্য চিত্রের উপর বসালে যদি দুটি পরস্পরকে **সম্পূর্ণ** ঢেকে ফেলে, তবে চিত্র দুটি সর্বসম।

চিত্র $F_1$ ও $F_2$ সর্বসম হলে লেখা হয় $F_1 \cong F_2$।
:::

::: fig চিত্র: $F_1$ এর কপি সরে গিয়ে $F_2$ কে ঢেকে দেয়, তাই $F_1\cong F_2$
<svg viewBox="0 0 560 170" width="520">
<path d="M 56 25 H 124 Q 128 66 168 70 Q 128 74 124 115 H 56 Q 52 74 12 70 Q 52 66 56 25 Z" class="fillA"/>
<path d="M 436 25 H 504 Q 508 66 548 70 Q 508 74 504 115 H 436 Q 432 74 392 70 Q 432 66 436 25 Z" class="fillC"/>
<g>
<path d="M 246 25 H 314 Q 318 66 358 70 Q 318 74 314 115 H 246 Q 242 74 202 70 Q 242 66 246 25 Z" class="fillB dash sB"/>
<text x="280" y="75" class="bn tB" text-anchor="middle">কপি</text>
<animateTransform attributeName="transform" type="translate" values="-190 0;-190 0;190 0;190 0;-190 0" keyTimes="0;0.15;0.5;0.85;1" dur="7s" repeatCount="indefinite"/>
</g>
<text x="90" y="75" class="lbl" text-anchor="middle">F₁</text>
<text x="470" y="75" class="lbl" text-anchor="middle">F₂</text>
<text x="90" y="142" class="bn" text-anchor="middle">প্রথম চিত্র</text>
<text x="280" y="142" class="bn tB" text-anchor="middle">প্রথমটির কপি সরছে</text>
<text x="470" y="142" class="bn" text-anchor="middle">দ্বিতীয় চিত্র</text>
<line x1="172" y1="112" x2="228" y2="112" class="aux arrow"/>
<line x1="332" y1="112" x2="388" y2="112" class="aux arrow"/>
</svg>
:::

::: steps উপরিপাতন পদ্ধতির ধাপ
1. **কপি করো:** প্রথম চিত্রের উপর পাতলা (ট্রেসিং) কাগজ রেখে হুবহু এঁকে নাও।
2. **বসাও:** কপিটি দ্বিতীয় চিত্রের উপর রাখো। দরকার হলে সরাও, ঘোরাও বা উল্টে দাও।
3. **দেখো:** সব প্রান্ত মিলে গেলে সর্বসম। কোনোভাবেই না মিললে সর্বসম নয়।
:::

::: fig চিত্র: সরালে, ঘোরালে বা উল্টালে মাপ বদলায় না — প্রতি জোড়ায় দুটি ত্রিভুজই সর্বসম
<svg viewBox="0 0 560 185" width="520" class="anim">
<polygon points="20,75 100,75 44,25" class="fillA"/>
<polygon points="82,135 162,135 106,85" class="fillB s1"/>
<line x1="20" y1="83" x2="77" y2="133" class="aux arrow s1"/>
<text x="90" y="172" class="bn b s1" text-anchor="middle">সরানো</text>
<polygon points="280,82 360,82 304,32" class="fillA"/>
<polygon points="280,82 228.6,143.3 302.9,132.5" class="fillB s2"/>
<circle cx="280" cy="82" r="2.5" class="dot "/>
<path d="M 336.3 96 A 58 58 0 0 1 312.4 130.1" class="aux arrow s2"/>
<text x="280" y="172" class="bn b s2" text-anchor="middle">ঘোরানো</text>
<polygon points="374,115 454,115 398,65" class="fillA"/>
<polygon points="554,115 474,115 530,65" class="fillB s3"/>
<line x1="464" y1="30" x2="464" y2="145" class="dash s3"/>
<text x="464" y="172" class="bn b s3" text-anchor="middle">উল্টানো</text>
</svg>
:::

::: warn
ক্ষেত্রফল সমান হলেই দুটি চিত্র সর্বসম হয় না। $3$ সেমি $\times\ 4$ সেমি আর $2$ সেমি $\times\ 6$ সেমি আয়তের ক্ষেত্রফল একই, $12$ বর্গ সেমি। কিন্তু একটিকে অন্যটির উপর বসালে মেলে না।
:::

### রেখাংশের সর্বসমতা

দুটি রেখাংশের কপি একটির উপর আরেকটি বসাও। রেখাংশের কেবল একটি মাপ আছে, দৈর্ঘ্য; তাই মেলা না-মেলা পুরোটাই দৈর্ঘ্যের উপর নির্ভর করে।

::: fig চিত্র: প্রথম জোড়া মিলে যায়, দ্বিতীয় জোড়া মেলে না (নিচে কমলা রেখা হলো কপি)
<svg viewBox="0 0 520 200" width="480" class="anim">
<line x1="50" y1="40" x2="170" y2="40" class="thick "/>
<circle cx="50" cy="40" r="2.5" class="dot "/>
<circle cx="170" cy="40" r="2.5" class="dot "/>
<text x="37" y="45" class="lbl " text-anchor="middle">A</text>
<text x="183" y="45" class="lbl " text-anchor="middle">B</text>
<line x1="50" y1="85" x2="170" y2="85" class="thick "/>
<circle cx="50" cy="85" r="2.5" class="dot "/>
<circle cx="170" cy="85" r="2.5" class="dot "/>
<text x="37" y="90" class="lbl " text-anchor="middle">C</text>
<text x="183" y="90" class="lbl " text-anchor="middle">D</text>
<text x="110" y="29" class="bn small" text-anchor="middle">4 সেমি</text>
<text x="110" y="74" class="bn small" text-anchor="middle">4 সেমি</text>
<line x1="290" y1="40" x2="470" y2="40" class="thick "/>
<circle cx="290" cy="40" r="2.5" class="dot "/>
<circle cx="470" cy="40" r="2.5" class="dot "/>
<text x="277" y="45" class="lbl " text-anchor="middle">P</text>
<text x="483" y="45" class="lbl " text-anchor="middle">Q</text>
<line x1="290" y1="85" x2="410" y2="85" class="thick "/>
<circle cx="290" cy="85" r="2.5" class="dot "/>
<circle cx="410" cy="85" r="2.5" class="dot "/>
<text x="277" y="90" class="lbl " text-anchor="middle">R</text>
<text x="423" y="90" class="lbl " text-anchor="middle">S</text>
<text x="380" y="29" class="bn small" text-anchor="middle">6 সেমি</text>
<text x="350" y="74" class="bn small" text-anchor="middle">4 সেমি</text>
<line x1="50" y1="125" x2="170" y2="125" class="thick s1"/>
<line x1="50" y1="132" x2="170" y2="132" class="thick hl s1"/>
<text x="110" y="155" class="bn s1" text-anchor="middle">কপি ঠিক ঢেকে দিল</text>
<line x1="290" y1="125" x2="470" y2="125" class="thick s2"/>
<line x1="290" y1="132" x2="410" y2="132" class="thick hl s2"/>
<line x1="410" y1="132" x2="470" y2="132" class="dash sB s2"/>
<text x="380" y="155" class="bn s2" text-anchor="middle">কিছুটা ফাঁকা রয়ে গেল</text>
<text x="110" y="182" class="bn b tC s1" text-anchor="middle">সর্বসম</text>
<text x="380" y="182" class="bn b tB s2" text-anchor="middle">সর্বসম নয়</text>
</svg>
:::

বাঁয়ের জোড়ায় $A$ বিন্দু $C$ এর উপর রাখলে $B$ গিয়ে ঠিক $D$ এর উপর পড়ে। ডানের জোড়ায় $R$ বিন্দু $P$ এর উপর রাখলে $S$ বিন্দু $Q$ পর্যন্ত পৌঁছায় না।

::: formula রেখাংশের সর্বসমতা
- দুটি রেখাংশের দৈর্ঘ্য সমান হলে রেখাংশ দুটি সর্বসম।
- বিপরীতভাবে, দুটি রেখাংশ সর্বসম হলে তাদের দৈর্ঘ্য সমান।

$$AB = CD \iff AB \cong CD$$
:::

এখানে $\iff$ চিহ্নের অর্থ: বাঁ দিক সত্য হলে ডান দিক সত্য, আবার ডান দিক সত্য হলে বাঁ দিকও সত্য।

*(পাঠ্যবইয়ের ১৪৬ পৃষ্ঠার (ii) চিত্রে প্রথম রেখাংশটির নাম $RQ$ ছাপা আছে; পরেরটির নাম $RS$, তাই প্রথমটি $PQ$ হওয়ার কথা।)*

### কোণের সর্বসমতা

::: concept কাঁচি যত বড়ই হোক
একটি ছোট কাঁচি আর একটি বড় কাঁচি একই পরিমাণ খোলো। ফলার দৈর্ঘ্য আলাদা, কিন্তু *ফাঁক কতটা খোলা*, তা একই। কোণ মানে এই খোলার পরিমাণ। কোণের বাহু আসলে রশ্মি, যতদূর ইচ্ছা বাড়ানো যায়; তাই ছবিতে বাহু ছোট না বড় করে আঁকা, তাতে কিছু আসে যায় না।
:::

::: fig চিত্র: দুটি $40^\circ$ কোণ, $\angle ABC\cong\angle PQR$
<svg viewBox="0 0 520 196" width="480" class="anim">
<line x1="40" y1="140" x2="180" y2="140" class="arrow"/>
<line x1="40" y1="140" x2="124.3" y2="69.3" class="arrow"/>
<circle cx="125" cy="140" r="2.5" class="dot "/>
<circle cx="93.6" cy="95" r="2.5" class="dot "/>
<path d="M 66 140 A 26 26 0 0 0 59.9 123.3" class="arc s1"/>
<text x="84" y="129" class="num s1" text-anchor="middle">40°</text>
<text x="125" y="158" class="lbl" text-anchor="middle">A</text>
<text x="28" y="146" class="lbl" text-anchor="middle">B</text>
<text x="85.6" y="86" class="lbl" text-anchor="middle">C</text>
<line x1="290" y1="140" x2="475" y2="140" class="arrow"/>
<line x1="290" y1="140" x2="431.7" y2="21.1" class="arrow"/>
<circle cx="410" cy="140" r="2.5" class="dot "/>
<circle cx="389.6" cy="56.4" r="2.5" class="dot "/>
<path d="M 316 140 A 26 26 0 0 0 309.9 123.3" class="arc s1"/>
<text x="334" y="129" class="num s1" text-anchor="middle">40°</text>
<text x="410" y="158" class="lbl" text-anchor="middle">P</text>
<text x="278" y="146" class="lbl" text-anchor="middle">Q</text>
<text x="381.6" y="47.4" class="lbl" text-anchor="middle">R</text>
<text x="110" y="186" class="bn" text-anchor="middle">∠ABC (ছোট বাহু)</text>
<text x="385" y="186" class="bn" text-anchor="middle">∠PQR (লম্বা বাহু)</text>
</svg>
:::

$\angle ABC$ এর কপি এমনভাবে বসাও যেন $B$ পড়ে $Q$ এর উপর আর $BA$ রশ্মি পড়ে $QP$ রশ্মির উপর। দুটি কোণই $40^\circ$ খোলা, তাই $BC$ রশ্মি $QR$ রশ্মির উপর পড়তে বাধ্য।

::: formula কোণের সর্বসমতা
- দুটি কোণের পরিমাপ সমান হলে কোণ দুটি সর্বসম।
- বিপরীতভাবে, দুটি কোণ সর্বসম হলে তাদের পরিমাপ সমান।
:::

::: example বাড়তি উদাহরণ ১: কোন জোড়া সর্বসম?

(ক) $5$ সেমি ও $50$ মিমি দৈর্ঘ্যের দুটি রেখাংশ

(খ) $35^\circ$ এর দুটি কোণ, একটির বাহু $3$ সেমি আর অন্যটির $8$ সেমি করে আঁকা

(গ) $4$ সেমি ও $4.5$ সেমি বাহুর দুটি বর্গ

::: sol
**(ক)** $1$ সেমি $=10$ মিমি, তাই $5$ সেমি $=50$ মিমি। দৈর্ঘ্য সমান, সুতরাং **সর্বসম**।

**(খ)** দুটি কোণের পরিমাপই $35^\circ$। বাহু ছোট-বড় করে আঁকায় কোণ বদলায় না। সুতরাং **সর্বসম**।

**(গ)** দুটির আকৃতি এক, কিন্তু $4\neq 4.5$; ছোটটি বড়টিকে ঢাকতে পারে না। সুতরাং **সর্বসম নয়**। (তবে আকৃতি এক বলে এরা সদৃশ।)
:::
:::

### ত্রিভুজের সর্বসমতা (পাঠ্যবই ১০.২)

::: formula সর্বসম ত্রিভুজ
একটি ত্রিভুজকে অন্যটির উপর বসালে যদি দুটি সব দিক দিয়ে মিলে যায়, তবে ত্রিভুজ দুটি সর্বসম।

$A, B, C$ শীর্ষ যথাক্রমে $D, E, F$ শীর্ষের উপর পড়লে লেখা হয় $\triangle ABC \cong \triangle DEF$।
:::

যে অংশ যে অংশের উপর গিয়ে পড়ে, তারা পরস্পরের **অনুরূপ** অংশ, অর্থাৎ একে অন্যের জুড়ি।

::: fig চিত্র: $\triangle ABC\cong\triangle DEF$ — একই রকম দাগ মানে সমান বাহু, একই রকম চাপ মানে সমান কোণ
<svg viewBox="0 0 540 170" width="500" class="anim">
<polygon points="108,37.4 45,130 213,130" class="fillA"/>
<line x1="72.4" y1="80.9" x2="80.6" y2="86.5" class="s1"/>
<line x1="126.8" y1="135" x2="126.8" y2="125" class="s2"/>
<line x1="131.2" y1="135" x2="131.2" y2="125" class="s2"/>
<line x1="153.8" y1="84.5" x2="160.4" y2="77" class="s3"/>
<line x1="157.2" y1="87.4" x2="163.8" y2="79.9" class="s3"/>
<line x1="160.6" y1="90.4" x2="167.2" y2="82.9" class="s3"/>
<path d="M 100.1 49 A 14 14 0 0 0 118.5 46.7" class="arc s4"/>
<path d="M 55.1 115.1 A 18 18 0 0 1 63 130" class="arc s5"/>
<path d="M 57.4 111.8 A 22 22 0 0 1 67 130" class="arc s5"/>
<path d="M 198 116.8 A 20 20 0 0 0 193 130" class="arc s6"/>
<path d="M 195 114.1 A 24 24 0 0 0 189 130" class="arc s6"/>
<path d="M 192 111.5 A 28 28 0 0 0 185 130" class="arc s6"/>
<text x="108" y="28.4" class="lbl" text-anchor="middle">A</text>
<text x="33" y="140" class="lbl" text-anchor="middle">B</text>
<text x="225" y="140" class="lbl" text-anchor="middle">C</text>
<polygon points="388,37.4 325,130 493,130" class="fillB"/>
<line x1="352.4" y1="80.9" x2="360.6" y2="86.5" class="s1"/>
<line x1="406.8" y1="135" x2="406.8" y2="125" class="s2"/>
<line x1="411.2" y1="135" x2="411.2" y2="125" class="s2"/>
<line x1="433.8" y1="84.5" x2="440.4" y2="77" class="s3"/>
<line x1="437.2" y1="87.4" x2="443.8" y2="79.9" class="s3"/>
<line x1="440.6" y1="90.4" x2="447.2" y2="82.9" class="s3"/>
<path d="M 380.1 49 A 14 14 0 0 0 398.5 46.7" class="arc s4"/>
<path d="M 335.1 115.1 A 18 18 0 0 1 343 130" class="arc s5"/>
<path d="M 337.4 111.8 A 22 22 0 0 1 347 130" class="arc s5"/>
<path d="M 478 116.8 A 20 20 0 0 0 473 130" class="arc s6"/>
<path d="M 475 114.1 A 24 24 0 0 0 469 130" class="arc s6"/>
<path d="M 472 111.5 A 28 28 0 0 0 465 130" class="arc s6"/>
<text x="388" y="28.4" class="lbl" text-anchor="middle">D</text>
<text x="313" y="140" class="lbl" text-anchor="middle">E</text>
<text x="505" y="140" class="lbl" text-anchor="middle">F</text>
</svg>
:::

::: formula সর্বসম ত্রিভুজের ছয়টি সমতা
$\triangle ABC\cong\triangle DEF$ হলে

| অনুরূপ শীর্ষ | অনুরূপ বাহু | অনুরূপ কোণ |
|---|---|---|
| $A \to D$ | $AB = DE$ | $\angle A=\angle D$ |
| $B \to E$ | $BC = EF$ | $\angle B=\angle E$ |
| $C \to F$ | $AC = DF$ | $\angle C=\angle F$ |
:::

::: tip নামের ক্রমই সব বলে দেয়
$\triangle ABC \cong \triangle DEF$ লেখায় অক্ষরগুলো *জায়গা মিলিয়ে* পড়ো। প্রথম-প্রথম: $A$ ও $D$। প্রথম দুটি-প্রথম দুটি: $AB$ ও $DE$। শেষ দুটি-শেষ দুটি: $BC$ ও $EF$। ছবি না দেখেও ছয়টি সমতা লিখে ফেলা যায়।
:::

::: warn
$\triangle ABC\cong\triangle DEF$ হলে ইচ্ছামতো $\triangle ABC\cong\triangle EDF$ লেখা যায় না। দ্বিতীয় লেখাটি বলে $A$ এর জুড়ি $E$, যা ভুল হতে পারে। তবে দুই পাশের ক্রম *একসাথে* বদলানো যায়: $\triangle BCA\cong\triangle EFD$ ঠিক আছে।
:::

::: example বাড়তি উদাহরণ ২: সর্বসমতা থেকে অজানা মাপ বের করা
$\triangle PQR\cong\triangle XYZ$। দেওয়া আছে, $PQ=4$ সেমি, $YZ=6$ সেমি, $XZ=5$ সেমি, $\angle P=83^\circ$ এবং $\angle Y=56^\circ$ (কোণগুলো কাছাকাছি পূর্ণ ডিগ্রিতে)। দুটি ত্রিভুজের বাকি সব বাহু ও কোণ নির্ণয় করো।

::: sol
নামের ক্রম থেকে জুড়ি: $P\to X$, $Q\to Y$, $R\to Z$।

**বাহু:** অনুরূপ বাহু সমান, তাই

$$\begin{aligned}
XY &= PQ = 4 \text{ সেমি} \\
QR &= YZ = 6 \text{ সেমি} \\
PR &= XZ = 5 \text{ সেমি}
\end{aligned}$$

**কোণ:** অনুরূপ কোণ সমান, তাই $\angle X=\angle P=83^\circ$ এবং $\angle Q=\angle Y=56^\circ$।

ত্রিভুজের তিন কোণের যোগফল $180^\circ$, তাই

$$\begin{aligned}
\angle R &= 180^\circ-(83^\circ+56^\circ) \\
&= 180^\circ-139^\circ \\
&= 41^\circ
\end{aligned}$$

আবার $\angle Z=\angle R=41^\circ$।

**উত্তর:** $XY=4$ সেমি, $QR=6$ সেমি, $PR=5$ সেমি; $\angle X=83^\circ$, $\angle Q=56^\circ$, $\angle R=\angle Z=41^\circ$।
:::
:::

::: example বাড়তি উদাহরণ ৩: ঠিক ক্রমে নাম লেখা
চিত্রের ত্রিভুজ দুটি সর্বসম। শীর্ষের ক্রম ঠিক রেখে সম্পর্কটি লেখো।

::: fig চিত্র: একটি ত্রিভুজ উল্টে ও ঘুরিয়ে আঁকা
<svg viewBox="0 0 540 210" width="500">
<polygon points="123.6,70.4 40,170 222,170" class="fillA"/>
<path d="M 54.1 153.1 A 22 22 0 0 1 62 170" class="arc"/>
<text x="78" y="158" class="num" text-anchor="middle">50°</text>
<text x="123.6" y="61.4" class="lbl" text-anchor="middle">A</text>
<text x="28" y="180" class="lbl" text-anchor="middle">B</text>
<text x="234" y="180" class="lbl" text-anchor="middle">C</text>
<text x="71.8" y="116.2" class="bn small" text-anchor="end">5 সেমি</text>
<text x="131" y="190" class="bn small" text-anchor="middle">7 সেমি</text>
<polygon points="333.7,96 464.2,45 500,170" class="fillB"/>
<path d="M 479.9 161.1 A 22 22 0 0 1 493.9 148.9" class="arc"/>
<text x="471.8" y="141.5" class="num" text-anchor="middle">50°</text>
<text x="321.7" y="99" class="lbl" text-anchor="middle">K</text>
<text x="464.2" y="36" class="lbl" text-anchor="middle">L</text>
<text x="513" y="178" class="lbl" text-anchor="middle">M</text>
<text x="492.1" y="107.5" class="bn small" text-anchor="start">5 সেমি</text>
<text x="408.9" y="155" class="bn small" text-anchor="middle">7 সেমি</text>
</svg>
:::

::: sol
- $50^\circ$ কোণ আছে $B$ ও $M$ শীর্ষে, তাই $B$ এর জুড়ি $M$।
- $B$ থেকে $5$ সেমি বাহুর অন্য মাথা $A$; $M$ থেকে $5$ সেমি বাহুর অন্য মাথা $L$। তাই $A$ এর জুড়ি $L$।
- বাকি রইল $C$ ও $K$; $BC=MK=7$ সেমি, ঠিকই মিলেছে।

**উত্তর:** $\triangle ABC\cong\triangle LMK$
:::
:::
