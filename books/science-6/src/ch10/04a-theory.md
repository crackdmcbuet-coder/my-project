## ১০.৪ ত্বরণ, মন্দন ও অতিরিক্ত গতির ঝুঁকি

বেগ কী, তা তুমি জেনেছ। কিন্তু রাস্তায় কোনো গাড়ির বেগ সব সময় একই থাকে না। কখনো বাড়ে, কখনো কমে। বেগ কত তাড়াতাড়ি বাড়ছে বা কমছে, এবার সেটাই মাপতে শিখব। শেষে দেখব, অতিরিক্ত গতি কেন বিপদ ডেকে আনে।

### ত্বরণ: বেগ যখন বাড়ে (পাঠ-১১)

::: concept সাইকেলে জোরে প্যাডেল দেওয়া
তুমি আস্তে আস্তে সাইকেল চালাচ্ছ। হঠাৎ জোরে প্যাডেল দিতে শুরু করলে। এক সেকেন্ড পরে সাইকেল আগের চেয়ে একটু দ্রুত চলছে, দুই সেকেন্ড পরে আরও দ্রুত। এই যে প্রতি সেকেন্ডে বেগ একটু একটু করে বাড়ছে, এরই হিসাব হলো **ত্বরণ**।
:::

পাঠ্যবইয়ের মোটরসাইকেলটির কথা ভাবো। সেটি $20$ মিটার/সেকেন্ড বেগে চলছিল। চালক অ্যাকসিলারেটর চাপলেন। অ্যাকসিলারেটর হলো গাড়ির বেগ বাড়ানোর ব্যবস্থা। এরপর প্রতি সেকেন্ডে বেগ $5$ মিটার/সেকেন্ড করে বাড়তে লাগল।

| সময় (সেকেন্ড) | হিসাব | বেগ (মিটার/সেকেন্ড) |
|---|---|---|
| $0$ (শুরুতে) | আদি বেগ | $20$ |
| $1$ | $20+5$ | $25$ |
| $2$ | $25+5$ | $30$ |
| $3$ | $30+5$ | $35$ |
| $4$ | $35+5$ | $40$ |
| $5$ | $40+5$ | $45$ |

::: cards হিসাবের চারটি শব্দ
- **আদি বেগ**
  হিসাব শুরুর সময়ের বেগ। একে প্রাথমিক বেগও বলে। এখানে $20$ মিটার/সেকেন্ড।
- **শেষ বেগ**
  হিসাব শেষের সময়ের বেগ। এখানে $45$ মিটার/সেকেন্ড।
- **বেগের মোট বৃদ্ধি**
  শেষ বেগ থেকে আদি বেগ বিয়োগ করলে যা পাওয়া যায়। এখানে $25$ মিটার/সেকেন্ড।
- **মোট সময়**
  বেগ বাড়তে যত সময় লেগেছে। এখানে $5$ সেকেন্ড।
:::

::: fig চিত্র: মোটরসাইকেলের ত্বরণ — প্রতি সেকেন্ডে বেগের তীর $5$ মিটার/সেকেন্ড করে লম্বা হচ্ছে
<svg viewBox="0 0 550 424" width="520" class="anim">
<text x="48" y="20" class="bn b" text-anchor="middle">সময়</text>
<text x="300" y="20" class="bn b" text-anchor="middle">বেগের তীর (একক: মিটার/সেকেন্ড)</text>
<text x="518" y="20" class="bn b" text-anchor="middle">বেড়েছে</text>
<line x1="14" y1="86" x2="535" y2="86" class="thin sG"/>
<text x="48" y="68" class="num s1" text-anchor="middle">0 সেকেন্ড</text>
<g transform="translate(92,44) scale(1)" class="s1">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="64" x2="281" y2="64" style="stroke-width:9" class="sA s1"/>
<path d="M281 54 l16 10 l-16 10 z" style="fill:#1b6ca8;stroke:none" class="s1"/>
<text x="305" y="69" class="num b s1" text-anchor="start">20</text>
<line x1="14" y1="148" x2="535" y2="148" class="thin sG"/>
<text x="48" y="130" class="num s2" text-anchor="middle">1 সেকেন্ড</text>
<g transform="translate(92,106) scale(1)" class="s2">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="126" x2="297" y2="126" style="stroke-width:9" class="sA s2"/>
<line x1="297" y1="126" x2="314" y2="126" style="stroke-width:9" class="sB s2"/>
<path d="M314 116 l16 10 l-16 10 z" style="fill:#c2410c;stroke:none" class="s2"/>
<text x="338" y="131" class="num b s2" text-anchor="start">25</text>
<text x="522" y="131" class="num b tB s2" text-anchor="middle">+5</text>
<line x1="14" y1="210" x2="535" y2="210" class="thin sG"/>
<text x="48" y="192" class="num s3" text-anchor="middle">2 সেকেন্ড</text>
<g transform="translate(92,168) scale(1)" class="s3">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="188" x2="297" y2="188" style="stroke-width:9" class="sA s3"/>
<line x1="297" y1="188" x2="347" y2="188" style="stroke-width:9" class="sB s3"/>
<path d="M347 178 l16 10 l-16 10 z" style="fill:#c2410c;stroke:none" class="s3"/>
<text x="371" y="193" class="num b s3" text-anchor="start">30</text>
<text x="522" y="193" class="num b tB s3" text-anchor="middle">+5</text>
<line x1="14" y1="272" x2="535" y2="272" class="thin sG"/>
<text x="48" y="254" class="num s4" text-anchor="middle">3 সেকেন্ড</text>
<g transform="translate(92,230) scale(1)" class="s4">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="250" x2="297" y2="250" style="stroke-width:9" class="sA s4"/>
<line x1="297" y1="250" x2="380" y2="250" style="stroke-width:9" class="sB s4"/>
<path d="M380 240 l16 10 l-16 10 z" style="fill:#c2410c;stroke:none" class="s4"/>
<text x="404" y="255" class="num b s4" text-anchor="start">35</text>
<text x="522" y="255" class="num b tB s4" text-anchor="middle">+5</text>
<line x1="14" y1="334" x2="535" y2="334" class="thin sG"/>
<text x="48" y="316" class="num s5" text-anchor="middle">4 সেকেন্ড</text>
<g transform="translate(92,292) scale(1)" class="s5">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="312" x2="297" y2="312" style="stroke-width:9" class="sA s5"/>
<line x1="297" y1="312" x2="413" y2="312" style="stroke-width:9" class="sB s5"/>
<path d="M413 302 l16 10 l-16 10 z" style="fill:#c2410c;stroke:none" class="s5"/>
<text x="437" y="317" class="num b s5" text-anchor="start">40</text>
<text x="522" y="317" class="num b tB s5" text-anchor="middle">+5</text>
<line x1="14" y1="396" x2="535" y2="396" class="thin sG"/>
<text x="48" y="378" class="num s6" text-anchor="middle">5 সেকেন্ড</text>
<g transform="translate(92,354) scale(1)" class="s6">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="374" x2="297" y2="374" style="stroke-width:9" class="sA s6"/>
<line x1="297" y1="374" x2="446" y2="374" style="stroke-width:9" class="sB s6"/>
<path d="M446 364 l16 10 l-16 10 z" style="fill:#c2410c;stroke:none" class="s6"/>
<text x="470" y="379" class="num b s6" text-anchor="start">45</text>
<text x="522" y="379" class="num b tB s6" text-anchor="middle">+5</text>
<rect x="150" y="402" width="16" height="10" class="fillA sA"/>
<text x="174" y="412" class="num" text-anchor="start">আদি বেগ 20</text>
<rect x="300" y="402" width="16" height="10" class="fillB sB"/>
<text x="324" y="412" class="bn" text-anchor="start">বেড়ে যাওয়া বেগ</text>
</svg>
:::

::: formula ত্বরণ (acceleration)
সময়ের সাথে বেগ বৃদ্ধির হারকে **ত্বরণ** বলে। অর্থাৎ প্রতি একক সময়ে বেগ যতটুকু বাড়ে, সেটাই ত্বরণ।

$$\text{ত্বরণ}=\frac{\text{বেগের মোট বৃদ্ধি}}{\text{মোট সময়}}=\frac{\text{শেষ বেগ}-\text{আদি বেগ}}{\text{মোট সময়}}$$

| রাশি | অর্থ | একক |
|---|---|---|
| আদি বেগ | শুরুর বেগ | মিটার/সেকেন্ড |
| শেষ বেগ | শেষের বেগ | মিটার/সেকেন্ড |
| মোট সময় | বেগ বদলাতে লাগা সময় | সেকেন্ড |
| ত্বরণ | প্রতি সেকেন্ডে বেগের বৃদ্ধি | মিটার/সেকেন্ড$^2$ |
:::

::: concept এককে “সেকেন্ড” দুবার কেন?
মোটরসাইকেলটির বেগ বাড়ে “প্রতি সেকেন্ডে $5$ মিটার/সেকেন্ড”। কথাটিতে “সেকেন্ড” দুবার আছে। প্রথমটি বলে, কত সময়ে বেগ বাড়ল। দ্বিতীয়টি বেগের নিজের এককের অংশ।

বেগের একক মিটার/সেকেন্ড। তাকে আবার সেকেন্ড দিয়ে ভাগ করলে হয় মিটার/সেকেন্ড$^2$। পড়তে হয় “মিটার প্রতি সেকেন্ড বর্গ”। সংক্ষেপে লেখা হয় মি/সে$^2$।
:::

::: example পাঠ্যবইয়ের উদাহরণ (পৃষ্ঠা ৮৯-৯০)
একটি মোটরসাইকেলের আদি বেগ $20$ মিটার/সেকেন্ড। $5$ সেকেন্ড পরে তার বেগ হলো $45$ মিটার/সেকেন্ড। ত্বরণ কত?

::: sol
**দেওয়া আছে:** আদি বেগ $=20$ মি/সে, শেষ বেগ $=45$ মি/সে, মোট সময় $=5$ সে

**সূত্র:** ত্বরণ $=\dfrac{\text{বেগের মোট বৃদ্ধি}}{\text{মোট সময়}}$

**হিসাব:**

$$\begin{aligned}
\text{বেগের মোট বৃদ্ধি} &= 45-20 = 25 \text{ মি/সে} \\
\text{ত্বরণ} &= \frac{25 \text{ মি/সে}}{5 \text{ সে}} = 5 \text{ মি/সে}^2
\end{aligned}$$

**উত্তর:** ত্বরণ $5$ মিটার/সেকেন্ড$^2$
:::
:::

::: fig চিত্র: আদি বেগ, বেগের বৃদ্ধি ও শেষ বেগ (বেগের একক মিটার/সেকেন্ড)
<svg viewBox="0 0 510 214" width="480" class="anim">
<rect x="30" y="70" width="200" height="40" class="fillA sA s1"/>
<text x="130" y="95" class="num b s1" text-anchor="middle">আদি বেগ 20</text>
<rect x="230" y="70" width="50" height="40" class="fillB sB s2"/>
<text x="255" y="95" class="num b tB s2" text-anchor="middle">+5</text>
<text x="255" y="62" class="num s2" text-anchor="middle">1 সে.</text>
<rect x="280" y="70" width="50" height="40" class="fillB sB s3"/>
<text x="305" y="95" class="num b tB s3" text-anchor="middle">+5</text>
<text x="305" y="62" class="num s3" text-anchor="middle">2 সে.</text>
<rect x="330" y="70" width="50" height="40" class="fillB sB s4"/>
<text x="355" y="95" class="num b tB s4" text-anchor="middle">+5</text>
<text x="355" y="62" class="num s4" text-anchor="middle">3 সে.</text>
<rect x="380" y="70" width="50" height="40" class="fillB sB s5"/>
<text x="405" y="95" class="num b tB s5" text-anchor="middle">+5</text>
<text x="405" y="62" class="num s5" text-anchor="middle">4 সে.</text>
<rect x="430" y="70" width="50" height="40" class="fillB sB s6"/>
<text x="455" y="95" class="num b tB s6" text-anchor="middle">+5</text>
<text x="455" y="62" class="num s6" text-anchor="middle">5 সে.</text>
<path d="M230 118 v8 h250 v-8" class="sB s7"/>
<text x="355" y="146" class="num b tB s7" text-anchor="middle">বেগের মোট বৃদ্ধি 45 − 20 = 25</text>
<path d="M30 42 v-8 h450 v8" class="sC s7"/>
<text x="255" y="26" class="num b tC s7" text-anchor="middle">শেষ বেগ 45</text>
<rect x="70" y="168" width="370" height="38" rx="8" class="fillC sC s8"/>
<text x="255" y="192" class="num b s8" text-anchor="middle">25 কে 5 সেকেন্ডে ভাগ → প্রতি সেকেন্ডে 5</text>
</svg>
:::

::: steps ত্বরণ বের করার ধাপ
1. **বেগ দুটি লেখো:** কোনটি আদি বেগ আর কোনটি শেষ বেগ, আগে ঠিক করো।
2. **বিয়োগ করো:** শেষ বেগ থেকে আদি বেগ বাদ দাও। পেলে বেগের মোট বৃদ্ধি।
3. **ভাগ করো:** বৃদ্ধিকে মোট সময় দিয়ে ভাগ করো।
4. **একক বসাও:** মিটার/সেকেন্ড$^2$ লেখো।
:::

::: example নিজেদের উদাহরণ ১: বাসের ত্বরণ
একটি বাসের বেগ $4$ সেকেন্ডে $10$ মিটার/সেকেন্ড থেকে বেড়ে $22$ মিটার/সেকেন্ড হলো। বাসটির ত্বরণ কত?

::: sol
**দেওয়া আছে:** আদি বেগ $=10$ মি/সে, শেষ বেগ $=22$ মি/সে, মোট সময় $=4$ সে

**সূত্র:** ত্বরণ $=\dfrac{\text{শেষ বেগ}-\text{আদি বেগ}}{\text{মোট সময়}}$

**হিসাব:**

$$\begin{aligned}
\text{ত্বরণ} &= \frac{22-10}{4} \\
&= \frac{12}{4} = 3 \text{ মি/সে}^2
\end{aligned}$$

**উত্তর:** বাসটির ত্বরণ $3$ মিটার/সেকেন্ড$^2$
:::
:::

::: example নিজেদের উদাহরণ ২: থামা অবস্থা থেকে শুরু
একটি সাইকেল থেমে ছিল। চলতে শুরু করে $3$ সেকেন্ডে তার বেগ হলো $6$ মিটার/সেকেন্ড। ত্বরণ কত?

::: sol
**দেওয়া আছে:** সাইকেলটি থেমে ছিল, তাই আদি বেগ $=0$ মি/সে; শেষ বেগ $=6$ মি/সে; মোট সময় $=3$ সে

**সূত্র:** ত্বরণ $=\dfrac{\text{শেষ বেগ}-\text{আদি বেগ}}{\text{মোট সময়}}$

**হিসাব:** ত্বরণ $=\dfrac{6-0}{3}=2$ মি/সে$^2$

**উত্তর:** সাইকেলটির ত্বরণ $2$ মিটার/সেকেন্ড$^2$
:::
:::

::: warn বেগ বেশি মানেই ত্বরণ বেশি নয়
একটি গাড়ি সোজা পথে সব সময় $30$ মিটার/সেকেন্ড বেগে চলছে। তার বেগ অনেক, কিন্তু বেগ বাড়ছে না। তাই তার ত্বরণ শূন্য। ত্বরণ বলে বেগ **কত তাড়াতাড়ি বাড়ছে**, বেগ কত তা নয়।
:::

### মন্দন: বেগ যখন কমে (পাঠ-১১)

::: concept ব্রেক চাপলে কী হয়
সাইকেল চালিয়ে বাড়ির কাছে এসে তুমি ব্রেক চাপলে। সাইকেল ধীরে ধীরে আস্তে হয়ে থেমে গেল। এখানেও বেগ বদলেছে, তবে উল্টো দিকে: বাড়েনি, কমেছে। প্রতি সেকেন্ডে বেগ কমার এই হিসাব হলো **মন্দন**।
:::

মোটরসাইকেলের চালক অ্যাকসিলারেটর না চেপে ব্রেকও চাপতে পারতেন। তখন মোটরসাইকেলটি ধীর হয়ে যেত। ধরো, বেগ প্রতি সেকেন্ডে $5$ মিটার/সেকেন্ড করে কমছে। তাহলে $20$ মিটার/সেকেন্ড বেগ থেকে থামতে লাগবে $20\div 5=4$ সেকেন্ড।

::: fig চিত্র: মন্দন — ব্রেক চাপার পর প্রতি সেকেন্ডে বেগের তীর $5$ মিটার/সেকেন্ড করে ছোট হচ্ছে
<svg viewBox="0 0 550 344" width="520" class="anim">
<text x="48" y="20" class="bn b" text-anchor="middle">সময়</text>
<text x="290" y="20" class="bn b" text-anchor="middle">বেগের তীর (একক: মিটার/সেকেন্ড)</text>
<line x1="14" y1="86" x2="535" y2="86" class="thin sG"/>
<text x="48" y="68" class="num s1" text-anchor="middle">0 সেকেন্ড</text>
<g transform="translate(92,44) scale(1)" class="s1">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="64" x2="365" y2="64" style="stroke-width:9" class="sA s1"/><path d="M365 54 l16 10 l-16 10 z" style="fill:#1b6ca8;stroke:none" class="s1"/>
<text x="392" y="69" class="num b s1" text-anchor="start">20</text>
<rect x="438" y="49" width="96" height="28" rx="6" class="fillR sR s1"/><text x="486" y="68" class="bn small b s1" text-anchor="middle">ব্রেক চাপা হলো</text>
<line x1="14" y1="148" x2="535" y2="148" class="thin sG"/>
<text x="48" y="130" class="num s2" text-anchor="middle">1 সেকেন্ড</text>
<g transform="translate(92,106) scale(1)" class="s2">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="126" x2="315" y2="126" style="stroke-width:9" class="sA s2"/><path d="M315 116 l16 10 l-16 10 z" style="fill:#1b6ca8;stroke:none" class="s2"/>
<text x="392" y="131" class="num b s2" text-anchor="start">15</text>
<line x1="337" y1="126" x2="381" y2="126" class="dash sR s2"/>
<text x="534" y="131" class="num tB s2" text-anchor="end">বেগ কমছে −5</text>
<line x1="14" y1="210" x2="535" y2="210" class="thin sG"/>
<text x="48" y="192" class="num s3" text-anchor="middle">2 সেকেন্ড</text>
<g transform="translate(92,168) scale(1)" class="s3">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="188" x2="265" y2="188" style="stroke-width:9" class="sA s3"/><path d="M265 178 l16 10 l-16 10 z" style="fill:#1b6ca8;stroke:none" class="s3"/>
<text x="392" y="193" class="num b s3" text-anchor="start">10</text>
<line x1="287" y1="188" x2="381" y2="188" class="dash sR s3"/>
<text x="534" y="193" class="num tB s3" text-anchor="end">বেগ কমছে −5</text>
<line x1="14" y1="272" x2="535" y2="272" class="thin sG"/>
<text x="48" y="254" class="num s4" text-anchor="middle">3 সেকেন্ড</text>
<g transform="translate(92,230) scale(1)" class="s4">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="165" y1="250" x2="215" y2="250" style="stroke-width:9" class="sA s4"/><path d="M215 240 l16 10 l-16 10 z" style="fill:#1b6ca8;stroke:none" class="s4"/>
<text x="392" y="255" class="num b s4" text-anchor="start">5</text>
<line x1="237" y1="250" x2="381" y2="250" class="dash sR s4"/>
<text x="534" y="255" class="num tB s4" text-anchor="end">বেগ কমছে −5</text>
<line x1="14" y1="334" x2="535" y2="334" class="thin sG"/>
<text x="48" y="316" class="num s5" text-anchor="middle">4 সেকেন্ড</text>
<g transform="translate(92,292) scale(1)" class="s5">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<text x="392" y="317" class="num b s5" text-anchor="start">0</text><text x="273" y="303" class="bn small b s5" text-anchor="middle">থেমে গেছে</text>
<line x1="165" y1="312" x2="381" y2="312" class="dash sR s5"/>
<text x="534" y="317" class="num tB s5" text-anchor="end">বেগ কমছে −5</text>
</svg>
:::

::: formula মন্দন (deceleration)
প্রতি সেকেন্ডে বেগ যতটুকু কমে, তাকে **মন্দন** বলে। মন্দনের আরেক নাম **ঋণাত্মক ত্বরণ**।

$$\text{মন্দন}=\frac{\text{বেগের মোট হ্রাস}}{\text{মোট সময়}}=\frac{\text{আদি বেগ}-\text{শেষ বেগ}}{\text{মোট সময়}}$$

মন্দনের এককও মিটার/সেকেন্ড$^2$।
:::

::: concept “ঋণাত্মক” কেন বলে?
বেগ কমলে শেষ বেগ আদি বেগের চেয়ে ছোট হয়। তখন ত্বরণের সূত্রে “শেষ বেগ − আদি বেগ” বসালে উত্তরে বিয়োগ চিহ্ন আসে। যেমন, $1$ সেকেন্ডে বেগ $20$ থেকে $15$ মিটার/সেকেন্ড হলে ত্বরণ $=\dfrac{15-20}{1}=-5$ মি/সে$^2$। এই বিয়োগ চিহ্ন জানিয়ে দেয়, বেগ কমছে। একই কথা বলা যায় এভাবে: মন্দন $5$ মি/সে$^2$।
:::

::: example নিজেদের উদাহরণ ৩: গাড়ির মন্দন
একটি গাড়ি $30$ মিটার/সেকেন্ড বেগে চলছিল। চালক ব্রেক চাপায় $5$ সেকেন্ডে বেগ কমে $10$ মিটার/সেকেন্ড হলো। মন্দন কত?

::: sol
**দেওয়া আছে:** আদি বেগ $=30$ মি/সে, শেষ বেগ $=10$ মি/সে, মোট সময় $=5$ সে

**সূত্র:** মন্দন $=\dfrac{\text{আদি বেগ}-\text{শেষ বেগ}}{\text{মোট সময়}}$

**হিসাব:**

$$\begin{aligned}
\text{মন্দন} &= \frac{30-10}{5} \\
&= \frac{20}{5} = 4 \text{ মি/সে}^2
\end{aligned}$$

**উত্তর:** গাড়িটির মন্দন $4$ মিটার/সেকেন্ড$^2$ (অর্থাৎ ত্বরণ $-4$ মিটার/সেকেন্ড$^2$)
:::
:::

::: warn বিয়োগ চিহ্ন দুবার নয়
“মন্দন $4$ মি/সে$^2$” আর “ত্বরণ $-4$ মি/সে$^2$” একই কথা। কিন্তু “মন্দন $-4$ মি/সে$^2$” লিখো না। “মন্দন” শব্দটিই বলে দেয় যে বেগ কমছে।
:::

### ত্বরণ ও মন্দনের তুলনা

::: fig চিত্র: ত্বরণে বেগের তীর লম্বা হয়, মন্দনে ছোট হয় (উপর থেকে নিচে সময় এগোচ্ছে)
<svg viewBox="0 0 550 296" width="520" class="anim">
<rect x="8" y="8" width="260" height="280" rx="10" class="fillW sC"/><rect x="8" y="8" width="260" height="34" rx="10" class="fillC sC"/>
<text x="138" y="31" class="bn b" text-anchor="middle">ত্বরণ</text>
<text x="138" y="64" class="bn" text-anchor="middle">অ্যাকসিলারেটর চাপলে</text>
<g transform="translate(28,86) scale(0.9)" class="s1">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="100" y1="106" x2="150" y2="106" style="stroke:#2e8b57;stroke-width:8" class="s1"/><path d="M150 97 l14 9 l-14 9 z" style="fill:#2e8b57;stroke:none" class="s1"/>
<line x1="20" y1="124" x2="256" y2="124" class="thin sG"/>
<g transform="translate(28,142) scale(0.9)" class="s2">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="100" y1="162" x2="185" y2="162" style="stroke:#2e8b57;stroke-width:8" class="s2"/><path d="M185 153 l14 9 l-14 9 z" style="fill:#2e8b57;stroke:none" class="s2"/>
<line x1="20" y1="180" x2="256" y2="180" class="thin sG"/>
<g transform="translate(28,198) scale(0.9)" class="s3">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="100" y1="218" x2="220" y2="218" style="stroke:#2e8b57;stroke-width:8" class="s3"/><path d="M220 209 l14 9 l-14 9 z" style="fill:#2e8b57;stroke:none" class="s3"/>
<line x1="20" y1="236" x2="256" y2="236" class="thin sG"/>
<text x="138" y="272" class="bn b tC" text-anchor="middle">বেগ বাড়ে</text>
<rect x="282" y="8" width="260" height="280" rx="10" class="fillW sR"/><rect x="282" y="8" width="260" height="34" rx="10" class="fillR sR"/>
<text x="412" y="31" class="bn b" text-anchor="middle">মন্দন</text>
<text x="412" y="64" class="bn" text-anchor="middle">ব্রেক চাপলে</text>
<g transform="translate(302,86) scale(0.9)" class="s4">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="374" y1="106" x2="494" y2="106" style="stroke:#d92d20;stroke-width:8" class="s4"/><path d="M494 97 l14 9 l-14 9 z" style="fill:#d92d20;stroke:none" class="s4"/>
<line x1="294" y1="124" x2="530" y2="124" class="thin sG"/>
<g transform="translate(302,142) scale(0.9)" class="s5">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="374" y1="162" x2="459" y2="162" style="stroke:#d92d20;stroke-width:8" class="s5"/><path d="M459 153 l14 9 l-14 9 z" style="fill:#d92d20;stroke:none" class="s5"/>
<line x1="294" y1="180" x2="530" y2="180" class="thin sG"/>
<g transform="translate(302,198) scale(0.9)" class="s6">
<circle cx="12" cy="32" r="9" class="fillGray"/><circle cx="50" cy="32" r="9" class="fillGray"/>
<path d="M12 32 L22 20 L40 20 L50 32 M40 20 L43 8 L38 6" class="thick"/>
<path d="M20 17 h12 l3 -4 h7 l2 8 h-10 l-3 6 h-8 z" class="fillRed"/>
<path d="M25 16 L28 -1 L40 7 M25 16 L35 20 L31 30" style="stroke:#24508f;stroke-width:3"/>
<circle cx="30" cy="-7" r="6.5" class="fillGold"/></g>
<line x1="374" y1="218" x2="424" y2="218" style="stroke:#d92d20;stroke-width:8" class="s6"/><path d="M424 209 l14 9 l-14 9 z" style="fill:#d92d20;stroke:none" class="s6"/>
<line x1="294" y1="236" x2="530" y2="236" class="thin sG"/>
<text x="412" y="272" class="bn b tR" text-anchor="middle">বেগ কমে</text>
</svg>
:::

::: compare ত্বরণ বনাম মন্দন
| বৈশিষ্ট্য | ত্বরণ | মন্দন |
|---|---|---|
| বেগের কী হয় | সময়ের সাথে বাড়ে | সময়ের সাথে কমে |
| চালক কী চাপেন | অ্যাকসিলারেটর | ব্রেক |
| কোন বেগটি বড় | শেষ বেগ | আদি বেগ |
| হিসাব | (শেষ বেগ − আদি বেগ) ÷ সময় | (আদি বেগ − শেষ বেগ) ÷ সময় |
| ত্বরণের চিহ্ন | ধনাত্মক ($+$) | ঋণাত্মক ($-$) |
| একক | মিটার/সেকেন্ড$^2$ | মিটার/সেকেন্ড$^2$ |
| উদাহরণ | স্টেশন ছেড়ে যাওয়া ট্রেন | স্টেশনে থামতে আসা ট্রেন |
:::

::: tip মনে রাখার ছড়া
**ত্বরণে তাড়া, মন্দনে মন্দা।** “ত্বরা” মানে তাড়াতাড়ি, তাই ত্বরণে বেগ বাড়ে। “মন্দ” মানে ধীর, তাই মন্দনে বেগ কমে।
:::
