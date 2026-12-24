### মূল যখন পূর্ণসংখ্যা নয়: আসন্ন মান

::: example উদাহরণ ৩৫
লেখচিত্রের সাহায্যে $x^2-2x-1=0$ এর সমাধান করো।

::: sol
প্রদত্ত সমীকরণ $x^2-2x-1=0 \ \cdots(1)$

ধরি, $y=x^2-2x-1 \ \cdots(2)$

$-\dfrac{b}{2a}=\dfrac22=1$; তাই $1$ এর দুই পাশে $0.5$ করে সরে মান নিই। যেমন $x=-0.5$ হলে $y=0.25+1-1=0.25$।

| $x$ | $-1$ | $-0.5$ | $0$ | $0.5$ | $1$ | $1.5$ | $2$ | $2.5$ | $3$ |
|---|---|---|---|---|---|---|---|---|---|
| $y$ | $2$ | $0.25$ | $-1$ | $-1.75$ | $-2$ | $-1.75$ | $-1$ | $0.25$ | $2$ |

উভয় অক্ষে ছকের প্রতি ঘরকে $1$ একক ধরে বিন্দুগুলো স্থাপন করি এবং মসৃণ বক্ররেখায় যোগ করি।

::: fig চিত্র: $y=x^2-2x-1$ এর লেখ $x$-অক্ষকে $-0.4$ ও $2.4$ এর কাছে ছেদ করে
<svg viewBox="0 0 364 416" width="380" class="anim">
<line x1="26" y1="390" x2="26" y2="26" class="grid"/>
<line x1="78" y1="390" x2="78" y2="26" class="grid"/>
<line x1="130" y1="390" x2="130" y2="26" class="grid"/>
<line x1="182" y1="390" x2="182" y2="26" class="grid"/>
<line x1="234" y1="390" x2="234" y2="26" class="grid"/>
<line x1="286" y1="390" x2="286" y2="26" class="grid"/>
<line x1="338" y1="390" x2="338" y2="26" class="grid"/>
<line x1="26" y1="390" x2="338" y2="390" class="grid"/>
<line x1="26" y1="338" x2="338" y2="338" class="grid"/>
<line x1="26" y1="286" x2="338" y2="286" class="grid"/>
<line x1="26" y1="234" x2="338" y2="234" class="grid"/>
<line x1="26" y1="182" x2="338" y2="182" class="grid"/>
<line x1="26" y1="130" x2="338" y2="130" class="grid"/>
<line x1="26" y1="78" x2="338" y2="78" class="grid"/>
<line x1="26" y1="26" x2="338" y2="26" class="grid"/>
<line x1="26" y1="234" x2="352" y2="234" class="axis arrow s1"/>
<line x1="130" y1="390" x2="130" y2="12" class="axis arrow s1"/>
<text x="354" y="252" class="lbl s1" text-anchor="middle">X</text>
<text x="116" y="20" class="lbl s1" text-anchor="middle">Y</text>
<text x="141" y="249" class="lbl s1" text-anchor="middle">O</text>
<text x="87" y="134" class="num small s2" text-anchor="start">(−1, 2)</text>
<circle cx="78" cy="130" r="3" class="dot s2"/>
<text x="95" y="218" class="num small s3" text-anchor="end">(−0.5, 0.25)</text>
<circle cx="104" cy="221" r="3" class="dot s3"/>
<text x="121" y="290" class="num small s4" text-anchor="end">(0, −1)</text>
<circle cx="130" cy="286" r="3" class="dot s4"/>
<text x="120" y="345" class="num small s5" text-anchor="end">(0.5, −1.75)</text>
<line x1="122" y1="340" x2="152" y2="327" class="thin s5"/>
<circle cx="156" cy="325" r="3" class="dot s5"/>
<text x="182" y="358" class="num small s6" text-anchor="middle">(1, −2)</text>
<circle cx="182" cy="338" r="3" class="dot s6"/>
<text x="217" y="330" class="num small s7" text-anchor="start">(1.5, −1.75)</text>
<circle cx="208" cy="325" r="3" class="dot s7"/>
<text x="243" y="290" class="num small s8" text-anchor="start">(2, −1)</text>
<circle cx="234" cy="286" r="3" class="dot s8"/>
<text x="269" y="218" class="num small s9" text-anchor="start">(2.5, 0.25)</text>
<circle cx="260" cy="221" r="3" class="dot s9"/>
<text x="277" y="134" class="num small s10" text-anchor="end">(3, 2)</text>
<circle cx="286" cy="130" r="3" class="dot s10"/>
<path d="M65.0 74.8 Q182.0 601.2 299.0 74.8" pathLength="1" class="draw aux thick s11"/>
<circle cx="108.5" cy="234.0" r="7" class="hl s12"/>
<text x="96.46" y="254" class="num b tB s12" text-anchor="end">(−0.4, 0)</text>
<circle cx="255.5" cy="234.0" r="7" class="hl s12"/>
<text x="267.54" y="254" class="num b tB s12" text-anchor="start">(2.4, 0)</text>
</svg>
:::

সারণিতে কোথাও $y=0$ আসেনি, তবু মূল কোথায় আছে তা বোঝা যায়:

- $x=-0.5$ এ $y$ ধনাত্মক, $x=0$ তে ঋণাত্মক। তাই এর মাঝে একটি মূল।
- $x=2$ এ $y$ ঋণাত্মক, $x=2.5$ এ ধনাত্মক। তাই এর মাঝে আরেকটি মূল।

লেখ থেকে পড়া যায়, ছেদবিন্দু দুটি প্রায় $(-0.4,\,0)$ ও $(2.4,\,0)$।

**যাচাই:** সূত্র থেকে $x=\dfrac{2\pm\sqrt{4+4}}{2}=1\pm\sqrt2$, অর্থাৎ $x\approx-0.414$ ও $x\approx2.414$।

**উত্তর:** $x=-0.4$ (আসন্ন), $x=2.4$ (আসন্ন)
:::
:::

::: tip মানটা আরও নিখুঁত করতে চাইলে
যেখানে $y$ এর চিহ্ন বদলায়, শুধু সেই ছোট অংশটুকু বড় করে আঁকো। যেমন $x=2.41$ এ $y=-0.0119$ আর $x=2.42$ এ $y=0.0164$। তাই মূলটি $2.41$ ও $2.42$ এর মাঝে।
:::

::: fig চিত্র: ছেদবিন্দুর কাছের অংশ বড় করে দেখা (দেখার সুবিধার জন্য দুই অক্ষের স্কেল আলাদা)
<svg viewBox="0 0 440 175" width="420" class="anim">
<line x1="90" y1="15" x2="90" y2="160" class="grid"/>
<line x1="210" y1="15" x2="210" y2="160" class="grid"/>
<line x1="330" y1="15" x2="330" y2="160" class="grid"/>
<line x1="15" y1="90" x2="430" y2="90" class="axis arrow s1"/>
<text x="428" y="108" class="lbl s1" text-anchor="middle">X</text>
<text x="90" y="172" class="num small s1" text-anchor="middle">2.40</text>
<text x="210" y="172" class="num small s1" text-anchor="middle">2.41</text>
<text x="330" y="172" class="num small s1" text-anchor="middle">2.42</text>
<path d="M78.0 154.2 Q249.0 94.4 420.0 33.4" pathLength="1" class="draw aux thick s2"/>
<circle cx="210.0" cy="107.8" r="3" class="dot s3"/><text x="220.0" y="123.8" class="num small s3" text-anchor="start">(2.41, −0.0119)</text>
<circle cx="330.0" cy="65.4" r="3" class="dot s3"/><text x="320.0" y="59.4" class="num small s3" text-anchor="end">(2.42, 0.0164)</text>
<circle cx="260.6" cy="90" r="7" class="hl s4"/><text x="272.6" y="108" class="num b tB s4">≈ 2.414</text></svg>
:::

::: warn "আসন্ন" কথাটি বাদ দিয়ো না
$x=2.4$ বসালে $y=5.76-4.8-1=-0.04$, ঠিক $0$ নয়। ছবি থেকে পড়া মান সাধারণত আসন্ন, তাই পূর্ণসংখ্যার মূল হলে সমীকরণে বসিয়ে যাচাই করো, আর না মিললে পাশে **(আসন্ন)** লেখো।
:::

### $a$ ঋণাত্মক হলে: উল্টানো পরাবৃত্ত

::: example উদাহরণ ৩৬
$-x^2+3x-2=0$ এর মূল দুটি লেখচিত্রের সাহায্যে নির্ণয় করো।

::: sol
প্রদত্ত সমীকরণ $-x^2+3x-2=0 \ \cdots(1)$

ধরি, $y=-x^2+3x-2 \ \cdots(2)$

$-\dfrac{b}{2a}=-\dfrac{3}{2\cdot(-1)}=1.5$; তাই $1.5$ এর দুই পাশে মান নিই। যেমন $x=0.5$ হলে $y=-0.25+1.5-2=-0.75$।

| $x$ | $0$ | $0.5$ | $1$ | $1.5$ | $2$ | $2.5$ | $3$ |
|---|---|---|---|---|---|---|---|
| $y$ | $-2$ | $-0.75$ | $0$ | $0.25$ | $0$ | $-0.75$ | $-2$ |

উভয় অক্ষে ছকের প্রতি ঘরকে $1$ একক ধরে বিন্দুগুলো স্থাপন করি এবং মসৃণ বক্ররেখায় যোগ করি।

::: fig চিত্র: $y=-x^2+3x-2$ এর লেখ নিচের দিকে খোলা; $x$-অক্ষকে $(1,0)$ ও $(2,0)$ বিন্দুতে ছেদ করে
<svg viewBox="0 0 382 316" width="390" class="anim">
<line x1="26" y1="290" x2="26" y2="26" class="grid"/>
<line x1="92" y1="290" x2="92" y2="26" class="grid"/>
<line x1="158" y1="290" x2="158" y2="26" class="grid"/>
<line x1="224" y1="290" x2="224" y2="26" class="grid"/>
<line x1="290" y1="290" x2="290" y2="26" class="grid"/>
<line x1="356" y1="290" x2="356" y2="26" class="grid"/>
<line x1="26" y1="290" x2="356" y2="290" class="grid"/>
<line x1="26" y1="224" x2="356" y2="224" class="grid"/>
<line x1="26" y1="158" x2="356" y2="158" class="grid"/>
<line x1="26" y1="92" x2="356" y2="92" class="grid"/>
<line x1="26" y1="26" x2="356" y2="26" class="grid"/>
<line x1="26" y1="92" x2="370" y2="92" class="axis arrow s1"/>
<line x1="92" y1="290" x2="92" y2="12" class="axis arrow s1"/>
<text x="372" y="110" class="lbl s1" text-anchor="middle">X</text>
<text x="78" y="20" class="lbl s1" text-anchor="middle">Y</text>
<text x="82" y="107" class="lbl s1" text-anchor="middle">O</text>
<text x="83" y="228" class="num small s2" text-anchor="end">(0, −2)</text>
<circle cx="92" cy="224" r="3" class="dot s2"/>
<text x="136" y="146.5" class="num small s3" text-anchor="start">(0.5, −0.75)</text>
<circle cx="125" cy="141.5" r="3" class="dot s3"/>
<text x="191" y="65.5" class="num small s4" text-anchor="middle">(1.5, 0.25)</text>
<circle cx="191" cy="75.5" r="3" class="dot s4"/>
<text x="266" y="145.5" class="num small s5" text-anchor="start">(2.5, −0.75)</text>
<circle cx="257" cy="141.5" r="3" class="dot s5"/>
<text x="299" y="228" class="num small s6" text-anchor="start">(3, −2)</text>
<circle cx="290" cy="224" r="3" class="dot s6"/>
<path d="M78.8 266.2 Q191.0 -115.2 303.2 266.2" pathLength="1" class="draw aux thick s7"/>
<circle cx="158.0" cy="92.0" r="7" class="hl s8"/>
<text x="150" y="80" class="num b tB s8" text-anchor="end">(1, 0)</text>
<circle cx="224.0" cy="92.0" r="7" class="hl s8"/>
<text x="232" y="80" class="num b tB s8" text-anchor="start">(2, 0)</text>
</svg>
:::

লেখচিত্রটি $x$-অক্ষকে $(1,\,0)$ ও $(2,\,0)$ বিন্দুতে ছেদ করেছে।

**যাচাই:** $-1+3-2=0$ এবং $-4+6-2=0$।

**উত্তর:** $x=1,\ x=2$
:::
:::

::: warn $-x^2$ আর $(-x)^2$ এক নয়
$x=3$ হলে $-x^2=-9$, কিন্তু $(-x)^2=9$। আগে বর্গ করো, তারপর ঋণচিহ্ন বসাও। এই ভুলে পুরো সারণিই নষ্ট হয়।
:::

### লেখ যখন $x$-অক্ষ ছোঁয়ই না

::: example নিজে দেখো: বাস্তব মূল নেই
লেখচিত্রের সাহায্যে দেখাও যে, $x^2-2x+3=0$ এর কোনো বাস্তব মূল নেই।

::: sol
ধরি, $y=x^2-2x+3$। $-\dfrac{b}{2a}=\dfrac22=1$, তাই $1$ কে মাঝে রাখি।

| $x$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|
| $y$ | $6$ | $3$ | $2$ | $3$ | $6$ |

উভয় অক্ষে ছকের প্রতি ঘরকে $1$ একক ধরে বিন্দুগুলো স্থাপন করি এবং মসৃণ বক্ররেখায় যোগ করি।

::: fig চিত্র: $y=x^2-2x+3$ এর লেখ পুরোটাই $x$-অক্ষের উপরে
<svg viewBox="0 0 280 356" width="280" class="anim">
<line x1="26" y1="330" x2="26" y2="26" class="grid"/>
<line x1="64" y1="330" x2="64" y2="26" class="grid"/>
<line x1="102" y1="330" x2="102" y2="26" class="grid"/>
<line x1="140" y1="330" x2="140" y2="26" class="grid"/>
<line x1="178" y1="330" x2="178" y2="26" class="grid"/>
<line x1="216" y1="330" x2="216" y2="26" class="grid"/>
<line x1="254" y1="330" x2="254" y2="26" class="grid"/>
<line x1="26" y1="330" x2="254" y2="330" class="grid"/>
<line x1="26" y1="292" x2="254" y2="292" class="grid"/>
<line x1="26" y1="254" x2="254" y2="254" class="grid"/>
<line x1="26" y1="216" x2="254" y2="216" class="grid"/>
<line x1="26" y1="178" x2="254" y2="178" class="grid"/>
<line x1="26" y1="140" x2="254" y2="140" class="grid"/>
<line x1="26" y1="102" x2="254" y2="102" class="grid"/>
<line x1="26" y1="64" x2="254" y2="64" class="grid"/>
<line x1="26" y1="26" x2="254" y2="26" class="grid"/>
<line x1="26" y1="292" x2="268" y2="292" class="axis arrow s1"/>
<line x1="102" y1="330" x2="102" y2="12" class="axis arrow s1"/>
<text x="270" y="310" class="lbl s1" text-anchor="middle">X</text>
<text x="88" y="20" class="lbl s1" text-anchor="middle">Y</text>
<text x="92" y="307" class="lbl s1" text-anchor="middle">O</text>
<text x="56" y="68" class="num small s2" text-anchor="end">(−1, 6)</text>
<circle cx="64" cy="64" r="3" class="dot s2"/>
<text x="93" y="182" class="num small s3" text-anchor="end">(0, 3)</text>
<circle cx="102" cy="178" r="3" class="dot s3"/>
<text x="140" y="207" class="num small s4" text-anchor="middle">(1, 2)</text>
<circle cx="140" cy="216" r="3" class="dot s4"/>
<text x="187" y="182" class="num small s5" text-anchor="start">(2, 3)</text>
<circle cx="178" cy="178" r="3" class="dot s5"/>
<text x="207" y="68" class="num small s6" text-anchor="end">(3, 6)</text>
<circle cx="216" cy="64" r="3" class="dot s6"/>
<path d="M58.3 40.3 Q140.0 391.7 221.7 40.3" pathLength="1" class="draw aux thick s7"/>
</svg>
:::

লেখটির সবচেয়ে নিচের বিন্দু $(1,\,2)$। এটিও $x$-অক্ষের $2$ একক উপরে, তাই লেখটি $x$-অক্ষকে কোথাও ছেদ বা স্পর্শ করে না।

**যাচাই:** $x^2-2x+3=(x-1)^2+2\geq2$, অর্থাৎ $y$ কখনো $0$ হয় না। আবার নিশ্চায়ক $(-2)^2-4\cdot1\cdot3=-8<0$।

**উত্তর:** সমীকরণটির কোনো বাস্তব মূল নেই। (দেখানো হলো)
:::
:::

### নিশ্চায়ক ও লেখচিত্র: একই কথা দুই ভাষায়

উদাহরণগুলো পাশাপাশি রাখলে দুটি বিষয় চোখে পড়ে। $a$ এর চিহ্ন ঠিক করে পরাবৃত্তের **মুখ** কোন দিকে, আর নিশ্চায়ক $D=b^2-4ac$ ঠিক করে লেখটি $x$-অক্ষকে **কয়বার** ছোঁবে।

::: fig চিত্র: $a$ এর চিহ্ন ও নিশ্চায়কভেদে $y=ax^2+bx+c$ এর লেখ
<svg viewBox="0 0 560 345" width="540" class="anim">
<rect x="27" y="6" width="166" height="44" rx="6" class="fillA"/>
<text x="110" y="24" class="num b" text-anchor="middle">D &gt; 0</text><text x="110" y="42" class="bn small" text-anchor="middle">দুই বিন্দুতে ছেদ</text>
<rect x="207" y="6" width="166" height="44" rx="6" class="fillC"/>
<text x="290" y="24" class="num b" text-anchor="middle">D = 0</text><text x="290" y="42" class="bn small" text-anchor="middle">এক বিন্দুতে স্পর্শ</text>
<rect x="387" y="6" width="166" height="44" rx="6" class="fillB"/>
<text x="470" y="24" class="num b" text-anchor="middle">D &lt; 0</text><text x="470" y="42" class="bn small" text-anchor="middle">ছেদও নেই, স্পর্শও নেই</text>
<line x1="35" y1="135" x2="185" y2="135" class="axis"/>
<path d="M60 103 Q110 223 160 103" pathLength="1" class="draw thick aux s2"/>
<circle cx="75.8" cy="135" r="3.5" class="dot s2"/>
<circle cx="144.2" cy="135" r="3.5" class="dot s2"/>
<line x1="215" y1="135" x2="365" y2="135" class="axis"/>
<path d="M240 80 Q290 190 340 80" pathLength="1" class="draw thick aux s3"/>
<circle cx="290.0" cy="135" r="3.5" class="dot s3"/>
<line x1="395" y1="135" x2="545" y2="135" class="axis"/>
<path d="M420 70 Q470 160 520 70" pathLength="1" class="draw thick aux s4"/>
<text x="4" y="123" class="num b">a &gt; 0</text>
<line x1="35" y1="245" x2="185" y2="245" class="axis"/>
<path d="M60 277 Q110 157 160 277" pathLength="1" class="draw thick hl s5"/>
<circle cx="75.8" cy="245" r="3.5" class="dot s5"/>
<circle cx="144.2" cy="245" r="3.5" class="dot s5"/>
<line x1="215" y1="245" x2="365" y2="245" class="axis"/>
<path d="M240 300 Q290 190 340 300" pathLength="1" class="draw thick hl s6"/>
<circle cx="290.0" cy="245" r="3.5" class="dot s6"/>
<line x1="395" y1="245" x2="545" y2="245" class="axis"/>
<path d="M420 310 Q470 220 520 310" pathLength="1" class="draw thick hl s7"/>
<text x="4" y="233" class="num b">a &lt; 0</text>
<text x="290" y="336" class="bn small" text-anchor="middle">অনুভূমিক রেখাটি X-অক্ষ; মোটা বিন্দুগুলো বাস্তব মূল দেখায়</text>
</svg>
:::

::: compare নিশ্চায়ক দেখে লেখ চেনা
| বৈশিষ্ট্য | $D>0$ | $D=0$ | $D<0$ |
|---|---|---|---|
| লেখ ও $x$-অক্ষ | দুই বিন্দুতে ছেদ | এক বিন্দুতে স্পর্শ | ছেদ বা স্পর্শ নেই |
| মূল | বাস্তব ও অসমান | বাস্তব ও সমান | বাস্তব মূল নেই |
| $a>0$ হলে শীর্ষবিন্দু | অক্ষের নিচে | ঠিক অক্ষে | অক্ষ থেকে উঁচুতে |
| $a<0$ হলে শীর্ষবিন্দু | অক্ষ থেকে উঁচুতে | ঠিক অক্ষে | অক্ষের নিচে |
| উদাহরণ | ৩৩, ৩৫, ৩৬ | ৩৪ | $x^2-2x+3=0$ |
:::

::: cards পরাবৃত্তের মুখ
- **$a>0$: ঊর্ধ্বমুখী**
  বাটির মতো, উপরের দিকে খোলা। শীর্ষবিন্দু সবচেয়ে **নিচের** বিন্দু। যেমন $y=x^2-5x+4$
- **$a<0$: নিম্নমুখী**
  উল্টানো বাটির মতো, নিচের দিকে খোলা। শীর্ষবিন্দু সবচেয়ে **উপরের** বিন্দু। যেমন $y=-x^2+3x-2$
:::

**কেন এমন হয়?** আগের পূর্ণবর্গ রূপ থেকে শীর্ষবিন্দুতে $y=-\dfrac{D}{4a}$। ধরো $a>0$, অর্থাৎ লেখটি উপরের দিকে খোলা।

- $D>0$ হলে শীর্ষবিন্দু $x$-অক্ষের নিচে; সেখান থেকে দুই বাহু উঠতে গিয়ে অক্ষকে দুবার কাটে।
- $D=0$ হলে শীর্ষবিন্দু ঠিক অক্ষের উপর; তাই স্পর্শ।
- $D<0$ হলে শীর্ষবিন্দু অক্ষ থেকে উঁচুতে, আর লেখ সেখান থেকে শুধু উপরেই ওঠে; তাই অক্ষের নাগাল পায় না।

$a<0$ হলে পুরো ছবিটি উল্টে যায়, কিন্তু ছেদের সংখ্যা একই থাকে।

::: tip আঁকার আগেই ফল অনুমান করো
$D$ আর $a$ দেখে আগে ভেবে নাও লেখটি কেমন হবে। যেমন উদাহরণ ৩৬ এ $a=-1<0$ এবং $D=9-8=1>0$; তাই নিচের দিকে খোলা, দুই বিন্দুতে ছেদ। আঁকা ছবি এর সাথে না মিললে সারণি আবার দেখো।
:::
