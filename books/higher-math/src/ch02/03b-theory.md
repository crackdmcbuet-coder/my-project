### বহুপদীকে উৎপাদকে বিশ্লেষণ

::: example উদাহরণ ১২
$P(x)=x^3-6x^2+11x-6$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
সহগগুলো পূর্ণসংখ্যা, ধ্রুবপদ $-6$, মুখ্যসহগ $1$। তাই $r$ এর সম্ভাব্য মান $\pm1, \pm2, \pm3, \pm6$।
$$\begin{aligned}
P(1)&=1-6+11-6=0 &&\Rightarrow\ x-1 \text{ উৎপাদক}\\
P(-1)&=-1-6-11-6=-24 &&\Rightarrow\ x+1 \text{ উৎপাদক নয়}\\
P(2)&=8-24+22-6=0 &&\Rightarrow\ x-2 \text{ উৎপাদক}\\
P(-2)&=-8-24-22-6=-60 &&\Rightarrow\ x+2 \text{ উৎপাদক নয়}\\
P(3)&=27-54+33-6=0 &&\Rightarrow\ x-3 \text{ উৎপাদক}
\end{aligned}$$

$P(x)$ এর মাত্রা $3$ এবং এক মাত্রার তিনটি ভিন্ন উৎপাদক পাওয়া গেছে। এদের গুণফলের মাত্রাই $3$, তাই আর কোনো উৎপাদক থাকলে তা কেবল ধ্রুবক হতে পারে। ধরি,
$$P(x)=k(x-1)(x-2)(x-3)$$
উভয়পক্ষে $x^3$ এর সহগ তুলনা করে: বামপক্ষে $1$, ডানপক্ষে $k$। সুতরাং $k=1$।

**উত্তর:** $(x-1)(x-2)(x-3)$
:::
:::

::: fig চিত্র: $x^3-6x^2+11x-6$ এর সম্ভাব্য আটটি মান ও পরীক্ষার ফল
<svg viewBox="0 0 560 170" width="530" class="anim">
<line x1="10" y1="80" x2="550" y2="80" class="arrow2"/>
<line x1="34" y1="76" x2="34" y2="84" class="thin"/>
<line x1="75" y1="76" x2="75" y2="84" class="thin"/>
<text x="75" y="103" class="num small" text-anchor="middle">−5</text>
<line x1="116" y1="76" x2="116" y2="84" class="thin"/>
<text x="116" y="103" class="num small" text-anchor="middle">−4</text>
<line x1="157" y1="76" x2="157" y2="84" class="thin"/>
<line x1="198" y1="76" x2="198" y2="84" class="thin"/>
<line x1="239" y1="76" x2="239" y2="84" class="thin"/>
<line x1="280" y1="76" x2="280" y2="84" class="thin"/>
<text x="280" y="103" class="num small" text-anchor="middle">0</text>
<line x1="321" y1="76" x2="321" y2="84" class="thin"/>
<line x1="362" y1="76" x2="362" y2="84" class="thin"/>
<line x1="403" y1="76" x2="403" y2="84" class="thin"/>
<line x1="444" y1="76" x2="444" y2="84" class="thin"/>
<text x="444" y="103" class="num small" text-anchor="middle">4</text>
<line x1="485" y1="76" x2="485" y2="84" class="thin"/>
<text x="485" y="103" class="num small" text-anchor="middle">5</text>
<line x1="526" y1="76" x2="526" y2="84" class="thin"/>
<circle cx="34" cy="80" r="15" class="fillB sB s4"/>
<text x="34" y="85" class="num b tB s4" text-anchor="middle">−6</text>
<text x="34" y="56" class="num small  s4" text-anchor="middle">−504</text>
<circle cx="157" cy="80" r="15" class="fillB sB s3"/>
<text x="157" y="85" class="num b tB s3" text-anchor="middle">−3</text>
<text x="157" y="56" class="num small  s3" text-anchor="middle">−120</text>
<circle cx="198" cy="80" r="15" class="fillB sB s2"/>
<text x="198" y="85" class="num b tB s2" text-anchor="middle">−2</text>
<text x="198" y="56" class="num small  s2" text-anchor="middle">−60</text>
<circle cx="239" cy="80" r="15" class="fillB sB s1"/>
<text x="239" y="85" class="num b tB s1" text-anchor="middle">−1</text>
<text x="239" y="56" class="num small  s1" text-anchor="middle">−24</text>
<circle cx="321" cy="80" r="15" class="fillC sC s1"/>
<text x="321" y="85" class="num b tC s1" text-anchor="middle">1</text>
<text x="321" y="56" class="num small tC b s1" text-anchor="middle">0</text>
<circle cx="362" cy="80" r="15" class="fillC sC s2"/>
<text x="362" y="85" class="num b tC s2" text-anchor="middle">2</text>
<text x="362" y="56" class="num small tC b s2" text-anchor="middle">0</text>
<circle cx="403" cy="80" r="15" class="fillC sC s3"/>
<text x="403" y="85" class="num b tC s3" text-anchor="middle">3</text>
<text x="403" y="56" class="num small tC b s3" text-anchor="middle">0</text>
<circle cx="526" cy="80" r="15" class="fillB sB s4"/>
<text x="526" y="85" class="num b tB s4" text-anchor="middle">6</text>
<text x="526" y="56" class="num small  s4" text-anchor="middle">60</text>
<text x="280" y="26" class="bn small" text-anchor="middle">উপরে লেখা সংখ্যা = ঐ বিন্দুতে P(x) এর মান</text>
<circle cx="150" cy="142" r="7" class="fillC sC"/>
<text x="164" y="147" class="bn small">মান 0, উৎপাদক মেলে</text>
<circle cx="320" cy="142" r="7" class="fillB sB"/>
<text x="334" y="147" class="bn small">মান 0 নয়, বাদ</text>
</svg>
:::

::: fig চিত্র: $y=x^3-6x^2+11x-6$ এর লেখ যেখানে $x$-অক্ষকে ছেদ করে, সেখানেই একটি করে উৎপাদক
<svg viewBox="0 0 460 300" width="430" class="anim">
<line x1="50" y1="20" x2="50" y2="280" class="grid"/>
<line x1="150" y1="20" x2="150" y2="280" class="grid"/>
<line x1="250" y1="20" x2="250" y2="280" class="grid"/>
<line x1="350" y1="20" x2="350" y2="280" class="grid"/>
<line x1="450" y1="20" x2="450" y2="280" class="grid"/>
<line x1="20" y1="260" x2="450" y2="260" class="grid"/>
<line x1="20" y1="205" x2="450" y2="205" class="grid"/>
<line x1="20" y1="95" x2="450" y2="95" class="grid"/>
<line x1="20" y1="40" x2="450" y2="40" class="grid"/>
<line x1="15" y1="150" x2="448" y2="150" class="axis arrow s1"/>
<line x1="50" y1="288" x2="50" y2="14" class="axis arrow s1"/>
<text x="444" y="140" class="lbl s1" text-anchor="end">x</text>
<text x="62" y="20" class="lbl s1">y</text>
<text x="38" y="167" class="num s1" text-anchor="middle">0</text>
<text x="42" y="265" class="num small s1" text-anchor="end">−2</text>
<text x="42" y="210" class="num small s1" text-anchor="end">−1</text>
<text x="42" y="100" class="num small s1" text-anchor="end">1</text>
<text x="42" y="45" class="num small s1" text-anchor="end">2</text>
<path d="M 97.0 262.8 L 102.1 246.6 L 107.2 231.6 L 112.3 217.9 L 117.4 205.3 L 122.5 193.9 L 127.6 183.5 L 132.7 174.3 L 137.8 166.0 L 142.9 158.7 L 148.0 152.3 L 153.1 146.7 L 158.2 142.1 L 163.3 138.2 L 168.4 135.0 L 173.5 132.5 L 178.6 130.7 L 183.7 129.6 L 188.8 128.9 L 193.9 128.9 L 199.0 129.2 L 204.1 130.1 L 209.2 131.3 L 214.3 132.9 L 219.4 134.7 L 224.5 136.9 L 229.6 139.2 L 234.7 141.8 L 239.8 144.4 L 244.9 147.2 L 250.0 150.0 L 255.1 152.8 L 260.2 155.6 L 265.3 158.2 L 270.4 160.8 L 275.5 163.1 L 280.6 165.3 L 285.7 167.1 L 290.8 168.7 L 295.9 169.9 L 301.0 170.8 L 306.1 171.1 L 311.2 171.1 L 316.3 170.4 L 321.4 169.3 L 326.5 167.5 L 331.6 165.0 L 336.7 161.8 L 341.8 157.9 L 346.9 153.3 L 352.0 147.7 L 357.1 141.3 L 362.2 134.0 L 367.3 125.7 L 372.4 116.5 L 377.5 106.1 L 382.6 94.7 L 387.7 82.1 L 392.8 68.4 L 397.9 53.4 L 403.0 37.2" pathLength="1" class="draw s2 sA thick"/>
<text x="375" y="60" class="lbl tA s2" text-anchor="end">y = P(x)</text>
<circle cx="150" cy="150" r="4.5" class="fillB sB s3"/>
<text x="164" y="170" class="num b tB s3" text-anchor="middle">1</text>
<text x="150" y="232" class="lbl tB s3" text-anchor="middle">x − <tspan class="num" font-style="normal">1</tspan></text>
<line x1="150" y1="216" x2="150" y2="178" class="dash sB s3"/>
<circle cx="250" cy="150" r="4.5" class="fillB sB s4"/>
<text x="264" y="170" class="num b tB s4" text-anchor="middle">2</text>
<text x="250" y="232" class="lbl tB s4" text-anchor="middle">x − <tspan class="num" font-style="normal">2</tspan></text>
<line x1="250" y1="216" x2="250" y2="178" class="dash sB s4"/>
<circle cx="350" cy="150" r="4.5" class="fillB sB s5"/>
<text x="364" y="170" class="num b tB s5" text-anchor="middle">3</text>
<text x="350" y="232" class="lbl tB s5" text-anchor="middle">x − <tspan class="num" font-style="normal">3</tspan></text>
<line x1="350" y1="216" x2="350" y2="178" class="dash sB s5"/>
</svg>
:::

::: warn $k$ ভুলে যেও না
$2x^3-12x^2+22x-12$ ও $x=1,2,3$ তে শূন্য হয়, কিন্তু এর উৎপাদকে বিশ্লেষণ $2(x-1)(x-2)(x-3)$। শূন্য হওয়ার মানগুলো জানলেই যথেষ্ট নয়; মুখ্যসহগ মিলিয়ে $k$ ঠিক করতে হয়।
:::

#### একটি উৎপাদক পেলেই বাকি পথ সহজ

সব মান পরীক্ষা করার দরকার নেই। একটি উৎপাদক $x-r$ পেলে $P(x)=(x-r)Q(x)$ লেখা যায়, যেখানে $Q(x)$ এর মাত্রা $P(x)$ এর চেয়ে $1$ কম। তিন মাত্রার বেলায় $Q(x)$ দ্বিঘাত, যা বিশ্লেষণযোগ্য হলে মধ্যপদ ভেঙেই ভাঙা যায়। কিছু দ্বিঘাত রাশি অবশ্য আর ভাঙে না, যেমন $x^2-x+1$।

::: steps বহুপদীকে উৎপাদকে ভাঙার ধাপ
1. **তালিকা করো:** ধ্রুবপদের উৎপাদক $r$ এবং মুখ্যসহগের উৎপাদক $s$ লেখো।
2. **মান বসাও:** $P(\pm1)$ দিয়ে শুরু করো। পূর্ণসংখ্যায় না মিললে $\dfrac rs$ আকারের মান বসাও, যতক্ষণ না $0$ পাও।
3. **উৎপাদক লেখো:** $P(r)=0$ হলে $x-r$; $P\left(\dfrac rs\right)=0$ হলে $sx-r$।
4. **$Q(x)$ বের করো:** পদ ভেঙে সাজিয়ে অথবা সরাসরি ভাগ করে $P(x)$ কে উৎপাদক $\times\ Q(x)$ আকারে লেখো।
5. **এগিয়ে যাও:** $Q(x)$ দ্বিঘাত হলে মধ্যপদ ভাঙো; মাত্রা আরও বেশি হলে $Q(x)$ নিয়ে আবার প্রথম ধাপ থেকে শুরু করো।
:::

::: tip পদ ভেঙে সাজানোর কৌশল
$x^3-6x^2+11x-6$ এর উৎপাদক $x-1$ জানা আছে। প্রতিবার এমন পদ লেখো যেন $(x-1)$ বেরিয়ে আসে:

- $x^3$ এর সঙ্গী দরকার $-x^2$; মোট $-6x^2$ বানাতে বাকি থাকে $-5x^2$।
- $-5x^2$ এর সঙ্গী দরকার $+5x$; মোট $11x$ বানাতে বাকি থাকে $6x$।
- $6x$ এর সঙ্গী $-6$, যা ধ্রুবপদের সাথে ঠিক মিলে যায়।

$$\begin{aligned}
&x^3-x^2-5x^2+5x+6x-6\\
&=x^2(x-1)-5x(x-1)+6(x-1)\\
&=(x-1)(x^2-5x+6)\\
&=(x-1)(x-2)(x-3)
\end{aligned}$$
শেষ পদটি না মিললে বুঝবে, উৎপাদক ভুল অথবা হিসাবে ভুল আছে।
:::

::: example অতিরিক্ত উদাহরণ: একই উৎপাদক দুইবার
$x^3-3x^2+4$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol
ধরি $P(x)=x^3-3x^2+4$। ধ্রুবপদ $4$ এর উৎপাদক $\pm1,\pm2,\pm4$।
$$P(1)=1-3+4=2\neq0,\qquad P(-1)=-1-3+4=0$$
তাই $x+1$ একটি উৎপাদক।
$$\begin{aligned}
x^3-3x^2+4&=x^3+x^2-4x^2-4x+4x+4\\
&=x^2(x+1)-4x(x+1)+4(x+1)\\
&=(x+1)(x^2-4x+4)\\
&=(x+1)(x-2)^2
\end{aligned}$$
**উত্তর:** $(x+1)(x-2)^2$

এখানে তালিকার ছয়টি মানের মধ্যে শুধু $-1$ ও $2$ তে $P(x)=0$ হয়, অথচ মাত্রা $3$। কারণ $x-2$ উৎপাদকটি দুইবার আছে। তাই শুধু মান বসিয়ে থেমে না গিয়ে $Q(x)$ বের করাই নিরাপদ।
:::
:::

::: example উদাহরণ ১৩
উৎপাদকে বিশ্লেষণ করো: $18x^3+15x^2-x-2$

::: sol
ধরি, $P(x)=18x^3+15x^2-x-2$।

ধ্রুবপদ $-2$ এর উৎপাদকের সেট, $F_1=\{1,-1,2,-2\}$

মুখ্যসহগ $18$ এর উৎপাদকের সেট,
$$F_2=\{1,-1,2,-2,3,-3,6,-6,9,-9,18,-18\}$$

এখন $a=\dfrac rs$ (যেখানে $r\in F_1$, $s\in F_2$) আকারের মান বসাই।
$$\begin{aligned}
P(1)&=18+15-1-2=30\neq0\\
P(-1)&=-18+15+1-2=-4\neq0\\
P\left(-\tfrac12\right)&=18\left(-\tfrac18\right)+15\left(\tfrac14\right)+\tfrac12-2\\
&=-\tfrac94+\tfrac{15}4+\tfrac12-2=\tfrac32+\tfrac12-2=0
\end{aligned}$$
তাই $x+\dfrac12=\dfrac12(2x+1)$ একটি উৎপাদক, অর্থাৎ $2x+1$ ও $P(x)$ এর উৎপাদক।

এবার $2x+1$ বের করার মতো করে পদ ভাঙি:
$$\begin{aligned}
18x^3+15x^2-x-2&=18x^3+9x^2+6x^2+3x-4x-2\\
&=9x^2(2x+1)+3x(2x+1)-2(2x+1)\\
&=(2x+1)(9x^2+3x-2)
\end{aligned}$$
দ্বিঘাত অংশটির মধ্যপদ ভেঙে,
$$\begin{aligned}
9x^2+3x-2&=9x^2+6x-3x-2\\
&=3x(3x+2)-1(3x+2)\\
&=(3x+2)(3x-1)
\end{aligned}$$
**উত্তর:** $(2x+1)(3x+2)(3x-1)$
:::
:::

::: tip কোন ভগ্নাংশ আগে বসাবে?
$P(x)$ এর মান দুই জায়গায় বিপরীত চিহ্নের হলে মাঝখানে কোথাও তা $0$ হয়। উদাহরণ ১৩-এ $P(0)=-2$ কিন্তু $P(1)=30$, তাই $0$ ও $1$ এর মাঝে অন্তত একটি এমন মান আছেই (এখানে সেটি $\dfrac13$)। তাই তালিকার যে ভগ্নাংশগুলো ঐ ফাঁকে পড়ে, সেগুলো আগে বসাও। তবে মানটি অমূলদও হতে পারে, আর ফাঁকের বাইরেও অন্য মান থাকতে পারে।
:::

### দুই চলকের দ্বিঘাত রাশির উৎপাদক

::: concept দুটি ছায়া দেখে আসল জিনিস চেনা
ধরো রাশিটি $(ax+by+c)(px+qy+r)$। এতে $y=0$ বসালে থাকে $(ax+c)(px+r)$, আর $x=0$ বসালে থাকে $(by+c)(qy+r)$। অর্থাৎ $y$ ছাড়া অংশ এবং $x$ ছাড়া অংশ আলাদাভাবে ভাঙলে দুটি উৎপাদকেরই দুই রকম "ছায়া" পাওয়া যায়। দুই ছায়াতে **ধ্রুবক $c$ ও $r$ একই**; এই মিলটি ধরেই জোড়া লাগাতে হয়।
:::

::: steps দুই চলকের দ্বিঘাত রাশি ভাঙার ধাপ
1. **$y$ বাদ দাও:** শুধু $x$ যুক্ত পদ ও ধ্রুবক নিয়ে উৎপাদকে ভাঙো।
2. **$x$ বাদ দাও:** শুধু $y$ যুক্ত পদ ও ধ্রুবক নিয়ে উৎপাদকে ভাঙো।
3. **ধ্রুবক মেলাও:** দুই জায়গায় ধ্রুবক দুটি একই হতে হবে; দরকারে ধ্রুবক গুণক এক উৎপাদক থেকে অন্যটিতে সরাও।
4. **জোড়া লাগাও:** একই ধ্রুবকওয়ালা $x$ পদ ও $y$ পদ এক বন্ধনীতে লেখো।
5. **$xy$ যাচাই করো:** আড়াআড়ি গুণ করে $xy$ এর সহগ মিলিয়ে দেখো।
:::

::: example উদাহরণ ১৪
$-3x^2-2xy+8y^2+11x-8y-6$ কে উৎপাদকে বিশ্লেষণ করো।

::: sol

<div style="break-after:avoid">

**শুধু $x$ ও ধ্রুবক:**

</div>

$$\begin{aligned}
-3x^2+11x-6&=-3x^2+9x+2x-6\\
&=-3x(x-3)+2(x-3)\\
&=(-3x+2)(x-3)\qquad\cdots(1)
\end{aligned}$$

<div style="break-after:avoid">

**শুধু $y$ ও ধ্রুবক:**

</div>

$$\begin{aligned}
8y^2-8y-6&=8y^2-12y+4y-6\\
&=4y(2y-3)+2(2y-3)\\
&=(4y+2)(2y-3)\qquad\cdots(2)
\end{aligned}$$

$(1)$ ও $(2)$ উভয় জায়গায় ধ্রুবক দুটি $+2$ ও $-3$। তাই $+2$ যুক্ত $-3x$ ও $4y$ এক বন্ধনীতে, $-3$ যুক্ত $x$ ও $2y$ অন্য বন্ধনীতে বসবে:
$$(-3x+4y+2)(x+2y-3)$$

**যাচাই:** গুণফলে $xy$ এর সহগ $=(-3)\cdot2+4\cdot1=-6+4=-2$, যা প্রদত্ত রাশির সাথে মেলে। বাকি পদগুলো $(1)$ ও $(2)$ থেকেই মিলে গেছে।

**উত্তর:** $(-3x+4y+2)(x+2y-3)$

দুই উৎপাদকেরই চিহ্ন বদলে $(3x-4y-2)(-x-2y+3)$ লিখলেও একই উত্তর, কারণ $(-1)(-1)=1$। তখন $xy$ এর সহগ $3\cdot(-2)+(-4)(-1)=-2$।
:::
:::

::: fig চিত্র: উদাহরণ ১৪-এর উৎপাদক জোড়া লাগানো ও $xy$ এর সহগ যাচাই (প্রতি সারি একটি উৎপাদক)
<svg viewBox="0 0 520 250" width="480" class="anim">
<text x="110" y="30" class="bn small" text-anchor="middle">x এর পদ</text>
<text x="250" y="30" class="bn small" text-anchor="middle">y এর পদ</text>
<text x="390" y="30" class="bn small" text-anchor="middle">ধ্রুবক</text>
<rect x="65" y="45" width="90" height="40" rx="6" class="fillA sA s1"/>
<text x="110" y="71" class="lbl big tA s1" text-anchor="middle">−<tspan class="num" font-style="normal">3</tspan>x</text>
<rect x="65" y="135" width="90" height="40" rx="6" class="fillA sA s1"/>
<text x="110" y="161" class="lbl big tA s1" text-anchor="middle">+x</text>
<rect x="345" y="45" width="90" height="40" rx="6" class="fillD sD s1"/>
<text x="390" y="71" class="num big tD s1" text-anchor="middle">+2</text>
<rect x="345" y="135" width="90" height="40" rx="6" class="fillD sD s1"/>
<text x="390" y="161" class="num big tD s1" text-anchor="middle">−3</text>
<rect x="205" y="45" width="90" height="40" rx="6" class="fillC sC s2"/>
<text x="250" y="71" class="lbl big tC s2" text-anchor="middle">+<tspan class="num" font-style="normal">4</tspan>y</text>
<rect x="205" y="135" width="90" height="40" rx="6" class="fillC sC s2"/>
<text x="250" y="161" class="lbl big tC s2" text-anchor="middle">+<tspan class="num" font-style="normal">2</tspan>y</text>
<line x1="155" y1="85" x2="205" y2="135" class="hl thick s3"/>
<line x1="155" y1="135" x2="205" y2="85" class="hl thick s3"/>
<text x="260" y="212" class="bn tB s3" text-anchor="middle">আড়াআড়ি গুণ: (−3)(2) + (4)(1) = −2</text>
<text x="260" y="237" class="bn s4" text-anchor="middle">এটিই xy এর সহগ, তাই জোড়া ঠিক আছে</text>
</svg>
:::

::: warn $xy$ এর যাচাই বাদ দিও না
$x$ অংশ ও $y$ অংশ আলাদাভাবে ভাঙা গেলেও পুরো রাশিটি ভাঙা নাও যেতে পারে। যেমন উদাহরণ ১৪-এ $-2xy$ এর জায়গায় $+5xy$ থাকলে $(1)$ ও $(2)$ একই থাকত, কিন্তু উৎপাদক দুটির গুণফল আর মিলত না। $xy$ এর সহগ মিললে তবেই উত্তর লেখো; না মিললে ধ্রুবক গুণক সরিয়ে অন্যভাবে জোড়া লাগিয়ে দেখো।
:::
