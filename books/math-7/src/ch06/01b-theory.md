### ভগ্নাংশের লঘুকরণ

::: concept লঘুকরণ মানে সবচেয়ে ছোট করে লেখা
$\dfrac{50}{100}$ আর $\dfrac12$ একই পরিমাণ, কিন্তু $\dfrac12$ বলা অনেক সহজ। লব ও হর দুটোকেই $50$ দিয়ে ভাগ করে আমরা ছোট রূপটি পাই। বীজগণিতীয় ভগ্নাংশেও তা-ই করি: যে উৎপাদক লব ও হর **দুটোতেই** আছে, তা দিয়ে দুটোকেই ভাগ করি।
:::

::: formula লঘুকরণ ও লঘিষ্ঠ আকার
- **লঘুকরণ:** লব ও হরকে তাদের সাধারণ গুণনীয়ক (উৎপাদক) দিয়ে ভাগ করে ভগ্নাংশটিকে লঘিষ্ঠ আকারে আনা।
- **লঘিষ্ঠ আকার:** যখন লব ও হরের মধ্যে $1$ ছাড়া আর কোনো সাধারণ উৎপাদক থাকে না।
- লব ও হরকে তাদের **গ.সা.গু.** দিয়ে ভাগ করলে এক ধাপেই লঘিষ্ঠ আকার পাওয়া যায়।
:::

::: steps লঘুকরণের ধাপ
1. **উৎপাদকে ভাঙো:** লব ও হর আলাদা আলাদা করে গুণফল আকারে লেখো।
2. **মিল খোঁজো:** কোন উৎপাদক উপরে ও নিচে দুই জায়গাতেই আছে, দেখো।
3. **ভাগ করো:** মিলে যাওয়া উৎপাদক দিয়ে লব ও হর দুটোকেই ভাগ করো (কেটে দাও)।
4. **যাচাই করো:** আর কোনো সাধারণ উৎপাদক না থাকলে এটাই লঘিষ্ঠ আকার।
:::

#### এক পদের লব ও হর

::: example উদাহরণ ১
$\dfrac{4a^2bc}{6ab^2c}$ কে লঘুকরণ করো।

::: sol
লব ও হরকে মৌলিক উৎপাদকে ভেঙে লিখি, তারপর সাধারণ উৎপাদকগুলো কেটে দিই:
$$\begin{aligned}
\frac{4a^2bc}{6ab^2c} &= \frac{2\times2\times a\times a\times b\times c}{2\times3\times a\times b\times b\times c} \\[4pt]
&= \frac{\cancel2\times2\times\cancel a\times a\times\cancel b\times\cancel c}{\cancel2\times3\times\cancel a\times\cancel b\times b\times\cancel c} \\[4pt]
&= \frac{2a}{3b}
\end{aligned}$$
**উত্তর:** $\dfrac{2a}{3b}$
:::
:::

::: fig চিত্র: উপরে-নিচে মিলে যাওয়া উৎপাদক জোড়ায় জোড়ায় কেটে যায়, বাকি থাকে $\dfrac{2a}{3b}$
<svg viewBox="0 0 480 170" width="440" class="anim">
<rect x="24" y="24" width="40" height="40" rx="6" class="fillA sA"/>
<text x="44" y="50" class="num b" text-anchor="middle">2</text>
<line x1="29" y1="59" x2="59" y2="29" pathLength="1" class="draw hl thick s1"/>
<rect x="24" y="100" width="40" height="40" rx="6" class="fillA sA"/>
<text x="44" y="126" class="num b" text-anchor="middle">2</text>
<line x1="29" y1="135" x2="59" y2="105" pathLength="1" class="draw hl thick s1"/>
<rect x="74" y="24" width="40" height="40" rx="6" class="fillA sA"/>
<text x="94" y="50" class="lbl b" text-anchor="middle">a</text>
<line x1="79" y1="59" x2="109" y2="29" pathLength="1" class="draw hl thick s2"/>
<rect x="74" y="100" width="40" height="40" rx="6" class="fillA sA"/>
<text x="94" y="126" class="lbl b" text-anchor="middle">a</text>
<line x1="79" y1="135" x2="109" y2="105" pathLength="1" class="draw hl thick s2"/>
<rect x="124" y="24" width="40" height="40" rx="6" class="fillA sA"/>
<text x="144" y="50" class="lbl b" text-anchor="middle">b</text>
<line x1="129" y1="59" x2="159" y2="29" pathLength="1" class="draw hl thick s3"/>
<rect x="124" y="100" width="40" height="40" rx="6" class="fillA sA"/>
<text x="144" y="126" class="lbl b" text-anchor="middle">b</text>
<line x1="129" y1="135" x2="159" y2="105" pathLength="1" class="draw hl thick s3"/>
<rect x="174" y="24" width="40" height="40" rx="6" class="fillA sA"/>
<text x="194" y="50" class="lbl b" text-anchor="middle">c</text>
<line x1="179" y1="59" x2="209" y2="29" pathLength="1" class="draw hl thick s4"/>
<rect x="174" y="100" width="40" height="40" rx="6" class="fillA sA"/>
<text x="194" y="126" class="lbl b" text-anchor="middle">c</text>
<line x1="179" y1="135" x2="209" y2="105" pathLength="1" class="draw hl thick s4"/>
<rect x="224" y="24" width="40" height="40" rx="6" class="fillB sB"/>
<text x="244" y="50" class="num b" text-anchor="middle">2</text>
<rect x="224" y="100" width="40" height="40" rx="6" class="fillB sB"/>
<text x="244" y="126" class="num b" text-anchor="middle">3</text>
<rect x="274" y="24" width="40" height="40" rx="6" class="fillB sB"/>
<text x="294" y="50" class="lbl b" text-anchor="middle">a</text>
<rect x="274" y="100" width="40" height="40" rx="6" class="fillB sB"/>
<text x="294" y="126" class="lbl b" text-anchor="middle">b</text>
<line x1="18" y1="82" x2="320" y2="82" class="thick"/>
<text x="350" y="88" class="num big b s5" text-anchor="middle">=</text>
<text x="410" y="70" class="num big b tB s5" text-anchor="middle">2<tspan class="lbl big b tB">a</tspan></text>
<line x1="386" y1="82" x2="434" y2="82" class="thick s5"/>
<text x="410" y="108" class="num big b tB s5" text-anchor="middle">3<tspan class="lbl big b tB">b</tspan></text>
</svg>
:::

::: example উদাহরণ ১ — বিকল্প পদ্ধতি (গ.সা.গু. দিয়ে)
একই ভগ্নাংশ $\dfrac{4a^2bc}{6ab^2c}$ এক ধাপে লঘুকরণ করো।

::: sol
লব $4a^2bc$ ও হর $6ab^2c$ এর গ.সা.গু. বের করি:

| অংশ | লবে | হরে | গ.সা.গু.-তে |
|---|---|---|---|
| সংখ্যা | $4$ | $6$ | $2$ |
| $a$ | $a^2$ | $a$ | $a$ |
| $b$ | $b$ | $b^2$ | $b$ |
| $c$ | $c$ | $c$ | $c$ |

অর্থাৎ গ.সা.গু. $=2abc$। এখন,
$$\frac{4a^2bc}{6ab^2c}=\frac{2abc\times2a}{2abc\times3b}=\frac{2a}{3b}$$
**উত্তর:** $\dfrac{2a}{3b}$
:::
:::

::: tip ঘাত দেখে দ্রুত কাটা
একই অক্ষরের ঘাত উপরে ও নিচে তুলনা করো। যেদিকে ঘাত বেশি, অক্ষরটি সেদিকেই থাকবে; ঘাত হবে দুই ঘাতের বিয়োগফল। যেমন $\dfrac{x^5}{x^2}=x^{5-2}=x^3$, আর $\dfrac{x^2}{x^5}=\dfrac1{x^{5-2}}=\dfrac1{x^3}$। ঘাত সমান হলে অক্ষরটি পুরো কেটে যায়।
:::

::: task খালি ঘর পূরণ (পাঠ্যবই পৃষ্ঠা ৯১)
লঘুকরণ করে খালি ঘর পূরণ করো: $\dfrac9{12}$, $\dfrac{2^3}{2^4}$, $\dfrac{a^2b}{ab^2}$, $\dfrac{x^3}{x^2}$, $\dfrac{3x}{6xy}$, $\dfrac{2mn}{4m^2}$। (প্রথম ও চতুর্থটি বইয়ে করে দেখানো আছে।)

::: sol
| ভগ্নাংশ | উৎপাদকে ভেঙে | লঘিষ্ঠ আকার |
|---|---|---|
| $\dfrac9{12}$ | $\dfrac{3\times3}{2\times2\times3}$ | $\dfrac34$ |
| $\dfrac{2^3}{2^4}$ | $\dfrac{2\times2\times2}{2\times2\times2\times2}$ | $\dfrac12$ |
| $\dfrac{a^2b}{ab^2}$ | $\dfrac{a\times a\times b}{a\times b\times b}$ | $\dfrac ab$ |
| $\dfrac{x^3}{x^2}$ | $\dfrac{x\times x\times x}{x\times x}$ | $x$ |
| $\dfrac{3x}{6xy}$ | $\dfrac{3\times x}{2\times3\times x\times y}$ | $\dfrac1{2y}$ |
| $\dfrac{2mn}{4m^2}$ | $\dfrac{2\times m\times n}{2\times2\times m\times m}$ | $\dfrac n{2m}$ |

লক্ষ করো, $\dfrac{2^3}{2^4}$ ও $\dfrac{3x}{6xy}$ এ লবের সব উৎপাদক কেটে গেছে। তখন লবে $0$ নয়, **$1$** থাকে।
:::
:::

#### একাধিক পদের লব ও হর

লব বা হরে $+$ বা $-$ থাকলে আগে তাকে **গুণফল** বানাতে হবে। কোন পথে ভাঙবে, তা নিচের কার্ড দেখে ঠিক করো। এগুলো তুমি আগের অধ্যায়ে শিখেছ।

::: cards উৎপাদকে ভাঙার চার পথ
- **সাধারণ উৎপাদক**
  $x^2+2x=x(x+2)$
- **বর্গের অন্তর**
  $x^2-y^2$ $={(x+y)(x-y)}$
- **পূর্ণবর্গ**
  $x^2+2xy+y^2$ $={(x+y)^2}$
- **মধ্যপদ বিশ্লেষণ**
  $x^2+5x+6$ $={(x+2)(x+3)}$
:::

::: example নিজে দেখো: সাধারণ উৎপাদক বের করে
$\dfrac{3x+6}{x^2+2x}$ কে লঘিষ্ঠ আকারে লেখো।

::: sol
লব: $3x+6=3(x+2)$; হর: $x^2+2x=x(x+2)$। দুটোতেই $(x+2)$ আছে।
$$\begin{aligned}
\frac{3x+6}{x^2+2x} &= \frac{3(x+2)}{x(x+2)} \\
&= \frac3x
\end{aligned}$$
**যাচাই:** $x=1$ হলে মূল ভগ্নাংশ $\dfrac{3+6}{1+2}=\dfrac93=3$ এবং উত্তর $\dfrac31=3$; মিলেছে।

**উত্তর:** $\dfrac3x$
:::
:::

::: example উদাহরণ ২
$\dfrac{2a^2+3ab}{4a^2-9b^2}$ কে লঘিষ্ঠ আকারে পরিণত করো।

::: sol
**লব:** দুই পদেই $a$ আছে, তাই $2a^2+3ab=a(2a+3b)$।

**হর:** $4a^2-9b^2=(2a)^2-(3b)^2$ হলো দুটি বর্গের অন্তর। সূত্র $x^2-y^2=(x+y)(x-y)$ এ $x=2a$, $y=3b$ বসালে পাই $(2a+3b)(2a-3b)$।
$$\begin{aligned}
\frac{2a^2+3ab}{4a^2-9b^2} &= \frac{a(2a+3b)}{(2a)^2-(3b)^2} \\[4pt]
&= \frac{a(2a+3b)}{(2a+3b)(2a-3b)} \\[4pt]
&= \frac a{2a-3b}
\end{aligned}$$
শেষ ধাপে লব ও হরকে সাধারণ উৎপাদক $(2a+3b)$ দিয়ে ভাগ করা হয়েছে।

**উত্তর:** $\dfrac a{2a-3b}$
:::
:::

::: example উদাহরণ ৩
লঘুকরণ করো: $\dfrac{x^2+5x+6}{x^2+3x+2}$

::: sol
এখানে লব ও হর দুটোরই মধ্যপদ ভাঙতে হবে।

**লব** $x^2+5x+6$: এমন দুটি সংখ্যা চাই, যাদের গুণফল $6$ ও যোগফল $5$। সংখ্যা দুটি $2$ ও $3$।
$$\begin{aligned}
x^2+5x+6 &= x^2+2x+3x+6 \\
&= x(x+2)+3(x+2) \\
&= (x+2)(x+3)
\end{aligned}$$

**হর** $x^2+3x+2$: গুণফল $2$ ও যোগফল $3$ — সংখ্যা দুটি $1$ ও $2$।
$$\begin{aligned}
x^2+3x+2 &= x^2+x+2x+2 \\
&= x(x+1)+2(x+1) \\
&= (x+1)(x+2)
\end{aligned}$$

এখন সাধারণ উৎপাদক $(x+2)$ দিয়ে লব ও হরকে ভাগ করি:
$$\frac{x^2+5x+6}{x^2+3x+2}=\frac{(x+2)(x+3)}{(x+1)(x+2)}=\frac{x+3}{x+1}$$

**যাচাই:** $x=1$ হলে মূল ভগ্নাংশ $\dfrac{1+5+6}{1+3+2}=\dfrac{12}6=2$ এবং উত্তর $\dfrac{1+3}{1+1}=2$; মিলেছে।

**উত্তর:** $\dfrac{x+3}{x+1}$
:::
:::

::: example নিজে দেখো: পূর্ণবর্গ ও বর্গের অন্তর একসাথে
$\dfrac{x^2+6x+9}{x^2-9}$ কে লঘিষ্ঠ আকারে লেখো।

::: sol
লব: $x^2+6x+9=x^2+2\cdot x\cdot3+3^2=(x+3)^2=(x+3)(x+3)$

হর: $x^2-9=x^2-3^2=(x+3)(x-3)$
$$\begin{aligned}
\frac{x^2+6x+9}{x^2-9} &= \frac{(x+3)(x+3)}{(x+3)(x-3)} \\
&= \frac{x+3}{x-3}
\end{aligned}$$
**উত্তর:** $\dfrac{x+3}{x-3}$
:::
:::

### সবচেয়ে বড় ভুল: পদ কেটে দেওয়া

::: warn উৎপাদক কাটা যায়, পদ কাটা যায় না
**উৎপাদক** গুণ ($\times$) দিয়ে যুক্ত থাকে, **পদ** যুক্ত থাকে $+$ বা $-$ দিয়ে। $\dfrac{x+3}{x+1}$ এ $x$ একটি পদ, উৎপাদক নয়; তাই $x$ কেটে $\dfrac31$ লেখা ভুল।

সংখ্যা বসালেই ধরা পড়ে: $x=1$ হলে $\dfrac{x+3}{x+1}=\dfrac42=2$, কিন্তু ভুল উত্তরটি দেয় $3$।
:::

::: compare কোনটি কাটা যাবে?
| ভগ্নাংশ | কাটা যাবে? | কারণ ও ফল |
|---|---|---|
| $\dfrac{3x}{5x}$ | হ্যাঁ | $x$ উৎপাদক; ফল $\dfrac35$ |
| $\dfrac{x+3}{x+5}$ | না | $x$ শুধু একটি পদ; এটিই লঘিষ্ঠ আকার |
| $\dfrac{2(a+b)}{7(a+b)}$ | হ্যাঁ | পুরো $(a+b)$ উৎপাদক; ফল $\dfrac27$ |
| $\dfrac{2a+b}{2a}$ | না | লবে $2a$ একটি পদ মাত্র |
| $\dfrac{2a+2b}{2a}$ | আগে ভাঙো | $\dfrac{2(a+b)}{2a}=\dfrac{a+b}a$ |
:::

::: tip উত্তর যাচাইয়ের সহজ উপায়
অক্ষরের জায়গায় একটি ছোট সংখ্যা (যেমন $1$ বা $2$) মূল ভগ্নাংশে ও উত্তরে বসাও। দুটি মান না মিললে কোথাও ভুল আছে। মিললেও আরেকটি সংখ্যা বসিয়ে নিশ্চিত হও। হর $0$ হয়, এমন সংখ্যা নিও না।
:::
