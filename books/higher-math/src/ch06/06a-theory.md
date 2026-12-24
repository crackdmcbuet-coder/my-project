## ৬.৪ দুই চলকবিশিষ্ট অসমতার লেখচিত্র

আগের অংশে দেখেছ, $ax+by+c=0$ রেখাটি সমতলকে দুটি অর্ধতলে ভাগ করে: এক পাশে $ax+by+c$ ধনাত্মক, অন্য পাশে ঋণাত্মক। এবার সেই ধারণা দিয়ে অসমতার **লেখচিত্র** আঁকব। অসমতার লেখচিত্র মানে সমতলের সেই সব বিন্দু, যাদের স্থানাঙ্ক বসালে অসমতাটি সত্য হয়। অংশটুকু **ছায়াচিত্রিত** করে (রং বা দাগ দিয়ে) দেখানো হয়।

::: concept মাঠের মাঝে একটি দাগ
একটি মাঠের মাঝ বরাবর সোজা চুনের দাগ টানা আছে। দাগের এক পাশে «লাল দল», অন্য পাশে «সবুজ দল»। কোন পাশ কার, তা জানতে মাঠের সবাইকে জিজ্ঞেস করতে হয় না। দাগের বাইরের **একজনকে** জিজ্ঞেস করলেই চলে; সে লাল হলে তার পাশের সবাই লাল।

অসমতাতেও তাই: দাগটি হলো **সীমারেখা** $ax+by+c=0$, আর যে একজনকে জিজ্ঞেস করলে সে হলো **পরীক্ষা-বিন্দু**।
:::

::: steps দুই চলকের অসমতার লেখচিত্র আঁকার ধাপ
1. **সাজাও:** অসমতাটিকে $ax+by+c>0$ (বা $<,\ \geq,\ \leq$) আকারে লেখো।
2. **সীমারেখা আঁকো:** অসমতা চিহ্নের জায়গায় $=$ বসাও, ছক করে অন্তত দুটি (যাচাইয়ের জন্য তিনটি) বিন্দু নাও এবং রেখাটি আঁকো।
3. **রেখার ধরন ঠিক করো:** $<$ বা $>$ হলে ভাঙা রেখা, $\leq$ বা $\geq$ হলে নিরেট রেখা।
4. **পরীক্ষা-বিন্দু বসাও:** রেখার বাইরের একটি বিন্দু নাও, সাধারণত মূলবিন্দু $(0,0)$; অসমতায় বসিয়ে দেখো সত্য কি না।
5. **ছায়া দাও:** সত্য হলে পরীক্ষা-বিন্দুর পাশে, মিথ্যা হলে তার বিপরীত পাশে।
:::

### সীমারেখা সমাধানের অংশ কি না

সীমারেখার প্রতিটি বিন্দুতে $ax+by+c=0$। $0>0$ বা $0<0$ সত্য নয়, কিন্তু $0\geq0$ ও $0\leq0$ সত্য। নিয়মটি এখান থেকেই আসে।

::: formula সীমারেখার নিয়ম
- অসমতায় $<$ বা $>$ থাকলে সীমারেখা সমাধানের **অংশ নয়**: রেখাটি **ভাঙা** (ড্যাশ) করে আঁকো।
- অসমতায় $\leq$ বা $\geq$ থাকলে সীমারেখা সমাধানের **অন্তর্ভুক্ত**: রেখাটি **নিরেট** করে আঁকো।
:::

::: fig চিত্র: একই রেখা, দুই রকম সীমা। বাঁয়ে $P$ সমাধান নয় (ফাঁকা বৃত্ত), ডানে $P$ সমাধান (ভরাট বিন্দু)
<svg viewBox="0 0 428 216" width="428" class="anim">
<polygon points="34,184 164,184 164.0,158.0 34,28" class="fillA nostroke s3"/>
<line x1="34" y1="184" x2="34" y2="28" class="grid"/>
<line x1="60" y1="184" x2="60" y2="28" class="grid"/>
<line x1="86" y1="184" x2="86" y2="28" class="grid"/>
<line x1="112" y1="184" x2="112" y2="28" class="grid"/>
<line x1="138" y1="184" x2="138" y2="28" class="grid"/>
<line x1="164" y1="184" x2="164" y2="28" class="grid"/>
<line x1="34" y1="184" x2="164" y2="184" class="grid"/>
<line x1="34" y1="158" x2="164" y2="158" class="grid"/>
<line x1="34" y1="132" x2="164" y2="132" class="grid"/>
<line x1="34" y1="106" x2="164" y2="106" class="grid"/>
<line x1="34" y1="80" x2="164" y2="80" class="grid"/>
<line x1="34" y1="54" x2="164" y2="54" class="grid"/>
<line x1="34" y1="28" x2="164" y2="28" class="grid"/>
<line x1="22" y1="132" x2="176" y2="132" class="axis arrow2 s1"/>
<line x1="60" y1="196" x2="60" y2="16" class="axis arrow2 s1"/>
<text x="188" y="137" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="137" class="lbl s1" text-anchor="middle">X′</text>
<text x="75" y="18" class="lbl s1" text-anchor="middle">Y</text>
<text x="77" y="206" class="lbl s1" text-anchor="middle">Y′</text>
<text x="50" y="147" class="lbl s1" text-anchor="middle">O</text>
<text x="86" y="146" class="num small s1" text-anchor="middle">1</text>
<text x="112" y="146" class="num small s1" text-anchor="middle">2</text>
<text x="55" y="110" class="num small s1" text-anchor="end">1</text>
<text x="55" y="84" class="num small s1" text-anchor="end">2</text>
<line x1="34" y1="28.0" x2="164" y2="158.0" class="hl thick dash s2"/>
<circle cx="86" cy="80" r="3.4" class="fillW hl s4"/>
<text x="94" y="75" class="num tB s4" text-anchor="start">P(1, 2)</text>
<text x="106.8" y="171.0" class="num tA b s3" text-anchor="middle">x + y &lt; 3</text>
<polygon points="264,184 394,184 394.0,158.0 264,28" class="fillA nostroke s3"/>
<line x1="264" y1="184" x2="264" y2="28" class="grid"/>
<line x1="290" y1="184" x2="290" y2="28" class="grid"/>
<line x1="316" y1="184" x2="316" y2="28" class="grid"/>
<line x1="342" y1="184" x2="342" y2="28" class="grid"/>
<line x1="368" y1="184" x2="368" y2="28" class="grid"/>
<line x1="394" y1="184" x2="394" y2="28" class="grid"/>
<line x1="264" y1="184" x2="394" y2="184" class="grid"/>
<line x1="264" y1="158" x2="394" y2="158" class="grid"/>
<line x1="264" y1="132" x2="394" y2="132" class="grid"/>
<line x1="264" y1="106" x2="394" y2="106" class="grid"/>
<line x1="264" y1="80" x2="394" y2="80" class="grid"/>
<line x1="264" y1="54" x2="394" y2="54" class="grid"/>
<line x1="264" y1="28" x2="394" y2="28" class="grid"/>
<line x1="252" y1="132" x2="406" y2="132" class="axis arrow2 s1"/>
<line x1="290" y1="196" x2="290" y2="16" class="axis arrow2 s1"/>
<text x="418" y="137" class="lbl s1" text-anchor="middle">X</text>
<text x="241" y="137" class="lbl s1" text-anchor="middle">X′</text>
<text x="305" y="18" class="lbl s1" text-anchor="middle">Y</text>
<text x="307" y="206" class="lbl s1" text-anchor="middle">Y′</text>
<text x="280" y="147" class="lbl s1" text-anchor="middle">O</text>
<text x="316" y="146" class="num small s1" text-anchor="middle">1</text>
<text x="342" y="146" class="num small s1" text-anchor="middle">2</text>
<text x="285" y="110" class="num small s1" text-anchor="end">1</text>
<text x="285" y="84" class="num small s1" text-anchor="end">2</text>
<line x1="264" y1="28.0" x2="394" y2="158.0" pathLength="1" class="hl thick draw s2"/>
<circle cx="316" cy="80" r="3.4" class="dot s4"/>
<text x="324" y="75" class="num tB s4" text-anchor="start">P(1, 2)</text>
<text x="336.8" y="171.0" class="num tA b s3" text-anchor="middle">x + y ≤ 3</text>
</svg>
:::

পাঠ্যবইয়ের চিত্রে সব সীমারেখাই নিরেট; রেখাটি অন্তর্ভুক্ত কি না, তা সেখানে কথায় বলা থাকে। ভাঙা ও নিরেট রেখা ব্যবহার করলে ছবি দেখেই তা বোঝা যায়। পরীক্ষার খাতায় ছবির পাশাপাশি এক লাইনে কথাটিও লিখে দিও।

### উদাহরণ

::: example উদাহরণ ৯
$x+y-3>0$ এবং $x+y-3<0$ অসমতা দুটির লেখচিত্র অঙ্কন করো।

::: sol
**ধাপ ১: সীমারেখা।** দুটি অসমতার সীমারেখা একই: $x+y-3=0$, অর্থাৎ $y=3-x$।

| $x$ | $0$ | $3$ | $1$ |
|---|---|---|---|
| $y=3-x$ | $3$ | $0$ | $2$ |

ছক কাগজে ক্ষুদ্রতম বর্গের বাহুর দৈর্ঘ্যকে একক ধরে $(0,3)$, $(3,0)$, $(1,2)$ বিন্দু তিনটি বসিয়ে যোগ করি।

::: fig চিত্র: সীমারেখা $x+y-3=0$ ও তার দুই পাশ
<svg viewBox="0 0 292 256" width="300" class="anim">
<line x1="34" y1="224" x2="34" y2="28" class="grid"/>
<line x1="62" y1="224" x2="62" y2="28" class="grid"/>
<line x1="90" y1="224" x2="90" y2="28" class="grid"/>
<line x1="118" y1="224" x2="118" y2="28" class="grid"/>
<line x1="146" y1="224" x2="146" y2="28" class="grid"/>
<line x1="174" y1="224" x2="174" y2="28" class="grid"/>
<line x1="202" y1="224" x2="202" y2="28" class="grid"/>
<line x1="230" y1="224" x2="230" y2="28" class="grid"/>
<line x1="258" y1="224" x2="258" y2="28" class="grid"/>
<line x1="34" y1="224" x2="258" y2="224" class="grid"/>
<line x1="34" y1="196" x2="258" y2="196" class="grid"/>
<line x1="34" y1="168" x2="258" y2="168" class="grid"/>
<line x1="34" y1="140" x2="258" y2="140" class="grid"/>
<line x1="34" y1="112" x2="258" y2="112" class="grid"/>
<line x1="34" y1="84" x2="258" y2="84" class="grid"/>
<line x1="34" y1="56" x2="258" y2="56" class="grid"/>
<line x1="34" y1="28" x2="258" y2="28" class="grid"/>
<line x1="22" y1="168" x2="270" y2="168" class="axis arrow2 s1"/>
<line x1="118" y1="236" x2="118" y2="16" class="axis arrow2 s1"/>
<text x="282" y="173" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="173" class="lbl s1" text-anchor="middle">X′</text>
<text x="133" y="18" class="lbl s1" text-anchor="middle">Y</text>
<text x="135" y="246" class="lbl s1" text-anchor="middle">Y′</text>
<text x="108" y="183" class="lbl s1" text-anchor="middle">O</text>
<text x="62" y="182" class="num small s1" text-anchor="middle">−2</text>
<text x="90" y="182" class="num small s1" text-anchor="middle">−1</text>
<text x="146" y="182" class="num small s1" text-anchor="middle">1</text>
<text x="174" y="182" class="num small s1" text-anchor="middle">2</text>
<text x="230" y="182" class="num small s1" text-anchor="middle">4</text>
<text x="113" y="144" class="num small s1" text-anchor="end">1</text>
<text x="113" y="116" class="num small s1" text-anchor="end">2</text>
<text x="113" y="60" class="num small s1" text-anchor="end">4</text>
<line x1="62.0" y1="28" x2="258" y2="224.0" pathLength="1" class="hl thick draw s3"/>
<circle cx="118" cy="84" r="3.4" class="dot s2"/>
<text x="126" y="79" class="num s2" text-anchor="start">(0, 3)</text>
<circle cx="146" cy="112" r="3.4" class="dot s2"/>
<text x="154" y="107" class="num s2" text-anchor="start">(1, 2)</text>
<circle cx="202" cy="168" r="3.4" class="dot s2"/>
<text x="210" y="163" class="num s2" text-anchor="start">(3, 0)</text>
<text x="207.6" y="70.0" class="bn tA s4" text-anchor="middle">(ক)</text>
<text x="90" y="128.8" class="bn tC s4" text-anchor="middle">(খ)</text>
</svg>
:::

**ধাপ ২: $x+y-3>0$।** মূলবিন্দু $(0,0)$ রেখার উপর নেই, তাই এটিই পরীক্ষা-বিন্দু। বসালে পাই
$$0+0-3>0 \quad\text{বা,}\quad -3>0, \quad\text{যা সত্য নয়।}$$
তাই মূলবিন্দু যে পাশে আছে, তার **বিপরীত** পাশ (রেখার উপরের অংশ) ছায়াচিত্রিত হবে।

::: fig চিত্র: $x+y-3>0$ — মূলবিন্দুর বিপরীত পাশ; রেখা বাদ, তাই রেখার বিন্দুগুলো ফাঁকা বৃত্ত
<svg viewBox="0 0 292 256" width="320" class="anim">
<polygon points="258,224 258,28 62.0,28.0" class="fillA nostroke s5"/>
<line x1="34" y1="224" x2="34" y2="28" class="grid"/>
<line x1="62" y1="224" x2="62" y2="28" class="grid"/>
<line x1="90" y1="224" x2="90" y2="28" class="grid"/>
<line x1="118" y1="224" x2="118" y2="28" class="grid"/>
<line x1="146" y1="224" x2="146" y2="28" class="grid"/>
<line x1="174" y1="224" x2="174" y2="28" class="grid"/>
<line x1="202" y1="224" x2="202" y2="28" class="grid"/>
<line x1="230" y1="224" x2="230" y2="28" class="grid"/>
<line x1="258" y1="224" x2="258" y2="28" class="grid"/>
<line x1="34" y1="224" x2="258" y2="224" class="grid"/>
<line x1="34" y1="196" x2="258" y2="196" class="grid"/>
<line x1="34" y1="168" x2="258" y2="168" class="grid"/>
<line x1="34" y1="140" x2="258" y2="140" class="grid"/>
<line x1="34" y1="112" x2="258" y2="112" class="grid"/>
<line x1="34" y1="84" x2="258" y2="84" class="grid"/>
<line x1="34" y1="56" x2="258" y2="56" class="grid"/>
<line x1="34" y1="28" x2="258" y2="28" class="grid"/>
<line x1="22" y1="168" x2="270" y2="168" class="axis arrow2 s1"/>
<line x1="118" y1="236" x2="118" y2="16" class="axis arrow2 s1"/>
<text x="282" y="173" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="173" class="lbl s1" text-anchor="middle">X′</text>
<text x="133" y="18" class="lbl s1" text-anchor="middle">Y</text>
<text x="135" y="246" class="lbl s1" text-anchor="middle">Y′</text>
<text x="108" y="183" class="lbl s1" text-anchor="middle">O</text>
<text x="62" y="182" class="num small s1" text-anchor="middle">−2</text>
<text x="90" y="182" class="num small s1" text-anchor="middle">−1</text>
<text x="146" y="182" class="num small s1" text-anchor="middle">1</text>
<text x="174" y="182" class="num small s1" text-anchor="middle">2</text>
<text x="230" y="182" class="num small s1" text-anchor="middle">4</text>
<text x="113" y="144" class="num small s1" text-anchor="end">1</text>
<text x="113" y="116" class="num small s1" text-anchor="end">2</text>
<text x="113" y="60" class="num small s1" text-anchor="end">4</text>
<line x1="62.0" y1="28" x2="258" y2="224.0" class="hl thick dash s3"/>
<circle cx="118" cy="84" r="3.4" class="fillW hl s2"/>
<text x="126" y="79" class="num s2" text-anchor="start">(0, 3)</text>
<circle cx="146" cy="112" r="3.4" class="fillW hl s2"/>
<text x="154" y="107" class="num s2" text-anchor="start">(1, 2)</text>
<circle cx="202" cy="168" r="3.4" class="fillW hl s2"/>
<text x="210" y="163" class="num s2" text-anchor="start">(3, 0)</text>
<circle cx="118" cy="168" r="3.4" class="fillRed nostroke s4"/>
<text x="111" y="161" class="num tR s4" text-anchor="end">−3 &gt; 0 ✗</text>
<text x="199.2" y="50.4" class="num tA b s5" text-anchor="middle">x + y − 3 &gt; 0</text>
</svg>
:::

**ধাপ ৩: $x+y-3<0$।** একই বিন্দু $(0,0)$ বসালে পাই
$$0+0-3<0 \quad\text{বা,}\quad -3<0, \quad\text{যা সত্য।}$$
তাই মূলবিন্দু যে পাশে আছে, **সেই** পাশই (রেখার নিচের অংশ) ছায়াচিত্রিত হবে।

::: fig চিত্র: $x+y-3<0$ — মূলবিন্দুর পাশ; রেখা বাদ, তাই রেখার বিন্দুগুলো ফাঁকা বৃত্ত
<svg viewBox="0 0 292 256" width="320" class="anim">
<polygon points="34,224 258,224 62.0,28.0 34,28" class="fillC nostroke s5"/>
<line x1="34" y1="224" x2="34" y2="28" class="grid"/>
<line x1="62" y1="224" x2="62" y2="28" class="grid"/>
<line x1="90" y1="224" x2="90" y2="28" class="grid"/>
<line x1="118" y1="224" x2="118" y2="28" class="grid"/>
<line x1="146" y1="224" x2="146" y2="28" class="grid"/>
<line x1="174" y1="224" x2="174" y2="28" class="grid"/>
<line x1="202" y1="224" x2="202" y2="28" class="grid"/>
<line x1="230" y1="224" x2="230" y2="28" class="grid"/>
<line x1="258" y1="224" x2="258" y2="28" class="grid"/>
<line x1="34" y1="224" x2="258" y2="224" class="grid"/>
<line x1="34" y1="196" x2="258" y2="196" class="grid"/>
<line x1="34" y1="168" x2="258" y2="168" class="grid"/>
<line x1="34" y1="140" x2="258" y2="140" class="grid"/>
<line x1="34" y1="112" x2="258" y2="112" class="grid"/>
<line x1="34" y1="84" x2="258" y2="84" class="grid"/>
<line x1="34" y1="56" x2="258" y2="56" class="grid"/>
<line x1="34" y1="28" x2="258" y2="28" class="grid"/>
<line x1="22" y1="168" x2="270" y2="168" class="axis arrow2 s1"/>
<line x1="118" y1="236" x2="118" y2="16" class="axis arrow2 s1"/>
<text x="282" y="173" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="173" class="lbl s1" text-anchor="middle">X′</text>
<text x="133" y="18" class="lbl s1" text-anchor="middle">Y</text>
<text x="135" y="246" class="lbl s1" text-anchor="middle">Y′</text>
<text x="108" y="183" class="lbl s1" text-anchor="middle">O</text>
<text x="62" y="182" class="num small s1" text-anchor="middle">−2</text>
<text x="90" y="182" class="num small s1" text-anchor="middle">−1</text>
<text x="146" y="182" class="num small s1" text-anchor="middle">1</text>
<text x="174" y="182" class="num small s1" text-anchor="middle">2</text>
<text x="230" y="182" class="num small s1" text-anchor="middle">4</text>
<text x="113" y="144" class="num small s1" text-anchor="end">1</text>
<text x="113" y="116" class="num small s1" text-anchor="end">2</text>
<text x="113" y="60" class="num small s1" text-anchor="end">4</text>
<line x1="62.0" y1="28" x2="258" y2="224.0" class="hl thick dash s3"/>
<circle cx="118" cy="84" r="3.4" class="fillW hl s2"/>
<text x="126" y="79" class="num s2" text-anchor="start">(0, 3)</text>
<circle cx="146" cy="112" r="3.4" class="fillW hl s2"/>
<text x="154" y="107" class="num s2" text-anchor="start">(1, 2)</text>
<circle cx="202" cy="168" r="3.4" class="fillW hl s2"/>
<text x="210" y="163" class="num s2" text-anchor="start">(3, 0)</text>
<circle cx="118" cy="168" r="3.4" class="fillGreen nostroke s4"/>
<text x="111" y="161" class="num tC s4" text-anchor="end">−3 &lt; 0 ✓</text>
<text x="179.6" y="210.0" class="num tC b s5" text-anchor="middle">x + y − 3 &lt; 0</text>
</svg>
:::

**উত্তর:** $x+y-3>0$-এর লেখচিত্র রেখাটির যে পাশে মূলবিন্দু নেই সেই পাশ, আর $x+y-3<0$-এর লেখচিত্র মূলবিন্দুর পাশ। চিহ্ন দুটি $>$ ও $<$ বলে কোনোটিতেই রেখাটি অন্তর্ভুক্ত নয়।
:::
:::

::: example উদাহরণ ১০
$2x-3y+6\geq0$ অসমতার সমাধান সেটের বর্ণনা দাও ও চিত্রিত করো।

::: sol
**সীমারেখা:** $2x-3y+6=0$ থেকে
$$\begin{aligned}
3y &= 2x+6 \\
y &= \frac{2x}{3}+2
\end{aligned}$$

হরে $3$ আছে, তাই $x$-এর মান $3$-এর গুণিতক নিলে $y$ পূর্ণসংখ্যা হয়।

| $x$ | $0$ | $-3$ | $3$ |
|---|---|---|---|
| $y$ | $2$ | $0$ | $4$ |

$(0,2)$, $(-3,0)$, $(3,4)$ বিন্দু তিনটি বসিয়ে রেখাটি আঁকি। চিহ্নটি $\geq$, তাই রেখা নিরেট।

**পরীক্ষা-বিন্দু:** মূলবিন্দুতে $2x-3y+6 = 2\cdot0-3\cdot0+6 = 6$ এবং $6>0$। অতএব রেখার যে পাশে মূলবিন্দু, সেই পাশের সব বিন্দুতে $2x-3y+6>0$।

::: fig চিত্র: $2x-3y+6\geq0$ — রেখা ও মূলবিন্দুর পাশ
<svg viewBox="0 0 348 256" width="390" class="anim">
<polygon points="34,224 314,224 314,28 300.0,28.0 34.0,205.3" class="fillA nostroke s5"/>
<line x1="34" y1="224" x2="34" y2="28" class="grid"/>
<line x1="62" y1="224" x2="62" y2="28" class="grid"/>
<line x1="90" y1="224" x2="90" y2="28" class="grid"/>
<line x1="118" y1="224" x2="118" y2="28" class="grid"/>
<line x1="146" y1="224" x2="146" y2="28" class="grid"/>
<line x1="174" y1="224" x2="174" y2="28" class="grid"/>
<line x1="202" y1="224" x2="202" y2="28" class="grid"/>
<line x1="230" y1="224" x2="230" y2="28" class="grid"/>
<line x1="258" y1="224" x2="258" y2="28" class="grid"/>
<line x1="286" y1="224" x2="286" y2="28" class="grid"/>
<line x1="314" y1="224" x2="314" y2="28" class="grid"/>
<line x1="34" y1="224" x2="314" y2="224" class="grid"/>
<line x1="34" y1="196" x2="314" y2="196" class="grid"/>
<line x1="34" y1="168" x2="314" y2="168" class="grid"/>
<line x1="34" y1="140" x2="314" y2="140" class="grid"/>
<line x1="34" y1="112" x2="314" y2="112" class="grid"/>
<line x1="34" y1="84" x2="314" y2="84" class="grid"/>
<line x1="34" y1="56" x2="314" y2="56" class="grid"/>
<line x1="34" y1="28" x2="314" y2="28" class="grid"/>
<line x1="22" y1="168" x2="326" y2="168" class="axis arrow2 s1"/>
<line x1="174" y1="236" x2="174" y2="16" class="axis arrow2 s1"/>
<text x="338" y="173" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="173" class="lbl s1" text-anchor="middle">X′</text>
<text x="189" y="18" class="lbl s1" text-anchor="middle">Y</text>
<text x="191" y="246" class="lbl s1" text-anchor="middle">Y′</text>
<text x="164" y="183" class="lbl s1" text-anchor="middle">O</text>
<text x="118" y="182" class="num small s1" text-anchor="middle">−2</text>
<text x="146" y="182" class="num small s1" text-anchor="middle">−1</text>
<text x="202" y="182" class="num small s1" text-anchor="middle">1</text>
<text x="230" y="182" class="num small s1" text-anchor="middle">2</text>
<text x="258" y="182" class="num small s1" text-anchor="middle">3</text>
<text x="286" y="182" class="num small s1" text-anchor="middle">4</text>
<text x="169" y="200" class="num small s1" text-anchor="end">−1</text>
<text x="169" y="144" class="num small s1" text-anchor="end">1</text>
<text x="169" y="88" class="num small s1" text-anchor="end">3</text>
<text x="169" y="60" class="num small s1" text-anchor="end">4</text>
<line x1="34" y1="205.3" x2="300.0" y2="28" pathLength="1" class="hl thick draw s3"/>
<circle cx="174" cy="112" r="3.4" class="dot s2"/>
<text x="166" y="105" class="num s2" text-anchor="end">(0, 2)</text>
<circle cx="90" cy="168" r="3.4" class="dot s2"/>
<text x="82" y="161" class="num s2" text-anchor="end">(−3, 0)</text>
<circle cx="258" cy="56" r="3.4" class="dot s2"/>
<text x="250" y="49" class="num s2" text-anchor="end">(3, 4)</text>
<circle cx="174" cy="168" r="3.4" class="fillGreen nostroke s4"/>
<text x="182" y="161" class="num tC s4" text-anchor="start">6 &gt; 0 ✓</text>
<text x="246.8" y="207.2" class="num tA b s5" text-anchor="middle">2x − 3y + 6 ≥ 0</text>
</svg>
:::

**যাচাই:** ছায়ার ভেতরের $(3,0)$-তে মান $6-0+6=12>0$; বাইরের $(0,3)$-তে মান $0-9+6=-3<0$; রেখাস্থিত $(0,2)$-তে মান $0-6+6=0$।

**উত্তর:** সমাধান সেট
$$S=\{(x,y) : x,y\in\mathbb{R} \text{ এবং } 2x-3y+6\geq0\}$$
এটি $2x-3y+6=0$ রেখার **সব বিন্দু** এবং রেখাটির যে পাশে মূলবিন্দু আছে সেই পাশের **সব বিন্দু** নিয়ে গঠিত। চিত্রের ছায়াচিত্রিত অংশই এর লেখচিত্র, রেখাটিও তার অন্তর্ভুক্ত।
:::
:::

::: warn «$>$ মানেই উপরের পাশ» নয়
উদাহরণ ১০-এ চিহ্ন $\geq$, অথচ সমাধান রেখার **নিচের** পাশে। কারণ $y$-এর সহগ ঋণাত্মক ($-3$)। তাই চিহ্ন দেখে আন্দাজ কোরো না, পরীক্ষা-বিন্দু বসাও।
:::
