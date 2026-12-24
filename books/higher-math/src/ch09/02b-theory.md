### মূলদ ভগ্নাংশ সূচক: $a^{\frac1n}$

::: concept সমান ধাপে গুণ
$1$ থেকে $8$-এ যেতে $8$ দিয়ে গুণ করতে হয়। কাজটি **তিনটি সমান ধাপে** করতে চাইলে প্রতি ধাপে কত দিয়ে গুণ করবে? উত্তর $2$, কারণ $2\times2\times2=8$। $8$ দিয়ে পুরো একবার গুণ মানে $8^1$, তাই তিন ভাগের এক ভাগ ধাপকে $8^{\frac13}$ বলা স্বাভাবিক। অর্থাৎ $8^{\frac13}=\sqrt[3]{8}=2$, আর দুই ধাপ গেলে $8^{\frac23}=4$।
:::

::: fig চিত্র: $8$ দিয়ে গুণকে তিনটি সমান ধাপে ভাঙা
<svg viewBox="0 0 490 184" width="440" class="anim">
<circle cx="50" cy="76" r="23" class="fillA sA s1"/>
<text x="50" y="82" class="num b s1" text-anchor="middle">1</text>
<text x="50" y="124" class="num s1" text-anchor="middle">8<tspan dy="-7" font-size="11">0</tspan></text>
<path d="M60 50 Q115.0 14 166 48" class="hl arrow s2"/>
<text x="115" y="22" class="num b tB s2" text-anchor="middle">×2</text>
<circle cx="180" cy="76" r="23" class="fillA sA s3"/>
<text x="180" y="82" class="num b s3" text-anchor="middle">2</text>
<text x="180" y="124" class="num s3" text-anchor="middle">8<tspan dy="-7" font-size="11">1/3</tspan></text>
<path d="M190 50 Q245.0 14 296 48" class="hl arrow s4"/>
<text x="245" y="22" class="num b tB s4" text-anchor="middle">×2</text>
<circle cx="310" cy="76" r="23" class="fillA sA s5"/>
<text x="310" y="82" class="num b s5" text-anchor="middle">4</text>
<text x="310" y="124" class="num s5" text-anchor="middle">8<tspan dy="-7" font-size="11">2/3</tspan></text>
<path d="M320 50 Q375.0 14 426 48" class="hl arrow s6"/>
<text x="375" y="22" class="num b tB s6" text-anchor="middle">×2</text>
<circle cx="440" cy="76" r="23" class="fillA sA s7"/>
<text x="440" y="82" class="num b s7" text-anchor="middle">8</text>
<text x="440" y="124" class="num s7" text-anchor="middle">8<tspan dy="-7" font-size="11">1</tspan></text>
<path d="M50 138 v12 H440 v-10" class="aux arrow s8"/>
<text x="245" y="170" class="num b tA s8" text-anchor="middle">×8</text>
</svg>
:::

::: formula সংজ্ঞা ৫
$a\in\mathbb{R}$ এবং $n\in\mathbb{N}$, $n>1$ হলে
$$a^{\frac1n}=\sqrt[n]{a}\qquad\text{যখন } a>0,\ \text{ অথবা } a<0 \text{ এবং } n \text{ বিজোড়}$$
:::

এ সংজ্ঞা নিয়ে তিনটি মন্তব্য:

::: cards সংজ্ঞা ৫ নিয়ে তিন কথা
- **কেন এই সংজ্ঞা?**
  $(a^m)^n=a^{mn}$ নিয়মটি ভগ্নাংশেও টিকতে হলে $\left(a^{\frac1n}\right)^n=a^{\frac nn}=a$ হতেই হবে। তাই $a^{\frac1n}$ অবশ্যই $a$-এর একটি $n$-তম মূল। মূল একাধিক হলে কোনটি? দ্বিধা এড়াতে মুখ্য মূলটি বেছে নেওয়া হয়েছে।
- **$a<0$, $n$ বিজোড়**
  সূত্র ৭ থেকে $a^{\frac1n}=\sqrt[n]{a}=-\sqrt[n]{\lvert a\rvert}=-\lvert a\rvert^{\frac1n}$ হয়। এই সূত্রেই মান বের করা হয়। যেমন $(-32)^{\frac15}=-2$ হয়।
- **মান সাধারণত অমূলদ**
  $a$ মূলদ হলেও $a^{\frac1n}$ বেশির ভাগ সময় অমূলদ, তখন আসন্ন মান ব্যবহার করি। যেমন $5^{\frac13}\approx1.710$ লিখি।
:::

### মূলদ ভগ্নাংশ সূচক: $a^{\frac mn}$

::: formula সংজ্ঞা ৬
$a>0$, $m\in\mathbb{Z}$ এবং $n\in\mathbb{N}$, $n>1$ হলে
$$a^{\frac mn}=\left(a^{\frac1n}\right)^m$$
সংজ্ঞা ৫ ও সূত্র ৮ মিলিয়ে
$$a^{\frac mn}=\left(\sqrt[n]{a}\right)^m=\sqrt[n]{a^m}$$
:::

মনে রাখো: ভগ্নাংশ সূচকের **হর** বলে কততম মূল, **লব** বলে কত ঘাত।

::: steps $a^{\frac mn}$-এর মান বের করার ধাপ
1. **চিহ্ন দেখো:** সূচক ঋণাত্মক হলে ভিত্তি উল্টে সূচক ধনাত্মক করো: $\left(\frac ab\right)^{-r}=\left(\frac ba\right)^{r}$।
2. **মূল নাও:** হর $n$ দেখে ভিত্তির $n$-তম মূল বের করো।
3. **ঘাত নাও:** পাওয়া ছোটো সংখ্যাটিকে লব $m$ ঘাতে তোলো।
:::

::: example বাড়তি উদাহরণ ৪
মান নির্ণয় করো: (ক) $16^{\frac34}$ (খ) $27^{-\frac23}$ (গ) $\left(\dfrac{25}{49}\right)^{-\frac32}$ (ঘ) $(-32)^{\frac15}$

::: sol
**(ক)** $16^{\frac34}=\left(\sqrt[4]{16}\right)^3=2^3=8$

**(খ)** $27^{-\frac23}=\dfrac{1}{27^{\frac23}}=\dfrac{1}{\left(\sqrt[3]{27}\right)^2}=\dfrac{1}{3^2}=\dfrac19$

**(গ)** $\left(\dfrac{25}{49}\right)^{-\frac32}=\left(\dfrac{49}{25}\right)^{\frac32}=\left(\sqrt{\dfrac{49}{25}}\right)^3=\left(\dfrac75\right)^3=\dfrac{343}{125}$

**(ঘ)** $n=5$ বিজোড়, তাই সংজ্ঞা ৫ খাটে: $(-32)^{\frac15}=-32^{\frac15}=-\sqrt[5]{2^5}=-2$

**উত্তর:** (ক) $8$ (খ) $\dfrac19$ (গ) $\dfrac{343}{125}$ (ঘ) $-2$
:::
:::

### ভগ্নাংশের চেহারা বদলালেও মান বদলায় না

::: formula দ্রষ্টব্য
$a>0$; $m,p\in\mathbb{Z}$; $n,q\in\mathbb{N}$; $n>1$, $q>1$ এবং $\dfrac mn=\dfrac pq$ হলে সূত্র ৯ থেকে
$$a^{\frac mn}=a^{\frac pq}$$
তাই $a>0$ হলে **প্রত্যেক মূলদ সংখ্যা** $r\in\mathbb{Q}$-এর জন্য $a^r$-এর অর্থ আছে, এবং $r$-কে যে সমতুল ভগ্নাংশেই লেখো, $a^r$ একই থাকে।
:::

যেমন $\frac23=\frac46$, আর $8^{\frac23}=\left(\sqrt[3]{8}\right)^2=4$ এবং $8^{\frac46}=\sqrt[6]{8^4}=\sqrt[6]{4096}=4$।

(পাঠ্যবইয়ের ২০০ পৃষ্ঠায় এই দ্রষ্টব্যে "$q\in\mathbb{Z}$, $n>1$" ছাপা আছে; সূত্র ৯ অনুযায়ী হবে $q\in\mathbb{N}$, $q>1$।)

::: warn ঋণাত্মক ভিত্তিতে $\frac mn$ সূচক কেন নেই
$\frac13=\frac26$। এখন $(-8)^{\frac13}=\sqrt[3]{-8}=-2$, কিন্তু $(-8)^{\frac26}$-কে $\sqrt[6]{(-8)^2}=\sqrt[6]{64}$ ধরলে পাওয়া যায় $+2$। একই সূচকে দুই রকম মান! এই গোলমাল এড়াতেই সংজ্ঞা ৬-এ $a>0$ শর্ত।
:::

::: compare কোন সূচকে ভিত্তি কেমন হতে পারে
| সূচক | অর্থ | ভিত্তির শর্ত |
|---|---|---|
| $n\in\mathbb{N}$ | $a\cdot a\cdots a$ ($n$ বার) | যেকোনো $a\in\mathbb{R}$ |
| $0$ | $a^0=1$ | $a\neq0$ |
| $-n$ | $\dfrac{1}{a^n}$ | $a\neq0$ |
| $\dfrac1n$ | $\sqrt[n]{a}$ | $a>0$; অথবা $a<0$ ও $n$ বিজোড় |
| $\dfrac mn$ | $\left(\sqrt[n]{a}\right)^m$ | $a>0$ |
:::

### মূলদ সূচকের সূত্র

পূর্ণসাংখ্যিক সূচকের জন্য শেখা সূত্র ৬-এর নিয়মগুলো ভগ্নাংশ সূচকেও হুবহু চলে। শুধু ভিত্তি **ধনাত্মক** হতে হবে।

::: formula সূত্র ১০
$a>0$, $b>0$ এবং $r,s\in\mathbb{Q}$ হলে

**(ক)** $a^r\cdot a^s=a^{r+s}$

**(খ)** $\dfrac{a^r}{a^s}=a^{r-s}$

**(গ)** $(a^r)^s=a^{rs}$

**(ঘ)** $(ab)^r=a^r b^r$

**(ঙ)** $\left(\dfrac ab\right)^r=\dfrac{a^r}{b^r}$
:::

(ক)-এর যুক্তিই পাঠ্যবইয়ের উদাহরণ ৮। কৌশলটি ভগ্নাংশ যোগের মতো: আগে হর সমান করো।

::: example উদাহরণ ৮
দেখাও যে, $a^{\frac mn}\cdot a^{\frac pq}=a^{\frac mn+\frac pq}$, যেখানে $a>0$; $m,p\in\mathbb{Z}$; $n,q\in\mathbb{N}$; $n>1$, $q>1$।

::: sol
সাধারণ হর $nq$ নিলে $\dfrac mn=\dfrac{mq}{nq}$ এবং $\dfrac pq=\dfrac{np}{nq}$।

$$\begin{aligned}
a^{\frac mn}\cdot a^{\frac pq} &= a^{\frac{mq}{nq}}\cdot a^{\frac{np}{nq}} && [\text{সমতুল ভগ্নাংশ}] \\
&= \left(a^{\frac{1}{nq}}\right)^{mq}\cdot\left(a^{\frac{1}{nq}}\right)^{np} && [\text{সংজ্ঞা ৬}] \\
&= \left(a^{\frac{1}{nq}}\right)^{mq+np} && [mq,\,np \text{ পূর্ণসংখ্যা, সূত্র ৬}] \\
&= a^{\frac{mq+np}{nq}} && [\text{সংজ্ঞা ৬}] \\
&= a^{\frac{mq}{nq}+\frac{np}{nq}} \\
&= a^{\frac mn+\frac pq}
\end{aligned}$$

**(দেখানো হলো)**

সংখ্যায়: $2^{\frac12}\cdot2^{\frac13}=2^{\frac36}\cdot2^{\frac26}=2^{\frac56}$।
:::
:::

**বাকি সূত্রগুলো কেন সত্য** ($r=\frac mn$, $s=\frac pq$ ধরে; প্রমাণগুলো পাঠ্যবইয়ে নেই, বোঝার জন্য দেওয়া হলো):

- **(খ)** (ক) থেকে $a^{r-s}\cdot a^s=a^{(r-s)+s}=a^r$। উভয় পক্ষকে $a^s$ দিয়ে ভাগ করলেই $a^{r-s}=\dfrac{a^r}{a^s}$।
- **(গ)** ধরি $c=a^{\frac{1}{nq}}$, তাহলে $c>0$ ও $a=c^{nq}$। এখন $a^{\frac mn}=\left(\sqrt[n]{(c^q)^n}\right)^m=c^{qm}=(c^m)^q$। এর মুখ্য $q$-তম মূল হলো $c^m$; তাই $\left(a^{\frac mn}\right)^{\frac pq}=(c^m)^p=c^{mp}=a^{\frac{mp}{nq}}=a^{rs}$।
- **(ঘ)** $\left(a^{\frac1n}b^{\frac1n}\right)^n=ab$ এবং $a^{\frac1n}b^{\frac1n}>0$, তাই $(ab)^{\frac1n}=a^{\frac1n}b^{\frac1n}$। দুই পক্ষকে $m$ ঘাতে তুললে $(ab)^r=a^rb^r$।
- **(ঙ)** (ঘ) থেকে $\left(\dfrac ab\right)^r\cdot b^r=\left(\dfrac ab\cdot b\right)^r=a^r$। এবার $b^r$ দিয়ে ভাগ করো।

(ক) ও (ঘ) বারবার প্রয়োগ করলে যেকোনো সংখ্যক গুণনীয়কের জন্য পাওয়া যায়:

::: formula অনুসিদ্ধান্ত ২
**(ক)** $a>0$ এবং $r_1,r_2,\ldots,r_k\in\mathbb{Q}$ হলে
$$a^{r_1}\cdot a^{r_2}\cdot a^{r_3}\cdots a^{r_k}=a^{r_1+r_2+r_3+\cdots+r_k}$$

**(খ)** $a_1>0,\ a_2>0,\ \ldots,\ a_n>0$ এবং $r\in\mathbb{Q}$ হলে
$$(a_1\cdot a_2\cdots a_n)^r=a_1^r\cdot a_2^r\cdots a_n^r$$
:::

::: example বাড়তি উদাহরণ ৫
সরল করো ($x>0$, $y>0$): (ক) $2^{\frac12}\cdot2^{\frac13}\cdot2^{\frac16}$ (খ) $\dfrac{x^{\frac34}\cdot x^{\frac16}}{x^{-\frac{1}{12}}}$ (গ) $\left(\dfrac{32x^{10}}{y^5}\right)^{\frac25}$ (ঘ) $2^{\frac12}\cdot3^{\frac12}\cdot6^{\frac12}$

::: sol
**(ক)** ভিত্তি একই, তাই সূচক যোগ (অনুসিদ্ধান্ত ২ক):
$$2^{\frac12+\frac13+\frac16}=2^{\frac{3+2+1}{6}}=2^1=2$$

**(খ)** গুণে সূচক যোগ, ভাগে সূচক বিয়োগ:
$$x^{\frac34+\frac16-\left(-\frac1{12}\right)}=x^{\frac{9+2+1}{12}}=x^1=x$$

**(গ)** প্রতিটি গুণনীয়কে সূচকটি বসাই:
$$\begin{aligned}
\left(\frac{32x^{10}}{y^5}\right)^{\frac25} &= \frac{(2^5)^{\frac25}\cdot(x^{10})^{\frac25}}{(y^5)^{\frac25}} && [\text{সূত্র ১০ (ঘ), (ঙ)}] \\
&= \frac{2^{2}\cdot x^{4}}{y^{2}} && [\text{সূত্র ১০ (গ)}] \\
&= \frac{4x^4}{y^2}
\end{aligned}$$

**(ঘ)** সূচক একই, তাই ভিত্তি গুণ (অনুসিদ্ধান্ত ২খ):
$$(2\cdot3\cdot6)^{\frac12}=36^{\frac12}=6$$

**উত্তর:** (ক) $2$ (খ) $x$ (গ) $\dfrac{4x^4}{y^2}$ (ঘ) $6$
:::
:::

::: warn যোগের ওপর সূচক ভাগ হয় না
$a>0$, $b>0$ হলে $(a+b)^{\frac12}\neq a^{\frac12}+b^{\frac12}$। যেমন $(9+16)^{\frac12}=25^{\frac12}=5$, কিন্তু $9^{\frac12}+16^{\frac12}=3+4=7$। সূত্র ১০ (ঘ) ও (ঙ) কেবল **গুণ ও ভাগের** জন্য।
:::

### কয়েকটি প্রয়োজনীয় তথ্য

সূচক-সমীকরণ সমাধানের শেষ ধাপে প্রায় সব সময় নিচের চারটির কোনো একটি লাগে।

::: formula সূচক-সমীকরণের চার তথ্য
**(i)** $a^x=1$, যেখানে $a>0$ এবং $a\neq1$ হলে $x=0$

**(ii)** $a^x=1$, যেখানে $a>0$ এবং $x\neq0$ হলে $a=1$

**(iii)** $a^x=a^y$, যেখানে $a>0$ এবং $a\neq1$ হলে $x=y$

**(iv)** $a^x=b^x$, যেখানে $\dfrac ab>0$ এবং $x\neq0$ হলে $a=b$
:::

::: fig চিত্র: $y=2^x$, $y=\left(\frac12\right)^x$ এবং $y=1^x=1$
<svg viewBox="0 0 460 250" width="440" class="anim">
<line x1="74" y1="30" x2="74" y2="226" class="grid"/>
<line x1="126" y1="30" x2="126" y2="226" class="grid"/>
<line x1="178" y1="30" x2="178" y2="226" class="grid"/>
<line x1="282" y1="30" x2="282" y2="226" class="grid"/>
<line x1="334" y1="30" x2="334" y2="226" class="grid"/>
<line x1="386" y1="30" x2="386" y2="226" class="grid"/>
<line x1="60" y1="188" x2="400" y2="188" class="grid"/>
<line x1="60" y1="156" x2="400" y2="156" class="grid"/>
<line x1="60" y1="124" x2="400" y2="124" class="grid"/>
<line x1="60" y1="92" x2="400" y2="92" class="grid"/>
<line x1="60" y1="60" x2="400" y2="60" class="grid"/>
<line x1="50" y1="220" x2="412" y2="220" class="axis arrow"/>
<line x1="230" y1="240" x2="230" y2="22" class="axis arrow"/>
<text x="418" y="238" class="lbl" text-anchor="end">x</text>
<text x="216" y="30" class="lbl" text-anchor="middle">y</text>
<text x="74" y="238" class="num small" text-anchor="middle">−3</text>
<text x="126" y="238" class="num small" text-anchor="middle">−2</text>
<text x="178" y="238" class="num small" text-anchor="middle">−1</text>
<text x="282" y="238" class="num small" text-anchor="middle">1</text>
<text x="334" y="238" class="num small" text-anchor="middle">2</text>
<text x="386" y="238" class="num small" text-anchor="middle">3</text>
<text x="220" y="238" class="num small" text-anchor="middle">0</text>
<polyline points="63.6,216.5 68.5,216.3 73.5,216.0 78.4,215.8 83.4,215.5 88.3,215.2 93.3,214.8 98.2,214.5 103.2,214.1 108.1,213.7 113.1,213.3 118.0,212.8 123.0,212.3 127.9,211.8 132.9,211.2 137.8,210.6 142.8,210.0 147.7,209.3 152.7,208.6 157.6,207.8 162.6,207.0 167.5,206.1 172.5,205.1 177.4,204.1 182.4,203.0 187.3,201.9 192.3,200.6 197.2,199.3 202.2,197.9 207.1,196.4 212.1,194.8 217.0,193.1 222.0,191.2 226.9,189.3 231.9,187.2 236.8,184.9 241.8,182.6 246.7,180.0 251.7,177.3 256.6,174.4 261.6,171.3 266.5,167.9 271.5,164.4 276.4,160.6 281.4,156.5 286.3,152.2 291.3,147.6 296.2,142.6 301.2,137.4 306.1,131.7 311.1,125.7 316.0,119.3 321.0,112.4 325.9,105.1 330.9,97.2 335.8,88.9 340.8,79.9 345.7,70.4 350.7,60.1 355.6,49.2 360.6,37.6" pathLength="1" class="draw s1 sA thick"/>
<text x="366" y="53.6" class="num tA s1" text-anchor="start">y = 2<tspan dy="-7" font-size="11">x</tspan></text>
<polyline points="99.4,37.6 104.4,49.2 109.3,60.1 114.3,70.4 119.2,79.9 124.2,88.9 129.1,97.2 134.1,105.1 139.0,112.4 144.0,119.3 148.9,125.7 153.9,131.7 158.8,137.4 163.8,142.6 168.7,147.6 173.7,152.2 178.6,156.5 183.6,160.6 188.5,164.4 193.5,167.9 198.4,171.3 203.4,174.4 208.3,177.3 213.3,180.0 218.2,182.6 223.2,184.9 228.1,187.2 233.1,189.3 238.0,191.2 243.0,193.1 247.9,194.8 252.9,196.4 257.8,197.9 262.8,199.3 267.7,200.6 272.7,201.9 277.6,203.0 282.6,204.1 287.5,205.1 292.5,206.1 297.4,207.0 302.4,207.8 307.3,208.6 312.3,209.3 317.2,210.0 322.2,210.6 327.1,211.2 332.1,211.8 337.0,212.3 342.0,212.8 346.9,213.3 351.9,213.7 356.8,214.1 361.8,214.5 366.7,214.8 371.7,215.2 376.6,215.5 381.6,215.8 386.5,216.0 391.5,216.3 396.4,216.5" pathLength="1" class="draw s2 sC thick"/>
<text x="94" y="53.6" class="num tC s2" text-anchor="end">y = (½)<tspan dy="-7" font-size="11">x</tspan></text>
<line x1="60" y1="188" x2="400" y2="188" pathLength="1" class="draw hl s3"/>
<text x="404" y="193" class="num tB s3" text-anchor="start">y = 1</text>
<circle cx="230" cy="188" r="4" class="dot s4"/>
<text x="236" y="212" class="num small s4" text-anchor="start">(0, 1)</text>
<line x1="60" y1="92" x2="400" y2="92" class="dash aux s5"/>
<text x="404" y="97" class="num tA s5" text-anchor="start">y = 4</text>
<circle cx="334" cy="92" r="4" class="dot s6"/>
<circle cx="126" cy="92" r="4" class="dot s6"/>
<line x1="334" y1="92" x2="334" y2="220" class="dash thin s6"/>
<line x1="126" y1="92" x2="126" y2="220" class="dash thin s6"/>
</svg>
:::

ছবিতে দেখো: ভিত্তি $1$ না হলে বক্ররেখা কেবল ওঠে অথবা কেবল নামে। তাই $y=1$ রেখাকে শুধু $x=0$-তে ছেদ করে (তথ্য i), আর একই উচ্চতায় দুবার যায় না (তথ্য iii)। ভিত্তি $1$ হলে রেখাটি সমতল, তখন $x$ যেকোনো মান হতে পারে।

**যুক্তি দিয়ে দেখি:**

- **(i)** $a>1$ হলে ধনাত্মক $x=\frac mn$-এ $a^x=\left(\sqrt[n]{a}\right)^m>1$ (কারণ $\sqrt[n]{a}>1$), এবং ঋণাত্মক $x$-এ $a^x=\dfrac{1}{a^{-x}}<1$। $0<a<1$ হলে উল্টোটা ঘটে। কোনো ক্ষেত্রেই $x\neq0$ হলে $a^x=1$ হয় না। তাই $x=0$।
- **(ii)** $x\neq0$ বলে উভয় পক্ষকে $\dfrac1x$ ঘাতে তোলা যায়: $a=\left(a^x\right)^{\frac1x}=1^{\frac1x}=1$।
- **(iii)** $a^y$ দিয়ে ভাগ করলে $a^{x-y}=1$। (i) থেকে $x-y=0$, অর্থাৎ $x=y$।
- **(iv)** $b^x$ দিয়ে ভাগ করলে $\left(\dfrac ab\right)^x=1$, যেখানে $\dfrac ab>0$ ও $x\neq0$। (ii) থেকে $\dfrac ab=1$, অর্থাৎ $a=b$।

::: warn শর্ত ভুলে গেলে কী হয়
- $1^3=1^7$, অথচ $3\neq7$। তাই (iii)-এ $a\neq1$ চাই।
- $2^0=5^0$, অথচ $2\neq5$। তাই (iv)-এ $x\neq0$ চাই।
- $2^2=(-2)^2$, অথচ $2\neq-2$। তাই (iv)-এ $\dfrac ab>0$ চাই।
:::

::: example বাড়তি উদাহরণ ৬
সমাধান করো: (ক) $5^{2x-6}=1$ (খ) $4^x=8$ (গ) $p>0$ হলে $p^{\frac34}=1$ (ঘ) $2x-1>0$ হলে $(2x-1)^{\frac23}=5^{\frac23}$

::: sol
**(ক)** ভিত্তি $5>0$, $5\neq1$। তথ্য (i) থেকে
$$2x-6=0 \quad\Rightarrow\quad x=3$$

**(খ)** দুই পক্ষকে একই ভিত্তিতে আনি:
$$\begin{aligned}
4^x &= 8 \\
\text{বা, } (2^2)^x &= 2^3 \\
\text{বা, } 2^{2x} &= 2^3 \\
\text{বা, } 2x &= 3 \qquad [\text{তথ্য (iii)}] \\
\therefore x &= \frac32
\end{aligned}$$
যাচাই: $4^{\frac32}=\left(\sqrt4\right)^3=8$।

**(গ)** সূচক $\frac34\neq0$ এবং $p>0$। তথ্য (ii) থেকে $p=1$।

**(ঘ)** সূচক একই, $\frac23\neq0$ এবং $\dfrac{2x-1}{5}>0$। তথ্য (iv) থেকে
$$2x-1=5 \quad\Rightarrow\quad x=3$$

**উত্তর:** (ক) $x=3$ (খ) $x=\dfrac32$ (গ) $p=1$ (ঘ) $x=3$
:::
:::

::: tip কোন তথ্যটি লাগাবে
ভিত্তি একই হলে **সূচক সমান করো** (iii); সূচক একই হলে **ভিত্তি সমান করো** (iv); এক পাশে $1$ থাকলে (i) বা (ii)। তাই প্রথম কাজ সব সময় একটাই: দুই পক্ষে একই ভিত্তি অথবা একই সূচক আনা।
:::
