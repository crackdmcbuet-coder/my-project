### কাজ ও গতিশক্তির সম্পর্ক

এতক্ষণ বস্তুটি স্থির অবস্থা থেকে শুরু করেছিল। কিন্তু বস্তু যদি আগেই $u$ বেগে চলতে থাকে, তারপর তার উপর কাজ করা হয়?

::: concept ব্যাংকের জমা
অ্যাকাউন্টে আগে থেকে কিছু টাকা আছে। তুমি আরও জমা দিলে নতুন ব্যালেন্স = আগের ব্যালেন্স + জমা। বস্তুর বেলায় আগের ব্যালেন্স হলো $\dfrac12mu^2$, জমা হলো কাজ $W$, আর নতুন ব্যালেন্স $\dfrac12mv^2$।
:::

গতির সমীকরণ দিয়ে এটি প্রমাণ করা যায়।

$$\begin{aligned}
v^2 &= u^2+2as && \text{(গতির সমীকরণ)}\\
\frac12mv^2 &= \frac12mu^2+\frac12m\times2as && \text{(দুই পাশে }\tfrac12m\text{ দিয়ে গুণ)}\\
\frac12mv^2 &= \frac12mu^2+mas \\
\frac12mv^2 &= \frac12mu^2+Fs && (ma=F)\\
\frac12mv^2 &= \frac12mu^2+W && (Fs=W)
\end{aligned}$$

::: formula কাজ–শক্তি সম্পর্ক
$$\frac12\,mv^2=\frac12\,mu^2+W \qquad\text{বা}\qquad W=\frac12\,mv^2-\frac12\,mu^2$$

বস্তুর উপর করা মোট কাজ = গতিশক্তির পরিবর্তন। একাধিক বল কাজ করলে (যেমন ঠেলা ও ঘর্ষণ) $W$ হবে সব বলের কাজের যোগফল, চিহ্নসহ।

| প্রতীক | অর্থ | একক (SI) |
|---|:---|---|
| $m$ | বস্তুর ভর | $\mathrm{kg}$ |
| $u$ | কাজ করার আগের বেগ | $\mathrm{m/s}$ |
| $v$ | কাজ করার পরের বেগ | $\mathrm{m/s}$ |
| $W$ | বলের করা কাজ ($Fs$) | $\mathrm{J}$ |
:::

::: fig চিত্র: আগের গতিশক্তির সাথে কাজ যোগ হয়ে নতুন গতিশক্তি
<svg viewBox="0 0 520 260" width="440" class="anim">
<line x1="40" y1="210" x2="490" y2="210" class="thick"/>
<rect x="70" y="177.6" width="80" height="32.4" class="fillA sA s1"/>
<text x="110" y="230" class="bn s1" text-anchor="middle">আগের গতিশক্তি</text>
<text x="110" y="250" class="num s1" text-anchor="middle">½mu²</text>
<text x="190" y="190" class="num big s2" text-anchor="middle">+</text>
<rect x="230" y="66.0" width="80" height="144.0" class="fillC sC s2"/>
<text x="270" y="230" class="bn s2" text-anchor="middle">বলের কাজ</text>
<text x="270" y="250" class="num s2" text-anchor="middle">W = Fs</text>
<text x="350" y="190" class="num big s3" text-anchor="middle">=</text>
<rect x="390" y="177.6" width="80" height="32.4" class="fillA sA s3"/>
<rect x="390" y="33.6" width="80" height="144.0" class="fillC sC s3"/>
<text x="430" y="230" class="bn s3" text-anchor="middle">পরের গতিশক্তি</text>
<text x="430" y="250" class="num s3" text-anchor="middle">½mv²</text>
</svg>
:::

$u=0$ বসালে $\dfrac12mv^2=W$, অর্থাৎ আগের সূত্রটিই ফিরে আসে।

::: cards $W$ এর চিহ্ন যা বলে
- **$W$ ধনাত্মক**
  বল গতির দিকে; গতিশক্তি ও বেগ বাড়ে। যেমন সাইকেল পেছন থেকে ঠেলা।
- **$W$ ঋণাত্মক**
  বল গতির উল্টো দিকে; গতিশক্তি ও বেগ কমে। যেমন ব্রেক বা ঘর্ষণ।
- **$W=0$**
  গতিশক্তি বদলায় না, বেগের মান একই থাকে।
:::

### গাণিতিক উদাহরণ

::: steps গতিশক্তির অঙ্ক করার নিয়ম
1. **তথ্য লেখো:** $m$, $F$, $t$, $s$, $u$, $v$ এর কোনটি দেওয়া, এককসহ লেখো।
2. **বেগ বের করো:** বল ও সময় দেওয়া থাকলে $a=\dfrac Fm$, তারপর $v=u+at$।
3. **সূত্রে বসাও:** $T=\dfrac12mv^2$; আগে বেগের বর্গ করো।
4. **যাচাই করো:** $W=Fs$ দিয়ে একই মান আসে কি না দেখো।
:::

::: example উদাহরণ ৪.৩ (পাঠ্যবই পৃষ্ঠা ১০৫)
$10\,\mathrm{kg}$ ভরের একটি স্থির বস্তুর উপর $10\,\mathrm{s}$ ধরে $10\,\mathrm{N}$ বল প্রয়োগ করা হলো। (a) বস্তুটির গতিশক্তি কত? (b) $20\,\mathrm{s}$ পরে গতিশক্তি কত? (c) পুরো $20\,\mathrm{s}$ বল প্রয়োগ করলে গতিশক্তি কত হতো?

::: sol
**দেওয়া আছে:** ভর $m=10\,\mathrm{kg}$, বল $F=10\,\mathrm{N}$, আদিবেগ $u=0$, বল প্রয়োগের সময় $t=10\,\mathrm{s}$

**নির্ণেয়:** গতিশক্তি $T$

**সূত্র:** $a=\dfrac Fm$, $v=at$, $T=\dfrac12mv^2$

$$a=\frac{F}{m}=\frac{10\,\mathrm{N}}{10\,\mathrm{kg}}=1\,\mathrm{m/s^2}$$

**(a)** $10\,\mathrm{s}$ পরে বেগ $v=at=1\times10=10\,\mathrm{m/s}$

$$\begin{aligned}
T &= \frac12\times10\times10^2\,\mathrm{J} \\
&= 500\,\mathrm{J}
\end{aligned}$$

**(b)** $10\,\mathrm{s}$ এর পরে বল নেই, তাই ত্বরণও নেই। বেগ $10\,\mathrm{m/s}$ থেকে যায়। ফলে $20\,\mathrm{s}$ পরেও $T=500\,\mathrm{J}$।

**(c)** পুরো $20\,\mathrm{s}$ বল থাকলে $v=at=1\times20=20\,\mathrm{m/s}$

$$\begin{aligned}
T &= \frac12\times10\times20^2\,\mathrm{J} \\
&= 2000\,\mathrm{J}
\end{aligned}$$

**উত্তর:** (a) $500\,\mathrm{J}$ (b) $500\,\mathrm{J}$ (c) $2000\,\mathrm{J}$
:::
:::

::: fig চিত্র: উদাহরণ ৪.৩ এর বেগ–সময় লেখচিত্র; নীল রেখা (a) ও (b), কমলা ভাঙা রেখা (c)
<svg viewBox="0 0 500 302" width="480" class="anim">
<line x1="155" y1="250" x2="155" y2="40" class="grid"/>
<text x="155" y="269" class="num" text-anchor="middle">5</text>
<line x1="240" y1="250" x2="240" y2="40" class="grid"/>
<text x="240" y="269" class="num" text-anchor="middle">10</text>
<line x1="325" y1="250" x2="325" y2="40" class="grid"/>
<text x="325" y="269" class="num" text-anchor="middle">15</text>
<line x1="410" y1="250" x2="410" y2="40" class="grid"/>
<text x="410" y="269" class="num" text-anchor="middle">20</text>
<line x1="70" y1="200" x2="425" y2="200" class="grid"/>
<text x="60" y="205" class="num" text-anchor="end">5</text>
<line x1="70" y1="150" x2="425" y2="150" class="grid"/>
<text x="60" y="155" class="num" text-anchor="end">10</text>
<line x1="70" y1="100" x2="425" y2="100" class="grid"/>
<text x="60" y="105" class="num" text-anchor="end">15</text>
<line x1="70" y1="50" x2="425" y2="50" class="grid"/>
<text x="60" y="55" class="num" text-anchor="end">20</text>
<line x1="70" y1="250" x2="450" y2="250" class="axis arrow"/>
<line x1="70" y1="250" x2="70" y2="24" class="axis arrow"/>
<text x="60" y="266" class="num" text-anchor="middle">0</text>
<text x="250" y="294" class="bn" text-anchor="middle">সময় t (s)</text>
<text x="82" y="30" class="bn" text-anchor="start">বেগ v (m/s)</text>
<line x1="70" y1="250" x2="240" y2="150" pathLength="1" class="draw aux thick s1"/>
<line x1="240" y1="150" x2="410" y2="150" pathLength="1" class="draw aux thick s3"/>
<line x1="240" y1="150" x2="410" y2="50" class="dash hl s5"/>
<circle cx="240" cy="150" r="4.5" class="fillBlue s2"/>
<circle cx="410" cy="150" r="4.5" class="fillBlue s4"/>
<circle cx="410" cy="50" r="4.5" class="fillRed s6"/>
<text x="228" y="138" class="bn b tA s2" text-anchor="end">(a) 500 J</text>
<text x="422" y="154" class="bn b tA s4" text-anchor="start">(b) 500 J</text>
<text x="422" y="46" class="bn b tB s6" text-anchor="start">(c) 2000 J</text>
<text x="330" y="170" class="bn small s3" text-anchor="middle">বল নেই, বেগ স্থির</text>
<text x="296" y="76" class="bn small s5" text-anchor="end">20 s ধরে বল</text>
<line x1="299" y1="73" x2="342" y2="102" class="lead s5"/>
</svg>
:::

::: tip কাজ দিয়ে যাচাই
$10\,\mathrm{s}$ এ সরণ $s=\dfrac12at^2=\dfrac12\times1\times10^2=50\,\mathrm{m}$, তাই $W=Fs=10\times50=500\,\mathrm{J}$।
$20\,\mathrm{s}$ বল দিলে $s=200\,\mathrm{m}$, $W=2000\,\mathrm{J}$। দুটিই গতিশক্তির সমান। সময় দ্বিগুণ হওয়ায় বেগ দ্বিগুণ, তাই গতিশক্তি চার গুণ।
:::

::: example উদাহরণ ৪.৪ (পাঠ্যবই পৃষ্ঠা ১০৫-১০৬)
বল প্রয়োগ করে $10\,\mathrm{kg}$ ভরের একটি বস্তুকে গতিশীল করায় তার গতিশক্তি হলো $80\,\mathrm{J}$। বস্তুটির বেগ কত?

::: sol
**দেওয়া আছে:** ভর $m=10\,\mathrm{kg}$, গতিশক্তি $T=80\,\mathrm{J}$

**নির্ণেয়:** বেগ $v$

**সূত্র:** $T=\dfrac12mv^2$

$$\begin{aligned}
\frac12\,mv^2 &= 80\,\mathrm{J} \\
v^2 &= \frac{2\times80}{10}\,\mathrm{m^2/s^2} \\
&= 16\,\mathrm{m^2/s^2} \\
v &= 4\,\mathrm{m/s}
\end{aligned}$$

**উত্তর:** বস্তুটির বেগ $4\,\mathrm{m/s}$।
:::
:::

::: example বাড়তি উদাহরণ ১: চলন্ত বস্তুর উপর কাজ
ঘর্ষণহীন মেঝেতে $2\,\mathrm{kg}$ ভরের একটি বস্তু $3\,\mathrm{m/s}$ বেগে চলছে। গতির দিকে $8\,\mathrm{N}$ বল প্রয়োগ করে সেটিকে $5\,\mathrm{m}$ নেওয়া হলো। শেষ বেগ কত?

::: sol
**দেওয়া আছে:** $m=2\,\mathrm{kg}$, $u=3\,\mathrm{m/s}$, $F=8\,\mathrm{N}$, $s=5\,\mathrm{m}$

**নির্ণেয়:** শেষ বেগ $v$

**সূত্র:** $\dfrac12mv^2=\dfrac12mu^2+W$, যেখানে $W=Fs$

$$\begin{aligned}
W &= 8\times5=40\,\mathrm{J} \\
\frac12mu^2 &= \frac12\times2\times3^2=9\,\mathrm{J} \\
\frac12mv^2 &= 9+40=49\,\mathrm{J} \\
v^2 &= \frac{2\times49}{2}=49\,\mathrm{m^2/s^2} \\
v &= 7\,\mathrm{m/s}
\end{aligned}$$

**উত্তর:** শেষ বেগ $7\,\mathrm{m/s}$।
:::
:::

::: example বাড়তি উদাহরণ ২: গাড়ি থামানো
$1000\,\mathrm{kg}$ ভরের একটি গাড়ি $20\,\mathrm{m/s}$ বেগে চলছে। ব্রেক করায় সেটি $50\,\mathrm{m}$ গিয়ে থামল। (a) থামানোর বলের মান কত? (b) বেগ $40\,\mathrm{m/s}$ হলে একই বলে গাড়িটি কত দূর গিয়ে থামত?

::: sol
**দেওয়া আছে:** $m=1000\,\mathrm{kg}$, $u=20\,\mathrm{m/s}$, $v=0$, $s=50\,\mathrm{m}$

**নির্ণেয়:** (a) বল $F$ (b) নতুন দূরত্ব $s'$

**সূত্র:** ব্রেকের বল গতির উল্টো দিকে, তাই $W=-Fs$ এবং $0=\dfrac12mu^2-Fs$, অর্থাৎ $Fs=\dfrac12mu^2$

**(a)**
$$\begin{aligned}
F &= \frac{\frac12mu^2}{s} \\
&= \frac{\frac12\times1000\times20^2}{50}\,\mathrm{N} \\
&= \frac{200000}{50}\,\mathrm{N}=4000\,\mathrm{N}
\end{aligned}$$

**(b)**
$$\begin{aligned}
s' &= \frac{\frac12\times1000\times40^2}{4000}\,\mathrm{m} \\
&= \frac{800000}{4000}\,\mathrm{m}=200\,\mathrm{m}
\end{aligned}$$

**উত্তর:** (a) $4000\,\mathrm{N}$ (b) $200\,\mathrm{m}$; বেগ দ্বিগুণ হলে থামার দূরত্ব চার গুণ।
:::
:::

### নিজেকে যাচাই করো

::: q ক্যু ১
যান্ত্রিক শক্তি কাকে বলে? এর দুটি রূপ কী কী?
:::
::: sol
বস্তুর অবস্থান, আকার এবং গতির কারণে যে শক্তি পাওয়া যায়, তাকে যান্ত্রিক শক্তি বলে। এর দুটি রূপ: গতিশক্তি ও স্থিতিশক্তি (বিভব শক্তি)।
:::

::: q ক্যু ২
তড়িৎ কোষে কোন শক্তি থেকে বিদ্যুৎ তৈরি হয়?
:::
::: sol
রাসায়নিক শক্তি থেকে।
:::

::: q ক্যু ৩
গতিশীল বস্তুর যে শক্তি আছে, তা কীভাবে বোঝা যায়?
:::
::: sol
গতিশীল বস্তু অন্য বস্তুকে ধাক্কা দিলে সেটির উপর বল প্রয়োগ করে এবং সেটিকে খানিকটা দূরত্ব সরায়। বল প্রয়োগে সরণ হলে কাজ হয়। কাজ করার সামর্থ্যই শক্তি, তাই গতিশীল বস্তুর শক্তি আছে।
:::

::: q ক্যু ৪
দ্রুতগতির ট্রাকের দুর্ঘটনা কেন বেশি ভয়াবহ?
:::
::: sol
$T=\dfrac12mv^2$ অনুযায়ী ভর ও বেগ বেশি হলে গতিশক্তি বেশি। ট্রাকের ভর অনেক, আর বেগ দ্বিগুণ হলে গতিশক্তি চার গুণ হয়। দুর্ঘটনার সময় এই বিপুল শক্তিই ভাঙচুর ও আঘাত ঘটায়।
:::

::: q ক্যু ৫
$60\,\mathrm{kg}$ ভরের এক দৌড়বিদ $5\,\mathrm{m/s}$ বেগে দৌড়াচ্ছেন। তাঁর গতিশক্তি কত?
:::
::: sol
$$T=\frac12mv^2=\frac12\times60\times5^2=750\,\mathrm{J}$$

**উত্তর:** $750\,\mathrm{J}$
:::

::: q MCQ ১
কোনো বস্তুর বেগ $3$ গুণ করলে গতিশক্তি কত গুণ হবে?

(ক) $3$&emsp;(খ) $6$&emsp;(গ) $9$&emsp;(ঘ) $27$
:::
::: sol
ভর স্থির থাকলে $T\propto v^2$, তাই গতিশক্তি $3^2=9$ গুণ।

**উত্তর:** (গ)
:::

::: q MCQ ২
$4\,\mathrm{kg}$ ভরের বস্তুর গতিশক্তি $200\,\mathrm{J}$ হলে বেগ কত?

(ক) $5\,\mathrm{m/s}$&emsp;(খ) $10\,\mathrm{m/s}$&emsp;(গ) $50\,\mathrm{m/s}$&emsp;(ঘ) $100\,\mathrm{m/s}$
:::
::: sol
$v^2=\dfrac{2T}{m}=\dfrac{2\times200}{4}=100$, তাই $v=10\,\mathrm{m/s}$। (ঘ) হলো $v^2$ এর মান; বর্গমূল নিতে ভুলবে না।

**উত্তর:** (খ)
:::

::: q MCQ ৩
যান্ত্রিক শক্তির ক্ষেত্রে–

(i) বস্তুর অবস্থানের কারণে পাওয়া যায়

(ii) বস্তুর আকারের কারণে পাওয়া যায়

(iii) বস্তুর গতির কারণে পাওয়া যায়

নিচের কোনটি সঠিক?

(ক) i ও ii&emsp;(খ) i ও iii&emsp;(গ) ii ও iii&emsp;(ঘ) i, ii ও iii
:::
::: sol
সংজ্ঞায় অবস্থান, আকার ও গতি তিনটিই আছে, তাই তিনটি বাক্যই সঠিক।

**উত্তর:** (ঘ)
:::

::: q MCQ ৪
$5\,\mathrm{kg}$ ভরের বস্তুর বেগ $2\,\mathrm{m/s}$ থেকে $4\,\mathrm{m/s}$ করতে কত কাজ করতে হবে?

(ক) $10\,\mathrm{J}$&emsp;(খ) $20\,\mathrm{J}$&emsp;(গ) $30\,\mathrm{J}$&emsp;(ঘ) $40\,\mathrm{J}$
:::
::: sol
$W=\dfrac12mv^2-\dfrac12mu^2=\dfrac12\times5\times4^2-\dfrac12\times5\times2^2=40-10=30\,\mathrm{J}$। আগে $(4-2)$ করে বর্গ করলে (ক) আসে, সেটি ভুল।

**উত্তর:** (গ)
:::

::: q MCQ ৫
স্থির বস্তুর উপর নির্দিষ্ট বল $t$ সময় ধরে প্রয়োগ করলে গতিশক্তি হয় $T$। একই বল $2t$ সময় ধরে প্রয়োগ করলে গতিশক্তি কত হবে?

(ক) $T$&emsp;(খ) $2T$&emsp;(গ) $3T$&emsp;(ঘ) $4T$
:::
::: sol
$v=at$, তাই সময় দ্বিগুণ হলে বেগ দ্বিগুণ এবং গতিশক্তি $2^2=4$ গুণ (উদাহরণ ৪.৩ এর $500\,\mathrm{J}$ ও $2000\,\mathrm{J}$ মিলিয়ে দেখো)।

**উত্তর:** (ঘ)
:::
