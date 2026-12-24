### বিদ্যুৎ সরবরাহ (Electrical Supply)

বিদ্যুৎকেন্দ্র থাকে এক জায়গায়, ব্যবহার হয় দেশের সব জায়গায়। মাঝের লম্বা পথে বিদ্যুৎ যায় তারের ভেতর দিয়ে। তারের রোধ কম হলেও একেবারে শূন্য নয়, তাই পথে তার গরম হয়ে প্রতি সেকেন্ডে $I^2R$ শক্তি নষ্ট হয়। এই অপচয় কমাতেই বিদ্যুৎ পাঠানো হয় **অনেক উচ্চ ভোল্টেজে**।

::: concept কম গাড়িতে একই মাল
$100$ বস্তা চাল পাঠাতে হবে। প্রতি ভ্যানে $1$ বস্তা নিলে রাস্তায় $100$টি ভ্যান নামবে। প্রতি ট্রাকে $10$ বস্তা নিলে লাগবে মাত্র $10$টি ট্রাক, রাস্তায় ভিড়ও কমবে।

এখানে "প্রতি গাড়িতে কত মাল" হলো ভোল্টেজ $V$, "কতটি গাড়ি" হলো কারেন্ট $I$, আর মোট মাল হলো ক্ষমতা $VI$। ভোল্টেজ $10$ গুণ করলে $\dfrac1{10}$ কারেন্টেই একই ক্ষমতা পৌঁছে যায়।
:::

::: steps ভোল্টেজ $10$ গুণ করলে অপচয় $\dfrac{1}{100}$ হয় কেন
1. **ক্ষমতা একই রাখো:** পাঠাতে হবে $P=VI$।
2. **ভোল্টেজ বাড়াও:** $V$ থেকে $10V$।
3. **কারেন্ট কমে:** $P=(10V)\times\dfrac{I}{10}$, অর্থাৎ $\dfrac{I}{10}$ কারেন্টই যথেষ্ট।
4. **তার একই:** লাইনের রোধ $R$ দুবারই সমান।
5. **নতুন অপচয়:** $\left(\dfrac{I}{10}\right)^2R=\dfrac{I^2R}{100}$, আগের $100$ ভাগের $1$ ভাগ।
:::

::: fig চিত্র: একই ক্ষমতা দুই ভোল্টেজে পাঠালে — প্রতিটি জোড়ার দণ্ড নিজের স্কেলে সঠিক অনুপাতে আঁকা
<svg viewBox="0 0 540 290" width="500" class="anim">
<line x1="30" y1="220" x2="510" y2="220" class="thick"/>
<text x="100" y="24" class="bn b" text-anchor="middle">ভোল্টেজ</text>
<text x="270" y="24" class="bn b" text-anchor="middle">কারেন্ট</text>
<text x="440" y="24" class="bn b" text-anchor="middle">তারে তাপের অপচয়</text>
<rect x="56" y="205" width="36" height="15" class="fillB sB s1"/>
<text x="74" y="197" class="num s1" text-anchor="middle">V</text>
<rect x="226" y="70" width="36" height="150" class="fillB sB s1"/>
<text x="244" y="62" class="num s1" text-anchor="middle">I</text>
<rect x="396" y="70" width="36" height="150" class="fillB sB s2"/>
<text x="414" y="62" class="num s2" text-anchor="middle">I²R</text>
<rect x="110" y="70" width="36" height="150" class="fillC sC s3"/>
<text x="128" y="62" class="num s3" text-anchor="middle">10V</text>
<rect x="280" y="205" width="36" height="15" class="fillC sC s4"/>
<text x="298" y="197" class="num s4" text-anchor="middle">I/10</text>
<rect x="450" y="218.5" width="36" height="1.5" class="fillC sC s5"/>
<text x="468" y="208" class="num s5" text-anchor="middle">I²R/100</text>
<text x="100" y="242" class="bn small" text-anchor="middle">10 গুণ করা হলো</text>
<text x="270" y="242" class="bn small" text-anchor="middle">10 ভাগের 1 ভাগ</text>
<text x="440" y="242" class="bn small" text-anchor="middle">100 ভাগের 1 ভাগ</text>
<rect x="120" y="262" width="16" height="14" class="fillB sB"/><text x="144" y="274" class="bn">কম ভোল্টেজে</text>
<rect x="290" y="262" width="16" height="14" class="fillC sC"/><text x="314" y="274" class="bn">উচ্চ ভোল্টেজে</text>
</svg>
:::

::: example বাড়তি উদাহরণ ৪: সংখ্যায় মিলিয়ে দেখা
$110\,\mathrm{kW}$ ক্ষমতা এমন একটি লাইনে পাঠাতে হবে, যার তারের মোট রোধ $1\,\Omega$। লাইনের ভোল্টেজ (ক) $1100\,\mathrm{V}$ এবং (খ) $11000\,\mathrm{V}$ হলে তারে প্রতি সেকেন্ডে কত শক্তি অপচয় হবে?

::: sol
**দেওয়া আছে:** $P=110\,\mathrm{kW}=110000\,\mathrm{W}$, $R=1\,\Omega$

**সূত্র:** কারেন্ট $I=\dfrac{P}{V}$, অপচয় $=I^2R$

**(ক)** $V=1100\,\mathrm{V}$ হলে

$$\begin{aligned}
I &= \frac{110000}{1100}\,\mathrm{A} = 100\,\mathrm{A} \\
I^2R &= (100)^2\times1\,\mathrm{W} = 10000\,\mathrm{W}
\end{aligned}$$

**(খ)** $V=11000\,\mathrm{V}$ হলে

$$\begin{aligned}
I &= \frac{110000}{11000}\,\mathrm{A} = 10\,\mathrm{A} \\
I^2R &= (10)^2\times1\,\mathrm{W} = 100\,\mathrm{W}
\end{aligned}$$

**উত্তর:** প্রতি সেকেন্ডে অপচয় (ক) $10000\,\mathrm{J}$, অর্থাৎ $10000\,\mathrm{W}$; (খ) $100\,\mathrm{J}$, অর্থাৎ $100\,\mathrm{W}$। ভোল্টেজ $10$ গুণ, অপচয় $100$ ভাগের $1$ ভাগ।
:::
:::

#### $\dfrac{V^2}{R}$ দিয়ে হিসাব করলে অপচয় $100$ গুণ বাড়ে না কেন?

তাপের অপচয় $\dfrac{V^2}{R}$ হিসেবেও লেখা যায়। তাহলে ভোল্টেজ $10$ গুণ করলে অপচয় $100$ গুণ **বাড়ার** কথা নয় কি? এখানে ফাঁদটা হলো একই অক্ষর $V$ দিয়ে দুটি আলাদা জিনিস বোঝানো।

::: compare দুই রকম "$V$"
| বিষয় | লাইনের বিভব | তারের দুই প্রান্তের বিভব পার্থক্য |
|---|---|---|
| কী | তারটি কত উঁচু বিভবে আছে | তারের শুরু ও শেষের বিভবের বিয়োগফল |
| মান | অনেক বেশি | খুব সামান্য; দুই প্রান্ত প্রায় সমান |
| কোথায় বসে | $P=VI$ (পাঠানো ক্ষমতা) | $\dfrac{V^2}{R}$ (তারে অপচয়) |
| বাড়তি উদাহরণ ৪(খ)-তে | $11000\,\mathrm{V}$ | $IR=10\times1=10\,\mathrm{V}$ |
| একই ক্ষমতা $10$ গুণ ভোল্টেজে পাঠালে | $10$ গুণ হয় | $10$ ভাগের $1$ ভাগ হয়, কারণ এটি $IR$ আর $I$ কমেছে |
:::

::: fig চিত্র: বাড়তি উদাহরণ ৪(খ)-এর লাইন — মাটির সাপেক্ষে বিভব বিশাল, কিন্তু তারের দুই প্রান্তের পার্থক্য মাত্র $10\,\mathrm V$
<svg viewBox="0 0 540 290" width="500" class="anim">
<rect x="40" y="235" width="460" height="12" class="fillN nostroke"/>
<line x1="40" y1="235" x2="500" y2="235" class="sN"/>
<text x="270" y="268" class="bn" text-anchor="middle">মাটি (বিভব 0 V)</text>
<line x1="110" y1="235" x2="110" y2="92" class="sN" style="stroke-width:6"/>
<line x1="430" y1="235" x2="430" y2="92" class="sN" style="stroke-width:6"/>
<line x1="110" y1="90" x2="430" y2="90" class="sB" style="stroke-width:4"/>
<circle cx="110" cy="90" r="6" class="fillRed"/>
<circle cx="430" cy="90" r="6" class="fillRed"/>
<line x1="230" y1="78" x2="310" y2="78" class="arrow sB s1"/>
<text x="270" y="112" class="bn s1" text-anchor="middle">I = 10 A, তারের R = 1 Ω</text>
<text x="100" y="76" class="num b tB s2" text-anchor="middle">11000 V</text>
<text x="440" y="76" class="num b tB s2" text-anchor="middle">10990 V</text>
<line x1="160" y1="228" x2="160" y2="97" class="arrow2 sA s3"/>
<text x="172" y="152" class="bn tA s3">লাইনের বিভব</text>
<text x="172" y="172" class="bn tA s3">11000 V (বিশাল)</text>
<path d="M110 58 V44 H430 V58" class="sR s4"/>
<text x="270" y="34" class="bn s4" text-anchor="middle" style="fill:#b54848">দুই প্রান্তের পার্থক্য = 11000 − 10990 = 10 V (সামান্য)</text>
<rect x="288" y="138" width="134" height="66" rx="8" class="fillC sC s5"/>
<text x="355" y="158" class="bn s5" text-anchor="middle">তারে অপচয়</text>
<text x="355" y="177" class="num small s5" text-anchor="middle">V²/R = 10²/1 = 100 W</text>
<text x="355" y="195" class="num small s5" text-anchor="middle">I²R = 10²×1 = 100 W</text>
</svg>
:::

ছবির হিসাব মেলাও: ঠিক $V$ (দুই প্রান্তের পার্থক্য $10\,\mathrm V$) বসালে $\dfrac{V^2}{R}=\dfrac{10^2}{1}=100\,\mathrm W$, আর $I^2R=10^2\times1=100\,\mathrm W$। দুটি সূত্র একই উত্তর দেয়।

::: warn পরীক্ষায় ভুল এড়াও
তারের অপচয় বের করতে $\dfrac{V^2}{R}$-এ কখনো **লাইনের ভোল্টেজ** বসিয়ো না। নিরাপদ পথ: আগে $I=\dfrac PV$ বের করো, তারপর $I^2R$ হিসাব করো।
:::

### তড়িতের সিস্টেম লস (Electric System Loss)

দেশের নানা জায়গার বিদ্যুৎকেন্দ্র বা পাওয়ার প্লান্টে বিদ্যুৎ তৈরি হয়। সেখান থেকে বিদ্যুৎ প্রথমে যায় বিভিন্ন এলাকার **সাবস্টেশনে** (বিদ্যুৎ উপকেন্দ্র), তারপর বিতরণব্যবস্থার মাধ্যমে গ্রাহকের কাছে।

::: fig চিত্র: বিদ্যুৎকেন্দ্র থেকে বাসা — নিচের রেখায় পথের কোথায় ভোল্টেজ কেমন (ধারণামূলক, স্কেলে নয়)
<svg viewBox="0 0 660 330" width="520" class="anim">
<g class="s1">
<rect x="18" y="90" width="76" height="60" class="fillGray"/>
<path d="M62 90 L66 40 H82 L86 90 Z" class="fillN"/>
<path d="M72 34 q-8 -10 2 -16 q10 -4 14 -12" class="thin"/>
<rect x="28" y="104" width="13" height="13" class="fillY"/><rect x="50" y="104" width="13" height="13" class="fillY"/>
<rect x="28" y="126" width="13" height="13" class="fillY"/><rect x="50" y="126" width="13" height="13" class="fillY"/>
<text x="58" y="176" class="bn" text-anchor="middle">বিদ্যুৎকেন্দ্র</text>
</g>
<line x1="94" y1="120" x2="136" y2="120" class="arrow sB s2"/>
<g class="s2">
<rect x="138" y="84" width="76" height="66" rx="6" class="fillB sB"/>
<line x1="173" y1="92" x2="173" y2="142"/><line x1="179" y1="92" x2="179" y2="142"/>
<path d="M164 104 a6 6 0 0 0 0 12 a6 6 0 0 0 0 12" class="sA thick"/>
<path d="M188 93 a6 6 0 0 1 0 12 a6 6 0 0 1 0 12 a6 6 0 0 1 0 12 a6 6 0 0 1 0 12" class="sR thick"/>
<text x="176" y="176" class="bn" text-anchor="middle">স্টেপ আপ</text>
<text x="176" y="196" class="bn" text-anchor="middle">ট্রান্সফর্মার</text>
</g>
<g class="s3">
<path d="M270 150 L284 40 L298 150 M274 118 L296 134 M294 118 L272 134 M279 78 L291 92 M289 78 L277 92"/>
<line x1="262" y1="58" x2="306" y2="58" class="thick"/>
<path d="M356 150 L370 40 L384 150 M360 118 L382 134 M380 118 L358 134 M365 78 L377 92 M375 78 L363 92"/>
<line x1="348" y1="58" x2="392" y2="58" class="thick"/>
<path d="M214 100 Q244 88 264 60" class="sB thick"/>
<path d="M264 60 Q306 84 350 60" class="sB thick"/>
<path d="M304 60 Q347 84 390 60" class="sB thick"/>
<path d="M390 60 Q410 90 436 100" class="sB thick"/>
<text x="327" y="176" class="bn" text-anchor="middle">উচ্চ ভোল্টেজ লাইন</text>
<text x="327" y="196" class="bn" text-anchor="middle">(জাতীয় গ্রিড)</text>
</g>
<g class="s4">
<rect x="438" y="84" width="76" height="66" rx="6" class="fillA sA"/>
<line x1="473" y1="92" x2="473" y2="142"/><line x1="479" y1="92" x2="479" y2="142"/>
<path d="M464 93 a6 6 0 0 0 0 12 a6 6 0 0 0 0 12 a6 6 0 0 0 0 12 a6 6 0 0 0 0 12" class="sR thick"/>
<path d="M488 104 a6 6 0 0 1 0 12 a6 6 0 0 1 0 12" class="sA thick"/>
<text x="476" y="176" class="bn" text-anchor="middle">সাবস্টেশন:</text>
<text x="476" y="196" class="bn" text-anchor="middle">স্টেপ ডাউন</text>
</g>
<line x1="514" y1="120" x2="560" y2="120" class="arrow sB s5"/>
<g class="s5">
<rect x="566" y="100" width="66" height="50" class="fillC"/>
<path d="M556 100 L599 66 L642 100 Z" class="fillR"/>
<rect x="592" y="120" width="16" height="30" class="fillN"/>
<rect x="573" y="112" width="13" height="13" class="fillY"/><rect x="614" y="112" width="13" height="13" class="fillY"/>
<text x="599" y="176" class="bn" text-anchor="middle">গ্রাহকের বাসা</text>
</g>
<text x="20" y="232" class="bn b s6">ভোল্টেজ</text>
<path d="M20 290 H176 V246 H476 V300 H640" class="thick sD s6"/>
<text x="98" y="314" class="bn s6" text-anchor="middle">কম</text>
<text x="327" y="268" class="bn b s6" text-anchor="middle" style="fill:#b54848">অনেক উচ্চ: কারেন্ট কম, অপচয় কম</text>
<text x="558" y="324" class="bn s6" text-anchor="middle">ব্যবহারযোগ্য নিম্ন</text>
</svg>
:::

::: cards পথের প্রতিটি অংশের কাজ
- **বিদ্যুৎকেন্দ্র (power plant)**
  বিদ্যুৎশক্তি উৎপাদন করে।
- **স্টেপ আপ ট্রান্সফর্মার (step up transformer)**
  উৎপাদিত বিদ্যুতের ভোল্টেজ বাড়িয়ে উচ্চ ভোল্টেজ করে।
- **উচ্চ ভোল্টেজ লাইন**
  কম কারেন্টে, কম অপচয়ে দূরে বিদ্যুৎ নেয়।
- **সাবস্টেশন (substation)**
  এলাকার জন্য বিদ্যুৎ নিয়ে গ্রাহকদের মাঝে বিতরণ করে।
- **স্টেপ ডাউন ট্রান্সফর্মার (step down transformer)**
  বিতরণের আগে ভোল্টেজ কমিয়ে ব্যবহারযোগ্য করে।
- **গ্রাহক**
  নিম্ন ভোল্টেজের বিদ্যুৎ যন্ত্রে ব্যবহার করে।
:::

::: formula সিস্টেম লস (system loss)
বিদ্যুৎ এক জায়গা থেকে অন্য জায়গায় পাঠানো ও বিতরণের সময় পরিবাহী তারের রোধের কারণে যে বিদ্যুৎশক্তি তাপ হয়ে ক্ষয় হয়, তাকে সিস্টেম লস বলে।

$$\text{প্রতি সেকেন্ডে লস} = I^2R$$

এখানে $I$ = তারের প্রবাহ ($\mathrm A$), $R$ = তারের রোধ ($\Omega$), লস ওয়াটে ($\mathrm W$)।
:::

::: fig চিত্র: পথে পথে শক্তির লস — তার থেকে তাপ বেরিয়ে যাওয়ায় গ্রাহক উৎপাদনের চেয়ে কম পায় (প্রস্থ কেবল ধারণা দেওয়ার জন্য)
<svg viewBox="0 0 560 230" width="500" class="anim">
<rect x="16" y="66" width="94" height="84" rx="8" class="fillY sN s1"/>
<text x="63" y="104" class="bn b s1" text-anchor="middle">উৎপাদিত</text>
<text x="63" y="124" class="bn b s1" text-anchor="middle">শক্তি</text>
<path d="M112 70 H236 V80 H112 Z M112 80 H236 V146 H112 Z" class="fillB nostroke s2"/>
<path d="M112 70 H236 M112 146 H236" class="sB s2"/>
<text x="174" y="112" class="bn s2" text-anchor="middle">সঞ্চালন লাইন</text>
<path d="M150 66 q-7 -9 0 -18 t0 -18" class="sR arrow s3"/>
<path d="M174 66 q-7 -9 0 -18 t0 -18" class="sR arrow s3"/>
<path d="M198 66 q-7 -9 0 -18 t0 -18" class="sR arrow s3"/>
<text x="174" y="20" class="bn s3" text-anchor="middle" style="fill:#b54848">তাপ (লস)</text>
<rect x="238" y="74" width="94" height="68" rx="8" class="fillA sA s4"/>
<text x="285" y="113" class="bn b s4" text-anchor="middle">সাবস্টেশন</text>
<path d="M334 80 H446 V136 H334 Z" class="fillB nostroke s5"/>
<path d="M334 80 H446 M334 136 H446" class="sB s5"/>
<text x="390" y="112" class="bn s5" text-anchor="middle">বিতরণ লাইন</text>
<path d="M366 76 q-7 -9 0 -18 t0 -18" class="sR arrow s6"/>
<path d="M390 76 q-7 -9 0 -18 t0 -18" class="sR arrow s6"/>
<path d="M414 76 q-7 -9 0 -18 t0 -18" class="sR arrow s6"/>
<text x="390" y="30" class="bn s6" text-anchor="middle" style="fill:#b54848">তাপ (লস)</text>
<rect x="448" y="84" width="96" height="48" rx="8" class="fillC sC s7"/>
<text x="496" y="113" class="bn b s7" text-anchor="middle">গ্রাহক পায়</text>
<rect x="80" y="176" width="400" height="38" rx="8" class="fillR sR s8"/>
<text x="280" y="200" class="bn s8" text-anchor="middle">উৎপাদিত শক্তি = গ্রাহকের পাওয়া শক্তি + সিস্টেম লস</text>
</svg>
:::

::: compare স্টেপ আপ বনাম স্টেপ ডাউন ট্রান্সফর্মার
| বিষয় | স্টেপ আপ | স্টেপ ডাউন |
|---|---|---|
| ভোল্টেজ | বাড়ায় | কমায় |
| একই ক্ষমতায় কারেন্ট | কমে | বাড়ে |
| কোথায় থাকে | বিদ্যুৎকেন্দ্রের দিকে, পাঠানোর আগে | গ্রাহকের দিকে, বিতরণের আগে |
| উদ্দেশ্য | লাইনে তাপের অপচয় কমানো | ভোল্টেজ ব্যবহারযোগ্য করা |
| পরের গন্তব্য | উচ্চ ভোল্টেজ লাইন | বাসা, স্কুল, দোকান |
:::
