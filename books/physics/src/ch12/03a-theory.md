## ১২.৩ তড়িৎ চুম্বকীয় আবেশ ও জেনারেটর

এতক্ষণ দেখেছ, তারে বিদ্যুৎ চালালে চারপাশে চৌম্বক ক্ষেত্র তৈরি হয়, আর সেই ক্ষেত্রের বল দিয়ে মোটর ঘোরে। এবার প্রশ্নটি উল্টো দিক থেকে করি: **চৌম্বক ক্ষেত্র দিয়ে কি বিদ্যুৎ তৈরি করা যায়?** যায়। পাঠ্যবই একে চুম্বক ও চৌম্বক ক্ষেত্রের সবচেয়ে বড় অবদান বলেছে, কারণ বিদ্যুৎ জেনারেটর এভাবেই বিদ্যুৎ তৈরি করে।

::: fig চিত্র: বিদ্যুৎ ও চুম্বকের দুই দিকের সম্পর্ক
<svg viewBox="0 0 520 170" width="520" class="anim">
<rect x="20" y="55" width="140" height="60" rx="8" class="fillA sA"/>
<text x="90" y="90" class="bn b tA" text-anchor="middle">বিদ্যুৎপ্রবাহ</text>
<rect x="360" y="55" width="140" height="60" rx="8" class="fillR sR"/>
<text x="430" y="90" class="bn b tR" text-anchor="middle">চৌম্বক ক্ষেত্র</text>
<g class="s1">
<path d="M150 52 C200 16 320 16 370 52" class="sA thick arrow"/>
<text x="260" y="16" class="bn small" text-anchor="middle">আগে পড়েছ: প্রবাহ চললেই</text>
<text x="260" y="44" class="bn small" text-anchor="middle">চৌম্বক ক্ষেত্র তৈরি হয়</text>
</g>
<g class="s2">
<path d="M370 118 C320 154 200 154 150 118" class="sR thick arrow"/>
<text x="260" y="136" class="bn small" text-anchor="middle">এবার: ক্ষেত্র</text>
<text x="260" y="165" class="bn small" text-anchor="middle"><tspan font-weight="700">বদলালে</tspan> বিদ্যুৎ তৈরি হয়</text>
</g>
</svg>
:::

### তড়িৎ চুম্বকীয় আবেশের মূল কথা

::: concept মোবাইলের ব্যালেন্সের মেসেজ
ধরো, মোবাইলের ব্যালেন্স **বদলালে** তবেই তোমার কাছে মেসেজ আসে। টাকা ঢুকলে এক রকম মেসেজ, টাকা কাটলে উল্টো রকম মেসেজ। কিন্তু ব্যালেন্স যত বড়ই হোক, সেটি না বদলালে কোনো মেসেজ আসে না।

কয়েলও ঠিক এমন। এখানে *ব্যালেন্স* হলো কয়েলের ভেতরের চৌম্বক ক্ষেত্র, আর *মেসেজ* হলো বিদ্যুৎপ্রবাহ। ক্ষেত্র বাড়লে প্রবাহ এক দিকে, কমলে উল্টো দিকে; ক্ষেত্র একই থাকলে কোনো প্রবাহ নেই।
:::

পরিবাহী তারের একটি লুপ নাও। লুপের ভেতরের চৌম্বক ক্ষেত্র যেকোনোভাবে বদলালে লুপে একটি **তড়িচ্চালক শক্তি** (Electromotive Force, সংক্ষেপে EMF) তৈরি হয়। ব্যাটারির তড়িচ্চালক শক্তি যেমন বর্তনীতে প্রবাহ চালায়, এটিও তেমনি লুপের ভেতর দিয়ে বিদ্যুৎ প্রবাহিত করতে পারে। তফাত হলো, এখানে কোনো ব্যাটারি নেই।

::: formula তড়িৎ চুম্বকীয় আবেশ (Electromagnetic Induction)
তারের কুণ্ডলীর ভেতর চৌম্বক ক্ষেত্রের **পরিবর্তন করার সময়** কুণ্ডলীতে ভোল্টেজ ও বিদ্যুৎপ্রবাহ সৃষ্টি হওয়াকে **তড়িৎ চুম্বকীয় আবেশ** বলে।
:::

::: fig চিত্র: কারণ থেকে ফল, কোনটির পরে কোনটি ঘটে
<svg viewBox="0 0 540 112" width="540" class="anim">
<g class="s1">
<rect x="6" y="26" width="150" height="62" rx="8" class="fillY sN"/>
<text x="81" y="52" class="bn b " text-anchor="middle">চৌম্বক ক্ষেত্র</text>
<text x="81" y="73" class="bn small" text-anchor="middle">কয়েলের ভেতর বদলায়</text>
</g>
<g class="s2">
<line x1="158" y1="57" x2="190" y2="57" class="thick arrow"/>
</g>
<g class="s2">
<rect x="194" y="26" width="150" height="62" rx="8" class="fillB sB"/>
<text x="269" y="52" class="bn b tB" text-anchor="middle">আবিষ্ট ভোল্টেজ</text>
<text x="269" y="73" class="bn small" text-anchor="middle">কয়েলে তৈরি হয়</text>
</g>
<g class="s3">
<line x1="346" y1="57" x2="378" y2="57" class="thick arrow"/>
</g>
<g class="s3">
<rect x="382" y="26" width="152" height="62" rx="8" class="fillC sC"/>
<text x="458" y="52" class="bn b tC" text-anchor="middle">আবিষ্ট বিদ্যুৎপ্রবাহ</text>
<text x="458" y="73" class="bn small" text-anchor="middle">বর্তনী সম্পূর্ণ থাকলে</text>
</g>
</svg>
:::

::: cards আবেশে যা যা তৈরি হয়
- **আবিষ্ট ভোল্টেজ**
  চৌম্বক ক্ষেত্রের পরিবর্তনের জন্য কুণ্ডলীতে যে ভোল্টেজ তৈরি হয়। এর আরেক নাম আবিষ্ট তড়িচ্চালক শক্তি। একক ভোল্ট ($\mathrm{V}$)।
- **আবিষ্ট বিদ্যুৎপ্রবাহ**
  আবিষ্ট ভোল্টেজের কারণে কুণ্ডলীর ভেতর দিয়ে যে বিদ্যুৎ প্রবাহিত হয়। একক অ্যাম্পিয়ার ($\mathrm{A}$)।
:::

::: warn আবিষ্কারকের নাম নিয়ে বিভ্রান্তি
পাঠ্যবইয়ের এই পৃষ্ঠায় (পৃ. ৩৩৮) প্রথম প্রদর্শক হিসেবে বিজ্ঞানী **ওয়েরস্টেডের** নাম আছে। কিন্তু একই বইয়ের প্রথম অধ্যায়ে বলা হয়েছে, $1820$ সালে অরস্টেড (একই বিজ্ঞানী, বানান আলাদা) দেখান বিদ্যুৎপ্রবাহ দিয়ে চুম্বক তৈরি হয়; আর $1831$ সালে **ফ্যারাডে ও হেনরি** দেখান চৌম্বক ক্ষেত্রের পরিবর্তন থেকে বিদ্যুৎ তৈরি হয়। বিজ্ঞানের ইতিহাসে দ্বিতীয় তথ্যটিই স্বীকৃত।
:::

### পরীক্ষা ১: কয়েলের ভেতর চুম্বক ঢোকানো ও বের করা

পাঠ্যবইয়ের চিত্র ১২.১২-তে একটি কয়েলের দুই মাথা অ্যামিটারে লাগানো। বর্তনীতে কোনো ব্যাটারি নেই, তাই কাঁটা নড়লে বুঝতে হবে বিদ্যুৎ তৈরি হয়েছে কয়েলেই।

::: fig চিত্র: চুম্বক ঢোকানোর সময় সলিনয়েডে বিদ্যুৎপ্রবাহ (পাঠ্যবইয়ের চিত্র ১২.১২ অবলম্বনে; ওয়েব সংস্করণে চুম্বক ও কাঁটা নড়ে)
<svg viewBox="0 0 520 262" width="520">
<path d="M210 53 A8 42 0 0 0 210 137" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M221.2 53 A8 42 0 0 0 221.2 137" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M232.5 53 A8 42 0 0 0 232.5 137" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M243.8 53 A8 42 0 0 0 243.8 137" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M255 53 A8 42 0 0 0 255 137" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M266.2 53 A8 42 0 0 0 266.2 137" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M277.5 53 A8 42 0 0 0 277.5 137" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M288.8 53 A8 42 0 0 0 288.8 137" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M300 53 A8 42 0 0 0 300 137" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<g transform="translate(0 0)"><animateTransform attributeName="transform" type="translate" values="-55 0;-55 0;65 0;65 0;-55 0;-55 0" keyTimes="0;.1;.3;.5;.7;1" dur="7s" repeatCount="indefinite"/>
<rect x="115" y="83" width="60.0" height="24" class="fillBlue"/>
<rect x="175.0" y="83" width="60.0" height="24" class="fillRed"/>
<text x="141.4" y="100" class="num b tW" text-anchor="middle">S</text>
<text x="208.6" y="100" class="num b tW" text-anchor="middle">N</text>
</g>
<path d="M210 53 A8 42 0 0 1 210 137" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M221.2 53 A8 42 0 0 1 221.2 137" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M232.5 53 A8 42 0 0 1 232.5 137" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M243.8 53 A8 42 0 0 1 243.8 137" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M255 53 A8 42 0 0 1 255 137" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M266.2 53 A8 42 0 0 1 266.2 137" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M277.5 53 A8 42 0 0 1 277.5 137" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M288.8 53 A8 42 0 0 1 288.8 137" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M300 53 A8 42 0 0 1 300 137" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M300 137 V215 H385 V200" class="sN"/>
<path d="M210 137 V238 H465 V200" class="sN"/>
<rect x="370" y="132" width="110" height="68" rx="6" class="fillN sN"/>
<path d="M425 192 L389 166.8 A44 44 0 0 1 461 166.8 Z" class="fillY thin"/>
<line x1="396.7" y1="168.2" x2="391.3" y2="163.7" class="thin"/>
<line x1="409.4" y1="158.5" x2="406.4" y2="152.1" class="thin"/>
<line x1="425" y1="155" x2="425" y2="148" class="thin"/>
<line x1="440.6" y1="158.5" x2="443.6" y2="152.1" class="thin"/>
<line x1="453.3" y1="168.2" x2="458.7" y2="163.7" class="thin"/>
<text x="425" y="146" class="num small" text-anchor="middle">0</text>
<g transform="rotate(-35 425 192)"><animateTransform attributeName="transform" type="rotate" values="0 425 192;0 425 192;-35 425 192;-35 425 192;0 425 192;0 425 192;35 425 192;35 425 192;0 425 192;0 425 192" keyTimes="0;0.1;0.14;0.27;0.31;0.5;0.54;0.67;0.71;1" dur="7s" repeatCount="indefinite"/><line x1="425" y1="192" x2="425" y2="152" class="sR thick"/></g>
<circle cx="425" cy="192" r="4.5" class="dot"/>
<line x1="50" y1="140" x2="150" y2="140" class="hl thick arrow2"/>
<text x="100" y="162" class="bn small tB" text-anchor="middle">ঢোকানো / বের করা</text>
<text x="255" y="20" class="bn" text-anchor="middle">সলিনয়েড (কয়েল)</text>
<line x1="255" y1="26" x2="255" y2="53" class="lead"/>
<text x="100" y="40" class="bn" text-anchor="middle">দণ্ড চুম্বক</text>
<line x1="105" y1="46" x2="135" y2="83" class="lead"/>
<text x="425" y="122" class="bn" text-anchor="middle">অ্যামিটার</text>
<text x="340" y="256" class="bn small" text-anchor="start">পরিবাহী তার</text>
<line x1="336" y1="250" x2="322" y2="238" class="lead"/>
</svg>
:::

::: task পরীক্ষা: চুম্বক দিয়ে বিদ্যুৎ তৈরি (পাঠ্যবই পৃষ্ঠা ৩৩৮)
**যা লাগবে:** অন্তরিত তারের কয়েল, দণ্ড চুম্বক, শূন্যের দুই দিকেই কাঁটা যেতে পারে এমন অ্যামিটার।

**যা করবে:**

1. কয়েলের দুই মাথা অ্যামিটারের সঙ্গে লাগাও।
2. চুম্বকের N মেরু সামনে রেখে কয়েলের ভেতর ঢোকাও, কাঁটা লক্ষ করো।
3. চুম্বকটি ভেতরে স্থির রাখো।
4. এবার টেনে বের করে আনো।
5. চুম্বক ঘুরিয়ে S মেরু সামনে রেখে সব আবার করো।

**যা দেখবে:**

| চুম্বক কী করছে | কয়েলের ভেতরের ক্ষেত্র | N মেরু সামনে | S মেরু সামনে |
|:---|---|---|---|
| ঢুকছে | বাড়ছে | ক্ষণিকের জন্য এক দিকে (ধরো বামে) | ক্ষণিকের জন্য উল্টো দিকে (ডানে) |
| ভেতরে স্থির | বদলাচ্ছে না | শূন্যে | শূন্যে |
| বের হচ্ছে | কমছে | ক্ষণিকের জন্য ডানে | ক্ষণিকের জন্য বামে |

**সিদ্ধান্ত:** কয়েলের ভেতরের চৌম্বক ক্ষেত্র *বদলানোর সময়টুকুতেই* প্রবাহ তৈরি হয়। ক্ষেত্রের পরিবর্তন উল্টো হলে, অথবা চুম্বকের মেরু বদলালে, প্রবাহের দিকও উল্টে যায়।
:::

**প্রথম ছবির অংশগুলো কোনটি কী করে:**

| অংশ | কাজ |
|:---|:---|
| **সলিনয়েড (কয়েল)** | এর ভেতরের চৌম্বক ক্ষেত্র বদলালে এতেই ভোল্টেজ ও প্রবাহ তৈরি হয় |
| **দণ্ড চুম্বক** | চৌম্বক ক্ষেত্রের উৎস; নাড়ালে কয়েলের ভেতরের ক্ষেত্র বাড়ে বা কমে |
| **অ্যামিটার** | কাঁটার নড়া দেখে প্রবাহ আছে কি না এবং কোন দিকে, তা বোঝা যায় |
| **পরিবাহী তার** | কয়েল ও অ্যামিটার জুড়ে বর্তনী সম্পূর্ণ করে |

::: fig চিত্র: একই চুম্বকের তিন অবস্থায় অ্যামিটারের কাঁটা (লাল তীর = তারে প্রবাহের দিক)
<svg viewBox="0 0 540 294" width="540" class="anim">
<g class="s1">
<rect x="4" y="4" width="172" height="286" rx="10" class="fillGray nostroke" style="opacity:.45"/>
<text x="90" y="28" class="bn b tA" text-anchor="middle">১. ঢুকছে</text>
<path d="M85 50 A8 30 0 0 0 85 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M95 50 A8 30 0 0 0 95 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M105 50 A8 30 0 0 0 105 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M115 50 A8 30 0 0 0 115 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M125 50 A8 30 0 0 0 125 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M135 50 A8 30 0 0 0 135 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M145 50 A8 30 0 0 0 145 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<rect x="18" y="71" width="40.0" height="18" class="fillBlue"/>
<rect x="58.0" y="71" width="40.0" height="18" class="fillRed"/>
<text x="35.6" y="85" class="num b tW" text-anchor="middle">S</text>
<text x="80.4" y="85" class="num b tW" text-anchor="middle">N</text>
<path d="M85 50 A8 30 0 0 1 85 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M95 50 A8 30 0 0 1 95 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M105 50 A8 30 0 0 1 105 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M115 50 A8 30 0 0 1 115 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M125 50 A8 30 0 0 1 125 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M135 50 A8 30 0 0 1 135 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M145 50 A8 30 0 0 1 145 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M145 110 V212 H112 V198" class="sN"/>
<path d="M85 110 V122 H22 V212 H54 V198" class="sN"/>
<rect x="36" y="130" width="94" height="68" rx="6" class="fillN sN"/>
<path d="M83 190 L47 164.8 A44 44 0 0 1 119 164.8 Z" class="fillY thin"/>
<line x1="54.7" y1="166.2" x2="49.3" y2="161.7" class="thin"/>
<line x1="67.4" y1="156.5" x2="64.4" y2="150.1" class="thin"/>
<line x1="83" y1="153" x2="83" y2="146" class="thin"/>
<line x1="98.6" y1="156.5" x2="101.6" y2="150.1" class="thin"/>
<line x1="111.3" y1="166.2" x2="116.7" y2="161.7" class="thin"/>
<text x="83" y="144" class="num small" text-anchor="middle">0</text>
<g transform="rotate(-35 83 190)"><line x1="83" y1="190" x2="83" y2="150" class="sR thick"/></g>
<circle cx="83" cy="190" r="4.5" class="dot"/>
<line x1="20" y1="52" x2="66" y2="52" class="hl thick arrow"/>
<line x1="22" y1="195" x2="22" y2="150" class="sR thick arrow"/>
<text x="90" y="238" class="bn small b" text-anchor="middle">ক্ষেত্র বাড়ছে</text>
<text x="90" y="258" class="bn small" text-anchor="middle">কাঁটা এক দিকে</text>
<text x="90" y="278" class="bn small" text-anchor="middle">নড়ে ওঠে</text>
</g>
<g class="s2">
<rect x="184" y="4" width="172" height="286" rx="10" class="fillGray nostroke" style="opacity:.45"/>
<text x="270" y="28" class="bn b tA" text-anchor="middle">২. ভেতরে স্থির</text>
<path d="M265 50 A8 30 0 0 0 265 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M275 50 A8 30 0 0 0 275 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M285 50 A8 30 0 0 0 285 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M295 50 A8 30 0 0 0 295 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M305 50 A8 30 0 0 0 305 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M315 50 A8 30 0 0 0 315 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M325 50 A8 30 0 0 0 325 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<rect x="255" y="71" width="40.0" height="18" class="fillBlue"/>
<rect x="295.0" y="71" width="40.0" height="18" class="fillRed"/>
<text x="272.6" y="85" class="num b tW" text-anchor="middle">S</text>
<text x="317.4" y="85" class="num b tW" text-anchor="middle">N</text>
<path d="M265 50 A8 30 0 0 1 265 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M275 50 A8 30 0 0 1 275 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M285 50 A8 30 0 0 1 285 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M295 50 A8 30 0 0 1 295 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M305 50 A8 30 0 0 1 305 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M315 50 A8 30 0 0 1 315 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M325 50 A8 30 0 0 1 325 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M325 110 V212 H292 V198" class="sN"/>
<path d="M265 110 V122 H202 V212 H234 V198" class="sN"/>
<rect x="216" y="130" width="94" height="68" rx="6" class="fillN sN"/>
<path d="M263 190 L227 164.8 A44 44 0 0 1 299 164.8 Z" class="fillY thin"/>
<line x1="234.7" y1="166.2" x2="229.3" y2="161.7" class="thin"/>
<line x1="247.4" y1="156.5" x2="244.4" y2="150.1" class="thin"/>
<line x1="263" y1="153" x2="263" y2="146" class="thin"/>
<line x1="278.6" y1="156.5" x2="281.6" y2="150.1" class="thin"/>
<line x1="291.3" y1="166.2" x2="296.7" y2="161.7" class="thin"/>
<text x="263" y="144" class="num small" text-anchor="middle">0</text>
<g transform="rotate(0 263 190)"><line x1="263" y1="190" x2="263" y2="150" class="sR thick"/></g>
<circle cx="263" cy="190" r="4.5" class="dot"/>
<text x="225" y="56" class="bn small tB" text-anchor="middle">স্থির</text>
<text x="270" y="238" class="bn small b" text-anchor="middle">ক্ষেত্র আছে, বদলাচ্ছে না</text>
<text x="270" y="258" class="bn small" text-anchor="middle">কাঁটা শূন্যে</text>
<text x="270" y="278" class="bn small" text-anchor="middle">কোনো প্রবাহ নেই</text>
</g>
<g class="s3">
<rect x="364" y="4" width="172" height="286" rx="10" class="fillGray nostroke" style="opacity:.45"/>
<text x="450" y="28" class="bn b tA" text-anchor="middle">৩. বের হচ্ছে</text>
<path d="M445 50 A8 30 0 0 0 445 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M455 50 A8 30 0 0 0 455 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M465 50 A8 30 0 0 0 465 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M475 50 A8 30 0 0 0 475 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M485 50 A8 30 0 0 0 485 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M495 50 A8 30 0 0 0 495 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<path d="M505 50 A8 30 0 0 0 505 110" class="" style="stroke:#b4632a;stroke-width:1.3;opacity:.55"/>
<rect x="378" y="71" width="40.0" height="18" class="fillBlue"/>
<rect x="418.0" y="71" width="40.0" height="18" class="fillRed"/>
<text x="395.6" y="85" class="num b tW" text-anchor="middle">S</text>
<text x="440.4" y="85" class="num b tW" text-anchor="middle">N</text>
<path d="M445 50 A8 30 0 0 1 445 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M455 50 A8 30 0 0 1 455 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M465 50 A8 30 0 0 1 465 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M475 50 A8 30 0 0 1 475 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M485 50 A8 30 0 0 1 485 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M495 50 A8 30 0 0 1 495 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M505 50 A8 30 0 0 1 505 110" class="" style="stroke:#b4632a;stroke-width:2.2;"/>
<path d="M505 110 V212 H472 V198" class="sN"/>
<path d="M445 110 V122 H382 V212 H414 V198" class="sN"/>
<rect x="396" y="130" width="94" height="68" rx="6" class="fillN sN"/>
<path d="M443 190 L407 164.8 A44 44 0 0 1 479 164.8 Z" class="fillY thin"/>
<line x1="414.7" y1="166.2" x2="409.3" y2="161.7" class="thin"/>
<line x1="427.4" y1="156.5" x2="424.4" y2="150.1" class="thin"/>
<line x1="443" y1="153" x2="443" y2="146" class="thin"/>
<line x1="458.6" y1="156.5" x2="461.6" y2="150.1" class="thin"/>
<line x1="471.3" y1="166.2" x2="476.7" y2="161.7" class="thin"/>
<text x="443" y="144" class="num small" text-anchor="middle">0</text>
<g transform="rotate(35 443 190)"><line x1="443" y1="190" x2="443" y2="150" class="sR thick"/></g>
<circle cx="443" cy="190" r="4.5" class="dot"/>
<line x1="426" y1="52" x2="380" y2="52" class="hl thick arrow"/>
<line x1="382" y1="150" x2="382" y2="195" class="sR thick arrow"/>
<text x="450" y="238" class="bn small b" text-anchor="middle">ক্ষেত্র কমছে</text>
<text x="450" y="258" class="bn small" text-anchor="middle">কাঁটা উল্টো দিকে</text>
<text x="450" y="278" class="bn small" text-anchor="middle">নড়ে ওঠে</text>
</g>
</svg>
:::

::: tip বাম না ডান, মুখস্থ করতে হবে?
না। কাঁটা প্রথমে কোন দিকে যাবে তা নির্ভর করে তার কোন দিকে প্যাঁচানো আর অ্যামিটারে কীভাবে লাগানো, তার ওপর। মনে রাখবে শুধু সম্পর্কটি: **ঢোকানো আর বের করা পরস্পরের উল্টো; N আর S-ও পরস্পরের উল্টো।** দুটিই একসঙ্গে উল্টালে দিক আবার আগের মতো।
:::

::: example বাড়তি উদাহরণ: কাঁটা কোন দিকে নড়বে?
একটি কয়েলে চুম্বকের N মেরু ঢোকালে অ্যামিটারের কাঁটা ডান দিকে নড়ে। কাঁটা কোন দিকে নড়বে, যদি (ক) N মেরু টেনে বের করা হয়, (খ) S মেরু ঢোকানো হয়, (গ) S মেরু টেনে বের করা হয়, (ঘ) চুম্বকটি কয়েলের ভেতর এক মিনিট রেখে দেওয়া হয়?

::: sol
**দেওয়া আছে:** N ঢোকালে কাঁটা ডানে।

**নিয়ম:** কাজটি উল্টালে দিক একবার উল্টায়; মেরু উল্টালে আরও একবার উল্টায়।

- **(ক)** কাজ উল্টেছে, মেরু একই। তাই কাঁটা **বামে**।
- **(খ)** মেরু উল্টেছে, কাজ একই। তাই কাঁটা **বামে**।
- **(গ)** কাজ ও মেরু দুটিই উল্টেছে। দুইবার উল্টে কাঁটা আবার **ডানে**।
- **(ঘ)** ক্ষেত্র বদলাচ্ছে না, তাই কাঁটা **শূন্যে**।

**উত্তর:** (ক) বামে, (খ) বামে, (গ) ডানে, (ঘ) শূন্যে।
:::
:::
