## ২.৩ ত্বরণ ও গতির সমীকরণ

বেগ জানা থাকলে বলা যায় বস্তু *এখন* কত জোরে, কোন দিকে যাচ্ছে। কিন্তু বেগ নিজেই যদি বদলাতে থাকে? সেই বদলের হিসাব রাখে **ত্বরণ**। আর ত্বরণ জানলে কয়েকটি ছোট সমীকরণ দিয়েই বের করা যায় বস্তুর পরের বেগ ও অতিক্রান্ত দূরত্ব।

### ত্বরণ কী

::: concept বেগ কত তাড়াতাড়ি বদলাচ্ছে
দুটি গাড়ি একই সাথে স্থির অবস্থা থেকে চলা শুরু করে $20\,\mathrm{m/s}$ বেগে পৌঁছাল। প্রথমটির লাগল $5\,\mathrm{s}$, দ্বিতীয়টির $20\,\mathrm{s}$। শেষ বেগ সমান, অথচ প্রথমটির বেগ সেকেন্ডে $4\,\mathrm{m/s}$ করে বেড়েছে, দ্বিতীয়টির মাত্র $1\,\mathrm{m/s}$ করে। এই “প্রতি সেকেন্ডে বেগ কতটা বদলাল” সংখ্যাটিই ত্বরণ।
:::

::: formula ত্বরণ (Acceleration)
সময়ের সাথে বস্তুর **বেগের পরিবর্তনের হারকে ত্বরণ** বলে। ত্বরণ একটি **ভেক্টর** রাশি: এর মান ও দিক দুটিই আছে।

সমবেগে চললে বেগ বদলায় না, তাই ত্বরণ শূন্য।
:::

বেগ ভেক্টর, অর্থাৎ তার মান ও দিক আছে। তাই দুটির *যেকোনো একটি* বদলালেই বেগ বদলায়, আর বেগ বদলালেই ত্বরণ হয়।

::: fig চিত্র: বেগ তিনভাবে বদলায়, তিন ক্ষেত্রেই ত্বরণ আছে (কমলা তির = বেগ)
<svg viewBox="0 0 600 200" width="520" class="anim">
<rect x="5" y="5" width="190" height="190" rx="8" class="fillC sC s1"/>
<text x="100" y="28" class="bn b s1" text-anchor="middle">মান বাড়ে</text>
<rect x="205" y="5" width="190" height="190" rx="8" class="fillB sB s2"/>
<text x="300" y="28" class="bn b s2" text-anchor="middle">মান কমে</text>
<rect x="405" y="5" width="190" height="190" rx="8" class="fillD sD s3"/>
<text x="500" y="28" class="bn b s3" text-anchor="middle">দিক বদলায়</text>
<text x="29" y="80" class="bn small s1" text-anchor="middle">আগে</text>
<line x1="15" y1="88" x2="185" y2="88" class="thin s1"/>
<g class="s1"><path d="M49 82 v-10 q0 -4 5 -4 h6 l8 -11 h16 l9 11 h5 q5 0 5 5 v9 z" style="fill:#5b9bd5;stroke:#2b4a6b"/><path d="M64 68 l6 -8 h12 l6 8 z" class="fillW thin"/><circle cx="62" cy="83" r="5.5" style="fill:#444;stroke:#222"/><circle cx="91" cy="83" r="5.5" style="fill:#444;stroke:#222"/></g>
<line x1="106" y1="74" x2="136" y2="74" class="arrow hl thick s1"/>
<text x="29" y="142" class="bn small s1" text-anchor="middle">পরে</text>
<line x1="15" y1="150" x2="185" y2="150" class="thin s1"/>
<g class="s1"><path d="M49 144 v-10 q0 -4 5 -4 h6 l8 -11 h16 l9 11 h5 q5 0 5 5 v9 z" style="fill:#5b9bd5;stroke:#2b4a6b"/><path d="M64 130 l6 -8 h12 l6 8 z" class="fillW thin"/><circle cx="62" cy="145" r="5.5" style="fill:#444;stroke:#222"/><circle cx="91" cy="145" r="5.5" style="fill:#444;stroke:#222"/></g>
<line x1="106" y1="136" x2="181" y2="136" class="arrow hl thick s1"/>
<text x="229" y="80" class="bn small s2" text-anchor="middle">আগে</text>
<line x1="215" y1="88" x2="385" y2="88" class="thin s2"/>
<g class="s2"><path d="M249 82 v-10 q0 -4 5 -4 h6 l8 -11 h16 l9 11 h5 q5 0 5 5 v9 z" style="fill:#5b9bd5;stroke:#2b4a6b"/><path d="M264 68 l6 -8 h12 l6 8 z" class="fillW thin"/><circle cx="262" cy="83" r="5.5" style="fill:#444;stroke:#222"/><circle cx="291" cy="83" r="5.5" style="fill:#444;stroke:#222"/></g>
<line x1="306" y1="74" x2="381" y2="74" class="arrow hl thick s2"/>
<text x="229" y="142" class="bn small s2" text-anchor="middle">পরে</text>
<line x1="215" y1="150" x2="385" y2="150" class="thin s2"/>
<g class="s2"><path d="M249 144 v-10 q0 -4 5 -4 h6 l8 -11 h16 l9 11 h5 q5 0 5 5 v9 z" style="fill:#5b9bd5;stroke:#2b4a6b"/><path d="M264 130 l6 -8 h12 l6 8 z" class="fillW thin"/><circle cx="262" cy="145" r="5.5" style="fill:#444;stroke:#222"/><circle cx="291" cy="145" r="5.5" style="fill:#444;stroke:#222"/></g>
<line x1="306" y1="136" x2="336" y2="136" class="arrow hl thick s2"/>
<path d="M420 160 H500 Q540 160 540 120 V95" class="s3" style="stroke:#b9b9b9;stroke-width:14;fill:none"/>
<circle cx="440" cy="160" r="6" class="fillBlue s3"/>
<line x1="448" y1="160" x2="498" y2="160" class="arrow hl thick s3"/>
<circle cx="540" cy="112" r="6" class="fillBlue s3"/>
<line x1="540" y1="104" x2="540" y2="54" class="arrow hl thick s3"/>
<text x="440" y="142" class="bn small s3" text-anchor="middle">আগে</text>
<text x="520" y="100" class="bn small s3" text-anchor="end">পরে</text>
<text x="100" y="180" class="bn small s1" text-anchor="middle">দ্রুত হচ্ছে</text>
<text x="300" y="180" class="bn small s2" text-anchor="middle">ধীর হচ্ছে</text>
<text x="500" y="186" class="bn small s3" text-anchor="middle">দ্রুতি একই, দিক নতুন</text>
</svg>
:::

আঁকাবাঁকা পথে তুমি যদি পুরোটা সময় সমান দ্রুতিতেও সাইকেল চালাও, প্রতিটি বাঁকে তোমার ত্বরণ হয়, কারণ দিক বদলেছে। সুতায় বেঁধে মাথার উপর ঘোরানো পাথরের দিক তো প্রতি মুহূর্তেই বদলায়, তাই তার ত্বরণও সব সময় থাকে।

::: fig চিত্র: সুতায় বাঁধা পাথর সমদ্রুতিতে ঘুরছে (উপর থেকে দেখা)
<svg viewBox="0 0 470 265" width="430" class="anim">
<circle cx="150" cy="132" r="80" class="dash thin"/>
<circle cx="150" cy="132" r="4" class="dot"/>
<g class="s1"><circle cx="230" cy="132" r="8" class="fillGray"/><line x1="230" y1="123" x2="230" y2="82" class="arrow hl thick"/></g>
<g class="s2"><circle cx="150" cy="52" r="8" class="fillGray"/><line x1="141" y1="52" x2="100" y2="52" class="arrow hl thick"/></g>
<g class="s3"><circle cx="70" cy="132" r="8" class="fillGray"/><line x1="70" y1="141" x2="70" y2="182" class="arrow hl thick"/></g>
<g class="s4"><circle cx="150" cy="212" r="8" class="fillGray"/><line x1="159" y1="212" x2="200" y2="212" class="arrow hl thick"/></g>
<text x="246" y="137" class="bn s1" text-anchor="middle">১</text>
<text x="150" y="36" class="bn s2" text-anchor="middle">২</text>
<text x="54" y="137" class="bn s3" text-anchor="middle">৩</text>
<text x="150" y="238" class="bn s4" text-anchor="middle">৪</text>
<g><line x1="150" y1="132" x2="230" y2="132" class="thin"/><circle cx="230" cy="132" r="5" class="fillRed"/><animateTransform attributeName="transform" type="rotate" from="360 150 132" to="0 150 132" dur="5s" repeatCount="indefinite"/></g>
<text x="150" y="154" class="bn small" text-anchor="middle">হাত</text>
<text x="192" y="125" class="bn small" text-anchor="middle">সুতা</text>
<rect x="275" y="60" width="185" height="140" rx="8" class="fillY sB s5"/>
<text x="367" y="88" class="bn b s5" text-anchor="middle">চার জায়গায়:</text>
<text x="367" y="114" class="bn s5" text-anchor="middle">দ্রুতি সমান</text>
<text x="367" y="140" class="bn s5" text-anchor="middle">বেগের দিক আলাদা</text>
<text x="367" y="172" class="bn b tB s5" text-anchor="middle">∴ ত্বরণ আছে</text>
</svg>
:::

::: warn সমদ্রুতি মানেই ত্বরণ শূন্য নয়
ত্বরণ শূন্য হতে হলে **বেগ** (মান ও দিক দুটিই) অপরিবর্তিত থাকতে হবে। বৃত্তাকার পথে সমদ্রুতিতে চলা বস্তুর দ্রুতি বদলায় না, কিন্তু ত্বরণ আছে।
:::

### ধনাত্মক ত্বরণ ও মন্দন

গতি সরলরৈখিক হলে চলার রেখাটি বদলায় না। তখন ত্বরণ হয় কেবল বেগের মান, অর্থাৎ দ্রুতি বদলালে। এই অধ্যায়ের বাকি অংশে আমরা শুধু সরলরৈখিক গতি নিয়েই কাজ করব।

::: tree ত্বরণের প্রকারভেদ (সরলরৈখিক গতি)
- **ত্বরণ**
  - **চিহ্ন অনুযায়ী**
    - **ধনাত্মক ত্বরণ** — বেগের মান বাড়ে
    - **ঋণাত্মক ত্বরণ বা মন্দন** — বেগের মান কমে
  - **সময়ের সাথে বদলায় কি না**
    - **সমত্বরণ** — ত্বরণ একই থাকে
    - **অসম ত্বরণ** — ত্বরণ বদলায়
:::

ত্বরণের চিহ্ন ঠিক করতে সাধারণত **বস্তু যেদিকে চলছে সেই দিককে ধনাত্মক** ধরা হয়। নিচের তুলনাটিও তা-ই ধরে করা।

::: compare ধনাত্মক ত্বরণ বনাম মন্দন (deceleration)
| বৈশিষ্ট্য | ধনাত্মক ত্বরণ | মন্দন বা ঋণাত্মক ত্বরণ |
|---|---|---|
| বেগের মান | বাড়তে থাকে | কমতে থাকে |
| ত্বরণের দিক | বেগের দিকে | বেগের উল্টো দিকে |
| $u$ ও $v$ | $v>u$ | $v<u$ |
| $a=\dfrac{v-u}{t}$ এর চিহ্ন | ধনাত্মক | ঋণাত্মক |
| বেগ–সময় রেখা | উপরের দিকে ওঠে | নিচের দিকে নামে |
| উদাহরণ | স্টেশন ছেড়ে ট্রেনের গতি বাড়ানো | ব্রেক কষে গাড়ি থামানো |
:::

::: tip এক কথায় প্রকাশ
“ত্বরণ $-3\,\mathrm{m/s^2}$” আর “মন্দন $3\,\mathrm{m/s^2}$” একই কথা। ঋণাত্মক চিহ্নটি “মন্দন” শব্দের মধ্যেই আছে, তাই মন্দনের মান লেখার সময় আবার বিয়োগ চিহ্ন দিও না।
:::

::: example উদাহরণ ৪ (পাঠ্যবই পৃষ্ঠা ৪৩)
কোনো বস্তুর বেগ সময়ের সাথে কীভাবে বদলেছে, তা চিত্র ২.০৬-এর লেখচিত্রে দেখানো আছে। লেখচিত্রের A, B, C ও D অংশের কোথায় ত্বরণ আছে, কোথায় নেই?

::: sol
লেখটি উপরে উঠলে বেগ বাড়ছে, সময় অক্ষের সমান্তরাল থাকলে বেগ স্থির, নিচে নামলে বেগ কমছে।

::: fig চিত্র: বেগ–সময় লেখচিত্রের চার অংশে ত্বরণ (পাঠ্যবইয়ের চিত্র ২.০৬ অবলম্বনে)
<svg viewBox="0 0 610 320" width="520" class="anim">
<line x1="60" y1="230" x2="592" y2="230" class="axis arrow"/>
<line x1="60" y1="230" x2="60" y2="25" class="axis arrow"/>
<text x="34" y="40" class="bn" text-anchor="middle">বেগ</text>
<text x="582" y="252" class="bn" text-anchor="middle">সময়</text>
<line x1="60" y1="230" x2="134" y2="181" pathLength="1" class="draw thick sC s1"/>
<line x1="134" y1="181" x2="134" y2="230" class="dash thin s1"/>
<text x="84" y="196" class="num b big s1" text-anchor="middle">A</text>
<rect x="62" y="262" width="70" height="50" rx="6" class="fillC sC s1"/>
<text x="97.0" y="282" class="bn small s1" text-anchor="middle">ধনাত্মক</text>
<text x="97.0" y="301" class="bn small s1" text-anchor="middle">ত্বরণ</text>
<line x1="134" y1="181" x2="286" y2="181" pathLength="1" class="draw thick sA s2"/>
<line x1="286" y1="181" x2="286" y2="230" class="dash thin s2"/>
<text x="210" y="170" class="num b big s2" text-anchor="middle">B</text>
<rect x="136" y="262" width="148" height="50" rx="6" class="fillA sA s2"/>
<text x="210.0" y="282" class="bn small s2" text-anchor="middle">ত্বরণ নেই</text>
<text x="210.0" y="301" class="bn small s2" text-anchor="middle">(সমবেগ)</text>
<line x1="286" y1="181" x2="416" y2="63" pathLength="1" class="draw thick sC s3"/>
<line x1="416" y1="63" x2="416" y2="230" class="dash thin s3"/>
<text x="336" y="116" class="num b big s3" text-anchor="middle">C</text>
<rect x="288" y="262" width="126" height="50" rx="6" class="fillC sC s3"/>
<text x="351.0" y="282" class="bn small s3" text-anchor="middle">ধনাত্মক</text>
<text x="351.0" y="301" class="bn small s3" text-anchor="middle">ত্বরণ</text>
<line x1="416" y1="63" x2="556" y2="144" pathLength="1" class="draw thick sR s4"/>
<line x1="556" y1="144" x2="556" y2="230" class="dash thin s4"/>
<text x="500" y="92" class="num b big s4" text-anchor="middle">D</text>
<rect x="418" y="262" width="136" height="50" rx="6" class="fillR sR s4"/>
<text x="486.0" y="282" class="bn small s4" text-anchor="middle">ঋণাত্মক ত্বরণ</text>
<text x="486.0" y="301" class="bn small s4" text-anchor="middle">বা মন্দন</text>
</svg>
:::

| অংশ | রেখা | বেগ | ত্বরণ |
|---|---|---|---|
| A | উপরে উঠছে | বাড়ছে | ধনাত্মক ত্বরণ আছে |
| B | সময় অক্ষের সমান্তরাল | একই | ত্বরণ নেই |
| C | আরও খাড়াভাবে উঠছে | বাড়ছে | ধনাত্মক ত্বরণ আছে |
| D | নিচে নামছে | কমছে | মন্দন বা ঋণাত্মক ত্বরণ আছে |

**উত্তর:** A ও C অংশে ধনাত্মক ত্বরণ, B অংশে ত্বরণ নেই, D অংশে মন্দন।
:::
:::

লক্ষ করো, C অংশের রেখা A-এর চেয়ে বেশি খাড়া। অর্থাৎ সেখানে একই সময়ে বেগ বেশি বাড়ছে, তাই C অংশে ত্বরণও বেশি।

### ত্বরণের সমীকরণ

::: formula ত্বরণ নির্ণয়ের সূত্র (সমত্বরণের জন্য)
$$\text{ত্বরণ}=\frac{\text{শেষ বেগ}-\text{আদি বেগ}}{\text{অতিক্রান্ত সময়}}\qquad\Rightarrow\qquad a=\frac{v-u}{t}$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $u$ | আদি বেগ (সময় গণনার শুরুতে) | $\mathrm{m\,s^{-1}}$ |
| $v$ | শেষ বেগ ($t$ সময় পরে) | $\mathrm{m\,s^{-1}}$ |
| $t$ | অতিক্রান্ত সময় | $\mathrm{s}$ |
| $a$ | ত্বরণ | $\mathrm{m\,s^{-2}}$ |
:::

**মাত্রা ও একক কোথা থেকে এল:** বেগের মাত্রা $\mathrm{LT^{-1}}$, আর ত্বরণ হলো বেগ ভাগ সময়।

$$[a]=\frac{\mathrm{LT^{-1}}}{\mathrm{T}}=\mathrm{LT^{-2}}\qquad \text{একক: }\frac{\mathrm{m\,s^{-1}}}{\mathrm{s}}=\mathrm{m\,s^{-2}}$$

$\mathrm{m\,s^{-2}}$ আর $\mathrm{m/s^2}$ একই একক, শুধু লেখার ধরন আলাদা। $a=2\,\mathrm{m\,s^{-2}}$ কথাটির মানে: প্রতি সেকেন্ডে বেগ $2\,\mathrm{m\,s^{-1}}$ করে বাড়ছে।

**সমীকরণটি ঘুরিয়ে লিখলে:**

$$\begin{aligned}
a&=\frac{v-u}{t}\\
at&=v-u\\
v&=u+at
\end{aligned}$$

::: formula গতির প্রথম সমীকরণ
$$v=u+at$$
স্থির অবস্থা থেকে শুরু করলে $u=0$, তখন
$$v=at$$
:::

কথায় বললে: **শেষ বেগ = শুরুর বেগ + যতটুকু বেগ বাড়ল**। নিচের ছবিতে $v$-এর উচ্চতা ঠিক এই দুই টুকরো দিয়ে তৈরি।

::: fig চিত্র: সমত্বরণে বেগ বাড়ে সরলরেখায় (পাঠ্যবইয়ের চিত্র ২.০৭ অবলম্বনে)
<svg viewBox="0 0 560 275" width="480" class="anim">
<line x1="60" y1="230" x2="505" y2="230" class="axis arrow"/>
<line x1="60" y1="230" x2="60" y2="25" class="axis arrow"/>
<text x="34" y="40" class="bn" text-anchor="middle">বেগ</text>
<text x="490" y="254" class="bn" text-anchor="middle">সময়</text>
<line x1="60" y1="170" x2="150" y2="170" pathLength="1" class="draw thick sA s1"/>
<text x="104" y="160" class="bn small s1" text-anchor="middle">সমবেগ</text>
<line x1="150" y1="228" x2="150" y2="172" class="arrow2 sA s2"/>
<text x="138" y="206" class="lbl tA s2" text-anchor="middle">u</text>
<text x="150" y="248" class="bn small s2" text-anchor="middle">সময় শুরু</text>
<line x1="150" y1="170" x2="425" y2="49" pathLength="1" class="draw thick sC s3"/>
<text x="262" y="96" class="bn small tC s3" text-anchor="middle">সমত্বরণ</text>
<line x1="152" y1="170" x2="398" y2="170" class="arrow2 thin s4"/>
<text x="275" y="190" class="lbl s4" text-anchor="middle">t</text>
<line x1="400" y1="170" x2="400" y2="230" class="dash thin s4"/>
<text x="400" y="248" class="bn small s4" text-anchor="middle">সময় শেষ</text>
<line x1="400" y1="168" x2="400" y2="62" class="arrow2 hl s5"/>
<text x="388" y="122" class="lbl tB s5" text-anchor="end">at</text>
<text x="388" y="206" class="lbl tA s5" text-anchor="end">u</text>
<line x1="400" y1="60" x2="450" y2="60" class="dash thin s6"/>
<line x1="446" y1="228" x2="446" y2="62" class="arrow2 sD s6"/>
<text x="458" y="150" class="lbl tD s6" text-anchor="start">v = u + at</text>
</svg>
:::

::: warn ছবিটির শুরুতে বস্তুটি স্থির নয়
পাঠ্যবইয়ের চিত্র ২.০৭-এর শিরোনামে “স্থির অবস্থায় শুরু” লেখা থাকলেও আঁকা রেখায় ত্বরণ শুরুর মুহূর্তে বেগ $u$, শূন্য নয়। সত্যিই স্থির থেকে শুরু হলে ত্বরণের রেখাটি সময় অক্ষ থেকেই উঠত এবং $v=at$ হতো।
:::

### সমত্বরণ ও অসম ত্বরণ

ত্বরণ যদি সময়ের সাথে না বদলায়, তবে তা **সমত্বরণ**; বদলালে **অসম ত্বরণ**।

::: fig চিত্র: সমান সময়ে বেগ সমান বাড়লে রেখা সোজা, অসমান বাড়লে রেখা বাঁকা
<svg viewBox="0 0 560 258" width="520" class="anim">
<text x="140" y="22" class="bn b s1" text-anchor="middle">সমত্বরণ</text>
<line x1="50" y1="162" x2="235" y2="162" class="grid"/>
<line x1="50" y1="114" x2="235" y2="114" class="grid"/>
<line x1="50" y1="66" x2="235" y2="66" class="grid"/>
<line x1="50" y1="210" x2="255" y2="210" class="axis arrow"/>
<line x1="50" y1="210" x2="50" y2="38" class="axis arrow"/>
<text x="42" y="167" class="num small" text-anchor="end">6</text>
<text x="42" y="119" class="num small" text-anchor="end">12</text>
<text x="42" y="71" class="num small" text-anchor="end">18</text>
<text x="50" y="228" class="num small" text-anchor="middle">0</text>
<text x="106" y="228" class="num small" text-anchor="middle">2</text>
<text x="162" y="228" class="num small" text-anchor="middle">4</text>
<text x="218" y="228" class="num small" text-anchor="middle">6</text>
<path d="M50 210 L218 66" pathLength="1" class="draw thick sC s1"/>
<circle cx="50" cy="210" r="3.5" class="dot s1"/>
<circle cx="106" cy="162" r="3.5" class="dot s1"/>
<circle cx="162" cy="114" r="3.5" class="dot s1"/>
<circle cx="218" cy="66" r="3.5" class="dot s1"/>
<path d="M50 210 H106 V162" class="dash thin s2"/>
<text x="112" y="191.0" class="num small tB s2" text-anchor="start">+6</text>
<path d="M106 162 H162 V114" class="dash thin s2"/>
<text x="168" y="143.0" class="num small tB s2" text-anchor="start">+6</text>
<path d="M162 114 H218 V66" class="dash thin s2"/>
<text x="224" y="95.0" class="num small tB s2" text-anchor="start">+6</text>
<text x="145" y="248" class="bn small" text-anchor="middle">সময় (s)</text>
<text x="56" y="34" class="bn small" text-anchor="start">বেগ (m/s)</text>
<text x="420" y="22" class="bn b s3" text-anchor="middle">অসম ত্বরণ</text>
<line x1="330" y1="162" x2="515" y2="162" class="grid"/>
<line x1="330" y1="114" x2="515" y2="114" class="grid"/>
<line x1="330" y1="66" x2="515" y2="66" class="grid"/>
<line x1="330" y1="210" x2="535" y2="210" class="axis arrow"/>
<line x1="330" y1="210" x2="330" y2="38" class="axis arrow"/>
<text x="322" y="167" class="num small" text-anchor="end">6</text>
<text x="322" y="119" class="num small" text-anchor="end">12</text>
<text x="322" y="71" class="num small" text-anchor="end">18</text>
<text x="330" y="228" class="num small" text-anchor="middle">0</text>
<text x="386" y="228" class="num small" text-anchor="middle">2</text>
<text x="442" y="228" class="num small" text-anchor="middle">4</text>
<text x="498" y="228" class="num small" text-anchor="middle">6</text>
<path d="M330 210 Q414 198 498 114" pathLength="1" class="draw thick sB s3"/>
<circle cx="330" cy="210" r="3.5" class="dot s3"/>
<circle cx="386" cy="194" r="3.5" class="dot s3"/>
<circle cx="442" cy="162" r="3.5" class="dot s3"/>
<circle cx="498" cy="114" r="3.5" class="dot s3"/>
<path d="M330 210 H386 V194" class="dash thin s4"/>
<text x="392" y="207.0" class="num small tB s4" text-anchor="start">+2</text>
<path d="M386 194 H442 V162" class="dash thin s4"/>
<text x="448" y="183.0" class="num small tB s4" text-anchor="start">+4</text>
<path d="M442 162 H498 V114" class="dash thin s4"/>
<text x="504" y="143.0" class="num small tB s4" text-anchor="start">+6</text>
<text x="425" y="248" class="bn small" text-anchor="middle">সময় (s)</text>
<text x="336" y="34" class="bn small" text-anchor="start">বেগ (m/s)</text>
</svg>
:::

বাঁ দিকের বস্তুর বেগ প্রতি $2\,\mathrm{s}$-এ $6\,\mathrm{m/s}$ করে বাড়ছে, তাই ত্বরণ সব সময় $3\,\mathrm{m/s^2}$। ডান দিকের বস্তুর বেগ একই সময়ে বাড়ছে $2$, $4$, $6\,\mathrm{m/s}$ করে। তাই তার ত্বরণ একেক সময়ে একেক রকম।

::: compare সমত্বরণ বনাম অসম ত্বরণ
| বৈশিষ্ট্য | সমত্বরণ | অসম ত্বরণ |
|---|---|---|
| ত্বরণের মান | সময়ের সাথে একই থাকে | সময়ের সাথে বদলায় |
| সমান সময়ে বেগের পরিবর্তন | সমান | অসমান |
| বেগ–সময় রেখা | হেলানো সরলরেখা | বক্ররেখা |
| $a=\dfrac{v-u}{t}$ | প্রতি মুহূর্তের ত্বরণ দেয় | প্রতি মুহূর্তের ত্বরণ দেয় না |
| গতির সমীকরণ | সরাসরি খাটে | সরাসরি খাটে না |
| উদাহরণ | মুক্তভাবে পড়ন্ত বস্তু | গাড়ি, ট্রেন, সাইকেলের গতি |
:::

**বাস্তব গাড়ির ত্বরণ:** রাস্তায় চলা গাড়ি, ট্রেন বা সাইকেলের ত্বরণ প্রায় সব সময়ই অসম। একটি গাড়ির গোটা যাত্রা দেখো।

::: fig চিত্র: একটি গাড়ির পুরো যাত্রা: উপরে গাড়ি, মাঝে বেগের লেখ, নিচে ত্বরণের অবস্থা
<svg viewBox="0 0 625 326" width="447" class="anim">
<line x1="20" y1="72" x2="570" y2="72" class="thick"/>
<line x1="60" y1="232" x2="612" y2="232" class="axis arrow"/>
<line x1="60" y1="232" x2="60" y2="98" class="axis arrow"/>
<text x="34" y="112" class="bn" text-anchor="middle">বেগ</text>
<text x="596" y="222" class="bn small" text-anchor="middle">সময়</text>
<g class="s1"><path d="M68.0 66 v-10 q0 -4 5 -4 h6 l8 -11 h16 l9 11 h5 q5 0 5 5 v9 z" style="fill:#5b9bd5;stroke:#2b4a6b"/><path d="M83.0 52 l6 -8 h12 l6 8 z" class="fillW thin"/><circle cx="81.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/><circle cx="110.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/></g>
<path d="M60 232 H130" pathLength="1" class="draw thick sB s1"/>
<line x1="130" y1="125" x2="130" y2="232" class="dash thin s1"/>
<rect x="62" y="246" width="66" height="72" rx="6" class="fillGray s1"/>
<text x="95.0" y="266" class="bn small b s1" text-anchor="middle">স্থির</text>
<text x="95.0" y="287" class="num small s1" text-anchor="middle">v = 0</text>
<text x="95.0" y="308" class="num small s1" text-anchor="middle">a = 0</text>
<g class="s2"><path d="M146.0 66 v-10 q0 -4 5 -4 h6 l8 -11 h16 l9 11 h5 q5 0 5 5 v9 z" style="fill:#5b9bd5;stroke:#2b4a6b"/><path d="M161.0 52 l6 -8 h12 l6 8 z" class="fillW thin"/><circle cx="159.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/><circle cx="188.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/></g>
<line x1="204.0" y1="54" x2="238.0" y2="54" class="arrow hl thick s2"/>
<path d="M130 232 C185 232 195 130 250 130" pathLength="1" class="draw thick sB s2"/>
<line x1="250" y1="125" x2="250" y2="232" class="dash thin s2"/>
<rect x="132" y="246" width="116" height="72" rx="6" class="fillC sC s2"/>
<text x="190.0" y="266" class="bn small b s2" text-anchor="middle">বেগ বাড়ছে</text>
<text x="190.0" y="287" class="bn small s2" text-anchor="middle">ত্বরণ</text>
<text x="190.0" y="308" class="num small s2" text-anchor="middle">a > 0</text>
<g class="s3"><path d="M257.0 66 v-10 q0 -4 5 -4 h6 l8 -11 h16 l9 11 h5 q5 0 5 5 v9 z" style="fill:#5b9bd5;stroke:#2b4a6b"/><path d="M272.0 52 l6 -8 h12 l6 8 z" class="fillW thin"/><circle cx="270.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/><circle cx="299.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/></g>
<line x1="315.0" y1="54" x2="367.0" y2="54" class="arrow hl thick s3"/>
<path d="M250 130 H370" pathLength="1" class="draw thick sB s3"/>
<line x1="370" y1="125" x2="370" y2="232" class="dash thin s3"/>
<rect x="252" y="246" width="116" height="72" rx="6" class="fillA sA s3"/>
<text x="310.0" y="266" class="bn small b s3" text-anchor="middle">সমবেগ</text>
<text x="310.0" y="287" class="bn small s3" text-anchor="middle">পূর্ণ বেগ</text>
<text x="310.0" y="308" class="num small s3" text-anchor="middle">a = 0</text>
<g class="s4"><path d="M390.0 66 v-10 q0 -4 5 -4 h6 l8 -11 h16 l9 11 h5 q5 0 5 5 v9 z" style="fill:#5b9bd5;stroke:#2b4a6b"/><path d="M405.0 52 l6 -8 h12 l6 8 z" class="fillW thin"/><circle cx="403.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/><circle cx="432.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/></g>
<line x1="448.0" y1="54" x2="474.0" y2="54" class="arrow hl thick s4"/>
<path d="M370 130 C425 130 435 232 490 232" pathLength="1" class="draw thick sB s4"/>
<line x1="490" y1="125" x2="490" y2="232" class="dash thin s4"/>
<rect x="372" y="246" width="116" height="72" rx="6" class="fillR sR s4"/>
<text x="430.0" y="266" class="bn small b s4" text-anchor="middle">বেগ কমছে</text>
<text x="430.0" y="287" class="bn small s4" text-anchor="middle">মন্দন</text>
<text x="430.0" y="308" class="num small s4" text-anchor="middle">a < 0</text>
<g class="s5"><path d="M499.0 66 v-10 q0 -4 5 -4 h6 l8 -11 h16 l9 11 h5 q5 0 5 5 v9 z" style="fill:#5b9bd5;stroke:#2b4a6b"/><path d="M514.0 52 l6 -8 h12 l6 8 z" class="fillW thin"/><circle cx="512.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/><circle cx="541.0" cy="67" r="5.5" style="fill:#444;stroke:#222"/></g>
<path d="M490 232 H556" pathLength="1" class="draw thick sB s5"/>
<line x1="562" y1="125" x2="562" y2="232" class="dash thin s5"/>
<rect x="492" y="246" width="68" height="72" rx="6" class="fillGray s5"/>
<text x="526.0" y="266" class="bn small b s5" text-anchor="middle">থেমেছে</text>
<text x="526.0" y="287" class="num small s5" text-anchor="middle">v = 0</text>
<text x="526.0" y="308" class="num small s5" text-anchor="middle">a = 0</text>
</svg>
:::

::: steps গাড়ির যাত্রায় ত্বরণের ধাপ
1. **শুরু:** গাড়ি স্থির। বেগ শূন্য, ত্বরণও শূন্য।
2. **বেগ বাড়ানো:** ত্বরণ শূন্য থেকে ধীরে ধীরে বেড়ে একটি মানে পৌঁছায়, গাড়ি দ্রুততর হয়।
3. **পূর্ণ বেগ:** বেগ আর বাড়ে না, তাই ত্বরণ আবার শূন্য, যদিও গাড়ি তখন সবচেয়ে জোরে চলছে।
4. **বেগ কমানো:** ব্রেক কষলে বেগ কমে, অর্থাৎ মন্দন হয়।
5. **থামা:** পুরোপুরি থেমে গেলে বেগ ও ত্বরণ দুটিই শূন্য।
:::

::: compare বেগ বনাম ত্বরণ
| বৈশিষ্ট্য | বেগ | ত্বরণ |
|---|---|---|
| কী বোঝায় | সময়ের সাথে সরণের পরিবর্তনের হার | সময়ের সাথে বেগের পরিবর্তনের হার |
| মাত্রা | $\mathrm{LT^{-1}}$ | $\mathrm{LT^{-2}}$ |
| একক | $\mathrm{m\,s^{-1}}$ | $\mathrm{m\,s^{-2}}$ |
| সমবেগে চললে | মান ও দিক দুটিই একই থাকে | শূন্য |
| রাশির ধরন | ভেক্টর | ভেক্টর |
| শূন্য হওয়ার অর্থ | বস্তু ঐ মুহূর্তে থেমে আছে | বেগ বদলাচ্ছে না |
:::

::: warn বেশি বেগ মানে বেশি ত্বরণ নয়
সোজা পথে $300\,\mathrm{km/hour}$ সমবেগে চলা উড়োজাহাজের ত্বরণ শূন্য। আর এইমাত্র চলতে শুরু করা রিকশার বেগ কম হলেও ত্বরণ আছে।
:::

### সমত্বরণের পরিচিত উদাহরণ: $g$

হাত থেকে কোনো বস্তু ছেড়ে দিলে পৃথিবীর আকর্ষণে তার বেগ সমান হারে বাড়ে। এই ত্বরণের নাম **মাধ্যাকর্ষণজনিত ত্বরণ**, প্রতীক $g$।

::: formula মুক্তভাবে পড়ন্ত বস্তুর বেগ
পৃথিবীপৃষ্ঠের কাছাকাছি $g=9.8\,\mathrm{m/s^2}$। স্থির অবস্থা থেকে মুক্তভাবে পড়তে দিলে $t$ সময় পরে
$$v=gt$$
:::

::: fig চিত্র: ছেড়ে দেওয়া বস্তুর বেগ প্রতি সেকেন্ডে $9.8\,\mathrm{m/s}$ করে বাড়ে (বাঁ দিকের সংখ্যা = কতটা নিচে নেমেছে)
<svg viewBox="0 0 390 325" width="330" class="anim">
<line x1="70" y1="28" x2="70" y2="262" class="thin"/>
<line x1="40" y1="28" x2="150" y2="28" class="thick"/>
<circle cx="110" cy="40" r="8" class="fillGold s1"/>
<text x="165" y="45" class="num s1" text-anchor="start">t = 0 s</text>
<text x="235" y="45" class="num tB s1" text-anchor="start">v = 0 m/s</text>
<circle cx="110" cy="62" r="8" class="fillGold s2"/>
<line x1="130" y1="62" x2="130" y2="86" class="arrow hl thick s2"/>
<text x="165" y="67" class="num s2" text-anchor="start">t = 1 s</text>
<text x="235" y="67" class="num tB s2" text-anchor="start">v = 9.8 m/s</text>
<line x1="66" y1="62" x2="74" y2="62" class="s2"/>
<text x="60" y="67" class="num small s2" text-anchor="end">4.9 m</text>
<circle cx="110" cy="128" r="8" class="fillGold s3"/>
<line x1="130" y1="128" x2="130" y2="176" class="arrow hl thick s3"/>
<text x="165" y="133" class="num s3" text-anchor="start">t = 2 s</text>
<text x="235" y="133" class="num tB s3" text-anchor="start">v = 19.6 m/s</text>
<line x1="66" y1="128" x2="74" y2="128" class="s3"/>
<text x="60" y="133" class="num small s3" text-anchor="end">19.6 m</text>
<circle cx="110" cy="238" r="8" class="fillGold s4"/>
<line x1="130" y1="238" x2="130" y2="310" class="arrow hl thick s4"/>
<text x="165" y="243" class="num s4" text-anchor="start">t = 3 s</text>
<text x="235" y="243" class="num tB s4" text-anchor="start">v = 29.4 m/s</text>
<line x1="66" y1="238" x2="74" y2="238" class="s4"/>
<text x="60" y="243" class="num small s4" text-anchor="end">44.1 m</text>
</svg>
:::

এটি আসলে $v=at$ সমীকরণই, শুধু $a$-এর জায়গায় $g$ বসেছে। পড়ন্ত বস্তুর সূত্রগুলো পরের অংশে বিস্তারিত আছে।
