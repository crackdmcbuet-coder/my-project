::: goals
- নিউটনের প্রথম সূত্র দিয়ে জড়তা কী ও বল কী, তা ব্যাখ্যা করতে পারবে।
- চারটি মৌলিক বলের প্রকৃতি এবং সাম্য ও অসাম্য বলের প্রভাব ব্যাখ্যা করতে পারবে।
- বেগের উপর বলের প্রভাব বিশ্লেষণ করতে এবং দ্বিতীয় সূত্র দিয়ে বল পরিমাপ করতে পারবে।
- তৃতীয় সূত্র দিয়ে ক্রিয়া ও প্রতিক্রিয়া বল ব্যাখ্যা করতে পারবে।
- ভরবেগের সংরক্ষণ সূত্র ও সংঘর্ষ ব্যাখ্যা করতে পারবে।
- নিরাপদ ভ্রমণে গতি ও বলের প্রভাব বিশ্লেষণ করতে পারবে।
- ঘর্ষণের প্রকারভেদ, বেগের উপর ঘর্ষণের প্রভাব, ঘর্ষণ কমানো-বাড়ানোর উপায় এবং জীবনে ঘর্ষণের ইতিবাচক দিক ব্যাখ্যা করতে পারবে।
:::

## ৩.১ জড়তা এবং বলের ধারণা: নিউটনের প্রথম গতি সূত্র

গোলের দিকে ছুটে আসা ফুটবল গোলরক্ষকের হাতে লেগে থেমে গেল। বলটির বেগ বদলাল কেন? কারণ গোলরক্ষকের হাত তার উপর **বল (force)** প্রয়োগ করেছে। আগের অধ্যায়ে তুমি বেগ আর বেগের পরিবর্তন মাপতে শিখেছ; এই অধ্যায়ে শিখবে সেই পরিবর্তনের *কারণ*। আইজ্যাক নিউটনের তিনটি সূত্র এই গল্পের মূল কাঠামো।

::: tree এক নজরে পুরো অধ্যায়
- **বল**
  - **বল কী?** — প্রথম সূত্র
    - **জড়তা** — স্থিতি ও গতি জড়তা
    - **মৌলিক বল** — মোট চারটি
    - **সাম্য ও অসাম্য** — লব্ধি শূন্য কি না
  - **বল কত?** — দ্বিতীয় সূত্র
    - **ভরবেগ** — $\vec p=m\vec v$, সংঘর্ষ
    - **সূত্র** — $\vec F=m\vec a$
    - **মহাকর্ষ বল** — ওজন ও পতন
  - **বল জোড়ায় আসে** — তৃতীয় সূত্র
    - **ক্রিয়া ও প্রতিক্রিয়া** — যেমন হাঁটার সময়
  - **ঘর্ষণ বল** — গতিতে বাধা
    - **প্রকারভেদ** — স্থিতি, গতি, আবর্ত
    - **নিয়ন্ত্রণ** — কমানো ও বাড়ানো
:::

### নিউটনের প্রথম সূত্র (Newton's First Law of Motion)

::: concept বস্তু নিজে থেকে কিছু বদলায় না
টেবিলে রাখা বই নিজে থেকে হাঁটা শুরু করে না। একইভাবে, একটা চলন্ত বস্তুও নিজে থেকে থামে না, জোরে ছোটে না, বাঁকও নেয় না। বস্তুর বেগে কোনো পরিবর্তন দেখলেই বুঝবে, বাইরে থেকে কেউ বা কিছু তার উপর বল প্রয়োগ করেছে।
:::

::: formula নিউটনের প্রথম সূত্র
বল প্রয়োগ না করলে

- স্থির বস্তু **স্থির থাকবে**, এবং
- সমবেগে চলতে থাকা বস্তু **সমবেগে চলতে থাকবে**।
:::

::: fig চিত্র: প্রথম সূত্রের দুটি অংশ (ওয়েব সংস্করণে ধাপে ধাপে দেখা যায়)
<svg viewBox="0 0 560 244" width="520" class="anim">
<text x="10" y="24" class="bn b tA" text-anchor="start">স্থির বস্তু</text>
<line x1="120" y1="70" x2="270" y2="70"/>
<line x1="195" y1="70" x2="195" y2="78" class="hl"/>
<rect x="175" y="44" width="40" height="26" rx="4" class="fillA sA"/>
<text x="195" y="94" class="bn small" text-anchor="middle">এখন</text>
<text x="315" y="62" class="bn small tA s1" text-anchor="middle">বল নেই</text>
<line x1="360" y1="70" x2="510" y2="70" class="s2"/>
<line x1="435" y1="70" x2="435" y2="78" class="hl s2"/>
<rect x="415" y="44" width="40" height="26" rx="4" class="fillA sA s2"/>
<text x="435" y="94" class="bn small s2" text-anchor="middle">পরেও একই জায়গায়</text>
<text x="10" y="128" class="bn b tC" text-anchor="start">সমবেগে চলা বস্তু</text>
<line x1="20" y1="185" x2="540" y2="185" class=""/>
<rect x="40" y="159" width="40" height="26" rx="4" class="fillC sC s3"/>
<line x1="84" y1="172" x2="130" y2="172" class="arrow sC s3"/>
<text x="107" y="160" class="lbl s3" text-anchor="middle">v</text>
<text x="60" y="204" class="num s3" text-anchor="middle">0 s</text>
<rect x="160" y="159" width="40" height="26" rx="4" class="fillC sC s4"/>
<line x1="204" y1="172" x2="250" y2="172" class="arrow sC s4"/>
<text x="227" y="160" class="lbl s4" text-anchor="middle">v</text>
<text x="180" y="204" class="num s4" text-anchor="middle">1 s</text>
<rect x="280" y="159" width="40" height="26" rx="4" class="fillC sC s5"/>
<line x1="324" y1="172" x2="370" y2="172" class="arrow sC s5"/>
<text x="347" y="160" class="lbl s5" text-anchor="middle">v</text>
<text x="300" y="204" class="num s5" text-anchor="middle">2 s</text>
<rect x="400" y="159" width="40" height="26" rx="4" class="fillC sC s6"/>
<line x1="444" y1="172" x2="490" y2="172" class="arrow sC s6"/>
<text x="467" y="160" class="lbl s6" text-anchor="middle">v</text>
<text x="420" y="204" class="num s6" text-anchor="middle">3 s</text>
<text x="280" y="232" class="bn small s7" text-anchor="middle">সমান সময়ে সমান দূরত্ব, একই দিকে: বেগ বদলায়নি</text>
</svg>
:::

**সমবেগ মানে কী?** বেগ একটি ভেক্টর রাশি, তার মান ও দিক দুটোই আছে। তাই সমবেগে চলতে হলে দুটো শর্তই মানতে হবে।

::: cards সমবেগের দুই শর্ত
- **মান একই**
  দ্রুতি বাড়বে না, কমবেও না: সমদ্রুতি।
- **দিক একই**
  বাঁক নেওয়া চলবে না: চলতে হবে সরলরেখায়।
:::

::: warn সমদ্রুতি আর সমবেগ এক নয়
বৃত্তাকার পথে সমান দ্রুতিতে ঘুরলেও প্রতি মুহূর্তে দিক বদলায়, তাই বেগও বদলায়। প্রথম সূত্র অনুযায়ী সেখানে নিশ্চয়ই বল কাজ করছে।
:::

### একটি পুরোনো ভুল ধারণা

সূত্রের প্রথম অংশ মেনে নিতে কারো অসুবিধা হয় না। গোল বাধে দ্বিতীয় অংশে। মেঝেতে মার্বেল গড়িয়ে দিলে সেটা একসময় থেমে যায়, অথচ মনে হয় কেউ তাকে থামায়নি। তাহলে কি চালু রাখতে হলে সারাক্ষণ ঠেলতে হয়?

না। থেমে যাওয়াটাই প্রমাণ যে মার্বেলের উপর বল কাজ করেছে। সেই বল হলো **ঘর্ষণ** আর **বাতাসের বাধা**। এরা বেগের **বিপরীত দিকে** কাজ করে, তাই বেগ কমতে কমতে শূন্য হয়।

::: fig চিত্র: একই বেগে গড়ানো দুটি বল; বাধা থাকলে থামে, না থাকলে চলতেই থাকে
<svg viewBox="0 0 560 248" width="520" class="anim">
<text x="10" y="22" class="bn b tB" text-anchor="start">বাস্তব মেঝে: ঘর্ষণ ও বাতাসের বাধা আছে</text>
<rect x="20" y="86" width="520" height="8" rx="0" class="fillN sN"/>
<circle cx="50" cy="74" r="12" class="fillB sB s1"/>
<text x="50" y="112" class="num small s1" text-anchor="middle">0 s</text>
<circle cx="175" cy="74" r="12" class="fillB sB s2"/>
<text x="175" y="112" class="num small s2" text-anchor="middle">1 s</text>
<circle cx="250" cy="74" r="12" class="fillB sB s3"/>
<text x="250" y="112" class="num small s3" text-anchor="middle">2 s</text>
<circle cx="275" cy="74" r="12" class="fillB sB s4"/>
<text x="275" y="112" class="num small s4" text-anchor="middle">3 s</text>
<line x1="270" y1="54" x2="228" y2="54" class="arrow hl s2"/>
<text x="278" y="58" class="bn small tB s2" text-anchor="start">ঘর্ষণ বল (বেগের উল্টো দিকে)</text>
<text x="300" y="78" class="bn small s4" text-anchor="start">এখানে থেমে গেল</text>
<text x="10" y="152" class="bn b tC" text-anchor="start">কল্পনার মেঝে: কোনো বাধা নেই</text>
<line x1="20" y1="216" x2="540" y2="216" class=""/>
<circle cx="50" cy="204" r="12" class="fillC sC s5"/>
<text x="50" y="236" class="num small s5" text-anchor="middle">0 s</text>
<circle cx="200" cy="204" r="12" class="fillC sC s6"/>
<text x="200" y="236" class="num small s6" text-anchor="middle">1 s</text>
<circle cx="350" cy="204" r="12" class="fillC sC s7"/>
<text x="350" y="236" class="num small s7" text-anchor="middle">2 s</text>
<circle cx="500" cy="204" r="12" class="fillC sC s8"/>
<text x="500" y="236" class="num small s8" text-anchor="middle">3 s</text>
<line x1="516" y1="204" x2="554" y2="204" class="arrow sC s9"/>
<text x="516" y="184" class="bn small tC s9" text-anchor="middle">চলতেই থাকে</text>
</svg>
:::

উপরের ছবিতে লক্ষ করো: বাধা থাকলে প্রতি সেকেন্ডে পার হওয়া দূরত্ব কমে আসে, আর বাধা না থাকলে তা সমান থাকে।

::: compare ভুল ধারণা বনাম প্রথম সূত্র
| প্রশ্ন | ভুল ধারণা | প্রথম সূত্র যা বলে |
|---|---|---|
| সমবেগে চলতে কি বল লাগে? | সারাক্ষণ বল দিতে হয় | বাধা না থাকলে বল লাগে না |
| চলন্ত বস্তু থামে কেন? | নিজে থেকেই থামে | ঘর্ষণ ও বাতাসের বাধা থামায় |
| বলের কাজ কী? | গতি বজায় রাখা | বেগের পরিবর্তন করা |
| কোনো বাধা না থাকলে? | তবু একসময় থামবে | অনন্তকাল সমবেগে চলবে |
:::

::: warn তাহলে সাইকেলে প্যাডেল করি কেন?
সমতল রাস্তায় সমবেগে সাইকেল চালাতেও প্যাডেল করতে হয়। এই বল বেগ ধরে রাখার জন্য নয়; ঘর্ষণ আর বাতাসের বাধাকে কাটাকাটি করার জন্য। দুটি বল কাটাকাটি হলে লব্ধি শূন্য হয়, আর তখন বস্তু এমনভাবে চলে যেন কোনো বলই নেই।
:::

### ৩.১.১ জড়তা (Inertia)

::: concept বস্তুর "যেমন আছি তেমন থাকি" স্বভাব
শীতের সকালে লেপের নিচ থেকে উঠতে ইচ্ছে করে না, আবার খেলা জমে গেলে থামতে ইচ্ছে করে না। বস্তুর স্বভাবটাও অনেকটা এমন: স্থির থাকলে স্থিরই থাকতে চায়, চলতে থাকলে চলতেই চায়।
:::

::: formula জড়তা (Inertia)
বল প্রয়োগ না করা পর্যন্ত স্থির বস্তুর স্থির থাকতে চাওয়ার কিংবা গতিশীল বস্তুর গতিশীল থাকতে চাওয়ার যে বৈশিষ্ট্য, তাকে **জড়তা** বলে।
:::

::: tree জড়তার দুই রূপ
- **জড়তা**
  - **স্থিতি জড়তা** — স্থির বস্তুর স্থির থাকতে চাওয়া
    - **উদাহরণ** — হঠাৎ গাড়ি চললে পেছনে হেলে পড়া
  - **গতি জড়তা** — গতিশীল বস্তুর গতিশীল থাকতে চাওয়া
    - **উদাহরণ** — চলন্ত বাস থেকে নামতে গিয়ে হুমড়ি খাওয়া
:::

#### স্থিতি জড়তা: হঠাৎ বাস চললে পেছনে হেলা

::: fig চিত্র: স্থিতি জড়তা; বাস সামনে চলল, যাত্রীর উপরের অংশ পিছিয়ে রইল
<svg viewBox="0 0 560 262" width="530" class="anim">
<text x="125" y="20" class="bn b" text-anchor="middle">১. বাস থেমে আছে</text>
<text x="410" y="20" class="bn b s1" text-anchor="middle">২. বাস হঠাৎ চলতে শুরু করল</text>
<rect x="20" y="70" width="210" height="120" rx="10" class="fillY " style="stroke:#b98a00"/>
<rect x="30" y="82" width="164" height="96" rx="4" class="fillW thin "/>
<rect x="200" y="84" width="22" height="50.4" rx="4" class="fillA thin "/>
<circle cx="62" cy="194" r="13" class="fillGray "/>
<circle cx="62" cy="194" r="4" class="dot "/>
<circle cx="188" cy="194" r="13" class="fillGray "/>
<circle cx="188" cy="194" r="4" class="dot "/>
<line x1="94" y1="176" x2="100" y2="144" class="" style="stroke:#2f6fd0;stroke-width:7;stroke-linecap:round"/>
<line x1="106" y1="176" x2="100" y2="144" class="" style="stroke:#2f6fd0;stroke-width:7;stroke-linecap:round"/>
<line x1="100" y1="144" x2="100" y2="112" class="" style="stroke:#e8833a;stroke-width:14;stroke-linecap:round"/>
<line x1="100" y1="112" x2="111" y2="136" class="" style="stroke:#c9682a;stroke-width:5;stroke-linecap:round"/>
<circle cx="100.0" cy="97.0" r="9" class="" style="fill:#f3c9a0;stroke:#8a5a32"/>
<line x1="10" y1="208" x2="245" y2="208" class=""/>
<rect x="305" y="70" width="210" height="120" rx="10" class="fillY s1" style="stroke:#b98a00"/>
<rect x="315" y="82" width="164" height="96" rx="4" class="fillW thin s1"/>
<rect x="485" y="84" width="22" height="50.4" rx="4" class="fillA thin s1"/>
<circle cx="347" cy="194" r="13" class="fillGray s1"/>
<circle cx="347" cy="194" r="4" class="dot s1"/>
<circle cx="473" cy="194" r="13" class="fillGray s1"/>
<circle cx="473" cy="194" r="4" class="dot s1"/>
<line x1="394" y1="176" x2="400" y2="144" class="s2" style="stroke:#2f6fd0;stroke-width:7;stroke-linecap:round"/>
<line x1="406" y1="176" x2="400" y2="144" class="s2" style="stroke:#2f6fd0;stroke-width:7;stroke-linecap:round"/>
<line x1="400" y1="144" x2="385.972" y2="115.239" class="s3" style="stroke:#e8833a;stroke-width:14;stroke-linecap:round"/>
<line x1="385.972" y1="115.239" x2="406.38" y2="131.988" class="s3" style="stroke:#c9682a;stroke-width:5;stroke-linecap:round"/>
<circle cx="379.4" cy="101.8" r="9" class="s3" style="fill:#f3c9a0;stroke:#8a5a32"/>
<line x1="290" y1="208" x2="550" y2="208" class=""/>
<text x="125" y="232" class="bn small" text-anchor="middle">পুরো শরীর স্থির</text>
<line x1="455" y1="226" x2="535" y2="226" class="arrow sC s1"/>
<text x="448" y="231" class="bn small tC s1" text-anchor="end">বাসের গতির দিক</text>
<line x1="381.972" y1="109.239" x2="340" y2="56" class="lead s3"/>
<text x="292" y="50" class="bn small tB s3" text-anchor="start">উপরের অংশ স্থির থাকতে চায়</text>
<line x1="409" y1="166" x2="424" y2="152" class="lead s2"/>
<text x="426" y="146" class="bn small tA s2" text-anchor="start">নিচের</text>
<text x="426" y="161" class="bn small tA s2" text-anchor="start">অংশ চলে</text>
<line x1="373.972" y1="137.239" x2="347.972" y2="137.239" class="arrow hl s4"/>
<text x="410" y="252" class="bn small b s4" text-anchor="middle">ফল: যাত্রী পেছনে হেলে পড়ে</text>
</svg>
:::

::: steps কী ঘটল, পরপর
1. **শুরুতে:** বাস ও যাত্রী দুজনেই স্থির।
2. **বাস চলল:** শরীরের নিচের অংশ বাসের সাথে লেগে আছে, তাই সেটাও সাথে সাথে চলতে শুরু করে।
3. **উপরের অংশ:** স্থিতি জড়তার কারণে সেটা আগের জায়গাতেই স্থির থাকতে চায়।
4. **ফল:** নিচের অংশ এগিয়ে যায়, উপরের অংশ পিছিয়ে থাকে; যাত্রী পেছনে হেলে পড়ে।
:::

#### গতি জড়তা: চলন্ত বাস থেকে নামতে গিয়ে আছাড়

::: fig চিত্র: গতি জড়তা; পা থেমে গেল, শরীরের উপরের অংশ তখনো ছুটছে
<svg viewBox="0 0 560 246" width="530" class="anim">
<text x="125" y="20" class="bn b" text-anchor="middle">১. চলন্ত বাসের ভেতরে</text>
<text x="410" y="20" class="bn b s2" text-anchor="middle">২. মাটিতে পা দেওয়ার মুহূর্তে</text>
<rect x="20" y="70" width="210" height="120" rx="10" class="fillY " style="stroke:#b98a00"/>
<rect x="30" y="82" width="164" height="96" rx="4" class="fillW thin "/>
<rect x="200" y="84" width="22" height="50.4" rx="4" class="fillA thin "/>
<circle cx="62" cy="194" r="13" class="fillGray "/>
<circle cx="62" cy="194" r="4" class="dot "/>
<circle cx="188" cy="194" r="13" class="fillGray "/>
<circle cx="188" cy="194" r="4" class="dot "/>
<line x1="10" y1="208" x2="260" y2="208" class=""/>
<line x1="79" y1="176" x2="85" y2="144" class="" style="stroke:#2f6fd0;stroke-width:7;stroke-linecap:round"/>
<line x1="91" y1="176" x2="85" y2="144" class="" style="stroke:#2f6fd0;stroke-width:7;stroke-linecap:round"/>
<line x1="85" y1="144" x2="85" y2="112" class="" style="stroke:#e8833a;stroke-width:14;stroke-linecap:round"/>
<line x1="85" y1="112" x2="96" y2="136" class="" style="stroke:#c9682a;stroke-width:5;stroke-linecap:round"/>
<circle cx="85.0" cy="97.0" r="9" class="" style="fill:#f3c9a0;stroke:#8a5a32"/>
<line x1="104" y1="112" x2="150" y2="112" class="arrow hl s1"/>
<line x1="104" y1="164" x2="150" y2="164" class="arrow aux s1"/>
<text x="125" y="232" class="bn small s1" text-anchor="middle">পুরো শরীর বাসের সাথে গতিশীল</text>
<line x1="290" y1="208" x2="550" y2="208" class=""/>
<line x1="382.5" y1="206" x2="390" y2="165.5" class="s2" style="stroke:#2f6fd0;stroke-width:8.75;stroke-linecap:round"/>
<line x1="397.5" y1="206" x2="390" y2="165.5" class="s2" style="stroke:#2f6fd0;stroke-width:8.75;stroke-linecap:round"/>
<line x1="390" y1="165.5" x2="414.626" y2="133.98" class="s2" style="stroke:#e8833a;stroke-width:17.5;stroke-linecap:round"/>
<line x1="414.626" y1="133.98" x2="406.992" y2="166.085" class="s2" style="stroke:#c9682a;stroke-width:6.25;stroke-linecap:round"/>
<circle cx="426.2" cy="119.2" r="11.25" class="s2" style="fill:#f3c9a0;stroke:#8a5a32"/>
<line x1="442.17" y1="119.204" x2="492.17" y2="119.204" class="arrow hl s3"/>
<text x="440.17" y="85.2044" class="bn small tB s3" text-anchor="start">উপরের অংশ</text>
<text x="440.17" y="100.204" class="bn small tB s3" text-anchor="start">তখনো ছুটছে</text>
<line x1="384" y1="190" x2="352" y2="176" class="lead s2"/>
<text x="348" y="168" class="bn small tA s2" text-anchor="end">নিচের অংশ</text>
<text x="348" y="183" class="bn small tA s2" text-anchor="end">থেমে গেছে</text>
<text x="410" y="232" class="bn small b s4" text-anchor="middle">ফল: সামনে হুমড়ি খেয়ে পড়ে</text>
</svg>
:::

::: steps কী ঘটল, পরপর
1. **বাসের ভেতরে:** মানুষটির পুরো শরীর বাসের সমান বেগে গতিশীল।
2. **মাটিতে পা:** মাটি ছোঁয়ামাত্র শরীরের নিচের অংশ থেমে যায়।
3. **উপরের অংশ:** গতি জড়তার কারণে সেটা তখনো সামনে ছুটছে।
4. **ফল:** মানুষটি বাসের গতির দিকে, অর্থাৎ সামনে হুমড়ি খেয়ে পড়ে।
:::

::: compare স্থিতি জড়তা বনাম গতি জড়তা
| বৈশিষ্ট্য | স্থিতি জড়তা | গতি জড়তা |
|---|---|---|
| কার থাকে | স্থির বস্তুর | গতিশীল বস্তুর |
| কী চায় | স্থির থাকতে | একই বেগে চলতে |
| কখন টের পাই | স্থির বস্তু হঠাৎ চললে | চলন্ত বস্তু হঠাৎ থামলে |
| যাত্রী কোন দিকে হেলে | পেছনে | সামনে |
| শরীরের কোন অংশ আগে বদলায় | নিচের অংশ চলতে শুরু করে | নিচের অংশ থেমে যায় |
| উদাহরণ | কার্ড সরালে মুদ্রা গ্লাসে পড়া | চলন্ত ট্রেন থেকে নামতে আছাড় |
:::

::: tip মনে রাখার উপায়
**"চললে পেছনে, থামলে সামনে।"** হঠাৎ *চললে* স্থিতি জড়তা, শরীর *পেছনে*। হঠাৎ *থামলে* গতি জড়তা, শরীর *সামনে*।
:::

::: task নিজে করো: গ্লাস, কার্ড ও মুদ্রা (পাঠ্যবই পৃষ্ঠা ৬৫)
**যা করবে:** গ্লাসের মুখে একটা কার্ড রাখো, কার্ডের উপর একটা ধাতব মুদ্রা। এবার কার্ডটিকে পাশ থেকে জোরে টোকা দিয়ে সরিয়ে দাও। মুদ্রাটি গ্লাসের ভেতরে পড়ে কেন?

::: fig চিত্র: গ্লাস-কার্ড-মুদ্রা পরীক্ষার তিন ধাপ
<svg viewBox="0 0 570 240" width="530" class="anim">
<text x="95" y="20" class="bn b" text-anchor="middle">১. সাজাও</text>
<text x="285" y="20" class="bn b s1" text-anchor="middle">২. টোকা দাও</text>
<text x="475" y="20" class="bn b s3" text-anchor="middle">৩. মুদ্রা পড়ে</text>
<path d="M70 90 L80 190 H130 L140 90" class="fillA sA " style="fill-opacity:.55"/>
<rect x="55" y="84" width="100" height="6" rx="1" class="fillRed"/>
<ellipse cx="105" cy="79" rx="13" ry="4.5" class="fillGold "/>
<line x1="101" y1="75" x2="72" y2="52" class="lead"/>
<text x="66" y="48" class="bn small" text-anchor="middle">মুদ্রা</text>
<line x1="143" y1="84" x2="158" y2="62" class="lead"/>
<text x="160" y="56" class="bn small" text-anchor="middle">কার্ড</text>
<line x1="76" y1="150" x2="44" y2="158" class="lead"/>
<text x="40" y="162" class="bn small" text-anchor="end">গ্লাস</text>
<path d="M240 90 L250 190 H300 L310 90" class="fillA sA s1" style="fill-opacity:.55"/>
<rect x="296" y="84" width="100" height="6" rx="1" class="fillRed s2"/>
<ellipse cx="275" cy="79" rx="13" ry="4.5" class="fillGold s2"/>
<line x1="190" y1="87" x2="226" y2="87" class="arrow hl s1"/>
<text x="206" y="74" class="bn small tB s1" text-anchor="middle">টোকা</text>
<line x1="325" y1="70" x2="368" y2="70" class="arrow sR s2"/>
<text x="345" y="58" class="bn small s2" text-anchor="middle">কার্ড সরে যায়</text>
<text x="275" y="60" class="bn small tC s2" text-anchor="middle">মুদ্রা স্থির</text>
<path d="M430 90 L440 190 H490 L500 90" class="fillA sA s3" style="fill-opacity:.55"/>
<rect x="505" y="196" width="50" height="6" class="fillRed s3"/>
<line x1="465" y1="84" x2="465" y2="172" class="arrow dash s4"/>
<ellipse cx="465" cy="183" rx="13" ry="4.5" class="fillGold s4"/>
<line x1="20" y1="203" x2="560" y2="203" class=""/>
<text x="95" y="226" class="bn small" text-anchor="middle">সবকিছু স্থির</text>
<text x="285" y="226" class="bn small s2" text-anchor="middle">বল পড়ল শুধু কার্ডে</text>
<text x="465" y="226" class="bn small s4" text-anchor="middle">নিচে কার্ড নেই, তাই পতন</text>
</svg>
:::

::: sol
**যা দেখবে:** কার্ডটি ছিটকে যায়, কিন্তু মুদ্রা কার্ডের সাথে যায় না; সোজা গ্লাসের ভেতরে পড়ে।

**কারণ:**

১. টোকার বল পড়েছে কার্ডের উপর, মুদ্রার উপর নয়। তাই কার্ড হঠাৎ গতিশীল হয়।

২. মুদ্রাটি স্থির ছিল। স্থিতি জড়তার কারণে সে নিজের জায়গায় স্থির থাকতে চায়।

৩. কার্ড খুব দ্রুত সরে যায়, তাই কার্ডের সামান্য ঘর্ষণ মুদ্রাকে প্রায় সরাতেই পারে না।

৪. নিচে কার্ড না থাকায় মাধ্যাকর্ষণ বলের টানে মুদ্রা গ্লাসে পড়ে।

**সিদ্ধান্ত:** মুদ্রার গ্লাসে পড়া স্থিতি জড়তার প্রমাণ।
:::
:::

::: tip পরীক্ষাটি সফল করতে
কার্ড **ধীরে** টানলে মুদ্রাও কার্ডের সাথে চলে আসবে, কারণ তখন ঘর্ষণ বল মুদ্রাকে টেনে নেওয়ার যথেষ্ট সময় পায়। তাই টোকা হতে হবে জোরে ও দ্রুত।
:::
