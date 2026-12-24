## ১০.২ ত্রিকোণমিতির সাহায্যে দূরত্ব ও উচ্চতা নির্ণয়

উন্নতি ও অবনতি কোণ চেনা হয়ে গেছে। এবার সেই কোণ আর একটিমাত্র মাপা দৈর্ঘ্য দিয়ে টাওয়ার, গাছ বা দালানের উচ্চতা বের করবে, উপরে না উঠেই।

### সাধারণ পদ্ধতি

::: concept না উঠে উচ্চতা মাপা
টাওয়ারের গোড়া থেকে $20$ মিটার দূরে মাটির একটি বিন্দু থেকে চূড়ার উন্নতি কোণ $45^\circ$। $45^\circ$ কোণের সমকোণী ত্রিভুজে লম্ব ও ভূমি সমান, তাই টাওয়ারটিও $20$ মিটার উঁচু। ফিতা দিয়ে মাপতে হলো শুধু মাটির দূরত্বটুকু।

কোণ $45^\circ$ না হলে লম্ব ও ভূমি সমান থাকে না, কিন্তু তাদের **অনুপাত** নির্দিষ্ট থাকে। সেই অনুপাতই $\tan$। অতিভুজ জড়িত থাকলে লাগে $\sin$ বা $\cos$।
:::

::: fig চিত্র: $\angle C=\theta$ কোণের সাপেক্ষে তিন বাহুর নাম
<svg viewBox="0 0 400 225" width="350" class="anim">
<line x1="40" y1="190" x2="260" y2="190" pathLength="1" class="draw thick sB s1"/>
<line x1="260" y1="190" x2="260" y2="63" pathLength="1" class="draw thick sA s2"/>
<line x1="40" y1="190" x2="260" y2="63" pathLength="1" class="draw thick sC s3"/>
<path d="M 249 190 L 249 179 L 260 179" class="thin s2"/>
<path d="M 82 190 A 42 42 0 0 0 76.4 169" class="arc s4"/>
<text x="100" y="178" class="lbl s4" text-anchor="middle">θ</text>
<text x="28" y="196" class="lbl" text-anchor="middle">C</text>
<text x="272" y="206" class="lbl" text-anchor="middle">B</text>
<text x="262" y="52" class="lbl" text-anchor="middle">A</text>
<text x="150" y="212" class="bn tB s1" text-anchor="middle">ভূমি (কোণের গায়ে লাগা)</text>
<text x="272" y="130" class="bn tA s2" text-anchor="start">লম্ব (কোণের সামনে)</text>
<text x="138" y="112" class="bn tC s3" text-anchor="end">অতিভুজ</text>
</svg>
:::

::: formula কোন অনুপাত কখন
জানা বাহু আর অজানা বাহু, এই দুটি যে অনুপাতে একসাথে আছে সেটিই বেছে নাও:

| জড়িত দুই বাহু | অনুপাত |
|---|---|
| লম্ব ও ভূমি | $\tan\theta=\dfrac{\text{লম্ব}}{\text{ভূমি}}$ |
| লম্ব ও অতিভুজ | $\sin\theta=\dfrac{\text{লম্ব}}{\text{অতিভুজ}}$ |
| ভূমি ও অতিভুজ | $\cos\theta=\dfrac{\text{ভূমি}}{\text{অতিভুজ}}$ |
:::

$30^\circ$, $45^\circ$ ও $60^\circ$ কোণের মানগুলো ১০.১ অনুচ্ছেদের শুরুর ছকে আছে। মান ভুলে গেলে নিচের দুটি ত্রিভুজ এঁকে নাও। $2$ একক বাহুর সমবাহু ত্রিভুজের অর্ধেকের লম্ব $\sqrt{2^2-1^2}=\sqrt3$; আর $1$ একক সমান বাহুর সমকোণী ত্রিভুজের অতিভুজ $\sqrt{1^2+1^2}=\sqrt2$।

::: fig চিত্র: বামে সমবাহু ত্রিভুজের অর্ধেক ($30^\circ, 60^\circ$), ডানে সমদ্বিবাহু সমকোণী ত্রিভুজ ($45^\circ$)
<svg viewBox="0 0 385 195" width="370">
<polygon points="30,160 95,160 95,47.4" class="fillA"/>
<line x1="95" y1="160" x2="160" y2="160" class="dash"/>
<line x1="160" y1="160" x2="95" y2="47.4" class="dash"/>
<path d="M 84 160 L 84 149 L 95 149" class="thin"/>
<path d="M 50 160 A 20 20 0 0 0 40 142.7" class="arc"/>
<text x="62.9" y="146" class="num" text-anchor="middle">60°</text>
<path d="M 78 76.9 A 34 34 0 0 0 95 81.4" class="arc"/>
<text x="79.5" y="110.4" class="num" text-anchor="middle">30°</text>
<text x="62" y="178" class="num" text-anchor="middle">1</text>
<text x="52" y="100" class="num" text-anchor="middle">2</text>
<text x="108" y="120" class="num" text-anchor="middle">√3</text>
<polygon points="230,160 340,160 340,50" class="fillB"/>
<path d="M 329 160 L 329 149 L 340 149" class="thin"/>
<path d="M 256 160 A 26 26 0 0 0 248.4 141.6" class="arc"/>
<text x="271.6" y="147.8" class="num" text-anchor="middle">45°</text>
<text x="285" y="178" class="num" text-anchor="middle">1</text>
<text x="354" y="110" class="num" text-anchor="middle">1</text>
<text x="272" y="100" class="num" text-anchor="middle">√2</text>
</svg>
:::

::: steps দূরত্ব ও উচ্চতার অঙ্ক করার ধাপ
1. **চিত্র আঁকো:** উচ্চতা খাড়া রেখা, মাটি শোয়ানো রেখা (ভূ-রেখা)। জানা মাপ ও কোণ বসাও, অজানাটিকে $h$ বা $x$ ধরো।
2. **সমকোণী ত্রিভুজ চিহ্নিত করো:** সমকোণটি কোথায় আর জানা কোণটি কোন শীর্ষে, তা ঠিক করো।
3. **অনুপাত বাছো:** জানা ও অজানা বাহু দুটি যে অনুপাতে আছে, সেটি নাও।
4. **মান বসাও:** $30^\circ$, $45^\circ$ বা $60^\circ$-এর মান বসিয়ে সমীকরণ সমাধান করো।
5. **হর মূলদ করো:** হরে $\sqrt3$ বা $\sqrt2$ থাকলে লব ও হরকে তা দিয়ে গুণ করো; হর $\sqrt3-1$ হলে গুণ করো $(\sqrt3+1)$ দিয়ে।
6. **উত্তর ও একক লেখো:** মূল চিহ্ন থেকে গেলে দশমিকে নিয়ে "(প্রায়)" লেখো; শেষে একক "মিটার" দাও।
:::

::: warn
লম্ব মানে সব সময় "খাড়া বাহু" নয়; যে কোণ নিয়ে কাজ করছ **তার বিপরীত বাহু**। কোণটি চূড়ায় থাকলে খাড়া বাহুটিই ভূমি (সন্নিহিত বাহু) হয়ে যায়। পাঠ্যবই পৃষ্ঠা ১৯৯-এর কাজ ও উদাহরণ ৬-এ ঠিক এমনটাই ঘটে।
:::

::: cards যে পাঁচ রকম অঙ্ক আসে
- **এক ত্রিভুজ, $\tan$**
  উচ্চতা ও মাটির দূরত্ব: উদাহরণ ১, ২
- **এক ত্রিভুজ, $\sin$**
  মই বা ঠেস দেওয়া খুঁটি অতিভুজ: উদাহরণ ৩, ৪
- **অবনতি থেকে উন্নতি**
  একান্তর কোণ দিয়ে কোণটি মাটিতে নামাও: উদাহরণ ৪
- **দুই পর্যবেক্ষণ বিন্দু**
  দুটি ত্রিভুজ, দুটি সমীকরণ: উদাহরণ ৫
- **ভাঙা খুঁটি বা গাছ**
  ভাঙা অংশ অতিভুজ, দুটি অংশ যোগ: উদাহরণ ৬
:::

### এক ত্রিভুজের অঙ্ক: $\tan$ দিয়ে

উচ্চতা (লম্ব) ও মাটির দূরত্ব (ভূমি), এ দুটির একটি জানা থাকলে অন্যটি $\tan$ দিয়ে আসে।

::: example উদাহরণ ১
একটি টাওয়ারের পাদদেশ থেকে $75$ মিটার দূরে ভূতলের একটি বিন্দুতে টাওয়ারের শীর্ষের উন্নতি কোণ $30^\circ$। টাওয়ারের উচ্চতা কত?

::: sol
::: fig চিত্র: $\angle ACB=30^\circ$, $BC=75$ মিটার, $AB=h$ মিটার
<svg viewBox="0 0 400 228" width="350" class="anim">
<rect x="290" y="45.7" width="16" height="144.3" class="fillA thin s1"/>
<line x1="40" y1="190" x2="330" y2="190" pathLength="1" class="draw thin s1"/>
<line x1="290" y1="190" x2="290" y2="45.7" pathLength="1" class="draw thick s1"/>
<text x="290" y="36.7" class="lbl s1" text-anchor="middle">A</text>
<text x="292" y="208" class="lbl s1" text-anchor="middle">B</text>
<line x1="40" y1="190" x2="290" y2="190" pathLength="1" class="draw aux s2"/>
<text x="28" y="196" class="lbl s2" text-anchor="middle">C</text>
<text x="165" y="210" class="bn s2" text-anchor="middle">75 মিটার</text>
<line x1="40" y1="190" x2="290" y2="45.7" pathLength="1" class="draw hl s3"/>
<path d="M 86 190 A 46 46 0 0 0 79.8 167" class="arc s4"/>
<text x="101.8" y="178.4" class="num s4" text-anchor="middle">30°</text>
<path d="M 279 190 L 279 179 L 290 179" class="thin s4"/>
<text x="314" y="125" class="bn tB s5" text-anchor="start"><tspan class="lbl">h</tspan> মিটার</text>
<circle cx="40" cy="190" r="2.5" class="dot"/>
<circle cx="290" cy="190" r="2.5" class="dot"/>
<circle cx="290" cy="45.7" r="2.5" class="dot"/>
</svg>
:::

ধরি, টাওয়ারের উচ্চতা $AB=h$ মিটার। পর্যবেক্ষণ বিন্দু $C$, যেখানে $BC=75$ মিটার ও $\angle ACB=30^\circ$।

জানা আছে ভূমি $BC$, চাই লম্ব $AB$; তাই $\tan$। সমকোণী $\triangle ABC$-এ,

$$\begin{aligned}
\tan30^\circ &= \frac{AB}{BC} \\
\frac{1}{\sqrt3} &= \frac{h}{75} \\
h &= \frac{75}{\sqrt3} \\
&= \frac{75\times\sqrt3}{\sqrt3\times\sqrt3}=\frac{75\sqrt3}{3} \\
&= 25\sqrt3 \approx 43.301
\end{aligned}$$

**উত্তর:** টাওয়ারের উচ্চতা $43.30$ মিটার (প্রায়)।
:::
:::

::: example উদাহরণ ২
একটি গাছের উচ্চতা $105$ মিটার। ভূমির একটি বিন্দুতে গাছটির শীর্ষের উন্নতি কোণ $60^\circ$ হলে, গাছের গোড়া থেকে বিন্দুটির দূরত্ব কত?

::: sol
::: fig চিত্র: $AB=105$ মিটার, $BC=x$ মিটার, $\angle ACB=60^\circ$
<svg viewBox="0 0 300 245" width="260" class="anim">
<ellipse cx="178" cy="78" rx="34" ry="42" class="fillC sC thin s1"/>
<line x1="40" y1="210" x2="230" y2="210" pathLength="1" class="draw thin s1"/>
<line x1="170" y1="210" x2="170" y2="36.8" pathLength="1" class="draw thick s1"/>
<text x="170" y="28.8" class="lbl s1" text-anchor="middle">A</text>
<text x="180" y="228" class="lbl s1" text-anchor="middle">B</text>
<text x="181" y="145" class="bn s1" text-anchor="start">105 মিটার</text>
<line x1="70" y1="210" x2="170" y2="36.8" pathLength="1" class="draw hl s2"/>
<text x="58" y="226" class="lbl s2" text-anchor="middle">C</text>
<path d="M 98 210 A 28 28 0 0 0 84 185.8" class="arc s3"/>
<text x="109.8" y="192" class="num s3" text-anchor="middle">60°</text>
<path d="M 159 210 L 159 199 L 170 199" class="thin s3"/>
<line x1="70" y1="210" x2="170" y2="210" pathLength="1" class="draw aux s4"/>
<text x="122" y="230" class="bn tB s4" text-anchor="middle"><tspan class="lbl">x</tspan> মিটার</text>
<circle cx="70" cy="210" r="2.5" class="dot"/>
<circle cx="170" cy="210" r="2.5" class="dot"/>
<circle cx="170" cy="36.8" r="2.5" class="dot"/>
</svg>
:::

ধরি, গাছ $AB=105$ মিটার এবং ভূতলের বিন্দু $C$-এর দূরত্ব $BC=x$ মিটার। $\angle ACB=60^\circ$।

এবার লম্ব জানা, ভূমি অজানা; অনুপাত সেই $\tan$-ই।

$$\begin{aligned}
\tan60^\circ &= \frac{AB}{BC} \\
\sqrt3 &= \frac{105}{x} \\
\sqrt3\,x &= 105 \\
x &= \frac{105}{\sqrt3}=\frac{105\sqrt3}{3} \\
&= 35\sqrt3 \approx 60.622
\end{aligned}$$

**উত্তর:** গাছের গোড়া থেকে বিন্দুটির দূরত্ব $60.62$ মিটার (প্রায়)।
:::
:::

::: tip উত্তর যাচাই
উন্নতি কোণ $45^\circ$-এর কম হলে উচ্চতা দূরত্বের চেয়ে ছোট, বেশি হলে বড়। উদাহরণ ১-এ $30^\circ$, আর $43.30<75$; উদাহরণ ২-এ $60^\circ$, আর $105>60.62$। উল্টো পেলে বুঝবে অনুপাত উল্টে গেছে।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৯৯)
চিত্রে $AB$ একটি গাছ। $\angle ADB=60^\circ$, $DB=20$ মিটার এবং $\angle BAC=60^\circ$।

(ক) গাছটির উচ্চতা নির্ণয় করো।

(খ) গাছটির পাদদেশ থেকে ভূতলের $C$ বিন্দুর দূরত্ব নির্ণয় করো।

::: sol
::: fig চিত্র: $\angle ADB=60^\circ$, $\angle BAC=60^\circ$, $DB=20$ মিটার
<svg viewBox="0 0 400 228" width="370" class="anim">
<line x1="125" y1="190" x2="125" y2="51.4" pathLength="1" class="draw thick sC s1"/>
<text x="125" y="42.4" class="lbl s1" text-anchor="middle">A</text>
<text x="130" y="208" class="lbl s1" text-anchor="middle">B</text>
<line x1="45" y1="190" x2="125" y2="190" pathLength="1" class="draw s2"/>
<text x="33" y="198" class="lbl s2" text-anchor="middle">D</text>
<text x="84" y="210" class="bn s2" text-anchor="middle">20 মিটার</text>
<line x1="45" y1="190" x2="125" y2="51.4" pathLength="1" class="draw aux s3"/>
<path d="M 69 190 A 24 24 0 0 0 57 169.2" class="arc s3"/>
<text x="81.4" y="174" class="num s3" text-anchor="middle">60°</text>
<path d="M 136 190 L 136 179 L 125 179" class="thin s3"/>
<line x1="125" y1="190" x2="365" y2="190" pathLength="1" class="draw s4"/>
<line x1="125" y1="51.4" x2="365" y2="190" pathLength="1" class="draw hl s5"/>
<text x="377" y="198" class="lbl s4" text-anchor="middle">C</text>
<path d="M 125 77.4 A 26 26 0 0 0 147.5 64.4" class="arc s5"/>
<text x="147.5" y="95.4" class="num s5" text-anchor="middle">60°</text>
<circle cx="45" cy="190" r="2.5" class="dot"/>
<circle cx="125" cy="190" r="2.5" class="dot"/>
<circle cx="125" cy="51.4" r="2.5" class="dot"/>
<circle cx="365" cy="190" r="2.5" class="dot"/>
</svg>
:::

**(ক)** সমকোণী $\triangle ABD$-এ $\angle D$-এর লম্ব $AB$, ভূমি $DB$।

$$\begin{aligned}
\tan60^\circ &= \frac{AB}{DB} \\
\sqrt3 &= \frac{AB}{20} \\
AB &= 20\sqrt3 \approx 34.641
\end{aligned}$$

**উত্তর:** গাছটির উচ্চতা $34.64$ মিটার (প্রায়)।

**(খ)** সমকোণী $\triangle ABC$-এ জানা কোণটি চূড়া $A$-তে। তাই এই কোণের লম্ব (বিপরীত বাহু) $BC$ এবং ভূমি (সন্নিহিত বাহু) $AB$।

$$\begin{aligned}
\tan\angle BAC &= \frac{BC}{AB} \\
\tan60^\circ &= \frac{BC}{20\sqrt3} \\
BC &= \sqrt3\times20\sqrt3 \\
&= 20\times3 = 60
\end{aligned}$$

**উত্তর:** $C$ বিন্দুর দূরত্ব $60$ মিটার।
:::
:::

::: tip
(খ)-তে $AB$-এর আসন্ন মান $34.64$ না বসিয়ে $20\sqrt3$ বসানো হয়েছে, তাই উত্তর ঠিক $60$ এসেছে। মাঝপথে মূল চিহ্ন রেখে দাও, দশমিকে যাও একেবারে শেষে।
:::

### এক ত্রিভুজের অঙ্ক: $\sin$ দিয়ে

মই, ঠেস দেওয়া খুঁটি, টানা দড়ি বা ঘুড়ির সুতা হেলানো থাকে। এগুলো সমকোণী ত্রিভুজের **অতিভুজ**। অতিভুজ ও উচ্চতা নিয়ে কথা হলে $\sin$ লাগবে।

::: example উদাহরণ ৩
$18$ মিটার লম্বা একটি মই একটি দেওয়ালের ছাদ বরাবর ঠেস দিয়ে ভূমির সাথে $45^\circ$ কোণ তৈরি করেছে। দেওয়ালের উচ্চতা কত?

::: sol
::: fig চিত্র: মই $AC=18$ মিটার, $\angle ACB=45^\circ$, দেওয়াল $AB=h$ মিটার
<svg viewBox="0 0 320 235" width="280" class="anim">
<rect x="210" y="50" width="20" height="150" class="fillB thin s1"/>
<line x1="30" y1="200" x2="270" y2="200" pathLength="1" class="draw thin s1"/>
<line x1="210" y1="200" x2="210" y2="50" pathLength="1" class="draw s1"/>
<text x="210" y="40" class="lbl s1" text-anchor="middle">A</text>
<text x="212" y="218" class="lbl s1" text-anchor="middle">B</text>
<line x1="60" y1="200" x2="210" y2="50" pathLength="1" class="draw thick hl s2"/>
<text x="48" y="216" class="lbl s2" text-anchor="middle">C</text>
<text x="122" y="112" class="bn s2" text-anchor="end">18 মিটার</text>
<path d="M 92 200 A 32 32 0 0 0 82.6 177.4" class="arc s3"/>
<text x="108" y="185.1" class="num s3" text-anchor="middle">45°</text>
<path d="M 199 200 L 199 189 L 210 189" class="thin s3"/>
<text x="240" y="130" class="bn tB s4" text-anchor="start"><tspan class="lbl">h</tspan> মিটার</text>
<circle cx="60" cy="200" r="2.5" class="dot"/>
<circle cx="210" cy="200" r="2.5" class="dot"/>
<circle cx="210" cy="50" r="2.5" class="dot"/>
</svg>
:::

ধরি, দেওয়ালের উচ্চতা $AB=h$ মিটার। মই $AC=18$ মিটার, $\angle ACB=45^\circ$।

অতিভুজ জানা, লম্ব চাই; তাই $\sin$। সমকোণী $\triangle ABC$-এ,

$$\begin{aligned}
\sin45^\circ &= \frac{AB}{AC} \\
\frac{1}{\sqrt2} &= \frac{h}{18} \\
h &= \frac{18}{\sqrt2}=\frac{18\sqrt2}{2} \\
&= 9\sqrt2 \approx 12.728
\end{aligned}$$

**উত্তর:** দেওয়ালের উচ্চতা $12.73$ মিটার (প্রায়)।
:::
:::

::: warn
মইয়ের দৈর্ঘ্য $18$ মিটারকে মাটির দূরত্ব ভেবে $\tan45^\circ=\dfrac{h}{18}$ লিখলে উত্তর আসে $18$, যা ভুল। দেওয়াল কখনো হেলানো মইয়ের সমান উঁচু হতে পারে না, কারণ অতিভুজই সবচেয়ে বড় বাহু।
:::

### অবনতি কোণ দেওয়া থাকলে

অবনতি কোণ পড়ে সমকোণী ত্রিভুজের বাইরে, উপরের বিন্দু দিয়ে যাওয়া ভূমির সমান্তরাল রেখার সাথে। তাই ১০.১-এর মতো একান্তর কোণ দিয়ে আগে মানটি নিচের বিন্দুর উন্নতি কোণে নামিয়ে আনো, তারপর অনুপাত নাও।

::: example উদাহরণ ৪
ঝড়ে হেলে পড়া একটি গাছকে গোড়া থেকে $7$ মিটার উচ্চতায় একটি খুঁটি ঠেস দিয়ে সোজা করা হলো। মাটিতে খুঁটির স্পর্শবিন্দুর অবনতি কোণ $30^\circ$ হলে, খুঁটিটির দৈর্ঘ্য কত?

::: sol
::: fig চিত্র: $\angle DBC$ অবনতি কোণ; $\angle ACB=\angle DBC$ (একান্তর কোণ)
<svg viewBox="0 0 380 245" width="340" class="anim">
<ellipse cx="260" cy="42" rx="30" ry="28" class="fillC sC thin s1"/>
<line x1="50" y1="210" x2="310" y2="210" pathLength="1" class="draw thin s1"/>
<line x1="260" y1="210" x2="260" y2="45" pathLength="1" class="draw thick s1"/>
<text x="262" y="229" class="lbl s1" text-anchor="middle">A</text>
<text x="273" y="115" class="lbl s1" text-anchor="middle">B</text>
<text x="272" y="166" class="bn s1" text-anchor="start">7 মিটার</text>
<line x1="260" y1="110" x2="86.8" y2="210" pathLength="1" class="draw thick hl s2"/>
<text x="82.8" y="229" class="lbl s2" text-anchor="middle">C</text>
<text x="160" y="152" class="bn tB s2" text-anchor="end"><tspan class="lbl">x</tspan> মিটার</text>
<line x1="260" y1="110" x2="65" y2="110" class="dash aux s3"/>
<text x="53" y="115" class="lbl s3" text-anchor="middle">D</text>
<path d="M 212 110 A 48 48 0 0 0 218.4 134" class="arc s4"/>
<text x="196.2" y="132.1" class="num s4" text-anchor="middle">30°</text>
<path d="M 134.8 210 A 48 48 0 0 0 128.4 186" class="arc s5"/>
<text x="150.5" y="197.9" class="num s5" text-anchor="middle">30°</text>
<path d="M 249 210 L 249 199 L 260 199" class="thin s5"/>
<circle cx="260" cy="210" r="2.5" class="dot"/>
<circle cx="260" cy="110" r="2.5" class="dot"/>
<circle cx="86.8" cy="210" r="2.5" class="dot"/>
</svg>
:::

ধরি, খুঁটির দৈর্ঘ্য $BC=x$ মিটার। গাছের গোড়া $A$, ঠেস দেওয়ার বিন্দু $B$, $AB=7$ মিটার। $BD$ ভূমির সমান্তরাল, তাই অবনতি কোণ $\angle DBC=30^\circ$।

$DB\parallel CA$ এবং $BC$ তাদের ছেদক, সুতরাং $\angle ACB=\angle DBC=30^\circ$ [একান্তর কোণ]।

সমকোণী $\triangle ABC$-এ লম্ব $AB$ জানা, অতিভুজ $BC$ চাই:

$$\begin{aligned}
\sin30^\circ &= \frac{AB}{BC} \\
\frac12 &= \frac{7}{x} \\
x &= 14
\end{aligned}$$

**উত্তর:** খুঁটিটির দৈর্ঘ্য $14$ মিটার।
:::
:::

::: warn
অবনতি কোণ $30^\circ$-কে খাড়া রেখার সাথের কোণ $\angle ABC$ ভেবো না। এখানে $\angle ABC=90^\circ-30^\circ=60^\circ$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২০০)
চিত্রে অবনতি $\angle CAE=60^\circ$, উন্নতি $\angle ADB=30^\circ$, $AC=36$ মিটার, $AB\perp DC$ এবং $D, B, C$ একই সরলরেখায় অবস্থিত। $AB$, $AD$ ও $CD$ বাহুর দৈর্ঘ্য নির্ণয় করো।

::: sol
::: fig চিত্র: $\angle CAE=60^\circ$, $\angle ADB=30^\circ$, $AC=36$ মিটার
<svg viewBox="0 0 395 235" width="280" class="anim">
<line x1="30.2" y1="200" x2="307.3" y2="200" pathLength="1" class="draw s1"/>
<line x1="238" y1="200" x2="238" y2="80" pathLength="1" class="draw s1"/>
<text x="28.2" y="220" class="lbl s1" text-anchor="middle">D</text>
<text x="238" y="220" class="lbl s1" text-anchor="middle">B</text>
<text x="309.3" y="220" class="lbl s1" text-anchor="middle">C</text>
<text x="234" y="70" class="lbl s1" text-anchor="middle">A</text>
<line x1="238" y1="80" x2="370" y2="80" class="dash aux s2"/>
<text x="382" y="85" class="lbl s2" text-anchor="middle">E</text>
<line x1="238" y1="80" x2="307.3" y2="200" pathLength="1" class="draw hl s3"/>
<text x="286" y="150" class="bn s3" text-anchor="start">36 মিটার</text>
<path d="M 264 80 A 26 26 0 0 1 251 102.5" class="arc s3"/>
<text x="277" y="107.5" class="num s3" text-anchor="middle">60°</text>
<path d="M 297.3 182.7 A 20 20 0 0 0 287.3 200" class="arc s4"/>
<text x="276.1" y="187" class="num s4" text-anchor="middle">60°</text>
<line x1="30.2" y1="200" x2="238" y2="80" pathLength="1" class="draw aux s5"/>
<path d="M 74.2 200 A 44 44 0 0 0 68.3 178" class="arc s5"/>
<text x="90" y="189" class="num s5" text-anchor="middle">30°</text>
<path d="M 227 200 L 227 189 L 238 189" class="thin s4"/>
<circle cx="238" cy="80" r="2.5" class="dot"/>
<circle cx="238" cy="200" r="2.5" class="dot"/>
<circle cx="307.3" cy="200" r="2.5" class="dot"/>
<circle cx="30.2" cy="200" r="2.5" class="dot"/>
</svg>
:::

$AE\parallel DC$ এবং $AC$ ছেদক, তাই $\angle ACB=\angle CAE=60^\circ$ [একান্তর কোণ]।

**$AB$ নির্ণয়:** সমকোণী $\triangle ABC$-এ,

$$\begin{aligned}
\sin60^\circ &= \frac{AB}{AC} \\
\frac{\sqrt3}{2} &= \frac{AB}{36} \\
AB &= \frac{36\sqrt3}{2}=18\sqrt3 \approx 31.177
\end{aligned}$$

**$AD$ নির্ণয়:** সমকোণী $\triangle ABD$-এ,

$$\begin{aligned}
\sin30^\circ &= \frac{AB}{AD} \\
\frac12 &= \frac{18\sqrt3}{AD} \\
AD &= 36\sqrt3 \approx 62.354
\end{aligned}$$

**$CD$ নির্ণয়:** $CD=BC+BD$, তাই দুটি অংশ আলাদা করে বের করি।

$$\begin{aligned}
\cos60^\circ=\frac{BC}{AC} &\;\Rightarrow\; \frac12=\frac{BC}{36} \;\Rightarrow\; BC=18 \\
\tan30^\circ=\frac{AB}{BD} &\;\Rightarrow\; \frac{1}{\sqrt3}=\frac{18\sqrt3}{BD} \;\Rightarrow\; BD=18\sqrt3\times\sqrt3=54 \\
\therefore CD &= 18+54=72
\end{aligned}$$

**উত্তর:** $AB=31.18$ মিটার (প্রায়), $AD=62.35$ মিটার (প্রায়), $CD=72$ মিটার।
:::
:::

::: tip
$\triangle ACD$-এ $\angle D=30^\circ$ ও $\angle C=60^\circ$, তাই $\angle CAD=90^\circ$। ফলে পিথাগোরাস দিয়ে মিলিয়ে নেওয়া যায়: $AC^2+AD^2=1296+3888=5184=72^2=CD^2$।
:::
