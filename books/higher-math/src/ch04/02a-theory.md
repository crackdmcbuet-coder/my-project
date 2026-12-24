## ৪.২ ত্রিভুজ অঙ্কনের উদাহরণ ও কাজ

এই অংশে সংখ্যা দিয়ে ত্রিভুজ আঁকব। বেশির ভাগ প্রশ্নে দুই বাহুর আলাদা মাপ থাকে না, থাকে তাদের **সমষ্টি**, **অন্তর** বা পুরো **পরিসীমা**। তিন ক্ষেত্রেই মূল কৌশল একটি: বাঁকা পথকে সোজা রেখাংশে বদলে নেওয়া।

::: concept ভাঁজ খোলা আর ভাঁজ করা
৪.১-এর দড়ির কৌশলটিই এখানে কাজে লাগবে, তবে এবার $A$ খোঁজা হবে **লম্বদ্বিখণ্ডক** দিয়ে।

- $C$ প্রান্তটি ধরে $BA$ বরাবর **বাইরের দিকে** সোজা করলে প্রান্তটি $D$-তে পৌঁছায়। তখন $AD=AC$, তাই $BD=AB+AC$।
- $C$ প্রান্তটি ঘুরিয়ে $AB$-এর উপর **ভেতরের দিকে** ফেললে প্রান্তটি পড়ে $D$-তে। তখনও $AD=AC$, কিন্তু $BD=AB-AC$।

দুই ক্ষেত্রেই $A$ বিন্দু $C$ ও $D$ থেকে সমদূরবর্তী। অর্থাৎ **$A$ থাকে $CD$-এর লম্বদ্বিখণ্ডকের উপর**।
:::

::: fig চিত্র: বাঁয়ে $AC$-কে বাইরে ঘুরিয়ে সমষ্টি, ডানে $AC$-কে $AB$-এর উপর ফেলে অন্তর
<svg viewBox="0 0 470 222" width="460" class="anim">
<polygon points="28.0,190.0 163.0,190.0 64.0,127.6" class="fillA s1"/>
<line x1="64.0" y1="127.6" x2="122.5" y2="26.3" pathLength="1" class="draw hl s2"/>
<path d="M163.0 190.0 A117.0 117.0 0 0 0 122.5 26.3" class="dash aux s2"/>
<line x1="110.8" y1="163.1" x2="116.2" y2="154.6" class="thin hl s2"/>
<line x1="97.6" y1="79.5" x2="88.9" y2="74.5" class="thin hl s2"/>
<text x="18.0" y="204.0" class="lbl s1" text-anchor="middle">B</text>
<text x="171.0" y="205.0" class="lbl s1" text-anchor="middle">C</text>
<text x="51.0" y="131.6" class="lbl s1" text-anchor="middle">A</text>
<text x="109.5" y="30.3" class="lbl s2" text-anchor="middle">D</text>
<text x="95.5" y="218.0" class="num s2" text-anchor="middle">BD = AB + AC</text>
<polygon points="271.0,190.0 406.0,190.0 358.7,116.4" class="fillA s3"/>
<line x1="271.0" y1="190.0" x2="291.7" y2="172.6" pathLength="1" class="draw hl thick s4"/>
<path d="M291.7 172.6 A87.5 87.5 0 0 0 406.0 190.0" class="dash aux s4"/>
<line x1="378.1" y1="155.9" x2="386.6" y2="150.5" class="thin hl s4"/>
<line x1="322.0" y1="140.7" x2="328.4" y2="148.4" class="thin hl s4"/>
<text x="261.0" y="204.0" class="lbl s3" text-anchor="middle">B</text>
<text x="414.0" y="205.0" class="lbl s3" text-anchor="middle">C</text>
<text x="358.7" y="107.4" class="lbl s3" text-anchor="middle">A</text>
<text x="285.7" y="163.6" class="lbl s4" text-anchor="middle">D</text>
<circle cx="291.7" cy="172.6" r="2.5" class="dot s4"/>
<circle cx="122.5" cy="26.3" r="2.5" class="dot s2"/>
<text x="338.5" y="218.0" class="num s4" text-anchor="middle">BD = AB − AC</text>
</svg>
:::

এই অংশের প্রমাণে লাগবে ৪.১-এর দুটি জানা কথা: লম্বদ্বিখণ্ডকের যেকোনো বিন্দু রেখাংশের দুই প্রান্ত থেকে সমদূরবর্তী ($A$ বিন্দু $CD$-এর লম্বদ্বিখণ্ডকের উপর থাকলে $AC=AD$), আর বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণ দুটির সমষ্টির সমান।

### ভূমি, ভূমিসংলগ্ন কোণ ও অপর দুই বাহুর সমষ্টি

::: steps সমষ্টি দেওয়া থাকলে আঁকার সাধারণ পদ্ধতি
1. **ভূমি:** রেখা $BX$ থেকে $BC=a$ কাটো।
2. **কোণ:** $B$ বিন্দুতে দেওয়া কোণের সমান $\angle XBY$ আঁকো।
3. **সমষ্টি:** $BY$ থেকে $BD=s$ কাটো, যেখানে $s=AB+AC$।
4. **যোগ:** $C, D$ যোগ করো।
5. **শীর্ষ:** $CD$-এর লম্বদ্বিখণ্ডক আঁকো; তা $BD$-কে যেখানে কাটে সেটিই $A$।
6. **শেষ:** $A, C$ যোগ করো।
:::

::: formula অঙ্কনের শর্ত
ত্রিভুজের দুই বাহুর সমষ্টি তৃতীয় বাহু অপেক্ষা বড়। তাই $s>a$ হতেই হবে। $s\leq a$ হলে এমন কোনো ত্রিভুজ নেই।
:::

::: compare সম্পাদ্য ২ আর এই পদ্ধতির পার্থক্য
| বিষয় | সম্পাদ্য ২ | উদাহরণ ১-এর পদ্ধতি |
|---|---|---|
| দেওয়া কোণ | শিরঃকোণ $\angle A$ | ভূমিসংলগ্ন কোণ $\angle B$ |
| প্রথমে আঁকা হয় | সমষ্টির রেখাংশ $s$ | ভূমি $a$ |
| কোণটি যেভাবে লাগে | অর্ধেক করে, $D$ বিন্দুতে | পুরোটা, $B$ বিন্দুতে |
| $C$ পাওয়া যায় | $B$ কেন্দ্রিক, $a$ ব্যাসার্ধের চাপ দিয়ে | শুরুতেই, $BC=a$ কেটে |
| $A$ পাওয়া যায় | $C$-তে সমান কোণ এঁকে | $CD$-এর লম্বদ্বিখণ্ডক দিয়ে |
:::

::: warn
আঁকা শুরুর আগে দেখে নাও কোণটি **শিরঃকোণ** না **ভূমিসংলগ্ন কোণ**। ভূমি ও সমষ্টির সাথে ভূমিসংলগ্ন কোণ দেওয়া থাকলে $B$ বিন্দুতে পুরো কোণটিই আঁকতে হয়, অর্ধেক নয়।
:::

::: example উদাহরণ ১
একটি ত্রিভুজের ভূমি $5$ সেমি, ভূমিসংলগ্ন একটি কোণ $60^\circ$ এবং অপর দুই বাহুর সমষ্টি $7$ সেমি। ত্রিভুজটি আঁকো।

::: sol
**বিশেষ নির্বচন:** ভূমি $BC=5$ সেমি, $\angle ABC=60^\circ$ এবং $AB+AC=7$ সেমি। $\triangle ABC$ আঁকতে হবে। এখানে $7>5$, তাই অঙ্কন সম্ভব।

::: fig চিত্র: $BC=5$ সেমি, $\angle B=60^\circ$, $BD=AB+AC=7$ সেমি
<svg viewBox="0 0 360 300" width="330" class="anim">
<polygon points="50.0,268.0 230.0,268.0 98.0,184.9" class="fillA s6"/>
<line x1="50.0" y1="268.0" x2="258.8" y2="268.0" pathLength="1" class="draw  s1"/>
<path d="M229.8 276.0 A180.0 180.0 0 0 0 229.8 260.0" class="arc s1"/>
<text x="40.0" y="282.0" class="lbl s1" text-anchor="middle">B</text>
<text x="233.0" y="288.0" class="lbl s1" text-anchor="middle">C</text>
<text x="266.8" y="273.0" class="lbl s1" text-anchor="middle">X</text>
<text x="140.0" y="288.0" class="bn s1" text-anchor="middle">5 সেমি</text>
<line x1="50.0" y1="268.0" x2="188.6" y2="27.9" pathLength="1" class="draw  s2"/>
<text x="192.6" y="21.9" class="lbl s2" text-anchor="middle">Y</text>
<path d="M84.2 268.0 A34.2 34.2 0 0 0 60.6 235.5" pathLength="1" class="draw arc s2"/>
<path d="M73.5 235.5 A34.2 34.2 0 0 0 61.4 242.5" class="arc s2"/>
<text x="84.6" y="250.9" class="num s2" text-anchor="start">60°</text>
<path d="M182.9 53.9 A252.0 252.0 0 0 0 169.0 45.9" class="arc s3"/>
<text x="162.0" y="51.8" class="lbl s3" text-anchor="middle">D</text>
<circle cx="176.0" cy="49.8" r="2.5" class="dot s3"/>
<line x1="230.0" y1="268.0" x2="176.0" y2="49.8" pathLength="1" class="draw  s4"/>
<path d="M136.0 171.1 A135.0 135.0 0 0 0 125.2 182.9" class="arc s5"/>
<path d="M123.0 173.9 A135.0 135.0 0 0 0 138.0 179.3" class="arc s5"/>
<path d="M283.0 143.8 A135.0 135.0 0 0 0 268.0 138.4" class="arc s5"/>
<path d="M270.0 146.7 A135.0 135.0 0 0 0 280.8 134.9" class="arc s5"/>
<line x1="297.4" y1="135.5" x2="66.7" y2="192.6" pathLength="1" class="draw aux s5"/>
<path d="M201.6 153.1 L195.7 154.5 L197.2 160.3" class="thin s5"/>
<text x="214.0" y="149.9" class="lbl s5" text-anchor="middle">L</text>
<circle cx="98.0" cy="184.9" r="2.5" class="dot s5"/>
<text x="88.0" y="176.9" class="lbl s5" text-anchor="middle">A</text>
<line x1="98.0" y1="184.9" x2="230.0" y2="268.0" pathLength="1" class="draw hl thick s6"/>
<line x1="161.3" y1="230.7" x2="166.7" y2="222.2" class="thin hl s6"/>
<line x1="141.3" y1="119.8" x2="132.7" y2="114.8" class="thin hl s6"/>
</svg>
:::

<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. যেকোনো রেখা $BX$ থেকে $BC=5$ সেমি কেটে নাও।
2. $B$ বিন্দুতে $\angle XBY=60^\circ$ আঁকো। (কম্পাসে $B$ কেন্দ্র করে একটি চাপ আঁকো; চাপটি $BX$-কে যেখানে কাটে সেখান থেকে একই ব্যাসার্ধে চাপটিকে কাটো।)
3. $BY$ থেকে $BD=7$ সেমি কেটে নাও।
4. $C, D$ যোগ করো।
5. $C$ ও $D$-কে কেন্দ্র করে $CD$-এর অর্ধেকের বেশি একই ব্যাসার্ধ নিয়ে $CD$-এর উভয় পাশে চাপ আঁকো। চাপগুলোর ছেদবিন্দু দুটি যোগ করলে $CD$-এর লম্বদ্বিখণ্ডক পাওয়া যায়। এটি $CD$-কে $L$ বিন্দুতে ও $BD$-কে $A$ বিন্দুতে ছেদ করে।
6. $A, C$ যোগ করো।

তাহলে $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

<p style="break-after:avoid"><strong>প্রমাণ:</strong></p>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BC=5$ সেমি ও $\angle ABC=60^\circ$ | অঙ্কন অনুসারে |
| ২. $AD=AC$ | $A$ বিন্দু $CD$-এর লম্বদ্বিখণ্ডক $AL$-এর উপর |
| ৩. $BA+AC=BA+AD=BD$ | ধাপ ২; $A$ বিন্দু $BD$-এর উপর |
| ৪. $\therefore AB+AC=7$ সেমি | $BD=7$ সেমি **(প্রমাণিত)** |
:::
:::

::: tip হিসাব করে নিজের আঁকা যাচাই
উদাহরণ ১-এ ধরো $AB=c$, তাহলে $AC=7-c$। $\angle B=60^\circ$ বলে $BC$-এর উপর $AB$-এর লম্ব অভিক্ষেপ $c\cos60^\circ=\dfrac c2$। সূক্ষ্মকোণের বিপরীত বাহুর উপপাদ্য থেকে
$$\begin{aligned}
(7-c)^2 &= c^2+5^2-2\cdot5\cdot\frac c2\\
49-14c+c^2 &= c^2+25-5c\\
24 &= 9c\\
c &= \frac83\approx2.67
\end{aligned}$$
অর্থাৎ $AB\approx2.7$ সেমি ও $AC\approx4.3$ সেমি। স্কেল দিয়ে মেপে এর কাছাকাছি পেলে তোমার অঙ্কন ঠিক আছে।
:::

::: warn
$BD=7$ সেমি কাটার পর $D$-কেই শীর্ষবিন্দু ধরে নিও না। $BD$ হলো দুই বাহুর *সমষ্টি*; শীর্ষবিন্দু $A$ থাকে $B$ ও $D$-এর মাঝখানে, লম্বদ্বিখণ্ডকের ছেদবিন্দুতে।
:::

### ভূমি, ভূমিসংলগ্ন কোণ ও অপর দুই বাহুর অন্তর

অন্তর $d$ দেওয়া থাকলে আগে দেখতে হবে কোন বাহুটি বড়। দেওয়া কোণটি $B$-তে হলে $AB$ বড় হতে পারে, আবার $AC$-ও বড় হতে পারে। দুই ক্ষেত্রে $D$ বিন্দু $B$-এর দুই পাশে বসে।

::: compare অন্তরের দুই ক্ষেত্র
| বিষয় | $AB-AC=d$ | $AC-AB=d$ |
|---|---|---|
| $D$ কোথায় | $BY$ রশ্মির উপর | $YB$-এর বর্ধিতাংশের উপর |
| $BD$ | $d$ | $d$ |
| সম্পর্ক | $AB=AD+BD$ | $AD=AB+BD$ |
| $AD=AC$ বসালে | $AB-AC=BD=d$ | $AC-AB=BD=d$ |
:::

::: steps অন্তর দেওয়া থাকলে আঁকার সাধারণ পদ্ধতি
1. **ভূমি:** $BX$ থেকে $BC=a$ কাটো।
2. **কোণ:** $B$-তে দেওয়া কোণের সমান $\angle CBY$ আঁকো।
3. **অন্তর:** $AB$ বড় হলে $BY$ থেকে, আর $AC$ বড় হলে $YB$-এর বর্ধিতাংশ থেকে $BD=d$ কাটো।
4. **যোগ:** $C, D$ যোগ করো।
5. **শীর্ষ:** $CD$-এর লম্বদ্বিখণ্ডক $BY$-কে যেখানে কাটে সেটিই $A$।
6. **শেষ:** $A, C$ যোগ করো।
:::

::: example উদাহরণ ২
একটি ত্রিভুজের ভূমি $7.5$ সেমি, ভূমিসংলগ্ন একটি কোণ $45^\circ$ এবং অপর দুই বাহুর অন্তর $2.5$ সেমি। ত্রিভুজটি আঁকো।

::: sol
**বিশেষ নির্বচন:** ভূমি $BC=7.5$ সেমি, $\angle ABC=45^\circ$ এবং অপর দুই বাহুর অন্তর $2.5$ সেমি। কোন বাহুটি বড় তা বলা নেই, তাই দুটি ক্ষেত্রই আঁকতে হবে।

**ক্ষেত্র ১: $AB-AC=2.5$ সেমি**

::: fig চিত্র: ক্ষেত্র ১ — $D$ বিন্দু $BY$-এর উপর, $BD=2.5$ সেমি
<svg viewBox="0 0 340 322" width="320" class="anim">
<polygon points="34.0,268.0 289.0,268.0 248.4,53.6" class="fillA s6"/>
<line x1="34.0" y1="268.0" x2="312.8" y2="268.0" pathLength="1" class="draw  s1"/>
<path d="M288.9 276.0 A255.0 255.0 0 0 0 288.9 260.0" class="arc s1"/>
<text x="24.0" y="282.0" class="lbl s1" text-anchor="middle">B</text>
<text x="292.0" y="288.0" class="lbl s1" text-anchor="middle">C</text>
<text x="320.8" y="273.0" class="lbl s1" text-anchor="middle">X</text>
<text x="108.8" y="288.0" class="bn s1" text-anchor="middle">7.5 সেমি</text>
<line x1="34.0" y1="268.0" x2="262.8" y2="39.2" pathLength="1" class="draw  s2"/>
<text x="267.8" y="34.2" class="lbl s2" text-anchor="middle">Y</text>
<path d="M66.3 268.0 A32.3 32.3 0 0 0 12.4 244.0" pathLength="1" class="draw arc s2"/>
<path d="M54.7 237.9 A32.3 32.3 0 0 0 46.0 242.9" class="arc s2"/>
<path d="M18.2 235.0 A32.3 32.3 0 0 0 18.2 245.0" class="arc s2"/>
<path d="M39.4 209.6 A32.3 32.3 0 0 0 29.1 215.5" class="arc s2"/>
<path d="M38.9 215.5 A32.3 32.3 0 0 0 28.6 209.6" class="arc s2"/>
<line x1="34.0" y1="268.0" x2="34.0" y2="200.2" class="dash aux s2"/>
<path d="M72.3 236.3 A32.3 32.3 0 0 0 60.3 236.3" class="arc s2"/>
<path d="M65.7 241.7 A32.3 32.3 0 0 0 65.7 229.7" class="arc s2"/>
<text x="70.4" y="259.0" class="num s2" text-anchor="start">45°</text>
<path d="M99.5 213.8 A85.0 85.0 0 0 0 88.2 202.5" class="arc s3"/>
<circle cx="94.1" cy="207.9" r="2.5" class="dot s3"/>
<text x="81.1" y="203.9" class="lbl s3" text-anchor="middle">D</text>
<line x1="289.0" y1="268.0" x2="94.1" y2="207.9" pathLength="1" class="draw  s4"/>
<path d="M169.6 294.9 A122.4 122.4 0 0 0 174.1 310.2" class="arc s5"/>
<path d="M165.2 307.5 A122.4 122.4 0 0 0 177.6 297.4" class="arc s5"/>
<path d="M217.9 168.4 A122.4 122.4 0 0 0 205.5 178.5" class="arc s5"/>
<path d="M213.5 181.0 A122.4 122.4 0 0 0 209.0 165.7" class="arc s5"/>
<line x1="252.7" y1="39.8" x2="166.5" y2="319.2" pathLength="1" class="draw aux s5"/>
<path d="M185.8 236.2 L184.1 241.9 L189.8 243.7" class="thin s5"/>
<text x="226.5" y="177.3" class="lbl s5" text-anchor="middle">R</text>
<text x="185.6" y="310.6" class="lbl s5" text-anchor="middle">S</text>
<circle cx="248.4" cy="53.6" r="2.5" class="dot s5"/>
<text x="236.4" y="49.6" class="lbl s5" text-anchor="middle">A</text>
<line x1="248.4" y1="53.6" x2="289.0" y2="268.0" pathLength="1" class="draw hl thick s6"/>
<line x1="263.8" y1="161.7" x2="273.6" y2="159.9" class="thin hl s6"/>
<line x1="152.3" y1="142.6" x2="159.4" y2="149.7" class="thin hl s6"/>
</svg>
:::

<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. যেকোনো রেখা $BX$ থেকে $BC=7.5$ সেমি কেটে নাও।
2. $B$ বিন্দুতে প্রথমে $90^\circ$ কোণ এঁকে তাকে সমদ্বিখণ্ডিত করো; এতে $\angle CBY=45^\circ$ পাওয়া গেল।
3. $BY$ থেকে $BD=2.5$ সেমি কেটে নাও।
4. $C, D$ যোগ করো।
5. $CD$-এর লম্বদ্বিখণ্ডক $RS$ আঁকো। বর্ধিত $SR$ রেখা $BY$-কে $A$ বিন্দুতে ছেদ করে।
6. $A, C$ যোগ করো। $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

**প্রমাণ:** $A$ বিন্দু $CD$-এর লম্বদ্বিখণ্ডকের উপর, তাই $AC=AD$। আবার $D$ বিন্দু $A$ ও $B$-এর মাঝে। অতএব
$$AB-AC=AB-AD=BD=2.5\text{ সেমি}$$
অঙ্কন অনুসারে $BC=7.5$ সেমি ও $\angle ABC=45^\circ$। **(প্রমাণিত)**

**যাচাই:** মাপলে $AB\approx8.9$ সেমি ও $AC\approx6.4$ সেমি; অন্তর $2.5$ সেমি।

**ক্ষেত্র ২: $AC-AB=2.5$ সেমি**

পাঠ্যবই এই ক্ষেত্রটি তোমাকে নিজে আঁকতে বলেছে। বদলায় শুধু ধাপ ৩।

::: fig চিত্র: ক্ষেত্র ২ — $D$ বিন্দু $YB$-এর বর্ধিতাংশের উপর, $BD=2.5$ সেমি
<svg viewBox="0 0 400 264" width="370" class="anim">
<polygon points="100.0,136.0 355.0,136.0 177.0,59.0" class="fillA s6"/>
<line x1="100.0" y1="136.0" x2="378.8" y2="136.0" pathLength="1" class="draw  s1"/>
<path d="M354.9 144.0 A255.0 255.0 0 0 0 354.9 128.0" class="arc s1"/>
<text x="106.0" y="153.0" class="lbl s1" text-anchor="middle">B</text>
<text x="358.0" y="156.0" class="lbl s1" text-anchor="middle">C</text>
<text x="386.8" y="141.0" class="lbl s1" text-anchor="middle">X</text>
<text x="242.8" y="129.0" class="bn s1" text-anchor="middle">7.5 সেমি</text>
<line x1="100.0" y1="136.0" x2="213.1" y2="22.9" pathLength="1" class="draw  s2"/>
<text x="218.1" y="17.9" class="lbl s2" text-anchor="middle">Y</text>
<path d="M130.6 136.0 A30.6 30.6 0 0 0 79.5 113.3" pathLength="1" class="draw arc s2"/>
<path d="M119.8 107.4 A30.6 30.6 0 0 0 111.2 112.3" class="arc s2"/>
<path d="M85.1 104.5 A30.6 30.6 0 0 0 85.1 114.5" class="arc s2"/>
<path d="M105.5 80.5 A30.6 30.6 0 0 0 95.1 86.5" class="arc s2"/>
<path d="M104.9 86.5 A30.6 30.6 0 0 0 94.5 80.5" class="arc s2"/>
<line x1="100.0" y1="136.0" x2="100.0" y2="71.7" class="dash aux s2"/>
<path d="M136.6 106.0 A30.6 30.6 0 0 0 124.6 106.0" class="arc s2"/>
<path d="M130.0 111.4 A30.6 30.6 0 0 0 130.0 99.4" class="arc s2"/>
<text x="134.8" y="127.5" class="num s2" text-anchor="start">45°</text>
<line x1="100.0" y1="136.0" x2="27.9" y2="208.1" pathLength="1" class="draw  s3"/>
<text x="19.9" y="216.1" class="lbl s3" text-anchor="middle">Z</text>
<path d="M34.5 190.2 A85.0 85.0 0 0 0 45.8 201.5" class="arc s3"/>
<circle cx="39.9" cy="196.1" r="2.5" class="dot s3"/>
<text x="25.9" y="198.1" class="lbl s3" text-anchor="middle">D</text>
<line x1="355.0" y1="136.0" x2="39.9" y2="196.1" pathLength="1" class="draw  s4"/>
<path d="M206.9 232.5 A176.8 176.8 0 0 0 216.2 245.5" class="arc s5"/>
<path d="M209.3 246.8 A176.8 176.8 0 0 0 213.2 231.3" class="arc s5"/>
<path d="M185.6 85.3 A176.8 176.8 0 0 0 181.7 100.8" class="arc s5"/>
<path d="M188.0 99.6 A176.8 176.8 0 0 0 178.7 86.6" class="arc s5"/>
<line x1="173.9" y1="42.5" x2="215.3" y2="259.6" pathLength="1" class="draw aux s5"/>
<path d="M191.6 167.2 L192.7 173.1 L198.6 171.9" class="thin s5"/>
<text x="198.5" y="97.0" class="lbl s5" text-anchor="middle">R</text>
<text x="225.4" y="247.1" class="lbl s5" text-anchor="middle">S</text>
<circle cx="177.0" cy="59.0" r="2.5" class="dot s5"/>
<text x="165.0" y="55.0" class="lbl s5" text-anchor="middle">A</text>
<line x1="177.0" y1="59.0" x2="355.0" y2="136.0" pathLength="1" class="draw hl thick s6"/>
<line x1="264.0" y1="102.1" x2="268.0" y2="92.9" class="thin hl s6"/>
<line x1="148.8" y1="80.1" x2="155.9" y2="87.2" class="thin hl s6"/>
</svg>
:::

<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. যেকোনো রেখা $BX$ থেকে $BC=7.5$ সেমি কেটে নাও।
2. $B$ বিন্দুতে $\angle CBY=45^\circ$ আঁকো।
3. $YB$-কে $Z$ পর্যন্ত বাড়াও এবং $BZ$ থেকে $BD=2.5$ সেমি কেটে নাও।
4. $C, D$ যোগ করো।
5. $CD$-এর লম্বদ্বিখণ্ডক $RS$ আঁকো। বর্ধিত $SR$ রেখা $BY$-কে $A$ বিন্দুতে ছেদ করে।
6. $A, C$ যোগ করো। $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

**প্রমাণ:** লম্বদ্বিখণ্ডকের উপর থাকায় $AC=AD$। এবার $B$ বিন্দু $A$ ও $D$-এর মাঝে, তাই $AD=AB+BD$। অতএব
$$AC-AB=AD-AB=BD=2.5\text{ সেমি}$$
অঙ্কন অনুসারে $BC=7.5$ সেমি ও $\angle ABC=45^\circ$। **(প্রমাণিত)**

**যাচাই:** মাপলে $AB\approx3.2$ সেমি ও $AC\approx5.7$ সেমি; অন্তর $2.5$ সেমি।
:::
:::

::: tip কখন অঙ্কন সম্ভব
- দুই বাহুর অন্তর তৃতীয় বাহু অপেক্ষা ছোট, তাই সব ক্ষেত্রেই $d<a$ হতে হবে। $\angle B$ সূক্ষ্মকোণ বা সমকোণ হলে $AC-AB=d$ ক্ষেত্রে এটুকুই যথেষ্ট।
- $AB-AC=d$ হলে $\angle B$ অবশ্যই সূক্ষ্মকোণ, কারণ বৃহত্তর বাহু $AB$-এর বিপরীতে বৃহত্তর কোণ $\angle C$ থাকে। এ ক্ষেত্রে আরও একটি শর্ত আছে। $C$ থেকে $BY$-এর উপর লম্বের পাদবিন্দু $F$ হলে $BD<BF$ হতে হবে। তা না হলে $\angle CDY$ সূক্ষ্মকোণ হয় না এবং লম্বদ্বিখণ্ডক $BY$-কে $D$-এর উপরের দিকে ছেদ করে না। উদাহরণ ২-এ $BF=7.5\cos45^\circ\approx5.3$ সেমি, যা $2.5$ সেমি থেকে বড়; তাই অঙ্কন সম্ভব হয়েছে।
:::

::: warn
- $AC$ বড় হলেও $D$-কে $BY$-এর উপরে বসানো সবচেয়ে প্রচলিত ভুল। তখন $AB$ বড় হয়ে যায়।
- প্রশ্নে কোন বাহু বড় তা না বললে দুটি ক্ষেত্রই উল্লেখ করো। $AB-AC$ বলা থাকলে শুধু ক্ষেত্র ১ আঁকলেই হবে।
:::
