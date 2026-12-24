::: q ৯
প্রমাণ করো যে, দুইটি বিন্দুর সংযোজক রেখাংশ তার একই পাশে অপর দুই বিন্দুতে সমান কোণ উৎপন্ন করলে, বিন্দু চারটি সমবৃত্ত হবে।
:::
::: sol
::: concept প্রমাণের কৌশল
তিনটি বিন্দু দিয়ে বৃত্ত আঁকি। চতুর্থ বিন্দুটি বৃত্তের ভেতরে বা বাইরে ধরলে যে অসম্ভব ফল আসে, তা দেখাই। তাহলে বিন্দুটি বৃত্তের ওপরেই থাকতে বাধ্য। এখানে উপপাদ্য ২১ লাগবে (এটি পরের অনুচ্ছেদে আছে): বৃত্তের একই চাপের ওপর দণ্ডায়মান বৃত্তস্থ কোণগুলো পরস্পর সমান।
:::

::: fig চিত্র: $D$ বৃত্তের ওপর নয় ধরলে দুই সম্ভাবনা
<svg viewBox="0 0 560 340" width="520" class="anim">
<circle cx="135" cy="195" r="100" class="s2"/>
<line x1="55" y1="255" x2="215" y2="255"/>
<line x1="55" y1="255" x2="58.4" y2="130.7" class="thin"/>
<line x1="215" y1="255" x2="58.4" y2="130.7" class="thin"/>
<line x1="55" y1="255" x2="158" y2="145"/>
<line x1="215" y1="255" x2="158" y2="145"/>
<circle cx="58.4" cy="130.7" r="2.5" class="dot"/>
<circle cx="158" cy="145" r="2.5" class="dot"/>
<circle cx="135" cy="255" r="2.5" class="dot s3"/>
<circle cx="167.3" cy="100.4" r="2.5" class="dot s3"/>
<line x1="135" y1="255" x2="167.3" y2="100.4" class="dash aux s3"/>
<line x1="55" y1="255" x2="167.3" y2="100.4" pathLength="1" class="draw hl s4"/>
<line x1="215" y1="255" x2="167.3" y2="100.4" pathLength="1" class="draw hl s4"/>
<text x="43.8" y="268.4" class="lbl" text-anchor="middle">A</text>
<text x="226.2" y="268.4" class="lbl" text-anchor="middle">B</text>
<text x="47.7" y="126.7" class="lbl" text-anchor="middle">C</text>
<text x="135" y="275" class="lbl s3" text-anchor="middle">M</text>
<text x="172" y="149" class="lbl" text-anchor="middle">D</text>
<text x="172.3" y="92.4" class="lbl s3" text-anchor="middle">E</text>
<text x="135" y="328" class="bn" text-anchor="middle">D বৃত্তের ভেতরে</text>
<circle cx="415" cy="195" r="100" class="s2"/>
<line x1="335" y1="255" x2="495" y2="255"/>
<line x1="335" y1="255" x2="338.4" y2="130.7" class="thin"/>
<line x1="495" y1="255" x2="338.4" y2="130.7" class="thin"/>
<line x1="335" y1="255" x2="428" y2="15"/>
<line x1="495" y1="255" x2="428" y2="15"/>
<circle cx="338.4" cy="130.7" r="2.5" class="dot"/>
<circle cx="428" cy="15" r="2.5" class="dot"/>
<circle cx="415" cy="255" r="2.5" class="dot s3"/>
<circle cx="423.6" cy="95.4" r="2.5" class="dot s3"/>
<line x1="415" y1="255" x2="428" y2="15" class="dash aux s3"/>
<line x1="335" y1="255" x2="423.6" y2="95.4" pathLength="1" class="draw hl s4"/>
<line x1="495" y1="255" x2="423.6" y2="95.4" pathLength="1" class="draw hl s4"/>
<text x="323.8" y="268.4" class="lbl" text-anchor="middle">A</text>
<text x="506.2" y="268.4" class="lbl" text-anchor="middle">B</text>
<text x="327.7" y="126.7" class="lbl" text-anchor="middle">C</text>
<text x="415" y="275" class="lbl s3" text-anchor="middle">M</text>
<text x="442" y="16" class="lbl" text-anchor="middle">D</text>
<text x="413.6" y="88.4" class="lbl s3" text-anchor="middle">E</text>
<text x="415" y="328" class="bn" text-anchor="middle">D বৃত্তের বাইরে</text>
</svg>
:::

**বিশেষ নির্বচন:** $A$ ও $B$ বিন্দুর সংযোজক রেখাংশ $AB$ তার একই পাশে $C$ ও $D$ বিন্দুতে সমান কোণ উৎপন্ন করে, অর্থাৎ $\angle ACB=\angle ADB$। প্রমাণ করতে হবে, $A,B,C,D$ সমবৃত্ত।

**অঙ্কন:** $A,B,C$ সমরেখ নয়, তাই এদের মধ্য দিয়ে একটি বৃত্ত আঁকি। মনে করি, $D$ এই বৃত্তের ওপর নয়। $AB$-এর মধ্যবিন্দু $M$ নিই; $M$ বৃত্তের ভেতরে। $D$ বাইরে হলে $MD$ রেখাংশ, আর $D$ ভেতরে হলে $MD$-এর বর্ধিতাংশ বৃত্তকে $E$ বিন্দুতে ছেদ করে। $A,E$ এবং $B,E$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AEB=\angle ACB$ | $E$ ও $C$ রেখাংশ $AB$-এর একই পাশে, তাই কোণ দুইটি একই চাপের ওপর দণ্ডায়মান বৃত্তস্থ কোণ (উপপাদ্য ২১) |
| ২. $\angle ACB=\angle ADB$ | দেওয়া আছে |
| ৩. $\therefore \angle AEB=\angle ADB$ | ধাপ ১ ও ২ |

**$D$ বৃত্তের ভেতরে হলে** ($D$ বিন্দু $M$ ও $E$-এর মাঝে):

| ধাপ | যথার্থতা |
|:---|:---|
| ৪. $\angle ADM>\angle AEM$ | $\triangle ADE$-এর বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণের চেয়ে বড় |
| ৫. $\angle BDM>\angle BEM$ | $\triangle BDE$-এ একই কারণে |
| ৬. $\angle ADB>\angle AEB$ | ধাপ ৪ ও ৫ যোগ করে |

**$D$ বৃত্তের বাইরে হলে** ($E$ বিন্দু $M$ ও $D$-এর মাঝে):

| ধাপ | যথার্থতা |
|:---|:---|
| ৭. $\angle AEM>\angle ADM$ | $\triangle ADE$-এর বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণের চেয়ে বড় |
| ৮. $\angle BEM>\angle BDM$ | $\triangle BDE$-এ একই কারণে |
| ৯. $\angle AEB>\angle ADB$ | ধাপ ৭ ও ৮ যোগ করে |

ধাপ ৬ ও ধাপ ৯ দুইটিই ধাপ ৩-এর বিরোধী। তাই $D$ বৃত্তের ভেতরে বা বাইরে থাকতে পারে না; $D$ বৃত্তটির ওপরেই অবস্থিত।

$\therefore A,B,C,D$ বিন্দু চারটি সমবৃত্ত। **(প্রমাণিত)**
:::

::: q ১০
প্রমাণ করো যে, বৃত্তের সমান সমান জ্যা-এর মধ্যবিন্দুগুলো সমবৃত্ত।
:::
::: sol
কতগুলো বিন্দু সমবৃত্ত দেখাতে হলে একটি স্থির বিন্দু থেকে তাদের দূরত্ব সমান দেখালেই চলে। এখানে স্থির বিন্দুটি বৃত্তের কেন্দ্র।

::: fig চিত্র: সমান জ্যা $AB$, $CD$, $EF$ ও তাদের মধ্যবিন্দু
<svg viewBox="0 0 320 275" width="300" class="anim">
<circle cx="160" cy="140" r="110"/>
<circle cx="160" cy="140" r="2.5" class="dot"/>
<text x="172" y="159" class="lbl" text-anchor="middle">O</text>
<line x1="233.1" y1="222.2" x2="73.7" y2="208.2" pathLength="1" class="draw s1"/>
<text x="242.4" y="237.6" class="lbl s1" text-anchor="middle">A</text>
<text x="62.7" y="221.9" class="lbl s1" text-anchor="middle">B</text>
<line x1="160" y1="140" x2="153.4" y2="215.2" pathLength="1" class="draw s2 aux"/>
<path d="M 154.3 205.2 L 164.3 206.1 L 163.4 216.1" class="thin s2"/>
<circle cx="153.4" cy="215.2" r="2.5" class="dot s2"/>
<text x="152.3" y="233.2" class="lbl s2" text-anchor="middle">P</text>
<line x1="203.6" y1="39" x2="258.3" y2="189.4" pathLength="1" class="draw s1"/>
<text x="209.1" y="31.1" class="lbl s1" text-anchor="middle">C</text>
<text x="270.8" y="200.6" class="lbl s1" text-anchor="middle">D</text>
<line x1="160" y1="140" x2="230.9" y2="114.2" pathLength="1" class="draw s2 aux"/>
<path d="M 221.5 117.6 L 218.1 108.2 L 227.5 104.8" class="thin s2"/>
<circle cx="230.9" cy="114.2" r="2.5" class="dot s2"/>
<text x="243.2" y="114.7" class="lbl s2" text-anchor="middle">Q</text>
<line x1="50.7" y1="152.8" x2="153.6" y2="30.2" pathLength="1" class="draw s1"/>
<text x="36.8" y="159.4" class="lbl s1" text-anchor="middle">E</text>
<text x="152.8" y="21.2" class="lbl s1" text-anchor="middle">F</text>
<line x1="160" y1="140" x2="102.2" y2="91.5" pathLength="1" class="draw s2 aux"/>
<path d="M 109.8 97.9 L 103.4 105.6 L 95.7 99.1" class="thin s2"/>
<circle cx="102.2" cy="91.5" r="2.5" class="dot s2"/>
<text x="92.2" y="88.1" class="lbl s2" text-anchor="middle">R</text>
<circle cx="160" cy="140" r="75.5" class="hl dash s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট বৃত্তে $AB=CD=EF$ তিনটি সমান জ্যা (ব্যাস নয়)। এদের মধ্যবিন্দু যথাক্রমে $P,Q,R$। প্রমাণ করতে হবে, $P,Q,R$ সমবৃত্ত।

**অঙ্কন:** $O,P$; $O,Q$ এবং $O,R$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OP\perp AB$, $OQ\perp CD$, $OR\perp EF$ | কেন্দ্র ও ব্যাস ভিন্ন জ্যা-এর মধ্যবিন্দুর সংযোজক রেখাংশ জ্যা-এর ওপর লম্ব (উপপাদ্য ১৭) |
| ২. $OP,OQ,OR$ কেন্দ্র থেকে জ্যা তিনটির দূরত্ব | ধাপ ১ |
| ৩. $OP=OQ=OR$ | বৃত্তের সকল সমান জ্যা কেন্দ্র থেকে সমদূরবর্তী (উপপাদ্য ১৮) |
| ৪. $O$-কে কেন্দ্র করে $OP$ ব্যাসার্ধের বৃত্ত $P,Q,R$ দিয়ে যায় | ধাপ ৩ |

সমান জ্যা আরও বেশি থাকলেও একই যুক্তিতে প্রতিটির মধ্যবিন্দু ঐ একই বৃত্তের ওপর থাকবে।

$\therefore$ বৃত্তের সমান সমান জ্যা-এর মধ্যবিন্দুগুলো সমবৃত্ত। **(প্রমাণিত)**

::: tip
সমান জ্যাগুলো ব্যাস হলে সবার মধ্যবিন্দু একটিই — কেন্দ্র $O$। তাই প্রমাণে ব্যাস ভিন্ন জ্যা ধরা হয়েছে।
:::
:::

::: q ১১
দেখাও যে, ব্যাসের দুই প্রান্ত থেকে তার বিপরীত দিকে দুইটি সমান্তরাল জ্যা আঁকলে তারা সমান হয়।
:::
::: sol
::: fig চিত্র: ব্যাস $AB$-এর বিপরীত দিকে $AC\parallel BD$
<svg viewBox="0 0 320 275" width="300" class="anim">
<circle cx="160" cy="140" r="110"/>
<line x1="50" y1="140" x2="270" y2="140"/>
<circle cx="160" cy="140" r="2.5" class="dot"/>
<text x="151" y="159" class="lbl" text-anchor="middle">O</text>
<text x="36" y="145" class="lbl" text-anchor="middle">A</text>
<text x="284" y="145" class="lbl" text-anchor="middle">B</text>
<line x1="50" y1="140" x2="197.6" y2="36.6" pathLength="1" class="draw s1"/>
<line x1="270" y1="140" x2="122.4" y2="243.4" pathLength="1" class="draw s1"/>
<text x="202.4" y="28.5" class="lbl s1" text-anchor="middle">C</text>
<text x="117.6" y="261.5" class="lbl s1" text-anchor="middle">D</text>
<line x1="160" y1="140" x2="123.8" y2="88.3" pathLength="1" class="draw s2 aux"/>
<line x1="160" y1="140" x2="196.2" y2="191.7" pathLength="1" class="draw s2 aux"/>
<path d="M 129.5 96.5 L 137.7 90.8 L 132 82.6" class="thin s2"/>
<path d="M 190.5 183.5 L 182.3 189.2 L 188 197.4" class="thin s2"/>
<text x="115.8" y="81.3" class="lbl s2" text-anchor="middle">E</text>
<text x="204.2" y="209.7" class="lbl s2" text-anchor="middle">F</text>
<path d="M 78 140 A 28 28 0 0 0 72.9 123.9" class="arc s3"/>
<path d="M 242 140 A 28 28 0 0 0 247.1 156.1" class="arc s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট বৃত্তে $AB$ ব্যাস। $A$ ও $B$ থেকে $AB$-এর বিপরীত দিকে $AC$ ও $BD$ দুইটি জ্যা এবং $AC\parallel BD$। দেখাতে হবে, $AC=BD$।

**অঙ্কন:** $O$ থেকে $AC$ ও $BD$-এর ওপর যথাক্রমে $OE$ ও $OF$ লম্ব আঁকি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle OAE=\angle OBF$ | $AC\parallel BD$ এবং $AB$ ছেদক; একান্তর কোণ সমান |
| ২. $\angle OEA=\angle OFB=90^\circ$ | $OE\perp AC$, $OF\perp BD$ (অঙ্কন) |
| ৩. $OA=OB$ | একই বৃত্তের ব্যাসার্ধ |
| ৪. $\triangle OAE\cong\triangle OBF$ | কোণ-কোণ-বাহু সর্বসমতা (ধাপ ১, ২ ও ৩) |
| ৫. $OE=OF$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |
| ৬. $AC=BD$ | কেন্দ্র থেকে সমদূরবর্তী সকল জ্যা পরস্পর সমান (উপপাদ্য ১৯) |

$\therefore$ জ্যা দুইটি সমান। **(দেখানো হলো)**

::: tip
এটি ৬ নম্বর প্রশ্নের বিপরীত: সেখানে জ্যা সমান দেওয়া ছিল, সমান্তরাল দেখাতে হয়েছিল।
:::
:::

::: q ১২
প্রমাণ করো যে, কোনো বৃত্তের দুইটি জ্যা পরস্পরকে সমদ্বিখণ্ডিত করলে এদের ছেদবিন্দু বৃত্তটির কেন্দ্র হবে।
:::
::: sol
এখানেও বিরোধ পদ্ধতি: ছেদবিন্দুটি কেন্দ্র নয় ধরে অসম্ভব ফলে পৌঁছাব।

::: fig চিত্র: ছেদবিন্দু $E$ ও কেন্দ্র $O$ ভিন্ন — এটি শুধু ধরে নেওয়া অবস্থা
<svg viewBox="0 0 320 275" width="300" class="anim">
<circle cx="160" cy="140" r="110"/>
<line x1="67.3" y1="199.2" x2="269.9" y2="144.9" pathLength="1" class="draw s1"/>
<line x1="208" y1="239" x2="171.3" y2="30.6" pathLength="1" class="draw s1"/>
<text x="55.5" y="211.8" class="lbl s1" text-anchor="middle">A</text>
<text x="283.9" y="150.6" class="lbl s1" text-anchor="middle">B</text>
<text x="214.2" y="256.5" class="lbl s1" text-anchor="middle">C</text>
<text x="172.7" y="21.7" class="lbl s1" text-anchor="middle">D</text>
<circle cx="195" cy="165" r="2.5" class="dot s1"/>
<text x="209" y="180" class="lbl s1" text-anchor="middle">E</text>
<circle cx="160" cy="140" r="2.5" class="dot s2"/>
<text x="150" y="135" class="lbl s2" text-anchor="middle">O</text>
<line x1="160" y1="140" x2="195" y2="165" class="dash hl s2"/>
</svg>
:::

**বিশেষ নির্বচন:** একটি বৃত্তে $AB$ ও $CD$ জ্যা দুইটি পরস্পরকে $E$ বিন্দুতে সমদ্বিখণ্ডিত করে, অর্থাৎ $AE=BE$ এবং $CE=DE$। প্রমাণ করতে হবে, $E$ বৃত্তটির কেন্দ্র।

**অঙ্কন:** মনে করি, $E$ কেন্দ্র নয়; কেন্দ্র অন্য একটি বিন্দু $O$। $O,E$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB$ ও $CD$ কোনোটিই ব্যাস নয় | ব্যাসের মধ্যবিন্দু কেন্দ্র; কিন্তু এদের মধ্যবিন্দু $E$, যা কেন্দ্র নয় (ধরে নেওয়া) |
| ২. $OE\perp AB$, তাই $\angle OEB=90^\circ$ | $E$, $AB$-এর মধ্যবিন্দু (উপপাদ্য ১৭) |
| ৩. $OE\perp CD$, তাই $\angle OED=90^\circ$ | $E$, $CD$-এর মধ্যবিন্দু (উপপাদ্য ১৭) |
| ৪. $AB$ ও $CD$ দুইটি ভিন্ন রেখাই $E$ বিন্দুতে $OE$-এর ওপর লম্ব | ধাপ ২ ও ৩ |
| ৫. ধাপ ৪ অসম্ভব | কোনো রেখার একটি বিন্দুতে তার ওপর একটিমাত্র লম্ব আঁকা যায় |

সুতরাং $E$ কেন্দ্র নয় — এই ধারণাটি ভুল।

$\therefore$ জ্যা দুইটির ছেদবিন্দু $E$-ই বৃত্তটির কেন্দ্র। **(প্রমাণিত)**
:::
