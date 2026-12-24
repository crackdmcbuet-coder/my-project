## অনুশীলনী ৬.৩

::: tip এই অনুশীলনীতে যা যা লাগবে
- **প্রশ্ন ১:** এক চলকের অসমতার বিধি (৬.১ অনুচ্ছেদ)। **প্রশ্ন ২:** সমীকরণে $y$-এর মান বসানো।
- **প্রশ্ন ৩–৪:** সীমারেখা, পরীক্ষা-বিন্দু ও ছায়া (৬.৪ অনুচ্ছেদ)।
- **প্রশ্ন ৫–১০:** শর্ত থেকে অসমতা লিখে মানের সীমা বের করা (৬.২ অনুচ্ছেদ)।
:::

::: q ১
$5x+5>25$ অসমতাটির সমাধান সেট কোনটি?

(ক) $S=\{x\in\mathbb{R}:x>4\}$  (খ) $S=\{x\in\mathbb{R}:x<4\}$

(গ) $S=\{x\in\mathbb{R}:x\leq4\}$  (ঘ) $S=\{x\in\mathbb{R}:x\geq4\}$
:::
::: sol
$$\begin{aligned}
5x+5&>25 \\
5x&>20 && \text{[উভয়পক্ষ থেকে } 5 \text{ বিয়োগ করে]} \\
x&>4 && \text{[উভয়পক্ষকে } 5 \text{ দ্বারা ভাগ করে; } 5>0\text{]}
\end{aligned}$$

$x=4$ বসালে $25>25$ পাওয়া যায়, যা মিথ্যা; তাই $4$ সমাধান সেটে নেই, অর্থাৎ (ঘ) নয়।

::: fig চিত্র: $x>4$ এর সংখ্যারেখা
<svg viewBox="0 0 400 70" width="380">
<line x1="15" y1="35" x2="385" y2="35" class="axis arrow2"/>
<line x1="50" y1="30" x2="50" y2="40"/>
<text x="50" y="58" class="num small" text-anchor="middle">−1</text>
<line x1="83" y1="30" x2="83" y2="40"/>
<text x="83" y="58" class="num small" text-anchor="middle">0</text>
<line x1="116" y1="30" x2="116" y2="40"/>
<text x="116" y="58" class="num small" text-anchor="middle">1</text>
<line x1="149" y1="30" x2="149" y2="40"/>
<text x="149" y="58" class="num small" text-anchor="middle">2</text>
<line x1="182" y1="30" x2="182" y2="40"/>
<text x="182" y="58" class="num small" text-anchor="middle">3</text>
<line x1="215" y1="30" x2="215" y2="40"/>
<text x="215" y="58" class="num small" text-anchor="middle">4</text>
<line x1="248" y1="30" x2="248" y2="40"/>
<text x="248" y="58" class="num small" text-anchor="middle">5</text>
<line x1="281" y1="30" x2="281" y2="40"/>
<text x="281" y="58" class="num small" text-anchor="middle">6</text>
<line x1="314" y1="30" x2="314" y2="40"/>
<text x="314" y="58" class="num small" text-anchor="middle">7</text>
<line x1="347" y1="30" x2="347" y2="40"/>
<text x="347" y="58" class="num small" text-anchor="middle">8</text>
<line x1="215" y1="35" x2="376" y2="35" class="hl thick arrow"/>
<circle cx="215" cy="35" r="5" class="fillW sB"/>
</svg>
:::

**উত্তর:** (ক) $S=\{x\in\mathbb{R}:x>4\}$
:::

::: q ২
$x+y=-2$ সমীকরণটিতে $x$ এর কোন মানের জন্য $y=0$ হবে?

(ক) $2$  (খ) $0$  (গ) $4$  (ঘ) $-2$
:::
::: sol
$y=0$ বসালে $x+0=-2$, অর্থাৎ $x=-2$।

যাচাই: $-2+0=-2$, সমীকরণটি সিদ্ধ হয়। (রেখাটি $X$ অক্ষকে $(-2,0)$ বিন্দুতে ছেদ করে।)

**উত্তর:** (ঘ) $-2$
:::

### প্রশ্ন ৩: অসমতার সমাধান সেটের লেখচিত্র

দশটি অংশই ৬.৪ অনুচ্ছেদের ধাপগুলো মেনে করা: **সীমারেখা → পরীক্ষা-বিন্দু → ছায়া**। ভাঙা রেখা মানে রেখাটি সমাধানে নেই, নিরেট রেখা মানে আছে।

::: q ৩ (ক)
$x-y>-10$ অসমতার সমাধান সেটের লেখচিত্র অঙ্কন করো।
:::
::: sol
**ধাপ ১ — সীমারেখা:** অসমতাটি থেকে $x-y+10>0$। প্রথমে $x-y+10=0$, অর্থাৎ $y=x+10$ রেখাটি আঁকি।

রেখাটির কয়েকটি বিন্দু:

| $x$ | $0$ | $-5$ | $-10$ |
|---|---|---|---|
| $y$ | $10$ | $5$ | $0$ |

ছক কাগজে ক্ষুদ্রতম বর্গের বাহুকে $1$ একক ধরে $(0,10)$, $(-5,5)$, $(-10,0)$ বিন্দুগুলো বসিয়ে যোগ করি। চিহ্নটি $>,$ অর্থাৎ সমান হওয়া চলে না; তাই রেখার বিন্দুগুলো সমাধান নয় এবং রেখাটি **ভাঙা (ড্যাশ) রেখায়** আঁকি।

**ধাপ ২ — পরীক্ষা-বিন্দু:** রেখাটি মূলবিন্দু দিয়ে যায় না, তাই $(0,0)$ বসাই। $0-0>-10$, অর্থাৎ $0>-10$ — **সত্য**।

**ধাপ ৩ — ছায়াচিত্র:** মূলবিন্দু রেখার যে পাশে, সেই পাশের সব বিন্দুই সমাধান। ঐ পাশটি ছায়া করি।

::: fig চিত্র: $x-y>-10$ অসমতার লেখচিত্র (নীল অংশ সমাধান)
<svg viewBox="0 0 394 376" width="380" class="anim">
<line x1="26" y1="26" x2="26" y2="350" class="grid"/>
<line x1="44" y1="26" x2="44" y2="350" class="grid"/>
<line x1="62" y1="26" x2="62" y2="350" class="grid"/>
<line x1="80" y1="26" x2="80" y2="350" class="grid"/>
<line x1="98" y1="26" x2="98" y2="350" class="grid"/>
<line x1="116" y1="26" x2="116" y2="350" class="grid"/>
<line x1="134" y1="26" x2="134" y2="350" class="grid"/>
<line x1="152" y1="26" x2="152" y2="350" class="grid"/>
<line x1="170" y1="26" x2="170" y2="350" class="grid"/>
<line x1="188" y1="26" x2="188" y2="350" class="grid"/>
<line x1="206" y1="26" x2="206" y2="350" class="grid"/>
<line x1="224" y1="26" x2="224" y2="350" class="grid"/>
<line x1="242" y1="26" x2="242" y2="350" class="grid"/>
<line x1="260" y1="26" x2="260" y2="350" class="grid"/>
<line x1="278" y1="26" x2="278" y2="350" class="grid"/>
<line x1="296" y1="26" x2="296" y2="350" class="grid"/>
<line x1="314" y1="26" x2="314" y2="350" class="grid"/>
<line x1="332" y1="26" x2="332" y2="350" class="grid"/>
<line x1="350" y1="26" x2="350" y2="350" class="grid"/>
<line x1="368" y1="26" x2="368" y2="350" class="grid"/>
<line x1="26" y1="350" x2="368" y2="350" class="grid"/>
<line x1="26" y1="332" x2="368" y2="332" class="grid"/>
<line x1="26" y1="314" x2="368" y2="314" class="grid"/>
<line x1="26" y1="296" x2="368" y2="296" class="grid"/>
<line x1="26" y1="278" x2="368" y2="278" class="grid"/>
<line x1="26" y1="260" x2="368" y2="260" class="grid"/>
<line x1="26" y1="242" x2="368" y2="242" class="grid"/>
<line x1="26" y1="224" x2="368" y2="224" class="grid"/>
<line x1="26" y1="206" x2="368" y2="206" class="grid"/>
<line x1="26" y1="188" x2="368" y2="188" class="grid"/>
<line x1="26" y1="170" x2="368" y2="170" class="grid"/>
<line x1="26" y1="152" x2="368" y2="152" class="grid"/>
<line x1="26" y1="134" x2="368" y2="134" class="grid"/>
<line x1="26" y1="116" x2="368" y2="116" class="grid"/>
<line x1="26" y1="98" x2="368" y2="98" class="grid"/>
<line x1="26" y1="80" x2="368" y2="80" class="grid"/>
<line x1="26" y1="62" x2="368" y2="62" class="grid"/>
<line x1="26" y1="44" x2="368" y2="44" class="grid"/>
<line x1="26" y1="26" x2="368" y2="26" class="grid"/>
<polygon points="26,350 368,350 368,26 314.0,26.0 26.0,314.0" class="fillA s5" style="stroke:none;opacity:.75"/>
<line x1="18" y1="260" x2="376" y2="260" class="axis arrow2 s1"/>
<line x1="260" y1="358" x2="260" y2="18" class="axis arrow2 s1"/>
<text x="382" y="252" class="lbl s1" text-anchor="middle">X</text>
<text x="13" y="280" class="lbl s1" text-anchor="middle">X′</text>
<text x="273" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="274" y="368" class="lbl s1" text-anchor="middle">Y′</text>
<text x="252" y="275" class="lbl small s1" text-anchor="middle">O</text>
<text x="44" y="273" class="num small s1" text-anchor="middle">−12</text>
<text x="116" y="273" class="num small s1" text-anchor="middle">−8</text>
<text x="152" y="273" class="num small s1" text-anchor="middle">−6</text>
<text x="188" y="273" class="num small s1" text-anchor="middle">−4</text>
<text x="224" y="273" class="num small s1" text-anchor="middle">−2</text>
<text x="296" y="273" class="num small s1" text-anchor="middle">2</text>
<text x="332" y="273" class="num small s1" text-anchor="middle">4</text>
<text x="255" y="336" class="num small s1" text-anchor="end">−4</text>
<text x="255" y="300" class="num small s1" text-anchor="end">−2</text>
<text x="255" y="228" class="num small s1" text-anchor="end">2</text>
<text x="255" y="192" class="num small s1" text-anchor="end">4</text>
<text x="255" y="156" class="num small s1" text-anchor="end">6</text>
<text x="255" y="120" class="num small s1" text-anchor="end">8</text>
<text x="255" y="48" class="num small s1" text-anchor="end">12</text>
<line x1="26.0" y1="314.0" x2="314.0" y2="26.0" class="dash thick sA s3"/>
<circle cx="260" cy="80" r="3.2" class="dot s2"/>
<text x="268" y="94" class="num small b s2" text-anchor="start">(0, 10)</text>
<circle cx="170" cy="170" r="3.2" class="dot s2"/>
<text x="162" y="164" class="num small b s2" text-anchor="end">(−5, 5)</text>
<circle cx="80" cy="260" r="3.2" class="dot s2"/>
<text x="72" y="252" class="num small b s2" text-anchor="end">(−10, 0)</text>
<circle cx="260" cy="260" r="5" class="fillB sB s4"/>
<text x="268" y="251" class="bn small tB s4" text-anchor="start">পরীক্ষা-বিন্দু</text>
<text x="202.4" y="92.6" class="num small tA s3" text-anchor="end">x − y + 10 = 0</text>
<rect x="86.3" y="301" width="95.4" height="24" rx="6" class="fillW sA s5"/>
<text x="134" y="318" class="num b tA s5" text-anchor="middle">x − y &gt; −10</text>
</svg>
:::

**মিলিয়ে দেখো:** $x-y>-10$ থেকে $-y>-x-10$; $-1$ দিয়ে গুণ করলে চিহ্ন উল্টে $y<x+10$। অর্থাৎ রেখার নিচের পাশ — চিত্রের সাথে মিলেছে।

**উত্তর:** $x-y+10=0$ রেখার যে পাশে মূলবিন্দু আছে সেই পাশের সব বিন্দু; রেখাটি অন্তর্ভুক্ত নয়।
:::

::: q ৩ (খ)
$2x-y<6$ অসমতার সমাধান সেটের লেখচিত্র অঙ্কন করো।
:::
::: sol
**ধাপ ১ — সীমারেখা:** অসমতাটি থেকে $2x-y-6<0$। প্রথমে $2x-y-6=0$, অর্থাৎ $y=2x-6$ রেখাটি আঁকি।

রেখাটির কয়েকটি বিন্দু:

| $x$ | $0$ | $3$ | $4$ |
|---|---|---|---|
| $y$ | $-6$ | $0$ | $2$ |

ছক কাগজে ক্ষুদ্রতম বর্গের বাহুকে $1$ একক ধরে $(0,-6)$, $(3,0)$, $(4,2)$ বিন্দুগুলো বসিয়ে যোগ করি। চিহ্নটি $<,$ অর্থাৎ সমান হওয়া চলে না; তাই রেখার বিন্দুগুলো সমাধান নয় এবং রেখাটি **ভাঙা (ড্যাশ) রেখায়** আঁকি।

**ধাপ ২ — পরীক্ষা-বিন্দু:** রেখাটি মূলবিন্দু দিয়ে যায় না, তাই $(0,0)$ বসাই। $2\cdot0-0<6$, অর্থাৎ $0<6$ — **সত্য**।

**ধাপ ৩ — ছায়াচিত্র:** মূলবিন্দু রেখার যে পাশে, সেই পাশটি ছায়া করি।

::: fig চিত্র: $2x-y<6$ অসমতার লেখচিত্র (নীল অংশ সমাধান)
<svg viewBox="0 0 374 351" width="374" class="anim">
<line x1="26" y1="26" x2="26" y2="325" class="grid"/>
<line x1="49" y1="26" x2="49" y2="325" class="grid"/>
<line x1="72" y1="26" x2="72" y2="325" class="grid"/>
<line x1="95" y1="26" x2="95" y2="325" class="grid"/>
<line x1="118" y1="26" x2="118" y2="325" class="grid"/>
<line x1="141" y1="26" x2="141" y2="325" class="grid"/>
<line x1="164" y1="26" x2="164" y2="325" class="grid"/>
<line x1="187" y1="26" x2="187" y2="325" class="grid"/>
<line x1="210" y1="26" x2="210" y2="325" class="grid"/>
<line x1="233" y1="26" x2="233" y2="325" class="grid"/>
<line x1="256" y1="26" x2="256" y2="325" class="grid"/>
<line x1="279" y1="26" x2="279" y2="325" class="grid"/>
<line x1="302" y1="26" x2="302" y2="325" class="grid"/>
<line x1="325" y1="26" x2="325" y2="325" class="grid"/>
<line x1="348" y1="26" x2="348" y2="325" class="grid"/>
<line x1="26" y1="325" x2="348" y2="325" class="grid"/>
<line x1="26" y1="302" x2="348" y2="302" class="grid"/>
<line x1="26" y1="279" x2="348" y2="279" class="grid"/>
<line x1="26" y1="256" x2="348" y2="256" class="grid"/>
<line x1="26" y1="233" x2="348" y2="233" class="grid"/>
<line x1="26" y1="210" x2="348" y2="210" class="grid"/>
<line x1="26" y1="187" x2="348" y2="187" class="grid"/>
<line x1="26" y1="164" x2="348" y2="164" class="grid"/>
<line x1="26" y1="141" x2="348" y2="141" class="grid"/>
<line x1="26" y1="118" x2="348" y2="118" class="grid"/>
<line x1="26" y1="95" x2="348" y2="95" class="grid"/>
<line x1="26" y1="72" x2="348" y2="72" class="grid"/>
<line x1="26" y1="49" x2="348" y2="49" class="grid"/>
<line x1="26" y1="26" x2="348" y2="26" class="grid"/>
<polygon points="26,325 141.0,325.0 290.5,26.0 26,26" class="fillA s5" style="stroke:none;opacity:.75"/>
<line x1="18" y1="141" x2="356" y2="141" class="axis arrow2 s1"/>
<line x1="164" y1="333" x2="164" y2="18" class="axis arrow2 s1"/>
<text x="362" y="133" class="lbl s1" text-anchor="middle">X</text>
<text x="13" y="133" class="lbl s1" text-anchor="middle">X′</text>
<text x="177" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="178" y="343" class="lbl s1" text-anchor="middle">Y′</text>
<text x="156" y="156" class="lbl small s1" text-anchor="middle">O</text>
<text x="72" y="154" class="num small s1" text-anchor="middle">−4</text>
<text x="118" y="154" class="num small s1" text-anchor="middle">−2</text>
<text x="210" y="154" class="num small s1" text-anchor="middle">2</text>
<text x="302" y="154" class="num small s1" text-anchor="middle">6</text>
<text x="159" y="237" class="num small s1" text-anchor="end">−4</text>
<text x="159" y="191" class="num small s1" text-anchor="end">−2</text>
<text x="159" y="99" class="num small s1" text-anchor="end">2</text>
<text x="159" y="53" class="num small s1" text-anchor="end">4</text>
<line x1="141.0" y1="325.0" x2="290.5" y2="26.0" class="dash thick sA s3"/>
<circle cx="164" cy="279" r="3.2" class="dot s2"/>
<text x="172" y="291" class="num small b s2" text-anchor="start">(0, −6)</text>
<circle cx="233" cy="141" r="3.2" class="dot s2"/>
<text x="241" y="157" class="num small b s2" text-anchor="start">(3, 0)</text>
<circle cx="256" cy="95" r="3.2" class="dot s2"/>
<text x="264" y="105" class="num small b s2" text-anchor="start">(4, 2)</text>
<circle cx="164" cy="141" r="5" class="fillB sB s4"/>
<text x="155" y="132" class="bn small tB s4" text-anchor="end">পরীক্ষা-বিন্দু</text>
<text x="203.1" y="230.7" class="num small tA s3" text-anchor="start">2x − y − 6 = 0</text>
<rect x="51.0" y="59" width="88.0" height="24" rx="6" class="fillW sA s5"/>
<text x="95" y="76" class="num b tA s5" text-anchor="middle">2x − y &lt; 6</text>
</svg>
:::

**মিলিয়ে দেখো:** $2x-y<6$ থেকে $-y<-2x+6$; $-1$ দিয়ে গুণ করলে চিহ্ন উল্টে $y>2x-6$। এটি রেখার উপরের (বাঁ) পাশ — চিত্রের সাথে মিলেছে।

**উত্তর:** $2x-y-6=0$ রেখার যে পাশে মূলবিন্দু আছে সেই পাশের সব বিন্দু; রেখাটি অন্তর্ভুক্ত নয়।
:::

::: q ৩ (গ)
$3x-y\geq 0$ অসমতার সমাধান সেটের লেখচিত্র অঙ্কন করো।
:::
::: sol
**ধাপ ১ — সীমারেখা:** প্রথমে $3x-y=0$, অর্থাৎ $y=3x$ রেখাটি আঁকি।

রেখাটির কয়েকটি বিন্দু:

| $x$ | $0$ | $1$ | $-1$ |
|---|---|---|---|
| $y$ | $0$ | $3$ | $-3$ |

ছক কাগজে ক্ষুদ্রতম বর্গের বাহুকে $1$ একক ধরে $(0,0)$, $(1,3)$, $(-1,-3)$ বিন্দুগুলো বসিয়ে যোগ করি। চিহ্নটি $\geq,$ অর্থাৎ সমান হওয়াও চলে; তাই রেখার বিন্দুগুলোও সমাধান এবং রেখাটি **নিরেট রেখায়** আঁকি।

**ধাপ ২ — পরীক্ষা-বিন্দু:** রেখাটি মূলবিন্দু দিয়ে যায়, তাই $(0,0)$ দিয়ে পরীক্ষা চলবে না। রেখার বাইরের $(1,0)$ বিন্দু নিই। $3\cdot1-0\geq0$, অর্থাৎ $3\geq0$ — **সত্য**।

**ধাপ ৩ — ছায়াচিত্র:** রেখার যে পাশে $(1,0)$ বিন্দু আছে, অর্থাৎ ডান পাশ, সেই পাশটি ছায়া করি।

::: fig চিত্র: $3x-y\geq 0$ অসমতার লেখচিত্র (নীল অংশ সমাধান)
<svg viewBox="0 0 360 332" width="360" class="anim">
<line x1="26" y1="26" x2="26" y2="306" class="grid"/>
<line x1="54" y1="26" x2="54" y2="306" class="grid"/>
<line x1="82" y1="26" x2="82" y2="306" class="grid"/>
<line x1="110" y1="26" x2="110" y2="306" class="grid"/>
<line x1="138" y1="26" x2="138" y2="306" class="grid"/>
<line x1="166" y1="26" x2="166" y2="306" class="grid"/>
<line x1="194" y1="26" x2="194" y2="306" class="grid"/>
<line x1="222" y1="26" x2="222" y2="306" class="grid"/>
<line x1="250" y1="26" x2="250" y2="306" class="grid"/>
<line x1="278" y1="26" x2="278" y2="306" class="grid"/>
<line x1="306" y1="26" x2="306" y2="306" class="grid"/>
<line x1="334" y1="26" x2="334" y2="306" class="grid"/>
<line x1="26" y1="306" x2="334" y2="306" class="grid"/>
<line x1="26" y1="278" x2="334" y2="278" class="grid"/>
<line x1="26" y1="250" x2="334" y2="250" class="grid"/>
<line x1="26" y1="222" x2="334" y2="222" class="grid"/>
<line x1="26" y1="194" x2="334" y2="194" class="grid"/>
<line x1="26" y1="166" x2="334" y2="166" class="grid"/>
<line x1="26" y1="138" x2="334" y2="138" class="grid"/>
<line x1="26" y1="110" x2="334" y2="110" class="grid"/>
<line x1="26" y1="82" x2="334" y2="82" class="grid"/>
<line x1="26" y1="54" x2="334" y2="54" class="grid"/>
<line x1="26" y1="26" x2="334" y2="26" class="grid"/>
<polygon points="119.3,306.0 334,306 334,26 212.7,26.0" class="fillA s5" style="stroke:none;opacity:.75"/>
<line x1="18" y1="166" x2="342" y2="166" class="axis arrow2 s1"/>
<line x1="166" y1="314" x2="166" y2="18" class="axis arrow2 s1"/>
<text x="348" y="158" class="lbl s1" text-anchor="middle">X</text>
<text x="13" y="158" class="lbl s1" text-anchor="middle">X′</text>
<text x="179" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="180" y="324" class="lbl s1" text-anchor="middle">Y′</text>
<text x="176" y="181" class="lbl small s1" text-anchor="middle">O</text>
<text x="54" y="179" class="num small s1" text-anchor="middle">−4</text>
<text x="82" y="179" class="num small s1" text-anchor="middle">−3</text>
<text x="110" y="179" class="num small s1" text-anchor="middle">−2</text>
<text x="138" y="179" class="num small s1" text-anchor="middle">−1</text>
<text x="194" y="184" class="num small s1" text-anchor="middle">1</text>
<text x="222" y="179" class="num small s1" text-anchor="middle">2</text>
<text x="250" y="179" class="num small s1" text-anchor="middle">3</text>
<text x="278" y="179" class="num small s1" text-anchor="middle">4</text>
<text x="306" y="179" class="num small s1" text-anchor="middle">5</text>
<text x="171" y="282" class="num small s1" text-anchor="start">−4</text>
<text x="171" y="254" class="num small s1" text-anchor="start">−3</text>
<text x="171" y="226" class="num small s1" text-anchor="start">−2</text>
<text x="171" y="198" class="num small s1" text-anchor="start">−1</text>
<text x="171" y="114" class="num small s1" text-anchor="start">2</text>
<text x="171" y="86" class="num small s1" text-anchor="start">3</text>
<text x="171" y="58" class="num small s1" text-anchor="start">4</text>
<line x1="119.3" y1="306.0" x2="212.7" y2="26.0" pathLength="1" class="draw thick sA s3"/>
<circle cx="166" cy="166" r="3.2" class="dot s2"/>
<text x="157" y="158" class="num small b s2" text-anchor="end">(0, 0)</text>
<circle cx="194" cy="82" r="3.2" class="dot s2"/>
<text x="204" y="88" class="num small b s2" text-anchor="start">(1, 3)</text>
<circle cx="138" cy="250" r="3.2" class="dot s2"/>
<text x="128" y="254" class="num small b s2" text-anchor="end">(−1, −3)</text>
<circle cx="194" cy="166" r="5" class="fillB sB s4"/>
<text x="202" y="157" class="bn small tB s4" text-anchor="start">পরীক্ষা-বিন্দু</text>
<text x="157.6" y="45.6" class="num small tA s3" text-anchor="end">3x − y = 0</text>
<rect x="222.8" y="237" width="88.0" height="24" rx="6" class="fillW sA s5"/>
<text x="266.8" y="254" class="num b tA s5" text-anchor="middle">3x − y ≥ 0</text>
</svg>
:::

**মিলিয়ে দেখো:** $3x-y\geq0$ থেকে $y\leq3x$। বাঁ পাশের একটি বিন্দু $(-1,0)$ বসালে $-3\geq0$ — মিথ্যা। অর্থাৎ বাঁ পাশ সমাধান নয়; ডান পাশই ঠিক।

**উত্তর:** $3x-y=0$ রেখার সব বিন্দু এবং রেখাটির ডান পাশের (যে পাশে $(1,0)$ আছে) সব বিন্দু।
:::
