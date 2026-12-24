## ৪.৩ বৃত্তসংক্রান্ত সম্পাদ্য

::: concept কেন্দ্র পেলেই বৃত্ত পাওয়া গেল
কম্পাস দিয়ে বৃত্ত আঁকতে দুটি জিনিস লাগে: কাঁটাটি কোথায় বসবে (**কেন্দ্র**) আর কম্পাস কতটা খুলবে (**ব্যাসার্ধ**)। বৃত্তটি কোন বিন্দু দিয়ে যাবে তা জানা থাকলে, কেন্দ্র থেকে সেই বিন্দু পর্যন্ত কম্পাস খুললেই ব্যাসার্ধ হয়ে যায়। তাই প্রায় সব ক্ষেত্রে আসল কাজ একটাই — **কেন্দ্র খুঁজে বের করা**।

কেন্দ্র খোঁজার কৌশল: প্রতিটি শর্ত কেন্দ্রকে একটি রেখার (বা বৃত্তচাপের) উপর আটকে রাখে। দুটি শর্তের দুটি রেখা যেখানে ছেদ করে, কেন্দ্র সেখানেই।
:::

::: steps বৃত্ত আঁকার সাধারণ কৌশল
1. **শর্ত দুটি আলাদা করো:** কোন বিন্দু দিয়ে যাবে, কাকে কোথায় স্পর্শ করবে, ব্যাসার্ধ বা কেন্দ্র সম্পর্কে কী বলা আছে।
2. **প্রতি শর্তে একটি রেখা আঁকো:** যে রেখা বা চাপের উপর কেন্দ্র থাকতেই হবে।
3. **ছেদবিন্দু নাও:** রেখা দুটির ছেদবিন্দুই কেন্দ্র $O$।
4. **বৃত্ত আঁকো:** $O$ থেকে জানা বিন্দু পর্যন্ত দূরত্ব ব্যাসার্ধ নাও।
:::

### দরকারি পূর্বজ্ঞান

::: formula তিনটি তথ্য, যা সব প্রমাণে লাগবে
1. **লম্বদ্বিখণ্ডক:** কোনো রেখাংশের লম্বদ্বিখণ্ডকের প্রতিটি বিন্দু রেখাংশটির দুই প্রান্ত থেকে সমদূরবর্তী; আবার দুই প্রান্ত থেকে সমদূরবর্তী প্রতিটি বিন্দু লম্বদ্বিখণ্ডকের উপর থাকে। তাই বৃত্তের যেকোনো **জ্যা-এর লম্বদ্বিখণ্ডক কেন্দ্রগামী**।
2. **স্পর্শক:** স্পর্শবিন্দুতে আঁকা ব্যাসার্ধ স্পর্শকের উপর লম্ব। বিপরীতভাবে, ব্যাসার্ধের প্রান্তবিন্দুতে ব্যাসার্ধের উপর আঁকা লম্ব বৃত্তটির স্পর্শক।
3. **দুই বৃত্তের স্পর্শ:** দুটি বৃত্ত পরস্পরকে স্পর্শ করলে স্পর্শবিন্দুটি কেন্দ্র দুটির সংযোজক রেখার উপর (প্রয়োজনে বর্ধিত অংশে) থাকে।
:::

::: fig চিত্র: তিনটি দরকারি তথ্য
<svg viewBox="0 0 560 210" width="540" class="anim">
<circle cx="90" cy="95" r="66" class="fillA"/>
<line x1="35.9" y1="132.9" x2="144.1" y2="132.9"/>
<line x1="90" y1="50" x2="90" y2="185" pathLength="1" class="draw aux s2"/>
<path d="M99 132.9 L99 123.9 L90 123.9" class="thin s2"/>
<line x1="63" y1="137.9" x2="63" y2="127.9" class="thin s2"/>
<line x1="117" y1="137.9" x2="117" y2="127.9" class="thin s2"/>
<line x1="90" y1="95" x2="35.9" y2="132.9" class="dash thin s3"/>
<line x1="90" y1="95" x2="144.1" y2="132.9" class="dash thin s3"/>
<circle cx="90" cy="95" r="2.5" class="dot"/>
<circle cx="35.9" cy="132.9" r="2.5" class="dot"/>
<circle cx="144.1" cy="132.9" r="2.5" class="dot"/>
<text x="101" y="92" class="lbl" text-anchor="middle">O</text>
<text x="24.9" y="140.9" class="lbl" text-anchor="middle">A</text>
<text x="155.1" y="140.9" class="lbl" text-anchor="middle">B</text>
<text x="99" y="146.9" class="lbl s2" text-anchor="middle">M</text>
<text x="90" y="206" class="bn" text-anchor="middle">(১) জ্যা-এর লম্বদ্বিখণ্ডক</text>
<circle cx="278" cy="95" r="66" class="fillC"/>
<line x1="197" y1="161" x2="359" y2="161" pathLength="1" class="draw hl s4"/>
<line x1="278" y1="95" x2="278" y2="161" pathLength="1" class="draw aux s5"/>
<path d="M287 161 L287 152 L278 152" class="thin s5"/>
<circle cx="278" cy="95" r="2.5" class="dot"/>
<circle cx="278" cy="161" r="2.5" class="dot s4"/>
<text x="278" y="87" class="lbl" text-anchor="middle">O</text>
<text x="278" y="177" class="lbl s4" text-anchor="middle">P</text>
<text x="363" y="155" class="lbl s4" text-anchor="middle">T</text>
<text x="278" y="206" class="bn" text-anchor="middle">(২) ব্যাসার্ধ ⊥ স্পর্শক</text>
<circle cx="426" cy="95" r="51" class="fillB"/>
<circle cx="510" cy="95" r="33" class="fillA"/>
<line x1="477" y1="29" x2="477" y2="161" class="dash hl s6"/>
<line x1="426" y1="95" x2="510" y2="95" pathLength="1" class="draw aux s7"/>
<path d="M484 95 L484 88 L477 88" class="thin s7"/>
<circle cx="426" cy="95" r="2.5" class="dot"/>
<circle cx="477" cy="95" r="2.5" class="dot"/>
<circle cx="510" cy="95" r="2.5" class="dot"/>
<text x="417" y="89" class="lbl" text-anchor="middle">C</text>
<text x="464" y="89" class="lbl" text-anchor="middle">P</text>
<text x="518" y="87" class="lbl" text-anchor="middle">O</text>
<text x="462" y="206" class="bn" text-anchor="middle">(৩) স্পর্শবিন্দু কেন্দ্ররেখায়</text>
</svg>
:::

**কেন সত্য?**

- **(১)** লম্বদ্বিখণ্ডকের বিন্দু কেন সমদূরবর্তী, তা ৪.১-এ দেখানো হয়েছে। এবার বিপরীত কথাটি। $M$ যদি $AB$-এর মধ্যবিন্দু হয় এবং $AB$ জ্যা হয়, তবে $OA=OB$ (একই বৃত্তের ব্যাসার্ধ), $AM=BM$ ও $OM$ সাধারণ বাহু; তিন বাহু সমান বলে ত্রিভুজ দুটি সর্বসম। তাই $\angle OMA=\angle OMB$, আর এরা রৈখিক যুগল বলে প্রতিটি $90^\circ$। অর্থাৎ $OM$-ই $AB$-এর লম্বদ্বিখণ্ডক, তাই জ্যা-এর লম্বদ্বিখণ্ডক কেন্দ্রগামী। ($AB$ ব্যাস হলে $M$ ও $O$ একই বিন্দু, তখন কথাটি স্পষ্ট।)
- **(২)** স্পর্শকের $P$ ছাড়া অন্য সব বিন্দু বৃত্তের বাইরে, অর্থাৎ $O$ থেকে $OP$-এর চেয়ে বেশি দূরে। তাই $OP$-ই $O$ থেকে স্পর্শকের ক্ষুদ্রতম দূরত্ব; আর ক্ষুদ্রতম দূরত্ব হলো লম্ব-দূরত্ব।
- **(৩)** স্পর্শবিন্দু $P$-তে দুই বৃত্তের একটিই সাধারণ স্পর্শক। $CP$ ও $OP$ দুটিই $P$ বিন্দুতে সেই স্পর্শকের উপর লম্ব। কোনো রেখার একটি বিন্দুতে একটিই লম্ব আঁকা যায়, তাই $C$, $P$, $O$ একই সরলরেখায়।

নিচের সম্পাদ্যগুলোতে কম্পাস-রুলারের দুটি কাজ বারবার লাগবে; একবার ঝালিয়ে নাও।

::: fig চিত্র: লম্বদ্বিখণ্ডক এবং রেখার উপরের বিন্দুতে লম্ব আঁকার পদ্ধতি
<svg viewBox="0 0 540 250" width="520" class="anim">
<line x1="64" y1="120" x2="196" y2="120"/>
<circle cx="64" cy="120" r="2.5" class="dot"/>
<circle cx="196" cy="120" r="2.5" class="dot"/>
<text x="52" y="125" class="lbl" text-anchor="middle">A</text>
<text x="208" y="125" class="lbl" text-anchor="middle">B</text>
<path d="M139.6 58.2 A97.7 97.7 0 0 0 119 39.3" pathLength="1" class="draw arc s1"/>
<path d="M141 39.3 A97.7 97.7 0 0 0 120.4 58.2" pathLength="1" class="draw arc s2"/>
<path d="M119 200.7 A97.7 97.7 0 0 0 139.6 181.8" pathLength="1" class="draw arc s1"/>
<path d="M120.4 181.8 A97.7 97.7 0 0 0 141 200.7" pathLength="1" class="draw arc s2"/>
<line x1="130" y1="27" x2="130" y2="213" pathLength="1" class="draw aux s3"/>
<path d="M139 120 L139 111 L130 111" class="thin s3"/>
<line x1="97" y1="125" x2="97" y2="115" class="thin s3"/>
<line x1="163" y1="125" x2="163" y2="115" class="thin s3"/>
<text x="148" y="42" class="lbl s2" text-anchor="middle">C</text>
<text x="148" y="206" class="lbl s2" text-anchor="middle">D</text>
<text x="119" y="135" class="lbl s3" text-anchor="middle">M</text>
<text x="130" y="240" class="bn" text-anchor="middle">লম্বদ্বিখণ্ডক আঁকা</text>
<line x1="309" y1="165" x2="501" y2="165"/>
<circle cx="405" cy="165" r="2.5" class="dot"/>
<text x="405" y="182" class="lbl" text-anchor="middle">A</text>
<text x="501" y="157" class="lbl" text-anchor="middle">B</text>
<path d="M452.5 171.7 A48 48 0 1 0 357.5 171.7" pathLength="1" class="draw arc s4"/>
<circle cx="357" cy="165" r="2.5" class="dot s4"/>
<circle cx="453" cy="165" r="2.5" class="dot s4"/>
<text x="348" y="181" class="lbl s4" text-anchor="middle">E</text>
<text x="462" y="181" class="lbl s4" text-anchor="middle">F</text>
<path d="M416.9 82.4 A102 102 0 0 0 392.2 69.3" pathLength="1" class="draw arc s5"/>
<path d="M417.8 69.3 A102 102 0 0 0 393.1 82.4" pathLength="1" class="draw arc s6"/>
<text x="425" y="71" class="lbl s6" text-anchor="middle">C</text>
<line x1="405" y1="165" x2="405" y2="45" pathLength="1" class="draw aux s7"/>
<path d="M414 165 L414 156 L405 156" class="thin s7"/>
<text x="405" y="240" class="bn" text-anchor="middle">রেখার A বিন্দুতে লম্ব আঁকা</text>
</svg>
:::

::: cards দুটি মৌলিক অঙ্কন
- **$AB$-এর লম্বদ্বিখণ্ডক**
  $A$ ও $B$-কে কেন্দ্র করে $AB$-এর অর্ধেকের বেশি একই ব্যাসার্ধে দুই পাশে চাপ আঁকো। চাপগুলোর ছেদবিন্দু $C$, $D$ যোগ করো।
- **রেখার $A$ বিন্দুতে লম্ব**
  $A$ কেন্দ্রিক চাপ রেখাকে $E$, $F$-এ কাটে। $E$ ও $F$ থেকে $AE$-এর চেয়ে বড় একই ব্যাসার্ধে চাপ এঁকে ছেদবিন্দু $C$ নাও; $AC$ যোগ করো।
:::

### সম্পাদ্য ৫: দুটি বিন্দু দিয়ে, কেন্দ্র নির্দিষ্ট রেখায়

::: concept সহজ ভাষায়
দুটি বাড়ি $A$ ও $B$, আর একটি সোজা রাস্তা $PQ$। রাস্তার ঠিক কোথায় নলকূপ বসালে দুই বাড়ি থেকে সমান দূরে হবে? সমান দূরের সব জায়গা $AB$-এর লম্বদ্বিখণ্ডকে; সেটি রাস্তাকে যেখানে কাটে, নলকূপ সেখানেই। সেই বিন্দুই আমাদের বৃত্তের কেন্দ্র।
:::

::: formula সম্পাদ্য ৫
এমন একটি বৃত্ত আঁকতে হবে, যা দুটি নির্দিষ্ট বিন্দু দিয়ে যায় এবং যার কেন্দ্র একটি নির্দিষ্ট সরলরেখার উপর থাকে।
:::

::: fig চিত্র: সম্পাদ্য ৫ — কেন্দ্র $O$ হলো $CD$ ও $PQ$-এর ছেদবিন্দু
<svg viewBox="0 0 360 330" width="340" class="anim">
<line x1="29.8" y1="162.5" x2="330.2" y2="87.5" class="hl arrow2"/>
<text x="32.8" y="150.8" class="lbl" text-anchor="middle">P</text>
<text x="329.2" y="107.2" class="lbl" text-anchor="middle">Q</text>
<circle cx="111.6" cy="193.4" r="2.5" class="dot"/>
<circle cx="248.4" cy="193.4" r="2.5" class="dot"/>
<text x="99.6" y="201.4" class="lbl" text-anchor="middle">A</text>
<text x="260.4" y="201.4" class="lbl" text-anchor="middle">B</text>
<line x1="111.6" y1="193.4" x2="248.4" y2="193.4" pathLength="1" class="draw s1"/>
<path d="M187.3 97.9 A121.8 121.8 0 0 0 172.4 87.8" pathLength="1" class="draw arc s2"/>
<path d="M187.6 87.8 A121.8 121.8 0 0 0 172.7 97.9" pathLength="1" class="draw arc s2"/>
<path d="M172.4 299 A121.8 121.8 0 0 0 187.3 288.9" pathLength="1" class="draw arc s2"/>
<path d="M172.7 288.9 A121.8 121.8 0 0 0 187.6 299" pathLength="1" class="draw arc s2"/>
<line x1="180" y1="60.2" x2="180" y2="315.8" pathLength="1" class="draw aux s3"/>
<text x="170" y="66.2" class="lbl s3" text-anchor="middle">C</text>
<text x="169" y="315.8" class="lbl s3" text-anchor="middle">D</text>
<path d="M189 193.4 L189 184.4 L180 184.4" class="thin s3"/>
<circle cx="180" cy="125" r="2.5" class="dot s4"/>
<text x="168" y="121" class="lbl s4" text-anchor="middle">O</text>
<circle cx="180" cy="125" r="96.7" pathLength="1" class="draw thick sA s5"/>
<text x="73.2" y="165.5" class="lbl s5" text-anchor="middle">M</text>
<text x="282.8" y="89.5" class="lbl s5" text-anchor="middle">N</text>
<line x1="180" y1="125" x2="111.6" y2="193.4" class="dash s6"/>
<line x1="180" y1="125" x2="248.4" y2="193.4" class="dash s6"/>
<line x1="142.3" y1="155.7" x2="149.3" y2="162.7" class="thin s6"/>
<line x1="210.7" y1="162.7" x2="217.7" y2="155.7" class="thin s6"/>
</svg>
:::

**বিশেষ নির্বচন:** $A$ ও $B$ দুটি নির্দিষ্ট বিন্দু এবং $PQ$ একটি নির্দিষ্ট সরলরেখা। $A$ ও $B$ দিয়ে যায় এবং কেন্দ্র $PQ$-এর উপর থাকে, এমন বৃত্ত আঁকতে হবে।

<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. $A$, $B$ যোগ করো।
2. $AB$ রেখাংশের **লম্বদ্বিখণ্ডক** $CD$ আঁকো।
3. $CD$ রেখা $PQ$ রেখাকে $O$ বিন্দুতে ছেদ করে।
4. $O$-কে কেন্দ্র করে $OA$ (বা $OB$) ব্যাসার্ধ নিয়ে $ABNM$ বৃত্ত আঁকো। এটিই নির্ণেয় বৃত্ত।

**প্রমাণ:** $O,A$ ও $O,B$ যোগ করো।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $O$ বিন্দুটি $AB$-এর লম্বদ্বিখণ্ডক $CD$-এর উপর | অঙ্কন অনুসারে |
| ২. $\therefore OA=OB$ | লম্বদ্বিখণ্ডকের যেকোনো বিন্দু রেখাংশের দুই প্রান্ত থেকে সমদূরবর্তী |
| ৩. $O$ কেন্দ্রিক $OA$ ব্যাসার্ধের বৃত্ত $A$ ও $B$ উভয় বিন্দু দিয়ে যায় | ধাপ ২ |
| ৪. বৃত্তের কেন্দ্র $O$, $PQ$ রেখার উপর | $O$ হলো $CD$ ও $PQ$-এর ছেদবিন্দু |
| ৫. $\therefore ABNM$-ই নির্ণেয় বৃত্ত | ধাপ ৩ ও ৪ **(প্রমাণিত)** |

::: warn “সমদ্বিখণ্ডক” নয়, “লম্বদ্বিখণ্ডক”
পাঠ্যবইয়ের ধাপ ২-এ শুধু “সমদ্বিখণ্ডক” ছাপা আছে, কিন্তু প্রমাণে $CD$-কে লম্বদ্বিখণ্ডক ধরা হয়েছে। মধ্যবিন্দু দিয়ে অসংখ্য রেখা যায়; তার মধ্যে শুধু যেটি $AB$-এর উপর **লম্ব**, তার বিন্দুগুলোই $A$ ও $B$ থেকে সমদূরবর্তী। পরীক্ষায় সব সময় “লম্বদ্বিখণ্ডক” লেখো।
:::

::: cards কয়টি বৃত্ত পাওয়া যাবে?
- **একটি**
  $PQ$ যদি $AB$-এর উপর লম্ব না হয়, তবে $CD$ ও $PQ$ একটি বিন্দুতেই ছেদ করে।
- **একটিও নয়**
  $PQ\perp AB$ কিন্তু $PQ$ যদি $AB$-এর মধ্যবিন্দু দিয়ে না যায়, তবে $CD\parallel PQ$; ছেদবিন্দু নেই।
- **অসংখ্য**
  $PQ$ নিজেই $AB$-এর লম্বদ্বিখণ্ডক হলে তার প্রতিটি বিন্দুই কেন্দ্র হতে পারে।
:::

::: example নিজস্ব উদাহরণ: সম্পাদ্য ৫-এর ব্যবহার
$AB=6$ সেমি। $AB$-এর সমান্তরাল একটি সরলরেখা $PQ$, যা $AB$ থেকে $4$ সেমি দূরে। $A$ ও $B$ দিয়ে যায় এবং কেন্দ্র $PQ$-এর উপর থাকে, এমন বৃত্ত আঁকো ও তার ব্যাসার্ধ নির্ণয় করো।

::: sol
**অঙ্কন:**

1. $AB=6$ সেমি নাও এবং $AB$ থেকে $4$ সেমি দূরে $PQ\parallel AB$ আঁকো।
2. $AB$-এর লম্বদ্বিখণ্ডক আঁকো। তা $AB$-কে $M$ বিন্দুতে এবং $PQ$-কে $O$ বিন্দুতে ছেদ করে।
3. $O$-কে কেন্দ্র করে $OA$ ব্যাসার্ধ নিয়ে বৃত্ত আঁকো। এটিই নির্ণেয় বৃত্ত।

::: fig চিত্র: $AM=3$, $OM=4$, তাই $OA=5$ (সেমি)
<svg viewBox="0 0 340 270" width="310" class="anim">
<line x1="20.4" y1="135" x2="319.6" y2="135" class="hl arrow2"/>
<text x="27" y="126" class="lbl" text-anchor="middle">P</text>
<text x="313" y="126" class="lbl" text-anchor="middle">Q</text>
<circle cx="104" cy="223" r="2.5" class="dot"/>
<circle cx="236" cy="223" r="2.5" class="dot"/>
<line x1="104" y1="223" x2="236" y2="223" pathLength="1" class="draw s1"/>
<text x="93" y="234" class="lbl" text-anchor="middle">A</text>
<text x="247" y="234" class="lbl" text-anchor="middle">B</text>
<line x1="170" y1="91" x2="170" y2="258.2" pathLength="1" class="draw aux s2"/>
<path d="M179 223 L179 214 L170 214" class="thin s2"/>
<circle cx="170" cy="223" r="2.5" class="dot s2"/>
<text x="181" y="238" class="lbl s2" text-anchor="middle">M</text>
<circle cx="170" cy="135" r="2.5" class="dot s3"/>
<text x="160" y="128" class="lbl s3" text-anchor="middle">O</text>
<circle cx="170" cy="135" r="110" pathLength="1" class="draw thick sA s4"/>
<line x1="170" y1="135" x2="104" y2="223" pathLength="1" class="draw s5"/>
<text x="141" y="218" class="num s5" text-anchor="middle">3</text>
<text x="179" y="183" class="num s5" text-anchor="middle">4</text>
<text x="128" y="179" class="num s5" text-anchor="middle">5</text>
</svg>
:::

**ব্যাসার্ধ:** $AM=\dfrac{6}{2}=3$ সেমি। $OM\perp AB$ এবং $PQ\parallel AB$, তাই $OM=4$ সেমি। সমকোণী $\triangle OMA$-এ পিথাগোরাসের উপপাদ্য অনুসারে,

$$\begin{aligned}
OA^2 &= AM^2+OM^2 \\
&= 3^2+4^2 = 25 \\
\therefore OA &= 5
\end{aligned}$$

**উত্তর:** ব্যাসার্ধ $5$ সেমি। (স্কেল দিয়ে $OA$ মেপে মিলিয়ে দেখো।)
:::
:::

### সম্পাদ্য ৬: দুটি বিন্দু দিয়ে, ব্যাসার্ধ নির্দিষ্ট

::: concept সহজ ভাষায়
কম্পাস আগে থেকেই $r$ মাপে খোলা, আর বদলানো যাবে না। কাঁটা কোথায় বসালে পেনসিল $A$ ও $B$ দুটিকেই ছোঁবে? এমন জায়গায়, যা $A$ থেকেও $r$ দূরে, $B$ থেকেও $r$ দূরে। $A$ থেকে $r$ দূরের সব বিন্দু একটি বৃত্তে, $B$ থেকে $r$ দূরের সব বিন্দু আরেকটি বৃত্তে; দুই বৃত্তের ছেদবিন্দুতেই কাঁটা বসবে।
:::

::: formula সম্পাদ্য ৬
একটি নির্দিষ্ট রেখাংশের সমান ব্যাসার্ধবিশিষ্ট এমন একটি বৃত্ত আঁকতে হবে, যা দুটি নির্দিষ্ট বিন্দু দিয়ে যায়।

**শর্ত:** $r\geq\dfrac{1}{2}AB$ (পাঠ্যবইয়ে আলাদা করে লেখা নেই, কিন্তু এটি ছাড়া অঙ্কন সম্ভব নয়)।
:::

::: fig চিত্র: সম্পাদ্য ৬ — $AB$-এর দুই পাশে দুটি বৃত্ত $ABC$ ও $ABD$
<svg viewBox="0 0 400 345" width="370" class="anim">
<circle cx="90" cy="172" r="2.5" class="dot"/>
<circle cx="210" cy="172" r="2.5" class="dot"/>
<text x="75" y="177" class="lbl" text-anchor="middle">A</text>
<text x="225" y="177" class="lbl" text-anchor="middle">B</text>
<line x1="279" y1="172" x2="369" y2="172" class="hl"/>
<text x="324" y="164" class="lbl" text-anchor="middle">r</text>
<line x1="90" y1="172" x2="210" y2="172" pathLength="1" class="draw s1"/>
<path d="M163.3 119.8 A90 90 0 0 0 133.7 93.3" pathLength="1" class="draw arc s2"/>
<path d="M166.3 93.3 A90 90 0 0 0 136.7 119.8" pathLength="1" class="draw arc s2"/>
<path d="M133.7 250.7 A90 90 0 0 0 163.3 224.2" pathLength="1" class="draw arc s2"/>
<path d="M136.7 224.2 A90 90 0 0 0 166.3 250.7" pathLength="1" class="draw arc s2"/>
<circle cx="150" cy="104.9" r="2.5" class="dot s3"/>
<circle cx="150" cy="239.1" r="2.5" class="dot s3"/>
<text x="150" y="91.9" class="lbl s3" text-anchor="middle">P</text>
<text x="150" y="261.1" class="lbl s3" text-anchor="middle">Q</text>
<circle cx="150" cy="104.9" r="90" pathLength="1" class="draw thick sA s4"/>
<text x="251.6" y="93.3" class="lbl s4" text-anchor="middle">C</text>
<circle cx="150" cy="239.1" r="90" pathLength="1" class="draw thick sC s5"/>
<text x="48.4" y="258.7" class="lbl s5" text-anchor="middle">D</text>
<line x1="150" y1="104.9" x2="90" y2="172" class="dash s6"/>
<line x1="150" y1="104.9" x2="210" y2="172" class="dash s6"/>
<line x1="150" y1="239.1" x2="90" y2="172" class="dash s6"/>
<line x1="150" y1="239.1" x2="210" y2="172" class="dash s6"/>
<text x="192" y="138.5" class="lbl s6" text-anchor="middle">r</text>
<text x="110" y="138.5" class="lbl s6" text-anchor="middle">r</text>
<text x="192" y="211.5" class="lbl s6" text-anchor="middle">r</text>
<text x="110" y="211.5" class="lbl s6" text-anchor="middle">r</text>
</svg>
:::

**বিশেষ নির্বচন:** $A$ ও $B$ দুটি নির্দিষ্ট বিন্দু এবং $r$ একটি নির্দিষ্ট রেখাংশের দৈর্ঘ্য। $A$ ও $B$ দিয়ে যায় এবং ব্যাসার্ধ $r$-এর সমান, এমন বৃত্ত আঁকতে হবে।

<p style="break-after:avoid"><strong>অঙ্কনের বিবরণ:</strong></p>

1. $A$ ও $B$ যোগ করো।
2. $A$ ও $B$-কে কেন্দ্র করে $r$-এর সমান ব্যাসার্ধ নিয়ে $AB$-এর উভয় পাশে দুটি করে বৃত্তচাপ আঁকো। এক পাশের চাপ দুটি $P$ বিন্দুতে এবং অন্য পাশের চাপ দুটি $Q$ বিন্দুতে ছেদ করে।
3. $P$-কে কেন্দ্র করে $PA$ ব্যাসার্ধ নিয়ে $ABC$ বৃত্ত আঁকো।
4. $Q$-কে কেন্দ্র করে $QA$ ব্যাসার্ধ নিয়ে $ABD$ বৃত্ত আঁকো।
5. $ABC$ ও $ABD$ বৃত্ত দুটির প্রত্যেকটিই নির্ণেয় বৃত্ত।

**প্রমাণ:** $P,A$; $P,B$; $Q,A$ ও $Q,B$ যোগ করো।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $PA=r$ এবং $PB=r$ | $P$ বিন্দুটি $A$ ও $B$ কেন্দ্রিক $r$ ব্যাসার্ধের দুটি চাপেরই উপর |
| ২. $\therefore PA=PB=r$; $P$ কেন্দ্রিক $ABC$ বৃত্ত $A$ ও $B$ দিয়ে যায় এবং তার ব্যাসার্ধ $r$ | ধাপ ১ |
| ৩. একইভাবে $QA=QB=r$; $Q$ কেন্দ্রিক $ABD$ বৃত্ত $A$ ও $B$ দিয়ে যায় এবং তার ব্যাসার্ধ $r$ | $Q$ বিন্দুটিও দুটি চাপের উপর |
| ৪. $\therefore ABC$ ও $ABD$ উভয়ই নির্ণেয় বৃত্ত | ধাপ ২ ও ৩ **(প্রমাণিত)** |

**কখন সম্ভব?** $\triangle PAB$-এর দুই বাহু $PA=PB=r$ ও তৃতীয় বাহু $AB$। ত্রিভুজের দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড়, তাই $2r>AB$ হলে তবেই চাপ দুটি $AB$-এর দুই পাশে ছেদ করে।

::: fig চিত্র: $r$-এর মান অনুসারে তিনটি অবস্থা
<svg viewBox="0 0 560 235" width="540" class="anim">
<circle cx="95" cy="65.6" r="52" pathLength="1" class="draw sA s1"/>
<circle cx="95" cy="134.4" r="52" pathLength="1" class="draw sC s1"/>
<circle cx="95" cy="65.6" r="2.5" class="dot s1"/>
<circle cx="95" cy="134.4" r="2.5" class="dot s1"/>
<text x="106" y="62.6" class="lbl s1" text-anchor="middle">P</text>
<text x="106" y="144.4" class="lbl s1" text-anchor="middle">Q</text>
<line x1="56" y1="100" x2="95" y2="65.6" class="dash s1"/>
<line x1="56" y1="100" x2="95" y2="134.4" class="dash s1"/>
<line x1="56" y1="100" x2="134" y2="100"/>
<circle cx="56" cy="100" r="2.5" class="dot"/>
<circle cx="134" cy="100" r="2.5" class="dot"/>
<text x="45" y="105" class="lbl" text-anchor="middle">A</text>
<text x="145" y="105" class="lbl" text-anchor="middle">B</text>
<text x="95" y="225.6" class="bn" text-anchor="middle">2r > AB : দুটি বৃত্ত</text>
<circle cx="285" cy="100" r="39" pathLength="1" class="draw sA s2"/>
<circle cx="285" cy="100" r="2.5" class="dot s2"/>
<text x="285" y="91" class="lbl s2" text-anchor="middle">P</text>
<line x1="246" y1="100" x2="324" y2="100"/>
<circle cx="246" cy="100" r="2.5" class="dot"/>
<circle cx="324" cy="100" r="2.5" class="dot"/>
<text x="235" y="105" class="lbl" text-anchor="middle">A</text>
<text x="335" y="105" class="lbl" text-anchor="middle">B</text>
<text x="285" y="225.6" class="bn" text-anchor="middle">2r = AB : একটি বৃত্ত</text>
<circle cx="421" cy="100" r="26" class="dash arc s3"/>
<circle cx="499" cy="100" r="26" class="dash arc s3"/>
<line x1="421" y1="100" x2="434" y2="77.5" pathLength="1" class="draw s3"/>
<text x="419.5" y="88.7" class="lbl s3" text-anchor="middle">r</text>
<line x1="499" y1="100" x2="486" y2="77.5" pathLength="1" class="draw s3"/>
<text x="501.5" y="88.7" class="lbl s3" text-anchor="middle">r</text>
<line x1="421" y1="100" x2="499" y2="100"/>
<circle cx="421" cy="100" r="2.5" class="dot"/>
<circle cx="499" cy="100" r="2.5" class="dot"/>
<text x="410" y="114" class="lbl" text-anchor="middle">A</text>
<text x="510" y="114" class="lbl" text-anchor="middle">B</text>
<text x="460" y="225.6" class="bn" text-anchor="middle">2r &lt; AB : বৃত্ত নেই</text>
</svg>
:::

::: compare $r$ ও $AB$-এর সম্পর্ক
| শর্ত | চাপ দুটির অবস্থা | বৃত্তের সংখ্যা |
|---|---|---|
| $r>\dfrac12AB$ | $AB$-এর দুই পাশে দুটি ছেদবিন্দু | $2$ |
| $r=\dfrac12AB$ | $AB$-এর মধ্যবিন্দুতে পরস্পরকে স্পর্শ করে | $1$ ($AB$ তখন ব্যাস) |
| $r<\dfrac12AB$ | ছেদ করে না | $0$ |
:::

::: warn
অনেকে শুধু এক পাশের বৃত্তটি এঁকে থেমে যায়। $r>\dfrac12AB$ হলে উত্তর **দুটি** বৃত্ত; দুই পাশের দুটিই আঁকো ও উল্লেখ করো।
:::

::: example নিজস্ব উদাহরণ: সম্পাদ্য ৬-এর ব্যবহার
$AB=6$ সেমি। $A$ ও $B$ দিয়ে যায় এমন $5$ সেমি ব্যাসার্ধের বৃত্ত আঁকো। কয়টি বৃত্ত পাওয়া যায়? তাদের কেন্দ্র দুটির দূরত্ব কত?

::: sol
**যাচাই:** $\dfrac12AB=3<5$, তাই দুটি বৃত্ত পাওয়া যাবে।

**অঙ্কন:**

1. $AB=6$ সেমি নাও।
2. $A$ ও $B$-কে কেন্দ্র করে $5$ সেমি ব্যাসার্ধ নিয়ে $AB$-এর দুই পাশে চাপ আঁকো; চাপগুলো $P$ ও $Q$ বিন্দুতে ছেদ করে।
3. $P$ ও $Q$-কে কেন্দ্র করে $5$ সেমি ব্যাসার্ধের দুটি বৃত্ত আঁকো। দুটিই নির্ণেয় বৃত্ত।

::: fig চিত্র: $AB=6$ সেমি, $r=5$ সেমি; কেন্দ্রদ্বয়ের দূরত্ব $PQ$
<svg viewBox="0 0 300 390" width="250" class="anim">
<line x1="90" y1="195" x2="210" y2="195" pathLength="1" class="draw s1"/>
<circle cx="90" cy="195" r="2.5" class="dot"/>
<circle cx="210" cy="195" r="2.5" class="dot"/>
<text x="75" y="200" class="lbl" text-anchor="middle">A</text>
<text x="225" y="200" class="lbl" text-anchor="middle">B</text>
<path d="M141.3 109.2 A100 100 0 0 1 158.0 121.7" pathLength="1" class="draw arc s2"/>
<path d="M142.0 121.7 A100 100 0 0 1 158.7 109.2" pathLength="1" class="draw arc s2"/>
<path d="M158.0 268.3 A100 100 0 0 1 141.3 280.8" pathLength="1" class="draw arc s2"/>
<path d="M158.7 280.8 A100 100 0 0 1 142.0 268.3" pathLength="1" class="draw arc s2"/>
<circle cx="150" cy="115" r="2.5" class="dot s2"/>
<circle cx="150" cy="275" r="2.5" class="dot s2"/>
<text x="150" y="101" class="lbl s2" text-anchor="middle">P</text>
<text x="150" y="299" class="lbl s2" text-anchor="middle">Q</text>
<circle cx="150" cy="115" r="100" pathLength="1" class="draw sA s3"/>
<circle cx="150" cy="275" r="100" pathLength="1" class="draw sC s4"/>
<line x1="150" y1="115" x2="150" y2="275" pathLength="1" class="draw aux s5"/>
<line x1="150" y1="115" x2="210" y2="195" pathLength="1" class="draw s5"/>
<path d="M158 195 v-8 h-8" class="thin s5"/>
<text x="139" y="191" class="lbl s5" text-anchor="middle">M</text>
<text x="176" y="208" class="num s5" text-anchor="middle">3</text>
<text x="141" y="153" class="num s5" text-anchor="middle">4</text>
<text x="191" y="153" class="num s5" text-anchor="middle">5</text>
</svg>
:::

**কেন্দ্রদ্বয়ের দূরত্ব:** $PA=PB$ ও $QA=QB$, তাই $P$ ও $Q$ দুটিই $AB$-এর লম্বদ্বিখণ্ডকের উপর। $PQ$ ও $AB$-এর ছেদবিন্দু $M$ হলে $MB=3$ সেমি এবং সমকোণী $\triangle PMB$-এ,

$$\begin{aligned}
PM &= \sqrt{PB^2-MB^2} \\
&= \sqrt{5^2-3^2} = \sqrt{16} = 4
\end{aligned}$$

একইভাবে $QM=4$ সেমি। $\therefore PQ=4+4=8$ সেমি।

**উত্তর:** দুটি বৃত্ত; কেন্দ্রদ্বয়ের দূরত্ব $8$ সেমি।
:::
:::
