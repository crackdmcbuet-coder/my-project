## ১২.৪ ট্রান্সফর্মার

মোবাইলের চার্জার $220\,\mathrm{V}$-এর লাইনে লাগাও, অথচ ফোন পায় মাত্র কয়েক ভোল্ট। ভোল্টেজ কমানো-বাড়ানোর এই কাজে যে যন্ত্রটি লাগে, তার নাম ট্রান্সফর্মার (Transformer)। পাঠ্যবইয়ে এটি আছে ১২.৩.২ অনুচ্ছেদে (পৃষ্ঠা ৩৪০-৩৪২)। আগের অংশের তড়িৎ চুম্বকীয় আবেশই এখানে কাজে লাগবে: **চৌম্বক ক্ষেত্র বদলালে কয়েলে ভোল্টেজ তৈরি হয়।**

### মূলনীতি

::: concept পুকুরের ঢেউ
পুকুরের এক পাড়ে হাত দিয়ে পানি নাড়ালে ঢেউ গিয়ে অন্য পাড়ের কাগজের নৌকাটাকে দোলায়। হাত আর নৌকার মধ্যে কোনো দড়ি বাঁধা নেই, মাঝখানে আছে শুধু পানি। আবার হাতটা পানিতে ডুবিয়ে স্থির রাখলে নৌকা দোলে না।

ট্রান্সফর্মারে হাতের কাজ করে প্রথম কয়েলের এসি প্রবাহ, পানির কাজ করে লোহার ভেতরের চৌম্বক ক্ষেত্র, আর নৌকার মতো সাড়া দেয় দ্বিতীয় কয়েল। এখানেও ক্ষেত্রটা **বদলাতে থাকা** চাই, স্থির থাকলে কাজ হবে না।
:::

::: formula ট্রান্সফর্মার (Transformer)
যে যন্ত্রে সরাসরি বৈদ্যুতিক সংযোগ ছাড়াই, পরিবর্তনশীল চৌম্বক ক্ষেত্রের সাহায্যে এক কয়েল থেকে অন্য কয়েলে বিদ্যুৎ পাঠানো হয়, তাকে **ট্রান্সফর্মার** বলে।

**মূলনীতি:** তড়িৎ চুম্বকীয় আবেশ। একটি কয়েলের ভেতরের চৌম্বক ক্ষেত্রের পরিবর্তন হলে সেই কয়েলে তড়িচ্চালক শক্তি বা EMF আবিষ্ট হয়।
:::

::: fig চিত্র: এক কয়েল থেকে অন্য কয়েলে বিদ্যুৎ পৌঁছানোর চারটি ধাপ
<svg viewBox="0 0 590 164" width="540" class="anim">
<g class="s1">
<rect x="6" y="20" width="128" height="88" rx="10" class="fillB sB"/>
<text x="70" y="51" class="bn b tB" text-anchor="middle">এসি ভোল্টেজ</text>
<text x="70" y="70" class="bn small" text-anchor="middle">প্রাইমারি কয়েলে</text>
<text x="70" y="89" class="bn small" text-anchor="middle">প্রবাহ বারবার বদলায়</text>
</g>
<g class="s2">
<line x1="137" y1="64" x2="153" y2="64" class="arrow thick"/>
<rect x="156" y="20" width="128" height="88" rx="10" class="fillD sD"/>
<text x="220" y="51" class="bn b tD" text-anchor="middle">পরিবর্তনশীল</text>
<text x="220" y="70" class="bn small" text-anchor="middle">চৌম্বক ক্ষেত্র</text>
<text x="220" y="89" class="bn small" text-anchor="middle">বাড়ে, কমে, উল্টায়</text>
</g>
<g class="s3">
<line x1="287" y1="64" x2="303" y2="64" class="arrow thick"/>
<rect x="306" y="20" width="128" height="88" rx="10" class="fillN sN"/>
<text x="370" y="51" class="bn b " text-anchor="middle">লোহার কোর</text>
<text x="370" y="70" class="bn small" text-anchor="middle">ক্ষেত্রকে অন্য</text>
<text x="370" y="89" class="bn small" text-anchor="middle">কয়েলে পৌঁছে দেয়</text>
</g>
<g class="s4">
<line x1="437" y1="64" x2="453" y2="64" class="arrow thick"/>
<rect x="456" y="20" width="128" height="88" rx="10" class="fillC sC"/>
<text x="520" y="51" class="bn b tC" text-anchor="middle">আবিষ্ট ভোল্টেজ</text>
<text x="520" y="70" class="bn small" text-anchor="middle">সেকেন্ডারি কয়েলে</text>
<text x="520" y="89" class="bn small" text-anchor="middle">EMF তৈরি হয়</text>
</g>
<g class="s5">
<path d="M70 112 V134 H520 V112" class="dash thin"/>
<text x="295" y="154" class="bn small" text-anchor="middle">দুই কয়েলের মধ্যে তারের কোনো সংযোগ নেই, আছে শুধু চৌম্বক ক্ষেত্র</text>
</g>
</svg>
:::

### গঠন

::: fig চিত্র: ট্রান্সফর্মারের গঠন (পাঠ্যবইয়ের চিত্র ১২.১৩ অবলম্বনে)। বলরেখার দিক একটি মুহূর্তের জন্য দেখানো হয়েছে
<svg viewBox="0 0 616 344" width="540" class="anim">
<g class="s2">
<path d="M100 151 V130 H196" style="stroke:#e07b2c;stroke-width:2.4;fill:none"/>
<path d="M100 199 V215 H246" style="stroke:#e07b2c;stroke-width:2.4;fill:none"/>
</g>
<g class="s5">
<path d="M500 149 V122 H404" style="stroke:#2f9e44;stroke-width:2.4;fill:none"/>
<path d="M500 201 V236.067 H354" style="stroke:#2f9e44;stroke-width:2.4;fill:none"/>
</g>
<g class="s1">
<path d="M200 80 h200 v190 h-200 z M246 126 v98 h108 v-98 z" style="fill:#cfc4c0;fill-rule:evenodd;stroke:#6b5d58"/>
</g>
<g class="s4">
<path d="M222.7 94.7 H377.3 Q385.3 94.7 385.3 102.7 V247.3 Q385.3 255.3 377.3 255.3 H222.7 Q214.7 255.3 214.7 247.3 V102.7 Q214.7 94.7 222.7 94.7 z" class="dash sD"><animate attributeName="stroke-dashoffset" values="0;-30;0;30;0" dur="4s" repeatCount="indefinite"/><animate attributeName="stroke-opacity" values="1;.2;1;.2;1" dur="4s" repeatCount="indefinite"/></path>
<path d="M239.3 111.3 H360.7 Q368.7 111.3 368.7 119.3 V230.7 Q368.7 238.7 360.7 238.7 H239.3 Q231.3 238.7 231.3 230.7 V119.3 Q231.3 111.3 239.3 111.3 z" class="dash sD"><animate attributeName="stroke-dashoffset" values="0;-30;0;30;0" dur="4s" repeatCount="indefinite"/><animate attributeName="stroke-opacity" values="1;.2;1;.2;1" dur="4s" repeatCount="indefinite"/></path>
<g opacity="1"><line x1="292" y1="94.72" x2="308" y2="94.72" class="arrow sD"/><line x1="308" y1="255.28" x2="292" y2="255.28" class="arrow sD"/><line x1="292" y1="111.28" x2="308" y2="111.28" class="arrow sD"/><line x1="308" y1="238.72" x2="292" y2="238.72" class="arrow sD"/><animate attributeName="opacity" values="1;0;0;0;1" dur="4s" repeatCount="indefinite"/></g>
<g opacity="0"><line x1="308" y1="94.72" x2="292" y2="94.72" class="arrow sD"/><line x1="292" y1="255.28" x2="308" y2="255.28" class="arrow sD"/><line x1="308" y1="111.28" x2="292" y2="111.28" class="arrow sD"/><line x1="292" y1="238.72" x2="308" y2="238.72" class="arrow sD"/><animate attributeName="opacity" values="0;0;1;0;0" dur="4s" repeatCount="indefinite"/></g>
</g>
<g class="s2">
<line x1="196" y1="130" x2="250" y2="137" style="stroke:#5b3410;stroke-width:7.6"/>
<line x1="196" y1="130" x2="250" y2="137" style="stroke:#e07b2c;stroke-width:6"/>
<line x1="196" y1="154" x2="250" y2="161" style="stroke:#5b3410;stroke-width:7.6"/>
<line x1="196" y1="154" x2="250" y2="161" style="stroke:#e07b2c;stroke-width:6"/>
<line x1="196" y1="178" x2="250" y2="185" style="stroke:#5b3410;stroke-width:7.6"/>
<line x1="196" y1="178" x2="250" y2="185" style="stroke:#e07b2c;stroke-width:6"/>
<line x1="196" y1="202" x2="250" y2="209" style="stroke:#5b3410;stroke-width:7.6"/>
<line x1="196" y1="202" x2="250" y2="209" style="stroke:#e07b2c;stroke-width:6"/>
</g>
<g class="s5">
<line x1="404" y1="122" x2="350" y2="127.8" style="stroke:#17512a;stroke-width:7.6"/>
<line x1="404" y1="122" x2="350" y2="127.8" style="stroke:#2f9e44;stroke-width:6"/>
<line x1="404" y1="134.889" x2="350" y2="140.689" style="stroke:#17512a;stroke-width:7.6"/>
<line x1="404" y1="134.889" x2="350" y2="140.689" style="stroke:#2f9e44;stroke-width:6"/>
<line x1="404" y1="147.778" x2="350" y2="153.578" style="stroke:#17512a;stroke-width:7.6"/>
<line x1="404" y1="147.778" x2="350" y2="153.578" style="stroke:#2f9e44;stroke-width:6"/>
<line x1="404" y1="160.667" x2="350" y2="166.467" style="stroke:#17512a;stroke-width:7.6"/>
<line x1="404" y1="160.667" x2="350" y2="166.467" style="stroke:#2f9e44;stroke-width:6"/>
<line x1="404" y1="173.556" x2="350" y2="179.356" style="stroke:#17512a;stroke-width:7.6"/>
<line x1="404" y1="173.556" x2="350" y2="179.356" style="stroke:#2f9e44;stroke-width:6"/>
<line x1="404" y1="186.444" x2="350" y2="192.244" style="stroke:#17512a;stroke-width:7.6"/>
<line x1="404" y1="186.444" x2="350" y2="192.244" style="stroke:#2f9e44;stroke-width:6"/>
<line x1="404" y1="199.333" x2="350" y2="205.133" style="stroke:#17512a;stroke-width:7.6"/>
<line x1="404" y1="199.333" x2="350" y2="205.133" style="stroke:#2f9e44;stroke-width:6"/>
<line x1="404" y1="212.222" x2="350" y2="218.022" style="stroke:#17512a;stroke-width:7.6"/>
<line x1="404" y1="212.222" x2="350" y2="218.022" style="stroke:#2f9e44;stroke-width:6"/>
<line x1="404" y1="225.111" x2="350" y2="230.911" style="stroke:#17512a;stroke-width:7.6"/>
<line x1="404" y1="225.111" x2="350" y2="230.911" style="stroke:#2f9e44;stroke-width:6"/>
</g>
<g class="s3">
<circle cx="100" cy="175" r="24" class="fillY sB"/>
<path d="M86.8 175 q6.6 -16.8 13.2 0 t13.2 0" class="thick sB"/>
</g>
<g class="s6">
<circle cx="500" cy="175" r="26" class="fillA sA"/>
<g><line x1="500" y1="174" x2="509.645" y2="158.566" class="sR thick"/><animateTransform attributeName="transform" type="rotate" values="-32 500 174;-64 500 174;-32 500 174;0 500 174;-32 500 174" dur="4s" repeatCount="indefinite"/></g>
<circle cx="500" cy="174" r="2" class="dot"/>
<text x="500" y="191.7" class="num b tA" text-anchor="middle" style="font-size:14px">V</text>
</g>
<g class="s1">
<line x1="300" y1="40" x2="300" y2="83" class="lead"/>
<text x="300" y="32" class="bn b" text-anchor="middle">লোহার কোর (মজ্জা)</text>
</g>
<g class="s2">
<line x1="140" y1="298" x2="203" y2="205" class="lead"/>
<text x="110" y="314" class="bn b tB" text-anchor="middle">প্রাইমারি কয়েল</text>
<text x="110" y="333" class="bn small" text-anchor="middle">(মুখ্য কুণ্ডলী)</text>
</g>
<g class="s5">
<line x1="470" y1="298" x2="401" y2="227" class="lead"/>
<text x="492" y="314" class="bn b tC" text-anchor="middle">সেকেন্ডারি কয়েল</text>
<text x="492" y="333" class="bn small" text-anchor="middle">(গৌণ কুণ্ডলী)</text>
</g>
<g class="s3">
<text x="66" y="170" class="bn b" text-anchor="end">এসি</text>
<text x="66" y="188" class="bn b" text-anchor="end">উৎস</text>
</g>
<g class="s6">
<text x="536" y="180" class="bn b tA" text-anchor="start">ভোল্টমিটার</text>
</g>
<g class="s4">
<line x1="300" y1="298" x2="300" y2="257" class="lead"/>
<text x="300" y="314" class="bn b tD" text-anchor="middle">চৌম্বক বলরেখা</text>
<text x="300" y="333" class="bn small" text-anchor="middle">(দিক বারবার বদলায়)</text>
</g>
</svg>
:::

::: cards কোন অংশের কী কাজ
- **মজ্জা বা কোর (core)**
  আয়তাকার লোহার কাঠামো। প্রথম কয়েলের তৈরি চৌম্বক বলরেখা এর ভেতর দিয়ে গিয়ে দ্বিতীয় কয়েলে পৌঁছায়।
- **প্রাইমারি কয়েল বা মুখ্য কুণ্ডলী (primary coil)**
  যে কয়েলে বাইরে থেকে এসি ভোল্টেজ প্রয়োগ করা হয়। চিত্রে বাম পাশে।
- **সেকেন্ডারি কয়েল বা গৌণ কুণ্ডলী (secondary coil)**
  যে কয়েলে ভোল্টেজ আবিষ্ট হয়। চিত্রে ডান পাশে।
- **অপরিবাহী আস্তরণ (insulation)**
  তারের ওপরের আবরণ। তার কোনো ধাতুকে ছুঁলেও এর জন্য শর্ট সার্কিট হয় না।
:::

তারটা লোহার গায়ে লেপটে থাকে, আর লোহা নিজেও বিদ্যুৎ পরিবাহী। খোলা তার প্যাঁচালে কী বিপদ হতো, নিচের ছবিতে দেখো।

::: fig চিত্র: তারের ওপর অপরিবাহী আস্তরণ থাকা আর না থাকার পার্থক্য (কোর ও তারের কাটা ছবি)
<svg viewBox="0 0 580 228" width="520" class="anim">
<g class="s1">
<rect x="10" y="30" width="270" height="190" rx="12" class="fillC sC" style="fill-opacity:.45"/>
<text x="145" y="54" class="bn b tC" text-anchor="middle">আস্তরণ আছে</text>
<rect x="40" y="140" width="130" height="42" rx="2" style="fill:#cfc4c0;stroke:#6b5d58"/>
<text x="105" y="166" class="bn small" text-anchor="middle">লোহার কোর</text>
<circle cx="57" cy="124" r="16" class="fillGold" style="stroke:#a87a00"/>
<circle cx="57" cy="124" r="9" style="fill:#d9813a;stroke:#7a3d10"/>
<circle cx="89" cy="124" r="16" class="fillGold" style="stroke:#a87a00"/>
<circle cx="89" cy="124" r="9" style="fill:#d9813a;stroke:#7a3d10"/>
<circle cx="121" cy="124" r="16" class="fillGold" style="stroke:#a87a00"/>
<circle cx="121" cy="124" r="9" style="fill:#d9813a;stroke:#7a3d10"/>
<circle cx="153" cy="124" r="16" class="fillGold" style="stroke:#a87a00"/>
<circle cx="153" cy="124" r="9" style="fill:#d9813a;stroke:#7a3d10"/>
<line x1="200" y1="92" x2="164" y2="113" class="lead"/>
<text x="204" y="84" class="bn small" text-anchor="start">অপরিবাহী</text>
<text x="204" y="99" class="bn small" text-anchor="start">আস্তরণ</text>
<line x1="200" y1="140" x2="156" y2="126" class="lead"/>
<text x="204" y="146" class="bn small" text-anchor="start">পরিবাহী তার</text>
<text x="145" y="206" class="bn small" text-anchor="middle">বিদ্যুৎ তার ধরে প্যাঁচে প্যাঁচে ঘোরে</text>
</g>
<g class="s2">
<rect x="300" y="30" width="270" height="190" rx="12" class="fillR sR" style="fill-opacity:.45"/>
<text x="435" y="54" class="bn b tR" text-anchor="middle">আস্তরণ নেই</text>
<rect x="330" y="140" width="130" height="42" rx="2" style="fill:#cfc4c0;stroke:#6b5d58"/>
<text x="395" y="174" class="bn small" text-anchor="middle">লোহার কোর</text>
<circle cx="347" cy="129" r="11" style="fill:#d9813a;stroke:#7a3d10"/>
<circle cx="379" cy="129" r="11" style="fill:#d9813a;stroke:#7a3d10"/>
<circle cx="411" cy="129" r="11" style="fill:#d9813a;stroke:#7a3d10"/>
<circle cx="443" cy="129" r="11" style="fill:#d9813a;stroke:#7a3d10"/>
<path d="M347 140 V152 H443 V141" class="arrow sR"/>
<line x1="490" y1="112" x2="448" y2="126" class="lead"/>
<text x="494" y="106" class="bn small" text-anchor="start">খোলা তার</text>
<text x="494" y="146" class="bn small tR b" text-anchor="start">শর্ট সার্কিট</text>
<line x1="490" y1="144" x2="446" y2="148" class="lead"/>
<text x="435" y="206" class="bn small" text-anchor="middle">বিদ্যুৎ প্যাঁচ এড়িয়ে সোজা পথে চলে যায়</text>
</g>
</svg>
:::

::: warn
"দুই কয়েলের মধ্যে তারের সংযোগ নেই" মানে এই নয় যে বিদ্যুৎ লোহার ভেতর দিয়ে লাফিয়ে যায়। কোরের ভেতর দিয়ে যায় **চৌম্বক বলরেখা**। সেকেন্ডারির বিদ্যুৎ সেকেন্ডারিতেই নতুন করে আবিষ্ট হয়।
:::

### কীভাবে কাজ করে

::: steps ট্রান্সফর্মারের কার্যপ্রণালি
1. **এসি প্রয়োগ:** প্রাইমারি কয়েলে এসি ভোল্টেজের উৎস লাগানো হয়, তাই কয়েলে এসি বিদ্যুৎ প্রবাহিত হয়।
2. **কোরে চৌম্বকত্ব:** তারটি লোহার কোরকে ঘিরে প্যাঁচানো, তাই কোরে চৌম্বকত্ব তৈরি হয়। বলরেখাগুলো আয়তাকার লোহার ভেতর দিয়ে যায়।
3. **ক্ষেত্রের পরিবর্তন:** এসি প্রবাহ বাড়ে-কমে ও দিক বদলায়, তাই কোরের চৌম্বকত্বও ক্রমাগত বাড়ে-কমে ও দিক বদলায়।
4. **অন্য কয়েলে পরিবর্তন:** একই কোর সেকেন্ডারি কয়েলের ভেতর দিয়েও গেছে। তাই সেখানেও চৌম্বক ক্ষেত্র ক্রমাগত বদলায়।
5. **EMF আবিষ্ট:** এই পরিবর্তন সেকেন্ডারি কয়েলে তড়িচ্চালক শক্তি তৈরি করে। ভোল্টমিটার লাগিয়ে সেটা মাপা যায়।
:::

### ডিসি দিলে কাজ করে না কেন

ব্যাটারি লাগালে প্রাইমারিতে একটানা একই মানের প্রবাহ চলে। কোরে চৌম্বক ক্ষেত্র ঠিকই তৈরি হয়, কিন্তু সেটা **স্থির**। আগের অংশে দেখেছ, খুব শক্তিশালী চুম্বকও কয়েলের ভেতর স্থির থাকলে কোনো বিদ্যুৎ পাওয়া যায় না। এখানেও তাই সেকেন্ডারির ভোল্টেজ শূন্য।

::: fig চিত্র: প্রাইমারিতে ডিসি ও এসি দিলে কোরের চৌম্বক ক্ষেত্র এবং সেকেন্ডারির ভোল্টেজ $V_S$
<svg viewBox="0 0 600 398" width="540" class="anim">
<g class="s1">
<rect x="4" y="6" width="592" height="186" rx="12" class="fillR sR" style="fill-opacity:.35"/>
<text x="134" y="34" class="bn b tR" text-anchor="middle">প্রাইমারিতে ডিসি</text>
<path d="M48 98 V86 H84" style="stroke:#e07b2c;stroke-width:2.4;fill:none"/>
<path d="M48 108 V124 H108" style="stroke:#e07b2c;stroke-width:2.4;fill:none"/>
<path d="M222 86 V84 H184" style="stroke:#2f9e44;stroke-width:2.4;fill:none"/>
<path d="M222 122 V126.68 H160" style="stroke:#2f9e44;stroke-width:2.4;fill:none"/>
<path d="M88 58 h92 v92 h-92 z M108 78 v52 h52 v-52 z" style="fill:#cfc4c0;fill-rule:evenodd;stroke:#6b5d58"/>
<line x1="84" y1="86" x2="112" y2="92" style="stroke:#5b3410;stroke-width:5.6"/>
<line x1="84" y1="86" x2="112" y2="92" style="stroke:#e07b2c;stroke-width:4"/>
<line x1="84" y1="99.3333" x2="112" y2="105.333" style="stroke:#5b3410;stroke-width:5.6"/>
<line x1="84" y1="99.3333" x2="112" y2="105.333" style="stroke:#e07b2c;stroke-width:4"/>
<line x1="84" y1="112.667" x2="112" y2="118.667" style="stroke:#5b3410;stroke-width:5.6"/>
<line x1="84" y1="112.667" x2="112" y2="118.667" style="stroke:#e07b2c;stroke-width:4"/>
<line x1="184" y1="84" x2="156" y2="87.96" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="84" x2="156" y2="87.96" style="stroke:#2f9e44;stroke-width:4"/>
<line x1="184" y1="92.8" x2="156" y2="96.76" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="92.8" x2="156" y2="96.76" style="stroke:#2f9e44;stroke-width:4"/>
<line x1="184" y1="101.6" x2="156" y2="105.56" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="101.6" x2="156" y2="105.56" style="stroke:#2f9e44;stroke-width:4"/>
<line x1="184" y1="110.4" x2="156" y2="114.36" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="110.4" x2="156" y2="114.36" style="stroke:#2f9e44;stroke-width:4"/>
<line x1="184" y1="119.2" x2="156" y2="123.16" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="119.2" x2="156" y2="123.16" style="stroke:#2f9e44;stroke-width:4"/>
<rect x="34" y="96" width="28" height="16" rx="0" class="fillW nostroke"/>
<line x1="36" y1="98" x2="60" y2="98" class="thick"/>
<line x1="42" y1="108" x2="54" y2="108" class="thick"/>
<text x="32" y="95" class="num" text-anchor="end">+</text>
<line x1="48" y1="108" x2="48" y2="114" style="stroke:#e07b2c;stroke-width:2.4"/>
</g>
<g class="s2">
<path d="M102.4 64.4 H165.6 Q173.6 64.4 173.6 72.4 V135.6 Q173.6 143.6 165.6 143.6 H102.4 Q94.4 143.6 94.4 135.6 V72.4 Q94.4 64.4 102.4 64.4 z" class="dash sD"></path>
<path d="M109.6 71.6 H158.4 Q166.4 71.6 166.4 79.6 V128.4 Q166.4 136.4 158.4 136.4 H109.6 Q101.6 136.4 101.6 128.4 V79.6 Q101.6 71.6 109.6 71.6 z" class="dash sD"></path>
<g opacity="1"><line x1="126" y1="64.4" x2="142" y2="64.4" class="arrow sD"/><line x1="142" y1="143.6" x2="126" y2="143.6" class="arrow sD"/><line x1="126" y1="71.6" x2="142" y2="71.6" class="arrow sD"/><line x1="142" y1="136.4" x2="126" y2="136.4" class="arrow sD"/></g>
<line x1="278" y1="106" x2="420" y2="106" class="axis arrow"/><line x1="278" y1="136" x2="278" y2="74" class="axis arrow"/><text x="422" y="121" class="bn small" text-anchor="end">সময়</text><text x="284" y="68" class="bn small b" text-anchor="middle">চৌম্বক ক্ষেত্র</text>
<line x1="278" y1="86" x2="408" y2="86" class="thick sD"/>
<text x="345" y="162" class="bn small b tD" text-anchor="middle">বদলায় না</text>
</g>
<g class="s3">
<circle cx="222" cy="104" r="18" class="fillA sA"/>
<g><line x1="222" y1="103" x2="222" y2="90.4" class="sR thick"/></g>
<circle cx="222" cy="103" r="2" class="dot"/>
<text x="222" y="117.1" class="num b tA" text-anchor="middle" style="font-size:11px">V</text>
</g>
<g class="s3">
<line x1="442" y1="106" x2="584" y2="106" class="axis arrow"/><line x1="442" y1="136" x2="442" y2="74" class="axis arrow"/><text x="586" y="121" class="bn small" text-anchor="end">সময়</text><text x="448" y="68" class="bn small b" text-anchor="middle"><tspan class="lbl" font-style="italic">V</tspan><tspan dy="4" font-size="10">S</tspan></text>
<line x1="442" y1="106" x2="574" y2="106" class="thick sR"/>
<text x="512" y="162" class="bn small b tR" text-anchor="middle">ভোল্টেজ শূন্য</text>
</g>
<g class="s5">
<rect x="4" y="206" width="592" height="186" rx="12" class="fillC sC" style="fill-opacity:.35"/>
<text x="134" y="234" class="bn b tC" text-anchor="middle">প্রাইমারিতে এসি</text>
<path d="M48 288 V286 H84" style="stroke:#e07b2c;stroke-width:2.4;fill:none"/>
<path d="M48 320 V324 H108" style="stroke:#e07b2c;stroke-width:2.4;fill:none"/>
<path d="M222 286 V284 H184" style="stroke:#2f9e44;stroke-width:2.4;fill:none"/>
<path d="M222 322 V326.68 H160" style="stroke:#2f9e44;stroke-width:2.4;fill:none"/>
<path d="M88 258 h92 v92 h-92 z M108 278 v52 h52 v-52 z" style="fill:#cfc4c0;fill-rule:evenodd;stroke:#6b5d58"/>
<line x1="84" y1="286" x2="112" y2="292" style="stroke:#5b3410;stroke-width:5.6"/>
<line x1="84" y1="286" x2="112" y2="292" style="stroke:#e07b2c;stroke-width:4"/>
<line x1="84" y1="299.333" x2="112" y2="305.333" style="stroke:#5b3410;stroke-width:5.6"/>
<line x1="84" y1="299.333" x2="112" y2="305.333" style="stroke:#e07b2c;stroke-width:4"/>
<line x1="84" y1="312.667" x2="112" y2="318.667" style="stroke:#5b3410;stroke-width:5.6"/>
<line x1="84" y1="312.667" x2="112" y2="318.667" style="stroke:#e07b2c;stroke-width:4"/>
<line x1="184" y1="284" x2="156" y2="287.96" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="284" x2="156" y2="287.96" style="stroke:#2f9e44;stroke-width:4"/>
<line x1="184" y1="292.8" x2="156" y2="296.76" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="292.8" x2="156" y2="296.76" style="stroke:#2f9e44;stroke-width:4"/>
<line x1="184" y1="301.6" x2="156" y2="305.56" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="301.6" x2="156" y2="305.56" style="stroke:#2f9e44;stroke-width:4"/>
<line x1="184" y1="310.4" x2="156" y2="314.36" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="310.4" x2="156" y2="314.36" style="stroke:#2f9e44;stroke-width:4"/>
<line x1="184" y1="319.2" x2="156" y2="323.16" style="stroke:#17512a;stroke-width:5.6"/>
<line x1="184" y1="319.2" x2="156" y2="323.16" style="stroke:#2f9e44;stroke-width:4"/>
<circle cx="48" cy="304" r="16" class="fillY sB"/>
<path d="M39.2 304 q4.4 -11.2 8.8 0 t8.8 0" class="thick sB"/>
</g>
<g class="s6">
<path d="M102.4 264.4 H165.6 Q173.6 264.4 173.6 272.4 V335.6 Q173.6 343.6 165.6 343.6 H102.4 Q94.4 343.6 94.4 335.6 V272.4 Q94.4 264.4 102.4 264.4 z" class="dash sD"><animate attributeName="stroke-dashoffset" values="0;-30;0;30;0" dur="4s" repeatCount="indefinite"/><animate attributeName="stroke-opacity" values="1;.2;1;.2;1" dur="4s" repeatCount="indefinite"/></path>
<path d="M109.6 271.6 H158.4 Q166.4 271.6 166.4 279.6 V328.4 Q166.4 336.4 158.4 336.4 H109.6 Q101.6 336.4 101.6 328.4 V279.6 Q101.6 271.6 109.6 271.6 z" class="dash sD"><animate attributeName="stroke-dashoffset" values="0;-30;0;30;0" dur="4s" repeatCount="indefinite"/><animate attributeName="stroke-opacity" values="1;.2;1;.2;1" dur="4s" repeatCount="indefinite"/></path>
<g opacity="1"><line x1="126" y1="264.4" x2="142" y2="264.4" class="arrow sD"/><line x1="142" y1="343.6" x2="126" y2="343.6" class="arrow sD"/><line x1="126" y1="271.6" x2="142" y2="271.6" class="arrow sD"/><line x1="142" y1="336.4" x2="126" y2="336.4" class="arrow sD"/><animate attributeName="opacity" values="1;0;0;0;1" dur="4s" repeatCount="indefinite"/></g>
<g opacity="0"><line x1="142" y1="264.4" x2="126" y2="264.4" class="arrow sD"/><line x1="126" y1="343.6" x2="142" y2="343.6" class="arrow sD"/><line x1="142" y1="271.6" x2="126" y2="271.6" class="arrow sD"/><line x1="126" y1="336.4" x2="142" y2="336.4" class="arrow sD"/><animate attributeName="opacity" values="0;0;1;0;0" dur="4s" repeatCount="indefinite"/></g>
<line x1="278" y1="306" x2="420" y2="306" class="axis arrow"/><line x1="278" y1="336" x2="278" y2="274" class="axis arrow"/><text x="422" y="321" class="bn small" text-anchor="end">সময়</text><text x="284" y="268" class="bn small b" text-anchor="middle">চৌম্বক ক্ষেত্র</text>
<polyline points="278,330.0 279.88,329.9 281.76,329.6 283.64,329.0 285.52,328.2 287.4,327.3 289.28,326.1 291.16,324.7 293.04,323.2 294.92,321.5 296.8,319.6 298.68,317.7 300.56,315.6 302.44,313.4 304.32,311.2 306.2,308.9 308.08,306.6 309.96,304.3 311.84,302.0 313.72,299.7 315.6,297.5 317.48,295.4 319.36,293.3 321.24,291.4 323.12,289.7 325,288.0 326.88,286.6 328.76,285.3 330.64,284.2 332.52,283.4 334.4,282.7 336.28,282.3 338.16,282.0 340.04,282.0 341.92,282.3 343.8,282.7 345.68,283.4 347.56,284.2 349.44,285.3 351.32,286.6 353.2,288.0 355.08,289.7 356.96,291.4 358.84,293.3 360.72,295.4 362.6,297.5 364.48,299.7 366.36,302.0 368.24,304.3 370.12,306.6 372,308.9 373.88,311.2 375.76,313.4 377.64,315.6 379.52,317.7 381.4,319.6 383.28,321.5 385.16,323.2 387.04,324.7 388.92,326.1 390.8,327.3 392.68,328.2 394.56,329.0 396.44,329.6 398.32,329.9 400.2,330.0" class="thick sD"/>
<text x="345" y="362" class="bn small b tD" text-anchor="middle">সারাক্ষণ বদলায়</text>
</g>
<g class="s7">
<circle cx="222" cy="304" r="18" class="fillA sA"/>
<g><line x1="222" y1="303" x2="228.677" y2="292.315" class="sR thick"/><animateTransform attributeName="transform" type="rotate" values="-32 222 303;-64 222 303;-32 222 303;0 222 303;-32 222 303" dur="4s" repeatCount="indefinite"/></g>
<circle cx="222" cy="303" r="2" class="dot"/>
<text x="222" y="317.1" class="num b tA" text-anchor="middle" style="font-size:11px">V</text>
</g>
<g class="s7">
<line x1="442" y1="306" x2="584" y2="306" class="axis arrow"/><line x1="442" y1="336" x2="442" y2="274" class="axis arrow"/><text x="586" y="321" class="bn small" text-anchor="end">সময়</text><text x="448" y="268" class="bn small b" text-anchor="middle"><tspan class="lbl" font-style="italic">V</tspan><tspan dy="4" font-size="10">S</tspan></text>
<polyline points="442,306.0 443.88,303.7 445.76,301.4 447.64,299.1 449.52,296.9 451.4,294.8 453.28,292.8 455.16,291.0 457.04,289.2 458.92,287.7 460.8,286.2 462.68,285.0 464.56,284.0 466.44,283.2 468.32,282.6 470.2,282.2 472.08,282.0 473.96,282.1 475.84,282.3 477.72,282.8 479.6,283.6 481.48,284.5 483.36,285.6 485.24,286.9 487.12,288.4 489,290.1 490.88,291.9 492.76,293.8 494.64,295.9 496.52,298.0 498.4,300.3 500.28,302.5 502.16,304.8 504.04,307.2 505.92,309.5 507.8,311.7 509.68,314.0 511.56,316.1 513.44,318.2 515.32,320.1 517.2,321.9 519.08,323.6 520.96,325.1 522.84,326.4 524.72,327.5 526.6,328.4 528.48,329.2 530.36,329.7 532.24,329.9 534.12,330.0 536,329.8 537.88,329.4 539.76,328.8 541.64,328.0 543.52,327.0 545.4,325.8 547.28,324.3 549.16,322.8 551.04,321.0 552.92,319.2 554.8,317.2 556.68,315.1 558.56,312.9 560.44,310.6 562.32,308.3 564.2,306.0" class="thick sC"/>
<text x="512" y="362" class="bn small b tC" text-anchor="middle">সেকেন্ডারিতে ভোল্টেজ</text>
</g>
</svg>
:::

::: compare প্রাইমারিতে ডিসি বনাম এসি
| বিষয় | ডিসি দিলে | এসি দিলে |
|---|---|---|
| প্রাইমারির প্রবাহ | একই মান, একই দিক | মান ও দিক বারবার বদলায় |
| কোরে চৌম্বক ক্ষেত্র | তৈরি হয়, কিন্তু স্থির | তৈরি হয় এবং ক্রমাগত বদলায় |
| সেকেন্ডারিতে ক্ষেত্রের পরিবর্তন | নেই | আছে |
| সেকেন্ডারির ভোল্টেজ | শূন্য | $V_S=\left(\dfrac{n_S}{n_P}\right)V_P$ |
| ট্রান্সফর্মার | কাজ করে না | কাজ করে |
:::

::: warn
ডিসির সুইচ **অন** বা **অফ** করার মুহূর্তে চৌম্বক ক্ষেত্র একবার বদলায়, তাই সেকেন্ডারিতে ক্ষণিকের জন্য ভোল্টেজ দেখা দিতে পারে। প্রবাহ স্থির হয়ে গেলে সেটা আর থাকে না। পরীক্ষায় "ডিসি দেওয়া হলো" বললে উত্তর হবে **শূন্য**।
:::
