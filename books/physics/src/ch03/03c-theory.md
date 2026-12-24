### নিরাপদ ভ্রমণ: বেগ ও বল (Safe journey: Velocity and Force)

গতিশক্তির সূত্র $\dfrac12mv^2$-এ বেগের **বর্গ** আছে। তাই বেগ অল্প বাড়লেও গতিশক্তি অনেক বাড়ে:

$$\frac{\frac12m(2v)^2}{\frac12mv^2} = \frac{4v^2}{v^2} = 4$$

::: fig চিত্র: বেগ $2$ গুণ করলে গতিশক্তি $4$ গুণ, $3$ গুণ করলে $9$ গুণ
<svg viewBox="0 0 440 250" width="420" class="anim">
<line x1="60" y1="196" x2="60" y2="24" class="axis arrow"/>
<line x1="60" y1="196" x2="420" y2="196" class="axis arrow"/>
<line x1="60" y1="180" x2="400" y2="180" class="grid"/>
<line x1="60" y1="132" x2="400" y2="132" class="grid"/>
<line x1="60" y1="52" x2="400" y2="52" class="grid"/>
<text x="50" y="184" class="num" text-anchor="end">1</text>
<text x="50" y="136" class="num" text-anchor="end">4</text>
<text x="50" y="56" class="num" text-anchor="end">9</text>
<g class="s1">
<rect x="100" y="180" width="54" height="16" rx="2" class="fillGreen"/>
<text x="127" y="172" class="bn b" text-anchor="middle">1 গুণ</text>
</g>
<g class="s2">
<rect x="200" y="132" width="54" height="64" rx="2" class="fillGold"/>
<text x="227" y="124" class="bn b" text-anchor="middle">4 গুণ</text>
</g>
<g class="s3">
<rect x="300" y="52" width="54" height="144" rx="2" class="fillRed"/>
<text x="327" y="44" class="bn b" text-anchor="middle">9 গুণ</text>
</g>
<text x="127" y="214" class="lbl" text-anchor="middle">v</text>
<text x="227" y="214" class="lbl" text-anchor="middle">2v</text>
<text x="327" y="214" class="lbl" text-anchor="middle">3v</text>
<text x="240" y="238" class="bn" text-anchor="middle">গাড়ির বেগ</text>
<text x="68" y="18" class="bn" text-anchor="start">গতিশক্তি (তুলনামূলক)</text>
</svg>
:::

দুটি গাড়ির সংঘর্ষে এই গতিশক্তিই গাড়ি দুমড়ে দেয় ও আরোহীকে আঘাত করে। তাই দুর্ঘটনার ক্ষতি কমানোর সবচেয়ে সহজ উপায় **গতি কম রাখা**। আমাদের দেশের বেশির ভাগ দুর্ঘটনার কারণও গাড়ির অতিরিক্ত বেগ।

::: steps বেশি গতি কেন বিপজ্জনক
1. **বেগ বাড়ে:** চালক গাড়ির বেগ দ্বিগুণ করল।
2. **নিয়ন্ত্রণ কঠিন হয়:** বেশি বেগের গাড়িকে সামলানো কঠিন, তাই দুর্ঘটনার আশঙ্কা বাড়ে।
3. **শক্তি অনেক বাড়ে:** গাড়ির গতিশক্তি তখন চার গুণ।
4. **সংঘর্ষে শক্তি খরচ হয়:** এই বাড়তি শক্তি গাড়ি ভাঙে ও আরোহীদের আহত করে।
:::

::: example বাড়তি উদাহরণ ৪: গতি কমালে কত লাভ
$1000\,\mathrm{kg}$ ভরের একটি গাড়ির বেগ $20\,\mathrm{m/s}$ থেকে কমিয়ে $10\,\mathrm{m/s}$ করা হলো। গতিশক্তি কত গুণ কমল?

::: sol
$$\begin{aligned}
20\,\mathrm{m/s}\text{ বেগে গতিশক্তি} &= \tfrac12\times1000\times20^2 = 200000\,\mathrm{J} \\
10\,\mathrm{m/s}\text{ বেগে গতিশক্তি} &= \tfrac12\times1000\times10^2 = 50000\,\mathrm{J}
\end{aligned}$$
অনুপাত $\dfrac{50000}{200000}=\dfrac14$।

**উত্তর:** বেগ অর্ধেক করায় গতিশক্তি চার ভাগের এক ভাগ হয়ে গেছে।
:::
:::

### ট্রাক ও ছোট গাড়ির মুখোমুখি সংঘর্ষ

পাথর বোঝাই ভারী ট্রাক (ভর $m_1$) আর একই দ্রুতিতে উল্টো দিক থেকে আসা ছোট গাড়ি (ভর $m_2$) মুখোমুখি ধাক্কা খেল। কে বেশি ক্ষতিগ্রস্ত হবে?

::: fig চিত্র: ট্রাক ও ছোট গাড়ির মুখোমুখি সংঘর্ষের আগে ও পরে ($m_2\approx0$ ধরে)
<svg viewBox="0 0 520 336" width="520" class="anim">
<g class="s1">
<text x="12" y="24" class="bn b tA" text-anchor="start">আগে</text>
<line x1="10" y1="100" x2="510" y2="100" class=""/>
<g>
<animateTransform attributeName="transform" type="translate" values="-20 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<rect x="60" y="38" width="88" height="50" rx="3" class="fillB sB"/>
<path d="M80 38 q12 -16 26 -4 q14 -14 26 4 z" class="fillGray"/>
<path d="M152 88 v-42 h22 l16 20 v22 z" class="fillB sB"/>
<path d="M159 52 h13 l10 14 h-23 z" class="fillW"/>
<circle cx="78" cy="91" r="9" class="fillGray"/>
<circle cx="78" cy="91" r="3" class="dot"/>
<circle cx="98" cy="91" r="9" class="fillGray"/>
<circle cx="98" cy="91" r="3" class="dot"/>
<circle cx="168" cy="91" r="9" class="fillGray"/>
<circle cx="168" cy="91" r="3" class="dot"/>
<text x="114" y="74" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">1</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<line x1="196" y1="66" x2="240" y2="66" class="arrow thick sD "/>
<text x="218" y="56" class="lbl" text-anchor="middle">u</text>
<g>
<animateTransform attributeName="transform" type="translate" values="20 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<g transform="translate(434 100) scale(-1 1)">
<path d="M0 -8 v-12 q2 -5 12 -6 l12 -14 h22 l12 14 q14 1 16 7 v11 z" class="fillA sA"/>
<path d="M17 -26 l9 -10 h8 v10 z M37 -36 h7 l8 10 h-15 z" class="fillW"/>
<circle cx="17" cy="-7" r="7" class="fillGray"/>
<circle cx="57" cy="-7" r="7" class="fillGray"/>
</g>
<text x="397" y="50" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">2</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<line x1="354" y1="66" x2="310" y2="66" class="arrow thick sR "/>
<text x="332" y="56" class="lbl" text-anchor="middle">−u</text>
</g>
<g class="s2">
<text x="12" y="136" class="bn b tB" text-anchor="start">সংঘর্ষ</text>
<line x1="10" y1="206" x2="510" y2="206" class=""/>
<rect x="130" y="144" width="88" height="50" rx="3" class="fillB sB"/>
<path d="M150 144 q12 -16 26 -4 q14 -14 26 4 z" class="fillGray"/>
<path d="M222 194 v-42 h22 l16 20 v22 z" class="fillB sB"/>
<path d="M229 158 h13 l10 14 h-23 z" class="fillW"/>
<circle cx="148" cy="197" r="9" class="fillGray"/>
<circle cx="148" cy="197" r="3" class="dot"/>
<circle cx="168" cy="197" r="9" class="fillGray"/>
<circle cx="168" cy="197" r="3" class="dot"/>
<circle cx="238" cy="197" r="9" class="fillGray"/>
<circle cx="238" cy="197" r="3" class="dot"/>
<g transform="translate(338 206) scale(-1 1)">
<path d="M0 -8 v-12 q2 -5 12 -6 l12 -14 h22 l12 14 q14 1 16 7 v11 z" class="fillA sA"/>
<path d="M17 -26 l9 -10 h8 v10 z M37 -36 h7 l8 10 h-15 z" class="fillW"/>
<circle cx="17" cy="-7" r="7" class="fillGray"/>
<circle cx="57" cy="-7" r="7" class="fillGray"/>
</g>
<polygon points="278.0,182.0 269.2,184.6 273.6,192.6 265.6,188.2 263.0,197.0 260.4,188.2 252.4,192.6 256.8,184.6 248.0,182.0 256.8,179.4 252.4,171.4 260.4,175.8 263.0,167.0 265.6,175.8 273.6,171.4 269.2,179.4" style="fill:#ffd34d;stroke:#d9822b"/>
</g>
<g class="s3">
<text x="12" y="242" class="bn b tC" text-anchor="start">পরে</text>
<line x1="10" y1="312" x2="510" y2="312" class=""/>
<g>
<animateTransform attributeName="transform" type="translate" values="-20 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<rect x="60" y="250" width="88" height="50" rx="3" class="fillB sB"/>
<path d="M80 250 q12 -16 26 -4 q14 -14 26 4 z" class="fillGray"/>
<path d="M152 300 v-42 h22 l16 20 v22 z" class="fillB sB"/>
<path d="M159 264 h13 l10 14 h-23 z" class="fillW"/>
<circle cx="78" cy="303" r="9" class="fillGray"/>
<circle cx="78" cy="303" r="3" class="dot"/>
<circle cx="98" cy="303" r="9" class="fillGray"/>
<circle cx="98" cy="303" r="3" class="dot"/>
<circle cx="168" cy="303" r="9" class="fillGray"/>
<circle cx="168" cy="303" r="3" class="dot"/>
<text x="114" y="286" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">1</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<line x1="196" y1="278" x2="240" y2="278" class="arrow thick sD "/>
<text x="218" y="268" class="lbl" text-anchor="middle">u</text>
<g>
<animateTransform attributeName="transform" type="translate" values="-60 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<g transform="translate(364 312) scale(-1 1)">
<path d="M0 -8 v-12 q2 -5 12 -6 l12 -14 h22 l12 14 q14 1 16 7 v11 z" class="fillA sA"/>
<path d="M17 -26 l9 -10 h8 v10 z M37 -36 h7 l8 10 h-15 z" class="fillW"/>
<circle cx="17" cy="-7" r="7" class="fillGray"/>
<circle cx="57" cy="-7" r="7" class="fillGray"/>
</g>
<text x="327" y="262" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">2</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<line x1="370" y1="278" x2="502" y2="278" class="arrow thick sR "/>
<text x="436" y="268" class="lbl" text-anchor="middle">3u</text>
</g>
</svg>
:::

::: formula হিসাবটি ধাপে ধাপে
**ধরে নেওয়া:** ট্রাকের দিক ধনাত্মক, তাই $u_1=u$ এবং $u_2=-u$। ট্রাকের তুলনায় গাড়ির ভর অনেক কম, তাই $m_2\approx0$।

$$\begin{aligned}
v_1 &= \frac{(m_1-m_2)u_1+2m_2u_2}{m_1+m_2} = \frac{(m_1-0)u+2\times0\times(-u)}{m_1+0} = u \\[6pt]
v_2 &= \frac{(m_2-m_1)u_2+2m_1u_1}{m_1+m_2} = \frac{(0-m_1)(-u)+2m_1u}{m_1+0} = \frac{3m_1u}{m_1} = 3u
\end{aligned}$$

$$\text{গাড়ির বেগের পরিবর্তন} = 3u-(-u) = 4u$$
:::

::: fig চিত্র: ছোট গাড়ির বেগ $-u$ থেকে $3u$ হয়, তাই পরিবর্তন $4u$
<svg viewBox="0 0 520 150" width="520" class="anim">
<line x1="60" y1="90" x2="490" y2="90" class="axis arrow"/>
<line x1="102" y1="84" x2="102" y2="96" class=""/>
<text x="102" y="114" class="num" text-anchor="middle">−u</text>
<line x1="180" y1="84" x2="180" y2="96" class=""/>
<text x="180" y="114" class="num" text-anchor="middle">0</text>
<line x1="258" y1="84" x2="258" y2="96" class=""/>
<text x="258" y="114" class="num" text-anchor="middle">u</text>
<line x1="336" y1="84" x2="336" y2="96" class=""/>
<text x="336" y="114" class="num" text-anchor="middle">2u</text>
<line x1="414" y1="84" x2="414" y2="96" class=""/>
<text x="414" y="114" class="num" text-anchor="middle">3u</text>
<text x="275" y="140" class="bn" text-anchor="middle">বেগ (ডান দিক ধনাত্মক)</text>
<g class="s1">
<circle cx="102" cy="90" r="6" class="fillBlue"/>
<text x="102" y="72" class="bn b tA" text-anchor="middle">আগে</text>
</g>
<g class="s2">
<path d="M102 56 V40 H414 V56" class="hl arrow"/>
<text x="258" y="30" class="bn b tB" text-anchor="middle">পরিবর্তন 3u − (−u) = 4u</text>
</g>
<g class="s3">
<circle cx="414" cy="90" r="6" class="fillRed"/>
<text x="414" y="72" class="bn b tB" text-anchor="middle">পরে</text>
</g>
</svg>
:::

::: compare ট্রাক বনাম ছোট গাড়ি (একই সংঘর্ষে)
| বিষয় | ভারী ট্রাক | ছোট গাড়ি |
|---|---|---|
| ভর | $m_1$, অনেক বেশি | $m_2$, খুব কম |
| আগের বেগ | $u$ | $-u$ |
| পরের বেগ | $u$ | $3u$ |
| বেগের পরিবর্তন | প্রায় $0$ | $4u$ |
| চলার দিক | একই থাকে | উল্টে যায় |
| ফলাফল | সংঘর্ষের ভয়াবহতা প্রায় টেরই পায় না | দুমড়েমুচড়ে যায়, আরোহীর প্রাণহানি ঘটতে পারে |
:::

::: warn $3u$ আর $4u$ গুলিয়ে ফেলো না
সংঘর্ষের পরে গাড়ির **বেগ** $3u$; আর বেগের **পরিবর্তন** $4u$। আগের বেগ উল্টো দিকে ছিল বলে $3u-u$ নয়, $3u-(-u)$ করতে হয়। পাঠ্যবইয়ে (পৃষ্ঠা ৭৫) যে "চার গুণ" কথাটি আছে, তা এই পরিবর্তন $4u$ থেকেই এসেছে।
:::

::: concept অনুমানের সীমাবদ্ধতা
- গাড়ির ভর সত্যি সত্যি শূন্য নয়, তাই ট্রাকের বেগও একটু কমে; $u$ ও $3u$ হলো কাছাকাছি মান।
- ধরে নেওয়া হয়েছে গতিশক্তি ছাড়া অন্য কোনো শক্তির আদান-প্রদান হয়নি। বাস্তবে তা ঠিক নয়: গাড়ি দুমড়ে যেতে, শব্দ ও তাপ তৈরি হতে অনেক শক্তি খরচ হয়।

তবু মূল কথাটি ঠিক থাকে: ভারী যানের তুলনায় হালকা যানের বেগ অনেক বেশি বদলায়, তাই ক্ষতিও বেশি হয়।
:::

::: example বাড়তি উদাহরণ ৫: সত্যিকারের ভর নিয়ে হিসাব
পাঠ্যবই সত্যিকারের ভর নিয়ে হিসাবটি করে দেখতে বলেছে। ধরো, ট্রাকের ভর $10000\,\mathrm{kg}$, গাড়ির ভর $1000\,\mathrm{kg}$ এবং দুটিই $20\,\mathrm{m/s}$ দ্রুতিতে মুখোমুখি আসছে।

::: sol
**দেওয়া আছে:** $m_1=10000\,\mathrm{kg}$, $u_1=20\,\mathrm{m/s}$; $m_2=1000\,\mathrm{kg}$, $u_2=-20\,\mathrm{m/s}$

$$\begin{aligned}
v_1 &= \frac{(10000-1000)\times20+2\times1000\times(-20)}{10000+1000} \\
&= \frac{180000-40000}{11000} = 12.73\,\mathrm{m/s} \\[6pt]
v_2 &= \frac{(1000-10000)\times(-20)+2\times10000\times20}{10000+1000} \\
&= \frac{180000+400000}{11000} = 52.73\,\mathrm{m/s}
\end{aligned}$$

ট্রাকের বেগের পরিবর্তনের মান $= 20-12.73 = 7.27\,\mathrm{m/s}$

গাড়ির বেগের পরিবর্তন $= 52.73-(-20) = 72.73\,\mathrm{m/s}$

**উত্তর:** গাড়ির বেগের পরিবর্তন ট্রাকের $10$ গুণ, কারণ তার ভর ট্রাকের $10$ ভাগের $1$ ভাগ। তাই গাড়িটিই বেশি ক্ষতিগ্রস্ত হবে।
:::
:::

::: tip রাস্তার জন্য শিক্ষা
দুর্ঘটনায় ভারী ট্রাক বা বাসের নিজের ক্ষতি কম হলেও ছোট গাড়ির ক্ষতি হয় মারাত্মক। তাই ভারী যানের চালকদের বেশি সতর্ক থাকতে হবে, আর সব চালককেই গতি কম রাখতে হবে।
:::

### মারবেলের সারির পরীক্ষা

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ৭৫): ভরবেগ এবং শক্তির সংরক্ষণশীলতার পরীক্ষা
**যা লাগবে:** দুটি বই, একই রকম কয়েকটি মারবেল।

::: steps যেভাবে করবে
1. **বই সাজাও:** দুটি বই সমান্তরালভাবে পাশাপাশি রাখো, মাঝে মারবেল গড়ানোর মতো ফাঁকা রাখো।
2. **সারি বানাও:** ফাঁকে চার-পাঁচটি মারবেল রাখো, যেন একটি আরেকটিকে ছুঁয়ে থাকে।
3. **একটি দিয়ে আঘাত:** একটি মারবেলে টোকা দিয়ে সারির এক মাথায় আঘাত করো।
4. **দুটি দিয়ে আঘাত:** এবার দুটি মারবেল একসাথে ছুটিয়ে আঘাত করো এবং অন্য মাথায় কয়টি বের হয় গোনো।
:::

::: fig চিত্র ৩.০৫ অনুসারে: উপর থেকে দেখা দুই বইয়ের ফাঁকে মারবেলের সারি (হলুদ: আঘাতকারী মারবেল, নীল: সারির মারবেল)
<svg viewBox="0 0 520 300" width="520" class="anim">
<text x="125" y="18" class="bn b tA" text-anchor="middle">আঘাতের আগে</text>
<text x="365" y="18" class="bn b tC" text-anchor="middle">আঘাতের পরে</text>
<text x="125" y="140" class="bn" text-anchor="middle">একটি ঢোকে</text>
<text x="365" y="140" class="bn" text-anchor="middle">একটি বের হয়</text>
<g class="s1">
<rect x="60" y="28" width="130" height="36" rx="3" class="fillA sA"/>
<rect x="60" y="86" width="130" height="36" rx="3" class="fillC sC"/>
<line x1="60" y1="58" x2="190" y2="58" class="thin"/>
<line x1="60" y1="92" x2="190" y2="92" class="thin"/>
<circle cx="116" cy="75" r="9" class="fillBlue"/>
<ellipse cx="112.8" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="134" cy="75" r="9" class="fillBlue"/>
<ellipse cx="130.8" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="152" cy="75" r="9" class="fillBlue"/>
<ellipse cx="148.8" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="170" cy="75" r="9" class="fillBlue"/>
<ellipse cx="166.8" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<line x1="31" y1="75" x2="102" y2="75" class="arrow thick sB "/>
<g>
<animateTransform attributeName="transform" type="translate" values="0 0;79 0;79 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="19" cy="75" r="9" class="fillGold"/>
<ellipse cx="15.8" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
</g>
</g>
<g class="s2">
<rect x="300" y="28" width="130" height="36" rx="3" class="fillA sA"/>
<rect x="300" y="86" width="130" height="36" rx="3" class="fillC sC"/>
<line x1="300" y1="58" x2="430" y2="58" class="thin"/>
<line x1="300" y1="92" x2="430" y2="92" class="thin"/>
<circle cx="338" cy="75" r="9" class="fillGold"/>
<ellipse cx="334.9" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="356" cy="75" r="9" class="fillBlue"/>
<ellipse cx="352.9" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="374" cy="75" r="9" class="fillBlue"/>
<ellipse cx="370.9" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="392" cy="75" r="9" class="fillBlue"/>
<ellipse cx="388.9" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<g>
<animateTransform attributeName="transform" type="translate" values="-34 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="446" cy="75" r="9" class="fillBlue"/>
<ellipse cx="442.9" cy="71.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
</g>
<line x1="458" y1="75" x2="484" y2="75" class="arrow thick sC "/>
</g>
<line x1="10" y1="154" x2="510" y2="154" class="dash"/>
<text x="125" y="284" class="bn" text-anchor="middle">দুটি ঢোকে</text>
<text x="365" y="284" class="bn" text-anchor="middle">দুটি বের হয়</text>
<g class="s3">
<rect x="60" y="172" width="130" height="36" rx="3" class="fillA sA"/>
<rect x="60" y="230" width="130" height="36" rx="3" class="fillC sC"/>
<line x1="60" y1="202" x2="190" y2="202" class="thin"/>
<line x1="60" y1="236" x2="190" y2="236" class="thin"/>
<circle cx="116" cy="219" r="9" class="fillBlue"/>
<ellipse cx="112.8" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="134" cy="219" r="9" class="fillBlue"/>
<ellipse cx="130.8" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="152" cy="219" r="9" class="fillBlue"/>
<ellipse cx="148.8" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="170" cy="219" r="9" class="fillBlue"/>
<ellipse cx="166.8" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<line x1="49" y1="219" x2="102" y2="219" class="arrow thick sB "/>
<g>
<animateTransform attributeName="transform" type="translate" values="0 0;61 0;61 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="19" cy="219" r="9" class="fillGold"/>
<ellipse cx="15.8" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="37" cy="219" r="9" class="fillGold"/>
<ellipse cx="33.9" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
</g>
</g>
<g class="s4">
<rect x="300" y="172" width="130" height="36" rx="3" class="fillA sA"/>
<rect x="300" y="230" width="130" height="36" rx="3" class="fillC sC"/>
<line x1="300" y1="202" x2="430" y2="202" class="thin"/>
<line x1="300" y1="236" x2="430" y2="236" class="thin"/>
<circle cx="320" cy="219" r="9" class="fillGold"/>
<ellipse cx="316.9" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="338" cy="219" r="9" class="fillGold"/>
<ellipse cx="334.9" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="356" cy="219" r="9" class="fillBlue"/>
<ellipse cx="352.9" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="374" cy="219" r="9" class="fillBlue"/>
<ellipse cx="370.9" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<g>
<animateTransform attributeName="transform" type="translate" values="-34 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="446" cy="219" r="9" class="fillBlue"/>
<ellipse cx="442.9" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
<circle cx="464" cy="219" r="9" class="fillBlue"/>
<ellipse cx="460.9" cy="215.4" rx="2.2" ry="1.3" class="fillW nostroke"/>
</g>
<line x1="476" y1="219" x2="502" y2="219" class="arrow thick sC "/>
</g>
</svg>
:::

::: sol
**যা দেখবে:** একটি মারবেল দিয়ে আঘাত করলে অন্য পাশ দিয়ে একটিই বের হয়; দুটি দিয়ে আঘাত করলে দুটি বের হয়। একটি দিয়ে আঘাত করে কখনো দুটি, বা দুটি দিয়ে আঘাত করে কখনো একটি বের করা যায় না।

**কেন:** ধরো প্রতিটির ভর $m$ এবং আঘাতকারী মারবেলের বেগ $v$। ভরবেগ ও গতিশক্তি দুটিকেই একসাথে মিলতে হবে।

| ঘটনা | ভরবেগ মেলাতে বেগ | গতিশক্তি আগে | গতিশক্তি পরে | সম্ভব? |
|---|---|---|---|---|
| $1$টি ঢোকে, $1$টি বের হয় | $v$ | $\frac12mv^2$ | $\frac12mv^2$ | হ্যাঁ |
| $1$টি ঢোকে, $2$টি বের হয় | $\frac v2$ | $\frac12mv^2$ | $\frac14mv^2$ | না |
| $2$টি ঢোকে, $2$টি বের হয় | $v$ | $mv^2$ | $mv^2$ | হ্যাঁ |
| $2$টি ঢোকে, $1$টি বের হয় | $2v$ | $mv^2$ | $2mv^2$ | না |

**সিদ্ধান্ত:** যতটি মারবেল ঢোকে ঠিক ততটিই বের হলে তবেই ভরবেগ ও গতিশক্তি দুটিই সংরক্ষিত থাকে।
:::
:::
