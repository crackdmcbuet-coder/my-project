## ১০.৭ ধারক

বিভব কাকে বলে, তা আগের অংশে জেনেছ। এবার প্রশ্ন হলো: কোনো ধাতব বস্তুতে চার্জ দিলে তার বিভব **কতটুকু** বাড়বে? সব বস্তুতে কি সমান বাড়বে? এই প্রশ্নের উত্তর থেকেই আসে **ধারকত্ব (capacitance)**, আর চার্জ ও শক্তি জমিয়ে রাখার যন্ত্র **ধারক (capacitor)**।

### পরিবাহীতে চার্জ দিলে কী হয়

ধাতু বা অন্য কোনো পরিবাহীতে চার্জ দিলে সেটি আহিত (charged) হয়। পরিবাহীর ভেতর চার্জ সহজে চলতে পারে। দুই জায়গার বিভব আলাদা হলে বেশি বিভবের জায়গা থেকে কম বিভবের জায়গায় ধনাত্মক চার্জ সরে যায় (আসলে ধাতুতে ইলেকট্রন চলে উল্টো দিকে), যতক্ষণ না সব জায়গার বিভব সমান হয়।

::: concept থালার পানির মতো
থালার এক কোনায় পানি ঢাললে পানি উঁচু হয়ে জমে থাকে না। গড়িয়ে গিয়ে সবখানে একই উচ্চতায় এসে থামে। পরিবাহীতে চার্জও তেমন: ছড়িয়ে পড়ে, আর সবখানে **একই বিভব** হলে থেমে যায়।
:::

::: formula সমবিভব (equipotential)
কোনো বস্তুর সব বিন্দুর বিভব সমান হলে বস্তুটি সমবিভব। পরিবাহীতে চার্জ দিলে পরিবাহীটি আহিত হয় এবং সমবিভব প্রাপ্ত হয়।
:::

::: fig চিত্র: আহিত পরিবাহীর সব জায়গায় বিভব সমান, একে বলে সমবিভব
<svg viewBox="0 0 540 246" width="480" class="anim">
<circle cx="200" cy="120" r="72" class="fillA sA"/>
<g class="s1"><circle cx="258.921" cy="135.788" r="7" class="fillRed nostroke"/><line x1="254.931" y1="135.788" x2="262.911" y2="135.788" style="stroke:#fff;stroke-width:1.8"/><line x1="258.921" y1="131.798" x2="258.921" y2="139.778" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="243.134" cy="163.134" r="7" class="fillRed nostroke"/><line x1="239.144" y1="163.134" x2="247.124" y2="163.134" style="stroke:#fff;stroke-width:1.8"/><line x1="243.134" y1="159.144" x2="243.134" y2="167.124" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="215.788" cy="178.921" r="7" class="fillRed nostroke"/><line x1="211.798" y1="178.921" x2="219.778" y2="178.921" style="stroke:#fff;stroke-width:1.8"/><line x1="215.788" y1="174.931" x2="215.788" y2="182.911" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="184.212" cy="178.921" r="7" class="fillRed nostroke"/><line x1="180.222" y1="178.921" x2="188.202" y2="178.921" style="stroke:#fff;stroke-width:1.8"/><line x1="184.212" y1="174.931" x2="184.212" y2="182.911" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="156.866" cy="163.134" r="7" class="fillRed nostroke"/><line x1="152.876" y1="163.134" x2="160.856" y2="163.134" style="stroke:#fff;stroke-width:1.8"/><line x1="156.866" y1="159.144" x2="156.866" y2="167.124" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="141.079" cy="135.788" r="7" class="fillRed nostroke"/><line x1="137.089" y1="135.788" x2="145.069" y2="135.788" style="stroke:#fff;stroke-width:1.8"/><line x1="141.079" y1="131.798" x2="141.079" y2="139.778" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="141.079" cy="104.212" r="7" class="fillRed nostroke"/><line x1="137.089" y1="104.212" x2="145.069" y2="104.212" style="stroke:#fff;stroke-width:1.8"/><line x1="141.079" y1="100.222" x2="141.079" y2="108.202" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="156.866" cy="76.8665" r="7" class="fillRed nostroke"/><line x1="152.876" y1="76.8665" x2="160.856" y2="76.8665" style="stroke:#fff;stroke-width:1.8"/><line x1="156.866" y1="72.8765" x2="156.866" y2="80.8565" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="184.212" cy="61.0785" r="7" class="fillRed nostroke"/><line x1="180.222" y1="61.0785" x2="188.202" y2="61.0785" style="stroke:#fff;stroke-width:1.8"/><line x1="184.212" y1="57.0885" x2="184.212" y2="65.0685" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="215.788" cy="61.0785" r="7" class="fillRed nostroke"/><line x1="211.798" y1="61.0785" x2="219.778" y2="61.0785" style="stroke:#fff;stroke-width:1.8"/><line x1="215.788" y1="57.0885" x2="215.788" y2="65.0685" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="243.134" cy="76.8665" r="7" class="fillRed nostroke"/><line x1="239.144" y1="76.8665" x2="247.124" y2="76.8665" style="stroke:#fff;stroke-width:1.8"/><line x1="243.134" y1="72.8765" x2="243.134" y2="80.8565" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="258.921" cy="104.212" r="7" class="fillRed nostroke"/><line x1="254.931" y1="104.212" x2="262.911" y2="104.212" style="stroke:#fff;stroke-width:1.8"/><line x1="258.921" y1="100.222" x2="258.921" y2="108.202" style="stroke:#fff;stroke-width:1.8"/></g>
<circle cx="200" cy="80" r="3.5" class="dot s2"/>
<text x="188" y="85" class="lbl s2" text-anchor="middle">A</text>
<line x1="204" y1="80" x2="344" y2="50" class="lead s3"/>
<rect x="346" y="33" width="150" height="34" rx="8" class="fillC sC s3"/>
<text x="421" y="55" class="bn s3" text-anchor="middle">বিভব = V</text>
<circle cx="176" cy="132" r="3.5" class="dot s2"/>
<text x="164" y="137" class="lbl s2" text-anchor="middle">B</text>
<line x1="180" y1="132" x2="344" y2="120" class="lead s3"/>
<rect x="346" y="103" width="150" height="34" rx="8" class="fillC sC s3"/>
<text x="421" y="125" class="bn s3" text-anchor="middle">বিভব = V</text>
<circle cx="222" cy="142" r="3.5" class="dot s2"/>
<text x="210" y="147" class="lbl s2" text-anchor="middle">C</text>
<line x1="226" y1="142" x2="344" y2="190" class="lead s3"/>
<rect x="346" y="173" width="150" height="34" rx="8" class="fillC sC s3"/>
<text x="421" y="195" class="bn s3" text-anchor="middle">বিভব = V</text>
<text x="66" y="116" class="bn" text-anchor="middle">আহিত ধাতব</text>
<text x="66" y="136" class="bn" text-anchor="middle">গোলক</text>
<line x1="104" y1="120" x2="128" y2="120" class="lead"/>
<text x="270" y="232" class="bn b s4" text-anchor="middle">A, B, C সব জায়গায় একই বিভব, তাই চার্জ আর চলে না</text>
</svg>
:::

### আশপাশের বস্তুরও প্রভাব আছে

একটি ধাতব বস্তুর কাছে আরেকটি আহিত বস্তু আনলে ধাতব বস্তুটিতে **আবিষ্ট চার্জ** তৈরি হয় (১০.৩ অংশে বৈদ্যুতিক আবেশ মনে করো)। কাছের আহিত বস্তুটির তড়িৎ ক্ষেত্র ধাতব বস্তুটির বিভবও বদলে দেয়। তাই পরিবাহীর বিভব শুধু তার নিজের চার্জের ওপর নয়, **চারপাশে কী আছে** তার ওপরও নির্ভর করে।

::: fig চিত্র: কাছে আহিত বস্তু আনলে পরিবাহীতে আবিষ্ট চার্জ তৈরি হয় এবং তার বিভব বদলায়
<svg viewBox="0 0 540 200" width="500" class="anim">
<text x="130" y="22" class="bn b" text-anchor="middle">ক. আশপাশে কিছু নেই</text>
<text x="404" y="22" class="bn b s1" text-anchor="middle">খ. কাছে আহিত বস্তু</text>
<line x1="262" y1="10" x2="262" y2="196" class="thin dash"/>
<rect x="60" y="66" width="140" height="56" rx="28" class="fillGray"/>
<text x="130" y="99" class="bn" text-anchor="middle">ধাতব দণ্ড</text>
<rect x="70" y="150" width="120" height="32" rx="8" class="fillA sA"/>
<text x="130" y="171" class="bn" text-anchor="middle">বিভব শূন্য</text>
<circle cx="310" cy="94" r="30" class="fillR sR s1"/>
<g class="s1"><circle cx="300" cy="84" r="7" class="fillRed nostroke"/><line x1="296.01" y1="84" x2="303.99" y2="84" style="stroke:#fff;stroke-width:1.8"/><line x1="300" y1="80.01" x2="300" y2="87.99" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="320" cy="84" r="7" class="fillRed nostroke"/><line x1="316.01" y1="84" x2="323.99" y2="84" style="stroke:#fff;stroke-width:1.8"/><line x1="320" y1="80.01" x2="320" y2="87.99" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="300" cy="104" r="7" class="fillRed nostroke"/><line x1="296.01" y1="104" x2="303.99" y2="104" style="stroke:#fff;stroke-width:1.8"/><line x1="300" y1="100.01" x2="300" y2="107.99" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="320" cy="104" r="7" class="fillRed nostroke"/><line x1="316.01" y1="104" x2="323.99" y2="104" style="stroke:#fff;stroke-width:1.8"/><line x1="320" y1="100.01" x2="320" y2="107.99" style="stroke:#fff;stroke-width:1.8"/></g>
<rect x="374" y="66" width="150" height="56" rx="28" class="fillGray s1"/>
<g class="s2"><circle cx="390" cy="80" r="7" class="fillBlue nostroke"/><line x1="386.01" y1="80" x2="393.99" y2="80" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s3"><circle cx="508" cy="80" r="7" class="fillRed nostroke"/><line x1="504.01" y1="80" x2="511.99" y2="80" style="stroke:#fff;stroke-width:1.8"/><line x1="508" y1="76.01" x2="508" y2="83.99" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s2"><circle cx="390" cy="94" r="7" class="fillBlue nostroke"/><line x1="386.01" y1="94" x2="393.99" y2="94" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s3"><circle cx="508" cy="94" r="7" class="fillRed nostroke"/><line x1="504.01" y1="94" x2="511.99" y2="94" style="stroke:#fff;stroke-width:1.8"/><line x1="508" y1="90.01" x2="508" y2="97.99" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s2"><circle cx="390" cy="108" r="7" class="fillBlue nostroke"/><line x1="386.01" y1="108" x2="393.99" y2="108" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s3"><circle cx="508" cy="108" r="7" class="fillRed nostroke"/><line x1="504.01" y1="108" x2="511.99" y2="108" style="stroke:#fff;stroke-width:1.8"/><line x1="508" y1="104.01" x2="508" y2="111.99" style="stroke:#fff;stroke-width:1.8"/></g>
<line x1="402" y1="94" x2="430" y2="94" class="lead s2"/>
<text x="449" y="86" class="bn small s2" text-anchor="middle">আবিষ্ট</text>
<text x="449" y="106" class="bn small s2" text-anchor="middle">চার্জ</text>
<line x1="468" y1="94" x2="496" y2="94" class="lead s3"/>
<text x="310" y="146" class="bn s1" text-anchor="middle">আহিত বস্তু</text>
<rect x="384" y="150" width="130" height="32" rx="8" class="fillB sB s4"/>
<text x="449" y="171" class="bn s4" text-anchor="middle">বিভব বদলে গেল</text>
</svg>
:::

::: tip কেন "পরিবাহী ব্যবস্থা" বলা হয়
যেহেতু চারপাশের বস্তুও বিভবকে প্রভাবিত করে, তাই একটি পরিবাহীকে একা না দেখে আশপাশের পরিবাহীসহ পুরোটাকে একসঙ্গে ধরা হয়। এর নাম **পরিবাহী ব্যবস্থা (System of Conductors)**।
:::

### ধারকত্ব: তাপের সাথে তুলনা

::: concept তাপ দিলে তাপমাত্রা, চার্জ দিলে বিভব
এক কাপ পানি আর এক বালতি পানিতে সমান তাপ দাও। কাপের পানি অনেক গরম হবে, বালতির পানি সামান্য। কারণ বালতিভরা পানির **তাপ ধারণ ক্ষমতা** বেশি।

চার্জের বেলাতেও তা-ই। দুটি ধারকে সমান চার্জ দিলে একটির বিভব অনেক বাড়তে পারে, অন্যটির সামান্য। যার বিভব কম বাড়ে, তার **ধারকত্ব** বেশি।
:::

::: compare তাপ ও চার্জের মিল
| বিষয় | তাপের বেলায় | চার্জের বেলায় |
|---|---|---|
| যা দেওয়া হয় | তাপ | চার্জ $Q$ |
| যা বাড়ে | তাপমাত্রা | বিভব $V$ |
| কতটুকু বাড়বে, তা ঠিক করে | তাপ ধারণ ক্ষমতা | ধারকত্ব $C$ |
| ক্ষমতা বেশি হলে | অনেক তাপেও তাপমাত্রা অল্প বাড়ে | অনেক চার্জেও বিভব অল্প বাড়ে |
| ক্ষমতা কম হলে | অল্প তাপেই তাপমাত্রা অনেক বাড়ে | অল্প চার্জেই বিভব অনেক বাড়ে |
| কোন দিকে প্রবাহ | বেশি তাপমাত্রা থেকে কম তাপমাত্রায় | ধনাত্মক চার্জ: বেশি বিভব থেকে কম বিভবে |
:::

::: formula ধারকত্ব (capacitance) ও ধারক (capacitor)
**ধারকত্ব:** কোনো পরিবাহী ব্যবস্থায় চার্জ দিলে তার বিভব কতটুকু বাড়বে, তা ব্যবস্থাটির যে বৈশিষ্ট্যের ওপর নির্ভর করে, সেই বৈশিষ্ট্যই তার ধারকত্ব। প্রতীক $C$, একক **ফ্যারাড** ($\mathrm{F}$)।

**ধারক:** ঐ পরিবাহী ব্যবস্থাটিকেই বলে ধারক বা capacitor।
:::

::: warn ধারক আর ধারকত্ব এক নয়
**ধারক** একটি বস্তু বা যন্ত্র, **ধারকত্ব** তার একটি বৈশিষ্ট্য যা সংখ্যায় মাপা যায়। যেমন "এই *ধারকের ধারকত্ব* $20\,\mathrm{\mu F}$"।
:::

### বেশি ধারকত্ব, কম ধারকত্ব

পাত্রে পানি ঢালার কথা ভাবো: পানি হলো চার্জ, পানির উচ্চতা হলো বিভব, আর পাত্র কতটা চওড়া সেটি হলো ধারকত্ব।

::: fig চিত্র: সমান পানি (চার্জ) ঢাললে সরু পাত্রে উচ্চতা (বিভব) বেশি বাড়ে, চওড়া পাত্রে কম
<svg viewBox="0 0 560 258" width="500" class="anim">
<rect x="96" y="156.00" width="50" height="40.00" class="nostroke s1" style="fill:#93c5fd"/>
<rect x="96" y="116.00" width="50" height="40.00" class="nostroke s2" style="fill:#7bb4f5"/>
<rect x="96" y="76.00" width="50" height="40.00" class="nostroke s3" style="fill:#93c5fd"/>
<path d="M96 46 V196 H146 V46" class="thick"/>
<rect x="316" y="182.67" width="150" height="13.33" class="nostroke s4" style="fill:#93c5fd"/>
<rect x="316" y="169.33" width="150" height="13.33" class="nostroke s5" style="fill:#7bb4f5"/>
<rect x="316" y="156.00" width="150" height="13.33" class="nostroke s6" style="fill:#93c5fd"/>
<path d="M316 46 V196 H466 V46" class="thick"/>
<line x1="80" y1="196" x2="80" y2="76" class="hl arrow2 s3"/>
<text x="70" y="132" class="num b s3" text-anchor="end">6 V</text>
<text x="70" y="152" class="bn small s3" text-anchor="end">(উঁচু)</text>
<line x1="484" y1="196" x2="484" y2="156" class="hl arrow2 s6"/>
<text x="496" y="172" class="num b s6" text-anchor="start">2 V</text>
<text x="496" y="190" class="bn small s6" text-anchor="start">(নিচু)</text>
<text x="121" y="22" class="bn b" text-anchor="middle">সরু পাত্র</text>
<text x="391" y="22" class="bn b" text-anchor="middle">চওড়া পাত্র</text>
<text x="121" y="220" class="bn" text-anchor="middle">কম ধারকত্ব (10 μF)</text>
<text x="391" y="220" class="bn" text-anchor="middle">বেশি ধারকত্ব (30 μF)</text>
<line x1="121" y1="34" x2="121" y2="66" class="aux arrow s1"/>
<line x1="391" y1="34" x2="391" y2="76" class="aux arrow s4"/>
<text x="160" y="70" class="bn small" text-anchor="start">পানি = চার্জ (60 μC)</text>
<text x="160" y="92" class="bn small" text-anchor="start">উচ্চতা = বিভব</text>
<text x="270" y="246" class="bn b s7" text-anchor="middle">দুই পাত্রে সমান পানি, অথচ উচ্চতা সমান নয়</text>
</svg>
:::

::: compare বেশি ধারকত্ব বনাম কম ধারকত্ব
| বৈশিষ্ট্য | ধারকত্ব বেশি | ধারকত্ব কম |
|---|---|---|
| অনেক চার্জ দিলে | বিভব অল্প একটু বাড়ে | বিভব খুব বেশি বেড়ে যায় |
| একই বিভবে তুলতে | বেশি চার্জ লাগে | অল্প চার্জেই হয় |
| একই বিভবে সঞ্চিত শক্তি | বেশি | কম |
| $V$-$Q$ লেখচিত্রের রেখা | কম খাড়া | বেশি খাড়া |
| পাত্রের উপমা | চওড়া পাত্র | সরু পাত্র |
| ধাতব গোলক হলে | ব্যাসার্ধ বড় | ব্যাসার্ধ ছোট |
:::

### চার্জ, বিভব ও ধারকত্বের সূত্র

::: formula ধারকের মূল সূত্র
$$V = \dfrac{Q}{C} \qquad\Rightarrow\qquad Q = CV \qquad\Rightarrow\qquad C = \dfrac{Q}{V}$$

| প্রতীক | অর্থ | একক (SI) |
|:--|:--|:--|
| $Q$ | ধারকে দেওয়া চার্জ বা আধান | কুলম্ব ($\mathrm{C}$) |
| $V$ | বিভব (দুই পাতের ধারকে দুই পাতের বিভব পার্থক্য) | ভোল্ট ($\mathrm{V}$) |
| $C$ | ধারকত্ব | ফ্যারাড ($\mathrm{F}$) |
:::

সূত্রটি বলছে, $C$ একই থাকলে চার্জ যত গুণ বাড়ে, বিভবও তত গুণ বাড়ে। তাই $V$-$Q$ লেখচিত্র মূলবিন্দুগামী সরলরেখা।

::: fig চিত্র: চার্জ বাড়ালে বিভব সমানুপাতে বাড়ে; ধারকত্ব যার কম, তার রেখা বেশি খাড়া
<svg viewBox="0 0 500 270" width="460" class="anim">
<line x1="130" y1="220" x2="130" y2="52" class="grid"/>
<text x="130" y="238" class="num" text-anchor="middle">10</text>
<line x1="180" y1="220" x2="180" y2="52" class="grid"/>
<text x="180" y="238" class="num" text-anchor="middle">20</text>
<line x1="230" y1="220" x2="230" y2="52" class="grid"/>
<text x="230" y="238" class="num" text-anchor="middle">30</text>
<line x1="280" y1="220" x2="280" y2="52" class="grid"/>
<text x="280" y="238" class="num" text-anchor="middle">40</text>
<line x1="330" y1="220" x2="330" y2="52" class="grid"/>
<text x="330" y="238" class="num" text-anchor="middle">50</text>
<line x1="380" y1="220" x2="380" y2="52" class="grid"/>
<text x="380" y="238" class="num" text-anchor="middle">60</text>
<line x1="80" y1="192" x2="380" y2="192" class="grid"/>
<text x="72" y="197" class="num" text-anchor="end">1</text>
<line x1="80" y1="164" x2="380" y2="164" class="grid"/>
<text x="72" y="169" class="num" text-anchor="end">2</text>
<line x1="80" y1="136" x2="380" y2="136" class="grid"/>
<text x="72" y="141" class="num" text-anchor="end">3</text>
<line x1="80" y1="108" x2="380" y2="108" class="grid"/>
<text x="72" y="113" class="num" text-anchor="end">4</text>
<line x1="80" y1="80" x2="380" y2="80" class="grid"/>
<text x="72" y="85" class="num" text-anchor="end">5</text>
<line x1="80" y1="52" x2="380" y2="52" class="grid"/>
<text x="72" y="57" class="num" text-anchor="end">6</text>
<line x1="80" y1="220" x2="414" y2="220" class="axis arrow"/>
<line x1="80" y1="220" x2="80" y2="26" class="axis arrow"/>
<text x="72" y="236" class="num" text-anchor="middle">0</text>
<text x="230" y="258" class="bn" text-anchor="middle">চার্জ Q (μC)</text>
<text x="90" y="38" class="bn" text-anchor="start">বিভব V (V)</text>
<line x1="80" y1="220" x2="380" y2="52" pathLength="1" class="draw s1 thick sR"/>
<line x1="80" y1="220" x2="380" y2="164" pathLength="1" class="draw s2 thick sA"/>
<line x1="380" y1="220" x2="380" y2="52" class="dash hl s3"/>
<circle cx="380" cy="52" r="4" class="dot s3"/>
<circle cx="380" cy="164" r="4" class="dot s3"/>
<text x="394" y="54" class="num s1" text-anchor="start">C = 10 μF</text>
<text x="394" y="74" class="bn small s3" text-anchor="start">60 μC-এ 6 V</text>
<text x="394" y="166" class="num s2" text-anchor="start">C = 30 μF</text>
<text x="394" y="186" class="bn small s3" text-anchor="start">60 μC-এ 2 V</text>
</svg>
:::

::: warn দুটি $C$ গুলিয়ে ফেলো না
বাঁকা হরফের $C$ হলো **ধারকত্ব** (রাশি), আর সোজা হরফের $\mathrm{C}$ হলো **কুলম্ব** (চার্জের একক)। একইভাবে $V$ বিভব, $\mathrm{V}$ ভোল্ট।

আরও একটি ভুল: $C = \dfrac{Q}{V}$ দেখে মনে হতে পারে চার্জ বাড়ালে ধারকত্ব বাড়ে। তা নয়। চার্জ দ্বিগুণ করলে বিভবও দ্বিগুণ হয়, তাই অনুপাত $C$ বদলায় না। ধারকত্ব ঠিক হয় ধারকের **গঠন ও চারপাশ** দিয়ে।
:::

### ধারকত্বের একক: ফ্যারাড

::: formula $1$ ফ্যারাড কতটুকু
কোনো ধারকে $1\,\mathrm{C}$ চার্জ দিলে যদি তার বিভব $1\,\mathrm{V}$ বাড়ে, তবে তার ধারকত্ব $1\,\mathrm{F}$।
$$1\,\mathrm{F} = \dfrac{1\,\mathrm{C}}{1\,\mathrm{V}} = 1\,\mathrm{C\,V^{-1}}$$
:::

$1$ ফ্যারাড খুব বড় একক। তাই সাধারণ ধারকে লেখা থাকে ফ্যারাডের ছোট ছোট অংশ:

| একক | প্রতীক | ফ্যারাডে মান |
|:--|:--:|:--:|
| মাইক্রোফ্যারাড | $\mathrm{\mu F}$ | $10^{-6}\,\mathrm{F}$ |
| ন্যানোফ্যারাড | $\mathrm{nF}$ | $10^{-9}\,\mathrm{F}$ |
| পিকোফ্যারাড | $\mathrm{pF}$ | $10^{-12}\,\mathrm{F}$ |

::: tip অঙ্কের আগে একক ঠিক করো
সূত্রে বসানোর আগে $\mathrm{\mu F}$-কে $\mathrm{F}$ করে নাও: $20\,\mathrm{\mu F} = 20\times10^{-6}\,\mathrm{F}$। এই একটি ধাপ ভুললে উত্তর দশ লক্ষ গুণ ভুল হয়।
:::

::: example বাড়তি উদাহরণ ১: চার্জ ও বিভব
(ক) $100\,\mathrm{\mu F}$ ধারককে $9\,\mathrm{V}$ ব্যাটারির সাথে যুক্ত করলে কত চার্জ জমবে? (খ) $60\,\mathrm{\mu C}$ চার্জ দিলে $10\,\mathrm{\mu F}$ ও $30\,\mathrm{\mu F}$ ধারকের বিভব কত হবে?

::: sol
**(ক) দেওয়া আছে:** $C = 100\,\mathrm{\mu F} = 100\times10^{-6}\,\mathrm{F}$, $V = 9\,\mathrm{V}$। **নির্ণেয়:** $Q$। **সূত্র:** $Q = CV$

$$\begin{aligned}
Q &= 100\times10^{-6}\,\mathrm{F}\times 9\,\mathrm{V} \\
&= 9\times10^{-4}\,\mathrm{C}
\end{aligned}$$

**(খ) দেওয়া আছে:** $Q = 60\times10^{-6}\,\mathrm{C}$। **সূত্র:** $V = \dfrac{Q}{C}$

$$\begin{aligned}
V_1 &= \frac{60\times10^{-6}\,\mathrm{C}}{10\times10^{-6}\,\mathrm{F}} = 6\,\mathrm{V} \\
V_2 &= \frac{60\times10^{-6}\,\mathrm{C}}{30\times10^{-6}\,\mathrm{F}} = 2\,\mathrm{V}
\end{aligned}$$

**উত্তর:** (ক) $9\times10^{-4}\,\mathrm{C}$; (খ) $6\,\mathrm{V}$ ও $2\,\mathrm{V}$। ধারকত্ব তিন গুণ, তাই বিভব তিন ভাগের এক ভাগ।
:::
:::

### ধাতব গোলকের ধারকত্ব

সবচেয়ে সরল ধারক হলো একটি একা ধাতব গোলক। এর ধারকত্ব শুধু ব্যাসার্ধ জানলেই বের করা যায়। পাঠ্যবইয়ে সূত্রটি সরাসরি দেওয়া আছে, এখানে দেখো সেটি কীভাবে আসে।

::: fig চিত্র: $r$ ব্যাসার্ধের আহিত ধাতব গোলক ও তার ধারকত্ব
<svg viewBox="0 0 530 246" width="490" class="anim">
<path d="M164 176 V222 H176 V176 Z" class="fillN sN"/>
<rect x="130" y="222" width="80" height="12" rx="3" class="fillN sN"/>
<circle cx="170" cy="110" r="66" class="fillA sA"/>
<g class="s1"><circle cx="224.092" cy="124.494" r="7" class="fillRed nostroke"/><line x1="220.102" y1="124.494" x2="228.082" y2="124.494" style="stroke:#fff;stroke-width:1.8"/><line x1="224.092" y1="120.504" x2="224.092" y2="128.484" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="209.598" cy="149.598" r="7" class="fillRed nostroke"/><line x1="205.608" y1="149.598" x2="213.588" y2="149.598" style="stroke:#fff;stroke-width:1.8"/><line x1="209.598" y1="145.608" x2="209.598" y2="153.588" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="184.494" cy="164.092" r="7" class="fillRed nostroke"/><line x1="180.504" y1="164.092" x2="188.484" y2="164.092" style="stroke:#fff;stroke-width:1.8"/><line x1="184.494" y1="160.102" x2="184.494" y2="168.082" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="155.506" cy="164.092" r="7" class="fillRed nostroke"/><line x1="151.516" y1="164.092" x2="159.496" y2="164.092" style="stroke:#fff;stroke-width:1.8"/><line x1="155.506" y1="160.102" x2="155.506" y2="168.082" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="130.402" cy="149.598" r="7" class="fillRed nostroke"/><line x1="126.412" y1="149.598" x2="134.392" y2="149.598" style="stroke:#fff;stroke-width:1.8"/><line x1="130.402" y1="145.608" x2="130.402" y2="153.588" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="115.908" cy="124.494" r="7" class="fillRed nostroke"/><line x1="111.918" y1="124.494" x2="119.898" y2="124.494" style="stroke:#fff;stroke-width:1.8"/><line x1="115.908" y1="120.504" x2="115.908" y2="128.484" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="115.908" cy="95.5061" r="7" class="fillRed nostroke"/><line x1="111.918" y1="95.5061" x2="119.898" y2="95.5061" style="stroke:#fff;stroke-width:1.8"/><line x1="115.908" y1="91.5161" x2="115.908" y2="99.4961" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="130.402" cy="70.402" r="7" class="fillRed nostroke"/><line x1="126.412" y1="70.402" x2="134.392" y2="70.402" style="stroke:#fff;stroke-width:1.8"/><line x1="130.402" y1="66.412" x2="130.402" y2="74.392" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="155.506" cy="55.9082" r="7" class="fillRed nostroke"/><line x1="151.516" y1="55.9082" x2="159.496" y2="55.9082" style="stroke:#fff;stroke-width:1.8"/><line x1="155.506" y1="51.9182" x2="155.506" y2="59.8982" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="184.494" cy="55.9082" r="7" class="fillRed nostroke"/><line x1="180.504" y1="55.9082" x2="188.484" y2="55.9082" style="stroke:#fff;stroke-width:1.8"/><line x1="184.494" y1="51.9182" x2="184.494" y2="59.8982" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="209.598" cy="70.402" r="7" class="fillRed nostroke"/><line x1="205.608" y1="70.402" x2="213.588" y2="70.402" style="stroke:#fff;stroke-width:1.8"/><line x1="209.598" y1="66.412" x2="209.598" y2="74.392" style="stroke:#fff;stroke-width:1.8"/></g>
<g class="s1"><circle cx="224.092" cy="95.5061" r="7" class="fillRed nostroke"/><line x1="220.102" y1="95.5061" x2="228.082" y2="95.5061" style="stroke:#fff;stroke-width:1.8"/><line x1="224.092" y1="91.5161" x2="224.092" y2="99.4961" style="stroke:#fff;stroke-width:1.8"/></g>
<circle cx="170" cy="110" r="3" class="dot"/>
<line x1="170" y1="110" x2="236" y2="110" pathLength="1" class="draw s2 hl thick"/>
<text x="196" y="103" class="lbl s2" text-anchor="middle">r</text>
<text x="56" y="56" class="bn s1" text-anchor="middle">চার্জ Q</text>
<line x1="84" y1="58" x2="110.908" y2="90.5061" class="lead s1"/>
<text x="56" y="204" class="bn" text-anchor="middle">অপরিবাহী</text>
<text x="56" y="222" class="bn" text-anchor="middle">হাতল</text>
<line x1="92" y1="204" x2="164" y2="200" class="lead"/>
<rect x="300" y="22" width="210" height="50" rx="8" class="fillB sB s3"/>
<text x="312" y="53" class="bn small s3" text-anchor="start">গোলকের বিভব</text>
<text x="454" y="53" class="lbl s3" text-anchor="middle">V = kQ / r</text>
<rect x="300" y="92" width="210" height="50" rx="8" class="fillD sD s4"/>
<text x="312" y="123" class="bn small s4" text-anchor="start">ধারকের সূত্র</text>
<text x="454" y="123" class="lbl s4" text-anchor="middle">V = Q / C</text>
<rect x="300" y="170" width="210" height="50" rx="8" class="fillC sC s5"/>
<text x="312" y="201" class="bn small s5" text-anchor="start">তাই ধারকত্ব</text>
<text x="454" y="201" class="lbl s5" text-anchor="middle">C = r / k</text>
<line x1="405" y1="74" x2="405" y2="90" class="arrow s4"/>
<line x1="405" y1="144" x2="405" y2="168" class="arrow s5"/>
</svg>
:::

::: steps $C = \dfrac{r}{k}$ যেভাবে আসে
1. **গোলকের বিভব লেখো:** $Q$ চার্জে আহিত $r$ ব্যাসার্ধের গোলকের পৃষ্ঠের বিভব $V = \dfrac{kQ}{r}$। গোলকের বাইরের দিকে তার চার্জ এমন আচরণ করে যেন সবটাই কেন্দ্রে আছে, তাই বিন্দু চার্জের সূত্রই খাটে।
2. **ধারকের সূত্র লেখো:** $V = \dfrac{Q}{C}$
3. **দুটি সমান করো:** $\dfrac{Q}{C} = \dfrac{kQ}{r}$
4. **দুই পাশ থেকে $Q$ বাদ দাও:** $\dfrac{1}{C} = \dfrac{k}{r}$
5. **উল্টে নাও:** $C = \dfrac{r}{k}$
:::

::: formula ধাতব গোলকের ধারকত্ব
$$C = \dfrac{r}{k}$$

| প্রতীক | অর্থ | একক (SI) |
|:--|:--|:--|
| $C$ | গোলকের ধারকত্ব | $\mathrm{F}$ |
| $r$ | গোলকের ব্যাসার্ধ | $\mathrm{m}$ |
| $k$ | কুলম্বের সূত্রের ধ্রুবক, $9\times10^{9}$ | $\mathrm{N\,m^2\,C^{-2}}$ |

$k$ ধ্রুবক, তাই $C \propto r$: ব্যাসার্ধ দ্বিগুণ হলে ধারকত্বও দ্বিগুণ। সূত্রে $Q$ নেই, অর্থাৎ ধারকত্ব চার্জের ওপর নির্ভর করে না।
:::

::: example বাড়তি উদাহরণ ২: গোলকের ধারকত্ব ও বিভব
$18\,\mathrm{cm}$ ব্যাসার্ধের একটি ধাতব গোলকে $4\times10^{-9}\,\mathrm{C}$ চার্জ দেওয়া হলো। গোলকটির ধারকত্ব ও বিভব কত?

::: sol
**দেওয়া আছে:** $r = 18\,\mathrm{cm} = 0.18\,\mathrm{m}$, $Q = 4\times10^{-9}\,\mathrm{C}$, $k = 9\times10^{9}\,\mathrm{N\,m^2\,C^{-2}}$

**নির্ণেয়:** $C$ ও $V$। **সূত্র:** $C = \dfrac{r}{k}$, $V = \dfrac{Q}{C}$

$$\begin{aligned}
C &= \frac{0.18}{9\times10^{9}}\,\mathrm{F} = 2\times10^{-11}\,\mathrm{F} = 20\,\mathrm{pF} \\
V &= \frac{4\times10^{-9}\,\mathrm{C}}{2\times10^{-11}\,\mathrm{F}} = 200\,\mathrm{V}
\end{aligned}$$

**যাচাই:** $V = \dfrac{kQ}{r} = \dfrac{9\times10^{9}\times4\times10^{-9}}{0.18} = 200\,\mathrm{V}$, মিলে গেছে।

**উত্তর:** ধারকত্ব $2\times10^{-11}\,\mathrm{F}$, বিভব $200\,\mathrm{V}$।
:::
:::

::: example বাড়তি উদাহরণ ৩: পৃথিবীর বিভব কেন বদলায় না
পৃথিবীকে $6.4\times10^{6}\,\mathrm{m}$ ব্যাসার্ধের একটি পরিবাহী গোলক ধরো। (ক) এর ধারকত্ব কত? (খ) $1\,\mathrm{\mu C}$ চার্জ দিলে পৃথিবীর বিভব কত বাড়বে, আর $9\,\mathrm{cm}$ ব্যাসার্ধের একটি গোলকের কত বাড়বে?

::: sol
**(ক)** 
$$C = \frac{r}{k} = \frac{6.4\times10^{6}}{9\times10^{9}}\,\mathrm{F} \approx 7.1\times10^{-4}\,\mathrm{F}$$

**(খ)** $9\,\mathrm{cm}$ গোলকের ধারকত্ব $\dfrac{0.09}{9\times10^{9}} = 1\times10^{-11}\,\mathrm{F}$। সুতরাং

$$\begin{aligned}
V_{\text{পৃথিবী}} &= \frac{1\times10^{-6}}{7.1\times10^{-4}}\,\mathrm{V} \approx 1.4\times10^{-3}\,\mathrm{V} \\
V_{\text{গোলক}} &= \frac{1\times10^{-6}}{1\times10^{-11}}\,\mathrm{V} = 1\times10^{5}\,\mathrm{V}
\end{aligned}$$

**উত্তর:** (ক) প্রায় $7.1\times10^{-4}\,\mathrm{F}$; (খ) পৃথিবীর মাত্র $0.0014\,\mathrm{V}$, ছোট গোলকটির $1\times10^{5}\,\mathrm{V}$। পৃথিবীর ধারকত্ব গোলকটির চেয়ে অনেক বেশি, তাই কিছু চার্জ দিলে বা নিলে তার বিভব প্রায় বদলায় না। এ কারণেই পৃথিবীর বিভবকে শূন্য ধরা যায়।
:::
:::
