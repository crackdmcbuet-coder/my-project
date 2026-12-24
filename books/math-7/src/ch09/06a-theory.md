## ৯.৩ ত্রিভুজ অঙ্কন

### ত্রিভুজ আঁকতে কী কী জানা লাগে

::: concept বন্ধুকে ফোনে ত্রিভুজ বোঝানো
তোমার খাতায় একটি ত্রিভুজ আঁকা আছে। বন্ধু ফোনের ওপারে, সে ছবিটি দেখতে পাচ্ছে না। কতটুকু মাপ বললে সে **হুবহু একই** ত্রিভুজ আঁকতে পারবে?

- শুধু বললে “একটি বাহু $5$ সেমি” — সে হাজার রকম ত্রিভুজ আঁকতে পারে।
- বললে “বাহু তিনটি $5$, $4$ ও $3$ সেমি” — এবার সবার আঁকা ত্রিভুজ একই মাপের হবে।

অর্থাৎ সব মাপ বলার দরকার নেই; **ঠিকমতো বাছাই করা তিনটি মাপই** যথেষ্ট।
:::

::: tree ত্রিভুজের ছয়টি অংশ
- **ত্রিভুজ $ABC$**
  - **তিনটি বাহু** — $BC=a,\ CA=b,\ AB=c$
  - **তিনটি কোণ** — $\angle A,\ \angle B,\ \angle C$
:::

বাহুর নাম মনে রাখার উপায়: $\angle A$ এর বিপরীত বাহু $a$, $\angle B$ এর বিপরীত বাহু $b$, $\angle C$ এর বিপরীত বাহু $c$।

::: cards যে ছয় রকম উপাত্ত থেকে ত্রিভুজ আঁকা যায়
- **১. তিনটি বাহু**
  $a,\ b,\ c$ — সম্পাদ্য ১
- **২. দুটি বাহু ও অন্তর্ভুক্ত কোণ**
  $a,\ b,\ \angle C$ — সম্পাদ্য ২
- **৩. একটি বাহু ও সংলগ্ন দুটি কোণ**
  $a,\ \angle B,\ \angle C$ — সম্পাদ্য ৩
- **৪. দুটি কোণ ও একটির বিপরীত বাহু**
  $\angle A,\ \angle B,\ a$ — সম্পাদ্য ৪
- **৫. দুটি বাহু ও একটির বিপরীত কোণ**
  $b,\ c,\ \angle B$ — সম্পাদ্য ৫
- **৬. সমকোণী ত্রিভুজের অতিভুজ ও আরেকটি বাহু বা কোণ**
  সমকোণটি আগে থেকেই জানা — সম্পাদ্য ৬
:::

**দুটি শব্দ চিনে নাও।** দুটি বাহু যে কোণটি তৈরি করে, সেটি তাদের **অন্তর্ভুক্ত কোণ**; যেমন $BC$ ও $CA$ এর অন্তর্ভুক্ত কোণ $\angle C$। একটি বাহুর দুই প্রান্তের দুটি কোণ তার **সংলগ্ন কোণ**; যেমন $BC$ এর সংলগ্ন কোণ $\angle B$ ও $\angle C$।

::: warn তিনটি কোণ জানলেই ত্রিভুজ নির্দিষ্ট হয় না
তিনটি কোণ একই রেখে ছোট ত্রিভুজও আঁকা যায়, বড় ত্রিভুজও। তাই উপাত্তের মধ্যে **অন্তত একটি বাহু** থাকতেই হবে।

::: fig চিত্র: কোণ তিনটি একই, কিন্তু ত্রিভুজ দুটি আলাদা মাপের
<svg viewBox="0 0 290 140" width="290">
<polygon points="50.9,73.4 24.0,120.0 90.0,120.0" class="fillA" stroke="none"/>
<line x1="50.9" y1="73.4" x2="24.0" y2="120.0" class=""/>
<line x1="24.0" y1="120.0" x2="90.0" y2="120.0" class=""/>
<line x1="90.0" y1="120.0" x2="50.9" y2="73.4" class=""/>
<path d="M 37.5 120.0 A 13.5 13.5 0 0 0 30.8 108.3" class="arc"/>
<path d="M 81.3 109.7 A 13.5 13.5 0 0 0 76.5 120.0" class="arc"/>
<path d="M 44.9 83.8 A 12.0 12.0 0 0 0 58.6 82.6" class="arc"/>
<text x="46.1" y="111.2" class="num small" text-anchor="middle">60°</text>
<text x="66.9" y="113.2" class="num small" text-anchor="middle">50°</text>
<text x="53.0" y="101.3" class="num small" text-anchor="middle">70°</text>
<polygon points="186.4,31.0 135.0,120.0 261.0,120.0" class="fillB" stroke="none"/>
<line x1="186.4" y1="31.0" x2="135.0" y2="120.0" class=""/>
<line x1="135.0" y1="120.0" x2="261.0" y2="120.0" class=""/>
<line x1="261.0" y1="120.0" x2="186.4" y2="31.0" class=""/>
<path d="M 148.5 120.0 A 13.5 13.5 0 0 0 141.8 108.3" class="arc"/>
<path d="M 252.3 109.7 A 13.5 13.5 0 0 0 247.5 120.0" class="arc"/>
<path d="M 180.4 41.4 A 12.0 12.0 0 0 0 194.1 40.2" class="arc"/>
<text x="157.1" y="111.2" class="num small" text-anchor="middle">60°</text>
<text x="237.9" y="113.2" class="num small" text-anchor="middle">50°</text>
<text x="188.4" y="59.0" class="num small" text-anchor="middle">70°</text>
</svg>
:::
:::

### শুরুর আগে দুটি কৌশল মনে করি

প্রায় সব সম্পাদ্যেই কম্পাস ও রুলার দিয়ে একটি কোণ “নকল” করতে হয়, আর সম্পাদ্য ৬-এ লম্ব আঁকতে হয়।

::: steps কৌশল ১: প্রদত্ত কোণের সমান কোণ আঁকা
1. **মূল কোণে চাপ:** $\angle x$ এর শীর্ষ $O$ কে কেন্দ্র করে যেকোনো ব্যাসার্ধে চাপ আঁকো। চাপটি দুই বাহুকে $P$ ও $Q$ বিন্দুতে কাটে।
2. **নতুন রশ্মিতে একই চাপ:** একটি রশ্মি $BD$ নাও। কম্পাসের ফাঁক না বদলে $B$ কে কেন্দ্র করে চাপ আঁকো; এটি $BD$ কে $M$ বিন্দুতে কাটে।
3. **ফাঁক মেপে নাও:** এবার কম্পাসের ফাঁক $PQ$ এর সমান করো। $M$ কে কেন্দ্র করে আগের চাপটিকে $N$ বিন্দুতে কাটো।
4. **যোগ করো:** $B$ থেকে $N$ এর মধ্য দিয়ে রশ্মি $BE$ আঁকো। $\angle DBE=\angle x$।
:::

::: fig চিত্র: $\angle x$ এর সমান করে $\angle DBE$ আঁকা
<svg viewBox="0 0 400 160" width="400" class="anim">
<line x1="22.0" y1="135.0" x2="137.6" y2="135.0" class=""/>
<line x1="22.0" y1="135.0" x2="106.2" y2="41.5" class=""/>
<text x="12.0" y="145.0" class="lbl" text-anchor="middle">O</text>
<path d="M 86.4 140.6 A 64.6 64.6 0 0 0 59.1 82.1" pathLength="1" class="arc draw s1"/>
<text x="95.6" y="150.0" class="lbl s1" text-anchor="middle">P</text>
<text x="55.2" y="82.0" class="lbl s1" text-anchor="middle">Q</text>
<text x="46.8" y="127.9" class="lbl" text-anchor="middle">x</text>
<line x1="86.6" y1="135.0" x2="65.2" y2="87.0" class="dash aux s4"/>
<line x1="220.0" y1="135.0" x2="376.4" y2="135.0" class="arrow s2"/>
<text x="210.0" y="145.0" class="lbl s2" text-anchor="middle">B</text>
<text x="388.4" y="143.0" class="lbl s2" text-anchor="middle">D</text>
<path d="M 284.4 140.6 A 64.6 64.6 0 0 0 252.3 79.1" pathLength="1" class="arc draw s3"/>
<text x="293.6" y="150.0" class="lbl s3" text-anchor="middle">M</text>
<path d="M 275.5 83.2 A 52.6 52.6 0 0 0 252.2 93.6" pathLength="1" class="arc draw s5"/>
<line x1="284.6" y1="135.0" x2="263.2" y2="87.0" class="dash aux s5"/>
<text x="251.2" y="83.0" class="lbl s5" text-anchor="middle">N</text>
<line x1="220.0" y1="135.0" x2="304.2" y2="41.5" pathLength="1" class="hl s6 draw"/>
<text x="314.2" y="43.5" class="lbl s6" text-anchor="middle">E</text>
<text x="244.8" y="127.9" class="lbl s7" text-anchor="middle">x</text>
</svg>
:::

কেন সমান হয়? $OP=BM$, $OQ=BN$ এবং $PQ=MN$। তিন বাহু সমান বলে $\triangle OPQ$ ও $\triangle BMN$ হুবহু একই ত্রিভুজ, তাই কোণও একই।

::: steps কৌশল ২: রেখার $B$ বিন্দুতে লম্ব আঁকা
1. **দুই পাশে সমান দাগ:** $B$ কে কেন্দ্র করে একই ব্যাসার্ধে রেখাটির দুই পাশে $P$ ও $Q$ বিন্দু কাটো। ফলে $BP=BQ$।
2. **দুটি চাপ:** $BP$ এর চেয়ে বড় ব্যাসার্ধ নিয়ে $P$ ও $Q$ কে কেন্দ্র করে রেখার একই পাশে দুটি চাপ আঁকো।
3. **যোগ করো:** $B$ থেকে চাপ দুটির ছেদবিন্দুর মধ্য দিয়ে $BE$ আঁকো। $BE\perp BD$।
:::

::: fig চিত্র: $B$ বিন্দুতে $BD$ এর ওপর লম্ব $BE$
<svg viewBox="0 0 290 175" width="290" class="anim">
<line x1="46.0" y1="150.0" x2="270.0" y2="150.0" class=""/>
<circle cx="150.0" cy="150.0" r="2.5" class="dot"/>
<text x="150.0" y="168.0" class="lbl" text-anchor="middle">B</text>
<text x="280.0" y="154.0" class="lbl" text-anchor="middle">D</text>
<path d="M 102.7 141.7 A 48.0 48.0 0 0 0 102.7 158.3" pathLength="1" class="arc draw s1"/>
<path d="M 197.3 158.3 A 48.0 48.0 0 0 0 197.3 141.7" pathLength="1" class="arc draw s1"/>
<text x="93.0" y="168.0" class="lbl s1" text-anchor="middle">P</text>
<text x="207.0" y="168.0" class="lbl s1" text-anchor="middle">Q</text>
<path d="M 164.3 93.6 A 84.0 84.0 0 0 0 133.3 72.0" pathLength="1" class="arc draw s2"/>
<path d="M 166.7 72.0 A 84.0 84.0 0 0 0 135.7 93.6" pathLength="1" class="arc draw s3"/>
<line x1="150.0" y1="150.0" x2="150.0" y2="34.0" pathLength="1" class="hl s4 draw"/>
<text x="162.0" y="42.0" class="lbl s4" text-anchor="middle">E</text>
<path d="M161.2 150.0 L161.2 138.8 L150.0 138.8" class="thin s5"/>
</svg>
:::

::: tip কম্পাস নাকি চাঁদা?
কোণটি **এঁকে** দেওয়া থাকলে কম্পাস দিয়ে নকল করো। কোণের **মান** (যেমন $50^\circ$) দেওয়া থাকলে চাঁদা দিয়ে কোণটি এঁকে নাও। পেনসিলের মাথা সরু রাখো এবং অঙ্কনের চাপগুলো মুছে ফেলো না — চাপই দেখায় তুমি কীভাবে এঁকেছ।
:::

::: steps যেকোনো ত্রিভুজ আঁকার সাধারণ পথ
1. **খসড়া আঁকো:** হাতে একটি আনুমানিক ত্রিভুজ এঁকে জানা মাপগুলো বসাও। কোন কোণটি কোথায়, তা পরিষ্কার হবে।
2. **শর্ত যাচাই করো:** এই মাপে ত্রিভুজ আদৌ সম্ভব কি না দেখো।
3. **ভূমি বসাও:** একটি রশ্মি $BD$ থেকে জানা বাহুর সমান অংশ কেটে নাও।
4. **তৃতীয় শীর্ষ খোঁজো:** চাপ বা কোণের রশ্মি যেখানে ছেদ করে, সেটিই তৃতীয় শীর্ষ।
5. **মিলিয়ে দেখো:** আঁকা শেষে বাহু ও কোণ মেপে উপাত্তের সাথে মেলাও।
:::

### সম্পাদ্য ১: তিনটি বাহু দেওয়া আছে

::: concept দুটি দড়ির মিলনস্থল
মাটিতে দুটি খুঁটি $B$ ও $C$। $B$ খুঁটিতে একটি দড়ি, $C$ খুঁটিতে আরেকটি দড়ি বাঁধা। দুটি দড়ি টানটান করে মাথা দুটি এক জায়গায় আনলে যে বিন্দু পাওয়া যায়, সেটিই ত্রিভুজের তৃতীয় শীর্ষ। কম্পাসের চাপ ঠিক এই কাজটিই করে: চাপের প্রতিটি বিন্দু কেন্দ্র থেকে সমান দূরে।
:::

::: formula সম্পাদ্য ১
কোনো ত্রিভুজের তিনটি বাহু $a,\ b,\ c$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

**শর্ত:** যেকোনো দুটি বাহুর যোগফল তৃতীয়টির চেয়ে বড় — $a+b>c,\ \ b+c>a,\ \ c+a>b$।
:::

::: fig চিত্র: সম্পাদ্য ১ — বাঁয়ে প্রদত্ত বাহু, ডানে অঙ্কন
<svg viewBox="0 0 470 165" width="470" class="anim">
<line x1="26.0" y1="22.0" x2="196.0" y2="22.0" class="thick"/>
<text x="14.0" y="25.0" class="lbl" text-anchor="middle">a</text>
<line x1="26.0" y1="42.0" x2="148.4" y2="42.0" class="thick"/>
<text x="14.0" y="45.0" class="lbl" text-anchor="middle">b</text>
<line x1="26.0" y1="62.0" x2="175.6" y2="62.0" class="thick"/>
<text x="14.0" y="65.0" class="lbl" text-anchor="middle">c</text>
<polygon points="336.8,35.2 230.0,140.0 400.0,140.0" class="fillA s7" stroke="none"/>
<line x1="230.0" y1="140.0" x2="437.4" y2="140.0" class="arrow s1"/>
<text x="220.0" y="152.0" class="lbl s1" text-anchor="middle">B</text>
<text x="445.4" y="158.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 398.8 159.9 A 170.0 170.0 0 0 0 398.8 120.1" pathLength="1" class="arc draw s2"/>
<text x="409.0" y="158.0" class="lbl s2" text-anchor="middle">C</text>
<text x="315.0" y="159.0" class="lbl s2" text-anchor="middle">a</text>
<path d="M 358.9 64.1 A 149.6 149.6 0 0 0 308.2 12.5" pathLength="1" class="arc draw s3"/>
<path d="M 364.0 23.0 A 122.4 122.4 0 0 0 313.3 53.6" pathLength="1" class="arc draw s4"/>
<circle cx="336.8" cy="35.2" r="2.5" class="dot s4"/>
<text x="336.8" y="22.2" class="lbl s4" text-anchor="middle">A</text>
<line x1="230.0" y1="140.0" x2="336.8" y2="35.2" pathLength="1" class="hl s5 draw"/>
<line x1="400.0" y1="140.0" x2="336.8" y2="35.2" pathLength="1" class="hl s6 draw"/>
<text x="272.2" y="80.2" class="lbl s5" text-anchor="middle">c</text>
<text x="382.1" y="83.3" class="lbl s6" text-anchor="middle">b</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. যেকোনো রশ্মি $BD$ আঁকি। $BD$ থেকে $a$ এর সমান করে $BC$ অংশ কাটি।
2. $B$ কে কেন্দ্র করে $c$ এর সমান ব্যাসার্ধে এবং $C$ কে কেন্দ্র করে $b$ এর সমান ব্যাসার্ধে $BC$ এর **একই পাশে** দুটি চাপ আঁকি। চাপ দুটি $A$ বিন্দুতে ছেদ করে।
3. $A,B$ এবং $A,C$ যোগ করি। $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC=a$ | $BD$ থেকে $a$ এর সমান করে কাটা |
| ২. $AB=c$ | $A$ বিন্দুটি $B$ কেন্দ্রিক $c$ ব্যাসার্ধের চাপে আছে |
| ৩. $AC=b$ | $A$ বিন্দুটি $C$ কেন্দ্রিক $b$ ব্যাসার্ধের চাপে আছে |
| ৪. $\therefore \triangle ABC$ এর বাহু তিনটি $a,\ b,\ c$ | ধাপ ১, ২ ও ৩ **(প্রমাণিত)** |

::: warn কোন চাপ কোন কেন্দ্র থেকে?
$c$ হলো $AB$, তাই $c$ ব্যাসার্ধের চাপ $B$ থেকে; $b$ হলো $AC$, তাই $b$ ব্যাসার্ধের চাপ $C$ থেকে। উল্টে ফেললে শীর্ষের নামের সাথে বাহুর মাপ মিলবে না।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩৭)
**১.** $8$ সেমি, $5$ সেমি ও $6$ সেমি বাহুবিশিষ্ট একটি ত্রিভুজ আঁকো।

**২.** $12$ সেমি, $5$ সেমি ও $6$ সেমি বাহুবিশিষ্ট একটি ত্রিভুজ আঁকার চেষ্টা করো। চেষ্টা সফল হলো কি?

::: sol
**(১)** আগে যাচাই করি: সবচেয়ে বড় বাহু $8$, আর $5+6=11>8$। তাই ত্রিভুজ আঁকা যাবে।

::: fig চিত্র: $8$, $5$ ও $6$ সেমি বাহুর ত্রিভুজ
<svg viewBox="0 0 340 185" width="340" class="anim">
<polygon points="164.6,42.6 24.0,155.0 264.0,155.0" class="fillA s7" stroke="none"/>
<line x1="24.0" y1="155.0" x2="297.0" y2="155.0" class="arrow s1"/>
<text x="14.0" y="167.0" class="lbl s1" text-anchor="middle">B</text>
<text x="305.0" y="173.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 263.4 172.6 A 240.0 240.0 0 0 0 263.4 137.4" pathLength="1" class="arc draw s2"/>
<text x="273.0" y="173.0" class="lbl s2" text-anchor="middle">C</text>
<text x="144.0" y="174.0" class="num s2" text-anchor="middle">8 সেমি</text>
<path d="M 187.6 80.0 A 180.0 180.0 0 0 0 133.3 12.0" pathLength="1" class="arc draw s3"/>
<path d="M 194.8 21.9 A 150.0 150.0 0 0 0 140.4 70.0" pathLength="1" class="arc draw s4"/>
<circle cx="164.6" cy="42.6" r="2.5" class="dot s4"/>
<text x="164.6" y="29.6" class="lbl s4" text-anchor="middle">A</text>
<line x1="24.0" y1="155.0" x2="164.6" y2="42.6" pathLength="1" class="hl s5 draw"/>
<line x1="264.0" y1="155.0" x2="164.6" y2="42.6" pathLength="1" class="hl s6 draw"/>
<text x="75.6" y="79.4" class="num s5" text-anchor="middle">6 সেমি</text>
<text x="236.8" y="82.9" class="num s6" text-anchor="middle">5 সেমি</text>
</svg>
:::

1. রশ্মি $BD$ থেকে $BC=8$ সেমি কাটি।
2. $B$ কেন্দ্র করে $6$ সেমি এবং $C$ কেন্দ্র করে $5$ সেমি ব্যাসার্ধে $BC$ এর একই পাশে দুটি চাপ আঁকি। চাপ দুটি $A$ বিন্দুতে কাটে।
3. $A,B$ ও $A,C$ যোগ করি। $\triangle ABC$-এ $BC=8$, $AB=6$, $CA=5$ সেমি। এটিই নির্ণেয় ত্রিভুজ।

**(২)** একইভাবে $BC=12$ সেমি নিয়ে $B$ থেকে $6$ সেমি ও $C$ থেকে $5$ সেমি ব্যাসার্ধে চাপ আঁকি।

::: fig চিত্র: $12$, $5$ ও $6$ সেমি — চাপ দুটি মেলে না
<svg viewBox="0 0 385 170" width="385" class="anim">
<line x1="22.0" y1="125.0" x2="358.0" y2="125.0" pathLength="1" class="s1 draw"/>
<text x="13.0" y="139.0" class="lbl s1" text-anchor="middle">B</text>
<text x="367.0" y="139.0" class="lbl s1" text-anchor="middle">C</text>
<text x="190.0" y="163.0" class="num s1" text-anchor="middle">12 সেমি</text>
<path d="M 188.7 145.5 A 168.0 168.0 0 0 0 146.8 12.6" pathLength="1" class="arc draw s2"/>
<path d="M 254.0 31.3 A 140.0 140.0 0 0 0 219.0 142.1" pathLength="1" class="arc draw s3"/>
<line x1="22.0" y1="125.0" x2="159.6" y2="28.6" class="dash aux s2"/>
<line x1="358.0" y1="125.0" x2="243.3" y2="44.7" class="dash aux s3"/>
<text x="83.9" y="71.0" class="num s2" text-anchor="middle">6 সেমি</text>
<text x="307.5" y="79.0" class="num s3" text-anchor="middle">5 সেমি</text>
<line x1="190.0" y1="125.0" x2="218.0" y2="125.0" pathLength="1" class="thick hl s4 draw"/>
<text x="204.0" y="11.0" class="bn tB s4" text-anchor="middle">1 সেমি ফাঁক</text>
<line x1="204.0" y1="20.0" x2="204.0" y2="118.0" class="thin arrow s4"/>
</svg>
:::

না, চেষ্টা সফল হলো না। চাপ দুটি পরস্পরকে কোথাও ছেদ করে না, তাই $A$ বিন্দু পাওয়া যায় না।

**কারণ:** $5+6=11$, যা $12$ এর চেয়ে ছোট। বাহু দুটিকে $BC$ এর ওপর একদম শুইয়ে দিলেও মাঝে $12-11=1$ সেমি ফাঁক থেকে যায়।

**উত্তর:** (১) ত্রিভুজটি আঁকা হলো; (২) এই মাপে কোনো ত্রিভুজ আঁকা সম্ভব নয়।
:::
:::

::: formula মন্তব্য: কখন তিন বাহু দিয়ে ত্রিভুজ হয়
প্রদত্ত বাহুগুলোর **যেকোনো দুটির** দৈর্ঘ্যের যোগফল তৃতীয়টির চেয়ে বড় হতে হবে। তবেই ত্রিভুজটি আঁকা সম্ভব।
:::

::: tip এক ধাক্কায় যাচাই
তিনবার যোগ করার দরকার নেই। শুধু **ছোট দুটি** বাহু যোগ করে **সবচেয়ে বড়টির** সাথে তুলনা করো। যোগফল বড় হলেই ত্রিভুজ হবে; সমান বা ছোট হলে হবে না।
:::

### সম্পাদ্য ২: দুটি বাহু ও তাদের অন্তর্ভুক্ত কোণ

::: concept কাঁচির মতো ভাবো
কাঁচির দুটি ফলা হলো দুটি বাহু, আর ফলা দুটির মাঝের ফাঁক হলো অন্তর্ভুক্ত কোণ। ফলার মাপ ও ফাঁক ঠিক থাকলে মাথা দুটির দূরত্ব আপনাআপনি ঠিক হয়ে যায়। সেই দূরত্বই তৃতীয় বাহু।
:::

::: formula সম্পাদ্য ২
কোনো ত্রিভুজের দুটি বাহু $a,\ b$ এবং তাদের অন্তর্ভুক্ত কোণ $\angle x$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।
:::

::: fig চিত্র: সম্পাদ্য ২ — বাঁয়ে প্রদত্ত উপাত্ত, ডানে অঙ্কন
<svg viewBox="0 0 470 185" width="470" class="anim">
<line x1="26.0" y1="22.0" x2="189.2" y2="22.0" class="thick"/>
<text x="14.0" y="25.0" class="lbl" text-anchor="middle">a</text>
<line x1="26.0" y1="42.0" x2="151.8" y2="42.0" class="thick"/>
<text x="14.0" y="45.0" class="lbl" text-anchor="middle">b</text>
<line x1="18.0" y1="134.0" x2="80.0" y2="134.0" class=""/>
<line x1="18.0" y1="134.0" x2="53.6" y2="83.2" class=""/>
<path d="M 48.5 136.7 A 30.6 30.6 0 0 0 31.4 106.5" class="arc"/>
<path d="M 41.5 106.6 A 28.3 28.3 0 0 0 30.2 112.5" class="arc"/>
<text x="34.3" y="129.5" class="lbl" text-anchor="middle">x</text>
<polygon points="323.0,57.0 232.0,160.0 395.2,160.0" class="fillA s8" stroke="none"/>
<line x1="232.0" y1="160.0" x2="429.2" y2="160.0" class="arrow s1"/>
<text x="222.0" y="172.0" class="lbl s1" text-anchor="middle">B</text>
<text x="437.2" y="178.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 394.0 179.9 A 163.2 163.2 0 0 0 394.0 140.1" pathLength="1" class="arc draw s2"/>
<text x="404.2" y="178.0" class="lbl s2" text-anchor="middle">C</text>
<text x="313.6" y="179.0" class="lbl s2" text-anchor="middle">a</text>
<path d="M 381.8 132.5 A 30.6 30.6 0 0 0 364.7 162.7" pathLength="1" class="arc draw s3"/>
<path d="M 383.0 138.5 A 28.3 28.3 0 0 0 371.7 132.6" pathLength="1" class="arc draw s4"/>
<text x="379.5" y="155.8" class="lbl s4" text-anchor="middle">x</text>
<line x1="395.2" y1="160.0" x2="308.4" y2="36.1" pathLength="1" class="s5 draw"/>
<text x="297.4" y="38.1" class="lbl s5" text-anchor="middle">E</text>
<path d="M 342.0 46.0 A 125.8 125.8 0 0 0 306.2 71.0" pathLength="1" class="arc draw s6"/>
<text x="337.0" y="55.0" class="lbl s6" text-anchor="middle">A</text>
<circle cx="323.0" cy="57.0" r="2.5" class="dot s6"/>
<text x="372.2" y="103.3" class="lbl s6" text-anchor="middle">b</text>
<line x1="232.0" y1="160.0" x2="323.0" y2="57.0" pathLength="1" class="hl s7 draw"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. যেকোনো রশ্মি $BD$ থেকে $a$ এর সমান করে $BC$ নিই।
2. $BC$ রেখাংশের $C$ বিন্দুতে $\angle x$ এর সমান করে $\angle BCE$ আঁকি।
3. $CE$ থেকে $b$ এর সমান করে $CA$ কাটি। $A,B$ যোগ করি। $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC=a$ এবং $CA=b$ | অঙ্কন অনুসারে |
| ২. $\angle ACB=\angle BCE=\angle x$ | $A$ বিন্দুটি $CE$ এর ওপর আছে |
| ৩. $BC$ ও $CA$ এর অন্তর্ভুক্ত কোণ $\angle ACB$ | দুটি বাহুই $C$ বিন্দুতে মিলেছে |
| ৪. $\therefore \triangle ABC$-ই নির্দিষ্ট ত্রিভুজ | ধাপ ১, ২ ও ৩ **(প্রমাণিত)** |

::: warn
কোণটি অবশ্যই দুই বাহুর **মিলনবিন্দুতে** আঁকবে। $BC=a$ ও $CA=b$ নিলে মিলনবিন্দু $C$; তাই কোণ বসবে $C$-তে, $B$-তে নয়।
:::

::: example উদাহরণ: $5$ সেমি, $4$ সেমি ও অন্তর্ভুক্ত কোণ $50^\circ$
একটি ত্রিভুজের দুটি বাহু $5$ সেমি ও $4$ সেমি এবং তাদের অন্তর্ভুক্ত কোণ $50^\circ$। ত্রিভুজটি আঁকো।

::: sol
::: fig চিত্র: $BC=5$ সেমি, $CA=4$ সেমি, $\angle C=50^\circ$
<svg viewBox="0 0 260 185" width="260" class="anim">
<polygon points="106.6,50.8 24.0,155.0 194.0,155.0" class="fillA s8" stroke="none"/>
<line x1="24.0" y1="155.0" x2="228.0" y2="155.0" class="arrow s1"/>
<text x="14.0" y="167.0" class="lbl s1" text-anchor="middle">B</text>
<text x="236.0" y="173.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 192.7 175.7 A 170.0 170.0 0 0 0 192.7 134.3" pathLength="1" class="arc draw s2"/>
<text x="203.0" y="173.0" class="lbl s2" text-anchor="middle">C</text>
<text x="109.0" y="174.0" class="num s2" text-anchor="middle">5 সেমি</text>
<path d="M 180.0 131.7 A 27.2 27.2 0 0 0 166.9 157.4" pathLength="1" class="arc draw s3"/>
<path d="M 181.0 136.9 A 23.0 23.0 0 0 0 171.6 132.5" pathLength="1" class="arc draw s4"/>
<text x="156.4" y="141.5" class="num s4" text-anchor="middle">50°</text>
<line x1="194.0" y1="155.0" x2="90.2" y2="31.3" pathLength="1" class="s5 draw"/>
<text x="79.2" y="33.3" class="lbl s5" text-anchor="middle">E</text>
<path d="M 126.0 37.2 A 136.0 136.0 0 0 0 89.8 67.6" pathLength="1" class="arc draw s6"/>
<text x="120.6" y="48.8" class="lbl s6" text-anchor="middle">A</text>
<circle cx="106.6" cy="50.8" r="2.5" class="dot s6"/>
<text x="171.7" y="88.9" class="num s6" text-anchor="middle">4 সেমি</text>
<line x1="24.0" y1="155.0" x2="106.6" y2="50.8" pathLength="1" class="hl s7 draw"/>
</svg>
:::

1. রশ্মি $BD$ থেকে $BC=5$ সেমি কাটি।
2. $C$ বিন্দুতে $\angle BCE=50^\circ$ আঁকি।
3. $CE$ থেকে $CA=4$ সেমি কাটি এবং $A,B$ যোগ করি।

$\triangle ABC$-এ $BC=5$ সেমি, $CA=4$ সেমি, $\angle ACB=50^\circ$; তাই এটিই নির্ণেয় ত্রিভুজ।

**মিলিয়ে দেখো:** রুলার দিয়ে মাপলে $AB$ প্রায় $3.9$ সেমি হওয়ার কথা।
:::
:::

### সম্পাদ্য ৩: একটি বাহু ও তার সংলগ্ন দুটি কোণ

::: concept দুই পাড়ের দুটি টর্চ
$BC$ রেখাংশের দুই প্রান্তে দুজন টর্চ হাতে দাঁড়িয়ে। $B$ থেকে আলো যায় $\angle x$ কোণে, $C$ থেকে $\angle y$ কোণে। আলো দুটি যেখানে মেলে, সেটিই তৃতীয় শীর্ষ $A$।
:::

::: formula সম্পাদ্য ৩
কোনো ত্রিভুজের একটি বাহু $a$ এবং তার সংলগ্ন দুটি কোণ $\angle x,\ \angle y$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

**শর্ত:** $\angle x+\angle y$ দুই সমকোণ বা $180^\circ$ এর চেয়ে ছোট।
:::

::: fig চিত্র: সম্পাদ্য ৩ — বাঁয়ে প্রদত্ত উপাত্ত, ডানে অঙ্কন
<svg viewBox="0 0 470 190" width="470" class="anim">
<line x1="26.0" y1="22.0" x2="189.2" y2="22.0" class="thick"/>
<text x="14.0" y="25.0" class="lbl" text-anchor="middle">a</text>
<line x1="18.0" y1="114.0" x2="80.0" y2="114.0" class=""/>
<line x1="18.0" y1="114.0" x2="44.2" y2="57.8" class=""/>
<path d="M 45.1 116.4 A 27.2 27.2 0 0 0 25.5 87.9" class="arc"/>
<path d="M 35.4 86.4 A 29.2 29.2 0 0 0 24.4 93.5" class="arc"/>
<text x="31.8" y="109.2" class="lbl" text-anchor="middle">x</text>
<line x1="113.0" y1="114.0" x2="175.0" y2="114.0" class=""/>
<line x1="113.0" y1="114.0" x2="160.5" y2="74.1" class=""/>
<path d="M 140.1 116.4 A 27.2 27.2 0 0 0 130.8 93.5" class="arc"/>
<path d="M 137.9 95.5 A 18.6 18.6 0 0 0 130.1 98.4" class="arc"/>
<text x="128.3" y="112.4" class="lbl" text-anchor="middle">y</text>
<polygon points="277.9,66.6 232.0,165.0 395.2,165.0" class="fillA s9" stroke="none"/>
<line x1="232.0" y1="165.0" x2="429.2" y2="165.0" class="arrow s1"/>
<text x="222.0" y="177.0" class="lbl s1" text-anchor="middle">B</text>
<text x="437.2" y="183.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 394.3 182.1 A 163.2 163.2 0 0 0 394.3 147.9" pathLength="1" class="arc draw s2"/>
<text x="404.2" y="183.0" class="lbl s2" text-anchor="middle">C</text>
<text x="313.6" y="184.0" class="lbl s2" text-anchor="middle">a</text>
<path d="M 259.1 167.4 A 27.2 27.2 0 0 0 239.5 138.9" pathLength="1" class="arc draw s3"/>
<path d="M 249.4 137.4 A 29.2 29.2 0 0 0 238.4 144.5" pathLength="1" class="arc draw s4"/>
<text x="245.8" y="160.2" class="lbl s4" text-anchor="middle">x</text>
<line x1="232.0" y1="165.0" x2="289.4" y2="41.9" pathLength="1" class="hl s5 draw"/>
<text x="299.4" y="43.9" class="lbl s5" text-anchor="middle">E</text>
<path d="M 377.4 144.5 A 27.2 27.2 0 0 0 368.1 167.4" pathLength="1" class="arc draw s6"/>
<path d="M 378.1 149.4 A 18.6 18.6 0 0 0 370.3 146.5" pathLength="1" class="arc draw s7"/>
<text x="378.6" y="163.0" class="lbl s7" text-anchor="middle">y</text>
<line x1="395.2" y1="165.0" x2="257.1" y2="49.1" pathLength="1" class="hl s8 draw"/>
<text x="247.1" y="51.1" class="lbl s8" text-anchor="middle">F</text>
<circle cx="277.9" cy="66.6" r="2.5" class="dot s9"/>
<text x="277.9" y="55.6" class="lbl s9" text-anchor="middle">A</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. যেকোনো রশ্মি $BD$ থেকে $a$ এর সমান করে $BC$ নিই।
2. $BC$ এর একই পাশে $B$ বিন্দুতে $\angle x$ এর সমান $\angle CBE$ এবং $C$ বিন্দুতে $\angle y$ এর সমান $\angle BCF$ আঁকি। $BE$ ও $CF$ পরস্পর $A$ বিন্দুতে ছেদ করে।
3. $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC=a$ | অঙ্কন অনুসারে |
| ২. $\angle ABC=\angle CBE=\angle x$ | $A$ বিন্দুটি $BE$ এর ওপর আছে |
| ৩. $\angle ACB=\angle BCF=\angle y$ | $A$ বিন্দুটি $CF$ এর ওপর আছে |
| ৪. $\therefore \triangle ABC$-ই নির্দিষ্ট ত্রিভুজ | ধাপ ১, ২ ও ৩ **(প্রমাণিত)** |

::: formula মন্তব্য: দুই কোণের শর্ত
ত্রিভুজের তিন কোণের যোগফল দুই সমকোণ। তৃতীয় কোণের জন্য কিছু বাকি থাকতে হবে। তাই প্রদত্ত কোণ দুটির যোগফল **দুই সমকোণের চেয়ে ছোট** না হলে কোনো ত্রিভুজ আঁকা যায় না।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৩৯)
**১.** $7$ সেমি দৈর্ঘ্যের বাহু এবং $50^\circ$ ও $60^\circ$ কোণবিশিষ্ট একটি ত্রিভুজ আঁকো।

**২.** $6$ সেমি দৈর্ঘ্যের বাহু এবং $140^\circ$ ও $70^\circ$ কোণবিশিষ্ট একটি ত্রিভুজ আঁকার চেষ্টা করো। চেষ্টা সফল হলো কি? কেন, ব্যাখ্যা করো।

::: sol
**(১)** কোণ দুটিকে $7$ সেমি বাহুর সংলগ্ন ধরি। $50^\circ+60^\circ=110^\circ<180^\circ$, তাই ত্রিভুজ আঁকা যাবে।

::: fig চিত্র: $BC=7$ সেমি, $\angle B=50^\circ$, $\angle C=60^\circ$
<svg viewBox="0 0 300 230" width="300" class="anim">
<polygon points="148.4,51.7 24.0,200.0 234.0,200.0" class="fillA s9" stroke="none"/>
<line x1="24.0" y1="200.0" x2="264.0" y2="200.0" class="arrow s1"/>
<text x="14.0" y="212.0" class="lbl s1" text-anchor="middle">B</text>
<text x="272.0" y="218.0" class="lbl s1" text-anchor="middle">D</text>
<path d="M 232.8 222.0 A 210.0 210.0 0 0 0 232.8 178.0" pathLength="1" class="arc draw s2"/>
<text x="243.0" y="218.0" class="lbl s2" text-anchor="middle">C</text>
<text x="129.0" y="219.0" class="num s2" text-anchor="middle">7 সেমি</text>
<path d="M 47.9 202.1 A 24.0 24.0 0 0 0 36.4 179.4" pathLength="1" class="arc draw s3"/>
<path d="M 43.8 180.2 A 20.3 20.3 0 0 0 35.5 184.0" pathLength="1" class="arc draw s4"/>
<text x="57.2" y="188.5" class="num s4" text-anchor="middle">50°</text>
<line x1="24.0" y1="200.0" x2="163.8" y2="33.4" pathLength="1" class="hl s5 draw"/>
<text x="173.8" y="35.4" class="lbl s5" text-anchor="middle">E</text>
<path d="M 225.4 177.6 A 24.0 24.0 0 0 0 210.1 202.1" pathLength="1" class="arc draw s6"/>
<path d="M 226.4 182.4 A 24.0 24.0 0 0 0 217.0 177.0" pathLength="1" class="arc draw s7"/>
<text x="201.5" y="185.2" class="num s7" text-anchor="middle">60°</text>
<line x1="234.0" y1="200.0" x2="136.4" y2="31.0" pathLength="1" class="hl s8 draw"/>
<text x="126.4" y="33.0" class="lbl s8" text-anchor="middle">F</text>
<circle cx="148.4" cy="51.7" r="2.5" class="dot s9"/>
<text x="148.4" y="40.7" class="lbl s9" text-anchor="middle">A</text>
</svg>
:::

1. রশ্মি $BD$ থেকে $BC=7$ সেমি কাটি।
2. $B$ বিন্দুতে $\angle CBE=50^\circ$ এবং $C$ বিন্দুতে $\angle BCF=60^\circ$ আঁকি।
3. $BE$ ও $CF$ যেখানে ছেদ করে, সেটি $A$। $\triangle ABC$-ই নির্ণেয় ত্রিভুজ।

**মিলিয়ে দেখো:** $\angle A=180^\circ-110^\circ=70^\circ$ হওয়ার কথা। চাঁদা দিয়ে মেপে নাও।

**(২)** $BC=6$ সেমি নিয়ে $B$-তে $140^\circ$ ও $C$-তে $70^\circ$ কোণ আঁকি।

::: fig চিত্র: $140^\circ$ ও $70^\circ$ — রশ্মি দুটি মেলে না
<svg viewBox="0 0 340 165" width="340" class="anim">
<line x1="130.0" y1="130.0" x2="310.0" y2="130.0" pathLength="1" class="s1 draw"/>
<text x="130.0" y="148.0" class="lbl s1" text-anchor="middle">B</text>
<text x="314.0" y="148.0" class="lbl s1" text-anchor="middle">C</text>
<text x="220.0" y="149.0" class="num s1" text-anchor="middle">6 সেমি</text>
<path d="M 151.0 130.0 A 21.0 21.0 0 0 0 113.9 116.5" pathLength="1" class="arc draw s2"/>
<line x1="130.0" y1="130.0" x2="24.3" y2="41.3" class="hl arrow s2"/>
<text x="158.5" y="107.5" class="num s2" text-anchor="middle">140°</text>
<text x="16.3" y="37.3" class="lbl s2" text-anchor="middle">E</text>
<path d="M 302.8 110.3 A 21.0 21.0 0 0 0 289.0 130.0" pathLength="1" class="arc draw s3"/>
<line x1="310.0" y1="130.0" x2="273.1" y2="28.5" class="hl arrow s3"/>
<text x="277.5" y="113.4" class="num s3" text-anchor="middle">70°</text>
<text x="284.1" y="28.5" class="lbl s3" text-anchor="middle">F</text>
<text x="188.0" y="42.0" class="bn small s4" text-anchor="middle">রশ্মি দুটি দূরে সরে যাচ্ছে</text>
</svg>
:::

না, চেষ্টা সফল হলো না। রশ্মি $BE$ ও $CF$ যত ওপরে যায়, তত পরস্পর থেকে দূরে সরে; তাই ছেদবিন্দু $A$ পাওয়া যায় না।

**কারণ:** $140^\circ+70^\circ=210^\circ$, যা $180^\circ$ এর চেয়ে বড়। অথচ ত্রিভুজের **তিনটি** কোণ মিলেই হয় $180^\circ$। তাই $6$ সেমি বাহুটি যেখানেই বসাই, এমন ত্রিভুজ হতে পারে না।

**উত্তর:** (১) ত্রিভুজটি আঁকা হলো; (২) এমন ত্রিভুজ আঁকা সম্ভব নয়।
:::
:::
