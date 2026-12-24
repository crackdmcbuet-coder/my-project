### ভগ্নাংশের লগারিদম: $\ln\dfrac{a+x}{a-x}$

::: concept ভগ্নাংশ কখন ধনাত্মক?
লগারিদম শুধু ধনাত্মক সংখ্যা নেয়। আর ভগ্নাংশ ধনাত্মক হয় যখন লব ও হরের **চিহ্ন একই**: $\dfrac{6}{2}=3$ এবং $\dfrac{-6}{-2}=3$, কিন্তু $\dfrac{-6}{2}=-3$। তাই দুটি ক্ষেত্র দেখতে হয় — দুটিই ধনাত্মক, অথবা দুটিই ঋণাত্মক।
:::

::: tree $\dfrac{a+x}{a-x}>0$ সমাধানের ছক ($a>0$)
- **চিহ্ন একই হতে হবে**
  - **(i) দুটিই ধনাত্মক** — $a+x>0$ এবং $a-x>0$
    - **মিল আছে** — $-a<x<a$
  - **(ii) দুটিই ঋণাত্মক** — $a+x<0$ এবং $a-x<0$
    - **মিল নেই** — $x<-a$ এবং $x>a$ একসাথে অসম্ভব
:::

::: example উদাহরণ ৩১
$y=f(x)=\ln\dfrac{a+x}{a-x}$, যেখানে $a>0$ এবং $a$ পূর্ণসংখ্যা। ফাংশনটির ডোমেন ও রেঞ্জ নির্ণয় করো।

::: sol
**ডোমেন:** লগারিদম কেবল ধনাত্মক সংখ্যার জন্য সংজ্ঞায়িত, তাই $\dfrac{a+x}{a-x}>0$ হতে হবে।

**ক্ষেত্র (i):** $a+x>0$ এবং $a-x>0$
$$\begin{aligned}
&\Rightarrow x>-a \ \text{ এবং }\ x<a \\
&\Rightarrow x\in(-a,\infty)\cap(-\infty,a)=(-a,a)
\end{aligned}$$

**ক্ষেত্র (ii):** $a+x<0$ এবং $a-x<0$
$$\begin{aligned}
&\Rightarrow x<-a \ \text{ এবং }\ x>a \\
&\Rightarrow x\in(-\infty,-a)\cap(a,\infty)=\varnothing
\end{aligned}$$

::: fig চিত্র: ক্ষেত্র (i)-এ দুই শর্তের সাধারণ অংশ $(-a,a)$; ক্ষেত্র (ii)-এ কোনো সাধারণ অংশ নেই
<svg viewBox="0 0 480 265" width="440" class="anim">
<text x="20" y="14" class="bn" text-anchor="start">(i)  a + x &gt; 0  ও  a − x &gt; 0</text>
<line x1="20" y1="90" x2="460" y2="90" class="axis arrow2"/>
<line x1="170" y1="90" x2="170" y2="68" class="thin s1"/>
<line x1="170" y1="68" x2="445" y2="68" class="arrow aux s1"/>
<text x="440" y="60" class="num tA s1" text-anchor="end">x &gt; −a</text>
<line x1="310" y1="90" x2="310" y2="46" class="thin s2"/>
<line x1="310" y1="46" x2="35" y2="46" class="arrow hl s2"/>
<text x="100" y="37" class="num tB s2" text-anchor="middle">x &lt; a</text>
<line x1="170" y1="90" x2="310" y2="90" class="thick hl s3"/>
<circle cx="170" cy="90" r="4" class="fillW s3"/>
<circle cx="310" cy="90" r="4" class="fillW s3"/>
<text x="170" y="112" class="num" text-anchor="middle">−a</text>
<text x="310" y="112" class="num" text-anchor="middle">a</text>
<text x="240" y="112" class="bn tB small s3" text-anchor="middle">মিল আছে</text>
<text x="20" y="172" class="bn s4" text-anchor="start">(ii)  a + x &lt; 0  ও  a − x &lt; 0</text>
<line x1="20" y1="230" x2="460" y2="230" class="axis arrow2 s4"/>
<line x1="170" y1="230" x2="170" y2="208" class="thin s5"/>
<line x1="170" y1="208" x2="35" y2="208" class="arrow aux s5"/>
<text x="100" y="200" class="num tA s5" text-anchor="middle">x &lt; −a</text>
<line x1="310" y1="230" x2="310" y2="208" class="thin s6"/>
<line x1="310" y1="208" x2="445" y2="208" class="arrow hl s6"/>
<text x="380" y="200" class="num tB s6" text-anchor="middle">x &gt; a</text>
<circle cx="170" cy="230" r="4" class="fillW s5"/>
<circle cx="310" cy="230" r="4" class="fillW s6"/>
<text x="170" y="252" class="num s4" text-anchor="middle">−a</text>
<text x="310" y="252" class="num s4" text-anchor="middle">a</text>
<text x="240" y="252" class="bn small s6" text-anchor="middle">মিল নেই</text>
</svg>
:::

যেকোনো একটি ক্ষেত্র খাটলেই চলে, তাই দুই ফলের সংযোগ নিই:
$$D_f=(-a,a)\cup\varnothing=(-a,a)$$

**রেঞ্জ:** $x$ কে $y$ দিয়ে প্রকাশ করি।
$$\begin{aligned}
y=\ln\frac{a+x}{a-x} &\Rightarrow e^y=\frac{a+x}{a-x} \\
&\Rightarrow a+x=ae^y-xe^y \\
&\Rightarrow x+xe^y=ae^y-a \\
&\Rightarrow x(1+e^y)=a(e^y-1) \\
&\Rightarrow x=\frac{a(e^y-1)}{e^y+1}
\end{aligned}$$
$e^y>0$ বলে হর $e^y+1$ কখনো শূন্য নয়। তাই $y$ এর প্রতিটি বাস্তব মানের জন্য $x$ এর একটি বাস্তব মান আছে।

সেই $x$ ডোমেনে পড়ে কি না, মিলিয়ে নিই:
$$a+x=\frac{2ae^y}{e^y+1}>0, \qquad a-x=\frac{2a}{e^y+1}>0$$
অর্থাৎ $-a<x<a$, ঠিক ডোমেনের ভেতরে। $\therefore R_f=\mathbb{R}$

**উত্তর:** $D_f=(-a,a)$, $R_f=\mathbb{R}$
:::
:::

$a=2$ নিয়ে লেখচিত্রটি দেখলে ফলটি চোখে ধরা পড়ে। বাঁ-ডানে বক্ররেখা $x=-2$ ও $x=2$ এর মাঝে আটকে থাকে, কিন্তু উপরে-নিচে তার কোনো সীমা নেই।

::: fig চিত্র: $y=\ln\dfrac{2+x}{2-x}$; ডোমেন $(-2,2)$, রেঞ্জ $\mathbb{R}$
<svg viewBox="0 0 316 316" width="310" class="anim">
<line x1="30" y1="286" x2="30" y2="30" class="grid"/>
<line x1="62" y1="286" x2="62" y2="30" class="grid"/>
<line x1="94" y1="286" x2="94" y2="30" class="grid"/>
<line x1="126" y1="286" x2="126" y2="30" class="grid"/>
<line x1="158" y1="286" x2="158" y2="30" class="grid"/>
<line x1="190" y1="286" x2="190" y2="30" class="grid"/>
<line x1="222" y1="286" x2="222" y2="30" class="grid"/>
<line x1="254" y1="286" x2="254" y2="30" class="grid"/>
<line x1="286" y1="286" x2="286" y2="30" class="grid"/>
<line x1="30" y1="286" x2="286" y2="286" class="grid"/>
<line x1="30" y1="254" x2="286" y2="254" class="grid"/>
<line x1="30" y1="222" x2="286" y2="222" class="grid"/>
<line x1="30" y1="190" x2="286" y2="190" class="grid"/>
<line x1="30" y1="158" x2="286" y2="158" class="grid"/>
<line x1="30" y1="126" x2="286" y2="126" class="grid"/>
<line x1="30" y1="94" x2="286" y2="94" class="grid"/>
<line x1="30" y1="62" x2="286" y2="62" class="grid"/>
<line x1="30" y1="30" x2="286" y2="30" class="grid"/>
<line x1="20" y1="158" x2="296" y2="158" class="axis arrow2"/>
<line x1="158" y1="296" x2="158" y2="20" class="axis arrow2"/>
<text x="306" y="163" class="lbl" text-anchor="middle">X</text>
<text x="10" y="163" class="lbl" text-anchor="middle">X′</text>
<text x="172" y="20" class="lbl" text-anchor="middle">Y</text>
<text x="172" y="302" class="lbl" text-anchor="middle">Y′</text>
<text x="62" y="174" class="num small" text-anchor="middle">−3</text>
<text x="126" y="174" class="num small" text-anchor="middle">−1</text>
<text x="190" y="174" class="num small" text-anchor="middle">1</text>
<text x="254" y="174" class="num small" text-anchor="middle">3</text>
<text x="169" y="173" class="lbl" text-anchor="middle">O</text>
<text x="231" y="174" class="num small" text-anchor="middle">2</text>
<text x="83" y="174" class="num small" text-anchor="middle">−2</text>
<text x="165" y="258" class="num small" text-anchor="start">−3</text>
<text x="165" y="226" class="num small" text-anchor="start">−2</text>
<text x="165" y="194" class="num small" text-anchor="start">−1</text>
<text x="151" y="130" class="num small" text-anchor="end">1</text>
<text x="151" y="98" class="num small" text-anchor="end">2</text>
<text x="151" y="66" class="num small" text-anchor="end">3</text>
<line x1="94" y1="286" x2="94" y2="30" class="dash hl s1"/>
<line x1="222" y1="286" x2="222" y2="30" class="dash hl s1"/>
<text x="86" y="66" class="num tB s1" text-anchor="end">x = −2</text>
<text x="230" y="258" class="num tB s1" text-anchor="start">x = 2</text>
<circle cx="126" cy="193.156" r="3" class="dot s2"/>
<circle cx="158" cy="158" r="3" class="dot s2"/>
<circle cx="190" cy="122.844" r="3" class="dot s2"/>
<path d="M 96.5 282.8 L 96.8 279.7 L 97.1 276.6 L 97.4 273.4 L 97.7 270.3 L 98.1 267.2 L 98.5 264.1 L 98.9 261.0 L 99.4 257.8 L 99.9 254.7 L 100.5 251.6 L 101.1 248.5 L 101.8 245.4 L 102.6 242.2 L 103.4 239.1 L 104.3 236.0 L 105.2 232.9 L 106.3 229.8 L 107.4 226.6 L 108.6 223.5 L 109.9 220.4 L 111.4 217.3 L 112.9 214.2 L 114.5 211.0 L 116.2 207.9 L 118.1 204.8 L 120.0 201.7 L 122.1 198.6 L 124.3 195.4 L 126.6 192.3 L 129.1 189.2 L 131.6 186.1 L 134.2 183.0 L 137.0 179.8 L 139.8 176.7 L 142.7 173.6 L 145.7 170.5 L 148.7 167.4 L 151.8 164.2 L 154.9 161.1 L 158.0 158.0 L 161.1 154.9 L 164.2 151.8 L 167.3 148.6 L 170.3 145.5 L 173.3 142.4 L 176.2 139.3 L 179.0 136.2 L 181.8 133.0 L 184.4 129.9 L 186.9 126.8 L 189.4 123.7 L 191.7 120.6 L 193.9 117.4 L 196.0 114.3 L 197.9 111.2 L 199.8 108.1 L 201.5 105.0 L 203.1 101.8 L 204.6 98.7 L 206.1 95.6 L 207.4 92.5 L 208.6 89.4 L 209.7 86.2 L 210.8 83.1 L 211.7 80.0 L 212.6 76.9 L 213.4 73.8 L 214.2 70.6 L 214.9 67.5 L 215.5 64.4 L 216.1 61.3 L 216.6 58.2 L 217.1 55.0 L 217.5 51.9 L 217.9 48.8 L 218.3 45.7 L 218.6 42.6 L 218.9 39.4 L 219.2 36.3 L 219.5 33.2" pathLength="1" class="draw s3 aux thick"/>
</svg>
:::

::: tip ডোমেন মেলানোর দ্রুত উপায়
$(a-x)^2$ ধনাত্মক ($x\neq a$)। $\dfrac{a+x}{a-x}>0$ এর দুই পাশে এটি গুণ করলে পাই $(a+x)(a-x)>0$, অর্থাৎ $x^2<a^2$, অর্থাৎ $-a<x<a$। দুই ক্ষেত্রের কাজ এক লাইনে মিলে যায়।
:::

::: warn দুই পাশে $(a-x)$ দিয়ে সরাসরি গুণ নয়
$\dfrac{a+x}{a-x}>0$ থেকে সরাসরি $a+x>0$ লিখলে ডোমেন ভুল করে $x>-a$ আসে। $a-x$ ঋণাত্মক হলে অসমতার চিহ্ন উল্টে যায় — সেটি এখানে বাদ পড়েছে। পরীক্ষা: $a=2,\ x=3$ বসালে $\dfrac{5}{-1}=-5$, যার লগ নেই।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২১৫)
নিচের ফাংশনগুলোর ডোমেন ও রেঞ্জ নির্ণয় করো।

(ক) $y=\ln\dfrac{2+x}{2-x}$  (খ) $y=\ln\dfrac{3+x}{3-x}$  (গ) $y=\ln\dfrac{4+x}{4-x}$  (ঘ) $y=\ln\dfrac{5+x}{5-x}$

::: sol
**(ক)** $y=\ln\dfrac{2+x}{2-x}$

**ডোমেন:** $\dfrac{2+x}{2-x}>0$ হতে হবে।

- (i) $2+x>0$ এবং $2-x>0$ হলে $x>-2$ এবং $x<2$; অর্থাৎ $x\in(-2,\infty)\cap(-\infty,2)=(-2,2)$।
- (ii) $2+x<0$ এবং $2-x<0$ হলে $x<-2$ এবং $x>2$; একসাথে অসম্ভব, অর্থাৎ $\varnothing$।

$\therefore D_f=(-2,2)\cup\varnothing=(-2,2)$

**রেঞ্জ:**
$$\begin{aligned}
e^y=\frac{2+x}{2-x} &\Rightarrow 2+x=2e^y-xe^y \\
&\Rightarrow x(1+e^y)=2(e^y-1) \\
&\Rightarrow x=\frac{2(e^y-1)}{e^y+1}
\end{aligned}$$
$e^y+1>0$, তাই $y$ এর প্রতিটি বাস্তব মানের জন্য $x$ বাস্তব। আবার $2+x=\dfrac{4e^y}{e^y+1}>0$ ও $2-x=\dfrac{4}{e^y+1}>0$, তাই $x$ ডোমেনের ভেতরেই থাকে। $\therefore R_f=\mathbb{R}$

**উত্তর:** $D_f=(-2,2)$, $R_f=\mathbb{R}$

**(খ)** $y=\ln\dfrac{3+x}{3-x}$

**ডোমেন:** $\dfrac{3+x}{3-x}>0$ হতে হবে।

- (i) $3+x>0$ এবং $3-x>0$ হলে $x>-3$ এবং $x<3$; অর্থাৎ $x\in(-3,\infty)\cap(-\infty,3)=(-3,3)$।
- (ii) $3+x<0$ এবং $3-x<0$ হলে $x<-3$ এবং $x>3$; একসাথে অসম্ভব, অর্থাৎ $\varnothing$।

$\therefore D_f=(-3,3)\cup\varnothing=(-3,3)$

**রেঞ্জ:**
$$\begin{aligned}
e^y=\frac{3+x}{3-x} &\Rightarrow 3+x=3e^y-xe^y \\
&\Rightarrow x(1+e^y)=3(e^y-1) \\
&\Rightarrow x=\frac{3(e^y-1)}{e^y+1}
\end{aligned}$$
$e^y+1>0$, তাই $y$ এর প্রতিটি বাস্তব মানের জন্য $x$ বাস্তব। আবার $3+x=\dfrac{6e^y}{e^y+1}>0$ ও $3-x=\dfrac{6}{e^y+1}>0$, তাই $x$ ডোমেনের ভেতরেই থাকে। $\therefore R_f=\mathbb{R}$

**উত্তর:** $D_f=(-3,3)$, $R_f=\mathbb{R}$

**(গ)** $y=\ln\dfrac{4+x}{4-x}$

**ডোমেন:** $\dfrac{4+x}{4-x}>0$ হতে হবে।

- (i) $4+x>0$ এবং $4-x>0$ হলে $x>-4$ এবং $x<4$; অর্থাৎ $x\in(-4,\infty)\cap(-\infty,4)=(-4,4)$।
- (ii) $4+x<0$ এবং $4-x<0$ হলে $x<-4$ এবং $x>4$; একসাথে অসম্ভব, অর্থাৎ $\varnothing$।

$\therefore D_f=(-4,4)\cup\varnothing=(-4,4)$

**রেঞ্জ:**
$$\begin{aligned}
e^y=\frac{4+x}{4-x} &\Rightarrow 4+x=4e^y-xe^y \\
&\Rightarrow x(1+e^y)=4(e^y-1) \\
&\Rightarrow x=\frac{4(e^y-1)}{e^y+1}
\end{aligned}$$
$e^y+1>0$, তাই $y$ এর প্রতিটি বাস্তব মানের জন্য $x$ বাস্তব। আবার $4+x=\dfrac{8e^y}{e^y+1}>0$ ও $4-x=\dfrac{8}{e^y+1}>0$, তাই $x$ ডোমেনের ভেতরেই থাকে। $\therefore R_f=\mathbb{R}$

**উত্তর:** $D_f=(-4,4)$, $R_f=\mathbb{R}$

**(ঘ)** $y=\ln\dfrac{5+x}{5-x}$

**ডোমেন:** $\dfrac{5+x}{5-x}>0$ হতে হবে।

- (i) $5+x>0$ এবং $5-x>0$ হলে $x>-5$ এবং $x<5$; অর্থাৎ $x\in(-5,\infty)\cap(-\infty,5)=(-5,5)$।
- (ii) $5+x<0$ এবং $5-x<0$ হলে $x<-5$ এবং $x>5$; একসাথে অসম্ভব, অর্থাৎ $\varnothing$।

$\therefore D_f=(-5,5)\cup\varnothing=(-5,5)$

**রেঞ্জ:**
$$\begin{aligned}
e^y=\frac{5+x}{5-x} &\Rightarrow 5+x=5e^y-xe^y \\
&\Rightarrow x(1+e^y)=5(e^y-1) \\
&\Rightarrow x=\frac{5(e^y-1)}{e^y+1}
\end{aligned}$$
$e^y+1>0$, তাই $y$ এর প্রতিটি বাস্তব মানের জন্য $x$ বাস্তব। আবার $5+x=\dfrac{10e^y}{e^y+1}>0$ ও $5-x=\dfrac{10}{e^y+1}>0$, তাই $x$ ডোমেনের ভেতরেই থাকে। $\therefore R_f=\mathbb{R}$

**উত্তর:** $D_f=(-5,5)$, $R_f=\mathbb{R}$

::: fig চিত্র: চারটি ডোমেন পাশাপাশি; প্রান্তবিন্দু কোনোটিতেই নেই
<svg viewBox="0 0 500 185" width="440" class="anim">
<text x="20" y="35" class="bn b" text-anchor="middle">ক</text>
<line x1="60" y1="30" x2="480" y2="30" class="axis arrow2"/>
<line x1="202" y1="30" x2="338" y2="30" class="thick hl s1"/>
<circle cx="202" cy="30" r="4" class="fillW s1"/>
<circle cx="338" cy="30" r="4" class="fillW s1"/>
<line x1="270" y1="26" x2="270" y2="34" class="thin"/>
<text x="270" y="49" class="num small" text-anchor="middle">0</text>
<text x="202" y="49" class="num small s1" text-anchor="middle">−2</text>
<text x="338" y="49" class="num small s1" text-anchor="middle">2</text>
<text x="20" y="77" class="bn b" text-anchor="middle">খ</text>
<line x1="60" y1="72" x2="480" y2="72" class="axis arrow2"/>
<line x1="168" y1="72" x2="372" y2="72" class="thick hl s2"/>
<circle cx="168" cy="72" r="4" class="fillW s2"/>
<circle cx="372" cy="72" r="4" class="fillW s2"/>
<line x1="270" y1="68" x2="270" y2="76" class="thin"/>
<text x="270" y="91" class="num small" text-anchor="middle">0</text>
<text x="168" y="91" class="num small s2" text-anchor="middle">−3</text>
<text x="372" y="91" class="num small s2" text-anchor="middle">3</text>
<text x="20" y="119" class="bn b" text-anchor="middle">গ</text>
<line x1="60" y1="114" x2="480" y2="114" class="axis arrow2"/>
<line x1="134" y1="114" x2="406" y2="114" class="thick hl s3"/>
<circle cx="134" cy="114" r="4" class="fillW s3"/>
<circle cx="406" cy="114" r="4" class="fillW s3"/>
<line x1="270" y1="110" x2="270" y2="118" class="thin"/>
<text x="270" y="133" class="num small" text-anchor="middle">0</text>
<text x="134" y="133" class="num small s3" text-anchor="middle">−4</text>
<text x="406" y="133" class="num small s3" text-anchor="middle">4</text>
<text x="20" y="161" class="bn b" text-anchor="middle">ঘ</text>
<line x1="60" y1="156" x2="480" y2="156" class="axis arrow2"/>
<line x1="100" y1="156" x2="440" y2="156" class="thick hl s4"/>
<circle cx="100" cy="156" r="4" class="fillW s4"/>
<circle cx="440" cy="156" r="4" class="fillW s4"/>
<line x1="270" y1="152" x2="270" y2="160" class="thin"/>
<text x="270" y="175" class="num small" text-anchor="middle">0</text>
<text x="100" y="175" class="num small s4" text-anchor="middle">−5</text>
<text x="440" y="175" class="num small s4" text-anchor="middle">5</text>
</svg>
:::
:::
:::

### সীমা বেঁধে দেওয়া ডোমেন: $e^{-|x|/2}$

প্রশ্নে $x$ এর সীমা দেওয়া থাকলে ডোমেন সেখানেই বলা আছে। রেঞ্জের জন্য সেই সীমার অসমতাকে ধাপে ধাপে $f(x)$ এর অসমতায় বদলাতে হয়।

::: example উদাহরণ ৩৩
$f(x)=e^{-\frac{|x|}{2}}$, যখন $-1<x<0$। ডোমেন ও রেঞ্জ নির্ণয় করো।

::: sol
**ডোমেন:** সূত্রটিতে কোনো বাধা নেই, আর $x$ এর সীমা দেওয়া আছে $-1<x<0$। $\therefore D_f=(-1,0)$

**রেঞ্জ:** এই ব্যবধিতে $x<0$, তাই $|x|=-x$ এবং
$$f(x)=e^{-\frac{(-x)}{2}}=e^{\frac{x}{2}}$$
এখন দেওয়া অসমতা থেকে শুরু করি।
$$\begin{aligned}
-1<x<0 &\Rightarrow -\frac12<\frac x2<0 \\
&\Rightarrow e^{-\frac12}<e^{\frac x2}<e^0 \\
&\Rightarrow e^{-\frac12}<f(x)<1
\end{aligned}$$
($e>1$, তাই সূচক বাড়লে $e$ এর ঘাতও বাড়ে; অসমতার দিক বদলায় না।)

মাঝের সব মান পাওয়া যায় কি? $e^{-\frac12}<y<1$ হলে $y=e^{\frac x2}$ থেকে $x=2\ln y$, আর তখন $-1<2\ln y<0$, অর্থাৎ $x$ ডোমেনেই থাকে। সুতরাং
$$R_f=\left(e^{-\frac12},\,1\right)$$
আসন্ন মানে $e^{-\frac12}\approx 0.61$।

::: fig চিত্র: ভূমিতে কমলা অংশ ডোমেন $(-1,0)$, $y$-অক্ষে কমলা অংশ রেঞ্জ; হালকা ড্যাশ রেখা সব $x$ এর জন্য $e^{-|x|/2}$
<svg viewBox="0 0 440 230" width="420" class="anim">
<line x1="34" y1="195" x2="34" y2="25" class="grid"/>
<line x1="96" y1="195" x2="96" y2="25" class="grid"/>
<line x1="158" y1="195" x2="158" y2="25" class="grid"/>
<line x1="220" y1="195" x2="220" y2="25" class="grid"/>
<line x1="282" y1="195" x2="282" y2="25" class="grid"/>
<line x1="344" y1="195" x2="344" y2="25" class="grid"/>
<line x1="406" y1="195" x2="406" y2="25" class="grid"/>
<line x1="34" y1="195" x2="406" y2="195" class="grid"/>
<line x1="34" y1="152.5" x2="406" y2="152.5" class="grid"/>
<line x1="34" y1="110" x2="406" y2="110" class="grid"/>
<line x1="34" y1="67.5" x2="406" y2="67.5" class="grid"/>
<line x1="34" y1="25" x2="406" y2="25" class="grid"/>
<line x1="22" y1="195" x2="418" y2="195" class="axis arrow2"/>
<line x1="220" y1="217" x2="220" y2="11" class="axis arrow"/>
<text x="430" y="200" class="lbl" text-anchor="middle">X</text>
<text x="206" y="15" class="lbl" text-anchor="middle">Y</text>
<text x="232" y="211" class="lbl" text-anchor="middle">O</text>
<text x="34" y="211" class="num small" text-anchor="middle">−3</text>
<text x="96" y="211" class="num small" text-anchor="middle">−2</text>
<text x="158" y="211" class="num small" text-anchor="middle">−1</text>
<text x="282" y="211" class="num small" text-anchor="middle">1</text>
<text x="344" y="211" class="num small" text-anchor="middle">2</text>
<text x="406" y="211" class="num small" text-anchor="middle">3</text>
<path d="M 34.0 157.1 L 37.1 156.1 L 40.2 155.1 L 43.3 154.1 L 46.4 153.1 L 49.5 152.0 L 52.6 150.9 L 55.7 149.8 L 58.8 148.7 L 61.9 147.5 L 65.0 146.3 L 68.1 145.1 L 71.2 143.8 L 74.3 142.5 L 77.4 141.2 L 80.5 139.8 L 83.6 138.4 L 86.7 137.0 L 89.8 135.5 L 92.9 134.0 L 96.0 132.5 L 99.1 130.9 L 102.2 129.3 L 105.3 127.6 L 108.4 125.9 L 111.5 124.1 L 114.6 122.3 L 117.7 120.5 L 120.8 118.6 L 123.9 116.7 L 127.0 114.7 L 130.1 112.7 L 133.2 110.6 L 136.3 108.4 L 139.4 106.3 L 142.5 104.0 L 145.6 101.7 L 148.7 99.3 L 151.8 96.9 L 154.9 94.4 L 158.0 91.9 L 161.1 89.3 L 164.2 86.6 L 167.3 83.9 L 170.4 81.0 L 173.5 78.2 L 176.6 75.2 L 179.7 72.2 L 182.8 69.1 L 185.9 65.9 L 189.0 62.6 L 192.1 59.3 L 195.2 55.8 L 198.3 52.3 L 201.4 48.7 L 204.5 45.0 L 207.6 41.2 L 210.7 37.3 L 213.8 33.3 L 216.9 29.2 L 220.0 25.0 L 223.1 29.2 L 226.2 33.3 L 229.3 37.3 L 232.4 41.2 L 235.5 45.0 L 238.6 48.7 L 241.7 52.3 L 244.8 55.8 L 247.9 59.3 L 251.0 62.6 L 254.1 65.9 L 257.2 69.1 L 260.3 72.2 L 263.4 75.2 L 266.5 78.2 L 269.6 81.0 L 272.7 83.9 L 275.8 86.6 L 278.9 89.3 L 282.0 91.9 L 285.1 94.4 L 288.2 96.9 L 291.3 99.3 L 294.4 101.7 L 297.5 104.0 L 300.6 106.3 L 303.7 108.4 L 306.8 110.6 L 309.9 112.7 L 313.0 114.7 L 316.1 116.7 L 319.2 118.6 L 322.3 120.5 L 325.4 122.3 L 328.5 124.1 L 331.6 125.9 L 334.7 127.6 L 337.8 129.3 L 340.9 130.9 L 344.0 132.5 L 347.1 134.0 L 350.2 135.5 L 353.3 137.0 L 356.4 138.4 L 359.5 139.8 L 362.6 141.2 L 365.7 142.5 L 368.8 143.8 L 371.9 145.1 L 375.0 146.3 L 378.1 147.5 L 381.2 148.7 L 384.3 149.8 L 387.4 150.9 L 390.5 152.0 L 393.6 153.1 L 396.7 154.1 L 399.8 155.1 L 402.9 156.1 L 406.0 157.1" class="dash thin s1"/>
<line x1="158" y1="195" x2="220" y2="195" class="thick hl s2"/>
<circle cx="158" cy="195" r="4" class="fillW sB s2"/>
<circle cx="220" cy="195" r="4" class="fillW sB s2"/>
<path d="M 158.0 91.9 L 161.1 89.3 L 164.2 86.6 L 167.3 83.9 L 170.4 81.0 L 173.5 78.2 L 176.6 75.2 L 179.7 72.2 L 182.8 69.1 L 185.9 65.9 L 189.0 62.6 L 192.1 59.3 L 195.2 55.8 L 198.3 52.3 L 201.4 48.7 L 204.5 45.0 L 207.6 41.2 L 210.7 37.3 L 213.8 33.3 L 216.9 29.2 L 220.0 25.0" pathLength="1" class="draw s3 aux thick"/>
<line x1="158" y1="190" x2="158" y2="96.8898" class="dash thin s4"/>
<line x1="163" y1="91.8898" x2="220" y2="91.8898" class="dash thin s4"/>
<line x1="220" y1="91.8898" x2="220" y2="25" class="thick hl s5"/>
<circle cx="220" cy="91.8898" r="4" class="fillW sB s5"/>
<circle cx="158" cy="91.8898" r="4" class="fillW sA s3"/>
<circle cx="220" cy="25" r="4" class="fillW sA s3"/>
<text x="229" y="27" class="num small s4" text-anchor="start">1</text>
<text x="228" y="96.8898" class="num small s4" text-anchor="start">≈ 0.61</text>
</svg>
:::

**উত্তর:** $D_f=(-1,0)$, $R_f=\left(e^{-\frac12},1\right)$
:::
:::

::: warn প্রান্ত খোলা না বন্ধ?
ডোমেনে $-1$ ও $0$ নেই, তাই $e^{-\frac12}$ ও $1$ মান দুটিও পাওয়া যায় না; রেঞ্জে প্রথম বন্ধনী বসে। শর্তটি $-1\leq x\leq 0$ হলে রেঞ্জ হতো $\left[e^{-\frac12},1\right]$।
:::

::: compare এই অনুচ্ছেদের ফাংশনগুলো এক নজরে
| ফাংশন | কোন কথাটি ঠিক করে | ডোমেন | রেঞ্জ |
|---|---|---|---|
| $\lvert x\rvert$ | কোনো বাধা নেই; মান $\geq 0$ | $\mathbb{R}$ | $[0,\infty)$ |
| $\dfrac{x}{\lvert x\rvert}$ | হর $\neq 0$ | $\mathbb{R}\setminus\{0\}$ | $\{-1,1\}$ |
| $\ln\dfrac{a+x}{a-x}$, $a>0$ | লগের ভেতর $>0$ | $(-a,a)$ | $\mathbb{R}$ |
| $e^{-\lvert x\rvert/2}$, $-1<x<0$ | $x$ এর সীমা দেওয়া | $(-1,0)$ | $\left(e^{-\frac12},1\right)$ |
:::
