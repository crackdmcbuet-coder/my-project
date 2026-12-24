## ৬.৩ দুই চলকবিশিষ্ট সরল একঘাত অসমতা

এতক্ষণ অসমতায় চলক ছিল একটি, তাই সমাধান দেখানো গেছে সংখ্যারেখায়। চলক দুটি ($x$ ও $y$) হলে প্রতিটি সম্ভাব্য জোড়া $(x, y)$ সমতলের একটি বিন্দু। তাই এবার দরকার পুরো $XY$ সমতল। প্রশ্নটি হলো: একটি সরলরেখার কোন পাশে কোন অসমতা সত্য?

::: concept সহজ ভাষায়: $3$ লিটারের একটি কলসি
একটি খালি কলসিতে ঠিক $3$ লিটার পানি ধরে। তুমি ঢাললে $x$ লিটার, তোমার বন্ধু ঢালল $y$ লিটার। তখন $x + y - 3$ রাশিটি বলে দেয় কী ঘটল:

- $x + y - 3 = 0$: কলসি কানায় কানায় ভরা।
- $x + y - 3 > 0$: পানি উপচে পড়েছে। যেমন $x = 2,\ y = 2$ হলে মান $1$, অর্থাৎ $1$ লিটার বেশি।
- $x + y - 3 < 0$: কলসি পুরো ভরেনি। যেমন $x = 1,\ y = 1$ হলে মান $-1$, অর্থাৎ $1$ লিটার কম।

«ঠিক ভরা» জোড়াগুলো সমতলে একটি সরলরেখার ওপর থাকে। «বেশি» জোড়াগুলো পড়ে রেখার এক পাশে, «কম» জোড়াগুলো অন্য পাশে। (পানির পরিমাণ ঋণাত্মক হয় না, কিন্তু সমতলের বিন্দুতে $x, y$ ঋণাত্মকও হতে পারে; নিয়ম তখনও একই।)
:::

::: formula দুই চলকের সরল একঘাত অসমতা
$a, b, c$ বাস্তব সংখ্যা এবং $a$ ও $b$ একসঙ্গে শূন্য না হলে নিচের প্রতিটি দুই চলকবিশিষ্ট সরল একঘাত অসমতা:

$$ax + by + c > 0, \quad ax + by + c < 0, \quad ax + by + c \geq 0, \quad ax + by + c \leq 0$$
:::

### ফিরে দেখা: সরলরেখার সমীকরণ

$y = mx + c$ আকারের সমীকরণের লেখচিত্র একটি সরলরেখা। সব পদ এক পাশে আনলে সমীকরণটি **সাধারণ আকার** $ax + by + c = 0$ পায়। যেমন $y = 3 - x$ থেকে $x + y - 3 = 0$, এখানে $a = 1,\ b = 1,\ c = -3$।

::: cards বিন্দুটি রেখাস্থিত, নাকি রেখার বাইরে?
- **লেখস্থিত বিন্দু**
  ভুজ ও কোটি বসালে সমীকরণ সিদ্ধ হয়, অর্থাৎ $ax + by + c = 0$। যেমন $(1, 2)$: $1 + 2 - 3 = 0$।
- **লেখের বহিঃস্থ বিন্দু**
  সমীকরণ সিদ্ধ হয় না। তখন $ax + by + c$ হয় $0$-এর চেয়ে বড়, নয়তো ছোট। যেমন $(2, 2)$: $2 + 2 - 3 = 1 > 0$।
:::

::: warn দুই আকারের $c$ এক নয়
$y = mx + c$ আর $ax + by + c = 0$, দুটিতেই $c$ অক্ষরটি আছে, কিন্তু মান সাধারণত আলাদা। $y = -x + 3$-এ ধ্রুবকটি $3$, অথচ একই রেখার $x + y - 3 = 0$ রূপে ধ্রুবকটি $-3$। আবার $x = 2$-এর মতো খাড়া রেখাকে $y = mx + c$ আকারে লেখাই যায় না, কিন্তু সাধারণ আকারে যায়: $x - 2 = 0$ ($b = 0$)।
:::

### $f(P)$ প্রতীক

বারবার «$P$ বিন্দুর ভুজ ও কোটি বসালে $ax + by + c$ রাশির যে মান হয়» বলা লম্বা। তাই এই মানকে সংক্ষেপে $f(P)$ লেখা হয়।

::: formula $P$ বিন্দুতে রাশির মান $f(P)$
$P(x_1, y_1)$ সমতলের একটি বিন্দু হলে $ax + by + c$ রাশিতে $x = x_1,\ y = y_1$ বসিয়ে
$$f(P) = ax_1 + by_1 + c$$

- $P$ লেখস্থিত হলে $f(P) = 0$
- $P$ লেখের বহিঃস্থ হলে $f(P) > 0$ অথবা $f(P) < 0$
:::

যেমন রাশিটি $x + y - 3$ এবং $P(4, 1)$ হলে $f(P) = 4 + 1 - 3 = 2$। $f(P)$ সব সময় একটি **সংখ্যা**, বিন্দু নয়।

::: example বাড়তি উদাহরণ ১ (বিন্দুর অবস্থান যাচাই)
রেখাটি $3x - 2y - 4 = 0$। $A(1, 2)$, $B(4, -1)$, $C(2, 1)$ ও $D(0, -5)$ বিন্দুতে রাশিটির মান বের করো। কোন বিন্দুটি রেখার ওপর? কোনগুলো রেখার একই পাশে?

::: sol
$f(P)$ হলো $P$ বিন্দুতে $3x - 2y - 4$ এর মান।

$$\begin{aligned}
f(A) &= 3\cdot 1 - 2\cdot 2 - 4 = 3 - 4 - 4 = -5 \\
f(B) &= 3\cdot 4 - 2\cdot(-1) - 4 = 12 + 2 - 4 = 10 \\
f(C) &= 3\cdot 2 - 2\cdot 1 - 4 = 6 - 2 - 4 = 0 \\
f(D) &= 3\cdot 0 - 2\cdot(-5) - 4 = 0 + 10 - 4 = 6
\end{aligned}$$

$f(C) = 0$, তাই $C$ রেখার ওপর। $f(B)$ ও $f(D)$ দুটিই ধনাত্মক, তাই $B$ ও $D$ একই পাশে। $f(A)$ ঋণাত্মক, তাই $A$ অন্য পাশে। (চিহ্ন এক হলে পাশও এক কেন, তা একটু পরেই অর্ধতলের নিয়মে দেখবে।)

::: fig চিত্র: $3x - 2y - 4 = 0$ রেখা ও চারটি বিন্দুতে রাশির মান
<svg viewBox="0 0 340 340" width="310" class="anim">
<line x1="16" y1="324" x2="16" y2="16" class="grid"/>
<line x1="44" y1="324" x2="44" y2="16" class="grid"/>
<line x1="72" y1="324" x2="72" y2="16" class="grid"/>
<line x1="100" y1="324" x2="100" y2="16" class="grid"/>
<line x1="128" y1="324" x2="128" y2="16" class="grid"/>
<line x1="156" y1="324" x2="156" y2="16" class="grid"/>
<line x1="184" y1="324" x2="184" y2="16" class="grid"/>
<line x1="212" y1="324" x2="212" y2="16" class="grid"/>
<line x1="240" y1="324" x2="240" y2="16" class="grid"/>
<line x1="268" y1="324" x2="268" y2="16" class="grid"/>
<line x1="296" y1="324" x2="296" y2="16" class="grid"/>
<line x1="324" y1="324" x2="324" y2="16" class="grid"/>
<line x1="16" y1="324" x2="324" y2="324" class="grid"/>
<line x1="16" y1="296" x2="324" y2="296" class="grid"/>
<line x1="16" y1="268" x2="324" y2="268" class="grid"/>
<line x1="16" y1="240" x2="324" y2="240" class="grid"/>
<line x1="16" y1="212" x2="324" y2="212" class="grid"/>
<line x1="16" y1="184" x2="324" y2="184" class="grid"/>
<line x1="16" y1="156" x2="324" y2="156" class="grid"/>
<line x1="16" y1="128" x2="324" y2="128" class="grid"/>
<line x1="16" y1="100" x2="324" y2="100" class="grid"/>
<line x1="16" y1="72" x2="324" y2="72" class="grid"/>
<line x1="16" y1="44" x2="324" y2="44" class="grid"/>
<line x1="16" y1="16" x2="324" y2="16" class="grid"/>
<line x1="16" y1="156" x2="324" y2="156" class="axis arrow2"/>
<line x1="100" y1="324" x2="100" y2="16" class="axis arrow2"/>
<text x="322" y="148" class="lbl" text-anchor="end">X</text>
<text x="18" y="148" class="lbl" text-anchor="start">X′</text>
<text x="109" y="24" class="lbl" text-anchor="start">Y</text>
<text x="91" y="323" class="lbl" text-anchor="end">Y′</text>
<text x="94" y="170" class="lbl" text-anchor="end">O</text>
<text x="44" y="170" class="num small" text-anchor="middle">−2</text>
<text x="156" y="170" class="num small" text-anchor="middle">2</text>
<text x="268" y="170" class="num small" text-anchor="middle">6</text>
<text x="94" y="272" class="num small" text-anchor="end">−4</text>
<text x="94" y="216" class="num small" text-anchor="end">−2</text>
<text x="94" y="104" class="num small" text-anchor="end">2</text>
<text x="94" y="48" class="num small" text-anchor="end">4</text>
<line x1="29.1" y1="318.4" x2="226.9" y2="21.6" pathLength="1" class="thick aux draw s1"/>
<text x="207.3" y="76" class="num tA s1" text-anchor="start">3x − 2y − 4 = 0</text>
<circle cx="128" cy="100" r="3.2" class="dot s2"/>
<text x="128" y="91" class="num b s2" text-anchor="middle">A: −5</text>
<circle cx="212" cy="184" r="3.2" class="dot s3"/>
<text x="220" y="198" class="num b s3" text-anchor="start">B: +10</text>
<circle cx="156" cy="128" r="3.2" class="dot s4"/>
<text x="165" y="136" class="num b s4" text-anchor="start">C: 0</text>
<circle cx="100" cy="296" r="3.2" class="dot s5"/>
<text x="109" y="308" class="num b s5" text-anchor="start">D: +6</text>
</svg>
:::

**উত্তর:** মান যথাক্রমে $-5,\ 10,\ 0,\ 6$; $C$ রেখার ওপর; $B$ ও $D$ একই পাশে, $A$ বিপরীত পাশে।
:::
:::

### রেখা সমতলকে দুই অর্ধতলে ভাগ করে

মাঠের মাঝ বরাবর সোজা একটি দাগ টানলে মাঠ দুই ভাগ হয়; দাগ না পেরিয়ে এক ভাগ থেকে অন্য ভাগে যাওয়া যায় না। সমতলে অসীম সরলরেখাও তা-ই করে। রেখার প্রতিটি পাশকে বলে **অর্ধতল**।

::: formula অর্ধতলের নিয়ম
$ax + by + c = 0$ রেখাটি তার বহিঃস্থ সব বিন্দুকে দুইটি অর্ধতলে ভাগ করে।

- এক অর্ধতলের **প্রতিটি** বিন্দু $P$-এর জন্য $f(P) > 0$
- অপর অর্ধতলের **প্রতিটি** বিন্দু $P$-এর জন্য $f(P) < 0$
- রেখাস্থিত প্রতিটি বিন্দু $P$-এর জন্য $f(P) = 0$
:::

::: fig চিত্র: একটি রেখা, দুইটি অর্ধতল (কোন পাশটি ধনাত্মক হবে তা $a, b$-এর চিহ্নের ওপর নির্ভর করে)
<svg viewBox="0 0 392 242" width="370" class="anim">
<polygon points="46,226 16,226 16,16 376,16 376,31" class="fillC s2" style="stroke:none"/>
<polygon points="46,226 376,226 376,31" class="fillB s3" style="stroke:none"/>
<line x1="46" y1="226" x2="376" y2="31" pathLength="1" class="thick aux draw s1"/>
<text x="108" y="211.6" class="num tA s1" text-anchor="start">ax + by + c = 0</text>
<circle cx="226" cy="119.6" r="3.2" class="dot s1"/>
<text x="236" y="133.6" class="lbl s1" text-anchor="start">P₁</text>
<circle cx="136" cy="76" r="3.2" class="dot s2"/>
<text x="146" y="70" class="lbl s2" text-anchor="start">P₂</text>
<text x="136" y="98" class="num tC s2" text-anchor="middle">f(P₂) &gt; 0</text>
<circle cx="316" cy="166" r="3.2" class="dot s3"/>
<text x="326" y="160" class="lbl s3" text-anchor="start">P₃</text>
<text x="316" y="188" class="num tB s3" text-anchor="middle">f(P₃) &lt; 0</text>
<text x="266" y="133.6" class="num tA s1" text-anchor="start">f(P₁) = 0</text>
<text x="94" y="40" class="bn s2" text-anchor="middle">এক অর্ধতল</text>
<text x="316" y="214" class="bn s3" text-anchor="middle">অপর অর্ধতল</text>
</svg>
:::

#### নিয়মটি কেন সত্য

ধরো রেখাটি খাড়া নয়, অর্থাৎ $b \neq 0$। রেখার বাইরে $P(x_1, y_1)$ একটি বিন্দু। $P$ থেকে সোজা উপরে বা নিচে গেলে রেখার ওপর একই ভুজের একটি বিন্দু $Q(x_1, y_0)$ পাবে।

::: fig চিত্র: $P$ ও $Q$-এর ভুজ একই, শুধু কোটি আলাদা
<svg viewBox="0 0 304 270" width="290" class="anim">
<line x1="16" y1="220" x2="288" y2="220" class="axis arrow2"/>
<line x1="50" y1="254" x2="50" y2="16" class="axis arrow2"/>
<text x="286" y="212" class="lbl" text-anchor="end">X</text>
<text x="59" y="24" class="lbl" text-anchor="start">Y</text>
<text x="44" y="234" class="lbl" text-anchor="end">O</text>
<line x1="16" y1="206.4" x2="288" y2="97.6" pathLength="1" class="thick aux draw s1"/>
<text x="284" y="78" class="num tA s1" text-anchor="end">ax + by + c = 0</text>
<circle cx="152" cy="50" r="3.2" class="dot s2"/>
<text x="142" y="48" class="num s2" text-anchor="end">P(x₁, y₁)</text>
<line x1="152" y1="50" x2="152" y2="152" class="dash hl s3"/>
<circle cx="152" cy="152" r="3.2" class="dot s4"/>
<text x="160" y="170" class="num s4" text-anchor="start">Q(x₁, y₀)</text>
<text x="144" y="94.2" class="num tB s4" text-anchor="end">y₁ − y₀</text>
</svg>
:::

$Q$ রেখার ওপর, তাই $f(Q) = 0$। সুতরাং

$$\begin{aligned}
f(P) &= f(P) - f(Q) \\
&= (ax_1 + by_1 + c) - (ax_1 + by_0 + c) \\
&= b(y_1 - y_0)
\end{aligned}$$

$P$ রেখার উপরের পাশে যেখানেই থাকুক, $y_1 - y_0$ ধনাত্মক; নিচের পাশে যেখানেই থাকুক, ঋণাত্মক। আর $b$ একটি নির্দিষ্ট সংখ্যা। তাই এক পাশে $f(P)$-এর চিহ্ন সর্বত্র একই, অন্য পাশে ঠিক তার বিপরীত।

রেখাটি খাড়া হলে ($b = 0$) একইভাবে পাশাপাশি সরে রেখার $Q(x_0, y_1)$ বিন্দু নাও। তখন $f(P) = a(x_1 - x_0)$। এর চিহ্ন ডান পাশে সর্বত্র এক, বাঁ পাশে তার বিপরীত।

::: tip $b$-এর চিহ্ন দেখেই পাশ চেনা
$f(P) = b(y_1 - y_0)$ থেকে সরাসরি পাওয়া যায়:

| সহগ | ধনাত্মক পাশ | ঋণাত্মক পাশ |
|---|---|---|
| $b > 0$ | রেখার উপরে | রেখার নিচে |
| $b < 0$ | রেখার নিচে | রেখার উপরে |
| $b = 0,\ a > 0$ | রেখার ডানে | রেখার বাঁয়ে |
| $b = 0,\ a < 0$ | রেখার বাঁয়ে | রেখার ডানে |

পরীক্ষার খাতায় একটি বিন্দু বসিয়ে দেখাও; এই ছকটি উত্তর মিলিয়ে নেওয়ার জন্য।
:::

