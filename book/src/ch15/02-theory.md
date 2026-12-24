## ১৫.২ পিথাগোরাসের উপপাদ্য (উপপাদ্য ৩৮)

আগের অংশে দেখেছ, আকৃতি আলাদা হলেও দুটি ক্ষেত্রের ক্ষেত্রফল সমান হতে পারে। সেই ধারণা, বিশেষ করে **অনুসিদ্ধান্ত ২**, কাজে লাগিয়ে এবার জ্যামিতির সবচেয়ে বিখ্যাত উপপাদ্যটি প্রমাণ করব।

::: concept ঘর গুনে দেখা: $3$-$4$-$5$ ত্রিভুজ
একটি সমকোণী ত্রিভুজের সমকোণ-সংলগ্ন দুই বাহু $3$ ও $4$ একক, অতিভুজ $5$ একক। তিন বাহুর উপর তিনটি বর্গ এঁকে প্রতিটিকে $1$ বর্গ এককের ঘরে ভাগ করো। ছোট দুই বর্গে মোট $9+16=25$টি ঘর; বড় বর্গেও ঠিক $25$টি ঘর। অর্থাৎ ছোট দুই বর্গের ঘরগুলো দিয়ে বড় বর্গটি হুবহু ভরে ফেলা যায়।
:::

::: fig চিত্র: $3$-$4$-$5$ ত্রিভুজের তিন বাহুর উপর তিনটি বর্গ
<svg viewBox="0 0 515 290" width="470" class="anim">
<polygon points="110,150 153.2,92.4 95.6,49.2 52.4,106.8" class="fillA s2"/>
<line x1="124.4" y1="130.8" x2="66.8" y2="87.6" class="thin sA s2"/>
<line x1="90.8" y1="135.6" x2="134" y2="78" class="thin sA s2"/>
<line x1="138.8" y1="111.6" x2="81.2" y2="68.4" class="thin sA s2"/>
<line x1="71.6" y1="121.2" x2="114.8" y2="63.6" class="thin sA s2"/>
<polygon points="230,150 153.2,92.4 210.8,15.6 287.6,73.2" class="fillB s3"/>
<line x1="210.8" y1="135.6" x2="268.4" y2="58.8" class="thin sB s3"/>
<line x1="244.4" y1="130.8" x2="167.6" y2="73.2" class="thin sB s3"/>
<line x1="191.6" y1="121.2" x2="249.2" y2="44.4" class="thin sB s3"/>
<line x1="258.8" y1="111.6" x2="182" y2="54" class="thin sB s3"/>
<line x1="172.4" y1="106.8" x2="230" y2="30" class="thin sB s3"/>
<line x1="273.2" y1="92.4" x2="196.4" y2="34.8" class="thin sB s3"/>
<polygon points="110,150 230,150 230,270 110,270" class="fillC s4"/>
<line x1="134" y1="150" x2="134" y2="270" class="thin sC s4"/>
<line x1="110" y1="174" x2="230" y2="174" class="thin sC s4"/>
<line x1="158" y1="150" x2="158" y2="270" class="thin sC s4"/>
<line x1="110" y1="198" x2="230" y2="198" class="thin sC s4"/>
<line x1="182" y1="150" x2="182" y2="270" class="thin sC s4"/>
<line x1="110" y1="222" x2="230" y2="222" class="thin sC s4"/>
<line x1="206" y1="150" x2="206" y2="270" class="thin sC s4"/>
<line x1="110" y1="246" x2="230" y2="246" class="thin sC s4"/>
<polygon points="110,150 230,150 153.2,92.4" class="fillW thick draw s1" pathLength="1"/>
<path d="M148.4 98.8 L154.8 103.6 L159.6 97.2" class="thin s1"/>
<rect x="78.8" y="88.6" width="48" height="22" rx="6" class="fillW s2"/>
<text x="102.8" y="104.6" class="bn b tA s2" text-anchor="middle">9 ঘর</text>
<rect x="196.4" y="71.8" width="48" height="22" rx="6" class="fillW s3"/>
<text x="220.4" y="87.8" class="bn b tB s3" text-anchor="middle">16 ঘর</text>
<rect x="146" y="199" width="48" height="22" rx="6" class="fillW s4"/>
<text x="170" y="215" class="bn b tC s4" text-anchor="middle">25 ঘর</text>
<text x="140.6" y="130.2" class="num s1" text-anchor="middle">3</text>
<text x="184.6" y="133.2" class="num s1" text-anchor="middle">4</text>
<text x="170" y="144" class="num s1" text-anchor="middle">5</text>
<rect x="328" y="60" width="170" height="30" rx="6" class="fillA sA s2"/>
<text x="413" y="80" class="bn s2" text-anchor="middle">ছোট বর্গ: 3 × 3 = 9</text>
<rect x="328" y="98" width="170" height="30" rx="6" class="fillB sB s3"/>
<text x="413" y="118" class="bn s3" text-anchor="middle">মাঝারি বর্গ: 4 × 4 = 16</text>
<rect x="328" y="136" width="170" height="30" rx="6" class="fillC sC s4"/>
<text x="413" y="156" class="bn s4" text-anchor="middle">বড় বর্গ: 5 × 5 = 25</text>
<rect x="328" y="190" width="170" height="34" rx="6" class="fillD sD s5"/>
<text x="413" y="212" class="num b tD s5" text-anchor="middle">9 + 16 = 25</text>
</svg>
:::

একটি ত্রিভুজে ঘর গুনে মিলে যাওয়া কিন্তু প্রমাণ নয়। উপপাদ্যটি বলে, **যেকোনো** সমকোণী ত্রিভুজে এটি সত্য।

::: formula উপপাদ্য ৩৮ — পিথাগোরাসের উপপাদ্য
সমকোণী ত্রিভুজের অতিভুজের উপর আঁকা বর্গক্ষেত্রের ক্ষেত্রফল, অন্য দুই বাহুর উপর আঁকা বর্গক্ষেত্র দুটির ক্ষেত্রফলের যোগফলের সমান।

$\triangle ABC$-এ $\angle ACB=90^\circ$ এবং অতিভুজ $AB$ হলে
$$AB^2=BC^2+AC^2$$
:::

### উপপাদ্য ৩৮-এর প্রমাণ

::: steps প্রমাণের মূল পরিকল্পনা
1. **বড় বর্গকে কাটো:** $C$ থেকে নামানো $CL$ রেখা বড় বর্গ $ABED$-কে দুটি আয়তে ভাগ করে।
2. **বাঁ আয়ত = বাঁ বর্গ:** দুটিই একজোড়া সর্বসম ত্রিভুজের দ্বিগুণ, তাই $ADLM=ACGF$।
3. **ডান আয়ত = ডান বর্গ:** একই যুক্তিতে $BELM=BCHK$।
4. **যোগ করো:** দুই আয়ত মিলে বড় বর্গ, তাই বড় বর্গ = ছোট দুই বর্গের যোগফল।
:::

::: fig চিত্র: উপপাদ্য ৩৮-এর অঙ্কন (ওয়েব সংস্করণে ধাপে ধাপে আঁকা হয়)
<svg viewBox="0 0 370 382" width="350" class="anim">
<polygon points="105,196 265,196 170.6,117.3" class="fillA thick draw s1" pathLength="1"/>
<path d="M164.8 124.2 L171.7 130 L177.5 123.1" class="thin s1"/>
<text x="93" y="210" class="lbl s1" text-anchor="middle">A</text>
<text x="278" y="210" class="lbl s1" text-anchor="middle">B</text>
<text x="170.6" y="105.3" class="lbl s1" text-anchor="middle">C</text>
<polygon points="105,196 265,196 265,356 105,356" class="draw s2" pathLength="1"/>
<text x="278" y="369" class="lbl s2" text-anchor="middle">E</text>
<text x="93" y="369" class="lbl s2" text-anchor="middle">D</text>
<polygon points="105,196 170.6,117.3 91.9,51.7 26.3,130.4" class="draw s3" pathLength="1"/>
<text x="88.9" y="43.7" class="lbl s3" text-anchor="middle">G</text>
<text x="13.3" y="134.4" class="lbl s3" text-anchor="middle">F</text>
<polygon points="265,196 170.6,117.3 249.3,22.9 343.7,101.6" class="draw s4" pathLength="1"/>
<text x="252.3" y="14.9" class="lbl s4" text-anchor="middle">H</text>
<text x="356.7" y="105.6" class="lbl s4" text-anchor="middle">K</text>
<line x1="170.6" y1="117.3" x2="170.6" y2="356" pathLength="1" class="aux draw s5"/>
<text x="181.6" y="211" class="lbl s5" text-anchor="middle">M</text>
<text x="170.6" y="373" class="lbl s5" text-anchor="middle">L</text>
<path d="M177.6 196 L177.6 203 L170.6 203" class="thin s5"/>
<line x1="170.6" y1="117.3" x2="105" y2="356" pathLength="1" class="hl draw s6"/>
<line x1="265" y1="196" x2="26.3" y2="130.4" pathLength="1" class="hl draw s7"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $ABC$ একটি সমকোণী ত্রিভুজ, যার $\angle ACB=90^\circ$ এবং অতিভুজ $AB$। প্রমাণ করতে হবে, $AB^2=BC^2+AC^2$।

**অঙ্কন:**

১. $AB$, $AC$ ও $BC$ বাহুর উপর ত্রিভুজের বাইরের দিকে যথাক্রমে $ABED$, $ACGF$ ও $BCHK$ বর্গক্ষেত্র আঁকি।

২. $C$ বিন্দু দিয়ে $AD$ (বা $BE$) এর সমান্তরাল $CL$ রেখা আঁকি। রেখাটি $AB$-কে $M$ বিন্দুতে এবং $DE$-কে $L$ বিন্দুতে ছেদ করে।

৩. $C,D$ এবং $B,F$ যোগ করি।

::: tip অনুসিদ্ধান্ত ২ মনে করে নাও
একটি ত্রিভুজ ও একটি সামান্তরিক **একই ভূমির উপর** এবং **একই সমান্তরাল রেখাযুগলের মধ্যে** থাকলে সামান্তরিকের ক্ষেত্রফল ত্রিভুজের ক্ষেত্রফলের দ্বিগুণ। আয়ত ও বর্গও সামান্তরিক, তাই ওদের বেলাতেও এটি খাটে। প্রমাণে "আয়তক্ষেত্র $ADLM=2\triangle CAD$" লেখা মানে ক্ষেত্রফল সমান।
:::

::: fig চিত্র: ধাপ ১–৪: $\triangle CAD$ (কমলা) ও $\triangle BAF$ (সবুজ) সর্বসম
<svg viewBox="0 0 370 382" width="330" class="anim">
<polygon points="105,196 170.6,117.3 91.9,51.7 26.3,130.4" class="fillA s4"/>
<polygon points="105,196 105,356 170.6,356 170.6,196" class="fillA s3"/>
<polygon points="105,196 265,196 265,356 105,356" class="thin"/>
<polygon points="105,196 170.6,117.3 91.9,51.7 26.3,130.4" class="thin"/>
<polygon points="265,196 170.6,117.3 249.3,22.9 343.7,101.6" class="thin"/>
<polygon points="105,196 265,196 170.6,117.3" class="thick"/>
<line x1="170.6" y1="117.3" x2="170.6" y2="356" class="aux"/>
<polygon points="170.6,117.3 105,196 105,356" class="fillB sB s1"/>
<polygon points="170.6,117.3 105,196 105,356" class="hl s2"><animateTransform attributeName="transform" type="rotate" values="0 105 196;0 105 196;-90 105 196;-90 105 196;0 105 196" keyTimes="0;0.15;0.45;0.75;1" dur="6s" repeatCount="indefinite"/></polygon>
<polygon points="265,196 105,196 26.3,130.4" class="fillC sC s2"/>
<text x="93" y="210" class="lbl" text-anchor="middle">A</text>
<text x="278" y="210" class="lbl" text-anchor="middle">B</text>
<text x="93" y="369" class="lbl" text-anchor="middle">D</text>
<text x="278" y="369" class="lbl" text-anchor="middle">E</text>
<text x="13.3" y="134.4" class="lbl" text-anchor="middle">F</text>
<text x="88.9" y="43.7" class="lbl" text-anchor="middle">G</text>
<text x="252.3" y="14.9" class="lbl" text-anchor="middle">H</text>
<text x="356.7" y="105.6" class="lbl" text-anchor="middle">K</text>
<text x="181.6" y="211" class="lbl" text-anchor="middle">M</text>
<text x="170.6" y="373" class="lbl" text-anchor="middle">L</text>
<text x="170.6" y="105.3" class="lbl" text-anchor="middle">C</text>
<line x1="141.6" y1="159.9" x2="133.9" y2="153.5" class="thin s1"/>
<line x1="68.9" y1="159.4" x2="62.5" y2="167.1" class="thin s1"/>
<line x1="100" y1="274" x2="110" y2="274" class="thin s1"/>
<line x1="100" y1="278" x2="110" y2="278" class="thin s1"/>
<line x1="183" y1="201" x2="183" y2="191" class="thin s1"/>
<line x1="187" y1="201" x2="187" y2="191" class="thin s1"/>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| **ধাপ ১.** $\triangle CAD$ ও $\triangle BAF$-এ $CA=AF$ | একই বর্গ $ACGF$-এর বাহু |
| $AD=AB$ | একই বর্গ $ABED$-এর বাহু |
| অন্তর্ভুক্ত $\angle CAD=\angle CAB+\angle BAD$ $=\angle CAB+\angle CAF=$ অন্তর্ভুক্ত $\angle BAF$ | $\angle BAD=\angle CAF=1$ সমকোণ |
| $\therefore \triangle CAD\cong\triangle BAF$ | বাহু-কোণ-বাহু সর্বসমতা |
| **ধাপ ২.** আয়তক্ষেত্র $ADLM=2\triangle CAD$ | একই ভূমি $AD$ এবং একই সমান্তরাল রেখাযুগল $AD$ ও $CL$ [অনুসিদ্ধান্ত ২] |
| **ধাপ ৩.** $B$, $C$, $G$ একই সরলরেখায় | $\angle ACB+\angle ACG=2$ সমকোণ |
| বর্গক্ষেত্র $ACGF=2\triangle BAF$ | একই ভূমি $AF$ এবং একই সমান্তরাল রেখাযুগল $AF$ ও $BG$ [অনুসিদ্ধান্ত ২] |
| $\therefore$ বর্গক্ষেত্র $ACGF=2\triangle CAD$ | ধাপ ১: সর্বসম ত্রিভুজের ক্ষেত্রফল সমান |
| **ধাপ ৪.** আয়তক্ষেত্র $ADLM=$ বর্গক্ষেত্র $ACGF$ | ধাপ ২ ও ৩: দুটিই $2\triangle CAD$ |

পাঠ্যবইয়ে ধাপ ৫ এক লাইনে সারা হয়েছে ("অনুরূপভাবে")। যুক্তিটা পুরো লিখলে এমন হয়। এজন্য $C,E$ এবং $A,K$ যোগ করি।

::: fig চিত্র: ধাপ ৫: $\triangle CBE$ (কমলা) ও $\triangle KBA$ (সবুজ) সর্বসম
<svg viewBox="0 0 370 382" width="330" class="anim">
<polygon points="265,196 170.6,117.3 249.3,22.9 343.7,101.6" class="fillD s4"/>
<polygon points="265,196 265,356 170.6,356 170.6,196" class="fillD s3"/>
<polygon points="105,196 265,196 265,356 105,356" class="thin"/>
<polygon points="105,196 170.6,117.3 91.9,51.7 26.3,130.4" class="thin"/>
<polygon points="265,196 170.6,117.3 249.3,22.9 343.7,101.6" class="thin"/>
<polygon points="105,196 265,196 170.6,117.3" class="thick"/>
<line x1="170.6" y1="117.3" x2="170.6" y2="356" class="aux"/>
<polygon points="170.6,117.3 265,196 265,356" class="fillB sB s1"/>
<polygon points="343.7,101.6 265,196 105,196" class="fillC sC s2"/>
<line x1="221" y1="152.8" x2="214.6" y2="160.5" class="thin s1"/>
<line x1="308.2" y1="152" x2="300.5" y2="145.6" class="thin s1"/>
<line x1="260" y1="274" x2="270" y2="274" class="thin s1"/>
<line x1="260" y1="278" x2="270" y2="278" class="thin s1"/>
<line x1="183" y1="201" x2="183" y2="191" class="thin s1"/>
<line x1="187" y1="201" x2="187" y2="191" class="thin s1"/>
<text x="93" y="210" class="lbl" text-anchor="middle">A</text>
<text x="278" y="210" class="lbl" text-anchor="middle">B</text>
<text x="93" y="369" class="lbl" text-anchor="middle">D</text>
<text x="278" y="369" class="lbl" text-anchor="middle">E</text>
<text x="13.3" y="134.4" class="lbl" text-anchor="middle">F</text>
<text x="88.9" y="43.7" class="lbl" text-anchor="middle">G</text>
<text x="252.3" y="14.9" class="lbl" text-anchor="middle">H</text>
<text x="356.7" y="105.6" class="lbl" text-anchor="middle">K</text>
<text x="170.6" y="373" class="lbl" text-anchor="middle">L</text>
<text x="170.6" y="105.3" class="lbl" text-anchor="middle">C</text>
<text x="159.6" y="211" class="lbl" text-anchor="middle">M</text>
</svg>
:::

| ধাপ | যথার্থতা |
|:---|:---|
| **ধাপ ৫.** $\triangle CBE$ ও $\triangle KBA$-এ $CB=KB$ এবং $BE=BA$ | যথাক্রমে $BCHK$ ও $ABED$ বর্গের বাহু |
| অন্তর্ভুক্ত $\angle CBE=\angle CBA+\angle ABE$ $=\angle CBA+\angle CBK=$ অন্তর্ভুক্ত $\angle KBA$ | $\angle ABE=\angle CBK=1$ সমকোণ |
| $\therefore \triangle CBE\cong\triangle KBA$ | বাহু-কোণ-বাহু সর্বসমতা |
| আয়তক্ষেত্র $BELM=2\triangle CBE$ | একই ভূমি $BE$; $BE\parallel CL$ [অনুসিদ্ধান্ত ২] |
| বর্গক্ষেত্র $BCHK=2\triangle KBA$ | একই ভূমি $BK$; $A$, $C$, $H$ সমরেখ এবং $BK\parallel AH$ [অনুসিদ্ধান্ত ২] |
| $\therefore$ আয়তক্ষেত্র $BELM=$ বর্গক্ষেত্র $BCHK$ | সর্বসম ত্রিভুজের ক্ষেত্রফল সমান |
| **ধাপ ৬.** $ADLM+BELM=ACGF+BCHK$ | ধাপ ৪ ও ধাপ ৫ যোগ করে |
| বা, বর্গক্ষেত্র $ABED=$ বর্গক্ষেত্র $ACGF+$ বর্গক্ষেত্র $BCHK$ | আয়ত দুটি মিলে $ABED$ বর্গ |
| অর্থাৎ $AB^2=AC^2+BC^2$, বা $AB^2=BC^2+AC^2$ | বর্গের ক্ষেত্রফল = (বাহু)$^2$ **(প্রমাণিত)** |

::: tip কোন ত্রিভুজ জোড়া নিতে হবে, মনে রাখার উপায়
$\triangle CAD$-কে $A$ বিন্দুর চারদিকে $90^\circ$ ঘোরালে $C$ গিয়ে পড়ে $F$-এ, আর $D$ গিয়ে পড়ে $B$-তে। তাই $\triangle CAD$ ঘুরে $\triangle FAB$ হয়ে যায়, আর এজন্যই ওরা সর্বসম। ডান পাশে ঘোরার কেন্দ্র $B$: $\triangle CBE$ ঘুরে $\triangle KBA$ হয়।
:::

::: warn প্রমাণ লেখার সময় সাধারণ ভুল
- সর্বসমতায় কোণটি $\angle CAB$ নয়; অন্তর্ভুক্ত কোণ $\angle CAD$ ও $\angle BAF$, অর্থাৎ $\angle CAB$-এর সাথে আরও এক সমকোণ।
- ধাপ ৩-এ $B$, $C$, $G$ সমরেখ হয় শুধু $\angle ACB=90^\circ$ বলেই। দেওয়া শর্তটি এখানে সরাসরি কাজে লাগে, তাই কারণটি লিখে দাও।
:::

### প্রমাণ থেকে বাড়তি পাওনা

ধাপ ৪ বলছে, আয়তক্ষেত্র $ADLM=$ বর্গক্ষেত্র $ACGF$। আয়তটির বাহু $AM$ ও $AD$, আর $AD=AB$। ধাপ ৫-এও একই কথা। তাই পাওয়া যায়:

$$AC^2=AM\cdot AB \qquad\qquad BC^2=BM\cdot AB$$

::: example নিজস্ব উদাহরণ ১: আয়ত দুটির মাপ দিয়ে যাচাই
$\triangle ABC$-এ $\angle C=90^\circ$, $AC=6$ সেমি, $BC=8$ সেমি এবং $CM\perp AB$। $AB$, $AM$, $BM$ ও $CM$ নির্ণয় করো।

::: sol
::: fig চিত্র: অতিভুজের উপর লম্ব $CM$
<svg viewBox="0 0 340 215" width="290">
<polygon points="40,160 300,160 133.6,35.2" class="fillA"/>
<line x1="133.6" y1="35.2" x2="133.6" y2="160" class="aux"/>
<path d="M128.2 42.4 L135.4 47.8 L140.8 40.6" class="thin"/>
<path d="M142.6 160 L142.6 151 L133.6 151" class="thin"/>
<text x="28" y="172" class="lbl" text-anchor="middle">A</text>
<text x="312" y="172" class="lbl" text-anchor="middle">B</text>
<text x="133.6" y="26.2" class="lbl" text-anchor="middle">C</text>
<text x="133.6" y="177" class="lbl" text-anchor="middle">M</text>
<text x="77.8" y="97.6" class="num" text-anchor="end">6</text>
<text x="224.8" y="92.6" class="num" text-anchor="start">8</text>
<line x1="40" y1="192" x2="300" y2="192" class="thin arrow2"/>
<text x="170" y="208" class="num" text-anchor="middle">10</text>
</svg>
:::

**অতিভুজ:** $AB^2=AC^2+BC^2=6^2+8^2=36+64=100$, তাই $AB=10$ সেমি।

**অতিভুজের দুই অংশ:**
$$\begin{aligned}
AM&=\frac{AC^2}{AB}=\frac{36}{10}=3.6\text{ সেমি}\\
BM&=\frac{BC^2}{AB}=\frac{64}{10}=6.4\text{ সেমি}
\end{aligned}$$
যাচাই: $3.6+6.4=10=AB$।

**লম্ব:** সমকোণী $\triangle AMC$-এ $AC$ অতিভুজ। তাই
$$\begin{aligned}
CM^2&=AC^2-AM^2\\
&=36-12.96\\
&=23.04
\end{aligned}$$
$\therefore CM=\sqrt{23.04}=4.8$ সেমি।

**উত্তর:** $AB=10$ সেমি, $AM=3.6$ সেমি, $BM=6.4$ সেমি, $CM=4.8$ সেমি
:::
:::

### উপপাদ্যটির ব্যবহার

অতিভুজ $c$ এবং অন্য দুই বাহু $a$, $b$ হলে একটি সূত্র থেকেই তিনটি কাজ হয়।

::: cards এক সূত্র, তিন কাজ
- **অতিভুজ বের করা**
  দুই বাহুর বর্গ যোগ করো: $c=\sqrt{a^2+b^2}$
- **অন্য বাহু বের করা**
  অতিভুজের বর্গ থেকে বিয়োগ করো: $a=\sqrt{c^2-b^2}$
- **সমকোণী কি না পরীক্ষা**
  বৃহত্তম বাহুর বর্গ = বাকি দুই বাহুর বর্গের যোগফল কি না দেখো।
:::

::: example নিজস্ব উদাহরণ ২: অতিভুজ নির্ণয়
একটি আয়তাকার জমির দৈর্ঘ্য $15$ মিটার ও প্রস্থ $8$ মিটার। জমিটির কর্ণের দৈর্ঘ্য কত?

::: sol
আয়তের কর্ণ জমিটিকে দুটি সমকোণী ত্রিভুজে ভাগ করে, আর কর্ণটিই অতিভুজ। কর্ণ $d$ মিটার হলে
$$\begin{aligned}
d^2&=15^2+8^2\\
&=225+64\\
&=289
\end{aligned}$$
$\therefore d=\sqrt{289}=17$ (দৈর্ঘ্য ধনাত্মক)।

**উত্তর:** $17$ মিটার
:::
:::

::: example নিজস্ব উদাহরণ ৩: অন্য বাহু নির্ণয়
$6.5$ মিটার লম্বা একটি মই খাড়া দেয়ালে ঠেস দেওয়া আছে। মইয়ের গোড়া দেয়াল থেকে $2.5$ মিটার দূরে। মইটি দেয়ালের কত উঁচুতে ঠেকেছে?

::: sol
::: fig চিত্র: দেয়ালে ঠেস দেওয়া মই
<svg viewBox="0 0 230 235" width="210" class="anim">
<rect x="150" y="20" width="16" height="185" class="fillA s1"/>
<line x1="50" y1="205" x2="200" y2="205" class="thick s1"/>
<line x1="80" y1="205" x2="150" y2="37" pathLength="1" class="hl thick draw s2"/>
<path d="M141 205 L141 196 L150 196" class="thin s1"/>
<text x="74" y="222" class="lbl s2" text-anchor="middle">B</text>
<text x="152" y="222" class="lbl s1" text-anchor="middle">C</text>
<text x="140" y="34" class="lbl s2" text-anchor="middle">A</text>
<text x="115" y="222" class="bn s3" text-anchor="middle">2.5 মি</text>
<text x="105" y="121" class="bn s3" text-anchor="end">6.5 মি</text>
<text x="174" y="126" class="bn tB s4" text-anchor="start">? মি</text>
</svg>
:::

দেয়াল ভূমির উপর লম্ব, তাই $\angle C=90^\circ$ এবং মই $AB$ অতিভুজ।
$$\begin{aligned}
AC^2&=AB^2-BC^2\\
&=(6.5)^2-(2.5)^2\\
&=42.25-6.25\\
&=36
\end{aligned}$$
$\therefore AC=6$ মিটার।

**উত্তর:** $6$ মিটার উঁচুতে
:::
:::

::: warn
- অতিভুজ জানা থাকলে বর্গ দুটি **বিয়োগ** করতে হয়, যোগ নয়। আগে সমকোণটি চিহ্নিত করো; তার বিপরীত বাহুই অতিভুজ।
- $\sqrt{a^2+b^2}\neq a+b$। যেমন $\sqrt{3^2+4^2}=5$, কিন্তু $3+4=7$।
:::

### সমকোণী ত্রিভুজ কি না পরীক্ষা

উপপাদ্যটির উল্টো কথাটিও সত্য। আগের শ্রেণিতে এটি **পিথাগোরাসের বিপরীত উপপাদ্য** নামে পড়েছ।

::: formula বিপরীত উপপাদ্য
কোনো ত্রিভুজের এক বাহুর বর্গ অন্য দুই বাহুর বর্গের যোগফলের সমান হলে, ওই দুই বাহুর অন্তর্ভুক্ত কোণটি সমকোণ।

$c^2=a^2+b^2$ হলে $c$ বাহুর বিপরীত কোণ $=90^\circ$
:::

::: fig চিত্র: বিপরীত উপপাদ্যের যুক্তি
<svg viewBox="0 0 345 180" width="300" class="anim">
<polygon points="40,150 152,150 40,54" class="fillA s1"/>
<text x="30" y="164" class="lbl s1" text-anchor="middle">C</text>
<text x="162" y="164" class="lbl s1" text-anchor="middle">B</text>
<text x="32" y="50" class="lbl s1" text-anchor="middle">A</text>
<text x="96" y="168" class="lbl s1" text-anchor="middle">a</text>
<text x="28" y="105" class="lbl s1" text-anchor="middle">b</text>
<polygon points="210,150 322,150 210,54" class="fillC s2"/>
<text x="200" y="164" class="lbl s2" text-anchor="middle">F</text>
<text x="332" y="164" class="lbl s2" text-anchor="middle">E</text>
<text x="202" y="50" class="lbl s2" text-anchor="middle">D</text>
<text x="266" y="168" class="lbl s2" text-anchor="middle">a</text>
<text x="198" y="105" class="lbl s2" text-anchor="middle">b</text>
<text x="108" y="96" class="lbl s1" text-anchor="start">c</text>
<text x="278" y="96" class="num tB s2" text-anchor="start">?</text>
<path d="M219 150 L219 141 L210 141" class="thin s2"/>
<text x="56" y="144" class="num tB s1" text-anchor="middle">?</text>
</svg>
:::

**কেন সত্য:** $\triangle ABC$-এ $BC=a$, $CA=b$, $AB=c$ এবং $c^2=a^2+b^2$। আলাদা করে একটি সমকোণী $\triangle DEF$ আঁকো, যার $\angle F=90^\circ$, $EF=a$, $FD=b$। উপপাদ্য ৩৮ থেকে $DE^2=a^2+b^2=c^2$, অর্থাৎ $DE=c$। তাহলে দুই ত্রিভুজের তিন বাহুই সমান, তাই ওরা সর্বসম (বাহু-বাহু-বাহু)। অতএব $\angle C=\angle F=90^\circ$।

::: steps তিন বাহু দেওয়া থাকলে পরীক্ষার নিয়ম
1. **বৃহত্তম বাহু বেছে নাও:** সমকোণী হলে এটিই অতিভুজ হবে।
2. **দুই পাশ আলাদা হিসাব করো:** একদিকে বৃহত্তম বাহুর বর্গ, অন্যদিকে বাকি দুই বাহুর বর্গের যোগফল।
3. **তুলনা করো:** সমান হলে সমকোণী, সমান না হলে সমকোণী নয়।
:::

::: example নিজস্ব উদাহরণ ৪: সমকোণী কি না পরীক্ষা
কোন ত্রিভুজটি সমকোণী? (ক) বাহু $7$, $24$, $25$ সেমি  (খ) বাহু $4$, $5$, $6$ সেমি

::: sol
**(ক)** বৃহত্তম বাহু $25$; $25^2=625$ এবং $7^2+24^2=49+576=625$। দুই পাশ সমান, তাই ত্রিভুজটি সমকোণী।

**(খ)** বৃহত্তম বাহু $6$; $6^2=36$ কিন্তু $4^2+5^2=16+25=41$। দুই পাশ সমান নয়, তাই ত্রিভুজটি সমকোণী নয়।

**উত্তর:** (ক) সমকোণী, (খ) সমকোণী নয়
:::
:::

::: tip গুণিতক দিয়ে দ্রুত চেনা
$3$-$4$-$5$ সমকোণী হলে তিন বাহুকে একই সংখ্যা দিয়ে গুণ করলেও সমকোণী থাকে, কারণ $(3k)^2+(4k)^2=25k^2=(5k)^2$। যেমন $9$-$12$-$15$ বা $1.5$-$2$-$2.5$। এমন আরও কয়েকটি ত্রয়ী: $5$-$12$-$13$, $8$-$15$-$17$, $7$-$24$-$25$।
:::

### প্রমাণের প্রশ্নে উপপাদ্যটি লাগানো

বাহুর **বর্গ** নিয়ে সম্পর্ক প্রমাণ করতে বললে প্রায় সব সময় উপপাদ্য ৩৮ লাগে।

::: steps বর্গের সম্পর্ক প্রমাণের কৌশল
1. **সমকোণ খোঁজো:** চিত্রে সমকোণ না থাকলে উপযুক্ত শীর্ষ থেকে লম্ব আঁকো।
2. **প্রতিটি সমকোণী ত্রিভুজে সূত্র লেখো:** কোনটি অতিভুজ, আগে ঠিক করে নাও।
3. **সাধারণ বাহু সরাও:** দুই সমীকরণে একই বাহুর বর্গ থাকলে যোগ, বিয়োগ বা প্রতিস্থাপন করো।
4. **গুছিয়ে লেখো:** যা প্রমাণ করতে হবে, সেই আকারে পদগুলো সাজাও।
:::

::: example নিজস্ব উদাহরণ ৫: সাধারণ লম্ব বাদ দেওয়া
$\triangle ABC$-এ $AD\perp BC$ এবং $D$ বিন্দু $BC$-এর উপর। প্রমাণ করো যে, $AB^2-AC^2=BD^2-CD^2$।

::: sol
::: fig চিত্র: $AD$ দুই সমকোণী ত্রিভুজের সাধারণ বাহু
<svg viewBox="0 0 320 190" width="270" class="anim">
<polygon points="120,30 40,155 280,155" pathLength="1" class="thick draw s1"/>
<line x1="120" y1="30" x2="120" y2="155" pathLength="1" class="aux draw s2"/>
<path d="M120 145 h10 v10" class="thin s2"/>
<text x="120" y="20" class="lbl s1" text-anchor="middle">A</text>
<text x="28" y="168" class="lbl s1" text-anchor="middle">B</text>
<text x="292" y="168" class="lbl s1" text-anchor="middle">C</text>
<text x="120" y="173" class="lbl s2" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$-এ $AD\perp BC$। প্রমাণ করতে হবে, $AB^2-AC^2=BD^2-CD^2$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB^2=AD^2+BD^2$ | $\triangle ABD$-এ $\angle ADB=90^\circ$, অতিভুজ $AB$ |
| ২. $AC^2=AD^2+CD^2$ | $\triangle ACD$-এ $\angle ADC=90^\circ$, অতিভুজ $AC$ |
| ৩. $AB^2-AC^2=BD^2-CD^2$ | ধাপ ১ থেকে ধাপ ২ বিয়োগ; $AD^2$ কেটে যায় **(প্রমাণিত)** |
:::
:::
