## ৭.২ অসীম গুণোত্তর ধারার সমষ্টি

আগের অংশে দেখেছ, অসীম ধারার পদ গুনে শেষ করা যায় না, তাই আমরা আংশিক সমষ্টি $S_n$ দেখি। $n$ বাড়ালে $S_n$ যদি একটি নির্দিষ্ট সংখ্যার দিকে এগোয়, তবেই ধারাটির সমষ্টি আছে। এবার এই পরীক্ষাটি **গুণোত্তর ধারার** ওপর চালাব।

::: concept অসীম সংখ্যক পদের যোগফল সসীম হয় কীভাবে?
$1$ বর্গ একক ক্ষেত্রফলের একটি কাগজ নাও। প্রথমে অর্ধেক রং করো, তারপর বাকি অংশের অর্ধেক, তারপর আবার বাকি অংশের অর্ধেক। রং করা অংশের ক্ষেত্রফল
$$\frac12+\frac14+\frac18+\frac1{16}+\cdots$$
প্রতিবার নতুন কিছু যোগ হচ্ছে, তবু রং কখনো কাগজের বাইরে যায় না। যত ধাপ এগোও, মোট তত $1$-এর কাছে আসে। তাই এই ধারার সমষ্টি $1$।
:::

::: fig চিত্র: বর্গ ভাগ করে $\dfrac12+\dfrac14+\dfrac18+\cdots$ এর আংশিক সমষ্টি
<svg viewBox="0 0 480 270" width="440" class="anim">
<rect x="15" y="15" width="240" height="240" class="thick"/>
<rect x="15" y="15" width="120" height="240" class="fillA s1"/>
<text x="75" y="140" class="num s1" text-anchor="middle">1/2</text>
<text x="285" y="32" class="num s1">S<tspan dy="4" font-size="10">1</tspan><tspan dy="-4"> = 1/2 = 0.5</tspan></text>
<rect x="135" y="15" width="120" height="120" class="fillB s2"/>
<text x="195" y="80" class="num s2" text-anchor="middle">1/4</text>
<text x="285" y="64" class="num s2">S<tspan dy="4" font-size="10">2</tspan><tspan dy="-4"> = 3/4 = 0.75</tspan></text>
<rect x="135" y="135" width="60" height="120" class="fillC s3"/>
<text x="165" y="200" class="num s3" text-anchor="middle">1/8</text>
<text x="285" y="96" class="num s3">S<tspan dy="4" font-size="10">3</tspan><tspan dy="-4"> = 7/8 = 0.875</tspan></text>
<rect x="195" y="135" width="60" height="60" class="fillD s4"/>
<text x="225" y="170" class="num s4" text-anchor="middle">1/16</text>
<text x="285" y="128" class="num s4">S<tspan dy="4" font-size="10">4</tspan><tspan dy="-4"> = 15/16 = 0.9375</tspan></text>
<rect x="195" y="195" width="30" height="60" class="fillA s5"/>
<text x="210" y="229" class="num s5" text-anchor="middle" font-size="9" style="font-size:9px">1/32</text>
<text x="285" y="160" class="num s5">S<tspan dy="4" font-size="10">5</tspan><tspan dy="-4"> = 31/32 ≈ 0.9688</tspan></text>
<rect x="225" y="195" width="30" height="30" class="fillB s6"/>
<text x="285" y="192" class="num s6">S<tspan dy="4" font-size="10">6</tspan><tspan dy="-4"> = 63/64 ≈ 0.9844</tspan></text>
<line x1="285" y1="210" x2="465" y2="210" class="thin s7"/>
<text x="285" y="234" class="bn tB b s7">বাকি থাকে ক্রমশ ০-র দিকে,</text>
<text x="285" y="254" class="bn tB b s7">যোগফল ক্রমশ ১-এর দিকে</text></svg>
:::

ছবিতে $n$ ধাপ পরে বাকি থাকে $\dfrac1{2^n}$ অংশ, তাই $S_n=1-\dfrac1{2^n}$। এখানে $\dfrac1{2^n}$ ক্রমশ $0$-এর দিকে যায় বলেই $S_n$ ক্রমশ $1$-এর দিকে যায়। সব গুণোত্তর ধারার বিচার এই একটি ধারণা দিয়েই হবে।

### গুণোত্তর ধারার সাধারণ রূপ ও আংশিক সমষ্টি

::: formula অসীম গুণোত্তর ধারা
$$a+ar+ar^2+ar^3+\cdots$$
- প্রথম পদ $a$ এবং সাধারণ অনুপাত $r=\dfrac{\text{যেকোনো পদ}}{\text{ঠিক আগের পদ}}$
- $n$ তম পদ $=ar^{n-1}$, যেখানে $n\in\mathbb{N}$

(এই অংশে সব জায়গায় $a\neq0$ ধরা হয়েছে।)
:::

$n$ তম পদে $r$-এর ঘাত $n$ নয়, $n-1$; কারণ প্রথম পদে $r$ দিয়ে একবারও গুণ হয়নি।

::: formula $n$ তম আংশিক সমষ্টি ($r\neq1$)
$$S_n=a\cdot\frac{r^n-1}{r-1}\ \ (r>1) \qquad\qquad S_n=a\cdot\frac{1-r^n}{1-r}\ \ (r<1)$$
:::

**সূত্রটি কেন সত্য:** $S_n$ লেখো, তার নিচে $r$ দিয়ে গুণ করা রূপটি লেখো, তারপর বিয়োগ করো।

$$\begin{aligned}
S_n &= a+ar+ar^2+\cdots+ar^{n-1}\\
rS_n &= \phantom{a+{}}ar+ar^2+\cdots+ar^{n-1}+ar^n\\
S_n-rS_n &= a-ar^n \qquad\text{(মাঝের সব পদ কাটা যায়)}\\
S_n(1-r) &= a(1-r^n)\\
\therefore\ S_n &= \frac{a(1-r^n)}{1-r}\qquad(r\neq1)
\end{aligned}$$

::: tip
দুটি রূপ আসলে একই সূত্র: একটির লব ও হরকে $-1$ দিয়ে গুণ করলে অন্যটি পাওয়া যায়। $r>1$ হলে প্রথমটি আর $r<1$ হলে দ্বিতীয়টি নিলে হর ধনাত্মক থাকে, চিহ্নের ভুল কমে।
:::

### $n$ বাড়ালে $S_n$ কোথায় যায়?

সূত্রটিকে দুই ভাগে ভাঙো:

$$S_n=\frac{a(1-r^n)}{1-r}=\underbrace{\frac{a}{1-r}}_{\text{স্থির অংশ}}-\underbrace{\frac{ar^n}{1-r}}_{n\text{ বদলালে বদলায়}}$$

তাই সবকিছু নির্ভর করে $r^n$-এর ওপর। কয়েকটি মান দেখো:

| $n$ | $\left(\dfrac12\right)^n$ | $\left(-\dfrac12\right)^n$ | $2^n$ | $(-2)^n$ |
|---|---|---|---|---|
| $1$ | $0.5$ | $-0.5$ | $2$ | $-2$ |
| $5$ | $0.03125$ | $-0.03125$ | $32$ | $-32$ |
| $10$ | $0.000977$ | $0.000977$ | $1024$ | $1024$ |
| $20$ | $0.00000095$ | $0.00000095$ | $1048576$ | $1048576$ |

$r=\pm\dfrac12$ হলে মান $0$-তে মিলিয়ে যায়, আর $r=\pm2$ হলে মানের আকার সীমা ছাড়িয়ে বাড়ে। এবার চারটি ক্ষেত্র আলাদা করে দেখি।

#### ক্ষেত্র (ক): $|r|<1$, অর্থাৎ $-1<r<1$

$n$ যত বাড়ে, $|r^n|$ তত ছোট হয়। $n$ যথেষ্ট বড় নিলে $|r^n|$-কে $0$-এর যত খুশি কাছে আনা যায়। এ কথাটিই বলা হয় এভাবে: $n\to\infty$ হলে $|r^n|$ এর **প্রান্তীয় মান (Limiting value)** $0$। ফলে $\dfrac{ar^n}{1-r}$ অংশটিও $0$-এর দিকে যায় এবং

$$S_n=\frac{a}{1-r}-\frac{ar^n}{1-r}\ \longrightarrow\ \frac{a}{1-r}$$

সুতরাং ধারাটির সমষ্টি আছে এবং $S_\infty=\dfrac{a}{1-r}$।

::: fig চিত্র: $a=1$ হলে $S_n$ এর চলন; $r=\dfrac12$ হলে সীমা $2$, $r=-\dfrac12$ হলে সীমা $\dfrac23$
<svg viewBox="0 0 560 270" width="520" class="anim">
<line x1="50" y1="185" x2="450" y2="185" class="grid"/><text x="42" y="189" class="num" text-anchor="end">0.5</text>
<line x1="50" y1="140" x2="450" y2="140" class="grid"/><text x="42" y="144" class="num" text-anchor="end">1</text>
<line x1="50" y1="95" x2="450" y2="95" class="grid"/><text x="42" y="99" class="num" text-anchor="end">1.5</text>
<line x1="50" y1="50" x2="450" y2="50" class="grid"/><text x="42" y="54" class="num" text-anchor="end">2</text>
<line x1="50" y1="230" x2="470" y2="230" class="axis arrow"/><line x1="50" y1="230" x2="50" y2="20" class="axis arrow"/>
<line x1="98" y1="227" x2="98" y2="233" class="thin"/><text x="98" y="249" class="num" text-anchor="middle">1</text>
<line x1="146" y1="227" x2="146" y2="233" class="thin"/><text x="146" y="249" class="num" text-anchor="middle">2</text>
<line x1="194" y1="227" x2="194" y2="233" class="thin"/><text x="194" y="249" class="num" text-anchor="middle">3</text>
<line x1="242" y1="227" x2="242" y2="233" class="thin"/><text x="242" y="249" class="num" text-anchor="middle">4</text>
<line x1="290" y1="227" x2="290" y2="233" class="thin"/><text x="290" y="249" class="num" text-anchor="middle">5</text>
<line x1="338" y1="227" x2="338" y2="233" class="thin"/><text x="338" y="249" class="num" text-anchor="middle">6</text>
<line x1="386" y1="227" x2="386" y2="233" class="thin"/><text x="386" y="249" class="num" text-anchor="middle">7</text>
<line x1="434" y1="227" x2="434" y2="233" class="thin"/><text x="434" y="249" class="num" text-anchor="middle">8</text>
<text x="42" y="244" class="num" text-anchor="end">0</text><text x="478" y="235" class="lbl">n</text><text x="62" y="26" class="lbl">S<tspan dy="4" font-size="10">n</tspan></text>
<line x1="50" y1="50" x2="450" y2="50" class="dash aux s1"/><text x="458" y="55" class="bn tA s1">সীমা 2</text>
<line x1="50" y1="170" x2="450" y2="170" class="dash hl s1"/><text x="458" y="175" class="bn tB s1">সীমা 2/3</text>
<line x1="98" y1="140" x2="146" y2="95" class="thin sA s3"/>
<line x1="146" y1="95" x2="194" y2="72.5" class="thin sA s4"/>
<line x1="194" y1="72.5" x2="242" y2="61.2" class="thin sA s5"/>
<line x1="242" y1="61.2" x2="290" y2="55.6" class="thin sA s6"/>
<line x1="290" y1="55.6" x2="338" y2="52.8" class="thin sA s7"/>
<line x1="338" y1="52.8" x2="386" y2="51.4" class="thin sA s8"/>
<line x1="386" y1="51.4" x2="434" y2="50.7" class="thin sA s9"/>
<circle cx="98" cy="140" r="3.5" class="dot s2"/>
<circle cx="146" cy="95" r="3.5" class="dot s3"/>
<circle cx="194" cy="72.5" r="3.5" class="dot s4"/>
<circle cx="242" cy="61.2" r="3.5" class="dot s5"/>
<circle cx="290" cy="55.6" r="3.5" class="dot s6"/>
<circle cx="338" cy="52.8" r="3.5" class="dot s7"/>
<circle cx="386" cy="51.4" r="3.5" class="dot s8"/>
<circle cx="434" cy="50.7" r="3.5" class="dot s9"/>
<line x1="98" y1="140" x2="146" y2="185" class="thin sB s3"/>
<line x1="146" y1="185" x2="194" y2="162.5" class="thin sB s4"/>
<line x1="194" y1="162.5" x2="242" y2="173.8" class="thin sB s5"/>
<line x1="242" y1="173.8" x2="290" y2="168.1" class="thin sB s6"/>
<line x1="290" y1="168.1" x2="338" y2="170.9" class="thin sB s7"/>
<line x1="338" y1="170.9" x2="386" y2="169.5" class="thin sB s8"/>
<line x1="386" y1="169.5" x2="434" y2="170.2" class="thin sB s9"/>
<circle cx="98" cy="140" r="3.5" class="dot s2"/>
<circle cx="146" cy="185" r="3.5" class="dot s3"/>
<circle cx="194" cy="162.5" r="3.5" class="dot s4"/>
<circle cx="242" cy="173.8" r="3.5" class="dot s5"/>
<circle cx="290" cy="168.1" r="3.5" class="dot s6"/>
<circle cx="338" cy="170.9" r="3.5" class="dot s7"/>
<circle cx="386" cy="169.5" r="3.5" class="dot s8"/>
<circle cx="434" cy="170.2" r="3.5" class="dot s9"/>
<text x="190" y="42" class="num tA s3">r = 1/2</text><text x="190" y="202" class="num tB s3">r = −1/2</text></svg>
:::

$r$ ধনাত্মক হলে (এখানে $a>0$) $S_n$ একদিক থেকে সীমার দিকে ওঠে। $r$ ঋণাত্মক হলে $S_n$ একবার সীমার ওপরে, একবার নিচে থাকে, কিন্তু দোলা ক্রমশ ছোট হয়। দুই ক্ষেত্রেই গন্তব্য নির্দিষ্ট।

#### ক্ষেত্র (খ): $|r|>1$, অর্থাৎ $r>1$ অথবা $r<-1$

$n$ বাড়লে $|r^n|$ সীমাহীনভাবে বাড়ে, তাই $S_n$ কোনো নির্দিষ্ট সংখ্যার কাছে স্থির হয় না। যেমন $1+2+4+8+\cdots$ এর আংশিক সমষ্টি $1,3,7,15,\ldots$; আর $1-2+4-8+\cdots$ এর আংশিক সমষ্টি $1,-1,3,-5,\ldots$। **সমষ্টি নেই।**

#### ক্ষেত্র (গ): $r=-1$

ধারাটি হয় $a-a+a-a+\cdots$। $n$ জোড় হলে $(-1)^n=1$, বিজোড় হলে $(-1)^n=-1$। তাই

$$S_n=\frac{a\{1-(-1)^n\}}{2}=\begin{cases}a, & n\text{ বিজোড়}\\ 0, & n\text{ জোড়}\end{cases}$$

$S_n$ চিরকাল $a$ আর $0$-এর মধ্যে লাফায়, প্রান্তীয় মান পাওয়া যায় না। **সমষ্টি নেই।**

#### ক্ষেত্র (ঘ): $r=1$

এখানে হর $1-r=0$, তাই ওপরের সূত্র চলে না; সরাসরি যোগ করতে হয়। ধারাটি $a+a+a+\cdots$, অতএব $S_n=na$। $n$ বাড়ালে $|na|$ সীমাহীনভাবে বাড়ে। **সমষ্টি নেই।**

::: fig চিত্র: $a=1$ ধরে চার ক্ষেত্রে $S_n$ (অনুভূমিক অক্ষে $n$; উল্লম্ব স্কেল প্রতিটিতে আলাদা)
<svg viewBox="0 0 560 220" width="540" class="anim">
<line x1="16" y1="150" x2="134" y2="150" class="axis s1"/><line x1="16" y1="150" x2="16" y2="38" class="axis s1"/>
<text x="74" y="24" class="num b s1" text-anchor="middle">r = 1/2</text>
<line x1="16" y1="70" x2="134" y2="70" class="dash aux s1"/>
<circle cx="33" cy="110" r="3" class="dot s1"/>
<text x="33" y="165" class="num s1" text-anchor="middle" style="font-size:10px">1</text>
<line x1="33" y1="110" x2="50" y2="90" class="thin sC s1"/>
<circle cx="50" cy="90" r="3" class="dot s1"/>
<text x="50" y="165" class="num s1" text-anchor="middle" style="font-size:10px">2</text>
<line x1="50" y1="90" x2="67" y2="80" class="thin sC s1"/>
<circle cx="67" cy="80" r="3" class="dot s1"/>
<text x="67" y="165" class="num s1" text-anchor="middle" style="font-size:10px">3</text>
<line x1="67" y1="80" x2="84" y2="75" class="thin sC s1"/>
<circle cx="84" cy="75" r="3" class="dot s1"/>
<text x="84" y="165" class="num s1" text-anchor="middle" style="font-size:10px">4</text>
<line x1="84" y1="75" x2="101" y2="72.5" class="thin sC s1"/>
<circle cx="101" cy="72.5" r="3" class="dot s1"/>
<text x="101" y="165" class="num s1" text-anchor="middle" style="font-size:10px">5</text>
<line x1="101" y1="72.5" x2="118" y2="71.2" class="thin sC s1"/>
<circle cx="118" cy="71.2" r="3" class="dot s1"/>
<text x="118" y="165" class="num s1" text-anchor="middle" style="font-size:10px">6</text>
<text x="74" y="190" class="bn b tC s1" text-anchor="middle">সমষ্টি আছে: 2</text>
<line x1="154" y1="150" x2="272" y2="150" class="axis s2"/><line x1="154" y1="150" x2="154" y2="38" class="axis s2"/>
<text x="212" y="24" class="num b s2" text-anchor="middle">r = 2</text>
<circle cx="179" cy="143.4" r="3" class="dot s2"/>
<text x="179" y="165" class="num s2" text-anchor="middle" style="font-size:10px">1</text>
<line x1="179" y1="143.4" x2="204" y2="130.2" class="thin sB s2"/>
<circle cx="204" cy="130.2" r="3" class="dot s2"/>
<text x="204" y="165" class="num s2" text-anchor="middle" style="font-size:10px">2</text>
<line x1="204" y1="130.2" x2="229" y2="103.8" class="thin sB s2"/>
<circle cx="229" cy="103.8" r="3" class="dot s2"/>
<text x="229" y="165" class="num s2" text-anchor="middle" style="font-size:10px">3</text>
<line x1="229" y1="103.8" x2="254" y2="51" class="thin sB s2"/>
<circle cx="254" cy="51" r="3" class="dot s2"/>
<text x="254" y="165" class="num s2" text-anchor="middle" style="font-size:10px">4</text>
<text x="212" y="190" class="bn b tB s2" text-anchor="middle">সীমাহীন বাড়ে</text>
<line x1="292" y1="150" x2="410" y2="150" class="axis s3"/><line x1="292" y1="150" x2="292" y2="38" class="axis s3"/>
<text x="350" y="24" class="num b s3" text-anchor="middle">r = −1</text>
<circle cx="309" cy="110" r="3" class="dot s3"/>
<text x="309" y="165" class="num s3" text-anchor="middle" style="font-size:10px">1</text>
<line x1="309" y1="110" x2="326" y2="150" class="thin sB s3"/>
<circle cx="326" cy="150" r="3" class="dot s3"/>
<text x="326" y="165" class="num s3" text-anchor="middle" style="font-size:10px">2</text>
<line x1="326" y1="150" x2="343" y2="110" class="thin sB s3"/>
<circle cx="343" cy="110" r="3" class="dot s3"/>
<text x="343" y="165" class="num s3" text-anchor="middle" style="font-size:10px">3</text>
<line x1="343" y1="110" x2="360" y2="150" class="thin sB s3"/>
<circle cx="360" cy="150" r="3" class="dot s3"/>
<text x="360" y="165" class="num s3" text-anchor="middle" style="font-size:10px">4</text>
<line x1="360" y1="150" x2="377" y2="110" class="thin sB s3"/>
<circle cx="377" cy="110" r="3" class="dot s3"/>
<text x="377" y="165" class="num s3" text-anchor="middle" style="font-size:10px">5</text>
<line x1="377" y1="110" x2="394" y2="150" class="thin sB s3"/>
<circle cx="394" cy="150" r="3" class="dot s3"/>
<text x="394" y="165" class="num s3" text-anchor="middle" style="font-size:10px">6</text>
<text x="350" y="190" class="bn b tB s3" text-anchor="middle">1 আর 0-তে দোলে</text>
<line x1="430" y1="150" x2="548" y2="150" class="axis s4"/><line x1="430" y1="150" x2="430" y2="38" class="axis s4"/>
<text x="488" y="24" class="num b s4" text-anchor="middle">r = 1</text>
<circle cx="447" cy="134" r="3" class="dot s4"/>
<text x="447" y="165" class="num s4" text-anchor="middle" style="font-size:10px">1</text>
<line x1="447" y1="134" x2="464" y2="118" class="thin sB s4"/>
<circle cx="464" cy="118" r="3" class="dot s4"/>
<text x="464" y="165" class="num s4" text-anchor="middle" style="font-size:10px">2</text>
<line x1="464" y1="118" x2="481" y2="102" class="thin sB s4"/>
<circle cx="481" cy="102" r="3" class="dot s4"/>
<text x="481" y="165" class="num s4" text-anchor="middle" style="font-size:10px">3</text>
<line x1="481" y1="102" x2="498" y2="86" class="thin sB s4"/>
<circle cx="498" cy="86" r="3" class="dot s4"/>
<text x="498" y="165" class="num s4" text-anchor="middle" style="font-size:10px">4</text>
<line x1="498" y1="86" x2="515" y2="70" class="thin sB s4"/>
<circle cx="515" cy="70" r="3" class="dot s4"/>
<text x="515" y="165" class="num s4" text-anchor="middle" style="font-size:10px">5</text>
<line x1="515" y1="70" x2="532" y2="54" class="thin sB s4"/>
<circle cx="532" cy="54" r="3" class="dot s4"/>
<text x="532" y="165" class="num s4" text-anchor="middle" style="font-size:10px">6</text>
<text x="488" y="190" class="bn b tB s4" text-anchor="middle">সীমাহীন বাড়ে</text>
</svg>
:::

::: cards এক নজরে চার ক্ষেত্র
- **$|r|<1$ : সমষ্টি আছে**
  $r^n\to0$, তাই $S_\infty=\dfrac{a}{1-r}$
- **$|r|>1$ : সমষ্টি নেই**
  $|r^n|$ সীমাহীন বাড়ে
- **$r=-1$ : সমষ্টি নেই**
  $S_n$ কেবল $a$ ও $0$-এর মধ্যে দোলে
- **$r=1$ : সমষ্টি নেই**
  $S_n=na$, সীমাহীন বাড়ে
:::

### মূল নিয়ম

::: formula অসীম গুণোত্তর ধারার সমষ্টি
$|r|<1$ অর্থাৎ $-1<r<1$ হলে $a+ar+ar^2+\cdots$ ধারাটির সমষ্টি
$$S_\infty=\frac{a}{1-r}$$
$r$-এর অন্য সব মানের জন্য অসীম ধারাটির **সমষ্টি নেই**।
:::

সমষ্টি থাকলে তাকে $S_\infty$ (বা শুধু $S$) লেখা হয় এবং বলা হয় ধারাটির **অসীমতক সমষ্টি**।

::: fig চিত্র: $r$-এর কোন মানে সমষ্টি আছে ($r=-1$ ও $r=1$ বাদ)
<svg viewBox="0 0 560 130" width="520" class="anim">
<rect x="200" y="48" width="160" height="24" class="fillC sC s2"/>
<rect x="30" y="48" width="170" height="24" class="fillB sB s3"/><rect x="360" y="48" width="170" height="24" class="fillB sB s3"/>
<line x1="20" y1="60" x2="540" y2="60" class="axis arrow2 s1"/>
<line x1="40" y1="55" x2="40" y2="65" class="s1"/><text x="40" y="92" class="num s1" text-anchor="middle">−3</text>
<line x1="120" y1="55" x2="120" y2="65" class="s1"/><text x="120" y="92" class="num s1" text-anchor="middle">−2</text>
<line x1="200" y1="55" x2="200" y2="65" class="s1"/><text x="200" y="92" class="num s1" text-anchor="middle">−1</text>
<line x1="280" y1="55" x2="280" y2="65" class="s1"/><text x="280" y="92" class="num s1" text-anchor="middle">0</text>
<line x1="360" y1="55" x2="360" y2="65" class="s1"/><text x="360" y="92" class="num s1" text-anchor="middle">1</text>
<line x1="440" y1="55" x2="440" y2="65" class="s1"/><text x="440" y="92" class="num s1" text-anchor="middle">2</text>
<line x1="520" y1="55" x2="520" y2="65" class="s1"/><text x="520" y="92" class="num s1" text-anchor="middle">3</text>
<circle cx="200" cy="60" r="5" class="fillW sB s4"/><circle cx="360" cy="60" r="5" class="fillW sB s4"/>
<text x="280" y="36" class="bn b tC s2" text-anchor="middle">সমষ্টি আছে</text><text x="112" y="36" class="bn b tB s3" text-anchor="middle">সমষ্টি নেই</text><text x="448" y="36" class="bn b tB s3" text-anchor="middle">সমষ্টি নেই</text>
<text x="200" y="116" class="bn tB s4" text-anchor="middle">এখানেও নেই</text><text x="360" y="116" class="bn tB s4" text-anchor="middle">এখানেও নেই</text><text x="550" y="82" class="lbl s1" text-anchor="middle">r</text></svg>
:::

::: compare $S_n$ বনাম $S_\infty$
| বৈশিষ্ট্য | আংশিক সমষ্টি $S_n$ | অসীমতক সমষ্টি $S_\infty$ |
|---|---|---|
| কী বোঝায় | প্রথম $n$টি পদের যোগফল | $n\to\infty$ হলে $S_n$ এর প্রান্তীয় মান |
| সূত্র | $\dfrac{a(1-r^n)}{1-r}$ | $\dfrac{a}{1-r}$ |
| শর্ত | $r\neq1$ ($r=1$ হলে $na$) | $-1<r<1$ |
| সব সময় আছে? | হ্যাঁ | না, শুধু শর্ত মানলে |
:::

::: steps অসীমতক সমষ্টি নির্ণয়ের ধাপ
1. **$a$ ও $r$ বের করো:** $a$ হলো প্রথম পদ, $r=\dfrac{\text{দ্বিতীয় পদ}}{\text{প্রথম পদ}}$; পরের জোড়া পদ দিয়ে মিলিয়ে নাও।
2. **শর্ত যাচাই করো:** $|r|<1$ কি না, খাতায় লিখে দেখাও। না হলে "সমষ্টি নেই" লিখে থামো।
3. **সূত্রে বসাও:** $S_\infty=\dfrac{a}{1-r}$; $r$ ঋণাত্মক হলে হর হবে $1+|r|$।
:::

::: warn শর্ত না দেখে সূত্রে বসানো
$1+2+4+8+\cdots$ ধারায় $a=1,\ r=2$। না ভেবে সূত্রে বসালে আসে $\dfrac{1}{1-2}=-1$। কিন্তু ধনাত্মক সংখ্যা যোগ করে ঋণাত্মক ফল অসম্ভব! এখানে $|r|=2>1$, তাই সমষ্টিই নেই। $|r|\geq1$ হলে $\dfrac{a}{1-r}$ সূত্র **কখনোই** বসবে না।
:::

::: warn $r<1$ আর $|r|<1$ এক নয়
$r=-3$ হলে $r<1$ সত্য, কিন্তু $|r|=3>1$, তাই সমষ্টি নেই। শর্ত লেখার সময় মডুলাস চিহ্ন বাদ দেবে না।
:::
