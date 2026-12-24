::: q ৮
$x$-এর উপর কী শর্ত আরোপ করলে $\dfrac{1}{x+1}+\dfrac{1}{(x+1)^2}+\dfrac{1}{(x+1)^3}+\cdots$ অসীম ধারাটির (অসীমতক) সমষ্টি থাকবে এবং সেই সমষ্টি নির্ণয় করো।
:::
::: sol
ধারাটির প্রথম পদ $a=\dfrac{1}{x+1}$ এবং সাধারণ অনুপাত

$$r=\frac{1}{(x+1)^2}\div\frac{1}{x+1}=\frac{1}{(x+1)^2}\times(x+1)=\frac{1}{x+1}$$

অর্থাৎ এটি একটি অসীম গুণোত্তর ধারা। (পদগুলো সংজ্ঞায়িত হতে হলে $x\neq-1$।)

**শর্ত নির্ণয়:** অসীমতক সমষ্টি থাকবে যদি ও কেবল যদি $|r|<1$ হয়, অর্থাৎ $\left|\dfrac{1}{x+1}\right|<1$।

**১ম ক্ষেত্র:** $x+1>0$ হলে $\left|\dfrac{1}{x+1}\right|=\dfrac{1}{x+1}$। তখন

$$\begin{aligned}
\frac{1}{x+1} &< 1 \\
\Rightarrow\ 1 &< x+1 \qquad [\text{ধনাত্মক সংখ্যা } x+1 \text{ দিয়ে গুণ; চিহ্ন একই থাকে}] \\
\Rightarrow\ x &> 0
\end{aligned}$$

$x>0$ হলে $x+1>0$ এমনিতেই সত্য।

**২য় ক্ষেত্র:** $x+1<0$ হলে $\left|\dfrac{1}{x+1}\right|=-\dfrac{1}{x+1}$। তখন

$$\begin{aligned}
-\frac{1}{x+1} &< 1 \\
\Rightarrow\ -1 &> x+1 \qquad [\text{ঋণাত্মক সংখ্যা } x+1 \text{ দিয়ে গুণ; চিহ্ন উল্টে যায়}] \\
\Rightarrow\ x &< -2
\end{aligned}$$

$x<-2$ হলে $x+1<0$ এমনিতেই সত্য।

$\therefore$ নির্ণেয় শর্ত: $x<-2$ অথবা $x>0$।

::: fig চিত্র: কমলা অংশের $x$-এর জন্য সমষ্টি আছে; $-2$ ও $0$ অন্তর্ভুক্ত নয়
<svg viewBox="0 0 440 100" width="420" class="anim">
<line x1="20" y1="50" x2="420" y2="50" class="arrow2"/>
<line x1="70" y1="45" x2="70" y2="55" class="thin"/>
<text x="70" y="74" class="num" text-anchor="middle">−4</text>
<line x1="120" y1="45" x2="120" y2="55" class="thin"/>
<text x="120" y="74" class="num" text-anchor="middle">−3</text>
<line x1="170" y1="45" x2="170" y2="55" class="thin"/>
<text x="170" y="74" class="num" text-anchor="middle">−2</text>
<line x1="220" y1="45" x2="220" y2="55" class="thin"/>
<text x="220" y="74" class="num" text-anchor="middle">−1</text>
<line x1="270" y1="45" x2="270" y2="55" class="thin"/>
<text x="270" y="74" class="num" text-anchor="middle">0</text>
<line x1="320" y1="45" x2="320" y2="55" class="thin"/>
<text x="320" y="74" class="num" text-anchor="middle">1</text>
<line x1="370" y1="45" x2="370" y2="55" class="thin"/>
<text x="370" y="74" class="num" text-anchor="middle">2</text>
<line x1="164" y1="50" x2="30" y2="50" class="hl thick s1"/>
<line x1="276" y1="50" x2="410" y2="50" class="hl thick s2"/>
<circle cx="170" cy="50" r="5" class="fillW sB s1"/>
<circle cx="270" cy="50" r="5" class="fillW sB s2"/>
<text x="95" y="32" class="num tB s1" text-anchor="middle">x &lt; −2</text>
<text x="345" y="32" class="num tB s2" text-anchor="middle">x &gt; 0</text>
<text x="220" y="32" class="bn small s3" text-anchor="middle">সমষ্টি নেই</text>
</svg>
:::

**সমষ্টি নির্ণয়:** এই শর্তে

$$\begin{aligned}
S_\infty &= \frac{a}{1-r} = \frac{\dfrac{1}{x+1}}{1-\dfrac{1}{x+1}} \\
&= \frac{\dfrac{1}{x+1}}{\dfrac{x+1-1}{x+1}} = \frac{1}{x+1}\times\frac{x+1}{x} \\
&= \frac{1}{x}
\end{aligned}$$

**যাচাই:** $x=1$ হলে ধারাটি $\dfrac12+\dfrac14+\dfrac18+\cdots=1=\dfrac11$। আবার $x=-3$ হলে ধারাটি $-\dfrac12+\dfrac14-\dfrac18+\cdots=\dfrac{-\frac12}{1+\frac12}=-\dfrac13=\dfrac{1}{x}$। দুটিই মিলে যায়।

**উত্তর:** শর্ত $x<-2$ অথবা $x>0$; সমষ্টি $S_\infty=\dfrac1x$।
:::

::: warn
শুধু "$x>0$" লিখে থেমে যেয়ো না। $|r|<1$ মানে $-1<r<1$, তাই $r$ ঋণাত্মক হওয়ার ক্ষেত্রটিও ($x<-2$) দেখতে হবে।
:::

::: q ৯
প্রদত্ত পৌনঃপুনিক দশমিকগুলোকে মূলদীয় ভগ্নাংশে প্রকাশ করো:

(ক) $0.\dot2\dot7$  (খ) $0.0\dot12\dot3$  (গ) $3.0\dot40\dot3$
:::
::: sol
প্রতিটির আবৃত্ত অংশকে অসীম গুণোত্তর ধারা হিসেবে লিখে $S_\infty=\dfrac{a}{1-r}$ সূত্র ব্যবহার করব।

**(ক)** $0.\dot2\dot7=0.272727\ldots=0.27+0.0027+0.000027+\cdots$

এখানে $a=0.27$ এবং $r=\dfrac{0.0027}{0.27}=0.01$, যেখানে $|r|<1$।

$$\therefore\ 0.\dot2\dot7=\frac{a}{1-r}=\frac{0.27}{1-0.01}=\frac{0.27}{0.99}=\frac{27}{99}=\frac{3}{11}$$

**(খ)** $0.0\dot12\dot3=0.0123123123\ldots=0.0123+0.0000123+0.0000000123+\cdots$

এখানে $a=0.0123$ এবং $r=\dfrac{0.0000123}{0.0123}=0.001$, যেখানে $|r|<1$।

$$\begin{aligned}
\therefore\ 0.0\dot12\dot3 &= \frac{a}{1-r}=\frac{0.0123}{1-0.001}=\frac{0.0123}{0.999} \\
&= \frac{123}{9990} \qquad [\text{লব ও হরকে } 10000 \text{ দিয়ে গুণ}] \\
&= \frac{41}{3330} \qquad [\text{লব ও হরকে } 3 \text{ দিয়ে ভাগ}]
\end{aligned}$$

**(গ)** $3.0\dot40\dot3=3.0403403403\ldots=3+(0.0403+0.0000403+0.0000000403+\cdots)$

বন্ধনীর ভিতরের অংশটি অসীম গুণোত্তর ধারা। এর $a=0.0403$ এবং $r=0.0000403\div0.0403=0.001$; এখানেও $|r|<1$, তাই সমষ্টি আছে।

$$\begin{aligned}
\therefore\ 3.0\dot40\dot3 &= 3+\frac{a}{1-r}=3+\frac{0.0403}{1-0.001}=3+\frac{0.0403}{0.999} \\
&= 3+\frac{403}{9990}=\frac{29970+403}{9990} \\
&= \frac{30373}{9990}
\end{aligned}$$

$403=13\times31$ এবং $9990=2\times3^3\times5\times37$; কোনো সাধারণ উৎপাদক নেই, তাই ভগ্নাংশটি লঘিষ্ঠ।

**উত্তর:** (ক) $\dfrac{3}{11}$  (খ) $\dfrac{41}{3330}$  (গ) $\dfrac{30373}{9990}$ $\left(=3\dfrac{403}{9990}\right)$
:::

::: tip
$r$ চেনার সহজ উপায়: আবৃত্ত অঙ্ক যতটি, $r=\dfrac{1}{10}$-এর ঘাত তত। $2$টি আবৃত্ত অঙ্কে $r=0.01$, $3$টিতে $r=0.001$। বিন্দুর পরের অনাবৃত্ত $0$ শুধু $a$-কে ছোট করে, $r$-কে বদলায় না।
:::

::: q ১০
একটি গুণোত্তর ধারার তিনটি ক্রমিক পদের সমষ্টি $24\dfrac45$ এবং গুণফল $64$।

(ক) উদ্দীপকের আলোকে দুটি সমীকরণ গঠন করো।

(খ) ধারাটির প্রথম পদ ও সাধারণ অনুপাত নির্ণয় করো।

(গ) সাধারণ অনুপাত $\dfrac15$ হলে ধারাটির অসীমতক সমষ্টি নির্ণয় করো।
:::
::: sol
**(ক)** ধরি, ধারাটির প্রথম পদ $a$ ও সাধারণ অনুপাত $r$, এবং ক্রমিক পদ তিনটি ধারাটির প্রথম তিনটি পদ: $a,\ ar,\ ar^2$।

পদ তিনটির সমষ্টি $24\dfrac45=\dfrac{124}{5}$, তাই

$$a+ar+ar^2=\frac{124}{5} \quad\cdots(1)$$

পদ তিনটির গুণফল $64$, তাই

$$a\cdot ar\cdot ar^2=64 \quad\text{বা,}\quad a^3r^3=64 \quad\cdots(2)$$

**উত্তর:** $a+ar+ar^2=\dfrac{124}{5}$ এবং $a^3r^3=64$

**(খ)** সমীকরণ (2) থেকে

$$(ar)^3=4^3 \ \Rightarrow\ ar=4 \ \Rightarrow\ a=\frac4r \quad\cdots(3)$$

সমীকরণ (1)-এ $a=\dfrac4r$ বসিয়ে পাই

$$\begin{aligned}
\frac4r+4+4r &= \frac{124}{5} \\
\Rightarrow\ \frac1r+1+r &= \frac{31}{5} \qquad [\text{উভয়পক্ষকে } 4 \text{ দিয়ে ভাগ}] \\
\Rightarrow\ 5+5r+5r^2 &= 31r \qquad [\text{উভয়পক্ষকে } 5r \text{ দিয়ে গুণ}] \\
\Rightarrow\ 5r^2-26r+5 &= 0 \\
\Rightarrow\ 5r^2-25r-r+5 &= 0 \\
\Rightarrow\ 5r(r-5)-1(r-5) &= 0 \\
\Rightarrow\ (r-5)(5r-1) &= 0
\end{aligned}$$

$\therefore\ r=5$ অথবা $r=\dfrac15$

(3) থেকে, $r=5$ হলে $a=\dfrac45$; আর $r=\dfrac15$ হলে $a=4\div\dfrac15=20$।

::: cards দুটি সমাধানই শর্ত মানে
- **$r=5,\ a=\dfrac45$**
  পদ তিনটি $\dfrac45,\ 4,\ 20$; সমষ্টি $24\dfrac45$, গুণফল $64$।
- **$r=\dfrac15,\ a=20$**
  পদ তিনটি $20,\ 4,\ \dfrac45$; সমষ্টি $24\dfrac45$, গুণফল $64$।
:::

**উত্তর:** প্রথম পদ $\dfrac45$ ও সাধারণ অনুপাত $5$; অথবা প্রথম পদ $20$ ও সাধারণ অনুপাত $\dfrac15$।

**(গ)** $r=\dfrac15$ হলে (খ) থেকে $a=20$। ধারাটি $20+4+\dfrac45+\dfrac{4}{25}+\cdots$

এখানে $|r|=\dfrac15<1$, তাই অসীমতক সমষ্টি আছে।

$$S_\infty=\frac{a}{1-r}=\frac{20}{1-\dfrac15}=\frac{20}{\dfrac45}=20\times\frac54=25$$

**উত্তর:** $25$
:::
