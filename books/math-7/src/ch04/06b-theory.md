### ধাপে ধাপে উদাহরণ

নিচের প্রতিটি ছবিতে ভাগফলের একটি পদ আর সেই পদ থেকে পাওয়া গুণফলের রং একই। কমলা রঙের $(-)$, $(+)$ হলো বিয়োগের জন্য উল্টানো চিহ্ন। ডান পাশে লেখা আছে ভাগফলের পদটি কোথা থেকে এল।

::: example উদাহরণ ১৬
$6x^2+x-2$ কে $2x-1$ দ্বারা ভাগ করো।

::: sol
দুটি রাশিই $x$-এর ঘাতের অধঃক্রমে সাজানো আছে, তাই সরাসরি ভাগ শুরু করি।

::: fig চিত্র: উদাহরণ ১৬ এর লম্বা ভাগ
<svg viewBox="0 0 336 176" width="376" class="anim">
<text x="6.0" y="24.0" class="num" text-anchor="start">2<tspan class="lbl">x</tspan></text><text x="29.4" y="24.0" class="num" text-anchor="start">−</text><text x="44.4" y="24.0" class="num" text-anchor="start">1</text><path d="M58 8 q8 11 0 22" class="thin"/><path d="M198 8 q-8 11 0 22" class="thin"/>
<text x="205.6" y="24.0" class="num b tA s1" text-anchor="start">3<tspan class="lbl">x</tspan></text><text x="229.0" y="24.0" class="num b tC s4" text-anchor="start">+</text><text x="244.0" y="24.0" class="num b tC s4" text-anchor="start">2</text><text x="197.6" y="48.0" class="bn small tA s1" text-anchor="start">১ম:</text>
<text x="227.6" y="48.0" class="num tA s1" text-anchor="start">6<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="255.6" y="48.0" class="num tA s1" text-anchor="start">÷</text><text x="269.6" y="48.0" class="num tA s1" text-anchor="start">2<tspan class="lbl">x</tspan></text>
<text x="292.0" y="48.0" class="num tA s1" text-anchor="start">=</text><text x="306.0" y="48.0" class="num tA s1" text-anchor="start">3<tspan class="lbl">x</tspan></text><text x="197.6" y="118.0" class="bn small tC s4" text-anchor="start">২য়:</text>
<text x="227.6" y="118.0" class="num tC s4" text-anchor="start">4<tspan class="lbl">x</tspan></text><text x="250.0" y="118.0" class="num tC s4" text-anchor="start">÷</text><text x="264.0" y="118.0" class="num tC s4" text-anchor="start">2<tspan class="lbl">x</tspan></text>
<text x="286.4" y="118.0" class="num tC s4" text-anchor="start">=</text><text x="300.4" y="118.0" class="num tC s4" text-anchor="start">2</text><text x="82.8" y="24.0" class="num" text-anchor="start">6<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text>
<text x="115.8" y="24.0" class="num" text-anchor="start">+</text><text x="129.8" y="24.0" class="num" text-anchor="start"><tspan class="lbl">x</tspan></text><text x="159.2" y="24.0" class="num" text-anchor="start">−</text><text x="173.2" y="24.0" class="num" text-anchor="start">2</text>
<text x="82.8" y="48.0" class="num tA s2" text-anchor="start">6<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="115.8" y="48.0" class="num tA s2" text-anchor="start">−</text><text x="129.8" y="48.0" class="num tA s2" text-anchor="start">3<tspan class="lbl">x</tspan></text>
<text x="73.8" y="66.0" class="num small tB s3" text-anchor="start">(−)</text><text x="117.8" y="66.0" class="num small tB s3" text-anchor="start">(+)</text><line x1="72" y1="73" x2="188" y2="73" class="thin s3"/><text x="129.8" y="94.0" class="num s3" text-anchor="start">4<tspan class="lbl">x</tspan></text>
<text x="159.2" y="94.0" class="num s3" text-anchor="start">−</text><text x="173.2" y="94.0" class="num s3" text-anchor="start">2</text><text x="129.8" y="118.0" class="num tC s5" text-anchor="start">4<tspan class="lbl">x</tspan></text><text x="159.2" y="118.0" class="num tC s5" text-anchor="start">−</text>
<text x="173.2" y="118.0" class="num tC s5" text-anchor="start">2</text><text x="117.8" y="136.0" class="num small tB s6" text-anchor="start">(−)</text><text x="161.2" y="136.0" class="num small tB s6" text-anchor="start">(+)</text><line x1="113" y1="143" x2="188" y2="143" class="thin s6"/>
<text x="173.2" y="164.0" class="num b s6" text-anchor="start">0</text>
</svg>
:::

**প্রথম পদ:** $6x^2\div2x=3x$। এবার গুণ: $3x(2x-1)=6x^2-3x$। বিয়োগ করি:
$$\begin{aligned}
(6x^2+x-2)-(6x^2-3x) &= 6x^2+x-2-6x^2+3x \\
&= 4x-2
\end{aligned}$$

**দ্বিতীয় পদ:** নতুন ভাজ্য $4x-2$। $4x\div2x=2$, আর $2(2x-1)=4x-2$। বিয়োগ করলে থাকে $0$।

**যাচাই:**
$$\begin{aligned}
(3x+2)(2x-1) &= 6x^2-3x+4x-2 \\
&= 6x^2+x-2
\end{aligned}$$
এটিই ভাজ্য, তাই ভাগ ঠিক হয়েছে।

**উত্তর:** নির্ণেয় ভাগফল $3x+2$
:::
:::

::: warn চিহ্ন উল্টাতে ভুলে যাওয়া
উদাহরণ ১৬-তে $x$-এর নিচে আছে $-3x$। বিয়োগ করলে হয় $x-(-3x)=x+3x=4x$। অনেকে $x-3x=-2x$ লিখে ফেলে, আর সেখান থেকে পুরো অঙ্ক ভুল হয়ে যায়। প্রথম পদ ছাড়াও **প্রতিটি** পদের চিহ্ন উল্টাতে হবে।
:::

::: tip সংখ্যা বসিয়ে ঝটপট পরীক্ষা
$x=2$ বসাও: ভাজ্য $6\times4+2-2=24$, ভাজক $2\times2-1=3$, ভাগফল $3\times2+2=8$। আর $24\div3=8$, মিলে গেছে। না মিললে নিশ্চিত ভুল আছে। তবে মিললেও পুরো নিশ্চিত হতে গুণ করে যাচাই করো। এমন সংখ্যা বসিয়ো না যাতে ভাজক $0$ হয়।
:::

::: example উদাহরণ ১৭
$2x^2-7xy+6y^2$ কে $x-2y$ দ্বারা ভাগ করো।

::: sol
এখানে অক্ষর দুটি। $x$-এর ঘাত ধরলে দুটি রাশিই অধঃক্রমে সাজানো আছে।

::: fig চিত্র: উদাহরণ ১৭ এর লম্বা ভাগ
<svg viewBox="0 0 380 176" width="426" class="anim">
<text x="6.0" y="24.0" class="num" text-anchor="start"><tspan class="lbl">x</tspan></text><text x="22.0" y="24.0" class="num" text-anchor="start">−</text><text x="37.0" y="24.0" class="num" text-anchor="start">2<tspan class="lbl">y</tspan></text><path d="M60 8 q8 11 0 22" class="thin"/><path d="M226 8 q-8 11 0 22" class="thin"/>
<text x="233.8" y="24.0" class="num b tA s1" text-anchor="start">2<tspan class="lbl">x</tspan></text><text x="257.2" y="24.0" class="num b tC s4" text-anchor="start">−</text><text x="272.2" y="24.0" class="num b tC s4" text-anchor="start">3<tspan class="lbl">y</tspan></text>
<text x="225.8" y="48.0" class="bn small tA s1" text-anchor="start">১ম:</text><text x="255.8" y="48.0" class="num tA s1" text-anchor="start">2<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="283.8" y="48.0" class="num tA s1" text-anchor="start">÷</text>
<text x="297.8" y="48.0" class="num tA s1" text-anchor="start"><tspan class="lbl">x</tspan></text><text x="312.8" y="48.0" class="num tA s1" text-anchor="start">=</text><text x="326.8" y="48.0" class="num tA s1" text-anchor="start">2<tspan class="lbl">x</tspan></text>
<text x="225.8" y="118.0" class="bn small tC s4" text-anchor="start">২য়:</text><text x="255.8" y="118.0" class="num tC s4" text-anchor="start">−3<tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text><text x="297.2" y="118.0" class="num tC s4" text-anchor="start">÷</text>
<text x="311.2" y="118.0" class="num tC s4" text-anchor="start"><tspan class="lbl">x</tspan></text><text x="326.2" y="118.0" class="num tC s4" text-anchor="start">=</text><text x="340.2" y="118.0" class="num tC s4" text-anchor="start">−3<tspan class="lbl">y</tspan></text>
<text x="85.4" y="24.0" class="num" text-anchor="start">2<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="118.4" y="24.0" class="num" text-anchor="start">−</text><text x="132.4" y="24.0" class="num" text-anchor="start">7<tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text>
<text x="171.8" y="24.0" class="num" text-anchor="start">+</text><text x="185.8" y="24.0" class="num" text-anchor="start">6<tspan class="lbl">y</tspan><tspan dy="-6" font-size="10.5">2</tspan></text>
<text x="85.4" y="48.0" class="num tA s2" text-anchor="start">2<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="118.4" y="48.0" class="num tA s2" text-anchor="start">−</text>
<text x="132.4" y="48.0" class="num tA s2" text-anchor="start">4<tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text><text x="76.4" y="66.0" class="num small tB s3" text-anchor="start">(−)</text><text x="120.4" y="66.0" class="num small tB s3" text-anchor="start">(+)</text>
<line x1="74" y1="73" x2="216" y2="73" class="thin s3"/><text x="118.4" y="94.0" class="num s3" text-anchor="start">−</text><text x="132.4" y="94.0" class="num s3" text-anchor="start">3<tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text><text x="171.8" y="94.0" class="num s3" text-anchor="start">+</text>
<text x="185.8" y="94.0" class="num s3" text-anchor="start">6<tspan class="lbl">y</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="118.4" y="118.0" class="num tC s5" text-anchor="start">−</text>
<text x="132.4" y="118.0" class="num tC s5" text-anchor="start">3<tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text><text x="171.8" y="118.0" class="num tC s5" text-anchor="start">+</text>
<text x="185.8" y="118.0" class="num tC s5" text-anchor="start">6<tspan class="lbl">y</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="120.4" y="136.0" class="num small tB s6" text-anchor="start">(+)</text><text x="173.8" y="136.0" class="num small tB s6" text-anchor="start">(−)</text>
<line x1="115" y1="143" x2="216" y2="143" class="thin s6"/><text x="185.8" y="164.0" class="num b s6" text-anchor="start">0</text>
</svg>
:::

**প্রথম পদ:** $2x^2\div x=2x$ এবং $2x(x-2y)=2x^2-4xy$। বিয়োগে $-7xy-(-4xy)=-7xy+4xy=-3xy$। তাই নতুন ভাজ্য $-3xy+6y^2$।

**দ্বিতীয় পদ:** $-3xy\div x=-3y$। ঋণাত্মক পদকে ধনাত্মক পদ দিয়ে ভাগ করলে ভাগফল ঋণাত্মক। আর $-3y(x-2y)=-3xy+6y^2$। বিয়োগ করলে থাকে $0$।

**যাচাই:**
$$\begin{aligned}
(2x-3y)(x-2y) &= 2x^2-4xy-3xy+6y^2 \\
&= 2x^2-7xy+6y^2
\end{aligned}$$

**উত্তর:** নির্ণেয় ভাগফল $2x-3y$
:::
:::

### মাঝখানে কোনো ঘাত না থাকলে

::: concept ফাঁকা ঘর রেখে দাও
$305$ সংখ্যায় দশক নেই, তবু আমরা দশকের ঘরে $0$ রেখে জায়গাটা ধরে রাখি। তেমনি $16x^4+36x^2+81$ রাশিতে $x^3$ ও $x$-এর পদ নেই। একে $16x^4+0\cdot x^3+36x^2+0\cdot x+81$ ভাবা যায়। ভাগের সময় ওই দুই ঘর ফাঁকা রাখলে পরে যে $x^3$ বা $x$-এর পদ আসবে, তা ঠিক জায়গায় বসে।
:::

::: example উদাহরণ ১৮
$16x^4+36x^2+81$ কে $4x^2-6x+9$ দ্বারা ভাগ করো।

::: sol
রাশি দুটি $x$-এর ঘাতের অধঃক্রমে সাজানো আছে। ভাজ্যে $x^3$ ও $x$-এর ঘর ফাঁকা।

::: fig চিত্র: উদাহরণ ১৮ — ওপরে প্রতিটি ঘরের নাম লেখা
<svg viewBox="0 0 534 282" width="580" class="anim">
<rect x="115" y="14" width="48" height="264" class="nostroke fillA" opacity="0.45"/><text x="139.0" y="30.0" class="num tA" text-anchor="middle"><tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">4</tspan></text><rect x="163" y="14" width="56" height="264" class="nostroke fillGray" opacity="0.45"/>
<text x="191.4" y="30.0" class="num tA" text-anchor="middle"><tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">3</tspan></text><rect x="220" y="14" width="56" height="264" class="nostroke fillA" opacity="0.45"/>
<text x="247.8" y="30.0" class="num tA" text-anchor="middle"><tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><rect x="276" y="14" width="51" height="264" class="nostroke fillGray" opacity="0.45"/><text x="301.4" y="30.0" class="num tA" text-anchor="middle"><tspan class="lbl">x</tspan></text>
<rect x="327" y="14" width="41" height="264" class="nostroke fillA" opacity="0.45"/><text x="347.2" y="30.0" class="bn small tA" text-anchor="middle">ধ্রুবক</text><text x="6.0" y="60.0" class="num" text-anchor="start">4<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text>
<text x="35.0" y="60.0" class="num" text-anchor="start">−</text><text x="50.0" y="60.0" class="num" text-anchor="start">6<tspan class="lbl">x</tspan></text><text x="73.4" y="60.0" class="num" text-anchor="start">+</text><text x="88.4" y="60.0" class="num" text-anchor="start">9</text><path d="M102 44 q8 11 0 22" class="thin"/>
<path d="M377 44 q-8 11 0 22" class="thin"/><text x="384.6" y="60.0" class="num b tA s1" text-anchor="start">4<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="413.6" y="60.0" class="num b tC s4" text-anchor="start">+</text>
<text x="428.6" y="60.0" class="num b tC s4" text-anchor="start">6<tspan class="lbl">x</tspan></text><text x="452.0" y="60.0" class="num b tD s7" text-anchor="start">+</text><text x="467.0" y="60.0" class="num b tD s7" text-anchor="start">9</text><text x="376.6" y="84.0" class="bn small tA s1" text-anchor="start">১ম:</text>
<text x="406.6" y="84.0" class="num tA s1" text-anchor="start">16<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">4</tspan></text><text x="442.0" y="84.0" class="num tA s1" text-anchor="start">÷</text>
<text x="456.0" y="84.0" class="num tA s1" text-anchor="start">4<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="484.0" y="84.0" class="num tA s1" text-anchor="start">=</text>
<text x="498.0" y="84.0" class="num tA s1" text-anchor="start">4<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="376.6" y="154.0" class="bn small tC s4" text-anchor="start">২য়:</text>
<text x="406.6" y="154.0" class="num tC s4" text-anchor="start">24<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">3</tspan></text><text x="442.0" y="154.0" class="num tC s4" text-anchor="start">÷</text>
<text x="456.0" y="154.0" class="num tC s4" text-anchor="start">4<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="484.0" y="154.0" class="num tC s4" text-anchor="start">=</text><text x="498.0" y="154.0" class="num tC s4" text-anchor="start">6<tspan class="lbl">x</tspan></text>
<text x="376.6" y="224.0" class="bn small tD s7" text-anchor="start">৩য়:</text><text x="406.6" y="224.0" class="num tD s7" text-anchor="start">36<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="442.0" y="224.0" class="num tD s7" text-anchor="start">÷</text>
<text x="456.0" y="224.0" class="num tD s7" text-anchor="start">4<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="484.0" y="224.0" class="num tD s7" text-anchor="start">=</text><text x="498.0" y="224.0" class="num tD s7" text-anchor="start">9</text>
<text x="126.8" y="60.0" class="num" text-anchor="start">16<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">4</tspan></text><text x="223.6" y="60.0" class="num" text-anchor="start">+</text>
<text x="237.6" y="60.0" class="num" text-anchor="start">36<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="330.8" y="60.0" class="num" text-anchor="start">+</text><text x="344.8" y="60.0" class="num" text-anchor="start">81</text>
<text x="126.8" y="84.0" class="num tA s2" text-anchor="start">16<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">4</tspan></text><text x="167.2" y="84.0" class="num tA s2" text-anchor="start">−</text>
<text x="181.2" y="84.0" class="num tA s2" text-anchor="start">24<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">3</tspan></text><text x="223.6" y="84.0" class="num tA s2" text-anchor="start">+</text>
<text x="237.6" y="84.0" class="num tA s2" text-anchor="start">36<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="117.8" y="102.0" class="num small tB s3" text-anchor="start">(−)</text><text x="169.2" y="102.0" class="num small tB s3" text-anchor="start">(+)</text>
<text x="225.6" y="102.0" class="num small tB s3" text-anchor="start">(−)</text><line x1="116" y1="109" x2="367" y2="109" class="thin s3"/><text x="181.2" y="130.0" class="num s3" text-anchor="start">24<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">3</tspan></text>
<text x="330.8" y="130.0" class="num s3" text-anchor="start">+</text><text x="344.8" y="130.0" class="num s3" text-anchor="start">81</text><text x="181.2" y="154.0" class="num tC s5" text-anchor="start">24<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">3</tspan></text>
<text x="223.6" y="154.0" class="num tC s5" text-anchor="start">−</text><text x="237.6" y="154.0" class="num tC s5" text-anchor="start">36<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="280.0" y="154.0" class="num tC s5" text-anchor="start">+</text>
<text x="294.0" y="154.0" class="num tC s5" text-anchor="start">54<tspan class="lbl">x</tspan></text><text x="169.2" y="172.0" class="num small tB s6" text-anchor="start">(−)</text><text x="225.6" y="172.0" class="num small tB s6" text-anchor="start">(+)</text>
<text x="282.0" y="172.0" class="num small tB s6" text-anchor="start">(−)</text><line x1="164" y1="179" x2="367" y2="179" class="thin s6"/><text x="237.6" y="200.0" class="num s6" text-anchor="start">36<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text>
<text x="280.0" y="200.0" class="num s6" text-anchor="start">−</text><text x="294.0" y="200.0" class="num s6" text-anchor="start">54<tspan class="lbl">x</tspan></text><text x="330.8" y="200.0" class="num s6" text-anchor="start">+</text><text x="344.8" y="200.0" class="num s6" text-anchor="start">81</text>
<text x="237.6" y="224.0" class="num tD s8" text-anchor="start">36<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="280.0" y="224.0" class="num tD s8" text-anchor="start">−</text><text x="294.0" y="224.0" class="num tD s8" text-anchor="start">54<tspan class="lbl">x</tspan></text>
<text x="330.8" y="224.0" class="num tD s8" text-anchor="start">+</text><text x="344.8" y="224.0" class="num tD s8" text-anchor="start">81</text><text x="225.6" y="242.0" class="num small tB s9" text-anchor="start">(−)</text><text x="282.0" y="242.0" class="num small tB s9" text-anchor="start">(+)</text>
<text x="332.8" y="242.0" class="num small tB s9" text-anchor="start">(−)</text><line x1="221" y1="249" x2="367" y2="249" class="thin s9"/><text x="344.8" y="270.0" class="num b s9" text-anchor="start">0</text>
</svg>
:::

**১ম পদ:** $16x^4\div4x^2=4x^2$
$$4x^2(4x^2-6x+9)=16x^4-24x^3+36x^2$$
বিয়োগে $x^3$-এর ঘরে $0-(-24x^3)=24x^3$, আর $x^2$-এর ঘরে $36x^2-36x^2=0$। নতুন ভাজ্য $24x^3+81$।

**২য় পদ:** $24x^3\div4x^2=6x$
$$6x(4x^2-6x+9)=24x^3-36x^2+54x$$
বিয়োগে $x^2$-এর ঘরে $0-(-36x^2)=36x^2$, আর $x$-এর ঘরে $0-54x=-54x$। নতুন ভাজ্য $36x^2-54x+81$।

**৩য় পদ:** $36x^2\div4x^2=9$
$$9(4x^2-6x+9)=36x^2-54x+81$$
বিয়োগ করলে থাকে $0$।

**যাচাই:**
$$\begin{aligned}
&(4x^2+6x+9)(4x^2-6x+9) \\
&= 16x^4-24x^3+36x^2+24x^3-36x^2+54x+36x^2-54x+81 \\
&= 16x^4+36x^2+81
\end{aligned}$$

**উত্তর:** নির্ণেয় ভাগফল $4x^2+6x+9$
:::
:::

::: tip মন্তব্য: নতুন ভাজ্যও সাজানো চাই
২য় ধাপের পরে নতুন ভাজ্যটি $36x^2-54x+81$ — এটিও $x$-এর ঘাতের অধঃক্রমে লেখা। $81+36x^2-54x$ লিখলে প্রথম পদ হতো $81$, আর তাকে $4x^2$ দিয়ে ভাগ করতে গিয়ে আটকে যেতে। ঘর ধরে লিখলে সাজানোর কাজ আপনা-আপনি হয়ে যায়।
:::
