## ১১.৩ বর্তনী বা সার্কিট বিশ্লেষণ

ও'মের সূত্র $V = RI$ জানা থাকলে এবার গোটা বর্তনীর হিসাব করা যায়। পাঠ্যবইয়ে অংশটির নাম "১১.২.৩ বর্তনী বা সার্কিট বিশ্লেষণ (Circuit Analysis)"। এখানে শিখবে বর্তনীর প্রতীক, তিনটি সহজ নিয়ম আর সেগুলো দিয়ে প্রতিটি বিন্দুর বিভব ও প্রতিটি শাখার তড়িৎপ্রবাহ বের করার কৌশল।

### সার্কিট "বোঝা" মানে কী

::: concept পাহাড়ি পথের মতো ভাবো
ব্যাটারি যেন একটি লিফট, যা আধানকে উঁচুতে (উচ্চ বিভবে) তুলে দেয়। তার যেন সমতল রাস্তা: হাঁটলেও উচ্চতা বদলায় না। রোধ যেন ঢালু পথ: পার হলেই উচ্চতা (বিভব) কমে। পুরো পথ ঘুরে আধান আবার লিফটের নিচে ফেরে।

মানচিত্রে কোন জায়গার উচ্চতা কত আর কোন পথে কত লোক হাঁটছে জানলে এলাকাটি বোঝা হয়ে যায়। সার্কিটেও তাই: **কোথায় কত বিভব** আর **কোন অংশে কত প্রবাহ**, এই দুটি জানলেই কাজ শেষ।
:::

::: formula বর্তনী বিশ্লেষণ (Circuit Analysis)
একটি বর্তনীর যেকোনো অংশ দিয়ে কত তড়িৎ প্রবাহিত হচ্ছে এবং যেকোনো অংশের দুই প্রান্তের বিভব পার্থক্য কত, তা বের করাকে বর্তনী বিশ্লেষণ বলে।
:::

সার্কিটে ব্যাটারি, রোধ, ক্যাপাসিটর, ডায়োড, ট্রানজিস্টরসহ অনেক কিছু থাকতে পারে। এই অংশে শুধু **ব্যাটারি আর রোধ** দিয়ে তৈরি বর্তনী নেওয়া হবে।

### তারের রোধ ধরা হয় না কেন

সব পদার্থেরই কিছু না কিছু রোধ আছে, তামার তারেরও আছে। কিন্তু বর্তনীতে যেসব রোধ বসানো হয়, তাদের তুলনায় তামার তারের রোধ এত কম যে হিসাবে আনা হয় না, শূন্য ধরে নেওয়া হয়। রোধ দরকার হলে আলাদাভাবে তৈরি নির্দিষ্ট মানের রোধ বসানো হয়; আর মান বদলানোর দরকার হলে বসানো হয় **পরিবর্তনশীল রোধ**।

::: formula একই তারের সব জায়গায় বিভব সমান
তারের রোধ $R = 0$ ধরলে তারের দুই বিন্দুর বিভব পার্থক্য

$$V = RI = 0 \times I = 0$$

তাই মাঝে কোনো রোধ বা ব্যাটারি না থাকলে, একই তারের সব বিন্দুর বিভব একই।
:::

::: fig চিত্র: তার সোজা হোক বা বাঁকা, এক রঙের পুরো তারে একই বিভব
<svg viewBox="0 0 540 270" width="540" class="anim">
<path d="M110 112 V50 H230 q20 -26 40 0 t40 0 H430 V108" class="sR thick"/>
<path d="M110 122 V220 H430 V152" class="sA thick"/>
<line x1="93" y1="112" x2="127" y2="112" class="thick"/>
<line x1="101" y1="122" x2="119" y2="122" style="stroke-width:4"/>
<text x="88" y="108" class="num tR" text-anchor="middle">+</text>
<text x="90" y="137" class="num tA" text-anchor="middle">−</text>
<text x="70" y="122" class="num b" text-anchor="end">1.5 V</text>
<circle cx="430" cy="130" r="22" class="fillY"/>
<line x1="414.5" y1="114.5" x2="445.5" y2="145.5" class=""/>
<line x1="414.5" y1="145.5" x2="445.5" y2="114.5" class=""/>
<text x="462" y="135" class="bn" text-anchor="start">বাল্ব</text>
<circle cx="110" cy="50" r="3" class="dot"/>
<circle cx="200" cy="50" r="3" class="dot"/>
<circle cx="400" cy="50" r="3" class="dot"/>
<circle cx="110" cy="220" r="3" class="dot"/>
<circle cx="270" cy="220" r="3" class="dot"/>
<circle cx="430" cy="220" r="3" class="dot"/>
<text x="110" y="38" class="lbl" text-anchor="middle">P</text>
<text x="200" y="38" class="lbl" text-anchor="middle">Q</text>
<text x="400" y="38" class="lbl" text-anchor="middle">S</text>
<text x="110" y="242" class="lbl" text-anchor="middle">X</text>
<text x="270" y="242" class="lbl" text-anchor="middle">Y</text>
<text x="430" y="242" class="lbl" text-anchor="middle">Z</text>
<g class="s1">
<rect x="165" y="78" width="210" height="46" rx="6" class="fillR sR"/>
<text x="270" y="97" class="bn tR b" text-anchor="middle">লাল তার: P, Q, S</text>
<text x="270" y="116" class="bn small" text-anchor="middle">সবখানে বিভব 1.5 V</text>
</g>
<g class="s2">
<rect x="165" y="150" width="210" height="46" rx="6" class="fillA sA"/>
<text x="270" y="169" class="bn tA b" text-anchor="middle">নীল তার: X, Y, Z</text>
<text x="270" y="188" class="bn small" text-anchor="middle">সবখানে বিভব 0 V</text>
</g>
</svg>
:::

::: tip রং করার কৌশল
খাতায় বর্তনী এঁকে ব্যাটারির $+$ প্রান্ত থেকে তার ধরে এগোও। রোধ না পাওয়া পর্যন্ত সবটুকু এক রং করো; প্রবাহ চলছে এমন রোধ পার হলে রং বদলাও। এক রঙের সব বিন্দুর বিভব একই। যেসব চিত্রে বিন্দুর বিভব লেখা আছে, সেগুলো এভাবেই রং করা।
:::

::: warn বিভব সমান মানে প্রবাহ শূন্য নয়
তারের দুই বিন্দুর বিভব সমান, তবু তার দিয়ে প্রবাহ চলে। কারণ $I = \dfrac{V}{R}$ সূত্রে এখানে $V$ ও $R$ দুটোই শূন্য ধরা হয়েছে; এই সূত্র থেকে তারের প্রবাহ বলা যায় না। তারের প্রবাহ জানতে হয় বর্তনীর রোধ অংশের হিসাব থেকে।
:::

### বর্তনীর প্রতীক

আসল বাল্ব বা ব্যাটারির ছবি না এঁকে সহজ কিছু চিহ্ন দিয়ে বর্তনী আঁকা হয়। পাঠ্যবইয়ের চিত্র ১১.০৭-এর $18$টি প্রতীককে কাজ অনুযায়ী পাঁচ ভাগ করা যায়; নিচের চিত্রে প্রতি ভাগের রং আলাদা।

::: tree প্রতীকগুলোকে কাজ অনুযায়ী মনে রাখো
- **বর্তনীর প্রতীক**
  - **উৎস** — কোষ, ব্যাটারি, এ সি তড়িৎ উৎস
  - **তার ও ভূমি** — আড়াআড়ি, সংযুক্ত, সংযোগহীন তার, ভূ-সংযোগ
  - **নিয়ন্ত্রণ ও সুরক্ষা** — একমুখী ও দ্বিমুখী সুইচ, ফিউজ
  - **বর্তনীর উপাদান** — স্থির রোধ, রিওস্টেট, বাল্ব, ধারক, কুণ্ডলী
  - **পরিমাপক** — গ্যালভানোমিটার, অ্যামিটার, ভোল্টমিটার
:::

::: fig চিত্র: বর্তনীর ১৮টি প্রতীক (নীল: উৎস, বেগুনি: নিয়ন্ত্রণ ও সুরক্ষা, কমলা: রোধ, বাল্ব ইত্যাদি, সবুজ: পরিমাপক যন্ত্র, ধূসর: তার ও ভূমি)
<svg viewBox="0 0 564 476" width="564" class="anim">
<g class="s1">
<rect x="4" y="6" width="180" height="70" rx="8" class="fillA sA"/>
<text x="18" y="24" class="bn small b" text-anchor="middle">১</text>
<line x1="50" y1="32" x2="89" y2="32" class=""/>
<line x1="89" y1="18" x2="89" y2="46" class=""/>
<line x1="99" y1="25" x2="99" y2="39" class="thick"/>
<line x1="99" y1="32" x2="138" y2="32" class=""/>
<text x="94" y="68" class="bn small b" text-anchor="middle">কোষ</text>
</g>
<g class="s2">
<rect x="192" y="6" width="180" height="70" rx="8" class="fillD sD"/>
<text x="206" y="24" class="bn small b" text-anchor="middle">৭</text>
<line x1="238" y1="32" x2="269" y2="32" class=""/>
<line x1="269" y1="32" x2="289" y2="19" class="thick sB"/>
<circle cx="295" cy="32" r="3.5" class="fillW"/>
<line x1="298.5" y1="32" x2="326" y2="32" class=""/>
<text x="282" y="68" class="bn small b" text-anchor="middle">একমুখী সুইচ</text>
</g>
<g class="s3">
<rect x="380" y="6" width="180" height="70" rx="8" class="fillB sB"/>
<text x="394" y="24" class="bn small b" text-anchor="middle">১৩</text>
<line x1="426" y1="32" x2="446" y2="32" class=""/>
<path d="M446 32 L450 24 L458 40 L466 24 L474 40 L482 24 L490 40 L494 32" class=""/>
<line x1="494" y1="32" x2="514" y2="32" class=""/>
<line x1="453" y1="49" x2="489" y2="14" class="sB arrow"/>
<text x="470" y="68" class="bn small b" text-anchor="middle">রিওস্টেট (পরিবর্তনশীল রোধ)</text>
</g>
<g class="s4">
<rect x="4" y="84" width="180" height="70" rx="8" class="fillA sA"/>
<text x="18" y="102" class="bn small b" text-anchor="middle">২</text>
<line x1="50" y1="110" x2="79" y2="110" class=""/>
<line x1="79" y1="96" x2="79" y2="124" class=""/>
<line x1="89" y1="103" x2="89" y2="117" class="thick"/>
<line x1="99" y1="96" x2="99" y2="124" class=""/>
<line x1="109" y1="103" x2="109" y2="117" class="thick"/>
<line x1="109" y1="110" x2="138" y2="110" class=""/>
<text x="94" y="146" class="bn small b" text-anchor="middle">ব্যাটারি</text>
</g>
<g class="s5">
<rect x="192" y="84" width="180" height="70" rx="8" class="fillD sD"/>
<text x="206" y="102" class="bn small b" text-anchor="middle">৮</text>
<line x1="238" y1="110" x2="267" y2="110" class=""/>
<line x1="267" y1="110" x2="291" y2="101" class="sB arrow"/>
<circle cx="295" cy="99" r="3.5" class="fillW"/>
<circle cx="295" cy="121" r="3.5" class="fillW"/>
<line x1="298.5" y1="99" x2="326" y2="99" class=""/>
<line x1="298.5" y1="121" x2="326" y2="121" class=""/>
<text x="282" y="146" class="bn small b" text-anchor="middle">দ্বিমুখী সুইচ</text>
</g>
<g class="s6">
<rect x="380" y="84" width="180" height="70" rx="8" class="fillB sB"/>
<text x="394" y="102" class="bn small b" text-anchor="middle">১৪</text>
<line x1="426" y1="110" x2="446" y2="110" class=""/>
<path d="M446 110 L450 102 L458 118 L466 102 L474 118 L482 102 L490 118 L494 110" class=""/>
<line x1="494" y1="110" x2="514" y2="110" class=""/>
<text x="470" y="146" class="bn small b" text-anchor="middle">স্থির রোধ</text>
</g>
<g class="s7">
<rect x="4" y="162" width="180" height="70" rx="8" class="fillA sA"/>
<text x="18" y="180" class="bn small b" text-anchor="middle">৩</text>
<line x1="94" y1="168" x2="94" y2="175" class=""/>
<line x1="94" y1="201" x2="94" y2="208" class=""/>
<circle cx="94" cy="188" r="13" class="fillW"/>
<path d="M86 188 q4 -8 8 0 t8 0" class=""/>
<text x="94" y="224" class="bn small b" text-anchor="middle">এ সি তড়িৎ উৎস</text>
</g>
<g class="s8">
<rect x="192" y="162" width="180" height="70" rx="8" class="fillD sD"/>
<text x="206" y="180" class="bn small b" text-anchor="middle">৯</text>
<rect x="260" y="180" width="44" height="16" class="fillW"/>
<line x1="238" y1="188" x2="326" y2="188" class=""/>
<text x="282" y="224" class="bn small b" text-anchor="middle">ফিউজ</text>
</g>
<g class="s9">
<rect x="380" y="162" width="180" height="70" rx="8" class="fillC sC"/>
<text x="394" y="180" class="bn small b" text-anchor="middle">১৫</text>
<line x1="426" y1="188" x2="514" y2="188" class=""/>
<circle cx="470" cy="188" r="14" class="fillW"/>
<text x="470" y="193.5" class="num b" text-anchor="middle">G</text>
<text x="470" y="224" class="bn small b" text-anchor="middle">গ্যালভানোমিটার</text>
</g>
<g class="s10">
<rect x="4" y="240" width="180" height="70" rx="8" class="fillGray sG"/>
<text x="18" y="258" class="bn small b" text-anchor="middle">৪</text>
<line x1="50" y1="266" x2="138" y2="266" class=""/>
<line x1="94" y1="248" x2="94" y2="284" class=""/>
<text x="94" y="302" class="bn small b" text-anchor="middle">আড়াআড়ি তার</text>
</g>
<g class="s11">
<rect x="192" y="240" width="180" height="70" rx="8" class="fillB sB"/>
<text x="206" y="258" class="bn small b" text-anchor="middle">১০</text>
<line x1="225" y1="266" x2="237" y2="266" class=""/>
<line x1="263" y1="266" x2="275" y2="266" class=""/>
<circle cx="250" cy="266" r="13" class="fillW"/>
<line x1="289" y1="266" x2="301" y2="266" class=""/>
<line x1="327" y1="266" x2="339" y2="266" class=""/>
<circle cx="314" cy="266" r="13" class="fillW"/>
<path d="M237 266 h6 q7 -13 14 0 h6" class=""/>
<line x1="304.8" y1="256.8" x2="323.2" y2="275.2" class=""/>
<line x1="304.8" y1="275.2" x2="323.2" y2="256.8" class=""/>
<text x="282" y="302" class="bn small b" text-anchor="middle">বাল্ব (দুই রূপ)</text>
</g>
<g class="s12">
<rect x="380" y="240" width="180" height="70" rx="8" class="fillC sC"/>
<text x="394" y="258" class="bn small b" text-anchor="middle">১৬</text>
<line x1="426" y1="266" x2="514" y2="266" class=""/>
<circle cx="470" cy="266" r="14" class="fillW"/>
<text x="470" y="271.5" class="num b" text-anchor="middle">A</text>
<text x="470" y="302" class="bn small b" text-anchor="middle">অ্যামিটার</text>
</g>
<g class="s13">
<rect x="4" y="318" width="180" height="70" rx="8" class="fillGray sG"/>
<text x="18" y="336" class="bn small b" text-anchor="middle">৫</text>
<line x1="50" y1="344" x2="138" y2="344" class=""/>
<line x1="104" y1="344" x2="104" y2="361" class=""/>
<circle cx="104" cy="344" r="4" class="dot"/>
<text x="94" y="380" class="bn small b" text-anchor="middle">সংযুক্ত তার</text>
</g>
<g class="s14">
<rect x="192" y="318" width="180" height="70" rx="8" class="fillB sB"/>
<text x="206" y="336" class="bn small b" text-anchor="middle">১১</text>
<line x1="238" y1="344" x2="275" y2="344" class=""/>
<line x1="289" y1="344" x2="326" y2="344" class=""/>
<line x1="275" y1="329" x2="275" y2="359" class=""/>
<line x1="289" y1="329" x2="289" y2="359" class=""/>
<text x="282" y="380" class="bn small b" text-anchor="middle">ধারক</text>
</g>
<g class="s15">
<rect x="380" y="318" width="180" height="70" rx="8" class="fillC sC"/>
<text x="394" y="336" class="bn small b" text-anchor="middle">১৭</text>
<line x1="426" y1="344" x2="514" y2="344" class=""/>
<circle cx="470" cy="344" r="14" class="fillW"/>
<text x="470" y="349.5" class="num b" text-anchor="middle">V</text>
<text x="470" y="380" class="bn small b" text-anchor="middle">ভোল্টমিটার</text>
</g>
<g class="s16">
<rect x="4" y="396" width="180" height="70" rx="8" class="fillGray sG"/>
<text x="18" y="414" class="bn small b" text-anchor="middle">৬</text>
<line x1="50" y1="422" x2="87" y2="422" class=""/>
<path d="M87 422 a7 7 0 0 1 14 0" class=""/>
<line x1="101" y1="422" x2="138" y2="422" class=""/>
<line x1="94" y1="404" x2="94" y2="440" class=""/>
<text x="94" y="458" class="bn small b" text-anchor="middle">সংযোগহীন তার</text>
</g>
<g class="s17">
<rect x="192" y="396" width="180" height="70" rx="8" class="fillB sB"/>
<text x="206" y="414" class="bn small b" text-anchor="middle">১২</text>
<path d="M238 422 H254 a6 9 0 0 1 11 0 a3 7 0 0 1 -3.5 0 a6 9 0 0 1 11 0 a3 7 0 0 1 -3.5 0 a6 9 0 0 1 11 0 a3 7 0 0 1 -3.5 0 a6 9 0 0 1 11 0 a3 7 0 0 1 -3.5 0 a6 9 0 0 1 11 0 a3 7 0 0 1 -3.5 0 a6 9 0 0 1 11 0 a3 7 0 0 1 -3.5 0 a6 9 0 0 1 11 0 H326" class=""/>
<text x="282" y="458" class="bn small b" text-anchor="middle">কুণ্ডলী</text>
</g>
<g class="s18">
<rect x="380" y="396" width="180" height="70" rx="8" class="fillGray sG"/>
<text x="394" y="414" class="bn small b" text-anchor="middle">১৮</text>
<line x1="470" y1="405" x2="470" y2="421" class=""/>
<line x1="457" y1="421" x2="483" y2="421" class=" thick"/>
<line x1="462" y1="426" x2="478" y2="426" class=" thick"/>
<line x1="466.5" y1="431" x2="473.5" y2="431" class=" thick"/>
<text x="470" y="458" class="bn small b" text-anchor="middle">ভূ-সংযোগ</text>
</g>
</svg>
:::

| নং | প্রতীক | চেনার উপায় | কাজ |
|:--:|:---|:---|:---|
| ১ | কোষ | একটি লম্বা ও একটি খাটো দাগ | তড়িৎ শক্তির উৎস; লম্বা দাগ $+$ |
| ২ | ব্যাটারি | লম্বা-খাটো দাগ পরপর কয়েক জোড়া | একাধিক কোষের সমাবেশ |
| ৩ | এ সি তড়িৎ উৎস | বৃত্তের ভেতর ঢেউ | দিক পরিবর্তী প্রবাহ দেয় |
| ৪ | আড়াআড়ি তার | সাদামাটা ক্রস, ডট নেই | একটি তার আরেকটিকে আড়াআড়ি পার হয়েছে |
| ৫ | সংযুক্ত তার | মিলনস্থলে কালো ডট | তার দুটি জোড়া লাগানো |
| ৬ | সংযোগহীন তার | একটি তার লাফ দিয়ে পার | তার দুটির মধ্যে যোগ নেই |
| ৭ | একমুখী সুইচ | একটি বাহু, একটি প্রান্ত | একটি পথ চালু বা বন্ধ করে |
| ৮ | দ্বিমুখী সুইচ | একটি বাহু, দুটি প্রান্ত | প্রবাহকে দুই পথের যেকোনোটিতে পাঠায় |
| ৯ | ফিউজ | আয়তের মাঝ দিয়ে তার | অতিরিক্ত প্রবাহে পুড়ে বর্তনী কেটে দেয় |

| নং | প্রতীক | চেনার উপায় | কাজ |
|:--:|:---|:---|:---|
| ১০ | বাল্ব | বৃত্তে বাঁকানো ফিলামেন্ট বা ক্রস | আলো দেয় |
| ১১ | ধারক | সমান লম্বা দুটি দাগ | আধান সঞ্চয় করে |
| ১২ | কুণ্ডলী | পেঁচানো তার | তারের প্যাঁচ বা কয়েল |
| ১৩ | পরিবর্তনশীল রোধ বা রিওস্টেট | আঁকাবাঁকা রেখার ওপর তির্যক তির | রোধ কমানো-বাড়ানো যায় |
| ১৪ | স্থির রোধ | শুধু আঁকাবাঁকা রেখা | নির্দিষ্ট মানের রোধ |
| ১৫ | গ্যালভানোমিটার | বৃত্তে G | ক্ষুদ্র প্রবাহের উপস্থিতি ধরে |
| ১৬ | অ্যামিটার | বৃত্তে A | তড়িৎপ্রবাহ মাপে |
| ১৭ | ভোল্টমিটার | বৃত্তে V | বিভব পার্থক্য মাপে |
| ১৮ | ভূ-সংযোগ | ক্রমশ ছোট তিনটি দাগ | ভূমির সঙ্গে জুড়ে বিভব $0$ করে |

::: tip মনে রাখার সংকেত
- **লম্বা দাগ = প্লাস:** "লম্বা" মানে বেশি, তাই উচ্চ বিভব।
- **ডট থাকলে জোট:** ডট মানে সংযুক্ত; লাফ মানে আলাদা।
- **তির মানে ফেরফার:** রোধের গায়ে তির থাকলে মান বদলানো যায়।
- মিটারের ভেতরের অক্ষরই তার ইংরেজি নামের প্রথম অক্ষর: G (Galvanometer), A (Ammeter), V (Voltmeter)।
:::

::: warn তিন জোড়া প্রতীকে বেশি ভুল হয়
- **কোষ ও ধারক:** কোষের দাগ দুটি অসমান (লম্বা ও খাটো), ধারকের দুটি সমান।
- **এ সি উৎস ও বাল্ব:** এ সি উৎসের বৃত্তে পূর্ণ ঢেউ ($\sim$), বাল্বের বৃত্তে একটিমাত্র কুঁজ, যার দুই মাথা বাইরের তারে গিয়ে মেশে।
- **"ভূ-সংযোগ ধারক":** পাঠ্যবইয়ের চিত্রে ভূ-সংযোগের পাশে এই নাম লেখা, তবে এটি আধান জমানোর ধারক (capacitor) নয়; এর অর্থ ভূমির সঙ্গে সংযোগ।
:::

::: compare সংযুক্ত তার বনাম সংযোগহীন তার
| বৈশিষ্ট্য | সংযুক্ত তার | সংযোগহীন তার |
|---|---|---|
| চিহ্ন | মিলনস্থলে কালো ডট | একটি তার অর্ধবৃত্ত হয়ে লাফ দেয় |
| পরিবাহী সংযোগ | আছে | নেই |
| মিলনস্থলে বিভব | দুই তারেরই এক | আলাদা হতে পারে |
| আধান এক তার থেকে অন্যটিতে | যেতে পারে | যেতে পারে না |
| প্রবাহ ভাগ হয় কি | হতে পারে | হয় না |
:::

এবার প্রতীকগুলো জোড়া দিয়ে একটি পুরো বর্তনী দেখো। অ্যামিটার বসে মূল পথেই, অর্থাৎ বাল্বের সঙ্গে শ্রেণিতে; ভোল্টমিটার বসে বাল্বের দুই মাথায়, অর্থাৎ সমান্তরালে।

::: fig চিত্র: প্রতীক দিয়ে আঁকা একটি বর্তনী
<svg viewBox="0 0 560 300" width="560" class="anim">
<line x1="130" y1="60" x2="175" y2="60" class=""/>
<line x1="205" y1="60" x2="295" y2="60" class=""/>
<line x1="325" y1="60" x2="430" y2="60" class=""/>
<line x1="430" y1="60" x2="430" y2="120" class=""/>
<line x1="430" y1="150" x2="430" y2="220" class=""/>
<line x1="430" y1="220" x2="130" y2="220" class=""/>
<line x1="130" y1="220" x2="130" y2="146" class=""/>
<line x1="130" y1="136" x2="130" y2="60" class=""/>
<g class="s7">
<circle cx="150.0" cy="60.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-20.0 0.0 L280.0 0.0 L280.0 160.0 L-20.0 160.0 L-20.0 0.0" dur="9s" begin="-0.40s" repeatCount="indefinite"/></circle>
<circle cx="263.4" cy="60.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-133.4 0.0 L166.6 0.0 L166.6 160.0 L-133.4 160.0 L-133.4 0.0" dur="9s" begin="-1.30s" repeatCount="indefinite"/></circle>
<circle cx="355.4" cy="60.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-225.4 0.0 L74.6 0.0 L74.6 160.0 L-225.4 160.0 L-225.4 0.0" dur="9s" begin="-2.21s" repeatCount="indefinite"/></circle>
<circle cx="430.0" cy="77.4" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-300.0 -17.4 L0.0 -17.4 L0.0 142.6 L-300.0 142.6 L-300.0 -17.4" dur="9s" begin="-3.11s" repeatCount="indefinite"/></circle>
<circle cx="430.0" cy="169.4" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-300.0 -109.4 L0.0 -109.4 L0.0 50.6 L-300.0 50.6 L-300.0 -109.4" dur="9s" begin="-4.00s" repeatCount="indefinite"/></circle>
<circle cx="388.6" cy="220.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-258.6 -160.0 L41.4 -160.0 L41.4 0.0 L-258.6 0.0 L-258.6 -160.0" dur="9s" begin="-4.91s" repeatCount="indefinite"/></circle>
<circle cx="296.6" cy="220.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-166.6 -160.0 L133.4 -160.0 L133.4 0.0 L-166.6 0.0 L-166.6 -160.0" dur="9s" begin="-5.80s" repeatCount="indefinite"/></circle>
<circle cx="204.6" cy="220.0" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M-74.6 -160.0 L225.4 -160.0 L225.4 0.0 L-74.6 0.0 L-74.6 -160.0" dur="9s" begin="-6.71s" repeatCount="indefinite"/></circle>
<circle cx="130.0" cy="202.6" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M0.0 -142.6 L300.0 -142.6 L300.0 17.4 L0.0 17.4 L0.0 -142.6" dur="9s" begin="-7.60s" repeatCount="indefinite"/></circle>
<circle cx="130.0" cy="110.6" r="4.2" style="fill:#f5b301;stroke:#8a5a17;stroke-width:.8"><animateMotion path="M0.0 -50.6 L300.0 -50.6 L300.0 109.4 L0.0 109.4 L0.0 -50.6" dur="9s" begin="-8.50s" repeatCount="indefinite"/></circle>
</g>
<line x1="114" y1="136" x2="146" y2="136" class="thick sA"/>
<line x1="121" y1="146" x2="139" y2="146" style="stroke:#1b6ca8;stroke-width:4"/>
<line x1="175" y1="60" x2="205" y2="60" class="thick sD"/>
<circle cx="175" cy="60" r="3.5" class="fillW sD"/>
<circle cx="205" cy="60" r="3.5" class="fillW sD"/>
<circle cx="310" cy="60" r="16" class="fillC sC"/>
<text x="310" y="65.5" class="num b" text-anchor="middle">A</text>
<circle cx="430" cy="135" r="17" class="fillY sN"/>
<line x1="418" y1="123" x2="442" y2="147" class=""/>
<line x1="418" y1="147" x2="442" y2="123" class=""/>
<line x1="430" y1="92" x2="350" y2="92" class="sC"/>
<line x1="350" y1="92" x2="350" y2="119" class="sC"/>
<line x1="350" y1="151" x2="350" y2="178" class="sC"/>
<line x1="350" y1="178" x2="430" y2="178" class="sC"/>
<circle cx="350" cy="135" r="16" class="fillC sC"/>
<text x="350" y="140.5" class="num b" text-anchor="middle">V</text>
<circle cx="430" cy="92" r="3" class="dot"/>
<circle cx="430" cy="178" r="3" class="dot"/>
<g class="s1">
<line x1="100" y1="141" x2="112" y2="141" class="lead"/>
<text x="96" y="146" class="bn tA b" text-anchor="end">কোষ</text>
</g>
<g class="s2">
<line x1="190" y1="54" x2="190" y2="34" class="lead"/>
<text x="190" y="27" class="bn tD b" text-anchor="middle">সুইচ (অন)</text>
</g>
<g class="s3">
<line x1="310" y1="43" x2="310" y2="34" class="lead"/>
<text x="310" y="27" class="bn tC b" text-anchor="start">অ্যামিটার (শ্রেণিতে)</text>
</g>
<g class="s4">
<line x1="448" y1="135" x2="462" y2="135" class="lead"/>
<text x="466" y="140" class="bn b" text-anchor="start">বাল্ব</text>
</g>
<g class="s5">
<line x1="333" y1="135" x2="300" y2="135" class="lead"/>
<text x="296" y="132" class="bn tC b" text-anchor="end">ভোল্টমিটার</text>
<text x="296" y="150" class="bn small" text-anchor="end">(বাল্বের সমান্তরালে)</text>
</g>
<g class="s6">
<line x1="250" y1="220" x2="250" y2="236" class="lead"/>
<text x="250" y="252" class="bn small" text-anchor="middle">সংযোগকারী তার: রোধ ধরা হয় না</text>
</g>
<text x="280" y="284" class="bn small" text-anchor="middle">হলুদ বিন্দু = তড়িৎপ্রবাহের দিক (ঘড়ির কাঁটার দিকে)</text>
</svg>
:::
