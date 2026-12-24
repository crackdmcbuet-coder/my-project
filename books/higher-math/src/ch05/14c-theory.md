### মিশ্র সৃজনশীল উদাহরণ

এই উদাহরণে পুরো অধ্যায়ের তিনটি কৌশল একসাথে লাগে: সমান মূল, নিশ্চায়ক ও মূলচিহ্নযুক্ত সমীকরণ।

::: example উদাহরণ ৩৭
$x^2+4x=m$

(ক) $m=-4$ হলে $x$ এর মান নির্ণয় করো।

(খ) $m=5$ হলে সমীকরণটির নিশ্চায়ক নির্ণয় করো এবং মূলের প্রকৃতি ব্যাখ্যা করো।

(গ) $\sqrt{m-4}+\sqrt{m-10}=6$ হলে $x$ এর মান নির্ণয় করো।

::: sol
**(ক)** $m=-4$ বসিয়ে পাই,
$$\begin{aligned}
x^2+4x&=-4 \\
x^2+4x+4&=0 \\
(x+2)^2&=0
\end{aligned}$$
$\therefore x+2=0$ অথবা $x+2=0$

**উত্তর:** $x=-2,\ -2$

**(খ)** $m=5$ বসিয়ে পাই, $x^2+4x-5=0$।

এখানে $a=1,\ b=4,\ c=-5$।
$$\begin{aligned}
\text{নিশ্চায়ক} &= b^2-4ac \\
&=4^2-4\cdot1\cdot(-5) \\
&=16+20 \\
&=36=6^2
\end{aligned}$$
নিশ্চায়ক ধনাত্মক, তাই মূল দুটি বাস্তব ও অসমান। আবার নিশ্চায়ক পূর্ণবর্গ এবং সহগগুলো মূলদ, তাই মূল দুটি মূলদ।

**যাচাই:** $x^2+4x-5=(x+5)(x-1)$; মূল $-5$ ও $1$, দুটিই বাস্তব, অসমান ও মূলদ।

**উত্তর:** নিশ্চায়ক $36$; মূলদ্বয় বাস্তব, অসমান ও মূলদ।

**(গ)** আগে $m$ বের করি। একটি বর্গমূল ডানপক্ষে নিয়ে বর্গ করি:
$$\begin{aligned}
\sqrt{m-4}&=6-\sqrt{m-10} \\
m-4&=36-12\sqrt{m-10}+(m-10) \\
12\sqrt{m-10}&=36-10+4 \\
12\sqrt{m-10}&=30 \\
2\sqrt{m-10}&=5 \\
4(m-10)&=25 \qquad [\text{আবার বর্গ করে}] \\
4m&=65
\end{aligned}$$
$\therefore m=\dfrac{65}{4}$

**শুদ্ধি পরীক্ষা:** $\sqrt{\dfrac{65}{4}-4}+\sqrt{\dfrac{65}{4}-10}=\sqrt{\dfrac{49}{4}}+\sqrt{\dfrac{25}{4}}=\dfrac72+\dfrac52=6$। তাই $m$ এর মানটি গ্রহণযোগ্য।

এখন $x^2+4x=m$ থেকে $4(x^2+4x)=4m=65$, অর্থাৎ
$$\begin{aligned}
4x^2+16x-65&=0 \\
4x^2+26x-10x-65&=0 \\
2x(2x+13)-5(2x+13)&=0 \\
(2x+13)(2x-5)&=0
\end{aligned}$$
$\therefore 2x+13=0$ অথবা $2x-5=0$, অর্থাৎ $x=-\dfrac{13}{2}$ অথবা $x=\dfrac52$

**যাচাই:** $x=\dfrac52$ হলে $x^2+4x=\dfrac{25}{4}+10=\dfrac{65}{4}$; $x=-\dfrac{13}{2}$ হলে $\dfrac{169}{4}-26=\dfrac{65}{4}$। দুটিই $m$ এর সমান।

**উত্তর:** $x=-\dfrac{13}{2},\ \dfrac52$
:::
:::

তিনটি অংশকে এক ছবিতেও দেখা যায়। $y=x^2+4x$ এর লেখ একটিই; $m$ বদলালে শুধু অনুভূমিক রেখা $y=m$ ওঠানামা করে। রেখাটি লেখকে যেখানে ছোঁয়, সেখানকার ভুজই মূল।

::: fig চিত্র: $y=x^2+4x$ এর লেখ ও $y=m$ রেখা; উদাহরণ ৩৭ এর তিনটি অংশ (ছকের এক ঘর $x$-অক্ষে $1$ একক, $y$-অক্ষে $5$ একক)
<svg viewBox="0 0 476 364" width="430" class="anim">
<line x1="26" y1="338" x2="26" y2="26" class="grid"/>
<line x1="52" y1="338" x2="52" y2="26" class="grid"/>
<line x1="78" y1="338" x2="78" y2="26" class="grid"/>
<line x1="104" y1="338" x2="104" y2="26" class="grid"/>
<line x1="130" y1="338" x2="130" y2="26" class="grid"/>
<line x1="156" y1="338" x2="156" y2="26" class="grid"/>
<line x1="182" y1="338" x2="182" y2="26" class="grid"/>
<line x1="208" y1="338" x2="208" y2="26" class="grid"/>
<line x1="234" y1="338" x2="234" y2="26" class="grid"/>
<line x1="260" y1="338" x2="260" y2="26" class="grid"/>
<line x1="286" y1="338" x2="286" y2="26" class="grid"/>
<line x1="312" y1="338" x2="312" y2="26" class="grid"/>
<line x1="338" y1="338" x2="338" y2="26" class="grid"/>
<line x1="364" y1="338" x2="364" y2="26" class="grid"/>
<line x1="390" y1="338" x2="390" y2="26" class="grid"/>
<line x1="26" y1="326" x2="390" y2="326" class="grid"/>
<line x1="26" y1="266" x2="390" y2="266" class="grid"/>
<line x1="26" y1="206" x2="390" y2="206" class="grid"/>
<line x1="26" y1="146" x2="390" y2="146" class="grid"/>
<line x1="26" y1="86" x2="390" y2="86" class="grid"/>
<line x1="26" y1="26" x2="390" y2="26" class="grid"/>
<line x1="26" y1="266" x2="404" y2="266" class="axis arrow s1"/><line x1="260" y1="338" x2="260" y2="12" class="axis arrow s1"/>
<text x="404" y="284" class="lbl s1" text-anchor="middle">X</text><text x="246" y="22" class="lbl s1" text-anchor="middle">Y</text><text x="270" y="281" class="lbl s1" text-anchor="middle">O</text>
<path d="M83.2 37.5 Q208.0 590.5 332.8 37.5" pathLength="1" class="draw aux thick s2"/>
<line x1="26" y1="314" x2="390" y2="314" pathLength="1" class="draw hl s3"/><text x="396" y="318" class="num b tB s3">m = −4</text>
<circle cx="208" cy="314" r="3.5" class="dot s3"/><text x="208" y="331" class="num s3" text-anchor="middle">x = −2</text>
<line x1="26" y1="206" x2="390" y2="206" pathLength="1" class="draw hl s4"/><text x="396" y="210" class="num b tB s4">m = 5</text>
<circle cx="130" cy="206" r="3.5" class="dot s4"/><text x="120" y="200" class="num s4" text-anchor="end">−5</text>
<circle cx="286" cy="206" r="3.5" class="dot s4"/><text x="298" y="200" class="num s4" text-anchor="start">1</text>
<line x1="26" y1="71.0" x2="390" y2="71.0" pathLength="1" class="draw hl s5"/><text x="396" y="75.0" class="num b tB s5">m = 65/4</text>
<circle cx="91.0" cy="71.0" r="3.5" class="dot s5"/><text x="81.0" y="65.0" class="num s5" text-anchor="end">−13/2</text>
<circle cx="325.0" cy="71.0" r="3.5" class="dot s5"/><text x="335.0" y="65.0" class="num s5" text-anchor="start">5/2</text>
</svg>
:::

::: warn (গ) অংশে যে ভুল হয়
$\left(6-\sqrt{m-10}\right)^2$ এ মাঝের পদ $-12\sqrt{m-10}$ বাদ দিয়ো না। আর প্রশ্নে $x$ চাওয়া হয়েছে; $m=\dfrac{65}{4}$ পেয়েই থেমে যেয়ো না।
:::
