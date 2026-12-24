### pH এর ধারণা (The Conception of pH) (পাঠ্যবই ৯.৪)

বাল্বের আলো দেখে কোন এসিড বেশি সবল তা বোঝা যায়, কিন্তু সেটা সংখ্যায় বলা যায় না। দ্রবণ কতটা অম্লীয় বা ক্ষারীয়, তা একটি সংখ্যায় বলার উপায়ই হলো **pH**।

::: concept বিশাল পার্থক্যকে ছোট সংখ্যায় আনা
অনেক দ্রবণে $\mathrm{H^+}$ থাকে খুব অল্প; যেমন বিশুদ্ধ পানিতে প্রতি লিটারে মাত্র $0.0000001$ মোল। এত শূন্য গোনা ঝামেলা। তাই সংখ্যাটিকে $10^{-7}$ লিখে শুধু সূচকের $7$ টুকু নিলেই কাজ সহজ হয়ে যায়। pH ঠিক এই কাজটাই করে: ঋণাত্মক সূচকটিকে ধনাত্মক ছোট সংখ্যা বানিয়ে দেয়।
:::

::: formula pH এর সংজ্ঞা
কোনো দ্রবণে উপস্থিত হাইড্রোজেন আয়নের ($\mathrm{H^+}$) ঘনমাত্রার ঋণাত্মক লগারিদমকে ঐ দ্রবণের pH বলে।

$$\mathrm{pH} = -\log[\mathrm{H^+}]$$

- $[\mathrm{H^+}]$ = $\mathrm{H^+}$ আয়নের **মোলার ঘনমাত্রা**, অর্থাৎ $1$ লিটার দ্রবণে কত মোল $\mathrm{H^+}$ আছে; একক $\mathrm{mol\,L^{-1}}$ বা $\mathrm{M}$
- $\log$ = $10$ ভিত্তিক লগারিদম
- pH একটি সংখ্যা মাত্র; মানের পাশে কোনো একক লিখতে হয় না (পাঠ্যবইয়ে pH কে মাপার "একক" বলা হয়েছে, অর্থাৎ প্রকৃতি বোঝানোর একটি মাপকাঠি)
:::

<div style="break-inside:avoid">

::: cards লেখার সময় তিনটি খেয়াল
- **p ছোট, H বড়**
  সব সময় **pH** লেখো। PH, ph বা Ph লিখলে ভুল।
- **তৃতীয় বন্ধনী**
  কোনো আয়ন $[\ ]$ এর ভেতরে থাকলে বোঝায় মোলারিটি এককে তার ঘনমাত্রা।
- **ঋণাত্মক চিহ্ন**
  $\log$ এর সামনের $-$ চিহ্ন বাদ দিলে pH ঋণাত্মক হয়ে যাবে।
:::

</div>

::: tip দরকারি লগারিদম
$\log 10^{-n} = -n$, তাই $[\mathrm{H^+}] = 10^{-n}$ হলে $\mathrm{pH} = n$। উল্টো দিকে, $[\mathrm{H^+}] = 10^{-\mathrm{pH}}$। আর $\log(a\times b) = \log a + \log b$।
:::

### বিশুদ্ধ পানি থেকে শুরু: pH হিসাব

<div style="break-inside:avoid">

::: example হিসাব ১: বিশুদ্ধ পানির pH (পাঠ্যবই পৃষ্ঠা ২১৯)
$1$ লিটার বিশুদ্ধ পানিতে $\mathrm{H^+}$ থাকে $10^{-7}$ মোল। এর pH কত?

::: sol
**দেওয়া আছে:** $[\mathrm{H^+}] = 10^{-7}\,\mathrm{mol\,L^{-1}}$

**সূত্র:** $\mathrm{pH} = -\log[\mathrm{H^+}]$

$$\begin{aligned}
\mathrm{pH} &= -\log(10^{-7}) \\
&= -(-7) \\
&= 7
\end{aligned}$$
**উত্তর:** বিশুদ্ধ পানির pH $= 7$, অর্থাৎ পানি নিরপেক্ষ।
:::
:::

</div>

<div style="break-inside:avoid">

::: example হিসাব ২: পানিতে এসিড যোগ করলে (পাঠ্যবই পৃষ্ঠা ২১৯)
বিশুদ্ধ পানিতে এসিড যোগ করায় $\mathrm{H^+}$ এর সংখ্যা $10$ গুণ বেড়ে গেল। দ্রবণের pH কত?

::: sol
**দেওয়া আছে:** আগে $[\mathrm{H^+}] = 10^{-7}\,\mathrm{mol\,L^{-1}}$; এখন $10$ গুণ।

$$\begin{aligned}
[\mathrm{H^+}] &= 10 \times 10^{-7} = 10^{-6}\,\mathrm{mol\,L^{-1}} \\
\mathrm{pH} &= -\log(10^{-6}) \\
&= 6
\end{aligned}$$
**উত্তর:** pH $= 6$। এসিড যোগে pH $7$ থেকে কমে $6$ হলো।
:::
:::

</div>

<div style="break-inside:avoid">

::: example হিসাব ৩: পানিতে ক্ষার যোগ করলে (পাঠ্যবই পৃষ্ঠা ২২০)
বিশুদ্ধ পানিতে ক্ষার যোগ করায় $\mathrm{H^+}$ কমে প্রতি লিটারে $10^{-10}$ মোল হলো। দ্রবণের pH কত?

::: sol
ক্ষারের $\mathrm{OH^-}$ পানির $\mathrm{H^+}$ এর সাথে যুক্ত হয়ে পানি তৈরি করে, তাই $\mathrm{H^+}$ কমে যায়:

$$\mathrm{H^+(aq) + OH^-(aq) \longrightarrow H_2O(l)}$$

$$\begin{aligned}
\mathrm{pH} &= -\log(10^{-10}) \\
&= 10
\end{aligned}$$
**উত্তর:** pH $= 10$। ক্ষার যোগে pH $7$ থেকে বেড়ে $10$ হলো।
:::
:::

</div>

::: fig চিত্র: একই পানি, এসিড যোগে pH কমে আর ক্ষার যোগে pH বাড়ে (আয়নের সংখ্যা শুধু কম-বেশি বোঝাতে)
<svg viewBox="0 0 540 240" width="520" class="anim">
<g class="s1">
<text x="270" y="24" class="bn b" text-anchor="middle">বিশুদ্ধ পানি</text>
<path d="M216 84 H324 V156 Q324 163 317 163 H223 Q216 163 216 156 Z" class="nostroke" style="fill:#a9d6f5;fill-opacity:0.6"/>
<path d="M209 56 Q215 57 215 66 V156 Q215 164 223 164 H317 Q325 164 325 156 V66 Q325 57 331 56" class="sG thick"/>
<circle cx="245" cy="106" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="245" y="110" class="num small" text-anchor="middle">H⁺</text>
<circle cx="295" cy="102" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="295" y="106" class="num small" text-anchor="middle">H⁺</text>
<circle cx="270" cy="126" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="270" y="130" class="num small" text-anchor="middle">H⁺</text>
<text x="270" y="190" class="num" text-anchor="middle">[H⁺] = 10<tspan dy="-5" style="font-size:.75em">−7</tspan></text>
<rect x="230" y="202" width="80" height="28" rx="8" style="fill:#22ac4b;stroke:#fff"/>
<text x="270" y="221" class="num b tW" text-anchor="middle">pH = 7</text>
</g>
<g class="s2">
<line x1="205" y1="118" x2="138" y2="118" class="sR arrow"/>
<text x="171" y="92" class="bn small tR" text-anchor="middle">এসিড যোগ</text>
<text x="171" y="108" class="bn small tR" text-anchor="middle">H⁺ বাড়ে</text>
</g>
<g class="s3">
<text x="75" y="24" class="bn b" text-anchor="middle">অম্লীয় দ্রবণ</text>
<path d="M21 84 H129 V156 Q129 163 122 163 H28 Q21 163 21 156 Z" class="nostroke" style="fill:#fbd0a5;fill-opacity:0.6"/>
<path d="M14 56 Q20 57 20 66 V156 Q20 164 28 164 H122 Q130 164 130 156 V66 Q130 57 136 56" class="sG thick"/>
<circle cx="50" cy="106" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="50" y="110" class="num small" text-anchor="middle">H⁺</text>
<circle cx="100" cy="102" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="100" y="106" class="num small" text-anchor="middle">H⁺</text>
<circle cx="75" cy="126" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="75" y="130" class="num small" text-anchor="middle">H⁺</text>
<circle cx="45" cy="142" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="45" y="146" class="num small" text-anchor="middle">H⁺</text>
<circle cx="108" cy="140" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="108" y="144" class="num small" text-anchor="middle">H⁺</text>
<circle cx="78" cy="152" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="78" y="156" class="num small" text-anchor="middle">H⁺</text>
<text x="75" y="190" class="num" text-anchor="middle">[H⁺] = 10<tspan dy="-5" style="font-size:.75em">−6</tspan></text>
<rect x="35" y="202" width="80" height="28" rx="8" style="fill:#4bb748;stroke:#fff"/>
<text x="75" y="221" class="num b tW" text-anchor="middle">pH = 6</text>
</g>
<g class="s4">
<line x1="335" y1="118" x2="402" y2="118" class="sD arrow"/>
<text x="369" y="92" class="bn small tD" text-anchor="middle">ক্ষার যোগ</text>
<text x="369" y="108" class="bn small tD" text-anchor="middle">H⁺ কমে</text>
</g>
<g class="s5">
<text x="465" y="24" class="bn b" text-anchor="middle">ক্ষারীয় দ্রবণ</text>
<path d="M411 84 H519 V156 Q519 163 512 163 H418 Q411 163 411 156 Z" class="nostroke" style="fill:#d9cff0;fill-opacity:0.6"/>
<path d="M404 56 Q410 57 410 66 V156 Q410 164 418 164 H512 Q520 164 520 156 V66 Q520 57 526 56" class="sG thick"/>
<circle cx="440" cy="106" r="9.5" style="fill:#fecaca;stroke:#b42318"/>
<text x="440" y="110" class="num small" text-anchor="middle">H⁺</text>
<text x="465" y="190" class="num" text-anchor="middle">[H⁺] = 10<tspan dy="-5" style="font-size:.75em">−10</tspan></text>
<rect x="425" y="202" width="80" height="28" rx="8" style="fill:#4d93d0;stroke:#fff"/>
<text x="465" y="221" class="num b tW" text-anchor="middle">pH = 10</text>
</g>
</svg>
:::

#### $[\mathrm{H^+}]$ ও pH এর বিপরীত সম্পর্ক

$\mathrm{H^+}$ আয়নের ঘনমাত্রা যত বাড়ে, pH তত কমে। pH ঠিক $1$ কমা মানে $\mathrm{H^+}$ এর ঘনমাত্রা $10$ গুণ বেড়ে যাওয়া।

::: fig চিত্র: $[\mathrm{H^+}]$ কমলে pH বাড়ে; তির তিনটি পাঠ্যবইয়ের তিন হিসাব
<svg viewBox="0 0 562 250" width="540" class="anim">
<g class="s1">
<text x="4" y="18" class="bn small b tR" text-anchor="start">[H⁺] (মোল/লিটার)</text>
<polygon points="4,28 558,46 558,50 4,68" style="fill:#fca5a5;stroke:#b42318"/>
<text x="60" y="53" class="bn small" text-anchor="middle">H⁺ বেশি</text>
<text x="515" y="24" class="bn small" text-anchor="middle">H⁺ কম</text>
</g>
<g class="s1">
<text x="22" y="90" class="num small" text-anchor="middle">1</text>
<text x="59" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−1</tspan></text>
<text x="96" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−2</tspan></text>
<text x="133" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−3</tspan></text>
<text x="170" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−4</tspan></text>
<text x="207" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−5</tspan></text>
<text x="244" y="90" class="num small b" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−6</tspan></text>
<text x="281" y="90" class="num small b" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−7</tspan></text>
<text x="318" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−8</tspan></text>
<text x="355" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−9</tspan></text>
<text x="392" y="90" class="num small b" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−10</tspan></text>
<text x="429" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−11</tspan></text>
<text x="466" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−12</tspan></text>
<text x="503" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−13</tspan></text>
<text x="540" y="90" class="num small" text-anchor="middle">10<tspan dy="-5" style="font-size:.75em">−14</tspan></text>
</g>
<g class="s2">
<rect x="3.5" y="132" width="37" height="30" class="" style="fill:#ee1c25;stroke:#fff"/>
<rect x="40.5" y="132" width="37" height="30" class="" style="fill:#f76b26;stroke:#fff"/>
<rect x="77.5" y="132" width="37" height="30" class="" style="fill:#fbc70d;stroke:#fff"/>
<rect x="114.5" y="132" width="37" height="30" class="" style="fill:#f9ee23;stroke:#fff"/>
<rect x="151.5" y="132" width="37" height="30" class="" style="fill:#b8d433;stroke:#fff"/>
<rect x="188.5" y="132" width="37" height="30" class="" style="fill:#83c441;stroke:#fff"/>
<rect x="225.5" y="132" width="37" height="30" class="" style="fill:#4bb748;stroke:#fff"/>
<rect x="262.5" y="132" width="37" height="30" class="" style="fill:#22ac4b;stroke:#fff"/>
<rect x="299.5" y="132" width="37" height="30" class="" style="fill:#1fb570;stroke:#fff"/>
<rect x="336.5" y="132" width="37" height="30" class="" style="fill:#12bdb8;stroke:#fff"/>
<rect x="373.5" y="132" width="37" height="30" class="" style="fill:#4d93d0;stroke:#fff"/>
<rect x="410.5" y="132" width="37" height="30" class="" style="fill:#3f52a4;stroke:#fff"/>
<rect x="447.5" y="132" width="37" height="30" class="" style="fill:#5d50a2;stroke:#fff"/>
<rect x="484.5" y="132" width="37" height="30" class="" style="fill:#69429a;stroke:#fff"/>
<rect x="521.5" y="132" width="37" height="30" class="" style="fill:#4a2d82;stroke:#fff"/>
<text x="22" y="152" class="num b tW" text-anchor="middle">0</text>
<text x="59" y="152" class="num b tW" text-anchor="middle">1</text>
<text x="96" y="152" class="num b" text-anchor="middle">2</text>
<text x="133" y="152" class="num b" text-anchor="middle">3</text>
<text x="170" y="152" class="num b" text-anchor="middle">4</text>
<text x="207" y="152" class="num b tW" text-anchor="middle">5</text>
<text x="244" y="152" class="num b tW" text-anchor="middle">6</text>
<text x="281" y="152" class="num b tW" text-anchor="middle">7</text>
<text x="318" y="152" class="num b tW" text-anchor="middle">8</text>
<text x="355" y="152" class="num b tW" text-anchor="middle">9</text>
<text x="392" y="152" class="num b tW" text-anchor="middle">10</text>
<text x="429" y="152" class="num b tW" text-anchor="middle">11</text>
<text x="466" y="152" class="num b tW" text-anchor="middle">12</text>
<text x="503" y="152" class="num b tW" text-anchor="middle">13</text>
<text x="540" y="152" class="num b tW" text-anchor="middle">14</text>
</g>
<g class="s3">
<polygon points="4,192 558,174 558,214 4,196" style="fill:#c4b5fd;stroke:#5b3fa0"/>
<text x="515" y="199" class="bn small" text-anchor="middle">pH বেশি</text>
<text x="40" y="218" class="bn small" text-anchor="middle">pH কম</text>
</g>
<line x1="281" y1="96" x2="281" y2="126" class="s4 hl thick arrow"/>
<line x1="244" y1="96" x2="244" y2="126" class="s5 hl thick arrow"/>
<line x1="392" y1="96" x2="392" y2="126" class="s6 hl thick arrow"/>
<text x="281" y="240" class="bn small b s6" text-anchor="middle">বাঁ থেকে ডানে: H⁺ প্রতি ঘরে 10 গুণ কমে, pH প্রতি ঘরে 1 বাড়ে</text>
</svg>
:::

<div style="break-inside:avoid">

::: compare অম্লীয়, নিরপেক্ষ ও ক্ষারীয় দ্রবণ
| বৈশিষ্ট্য | অম্লীয় দ্রবণ | নিরপেক্ষ দ্রবণ | ক্ষারীয় দ্রবণ |
|---|---|---|---|
| pH | $7$ এর কম | $7$ | $7$ এর বেশি |
| $[\mathrm{H^+}]$ | $10^{-7}$ এর বেশি | $10^{-7}$ | $10^{-7}$ এর কম |
| কোন আয়ন বেশি | $\mathrm{H^+}$ | দুটি সমান | $\mathrm{OH^-}$ |
| লিটমাস | লাল হয় | বদলায় না | নীল হয় |
| উদাহরণ | লঘু $\mathrm{HCl}$ | বিশুদ্ধ পানি | $\mathrm{NaOH}$ দ্রবণ |
:::

</div>

::: warn দুটি প্রচলিত ভুল
- "pH বেশি মানে এসিড বেশি": **ভুল**। pH বেশি মানে $\mathrm{H^+}$ **কম**।
- "pH $3$ আর pH $5$ এর তফাত মাত্র $2$": সংখ্যায় $2$, কিন্তু $\mathrm{H^+}$ এর ঘনমাত্রায় তফাত $10^2 = 100$ গুণ।
:::

<div style="break-inside:avoid">

::: example বাড়তি উদাহরণ ১: লঘু $\mathrm{HCl}$ এর pH
$0.01\,\mathrm{M}$ $\mathrm{HCl}$ দ্রবণের pH কত?

::: sol
$\mathrm{HCl}$ সবল এসিড, পানিতে পুরোপুরি ভাঙে: $\mathrm{HCl \longrightarrow H^+ + Cl^-}$। তাই $1$ মোল $\mathrm{HCl}$ থেকে $1$ মোল $\mathrm{H^+}$ হয়।

$$\begin{aligned}
[\mathrm{H^+}] &= 0.01\,\mathrm{M} = 10^{-2}\,\mathrm{M} \\
\mathrm{pH} &= -\log(10^{-2}) = 2
\end{aligned}$$
**উত্তর:** pH $= 2$
:::
:::

</div>

<div style="break-inside:avoid">

::: example বাড়তি উদাহরণ ২: আয়তন লিটারে না থাকলে
$100\,\mathrm{mL}$ দ্রবণে $10^{-4}$ মোল $\mathrm{H^+}$ আছে। pH কত?

::: sol
**দেওয়া আছে:** আয়তন $= 100\,\mathrm{mL} = 0.1\,\mathrm{L}$; $\mathrm{H^+} = 10^{-4}\,\mathrm{mol}$

$$\begin{aligned}
[\mathrm{H^+}] &= \frac{10^{-4}\,\mathrm{mol}}{0.1\,\mathrm{L}} = 10^{-3}\,\mathrm{mol\,L^{-1}} \\
\mathrm{pH} &= -\log(10^{-3}) = 3
\end{aligned}$$
**উত্তর:** pH $= 3$
:::
:::

</div>

<div style="break-inside:avoid">

::: example বাড়তি উদাহরণ ৩: ঘনমাত্রা $10$ এর সরল ঘাত না হলে
কোনো দ্রবণে $[\mathrm{H^+}] = 2\times10^{-5}\,\mathrm{M}$। pH কত? ($\log 2 = 0.301$)

::: sol
$$\begin{aligned}
\mathrm{pH} &= -\log(2\times10^{-5}) \\
&= -(\log 2 + \log 10^{-5}) \\
&= -(0.301 - 5) \\
&= 4.699 \approx 4.7
\end{aligned}$$
**উত্তর:** pH $\approx 4.7$; দ্রবণটি অম্লীয়।
:::
:::

</div>

<div style="break-inside:avoid">

::: example বাড়তি উদাহরণ ৪: pH থেকে $[\mathrm{H^+}]$
$\mathrm{A}$ দ্রবণের pH $4$, $\mathrm{B}$ দ্রবণের pH $6$। কোনটি বেশি অম্লীয় এবং কত গুণ?

::: sol
$$\begin{aligned}
[\mathrm{H^+}]_\mathrm{A} &= 10^{-4}\,\mathrm{M}, \qquad [\mathrm{H^+}]_\mathrm{B} = 10^{-6}\,\mathrm{M} \\
\frac{[\mathrm{H^+}]_\mathrm{A}}{[\mathrm{H^+}]_\mathrm{B}} &= \frac{10^{-4}}{10^{-6}} = 10^{2} = 100
\end{aligned}$$
**উত্তর:** $\mathrm{A}$ বেশি অম্লীয়; এতে $\mathrm{H^+}$ এর ঘনমাত্রা $\mathrm{B}$ এর $100$ গুণ।
:::
:::

</div>

### pH স্কেল (pH scale) (পাঠ্যবই ৯.৪.১)

::: formula pH স্কেল
দ্রবণের pH মাপার জন্য যে স্কেল ব্যবহার করা হয় তার ব্যবহারিক পরিসর $0$ থেকে $14$। মাঝখানে $7$ নিরপেক্ষ, $7$ এর নিচে এসিড, $7$ এর ওপরে ক্ষার।
:::

::: fig চিত্র ৯.০১: pH স্কেল (বিভিন্ন pH এ ইউনিভার্সাল নির্দেশকের বর্ণ)
<svg viewBox="0 0 562 236" width="540" class="anim">
<g class="s1">
<rect x="3.5" y="34" width="37" height="92" class="" style="fill:#ee1c25;stroke:#fff"/>
<text x="22" y="24" class="num b" text-anchor="middle">0</text>
</g>
<g class="s2">
<rect x="40.5" y="34" width="37" height="92" class="" style="fill:#f76b26;stroke:#fff"/>
<text x="59" y="24" class="num b" text-anchor="middle">1</text>
</g>
<g class="s3">
<rect x="77.5" y="34" width="37" height="92" class="" style="fill:#fbc70d;stroke:#fff"/>
<text x="96" y="24" class="num b" text-anchor="middle">2</text>
</g>
<g class="s4">
<rect x="114.5" y="34" width="37" height="92" class="" style="fill:#f9ee23;stroke:#fff"/>
<text x="133" y="24" class="num b" text-anchor="middle">3</text>
</g>
<g class="s5">
<rect x="151.5" y="34" width="37" height="92" class="" style="fill:#b8d433;stroke:#fff"/>
<text x="170" y="24" class="num b" text-anchor="middle">4</text>
</g>
<g class="s6">
<rect x="188.5" y="34" width="37" height="92" class="" style="fill:#83c441;stroke:#fff"/>
<text x="207" y="24" class="num b" text-anchor="middle">5</text>
</g>
<g class="s7">
<rect x="225.5" y="34" width="37" height="92" class="" style="fill:#4bb748;stroke:#fff"/>
<text x="244" y="24" class="num b" text-anchor="middle">6</text>
</g>
<g class="s8">
<rect x="262.5" y="34" width="37" height="92" class="" style="fill:#22ac4b;stroke:#fff"/>
<text x="281" y="24" class="num b" text-anchor="middle">7</text>
</g>
<g class="s9">
<rect x="299.5" y="34" width="37" height="92" class="" style="fill:#1fb570;stroke:#fff"/>
<text x="318" y="24" class="num b" text-anchor="middle">8</text>
</g>
<g class="s10">
<rect x="336.5" y="34" width="37" height="92" class="" style="fill:#12bdb8;stroke:#fff"/>
<text x="355" y="24" class="num b" text-anchor="middle">9</text>
</g>
<g class="s11">
<rect x="373.5" y="34" width="37" height="92" class="" style="fill:#4d93d0;stroke:#fff"/>
<text x="392" y="24" class="num b" text-anchor="middle">10</text>
</g>
<g class="s12">
<rect x="410.5" y="34" width="37" height="92" class="" style="fill:#3f52a4;stroke:#fff"/>
<text x="429" y="24" class="num b" text-anchor="middle">11</text>
</g>
<g class="s13">
<rect x="447.5" y="34" width="37" height="92" class="" style="fill:#5d50a2;stroke:#fff"/>
<text x="466" y="24" class="num b" text-anchor="middle">12</text>
</g>
<g class="s14">
<rect x="484.5" y="34" width="37" height="92" class="" style="fill:#69429a;stroke:#fff"/>
<text x="503" y="24" class="num b" text-anchor="middle">13</text>
</g>
<g class="s15">
<rect x="521.5" y="34" width="37" height="92" class="" style="fill:#4a2d82;stroke:#fff"/>
<text x="540" y="24" class="num b" text-anchor="middle">14</text>
</g>
<g class="s16">
<path d="M5 132 v8 q0 5 5 5 H128.0 q5 0 5 7 q0 -7 5 -7 H256 q5 0 5 -5 v-8"/>
<text x="133.0" y="170" class="bn b tR" text-anchor="middle">এসিড</text>
<text x="133.0" y="188" class="bn small" text-anchor="middle">pH 7 এর কম</text>
</g>
<g class="s17">
<line x1="281" y1="132" x2="281" y2="152"/>
<text x="281" y="170" class="bn b tC" text-anchor="middle">নিরপেক্ষ</text>
<text x="281" y="188" class="bn small" text-anchor="middle">pH = 7</text>
</g>
<g class="s18">
<path d="M301 132 v8 q0 5 5 5 H424.0 q5 0 5 7 q0 -7 5 -7 H552 q5 0 5 -5 v-8"/>
<text x="429.0" y="170" class="bn b tD" text-anchor="middle">ক্ষার</text>
<text x="429.0" y="188" class="bn small" text-anchor="middle">pH 7 এর বেশি</text>
</g>
<g class="s19">
<line x1="244" y1="208" x2="22" y2="208" class="sR arrow"/>
<text x="133.0" y="228" class="bn small tR" text-anchor="middle">এসিডের তীব্রতা বাড়ে</text>
<line x1="318" y1="208" x2="540" y2="208" class="sD arrow"/>
<text x="429.0" y="228" class="bn small tD" text-anchor="middle">ক্ষারের তীব্রতা বাড়ে</text>
</g>
</svg>
:::

- স্কেলে সবচেয়ে শক্তিশালী এসিডের pH $0$ এবং সবচেয়ে শক্তিশালী ক্ষারের pH $14$।
- $0$ থেকে $7$ এর দিকে গেলে অম্লত্ব কমে; $7$ থেকে $14$ এর দিকে গেলে ক্ষারত্ব বাড়ে।
- অঙ্কের হিসাবে pH ঋণাত্মক বা $14$ এর বেশিও হতে পারে। যেমন $[\mathrm{H^+}] = 10\,\mathrm{M}$ হলে pH $= -\log 10 = -1$। তবে বাস্তব ব্যবহারে $0$ থেকে $14$ ধরা হয়।

::: tip বর্ণ মনে রাখো রংধনুর মতো
**লাল → কমলা → হলুদ → সবুজ → নীল → বেগুনি।** লাল মানে সবল এসিড, সবুজ মানে মাঝখানের নিরপেক্ষ, গাঢ় বেগুনি মানে সবল ক্ষার।
:::
