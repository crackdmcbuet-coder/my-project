::: q ৮
দেওয়া আছে, $y=2^x$

(ক) প্রদত্ত ফাংশনটির ডোমেন এবং রেঞ্জ নির্ণয় করো।

(খ) ফাংশনটির লেখচিত্র অঙ্কন করো এবং এর বৈশিষ্ট্যগুলি লেখো।

(গ) ফাংশনটির বিপরীত ফাংশন নির্ণয় করে এটি এক-এক কিনা তা নির্ধারণ করো এবং বিপরীত ফাংশনটির লেখচিত্র আঁকো।
:::
::: sol
**(ক)** ধরি, $y=f(x)=2^x$।

**ডোমেন:** $x$ এর যেকোনো বাস্তব মানের জন্য $2^x$ এর একটি নির্দিষ্ট বাস্তব মান আছে। তাই $D_f=R=(-\infty,\,\infty)$।

**রেঞ্জ:** ভিত্তি $2>0$, তাই $x$ ধনাত্মক, ঋণাত্মক বা শূন্য যা-ই হোক, $2^x>0$। আবার যেকোনো $y>0$ নিলে $x=\log_2y$ একটি বাস্তব সংখ্যা এবং $2^x=y$। অর্থাৎ সব ধনাত্মক সংখ্যাই পাওয়া যায়। তাই $R_f=(0,\,\infty)$।

**উত্তর:** ডোমেন $(-\infty,\,\infty)$, রেঞ্জ $(0,\,\infty)$

**(খ)** $x$ এর কয়েকটি মানের জন্য $y=2^x$ এর মান বের করি:

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $y=2^x$ | $\dfrac18$ | $\dfrac14$ | $\dfrac12$ | $1$ | $2$ | $4$ | $8$ |

$1$ ঘর $=1$ একক ধরে বিন্দুগুলো বসাই এবং মসৃণ বক্ররেখা দিয়ে যোগ করি।

::: fig চিত্র: $y=2^x$ এর লেখচিত্র
<svg viewBox="0 0 356 356" width="380" class="anim">
<path d="M28 28V328M58 28V328M88 28V328M118 28V328M148 28V328M178 28V328M208 28V328M238 28V328M268 28V328M298 28V328M328 28V328M28 328H328M28 298H328M28 268H328M28 238H328M28 208H328M28 178H328M28 148H328M28 118H328M28 88H328M28 58H328M28 28H328" class="grid"/>
<line x1="19" y1="298" x2="337" y2="298" class="axis arrow2"/>
<line x1="178" y1="337" x2="178" y2="19" class="axis arrow2"/>
<text x="347" y="303" class="lbl small" text-anchor="middle">X</text>
<text x="9" y="303" class="lbl small" text-anchor="middle">X′</text>
<text x="192" y="15" class="lbl small" text-anchor="middle">Y</text>
<text x="192" y="349" class="lbl small" text-anchor="middle">Y′</text>
<text x="170" y="313" class="lbl small" text-anchor="middle">O</text>
<text x="28" y="313" class="num small" text-anchor="middle">−5</text>
<text x="58" y="313" class="num small" text-anchor="middle">−4</text>
<text x="88" y="313" class="num small" text-anchor="middle">−3</text>
<text x="118" y="313" class="num small" text-anchor="middle">−2</text>
<text x="148" y="313" class="num small" text-anchor="middle">−1</text>
<text x="208" y="313" class="num small" text-anchor="middle">1</text>
<text x="238" y="313" class="num small" text-anchor="middle">2</text>
<text x="268" y="313" class="num small" text-anchor="middle">3</text>
<text x="298" y="313" class="num small" text-anchor="middle">4</text>
<text x="328" y="313" class="num small" text-anchor="middle">5</text>
<text x="172" y="332" class="num small" text-anchor="end">−1</text>
<text x="172" y="272" class="num small" text-anchor="end">1</text>
<text x="172" y="242" class="num small" text-anchor="end">2</text>
<text x="172" y="212" class="num small" text-anchor="end">3</text>
<text x="172" y="182" class="num small" text-anchor="end">4</text>
<text x="172" y="152" class="num small" text-anchor="end">5</text>
<text x="172" y="122" class="num small" text-anchor="end">6</text>
<text x="172" y="92" class="num small" text-anchor="end">7</text>
<text x="172" y="62" class="num small" text-anchor="end">8</text>
<text x="172" y="32" class="num small" text-anchor="end">9</text>
<circle cx="88" cy="294.2" r="3" class="dot s1"/>
<circle cx="118" cy="290.5" r="3" class="dot s1"/>
<circle cx="148" cy="283" r="3" class="dot s1"/>
<circle cx="178" cy="268" r="3" class="dot s1"/>
<circle cx="208" cy="238" r="3" class="dot s1"/>
<circle cx="238" cy="178" r="3" class="dot s1"/>
<circle cx="268" cy="58" r="3" class="dot s1"/>
<path d="M28 297.1 L32.1 297 L36.1 296.9 L40.2 296.8 L44.3 296.6 L48.3 296.5 L52.4 296.4 L56.5 296.2 L60.6 296 L64.6 295.8 L68.7 295.6 L72.8 295.4 L76.8 295.1 L80.9 294.8 L85 294.5 L89 294.2 L93.1 293.8 L97.2 293.4 L101.2 292.9 L105.3 292.4 L109.4 291.9 L113.4 291.2 L117.5 290.6 L121.6 289.9 L125.7 289 L129.7 288.2 L133.8 287.2 L137.9 286.1 L141.9 285 L146 283.7 L150.1 282.3 L154.1 280.7 L158.2 279 L162.3 277.1 L166.3 275.1 L170.4 272.8 L174.5 270.3 L178.5 267.6 L182.6 264.6 L186.7 261.3 L190.8 257.7 L194.8 253.8 L198.9 249.4 L203 244.6 L207 239.3 L211.1 233.6 L215.2 227.2 L219.2 220.2 L223.3 212.6 L227.4 204.1 L231.4 194.9 L235.5 184.7 L239.6 173.6 L243.6 161.3 L247.7 147.8 L251.8 133 L255.9 116.7 L259.9 98.9 L264 79.2 L268.1 57.7 L272.1 34" pathLength="1" class="draw thick sA s2"/>
<text x="217" y="244" class="num small s1" text-anchor="start">(1, 2)</text>
<text x="247" y="184" class="num small s1" text-anchor="start">(2, 4)</text>
<text x="277" y="64" class="num small s1" text-anchor="start">(3, 8)</text>
<text x="185" y="280" class="num small s1" text-anchor="start">(0, 1)</text>
<text x="82" y="260" class="num tA b s2" text-anchor="middle">y = 2<tspan dy="-6" font-size="11">x</tspan></text>
</svg>
:::

**বৈশিষ্ট্য:**

1. লেখচিত্রটি $(0,\,1)$ বিন্দু দিয়ে যায়, কারণ $2^0=1$।
2. $y$ সর্বদা ধনাত্মক, তাই পুরো লেখচিত্র $x$-অক্ষের উপরে থাকে।
3. $x$ বাড়লে $y$ সবসময় বাড়ে; $x$ এর মান $1$ বাড়লে $y$ দ্বিগুণ হয়। $x\to\infty$ হলে $y\to\infty$।
4. বামদিকে গেলে লেখচিত্র $x$-অক্ষের ক্রমশ কাছে আসে, কিন্তু কখনো ছোঁয় না। $x\to-\infty$ হলে $y\to0$।
5. লেখচিত্রটি অবিচ্ছিন্ন, কোথাও ভাঙা নেই।

**(গ)** **এক-এক কিনা:** ধরি, $f(x_1)=f(x_2)$।
$$\begin{aligned}
2^{x_1} &= 2^{x_2} \\
\Rightarrow x_1 &= x_2 && [\because a^m=a^n \Rightarrow m=n,\ a>0,\ a\neq1]
\end{aligned}$$
দুটি মান সমান হলে $x$-ও সমান, তাই $f(x)=2^x$ ফাংশনটি **এক-এক**। কোডোমেন $(0,\,\infty)$ নিলে এর বিপরীত ফাংশন আছে।

**বিপরীত ফাংশন:** $y=2^x$ থেকে $x$ কে $y$ এর মাধ্যমে প্রকাশ করি।
$$\begin{aligned}
y &= 2^x \\
\Rightarrow x &= \log_2y && [\text{লগারিদমের সংজ্ঞা}] \\
\Rightarrow f^{-1}(y) &= \log_2y \\
\therefore f^{-1}(x) &= \log_2x,\quad x>0 && [y \text{ এর জায়গায় } x \text{ লিখে}]
\end{aligned}$$

বিপরীত ফাংশনটিও এক-এক: $\log_2x_1=\log_2x_2$ হলে $x_1=2^{\log_2x_2}=x_2$।

**বিপরীত ফাংশনের লেখচিত্র:** (খ)-এর ছকের $x$ ও $y$ অদলবদল করলেই $y=\log_2x$ এর ছক পাওয়া যায়।

| $x$ | $\dfrac18$ | $\dfrac14$ | $\dfrac12$ | $1$ | $2$ | $4$ | $8$ |
|---|---|---|---|---|---|---|---|
| $y=\log_2x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |

::: fig চিত্র: $y=2^x$ ও এর বিপরীত ফাংশন $y=\log_2x$ পরস্পর $y=x$ রেখার প্রতিফলন
<svg viewBox="0 0 420 420" width="420" class="anim">
<path d="M28 28V392M56 28V392M84 28V392M112 28V392M140 28V392M168 28V392M196 28V392M224 28V392M252 28V392M280 28V392M308 28V392M336 28V392M364 28V392M392 28V392M28 392H392M28 364H392M28 336H392M28 308H392M28 280H392M28 252H392M28 224H392M28 196H392M28 168H392M28 140H392M28 112H392M28 84H392M28 56H392M28 28H392" class="grid"/>
<line x1="19" y1="280" x2="401" y2="280" class="axis arrow2"/>
<line x1="140" y1="401" x2="140" y2="19" class="axis arrow2"/>
<text x="411" y="285" class="lbl small" text-anchor="middle">X</text>
<text x="9" y="285" class="lbl small" text-anchor="middle">X′</text>
<text x="154" y="15" class="lbl small" text-anchor="middle">Y</text>
<text x="154" y="413" class="lbl small" text-anchor="middle">Y′</text>
<text x="130" y="275" class="lbl small" text-anchor="middle">O</text>
<text x="28" y="295" class="num small" text-anchor="middle">−4</text>
<text x="56" y="295" class="num small" text-anchor="middle">−3</text>
<text x="84" y="295" class="num small" text-anchor="middle">−2</text>
<text x="112" y="295" class="num small" text-anchor="middle">−1</text>
<text x="196" y="295" class="num small" text-anchor="middle">2</text>
<text x="224" y="295" class="num small" text-anchor="middle">3</text>
<text x="252" y="295" class="num small" text-anchor="middle">4</text>
<text x="280" y="295" class="num small" text-anchor="middle">5</text>
<text x="308" y="295" class="num small" text-anchor="middle">6</text>
<text x="336" y="295" class="num small" text-anchor="middle">7</text>
<text x="364" y="295" class="num small" text-anchor="middle">8</text>
<text x="392" y="295" class="num small" text-anchor="middle">9</text>
<text x="134" y="396" class="num small" text-anchor="end">−4</text>
<text x="134" y="368" class="num small" text-anchor="end">−3</text>
<text x="134" y="340" class="num small" text-anchor="end">−2</text>
<text x="134" y="312" class="num small" text-anchor="end">−1</text>
<text x="134" y="228" class="num small" text-anchor="end">2</text>
<text x="134" y="200" class="num small" text-anchor="end">3</text>
<text x="134" y="172" class="num small" text-anchor="end">4</text>
<text x="134" y="144" class="num small" text-anchor="end">5</text>
<text x="134" y="116" class="num small" text-anchor="end">6</text>
<text x="134" y="88" class="num small" text-anchor="end">7</text>
<text x="134" y="60" class="num small" text-anchor="end">8</text>
<text x="134" y="32" class="num small" text-anchor="end">9</text>
<path d="M28 278.2 L31.3 278.1 L34.7 277.9 L38 277.8 L41.3 277.6 L44.7 277.4 L48 277.1 L51.3 276.9 L54.6 276.6 L58 276.3 L61.3 276 L64.6 275.7 L68 275.3 L71.3 274.9 L74.6 274.4 L78 274 L81.3 273.5 L84.6 272.9 L88 272.3 L91.3 271.6 L94.6 270.9 L97.9 270.1 L101.3 269.3 L104.6 268.3 L107.9 267.3 L111.3 266.3 L114.6 265.1 L117.9 263.8 L121.3 262.4 L124.6 260.9 L127.9 259.2 L131.3 257.4 L134.6 255.5 L137.9 253.4 L141.2 251.1 L144.6 248.6 L147.9 245.9 L151.2 243 L154.6 239.8 L157.9 236.4 L161.2 232.6 L164.6 228.6 L167.9 224.1 L171.2 219.3 L174.6 214.1 L177.9 208.5 L181.2 202.3 L184.5 195.6 L187.9 188.4 L191.2 180.5 L194.5 172 L197.9 162.7 L201.2 152.6 L204.5 141.7 L207.9 129.8 L211.2 116.8 L214.5 102.8 L217.9 87.6 L221.2 71.1 L224.5 53.1 L227.9 33.6" pathLength="1" class="draw thick sA s1"/>
<line x1="33.6" y1="386.4" x2="386.4" y2="33.6" class="dash s2"/>
<circle cx="143.5" cy="364" r="3" class="dot s3"/>
<circle cx="147" cy="336" r="3" class="dot s3"/>
<circle cx="154" cy="308" r="3" class="dot s3"/>
<circle cx="168" cy="280" r="3" class="dot s3"/>
<circle cx="196" cy="252" r="3" class="dot s3"/>
<circle cx="252" cy="224" r="3" class="dot s3"/>
<circle cx="364" cy="196" r="3" class="dot s3"/>
<path d="M141.9 389.2 L142 386.4 L142.2 383.6 L142.3 380.8 L142.5 377.9 L142.7 375.1 L142.8 372.3 L143.1 369.5 L143.3 366.7 L143.5 363.9 L143.8 361 L144 358.2 L144.3 355.4 L144.6 352.6 L145 349.8 L145.3 347 L145.7 344.2 L146.1 341.3 L146.6 338.5 L147 335.7 L147.6 332.9 L148.1 330.1 L148.7 327.3 L149.3 324.5 L150 321.6 L150.7 318.8 L151.5 316 L152.3 313.2 L153.2 310.4 L154.2 307.6 L155.2 304.7 L156.3 301.9 L157.4 299.1 L158.7 296.3 L160.1 293.5 L161.5 290.7 L163 287.9 L164.7 285 L166.5 282.2 L168.4 279.4 L170.5 276.6 L172.7 273.8 L175 271 L177.5 268.2 L180.3 265.3 L183.2 262.5 L186.3 259.7 L189.6 256.9 L193.2 254.1 L197 251.3 L201.1 248.4 L205.6 245.6 L210.3 242.8 L215.4 240 L220.8 237.2 L226.6 234.4 L232.9 231.6 L239.6 228.7 L246.8 225.9 L254.5 223.1 L262.7 220.3 L271.6 217.5 L281.1 214.7 L291.3 211.9 L302.2 209 L313.9 206.2 L326.5 203.4 L339.9 200.6 L354.3 197.8 L369.8 195 L386.4 192.1" pathLength="1" class="draw thick sB s4"/>
<circle cx="56" cy="276.5" r="3" class="dot s1"/>
<circle cx="84" cy="273" r="3" class="dot s1"/>
<circle cx="112" cy="266" r="3" class="dot s1"/>
<circle cx="140" cy="252" r="3" class="dot s1"/>
<circle cx="168" cy="224" r="3" class="dot s1"/>
<circle cx="196" cy="168" r="3" class="dot s1"/>
<circle cx="224" cy="56" r="3" class="dot s1"/>
<text x="210" y="60" class="num tA b s1" text-anchor="end">y = 2<tspan dy="-6" font-size="11">x</tspan></text>
<text x="336" y="229" class="num tB b s4" text-anchor="middle">y = log<tspan dy="4" font-size="11">2</tspan><tspan dy="-4"> x</tspan></text>
<text x="344" y="96" class="num b s2" text-anchor="start">y = x</text>
<text x="171" y="295" class="num small" text-anchor="start">1</text>
<text x="134" y="248" class="num small" text-anchor="end">1</text>
</svg>
:::

$y=\log_2x$ এর লেখচিত্র $(1,\,0)$ বিন্দু দিয়ে যায় এবং $y$-অক্ষের ডানপাশে থাকে। এর ডোমেন $(0,\,\infty)$ ও রেঞ্জ $(-\infty,\,\infty)$, অর্থাৎ $y=2^x$ এর ডোমেন ও রেঞ্জ জায়গা বদল করেছে।

**উত্তর:** বিপরীত ফাংশন $f^{-1}(x)=\log_2x,\ x>0$; ফাংশনটি এক-এক (বিপরীত ফাংশনটিও এক-এক)
:::
