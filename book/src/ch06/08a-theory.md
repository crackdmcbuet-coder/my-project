## ৬.৬ ত্রিভুজের সর্বসমতা

### বাহু ও কোণের সর্বসমতা

::: concept সর্বসম মানে হুবহু এক মাপের
একই ছাঁচের দুটি বিস্কুট একটির উপর আরেকটি বসালে কোথাও একটুও বেরিয়ে থাকে না। জ্যামিতিতে এমন দুটি চিত্রকেই বলে **সর্বসম** (Congruent)। চিত্র দুটি কোথায় আছে বা কোন দিকে ঘোরানো, তাতে কিছু আসে যায় না; দেখতে হয় শুধু আকার ও মাপ।
:::

::: formula রেখাংশ ও কোণের সর্বসমতা
- দুটি **রেখাংশ** সর্বসম হবে, যদি তাদের **দৈর্ঘ্য** সমান হয়। বিপরীতভাবে, রেখাংশ দুটি সর্বসম হলে তাদের দৈর্ঘ্য সমান।
- দুটি **কোণ** সর্বসম হবে, যদি তাদের **পরিমাপ** সমান হয়। বিপরীতভাবে, কোণ দুটি সর্বসম হলে তাদের পরিমাপ সমান।
:::

::: fig চিত্র: $AB=CD$, তাই রেখাংশ দুটি সর্বসম; $\angle ABC=\angle PQR=40^\circ$, তাই কোণ দুটিও সর্বসম
<svg viewBox="0 0 490 155" width="470">
<line x1="30" y1="50" x2="130" y2="50" class="thick"/>
<circle cx="30" cy="50" r="2.5" class="dot"/>
<circle cx="130" cy="50" r="2.5" class="dot"/>
<text x="30" y="39" class="lbl" text-anchor="middle">A</text>
<text x="130" y="39" class="lbl" text-anchor="middle">B</text>
<line x1="45" y1="110" x2="145" y2="110" class="thick"/>
<circle cx="45" cy="110" r="2.5" class="dot"/>
<circle cx="145" cy="110" r="2.5" class="dot"/>
<text x="45" y="99" class="lbl" text-anchor="middle">C</text>
<text x="145" y="99" class="lbl" text-anchor="middle">D</text>
<line x1="180" y1="130" x2="295" y2="130" class="arrow"/>
<line x1="180" y1="130" x2="268.1" y2="56.1" class="arrow"/>
<path d="M 206 130 A 26 26 0 0 0 199.9 113.3" class="arc"/>
<text x="216" y="120" class="num" text-anchor="start">40°</text>
<line x1="350" y1="130" x2="465" y2="130" class="arrow"/>
<line x1="350" y1="130" x2="415.1" y2="75.4" class="arrow"/>
<path d="M 376 130 A 26 26 0 0 0 369.9 113.3" class="arc"/>
<text x="386" y="120" class="num" text-anchor="start">40°</text>
<circle cx="255" cy="130" r="2.5" class="dot"/>
<text x="255" y="150" class="lbl" text-anchor="middle">A</text>
<circle cx="237.5" cy="81.8" r="2.5" class="dot"/>
<text x="228.5" y="74.8" class="lbl" text-anchor="middle">C</text>
<text x="168" y="141" class="lbl" text-anchor="middle">B</text>
<circle cx="425" cy="130" r="2.5" class="dot"/>
<text x="425" y="150" class="lbl" text-anchor="middle">P</text>
<circle cx="394.4" cy="92.7" r="2.5" class="dot"/>
<text x="385.4" y="85.7" class="lbl" text-anchor="middle">R</text>
<text x="338" y="141" class="lbl" text-anchor="middle">Q</text>
</svg>
:::

::: warn
কোণের বাহু লম্বা করে আঁকলে কোণ বড় হয় না। কোণের বাহু আসলে রশ্মি; মাপ নির্ভর করে রশ্মি দুটি কতটা ফাঁক হয়ে আছে তার উপর। উপরের ছবিতে ডান দিকের কোণের একটি বাহু খাটো করে আঁকা, তবু দুটি কোণই $40^\circ$।
:::

*(পাঠ্যবইয়ের ১২৫ পৃষ্ঠায় (ii) নম্বর কোণের শীর্ষেও $A$ ছাপা আছে; (i)-এর $A$ বিন্দুর সাথে যাতে গুলিয়ে না যায়, তাই এখানে শীর্ষটির নাম $Q$ দেওয়া হলো।)*

### ত্রিভুজের সর্বসমতা

::: concept একটির উপর আরেকটি বসিয়ে দেখা
পাতলা কাগজে $\triangle ABC$ এঁকে কেটে নাও, তারপর সেটি $\triangle DEF$-এর উপর বসাও। যদি $A$ পড়ে $D$-এর উপর, $B$ পড়ে $E$-এর উপর, $C$ পড়ে $F$-এর উপর এবং সব ধার পুরোপুরি মিলে যায়, তবে ত্রিভুজ দুটি সর্বসম। যে বাহু যে বাহুর উপর পড়ে তারা **অনুরূপ বাহু**, যে কোণ যে কোণের উপর পড়ে তারা **অনুরূপ কোণ**।
:::

::: fig চিত্র: $\triangle ABC\cong\triangle DEF$; একই সংখ্যক দাগ দেওয়া বাহুগুলো অনুরূপ (ওয়েব সংস্করণে ত্রিভুজটি সরে গিয়ে মিলে যায়)
<svg viewBox="0 0 440 165" width="420">
<polygon points="85,35 35,135 185,135" class="fillA"/>
<text x="81.4" y="25.4" class="lbl" text-anchor="middle">A</text>
<text x="21.6" y="146.7" class="lbl" text-anchor="middle">B</text>
<text x="198.9" y="145.6" class="lbl" text-anchor="middle">C</text>
<polygon points="315,35 265,135 415,135" class="fillB"/>
<text x="311.4" y="25.4" class="lbl" text-anchor="middle">D</text>
<text x="251.6" y="146.7" class="lbl" text-anchor="middle">E</text>
<text x="428.9" y="145.6" class="lbl" text-anchor="middle">F</text>
<line x1="54.6" y1="82.3" x2="65.4" y2="87.7" class="hl"/>
<line x1="284.6" y1="82.3" x2="295.4" y2="87.7" class="hl"/>
<line x1="107.8" y1="141" x2="107.8" y2="129" class="hl"/>
<line x1="112.2" y1="141" x2="112.2" y2="129" class="hl"/>
<line x1="337.8" y1="141" x2="337.8" y2="129" class="hl"/>
<line x1="342.2" y1="141" x2="342.2" y2="129" class="hl"/>
<line x1="127.6" y1="86.1" x2="136.1" y2="77.6" class="hl"/>
<line x1="130.8" y1="89.2" x2="139.2" y2="80.8" class="hl"/>
<line x1="133.9" y1="92.4" x2="142.4" y2="83.9" class="hl"/>
<line x1="357.6" y1="86.1" x2="366.1" y2="77.6" class="hl"/>
<line x1="360.8" y1="89.2" x2="369.2" y2="80.8" class="hl"/>
<line x1="363.9" y1="92.4" x2="372.4" y2="83.9" class="hl"/>
<polygon points="85,35 35,135 185,135" class="aux"><animateTransform attributeName="transform" type="translate" values="0 0;0 0;230 0;230 0;0 0" keyTimes="0;0.15;0.5;0.8;1" dur="6s" repeatCount="indefinite"/></polygon>
</svg>
:::

::: formula সর্বসম ত্রিভুজের ছয়টি সমতা
$\triangle ABC\cong\triangle DEF$ হলে

$$AB=DE,\qquad BC=EF,\qquad AC=DF$$
$$\angle A=\angle D,\qquad \angle B=\angle E,\qquad \angle C=\angle F$$

$\cong$ চিহ্নটি পড়তে হয় "সর্বসম"।
:::

::: tip অক্ষরের ক্রমই সব বলে দেয়
$\triangle ABC\cong\triangle DEF$ লেখায় প্রথম অক্ষর প্রথমটির সাথে, দ্বিতীয়টি দ্বিতীয়টির সাথে, তৃতীয়টি তৃতীয়টির সাথে মেলে। তাই ছবি না দেখেও বলা যায় $BC$ (২য়-৩য় অক্ষর) $=EF$ (২য়-৩য় অক্ষর)। নিজে লেখার সময়ও এই ক্রম ঠিক রাখবে; এখানে $\triangle ABC\cong\triangle EDF$ লিখলে কথাটির অর্থ বদলে যায়।
:::

::: example অতিরিক্ত উদাহরণ ১: সর্বসমতার লেখা থেকে মান বের করা
$\triangle ABC\cong\triangle PQR$, $\angle A=70^\circ$, $\angle B=50^\circ$, $AB=9$ সেমি এবং $PQ=(2x+1)$ সেমি। $x$ ও $\angle R$ নির্ণয় করো। $QR$ কোন বাহুর সমান?

::: sol
অক্ষরের ক্রম অনুযায়ী $A\to P$, $B\to Q$, $C\to R$।

**$x$ নির্ণয়:** অনুরূপ বাহু $PQ=AB$।
$$\begin{aligned}
2x+1 &= 9\\
2x &= 8\\
x &= 4
\end{aligned}$$

**$\angle R$ নির্ণয়:** অনুরূপ কোণ $\angle R=\angle C$। ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$, তাই
$$\angle C=180^\circ-(70^\circ+50^\circ)=60^\circ$$

**অনুরূপ বাহু:** $QR$ হলো ২য়-৩য় অক্ষর, তাই $QR=BC$।

**উত্তর:** $x=4$, $\angle R=60^\circ$, $QR=BC$
:::
:::

### কতটুকু জানলে সর্বসম বলা যায়?

সর্বসম প্রমাণ করতে ছয়টি সমতার সব কটি দেখাতে হয় না। ঠিকমতো বাছা **তিনটি** মিললেই বাকিগুলো আপনা থেকে মিলে যায়। এই বাছাইয়ের চারটি উপায় আছে।

::: cards সর্বসমতার চারটি শর্ত
- **বাহু-কোণ-বাহু (উপপাদ্য ৫)**
  দুই বাহু ও তাদের **মাঝের** কোণ সমান
- **বাহু-বাহু-বাহু (উপপাদ্য ৮)**
  তিন বাহুই সমান
- **কোণ-বাহু-কোণ (উপপাদ্য ৯)**
  দুই কোণ ও তাদের **সংলগ্ন** বাহু সমান
- **অতিভুজ-বাহু (উপপাদ্য ১০)**
  **সমকোণী** ত্রিভুজে অতিভুজ ও আরেকটি বাহু সমান
:::

পাঠ্যবইয়ে উপপাদ্য ৫, ৬, ৮, ৯ ও ১০-এর শুধু বিবৃতি আছে। কেন এগুলো সত্য তা বোঝার জন্য এখানে প্রতিটির ছোট প্রমাণও দেওয়া হলো।

### উপপাদ্য ৫: বাহু-কোণ-বাহু

::: concept দুই কাঠি আর মাঝের ফাঁক
দুটি কাঠির এক মাথা জোড়া দিয়ে মাঝের ফাঁকটি একটি নির্দিষ্ট কোণে আটকে দাও। কাঠি দুটির খোলা দুই মাথা এখন আর নড়তে পারে না, তাই তাদের দূরত্বও নির্দিষ্ট। অর্থাৎ তৃতীয় বাহু, এবং সেই সাথে পুরো ত্রিভুজটি, ঠিক হয়ে গেল।
:::

::: formula উপপাদ্য ৫ (বাহু-কোণ-বাহু)
একটি ত্রিভুজের দুই বাহু যথাক্রমে অপর ত্রিভুজের দুই বাহুর সমান হলে এবং ঐ বাহু দুটির **অন্তর্ভুক্ত** কোণ দুটি পরস্পর সমান হলে, ত্রিভুজ দুটি সর্বসম।
:::

::: fig চিত্র: $AB=DE$, $\angle B=\angle E$, $BC=EF$
<svg viewBox="0 0 440 165" width="420" class="anim">
<polygon points="85,35 35,135 185,135" class="fillA"/>
<text x="81.4" y="25.4" class="lbl" text-anchor="middle">A</text>
<text x="21.6" y="146.7" class="lbl" text-anchor="middle">B</text>
<text x="198.9" y="145.6" class="lbl" text-anchor="middle">C</text>
<polygon points="315,35 265,135 415,135" class="fillB"/>
<text x="311.4" y="25.4" class="lbl" text-anchor="middle">D</text>
<text x="251.6" y="146.7" class="lbl" text-anchor="middle">E</text>
<text x="428.9" y="145.6" class="lbl" text-anchor="middle">F</text>
<line x1="54.6" y1="82.3" x2="65.4" y2="87.7" class="hl s1"/>
<line x1="284.6" y1="82.3" x2="295.4" y2="87.7" class="hl s1"/>
<path d="M 43.9 117.1 A 20 20 0 0 1 55 135" class="arc s2"/>
<path d="M 273.9 117.1 A 20 20 0 0 1 285 135" class="arc s2"/>
<line x1="107.8" y1="141" x2="107.8" y2="129" class="hl s3"/>
<line x1="112.2" y1="141" x2="112.2" y2="129" class="hl s3"/>
<line x1="337.8" y1="141" x2="337.8" y2="129" class="hl s3"/>
<line x1="342.2" y1="141" x2="342.2" y2="129" class="hl s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$-এ $AB=DE$, $BC=EF$ এবং অন্তর্ভুক্ত $\angle ABC=$ অন্তর্ভুক্ত $\angle DEF$। প্রমাণ করতে হবে, $\triangle ABC\cong\triangle DEF$।

**প্রমাণ:** $\triangle ABC$-কে (প্রয়োজনে উল্টে নিয়ে) $\triangle DEF$-এর উপর এমনভাবে বসাই যেন $B$ পড়ে $E$-এর উপর, $BA$ বাহু পড়ে $ED$ বরাবর এবং $C$ ও $F$ থাকে $DE$-এর একই পাশে।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $A$ বিন্দু $D$-এর উপর পড়বে | $AB=DE$ |
| ২. $BC$ বাহু $EF$ বরাবর পড়বে | $\angle ABC=\angle DEF$ |
| ৩. $C$ বিন্দু $F$-এর উপর পড়বে | $BC=EF$ |
| ৪. $AC$ বাহু $DF$-এর সাথে মিলে যাবে | দুটি বিন্দু দিয়ে একটিই সরলরেখা যায় |
| ৫. $\therefore\triangle ABC\cong\triangle DEF$ | ত্রিভুজ দুটি সর্বতোভাবে মিলে গেছে **(প্রমাণিত)** |

::: example অতিরিক্ত উদাহরণ ২: পুকুরের দৈর্ঘ্য মাপা
পুকুরের দুই পাড়ে $A$ ও $B$ দুটি খুঁটি। বাইরের একটি বিন্দু $O$ নিয়ে $AO$-কে $C$ পর্যন্ত এবং $BO$-কে $D$ পর্যন্ত বাড়ানো হলো, যেন $OC=OA$ ও $OD=OB$ হয়। মেপে পাওয়া গেল $CD=24$ মিটার। প্রমাণ করো $AB=CD$ এবং $AB$ এর দৈর্ঘ্য বের করো।

::: sol
::: fig চিত্র: $O$ বিন্দুতে $AC$ ও $BD$ সমদ্বিখণ্ডিত
<svg viewBox="0 0 340 225" width="310" class="anim">
<ellipse cx="167" cy="42" rx="70" ry="26" class="fillA sA thin"/>
<text x="167" y="58" class="bn tA" text-anchor="middle">পুকুর</text>
<circle cx="60" cy="40" r="2.5" class="dot"/>
<circle cx="270" cy="30" r="2.5" class="dot"/>
<text x="48" y="39" class="lbl" text-anchor="middle">A</text>
<text x="282" y="29" class="lbl" text-anchor="middle">B</text>
<circle cx="170" cy="110" r="2.5" class="dot s1"/>
<text x="198" y="115" class="lbl s1" text-anchor="middle">O</text>
<line x1="60" y1="40" x2="280" y2="180" pathLength="1" class="draw s1"/>
<line x1="270" y1="30" x2="70" y2="190" pathLength="1" class="draw s2"/>
<circle cx="280" cy="180" r="2.5" class="dot s1"/>
<circle cx="70" cy="190" r="2.5" class="dot s2"/>
<text x="292" y="191" class="lbl s1" text-anchor="middle">C</text>
<text x="58" y="201" class="lbl s2" text-anchor="middle">D</text>
<line x1="111.8" y1="80.1" x2="118.2" y2="69.9" class="hl s1"/>
<line x1="221.8" y1="150.1" x2="228.2" y2="139.9" class="hl s1"/>
<line x1="218" y1="63.9" x2="225.5" y2="73.3" class="hl s2"/>
<line x1="214.5" y1="66.7" x2="222" y2="76.1" class="hl s2"/>
<line x1="118" y1="143.9" x2="125.5" y2="153.3" class="hl s2"/>
<line x1="114.5" y1="146.7" x2="122" y2="156.1" class="hl s2"/>
<path d="M 154.8 100.3 A 18 18 0 0 1 184.1 98.8" class="arc s3"/>
<path d="M 185.2 119.7 A 18 18 0 0 1 155.9 121.2" class="arc s3"/>
<line x1="60" y1="40" x2="270" y2="30" class="dash aux s4"/>
<line x1="280" y1="180" x2="70" y2="190" pathLength="1" class="aux draw s4"/>
</svg>
:::

$\triangle AOB$ ও $\triangle COD$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OA=OC$ | অঙ্কন অনুসারে |
| ২. $OB=OD$ | অঙ্কন অনুসারে |
| ৩. অন্তর্ভুক্ত $\angle AOB=$ অন্তর্ভুক্ত $\angle COD$ | বিপ্রতীপ কোণ |
| ৪. $\therefore\triangle AOB\cong\triangle COD$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore AB=CD$ | সর্বসম ত্রিভুজের অনুরূপ বাহু (প্রমাণিত) |

**উত্তর:** $AB=CD=24$ মিটার
:::
:::

::: steps সর্বসমতা দিয়ে প্রমাণ লেখার ধাপ
1. **লক্ষ্য দেখো:** যে দুটি বাহু বা কোণ সমান দেখাতে হবে, সেগুলো কোন দুটি ত্রিভুজে আছে খুঁজে বের করো।
2. **তিনটি মিল খোঁজো:** দেওয়া শর্ত, সাধারণ বাহু, বিপ্রতীপ কোণ, একান্তর কোণ থেকে সমান অংশ লেখো।
3. **শর্তের নাম বলো:** মিল তিনটি চারটি শর্তের কোনটিতে পড়ে তা লেখো।
4. **সিদ্ধান্ত টানো:** অনুরূপ শীর্ষের ক্রম ঠিক রেখে $\cong$ লেখো, তারপর দরকারি অনুরূপ বাহু বা কোণ সমান লেখো।
:::

### উপপাদ্য ৬: সমান বাহুর বিপরীত কোণ সমান

::: concept ভাঁজ করলেই মিলে যায়
$AB=AC$ হয় এমন একটি কাগজের ত্রিভুজ নিয়ে $A$ কোণের মাঝ বরাবর ভাঁজ করো। $AB$ গিয়ে পড়ে $AC$-এর উপর, আর $B$ কোণ হুবহু ঢেকে দেয় $C$ কোণকে।
:::

::: formula উপপাদ্য ৬
কোনো ত্রিভুজের দুটি বাহু পরস্পর সমান হলে, তাদের বিপরীত কোণ দুটিও পরস্পর সমান।

$$AB=AC\ \Rightarrow\ \angle ACB=\angle ABC$$
:::

::: fig চিত্র: সমদ্বিবাহু $\triangle ABC$-এ $\angle A$ এর সমদ্বিখণ্ডক $AD$
<svg viewBox="0 0 280 225" width="240" class="anim">
<polygon points="140,35 70,190 210,190" class="fillA"/>
<text x="140" y="25" class="lbl" text-anchor="middle">A</text>
<text x="57.9" y="203.9" class="lbl" text-anchor="middle">B</text>
<text x="222.1" y="203.9" class="lbl" text-anchor="middle">C</text>
<line x1="99.5" y1="110" x2="110.5" y2="115" class="hl"/>
<line x1="169.5" y1="115" x2="180.5" y2="110" class="hl"/>
<line x1="140" y1="35" x2="140" y2="190" pathLength="1" class="aux draw s1"/>
<text x="140" y="211" class="lbl s1" text-anchor="middle">D</text>
<path d="M 127.7 62.3 A 30 30 0 0 0 140 65" class="arc s1"/>
<path d="M 140 69 A 34 34 0 0 0 154 66" class="arc s1"/>
<path d="M 78.2 171.8 A 20 20 0 0 1 90 190" class="arc s3"/>
<path d="M 79.9 168.1 A 24 24 0 0 1 94 190" class="arc s3"/>
<path d="M 201.8 171.8 A 20 20 0 0 0 190 190" class="arc s3"/>
<path d="M 200.1 168.1 A 24 24 0 0 0 186 190" class="arc s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $AB=AC$। প্রমাণ করতে হবে, $\angle ABC=\angle ACB$।

**অঙ্কন:** $\angle BAC$ এর সমদ্বিখণ্ডক $AD$ আঁকি, যা $BC$-কে $D$ বিন্দুতে ছেদ করে।

**প্রমাণ:** $\triangle ABD$ ও $\triangle ACD$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=AC$ | দেওয়া আছে |
| ২. $AD$ সাধারণ বাহু | উভয় ত্রিভুজে আছে |
| ৩. অন্তর্ভুক্ত $\angle BAD=$ অন্তর্ভুক্ত $\angle CAD$ | $AD$, $\angle BAC$ এর সমদ্বিখণ্ডক |
| ৪. $\therefore\triangle ABD\cong\triangle ACD$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore\angle ABD=\angle ACD$, অর্থাৎ $\angle ABC=\angle ACB$ | অনুরূপ কোণ **(প্রমাণিত)** |

::: example অতিরিক্ত উদাহরণ ৩: সমদ্বিবাহু ত্রিভুজের কোণ
**(ক)** $\triangle ABC$-এ $AB=AC$ ও $\angle A=40^\circ$ হলে $\angle B$ ও $\angle C$ কত?

**(খ)** সমবাহু ত্রিভুজের প্রতিটি কোণ কত?

::: sol
**(ক)** $AB=AC$, তাই $\angle B=\angle C$ (উপপাদ্য ৬)।
$$\begin{aligned}
\angle A+\angle B+\angle C &= 180^\circ\\
40^\circ+2\angle B &= 180^\circ\\
2\angle B &= 140^\circ\\
\angle B &= 70^\circ
\end{aligned}$$

**(খ)** ধরি $AB=BC=CA$। $AB=AC$ থেকে $\angle C=\angle B$; আবার $AB=BC$ থেকে $\angle C=\angle A$। অতএব তিনটি কোণই সমান এবং প্রতিটি $\dfrac{180^\circ}{3}=60^\circ$।

**উত্তর:** (ক) $\angle B=\angle C=70^\circ$; (খ) $60^\circ$
:::
:::

### উপপাদ্য ৭: সমান কোণের বিপরীত বাহু সমান

এটি উপপাদ্য ৬-এর **বিপরীত** কথা: সেখানে বাহু থেকে কোণে গিয়েছি, এখানে কোণ থেকে বাহুতে যাব। প্রমাণ হবে **বিরোধ পদ্ধতিতে**: বাহু দুটি অসমান ধরে নিয়ে দেখাব, তাহলে দেওয়া শর্তটিই ভেঙে পড়ে।

::: formula উপপাদ্য ৭
কোনো ত্রিভুজের দুটি কোণ পরস্পর সমান হলে, তাদের বিপরীত বাহু দুটিও পরস্পর সমান।

$$\angle ABC=\angle ACB\ \Rightarrow\ AC=AB$$
:::

::: fig চিত্র: $AB>AC$ ধরে নিলে যে ছবি পাওয়া যেত; $AB$ থেকে $AD=AC$ কাটা হয়েছে
<svg viewBox="0 0 290 235" width="260" class="anim">
<polygon points="180,45 40,200 240,200" class="fillA"/>
<text x="183.7" y="35.5" class="lbl" text-anchor="middle">A</text>
<text x="26.4" y="211.2" class="lbl" text-anchor="middle">B</text>
<text x="252.9" y="212.7" class="lbl" text-anchor="middle">C</text>
<line x1="68.6" y1="168.3" x2="240" y2="200" pathLength="1" class="aux draw s1"/>
<circle cx="68.6" cy="168.3" r="2.5" class="dot s1"/>
<text x="54.6" y="169.3" class="lbl s1" text-anchor="middle">D</text>
<line x1="119.8" y1="102.6" x2="128.7" y2="110.7" class="hl s1"/>
<line x1="204.4" y1="124.7" x2="215.6" y2="120.3" class="hl s1"/>
<path d="M 80.7 155 A 18 18 0 0 1 86.3 171.6" class="arc s2"/>
<path d="M 214.4 195.3 A 26 26 0 0 1 230.6 175.8" class="arc s2"/>
<path d="M 54.7 183.7 A 22 22 0 0 1 62 200" class="arc s3"/>
<path d="M 57.4 180.7 A 26 26 0 0 1 66 200" class="arc s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $\angle ABC=\angle ACB$। প্রমাণ করতে হবে, $AB=AC$।

**প্রমাণ:** যদি $AB\neq AC$ হয়, তবে হয় (i) $AB>AC$, নয়তো (ii) $AB<AC$।

**ক্ষেত্র (i):** ধরি $AB>AC$। $AB$ থেকে $AC$-এর সমান করে $AD$ কেটে নিই এবং $C,D$ যোগ করি।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ADC$-এ $\angle ADC=\angle ACD$ | $AD=AC$; উপপাদ্য ৬ |
| ২. $\angle ADC>\angle ABC$ | $\triangle DBC$-এর বহিঃস্থ কোণ (অনুসিদ্ধান্ত ৩) |
| ৩. $\therefore\angle ACD>\angle ABC$ | ধাপ ১ ও ২ |
| ৪. $\angle ACB>\angle ACD$ | $D$, $A$ ও $B$-এর মাঝে; পূর্ণ তার অংশের চেয়ে বড় |
| ৫. $\therefore\angle ACB>\angle ABC$ | ধাপ ৩ ও ৪; কিন্তু এটি **প্রদত্ত শর্তের বিরোধী** |

**ক্ষেত্র (ii):** ধরি $AB<AC$। এবার $AC$ থেকে $AE=AB$ কেটে $B,E$ যোগ করি। $AE=AB$ বলে $\angle ABE=\angle AEB$; আবার $\angle AEB$, $\triangle EBC$-এর বহিঃস্থ কোণ বলে $\angle AEB>\angle ACB$। তাছাড়া $\angle ABC>\angle ABE$। অতএব $\angle ABC>\angle ACB$, এটিও প্রদত্ত শর্তের বিরোধী।

**সিদ্ধান্ত:** $AB>AC$ বা $AB<AC$ কোনোটিই হতে পারে না। $\therefore AB=AC$ **(প্রমাণিত)**

*(পাঠ্যবইয়ের ১২৬ পৃষ্ঠার শেষ লাইনে দুটি ক্ষেত্রেই (i) ছাপা হয়েছে; দ্বিতীয়টি হবে (ii)।)*

::: compare উপপাদ্য ৬ বনাম উপপাদ্য ৭
| বৈশিষ্ট্য | উপপাদ্য ৬ | উপপাদ্য ৭ |
|---|---|---|
| দেওয়া থাকে | $AB=AC$ | $\angle B=\angle C$ |
| পাওয়া যায় | $\angle B=\angle C$ | $AB=AC$ |
| প্রমাণের কৌশল | সমদ্বিখণ্ডক এঁকে সর্বসমতা | বিরোধ পদ্ধতি |
| কখন লাগে | বাহু জেনে কোণ বের করতে | কোণ জেনে বাহু বের করতে |
:::

::: example অতিরিক্ত উদাহরণ ৪: কোণ দেখে সমান বাহু চেনা
$\triangle ABC$-এ $\angle A=50^\circ$, $\angle B=80^\circ$, $AB=(x+7)$ সেমি, $BC=(3x-1)$ সেমি। $x$ ও $AB$ নির্ণয় করো।

::: sol
$$\angle C=180^\circ-(50^\circ+80^\circ)=50^\circ$$
$\angle A=\angle C$, তাই এদের বিপরীত বাহু সমান (উপপাদ্য ৭)। $\angle A$ এর বিপরীত বাহু $BC$ এবং $\angle C$ এর বিপরীত বাহু $AB$।
$$\begin{aligned}
3x-1 &= x+7\\
2x &= 8\\
x &= 4
\end{aligned}$$
$AB=4+7=11$ সেমি; যাচাই: $BC=3\times4-1=11$ সেমি।

**উত্তর:** $x=4$, $AB=11$ সেমি
:::
:::

::: warn
সমান কোণের **পাশের** বাহু নয়, **বিপরীত** বাহু সমান হয়। বিপরীত বাহু চেনার উপায়: যে বাহুর নামে ঐ কোণের শীর্ষের অক্ষরটি নেই। যেমন $\angle A$ এর বিপরীত বাহু $BC$।
:::
