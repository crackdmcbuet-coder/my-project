### সমান্তরাল রেখার উপপাদ্যগুলোর প্রমাণ

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১২২)
সমান্তরাল সরলরেখার বিকল্প সংজ্ঞার সাহায্যে সমান্তরাল সরলরেখা সংক্রান্ত উপপাদ্যগুলো প্রমাণ করো।

::: steps কী কী প্রমাণ করব
1. **কোণের তিন ধর্ম:** সমান্তরাল রেখায় অনুরূপ কোণ সমান, একান্তর কোণ সমান, একই পাশের অন্তঃস্থ কোণ সম্পূরক।
2. **বিপরীত উপপাদ্য:** ঐ তিনটির যেকোনো একটি সত্য হলেই রেখা দুটি সমান্তরাল।
3. **তৃতীয় রেখা:** একই রেখার সমান্তরাল দুটি রেখা পরস্পর সমান্তরাল।
4. **সংজ্ঞা ক ও গ সমতুল্য:** "কখনো ছেদ করে না" আর "একান্তর কোণ সমান" একই কথা।
5. **সংজ্ঞা খ ও গ সমতুল্য:** "সমান লম্ব-দূরত্ব" আর "একান্তর কোণ সমান" একই কথা।
:::

::: sol প্রমাণ ১: সমান্তরাল রেখায় কোণের তিন ধর্ম
::: fig চিত্র: $AB\parallel CD$, ছেদক $PQ$
<svg viewBox="0 0 400 225" width="370" class="anim">
<line x1="40" y1="70" x2="360" y2="70" pathLength="1" class="draw s1"/>
<line x1="40" y1="150" x2="360" y2="150" pathLength="1" class="draw s1"/>
<text x="28" y="75" class="lbl s1" text-anchor="middle">A</text>
<text x="372" y="75" class="lbl s1" text-anchor="middle">B</text>
<text x="28" y="155" class="lbl s1" text-anchor="middle">C</text>
<text x="372" y="155" class="lbl s1" text-anchor="middle">D</text>
<line x1="136.7" y1="203.2" x2="267.3" y2="16.8" pathLength="1" class="aux draw s2"/>
<text x="274.2" y="11.9" class="lbl s2" text-anchor="middle">P</text>
<text x="129.8" y="218.1" class="lbl s2" text-anchor="middle">Q</text>
<text x="216" y="61" class="lbl s2" text-anchor="middle">E</text>
<text x="190" y="171" class="lbl s2" text-anchor="middle">F</text>
<path d="M 174 150 L 194 150 A 20 20 0 0 0 185.5 133.6 Z" class="fillA s3" stroke="none"/>
<path d="M 194 150 A 20 20 0 0 0 185.5 133.6" class="arc s3"/>
<path d="M 230 70 L 250 70 A 20 20 0 0 0 241.5 53.6 Z" class="fillA s4" stroke="none"/>
<path d="M 250 70 A 20 20 0 0 0 241.5 53.6" class="arc s4"/>
<path d="M 230 70 L 210 70 A 20 20 0 0 0 218.5 86.4 Z" class="fillA s5" stroke="none"/>
<path d="M 210 70 A 20 20 0 0 0 218.5 86.4" class="arc s5"/>
<path d="M 230 70 L 222 81.5 A 14 14 0 0 0 244 70 Z" class="fillB s6" stroke="none"/>
<path d="M 222 81.5 A 14 14 0 0 0 244 70" class="arc s6"/>
</svg>
:::

**বিশেষ নির্বচন:** $AB\parallel CD$ এবং $PQ$ তাদের যথাক্রমে $E$ ও $F$ বিন্দুতে ছেদ করেছে। প্রমাণ করতে হবে, (ক) $\angle PEB=\angle EFD$, (খ) $\angle AEF=\angle EFD$, (গ) $\angle BEF+\angle EFD=$ দুই সমকোণ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle PEB=\angle EFD$ | অনুরূপ কোণ; $AB\parallel CD$ (সংজ্ঞা গ) |
| ২. $\angle PEB=\angle AEF$ | বিপ্রতীপ কোণ |
| ৩. $\therefore \angle AEF=\angle EFD$ | ধাপ ১ ও ২ |
| ৪. $\angle AEF+\angle BEF=$ দুই সমকোণ | $AB$ রেখার $E$ বিন্দুতে সন্নিহিত কোণ |
| ৫. $\therefore \angle EFD+\angle BEF=$ দুই সমকোণ | ধাপ ৩ থেকে $\angle AEF$-এর বদলে $\angle EFD$ বসিয়ে |

**(প্রমাণিত)**
:::

::: sol প্রমাণ ২: বিপরীত উপপাদ্য (কোণ থেকে সমান্তরাল)
**বিশেষ নির্বচন:** ওপরের চিত্রের মতো $PQ$ রেখা $AB$ ও $CD$-কে $E$ ও $F$ বিন্দুতে ছেদ করেছে; তবে $AB\parallel CD$ দেওয়া *নেই*। প্রমাণ করতে হবে, নিচের যেকোনো একটি সত্য হলেই $AB\parallel CD$।

**প্রমাণ:** সংজ্ঞা গ অনুযায়ী অনুরূপ বা একান্তর কোণ সমান দেখালেই যথেষ্ট।

| দেওয়া আছে | কেন $AB\parallel CD$ |
|:---|:---|
| (ক) $\angle PEB=\angle EFD$ | অনুরূপ কোণ সমান, তাই সংজ্ঞা গ অনুযায়ী $AB\parallel CD$ |
| (খ) $\angle AEF=\angle EFD$ | একান্তর কোণ সমান, তাই সংজ্ঞা গ অনুযায়ী $AB\parallel CD$ |
| (গ) $\angle BEF+\angle EFD=180^\circ$ | $\angle BEF+\angle AEF=180^\circ$ (সন্নিহিত কোণ)। দুটি তুলনা করে $\angle AEF=\angle EFD$; এরা একান্তর কোণ, তাই $AB\parallel CD$ |

**(প্রমাণিত)**
:::

::: sol প্রমাণ ৩: একই রেখার সমান্তরাল দুটি রেখা পরস্পর সমান্তরাল
::: fig চিত্র: $AB\parallel EF$ ও $CD\parallel EF$; ছেদক $PQ$
<svg viewBox="0 0 400 240" width="350" class="anim">
<line x1="40" y1="55" x2="360" y2="55" pathLength="1" class="draw s1"/>
<text x="28" y="60" class="lbl s1" text-anchor="middle">A</text>
<text x="372" y="60" class="lbl s1" text-anchor="middle">B</text>
<line x1="40" y1="115" x2="360" y2="115" pathLength="1" class="draw s1"/>
<text x="28" y="120" class="lbl s1" text-anchor="middle">C</text>
<text x="372" y="120" class="lbl s1" text-anchor="middle">D</text>
<line x1="40" y1="175" x2="360" y2="175" pathLength="1" class="draw s1"/>
<text x="28" y="180" class="lbl s1" text-anchor="middle">E</text>
<text x="372" y="180" class="lbl s1" text-anchor="middle">F</text>
<line x1="158.2" y1="214" x2="268" y2="23.8" pathLength="1" class="aux draw s2"/>
<text x="274" y="18.4" class="lbl s2" text-anchor="middle">P</text>
<text x="152.2" y="229.4" class="lbl s2" text-anchor="middle">Q</text>
<text x="264" y="75" class="lbl s2" text-anchor="middle">G</text>
<text x="229.4" y="135" class="lbl s2" text-anchor="middle">H</text>
<text x="194.7" y="195" class="lbl s2" text-anchor="middle">K</text>
<path d="M 250 55 L 230 55 A 20 20 0 0 0 240 72.3 Z" class="fillA s3" stroke="none"/>
<path d="M 230 55 A 20 20 0 0 0 240 72.3" class="arc s3"/>
<path d="M 180.7 175 L 200.7 175 A 20 20 0 0 0 190.7 157.7 Z" class="fillA s3" stroke="none"/>
<path d="M 200.7 175 A 20 20 0 0 0 190.7 157.7" class="arc s3"/>
<path d="M 215.4 115 L 235.4 115 A 20 20 0 0 0 225.4 97.7 Z" class="fillB s4" stroke="none"/>
<path d="M 235.4 115 A 20 20 0 0 0 225.4 97.7" class="arc s4"/>
</svg>
:::

**বিশেষ নির্বচন:** $AB\parallel EF$ এবং $CD\parallel EF$। প্রমাণ করতে হবে, $AB\parallel CD$।

**অঙ্কন:** ছেদক $PQ$ আঁকি, যা $AB$, $CD$, $EF$-কে যথাক্রমে $G$, $H$, $K$ বিন্দুতে ছেদ করে।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AGK=\angle GKF$ | $AB\parallel EF$; একান্তর কোণ |
| ২. $\angle GHD=\angle GKF$ | $CD\parallel EF$; অনুরূপ কোণ |
| ৩. $\therefore \angle AGK=\angle GHD$, অর্থাৎ $\angle AGH=\angle GHD$ | ধাপ ১ ও ২; $H$ বিন্দুটি $GK$-এর ওপর |
| ৪. $\therefore AB\parallel CD$ | $AB$ ও $CD$-এর একান্তর কোণ সমান |

**(প্রমাণিত)**
:::

::: sol প্রমাণ ৪: সংজ্ঞা ক ও সংজ্ঞা গ সমতুল্য
**প্রথম অংশ (গ থেকে ক): একান্তর কোণ সমান হলে রেখা দুটি কখনো ছেদ করে না।**

বিরোধ পদ্ধতিতে প্রমাণ করি। ধরি $\angle AEF=\angle EFD$, তবু $AB$ ও $CD$ ডান দিকে $K$ বিন্দুতে ছেদ করেছে।

::: fig চিত্র: ধরে নেওয়া (আসলে অসম্ভব) অবস্থা; $EL=FK$
<svg viewBox="0 0 495 235" width="440" class="anim">
<line x1="41.1" y1="30.6" x2="459.1" y2="146.7" pathLength="1" class="draw s1"/>
<line x1="105" y1="206" x2="460" y2="135" pathLength="1" class="draw s1"/>
<text x="29.1" y="31.6" class="lbl s1" text-anchor="middle">A</text>
<text x="471.1" y="155.7" class="lbl s1" text-anchor="middle">B</text>
<text x="93" y="211" class="lbl s1" text-anchor="middle">C</text>
<text x="472" y="136" class="lbl s1" text-anchor="middle">D</text>
<line x1="255" y1="90" x2="235" y2="180" pathLength="1" class="aux draw s2"/>
<text x="259" y="80" class="lbl s2" text-anchor="middle">E</text>
<text x="237" y="202" class="lbl s2" text-anchor="middle">F</text>
<circle cx="435" cy="140" r="2.5" class="dot s1"/>
<text x="435" y="130" class="lbl s1" text-anchor="middle">K</text>
<path d="M 255 90 L 237.7 85.2 A 18 18 0 0 0 251.1 107.6 Z" class="fillA s3" stroke="none"/>
<path d="M 237.7 85.2 A 18 18 0 0 0 251.1 107.6" class="arc s3"/>
<path d="M 235 180 L 252.7 176.5 A 18 18 0 0 0 238.9 162.4 Z" class="fillA s3" stroke="none"/>
<path d="M 252.7 176.5 A 18 18 0 0 0 238.9 162.4" class="arc s3"/>
<circle cx="58.5" cy="35.4" r="2.5" class="dot s4"/>
<text x="62.5" y="25.4" class="lbl s4" text-anchor="middle">L</text>
<line x1="255" y1="90" x2="58.5" y2="35.4" pathLength="1" class="hl draw s4"/>
<line x1="235" y1="180" x2="435" y2="140" pathLength="1" class="hl draw s4"/>
<line x1="58.5" y1="35.4" x2="235" y2="180" class="dash hl s5"/>
</svg>
:::

**অঙ্কন:** $EA$ রশ্মি থেকে $FK$-এর সমান করে $EL$ অংশ কাটি। $L$, $F$ যোগ করি।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle LEF$ ও $\triangle KFE$-এ $EL=FK$ | অঙ্কন অনুসারে |
| ২. $EF=FE$ | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle LEF=$ অন্তর্ভুক্ত $\angle KFE$ | ধরে নেওয়া একান্তর কোণ-সমতা |
| ৪. $\therefore \triangle LEF\cong\triangle KFE$, তাই $\angle LFE=\angle KEF$ | বাহু-কোণ-বাহু সর্বসমতা (উপপাদ্য ৫) |
| ৫. $\angle LFE+\angle KFE$ $=\angle KEF+\angle LEF$ $=$ দুই সমকোণ | ধাপ ৩ ও ৪; $L$, $E$, $K$ এক রেখায় |
| ৬. $\therefore L$, $F$, $K$ এক রেখায়, অর্থাৎ $L$ বিন্দুটি $CD$ রেখার ওপর | $L$ ও $K$ বিন্দু $EF$-এর দুই পাশে এবং সন্নিহিত কোণের সমষ্টি দুই সমকোণ |
| ৭. $\therefore AB$ ও $CD$-এর দুটি সাধারণ বিন্দু $L$ ও $K$ | ধাপ ৬ |

কিন্তু দুটি ভিন্ন সরলরেখার সর্বাধিক একটি সাধারণ বিন্দু থাকে। তাই ধরে নেওয়াটি ভুল। বাম দিকে মিললেও একই যুক্তি খাটে; তখন $\angle BEF$ ও $\angle EFC$ কোণ দুটি নিতে হয়, এরাও সমান, কারণ এরা যথাক্রমে $\angle AEF$ ও $\angle EFD$-এর সম্পূরক। অতএব $AB$ ও $CD$ কখনো ছেদ করে না।

**দ্বিতীয় অংশ (ক থেকে গ): রেখা দুটি কখনো ছেদ না করলে একান্তর কোণ সমান।**

ইউক্লিডের মূল পঞ্চম স্বীকার্য কাজে লাগাই। ছেদকের দুই পাশের অন্তঃস্থ কোণের সমষ্টি মোট
$$(\angle BEF+\angle EFD)+(\angle AEF+\angle EFC)=360^\circ$$
কারণ $E$ বিন্দুতে $180^\circ$ এবং $F$ বিন্দুতে $180^\circ$।

| যদি $\angle BEF+\angle EFD$ | তাহলে |
|:---|:---|
| $180^\circ$-এর **কম** হয় | রেখা দুটি $B$, $D$-এর দিকে মিলবে; কিন্তু তারা ছেদ করে না, তাই অসম্ভব |
| $180^\circ$-এর **বেশি** হয় | অন্য পাশের সমষ্টি $180^\circ$-এর কম, তাই $A$, $C$-এর দিকে মিলবে; এটিও অসম্ভব |
| ঠিক $180^\circ$ হয় | একমাত্র সম্ভব অবস্থা |

$\therefore \angle BEF+\angle EFD=180^\circ$। আবার $\angle BEF+\angle AEF=180^\circ$। অতএব $\angle AEF=\angle EFD$, অর্থাৎ একান্তর কোণ সমান। **(প্রমাণিত)**
:::

::: sol প্রমাণ ৫: সংজ্ঞা খ ও সংজ্ঞা গ সমতুল্য
::: fig চিত্র: $EM\perp CD$, $GN\perp CD$; ছেদক $EN$
<svg viewBox="0 0 400 200" width="360" class="anim">
<line x1="40" y1="55" x2="350" y2="55" pathLength="1" class="draw s1"/>
<line x1="40" y1="160" x2="350" y2="160" pathLength="1" class="draw s1"/>
<text x="28" y="60" class="lbl s1" text-anchor="middle">A</text>
<text x="362" y="60" class="lbl s1" text-anchor="middle">B</text>
<text x="28" y="165" class="lbl s1" text-anchor="middle">C</text>
<text x="362" y="165" class="lbl s1" text-anchor="middle">D</text>
<line x1="110" y1="55" x2="110" y2="160" pathLength="1" class="aux draw s2"/>
<line x1="270" y1="55" x2="270" y2="160" pathLength="1" class="aux draw s2"/>
<path d="M 110 150 h 10 v 10" class="thin s2"/>
<path d="M 270 150 h 10 v 10" class="thin s2"/>
<text x="110" y="45" class="lbl s2" text-anchor="middle">E</text>
<text x="270" y="45" class="lbl s2" text-anchor="middle">G</text>
<text x="110" y="182" class="lbl s2" text-anchor="middle">M</text>
<text x="270" y="182" class="lbl s2" text-anchor="middle">N</text>
<line x1="110" y1="55" x2="270" y2="160" pathLength="1" class="hl draw s3"/>
<path d="M 131.7 69.3 A 26 26 0 0 0 136 55" class="arc s4"/>
<path d="M 248.3 145.7 A 26 26 0 0 0 244 160" class="arc s4"/>
<path d="M 110 72 A 17 17 0 0 0 124.2 64.3" class="arc sC s5"/>
<path d="M 270 143 A 17 17 0 0 0 255.8 150.7" class="arc sC s5"/>
</svg>
:::

**অঙ্কন:** $AB$ রেখার ওপর যেকোনো দুটি বিন্দু $E$ ও $G$ নিই। $EM\perp CD$ ও $GN\perp CD$ আঁকি এবং $E$, $N$ যোগ করি।

$\angle EMD=\angle GND=90^\circ$ (অনুরূপ কোণ সমান), তাই $EM\parallel GN$। আবার $EN$ এদের ছেদক, তাই একান্তর $\angle MEN=\angle GNE$। এই ফলটি নিচের দুই অংশেই লাগবে।

**প্রথম অংশ (গ থেকে খ):** $AB\parallel CD$ হলে প্রমাণ করতে হবে, $EM=GN$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle EMN$ ও $\triangle NGE$-এ $\angle ENM=\angle NEG$ | $AB\parallel CD$; একান্তর কোণ |
| ২. $\angle MEN=\angle GNE$ | $EM\parallel GN$; একান্তর কোণ |
| ৩. $EN=NE$ | সাধারণ বাহু |
| ৪. $\therefore \triangle EMN\cong\triangle NGE$ | কোণ-বাহু-কোণ সর্বসমতা (উপপাদ্য ৯) |
| ৫. $\therefore EM=GN$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |

$E$ ও $G$ যেকোনো বিন্দু, তাই $AB$-এর প্রতিটি বিন্দু $CD$ থেকে সমান দূরে।

**দ্বিতীয় অংশ (খ থেকে গ):** $EM=GN$ হলে (এবং $E$, $G$ বিন্দু $CD$-এর একই পাশে থাকলে) প্রমাণ করতে হবে, $AB\parallel CD$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle EMN$ ও $\triangle NGE$-এ $EM=NG$ | দেওয়া আছে |
| ২. $EN=NE$ | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle MEN=$ অন্তর্ভুক্ত $\angle GNE$ | $EM\parallel GN$; একান্তর কোণ |
| ৪. $\therefore \triangle EMN\cong\triangle NGE$, তাই $\angle ENM=\angle NEG$ | বাহু-কোণ-বাহু সর্বসমতা (উপপাদ্য ৫) |
| ৫. $\therefore AB\parallel CD$ | $\angle ENM$ ও $\angle NEG$ হলো $AB$, $CD$-এর একান্তর কোণ এবং এরা সমান |

**(প্রমাণিত)**

প্রমাণ ৪ ও ৫ মিলিয়ে ক, খ, গ তিনটি সংজ্ঞাই পরস্পর সমতুল্য। প্রমাণ ৪ থেকে আরও বোঝা যায়, *একটি* ছেদকের বেলায় একান্তর কোণ সমান হলেই রেখা দুটি কখনো মেলে না, আর তখন *যেকোনো* ছেদকের বেলায়ই একান্তর কোণ সমান হয়।
:::
:::

::: tip কোন দিকে যাচ্ছ, খেয়াল রাখো
সমান্তরাল *দেওয়া থাকলে* কোণের সম্পর্ক পাও (প্রমাণ ১); সমান্তরাল *প্রমাণ করতে হলে* আগে কোণের সম্পর্ক দেখাতে হয় (প্রমাণ ২)। যা প্রমাণ করতে হবে, সেটিকেই যুক্তি হিসেবে লিখে ফেলো না।
:::
