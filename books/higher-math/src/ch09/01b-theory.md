### সূত্র ৪ ও সূত্র ৫: ঘাতের ঘাত, গুণফলের ঘাত

::: concept সারি গোনো, জোড়া বাঁধো
**ঘাতের ঘাত:** $(a^3)^4$ মানে $a^3$ কে $4$ বার গুণ। চারটি সারি, প্রতি সারিতে $3$ টি $a$; মোট $3\times4=12$ টি $a$। তাই সূচক **গুণ** হয়।

**গুণফলের ঘাত:** $(ab)^3=(ab)(ab)(ab)$। সব $a$ এক দিকে, সব $b$ অন্য দিকে সাজালে $(aaa)(bbb)=a^3b^3$। ঘাতটি **প্রতিটি উৎপাদকের** ওপর পড়ে।
:::

::: fig চিত্র: $(a^3)^4=a^{3\times4}=a^{12}$
<svg viewBox="0 0 360 186" width="350" class="anim">
<rect x="70" y="20" width="34" height="32" rx="4" class="fillA sA s1"/>
<text x="87" y="42" class="lbl s1" text-anchor="middle">a</text>
<rect x="110" y="20" width="34" height="32" rx="4" class="fillA sA s1"/>
<text x="127" y="42" class="lbl s1" text-anchor="middle">a</text>
<rect x="150" y="20" width="34" height="32" rx="4" class="fillA sA s1"/>
<text x="167" y="42" class="lbl s1" text-anchor="middle">a</text>
<text x="52" y="42" class="lbl s1" text-anchor="middle">a³</text>
<rect x="70" y="60" width="34" height="32" rx="4" class="fillB sB s2"/>
<text x="87" y="82" class="lbl s2" text-anchor="middle">a</text>
<rect x="110" y="60" width="34" height="32" rx="4" class="fillB sB s2"/>
<text x="127" y="82" class="lbl s2" text-anchor="middle">a</text>
<rect x="150" y="60" width="34" height="32" rx="4" class="fillB sB s2"/>
<text x="167" y="82" class="lbl s2" text-anchor="middle">a</text>
<text x="52" y="82" class="lbl s2" text-anchor="middle">a³</text>
<rect x="70" y="100" width="34" height="32" rx="4" class="fillC sC s3"/>
<text x="87" y="122" class="lbl s3" text-anchor="middle">a</text>
<rect x="110" y="100" width="34" height="32" rx="4" class="fillC sC s3"/>
<text x="127" y="122" class="lbl s3" text-anchor="middle">a</text>
<rect x="150" y="100" width="34" height="32" rx="4" class="fillC sC s3"/>
<text x="167" y="122" class="lbl s3" text-anchor="middle">a</text>
<text x="52" y="122" class="lbl s3" text-anchor="middle">a³</text>
<rect x="70" y="140" width="34" height="32" rx="4" class="fillD sD s4"/>
<text x="87" y="162" class="lbl s4" text-anchor="middle">a</text>
<rect x="110" y="140" width="34" height="32" rx="4" class="fillD sD s4"/>
<text x="127" y="162" class="lbl s4" text-anchor="middle">a</text>
<rect x="150" y="140" width="34" height="32" rx="4" class="fillD sD s4"/>
<text x="167" y="162" class="lbl s4" text-anchor="middle">a</text>
<text x="52" y="162" class="lbl s4" text-anchor="middle">a³</text>
<path d="M192 20 h8 v152 h-8" class="thin s5"/>
<text x="212" y="92" class="bn s5" text-anchor="start">4 টি সারি,</text>
<text x="212" y="114" class="bn s5" text-anchor="start">প্রতি সারিতে 3 টি a</text>
<text x="212" y="140" class="bn b tB s5" text-anchor="start">মোট 4 × 3 = 12 টি</text>
</svg>
:::

::: formula সূত্র ৪
$a\in R$ এবং $m, n\in N$ হলে $\qquad (a^m)^n=a^{mn}$
:::

::: formula সূত্র ৫
$a, b\in R$ এবং $n\in N$ হলে $\qquad (a\cdot b)^n=a^n\cdot b^n$
:::

দুটি সূত্রেরই আরোহ প্রমাণ এই অংশের শেষে কাজের (ক) ও (খ)-তে পুরোটা দেওয়া আছে।

::: warn
- $a^m\cdot a^n$ এ সূচক **যোগ**, $(a^m)^n$ এ সূচক **গুণ**: $2^3\cdot2^2=2^5=32$ কিন্তু $(2^3)^2=2^6=64$।
- $(2^3)^2\neq2^{3^2}$। ডান দিকেরটিতে আগে $3^2=9$, তারপর $2^9=512$।
- $(a+b)^n$ সাধারণত $a^n+b^n$ এর সমান নয়: $(1+2)^2=9$ কিন্তু $1^2+2^2=5$। সূত্র ৫ শুধু গুণফলের জন্য, যোগফলের জন্য নয়।
- $(2a)^3=8a^3$, $2a^3$ নয়; $2$ এর ওপরেও ঘাত পড়ে।
:::

::: example উদাহরণ ১
সূচকের সূত্র ব্যবহার করে সরল করো:

(ক) $2^5\cdot2^6$  (খ) $\dfrac{3^5}{3^3}$  (গ) $\dfrac{3^3}{3^5}$  (ঘ) $\left(\dfrac54\right)^3$&emsp;(ঙ) $(4^2)^7$&emsp;(চ) $(a^2b^3)^5$

::: sol
**(ক)** একই ভিত্তির গুণ, সূচক যোগ [সূত্র ২]: $\ 2^5\cdot2^6=2^{5+6}=2^{11}$

**(খ)** একই ভিত্তির ভাগ, $5>3$ [সূত্র ৩]: $\ \dfrac{3^5}{3^3}=3^{5-3}=3^2$

**(গ)** এবার নিচের সূচক বড়ো, $3<5$ [সূত্র ৩]: $\ \dfrac{3^3}{3^5}=\dfrac1{3^{5-3}}=\dfrac1{3^2}$

**(ঘ)** সংজ্ঞা ২ থেকে তিনবার গুণ করি:
$$\left(\frac54\right)^3=\frac54\times\frac54\times\frac54=\frac{5\times5\times5}{4\times4\times4}=\frac{5^3}{4^3}$$

**(ঙ)** ঘাতের ঘাত, সূচক গুণ [সূত্র ৪]: $\ (4^2)^7=4^{2\times7}=4^{14}$

**(চ)** আগে সূত্র ৫, পরে সূত্র ৪:
$$(a^2b^3)^5=(a^2)^5\cdot(b^3)^5=a^{2\times5}\cdot b^{3\times5}=a^{10}b^{15}$$

**উত্তর:** (ক) $2^{11}$  (খ) $3^2$  (গ) $\dfrac1{3^2}$  (ঘ) $\dfrac{5^3}{4^3}$&emsp;(ঙ) $4^{14}$&emsp;(চ) $a^{10}b^{15}$
:::
:::

### শূন্য ও ঋণাত্মক পূর্ণসাংখ্যিক সূচক

::: concept সিঁড়ি বেয়ে নামো
$2^3=8,\ 2^2=4,\ 2^1=2$। সূচক এক কমলে মান অর্ধেক হয়, অর্থাৎ $2$ দিয়ে ভাগ হয়। একই নিয়মে আরও নামলে $2^0=2\div2=1$, তারপর $2^{-1}=\dfrac12$, তারপর $2^{-2}=\dfrac14$। শূন্য বা ঋণাত্মক সূচক তাই “শূন্য বার গুণ” নয়; এ হলো একই নিয়মে সিঁড়ি বেয়ে নামা।
:::

::: fig চিত্র: একই নিয়মে নামলে $2^0=1,\ 2^{-1}=\dfrac12,\ 2^{-2}=\dfrac14$
<svg viewBox="0 0 476 264" width="450" class="anim">
<rect x="16" y="38" width="64" height="46" rx="4" class="fillA sA s1"/>
<text x="48" y="58" class="num s1" text-anchor="middle">2<tspan dy="-6" font-size="75%">3</tspan></text>
<text x="48" y="77" class="num b s1" text-anchor="middle">= 8</text>
<rect x="92" y="68" width="64" height="46" rx="4" class="fillA sA s2"/>
<text x="124" y="88" class="num s2" text-anchor="middle">2<tspan dy="-6" font-size="75%">2</tspan></text>
<text x="124" y="107" class="num b s2" text-anchor="middle">= 4</text>
<path d="M82 54 H124 V65" class="thin arrow s2"/>
<text x="132" y="52" class="num tB small s2" text-anchor="start">÷2</text>
<rect x="168" y="98" width="64" height="46" rx="4" class="fillA sA s3"/>
<text x="200" y="118" class="num s3" text-anchor="middle">2<tspan dy="-6" font-size="75%">1</tspan></text>
<text x="200" y="137" class="num b s3" text-anchor="middle">= 2</text>
<path d="M158 84 H200 V95" class="thin arrow s3"/>
<text x="208" y="82" class="num tB small s3" text-anchor="start">÷2</text>
<rect x="244" y="128" width="64" height="46" rx="4" class="fillC sC s4"/>
<text x="276" y="148" class="num s4" text-anchor="middle">2<tspan dy="-6" font-size="75%">0</tspan></text>
<text x="276" y="167" class="num b s4" text-anchor="middle">= 1</text>
<path d="M234 114 H276 V125" class="thin arrow s4"/>
<text x="284" y="112" class="num tB small s4" text-anchor="start">÷2</text>
<rect x="320" y="158" width="64" height="46" rx="4" class="fillB sB s5"/>
<text x="352" y="178" class="num s5" text-anchor="middle">2<tspan dy="-6" font-size="75%">−1</tspan></text>
<text x="352" y="197" class="num b s5" text-anchor="middle">= ½</text>
<path d="M310 144 H352 V155" class="thin arrow s5"/>
<text x="360" y="142" class="num tB small s5" text-anchor="start">÷2</text>
<rect x="396" y="188" width="64" height="46" rx="4" class="fillB sB s6"/>
<text x="428" y="208" class="num s6" text-anchor="middle">2<tspan dy="-6" font-size="75%">−2</tspan></text>
<text x="428" y="227" class="num b s6" text-anchor="middle">= ¼</text>
<path d="M386 174 H428 V185" class="thin arrow s6"/>
<text x="436" y="172" class="num tB small s6" text-anchor="start">÷2</text>
<text x="40" y="254" class="bn" text-anchor="start">সূচক 1 কমলে মান 2 দিয়ে ভাগ হয়</text>
</svg>
:::

::: formula সংজ্ঞা ৩ ও ৪
$a\in R,\ a\neq0$ হলে

- **সংজ্ঞা ৩:** $a^0=1$
- **সংজ্ঞা ৪:** $a^{-n}=\dfrac1{a^n}$, যেখানে $n\in N$
:::

**সংজ্ঞাগুলো এমন কেন?** সূচকের ধারণা বড়ো করার সময় একটাই লক্ষ্য থাকে: মৌলিক সূত্র $a^m\cdot a^n=a^{m+n}$ যেন সব জায়গায় ঠিক থাকে।

- **$m=0$ বসালে:** $a^0\cdot a^n=a^{0+n}=a^n$ হতে হবে। দুই পক্ষকে $a^n$ দিয়ে ভাগ করলে $a^0=\dfrac{a^n}{a^n}=1$। অন্য কোনো মান নেওয়ার উপায় নেই।
- **$m=-n$ বসালে ($n\in N$):** $a^{-n}\cdot a^n=a^{-n+n}=a^0=1$ হতে হবে। তাই $a^{-n}=\dfrac1{a^n}$।

দুই জায়গাতেই $a$ এর ঘাত দিয়ে ভাগ করতে হয়; এজন্যই শর্ত $a\neq0$।

::: warn
- সূচক ঋণাত্মক হলেই মান ঋণাত্মক হয় **না**। $2^{-3}=\dfrac18$, $-8$ নয়।
- $0^0$ এবং $0^{-n}$ $(n\in N)$ অসংজ্ঞায়িত; সংজ্ঞা ৩ ও ৪ এ $a\neq0$।
- $(-6)^0=1$ কিন্তু $-6^0=-(6^0)=-1$।
:::

::: tip
ভগ্নাংশের ঋণাত্মক ঘাত নিতে ভগ্নাংশটি উল্টে দাও, সূচক ধনাত্মক হয়ে যাবে: $\left(\dfrac ab\right)^{-n}=\left(\dfrac ba\right)^n$ $(a, b\neq0)$। যেমন, $\left(\dfrac23\right)^{-3}=\left(\dfrac32\right)^3=\dfrac{27}8$।
:::

::: example উদাহরণ ২
মান নির্ণয় করো: (ক) $6^0$  (খ) $(-6)^0$  (গ) $7^{-1}$  (ঘ) $7^{-2}$&emsp;(ঙ) $10^{-1}$&emsp;(চ) $10^{-2}$

::: sol
**(ক)** $6\neq0$, তাই সংজ্ঞা ৩ থেকে $6^0=1$

**(খ)** ভিত্তি $-6\neq0$, তাই $(-6)^0=1$

**(গ)** সংজ্ঞা ৪ থেকে $7^{-1}=\dfrac1{7^1}=\dfrac17$

**(ঘ)** $7^{-2}=\dfrac1{7^2}=\dfrac1{49}$

**(ঙ)** $10^{-1}=\dfrac1{10}=0.1$

**(চ)** $10^{-2}=\dfrac1{10^2}=\dfrac1{100}=0.01$

**উত্তর:** (ক) $1$  (খ) $1$  (গ) $\dfrac17$  (ঘ) $\dfrac1{49}$&emsp;(ঙ) $0.1$&emsp;(চ) $\dfrac1{100}$
:::
:::

### সূত্রগুলো পূর্ণসংখ্যার জগতে

সূত্র ২ থেকে ৫ বলা হয়েছে শুধু ধনাত্মক পূর্ণসাংখ্যিক সূচকের জন্য। সংজ্ঞা ৩ ও ৪ যোগ হওয়ায় প্রশ্ন ওঠে: সূচক শূন্য বা ঋণাত্মক হলেও কি সূত্রগুলো চলে? উদাহরণ ৩ ও উদাহরণ ৪ থেকে উত্তরের শুরু। মূল কৌশল: **ধনাত্মক, শূন্য ও ঋণাত্মক সূচকের ক্ষেত্র আলাদা করো; ঋণাত্মক সূচককে $-k$ লিখে $(k\in N)$ সংজ্ঞা ৪ দিয়ে ধনাত্মক সূচকে ফেরো।**

::: example উদাহরণ ৩
$m, n\in N$ হলে $(a^m)^n=a^{mn}$, এটি সত্য ধরে নিয়ে দেখাও যে, $a\neq0,\ m\in N,\ n\in Z$ হলেও $(a^m)^n=a^{mn}$।

::: sol
দেখাতে হবে, $(a^m)^n=a^{mn}\ \cdots(1)$। $n\in Z$, তাই তিনটি ক্ষেত্র সম্ভব।

**ক্ষেত্র ১: $n>0$।** তখন $n\in N$; $(1)$ সত্য বলে ধরে নেওয়া আছে।

**ক্ষেত্র ২: $n=0$।** $a\neq0$ বলে $a^m\neq0$। তাই
$$\text{বামপক্ষ}=(a^m)^0=1,\qquad \text{ডানপক্ষ}=a^{m\cdot0}=a^0=1\qquad[\text{সংজ্ঞা ৩}]$$
সুতরাং $(1)$ সত্য।

**ক্ষেত্র ৩: $n<0$।** ধরি $n=-k$, যেখানে $k\in N$। তাহলে
$$\begin{aligned}
(a^m)^n&=(a^m)^{-k}\\
&=\frac1{(a^m)^k} &&[\text{সংজ্ঞা ৪}]\\
&=\frac1{a^{mk}} &&[m, k\in N,\ \text{ক্ষেত্র ১}]\\
&=a^{-mk} &&[\text{সংজ্ঞা ৪}]\\
&=a^{m(-k)}=a^{mn}
\end{aligned}$$
সুতরাং সকল $n\in Z$ এর জন্য $(1)$ সত্য। **(দেখানো হলো)**
:::
:::

::: example উদাহরণ ৪
দেখাও যে, সকল $m, n\in N$ এর জন্য $\dfrac{a^m}{a^n}=a^{m-n}$, যেখানে $a\neq0$।

::: sol
**ক্ষেত্র ১: $m>n$।** সূত্র ৩ থেকে সরাসরি $\dfrac{a^m}{a^n}=a^{m-n}$।

**ক্ষেত্র ২: $m<n$।** তখন $n-m\in N$।
$$\begin{aligned}
\frac{a^m}{a^n}&=\frac1{a^{n-m}} &&[\text{সূত্র ৩}]\\
&=a^{-(n-m)} &&[\text{সংজ্ঞা ৪}]\\
&=a^{m-n}
\end{aligned}$$

**ক্ষেত্র ৩: $m=n$।**
$$\frac{a^m}{a^n}=\frac{a^n}{a^n}=1=a^0=a^{m-n}\qquad[\text{সংজ্ঞা ৩};\ m-n=0]$$
তিন ক্ষেত্রেই $\dfrac{a^m}{a^n}=a^{m-n}$। **(দেখানো হলো)**
:::
:::

সূত্র ৩ এর দুই শাখা এবার মিলে এক লাইনের সূত্র হয়ে গেল; “কোন সূচকটি বড়ো” আর দেখতে হয় না।

::: cards এখন $a^n$ এর অর্থ জানা আছে সকল $n\in Z$ এর জন্য
- **$n$ ধনাত্মক**
  $a^n=a\cdot a\cdots a$ ($n$ টি); যেকোনো $a\in R$
- **$n$ শূন্য**
  $a^0=1$; শর্ত $a\neq0$
- **$n$ ঋণাত্মক**
  $n=-k$ হলে $a^{-k}=\dfrac1{a^k}$; শর্ত $a\neq0$
:::

::: formula সূত্র ৬: পূর্ণসাংখ্যিক সূচকের পাঁচ সূত্র
$a\neq0,\ b\neq0$ এবং $m, n\in Z$ হলে

- **(১)** $a^m\cdot a^n=a^{m+n}$
- **(২)** $\dfrac{a^m}{a^n}=a^{m-n}$
- **(৩)** $(a^m)^n=a^{mn}$
- **(৪)** $(ab)^n=a^nb^n$
- **(৫)** $\left(\dfrac ab\right)^n=\dfrac{a^n}{b^n}$
:::

**কেন সত্য (সংক্ষেপে):** ধনাত্মক সূচকের ফল জানা আছে। শূন্য সূচকে দুই পক্ষ মেলে $a^0=1$ থেকে। বাকি থাকে ঋণাত্মক সূচক; সেখানে $h, k\in N$ ধরে নাও।

| সূত্র ৬ | ঋণাত্মক সূচকের যুক্তি |
|:---|:---|
| (১) | নিচের কাজ (ঘ) ও তার পরের “মনে রাখো” বক্সে সব ক্ষেত্রের প্রমাণ আছে |
| (২) | (১) থেকে $a^{m-n}\cdot a^n=a^m$; দুই পক্ষকে $a^n$ দিয়ে ভাগ করো |
| (৪) | $(ab)^{-k}=\dfrac1{(ab)^k}=\dfrac1{a^kb^k}=a^{-k}b^{-k}$ |
| (৩) | $n<0$ এর প্রমাণ উদাহরণ ৩-এ। $m=-h$ হলে $a^{-h}\cdot a^h=1$; (৪) থেকে $(a^{-h})^n\cdot(a^h)^n=1^n=1$, তাই $(a^{-h})^n=\dfrac1{a^{hn}}=a^{-hn}$ |
| (৫) | (৪) থেকে $\left(\dfrac ab\right)^n\cdot b^n=\left(\dfrac ab\cdot b\right)^n=a^n$; দুই পক্ষকে $b^n$ দিয়ে ভাগ করো |

::: example অতিরিক্ত উদাহরণ: পাঁচ সূত্র একসঙ্গে
সরল করো: (ক) $4^{-2}\cdot8^3\cdot2^{-4}$  (খ) $\dfrac{2^{-3}\cdot6^2}{3\cdot2^{-2}}$  (গ) $\left(\dfrac{x^2y^{-1}}{x^{-1}y^2}\right)^{-2}$, যেখানে $x, y\neq0$

::: sol
**(ক)** $4=2^2$ ও $8=2^3$; সবগুলোকে ভিত্তি $2$ এ আনি:
$$\begin{aligned}
4^{-2}\cdot8^3\cdot2^{-4}&=(2^2)^{-2}\cdot(2^3)^3\cdot2^{-4}\\
&=2^{-4}\cdot2^9\cdot2^{-4}\\
&=2^{-4+9-4}=2^1=2
\end{aligned}$$

**(খ)** $6^2=(2\cdot3)^2=2^2\cdot3^2$ বসিয়ে একই ভিত্তিগুলো একত্র করি:
$$\begin{aligned}
\frac{2^{-3}\cdot6^2}{3\cdot2^{-2}}&=\frac{2^{-3}\cdot2^2\cdot3^2}{3^1\cdot2^{-2}}\\
&=2^{-3+2-(-2)}\cdot3^{2-1}\\
&=2^1\cdot3^1=6
\end{aligned}$$

**(গ)** আগে বন্ধনীর ভেতরটা সরল করি:
$$\begin{aligned}
\left(\frac{x^2y^{-1}}{x^{-1}y^2}\right)^{-2}&=\left(x^{2-(-1)}\cdot y^{-1-2}\right)^{-2}\\
&=(x^3y^{-3})^{-2}\\
&=x^{-6}y^6=\frac{y^6}{x^6}
\end{aligned}$$

**উত্তর:** (ক) $2$  (খ) $6$  (গ) $\dfrac{y^6}{x^6}$
:::
:::

::: steps সূচকের যেকোনো সরলীকরণে
1. **ভিত্তি ভাঙো:** $4, 6, 8, 12$ এর মতো ভিত্তিকে মৌলিক সংখ্যার ঘাতে লেখো।
2. **বন্ধনী খোলো:** সূত্র ৬ এর (৩), (৪) ও (৫) দিয়ে বাইরের ঘাত ভেতরে নাও।
3. **একত্র করো:** একই ভিত্তির গুণে সূচক যোগ, ভাগে বিয়োগ।
4. **শেষ রূপ দাও:** দরকার হলে সংজ্ঞা ৪ দিয়ে ঋণাত্মক সূচক সরাও।
:::

### কাজ: সূত্রগুলোর প্রমাণ

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৯৮) (ক)
গাণিতিক আরোহ পদ্ধতিতে দেখাও যে, $(a^m)^n=a^{mn}$, যেখানে $a\in R$ এবং $n\in N$।

::: sol
এখানে $m\in N$ [সূত্র ৪]। $m$ স্থির রেখে $n$ কে চলক ধরি:
$$(a^m)^n=a^{mn}\qquad\cdots(1)$$

**ধাপ ১:** $n=1$ হলে, বামপক্ষ $=(a^m)^1=a^m$ এবং ডানপক্ষ $=a^{m\cdot1}=a^m$। সুতরাং $(1)$ সত্য।

**ধাপ ২:** ধরি, $n=k$ এর জন্য $(1)$ সত্য; অর্থাৎ $(a^m)^k=a^{mk}$।

**ধাপ ৩:** $n=k+1$ হলে,
$$\begin{aligned}
(a^m)^{k+1}&=(a^m)^k\cdot a^m &&[\text{সূত্র ১, ভিত্তি } a^m]\\
&=a^{mk}\cdot a^m &&[\text{আরোহ কল্পনা}]\\
&=a^{mk+m} &&[\text{সূত্র ২}]\\
&=a^{m(k+1)}
\end{aligned}$$
অর্থাৎ $n=k+1$ এর জন্যও $(1)$ সত্য। সুতরাং আরোহ পদ্ধতি অনুযায়ী সকল $n\in N$ এর জন্য $(a^m)^n=a^{mn}$। **(দেখানো হলো)**
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৯৮) (খ)
গাণিতিক আরোহ পদ্ধতিতে দেখাও যে, $(a\cdot b)^n=a^n\cdot b^n$, যেখানে $a, b\in R$ এবং $n\in N$।

::: sol
ধরি, $\ (a\cdot b)^n=a^n\cdot b^n\ \cdots(1)$

**ধাপ ১:** $n=1$ হলে, বামপক্ষ $=(ab)^1=ab$ এবং ডানপক্ষ $=a^1\cdot b^1=ab$। সুতরাং $(1)$ সত্য।

**ধাপ ২:** ধরি, $n=k$ এর জন্য $(1)$ সত্য; অর্থাৎ $(ab)^k=a^kb^k$।

**ধাপ ৩:** $n=k+1$ হলে,
$$\begin{aligned}
(ab)^{k+1}&=(ab)^k\cdot(ab) &&[\text{সূত্র ১}]\\
&=(a^kb^k)\cdot(ab) &&[\text{আরোহ কল্পনা}]\\
&=(a^k\cdot a)\cdot(b^k\cdot b) &&[\text{গুণের বিনিময় ও সহযোজন বিধি}]\\
&=a^{k+1}\cdot b^{k+1} &&[\text{সূত্র ১}]
\end{aligned}$$
অর্থাৎ $n=k+1$ এর জন্যও $(1)$ সত্য। সুতরাং সকল $n\in N$ এর জন্য $(ab)^n=a^nb^n$। **(দেখানো হলো)**
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৯৮) (গ)
গাণিতিক আরোহ পদ্ধতিতে দেখাও যে, $\left(\dfrac1a\right)^n=\dfrac1{a^n}$, যেখানে $a>0$ এবং $n\in N$।

অতঃপর $(ab)^n=a^nb^n$ সূত্র ব্যবহার করে দেখাও যে, $\left(\dfrac ab\right)^n=\dfrac{a^n}{b^n}$, যেখানে $a, b\in R,\ b>0$ এবং $n\in N$।

::: sol
**প্রথম অংশ।** ধরি, $\ \left(\dfrac1a\right)^n=\dfrac1{a^n}\ \cdots(1)$

**ধাপ ১:** $n=1$ হলে, বামপক্ষ $=\left(\dfrac1a\right)^1=\dfrac1a$ এবং ডানপক্ষ $=\dfrac1{a^1}=\dfrac1a$। সুতরাং $(1)$ সত্য।

**ধাপ ২:** ধরি, $n=k$ এর জন্য $(1)$ সত্য; অর্থাৎ $\left(\dfrac1a\right)^k=\dfrac1{a^k}$।

**ধাপ ৩:** $n=k+1$ হলে,
$$\begin{aligned}
\left(\frac1a\right)^{k+1}&=\left(\frac1a\right)^k\cdot\frac1a &&[\text{সূত্র ১}]\\
&=\frac1{a^k}\cdot\frac1a &&[\text{আরোহ কল্পনা}]\\
&=\frac1{a^k\cdot a}=\frac1{a^{k+1}} &&[\text{সূত্র ১}]
\end{aligned}$$
অর্থাৎ $n=k+1$ এর জন্যও $(1)$ সত্য। সুতরাং সকল $n\in N$ এর জন্য $\left(\dfrac1a\right)^n=\dfrac1{a^n}$।

**দ্বিতীয় অংশ।** $\dfrac ab$ কে $a$ ও $\dfrac1b$ এর গুণফল ভাবি $(b>0)$:
$$\begin{aligned}
\left(\frac ab\right)^n&=\left(a\cdot\frac1b\right)^n\\
&=a^n\cdot\left(\frac1b\right)^n &&[(ab)^n=a^nb^n]\\
&=a^n\cdot\frac1{b^n} &&[\text{প্রথম অংশ}]\\
&=\frac{a^n}{b^n}
\end{aligned}$$
**(দেখানো হলো)**
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৯৮) (ঘ)
$a\neq0$ এবং $m, n\in Z$। ধনাত্মক পূর্ণসাংখ্যিক সূচকের জন্য $a^m\cdot a^n=a^{m+n}$ সত্য ধরে নিয়ে দেখাও যে, $a^m\cdot a^n=a^{m+n}$, যখন (১) $m>0$ এবং $n<0$; (২) $m<0$ এবং $n<0$।

::: sol
**(১) $m>0,\ n<0$।** ধরি $n=-k$, যেখানে $k\in N$। তাহলে সংজ্ঞা ৪ থেকে
$$a^m\cdot a^n=a^m\cdot a^{-k}=\frac{a^m}{a^k}$$
এখন $m$ ও $k$ এর তুলনায় তিনটি ক্ষেত্র।

*$m>k$ হলে:* $m-k\in N$, তাই $a^{m-k}\cdot a^k=a^m$ [ধনাত্মক সূচকের সূত্র]।
$$\therefore\ \frac{a^m}{a^k}=a^{m-k}=a^{m+n}$$

*$m=k$ হলে:* $\dfrac{a^m}{a^k}=1=a^0=a^{m-k}=a^{m+n}$ [সংজ্ঞা ৩]।

*$m<k$ হলে:* $k-m\in N$, তাই $a^m\cdot a^{k-m}=a^k$ [ধনাত্মক সূচকের সূত্র]।
$$\therefore\ \frac{a^m}{a^k}=\frac{a^m}{a^m\cdot a^{k-m}}=\frac1{a^{k-m}}=a^{-(k-m)}=a^{m-k}=a^{m+n}$$

তিন ক্ষেত্রেই $a^m\cdot a^n=a^{m+n}$।

**(২) $m<0,\ n<0$।** ধরি $m=-h,\ n=-k$, যেখানে $h, k\in N$। তাহলে
$$\begin{aligned}
a^m\cdot a^n&=a^{-h}\cdot a^{-k}\\
&=\frac1{a^h}\cdot\frac1{a^k} &&[\text{সংজ্ঞা ৪}]\\
&=\frac1{a^h\cdot a^k}\\
&=\frac1{a^{h+k}} &&[\text{ধনাত্মক সূচকের সূত্র}]\\
&=a^{-(h+k)} &&[\text{সংজ্ঞা ৪}]\\
&=a^{(-h)+(-k)}=a^{m+n}
\end{aligned}$$
**(দেখানো হলো)**
:::
:::

::: tip
$m<0,\ n>0$ আলাদা করে প্রমাণ করতে হয় না: $a^m\cdot a^n=a^n\cdot a^m$, আর এটি (১)-এর ক্ষেত্র, শুধু $m$ ও $n$ জায়গা বদলেছে।
:::
