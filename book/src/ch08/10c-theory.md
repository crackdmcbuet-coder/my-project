### সম্পাদ্য ১১: ত্রিভুজের বহির্বৃত্ত

::: concept বাইরে থেকে গা ঘেঁষে বসা বৃত্ত
$\triangle ABC$-এর $AB$ ও $AC$ বাহু দুটি $B$ ও $C$ ছাড়িয়ে বাড়িয়ে দাও। এখন $BC$ বাহু ও দুই বর্ধিতাংশের মাঝে একটি বৃত্ত বসানো যায়, যা তিনটিকেই ছোঁয়। কেন্দ্রকে আবারও তিন রেখা থেকে সমদূরে থাকতে হবে, তাই এবারও কোণের সমদ্বিখণ্ডক, তবে $B$ ও $C$-এর **বহিঃস্থ কোণের**।
:::

::: formula সম্পাদ্য ১১
কোনো নির্দিষ্ট ত্রিভুজের বহির্বৃত্ত আঁকতে হবে, অর্থাৎ এমন বৃত্ত যা ত্রিভুজের একটি বাহুকে এবং অপর দুই বাহুর বর্ধিতাংশকে স্পর্শ করে।
:::

::: fig চিত্র: $BC$ বাহু এবং $AB$, $AC$-এর বর্ধিতাংশকে স্পর্শ করা বহির্বৃত্ত
<svg viewBox="0 0 387 310" width="400" class="anim">
<polygon points="29.2,279.7 149.2,279.7 91.2,181.7" class="fillA"/>
<circle cx="29.2" cy="279.7" r="2.8" class="dot s1"/>
<text x="16.0" y="289.5" class="lbl s1" text-anchor="middle">A</text>
<circle cx="149.2" cy="279.7" r="2.8" class="dot s1"/>
<text x="149.2" y="298.7" class="lbl s1" text-anchor="middle">B</text>
<circle cx="91.2" cy="181.7" r="2.8" class="dot s1"/>
<text x="79.0" y="179.7" class="lbl s1" text-anchor="middle">C</text>
<line x1="149.2" y1="279.7" x2="359.2" y2="279.7" pathLength="1" class="draw s2"/>
<line x1="91.2" y1="181.7" x2="189.5" y2="26.1" pathLength="1" class="draw s2"/>
<text x="371.2" y="284.7" class="lbl s2" text-anchor="middle">D</text>
<text x="196.0" y="21.0" class="lbl s2" text-anchor="middle">F</text>
<path d="M 178.9 283.8 A 30.0 30.0 0 0 0 130.4 256.2" pathLength="1" class="draw s3 arc"/>
<path d="M 175.2 244.5 A 35.4 35.4 0 0 0 162.0 248.7" pathLength="1" class="draw s3 arc"/>
<path d="M 169.3 252.8 A 35.4 35.4 0 0 0 166.2 239.3" pathLength="1" class="draw s3 arc"/>
<line x1="149.2" y1="279.7" x2="217.0" y2="160.8" pathLength="1" class="draw s4 aux"/>
<path d="M 102.7 209.4 A 30.0 30.0 0 0 0 103.5 154.3" pathLength="1" class="draw s3 arc"/>
<path d="M 125.2 186.4 A 35.1 35.1 0 0 0 135.5 177.1" pathLength="1" class="draw s3 arc"/>
<path d="M 135.3 187.6 A 35.1 35.1 0 0 0 125.3 177.9" pathLength="1" class="draw s3 arc"/>
<line x1="91.2" y1="181.7" x2="230.1" y2="183.7" pathLength="1" class="draw s4 aux"/>
<path d="M 137.3 265.6 A 106.0 106.0 0 0 0 150.4 274.7" pathLength="1" class="draw s5 arc"/>
<path d="M 98.2 186.4 A 106.0 106.0 0 0 0 99.8 202.3" pathLength="1" class="draw s5 arc"/>
<path d="M 92.8 243.8 A 57.4 57.4 0 0 0 87.5 258.8" pathLength="1" class="draw s5 arc"/>
<path d="M 81.8 249.3 A 57.4 57.4 0 0 0 97.6 251.8" pathLength="1" class="draw s5 arc"/>
<line x1="204.1" y1="183.3" x2="121.2" y2="232.4" pathLength="1" class="draw s6 thick"/>
<circle cx="204.1" cy="183.3" r="96.3" pathLength="1" class="draw s7 hl"/>
<path d="M 117.1 225.5 L 124.0 221.4 L 128.1 228.3" class="thin s6"/>
<text x="222.9" y="155.3" class="lbl s4" text-anchor="middle">M</text>
<text x="242.1" y="188.9" class="lbl s4" text-anchor="middle">N</text>
<circle cx="204.1" cy="183.3" r="2.8" class="dot s4"/>
<text x="216.7" y="199.7" class="lbl s4" text-anchor="middle">E</text>
<circle cx="121.2" cy="232.4" r="2.8" class="dot s6"/>
<text x="115.7" y="251.4" class="lbl s6" text-anchor="middle">H</text>
<line x1="204.1" y1="183.3" x2="204.1" y2="279.7" class="s8 dash"/>
<line x1="204.1" y1="183.3" x2="122.7" y2="131.8" class="s8 dash"/>
<circle cx="204.1" cy="279.7" r="2.8" class="dot s8"/>
<text x="204.1" y="298.7" class="lbl s8" text-anchor="middle">G</text>
<circle cx="122.7" cy="131.8" r="2.8" class="dot s8"/>
<text x="110.8" y="129.4" class="lbl s8" text-anchor="middle">L</text>
<path d="M 212.1 279.7 L 212.1 271.7 L 204.1 271.7" class="thin s8"/>
<path d="M 127.0 125.1 L 133.7 129.4 L 129.4 136.1" class="thin s8"/>
</svg>
:::

**বিশেষ নির্বচন:** $ABC$ একটি ত্রিভুজ। এমন একটি বৃত্ত আঁকতে হবে যা $BC$ বাহুকে এবং $AB$ ও $AC$ বাহুর বর্ধিতাংশকে স্পর্শ করে।

**অঙ্কনের বিবরণ:**

1. $AB$ ও $AC$ বাহুকে যথাক্রমে $D$ ও $F$ পর্যন্ত বর্ধিত করি।
2. $\angle DBC$-এর সমদ্বিখণ্ডক $BM$ এবং $\angle FCB$-এর সমদ্বিখণ্ডক $CN$ আঁকি। তারা $E$ বিন্দুতে ছেদ করে।
3. $E$ থেকে $BC$-এর ওপর $EH$ লম্ব আঁকি; তা $BC$-কে $H$ বিন্দুতে ছেদ করে।
4. $E$-কে কেন্দ্র করে $EH$-এর সমান ব্যাসার্ধে একটি বৃত্ত আঁকি। এটিই নির্ণেয় বহির্বৃত্ত।

**প্রমাণ:** $E$ থেকে $BD$ ও $CF$-এর ওপর যথাক্রমে $EG$ ও $EL$ লম্ব টানি।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $EH=EG$ | $E$, $\angle DBC$-এর সমদ্বিখণ্ডকের ওপর |
| ২. $EH=EL$ | $E$, $\angle FCB$-এর সমদ্বিখণ্ডকের ওপর |
| ৩. $\therefore EH=EG=EL$ | ধাপ ১ ও ২ |
| ৪. $E$ কেন্দ্রিক $EH$ ব্যাসার্ধের বৃত্ত $H$, $G$, $L$ দিয়ে যায় | ধাপ ৩ |
| ৫. $BC$, $BD$, $CF$ যথাক্রমে $EH$, $EG$, $EL$ ব্যাসার্ধের প্রান্তবিন্দুতে লম্ব | অঙ্কন অনুসারে |
| ৬. $\therefore$ বৃত্তটি রেখাংশ তিনটিকে $H$, $G$, $L$ বিন্দুতে স্পর্শ করে | অনুসিদ্ধান্ত ১০ |
| ৭. অতএব $HGL$ বৃত্তটিই $\triangle ABC$-এর একটি বহির্বৃত্ত | **(প্রমাণিত)** |

::: warn
সমদ্বিখণ্ডিত করতে হবে $\angle DBC$ ও $\angle FCB$, অর্থাৎ **বহিঃস্থ** কোণ। ভুল করে $\angle ABC$ ও $\angle ACB$ সমদ্বিখণ্ডিত করলে অন্তঃকেন্দ্র পেয়ে যাবে।
:::

::: tip মন্তব্য: তিনটি বহির্বৃত্ত
ত্রিভুজের তিনটি বাহুর প্রতিটির বাইরের দিকে একটি করে, মোট **তিনটি বহির্বৃত্ত** আঁকা যায়। কিন্তু পরিবৃত্ত ও অন্তর্বৃত্ত একটি করেই।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৭০)
ত্রিভুজের অপর দুইটি বহির্বৃত্ত আঁকো।

::: sol
সম্পাদ্য ১১-এ $BC$ বাহুকে স্পর্শ করা বহির্বৃত্ত আঁকা হয়েছে। বাকি দুটি $CA$ ও $AB$ বাহুকে স্পর্শ করে।

::: fig চিত্র: $CA$ বাহুর দিকের ($E_1$) ও $AB$ বাহুর দিকের ($E_2$) বহির্বৃত্ত
<svg viewBox="0 0 432 528" width="420" class="anim">
<polygon points="186.9,250.4 336.9,250.4 251.9,130.4" class="fillA"/>
<line x1="186.9" y1="250.4" x2="21.9" y2="250.4" pathLength="1" class="draw s2"/>
<line x1="251.9" y1="130.4" x2="165.2" y2="8.0" pathLength="1" class="draw s2"/>
<line x1="186.9" y1="250.4" x2="108.3" y2="395.5" pathLength="1" class="draw s2"/>
<line x1="336.9" y1="250.4" x2="423.6" y2="372.8" pathLength="1" class="draw s2"/>
<path d="M 238.1 103.7 A 30.0 30.0 0 0 0 241.4 158.5" pathLength="1" class="draw s3 arc"/>
<path d="M 207.2 127.8 A 35.0 35.0 0 0 0 217.9 136.7" pathLength="1" class="draw s3 arc"/>
<path d="M 217.4 128.2 A 35.0 35.0 0 0 0 207.8 138.3" pathLength="1" class="draw s3 arc"/>
<line x1="251.9" y1="130.4" x2="120.1" y2="138.3" pathLength="1" class="draw s4 aux"/>
<path d="M 204.7 226.3 A 30.0 30.0 0 0 0 157.1 254.6" pathLength="1" class="draw s3 arc"/>
<path d="M 173.2 219.2 A 35.2 35.2 0 0 0 159.8 215.3" pathLength="1" class="draw s3 arc"/>
<path d="M 168.9 209.9 A 35.2 35.2 0 0 0 165.9 223.5" pathLength="1" class="draw s3 arc"/>
<line x1="186.9" y1="250.4" x2="120.1" y2="138.3" pathLength="1" class="draw s4 aux"/>
<path d="M 242.3 154.5 A 123.3 123.3 0 0 0 243.4 138.5" pathLength="1" class="draw s5 arc"/>
<path d="M 187.6 241.5 A 123.3 123.3 0 0 0 200.4 231.9" pathLength="1" class="draw s5 arc"/>
<path d="M 248.3 213.1 A 66.8 66.8 0 0 0 263.9 210.0" pathLength="1" class="draw s5 arc"/>
<path d="M 258.7 219.6 A 66.8 66.8 0 0 0 252.8 204.8" pathLength="1" class="draw s5 arc"/>
<line x1="120.1" y1="138.3" x2="218.7" y2="191.7" pathLength="1" class="draw s6 thick"/>
<circle cx="120.1" cy="138.3" r="112.1" pathLength="1" class="draw s7 hl"/>
<path d="M 214.8 198.7 L 207.8 194.9 L 211.6 187.9" class="thin s6"/>
<path d="M 169.0 274.5 A 30.0 30.0 0 0 0 216.6 246.2" pathLength="1" class="draw s9 arc"/>
<path d="M 204.8 290.9 A 35.2 35.2 0 0 0 207.8 277.3" pathLength="1" class="draw s9 arc"/>
<path d="M 200.5 281.6 A 35.2 35.2 0 0 0 213.9 285.5" pathLength="1" class="draw s9 arc"/>
<line x1="186.9" y1="250.4" x2="267.1" y2="385.2" pathLength="1" class="draw s10 aux"/>
<path d="M 307.1 246.2 A 30.0 30.0 0 0 0 357.4 272.2" pathLength="1" class="draw s9 arc"/>
<path d="M 318.4 277.1 A 35.9 35.9 0 0 0 321.9 290.5" pathLength="1" class="draw s9 arc"/>
<path d="M 312.8 285.8 A 35.9 35.9 0 0 0 325.8 280.9" pathLength="1" class="draw s9 arc"/>
<line x1="336.9" y1="250.4" x2="267.1" y2="385.2" pathLength="1" class="draw s10 aux"/>
<path d="M 212.7 247.3 A 148.3 148.3 0 0 0 198.2 253.9" pathLength="1" class="draw s11 arc"/>
<path d="M 336.1 253.9 A 148.3 148.3 0 0 0 321.6 247.3" pathLength="1" class="draw s11 arc"/>
<path d="M 271.9 205.5 A 80.3 80.3 0 0 0 261.7 193.2" pathLength="1" class="draw s11 arc"/>
<path d="M 272.6 193.2 A 80.3 80.3 0 0 0 262.4 205.5" pathLength="1" class="draw s11 arc"/>
<line x1="267.1" y1="385.2" x2="267.1" y2="250.4" pathLength="1" class="draw s12 thick"/>
<circle cx="267.1" cy="385.2" r="134.8" pathLength="1" class="draw s13 hl"/>
<path d="M 275.1 250.4 L 275.1 258.4 L 267.1 258.4" class="thin s12"/>
<circle cx="186.9" cy="250.4" r="2.8" class="dot s1"/>
<text x="170.4" y="264.9" class="lbl s1" text-anchor="middle">A</text>
<circle cx="336.9" cy="250.4" r="2.8" class="dot s1"/>
<text x="350.8" y="245.7" class="lbl s1" text-anchor="middle">B</text>
<circle cx="251.9" cy="130.4" r="2.8" class="dot s1"/>
<text x="259.9" y="121.5" class="lbl s1" text-anchor="middle">C</text>
<circle cx="120.1" cy="138.3" r="2.8" class="dot s4"/>
<text x="103.4" y="140.4" class="lbl s4" text-anchor="middle">E₁</text>
<circle cx="267.1" cy="385.2" r="2.8" class="dot s10"/>
<text x="267.1" y="406.2" class="lbl s10" text-anchor="middle">E₂</text>
<circle cx="218.7" cy="191.7" r="2.8" class="dot s6"/>
<text x="235.3" y="193.3" class="lbl s6" text-anchor="middle">H₁</text>
<circle cx="267.1" cy="250.4" r="2.8" class="dot s12"/>
<text x="256.7" y="242.0" class="lbl s12" text-anchor="middle">H₂</text>
</svg>
:::

**$CA$ বাহুকে স্পর্শ করা বহির্বৃত্ত:**

1. $BC$-কে $C$-এর দিকে এবং $BA$-কে $A$-এর দিকে বর্ধিত করি।
2. $C$ ও $A$ বিন্দুতে উৎপন্ন বহিঃস্থ কোণ দুটির (বর্ধিতাংশ ও $CA$-এর মাঝের কোণ) সমদ্বিখণ্ডক আঁকি। তারা $E_1$ বিন্দুতে ছেদ করে।
3. $E_1$ থেকে $CA$-এর ওপর $E_1H_1$ লম্ব আঁকি।
4. $E_1$-কে কেন্দ্র করে $E_1H_1$ ব্যাসার্ধে বৃত্ত আঁকি।

**$AB$ বাহুকে স্পর্শ করা বহির্বৃত্ত:**

1. $CA$-কে $A$-এর দিকে এবং $CB$-কে $B$-এর দিকে বর্ধিত করি।
2. $A$ ও $B$ বিন্দুতে উৎপন্ন বহিঃস্থ কোণ দুটির সমদ্বিখণ্ডক আঁকি। তারা $E_2$ বিন্দুতে ছেদ করে।
3. $E_2$ থেকে $AB$-এর ওপর $E_2H_2$ লম্ব আঁকি।
4. $E_2$-কে কেন্দ্র করে $E_2H_2$ ব্যাসার্ধে বৃত্ত আঁকি।

**প্রমাণ:** $E_1$ দুটি বহিঃস্থ কোণের সমদ্বিখণ্ডকের ওপর আছে। তাই $CA$ বাহু এবং $BC$, $BA$-এর বর্ধিতাংশ থেকে $E_1$-এর লম্ব দূরত্ব সমান। ফলে $E_1H_1$ ব্যাসার্ধের বৃত্ত ওই তিনটিকেই স্পর্শ করে (অনুসিদ্ধান্ত ১০)। $E_2$-এর ক্ষেত্রেও একই যুক্তি খাটে।
:::
:::

::: fig চিত্র: একটি ত্রিভুজের একটি অন্তর্বৃত্ত (সবুজ) ও তিনটি বহির্বৃত্ত (কমলা)
<svg viewBox="0 0 541 555" width="460" class="anim">
<polygon points="186.9,277.5 336.9,277.5 251.9,157.5" class="fillA s1"/>
<line x1="16.9" y1="277.5" x2="506.9" y2="277.5" pathLength="1" class="draw s1 thin"/>
<line x1="435.1" y1="416.2" x2="153.6" y2="18.8" pathLength="1" class="draw s1 thin"/>
<line x1="332.8" y1="8.0" x2="105.9" y2="427.0" pathLength="1" class="draw s1 thin"/>
<circle cx="256.6" cy="236.0" r="41.5" pathLength="1" class="draw s2 sC"/>
<circle cx="256.6" cy="236.0" r="2.8" class="dot s2"/>
<text x="256.6" y="228.0" class="lbl s2" text-anchor="middle">I</text>
<circle cx="403.6" cy="148.4" r="129.1" pathLength="1" class="draw s3 hl"/>
<circle cx="403.6" cy="148.4" r="2.8" class="dot s3"/>
<text x="419.6" y="153.4" class="lbl s3" text-anchor="middle">E</text>
<circle cx="120.1" cy="165.4" r="112.1" pathLength="1" class="draw s4 hl"/>
<circle cx="120.1" cy="165.4" r="2.8" class="dot s4"/>
<text x="104.1" y="170.4" class="lbl s4" text-anchor="middle">E₁</text>
<circle cx="267.1" cy="412.3" r="134.8" pathLength="1" class="draw s5 hl"/>
<circle cx="267.1" cy="412.3" r="2.8" class="dot s5"/>
<text x="267.1" y="433.3" class="lbl s5" text-anchor="middle">E₂</text>
<circle cx="186.9" cy="277.5" r="2.8" class="dot s1"/>
<text x="168.7" y="293.0" class="lbl s1" text-anchor="middle">A</text>
<circle cx="336.9" cy="277.5" r="2.8" class="dot s1"/>
<text x="350.2" y="270.4" class="lbl s1" text-anchor="middle">B</text>
<circle cx="251.9" cy="157.5" r="2.8" class="dot s1"/>
<text x="251.9" y="142.5" class="lbl s1" text-anchor="middle">C</text>
</svg>
:::

::: example নিজস্ব উদাহরণ: বহির্বৃত্তের ব্যাসার্ধ
$\triangle ABC$-এ $\angle A=90^\circ$, $AB=6$ সেমি, $AC=8$ সেমি, $BC=10$ সেমি। $BC$ বাহুকে স্পর্শ করা বহির্বৃত্তের ব্যাসার্ধ কত?

::: sol
ধরি, বহিঃকেন্দ্র $E$ এবং ব্যাসার্ধ $R$ সেমি। $E$ থেকে $AB$, $AC$ ও $BC$ রেখার লম্ব দূরত্ব প্রত্যেকটি $R$।

$ABEC$ চতুর্ভুজকে $AE$ কর্ণ দিয়ে অথবা $BC$ কর্ণ দিয়ে দুই ত্রিভুজে ভাগ করা যায়। দুইভাবেই মোট ক্ষেত্রফল সমান:
$$\triangle ABE+\triangle ACE=\triangle ABC+\triangle BCE$$
এখানে $\triangle ABC$-এর ক্ষেত্রফল $=\dfrac12\times6\times8=24$ বর্গ সেমি। তাই
$$\begin{aligned}
\frac12\cdot6R+\frac12\cdot8R &= 24+\frac12\cdot10R \\
7R-5R &= 24 \\
2R &= 24 \\
R &= 12
\end{aligned}$$
**উত্তর:** $12$ সেমি।
:::
:::

::: example নিজস্ব উদাহরণ: অন্তঃকেন্দ্র ও বহিঃকেন্দ্রে কোণ
$\triangle ABC$-এ $\angle A=70^\circ$। $O$ অন্তঃকেন্দ্র এবং $E$, $BC$ বাহুর দিকের বহিঃকেন্দ্র। $\angle BOC$ ও $\angle BEC$ নির্ণয় করো।

::: sol
$\angle B+\angle C=180^\circ-70^\circ=110^\circ$।

$BO$, $CO$ যথাক্রমে $\angle B$, $\angle C$-এর সমদ্বিখণ্ডক। $\triangle BOC$-এ,
$$\begin{aligned}
\angle BOC &= 180^\circ-\tfrac12(\angle B+\angle C) \\
&= 180^\circ-55^\circ=125^\circ
\end{aligned}$$
$BE$, $CE$ বহিঃস্থ কোণ দুটির সমদ্বিখণ্ডক। বহিঃস্থ কোণ দুটির সমষ্টি $=(180^\circ-\angle B)+(180^\circ-\angle C)=360^\circ-110^\circ=250^\circ$। $\triangle BEC$-এ,
$$\angle BEC=180^\circ-\tfrac12\times250^\circ=55^\circ$$
**উত্তর:** $\angle BOC=125^\circ$, $\angle BEC=55^\circ$। (দুটির যোগফল $180^\circ$, তাই $B, O, C, E$ সমবৃত্ত; উপপাদ্য ২৪।)
:::
:::
