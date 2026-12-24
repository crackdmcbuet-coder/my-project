### উপপাদ্য ৮: বাহু-বাহু-বাহু

::: concept তিন কাঠির ত্রিভুজ নড়ে না
চারটি কাঠি জোড়া দিয়ে বানানো চতুর্ভুজ চাপ দিলে বেঁকে যায়, কিন্তু তিন কাঠির ত্রিভুজ বাঁকে না। তিন বাহুর দৈর্ঘ্য ঠিক হলেই তার আকার ঠিক হয়ে যায়। এ কারণেই সেতু ও টাওয়ারের কাঠামোয় এত ত্রিভুজ দেখা যায়।
:::

::: formula উপপাদ্য ৮ (বাহু-বাহু-বাহু)
একটি ত্রিভুজের তিন বাহু যথাক্রমে অপর একটি ত্রিভুজের তিন বাহুর সমান হলে, ত্রিভুজ দুটি সর্বসম।
:::

::: fig চিত্র: $\triangle DEF$-কে উল্টে $BC$-এর নিচে বসালে $D$ পড়ে $G$ বিন্দুতে
<svg viewBox="0 0 440 225" width="420" class="anim">
<polygon points="95,35 35,115 195,115" class="fillA"/>
<text x="91.4" y="25.4" class="lbl" text-anchor="middle">A</text>
<text x="20.9" y="125.1" class="lbl" text-anchor="middle">B</text>
<text x="209.3" y="124.4" class="lbl" text-anchor="middle">C</text>
<polygon points="310,35 250,115 410,115" class="fillB"/>
<text x="306.4" y="25.4" class="lbl" text-anchor="middle">D</text>
<text x="235.9" y="125.1" class="lbl" text-anchor="middle">E</text>
<text x="424.3" y="124.4" class="lbl" text-anchor="middle">F</text>
<line x1="60.2" y1="71.4" x2="69.8" y2="78.6" class="hl"/>
<line x1="275.2" y1="71.4" x2="284.8" y2="78.6" class="hl"/>
<line x1="139.5" y1="78.3" x2="147" y2="68.9" class="hl"/>
<line x1="143" y1="81.1" x2="150.5" y2="71.7" class="hl"/>
<line x1="354.5" y1="78.3" x2="362" y2="68.9" class="hl"/>
<line x1="358" y1="81.1" x2="365.5" y2="71.7" class="hl"/>
<line x1="126.5" y1="121" x2="126.5" y2="109" class="hl"/>
<line x1="131" y1="121" x2="131" y2="109" class="hl"/>
<line x1="135.5" y1="121" x2="135.5" y2="109" class="hl"/>
<line x1="341.5" y1="121" x2="341.5" y2="109" class="hl"/>
<line x1="346" y1="121" x2="346" y2="109" class="hl"/>
<line x1="350.5" y1="121" x2="350.5" y2="109" class="hl"/>
<line x1="35" y1="115" x2="95" y2="195" pathLength="1" class="aux draw s1"/>
<line x1="195" y1="115" x2="95" y2="195" pathLength="1" class="aux draw s1"/>
<text x="95" y="215" class="lbl s1" text-anchor="middle">G</text>
<line x1="60.2" y1="158.6" x2="69.8" y2="151.4" class="hl s1"/>
<line x1="143" y1="148.9" x2="150.5" y2="158.3" class="hl s1"/>
<line x1="139.5" y1="151.7" x2="147" y2="161.1" class="hl s1"/>
<line x1="95" y1="35" x2="95" y2="195" class="dash aux s2"/>
<path d="M 83 51 A 20 20 0 0 0 95 55" class="arc s3"/>
<path d="M 83 179 A 20 20 0 0 1 95 175" class="arc s3"/>
<path d="M 95 59 A 24 24 0 0 0 113.7 50" class="arc s4"/>
<path d="M 95 63 A 28 28 0 0 0 116.9 52.5" class="arc s4"/>
<path d="M 95 171 A 24 24 0 0 1 113.7 180" class="arc s4"/>
<path d="M 95 167 A 28 28 0 0 1 116.9 177.5" class="arc s4"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$-এ $AB=DE$, $AC=DF$ এবং $BC=EF$। প্রমাণ করতে হবে, $\triangle ABC\cong\triangle DEF$।

**অঙ্কন:** ধরি $BC$ ত্রিভুজের অন্য কোনো বাহু থেকে ছোট নয় (সবচেয়ে বড় বাহুটিকেই $BC$ নাম দিলে এটি সব সময় ঠিক থাকে, আর তখন $AG$ রেখাংশ $BC$-কে ছেদ করে)। $\triangle DEF$-কে এমনভাবে বসাই যেন $EF$ বাহু $BC$-এর উপর মিলে যায় ($E$ পড়ে $B$-তে, $F$ পড়ে $C$-তে) এবং $D$ পড়ে $BC$-এর যে পাশে $A$ আছে তার উল্টো পাশে, $G$ বিন্দুতে। $A,G$ যোগ করি।

**প্রমাণ:** এখানে $BG=DE=AB$, $CG=DF=AC$ এবং $\angle BGC=\angle EDF$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABG$-এ $\angle BAG=\angle BGA$ | $AB=BG$; উপপাদ্য ৬ |
| ২. $\triangle ACG$-এ $\angle CAG=\angle CGA$ | $AC=CG$; উপপাদ্য ৬ |
| ৩. $\angle BAG+\angle CAG=\angle BGA+\angle CGA$ | ধাপ ১ ও ২ যোগ করে |
| ৪. $\therefore\angle BAC=\angle BGC=\angle EDF$ | $AG$ রেখাংশ $BC$-কে ছেদ করে |
| ৫. $AB=DE$, $AC=DF$, অন্তর্ভুক্ত $\angle BAC=\angle EDF$ | দেওয়া আছে ও ধাপ ৪ |
| ৬. $\therefore\triangle ABC\cong\triangle DEF$ | বাহু-কোণ-বাহু উপপাদ্য **(প্রমাণিত)** |

::: example অতিরিক্ত উদাহরণ ৫: ঘুড়ির কর্ণ
$ABCD$ চতুর্ভুজে $AB=AD$ এবং $CB=CD$। প্রমাণ করো যে, $AC$ কর্ণ $\angle BAD$-কে সমদ্বিখণ্ডিত করে এবং $\angle ABC=\angle ADC$।

::: sol
::: fig চিত্র: ঘুড়ি আকৃতির চতুর্ভুজ $ABCD$
<svg viewBox="0 0 310 210" width="280" class="anim">
<polygon points="40,105 120,40 270,105 120,170" class="fillA"/>
<text x="26" y="110" class="lbl" text-anchor="middle">A</text>
<text x="120" y="31" class="lbl" text-anchor="middle">B</text>
<text x="284" y="110" class="lbl" text-anchor="middle">C</text>
<text x="120" y="190" class="lbl" text-anchor="middle">D</text>
<line x1="83.8" y1="77.2" x2="76.2" y2="67.8" class="hl"/>
<line x1="76.2" y1="142.2" x2="83.8" y2="132.8" class="hl"/>
<line x1="190.5" y1="77.1" x2="195.3" y2="66.1" class="hl"/>
<line x1="194.7" y1="78.9" x2="199.5" y2="67.9" class="hl"/>
<line x1="195.3" y1="143.9" x2="190.5" y2="132.9" class="hl"/>
<line x1="199.5" y1="142.1" x2="194.7" y2="131.1" class="hl"/>
<line x1="40" y1="105" x2="270" y2="105" pathLength="1" class="aux draw s1"/>
<path d="M 58.6 89.9 A 24 24 0 0 1 64 105" class="arc s2"/>
<path d="M 68 105 A 28 28 0 0 1 61.7 122.7" class="arc s2"/>
</svg>
:::

$\triangle ABC$ ও $\triangle ADC$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=AD$ | দেওয়া আছে |
| ২. $CB=CD$ | দেওয়া আছে |
| ৩. $AC$ সাধারণ বাহু | উভয় ত্রিভুজে আছে |
| ৪. $\therefore\triangle ABC\cong\triangle ADC$ | বাহু-বাহু-বাহু উপপাদ্য |
| ৫. $\therefore\angle BAC=\angle DAC$ | অনুরূপ কোণ; তাই $AC$, $\angle BAD$-কে সমদ্বিখণ্ডিত করে |
| ৬. এবং $\angle ABC=\angle ADC$ | অনুরূপ কোণ **(প্রমাণিত)** |
:::
:::

### উপপাদ্য ৯: কোণ-বাহু-কোণ

::: concept ভূমি আর দুই প্রান্তের দিক
একটি রেখাংশের দুই প্রান্ত থেকে একই পাশে নির্দিষ্ট কোণে দুটি রেখা টানো। রেখা দুটি একটিমাত্র বিন্দুতেই মেলে, তাই তৃতীয় শীর্ষটি কোথায় হবে তা নিয়ে আর কোনো স্বাধীনতা থাকে না।
:::

::: formula উপপাদ্য ৯ (কোণ-বাহু-কোণ)
একটি ত্রিভুজের দুই কোণ ও তাদের **সংলগ্ন** বাহু যথাক্রমে অপর ত্রিভুজের দুই কোণ ও তাদের সংলগ্ন বাহুর সমান হলে, ত্রিভুজ দুটি সর্বসম।
:::

::: fig চিত্র: $BC=EF$, $\angle B=\angle E$, $\angle C=\angle F$
<svg viewBox="0 0 440 165" width="420" class="anim">
<polygon points="85,35 35,135 185,135" class="fillA"/>
<text x="81.4" y="25.4" class="lbl" text-anchor="middle">A</text>
<text x="21.6" y="146.7" class="lbl" text-anchor="middle">B</text>
<text x="198.9" y="145.6" class="lbl" text-anchor="middle">C</text>
<polygon points="315,35 265,135 415,135" class="fillB"/>
<text x="311.4" y="25.4" class="lbl" text-anchor="middle">D</text>
<text x="251.6" y="146.7" class="lbl" text-anchor="middle">E</text>
<text x="428.9" y="145.6" class="lbl" text-anchor="middle">F</text>
<line x1="110" y1="141" x2="110" y2="129" class="hl s1"/>
<line x1="340" y1="141" x2="340" y2="129" class="hl s1"/>
<path d="M 43.9 117.1 A 20 20 0 0 1 55 135" class="arc s2"/>
<path d="M 273.9 117.1 A 20 20 0 0 1 285 135" class="arc s2"/>
<path d="M 168 118 A 24 24 0 0 0 161 135" class="arc s3"/>
<path d="M 165.2 115.2 A 28 28 0 0 0 157 135" class="arc s3"/>
<path d="M 398 118 A 24 24 0 0 0 391 135" class="arc s3"/>
<path d="M 395.2 115.2 A 28 28 0 0 0 387 135" class="arc s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$-এ $\angle B=\angle E$, $\angle C=\angle F$ এবং সংলগ্ন বাহু $BC=EF$। প্রমাণ করতে হবে, $\triangle ABC\cong\triangle DEF$।

**প্রমাণ:** $\triangle ABC$-কে (প্রয়োজনে উল্টে নিয়ে) $\triangle DEF$-এর উপর বসাই, যেন $B$ পড়ে $E$-তে, $BC$ পড়ে $EF$ বরাবর এবং $A$ ও $D$ থাকে $EF$-এর একই পাশে।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $C$ বিন্দু $F$-এর উপর পড়বে | $BC=EF$ |
| ২. $BA$ বাহু $ED$ বরাবর পড়বে | $\angle B=\angle E$ |
| ৩. $CA$ বাহু $FD$ বরাবর পড়বে | $\angle C=\angle F$ |
| ৪. $A$ বিন্দু $D$-এর উপর পড়বে | $ED$ ও $FD$-এর সাধারণ বিন্দু কেবল $D$ |
| ৫. $\therefore\triangle ABC\cong\triangle DEF$ | ত্রিভুজ দুটি সর্বতোভাবে মিলে গেছে **(প্রমাণিত)** |

::: tip সমান বাহুটি দুই কোণের মাঝে না থাকলে?
দুটি কোণ সমান হলে তৃতীয় কোণও সমান, কারণ তিন কোণের সমষ্টি সব ত্রিভুজেই $180^\circ$। তাই দুই কোণ ও যেকোনো একটি **অনুরূপ** বাহু সমান হলেই চলে: আগে তৃতীয় কোণ সমান দেখাও, তারপর উপপাদ্য ৯ লাগাও।
:::

::: example অতিরিক্ত উদাহরণ ৬: নদী পার না হয়ে প্রস্থ মাপা
নদীর ওপারে ঠিক সোজাসুজি একটি গাছ $A$, এপারে তোমার অবস্থান $B$। তুমি $AB$-এর সাথে লম্বভাবে $20$ মিটার হেঁটে $C$-তে একটি খুঁটি পুঁতলে, একই দিকে আরও $20$ মিটার গিয়ে $D$-তে পৌঁছালে। এবার নদীর উল্টো দিকে $BD$-এর লম্ব বরাবর হেঁটে $E$-তে থামলে, যেখান থেকে $C$ ও $A$ একই সরলরেখায় দেখা যায়। $DE=18$ মিটার হলে নদীর প্রস্থ $AB$ কত?

::: sol
::: fig চিত্র: নদীর প্রস্থ $AB$-এর সমান দৈর্ঘ্য $DE$ এপারেই পাওয়া গেল
<svg viewBox="0 0 330 230" width="310" class="anim">
<rect x="10" y="25" width="310" height="90" class="fillA nostroke"/>
<text x="215" y="73" class="bn tA" text-anchor="middle">নদী</text>
<circle cx="60" cy="25" r="2.5" class="dot"/>
<text x="46" y="30" class="lbl" text-anchor="middle">A</text>
<line x1="60" y1="25" x2="60" y2="115" class="dash"/>
<line x1="60" y1="115" x2="260" y2="115" pathLength="1" class="draw s1"/>
<text x="46" y="124" class="lbl" text-anchor="middle">B</text>
<circle cx="160" cy="115" r="2.5" class="dot s1"/>
<text x="172" y="109" class="lbl s1" text-anchor="middle">C</text>
<text x="274" y="118" class="lbl s1" text-anchor="middle">D</text>
<path d="M 60 104 L 71 104 L 71 115" class="thin"/>
<line x1="110" y1="121" x2="110" y2="109" class="hl s1"/>
<line x1="210" y1="121" x2="210" y2="109" class="hl s1"/>
<line x1="260" y1="115" x2="260" y2="205" pathLength="1" class="draw s2"/>
<path d="M 260 126 L 249 126 L 249 115" class="thin s2"/>
<line x1="60" y1="25" x2="260" y2="205" pathLength="1" class="aux draw s3"/>
<circle cx="260" cy="205" r="2.5" class="dot s3"/>
<text x="274" y="210" class="lbl s3" text-anchor="middle">E</text>
<path d="M 145.1 101.6 A 20 20 0 0 0 140 115" class="arc s4"/>
<path d="M 174.9 128.4 A 20 20 0 0 0 180 115" class="arc s4"/>
</svg>
:::

$\triangle ABC$ ও $\triangle EDC$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ABC=\angle EDC=90^\circ$ | $AB\perp BD$, $DE\perp BD$ |
| ২. $BC=DC=20$ মিটার | দেওয়া আছে |
| ৩. $\angle ACB=\angle ECD$ | বিপ্রতীপ কোণ |
| ৪. $\therefore\triangle ABC\cong\triangle EDC$ | কোণ-বাহু-কোণ উপপাদ্য |
| ৫. $\therefore AB=ED$ | অনুরূপ বাহু |

**উত্তর:** নদীর প্রস্থ $AB=18$ মিটার
:::
:::

### উপপাদ্য ১০: অতিভুজ-বাহু

::: concept দেয়ালে হেলানো মই
$5$ মিটার লম্বা দুটি মই দুটি খাড়া দেয়ালে ঠিক $4$ মিটার উঁচুতে ঠেকানো। তাহলে দুটি মইয়ের গোড়াই দেয়াল থেকে সমান দূরে থাকবে। এখানে মই হলো অতিভুজ, দেয়ালের উচ্চতা একটি বাহু, আর দেয়াল ও মেঝের মাঝে সমকোণ।
:::

::: formula উপপাদ্য ১০ (অতিভুজ-বাহু)
দুটি **সমকোণী** ত্রিভুজের অতিভুজ দুটি সমান হলে এবং একটির এক বাহু অপরটির অনুরূপ বাহুর সমান হলে, ত্রিভুজ দুটি সর্বসম।
:::

::: fig চিত্র: $\angle B=\angle E=90^\circ$, $AC=DF$, $AB=DE$; $\triangle DEF$-কে উল্টে $AB$-এর বাঁ পাশে বসালে $F$ পড়ে $G$-তে
<svg viewBox="0 0 430 190" width="410" class="anim">
<polygon points="130,35 130,155 220,155" class="fillA"/>
<text x="130" y="26" class="lbl" text-anchor="middle">A</text>
<text x="130" y="176" class="lbl" text-anchor="middle">B</text>
<text x="228" y="174" class="lbl" text-anchor="middle">C</text>
<polygon points="300,35 300,155 390,155" class="fillB"/>
<text x="300" y="26" class="lbl" text-anchor="middle">D</text>
<text x="300" y="176" class="lbl" text-anchor="middle">E</text>
<text x="398" y="174" class="lbl" text-anchor="middle">F</text>
<path d="M 130 144 L 141 144 L 141 155" class="thin"/>
<path d="M 300 144 L 311 144 L 311 155" class="thin"/>
<line x1="170.2" y1="98.6" x2="179.8" y2="91.4" class="hl"/>
<line x1="340.2" y1="98.6" x2="349.8" y2="91.4" class="hl"/>
<line x1="124" y1="92.8" x2="136" y2="92.8" class="hl"/>
<line x1="124" y1="97.2" x2="136" y2="97.2" class="hl"/>
<line x1="294" y1="92.8" x2="306" y2="92.8" class="hl"/>
<line x1="294" y1="97.2" x2="306" y2="97.2" class="hl"/>
<line x1="130" y1="155" x2="40" y2="155" pathLength="1" class="aux draw s1"/>
<line x1="130" y1="35" x2="40" y2="155" pathLength="1" class="aux draw s1"/>
<text x="32" y="174" class="lbl s1" text-anchor="middle">G</text>
<path d="M 130 144 L 119 144 L 119 155" class="thin s1"/>
<line x1="80.2" y1="91.4" x2="89.8" y2="98.6" class="hl s1"/>
<path d="M 52 139 A 20 20 0 0 1 60 155" class="arc s2"/>
<path d="M 208 139 A 20 20 0 0 0 200 155" class="arc s2"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$-এ $\angle B=\angle E=90^\circ$, অতিভুজ $AC=$ অতিভুজ $DF$ এবং $AB=DE$। প্রমাণ করতে হবে, $\triangle ABC\cong\triangle DEF$।

**অঙ্কন:** $\triangle DEF$-কে এমনভাবে বসাই যেন $DE$ বাহু $AB$-এর সাথে মিলে যায় ($D$ পড়ে $A$-তে, $E$ পড়ে $B$-তে) এবং $F$ পড়ে $AB$-এর যে পাশে $C$ আছে তার উল্টো পাশে, $G$ বিন্দুতে।

**প্রমাণ:** এখানে $AG=DF$, $\angle ABG=\angle DEF=90^\circ$ এবং $\triangle ABG\cong\triangle DEF$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ABG+\angle ABC=180^\circ$, তাই $G,B,C$ একই সরলরেখায় | দুটিই সমকোণ |
| ২. $AG=AC$ | উভয়ই $DF$-এর সমান |
| ৩. $\triangle AGC$-এ $\angle AGB=\angle ACB$ | উপপাদ্য ৬ |
| ৪. $\angle BAG=\angle BAC$ | $\triangle ABG$ ও $\triangle ABC$-এর অপর দুই কোণ সমান |
| ৫. $\therefore\triangle ABC\cong\triangle ABG$ | $AC=AG$, $AB$ সাধারণ, ধাপ ৪; বাহু-কোণ-বাহু |
| ৬. $\therefore\triangle ABC\cong\triangle DEF$ | $\triangle ABG\cong\triangle DEF$ **(প্রমাণিত)** |

::: example অতিরিক্ত উদাহরণ ৭: দুই বাহু থেকে সমদূরবর্তী বিন্দু
$\angle XOY$-এর ভেতরে $P$ একটি বিন্দু। $PM\perp OX$, $PN\perp OY$ এবং $PM=PN$। প্রমাণ করো যে, $OP$, $\angle XOY$-এর সমদ্বিখণ্ডক।

::: sol
::: fig চিত্র: $P$ থেকে দুই বাহুর লম্ব-দূরত্ব সমান
<svg viewBox="0 0 330 240" width="300" class="anim">
<line x1="35" y1="205" x2="310" y2="205" class="arrow"/>
<line x1="35" y1="205" x2="218.4" y2="27.9" class="arrow"/>
<text x="21" y="214" class="lbl" text-anchor="middle">O</text>
<text x="310" y="226" class="lbl" text-anchor="middle">X</text>
<text x="194.4" y="36.9" class="lbl" text-anchor="middle">Y</text>
<circle cx="225.1" cy="128.2" r="2.5" class="dot"/>
<text x="239.1" y="130.2" class="lbl" text-anchor="middle">P</text>
<line x1="225.1" y1="128.2" x2="225.1" y2="205" pathLength="1" class="draw s1"/>
<line x1="225.1" y1="128.2" x2="171.7" y2="73" pathLength="1" class="draw s1"/>
<path d="M 225.1 194 L 214.1 194 L 214.1 205" class="thin s1"/>
<path d="M 179.4 80.9 L 171.5 88.5 L 163.8 80.6" class="thin s1"/>
<text x="225.1" y="226" class="lbl s1" text-anchor="middle">M</text>
<text x="161.7" y="66" class="lbl s1" text-anchor="middle">N</text>
<line x1="219.1" y1="166.6" x2="231.1" y2="166.6" class="hl s1"/>
<line x1="202.7" y1="96.4" x2="194.1" y2="104.8" class="hl s1"/>
<line x1="35" y1="205" x2="225.1" y2="128.2" pathLength="1" class="aux draw s2"/>
<path d="M 69 205 A 34 34 0 0 0 66.5 192.3" class="arc s3"/>
<path d="M 70.2 190.8 A 38 38 0 0 0 62.3 178.6" class="arc s3"/>
</svg>
:::

$\triangle OMP$ ও $\triangle ONP$ সমকোণী; সমকোণ যথাক্রমে $M$ ও $N$ বিন্দুতে।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. অতিভুজ $OP$ সাধারণ | উভয় ত্রিভুজে আছে |
| ২. $PM=PN$ | দেওয়া আছে |
| ৩. $\therefore\triangle OMP\cong\triangle ONP$ | অতিভুজ-বাহু উপপাদ্য |
| ৪. $\therefore\angle MOP=\angle NOP$ | অনুরূপ কোণ; তাই $OP$ সমদ্বিখণ্ডক **(প্রমাণিত)** |
:::
:::

### যেসব শর্তে সর্বসমতা নিশ্চিত নয়

::: warn দুই বাহু ও মাঝের নয় এমন কোণ
সমান কোণটি যদি সমান বাহু দুটির মাঝে না থাকে, তবে একই মাপে দুটি আলাদা ত্রিভুজ হতে পারে। নিচের ছবিতে $\triangle ABC$ ও $\triangle ABC'$ দুটিতেই $\angle B=30^\circ$, একটি বাহু $8$ এবং $\angle B$-এর বিপরীত বাহু $5$; অথচ $BC\neq BC'$, তাই ত্রিভুজ দুটি সর্বসম নয়।

::: fig চিত্র: $AB=8$, $AC=AC'=5$, $\angle B=30^\circ$, তবু দুটি ভিন্ন ত্রিভুজ
<svg viewBox="0 0 300 175" width="300" class="anim">
<polygon points="187.4,52 35,140 253.4,140" class="fillA"/>
<polygon points="187.4,52 35,140 121.4,140" class="fillB s1"/>
<line x1="35" y1="140" x2="253.4" y2="140"/>
<text x="187.4" y="43" class="lbl" text-anchor="middle">A</text>
<text x="22" y="149" class="lbl" text-anchor="middle">B</text>
<text x="253.4" y="161" class="lbl" text-anchor="middle">C</text>
<text x="121.4" y="161" class="lbl s1" text-anchor="middle">C′</text>
<text x="103.2" y="91" class="num" text-anchor="middle">8</text>
<text x="231.4" y="97" class="num" text-anchor="middle">5</text>
<text x="165.4" y="109" class="num s1" text-anchor="middle">5</text>
<path d="M 63 140 A 28 28 0 0 0 59.2 126" class="arc"/>
<text x="69" y="134" class="num" text-anchor="start">30°</text>
</svg>
:::

ব্যতিক্রম: জানা কোণটি সমকোণ হলে সমস্যা থাকে না; সেটিই উপপাদ্য ১০।
:::

::: warn তিন কোণ সমান
তিন কোণ সমান হলে ত্রিভুজ দুটির **আকৃতি** এক হয়, **মাপ** এক না-ও হতে পারে। নিচের দুটি সমবাহু ত্রিভুজেরই সব কোণ $60^\circ$, কিন্তু বাহু $2$ সেমি ও $4$ সেমি। অন্তত এক জোড়া অনুরূপ বাহু সমান না জানলে সর্বসম বলা যাবে না।

::: fig চিত্র: কোণ সমান, বাহু অসমান
<svg viewBox="0 0 280 165" width="280">
<polygon points="60,83 30,135 90,135" class="fillA"/>
<path d="M 54 93.4 A 12 12 0 0 0 66 93.4" class="arc"/>
<path d="M 42 135 A 12 12 0 0 0 36 124.6" class="arc"/>
<path d="M 84 124.6 A 12 12 0 0 0 78 135" class="arc"/>
<text x="60" y="156" class="num" text-anchor="middle">2 সেমি</text>
<polygon points="200,31.1 140,135 260,135" class="fillB"/>
<path d="M 194 41.5 A 12 12 0 0 0 206 41.5" class="arc"/>
<path d="M 152 135 A 12 12 0 0 0 146 124.6" class="arc"/>
<path d="M 254 124.6 A 12 12 0 0 0 248 135" class="arc"/>
<text x="200" y="156" class="num" text-anchor="middle">4 সেমি</text>
</svg>
:::
:::

::: compare চারটি শর্ত পাশাপাশি
| শর্ত | কী কী সমান চাই | খেয়াল রাখো |
|---|---|---|
| বাহু-কোণ-বাহু | $AB=DE$, $\angle B=\angle E$, $BC=EF$ | কোণটি দুই বাহুর মাঝের |
| বাহু-বাহু-বাহু | $AB=DE$, $BC=EF$, $AC=DF$ | কোনো কোণ লাগে না |
| কোণ-বাহু-কোণ | $\angle B=\angle E$, $BC=EF$, $\angle C=\angle F$ | বাহুটি দুই কোণের সংলগ্ন |
| অতিভুজ-বাহু | $\angle B=\angle E=90^\circ$, $AC=DF$, $AB=DE$ | কেবল সমকোণী ত্রিভুজে |
:::

::: tree কোন উপপাদ্য লাগাবে?
- **কী কী সমান জানো?**
  - **তিন বাহু** — উপপাদ্য ৮
  - **দুই বাহু ও এক কোণ**
    - **কোণটি মাঝের** — উপপাদ্য ৫
    - **কোণটি সমকোণ, মাঝের নয়** — উপপাদ্য ১০
    - **অন্য কোণ** — নিশ্চিত নয়
  - **দুই কোণ ও অনুরূপ এক বাহু** — উপপাদ্য ৯
  - **শুধু তিন কোণ** — নিশ্চিত নয়
:::

::: example অতিরিক্ত উদাহরণ ৮: শর্ত চেনা
প্রতিটি ক্ষেত্রে $\triangle ABC\cong\triangle DEF$ নিশ্চিত কি না, এবং হলে কোন উপপাদ্যে, বলো।

- (ক) $AB=DE$, $BC=EF$, $\angle B=\angle E$
- (খ) $AB=DE$, $AC=DF$, $\angle B=\angle E=40^\circ$
- (গ) $\angle A=\angle D$, $\angle B=\angle E$, $BC=EF$
- (ঘ) $\angle B=\angle E=90^\circ$, $AC=DF$, $BC=EF$
- (ঙ) $\angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$

::: sol
| ক্ষেত্র | নিশ্চিত? | কারণ |
|:---|:---|:---|
| (ক) | হ্যাঁ | $\angle B$, $AB$ ও $BC$-এর মাঝের কোণ; উপপাদ্য ৫ |
| (খ) | না | $AB$ ও $AC$-এর মাঝের কোণ $\angle A$, $\angle B$ নয় |
| (গ) | হ্যাঁ | তৃতীয় কোণ $\angle C=\angle F$, তাই $BC$ সংলগ্ন বাহু; উপপাদ্য ৯ |
| (ঘ) | হ্যাঁ | $AC$, $DF$ অতিভুজ, এক বাহু সমান; উপপাদ্য ১০ |
| (ঙ) | না | কোনো বাহু সমান জানা নেই |
:::
:::
