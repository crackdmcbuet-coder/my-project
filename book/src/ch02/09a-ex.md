::: q ১২
নিচের অন্বয়গুলো থেকে ডোমেন এবং রেঞ্জ নির্ণয় করো।

(ক) $R=\{(2,1),(2,2),(2,3)\}$

(খ) $S=\{(-2,4),(-1,1),(0,0),(1,1),(2,4)\}$

(গ) $F=\left\{\left(\dfrac12,0\right),(1,1),(1,-1),\left(\dfrac52,2\right),\left(\dfrac52,-2\right)\right\}$
:::
::: sol
ক্রমজোড়গুলোর প্রথম উপাদান নিয়ে ডোমেন, দ্বিতীয় উপাদান নিয়ে রেঞ্জ। একই উপাদান বারবার এলেও সেটে একবারই লিখব।

**(ক)** $R$-এর ক্রমজোড়গুলোর প্রথম উপাদান $2,\,2,\,2$ এবং দ্বিতীয় উপাদান $1,\,2,\,3$।

$\therefore$ ডোমেন $R=\{2\}$ এবং রেঞ্জ $R=\{1,2,3\}$

::: fig চিত্র: অন্বয় $R$ — একটি উপাদান $2$ থেকেই তিনটি তীর বেরিয়েছে
<svg viewBox="0 0 320 190" width="290" class="anim">
<ellipse cx="75" cy="105" rx="42" ry="70" class="fillA sA s1"/>
<ellipse cx="245" cy="105" rx="42" ry="70" class="fillB sB s2"/>
<text x="75" y="24" class="bn tA s1" text-anchor="middle">ডোমেন</text>
<text x="245" y="24" class="bn tB s2" text-anchor="middle">রেঞ্জ</text>
<text x="68" y="110" class="num s1" text-anchor="middle">2</text>
<text x="252" y="65" class="num s2" text-anchor="middle">1</text>
<text x="252" y="110" class="num s2" text-anchor="middle">2</text>
<text x="252" y="155" class="num s2" text-anchor="middle">3</text>
<line x1="80" y1="101" x2="238" y2="62" class="arrow s3"/>
<line x1="80" y1="105" x2="238" y2="105" class="arrow s4"/>
<line x1="80" y1="109" x2="238" y2="148" class="arrow s5"/>
</svg>
:::

**(খ)** $S$-এর ক্রমজোড়গুলোর প্রথম উপাদান $-2,\,-1,\,0,\,1,\,2$ এবং দ্বিতীয় উপাদান $4,\,1,\,0,\,1,\,4$।

দ্বিতীয় উপাদানে $1$ ও $4$ দুবার করে আছে; সেটে একবার করে লিখি।

$\therefore$ ডোমেন $S=\{-2,-1,0,1,2\}$ এবং রেঞ্জ $S=\{0,1,4\}$

**(গ)** $F$-এর ক্রমজোড়গুলোর প্রথম উপাদান $\dfrac12,\,1,\,1,\,\dfrac52,\,\dfrac52$ এবং দ্বিতীয় উপাদান $0,\,1,\,-1,\,2,\,-2$।

$\therefore$ ডোমেন $F=\left\{\dfrac12,1,\dfrac52\right\}$ এবং রেঞ্জ $F=\{-2,-1,0,1,2\}$

**উত্তর:** (ক) ডোমেন $\{2\}$, রেঞ্জ $\{1,2,3\}$

(খ) ডোমেন $\{-2,-1,0,1,2\}$, রেঞ্জ $\{0,1,4\}$

(গ) ডোমেন $\left\{\dfrac12,1,\dfrac52\right\}$, রেঞ্জ $\{-2,-1,0,1,2\}$
:::

::: q ১৩
নিচের অন্বয়গুলোকে তালিকা পদ্ধতিতে প্রকাশ করো এবং ডোমেন ও রেঞ্জ নির্ণয় করো।

(ক) $R=\{(x,y) : x\in A,\ y\in A \text{ এবং } x+y=1\}$ যেখানে $A=\{-2,-1,0,1,2\}$

(খ) $F=\{(x,y) : x\in C,\ y\in C \text{ এবং } y=2x\}$ যেখানে $C=\{-1,0,1,2,3\}$
:::
::: sol
::: steps অন্বয়কে তালিকায় লেখার ধাপ
1. **$y$ কে $x$ এ লেখো:** প্রদত্ত শর্তকে $y=\ldots$ আকারে সাজাও।
2. **মান বসাও:** সেটের প্রতিটি $x$ এর জন্য $y$ বের করো।
3. **যাচাই করো:** $y$ ঐ সেটে থাকলে তবেই $(x,y)$ অন্বয়ের সদস্য।
:::

**(ক)** দেওয়া আছে, $x+y=1$, অর্থাৎ $y=1-x$

প্রত্যেক $x\in A$ এর জন্য $y=1-x$ এর মান নির্ণয় করি:

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|
| $y=1-x$ | $3$ | $2$ | $1$ | $0$ | $-1$ |
| $y\in A$? | না | হ্যাঁ | হ্যাঁ | হ্যাঁ | হ্যাঁ |

যেহেতু $3\notin A$, তাই $(-2,3)\notin R$।

$\therefore R=\{(-1,2),(0,1),(1,0),(2,-1)\}$

ডোমেন $R=\{-1,0,1,2\}$

রেঞ্জ $R=\{2,1,0,-1\}=\{-1,0,1,2\}$

**(খ)** দেওয়া আছে, $y=2x$

প্রত্যেক $x\in C$ এর জন্য $y=2x$ এর মান নির্ণয় করি:

| $x$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|
| $y=2x$ | $-2$ | $0$ | $2$ | $4$ | $6$ |
| $y\in C$? | না | হ্যাঁ | হ্যাঁ | না | না |

যেহেতু $-2,\,4,\,6$ এর কোনোটিই $C$-এর উপাদান নয়, তাই $(-1,-2),\,(2,4),\,(3,6)$ অন্বয় $F$-এর সদস্য নয়।

$\therefore F=\{(0,0),(1,2)\}$

ডোমেন $F=\{0,1\}$ এবং রেঞ্জ $F=\{0,2\}$

::: warn
ডোমেন মানেই পুরো $A$ বা $C$ নয়। যেসব $x$ সত্যিই কোনো ক্রমজোড়ে এসেছে, ডোমেনে শুধু সেগুলোই থাকবে।
:::

**উত্তর:**

(ক) $R=\{(-1,2),(0,1),(1,0),(2,-1)\}$; ডোমেন $\{-1,0,1,2\}$; রেঞ্জ $\{-1,0,1,2\}$

(খ) $F=\{(0,0),(1,2)\}$; ডোমেন $\{0,1\}$; রেঞ্জ $\{0,2\}$
:::

::: q ১৪
ছক কাগজে $(-3,2)$, $(0,-5)$, $\left(\dfrac12,-\dfrac56\right)$ বিন্দুগুলো স্থাপন করো।
:::
::: sol
ধরি, বিন্দু তিনটি $A(-3,2)$, $B(0,-5)$ ও $C\left(\dfrac12,-\dfrac56\right)$।

**স্কেল বাছাই:** $C$ বিন্দুর স্থানাঙ্কে হর $2$ ও $6$; এদের লসাগু $6$। তাই উভয় অক্ষে ক্ষুদ্রতম বর্গের $6$ বাহুর দৈর্ঘ্যকে $1$ একক ধরি। তাহলে সব স্থানাঙ্কই পূর্ণসংখ্যক ঘরে পড়ে:

| বিন্দু | $x$ অক্ষ বরাবর ঘর | $y$ অক্ষ বরাবর ঘর |
|---|---|---|
| $A(-3,2)$ | $-3\times6=-18$ (বামে $18$) | $2\times6=12$ (উপরে $12$) |
| $B(0,-5)$ | $0\times6=0$ | $-5\times6=-30$ (নিচে $30$) |
| $C\left(\dfrac12,-\dfrac56\right)$ | $\dfrac12\times6=3$ (ডানে $3$) | $-\dfrac56\times6=-5$ (নিচে $5$) |

**স্থাপন:** $XOX'$ কে $x$ অক্ষ, $YOY'$ কে $y$ অক্ষ এবং $O$ কে মূলবিন্দু ধরি।

1. $O$ থেকে বামে $18$ ঘর গিয়ে সেখান থেকে উপরে $12$ ঘর উঠে $A(-3,2)$ চিহ্নিত করি।
2. $B$ এর ভুজ $0$, তাই বিন্দুটি $y$ অক্ষের উপরেই থাকবে। $O$ থেকে সোজা নিচে $30$ ঘর নেমে $B(0,-5)$ চিহ্নিত করি।
3. $O$ থেকে ডানে $3$ ঘর গিয়ে সেখান থেকে নিচে $5$ ঘর নেমে $C\left(\dfrac12,-\dfrac56\right)$ চিহ্নিত করি।

::: fig চিত্র: ছক কাগজে $A$, $B$, $C$ বিন্দু (ক্ষুদ্রতম বর্গের $6$ বাহু $=1$ একক)
<svg viewBox="0 0 388 484" width="360" class="anim">
<path d="M26 26V458M34 26V458M42 26V458M50 26V458M58 26V458M66 26V458M74 26V458M82 26V458M90 26V458M98 26V458M106 26V458M114 26V458M122 26V458M130 26V458M138 26V458M146 26V458M154 26V458M162 26V458M170 26V458M178 26V458M186 26V458M194 26V458M202 26V458M210 26V458M218 26V458M226 26V458M234 26V458M242 26V458M250 26V458M258 26V458M266 26V458M274 26V458M282 26V458M290 26V458M298 26V458M306 26V458M314 26V458M322 26V458M330 26V458M338 26V458M346 26V458M354 26V458M362 26V458M26 26H362M26 34H362M26 42H362M26 50H362M26 58H362M26 66H362M26 74H362M26 82H362M26 90H362M26 98H362M26 106H362M26 114H362M26 122H362M26 130H362M26 138H362M26 146H362M26 154H362M26 162H362M26 170H362M26 178H362M26 186H362M26 194H362M26 202H362M26 210H362M26 218H362M26 226H362M26 234H362M26 242H362M26 250H362M26 258H362M26 266H362M26 274H362M26 282H362M26 290H362M26 298H362M26 306H362M26 314H362M26 322H362M26 330H362M26 338H362M26 346H362M26 354H362M26 362H362M26 370H362M26 378H362M26 386H362M26 394H362M26 402H362M26 410H362M26 418H362M26 426H362M26 434H362M26 442H362M26 450H362M26 458H362" class="grid"/>
<line x1="20" y1="170" x2="368" y2="170" class="axis arrow2 s1"/>
<line x1="218" y1="464" x2="218" y2="20" class="axis arrow2 s1"/>
<text x="378" y="163" class="lbl s1" text-anchor="middle">X</text>
<text x="12" y="163" class="lbl s1" text-anchor="middle">X′</text>
<text x="232" y="20" class="lbl s1" text-anchor="middle">Y</text>
<text x="233" y="474" class="lbl s1" text-anchor="middle">Y′</text>
<text x="209" y="185" class="lbl s1" text-anchor="middle">O</text>
<line x1="74" y1="167" x2="74" y2="173" class="axis s1"/>
<text x="74" y="185" class="num small s1" text-anchor="middle">−3</text>
<line x1="122" y1="167" x2="122" y2="173" class="axis s1"/>
<text x="122" y="185" class="num small s1" text-anchor="middle">−2</text>
<line x1="170" y1="167" x2="170" y2="173" class="axis s1"/>
<text x="170" y="185" class="num small s1" text-anchor="middle">−1</text>
<line x1="266" y1="167" x2="266" y2="173" class="axis s1"/>
<text x="266" y="185" class="num small s1" text-anchor="middle">1</text>
<line x1="314" y1="167" x2="314" y2="173" class="axis s1"/>
<text x="314" y="185" class="num small s1" text-anchor="middle">2</text>
<line x1="215" y1="410" x2="221" y2="410" class="axis s1"/>
<text x="211" y="414" class="num small s1" text-anchor="end">−5</text>
<line x1="215" y1="362" x2="221" y2="362" class="axis s1"/>
<text x="211" y="366" class="num small s1" text-anchor="end">−4</text>
<line x1="215" y1="314" x2="221" y2="314" class="axis s1"/>
<text x="211" y="318" class="num small s1" text-anchor="end">−3</text>
<line x1="215" y1="266" x2="221" y2="266" class="axis s1"/>
<text x="211" y="270" class="num small s1" text-anchor="end">−2</text>
<line x1="215" y1="218" x2="221" y2="218" class="axis s1"/>
<text x="211" y="222" class="num small s1" text-anchor="end">−1</text>
<line x1="215" y1="122" x2="221" y2="122" class="axis s1"/>
<text x="211" y="126" class="num small s1" text-anchor="end">1</text>
<line x1="215" y1="74" x2="221" y2="74" class="axis s1"/>
<text x="211" y="78" class="num small s1" text-anchor="end">2</text>
<path d="M218 170H74V74" class="dash aux s2"/>
<circle cx="74" cy="74" r="3.6" class="dot s3"/>
<text x="74" y="64" class="num tA s3" text-anchor="middle">A(−3, 2)</text>
<circle cx="218" cy="410" r="3.6" class="dot s4"/>
<text x="228" y="415" class="num tA s4" text-anchor="start">B(0, −5)</text>
<path d="M218 170H242V210" class="dash aux s5"/>
<circle cx="242" cy="210" r="3.6" class="dot s6"/>
<text x="252" y="226" class="num tA s6" text-anchor="start">C</text>
<text x="265" y="226" class="num tA s6" text-anchor="middle">(</text>
<text x="273" y="219" class="num tA s6" text-anchor="middle">1</text>
<text x="273" y="236" class="num tA s6" text-anchor="middle">2</text>
<text x="281" y="226" class="num tA s6" text-anchor="middle">,</text>
<text x="292" y="226" class="num tA s6" text-anchor="middle">−</text>
<text x="306" y="219" class="num tA s6" text-anchor="middle">5</text>
<text x="306" y="236" class="num tA s6" text-anchor="middle">6</text>
<text x="315" y="226" class="num tA s6" text-anchor="middle">)</text>
<line x1="268" y1="221.5" x2="278" y2="221.5" class="thin sA s6"/>
<line x1="301" y1="221.5" x2="311" y2="221.5" class="thin sA s6"/>
</svg>
:::

**উত্তর:** চিত্রে $A(-3,2)$, $B(0,-5)$ ও $C\left(\dfrac12,-\dfrac56\right)$ বিন্দু তিনটি স্থাপন করা হলো।
:::

::: q ১৫
ছক কাগজে $(1,2)$, $(-1,1)$, $(11,7)$ বিন্দু তিনটি স্থাপন করে দেখাও যে, বিন্দু তিনটি একই সরলরেখায় অবস্থিত।
:::
::: sol
ধরি, বিন্দু তিনটি $A(1,2)$, $B(-1,1)$ ও $C(11,7)$।

**স্থাপন:** $XOX'$ কে $x$ অক্ষ, $YOY'$ কে $y$ অক্ষ এবং $O$ কে মূলবিন্দু ধরি। উভয় অক্ষে ক্ষুদ্রতম বর্গের $2$ বাহুর দৈর্ঘ্যকে $1$ একক ধরি।

1. $O$ থেকে ডানে $2$ ঘর, তারপর উপরে $4$ ঘর গিয়ে $A(1,2)$ বসাই।
2. $O$ থেকে বামে $2$ ঘর, তারপর উপরে $2$ ঘর গিয়ে $B(-1,1)$ বসাই।
3. $O$ থেকে ডানে $22$ ঘর, তারপর উপরে $14$ ঘর গিয়ে $C(11,7)$ বসাই।
4. রুলার দিয়ে $B$ ও $A$ যোগ করে রেখাটি ডানদিকে বাড়াই। দেখা যায়, রেখাটি $C$ বিন্দু দিয়েও যায়।

::: fig চিত্র: $A$, $B$, $C$ একই সরলরেখায় (ক্ষুদ্রতম বর্গের $2$ বাহু $=1$ একক)
<svg viewBox="0 0 532 382" width="500" class="anim">
<path d="M26 26V356M41 26V356M56 26V356M71 26V356M86 26V356M101 26V356M116 26V356M131 26V356M146 26V356M161 26V356M176 26V356M191 26V356M206 26V356M221 26V356M236 26V356M251 26V356M266 26V356M281 26V356M296 26V356M311 26V356M326 26V356M341 26V356M356 26V356M371 26V356M386 26V356M401 26V356M416 26V356M431 26V356M446 26V356M461 26V356M476 26V356M491 26V356M506 26V356M26 26H506M26 41H506M26 56H506M26 71H506M26 86H506M26 101H506M26 116H506M26 131H506M26 146H506M26 161H506M26 176H506M26 191H506M26 206H506M26 221H506M26 236H506M26 251H506M26 266H506M26 281H506M26 296H506M26 311H506M26 326H506M26 341H506M26 356H506" class="grid"/>
<line x1="20" y1="296" x2="512" y2="296" class="axis arrow2 s1"/>
<line x1="116" y1="362" x2="116" y2="20" class="axis arrow2 s1"/>
<text x="522" y="289" class="lbl s1" text-anchor="middle">X</text>
<text x="12" y="289" class="lbl s1" text-anchor="middle">X′</text>
<text x="130" y="20" class="lbl s1" text-anchor="middle">Y</text>
<text x="131" y="372" class="lbl s1" text-anchor="middle">Y′</text>
<text x="107" y="311" class="lbl s1" text-anchor="middle">O</text>
<line x1="56" y1="293" x2="56" y2="299" class="axis s1"/>
<text x="56" y="311" class="num small s1" text-anchor="middle">−2</text>
<line x1="86" y1="293" x2="86" y2="299" class="axis s1"/>
<text x="86" y="311" class="num small s1" text-anchor="middle">−1</text>
<line x1="146" y1="293" x2="146" y2="299" class="axis s1"/>
<text x="146" y="311" class="num small s1" text-anchor="middle">1</text>
<line x1="176" y1="293" x2="176" y2="299" class="axis s1"/>
<text x="176" y="311" class="num small s1" text-anchor="middle">2</text>
<line x1="206" y1="293" x2="206" y2="299" class="axis s1"/>
<text x="206" y="311" class="num small s1" text-anchor="middle">3</text>
<line x1="236" y1="293" x2="236" y2="299" class="axis s1"/>
<text x="236" y="311" class="num small s1" text-anchor="middle">4</text>
<line x1="266" y1="293" x2="266" y2="299" class="axis s1"/>
<text x="266" y="311" class="num small s1" text-anchor="middle">5</text>
<line x1="296" y1="293" x2="296" y2="299" class="axis s1"/>
<text x="296" y="311" class="num small s1" text-anchor="middle">6</text>
<line x1="326" y1="293" x2="326" y2="299" class="axis s1"/>
<text x="326" y="311" class="num small s1" text-anchor="middle">7</text>
<line x1="356" y1="293" x2="356" y2="299" class="axis s1"/>
<text x="356" y="311" class="num small s1" text-anchor="middle">8</text>
<line x1="386" y1="293" x2="386" y2="299" class="axis s1"/>
<text x="386" y="311" class="num small s1" text-anchor="middle">9</text>
<line x1="416" y1="293" x2="416" y2="299" class="axis s1"/>
<text x="416" y="311" class="num small s1" text-anchor="middle">10</text>
<line x1="446" y1="293" x2="446" y2="299" class="axis s1"/>
<text x="446" y="311" class="num small s1" text-anchor="middle">11</text>
<line x1="476" y1="293" x2="476" y2="299" class="axis s1"/>
<text x="476" y="311" class="num small s1" text-anchor="middle">12</text>
<line x1="113" y1="326" x2="119" y2="326" class="axis s1"/>
<text x="109" y="330" class="num small s1" text-anchor="end">−1</text>
<line x1="113" y1="266" x2="119" y2="266" class="axis s1"/>
<text x="109" y="270" class="num small s1" text-anchor="end">1</text>
<line x1="113" y1="236" x2="119" y2="236" class="axis s1"/>
<text x="109" y="240" class="num small s1" text-anchor="end">2</text>
<line x1="113" y1="206" x2="119" y2="206" class="axis s1"/>
<text x="109" y="210" class="num small s1" text-anchor="end">3</text>
<line x1="113" y1="176" x2="119" y2="176" class="axis s1"/>
<text x="109" y="180" class="num small s1" text-anchor="end">4</text>
<line x1="113" y1="146" x2="119" y2="146" class="axis s1"/>
<text x="109" y="150" class="num small s1" text-anchor="end">5</text>
<line x1="113" y1="116" x2="119" y2="116" class="axis s1"/>
<text x="109" y="120" class="num small s1" text-anchor="end">6</text>
<line x1="113" y1="86" x2="119" y2="86" class="axis s1"/>
<text x="109" y="90" class="num small s1" text-anchor="end">7</text>
<line x1="113" y1="56" x2="119" y2="56" class="axis s1"/>
<text x="109" y="60" class="num small s1" text-anchor="end">8</text>
<circle cx="146" cy="236" r="3.6" class="dot s2"/>
<text x="154" y="251" class="num tA s2" text-anchor="start">A(1, 2)</text>
<circle cx="86" cy="266" r="3.6" class="dot s3"/>
<text x="82" y="255" class="num tA s3" text-anchor="end">B(−1, 1)</text>
<circle cx="446" cy="86" r="3.6" class="dot s4"/>
<text x="446" y="74" class="num tA s4" text-anchor="end">C(11, 7)</text>
<line x1="38" y1="290" x2="494" y2="62" pathLength="1" class="hl thick draw s5"/>
<line x1="466.6" y1="75.7" x2="494" y2="62" class="hl thick arrow s6"/>
<line x1="65.4" y1="276.3" x2="38" y2="290" class="hl thick arrow s6"/>
</svg>
:::

**গাণিতিক যাচাই:** ধরি, $A$ ও $B$ বিন্দুগামী সরলরেখার সমীকরণ $y=ax+b$।

$A(1,2)$ বিন্দুর জন্য, $2=a+b \quad\ldots(1)$

$B(-1,1)$ বিন্দুর জন্য, $1=-a+b \quad\ldots(2)$

$(1)$ ও $(2)$ যোগ করে, $3=2b$, বা, $b=\dfrac32$

$(1)$ থেকে, $a=2-b=2-\dfrac32=\dfrac12$

$\therefore$ $A$ ও $B$ বিন্দুগামী সরলরেখাটি $y=\dfrac12x+\dfrac32$, অর্থাৎ $y=\dfrac{x+3}{2}$

এখন $x=11$ বসালে,
$$y=\frac{11+3}{2}=\frac{14}{2}=7$$

অর্থাৎ $C(11,7)$ বিন্দুটিও এই সরলরেখার উপর অবস্থিত।

$\therefore$ বিন্দু তিনটি একই সরলরেখায় অবস্থিত। **(দেখানো হলো)**

::: tip ঘর গুনে দ্রুত যাচাই
$B$ থেকে $A$: ডানে $2$ একক, উপরে $1$ একক। $A$ থেকে $C$: ডানে $10$ একক, উপরে $5$ একক। দুই ক্ষেত্রেই $\dfrac{\text{উপরে}}{\text{ডানে}}=\dfrac12$, অর্থাৎ রেখাটি একই হারে উঠছে। $A$ দুই অংশেরই সাধারণ বিন্দু, তাই তিনটি বিন্দু একই রেখায়।
:::
:::
