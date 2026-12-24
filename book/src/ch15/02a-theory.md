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
2. **বাঁ আয়ত = বাঁ বর্গ:** সর্বসম ত্রিভুজ দিয়ে $ADLM=2\triangle CAD=2\triangle BAF=ACGF$।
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
<path d="M177.6 196 L177.6 189 L170.6 189" class="thin s5"/>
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
<polygon points="265,196 105,196 26.3,130.4" class="fillC sC s2"/>
<polygon points="170.6,117.3 105,196 105,356" class="hl s2"><animateTransform attributeName="transform" type="rotate" values="0 105 196;0 105 196;-90 105 196;-90 105 196;0 105 196" keyTimes="0;0.15;0.45;0.75;1" dur="6s" repeatCount="indefinite"/></polygon>
<polygon points="105,196 265,196 170.6,117.3" class="thick"/>
<polygon points="170.6,117.3 105,196 105,356" class="hl s1"/>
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
<line x1="223" y1="201" x2="223" y2="191" class="thin s1"/>
<line x1="227" y1="201" x2="227" y2="191" class="thin s1"/>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| **ধাপ ১.** $\triangle CAD$ ও $\triangle BAF$-এ $CA=AF$ | একই বর্গ $ACGF$-এর বাহু |
| $AD=AB$ | একই বর্গ $ABED$-এর বাহু |
| অন্তর্ভুক্ত $\angle CAD=\angle CAB+\angle BAD$ $=\angle CAB+\angle CAF=$ অন্তর্ভুক্ত $\angle BAF$ | $\angle BAD=\angle CAF=1$ সমকোণ |
| $\therefore \triangle CAD\cong\triangle BAF$ | বাহু-কোণ-বাহু সর্বসমতা |

| ধাপ | যথার্থতা |
|:---|:---|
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
<polygon points="105,196 265,196 170.6,117.3" class="thick"/>
<polygon points="170.6,117.3 265,196 265,356" class="hl s1"/>
<line x1="221" y1="152.8" x2="214.6" y2="160.5" class="thin s1"/>
<line x1="308.2" y1="152" x2="300.5" y2="145.6" class="thin s1"/>
<line x1="260" y1="274" x2="270" y2="274" class="thin s1"/>
<line x1="260" y1="278" x2="270" y2="278" class="thin s1"/>
<line x1="135" y1="201" x2="135" y2="191" class="thin s1"/>
<line x1="139" y1="201" x2="139" y2="191" class="thin s1"/>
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
| $A$, $C$, $H$ একই সরলরেখায় | $\angle ACB+\angle BCH=2$ সমকোণ |
| বর্গক্ষেত্র $BCHK=2\triangle KBA$ | একই ভূমি $BK$; $BK\parallel AH$ [অনুসিদ্ধান্ত ২] |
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

::: example উদাহরণ ৮: আয়ত দুটির মাপ দিয়ে যাচাই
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
