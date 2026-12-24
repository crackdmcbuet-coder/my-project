## অনুশীলনী ১০.২

::: tip এই অনুশীলনীতে যা যা লাগবে
- **উপপাদ্য ২:** ত্রিভুজের দুটি বাহু সমান হলে তাদের বিপরীত কোণ দুটিও সমান।
- **ত্রিভুজ সর্বসম হওয়ার শর্ত:** বাহু-কোণ-বাহু (উপপাদ্য ১), বাহু-বাহু-বাহু (উপপাদ্য ৩), কোণ-বাহু-কোণ (উপপাদ্য ৪), সমকোণী ত্রিভুজের অতিভুজ-বাহু (উপপাদ্য ৫)।
- **উপপাদ্য ৪-এর অনুসিদ্ধান্ত:** দুটি কোণ ও একটি অনুরূপ বাহু সমান হলেও ত্রিভুজ দুটি সর্বসম।
- **কৌশল:** যে দুটি বাহু বা কোণ সমান দেখাতে হবে, আগে খোঁজো তারা কোন দুটি ত্রিভুজে আছে। ত্রিভুজ দুটি সর্বসম দেখাতে পারলেই তাদের অনুরূপ বাহু ও অনুরূপ কোণ সমান।
:::

::: q ১
$\triangle ABC$ এ $AB=AC$ এবং $O$, $\triangle ABC$ এর অভ্যন্তরে এমন একটি বিন্দু যেন $OB=OC$ হয়। প্রমাণ করো যে, $\angle AOB=\angle AOC$।
:::
::: sol
::: fig চিত্র: $AB=AC$ এবং $OB=OC$
<svg viewBox="0 0 320 230" width="300" class="anim">
<polygon points="160,30 160,140 50,200" class="fillA s3"/>
<polygon points="160,30 160,140 270,200" class="fillB s3"/>
<polygon points="160,30 50,200 270,200"/>
<line x1="160" y1="140" x2="50" y2="200" pathLength="1" class="draw s1 aux"/>
<line x1="160" y1="140" x2="270" y2="200" pathLength="1" class="draw s1 aux"/>
<line x1="160" y1="30" x2="160" y2="140" pathLength="1" class="draw s2 hl"/>
<path d="M110 118.3 L100 111.7" class="thin"/>
<path d="M220 111.7 L210 118.3" class="thin"/>
<path d="M109.8 174.2 L104.1 163.7 M105.9 176.3 L100.2 165.8" class="s1"/>
<path d="M215.9 163.7 L210.2 174.2 M219.8 165.8 L214.1 176.3" class="s1"/>
<path d="M160 125 A15 15 0 0 0 146.8 147.2" class="arc s4"/>
<path d="M160 125 A15 15 0 0 1 173.2 147.2" class="arc s4"/>
<circle cx="160" cy="140" r="2.5" class="dot s1"/>
<text x="160" y="20" class="lbl" text-anchor="middle">A</text>
<text x="37" y="208" class="lbl" text-anchor="middle">B</text>
<text x="283" y="208" class="lbl" text-anchor="middle">C</text>
<text x="160" y="160" class="lbl s1" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এ $AB=AC$। ত্রিভুজের ভেতরে $O$ বিন্দুতে $OB=OC$। প্রমাণ করতে হবে যে, $\angle AOB=\angle AOC$।

**অঙ্কন:** $A,O$ যোগ করি।

**প্রমাণ:** $\triangle AOB$ ও $\triangle AOC$ নিই।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=AC$ | দেওয়া আছে |
| ২. $OB=OC$ | দেওয়া আছে |
| ৩. $AO=AO$ | সাধারণ বাহু |
| ৪. $\therefore \triangle AOB\cong\triangle AOC$ | বাহু-বাহু-বাহু উপপাদ্য |
| ৫. $\therefore \angle AOB=\angle AOC$ | সর্বসম ত্রিভুজের অনুরূপ কোণ (সমান বাহু $AB$ ও $AC$ এর বিপরীত কোণ) |

**(প্রমাণিত)**
:::

::: q ২
$\triangle ABC$ এর $AB$ ও $AC$ বাহুতে যথাক্রমে $D$ ও $E$ এমন দুটি বিন্দু যেন $BD=CE$ এবং $BE=CD$। প্রমাণ করো যে, $\angle ABC=\angle ACB$।
:::
::: sol
$\angle ABC$ আছে $\triangle DBC$ তে, আর $\angle ACB$ আছে $\triangle ECB$ তে। মূল চিত্রে ত্রিভুজ দুটি একে অপরের উপর পড়ে আছে, তাই আলাদা করে এঁকে নিলে মেলানো সহজ।

::: fig চিত্র: বাঁয়ে মূল চিত্র; ডানে $\triangle DBC$ ও $\triangle ECB$ আলাদা করে আঁকা
<svg viewBox="0 0 645 215" width="550" class="anim">
<polygon points="110,30 30,180 190,180"/>
<line x1="74" y1="97.5" x2="190" y2="180" pathLength="1" class="draw s1 sA"/>
<line x1="146" y1="97.5" x2="30" y2="180" pathLength="1" class="draw s1 sB"/>
<path d="M46.7 135.9 L57.3 141.6" class="s1"/>
<path d="M162.7 141.6 L173.3 135.9" class="s1"/>
<path d="M159.2 150.7 L152.2 160.5 M162.8 153.3 L155.9 163.1" class="s1"/>
<path d="M67.8 160.5 L60.8 150.7 M64.1 163.1 L57.2 153.3" class="s1"/>
<text x="110" y="20" class="lbl" text-anchor="middle">A</text>
<text x="18" y="192" class="lbl" text-anchor="middle">B</text>
<text x="202" y="192" class="lbl" text-anchor="middle">C</text>
<text x="61" y="99.5" class="lbl s1" text-anchor="middle">D</text>
<text x="159" y="99.5" class="lbl s1" text-anchor="middle">E</text>
<polygon points="289,97.5 245,180 405,180" class="fillA s2"/>
<path d="M261.7 135.9 L272.3 141.6" class="s2"/>
<path d="M348.6 132.6 L341.7 142.3 M352.3 135.2 L345.4 144.9" class="s2"/>
<path d="M320.5 174 L320.5 186 M325 174 L325 186 M329.5 174 L329.5 186" class="s2"/>
<path d="M265 180 A20 20 0 0 0 254.4 162.4" class="arc s4"/>
<text x="289" y="88.5" class="lbl s2" text-anchor="middle">D</text>
<text x="237" y="196" class="lbl s2" text-anchor="middle">B</text>
<text x="413" y="196" class="lbl s2" text-anchor="middle">C</text>
<polygon points="571,97.5 455,180 615,180" class="fillB s3"/>
<path d="M587.7 141.6 L598.3 135.9" class="s3"/>
<path d="M518.3 142.3 L511.4 132.6 M514.6 144.9 L507.7 135.2" class="s3"/>
<path d="M530.5 174 L530.5 186 M535 174 L535 186 M539.5 174 L539.5 186" class="s3"/>
<path d="M595 180 A20 20 0 0 1 605.6 162.4" class="arc s4"/>
<text x="571" y="88.5" class="lbl s3" text-anchor="middle">E</text>
<text x="447" y="196" class="lbl s3" text-anchor="middle">B</text>
<text x="623" y="196" class="lbl s3" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এর $AB$ বাহুতে $D$ ও $AC$ বাহুতে $E$ বিন্দু; $BD=CE$ এবং $BE=CD$। প্রমাণ করতে হবে যে, $\angle ABC=\angle ACB$।

**প্রমাণ:** $\triangle DBC$ ও $\triangle ECB$ নিই।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $BD=CE$ | দেওয়া আছে |
| ২. $CD=BE$ | দেওয়া আছে |
| ৩. $BC=CB$ | সাধারণ বাহু |
| ৪. $\therefore \triangle DBC\cong\triangle ECB$ | বাহু-বাহু-বাহু উপপাদ্য |
| ৫. $\therefore \angle DBC=\angle ECB$ | সর্বসম ত্রিভুজের অনুরূপ কোণ (সমান বাহু $CD$ ও $BE$ এর বিপরীত কোণ) |
| ৬. অর্থাৎ $\angle ABC=\angle ACB$ | $D$, $AB$ এর উপর এবং $E$, $AC$ এর উপর অবস্থিত |

**(প্রমাণিত)**
:::

::: q ৩
চিত্রে, $AB=AC$, $BD=DC$ এবং $BE=CF$। প্রমাণ করো যে, $\angle EDB=\angle FDC$।

::: fig চিত্র: প্রশ্ন ৩
<svg viewBox="0 0 320 180" width="280">
<polygon points="160,30 50,150 270,150"/>
<line x1="105" y1="90" x2="160" y2="150"/>
<line x1="215" y1="90" x2="160" y2="150"/>
<text x="160" y="20" class="lbl" text-anchor="middle">A</text>
<text x="37" y="158" class="lbl" text-anchor="middle">B</text>
<text x="283" y="158" class="lbl" text-anchor="middle">C</text>
<text x="160" y="169" class="lbl" text-anchor="middle">D</text>
<text x="93" y="85" class="lbl" text-anchor="middle">E</text>
<text x="227" y="85" class="lbl" text-anchor="middle">F</text>
</svg>
:::
:::
::: sol
::: fig চিত্র: $\triangle BED$ ও $\triangle CFD$
<svg viewBox="0 0 320 180" width="300" class="anim">
<polygon points="50,150 105,90 160,150" class="fillA s3"/>
<polygon points="270,150 215,90 160,150" class="fillB s3"/>
<polygon points="160,30 50,150 270,150"/>
<line x1="105" y1="90" x2="160" y2="150"/>
<line x1="215" y1="90" x2="160" y2="150"/>
<path d="M73.1 115.9 L81.9 124.1" class="s1"/>
<path d="M238.1 124.1 L246.9 115.9" class="s1"/>
<path d="M102.8 144 L102.8 156 M107.2 144 L107.2 156" class="s1"/>
<path d="M212.8 144 L212.8 156 M217.2 144 L217.2 156" class="s1"/>
<path d="M70 150 A20 20 0 0 0 63.5 135.3" class="arc s2"/>
<path d="M250 150 A20 20 0 0 1 256.5 135.3" class="arc s2"/>
<path d="M143 150 A17 17 0 0 1 148.5 137.5 M139 150 A21 21 0 0 1 145.8 134.5" class="arc s4"/>
<path d="M177 150 A17 17 0 0 0 171.5 137.5 M181 150 A21 21 0 0 0 174.2 134.5" class="arc s4"/>
<text x="160" y="20" class="lbl" text-anchor="middle">A</text>
<text x="37" y="158" class="lbl" text-anchor="middle">B</text>
<text x="283" y="158" class="lbl" text-anchor="middle">C</text>
<text x="160" y="169" class="lbl" text-anchor="middle">D</text>
<text x="93" y="85" class="lbl" text-anchor="middle">E</text>
<text x="227" y="85" class="lbl" text-anchor="middle">F</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এ $AB=AC$। $BC$ এর উপর $D$, $AB$ এর উপর $E$ ও $AC$ এর উপর $F$ বিন্দু; $BD=DC$ এবং $BE=CF$। প্রমাণ করতে হবে যে, $\angle EDB=\angle FDC$।

**প্রমাণ:** প্রথমে $\triangle ABC$ থেকে ভূমির দুই কোণ সমান দেখাই, তারপর $\triangle BED$ ও $\triangle CFD$ মেলাই।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABC$ এ $AB=AC$, তাই $\angle ABC=\angle ACB$ | সমান বাহুর বিপরীত কোণ সমান (উপপাদ্য ২) |
| ২. অর্থাৎ $\angle EBD=\angle FCD$ | $E$, $D$, $F$ যথাক্রমে $AB$, $BC$, $AC$ এর উপর |
| ৩. $\triangle BED$ ও $\triangle CFD$ এ $BE=CF$ | দেওয়া আছে |
| ৪. $BD=CD$ | দেওয়া আছে |
| ৫. অন্তর্ভুক্ত $\angle EBD$ = অন্তর্ভুক্ত $\angle FCD$ | ধাপ ২ |
| ৬. $\therefore \triangle BED\cong\triangle CFD$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৭. $\therefore \angle EDB=\angle FDC$ | সর্বসম ত্রিভুজের অনুরূপ কোণ (সমান বাহু $BE$ ও $CF$ এর বিপরীত কোণ) |

**(প্রমাণিত)**
:::

::: q ৪
চিত্রে, $AB=AC$ এবং $\angle BAD=\angle CAE$। প্রমাণ করো যে, $AD=AE$।

::: fig চিত্র: প্রশ্ন ৪
<svg viewBox="0 0 360 180" width="300">
<polygon points="180,30 50,150 310,150"/>
<line x1="180" y1="30" x2="120" y2="150"/>
<line x1="180" y1="30" x2="240" y2="150"/>
<text x="180" y="20" class="lbl" text-anchor="middle">A</text>
<text x="120" y="169" class="lbl" text-anchor="middle">B</text>
<text x="240" y="169" class="lbl" text-anchor="middle">C</text>
<text x="42" y="169" class="lbl" text-anchor="middle">D</text>
<text x="318" y="169" class="lbl" text-anchor="middle">E</text>
</svg>
:::
:::
::: sol
::: fig চিত্র: $\triangle ABD$ ও $\triangle ACE$
<svg viewBox="0 0 360 180" width="330" class="anim">
<polygon points="180,30 120,150 50,150" class="fillA s4"/>
<polygon points="180,30 240,150 310,150" class="fillB s4"/>
<polygon points="180,30 50,150 310,150"/>
<line x1="180" y1="30" x2="120" y2="150"/>
<line x1="180" y1="30" x2="240" y2="150"/>
<path d="M152.4 98.7 L141.6 93.3" class="s1"/>
<path d="M218.4 93.3 L207.6 98.7" class="s1"/>
<path d="M164.8 60.4 A34 34 0 0 1 155 53.1" class="arc s1"/>
<path d="M195.2 60.4 A34 34 0 0 0 205 53.1" class="arc s1"/>
<path d="M126.3 137.5 A14 14 0 0 1 134 150" class="arc s2"/>
<path d="M233.7 137.5 A14 14 0 0 0 226 150" class="arc s2"/>
<path d="M127.6 134.8 A17 17 0 0 0 103 150 M129.4 131.2 A21 21 0 0 0 99 150" class="arc s3"/>
<path d="M232.4 134.8 A17 17 0 0 1 257 150 M230.6 131.2 A21 21 0 0 1 261 150" class="arc s3"/>
<text x="180" y="20" class="lbl" text-anchor="middle">A</text>
<text x="120" y="169" class="lbl" text-anchor="middle">B</text>
<text x="240" y="169" class="lbl" text-anchor="middle">C</text>
<text x="42" y="169" class="lbl" text-anchor="middle">D</text>
<text x="318" y="169" class="lbl" text-anchor="middle">E</text>
</svg>
:::

**বিশেষ নির্বচন:** $D,B,C,E$ একই সরলরেখায়। $AB=AC$ এবং $\angle BAD=\angle CAE$। প্রমাণ করতে হবে যে, $AD=AE$।

**প্রমাণ:** $AD$ আছে $\triangle ABD$ তে, $AE$ আছে $\triangle ACE$ তে। এদের একটি বাহু ও একটি কোণ দেওয়াই আছে; আরেকটি কোণ বের করি।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABC$ এ $AB=AC$, তাই $\angle ABC=\angle ACB$ | সমান বাহুর বিপরীত কোণ সমান (উপপাদ্য ২) |
| ২. $\angle ABD=180^\circ-\angle ABC$ | $DBC$ সরলরেখা, তাই $B$ তে কোণ দুটির যোগফল $180^\circ$ |
| ৩. $\angle ACE=180^\circ-\angle ACB$ | $BCE$ সরলরেখা, তাই $C$ তে কোণ দুটির যোগফল $180^\circ$ |
| ৪. $\therefore \angle ABD=\angle ACE$ | ধাপ ১, ২ ও ৩ |
| ৫. $\triangle ABD$ ও $\triangle ACE$ এ $\angle BAD=\angle CAE$ | দেওয়া আছে |
| ৬. কোণ সংলগ্ন বাহু $AB$ = অনুরূপ বাহু $AC$ | দেওয়া আছে |
| ৭. $\therefore \triangle ABD\cong\triangle ACE$ | কোণ-বাহু-কোণ উপপাদ্য (ধাপ ৪, ৫ ও ৬) |
| ৮. $\therefore AD=AE$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |

**(প্রমাণিত)**
:::

::: q ৫
$ABCD$ চতুর্ভুজে $AC$, $\angle BAD$ এবং $\angle BCD$ এর সমদ্বিখণ্ডক। প্রমাণ করো যে, $\angle B=\angle D$।
:::
::: sol
::: fig চিত্র: $AC$ কর্ণ $\angle A$ ও $\angle C$ উভয়কে সমদ্বিখণ্ডিত করেছে
<svg viewBox="0 0 330 235" width="310" class="anim">
<polygon points="40,115 130,205 290,115" class="fillA s3"/>
<polygon points="40,115 130,25 290,115" class="fillB s3"/>
<polygon points="40,115 130,205 290,115 130,25"/>
<line x1="40" y1="115" x2="290" y2="115" pathLength="1" class="draw s1 hl"/>
<path d="M66 115 A26 26 0 0 1 58.4 133.4" class="arc s2"/>
<path d="M66 115 A26 26 0 0 0 58.4 96.6" class="arc s2"/>
<path d="M256 115 A34 34 0 0 0 260.4 131.7 M252 115 A38 38 0 0 0 256.9 133.6" class="arc s2"/>
<path d="M256 115 A34 34 0 0 1 260.4 98.3 M252 115 A38 38 0 0 1 256.9 96.4" class="arc s2"/>
<path d="M119.4 194.4 A15 15 0 0 1 143.1 197.6 M116.6 191.6 A19 19 0 0 1 146.6 195.7 M113.7 188.7 A23 23 0 0 1 150 193.7" class="arc s4"/>
<path d="M119.4 35.6 A15 15 0 0 0 143.1 32.4 M116.6 38.4 A19 19 0 0 0 146.6 34.3 M113.7 41.3 A23 23 0 0 0 150 36.3" class="arc s4"/>
<text x="26" y="120" class="lbl" text-anchor="middle">A</text>
<text x="304" y="120" class="lbl" text-anchor="middle">C</text>
<text x="130" y="225" class="lbl" text-anchor="middle">B</text>
<text x="130" y="16" class="lbl" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ চতুর্ভুজের কর্ণ $AC$, $\angle BAD$ ও $\angle BCD$ উভয়কে সমান দুই ভাগে ভাগ করেছে। প্রমাণ করতে হবে যে, $\angle B=\angle D$, অর্থাৎ $\angle ABC=\angle ADC$।

**প্রমাণ:** $\triangle ABC$ ও $\triangle ADC$ নিই।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle BAC=\angle DAC$ | $AC$, $\angle BAD$ এর সমদ্বিখণ্ডক |
| ২. $\angle BCA=\angle DCA$ | $AC$, $\angle BCD$ এর সমদ্বিখণ্ডক |
| ৩. কোণ সংলগ্ন বাহু $AC=AC$ | সাধারণ বাহু |
| ৪. $\therefore \triangle ABC\cong\triangle ADC$ | কোণ-বাহু-কোণ উপপাদ্য |
| ৫. $\therefore \angle ABC=\angle ADC$, অর্থাৎ $\angle B=\angle D$ | সর্বসম ত্রিভুজের অনুরূপ কোণ (সাধারণ বাহু $AC$ এর বিপরীত কোণ) |

**(প্রমাণিত)**
:::
