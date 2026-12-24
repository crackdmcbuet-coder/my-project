::: q ৭
একটি সংখ্যার বর্গের দ্বিগুণ সংখ্যাটির $5$ গুণ থেকে $3$ কম। কিন্তু ঐ সংখ্যাটির বর্গের $5$ গুণ সংখ্যাটির $2$ গুণ থেকে $3$ বেশি।

(ক) উদ্দীপকের তথ্যগুলোর সাহায্যে সমীকরণ গঠন করো।

(খ) সূত্র প্রয়োগ করে ১ম সমীকরণটি সমাধান করো।

(গ) ২য় সমীকরণটি লেখচিত্রের সাহায্যে সমাধান করো।
:::
::: sol
**(ক)** মনে করি, সংখ্যাটি $x$। তাহলে তার বর্গ $x^2$।

- ১ম তথ্য: বর্গের দ্বিগুণ $2x^2$, আর তা $5x$ থেকে $3$ কম। তাই $2x^2=5x-3$, অর্থাৎ $2x^2-5x+3=0 \ \cdots (1)$
- ২য় তথ্য: বর্গের $5$ গুণ $5x^2$, আর তা $2x$ থেকে $3$ বেশি। তাই $5x^2=2x+3$, অর্থাৎ $5x^2-2x-3=0 \ \cdots (2)$

**(খ)** $2x^2-5x+3=0$ কে $ax^2+bx+c=0$ এর সাথে তুলনা করে পাই $a=2,\ b=-5,\ c=3$।

দ্বিঘাত সমীকরণের সূত্র প্রয়োগ করে,
$$\begin{aligned}
x &= \frac{-b\pm\sqrt{b^2-4ac}}{2a} \\
&= \frac{-(-5)\pm\sqrt{(-5)^2-4\cdot 2\cdot 3}}{2\cdot 2} \\
&= \frac{5\pm\sqrt{25-24}}{4} \\
&= \frac{5\pm 1}{4}
\end{aligned}$$
$\therefore x=\dfrac{5+1}{4}=\dfrac32$ অথবা $x=\dfrac{5-1}{4}=1$

**শুদ্ধি পরীক্ষা:** $x=\dfrac32$ হলে $2x^2=\dfrac92$ এবং $5x-3=\dfrac{15}{2}-3=\dfrac92$। $x=1$ হলে $2x^2=2$ এবং $5x-3=2$। দুটিই সঠিক।

**(গ)** মনে করি, $y=5x^2-2x-3$। এর লেখচিত্র $x$-অক্ষকে যে যে বিন্দুতে ছেদ করে, সেখানে $y=0$; তাই ঐ বিন্দুগুলোর $x$ স্থানাঙ্কই (2) নং সমীকরণের সমাধান।

$x$ এর কয়েকটি মানের জন্য $y$ এর মান বের করি:

| $x$ | $-1$ | $-0.6$ | $-0.5$ | $0$ | $0.2$ | $0.5$ | $1$ | $1.2$ | $1.4$ |
|---|---|---|---|---|---|---|---|---|---|
| $y$ | $4$ | $0$ | $-0.75$ | $-3$ | $-3.2$ | $-2.75$ | $0$ | $1.8$ | $4$ |

ছক কাগজে বিন্দুগুলো বসিয়ে মসৃণ বক্ররেখায় যোগ করি।

::: fig চিত্র: $y=5x^2-2x-3$ এর লেখচিত্র ($x$-অক্ষে প্রতি ঘর $0.5$ একক, $y$-অক্ষে প্রতি ঘর $1$ একক)
<svg viewBox="0 0 460 330" width="440" class="anim">
<line x1="45" y1="24" x2="45" y2="306" class="grid"/>
<line x1="100" y1="24" x2="100" y2="306" class="grid"/>
<line x1="155" y1="24" x2="155" y2="306" class="grid"/>
<line x1="210" y1="24" x2="210" y2="306" class="grid"/>
<line x1="265" y1="24" x2="265" y2="306" class="grid"/>
<line x1="320" y1="24" x2="320" y2="306" class="grid"/>
<line x1="375" y1="24" x2="375" y2="306" class="grid"/>
<line x1="430" y1="24" x2="430" y2="306" class="grid"/>
<line x1="34" y1="284" x2="440" y2="284" class="grid"/>
<line x1="34" y1="258" x2="440" y2="258" class="grid"/>
<line x1="34" y1="232" x2="440" y2="232" class="grid"/>
<line x1="34" y1="206" x2="440" y2="206" class="grid"/>
<line x1="34" y1="180" x2="440" y2="180" class="grid"/>
<line x1="34" y1="154" x2="440" y2="154" class="grid"/>
<line x1="34" y1="128" x2="440" y2="128" class="grid"/>
<line x1="34" y1="102" x2="440" y2="102" class="grid"/>
<line x1="34" y1="76" x2="440" y2="76" class="grid"/>
<line x1="34" y1="50" x2="440" y2="50" class="grid"/>
<line x1="34" y1="24" x2="440" y2="24" class="grid"/>
<line x1="34" y1="180" x2="446" y2="180" class="axis arrow s1"/>
<line x1="210" y1="308" x2="210" y2="16" class="axis arrow s1"/>
<text x="448" y="172" class="lbl s1" text-anchor="middle">X</text><text x="224" y="20" class="lbl s1" text-anchor="middle">Y</text><text x="200" y="195" class="lbl s1" text-anchor="middle">O</text>
<text x="89" y="196" class="num small s1" text-anchor="middle">−1</text>
<text x="332" y="196" class="num small s1" text-anchor="middle">1</text>
<text x="203" y="132" class="num small s1" text-anchor="end">2</text>
<text x="203" y="80" class="num small s1" text-anchor="end">4</text>
<path d="M89 43.5 L93.8 57.9 L98.5 71.8 L103.3 85.2 L108.1 98.2 L112.8 110.6 L117.6 122.6 L122.4 134.1 L127.1 145.1 L131.9 155.5 L136.7 165.6 L141.4 175.1 L146.2 184.1 L151 192.7 L155.7 200.7 L160.5 208.3 L165.3 215.4 L170 221.9 L174.8 228 L179.6 233.7 L184.3 238.8 L189.1 243.4 L193.9 247.6 L198.6 251.2 L203.4 254.4 L208.2 257.1 L212.9 259.3 L217.7 261 L222.5 262.2 L227.2 263 L232 263.2 L236.8 263 L241.5 262.2 L246.3 261 L251.1 259.3 L255.8 257.1 L260.6 254.4 L265.4 251.2 L270.1 247.6 L274.9 243.4 L279.7 238.8 L284.4 233.7 L289.2 228 L294 221.9 L298.7 215.4 L303.5 208.3 L308.3 200.7 L313 192.7 L317.8 184.1 L322.6 175.1 L327.3 165.6 L332.1 155.5 L336.9 145.1 L341.6 134.1 L346.4 122.6 L351.2 110.6 L355.9 98.2 L360.7 85.2 L365.5 71.8 L370.2 57.9 L375 43.5" pathLength="1" class="draw thick sA s4"/>
<circle cx="100" cy="76" r="3" class="dot s2"/><text x="110" y="80" class="num small s2" text-anchor="start">(−1, 4)</text>
<circle cx="155" cy="199.5" r="3" class="dot s2"/><text x="145" y="209.5" class="num small s2" text-anchor="end">(−0.5, −0.75)</text>
<circle cx="210" cy="258" r="3" class="dot s2"/><text x="196" y="266" class="num small s2" text-anchor="end">(0, −3)</text>
<circle cx="232" cy="263.2" r="3" class="dot s2"/><text x="236" y="283.2" class="num small s2" text-anchor="start">(0.2, −3.2)</text>
<circle cx="265" cy="251.5" r="3" class="dot s2"/><text x="277" y="259.5" class="num small s2" text-anchor="start">(0.5, −2.75)</text>
<circle cx="342" cy="133.2" r="3" class="dot s2"/><text x="352" y="137.2" class="num small s2" text-anchor="start">(1.2, 1.8)</text>
<circle cx="364" cy="76" r="3" class="dot s2"/><text x="354" y="80" class="num small s2" text-anchor="end">(1.4, 4)</text>
<circle cx="144" cy="180" r="3" class="dot s3"/><circle cx="144" cy="180" r="7" class="hl s5"/><text x="156" y="170" class="num small b tB s3" text-anchor="start">(−0.6, 0)</text>
<circle cx="320" cy="180" r="3" class="dot s3"/><circle cx="320" cy="180" r="7" class="hl s5"/><text x="308" y="170" class="num small b tB s3" text-anchor="end">(1, 0)</text>
</svg>
:::

লেখচিত্রটি $x$-অক্ষকে $(-0.6,\,0)$ ও $(1,\,0)$ বিন্দুতে ছেদ করেছে। সুতরাং সমাধান $x=-0.6=-\dfrac35$ এবং $x=1$।

**শুদ্ধি পরীক্ষা:** $5(-0.6)^2-2(-0.6)-3=1.8+1.2-3=0$ এবং $5(1)^2-2(1)-3=0$।

**উত্তর:** (ক) $2x^2=5x-3$ এবং $5x^2=2x+3$; (খ) $x=1,\ \dfrac32$; (গ) $x=1,\ -\dfrac35$

::: tip
$x=1$ দুটি সমীকরণেরই মূল। তাই উদ্দীপকের দুটি তথ্যই যে সংখ্যাটি একসঙ্গে মানে, সেটি $1$।
:::
:::

::: q ৮
জনাব আশফাক আলীর আয়তাকার এক খণ্ড জমির ক্ষেত্রফল $0.12$ হেক্টর। জমিটির অর্ধপরিসীমা এর একটি কর্ণ অপেক্ষা $20$ মিটার বেশি। তিনি তাঁর জমি থেকে শ্যাম বাবুর নিকট আয়তাকার এক তৃতীয়াংশ বিক্রি করেন। শ্যাম বাবুর জমির দৈর্ঘ্য, প্রস্থ অপেক্ষা $5$ মিটার বেশি। [$1$ হেক্টর $=10{,}000$ বর্গমিটার]

(ক) উদ্দীপকের আলোকে দুটি সমীকরণ গঠন করো।

(খ) আশফাক আলীর জমির দৈর্ঘ্য ও প্রস্থ নির্ণয় করো।

(গ) শ্যাম বাবুর জমির কর্ণের দৈর্ঘ্য ও পরিসীমা নির্ণয় করো।
:::
::: sol
::: fig চিত্র: দুজনের জমি (একই স্কেলে আঁকা, দৈর্ঘ্য মিটারে)
<svg viewBox="0 0 520 250" width="500" class="anim">
<rect x="40" y="30" width="240" height="180" class="fillA s1"/>
<line x1="40" y1="210" x2="280" y2="30" class="hl s2"/>
<path d="M40 198 h12 v12" class="thin s1"/>
<text x="160" y="228" class="lbl s1" text-anchor="middle">x</text>
<text x="24" y="124" class="lbl s1" text-anchor="middle">y</text>
<text x="124" y="96" class="lbl tB s2" text-anchor="middle">√(x² + y²)</text>
<text x="208" y="154" class="num s3" text-anchor="middle">1200</text>
<text x="208" y="172" class="bn small s3" text-anchor="middle">বর্গমিটার</text>
<text x="160" y="20" class="bn small s1" text-anchor="middle">আশফাক আলীর জমি</text>
<rect x="330" y="30" width="135.9" height="105.9" class="fillC s4"/>
<line x1="330" y1="135.9" x2="465.9" y2="30" class="hl s5"/>
<text x="398" y="153.9" class="lbl s4" text-anchor="middle">b <tspan class="num">+ 5</tspan></text>
<text x="479.9" y="87" class="lbl s4" text-anchor="middle">b</text>
<text x="425.2" y="102" class="num s4" text-anchor="middle">400</text>
<text x="425.2" y="118" class="bn small s4" text-anchor="middle">বর্গমিটার</text>
<text x="398" y="20" class="bn small s4" text-anchor="middle">শ্যাম বাবুর জমি</text>
</svg>
:::

**(ক)** মনে করি, আশফাক আলীর জমির দৈর্ঘ্য $x$ মিটার ও প্রস্থ $y$ মিটার, যেখানে $x>y>0$।

ক্ষেত্রফল $=0.12\times 10000=1200$ বর্গমিটার। অতএব
$$xy=1200 \quad\cdots (1)$$
অর্ধপরিসীমা $=\dfrac{2(x+y)}{2}=x+y$ মিটার এবং কর্ণ $=\sqrt{x^2+y^2}$ মিটার। অতএব
$$x+y=\sqrt{x^2+y^2}+20 \quad\cdots (2)$$

**(খ)** (2) থেকে মূল চিহ্নটিকে একা রেখে বর্গ করি:
$$\begin{aligned}
(x+y)-20 &= \sqrt{x^2+y^2} \\
(x+y)^2-40(x+y)+400 &= x^2+y^2 \\
x^2+y^2+2xy-40(x+y)+400 &= x^2+y^2 \\
2xy+400 &= 40(x+y) \\
2\times 1200+400 &= 40(x+y) \qquad [(1)\text{ থেকে}] \\
x+y &= \frac{2800}{40}=70 \quad\cdots (3)
\end{aligned}$$
আবার,
$$\begin{aligned}
(x-y)^2 &= (x+y)^2-4xy \\
&= 70^2-4\times 1200 \\
&= 4900-4800=100
\end{aligned}$$
$x>y$ বলে $x-y=10 \ \cdots (4)$

(3) ও (4) যোগ করে $2x=80$, অর্থাৎ $x=40$। (3) থেকে $y=70-40=30$।

**শুদ্ধি পরীক্ষা:** $40\times 30=1200$; কর্ণ $=\sqrt{40^2+30^2}=50$ এবং $40+30=70=50+20$। দুটি শর্তই মেলে।

$\therefore$ দৈর্ঘ্য $40$ মিটার ও প্রস্থ $30$ মিটার।

**(গ)** শ্যাম বাবুর জমির ক্ষেত্রফল $=\dfrac13\times 1200=400$ বর্গমিটার।

মনে করি, এর প্রস্থ $b$ মিটার ও দৈর্ঘ্য $l$ মিটার। তাহলে $l-b=5$ এবং $lb=400$।

*কর্ণ:*
$$\begin{aligned}
l^2+b^2 &= (l-b)^2+2lb \\
&= 5^2+2\times 400=825
\end{aligned}$$
$\therefore$ কর্ণ $=\sqrt{825}=\sqrt{25\times 33}=5\sqrt{33}\approx 28.72$ মিটার।

*পরিসীমা:*
$$\begin{aligned}
(l+b)^2 &= (l-b)^2+4lb \\
&= 5^2+4\times 400=1625
\end{aligned}$$
$l+b$ ধনাত্মক, তাই $l+b=\sqrt{1625}=\sqrt{25\times 65}=5\sqrt{65}$।

$\therefore$ পরিসীমা $=2(l+b)=10\sqrt{65}\approx 80.62$ মিটার।

**অন্যভাবে মিলিয়ে দেখা:** $l=b+5$ বসালে $b(b+5)=400$, অর্থাৎ $b^2+5b-400=0$। সূত্র থেকে ধনাত্মক মূল $b=\dfrac{-5+\sqrt{1625}}{2}\approx 17.66$, তাই $l\approx 22.66$। তাহলে $2(l+b)\approx 80.62$, আর $\sqrt{l^2+b^2}\approx 28.72$।

**উত্তর:** (ক) $xy=1200$ এবং $x+y=\sqrt{x^2+y^2}+20$; (খ) দৈর্ঘ্য $40$ মিটার, প্রস্থ $30$ মিটার; (গ) কর্ণ $5\sqrt{33}$ মিটার (প্রায় $28.72$ মিটার), পরিসীমা $10\sqrt{65}$ মিটার (প্রায় $80.62$ মিটার)
:::
