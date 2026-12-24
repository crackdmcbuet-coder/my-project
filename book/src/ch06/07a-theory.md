## ৬.৫ ত্রিভুজ ও তার কোণ

### ত্রিভুজ (Triangle) ও তার অংশগুলো

::: concept তিনটি কাঠি দিয়ে ভাবো
তিনটি কাঠির মাথায় মাথায় জোড়া লাগিয়ে একটি বন্ধ আকৃতি বানাও। প্রতিটি কাঠি একটি **বাহু**, প্রতিটি জোড়া একটি **শীর্ষবিন্দু**, আর প্রতিটি জোড়ায় দুই কাঠির ফাঁকটুকু একটি **কোণ**। কাঠি তিনটি, তাই জোড়াও তিনটি, কোণও তিনটি।
:::

::: formula ত্রিভুজ
তিনটি রেখাংশ দিয়ে আবদ্ধ চিত্রকে **ত্রিভুজ** বলে। রেখাংশ তিনটি তার **বাহু**, আর যেকোনো দুই বাহুর সাধারণ বিন্দু তার **শীর্ষবিন্দু**। $A$, $B$, $C$ শীর্ষবিন্দু হলে ত্রিভুজটিকে লেখা হয় $\triangle ABC$।
:::

::: fig চিত্র: $\triangle ABC$-এর বাহু, শীর্ষবিন্দু, কোণ ও ক্ষেত্র
<svg viewBox="0 0 340 225" width="310" class="anim">
<polygon points="130,35 50,180 290,180" class="fillA s5"/>
<line x1="50" y1="180" x2="290" y2="180" pathLength="1" class="draw s1"/>
<line x1="290" y1="180" x2="130" y2="35" pathLength="1" class="draw s1"/>
<line x1="130" y1="35" x2="50" y2="180" pathLength="1" class="draw s1"/>
<circle cx="130" cy="35" r="2.5" class="dot s2"/>
<circle cx="50" cy="180" r="2.5" class="dot s2"/>
<circle cx="290" cy="180" r="2.5" class="dot s2"/>
<text x="130" y="24" class="lbl s2" text-anchor="middle">A</text>
<text x="38" y="192" class="lbl s2" text-anchor="middle">B</text>
<text x="303" y="192" class="lbl s2" text-anchor="middle">C</text>
<path d="M 118.4 56 A 24 24 0 0 0 147.8 51.1" class="arc s3"/>
<path d="M 61.6 159 A 24 24 0 0 1 74 180" class="arc s3"/>
<path d="M 267.8 159.9 A 30 30 0 0 0 260 180" class="arc s3"/>
<text x="150" y="202" class="bn s4" text-anchor="middle">বাহু BC</text>
<text x="228" y="98" class="bn s4" text-anchor="start">বাহু CA</text>
<text x="78" y="104" class="bn s4" text-anchor="end">বাহু AB</text>
<text x="158" y="140" class="bn tA s5" text-anchor="middle">ত্রিভুজক্ষেত্র</text>
</svg>
:::

::: compare $\triangle ABC$-এর তিন জোড়া বাহু ও কোণ
| শীর্ষবিন্দু | সেখানকার কোণ | কোণটির বিপরীত বাহু |
|---|---|---|
| $A$ | $\angle BAC$ (বা $\angle CAB$) | $BC$ |
| $B$ | $\angle ABC$ | $CA$ |
| $C$ | $\angle ACB$ (বা $\angle BCA$) | $AB$ |
:::

::: tip কোণের নাম পড়ার কৌশল
তিন অক্ষরের **মাঝের অক্ষরটিই শীর্ষবিন্দু**। যে বাহুর নামে সেই অক্ষর নেই, সেটিই কোণটির বিপরীত বাহু। যেমন $\angle ABC$-এর শীর্ষ $B$, তাই বিপরীত বাহু $CA$।
:::

### পরিসীমা, ত্রিভুজক্ষেত্র, মধ্যমা ও উচ্চতা

::: cards ত্রিভুজের চারটি দরকারি শব্দ
- **পরিসীমা**
  তিন বাহুর দৈর্ঘ্যের যোগফল: $AB+BC+CA$। এটি একটি দৈর্ঘ্য।
- **ত্রিভুজক্ষেত্র**
  তিন বাহু দিয়ে ঘেরা সমতলের অংশ। এর মাপ হলো ক্ষেত্রফল।
- **মধ্যমা (median)**
  শীর্ষবিন্দু থেকে বিপরীত বাহুর *মধ্যবিন্দু* পর্যন্ত আঁকা রেখাংশ।
- **উচ্চতা (height)**
  শীর্ষবিন্দু থেকে বিপরীত বাহুর *লম্ব-দূরত্ব*।
:::

::: fig চিত্র: মধ্যমা ও উচ্চতা; স্থূলকোণী ত্রিভুজে উচ্চতার পাদবিন্দু ত্রিভুজের বাইরে পড়তে পারে
<svg viewBox="0 0 585 218" width="540" class="anim">
<polygon points="75,40 25,160 165,160" class="fillA"/>
<line x1="75" y1="40" x2="95" y2="160" pathLength="1" class="draw s1 hl"/>
<circle cx="95" cy="160" r="2.5" class="dot s1"/>
<line x1="60" y1="155" x2="60" y2="165" class="s1"/>
<line x1="130" y1="155" x2="130" y2="165" class="s1"/>
<text x="75" y="29" class="lbl" text-anchor="middle">A</text>
<text x="14" y="172" class="lbl" text-anchor="middle">B</text>
<text x="177" y="172" class="lbl" text-anchor="middle">C</text>
<text x="95" y="177" class="lbl s1" text-anchor="middle">D</text>
<text x="95" y="205" class="bn tB s1" text-anchor="middle">AD মধ্যমা</text>
<polygon points="270,40 220,160 360,160" class="fillA"/>
<line x1="270" y1="40" x2="270" y2="160" pathLength="1" class="draw s2 aux"/>
<path d="M 270 149 L 281 149 L 281 160" class="thin s2"/>
<text x="270" y="29" class="lbl" text-anchor="middle">A</text>
<text x="209" y="172" class="lbl" text-anchor="middle">B</text>
<text x="372" y="172" class="lbl" text-anchor="middle">C</text>
<text x="270" y="177" class="lbl s2" text-anchor="middle">E</text>
<text x="290" y="205" class="bn tA s2" text-anchor="middle">AE উচ্চতা</text>
<polygon points="545,40 415,160 495,160" class="fillA"/>
<line x1="495" y1="160" x2="557" y2="160" class="dash s3"/>
<line x1="545" y1="40" x2="545" y2="160" pathLength="1" class="draw s3 aux"/>
<path d="M 545 149 L 534 149 L 534 160" class="thin s3"/>
<text x="545" y="29" class="lbl" text-anchor="middle">A</text>
<text x="406" y="172" class="lbl" text-anchor="middle">B</text>
<text x="495" y="177" class="lbl" text-anchor="middle">C</text>
<text x="545" y="177" class="lbl s3" text-anchor="middle">E</text>
<text x="485" y="205" class="bn tA s3" text-anchor="middle">E বর্ধিত BC-এর ওপর</text>
</svg>
:::

তিনটি শীর্ষবিন্দু থেকে তিনটি মধ্যমা আঁকা যায়; তেমনি উচ্চতাও তিনটি। কোন শীর্ষ থেকে (অর্থাৎ কোন বাহুকে ভূমি ধরে) উচ্চতা মাপছ, তা বলে দিতে হয়।

::: warn মধ্যমা আর উচ্চতা এক নয়
মধ্যমা বিপরীত বাহুকে **সমান দুই ভাগ** করে, কিন্তু লম্ব না-ও হতে পারে। উচ্চতা বিপরীত বাহুর (বা তার বর্ধিতাংশের) ওপর **লম্ব**, কিন্তু সমান ভাগ না-ও করতে পারে। প্রশ্নে "মধ্যমা" থাকলে শুধু $BD=CD$ লিখবে, $AD\perp BC$ ধরে নেবে না।
:::

::: example অতিরিক্ত উদাহরণ: পরিসীমা ও মধ্যমা
$\triangle ABC$-এর $AB=6$ সেমি, $BC=9$ সেমি, $CA=7$ সেমি। $AD$ মধ্যমা। ত্রিভুজটির পরিসীমা এবং $BD$ নির্ণয় করো।

::: sol
পরিসীমা $=AB+BC+CA=6+9+7=22$ সেমি।

$AD$ মধ্যমা, তাই $D$ হলো $BC$-এর মধ্যবিন্দু। $\therefore BD=\dfrac{BC}{2}=\dfrac{9}{2}=4.5$ সেমি।

**উত্তর:** পরিসীমা $22$ সেমি, $BD=4.5$ সেমি
:::
:::

### ত্রিভুজের প্রকারভেদ

একটি ত্রিভুজকে দুইভাবে ভাগ করা যায়: **বাহুর দৈর্ঘ্য** দেখে, অথবা **কোণের মাপ** দেখে। দুই ভাগেই তিনটি করে প্রকার।

::: tree ত্রিভুজের শ্রেণিবিন্যাস
- **ত্রিভুজ**
  - **বাহুভেদে**
    - **সমবাহু** — তিন বাহুই সমান
    - **সমদ্বিবাহু** — দুই বাহু সমান, তৃতীয়টি অসমান
    - **বিষমবাহু** — কোনো দুই বাহু সমান নয়
  - **কোণভেদে**
    - **সূক্ষ্মকোণী** — তিন কোণই $90^\circ$-এর ছোট
    - **সমকোণী** — একটি কোণ $90^\circ$
    - **স্থূলকোণী** — একটি কোণ $90^\circ$-এর বড়
:::

#### বাহুভেদে

::: fig চিত্র: বাহুভেদে তিন প্রকার (একই সংখ্যক দাগ মানে সমান বাহু)
<svg viewBox="0 0 585 222" width="540">
<polygon points="95,54.7 40,150 150,150" class="fillA"/>
<line x1="71.8" y1="104.9" x2="63.2" y2="99.9" class=""/>
<line x1="95" y1="145" x2="95" y2="155" class=""/>
<line x1="118.2" y1="104.9" x2="126.8" y2="99.9" class=""/>
<text x="95" y="44.7" class="lbl" text-anchor="middle">A</text>
<text x="29" y="162" class="lbl" text-anchor="middle">B</text>
<text x="161" y="162" class="lbl" text-anchor="middle">C</text>
<text x="95" y="190" class="bn tA b" text-anchor="middle">সমবাহু</text>
<text x="95" y="210" class="num" text-anchor="middle">AB = BC = CA</text>
<polygon points="280,35 240,150 320,150" class="fillB"/>
<line x1="264.7" y1="94.1" x2="255.3" y2="90.9" class=""/>
<line x1="295.3" y1="94.1" x2="304.7" y2="90.9" class=""/>
<text x="280" y="25" class="lbl" text-anchor="middle">A</text>
<text x="229" y="162" class="lbl" text-anchor="middle">B</text>
<text x="331" y="162" class="lbl" text-anchor="middle">C</text>
<text x="280" y="190" class="bn tB b" text-anchor="middle">সমদ্বিবাহু</text>
<text x="280" y="210" class="num" text-anchor="middle">AB = AC ≠ BC</text>
<polygon points="440,60 395,150 550,150" class="fillC"/>
<line x1="422" y1="107.2" x2="413" y2="102.8" class=""/>
<line x1="470" y1="145" x2="470" y2="155" class=""/>
<line x1="475" y1="145" x2="475" y2="155" class=""/>
<line x1="495.7" y1="112" x2="502" y2="104.3" class=""/>
<line x1="491.8" y1="108.9" x2="498.2" y2="101.1" class=""/>
<line x1="488" y1="105.7" x2="494.3" y2="98" class=""/>
<text x="440" y="50" class="lbl" text-anchor="middle">A</text>
<text x="384" y="162" class="lbl" text-anchor="middle">B</text>
<text x="561" y="162" class="lbl" text-anchor="middle">C</text>
<text x="472" y="190" class="bn tC b" text-anchor="middle">বিষমবাহু</text>
<text x="472" y="210" class="bn" text-anchor="middle">তিন বাহু অসমান</text>
</svg>
:::

::: formula বাহুভেদে সংজ্ঞা
- **সমবাহু (Equilateral):** তিনটি বাহু সমান; $AB=BC=CA$।
- **সমদ্বিবাহু (Isosceles):** দুটি বাহু সমান, তৃতীয়টি তাদের সমান নয়; $AB=AC\neq BC$।
- **বিষমবাহু (Scalene):** তিনটি বাহুই পরস্পর অসমান; $AB\neq BC$, $BC\neq CA$, $CA\neq AB$।
:::

#### কোণভেদে

::: fig চিত্র: কোণভেদে তিন প্রকার
<svg viewBox="0 0 585 222" width="540">
<polygon points="95,45 38,150 148,150" class="fillA"/>
<path d="M 85.5 62.6 A 20 20 0 0 0 104 62.9" class="arc"/>
<path d="M 47.5 132.4 A 20 20 0 0 1 58 150" class="arc"/>
<path d="M 139 132.1 A 20 20 0 0 0 128 150" class="arc"/>
<text x="95" y="35" class="lbl" text-anchor="middle">A</text>
<text x="27" y="162" class="lbl" text-anchor="middle">B</text>
<text x="159" y="162" class="lbl" text-anchor="middle">C</text>
<text x="95" y="190" class="bn tA b" text-anchor="middle">সূক্ষ্মকোণী</text>
<text x="95" y="210" class="bn small" text-anchor="middle">তিন কোণই 90°-এর ছোট</text>
<polygon points="325,45 225,150 325,150" class="fillC"/>
<path d="M 325 137 L 312 137 L 312 150" class="hl"/>
<text x="325" y="35" class="lbl" text-anchor="middle">D</text>
<text x="214" y="162" class="lbl" text-anchor="middle">E</text>
<text x="337" y="162" class="lbl" text-anchor="middle">F</text>
<text x="280" y="190" class="bn tC b" text-anchor="middle">সমকোণী</text>
<text x="280" y="210" class="num small" text-anchor="middle">∠DFE = 90°</text>
<polygon points="560,60 395,150 487,150" class="fillB"/>
<path d="M 498.3 136 A 18 18 0 0 0 469 150" class="arc"/>
<text x="568" y="51" class="lbl" text-anchor="middle">G</text>
<text x="384" y="162" class="lbl" text-anchor="middle">H</text>
<text x="492" y="166" class="lbl" text-anchor="middle">K</text>
<text x="472" y="190" class="bn tB b" text-anchor="middle">স্থূলকোণী</text>
<text x="472" y="210" class="num small" text-anchor="middle">∠GKH &gt; 90°</text>
</svg>
:::

::: formula কোণভেদে সংজ্ঞা
- **সূক্ষ্মকোণী (Acute):** প্রত্যেকটি কোণ সূক্ষ্মকোণ। চিত্রে $\angle BAC$, $\angle ABC$, $\angle BCA$ প্রত্যেকে $90^\circ$ অপেক্ষা কম।
- **সমকোণী (Right):** একটি কোণ সমকোণ। চিত্রে $\angle DFE=90^\circ$; অপর দুটি $\angle DEF$ ও $\angle EDF$ সূক্ষ্মকোণ।
- **স্থূলকোণী (Obtuse):** একটি কোণ স্থূলকোণ। চিত্রে $\angle GKH>90^\circ$; অপর দুটি $\angle GHK$ ও $\angle HGK$ সূক্ষ্মকোণ।
:::

::: warn একটি সূক্ষ্মকোণ দেখেই "সূক্ষ্মকোণী" বলবে না
সব ত্রিভুজেই অন্তত দুটি সূক্ষ্মকোণ থাকে। সূক্ষ্মকোণী বলতে হলে **তিনটি** কোণই সূক্ষ্মকোণ হতে হবে। সহজ উপায়: সবচেয়ে বড় কোণটি দেখো, সেটিই ত্রিভুজের প্রকার ঠিক করে।
:::

দুই রকম নাম একসঙ্গেও বসতে পারে। নিচের ছকে প্রতিটি সম্ভাব্য জোড়ার একটি করে উদাহরণ (বাহুর মাপ একই এককে):

::: compare বাহুভেদ ও কোণভেদ একসঙ্গে
| প্রকার | সূক্ষ্মকোণী | সমকোণী | স্থূলকোণী |
|---|---|---|---|
| সমবাহু | $5,\,5,\,5$ | অসম্ভব | অসম্ভব |
| সমদ্বিবাহু | $5,\,5,\,6$ | $1,\,1,\,\sqrt2$ | $5,\,5,\,8$ |
| বিষমবাহু | $4,\,5,\,6$ | $3,\,4,\,5$ | $4,\,5,\,8$ |
:::

::: example অতিরিক্ত উদাহরণ: প্রকার চেনা
প্রতিটি ত্রিভুজের প্রকার বলো।

(ক) বাহু $7$ সেমি, $4$ সেমি, $7$ সেমি

(খ) বাহু $6$ সেমি, $8$ সেমি, $9$ সেমি

(গ) কোণ $35^\circ$, $110^\circ$, $35^\circ$

(ঘ) কোণ $50^\circ$, $60^\circ$, $70^\circ$

::: sol
**(ক)** ঠিক দুটি বাহু সমান ($7=7\neq 4$), তাই সমদ্বিবাহু।

**(খ)** $6$, $8$, $9$ পরস্পর অসমান, তাই বিষমবাহু।

**(গ)** সবচেয়ে বড় কোণ $110^\circ>90^\circ$, তাই স্থূলকোণী।

**(ঘ)** সবচেয়ে বড় কোণ $70^\circ<90^\circ$, তাই তিনটিই সূক্ষ্মকোণ; ত্রিভুজটি সূক্ষ্মকোণী।

**উত্তর:** (ক) সমদ্বিবাহু (খ) বিষমবাহু (গ) স্থূলকোণী (ঘ) সূক্ষ্মকোণী
:::
:::
