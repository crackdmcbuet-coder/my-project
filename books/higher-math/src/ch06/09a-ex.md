## নমুনা প্রশ্ন

::: tip এই অনুশীলনীতে যা যা লাগবে
- **বিন্দু যাচাই:** কোনো বিন্দু $(x,y)$ সমীকরণে বসালে দুই পক্ষ সমান হলে তবেই বিন্দুটি সমীকরণের লেখচিত্রে আছে।
- **কথার ভাষা থেকে অসমতা:** «অনূর্ধ্ব $54$» মানে $\leq 54$; «$12$ অপেক্ষা ছোট» মানে $<12$।
- **গতির সূত্র:** দূরত্ব $=$ গতিবেগ $\times$ সময়। বায়ু প্রতিকূল হলে কার্যকর গতিবেগ কমে, অনুকূল হলে বাড়ে।
:::

### বহুনির্বাচনি প্রশ্ন

::: q ১
$2xy+y=3$ সমীকরণটির সঠিক স্থানাঙ্ক কোনগুলো?

(ক) $(1,-1),\ (2,-1)$  (খ) $(1,1),\ (-1,-3)$

(গ) $(1,1),\ (-2,1)$  (ঘ) $(-1,1),\ (2,-1)$
:::
::: sol
প্রতিটি বিন্দুর $x$ ও $y$ এর মান বামপক্ষ $2xy+y$-এ বসাই। মান $3$ হলে বিন্দুটি সঠিক।

| বিন্দু | $2xy+y$ এর মান | $3$ এর সমান? |
|---|---|---|
| $(1,-1)$ | $2\cdot1\cdot(-1)+(-1)=-3$ | না |
| $(2,-1)$ | $2\cdot2\cdot(-1)+(-1)=-5$ | না |
| $(1,1)$ | $2\cdot1\cdot1+1=3$ | হ্যাঁ |
| $(-1,-3)$ | $2\cdot(-1)\cdot(-3)+(-3)=6-3=3$ | হ্যাঁ |
| $(-2,1)$ | $2\cdot(-2)\cdot1+1=-3$ | না |
| $(-1,1)$ | $2\cdot(-1)\cdot1+1=-1$ | না |

শুধু (খ)-এর দুটি বিন্দুই সমীকরণটি সিদ্ধ করে।

**উত্তর:** (খ)
:::

::: q ২
$a$, $b$ ও $c$ তিনটি বাস্তব সংখ্যা। $a>b$ এবং $c\neq0$ হলে

(i) $ac>bc$ যখন $c>0$

(ii) $ac<bc$ যখন $c<0$

(iii) $\dfrac ac>\dfrac bc$ যখন $c>0$

নিচের কোনটি সঠিক?

(ক) i, ii  (খ) i, iii  (গ) ii, iii  (ঘ) i, ii ও iii
:::
::: sol
- **(i) সত্য:** ধনাত্মক সংখ্যা দিয়ে গুণ করলে অসমতার দিক বদলায় না। যেমন $5>3$ হলে $5\times2>3\times2$, অর্থাৎ $10>6$।
- **(ii) সত্য:** ঋণাত্মক সংখ্যা দিয়ে গুণ করলে দিক পাল্টে যায়। যেমন $5\times(-2)<3\times(-2)$, অর্থাৎ $-10<-6$।
- **(iii) সত্য:** $c>0$ হলে $\dfrac1c>0$। তাই $c$ দিয়ে ভাগ করা মানে ধনাত্মক সংখ্যা $\dfrac1c$ দিয়ে গুণ করা, দিক একই থাকে।

তিনটি উক্তিই সঠিক।

**উত্তর:** (ঘ)
:::

::: q ৩
নিম্নোক্ত অসমতাটি থেকে ৩ ও ৪ নম্বর প্রশ্নের উত্তর দাও:

$$x\leq\frac x4+3$$

অসমতাটির সমাধান সেট কোনটি?

(ক) $S=\{x\in\mathbb{R}: x>4\}$  (খ) $S=\{x\in\mathbb{R}: x<4\}$

(গ) $S=\{x\in\mathbb{R}: x\leq4\}$  (ঘ) $S=\{x\in\mathbb{R}: x\geq4\}$
:::
::: sol
$$\begin{aligned}
& x\leq\frac x4+3 \\
\Rightarrow\ & 4x\leq x+12 && [\text{উভয়পক্ষকে } 4 \text{ দিয়ে গুণ করে}] \\
\Rightarrow\ & 4x-x\leq 12 && [\text{উভয়পক্ষ থেকে } x \text{ বিয়োগ করে}] \\
\Rightarrow\ & 3x\leq12 \\
\Rightarrow\ & x\leq4 && [\text{উভয়পক্ষকে } 3 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

$\therefore$ সমাধান সেট $S=\{x\in\mathbb{R}: x\leq4\}$।

**যাচাই:** $x=4$ হলে $4\leq1+3$ (সত্য); $x=0$ হলে $0\leq3$ (সত্য); $x=8$ হলে $8\leq5$ (মিথ্যা)।

**উত্তর:** (গ)
:::

::: q ৪
$x\leq\dfrac x4+3$ অসমতাটির সমাধান সেটের সংখ্যারেখা কোনটি?

::: fig চিত্র: প্রশ্ন ৪ এর চারটি অপশন
<svg viewBox="0 0 560 210" width="480">
<text x="30.0" y="31.0" class="bn b" text-anchor="middle">(ক)</text>
<line x1="70" y1="26" x2="545" y2="26" class="axis arrow2"/>
<line x1="130" y1="21" x2="130" y2="31" class="axis"/>
<text x="130.0" y="49.0" class="num" text-anchor="middle">−2</text>
<line x1="175" y1="21" x2="175" y2="31" class="axis"/>
<text x="175.0" y="49.0" class="num" text-anchor="middle">−1</text>
<line x1="220" y1="21" x2="220" y2="31" class="axis"/>
<text x="220.0" y="49.0" class="num" text-anchor="middle">0</text>
<line x1="265" y1="21" x2="265" y2="31" class="axis"/>
<text x="265.0" y="49.0" class="num" text-anchor="middle">1</text>
<line x1="310" y1="21" x2="310" y2="31" class="axis"/>
<text x="310.0" y="49.0" class="num" text-anchor="middle">2</text>
<line x1="355" y1="21" x2="355" y2="31" class="axis"/>
<text x="355.0" y="49.0" class="num" text-anchor="middle">3</text>
<line x1="400" y1="21" x2="400" y2="31" class="axis"/>
<text x="400.0" y="49.0" class="num" text-anchor="middle">4</text>
<line x1="445" y1="21" x2="445" y2="31" class="axis"/>
<text x="445.0" y="49.0" class="num" text-anchor="middle">5</text>
<line x1="490" y1="21" x2="490" y2="31" class="axis"/>
<text x="490.0" y="49.0" class="num" text-anchor="middle">6</text>
<circle cx="400" cy="26" r="5" class="fillW sA thick"/>
<text x="30.0" y="83.0" class="bn b" text-anchor="middle">(খ)</text>
<line x1="70" y1="78" x2="545" y2="78" class="axis arrow2"/>
<line x1="130" y1="73" x2="130" y2="83" class="axis"/>
<text x="130.0" y="101.0" class="num" text-anchor="middle">−2</text>
<line x1="175" y1="73" x2="175" y2="83" class="axis"/>
<text x="175.0" y="101.0" class="num" text-anchor="middle">−1</text>
<line x1="220" y1="73" x2="220" y2="83" class="axis"/>
<text x="220.0" y="101.0" class="num" text-anchor="middle">0</text>
<line x1="265" y1="73" x2="265" y2="83" class="axis"/>
<text x="265.0" y="101.0" class="num" text-anchor="middle">1</text>
<line x1="310" y1="73" x2="310" y2="83" class="axis"/>
<text x="310.0" y="101.0" class="num" text-anchor="middle">2</text>
<line x1="355" y1="73" x2="355" y2="83" class="axis"/>
<text x="355.0" y="101.0" class="num" text-anchor="middle">3</text>
<line x1="400" y1="73" x2="400" y2="83" class="axis"/>
<text x="400.0" y="101.0" class="num" text-anchor="middle">4</text>
<line x1="445" y1="73" x2="445" y2="83" class="axis"/>
<text x="445.0" y="101.0" class="num" text-anchor="middle">5</text>
<line x1="490" y1="73" x2="490" y2="83" class="axis"/>
<text x="490.0" y="101.0" class="num" text-anchor="middle">6</text>
<line x1="405" y1="78" x2="524" y2="78" class="sA thick"/>
<path d="M 532 78 l -11 -5.5 v 11 z" class="fillBlue sA"/>
<circle cx="400" cy="78" r="5" class="fillBlue sA thick"/>
<text x="30.0" y="135.0" class="bn b" text-anchor="middle">(গ)</text>
<line x1="70" y1="130" x2="545" y2="130" class="axis arrow2"/>
<line x1="130" y1="125" x2="130" y2="135" class="axis"/>
<text x="130.0" y="153.0" class="num" text-anchor="middle">−2</text>
<line x1="175" y1="125" x2="175" y2="135" class="axis"/>
<text x="175.0" y="153.0" class="num" text-anchor="middle">−1</text>
<line x1="220" y1="125" x2="220" y2="135" class="axis"/>
<text x="220.0" y="153.0" class="num" text-anchor="middle">0</text>
<line x1="265" y1="125" x2="265" y2="135" class="axis"/>
<text x="265.0" y="153.0" class="num" text-anchor="middle">1</text>
<line x1="310" y1="125" x2="310" y2="135" class="axis"/>
<text x="310.0" y="153.0" class="num" text-anchor="middle">2</text>
<line x1="355" y1="125" x2="355" y2="135" class="axis"/>
<text x="355.0" y="153.0" class="num" text-anchor="middle">3</text>
<line x1="400" y1="125" x2="400" y2="135" class="axis"/>
<text x="400.0" y="153.0" class="num" text-anchor="middle">4</text>
<line x1="445" y1="125" x2="445" y2="135" class="axis"/>
<text x="445.0" y="153.0" class="num" text-anchor="middle">5</text>
<line x1="490" y1="125" x2="490" y2="135" class="axis"/>
<text x="490.0" y="153.0" class="num" text-anchor="middle">6</text>
<line x1="395" y1="130" x2="92" y2="130" class="sA thick"/>
<path d="M 84 130 l 11 -5.5 v 11 z" class="fillBlue sA"/>
<circle cx="400" cy="130" r="5" class="fillBlue sA thick"/>
<text x="30.0" y="187.0" class="bn b" text-anchor="middle">(ঘ)</text>
<line x1="70" y1="182" x2="545" y2="182" class="axis arrow2"/>
<line x1="130" y1="177" x2="130" y2="187" class="axis"/>
<text x="130.0" y="205.0" class="num" text-anchor="middle">−2</text>
<line x1="175" y1="177" x2="175" y2="187" class="axis"/>
<text x="175.0" y="205.0" class="num" text-anchor="middle">−1</text>
<line x1="220" y1="177" x2="220" y2="187" class="axis"/>
<text x="220.0" y="205.0" class="num" text-anchor="middle">0</text>
<line x1="265" y1="177" x2="265" y2="187" class="axis"/>
<text x="265.0" y="205.0" class="num" text-anchor="middle">1</text>
<line x1="310" y1="177" x2="310" y2="187" class="axis"/>
<text x="310.0" y="205.0" class="num" text-anchor="middle">2</text>
<line x1="355" y1="177" x2="355" y2="187" class="axis"/>
<text x="355.0" y="205.0" class="num" text-anchor="middle">3</text>
<line x1="400" y1="177" x2="400" y2="187" class="axis"/>
<text x="400.0" y="205.0" class="num" text-anchor="middle">4</text>
<line x1="445" y1="177" x2="445" y2="187" class="axis"/>
<text x="445.0" y="205.0" class="num" text-anchor="middle">5</text>
<line x1="490" y1="177" x2="490" y2="187" class="axis"/>
<text x="490.0" y="205.0" class="num" text-anchor="middle">6</text>
<line x1="405" y1="182" x2="524" y2="182" class="sA thick"/>
<path d="M 532 182 l -11 -5.5 v 11 z" class="fillBlue sA"/>
<circle cx="400" cy="182" r="5" class="fillW sA thick"/>
</svg>
:::
:::
::: sol
প্রশ্ন ৩ থেকে পাই, সমাধান $x\leq4$।

- $\leq$ চিহ্ন আছে, তাই $4$ নিজেও সমাধান — বিন্দুটি **ভরাট** হবে। ফাঁকা বৃত্ত থাকায় (ক) ও (ঘ) বাদ।
- $4$ এর ছোট সংখ্যাগুলো সমাধান, তাই মোটা রেখা যাবে **বামে**। (খ)-তে রেখা ডানে গেছে, সেটি $x\geq4$ এর চিত্র, তাই বাদ।

::: fig চিত্র: সংখ্যারেখায় সমাধান সেট $x\leq 4$
<svg viewBox="0 0 480 98" width="440" class="anim">
<rect x="30.0" y="52" width="300.0" height="12" class="fillA nostroke s2"/>
<line x1="16" y1="58" x2="464" y2="58" class="axis arrow2"/>
<line x1="60.0" y1="53" x2="60.0" y2="63" class="axis"/>
<text x="60.0" y="82.0" class="num" text-anchor="middle">−2</text>
<line x1="105.0" y1="53" x2="105.0" y2="63" class="axis"/>
<text x="105.0" y="82.0" class="num" text-anchor="middle">−1</text>
<line x1="150.0" y1="53" x2="150.0" y2="63" class="axis"/>
<text x="150.0" y="82.0" class="num" text-anchor="middle">0</text>
<line x1="195.0" y1="53" x2="195.0" y2="63" class="axis"/>
<text x="195.0" y="82.0" class="num" text-anchor="middle">1</text>
<line x1="240.0" y1="53" x2="240.0" y2="63" class="axis"/>
<text x="240.0" y="82.0" class="num" text-anchor="middle">2</text>
<line x1="285.0" y1="53" x2="285.0" y2="63" class="axis"/>
<text x="285.0" y="82.0" class="num" text-anchor="middle">3</text>
<line x1="330.0" y1="53" x2="330.0" y2="63" class="axis"/>
<text x="330.0" y="82.0" class="num b tA" text-anchor="middle">4</text>
<line x1="375.0" y1="53" x2="375.0" y2="63" class="axis"/>
<text x="375.0" y="82.0" class="num" text-anchor="middle">5</text>
<line x1="420.0" y1="53" x2="420.0" y2="63" class="axis"/>
<text x="420.0" y="82.0" class="num" text-anchor="middle">6</text>
<line x1="325.0" y1="58" x2="38" y2="58" pathLength="1" class="draw s2 sA thick"/>
<path d="M 30 58 l 11 -5.5 v 11 z" class="fillBlue sA s3"/>
<line x1="330.0" y1="24" x2="330.0" y2="50" class="lead s1"/>
<circle cx="330.0" cy="58" r="5" class="fillBlue sA thick s1"/>
<text x="330.0" y="17.0" class="bn small tA s1" text-anchor="middle">ভরাট বিন্দু: <tspan class="num">4</tspan> সমাধানে আছে</text>
<text x="180.0" y="45.0" class="num b tA s3" text-anchor="middle"><tspan class="lbl">x</tspan> ≤ 4</text>
</svg>
:::

**উত্তর:** (গ)
:::
