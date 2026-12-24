## ৯.২ ত্রিভুজের বাহু ও কোণের সম্পর্ক এবং দুই বাহুর দৈর্ঘ্যের যোগফল

একটি ত্রিভুজের কোন কোণটি সবচেয়ে বড়, তা কি চাঁদা ছাড়াই বলা যায়? যায়, শুধু বাহুর দৈর্ঘ্য জানলেই চলে। আবার তিনটি কাঠি দেখেই বলা যায় সেগুলো দিয়ে ত্রিভুজ হবে কি না। এই অংশে এ দুটি বিষয় শিখব।

### কোণ ও বিপরীত বাহুর নাম (পাঠ্যবই ৯.৫)

::: concept সামনের বাহুই বিপরীত বাহু
একটি কোণের শীর্ষে দাঁড়িয়ে ত্রিভুজের ভিতরের দিকে তাকাও। ঠিক সামনে যে বাহুটি দেখবে, সেটিই ঐ কোণের **বিপরীত বাহু**। সহজে চেনার উপায়: বিপরীত বাহুর নামে কোণের শীর্ষের অক্ষরটি থাকে না। যেমন $\angle A$-এর বিপরীত বাহু $BC$; এই নামে $A$ নেই।
:::

::: fig চিত্র: একই রঙের কোণ ও বাহু পরস্পরের বিপরীত
<svg viewBox="0 0 320 225" width="300" class="anim">
<polygon points="160,32 50,190 270,190" class="fillW"/>
<text x="160" y="22.5" class="lbl" text-anchor="middle">A</text>
<text x="36" y="200.5" class="lbl" text-anchor="middle">B</text>
<text x="284" y="200.5" class="lbl" text-anchor="middle">C</text>
<path d="M 146.3 51.7 A 24 24 0 0 0 173.7 51.7" class="sA thick s1"/>
<line x1="50" y1="190" x2="270" y2="190" pathLength="1" class="draw sA thick s2"/>
<text x="160" y="210.5" class="lbl tA s2" text-anchor="middle">a</text>
<path d="M 63.7 170.3 A 24 24 0 0 1 74 190" class="sB thick s3"/>
<line x1="270" y1="190" x2="160" y2="32" pathLength="1" class="draw sB thick s4"/>
<text x="228.1" y="106.4" class="lbl tB s4" text-anchor="middle">b</text>
<path d="M 256.3 170.3 A 24 24 0 0 0 246 190" class="sC thick s5"/>
<line x1="160" y1="32" x2="50" y2="190" pathLength="1" class="draw sC thick s6"/>
<text x="91.9" y="106.4" class="lbl tC s6" text-anchor="middle">c</text>
</svg>
:::

::: formula কোণ ও বাহুর সংক্ষিপ্ত নাম
| কোণ | সংক্ষেপে | বিপরীত বাহু | বাহুর দৈর্ঘ্য |
|---|---|---|---|
| $\angle BAC$ | $\angle A$ | $BC$ | $a$ |
| $\angle ABC$ | $\angle B$ | $CA$ | $b$ |
| $\angle BCA$ | $\angle C$ | $AB$ | $c$ |

অর্থাৎ $BC=a$, $CA=b$, $AB=c$। বড় হাতের অক্ষর কোণ বোঝায়, একই ছোট হাতের অক্ষর তার বিপরীত বাহু।
:::

::: warn
এক শীর্ষে একাধিক কোণ থাকলে সংক্ষিপ্ত নাম ব্যবহার করবে না। যেমন $B$ বিন্দুতে $\angle ABD$ ও $\angle ABC$ দুটিই থাকলে শুধু $\angle B$ লিখলে কোনটি বোঝানো হলো, তা স্পষ্ট হয় না। তখন তিন অক্ষরে লেখো।
:::

### দুটি বাহু সমান হলে কোণ কেমন হয়

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩১, প্রথম কাজ)
যেকোনো একটি কোণ আঁকো। শীর্ষবিন্দু থেকে দুই বাহুতে সমান দূরত্বে দুটি বিন্দু চিহ্নিত করে যোগ করো। যে সমদ্বিবাহু ত্রিভুজ হলো, তার ভূমি সংলগ্ন কোণ দুটি চাঁদা দিয়ে মাপো। কোণ দুটি কি সমান?

::: sol
::: steps কাজটি যেভাবে করবে
1. **কোণ আঁকো:** ধরো, $\angle A=50^\circ$ আঁকলে।
2. **সমান দূরত্ব নাও:** $A$ থেকে দুই বাহুতে $5$ সেমি দূরে $B$ ও $C$ চিহ্নিত করো।
3. **যোগ করো:** $B$, $C$ যোগ করো। $AB=AC$, তাই $\triangle ABC$ সমদ্বিবাহু।
4. **মাপো:** চাঁদা দিয়ে $\angle ABC$ ও $\angle ACB$ মাপো।
:::

::: fig চিত্র: একটি কোণ থেকে সমদ্বিবাহু ত্রিভুজ
<svg viewBox="0 0 320 250" width="300" class="anim">
<line x1="160" y1="34" x2="77.2" y2="211.6" pathLength="1" class="draw s1"/>
<line x1="160" y1="34" x2="242.8" y2="211.6" pathLength="1" class="draw s1"/>
<text x="160" y="24.5" class="lbl s1" text-anchor="middle">A</text>
<path d="M 149.9 55.8 A 24 24 0 0 0 170.1 55.8" class="arc s1"/>
<text x="160" y="75.5" class="num small s1" text-anchor="middle">50°</text>
<path d="M 89.6 166.4 A 150 150 0 0 0 113.6 176.7" pathLength="1" class="draw arc s2"/>
<path d="M 206.4 176.7 A 150 150 0 0 0 230.4 166.4" pathLength="1" class="draw arc s2"/>
<circle cx="96.6" cy="169.9" r="2.5" class="dot s2"/>
<circle cx="223.4" cy="169.9" r="2.5" class="dot s2"/>
<text x="76.6" y="174.4" class="lbl s2" text-anchor="middle">B</text>
<text x="243.4" y="174.4" class="lbl s2" text-anchor="middle">C</text>
<line x1="122.9" y1="99.4" x2="133.7" y2="104.5" class="s2"/>
<line x1="186.3" y1="104.5" x2="197.1" y2="99.4" class="s2"/>
<text x="101.1" y="93.8" class="bn small s2" text-anchor="middle">5 সেমি</text>
<text x="218.9" y="93.8" class="bn small s2" text-anchor="middle">5 সেমি</text>
<line x1="96.6" y1="169.9" x2="223.4" y2="169.9" pathLength="1" class="draw aux s3"/>
<path d="M 105.1 151.8 A 20 20 0 0 1 116.6 169.9" class="arc s4"/>
<text x="126.1" y="155.6" class="num small s4" text-anchor="middle">65°</text>
<path d="M 214.9 151.8 A 20 20 0 0 0 203.4 169.9" class="arc s4"/>
<text x="193.9" y="155.6" class="num small s4" text-anchor="middle">65°</text>
</svg>
:::

মেপে পাওয়া যায় $\angle ABC=65^\circ$ এবং $\angle ACB=65^\circ$। যোগফল মিলিয়ে দেখো: $50^\circ+65^\circ+65^\circ=180^\circ$।

**উত্তর:** হ্যাঁ, ভূমি সংলগ্ন কোণ দুটি সমান। তুমি $50^\circ$-এর বদলে অন্য কোণ নিলে কোণের মাপ বদলাবে, কিন্তু কোণ দুটি পরস্পর সমানই থাকবে।
:::
:::

::: formula সমদ্বিবাহু ত্রিভুজের বৈশিষ্ট্য
ত্রিভুজের দুটি বাহু সমান হলে তাদের বিপরীত কোণ দুটিও সমান।

$$\triangle ABC\text{-এ } AB=AC \ \Rightarrow\ \angle ABC=\angle ACB$$
:::

এখানে আমরা মেপে দেখলাম; যুক্তি দিয়ে প্রমাণ আছে পরের অধ্যায়ে। তবে এই অধ্যায়ের প্রমাণগুলোতে বৈশিষ্ট্যটি ব্যবহার করা যাবে। কারণ হিসেবে লিখবে: "সমদ্বিবাহু ত্রিভুজের ভূমি সংলগ্ন কোণদ্বয় সমান"।

::: example উদাহরণ ৯ — সমদ্বিবাহু ত্রিভুজের কোণ
$\triangle PQR$-এ $PQ=PR$ এবং $\angle PQR=70^\circ$। বাকি দুটি কোণ নির্ণয় করো।

::: sol
$PQ$-এর বিপরীত কোণ $\angle PRQ$ এবং $PR$-এর বিপরীত কোণ $\angle PQR$।

$PQ=PR$ বলে $\angle PRQ=\angle PQR=70^\circ$।

ত্রিভুজের তিন কোণের যোগফল $180^\circ$। তাই

$$\begin{aligned}
\angle QPR &= 180^\circ-(70^\circ+70^\circ) \\
&= 180^\circ-140^\circ \\
&= 40^\circ
\end{aligned}$$

**উত্তর:** $\angle PRQ=70^\circ$, $\angle QPR=40^\circ$
:::
:::

### বাহু অসমান হলে কোণ কেমন হয়

::: concept কাঁচির মুখ
কাঁচি অল্প খুললে মুখের দুই আগার দূরত্ব কম, বেশি খুললে দূরত্ব বেশি। ত্রিভুজের কোণও যেন কাঁচির মুখ, আর তার বিপরীত বাহু হলো দুই আগার দূরত্ব। এ থেকে অনুমান করা যায়, বড় কোণের সামনে বড় বাহু থাকে। একই ত্রিভুজের ভিতরেও কথাটি সত্য কি না, এবার মেপে দেখব, তারপর প্রমাণ করব।
:::

::: fig চিত্র: দুই বাহু একই রেখে মাঝের কোণ বড় করলে সামনের বাহু (কমলা) বড় হয়
<svg viewBox="0 0 500 170" width="440" class="anim">
<line x1="50" y1="125" x2="170" y2="125" class="thick"/>
<line x1="50" y1="125" x2="126.6" y2="60.7" class="thick"/>
<path d="M 66.9 110.9 A 22 22 0 0 1 72 125" class="arc"/>
<text x="85.7" y="116.5" class="num small" text-anchor="middle">40°</text>
<line x1="126.6" y1="60.7" x2="170" y2="125" pathLength="1" class="draw hl thick s1"/>
<circle cx="50" cy="125" r="3" class="dot"/>
<line x1="310" y1="125" x2="430" y2="125" class="thick"/>
<line x1="310" y1="125" x2="292.6" y2="26.5" class="thick"/>
<path d="M 306.2 103.3 A 22 22 0 0 1 332 125" class="arc"/>
<text x="334.4" y="100.4" class="num small" text-anchor="middle">100°</text>
<line x1="292.6" y1="26.5" x2="430" y2="125" pathLength="1" class="draw hl thick s2"/>
<circle cx="310" cy="125" r="3" class="dot"/>
<text x="110" y="156.5" class="bn small s1" text-anchor="middle">কোণ ছোট, সামনের বাহু ছোট</text>
<text x="355" y="156.5" class="bn small s2" text-anchor="middle">কোণ বড়, সামনের বাহু বড়</text>
</svg>
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩১, দ্বিতীয় কাজ)
তিনটি ত্রিভুজ এঁকে প্রতিটির তিন বাহু ও তিন কোণ মাপো এবং সারণি পূরণ করো। প্রতি ক্ষেত্রে দুটি বাহু ও তাদের বিপরীত কোণ তুলনা করো। কী সিদ্ধান্ত পাওয়া যায়?

::: sol
নমুনা হিসেবে তিনটি ত্রিভুজ নেওয়া হলো। প্রথমটির বাহু পাঠ্যবইয়ের দেওয়া মাপেই আঁকা। কোণগুলো নিকটতম ডিগ্রিতে লেখা।

::: fig চিত্র: বাহুর মাপ সেমিতে; কমলা রঙে বৃহত্তম বাহু ও বৃহত্তম কোণ
<svg viewBox="0 0 650 205" width="560">
<polygon points="24,150 204,150 96.5,96.7" class="fillA"/>
<line x1="24" y1="150" x2="204" y2="150" class="hl thick"/>
<path d="M 85.2 105 A 14 14 0 0 0 109 102.9" class="arc"/>
<text x="12.3" y="157" class="lbl" text-anchor="middle">A</text>
<text x="155.6" y="117.1" class="num small" text-anchor="middle">4</text>
<path d="M 38 150 A 14 14 0 0 0 35.3 141.7" class="thin"/>
<text x="56.3" y="143.9" class="num small" text-anchor="middle">36°</text>
<text x="215.8" y="156.7" class="lbl" text-anchor="middle">C</text>
<text x="53.1" y="118.2" class="num small" text-anchor="middle">3</text>
<path d="M 190 150 A 14 14 0 0 1 191.5 143.8" class="thin"/>
<text x="161.2" y="144.5" class="num small" text-anchor="middle">26°</text>
<text x="92.8" y="89.8" class="lbl" text-anchor="middle">B</text>
<text x="114" y="166.5" class="num small" text-anchor="middle">6</text>
<path d="M 85.2 105 A 14 14 0 0 0 109 102.9" class="arc"/>
<text x="98.8" y="128.1" class="num small" text-anchor="middle">117°</text>
<polygon points="248,150 398,150 302,78" class="fillA"/>
<line x1="248" y1="150" x2="398" y2="150" class="hl thick"/>
<path d="M 293.6 89.2 A 14 14 0 0 0 313.2 86.4" class="arc"/>
<text x="236.7" y="158.5" class="lbl" text-anchor="middle">A</text>
<text x="357.2" y="108.9" class="num small" text-anchor="middle">4</text>
<path d="M 262 150 A 14 14 0 0 0 256.4 138.8" class="thin"/>
<text x="278.4" y="139.3" class="num small" text-anchor="middle">53°</text>
<text x="409.5" y="157.9" class="lbl" text-anchor="middle">C</text>
<text x="265.4" y="111.3" class="num small" text-anchor="middle">3</text>
<path d="M 384 150 A 14 14 0 0 1 386.8 141.6" class="thin"/>
<text x="365.7" y="143.7" class="num small" text-anchor="middle">37°</text>
<text x="298.6" y="71" class="lbl" text-anchor="middle">B</text>
<text x="323" y="166.5" class="num small" text-anchor="middle">5</text>
<path d="M 293.6 89.2 A 14 14 0 0 0 313.2 86.4" class="arc"/>
<text x="305.8" y="109.2" class="num small" text-anchor="middle">90°</text>
<polygon points="446,150 626,150 536,30" class="fillA"/>
<line x1="446" y1="150" x2="626" y2="150" class="hl thick"/>
<path d="M 527.6 41.2 A 14 14 0 0 0 544.4 41.2" class="arc"/>
<text x="435" y="159.4" class="lbl" text-anchor="middle">B</text>
<text x="590.6" y="87.3" class="num small" text-anchor="middle">5</text>
<path d="M 460 150 A 14 14 0 0 0 454.4 138.8" class="thin"/>
<text x="476.4" y="139.3" class="num small" text-anchor="middle">53°</text>
<text x="637" y="159.4" class="lbl" text-anchor="middle">C</text>
<text x="481.4" y="87.3" class="num small" text-anchor="middle">5</text>
<path d="M 612 150 A 14 14 0 0 1 617.6 138.8" class="thin"/>
<text x="595.6" y="139.3" class="num small" text-anchor="middle">53°</text>
<text x="536" y="22.5" class="lbl" text-anchor="middle">A</text>
<text x="536" y="166.5" class="num small" text-anchor="middle">6</text>
<path d="M 527.6 41.2 A 14 14 0 0 0 544.4 41.2" class="arc"/>
<text x="536" y="61.5" class="num small" text-anchor="middle">74°</text>
<text x="114" y="194.5" class="bn" text-anchor="middle">(i)</text>
<text x="323" y="194.5" class="bn" text-anchor="middle">(ii)</text>
<text x="536" y="194.5" class="bn" text-anchor="middle">(iii)</text>
</svg>
:::

| ত্রিভুজ | বাহুর পরিমাপ (সেমি) | কোণের পরিমাপ | বাহুর তুলনা | কোণের তুলনা |
|---|---|---|---|---|
| (i) | $AB=3$, $BC=4$, $CA=6$ | $\angle A\approx36^\circ$, $\angle B\approx117^\circ$, $\angle C\approx26^\circ$ | $CA>BC>AB$ | $\angle B>\angle A>\angle C$ |
| (ii) | $AB=3$, $BC=4$, $CA=5$ | $\angle A\approx53^\circ$, $\angle B=90^\circ$, $\angle C\approx37^\circ$ | $CA>BC>AB$ | $\angle B>\angle A>\angle C$ |
| (iii) | $AB=5$, $BC=6$, $CA=5$ | $\angle A\approx74^\circ$, $\angle B\approx53^\circ$, $\angle C\approx53^\circ$ | $BC>AB=CA$ | $\angle A>\angle B=\angle C$ |

(i)-এর কোণ তিনটির যোগফল $179^\circ$ দেখাচ্ছে, কারণ প্রতিটি মাপ পূর্ণ ডিগ্রিতে নেওয়া হয়েছে। চাঁদায় মাপলে এমন $1^\circ$ এদিক-ওদিক হতেই পারে।

**জোড়ায় জোড়ায় তুলনা, ত্রিভুজ (i):**

- $CA>BC$, আর বিপরীত কোণে $\angle B>\angle A$
- $BC>AB$, আর বিপরীত কোণে $\angle A>\angle C$
- $CA>AB$, আর বিপরীত কোণে $\angle B>\angle C$

**সিদ্ধান্ত:** দুটি বাহুর মধ্যে যেটি বড়, তার বিপরীত কোণটিও বড়। বাহু দুটি সমান হলে বিপরীত কোণ দুটিও সমান।
:::
:::

::: warn পাঠ্যবইয়ের ছাপা মাপ নিয়ে সতর্কতা
পাঠ্যবইয়ের সারণিতে $3$, $4$, $6$ সেমি বাহুর ত্রিভুজের কোণ $60^\circ$, $75^\circ$, $45^\circ$ লেখা আছে। এই মাপের ত্রিভুজ সত্যি আঁকলে কোণগুলো হয় প্রায় $36^\circ$, $117^\circ$, $26^\circ$। তাই তোমার মাপ বইয়ের সঙ্গে না মিললে ভয় পেয়ো না। তবে বইয়ের তুলনা, অর্থাৎ $\angle B>\angle A>\angle C$, ঠিকই আছে।
:::

### উপপাদ্য ২: বড় বাহুর বিপরীত কোণ বড়

::: formula উপপাদ্য ২
কোনো ত্রিভুজের একটি বাহু অন্য একটি বাহুর চেয়ে বড় হলে, বড় বাহুর বিপরীত কোণ ছোট বাহুর বিপরীত কোণের চেয়ে বড় হবে।
:::

**প্রমাণের বুদ্ধি:** সমান বাহু পেলে সমান কোণ পাওয়া যায়, এটুকু আমরা জানি। তাই বড় বাহু $AC$ থেকে ছোট বাহু $AB$-এর সমান অংশ কেটে নিয়ে একটি সমদ্বিবাহু ত্রিভুজ বানাব।

::: fig চিত্র: উপপাদ্য ২, $AD=AB$; কমলা কোণ দুটি সমান, বেগুনি কোণ $\angle ABC$, সবুজ কোণ $\angle ACB$
<svg viewBox="0 0 340 220" width="320" class="anim">
<polygon points="80,30 55,190 300,190" class="fillA"/>
<text x="78" y="20.5" class="lbl" text-anchor="middle">A</text>
<text x="41" y="202.5" class="lbl" text-anchor="middle">B</text>
<text x="314" y="202.5" class="lbl" text-anchor="middle">C</text>
<circle cx="211" cy="125.2" r="2.5" class="dot s1"/>
<text x="221" y="118.7" class="lbl s1" text-anchor="middle">D</text>
<line x1="61.6" y1="109.1" x2="73.4" y2="110.9" class="s1"/>
<line x1="142" y1="82.5" x2="149" y2="72.8" class="s1"/>
<line x1="55" y1="190" x2="211" y2="125.2" pathLength="1" class="draw aux s2"/>
<path d="M 59 164.3 A 26 26 0 0 1 79 180" class="arc s3"/>
<path d="M 193.2 112.3 A 22 22 0 0 0 190.6 133.7" class="arc s3"/>
<path d="M 275.7 172.4 A 30 30 0 0 0 270 190" class="sC thick s4"/>
<path d="M 61.2 150.5 A 40 40 0 0 1 95 190" class="sD s5"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এ $AC>AB$। প্রমাণ করতে হবে যে, $\angle ABC>\angle ACB$।

**অঙ্কন:** $AC$ থেকে $AB$-এর সমান করে $AD$ অংশ কেটে নিই। $B$, $D$ যোগ করি। ($AC>AB$ বলে $D$ বিন্দুটি $AC$ বাহুর ভিতরেই থাকে।)

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$-এ $AB=AD$। $\therefore \angle ADB=\angle ABD$ | সমদ্বিবাহু ত্রিভুজের ভূমি সংলগ্ন কোণদ্বয় সমান |
| ২. $\triangle BDC$-এ বহিঃস্থ $\angle ADB>\angle BCD$। $\therefore \angle ABD>\angle BCD$, অর্থাৎ $\angle ABD>\angle ACB$ | বহিঃস্থ কোণ বিপরীত অন্তঃস্থ প্রতিটি কোণের চেয়ে বড়; আর ধাপ ১ থেকে $\angle ADB=\angle ABD$ |
| ৩. $\angle ABC>\angle ABD$। সুতরাং $\angle ABC>\angle ACB$ **(প্রমাণিত)** | $\angle ABD$ হলো $\angle ABC$-এর একটি অংশ; আর ধাপ ২ |

::: tip প্রমাণটি এক লাইনে মনে রাখো
$$\angle ABC>\angle ABD=\angle ADB>\angle ACB$$
বাঁ দিক থেকে পড়ো: শুরুতে পুরো কোণ ও তার অংশ, মাঝে সমদ্বিবাহু ত্রিভুজ, শেষে বহিঃস্থ কোণ।
:::

::: example উদাহরণ ১০ — বাহু থেকে কোণের ক্রম
$\triangle ABC$-এ $AB=7$ সেমি, $BC=9$ সেমি ও $CA=5$ সেমি। কোণগুলোকে বড় থেকে ছোট ক্রমে সাজাও।

::: sol
বাহুর ক্রম: $BC>AB>CA$, কারণ $9>7>5$।

এবার প্রতিটি বাহুর বিপরীত কোণ বসাই: $BC$-এর বিপরীত $\angle A$, $AB$-এর বিপরীত $\angle C$, $CA$-এর বিপরীত $\angle B$।

বড় বাহুর বিপরীত কোণ বড়, তাই $\angle A>\angle C>\angle B$।

**উত্তর:** $\angle A>\angle C>\angle B$
:::
:::

### উপপাদ্য ৩: বড় কোণের বিপরীত বাহু বড়

উপপাদ্য ২ বাহু থেকে কোণে যায়, উপপাদ্য ৩ উল্টো পথে কোণ থেকে বাহুতে।

::: formula উপপাদ্য ৩
কোনো ত্রিভুজের একটি কোণ অন্য একটি কোণের চেয়ে বড় হলে, বড় কোণের বিপরীত বাহু ছোট কোণের বিপরীত বাহুর চেয়ে বড় হবে।
:::

::: concept একে একে বাদ দিয়ে প্রমাণ
তিনটি বাক্সের একটিতে কলম আছে। দুটি খুলে দেখলে নেই, তাহলে তৃতীয়টি না খুলেও বলা যায় কলম সেখানেই। দুটি বাহু $AC$ ও $AB$ তুলনা করলেও সম্ভাবনা তিনটিই: সমান, ছোট বা বড়। প্রথম দুটি যে অসম্ভব তা দেখাতে পারলে তৃতীয়টিই সত্য।
:::

::: tree $AC$ ও $AB$-এর তুলনায় তিনটি সম্ভাবনা
- **দেওয়া আছে** — $\angle ABC>\angle ACB$
  - **$AC=AB$ হলে** — $\angle ABC=\angle ACB$ হতো; শর্তের বিরোধী, বাদ
  - **$AC<AB$ হলে** — $\angle ABC<\angle ACB$ হতো; শর্তের বিরোধী, বাদ
  - **$AC>AB$** — একমাত্র এটিই বাকি থাকে
:::

::: fig চিত্র: উপপাদ্য ৩, বড় $\angle ABC$-এর বিপরীতে বড় বাহু $AC$ (কমলা)
<svg viewBox="0 0 340 205" width="300" class="anim">
<polygon points="110,35 45,170 300,170" class="fillA"/>
<text x="108" y="24.5" class="lbl" text-anchor="middle">A</text>
<text x="31" y="180.5" class="lbl" text-anchor="middle">B</text>
<text x="314" y="180.5" class="lbl" text-anchor="middle">C</text>
<path d="M 55.4 148.4 A 24 24 0 0 1 69 170" class="arc thick s1"/>
<path d="M 272.3 150.3 A 34 34 0 0 0 266 170" class="sC thick s1"/>
<line x1="110" y1="35" x2="300" y2="170" pathLength="1" class="draw hl thick s2"/>
<line x1="110" y1="35" x2="45" y2="170" pathLength="1" class="draw sC thick s2"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এ $\angle ABC>\angle ACB$। প্রমাণ করতে হবে যে, $AC>AB$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AC$ যদি $AB$-এর চেয়ে বড় না হয়, তবে (i) $AC=AB$ অথবা (ii) $AC<AB$ হবে | দুটি দৈর্ঘ্যের তুলনায় সম্ভাবনা তিনটিই |
| ২. (i) $AC=AB$ হলে $\angle ABC=\angle ACB$ হয়। কিন্তু দেওয়া আছে $\angle ABC>\angle ACB$। তাই $AC\neq AB$ | সমদ্বিবাহু ত্রিভুজের ভূমি সংলগ্ন কোণদ্বয় সমান; ফল প্রদত্ত শর্তের বিরোধী |
| ৩. (ii) $AC<AB$ হলে $\angle ABC<\angle ACB$ হয়। এটিও শর্তের বিরোধী। তাই $AC$ বাহু $AB$-এর চেয়ে ছোট নয় | ছোট বাহুর বিপরীত কোণ ছোট (উপপাদ্য ২) |
| ৪. $\therefore AC>AB$ **(প্রমাণিত)** | (i) ও (ii) দুটিই অসম্ভব |

::: compare উপপাদ্য ২ ও ৩ পাশাপাশি
| বিষয় | উপপাদ্য ২ | উপপাদ্য ৩ |
|---|---|---|
| কী জানা আছে | $AC>AB$ (বাহু) | $\angle ABC>\angle ACB$ (কোণ) |
| কী পাওয়া যায় | $\angle ABC>\angle ACB$ (কোণ) | $AC>AB$ (বাহু) |
| প্রমাণের কৌশল | $AD=AB$ কেটে $B$, $D$ যোগ | অন্য দুটি সম্ভাবনা বাদ |
| কখন ব্যবহার করবে | কোণ তুলনা করতে হলে | বাহু তুলনা করতে হলে |
:::

::: example উদাহরণ ১১ — কোণ থেকে বাহুর ক্রম
$\triangle ABC$-এ $\angle A=50^\circ$ ও $\angle B=70^\circ$। কোন বাহু সবচেয়ে বড় আর কোনটি সবচেয়ে ছোট?

::: sol
আগে তৃতীয় কোণটি বের করি:

$$\angle C=180^\circ-(50^\circ+70^\circ)=60^\circ$$

কোণের ক্রম: $\angle B>\angle C>\angle A$, কারণ $70^\circ>60^\circ>50^\circ$।

বিপরীত বাহু বসালে: $CA>AB>BC$।

**উত্তর:** সবচেয়ে বড় বাহু $CA$, সবচেয়ে ছোট বাহু $BC$।
:::
:::

::: warn দুটি প্রচলিত ভুল
- বাহুর **পাশের** কোণ নয়, **বিপরীত** কোণ তুলনা করবে। $AB$-এর জন্য $\angle A$ বা $\angle B$ নয়, $\angle C$।
- বাহু দ্বিগুণ হলেই কোণ দ্বিগুণ হয় না। উপরের (i) নম্বর ত্রিভুজে $CA=6$ সেমি, $AB=3$ সেমির দ্বিগুণ; কিন্তু কোণ $117^\circ$ ও $26^\circ$, দ্বিগুণের অনেক বেশি। উপপাদ্য দুটি শুধু কোনটি বড় তা বলে, কত গুণ তা বলে না।
:::
