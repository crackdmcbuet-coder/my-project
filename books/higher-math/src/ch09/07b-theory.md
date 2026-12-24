### লগারিদমের সূত্রাবলি

::: concept গুণ হয়ে যায় যোগ
$4\times8=32$ কে $2$ এর ঘাতে লিখলে $2^2\times2^3=2^{2+3}=2^5$। সংখ্যা দুটি **গুণ** হলো, কিন্তু সূচক দুটি **যোগ** হলো। লগ মানেই সূচক, তাই $\log_2 4+\log_2 8=2+3=5=\log_2 32$। লগের সব সূত্রই আসলে সূচকের সূত্রের অন্য চেহারা।
:::

::: fig চিত্র: নিচে $4$ ও $8$ এর গুণ, উপরে তাদের লগ $2$ ও $3$ এর যোগ
<svg viewBox="0 0 490 200" width="470" class="anim">
<line x1="80" y1="103" x2="470" y2="103" class="axis"/>
<text x="8" y="94" class="bn tB">লগ</text>
<text x="8" y="126" class="bn tA">সংখ্যা</text>
<g class="thin"><line x1="90" y1="99" x2="90" y2="107"/><line x1="150" y1="99" x2="150" y2="107"/><line x1="210" y1="99" x2="210" y2="107"/><line x1="270" y1="99" x2="270" y2="107"/><line x1="330" y1="99" x2="330" y2="107"/><line x1="390" y1="99" x2="390" y2="107"/><line x1="450" y1="99" x2="450" y2="107"/></g>
<text x="90" y="93" class="num tB" text-anchor="middle">0</text>
<text x="150" y="93" class="num tB" text-anchor="middle">1</text>
<text x="210" y="93" class="num tB" text-anchor="middle">2</text>
<text x="270" y="93" class="num tB" text-anchor="middle">3</text>
<text x="330" y="93" class="num tB" text-anchor="middle">4</text>
<text x="390" y="93" class="num tB" text-anchor="middle">5</text>
<text x="450" y="93" class="num tB" text-anchor="middle">6</text>
<text x="90" y="125" class="num tA" text-anchor="middle">1</text>
<text x="150" y="125" class="num tA" text-anchor="middle">2</text>
<text x="210" y="125" class="num tA" text-anchor="middle">4</text>
<text x="270" y="125" class="num tA" text-anchor="middle">8</text>
<text x="330" y="125" class="num tA" text-anchor="middle">16</text>
<text x="390" y="125" class="num tA" text-anchor="middle">32</text>
<text x="450" y="125" class="num tA" text-anchor="middle">64</text>
<path d="M90 134 Q150 172 207 135" class="aux arrow s1"/>
<text x="150" y="174" class="num tA s1" text-anchor="middle">× 4</text>
<path d="M90 76 Q150 36 207 75" class="hl arrow s2"/>
<text x="150" y="46" class="num tB s2" text-anchor="middle">+ 2</text>
<path d="M213 134 Q300 186 387 135" class="aux arrow s3"/>
<text x="300" y="180" class="num tA s3" text-anchor="middle">× 8</text>
<path d="M213 76 Q300 22 387 75" class="hl arrow s4"/>
<text x="300" y="38" class="num tB s4" text-anchor="middle">+ 3</text>
<rect x="377" y="78" width="26" height="54" rx="5" class="sC s5"/>
</svg>
:::

::: formula লগারিদমের পাঁচটি সূত্র
$a>0,\ a\neq1$; $b>0,\ b\neq1$; $M>0,\ N>0$ (সূত্র ৪-এ $N$ যেকোনো বাস্তব সংখ্যা) হলে

**১.** $\log_a a=1$ এবং $\log_a 1=0$

**২.** $\log_a(M\times N)=\log_a M+\log_a N$ (গুণের সূত্র)

**৩.** $\log_a\left(\dfrac MN\right)=\log_a M-\log_a N$ (ভাগের সূত্র)

**৪.** $\log_a(M^N)=N\log_a M$ (ঘাতের সূত্র)

**৫.** $\log_a M=\log_b M\times\log_a b$ (ভিত্তি পরিবর্তনের সূত্র)
:::

#### সূত্রগুলোর প্রমাণ

**সূত্র ১:** $a^1=a$, তাই সংজ্ঞা থেকে $\log_a a=1$। আবার $a^0=1$, তাই $\log_a 1=0$।

**সূত্র ২ ও ৩:** ধরি, $\log_a M=x$ এবং $\log_a N=y$। তাহলে $M=a^x$, $N=a^y$।
$$\begin{aligned}
MN &= a^x\cdot a^y=a^{x+y} \\
\therefore\ \log_a(MN) &= x+y=\log_a M+\log_a N \\[4pt]
\frac MN &= \frac{a^x}{a^y}=a^{x-y} \\
\therefore\ \log_a\left(\frac MN\right) &= x-y=\log_a M-\log_a N
\end{aligned}$$

**সূত্র ৪:** ধরি, $\log_a M=x$, অর্থাৎ $M=a^x$।
$$\begin{aligned}
M^N &= (a^x)^N=a^{Nx} \\
\therefore\ \log_a(M^N) &= Nx=N\log_a M
\end{aligned}$$

**সূত্র ৫:** ধরি, $\log_b M=x$ এবং $\log_a b=y$। তাহলে $M=b^x$ এবং $b=a^y$।
$$\begin{aligned}
M &= b^x=(a^y)^x=a^{xy} \\
\therefore\ \log_a M &= xy=\log_b M\times\log_a b
\end{aligned}$$
**(প্রমাণিত)**

::: formula ভিত্তি পরিবর্তনের দুটি কাজের রূপ
সূত্র ৫-এ $M=a$ বসালে $1=\log_b a\times\log_a b$। তাই
$$\log_a b=\frac1{\log_b a} \qquad\text{এবং}\qquad \log_a M=\frac{\log_b M}{\log_b a}$$
:::

::: compare সূচকের সূত্র ও লগের সূত্র পাশাপাশি
| কাজ | সূচকের ভাষায় | লগের ভাষায় |
|---|---|---|
| গুণ | $a^x\cdot a^y=a^{x+y}$ | $\log_a(MN)=\log_a M+\log_a N$ |
| ভাগ | $\dfrac{a^x}{a^y}=a^{x-y}$ | $\log_a\dfrac MN=\log_a M-\log_a N$ |
| ঘাত | $(a^x)^N=a^{Nx}$ | $\log_a(M^N)=N\log_a M$ |
| শূন্য সূচক | $a^0=1$ | $\log_a1=0$ |
:::

::: warn যেসব "সূত্র" আসলে নেই
দু-একটি বিশেষ মানে নিচের দুই পাশ হঠাৎ মিলে যেতে পারে, কিন্তু সাধারণভাবে এরা সমান নয়।

- $\log_a(M+N)\neq\log_a M+\log_a N$। যোগফলের লগ ভাঙার কোনো সূত্র নেই।
- $\dfrac{\log_a M}{\log_a N}\neq\log_a\dfrac MN$। যেমন $\dfrac{\log_2 8}{\log_2 4}=\dfrac32$, কিন্তু $\log_2\dfrac84=1$।
- $(\log_a M)^2\neq2\log_a M$। ঘাতটি সংখ্যার উপর থাকলে তবেই সামনে নামানো যায়, পুরো লগের উপর থাকলে নয়।
- $\log_2 5+\log_3 7$ মেলানো যায় না — সূত্র ২ ও ৩ এর জন্য ভিত্তি একই হতে হবে।
:::

::: example উদাহরণ ২০, ২১ ও ২২
একটিমাত্র লগে বা সরল রূপে প্রকাশ করো:

(২০) $\log_2 5+\log_2 7+\log_2 3$, &emsp;(২১) $\log_3 20-\log_3 5$, &emsp;(২২) $\log_5 64$

::: sol
**(২০)** গুণের সূত্র দুইবার প্রয়োগ করে,
$$\log_2 5+\log_2 7+\log_2 3=\log_2(5\cdot7\cdot3)=\log_2 105$$

**(২১)** ভাগের সূত্র থেকে,
$$\log_3 20-\log_3 5=\log_3\frac{20}5=\log_3 4$$

**(২২)** $64=2^6$, তাই ঘাতের সূত্র থেকে,
$$\log_5 64=\log_5 2^6=6\log_5 2$$
**উত্তর:** (২০) $\log_2 105$; (২১) $\log_3 4$; (২২) $6\log_5 2$
:::
:::

::: example অতিরিক্ত উদাহরণ: লগের সূত্র ও ভিত্তি পরিবর্তন
মান নির্ণয় করো: (ক) $2\log_{10}5+\log_{10}4$, (খ) $\log_2 10$ (ক্যালকুলেটর দিয়ে, চার দশমিক স্থান পর্যন্ত)।

::: sol
**(ক)**
$$\begin{aligned}
2\log_{10}5+\log_{10}4 &= \log_{10}5^2+\log_{10}4 \\
&= \log_{10}(25\times4) \\
&= \log_{10}10^2 \\
&= 2
\end{aligned}$$

**(খ)** ভিত্তি $10$-এ নিয়ে,
$$\log_2 10=\frac{\log_{10}10}{\log_{10}2}=\frac1{0.3010299\ldots}\approx3.3219$$
যুক্তিসঙ্গত কি না দেখো: $2^3=8<10<16=2^4$, তাই মান $3$ ও $4$ এর মাঝে থাকার কথা।

**উত্তর:** (ক) $2$; (খ) $3.3219$ (প্রায়)
:::
:::

### লগের সমতা ও লগের চিহ্ন

::: formula চারটি দরকারি তথ্য
**(i)** $x>0,\ y>0,\ a>0,\ a\neq1$ হলে, $x=y$ হবে যদি এবং কেবল যদি $\log_a x=\log_a y$ হয়।

**(ii)** $a>1$ এবং $x>1$ হলে $\log_a x>0$

**(iii)** $0<a<1$ এবং $0<x<1$ হলে $\log_a x>0$

**(iv)** $a>1$ এবং $0<x<1$ হলে $\log_a x<0$
:::

**(i) কেন?** $x=y$ হলে লগ অনন্য বলে লগ দুটিও সমান। বিপরীতক্রমে $\log_a x=\log_a y=p$ হলে $x=a^p$ এবং $y=a^p$, তাই $x=y$। এই তথ্যের জোরেই আমরা সমীকরণের দুই পাশে লগ নিই বা দুই পাশ থেকে লগ তুলে দিই।

**(ii)–(iv) কেন?** $a>1$ হলে ধনাত্মক সূচকে $a^p>1$ আর ঋণাত্মক সূচকে $a^p<1$। যেমন $2^3=8$, $2^{-3}=\dfrac18$। তাই $x>1$ হলে লগ ধনাত্মক এবং $x<1$ হলে ঋণাত্মক। ভিত্তি $0$ ও $1$ এর মাঝে হলে ঘটনা উল্টো: $\left(\dfrac12\right)^3=\dfrac18$, তাই $\log_{\frac12}\dfrac18=3>0$।

চতুর্থ সম্ভাবনাটি বইয়ে লেখা নেই, কিন্তু একই যুক্তিতে পাওয়া যায়: $0<a<1$ এবং $x>1$ হলে $\log_a x<0$; যেমন $\log_{\frac12}8=-3$।

::: fig চিত্র: লগের চিহ্ন — বামে ভিত্তি $2$, ডানে ভিত্তি $\frac12$; সবুজ অংশে লগ ধনাত্মক, কমলা অংশে ঋণাত্মক
<svg viewBox="0 0 500 230" width="480" class="anim">
<rect x="72" y="35" width="128" height="80" class="fillC s3" stroke="none" style="stroke:none"/>
<rect x="40" y="115" width="32" height="80" class="fillB s3" stroke="none" style="stroke:none"/>
<line x1="32" y1="115" x2="218" y2="115" class="axis arrow s1"/>
<line x1="40" y1="205" x2="40" y2="24" class="axis arrow s1"/>
<text x="212" y="106" class="lbl s1" text-anchor="middle">x</text><text x="53" y="26" class="lbl s1">y</text>
<text x="31" y="131" class="num s1" text-anchor="middle">0</text>
<line x1="72" y1="112" x2="72" y2="118" class="thin s1"/>
<line x1="104" y1="112" x2="104" y2="118" class="thin s1"/>
<line x1="136" y1="112" x2="136" y2="118" class="thin s1"/>
<line x1="168" y1="112" x2="168" y2="118" class="thin s1"/>
<polyline points="46.1,191.8 46.6,188.0 47.1,184.2 47.7,180.5 48.4,176.7 49.1,172.9 49.9,169.1 50.8,165.4 51.7,161.6 52.7,157.8 53.7,154.0 54.9,150.2 56.2,146.5 57.6,142.7 59.1,138.9 60.7,135.1 62.5,131.4 64.4,127.6 66.4,123.8 68.7,120.0 71.1,116.2 73.8,112.5 76.7,108.7 79.8,104.9 83.2,101.1 86.9,97.4 90.9,93.6 95.2,89.8 99.9,86.0 105.0,82.3 110.6,78.5 116.6,74.7 123.1,70.9 130.2,67.1 137.9,63.4 146.3,59.6 155.3,55.8 165.2,52.0 175.8,48.3 187.4,44.5 200.0,40.7" pathLength="1" class="thick draw aux s2"/>
<circle cx="72" cy="115" r="3" class="dot s2"/>
<text x="79" y="131" class="num s2">1</text>
<text x="155" y="101" class="bn small tC s3" text-anchor="middle">লগ ধনাত্মক</text>
<text x="49" y="131" class="num b tB s3" text-anchor="middle">−</text>
<text x="120" y="222" class="s1" text-anchor="middle"><tspan class="bn">ভিত্তি </tspan><tspan class="lbl">a</tspan><tspan class="num"> = 2</tspan></text>
<rect x="290" y="35" width="32" height="80" class="fillC s6" stroke="none" style="stroke:none"/>
<rect x="322" y="115" width="128" height="80" class="fillB s6" stroke="none" style="stroke:none"/>
<line x1="282" y1="115" x2="468" y2="115" class="axis arrow s4"/>
<line x1="290" y1="205" x2="290" y2="24" class="axis arrow s4"/>
<text x="462" y="106" class="lbl s4" text-anchor="middle">x</text><text x="303" y="26" class="lbl s4">y</text>
<text x="281" y="131" class="num s4" text-anchor="middle">0</text>
<line x1="322" y1="112" x2="322" y2="118" class="thin s4"/>
<line x1="354" y1="112" x2="354" y2="118" class="thin s4"/>
<line x1="386" y1="112" x2="386" y2="118" class="thin s4"/>
<line x1="418" y1="112" x2="418" y2="118" class="thin s4"/>
<polyline points="296.1,38.2 296.6,42.0 297.1,45.8 297.7,49.5 298.4,53.3 299.1,57.1 299.9,60.9 300.8,64.6 301.7,68.4 302.7,72.2 303.7,76.0 304.9,79.8 306.2,83.5 307.6,87.3 309.1,91.1 310.7,94.9 312.5,98.6 314.4,102.4 316.4,106.2 318.7,110.0 321.1,113.8 323.8,117.5 326.7,121.3 329.8,125.1 333.2,128.9 336.9,132.6 340.9,136.4 345.2,140.2 349.9,144.0 355.0,147.7 360.6,151.5 366.6,155.3 373.1,159.1 380.2,162.9 387.9,166.6 396.3,170.4 405.3,174.2 415.2,178.0 425.8,181.7 437.4,185.5 450.0,189.3" pathLength="1" class="thick draw aux s5"/>
<circle cx="322" cy="115" r="3" class="dot s5"/>
<text x="329" y="107" class="num s5">1</text>
<text x="405" y="137" class="bn small tB s6" text-anchor="middle">লগ ঋণাত্মক</text>
<text x="299" y="110" class="num b tC s6" text-anchor="middle">+</text>
<text x="370" y="222" class="s4" text-anchor="middle"><tspan class="bn">ভিত্তি </tspan><tspan class="lbl">a</tspan><tspan class="num"> = 1/2</tspan></text>
</svg>
:::

::: tip চিহ্ন এক নজরে বোঝা
$a$ ও $x$ দুটিই $1$ এর **একই পাশে** (দুটিই বড় বা দুটিই ছোট) থাকলে $\log_a x$ ধনাত্মক; **দুই পাশে** থাকলে ঋণাত্মক; $x=1$ হলে শূন্য। যেমন $\log_{0.3}0.5>0$, কিন্তু $\log_{0.3}5<0$।
:::

### লগযুক্ত সমীকরণের সমাধান

::: steps $\log_a(\ldots)=n$ ধরনের সমীকরণ
1. **সূচক রূপে নাও:** লেখো $(\ldots)=a^n$।
2. **সমীকরণ সমাধান করো:** লগ উঠে গেছে, এখন সাধারণ বীজগণিত।
3. **মূল পরীক্ষা করো:** যার লগ নেওয়া হয়েছে তা ধনাত্মক কি না এবং মূল সমীকরণ সিদ্ধ হয় কি না দেখো।
:::

::: example উদাহরণ ২৩
$x$ এর মান নির্ণয় করো: (ক) $\log_{\sqrt8}x=3\dfrac13$, (খ) $\log_{10}\left[98+\sqrt{x^2-12x+36}\right]=2$।

::: sol
**(ক)** $3\dfrac13=\dfrac{10}3$ এবং $\sqrt8=(2^3)^{\frac12}=2^{\frac32}$। সংজ্ঞা থেকে,
$$\begin{aligned}
x &= (\sqrt8)^{\frac{10}3} \\
&= \left(2^{\frac32}\right)^{\frac{10}3} \\
&= 2^{\frac32\cdot\frac{10}3} \\
&= 2^5=32
\end{aligned}$$

**(খ)** সংজ্ঞা থেকে,
$$\begin{aligned}
98+\sqrt{x^2-12x+36} &= 10^2=100 \\
\sqrt{x^2-12x+36} &= 2 \\
x^2-12x+36 &= 4 \qquad[\text{বর্গ করে}] \\
x^2-12x+32 &= 0 \\
(x-4)(x-8) &= 0
\end{aligned}$$
$\therefore x=4$ অথবা $x=8$।

**যাচাই:** $x=4$ হলে $\sqrt{16-48+36}=\sqrt4=2$; $x=8$ হলে $\sqrt{64-96+36}=\sqrt4=2$। দুই ক্ষেত্রেই $\log_{10}(98+2)=\log_{10}100=2$।

**উত্তর:** (ক) $x=32$; (খ) $x=4$ অথবা $x=8$
:::
:::

### লগ দিয়ে প্রমাণ

নিচের সব উদাহরণ ও কাজে ধরে নেওয়া হয়েছে, লগের প্রতিটি ভিত্তি ধনাত্মক ও $1$ থেকে ভিন্ন, আর যার লগ নেওয়া হচ্ছে তা ধনাত্মক। নইলে লগগুলোরই অর্থ থাকে না।

::: cards প্রমাণের চারটি কৌশল
- **দুই পাশে লগ নাও**
  রাশিতে সূচকের মধ্যে লগ বা জটিল সূচক থাকলে। (উদাহরণ ২৪)
- **লগকে অক্ষর ধরো**
  $\log_a x=p$ ধরে $x=a^p$ লেখো, তারপর সূচকের সূত্র লাগাও। (উদাহরণ ২৫, ২৭)
- **ভিত্তি মেলাও**
  আলাদা আলাদা ভিত্তি থাকলে ভিত্তি পরিবর্তনের সূত্র। (উদাহরণ ২৬)
- **অনুপাতকে $k$ ধরো**
  সমান অনুপাতের শর্ত দেওয়া থাকলে প্রতিটি লগ $k$ দিয়ে প্রকাশ করো। (উদাহরণ ২৯)
:::

::: example উদাহরণ ২৪
দেখাও যে, $a^{\log_k b-\log_k c}\times b^{\log_k c-\log_k a}\times c^{\log_k a-\log_k b}=1$।

::: sol
ধরি, $p=a^{\log_k b-\log_k c}\times b^{\log_k c-\log_k a}\times c^{\log_k a-\log_k b}$।

দুই পাশে $k$ ভিত্তিক লগ নিই। লেখার সুবিধার জন্য $\log_k a=A$, $\log_k b=B$, $\log_k c=C$ ধরি। গুণ ও ঘাতের সূত্র থেকে,
$$\begin{aligned}
\log_k p &= (B-C)A+(C-A)B+(A-B)C \\
&= AB-CA+BC-AB+CA-BC \\
&= 0
\end{aligned}$$
$\therefore p=k^0=1$

অর্থাৎ $a^{\log_k b-\log_k c}\times b^{\log_k c-\log_k a}\times c^{\log_k a-\log_k b}=1$ **(দেখানো হলো)**
:::
:::

::: example উদাহরণ ২৫
দেখাও যে, $x^{\log_a y}=y^{\log_a x}$।

::: sol
ধরি, $\log_a y=p$ এবং $\log_a x=q$। তাহলে $y=a^p$ এবং $x=a^q$।
$$\begin{aligned}
x^{\log_a y} &= x^p=(a^q)^p=a^{pq} \\
y^{\log_a x} &= y^q=(a^p)^q=a^{pq}
\end{aligned}$$
$\therefore x^{\log_a y}=y^{\log_a x}$ **(দেখানো হলো)**

**সংখ্যা দিয়ে দেখো:** $a=2,\ x=4,\ y=8$ নিলে $4^{\log_2 8}=4^3=64$ এবং $8^{\log_2 4}=8^2=64$।
:::
:::

::: example উদাহরণ ২৬
দেখাও যে, $\log_a p\times\log_p q\times\log_q r\times\log_r b=\log_a b$।

::: sol
ভিত্তি পরিবর্তনের সূত্র $\log_a b\times\log_b M=\log_a M$ বলে, আগের লগের *সংখ্যা* আর পরের লগের *ভিত্তি* মিলে গেলে মাঝেরটি বাদ পড়ে।
$$\begin{aligned}
\text{বামপক্ষ} &= (\log_a p\times\log_p q)\times(\log_q r\times\log_r b) \\
&= \log_a q\times\log_q b \\
&= \log_a b=\text{ডানপক্ষ}
\end{aligned}$$
**(দেখানো হলো)**

::: fig চিত্র: ধাপে ধাপে ভিত্তি বদলে $a$ থেকে $b$ — মাঝের $p, q, r$ কাটা যায়
<svg viewBox="0 0 520 165" width="480" class="anim">
<circle cx="40" cy="64" r="18" class="fillA sA"/>
<text x="40" y="69" class="lbl" text-anchor="middle">a</text>
<circle cx="480" cy="64" r="18" class="fillA sA"/>
<text x="480" y="69" class="lbl" text-anchor="middle">b</text>
<circle cx="150" cy="64" r="18" class="fillB sB s1"/>
<text x="150" y="69" class="lbl s1" text-anchor="middle">p</text>
<circle cx="260" cy="64" r="18" class="fillB sB s2"/>
<text x="260" y="69" class="lbl s2" text-anchor="middle">q</text>
<circle cx="370" cy="64" r="18" class="fillB sB s3"/>
<text x="370" y="69" class="lbl s3" text-anchor="middle">r</text>
<line x1="60" y1="64" x2="127" y2="64" class="arrow s1"/>
<line x1="170" y1="64" x2="237" y2="64" class="arrow s2"/>
<line x1="280" y1="64" x2="347" y2="64" class="arrow s3"/>
<line x1="390" y1="64" x2="457" y2="64" class="arrow s4"/>
<text x="95" y="40" class="s1" text-anchor="middle"><tspan class="num">log</tspan><tspan class="lbl small" dy="5">a</tspan><tspan class="lbl" dy="-5" dx="2">p</tspan></text>
<text x="205" y="40" class="s2" text-anchor="middle"><tspan class="num">log</tspan><tspan class="lbl small" dy="5">p</tspan><tspan class="lbl" dy="-5" dx="2">q</tspan></text>
<text x="315" y="40" class="s3" text-anchor="middle"><tspan class="num">log</tspan><tspan class="lbl small" dy="5">q</tspan><tspan class="lbl" dy="-5" dx="2">r</tspan></text>
<text x="425" y="40" class="s4" text-anchor="middle"><tspan class="num">log</tspan><tspan class="lbl small" dy="5">r</tspan><tspan class="lbl" dy="-5" dx="2">b</tspan></text>
<path d="M44 86 Q260 158 474 88" class="hl arrow s5"/>
<text x="260" y="146" class="tB s5" text-anchor="middle"><tspan class="num">log</tspan><tspan class="lbl small" dy="5">a</tspan><tspan class="lbl" dy="-5" dx="2">b</tspan></text>
</svg>
:::
:::
:::

::: example উদাহরণ ২৭
দেখাও যে, $\dfrac1{\log_a(abc)}+\dfrac1{\log_b(abc)}+\dfrac1{\log_c(abc)}=1$।

::: sol
ধরি, $\log_a(abc)=x$, $\log_b(abc)=y$, $\log_c(abc)=z$। তাহলে
$$a^x=abc,\qquad b^y=abc,\qquad c^z=abc$$
$$\therefore\ a=(abc)^{\frac1x},\qquad b=(abc)^{\frac1y},\qquad c=(abc)^{\frac1z}$$
তিনটি গুণ করে,
$$\begin{aligned}
abc &= (abc)^{\frac1x}\cdot(abc)^{\frac1y}\cdot(abc)^{\frac1z} \\
(abc)^1 &= (abc)^{\frac1x+\frac1y+\frac1z}
\end{aligned}$$
হরে $x,y,z$ আছে বলে এগুলো শূন্য নয়, অর্থাৎ $abc\neq1$। তাই সূচক সমান করা যায়: $\dfrac1x+\dfrac1y+\dfrac1z=1$।

অর্থাৎ $\dfrac1{\log_a(abc)}+\dfrac1{\log_b(abc)}+\dfrac1{\log_c(abc)}=1$ **(দেখানো হলো)**

**বিকল্প (আরও ছোট):** $\log_a b=\dfrac1{\log_b a}$ ব্যবহার করে, $abc=m$ ধরলে
$$\begin{aligned}
\text{বামপক্ষ} &= \log_m a+\log_m b+\log_m c \\
&= \log_m(abc)=\log_m m=1
\end{aligned}$$
:::
:::

::: example উদাহরণ ২৮
$p=\log_a(bc)$, $q=\log_b(ca)$, $r=\log_c(ab)$ হলে দেখাও যে, $\dfrac1{p+1}+\dfrac1{q+1}+\dfrac1{r+1}=1$।

::: sol
$1$ কে $\log_a a$ লিখলে যোগটি একটি লগে মিশে যায়:
$$\begin{aligned}
p+1 &= \log_a(bc)+\log_a a=\log_a(abc) \\
q+1 &= \log_b(ca)+\log_b b=\log_b(abc) \\
r+1 &= \log_c(ab)+\log_c c=\log_c(abc)
\end{aligned}$$
সুতরাং
$$\begin{aligned}
\frac1{p+1}+\frac1{q+1}+\frac1{r+1} &= \frac1{\log_a(abc)}+\frac1{\log_b(abc)}+\frac1{\log_c(abc)} \\
&= 1 \qquad[\text{উদাহরণ ২৭}]
\end{aligned}$$
**(দেখানো হলো)**
:::
:::

::: tip $1$ কে লগ বানাও
লগের সাথে $1$ যোগ বা বিয়োগ থাকলে $1=\log_a a$ লেখো, ভিত্তিটি পাশের লগের সমান রেখে। $2$ থাকলে $2=\log_a a^2$।
:::

::: example উদাহরণ ২৯
$\dfrac{\log a}{y-z}=\dfrac{\log b}{z-x}=\dfrac{\log c}{x-y}$ হলে দেখাও যে, $a^xb^yc^z=1$।

::: sol
ধরি, প্রতিটি অনুপাত $=k$। তাহলে
$$\log a=k(y-z),\qquad \log b=k(z-x),\qquad \log c=k(x-y)$$
এখন $a^xb^yc^z$ এর লগ নিই:
$$\begin{aligned}
\log(a^xb^yc^z) &= x\log a+y\log b+z\log c \\
&= k\{x(y-z)+y(z-x)+z(x-y)\} \\
&= k(xy-zx+yz-xy+zx-yz) \\
&= 0=\log1
\end{aligned}$$
$\therefore a^xb^yc^z=1$ **(দেখানো হলো)**
:::
:::

::: warn একই অক্ষর, দুই কাজ
উদাহরণ ২৪-এ $k$ লগের ভিত্তি, তাই $k>0$ ও $k\neq1$। উদাহরণ ২৯-এ $k$ শুধু অনুপাতের মান — এটি ঋণাত্মকও হতে পারে। প্রশ্নে $k$ ভিত্তি হিসেবে থাকলে অনুপাতের জন্য অন্য অক্ষর (যেমন $m$) নাও।
:::
