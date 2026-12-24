### রেখা প্রতিসমতা ও ঘূর্ণন প্রতিসমতা

একটি চিত্রে দুই ধরনের প্রতিসমতার শুধু একটি থাকতে পারে, দুটিই থাকতে পারে, আবার কোনোটিই না-ও থাকতে পারে।

::: fig চিত্র: প্রতিসমতার চার রকম অবস্থা (নীল ড্যাশ রেখা = প্রতিসাম্য রেখা, কমলা তীর = ঘূর্ণন)
<svg viewBox="0 0 600 166" width="540" class="anim">
<polygon points="75,18 38,112 112,112" class="fillB sB"/>
<line x1="75" y1="6" x2="75" y2="122" class="dash aux s1"/>
<text x="75" y="136" class="bn b" text-anchor="middle">সমদ্বিবাহু ত্রিভুজ</text>
<text x="75" y="157" class="bn tB" text-anchor="middle">শুধু রেখা</text>
<polygon points="172,100 248,100 278,32 202,32" class="fillD sD"/>
<circle cx="225" cy="66" r="2.8" class="dot s2"/>
<path d="M241.7 63 A17 17 0 0 0 208.3 63" class="arc arrow s2"/>
<path d="M208.3 69 A17 17 0 0 0 241.7 69" class="arc arrow s2"/>
<text x="225" y="136" class="bn b" text-anchor="middle">সামান্তরিক</text>
<text x="225" y="157" class="bn tD" text-anchor="middle">শুধু ঘূর্ণন</text>
<rect x="337" y="28" width="76" height="76" class="fillC sC"/>
<line x1="425" y1="66" x2="325" y2="66" class="dash aux s3"/>
<line x1="418.8" y1="22.2" x2="331.2" y2="109.8" class="dash aux s3"/>
<line x1="375" y1="16" x2="375" y2="116" class="dash aux s3"/>
<line x1="331.2" y1="22.2" x2="418.8" y2="109.8" class="dash aux s3"/>
<circle cx="375" cy="66" r="2.8" class="dot s3"/>
<path d="M387.9 50.7 A20 20 0 0 0 362.1 50.7" class="arc arrow s3"/>
<text x="375" y="136" class="bn b" text-anchor="middle">বর্গ</text>
<text x="375" y="157" class="bn tC" text-anchor="middle">দুটিই</text>
<polygon points="478,112 572,112 545,28" class="fillGray"/>
<text x="525" y="136" class="bn b" text-anchor="middle">বিষমবাহু ত্রিভুজ</text>
<text x="525" y="157" class="bn tR" text-anchor="middle">কোনোটিই নয়</text>
</svg>
:::

::: compare দুই প্রতিসমতার তুলনা
| বিষয় | রেখা প্রতিসমতা | ঘূর্ণন প্রতিসমতা |
|---|---|---|
| কী করি | রেখা বরাবর ভাঁজ বা প্রতিফলন | বিন্দুর সাপেক্ষে ঘোরানো |
| কী স্থির থাকে | প্রতিসাম্য রেখা | ঘূর্ণন কেন্দ্র |
| কী গুনি | প্রতিসাম্য রেখার সংখ্যা | মাত্রা |
| না থাকলে | রেখার সংখ্যা $0$ | মাত্রা $1$ |
| বর্গের বেলায় | $4$টি রেখা | মাত্রা $4$ |
:::

বর্গে দুটিই আছে। প্রতিসাম্য রেখা $4$টি (দুটি কর্ণ বরাবর এবং দুটি বিপরীত বাহুর মধ্যবিন্দুর সংযোজক বরাবর), আর ঘূর্ণন প্রতিসমতার মাত্রাও $4$।

::: example উদাহরণ (অতিরিক্ত): শুধু ঘূর্ণন প্রতিসমতা
$ABCD$ একটি সামান্তরিক, যা আয়ত বা রম্বস নয়। এর দুই ধরনের প্রতিসমতা যাচাই করো।

::: sol
::: fig চিত্র: কর্ণের ছেদবিন্দু $O$-এর সাপেক্ষে সামান্তরিকের অর্ধ ঘূর্ণন
<svg viewBox="0 0 430 140" width="390" class="anim">
<polygon points="30,108 140,108 180,32 70,32" class="fillD sD s1"/>
<line x1="30" y1="108" x2="180" y2="32" class="dash thin s1"/>
<line x1="140" y1="108" x2="70" y2="32" class="dash thin s1"/>
<circle cx="105" cy="70" r="2.8" class="dot s1"/>
<text x="21" y="125.5" class="lbl tB b s1" text-anchor="middle">A</text>
<text x="149" y="125.5" class="lbl s1" text-anchor="middle">B</text>
<text x="189" y="27.5" class="lbl s1" text-anchor="middle">C</text>
<text x="61" y="27.5" class="lbl s1" text-anchor="middle">D</text>
<text x="105" y="92.5" class="lbl s1" text-anchor="middle">O</text>
<polygon points="250,108 360,108 400,32 290,32" class="fillD sD s4"/>
<line x1="250" y1="108" x2="400" y2="32" class="dash thin s4"/>
<line x1="360" y1="108" x2="290" y2="32" class="dash thin s4"/>
<circle cx="325" cy="70" r="2.8" class="dot s4"/>
<text x="241" y="125.5" class="lbl s4" text-anchor="middle">C</text>
<text x="369" y="125.5" class="lbl s4" text-anchor="middle">D</text>
<text x="409" y="27.5" class="lbl tB b s4" text-anchor="middle">A</text>
<text x="281" y="27.5" class="lbl s4" text-anchor="middle">B</text>
<text x="325" y="92.5" class="lbl s4" text-anchor="middle">O</text>
<path d="M196 70 H234" class="sB arrow s2"/>
<text x="215" y="60" class="num tB s2" text-anchor="middle">180°</text>
</svg>
:::

**ঘূর্ণন:** সামান্তরিকের কর্ণদ্বয় পরস্পরকে সমদ্বিখণ্ডিত করে, তাই $OA=OC$ এবং $OB=OD$। $O$-এর সাপেক্ষে $180^\circ$ ঘোরালে $A$ যায় $C$-তে, $C$ যায় $A$-তে, $B$ যায় $D$-তে এবং $D$ যায় $B$-তে। ফলে চিত্রটি মিলে যায়।

কর্ণ দুটি অসমান (আয়ত নয়) বলে $OA\neq OB$; তাই অন্য কোনো ছোট কোণে $A$ শীর্ষটি $B$ বা $D$ শীর্ষের জায়গায় বসতে পারে না। অতএব মাত্রা $=360^\circ\div180^\circ=2$।

**রেখা:** যে রেখা বরাবরই ভাঁজ করা হোক, দুই অংশ মেলে না, তাই প্রতিসাম্য রেখা $0$টি।

**উত্তর:** শুধু ঘূর্ণন প্রতিসমতা আছে, মাত্রা $2$।
:::
:::

::: tip রেখা গুনেই মাত্রা
কোনো চিত্রে ঠিক $n$টি প্রতিসাম্য রেখা থাকলে ($n\geq1$) তার ঘূর্ণন প্রতিসমতার মাত্রাও $n$। যেমন সমবাহু ত্রিভুজে $3$ ও $3$, বর্গে $4$ ও $4$, সমদ্বিবাহু (সমবাহু নয়) ত্রিভুজে $1$ ও $1$। তবে প্রতিসাম্য রেখা $0$টি হলে এই নিয়ম খাটে না; তখন চিত্র ঘুরিয়েই দেখতে হবে। যেমন সামান্তরিকে রেখা $0$, মাত্রা $2$।
:::

### বৃত্ত: আদর্শ প্রতিসম চিত্র

::: concept যেভাবেই ঘোরাও, একই
একটি একরঙা গোল থালা তার কেন্দ্রের সাপেক্ষে $1^\circ$, $37^\circ$ বা $200^\circ$ ঘোরাও, কিছুই বোঝা যায় না। কারণ পরিধির সব বিন্দু কেন্দ্র থেকে সমান দূরে, তাই ঘোরার পরেও প্রতিটি বিন্দু পরিধিতেই থাকে।
:::

::: fig চিত্র: বৃত্তের দুই রকম অসীম প্রতিসমতা
<svg viewBox="0 0 390 204" width="370" class="anim">
<circle cx="95" cy="92" r="66" class="fillA sA"/>
<line x1="175" y1="92" x2="15" y2="92" class="dash aux thin s1"/>
<line x1="172.3" y1="71.3" x2="17.7" y2="112.7" class="dash aux thin s1"/>
<line x1="164.3" y1="52" x2="25.7" y2="132" class="dash aux thin s1"/>
<line x1="151.6" y1="35.4" x2="38.4" y2="148.6" class="dash aux thin s2"/>
<line x1="135" y1="22.7" x2="55" y2="161.3" class="dash aux thin s2"/>
<line x1="115.7" y1="14.7" x2="74.3" y2="169.3" class="dash aux thin s2"/>
<line x1="95" y1="12" x2="95" y2="172" class="dash aux thin s3"/>
<line x1="74.3" y1="14.7" x2="115.7" y2="169.3" class="dash aux thin s3"/>
<line x1="55" y1="22.7" x2="135" y2="161.3" class="dash aux thin s3"/>
<line x1="38.4" y1="35.4" x2="151.6" y2="148.6" class="dash aux thin s4"/>
<line x1="25.7" y1="52" x2="164.3" y2="132" class="dash aux thin s4"/>
<line x1="17.7" y1="71.3" x2="172.3" y2="112.7" class="dash aux thin s4"/>
<circle cx="95" cy="92" r="3" class="dot"/>
<text x="95" y="192" class="bn" text-anchor="middle">অসংখ্য প্রতিসাম্য রেখা</text>
<circle cx="295" cy="92" r="66" class="fillC sC"/>
<g><line x1="295" y1="92" x2="361" y2="92" class="dash sG"/><circle cx="361" cy="92" r="4.5" class="fillRed nostroke"/><animateTransform attributeName="transform" type="rotate" from="0 295 92" to="-360 295 92" dur="9s" repeatCount="indefinite"/></g>
<line x1="295" y1="92" x2="335.6" y2="40" class="dash sG s5"/>
<circle cx="335.6" cy="40" r="4.5" class="fillGold s5"/>
<path d="M321 90.6 A26 26 0 0 0 313.1 73.3" class="arc arrow s5"/>
<text x="332.2" y="80.2" class="lbl tB s5" text-anchor="middle">θ</text>
<circle cx="295" cy="92" r="3" class="dot"/>
<text x="295" y="192" class="bn" text-anchor="middle">যেকোনো কোণেই মিলে যায়</text>
</svg>
:::

::: formula বৃত্তের প্রতিসমতা
- কেন্দ্রের সাপেক্ষে যেকোনো কোণে, যেকোনো দিকে ঘোরালে বৃত্ত মিলে যায়। তাই **ঘূর্ণন প্রতিসমতার মাত্রা অসীম**।
- কেন্দ্রগামী প্রত্যেক রেখা বৃত্তের প্রতিসাম্য রেখা। তাই **প্রতিসাম্য রেখা অসংখ্য**।
:::

### ইংরেজি বর্ণের প্রতিসমতা

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৮২)
ইংরেজি বর্ণ $\mathrm{Z, H, O, E, C}$-এর রেখা প্রতিসমতা ও ঘূর্ণন প্রতিসমতা নির্ধারণ করে সারণিটি পূরণ করো। ($\mathrm Z$-এর সারিটি পাঠ্যবইয়ে করা আছে।)

::: sol
::: fig চিত্র: বর্ণগুলোর প্রতিসাম্য রেখা (কমলা ড্যাশ) ও ঘূর্ণন কেন্দ্র (লাল বিন্দু)
<svg viewBox="0 0 600 168" width="540" class="anim">
<polyline points="34,30 86,30 34,102 86,102" class="thick sA"/>
<polyline points="153,30 153,102" class="thick sA"/>
<polyline points="207,30 207,102" class="thick sA"/>
<polyline points="153,66 207,66" class="thick sA"/>
<ellipse cx="300" cy="66" rx="28" ry="36" class="thick sA"/>
<polyline points="443,30 397,30 397,102 443,102" class="thick sA"/>
<polyline points="397,66 438,66" class="thick sA"/>
<path d="M566.1 38.4 A36 36 0 1 0 566.1 93.6" class="thick sA"/>
<line x1="180" y1="14" x2="180" y2="118" class="dash hl s1"/>
<line x1="300" y1="14" x2="300" y2="118" class="dash hl s1"/>
<line x1="132" y1="66" x2="228" y2="66" class="dash hl s2"/>
<line x1="252" y1="66" x2="348" y2="66" class="dash hl s2"/>
<line x1="372" y1="66" x2="468" y2="66" class="dash hl s2"/>
<line x1="492" y1="66" x2="588" y2="66" class="dash hl s2"/>
<circle cx="60" cy="66" r="3.6" class="fillRed nostroke s3"/>
<circle cx="180" cy="66" r="3.6" class="fillRed nostroke s3"/>
<circle cx="300" cy="66" r="3.6" class="fillRed nostroke s3"/>
<text x="60" y="140" class="bn tB s4" text-anchor="middle">রেখা ০</text>
<text x="60" y="160" class="bn tA b s4" text-anchor="middle">মাত্রা ২</text>
<text x="180" y="140" class="bn tB s4" text-anchor="middle">রেখা ২</text>
<text x="180" y="160" class="bn tA b s4" text-anchor="middle">মাত্রা ২</text>
<text x="300" y="140" class="bn tB s4" text-anchor="middle">রেখা ২</text>
<text x="300" y="160" class="bn tA b s4" text-anchor="middle">মাত্রা ২</text>
<text x="420" y="140" class="bn tB s4" text-anchor="middle">রেখা ১</text>
<text x="420" y="160" class="bn tA b s4" text-anchor="middle">মাত্রা ১</text>
<text x="540" y="140" class="bn tB s4" text-anchor="middle">রেখা ১</text>
<text x="540" y="160" class="bn tA b s4" text-anchor="middle">মাত্রা ১</text>
</svg>
:::

- $\mathrm Z$: কোনো ভাঁজে মেলে না, কিন্তু $180^\circ$ ঘোরালে মেলে।
- $\mathrm H$: খাড়া ও আনুভূমিক দুই মাঝরেখাতেই ভাঁজ মেলে; $180^\circ$ ঘোরালেও মেলে।
- $\mathrm O$: ছাপার অক্ষরটি উপবৃত্তের মতো লম্বাটে, তাই $\mathrm H$-এর মতোই $2$টি রেখা ও মাত্রা $2$।
- $\mathrm E$ ও $\mathrm C$: শুধু আনুভূমিক মাঝরেখায় ভাঁজ মেলে। $180^\circ$ ঘোরালে খোলা মুখ ডান থেকে বামে চলে যায়, তাই পূর্ণ ঘূর্ণন ছাড়া মেলে না।

| বর্ণ | রেখা প্রতিসমতা | প্রতিসাম্য রেখার সংখ্যা | ঘূর্ণন প্রতিসমতা | ঘূর্ণন প্রতিসমতার মাত্রা |
|---|---|---|---|---|
| $\mathrm Z$ | নেই | $0$ | হ্যাঁ | $2$ |
| $\mathrm H$ | হ্যাঁ | $2$ | হ্যাঁ | $2$ |
| $\mathrm O$ | হ্যাঁ | $2$ | হ্যাঁ | $2$ |
| $\mathrm E$ | হ্যাঁ | $1$ | নেই | $1$ |
| $\mathrm C$ | হ্যাঁ | $1$ | নেই | $1$ |

**টীকা:** $\mathrm O$-কে নিখুঁত বৃত্ত হিসেবে আঁকলে প্রতিসাম্য রেখা অসংখ্য এবং মাত্রা অসীম হবে। উত্তরে কোন আকৃতি ধরেছ, তা এক কথায় লিখে দাও। আর $\mathrm E$ ও $\mathrm C$-এর মাত্রা $1$, যা সব চিত্রেরই থাকে; তাই ঘূর্ণন প্রতিসমতার ঘরে «নেই» লেখা হয়েছে।
:::
:::

::: warn
$\mathrm Z$-কে মাঝখানে ভাঁজ করলে মিলবে মনে হতে পারে, কিন্তু মেলে না। দুই ভাগ সর্বসম হলেই রেখাটি প্রতিসাম্য রেখা হয় না; এক ভাগকে অন্য ভাগের **প্রতিবিম্ব** হতে হবে।
:::
