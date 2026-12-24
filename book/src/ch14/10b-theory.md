### ঘূর্ণন প্রতিসমতা নির্ণয়

::: cards যে চারটি বিষয় লক্ষ রাখতে হবে
- **(ক) ঘূর্ণন কেন্দ্র**
  কোন বিন্দুর সাপেক্ষে ঘুরছে?
- **(খ) ঘূর্ণন কোণ**
  সবচেয়ে কম কত ডিগ্রি ঘুরলে মিলে যায়?
- **(গ) ঘূর্ণনের দিক**
  ঘড়ির কাঁটার দিকে, না বিপরীত দিকে?
- **(ঘ) মাত্রা**
  পূর্ণ ঘূর্ণনে মোট কতবার মেলে?
:::

::: formula কোণ ও মাত্রার সম্পর্ক
সবচেয়ে ছোট যে ধনাত্মক কোণে ঘোরালে চিত্রটি নিজের সাথে মিলে যায়, তাকে **ঘূর্ণন প্রতিসমতার কোণ** ধরলে

$$\text{ঘূর্ণন প্রতিসমতার কোণ}=\frac{360^\circ}{\text{মাত্রা}},\qquad \text{মাত্রা}=\frac{360^\circ}{\text{ঘূর্ণন প্রতিসমতার কোণ}}$$
:::

**কেন সত্য?** ধরো সবচেয়ে ছোট কোণটি $\theta$। একবার $\theta$ ঘুরলে চিত্রটি মেলে, তাই $2\theta, 3\theta,\ldots$ ঘুরলেও মেলে। এভাবে $n$ বার ঘুরে ঠিক এক পাক পূর্ণ হলে $n\theta=360^\circ$, অর্থাৎ $\theta=\dfrac{360^\circ}{n}$। $\theta$-এর ধাপগুলো $360^\circ$-কে ঠিক না ছুঁয়ে পেরিয়ে যেতে পারে না। পেরিয়ে গেলে অতিরিক্ত অংশটুকু হতো $\theta$-এর চেয়েও ছোট একটি কোণ, যাতে চিত্রটি মেলে; কিন্তু $\theta$-ই সবচেয়ে ছোট।

::: steps মাত্রা বের করার ধাপ
1. **কেন্দ্র চেনো:** সামান্তরিক, আয়ত, রম্বস ও বর্গে কর্ণদ্বয়ের ছেদবিন্দু; সমবাহু ত্রিভুজে মধ্যমার ছেদবিন্দু; অন্য সুষম বহুভুজে প্রতিসাম্য রেখাগুলোর ছেদবিন্দু; বৃত্তে বৃত্তের কেন্দ্র।
2. **একটি বিন্দু দাগাও:** একটি শীর্ষ বা বাহুতে চিহ্ন দাও, যাতে ঘোরা টের পাওয়া যায়।
3. **ধীরে ঘোরাও:** চিত্রটি প্রথম যে কোণে আদি চিত্রের সাথে মেলে, সেই কোণ $\theta$ লেখো।
4. **ভাগ করো:** মাত্রা $=360^\circ\div\theta$।
:::

::: example উদাহরণ (অতিরিক্ত): সমবাহু ত্রিভুজের মাত্রা
সমবাহু ত্রিভুজ $ABC$-এর ঘূর্ণন কেন্দ্র, ঘূর্ণন কোণ ও মাত্রা নির্ণয় করো।

::: sol
::: fig চিত্র: সমবাহু ত্রিভুজের পরপর $120^\circ$ ঘূর্ণন
<svg viewBox="0 0 600 160" width="540" class="anim">
<g class="s1">
<polygon points="75,34 31.7,109 118.3,109" class="fillC sC"/>
<circle cx="75" cy="84" r="2.5" class="dot"/>
<text x="75" y="26.5" class="lbl tB b" text-anchor="middle">A</text>
<text x="20.4" y="121" class="lbl" text-anchor="middle">B</text>
<text x="129.6" y="121" class="lbl" text-anchor="middle">C</text>
<text x="75" y="152" class="num b" text-anchor="middle">0°</text>
</g>
<path d="M137 62 H161" class="sB arrow s2"/>
<text x="149" y="53" class="num tB s2" text-anchor="middle">+120°</text>
<g class="s3">
<polygon points="225,34 181.7,109 268.3,109" class="fillC sC"/>
<circle cx="225" cy="84" r="2.5" class="dot"/>
<text x="170.4" y="121" class="lbl tB b" text-anchor="middle">A</text>
<text x="279.6" y="121" class="lbl" text-anchor="middle">B</text>
<text x="225" y="26.5" class="lbl" text-anchor="middle">C</text>
<text x="225" y="152" class="num b" text-anchor="middle">120°</text>
</g>
<path d="M287 62 H311" class="sB arrow s4"/>
<text x="299" y="53" class="num tB s4" text-anchor="middle">+120°</text>
<g class="s5">
<polygon points="375,34 331.7,109 418.3,109" class="fillC sC"/>
<circle cx="375" cy="84" r="2.5" class="dot"/>
<text x="429.6" y="121" class="lbl tB b" text-anchor="middle">A</text>
<text x="375" y="26.5" class="lbl" text-anchor="middle">B</text>
<text x="320.4" y="121" class="lbl" text-anchor="middle">C</text>
<text x="375" y="152" class="num b" text-anchor="middle">240°</text>
</g>
<path d="M437 62 H461" class="sB arrow s6"/>
<text x="449" y="53" class="num tB s6" text-anchor="middle">+120°</text>
<g class="s7">
<polygon points="525,34 481.7,109 568.3,109" class="fillC sC"/>
<circle cx="525" cy="84" r="2.5" class="dot"/>
<text x="525" y="26.5" class="lbl tB b" text-anchor="middle">A</text>
<text x="470.4" y="121" class="lbl" text-anchor="middle">B</text>
<text x="579.6" y="121" class="lbl" text-anchor="middle">C</text>
<text x="525" y="152" class="num b" text-anchor="middle">360°</text>
</g>
</svg>
:::

সমবাহু ত্রিভুজের ঘূর্ণন কেন্দ্র মধ্যমা তিনটির ছেদবিন্দু (ভরকেন্দ্র)। এই বিন্দু থেকে তিন শীর্ষের দূরত্ব সমান এবং তিনটি শীর্ষ কেন্দ্রের চারদিকের $360^\circ$-কে সমান তিন ভাগ করে।

$$\therefore \text{ঘূর্ণন কোণ}=\frac{360^\circ}{3}=120^\circ$$

$120^\circ$, $240^\circ$ ও $360^\circ$ ঘুরলে ত্রিভুজটি মিলে যায়, অর্থাৎ মোট $3$ বার।

**উত্তর:** কেন্দ্র ভরকেন্দ্র, কোণ $120^\circ$, মাত্রা $3$।
:::
:::

::: example উদাহরণ (অতিরিক্ত): মাত্রা থেকে কোণ, কোণ থেকে মাত্রা
(ক) একটি চিত্রের ঘূর্ণন প্রতিসমতার মাত্রা $9$। কমপক্ষে কত ডিগ্রি ঘোরালে চিত্রটি মিলে যাবে?

(খ) একটি চিত্র সবচেয়ে কম $45^\circ$ ঘুরে নিজের সাথে মেলে। এর মাত্রা কত?

(গ) কোনো চিত্রের ঘূর্ণন প্রতিসমতার কোণ (সবচেয়ে ছোট কোণ) কি $50^\circ$ হতে পারে?

::: sol
**(ক)** কোণ $=\dfrac{360^\circ}{9}=40^\circ$।

**(খ)** মাত্রা $=\dfrac{360^\circ}{45^\circ}=8$। সুষম অষ্টভুজ এমন একটি চিত্র।

**(গ)** $\dfrac{360^\circ}{50^\circ}=7.2$, যা পূর্ণসংখ্যা নয়। মাত্রা হলো মিলে যাওয়ার সংখ্যা, তাই তা পূর্ণসংখ্যা হতেই হবে। সুতরাং $50^\circ$ হতে পারে না।

**উত্তর:** (ক) $40^\circ$, (খ) $8$, (গ) না।
:::
:::

::: example উদাহরণ (অতিরিক্ত): ঘূর্ণনের পরে শীর্ষের অবস্থান
$PQRS$ বর্গের $P$ উপরের ডান কোণে, এবং $P,Q,R,S$ ঘড়ির কাঁটার বিপরীত ক্রমে আছে। বর্গটিকে কেন্দ্রের সাপেক্ষে ধনাত্মক দিকে $270^\circ$ ঘোরালে $P$ কোথায় যাবে?

::: sol
::: fig চিত্র: ধনাত্মক দিকে $270^\circ$ ঘূর্ণনের আগে ও পরে
<svg viewBox="0 0 360 162" width="330" class="anim">
<rect x="31" y="36" width="88" height="88" class="fillA sA s1"/>
<circle cx="75" cy="80" r="2.5" class="dot s1"/>
<text x="128.2" y="32.3" class="lbl tB b s1" text-anchor="middle">P</text>
<text x="21.8" y="32.3" class="lbl s1" text-anchor="middle">Q</text>
<text x="21.8" y="138.7" class="lbl s1" text-anchor="middle">R</text>
<text x="128.2" y="138.7" class="lbl s1" text-anchor="middle">S</text>
<rect x="241" y="36" width="88" height="88" class="fillA sA s4"/>
<circle cx="285" cy="80" r="2.5" class="dot s4"/>
<text x="338.2" y="138.7" class="lbl tB b s4" text-anchor="middle">P</text>
<text x="338.2" y="32.3" class="lbl s4" text-anchor="middle">Q</text>
<text x="231.8" y="32.3" class="lbl s4" text-anchor="middle">R</text>
<text x="231.8" y="138.7" class="lbl s4" text-anchor="middle">S</text>
<path d="M92 63 A24 24 0 1 0 92 97" class="arc arrow s2"/>
<text x="180" y="64" class="num tB s3" text-anchor="middle">+270°</text>
<path d="M152 80 H205" class="sB arrow s3"/>
</svg>
:::

$270^\circ=3\times90^\circ$, অর্থাৎ তিনটি এক-চতুর্থাংশ ঘূর্ণন। ধনাত্মক দিকে (ঘড়ির কাঁটার বিপরীতে) $P$ ক্রমে যায়

উপরের ডান $\to$ উপরের বাম $\to$ নিচের বাম $\to$ নিচের ডান।

**উত্তর:** $P$ যাবে নিচের ডান কোণে, অর্থাৎ যেখানে আগে $S$ ছিল।
:::
:::

::: tip
ধনাত্মক দিকে $270^\circ$ ঘোরা আর ঘড়ির কাঁটার দিকে $360^\circ-270^\circ=90^\circ$ ঘোরার ফল একই। বড় কোণ পেলে উল্টো দিকের ছোট কোণটি ভেবে নাও।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৮১)
(ক) চারপাশের পরিবেশ থেকে $5$টি সমতলীয় বস্তুর উদাহরণ দাও, যাদের ঘূর্ণন প্রতিসমতা আছে।

(খ) পাঠ্যবইয়ের পাঁচটি চিত্রের ঘূর্ণন প্রতিসমতা নির্ণয় করো: (ক) আড়াআড়ি ($\times$ এর মতো) দুটি লম্ব ব্যাসসহ বৃত্ত, (খ) $\mathrm{H}$ আকৃতি, (গ) পরস্পর $120^\circ$ কোণে তিনটি ব্যাসার্ধসহ বৃত্ত, (ঘ) $+$ এর মতো দুটি লম্ব ব্যাসসহ বৃত্ত, (ঙ) সমবাহু ত্রিভুজ।

::: sol
**(ক)** একটি নমুনা উত্তর নিচে দেওয়া হলো; তুমি নিজের দেখা অন্য বস্তুও লিখতে পারো।

::: fig চিত্র: ঘূর্ণন প্রতিসমতা আছে এমন পাঁচটি বস্তু
<svg viewBox="0 0 600 150" width="540">
<rect x="22" y="17" width="76" height="76" class="fillB sB"/>
<polygon points="60,17 98,55 60,93 22,55" class="fillY sB"/>
<text x="60" y="122" class="bn" text-anchor="middle">বর্গাকার টাইলস</text>
<text x="60" y="142" class="bn tA b" text-anchor="middle">মাত্রা ৪</text>
<rect x="152" y="12" width="57" height="81" class="fillW"/>
<text x="180" y="122" class="bn" text-anchor="middle">সাদা কাগজ</text>
<text x="180" y="142" class="bn tA b" text-anchor="middle">মাত্রা ২</text>
<polygon points="342,55 321,18.6 279,18.6 258,55 279,91.4 321,91.4" class="fillGray"/>
<circle cx="300" cy="55" r="20" class="fillW"/>
<text x="300" y="122" class="bn" text-anchor="middle">নাটের মুখ</text>
<text x="300" y="142" class="bn tA b" text-anchor="middle">মাত্রা ৬</text>
<polygon points="420,14 410.1,44.4 378.2,44.4 404,63.2 394.1,93.6 420,74.8 445.9,93.6 436,63.2 461.8,44.4 429.9,44.4" class="fillGold sN"/>
<text x="420" y="122" class="bn" text-anchor="middle">কাগজের তারা</text>
<text x="420" y="142" class="bn tA b" text-anchor="middle">মাত্রা ৫</text>
<circle cx="540" cy="55" r="41" class="fillA sA"/>
<circle cx="540" cy="55" r="13" class="fillW sA"/>
<text x="540" y="122" class="bn" text-anchor="middle">সিডি (চাকতি)</text>
<text x="540" y="142" class="bn tA b" text-anchor="middle">মাত্রা অসীম</text>
<circle cx="60" cy="55" r="2.3" class="dot"/>
<circle cx="180.5" cy="52.5" r="2.3" class="dot"/>
<circle cx="300" cy="55" r="2.3" class="dot"/>
<circle cx="420" cy="58" r="2.3" class="dot"/>
<circle cx="540" cy="55" r="2.3" class="dot"/>
</svg>
:::

| বস্তু | ঘূর্ণন কেন্দ্র | ঘূর্ণন কোণ | মাত্রা |
|:---|:---|---|---|
| মেঝের বর্গাকার টাইলস | কর্ণদ্বয়ের ছেদবিন্দু | $90^\circ$ | $4$ |
| আয়তাকার সাদা কাগজ | কর্ণদ্বয়ের ছেদবিন্দু | $180^\circ$ | $2$ |
| নাটের সুষম ষড়ভুজাকার মুখ | ষড়ভুজের কেন্দ্র | $60^\circ$ | $6$ |
| কাগজে কাটা সুষম পাঁচ কোণা তারা | তারার কেন্দ্র | $72^\circ$ | $5$ |
| লেখাহীন সিডি (বৃত্তাকার চাকতি) | বৃত্তের কেন্দ্র | যেকোনো কোণ | অসীম |

**(খ)** প্রতিটি চিত্রে একটি বিন্দু লাল রঙে চিহ্নিত করি। কেন্দ্র ($\times$) ধরে ঘোরালে লাল বিন্দুটি যখন প্রথমবার হলুদ বিন্দুতে পৌঁছায়, তখনই চিত্রটি মিলে যায়। সেই কোণ দিয়ে $360^\circ$-কে ভাগ করলেই মাত্রা।

::: fig চিত্র: পাঁচটি চিত্রের সবচেয়ে ছোট ঘূর্ণন কোণ ও মাত্রা
<svg viewBox="0 0 600 176" width="540" class="anim">
<circle cx="60" cy="62" r="42" class="fillA sA"/>
<line x1="60" y1="62" x2="89.7" y2="32.3" class="sA"/>
<line x1="60" y1="62" x2="30.3" y2="32.3" class="sA"/>
<line x1="60" y1="62" x2="30.3" y2="91.7" class="sA"/>
<line x1="60" y1="62" x2="89.7" y2="91.7" class="sA"/>
<path d="M73.1 46.9 A20 20 0 0 0 47.4 46.5" class="arc arrow s2"/>
<circle cx="89.7" cy="32.3" r="4" class="fillRed nostroke s1"/>
<circle cx="30.3" cy="32.3" r="4" class="fillGold s3"/>
<line x1="56.8" y1="58.8" x2="63.2" y2="65.2" class=""/><line x1="56.8" y1="65.2" x2="63.2" y2="58.8" class=""/>
<text x="60" y="126" class="bn b" text-anchor="middle">(ক)</text>
<text x="60" y="147" class="num tB s3" text-anchor="middle">90°</text>
<text x="60" y="168" class="bn tA b s4" text-anchor="middle">মাত্রা ৪</text>
<line x1="146" y1="26" x2="146" y2="98" class="sA"/>
<line x1="214" y1="26" x2="214" y2="98" class="sA"/>
<line x1="146" y1="62" x2="214" y2="62" class="sA"/>
<path d="M197.9 60.4 A18 18 0 0 0 162.1 60.1" class="arc arrow s2"/>
<circle cx="214" cy="26" r="4" class="fillRed nostroke s1"/>
<circle cx="146" cy="98" r="4" class="fillGold s3"/>
<line x1="176.8" y1="58.8" x2="183.2" y2="65.2" class=""/><line x1="176.8" y1="65.2" x2="183.2" y2="58.8" class=""/>
<text x="180" y="126" class="bn b" text-anchor="middle">(খ)</text>
<text x="180" y="147" class="num tB s3" text-anchor="middle">180°</text>
<text x="180" y="168" class="bn tA b s4" text-anchor="middle">মাত্রা ২</text>
<circle cx="300" cy="62" r="42" class="fillA sA"/>
<line x1="300" y1="62" x2="300" y2="20" class="sA"/>
<line x1="300" y1="62" x2="263.6" y2="83" class="sA"/>
<line x1="300" y1="62" x2="336.4" y2="83" class="sA"/>
<path d="M298.6 42 A20 20 0 0 0 281.7 70.1" class="arc arrow s2"/>
<circle cx="300" cy="20" r="4" class="fillRed nostroke s1"/>
<circle cx="263.6" cy="83" r="4" class="fillGold s3"/>
<line x1="296.8" y1="58.8" x2="303.2" y2="65.2" class=""/><line x1="296.8" y1="65.2" x2="303.2" y2="58.8" class=""/>
<text x="300" y="126" class="bn b" text-anchor="middle">(গ)</text>
<text x="300" y="147" class="num tB s3" text-anchor="middle">120°</text>
<text x="300" y="168" class="bn tA b s4" text-anchor="middle">মাত্রা ৩</text>
<circle cx="420" cy="62" r="42" class="fillA sA"/>
<line x1="420" y1="62" x2="462" y2="62" class="sA"/>
<line x1="420" y1="62" x2="420" y2="20" class="sA"/>
<line x1="420" y1="62" x2="378" y2="62" class="sA"/>
<line x1="420" y1="62" x2="420" y2="104" class="sA"/>
<path d="M440 60.6 A20 20 0 0 0 422.1 42.1" class="arc arrow s2"/>
<circle cx="462" cy="62" r="4" class="fillRed nostroke s1"/>
<circle cx="420" cy="20" r="4" class="fillGold s3"/>
<line x1="416.8" y1="58.8" x2="423.2" y2="65.2" class=""/><line x1="416.8" y1="65.2" x2="423.2" y2="58.8" class=""/>
<text x="420" y="126" class="bn b" text-anchor="middle">(ঘ)</text>
<text x="420" y="147" class="num tB s3" text-anchor="middle">90°</text>
<text x="420" y="168" class="bn tA b s4" text-anchor="middle">মাত্রা ৪</text>
<polygon points="540,22 500.2,91 579.8,91" class="fillA sA"/>
<path d="M539 53 A15 15 0 0 0 526.3 74.1" class="arc arrow s2"/>
<circle cx="540" cy="22" r="4" class="fillRed nostroke s1"/>
<circle cx="500.2" cy="91" r="4" class="fillGold s3"/>
<line x1="536.8" y1="64.8" x2="543.2" y2="71.2" class=""/><line x1="536.8" y1="71.2" x2="543.2" y2="64.8" class=""/>
<text x="540" y="126" class="bn b" text-anchor="middle">(ঙ)</text>
<text x="540" y="147" class="num tB s3" text-anchor="middle">120°</text>
<text x="540" y="168" class="bn tA b s4" text-anchor="middle">মাত্রা ৩</text>
</svg>
:::

| চিত্র | কেন মেলে | কোণ | মাত্রা |
|:---|:---|---|---|
| (ক) বৃত্ত, $\times$ ব্যাস | চারটি ব্যাসার্ধ আছে, পাশাপাশি দুটির মধ্যে কোণ $90^\circ$ | $90^\circ$ | $4$ |
| (খ) $\mathrm H$ আকৃতি | অর্ধ ঘূর্ণনে খাড়া দুই রেখা জায়গা বদলায়; $90^\circ$-তে খাড়া রেখা শোয়ানো হয়ে যায়, তাই মেলে না | $180^\circ$ | $2$ |
| (গ) বৃত্ত, তিন ব্যাসার্ধ | তিনটি ব্যাসার্ধ পরস্পর $120^\circ$ কোণে | $120^\circ$ | $3$ |
| (ঘ) বৃত্ত, $+$ ব্যাস | চারটি ব্যাসার্ধ আছে, পাশাপাশি দুটির মধ্যে কোণ $90^\circ$ | $90^\circ$ | $4$ |
| (ঙ) সমবাহু ত্রিভুজ | শীর্ষ তিনটি কেন্দ্রে $120^\circ$ করে দূরে | $120^\circ$ | $3$ |

**উত্তর:** (ক) $4$, (খ) $2$, (গ) $3$, (ঘ) $4$, (ঙ) $3$।
:::
:::

::: warn
ফাঁকা বৃত্তের মাত্রা অসীম, কিন্তু ভেতরে ব্যাস বা ব্যাসার্ধ আঁকা থাকলে আর তা থাকে না। তখন ভেতরের রেখাগুলোও মিলতে হবে; তাই মাত্রা ঠিক করে ওই রেখাগুলো।
:::
