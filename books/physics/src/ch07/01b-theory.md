### স্প্রিং-ভরের দোলনকাল

একবার পুরোপুরি দুলতে যে সময় লাগে, তাকে **দোলনকাল** $T$ বলে (এর খুঁটিনাটি একটু পরেই আসছে)। স্প্রিংয়ের ক্ষেত্রে দোলনকালের সূত্রটি তোমাদের পাঠ্যবইয়ে প্রমাণ করা হয়নি, শুধু জানিয়ে রাখা হয়েছে।

::: formula স্প্রিংয়ে লাগানো ভরের দোলনকাল
$$T=2\pi\sqrt{\frac{m}{k}}$$
:::

| প্রতীক | অর্থ | একক (SI) |
|:---:|:---|:---:|
| $T$ | দোলনকাল | $\mathrm{s}$ |
| $m$ | স্প্রিংয়ে লাগানো ভর | $\mathrm{kg}$ |
| $k$ | স্প্রিং ধ্রুবক | $\mathrm{N\,m^{-1}}$ |

::: cards সূত্রটি কী বলছে
- **ভর $m$ বাড়লে**
  $T$ বাড়ে। ভারী জিনিস নড়াতে দেরি হয়, তাই ধীরে দোলে।
- **ধ্রুবক $k$ বাড়লে**
  $T$ কমে। শক্ত স্প্রিং জোরে টানে, তাই তাড়াতাড়ি দোলে।
- **ভর চার গুণ হলে**
  $T$ দ্বিগুণ হয়, কারণ $\sqrt4=2$।
:::

::: tip একক দিয়ে সূত্র মিলিয়ে নাও
$1\,\mathrm{N}=1\,\mathrm{kg\,m\,s^{-2}}$, তাই $\dfrac{m}{k}$-এর একক $\dfrac{\mathrm{kg}}{\mathrm{kg\,s^{-2}}}=\mathrm{s^2}$। বর্গমূল নিলে পাওয়া যায় $\mathrm{s}$। ভুল করে $\sqrt{k/m}$ লিখলে একক আসবে $\mathrm{s^{-1}}$, তখনই ভুলটা ধরা পড়বে।
:::

::: example বাড়তি উদাহরণ ২: স্প্রিং-ভরের দোলনকাল
$200\,\mathrm{N\,m^{-1}}$ ধ্রুবকের একটি স্প্রিংয়ে $0.5\,\mathrm{kg}$ ভর লাগিয়ে দুলিয়ে দেওয়া হলো। দোলনকাল কত?

::: sol
**দেওয়া আছে:** $m=0.5\,\mathrm{kg}$, $k=200\,\mathrm{N\,m^{-1}}$

**নির্ণেয়:** দোলনকাল $T$

**সূত্র:** $T=2\pi\sqrt{\dfrac{m}{k}}$

$$\begin{aligned}
T &= 2\pi\sqrt{\frac{0.5\,\mathrm{kg}}{200\,\mathrm{N\,m^{-1}}}}\\
&= 2\pi\sqrt{0.0025\,\mathrm{s^2}}\\
&= 2\times 3.1416\times 0.05\,\mathrm{s}\\
&\approx 0.314\,\mathrm{s}
\end{aligned}$$

**উত্তর:** দোলনকাল প্রায় $0.314\,\mathrm{s}$।
:::
:::

### পেন্ডুলামের দোলনকাল

সুতার এক মাথা শক্ত করে বেঁধে অন্য মাথায় একটি ছোট ভর ঝুলিয়ে দিলেই হয়ে গেল **সরল পেন্ডুলাম**। ভরটাকে একপাশে একটু সরিয়ে ছেড়ে দিলে সেটা দুই প্রান্তের মধ্যে দুলতে থাকে।

::: fig চিত্র: সরল পেন্ডুলাম (ওয়েব সংস্করণে দুলতে থাকে)
<svg viewBox="0 0 540 280" width="480" class="anim">
<rect x="190" y="20" width="140" height="14" rx="2" class="fillY sN"/>
<circle cx="260" cy="34" r="3" class="dot"/>
<line x1="260" y1="34" x2="260" y2="254" class="dash aux s1"/>
<line x1="260" y1="34" x2="188.8" y2="210.2" class="dash thin s2"/>
<circle cx="188.8" cy="210.2" r="14" class="fillGray dash s2"/>
<circle cx="260" cy="224" r="14" class="fillGray dash s1"/>
<path d="M188.8 232.2 Q260 262 331.2 232.2" class="arc arrow2 s3"/>
<g>
<line x1="260" y1="34" x2="331.2" y2="210.2" class="thick sN"/>
<circle cx="331.2" cy="210.2" r="14" class="fillB sB"/>
<animateTransform attributeName="transform" type="rotate" values="0 260 34;44 260 34;0 260 34" dur="2s" calcMode="spline" keySplines=".37 0 .63 1;.37 0 .63 1" keyTimes="0;.5;1" repeatCount="indefinite"/>
</g>
<text x="164.8" y="206.2" class="bn small tB s2" text-anchor="end">প্রান্ত (১)</text>
<text x="164.8" y="223.2" class="num small s2" text-anchor="end">v = 0</text>
<text x="355.2" y="206.2" class="bn small tB s2" text-anchor="start">প্রান্ত (২)</text>
<text x="355.2" y="223.2" class="num small s2" text-anchor="start">v = 0</text>
<text x="260" y="272" class="bn small tA s1" text-anchor="middle">সাম্যাবস্থান (বেগ সবচেয়ে বেশি)</text>
<line x1="400" y1="96" x2="285" y2="96" class="lead s4"/>
<text x="405" y="101" class="bn small s4" text-anchor="start">সুতার দৈর্ঘ্য <tspan class="lbl">l</tspan></text>
<line x1="400" y1="150" x2="335.2" y2="199.2" class="lead s4"/>
<text x="405" y="155" class="bn small s4" text-anchor="start">ঝোলানো ভর <tspan class="lbl">m</tspan></text>
<line x1="105" y1="60" x2="105" y2="122" class="thick sC arrow s4"/>
<text x="92" y="96" class="lbl tC s4" text-anchor="end">g</text>
</svg>
:::

::: formula পেন্ডুলামের দোলনকাল
$$T=2\pi\sqrt{\frac{l}{g}}$$
:::

| প্রতীক | অর্থ | একক (SI) |
|:---:|:---|:---:|
| $T$ | দোলনকাল | $\mathrm{s}$ |
| $l$ | পেন্ডুলামের দৈর্ঘ্য | $\mathrm{m}$ |
| $g$ | মাধ্যাকর্ষণজনিত ত্বরণ, $9.8\,\mathrm{m\,s^{-2}}$ | $\mathrm{m\,s^{-2}}$ |

সূত্রে ভর $m$ কোথাও নেই! হালকা বা ভারী যা-ই ঝোলাও, দৈর্ঘ্য এক থাকলে দোলনকালও এক। এর কারণটা চেনা: মাধ্যাকর্ষণে ভারী আর হালকা দুই বস্তুরই ত্বরণ সমান। একই জায়গায় ($g$ একই) দোলনকাল বদলাতে চাইলে তাই দৈর্ঘ্য বদলাতে হবে।

::: fig চিত্র: পেন্ডুলামের দোলনকাল ভরে বদলায় না, দৈর্ঘ্যে বদলায়
<svg viewBox="0 0 530 284" width="470" class="anim">
<rect x="30" y="14" width="470" height="12" rx="2" class="fillY sN"/>
<line x1="100" y1="26" x2="100" y2="100" class="dash aux s1"/>
<g class="s1">
<line x1="100" y1="26" x2="113.8" y2="74.1" class="sN"/>
<circle cx="113.8" cy="74.1" r="8" class="fillA sA"/>
<animateTransform attributeName="transform" type="rotate" values="0 100 26;32 100 26;0 100 26" dur="1.2s" calcMode="spline" keySplines=".37 0 .63 1;.37 0 .63 1" keyTimes="0;.5;1" repeatCount="indefinite"/>
</g>
<text x="100" y="135" class="bn b small s1" text-anchor="middle">হালকা ভর</text>
<text x="100" y="155" class="bn small s1" text-anchor="middle">দোলনকাল T</text>
<text x="88" y="62" class="lbl s1" text-anchor="end">l</text>
<line x1="250" y1="26" x2="250" y2="100" class="dash aux s2"/>
<g class="s2">
<line x1="250" y1="26" x2="263.8" y2="74.1" class="sN"/>
<circle cx="263.8" cy="74.1" r="17" class="fillB sB"/>
<animateTransform attributeName="transform" type="rotate" values="0 250 26;32 250 26;0 250 26" dur="1.2s" calcMode="spline" keySplines=".37 0 .63 1;.37 0 .63 1" keyTimes="0;.5;1" repeatCount="indefinite"/>
</g>
<text x="250" y="135" class="bn b small s2" text-anchor="middle">ভারী ভর</text>
<text x="250" y="155" class="bn small s2" text-anchor="middle">দোলনকাল T</text>
<text x="238" y="62" class="lbl s2" text-anchor="end">l</text>
<line x1="405" y1="26" x2="405" y2="250" class="dash aux s3"/>
<g class="s3">
<line x1="405" y1="26" x2="460.1" y2="218.3" class="sN"/>
<circle cx="460.1" cy="218.3" r="12" class="fillC sC"/>
<animateTransform attributeName="transform" type="rotate" values="0 405 26;32 405 26;0 405 26" dur="2.4s" calcMode="spline" keySplines=".37 0 .63 1;.37 0 .63 1" keyTimes="0;.5;1" repeatCount="indefinite"/>
</g>
<text x="385" y="120" class="lbl s3" text-anchor="end">4l</text>
<text x="405" y="272" class="bn b small s3" text-anchor="middle">চার গুণ লম্বা: দোলনকাল 2T</text>
<rect x="60" y="185" width="230" height="48" rx="8" class="fillY sN s2"/>
<text x="175" y="205" class="bn small s2" text-anchor="middle">দৈর্ঘ্য এক, ভর আলাদা:</text>
<text x="175" y="224" class="bn small b s2" text-anchor="middle">দোলনকাল একই</text>
</svg>
:::

::: compare স্প্রিং-ভর বনাম পেন্ডুলাম
| বৈশিষ্ট্য | স্প্রিং-ভর | পেন্ডুলাম |
|---|---|---|
| গঠন | স্প্রিংয়ের মাথায় ভর | সুতার মাথায় ভর |
| ফেরানোর বল দেয় | স্প্রিং | মাধ্যাকর্ষণ |
| চলার পথ | সরলরেখা (উপরে-নিচে) | বৃত্তচাপ (এপাশ-ওপাশ) |
| দোলনকাল | $T=2\pi\sqrt{\dfrac{m}{k}}$ | $T=2\pi\sqrt{\dfrac{l}{g}}$ |
| ভর বাড়ালে | $T$ বাড়ে | $T$ একই থাকে |
| $T$ কমাতে হলে | ভর কমাও বা শক্ত স্প্রিং নাও | সুতা ছোট করো |
:::

::: tip মনে রাখার কৌশল
**স্প্রিংয়ে "ম-ক", পেন্ডুলামে "ল-গ"।** স্প্রিং: $m$ উপরে, $k$ নিচে। পেন্ডুলাম: $l$ উপরে, $g$ নিচে। যা বাড়লে দোলা ধীর হয় সেটা উপরে, যা ফেরানোর টান জোরালো করে সেটা নিচে।
:::

::: example উদাহরণ ১ (পাঠ্যবই পৃষ্ঠা ১৮৮-১৮৯)
$1\,\mathrm{m}$ লম্বা একটি সুতায় $10\,\mathrm{gm}$ ভরের একটি পাথর ঝোলানো হলো। এর দোলনকাল কত?

::: sol
**দেওয়া আছে:** $l=1\,\mathrm{m}$, $g=9.8\,\mathrm{m\,s^{-2}}$; ভর $m=10\,\mathrm{gm}$ (হিসাবে লাগবে না)

**নির্ণেয়:** দোলনকাল $T$

**সূত্র:** $T=2\pi\sqrt{\dfrac{l}{g}}$

$$\begin{aligned}
T &= 2\pi\sqrt{\frac{1\,\mathrm{m}}{9.8\,\mathrm{m\,s^{-2}}}}\\
&= 2\times 3.1416\times\sqrt{0.10204\,\mathrm{s^2}}\\
&= 6.2832\times 0.3194\,\mathrm{s}\\
&\approx 2.0\,\mathrm{s}
\end{aligned}$$

**উত্তর:** দোলনকাল $2.0\,\mathrm{s}$। পাথরটি $10\,\mathrm{gm}$ না হয়ে অন্য ভরের হলেও উত্তর একই থাকত।
:::
:::

সূত্রটি উল্টে লিখলে দোলনকাল থেকে $g$ বের করা যায়। দুই পাশ বর্গ করে সাজাও:

$$\begin{aligned}
T^2 &= 4\pi^2\,\frac{l}{g}\\
g &= \frac{4\pi^2 l}{T^2}
\end{aligned}$$

::: task নিজে করো: দোলনকাল মেপে $g$ বের করা (পাঠ্যবই পৃষ্ঠা ১৮৯)
**যা লাগবে:** সুতা, ছোট পাথর, মাপার ফিতা, থামাঘড়ি (মোবাইলের হলেও চলবে)।

::: steps কাজের ধাপ
1. **ঝোলাও:** সুতায় পাথর বেঁধে শক্ত কিছু থেকে ঝোলাও। বাঁধার জায়গা থেকে পাথরের মাঝখান পর্যন্ত দৈর্ঘ্য $l$ মাপো।
2. **দোলাও:** পাথরটি অল্প একটু সরিয়ে ছেড়ে দাও, ধাক্কা দিয়ো না। দোলা ছোট হলে তবেই সূত্রটি ঠিকমতো খাটে।
3. **সময় মাপো:** $20$টি পূর্ণ দোলনের সময় $t$ মাপো।
4. **হিসাব করো:** $T=\dfrac{t}{20}$, তারপর $g=\dfrac{4\pi^2 l}{T^2}$।
:::

::: sol
**নমুনা হিসাব:** ধরো $l=1\,\mathrm{m}$ আর $20$টি দোলনে সময় লেগেছে $40.2\,\mathrm{s}$।

$$\begin{aligned}
T &= \frac{40.2\,\mathrm{s}}{20} = 2.01\,\mathrm{s}\\
g &= \frac{4\times(3.1416)^2\times 1\,\mathrm{m}}{(2.01\,\mathrm{s})^2}\\
&\approx 9.77\,\mathrm{m\,s^{-2}}
\end{aligned}$$

**সিদ্ধান্ত:** মানটি $9.8\,\mathrm{m\,s^{-2}}$-এর খুব কাছে। পাথর বদলে ভারী পাথর নিলেও প্রায় একই ফল পাবে। একটার বদলে $20$টি দোলন মাপলে থামাঘড়ি টেপার ভুল ভাগ হয়ে কমে যায়।
:::
:::

::: example বাড়তি উদাহরণ ৩: দোলনকাল থেকে $g$
$0.80\,\mathrm{m}$ লম্বা একটি পেন্ডুলাম $36\,\mathrm{s}$ সময়ে $20$টি পূর্ণ দোলন দেয়। ওই জায়গায় $g$ কত?

::: sol
**দেওয়া আছে:** $l=0.80\,\mathrm{m}$; $20$টি দোলনের সময় $36\,\mathrm{s}$

**নির্ণেয়:** $g$

**সূত্র:** $g=\dfrac{4\pi^2 l}{T^2}$

$$\begin{aligned}
T &= \frac{36\,\mathrm{s}}{20}=1.8\,\mathrm{s}\\
g &= \frac{4\times(3.1416)^2\times 0.80\,\mathrm{m}}{(1.8\,\mathrm{s})^2}\\
&= \frac{31.58\,\mathrm{m}}{3.24\,\mathrm{s^2}}\\
&\approx 9.75\,\mathrm{m\,s^{-2}}
\end{aligned}$$

**উত্তর:** $g\approx 9.75\,\mathrm{m\,s^{-2}}$।
:::
:::
