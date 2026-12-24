::: goals
- স্থির বিদ্যুৎ থেকে কীভাবে চলবিদ্যুৎ তৈরি হয়, তা দেখাতে এবং প্রবাহের দিক ও ইলেকট্রন চলার দিক ব্যাখ্যা করতে পারবে।
- তড়িৎ চালক শক্তি ও বিভব পার্থক্য এবং পরিবাহী, অপরিবাহী ও অর্ধপরিবাহী পদার্থ ব্যাখ্যা করতে পারবে।
- লেখচিত্র দিয়ে তড়িৎপ্রবাহ ও বিভব পার্থক্যের সম্পর্ক (ও'মের সূত্র) দেখাতে পারবে।
- রোধ কীসের ওপর নির্ভর করে, আপেক্ষিক রোধ ও পরিবাহকত্ব কী এবং স্থির ও পরিবর্তী রোধ কাকে বলে, তা বলতে পারবে।
- প্রতীক দিয়ে বর্তনী আঁকতে এবং শ্রেণি ও সমান্তরাল সংযোগের তুল্য রোধ বের করতে পারবে।
- তড়িৎ ক্ষমতা ও বিদ্যুৎ বিলের হিসাব করতে এবং সিস্টেম লস ও লোডশেডিং ব্যাখ্যা করতে পারবে।
- বাসাবাড়ির বর্তনীর নকশা করতে এবং তার বিভিন্ন অংশে এসি উৎসের ব্যবহার দেখাতে পারবে।
- বিদ্যুৎ নিরাপদে ও কার্যকরভাবে ব্যবহারের নিয়ম বলতে এবং অপচয় রোধে পোস্টার এঁকে সচেতনতা তৈরি করতে পারবে।
:::

## ১১.১ বিদ্যুৎপ্রবাহ, তড়িৎ চালক শক্তি ও পরিবাহী

সকালে ফোনের চার্জার খুলে নেওয়া থেকে রাতে বাতি নেভানো পর্যন্ত সারা দিনই তুমি বিদ্যুৎ ব্যবহার করো। আগের অধ্যায়ে চার্জ এক জায়গায় জমে বসে ছিল, তাই তার নাম ছিল স্থির বিদ্যুৎ। সেই চার্জ যখন কোনো পরিবাহকের ভেতর দিয়ে বয়ে চলে, তখন সেটিই **চলবিদ্যুৎ** বা ইলেকট্রিসিটি (current electricity)। এই অধ্যায়ে জানবে কোন কোন রাশি দিয়ে চলবিদ্যুৎ মাপা হয়, সেটি কোন নিয়মে চলে এবং সেই নিয়ম দিয়ে একটি সার্কিটের প্রবাহ ও বিভব কীভাবে বের করা যায়।

::: fig চিত্র: এক নজরে পুরো অধ্যায়
<svg viewBox="0 0 570 324" width="520" class="anim">
<g class="s1">
<rect x="8" y="8" width="170" height="142" rx="10" class="fillR sR"/>
<text x="93" y="33" class="bn b tR" text-anchor="middle">১. বিদ্যুৎপ্রবাহ</text>
<rect x="22" y="46" width="142" height="48" rx="6" class="fillW nostroke"/>
<text x="93" y="76" class="num" text-anchor="middle">I = Q / t</text>
<text x="93" y="115" class="bn small" text-anchor="middle">প্রতি সেকেন্ডে কত</text>
<text x="93" y="134" class="bn small" text-anchor="middle">চার্জ বয়ে যায়</text>
</g>
<line x1="180" y1="79" x2="195" y2="79" class="arrow s2"/>
<g class="s2">
<rect x="200" y="8" width="170" height="142" rx="10" class="fillA sA"/>
<text x="285" y="33" class="bn b tA" text-anchor="middle">২. ও'মের সূত্র</text>
<rect x="214" y="46" width="142" height="48" rx="6" class="fillW nostroke"/>
<text x="285" y="76" class="num" text-anchor="middle">I = V / R</text>
<text x="285" y="115" class="bn small" text-anchor="middle">বিভব পার্থক্য বাড়লে</text>
<text x="285" y="134" class="bn small" text-anchor="middle">প্রবাহ বাড়ে</text>
</g>
<line x1="372" y1="79" x2="387" y2="79" class="arrow s3"/>
<g class="s3">
<rect x="392" y="8" width="170" height="142" rx="10" class="fillB sB"/>
<text x="477" y="33" class="bn b tB" text-anchor="middle">৩. রোধ</text>
<rect x="406" y="46" width="142" height="48" rx="6" class="fillW nostroke"/>
<text x="477" y="76" class="num" text-anchor="middle">R = ρL / A</text>
<text x="477" y="115" class="bn small" text-anchor="middle">লম্বা ও সরু তারে</text>
<text x="477" y="134" class="bn small" text-anchor="middle">বাধা বেশি</text>
</g>
<g class="s4">
<rect x="8" y="174" width="170" height="142" rx="10" class="fillC sC"/>
<text x="93" y="199" class="bn b tC" text-anchor="middle">৪. বর্তনী ও তুল্য রোধ</text>
<rect x="22" y="212" width="142" height="48" rx="6" class="fillW nostroke"/>
<text x="93" y="242" class="num" text-anchor="middle">R = R₁ + R₂ + …</text>
<text x="93" y="281" class="bn small" text-anchor="middle">শ্রেণি ও সমান্তরাল</text>
<text x="93" y="300" class="bn small" text-anchor="middle">সংযোগের হিসাব</text>
</g>
<line x1="180" y1="245" x2="195" y2="245" class="arrow s5"/>
<g class="s5">
<rect x="200" y="174" width="170" height="142" rx="10" class="fillD sD"/>
<text x="285" y="199" class="bn b tD" text-anchor="middle">৫. তড়িৎ ক্ষমতা</text>
<rect x="214" y="212" width="142" height="48" rx="6" class="fillW nostroke"/>
<text x="285" y="242" class="num" text-anchor="middle">P = VI</text>
<text x="285" y="281" class="bn small" text-anchor="middle">বিদ্যুৎ বিল, সিস্টেম লস,</text>
<text x="285" y="300" class="bn small" text-anchor="middle">লোডশেডিং</text>
</g>
<line x1="372" y1="245" x2="387" y2="245" class="arrow s6"/>
<g class="s6">
<rect x="392" y="174" width="170" height="142" rx="10" class="fillY sN"/>
<text x="477" y="199" class="bn b" text-anchor="middle">৬. নিরাপদ ব্যবহার</text>
<rect x="406" y="212" width="142" height="48" rx="6" class="fillW nostroke"/>
<line x1="422" y1="236" x2="450" y2="236" class=""/>
<rect x="450" y="227" width="54" height="18" rx="3" class="fillA sA"/>
<line x1="450" y1="236" x2="504" y2="236" class="sB"/>
<line x1="504" y1="236" x2="532" y2="236" class=""/>
<text x="477" y="281" class="bn small" text-anchor="middle">ফিউজ, সুইচ,</text>
<text x="477" y="300" class="bn small" text-anchor="middle">বাসাবাড়ির বর্তনী</text>
</g>
</svg>
:::

### চার্জ কেন চলে

::: concept পানির মতো ভাবো
দুটি পাত্র নিচে একটি নল দিয়ে জোড়া। এক পাত্রে পানি উঁচুতে, অন্যটিতে নিচুতে। নল খুললে পানি উঁচু দিক থেকে নিচু দিকে বয়, আর দুই পাত্রে পানির উচ্চতা সমান হলেই থেমে যায়। কোন পাত্রে মোট পানি বেশি, সেটি আসল কথা নয়। আসল কথা **উচ্চতার পার্থক্য**।

বিদ্যুতে পানির উচ্চতার জায়গায় আছে **বিভব** (potential), আর পানির জায়গায় আছে চার্জ।
:::

::: fig চিত্র: পানির উচ্চতার পার্থক্য যেমন পানি চালায়, বিভবের পার্থক্য তেমনি চার্জ চালায়
<svg viewBox="0 0 540 190" width="480" class="anim">
<g class="s1">
<text x="130" y="24" class="bn b tA" text-anchor="middle">উচ্চতা আলাদা: পানি বয়</text>
<rect x="30" y="64" width="70" height="90" class="nostroke" style="fill:#9ccdf5"/>
<path d="M30 44 V154 H100 V44" class="thick"/>
<rect x="160" y="124" width="70" height="30" class="nostroke" style="fill:#9ccdf5"/>
<path d="M160 44 V154 H230 V44" class="thick"/>
<rect x="99" y="134" width="62" height="12" class="nostroke" style="fill:#9ccdf5"/>
<line x1="100" y1="134" x2="160" y2="134" class=""/>
<line x1="100" y1="146" x2="160" y2="146" class=""/>
</g>
<g class="s2">
<line x1="106" y1="126" x2="152" y2="126" class="arrow sR thick"/>
<text x="130" y="178" class="bn small" text-anchor="middle">বেশি উচ্চতা থেকে কমের দিকে</text>
</g>
<g class="s3">
<text x="410" y="24" class="bn b tC" text-anchor="middle">উচ্চতা সমান: পানি থামে</text>
<rect x="310" y="94" width="70" height="60" class="nostroke" style="fill:#9ccdf5"/>
<path d="M310 44 V154 H380 V44" class="thick"/>
<rect x="440" y="94" width="70" height="60" class="nostroke" style="fill:#9ccdf5"/>
<path d="M440 44 V154 H510 V44" class="thick"/>
<rect x="379" y="134" width="62" height="12" class="nostroke" style="fill:#9ccdf5"/>
<line x1="380" y1="134" x2="440" y2="134" class=""/>
<line x1="380" y1="146" x2="440" y2="146" class=""/>
<line x1="310" y1="94" x2="510" y2="94" class="dash sC thin"/>
<text x="410" y="178" class="bn small" text-anchor="middle">পার্থক্য নেই, প্রবাহও নেই</text>
</g>
</svg>
:::

দুটি বস্তুর বিভব আলাদা হলে এবং তাদের পরিবাহী দিয়ে জুড়ে দিলে চার্জ (আধান) বেশি বিভবের বস্তু থেকে কম বিভবের বস্তুর দিকে যায়। দুটির বিভব সমান না হওয়া পর্যন্ত এই চলা থামে না।

::: formula বিদ্যুৎপ্রবাহ (Electric Current)
চার্জ বা আধানের প্রবাহকে **বিদ্যুৎপ্রবাহ** বা **তড়িৎপ্রবাহ** বলে।

- **শর্ত:** দুই প্রান্তের মধ্যে বিভব পার্থক্য থাকতে হবে।
- **দিক:** উৎসের বাইরে সব সময় বেশি বিভব থেকে কম বিভবের দিকে।
- **শেষ:** দুই বিভব সমান হলেই প্রবাহ বন্ধ।
:::

::: fig চিত্র ১১.০১: চার্জ দেওয়া গোলক A থেকে চার্জহীন গোলক B-তে বিদ্যুৎপ্রবাহ
<svg viewBox="0 0 560 240" width="520" class="anim">
<rect x="4" y="4" width="268" height="232" rx="10" class="fillW sG thin"/>
<rect x="288" y="4" width="268" height="232" rx="10" class="fillW sG thin"/>
<text x="138" y="26" class="bn b tR" text-anchor="middle">শুরুতে: বিভব সমান নয়</text>
<g class="s1">
<line x1="72" y1="150" x2="72" y2="178" class="sN thick"/>
<rect x="48" y="178" width="48" height="14" rx="3" class="fillN sN"/>
<circle cx="72" cy="106" r="44" class="fillGray sG"/>
<text x="72" y="54" class="lbl" text-anchor="middle">A</text>
<path d="M98 106 H108 M103 101 V111" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M88.9203 127.92 H98.9203 M93.9203 122.92 V132.92" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M67 137 H77 M72 132 V142" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M45.0797 127.92 H55.0797 M50.0797 122.92 V132.92" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M36 106 H46 M41 101 V111" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M45.0797 84.0797 H55.0797 M50.0797 79.0797 V89.0797" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M67 75 H77 M72 70 V80" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M88.9203 84.0797 H98.9203 M93.9203 79.0797 V89.0797" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M75.4853 114.485 H85.4853 M80.4853 109.485 V119.485" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M58.5147 114.485 H68.5147 M63.5147 109.485 V119.485" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M58.5147 97.5147 H68.5147 M63.5147 92.5147 V102.515" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M75.4853 97.5147 H85.4853 M80.4853 92.5147 V102.515" class="" style="stroke:#d92d20;stroke-width:2"/>
</g>
<g class="s2">
<line x1="204" y1="150" x2="204" y2="178" class="sN thick"/>
<rect x="180" y="178" width="48" height="14" rx="3" class="fillN sN"/>
<circle cx="204" cy="106" r="44" class="fillGray sG"/>
<text x="204" y="54" class="lbl" text-anchor="middle">B</text>
</g>
<g class="s3">
<path d="M116 106 C128 118 132.0 116 138.0 106 S148 96 160 106" class="sB thick"/>
</g>
<g class="s4">
<line x1="122" y1="84" x2="156" y2="84" class="arrow sR thick"/>
<text x="138" y="74" class="bn small tR" text-anchor="middle">চার্জ</text>
</g>
<g class="s2">
<text x="72" y="214" class="bn tR" text-anchor="middle">বেশি বিভব</text>
<text x="204" y="214" class="bn tA" text-anchor="middle">কম বিভব</text>
</g>
<g class="s5">
<text x="422" y="26" class="bn b tC" text-anchor="middle">মুহূর্ত পরে: বিভব সমান</text>
<line x1="356" y1="150" x2="356" y2="178" class="sN thick"/>
<rect x="332" y="178" width="48" height="14" rx="3" class="fillN sN"/>
<circle cx="356" cy="106" r="44" class="fillGray sG"/>
<text x="356" y="54" class="lbl" text-anchor="middle">A</text>
<path d="M351 106 H361 M356 101 V111" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M351 79 H361 M356 74 V84" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M376.679 97.6565 H386.679 M381.679 92.6565 V102.657" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M366.87 127.843 H376.87 M371.87 122.843 V132.843" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M335.13 127.843 H345.13 M340.13 122.843 V132.843" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M325.321 97.6565 H335.321 M330.321 92.6565 V102.657" class="" style="stroke:#d92d20;stroke-width:2"/>
<line x1="488" y1="150" x2="488" y2="178" class="sN thick"/>
<rect x="464" y="178" width="48" height="14" rx="3" class="fillN sN"/>
<circle cx="488" cy="106" r="44" class="fillGray sG"/>
<text x="488" y="54" class="lbl" text-anchor="middle">B</text>
<path d="M483 106 H493 M488 101 V111" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M483 79 H493 M488 74 V84" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M508.679 97.6565 H518.679 M513.679 92.6565 V102.657" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M498.87 127.843 H508.87 M503.87 122.843 V132.843" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M467.13 127.843 H477.13 M472.13 122.843 V132.843" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M457.321 97.6565 H467.321 M462.321 92.6565 V102.657" class="" style="stroke:#d92d20;stroke-width:2"/>
<path d="M400 106 C412 118 416.0 116 422.0 106 S432 96 444 106" class="sB thick"/>
</g>
<g class="s6">
<text x="422" y="214" class="bn tC" text-anchor="middle">বিভব সমান, তাই প্রবাহ নেই</text>
</g>
</svg>
:::

::: steps গোলক দুটিতে কী ঘটে
1. **বিভব তৈরি:** কাঠের স্ট্যান্ডে বসানো ধাতব গোলক A-কে ধনাত্মক চার্জ দেওয়া হলো। A-এর বিভব বাড়ল।
2. **সংযোগ:** চার্জহীন গোলক B-কে তার দিয়ে A-এর সাথে জোড়া হলো।
3. **প্রবাহ শুরু:** A-এর বিভব বেশি, B-এর কম। তাই চার্জ A থেকে B-তে যেতে শুরু করে।
4. **পার্থক্য কমে:** A-এর বিভব নামে, B-এর বিভব ওঠে।
5. **প্রবাহ শেষ:** মুহূর্তের মধ্যেই দুই বিভব সমান হয়, আর কোনো প্রবাহ থাকে না।
:::

::: tip স্ট্যান্ড কাঠের কেন?
কাঠ অপরিবাহী। তাই গোলকের চার্জ স্ট্যান্ড বেয়ে মাটিতে চলে যেতে পারে না, শুধু তার দিয়েই চলে।
:::

### প্রবাহ চালু রাখতে কী লাগে (পাঠ্যবই ১১.১.১)

গোলকের পরীক্ষায় প্রবাহ মুহূর্তেই ফুরিয়ে যায়। ধারক বা ক্যাপাসিটরেও একই ঘটনা। ধারকের দুটি সমান্তরাল ধাতব পাতে চার্জ জমিয়ে বিভব পার্থক্য গড়া যায়, কিন্তু পাত দুটি তার দিয়ে জুড়লে সব চার্জ নিমেষে বয়ে গিয়ে বিভব সমান হয়ে যায়।

অথচ ফ্যান বা বাতি চালাতে টানা প্রবাহ দরকার। তাই এমন একটি **উৎস** চাই, যেটি চার্জ বয়ে যেতে থাকলেও বিভব পার্থক্য কমতে দেয় না। এমন দুটি উৎস তোমার চেনা: **ব্যাটারি** ও **জেনারেটর**।

::: fig চিত্র: বিভব পার্থক্য বজায় রাখার দুটি উৎস
<svg viewBox="0 0 560 214" width="520" class="anim">
<g class="s1">
<rect x="4" y="4" width="268" height="206" rx="10" class="fillB sB"/>
<text x="138" y="28" class="bn b tB" text-anchor="middle">ব্যাটারি সেল</text>
<rect x="108" y="64" width="60" height="100" rx="5" class="fillGold sN"/>
<rect x="126" y="52" width="24" height="12" rx="2" class="fillGray sG"/>
<rect x="108" y="158" width="60" height="9" rx="2" class="fillGray sG"/>
<text x="138" y="86" class="big b" text-anchor="middle">+</text>
<text x="138" y="150" class="big b" text-anchor="middle">−</text>
<text x="138" y="118" class="bn small" text-anchor="middle">রাসায়নিক</text>
<text x="188" y="62" class="bn small" text-anchor="start">ধনাত্মক প্রান্ত</text>
<text x="188" y="168" class="bn small" text-anchor="start">ঋণাত্মক প্রান্ত</text>
<line x1="185" y1="58" x2="151" y2="58" class="lead"/>
<line x1="185" y1="163" x2="169" y2="163" class="lead"/>
<line x1="84" y1="58" x2="84" y2="163" class="arrow2 sR"/>
<line x1="78" y1="58" x2="120" y2="58" class="thin dash sG"/>
<line x1="78" y1="163" x2="106" y2="163" class="thin dash sG"/>
<text x="76" y="115" class="num tR" text-anchor="end">1.5 V</text>
<text x="138" y="195" class="bn small" text-anchor="middle">রাসায়নিক বিক্রিয়া পার্থক্য গড়ে</text>
</g>
<g class="s2">
<rect x="288" y="4" width="268" height="206" rx="10" class="fillA sA"/>
<text x="422" y="28" class="bn b tA" text-anchor="middle">জেনারেটর</text>
<circle cx="352" cy="110" r="34" class="fillW sA"/>
<text x="352" y="117" class="big b tA" text-anchor="middle">G</text>
<line x1="352" y1="76" x2="352" y2="58" class=""/>
<line x1="352" y1="58" x2="438" y2="58" class=""/>
<line x1="352" y1="144" x2="352" y2="163" class=""/>
<line x1="352" y1="163" x2="438" y2="163" class=""/>
<rect x="438" y="46" width="30" height="129" rx="6" class="fillW sG"/>
<circle cx="453" cy="58" r="5" class="fillRed nostroke"/>
<circle cx="453" cy="163" r="5" class="fillBlue nostroke"/>
<text x="476" y="63" class="bn small tR" text-anchor="start">বেশি বিভব</text>
<text x="476" y="168" class="bn small tA" text-anchor="start">কম বিভব</text>
<text x="422" y="195" class="bn small" text-anchor="middle">ঘুরে চলে, পার্থক্য বজায় রাখে</text>
</g>
</svg>
:::

::: compare ব্যাটারি বনাম জেনারেটর
| বৈশিষ্ট্য | ব্যাটারি সেল | জেনারেটর |
|---|---|---|
| বিভব পার্থক্য আসে | রাসায়নিক বিক্রিয়া থেকে | জেনারেটর ঘুরিয়ে, যান্ত্রিক শক্তি থেকে |
| কতক্ষণ চলে | রাসায়নিক দ্রব্য শেষ হওয়া পর্যন্ত | যতক্ষণ ঘোরানো হয় |
| সাধারণ মান | দুই প্রান্তে (pole) $1.5\,\mathrm{V}$ | বাসার লাইনে $220\,\mathrm{V}$ |
| সংযোগের দুটি জায়গা | ধনাত্মক ও ঋণাত্মক প্রান্ত | প্লাগ পয়েন্টের দুটি বিন্দু, একটির বিভব কম, অন্যটির বেশি |
| কোথায় দেখো | টর্চ, দেয়ালঘড়ি, রিমোট | স্কুল ও বাসার বিদ্যুৎ সরবরাহ |
:::

::: warn "ব্যাটারির চার্জ শেষ" কথাটির আসল মানে
সাধারণ ব্যাটারি চার্জের গুদাম নয়। চার্জ বইতে থাকলে তার ভেতরের **রাসায়নিক দ্রব্য** খরচ হয়। দ্রব্য ফুরালে সেটি আর বিভব পার্থক্য গড়তে পারে না, তাই প্রবাহও বন্ধ হয়।
:::
