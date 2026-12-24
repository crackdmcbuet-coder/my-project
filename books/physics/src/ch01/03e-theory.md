### মাত্রা (Dimension)

::: concept রাশির "রেসিপি"
শরবতের রেসিপিতে লেখা থাকে কোন উপকরণ কতটুকু লাগবে। মাত্রাও তেমনি একটি রাশির রেসিপি: কোন মৌলিক রাশি **কত ঘাতে** মিলে রাশিটি তৈরি হয়েছে। বেগের রেসিপি: দৈর্ঘ্য এক বার গুণ, সময় এক বার ভাগ।
:::

::: formula মাত্রা (Dimension)
একটি রাশিতে বিভিন্ন মৌলিক রাশি যে **সূচকে (পাওয়ারে)** থাকে, তাকে রাশিটির **মাত্রা** বলে।

- দৈর্ঘ্যের মাত্রা $L$, ভরের মাত্রা $M$, সময়ের মাত্রা $T$
- মাত্রা বোঝাতে রাশিকে **তৃতীয় বন্ধনীর** (square bracket) ভেতরে লেখা হয়: বল $F$ হলে $[F] = MLT^{-2}$
:::

::: fig চিত্র: মাত্রার গঠন। প্রতি ধাপে একটি করে মৌলিক রাশি যোগ হয়ে শেষে বলের মাত্রা $MLT^{-2}$
<svg viewBox="0 0 520 152" width="520" class="anim">
<rect x="6" y="70" width="88" height="70" rx="8" class="fillA sA s1"/>
<text x="50" y="94" class="bn b s1" text-anchor="middle">দূরত্ব</text>
<text x="50" y="124" class="lbl s1" text-anchor="middle" style="font-size:19px">L</text>
<rect x="86" y="8" width="57" height="28" rx="8" class="fillD sD s2"/>
<text x="114" y="27" class="bn s2" text-anchor="middle">সময় <tspan class="lbl">T</tspan></text>
<line x1="114" y1="36" x2="114" y2="92" class="lead s2"/>
<line x1="95" y1="104" x2="144" y2="104" class="arrow s2"/>
<circle cx="114" cy="104" r="10" class="fillW sD s2"/>
<text x="114" y="109.5" class="num b tD s2" text-anchor="middle">÷</text>
<rect x="145" y="70" width="88" height="70" rx="8" class="fillC sC s3"/>
<text x="189" y="94" class="bn b s3" text-anchor="middle">বেগ</text>
<text x="189" y="124" class="lbl s3" text-anchor="middle" style="font-size:19px">LT<tspan dy="-5" font-size="13">−1</tspan></text>
<rect x="225" y="8" width="57" height="28" rx="8" class="fillD sD s4"/>
<text x="253" y="27" class="bn s4" text-anchor="middle">সময় <tspan class="lbl">T</tspan></text>
<line x1="253" y1="36" x2="253" y2="92" class="lead s4"/>
<line x1="234" y1="104" x2="283" y2="104" class="arrow s4"/>
<circle cx="253" cy="104" r="10" class="fillW sD s4"/>
<text x="253" y="109.5" class="num b tD s4" text-anchor="middle">÷</text>
<rect x="284" y="70" width="88" height="70" rx="8" class="fillY sN s5"/>
<text x="328" y="94" class="bn b s5" text-anchor="middle">ত্বরণ</text>
<text x="328" y="124" class="lbl s5" text-anchor="middle" style="font-size:19px">LT<tspan dy="-5" font-size="13">−2</tspan></text>
<rect x="364" y="8" width="57" height="28" rx="8" class="fillD sD s6"/>
<text x="392" y="27" class="bn s6" text-anchor="middle">ভর <tspan class="lbl">M</tspan></text>
<line x1="392" y1="36" x2="392" y2="92" class="lead s6"/>
<line x1="373" y1="104" x2="422" y2="104" class="arrow s6"/>
<circle cx="392" cy="104" r="10" class="fillW sD s6"/>
<text x="392" y="109.5" class="num b tD s6" text-anchor="middle">×</text>
<rect x="423" y="70" width="88" height="70" rx="8" class="fillR sR s7"/>
<text x="467" y="94" class="bn b s7" text-anchor="middle">বল</text>
<text x="467" y="124" class="lbl s7" text-anchor="middle" style="font-size:19px">MLT<tspan dy="-5" font-size="13">−2</tspan></text>
</svg>
:::

**ধাপে ধাপে বের করা**

বেগ হলো সময়ের সঙ্গে অবস্থানের পরিবর্তনের হার:

$$\text{বেগের মাত্রা} = \left[\frac{\text{দূরত্ব}}{\text{সময়}}\right] = \frac{L}{T} = LT^{-1}$$

ত্বরণ হলো সময়ের সঙ্গে বেগের পরিবর্তনের হার:

$$\text{ত্বরণের মাত্রা} = \left[\frac{\text{বেগ}}{\text{সময়}}\right] = \left[\frac{\text{দূরত্ব}}{\text{সময়}^2}\right] = \frac{L}{T^2} = LT^{-2}$$

বল হলো ভর ও ত্বরণের গুণফল:

$$[F] = [\text{ভর}]\times[\text{ত্বরণ}] = M\times LT^{-2} = MLT^{-2}$$

::: example বাড়তি উদাহরণ ৮: আরও কয়েকটি রাশির মাত্রা
ক্ষেত্রফল, আয়তন, ঘনত্ব, চাপ ও কাজের মাত্রা বের করো।

::: sol
| রাশি | সূত্র | মাত্রা | SI একক |
|---|---|---|---|
| ক্ষেত্রফল | দৈর্ঘ্য $\times$ প্রস্থ | $L\times L = L^2$ | $\mathrm{m^2}$ |
| আয়তন | দৈর্ঘ্য $\times$ প্রস্থ $\times$ উচ্চতা | $L^3$ | $\mathrm{m^3}$ |
| ঘনত্ব | ভর $\div$ আয়তন | $\dfrac{M}{L^3} = ML^{-3}$ | $\mathrm{kg\,m^{-3}}$ |
| চাপ | বল $\div$ ক্ষেত্রফল | $\dfrac{MLT^{-2}}{L^2} = ML^{-1}T^{-2}$ | $\mathrm{Pa}$ |
| কাজ | বল $\times$ দূরত্ব | $MLT^{-2}\times L = ML^2T^{-2}$ | $\mathrm{J}$ |

মাত্রা আর একক একই ছাঁচের: $L\to\mathrm{m}$, $M\to\mathrm{kg}$, $T\to\mathrm{s}$ বসালেই মাত্রা থেকে SI একক পাওয়া যায়।
:::
:::

::: example বাড়তি উদাহরণ ৯: মাত্রা দিয়ে সমীকরণ যাচাই
$s = ut + \dfrac12at^2$ সমীকরণটি মাত্রার দিক থেকে ঠিক আছে কি? এখানে $s$ দূরত্ব, $u$ আদি বেগ, $a$ ত্বরণ, $t$ সময়।

::: sol
কেবল একই মাত্রার রাশিই যোগ করা বা সমান করা যায়। তাই তিনটি পদের মাত্রা আলাদা করে দেখি:

$$\begin{aligned}
[s] &= L \\
[ut] &= LT^{-1}\times T = L \\
\left[\tfrac12at^2\right] &= LT^{-2}\times T^2 = L
\end{aligned}$$

$\dfrac12$ একটি বিশুদ্ধ সংখ্যা, এর কোনো মাত্রা নেই। তিনটি পদেরই মাত্রা $L$।

**উত্তর:** সমীকরণটি মাত্রার দিক থেকে ঠিক।
:::
:::

::: compare একক বনাম মাত্রা
| বৈশিষ্ট্য | একক | মাত্রা |
|---|---|---|
| কী বলে | রাশি কোন মাপকাঠিতে মাপা হলো | রাশি কোন মৌলিক রাশি দিয়ে গড়া |
| বেগের বেলায় | $\mathrm{m\,s^{-1}}$, $\mathrm{km\,h^{-1}}$ | $LT^{-1}$ |
| বদলায় কি | হ্যাঁ, একই রাশির নানা একক হতে পারে | না, একক বদলালেও মাত্রা একই |
| লেখার ধরন | সোজা অক্ষরে: $\mathrm{m, kg, s}$ | বাঁকা বড়ো অক্ষরে: $L, M, T$ |
| কাজ | মান প্রকাশ করা | সমীকরণ যাচাই, একক বের করা |
:::

::: warn
মাত্রা মিললেই রাশি এক হয়ে যায় না, আর মাত্রা মিললেই সমীকরণ পুরোপুরি শুদ্ধ হয় না। যেমন $s = ut + at^2$ লিখলেও মাত্রা মেলে, কিন্তু $\dfrac12$ বাদ পড়ায় সমীকরণটি ভুল। তবে মাত্রা **না** মিললে সমীকরণ নিশ্চিতভাবে ভুল।
:::

### বৈজ্ঞানিক প্রতীক ও সংকেত (Scientific Symbols and Notations)

সারা পৃথিবীর মানুষ যেন একই লেখা একইভাবে পড়ে, সেজন্য একক লেখার কিছু নিয়ম আছে।

::: fig চিত্র: একটি পরিমাপ লেখার গঠন
<svg viewBox="0 0 520 162" width="520" class="anim">
<rect x="118" y="60" width="240" height="60" rx="8" class="fillW sG"/>
<text x="158" y="100" class="lbl s1" text-anchor="middle" style="font-size:30px">m =</text>
<text x="232" y="100" class="num b s2" text-anchor="middle" style="font-size:30px">2.21</text>
<rect x="266" y="72" width="28" height="38" rx="3" class="fillY dash sN s3"/>
<text x="307" y="100" class="num b tB s4" text-anchor="middle" style="font-size:30px">k</text>
<text x="325" y="100" class="num b tC s5" text-anchor="middle" style="font-size:30px">g</text>
<line x1="90" y1="36" x2="145" y2="82" class="lead s1"/>
<text x="90" y="30" class="bn small b s1" text-anchor="middle">রাশির সংকেত: বাঁকা অক্ষর</text>
<line x1="130" y1="136" x2="232" y2="106" class="lead s2"/>
<text x="130" y="150" class="bn small b s2" text-anchor="middle">সংখ্যা (মান)</text>
<line x1="280" y1="36" x2="280" y2="72" class="lead s3"/>
<text x="280" y="30" class="bn small b s3" text-anchor="middle">একটি ফাঁকা জায়গা</text>
<line x1="280" y1="136" x2="307" y2="106" class="lead s4"/>
<text x="280" y="150" class="bn small b s4" text-anchor="middle">উপসর্গ: ফাঁক ছাড়া</text>
<line x1="440" y1="36" x2="326" y2="82" class="lead s5"/>
<text x="440" y="30" class="bn small b s5" text-anchor="middle">একক: সোজা অক্ষর</text>
</svg>
:::

| নিয়ম | ঠিক | ভুল |
|:---|:---|:---|
| **১.** সংখ্যার পর একটি ফাঁকা জায়গা, তারপর এককের সংকেত। শতকরা চিহ্নেও (%) তাই। তবে ডিগ্রি, মিনিট ও সেকেন্ড চিহ্নের আগে ফাঁকা নয়। যেমন $7.3\times10^2\,\mathrm{m^2}$। | 2.21 kg, 22 K, 30° | 2.21kg, 22K |
| **২.** গুণ করে পাওয়া লব্ধ এককে দুই এককের মাঝে ফাঁকা জায়গা। | 2.35 N m | 2.35 Nm |
| **৩.** ভাগ করে পাওয়া লব্ধ এককে ঋণাত্মক সূচক অথবা স্ল্যাশ (/)। | m s⁻¹ বা m/s | m-s, mps |
| **৪.** সংকেত গাণিতিক প্রকাশ, কোনো শব্দের সংক্ষিপ্ত রূপ নয়; তাই পরে যতিচিহ্ন (.) বসে না। | 5 kg | 5 kg. |
| **৫.** এককের সংকেত সোজা অক্ষরে, রাশির সংকেত বাঁকা (italic) অক্ষরে। | মিটার $\mathrm{m}$, ভর $m$, বেগ $v$ | মিটার $m$ |
| **৬.** এককের সংকেত ছোটো হাতের। বিজ্ঞানীর নাম থেকে এলে বড়ো হাতের; একাধিক অক্ষর হলে শুধু প্রথমটি বড়ো। | cm, s, mol, N, Pa | CM, S, n, PA |
| **৭.** উপসর্গ ও এককের মাঝে কোনো ফাঁক নেই। | km, GW, MHz | k m, G W |
| **৮.** কিলো (10³)-এর চেয়ে বড়ো সব উপসর্গ বড়ো হাতের। | k, M, G, T | K (কিলো), g (গিগা) |
| **৯.** এককের সংকেত কখনো বহুবচন হয় না। | 25 kg | 25 kgs |
| **১০.** সংখ্যা ও যৌগিক একক এক লাইনে রাখো। খুব দরকার হলে শুধু সংখ্যা ও এককের মাঝে লাইন ভাঙা যায়। | 9.8 m s⁻² | 9.8 m ↵ s⁻² |

(পাঠ্যবইয়ে বেগের একক $\mathrm{ms^{-1}}$ আকারে, ফাঁকা ছাড়া ছাপা আছে; অর্থ একই। নিয়ম ২ মেনে এই বইয়ে $\mathrm{m\,s^{-1}}$ লেখা হয়েছে।)

::: warn অক্ষর একটু বদলালেই অর্থ বদলে যায়
| লেখা | অর্থ | গুলিয়ে যায় যার সঙ্গে |
|---|---|---|
| $\mathrm{mW}$ | মিলিওয়াট, $10^{-3}\,\mathrm{W}$ | $\mathrm{MW}$: মেগাওয়াট, $10^{6}\,\mathrm{W}$ |
| $\mathrm{m\,s}$ | মিটার-সেকেন্ড (গুণ) | $\mathrm{ms}$: মিলিসেকেন্ড, $10^{-3}\,\mathrm{s}$ |
| $\mathrm{K}$ | কেলভিন | $\mathrm{k}$: কিলো |
| $\mathrm{g}$ | গ্রাম | $\mathrm{G}$: গিগা, $10^{9}$ |
| $\mathrm{m}$ | মিটার (সোজা) | $m$: ভর (বাঁকা) |
:::

::: example বাড়তি উদাহরণ ১০: ভুল ধরো
প্রতিটি লেখা শুদ্ধ করো এবং কোন নিয়ম ভাঙা হয়েছে বলো: (ক) 60kg (খ) 12 cms (গ) 5 Kg (ঘ) 100 pa (ঙ) 3 k m

::: sol
| ভুল | শুদ্ধ | কারণ |
|:---|:---|:---|
| (ক) 60kg | 60 kg | সংখ্যা ও এককের মাঝে ফাঁকা জায়গা নেই (নিয়ম ১) |
| (খ) 12 cms | 12 cm | সংকেত বহুবচন হয় না (নিয়ম ৯) |
| (গ) 5 Kg | 5 kg | কিলো ছোটো হাতের k; বড়ো হাতের হয় কিলোর চেয়ে বড়ো উপসর্গ (নিয়ম ৮) |
| (ঘ) 100 pa | 100 Pa | প্যাসকেলের নাম থেকে নেওয়া, প্রথম অক্ষর বড়ো (নিয়ম ৬) |
| (ঙ) 3 k m | 3 km | উপসর্গ ও এককের মাঝে ফাঁক হয় না (নিয়ম ৭) |
:::
:::
