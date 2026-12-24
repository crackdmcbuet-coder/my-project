::: q ৮
নিচের প্রতিটি সদৃশ ত্রিভুজ জোড়া থেকে $y$ এর মান বের করো।

::: fig প্রথম জোড়া
<svg viewBox="0 0 330 220" width="310">
<polygon points="30,110 102,110 102,56" class="fillA"/>
<polygon points="150,190 294,190 294,82" class="fillB"/>
<text x="18" y="116" class="lbl" text-anchor="middle">A</text>
<text x="112" y="124" class="lbl" text-anchor="middle">B</text>
<text x="106" y="48" class="lbl" text-anchor="middle">C</text>
<text x="138" y="196" class="lbl" text-anchor="middle">L</text>
<text x="306" y="204" class="lbl" text-anchor="middle">M</text>
<text x="300" y="74" class="lbl" text-anchor="middle">N</text>
<text x="66" y="128" class="num" text-anchor="middle">8</text>
<text x="110" y="88" class="num" text-anchor="start">6</text>
<text x="60" y="78" class="lbl b" text-anchor="middle">y</text>
<text x="222" y="208" class="num" text-anchor="middle">16</text>
<text x="302" y="140" class="num" text-anchor="start">12</text>
<text x="210" y="128" class="num" text-anchor="middle">20</text>
</svg>
:::

::: fig দ্বিতীয় জোড়া (একই চিহ্ন দেওয়া কোণ দুটি সমান)
<svg viewBox="0 0 330 220" width="310">
<polygon points="30,120 102,120 95.8,58.6" class="fillA"/>
<polygon points="290,190 170,190 180.3,87.7" class="fillB"/>
<circle cx="44" cy="114.5" r="2.5" class="dot"/>
<path d="M88 120 A14 14 0 0 1 100.6 106.1" class="arc"/>
<circle cx="276" cy="184.5" r="2.5" class="dot"/>
<path d="M184 190 A14 14 0 0 0 171.4 176.1" class="arc"/>
<text x="18" y="126" class="lbl" text-anchor="middle">D</text>
<text x="114" y="130" class="lbl" text-anchor="middle">E</text>
<text x="95.8" y="50.6" class="lbl" text-anchor="middle">F</text>
<text x="302" y="198" class="lbl" text-anchor="middle">P</text>
<text x="158" y="198" class="lbl" text-anchor="middle">Q</text>
<text x="180.3" y="79.7" class="lbl" text-anchor="middle">R</text>
<text x="66" y="138" class="num" text-anchor="middle">6</text>
<text x="52" y="82" class="num" text-anchor="middle">7.5</text>
<text x="230" y="208" class="num" text-anchor="middle">10</text>
<text x="250" y="134" class="lbl b" text-anchor="middle">y</text>
</svg>
:::

(বইয়ের চিত্রে শীর্ষবিন্দুর নাম নেই; লেখার সুবিধার জন্য এখানে নাম দেওয়া হলো।)
:::
::: sol
দুটি ত্রিভুজ সদৃশ হলে তাদের **অনুরূপ বাহুগুলোর অনুপাত সমান**। তাই আগে কোন বাহুর অনুরূপ কোনটি তা মেলাব, তারপর অনুপাত সমান লিখব।

**প্রথম জোড়া:** ছোট ত্রিভুজের $6$, $8$, $y$ এর অনুরূপ বাহু বড় ত্রিভুজের যথাক্রমে $12$, $16$, $20$। অর্থাৎ $\triangle ABC$ ও $\triangle LMN$ সদৃশ।

$$\begin{aligned}
\frac{AC}{LN} &= \frac{BC}{MN} \\
\frac{y}{20} &= \frac{6}{12} \\
y &= \frac{6\times 20}{12} \\
&= 10
\end{aligned}$$

যাচাই: $\dfrac{6}{12}=\dfrac{8}{16}=\dfrac{10}{20}=\dfrac12$। তিনটি অনুপাতই সমান।

**দ্বিতীয় জোড়া:** এখানে বড় ত্রিভুজটি উল্টো দিকে মুখ করে আছে। তাই চিহ্ন দেখে কোণ মেলাও।

- ফোঁটা চিহ্নের কোণ: $\angle D=\angle P$
- চাপ চিহ্নের কোণ: $\angle E=\angle Q$

তাহলে $D$ এর অনুরূপ $P$, $E$ এর অনুরূপ $Q$ এবং $F$ এর অনুরূপ $R$। সুতরাং $DE$ এর অনুরূপ বাহু $PQ$ এবং $DF$ এর অনুরূপ বাহু $PR$।

$$\begin{aligned}
\frac{PR}{DF} &= \frac{PQ}{DE} \\
\frac{y}{7.5} &= \frac{10}{6} \\
y &= \frac{10\times 7.5}{6} \\
&= \frac{75}{6} \\
&= 12.5
\end{aligned}$$

যাচাই: $\dfrac{10}{6}=\dfrac53$ এবং $\dfrac{12.5}{7.5}=\dfrac53$।

**উত্তর:** প্রথম জোড়ায় $y=10$; দ্বিতীয় জোড়ায় $y=12.5$
:::

::: q ৯
প্রমাণ করো যে, চিত্রের ত্রিভুজ তিনটি সদৃশ।

::: fig চিত্র: $\angle DGF$ সমকোণ এবং $GE\perp DF$
<svg viewBox="0 0 350 240" width="320">
<polygon points="40,190 133.6,65.2 300,190" class="fillA"/>
<line x1="133.6" y1="65.2" x2="133.6" y2="190" class=""/>
<path d="M122.6 190 L122.6 179 L133.6 179" class="thin"/>
<path d="M127 74 L135.8 80.6 L142.4 71.8" class="thin"/>
<text x="28" y="196" class="lbl" text-anchor="middle">D</text>
<text x="312" y="196" class="lbl" text-anchor="middle">F</text>
<text x="133.6" y="207" class="lbl" text-anchor="middle">E</text>
<text x="133.6" y="56.2" class="lbl" text-anchor="middle">G</text>
<text x="70" y="122" class="num" text-anchor="end">3 সেমি</text>
<text x="236" y="116" class="num" text-anchor="start">4 সেমি</text>
<line x1="40" y1="220" x2="300" y2="220" class="arrow2 thin"/>
<text x="170" y="236" class="num" text-anchor="middle">5 সেমি</text>
</svg>
:::
:::
::: sol
চিত্রে তিনটি ত্রিভুজ লুকিয়ে আছে: বড়টি $\triangle DGF$, বাঁ দিকের ছোটটি $\triangle DEG$ এবং ডান দিকের ছোটটি $\triangle GEF$।

**বিশেষ নির্বচন:** $\triangle DGF$ এ $\angle DGF=90^\circ$ এবং $GE\perp DF$। প্রমাণ করতে হবে যে, $\triangle DGF$, $\triangle DEG$ ও $\triangle GEF$ পরস্পর সদৃশ।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle DEG$ ও $\triangle DGF$ এ $\angle DEG=\angle DGF$ | প্রত্যেকে এক সমকোণ |
| ২. $\angle EDG=\angle GDF$ | একই কোণ $\angle D$, দুই ত্রিভুজেই আছে |
| ৩. $\therefore \triangle DEG$ ও $\triangle DGF$ সদৃশ | কোণ-কোণ শর্ত |
| ৪. $\triangle GEF$ ও $\triangle DGF$ এ $\angle GEF=\angle DGF$ | প্রত্যেকে এক সমকোণ |
| ৫. $\angle EFG=\angle GFD$ | একই কোণ $\angle F$, দুই ত্রিভুজেই আছে |
| ৬. $\therefore \triangle GEF$ ও $\triangle DGF$ সদৃশ | কোণ-কোণ শর্ত |
| ৭. $\triangle DEG$ ও $\triangle GEF$ এ $\angle DEG=\angle GEF$ | প্রত্যেকে এক সমকোণ |
| ৮. $\angle EDG=\angle EGF$ | ৬ নং ধাপের সদৃশ ত্রিভুজে $\angle D$ এর অনুরূপ কোণ $\angle EGF$ |
| ৯. $\therefore \triangle DEG$ ও $\triangle GEF$ সদৃশ | কোণ-কোণ শর্ত |

সুতরাং ত্রিভুজ তিনটি পরস্পর সদৃশ। **(প্রমাণিত)**

ত্রিভুজ তিনটি আলাদা করে একই ভঙ্গিতে বসালে মিলটি চোখে দেখা যায়। চাপ চিহ্নের কোণগুলো সমান, ফোঁটা চিহ্নের কোণগুলোও সমান।

::: fig চিত্র: তিনটি সদৃশ ত্রিভুজ, একই ভঙ্গিতে
<svg viewBox="0 0 400 170" width="380" class="anim">
<polygon points="18,40 18,130 138,130" pathLength="1" class="draw fillA s1"/>
<path d="M18 121 L27 121 L27 130" class="thin s1"/>
<path d="M18 54 A14 14 0 0 0 29.2 48.4" class="arc s1"/>
<circle cx="121.9" cy="124.6" r="2.5" class="dot s1"/>
<text x="18" y="33" class="lbl s1" text-anchor="middle">D</text>
<text x="14" y="146" class="lbl s1" text-anchor="middle">G</text>
<text x="142" y="146" class="lbl s1" text-anchor="middle">F</text>
<polygon points="172,76 172,130 244,130" pathLength="1" class="draw fillB s2"/>
<path d="M172 121 L181 121 L181 130" class="thin s2"/>
<path d="M172 90 A14 14 0 0 0 183.2 84.4" class="arc s2"/>
<circle cx="227.9" cy="124.6" r="2.5" class="dot s2"/>
<text x="172" y="69" class="lbl s2" text-anchor="middle">D</text>
<text x="168" y="146" class="lbl s2" text-anchor="middle">E</text>
<text x="248" y="146" class="lbl s2" text-anchor="middle">G</text>
<polygon points="278,58 278,130 374,130" pathLength="1" class="draw fillC s3"/>
<path d="M278 121 L287 121 L287 130" class="thin s3"/>
<path d="M278 72 A14 14 0 0 0 289.2 66.4" class="arc s3"/>
<circle cx="357.9" cy="124.6" r="2.5" class="dot s3"/>
<text x="278" y="51" class="lbl s3" text-anchor="middle">G</text>
<text x="274" y="146" class="lbl s3" text-anchor="middle">E</text>
<text x="378" y="146" class="lbl s3" text-anchor="middle">F</text>
<text x="78" y="164" class="bn s1" text-anchor="middle">বড়</text>
<text x="208" y="164" class="bn s2" text-anchor="middle">বাঁ দিকের ছোট</text>
<text x="326" y="164" class="bn s3" text-anchor="middle">ডান দিকের ছোট</text>
</svg>
:::

::: tip
প্রমাণে $3$, $4$, $5$ সেমি মাপগুলো লাগেনি। যেকোনো সমকোণী ত্রিভুজে সমকোণের শীর্ষ থেকে অতিভুজের উপর লম্ব টানলে এমন তিনটি সদৃশ ত্রিভুজ পাওয়া যায়।
:::
:::

::: q ১০
চতুর্ভুজ দুটির অনুরূপ কোণ ও অনুরূপ বাহুগুলো চিহ্নিত করো। চতুর্ভুজ দুটি সদৃশ কি-না যাচাই করো।

::: fig চিত্র: চতুর্ভুজ $PAXT$ ও চতুর্ভুজ $BKGF$
<svg viewBox="0 0 420 225" width="390">
<polygon points="28,107.5 200.4,34.8 207.2,149 99.7,194.6" class="fillA"/>
<polygon points="291.5,77.6 327.5,30 393.5,51.8 393.5,110.9" class="fillB"/>
<text x="210.4" y="28.8" class="lbl" text-anchor="middle">A</text>
<text x="220.2" y="157" class="lbl" text-anchor="middle">X</text>
<text x="95.7" y="212.6" class="lbl" text-anchor="middle">T</text>
<text x="15" y="109.5" class="lbl" text-anchor="middle">P</text>
<text x="323.5" y="21" class="lbl" text-anchor="middle">K</text>
<text x="406.5" y="53.8" class="lbl" text-anchor="middle">G</text>
<text x="403.5" y="124.9" class="lbl" text-anchor="middle">F</text>
<text x="278.5" y="83.6" class="lbl" text-anchor="middle">B</text>
</svg>
:::
:::
::: sol
বইয়ে কোনো মাপ দেওয়া নেই। তাই চাঁদা দিয়ে কোণ এবং স্কেল দিয়ে বাহু মেপে যাচাই করতে হবে।

::: steps যাচাইয়ের ধাপ
1. **কোণ মাপো:** প্রায় সমান কোণগুলো দিয়ে জোড়া বানাও।
2. **বাহু মেলাও:** অনুরূপ শীর্ষ দুটির মাঝের বাহুই অনুরূপ বাহু।
3. **অনুপাত বের করো:** চারটি অনুপাতই সমান কি না দেখো।
4. **সিদ্ধান্ত নাও:** কোণ সমান **এবং** বাহু সমানুপাতিক, দুটিই ঠিক হলে তবেই সদৃশ।
:::

**ধাপ ১: অনুরূপ কোণ**

| $PAXT$ এর কোণ | $BKGF$ এর অনুরূপ কোণ |
|---|---|
| $\angle A\approx 70^\circ$ | $\angle B\approx 71^\circ$ |
| $\angle X\approx 110^\circ$ | $\angle K\approx 109^\circ$ |
| $\angle T\approx 107^\circ$ | $\angle G\approx 108^\circ$ |
| $\angle P\approx 73^\circ$ | $\angle F\approx 72^\circ$ |

মাপার সামান্য ভুল বাদ দিলে অনুরূপ কোণগুলো সমান ধরা যায়।

**ধাপ ২: অনুরূপ বাহু।** $A$ ↔ $B$, $X$ ↔ $K$, $T$ ↔ $G$, $P$ ↔ $F$। তাই $PA$ ও $FB$, $AX$ ও $BK$, $XT$ ও $KG$, $TP$ ও $GF$ অনুরূপ বাহু। নিচের চিত্রে অনুরূপ বাহু একই রঙে এবং সমান সংখ্যক দাগে দেখানো হলো। (এখানে দাগ মানে *অনুরূপ*, দৈর্ঘ্যে সমান নয়।)

::: fig চিত্র: অনুরূপ বাহুগুলো একই রঙে
<svg viewBox="0 0 420 225" width="390" class="anim">
<polygon points="28,107.5 200.4,34.8 207.2,149 99.7,194.6" class=""/>
<polygon points="291.5,77.6 327.5,30 393.5,51.8 393.5,110.9" class=""/>
<line x1="28" y1="107.5" x2="200.4" y2="34.8" pathLength="1" class="draw thick sA s1"/>
<line x1="393.5" y1="110.9" x2="291.5" y2="77.6" pathLength="1" class="draw thick sA s1"/>
<line x1="116.5" y1="76.7" x2="111.9" y2="65.6" class="thin s1"/>
<line x1="344.4" y1="88.6" x2="340.6" y2="100" class="thin s1"/>
<line x1="200.4" y1="34.8" x2="207.2" y2="149" pathLength="1" class="draw thick sB s2"/>
<line x1="291.5" y1="77.6" x2="327.5" y2="30" pathLength="1" class="draw thick sB s2"/>
<line x1="197.6" y1="89.7" x2="209.6" y2="89" class="thin s2"/>
<line x1="197.9" y1="94.7" x2="209.9" y2="94" class="thin s2"/>
<line x1="312.8" y1="59.4" x2="303.2" y2="52.2" class="thin s2"/>
<line x1="315.8" y1="55.4" x2="306.2" y2="48.2" class="thin s2"/>
<line x1="207.2" y1="149" x2="99.7" y2="194.6" pathLength="1" class="draw thick sC s3"/>
<line x1="327.5" y1="30" x2="393.5" y2="51.8" pathLength="1" class="draw thick sC s3"/>
<line x1="155.7" y1="164.3" x2="160.4" y2="175.4" class="thin s3"/>
<line x1="151.1" y1="166.3" x2="155.8" y2="177.3" class="thin s3"/>
<line x1="146.5" y1="168.2" x2="151.2" y2="179.3" class="thin s3"/>
<line x1="353.9" y1="45" x2="357.7" y2="33.6" class="thin s3"/>
<line x1="358.6" y1="46.6" x2="362.4" y2="35.2" class="thin s3"/>
<line x1="363.4" y1="48.1" x2="367.1" y2="36.7" class="thin s3"/>
<line x1="99.7" y1="194.6" x2="28" y2="107.5" pathLength="1" class="draw thick sD s4"/>
<line x1="393.5" y1="51.8" x2="393.5" y2="110.9" pathLength="1" class="draw thick sD s4"/>
<line x1="73.3" y1="153" x2="64" y2="160.6" class="thin s4"/>
<line x1="70.1" y1="149.2" x2="60.8" y2="156.8" class="thin s4"/>
<line x1="66.9" y1="145.3" x2="57.6" y2="152.9" class="thin s4"/>
<line x1="63.7" y1="141.4" x2="54.5" y2="149.1" class="thin s4"/>
<line x1="387.5" y1="73.8" x2="399.5" y2="73.8" class="thin s4"/>
<line x1="387.5" y1="78.8" x2="399.5" y2="78.8" class="thin s4"/>
<line x1="387.5" y1="83.8" x2="399.5" y2="83.8" class="thin s4"/>
<line x1="387.5" y1="88.8" x2="399.5" y2="88.8" class="thin s4"/>
<text x="210.4" y="28.8" class="lbl" text-anchor="middle">A</text>
<text x="220.2" y="157" class="lbl" text-anchor="middle">X</text>
<text x="95.7" y="212.6" class="lbl" text-anchor="middle">T</text>
<text x="15" y="109.5" class="lbl" text-anchor="middle">P</text>
<text x="323.5" y="21" class="lbl" text-anchor="middle">K</text>
<text x="406.5" y="53.8" class="lbl" text-anchor="middle">G</text>
<text x="403.5" y="124.9" class="lbl" text-anchor="middle">F</text>
<text x="278.5" y="83.6" class="lbl" text-anchor="middle">B</text>
</svg>
:::

**ধাপ ৩: বাহুর অনুপাত**

ছোট ছবিতে মাপার ভুল বেশি হয়। তাই বইয়ের ছবিটি কয়েক গুণ বড় করে মাপা হলো। দুটি চতুর্ভুজই সমান গুণ বড় হয়েছে বলে অনুপাত বদলায় না।

| অনুরূপ বাহু | $PAXT$ এর বাহু (সেমি) | $BKGF$ এর বাহু (সেমি) | অনুপাত (প্রায়) |
|---|---|---|---|
| $PA$ ও $FB$ | $9.5$ | $5.5$ | $1.7$ |
| $AX$ ও $BK$ | $5.8$ | $3.0$ | $1.9$ |
| $XT$ ও $KG$ | $5.9$ | $3.5$ | $1.7$ |
| $TP$ ও $GF$ | $5.7$ | $3.0$ | $1.9$ |

**ধাপ ৪: সিদ্ধান্ত**

অনুপাতগুলো সমান নয়: কোথাও প্রায় $1.7$, কোথাও প্রায় $1.9$। অর্থাৎ অনুরূপ বাহুগুলো সমানুপাতিক নয়।

**উত্তর:** অনুরূপ কোণ: $\angle A$ ও $\angle B$, $\angle X$ ও $\angle K$, $\angle T$ ও $\angle G$, $\angle P$ ও $\angle F$। অনুরূপ বাহু: $PA$ ও $FB$, $AX$ ও $BK$, $XT$ ও $KG$, $TP$ ও $GF$। কোণগুলো প্রায় সমান হলেও বাহুগুলো সমানুপাতিক নয়, তাই চিত্রের চতুর্ভুজ দুটি **সদৃশ নয়**।

::: warn
ত্রিভুজে শুধু কোণ মিললেই সদৃশ বলা যায়, কিন্তু চতুর্ভুজে যায় না। যেমন, একটি বর্গ ও একটি লম্বা আয়তের সব কোণ $90^\circ$, তবু তারা সদৃশ নয়।
:::

(বইয়ে মাপ বা উত্তর দেওয়া নেই; উপরের মাপগুলো ছবি মেপে পাওয়া আসন্ন মান। তোমার মাপ সামান্য আলাদা হতে পারে। কোণগুলো খুব কাছাকাছি বলে কেউ $A$ ↔ $F$, $P$ ↔ $B$, $T$ ↔ $K$, $X$ ↔ $G$ এভাবেও মেলাতে পারে। তাতেও অনুপাতগুলো প্রায় $1.7$ ও $1.9$ হয়, তাই সিদ্ধান্ত একই থাকে।)
:::

::: q ১১
$1$ মিটার দৈর্ঘ্যের একটি লাঠি মাটিতে দণ্ডায়মান অবস্থায় $0.4$ মিটার ছায়া ফেলে। একই সময়ে একটি খাড়া গাছের ছায়ার দৈর্ঘ্য $7$ মিটার হলে গাছটির উচ্চতা কত?

::: fig চিত্র: লাঠি, গাছ ও তাদের ছায়া (স্কেল অনুযায়ী আঁকা নয়)
<svg viewBox="0 0 345 292" width="240">
<line x1="15" y1="250" x2="330" y2="250" class="thick"/>
<line x1="235" y1="250" x2="235" y2="100" class="thick sC"/>
<ellipse cx="235" cy="95" rx="32" ry="45" class="fillC sC"/>
<line x1="70" y1="250" x2="70" y2="190" class="thick sB"/>
<line x1="155" y1="254" x2="235" y2="254" class="thick aux"/>
<line x1="46" y1="254" x2="70" y2="254" class="thick aux"/>
<line x1="235" y1="50" x2="155" y2="250" class="dash hl"/>
<line x1="70" y1="190" x2="46" y2="250" class="dash hl"/>
<line x1="290" y1="250" x2="290" y2="50" class="arrow2 thin"/>
<text x="300" y="150" class="lbl b" text-anchor="start">h</text>
<text x="78" y="222" class="num" text-anchor="start">1 মিটার</text>
<text x="58" y="276" class="num" text-anchor="middle">0.4 মিটার</text>
<text x="195" y="276" class="num" text-anchor="middle">7 মিটার</text>
</svg>
:::
:::
::: sol
::: concept ছায়া দিয়ে উচ্চতা মাপা
একই সময়ে সূর্যের আলো লাঠি ও গাছের উপর একই দিকে হেলে পড়ে। তাই লাঠি যত গুণ লম্বা, তার ছায়াও তত গুণ লম্বা। ছায়া মেপেই গাছে না উঠে উচ্চতা জানা যায়।
:::

ধরি, গাছটির উচ্চতা $h$ মিটার। লাঠি $AB$, তার ছায়া $BC$; গাছ $PQ$, তার ছায়া $QR$।

::: fig চিত্র: লাঠির ত্রিভুজ ও গাছের ত্রিভুজ (স্কেল অনুযায়ী আঁকা নয়)
<svg viewBox="0 0 345 292" width="240" class="anim">
<line x1="15" y1="250" x2="330" y2="250" class="thin"/>
<line x1="70" y1="250" x2="70" y2="190" pathLength="1" class="draw thick sB s1"/>
<line x1="235" y1="250" x2="235" y2="50" pathLength="1" class="draw thick sC s1"/>
<line x1="70" y1="250" x2="46" y2="250" pathLength="1" class="draw thick aux s2"/>
<line x1="235" y1="250" x2="155" y2="250" pathLength="1" class="draw thick aux s2"/>
<line x1="70" y1="190" x2="46" y2="250" class="dash hl s3"/>
<line x1="235" y1="50" x2="155" y2="250" class="dash hl s3"/>
<path d="M70 243 L63 243 L63 250" class="thin s4"/>
<path d="M235 241 L226 241 L226 250" class="thin s4"/>
<path d="M57 250 A11 11 0 0 0 50.1 239.8" class="arc s5"/>
<path d="M173 250 A18 18 0 0 0 161.7 233.3" class="arc s5"/>
<text x="70" y="182" class="lbl s1" text-anchor="middle">A</text>
<text x="76" y="267" class="lbl s1" text-anchor="middle">B</text>
<text x="42" y="267" class="lbl s2" text-anchor="middle">C</text>
<text x="235" y="42" class="lbl s1" text-anchor="middle">P</text>
<text x="239" y="267" class="lbl s1" text-anchor="middle">Q</text>
<text x="151" y="267" class="lbl s2" text-anchor="middle">R</text>
<text x="78" y="222" class="num s1" text-anchor="start">1</text>
<text x="243" y="150" class="lbl b s1" text-anchor="start">h</text>
<text x="58" y="284" class="num s2" text-anchor="middle">0.4</text>
<text x="195" y="284" class="num s2" text-anchor="middle">7</text>
</svg>
:::

$\triangle ABC$ ও $\triangle PQR$ এ

- $\angle B=\angle Q=90^\circ$ [লাঠি ও গাছ দুটিই মাটির উপর খাড়া]
- $\angle C=\angle R$ [একই সময়ে সূর্যের আলো মাটির সাথে সমান কোণ করে]

$\therefore$ $\triangle ABC$ ও $\triangle PQR$ সদৃশ। [কোণ-কোণ শর্ত]

সদৃশ ত্রিভুজের অনুরূপ বাহুগুলো সমানুপাতিক। সুতরাং

$$\begin{aligned}
\frac{PQ}{AB} &= \frac{QR}{BC} \\
\frac{h}{1} &= \frac{7}{0.4} \\
h &= \frac{70}{4} \\
&= 17.5
\end{aligned}$$

যাচাই: $17.5$ মিটার উঁচু গাছের ছায়া $=17.5\times 0.4=7$ মিটার, যা প্রশ্নের সাথে মেলে।

**উত্তর:** গাছটির উচ্চতা $17.5$ মিটার।
:::
