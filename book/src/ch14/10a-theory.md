## ১৪.৭ ঘূর্ণন প্রতিসমতা

রেখা প্রতিসমতায় আমরা চিত্রকে ভাঁজ করেছি বা আয়নায় দেখেছি। এবার চিত্রকে ভাঁজ না করে একটি বিন্দুর চারদিকে **ঘোরাব** এবং দেখব, ঘোরানোর পরে চিত্রটি আগের মতো দেখায় কি না।

### ঘূর্ণন মানে কী

::: concept ঘুরলে কী বদলায়, কী বদলায় না
একটি কাগজের ত্রিভুজ টেবিলে রেখে একটি বিন্দু $O$-কে স্থির ধরে ঘোরাও। ত্রিভুজটির বাহু, কোণ, ক্ষেত্রফল কিছুই বদলায় না; বদলায় শুধু তার **অবস্থান**। অর্থাৎ ঘূর্ণনে আকৃতি ও আকার একই থাকে।
:::

::: fig চিত্র: $O$ বিন্দুর সাপেক্ষে ত্রিভুজ $ABC$-কে $75^\circ$ ঘোরানো
<svg viewBox="0 0 350 250" width="330" class="anim">
<polygon points="250,190 320,190 250,145" class="fillA sA s1"/>
<circle cx="170" cy="205" r="3" class="dot s1"/>
<text x="170" y="226.5" class="lbl s1" text-anchor="middle">O</text>
<text x="238" y="189.5" class="lbl s1" text-anchor="middle">A</text>
<text x="333" y="198.5" class="lbl s1" text-anchor="middle">B</text>
<text x="250" y="138.5" class="lbl s1" text-anchor="middle">C</text>
<line x1="170" y1="205" x2="320" y2="190" class="dash aux s2"/>
<path d="M318.3 182.3 A150 150 0 0 0 201.9 58.4" class="arc draw s3" pathLength="1"/>
<line x1="170" y1="205" x2="194.3" y2="56.2" class="dash aux s4"/>
<path d="M217.8 200.2 A48 48 0 0 0 177.7 157.6" class="arc arrow s4"/>
<text x="212.7" y="160.2" class="num tB s4" text-anchor="middle">75°</text>
<polygon points="176.2,123.8 194.3,56.2 132.7,112.2" class="fillB sB s5"/>
<text x="167.3" y="139.4" class="lbl s5" text-anchor="middle">A′</text>
<text x="200.9" y="49" class="lbl s5" text-anchor="middle">B′</text>
<text x="118.3" y="113.8" class="lbl s5" text-anchor="middle">C′</text>
<text x="262" y="235" class="bn tA s1" text-anchor="middle">আদি অবস্থান</text>
<text x="250" y="50" class="bn tB s5" text-anchor="middle">নতুন অবস্থান</text>
</svg>
:::

::: formula ঘূর্ণনের চারটি শব্দ
- **ঘূর্ণন কেন্দ্র:** যে স্থির বিন্দুর সাপেক্ষে বস্তুটি ঘোরে (উপরের চিত্রে $O$)।
- **ঘূর্ণন কোণ:** ঘূর্ণনের সময় বস্তুটি যে পরিমাণ কোণে ঘোরে (উপরের চিত্রে $75^\circ$)।
- **পূর্ণ ঘূর্ণন:** একবার পুরো ঘোরা, কোণ $360^\circ$।
- **অর্ধ ঘূর্ণন:** অর্ধেক ঘোরা, কোণ $180^\circ$। একইভাবে এক-চতুর্থাংশ ঘূর্ণনের কোণ $360^\circ\div4=90^\circ$।
:::

ঘোরানো যায় দুই দিকে। গণিতে ঘড়ির কাঁটার **বিপরীত** দিককে **ধনাত্মক** ধরা হয়।

::: fig চিত্র: ঘূর্ণনের দিক
<svg viewBox="0 0 395 186" width="360">
<circle cx="95" cy="75" r="52" class="fillW"/>
<circle cx="95" cy="75" r="2.5" class="dot"/>
<line x1="142" y1="75" x2="147" y2="75" class="thin"/>
<line x1="135.7" y1="51.5" x2="140" y2="49" class="thin"/>
<line x1="118.5" y1="34.3" x2="121" y2="30" class="thin"/>
<line x1="95" y1="28" x2="95" y2="23" class="thin"/>
<line x1="71.5" y1="34.3" x2="69" y2="30" class="thin"/>
<line x1="54.3" y1="51.5" x2="50" y2="49" class="thin"/>
<line x1="48" y1="75" x2="43" y2="75" class="thin"/>
<line x1="54.3" y1="98.5" x2="50" y2="101" class="thin"/>
<line x1="71.5" y1="115.7" x2="69" y2="120" class="thin"/>
<line x1="95" y1="122" x2="95" y2="127" class="thin"/>
<line x1="118.5" y1="115.7" x2="121" y2="120" class="thin"/>
<line x1="135.7" y1="98.5" x2="140" y2="101" class="thin"/>
<line x1="95" y1="75" x2="95" y2="41" class="sB thick"/>
<path d="M84.2 13.9 A62 62 0 0 0 33.9 64.2" class="sB arrow"/>
<text x="95" y="158" class="bn tB b" text-anchor="middle">ঘড়ির কাঁটার বিপরীত দিক</text>
<text x="95" y="178" class="bn tB" text-anchor="middle">ধনাত্মক (+)</text>
<circle cx="300" cy="75" r="52" class="fillW"/>
<circle cx="300" cy="75" r="2.5" class="dot"/>
<line x1="347" y1="75" x2="352" y2="75" class="thin"/>
<line x1="340.7" y1="51.5" x2="345" y2="49" class="thin"/>
<line x1="323.5" y1="34.3" x2="326" y2="30" class="thin"/>
<line x1="300" y1="28" x2="300" y2="23" class="thin"/>
<line x1="276.5" y1="34.3" x2="274" y2="30" class="thin"/>
<line x1="259.3" y1="51.5" x2="255" y2="49" class="thin"/>
<line x1="253" y1="75" x2="248" y2="75" class="thin"/>
<line x1="259.3" y1="98.5" x2="255" y2="101" class="thin"/>
<line x1="276.5" y1="115.7" x2="274" y2="120" class="thin"/>
<line x1="300" y1="122" x2="300" y2="127" class="thin"/>
<line x1="323.5" y1="115.7" x2="326" y2="120" class="thin"/>
<line x1="340.7" y1="98.5" x2="345" y2="101" class="thin"/>
<line x1="300" y1="75" x2="300" y2="41" class="sA thick"/>
<path d="M310.8 13.9 A62 62 0 0 1 361.1 64.2" class="sA arrow"/>
<text x="300" y="158" class="bn tA b" text-anchor="middle">ঘড়ির কাঁটার দিক</text>
<text x="300" y="178" class="bn tA" text-anchor="middle">ঋণাত্মক (−)</text>
</svg>
:::

::: warn
দৈনন্দিন জীবনে ঘড়ির কাঁটার দিকটিই স্বাভাবিক মনে হয়, তাই অনেকে সেটিকেই ধনাত্মক লেখে। মনে রেখো, ধনাত্মক দিক হলো ঘড়ির কাঁটার **বিপরীত** দিক।
:::

### ঘূর্ণন প্রতিসমতা ও তার মাত্রা

::: concept চোখ বন্ধ করে খেলা
তুমি চোখ বন্ধ করলে, আর বন্ধু টেবিলের বর্গাকার কার্ডটি তার কেন্দ্রের সাপেক্ষে $90^\circ$ ঘুরিয়ে দিল। চোখ খুলে তুমি কোনো পার্থক্যই ধরতে পারবে না। কার্ডটির এই গুণটিই **ঘূর্ণন প্রতিসমতা**। সাইকেলের চাকা, সিলিং ফ্যান ও বর্গে এই গুণ আছে।
:::

::: formula ঘূর্ণন প্রতিসমতা (Rotational symmetry)
কোনো নির্দিষ্ট বিন্দুর সাপেক্ষে ঘোরানোর পরে বস্তুটি নতুন অবস্থানে দেখতে হুবহু আদি অবস্থানের মতো হলে বলা হয়, বস্তুটির **ঘূর্ণন প্রতিসমতা** আছে।

একবার পূর্ণ ঘূর্ণনে ($360^\circ$) যতটি অবস্থানে বস্তুটি দেখতে আদি অবস্থানের মতো হয়, সেই সংখ্যাই **ঘূর্ণন প্রতিসমতার মাত্রা**।
:::

#### চার পাখার ফ্যান

ফ্যানটির চারটি পাখা একই রকম। পাখাগুলো চিনতে $A,B,C,D$ নাম দিই এবং $A$ পাখাকে আলাদা রঙ করি। প্রতিবার ফ্যানটিকে ধনাত্মক দিকে $90^\circ$ ঘোরাই।

::: fig চিত্র: চার পাখার ফ্যানের পরপর $90^\circ$ ঘূর্ণন
<svg viewBox="0 0 630 174" width="560" class="anim">
<g class="s1">
<path d="M62 66 L24 66 C29.3 50 50.6 53.1 62 66 Z" class="fillB sB"/>
<path d="M62 66 L62 104 C46 98.7 49.1 77.4 62 66 Z" class="fillA sA"/>
<path d="M62 66 L100 66 C94.7 82 73.4 78.9 62 66 Z" class="fillA sA"/>
<path d="M62 66 L62 28 C78 33.3 74.9 54.6 62 66 Z" class="fillA sA"/>
<circle cx="62" cy="66" r="3" class="dot"/>
<text x="13" y="71.5" class="lbl tB b" text-anchor="middle">A</text>
<text x="62" y="120.5" class="lbl" text-anchor="middle">B</text>
<text x="111" y="71.5" class="lbl" text-anchor="middle">C</text>
<text x="62" y="22.5" class="lbl" text-anchor="middle">D</text>
<text x="62" y="164" class="num b" text-anchor="middle">0°</text>
</g>
<path d="M78 126 Q125 150 170 126" class="arc arrow s2"/>
<text x="125" y="156" class="num tB s2" text-anchor="middle">+90°</text>
<g class="s3">
<path d="M188 66 L188 104 C172 98.7 175.1 77.4 188 66 Z" class="fillB sB"/>
<path d="M188 66 L226 66 C220.7 82 199.4 78.9 188 66 Z" class="fillA sA"/>
<path d="M188 66 L188 28 C204 33.3 200.9 54.6 188 66 Z" class="fillA sA"/>
<path d="M188 66 L150 66 C155.3 50 176.6 53.1 188 66 Z" class="fillA sA"/>
<circle cx="188" cy="66" r="3" class="dot"/>
<text x="188" y="120.5" class="lbl tB b" text-anchor="middle">A</text>
<text x="237" y="71.5" class="lbl" text-anchor="middle">B</text>
<text x="188" y="22.5" class="lbl" text-anchor="middle">C</text>
<text x="139" y="71.5" class="lbl" text-anchor="middle">D</text>
<text x="188" y="164" class="num b" text-anchor="middle">90°</text>
</g>
<path d="M204 126 Q251 150 296 126" class="arc arrow s4"/>
<text x="251" y="156" class="num tB s4" text-anchor="middle">+90°</text>
<g class="s5">
<path d="M314 66 L352 66 C346.7 82 325.4 78.9 314 66 Z" class="fillB sB"/>
<path d="M314 66 L314 28 C330 33.3 326.9 54.6 314 66 Z" class="fillA sA"/>
<path d="M314 66 L276 66 C281.3 50 302.6 53.1 314 66 Z" class="fillA sA"/>
<path d="M314 66 L314 104 C298 98.7 301.1 77.4 314 66 Z" class="fillA sA"/>
<circle cx="314" cy="66" r="3" class="dot"/>
<text x="363" y="71.5" class="lbl tB b" text-anchor="middle">A</text>
<text x="314" y="22.5" class="lbl" text-anchor="middle">B</text>
<text x="265" y="71.5" class="lbl" text-anchor="middle">C</text>
<text x="314" y="120.5" class="lbl" text-anchor="middle">D</text>
<text x="314" y="164" class="num b" text-anchor="middle">180°</text>
</g>
<path d="M330 126 Q377 150 422 126" class="arc arrow s6"/>
<text x="377" y="156" class="num tB s6" text-anchor="middle">+90°</text>
<g class="s7">
<path d="M440 66 L440 28 C456 33.3 452.9 54.6 440 66 Z" class="fillB sB"/>
<path d="M440 66 L402 66 C407.3 50 428.6 53.1 440 66 Z" class="fillA sA"/>
<path d="M440 66 L440 104 C424 98.7 427.1 77.4 440 66 Z" class="fillA sA"/>
<path d="M440 66 L478 66 C472.7 82 451.4 78.9 440 66 Z" class="fillA sA"/>
<circle cx="440" cy="66" r="3" class="dot"/>
<text x="440" y="22.5" class="lbl tB b" text-anchor="middle">A</text>
<text x="391" y="71.5" class="lbl" text-anchor="middle">B</text>
<text x="440" y="120.5" class="lbl" text-anchor="middle">C</text>
<text x="489" y="71.5" class="lbl" text-anchor="middle">D</text>
<text x="440" y="164" class="num b" text-anchor="middle">270°</text>
</g>
<path d="M456 126 Q503 150 548 126" class="arc arrow s8"/>
<text x="503" y="156" class="num tB s8" text-anchor="middle">+90°</text>
<g class="s9">
<path d="M566 66 L528 66 C533.3 50 554.6 53.1 566 66 Z" class="fillB sB"/>
<path d="M566 66 L566 104 C550 98.7 553.1 77.4 566 66 Z" class="fillA sA"/>
<path d="M566 66 L604 66 C598.7 82 577.4 78.9 566 66 Z" class="fillA sA"/>
<path d="M566 66 L566 28 C582 33.3 578.9 54.6 566 66 Z" class="fillA sA"/>
<circle cx="566" cy="66" r="3" class="dot"/>
<text x="517" y="71.5" class="lbl tB b" text-anchor="middle">A</text>
<text x="566" y="120.5" class="lbl" text-anchor="middle">B</text>
<text x="615" y="71.5" class="lbl" text-anchor="middle">C</text>
<text x="566" y="22.5" class="lbl" text-anchor="middle">D</text>
<text x="566" y="164" class="num b" text-anchor="middle">360°</text>
</g>
</svg>
:::

নাম ও রঙ মুছে ফেললে পাঁচটি ছবি অবিকল এক রকম। আদি অবস্থানের পরে $90^\circ$, $180^\circ$, $270^\circ$ ও $360^\circ$ কোণে মোট $4$ বার ফ্যানটি আগের মতো দেখায়। তাই ফ্যানটির ঘূর্ণন প্রতিসমতার মাত্রা $4$।

::: fig চিত্র: $A$ পাখাটি এক পূর্ণ ঘূর্ণনে চারটি থামার জায়গা পায় (ওয়েব সংস্করণে ফ্যানটি ঘোরে)
<svg viewBox="0 0 228 232" width="215">
<circle cx="112" cy="114" r="86" class="dash thin sG"/>
<line x1="192" y1="114" x2="204" y2="114" class="sG"/>
<line x1="112" y1="34" x2="112" y2="22" class="sG"/>
<line x1="32" y1="114" x2="20" y2="114" class="sG"/>
<line x1="112" y1="194" x2="112" y2="206" class="sG"/>
<g><path d="M112 114 L38 114 C48.4 82.9 89.8 88.8 112 114 Z" class="fillB sB"/><path d="M112 114 L112 188 C80.9 177.6 86.8 136.2 112 114 Z" class="fillA sA"/><path d="M112 114 L186 114 C175.6 145.1 134.2 139.2 112 114 Z" class="fillA sA"/><path d="M112 114 L112 40 C143.1 50.4 137.2 91.8 112 114 Z" class="fillA sA"/><circle cx="112" cy="114" r="4" class="dot"/><animateTransform attributeName="transform" type="rotate" values="0 112 114;0 112 114;-90 112 114;-90 112 114;-180 112 114;-180 112 114;-270 112 114;-270 112 114;-360 112 114" keyTimes="0.0000;0.1125;0.2500;0.3625;0.5000;0.6125;0.7500;0.8625;1.0000" dur="6.4s" repeatCount="indefinite"/></g>
<text x="10" y="119.5" class="num" text-anchor="middle">1</text>
<text x="112" y="221.5" class="num" text-anchor="middle">2</text>
<text x="214" y="119.5" class="num" text-anchor="middle">3</text>
<text x="112" y="17.5" class="num" text-anchor="middle">4</text>
<path d="M21.4 130 A92 92 0 0 0 88.2 202.9" class="arc arrow"/>
<text x="28.8" y="194.4" class="num tB" text-anchor="middle">+90°</text>
</svg>
:::

::: warn
$0^\circ$ ও $360^\circ$ অবস্থান আসলে একই। দুটিকেই গুনলে ফ্যানের মাত্রা ভুল করে $5$ হয়ে যায়। শুরুর অবস্থান ($0^\circ$) বাদ দিয়ে $360^\circ$ পর্যন্ত গোনো।
:::

#### বর্গ

বর্গের ঘূর্ণন কেন্দ্র তার **কর্ণ দুইটির ছেদবিন্দু**। কেন্দ্র থেকে চারটি শীর্ষের দূরত্ব সমান, আর পাশাপাশি দুই শীর্ষ কেন্দ্রে $90^\circ$ কোণ তৈরি করে। তাই এক-চতুর্থাংশ ঘোরালে প্রতিটি শীর্ষ ঠিক পরের শীর্ষের জায়গায় বসে। নিচে $P$ শীর্ষটিকে অনুসরণ করো; পাঠ্যবইয়ের মতো এখানে বর্গটি ঘড়ির কাঁটার দিকে ঘুরছে।

::: fig চিত্র: চারটি এক-চতুর্থাংশ ঘূর্ণনে বর্গের $P$ শীর্ষের অবস্থান
<svg viewBox="0 0 630 170" width="560" class="anim">
<g class="s1">
<rect x="26" y="34" width="72" height="72" class="fillA sA"/>
<line x1="26" y1="34" x2="98" y2="106" class="dash thin sG"/>
<line x1="26" y1="106" x2="98" y2="34" class="dash thin sG"/>
<circle cx="62" cy="70" r="2.5" class="dot"/>
<circle cx="98" cy="34" r="4.5" class="fillRed nostroke"/>
<text x="107.9" y="29.6" class="lbl tB b" text-anchor="middle">P</text>
<text x="62" y="162" class="num b" text-anchor="middle">0°</text>
</g>
<path d="M78 58 A20 20 0 0 1 78 82" class="arc arrow s2"/>
<path d="M114 70 H136" class="sB arrow s2"/>
<g class="s3">
<rect x="152" y="34" width="72" height="72" class="fillA sA"/>
<line x1="152" y1="34" x2="224" y2="106" class="dash thin sG"/>
<line x1="152" y1="106" x2="224" y2="34" class="dash thin sG"/>
<circle cx="188" cy="70" r="2.5" class="dot"/>
<circle cx="224" cy="106" r="4.5" class="fillRed nostroke"/>
<text x="233.9" y="121.4" class="lbl tB b" text-anchor="middle">P</text>
<text x="188" y="162" class="num b" text-anchor="middle">90°</text>
</g>
<path d="M200 86 A20 20 0 0 1 176 86" class="arc arrow s4"/>
<path d="M240 70 H262" class="sB arrow s4"/>
<g class="s5">
<rect x="278" y="34" width="72" height="72" class="fillA sA"/>
<line x1="278" y1="34" x2="350" y2="106" class="dash thin sG"/>
<line x1="278" y1="106" x2="350" y2="34" class="dash thin sG"/>
<circle cx="314" cy="70" r="2.5" class="dot"/>
<circle cx="278" cy="106" r="4.5" class="fillRed nostroke"/>
<text x="268.1" y="121.4" class="lbl tB b" text-anchor="middle">P</text>
<text x="314" y="162" class="num b" text-anchor="middle">180°</text>
</g>
<path d="M298 82 A20 20 0 0 1 298 58" class="arc arrow s6"/>
<path d="M366 70 H388" class="sB arrow s6"/>
<g class="s7">
<rect x="404" y="34" width="72" height="72" class="fillA sA"/>
<line x1="404" y1="34" x2="476" y2="106" class="dash thin sG"/>
<line x1="404" y1="106" x2="476" y2="34" class="dash thin sG"/>
<circle cx="440" cy="70" r="2.5" class="dot"/>
<circle cx="404" cy="34" r="4.5" class="fillRed nostroke"/>
<text x="394.1" y="29.6" class="lbl tB b" text-anchor="middle">P</text>
<text x="440" y="162" class="num b" text-anchor="middle">270°</text>
</g>
<path d="M428 54 A20 20 0 0 1 452 54" class="arc arrow s8"/>
<path d="M492 70 H514" class="sB arrow s8"/>
<g class="s9">
<rect x="530" y="34" width="72" height="72" class="fillA sA"/>
<line x1="530" y1="34" x2="602" y2="106" class="dash thin sG"/>
<line x1="530" y1="106" x2="602" y2="34" class="dash thin sG"/>
<circle cx="566" cy="70" r="2.5" class="dot"/>
<circle cx="602" cy="34" r="4.5" class="fillRed nostroke"/>
<text x="611.9" y="29.6" class="lbl tB b" text-anchor="middle">P</text>
<text x="566" y="162" class="num b" text-anchor="middle">360°</text>
</g>
</svg>
:::

চারবার ঘোরার পর $P$ নিজের জায়গায় ফিরে আসে, আর প্রতিবারই বর্গটি আগের মতো দেখায়। তাই বর্গের ঘূর্ণন প্রতিসমতার মাত্রা $4$। বিপরীত দিকে ঘোরালেও মাত্রা একই থাকে।

#### সব চিত্রেরই অন্তত ১ মাত্রা

যেকোনো চিত্রকে পুরো $360^\circ$ ঘোরালে সেটি আদি অবস্থানে ফিরে আসে। তাই **প্রত্যেক জ্যামিতিক চিত্রের ঘূর্ণন প্রতিসমতার মাত্রা কমপক্ষে $1$**।

::: tip মাত্রা ১ হলে কী লিখবে
মাত্রা $1$ মানে চিত্রটি শুধু পুরো এক পাক ঘুরে এসেই মেলে। এমন চিত্রকে সাধারণত «ঘূর্ণন প্রতিসমতা নেই» বলা হয়। কোনো চিত্রের «ঘূর্ণন প্রতিসমতা আছে» বললে বোঝায় মাত্রা $1$ এর বেশি।
:::
