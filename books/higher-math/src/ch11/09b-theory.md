### অক্ষের ছেদবিন্দু: $x$ ছেদক ও $y$ ছেদক

::: concept রেখা অক্ষকে কোথায় কাটে?
$x$ অক্ষের সব বিন্দুর কোটি $0$, আর $y$ অক্ষের সব বিন্দুর ভুজ $0$। তাই রেখা $x$ অক্ষকে কোথায় কাটে জানতে সমীকরণে $y=0$ বসাও; $y$ অক্ষকে কোথায় কাটে জানতে $x=0$ বসাও।
:::

::: formula ছেদকের সংজ্ঞা
- রেখা $x$ অক্ষকে $(p,0)$ বিন্দুতে ছেদ করলে $p$ হলো রেখাটির **$x$ ছেদক**।
- রেখা $y$ অক্ষকে $(0,q)$ বিন্দুতে ছেদ করলে $q$ হলো রেখাটির **$y$ ছেদক**।

ছেদক চিহ্নসহ একটি সংখ্যা; ধনাত্মক, ঋণাত্মক বা শূন্য হতে পারে।
:::

::: example উদাহরণ ২২
$y=3x+3$ সরলরেখাটি $P(t,4)$ বিন্দু দিয়ে যায়। $P$ এর স্থানাঙ্ক নির্ণয় করো। রেখাটি $x$ ও $y$ অক্ষকে যথাক্রমে $A$ ও $B$ বিন্দুতে ছেদ করলে $A$ ও $B$ এর স্থানাঙ্ক নির্ণয় করো।

::: sol
**$P$ বিন্দু:** $P(t,4)$ রেখার উপরে, তাই $x=t,\ y=4$ সমীকরণটি সিদ্ধ করবে।
$$\begin{aligned}
4&=3t+3 \\
3t&=1 \\
t&=\frac13
\end{aligned}$$
$\therefore P\left(\dfrac13,4\right)$

**$A$ বিন্দু:** $x$ অক্ষের উপরে $y=0$।
$$\begin{aligned}
0&=3x+3 \\
x&=-1
\end{aligned}$$
$\therefore A(-1,0)$

**$B$ বিন্দু:** $y$ অক্ষের উপরে $x=0$, তাই $y=3\cdot0+3=3$। $\therefore B(0,3)$

::: fig চিত্র: $y=3x+3$ রেখা এবং $A$, $B$, $P$ বিন্দু
<svg viewBox="0 0 292 340" width="290" class="anim">
<path d="M26 26V314M50 26V314M74 26V314M98 26V314M122 26V314M146 26V314M170 26V314M194 26V314M218 26V314M242 26V314M266 26V314M26 314H266M26 290H266M26 266H266M26 242H266M26 218H266M26 194H266M26 170H266M26 146H266M26 122H266M26 98H266M26 74H266M26 50H266M26 26H266" class="grid"/>
<line x1="18" y1="194" x2="274" y2="194" class="axis arrow2"/>
<line x1="146" y1="322" x2="146" y2="18" class="axis arrow2"/>
<text x="284" y="199" class="lbl" text-anchor="middle">X</text>
<text x="8" y="199" class="lbl" text-anchor="middle">X′</text>
<text x="146" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="146" y="334" class="lbl" text-anchor="middle">Y′</text>
<text x="194" y="207" class="num small" text-anchor="middle">2</text>
<text x="242" y="207" class="num small" text-anchor="middle">4</text>
<text x="141" y="102" class="num small" text-anchor="end">4</text>
<text x="141" y="54" class="num small" text-anchor="end">6</text>
<text x="141" y="246" class="num small" text-anchor="end">−2</text>
<text x="141" y="294" class="num small" text-anchor="end">−4</text>
<text x="162" y="209" class="lbl" text-anchor="end">O</text>
<circle cx="122" cy="194" r="3.2" class="dot s1"/>
<text x="115" y="187" class="num b s1" text-anchor="end">A(−1, 0)</text>
<circle cx="146" cy="122" r="3.2" class="dot s2"/>
<text x="155" y="130" class="num b s2" text-anchor="start">B(0, 3)</text>
<line x1="86" y1="302" x2="174.8" y2="35.6" pathLength="1" class="draw s3 hl"/>
<text x="181.8" y="43.2" class="num tB s3" text-anchor="start">y = 3x + 3</text>
<circle cx="154" cy="98" r="3.2" class="dot s4"/>
<text x="163" y="96" class="num b tA s4" text-anchor="start">P(1/3, 4)</text>
</svg>
:::

রেখাটির $x$ ছেদক $-1$ এবং $y$ ছেদক $3$।

**উত্তর:** $P\left(\dfrac13,4\right)$, $A(-1,0)$, $B(0,3)$
:::
:::

::: warn ছেদক ও ছেদবিন্দু এক জিনিস নয়
$A(-1,0)$ একটি **বিন্দু**, $x$ ছেদক $-1$ একটি **সংখ্যা**। আর $x$ ছেদক পেতে $x=0$ নয়, **$y=0$** বসাতে হয়।
:::

### ঢাল-ছেদক রূপ: $y=mx+c$

$y$ ছেদক $c$ মানে রেখাটি $(0,c)$ বিন্দু দিয়ে যায়। ঢাল $m$ হলে ঢাল-বিন্দু সূত্রে $(x_1,y_1)=(0,c)$ বসাও:
$$\begin{aligned}
y-c&=m(x-0) \\
y&=mx+c
\end{aligned}$$

::: formula উল্লম্ব নয় এমন সরলরেখার সাধারণ সমীকরণ
$$\boxed{\,y=mx+c\,}$$
$m$ = রেখার ঢাল, $c$ = $y$ ছেদক।
:::

::: fig চিত্র: $c$ বলে কোথা থেকে শুরু, $m$ বলে কতটা খাড়া (এখানে $y=\frac12x+2$)
<svg viewBox="0 0 404 276" width="400" class="anim">
<path d="M26 26V250M58 26V250M90 26V250M122 26V250M154 26V250M186 26V250M218 26V250M250 26V250M282 26V250M314 26V250M346 26V250M378 26V250M26 250H378M26 218H378M26 186H378M26 154H378M26 122H378M26 90H378M26 58H378M26 26H378" class="grid"/>
<line x1="18" y1="218" x2="386" y2="218" class="axis arrow2"/>
<line x1="186" y1="258" x2="186" y2="18" class="axis arrow2"/>
<text x="396" y="223" class="lbl" text-anchor="middle">X</text>
<text x="8" y="223" class="lbl" text-anchor="middle">X′</text>
<text x="186" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="186" y="270" class="lbl" text-anchor="middle">Y′</text>
<text x="180" y="233" class="lbl" text-anchor="end">O</text>
<circle cx="186" cy="154" r="3.2" class="dot s1"/>
<text x="178" y="144" class="num s1" text-anchor="end">(0, c)</text>
<line x1="189.8" y1="214.8" x2="189.8" y2="157.2" class="sC thick s1"/>
<text x="197" y="191" class="lbl tC b s1" text-anchor="start">c</text>
<line x1="38.8" y1="227.6" x2="358.8" y2="67.6" pathLength="1" class="draw s2 hl"/>
<text x="344.8" y="55.6" class="lbl tB s2" text-anchor="end">y = mx + c</text>
<line x1="186" y1="154" x2="250" y2="154" class="dash sA s3"/>
<line x1="250" y1="154" x2="250" y2="122" class="dash sA s3"/>
<text x="220" y="171" class="bn tA s3" text-anchor="middle">হাঁটা</text>
<text x="257" y="144" class="bn tA s3" text-anchor="start">ওঠা</text>
<text x="285.2" y="184.4" class="bn b tA s4" text-anchor="start">m = ওঠা / হাঁটা</text>
<path d="M92 218A34 34 0 0 0 88.4 202.8" class="arc s4"/>
<text x="98" y="211" class="lbl tB s4" text-anchor="start">θ</text>
</svg>
:::

::: concept রিকশাভাড়ার উদাহরণ
উঠলেই $20$ টাকা, তারপর প্রতি কিলোমিটারে $15$ টাকা। $x$ কিলোমিটারে ভাড়া $y=15x+20$। এখানে $c=20$ হলো শুরুর মান ($x=0$ তেও দিতে হয়), আর $m=15$ হলো প্রতি এককে বাড়ার হার।
:::

::: example $ax+by+c=0$ থেকে ঢাল ও ছেদক
$3x+4y-12=0$ রেখার ঢাল, $y$ ছেদক ও $x$ ছেদক নির্ণয় করো।

::: sol
$y$ কে একা করি:
$$\begin{aligned}
4y&=-3x+12 \\
y&=-\frac34x+3
\end{aligned}$$
$y=mx+c$ এর সঙ্গে তুলনা করে $m=-\dfrac34$, $c=3$।

$y=0$ বসালে $3x=12$, অর্থাৎ $x=4$।

**উত্তর:** ঢাল $-\dfrac34$, $y$ ছেদক $3$, $x$ ছেদক $4$
:::
:::

::: warn $y$ একা না হলে ঢাল পড়া যায় না
$3x+4y-12=0$ দেখে ঢাল $3$ বলা ভুল। আবার $ax+by+c=0$ এর $c$ আর $y=mx+c$ এর $c$ এক জিনিস নয়; এখানে $y$ ছেদক $-12$ নয়, $3$। আগে $y$ এর সহগ $1$ করে $y=mx+c$ আকারে আনো।
:::

### অক্ষের সমান্তরাল রেখা

::: concept কেন এক চলকের সমীকরণ?
$(3,-1),\ (3,0),\ (3,2),\ (3,50)$ বিন্দুগুলো একটির উপরে আরেকটি। কোটি যা খুশি হোক, ভুজ সব সময় $3$। তাই নিয়ম শুধু $x=3$; $y$ নিয়ে কোনো শর্তই নেই। একইভাবে সমতল রাস্তার সব বিন্দুর উচ্চতা সমান, তাই নিয়ম $y=b$।
:::

::: compare $y$ অক্ষের সমান্তরাল বনাম $x$ অক্ষের সমান্তরাল
| বৈশিষ্ট্য | $x=a$ | $y=b$ |
|---|---|---|
| কোন অক্ষের সমান্তরাল | $y$ অক্ষের | $x$ অক্ষের |
| কোন অক্ষের উপর লম্ব | $x$ অক্ষের | $y$ অক্ষের |
| ঢাল | অসংজ্ঞায়িত | $0$ |
| $y=mx+c$ আকারে | লেখা যায় না | $m=0,\ c=b$ |
| ধ্রুবক ধনাত্মক হলে | $y$ অক্ষের ডানে | $x$ অক্ষের উপরে |
| ধ্রুবক ঋণাত্মক হলে | $y$ অক্ষের বামে | $x$ অক্ষের নিচে |
| ধ্রুবক শূন্য হলে | $x=0$, স্বয়ং $y$ অক্ষ | $y=0$, স্বয়ং $x$ অক্ষ |
:::

::: warn নাম দেখে গুলিয়ে ফেলো না
$x=a$ রেখাটি $x$ অক্ষের সমান্তরাল নয়, **$y$ অক্ষের** সমান্তরাল। আর $x$ অক্ষের সমীকরণ $y=0$, $y$ অক্ষের সমীকরণ $x=0$।
:::

::: example সমান্তরাল রেখার সমীকরণ
(ক) $(2,1)$ ও $(2,5)$ এবং (খ) $(-1,3)$ ও $(4,3)$ বিন্দুগামী রেখার সমীকরণ নির্ণয় করো।

::: sol
**(ক)** ভুজ দুটি সমান, $x_1=x_2=2$। রেখাটি উল্লম্ব, সমীকরণ $x=2$।

**(খ)** ঢাল $m=\dfrac{3-3}{4-(-1)}=0$। তাই $y-3=0\,(x+1)$, অর্থাৎ $y=3$।

**উত্তর:** (ক) $x=2$, (খ) $y=3$
:::
:::

### $a,\ b,\ c$ এর চিহ্ন বদলালে রেখা কোথায় যায়

::: fig চিত্র: (ক) $a,b,c>0$ (খ) $a,b,c<0$ (গ) মূলবিন্দুগামী রেখা ও দুই অক্ষ
<svg viewBox="0 0 672 250" width="640" class="anim">
<g transform="translate(0 0)">
<line x1="18" y1="122" x2="202" y2="122" class="axis arrow2"/>
<line x1="98" y1="202" x2="98" y2="18" class="axis arrow2"/>
<text x="212" y="127" class="lbl" text-anchor="middle">X</text>
<text x="8" y="127" class="lbl" text-anchor="middle">X′</text>
<text x="98" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="98" y="214" class="lbl" text-anchor="middle">Y′</text>
<text x="94" y="137" class="lbl" text-anchor="end">O</text>
<line x1="28.4" y1="139.5" x2="184.4" y2="30.3" pathLength="1" class="draw s1 hl"/>
<text x="188.4" y="24.3" class="lbl small tB s1" text-anchor="end">y = mx + c</text>
<path d="M75.4 122A22 22 0 0 0 71.4 109.4" class="arc s1"/>
<text x="79" y="117" class="lbl small tB s1" text-anchor="start">θ</text>
<line x1="100.9" y1="119.6" x2="100.9" y2="93.2" class="sC thick s1"/>
<text x="105" y="112.6" class="lbl tC s1" text-anchor="start">c</text>
<line x1="150.8" y1="184.4" x2="150.8" y2="40.4" class="sA s2"/>
<text x="155.8" y="174.8" class="lbl small tA s2" text-anchor="start">x = a</text>
<text x="126.4" y="136" class="lbl tA s2" text-anchor="middle">a</text>
<line x1="28.4" y1="69.2" x2="191.6" y2="69.2" class="sD s3"/>
<text x="26" y="63.2" class="lbl small tD s3" text-anchor="start">y = b</text>
<text x="110" y="242" class="bn b" text-anchor="middle">(ক)</text>
</g>
<g transform="translate(226 0)">
<line x1="18" y1="122" x2="202" y2="122" class="axis arrow2"/>
<line x1="98" y1="202" x2="98" y2="18" class="axis arrow2"/>
<text x="212" y="127" class="lbl" text-anchor="middle">X</text>
<text x="8" y="127" class="lbl" text-anchor="middle">X′</text>
<text x="98" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="98" y="214" class="lbl" text-anchor="middle">Y′</text>
<text x="94" y="116" class="lbl" text-anchor="end">O</text>
<line x1="66.8" y1="187.5" x2="194" y2="47.6" pathLength="1" class="draw s1 hl"/>
<text x="183.6" y="40" class="lbl small tB s1" text-anchor="end">y = mx + c</text>
<line x1="100.9" y1="124.4" x2="100.9" y2="150.8" class="sC thick s1"/>
<text x="93" y="139.4" class="lbl tC s1" text-anchor="end">c</text>
<line x1="54.8" y1="189.2" x2="54.8" y2="40.4" class="sA s2"/>
<text x="58.8" y="50" class="lbl small tA s2" text-anchor="start">x = a</text>
<text x="75.2" y="136" class="lbl tA s2" text-anchor="middle">a</text>
<line x1="28.4" y1="172.4" x2="191.6" y2="172.4" class="sD s3"/>
<text x="191.6" y="186.4" class="lbl small tD s3" text-anchor="end">y = b</text>
<text x="110" y="242" class="bn b" text-anchor="middle">(খ)</text>
</g>
<g transform="translate(452 0)">
<line x1="18" y1="122" x2="202" y2="122" class="axis arrow2"/>
<line x1="98" y1="202" x2="98" y2="18" class="axis arrow2"/>
<text x="212" y="127" class="lbl" text-anchor="middle">X</text>
<text x="8" y="127" class="lbl" text-anchor="middle">X′</text>
<text x="98" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="98" y="214" class="lbl" text-anchor="middle">Y′</text>
<text x="101" y="148" class="lbl" text-anchor="start">O</text>
<line x1="33.2" y1="186.8" x2="177.2" y2="42.8" pathLength="1" class="draw s1 hl"/>
<text x="167.2" y="36.8" class="num small tB s1" text-anchor="middle">y = mx (m > 0)</text>
<line x1="26" y1="64.4" x2="177.2" y2="185.4" pathLength="1" class="draw s2 sC"/>
<text x="169.2" y="200.4" class="num small tC s2" text-anchor="middle">y = mx (m < 0)</text>
<text x="194" y="116" class="num small tD s3" text-anchor="end">y = 0</text>
<text x="93" y="40.4" class="num small tA s3" text-anchor="end">x = 0</text>
<text x="110" y="242" class="bn b" text-anchor="middle">(গ)</text>
</g>
</svg>
:::

::: cards তিনটি ছবি যা বলছে
- **(ক) $a,b,c>0$**
  $y=mx+c$ রেখা $y$ অক্ষকে মূলবিন্দুর **উপরে** $c$ একক দূরে কাটে। $x=a$ ডানে, $y=b$ উপরে।
- **(খ) $a,b,c<0$**
  $y=mx+c$ রেখা $y$ অক্ষকে মূলবিন্দুর **নিচে** $\lvert c\rvert$ একক দূরে কাটে। $x=a$ বামে, $y=b$ নিচে।
- **(গ) ধ্রুবক শূন্য**
  $c=0$ হলে $y=mx$, রেখা $(0,0)$ দিয়ে যায়। $a=0$ হলে $y$ অক্ষ, $b=0$ হলে $x$ অক্ষ।
:::

::: tip $m$ এর চিহ্ন দেখে কোণ
$m=\tan\theta$, যেখানে $\theta$ হলো $x$ অক্ষের ধনাত্মক দিকের সঙ্গে রেখার কোণ। $m>0$ হলে $\theta$ সূক্ষ্মকোণ, রেখা ডানে উঠে যায়। $m<0$ হলে $\theta$ স্থূলকোণ, রেখা ডানে নেমে যায়।
:::

### সমীকরণ থেকে রেখা আঁকা

::: steps দুই ছেদবিন্দু দিয়ে রেখা আঁকা
1. **$y=mx+c$ করো:** ঢাল $m$ ও $y$ ছেদক $c$ পড়ে নাও।
2. **$x=0$ বসাও:** $y$ অক্ষের ছেদবিন্দু $(0,c)$ পাবে।
3. **$y=0$ বসাও:** $x$ অক্ষের ছেদবিন্দু পাবে।
4. **যোগ করো:** দুটি বিন্দু বসিয়ে স্কেল দিয়ে রেখা টানো, দুই দিকেই বিন্দু ছাড়িয়ে বাড়িয়ে দাও।
5. **যাচাই করো:** আরেকটি $x$ বসিয়ে দেখো বিন্দুটি রেখায় পড়ে কি না।
:::

::: example উদাহরণ ২৩
$y-2x+3=0$ রেখার ঢাল ও ছেদক নির্ণয় করো। কার্তেসীয় তলে রেখাটি আঁকো।

::: sol
$$\begin{aligned}
y-2x+3&=0 \\
y&=2x-3
\end{aligned}$$
$y=mx+c$ এর সঙ্গে তুলনা করে ঢাল $m=2$ এবং $y$ ছেদক $c=-3$।

ধরো রেখাটি $x$ ও $y$ অক্ষকে $A$ ও $B$ বিন্দুতে ছেদ করে।

- $y=0$ বসালে $2x=3$, $x=\dfrac32$। $\therefore A\left(\dfrac32,0\right)$, অর্থাৎ $x$ ছেদক $\dfrac32$।
- $x=0$ বসালে $y=-3$। $\therefore B(0,-3)$

::: fig চিত্র: $y=2x-3$ রেখা অঙ্কন
<svg viewBox="0 0 304 332" width="310" class="anim">
<path d="M26 26V306M54 26V306M82 26V306M110 26V306M138 26V306M166 26V306M194 26V306M222 26V306M250 26V306M278 26V306M26 306H278M26 278H278M26 250H278M26 222H278M26 194H278M26 166H278M26 138H278M26 110H278M26 82H278M26 54H278M26 26H278" class="grid"/>
<line x1="18" y1="166" x2="286" y2="166" class="axis arrow2"/>
<line x1="138" y1="314" x2="138" y2="18" class="axis arrow2"/>
<text x="296" y="171" class="lbl" text-anchor="middle">X</text>
<text x="8" y="171" class="lbl" text-anchor="middle">X′</text>
<text x="138" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="138" y="326" class="lbl" text-anchor="middle">Y′</text>
<text x="82" y="179" class="num small" text-anchor="middle">−2</text>
<text x="133" y="114" class="num small" text-anchor="end">2</text>
<text x="133" y="58" class="num small" text-anchor="end">4</text>
<text x="133" y="226" class="num small" text-anchor="end">−2</text>
<text x="132" y="181" class="lbl" text-anchor="end">O</text>
<circle cx="180" cy="166" r="3.2" class="dot s1"/>
<text x="190" y="184" class="num b s1" text-anchor="start">A(3/2, 0)</text>
<circle cx="138" cy="250" r="3.2" class="dot s2"/>
<text x="148" y="257" class="num b s2" text-anchor="start">B(0, −3)</text>
<line x1="112.8" y1="300.4" x2="247.2" y2="31.6" pathLength="1" class="draw s3 hl"/>
<text x="219.2" y="57.6" class="num tB s3" text-anchor="end">y = 2x − 3</text>
<circle cx="222" cy="82" r="3.2" class="dot s4"/>
<text x="231" y="89" class="num tA s4" text-anchor="start">(3, 3)</text>
</svg>
:::

**যাচাই:** $x=3$ হলে $y=2\cdot3-3=3$; ছবিতে $(3,3)$ রেখার উপরেই আছে।

**উত্তর:** ঢাল $2$, $y$ ছেদক $-3$, $x$ ছেদক $\dfrac32$
:::
:::

::: warn কখন দুই ছেদবিন্দু পাওয়া যায় না
$y=2x$ দুই অক্ষকেই $(0,0)$ তে কাটে, তাই বিন্দু পাওয়া যায় একটিই। তখন অন্য একটি $x$ নাও, যেমন $x=1$ হলে $(1,2)$। আর $y=b$ বা $x=a$ রেখা (যেখানে $a,b\neq0$) একটি অক্ষকেই কাটে; সেটি আঁকতে ঐ বিন্দু দিয়ে অপর অক্ষের সমান্তরাল রেখা টানো।
:::
