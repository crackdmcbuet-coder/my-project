### উপপাদ্য ১৮: সমান জ্যা কেন্দ্র থেকে সমান দূরে

::: concept একই মাপের কাঠি
একটি গোল থালার ভেতর সমান লম্বা কয়েকটি কাঠি এমনভাবে বসাও যেন প্রতিটি কাঠির দুই মাথা কিনারায় ঠেকে। যেদিকেই ঘুরিয়ে বসাও, প্রতিটি কাঠি থালার কেন্দ্র থেকে একই দূরত্বে থাকে। কাঠি বদলে ছোট নিলে সেটি কেন্দ্র থেকে আরও দূরে সরে যায়।
:::

::: formula উপপাদ্য ১৮
বৃত্তের **সকল সমান জ্যা কেন্দ্র থেকে সমদূরবর্তী**।
:::

::: fig চিত্র: $AB=CD$ দেওয়া, দেখাতে হবে $OE=OF$
<svg viewBox="0 0 320 250" width="320" class="anim">
<polygon points="160.0,122.0 83.1,176.0 160.0,176.0" class="fillA s5"/>
<polygon points="160.0,122.0 67.4,105.6 137.2,73.1" class="fillB s5"/>
<circle cx="160.0" cy="122.0" r="94" pathLength="1" class="draw  s1"/>
<circle cx="160.0" cy="122.0" r="2.8" class="dot s1"/>
<text x="174.0" y="126.0" class="lbl s1" text-anchor="middle">O</text>
<line x1="83.1" y1="176.0" x2="236.9" y2="176.0" pathLength="1" class="draw  s2"/>
<line x1="67.4" y1="105.6" x2="206.9" y2="40.5" pathLength="1" class="draw  s2"/>
<circle cx="83.1" cy="176.0" r="2.8" class="dot s2"/>
<text x="71.6" y="189.0" class="lbl s2" text-anchor="middle">A</text>
<circle cx="236.9" cy="176.0" r="2.8" class="dot s2"/>
<text x="248.4" y="189.0" class="lbl s2" text-anchor="middle">B</text>
<circle cx="67.4" cy="105.6" r="2.8" class="dot s2"/>
<text x="53.7" y="108.1" class="lbl s2" text-anchor="middle">C</text>
<circle cx="206.9" cy="40.5" r="2.8" class="dot s2"/>
<text x="213.9" y="33.4" class="lbl s2" text-anchor="middle">D</text>
<line x1="160.0" y1="122.0" x2="160.0" y2="176.0" pathLength="1" class="draw thick s3"/>
<line x1="160.0" y1="122.0" x2="137.2" y2="73.1" pathLength="1" class="draw thick s3"/>
<path d="M170.0 176.0 L170.0 166.0 L160.0 166.0" class="thin s3"/>
<path d="M146.2 68.8 L150.5 77.9 L141.4 82.1" class="thin s3"/>
<text x="160.0" y="194.0" class="lbl s3" text-anchor="middle">E</text>
<text x="131.2" y="64.1" class="lbl s3" text-anchor="middle">F</text>
<line x1="160.0" y1="122.0" x2="83.1" y2="176.0" pathLength="1" class="draw aux s4"/>
<line x1="160.0" y1="122.0" x2="67.4" y2="105.6" pathLength="1" class="draw aux s4"/>
<line x1="119.3" y1="181.0" x2="119.3" y2="171.0" class="hl s5"/>
<line x1="123.8" y1="181.0" x2="123.8" y2="171.0" class="hl s5"/>
<line x1="102.4" y1="94.8" x2="98.2" y2="85.7" class="hl s5"/>
<line x1="106.5" y1="92.9" x2="102.2" y2="83.8" class="hl s5"/>
<line x1="155.0" y1="149.0" x2="165.0" y2="149.0" class="hl s6"/>
<line x1="153.1" y1="95.4" x2="144.1" y2="99.6" class="hl s6"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ বৃত্তের কেন্দ্র এবং $AB$ ও $CD$ দুটি সমান জ্যা। প্রমাণ করতে হবে যে, $AB$ ও $CD$ কেন্দ্র $O$ থেকে সমান দূরে।

**অঙ্কন:** $O$ থেকে $AB$ ও $CD$-এর ওপর যথাক্রমে $OE$ ও $OF$ লম্ব আঁকি। $O, A$ এবং $O, C$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AE=\dfrac12AB$ এবং $CF=\dfrac12CD$ | $OE\perp AB$, $OF\perp CD$; কেন্দ্র থেকে জ্যা-এর ওপর লম্ব জ্যাকে সমদ্বিখণ্ডিত করে |
| ২. $AB=CD$ | দেওয়া আছে |
| ৩. $\therefore AE=CF$ | ধাপ ১ ও ২ (সমানের অর্ধেক সমান) |
| ৪. সমকোণী $\triangle OAE$ ও $\triangle OCF$-এ অতিভুজ $OA$ = অতিভুজ $OC$ | একই বৃত্তের ব্যাসার্ধ |
| ৫. $\therefore \triangle OAE\cong\triangle OCF$ | ধাপ ৩ ও ৪; অতিভুজ-বাহু সর্বসমতা |
| ৬. $\therefore OE=OF$ | অনুরূপ বাহু |
| ৭. $OE$, $OF$ হলো $O$ থেকে $AB$, $CD$-এর দূরত্ব; তাই জ্যা দুটি কেন্দ্র থেকে সমদূরবর্তী | **(প্রমাণিত)** |

(জ্যা দুটি ব্যাস হলে দুটিই কেন্দ্র দিয়ে যায়। তখন উভয়ের দূরত্ব $0$, তাই উপপাদ্যটি তখনও সত্য।)

### উপপাদ্য ১৯: সমদূরবর্তী জ্যা পরস্পর সমান

::: formula উপপাদ্য ১৯ (উপপাদ্য ১৮-এর বিপরীত)
বৃত্তের কেন্দ্র থেকে **সমদূরবর্তী সকল জ্যা পরস্পর সমান**।
:::

::: fig চিত্র: $OE=OF$ দেওয়া, দেখাতে হবে $AB=CD$
<svg viewBox="0 0 320 250" width="320" class="anim">
<polygon points="160.0,122.0 83.1,176.0 160.0,176.0" class="fillA s5"/>
<polygon points="160.0,122.0 67.4,105.6 137.2,73.1" class="fillB s5"/>
<circle cx="160.0" cy="122.0" r="94" pathLength="1" class="draw  s1"/>
<circle cx="160.0" cy="122.0" r="2.8" class="dot s1"/>
<text x="174.0" y="126.0" class="lbl s1" text-anchor="middle">O</text>
<line x1="83.1" y1="176.0" x2="236.9" y2="176.0" pathLength="1" class="draw  s2"/>
<line x1="67.4" y1="105.6" x2="206.9" y2="40.5" pathLength="1" class="draw  s2"/>
<circle cx="83.1" cy="176.0" r="2.8" class="dot s2"/>
<text x="71.6" y="189.0" class="lbl s2" text-anchor="middle">A</text>
<circle cx="236.9" cy="176.0" r="2.8" class="dot s2"/>
<text x="248.4" y="189.0" class="lbl s2" text-anchor="middle">B</text>
<circle cx="67.4" cy="105.6" r="2.8" class="dot s2"/>
<text x="53.7" y="108.1" class="lbl s2" text-anchor="middle">C</text>
<circle cx="206.9" cy="40.5" r="2.8" class="dot s2"/>
<text x="213.9" y="33.4" class="lbl s2" text-anchor="middle">D</text>
<line x1="160.0" y1="122.0" x2="160.0" y2="176.0" pathLength="1" class="draw thick s3"/>
<line x1="160.0" y1="122.0" x2="137.2" y2="73.1" pathLength="1" class="draw thick s3"/>
<path d="M170.0 176.0 L170.0 166.0 L160.0 166.0" class="thin s3"/>
<path d="M146.2 68.8 L150.5 77.9 L141.4 82.1" class="thin s3"/>
<text x="160.0" y="194.0" class="lbl s3" text-anchor="middle">E</text>
<text x="131.2" y="64.1" class="lbl s3" text-anchor="middle">F</text>
<line x1="160.0" y1="122.0" x2="83.1" y2="176.0" pathLength="1" class="draw aux s4"/>
<line x1="160.0" y1="122.0" x2="67.4" y2="105.6" pathLength="1" class="draw aux s4"/>
<line x1="119.3" y1="181.0" x2="119.3" y2="171.0" class="hl s6"/>
<line x1="123.8" y1="181.0" x2="123.8" y2="171.0" class="hl s6"/>
<line x1="102.4" y1="94.8" x2="98.2" y2="85.7" class="hl s6"/>
<line x1="106.5" y1="92.9" x2="102.2" y2="83.8" class="hl s6"/>
<line x1="155.0" y1="149.0" x2="165.0" y2="149.0" class="hl s3"/>
<line x1="153.1" y1="95.4" x2="144.1" y2="99.6" class="hl s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ বৃত্তের কেন্দ্র, $AB$ ও $CD$ দুটি জ্যা। $OE\perp AB$, $OF\perp CD$ এবং $OE=OF$। প্রমাণ করতে হবে যে, $AB=CD$।

**অঙ্কন:** $O, A$ এবং $O, C$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle OEA=\angle OFC=90^\circ$ | $OE\perp AB$, $OF\perp CD$ |
| ২. সমকোণী $\triangle OAE$ ও $\triangle OCF$-এ অতিভুজ $OA$ = অতিভুজ $OC$ | একই বৃত্তের ব্যাসার্ধ |
| ৩. $OE=OF$ | দেওয়া আছে |
| ৪. $\therefore \triangle OAE\cong\triangle OCF$ | অতিভুজ-বাহু সর্বসমতা |
| ৫. $\therefore AE=CF$ | অনুরূপ বাহু |
| ৬. $AE=\dfrac12AB$ এবং $CF=\dfrac12CD$ | কেন্দ্র থেকে জ্যা-এর ওপর লম্ব জ্যাকে সমদ্বিখণ্ডিত করে |
| ৭. $\therefore \dfrac12AB=\dfrac12CD$, অর্থাৎ $AB=CD$ | ধাপ ৫ ও ৬ **(প্রমাণিত)** |

(দূরত্ব দুটি $0$ হলে, অর্থাৎ $OE=OF=0$ হলে, জ্যা দুটিই কেন্দ্রগামী, মানে ব্যাস। তখন $AB=CD=2r$, তাই উপপাদ্যটি তখনও সত্য।)

::: compare উপপাদ্য ১৮ ও ১৯ পাশাপাশি
| বিষয় | উপপাদ্য ১৮ | উপপাদ্য ১৯ |
|---|---|---|
| দেওয়া আছে | $AB=CD$ | $OE=OF$ |
| প্রমাণ করতে হবে | $OE=OF$ | $AB=CD$ |
| অতিভুজের সঙ্গে সমান বাহু | $AE=CF$ | $OE=OF$ |
| সর্বসমতা | অতিভুজ-বাহু | অতিভুজ-বাহু |
:::

::: warn
প্রমাণে যা দেখাতে হবে তাকেই আগে ধরে নিয়ো না। উপপাদ্য ১৮-তে $OE=OF$ লেখা যাবে কেবল সর্বসমতা প্রমাণের **পরে**; উপপাদ্য ১৯-এ $AB=CD$ আসবে শেষ ধাপে। আর দুটি উপপাদ্যই **একই বৃত্তের** (বা সমান ব্যাসার্ধের বৃত্তের) জ্যা-এর জন্য; ব্যাসার্ধ আলাদা হলে খাটে না।
:::

::: example উদাহরণ (নিজস্ব) ৪: সমান জ্যা থেকে অজানা রাশি
$O$ কেন্দ্রবিশিষ্ট বৃত্তে $AB=CD=48$ সেমি। $O$ থেকে জ্যা দুটির দূরত্ব $OE=(2x-1)$ সেমি এবং $OF=(x+3)$ সেমি। $x$-এর মান ও বৃত্তের ব্যাসার্ধ নির্ণয় করো।

::: sol
$AB=CD$ বলে উপপাদ্য ১৮ অনুযায়ী $OE=OF$।
$$\begin{aligned}
2x-1 &= x+3 \\
2x-x &= 3+1 \\
x &= 4
\end{aligned}$$
তাহলে $OE=2\times4-1=7$ সেমি এবং $AE=\dfrac{48}{2}=24$ সেমি। সমকোণী $\triangle OAE$ থেকে
$$\begin{aligned}
OA^2 &= OE^2+AE^2 = 7^2+24^2 \\
&= 49+576 = 625 \\
\therefore OA &= 25
\end{aligned}$$
**উত্তর:** $x=4$; ব্যাসার্ধ $25$ সেমি
:::
:::

::: example উদাহরণ (নিজস্ব) ৫: উপপাদ্য দিয়ে প্রমাণ
$O$ কেন্দ্রবিশিষ্ট বৃত্তে $AB$ ও $CD$ দুটি সমান জ্যা, কোনোটিই ব্যাস নয় এবং তারা সমান্তরাল নয়। $M$ ও $N$ যথাক্রমে তাদের মধ্যবিন্দু। প্রমাণ করো যে, $\angle OMN=\angle ONM$।

::: sol
::: fig চিত্র: $M$, $N$ সমান জ্যা দুটির মধ্যবিন্দু
<svg viewBox="0 0 320 250" width="320" class="anim">
<circle cx="160.0" cy="122.0" r="94" pathLength="1" class="draw  s1"/>
<circle cx="160.0" cy="122.0" r="2.8" class="dot s1"/>
<text x="174.0" y="126.0" class="lbl s1" text-anchor="middle">O</text>
<line x1="83.1" y1="176.0" x2="236.9" y2="176.0" pathLength="1" class="draw  s2"/>
<line x1="67.4" y1="105.6" x2="206.9" y2="40.5" pathLength="1" class="draw  s2"/>
<circle cx="83.1" cy="176.0" r="2.8" class="dot s2"/>
<text x="71.6" y="189.0" class="lbl s2" text-anchor="middle">A</text>
<circle cx="236.9" cy="176.0" r="2.8" class="dot s2"/>
<text x="248.4" y="189.0" class="lbl s2" text-anchor="middle">B</text>
<circle cx="67.4" cy="105.6" r="2.8" class="dot s2"/>
<text x="53.7" y="108.1" class="lbl s2" text-anchor="middle">C</text>
<circle cx="206.9" cy="40.5" r="2.8" class="dot s2"/>
<text x="213.9" y="33.4" class="lbl s2" text-anchor="middle">D</text>
<circle cx="160.0" cy="176.0" r="2.8" class="dot s3"/>
<circle cx="137.2" cy="73.1" r="2.8" class="dot s3"/>
<text x="160.0" y="194.0" class="lbl s3" text-anchor="middle">M</text>
<text x="131.2" y="64.1" class="lbl s3" text-anchor="middle">N</text>
<line x1="160.0" y1="122.0" x2="160.0" y2="176.0" pathLength="1" class="draw aux s4"/>
<line x1="160.0" y1="122.0" x2="137.2" y2="73.1" pathLength="1" class="draw aux s4"/>
<path d="M170.0 176.0 L170.0 166.0 L160.0 166.0" class="thin s4"/>
<path d="M146.2 68.8 L150.5 77.9 L141.4 82.1" class="thin s4"/>
<line x1="160.0" y1="176.0" x2="137.2" y2="73.1" pathLength="1" class="draw hl s5"/>
<path d="M160.0 150.0 A26 26 0 0 0 154.4 150.6" class="arc s6"/>
<path d="M148.2 96.6 A26 26 0 0 1 142.8 98.4" class="arc s6"/>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OM\perp AB$ এবং $ON\perp CD$ | $M$, $N$ মধ্যবিন্দু; উপপাদ্য ১৭ |
| ২. $\therefore OM$, $ON$ হলো $O$ থেকে জ্যা দুটির দূরত্ব | দূরত্বের সংজ্ঞা |
| ৩. $OM=ON$ | $AB=CD$; উপপাদ্য ১৮ |
| ৪. $\therefore \triangle OMN$-এ $\angle OMN=\angle ONM$ | সমান বাহুর বিপরীত কোণ সমান **(প্রমাণিত)** |
:::
:::

### অনুসিদ্ধান্ত ৩: ব্যাসই বৃহত্তম জ্যা

::: formula অনুসিদ্ধান্ত ৩
বৃত্তের **ব্যাসই বৃহত্তম জ্যা**।
:::

::: fig চিত্র: ব্যাস $CD$ যেকোনো অন্য জ্যা $AB$ অপেক্ষা বড়
<svg viewBox="0 0 300 235" width="300" class="anim">
<polygon points="150.0,112.0 80.7,166.2 219.3,166.2" class="fillA s4"/>
<circle cx="150.0" cy="112.0" r="88" pathLength="1" class="draw  s1"/>
<line x1="62.0" y1="112.0" x2="238.0" y2="112.0" pathLength="1" class="draw hl s2"/>
<circle cx="150.0" cy="112.0" r="2.8" class="dot s2"/>
<text x="150.0" y="102.0" class="lbl s2" text-anchor="middle">O</text>
<line x1="80.7" y1="166.2" x2="219.3" y2="166.2" pathLength="1" class="draw  s3"/>
<line x1="150.0" y1="112.0" x2="80.7" y2="166.2" pathLength="1" class="draw aux s4"/>
<line x1="150.0" y1="112.0" x2="219.3" y2="166.2" pathLength="1" class="draw aux s4"/>
<circle cx="62.0" cy="112.0" r="2.8" class="dot s2"/>
<text x="48.0" y="117.0" class="lbl s2" text-anchor="middle">C</text>
<circle cx="238.0" cy="112.0" r="2.8" class="dot s2"/>
<text x="252.0" y="117.0" class="lbl s2" text-anchor="middle">D</text>
<circle cx="80.7" cy="166.2" r="2.8" class="dot s3"/>
<text x="69.6" y="179.8" class="lbl s3" text-anchor="middle">A</text>
<circle cx="219.3" cy="166.2" r="2.8" class="dot s3"/>
<text x="230.4" y="179.8" class="lbl s3" text-anchor="middle">B</text>
</svg>
:::

**প্রমাণ:** $O$ কেন্দ্রবিশিষ্ট বৃত্তে $CD$ একটি ব্যাস এবং $AB$ ব্যাস ভিন্ন যেকোনো জ্যা। $O, A$ ও $O, B$ যোগ করি।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle OAB$-এ $OA+OB>AB$ | ত্রিভুজের দুই বাহুর সমষ্টি তৃতীয় বাহু অপেক্ষা বৃহত্তর |
| ২. $OA=OC$ এবং $OB=OD$ | একই বৃত্তের ব্যাসার্ধ |
| ৩. $\therefore OC+OD>AB$ | ধাপ ১ ও ২ |
| ৪. $\therefore CD>AB$ | $O$, $CD$-এর ওপর, তাই $OC+OD=CD$ **(প্রমাণিত)** |

::: tip সূত্র দিয়েও দেখা যায়
$AB=2\sqrt{r^2-d^2}$ সূত্রে $d$ যত বাড়ে জ্যা তত ছোট হয়। $d=0$ হলে জ্যা সবচেয়ে বড়, তখন $AB=2\sqrt{r^2}=2r$, অর্থাৎ ব্যাস।
:::

$10$ সেমি ব্যাসার্ধের বৃত্তে দূরত্ব বাড়লে জ্যা কীভাবে ছোট হয়, দেখো:

| দূরত্ব $d$ (সেমি) | $0$ | $6$ | $8$ | $10$-এর খুব কাছে |
|---|---|---|---|---|
| জ্যা $2\sqrt{100-d^2}$ (সেমি) | $20$ (ব্যাস) | $16$ | $12$ | $0$-এর খুব কাছে |

::: cards কোন তথ্য দেখলে কোন উপপাদ্য
- **জ্যা-এর মধ্যবিন্দু দেওয়া**
  কেন্দ্রের সঙ্গে যোগ করো; লম্ব পাবে (উপপাদ্য ১৭)।
- **কেন্দ্র থেকে লম্ব দেওয়া**
  জ্যা সমান দুই ভাগ হয় (১৭-এর বিপরীত)।
- **দুটি জ্যা সমান**
  কেন্দ্র থেকে দূরত্বও সমান (উপপাদ্য ১৮)।
- **দূরত্ব সমান**
  জ্যা দুটি সমান (উপপাদ্য ১৯)।
- **কেন্দ্র খুঁজতে হবে**
  জ্যা-এর লম্বদ্বিখণ্ডক আঁকো (অনুসিদ্ধান্ত ১)।
- **জ্যা-এর দৈর্ঘ্যের তুলনা**
  ব্যাস সবচেয়ে বড় (অনুসিদ্ধান্ত ৩)।
:::
