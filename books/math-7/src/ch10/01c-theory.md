### উপপাদ্য ১ কীভাবে ব্যবহার করবে

::: steps বাহু-কোণ-বাহু দিয়ে প্রমাণ লেখার ধাপ
1. **ত্রিভুজ বাছো:** কোন দুটি ত্রিভুজ মেলাতে হবে, আগে নাম লেখো।
2. **প্রথম বাহু:** এক জোড়া সমান বাহু লেখো, পাশে কারণ।
3. **দ্বিতীয় বাহু:** আরেক জোড়া সমান বাহু লেখো, পাশে কারণ।
4. **মাঝের কোণ:** ঐ দুই বাহুর অন্তর্ভুক্ত কোণ সমান দেখাও।
5. **সিদ্ধান্ত:** ঠিক ক্রমে $\cong$ লেখো। এরপর দরকার হলে বাকি অনুরূপ বাহু বা কোণ সমান বলো।
:::

অনেক সময় সব তথ্য প্রশ্নে লেখা থাকে না; কিছু সমতা ছবির মধ্যেই লুকিয়ে থাকে। তিনটি খুব কাজের:

::: fig চিত্র: ছবিতে লুকিয়ে থাকা তিন রকম সমতা (কমলা দাগে দেখানো)
<svg viewBox="0 0 560 185" width="520" class="anim">
<polygon points="20,82 92,25 165,82" class="fillA"/>
<polygon points="20,82 92,140 165,82" class="fillB"/>
<line x1="20" y1="82" x2="165" y2="82" class="thick hl s1"/>
<text x="92" y="172" class="bn b s1" text-anchor="middle">সাধারণ বাহু</text>
<polygon points="212,113.7 280,82 236.3,29.9" class="fillA"/>
<polygon points="348,50.3 280,82 323.7,134.1" class="fillB"/>
<path d="M 263.7 89.6 A 18 18 0 0 1 268.4 68.2" class="arc s2"/>
<path d="M 296.3 74.4 A 18 18 0 0 1 291.6 95.8" class="arc s2"/>
<text x="280" y="172" class="bn b s2" text-anchor="middle">বিপ্রতীপ কোণ</text>
<polygon points="468,25 405,140 502.6,88.2" class="fillA"/>
<polygon points="468,25 531,140 433.4,88.2" class="fillB"/>
<path d="M 458.4 42.5 A 20 20 0 0 0 477.6 42.5" class="arc thick s3"/>
<text x="468" y="172" class="bn b s3" text-anchor="middle">সাধারণ কোণ</text>
</svg>
:::

::: cards লুকানো সমতা ধরার উপায়
- **সাধারণ বাহু**
  একটি বাহু দুটি ত্রিভুজেরই অংশ। নিজের সাথে নিজে তো সমানই।
- **বিপ্রতীপ কোণ**
  দুটি সরলরেখা ছেদ করলে মুখোমুখি কোণ দুটি সমান।
- **সাধারণ কোণ**
  দুটি ত্রিভুজ একটি কোণ ভাগাভাগি করে, তাই কোণটি দুটিতেই সমান।
:::

::: example উদাহরণ ১ (পাঠ্যবই পৃষ্ঠা ১৪৮)
চিত্রে $AO=OB$ এবং $CO=OD$। প্রমাণ করো যে, $\triangle AOD\cong\triangle BOC$।

::: sol
::: fig চিত্র: $AB$ ও $CD$ পরস্পর $O$ বিন্দুতে ছেদ করেছে
<svg viewBox="0 0 300 230" width="280" class="anim">
<line x1="58.3" y1="179.2" x2="241.7" y2="50.8" pathLength="1" class="draw s1"/>
<line x1="186.6" y1="183.9" x2="113.4" y2="46.1" pathLength="1" class="draw s1"/>
<line x1="58.3" y1="179.2" x2="113.4" y2="46.1" pathLength="1" class="draw s2"/>
<line x1="241.7" y1="50.8" x2="186.6" y2="183.9" pathLength="1" class="draw s2"/>
<line x1="107" y1="151.2" x2="101.3" y2="143" class="s3"/>
<line x1="198.7" y1="87" x2="193" y2="78.8" class="s3"/>
<line x1="173.8" y1="149.1" x2="165" y2="153.8" class="s3"/>
<line x1="171.7" y1="145.1" x2="162.8" y2="149.8" class="s3"/>
<line x1="137.2" y1="80.2" x2="128.3" y2="84.9" class="s3"/>
<line x1="135" y1="76.2" x2="126.2" y2="80.9" class="s3"/>
<path d="M 136.1 124.8 A 17 17 0 0 1 142 100" class="arc s4"/>
<path d="M 163.9 105.2 A 17 17 0 0 1 158 130" class="arc s4"/>
<circle cx="150" cy="115" r="2.5" class="dot s1"/>
<text x="47.3" y="189.2" class="lbl s1" text-anchor="middle">A</text>
<text x="252.7" y="47.8" class="lbl s1" text-anchor="middle">B</text>
<text x="194.6" y="198.9" class="lbl s1" text-anchor="middle">C</text>
<text x="107.4" y="38.1" class="lbl s1" text-anchor="middle">D</text>
<text x="152" y="145" class="lbl s1" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $AB$ ও $CD$ রেখাংশ $O$ বিন্দুতে ছেদ করেছে; $AO=OB$, $CO=OD$। প্রমাণ করতে হবে, $\triangle AOD\cong\triangle BOC$।

**প্রমাণ:** $\triangle AOD$ ও $\triangle BOC$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AO=BO$ | দেওয়া আছে |
| ২. $OD=OC$ | দেওয়া আছে |
| ৩. অন্তর্ভুক্ত $\angle AOD$ = অন্তর্ভুক্ত $\angle BOC$ | বিপ্রতীপ কোণ পরস্পর সমান |
| ৪. $\therefore \triangle AOD\cong\triangle BOC$ | বাহু-কোণ-বাহু উপপাদ্য **(প্রমাণিত)** |

**ক্রম মিলিয়ে দেখো:** $A\to B$, $O\to O$, $D\to C$। তাই এখান থেকে আরও বলা যায় $AD=BC$, $\angle A=\angle B$ এবং $\angle D=\angle C$।
:::
:::

::: example বাড়তি উদাহরণ ৪: পুকুরে না নেমে প্রস্থ মাপা
পুকুরের দুই পাড়ে $A$ ও $B$ দুটি খুঁটি। মিতু ডাঙায় $O$ বিন্দু বেছে $AO$ কে $C$ পর্যন্ত বাড়াল যেন $OC=AO$ হয়, আর $BO$ কে $D$ পর্যন্ত বাড়াল যেন $OD=BO$ হয়। এরপর ফিতা দিয়ে মেপে পেল $CD=48$ মিটার। $A$ থেকে $B$ এর দূরত্ব কত?

::: sol
::: fig চিত্র: ডাঙায় একটি সর্বসম ত্রিভুজ বানিয়ে পুকুরের প্রস্থ মাপা
<svg viewBox="0 0 380 290" width="340" class="anim">
<ellipse cx="190" cy="38.1" rx="87" ry="26" class="fillA sA"/>
<text x="190" y="37" class="bn tA" text-anchor="middle">পুকুর</text>
<line x1="111.2" y1="49.1" x2="268.8" y2="49.1" class="dash"/>
<line x1="111.2" y1="49.1" x2="268.8" y2="250.9" pathLength="1" class="draw s1"/>
<line x1="268.8" y1="49.1" x2="111.2" y2="250.9" pathLength="1" class="draw s2"/>
<line x1="268.8" y1="250.9" x2="111.2" y2="250.9" pathLength="1" class="draw hl s3"/>
<line x1="146.7" y1="102.6" x2="154.5" y2="96.5" class="s1"/>
<line x1="225.5" y1="203.5" x2="233.3" y2="197.4" class="s1"/>
<line x1="226.8" y1="94.7" x2="234.7" y2="100.9" class="s2"/>
<line x1="224.1" y1="98.3" x2="232" y2="104.4" class="s2"/>
<line x1="148" y1="195.6" x2="155.9" y2="201.7" class="s2"/>
<line x1="145.3" y1="199.1" x2="153.2" y2="205.3" class="s2"/>
<path d="M 202.3 134.2 A 20 20 0 0 0 177.7 134.2" class="arc s4"/>
<path d="M 177.7 165.8 A 20 20 0 0 0 202.3 165.8" class="arc s4"/>
<circle cx="190" cy="150" r="2.5" class="dot "/>
<text x="96" y="58" class="lbl" text-anchor="middle">A</text>
<text x="284" y="58" class="lbl" text-anchor="middle">B</text>
<text x="280.8" y="260.9" class="lbl s1" text-anchor="middle">C</text>
<text x="99.2" y="260.9" class="lbl s2" text-anchor="middle">D</text>
<text x="208" y="155" class="lbl" text-anchor="middle">O</text>
<text x="190" y="272.9" class="bn small s3" text-anchor="middle">48 মিটার (মেপে পাওয়া)</text>
</svg>
:::

$\triangle AOB$ ও $\triangle COD$-এ

1. $AO=CO$ (মিতু এভাবেই মেপে নিয়েছে)
2. $BO=DO$ (একই কারণে)
3. অন্তর্ভুক্ত $\angle AOB$ = অন্তর্ভুক্ত $\angle COD$ (বিপ্রতীপ কোণ)

$\therefore \triangle AOB\cong\triangle COD$ (বাহু-কোণ-বাহু উপপাদ্য)।

সর্বসম ত্রিভুজের অনুরূপ বাহু সমান, তাই $AB=CD=48$ মিটার।

**উত্তর:** $48$ মিটার
:::
:::

::: example বাড়তি উদাহরণ ৫: সাধারণ কোণ কাজে লাগানো
$\triangle ABC$-এ $AB=AC$। $AB$ এর উপর $D$ এবং $AC$ এর উপর $E$ এমন দুটি বিন্দু যে $AD=AE$। প্রমাণ করো যে, $BE=CD$।

::: sol
::: fig চিত্র: $AB=AC$, $AD=AE$
<svg viewBox="0 0 300 250" width="280" class="anim">
<line x1="150" y1="28" x2="50" y2="215" class=""/>
<line x1="150" y1="28" x2="250" y2="215" class=""/>
<line x1="50" y1="215" x2="250" y2="215" class="thin"/>
<line x1="50" y1="215" x2="205" y2="130.9" pathLength="1" class="draw s1 sA"/>
<line x1="250" y1="215" x2="95" y2="130.9" pathLength="1" class="draw s2 hl"/>
<path d="M 138.7 49.2 A 24 24 0 0 0 161.3 49.2" class="arc s3"/>
<circle cx="95" cy="130.9" r="2.5" class="dot "/>
<circle cx="205" cy="130.9" r="2.5" class="dot "/>
<text x="150" y="18" class="lbl" text-anchor="middle">A</text>
<text x="37" y="224" class="lbl" text-anchor="middle">B</text>
<text x="263" y="224" class="lbl" text-anchor="middle">C</text>
<text x="82" y="132.9" class="lbl" text-anchor="middle">D</text>
<text x="218" y="132.9" class="lbl" text-anchor="middle">E</text>
</svg>
:::

$BE$ আছে $\triangle ABE$-তে, আর $CD$ আছে $\triangle ACD$-তে। ত্রিভুজ দুটি একটির উপর আরেকটি উঠে আছে, তাই আলাদা করে এঁকে নিলে বুঝতে সুবিধা হয়।

::: fig চিত্র: ত্রিভুজ দুটি আলাদা করে আঁকা
<svg viewBox="0 0 520 232" width="480">
<polygon points="130,25 30,212 185,127.9" class="fillA"/>
<path d="M 118.7 46.2 A 24 24 0 0 0 141.3 46.2" class="arc"/>
<text x="130" y="17" class="lbl" text-anchor="middle">A</text>
<text x="18" y="220" class="lbl" text-anchor="middle">B</text>
<text x="198" y="131.9" class="lbl" text-anchor="middle">E</text>
<polygon points="400,25 500,212 345,127.9" class="fillB"/>
<path d="M 388.7 46.2 A 24 24 0 0 0 411.3 46.2" class="arc"/>
<text x="400" y="17" class="lbl" text-anchor="middle">A</text>
<text x="513" y="220" class="lbl" text-anchor="middle">C</text>
<text x="332" y="131.9" class="lbl" text-anchor="middle">D</text>
</svg>
:::

**প্রমাণ:** $\triangle ABE$ ও $\triangle ACD$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=AC$ | দেওয়া আছে |
| ২. $AE=AD$ | দেওয়া আছে |
| ৩. অন্তর্ভুক্ত $\angle BAE$ = অন্তর্ভুক্ত $\angle CAD$ | একই কোণ $\angle A$, দুটি ত্রিভুজেই আছে |
| ৪. $\therefore \triangle ABE\cong\triangle ACD$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore BE=CD$ | সর্বসম ত্রিভুজের অনুরূপ বাহু **(প্রমাণিত)** |
:::
:::

### উপপাদ্য ২: সমান বাহুর বিপরীত কোণও সমান

::: concept কাগজ ভাঁজ করে দেখো
কাগজে একটি সমদ্বিবাহু ত্রিভুজ কাটো, যেখানে $AB=AC$। এবার $A$ দিয়ে মাঝ বরাবর এমনভাবে ভাঁজ করো যেন $AB$ গিয়ে $AC$ এর উপর পড়ে। দেখবে $B$ কোণাটি $C$ কোণার উপর হুবহু মিলে গেছে। অর্থাৎ $\angle B$ আর $\angle C$ সমান।
:::

::: fig চিত্র: সমদ্বিবাহু ত্রিভুজ ভাঁজ করলে $\angle B$ ও $\angle C$ মিলে যায়
<svg viewBox="0 0 520 215" width="480" class="anim">
<polygon points="110,25 35,170 185,170" class="fillA"/>
<line x1="110" y1="25" x2="110" y2="170" class="dash hl s1"/>
<line x1="68.1" y1="95.2" x2="76.9" y2="99.8" class=""/>
<line x1="143.1" y1="99.8" x2="151.9" y2="95.2" class=""/>
<path d="M 60 95 Q 110 60 158 92" class="aux arrow s1"/>
<text x="110" y="16" class="lbl" text-anchor="middle">A</text>
<text x="24" y="178" class="lbl" text-anchor="middle">B</text>
<text x="196" y="178" class="lbl" text-anchor="middle">C</text>
<text x="110" y="202" class="bn s1" text-anchor="middle">মাঝ বরাবর ভাঁজ করো</text>
<line x1="225" y1="110" x2="285" y2="110" class="aux arrow s2"/>
<polygon points="350,25 350,170 425,170" class="fillA s2"/>
<polygon points="350,25 350,170 425,170" class="fillB s2"/>
<path d="M 414 148.7 A 24 24 0 0 0 401 170" class="arc s3"/>
<text x="350" y="16" class="lbl s2" text-anchor="middle">A</text>
<text x="454" y="180" class="lbl s2" text-anchor="middle">C (B)</text>
<text x="385" y="202" class="bn s2" text-anchor="middle">B গিয়ে পড়ল C এর উপর</text>
</svg>
:::

::: formula উপপাদ্য ২
কোনো ত্রিভুজের দুটি বাহু সমান হলে, ঐ দুই বাহুর **বিপরীত** কোণ দুটিও সমান।

$$\triangle ABC\text{-এ } AB=AC \ \Rightarrow\ \angle ABC=\angle ACB$$
:::

কোন কোণ কোন বাহুর বিপরীত? বাহুর নামে যে শীর্ষটি *নেই*, কোণটি সেখানে। $AB$ এর বিপরীত কোণ $\angle C$; $AC$ এর বিপরীত কোণ $\angle B$। তাই $AB=AC$ হলে সমান কোণ দুটি $\angle B$ ও $\angle C$; $\angle A$ **নয়**।

::: fig চিত্র: উপপাদ্য ২ — $\angle BAC$ এর সমদ্বিখণ্ডক $AD$
<svg viewBox="0 0 300 255" width="280" class="anim">
<line x1="150" y1="28" x2="50" y2="215" pathLength="1" class="draw s1"/>
<line x1="150" y1="28" x2="250" y2="215" pathLength="1" class="draw s1"/>
<line x1="50" y1="215" x2="250" y2="215" pathLength="1" class="draw s1"/>
<line x1="95.6" y1="119.1" x2="104.4" y2="123.9" class="s2"/>
<line x1="195.6" y1="123.9" x2="204.4" y2="119.1" class="s2"/>
<line x1="150" y1="28" x2="150" y2="215" pathLength="1" class="draw hl s3"/>
<path d="M 137.7 50.9 A 26 26 0 0 0 150 54" class="arc s4"/>
<path d="M 150 54 A 26 26 0 0 0 162.3 50.9" class="arc s4"/>
<path d="M 60.4 195.6 A 22 22 0 0 1 72 215" class="arc s5"/>
<path d="M 62.3 192.1 A 26 26 0 0 1 76 215" class="arc s5"/>
<path d="M 239.6 195.6 A 22 22 0 0 0 228 215" class="arc s5"/>
<path d="M 237.7 192.1 A 26 26 0 0 0 224 215" class="arc s5"/>
<text x="150" y="18" class="lbl s1" text-anchor="middle">A</text>
<text x="37" y="224" class="lbl s1" text-anchor="middle">B</text>
<text x="263" y="224" class="lbl s1" text-anchor="middle">C</text>
<text x="150" y="234" class="lbl s3" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $AB=AC$। প্রমাণ করতে হবে, $\angle ABC=\angle ACB$।

**অঙ্কন:** $\angle BAC$ এর সমদ্বিখণ্ডক $AD$ আঁকি, যা $BC$ কে $D$ বিন্দুতে ছেদ করে। (এটিই কাগজের সেই ভাঁজ।)

**প্রমাণ:** $\triangle ABD$ ও $\triangle ACD$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=AC$ | দেওয়া আছে |
| ২. $AD$ দুটি ত্রিভুজেরই বাহু | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle BAD$ = অন্তর্ভুক্ত $\angle CAD$ | অঙ্কন অনুসারে $AD$ কোণটিকে সমান দুই ভাগ করেছে |
| ৪. $\therefore \triangle ABD\cong\triangle ACD$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore \angle ABD=\angle ACD$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |
| ৬. অর্থাৎ $\angle ABC=\angle ACB$ | $D$ বিন্দু $BC$ এর উপর আছে **(প্রমাণিত)** |

::: example বাড়তি উদাহরণ ৬: সমদ্বিবাহু ত্রিভুজের কোণ বের করা

(ক) $\triangle ABC$-এ $AB=AC$ এবং $\angle A=40^\circ$। $\angle B$ ও $\angle C$ কত?

(খ) $\triangle PQR$-এ $PQ=PR$ এবং $\angle R=65^\circ$। $\angle P$ কত?

::: sol
::: fig চিত্র: একটিতে শীর্ষকোণ জানা, অন্যটিতে ভূমি-সংলগ্ন কোণ জানা
<svg viewBox="0 0 480 220" width="440">
<polygon points="120,30 69,170 171,170" class="fillA"/>
<line x1="89.8" y1="98.3" x2="99.2" y2="101.7" class=""/>
<line x1="140.8" y1="101.7" x2="150.2" y2="98.3" class=""/>
<path d="M 112.5 50.7 A 22 22 0 0 0 127.5 50.7" class="arc"/>
<text x="120" y="80" class="num" text-anchor="middle">40°</text>
<path d="M 164.8 153.1 A 18 18 0 0 0 153 170" class="arc"/>
<text x="140" y="161" class="num" text-anchor="middle">?</text>
<path d="M 75.2 153.1 A 18 18 0 0 1 87 170" class="arc"/>
<text x="98" y="161" class="num" text-anchor="middle">?</text>
<text x="120" y="20" class="lbl" text-anchor="middle">A</text>
<text x="57" y="180" class="lbl" text-anchor="middle">B</text>
<text x="183" y="180" class="lbl" text-anchor="middle">C</text>
<polygon points="350,30 284.7,170 415.3,170" class="fillB"/>
<line x1="312.8" y1="97.9" x2="321.9" y2="102.1" class=""/>
<line x1="378.1" y1="102.1" x2="387.2" y2="97.9" class=""/>
<path d="M 340.7 49.9 A 22 22 0 0 0 359.3 49.9" class="arc"/>
<text x="350" y="80" class="num" text-anchor="middle">?</text>
<path d="M 407.7 153.7 A 18 18 0 0 0 397.3 170" class="arc"/>
<text x="384.3" y="161" class="num" text-anchor="middle">65°</text>
<text x="350" y="20" class="lbl" text-anchor="middle">P</text>
<text x="272.7" y="180" class="lbl" text-anchor="middle">Q</text>
<text x="427.3" y="180" class="lbl" text-anchor="middle">R</text>
<text x="120" y="205" class="bn" text-anchor="middle">(ক)</text>
<text x="350" y="205" class="bn" text-anchor="middle">(খ)</text>
</svg>
:::

**(ক)** $AB=AC$, তাই $\angle B=\angle C$ (উপপাদ্য ২)। তিন কোণের যোগফল $180^\circ$, সুতরাং

$$\begin{aligned}
\angle B+\angle C &= 180^\circ-40^\circ = 140^\circ \\
\therefore \angle B=\angle C &= 140^\circ\div 2 = 70^\circ
\end{aligned}$$

**(খ)** $PQ=PR$, তাই $\angle Q=\angle R=65^\circ$ (উপপাদ্য ২)। সুতরাং

$$\begin{aligned}
\angle P &= 180^\circ-(65^\circ+65^\circ) \\
&= 180^\circ-130^\circ \\
&= 50^\circ
\end{aligned}$$

**উত্তর:** (ক) $\angle B=\angle C=70^\circ$; (খ) $\angle P=50^\circ$
:::
:::
