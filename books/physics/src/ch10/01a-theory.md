::: goals
- পরমাণুর গঠন দিয়ে ব্যাখ্যা করতে পারবে, কোনো বস্তু কেন চার্জ পায়।
- ঘর্ষণ ও আবেশ, এই দুই উপায়ে আধান তৈরি হওয়া বোঝাতে এবং তড়িৎবীক্ষণ যন্ত্র দিয়ে আধান শনাক্ত করতে পারবে।
- কুলম্বের সূত্র দিয়ে দুটি চার্জের মধ্যকার তড়িৎ বল হিসাব করতে পারবে।
- তড়িৎ ক্ষেত্র কেন তৈরি হয় এবং বলরেখা কীভাবে ক্ষেত্রের দিক দেখায়, তা ব্যাখ্যা করতে পারবে।
- তড়িৎ বিভব কী, তা ব্যাখ্যা করতে পারবে।
- ধারক কীভাবে তড়িৎ শক্তি জমা রাখে, তা ব্যাখ্যা করতে পারবে।
- স্থির তড়িতের ব্যবহার এবং এর বিপদ থেকে বাঁচার কৌশল ব্যাখ্যা করতে পারবে।
:::

## ১০.১ আধান বা চার্জ

শীতের দিনে শুকনো চুল আঁচড়ে চিরুনিটা কাগজের কুচির কাছে ধরলে কুচিগুলো লাফিয়ে চিরুনির গায়ে লাগে। ঝড়ের রাতে আকাশ চিরে নামে বজ্রপাত। একটি ছোট, অন্যটি ভয়ংকর, অথচ দুটির পেছনেই আছে **স্থির বিদ্যুৎ** (Static Electricity)। এই অধ্যায়ে প্রথমে জানবে চার্জ কোথা থেকে আসে। তারপর একে একে আসবে চার্জের বল, ক্ষেত্র, বিভব, ধারক ও ব্যবহার।

::: fig চিত্র: এক নজরে পুরো অধ্যায়
<svg viewBox="0 0 570 352" width="520" class="anim">
<rect x="8" y="8" width="170" height="152" rx="10" class="fillR sR s1"/>
<text x="93" y="30" class="bn b tR s1" text-anchor="middle">১. চার্জ</text>
<rect x="20" y="40" width="146" height="70" rx="6" class="fillW nostroke s1"/>
<text x="93" y="130" class="bn small s1" text-anchor="middle">ইলেকট্রন সরলে</text>
<text x="93" y="148" class="bn small s1" text-anchor="middle">বা যোগ হলে তৈরি</text>
<circle cx="65" cy="75" r="15" class="fillRed nostroke s1"/><path d="M56.8 75 H73.2 M65 66.8 V83.2" class="s1" style="stroke:#fff;stroke-width:3.6"/>
<g class="s1"><circle cx="121" cy="75" r="15" class="fillBlue nostroke"/><path d="M112.8 75 H129.2" style="stroke:#fff;stroke-width:3.6"/></g>
<rect x="200" y="8" width="170" height="152" rx="10" class="fillB sB s2"/>
<text x="285" y="30" class="bn b tB s2" text-anchor="middle">২. বল</text>
<rect x="212" y="40" width="146" height="70" rx="6" class="fillW nostroke s2"/>
<text x="285" y="130" class="bn small s2" text-anchor="middle">সমধর্মী বিকর্ষণ,</text>
<text x="285" y="148" class="bn small s2" text-anchor="middle">বিপরীতধর্মী আকর্ষণ</text>
<circle cx="233" cy="61" r="10" class="fillRed nostroke s2"/><path d="M227.5 61 H238.5 M233 55.5 V66.5" class="s2" style="stroke:#fff;stroke-width:2.4"/>
<g class="s2"><circle cx="337" cy="61" r="10" class="fillBlue nostroke"/><path d="M331.5 61 H342.5" style="stroke:#fff;stroke-width:2.4"/></g>
<line x1="245" y1="61" x2="275" y2="61" class="arrow sR s2"/>
<line x1="325" y1="61" x2="295" y2="61" class="arrow sA s2"/>
<text x="285" y="97" class="num s2" text-anchor="middle">F = kq₁q₂ / r²</text>
<rect x="392" y="8" width="170" height="152" rx="10" class="fillA sA s3"/>
<text x="477" y="30" class="bn b tA s3" text-anchor="middle">৩. তড়িৎ ক্ষেত্র</text>
<rect x="404" y="40" width="146" height="70" rx="6" class="fillW nostroke s3"/>
<text x="477" y="130" class="bn small s3" text-anchor="middle">চার্জের চারপাশের</text>
<text x="477" y="148" class="bn small s3" text-anchor="middle">প্রভাবের এলাকা</text>
<line x1="448" y1="75" x2="463" y2="75" class="arrow thin sA s3"/>
<line x1="444.2" y1="65.8" x2="454.8" y2="55.2" class="arrow thin sA s3"/>
<line x1="435" y1="62" x2="435" y2="47" class="arrow thin sA s3"/>
<line x1="425.8" y1="65.8" x2="415.2" y2="55.2" class="arrow thin sA s3"/>
<line x1="422" y1="75" x2="407" y2="75" class="arrow thin sA s3"/>
<line x1="425.8" y1="84.2" x2="415.2" y2="94.8" class="arrow thin sA s3"/>
<line x1="435" y1="88" x2="435" y2="103" class="arrow thin sA s3"/>
<line x1="444.2" y1="84.2" x2="454.8" y2="94.8" class="arrow thin sA s3"/>
<circle cx="435" cy="75" r="10" class="fillRed nostroke s3"/><path d="M429.5 75 H440.5 M435 69.5 V80.5" class="s3" style="stroke:#fff;stroke-width:2.4"/>
<text x="508" y="80" class="num s3" text-anchor="middle">E = kq / r²</text>
<rect x="8" y="192" width="170" height="152" rx="10" class="fillD sD s4"/>
<text x="93" y="214" class="bn b tD s4" text-anchor="middle">৪. বিভব</text>
<rect x="20" y="224" width="146" height="70" rx="6" class="fillW nostroke s4"/>
<text x="93" y="314" class="bn small s4" text-anchor="middle">চার্জ কোন দিকে যাবে,</text>
<text x="93" y="332" class="bn small s4" text-anchor="middle">তা ঠিক করে</text>
<circle cx="39" cy="247" r="12" class="fillR sR s4"/>
<circle cx="147" cy="247" r="12" class="fillA sA s4"/>
<line x1="53" y1="247" x2="133" y2="247" class="arrow s4"/>
<text x="93" y="241" class="lbl s4" text-anchor="middle">q</text>
<text x="93" y="279" class="num s4" text-anchor="middle">V = W / q₀</text>
<text x="39" y="277" class="bn small s4" text-anchor="middle">বেশি</text>
<text x="147" y="277" class="bn small s4" text-anchor="middle">কম</text>
<rect x="200" y="192" width="170" height="152" rx="10" class="fillC sC s5"/>
<text x="285" y="214" class="bn b tC s5" text-anchor="middle">৫. ধারক</text>
<rect x="212" y="224" width="146" height="70" rx="6" class="fillW nostroke s5"/>
<text x="285" y="314" class="bn small s5" text-anchor="middle">চার্জ ও শক্তি</text>
<text x="285" y="332" class="bn small s5" text-anchor="middle">জমা রাখে</text>
<line x1="219" y1="259" x2="241" y2="259" class="s5"/>
<line x1="241" y1="235" x2="241" y2="283" class="thick sR s5"/>
<line x1="259" y1="235" x2="259" y2="283" class="thick sA s5"/>
<line x1="259" y1="259" x2="279" y2="259" class="s5"/>
<text x="231" y="247" class="num s5" text-anchor="middle">+</text>
<text x="269" y="247" class="num s5" text-anchor="middle">−</text>
<text x="321" y="264" class="num s5" text-anchor="middle">C = Q / V</text>
<rect x="392" y="192" width="170" height="152" rx="10" class="fillY  s6" style="stroke:#d18a00"/>
<text x="477" y="214" class="bn b s6" text-anchor="middle">৬. ব্যবহার</text>
<rect x="404" y="224" width="146" height="70" rx="6" class="fillW nostroke s6"/>
<text x="477" y="314" class="bn small s6" text-anchor="middle">ফটোকপি মেশিন,</text>
<text x="477" y="332" class="bn small s6" text-anchor="middle">বজ্রনিরোধক</text>
<path d="M437 252 a11 11 0 0 1 8 -18 a14 14 0 0 1 27 -1 a10 10 0 0 1 6 19 z" class="fillGray sG s6"/>
<path d="M459 251 l-8 13 h8 l-6 13 l18 -18 h-9 l6 -8 z" class="fillGold nostroke s6"/>
<rect x="495" y="255" width="34" height="36" rx="0" class="fillN sN s6"/>
<line x1="512" y1="255" x2="512" y2="233" class="thick s6"/>
<path d="M512 255 H535 V291" class="sB s6"/>
<line x1="417" y1="291" x2="545" y2="291" class="sC s6"/>
<line x1="180" y1="84" x2="197" y2="84" class="arrow s2"/>
<line x1="372" y1="84" x2="389" y2="84" class="arrow s3"/>
<path d="M477 162 V176 H93 V188" class="arrow s4"/>
<line x1="180" y1="268" x2="197" y2="268" class="arrow s5"/>
<line x1="372" y1="268" x2="389" y2="268" class="arrow s6"/>
</svg>
:::

### তিনটি ঘটনা, একটি কারণ

::: fig চিত্র: তিনটি আলাদা ঘটনা, মূলে একই জিনিস
<svg viewBox="0 0 570 212" width="520" class="anim">
<rect x="8" y="8" width="180" height="196" rx="10" class="fillA sA s1"/>
<rect x="18" y="18" width="160" height="126" rx="6" class="s1 nostroke" style="fill:#fff"/>
<text x="98" y="167" class="bn b s1" text-anchor="middle">চিরুনি ও কাগজ</text>
<text x="98" y="189" class="bn small tA s1" text-anchor="middle">আকর্ষণ</text>
<rect x="195" y="8" width="180" height="196" rx="10" class="fillB sB s2"/>
<rect x="205" y="18" width="160" height="126" rx="6" class="s2 nostroke" style="fill:#fff"/>
<text x="285" y="167" class="bn b s2" text-anchor="middle">শিশুর খাড়া চুল</text>
<text x="285" y="189" class="bn small tB s2" text-anchor="middle">বিকর্ষণ</text>
<rect x="382" y="8" width="180" height="196" rx="10" class="fillD sD s3"/>
<rect x="392" y="18" width="160" height="126" rx="6" class="s3 nostroke" style="fill:#39406b"/>
<text x="472" y="167" class="bn b s3" text-anchor="middle">বজ্রপাত</text>
<text x="472" y="189" class="bn small tD s3" text-anchor="middle">বিদ্যুতের ঝলক</text>
<rect x="38" y="40" width="120" height="15" rx="4" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="41" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="48" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="55" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="62" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="69" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="76" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="83" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="90" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="97" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="104" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="111" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="118" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="125" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="132" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="139" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="146" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="153" y="53" width="3.4" height="22" rx="1" class="s1" style="fill:#5b3fa0;stroke:none"/>
<rect x="44" y="82" width="12" height="8" class="fillY s1" style="stroke:#d18a00;stroke-width:1" transform="rotate(20 50 86)"/>
<rect x="68" y="78" width="12" height="8" class="fillY s1" style="stroke:#d18a00;stroke-width:1" transform="rotate(-25 74 82)"/>
<rect x="92" y="84" width="12" height="8" class="fillY s1" style="stroke:#d18a00;stroke-width:1" transform="rotate(10 98 88)"/>
<rect x="116" y="78" width="12" height="8" class="fillY s1" style="stroke:#d18a00;stroke-width:1" transform="rotate(-15 122 82)"/>
<rect x="140" y="83" width="12" height="8" class="fillY s1" style="stroke:#d18a00;stroke-width:1" transform="rotate(30 146 87)"/>
<line x1="62" y1="124" x2="62" y2="102" class="arrow thin sG s1"/>
<line x1="98" y1="124" x2="98" y2="102" class="arrow thin sG s1"/>
<line x1="134" y1="124" x2="134" y2="102" class="arrow thin sG s1"/>
<line x1="30" y1="136" x2="166" y2="136" class="sG s1"/>
<rect x="44" y="130" width="10" height="5" rx="0" class="s1" style="fill:#fff3bf;stroke:#d18a00;stroke-width:1"/>
<rect x="58" y="130" width="10" height="5" rx="0" class="s1" style="fill:#fff3bf;stroke:#d18a00;stroke-width:1"/>
<rect x="80" y="130" width="10" height="5" rx="0" class="s1" style="fill:#fff3bf;stroke:#d18a00;stroke-width:1"/>
<rect x="90" y="130" width="10" height="5" rx="0" class="s1" style="fill:#fff3bf;stroke:#d18a00;stroke-width:1"/>
<rect x="112" y="130" width="10" height="5" rx="0" class="s1" style="fill:#fff3bf;stroke:#d18a00;stroke-width:1"/>
<rect x="120" y="130" width="10" height="5" rx="0" class="s1" style="fill:#fff3bf;stroke:#d18a00;stroke-width:1"/>
<rect x="150" y="130" width="10" height="5" rx="0" class="s1" style="fill:#fff3bf;stroke:#d18a00;stroke-width:1"/>
<line x1="312.3" y1="88.1" x2="341.4" y2="77.5" class="s2 sN"/>
<line x1="309" y1="81.8" x2="334.7" y2="64.4" class="s2 sN"/>
<line x1="304.4" y1="76.4" x2="325.1" y2="53.4" class="s2 sN"/>
<line x1="298.6" y1="72.4" x2="313.2" y2="45" class="s2 sN"/>
<line x1="292" y1="69.9" x2="299.5" y2="39.8" class="s2 sN"/>
<line x1="285" y1="69" x2="285" y2="38" class="s2 sN"/>
<line x1="278" y1="69.9" x2="270.5" y2="39.8" class="s2 sN"/>
<line x1="271.4" y1="72.4" x2="256.8" y2="45" class="s2 sN"/>
<line x1="265.6" y1="76.4" x2="244.9" y2="53.4" class="s2 sN"/>
<line x1="261" y1="81.8" x2="235.3" y2="64.4" class="s2 sN"/>
<line x1="257.7" y1="88.1" x2="228.6" y2="77.5" class="s2 sN"/>
<ellipse cx="285" cy="120" rx="52" ry="14" class="fillA sA s2"/>
<circle cx="239" cy="128" r="6" class="s2" style="fill:#f6d7b8;stroke:#8a5a17"/>
<circle cx="331" cy="128" r="6" class="s2" style="fill:#f6d7b8;stroke:#8a5a17"/>
<circle cx="285" cy="98" r="31" class="s2" style="fill:#f6d7b8;stroke:#8a5a17"/>
<circle cx="274" cy="94" r="2.6" class="dot s2"/>
<circle cx="296" cy="94" r="2.6" class="dot s2"/>
<path d="M275 107 Q285 117 295 107" class="s2"/>
<rect x="217" y="132" width="136" height="9" rx="3" class="fillR sR s2"/>
<path d="M424 71 a17 17 0 0 1 8 -30 a24 24 0 0 1 44 -4 a18 18 0 0 1 32 12 a13 13 0 0 1 0 22 z" class="fillGray sG s3"/>
<path d="M474 71 L456 97 H469 L458 126 L490 90 H476 L487 71 z" class="s3" style="fill:#f5b301;stroke:#fff3bf"/>
<rect x="392" y="128" width="160" height="16" rx="0" class="fillGreen nostroke s3"/>
<path d="M526 128 V116 M526 92 l-13 25 h26 z" class="s3" style="fill:#2f9e44;stroke:#1d6b30"/>
</svg>
:::

::: cards ঘটনা তিনটিতে কী দেখা যায়
- **চিরুনি ও কাগজ**
  শুকনো চুল আঁচড়ানো চিরুনি ছোট কাগজের টুকরাকে কাছে টানে। এটি **আকর্ষণ**।
- **শিশুর খাড়া চুল**
  শীতপ্রধান দেশে শীতের শুকনো বাতাসে শিশু কার্পেটে হামাগুড়ি দিলে তার চুল খাড়া হয়ে যায়, যেন এক চুল আরেক চুলকে ঠেলছে। এটি **বিকর্ষণ**।
- **বজ্রপাত**
  ঝড়ের সময় আকাশ থেকে বিদ্যুতের ঝলক নিচে নেমে আসে।
:::

তিনটি ঘটনার মূলেই আছে **আধান বা চার্জ (charge)**। একই জিনিস কখনো টানে, কখনো ঠেলে, আবার কখনো ঝলক তৈরি করে কেন? উত্তর পেতে হলে আগে দেখতে হবে পরমাণু কী দিয়ে তৈরি। কারণ চার্জ লুকিয়ে আছে পরমাণুর ভেতরেই। (তিনটি ঘটনারই ব্যাখ্যা পাবে ১০.৩ অংশে। বজ্রপাত থেকে বাঁচার উপায় আছে ১০.৮ অংশে।)

### অণু ও পরমাণু

সব বস্তুই অণু-পরমাণু দিয়ে তৈরি। এ পর্যন্ত $118$টি ভিন্ন মৌলের পরমাণু পাওয়া গেছে, তবে এদের সবগুলো স্থায়ী নয়। এই অল্প কয়েক রকম পরমাণু নানাভাবে জোড়া লেগে লক্ষ লক্ষ রকম অণু বানায়।

::: concept বর্ণমালার সাথে মিলিয়ে ভাবো
বাংলায় বর্ণ মাত্র পঞ্চাশটা। অথচ সেগুলো সাজিয়ে হাজার হাজার শব্দ লেখা যায়। এখানে **বর্ণ = পরমাণু** আর **শব্দ = অণু**। বর্ণ অল্প হলেও শব্দ অনেক, তেমনি মৌল অল্প হলেও অণু অসংখ্য।
:::

::: fig চিত্র: কয়েক রকম পরমাণু জুড়ে নানা পদার্থ
<svg viewBox="0 0 570 192" width="520" class="anim">
<rect x="8" y="8" width="180" height="176" rx="10" class="fillW sG s1"/>
<text x="98" y="150" class="bn b s1" text-anchor="middle">পানি</text>
<text x="98" y="171" class="bn small s1" text-anchor="middle" style="font-size:11px">1টি অক্সিজেন + 2টি হাইড্রোজেন</text>
<circle cx="131.1" cy="85.9" r="16" class="fillGray sG s1"/><text x="131.1" y="90.9" class="num b s1" text-anchor="middle">H</text>
<circle cx="64.9" cy="85.9" r="16" class="fillGray sG s1"/><text x="64.9" y="90.9" class="num b s1" text-anchor="middle">H</text>
<circle cx="98" cy="60" r="27" class="fillR sR s1"/><text x="98" y="65" class="num b s1" text-anchor="middle">O</text>
<rect x="195" y="8" width="180" height="176" rx="10" class="fillW sG s2"/>
<text x="285" y="150" class="bn b s2" text-anchor="middle">লবণ</text>
<text x="285" y="171" class="bn small s2" text-anchor="middle" style="font-size:11px">1টি সোডিয়াম + 1টি ক্লোরিন</text>
<circle cx="260" cy="72" r="22" class="fillD sD s2"/><text x="260" y="77" class="num b s2" text-anchor="middle">Na</text>
<circle cx="310" cy="72" r="28" class="fillC sC s2"/><text x="310" y="77" class="num b s2" text-anchor="middle">Cl</text>
<rect x="382" y="8" width="180" height="176" rx="10" class="fillW sG s3"/>
<text x="472" y="150" class="bn b s3" text-anchor="middle">মিথেন গ্যাস</text>
<text x="472" y="171" class="bn small s3" text-anchor="middle" style="font-size:11px">1টি কার্বন + 4টি হাইড্রোজেন</text>
<circle cx="501" cy="45" r="16" class="fillGray sG s3"/><text x="501" y="50" class="num b s3" text-anchor="middle">H</text>
<circle cx="443" cy="45" r="16" class="fillGray sG s3"/><text x="443" y="50" class="num b s3" text-anchor="middle">H</text>
<circle cx="443" cy="103" r="16" class="fillGray sG s3"/><text x="443" y="108" class="num b s3" text-anchor="middle">H</text>
<circle cx="501" cy="103" r="16" class="fillGray sG s3"/><text x="501" y="108" class="num b s3" text-anchor="middle">H</text>
<circle cx="472" cy="74" r="26" class=" s3" style="fill:#4b5563;stroke:#17202e"/><text x="472" y="79" class="num b tW s3" text-anchor="middle">C</text>
</svg>
:::

| পদার্থ | কী কী পরমাণু জোড়া লাগে | সংকেত |
|---|---|---|
| পানি | $1$টি অক্সিজেন ও $2$টি হাইড্রোজেন | $\mathrm{H_2O}$ |
| লবণ | $1$টি সোডিয়াম ও $1$টি ক্লোরিন | $\mathrm{NaCl}$ |
| মিথেন গ্যাস | $1$টি কার্বন ও $4$টি হাইড্রোজেন | $\mathrm{CH_4}$ |

### পরমাণুর গঠন

পরমাণু হলো সবকিছুর গাঠনিক একক বা **বিল্ডিং ব্লক (Building Block)**। ইট গেঁথে যেমন দালান হয়, পরমাণু জুড়ে তেমনি সব বস্তু হয়। পরমাণুর কেন্দ্রে থাকে ছোট একটি **নিউক্লিয়াস**, আর তাকে ঘিরে বিচরণ করে **ইলেকট্রন**।

::: fig চিত্র: পরমাণুর গঠন (উদাহরণ হিসেবে লিথিয়াম: $3$টি প্রোটন, $4$টি নিউট্রন, $3$টি ইলেকট্রন; মাপ অনুযায়ী আঁকা নয়)
<svg viewBox="0 0 560 290" width="500" class="anim">
<circle cx="285" cy="150" r="128" class="s2 dash sG"/>
<circle cx="285" cy="150" r="82" class="s2 dash sG"/>
<circle cx="285" cy="150" r="42" class="fillY s1" style="stroke:#d18a00"/>
<circle cx="285" cy="150" r="12.5" class="nostroke s1" style="fill:#8a94a3"/>
<circle cx="308.8" cy="150" r="12.5" class="nostroke s1" style="fill:#8a94a3"/>
<circle cx="296.9" cy="129.4" r="12.5" class="fillRed nostroke s1"/><path d="M290 129.4 H303.8 M296.9 122.6 V136.3" class="s1" style="stroke:#fff;stroke-width:3"/>
<circle cx="273.1" cy="129.4" r="12.5" class="nostroke s1" style="fill:#8a94a3"/>
<circle cx="261.2" cy="150" r="12.5" class="fillRed nostroke s1"/><path d="M254.4 150 H268.1 M261.2 143.1 V156.9" class="s1" style="stroke:#fff;stroke-width:3"/>
<circle cx="273.1" cy="170.6" r="12.5" class="nostroke s1" style="fill:#8a94a3"/>
<circle cx="296.9" cy="170.6" r="12.5" class="fillRed nostroke s1"/><path d="M290 170.6 H303.8 M296.9 163.7 V177.4" class="s1" style="stroke:#fff;stroke-width:3"/>
<g class="s3"><circle cx="232.3" cy="87.2" r="10" class="fillBlue nostroke"/><path d="M226.8 87.2 H237.8" style="stroke:#fff;stroke-width:2.4"/></g>
<g class="s3"><circle cx="337.7" cy="212.8" r="10" class="fillBlue nostroke"/><path d="M332.2 212.8 H343.2" style="stroke:#fff;stroke-width:2.4"/></g>
<g class="s3"><circle cx="169" cy="204.1" r="10" class="fillBlue nostroke"/><path d="M163.5 204.1 H174.5" style="stroke:#fff;stroke-width:2.4"/></g>
<line x1="150" y1="58" x2="224.3" y2="82.2" class="lead s3"/>
<text x="145" y="54" class="bn b tA s3" text-anchor="end">ইলেকট্রন</text>
<text x="145" y="72" class="bn small s3" text-anchor="end">চার্জ নেগেটিভ (−)</text>
<line x1="150" y1="258" x2="211.6" y2="254.9" class="lead s2"/>
<text x="145" y="256" class="bn b s2" text-anchor="end">কক্ষপথ</text>
<text x="145" y="274" class="bn small s2" text-anchor="end">ইলেকট্রনের পথ</text>
<line x1="425" y1="58" x2="299.9" y2="126.4" class="lead s1"/>
<text x="430" y="54" class="bn b tR s1" text-anchor="start">প্রোটন</text>
<text x="430" y="72" class="bn small s1" text-anchor="start">চার্জ পজিটিভ (+)</text>
<line x1="425" y1="146" x2="311.8" y2="150" class="lead s1"/>
<text x="430" y="144" class="bn b s1" text-anchor="start">নিউট্রন</text>
<text x="430" y="162" class="bn small s1" text-anchor="start">চার্জ নেই</text>
<line x1="425" y1="246" x2="312" y2="182.2" class="lead s1"/>
<text x="430" y="244" class="bn b s1" text-anchor="start">নিউক্লিয়াস</text>
<text x="430" y="262" class="bn small s1" text-anchor="start">প্রোটন + নিউট্রন</text>
</svg>
:::

| কণা | কোথায় থাকে | চার্জের ধরন | চার্জ |
|---|---|---|---|
| প্রোটন | নিউক্লিয়াসে | ধনাত্মক বা পজিটিভ | $+1.6\times10^{-19}\,\mathrm{C}$ |
| নিউট্রন | নিউক্লিয়াসে | চার্জ নেই | $0$ |
| ইলেকট্রন | নিউক্লিয়াসের বাইরে, কক্ষপথে | ঋণাত্মক বা নেগেটিভ | $-1.6\times10^{-19}\,\mathrm{C}$ |

::: formula আধান বা চার্জ (Charge)
পদার্থ যেসব কণা দিয়ে তৈরি, সেই ইলেকট্রন ও প্রোটনের যে মৌলিক বৈশিষ্ট্যের জন্য তারা একে অন্যকে আকর্ষণ বা বিকর্ষণ করে, তাকে **আধান বা চার্জ** বলে।

- চার্জ দুই রকম: ধনাত্মক (পজিটিভ) ও ঋণাত্মক (নেগেটিভ)।
- চার্জের একক কুলম্ব (Coulomb), সংকেত $\mathrm{C}$।
- প্রোটন ও ইলেকট্রনের চার্জের মান সমান, চিহ্ন বিপরীত। মান $1.6\times10^{-19}\,\mathrm{C}$।
:::

::: tip কার চার্জ কী, মনে রাখার উপায়
**প্রোটন = পজিটিভ**, দুটিই "প" দিয়ে শুরু। **নিউট্রন = নিউট্রাল**, মানে চার্জ নেই। বাকি থাকল ইলেকট্রন, সে নেগেটিভ।
:::

### পরমাণু বিদ্যুৎ নিরপেক্ষ কেন

::: concept সমান সমান জমা ও দেনা
তোমার কাছে $5$ টাকা আছে, আবার $5$ টাকা ধারও আছে। হিসাব মেলালে হাতে থাকে শূন্য। পরমাণুর ভেতরেও ঠিক তাই। যতগুলো পজিটিভ চার্জ, ততগুলো নেগেটিভ চার্জ, তাই মোট শূন্য।
:::

::: formula বিদ্যুৎ নিরপেক্ষ বা নিস্তড়িৎ বা নিউট্রাল (Neutral)
একটি পরমাণুর নিউক্লিয়াসে যতটি প্রোটন থাকে, বাইরে ঠিক ততটিই ইলেকট্রন থাকে। প্রোটন ও ইলেকট্রনের চার্জ সমান ও বিপরীত। তাই পরমাণুর সম্মিলিত চার্জ শূন্য, অর্থাৎ পরমাণু **বিদ্যুৎ নিরপেক্ষ**।

$$\text{প্রোটনের সংখ্যা} = \text{ইলেকট্রনের সংখ্যা} \;\Rightarrow\; \text{মোট চার্জ} = 0$$
:::

::: fig চিত্র: সবচেয়ে সহজ দুটি পরমাণু, দুটিরই মোট চার্জ শূন্য
<svg viewBox="0 0 570 308" width="500" class="anim">
<rect x="8" y="8" width="273" height="262" rx="10" class="fillA sA s1"/>
<rect x="18" y="40" width="253" height="158" rx="6" class="fillW nostroke s1"/>
<text x="144" y="30" class="bn b s1" text-anchor="middle">হাইড্রোজেন</text>
<circle cx="144" cy="119" r="66" class="dash sG s2"/>
<circle cx="144" cy="119" r="12" class="fillRed nostroke s1"/><path d="M137.4 119 H150.6 M144 112.4 V125.6" class="s1" style="stroke:#fff;stroke-width:2.9"/>
<g class="s2"><circle cx="198.1" cy="81.1" r="10" class="fillBlue nostroke"/><path d="M192.6 81.1 H203.6" style="stroke:#fff;stroke-width:2.4"/></g>
<text x="144" y="220" class="bn small s2" text-anchor="middle">1টি প্রোটন, 1টি ইলেকট্রন</text>
<text x="144" y="248" class="num b s3" text-anchor="middle" style="font-size:16px">(+1) + (−1) = 0</text>
<rect x="289" y="8" width="273" height="262" rx="10" class="fillB sB s4"/>
<rect x="299" y="40" width="253" height="158" rx="6" class="fillW nostroke s4"/>
<text x="425" y="30" class="bn b s4" text-anchor="middle">হিলিয়াম</text>
<circle cx="425" cy="119" r="66" class="dash sG s5"/>
<circle cx="413.6" cy="107.6" r="12" class="fillRed nostroke s4"/><path d="M407 107.6 H420.2 M413.6 101 V114.2" class="s4" style="stroke:#fff;stroke-width:2.9"/>
<circle cx="436.4" cy="107.6" r="12" class="nostroke s4" style="fill:#8a94a3"/>
<circle cx="413.6" cy="130.4" r="12" class="nostroke s4" style="fill:#8a94a3"/>
<circle cx="436.4" cy="130.4" r="12" class="fillRed nostroke s4"/><path d="M429.8 130.4 H443 M436.4 123.8 V137" class="s4" style="stroke:#fff;stroke-width:2.9"/>
<g class="s5"><circle cx="479.1" cy="81.1" r="10" class="fillBlue nostroke"/><path d="M473.6 81.1 H484.6" style="stroke:#fff;stroke-width:2.4"/></g>
<g class="s5"><circle cx="370.9" cy="156.9" r="10" class="fillBlue nostroke"/><path d="M365.4 156.9 H376.4" style="stroke:#fff;stroke-width:2.4"/></g>
<text x="425" y="220" class="bn small s5" text-anchor="middle">2টি প্রোটন, 2টি নিউট্রন, 2টি ইলেকট্রন</text>
<text x="425" y="248" class="num b s6" text-anchor="middle" style="font-size:16px">(+2) + (−2) = 0</text>
<circle cx="30" cy="292" r="8" class="fillRed nostroke"/><path d="M25.6 292 H34.4 M30 287.6 V296.4" class="" style="stroke:#fff;stroke-width:1.9"/>
<text x="43" y="297" class="bn small" text-anchor="start">প্রোটন</text>
<circle cx="120" cy="292" r="8" class="nostroke" style="fill:#8a94a3"/>
<text x="133" y="297" class="bn small" text-anchor="start">নিউট্রন (চার্জ নেই)</text>
<g class="k"><circle cx="270" cy="292" r="8" class="fillBlue nostroke"/><path d="M265.6 292 H274.4" style="stroke:#fff;stroke-width:1.9"/></g>
<text x="283" y="297" class="bn small" text-anchor="start">ইলেকট্রন</text>
</svg>
:::

- **হাইড্রোজেন** সবচেয়ে সহজ পরমাণু। এর নিউক্লিয়াস শুধু একটি প্রোটন, বাইরে একটি ইলেকট্রন।
- **হিলিয়াম** এর পরের মৌল। নিউক্লিয়াসে দুটি প্রোটন ও দুটি নিউট্রন, বাইরে দুটি ইলেকট্রন।
- এভাবে প্রোটন ও ইলেকট্রন বাড়তে বাড়তে বড় বড় পরমাণু হয়েছে।

::: warn নিরপেক্ষ মানে "ভেতরে চার্জ নেই" নয়
নিরপেক্ষ পরমাণুর ভেতরে পজিটিভ ও নেগেটিভ দুই চার্জই আছে। সমান বলে একটি অন্যটিকে কাটাকাটি করে দেয়, তাই *মোট* চার্জ শূন্য। আর নিউট্রন চার্জহীন বলে এই হিসাবে তার কোনো ভূমিকা নেই।
:::

#### নিউক্লিয়াসে নিউট্রন কয়টি থাকে

নিউক্লিয়াসে সাধারণত প্রোটনের সমান সংখ্যক বা তার চেয়ে বেশি নিউট্রন থাকে। স্থায়ী পরমাণুর মধ্যে ব্যতিক্রম মাত্র দুটি: হাইড্রোজেন ($\mathrm{^1H}$), যার কোনো নিউট্রনই নেই, এবং হিলিয়াম-$3$ ($\mathrm{^3He}$), যার প্রোটন দুটি কিন্তু নিউট্রন একটি।

::: fig চিত্র: নিউক্লিয়াসে প্রোটন (লাল) ও নিউট্রন (ধূসর); প্রথম দুটি ব্যতিক্রম
<svg viewBox="0 0 570 192" width="520">
<rect x="8" y="8" width="134" height="176" rx="10" class="fillR sR"/>
<rect x="18" y="18" width="114" height="84" rx="6" class="fillW nostroke"/>
<circle cx="75" cy="60" r="13" class="fillRed nostroke"/><path d="M67.8 60 H82.2 M75 52.9 V67.2" class="" style="stroke:#fff;stroke-width:3.1"/>
<text x="75" y="123" class="bn b small" text-anchor="middle">হাইড্রোজেন (¹H)</text>
<text x="75" y="144" class="bn small" text-anchor="middle">প্রোটন 1, নিউট্রন 0</text>
<text x="75" y="168" class="bn small b tR" text-anchor="middle">নিউট্রন কম</text>
<rect x="148" y="8" width="134" height="176" rx="10" class="fillR sR"/>
<rect x="158" y="18" width="114" height="84" rx="6" class="fillW nostroke"/>
<circle cx="215" cy="47.4" r="13" class="fillRed nostroke"/><path d="M207.8 47.4 H222.2 M215 40.3 V54.6" class="" style="stroke:#fff;stroke-width:3.1"/>
<circle cx="202.4" cy="69.3" r="13" class="fillRed nostroke"/><path d="M195.2 69.3 H209.5 M202.4 62.1 V76.4" class="" style="stroke:#fff;stroke-width:3.1"/>
<circle cx="227.6" cy="69.3" r="13" class="nostroke" style="fill:#8a94a3"/>
<text x="215" y="123" class="bn b small" text-anchor="middle">হিলিয়াম-3 (³He)</text>
<text x="215" y="144" class="bn small" text-anchor="middle">প্রোটন 2, নিউট্রন 1</text>
<text x="215" y="168" class="bn small b tR" text-anchor="middle">নিউট্রন কম</text>
<rect x="288" y="8" width="134" height="176" rx="10" class="fillC sC"/>
<rect x="298" y="18" width="114" height="84" rx="6" class="fillW nostroke"/>
<circle cx="342.6" cy="47.6" r="13" class="fillRed nostroke"/><path d="M335.5 47.6 H349.8 M342.6 40.5 V54.8" class="" style="stroke:#fff;stroke-width:3.1"/>
<circle cx="367.4" cy="47.6" r="13" class="nostroke" style="fill:#8a94a3"/>
<circle cx="342.6" cy="72.3" r="13" class="nostroke" style="fill:#8a94a3"/>
<circle cx="367.4" cy="72.3" r="13" class="fillRed nostroke"/><path d="M360.2 72.3 H374.5 M367.4 65.2 V79.5" class="" style="stroke:#fff;stroke-width:3.1"/>
<text x="355" y="123" class="bn b small" text-anchor="middle">হিলিয়াম (⁴He)</text>
<text x="355" y="144" class="bn small" text-anchor="middle">প্রোটন 2, নিউট্রন 2</text>
<text x="355" y="168" class="bn small b tC" text-anchor="middle">সমান সমান</text>
<rect x="428" y="8" width="134" height="176" rx="10" class="fillC sC"/>
<rect x="438" y="18" width="114" height="84" rx="6" class="fillW nostroke"/>
<circle cx="495" cy="60" r="13" class="nostroke" style="fill:#8a94a3"/>
<circle cx="519.7" cy="60" r="13" class="nostroke" style="fill:#8a94a3"/>
<circle cx="507.4" cy="38.6" r="13" class="fillRed nostroke"/><path d="M500.2 38.6 H514.5 M507.4 31.5 V45.8" class="" style="stroke:#fff;stroke-width:3.1"/>
<circle cx="482.6" cy="38.6" r="13" class="nostroke" style="fill:#8a94a3"/>
<circle cx="470.3" cy="60" r="13" class="fillRed nostroke"/><path d="M463.2 60 H477.4 M470.3 52.9 V67.2" class="" style="stroke:#fff;stroke-width:3.1"/>
<circle cx="482.6" cy="81.4" r="13" class="nostroke" style="fill:#8a94a3"/>
<circle cx="507.4" cy="81.4" r="13" class="fillRed nostroke"/><path d="M500.2 81.4 H514.5 M507.4 74.2 V88.5" class="" style="stroke:#fff;stroke-width:3.1"/>
<text x="495" y="123" class="bn b small" text-anchor="middle">লিথিয়াম (⁷Li)</text>
<text x="495" y="144" class="bn small" text-anchor="middle">প্রোটন 3, নিউট্রন 4</text>
<text x="495" y="168" class="bn small b tC" text-anchor="middle">নিউট্রন বেশি</text>
</svg>
:::

::: example বাড়তি উদাহরণ ১: নিউক্লিয়াসের চার্জ
আরগনের নিউক্লিয়াসে $18$টি প্রোটন আছে। নিউক্লিয়াসের চার্জ কত? পুরো পরমাণুর চার্জ কত?

::: sol
**দেওয়া আছে:** প্রোটনের সংখ্যা $=18$, একটি প্রোটনের চার্জ $=+1.6\times10^{-19}\,\mathrm{C}$

**নির্ণেয়:** নিউক্লিয়াসের চার্জ ও পরমাণুর মোট চার্জ

নিউট্রনের চার্জ নেই, তাই নিউক্লিয়াসের চার্জ শুধু প্রোটনের জন্য।
$$\begin{aligned}
\text{নিউক্লিয়াসের চার্জ} &= 18\times(+1.6\times10^{-19}\,\mathrm{C}) \\
&= +28.8\times10^{-19}\,\mathrm{C} \\
&= +2.88\times10^{-18}\,\mathrm{C}
\end{aligned}$$
বাইরে $18$টি ইলেকট্রন আছে। তাদের মোট চার্জ $-2.88\times10^{-18}\,\mathrm{C}$। দুটি যোগ করলে শূন্য।

**উত্তর:** নিউক্লিয়াসের চার্জ $+2.88\times10^{-18}\,\mathrm{C}$, পুরো পরমাণুর চার্জ $0$।
:::
:::
