### অনুসিদ্ধান্ত: এক বাহু ও যেকোনো দুই কোণ

::: concept দুই কোণ জানলে তৃতীয়টি বিনামূল্যে
ধরো একটি ত্রিভুজের দুই কোণ $60^\circ$ ও $50^\circ$। তাহলে তৃতীয়টি $180^\circ-60^\circ-50^\circ=70^\circ$ হতেই হবে। তাই দুই জোড়া কোণ মিললে তৃতীয় জোড়াও মিলে যায়। এ কারণে জানা বাহুটি দুই কোণের মাঝে না থাকলেও চিন্তা নেই: তৃতীয় কোণটি বের করে বাহুটিকে মাঝে এনে ফেলা যায়।
:::

::: formula অনুসিদ্ধান্ত
একটি ত্রিভুজের একটি বাহু ও দুটি কোণ যথাক্রমে অপর একটি ত্রিভুজের একটি বাহু ও দুটি কোণের সমান হলে ত্রিভুজ দুটি সর্বসম।

**শর্ত:** সমান বাহু দুটি **অনুরূপ** হতে হবে, অর্থাৎ দুই ত্রিভুজে বাহু দুটি *সমান কোণের বিপরীতে* থাকবে।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৫১)
$\triangle ABC$ ও $\triangle DEF$-এ $BC=EF$ এবং $\angle B=\angle E$ ও $\angle C=\angle F$। দেখাও যে, $\triangle ABC\cong\triangle DEF$।

::: sol
::: fig চিত্র: $BC=EF$, $\angle B=\angle E$, $\angle C=\angle F$; ফলে $\angle A=\angle D$
<svg viewBox="0 0 405 195" width="380" class="anim">
<polygon points="100,60 25,160 175,160" class="fillA"/>
<line x1="97.8" y1="165.5" x2="97.8" y2="154.5" class="hl"/><line x1="102.2" y1="165.5" x2="102.2" y2="154.5" class="hl"/>
<path d="M 37 144 A 20 20 0 0 1 45 160" class="arc"/>
<path d="M 164.2 145.6 A 18 18 0 0 0 157 160" class="arc"/><path d="M 161.8 142.4 A 22 22 0 0 0 153 160" class="arc"/>
<text x="100" y="51" class="lbl" text-anchor="middle">A</text>
<text x="16" y="175" class="lbl" text-anchor="middle">B</text>
<text x="184" y="175" class="lbl" text-anchor="middle">C</text>
<path d="M 90.4 72.8 A 16 16 0 0 0 109.6 72.8" class="arc s1"/><path d="M 88 76 A 20 20 0 0 0 112 76" class="arc s1"/><path d="M 85.6 79.2 A 24 24 0 0 0 114.4 79.2" class="arc s1"/>
<polygon points="305,60 230,160 380,160" class="fillC"/>
<line x1="302.8" y1="165.5" x2="302.8" y2="154.5" class="hl"/><line x1="307.2" y1="165.5" x2="307.2" y2="154.5" class="hl"/>
<path d="M 242 144 A 20 20 0 0 1 250 160" class="arc"/>
<path d="M 369.2 145.6 A 18 18 0 0 0 362 160" class="arc"/><path d="M 366.8 142.4 A 22 22 0 0 0 358 160" class="arc"/>
<text x="305" y="51" class="lbl" text-anchor="middle">D</text>
<text x="221" y="175" class="lbl" text-anchor="middle">E</text>
<text x="389" y="175" class="lbl" text-anchor="middle">F</text>
<path d="M 295.4 72.8 A 16 16 0 0 0 314.6 72.8" class="arc s1"/><path d="M 293 76 A 20 20 0 0 0 317 76" class="arc s1"/><path d="M 290.6 79.2 A 24 24 0 0 0 319.4 79.2" class="arc s1"/>
</svg>
:::

**প্রথমে ইঙ্গিত অনুযায়ী তৃতীয় কোণ মেলাই।** ত্রিভুজের তিন কোণের সমষ্টি দুই সমকোণ, তাই

$$\angle A+\angle B+\angle C=\angle D+\angle E+\angle F$$

দুই পাশ থেকে সমান কোণগুলো বাদ দিলে ($\angle B=\angle E$, $\angle C=\angle F$)

$$\angle A=\angle D$$

অর্থাৎ দুই ত্রিভুজের তিনটি কোণই যথাক্রমে সমান।

**এবার উপপাদ্য ৪ প্রয়োগ করি।**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle B=\angle E$ | দেওয়া আছে |
| ২. $BC=EF$ | দেওয়া আছে; বাহুটি $\angle B$ ও $\angle C$-এর মাঝে |
| ৩. $\angle C=\angle F$ | দেওয়া আছে |
| ৪. $\therefore \triangle ABC\cong\triangle DEF$ **(দেখানো হলো)** | কোণ-বাহু-কোণ উপপাদ্য |

**লক্ষ করো:** এখানে $BC$ আগে থেকেই দুই কোণের মাঝে, তাই $\angle A=\angle D$ না বের করলেও চলত। ইঙ্গিতটি আসলে কাজে লাগে যখন বাহুটি দুই কোণের মাঝে **নেই**। নিচে সেটিই দেখো।
:::
:::

#### বাহুটি দুই কোণের মাঝে না থাকলে

ধরো, দেওয়া আছে $\angle B=\angle E$, $\angle C=\angle F$ এবং $AB=DE$। $AB$ বাহু $\angle B$ ও $\angle C$-এর মাঝে নেই, আছে $\angle A$ ও $\angle B$-এর মাঝে।

::: fig চিত্র: $AB$ ও $DE$ সমান কোণ $\angle C$ ও $\angle F$-এর বিপরীত বাহু
<svg viewBox="0 0 410 195" width="380" class="anim">
<polygon points="122.3,66.4 25,160 180,160" class="fillA"/>
<line x1="69.8" y1="109.2" x2="77.4" y2="117.1" class="hl"/>
<path d="M 39.4 146.1 A 20 20 0 0 1 45 160" class="arc"/>
<path d="M 170.6 144.7 A 18 18 0 0 0 162 160" class="arc"/><path d="M 168.5 141.3 A 22 22 0 0 0 158 160" class="arc"/>
<text x="122.3" y="57.4" class="lbl" text-anchor="middle">A</text>
<text x="16" y="175" class="lbl" text-anchor="middle">B</text>
<text x="189" y="175" class="lbl" text-anchor="middle">C</text>
<path d="M 110.7 77.5 A 16 16 0 0 0 130.7 80" class="arc s1"/><path d="M 107.8 80.2 A 20 20 0 0 0 132.8 83.4" class="arc s1"/><path d="M 105 83 A 24 24 0 0 0 134.9 86.8" class="arc s1"/>
<polygon points="327.3,66.4 230,160 385,160" class="fillC"/>
<line x1="274.8" y1="109.2" x2="282.4" y2="117.1" class="hl"/>
<path d="M 244.4 146.1 A 20 20 0 0 1 250 160" class="arc"/>
<path d="M 375.6 144.7 A 18 18 0 0 0 367 160" class="arc"/><path d="M 373.5 141.3 A 22 22 0 0 0 363 160" class="arc"/>
<text x="327.3" y="57.4" class="lbl" text-anchor="middle">D</text>
<text x="221" y="175" class="lbl" text-anchor="middle">E</text>
<text x="394" y="175" class="lbl" text-anchor="middle">F</text>
<path d="M 315.7 77.5 A 16 16 0 0 0 335.7 80" class="arc s1"/><path d="M 312.8 80.2 A 20 20 0 0 0 337.8 83.4" class="arc s1"/><path d="M 310 83 A 24 24 0 0 0 339.9 86.8" class="arc s1"/>
</svg>
:::

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle A=2$ সমকোণ $-(\angle B+\angle C)$ এবং $\angle D=2$ সমকোণ $-(\angle E+\angle F)$ | ত্রিভুজের তিন কোণের সমষ্টি দুই সমকোণ |
| ২. $\therefore \angle A=\angle D$ | $\angle B=\angle E$, $\angle C=\angle F$ |
| ৩. $\angle A=\angle D$, $AB=DE$, $\angle B=\angle E$ | ধাপ ২ ও দেওয়া তথ্য; এখন $AB$ দুই কোণের মাঝে |
| ৪. $\therefore \triangle ABC\cong\triangle DEF$ **(প্রমাণিত)** | কোণ-বাহু-কোণ উপপাদ্য |

::: warn যেকোনো সমান বাহু হলেই চলবে না
নিচের দুটি ত্রিভুজেই কোণ $60^\circ$, $50^\circ$ ও $70^\circ$ এবং দুটিতেই একটি করে $7$ সেমি বাহু আছে। তবু এরা সর্বসম **নয়**। কারণ $BC$ আছে $70^\circ$ কোণের বিপরীতে, আর $PQ$ আছে $50^\circ$ কোণের বিপরীতে। বাহু দুটি সমান, কিন্তু অনুরূপ নয়।

::: fig চিত্র: একই তিন কোণ, একটি করে $7$ সেমি বাহু, তবু অসমান ত্রিভুজ
<svg viewBox="0 0 445 205" width="410">
<polygon points="89.9,66.2 30,170 177,170" class="fillA"/>
<path d="M 38 156.1 A 16 16 0 0 1 46 170" class="arc"/>
<path d="M 166.7 157.7 A 16 16 0 0 0 161 170" class="arc"/><path d="M 164.1 154.7 A 20 20 0 0 0 157 170" class="arc"/>
<text x="62" y="163" class="num small" text-anchor="middle">60°</text>
<text x="140" y="163" class="num small" text-anchor="middle">50°</text>
<path d="M 81.9 80.1 A 16 16 0 0 0 100.2 78.5" class="arc"/><path d="M 79.9 83.5 A 20 20 0 0 0 102.8 81.5" class="arc"/><path d="M 77.9 87 A 24 24 0 0 0 105.3 84.6" class="arc"/>
<text x="93" y="104" class="num small" text-anchor="middle">70°</text>
<text x="89.9" y="57.2" class="lbl" text-anchor="middle">A</text>
<text x="21" y="185" class="lbl" text-anchor="middle">B</text>
<text x="186" y="185" class="lbl" text-anchor="middle">C</text>
<polygon points="308.5,42.7 235,170 415.3,170" class="fillB"/>
<path d="M 243 156.1 A 16 16 0 0 1 251 170" class="arc"/>
<path d="M 405 157.7 A 16 16 0 0 0 399.3 170" class="arc"/><path d="M 402.5 154.7 A 20 20 0 0 0 395.3 170" class="arc"/>
<text x="267" y="163" class="num small" text-anchor="middle">60°</text>
<text x="378.3" y="163" class="num small" text-anchor="middle">50°</text>
<path d="M 300.5 56.6 A 16 16 0 0 0 318.8 55" class="arc"/><path d="M 298.5 60 A 20 20 0 0 0 321.4 58" class="arc"/><path d="M 296.5 63.5 A 24 24 0 0 0 323.9 61.1" class="arc"/>
<text x="311.6" y="81" class="num small" text-anchor="middle">70°</text>
<text x="308.5" y="33.7" class="lbl" text-anchor="middle">P</text>
<text x="226" y="185" class="lbl" text-anchor="middle">Q</text>
<text x="424.3" y="185" class="lbl" text-anchor="middle">R</text>
<text x="103.5" y="188" class="num" text-anchor="middle">7 সেমি</text>
<text x="261.8" y="106.3" class="num" text-anchor="end">7 সেমি</text>
</svg>
:::
:::

::: example বাড়তি উদাহরণ ১০: কোণের সমদ্বিখণ্ডকের উপরের বিন্দু
$P$ বিন্দুটি $\angle AOB$-এর সমদ্বিখণ্ডকের উপর অবস্থিত। $PM\perp OA$ এবং $PN\perp OB$। প্রমাণ করো যে, $PM=PN$।

::: sol
::: fig চিত্র: $P$ থেকে কোণের দুই বাহুর উপর লম্ব
<svg viewBox="0 0 290 240" width="280" class="anim">
<line x1="35" y1="120" x2="234.6" y2="13.9"/>
<line x1="35" y1="120" x2="234.6" y2="226.1"/>
<line x1="35" y1="120" x2="265" y2="120" class="aux s1"/>
<path d="M 61.5 105.9 A 30 30 0 0 1 65 120" class="arc s1"/>
<path d="M 61.5 134.1 A 30 30 0 0 0 65 120" class="arc s1"/>
<line x1="235" y1="120" x2="190.9" y2="37.1" pathLength="1" class="draw hl s2"/>
<line x1="235" y1="120" x2="190.9" y2="202.9" pathLength="1" class="draw hl s2"/>
<path d="M 181.2 42.3 L 186.4 52 L 196.1 46.8" class="thin s3"/>
<path d="M 181.2 197.7 L 186.4 188 L 196.1 193.2" class="thin s3"/>
<text x="23" y="125" class="lbl" text-anchor="middle">O</text>
<text x="246.6" y="18.9" class="lbl" text-anchor="middle">A</text>
<text x="246.6" y="231.1" class="lbl" text-anchor="middle">B</text>
<text x="245" y="112" class="lbl s1" text-anchor="middle">P</text>
<text x="184.9" y="27.1" class="lbl s2" text-anchor="middle">M</text>
<text x="184.9" y="222.9" class="lbl s2" text-anchor="middle">N</text>
<circle cx="235" cy="120" r="2.5" class="dot s1"/>
</svg>
:::

**বিশেষ নির্বচন:** $OP$, $\angle AOB$-এর সমদ্বিখণ্ডক; $PM\perp OA$ ও $PN\perp OB$। প্রমাণ করতে হবে, $PM=PN$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle OMP$ ও $\triangle ONP$-এ $\angle MOP=\angle NOP$ | $OP$ সমদ্বিখণ্ডক |
| ২. $\angle OMP=\angle ONP=90^\circ$ | $PM\perp OA$, $PN\perp OB$ |
| ৩. $OP=OP$ | সাধারণ বাহু; দুই ত্রিভুজেই সমকোণের বিপরীতে, তাই অনুরূপ |
| ৪. $\therefore \triangle OMP\cong\triangle ONP$ | অনুসিদ্ধান্ত: এক বাহু ও দুই কোণ |
| ৫. $\therefore PM=PN$ **(প্রমাণিত)** | সর্বসম ত্রিভুজের অনুরূপ বাহু |
:::
:::

### উপপাদ্য ৫: সমকোণী ত্রিভুজের অতিভুজ-বাহু

::: concept দেয়ালে হেলানো মই
সমান লম্বা দুটি মই দুটি খাড়া দেয়ালে হেলান দেওয়া আছে, আর দুটির মাথাই মাটি থেকে সমান উঁচুতে। তাহলে মই দুটির গোড়া দেয়াল থেকে সমান দূরে থাকতেই হবে। এখানে মই হলো **অতিভুজ**, দেয়ালের উচ্চতা হলো একটি **বাহু**, আর দেয়াল ও মাটির মাঝের কোণ **সমকোণ**।
:::

মনে রেখো, সমকোণী ত্রিভুজে সমকোণের বিপরীত বাহুই *অতিভুজ*; এটি তিন বাহুর মধ্যে সবচেয়ে বড়।

::: formula উপপাদ্য ৫ (সমকোণী ত্রিভুজের অতিভুজ-বাহু উপপাদ্য)
দুটি সমকোণী ত্রিভুজের অতিভুজ দুটি সমান হলে এবং একটির এক বাহু অপরটির অনুরূপ এক বাহুর সমান হলে ত্রিভুজ দুটি সর্বসম।

$$\angle B=\angle E=90^\circ,\quad AC=DF,\quad AB=DE \;\Rightarrow\; \triangle ABC\cong\triangle DEF$$
:::

**প্রমাণের বুদ্ধি:** উপপাদ্য ৩-এর মতোই। একটি ত্রিভুজকে উল্টে অন্যটির গায়ে গায়ে লাগাই। সমকোণ দুটি পাশাপাশি বসে সরলরেখা তৈরি করবে, আর পুরো ছবিটি হবে একটি বড় সমদ্বিবাহু ত্রিভুজ।

::: fig চিত্র: $\triangle ABC$-কে উল্টে $\triangle DEG$ অবস্থানে বসালে $\triangle DGF$ সমদ্বিবাহু হয়
<svg viewBox="0 0 425 190" width="410" class="anim">
<polygon points="35,40 35,155 130,155" class="fillA"/>
<path d="M 35 144 L 46 144 L 46 155" class="thin"/>
<line x1="78.3" y1="101" x2="86.7" y2="94" class="hl"/>
<line x1="29.5" y1="95.2" x2="40.5" y2="95.2" class="hl"/><line x1="29.5" y1="99.8" x2="40.5" y2="99.8" class="hl"/>
<text x="35" y="31" class="lbl" text-anchor="middle">A</text>
<text x="26" y="170" class="lbl" text-anchor="middle">B</text>
<text x="139" y="170" class="lbl" text-anchor="middle">C</text>
<polygon points="300,40 300,155 395,155" class="fillC s1"/>
<path d="M 300 144 L 311 144 L 311 155" class="thin s1"/>
<line x1="343.3" y1="101" x2="351.7" y2="94" class="hl s1"/>
<line x1="294.5" y1="95.2" x2="305.5" y2="95.2" class="hl s1"/><line x1="294.5" y1="99.8" x2="305.5" y2="99.8" class="hl s1"/>
<text x="300" y="31" class="lbl s1" text-anchor="middle">D</text>
<text x="300" y="173" class="lbl s1" text-anchor="middle">E</text>
<text x="404" y="170" class="lbl s1" text-anchor="middle">F</text>
<polygon points="300,40 300,155 205,155" class="fillA s2"/>
<path d="M 300 144 L 289 144 L 289 155" class="thin s2"/>
<line x1="248.3" y1="94" x2="256.7" y2="101" class="hl s2"/>
<text x="196" y="170" class="lbl s2" text-anchor="middle">G</text>
<path d="M 217.7 139.6 A 20 20 0 0 1 225 155" class="arc s3"/>
<path d="M 382.3 139.6 A 20 20 0 0 0 375 155" class="arc s3"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$ ও $\triangle DEF$ সমকোণী ত্রিভুজ, যাদের $\angle B$ ও $\angle E$ সমকোণ, অতিভুজ $AC=$ অতিভুজ $DF$ এবং $AB=DE$। প্রমাণ করতে হবে যে, $\triangle ABC\cong\triangle DEF$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABC$-কে $\triangle DEF$-এর উপর এমনভাবে বসাই যেন $B$ বিন্দু $E$-এর উপর, $BA$ বাহু $ED$ বরাবর এবং $C$ বিন্দু $DE$-এর যে পাশে $F$ আছে তার বিপরীত পাশে পড়ে। $C$-এর নতুন অবস্থান $G$ | উপরিপাতন পদ্ধতি |
| ২. $A$ বিন্দু $D$-এর উপর পড়বে | $AB=DE$ |
| $\therefore DG=AC$, $\angle G=\angle C$, $\angle DEG=\angle B=1$ সমকোণ | $\triangle DEG$ হলো $\triangle ABC$-এর নতুন অবস্থান |

এবার দেখাই, $DGF$ একটি সমদ্বিবাহু ত্রিভুজ।

| ধাপ | যথার্থতা |
|:---|:---|
| ৩. $\angle DEF+\angle DEG=1$ সমকোণ $+\,1$ সমকোণ $=1$ সরলকোণ | প্রত্যেকে সমকোণ |
| $\therefore GEF$ একটি সরলরেখা, তাই $DGF$ একটি ত্রিভুজ | সন্নিহিত দুই কোণের সমষ্টি এক সরলকোণ |
| $\triangle DGF$-এ $DG=DF$ | $DG=AC$ এবং $AC=DF$ |
| $\therefore \angle F=\angle G=\angle C$ | উপপাদ্য ২ এবং ধাপ ২ |
| ৪. $\triangle ABC$ ও $\triangle DEF$-এ $\angle B=\angle E$, $\angle C=\angle F$ এবং $AB=$ অনুরূপ $DE$ | প্রত্যেকে সমকোণ; ধাপ ৩; দেওয়া আছে |
| $\therefore \triangle ABC\cong\triangle DEF$ **(প্রমাণিত)** | এক বাহু ও দুই কোণ (কোণ-বাহু-কোণের অনুসিদ্ধান্ত) |

::: tip শেষ ধাপটি খেয়াল করো
$AB$ বাহু $\angle B$ ও $\angle C$-এর মাঝে নেই। তবে $\angle B=\angle E$ ও $\angle C=\angle F$ হওয়ায় $\angle A=\angle D$-ও হয়, আর $AB$ আছে $\angle A$ ও $\angle B$-এর মাঝে। তাই পাঠ্যবই এই ধাপে কারণ হিসেবে "কোণ-বাহু-কোণ উপপাদ্য" লিখেছে।
:::

::: example বাড়তি উদাহরণ ১১: সমদ্বিবাহু ত্রিভুজের শীর্ষ থেকে লম্ব
$\triangle ABC$-এ $AB=AC$ এবং $AD\perp BC$। প্রমাণ করো যে, $AD$ ভূমি $BC$ এবং শিরঃকোণ $\angle BAC$ উভয়কেই সমদ্বিখণ্ডিত করে। $BC=6$ সেমি হলে $BD$ কত?

::: sol
::: fig চিত্র: $AB=AC$ এবং $AD\perp BC$
<svg viewBox="0 0 260 190" width="185" class="anim">
<polygon points="130,30 50,160 210,160" class="fillA"/>
<line x1="85.3" y1="92.1" x2="94.7" y2="97.9" class="hl"/>
<line x1="165.3" y1="97.9" x2="174.7" y2="92.1" class="hl"/>
<line x1="130" y1="30" x2="130" y2="160" pathLength="1" class="draw aux s1"/>
<path d="M 130 149 L 141 149 L 141 160" class="thin s2"/>
<path d="M 130 149 L 119 149 L 119 160" class="thin s2"/>
<text x="130" y="21" class="lbl" text-anchor="middle">A</text>
<text x="41" y="175" class="lbl" text-anchor="middle">B</text>
<text x="219" y="175" class="lbl" text-anchor="middle">C</text>
<text x="130" y="178" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $AB=AC$ এবং $AD\perp BC$। প্রমাণ করতে হবে, $BD=CD$ এবং $\angle BAD=\angle CAD$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ ও $\triangle ACD$-এ $\angle ADB=\angle ADC=90^\circ$ | $AD\perp BC$ |
| ২. অতিভুজ $AB=$ অতিভুজ $AC$ | দেওয়া আছে |
| ৩. $AD=AD$ | সাধারণ বাহু |
| ৪. $\therefore \triangle ABD\cong\triangle ACD$ | অতিভুজ-বাহু উপপাদ্য |
| ৫. $\therefore BD=CD$ এবং $\angle BAD=\angle CAD$ **(প্রমাণিত)** | অনুরূপ বাহু ও অনুরূপ কোণ |

$BC=6$ সেমি হলে $BD=\dfrac{6}{2}=3$ সেমি।

**উত্তর:** $BD=3$ সেমি।
:::
:::

::: warn অতিভুজ-বাহু কখন খাটবে না
- ত্রিভুজ দুটি **সমকোণী** না হলে এই উপপাদ্য ব্যবহার করা যাবে না। আগে সমকোণটি দেখাও।
- সমকোণের দুই পাশের বাহু দুটি যদি সমান দেওয়া থাকে (অতিভুজ নয়), তবে কারণ হবে **বাহু-কোণ-বাহু**।
:::

### কোন শর্ত কখন ব্যবহার করব

::: tree কী কী মিলেছে দেখে সিদ্ধান্ত নাও
- **কোন তিনটি অংশ মিলেছে?**
  - **তিন বাহু** — সর্বসম (উপপাদ্য ৩)
  - **দুই বাহু, এক কোণ**
    - **কোণটি মাঝে** — সর্বসম (উপপাদ্য ১)
    - **সমকোণ ও অতিভুজ** — সর্বসম (উপপাদ্য ৫)
    - **অন্য কোণ** — নিশ্চিত নয় (১০.১-এর সতর্কতা দেখো)
  - **এক বাহু, দুই কোণ** — অনুরূপ বাহু হলে সর্বসম (উপপাদ্য ৪ ও অনুসিদ্ধান্ত)
  - **তিন কোণ** — নিশ্চিত নয়
:::

::: compare সর্বসমতার শর্তগুলো এক নজরে
| শর্ত | কী কী মিলতে হবে | কখন মনে পড়বে |
|---|---|---|
| **বাহু-কোণ-বাহু** (উপপাদ্য ১) | দুই বাহু ও তাদের অন্তর্ভুক্ত কোণ | সমান দুই বাহুর মাঝের কোণটি জানা |
| **বাহু-বাহু-বাহু** (উপপাদ্য ৩) | তিন বাহু | কোনো কোণের কথা বলা নেই |
| **কোণ-বাহু-কোণ** (উপপাদ্য ৪) | দুই কোণ ও মাঝের বাহু | এক বাহুর দুই মাথায় সমান কোণ |
| **এক বাহু ও দুই কোণ** (অনুসিদ্ধান্ত) | দুই কোণ ও অনুরূপ যেকোনো বাহু | বাহুটি কোণ দুটির মাঝে নেই |
| **অতিভুজ-বাহু** (উপপাদ্য ৫) | সমকোণ, অতিভুজ ও আরেক বাহু | "লম্ব" আছে, অতিভুজ সমান |
:::

::: warn তিন কোণ মিললেই সর্বসম নয়
নিচের দুটি সমবাহু ত্রিভুজের সব কোণ $60^\circ$, কিন্তু একটির বাহু $2$ সেমি, অন্যটির $4$ সেমি। আকৃতি এক, মাপ আলাদা; একটি অন্যটির উপর বসালে মিলবে না। সর্বসমতার প্রমাণে **অন্তত এক জোড়া অনুরূপ বাহু** সমান দেখাতেই হবে।

::: fig চিত্র: তিন কোণ সমান, তবু সর্বসম নয়
<svg viewBox="0 0 340 195" width="220">
<polygon points="67.5,95 30,160 105,160" class="fillA"/>
<path d="M 61 106.3 A 13 13 0 0 0 74 106.3" class="arc"/>
<path d="M 43 160 A 13 13 0 0 0 36.5 148.7" class="arc"/>
<path d="M 98.5 148.7 A 13 13 0 0 0 92 160" class="arc"/>
<text x="55" y="154" class="num small" text-anchor="middle">60°</text>
<text x="67.5" y="178" class="num" text-anchor="middle">2 সেমি</text>
<polygon points="235,30.1 160,160 310,160" class="fillB"/>
<path d="M 228.5 41.4 A 13 13 0 0 0 241.5 41.4" class="arc"/>
<path d="M 173 160 A 13 13 0 0 0 166.5 148.7" class="arc"/>
<path d="M 303.5 148.7 A 13 13 0 0 0 297 160" class="arc"/>
<text x="185" y="154" class="num small" text-anchor="middle">60°</text>
<text x="235" y="178" class="num" text-anchor="middle">4 সেমি</text>
</svg>
:::
:::

::: steps সর্বসমতা দিয়ে প্রমাণ লেখার ধাপ
1. **লক্ষ্য দেখো:** যে বাহু বা কোণ সমান দেখাতে হবে, সেগুলো কোন দুটি ত্রিভুজে আছে খুঁজে বের করো।
2. **চিত্রে দাগ দাও:** দেওয়া সমান বাহুতে একই দাগ, সমান কোণে একই চাপ বসাও।
3. **লুকানো মিল খোঁজো:** সাধারণ বাহু, বিপ্রতীপ কোণ, সমকোণ, সমদ্বিখণ্ডক।
4. **শর্ত বাছাই করো:** তিনটি মিল পেলে উপরের তালিকা থেকে ঠিক শর্তটির নাম লেখো।
5. **সিদ্ধান্ত লেখো:** অনুরূপ শীর্ষের ক্রম ঠিক রেখে $\cong$ লেখো, তারপর অনুরূপ বাহু বা কোণ সমান বলো।
:::

::: example বাড়তি উদাহরণ ১২: শর্তের নাম বলো
নিচের প্রতিটি ক্ষেত্রে $\triangle ABC\cong\triangle DEF$ বলা যায় কি? গেলে কোন শর্তে?

(ক) $AB=DE$, $BC=EF$, $CA=FD$  (খ) $\angle A=\angle D$, $\angle B=\angle E$, $AB=DE$

(গ) $\angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$  (ঘ) $\angle A=\angle D$, $\angle B=\angle E$, $BC=EF$

(ঙ) $\angle B=\angle E=90^\circ$, $AC=DF$, $BC=EF$  (চ) $\angle B=\angle E=90^\circ$, $AB=DE$, $BC=EF$

::: sol
| ক্ষেত্র | সর্বসম? | কারণ |
|---|---|:---|
| (ক) | হ্যাঁ | তিন বাহু সমান: বাহু-বাহু-বাহু |
| (খ) | হ্যাঁ | $AB$ আছে $\angle A$ ও $\angle B$-এর মাঝে: কোণ-বাহু-কোণ |
| (গ) | নিশ্চিত নয় | কোনো বাহু সমান দেওয়া নেই |
| (ঘ) | হ্যাঁ | $BC$ ও $EF$ সমান কোণ $\angle A$ ও $\angle D$-এর বিপরীতে: এক বাহু ও দুই কোণ |
| (ঙ) | হ্যাঁ | $AC$ ও $DF$ অতিভুজ: অতিভুজ-বাহু |
| (চ) | হ্যাঁ | সমকোণটি সমান দুই বাহুর মাঝে: বাহু-কোণ-বাহু |
:::
:::
