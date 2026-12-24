### লোডশেডিং (Load Shedding)

প্রতিটি বিদ্যুৎকেন্দ্র নির্দিষ্ট পরিমাণ বিদ্যুৎ তৈরি করে। সব কেন্দ্রের বিদ্যুৎ এসে জমা হয় একটি যৌথ ব্যবস্থায়, যার নাম **জাতীয় গ্রিড** (national grid)। এলাকার চাহিদা অনুযায়ী গ্রিড থেকে সাবস্টেশন হয়ে বিদ্যুৎ যায় গ্রাহকের কাছে। কিন্তু চাহিদা যদি উৎপাদনের চেয়ে বেশি হয়, সবাইকে একসঙ্গে বিদ্যুৎ দেওয়া যায় না।

::: concept দুই ফ্যান, তিন ঘর
তিন ঘরের জন্য টেবিল ফ্যান আছে দুটি। সবাইকে একসঙ্গে দেওয়া যাবে না। তাই ন্যায্য উপায় হলো পালা করা: প্রতিবার দুই ঘর পাবে, এক ঘর অপেক্ষা করবে, কিছুক্ষণ পর পালা বদলাবে। লোডশেডিংও ঠিক এমন একটি পালা।
:::

::: formula লোডশেডিং (load shedding)
বিদ্যুতের চাহিদা উৎপাদনের চেয়ে বেশি হলে সাবস্টেশন এক এলাকায় বিদ্যুৎ দেওয়ার জন্য অন্য এলাকার সরবরাহ সাময়িকভাবে বন্ধ রাখে। এই প্রক্রিয়ার নাম লোডশেডিং।

$$\text{চাহিদা} > \text{উৎপাদন} \;\Rightarrow\; \text{লোডশেডিং}$$
:::

::: steps লোডশেডিং কীভাবে ঘটে
1. **উৎপাদন জমা হয়:** সব বিদ্যুৎকেন্দ্রের বিদ্যুৎ জাতীয় গ্রিডে যোগ হয়।
2. **চাহিদা বাড়ে:** এলাকাগুলোর মোট চাহিদা সরবরাহের সীমা ছাড়িয়ে যায়।
3. **সাবস্টেশন বেছে নেয়:** এক এলাকা চালু রাখতে অন্য এলাকার সরবরাহ বন্ধ করে।
4. **পালা বদলায়:** একটানা কয়েক ঘণ্টা দরকার হলে বিভিন্ন এলাকা আলাদা আলাদা সময়ে বন্ধ রাখা হয়।
5. **আবার চালু:** সাবস্টেশন প্রয়োজনীয় বিদ্যুৎ পেলে বন্ধ এলাকায় সরবরাহ শুরু হয়।
:::

::: fig চিত্র: তিন এলাকার চাহিদা, দুই এলাকার মতো উৎপাদন — পালা করে একটি এলাকা অন্ধকার থাকে (ওয়েব সংস্করণে পালা বদলায়)
<svg viewBox="0 0 540 290" width="500" class="anim">
<rect x="180" y="12" width="180" height="42" rx="8" class="fillY sN s1"/>
<text x="270" y="39" class="bn b s1" text-anchor="middle">জাতীয় গ্রিড</text>
<line x1="270" y1="54" x2="270" y2="84" class="arrow sB s2"/>
<rect x="195" y="86" width="150" height="42" rx="8" class="fillA sA s2"/>
<text x="270" y="113" class="bn b s2" text-anchor="middle">সাবস্টেশন</text>
<path d="M215 128 L100 182" class="sB thick s3"/>
<path d="M270 128 V182" class="sB thick s3"/>
<path d="M325 128 L440 182" class="sB thick s3"/>
<g class="s3">
<rect x="65" y="208" width="70" height="42" class="fillGray"/><path d="M55 208 L100 180 L145 208 Z" class="fillN"/>
<rect x="75" y="218" width="17" height="17" style="fill:#ffd84d"><animate attributeName="fill" values="#ffd84d;#ffd84d;#3b4252" calcMode="discrete" dur="6s" repeatCount="indefinite"/></rect>
<rect x="108" y="218" width="17" height="17" style="fill:#ffd84d"><animate attributeName="fill" values="#ffd84d;#ffd84d;#3b4252" calcMode="discrete" dur="6s" repeatCount="indefinite"/></rect>
<rect x="235" y="208" width="70" height="42" class="fillGray"/><path d="M225 208 L270 180 L315 208 Z" class="fillN"/>
<rect x="245" y="218" width="17" height="17" style="fill:#ffd84d"><animate attributeName="fill" values="#ffd84d;#3b4252;#ffd84d" calcMode="discrete" dur="6s" repeatCount="indefinite"/></rect>
<rect x="278" y="218" width="17" height="17" style="fill:#ffd84d"><animate attributeName="fill" values="#ffd84d;#3b4252;#ffd84d" calcMode="discrete" dur="6s" repeatCount="indefinite"/></rect>
<rect x="405" y="208" width="70" height="42" class="fillGray"/><path d="M395 208 L440 180 L485 208 Z" class="fillN"/>
<rect x="415" y="218" width="17" height="17" style="fill:#3b4252"><animate attributeName="fill" values="#3b4252;#ffd84d;#ffd84d" calcMode="discrete" dur="6s" repeatCount="indefinite"/></rect>
<rect x="448" y="218" width="17" height="17" style="fill:#3b4252"><animate attributeName="fill" values="#3b4252;#ffd84d;#ffd84d" calcMode="discrete" dur="6s" repeatCount="indefinite"/></rect>
<text x="100" y="274" class="bn b" text-anchor="middle">এলাকা ক</text>
<text x="270" y="274" class="bn b" text-anchor="middle">এলাকা খ</text>
<text x="440" y="274" class="bn b" text-anchor="middle">এলাকা গ</text>
</g>
<g class="s4">
<path d="M375 144 L391 166 M391 144 L375 166" class="thick sR"><animate attributeName="opacity" values="1;0;0" calcMode="discrete" dur="6s" repeatCount="indefinite"/></path>
<path d="M262 144 L278 166 M278 144 L262 166" class="thick sR" opacity="0"><animate attributeName="opacity" values="0;1;0" calcMode="discrete" dur="6s" repeatCount="indefinite"/></path>
<path d="M149 144 L165 166 M165 144 L149 166" class="thick sR" opacity="0"><animate attributeName="opacity" values="0;0;1" calcMode="discrete" dur="6s" repeatCount="indefinite"/></path>
<text x="410" y="150" class="bn" style="fill:#b54848">সরবরাহ বন্ধ<animate attributeName="opacity" values="1;0;0" calcMode="discrete" dur="6s" repeatCount="indefinite"/></text>
</g>
</svg>
:::

ধরো, তিন এলাকার প্রতিটির চাহিদা $40\,\mathrm{MW}$ (মেগাওয়াট, $1\,\mathrm{MW}=10^6\,\mathrm W$), মোট $120\,\mathrm{MW}$; কিন্তু পাওয়া যাচ্ছে $80\,\mathrm{MW}$। ঘাটতি $120-80=40\,\mathrm{MW}$, ঠিক একটি এলাকার চাহিদার সমান। তাই যেকোনো সময়ে একটি এলাকা বন্ধ রাখতে হবে। (সংখ্যাগুলো কেবল বোঝানোর জন্য।)

::: fig চিত্র: উৎপাদন বনাম চাহিদা, আর চক্রাকারে লোডশেডিংয়ের সময়সূচি
<svg viewBox="0 0 560 290" width="510" class="anim">
<line x1="46" y1="240" x2="230" y2="240" class="axis"/>
<line x1="46" y1="240" x2="46" y2="34" class="axis"/>
<text x="14" y="22" class="bn small">ক্ষমতা (MW)</text>
<line x1="42" y1="180" x2="50" y2="180"/><text x="38" y="185" class="num small" text-anchor="end">40</text>
<line x1="42" y1="120" x2="50" y2="120"/><text x="38" y="125" class="num small" text-anchor="end">80</text>
<line x1="42" y1="60" x2="50" y2="60"/><text x="38" y="65" class="num small" text-anchor="end">120</text>
<rect x="66" y="120" width="52" height="120" class="fillC sC s1"/>
<text x="92" y="262" class="bn s1" text-anchor="middle">উৎপাদন</text>
<rect x="150" y="180" width="52" height="60" class="fillA sA s2"/><text x="176" y="215" class="bn s2" text-anchor="middle">ক</text>
<rect x="150" y="120" width="52" height="60" class="fillB sB s2"/><text x="176" y="155" class="bn s2" text-anchor="middle">খ</text>
<rect x="150" y="60" width="52" height="60" class="fillD sD s2"/><text x="176" y="95" class="bn s2" text-anchor="middle">গ</text>
<text x="176" y="262" class="bn s2" text-anchor="middle">চাহিদা</text>
<line x1="66" y1="120" x2="222" y2="120" class="dash sR s3"/>
<text x="92" y="86" class="bn s3" text-anchor="middle" style="fill:#b54848">ঘাটতি</text>
<text x="92" y="106" class="num s3" text-anchor="middle" style="fill:#b54848">40 MW</text>
<text x="340" y="50" class="bn b s4" text-anchor="middle">পালা ১</text>
<text x="420" y="50" class="bn b s4" text-anchor="middle">পালা ২</text>
<text x="500" y="50" class="bn b s4" text-anchor="middle">পালা ৩</text>
<text x="292" y="92" class="bn b s4" text-anchor="end">ক</text>
<text x="292" y="152" class="bn b s4" text-anchor="end">খ</text>
<text x="292" y="212" class="bn b s4" text-anchor="end">গ</text>
<g class="s5">
<rect x="304" y="62" width="72" height="50" rx="5" class="fillY"/><text x="340" y="92" class="bn" text-anchor="middle">চালু</text>
<rect x="304" y="122" width="72" height="50" rx="5" class="fillY"/><text x="340" y="152" class="bn" text-anchor="middle">চালু</text>
<rect x="304" y="182" width="72" height="50" rx="5" style="fill:#4b5563"/><text x="340" y="212" class="bn" text-anchor="middle" style="fill:#fff">বন্ধ</text>
</g>
<g class="s6">
<rect x="384" y="62" width="72" height="50" rx="5" class="fillY"/><text x="420" y="92" class="bn" text-anchor="middle">চালু</text>
<rect x="384" y="122" width="72" height="50" rx="5" style="fill:#4b5563"/><text x="420" y="152" class="bn" text-anchor="middle" style="fill:#fff">বন্ধ</text>
<rect x="384" y="182" width="72" height="50" rx="5" class="fillY"/><text x="420" y="212" class="bn" text-anchor="middle">চালু</text>
</g>
<g class="s7">
<rect x="464" y="62" width="72" height="50" rx="5" style="fill:#4b5563"/><text x="500" y="92" class="bn" text-anchor="middle" style="fill:#fff">বন্ধ</text>
<rect x="464" y="122" width="72" height="50" rx="5" class="fillY"/><text x="500" y="152" class="bn" text-anchor="middle">চালু</text>
<rect x="464" y="182" width="72" height="50" rx="5" class="fillY"/><text x="500" y="212" class="bn" text-anchor="middle">চালু</text>
</g>
<text x="420" y="262" class="bn s8" text-anchor="middle">প্রতি পালায় একটি এলাকা বন্ধ</text>
</svg>
:::

একটি এলাকা একটানা অনেকক্ষণ অন্ধকারে না রেখে কষ্টটা সবার মধ্যে ভাগ করে দেওয়া হয়। এতে লোডশেডিং গ্রাহকের কাছে তুলনামূলক সহনীয় হয়।

::: compare সিস্টেম লস বনাম লোডশেডিং
| বিষয় | সিস্টেম লস | লোডশেডিং |
|---|---|---|
| কী | তারে শক্তির ক্ষয় | এলাকায় সরবরাহ সাময়িক বন্ধ রাখা |
| কারণ | পরিবাহী তারের রোধ | চাহিদা উৎপাদনের চেয়ে বেশি |
| ধরন | তাপ উৎপাদনের ভৌত ঘটনা, $I^2R$ | কর্তৃপক্ষের নেওয়া ব্যবস্থা |
| কখন ঘটে | তারে বিদ্যুৎ চললেই | ঘাটতি দেখা দিলে |
| গ্রাহক কী টের পায় | সরাসরি কিছু নয় | বিদ্যুৎ চলে যায় |
| কমানোর উপায় | উচ্চ ভোল্টেজে পাঠানো | উৎপাদন বাড়ানো, অপচয় ও চাহিদা কমানো |
:::

::: tip এক লাইনে মনে রাখো
**লস = তারের দোষ** (রোধে তাপ), **শেডিং = ঘাটতির পালা** (চাহিদা বেশি)।
:::

### নিজেকে যাচাই করো

::: q ক্যু ১
তড়িৎ ক্ষমতা কাকে বলে? এর একক কী?
:::
::: sol
কোনো বর্তনী বা যন্ত্রে প্রতি সেকেন্ডে যতটা বৈদ্যুতিক শক্তি খরচ হয়, তাকে তড়িৎ ক্ষমতা বলে: $P=VI$। একক ওয়াট ($\mathrm W$)।
:::

::: q ক্যু ২
$1$ ইউনিট বিদ্যুৎ বলতে কী বোঝায়?
:::
::: sol
$1\,\mathrm{kW}$ ক্ষমতার যন্ত্র $1$ ঘণ্টা চললে যে শক্তি খরচ হয়, সেটিই $1$ ইউনিট বা $1\,\mathrm{kWh}$। জুলে এর মান $1000\times3600 = 3.6\times10^6\,\mathrm J$।
:::

::: q ক্যু ৩
ফিলামেন্ট বাল্বের প্রচলন কমে যাচ্ছে কেন?
:::
::: sol
এই বাল্বে আলো পেতে হলে ফিলামেন্টকে খুব উত্তপ্ত করতে হয়। ফলে বিদ্যুৎশক্তির বড় অংশ তাপ হয়ে নষ্ট হয়, আলো হয় সামান্য অংশ। একই আলোর জন্য বেশি শক্তি খরচ হয় বলে মানুষ এর ব্যবহার কমিয়ে দিচ্ছে।
:::

::: q ক্যু ৪
একটি $10\,\Omega$ রোধের ভেতর দিয়ে $5$ মিনিট $2\,\mathrm A$ বিদ্যুৎ চললে কত তাপ উৎপন্ন হবে?
:::
::: sol
**দেওয়া আছে:** $R=10\,\Omega$, $I=2\,\mathrm A$, $t=5\times60=300\,\mathrm s$

$$\begin{aligned}
P &= I^2R = 2^2\times10 = 40\,\mathrm W \\
W &= Pt = 40\times300 = 12000\,\mathrm J
\end{aligned}$$

**উত্তর:** $12000\,\mathrm J$ বা $12\,\mathrm{kJ}$।
:::

::: q ক্যু ৫
চক্রাকারে লোডশেডিং করা হয় কেন?
:::
::: sol
একটানা কয়েক ঘণ্টা লোডশেডিং দরকার হলে একই এলাকা পুরো সময় অন্ধকারে থাকলে কষ্ট অসহনীয় হয়। তাই কর্তৃপক্ষ আলাদা আলাদা সময়ে আলাদা এলাকা বন্ধ রাখে, যাতে প্রতিটি এলাকায় বন্ধের সময় কম হয় এবং তা সহনীয় থাকে।
:::

::: q MCQ ১
কোনটি তড়িৎ ক্ষমতার সূত্র **নয়**?

(ক) $VI$  (খ) $I^2R$  (গ) $\dfrac{V^2}{R}$  (ঘ) $VQ$
:::
::: sol
$VQ$ হলো কাজ বা শক্তি। একে সময় দিয়ে ভাগ করলে তবেই ক্ষমতা পাওয়া যায়। বাকি তিনটি ক্ষমতার তিন রূপ।

**উত্তর:** (ঘ)
:::

::: q MCQ ২
কিলোওয়াট-ঘণ্টা কোন রাশির একক?

(ক) ক্ষমতা  (খ) শক্তি  (গ) বিভব পার্থক্য  (ঘ) বিদ্যুৎপ্রবাহ
:::
::: sol
কিলোওয়াট (ক্ষমতা) $\times$ ঘণ্টা (সময়) $=$ শক্তি। শুধু কিলোওয়াট হলে ক্ষমতার একক হতো।

**উত্তর:** (খ)
:::

::: q MCQ ৩
$220\,\mathrm V$, $40\,\mathrm W$ লেখা বাল্বের রোধ কত?

(ক) $5.5\,\Omega$  (খ) $484\,\Omega$  (গ) $1210\,\Omega$  (ঘ) $8800\,\Omega$
:::
::: sol
$R=\dfrac{V^2}{P}=\dfrac{(220)^2}{40}=\dfrac{48400}{40}=1210\,\Omega$। $484\,\Omega$ হলো $100\,\mathrm W$ বাল্বের রোধ; একই ভোল্টেজে ক্ষমতা কম হলে রোধ বেশি।

**উত্তর:** (গ)
:::

::: q MCQ ৪
একই ক্ষমতা পাঠাতে লাইনের ভোল্টেজ $5$ গুণ করলে তারে তাপের অপচয় কত হবে?

(ক) $5$ গুণ  (খ) $25$ গুণ  (গ) $\dfrac15$ ভাগ  (ঘ) $\dfrac1{25}$ ভাগ
:::
::: sol
$P=VI$ একই থাকায় কারেন্ট হয় $\dfrac I5$। অপচয় $\left(\dfrac I5\right)^2R=\dfrac{I^2R}{25}$। (খ) আসে ভুল করে $\dfrac{V^2}{R}$-এ লাইনের ভোল্টেজ বসালে।

**উত্তর:** (ঘ)
:::

::: q MCQ ৫
গ্রাহকের কাছে বিতরণের আগে ভোল্টেজ কমায় কোনটি?

(ক) স্টেপ আপ ট্রান্সফর্মার  (খ) স্টেপ ডাউন ট্রান্সফর্মার  (গ) বিদ্যুৎ মিটার  (ঘ) বিদ্যুৎকেন্দ্র
:::
::: sol
উচ্চ ভোল্টেজের বিদ্যুৎ সরাসরি বাসায় ব্যবহার করা যায় না। স্টেপ ডাউন ট্রান্সফর্মার একে ব্যবহারযোগ্য নিম্ন ভোল্টেজে নামায়। স্টেপ আপ উল্টো কাজটি করে, পাঠানোর আগে।

**উত্তর:** (খ)
:::

::: q MCQ ৬
বিদ্যুৎ সরবরাহ সম্পর্কে—

(i) তারের রোধের জন্য সিস্টেম লস হয়  
(ii) উচ্চ ভোল্টেজে পাঠালে লস কমে  
(iii) চাহিদা উৎপাদনের চেয়ে কম হলে লোডশেডিং করতে হয়

নিচের কোনটি সঠিক?

(ক) i ও ii  (খ) i ও iii  (গ) ii ও iii  (ঘ) i, ii ও iii
:::
::: sol
(i) ঠিক: রোধে $I^2R$ তাপ উৎপন্ন হয়। (ii) ঠিক: একই ক্ষমতায় ভোল্টেজ বাড়লে কারেন্ট কমে। (iii) ভুল: লোডশেডিং হয় চাহিদা উৎপাদনের চেয়ে **বেশি** হলে।

**উত্তর:** (ক)
:::
