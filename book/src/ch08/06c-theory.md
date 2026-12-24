### উপপাদ্য ২৪: চারটি শীর্ষ কখন সমবৃত্ত

::: concept উল্টো দিকের প্রশ্ন
উপপাদ্য ২৩ বলে: চতুর্ভুজ বৃত্তস্থ হলে বিপরীত কোণের যোগফল $180^\circ$। এবার উল্টো প্রশ্ন: কোনো বৃত্ত আঁকা নেই, শুধু দেখা গেল বিপরীত কোণের যোগফল $180^\circ$। তাহলে কি চারটি শীর্ষ দিয়ে একটি বৃত্ত আঁকা যাবেই? উত্তর: হ্যাঁ। $D$ শীর্ষ বৃত্তের বাইরে সরলে $\angle D$ ছোট হয়ে যায়, ভেতরে ঢুকলে বড় হয়ে যায়। যোগফল ঠিক $180^\circ$ হয় শুধু $D$ বৃত্তের উপর থাকলে।
:::

::: formula উপপাদ্য ২৪
কোনো চতুর্ভুজের দুইটি বিপরীত কোণ সম্পূরক হলে তার শীর্ষবিন্দু চারটি সমবৃত্ত।
$$\angle ABC+\angle ADC=180^\circ \;\Rightarrow\; A, B, C, D \text{ সমবৃত্ত}$$
:::

প্রমাণটি **বিরোধ পদ্ধতির**: ধরে নেব $D$ বৃত্তের উপর নেই, তারপর দেখাব এতে অসম্ভব কিছু ঘটে।

::: fig চিত্র: উপপাদ্য ২৪ — ধরে নেওয়া হলো $D$ বৃত্তের উপর নয়, বৃত্তটি $AD$-কে $E$ বিন্দুতে ছেদ করেছে
<svg viewBox="0 0 300 280" width="280" class="anim">
<polygon points="50.4,158.7 124.1,246.6 248.5,167.4 192.7,16.4" pathLength="1" class="draw s1"/>
<text x="37.4" y="165.7" class="lbl s1" text-anchor="middle">A</text>
<text x="121.1" y="265.6" class="lbl s1" text-anchor="middle">B</text>
<text x="261.5" y="174.4" class="lbl s1" text-anchor="middle">C</text>
<text x="201.7" y="12.4" class="lbl s1" text-anchor="middle">D</text>
<circle cx="150.0" cy="150.0" r="100" pathLength="1" class="draw s2 aux"/>
<circle cx="158.7" cy="50.4" r="2.5" class="dot s3"/>
<text x="152.7" y="42.4" class="lbl s3" text-anchor="middle">E</text>
<line x1="158.7" y1="50.4" x2="248.5" y2="167.4" pathLength="1" class="draw s4 aux"/>
<path d="M158.7 50.4 L143.2 65.9 A22 22 0 0 0 172.1 67.8 Z" class="fillB sB s5"/>
<path d="M192.7 16.4 L177.1 32.0 A22 22 0 0 0 200.3 37.1 Z" class="fillA sA s6"/>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ চতুর্ভুজে $\angle ABC+\angle ADC=$ দুই সমকোণ। প্রমাণ করতে হবে, $A, B, C, D$ বিন্দু চারটি সমবৃত্ত।

**অঙ্কন:** $A, B, C$ সমরেখ নয়, তাই এদের দিয়ে একটি ও কেবল একটি বৃত্ত যায়। বৃত্তটি আঁকি। মনে করি, বৃত্তটি $AD$ রেখাংশকে $E$ বিন্দুতে ছেদ করে, যেখানে $E$ ও $D$ ভিন্ন। $C, E$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $ABCE$ একটি বৃত্তস্থ চতুর্ভুজ | অঙ্কন অনুসারে $A, B, C, E$ একই বৃত্তে |
| ২. $\angle ABC+\angle AEC=$ দুই সমকোণ | উপপাদ্য ২৩ |
| ৩. $\angle ABC+\angle ADC=$ দুই সমকোণ | দেওয়া আছে |
| ৪. $\therefore \angle AEC=\angle ADC$ | ধাপ ২ ও ৩ থেকে |
| ৫. কিন্তু $\angle AEC>\angle ADC$ | $\triangle CED$-এর বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণের চেয়ে বড় |
| ৬. ধাপ ৪ ও ৫ একসাথে সত্য হতে পারে না | বিরোধ; তাই $E$ ও $D$ ভিন্ন, এই ধারণা ভুল |
| ৭. $\therefore E$ ও $D$ একই বিন্দু, অর্থাৎ $A, B, C, D$ সমবৃত্ত | $E$ বৃত্তের উপর **(প্রমাণিত)** |

#### $D$ বৃত্তের ভেতরে থাকলে?

উপরের চিত্রে $D$ বৃত্তের বাইরে। $D$ ভেতরে হলে $AD$-কে বাড়ালে তা বৃত্তকে $E$ বিন্দুতে ছেদ করে। যুক্তি একই, শুধু বড়-ছোট উল্টে যায়।

::: fig চিত্র: $D$ বৃত্তের ভেতরে; $AD$ বর্ধিত হয়ে বৃত্তকে $E$ বিন্দুতে ছেদ করেছে
<svg viewBox="0 0 300 280" width="280" class="anim">
<polygon points="50.4,158.7 124.1,246.6 248.5,167.4 117.7,91.4" pathLength="1" class="draw s1"/>
<text x="37.4" y="165.7" class="lbl s1" text-anchor="middle">A</text>
<text x="121.1" y="265.6" class="lbl s1" text-anchor="middle">B</text>
<text x="261.5" y="174.4" class="lbl s1" text-anchor="middle">C</text>
<text x="108.7" y="85.4" class="lbl s1" text-anchor="middle">D</text>
<circle cx="150.0" cy="150.0" r="100" pathLength="1" class="draw s2 aux"/>
<line x1="117.7" y1="91.4" x2="158.7" y2="50.4" pathLength="1" class="draw s3 hl"/>
<circle cx="158.7" cy="50.4" r="2.5" class="dot s3"/>
<text x="161.7" y="42.4" class="lbl s3" text-anchor="middle">E</text>
<line x1="158.7" y1="50.4" x2="248.5" y2="167.4" pathLength="1" class="draw s4 aux"/>
<path d="M158.7 50.4 L143.2 65.9 A22 22 0 0 0 172.1 67.8 Z" class="fillB sB s5"/>
<path d="M117.7 91.4 L102.1 106.9 A22 22 0 0 0 136.7 102.4 Z" class="fillA sA s6"/>
</svg>
:::

আগের মতোই $\angle AEC=\angle ADC$ হওয়ার কথা। কিন্তু $\triangle CDE$-এর বহিঃস্থ কোণ $\angle ADC$, তাই $\angle ADC>\angle DEC=\angle AEC$। এটিও অসম্ভব। অতএব $D$ ভেতরেও থাকতে পারে না, বাইরেও না; $D$ বৃত্তের উপরেই থাকে।

::: tip বৃত্ত $AD$ রেখাংশকে না কাটলে
$D$ বাইরে থাকলেও বৃত্তটি $AD$ রেখাংশকে $A$ ছাড়া অন্য কোথাও না-ও কাটতে পারে। তখন $BD$ কর্ণ আঁকো; সেটি বৃত্তকে $B$ ও $D$-এর মাঝে $E$ বিন্দুতে কাটে। $\triangle AED$ ও $\triangle CED$-এর বহিঃস্থ কোণ থেকে $\angle AEB>\angle ADB$ এবং $\angle CEB>\angle CDB$। যোগ করলে $\angle AEC>\angle ADC$, অর্থাৎ একই বিরোধ পাওয়া যায়।
:::

::: compare উপপাদ্য ২৩ ও ২৪: কোনটি কখন
| বৈশিষ্ট্য | উপপাদ্য ২৩ | উপপাদ্য ২৪ |
|---|---|---|
| কী দেওয়া থাকে | চার শীর্ষ বৃত্তের উপর | বিপরীত কোণের সমষ্টি $180^\circ$ |
| কী পাওয়া যায় | বিপরীত কোণের সমষ্টি $180^\circ$ | চার শীর্ষ সমবৃত্ত |
| কখন কাজে লাগে | কোণের মান বা সম্পর্ক বের করতে | চারটি বিন্দু সমবৃত্ত প্রমাণ করতে |
| প্রমাণের ধরন | কেন্দ্রস্থ কোণ দিয়ে সরাসরি | বিরোধ পদ্ধতি |
:::

::: tip এক জোড়াই যথেষ্ট
চতুর্ভুজের চার কোণের সমষ্টি $360^\circ$। তাই এক জোড়া বিপরীত কোণের সমষ্টি $180^\circ$ হলে অন্য জোড়ারও $360^\circ-180^\circ=180^\circ$। সমবৃত্ত প্রমাণ করতে একটি জোড়া দেখালেই চলে।
:::

::: example উদাহরণ ছ: কোণ দেখে সমবৃত্ত যাচাই
নিচের কোন চতুর্ভুজের শীর্ষ চারটি সমবৃত্ত?

(ক) $\angle A=70^\circ$, $\angle B=95^\circ$, $\angle C=110^\circ$, $\angle D=85^\circ$

(খ) $\angle A=80^\circ$, $\angle B=100^\circ$, $\angle C=95^\circ$, $\angle D=85^\circ$

::: sol
**(ক)** $\angle A+\angle C=70^\circ+110^\circ=180^\circ$। বিপরীত কোণ সম্পূরক, তাই উপপাদ্য ২৪ অনুযায়ী শীর্ষ চারটি সমবৃত্ত।

**(খ)** $\angle A+\angle C=80^\circ+95^\circ=175^\circ\neq180^\circ$। শীর্ষগুলো সমবৃত্ত হলে উপপাদ্য ২৩ অনুযায়ী যোগফল $180^\circ$ হতো, তাই এরা সমবৃত্ত নয়। এখানে $\angle A+\angle B=180^\circ$ ঠিকই, কিন্তু ওরা পাশাপাশি কোণ; তাতে শুধু $AD\parallel BC$ বোঝায়।

**উত্তর:** (ক) সমবৃত্ত, (খ) সমবৃত্ত নয়
:::
:::

::: example উদাহরণ জ: সমদ্বিবাহু ট্রাপিজিয়াম
$ABCD$ ট্রাপিজিয়ামে $AB\parallel DC$, $AB>DC$ এবং $AD=BC$। প্রমাণ করো যে, $A, B, C, D$ সমবৃত্ত।

::: sol
::: fig চিত্র: $CE\parallel DA$ আঁকা হয়েছে
<svg viewBox="0 0 320 225" width="300" class="anim">
<polygon points="40.0,190.0 280.0,190.0 215.0,50.0 105.0,50.0" pathLength="1" class="draw s1"/>
<text x="28.0" y="201.0" class="lbl s1" text-anchor="middle">A</text>
<text x="292.0" y="201.0" class="lbl s1" text-anchor="middle">B</text>
<text x="224.0" y="44.0" class="lbl s1" text-anchor="middle">C</text>
<text x="96.0" y="44.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="77.0" y1="122.1" x2="68.0" y2="117.9" class="s1 thin"/>
<line x1="252.0" y1="117.9" x2="243.0" y2="122.1" class="s1 thin"/>
<line x1="215.0" y1="50.0" x2="150.0" y2="190.0" pathLength="1" class="draw s2 aux"/>
<text x="150.0" y="209.0" class="lbl s2" text-anchor="middle">E</text>
<line x1="178.0" y1="117.9" x2="187.0" y2="122.1" class="s2 thin"/>
<path d="M64.0 190.0 A24 24 0 0 0 50.1 168.2" class="arc s3"/>
<path d="M174.0 190.0 A24 24 0 0 0 160.1 168.2" class="arc s3"/>
<path d="M269.9 168.2 A24 24 0 0 0 256.0 190.0" class="arc s4"/>
</svg>
:::

**অঙ্কন:** $C$ বিন্দু দিয়ে $DA$-এর সমান্তরাল $CE$ আঁকি, যা $AB$-কে $E$ বিন্দুতে ছেদ করে।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AECD$ সামান্তরিক, তাই $CE=AD$ | $AE\parallel DC$ ও $CE\parallel DA$ |
| ২. $CE=BC$ | $AD=BC$ দেওয়া আছে |
| ৩. $\angle CEB=\angle CBE$ | $\triangle CEB$-এ সমান বাহুর বিপরীত কোণ |
| ৪. $\angle DAB=\angle CEB$ | $DA\parallel CE$, অনুরূপ কোণ |
| ৫. $\therefore \angle DAB=\angle ABC$ | ধাপ ৩ ও ৪ থেকে |
| ৬. $\angle DAB+\angle ADC=$ দুই সমকোণ | $AB\parallel DC$, ছেদকের একই পাশের অন্তঃস্থ কোণ |
| ৭. $\therefore \angle ABC+\angle ADC=$ দুই সমকোণ | ধাপ ৫ ও ৬ থেকে |
| ৮. $\therefore A, B, C, D$ সমবৃত্ত | উপপাদ্য ২৪ **(প্রমাণিত)** |
:::
:::

::: example উদাহরণ ঝ: লম্ব থেকে সমবৃত্ত বিন্দু
সূক্ষ্মকোণী $\triangle ABC$-এ $BE\perp AC$ ও $CF\perp AB$ এবং $BE$, $CF$ পরস্পর $H$ বিন্দুতে ছেদ করে। প্রমাণ করো যে, (ক) $A, F, H, E$ সমবৃত্ত, (খ) $\angle BHC=180^\circ-\angle A$।

::: sol
::: fig চিত্র: $AFHE$ চতুর্ভুজের $F$ ও $E$ কোণ সমকোণ
<svg viewBox="0 0 330 260" width="300" class="anim">
<polygon points="125.0,30.0 78.2,140.0 125.0,159.9 188.8,107.3" class="fillB s5" stroke="none"/>
<polygon points="125,30 40,230 290,230" pathLength="1" class="draw s1"/>
<text x="125.0" y="21.0" class="lbl s1" text-anchor="middle">A</text>
<text x="28.0" y="241.0" class="lbl s1" text-anchor="middle">B</text>
<text x="303.0" y="241.0" class="lbl s1" text-anchor="middle">C</text>
<line x1="40.0" y1="230.0" x2="188.8" y2="107.3" pathLength="1" class="draw s2 aux"/>
<path d="M182.4 99.6 L174.7 105.9 L181.0 113.6" class="thin s2"/>
<text x="201.8" y="106.3" class="lbl s2" text-anchor="middle">E</text>
<line x1="290.0" y1="230.0" x2="78.2" y2="140.0" pathLength="1" class="draw s3 aux"/>
<path d="M82.2 130.8 L91.4 134.7 L87.5 143.9" class="thin s3"/>
<text x="64.2" y="142.0" class="lbl s3" text-anchor="middle">F</text>
<circle cx="125.0" cy="159.9" r="2.5" class="dot s4"/>
<text x="129.0" y="181.9" class="lbl s4" text-anchor="middle">H</text>
<circle cx="125.0" cy="94.9" r="64.9" pathLength="1" class="draw s6 hl"/>
</svg>
:::

**(ক)** $AFHE$ চতুর্ভুজে

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AFH=90^\circ$ | $CF\perp AB$ |
| ২. $\angle AEH=90^\circ$ | $BE\perp AC$ |
| ৩. $\angle AFH+\angle AEH=180^\circ$ | ধাপ ১ ও ২ যোগ করে |
| ৪. $\therefore A, F, H, E$ সমবৃত্ত | $F$ ও $E$ বিপরীত শীর্ষ; উপপাদ্য ২৪ |

**(খ)** $AFHE$ বৃত্তস্থ, তাই উপপাদ্য ২৩ অনুযায়ী $\angle FAE+\angle FHE=180^\circ$। অর্থাৎ $\angle FHE=180^\circ-\angle A$। আবার $\angle BHC=\angle FHE$ (বিপ্রতীপ কোণ)।

$\therefore \angle BHC=180^\circ-\angle A$ **(প্রমাণিত)**
:::
:::

::: steps চারটি বিন্দু সমবৃত্ত প্রমাণের পথ
1. **চতুর্ভুজ চেনো:** বিন্দু চারটি কোন ক্রমে যোগ করলে চতুর্ভুজ হয়, আগে ঠিক করো।
2. **বিপরীত কোণ বাছো:** যে জোড়ার মান সহজে বের হয় (সমকোণ, সমদ্বিখণ্ডকের কোণ, সমান্তরাল রেখার কোণ) সেটি নাও।
3. **যোগফল দেখাও:** প্রমাণ করো সমষ্টি $180^\circ$।
4. **উপপাদ্য লেখো:** "বিপরীত কোণ সম্পূরক, তাই বিন্দু চারটি সমবৃত্ত" (উপপাদ্য ২৪)।
:::

::: tip বহিঃস্থ কোণ দিয়েও সমবৃত্ত দেখানো যায়
কোনো চতুর্ভুজের একটি বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণের সমান হলে শীর্ষ চারটি সমবৃত্ত। কারণ $\angle CBE=\angle ADC$ হলে $\angle ABC+\angle ADC=\angle ABC+\angle CBE=180^\circ$, তারপর উপপাদ্য ২৪।
:::
