### সিন্যাপস

একটি নিউরন একা সব পথ পার করতে পারে না। তাই নিউরনগুলো একটির পর একটি সাজানো থাকে। একটির কাজ শেষ হলে সে পরেরটির হাতে খবর তুলে দেয়।

::: concept রিলে দৌড়ের কাঠি
রিলে দৌড়ে প্রথম দৌড়বিদ একটি নির্দিষ্ট জায়গায় এসে পরের জনের হাতে কাঠি দেয়। এখানে দৌড়বিদ হলো নিউরন, কাঠি হলো স্নায়ুতাড়না, আর কাঠি বদলের জায়গাটি হলো **সিন্যাপস**।
:::

::: formula সিন্যাপস (Synapse)
একটি স্নায়ুকোষের **অ্যাক্সন** যে স্থানে অন্য একটি স্নায়ুকোষের **ডেনড্রাইটের** সাথে মিলিত হয়, সেই স্থানকে **সিন্যাপস** বা স্নায়ুসন্ধি বলে।

**কাজ:** সিন্যাপসের মাধ্যমেই স্নায়ুতাড়না এক নিউরন থেকে পরের নিউরনে যায়।
:::

::: fig চিত্র: সিন্যাপস (অনেক বড় করে দেখানো)
<svg viewBox="0 0 570 222" width="500" class="anim">
<path d="M10 92 L150 92 Q178 92 196 72 Q214 52 244 58 Q268 66 268 110 Q268 154 244 162 Q214 168 196 148 Q178 128 150 128 L10 128 Z" class="s1" style="fill:#cfe3f7;stroke:#2b6f9e"/>
<path d="M560 94 L420 94 Q380 94 356 70 Q330 48 304 62 Q286 76 286 110 Q286 144 304 158 Q330 172 356 150 Q380 126 420 126 L560 126 Z" class="s2" style="fill:#fbdcb8;stroke:#a8602c"/>
<rect x="265" y="48" width="24" height="124" rx="11" class="hl dash s3" style="fill:none"/>
<line x1="96" y1="176" x2="96" y2="116" class="lead s1"/><text x="96" y="192" class="bn b tA s1" text-anchor="middle">অ্যাক্সন</text>
<text x="96" y="212" class="bn small s1" text-anchor="middle">(প্রথম নিউরনের)</text>
<line x1="470" y1="176" x2="470" y2="116" class="lead s2"/><text x="470" y="192" class="bn b tB s2" text-anchor="middle">ডেনড্রাইট</text><text x="470" y="212" class="bn small s2" text-anchor="middle">(পরের নিউরনের)</text>
<line x1="277" y1="176" x2="277" y2="150" class="lead s3"/><text x="277" y="192" class="bn b tR s3" text-anchor="middle">সিন্যাপস</text><text x="277" y="212" class="bn small s3" text-anchor="middle">(স্নায়ুসন্ধি)</text>
<line x1="30" y1="110" x2="170" y2="110" class="arrow hl thick s4"/><line x1="236" y1="110" x2="318" y2="110" class="arrow hl thick s5"/><line x1="400" y1="110" x2="540" y2="110" class="arrow hl thick s6"/>
<text x="277" y="26" class="bn b s6" text-anchor="middle">স্নায়ুতাড়নার দিক: অ্যাক্সন → সিন্যাপস → ডেনড্রাইট</text>
<circle cx="0" cy="0" r="7" style="fill:#e03131;stroke:none" opacity="0"><animate attributeName="opacity" values="1;1" dur="3.5s" repeatCount="indefinite"/><animateMotion dur="3.5s" repeatCount="indefinite" path="M20 110 L550 110"/></circle>
</svg>
:::

ছবিতে দুই নিউরনের মাঝে সামান্য ফাঁক দেখছ। এরা খুব কাছাকাছি থাকে, কিন্তু জোড়া লেগে এক হয়ে যায় না। ফাঁকটি আসলে অতি সূক্ষ্ম, এখানে বোঝার জন্য বড় করে আঁকা হয়েছে।

এবার পুরো পথটি এক নজরে দেখো।

::: fig চিত্র: এক নিউরন থেকে পরের নিউরনে স্নায়ুতাড়নার পথ
<svg viewBox="0 0 640 208" width="550" class="anim">
<path d="M165 95 L400 95 M400 95 Q414 88 424 72 M400 95 L430 95 M400 95 Q414 102 424 118" class="s4" style="fill:none;stroke:#a8602c;stroke-width:9;stroke-linecap:round;stroke-linejoin:round"/>
<path d="M121 145.2 Q121.5 164.4 137.2 186.1 M128.6 167.9 L112.2 177.9 M121 145.2 Q105.3 152.9 80.4 149.4 M98.8 148.7 L99.2 166.2 M95.5 114.8 Q83.6 129.9 81.6 156.6 M86.7 137.1 L67.8 134.2 M95.5 114.8 Q78.5 110.6 61.7 91.9 M76.3 103.2 L65.3 116.9 M95.5 75.2 Q76.7 79 58.1 98.2 M74.5 86.6 L61.8 72.2 M95.5 75.2 Q85.2 61 84.4 35.9 M88.3 53.9 L71.1 57.4 M121 44.8 Q104.1 35.7 77.5 38.4 M97.6 40 L97.1 20.9 M121 44.8 Q122.2 27.3 137.7 7.5 M129.1 23.8 L113.7 15.4" class="s1" style="fill:none;stroke:#a8602c;stroke-width:6.4;stroke-linecap:round;stroke-linejoin:round"/>
<path d="M138 115.8 Q126.5 128.6 121 145.2 M127.4 103.2 Q110.4 105.6 95.5 114.8 M127.4 86.8 Q112.8 77.7 95.5 75.2 M138 74.2 Q132.7 57.8 121 44.8" class="s2" style="fill:none;stroke:#a8602c;stroke-width:10.2;stroke-linecap:round;stroke-linejoin:round"/>
<path d="M118 95 Q120 64 150 63 Q174 65 184 90 L184 100 Q174 125 150 127 Q120 126 118 95 Z" class="s3" style="fill:#a8602c;stroke:#a8602c;stroke-width:3.2"/>
<path d="M121 145.2 Q121.5 164.4 137.2 186.1 M128.6 167.9 L112.2 177.9 M121 145.2 Q105.3 152.9 80.4 149.4 M98.8 148.7 L99.2 166.2 M95.5 114.8 Q83.6 129.9 81.6 156.6 M86.7 137.1 L67.8 134.2 M95.5 114.8 Q78.5 110.6 61.7 91.9 M76.3 103.2 L65.3 116.9 M95.5 75.2 Q76.7 79 58.1 98.2 M74.5 86.6 L61.8 72.2 M95.5 75.2 Q85.2 61 84.4 35.9 M88.3 53.9 L71.1 57.4 M121 44.8 Q104.1 35.7 77.5 38.4 M97.6 40 L97.1 20.9 M121 44.8 Q122.2 27.3 137.7 7.5 M129.1 23.8 L113.7 15.4" class="s1" style="fill:none;stroke:#fbdcb8;stroke-width:3.2;stroke-linecap:round;stroke-linejoin:round"/>
<path d="M138 115.8 Q126.5 128.6 121 145.2 M127.4 103.2 Q110.4 105.6 95.5 114.8 M127.4 86.8 Q112.8 77.7 95.5 75.2 M138 74.2 Q132.7 57.8 121 44.8" class="s2" style="fill:none;stroke:#fbdcb8;stroke-width:7;stroke-linecap:round;stroke-linejoin:round"/>
<path d="M118 95 Q120 64 150 63 Q174 65 184 90 L184 100 Q174 125 150 127 Q120 126 118 95 Z" class="s3" style="fill:#fbdcb8;stroke:none"/>
<path d="M165 95 L400 95 M400 95 Q414 88 424 72 M400 95 L430 95 M400 95 Q414 102 424 118" class="s4" style="fill:none;stroke:#fbdcb8;stroke-width:5.8;stroke-linecap:round;stroke-linejoin:round"/><circle cx="150" cy="95" r="11" class="fillD sD s3"/><circle cx="150" cy="95" r="3.8" class="s3" style="fill:#7a4fb0;stroke:none"/>
<rect x="200" y="85" width="56" height="20" rx="8" class="s4" style="fill:#8ec5e8;stroke:#2b6f9e"/><rect x="264" y="85" width="56" height="20" rx="8" class="s4" style="fill:#8ec5e8;stroke:#2b6f9e"/><rect x="328" y="85" width="56" height="20" rx="8" class="s4" style="fill:#8ec5e8;stroke:#2b6f9e"/>
<path d="M523 125 Q506.9 142.5 498.7 168.6 M509.4 147.5 L487.5 152.9 M523 125 Q501.8 129.3 477.2 123 M498.7 124.8 L484.8 140 M515 95 Q492.3 102.1 472.1 120.6 M492 107.7 L470.3 101.4 M515 95 Q494.4 88.1 476.3 70.4 M494.1 82.6 L474.4 88.8 M523 65 Q499.8 59.8 473.1 65.8 M496.7 64.5 L481.1 48.2 M523 65 Q508.7 48.7 501.8 24.3 M511.1 43.8 L491 39.4" class="s6" style="fill:none;stroke:#a8602c;stroke-width:6.2;stroke-linecap:round;stroke-linejoin:round"/>
<path d="M559.4 104 Q539.7 111.5 523 125 M557 95 Q536.1 91.6 515 95 M559.4 86 Q543.1 72.6 523 65" class="s6" style="fill:none;stroke:#a8602c;stroke-width:9.2;stroke-linecap:round;stroke-linejoin:round"/>
<circle cx="575" cy="95" r="25" class="s6" style="fill:#a8602c;stroke:#a8602c;stroke-width:3.2"/>
<path d="M523 125 Q506.9 142.5 498.7 168.6 M509.4 147.5 L487.5 152.9 M523 125 Q501.8 129.3 477.2 123 M498.7 124.8 L484.8 140 M515 95 Q492.3 102.1 472.1 120.6 M492 107.7 L470.3 101.4 M515 95 Q494.4 88.1 476.3 70.4 M494.1 82.6 L474.4 88.8 M523 65 Q499.8 59.8 473.1 65.8 M496.7 64.5 L481.1 48.2 M523 65 Q508.7 48.7 501.8 24.3 M511.1 43.8 L491 39.4" class="s6" style="fill:none;stroke:#fbdcb8;stroke-width:3;stroke-linecap:round;stroke-linejoin:round"/>
<path d="M559.4 104 Q539.7 111.5 523 125 M557 95 Q536.1 91.6 515 95 M559.4 86 Q543.1 72.6 523 65" class="s6" style="fill:none;stroke:#fbdcb8;stroke-width:6;stroke-linecap:round;stroke-linejoin:round"/>
<circle cx="575" cy="95" r="25" class="s6" style="fill:#fbdcb8;stroke:none"/><circle cx="575" cy="95" r="10" class="fillD sD s6"/><circle cx="575" cy="95" r="3.5" class="s6" style="fill:#7a4fb0;stroke:none"/>
<ellipse cx="449" cy="95" rx="15" ry="36" class="hl dash s5" style="fill:none"/>
<line x1="66" y1="118" x2="54" y2="180" class="lead s1"/><text x="52" y="196" class="bn s1" text-anchor="middle">১. ডেনড্রাইট</text>
<line x1="164" y1="32" x2="129" y2="58" class="lead s2"/><text x="168" y="33" class="bn s2" text-anchor="start">২. ডেনড্রন</text>
<line x1="170" y1="116" x2="208" y2="180" class="lead s3"/><text x="208" y="196" class="bn s3" text-anchor="middle">৩. কোষদেহ</text>
<line x1="312" y1="105" x2="312" y2="180" class="lead s4"/><text x="312" y="196" class="bn s4" text-anchor="middle">৪. অ্যাক্সন</text>
<line x1="449" y1="130" x2="449" y2="180" class="lead s5"/><text x="449" y="196" class="bn s5" text-anchor="middle">৫. সিন্যাপস</text>
<line x1="575" y1="120" x2="575" y2="180" class="lead s6"/><text x="575" y="196" class="bn s6" text-anchor="middle">৬. পরের নিউরন</text>
<line x1="262" y1="44" x2="465" y2="44" class="arrow hl thick s7"/><text x="363" y="30" class="bn b tB s7" text-anchor="middle">স্নায়ুতাড়না এই দিকে চলে</text>
<circle cx="0" cy="0" r="5" style="fill:#e03131;stroke:none" opacity="0"><animate attributeName="opacity" values="1;1" dur="4s" repeatCount="indefinite"/><animateMotion dur="4s" repeatCount="indefinite" path="M61.7 91.9 Q78.5 110.6 95.5 114.8 Q110.4 105.6 127.4 103.2 L150 95 L430 95 L470.3 101.4 L492 107.7 L515 95 Q536.1 91.6 557 95 L575 95"/></circle>
</svg>
:::

::: steps স্নায়ুতাড়নার পথ
1. **ডেনড্রাইট:** তাড়না গ্রহণ করে।
2. **ডেনড্রন:** তাড়না কোষদেহের দিকে নিয়ে যায়।
3. **কোষদেহ:** এখান থেকে তাড়না অ্যাক্সনে যায়।
4. **অ্যাক্সন:** লম্বা পথ ধরে তাড়না শেষ প্রান্তের শাখায় পৌঁছায়।
5. **সিন্যাপস:** এর মাধ্যমে তাড়না পরের নিউরনের ডেনড্রাইটে যায়।
6. **পরের নিউরন:** সেখানেও একই পথ আবার শুরু হয়।
:::

### নিউরনের কাজ

::: cards নিউরনের ছয়টি কাজ
- **উদ্দীপনা বহন**
  দেহের এক জায়গার খবর অন্য জায়গায় নেয়।
- **সংযোগ রক্ষা**
  দেহের ভিতরের ও বাইরের পরিবেশের সাথে যোগাযোগ রাখে।
- **সমন্বয় সাধন**
  বিভিন্ন অঙ্গের কাজে মিল আনে।
- **স্মৃতিধারণ**
  মস্তিষ্কে স্মৃতি ধরে রাখে।
- **চিন্তা করা**
  মস্তিষ্কের নিউরনের সাহায্যেই আমরা ভাবি।
- **নির্দেশ ও পরিচালনা**
  বিভিন্ন কাজের নির্দেশ দেয় এবং কাজ পরিচালনা করে।
:::

::: tip ছন্দে ছয়টি কাজ
**"উনি সব সময় স্মৃতির চিন্তায় নিমগ্ন"**

**উ**নি = উদ্দীপনা বহন · **স**ব = সংযোগ রক্ষা · **স**ময় = সমন্বয় সাধন · **স্মৃতি**র = স্মৃতিধারণ · **চিন্তা**য় = চিন্তা করা · **নি**মগ্ন = নির্দেশ দেওয়া ও পরিচালনা
:::

### উদ্দীপনা বহন প্রক্রিয়া

খবর আসা ও নির্দেশ যাওয়ার পথ আলাদা। তাই দুই ধরনের নিউরন কাজ করে।

::: formula সংবেদী ও আজ্ঞাবাহী নিউরন
**সংবেদী নিউরন** (sensory neuron): চোখ, কান, নাক, জিহ্বা ও ত্বক থেকে উদ্দীপনা **কেন্দ্রীয় স্নায়ুতন্ত্রে** নিয়ে যায়।

**আজ্ঞাবাহী নিউরন** (motor neuron): **কেন্দ্রীয় স্নায়ুতন্ত্র** থেকে নির্দেশ দেহের বিভিন্ন অঙ্গে নিয়ে যায়।
:::

পরের অংশে "অনুভূতিবাহী স্নায়ু" কথাটি পাবে। সেটিও সংবেদী নিউরনের মতো অনুভূতির খবর কেন্দ্রীয় স্নায়ুতন্ত্রে বয়ে আনে।

::: fig চিত্র ৫.৩: স্নায়ুতন্ত্রের উদ্দীপনা বহনের প্রবাহ চিত্র
<svg viewBox="0 0 640 296" width="560" class="anim">
<rect x="8" y="50" width="96" height="210" rx="8" class="fillD sD "/><text x="56" y="142" class="bn b" text-anchor="middle">কেন্দ্রীয়</text><text x="56" y="164" class="bn b" text-anchor="middle">স্নায়ুতন্ত্র</text>
<rect x="556" y="50" width="76" height="210" rx="8" class="fillC sC "/><text x="594" y="86" class="bn b" text-anchor="middle">চোখ</text><text x="594" y="122" class="bn b" text-anchor="middle">কান</text><text x="594" y="158" class="bn b" text-anchor="middle">নাক</text><text x="594" y="194" class="bn b" text-anchor="middle">জিহ্বা</text><text x="594" y="230" class="bn b" text-anchor="middle">ত্বক</text>
<path d="M524 90 L524 82 L518.4 75.6 M524 82 L529.6 75.6 M531.1 92.9 L536.7 87.3 L537.2 78.8 M536.7 87.3 L545.2 86.8 M534 100 L542 100 L548.4 94.4 M542 100 L548.4 105.6 M531.1 107.1 L536.7 112.7 L545.2 113.2 M536.7 112.7 L537.2 121.2 M524 110 L524 118 L529.6 124.4 M524 118 L518.4 124.4" class="s2" style="fill:none;stroke:#a8602c;stroke-width:1.6;stroke-linecap:round;stroke-linejoin:round"/><path d="M514 100 L432 100 L419 89 M432 100 L417 100 M432 100 L419 111" class="s2" style="fill:none;stroke:#a8602c;stroke-width:2;stroke-linecap:round;stroke-linejoin:round"/><rect x="486" y="94" width="20" height="12" rx="4" class="s2" style="fill:#9fd0ee;stroke:#4a5563"/><rect x="462" y="94" width="20" height="12" rx="4" class="s2" style="fill:#9fd0ee;stroke:#4a5563"/><rect x="438" y="94" width="20" height="12" rx="4" class="s2" style="fill:#9fd0ee;stroke:#4a5563"/><circle cx="524" cy="100" r="12" class="s2" style="fill:#fbdcb8;stroke:#a8602c"/><circle cx="524" cy="100" r="4" class="fillD sD s2"/>
<path d="M386 90 L386 82 L380.4 75.6 M386 82 L391.6 75.6 M393.1 92.9 L398.7 87.3 L399.2 78.8 M398.7 87.3 L407.2 86.8 M396 100 L404 100 L410.4 94.4 M404 100 L410.4 105.6 M393.1 107.1 L398.7 112.7 L407.2 113.2 M398.7 112.7 L399.2 121.2 M386 110 L386 118 L391.6 124.4 M386 118 L380.4 124.4" class="s3" style="fill:none;stroke:#a8602c;stroke-width:1.6;stroke-linecap:round;stroke-linejoin:round"/><path d="M376 100 L294 100 L281 89 M294 100 L279 100 M294 100 L281 111" class="s3" style="fill:none;stroke:#a8602c;stroke-width:2;stroke-linecap:round;stroke-linejoin:round"/><rect x="348" y="94" width="20" height="12" rx="4" class="s3" style="fill:#9fd0ee;stroke:#4a5563"/><rect x="324" y="94" width="20" height="12" rx="4" class="s3" style="fill:#9fd0ee;stroke:#4a5563"/><rect x="300" y="94" width="20" height="12" rx="4" class="s3" style="fill:#9fd0ee;stroke:#4a5563"/><circle cx="386" cy="100" r="12" class="s3" style="fill:#fbdcb8;stroke:#a8602c"/><circle cx="386" cy="100" r="4" class="fillD sD s3"/>
<path d="M248 90 L248 82 L242.4 75.6 M248 82 L253.6 75.6 M255.1 92.9 L260.7 87.3 L261.2 78.8 M260.7 87.3 L269.2 86.8 M258 100 L266 100 L272.4 94.4 M266 100 L272.4 105.6 M255.1 107.1 L260.7 112.7 L269.2 113.2 M260.7 112.7 L261.2 121.2 M248 110 L248 118 L253.6 124.4 M248 118 L242.4 124.4" class="s4" style="fill:none;stroke:#a8602c;stroke-width:1.6;stroke-linecap:round;stroke-linejoin:round"/><path d="M238 100 L156 100 L143 89 M156 100 L141 100 M156 100 L143 111" class="s4" style="fill:none;stroke:#a8602c;stroke-width:2;stroke-linecap:round;stroke-linejoin:round"/><rect x="210" y="94" width="20" height="12" rx="4" class="s4" style="fill:#9fd0ee;stroke:#4a5563"/><rect x="186" y="94" width="20" height="12" rx="4" class="s4" style="fill:#9fd0ee;stroke:#4a5563"/><rect x="162" y="94" width="20" height="12" rx="4" class="s4" style="fill:#9fd0ee;stroke:#4a5563"/><circle cx="248" cy="100" r="12" class="s4" style="fill:#fbdcb8;stroke:#a8602c"/><circle cx="248" cy="100" r="4" class="fillD sD s4"/>
<path d="M150 226 L150 234 L155.6 240.4 M150 234 L144.4 240.4 M142.9 223.1 L137.3 228.7 L136.8 237.2 M137.3 228.7 L128.8 229.2 M140 216 L132 216 L125.6 221.6 M132 216 L125.6 210.4 M142.9 208.9 L137.3 203.3 L128.8 202.8 M137.3 203.3 L136.8 194.8 M150 206 L150 198 L144.4 191.6 M150 198 L155.6 191.6" class="s6" style="fill:none;stroke:#a8602c;stroke-width:1.6;stroke-linecap:round;stroke-linejoin:round"/><path d="M160 216 L242 216 L255 205 M242 216 L257 216 M242 216 L255 227" class="s6" style="fill:none;stroke:#a8602c;stroke-width:2;stroke-linecap:round;stroke-linejoin:round"/><rect x="168" y="210" width="20" height="12" rx="4" class="s6" style="fill:#f6b7a0;stroke:#4a5563"/><rect x="192" y="210" width="20" height="12" rx="4" class="s6" style="fill:#f6b7a0;stroke:#4a5563"/><rect x="216" y="210" width="20" height="12" rx="4" class="s6" style="fill:#f6b7a0;stroke:#4a5563"/><circle cx="150" cy="216" r="12" class="s6" style="fill:#fbdcb8;stroke:#a8602c"/><circle cx="150" cy="216" r="4" class="fillD sD s6"/>
<path d="M288 226 L288 234 L293.6 240.4 M288 234 L282.4 240.4 M280.9 223.1 L275.3 228.7 L274.8 237.2 M275.3 228.7 L266.8 229.2 M278 216 L270 216 L263.6 221.6 M270 216 L263.6 210.4 M280.9 208.9 L275.3 203.3 L266.8 202.8 M275.3 203.3 L274.8 194.8 M288 206 L288 198 L282.4 191.6 M288 198 L293.6 191.6" class="s7" style="fill:none;stroke:#a8602c;stroke-width:1.6;stroke-linecap:round;stroke-linejoin:round"/><path d="M298 216 L380 216 L393 205 M380 216 L395 216 M380 216 L393 227" class="s7" style="fill:none;stroke:#a8602c;stroke-width:2;stroke-linecap:round;stroke-linejoin:round"/><rect x="306" y="210" width="20" height="12" rx="4" class="s7" style="fill:#f6b7a0;stroke:#4a5563"/><rect x="330" y="210" width="20" height="12" rx="4" class="s7" style="fill:#f6b7a0;stroke:#4a5563"/><rect x="354" y="210" width="20" height="12" rx="4" class="s7" style="fill:#f6b7a0;stroke:#4a5563"/><circle cx="288" cy="216" r="12" class="s7" style="fill:#fbdcb8;stroke:#a8602c"/><circle cx="288" cy="216" r="4" class="fillD sD s7"/>
<path d="M426 226 L426 234 L431.6 240.4 M426 234 L420.4 240.4 M418.9 223.1 L413.3 228.7 L412.8 237.2 M413.3 228.7 L404.8 229.2 M416 216 L408 216 L401.6 221.6 M408 216 L401.6 210.4 M418.9 208.9 L413.3 203.3 L404.8 202.8 M413.3 203.3 L412.8 194.8 M426 206 L426 198 L420.4 191.6 M426 198 L431.6 191.6" class="s8" style="fill:none;stroke:#a8602c;stroke-width:1.6;stroke-linecap:round;stroke-linejoin:round"/><path d="M436 216 L518 216 L531 205 M518 216 L533 216 M518 216 L531 227" class="s8" style="fill:none;stroke:#a8602c;stroke-width:2;stroke-linecap:round;stroke-linejoin:round"/><rect x="444" y="210" width="20" height="12" rx="4" class="s8" style="fill:#f6b7a0;stroke:#4a5563"/><rect x="468" y="210" width="20" height="12" rx="4" class="s8" style="fill:#f6b7a0;stroke:#4a5563"/><rect x="492" y="210" width="20" height="12" rx="4" class="s8" style="fill:#f6b7a0;stroke:#4a5563"/><circle cx="426" cy="216" r="12" class="s8" style="fill:#fbdcb8;stroke:#a8602c"/><circle cx="426" cy="216" r="4" class="fillD sD s8"/>
<line x1="500" y1="52" x2="160" y2="52" class="arrow aux thick s1"/><text x="330" y="38" class="bn b tA s1" text-anchor="middle">সংবেদী নিউরন তন্তুর উদ্দীপনা পরিবহণ</text>
<line x1="160" y1="262" x2="500" y2="262" class="arrow hl thick s5"/><text x="330" y="286" class="bn b tB s5" text-anchor="middle">আজ্ঞাবাহী নিউরন তন্তুর উদ্দীপনা পরিবহণ</text>
<ellipse cx="275" cy="100" rx="9" ry="17" class="dash s9" style="fill:none;stroke:#c92a2a"/><ellipse cx="260" cy="216" rx="9" ry="17" class="dash s9" style="fill:none;stroke:#c92a2a"/><line x1="275" y1="117" x2="268" y2="146" class="lead s9"/><line x1="260" y1="199" x2="262" y2="166" class="lead s9"/><text x="264" y="161" class="bn b tR s9" text-anchor="middle">সিন্যাপস</text>
<circle cx="0" cy="0" r="5" style="fill:#e03131;stroke:none" opacity="0"><animate attributeName="opacity" values="1;1" dur="5s" repeatCount="indefinite"/><animateMotion dur="5s" repeatCount="indefinite" path="M545 100 L112 100"/></circle><circle cx="0" cy="0" r="5" style="fill:#e03131;stroke:none" opacity="0"><animate attributeName="opacity" values="1;1" dur="5s" repeatCount="indefinite"/><animateMotion dur="5s" repeatCount="indefinite" path="M126 216 L548 216"/></circle>
</svg>
:::

উপরের সারিতে তাড়না ডান থেকে বামে যায়, নিচের সারিতে বাম থেকে ডানে। দুই সারিতেই খেয়াল করো, তীরের দিকে মুখ করে আছে **অ্যাক্সন**। কারণ তাড়না কোষদেহ থেকে অ্যাক্সন হয়ে সিন্যাপসে পৌঁছায়।

ছবির ডান দিকের ঘরে শুধু ইন্দ্রিয়গুলোর নাম আছে। তবে আজ্ঞাবাহী নিউরন পেশির মতো অন্য অঙ্গেও নির্দেশ পৌঁছে দেয়। তাই হাত-পা নড়ে।

::: tip পাঠ্যবইয়ের ছবির সাথে মিলিয়ে দেখলে
পাঠ্যবইয়ের চিত্র ৫.৩-এ নিউরনগুলো উল্টো মুখে আঁকা, অর্থাৎ অ্যাক্সন তীরের বিপরীত দিকে। কিন্তু পাঠ্যবইয়ের লেখা অনুযায়ী তাড়না ডেনড্রাইট থেকে কোষদেহের দিকে যায়, তারপর অ্যাক্সন হয়ে পরের নিউরনে যায়। তাই এখানে অ্যাক্সন তীরের দিকে আঁকা হয়েছে। তীরের দিক ও লেবেল দুই ছবিতেই এক।
:::

::: steps উদাহরণ: ক্লাসের ঘণ্টা শুনে বই গোছানো
1. **উদ্দীপক:** ঘণ্টার শব্দ হলো।
2. **ইন্দ্রিয়:** কান সেই শব্দ গ্রহণ করল।
3. **সংবেদী নিউরন:** খবরটি কেন্দ্রীয় স্নায়ুতন্ত্রে নিয়ে গেল।
4. **কেন্দ্রীয় স্নায়ুতন্ত্র:** মস্তিষ্ক বুঝল, ক্লাস শেষ। সে নির্দেশ তৈরি করল।
5. **আজ্ঞাবাহী নিউরন:** নির্দেশটি হাতের পেশিতে নিয়ে গেল।
6. **সাড়া:** তুমি বই গোছাতে শুরু করলে।
:::

::: compare সংবেদী নিউরন বনাম আজ্ঞাবাহী নিউরন
| বিষয় | সংবেদী নিউরন | আজ্ঞাবাহী নিউরন |
|:---|:---|:---|
| কোথা থেকে | ইন্দ্রিয় (চোখ, কান, নাক, জিহ্বা, ত্বক) | কেন্দ্রীয় স্নায়ুতন্ত্র |
| কোথায় | কেন্দ্রীয় স্নায়ুতন্ত্রে | দেহের বিভিন্ন অঙ্গে |
| কী বহন করে | অনুভূতির খবর | কাজের নির্দেশ |
| কখন কাজ করে | সাড়া দেওয়ার আগে, প্রথম দিকে | নির্দেশ তৈরি হওয়ার পরে |
| চিত্র ৫.৩-এ দিক | ডান থেকে বামে | বাম থেকে ডানে |
| উদাহরণ | গরমের খবর ত্বক থেকে নেওয়া | হাত সরানোর নির্দেশ পেশিতে নেওয়া |
:::

::: tip
**সংবেদী** আনে **সংবাদ**, **আজ্ঞাবাহী** নেয় **আজ্ঞা** (আদেশ)।
:::

### স্নায়ুতন্ত্রের তিন ভাগ

::: tree স্নায়ুতন্ত্রের শ্রেণিবিভাগ
- **স্নায়ুতন্ত্র**
  - **১. কেন্দ্রীয় স্নায়ুতন্ত্র** — মস্তিষ্ক ও মেরুরজ্জু
  - **২. প্রান্তীয় স্নায়ুতন্ত্র** — কেন্দ্রীয় অংশের সাথে দেহের অন্য অংশের যোগাযোগ রাখে
  - **৩. স্বয়ংক্রিয় স্নায়ুতন্ত্র** — হৃৎপিণ্ড, ফুসফুস, ক্ষরণকারী গ্রন্থি ইত্যাদি চালায়
:::

"স্বয়ংক্রিয়" মানে নিজে নিজে চলে। তুমি ঘুমিয়ে থাকলেও তোমার হৃৎপিণ্ড চলে, শ্বাস-প্রশ্বাসও চলে। এগুলো চালাতে তোমাকে ভাবতে হয় না। এই কাজগুলো পরিচালনা ও নিয়ন্ত্রণ করে **স্বয়ংক্রিয় স্নায়ুতন্ত্র**।

::: fig চিত্র: স্বয়ংক্রিয় স্নায়ুতন্ত্র যাদের নিয়ন্ত্রণ করে
<svg viewBox="0 0 560 216" width="460" class="anim">
<rect x="150" y="8" width="260" height="42" rx="8" class="fillA sA s1"/><text x="280" y="35" class="bn b tA s1" text-anchor="middle">স্বয়ংক্রিয় স্নায়ুতন্ত্র</text>
<line x1="200" y1="50" x2="112" y2="80" class="arrow s2"/><line x1="280" y1="50" x2="280" y2="80" class="arrow s3"/><line x1="360" y1="50" x2="448" y2="80" class="arrow s4"/>
<path d="M96 178 C60 156 52 128 66 114 C78 103 92 108 97 120 C104 104 122 102 131 114 C142 132 128 158 96 178 Z" class="fillRed s2"/><path d="M96 116 q-2 -18 12 -20 q14 0 13 14" class="s2" style="fill:none;stroke:#b02a2a;stroke-width:6"/><path d="M84 112 q-4 -12 -12 -14" class="s2" style="fill:none;stroke:#2b6fb5;stroke-width:6"/>
<path d="M280 92 V120 M280 120 L264 134 M280 120 L296 134" class="s3" style="fill:none;stroke:#7a8794;stroke-width:6;stroke-linecap:round"/><path d="M268 106 C246 104 232 138 232 164 C232 182 248 180 262 172 C271 166 270 150 270 134 Z" class="fillR sR s3"/><path d="M292 106 C314 104 328 138 328 164 C328 182 312 180 298 172 C289 166 290 150 290 134 Z" class="fillR sR s3"/>
<path d="M459 90 L459 122 C480 124 490 142 486 158 C482 176 460 182 446 178 C424 176 412 158 418 142 C422 128 436 122 447 122 L447 90 Z" class="fillY sN s4"/><circle cx="436" cy="144" r="5" class="fillGold s4"/><circle cx="453" cy="138" r="5" class="fillGold s4"/><circle cx="470" cy="146" r="5" class="fillGold s4"/><circle cx="441" cy="162" r="5" class="fillGold s4"/><circle cx="460" cy="162" r="5" class="fillGold s4"/><line x1="453" y1="118" x2="453" y2="93" class="arrow thin s4"/>
<text x="98" y="204" class="bn b s2" text-anchor="middle">হৃৎপিণ্ড</text><text x="280" y="204" class="bn b s3" text-anchor="middle">ফুসফুস</text><text x="453" y="204" class="bn b s4" text-anchor="middle">ক্ষরণকারী গ্রন্থি</text>
</svg>
:::

কেন্দ্রীয় স্নায়ুতন্ত্রের দুই অংশ, মস্তিষ্ক ও মেরুরজ্জু, নিয়ে বিস্তারিত থাকছে পরের অংশে।

### নিজেকে যাচাই করো

::: q ক্যু ১
স্নায়ুতন্ত্রের গাঠনিক ও কার্যকরী একক কী?
:::
::: sol
স্নায়ুতন্ত্রের গাঠনিক ও কার্যকরী একক হলো নিউরন বা স্নায়ুকোষ।
:::

::: q ক্যু ২
নিউরন অন্যান্য কোষের মতো বিভাজিত হয় না কেন?
:::
::: sol
প্রাণিকোষের বিভাজনে সেন্ট্রিওল সাহায্য করে। নিউরনে সেন্ট্রিওল থাকে না। তাই নিউরন অন্যান্য কোষের মতো বিভাজিত হয় না।
:::

::: q ক্যু ৩
সিন্যাপস কাকে বলে? এর কাজ কী?
:::
::: sol
একটি নিউরনের অ্যাক্সন যে স্থানে অন্য নিউরনের ডেনড্রাইটের সাথে মিলিত হয়, তাকে সিন্যাপস বলে। সিন্যাপসের মাধ্যমে স্নায়ুতাড়না এক নিউরন থেকে পরের নিউরনে যায়।
:::

::: q ক্যু ৪
ডেনড্রন ও ডেনড্রাইটের সম্পর্ক কী?
:::
::: sol
কোষদেহের চারদিক থেকে যে ছোট শাখাগুলো বের হয়, সেগুলো ডেনড্রন। ডেনড্রন থেকে আবার যে শাখা বের হয়, সেগুলো ডেনড্রাইট। এদের মাধ্যমে স্নায়ুতাড়না কোষদেহের দিকে আসে।
:::

::: q ক্যু ৫
ফুলের গন্ধ পেয়ে তুমি ফুলটি হাতে নিলে। এখানে কোন নিউরন কখন কাজ করল?
:::
::: sol
প্রথমে সংবেদী নিউরন নাক থেকে গন্ধের উদ্দীপনা কেন্দ্রীয় স্নায়ুতন্ত্রে নিয়ে গেল। মস্তিষ্ক গন্ধটি চিনে নির্দেশ দিল। এরপর আজ্ঞাবাহী নিউরন সেই নির্দেশ হাতে পৌঁছে দিল। তাই হাত ফুলটি তুলে নিল।
:::

::: q ক্যু ৬
ঘুমের মধ্যেও হৃৎপিণ্ড চলে কীভাবে?
:::
::: sol
হৃৎপিণ্ড স্বয়ংক্রিয় স্নায়ুতন্ত্র দ্বারা পরিচালিত ও নিয়ন্ত্রিত হয়। এই তন্ত্রের কাজ আমাদের ইচ্ছা বা চিন্তার উপর নির্ভর করে না। তাই ঘুমের মধ্যেও হৃৎপিণ্ড চলতে থাকে।
:::

::: q MCQ ১
মানবদেহের দীর্ঘতম কোষ কোনটি?

(ক) রক্তকোষ  (খ) পেশিকোষ  (গ) নিউরন  (ঘ) ত্বকের কোষ
:::
::: sol
নিউরনের লম্বা অ্যাক্সন থাকে। তাই এটিই মানবদেহের দীর্ঘতম কোষ।

**উত্তর:** (গ)
:::

::: q MCQ ২
নিউরনের কোষদেহে কোনটি থাকে না?

(ক) নিউক্লিয়াস  (খ) সেন্ট্রিওল  (গ) সাইটোপ্লাজম  (ঘ) কোষ আবরণী
:::
::: sol
কোষদেহ গঠিত হয় কোষ আবরণী, সাইটোপ্লাজম ও নিউক্লিয়াস দিয়ে। সেন্ট্রিওল থাকে না।

**উত্তর:** (খ)
:::

::: q MCQ ৩
স্নায়ুতাড়নার সঠিক পথ কোনটি?

(ক) অ্যাক্সন → কোষদেহ → ডেনড্রাইট

(খ) কোষদেহ → ডেনড্রাইট → অ্যাক্সন

(গ) ডেনড্রাইট → অ্যাক্সন → কোষদেহ

(ঘ) ডেনড্রাইট → কোষদেহ → অ্যাক্সন
:::
::: sol
ডেনড্রাইট তাড়না কোষদেহের দিকে আনে। তারপর অ্যাক্সন তা পরের নিউরনের দিকে নিয়ে যায়।

**উত্তর:** (ঘ)
:::

::: q MCQ ৪
চোখ থেকে উদ্দীপনা কেন্দ্রীয় স্নায়ুতন্ত্রে নিয়ে যায় কোনটি?

(ক) সংবেদী নিউরন  (খ) আজ্ঞাবাহী নিউরন  (গ) মেরুরজ্জু  (ঘ) মায়োলিন সিথ
:::
::: sol
ইন্দ্রিয় থেকে কেন্দ্রীয় স্নায়ুতন্ত্রে উদ্দীপনা বহন করে সংবেদী নিউরন। আজ্ঞাবাহী নিউরন কাজ করে উল্টো দিকে।

**উত্তর:** (ক)
:::

::: q MCQ ৫
অ্যাক্সনের ক্ষেত্রে প্রযোজ্য—

i. লম্বা সুতার মতো

ii. একটি নিউরনে সাধারণত একটি থাকে

iii. এর শাখাকে ডেনড্রাইট বলে

নিচের কোনটি সঠিক?

(ক) i ও ii  (খ) i ও iii  (গ) ii ও iii  (ঘ) i, ii ও iii
:::
::: sol
i ও ii সঠিক। iii ভুল, কারণ ডেনড্রাইট হলো ডেনড্রনের শাখা, অ্যাক্সনের নয়।

**উত্তর:** (ক)
:::
