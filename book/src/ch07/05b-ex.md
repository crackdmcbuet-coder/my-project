::: q ৬
সমবাহু ত্রিভুজের পরিসীমা দেওয়া আছে। ত্রিভুজটি আঁকো।
:::
::: sol
**ভাবনা:** সমবাহু ত্রিভুজের তিন বাহু সমান। তাই পরিসীমা $p$-কে সমান তিন ভাগ করলে প্রতিটি ভাগই একটি বাহু।

**বিশেষ নির্বচন:** একটি সমবাহু ত্রিভুজের পরিসীমা $p$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

::: fig চিত্র: পরিসীমা $p$-কে সমান তিন ভাগ করে সমবাহু $\triangle ABC$ অঙ্কন
<svg viewBox="0 0 360 315" width="345" class="anim">
<text x="23" y="27" class="lbl" text-anchor="middle">p</text><line x1="35" y1="22" x2="305" y2="22" class="thick"/><path d="M35 18 v8 M305 18 v8" class="thin"/>
<polygon points="170,72.1 125,150 215,150" class="fillA s7"/>
<line x1="35" y1="150" x2="335" y2="150" class="arrow s1"/>
<text x="343" y="155" class="lbl s1" text-anchor="middle">X</text>
<circle cx="35" cy="150" r="2.5" class="dot s1"/>
<text x="22" y="155" class="lbl s1" text-anchor="middle">D</text>
<circle cx="305" cy="150" r="2.5" class="dot s1"/>
<text x="317" y="141" class="lbl s1" text-anchor="middle">E</text>
<path d="M 304.3 168.8 A 270 270 0 0 0 304.3 131.2" pathLength="1" class="arc draw s1"/>
<line x1="35" y1="150" x2="246.3" y2="298.0" class="aux arrow s2"/>
<text x="256.2" y="309.9" class="lbl s2" text-anchor="middle">F</text>
<path d="M 91.6 199.2 A 75 75 0 0 0 100.6 186.4" pathLength="1" class="arc draw s3"/>
<circle cx="96.4" cy="193.0" r="2.5" class="dot s3"/>
<text x="82.4" y="214.0" class="lbl s3" text-anchor="middle">P</text>
<path d="M 153.0 242.2 A 75 75 0 0 0 162.0 229.4" pathLength="1" class="arc draw s3"/>
<circle cx="157.9" cy="236.0" r="2.5" class="dot s3"/>
<text x="143.9" y="257.0" class="lbl s3" text-anchor="middle">Q</text>
<path d="M 214.5 285.2 A 75 75 0 0 0 223.5 272.4" pathLength="1" class="arc draw s3"/>
<circle cx="219.3" cy="279.1" r="2.5" class="dot s3"/>
<text x="205.3" y="300.1" class="lbl s3" text-anchor="middle">R</text>
<line x1="219.3" y1="279.1" x2="305" y2="150" pathLength="1" class="hl s4 draw"/>
<line x1="157.9" y1="236.0" x2="215" y2="150" pathLength="1" class="hl s5 draw"/>
<line x1="96.4" y1="193.0" x2="125" y2="150" pathLength="1" class="hl s5 draw"/>
<circle cx="125" cy="150" r="2.5" class="dot s5"/>
<text x="119" y="141" class="lbl s5" text-anchor="middle">B</text>
<circle cx="215" cy="150" r="2.5" class="dot s5"/>
<text x="223" y="141" class="lbl s5" text-anchor="middle">C</text>
<path d="M 185.2 83.1 A 90 90 0 0 0 152.8 64.4" pathLength="1" class="arc draw s6"/>
<path d="M 187.2 64.4 A 90 90 0 0 0 154.8 83.1" pathLength="1" class="arc draw s6"/>
<circle cx="170" cy="72.1" r="2.5" class="dot s6"/>
<text x="170" y="59.1" class="lbl s6" text-anchor="middle">A</text>
<line x1="125" y1="150" x2="170" y2="72.1" pathLength="1" class="thick s7 draw"/>
<line x1="170" y1="72.1" x2="215" y2="150" pathLength="1" class="thick s7 draw"/>
<line x1="125" y1="150" x2="215" y2="150" pathLength="1" class="thick s7 draw"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. যেকোনো রশ্মি $DX$ থেকে $DE=p$ কেটে নিই।
2. $D$ বিন্দুতে $DE$-এর সাথে যেকোনো সূক্ষ্মকোণ করে $DF$ রশ্মি আঁকি।
3. $DF$ থেকে পেন্সিল কম্পাসের একই ফাঁক নিয়ে পরপর $DP=PQ=QR$ কেটে নিই।
4. $R$, $E$ যোগ করি। $P$ ও $Q$ বিন্দু দিয়ে $RE$-এর সমান্তরাল দুইটি রেখা আঁকি ($\angle DPB=\angle DQC=\angle DRE$ এঁকে)। রেখা দুইটি $DE$-কে যথাক্রমে $B$ ও $C$ বিন্দুতে ছেদ করে।
5. $B$ ও $C$-কে কেন্দ্র করে $BC$-এর সমান ব্যাসার্ধ নিয়ে $DE$-এর একই পাশে ($F$-এর বিপরীত পাশে) দুইটি বৃত্তচাপ আঁকি। চাপ দুইটি $A$ বিন্দুতে ছেদ করে।
6. $A$, $B$ এবং $A$, $C$ যোগ করি।

তাহলে, $\triangle ABC$-ই উদ্দিষ্ট সমবাহু ত্রিভুজ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $PB\parallel QC\parallel RE$; $DP=PQ=QR$ | অঙ্কন অনুসারে |
| ২. $\therefore DB=BC=CE$ | সমান্তরাল রেখাগুলো $DR$-কে সমান ভাগ করে, তাই $DE$-কেও করে |
| ৩. $BC=\dfrac13 DE=\dfrac p3$ | $DB+BC+CE=DE=p$ |
| ৪. $AB=BC$ এবং $AC=BC$ | চাপ দুইটির ব্যাসার্ধ $BC$-এর সমান |
| ৫. $AB+BC+CA=3\times\dfrac p3=p$ | ধাপ ৩ ও ৪ থেকে |

$\therefore$ $\triangle ABC$-এর তিন বাহু সমান এবং পরিসীমা $p$। অতএব, $\triangle ABC$-ই নির্ণেয় সমবাহু ত্রিভুজ। **(প্রমাণিত)**

#### বিকল্প পদ্ধতি (সম্পাদ্য ৩ ব্যবহার করে)

সমবাহু ত্রিভুজের প্রতিটি কোণ $60^\circ$। তাই এটিকে "ভূমি সংলগ্ন দুই কোণ $60^\circ$, $60^\circ$ ও পরিসীমা $p$ দেওয়া আছে" ধরেও আঁকা যায়।

::: fig চিত্র: সম্পাদ্য ৩-এর পদ্ধতিতে, $DE=p$ এবং $\angle LDE=\angle MED=60^\circ$
<svg viewBox="0 0 350 215" width="320" class="anim">
<polygon points="170,107.1 125,185 215,185" class="fillA s5"/>
<line x1="35" y1="185" x2="305" y2="185" pathLength="1" class="s1 draw"/>
<circle cx="35" cy="185" r="2.5" class="dot s1"/>
<text x="22" y="190" class="lbl s1" text-anchor="middle">D</text>
<circle cx="305" cy="185" r="2.5" class="dot s1"/>
<text x="318" y="190" class="lbl s1" text-anchor="middle">E</text>
<line x1="35" y1="185" x2="115" y2="46.4" pathLength="1" class="thin s1 draw"/>
<text x="120" y="36" class="lbl s1" text-anchor="middle">L</text>
<line x1="305" y1="185" x2="225" y2="46.4" pathLength="1" class="thin s1 draw"/>
<text x="220" y="36" class="lbl s1" text-anchor="middle">M</text>
<line x1="35" y1="185" x2="199.5" y2="90.0" pathLength="1" class="aux s2 draw"/>
<line x1="305" y1="185" x2="140.5" y2="90.0" pathLength="1" class="aux s2 draw"/>
<text x="212" y="84" class="lbl s2" text-anchor="middle">G</text>
<text x="128" y="84" class="lbl s2" text-anchor="middle">H</text>
<path d="M 65.0 185.0 A 30 30 0 0 0 61.0 170.0" pathLength="1" class="arc draw s2"/>
<text x="78.5" y="178.4" class="lbl s2" text-anchor="middle">30°</text>
<path d="M 279.0 170.0 A 30 30 0 0 0 275.0 185.0" pathLength="1" class="arc draw s2"/>
<text x="261.5" y="178.4" class="lbl s2" text-anchor="middle">30°</text>
<circle cx="170" cy="107.1" r="2.5" class="dot s3"/>
<text x="170" y="94.1" class="lbl s3" text-anchor="middle">A</text>
<line x1="170" y1="107.1" x2="125" y2="185" pathLength="1" class="thick s4 draw"/>
<line x1="170" y1="107.1" x2="215" y2="185" pathLength="1" class="thick s4 draw"/>
<path d="M 149.2 119.1 A 24 24 0 0 0 158.0 127.8" pathLength="1" class="arc draw s4"/>
<path d="M 182.0 127.8 A 24 24 0 0 0 190.8 119.1" pathLength="1" class="arc draw s4"/>
<circle cx="125" cy="185" r="2.5" class="dot s5"/>
<text x="125" y="203" class="lbl s5" text-anchor="middle">B</text>
<circle cx="215" cy="185" r="2.5" class="dot s5"/>
<text x="215" y="203" class="lbl s5" text-anchor="middle">C</text>
<line x1="125" y1="185" x2="215" y2="185" pathLength="1" class="thick s5 draw"/>
</svg>
:::

1. $DE=p$ নিয়ে $D$ ও $E$ বিন্দুতে $DE$-এর একই পাশে $\angle EDL=60^\circ$ ও $\angle DEM=60^\circ$ আঁকি।
2. কোণ দুইটির সমদ্বিখণ্ডক $DG$ ও $EH$ আঁকি। এরা $A$ বিন্দুতে ছেদ করে।
3. $A$ বিন্দুতে $\angle DAB=\angle ADE=30^\circ$ এবং $\angle EAC=\angle AED=30^\circ$ আঁকি। $AB$ ও $AC$ রেখা $DE$-কে $B$ ও $C$ বিন্দুতে ছেদ করে। $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

**প্রমাণ:** $\triangle ADB$-এ $\angle DAB=\angle ADB$, তাই $AB=DB$। একইভাবে $AC=CE$। সুতরাং $AB+BC+CA=DB+BC+CE=DE=p$।

আবার, বহিঃস্থ $\angle ABC=\angle ADB+\angle DAB=30^\circ+30^\circ=60^\circ$ এবং বহিঃস্থ $\angle ACB=\angle AEC+\angle EAC=30^\circ+30^\circ=60^\circ$। তাই $\angle BAC=60^\circ$, অর্থাৎ $\triangle ABC$ সমবাহু এবং এর পরিসীমা $p$। **(প্রমাণিত)**
:::

::: q ৭
ত্রিভুজের ভূমি, ভূমি সংলগ্ন একটি স্থূলকোণ ও অপর দুই বাহুর অন্তর দেওয়া আছে। ত্রিভুজটি আঁকো।
:::
::: sol
**ভাবনা:** স্থূলকোণের বিপরীত বাহু ত্রিভুজের বৃহত্তম বাহু। তাই $\angle B$ স্থূলকোণ হলে $AC>AB$, আর অন্তর $d=AC-AB$। সম্পাদ্য ২-এ $d$ কাটা হয়েছিল $AB$-এর *ভিতরে*; এখানে $AB$-এর সাথে $d$ *যোগ* করলে তবেই $AC$ হয়, তাই $d$ কাটতে হবে $AB$-কে $B$-এর দিকে *বাড়িয়ে*।

**বিশেষ নির্বচন:** একটি ত্রিভুজের ভূমি $a$, ভূমি সংলগ্ন একটি স্থূলকোণ $\angle x$ এবং অপর দুই বাহুর অন্তর $d$ দেওয়া আছে। ত্রিভুজটি আঁকতে হবে।

::: fig চিত্র: ভূমি $a$, স্থূলকোণ $\angle x$ ও দুই বাহুর অন্তর $d$ থেকে $\triangle ABC$ অঙ্কন
<svg viewBox="0 0 360 365" width="340" class="anim">
<text x="18" y="27" class="lbl" text-anchor="middle">a</text><line x1="30" y1="22" x2="160" y2="22" class="thick"/><path d="M30 18 v8 M160 18 v8" class="thin"/>
<text x="18" y="51" class="lbl" text-anchor="middle">d</text><line x1="30" y1="46" x2="125" y2="46" class="thick"/><path d="M30 42 v8 M125 42 v8" class="thin"/>
<line x1="275" y1="56" x2="315" y2="56" class=""/>
<line x1="275" y1="56" x2="255.0" y2="21.4" class=""/>
<path d="M 290.0 56.0 A 15 15 0 0 0 267.5 43.0" class="arc"/>
<text x="289.0" y="36.8" class="lbl" text-anchor="middle">x</text>
<polygon points="69.4,121.3 135,235 265,235" class="fillA s5"/>
<line x1="135" y1="235" x2="320" y2="235" class="arrow s1"/>
<text x="332" y="240" class="lbl s1" text-anchor="middle">E</text>
<circle cx="135" cy="235" r="2.5" class="dot s1"/>
<text x="123" y="247" class="lbl s1" text-anchor="middle">B</text>
<path d="M 264.3 248.6 A 130 130 0 0 0 264.3 221.4" pathLength="1" class="arc draw s1"/>
<circle cx="265" cy="235" r="2.5" class="dot s1"/>
<text x="273" y="253" class="lbl s1" text-anchor="middle">C</text>
<line x1="135" y1="235" x2="56.0" y2="98.2" class="arrow s1"/>
<text x="50.0" y="91.8" class="lbl s1" text-anchor="middle">F</text>
<path d="M 153.0 235.0 A 18 18 0 0 0 126.0 219.4" pathLength="1" class="arc draw s1"/>
<text x="150.5" y="213.2" class="lbl s1" text-anchor="middle">x</text>
<line x1="135" y1="235" x2="192.5" y2="334.6" class="aux arrow s2"/>
<text x="198.0" y="350.1" class="lbl s2" text-anchor="middle">G</text>
<path d="M 173.6 321.8 A 95 95 0 0 0 190.8 311.9" pathLength="1" class="arc draw s2"/>
<circle cx="182.5" cy="317.3" r="2.5" class="dot s2"/>
<text x="161.5" y="326.3" class="lbl s2" text-anchor="middle">D</text>
<line x1="182.5" y1="317.3" x2="265" y2="235" pathLength="1" class="hl s3 draw"/>
<path d="M 195.2 304.6 A 18 18 0 0 0 173.5 301.7" pathLength="1" class="arc draw s3"/>
<path d="M 249.4 226.0 A 18 18 0 0 0 252.3 247.7" pathLength="1" class="arc draw s4"/>
<line x1="265" y1="235" x2="69.4" y2="121.3" pathLength="1" class="thick s4 draw"/>
<circle cx="69.4" cy="121.3" r="2.5" class="dot s4"/>
<text x="56.4" y="123.3" class="lbl s4" text-anchor="middle">A</text>
<line x1="135" y1="235" x2="69.4" y2="121.3" pathLength="1" class="thick s5 draw"/>
<line x1="135" y1="235" x2="265" y2="235" pathLength="1" class="thick s5 draw"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. যেকোনো রশ্মি $BE$ থেকে $BC=a$ কেটে নিই। $B$ বিন্দুতে $\angle CBF=\angle x$ আঁকি।
2. $FB$-কে $G$ পর্যন্ত বর্ধিত করি। $BG$ থেকে $BD=d$ কেটে নিই।
3. $C$, $D$ যোগ করি।
4. $C$ বিন্দুতে, $DC$ রেখার যে পাশে $B$ আছে সেই পাশে, $\angle BDC$ এর সমান করে $\angle DCA$ আঁকি। $CA$ রেখা $BF$-কে $A$ বিন্দুতে ছেদ করে।

তাহলে, $\triangle ABC$-ই উদ্দিষ্ট ত্রিভুজ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ACD$-এ $\angle ADC=\angle ACD$ | অঙ্কন অনুসারে $\angle DCA=\angle BDC$; $A$, $B$, $D$ একই রেখায় |
| ২. $\therefore AC=AD$ | সমান সমান কোণের বিপরীত বাহু |
| ৩. $AD=AB+BD=AB+d$ | $B$ বিন্দু $A$ ও $D$-এর মাঝে; $BD=d$ |
| ৪. $\therefore AC-AB=d$ | ধাপ ২ ও ৩ থেকে |
| ৫. $BC=a$, $\angle ABC=\angle x$ | অঙ্কন অনুসারে |

$\therefore$ $\triangle ABC$-এর ভূমি $a$, ভূমি সংলগ্ন স্থূলকোণ $\angle x$ এবং অপর দুই বাহুর অন্তর $d$। অতএব, $\triangle ABC$-ই নির্ণেয় ত্রিভুজ। **(প্রমাণিত)**

::: tip অঙ্কনের শর্ত
- $d<a$ হতে হবে, কারণ ত্রিভুজের দুই বাহুর অন্তর তৃতীয় বাহুর চেয়ে ছোট।
- $\angle BDC$ সূক্ষ্মকোণ হতে হবে, কারণ সমদ্বিবাহু $\triangle ACD$-এর ভূমির কোণ সূক্ষ্মকোণই হয়। $d$ খুব ছোট হলে $\angle BDC$ সূক্ষ্মকোণ থাকে না; তখন $CA$ ও $BF$ মেলে না, অর্থাৎ এমন কোনো ত্রিভুজ নেই।
:::
:::
