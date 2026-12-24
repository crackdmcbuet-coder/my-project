::: goals
- তড়িৎ বিভব ও বিভব পার্থক্য কী, তা ব্যাখ্যা করতে পারবে।
- তড়িৎ প্রবাহ ও বিভব পার্থক্যের সম্পর্ক লেখচিত্র এঁকে বোঝাতে পারবে।
- এসি ও ডিসি, এই দুই রকম প্রবাহ ব্যাখ্যা করতে পারবে।
- বর্তনীতে রোধ, ফিউজ ও চাবি কেন দরকার, তা বলতে পারবে।
- শ্রেণি ও সমান্তরাল বর্তনীতে প্রবাহ ও বিভব পার্থক্য কীভাবে আলাদা হয়, তা দেখাতে পারবে।
- অ্যামিটার দিয়ে প্রবাহ ও ভোল্টমিটার দিয়ে বিভব পার্থক্য ঠিকভাবে মাপতে পারবে।
- তড়িতের কার্যকর ব্যবহার ও অপচয় রোধে নিজে সচেতন হবে, অন্যদেরও সচেতন করবে।
:::

## ৯.১ তড়িৎ বিভব, তড়িৎ প্রবাহ ও ও'মের সূত্র

**পাঠ্যবইয়ে:** অধ্যায়ের শুরু এবং পাঠ ১–৫ (পৃষ্ঠা ৮৯–৯১)।

সুইচ টিপলেই বাতি জ্বলে, পাখা ঘোরে। তারের ভেতরে তখন কী ঘটে? কে চলে, কেন চলে, আর কে তাকে বাধা দেয়? এই অধ্যায়ে আমরা এক এক করে এসব প্রশ্নের উত্তর খুঁজব। নিচের ছবিটি পুরো অধ্যায়ের মানচিত্র। এই অংশে আমরা প্রথম তিনটি ঘর শিখব।

::: fig এক ছবিতে পুরো অধ্যায়: ১ থেকে ৬ পর্যন্ত তীর ধরে এগোও
<svg viewBox="0 0 520 274" width="520" class="anim">
<rect x="8" y="8" width="156" height="112" rx="8" class="fillY sN s1"/>
<text x="86" y="29" class="bn b tB s1" text-anchor="middle">১. বিভব পার্থক্য</text>
<text x="86" y="110" class="bn small s1" text-anchor="middle">কোষ তৈরি করে</text>
<g class="s1">
<line x1="34" y1="66" x2="77" y2="66"/>
<line x1="77" y1="47" x2="77" y2="85" class="thick"/>
<line x1="91" y1="56" x2="91" y2="76" style="stroke-width:4"/>
<line x1="91" y1="66" x2="138" y2="66"/>
<text x="60" y="57" class="num b" text-anchor="middle">+</text>
<text x="112" y="57" class="num b" text-anchor="middle">−</text>
</g>
<rect x="182" y="8" width="156" height="112" rx="8" class="fillA sA s2"/>
<text x="260" y="29" class="bn b tA s2" text-anchor="middle">২. ইলেকট্রনের প্রবাহ</text>
<text x="260" y="110" class="bn small s2" text-anchor="middle">এটাই তড়িৎ প্রবাহ</text>
<rect x="198" y="53" width="124" height="26" rx="6" class="fillGray s2"/>
<g class="s2"><g><animateTransform attributeName="transform" type="translate" values="0 0;14 0" dur="1s" repeatCount="indefinite"/><circle cx="216" cy="66" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="212.425" y1="66" x2="219.575" y2="66" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s2"><g><animateTransform attributeName="transform" type="translate" values="0 0;14 0" dur="1s" repeatCount="indefinite"/><circle cx="245" cy="66" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="241.425" y1="66" x2="248.575" y2="66" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s2"><g><animateTransform attributeName="transform" type="translate" values="0 0;14 0" dur="1s" repeatCount="indefinite"/><circle cx="274" cy="66" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="270.425" y1="66" x2="277.575" y2="66" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s2"><g><animateTransform attributeName="transform" type="translate" values="0 0;14 0" dur="1s" repeatCount="indefinite"/><circle cx="303" cy="66" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="299.425" y1="66" x2="306.575" y2="66" style="stroke:#fff;stroke-width:1.6"/></g></g>
<rect x="356" y="8" width="156" height="112" rx="8" class="fillB sB s3"/>
<text x="434" y="29" class="bn b tB s3" text-anchor="middle">৩. রোধ</text>
<text x="434" y="110" class="bn small s3" text-anchor="middle">প্রবাহে বাধা দেয়</text>
<polyline points="382,66 404,66 409,55 419,77 429,55 439,77 449,55 459,77 464,66 486,66" class="s3 hl" style="fill:none"/>
<rect x="356" y="154" width="156" height="112" rx="8" class="fillC sC s4"/>
<text x="434" y="175" class="bn b tC s4" text-anchor="middle">৪. বর্তনী</text>
<text x="434" y="256" class="bn small s4" text-anchor="middle">শ্রেণি ও সমান্তরাল</text>
<g class="s4">
<path d="M424.0 192 H388.0 V232 H428.0 M438.0 232 H480.0 V192 H444.0" style="fill:none"/>
<circle cx="434.0" cy="192" r="10" class="fillY"/>
<line x1="427" y1="185" x2="441" y2="199" class="thin"/>
<line x1="427" y1="199" x2="441" y2="185" class="thin"/>
<line x1="428" y1="224" x2="428" y2="240"/>
<line x1="438" y1="227" x2="438" y2="237" style="stroke-width:3.5"/>
</g>
<rect x="182" y="154" width="156" height="112" rx="8" class="fillD sD s5"/>
<text x="260" y="175" class="bn b tD s5" text-anchor="middle">৫. মাপার যন্ত্র</text>
<text x="260" y="256" class="bn small s5" text-anchor="middle">অ্যামিটার, ভোল্টমিটার</text>
<circle cx="232.0" cy="212" r="18" class="fillW sD s5"/>
<text x="232" y="218" class="num b big s5" text-anchor="middle">A</text>
<circle cx="288.0" cy="212" r="18" class="fillW sD s5"/>
<text x="288" y="218" class="num b big s5" text-anchor="middle">V</text>
<rect x="8" y="154" width="156" height="112" rx="8" class="fillR sR s6"/>
<text x="86" y="175" class="bn b tB s6" text-anchor="middle">৬. নিরাপত্তা ও সাশ্রয়</text>
<text x="86" y="256" class="bn small s6" text-anchor="middle">ফিউজ, অপচয় রোধ</text>
<g class="s6">
<line x1="34" y1="212" x2="54" y2="212"/>
<rect x="54" y="200" width="64" height="24" rx="5" class="fillW"/>
<rect x="54" y="200" width="12" height="24" rx="3" class="fillGold"/>
<rect x="106" y="200" width="12" height="24" rx="3" class="fillGold"/>
<path d="M66.0 212 q10 -8 20 0 t20 0" class="hl" style="fill:none"/>
<line x1="118" y1="212" x2="138" y2="212"/>
</g>
<line x1="166" y1="64" x2="178" y2="64" class="arrow s2"/>
<line x1="340" y1="64" x2="352" y2="64" class="arrow s3"/>
<line x1="434" y1="122" x2="434" y2="150" class="arrow s4"/>
<line x1="354" y1="210" x2="342" y2="210" class="arrow s5"/>
<line x1="180" y1="210" x2="168" y2="210" class="arrow s6"/>
</svg>
:::

### শুরুর কথা: পরিবাহী ও বর্তনী

পরমাণুর মাঝখানে থাকে নিউক্লিয়াস। তার বাইরে স্তরে স্তরে সাজানো থাকে ইলেকট্রন। কিছু পদার্থের পরমাণুতে সবচেয়ে বাইরের স্তরের ইলেকট্রনকে নিউক্লিয়াস শক্ত করে ধরে রাখতে পারে না। এসব পদার্থে ইলেকট্রন সহজে এক জায়গা থেকে আরেক জায়গায় চলতে পারে।

::: fig সর্ববহিস্থ স্তরের ইলেকট্রন নিউক্লিয়াসের সাথে দুর্বলভাবে যুক্ত
<svg viewBox="0 0 520 230" width="520" class="anim">
<circle cx="250" cy="122" r="94" style="fill:#f4f8ff;stroke:#8aa6c8;stroke-width:1.2"/>
<circle cx="250" cy="122" r="64" style="fill:none;stroke:#8aa6c8;stroke-width:1.2"/>
<circle cx="250" cy="122" r="36" style="fill:none;stroke:#8aa6c8;stroke-width:1.2"/>
<circle cx="250" cy="122" r="17" style="fill:#8b6fd0;stroke:#5b3fa0"/>
<text x="250" y="128" class="num b" text-anchor="middle" style="fill:#fff">+</text>
<g><circle cx="250" cy="86" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="246.425" y1="86" x2="253.575" y2="86" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="250" cy="158" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="246.425" y1="158" x2="253.575" y2="158" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="309.1" cy="146.5" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="305.525" y1="146.5" x2="312.675" y2="146.5" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="274.5" cy="181.1" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="270.925" y1="181.1" x2="278.075" y2="181.1" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="225.5" cy="181.1" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="221.925" y1="181.1" x2="229.075" y2="181.1" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="190.9" cy="146.5" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="187.325" y1="146.5" x2="194.475" y2="146.5" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="190.9" cy="97.5" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="187.325" y1="97.5" x2="194.475" y2="97.5" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="225.5" cy="62.9" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="221.925" y1="62.9" x2="229.075" y2="62.9" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="274.5" cy="62.9" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="270.925" y1="62.9" x2="278.075" y2="62.9" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="309.1" cy="97.5" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="305.525" y1="97.5" x2="312.675" y2="97.5" style="stroke:#fff;stroke-width:1.6"/></g>
<path d="M336.0 63.099999999999994 Q357.0 48.099999999999994 385.0 50.099999999999994" class="arrow s2" style="fill:none;stroke:#1d6fd1;stroke-width:2;"/>
<g class="s1"><g><circle cx="327" cy="68.1" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="323.425" y1="68.1" x2="330.575" y2="68.1" style="stroke:#fff;stroke-width:1.6"/></g></g>
<text x="393" y="46.1" class="bn small s2" text-anchor="start">সহজে ছুটে গিয়ে</text>
<text x="393" y="63.1" class="bn small s2" text-anchor="start">চলাচল করতে পারে</text>
<line x1="118" y1="122" x2="234" y2="122" class="lead"/>
<text x="114" y="127" class="bn" text-anchor="end">নিউক্লিয়াস</text>
<line x1="118" y1="190" x2="189.578" y2="194.008" class="lead"/>
<text x="114" y="187" class="bn" text-anchor="end">সর্ববহিস্থ</text>
<text x="114" y="205" class="bn" text-anchor="end">স্তর</text>
<line x1="331" y1="74.1" x2="372" y2="128" class="lead s1"/>
<text x="376" y="126" class="bn s1" text-anchor="start">সর্ববহিস্থ স্তরের</text>
<text x="376" y="144" class="bn s1" text-anchor="start">ইলেকট্রন: দুর্বলভাবে</text>
<text x="376" y="162" class="bn s1" text-anchor="start">যুক্ত</text>
</svg>
:::

::: formula পরিবাহী (conductor)
যেসব পদার্থের মধ্য দিয়ে ইলেকট্রন সহজে চলাচল করতে পারে, তাদের **পরিবাহী** বলে। যেমন: তামা, অ্যালুমিনিয়াম ও অন্যান্য ধাতু।
:::

::: formula বৈদ্যুতিক বর্তনী (electric circuit)
পরিবাহী পদার্থের যে **আবদ্ধ পথে** ইলেকট্রন চলাচল করতে পারে, সেটিই **বৈদ্যুতিক বর্তনী**।
:::

আবদ্ধ পথ মানে যে পথের কোথাও ফাঁক নেই। পথ কোথাও কাটা থাকলে ইলেকট্রন চলতে পারে না।

বাল্ব, পাখা বা অন্য উপকরণ বর্তনীতে মূলত দুইভাবে যুক্ত করা যায়: **শ্রেণিসংযোগ** ও **সমান্তরাল সংযোগ**। পাঠ্যবইয়ের শুরুতে (পৃষ্ঠা ৮৯) তিনটি বর্তনীর ছবি আছে: প্রথমটিতে সুইচসহ একটি বাল্ব, দ্বিতীয়টিতে তিনটি বাল্ব একই পথে পরপর (শ্রেণি), তৃতীয়টিতে তিনটি বাল্ব আলাদা আলাদা শাখায় (সমান্তরাল)। এখন শুধু নাম দুটি মনে রাখো; বিস্তারিত আছে ৯.২ অংশে।

তবে শুধু পথ থাকলেই ইলেকট্রন চলে না। বর্তনীর দুই প্রান্তের মধ্যে **বিভব পার্থক্য** তৈরি করতে হয়। সেটি কী, এবার দেখি।

### পাঠ ১: তড়িৎ বিভব ও তড়িৎ প্রবাহ

#### মুক্ত ইলেকট্রন

প্রত্যেক ধাতুতে কিছু ইলেকট্রন কোনো একটি পরমাণুর সাথে বাঁধা থাকে না। এরা ধাতুর ভেতরে মুক্তভাবে ঘুরে বেড়ায়। এদের বলে **মুক্ত ইলেকট্রন** (free electron)। ইলেকট্রনের আধান (charge) ঋণাত্মক।

#### দুটি ধাতব বস্তু তার দিয়ে যুক্ত করলে

দুটি ধাতব বস্তুকে একটি তার দিয়ে জুড়ে দিলে কি এক বস্তুর ইলেকট্রন অন্যটিতে যাবে? যেতেও পারে, না-ও পারে। তা ঠিক হয় বস্তু দুটির একটি বৈদ্যুতিক অবস্থা দিয়ে। এই অবস্থার নাম **বৈদ্যুতিক বিভব**। দুই বস্তুর বিভব আলাদা হলে ইলেকট্রন চলবে; বিভব সমান হলে চলবে না।

::: fig দুই বস্তুর বিভব আলাদা, তাই তার দিয়ে মুক্ত ইলেকট্রন চলছে
<svg viewBox="0 0 520 214" width="520" class="anim">
<rect x="14" y="62" width="112" height="96" rx="10" class="fillA sA"/>
<rect x="394" y="62" width="112" height="96" rx="10" class="fillB sB"/>
<rect x="126" y="98" width="268" height="26" rx="0" class="" style="fill:#e3e7ee;stroke:#7b8697"/>
<text x="70" y="50" class="bn b tA" text-anchor="middle">নিম্ন বিভব</text>
<text x="450" y="50" class="bn b tB" text-anchor="middle">উচ্চ বিভব</text>
<text x="70" y="182" class="bn" text-anchor="middle">ধাতব বস্তু ১</text>
<text x="450" y="182" class="bn" text-anchor="middle">ধাতব বস্তু ২</text>
<text x="260" y="150" class="bn small" text-anchor="middle">সংযোগ তার</text>
<g><circle cx="36" cy="82" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="32.425" y1="82" x2="39.575" y2="82" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="62" cy="96" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="58.425" y1="96" x2="65.575" y2="96" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="96" cy="80" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="92.425" y1="80" x2="99.575" y2="80" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="44" cy="122" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="40.425" y1="122" x2="47.575" y2="122" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="78" cy="138" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="74.425" y1="138" x2="81.575" y2="138" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="106" cy="140" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="102.425" y1="140" x2="109.575" y2="140" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="30" cy="146" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="26.425" y1="146" x2="33.575" y2="146" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="424" cy="86" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="420.425" y1="86" x2="427.575" y2="86" style="stroke:#fff;stroke-width:1.6"/></g>
<g><circle cx="476" cy="134" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="472.425" y1="134" x2="479.575" y2="134" style="stroke:#fff;stroke-width:1.6"/></g>
<g class="s1"><g><animateTransform attributeName="transform" type="translate" values="0 0;44 0" dur="1.6s" repeatCount="indefinite"/><circle cx="146" cy="111" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="142.425" y1="111" x2="149.575" y2="111" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s1"><g><animateTransform attributeName="transform" type="translate" values="0 0;44 0" dur="1.6s" repeatCount="indefinite"/><circle cx="190" cy="111" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="186.425" y1="111" x2="193.575" y2="111" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s1"><g><animateTransform attributeName="transform" type="translate" values="0 0;44 0" dur="1.6s" repeatCount="indefinite"/><circle cx="234" cy="111" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="230.425" y1="111" x2="237.575" y2="111" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s1"><g><animateTransform attributeName="transform" type="translate" values="0 0;44 0" dur="1.6s" repeatCount="indefinite"/><circle cx="278" cy="111" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="274.425" y1="111" x2="281.575" y2="111" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s1"><g><animateTransform attributeName="transform" type="translate" values="0 0;44 0" dur="1.6s" repeatCount="indefinite"/><circle cx="322" cy="111" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="318.425" y1="111" x2="325.575" y2="111" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s1"><g><animateTransform attributeName="transform" type="translate" values="0 0;44 0" dur="1.6s" repeatCount="indefinite"/><circle cx="366" cy="111" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="362.425" y1="111" x2="369.575" y2="111" style="stroke:#fff;stroke-width:1.6"/></g></g>
<line x1="186" y1="82" x2="334" y2="82" class="arrow s2" style="stroke:#1d6fd1;stroke-width:2;"/>
<text x="260" y="72" class="bn s2" text-anchor="middle" style="fill:#1d6fd1">ইলেকট্রনের দিক</text>
<line x1="334" y1="182" x2="186" y2="182" class="arrow s3" style="stroke:#d6336c;stroke-width:2;"/>
<text x="260" y="204" class="bn s3" text-anchor="middle" style="fill:#d6336c">প্রচলিত প্রবাহের দিক</text>
<line x1="146" y1="28" x2="146" y2="104" class="lead s1"/>
<text x="156" y="20" class="bn s1" text-anchor="middle">মুক্ত ইলেকট্রন</text>
</svg>
:::

::: concept পানির সাথে মিলিয়ে ভাবো
দুটি পাত্র একটি নল দিয়ে যুক্ত। একটিতে পানি উঁচু, অন্যটিতে নিচু। নল খুললেই উঁচু পানির পাত্র থেকে নিচু পানির পাত্রে পানি যায়। দুই পাত্রের পানি সমান উঁচু হলে প্রবাহ থেমে যায়। বিভব পার্থক্যও ঠিক এমন: পার্থক্য থাকলে প্রবাহ চলে, পার্থক্য শেষ হলে প্রবাহও শেষ।
:::

::: fig পানির উচ্চতার পার্থক্য যেমন পানি চালায়, বিভব পার্থক্য তেমনি তড়িৎ চালায়
<svg viewBox="0 0 520 302" width="520" class="anim">
<rect x="60" y="62" width="110" height="138" rx="0" class="" style="fill:#9fd0f5;stroke:none"/>
<rect x="350" y="142" width="110" height="58" rx="0" class="" style="fill:#9fd0f5;stroke:none"/>
<rect x="170" y="176" width="180" height="20" rx="0" class="" style="fill:#9fd0f5;stroke:none"/>
<line x1="60" y1="62" x2="170" y2="62" style="stroke:#2b7bbf"/>
<line x1="350" y1="142" x2="460" y2="142" style="stroke:#2b7bbf"/>
<path d="M60 36 V200 H170 V196 H350 V200 H460 V36 M170 36 V176 H350 V36" style="fill:none;stroke:#4a5568;stroke-width:2.4"/>
<text x="115" y="84" class="bn b tA" text-anchor="middle">উঁচু পানি</text>
<text x="405" y="164" class="bn b tA" text-anchor="middle">নিচু পানি</text>
<line x1="176" y1="62" x2="344" y2="62" class="dash thin s1"/>
<line x1="258" y1="140" x2="258" y2="64" class="arrow s1" style="stroke:#c2410c"/>
<line x1="258" y1="64" x2="258" y2="140" class="arrow s1" style="stroke:#c2410c"/>
<line x1="182" y1="142" x2="344" y2="142" class="dash thin s1"/>
<text x="268" y="96" class="bn s1 tB" text-anchor="start">উচ্চতার</text>
<text x="268" y="114" class="bn s1 tB" text-anchor="start">পার্থক্য</text>
<g class="s2"><animateTransform attributeName="transform" type="translate" values="0 0;16 0" dur="1.2s" repeatCount="indefinite"/><line x1="198" y1="186" x2="304" y2="186" class="arrow" style="stroke:#1d6fd1;stroke-width:2;"/></g>
<text x="260" y="218" class="bn s2" text-anchor="middle" style="fill:#1d6fd1">পানির প্রবাহ</text>
<rect x="20" y="236" width="230" height="58" rx="8" class="fillB sB s3"/>
<text x="135" y="260" class="bn s3" text-anchor="middle">উচ্চতার পার্থক্য</text>
<text x="135" y="282" class="bn b tB s3" text-anchor="middle">↔ বিভব পার্থক্য</text>
<rect x="270" y="236" width="230" height="58" rx="8" class="fillA sA s4"/>
<text x="385" y="260" class="bn s4" text-anchor="middle">পানির প্রবাহ</text>
<text x="385" y="282" class="bn b tA s4" text-anchor="middle">↔ তড়িৎ প্রবাহ</text>
</svg>
:::

::: warn উপমার দিকটি খেয়াল করো
পানি উঁচু থেকে নিচুতে যায়। **প্রচলিত তড়িৎ প্রবাহও** উচ্চ বিভব থেকে নিম্ন বিভবের দিকে ধরা হয়। কিন্তু **ইলেকট্রন** যায় উল্টো দিকে: নিম্ন বিভব থেকে উচ্চ বিভবে।
:::

::: steps তড়িৎ প্রবাহ কীভাবে শুরু হয় ও থামে
1. **যুক্ত করা:** দুটি ধাতব বস্তুকে পরিবাহী তার দিয়ে জোড়া হলো।
2. **পার্থক্য থাকা:** বস্তু দুটির বিভব আলাদা, অর্থাৎ বিভব পার্থক্য আছে।
3. **চলা শুরু:** ঋণাত্মক ইলেকট্রন নিম্ন বিভব থেকে উচ্চ বিভবের দিকে চলে। এই আধানের চলাই তড়িৎ প্রবাহ।
4. **চলতে থাকা:** যতক্ষণ বিভব পার্থক্য থাকে, ততক্ষণ প্রবাহ চলে।
5. **থামা:** বিভব পার্থক্য না থাকলে প্রবাহও থাকে না।
:::

::: tip মনে রাখার ছড়া
"পার্থক্য আছে, প্রবাহ আছে; পার্থক্য নেই, প্রবাহও নেই।" ব্যাটারির কাজ হলো বর্তনীতে এই বিভব পার্থক্য বজায় রাখা।
:::

#### তড়িৎ প্রবাহ (electric current)

রাস্তার এক জায়গায় দাঁড়িয়ে তুমি গুনতে পারো, প্রতি মিনিটে কয়টি গাড়ি পার হলো। তারের বেলাতেও তাই। তারটিকে কোনো এক জায়গায় আড়াআড়ি কাটলে যে তল পাওয়া যায়, তার নাম **প্রস্থচ্ছেদ**। সেই তল দিয়ে নির্দিষ্ট সময়ে কতটা আধান পার হলো, সেটাই মাপা হয়।

::: formula তড়িৎ প্রবাহ
পরিবাহীর যেকোনো প্রস্থচ্ছেদ দিয়ে **একক সময়ে** যতটা **আধান** প্রবাহিত হয়, তাকে **তড়িৎ প্রবাহ** বলে।

**একক:** অ্যাম্পিয়ার (ampere), সংক্ষেপে $\mathrm{A}$।
:::

#### প্রবাহের দিক

ধাতুতে তড়িৎ প্রবাহ হয় ইলেকট্রন চলার কারণেই। তবু প্রচলিত নিয়মে তড়িৎ প্রবাহের দিক ধরা হয় ইলেকট্রন চলার **বিপরীত** দিকে। নিচের বর্তনীতে তীরগুলো দেখো।

::: fig চিত্র ৯.১: বিদ্যুৎ বর্তনী। লাল তীর প্রচলিত প্রবাহ, নীল তীর ইলেকট্রনের প্রবাহ
<svg viewBox="0 0 520 276" width="480" class="anim">
<rect x="110" y="66" width="300" height="160" rx="0" class="s2" style="fill:none;stroke:#5b6676;stroke-width:3"/>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L76.6667 0"/><circle cx="298.3" cy="226" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="294.725" y1="226" x2="301.875" y2="226" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L35 0 L35 -41.6667"/><circle cx="375" cy="226" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="371.425" y1="226" x2="378.575" y2="226" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L0 -76.6667"/><circle cx="410" cy="184.3" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="406.425" y1="184.3" x2="413.575" y2="184.3" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L0 -41.6667 L-35 -41.6667"/><circle cx="410" cy="107.7" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="406.425" y1="107.7" x2="413.575" y2="107.7" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L-76.6667 0"/><circle cx="375" cy="66" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="371.425" y1="66" x2="378.575" y2="66" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L-76.6667 0"/><circle cx="298.3" cy="66" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="294.725" y1="66" x2="301.875" y2="66" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L-76.6667 0"/><circle cx="221.7" cy="66" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="218.125" y1="66" x2="225.275" y2="66" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L-35 0 L-35 41.6667"/><circle cx="145" cy="66" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="141.425" y1="66" x2="148.575" y2="66" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L0 76.6667"/><circle cx="110" cy="107.7" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="106.425" y1="107.7" x2="113.575" y2="107.7" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L0 41.6667 L35 41.6667"/><circle cx="110" cy="184.3" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="106.425" y1="184.3" x2="113.575" y2="184.3" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L76.6667 0"/><circle cx="145" cy="226" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="141.425" y1="226" x2="148.575" y2="226" style="stroke:#fff;stroke-width:1.6"/></g></g>
<g class="s3"><g><animateMotion dur="2s" repeatCount="indefinite" path="M0 0 L76.6667 0"/><circle cx="221.7" cy="226" r="6.5" style="fill:#1d6fd1;stroke:#0f3f7d;stroke-width:1"/><line x1="218.125" y1="226" x2="225.275" y2="226" style="stroke:#fff;stroke-width:1.6"/></g></g>
<rect x="240" y="214" width="40" height="24" rx="0" class="nostroke" style="fill:#fff;stroke:none"/>
<g class="s1">
<line x1="242" y1="206" x2="242" y2="246" class="thick"/>
<line x1="251" y1="216" x2="251" y2="236" style="stroke-width:4"/>
<line x1="260" y1="206" x2="260" y2="246" class="thick"/>
<line x1="269" y1="216" x2="269" y2="236" style="stroke-width:4"/>
<line x1="251" y1="226" x2="260" y2="226" class="thin"/>
<line x1="269" y1="226" x2="281" y2="226" style="stroke:#5b6676;stroke-width:3"/>
<line x1="238" y1="226" x2="242" y2="226" style="stroke:#5b6676;stroke-width:3"/>
</g>
<text x="222" y="252" class="num b big s1" text-anchor="middle">+</text>
<text x="292" y="252" class="num b big s1" text-anchor="middle">−</text>
<text x="260" y="268" class="bn b s1" text-anchor="middle">ব্যাটারি</text>
<circle cx="260" cy="66" r="25" class="fillD sD s2"/>
<text x="260" y="73" class="num b big s2" text-anchor="middle">A</text>
<text x="260" y="24" class="bn b s2" text-anchor="middle">অ্যামিটার</text>
<text x="222" y="52" class="num b big s2" text-anchor="middle">+</text>
<text x="298" y="52" class="num b big s2" text-anchor="middle">−</text>
<line x1="206" y1="243" x2="130" y2="243" class="arrow s5" style="stroke:#d6336c;stroke-width:2;"/>
<line x1="92" y1="196" x2="92" y2="100" class="arrow s5" style="stroke:#d6336c;stroke-width:2;"/>
<line x1="126" y1="49" x2="204" y2="49" class="arrow s5" style="stroke:#d6336c;stroke-width:2;"/>
<line x1="316" y1="49" x2="394" y2="49" class="arrow s5" style="stroke:#d6336c;stroke-width:2;"/>
<line x1="428" y1="100" x2="428" y2="196" class="arrow s5" style="stroke:#d6336c;stroke-width:2;"/>
<line x1="390" y1="243" x2="312" y2="243" class="arrow s5" style="stroke:#d6336c;stroke-width:2;"/>
<line x1="306" y1="209" x2="384" y2="209" class="arrow s4" style="stroke:#1d6fd1;stroke-width:2;"/>
<line x1="392" y1="192" x2="392" y2="104" class="arrow s4" style="stroke:#1d6fd1;stroke-width:2;"/>
<line x1="388" y1="85" x2="304" y2="85" class="arrow s4" style="stroke:#1d6fd1;stroke-width:2;"/>
<line x1="216" y1="85" x2="132" y2="85" class="arrow s4" style="stroke:#1d6fd1;stroke-width:2;"/>
<line x1="128" y1="104" x2="128" y2="192" class="arrow s4" style="stroke:#1d6fd1;stroke-width:2;"/>
<line x1="136" y1="209" x2="214" y2="209" class="arrow s4" style="stroke:#1d6fd1;stroke-width:2;"/>
<text x="260" y="142" class="bn b s4" text-anchor="middle" style="fill:#1d6fd1">ইলেকট্রনের প্রবাহ</text>
<text x="260" y="170" class="bn b s5" text-anchor="middle" style="fill:#d6336c">প্রচলিত তড়িৎ প্রবাহ</text>
</svg>
:::

::: cards চিত্রের অংশগুলো
- **ব্যাটারি**
  বর্তনীতে বিভব পার্থক্য বজায় রাখে। লম্বা দাগের প্রান্তটি ধনাত্মক, খাটো দাগেরটি ঋণাত্মক।
- **অ্যামিটার (A)**
  বর্তনীর তড়িৎ প্রবাহ মাপে। এর $+$ প্রান্ত ব্যাটারির $+$ প্রান্তের দিকে থাকে।
- **তার**
  পরিবাহী পথ। এর ভেতর দিয়ে ইলেকট্রন চলে।
- **লাল ও নীল তীর**
  লাল: প্রচলিত প্রবাহ, ব্যাটারির $+$ থেকে ঘুরে $-$ প্রান্তে। নীল: ইলেকট্রন, $-$ থেকে ঘুরে $+$ প্রান্তে।
:::

::: compare ইলেকট্রনের প্রবাহ বনাম প্রচলিত তড়িৎ প্রবাহ
| বিষয় | ইলেকট্রনের প্রবাহ | প্রচলিত তড়িৎ প্রবাহ |
|---|---|---|
| কী বোঝায় | ঋণাত্মক ইলেকট্রনের আসল চলা | প্রবাহ বোঝাতে মেনে নেওয়া দিক |
| ব্যাটারির বাইরে দিক | $-$ প্রান্ত থেকে $+$ প্রান্তে | $+$ প্রান্ত থেকে $-$ প্রান্তে |
| বিভবের হিসাবে | নিম্ন বিভব থেকে উচ্চ বিভবে | উচ্চ বিভব থেকে নিম্ন বিভবে |
| বর্তনীর চিত্রে | সাধারণত আঁকা হয় না | তীর দিয়ে এই দিকটিই দেখানো হয় |
:::

#### তড়িৎ বিভব (electric potential)

::: concept সিঁড়ি বেয়ে বালতি তোলা
পানিভরা বালতি উপরের তলায় তুলতে তোমাকে কাজ করতে হয়। যত উপরে তুলবে, কাজ তত বেশি। এভাবে "কতটা কাজ লাগল" দিয়ে জায়গাটি কত উঁচু, তা বলা যায়। একইভাবে, ধনাত্মক আধানযুক্ত বস্তুর কাছে আরেকটি ধনাত্মক আধান আনতে গেলে বস্তুটি তাকে ঠেলে দেয়। তাই আনতে কাজ করতে হয়। সেই কাজের পরিমাণ দিয়েই বিন্দুটির বিভব মাপা হয়।
:::

::: formula তড়িৎ বিভব
**অসীম দূরত্ব** থেকে **একক ধনাত্মক আধানকে** **সমবেগে** আধানযুক্ত বস্তুর কাছের কোনো বিন্দুতে আনতে যে পরিমাণ **কাজ** করতে হয়, তাকে ওই বিন্দুর **তড়িৎ বিভব** বলে।
:::

::: cards সংজ্ঞার চারটি চাবি-শব্দ
- **অসীম দূরত্ব**
  এত দূর, যেখানে আধানযুক্ত বস্তুটির কোনো প্রভাব টের পাওয়া যায় না।
- **একক ধনাত্মক আধান**
  আধানের পরিমাণ ঠিক এক একক, আর তা ধনাত্মক।
- **সমবেগে**
  আনার সময় বেগ বাড়েও না, কমেও না।
- **কাজ**
  আনতে মোট যে কাজ হলো, সেটিই বিভবের মাপ।
:::

#### তড়িৎ বিভব পার্থক্য (potential difference)

::: formula তড়িৎ বিভব পার্থক্য
তড়িৎ ক্ষেত্রের এক বিন্দু থেকে অন্য বিন্দুতে **প্রতি একক ধনাত্মক আধানকে** সমবেগে সরাতে যে পরিমাণ **কাজ** সম্পন্ন হয়, তাকে ওই দুই বিন্দুর **তড়িৎ বিভব পার্থক্য** বলে।

**একক:** ভোল্ট (volt), সংক্ষেপে $\mathrm{V}$।
:::

*তড়িৎ ক্ষেত্র* হলো আধানযুক্ত বস্তুর চারপাশের সেই এলাকা, যেখানে তার প্রভাব কাজ করে। দুই বিন্দুর বিভব সমান হলে, অর্থাৎ বিভব পার্থক্য না থাকলে, কোনো কাজ সম্পন্ন হয় না। তখন তড়িৎ প্রবাহও হয় না।

::: compare তড়িৎ বিভব বনাম তড়িৎ বিভব পার্থক্য
| বিষয় | তড়িৎ বিভব | তড়িৎ বিভব পার্থক্য |
|---|---|---|
| কয়টি বিন্দুর কথা | একটি বিন্দুর | দুটি বিন্দুর |
| আধান কোথা থেকে আসে | অসীম দূরত্ব থেকে বিন্দুটিতে | এক বিন্দু থেকে অন্য বিন্দুতে |
| কী মাপা হয় | একক ধনাত্মক আধান আনার কাজ | একক ধনাত্মক আধান সরানোর কাজ |
| প্রবাহের সাথে সম্পর্ক | শুধু এক বিন্দুর বিভব জানলে প্রবাহ হবে কি না বলা যায় না | পার্থক্য থাকলেই প্রবাহ হতে পারে |
| পানির উপমায় | এক পাত্রের পানির উচ্চতা | দুই পাত্রের পানির উচ্চতার পার্থক্য |
:::

