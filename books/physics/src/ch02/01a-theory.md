::: goals
- কোনো বস্তু কখন স্থির আর কখন গতিশীল, তা প্রসঙ্গ বিন্দুর সাপেক্ষে ব্যাখ্যা করতে পারবে।
- বিভিন্ন প্রকার গতি চিনতে ও তাদের পার্থক্য বলতে পারবে।
- স্কেলার ও ভেক্টর রাশি ব্যাখ্যা করতে পারবে।
- দূরত্ব, সরণ, দ্রুতি, বেগ ও ত্বরণের পারস্পরিক সম্পর্ক বিশ্লেষণ করতে পারবে।
- বাধাহীন ও মুক্তভাবে পড়ন্ত বস্তুর গতি ব্যাখ্যা করতে পারবে।
- লেখচিত্র থেকে গতির রাশিগুলোর সম্পর্ক বিশ্লেষণ করতে পারবে।
- আমাদের জীবনে গতির প্রভাব উপলব্ধি করতে পারবে।
:::

## ২.১ স্থিতি, গতি ও গতির প্রকারভেদ

সাইকেল চলে, গাড়ি ছোটে, প্লেন ওড়ে, পৃথিবী সূর্যের চারদিকে ঘোরে, ঝুলন্ত বাতি দোলে, রাইফেল থেকে বুলেট বের হয়। দেখতে সবগুলো আলাদা, অথচ অল্প কয়েকটি রাশি দিয়েই এদের সবার গতি (motion) ব্যাখ্যা করা যায়। এই অধ্যায়ে সেই রাশিগুলো, তাদের একক ও মাত্রা আর একটির সঙ্গে আরেকটির সম্পর্ক শিখবে।

::: fig চিত্র: এক নজরে গোটা অধ্যায় — এক ধাপ থেকে পরের ধাপে
<svg viewBox="0 0 564 216" width="564" class="anim">
<g class="s1">
<rect x="4" y="8" width="118" height="82" rx="8" class="fillA sA"/>
<text x="63" y="33" class="bn b tA" text-anchor="middle">১. অবস্থান</text>
<text x="63" y="56" class="bn small" text-anchor="middle">কোথায় আছে?</text>
<text x="63" y="77" class="bn small b" text-anchor="middle">দূরত্ব + দিক</text>
</g>
<line x1="124" y1="49" x2="147" y2="49" class="arrow s2"/>
<g class="s2">
<rect x="150" y="8" width="118" height="82" rx="8" class="fillA sA"/>
<text x="209" y="33" class="bn b tA" text-anchor="middle">২. সরণ</text>
<text x="209" y="56" class="bn small" text-anchor="middle">কোন দিকে কতটা?</text>
<text x="209" y="77" class="bn small b" text-anchor="middle">একক m</text>
</g>
<line x1="270" y1="49" x2="293" y2="49" class="arrow s3"/>
<g class="s3">
<rect x="296" y="8" width="118" height="82" rx="8" class="fillC sC"/>
<text x="355" y="33" class="bn b tC" text-anchor="middle">৩. বেগ</text>
<text x="355" y="56" class="bn small" text-anchor="middle">কত দ্রুত, কোন দিকে?</text>
<text x="355" y="77" class="bn small b" text-anchor="middle">একক m/s</text>
</g>
<line x1="416" y1="49" x2="439" y2="49" class="arrow s4"/>
<g class="s4">
<rect x="442" y="8" width="118" height="82" rx="8" class="fillC sC"/>
<text x="501" y="33" class="bn b tC" text-anchor="middle">৪. ত্বরণ</text>
<text x="501" y="56" class="bn small" text-anchor="middle">বেগ বদলানোর হার</text>
<text x="501" y="77" class="bn small b" text-anchor="middle">একক m/s²</text>
</g>
<line x1="501" y1="92" x2="501" y2="122" class="arrow s5"/>
<g class="s5">
<rect x="442" y="126" width="118" height="82" rx="8" class="fillB sB"/>
<text x="501" y="151" class="bn b tB" text-anchor="middle">৫. সমীকরণ</text>
<text x="501" y="174" class="bn small" text-anchor="middle">সব রাশি একসাথে</text>
<text x="501" y="195" class="bn small b" text-anchor="middle">v = u + at</text>
</g>
<line x1="440" y1="167" x2="417" y2="167" class="arrow s6"/>
<g class="s6">
<rect x="296" y="126" width="118" height="82" rx="8" class="fillB sB"/>
<text x="355" y="151" class="bn b tB" text-anchor="middle">৬. পড়ন্ত বস্তু</text>
<text x="355" y="174" class="bn small" text-anchor="middle">a-এর জায়গায় g</text>
<text x="355" y="195" class="bn small b" text-anchor="middle">v = u + gt</text>
</g>
<line x1="294" y1="167" x2="271" y2="167" class="arrow s7"/>
<g class="s7">
<rect x="150" y="126" width="118" height="82" rx="8" class="fillD sD"/>
<text x="209" y="151" class="bn b tD" text-anchor="middle">৭. লেখচিত্র</text>
<text x="209" y="174" class="bn small" text-anchor="middle">ছবি দেখে গতি</text>
<text x="209" y="195" class="bn small b" text-anchor="middle">ঢাল ও ক্ষেত্রফল</text>
</g>
<line x1="148" y1="167" x2="125" y2="167" class="arrow s8"/>
<g class="s8">
<rect x="4" y="126" width="118" height="82" rx="8" class="fillD sD"/>
<text x="63" y="151" class="bn b tD" text-anchor="middle">৮. অনুসন্ধান</text>
<text x="63" y="174" class="bn small" text-anchor="middle">নিজে মেপে দেখা</text>
<text x="63" y="195" class="bn small b" text-anchor="middle">দূরত্ব ÷ সময়</text>
</g>
</svg>
:::

### স্থির ও গতিশীল (পাঠ্যবই ২.১)

::: concept টেবিলের বই আর রাস্তার রিকশা
সকালে টেবিলে একটি বই রাখলে, দুপুরেও সেটি ঠিক সেখানেই। সময় বদলেছে, অবস্থান বদলায়নি, তাই বইটি স্থির। রাস্তার রিকশা একটু আগে মোড়ে ছিল, এখন দোকানের সামনে। সময়ের সঙ্গে অবস্থান বদলেছে, তাই রিকশাটি গতিশীল।
:::

::: formula স্থিতি (Rest) ও গতি (Motion)
- **স্থির:** সময়ের সাথে কোনো বস্তুর অবস্থানের পরিবর্তন **না হলে** বস্তুটি স্থির। এই অবস্থাকে বলে স্থিতি।
- **গতিশীল:** সময়ের সাথে কোনো বস্তুর অবস্থানের পরিবর্তন **হলে** বস্তুটি গতিশীল। এই অবস্থাকে বলে গতি।
:::

দুটি সংজ্ঞাতেই মূল শব্দ **অবস্থান**। তাই আগে জানতে হবে, পদার্থবিজ্ঞানে অবস্থান বলতে ঠিক কী বোঝায়।

### অবস্থান কীভাবে বলতে হয়

ধরো কেউ জানতে চাইল, তোমার স্কুলের অবস্থান কোথায়। উত্তরটি ধাপে ধাপে নিখুঁত করা যাক।

::: steps একটি উত্তর যেভাবে সম্পূর্ণ হয়
1. **“ঝিলটুলিতে”:** ভুল নয়, কিন্তু ঝিলটুলির ঠিক কোথায়, তা জানা গেল না।
2. **“বাসার গেইট থেকে এক কিলোমিটার দূরে”:** দূরত্ব আছে, দিক নেই। গেইটকে ঘিরে $1\,\mathrm{km}$ দূরে অসংখ্য জায়গা আছে।
3. **“বাসার গেইট থেকে পূর্ব দিকে এক কিলোমিটার দূরে”:** এবার জায়গা একটিই। অবস্থান সুনির্দিষ্ট হলো।
:::

::: fig চিত্র: অবস্থান = প্রসঙ্গ বিন্দু + দূরত্ব + দিক
<svg viewBox="0 0 560 304" width="560" class="anim">
<line x1="10" y1="190" x2="550" y2="190" class="thick"/>
<path d="M66 190 v-30 h48 v30 Z" class="fillY"/>
<path d="M60 160 L90 136 L120 160 Z" class="fillB"/>
<rect x="83" y="171" width="14" height="19" rx="1" class="fillN"/>
<text x="90" y="122" class="bn b" text-anchor="middle">বাসার গেইট</text>
<g class="s1">
<circle cx="90" cy="190" r="5" class="fillRed"/>
<text x="90" y="214" class="bn b" text-anchor="middle">প্রসঙ্গ বিন্দু (মূলবিন্দু)</text>
</g>
<path d="M398 190 v-40 h84 v40 Z" class="fillA"/>
<path d="M420 150 L440 132 L460 150 Z" class="fillB"/>
<rect x="433" y="170" width="14" height="20" rx="1" class="fillN"/>
<rect x="407" y="160" width="14" height="12" rx="1" class="fillW"/>
<rect x="459" y="160" width="14" height="12" rx="1" class="fillW"/>
<line x1="440" y1="132" x2="440" y2="112" class=""/>
<path d="M440 112 h18 v10 h-18 Z" class="fillGreen thin"/>
<text x="440" y="100" class="bn b" text-anchor="middle">স্কুল</text>
<g class="s2">
<line x1="245" y1="60" x2="285" y2="60" class="arrow thin"/>
<line x1="265" y1="80" x2="265" y2="40" class="arrow thin"/>
<text x="292" y="65" class="bn small" text-anchor="start">পূর্ব</text>
<text x="265" y="33" class="bn small" text-anchor="middle">উত্তর</text>
</g>
<line x1="90" y1="190" x2="436" y2="190" class="hl thick arrow s3"/>
<g class="s3">
<text x="265" y="180" class="bn tB b" text-anchor="middle">দিক: পূর্ব</text>
</g>
<g class="s4">
<line x1="90" y1="232" x2="440" y2="232" class="aux arrow2"/>
<line x1="90" y1="222" x2="90" y2="242" class="aux thin"/>
<line x1="440" y1="196" x2="440" y2="242" class="aux thin"/>
<text x="265" y="252" class="bn tA b" text-anchor="middle">দূরত্ব = 1 km</text>
</g>
<g class="s5">
<rect x="85" y="266" width="360" height="32" rx="8" class="fillC sC"/>
<text x="265" y="287" class="bn b" text-anchor="middle">স্কুলের অবস্থান: গেইট থেকে পূর্ব দিকে 1 km</text>
</g>
</svg>
:::

::: formula অবস্থান (Position) ও প্রসঙ্গ বিন্দু
- **অবস্থান:** একটি নির্দিষ্ট বিন্দু থেকে কোনো বস্তু **কত দূরে** এবং **কোন দিকে**, এ দুটি মিলে বস্তুটির অবস্থান।
- **প্রসঙ্গ বিন্দু বা মূলবিন্দু (origin):** যে নির্দিষ্ট বিন্দু থেকে দূরত্ব ও দিক মাপা হয়।
:::

::: tip মনে রাখার সংকেত: “বি-দূ-দি”
অবস্থান লিখতে তিনটি জিনিস চাই: প্রসঙ্গ **বি**ন্দু, **দূ**রত্ব ও **দি**ক। উত্তর লেখার পর মিলিয়ে নাও তিনটিই আছে কি না।
:::

### প্রসঙ্গ বিন্দু বেছে নেওয়া তোমার হাতে

গেইটের বদলে বাসস্টপ বা শপিং মলকেও প্রসঙ্গ বিন্দু ধরা যেত। তাতে দূরত্ব ও দিকের মান আলাদা হতো, কিন্তু স্কুলের অবস্থান ঠিকই বলা যেত। কোনো প্রসঙ্গ বিন্দুই চূড়ান্ত নয়; যেটিতে হিসাব সুবিধা, সেটিই নেওয়া যায়।

::: fig চিত্র: একই স্কুল, তিনটি প্রসঙ্গ বিন্দু — দূরত্ব ও দিক বদলায়, স্কুল নিজের জায়গাতেই থাকে (মাপগুলো আমাদের ধরে নেওয়া)
<svg viewBox="0 0 560 232" width="560" class="anim">
<line x1="350" y1="128" x2="350" y2="226" class="dash thin"/>
<line x1="10" y1="100" x2="550" y2="100" class="thick"/>
<path d="M26.0 100 v-30 h48 v30 Z" class="fillY"/>
<path d="M20.0 70 L50.0 46 L80.0 70 Z" class="fillB"/>
<rect x="43" y="81" width="14" height="19" rx="1" class="fillN"/>
<path d="M308.0 100 v-40 h84 v40 Z" class="fillA"/>
<path d="M330.0 60 L350.0 42 L370.0 60 Z" class="fillB"/>
<rect x="343" y="80" width="14" height="20" rx="1" class="fillN"/>
<rect x="317" y="70" width="14" height="12" rx="1" class="fillW"/>
<rect x="369" y="70" width="14" height="12" rx="1" class="fillW"/>
<line x1="350" y1="42" x2="350" y2="22" class=""/>
<path d="M350.0 22 h18 v10 h-18 Z" class="fillGreen thin"/>
<line x1="230" y1="100" x2="230" y2="54" class="thick"/>
<rect x="204" y="34" width="52" height="22" rx="4" class="fillC sC"/>
<text x="230" y="50" class="num small b" text-anchor="middle">BUS</text>
<rect x="470" y="44" width="60" height="56" rx="2" class="fillD"/>
<rect x="478" y="52" width="18" height="14" rx="1" class="fillW"/>
<rect x="504" y="52" width="18" height="14" rx="1" class="fillW"/>
<rect x="490" y="78" width="20" height="22" rx="1" class="fillW"/>
<text x="50" y="122" class="bn b" text-anchor="middle">গেইট</text>
<circle cx="50" cy="100" r="3.5" class="dot"/>
<text x="230" y="122" class="bn b" text-anchor="middle">বাসস্টপ</text>
<circle cx="230" cy="100" r="3.5" class="dot"/>
<text x="350" y="122" class="bn b" text-anchor="middle">স্কুল</text>
<circle cx="350" cy="100" r="3.5" class="dot"/>
<text x="500" y="122" class="bn b" text-anchor="middle">শপিং মল</text>
<circle cx="500" cy="100" r="3.5" class="dot"/>
<g class="s2">
<circle cx="50" cy="150" r="4" class="fillA sA"/>
<line x1="50" y1="150" x2="348" y2="150" class="sA arrow"/>
<text x="200" y="144" class="bn small b tA" text-anchor="middle">পূর্বে 1000 m</text>
</g>
<g class="s3">
<circle cx="230" cy="184" r="4" class="fillC sC"/>
<line x1="230" y1="184" x2="348" y2="184" class="sC arrow"/>
<text x="290" y="178" class="bn small b tC" text-anchor="middle">পূর্বে 400 m</text>
</g>
<g class="s4">
<circle cx="500" cy="218" r="4" class="fillD sD"/>
<line x1="500" y1="218" x2="352" y2="218" class="sD arrow"/>
<text x="425" y="212" class="bn small b tD" text-anchor="middle">পশ্চিমে 500 m</text>
</g>
</svg>
:::

::: example বাড়তি উদাহরণ: প্রসঙ্গ বিন্দু বদলালে অবস্থান
পূর্ব-পশ্চিম বরাবর একটি সোজা রাস্তায় বাসার গেইট থেকে পূর্ব দিকে বাসস্টপ $600\,\mathrm{m}$, স্কুল $1000\,\mathrm{m}$ এবং শপিং মল $1500\,\mathrm{m}$ দূরে। (ক) গেইট, (খ) বাসস্টপ ও (গ) শপিং মলের সাপেক্ষে স্কুলের অবস্থান বলো।

::: sol
**দেওয়া আছে:** গেইট থেকে পূর্ব দিকে বাসস্টপ $600\,\mathrm{m}$, স্কুল $1000\,\mathrm{m}$, শপিং মল $1500\,\mathrm{m}$।

**নির্ণেয়:** তিনটি প্রসঙ্গ বিন্দুর সাপেক্ষে স্কুলের দূরত্ব ও দিক।

**(ক)** গেইট থেকে সরাসরি দেওয়া আছে: পূর্ব দিকে $1000\,\mathrm{m}$।

**(খ)** স্কুল বাসস্টপের চেয়েও পূর্বে, দূরত্ব $1000-600=400\,\mathrm{m}$।

**(গ)** স্কুল শপিং মলের পশ্চিমে, দূরত্ব $1500-1000=500\,\mathrm{m}$।

**উত্তর:** (ক) পূর্ব দিকে $1000\,\mathrm{m}$; (খ) পূর্ব দিকে $400\,\mathrm{m}$; (গ) পশ্চিম দিকে $500\,\mathrm{m}$।
:::
:::

### প্রসঙ্গ বিন্দু নিজেই যদি চলে?

তোমার সামনে চেয়ারে এক বন্ধু চুপচাপ বসে আছে। তোমার চেয়ারকে মূলবিন্দু ধরলে বন্ধুর অবস্থান বদলাচ্ছে না, সে স্থির। কিন্তু তোমরা যদি চলন্ত ট্রেনে বসে থাকো? স্টেশনে দাঁড়ানো একজন বলবে, তোমরা দুজনেই গতিশীল।

::: fig চিত্র: একই মানুষ একজনের কাছে স্থির, আরেকজনের কাছে গতিশীল — দুজনের কথাই সত্যি
<svg viewBox="0 0 560 286" width="500" class="anim">
<rect x="6" y="176" width="108" height="24" rx="2" class="fillGray"/>
<text x="60" y="193" class="bn small b" text-anchor="middle">স্টেশন</text>
<line x1="0" y1="201" x2="560" y2="201" class="thick"/>
<path d="M150 78 q0 -14 14 -14 h262 q24 0 34 40 l8 66 q0 10 -10 10 h-298 q-10 0 -10 -10 Z" class="fillA"/>
<rect x="172" y="84" width="222" height="74" rx="5" class="fillW"/>
<path d="M408 88 h14 q14 6 20 34 h-34 Z" class="fillY"/>
<circle cx="228" cy="98" r="9" class="fillN"/>
<path d="M221 142 v-26 q7 -10 14 0 v26 Z" class="fillB"/>
<path d="M228 138 h18 v20" class="thick"/>
<path d="M215 108 v40 h26" class="sN thick"/>
<circle cx="338" cy="98" r="9" class="fillN"/>
<path d="M331 142 v-26 q7 -10 14 0 v26 Z" class="fillC"/>
<path d="M338 138 h-18 v20" class="thick"/>
<path d="M351 108 v40 h-26" class="sN thick"/>
<circle cx="185" cy="188" r="12" class="fillGray"/>
<circle cx="185" cy="188" r="3" class="dot"/>
<circle cx="245" cy="188" r="12" class="fillGray"/>
<circle cx="245" cy="188" r="3" class="dot"/>
<circle cx="340" cy="188" r="12" class="fillGray"/>
<circle cx="340" cy="188" r="3" class="dot"/>
<circle cx="425" cy="188" r="12" class="fillGray"/>
<circle cx="425" cy="188" r="3" class="dot"/>
<circle cx="60" cy="112" r="9" class="fillN"/>
<path d="M52 150 v-22 q8 -10 16 0 v22 Z" class="fillD"/>
<line x1="56" y1="150" x2="55" y2="176" class="thick"/>
<line x1="64" y1="150" x2="65" y2="176" class="thick"/>
<text x="60" y="92" class="bn b tD" text-anchor="middle">দর্শক</text>
<text x="228" y="48" class="bn b tB" text-anchor="middle">তুমি</text>
<line x1="228" y1="53" x2="228" y2="86" class="lead"/>
<text x="338" y="48" class="bn b tC" text-anchor="middle">বন্ধু</text>
<line x1="338" y1="53" x2="338" y2="86" class="lead"/>
<g class="s1">
<line x1="474" y1="120" x2="546" y2="120" class="hl thick arrow"/>
<text x="510" y="106" class="bn small b tB" text-anchor="middle">ট্রেনের বেগ</text>
</g>
<g class="s2">
<line x1="247" y1="100" x2="319" y2="100" class="sC arrow2"/>
<text x="283" y="117" class="bn small tC" text-anchor="middle">দূরত্ব একই</text>
</g>
<g class="s3">
<rect x="296" y="222" width="258" height="58" rx="8" class="fillC sC"/>
<text x="425" y="245" class="bn" text-anchor="middle">বন্ধুর চেয়ারের সাপেক্ষে</text>
<text x="425" y="268" class="bn b tC" text-anchor="middle">তুমি স্থির</text>
</g>
<g class="s4">
<rect x="6" y="222" width="274" height="58" rx="8" class="fillB sB"/>
<text x="143" y="245" class="bn" text-anchor="middle">স্টেশনের দর্শকের সাপেক্ষে</text>
<text x="143" y="268" class="bn b tB" text-anchor="middle">তুমি ও বন্ধু দুজনেই গতিশীল</text>
</g>
</svg>
:::

তাহলে কার কথা সত্যি? **দুজনেরই।** যে যার মূলবিন্দু থেকে মেপেছে। মূলবিন্দু সমবেগে (একই দ্রুতিতে, একই দিকে) চললে জোর দিয়ে বলার উপায় নেই যে মূলবিন্দুটিই চলছে। এমনও তো হতে পারে, সেটি স্থির আর বাকি সবকিছু সমবেগে উল্টো দিকে যাচ্ছে!

::: fig চিত্র: মূলবিন্দু বদলালে “কে চলছে” তার উত্তরও বদলে যায়
<svg viewBox="0 0 560 200" width="500" class="anim">
<rect x="2" y="2" width="272" height="196" rx="8" class="fillB sB"/>
<rect x="286" y="2" width="272" height="196" rx="8" class="fillC sC"/>
<text x="138" y="26" class="bn b tB" text-anchor="middle">মূলবিন্দু = স্টেশন</text>
<text x="422" y="26" class="bn b tC" text-anchor="middle">মূলবিন্দু = ট্রেন</text>
<rect x="10" y="140" width="80" height="10" rx="1" class="fillGray"/>
<circle cx="36" cy="76" r="9" class="fillN"/>
<path d="M28 114 v-22 q8 -10 16 0 v22 Z" class="fillD"/>
<line x1="32" y1="114" x2="31" y2="140" class="thick"/>
<line x1="40" y1="114" x2="41" y2="140" class="thick"/>
<line x1="68" y1="140" x2="68" y2="98" class=""/>
<rect x="48" y="78" width="46" height="20" rx="3" class="fillY"/>
<text x="71" y="93" class="bn small" text-anchor="middle">স্টেশন</text>
<line x1="8" y1="150" x2="268" y2="150" class="thick"/>
<path d="M110 138 v-38 q0 -6 6 -6 h108 q14 0 20 24 l4 20 Z" class="fillA"/>
<rect x="122" y="104" width="22" height="16" rx="2" class="fillW"/>
<rect x="154" y="104" width="22" height="16" rx="2" class="fillW"/>
<rect x="186" y="104" width="22" height="16" rx="2" class="fillW"/>
<circle cx="132" cy="142" r="8" class="fillGray"/>
<circle cx="174" cy="142" r="8" class="fillGray"/>
<circle cx="216" cy="142" r="8" class="fillGray"/>
<rect x="298" y="140" width="80" height="10" rx="1" class="fillGray"/>
<circle cx="324" cy="76" r="9" class="fillN"/>
<path d="M316 114 v-22 q8 -10 16 0 v22 Z" class="fillD"/>
<line x1="320" y1="114" x2="319" y2="140" class="thick"/>
<line x1="328" y1="114" x2="329" y2="140" class="thick"/>
<line x1="356" y1="140" x2="356" y2="98" class=""/>
<rect x="336" y="78" width="46" height="20" rx="3" class="fillY"/>
<text x="359" y="93" class="bn small" text-anchor="middle">স্টেশন</text>
<line x1="292" y1="150" x2="552" y2="150" class="thick"/>
<path d="M398 138 v-38 q0 -6 6 -6 h108 q14 0 20 24 l4 20 Z" class="fillA"/>
<rect x="410" y="104" width="22" height="16" rx="2" class="fillW"/>
<rect x="442" y="104" width="22" height="16" rx="2" class="fillW"/>
<rect x="474" y="104" width="22" height="16" rx="2" class="fillW"/>
<circle cx="420" cy="142" r="8" class="fillGray"/>
<circle cx="462" cy="142" r="8" class="fillGray"/>
<circle cx="504" cy="142" r="8" class="fillGray"/>
<g class="s1">
<line x1="140" y1="76" x2="220" y2="76" class="hl thick arrow"/>
<text x="138" y="180" class="bn b" text-anchor="middle">ট্রেন সামনে যাচ্ছে</text>
</g>
<g class="s2">
<line x1="384" y1="56" x2="304" y2="56" class="hl thick arrow"/>
<text x="422" y="180" class="bn b" text-anchor="middle">স্টেশন উল্টো দিকে যাচ্ছে</text>
</g>
</svg>
:::

::: formula সব গতিই আপেক্ষিক
কোনো মূলবিন্দুর সাপেক্ষে একটি বস্তুর অবস্থানের পরিবর্তন হলে বস্তুটি **ঐ বিন্দুর সাপেক্ষে** গতিশীল। মূলবিন্দুটি আসলে স্থির, নাকি সমবেগে চলছে, তা গুরুত্বপূর্ণ নয়, কারণ **সব গতিই আপেক্ষিক**।
:::

::: warn
শুধু “ট্রেনের যাত্রী স্থির” লিখলে উত্তর অসম্পূর্ণ। সব সময় লেখো **কার সাপেক্ষে**: “ট্রেনের কামরার সাপেক্ষে স্থির, স্টেশনের সাপেক্ষে গতিশীল”।
:::

::: compare স্থির বনাম গতিশীল
| বৈশিষ্ট্য | স্থির | গতিশীল |
|---|---|---|
| সময়ের সাথে অবস্থান | একই থাকে | বদলায় |
| প্রসঙ্গ বিন্দু থেকে দূরত্ব ও দিক | দুটিই অপরিবর্তিত | অন্তত একটি বদলায় |
| চলন্ত ট্রেনের যাত্রী | কামরার সাপেক্ষে | স্টেশনের সাপেক্ষে |
| রাস্তার পাশের গাছ | মাটির সাপেক্ষে | চলন্ত বাসের সাপেক্ষে |
:::

### সত্যিকারের স্থির বিন্দু কি আছে?

একদম স্থির একটি বিন্দু খুঁজতে গেলে প্রতিবারই কেউ না কেউ যুক্তিসংগত আপত্তি তুলবে।

::: fig চিত্র: সত্যিকারের স্থির বিন্দুর খোঁজে — লাল ফোঁটা হলো প্রস্তাবিত মূলবিন্দু, নিচে লেখা আপত্তি
<svg viewBox="0 0 560 200" width="520" class="anim">
<g class="s1">
<rect x="2" y="2" width="132" height="196" rx="8" class="fillA sA"/>
<text x="68" y="24" class="bn b tA" text-anchor="middle">পৃথিবীর পৃষ্ঠ</text>
<circle cx="68" cy="92" r="30" class="" style="fill:#8ec5f0;stroke:#2f6ea5"/>
<path d="M50.0 80 q8 -10 16 -4 q4 8 -4 12 q-10 4 -12 -8 Z M72.0 96 q12 -4 14 6 q-6 12 -12 8 Z" class="thin"  style="fill:#8fce9b"/>
<line x1="81" y1="48" x2="55" y2="136" class="dash"/>
<path d="M32.0 104 Q68.0 126 104.0 102" class="hl arrow"/>
<circle cx="89" cy="71" r="4" class="fillRed"/>
<text x="68" y="162" class="bn small" text-anchor="middle">পৃথিবী নিজের</text>
<text x="68" y="182" class="bn small" text-anchor="middle">অক্ষে ঘুরছে</text>
</g>
<line x1="135" y1="92" x2="143" y2="92" class="thick s2"/>
<g class="s3">
<rect x="144" y="2" width="132" height="196" rx="8" class="fillC sC"/>
<text x="210" y="24" class="bn b tC" text-anchor="middle">পৃথিবীর কেন্দ্র</text>
<ellipse cx="210.0" cy="92" rx="50" ry="36" class="dash"/>
<circle cx="210" cy="92" r="13" class="fillGold"/>
<g class="">
<circle cx="260" cy="92" r="8" class="" style="fill:#8ec5f0;stroke:#2f6ea5"/>
<circle cx="260" cy="92" r="2.5" class="fillRed"/>
<animateMotion path="M0 0 a50 36 0 1 0 -100 0 a50 36 0 1 0 100 0" dur="6s" repeatCount="indefinite"/>
</g>
<path d="M254.0 70 A50 36 0 0 0 228.0 53" class="hl arrow"/>
<text x="210" y="162" class="bn small" text-anchor="middle">পৃথিবী সূর্যের</text>
<text x="210" y="182" class="bn small" text-anchor="middle">চারদিকে ঘুরছে</text>
</g>
<line x1="277" y1="92" x2="285" y2="92" class="thick s4"/>
<g class="s5">
<rect x="286" y="2" width="132" height="196" rx="8" class="fillB sB"/>
<text x="352" y="24" class="bn b tB" text-anchor="middle">সূর্যের কেন্দ্র</text>
<path d="M358.0 92.0 L359.2 92.5 L360.2 93.1 L361.1 93.9 L361.8 94.8 L362.4 95.8 L362.6 96.9 L362.6 98.0 L362.3 99.3 L361.7 100.5 L360.8 101.7 L359.6 102.9 L358.0 104.1 L356.1 105.1 L354.0 106.1 L351.5 106.9 L348.8 107.5 L345.9 107.9 L342.9 108.1 L339.6 108.1 L336.3 107.9 L333.0 107.3 L329.6 106.5 L326.4 105.5 L323.2 104.1 L320.3 102.5 L317.5 100.7 L315.1 98.6 L313.0 96.2 L311.3 93.7 L310.0 91.0 L309.3 88.1 L309.0 85.2 L309.3 82.1 L310.1 79.0 L311.6 76.0 L313.6 72.9 L316.2 70.0 L319.4 67.2 L323.2 64.6 L327.5 62.2" class="thick sD"/>
<path d="M349.0 95.2 L347.8 95.6 L346.4 95.9 L344.8 96.0 L343.2 95.9 L341.6 95.7 L339.9 95.3 L338.3 94.7 L336.7 93.9 L335.3 93.0 L334.0 91.9 L332.9 90.6 L332.1 89.2 L331.6 87.6 L331.3 86.0 L331.5 84.3 L331.9 82.6 L332.8 80.8 L334.0 79.0 L335.7 77.3 L337.7 75.7 L340.1 74.1 L342.9 72.7 L346.0 71.5 L349.5 70.5 L353.2 69.7 L357.1 69.2 L361.3 68.9 L365.6 68.9 L370.0 69.3 L374.4 70.0 L378.8 71.0 L383.1 72.3 L387.2 74.0 L391.0 76.0 L394.6 78.3 L397.8 80.9 L400.6 83.8 L402.9 86.9 L404.7 90.2 L405.9 93.8" class="thick sD"/>
<path d="M349.0 88.8 L349.1 87.9 L349.4 87.0 L350.0 86.2 L350.9 85.3 L352.1 84.6 L353.5 83.9 L355.1 83.3 L357.0 82.8 L359.0 82.5 L361.2 82.4 L363.5 82.5 L365.9 82.7 L368.3 83.2 L370.7 83.9 L373.0 84.8 L375.2 85.9 L377.3 87.3 L379.1 88.8 L380.7 90.6 L382.0 92.5 L382.9 94.6 L383.5 96.7 L383.6 99.0 L383.3 101.4 L382.6 103.8 L381.3 106.2 L379.6 108.5 L377.4 110.8 L374.7 113.0 L371.6 115.0 L368.0 116.9 L363.9 118.5 L359.5 119.9 L354.8 121.0 L349.8 121.7 L344.6 122.2 L339.1 122.2 L333.6 121.9 L328.1 121.2 L322.6 120.1" class="thick sD"/>
<ellipse cx="352.0" cy="92" rx="11" ry="8" class="fillGold"/>
<circle cx="390" cy="88" r="6" class="fillGold"/>
<circle cx="390" cy="88" r="2.2" class="fillRed"/>
<path d="M390.0 78 Q380.0 58 358.0 54" class="hl arrow"/>
<text x="352" y="162" class="bn small" text-anchor="middle">সূর্য গ্যালাক্সির</text>
<text x="352" y="182" class="bn small" text-anchor="middle">কেন্দ্র ঘিরে ঘুরছে</text>
</g>
<line x1="419" y1="92" x2="427" y2="92" class="thick s6"/>
<g class="s7">
<rect x="428" y="2" width="132" height="196" rx="8" class="fillD sD"/>
<text x="494" y="24" class="bn b tD" text-anchor="middle">গ্যালাক্সির কেন্দ্র</text>
<path d="M500.0 92.0 L501.2 92.5 L502.2 93.1 L503.1 93.9 L503.8 94.8 L504.4 95.8 L504.6 96.9 L504.6 98.0 L504.3 99.3 L503.7 100.5 L502.8 101.7 L501.6 102.9 L500.0 104.1 L498.1 105.1 L496.0 106.1 L493.5 106.9 L490.8 107.5 L487.9 107.9 L484.9 108.1 L481.6 108.1 L478.3 107.9 L475.0 107.3 L471.6 106.5 L468.4 105.5 L465.2 104.1 L462.3 102.5 L459.5 100.7 L457.1 98.6 L455.0 96.2 L453.3 93.7 L452.0 91.0 L451.3 88.1 L451.0 85.2 L451.3 82.1 L452.1 79.0 L453.6 76.0 L455.6 72.9 L458.2 70.0 L461.4 67.2 L465.2 64.6 L469.5 62.2" class="thick sD"/>
<path d="M491.0 95.2 L489.8 95.6 L488.4 95.9 L486.8 96.0 L485.2 95.9 L483.6 95.7 L481.9 95.3 L480.3 94.7 L478.7 93.9 L477.3 93.0 L476.0 91.9 L474.9 90.6 L474.1 89.2 L473.6 87.6 L473.3 86.0 L473.5 84.3 L473.9 82.6 L474.8 80.8 L476.0 79.0 L477.7 77.3 L479.7 75.7 L482.1 74.1 L484.9 72.7 L488.0 71.5 L491.5 70.5 L495.2 69.7 L499.1 69.2 L503.3 68.9 L507.6 68.9 L512.0 69.3 L516.4 70.0 L520.8 71.0 L525.1 72.3 L529.2 74.0 L533.0 76.0 L536.6 78.3 L539.8 80.9 L542.6 83.8 L544.9 86.9 L546.7 90.2 L547.9 93.8" class="thick sD"/>
<path d="M491.0 88.8 L491.1 87.9 L491.4 87.0 L492.0 86.2 L492.9 85.3 L494.1 84.6 L495.5 83.9 L497.1 83.3 L499.0 82.8 L501.0 82.5 L503.2 82.4 L505.5 82.5 L507.9 82.7 L510.3 83.2 L512.7 83.9 L515.0 84.8 L517.2 85.9 L519.3 87.3 L521.1 88.8 L522.7 90.6 L524.0 92.5 L524.9 94.6 L525.5 96.7 L525.6 99.0 L525.3 101.4 L524.6 103.8 L523.3 106.2 L521.6 108.5 L519.4 110.8 L516.7 113.0 L513.6 115.0 L510.0 116.9 L505.9 118.5 L501.5 119.9 L496.8 121.0 L491.8 121.7 L486.6 122.2 L481.1 122.2 L475.6 121.9 L470.1 121.2 L464.6 120.1" class="thick sD"/>
<ellipse cx="494.0" cy="92" rx="11" ry="8" class="fillGold"/>
<circle cx="494" cy="92" r="3" class="fillRed"/>
<text x="528" y="66" class="num big b" text-anchor="middle">?</text>
<text x="494" y="162" class="bn small" text-anchor="middle">গ্যালাক্সি যে স্থির,</text>
<text x="494" y="182" class="bn small" text-anchor="middle">কে বলেছে?</text>
</g>
</svg>
:::

::: steps খোঁজার চার ধাপ ও প্রতিবারের আপত্তি
1. **পৃথিবীর পৃষ্ঠের কোনো বিন্দু:** পৃথিবী নিজের অক্ষের উপর ঘুরছে, তাই পৃষ্ঠের সবকিছুই ঘুরছে।
2. **পৃথিবীর কেন্দ্র:** সেটিও সূর্যের চারদিকে ঘুরছে।
3. **সূর্যের কেন্দ্র:** সূর্য আমাদের গ্যালাক্সির (বাংলায় ছায়াপথ, ইংরেজিতে Milky Way) কেন্দ্রকে ঘিরে ঘুরছে।
4. **গ্যালাক্সির কেন্দ্র:** গ্যালাক্সি বা বিশ্বব্রহ্মাণ্ড স্থির, সে কথা কে বলেছে? তা ছাড়া সেখান থেকে পৃথিবীর কোনো জায়গার অবস্থান বোঝানো ভীষণ জটিল।
:::

::: concept তাহলে উপায়?
পরম স্থির বিন্দুর দরকারই নেই। কাজের জন্য যে বিন্দুকে স্থির মনে হয়, সেটিকেই মূলবিন্দু ধরো, আর বলে দাও যে সব মাপজোখ ঐ বিন্দুর সাপেক্ষে। পরমাণুর ভেতরের নিউক্লিয়াস থেকে মহাকাশের উপগ্রহ পর্যন্ত সবকিছুর মাপ বিজ্ঞানীরা এভাবেই নেন, কোনো সমস্যা হয় না।
:::
