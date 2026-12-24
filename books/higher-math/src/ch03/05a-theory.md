## ৩.৪ ত্রিভুজের পরিকেন্দ্র, ভরকেন্দ্র, লম্ববিন্দু ও নববিন্দুবৃত্ত

যেকোনো ত্রিভুজে তিনটি বিশেষ রেখা এঁকে দেখো: তিন বাহুর লম্বদ্বিখণ্ডক, তিনটি মধ্যমা, কিংবা শীর্ষ থেকে তিনটি লম্ব। সাধারণত তিনটি রেখা এক বিন্দুতে মেলে না, কিন্তু এই তিন ক্ষেত্রেই মেলে। এভাবে পাওয়া তিনটি বিন্দুই এই অংশের বিষয়।

::: cards ত্রিভুজের তিনটি কেন্দ্র: কে কোন রেখার ছেদবিন্দু
- **পরিকেন্দ্র $S$**
  বাহুগুলোর **লম্বদ্বিখণ্ডক** মেলে এখানে। তিন শীর্ষ থেকে সমদূরবর্তী।
- **ভরকেন্দ্র $G$**
  **মধ্যমাগুলো** মেলে এখানে। প্রতিটি মধ্যমাকে $2:1$ অনুপাতে ভাগ করে।
- **লম্ববিন্দু $O$**
  শীর্ষ থেকে বিপরীত বাহুর উপর **লম্বগুলো** মেলে এখানে।
:::

এই অংশজুড়ে $S$, $G$, $O$ অক্ষর তিনটি এই অর্থেই ব্যবহার করা হবে।

### পরিকেন্দ্র

::: concept তিন বাড়ির মাঝে একটি নলকূপ
তিনটি বাড়ি $A$, $B$, $C$ থেকে সমান দূরে একটি নলকূপ বসাতে হবে। $B$ ও $C$ থেকে সমান দূরের সব বিন্দু থাকে $BC$ এর লম্বদ্বিখণ্ডকে; $C$ ও $A$ থেকে সমান দূরের সব বিন্দু থাকে $CA$ এর লম্বদ্বিখণ্ডকে। তাই দুই লম্বদ্বিখণ্ডক যেখানে কাটে, সেখান থেকে তিনটি বাড়িই সমান দূরে।
:::

::: formula পরিকেন্দ্র (Circumcentre)
ত্রিভুজের যেকোনো দুই বাহুর লম্বদ্বিখণ্ডকের ছেদবিন্দুকে ত্রিভুজটির **পরিকেন্দ্র** বলে। তৃতীয় বাহুর লম্বদ্বিখণ্ডকও এই বিন্দু দিয়ে যায়।

$$SA=SB=SC=R \quad (R=\text{ পরিব্যাসার্ধ})$$
:::

::: fig চিত্র: তিনটি লম্বদ্বিখণ্ডক $S$ বিন্দুতে মেলে; $S$ কে কেন্দ্র করে আঁকা পরিবৃত্ত $A, B, C$ দিয়ে যায়
<svg viewBox="0 0 360 350" width="360" class="anim">
<polygon points="224.8,55.2 48.0,232.0 308.0,232.0" class="fillA"/>
<text x="224.8" y="46.2" class="lbl" text-anchor="middle">A</text>
<text x="34.0" y="243.0" class="lbl" text-anchor="middle">B</text>
<text x="322.0" y="243.0" class="lbl" text-anchor="middle">C</text>
<line x1="178.0" y1="258.0" x2="178.0" y2="172.2" pathLength="1" class="aux draw s1"/>
<path d="M187.0 232.0 L187.0 223.0 L178.0 223.0" class="thin s1"/>
<line x1="113.0" y1="237.0" x2="113.0" y2="227.0" class="thin s1"/>
<line x1="243.0" y1="237.0" x2="243.0" y2="227.0" class="thin s1"/>
<line x1="289.9" y1="132.5" x2="166.2" y2="190.7" pathLength="1" class="aux draw s2"/>
<path d="M262.6 135.5 L254.4 139.3 L258.3 147.4" class="thin s2"/>
<line x1="292.8" y1="187.9" x2="283.7" y2="192.2" class="thin s2"/>
<line x1="290.7" y1="183.4" x2="281.6" y2="187.7" class="thin s2"/>
<line x1="251.2" y1="99.5" x2="242.1" y2="103.8" class="thin s2"/>
<line x1="249.1" y1="95.0" x2="240.0" y2="99.3" class="thin s2"/>
<line x1="118.0" y1="125.2" x2="187.2" y2="194.4" pathLength="1" class="aux draw s4"/>
<path d="M130.0 150.0 L136.4 156.3 L142.8 150.0" class="thin s4"/>
<line x1="180.6" y1="92.3" x2="187.7" y2="99.4" class="thin s4"/>
<line x1="177.1" y1="95.9" x2="184.1" y2="102.9" class="thin s4"/>
<line x1="173.5" y1="99.4" x2="180.6" y2="106.5" class="thin s4"/>
<line x1="92.2" y1="180.7" x2="99.3" y2="187.8" class="thin s4"/>
<line x1="88.7" y1="184.3" x2="95.7" y2="191.3" class="thin s4"/>
<line x1="85.1" y1="187.8" x2="92.2" y2="194.9" class="thin s4"/>
<circle cx="178.0" cy="185.2" r="3" class="dot s3"/>
<text x="167.0" y="212.2" class="lbl s3" text-anchor="middle">S</text>
<line x1="178.0" y1="185.2" x2="224.8" y2="55.2" class="dash hl s5"/>
<line x1="178.0" y1="185.2" x2="48.0" y2="232.0" class="dash hl s5"/>
<line x1="178.0" y1="185.2" x2="308.0" y2="232.0" class="dash hl s5"/>
<circle cx="178.0" cy="185.2" r="138.2" pathLength="1" class="sC draw s6"/>
</svg>
:::

**তৃতীয় লম্বদ্বিখণ্ডকও কেন $S$ দিয়ে যায়?** $BC$ ও $CA$ এর লম্বদ্বিখণ্ডক $S$ বিন্দুতে মিলেছে ধরো।

- $S$ আছে $BC$ এর লম্বদ্বিখণ্ডকে, তাই $SB=SC$।
- $S$ আছে $CA$ এর লম্বদ্বিখণ্ডকে, তাই $SC=SA$।
- অতএব $SA=SB$, অর্থাৎ $S$ বিন্দু $A$ ও $B$ থেকে সমদূরবর্তী। তাই $S$ অবশ্যই $AB$ এর লম্বদ্বিখণ্ডকের উপরও আছে।

::: tip
পরিকেন্দ্র বের করতে দুটি লম্বদ্বিখণ্ডকই যথেষ্ট। তৃতীয়টি এঁকে দেখো আঁকা নির্ভুল হয়েছে কি না।

বাহুর মধ্যবিন্দু $P$ জানা থাকলে $SP$ যোগ করলেই $SP\perp BC$, কারণ $BC$ এর লম্বদ্বিখণ্ডক $S$ ও $P$ দুটি দিয়েই যায়।
:::

### ভরকেন্দ্র

::: concept আঙুলের ডগায় ত্রিভুজ
শক্ত কাগজ থেকে একটি ত্রিভুজ কেটে আঙুলের ডগায় স্থির রাখতে চাইলে আঙুল কোথায় রাখবে? ঠিক মধ্যমা তিনটির ছেদবিন্দুতে। ত্রিভুজটির সব ভর যেন ঐ বিন্দুতে জমা আছে, তাই নাম ভরকেন্দ্র।
:::

::: formula ভরকেন্দ্র (Centroid)
ত্রিভুজের মধ্যমাগুলোর ছেদবিন্দুকে ত্রিভুজটির **ভরকেন্দ্র** বলে। ভরকেন্দ্র প্রতিটি মধ্যমাকে শীর্ষের দিক থেকে $2:1$ অনুপাতে ভাগ করে। $AP$, $BQ$, $CR$ মধ্যমা হলে

$$AG:GP=BG:GQ=CG:GR=2:1$$
$$\therefore\ AG=\frac23AP,\qquad GP=\frac13AP$$
:::

::: fig চিত্র: মধ্যমা $AP$, $BQ$, $CR$ মেলে ভরকেন্দ্র $G$ তে
<svg viewBox="0 0 360 250" width="360" class="anim">
<polygon points="230.4,24.6 40.0,215.0 320.0,215.0" class="fillA"/>
<text x="230.4" y="15.6" class="lbl" text-anchor="middle">A</text>
<text x="26.0" y="226.0" class="lbl" text-anchor="middle">B</text>
<text x="334.0" y="226.0" class="lbl" text-anchor="middle">C</text>
<line x1="230.4" y1="24.6" x2="180.0" y2="215.0" pathLength="1" class="aux draw s1"/>
<text x="180.0" y="236.0" class="lbl s1" text-anchor="middle">P</text>
<line x1="110.0" y1="220.0" x2="110.0" y2="210.0" class="thin s1"/>
<line x1="250.0" y1="220.0" x2="250.0" y2="210.0" class="thin s1"/>
<line x1="40.0" y1="215.0" x2="275.2" y2="119.8" pathLength="1" class="aux draw s2"/>
<text x="289.2" y="120.8" class="lbl s2" text-anchor="middle">Q</text>
<line x1="303.2" y1="167.5" x2="294.1" y2="171.8" class="thin s2"/>
<line x1="301.1" y1="163.0" x2="292.0" y2="167.3" class="thin s2"/>
<line x1="258.4" y1="72.3" x2="249.3" y2="76.6" class="thin s2"/>
<line x1="256.3" y1="67.8" x2="247.2" y2="72.1" class="thin s2"/>
<line x1="320.0" y1="215.0" x2="135.2" y2="119.8" pathLength="1" class="aux draw s3"/>
<text x="123.2" y="116.8" class="lbl s3" text-anchor="middle">R</text>
<line x1="182.8" y1="65.1" x2="189.9" y2="72.2" class="thin s3"/>
<line x1="179.3" y1="68.7" x2="186.3" y2="75.7" class="thin s3"/>
<line x1="175.7" y1="72.2" x2="182.8" y2="79.3" class="thin s3"/>
<line x1="87.6" y1="160.3" x2="94.7" y2="167.4" class="thin s3"/>
<line x1="84.1" y1="163.9" x2="91.1" y2="170.9" class="thin s3"/>
<line x1="80.5" y1="167.4" x2="87.6" y2="174.5" class="thin s3"/>
<line x1="135.2" y1="119.8" x2="275.2" y2="119.8" class="dash s5"/>
<circle cx="196.8" cy="151.5" r="3" class="dot s4"/>
<text x="205.8" y="173.5" class="lbl s4" text-anchor="middle">G</text>
</svg>
:::

**$2:1$ কেন?** ধরো, মধ্যমা $BQ$ ও $CR$ পরস্পরকে $G$ বিন্দুতে কাটে। $R$ ও $Q$ যথাক্রমে $AB$ ও $AC$ এর মধ্যবিন্দু, তাই $RQ\parallel BC$ এবং $RQ=\dfrac12BC$।

$\triangle GBC$ ও $\triangle GQR$-এ $\angle GBC=\angle GQR$ এবং $\angle GCB=\angle GRQ$ (একান্তর কোণ), তাই ত্রিভুজ দুটি সদৃশ।

$$\therefore\ \frac{BG}{GQ}=\frac{CG}{GR}=\frac{BC}{QR}=\frac21$$

একই যুক্তিতে $AP$ মধ্যমাও $BQ$ কে $B$ এর দিক থেকে $2:1$ অনুপাতে কাটে। $BQ$ এর উপর এমন বিন্দু একটিই, তাই $AP$ মধ্যমাটিও $G$ দিয়ে যায়।

::: warn
$2:1$ এর **বড় অংশটি শীর্ষের দিকে**, বাহুর দিকে নয়। আর $AG$ পুরো মধ্যমার $\dfrac23$ অংশ, $\dfrac12$ নয়। $AG:GP=2:1$ এবং $AG:AP=2:3$, এই দুটি গুলিয়ে ফেলো না।
:::

::: example উদাহরণ: ভরকেন্দ্রের অনুপাত
$\triangle ABC$ এর ভরকেন্দ্র $G$। (ক) মধ্যমা $AP=9$ সেমি হলে $AG$ ও $GP$ কত? (খ) $GQ=2.5$ সেমি হলে মধ্যমা $BQ$ কত?

::: sol
**(ক)** $AG=\dfrac23\times9=6$ সেমি এবং $GP=\dfrac13\times9=3$ সেমি।

যাচাই: $6+3=9$ এবং $6:3=2:1$।

**(খ)** $GQ$ হলো মধ্যমার $\dfrac13$ অংশ। তাই $BQ=3\times GQ=3\times2.5=7.5$ সেমি।

**উত্তর:** (ক) $AG=6$ সেমি, $GP=3$ সেমি; (খ) $BQ=7.5$ সেমি
:::
:::

### লম্ববিন্দু

::: concept শীর্ষ থেকে সবচেয়ে ছোট পথ
শীর্ষ থেকে বিপরীত বাহু যে সরলরেখায় আছে, সেই রেখায় পৌঁছানোর সবচেয়ে ছোট পথ হলো লম্ব। তিন শীর্ষ থেকে এমন তিনটি লম্ব আঁকলে (দরকারে বাহু ও লম্ব বাড়িয়ে নিলে) তারা একই বিন্দুতে মেলে।
:::

::: formula লম্ববিন্দু (Orthocentre)
ত্রিভুজের শীর্ষবিন্দুগুলো থেকে বিপরীত বাহুর উপর আঁকা লম্বগুলো যে বিন্দুতে মেলে, তাকে ত্রিভুজটির **লম্ববিন্দু** বলে।

$AD\perp BC$, $BE\perp CA$, $CF\perp AB$ হলে $AD$, $BE$, $CF$ লম্ববিন্দু $O$ দিয়ে যায়। $D$, $E$, $F$ হলো লম্বগুলোর **পাদবিন্দু**।
:::

::: fig চিত্র: লম্ব $AD$, $BE$, $CF$ মেলে $O$ বিন্দুতে; ড্যাশ রেখায় সহায়ক ত্রিভুজ $A'B'C'$
<svg viewBox="0 0 460 340" width="400" class="anim">
<polygon points="160.0,306.0 432.0,34.0 32.0,34.0" class="dash s4"/>
<polygon points="232.0,34.0 96.0,170.0 296.0,170.0" class="fillA"/>
<text x="232.0" y="26.0" class="lbl" text-anchor="middle">A</text>
<text x="82.0" y="177.0" class="lbl" text-anchor="middle">B</text>
<text x="311.0" y="179.0" class="lbl" text-anchor="middle">C</text>
<text x="160.0" y="325.0" class="lbl s4" text-anchor="middle">A′</text>
<text x="446.0" y="35.0" class="lbl s4" text-anchor="middle">B′</text>
<text x="18.0" y="35.0" class="lbl s4" text-anchor="middle">C′</text>
<line x1="232.0" y1="34.0" x2="232.0" y2="170.0" pathLength="1" class="aux draw s1"/>
<path d="M239.0 170.0 L239.0 163.0 L232.0 163.0" class="thin s1"/>
<text x="232.0" y="189.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="96.0" y1="170.0" x2="259.7" y2="92.9" pathLength="1" class="aux draw s2"/>
<path d="M256.8 86.6 L250.4 89.6 L253.4 95.9" class="thin s2"/>
<text x="272.7" y="93.9" class="lbl s2" text-anchor="middle">E</text>
<line x1="296.0" y1="170.0" x2="196.0" y2="70.0" pathLength="1" class="aux draw s3"/>
<path d="M191.1 74.9 L196.0 79.9 L200.9 74.9" class="thin s3"/>
<text x="186.0" y="65.0" class="lbl s3" text-anchor="middle">F</text>
<circle cx="232.0" cy="106.0" r="3" class="dot s3"/>
<text x="223.0" y="130.0" class="lbl s3" text-anchor="middle">O</text>
<line x1="132.0" y1="39.0" x2="132.0" y2="29.0" class="thin s5"/>
<line x1="332.0" y1="39.0" x2="332.0" y2="29.0" class="thin s5"/>
<line x1="58.4" y1="101.9" x2="67.5" y2="97.6" class="thin s5"/>
<line x1="60.5" y1="106.4" x2="69.6" y2="102.1" class="thin s5"/>
<line x1="122.4" y1="237.9" x2="131.5" y2="233.6" class="thin s5"/>
<line x1="124.5" y1="242.4" x2="133.6" y2="238.1" class="thin s5"/>
<line x1="228.0" y1="245.1" x2="220.9" y2="238.0" class="thin s5"/>
<line x1="231.5" y1="241.5" x2="224.5" y2="234.5" class="thin s5"/>
<line x1="235.1" y1="238.0" x2="228.0" y2="230.9" class="thin s5"/>
<line x1="364.0" y1="109.1" x2="356.9" y2="102.0" class="thin s5"/>
<line x1="367.5" y1="105.5" x2="360.5" y2="98.5" class="thin s5"/>
<line x1="371.1" y1="102.0" x2="364.0" y2="94.9" class="thin s5"/>
</svg>
:::

**লম্ব তিনটি কেন এক বিন্দুতে মেলে?** $A$, $B$, $C$ দিয়ে যথাক্রমে $BC$, $CA$, $AB$ এর সমান্তরাল রেখা টানলে বড় ত্রিভুজ $A'B'C'$ পাওয়া যায়।

- $AB'CB$ ও $AC'BC$ সামান্তরিক, তাই $AB'=BC=AC'$। অর্থাৎ $A$ হলো $B'C'$ এর মধ্যবিন্দু।
- $AD\perp BC$ এবং $B'C'\parallel BC$, তাই $AD\perp B'C'$। সুতরাং $AD$ রেখা $B'C'$ এর লম্বদ্বিখণ্ডক।
- একইভাবে $BE$ ও $CF$ রেখা $C'A'$ ও $A'B'$ এর লম্বদ্বিখণ্ডক।

ত্রিভুজের তিন লম্বদ্বিখণ্ডক এক বিন্দুতে মেলে, তাই $AD$, $BE$, $CF$ লম্ব তিনটিও এক বিন্দুতে মেলে।

### কোন ত্রিভুজে কেন্দ্রগুলো কোথায় থাকে

::: fig চিত্র: তিন ধরনের ত্রিভুজে $S$, $G$, $O$ এর অবস্থান
<svg viewBox="0 0 560 236" width="560">
<polygon points="123.2,59.8 28.0,155.0 168.0,155.0" class="fillA"/>
<line x1="98.0" y1="129.8" x2="123.2" y2="110.2" class="hl"/>
<text x="123.2" y="51.8" class="lbl" text-anchor="middle">A</text>
<text x="16.0" y="164.0" class="lbl" text-anchor="middle">B</text>
<text x="180.0" y="164.0" class="lbl" text-anchor="middle">C</text>
<circle cx="123.2" cy="110.2" r="3" class="dot"/>
<text x="135.2" y="112.2" class="lbl tB" text-anchor="middle">O</text>
<circle cx="98.0" cy="129.8" r="3" class="dot"/>
<text x="85.0" y="138.8" class="lbl tA" text-anchor="middle">S</text>
<circle cx="106.4" cy="123.3" r="3" class="dot"/>
<text x="109.4" y="143.3" class="lbl tC" text-anchor="middle">G</text>
<text x="98" y="226" class="bn b" text-anchor="middle">সূক্ষ্মকোণী</text>
<polygon points="222.0,66.6 222.0,155.0 352.0,155.0" class="fillA"/>
<line x1="287.0" y1="110.8" x2="222.0" y2="155.0" class="hl"/>
<text x="222.0" y="58.6" class="lbl" text-anchor="middle">A</text>
<text x="224.0" y="176.0" class="lbl" text-anchor="middle">B</text>
<text x="364.0" y="164.0" class="lbl" text-anchor="middle">C</text>
<circle cx="222.0" cy="155.0" r="3" class="dot"/>
<text x="209.0" y="157.0" class="lbl tB" text-anchor="middle">O</text>
<circle cx="287.0" cy="110.8" r="3" class="dot"/>
<text x="299.0" y="107.8" class="lbl tA" text-anchor="middle">S</text>
<circle cx="265.3" cy="125.5" r="3" class="dot"/>
<text x="271.3" y="145.5" class="lbl tC" text-anchor="middle">G</text>
<text x="287" y="226" class="bn b" text-anchor="middle">সমকোণী</text>
<path d="M222.0 146.0 L231.0 146.0 L231.0 155.0" class="thin"/>
<polygon points="453.4,116.0 404.0,155.0 534.0,155.0" class="fillA"/>
<line x1="469.0" y1="186.5" x2="453.4" y2="52.9" class="hl"/>
<text x="439.4" y="116.0" class="lbl" text-anchor="middle">A</text>
<text x="392.0" y="164.0" class="lbl" text-anchor="middle">B</text>
<text x="546.0" y="164.0" class="lbl" text-anchor="middle">C</text>
<circle cx="453.4" cy="52.9" r="3" class="dot"/>
<text x="467.4" y="55.9" class="lbl tB" text-anchor="middle">O</text>
<circle cx="469.0" cy="186.5" r="3" class="dot"/>
<text x="481.0" y="199.5" class="lbl tA" text-anchor="middle">S</text>
<circle cx="463.8" cy="142.0" r="3" class="dot"/>
<text x="476.8" y="143.0" class="lbl tC" text-anchor="middle">G</text>
<text x="469" y="226" class="bn b" text-anchor="middle">স্থূলকোণী</text>
</svg>
:::

::: compare ত্রিভুজের ধরন অনুযায়ী অবস্থান
| কেন্দ্র | সূক্ষ্মকোণী | সমকোণী | স্থূলকোণী |
|---|---|---|---|
| পরিকেন্দ্র $S$ | ভিতরে | অতিভুজের মধ্যবিন্দু | বাইরে |
| ভরকেন্দ্র $G$ | ভিতরে | ভিতরে | ভিতরে |
| লম্ববিন্দু $O$ | ভিতরে | সমকৌণিক শীর্ষ | বাইরে |
:::

::: tip
সমবাহু ত্রিভুজে মধ্যমা, লম্ব ও লম্বদ্বিখণ্ডক একই রেখা, তাই $S$, $G$, $O$ একই বিন্দু। সমদ্বিবাহু ত্রিভুজে ($AB=AC$) তিনটিই থাকে মধ্যমা $AP$ যে সরলরেখায় আছে, তার উপর।
:::

::: warn
স্থূলকোণী ত্রিভুজে লম্ব আঁকতে বাহুকে বাড়াতে হয় এবং $O$ পাওয়া যায় ত্রিভুজের বাইরে। "সব কেন্দ্রই ভিতরে থাকে", এই ধারণা শুধু ভরকেন্দ্রের জন্য সব সময় সত্য।
:::
