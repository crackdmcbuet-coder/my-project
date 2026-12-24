### সংঘর্ষ (Collision): ভরবেগ এবং শক্তির সংরক্ষণশীলতা

একটি সমতলে $m_1$ ও $m_2$ ভরের দুটি বস্তু একই সরলরেখায় $u_1$ ও $u_2$ বেগে চলছে। বেগ আলাদা, তাই তাদের মাঝে সংঘর্ষ হলো এবং বেগ বদলে হলো $v_1$ ও $v_2$। প্রশ্ন: $v_1$ ও $v_2$ কত?

::: fig চিত্র ৩.০৪ অনুসারে: সংঘর্ষের আগে, সংঘর্ষের মুহূর্তে এবং সংঘর্ষের পরে
<svg viewBox="0 0 520 330" width="520" class="anim">
<g class="s1">
<text x="12" y="64" class="bn b tA" text-anchor="start">আগে</text>
<line x1="90" y1="94" x2="500" y2="94" class=""/>
<g>
<animateTransform attributeName="transform" type="translate" values="-40 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="190" cy="66" r="28" class="fillB"/>
<ellipse cx="180.2" cy="54.8" rx="7.0" ry="4.2" class="fillW nostroke"/>
<text x="190" y="71" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">1</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<line x1="222" y1="56" x2="272" y2="56" class="arrow thick sD "/>
<text x="247" y="44" class="lbl" text-anchor="middle">u<tspan dy="4" style="font-size:10px">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<g>
<animateTransform attributeName="transform" type="translate" values="-21 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="350" cy="76" r="18" class="fillA"/>
<ellipse cx="343.7" cy="68.8" rx="4.5" ry="2.7" class="fillW nostroke"/>
<text x="350" y="81" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">2</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<line x1="372" y1="68" x2="398" y2="68" class="arrow thick sD "/>
<text x="386" y="56" class="lbl" text-anchor="middle">u<tspan dy="4" style="font-size:10px">2</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<g class="s2">
<text x="12" y="170" class="bn b tB" text-anchor="start">সংঘর্ষ</text>
<line x1="90" y1="200" x2="500" y2="200" class=""/>
<circle cx="275" cy="172" r="28" class="fillB"/>
<ellipse cx="265.2" cy="160.8" rx="7.0" ry="4.2" class="fillW nostroke"/>
<text x="275" y="177" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<circle cx="320" cy="182" r="18" class="fillA"/>
<ellipse cx="313.7" cy="174.8" rx="4.5" ry="2.7" class="fillW nostroke"/>
<text x="321" y="188" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">2</tspan><tspan dy="-4">&#8203;</tspan></text>
<polygon transform="translate(0 -14)" points="314.0,176.0 307.0,178.1 310.5,184.5 304.1,181.0 302.0,188.0 299.9,181.0 293.5,184.5 297.0,178.1 290.0,176.0 297.0,173.9 293.5,167.5 299.9,171.0 302.0,164.0 304.1,171.0 310.5,167.5 307.0,173.9" style="fill:#ffd34d;stroke:#d9822b"/>
</g>
<g class="s3">
<text x="12" y="276" class="bn b tC" text-anchor="start">পরে</text>
<line x1="90" y1="306" x2="500" y2="306" class=""/>
<g>
<animateTransform attributeName="transform" type="translate" values="-25 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="300" cy="278" r="28" class="fillB"/>
<ellipse cx="290.2" cy="266.8" rx="7.0" ry="4.2" class="fillW nostroke"/>
<text x="300" y="283" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">1</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<line x1="332" y1="266" x2="372" y2="266" class="arrow thick sC "/>
<text x="352" y="254" class="lbl" text-anchor="middle">v<tspan dy="4" style="font-size:10px">1</tspan><tspan dy="-4">&#8203;</tspan></text>
<g>
<animateTransform attributeName="transform" type="translate" values="-40 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="400" cy="288" r="18" class="fillA"/>
<ellipse cx="393.7" cy="280.8" rx="4.5" ry="2.7" class="fillW nostroke"/>
<text x="400" y="293" class="lbl" text-anchor="middle">m<tspan dy="4" style="font-size:10px">2</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
<line x1="422" y1="280" x2="486" y2="280" class="arrow thick sC "/>
<text x="454" y="268" class="lbl" text-anchor="middle">v<tspan dy="4" style="font-size:10px">2</tspan><tspan dy="-4">&#8203;</tspan></text>
</g>
</svg>
:::

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $m_1,\ m_2$ | প্রথম ও দ্বিতীয় বস্তুর ভর | $\mathrm{kg}$ |
| $u_1,\ u_2$ | সংঘর্ষের **আগের** বেগ | $\mathrm{m/s}$ |
| $v_1,\ v_2$ | সংঘর্ষের **পরের** বেগ | $\mathrm{m/s}$ |

::: formula সমীকরণ ১: ভরবেগের সংরক্ষণশীলতা
$$m_1u_1 + m_2u_2 = m_1v_1 + m_2v_2$$
**শর্ত:** বাইরে থেকে কোনো বল দেওয়া হয়নি।
:::

অজানা রাশি দুটি ($v_1$, $v_2$), কিন্তু সমীকরণ একটি। একটি সমীকরণ থেকে দুটি অজানা বের করা যায় না, তাই আরেকটি সমীকরণ লাগবে। সেটি আসে শক্তির সংরক্ষণশীলতা থেকে। পরের অধ্যায়ে দেখবে, $m$ ভরের বস্তু $u$ বেগে চললে তার **গতিশক্তি** $\dfrac12mu^2$।

::: formula সমীকরণ ২: গতিশক্তির সংরক্ষণশীলতা
$$\frac12m_1u_1^2 + \frac12m_2u_2^2 = \frac12m_1v_1^2 + \frac12m_2v_2^2$$
**শর্ত:** সংঘর্ষে গতিশক্তি ছাড়া অন্য কোনো শক্তির (তাপ, শব্দ ইত্যাদি) আদান-প্রদান হয়নি ধরে নিতে হবে।
:::

::: compare ভরবেগ বনাম গতিশক্তি
| বৈশিষ্ট্য | ভরবেগ | গতিশক্তি |
|---|---|---|
| সূত্র | $mv$ | $\dfrac12mv^2$ |
| রাশির ধরন | ভেক্টর | স্কেলার |
| একক | $\mathrm{kg\,m/s}$ | $\mathrm{J}$ |
| ঋণাত্মক হতে পারে? | পারে, উল্টো দিকে গেলে | পারে না, কারণ বেগের বর্গ থাকে |
| বেগ দ্বিগুণ হলে | $2$ গুণ | $4$ গুণ |
| সংঘর্ষে কখন সংরক্ষিত | বাইরের বল না থাকলে | গতিশক্তি অন্য শক্তিতে না বদলালে |
:::

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ৭৩): $v_1$ ও $v_2$ এর মান বের করা
ভরবেগ ও শক্তির সংরক্ষণশীলতার সমীকরণ দুটি ব্যবহার করে সংঘর্ষের পরের বেগ $v_1$ ও $v_2$ নির্ণয় করো।

::: steps পরিকল্পনা
1. **গুছিয়ে লেখো:** দুটি সমীকরণেই $m_1$ এর পদ বাঁয়ে, $m_2$ এর পদ ডানে নাও।
2. **ভাগ করো:** শক্তির সমীকরণকে ভরবেগের সমীকরণ দিয়ে ভাগ করলে বর্গ চলে যায়।
3. **বসাও:** পাওয়া সহজ সম্পর্কটি ভরবেগের সমীকরণে বসিয়ে একটি অজানা সরাও।
:::

::: sol
**ধাপ ১: গুছিয়ে লেখা।** ভরবেগের সমীকরণ থেকে,
$$\begin{aligned}
m_1u_1 + m_2u_2 &= m_1v_1 + m_2v_2 \\
m_1u_1 - m_1v_1 &= m_2v_2 - m_2u_2 \\
m_1(u_1-v_1) &= m_2(v_2-u_2) \qquad\ldots(1)
\end{aligned}$$

শক্তির সমীকরণের উভয় পক্ষকে $2$ দিয়ে গুণ করে,
$$\begin{aligned}
m_1u_1^2 + m_2u_2^2 &= m_1v_1^2 + m_2v_2^2 \\
m_1(u_1^2-v_1^2) &= m_2(v_2^2-u_2^2) \qquad\ldots(2)
\end{aligned}$$

**ধাপ ২: ভাগ করা।** সংঘর্ষে বেগ বদলেছে, তাই $u_1-v_1\neq0$ এবং $v_2-u_2\neq 0$। (2) কে (1) দিয়ে ভাগ করে,
$$\begin{aligned}
\frac{m_1(u_1-v_1)(u_1+v_1)}{m_1(u_1-v_1)} &= \frac{m_2(v_2-u_2)(v_2+u_2)}{m_2(v_2-u_2)} \\
u_1+v_1 &= v_2+u_2 \qquad\ldots(3)
\end{aligned}$$

**ধাপ ৩: $v_1$ নির্ণয়।** (3) থেকে $v_2 = u_1+v_1-u_2$। এটি (1)-এ বসিয়ে,
$$\begin{aligned}
m_1(u_1-v_1) &= m_2(u_1+v_1-u_2-u_2) \\
m_1u_1 - m_1v_1 &= m_2u_1 + m_2v_1 - 2m_2u_2 \\
m_1u_1 - m_2u_1 + 2m_2u_2 &= m_1v_1 + m_2v_1 \\
(m_1-m_2)u_1 + 2m_2u_2 &= (m_1+m_2)v_1 \\
\therefore\ v_1 &= \frac{(m_1-m_2)u_1+2m_2u_2}{m_1+m_2}
\end{aligned}$$

**ধাপ ৪: $v_2$ নির্ণয়।** (3) থেকে $v_1 = v_2+u_2-u_1$। এটি (1)-এ বসিয়ে,
$$\begin{aligned}
m_1(u_1-v_2-u_2+u_1) &= m_2(v_2-u_2) \\
2m_1u_1 - m_1v_2 - m_1u_2 &= m_2v_2 - m_2u_2 \\
m_2u_2 - m_1u_2 + 2m_1u_1 &= m_1v_2 + m_2v_2 \\
(m_2-m_1)u_2 + 2m_1u_1 &= (m_1+m_2)v_2 \\
\therefore\ v_2 &= \frac{(m_2-m_1)u_2+2m_1u_1}{m_1+m_2}
\end{aligned}$$
:::
:::

::: formula সংঘর্ষের পরের বেগ
$$v_1 = \frac{(m_1-m_2)u_1+2m_2u_2}{m_1+m_2} \qquad\qquad v_2 = \frac{(m_2-m_1)u_2+2m_1u_1}{m_1+m_2}$$
:::

::: tip মনে রাখার কৌশল
- একটি সূত্র মুখস্থ রাখলেই চলে: $v_1$ এর সূত্রে সব $1$ কে $2$ আর সব $2$ কে $1$ করলে $v_2$ এর সূত্র পাবে।
- "নিজের ভর − অন্যের ভর, গুণ নিজের বেগ; যোগ $2\times$ অন্যের ভর $\times$ অন্যের বেগ; নিচে মোট ভর।"
- উত্তর যাচাই করতে $u_1+v_1 = u_2+v_2$ মেলে কি না দেখে নাও।
:::

::: example বাড়তি উদাহরণ ২: অসমান ভরের সংঘর্ষ
$2\,\mathrm{kg}$ ভরের একটি বস্তু $3\,\mathrm{m/s}$ বেগে গিয়ে $1\,\mathrm{kg}$ ভরের একটি স্থির বস্তুকে আঘাত করল। গতিশক্তি ছাড়া অন্য শক্তির আদান-প্রদান না হলে সংঘর্ষের পর কার বেগ কত? ভরবেগ ও গতিশক্তি মিলিয়ে দেখাও।

::: sol
**দেওয়া আছে:** $m_1=2\,\mathrm{kg}$, $u_1=3\,\mathrm{m/s}$; $m_2=1\,\mathrm{kg}$, $u_2=0$

**হিসাব:**
$$\begin{aligned}
v_1 &= \frac{(2-1)\times3+2\times1\times0}{2+1} = \frac33 = 1\,\mathrm{m/s} \\[4pt]
v_2 &= \frac{(1-2)\times0+2\times2\times3}{2+1} = \frac{12}{3} = 4\,\mathrm{m/s}
\end{aligned}$$

**যাচাই:**

| রাশি | সংঘর্ষের আগে | সংঘর্ষের পরে |
|---|---|---|
| মোট ভরবেগ | $2\times3+1\times0=6\,\mathrm{kg\,m/s}$ | $2\times1+1\times4=6\,\mathrm{kg\,m/s}$ |
| মোট গতিশক্তি | $\frac12\times2\times3^2+0=9\,\mathrm{J}$ | $\frac12\times2\times1^2+\frac12\times1\times4^2=9\,\mathrm{J}$ |

**উত্তর:** দুটিই একই দিকে চলে; $2\,\mathrm{kg}$ বস্তুর বেগ $1\,\mathrm{m/s}$, $1\,\mathrm{kg}$ বস্তুর বেগ $4\,\mathrm{m/s}$।
:::
:::

::: fig চিত্র: বাড়তি উদাহরণ ২-এ ভরবেগ ও গতিশক্তি ভাগ হয়ে যায়, কিন্তু মোট মান একই থাকে
<svg viewBox="0 0 520 262" width="520" class="anim">
<text x="130" y="22" class="bn b tB" text-anchor="middle">ভরবেগ (kg m/s)</text>
<text x="390" y="22" class="bn b tD" text-anchor="middle">গতিশক্তি (J)</text>
<line x1="40" y1="190" x2="230" y2="190" class="thick"/>
<line x1="295" y1="190" x2="490" y2="190" class="thick"/>
<g class="s1">
<rect x="65" y="58" width="54" height="132" rx="0" class="fillB"/>
<text x="92" y="129.0" class="num" text-anchor="middle">6</text>
</g>
<g class="s2">
<rect x="150" y="146" width="54" height="44" rx="0" class="fillB"/>
<text x="177" y="173.0" class="num" text-anchor="middle">2</text>
<rect x="150" y="58" width="54" height="88" rx="0" class="fillA"/>
<text x="177" y="107.0" class="num" text-anchor="middle">4</text>
</g>
<line x1="50" y1="58" x2="225" y2="58" class="dash hl"/>
<text x="140" y="48" class="bn" text-anchor="middle">মোট 6</text>
<g class="s3">
<rect x="320" y="57.997000000000014" width="54" height="132.003" rx="0" class="fillB"/>
<text x="347" y="128.9985" class="num" text-anchor="middle">9</text>
</g>
<g class="s4">
<rect x="410" y="175.333" width="54" height="14.667" rx="0" class="fillB"/>
<text x="437" y="187.66649999999998" class="num" text-anchor="middle">1</text>
<rect x="410" y="57.997" width="54" height="117.336" rx="0" class="fillA"/>
<text x="437" y="121.66499999999999" class="num" text-anchor="middle">8</text>
</g>
<line x1="305" y1="58" x2="485" y2="58" class="dash hl"/>
<text x="395" y="48" class="bn" text-anchor="middle">মোট 9</text>
<text x="92" y="210" class="bn" text-anchor="middle">আগে</text>
<text x="177" y="210" class="bn" text-anchor="middle">পরে</text>
<text x="347" y="210" class="bn" text-anchor="middle">আগে</text>
<text x="437" y="210" class="bn" text-anchor="middle">পরে</text>
<rect x="130" y="232" width="16" height="14" rx="2" class="fillB"/>
<text x="154" y="245" class="bn" text-anchor="start">2 kg বস্তুর</text>
<rect x="290" y="232" width="16" height="14" rx="2" class="fillA"/>
<text x="314" y="245" class="bn" text-anchor="start">1 kg বস্তুর</text>
</svg>
:::

::: example বাড়তি উদাহরণ ৩: গায়ে লেগে একসাথে চলা
$2\,\mathrm{kg}$ ভরের একটি মাটির দলা $6\,\mathrm{m/s}$ বেগে গিয়ে $1\,\mathrm{kg}$ ভরের একটি স্থির বস্তুর গায়ে আটকে গেল এবং দুটি একসাথে চলতে লাগল। তাদের বেগ কত? গতিশক্তি কি একই থাকল?

::: sol
আটকে যাওয়ায় দুটির বেগ একই, ধরি $v$। এখানে শুধু **ভরবেগের** সমীকরণ ব্যবহার করব, কারণ গতিশক্তি একই আছে কি না তা জানা নেই।
$$\begin{aligned}
m_1u_1+m_2u_2 &= (m_1+m_2)v \\
2\times6+1\times0 &= (2+1)v \\
v &= \frac{12}{3} = 4\,\mathrm{m/s}
\end{aligned}$$
আগের গতিশক্তি $\frac12\times2\times6^2 = 36\,\mathrm{J}$, পরের গতিশক্তি $\frac12\times3\times4^2 = 24\,\mathrm{J}$।

**উত্তর:** বেগ $4\,\mathrm{m/s}$। গতিশক্তি একই থাকেনি; $36-24=12\,\mathrm{J}$ তাপ, শব্দ ও আকৃতি বদলানোর কাজে গেছে। ভরবেগ কিন্তু ঠিকই সংরক্ষিত।
:::
:::

### সমান ভর হলে বেগ বিনিময়

$m_1 = m_2 = m$ বসালে সূত্র দুটি একেবারে সরল হয়ে যায়:

$$\begin{aligned}
v_1 &= \frac{(m-m)u_1+2mu_2}{m+m} = \frac{2mu_2}{2m} = u_2 \\[4pt]
v_2 &= \frac{(m-m)u_2+2mu_1}{m+m} = \frac{2mu_1}{2m} = u_1
\end{aligned}$$

অর্থাৎ **গতিশক্তি সংরক্ষিত থাকলে সমান ভরের দুটি বস্তু সংঘর্ষে নিজেদের বেগ অদলবদল করে নেয়।** দ্বিতীয়টি স্থির থাকলে ($u_2=0$) প্রথমটি থেমে যায় ($v_1=0$) আর দ্বিতীয়টি প্রথমটির বেগ নিয়ে ছুটে যায় ($v_2=u_1$)।

::: fig চিত্র: সমান ভরের দুটি মারবেল; A থেমে যায়, B তার বেগ নিয়ে বের হয়
<svg viewBox="0 0 520 250" width="520" class="anim">
<g class="s1">
<text x="12" y="52" class="bn b tA" text-anchor="start">আগে</text>
<line x1="90" y1="68" x2="410" y2="68" class=""/>
<g>
<animateTransform attributeName="transform" type="translate" values="-50 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="160" cy="50" r="18" class="fillB"/>
<ellipse cx="153.7" cy="42.8" rx="4.5" ry="2.7" class="fillW nostroke"/>
<text x="160" y="55" class="lbl" text-anchor="middle">A</text>
</g>
<line x1="182" y1="50" x2="236" y2="50" class="arrow thick sD "/>
<text x="209" y="40" class="lbl" text-anchor="middle">u</text>
<circle cx="290" cy="50" r="18" class="fillA"/>
<ellipse cx="283.7" cy="42.8" rx="4.5" ry="2.7" class="fillW nostroke"/>
<text x="290" y="55" class="lbl" text-anchor="middle">B</text>
<text x="420" y="55" class="bn" text-anchor="start">B স্থির</text>
</g>
<g class="s2">
<text x="12" y="132" class="bn b tB" text-anchor="start">সংঘর্ষ</text>
<line x1="90" y1="148" x2="410" y2="148" class=""/>
<circle cx="253" cy="130" r="18" class="fillB"/>
<ellipse cx="246.7" cy="122.8" rx="4.5" ry="2.7" class="fillW nostroke"/>
<text x="251" y="135" class="lbl" text-anchor="middle">A</text>
<circle cx="289" cy="130" r="18" class="fillA"/>
<ellipse cx="282.7" cy="122.8" rx="4.5" ry="2.7" class="fillW nostroke"/>
<text x="292" y="135" class="lbl" text-anchor="middle">B</text>
<polygon points="282.0,116.0 275.6,117.9 278.8,123.8 272.9,120.6 271.0,127.0 269.1,120.6 263.2,123.8 266.4,117.9 260.0,116.0 266.4,114.1 263.2,108.2 269.1,111.4 271.0,105.0 272.9,111.4 278.8,108.2 275.6,114.1" style="fill:#ffd34d;stroke:#d9822b"/>
</g>
<g class="s3">
<text x="12" y="212" class="bn b tC" text-anchor="start">পরে</text>
<line x1="90" y1="228" x2="410" y2="228" class=""/>
<circle cx="253" cy="210" r="18" class="fillB"/>
<ellipse cx="246.7" cy="202.8" rx="4.5" ry="2.7" class="fillW nostroke"/>
<text x="253" y="215" class="lbl" text-anchor="middle">A</text>
<g>
<animateTransform attributeName="transform" type="translate" values="-38 0;0 0;0 0" keyTimes="0;0.7;1" dur="2s" repeatCount="indefinite"/>
<circle cx="330" cy="210" r="18" class="fillA"/>
<ellipse cx="323.7" cy="202.8" rx="4.5" ry="2.7" class="fillW nostroke"/>
<text x="330" y="215" class="lbl" text-anchor="middle">B</text>
</g>
<line x1="352" y1="210" x2="406" y2="210" class="arrow thick sC "/>
<text x="379" y="200" class="lbl" text-anchor="middle">u</text>
<text x="420" y="215" class="bn" text-anchor="start">A থেমে গেল</text>
</g>
</svg>
:::

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ৭৪): দুটি মারবেলের পরীক্ষা
**যা করবে:** সমতল মসৃণ মেঝেতে একটি মারবেল স্থির রাখো। একই রকম আরেকটি মারবেলকে টোকা দাও, যেন সেটি সোজা গিয়ে স্থির মারবেলটিকে আঘাত করে।

::: sol
**যা দেখবে:** ছুটে আসা মারবেলটি থেমে যায়, আর স্থির মারবেলটি প্রায় একই বেগে বের হয়ে যায়।

**কেন:** দুটির ভর সমান, তাই বেগ বিনিময় হয়: $v_1=u_2=0$ এবং $v_2=u_1$।

**সিদ্ধান্ত:** প্রথম মারবেলের পুরো ভরবেগ দ্বিতীয়টিতে চলে গেছে; মোট ভরবেগ একই আছে।

**খেয়াল রেখো:** আঘাত সোজাসুজি না হলে বা মারবেল দুটি আলাদা মাপের হলে প্রথমটি পুরোপুরি থামবে না।
:::
:::

::: cards তিনটি বিশেষ অবস্থা ($u_2=0$)
- **সমান ভর**
  $v_1=0,\ v_2=u_1$। প্রথমটি থামে, দ্বিতীয়টি চলে।
- **খুব ভারী আঘাত করে খুব হালকাকে**
  $m_2\approx0$: $v_1\approx u_1,\ v_2\approx2u_1$। ভারীটির প্রায় কিছুই হয় না।
- **খুব হালকা আঘাত করে খুব ভারীকে**
  $m_1\approx0$: $v_1\approx-u_1,\ v_2\approx0$। হালকাটি একই দ্রুতিতে ফিরে আসে, যেমন দেয়ালে টেনিস বল।
:::
