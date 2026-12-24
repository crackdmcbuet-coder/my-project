## ১১.৫ তড়িৎ ক্ষমতা ও বিদ্যুৎ সরবরাহ

বাতি জ্বলে, পাখা ঘোরে, ইস্ত্রি গরম হয় — সব কাজেই বৈদ্যুতিক শক্তি খরচ হয়। এই অংশে দেখব: শক্তি কত দ্রুত খরচ হচ্ছে তা কীভাবে মাপা যায়, মাস শেষে বিল কীভাবে হিসাব হয়, আর বিদ্যুৎকেন্দ্র থেকে বিদ্যুৎ কীভাবে বাসায় পৌঁছায়। (পাঠ্যবইয়ে বিষয়গুলো আছে ১১.৩ ও ১১.৪ অনুচ্ছেদে।)

::: tree এই অংশের বড় ছবি
- **তড়িৎ ক্ষমতা ও সরবরাহ**
  - **ক্ষমতা** — $P=VI$
    - **রোধে** — $P=I^2R=\dfrac{V^2}{R}$, পুরোটা তাপ
    - **যন্ত্রে** — $VI$ হারে শক্তি খরচ
  - **ব্যয়িত শক্তি** — $Pt$
    - **একক** — কিলোওয়াট-ঘণ্টা বা ইউনিট
  - **সরবরাহ** — উচ্চ ভোল্টেজে
    - **সিস্টেম লস** — তারে $I^2R$ তাপ
    - **লোডশেডিং** — চাহিদা $>$ উৎপাদন
:::

### তড়িৎ ক্ষমতা (Electric Power)

::: concept পানির কলের সঙ্গে তুলনা
উঁচু ট্যাংক থেকে পানি নেমে একটি চাকা ঘোরাচ্ছে। প্রতি সেকেন্ডে কতটা কাজ হবে তা দুটি জিনিসের ওপর নির্ভর করে: ট্যাংকটি **কত উঁচুতে**, আর প্রতি সেকেন্ডে **কত পানি** নামছে।

বিদ্যুতেও ঠিক তাই। উচ্চতার জায়গায় আছে বিভব পার্থক্য $V$, আর পানির প্রবাহের জায়গায় আছে বিদ্যুৎপ্রবাহ $I$। দুটির গুণফলই বলে দেয় প্রতি সেকেন্ডে কতটা শক্তি খরচ হচ্ছে: $P=VI$।
:::

বিভব পার্থক্যের অর্থ মনে করো: একক চার্জকে সরাতে যতটা কাজ করতে হয়, সেটিই $V$। তাহলে $Q$ চার্জকে সরাতে কাজ হবে তার $Q$ গুণ, অর্থাৎ $W=VQ$।

::: fig চিত্র: ব্যাটারি $V$ বিভব পার্থক্যে চার্জ সরায়; রোধের ভেতর দিয়ে $Q$ চার্জ গেলে $W=VQ$ শক্তি খরচ হয়
<svg viewBox="0 0 520 240" width="460" class="anim">
<path d="M150 104 V50 H370 V80" class="thick"/>
<path d="M370 160 V190 H150 V122" class="thick"/>
<path d="M370 80 l12 7 l-24 13 l24 13 l-24 13 l24 13 l-24 13 l12 8" class="thick sB"/>
<line x1="130" y1="104" x2="170" y2="104" class="thick sR"/>
<line x1="140" y1="122" x2="160" y2="122" class="thick sR" style="stroke-width:4"/>
<text x="178" y="102" class="num tB">+</text>
<text x="178" y="130" class="num">−</text>
<text x="112" y="110" class="bn" text-anchor="end">ব্যাটারি</text>
<text x="112" y="130" class="num tB" text-anchor="end">V</text>
<text x="394" y="118" class="bn">রোধ</text>
<text x="394" y="138" class="num tB">R</text>
<line x1="210" y1="36" x2="300" y2="36" class="arrow sA s1"/>
<text x="255" y="24" class="bn tA s1" text-anchor="middle">বিদ্যুৎপ্রবাহ I</text>
<g class="s2">
<circle cx="200" cy="50" r="8" class="fillGold"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 H170 V140 H-50 V0 Z"/></circle>
<circle cx="270" cy="50" r="8" class="fillGold"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 H100 V140 H-120 V0 Z"/></circle>
<circle cx="340" cy="50" r="8" class="fillGold"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 H30 V140 H-190 V0 Z"/></circle>
<circle cx="290" cy="190" r="8" class="fillGold"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 H-140 V-140 H80 V0 Z"/></circle>
<circle cx="215" cy="190" r="8" class="fillGold"><animateMotion dur="7s" repeatCount="indefinite" path="M0 0 H-65 V-140 H155 V0 Z"/></circle>
</g>
<text x="260" y="84" class="bn s2" text-anchor="middle">চার্জ Q</text>
<rect x="196" y="100" width="128" height="58" rx="8" class="fillY s3"/>
<text x="260" y="124" class="num s3" text-anchor="middle">W = VQ</text>
<text x="260" y="146" class="num s3" text-anchor="middle">P = W/t = VI</text>
<path d="M428 95 q8 -7 16 0 t16 0" class="sR s4 arrow"/>
<path d="M428 145 q8 -7 16 0 t16 0" class="sR s4 arrow"/>
<text x="470" y="125" class="bn s4" style="fill:#b54848">তাপ</text>
</svg>
:::

::: formula তড়িৎ ক্ষমতা (electric power)
কোনো বর্তনী বা যন্ত্রে **প্রতি সেকেন্ডে** যতটা কাজ হয় বা যতটা বৈদ্যুতিক শক্তি খরচ হয়, তাকে তড়িৎ ক্ষমতা বলে।

$$P = \frac{W}{t} = \frac{VQ}{t} = VI$$

রোধ $R$-এর বেলায় একই ক্ষমতা আরও দুভাবে লেখা যায়: $\;P = I^2R = \dfrac{V^2}{R}$
:::

| প্রতীক | অর্থ | একক (SI) |
|:---:|:---|:---|
| $P$ | ক্ষমতা (প্রতি সেকেন্ডে ব্যয়িত শক্তি) | ওয়াট, $\mathrm{W}$ ($=\mathrm{J\,s^{-1}}$) |
| $W$ | কাজ বা ব্যয়িত শক্তি | জুল, $\mathrm{J}$ |
| $V$ | রোধ বা যন্ত্রের দুই পাশের বিভব পার্থক্য | ভোল্ট, $\mathrm{V}$ |
| $Q$ | সরানো চার্জ | কুলম্ব, $\mathrm{C}$ |
| $I$ | বিদ্যুৎপ্রবাহ | অ্যাম্পিয়ার, $\mathrm{A}$ |
| $R$ | রোধ | ও'ম, $\Omega$ |
| $t$ | সময় | সেকেন্ড, $\mathrm{s}$ |

::: warn একই অক্ষর, দুই অর্থ
হেলানো $W$ মানে **কাজ** (রাশি), আর সংখ্যার পরে সোজা $\mathrm{W}$ মানে **ওয়াট** (একক)। তেমনি হেলানো $V$ বিভব পার্থক্য, সোজা $\mathrm{V}$ ভোল্ট।
:::

#### সূত্রগুলো কোথা থেকে আসে

::: steps ক্ষমতার তিন সূত্রের প্রতিপাদন
1. **কাজ লেখো:** $V$ বিভব পার্থক্যে $Q$ চার্জ সরালে কাজ $W=VQ$।
2. **সময় দিয়ে ভাগ করো:** ক্ষমতা মানে একক সময়ের কাজ, তাই $P=\dfrac{W}{t}=\dfrac{VQ}{t}$।
3. **প্রবাহ বসাও:** একক সময়ে প্রবাহিত চার্জই প্রবাহ, $\dfrac{Q}{t}=I$। কাজেই $P=VI$।
4. **$V$ সরাও:** ও'মের সূত্র $V=RI$ বসালে $P=(RI)\times I=I^2R$।
5. **$I$ সরাও:** $I=\dfrac VR$ বসালে $P=\left(\dfrac VR\right)^2R=\dfrac{V^2}{R}$।
:::

::: fig চিত্র: একটি সূত্র থেকেই বাকি দুটি — ও'মের সূত্র দিয়ে একবার $V$, একবার $I$ বদলাও
<svg viewBox="0 0 520 300" width="480" class="anim">
<rect x="165" y="12" width="190" height="46" rx="8" class="fillY sN s1"/>
<text x="260" y="41" class="num s1" text-anchor="middle">P = W/t = VQ/t</text>
<line x1="260" y1="58" x2="260" y2="94" class="arrow s2"/>
<text x="272" y="81" class="num small s2">Q/t = I</text>
<rect x="195" y="96" width="130" height="46" rx="8" class="fillD sD s2"/>
<text x="260" y="126" class="num b big s2" text-anchor="middle">P = VI</text>
<line x1="195" y1="130" x2="122" y2="192" class="arrow sA s3"/>
<text x="138" y="150" class="bn tA s3" text-anchor="end">V = RI বসাও</text>
<rect x="40" y="194" width="150" height="46" rx="8" class="fillA sA s3"/>
<text x="115" y="224" class="num b big s3" text-anchor="middle">P = I²R</text>
<line x1="325" y1="130" x2="398" y2="192" class="arrow sB s4"/>
<text x="382" y="150" class="bn tB s4">I = V/R বসাও</text>
<rect x="330" y="194" width="150" height="46" rx="8" class="fillB sB s4"/>
<text x="405" y="224" class="num b big s4" text-anchor="middle">P = V²/R</text>
<text x="115" y="264" class="bn s5" text-anchor="middle">I ও R জানা থাকলে</text>
<text x="115" y="285" class="bn small s5" text-anchor="middle">যেমন শ্রেণি সংযোগে: I সমান</text>
<text x="405" y="264" class="bn s5" text-anchor="middle">V ও R জানা থাকলে</text>
<text x="405" y="285" class="bn small s5" text-anchor="middle">যেমন সমান্তরালে: V সমান</text>
</svg>
:::

::: tip মনে রাখার উপায়: VIP
$P = VI$ — অক্ষরগুলো সাজালে হয় **V-I-P**। এই একটি সূত্র আর $V=RI$ মনে থাকলে বাকি দুটি নিজেই বানিয়ে নিতে পারবে।
:::

::: warn $R$ বাড়লে ক্ষমতা বাড়ে, না কমে?
$P=I^2R$ দেখে মনে হয় বাড়ে, $P=\dfrac{V^2}{R}$ দেখে মনে হয় কমে। বিরোধ নেই, প্রশ্ন হলো কোন রাশিটি **স্থির** আছে:

- $I$ স্থির থাকলে (শ্রেণি সংযোগ) বড় রোধে বেশি ক্ষমতা খরচ হয়।
- $V$ স্থির থাকলে (বাসার সমান্তরাল সংযোগ) ছোট রোধে বেশি ক্ষমতা খরচ হয়।
:::

### রোধে শক্তিটা যায় কোথায়?

$t$ সময় ধরে $P$ ক্ষমতা দিলে রোধ মোট $Pt$ শক্তি পায়। এই শক্তি হারিয়ে যায় না; রোধটি গরম হয়, অর্থাৎ শক্তিটুকু **তাপ** হয়ে বেরিয়ে আসে।

::: formula রোধে উৎপন্ন তাপশক্তি
$$W = Pt = VIt = I^2Rt = \frac{V^2}{R}t$$

$P$ ওয়াটে ও $t$ সেকেন্ডে নিলে শক্তি আসবে জুলে।
:::

পুরোনো ধরনের **ফিলামেন্ট বাল্ব** এই নিয়মেই জ্বলে। বিদ্যুৎ চললে এর ভেতরের সরু ফিলামেন্ট প্রচণ্ড উত্তপ্ত হয়, আর উত্তপ্ত বলেই তা থেকে কিছুটা আলো বের হয়। কিন্তু আলো পেতে গিয়ে বিদ্যুৎশক্তির বড় অংশই তাপ হয়ে নষ্ট হয়। জ্বলন্ত বাল্ব ছুঁলেই বোঝা যায় সেটি কত গরম (হাত পুড়ে যেতে পারে, তাই ছুঁয়ে দেখো না)। প্রতি সেকেন্ডে এই তাপ তৈরি হয় $I^2R$ বা $\dfrac{V^2}{R}$ হিসেবে। এই অপচয়ের জন্যই এমন বাল্বের ব্যবহার ধীরে ধীরে কমে আসছে।

::: fig চিত্র: ফিলামেন্ট বাল্বে শক্তির রূপান্তর — অল্প একটু আলো, বেশিরভাগ তাপ (তিরের প্রস্থ কেবল ধারণা দেওয়ার জন্য)
<svg viewBox="0 0 520 260" width="470" class="anim">
<path d="M20 106 H130 V92 L164 131 L130 170 V156 H20 Z" class="fillY sN s1"/>
<text x="78" y="137" class="bn s1" text-anchor="middle">বিদ্যুৎশক্তি</text>
<circle cx="230" cy="112" r="56" class="fillY s2" style="stroke:#c79a1e"/>
<path d="M208 160 V186 H252 V160 Z" class="fillW nostroke s2"/>
<path d="M207 163 V188 H253 V163" class="s2" style="stroke:#c79a1e"/>
<rect x="207" y="188" width="46" height="30" rx="3" class="fillGray s2"/>
<line x1="207" y1="198" x2="253" y2="198" class="thin s2"/>
<line x1="207" y1="208" x2="253" y2="208" class="thin s2"/>
<path d="M219 218 h22 l-5 9 h-12 z" class="fillN s2"/>
<line x1="222" y1="188" x2="212" y2="112" class="s2"/>
<line x1="238" y1="188" x2="248" y2="112" class="s2"/>
<path d="M212 112 l5 -10 l6 14 l6 -14 l6 14 l6 -14 l7 10" class="thick sR s2"/>
<line x1="230" y1="100" x2="230" y2="34" class="lead s2"/>
<text x="230" y="26" class="bn s2" text-anchor="middle">উত্তপ্ত ফিলামেন্ট</text>
<path d="M300 70 H372 V62 L388 75 L372 88 V80 H300 Z" class="fillGold s3"/>
<text x="398" y="80" class="bn s3">সামান্য আলো</text>
<path d="M300 116 H360 V100 L398 151 L360 202 V186 H300 Z" class="fillRed s4"/>
<text x="406" y="148" class="bn b s4">বেশিরভাগ</text>
<text x="406" y="168" class="bn b s4">তাপ (অপচয়)</text>
</svg>
:::

### যন্ত্রে শক্তি খরচ ও বিদ্যুৎ মিটার

বৈদ্যুতিক শক্তি কেবল রোধ গরম করতেই যায় না। ফ্যান, ফ্রিজ, টেলিভিশন, কম্পিউটার, চার্জার — প্রতিটি যন্ত্র আলাদা কাজে এই শক্তি ব্যবহার করে। তবে প্রতি সেকেন্ডে মোট কতটা বৈদ্যুতিক শক্তি খরচ হচ্ছে, তা যেকোনো যন্ত্রের জন্যই $VI$ থেকে পাওয়া যায়।

::: compare কোন সূত্র কোথায় খাটে
| বিষয় | $P=VI$ | $P=I^2R$ বা $\dfrac{V^2}{R}$ |
|---|---|---|
| কী মাপে | যন্ত্রের মোট বৈদ্যুতিক ক্ষমতা | রোধে প্রতি সেকেন্ডে উৎপন্ন তাপ |
| কোথায় খাটে | যেকোনো যন্ত্রে | রোধে, যেখানে $V=RI$ চলে |
| শক্তি কোথায় যায় | ঘূর্ণন, ছবি, শব্দ, আলো, তাপ ইত্যাদি | রোধটিকে উত্তপ্ত করে, অর্থাৎ তাপে |
| উৎস | কাজ ও ক্ষমতার সংজ্ঞা | $P=VI$ ও ও'মের সূত্র মিলিয়ে |
| উদাহরণ | ফ্যান, ফ্রিজ, টেলিভিশন | ফিলামেন্ট, সরবরাহ লাইনের তার |
:::

প্রতিটি বাসায় একটি **বিদ্যুৎ মিটার** থাকে। সেটি সারাক্ষণ বিভব $V$ ও প্রবাহ $I$ মাপে, তা থেকে ক্ষমতা $P=VI$ জানে, আর সময়ের সঙ্গে গুণ করে মোট ব্যবহৃত শক্তি জমা করতে থাকে।

::: fig চিত্র: সরবরাহ লাইন থেকে মিটার হয়ে যন্ত্রে — মিটার $V$, $I$ ও সময় থেকে মোট শক্তি বের করে
<svg viewBox="0 0 540 270" width="500" class="anim">
<line x1="50" y1="40" x2="50" y2="230" class="sN" style="stroke-width:7"/>
<line x1="24" y1="60" x2="76" y2="60" class="sN" style="stroke-width:5"/>
<text x="50" y="250" class="bn" text-anchor="middle">সরবরাহ লাইন</text>
<path d="M72 60 Q110 120 160 125" class="thick sB arrow s1"/>
<rect x="162" y="66" width="130" height="130" rx="10" class="fillA sA s2"/>
<text x="227" y="88" class="bn b s2" text-anchor="middle">বিদ্যুৎ মিটার</text>
<rect x="178" y="98" width="98" height="28" rx="4" class="fillW s2"/>
<text x="227" y="118" class="num s2" text-anchor="middle">0 1 2 5 . 4</text>
<text x="227" y="145" class="num small s2" text-anchor="middle">kWh</text>
<text x="227" y="164" class="num s2" text-anchor="middle">P = VI</text>
<text x="227" y="184" class="bn small s2" text-anchor="middle">শক্তি = P × সময়</text>
<path d="M292 131 H340 V38 H378" class="sB arrow s3"/>
<path d="M340 100 H378" class="sB arrow s3"/>
<path d="M340 131 V164 H378" class="sB arrow s3"/>
<path d="M340 164 V230 H378" class="sB arrow s3"/>
<g class="s4">
<circle cx="408" cy="38" r="5" class="fillGray"/>
<ellipse cx="393" cy="38" rx="10" ry="5" class="fillA"/><ellipse cx="423" cy="38" rx="10" ry="5" class="fillA"/>
<ellipse cx="408" cy="24" rx="5" ry="9" class="fillA"/><ellipse cx="408" cy="52" rx="5" ry="9" class="fillA"/>
<text x="446" y="43" class="bn">ফ্যান: ঘোরা</text>
<rect x="386" y="84" width="44" height="30" rx="3" class="fillD"/><line x1="398" y1="120" x2="418" y2="120"/><line x1="408" y1="114" x2="408" y2="120"/>
<text x="446" y="98" class="bn">টেলিভিশন:</text><text x="446" y="116" class="bn">ছবি ও শব্দ</text>
<rect x="394" y="142" width="28" height="46" rx="3" class="fillC"/><line x1="394" y1="158" x2="422" y2="158"/><line x1="417" y1="147" x2="417" y2="154"/><line x1="417" y1="163" x2="417" y2="174"/>
<text x="446" y="170" class="bn">ফ্রিজ: শীতল রাখা</text>
<circle cx="408" cy="226" r="13" class="fillY"/><rect x="402" y="238" width="12" height="9" class="fillGray"/>
<text x="446" y="235" class="bn">বাতি: আলো</text>
</g>
</svg>
:::

### কিলোওয়াট-ঘণ্টা ও বিদ্যুৎ বিল

জুল খুব ছোট একক। একটি বাসার এক মাসের শক্তি জুলে লিখলে কোটি কোটি হয়ে যায়। তাই বিলের জন্য বড় একটি একক ব্যবহার করা হয়।

::: formula কিলোওয়াট-ঘণ্টা (kilowatt-hour, kWh)
$1\,\mathrm{kW}$ বা $1000\,\mathrm{W}$ ক্ষমতার যন্ত্র $1$ ঘণ্টা চললে যতটা বৈদ্যুতিক শক্তি খরচ হয়, তাকে $1$ কিলোওয়াট-ঘণ্টা বলে। এরই আরেক নাম **বোর্ড অব ট্রেড (BOT) ইউনিট**, সংক্ষেপে **ইউনিট**।

$$\text{ব্যয়িত শক্তি} = \frac{P \times t}{1000}\ \text{ইউনিট}$$

এখানে $P$ ওয়াটে এবং $t$ **ঘণ্টায়**।
:::

$1$ ইউনিটে কত জুল? $1\,\mathrm{kWh}$ মানে $1000\,\mathrm{W}$ ক্ষমতা $3600\,\mathrm{s}$ ধরে:

$$1\,\mathrm{kWh} = 1000\,\mathrm{W}\times 3600\,\mathrm{s} = 3.6\times10^{6}\,\mathrm{J}$$

::: cards $1$ ইউনিটে কী চলে?
- **$1000\,\mathrm{W}$ ইস্ত্রি**
  $1$ ঘণ্টা
- **$100\,\mathrm{W}$ বাল্ব**
  $10$ ঘণ্টা
- **$50\,\mathrm{W}$ পাখা**
  $20$ ঘণ্টা
- **$10\,\mathrm{W}$ বাতি**
  $100$ ঘণ্টা
:::

::: steps বিদ্যুৎ বিল হিসাবের ধাপ
1. **ক্ষমতা নাও:** যন্ত্রের গায়ে লেখা $P$ (ওয়াটে)। একাধিক হলে সংখ্যা দিয়ে গুণ করো।
2. **মোট ঘণ্টা বের করো:** দৈনিক ঘণ্টা $\times$ দিন।
3. **ইউনিট বের করো:** $\dfrac{P\times t}{1000}$।
4. **দাম দিয়ে গুণ করো:** ইউনিট $\times$ প্রতি ইউনিটের মূল্য।
:::

::: compare ক্ষমতা বনাম ব্যয়িত শক্তি
| বৈশিষ্ট্য | ক্ষমতা | ব্যয়িত শক্তি |
|---|---|---|
| কী বোঝায় | কত **দ্রুত** শক্তি খরচ হচ্ছে | মোট **কতটা** শক্তি খরচ হলো |
| সূত্র | $P=VI$ | $W=Pt$ |
| SI একক | ওয়াট ($\mathrm W$) | জুল ($\mathrm J$) |
| প্রচলিত বড় একক | কিলোওয়াট ($\mathrm{kW}$) | কিলোওয়াট-ঘণ্টা ($\mathrm{kWh}$) |
| সময় বাড়লে | বদলায় না | বাড়তে থাকে |
| কোথায় দেখো | যন্ত্রের গায়ে | মিটারে ও বিলে |
:::

::: warn "kWh" কিন্তু "kW প্রতি ঘণ্টা" নয়
কিলোওয়াট-ঘণ্টা মানে কিলোওয়াট **গুণ** ঘণ্টা। এটি **শক্তির** একক, ক্ষমতার নয়। আর ইউনিটের সূত্রে সময় সেকেন্ডে বা মিনিটে বসালে উত্তর ভুল হবে।
:::
