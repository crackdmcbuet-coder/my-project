## ১০.২ ত্রিভুজের সর্বসমতার আরও উপপাদ্য

উপপাদ্য ১ থেকে জেনেছি, দুই বাহু ও তাদের **অন্তর্ভুক্ত কোণ** মিললেই দুটি ত্রিভুজ সর্বসম। কিন্তু অনেক সময় কোণের মাপ জানা থাকে না, অথবা জানা থাকে মাত্র একটি বাহু। তখন কী করব? এই অংশে আরও তিনটি উপপাদ্য ও একটি অনুসিদ্ধান্ত শিখব।

::: cards এই অংশে যা যা আসছে
- **উপপাদ্য ৩: বাহু-বাহু-বাহু**
  তিন বাহু মিললেই সর্বসম।
- **উপপাদ্য ৪: কোণ-বাহু-কোণ**
  দুই কোণ ও তাদের মাঝের বাহু মিললে সর্বসম।
- **অনুসিদ্ধান্ত: এক বাহু ও দুই কোণ**
  বাহুটি মাঝে না থাকলেও চলে, তবে *অনুরূপ* বাহু হতে হবে।
- **উপপাদ্য ৫: অতিভুজ-বাহু**
  শুধু সমকোণী ত্রিভুজের জন্য।
:::

### উপপাদ্য ৩: বাহু-বাহু-বাহু

::: concept তিনটি কাঠি দিয়ে কয় রকম ত্রিভুজ হয়?
$3$ সেমি, $4$ সেমি ও $5$ সেমি লম্বা তিনটি কাঠির মাথা জোড়া দিয়ে একটি ত্রিভুজ বানাও। তোমার বন্ধুকেও একই মাপের তিনটি কাঠি দাও। দুজনের ত্রিভুজ একটির উপর আরেকটি রাখলে (দরকার হলে উল্টে নিয়ে) হুবহু মিলে যাবে। কারণ তিন বাহু ঠিক হয়ে গেলে কোণগুলোও আপনা-আপনি ঠিক হয়ে যায়।

চারটি কাঠি দিয়ে চতুর্ভুজ বানালে কিন্তু তা হয় না: ঠেলা দিলেই সেটি হেলে যায়, বাহু একই থাকলেও কোণ বদলে যায়। এ জন্যই সেতু আর ঘরের চালের কাঠামোয় এত ত্রিভুজ দেখা যায়।
:::

::: fig চিত্র: ত্রিভুজের কাঠামো দৃঢ়, চতুর্ভুজের কাঠামো হেলে যায়
<svg viewBox="0 0 400 200" width="390" class="anim">
<polygon points="106.8,71.3 30,150 160,150" class="fillA"/>
<circle cx="106.8" cy="71.3" r="3.5" class="dot"/>
<circle cx="30" cy="150" r="3.5" class="dot"/>
<circle cx="160" cy="150" r="3.5" class="dot"/>
<polygon points="210,150 320,150 320,60 210,60" class="fillB s1"/>
<polygon points="210,150 320,150 352,66 242,66" class="dash aux s2"/>
<circle cx="210" cy="150" r="3.5" class="dot s1"/>
<circle cx="320" cy="150" r="3.5" class="dot s1"/>
<circle cx="320" cy="60" r="3.5" class="dot s1"/>
<circle cx="210" cy="60" r="3.5" class="dot s1"/>
<path d="M 262 48 L 296 48" class="hl arrow s2"/>
<text x="95" y="184" class="bn" text-anchor="middle">ত্রিভুজ: নড়ে না</text>
<text x="275" y="184" class="bn s1" text-anchor="middle">চতুর্ভুজ: হেলে যায়</text>
</svg>
:::

::: formula উপপাদ্য ৩ (বাহু-বাহু-বাহু উপপাদ্য)
একটি ত্রিভুজের তিন বাহু যথাক্রমে অপর একটি ত্রিভুজের তিন বাহুর সমান হলে ত্রিভুজ দুটি সর্বসম।

$$AB=DE,\quad AC=DF,\quad BC=EF \;\Rightarrow\; \triangle ABC\cong\triangle DEF$$
:::

**প্রমাণের বুদ্ধি:** কোনো কোণ দেওয়া নেই, তাই সরাসরি উপপাদ্য ১ খাটে না। আমরা প্রথম ত্রিভুজটিকে *উল্টে* দ্বিতীয়টির নিচে বসাব। তাতে দুই পাশে দুটি সমদ্বিবাহু ত্রিভুজ তৈরি হবে। সেখান থেকে একটি কোণ মেলানো যাবে, আর তখনই উপপাদ্য ১ খাটবে।

::: fig চিত্র: $\triangle ABC$-কে উল্টে $\triangle GEF$ অবস্থানে বসানো, তারপর $D,G$ যোগ
<svg viewBox="0 0 425 232" width="410" class="anim">
<polygon points="126.6,103.9 25,185 185,185" class="fillA"/>
<line x1="72.3" y1="140.1" x2="79.2" y2="148.7" class="hl"/>
<line x1="150" y1="145.8" x2="158.9" y2="139.4" class="hl"/><line x1="152.6" y1="149.5" x2="161.6" y2="143" class="hl"/>
<line x1="100.5" y1="190.5" x2="100.5" y2="179.5" class="hl"/><line x1="105" y1="190.5" x2="105" y2="179.5" class="hl"/><line x1="109.5" y1="190.5" x2="109.5" y2="179.5" class="hl"/>
<text x="126.6" y="94.9" class="lbl" text-anchor="middle">A</text>
<text x="16" y="200" class="lbl" text-anchor="middle">B</text>
<text x="194" y="200" class="lbl" text-anchor="middle">C</text>
<polygon points="336.6,38.9 235,120 395,120" class="fillC s1"/>
<line x1="282.3" y1="75.1" x2="289.2" y2="83.7" class="hl s1"/>
<line x1="360" y1="80.8" x2="368.9" y2="74.4" class="hl s1"/><line x1="362.6" y1="84.5" x2="371.6" y2="78" class="hl s1"/>
<line x1="297.7" y1="125.5" x2="297.7" y2="114.5" class="hl s1"/><line x1="302.2" y1="125.5" x2="302.2" y2="114.5" class="hl s1"/><line x1="306.7" y1="125.5" x2="306.7" y2="114.5" class="hl s1"/>
<text x="336.6" y="29.9" class="lbl s1" text-anchor="middle">D</text>
<text x="223" y="125" class="lbl s1" text-anchor="middle">E</text>
<text x="407" y="125" class="lbl s1" text-anchor="middle">F</text>
<polygon points="336.6,201.1 235,120 395,120" class="fillA s2"/>
<line x1="289.2" y1="156.3" x2="282.3" y2="164.9" class="hl s2"/>
<line x1="368.9" y1="165.6" x2="360" y2="159.2" class="hl s2"/><line x1="371.6" y1="162" x2="362.6" y2="155.5" class="hl s2"/>
<text x="336.6" y="219.1" class="lbl s2" text-anchor="middle">G</text>
<line x1="336.6" y1="38.9" x2="336.6" y2="201.1" class="dash aux s3"/>
<path d="M 322.5 50.1 A 18 18 0 0 0 336.6 56.9" class="arc s4"/>
<path d="M 322.5 189.9 A 18 18 0 0 1 336.6 183.1" class="arc s4"/>
<path d="M 349.4 56.7 A 22 22 0 0 1 336.6 60.9" class="arc s5"/><path d="M 351.8 60 A 26 26 0 0 1 336.6 64.9" class="arc s5"/>
<path d="M 349.4 183.3 A 22 22 0 0 0 336.6 179.1" class="arc s5"/><path d="M 351.8 180 A 26 26 0 0 0 336.6 175.1" class="arc s5"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$ ও $\triangle DEF$-এ $AB=DE$, $AC=DF$ এবং $BC=EF$। প্রমাণ করতে হবে যে, $\triangle ABC\cong\triangle DEF$।

**অঙ্কন:** ধরি, $BC$ ও $EF$ হলো ত্রিভুজ দুটির বৃহত্তম বাহু। $\triangle ABC$-কে $\triangle DEF$-এর উপর এমনভাবে বসাই যেন

- $B$ বিন্দু $E$ বিন্দুর উপর পড়ে এবং $BC$ বাহু $EF$ বরাবর থাকে;
- $EF$ রেখার যে পাশে $D$ আছে, $A$ বিন্দু তার *বিপরীত* পাশে পড়ে।

$A$ বিন্দুর নতুন অবস্থানের নাম দিই $G$। যেহেতু $BC=EF$, তাই $C$ বিন্দু $F$-এর উপর পড়বে। অর্থাৎ $\triangle GEF$ হলো $\triangle ABC$-এরই নতুন অবস্থান। সুতরাং $EG=BA$, $FG=CA$ এবং $\angle EGF=\angle BAC$। এবার $D, G$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle EGD$-এ $EG=ED$ | $EG=BA$ এবং $BA=DE$ |
| $\therefore \angle EDG=\angle EGD$ | উপপাদ্য ২: সমান বাহুর বিপরীত কোণ সমান |
| ২. $\triangle FGD$-এ $FG=FD$ | $FG=CA$ এবং $CA=DF$ |
| $\therefore \angle FDG=\angle FGD$ | উপপাদ্য ২ |
| ৩. $\angle EDG+\angle FDG=\angle EGD+\angle FGD$ | ধাপ ১ ও ২ যোগ করে |
| বা, $\angle EDF=\angle EGF$ | পাশাপাশি দুটি কোণ মিলে পুরো কোণ |
| $\therefore \angle EDF=\angle BAC$ | $\angle EGF=\angle BAC$ |
| ৪. $\triangle ABC$ ও $\triangle DEF$-এ $AB=DE$, $AC=DF$ এবং অন্তর্ভুক্ত $\angle BAC=$ অন্তর্ভুক্ত $\angle EDF$ | দেওয়া আছে এবং ধাপ ৩ |
| $\therefore \triangle ABC\cong\triangle DEF$ **(প্রমাণিত)** | উপপাদ্য ১: বাহু-কোণ-বাহু |

::: tip বৃহত্তম বাহু কেন ধরা হলো?
বৃহত্তম বাহুর দুই মাথার কোণ দুটি সব সময় সূক্ষ্মকোণ। তাই $DG$ রেখাংশ $EF$-কে $E$ ও $F$-এর *মাঝখানে* ছেদ করে, আর ধাপ ৩-এ কোণ দুটি নিশ্চিন্তে **যোগ** করা যায়। অন্য বাহু ধরলে $DG$ কখনো কখনো $EF$-এর বাইরে চলে যেতে পারত।
:::

::: example বাড়তি উদাহরণ ৭: কোন শীর্ষের সাথে কোন শীর্ষ মিলবে?
$\triangle ABC$-এ $AB=4$ সেমি, $BC=5$ সেমি, $CA=6$ সেমি এবং $\triangle PQR$-এ $PQ=6$ সেমি, $QR=4$ সেমি, $RP=5$ সেমি। ত্রিভুজ দুটি কি সর্বসম? $\angle A$-এর সমান কোণ কোনটি?

::: sol
::: fig চিত্র: একই তিন মাপের দুটি ত্রিভুজ
<svg viewBox="0 0 420 200" width="400">
<polygon points="58.5,57.8 45,165 180,165" class="fillA"/>
<text x="58.5" y="48.8" class="lbl" text-anchor="middle">A</text>
<text x="36" y="180" class="lbl" text-anchor="middle">B</text>
<text x="189" y="180" class="lbl" text-anchor="middle">C</text>
<text x="41.8" y="113.4" class="num" text-anchor="middle">4</text>
<text x="112.5" y="183" class="num" text-anchor="middle">5</text>
<text x="130.2" y="109.4" class="num" text-anchor="middle">6</text>
<polygon points="326.2,75.7 225,165 387,165" class="fillC"/>
<text x="326.2" y="66.7" class="lbl" text-anchor="middle">R</text>
<text x="216" y="180" class="lbl" text-anchor="middle">P</text>
<text x="396" y="180" class="lbl" text-anchor="middle">Q</text>
<text x="265.6" y="120.4" class="num" text-anchor="middle">5</text>
<text x="306" y="183" class="num" text-anchor="middle">6</text>
<text x="367.6" y="120.4" class="num" text-anchor="middle">4</text>
<path d="M 56.5 73.7 A 16 16 0 0 0 70.5 68.4" class="arc"/>
<path d="M 371 165 A 16 16 0 0 1 378 151.8" class="arc"/>
</svg>
:::

সমান বাহুগুলো জোড়া মেলাই:

$$AB=QR=4,\qquad BC=RP=5,\qquad CA=PQ=6$$

তিন বাহু যথাক্রমে সমান, তাই বাহু-বাহু-বাহু উপপাদ্য অনুযায়ী ত্রিভুজ দুটি সর্বসম।

এবার শীর্ষ মেলাই। কোন দুই বাহু যেখানে মিলেছে, সেটি দেখো:

| $\triangle ABC$-এর শীর্ষ | যে দুই বাহুর মাঝে | $\triangle PQR$-এর শীর্ষ |
|---|---|---|
| $A$ | $4$ ও $6$ | $Q$ |
| $B$ | $4$ ও $5$ | $R$ |
| $C$ | $5$ ও $6$ | $P$ |

**উত্তর:** হ্যাঁ, $\triangle ABC\cong\triangle QRP$ এবং $\angle A=\angle Q$।
:::
:::

::: warn নামের ক্রম ঠিক রাখো
উপরের উদাহরণে $\triangle ABC\cong\triangle PQR$ লিখলে ভুল হবে। কারণ তাতে বোঝায় $AB=PQ$, অথচ $AB=4$ সেমি আর $PQ=6$ সেমি। অনুরূপ শীর্ষগুলো একই ক্রমে লিখতে হয়।
:::

::: example বাড়তি উদাহরণ ৮: বাহু-বাহু-বাহু দিয়ে কোণ সমান দেখানো
$ABCD$ চতুর্ভুজে $AB=CD$ এবং $AD=CB$। প্রমাণ করো যে, $\angle BAD=\angle DCB$।

::: sol
::: fig চিত্র: $BD$ কর্ণ চতুর্ভুজটিকে দুটি ত্রিভুজে ভাগ করে
<svg viewBox="0 0 305 195" width="300" class="anim">
<polygon points="75,40 30,160 230,160 275,40" class="fillA"/>
<line x1="47.4" y1="98.1" x2="57.6" y2="101.9" class="hl"/>
<line x1="247.4" y1="98.1" x2="257.6" y2="101.9" class="hl"/>
<line x1="172.8" y1="45.5" x2="172.8" y2="34.5" class="hl"/><line x1="177.2" y1="45.5" x2="177.2" y2="34.5" class="hl"/>
<line x1="127.8" y1="165.5" x2="127.8" y2="154.5" class="hl"/><line x1="132.2" y1="165.5" x2="132.2" y2="154.5" class="hl"/>
<line x1="30" y1="160" x2="275" y2="40" class="dash aux s1"/>
<path d="M 69 55.9 A 17 17 0 0 0 92 40" class="arc s2"/>
<path d="M 213 160 A 17 17 0 0 1 236 144.1" class="arc s2"/>
<text x="75" y="31" class="lbl" text-anchor="middle">A</text>
<text x="275" y="31" class="lbl" text-anchor="middle">D</text>
<text x="21" y="175" class="lbl" text-anchor="middle">B</text>
<text x="239" y="175" class="lbl" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ চতুর্ভুজে $AB=CD$ ও $AD=CB$। প্রমাণ করতে হবে, $\angle BAD=\angle DCB$।

**অঙ্কন:** $B, D$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ ও $\triangle CDB$-এ $AB=CD$ | দেওয়া আছে |
| ২. $AD=CB$ | দেওয়া আছে |
| ৩. $BD=DB$ | সাধারণ বাহু |
| ৪. $\therefore \triangle ABD\cong\triangle CDB$ | বাহু-বাহু-বাহু উপপাদ্য |
| ৫. $\therefore \angle BAD=\angle DCB$ **(প্রমাণিত)** | সর্বসম ত্রিভুজের অনুরূপ কোণ |
:::
:::

### উপপাদ্য ৪: কোণ-বাহু-কোণ

::: concept ছেঁড়া কাগজের ত্রিভুজ
কাগজে আঁকা একটি ত্রিভুজের উপরের মাথাটি ছিঁড়ে হারিয়ে গেছে। রয়ে গেছে শুধু নিচের বাহু আর তার দুই পাশের দুটি কোণ। তবু ত্রিভুজটি আবার আঁকা যায়: দুই পাশের রেখা দুটি উপরে বাড়াও, তারা **একটিমাত্র** বিন্দুতে মিলবে। সেটিই হারানো শীর্ষ। তাই একটি বাহু ও তার দুই মাথার কোণ জানা থাকলে ত্রিভুজ একটিই হয়।
:::

::: formula উপপাদ্য ৪ (কোণ-বাহু-কোণ উপপাদ্য)
একটি ত্রিভুজের দুটি কোণ ও তাদের **সংলগ্ন বাহু** যথাক্রমে অপর একটি ত্রিভুজের দুটি কোণ ও তাদের সংলগ্ন বাহুর সমান হলে ত্রিভুজ দুটি সর্বসম।

$$\angle B=\angle E,\quad BC=EF,\quad \angle C=\angle F \;\Rightarrow\; \triangle ABC\cong\triangle DEF$$
:::

এখানে দুই কোণের সংলগ্ন বাহু মানে যে বাহুটি কোণ দুটির *মাঝে* আছে। $\angle B$ ও $\angle C$-এর মাঝের বাহু $BC$।

::: fig চিত্র: $\triangle ABC$-কে তুলে $\triangle DEF$-এর উপর বসানো (ওয়েব সংস্করণে নীল ত্রিভুজটি সরে যায়)
<svg viewBox="0 0 425 175" width="410" class="anim">
<polygon points="334.4,58 240,140 400,140" class="fillC"/>
<text x="334.4" y="49" class="lbl" text-anchor="middle">D</text>
<text x="231" y="155" class="lbl" text-anchor="middle">E</text>
<text x="409" y="155" class="lbl" text-anchor="middle">F</text>
<polygon points="119.4,58 25,140 185,140" class="dash"/>
<polygon points="119.4,58 25,140 185,140" class="fillA"><animateTransform attributeName="transform" type="translate" values="0 0;0 0;215 0;215 0;0 0" keyTimes="0;0.25;0.55;0.85;1" dur="7s" repeatCount="indefinite"/></polygon>
<text x="119.4" y="49" class="lbl" text-anchor="middle">A</text>
<text x="16" y="155" class="lbl" text-anchor="middle">B</text>
<text x="194" y="155" class="lbl" text-anchor="middle">C</text>
<path d="M 40.1 126.9 A 20 20 0 0 1 45 140" class="arc"/><path d="M 173.8 125.9 A 18 18 0 0 0 167 140" class="arc"/><path d="M 171.2 122.8 A 22 22 0 0 0 163 140" class="arc"/><line x1="105" y1="145.5" x2="105" y2="134.5" class="hl"/>
<path d="M 255.1 126.9 A 20 20 0 0 1 260 140" class="arc"/><path d="M 388.8 125.9 A 18 18 0 0 0 382 140" class="arc"/><path d="M 386.2 122.8 A 22 22 0 0 0 378 140" class="arc"/><line x1="320" y1="145.5" x2="320" y2="134.5" class="hl"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$ ও $\triangle DEF$-এ $\angle B=\angle E$, $\angle C=\angle F$ এবং কোণ সংলগ্ন $BC$ বাহু $=$ অনুরূপ $EF$ বাহু। প্রমাণ করতে হবে যে, $\triangle ABC\cong\triangle DEF$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABC$-কে $\triangle DEF$-এর উপর এমনভাবে বসাই যেন $B$ বিন্দু $E$-এর উপর, $BC$ বাহু $EF$ বরাবর এবং $A$ বিন্দু $EF$-এর যে পাশে $D$ আছে সেই পাশেই পড়ে | উপরিপাতন পদ্ধতি |
| $C$ বিন্দু $F$ বিন্দুর উপর পড়বে | $BC=EF$ |
| ২. $BA$ বাহু $ED$ বরাবর পড়বে | $\angle B=\angle E$ |
| $CA$ বাহু $FD$ বরাবর পড়বে | $\angle C=\angle F$ |
| ৩. $BA$ ও $CA$-এর সাধারণ বিন্দু $A$ পড়বে $ED$ ও $FD$-এর সাধারণ বিন্দু $D$-এর উপর | দুটি ভিন্ন সরলরেখা একটিমাত্র বিন্দুতে ছেদ করে |
| ৪. অর্থাৎ $\triangle ABC$, $\triangle DEF$-এর উপর পুরোপুরি মিলে যাবে | $A\to D$, $B\to E$, $C\to F$ |
| $\therefore \triangle ABC\cong\triangle DEF$ **(প্রমাণিত)** | উপরিপাতনে হুবহু মিলে যায় |

::: example উদাহরণ ১ (পাঠ্যবই পৃষ্ঠা ১৫১)
প্রমাণ করো যে, কোনো ত্রিভুজের শিরঃকোণের সমদ্বিখণ্ডক ভূমির উপর লম্ব হলে ত্রিভুজটি সমদ্বিবাহু।

::: sol
::: fig চিত্র: $AD$ শিরঃকোণকে সমান দুই ভাগ করে এবং $BC$-এর উপর লম্ব
<svg viewBox="0 0 260 195" width="240" class="anim">
<polygon points="130,30 45,165 215,165" class="fillA"/>
<line x1="130" y1="30" x2="130" y2="165" pathLength="1" class="draw aux s1"/>
<path d="M 117.2 50.3 A 24 24 0 0 0 130 54" class="arc s2"/>
<path d="M 142.8 50.3 A 24 24 0 0 1 130 54" class="arc s2"/>
<path d="M 130 154 L 119 154 L 119 165" class="thin s3"/>
<path d="M 130 154 L 141 154 L 141 165" class="thin s3"/>
<text x="130" y="21" class="lbl" text-anchor="middle">A</text>
<text x="36" y="180" class="lbl" text-anchor="middle">B</text>
<text x="224" y="180" class="lbl" text-anchor="middle">C</text>
<text x="130" y="183" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এর শিরঃকোণ $\angle A$-এর সমদ্বিখণ্ডক $AD$, যা ভূমি $BC$-এর উপর $D$ বিন্দুতে লম্ব। প্রমাণ করতে হবে যে, $AB=AC$।

**ভাবনা:** $AB$ ও $AC$ আছে $\triangle ABD$ ও $\triangle ACD$-তে। এই দুটি সর্বসম দেখাতে পারলেই কাজ শেষ। $AD$ বাহুর দুই মাথাতেই ($A$ ও $D$-তে) সমান কোণ আছে, তাই কোণ-বাহু-কোণ খাটবে।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ ও $\triangle ACD$-এ $\angle BAD=\angle CAD$ | $AD$, $\angle BAC$-এর সমদ্বিখণ্ডক |
| ২. $AD=AD$ | সাধারণ বাহু |
| ৩. $\angle ADB=\angle ADC=90^\circ$ | $AD\perp BC$ |
| ৪. $\therefore \triangle ABD\cong\triangle ACD$ | কোণ-বাহু-কোণ উপপাদ্য |
| ৫. $\therefore AB=AC$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |

অর্থাৎ $\triangle ABC$ সমদ্বিবাহু। **(প্রমাণিত)**
:::
:::

::: example বাড়তি উদাহরণ ৯: নদী পার না হয়েই নদীর প্রস্থ মাপা
নদীর ওপারে ঠিক সোজাসুজি একটি গাছ $T$, এপারে তুমি $A$ বিন্দুতে। পাড় ধরে $30$ মিটার হেঁটে $O$ বিন্দুতে একটি খুঁটি পুঁতলে। একই দিকে আরও $30$ মিটার হেঁটে $C$ বিন্দুতে পৌঁছালে। এবার নদীর উল্টো দিকে সমকোণে হাঁটতে থাকলে, যতক্ষণ না খুঁটি $O$ আর গাছ $T$ এক রেখায় দেখা যায়। সেই জায়গা $P$ এবং $CP=24$ মিটার। নদীটি কত চওড়া?

::: sol
::: fig চিত্র: $AT$ মাপা যায় না, কিন্তু $CP$ মাপা যায়
<svg viewBox="0 0 340 240" width="320" class="anim">
<rect x="10" y="40" width="320" height="80" class="fillA thin"/>
<text x="255" y="82" class="bn" text-anchor="middle">নদী</text>
<text x="10" y="32" class="bn" text-anchor="start">ওপার</text>
<text x="10" y="142" class="bn" text-anchor="start">এপার</text>
<line x1="70" y1="120" x2="270" y2="120" class="s1"/>
<line x1="70" y1="120" x2="70" y2="40" class="dash s1"/>
<line x1="270" y1="120" x2="270" y2="200" pathLength="1" class="draw aux s2"/>
<line x1="70" y1="40" x2="270" y2="200" class="dash hl s3"/>
<path d="M 70 109 L 81 109 L 81 120" class="thin s1"/>
<path d="M 270 131 L 259 131 L 259 120" class="thin s2"/>
<line x1="120" y1="125.5" x2="120" y2="114.5" class="hl s1"/>
<line x1="212" y1="125.5" x2="212" y2="114.5" class="hl s1"/>
<path d="M 148 120 A 22 22 0 0 1 152.8 106.3" class="arc s3"/>
<path d="M 192 120 A 22 22 0 0 1 187.2 133.7" class="arc s3"/>
<circle cx="70" cy="40" r="4" class="dot"/>
<text x="70" y="31" class="lbl" text-anchor="middle">T</text>
<text x="70" y="138" class="lbl" text-anchor="middle">A</text>
<text x="170" y="140" class="lbl s1" text-anchor="middle">O</text>
<text x="278" y="112" class="lbl s1" text-anchor="middle">C</text>
<text x="282" y="205" class="lbl s2" text-anchor="middle">P</text>
<text x="282" y="168" class="num s2" text-anchor="start">24 মি</text>
<text x="120" y="138" class="num s1" text-anchor="middle">30 মি</text>
<text x="225" y="110" class="num s1" text-anchor="middle">30 মি</text>
</svg>
:::

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle AOT$ ও $\triangle COP$-এ $\angle OAT=\angle OCP=90^\circ$ | দুটিই সমকোণ |
| ২. $AO=CO=30$ মিটার | মেপে নেওয়া |
| ৩. $\angle AOT=\angle COP$ | বিপ্রতীপ কোণ |
| ৪. $\therefore \triangle AOT\cong\triangle COP$ | কোণ-বাহু-কোণ উপপাদ্য |
| ৫. $\therefore AT=CP=24$ মিটার | অনুরূপ বাহু |

**উত্তর:** নদীটি $24$ মিটার চওড়া।
:::
:::
