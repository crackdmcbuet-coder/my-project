::: goals
- মহাকর্ষ কী, তা ব্যাখ্যা করতে পারবে এবং নিউটনের মহাকর্ষ সূত্র লিখতে পারবে।
- মহাকর্ষ ও অভিকর্ষের পার্থক্য বোঝাতে পারবে।
- অভিকর্ষজ ত্বরণ ($g$) কী এবং কোথায় কত হয়, তা ব্যাখ্যা করতে পারবে।
- ভর ও ওজনের পার্থক্য করতে পারবে।
- অভিকর্ষজ ত্বরণ বদলালে বস্তুর ওজন কেন বদলায়, তা বিশ্লেষণ করতে পারবে।
- আমাদের জীবনে অভিকর্ষজ ত্বরণের অবদান বুঝতে পারবে।
:::

## ৭.১ মহাকর্ষ, অভিকর্ষ ও অভিকর্ষজ ত্বরণ

**পাঠ্যবইয়ে:** পাঠ ১–৩ (পৃষ্ঠা ৬৫–৬৮)।

হাত থেকে কলম ছেড়ে দিলে সেটি নিচে পড়ে, কখনো উপরে উড়ে যায় না। কেন? কে টানছে কলমটিকে? সেই টান কি সব জায়গায় সমান? কীসের উপর তা নির্ভর করে? পড়তে পড়তে কলমের বেগ কত করে বাড়ে? এই অধ্যায়ে আমরা একে একে এসব প্রশ্নের উত্তর খুঁজব।

::: fig এক ছবিতে পুরো অধ্যায়: ছয়টি ধাপ
<svg viewBox="0 0 520 300" width="520" class="anim">
<rect x="4" y="60" width="156" height="92" rx="8" class="fillA sA s1"/>
<text x="82" y="123" class="bn b tA s1" text-anchor="middle">১. মহাকর্ষ</text>
<text x="82" y="142" class="bn small s1" text-anchor="middle">সব বস্তুর পারস্পরিক টান</text>
<rect x="182" y="60" width="156" height="92" rx="8" class="fillB sB s2"/>
<text x="260" y="123" class="bn b tB s2" text-anchor="middle">২. অভিকর্ষ</text>
<text x="260" y="142" class="bn small s2" text-anchor="middle">পৃথিবীর সঙ্গে টান</text>
<rect x="360" y="60" width="156" height="92" rx="8" class="fillC sC s3"/>
<text x="438" y="123" class="bn b tC s3" text-anchor="middle">৩. অভিকর্ষজ ত্বরণ</text>
<text x="438" y="142" class="bn small s3" text-anchor="middle">পড়ন্ত বস্তুর বেগ বাড়ে</text>
<rect x="360" y="200" width="156" height="92" rx="8" class="fillD sD s4"/>
<text x="438" y="263" class="bn b tD s4" text-anchor="middle">৪. ভর ও ওজন</text>
<text x="438" y="282" class="bn small s4" text-anchor="middle">দুটি আলাদা রাশি</text>
<rect x="182" y="200" width="156" height="92" rx="8" class="fillA sA s5"/>
<text x="260" y="263" class="bn b tA s5" text-anchor="middle">৫. স্থানভেদে ওজন</text>
<text x="260" y="282" class="bn small s5" text-anchor="middle">মেরু, বিষুব, পাহাড়, চাঁদ</text>
<rect x="4" y="200" width="156" height="92" rx="8" class="fillB sB s6"/>
<text x="82" y="263" class="bn b tB s6" text-anchor="middle">৬. লিফট ও মহাশূন্য</text>
<text x="82" y="282" class="bn small s6" text-anchor="middle">ওজনহীনতার অনুভূতি</text>
<g class="s1"><circle cx="60" cy="84" r="11" class="fillGold"/><circle cx="106" cy="84" r="7" class="fillGray"/><line x1="74" y1="84" x2="84" y2="84" class="arrow sR"/><line x1="97" y1="84" x2="88" y2="84" class="arrow sR"/></g>
<g class="s2"><g transform="translate(260 97) scale(0.240)"><circle cx="0" cy="0" r="50" class="" style="fill:#8cc8f2;stroke:#1b6ca8"/><path d="M-30 -32 C-18 -46 2 -44 6 -32 C10 -22 -4 -20 -8 -10 C-12 0 -26 -4 -32 -12 C-36 -20 -36 -26 -30 -32 Z" class="" style="fill:#7cc58a;stroke:#3d8a50;stroke-width:1"/><path d="M12 -8 C24 -16 40 -10 41 4 C42 18 30 30 22 32 C14 32 16 18 10 10 C6 4 6 -4 12 -8 Z" class="" style="fill:#7cc58a;stroke:#3d8a50;stroke-width:1"/><path d="M-22 18 C-12 12 -4 20 -6 30 C-8 40 -18 38 -22 32 C-26 26 -28 22 -22 18 Z" class="" style="fill:#7cc58a;stroke:#3d8a50;stroke-width:1"/></g><g transform="translate(260 74) scale(0.48)"><path d="M0 -6 C-5 -11 -13 -8 -12 2 C-11 11 -5 14 0 11 C5 14 11 11 12 2 C13 -8 5 -11 0 -6 Z" class="" style="fill:#e5484d;stroke:#9b1c22"/><path d="M0 -6 C0 -11 2 -13 4 -15" class="" style="stroke:#6b4423;stroke-width:2"/><path d="M3 -11 C8 -17 13 -15 14 -12 C10 -9 6 -9 3 -11 Z" class="" style="fill:#4caf50;stroke:#2f7d32;stroke-width:1"/></g><line x1="273" y1="70" x2="273" y2="88" class="arrow sR"/></g>
<g class="s3"><circle cx="438" cy="70" r="5" class="fillRed"/><line x1="438" y1="77" x2="438" y2="106" class="arrow sR"/><text x="452" y="98" class="lbl" text-anchor="start">g</text></g>
<g class="s4"><rect x="400" y="212" width="26" height="24" rx="3" class="fillN sN"/><text x="413" y="229" class="lbl" text-anchor="middle">m</text><circle cx="456" cy="222" r="7" class="fillRed"/><line x1="456" y1="230" x2="456" y2="246" class="arrow sR"/><text x="468" y="240" class="lbl" text-anchor="start">W</text></g>
<g class="s5"><g transform="translate(240 226) scale(0.300)"><circle cx="0" cy="0" r="50" class="" style="fill:#8cc8f2;stroke:#1b6ca8"/><path d="M-30 -32 C-18 -46 2 -44 6 -32 C10 -22 -4 -20 -8 -10 C-12 0 -26 -4 -32 -12 C-36 -20 -36 -26 -30 -32 Z" class="" style="fill:#7cc58a;stroke:#3d8a50;stroke-width:1"/><path d="M12 -8 C24 -16 40 -10 41 4 C42 18 30 30 22 32 C14 32 16 18 10 10 C6 4 6 -4 12 -8 Z" class="" style="fill:#7cc58a;stroke:#3d8a50;stroke-width:1"/><path d="M-22 18 C-12 12 -4 20 -6 30 C-8 40 -18 38 -22 32 C-26 26 -28 22 -22 18 Z" class="" style="fill:#7cc58a;stroke:#3d8a50;stroke-width:1"/></g><circle cx="284" cy="226" r="8" class="fillGray"/></g>
<g class="s6"><rect x="66" y="208" width="32" height="38" rx="2" class="fillW sG"/><circle cx="82" cy="217" r="4" class="fillY"/><line x1="82" y1="221" x2="82" y2="233" class=""/><line x1="82" y1="233" x2="77" y2="242" class=""/><line x1="82" y1="233" x2="87" y2="242" class=""/><line x1="75" y1="226" x2="89" y2="226" class=""/><line x1="82" y1="200" x2="82" y2="208" class=""/></g>
<line x1="161" y1="106" x2="180" y2="106" class="arrow thick s2"/>
<line x1="339" y1="106" x2="358" y2="106" class="arrow thick s3"/>
<line x1="438" y1="153" x2="438" y2="198" class="arrow thick s4"/>
<line x1="359" y1="246" x2="340" y2="246" class="arrow thick s5"/>
<line x1="181" y1="246" x2="162" y2="246" class="arrow thick s6"/>
<text x="260" y="32" class="bn b" text-anchor="middle">টান থেকে ওজন, ওজন থেকে ওজনহীনতা</text>
</svg>
:::

এই অংশে আছে প্রথম তিনটি কার্ড। বাকি তিনটি আসবে পরের দুই অংশে।

### মহাকর্ষ: সবাই সবাইকে টানে

::: concept অদৃশ্য রাবার ব্যান্ড
ভাবো, তোমার ও পৃথিবীর মাঝে একটি অদৃশ্য রাবার ব্যান্ড আছে। তুমি লাফ দিলে সে তোমাকে আবার টেনে নামায়। আসলে কোনো ব্যান্ড নেই, আছে একটি **আকর্ষণ বল**। মজার কথা হলো, এমন টান শুধু পৃথিবীর নয়। তোমার বই, খাতা, চাঁদ, সূর্য, সব বস্তুই একে অপরকে টানে।
:::

::: fig চিত্র: তিনটি চেনা ঘটনা, কারণ একটিই
<svg viewBox="0 0 520 280" width="520" class="anim">
<rect x="4" y="8" width="160" height="232" rx="8" class="fillA sA"/>
<rect x="5" y="200" width="158" height="12" style="fill:#c9a27a;stroke:none"/>
<rect x="180" y="8" width="160" height="232" rx="8" class="fillC sC"/>
<rect x="181" y="200" width="158" height="12" style="fill:#c9a27a;stroke:none"/>
<rect x="356" y="8" width="160" height="232" rx="8" class="fillB sB"/>
<rect x="357" y="200" width="158" height="12" style="fill:#c9a27a;stroke:none"/>
<g class="s1"><circle cx="62" cy="112" r="11" class="" style="fill:#f2c9a0;stroke:#8a5a17"/><path d="M51 110 A11 11 0 0 1 73 110 Q62 102 51 110 Z" class="" style="fill:#33291f;stroke:none"/><path d="M62 128 V150" class="" style="stroke:#2f7fd0;stroke-width:15;stroke-linecap:round;stroke-linejoin:round"/><path d="M56 128 L42 108 M68 128 L82 108" class="" style="stroke:#2f7fd0;stroke-width:6;stroke-linecap:round;stroke-linejoin:round"/><path d="M58 156 L50 172 L58 182 M66 156 L76 170 L70 182" class="" style="stroke:#33475b;stroke-width:7;stroke-linecap:round;stroke-linejoin:round"/></g>
<path d="M34 182 V120" class="dash arrow sA s2"/>
<line x1="116" y1="110" x2="116" y2="186" class="thick arrow sR s3"/>
<text x="84" y="40" class="bn b tA" text-anchor="middle">লাফ দিলে</text>
<text x="84" y="60" class="bn small" text-anchor="middle">একটু উঠে ফিরে আসি</text>
<path d="M232.8 200 C235.68 172.8 234.96 166.0 234.24 139.2 H245.76 C245.04 166.0 244.32 172.8 247.2 200 Z" class="" style="fill:#b07b4a;stroke:#6b4423"/><path d="M195.36 144.96 C179.52 132 189.6 107.52 206.88 108.96000000000001 C211.2 87.36 240 80.16 248.64 94.56 C270.24 84.48 287.52 104.64 281.76 116.16 C301.92 124.8 296.15999999999997 147.84 278.88 146.4 C265.92 156.48 250.08 153.6 240 147.84 C227.04 156.48 205.44 156.48 195.36 144.96 Z" class="" style="fill:#8fd19e;stroke:#2f7d32"/>
<g transform="translate(214 118) scale(0.7)"><path d="M0 -6 C-5 -11 -13 -8 -12 2 C-11 11 -5 14 0 11 C5 14 11 11 12 2 C13 -8 5 -11 0 -6 Z" class="" style="fill:#e5484d;stroke:#9b1c22"/><path d="M0 -6 C0 -11 2 -13 4 -15" class="" style="stroke:#6b4423;stroke-width:2"/><path d="M3 -11 C8 -17 13 -15 14 -12 C10 -9 6 -9 3 -11 Z" class="" style="fill:#4caf50;stroke:#2f7d32;stroke-width:1"/></g>
<g transform="translate(250 108) scale(0.7)"><path d="M0 -6 C-5 -11 -13 -8 -12 2 C-11 11 -5 14 0 11 C5 14 11 11 12 2 C13 -8 5 -11 0 -6 Z" class="" style="fill:#e5484d;stroke:#9b1c22"/><path d="M0 -6 C0 -11 2 -13 4 -15" class="" style="stroke:#6b4423;stroke-width:2"/><path d="M3 -11 C8 -17 13 -15 14 -12 C10 -9 6 -9 3 -11 Z" class="" style="fill:#4caf50;stroke:#2f7d32;stroke-width:1"/></g>
<g class="s3"><g transform="translate(302 142) scale(0.8)"><path d="M0 -6 C-5 -11 -13 -8 -12 2 C-11 11 -5 14 0 11 C5 14 11 11 12 2 C13 -8 5 -11 0 -6 Z" class="" style="fill:#e5484d;stroke:#9b1c22"/><path d="M0 -6 C0 -11 2 -13 4 -15" class="" style="stroke:#6b4423;stroke-width:2"/><path d="M3 -11 C8 -17 13 -15 14 -12 C10 -9 6 -9 3 -11 Z" class="" style="fill:#4caf50;stroke:#2f7d32;stroke-width:1"/></g><line x1="302" y1="156" x2="302" y2="190" class="thick arrow sR"/></g>
<text x="260" y="40" class="bn b tC" text-anchor="middle">গাছের ফল</text>
<text x="260" y="60" class="bn small" text-anchor="middle">মাটিতে পড়ে</text>
<path d="M380 186 C392 80 446 70 470 186" class="dash sB s2 arrow"/>
<g class="s2"><circle cx="425" cy="103" r="8" class="fillRed"/><path d="M419 98 Q425 103 419 109 M431 98 Q425 103 431 109" class="" style="stroke:#fff;stroke-width:1"/></g>
<line x1="425" y1="115" x2="425" y2="162" class="thick arrow sR s3"/>
<text x="436" y="40" class="bn b tB" text-anchor="middle">ক্রিকেট বল</text>
<text x="436" y="60" class="bn small" text-anchor="middle">ছুড়লেও ফিরে আসে</text>
<line x1="120" y1="262" x2="150" y2="262" class="thick arrow sR"/>
<text x="160" y="267" class="bn" text-anchor="start">লাল তীর = পৃথিবীর টান</text>
</svg>
:::

::: formula মহাকর্ষ বল ও মহাকর্ষ (gravitation)
- **মহাকর্ষ বল:** মহাবিশ্বের যেকোনো দুটি বস্তুর মধ্যে যে পারস্পরিক আকর্ষণ বল কাজ করে।
- **মহাকর্ষ:** বস্তুগুলোর এভাবে পরস্পরকে আকর্ষণ করার **ঘটনা** (phenomenon)।
:::

::: tip বল আর ঘটনা
প্রশ্নে "মহাকর্ষ **বল**" থাকলে উত্তরে লেখো "আকর্ষণ বল"। শুধু "মহাকর্ষ" থাকলে লেখো "আকর্ষণের ঘটনা"।
:::

### নিউটন ও আপেলের কাহিনি

কথিত আছে, বিজ্ঞানী নিউটন একদিন বাগানে বসে ভাবছিলেন। তখন গাছ থেকে একটি আপেল মাটিতে পড়ল। আমরা এমন ঘটনা রোজ দেখি, কিন্তু নিউটন থেমে প্রশ্ন করলেন, "আপেলটি মাটিতেই পড়ল কেন?"

::: fig চিত্র: নিউটন ও পড়ন্ত আপেল
<svg viewBox="0 0 520 350" width="520" class="anim">
<path d="M0 292 Q260 262 520 292 V350 H0 Z" class="" style="fill:#a7d7a0;stroke:#4c8a45"/>
<path d="M0 312 Q260 282 520 312 V350 H0 Z" class="" style="fill:#cfa67c;stroke:none"/>
<path d="M237.5 278 C242.5 230.0 241.25 218.0 240.0 170.5 H260.0 C258.75 218.0 257.5 230.0 262.5 278 Z" class="" style="fill:#b07b4a;stroke:#6b4423"/><path d="M172.5 180.5 C145.0 158 162.5 115.5 192.5 118.0 C200.0 80.5 250 68.0 265.0 93.0 C302.5 75.5 332.5 110.5 322.5 130.5 C357.5 145.5 347.5 185.5 317.5 183.0 C295.0 200.5 267.5 195.5 250 185.5 C227.5 200.5 190.0 200.5 172.5 180.5 Z" class="" style="fill:#8fd19e;stroke:#2f7d32"/>
<g transform="translate(200 150) scale(1)"><path d="M0 -6 C-5 -11 -13 -8 -12 2 C-11 11 -5 14 0 11 C5 14 11 11 12 2 C13 -8 5 -11 0 -6 Z" class="" style="fill:#e5484d;stroke:#9b1c22"/><path d="M0 -6 C0 -11 2 -13 4 -15" class="" style="stroke:#6b4423;stroke-width:2"/><path d="M3 -11 C8 -17 13 -15 14 -12 C10 -9 6 -9 3 -11 Z" class="" style="fill:#4caf50;stroke:#2f7d32;stroke-width:1"/></g>
<g transform="translate(236 122) scale(1)"><path d="M0 -6 C-5 -11 -13 -8 -12 2 C-11 11 -5 14 0 11 C5 14 11 11 12 2 C13 -8 5 -11 0 -6 Z" class="" style="fill:#e5484d;stroke:#9b1c22"/><path d="M0 -6 C0 -11 2 -13 4 -15" class="" style="stroke:#6b4423;stroke-width:2"/><path d="M3 -11 C8 -17 13 -15 14 -12 C10 -9 6 -9 3 -11 Z" class="" style="fill:#4caf50;stroke:#2f7d32;stroke-width:1"/></g>
<g transform="translate(290 158) scale(1)"><path d="M0 -6 C-5 -11 -13 -8 -12 2 C-11 11 -5 14 0 11 C5 14 11 11 12 2 C13 -8 5 -11 0 -6 Z" class="" style="fill:#e5484d;stroke:#9b1c22"/><path d="M0 -6 C0 -11 2 -13 4 -15" class="" style="stroke:#6b4423;stroke-width:2"/><path d="M3 -11 C8 -17 13 -15 14 -12 C10 -9 6 -9 3 -11 Z" class="" style="fill:#4caf50;stroke:#2f7d32;stroke-width:1"/></g>
<path d="M222 236 Q230 252 226 272" class="" style="stroke:#2f7fd0;stroke-width:20;stroke-linecap:round;stroke-linejoin:round"/>
<path d="M220 274 L186 248 L176 280" class="" style="stroke:#33475b;stroke-width:11;stroke-linecap:round;stroke-linejoin:round"/>
<path d="M218 238 L200 256 L190 246" class="" style="stroke:#f2c9a0;stroke-width:6;stroke-linecap:round;stroke-linejoin:round"/>
<circle cx="210" cy="216" r="14" class="" style="fill:#f2c9a0;stroke:#8a5a17"/>
<path d="M198 210 C196 198 226 194 226 212 C228 224 224 230 220 230 C222 220 216 210 198 210 Z" class="" style="fill:#6b4423;stroke:none"/>
<line x1="170" y1="284" x2="182" y2="284" class="" style="stroke:#33291f;stroke-width:5"/>
<g class="s1"><line x1="326" y1="160" x2="326" y2="188" class="dash sG"/></g>
<g class="s2"><g><g transform="translate(326 206) scale(1)"><path d="M0 -6 C-5 -11 -13 -8 -12 2 C-11 11 -5 14 0 11 C5 14 11 11 12 2 C13 -8 5 -11 0 -6 Z" class="" style="fill:#e5484d;stroke:#9b1c22"/><path d="M0 -6 C0 -11 2 -13 4 -15" class="" style="stroke:#6b4423;stroke-width:2"/><path d="M3 -11 C8 -17 13 -15 14 -12 C10 -9 6 -9 3 -11 Z" class="" style="fill:#4caf50;stroke:#2f7d32;stroke-width:1"/></g><line x1="326" y1="222" x2="326" y2="264" class="thick arrow sR"/><text x="424" y="196" class="bn b tR" text-anchor="start">আপেল</text><line x1="420" y1="192" x2="340" y2="204" class="lead "/><circle cx="340" cy="204" r="2" class="nostroke " style="fill:#5f6b7a"/><text x="410" y="248" class="bn b tB s3" text-anchor="start">অভিকর্ষ বল</text><line x1="406" y1="244" x2="329" y2="244" class="lead s3"/><circle cx="329" cy="244" r="2" class="nostroke s3" style="fill:#5f6b7a"/><animateTransform attributeName="transform" type="translate" values="0 -44;0 58;0 58" keyTimes="0;0.6;1" calcMode="spline" keySplines="0.33 0 0.67 0.33;0 0 1 1" dur="2.6s" repeatCount="indefinite"/></g></g>
<text x="260" y="334" class="bn b" text-anchor="middle">পৃথিবী</text>
<text x="14" y="232" class="bn b tA" text-anchor="start">নিউটন</text>
<line x1="62" y1="227" x2="195" y2="216" class="lead "/><circle cx="195" cy="216" r="2" class="nostroke " style="fill:#5f6b7a"/>
<text x="14" y="130" class="bn b tC" text-anchor="start">আপেল গাছ</text>
<line x1="86" y1="125" x2="166" y2="130" class="lead "/><circle cx="166" cy="130" r="2" class="nostroke " style="fill:#5f6b7a"/>
</svg>
:::

::: steps একটি আপেল থেকে একটি বড় সিদ্ধান্ত
1. **দেখা:** আপেল গাছ থেকে মাটিতে পড়ল।
2. **প্রশ্ন:** কেউ না টানলে আপেল নিচে আসবে কেন?
3. **প্রথম সিদ্ধান্ত:** পৃথিবী সব বস্তুকে নিজের দিকে টানে।
4. **দ্বিতীয় সিদ্ধান্ত:** শুধু পৃথিবী নয়, মহাবিশ্বের সব বস্তুকণাই একে অপরকে টানে।
:::

### আকর্ষণ বল কীসের উপর নির্ভর করে?

দুটি বস্তুকণার টান কত বড় হবে, তা ঠিক করে মাত্র দুটি জিনিস: তাদের **ভর** এবং তাদের মাঝের **দূরত্ব**।

::: cards নির্ভর করে, নাকি করে না?
- **ভর: নির্ভর করে**
  ভর বেশি হলে বল বেশি।
- **দূরত্ব: নির্ভর করে**
  দূরত্ব বেশি হলে বল কম।
- **বস্তুর প্রকৃতি: নির্ভর করে না**
  লোহা না কাঠ, তাতে কিছু যায় আসে না।
- **মাধ্যমের প্রকৃতি: নির্ভর করে না**
  মাঝখানে বাতাস, পানি বা ফাঁকা স্থান, টান একই।
:::

::: fig চিত্র: মাধ্যম বদলালেও দুই বস্তুর আকর্ষণ বল বদলায় না
<svg viewBox="0 0 520 166" width="520" class="anim">
<g class="s1"><rect x="4" y="34" width="160" height="96" rx="8" style="fill:#eef6fd;stroke:#8fb8d8"/><text x="84" y="24" class="bn b" text-anchor="middle">বাতাসে</text><circle cx="32" cy="76" r="12" class="fillA sA"/><circle cx="136" cy="76" r="12" class="fillB sB"/><polygon points="44.0,73.5 66.0,73.5 66.0,69.5 76.0,76.0 66.0,82.5 66.0,78.5 44.0,78.5" style="fill:#d92d20;stroke:none"/><polygon points="124.0,73.5 102.0,73.5 102.0,69.5 92.0,76.0 102.0,82.5 102.0,78.5 124.0,78.5" style="fill:#d92d20;stroke:none"/><text x="84" y="112" class="bn b tR" text-anchor="middle">বল F</text></g>
<g class="s2"><rect x="180" y="34" width="160" height="96" rx="8" style="fill:#a9d6f5;stroke:#2f7fb8"/><text x="260" y="24" class="bn b" text-anchor="middle">পানিতে</text><circle cx="208" cy="76" r="12" class="fillA sA"/><circle cx="312" cy="76" r="12" class="fillB sB"/><polygon points="220.0,73.5 242.0,73.5 242.0,69.5 252.0,76.0 242.0,82.5 242.0,78.5 220.0,78.5" style="fill:#d92d20;stroke:none"/><polygon points="300.0,73.5 278.0,73.5 278.0,69.5 268.0,76.0 278.0,82.5 278.0,78.5 300.0,78.5" style="fill:#d92d20;stroke:none"/><text x="260" y="112" class="bn b tR" text-anchor="middle">বল F</text></g>
<g class="s3"><rect x="356" y="34" width="160" height="96" rx="8" style="fill:#ffffff;stroke:#8a94a3"/><text x="436" y="24" class="bn b" text-anchor="middle">ফাঁকা স্থানে</text><circle cx="384" cy="76" r="12" class="fillA sA"/><circle cx="488" cy="76" r="12" class="fillB sB"/><polygon points="396.0,73.5 418.0,73.5 418.0,69.5 428.0,76.0 418.0,82.5 418.0,78.5 396.0,78.5" style="fill:#d92d20;stroke:none"/><polygon points="476.0,73.5 454.0,73.5 454.0,69.5 444.0,76.0 454.0,82.5 454.0,78.5 476.0,78.5" style="fill:#d92d20;stroke:none"/><text x="436" y="112" class="bn b tR" text-anchor="middle">বল F</text></g>
<path d="M184 50 q9 -6 18 0 t18 0 t18 0 t18 0 t18 0 t18 0 t18 0 t18 0" class="s2 sA thin"/>
<text x="260" y="156" class="bn small" text-anchor="middle">তিন জায়গাতেই ভর ও দূরত্ব একই, তাই আকর্ষণ বলও একই</text>
</svg>
:::

### নিউটনের মহাকর্ষ সূত্র

::: formula নিউটনের মহাকর্ষ সূত্র
মহাবিশ্বের প্রতিটি বস্তুকণা একে অপরকে নিজের দিকে আকর্ষণ করে। এই আকর্ষণ বলের

- মান বস্তুকণা দুটির **ভরের গুণফলের সমানুপাতিক**,
- মান তাদের মধ্যবর্তী **দূরত্বের বর্গের ব্যস্তানুপাতিক**,
- দিক বস্তুকণা দুটির **সংযোজক সরলরেখা বরাবর**।
:::

"সমানুপাতিক" মানে একটি যত গুণ হয়, অন্যটিও তত গুণ হয়। "ব্যস্তানুপাতিক" মানে একটি বাড়লে অন্যটি সেই অনুপাতে কমে। "সংযোজক সরলরেখা" হলো দুটি বস্তুকণাকে যোগ করা সোজা রেখা।

::: fig চিত্র ৭.১ (পুনরঙ্কন): মহাকর্ষ বল
<svg viewBox="0 0 520 170" width="500" class="anim">
<line x1="100" y1="40" x2="100" y2="86" class="thin"/>
<line x1="420" y1="40" x2="420" y2="86" class="thin"/>
<line x1="103" y1="54" x2="417" y2="54" class="arrow2 sA s2"/>
<text x="260" y="44" class="lbl big tA s2" text-anchor="middle">d</text>
<text x="300" y="44" class="bn small s2" text-anchor="middle">(দূরত্ব)</text>
<line x1="100" y1="100" x2="420" y2="100" class="dash sG s1"/>
<circle cx="100" cy="100" r="14" class="fillA sA"/>
<circle cx="420" cy="100" r="14" class="fillB sB"/>
<g class="s3"><polygon points="116.0,97.5 192.0,97.5 192.0,93.5 202.0,100.0 192.0,106.5 192.0,102.5 116.0,102.5" style="fill:#d92d20;stroke:none"/></g>
<g class="s3"><polygon points="404.0,97.5 328.0,97.5 328.0,93.5 318.0,100.0 328.0,106.5 328.0,102.5 404.0,102.5" style="fill:#d92d20;stroke:none"/></g>
<text x="260" y="128" class="lbl big tR s3" text-anchor="middle">F</text>
<text x="260" y="150" class="bn small s3" text-anchor="middle">(আকর্ষণ বল)</text>
<text x="100" y="136" class="lbl big" text-anchor="middle">m<tspan dy="4" font-size="12">1</tspan></text>
<text x="420" y="136" class="lbl big" text-anchor="middle">m<tspan dy="4" font-size="12">2</tspan></text>
<text x="100" y="158" class="bn small" text-anchor="middle">প্রথম বস্তুকণা</text>
<text x="420" y="158" class="bn small" text-anchor="middle">দ্বিতীয় বস্তুকণা</text>
</svg>
:::

ছবিতে দুটি লাল তীর মুখোমুখি। প্রথম কণা দ্বিতীয়টিকে টানে, দ্বিতীয়টিও প্রথমটিকে টানে।

::: formula মহাকর্ষ সূত্রের গাণিতিক রূপ
$$F = G\,\frac{m_1 m_2}{d^2}$$

| প্রতীক | অর্থ | একক |
|:---:|:---|:---|
| $F$ | দুই বস্তুকণার আকর্ষণ বল | নিউটন |
| $m_1,\ m_2$ | বস্তুকণা দুটির ভর | কিলোগ্রাম |
| $d$ | বস্তুকণা দুটির মধ্যবর্তী দূরত্ব | মিটার |
| $G$ | সর্বজনীন মহাকর্ষীয় ধ্রুবক | নিউটন·মিটার$^2$/কিলোগ্রাম$^2$ |

($G$-এর একক পাঠ্যবইয়ে লেখা নেই; এটি সূত্র থেকে পাওয়া যায়।)
:::

**$G$ কী?** সূত্রের সমানুপাতকে সমীকরণ বানাতে একটি ধ্রুবক লাগে, সেটিই $G$। মহাবিশ্বের সব জায়গায় ও সব বস্তুর জন্য এর মান একই। তাই একে **সর্বজনীন** ধ্রুবক বলে।

::: formula $G$-এর অর্থ
$1$ কিলোগ্রাম ভরের দুটি বস্তুকে $1$ মিটার দূরে রাখলে তারা যে বলে পরস্পরকে আকর্ষণ করে, তার মান সংখ্যায় $G$-এর মানের সমান।

$$F = G\times\frac{1\times 1}{1^2} = G \quad (\text{সংখ্যাগতভাবে})$$
:::

::: concept পাশের বন্ধুর টান টের পাই না কেন?
$G$-এর মান খুবই ছোট একটি সংখ্যা। তাই দুটি সাধারণ বস্তুর টান এত কম যে বোঝাই যায় না। কিন্তু পৃথিবী, চাঁদ বা সূর্যের ভর বিশাল। ভরের গুণফল বড় হওয়ায় তাদের টান সহজেই টের পাওয়া যায়।
:::

### ভর ও দূরত্ব বদলালে বল কত হয়?

**দূরত্ব একই রেখে ভরের গুণফল বদলালে** বল ঠিক তত গুণই হয়।

::: fig চিত্র: ভরের গুণফল বাড়লে বল বাড়ে (তীরের দৈর্ঘ্য বলের অনুপাতে)
<svg viewBox="0 0 520 222" width="520" class="anim">
<g class="s1"><rect x="4" y="40" width="84" height="36" rx="8" class="fillY sN"/><text x="46" y="63" class="bn" text-anchor="middle">১ গুণ</text><line x1="124" y1="58" x2="384" y2="58" class="dash sG thin"/><circle cx="124" cy="58" r="11" class="fillA sA"/><circle cx="384" cy="58" r="11" class="fillB sB"/><polygon points="135.0,55.5 160.0,55.5 160.0,51.5 170.0,58.0 160.0,64.5 160.0,60.5 135.0,60.5" style="fill:#d92d20;stroke:none"/><polygon points="373.0,55.5 348.0,55.5 348.0,51.5 338.0,58.0 348.0,64.5 348.0,60.5 373.0,60.5" style="fill:#d92d20;stroke:none"/><rect x="440" y="40" width="76" height="36" rx="8" class="fillR sR"/><text x="478" y="63" class="num b" text-anchor="middle">F</text></g>
<g class="s2"><rect x="4" y="106" width="84" height="36" rx="8" class="fillY sN"/><text x="46" y="129" class="bn" text-anchor="middle">২ গুণ</text><line x1="124" y1="124" x2="384" y2="124" class="dash sG thin"/><circle cx="124" cy="124" r="11" class="fillA sA"/><circle cx="384" cy="124" r="15.6" class="fillB sB"/><polygon points="135.0,121.5 195.0,121.5 195.0,117.5 205.0,124.0 195.0,130.5 195.0,126.5 135.0,126.5" style="fill:#d92d20;stroke:none"/><polygon points="368.4,121.5 308.4,121.5 308.4,117.5 298.4,124.0 308.4,130.5 308.4,126.5 368.4,126.5" style="fill:#d92d20;stroke:none"/><rect x="440" y="106" width="76" height="36" rx="8" class="fillR sR"/><text x="478" y="129" class="num b" text-anchor="middle">2F</text></g>
<g class="s3"><rect x="4" y="172" width="84" height="36" rx="8" class="fillY sN"/><text x="46" y="195" class="bn" text-anchor="middle">৩ গুণ</text><line x1="124" y1="190" x2="384" y2="190" class="dash sG thin"/><circle cx="124" cy="190" r="11" class="fillA sA"/><circle cx="384" cy="190" r="19" class="fillB sB"/><polygon points="135.0,187.5 230.0,187.5 230.0,183.5 240.0,190.0 230.0,196.5 230.0,192.5 135.0,192.5" style="fill:#d92d20;stroke:none"/><polygon points="365.0,187.5 270.0,187.5 270.0,183.5 260.0,190.0 270.0,196.5 270.0,192.5 365.0,192.5" style="fill:#d92d20;stroke:none"/><rect x="440" y="172" width="76" height="36" rx="8" class="fillR sR"/><text x="478" y="195" class="num b" text-anchor="middle">3F</text></g>
<text x="46" y="22" class="bn b small" text-anchor="middle">ভরের গুণফল</text>
<text x="254" y="22" class="bn b small tA" text-anchor="middle">দূরত্ব একই</text>
<text x="478" y="22" class="bn b tR" text-anchor="middle">বল</text>
</svg>
:::

**ভর একই রেখে দূরত্ব বদলালে** বল অনেক দ্রুত কমে, কারণ সূত্রে দূরত্বের **বর্গ** আছে।

::: fig চিত্র: দূরত্ব বাড়লে বল কমে (তীরের দৈর্ঘ্য বলের অনুপাতে)
<svg viewBox="0 0 520 265" width="520" class="anim">
<g class="s1"><line x1="34" y1="32" x2="34" y2="50" class="thin"/><line x1="159" y1="32" x2="159" y2="50" class="thin"/><line x1="36" y1="38" x2="157" y2="38" class="arrow2 sA"/><text x="96.5" y="31" class="lbl tA" text-anchor="middle">d</text><line x1="34" y1="62" x2="159" y2="62" class="dash sG thin"/><circle cx="34" cy="62" r="11" class="fillA sA"/><circle cx="159" cy="62" r="11" class="fillB sB"/><polygon points="45.0,59.5 80.0,59.5 80.0,55.5 90.0,62.0 80.0,68.5 80.0,64.5 45.0,64.5" style="fill:#d92d20;stroke:none"/><polygon points="148.0,59.5 113.0,59.5 113.0,55.5 103.0,62.0 113.0,68.5 113.0,64.5 148.0,64.5" style="fill:#d92d20;stroke:none"/><rect x="440" y="42" width="76" height="38" rx="8" class="fillR sR"/><text x="478" y="67" class="num b" text-anchor="middle">F</text></g>
<line x1="4" y1="96" x2="516" y2="96" class="grid"/>
<g class="s2"><line x1="34" y1="120" x2="34" y2="138" class="thin"/><line x1="284" y1="120" x2="284" y2="138" class="thin"/><line x1="36" y1="126" x2="282" y2="126" class="arrow2 sA"/><text x="159.0" y="119" class="lbl tA" text-anchor="middle">2d</text><line x1="34" y1="150" x2="284" y2="150" class="dash sG thin"/><circle cx="34" cy="150" r="11" class="fillA sA"/><circle cx="284" cy="150" r="11" class="fillB sB"/><polygon points="45.0,147.5 46.2,147.5 46.2,143.5 56.2,150.0 46.2,156.5 46.2,152.5 45.0,152.5" style="fill:#d92d20;stroke:none"/><polygon points="273.0,147.5 271.8,147.5 271.8,143.5 261.8,150.0 271.8,156.5 271.8,152.5 273.0,152.5" style="fill:#d92d20;stroke:none"/><rect x="440" y="130" width="76" height="38" rx="8" class="fillR sR"/><text x="478" y="155" class="num b" text-anchor="middle">F/4</text></g>
<line x1="4" y1="184" x2="516" y2="184" class="grid"/>
<g class="s3"><line x1="34" y1="208" x2="34" y2="226" class="thin"/><line x1="409" y1="208" x2="409" y2="226" class="thin"/><line x1="36" y1="214" x2="407" y2="214" class="arrow2 sA"/><text x="221.5" y="207" class="lbl tA" text-anchor="middle">3d</text><line x1="34" y1="238" x2="409" y2="238" class="dash sG thin"/><circle cx="34" cy="238" r="11" class="fillA sA"/><circle cx="409" cy="238" r="11" class="fillB sB"/><polygon points="45.0,233.5 50.0,238.0 45.0,242.5" style="fill:#d92d20;stroke:none"/><polygon points="398.0,233.5 393.0,238.0 398.0,242.5" style="fill:#d92d20;stroke:none"/><rect x="440" y="218" width="76" height="38" rx="8" class="fillR sR"/><text x="478" y="243" class="num b" text-anchor="middle">F/9</text></g>
<text x="478" y="20" class="bn b tR" text-anchor="middle">বল</text>
</svg>
:::

| যা বদলাল | কত গুণ | বল কত হলো |
|:---|:---:|:---:|
| ভরের গুণফল | $2$ গুণ | $2F$ |
| ভরের গুণফল | $3$ গুণ | $3F$ |
| দূরত্ব | $2$ গুণ | $\dfrac{F}{2^2}=\dfrac{F}{4}$ |
| দূরত্ব | $3$ গুণ | $\dfrac{F}{3^2}=\dfrac{F}{9}$ |

::: warn দূরত্ব ২ গুণ মানে বল অর্ধেক নয়
দূরত্ব $2$ গুণ করলে বল $\dfrac12$ নয়, $\dfrac14$ হয়। আগে দূরত্বের গুণকে বর্গ করো, তারপর উল্টে দাও।
:::

::: example উদাহরণ ১ (বাড়তি): ভর ও দূরত্ব বদলালে
দুটি বস্তুর আকর্ষণ বল $F$। (ক) দূরত্ব না বদলে একটি বস্তুর ভর $2$ গুণ ও অন্যটির ভর $3$ গুণ করলে বল কত হবে? (খ) ভর না বদলে দূরত্ব $4$ গুণ করলে বল কত হবে?

::: sol
**দেওয়া আছে:** প্রথমে বল $F$, ভর $m_1$ ও $m_2$, দূরত্ব $d$।

**সূত্র:** $F = G\dfrac{m_1 m_2}{d^2}$

**(ক)** নতুন ভর $2m_1$ ও $3m_2$।

$$\begin{aligned}
F_1 &= G\,\frac{2m_1 \times 3m_2}{d^2} \\
&= 6\times G\,\frac{m_1 m_2}{d^2} \\
&= 6F
\end{aligned}$$

**(খ)** নতুন দূরত্ব $4d$।

$$\begin{aligned}
F_2 &= G\,\frac{m_1 m_2}{(4d)^2} \\
&= \frac{1}{16}\times G\,\frac{m_1 m_2}{d^2} \\
&= \frac{F}{16}
\end{aligned}$$

**উত্তর:** (ক) বল $6$ গুণ হবে; (খ) বল $16$ ভাগের $1$ ভাগ হবে।
:::
:::

::: example উদাহরণ ২ (বাড়তি): দুটিই একসঙ্গে বদলালে
দুটি বস্তুর আকর্ষণ বল $36$ নিউটন। ভরের গুণফল $2$ গুণ এবং দূরত্ব $3$ গুণ করা হলো। এখন আকর্ষণ বল কত?

::: sol
**দেওয়া আছে:** আগের বল $F = 36$ নিউটন; ভরের গুণফল $2$ গুণ; দূরত্ব $3$ গুণ।

**সূত্র:** $F = G\dfrac{m_1 m_2}{d^2}$

ভরের গুণফলের জন্য বল $2$ গুণ হয়, আর দূরত্বের জন্য $\dfrac{1}{3^2}=\dfrac19$ হয়।

$$\begin{aligned}
\text{নতুন বল} &= 36\times 2\times\frac{1}{9} \\
&= 8
\end{aligned}$$

**উত্তর:** $8$ নিউটন।
:::
:::

### পৃথিবী ও অন্য গ্রহ সূর্যের চারদিকে ঘোরে কেন?

::: concept সুতায় বাঁধা ঢিল
সুতায় একটি ঢিল বেঁধে মাথার উপর ঘোরাও। সুতার টান ঢিলটিকে তোমার চারদিকে ঘুরিয়ে রাখে। সুতা ছেড়ে দিলেই ঢিল দূরে ছুটে যায়। সূর্য ও পৃথিবীর মাঝে সুতা নেই, সেই কাজটি করে **মহাকর্ষ বল**।
:::

::: fig চিত্র: মহাকর্ষ বলের টানে পৃথিবী সূর্যের চারদিকে ঘোরে (আকার ও দূরত্ব মাপমতো নয়)
<svg viewBox="0 0 520 350" width="480" class="anim">
<rect x="0" y="0" width="520" height="350" rx="10" style="fill:#16233f;stroke:none"/>
<circle cx="30" cy="40" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="70" cy="120" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="40" cy="250" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="90" cy="310" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="120" cy="30" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="410" cy="30" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="480" cy="90" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="500" cy="200" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="440" cy="310" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="470" cy="260" r="1.4" class="" style="fill:#fff;stroke:none"/>
<circle cx="220" cy="175" r="108" class="dash" style="stroke:#9fb3d1"/>
<circle cx="220" cy="175" r="34" class="" style="fill:#ffc93c;stroke:#f08c00;stroke-width:3"/>
<text x="220" y="180" class="bn b" text-anchor="middle">সূর্য</text>
<g transform="rotate(-35 220 175)"><g transform="translate(328 175) scale(0.260)"><circle cx="0" cy="0" r="50" class="" style="fill:#8cc8f2;stroke:#1b6ca8"/><path d="M-30 -32 C-18 -46 2 -44 6 -32 C10 -22 -4 -20 -8 -10 C-12 0 -26 -4 -32 -12 C-36 -20 -36 -26 -30 -32 Z" class="" style="fill:#7cc58a;stroke:#3d8a50;stroke-width:1"/><path d="M12 -8 C24 -16 40 -10 41 4 C42 18 30 30 22 32 C14 32 16 18 10 10 C6 4 6 -4 12 -8 Z" class="" style="fill:#7cc58a;stroke:#3d8a50;stroke-width:1"/><path d="M-22 18 C-12 12 -4 20 -6 30 C-8 40 -18 38 -22 32 C-26 26 -28 22 -22 18 Z" class="" style="fill:#7cc58a;stroke:#3d8a50;stroke-width:1"/></g><line x1="312" y1="175" x2="276" y2="175" class="thick arrow" style="stroke:#ff6b5e"/><g transform="rotate(35 362 175)"><text x="362" y="180" class="bn b tW" text-anchor="middle">পৃথিবী</text><animateTransform attributeName="transform" type="rotate" from="35 362 175" to="395 362 175" dur="14s" repeatCount="indefinite"/></g><animateTransform attributeName="transform" type="rotate" from="-35 220 175" to="-395 220 175" dur="14s" repeatCount="indefinite"/></g>
<line x1="400" y1="238" x2="424" y2="238" class="thick arrow" style="stroke:#ff6b5e"/>
<text x="432" y="243" class="bn small tW" text-anchor="start">মহাকর্ষ বল</text>
<line x1="400" y1="270" x2="424" y2="270" class="dash" style="stroke:#9fb3d1"/>
<text x="432" y="275" class="bn small tW" text-anchor="start">কক্ষপথ</text>
</svg>
:::

::: task ভেবে বলো (পাঠ্যবই পৃষ্ঠা ৬৭)
মহাকর্ষ বলের প্রভাবে পৃথিবী সূর্যের চারদিকে ঘোরে। অন্য সব গ্রহ সূর্যের চারদিকে ঘোরে কেন?

::: sol
মহাবিশ্বের যেকোনো দুটি বস্তু একে অপরকে আকর্ষণ করে। তাই সূর্য ও প্রতিটি গ্রহের মধ্যেও মহাকর্ষ বল কাজ করে। সূর্যের ভর গ্রহগুলোর তুলনায় অনেক বেশি। চলমান গ্রহগুলোকে এই বল সব সময় সূর্যের দিকে টানে। ফলে তারা সোজা পথে দূরে চলে যেতে পারে না, নিজ নিজ কক্ষপথে সূর্যের চারদিকে ঘোরে।

**উত্তর:** সূর্য ও গ্রহগুলোর মধ্যকার মহাকর্ষ বলের কারণে।
:::
:::
