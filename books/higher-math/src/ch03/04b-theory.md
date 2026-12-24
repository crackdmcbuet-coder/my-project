### সদৃশতা দিয়ে গুণফলের সম্পর্ক প্রমাণ

এই অধ্যায়ের অনেক প্রশ্নে $PA\cdot PB=PC\cdot PD$ ধরনের সমতা প্রমাণ করতে হয়। গুণফল দেখলে উল্টো দিক থেকে ভাবো: এটি আসলে দুটি সমান অনুপাতের আড়াআড়ি গুণ।

<div style="break-inside:avoid">

::: steps গুণফলের সমতা প্রমাণের ধাপ
1. **অনুপাতে ভাঙো:** $PA\cdot PB=PC\cdot PD$ থেকে $\dfrac{PA}{PD}=\dfrac{PC}{PB}$।
2. **ত্রিভুজ খোঁজো:** লব দুটি ($PA,PC$) এক ত্রিভুজের, হর দুটি ($PD,PB$) অন্য ত্রিভুজের বাহু।
3. **দুটি কোণ মেলাও:** সাধারণ কোণ, বিপ্রতীপ কোণ, একই চাপের বৃত্তস্থ কোণ, সমকোণ।
4. **অনুপাত লিখে গুণ করো:** উপপাদ্য ৬ লাগিয়ে আড়াআড়ি গুণ।
:::

</div>

::: example উদাহরণ: বৃত্তের দুটি ছেদী জ্যা
কোনো বৃত্তের $AB$ ও $CD$ জ্যা দুটি বৃত্তের ভেতরে $P$ বিন্দুতে ছেদ করে। প্রমাণ করো যে, $PA\cdot PB=PC\cdot PD$।

::: sol
::: fig চিত্র: $AB$ ও $CD$ জ্যা $P$ বিন্দুতে ছেদ করে
<svg viewBox="0 0 260 250" width="240" class="anim">
<circle cx="130" cy="125" r="95"/>
<line x1="40.7" y1="92.5" x2="207.8" y2="179.5"/>
<line x1="170.1" y1="38.9" x2="68.9" y2="197.8"/>
<polygon points="112.3,129.8 40.7,92.5 170.1,38.9" class="fillA s1"/>
<polygon points="112.3,129.8 68.9,197.8 207.8,179.5" class="fillB s1"/>
<path d="M 58.5 101.7 A 20 20 0 0 0 59.2 84.9" class="arc s2"/>
<path d="M 88.8 195.2 A 20 20 0 0 0 79.7 180.9" class="arc s2"/>
<path d="M 101.6 124.2 A 12 12 0 0 1 118.7 119.6" class="arc s3"/>
<path d="M 98.1 122.4 A 16 16 0 0 1 120.9 116.3" class="arc s3"/>
<path d="M 105.8 139.9 A 12 12 0 0 0 122.9 135.3" class="arc s3"/>
<path d="M 103.7 143.2 A 16 16 0 0 0 126.5 137.1" class="arc s3"/>
<text x="27.6" y="92.7" class="lbl" text-anchor="middle">A</text>
<text x="219.3" y="192.5" class="lbl" text-anchor="middle">B</text>
<text x="176.1" y="31.2" class="lbl" text-anchor="middle">C</text>
<text x="59.9" y="213.5" class="lbl" text-anchor="middle">D</text>
<text x="134.3" y="131.8" class="lbl" text-anchor="middle">P</text>
</svg>
:::

**বিশেষ নির্বচন:** $AB$ ও $CD$ জ্যা $P$ বিন্দুতে ছেদ করেছে। প্রমাণ করতে হবে, $PA\cdot PB=PC\cdot PD$।

**অঙ্কন:** $A,C$ এবং $B,D$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle PAC$ ও $\triangle PDB$-এ $\angle PAC=\angle PDB$ | একই চাপ $BC$-এর উপর বৃত্তস্থ কোণ |
| ২. $\angle APC=\angle DPB$ | বিপ্রতীপ কোণ |
| ৩. $\therefore \triangle PAC$ ও $\triangle PDB$ সদৃশকোণী | দুটি কোণ সমান, তাই তৃতীয়টিও সমান |
| ৪. $\therefore \dfrac{PA}{PD}=\dfrac{PC}{PB}$ | উপপাদ্য ৬ |
| ৫. $\therefore PA\cdot PB=PC\cdot PD$ | আড়াআড়ি গুণ **(প্রমাণিত)** |
:::
:::

### উপপাদ্য ৭: বাহু সমানুপাতিক হলে কোণ সমান

::: formula উপপাদ্য ৭
দুটি ত্রিভুজের তিন জোড়া বাহু সমানুপাতিক হলে অনুরূপ বাহুর বিপরীত কোণগুলো সমান। অর্থাৎ $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$ হলে
$$\angle A=\angle D,\qquad \angle B=\angle E,\qquad \angle C=\angle F$$
:::

উপপাদ্য ৬ যায় কোণ থেকে বাহুতে, উপপাদ্য ৭ যায় বাহু থেকে কোণে। তাই এরা **পরস্পরের বিপরীত উপপাদ্য**।

::: fig চিত্র: $AP=DE$, $AQ=DF$ কেটে নেওয়া
<svg viewBox="0 0 460 225" width="420" class="anim">
<polygon points="40,190 90,40 240,190" class="fillA"/>
<polygon points="320,190 345,115 420,190" class="fillB"/>
<text x="30" y="204" class="lbl" text-anchor="middle">A</text>
<text x="90" y="31" class="lbl" text-anchor="middle">B</text>
<text x="251" y="204" class="lbl" text-anchor="middle">C</text>
<text x="310" y="204" class="lbl" text-anchor="middle">D</text>
<text x="345" y="106" class="lbl" text-anchor="middle">E</text>
<text x="431" y="204" class="lbl" text-anchor="middle">F</text>
<circle cx="65" cy="115" r="2.5" class="dot s2"/>
<text x="53" y="117" class="lbl s2" text-anchor="middle">P</text>
<line x1="57.2" y1="154.1" x2="47.8" y2="150.9" class="thin s2"/>
<line x1="337.2" y1="154.1" x2="327.8" y2="150.9" class="thin s2"/>
<circle cx="140" cy="190" r="2.5" class="dot s3"/>
<text x="140" y="207" class="lbl s3" text-anchor="middle">Q</text>
<line x1="88" y1="195" x2="88" y2="185" class="thin s3"/>
<line x1="92" y1="195" x2="92" y2="185" class="thin s3"/>
<line x1="368" y1="195" x2="368" y2="185" class="thin s3"/>
<line x1="372" y1="195" x2="372" y2="185" class="thin s3"/>
<line x1="65" y1="115" x2="140" y2="190" pathLength="1" class="aux draw s4"/>
</svg>
:::

**বিশেষ নির্বচন:** $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$। প্রমাণ করতে হবে, $\angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$।

**অঙ্কন:** $AB$ ও $AC$ রেখায় (দরকার হলে বর্ধিত অংশে) $AP=DE$ ও $AQ=DF$ কেটে $P,Q$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\dfrac{AB}{AP}=\dfrac{AC}{AQ}$ | $\dfrac{AB}{DE}=\dfrac{AC}{DF}$, আর $AP=DE$, $AQ=DF$ |
| ২. $\therefore PQ\parallel BC$ (অনুপাত $1$ হলে $PQ$ ও $BC$ একই রেখাংশ) | রেখা দুই বাহুকে সমান অনুপাতে ভাগ করলে তা তৃতীয় বাহুর সমান্তরাল |
| ৩. $\therefore \angle APQ=\angle B$, $\angle AQP=\angle C$ | অনুরূপ কোণ |
| ৪. $\therefore \dfrac{AB}{AP}=\dfrac{BC}{PQ}$ | $\triangle ABC$, $\triangle APQ$ সদৃশকোণী; উপপাদ্য ৬ |

<div style="break-after:avoid">

এবার দেখাই, নকলটির তৃতীয় বাহু $PQ$ ও $EF$ সমান।

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ৫. আবার $\dfrac{AB}{AP}=\dfrac{AB}{DE}=\dfrac{BC}{EF}$ | দেওয়া আছে |
| ৬. $\therefore \dfrac{BC}{PQ}=\dfrac{BC}{EF}$, অর্থাৎ $PQ=EF$ | ৪ ও ৫ থেকে |
| ৭. $\therefore \triangle APQ\cong\triangle DEF$ | বাহু-বাহু-বাহু সর্বসমতা |
| ৮. $\therefore \angle A=\angle D$, $\angle B=\angle APQ=\angle E$, $\angle C=\angle AQP=\angle F$ | ৩ ও ৭ থেকে **(প্রমাণিত)** |

::: example উদাহরণ: শুধু বাহু জানা থাকলে
$\triangle ABC$-এ $AB=4$, $BC=6$, $CA=8$। নিচের কোনটি $\triangle ABC$-এর সদৃশ? সদৃশ হলে সমান কোণগুলো লেখো।

(ক) $\triangle PQR$: $PQ=12$, $QR=6$, $RP=9$

(খ) $\triangle XYZ$: $XY=6$, $YZ=9$, $ZX=11$

::: sol
বাহুগুলো ছোট থেকে বড় সাজিয়ে জোড়া মেলাই। $\triangle ABC$-এর বাহু: $4,6,8$।

(ক) $\triangle PQR$-এর বাহু সাজালে $6,9,12$।
$$\frac{AB}{QR}=\frac{4}{6}=\frac23,\qquad \frac{BC}{RP}=\frac{6}{9}=\frac23,\qquad \frac{CA}{PQ}=\frac{8}{12}=\frac23$$
তিনটি অনুপাত সমান, তাই ত্রিভুজ দুটি সদৃশ। অনুরূপ বাহুর বিপরীত কোণ সমান:

- $AB$ ও $QR$-এর বিপরীতে $\angle C=\angle P$
- $BC$ ও $RP$-এর বিপরীতে $\angle A=\angle Q$
- $CA$ ও $PQ$-এর বিপরীতে $\angle B=\angle R$

(খ) $\dfrac46=\dfrac23$, $\dfrac69=\dfrac23$, কিন্তু $\dfrac{8}{11}\neq\dfrac23$। তাই সদৃশ নয়।

**উত্তর:** (ক) সদৃশ: $\triangle ABC\sim\triangle QRP$; (খ) সদৃশ নয়।
:::
:::

### উপপাদ্য ৮: এক কোণ ও তার দুই পাশের বাহু

::: formula উপপাদ্য ৮
দুটি ত্রিভুজের একটির এক কোণ অপরটির এক কোণের সমান এবং **ওই সমান কোণ দুটির সংলগ্ন** বাহুগুলো সমানুপাতিক হলে ত্রিভুজ দুটি সদৃশ। অর্থাৎ
$$\angle A=\angle D\ \text{ এবং }\ \frac{AB}{DE}=\frac{AC}{DF}\ \text{ হলে }\ \triangle ABC\sim\triangle DEF$$
:::

::: fig চিত্র: $\angle A=\angle D$ এবং $AP=DE$, $AQ=DF$
<svg viewBox="0 0 460 225" width="420" class="anim">
<polygon points="40,190 90,40 240,190" class="fillA"/>
<polygon points="320,190 345,115 420,190" class="fillB"/>
<text x="30" y="204" class="lbl" text-anchor="middle">A</text>
<text x="90" y="31" class="lbl" text-anchor="middle">B</text>
<text x="251" y="204" class="lbl" text-anchor="middle">C</text>
<text x="310" y="204" class="lbl" text-anchor="middle">D</text>
<text x="345" y="106" class="lbl" text-anchor="middle">E</text>
<text x="431" y="204" class="lbl" text-anchor="middle">F</text>
<path d="M 45.7 172.9 A 18 18 0 0 1 58 190" class="arc s1"/>
<path d="M 323.8 178.6 A 12 12 0 0 1 332 190" class="arc s1"/>
<circle cx="65" cy="115" r="2.5" class="dot s2"/>
<text x="53" y="117" class="lbl s2" text-anchor="middle">P</text>
<line x1="57.2" y1="154.1" x2="47.8" y2="150.9" class="thin s2"/>
<line x1="337.2" y1="154.1" x2="327.8" y2="150.9" class="thin s2"/>
<circle cx="140" cy="190" r="2.5" class="dot s3"/>
<text x="140" y="207" class="lbl s3" text-anchor="middle">Q</text>
<line x1="88" y1="195" x2="88" y2="185" class="thin s3"/>
<line x1="92" y1="195" x2="92" y2="185" class="thin s3"/>
<line x1="368" y1="195" x2="368" y2="185" class="thin s3"/>
<line x1="372" y1="195" x2="372" y2="185" class="thin s3"/>
<line x1="65" y1="115" x2="140" y2="190" pathLength="1" class="aux draw s4"/>
</svg>
:::

**বিশেষ নির্বচন:** $\angle A=\angle D$ এবং $\dfrac{AB}{DE}=\dfrac{AC}{DF}$। প্রমাণ করতে হবে, $\triangle ABC$ ও $\triangle DEF$ সদৃশ।

**অঙ্কন:** $AB$ ও $AC$ রেখায় (দরকার হলে বর্ধিত অংশে) $AP=DE$ ও $AQ=DF$ কেটে $P,Q$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle APQ\cong\triangle DEF$ | $AP=DE$, $AQ=DF$, $\angle A=\angle D$; বাহু-কোণ-বাহু |
| ২. $\therefore \angle APQ=\angle E$, $\angle AQP=\angle F$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |
| ৩. $\dfrac{AB}{AP}=\dfrac{AC}{AQ}$, তাই $PQ\parallel BC$ (অনুপাত $1$ হলে একই রেখাংশ) | দেওয়া আছে ও অঙ্কন |
| ৪. $\therefore \angle B=\angle APQ=\angle E$, $\angle C=\angle AQP=\angle F$ | অনুরূপ কোণ ও ধাপ ২ |
| ৫. ত্রিভুজ দুটি সদৃশকোণী, তাই সদৃশ | অনুসিদ্ধান্ত ১ **(প্রমাণিত)** |

::: example উদাহরণ: ছেদী রেখাংশ
$AC$ ও $BD$ রেখাংশ $O$ বিন্দুতে ছেদ করে। $OA=6$, $OB=8$, $OC=3$, $OD=4$, $AB=9$ হলে দেখাও যে $AB\parallel DC$ এবং $CD$ নির্ণয় করো।

::: sol
::: fig চিত্র: $AC$ ও $BD$ রেখাংশ $O$ বিন্দুতে ছেদ করে
<svg viewBox="0 0 270 220" width="260" class="anim">
<line x1="60" y1="195" x2="135.1" y2="61.7"/>
<line x1="213" y1="195" x2="58.6" y2="61.7"/>
<polygon points="110.1,106.1 60,195 213,195" class="fillA s1"/>
<polygon points="110.1,106.1 135.1,61.7 58.6,61.7" class="fillB s1"/>
<path d="M 103.7 117.5 A 13 13 0 0 0 119.9 114.6" class="arc s2"/>
<path d="M 116.4 94.8 A 13 13 0 0 0 100.2 97.6" class="arc s2"/>
<text x="50" y="208" class="lbl" text-anchor="middle">A</text>
<text x="223" y="208" class="lbl" text-anchor="middle">B</text>
<text x="145.1" y="56.7" class="lbl" text-anchor="middle">C</text>
<text x="48.6" y="56.7" class="lbl" text-anchor="middle">D</text>
<text x="130.1" y="110.1" class="lbl" text-anchor="middle">O</text>
<text x="74" y="150.6" class="num" text-anchor="middle">6</text>
<text x="173.5" y="150.6" class="num" text-anchor="middle">8</text>
<text x="133.6" y="91.9" class="num" text-anchor="middle">3</text>
<text x="74.3" y="93.9" class="num" text-anchor="middle">4</text>
<text x="136.5" y="212" class="num" text-anchor="middle">9</text>
<text x="96.8" y="53.7" class="num" text-anchor="middle">?</text>
</svg>
:::

$\triangle OAB$ ও $\triangle OCD$-এ $\angle AOB=\angle COD$ (বিপ্রতীপ কোণ)। এই কোণের সংলগ্ন বাহুর অনুপাত
$$\frac{OA}{OC}=\frac63=2,\qquad \frac{OB}{OD}=\frac84=2$$
তাই উপপাদ্য ৮ অনুযায়ী $\triangle OAB\sim\triangle OCD$।

$\therefore \angle OAB=\angle OCD$। এরা $AC$ ছেদকের একান্তর কোণ, তাই $AB\parallel DC$ (দেখানো হলো)।

আবার $\dfrac{AB}{CD}=2$, তাই $CD=\dfrac{9}{2}=4.5$।

**উত্তর:** $CD=4.5$ একক।
:::
:::

::: warn কোণটি দুই বাহুর মাঝেই থাকতে হবে
নিচের দুটি ত্রিভুজে $\angle A=\angle D=30^\circ$, $AB=DE=6$, $BC=EF=4$; দুই জোড়া বাহুর অনুপাতই $1$। তবু তারা সদৃশ নয়: $\angle C$ সূক্ষ্মকোণ, $\angle F$ স্থূলকোণ। কারণ $\angle A$ কোণটি $AB$ ও $BC$-এর মাঝের কোণ নয়।

::: fig চিত্র: কোণ মাঝে না থাকলে সদৃশতা নিশ্চিত নয়
<svg viewBox="0 0 450 160" width="430" class="anim">
<polygon points="30,130 154.7,58 218.2,130" class="fillA s1"/>
<path d="M 50.8 118 A 24 24 0 0 1 54 130" class="arc s1"/>
<text x="21" y="144" class="lbl s1" text-anchor="middle">A</text>
<text x="154.7" y="49" class="lbl s1" text-anchor="middle">B</text>
<text x="227.2" y="144" class="lbl s1" text-anchor="middle">C</text>
<text x="72" y="123" class="num s1" text-anchor="middle">30°</text>
<text x="85.4" y="87" class="num s1" text-anchor="middle">6</text>
<text x="197.5" y="90" class="num s1" text-anchor="middle">4</text>
<polygon points="285,130 409.7,58 346.2,130" class="fillB s2"/>
<path d="M 305.8 118 A 24 24 0 0 1 309 130" class="arc s2"/>
<text x="276" y="144" class="lbl s2" text-anchor="middle">D</text>
<text x="409.7" y="49" class="lbl s2" text-anchor="middle">E</text>
<text x="355.2" y="144" class="lbl s2" text-anchor="middle">F</text>
<text x="327" y="123" class="num s2" text-anchor="middle">30°</text>
<text x="340.4" y="87" class="num s2" text-anchor="middle">6</text>
<text x="389" y="108" class="num s2" text-anchor="middle">4</text>
</svg>
:::
:::

::: cards কোন তথ্য থাকলে কোন উপপাদ্য
- **দুটি কোণ সমান**
  অনুসিদ্ধান্ত ১ → সদৃশ। সবচেয়ে বেশি কাজে লাগে।
- **তিন জোড়া বাহু সমানুপাতিক**
  উপপাদ্য ৭ → কোণ সমান → সদৃশ।
- **এক কোণ সমান ও তার সংলগ্ন দুই জোড়া বাহু সমানুপাতিক**
  উপপাদ্য ৮ → সদৃশ।
:::

::: compare সর্বসম বনাম সদৃশ ত্রিভুজ
| বৈশিষ্ট্য | সর্বসম $(\cong)$ | সদৃশ $(\sim)$ |
|---|---|---|
| আকৃতি | একই | একই |
| মাপ | একই | আলাদা হতে পারে |
| অনুরূপ কোণ | সমান | সমান |
| অনুরূপ বাহুর অনুপাত | $1$ | যেকোনো ধনাত্মক ধ্রুবক $k$ |
| সম্পর্ক | সর্বসম হলে অবশ্যই সদৃশ | সদৃশ হলেই সর্বসম নয় |
:::

### উপপাদ্য ৯: সদৃশ ত্রিভুজের ক্ষেত্রফল

::: concept বাহু দ্বিগুণ, ক্ষেত্রফল চারগুণ
একটি ত্রিভুজের প্রতিটি বাহু দ্বিগুণ করলে বড় ত্রিভুজে ছোটটির $4$টি নকল এঁটে যায়, $2$টি নয়। কারণ ভূমি ও উচ্চতা দুটিই $2$ গুণ হয়, আর $2\times2=2^2=4$।

::: fig চিত্র: বাহু $2$ গুণ করলে $4$টি সমান টুকরো
<svg viewBox="0 0 430 190" width="400" class="anim">
<polygon points="20,160 45,85 120,160" class="fillB"/>
<text x="62" y="140" class="num" text-anchor="middle">1</text>
<text x="70" y="178" class="bn" text-anchor="middle">ভূমি a</text>
<polygon points="200,160 225,85 300,160" class="fillB s1"/>
<text x="241.7" y="140" class="num s1" text-anchor="middle">1</text>
<polygon points="225,85 250,10 325,85" class="fillB s2"/>
<text x="266.7" y="65" class="num s2" text-anchor="middle">2</text>
<polygon points="300,160 325,85 400,160" class="fillB s3"/>
<text x="341.7" y="140" class="num s3" text-anchor="middle">3</text>
<polygon points="225,85 325,85 300,160" class="fillA s4"/>
<text x="283.3" y="115" class="num s4" text-anchor="middle">4</text>
<text x="300" y="178" class="bn" text-anchor="middle">ভূমি 2a</text>
</svg>
:::
:::

::: formula উপপাদ্য ৯
দুটি সদৃশ ত্রিভুজক্ষেত্রের ক্ষেত্রফলের অনুপাত তাদের যেকোনো দুই অনুরূপ বাহুর উপর আঁকা বর্গক্ষেত্রের ক্ষেত্রফলের অনুপাতের সমান।
$$\frac{\triangle ABC}{\triangle DEF}=\frac{BC^2}{EF^2}=\frac{AB^2}{DE^2}=\frac{AC^2}{DF^2}$$
এখানে $\triangle ABC$ দিয়ে ত্রিভুজটির *ক্ষেত্রফল* বোঝানো হয়েছে।
:::

::: fig চিত্র: অনুরূপ উচ্চতা $BM$ ও $EN$
<svg viewBox="0 0 460 225" width="420" class="anim">
<polygon points="40,190 90,40 240,190" class="fillA"/>
<polygon points="320,190 345,115 420,190" class="fillB"/>
<text x="30" y="204" class="lbl" text-anchor="middle">A</text>
<text x="90" y="31" class="lbl" text-anchor="middle">B</text>
<text x="251" y="204" class="lbl" text-anchor="middle">C</text>
<text x="310" y="204" class="lbl" text-anchor="middle">D</text>
<text x="345" y="106" class="lbl" text-anchor="middle">E</text>
<text x="431" y="204" class="lbl" text-anchor="middle">F</text>
<line x1="90" y1="40" x2="90" y2="190" pathLength="1" class="aux draw s1"/>
<path d="M 90 181 L 99 181 L 99 190" class="thin s1"/>
<text x="90" y="207" class="lbl s1" text-anchor="middle">M</text>
<line x1="345" y1="115" x2="345" y2="190" pathLength="1" class="aux draw s1"/>
<path d="M 345 182 L 353 182 L 353 190" class="thin s1"/>
<text x="345" y="207" class="lbl s1" text-anchor="middle">N</text>
<path d="M 45.7 172.9 A 18 18 0 0 1 58 190" class="arc s2"/>
<path d="M 323.5 179.6 A 11 11 0 0 1 331 190" class="arc s2"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$ সদৃশ; $A,B,C$-এর অনুরূপ শীর্ষ যথাক্রমে $D,E,F$। প্রমাণ করতে হবে, $\dfrac{\triangle ABC}{\triangle DEF}=\dfrac{BC^2}{EF^2}=\dfrac{AB^2}{DE^2}=\dfrac{AC^2}{DF^2}$।

**অঙ্কন:** $BM\perp AC$ ও $EN\perp DF$ আঁকি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\dfrac{\triangle ABC}{\triangle DEF}=\dfrac{\frac12\cdot AC\cdot BM}{\frac12\cdot DF\cdot EN}=\dfrac{AC}{DF}\cdot\dfrac{BM}{EN}$ | ক্ষেত্রফল $=\frac12\times$ ভূমি $\times$ উচ্চতা |
| ২. $\triangle ABM$ ও $\triangle DEN$-এ $\angle A=\angle D$, $\angle M=\angle N=90^\circ$ | সদৃশ ত্রিভুজের অনুরূপ কোণ ও অঙ্কন |
| ৩. $\therefore \dfrac{BM}{EN}=\dfrac{AB}{DE}$ | সদৃশকোণী; উপপাদ্য ৬ |
| ৪. $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$ | $\triangle ABC\sim\triangle DEF$ |
| ৫. $\therefore \dfrac{BM}{EN}=\dfrac{AC}{DF}$ | ৩ ও ৪ থেকে |
| ৬. $\therefore \dfrac{\triangle ABC}{\triangle DEF}=\dfrac{AC}{DF}\cdot\dfrac{AC}{DF}=\dfrac{AC^2}{DF^2}$ | ১ ও ৫ থেকে |
| ৭. $\therefore \dfrac{\triangle ABC}{\triangle DEF}=\dfrac{BC^2}{EF^2}=\dfrac{AB^2}{DE^2}=\dfrac{AC^2}{DF^2}$ | ৪ থেকে **(প্রমাণিত)** |

($\angle A$ ও $\angle D$ স্থূলকোণ হলে $M$ ও $N$ পড়ে বর্ধিত ভূমিতে। তখন $\angle BAM$ ও $\angle EDN$ সমান কোণের সম্পূরক, তাই তারাও সমান। সমকোণ হলে $BM=BA$ ও $EN=ED$, ধাপ ৩ সরাসরি পাওয়া যায়।)

::: tip এক গুণক $k$ দিয়ে সব মনে রাখো
অনুরূপ বাহুর অনুপাত $k$ হলে উচ্চতা, মধ্যমা ও পরিসীমার অনুপাতও $k$; শুধু **ক্ষেত্রফলের অনুপাত $k^2$**। উল্টো দিকে, ক্ষেত্রফলের অনুপাত জানা থাকলে বাহুর অনুপাত তার বর্গমূল।
:::

::: example উদাহরণ: ক্ষেত্রফল ও বাহু
(ক) $\triangle ABC\sim\triangle DEF$, $BC=6$ সেমি, $EF=9$ সেমি এবং $\triangle ABC$-এর ক্ষেত্রফল $20$ বর্গসেমি। $\triangle DEF$-এর ক্ষেত্রফল কত?

(খ) দুটি সদৃশ ত্রিভুজের ক্ষেত্রফলের অনুপাত $49:64$। ছোটটির একটি বাহু $14$ সেমি হলে বড়টির অনুরূপ বাহু কত?

::: sol
(ক) উপপাদ্য ৯ থেকে
$$\begin{aligned}
\frac{20}{\triangle DEF} &= \frac{6^2}{9^2}=\frac{36}{81}=\frac49 \\
\triangle DEF &= \frac{20\times 9}{4}=45
\end{aligned}$$

(খ) বড়টির অনুরূপ বাহু $x$ সেমি হলে
$$\begin{aligned}
\frac{14^2}{x^2} &= \frac{49}{64} \\
\frac{14}{x} &= \frac78 \qquad (\text{বাহু ধনাত্মক}) \\
x &= \frac{14\times 8}{7}=16
\end{aligned}$$
**উত্তর:** (ক) $45$ বর্গসেমি, (খ) $16$ সেমি।
:::
:::

::: warn
(ক)-তে $\dfrac{20}{\triangle DEF}=\dfrac69$ ধরে $30$ লেখা প্রচলিত ভুল। ক্ষেত্রফলের অনুপাতে বাহুর **বর্গ** বসে।
:::

::: example উদাহরণ: মধ্যবিন্দুর সংযোজক রেখাংশ
$\triangle ABC$-এর $AB$ ও $AC$ বাহুর মধ্যবিন্দু যথাক্রমে $P$ ও $Q$। $\triangle APQ$ ও চতুর্ভুজ $PBCQ$-এর ক্ষেত্রফলের অনুপাত নির্ণয় করো।

::: sol
::: fig চিত্র: $P$, $Q$ দুই বাহুর মধ্যবিন্দু
<svg viewBox="0 0 300 225" width="270" class="anim">
<polygon points="120,30 40,190 265,190" class="fillA"/>
<polygon points="120,30 80,110 192.5,110" class="fillB s2"/>
<line x1="80" y1="110" x2="192.5" y2="110" pathLength="1" class="hl draw s1"/>
<line x1="95.5" y1="67.8" x2="104.5" y2="72.2" class="thin"/>
<line x1="55.5" y1="147.8" x2="64.5" y2="152.2" class="thin"/>
<line x1="151.2" y1="71.9" x2="158.6" y2="65.2" class="thin"/>
<line x1="153.9" y1="74.8" x2="161.3" y2="68.1" class="thin"/>
<line x1="223.7" y1="151.9" x2="231.1" y2="145.2" class="thin"/>
<line x1="226.4" y1="154.8" x2="233.8" y2="148.1" class="thin"/>
<text x="120" y="21" class="lbl" text-anchor="middle">A</text>
<text x="30" y="204" class="lbl" text-anchor="middle">B</text>
<text x="276" y="204" class="lbl" text-anchor="middle">C</text>
<text x="67" y="114" class="lbl s1" text-anchor="middle">P</text>
<text x="205.5" y="114" class="lbl s1" text-anchor="middle">Q</text>
<text x="130" y="88" class="num s2" text-anchor="middle">1</text>
<text x="150" y="155" class="num s3" text-anchor="middle">3</text>
</svg>
:::

$\triangle APQ$ ও $\triangle ABC$-এ $\angle A$ সাধারণ এবং $\dfrac{AP}{AB}=\dfrac{AQ}{AC}=\dfrac12$। তাই উপপাদ্য ৮ অনুযায়ী তারা সদৃশ।

উপপাদ্য ৯ থেকে
$$\frac{\triangle APQ}{\triangle ABC}=\frac{AP^2}{AB^2}=\left(\frac12\right)^2=\frac14$$

$\triangle APQ=S$ হলে $\triangle ABC=4S$, আর চতুর্ভুজ $PBCQ=4S-S=3S$।

**উত্তর:** $1:3$
:::
:::

::: tree সদৃশতার পুরো ছবি
- **দুটি ত্রিভুজ সদৃশ**
  - **কীভাবে দেখাব**
    - **দুই কোণ সমান** — অনুসিদ্ধান্ত ১
    - **তিন বাহু সমানুপাতিক** — উপপাদ্য ৭
    - **এক কোণ সমান ও সংলগ্ন বাহু সমানুপাতিক** — উপপাদ্য ৮
  - **কী পাব**
    - **অনুরূপ কোণ সমান** — সংজ্ঞা থেকে
    - **বাহুর অনুপাত সমান** — উপপাদ্য ৬
    - **ক্ষেত্রফলের অনুপাত $k^2$** — উপপাদ্য ৯
:::
