### ভাগশেষ উপপাদ্যের ধারণা

এখান থেকে আমরা শুধু $x$ এই **এক চলকের বহুপদী** নিয়ে কাজ করব। প্রশ্নটি হলো: পুরো ভাগ না করেই কি ভাগশেষ বলা যায়? আগে দুটি উদাহরণে ভাগ করে দেখি, তারপর নিয়মটি ধরব।

::: example উদাহরণ ৪
$P(x)=x^2-5x+6$ কে $(x-4)$ দিয়ে ভাগ করো এবং দেখাও যে ভাগশেষ $P(4)$ এর সমান।

::: sol
::: fig চিত্র: $x^2-5x+6$ কে $x-4$ দিয়ে ভাগ
<svg viewBox="0 0 390 190" width="380" class="anim">
<text x="80" y="34" class="num big " text-anchor="end"><tspan class="lbl">x</tspan> − 4</text>
<path d="M90 17 q8 11 0 24"/>
<text x="134" y="34" class="num big " text-anchor="end"><tspan class="lbl">x</tspan><tspan dy="-6" class="num small">2</tspan></text>
<text x="188" y="34" class="num big " text-anchor="end">− 5<tspan class="lbl">x</tspan></text>
<text x="232" y="34" class="num big " text-anchor="end">+ 6</text>
<path d="M248 17 q-8 11 0 24"/>
<text x="258" y="34" class="num big tC s1" text-anchor="start"><tspan class="lbl">x</tspan></text>
<text x="272" y="34" class="num big tC s4" text-anchor="start">− 1</text>
<text x="320" y="34" class="bn small tC s1" text-anchor="start">ভাগফল</text>
<text x="134" y="66" class="num big tA s2" text-anchor="end"><tspan class="lbl">x</tspan><tspan dy="-6" class="num small">2</tspan></text>
<text x="188" y="66" class="num big tA s2" text-anchor="end">− 4<tspan class="lbl">x</tspan></text>
<line x1="110" y1="76" x2="236" y2="76" class="s3"/>
<text x="188" y="102" class="num big s3" text-anchor="end">− <tspan class="lbl">x</tspan></text>
<text x="232" y="102" class="num big s3" text-anchor="end">+ 6</text>
<text x="188" y="134" class="num big tA s5" text-anchor="end">− <tspan class="lbl">x</tspan></text>
<text x="232" y="134" class="num big tA s5" text-anchor="end">+ 4</text>
<line x1="150" y1="144" x2="236" y2="144" class="s6"/>
<text x="232" y="172" class="num big tB b s6" text-anchor="end">2</text>
<text x="262" y="66" class="num big tA s2" text-anchor="start"><tspan class="lbl">x</tspan>(<tspan class="lbl">x</tspan> − 4)</text>
<text x="262" y="102" class="bn small s3" text-anchor="start">বিয়োগ করে</text>
<text x="262" y="134" class="num big tA s5" text-anchor="start">− 1(<tspan class="lbl">x</tspan> − 4)</text>
<text x="262" y="172" class="bn small tB s6" text-anchor="start">ভাগশেষ</text>
</svg>
:::

- **ধাপ ১:** $x^2\div x=x$; $x(x-4)=x^2-4x$। বিয়োগ করলে $-5x-(-4x)=-x$, থাকে $-x+6$।
- **ধাপ ২:** $-x\div x=-1$; $-1(x-4)=-x+4$। বিয়োগ করলে $6-4=2$।

ভাগফল $x-1$ এবং ভাগশেষ $2$।

আবার, $x=4$ বসিয়ে
$$P(4)=4^2-5(4)+6=16-20+6=2$$

$\therefore$ ভাগশেষ $=P(4)$ **(দেখানো হলো)**
:::
:::

লেখচিত্রেও এটি দেখা যায়: $x=4$ বিন্দুতে $y=P(x)$ লেখের উচ্চতাই $x-4$ দিয়ে ভাগের ভাগশেষ। আর $x=2$ ও $x=3$ বিন্দুতে উচ্চতা $0$, অর্থাৎ $x-2$ বা $x-3$ দিয়ে ভাগ করলে ভাগশেষ $0$।

::: fig চিত্র: $y=x^2-5x+6$ লেখে $x=4$ এর উচ্চতা $=$ ভাগশেষ $2$
<svg viewBox="0 0 420 250" width="400" class="anim">
<line x1="70" y1="235" x2="70" y2="30" class="grid"/>
<line x1="125" y1="235" x2="125" y2="30" class="grid"/>
<line x1="180" y1="235" x2="180" y2="30" class="grid"/>
<line x1="235" y1="235" x2="235" y2="30" class="grid"/>
<line x1="290" y1="235" x2="290" y2="30" class="grid"/>
<line x1="345" y1="235" x2="345" y2="30" class="grid"/>
<line x1="42.5" y1="235" x2="372.5" y2="235" class="grid"/>
<line x1="42.5" y1="210" x2="372.5" y2="210" class="grid"/>
<line x1="42.5" y1="185" x2="372.5" y2="185" class="grid"/>
<line x1="42.5" y1="160" x2="372.5" y2="160" class="grid"/>
<line x1="42.5" y1="135" x2="372.5" y2="135" class="grid"/>
<line x1="42.5" y1="110" x2="372.5" y2="110" class="grid"/>
<line x1="42.5" y1="85" x2="372.5" y2="85" class="grid"/>
<line x1="42.5" y1="60" x2="372.5" y2="60" class="grid"/>
<line x1="42.5" y1="35" x2="372.5" y2="35" class="grid"/>
<line x1="37" y1="210" x2="383.5" y2="210" class="axis arrow"/>
<line x1="70" y1="240" x2="70" y2="17.5" class="axis arrow"/>
<text x="388.5" y="215" class="num big " text-anchor="start"><tspan class="lbl">x</tspan></text>
<text x="79" y="23.5" class="num big " text-anchor="start"><tspan class="lbl">y</tspan></text>
<text x="125" y="227" class="num" text-anchor="middle">1</text>
<text x="180" y="227" class="num" text-anchor="middle">2</text>
<text x="235" y="227" class="num" text-anchor="middle">3</text>
<text x="290" y="227" class="num" text-anchor="middle">4</text>
<text x="345" y="227" class="num" text-anchor="middle">5</text>
<text x="62" y="165" class="num" text-anchor="end">2</text>
<text x="62" y="115" class="num" text-anchor="end">4</text>
<text x="62" y="65" class="num" text-anchor="end">6</text>
<polyline points="59.0,34.0 64.0,45.9 68.9,57.5 73.9,68.6 78.8,79.4 83.8,89.7 88.7,99.6 93.7,109.1 98.6,118.2 103.6,126.9 108.5,135.2 113.5,143.1 118.4,150.6 123.4,157.7 128.3,164.4 133.2,170.7 138.2,176.6 143.2,182.0 148.1,187.1 153.1,191.7 158.0,196.0 162.9,199.8 167.9,203.3 172.8,206.3 177.8,209.0 182.8,211.2 187.7,213.0 192.7,214.4 197.6,215.4 202.6,216.0 207.5,216.2 212.4,216.0 217.4,215.4 222.3,214.4 227.3,213.0 232.2,211.2 237.2,209.0 242.2,206.3 247.1,203.3 252.1,199.8 257.0,196.0 261.9,191.7 266.9,187.1 271.9,182.0 276.8,176.6 281.8,170.7 286.7,164.4 291.6,157.7 296.6,150.6 301.6,143.1 306.5,135.3 311.5,126.9 316.4,118.2 321.4,109.1 326.3,99.6 331.2,89.7 336.2,79.4 341.1,68.6 346.1,57.5 351.1,45.9 356.0,34.0" pathLength="1" class="draw s1 sA thick"/>
<text x="144.25" y="102.5" class="num big tA s1" text-anchor="start"><tspan class="lbl">y</tspan> = <tspan class="lbl">x</tspan><tspan dy="-6" class="num small">2</tspan><tspan dy="6"> − 5</tspan><tspan class="lbl">x</tspan> + 6</text>
<circle cx="180" cy="210" r="3.5" class="dot s2"/>
<circle cx="235" cy="210" r="3.5" class="dot s2"/>
<line x1="290" y1="210" x2="290" y2="160" pathLength="1" class="draw s3 hl thick"/>
<circle cx="290" cy="160" r="4" class="dot s4"/>
<text x="302" y="190" class="num big tB s4" text-anchor="start"><tspan class="lbl">P</tspan>(4) = 2</text>
</svg>
:::

::: example উদাহরণ ৫
$P(x)=ax^3+bx+c$ কে $x-m$ দিয়ে ভাগ করে দেখাও যে ভাগশেষ $P(m)$ এর সমান।

::: sol
ভাজ্যে $x^2$ এর পদ নেই, তাই ওই ঘর ফাঁকা রাখি।

::: fig চিত্র: $ax^3+bx+c$ কে $x-m$ দিয়ে ভাগ
<svg viewBox="0 0 570 256" width="540" class="anim">
<text x="74" y="34" class="num big " text-anchor="end"><tspan class="lbl">x</tspan> − <tspan class="lbl">m</tspan></text>
<path d="M84 17 q8 11 0 24"/>
<text x="132" y="34" class="num big " text-anchor="end"><tspan class="lbl">a</tspan><tspan class="lbl">x</tspan><tspan dy="-6" class="num small">3</tspan></text>
<text x="312" y="34" class="num big " text-anchor="end">+ <tspan class="lbl">b</tspan><tspan class="lbl">x</tspan></text>
<text x="440" y="34" class="num big " text-anchor="end">+ <tspan class="lbl">c</tspan></text>
<path d="M456 17 q-8 11 0 24"/>
<text x="466" y="34" class="num big tC s1" text-anchor="start"><tspan class="lbl">a</tspan><tspan class="lbl">x</tspan><tspan dy="-6" class="num small">2</tspan></text>
<text x="500" y="34" class="num big tC s4" text-anchor="start">+ <tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan class="lbl">x</tspan></text>
<text x="466" y="60" class="num big tC s7" text-anchor="start">+ <tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan dy="-6" class="num small">2</tspan><tspan dy="6"> + </tspan><tspan class="lbl">b</tspan></text>
<text x="132" y="66" class="num big tA s2" text-anchor="end"><tspan class="lbl">a</tspan><tspan class="lbl">x</tspan><tspan dy="-6" class="num small">3</tspan></text>
<text x="214" y="66" class="num big tA s2" text-anchor="end">− <tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan class="lbl">x</tspan><tspan dy="-6" class="num small">2</tspan></text>
<line x1="100" y1="76" x2="446" y2="76" class="s3"/>
<text x="214" y="102" class="num big s3" text-anchor="end"><tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan class="lbl">x</tspan><tspan dy="-6" class="num small">2</tspan></text>
<text x="312" y="102" class="num big s3" text-anchor="end">+ <tspan class="lbl">b</tspan><tspan class="lbl">x</tspan></text>
<text x="440" y="102" class="num big s3" text-anchor="end">+ <tspan class="lbl">c</tspan></text>
<text x="214" y="134" class="num big tA s5" text-anchor="end"><tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan class="lbl">x</tspan><tspan dy="-6" class="num small">2</tspan></text>
<text x="312" y="134" class="num big tA s5" text-anchor="end">− <tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan dy="-6" class="num small">2</tspan><tspan dy="6" class="lbl">x</tspan></text>
<line x1="162" y1="144" x2="446" y2="144" class="s6"/>
<text x="312" y="170" class="num big s6" text-anchor="end">(<tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan dy="-6" class="num small">2</tspan><tspan dy="6"> + </tspan><tspan class="lbl">b</tspan>)<tspan class="lbl">x</tspan></text>
<text x="440" y="170" class="num big s6" text-anchor="end">+ <tspan class="lbl">c</tspan></text>
<text x="312" y="202" class="num big tA s8" text-anchor="end">(<tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan dy="-6" class="num small">2</tspan><tspan dy="6"> + </tspan><tspan class="lbl">b</tspan>)<tspan class="lbl">x</tspan></text>
<text x="440" y="202" class="num big tA s8" text-anchor="end">− (<tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan dy="-6" class="num small">2</tspan><tspan dy="6"> + </tspan><tspan class="lbl">b</tspan>)<tspan class="lbl">m</tspan></text>
<line x1="222" y1="212" x2="446" y2="212" class="s9"/>
<text x="440" y="240" class="num big tB s9" text-anchor="end"><tspan class="lbl">a</tspan><tspan class="lbl">m</tspan><tspan dy="-6" class="num small">3</tspan><tspan dy="6"> + </tspan><tspan class="lbl">b</tspan><tspan class="lbl">m</tspan> + <tspan class="lbl">c</tspan></text>
<text x="460" y="240" class="bn small tB s9" text-anchor="start">ভাগশেষ</text>
</svg>
:::

- **ধাপ ১:** $ax^3\div x=ax^2$; $ax^2(x-m)=ax^3-amx^2$। বিয়োগ করলে থাকে $amx^2+bx+c$।
- **ধাপ ২:** $amx^2\div x=amx$; $amx(x-m)=amx^2-am^2x$। বিয়োগ করলে $bx+am^2x+c=(am^2+b)x+c$।
- **ধাপ ৩:** $(am^2+b)x\div x=am^2+b$; $(am^2+b)(x-m)=(am^2+b)x-(am^2+b)m$। বিয়োগ করলে থাকে
$$c+(am^2+b)m=am^3+bm+c$$

ভাগশেষে $x$ নেই, তাই ভাগ শেষ। ভাগফল $ax^2+amx+am^2+b$, ভাগশেষ $am^3+bm+c$।

আবার, $P(x)$ এ $x=m$ বসিয়ে $P(m)=am^3+bm+c$।

$\therefore$ ভাগশেষ $=P(m)$ **(দেখানো হলো)**
:::
:::

দুবারই একই ঘটনা: $x-4$ এর বেলায় ভাগশেষ $P(4)$, $x-m$ এর বেলায় $P(m)$। অর্থাৎ ভাজক যে মানে শূন্য হয়, সেই মান বসালেই ভাগশেষ মেলে।

### প্রতিজ্ঞা ১: ভাগশেষ উপপাদ্য

::: formula প্রতিজ্ঞা ১ (ভাগশেষ উপপাদ্য)
$P(x)$ ধনাত্মক মাত্রার বহুপদী এবং $a$ কোনো নির্দিষ্ট সংখ্যা হলে, $P(x)$ কে $x-a$ দিয়ে ভাগ করলে ভাগশেষ হবে $P(a)$।
:::

::: concept প্রমাণের মূল বুদ্ধি
$17=3\times 5+2$ এর মতো $P(x)=(x-a)Q(x)+R$। এখন $x$ এর এমন মান নাও, যাতে $(x-a)$ শূন্য হয়ে যায়। তখন ভাগফলের পুরো অংশ মুছে গিয়ে শুধু ভাগশেষ পড়ে থাকে।
:::

::: fig চিত্র: $x=a$ বসালে ভাগফলের অংশ মুছে যায়, থাকে শুধু ভাগশেষ
<svg viewBox="0 0 460 254" width="450" class="anim">
<rect x="20" y="34" width="80" height="38" rx="6" class="fillA sA s1"/>
<text x="60" y="59" class="num big s1" text-anchor="middle"><tspan class="lbl">P</tspan>(<tspan class="lbl">x</tspan>)</text>
<text x="118" y="59" class="num big s1" text-anchor="middle">=</text>
<rect x="136" y="34" width="104" height="38" rx="6" class="fillB sB s1"/>
<text x="188" y="59" class="num big s1" text-anchor="middle"><tspan class="lbl">x</tspan> − <tspan class="lbl">a</tspan></text>
<text x="255" y="59" class="num big s1" text-anchor="middle">×</text>
<rect x="270" y="34" width="80" height="38" rx="6" class="fillC sC s1"/>
<text x="310" y="59" class="num big s1" text-anchor="middle"><tspan class="lbl">Q</tspan>(<tspan class="lbl">x</tspan>)</text>
<text x="367" y="59" class="num big s1" text-anchor="middle">+</text>
<rect x="384" y="34" width="56" height="38" rx="6" class="fillD sD s1"/>
<text x="412" y="59" class="num big s1" text-anchor="middle"><tspan class="lbl">R</tspan></text>
<rect x="20" y="128" width="80" height="38" rx="6" class="fillA sA s3"/>
<text x="60" y="153" class="num big s3" text-anchor="middle"><tspan class="lbl">P</tspan>(<tspan class="lbl">a</tspan>)</text>
<text x="118" y="153" class="num big s3" text-anchor="middle">=</text>
<rect x="136" y="128" width="104" height="38" rx="6" class="fillB sB s3"/>
<text x="188" y="153" class="num big s3" text-anchor="middle"><tspan class="lbl">a</tspan> − <tspan class="lbl">a</tspan> = 0</text>
<text x="255" y="153" class="num big s3" text-anchor="middle">×</text>
<rect x="270" y="128" width="80" height="38" rx="6" class="fillC sC s3"/>
<text x="310" y="153" class="num big s3" text-anchor="middle"><tspan class="lbl">Q</tspan>(<tspan class="lbl">a</tspan>)</text>
<text x="367" y="153" class="num big s3" text-anchor="middle">+</text>
<rect x="384" y="128" width="56" height="38" rx="6" class="fillD sD s3"/>
<text x="412" y="153" class="num big s3" text-anchor="middle"><tspan class="lbl">R</tspan></text>
<text x="60" y="24" class="bn small s1" text-anchor="middle">ভাজ্য</text>
<text x="188" y="24" class="bn small s1" text-anchor="middle">ভাজক</text>
<text x="310" y="24" class="bn small s1" text-anchor="middle">ভাগফল</text>
<text x="412" y="24" class="bn small s1" text-anchor="middle">ভাগশেষ</text>
<line x1="230" y1="80" x2="230" y2="120" class="arrow aux s2"/>
<text x="242" y="105" class="num big tA s2" text-anchor="start"><tspan class="lbl">x</tspan> = <tspan class="lbl">a</tspan></text>
<line x1="132" y1="170" x2="354" y2="124" pathLength="1" class="draw hl s4"/>
<text x="243" y="192" class="bn small tB s4" text-anchor="middle">শূন্য দিয়ে গুণ, তাই এই অংশ মুছে যায়</text>
<rect x="160" y="206" width="140" height="38" rx="6" class="fillW sD thick s5"/>
<text x="230" y="231" class="num big s5" text-anchor="middle"><tspan class="lbl">P</tspan>(<tspan class="lbl">a</tspan>) = <tspan class="lbl">R</tspan></text>
</svg>
:::

**বিশেষ নির্বচন:** $P(x)$ ধনাত্মক মাত্রার বহুপদী, $a$ নির্দিষ্ট সংখ্যা। প্রমাণ করতে হবে, $P(x)$ কে $x-a$ দিয়ে ভাগ করলে ভাগশেষ $=P(a)$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. ভাগশেষ $0$ অথবা অশূন্য ধ্রুবক; ধরি তা $R$ | ভাগশেষের মাত্রা ভাজকের মাত্রা $1$ এর কম |
| ২. ভাগফল $Q(x)$ হলে সকল $x$ এর জন্য $P(x)=(x-a)Q(x)+R$ | ভাগ সূত্র |
| ৩. $P(a)=(a-a)Q(a)+R$ | সকল $x$ এর জন্য সত্য, তাই $x=a$ বসানো যায় |
| ৪. $P(a)=0\cdot Q(a)+R=R$ | $a-a=0$ |
| ৫. $\therefore$ ভাগশেষ $R=P(a)$ | **(প্রমাণিত)** |

::: tip
"$x=a$ বসালে তো $x-a=0$, শূন্য দিয়ে ভাগ হয়ে গেল না?" না। আমরা মান বসাচ্ছি $P(x)=(x-a)Q(x)+R$ সমতায়; এখানে শুধু গুণ আর যোগ আছে, ভাগ নেই।
:::

::: example উদাহরণ ৬
$P(x)=x^3-8x^2+6x+60$ কে $x+2$ দিয়ে ভাগ করলে ভাগশেষ কত?

::: sol
ভাজককে $x-a$ আকারে লিখি: $x+2=x-(-2)$, তাই $a=-2$। ভাগশেষ উপপাদ্য অনুসারে
$$\begin{aligned}
\text{ভাগশেষ}=P(-2) &= (-2)^3-8(-2)^2+6(-2)+60 \\
&= -8-8\times 4-12+60 \\
&= -8-32-12+60 \\
&= 8
\end{aligned}$$

**যাচাই:** $(x+2)(x^2-10x+26)+8=x^3-8x^2+6x+52+8=x^3-8x^2+6x+60$

**উত্তর:** $8$
:::
:::

::: warn
$x+2$ দিয়ে ভাগে $P(2)$ নয়, $P(-2)$ বের করতে হয়। চিহ্ন নিয়ে সন্দেহ হলে $x+2=0$ সমাধান করো: $x=-2$। আর ঋণাত্মক সংখ্যা সব সময় বন্ধনীসহ বসাও: $(-2)^2=4$, কিন্তু $-2^2=-4$।
:::

### প্রতিজ্ঞা ২: ভাজক $ax+b$ হলে

ভাজকে $x$ এর সহগ $1$ না-ও হতে পারে, যেমন $2x-1$। তখনও বুদ্ধি একই: যে মানে ভাজক শূন্য হয়, সেটিই বসাও। $ax+b=0$ হয় $x=-\dfrac ba$ হলে।

::: formula প্রতিজ্ঞা ২
$P(x)$ ধনাত্মক মাত্রার বহুপদী এবং $a\neq 0$ হলে, $P(x)$ কে $ax+b$ দিয়ে ভাগ করলে ভাগশেষ হবে $P\left(-\dfrac ba\right)$।
:::

**বিশেষ নির্বচন:** $P(x)$ ধনাত্মক মাত্রার বহুপদী এবং $a\neq 0$। প্রমাণ করতে হবে, $P(x)$ কে $ax+b$ দিয়ে ভাগ করলে ভাগশেষ $=P\left(-\dfrac ba\right)$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. ভাগশেষ একটি ধ্রুবক ($0$ হতেও পারে); ধরি তা $R$ | $a\neq 0$ বলে ভাজক $ax+b$ এর মাত্রা $1$ |
| ২. ভাগফল $Q(x)$ হলে সকল $x$ এর জন্য $P(x)=(ax+b)Q(x)+R$ | ভাগ সূত্র |
| ৩. $P\left(-\dfrac ba\right)=\left\{a\left(-\dfrac ba\right)+b\right\}Q\left(-\dfrac ba\right)+R$ | $x=-\dfrac ba$ বসিয়ে; $a\neq 0$ বলে $\dfrac ba$ অর্থপূর্ণ |
| ৪. $P\left(-\dfrac ba\right)=0\cdot Q\left(-\dfrac ba\right)+R=R$ | $a\left(-\dfrac ba\right)+b=-b+b=0$ |
| ৫. $\therefore$ ভাগশেষ $R=P\left(-\dfrac ba\right)$ | **(প্রমাণিত)** |

::: cards ভাজক দেখে কোন মান বসাবে
- **ভাজক $x-a$**
  বসাও $x=a$; যেমন $x-4$ হলে $P(4)$
- **ভাজক $x+a$**
  বসাও $x=-a$; যেমন $x+2$ হলে $P(-2)$
- **ভাজক $ax+b$**
  বসাও $x=-\dfrac ba$; যেমন $3x+2$ হলে $P\left(-\dfrac23\right)$
- **ভাজক $ax-b$**
  বসাও $x=\dfrac ba$; যেমন $2x-1$ হলে $P\left(\dfrac12\right)$
:::

::: example উদাহরণ ৭
$P(x)=36x^2-8x+5$ কে $2x-1$ দিয়ে ভাগ করলে ভাগশেষ কত?

::: sol
$2x-1=0$ হলে $x=\dfrac12$। (সূত্রে $a=2,\ b=-1$; তাই $-\dfrac ba=\dfrac12$।)
$$\begin{aligned}
\text{ভাগশেষ}=P\left(\tfrac12\right) &= 36\left(\tfrac12\right)^2-8\left(\tfrac12\right)+5 \\
&= 36\times\tfrac14-4+5 \\
&= 9-4+5=10
\end{aligned}$$

**যাচাই:** $(2x-1)(18x+5)+10=36x^2-8x-5+10=36x^2-8x+5$

**উত্তর:** $10$
:::
:::

::: tip
$2x-1=2\left(x-\dfrac12\right)$। তাই $2x-1$ আর $x-\dfrac12$ দিয়ে ভাগের **ভাগশেষ একই**, শুধু ভাগফল আলাদা: প্রথমটিতে $18x+5$, দ্বিতীয়টিতে তার দ্বিগুণ $36x+10$।
:::

### ভাগশেষ উপপাদ্যের আরও ব্যবহার

::: steps ভাগশেষ দেওয়া থাকলে অজানা সহগ বের করা
1. **মান ঠিক করো:** ভাজক $=0$ ধরে $x$ এর মান বের করো।
2. **বসাও:** সেই মান $P(x)$ এ বসিয়ে ভাগশেষকে অজানা সহগের রাশিতে লেখো।
3. **সমীকরণ করো:** রাশিটিকে দেওয়া ভাগশেষের সমান ধরো। অজানা দুটি হলে দুটি শর্ত থেকে দুটি সমীকরণ হবে।
4. **সমাধান ও যাচাই:** অজানা বের করে $P(x)$ এ বসিয়ে ভাগশেষ মিলিয়ে নাও।
:::

::: example উদাহরণ ৮
$P(x)=5x^3+6x^2-ax+6$ কে $x-2$ দিয়ে ভাগ করলে ভাগশেষ $6$ হয়। $a$ এর মান নির্ণয় করো।

::: sol
ভাগশেষ উপপাদ্য অনুসারে ভাগশেষ $=P(2)$।
$$\begin{aligned}
P(2) &= 5(2)^3+6(2)^2-a(2)+6 \\
&= 40+24-2a+6 \\
&= 70-2a
\end{aligned}$$

শর্তমতে
$$\begin{aligned}
70-2a &= 6 \\
\text{বা, } 2a &= 64 \\
\therefore\ a &= 32
\end{aligned}$$

**যাচাই:** $a=32$ হলে $P(2)=40+24-64+6=6$

**উত্তর:** $a=32$
:::
:::

::: example অতিরিক্ত উদাহরণ: দুটি অজানা সহগ
$P(x)=2x^3+ax^2+bx-1$ কে $x-1$ দিয়ে ভাগ করলে ভাগশেষ $4$ এবং $x+2$ দিয়ে ভাগ করলে ভাগশেষ $-11$ হয়। $a$ ও $b$ নির্ণয় করো।

::: sol
প্রথম শর্তে $P(1)=4$:
$$2+a+b-1=4 \quad\Rightarrow\quad a+b=3 \qquad\cdots(1)$$

দ্বিতীয় শর্তে $P(-2)=-11$:
$$\begin{aligned}
2(-8)+4a-2b-1 &= -11 \\
\text{বা, } 4a-2b &= 6 \\
\text{বা, } 2a-b &= 3 \qquad\cdots(2)
\end{aligned}$$

সমীকরণ (1) ও (2) যোগ করে $3a=6$, তাই $a=2$; (1) থেকে $b=3-2=1$।

**যাচাই:** $P(x)=2x^3+2x^2+x-1$ হলে $P(1)=4$ এবং $P(-2)=-16+8-2-1=-11$

**উত্তর:** $a=2,\ b=1$
:::
:::

::: example উদাহরণ ৯
$P(x)=x^3+5x^2+6x+8$ কে $x-a$ এবং $x-b$ দিয়ে ভাগ করলে একই ভাগশেষ থাকে, যেখানে $a\neq b$। দেখাও যে, $a^2+b^2+ab+5a+5b+6=0$।

::: sol
ভাগশেষ উপপাদ্য অনুসারে $x-a$ দিয়ে ভাগে ভাগশেষ $P(a)$ এবং $x-b$ দিয়ে ভাগে ভাগশেষ $P(b)$। শর্তমতে $P(a)=P(b)$, অর্থাৎ
$$\begin{aligned}
& a^3+5a^2+6a+8=b^3+5b^2+6b+8 \\
\text{বা, }& (a^3-b^3)+5(a^2-b^2)+6(a-b)=0 \\
\text{বা, }& (a-b)(a^2+ab+b^2)+5(a-b)(a+b)+6(a-b)=0 \\
\text{বা, }& (a-b)(a^2+ab+b^2+5a+5b+6)=0
\end{aligned}$$

দুটি রাশির গুণফল $0$ হলে অন্তত একটি $0$। কিন্তু $a\neq b$, তাই $a-b\neq 0$।

$\therefore\ a^2+b^2+ab+5a+5b+6=0$ **(দেখানো হলো)**
:::
:::

**সংখ্যায় দেখো:** $P(0)=8$ এবং $P(-2)=-8+20-12+8=8$, অর্থাৎ $a=0,\ b=-2$ নিলে ভাগশেষ একই। তখন $a^2+b^2+ab+5a+5b+6=0+4+0+0-10+6=0$, ঠিক যেমন প্রমাণ হলো। লেখচিত্রে "একই ভাগশেষ" মানে একই উচ্চতা, অর্থাৎ একই অনুভূমিক রেখার উপর বিন্দু।

::: fig চিত্র: $y=x^3+5x^2+6x+8$ লেখে $x=-3,-2,0$ তিন জায়গাতেই উচ্চতা (ভাগশেষ) $8$
<svg viewBox="0 0 430 280" width="410" class="anim">
<line x1="68" y1="250" x2="68" y2="34" class="grid"/>
<line x1="126" y1="250" x2="126" y2="34" class="grid"/>
<line x1="184" y1="250" x2="184" y2="34" class="grid"/>
<line x1="242" y1="250" x2="242" y2="34" class="grid"/>
<line x1="300" y1="250" x2="300" y2="34" class="grid"/>
<line x1="358" y1="250" x2="358" y2="34" class="grid"/>
<line x1="44.8" y1="250" x2="358" y2="250" class="grid"/>
<line x1="44.8" y1="214" x2="358" y2="214" class="grid"/>
<line x1="44.8" y1="178" x2="358" y2="178" class="grid"/>
<line x1="44.8" y1="142" x2="358" y2="142" class="grid"/>
<line x1="44.8" y1="106" x2="358" y2="106" class="grid"/>
<line x1="44.8" y1="70" x2="358" y2="70" class="grid"/>
<line x1="44.8" y1="34" x2="358" y2="34" class="grid"/>
<line x1="39" y1="250" x2="369.6" y2="250" class="axis arrow"/>
<line x1="300" y1="260.8" x2="300" y2="16" class="axis arrow"/>
<text x="374.6" y="255" class="num big " text-anchor="start"><tspan class="lbl">x</tspan></text>
<text x="309" y="22" class="num big " text-anchor="start"><tspan class="lbl">y</tspan></text>
<text x="68" y="267" class="num" text-anchor="middle">−4</text>
<text x="126" y="267" class="num" text-anchor="middle">−3</text>
<text x="184" y="267" class="num" text-anchor="middle">−2</text>
<text x="242" y="267" class="num" text-anchor="middle">−1</text>
<text x="358" y="267" class="num" text-anchor="middle">1</text>
<text x="293" y="183" class="num" text-anchor="end">4</text>
<text x="293" y="39" class="num" text-anchor="end">12</text>
<polyline points="68.0,250.0 70.9,237.8 73.7,226.3 76.6,215.3 79.5,204.9 82.3,195.1 85.2,185.9 88.1,177.1 90.9,168.9 93.8,161.2 96.7,154.0 99.5,147.3 102.4,141.1 105.3,135.3 108.1,130.0 111.0,125.1 113.9,120.6 116.8,116.5 119.6,112.8 122.5,109.5 125.4,106.6 128.2,104.0 131.1,101.8 134.0,99.9 136.8,98.3 139.7,97.0 142.6,96.0 145.4,95.3 148.3,94.9 151.2,94.7 154.0,94.7 156.9,94.9 159.8,95.4 162.6,96.1 165.5,96.9 168.4,98.0 171.2,99.1 174.1,100.5 177.0,101.9 179.8,103.5 182.7,105.2 185.6,107.0 188.4,108.9 191.3,110.8 194.2,112.8 197.1,114.8 199.9,116.9 202.8,118.9 205.7,121.0 208.5,123.1 211.4,125.1 214.3,127.1 217.1,129.1 220.0,131.0 222.9,132.8 225.7,134.5 228.6,136.1 231.5,137.6 234.3,139.0 237.2,140.3 240.1,141.4 242.9,142.3 245.8,143.0 248.7,143.6 251.5,143.9 254.4,144.0 257.3,143.9 260.1,143.6 263.0,142.9 265.9,142.1 268.7,140.9 271.6,139.4 274.5,137.6 277.3,135.5 280.2,133.1 283.1,130.3 286.0,127.1 288.8,123.6 291.7,119.7 294.6,115.4 297.4,110.6 300.3,105.5 303.2,99.9 306.0,93.8 308.9,87.3 311.8,80.2 314.6,72.7 317.5,64.7 320.4,56.2 323.2,47.1 326.1,37.5" pathLength="1" class="draw s1 sA thick"/>
<line x1="44.8" y1="106" x2="358" y2="106" pathLength="1" class="draw hl s2"/>
<text x="364" y="111" class="num big tB s2" text-anchor="start"><tspan class="lbl">y</tspan> = 8</text>
<circle cx="126" cy="106" r="4" class="dot s3"/>
<line x1="126" y1="106" x2="126" y2="250" class="dash thin s3"/>
<circle cx="184" cy="106" r="4" class="dot s3"/>
<line x1="184" y1="106" x2="184" y2="250" class="dash thin s3"/>
<circle cx="300" cy="106" r="4" class="dot s3"/>
</svg>
:::

::: warn
$(a-b)$ দিয়ে দুই পক্ষ ভাগ করা যায় শুধু $a-b\neq 0$ হলে। তাই সমাধানে "$a\neq b$ বলে $a-b\neq 0$" কথাটি অবশ্যই লিখবে; না লিখলে যুক্তি অসম্পূর্ণ থাকে।
:::

::: tip
ভাগশেষ উপপাদ্য শুধু **ভাগশেষ** দেয়, ভাগফল নয়। ভাগফলও চাইলে দীর্ঘ ভাগ করতে হবে। আর এটি সরাসরি খাটে কেবল একঘাত ভাজকে; উদাহরণ ৩ এর মতো $2x^2+3$ দিয়ে ভাগে খাটে না।
:::
