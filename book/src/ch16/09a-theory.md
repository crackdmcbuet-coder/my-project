## ১৬.৫ ঘনবস্তু: আয়তাকার ঘনবস্তু, ঘনক ও বেলন

এতক্ষণ কাগজের উপর আঁকা যায় এমন সমতল আকৃতি মেপেছি। এবার ইটের মতো, লুডুর ছক্কার মতো, কৌটার মতো বস্তু মাপব, যেগুলো জায়গা দখল করে। এদের বলে **ঘনবস্তু (Solids)**।

::: cards ঘনবস্তুতে তিন রকম মাপ
- **কর্ণ**
  ভিতর দিয়ে এক কোণা থেকে একেবারে বিপরীত কোণার দূরত্ব। একক: সেমি, মিটার
- **সমগ্র তলের ক্ষেত্রফল**
  বস্তুটিকে পুরো মুড়তে যতটুকু কাগজ লাগে। একক: বর্গ সেমি, বর্গমিটার
- **আয়তন**
  বস্তুটি যতটুকু জায়গা দখল করে। একক: ঘন সেমি, ঘনমিটার
:::

::: tree এই অংশের ঘনবস্তুগুলো
- **ঘনবস্তু**
  - **আয়তাকার ঘনবস্তু** — ছয়টি সমতল পৃষ্ঠ, সব আয়তাকার
    - **ঘনক** — দৈর্ঘ্য, প্রস্থ, উচ্চতা সমান
  - **বেলন** — দুটি বৃত্তাকার তল ও একটি বক্রপৃষ্ঠ
:::

### আয়তাকার ঘনবস্তু (Rectangular solid)

::: formula সংজ্ঞা: আয়তাকার ঘনবস্তু
যে ঘনবস্তু **তিন জোড়া সমান্তরাল আয়তাকার সমতল** দিয়ে ঘেরা, তাকে আয়তাকার ঘনবস্তু বলে।

এর দৈর্ঘ্য $a$, প্রস্থ $b$ ও উচ্চতা $c$ ধরা হয়। যেমন: ইট, বই, দিয়াশলাইয়ের বাক্স।
:::

#### ১. কর্ণ নির্ণয়

::: concept ঘরের কোণা থেকে কোণায় সুতা
ঘরের মেঝের এক কোণা থেকে ছাদের একেবারে বিপরীত কোণা পর্যন্ত একটি সুতা টানটান করে বাঁধো। সুতাটিই ঘরের **কর্ণ**। মাপটি দুই লাফে পাওয়া যায়: প্রথমে মেঝের কর্ণ, তারপর সেটিকে ভূমি আর দেয়ালের উচ্চতাকে লম্ব ধরে আরেকটি সমকোণী ত্রিভুজ। দুবারই পিথাগোরাসের উপপাদ্য।
:::

::: fig চিত্র: আয়তাকার ঘনবস্তু $ABCDEFGH$-এর কর্ণ $AF$, দুটি সমকোণী ত্রিভুজের সাহায্যে
<svg viewBox="0 0 565 260" width="520" class="anim">
<polygon points="60.0,225.0 270.0,225.0 345.0,170.0" class="fillB s2"/>
<polygon points="60.0,225.0 345.0,170.0 345.0,50.0" class="fillC s4"/>
<line x1="60.0" y1="225.0" x2="135.0" y2="170.0" class="dash thin"/>
<line x1="135.0" y1="170.0" x2="345.0" y2="170.0" class="dash thin"/>
<line x1="135.0" y1="170.0" x2="135.0" y2="50.0" class="dash thin"/>
<polygon points="60.0,225.0 270.0,225.0 270.0,105.0 60.0,105.0" class=""/>
<polygon points="270.0,225.0 345.0,170.0 345.0,50.0 270.0,105.0" class=""/>
<polygon points="60.0,105.0 270.0,105.0 345.0,50.0 135.0,50.0" class=""/>
<line x1="60.0" y1="225.0" x2="345.0" y2="170.0" pathLength="1" class="aux thick draw s2"/>
<path d="M259.0 225.0 L267.9 218.5 L278.9 218.5" class="thin s2"/>
<line x1="60.0" y1="225.0" x2="345.0" y2="50.0" pathLength="1" class="hl thick draw s4"/>
<path d="M334.2 172.1 L334.2 161.1 L345.0 159.0" class="thin s4"/>
<text x="50.0" y="237.0" class="lbl" text-anchor="middle">A</text>
<text x="274.0" y="242.0" class="lbl" text-anchor="middle">B</text>
<text x="359.0" y="176.0" class="lbl" text-anchor="middle">C</text>
<text x="126.0" y="164.0" class="lbl" text-anchor="middle">D</text>
<text x="48.0" y="107.0" class="lbl" text-anchor="middle">H</text>
<text x="259.0" y="121.0" class="lbl" text-anchor="middle">G</text>
<text x="357.0" y="47.0" class="lbl" text-anchor="middle">F</text>
<text x="129.0" y="42.0" class="lbl" text-anchor="middle">E</text>
<text x="165.0" y="243.0" class="lbl" text-anchor="middle">a</text>
<text x="316.0" y="211.0" class="lbl" text-anchor="middle">b</text>
<text x="357.0" y="112.0" class="lbl" text-anchor="middle">c</text>
<text x="48.0" y="170.0" class="lbl" text-anchor="middle">c</text>
<rect x="375" y="70" width="175" height="46" rx="6" class="fillB sB s3"/>
<text x="462.0" y="99.0" class="num s3" text-anchor="middle">AC² = a² + b²</text>
<rect x="375" y="140" width="175" height="46" rx="6" class="fillC sC s5"/>
<text x="462.0" y="169.0" class="num s5" text-anchor="middle">AF² = AC² + c²</text>
<line x1="462.0" y1="116.0" x2="462.0" y2="138.0" class="arrow s5"/>
</svg>
:::

ধরি, $AB=a$, $BC=b$ এবং $AH=CF=c$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABC$-এ $AC^2=AB^2+BC^2=a^2+b^2$ | $BC\perp AB$, অতিভুজ $AC$ |
| ২. $\triangle AFC$-এ $AF^2=AC^2+CF^2$ | $FC$ মেঝের উপর লম্ব, তাই $FC\perp AC$; অতিভুজ $AF$ |
| ৩. $AF^2=a^2+b^2+c^2$ | ধাপ ১ থেকে $AC^2$ বসিয়ে |
| ৪. $AF=\sqrt{a^2+b^2+c^2}$ | দৈর্ঘ্য ধনাত্মক |

::: formula আয়তাকার ঘনবস্তুর কর্ণ
$$\text{কর্ণ}=\sqrt{a^2+b^2+c^2}$$
:::

#### ২. সমগ্র তলের ক্ষেত্রফল

::: concept বাক্সটি কেটে মেলে ধরা
মিষ্টির বাক্সের জোড়াগুলো কেটে মেঝেতে বিছিয়ে দিলে ছয়টি আয়ত পাওয়া যায়। উপর-নিচ একই মাপের, সামনে-পিছন একই মাপের, ডান-বাম একই মাপের। তাই তিন রকম আয়তের ক্ষেত্রফল যোগ করে $2$ দিয়ে গুণ করলেই হলো।
:::

::: fig চিত্র: আয়তাকার ঘনবস্তু খুলে মেলে ধরলে তিন জোড়া সমান আয়ত (একই রঙের দুটি সমান)
<svg viewBox="0 0 535 345" width="470" class="anim">
<polygon points="20.0,205.0 132.0,205.0 132.0,157.0 20.0,157.0" class="fillB"/>
<polygon points="132.0,205.0 174.0,173.0 174.0,125.0 132.0,157.0" class="fillC"/>
<polygon points="20.0,157.0 132.0,157.0 174.0,125.0 62.0,125.0" class="fillA"/>
<text x="76.0" y="222.0" class="lbl" text-anchor="middle">a</text>
<text x="174.0" y="203.0" class="lbl" text-anchor="middle">b</text>
<text x="185.0" y="152.0" class="lbl" text-anchor="middle">c</text>
<line x1="205.0" y1="150.0" x2="240.0" y2="150.0" class="arrow s1"/>
<rect x="320" y="80" width="140" height="90" class="fillA s1"/>
<text x="390.0" y="130.0" class="lbl s1" text-anchor="middle">ab</text>
<rect x="320" y="20" width="140" height="60" class="fillB s2"/>
<text x="390.0" y="55.0" class="lbl s2" text-anchor="middle">ca</text>
<rect x="320" y="170" width="140" height="60" class="fillB s2"/>
<text x="390.0" y="205.0" class="lbl s2" text-anchor="middle">ca</text>
<rect x="260" y="80" width="60" height="90" class="fillC s3"/>
<text x="290.0" y="130.0" class="lbl s3" text-anchor="middle">bc</text>
<rect x="460" y="80" width="60" height="90" class="fillC s3"/>
<text x="490.0" y="130.0" class="lbl s3" text-anchor="middle">bc</text>
<rect x="320" y="230" width="140" height="90" class="fillA s4"/>
<text x="390.0" y="280.0" class="lbl s4" text-anchor="middle">ab</text>
<text x="390.0" y="337.0" class="lbl s4" text-anchor="middle">a</text>
<text x="470.0" y="280.0" class="lbl s4" text-anchor="start">b</text>
<text x="470.0" y="55.0" class="lbl s2" text-anchor="start">c</text>
</svg>
:::

কর্ণের চিত্রের অক্ষরগুলো ধরলে $AB=a$, $BC=b$, $AH=BG=c$। তিনটি ভিন্ন তল হলো $ABCD$, $ABGH$ ও $BCFG$।

$$\begin{aligned}
\text{সমগ্র তলের ক্ষেত্রফল} &= 2(ABCD+ABGH+BCFG) \\
&= 2(AB\times BC+AB\times AH+BC\times BG) \\
&= 2(ab+ac+bc)
\end{aligned}$$

::: formula আয়তাকার ঘনবস্তুর সমগ্র তলের ক্ষেত্রফল
$$\text{সমগ্র তলের ক্ষেত্রফল}=2(ab+bc+ca)$$
:::

#### ৩. আয়তন

::: concept ছোট ঘনক দিয়ে ভরাট করা
একটি বাক্সের মাপ $4$, $3$ ও $2$ সেমি। এর মধ্যে $1$ সেমি ধারের ছোট ঘনক সাজাও। এক স্তরে বসে $4\times3=12$টি, আর স্তর $2$টি। মোট $24$টি। অর্থাৎ আয়তন $4\times3\times2=24$ ঘন সেমি।
:::

::: fig চিত্র: স্তরে স্তরে একক ঘনক সাজিয়ে আয়তন গোনা
<svg viewBox="0 0 500 200" width="450" class="anim">
<polygon points="30.0,170.0 198.0,170.0 198.0,128.0 30.0,128.0" class="fillA s1"/>
<polygon points="198.0,170.0 249.0,131.0 249.0,89.0 198.0,128.0" class="fillC s1"/>
<polygon points="30.0,128.0 198.0,128.0 249.0,89.0 81.0,89.0" class="fillB s1"/>
<line x1="72.0" y1="170.0" x2="72.0" y2="128.0" class="thin s1"/>
<line x1="72.0" y1="128.0" x2="123.0" y2="89.0" class="thin s1"/>
<line x1="114.0" y1="170.0" x2="114.0" y2="128.0" class="thin s1"/>
<line x1="114.0" y1="128.0" x2="165.0" y2="89.0" class="thin s1"/>
<line x1="156.0" y1="170.0" x2="156.0" y2="128.0" class="thin s1"/>
<line x1="156.0" y1="128.0" x2="207.0" y2="89.0" class="thin s1"/>
<line x1="215.0" y1="157.0" x2="215.0" y2="115.0" class="thin s1"/>
<line x1="47.0" y1="115.0" x2="215.0" y2="115.0" class="thin s1"/>
<line x1="232.0" y1="144.0" x2="232.0" y2="102.0" class="thin s1"/>
<line x1="64.0" y1="102.0" x2="232.0" y2="102.0" class="thin s1"/>
<polygon points="30.0,128.0 198.0,128.0 198.0,86.0 30.0,86.0" class="fillA s2"/>
<polygon points="198.0,128.0 249.0,89.0 249.0,47.0 198.0,86.0" class="fillC s2"/>
<polygon points="30.0,86.0 198.0,86.0 249.0,47.0 81.0,47.0" class="fillB s2"/>
<line x1="72.0" y1="128.0" x2="72.0" y2="86.0" class="thin s2"/>
<line x1="72.0" y1="86.0" x2="123.0" y2="47.0" class="thin s2"/>
<line x1="114.0" y1="128.0" x2="114.0" y2="86.0" class="thin s2"/>
<line x1="114.0" y1="86.0" x2="165.0" y2="47.0" class="thin s2"/>
<line x1="156.0" y1="128.0" x2="156.0" y2="86.0" class="thin s2"/>
<line x1="156.0" y1="86.0" x2="207.0" y2="47.0" class="thin s2"/>
<line x1="215.0" y1="115.0" x2="215.0" y2="73.0" class="thin s2"/>
<line x1="47.0" y1="73.0" x2="215.0" y2="73.0" class="thin s2"/>
<line x1="232.0" y1="102.0" x2="232.0" y2="60.0" class="thin s2"/>
<line x1="64.0" y1="60.0" x2="232.0" y2="60.0" class="thin s2"/>
<text x="114.0" y="188.0" class="num" text-anchor="middle">4</text>
<text x="243.0" y="166.0" class="num" text-anchor="middle">3</text>
<text x="18.0" y="133.0" class="num" text-anchor="middle">2</text>
<text x="290.0" y="150.0" class="bn s1" text-anchor="start">নিচের স্তর: 4 × 3 = 12টি</text>
<text x="290.0" y="105.0" class="bn s2" text-anchor="start">উপরের স্তর: আরও 12টি</text>
<text x="290.0" y="60.0" class="bn b tB s3" text-anchor="start">মোট 12 × 2 = 24টি</text>
</svg>
:::

::: formula আয়তাকার ঘনবস্তুর আয়তন
$$\text{আয়তন}=\text{দৈর্ঘ্য}\times\text{প্রস্থ}\times\text{উচ্চতা}=abc$$
:::

::: warn
- সূত্রে বসানোর আগে তিনটি মাপ **একই এককে** আনো। একটি মিটারে আর একটি সেমিতে থাকলে উত্তর ভুল হবে।
- $\sqrt{a^2+b^2+c^2}\neq a+b+c$। আগে বর্গগুলো যোগ, সবশেষে বর্গমূল।
- $1$ বর্গমিটার $=100^2=10000$ বর্গ সেমি, আর $1$ ঘনমিটার $=100^3=1000000$ ঘন সেমি; কোনোটিই $100$ নয়।
:::

::: example উদাহরণ ২৮
একটি আয়তাকার ঘনবস্তুর দৈর্ঘ্য $25$ সেমি, প্রস্থ $20$ সেমি ও উচ্চতা $15$ সেমি। এর সমগ্র তলের ক্ষেত্রফল, আয়তন এবং কর্ণের দৈর্ঘ্য নির্ণয় করো।

::: sol
এখানে $a=25$, $b=20$, $c=15$ (সেমি)।

**সমগ্র তলের ক্ষেত্রফল:**
$$\begin{aligned}
2(ab+bc+ca) &= 2(25\times20+20\times15+15\times25) \\
&= 2(500+300+375) \\
&= 2\times1175 = 2350 \text{ বর্গ সেমি}
\end{aligned}$$

**আয়তন:** $abc=25\times20\times15=7500$ ঘন সেমি

**কর্ণ:**
$$\begin{aligned}
\sqrt{a^2+b^2+c^2} &= \sqrt{25^2+20^2+15^2} \\
&= \sqrt{625+400+225} \\
&= \sqrt{1250} = 25\sqrt2 \approx 35.355 \text{ সেমি}
\end{aligned}$$

**উত্তর:** সমগ্র তল $2350$ বর্গ সেমি, আয়তন $7500$ ঘন সেমি, কর্ণ $35.355$ সেমি (প্রায়)।

(পাঠ্যবইয়ে $25^2$-এর জায়গায় $624$ এবং কর্ণ $35.363$ ছাপা আছে, দুটিই ছাপার ভুল।)
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৩১৯)
তোমার গণিত বইয়ের দৈর্ঘ্য, প্রস্থ ও উচ্চতা মেপে এর আয়তন, সমগ্র তলের ক্ষেত্রফল এবং কর্ণের দৈর্ঘ্য নির্ণয় করো।

::: sol
স্কেল দিয়ে বইটির তিনটি ধার মাপো; উচ্চতা মানে বইয়ের পুরুত্ব। নিচের মাপগুলো **নমুনা**, তোমার বইয়ের মাপ বসিয়ে একইভাবে হিসাব করবে।

ধরি, $a=24$ সেমি, $b=18$ সেমি, $c=1.5$ সেমি।

**আয়তন** $=abc=24\times18\times1.5=648$ ঘন সেমি

**সমগ্র তলের ক্ষেত্রফল:**
$$\begin{aligned}
2(ab+bc+ca) &= 2(24\times18+18\times1.5+1.5\times24) \\
&= 2(432+27+36) = 990 \text{ বর্গ সেমি}
\end{aligned}$$

**কর্ণ:**
$$\begin{aligned}
\sqrt{a^2+b^2+c^2} &= \sqrt{576+324+2.25} \\
&= \sqrt{902.25} \approx 30.04 \text{ সেমি}
\end{aligned}$$

**উত্তর (নমুনা মাপে):** আয়তন $648$ ঘন সেমি, সমগ্র তল $990$ বর্গ সেমি, কর্ণ $30.04$ সেমি (প্রায়)।
:::
:::

### ঘনক (Cube)

::: concept সবচেয়ে সুষম বাক্স
লুডুর ছক্কা হাতে নাও। যেদিকেই ঘোরাও, একই রকম দেখায়, কারণ এর দৈর্ঘ্য, প্রস্থ, উচ্চতা সমান। তাই ঘনকের জন্য নতুন কিছু মুখস্থ করতে হয় না: আয়তাকার ঘনবস্তুর সূত্রে $b=a$ ও $c=a$ বসালেই চলে।
:::

::: formula সংজ্ঞা: ঘনক
যে আয়তাকার ঘনবস্তুর **দৈর্ঘ্য, প্রস্থ ও উচ্চতা সমান**, তাকে ঘনক বলে। সমান মাপটি $a$ হলে $a$-কে ঘনকের **ধার** বলে।
:::

ঘনকের ধার $a$ হলে,

$$\begin{aligned}
\text{কর্ণ} &= \sqrt{a^2+a^2+a^2}=\sqrt{3a^2}=\sqrt3\,a \\
\text{সমগ্র তলের ক্ষেত্রফল} &= 2(a\cdot a+a\cdot a+a\cdot a)=2\times3a^2=6a^2 \\
\text{আয়তন} &= a\cdot a\cdot a=a^3
\end{aligned}$$

ঘনকের একটি পৃষ্ঠ হলো $a$ বাহুর বর্গ। তাই **পৃষ্ঠের কর্ণ** $=\sqrt{a^2+a^2}=\sqrt2\,a$।

::: fig চিত্র: ঘনকের পৃষ্ঠের কর্ণ $AC$ (নীল) ও ঘনকের কর্ণ $AH$ (কমলা)
<svg viewBox="0 0 540 265" width="490" class="anim">
<polygon points="50.0,235.0 265.0,185.0 265.0,35.0" class="fillC s3"/>
<line x1="50.0" y1="235.0" x2="115.0" y2="185.0" class="dash thin"/>
<line x1="115.0" y1="185.0" x2="265.0" y2="185.0" class="dash thin"/>
<line x1="115.0" y1="185.0" x2="115.0" y2="35.0" class="dash thin"/>
<polygon points="50.0,235.0 200.0,235.0 200.0,85.0 50.0,85.0" class=""/>
<polygon points="200.0,235.0 265.0,185.0 265.0,35.0 200.0,85.0" class=""/>
<polygon points="50.0,85.0 200.0,85.0 265.0,35.0 115.0,35.0" class=""/>
<line x1="50.0" y1="235.0" x2="265.0" y2="185.0" pathLength="1" class="aux thick draw s1"/>
<path d="M254.3 187.5 L254.3 176.5 L265.0 174.0" class="thin s3"/>
<line x1="50.0" y1="235.0" x2="265.0" y2="35.0" pathLength="1" class="hl thick draw s3"/>
<text x="40.0" y="247.0" class="lbl" text-anchor="middle">A</text>
<text x="204.0" y="252.0" class="lbl" text-anchor="middle">B</text>
<text x="278.0" y="191.0" class="lbl" text-anchor="middle">C</text>
<text x="126.0" y="200.0" class="lbl" text-anchor="middle">D</text>
<text x="38.0" y="87.0" class="lbl" text-anchor="middle">F</text>
<text x="212.0" y="107.0" class="lbl" text-anchor="middle">G</text>
<text x="277.0" y="32.0" class="lbl" text-anchor="middle">H</text>
<text x="109.0" y="27.0" class="lbl" text-anchor="middle">E</text>
<text x="125.0" y="253.0" class="lbl" text-anchor="middle">a</text>
<text x="244.0" y="222.0" class="lbl" text-anchor="middle">a</text>
<text x="277.0" y="115.0" class="lbl" text-anchor="middle">a</text>
<rect x="320" y="65" width="205" height="50" rx="6" class="fillA sA s2"/>
<text x="422.0" y="96.0" class="bn tA s2" text-anchor="middle">পৃষ্ঠের কর্ণ AC = √2 a</text>
<rect x="320" y="140" width="205" height="50" rx="6" class="fillB sB s4"/>
<text x="422.0" y="171.0" class="bn tB s4" text-anchor="middle">ঘনকের কর্ণ AH = √3 a</text>
</svg>
:::

::: formula ঘনকের সূত্র (ধার $a$)
$$\text{কর্ণ}=\sqrt3\,a \qquad \text{সমগ্র তল}=6a^2 \qquad \text{আয়তন}=a^3$$
$$\text{পৃষ্ঠের কর্ণ}=\sqrt2\,a$$
:::

::: warn
প্রশ্নে "পৃষ্ঠতলের কর্ণ" আর "ঘনকের কর্ণ" আলাদা জিনিস। পৃষ্ঠতলের কর্ণ একটি পৃষ্ঠের উপর শুয়ে থাকে $(\sqrt2\,a)$; ঘনকের কর্ণ ভিতর দিয়ে যায় $(\sqrt3\,a)$।
:::

::: tip
ঘনকের প্রায় সব অঙ্কের চাবি একটাই: **আগে ধার $a$ বের করো।** সমগ্র তল, আয়তন, কর্ণ, পৃষ্ঠের কর্ণ, যেকোনো একটি জানলেই $a$ পাওয়া যায়, আর $a$ পেলে বাকি সব।
:::

::: example উদাহরণ ২৯
একটি ঘনকের সম্পূর্ণ পৃষ্ঠের ক্ষেত্রফল $96$ বর্গমিটার। এর কর্ণের দৈর্ঘ্য নির্ণয় করো।

::: sol
ধরি, ঘনকের ধার $a$ মিটার। প্রশ্নমতে,
$$\begin{aligned}
6a^2 &= 96 \\
a^2 &= \frac{96}{6}=16 \\
\therefore a &= 4 \qquad [\text{দৈর্ঘ্য ঋণাত্মক হয় না}]
\end{aligned}$$
কর্ণ $=\sqrt3\,a=4\sqrt3\approx6.928$ মিটার।

**উত্তর:** $6.928$ মিটার (প্রায়)
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৩২০)
তিনটি ধাতব ঘনকের ধার যথাক্রমে $3$ সেমি, $4$ সেমি ও $5$ সেমি। ঘনক তিনটিকে গলিয়ে একটি নতুন ঘনক তৈরি করা হলো। নতুন ঘনকের সম্পূর্ণ পৃষ্ঠের ক্ষেত্রফল ও কর্ণের দৈর্ঘ্য নির্ণয় করো।

::: sol
গলালে আকৃতি বদলায়, কিন্তু ধাতুর পরিমাণ একই থাকে। তাই **আয়তনগুলোর যোগফল = নতুন ঘনকের আয়তন**।

::: fig চিত্র: ধার (সেমি) ও নিচে আয়তন (ঘন সেমি)
<svg viewBox="0 0 580 205" width="520" class="anim">
<polygon points="15.0,150.0 66.0,150.0 66.0,99.0 15.0,99.0" class="fillA s1"/>
<polygon points="66.0,150.0 86.4,134.7 86.4,83.7 66.0,99.0" class="fillA s1"/>
<polygon points="15.0,99.0 66.0,99.0 86.4,83.7 35.4,83.7" class="fillA s1"/>
<text x="40.5" y="168.0" class="num s1" text-anchor="middle">3</text>
<polygon points="110.0,150.0 178.0,150.0 178.0,82.0 110.0,82.0" class="fillA s2"/>
<polygon points="178.0,150.0 205.2,129.6 205.2,61.6 178.0,82.0" class="fillA s2"/>
<polygon points="110.0,82.0 178.0,82.0 205.2,61.6 137.2,61.6" class="fillA s2"/>
<text x="144.0" y="168.0" class="num s2" text-anchor="middle">4</text>
<polygon points="230.0,150.0 315.0,150.0 315.0,65.0 230.0,65.0" class="fillA s3"/>
<polygon points="315.0,150.0 349.0,124.5 349.0,39.5 315.0,65.0" class="fillA s3"/>
<polygon points="230.0,65.0 315.0,65.0 349.0,39.5 264.0,39.5" class="fillA s3"/>
<text x="272.5" y="168.0" class="num s3" text-anchor="middle">5</text>
<text x="98.0" y="130.0" class="num big s2" text-anchor="middle">+</text>
<text x="218.0" y="130.0" class="num big s3" text-anchor="middle">+</text>
<line x1="362.0" y1="115.0" x2="402.0" y2="115.0" class="arrow s4"/>
<text x="382.0" y="103.0" class="bn s4" text-anchor="middle">গলিয়ে</text>
<polygon points="420.0,150.0 522.0,150.0 522.0,48.0 420.0,48.0" class="fillB s5"/>
<polygon points="522.0,150.0 562.8,119.4 562.8,17.4 522.0,48.0" class="fillB s5"/>
<polygon points="420.0,48.0 522.0,48.0 562.8,17.4 460.8,17.4" class="fillB s5"/>
<text x="471.0" y="168.0" class="num s5" text-anchor="middle">6</text>
<text x="40.0" y="190.0" class="num tA s1" text-anchor="middle">27</text>
<text x="144.0" y="190.0" class="num tA s2" text-anchor="middle">64</text>
<text x="272.0" y="190.0" class="num tA s3" text-anchor="middle">125</text>
<text x="471.0" y="190.0" class="num tB b s5" text-anchor="middle">216</text>
<text x="98.0" y="190.0" class="num s2" text-anchor="middle">+</text>
<text x="214.0" y="190.0" class="num s3" text-anchor="middle">+</text>
<text x="382.0" y="190.0" class="num s5" text-anchor="middle">=</text>
</svg>
:::

ধরি, নতুন ঘনকের ধার $a$ সেমি।
$$\begin{aligned}
a^3 &= 3^3+4^3+5^3 \\
&= 27+64+125 = 216 = 6^3 \\
\therefore a &= 6
\end{aligned}$$

সম্পূর্ণ পৃষ্ঠের ক্ষেত্রফল $=6a^2=6\times6^2=216$ বর্গ সেমি

কর্ণ $=\sqrt3\,a=6\sqrt3\approx10.392$ সেমি

**উত্তর:** $216$ বর্গ সেমি; $10.392$ সেমি (প্রায়)
:::
:::

::: warn
গলানোর অঙ্কে ধার যোগ করা যায় না; নতুন ধার $3+4+5=12$ সেমি নয়। পৃষ্ঠের ক্ষেত্রফলও যোগ করা যায় না: আগে ছিল $6(9+16+25)=300$ বর্গ সেমি, গলানোর পরে $216$ বর্গ সেমি। অপরিবর্তিত থাকে শুধু **আয়তন**।
:::
