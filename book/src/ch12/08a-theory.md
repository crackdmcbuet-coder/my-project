## ১২.৫ লৈখিক পদ্ধতিতে সমাধান

সমীকরণজোট সমঞ্জস্য ও পরস্পর অনির্ভরশীল হলে তাদের লেখ দুটি ঠিক একটি বিন্দুতে ছেদ করে। এই অনুচ্ছেদে সেই ছেদবিন্দু এঁকে বের করে সমাধান লেখা শিখবে। আঁকার আগে $\dfrac{a_1}{a_2}\neq\dfrac{b_1}{b_2}$ (হর $0$ হলে $a_1b_2-a_2b_1\neq0$) কি না দেখে নাও; তবেই ছেদবিন্দু ঠিক একটি।

::: steps লেখচিত্রে সমাধানের ছয় ধাপ
1. **$y$ আলাদা করো:** প্রতিটি সমীকরণকে $y=\ldots$ আকারে লেখো।
2. **ছক বানাও:** প্রতিটির জন্য $x$ এর অন্তত তিনটি সুবিধাজনক মান নিয়ে $y$ বের করো।
3. **অক্ষ ও একক ঠিক করো:** $XOX'$, $YOY'$ আঁকো এবং কত ঘরে $1$ একক, তা লেখো।
4. **বিন্দু বসাও, রেখা টানো:** একই সমীকরণের বিন্দুগুলো স্কেল দিয়ে যোগ করে দুদিকে বাড়িয়ে দাও।
5. **ছেদবিন্দু পড়ো:** রেখা দুটির ছেদবিন্দু $P$ এর ভুজ ও কোটি লেখচিত্র থেকে পড়ো।
6. **মিলিয়ে দেখো:** $P$ এর স্থানাঙ্ক দুটি সমীকরণেই বসিয়ে পরীক্ষা করো।
:::

### সমাধান বিন্দুটি লেখচিত্রে দেখানো

প্রশ্নে "সমাধান করো ও সমাধান লেখচিত্রে দেখাও" বলা হলে আগে যেকোনো বীজগণিতীয় পদ্ধতিতে সমাধান বের করা যায়; তারপর সেই বিন্দুটি ছক কাগজে বসাতে হয়।

::: example উদাহরণ ৮
সমাধান করো ও সমাধান লেখচিত্রে দেখাও: $2x+y=8,\quad 3x-2y=5$

::: sol
সব পদ বামপক্ষে এনে পাই,
$$\begin{aligned}
2x+y-8&=0 \quad\cdots(1)\\
3x-2y-5&=0 \quad\cdots(2)
\end{aligned}$$
এখানে $a_1=2,\ b_1=1,\ c_1=-8$ এবং $a_2=3,\ b_2=-2,\ c_2=-5$।

আড়গুণন সূত্র $\dfrac{x}{b_1c_2-b_2c_1}=\dfrac{y}{c_1a_2-c_2a_1}=\dfrac{1}{a_1b_2-a_2b_1}$ এর হর তিনটি আলাদা করে বের করি:
$$\begin{aligned}
b_1c_2-b_2c_1 &= 1\times(-5)-(-2)\times(-8) = -5-16=-21\\
c_1a_2-c_2a_1 &= (-8)\times 3-(-5)\times 2 = -24+10=-14\\
a_1b_2-a_2b_1 &= 2\times(-2)-3\times 1 = -4-3=-7
\end{aligned}$$
$$\therefore\ \frac{x}{-21}=\frac{y}{-14}=\frac{1}{-7}$$
$$x=\frac{-21}{-7}=3,\qquad y=\frac{-14}{-7}=2$$

**শুদ্ধি পরীক্ষা:** $2\times3+2=8$ এবং $3\times3-2\times2=5$। দুটিই মিলেছে।

**লেখচিত্রে দেখানো:** মনে করি, ছক কাগজে $XOX'$ ও $YOY'$ যথাক্রমে $x$-অক্ষ ও $y$-অক্ষ এবং $O$ মূলবিন্দু। উভয় অক্ষ বরাবর ক্ষুদ্রতম বর্গের প্রতি $2$ বাহুর দৈর্ঘ্যকে $1$ একক ধরি। মূলবিন্দু থেকে ডানে $3$ একক ($6$ ঘর), তারপর উপরে $2$ একক ($4$ ঘর) গিয়ে $(3,2)$ বিন্দুটি বসাই।

::: fig চিত্র: সমাধান বিন্দু $(3,2)$; স্কেল: ক্ষুদ্রতম বর্গের $2$ বাহু $=1$ একক
<svg viewBox="0 0 352 352" width="300" class="anim">
<path d="M26 26V326M41 26V326M56 26V326M71 26V326M86 26V326M101 26V326M116 26V326M131 26V326M146 26V326M161 26V326M176 26V326M191 26V326M206 26V326M221 26V326M236 26V326M251 26V326M266 26V326M281 26V326M296 26V326M311 26V326M326 26V326M26 326H326M26 311H326M26 296H326M26 281H326M26 266H326M26 251H326M26 236H326M26 221H326M26 206H326M26 191H326M26 176H326M26 161H326M26 146H326M26 131H326M26 116H326M26 101H326M26 86H326M26 71H326M26 56H326M26 41H326M26 26H326" class="grid"/>
<line x1="18" y1="236" x2="334" y2="236" class="axis arrow2 s1"/>
<line x1="116" y1="334" x2="116" y2="18" class="axis arrow2 s1"/>
<text x="343" y="228" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="228" class="lbl s1" text-anchor="middle">X′</text>
<text x="130" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="130" y="344" class="lbl s1" text-anchor="middle">Y′</text>
<text x="107" y="252" class="lbl s1" text-anchor="middle">O</text>
<text x="56" y="250" class="num small s1" text-anchor="middle">−2</text>
<text x="86" y="250" class="num small s1" text-anchor="middle">−1</text>
<text x="146" y="250" class="num small s1" text-anchor="middle">1</text>
<text x="176" y="250" class="num small s1" text-anchor="middle">2</text>
<text x="206" y="250" class="num small s1" text-anchor="middle">3</text>
<text x="236" y="250" class="num small s1" text-anchor="middle">4</text>
<text x="266" y="250" class="num small s1" text-anchor="middle">5</text>
<text x="296" y="250" class="num small s1" text-anchor="middle">6</text>
<text x="111" y="300" class="num small s1" text-anchor="end">−2</text>
<text x="111" y="270" class="num small s1" text-anchor="end">−1</text>
<text x="111" y="210" class="num small s1" text-anchor="end">1</text>
<text x="111" y="180" class="num small s1" text-anchor="end">2</text>
<text x="111" y="150" class="num small s1" text-anchor="end">3</text>
<text x="111" y="120" class="num small s1" text-anchor="end">4</text>
<text x="111" y="90" class="num small s1" text-anchor="end">5</text>
<text x="111" y="60" class="num small s1" text-anchor="end">6</text>
<line x1="206" y1="236" x2="206" y2="176" pathLength="1" class="sA thick draw s2"/>
<line x1="116" y1="176" x2="206" y2="176" pathLength="1" class="sA thick draw s3"/>
<circle cx="206" cy="176" r="4" class="dot s4"/>
<text x="217" y="181" class="num b tB s4">(3, 2)</text>
<line x1="131" y1="26" x2="281" y2="326" class="dash thin sC s5"/>
<line x1="106" y1="326" x2="306" y2="26" class="dash thin sD s6"/>
<rect x="155" y="43" width="80" height="17" class="fillW nostroke s5"/>
<text x="158" y="56" class="num tC s5">2x + y = 8</text>
<rect x="161" y="265" width="84" height="17" class="fillW nostroke s6"/>
<text x="164" y="278" class="num tD s6">3x − 2y = 5</text>
</svg>
:::

ড্যাশ রেখা দুটি আঁকা এ প্রশ্নে আবশ্যক নয়; সমীকরণ দুটির লেখ যে সত্যিই $(3,2)$ দিয়ে যায়, তা দেখাতে রাখা হয়েছে।

**উত্তর:** $(x,y)=(3,2)$
:::
:::

### শুধু লেখচিত্র এঁকে সমাধান

এবার বীজগণিতে সমাধান না করে সরাসরি ছবি থেকে উত্তর পড়ব। প্রতিটি রেখার জন্য আগের মতোই তিনটি করে বিন্দু নেব।

::: example উদাহরণ ৯
লেখচিত্রের সাহায্যে সমাধান করো: $3x-y=3,\quad 5x+y=21$

::: sol
$$\begin{aligned}
3x-y&=3 \quad\cdots(1)\\
5x+y&=21 \quad\cdots(2)
\end{aligned}$$
সমীকরণ $(1)$ থেকে, $-y=3-3x$, বা $y=3x-3$। যেমন $x=-1$ হলে $y=3(-1)-3=-6$।

| $x$ | $-1$ | $0$ | $3$ |
|---|---|---|---|
| $y=3x-3$ | $-6$ | $-3$ | $6$ |

$\therefore$ সমীকরণ $(1)$ এর লেখের উপর তিনটি বিন্দু $(-1,-6),\ (0,-3),\ (3,6)$।

সমীকরণ $(2)$ থেকে, $y=21-5x$। যেমন $x=4$ হলে $y=21-20=1$।

| $x$ | $3$ | $4$ | $5$ |
|---|---|---|---|
| $y=21-5x$ | $6$ | $1$ | $-4$ |

$\therefore$ সমীকরণ $(2)$ এর লেখের উপর তিনটি বিন্দু $(3,6),\ (4,1),\ (5,-4)$।

মনে করি, $XOX'$ ও $YOY'$ যথাক্রমে $x$-অক্ষ ও $y$-অক্ষ এবং $O$ মূলবিন্দু। উভয় অক্ষ বরাবর ক্ষুদ্রতম বর্গের প্রতি বাহুর দৈর্ঘ্যকে $1$ একক ধরি। প্রতিটি সমীকরণের বিন্দুগুলো বসিয়ে যোগ করলে দুটি সরলরেখা পাওয়া যায়।

::: fig চিত্র: $3x-y=3$ ও $5x+y=21$ এর লেখ; স্কেল: ক্ষুদ্রতম বর্গের $1$ বাহু $=1$ একক
<svg viewBox="0 0 392 392" width="310" class="anim">
<path d="M26 26V366M46 26V366M66 26V366M86 26V366M106 26V366M126 26V366M146 26V366M166 26V366M186 26V366M206 26V366M226 26V366M246 26V366M266 26V366M286 26V366M306 26V366M326 26V366M346 26V366M366 26V366M26 366H366M26 346H366M26 326H366M26 306H366M26 286H366M26 266H366M26 246H366M26 226H366M26 206H366M26 186H366M26 166H366M26 146H366M26 126H366M26 106H366M26 86H366M26 66H366M26 46H366M26 26H366" class="grid"/>
<line x1="18" y1="206" x2="374" y2="206" class="axis arrow2 s1"/>
<line x1="166" y1="374" x2="166" y2="18" class="axis arrow2 s1"/>
<text x="383" y="198" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="198" class="lbl s1" text-anchor="middle">X′</text>
<text x="180" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="180" y="384" class="lbl s1" text-anchor="middle">Y′</text>
<text x="157" y="222" class="lbl s1" text-anchor="middle">O</text>
<text x="46" y="220" class="num small s1" text-anchor="middle">−6</text>
<text x="86" y="220" class="num small s1" text-anchor="middle">−4</text>
<text x="126" y="220" class="num small s1" text-anchor="middle">−2</text>
<text x="206" y="220" class="num small s1" text-anchor="middle">2</text>
<text x="246" y="220" class="num small s1" text-anchor="middle">4</text>
<text x="286" y="220" class="num small s1" text-anchor="middle">6</text>
<text x="326" y="220" class="num small s1" text-anchor="middle">8</text>
<text x="171" y="330" class="num small s1" text-anchor="start">−6</text>
<text x="171" y="290" class="num small s1" text-anchor="start">−4</text>
<text x="161" y="250" class="num small s1" text-anchor="end">−2</text>
<text x="161" y="170" class="num small s1" text-anchor="end">2</text>
<text x="161" y="130" class="num small s1" text-anchor="end">4</text>
<text x="161" y="90" class="num small s1" text-anchor="end">6</text>
<text x="161" y="50" class="num small s1" text-anchor="end">8</text>
<line x1="132.67" y1="365.99" x2="246" y2="26.01" pathLength="1" class="sA draw s3"/>
<rect x="93.2" y="318" width="46.8" height="16" class="fillW nostroke s2"/>
<text x="138" y="330" class="num small tA s2" text-anchor="end">(−1, −6)</text>
<circle cx="146" cy="326" r="3.2" class="dot s2"/>
<rect x="174" y="259" width="41.2" height="16" class="fillW nostroke s2"/>
<text x="176" y="271" class="num small tA s2" text-anchor="start">(0, −3)</text>
<circle cx="166" cy="266" r="3.2" class="dot s2"/>
<rect x="196" y="326" width="66" height="16" class="fillW nostroke s3"/>
<text x="198" y="338" class="num tA s3" text-anchor="start">3x − y = 3</text>
<line x1="214" y1="26.02" x2="282" y2="365.99" pathLength="1" class="sC draw s5"/>
<rect x="253" y="171" width="35.6" height="16" class="fillW nostroke s4"/>
<text x="255" y="183" class="num small tC s4" text-anchor="start">(4, 1)</text>
<circle cx="246" cy="186" r="3.2" class="dot s4"/>
<rect x="273" y="278" width="41.2" height="16" class="fillW nostroke s4"/>
<text x="275" y="290" class="num small tC s4" text-anchor="start">(5, −4)</text>
<circle cx="266" cy="286" r="3.2" class="dot s4"/>
<rect x="284" y="330" width="72.4" height="16" class="fillW nostroke s5"/>
<text x="286" y="342" class="num tC s5" text-anchor="start">5x + y = 21</text>
<circle cx="226" cy="86" r="3.2" class="dot s2"/>
<circle cx="226" cy="86" r="7" class="hl thick s6"/>
<rect x="236" y="79" width="46.8" height="16" class="fillW nostroke s6"/>
<text x="238" y="91" class="num b tB s6" text-anchor="start">P(3, 6)</text>
</svg>
:::

রেখা দুটি $P$ বিন্দুতে ছেদ করেছে। চিত্র থেকে $P$ এর স্থানাঙ্ক $(3,6)$।

**শুদ্ধি পরীক্ষা:** $3\times3-6=3$ এবং $5\times3+6=21$।

**উত্তর:** $(x,y)=(3,6)$
:::
:::

::: tip দুই ছকে একই বিন্দু মানেই সমাধান
উদাহরণ ৯ এর দুটি ছকেই $(3,6)$ আছে, তাই সেটিই ছেদবিন্দু। ছক বানানোর সময়ই এমন বিন্দু পেলে উত্তর আগেভাগে জানা হয়ে যায়; তবু লেখচিত্রের প্রশ্নে লেখ আঁকতেই হবে।
:::

### $x$ এর সুবিধাজনক মান বাছা

$x$ ও $y$ দুটিই পূর্ণসংখ্যা হলে বিন্দু ঠিক ঘরের কোণে বসে, ছবিও নিখুঁত হয়। $y=\dfrac{-2x-14}{5}$ নিয়ে দেখো:

| $x$ | $0$ | $1$ | $3$ | $-2$ | $-7$ |
|---|---|---|---|---|---|
| $-2x-14$ | $-14$ | $-16$ | $-20$ | $-10$ | $0$ |
| $y$ | $-2.8$ | $-3.2$ | $-4$ | $-2$ | $0$ |
| বসানো | কঠিন | কঠিন | সহজ | সহজ | সহজ |

যে $x$ এর জন্য লব হর দিয়ে নিঃশেষে বিভাজ্য হয়, সেটিই সুবিধাজনক।

::: tip একটি পূর্ণসংখ্যার বিন্দু থেকে বাকিগুলো
$ax+by=c$ রেখার উপর একটি বিন্দু $(x_0,y_0)$ পেলে $(x_0+b,\ y_0-a)$ এবং $(x_0-b,\ y_0+a)$ বিন্দুও রেখার উপর থাকে। কারণ
$$a(x_0+b)+b(y_0-a)=ax_0+by_0+ab-ab=c$$
যেমন $2x+5y=-14$ রেখায় $(3,-4)$ আছে। তাই $(3-5,\,-4+2)=(-2,-2)$ বিন্দুও আছে।
:::

::: cards কোন স্কেল কখন
- **$1$ ঘর $=1$ একক**
  ছকের সব স্থানাঙ্ক পূর্ণসংখ্যা এবং মান বড় (যেমন $6$, $-6$) হলে।
- **$2$ ঘর $=1$ একক**
  $\dfrac12$ থাকলে; তখন $\dfrac12$ একক $=1$ ঘর, বিন্দু ঠিক কোণে বসে।
- **$3$ বা $4$ ঘর $=1$ একক**
  $\dfrac13$ থাকলে $3$ ঘর, $\dfrac14$ থাকলে $4$ ঘর নাও।
- **মানগুলো খুব বড় হলে**
  $1$ ঘর $=2$ বা $5$ একক ধরো, যাতে লেখ কাগজে ধরে।
:::
