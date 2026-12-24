## অনুশীলনী ১১.৪

::: tip এই অনুশীলনীতে যা যা লাগবে
- **ঢাল:** $A(x_1,y_1)$ ও $B(x_2,y_2)$ বিন্দুগামী রেখার ঢাল $m=\dfrac{y_2-y_1}{x_2-x_1}$, যেখানে $x_1\neq x_2$।
- **বিন্দু ও ঢাল জানা থাকলে:** $y-y_1=m(x-x_1)$
- **দুটি বিন্দু জানা থাকলে:** $\dfrac{y-y_1}{x-x_1}=\dfrac{y_1-y_2}{x_1-x_2}$
- **ঢাল ও $y$ ছেদক জানা থাকলে:** $y=mx+c$, যেখানে $m$ = ঢাল, $c$ = $y$ ছেদক।
- **অক্ষের সাথে ছেদবিন্দু:** $x$ অক্ষে $y=0$ এবং $y$ অক্ষে $x=0$ বসাও।
- **দুই রেখার ছেদবিন্দু:** সমীকরণ দুটির সমাধান $(x,y)$-ই ছেদবিন্দুর স্থানাঙ্ক।
- **বিশেষ রেখা:** $x=a$ রেখা $y$ অক্ষের সমান্তরাল, $y=b$ রেখা $x$ অক্ষের সমান্তরাল।
:::

::: q ১
$\sqrt{s(s-a)(s-b)(s-c)}$ এ $s$ দ্বারা বুঝায়

(ক) ত্রিভুজের ক্ষেত্রফল  (খ) বৃত্তের ক্ষেত্রফল

(গ) ত্রিভুজের অর্ধ পরিসীমা&emsp;&emsp;(ঘ) বৃত্তের অর্ধ পরিধি
:::
::: sol
$a$, $b$, $c$ ত্রিভুজের তিন বাহুর দৈর্ঘ্য হলে পুরো রাশিটি $\sqrt{s(s-a)(s-b)(s-c)}$ হলো ত্রিভুজের ক্ষেত্রফল, আর এর ভেতরের

$$s=\frac{a+b+c}{2}$$

অর্থাৎ $s$ হলো পরিসীমা $(a+b+c)$ এর অর্ধেক।

**উত্তর:** (গ) ত্রিভুজের অর্ধ পরিসীমা
:::

::: q ২
::: fig চিত্র: $AB$ রেখা
<svg viewBox="0 0 280 60" width="260">
<line x1="40" y1="20" x2="230" y2="20"/>
<circle cx="40" cy="20" r="3" class="dot"/><circle cx="230" cy="20" r="3" class="dot"/>
<text x="46" y="44" class="num" text-anchor="middle">A(1, 1)</text>
<text x="230" y="44" class="num" text-anchor="middle">B(3, −3)</text>
</svg>
:::

$AB$ রেখার ঢাল

(ক) $2$  (খ) $-2$  (গ) $0$  (ঘ) $6$
:::
::: sol
$A(1,1)$ ও $B(3,-3)$ হলে

$$m=\frac{y_2-y_1}{x_2-x_1}=\frac{-3-1}{3-1}=\frac{-4}{2}=-2$$

প্রশ্নের চিত্রে রেখাংশটি আনুভূমিক দেখালেও সেটি কেবল নকশা; ঢাল নির্ণয় করতে হবে স্থানাঙ্ক থেকে। আসল অবস্থান নিচের চিত্রে দেখো।

::: fig চিত্র: ডানে $2$ একক গেলে রেখাটি $4$ একক নিচে নামে, তাই ঢাল $\dfrac{-4}{2}=-2$
<svg viewBox="0 0 246 242" width="270" class="anim">
<path d="M32 26V208M58 26V208M84 26V208M110 26V208M136 26V208M162 26V208M188 26V208M214 26V208M32 208H214M32 182H214M32 156H214M32 130H214M32 104H214M32 78H214M32 52H214M32 26H214" class="grid"/>
<line x1="24" y1="104" x2="222" y2="104" class="axis arrow2"/>
<line x1="84" y1="216" x2="84" y2="18" class="axis arrow2"/>
<text x="226" y="108" class="lbl">X</text><text x="21" y="108" class="lbl" text-anchor="end">X′</text><text x="84" y="14" class="lbl" text-anchor="middle">Y</text><text x="84" y="230" class="lbl" text-anchor="middle">Y′</text>
<text x="79" y="118" class="lbl small" text-anchor="end">O</text>
<text x="32" y="118" class="num small" text-anchor="middle">−2</text><text x="58" y="118" class="num small" text-anchor="middle">−1</text><text x="110" y="118" class="num small" text-anchor="middle">1</text><text x="136" y="118" class="num small" text-anchor="middle">2</text><text x="188" y="118" class="num small" text-anchor="middle">4</text><text x="214" y="118" class="num small" text-anchor="middle">5</text><text x="78" y="212" class="num small" text-anchor="end">−4</text><text x="78" y="186" class="num small" text-anchor="end">−3</text><text x="78" y="160" class="num small" text-anchor="end">−2</text><text x="78" y="134" class="num small" text-anchor="end">−1</text><text x="78" y="82" class="num small" text-anchor="end">1</text><text x="78" y="56" class="num small" text-anchor="end">2</text>
<line x1="84" y1="26" x2="175" y2="208" pathLength="1" class="draw thick hl s4"/>
<line x1="110" y1="78" x2="162" y2="78" class="aux dash s2"/>
<line x1="162" y1="78" x2="162" y2="182" class="aux dash s3"/>
<circle cx="110" cy="78" r="3" class="dot s1"/>
<text x="118" y="70" class="num b s1" text-anchor="start">A(1, 1)</text>
<circle cx="162" cy="182" r="3" class="dot s1"/>
<text x="171" y="184" class="num b s1" text-anchor="start">B(3, −3)</text>
<text x="138.6" y="89.7" class="num tA s2" text-anchor="middle">2</text>
<text x="168.5" y="146.9" class="num tA s3" text-anchor="start">−4</text>
</svg>
:::

**উত্তর:** (খ) $-2$
:::

::: q ৩
::: fig চিত্র: সমকোণী ত্রিভুজ $ABC$
<svg viewBox="0 0 230 170" width="230">
<polygon points="45,30 45,132 181,132" class="fillA"/>
<path d="M45 118h14v14" class="thin"/>
<text x="43" y="20" class="lbl" text-anchor="middle">A</text>
<text x="34" y="150" class="lbl" text-anchor="middle">B</text>
<text x="192" y="150" class="lbl" text-anchor="middle">C</text>
<text x="34" y="86" class="num" text-anchor="end">3</text>
<text x="122" y="74" class="num">5</text>
</svg>
:::

ত্রিভুজটির ক্ষেত্রফল

(ক) $12$ বর্গ একক  (খ) $15$ বর্গ একক  (গ) $6$ বর্গ একক  (ঘ) $60$ বর্গ একক
:::
::: sol
$\angle B=90^\circ$, তাই $AC=5$ অতিভুজ এবং $AB=3$। পিথাগোরাসের উপপাদ্য অনুসারে

$$BC=\sqrt{AC^2-AB^2}=\sqrt{5^2-3^2}=\sqrt{16}=4$$

$$\therefore \text{ক্ষেত্রফল}=\frac12\times BC\times AB=\frac12\times4\times3=6 \text{ বর্গ একক}$$

**যাচাই:** অর্ধ পরিসীমা $s=\dfrac{3+4+5}{2}=6$, তাই ক্ষেত্রফল $=\sqrt{6(6-3)(6-4)(6-5)}=\sqrt{36}=6$।

**উত্তর:** (গ) $6$ বর্গ একক
:::

::: q ৪
$y=\dfrac{x}{2}+2$ এবং $5x-10y+20=0$ সমীকরণদ্বয়

(ক) দুটি ভিন্ন রেখা নির্দেশ করে  (খ) একই রেখা নির্দেশ করে

(গ) রেখাদ্বয় সমান্তরাল&emsp;&emsp;(ঘ) রেখাদ্বয় পরস্পরচ্ছেদী
:::
::: sol
দ্বিতীয় সমীকরণটিকে $y=mx+c$ আকারে সাজাই:

$$\begin{aligned}
5x-10y+20 &= 0 \\
10y &= 5x+20 \\[4pt]
y &= \frac{5x}{10}+\frac{20}{10} \\[8pt]
y &= \frac{x}{2}+2
\end{aligned}$$

এটি হুবহু প্রথম সমীকরণ। দুটিরই ঢাল $\dfrac12$ এবং $y$ ছেদক $2$, অতএব সমীকরণ দুটি একই রেখার।

**উত্তর:** (খ) একই রেখা নির্দেশ করে
:::

::: warn সমান্তরাল, না একই রেখা?
ঢাল সমান দেখেই “সমান্তরাল” বেছে নিও না; $y$ ছেদকও মেলাও। ঢাল সমান কিন্তু ছেদক আলাদা হলে রেখা দুটি ভিন্ন ও সমান্তরাল। ঢাল ও ছেদক দুটোই সমান হলে রেখা একটিই।
:::

::: q ৫
$y=x-3$ এবং $y=-x+3$ এর ছেদবিন্দু

(ক) $(0,0)$  (খ) $(0,3)$  (গ) $(3,0)$  (ঘ) $(-3,3)$
:::
::: sol
ছেদবিন্দুটি দুই রেখার উপরেই থাকে, তাই সেখানে $y$ এর মান সমান:

$$\begin{aligned}
x-3 &= -x+3 \\
2x &= 6 \\
x &= 3
\end{aligned}$$

$x=3$ বসিয়ে $y=3-3=0$। অতএব ছেদবিন্দু $(3,0)$।

::: fig চিত্র: রেখা দুটি $x$ অক্ষের উপর $(3,0)$ বিন্দুতে মিলেছে
<svg viewBox="0 0 246 268" width="270" class="anim">
<path d="M32 26V234M58 26V234M84 26V234M110 26V234M136 26V234M162 26V234M188 26V234M214 26V234M32 234H214M32 208H214M32 182H214M32 156H214M32 130H214M32 104H214M32 78H214M32 52H214M32 26H214" class="grid"/>
<line x1="24" y1="130" x2="222" y2="130" class="axis arrow2"/>
<line x1="58" y1="242" x2="58" y2="18" class="axis arrow2"/>
<text x="226" y="134" class="lbl">X</text><text x="21" y="134" class="lbl" text-anchor="end">X′</text><text x="58" y="14" class="lbl" text-anchor="middle">Y</text><text x="58" y="256" class="lbl" text-anchor="middle">Y′</text>
<text x="53" y="144" class="lbl small" text-anchor="end">O</text>
<text x="32" y="144" class="num small" text-anchor="middle">−1</text><text x="84" y="144" class="num small" text-anchor="middle">1</text><text x="110" y="144" class="num small" text-anchor="middle">2</text><text x="162" y="144" class="num small" text-anchor="middle">4</text><text x="188" y="144" class="num small" text-anchor="middle">5</text><text x="214" y="144" class="num small" text-anchor="middle">6</text><text x="52" y="238" class="num small" text-anchor="end">−4</text><text x="52" y="186" class="num small" text-anchor="end">−2</text><text x="52" y="160" class="num small" text-anchor="end">−1</text><text x="52" y="108" class="num small" text-anchor="end">1</text><text x="52" y="82" class="num small" text-anchor="end">2</text><text x="52" y="30" class="num small" text-anchor="end">4</text>
<line x1="32" y1="234" x2="214" y2="52" pathLength="1" class="draw thick sA s1"/>
<line x1="32" y1="26" x2="214" y2="208" pathLength="1" class="draw thick sB s2"/>
<text x="167.2" y="65" class="num tA s1" text-anchor="end">y = x − 3</text>
<text x="167.2" y="202.8" class="num tB s2" text-anchor="end">y = −x + 3</text>
<circle cx="136" cy="130" r="3" class="dot s3"/>
<text x="136" y="102" class="num b s3" text-anchor="middle">(3, 0)</text>
</svg>
:::

**উত্তর:** (গ) $(3,0)$
:::

::: q ৬
$x=1$, $y=1$ রেখাদ্বয় যে বিন্দুতে ছেদ করে তার স্থানাঙ্ক

(ক) $(0,1)$  (খ) $(1,0)$  (গ) $(0,0)$  (ঘ) $(1,1)$
:::
::: sol
$x=1$ রেখার প্রতিটি বিন্দুর ভুজ $1$, আর $y=1$ রেখার প্রতিটি বিন্দুর কোটি $1$। ছেদবিন্দু দুই রেখাতেই আছে, তাই তার ভুজ $1$ এবং কোটিও $1$। (পরের প্রশ্নের চিত্রে $B$ বিন্দুটি দেখো।)

**উত্তর:** (ঘ) $(1,1)$
:::

::: q ৭
$x=1$, $y=1$ রেখাদ্বয় অক্ষদ্বয়ের সাথে যে ক্ষেত্রটি তৈরি করে তার ক্ষেত্রফল

(ক) $\dfrac12$ বর্গ একক  (খ) $1$ বর্গ একক  (গ) $2$ বর্গ একক  (ঘ) $4$ বর্গ একক
:::
::: sol
::: fig চিত্র: $x=1$, $y=1$ ও অক্ষদ্বয়ে ঘেরা বর্গক্ষেত্র $OABC$
<svg viewBox="0 0 256 252" width="270" class="anim">
<path d="M32 26V218M80 26V218M128 26V218M176 26V218M224 26V218M32 218H224M32 170H224M32 122H224M32 74H224M32 26H224" class="grid"/>
<polygon points="80,170 128,170 128,122 80,122" class="fillB s3"/>
<line x1="24" y1="170" x2="232" y2="170" class="axis arrow2"/>
<line x1="80" y1="226" x2="80" y2="18" class="axis arrow2"/>
<text x="236" y="174" class="lbl">X</text><text x="21" y="174" class="lbl" text-anchor="end">X′</text><text x="80" y="14" class="lbl" text-anchor="middle">Y</text><text x="80" y="240" class="lbl" text-anchor="middle">Y′</text>
<text x="75" y="184" class="lbl small" text-anchor="end">O</text>
<line x1="128" y1="218" x2="128" y2="26" pathLength="1" class="draw thick sA s1"/>
<line x1="32" y1="122" x2="224" y2="122" pathLength="1" class="draw thick sC s2"/>
<text x="133.8" y="50" class="num tA s1" text-anchor="start">x = 1</text>
<text x="180.8" y="114.8" class="num tC s2" text-anchor="start">y = 1</text>
<circle cx="128" cy="170" r="3" class="dot s3"/>
<text x="136" y="187" class="num b s3" text-anchor="start">A(1, 0)</text>
<circle cx="128" cy="122" r="3" class="dot s3"/>
<text x="136" y="140" class="num b s3" text-anchor="start">B(1, 1)</text>
<circle cx="80" cy="122" r="3" class="dot s3"/>
<text x="72" y="114" class="num b s3" text-anchor="end">C(0, 1)</text>
<text x="104" y="149.8" class="num b s4" text-anchor="middle">1</text>
</svg>
:::

$x=1$ রেখা $x$ অক্ষকে $A(1,0)$ বিন্দুতে, $y=1$ রেখা $y$ অক্ষকে $C(0,1)$ বিন্দুতে এবং রেখা দুটি পরস্পরকে $B(1,1)$ বিন্দুতে ছেদ করে।

$OABC$ ক্ষেত্রের প্রতিটি বাহু $1$ একক এবং প্রতিটি কোণ সমকোণ, অর্থাৎ এটি একটি বর্গক্ষেত্র।

$$\therefore \text{ক্ষেত্রফল}=1^2=1 \text{ বর্গ একক}$$

**উত্তর:** (খ) $1$ বর্গ একক
:::
