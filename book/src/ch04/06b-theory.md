#### সূত্র ১০: ভিত্তি পরিবর্তন

সূত্র ৭, ৮ ও ৯ খাটাতে সব লগের ভিত্তি একই হওয়া চাই। ভিত্তি আলাদা হলে আগে সেগুলো এক ভিত্তিতে আনতে হয়। সূত্র ১০ সেই কাজটিই করে।

::: concept দুই ধাপে গেলে ঘাত গুণ হয়
$2$ থেকে $64$ এ সরাসরি যেতে ঘাত লাগে $6$, কারণ $2^6=64$। এবার মাঝপথে $4$ এ থামো: $2^2=4$, তারপর $4^3=64$। ঘাতের ঘাতে সূচক গুণ হয়, তাই $64=4^3=\left(2^2\right)^3=2^{2\times3}$।

লগের ভাষায়: $\log_2 64=6$, $\ \log_4 64=3$, $\ \log_2 4=2$ এবং $6=3\times2$। অর্থাৎ $\log_2 64=\log_4 64\times\log_2 4$।
:::

::: fig চিত্র: $2$ থেকে $4$ হয়ে $64$ এ যাওয়া। দুই ধাপের ঘাতের গুণফল $3\times2$ সরাসরি যাওয়ার ঘাত $6$ এর সমান
<svg viewBox="0 0 470 190" width="450" class="anim">
<rect x="20" y="74" width="70" height="42" rx="8" class="fillA sA s1"/>
<text x="55" y="101" class="num big b tA s1" text-anchor="middle">2</text>
<line x1="94" y1="95" x2="194" y2="95" class="sB arrow s2"/>
<text x="144" y="84" class="bn tB s2" text-anchor="middle">ঘাত 2</text>
<rect x="200" y="74" width="70" height="42" rx="8" class="fillD sD s2"/>
<text x="235" y="101" class="num big b tD s2" text-anchor="middle">4</text>
<line x1="274" y1="95" x2="374" y2="95" class="sB arrow s3"/>
<text x="324" y="84" class="bn tB s3" text-anchor="middle">ঘাত 3</text>
<rect x="380" y="74" width="70" height="42" rx="8" class="fillC sC s3"/>
<text x="415" y="101" class="num big b tC s3" text-anchor="middle">64</text>
<path d="M 55 70 C 55 20 415 20 415 68" class="sA arrow s4"/>
<text x="235" y="24" class="bn tA s4" text-anchor="middle">সরাসরি: ঘাত 6</text>
<rect x="145" y="140" width="180" height="34" rx="17" class="fillB sB s5"/>
<text x="235" y="162" class="num b tB s5" text-anchor="middle">6 = 3 × 2</text>
</svg>
:::

::: formula সূত্র ১০ (ভিত্তি পরিবর্তন)
$$\log_a M=\log_b M\times\log_a b$$

শর্ত: $a>0,\ a\neq1;\ \ b>0,\ b\neq1;\ \ M>0$।
:::

**প্রমাণ:** ধরি, $\log_a M=x$ এবং $\log_b M=y$। তাহলে $a^x=M$ এবং $b^y=M$।

$$\begin{aligned}
\therefore\ b^y &= a^x \\
\text{বা, } \left(b^y\right)^{\frac1y} &= \left(a^x\right)^{\frac1y} && [\text{উভয় পক্ষের } \tfrac1y \text{ ঘাত নিয়ে, } y\neq0] \\
\text{বা, } b &= a^{\frac xy}
\end{aligned}$$

লগ রূপে লিখলে

$$\begin{aligned}
\log_a b &= \frac xy \\
\text{বা, } x &= y\log_a b \\
\therefore\ \log_a M &= \log_b M\times\log_a b && [x,\ y \text{ এর মান বসিয়ে}]
\end{aligned}$$

$y=0$ হয় কেবল $M=1$ হলে। তখন $\log_a 1=0$ এবং $\log_b 1\times\log_a b=0\times\log_a b=0$, তাই সূত্রটি তখনও সত্য। (প্রমাণিত)

::: tip মনে রাখা ও ব্যবহারের সহজ রূপ
- ডান পাশে নতুন ভিত্তি $b$ একবার নিচে, একবার ওপরে: $\log_{\color{#c2410c}b}M\times\log_a{\color{#c2410c}b}$। মাঝের $b$ দুটি যেন কেটে গিয়ে $\log_a M$ রয়ে যায়।
- $a$ ও $b$ এর জায়গা অদল-বদল করে লিখলে $\log_b M=\log_a M\times\log_b a$। উভয় পক্ষকে $\log_b a$ দিয়ে ভাগ করলে

$$\log_a M=\frac{\log_b M}{\log_b a}$$

অর্থাৎ যেকোনো লগকে পছন্দমতো একই ভিত্তির দুটি লগের ভাগফল হিসেবে লেখা যায়।
:::

::: formula অনুসিদ্ধান্ত ১ (ভিত্তি ও সংখ্যার অদল-বদল)
$$\log_a b=\frac1{\log_b a}\qquad\text{অথবা}\qquad \log_b a=\frac1{\log_a b}$$
:::

**প্রমাণ:** সূত্র ১০ থেকে জানি, $\log_a M=\log_b M\times\log_a b$। এখানে $M=a$ বসাই:

$$\begin{aligned}
\log_a a &= \log_b a\times\log_a b \\
\text{বা, } 1 &= \log_b a\times\log_a b && [\because \log_a a=1]
\end{aligned}$$

গুণফল $1$, তাই কোনোটিই শূন্য নয় এবং একটি অন্যটির গুণাত্মক বিপরীত।

$$\therefore\ \log_a b=\frac1{\log_b a}\quad\text{অথবা}\quad\log_b a=\frac1{\log_a b}$$

**(প্রমাণিত)**

যেমন $\log_2 8=3$, তাই $\log_8 2=\dfrac13$। মিলিয়ে দেখো: $8^{\frac13}=\sqrt[3]{8}=2$।

::: warn উল্টানো দুই রকম, গুলিয়ে ফেলো না
- **ভিত্তি ও সংখ্যা জায়গা বদল** করলে লগের মান উল্টে যায়: $\log_8 2=\dfrac1{\log_2 8}=\dfrac13$।
- **সংখ্যাটি উল্টে দিলে** লগের চিহ্ন বদলায়: $\log_2\dfrac18=-\log_2 8=-3$।
:::

### উদাহরণে লগের ব্যবহার

::: steps লগের অঙ্ক করার ধাপ
1. **রূপ চেনো:** লগের ভিত্তি বা যার লগ নেওয়া হচ্ছে, সেটি অজানা হলে আগে সূচক রূপে লেখো: $\log_a N=x$ মানে $a^x=N$।
2. **ভাঙো:** সংখ্যাগুলোকে মৌলিক উৎপাদকের ঘাতে লেখো; মূলকে ভগ্নাংশ সূচকে, দশমিককে ভগ্নাংশে বদলাও।
3. **সূত্র খাটাও:** গুণ → যোগ, ভাগ → বিয়োগ, ঘাত → সামনে গুণক।
4. **গুছিয়ে নাও:** $\log_a a=1$, $\log_a 1=0$ বসিয়ে সরল করো।
:::

::: example উদাহরণ ৬
মান নির্ণয় করো: (ক) $\log_{10}100$ &emsp; (খ)&nbsp;$\log_3\dfrac19$ &emsp; (গ)&nbsp;$\log_{\sqrt3}81$

::: sol
লক্ষ্য: যার লগ নেওয়া হচ্ছে তাকে ভিত্তির ঘাত হিসেবে লেখা।

**(ক)**
$$\begin{aligned}
\log_{10}100 &= \log_{10}10^2 \\
&= 2\log_{10}10 && [\because \log_a M^r=r\log_a M] \\
&= 2\times1=2 && [\because \log_a a=1]
\end{aligned}$$

**(খ)**
$$\begin{aligned}
\log_3\frac19 &= \log_3\frac1{3^2}=\log_3 3^{-2} \\
&= -2\log_3 3 \\
&= -2\times1=-2
\end{aligned}$$

**(গ)** ভিত্তি $\sqrt3$, তাই $81$ কে $\sqrt3$ এর ঘাতে লিখতে হবে। $3=\left(\sqrt3\right)^2$ বলে
$$\begin{aligned}
\log_{\sqrt3}81 &= \log_{\sqrt3}3^4 \\
&= \log_{\sqrt3}\left\{\left(\sqrt3\right)^2\right\}^4 \\
&= \log_{\sqrt3}\left(\sqrt3\right)^8 \\
&= 8\log_{\sqrt3}\sqrt3 \\
&= 8\times1=8
\end{aligned}$$

**উত্তর:** (ক) $2$ &emsp; (খ)&nbsp;$-2$ &emsp; (গ)&nbsp;$8$
:::
:::

::: example উদাহরণ ৭
(ক) $5\sqrt5$ এর $5$ ভিত্তিক লগ কত? &emsp; (খ)&nbsp;$400$ এর লগ $4$ হলে লগের ভিত্তি কত?

::: sol
**(ক)** $\sqrt5=5^{\frac12}$ লিখে সবটুকু $5$ এর ঘাতে আনি।
$$\begin{aligned}
\log_5 5\sqrt5 &= \log_5\left(5^1\times5^{\frac12}\right) \\
&= \log_5 5^{\frac32} && \left[1+\tfrac12=\tfrac32\right] \\
&= \frac32\log_5 5 \\[5pt]
&= \frac32\times1=\frac32
\end{aligned}$$

**(খ)** ধরি, ভিত্তি $a$, যেখানে $a>0,\ a\neq1$। প্রশ্নমতে $\log_a 400=4$।
$$\begin{aligned}
\therefore\ a^4 &= 400 && [\text{সূচক রূপ}] \\
&= 20^2 \\
&= \left\{\left(2\sqrt5\right)^2\right\}^2 && \left[\left(2\sqrt5\right)^2=4\times5=20\right] \\
&= \left(2\sqrt5\right)^4 \\
\therefore\ a &= 2\sqrt5 && [\text{ঘাত সমান ও দুটি ভিত্তিই ধনাত্মক}]
\end{aligned}$$

**উত্তর:** (ক) $\dfrac32$ &emsp; (খ)&nbsp;$2\sqrt5$
:::
:::

::: example উদাহরণ ৮
$x$ এর মান নির্ণয় করো: (ক) $\log_{10}x=-2$ &emsp; (খ)&nbsp;$\log_x 324=4$

::: sol
দুটিতেই প্রথম কাজ সূচক রূপে লেখা।

**(ক)** $\log_{10}x=-2$
$$\text{বা, } x=10^{-2}=\frac1{10^2}=\frac1{100}=0.01$$

**(খ)** $\log_x 324=4$; এখানে $x$ ভিত্তি, তাই $x>0,\ x\neq1$।
$$\begin{aligned}
\text{বা, } x^4 &= 324 \\
&= 81\times4=3^4\times2^2 \\
&= 3^4\times\left(\sqrt2\right)^4 && \left[2^2=\left\{\left(\sqrt2\right)^2\right\}^2=\left(\sqrt2\right)^4\right] \\
&= \left(3\sqrt2\right)^4 \\
\therefore\ x &= 3\sqrt2
\end{aligned}$$

**উত্তর:** (ক) $x=0.01$ &emsp; (খ)&nbsp;$x=3\sqrt2$
:::
:::

::: warn ভিত্তি অজানা হলে ঋণাত্মক মান বাদ
$x^4=324$ সমীকরণে $x=-3\sqrt2$ বসালেও মেলে। কিন্তু লগের ভিত্তি ধনাত্মক হতেই হবে, তাই কেবল $x=3\sqrt2$ গ্রহণযোগ্য।
:::

::: example উদাহরণ ৯
প্রমাণ করো যে, $3\log_{10}2+\log_{10}5=\log_{10}40$

::: sol
$$\begin{aligned}
\text{বামপক্ষ} &= 3\log_{10}2+\log_{10}5 \\
&= \log_{10}2^3+\log_{10}5 && [\because r\log_a M=\log_a M^r] \\
&= \log_{10}8+\log_{10}5 \\
&= \log_{10}(8\times5) && [\because \log_a M+\log_a N=\log_a(MN)] \\
&= \log_{10}40=\text{ডানপক্ষ}
\end{aligned}$$

**(প্রমাণিত)**
:::
:::

::: tip আগে গুণক, পরে যোগ
লগ জোড়া লাগানোর আগে সামনের গুণককে ঘাতে তুলে নাও। $3\log_{10}2+\log_{10}5$ কে সরাসরি $3\log_{10}(2\times5)$ লেখা ভুল, কারণ $3$ শুধু প্রথম লগটির গুণক।
:::

::: example উদাহরণ ১০
সরল করো: $\dfrac{\log_{10}\sqrt{27}+\log_{10}8-\log_{10}\sqrt{1000}}{\log_{10}1.2}$

::: sol
লব ও হর আলাদা করে সরল করি।

$$\begin{aligned}
\text{লব} &= \log_{10}\sqrt{27}+\log_{10}8-\log_{10}\sqrt{1000} \\
&= \log_{10}\left(3^3\right)^{\frac12}+\log_{10}2^3-\log_{10}\left(10^3\right)^{\frac12} \\
&= \log_{10}3^{\frac32}+\log_{10}2^3-\log_{10}10^{\frac32} \\
&= \frac32\log_{10}3+3\log_{10}2-\frac32\log_{10}10 \\[5pt]
&= \frac32\left(\log_{10}3+2\log_{10}2-1\right) && \left[3=\tfrac32\times2,\ \log_{10}10=1\right]
\end{aligned}$$

$$\begin{aligned}
\text{হর} &= \log_{10}1.2 \\
&= \log_{10}\frac{12}{10} \\
&= \log_{10}12-\log_{10}10 \\
&= \log_{10}\left(3\times2^2\right)-1 \\
&= \log_{10}3+2\log_{10}2-1
\end{aligned}$$

লব ও হরে একই রাশি $\left(\log_{10}3+2\log_{10}2-1\right)$ আছে। এটি $\log_{10}1.2$ এর সমান, আর $1.2\neq1$ বলে শূন্য নয়; তাই কাটা যায়।

$$\therefore\ \text{প্রদত্ত রাশি}=\frac{\frac32\left(\log_{10}3+2\log_{10}2-1\right)}{\log_{10}3+2\log_{10}2-1}=\frac32$$

**উত্তর:** $\dfrac32$
:::
:::

::: warn লগের ভাগে সংখ্যা কাটা যায় না
$\dfrac{\log_{10}8}{\log_{10}2}$ কে $\log_{10}4$ বা $\dfrac82$ লেখা যাবে না। সঠিক হিসাব: $\dfrac{\log_{10}8}{\log_{10}2}=\dfrac{3\log_{10}2}{\log_{10}2}=3$। লব ও হরে **পুরো একই লগ-রাশি** গুণক হিসেবে থাকলে তবেই কাটা যায়।
:::

পাঠ্যবইয়ের উদাহরণগুলোতে সূত্র ১০ সরাসরি লাগেনি। নিচের উদাহরণটি সেই সূত্র ও অনুসিদ্ধান্ত ১ এর অনুশীলন।

::: example বাড়তি উদাহরণ: ভিত্তি পরিবর্তন
(ক) $\log_8 32$ এর মান নির্ণয় করো। &emsp; (খ)&nbsp;$\log_2 3\times\log_3 16$ এর মান নির্ণয় করো। &emsp; (গ) দেখাও যে, $\log_a b\times\log_b c\times\log_c a=1$, যেখানে $a,b,c$ ধনাত্মক এবং কোনোটিই $1$ নয়।

::: sol
**(ক)** $8$ ও $32$ দুটিই $2$ এর ঘাত, তাই নতুন ভিত্তি $2$ নিই।
$$\begin{aligned}
\log_8 32 &= \frac{\log_2 32}{\log_2 8} && \left[\because \log_a M=\frac{\log_b M}{\log_b a}\right] \\[5pt]
&= \frac{\log_2 2^5}{\log_2 2^3}=\frac53
\end{aligned}$$

যাচাই: $8^{\frac53}=\left(2^3\right)^{\frac53}=2^5=32$ ✓

**(খ)** সূত্র ১০-এ $a=2,\ b=3,\ M=16$ বসালে
$$\begin{aligned}
\log_3 16\times\log_2 3 &= \log_2 16 \\
&= \log_2 2^4=4
\end{aligned}$$

**(গ)**
$$\begin{aligned}
\text{বামপক্ষ} &= \left(\log_b c\times\log_a b\right)\times\log_c a \\
&= \log_a c\times\log_c a && [\text{সূত্র ১০, } M=c] \\
&= \log_a c\times\frac1{\log_a c} && [\text{অনুসিদ্ধান্ত ১}] \\
&= 1=\text{ডানপক্ষ}
\end{aligned}$$

**উত্তর:** (ক) $\dfrac53$ &emsp; (খ)&nbsp;$4$ &emsp; (গ) (দেখানো হলো)
:::
:::
