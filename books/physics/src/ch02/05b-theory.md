### নিজে করো: দূরত্ব–সময় থেকে বেগ ও ত্বরণ

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ৫১-৫৪)
**কী করতে হবে:** টেবিল ২.০১-এর উপাত্ত গ্রাফ পেপারে বসিয়ে দূরত্ব–সময় লেখচিত্র আঁকো। তারপর সেখান থেকে বেগ–সময় এবং ত্বরণ–সময় লেখচিত্র বের করো।

**টেবিল ২.০১, প্রথম সেট**

| সময় ($\mathrm{s}$) | $0$ | $1$ | $2$ | $3$ | $4$ | $5$ |
|---|---|---|---|---|---|---|
| দূরত্ব ($\mathrm{m}$) | $0$ | $1$ | $4$ | $9$ | $16$ | $25$ |

**টেবিল ২.০১, দ্বিতীয় সেট**

| সময় ($\mathrm{s}$) | $0$ | $2$ | $4$ | $6$ | $8$ | $10$ |
|---|---|---|---|---|---|---|
| দূরত্ব ($\mathrm{m}$) | $0$ | $6$ | $24$ | $54$ | $96$ | $150$ |

**কী দেখা যাবে:** দুই সেটেই দূরত্ব–সময় বক্ররেখা, বেগ–সময় সরলরেখা, ত্বরণ–সময় অনুভূমিক রেখা।

**সিদ্ধান্ত:** শুধু দূরত্ব–সময় লেখচিত্র থেকেই যেকোনো সময়ের বেগ ও ত্বরণ বের করা যায়। লেখচিত্র যত নিখুঁত হবে, মানও তত সঠিক হবে।
:::

::: steps পুরো কাজের পাঁচ ধাপ
1. **বিন্দু বসাও:** অনুভূমিক অক্ষে সময়, উল্লম্ব অক্ষে দূরত্ব নিয়ে উপাত্তের বিন্দু বসাও।
2. **মসৃণ রেখা টানো:** বিন্দুগুলোর ভেতর দিয়ে খালি হাতে মসৃণ বক্ররেখা আঁকো, স্কেল দিয়ে ভাঙা ভাঙা রেখা নয়।
3. **গড় বেগ নাও:** পাশাপাশি দুটি সময়ের জন্য দূরত্বের পরিবর্তনকে সময়ের পরিবর্তন দিয়ে ভাগ করো।
4. **মাঝখানে বসাও:** প্রতিটি গড় বেগকে ঐ সময়টুকুর ঠিক মাঝামাঝি সময়ে বসিয়ে বেগ–সময় রেখা টানো।
5. **ত্বরণ নাও:** বেগ–সময় রেখার ঢাল বের করে ত্বরণ–সময় লেখচিত্র আঁকো।
:::

### প্রথম সেট: ধাপে ধাপে

আগে উপাত্তটা চোখে দেখো। প্রতি $1\,\mathrm{s}$ পরপর বস্তুটি কোথায় আছে, নিচের ছবিতে তা দেখানো হলো। সময়ের ফাঁক সমান, কিন্তু পথের ফাঁক বাড়ছে, অর্থাৎ বেগ বাড়ছে।

::: fig চিত্র: প্রথম সেটে প্রতি সেকেন্ড শেষে বস্তুর অবস্থান; প্রতি সেকেন্ডে পেরোনো পথ 1, 3, 5, 7, 9 m
<svg viewBox="0 0 520 150" width="520" class="anim">
<rect x="30" y="90" width="460" height="10" rx="2" class="fillGray sG"/>
<line x1="40" y1="100" x2="40" y2="107" class="axis"/><text x="40" y="122" class="num small" text-anchor="middle">0</text>
<line x1="128" y1="100" x2="128" y2="107" class="axis"/><text x="128" y="122" class="num small" text-anchor="middle">5</text>
<line x1="216" y1="100" x2="216" y2="107" class="axis"/><text x="216" y="122" class="num small" text-anchor="middle">10</text>
<line x1="304" y1="100" x2="304" y2="107" class="axis"/><text x="304" y="122" class="num small" text-anchor="middle">15</text>
<line x1="392" y1="100" x2="392" y2="107" class="axis"/><text x="392" y="122" class="num small" text-anchor="middle">20</text>
<line x1="480" y1="100" x2="480" y2="107" class="axis"/><text x="480" y="122" class="num small" text-anchor="middle">25</text>
<text x="260" y="142" class="bn" text-anchor="middle">দূরত্ব (m)</text>
<circle cx="40" cy="80" r="8" class="fillB sB s1"/><text x="40" y="62" class="num small tB s1" text-anchor="middle">0 s</text>
<circle cx="57.6" cy="80" r="8" class="fillB sB s3"/><text x="60.6" y="62" class="num small tB s3" text-anchor="middle">1 s</text>
<circle cx="110.4" cy="80" r="8" class="fillB sB s5"/><text x="110.4" y="62" class="num small tB s5" text-anchor="middle">2 s</text>
<circle cx="198.4" cy="80" r="8" class="fillB sB s7"/><text x="198.4" y="62" class="num small tB s7" text-anchor="middle">3 s</text>
<circle cx="321.6" cy="80" r="8" class="fillB sB s9"/><text x="321.6" y="62" class="num small tB s9" text-anchor="middle">4 s</text>
<circle cx="480" cy="80" r="8" class="fillB sB s11"/><text x="480" y="62" class="num small tB s11" text-anchor="middle">5 s</text>
<path d="M41 44 V38 H56.6 V44" class="sA thin s2" style="fill:none"/><text x="48.8" y="30" class="num small tA s2" text-anchor="middle">1 m</text>
<path d="M58.6 44 V38 H109.4 V44" class="sA thin s4" style="fill:none"/><text x="84" y="30" class="num small tA s4" text-anchor="middle">3 m</text>
<path d="M111.4 44 V38 H197.4 V44" class="sA thin s6" style="fill:none"/><text x="154.4" y="30" class="num small tA s6" text-anchor="middle">5 m</text>
<path d="M199.4 44 V38 H320.6 V44" class="sA thin s8" style="fill:none"/><text x="260" y="30" class="num small tA s8" text-anchor="middle">7 m</text>
<path d="M322.6 44 V38 H479 V44" class="sA thin s10" style="fill:none"/><text x="400.8" y="30" class="num small tA s10" text-anchor="middle">9 m</text>
</svg>
:::

#### ধাপ ১: না-মাপা সময়ের দূরত্ব পড়া

মাপ আছে শুধু পূর্ণ সেকেন্ডের। কিন্তু মসৃণ রেখাটি আঁকা হয়ে গেলে $0$ থেকে $5\,\mathrm{s}$-এর ভেতরের যেকোনো সময়ের দূরত্ব পড়া যায়। যেমন $2.5\,\mathrm{s}$ থেকে সোজা উপরে উঠে রেখায় পৌঁছে বাঁ দিকে গেলে পাওয়া যায় প্রায় $6.25\,\mathrm{m}$।

::: fig চিত্র: লেখচিত্র থেকে 2.5 s-এর দূরত্ব পড়া এবং 3 s থেকে 4 s-এর গড় বেগ বের করা
<svg viewBox="0 0 520 290" width="460" class="anim">
<line x1="156" y1="24" x2="156" y2="244" class="grid"/><line x1="232" y1="24" x2="232" y2="244" class="grid"/><line x1="308" y1="24" x2="308" y2="244" class="grid"/><line x1="384" y1="24" x2="384" y2="244" class="grid"/><line x1="460" y1="24" x2="460" y2="244" class="grid"/><line x1="80" y1="200" x2="460" y2="200" class="grid"/><line x1="80" y1="156" x2="460" y2="156" class="grid"/><line x1="80" y1="112" x2="460" y2="112" class="grid"/><line x1="80" y1="68" x2="460" y2="68" class="grid"/><line x1="80" y1="24" x2="460" y2="24" class="grid"/>
<line x1="80" y1="244" x2="476" y2="244" class="axis arrow"/><line x1="80" y1="244" x2="80" y2="10" class="axis arrow"/>
<line x1="80" y1="244" x2="80" y2="248" class="axis"/><text x="80" y="262" class="num small" text-anchor="middle">0</text><line x1="156" y1="244" x2="156" y2="248" class="axis"/><text x="156" y="262" class="num small" text-anchor="middle">1</text><line x1="232" y1="244" x2="232" y2="248" class="axis"/><text x="232" y="262" class="num small" text-anchor="middle">2</text><line x1="308" y1="244" x2="308" y2="248" class="axis"/><text x="308" y="262" class="num small" text-anchor="middle">3</text><line x1="384" y1="244" x2="384" y2="248" class="axis"/><text x="384" y="262" class="num small" text-anchor="middle">4</text><line x1="460" y1="244" x2="460" y2="248" class="axis"/><text x="460" y="262" class="num small" text-anchor="middle">5</text>
<line x1="76" y1="200" x2="80" y2="200" class="axis"/><text x="72" y="204" class="num small" text-anchor="end">5</text><line x1="76" y1="156" x2="80" y2="156" class="axis"/><text x="72" y="160" class="num small" text-anchor="end">10</text><line x1="76" y1="112" x2="80" y2="112" class="axis"/><text x="72" y="116" class="num small" text-anchor="end">15</text><line x1="76" y1="68" x2="80" y2="68" class="axis"/><text x="72" y="72" class="num small" text-anchor="end">20</text><line x1="76" y1="24" x2="80" y2="24" class="axis"/><text x="72" y="28" class="num small" text-anchor="end">25</text>
<text x="270" y="280" class="bn" text-anchor="middle">সময় (s)</text>
<text x="28" y="134" class="bn" text-anchor="middle" transform="rotate(-90 28 134)">দূরত্ব (m)</text>
<path d="M80 244 L89.5 243.9 L99 243.4 L108.5 242.8 L118 241.8 L127.5 240.6 L137 239.1 L146.5 237.3 L156 235.2 L165.5 232.9 L175 230.2 L184.5 227.4 L194 224.2 L203.5 220.8 L213 217.1 L222.5 213.1 L232 208.8 L241.5 204.3 L251 199.4 L260.5 194.4 L270 189 L279.5 183.4 L289 177.4 L298.5 171.3 L308 164.8 L317.5 158.1 L327 151.1 L336.5 143.8 L346 136.2 L355.5 128.4 L365 120.2 L374.5 111.9 L384 103.2 L393.5 94.3 L403 85.1 L412.5 75.6 L422 65.8 L431.5 55.8 L441 45.4 L450.5 34.9 L460 24" class="sA thick draw s1" pathLength="1"/>
<circle cx="80" cy="244" r="4.5" class="fillW sA s1"/><circle cx="156" cy="235.2" r="4.5" class="fillW sA s1"/><circle cx="232" cy="208.8" r="4.5" class="fillW sA s1"/><circle cx="308" cy="164.8" r="4.5" class="fillW sA s1"/><circle cx="384" cy="103.2" r="4.5" class="fillW sA s1"/><circle cx="460" cy="24" r="4.5" class="fillW sA s1"/>
<line x1="270" y1="244" x2="270" y2="189" class="dash sD s2"/><line x1="270" y1="189" x2="80" y2="189" class="dash sD s3"/><circle cx="270" cy="189" r="3.5" class="fillRed sR s2"/>
<text x="163.6" y="181" class="bn tD s3" text-anchor="middle">2.5 s-এ 6.25 m</text>
<line x1="308" y1="164.8" x2="384" y2="103.2" class="sB thick s4"/>
<line x1="308" y1="164.8" x2="384" y2="164.8" class="dash sB s5"/><line x1="384" y1="164.8" x2="384" y2="103.2" class="dash sB s5"/>
<text x="346" y="180.8" class="num tB s5" text-anchor="middle">1 s</text>
<text x="390" y="139" class="num tB s5" text-anchor="start">7 m</text>
<rect x="175" y="34" width="158" height="42" rx="6" class="fillB sB s6"/><text x="254" y="52" class="bn small tB s6" text-anchor="middle">3–4 s-এর গড় বেগ</text><text x="254" y="69" class="num small tB s6" text-anchor="middle">7 m ÷ 1 s = 7 m/s</text>
</svg>
:::

#### ধাপ ২: বেগ বের করা

বেগ হলো অবস্থানের পরিবর্তনের হার। প্রথম দুটি ফাঁকের জন্য:

$$\begin{aligned}
0\text{ থেকে }1\,\mathrm{s}:\quad v &= \frac{(1-0)\,\mathrm{m}}{(1-0)\,\mathrm{s}} = 1\,\mathrm{m/s} \\[4pt]
1\text{ থেকে }2\,\mathrm{s}:\quad v &= \frac{(4-1)\,\mathrm{m}}{(2-1)\,\mathrm{s}} = 3\,\mathrm{m/s}
\end{aligned}$$

বাকিগুলোও একই নিয়মে:

| সময়ের ফাঁক ($\mathrm{s}$) | দূরত্বের পরিবর্তন ($\mathrm{m}$) | গড় বেগ ($\mathrm{m/s}$) | বসবে যে সময়ে ($\mathrm{s}$) |
|---|---|---|---|
| $0$ – $1$ | $1-0=1$ | $1$ | $0.5$ |
| $1$ – $2$ | $4-1=3$ | $3$ | $1.5$ |
| $2$ – $3$ | $9-4=5$ | $5$ | $2.5$ |
| $3$ – $4$ | $16-9=7$ | $7$ | $3.5$ |
| $4$ – $5$ | $25-16=9$ | $9$ | $4.5$ |

::: concept গড় বেগ মাঝখানে বসাই কেন?
সমত্বরণে বেগ সমান হারে বাড়ে। তাই কোনো সময়ের প্রথম অর্ধেকে বেগ গড়ের চেয়ে যতটা কম থাকে, পরের অর্ধেকে ঠিক ততটাই বেশি হয়। গড় মানটি হুবহু আসল বেগ হয় ঠিক **মাঝের মুহূর্তে**। যেমন $1\,\mathrm{s}$-এ বেগ $2\,\mathrm{m/s}$ আর $2\,\mathrm{s}$-এ $4\,\mathrm{m/s}$; গড় $3\,\mathrm{m/s}$, আর $1.5\,\mathrm{s}$-এর বেগও $3\,\mathrm{m/s}$।
:::

পাঁচটি বিন্দু বসালে দেখা যায়, সবগুলো প্রায় একটি সরলরেখায় পড়ে। রেখাটি টেনে নিলে যেকোনো সময়ের বেগ পড়া যায়; যেমন $3\,\mathrm{s}$-এ বেগ $6\,\mathrm{m/s}$।

#### ধাপ ৩: ত্বরণ বের করা

ত্বরণ হলো বেগের পরিবর্তনের হার, অর্থাৎ বেগ–সময় রেখার ঢাল। রেখা থেকে $2\,\mathrm{s}$-এ বেগ $4\,\mathrm{m/s}$ এবং $3\,\mathrm{s}$-এ $6\,\mathrm{m/s}$, তাই

$$a = \frac{(6-4)\,\mathrm{m/s}}{(3-2)\,\mathrm{s}} = 2\,\mathrm{m/s^2}$$

সরলরেখার ঢাল সব জায়গায় সমান, তাই যেখানেই হিসাব করো ত্বরণ $2\,\mathrm{m/s^2}$-ই পাবে। ত্বরণ–সময় লেখচিত্র তাই অনুভূমিক রেখা।

::: fig চিত্র ২.০৯: একই সময়-অক্ষে প্রথম সেটের দূরত্ব, বেগ ও ত্বরণের লেখচিত্র; ভাঙা রেখাটি 3 s মুহূর্ত দেখাচ্ছে
<svg viewBox="0 0 500 576" width="430" class="anim">
<line x1="133" y1="28" x2="133" y2="208" class="grid"/><line x1="170" y1="28" x2="170" y2="208" class="grid"/><line x1="207" y1="28" x2="207" y2="208" class="grid"/><line x1="244" y1="28" x2="244" y2="208" class="grid"/><line x1="281" y1="28" x2="281" y2="208" class="grid"/><line x1="318" y1="28" x2="318" y2="208" class="grid"/><line x1="355" y1="28" x2="355" y2="208" class="grid"/><line x1="392" y1="28" x2="392" y2="208" class="grid"/><line x1="429" y1="28" x2="429" y2="208" class="grid"/><line x1="466" y1="28" x2="466" y2="208" class="grid"/><line x1="96" y1="148" x2="466" y2="148" class="grid"/><line x1="96" y1="88" x2="466" y2="88" class="grid"/><line x1="96" y1="28" x2="466" y2="28" class="grid"/>
<line x1="96" y1="208" x2="482" y2="208" class="axis arrow"/><line x1="96" y1="208" x2="96" y2="14" class="axis arrow"/>
<line x1="96" y1="208" x2="96" y2="212" class="axis"/><text x="96" y="226" class="num small" text-anchor="middle">0</text><line x1="170" y1="208" x2="170" y2="212" class="axis"/><text x="170" y="226" class="num small" text-anchor="middle">1</text><line x1="244" y1="208" x2="244" y2="212" class="axis"/><text x="244" y="226" class="num small" text-anchor="middle">2</text><line x1="318" y1="208" x2="318" y2="212" class="axis"/><text x="318" y="226" class="num small" text-anchor="middle">3</text><line x1="392" y1="208" x2="392" y2="212" class="axis"/><text x="392" y="226" class="num small" text-anchor="middle">4</text><line x1="466" y1="208" x2="466" y2="212" class="axis"/><text x="466" y="226" class="num small" text-anchor="middle">5</text>
<line x1="92" y1="148" x2="96" y2="148" class="axis"/><text x="88" y="152" class="num small" text-anchor="end">10</text><line x1="92" y1="88" x2="96" y2="88" class="axis"/><text x="88" y="92" class="num small" text-anchor="end">20</text><line x1="92" y1="28" x2="96" y2="28" class="axis"/><text x="88" y="32" class="num small" text-anchor="end">30</text>
<text x="38" y="118" class="bn" text-anchor="middle" transform="rotate(-90 38 118)">দূরত্ব (m)</text>
<line x1="133" y1="248" x2="133" y2="388" class="grid"/><line x1="170" y1="248" x2="170" y2="388" class="grid"/><line x1="207" y1="248" x2="207" y2="388" class="grid"/><line x1="244" y1="248" x2="244" y2="388" class="grid"/><line x1="281" y1="248" x2="281" y2="388" class="grid"/><line x1="318" y1="248" x2="318" y2="388" class="grid"/><line x1="355" y1="248" x2="355" y2="388" class="grid"/><line x1="392" y1="248" x2="392" y2="388" class="grid"/><line x1="429" y1="248" x2="429" y2="388" class="grid"/><line x1="466" y1="248" x2="466" y2="388" class="grid"/><line x1="96" y1="318" x2="466" y2="318" class="grid"/><line x1="96" y1="248" x2="466" y2="248" class="grid"/>
<line x1="96" y1="388" x2="482" y2="388" class="axis arrow"/><line x1="96" y1="388" x2="96" y2="234" class="axis arrow"/>
<line x1="96" y1="388" x2="96" y2="392" class="axis"/><text x="96" y="406" class="num small" text-anchor="middle">0</text><line x1="170" y1="388" x2="170" y2="392" class="axis"/><text x="170" y="406" class="num small" text-anchor="middle">1</text><line x1="244" y1="388" x2="244" y2="392" class="axis"/><text x="244" y="406" class="num small" text-anchor="middle">2</text><line x1="318" y1="388" x2="318" y2="392" class="axis"/><text x="318" y="406" class="num small" text-anchor="middle">3</text><line x1="392" y1="388" x2="392" y2="392" class="axis"/><text x="392" y="406" class="num small" text-anchor="middle">4</text><line x1="466" y1="388" x2="466" y2="392" class="axis"/><text x="466" y="406" class="num small" text-anchor="middle">5</text>
<line x1="92" y1="318" x2="96" y2="318" class="axis"/><text x="88" y="322" class="num small" text-anchor="end">5</text><line x1="92" y1="248" x2="96" y2="248" class="axis"/><text x="88" y="252" class="num small" text-anchor="end">10</text>
<text x="38" y="318" class="bn" text-anchor="middle" transform="rotate(-90 38 318)">বেগ (m/s)</text>
<line x1="133" y1="428" x2="133" y2="528" class="grid"/><line x1="170" y1="428" x2="170" y2="528" class="grid"/><line x1="207" y1="428" x2="207" y2="528" class="grid"/><line x1="244" y1="428" x2="244" y2="528" class="grid"/><line x1="281" y1="428" x2="281" y2="528" class="grid"/><line x1="318" y1="428" x2="318" y2="528" class="grid"/><line x1="355" y1="428" x2="355" y2="528" class="grid"/><line x1="392" y1="428" x2="392" y2="528" class="grid"/><line x1="429" y1="428" x2="429" y2="528" class="grid"/><line x1="466" y1="428" x2="466" y2="528" class="grid"/><line x1="96" y1="478" x2="466" y2="478" class="grid"/><line x1="96" y1="428" x2="466" y2="428" class="grid"/>
<line x1="96" y1="528" x2="482" y2="528" class="axis arrow"/><line x1="96" y1="528" x2="96" y2="414" class="axis arrow"/>
<line x1="96" y1="528" x2="96" y2="532" class="axis"/><text x="96" y="546" class="num small" text-anchor="middle">0</text><line x1="170" y1="528" x2="170" y2="532" class="axis"/><text x="170" y="546" class="num small" text-anchor="middle">1</text><line x1="244" y1="528" x2="244" y2="532" class="axis"/><text x="244" y="546" class="num small" text-anchor="middle">2</text><line x1="318" y1="528" x2="318" y2="532" class="axis"/><text x="318" y="546" class="num small" text-anchor="middle">3</text><line x1="392" y1="528" x2="392" y2="532" class="axis"/><text x="392" y="546" class="num small" text-anchor="middle">4</text><line x1="466" y1="528" x2="466" y2="532" class="axis"/><text x="466" y="546" class="num small" text-anchor="middle">5</text>
<line x1="92" y1="478" x2="96" y2="478" class="axis"/><text x="88" y="482" class="num small" text-anchor="end">2</text><line x1="92" y1="428" x2="96" y2="428" class="axis"/><text x="88" y="432" class="num small" text-anchor="end">4</text>
<text x="281" y="564" class="bn" text-anchor="middle">সময় (s)</text>
<text x="38" y="478" class="bn" text-anchor="middle" transform="rotate(-90 38 478)">ত্বরণ (m/s²)</text>
<circle cx="170" cy="202" r="4.5" class="fillA sA s1"/><text x="161" y="195" class="num tA s1" text-anchor="end">1</text>
<circle cx="244" cy="184" r="4.5" class="fillA sA s2"/><text x="235" y="177" class="num tA s2" text-anchor="end">4</text>
<circle cx="318" cy="154" r="4.5" class="fillA sA s3"/><text x="309" y="147" class="num tA s3" text-anchor="end">9</text>
<circle cx="392" cy="112" r="4.5" class="fillA sA s4"/><text x="383" y="105" class="num tA s4" text-anchor="end">16</text>
<circle cx="466" cy="58" r="4.5" class="fillA sA s5"/><text x="457" y="51" class="num tA s5" text-anchor="end">25</text>
<path d="M96 208 L105.2 207.9 L114.5 207.6 L123.8 207.2 L133 206.5 L142.2 205.7 L151.5 204.6 L160.8 203.4 L170 202 L179.2 200.4 L188.5 198.6 L197.8 196.7 L207 194.5 L216.2 192.2 L225.5 189.6 L234.8 186.9 L244 184 L253.2 180.9 L262.5 177.6 L271.8 174.2 L281 170.5 L290.2 166.7 L299.5 162.6 L308.8 158.4 L318 154 L327.2 149.4 L336.5 144.6 L345.8 139.7 L355 134.5 L364.2 129.2 L373.5 123.6 L382.8 117.9 L392 112 L401.2 105.9 L410.5 99.6 L419.8 93.2 L429 86.5 L438.2 79.7 L447.5 72.6 L456.8 65.4 L466 58" class="sA thick draw s6" pathLength="1"/>
<circle cx="133" cy="374" r="4.5" class="fillB sB s7"/><text x="124" y="367" class="num tB s7" text-anchor="end">1</text>
<circle cx="207" cy="346" r="4.5" class="fillB sB s8"/><text x="198" y="339" class="num tB s8" text-anchor="end">3</text>
<circle cx="281" cy="318" r="4.5" class="fillB sB s9"/><text x="272" y="311" class="num tB s9" text-anchor="end">5</text>
<circle cx="355" cy="290" r="4.5" class="fillB sB s10"/><text x="346" y="283" class="num tB s10" text-anchor="end">7</text>
<circle cx="429" cy="262" r="4.5" class="fillB sB s11"/><text x="420" y="255" class="num tB s11" text-anchor="end">9</text>
<line x1="96" y1="388" x2="466" y2="248" class="sB thick draw s12" pathLength="1"/>
<circle cx="170" cy="478" r="4.5" class="fillC sC s13"/><text x="164" y="469" class="num tC s13" text-anchor="end">2</text>
<circle cx="244" cy="478" r="4.5" class="fillC sC s13"/><text x="238" y="469" class="num tC s13" text-anchor="end">2</text>
<circle cx="318" cy="478" r="4.5" class="fillC sC s13"/><text x="312" y="469" class="num tC s13" text-anchor="end">2</text>
<circle cx="392" cy="478" r="4.5" class="fillC sC s13"/><text x="386" y="469" class="num tC s13" text-anchor="end">2</text>
<line x1="96" y1="478" x2="466" y2="478" class="sC thick draw s14" pathLength="1"/>
<line x1="318" y1="154" x2="318" y2="208" class="dash sD thin s15"/><line x1="318" y1="231" x2="318" y2="388" class="dash sD thin s15"/><line x1="318" y1="411" x2="318" y2="528" class="dash sD thin s15"/><circle cx="318" cy="304" r="3.5" class="fillRed sR s15"/><text x="326" y="320" class="bn small tD s15" text-anchor="start">3 s-এ 6 m/s</text>
</svg>
:::

::: tip সমীকরণ দিয়ে মিলিয়ে নাও
স্থির অবস্থা থেকে $a=2\,\mathrm{m/s^2}$ হলে $s=\dfrac12at^2=t^2$ এবং $v=at=2t$। তাই $s$ হয় $0, 1, 4, 9, 16, 25$; $2.5\,\mathrm{s}$-এ $s=6.25\,\mathrm{m}$; $3\,\mathrm{s}$-এ $v=6\,\mathrm{m/s}$। লেখচিত্র আর সমীকরণ একই কথা বলছে।
:::

#### এক মুহূর্তের বেগ: স্পর্শক দিয়ে যাচাই

বক্ররেখার ঢাল প্রতি বিন্দুতে আলাদা। কোনো একটি মুহূর্তের বেগ সরাসরি পেতে চাইলে ঐ বিন্দুতে রেখাটিকে শুধু ছুঁয়ে যায় এমন একটি সরলরেখা (**স্পর্শক**, tangent) টেনে তার ঢাল নাও। এই বাড়তি পদ্ধতিতেও $3\,\mathrm{s}$-এর বেগ $6\,\mathrm{m/s}$ আসে।

::: fig চিত্র: 3 s বিন্দুতে স্পর্শকের ঢাল; স্পর্শকটি 1.5 s থেকে 4.5 s-এ 18 m ওঠে
<svg viewBox="0 0 520 290" width="460" class="anim">
<line x1="156" y1="24" x2="156" y2="244" class="grid"/><line x1="232" y1="24" x2="232" y2="244" class="grid"/><line x1="308" y1="24" x2="308" y2="244" class="grid"/><line x1="384" y1="24" x2="384" y2="244" class="grid"/><line x1="460" y1="24" x2="460" y2="244" class="grid"/><line x1="80" y1="200" x2="460" y2="200" class="grid"/><line x1="80" y1="156" x2="460" y2="156" class="grid"/><line x1="80" y1="112" x2="460" y2="112" class="grid"/><line x1="80" y1="68" x2="460" y2="68" class="grid"/><line x1="80" y1="24" x2="460" y2="24" class="grid"/>
<line x1="80" y1="244" x2="476" y2="244" class="axis arrow"/><line x1="80" y1="244" x2="80" y2="10" class="axis arrow"/>
<line x1="80" y1="244" x2="80" y2="248" class="axis"/><text x="80" y="262" class="num small" text-anchor="middle">0</text><line x1="156" y1="244" x2="156" y2="248" class="axis"/><text x="156" y="262" class="num small" text-anchor="middle">1</text><line x1="232" y1="244" x2="232" y2="248" class="axis"/><text x="232" y="262" class="num small" text-anchor="middle">2</text><line x1="308" y1="244" x2="308" y2="248" class="axis"/><text x="308" y="262" class="num small" text-anchor="middle">3</text><line x1="384" y1="244" x2="384" y2="248" class="axis"/><text x="384" y="262" class="num small" text-anchor="middle">4</text><line x1="460" y1="244" x2="460" y2="248" class="axis"/><text x="460" y="262" class="num small" text-anchor="middle">5</text>
<line x1="76" y1="200" x2="80" y2="200" class="axis"/><text x="72" y="204" class="num small" text-anchor="end">5</text><line x1="76" y1="156" x2="80" y2="156" class="axis"/><text x="72" y="160" class="num small" text-anchor="end">10</text><line x1="76" y1="112" x2="80" y2="112" class="axis"/><text x="72" y="116" class="num small" text-anchor="end">15</text><line x1="76" y1="68" x2="80" y2="68" class="axis"/><text x="72" y="72" class="num small" text-anchor="end">20</text><line x1="76" y1="24" x2="80" y2="24" class="axis"/><text x="72" y="28" class="num small" text-anchor="end">25</text>
<text x="270" y="280" class="bn" text-anchor="middle">সময় (s)</text>
<text x="28" y="134" class="bn" text-anchor="middle" transform="rotate(-90 28 134)">দূরত্ব (m)</text>
<path d="M80 244 L89.5 243.9 L99 243.4 L108.5 242.8 L118 241.8 L127.5 240.6 L137 239.1 L146.5 237.3 L156 235.2 L165.5 232.9 L175 230.2 L184.5 227.4 L194 224.2 L203.5 220.8 L213 217.1 L222.5 213.1 L232 208.8 L241.5 204.3 L251 199.4 L260.5 194.4 L270 189 L279.5 183.4 L289 177.4 L298.5 171.3 L308 164.8 L317.5 158.1 L327 151.1 L336.5 143.8 L346 136.2 L355.5 128.4 L365 120.2 L374.5 111.9 L384 103.2 L393.5 94.3 L403 85.1 L412.5 75.6 L422 65.8 L431.5 55.8 L441 45.4 L450.5 34.9 L460 24" class="sA thick draw s1" pathLength="1"/>
<circle cx="80" cy="244" r="4.5" class="fillW sA s1"/><circle cx="156" cy="235.2" r="4.5" class="fillW sA s1"/><circle cx="232" cy="208.8" r="4.5" class="fillW sA s1"/><circle cx="308" cy="164.8" r="4.5" class="fillW sA s1"/><circle cx="384" cy="103.2" r="4.5" class="fillW sA s1"/><circle cx="460" cy="24" r="4.5" class="fillW sA s1"/>
<circle cx="308" cy="164.8" r="5" class="fillRed sR s2"/>
<line x1="194" y1="244" x2="444.8" y2="69.8" class="sB thick draw s3" pathLength="1"/>
<text x="452.8" y="75.8" class="bn tB s3" text-anchor="start">স্পর্শক</text>
<line x1="194" y1="244" x2="422" y2="244" class="dash sB s4"/><line x1="422" y1="244" x2="422" y2="85.6" class="dash sB s4"/>
<text x="277.6" y="236" class="num tB s4" text-anchor="middle">3 s</text>
<text x="428" y="173.6" class="num tB s4" text-anchor="start">18 m</text>
<rect x="125.6" y="40" width="170" height="42" rx="6" class="fillB sB s5"/><text x="210.6" y="58" class="bn small tB s5" text-anchor="middle">3 s মুহূর্তের বেগ</text><text x="210.6" y="75" class="num small tB s5" text-anchor="middle">18 m ÷ 3 s = 6 m/s</text>
</svg>
:::

### দ্বিতীয় সেট: সম্পূর্ণ সমাধান

::: example টেবিল ২.০১-এর দ্বিতীয় সেট (পাঠ্যবই পৃষ্ঠা ৫৪)
দ্বিতীয় সেটের উপাত্ত দিয়ে লেখচিত্র এঁকে বেগ ও ত্বরণ বের করো।

::: sol
**দেওয়া আছে:** $0, 2, 4, 6, 8, 10\,\mathrm{s}$ সময়ে দূরত্ব যথাক্রমে $0, 6, 24, 54, 96, 150\,\mathrm{m}$।

**নির্ণেয়:** বেগ–সময় ও ত্বরণ–সময় লেখচিত্র, এবং ত্বরণ $a$।

**সূত্র:** $v=\dfrac{s_2-s_1}{t_2-t_1}$, $\quad a=\dfrac{v_2-v_1}{t_2-t_1}$

**বেগ:** এখানে প্রতিটি ফাঁক $2\,\mathrm{s}$, তাই দূরত্বের পরিবর্তনকে $2$ দিয়ে ভাগ করতে হবে।

| সময়ের ফাঁক ($\mathrm{s}$) | দূরত্বের পরিবর্তন ($\mathrm{m}$) | গড় বেগ ($\mathrm{m/s}$) | বসবে যে সময়ে ($\mathrm{s}$) |
|---|---|---|---|
| $0$ – $2$ | $6-0=6$ | $6\div2=3$ | $1$ |
| $2$ – $4$ | $24-6=18$ | $18\div2=9$ | $3$ |
| $4$ – $6$ | $54-24=30$ | $30\div2=15$ | $5$ |
| $6$ – $8$ | $96-54=42$ | $42\div2=21$ | $7$ |
| $8$ – $10$ | $150-96=54$ | $54\div2=27$ | $9$ |

বিন্দুগুলো একটি সরলরেখায় পড়ে, আর রেখাটি পেছনে বাড়ালে মূলবিন্দু দিয়ে যায়। অর্থাৎ বস্তুটি স্থির অবস্থা থেকে চলা শুরু করেছে।

**ত্বরণ:** $1\,\mathrm{s}$ ও $3\,\mathrm{s}$-এর বেগ নিয়ে

$$a=\frac{(9-3)\,\mathrm{m/s}}{(3-1)\,\mathrm{s}}=\frac{6}{2}\,\mathrm{m/s^2}=3\,\mathrm{m/s^2}$$

অন্য দুটি বিন্দু নিলেও একই মান আসে: $\dfrac{27-21}{9-7}=3\,\mathrm{m/s^2}$।

**মিলিয়ে দেখা:** $s=\dfrac12at^2=\dfrac12\times3\times10^2=150\,\mathrm{m}$, যা টেবিলের শেষ মানের সমান।

**উত্তর:** $1, 3, 5, 7, 9\,\mathrm{s}$-এ বেগ যথাক্রমে $3, 9, 15, 21, 27\,\mathrm{m/s}$ এবং ত্বরণ সব সময় $3\,\mathrm{m/s^2}$।
:::
:::

::: fig চিত্র: দ্বিতীয় সেটের দূরত্ব, বেগ ও ত্বরণের লেখচিত্র; ভাঙা রেখাটি 6 s মুহূর্ত দেখাচ্ছে
<svg viewBox="0 0 500 576" width="430" class="anim">
<line x1="133" y1="28" x2="133" y2="208" class="grid"/><line x1="170" y1="28" x2="170" y2="208" class="grid"/><line x1="207" y1="28" x2="207" y2="208" class="grid"/><line x1="244" y1="28" x2="244" y2="208" class="grid"/><line x1="281" y1="28" x2="281" y2="208" class="grid"/><line x1="318" y1="28" x2="318" y2="208" class="grid"/><line x1="355" y1="28" x2="355" y2="208" class="grid"/><line x1="392" y1="28" x2="392" y2="208" class="grid"/><line x1="429" y1="28" x2="429" y2="208" class="grid"/><line x1="466" y1="28" x2="466" y2="208" class="grid"/><line x1="96" y1="148" x2="466" y2="148" class="grid"/><line x1="96" y1="88" x2="466" y2="88" class="grid"/><line x1="96" y1="28" x2="466" y2="28" class="grid"/>
<line x1="96" y1="208" x2="482" y2="208" class="axis arrow"/><line x1="96" y1="208" x2="96" y2="14" class="axis arrow"/>
<line x1="96" y1="208" x2="96" y2="212" class="axis"/><text x="96" y="226" class="num small" text-anchor="middle">0</text><line x1="170" y1="208" x2="170" y2="212" class="axis"/><text x="170" y="226" class="num small" text-anchor="middle">2</text><line x1="244" y1="208" x2="244" y2="212" class="axis"/><text x="244" y="226" class="num small" text-anchor="middle">4</text><line x1="318" y1="208" x2="318" y2="212" class="axis"/><text x="318" y="226" class="num small" text-anchor="middle">6</text><line x1="392" y1="208" x2="392" y2="212" class="axis"/><text x="392" y="226" class="num small" text-anchor="middle">8</text><line x1="466" y1="208" x2="466" y2="212" class="axis"/><text x="466" y="226" class="num small" text-anchor="middle">10</text>
<line x1="92" y1="148" x2="96" y2="148" class="axis"/><text x="88" y="152" class="num small" text-anchor="end">50</text><line x1="92" y1="88" x2="96" y2="88" class="axis"/><text x="88" y="92" class="num small" text-anchor="end">100</text><line x1="92" y1="28" x2="96" y2="28" class="axis"/><text x="88" y="32" class="num small" text-anchor="end">150</text>
<text x="38" y="118" class="bn" text-anchor="middle" transform="rotate(-90 38 118)">দূরত্ব (m)</text>
<line x1="133" y1="248" x2="133" y2="388" class="grid"/><line x1="170" y1="248" x2="170" y2="388" class="grid"/><line x1="207" y1="248" x2="207" y2="388" class="grid"/><line x1="244" y1="248" x2="244" y2="388" class="grid"/><line x1="281" y1="248" x2="281" y2="388" class="grid"/><line x1="318" y1="248" x2="318" y2="388" class="grid"/><line x1="355" y1="248" x2="355" y2="388" class="grid"/><line x1="392" y1="248" x2="392" y2="388" class="grid"/><line x1="429" y1="248" x2="429" y2="388" class="grid"/><line x1="466" y1="248" x2="466" y2="388" class="grid"/><line x1="96" y1="341.3" x2="466" y2="341.3" class="grid"/><line x1="96" y1="294.7" x2="466" y2="294.7" class="grid"/><line x1="96" y1="248" x2="466" y2="248" class="grid"/>
<line x1="96" y1="388" x2="482" y2="388" class="axis arrow"/><line x1="96" y1="388" x2="96" y2="234" class="axis arrow"/>
<line x1="96" y1="388" x2="96" y2="392" class="axis"/><text x="96" y="406" class="num small" text-anchor="middle">0</text><line x1="170" y1="388" x2="170" y2="392" class="axis"/><text x="170" y="406" class="num small" text-anchor="middle">2</text><line x1="244" y1="388" x2="244" y2="392" class="axis"/><text x="244" y="406" class="num small" text-anchor="middle">4</text><line x1="318" y1="388" x2="318" y2="392" class="axis"/><text x="318" y="406" class="num small" text-anchor="middle">6</text><line x1="392" y1="388" x2="392" y2="392" class="axis"/><text x="392" y="406" class="num small" text-anchor="middle">8</text><line x1="466" y1="388" x2="466" y2="392" class="axis"/><text x="466" y="406" class="num small" text-anchor="middle">10</text>
<line x1="92" y1="341.3" x2="96" y2="341.3" class="axis"/><text x="88" y="345.3" class="num small" text-anchor="end">10</text><line x1="92" y1="294.7" x2="96" y2="294.7" class="axis"/><text x="88" y="298.7" class="num small" text-anchor="end">20</text><line x1="92" y1="248" x2="96" y2="248" class="axis"/><text x="88" y="252" class="num small" text-anchor="end">30</text>
<text x="38" y="318" class="bn" text-anchor="middle" transform="rotate(-90 38 318)">বেগ (m/s)</text>
<line x1="133" y1="428" x2="133" y2="528" class="grid"/><line x1="170" y1="428" x2="170" y2="528" class="grid"/><line x1="207" y1="428" x2="207" y2="528" class="grid"/><line x1="244" y1="428" x2="244" y2="528" class="grid"/><line x1="281" y1="428" x2="281" y2="528" class="grid"/><line x1="318" y1="428" x2="318" y2="528" class="grid"/><line x1="355" y1="428" x2="355" y2="528" class="grid"/><line x1="392" y1="428" x2="392" y2="528" class="grid"/><line x1="429" y1="428" x2="429" y2="528" class="grid"/><line x1="466" y1="428" x2="466" y2="528" class="grid"/><line x1="96" y1="478" x2="466" y2="478" class="grid"/><line x1="96" y1="428" x2="466" y2="428" class="grid"/>
<line x1="96" y1="528" x2="482" y2="528" class="axis arrow"/><line x1="96" y1="528" x2="96" y2="414" class="axis arrow"/>
<line x1="96" y1="528" x2="96" y2="532" class="axis"/><text x="96" y="546" class="num small" text-anchor="middle">0</text><line x1="170" y1="528" x2="170" y2="532" class="axis"/><text x="170" y="546" class="num small" text-anchor="middle">2</text><line x1="244" y1="528" x2="244" y2="532" class="axis"/><text x="244" y="546" class="num small" text-anchor="middle">4</text><line x1="318" y1="528" x2="318" y2="532" class="axis"/><text x="318" y="546" class="num small" text-anchor="middle">6</text><line x1="392" y1="528" x2="392" y2="532" class="axis"/><text x="392" y="546" class="num small" text-anchor="middle">8</text><line x1="466" y1="528" x2="466" y2="532" class="axis"/><text x="466" y="546" class="num small" text-anchor="middle">10</text>
<line x1="92" y1="478" x2="96" y2="478" class="axis"/><text x="88" y="482" class="num small" text-anchor="end">3</text><line x1="92" y1="428" x2="96" y2="428" class="axis"/><text x="88" y="432" class="num small" text-anchor="end">6</text>
<text x="281" y="564" class="bn" text-anchor="middle">সময় (s)</text>
<text x="38" y="478" class="bn" text-anchor="middle" transform="rotate(-90 38 478)">ত্বরণ (m/s²)</text>
<circle cx="170" cy="200.8" r="4.5" class="fillA sA s1"/><text x="161" y="193.8" class="num tA s1" text-anchor="end">6</text>
<circle cx="244" cy="179.2" r="4.5" class="fillA sA s2"/><text x="235" y="172.2" class="num tA s2" text-anchor="end">24</text>
<circle cx="318" cy="143.2" r="4.5" class="fillA sA s3"/><text x="309" y="136.2" class="num tA s3" text-anchor="end">54</text>
<circle cx="392" cy="92.8" r="4.5" class="fillA sA s4"/><text x="383" y="85.8" class="num tA s4" text-anchor="end">96</text>
<circle cx="466" cy="28" r="4.5" class="fillA sA s5"/><text x="457" y="21" class="num tA s5" text-anchor="end">150</text>
<path d="M96 208 L105.2 207.9 L114.5 207.6 L123.8 207 L133 206.2 L142.2 205.2 L151.5 203.9 L160.8 202.5 L170 200.8 L179.2 198.9 L188.5 196.8 L197.8 194.4 L207 191.8 L216.2 189 L225.5 185.9 L234.8 182.7 L244 179.2 L253.2 175.5 L262.5 171.6 L271.8 167.4 L281 163 L290.2 158.4 L299.5 153.6 L308.8 148.5 L318 143.2 L327.2 137.7 L336.5 131.9 L345.8 126 L355 119.8 L364.2 113.4 L373.5 106.8 L382.8 99.9 L392 92.8 L401.2 85.5 L410.5 77.9 L419.8 70.2 L429 62.2 L438.2 54 L447.5 45.6 L456.8 36.9 L466 28" class="sA thick draw s6" pathLength="1"/>
<circle cx="133" cy="374" r="4.5" class="fillB sB s7"/><text x="124" y="367" class="num tB s7" text-anchor="end">3</text>
<circle cx="207" cy="346" r="4.5" class="fillB sB s8"/><text x="198" y="339" class="num tB s8" text-anchor="end">9</text>
<circle cx="281" cy="318" r="4.5" class="fillB sB s9"/><text x="272" y="311" class="num tB s9" text-anchor="end">15</text>
<circle cx="355" cy="290" r="4.5" class="fillB sB s10"/><text x="346" y="283" class="num tB s10" text-anchor="end">21</text>
<circle cx="429" cy="262" r="4.5" class="fillB sB s11"/><text x="420" y="255" class="num tB s11" text-anchor="end">27</text>
<line x1="96" y1="388" x2="466" y2="248" class="sB thick draw s12" pathLength="1"/>
<circle cx="170" cy="478" r="4.5" class="fillC sC s13"/><text x="164" y="469" class="num tC s13" text-anchor="end">3</text>
<circle cx="244" cy="478" r="4.5" class="fillC sC s13"/><text x="238" y="469" class="num tC s13" text-anchor="end">3</text>
<circle cx="318" cy="478" r="4.5" class="fillC sC s13"/><text x="312" y="469" class="num tC s13" text-anchor="end">3</text>
<circle cx="392" cy="478" r="4.5" class="fillC sC s13"/><text x="386" y="469" class="num tC s13" text-anchor="end">3</text>
<line x1="96" y1="478" x2="466" y2="478" class="sC thick draw s14" pathLength="1"/>
<line x1="318" y1="143.2" x2="318" y2="208" class="dash sD thin s15"/><line x1="318" y1="231" x2="318" y2="388" class="dash sD thin s15"/><line x1="318" y1="411" x2="318" y2="528" class="dash sD thin s15"/><circle cx="318" cy="304" r="3.5" class="fillRed sR s15"/><text x="326" y="320" class="bn small tD s15" text-anchor="start">6 s-এ 18 m/s</text>
</svg>
:::

::: warn দ্বিতীয় সেটে যে দুটি ভুল বেশি হয়
- সময়ের ফাঁক $1\,\mathrm{s}$ নয়, $2\,\mathrm{s}$। $2$ দিয়ে ভাগ না করলে সব বেগ দ্বিগুণ হয়ে যাবে।
- $0$ – $2\,\mathrm{s}$-এর গড় বেগ বসবে $1\,\mathrm{s}$-এ, $2\,\mathrm{s}$-এ নয়।
:::

::: compare দুই সেট পাশাপাশি
| বিষয় | প্রথম সেট | দ্বিতীয় সেট |
|---|---|---|
| উপাত্তের সময়-ফাঁক | $1\,\mathrm{s}$ | $2\,\mathrm{s}$ |
| মোট সময় ও দূরত্ব | $5\,\mathrm{s}$, $25\,\mathrm{m}$ | $10\,\mathrm{s}$, $150\,\mathrm{m}$ |
| ত্বরণ | $2\,\mathrm{m/s^2}$ | $3\,\mathrm{m/s^2}$ |
| বেগের সমীকরণ | $v=2t$ | $v=3t$ |
| দূরত্বের সমীকরণ | $s=t^2$ | $s=1.5\,t^2$ |
| বেগ–সময় রেখা | কম খাড়া | বেশি খাড়া |
:::
