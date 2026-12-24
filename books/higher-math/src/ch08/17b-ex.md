### সৃজনশীল প্রশ্ন

::: q ৫
$a\cos\theta-b\sin\theta=p$

(ক) $A=\dfrac{\pi}{3}$ হলে দেখাও যে, $\tan2A=\dfrac{2\tan A}{1-\tan^2A}$

(খ) প্রমাণ করো যে, $a\sin\theta+b\cos\theta=\pm\sqrt{a^2+b^2-p^2}$

(গ) $a=\sqrt3$, $b=1$ এবং $p=2$ হলে, উদ্দীপকের সমীকরণটি সমাধান করো। যেখানে, $0<\theta<2\pi$
:::
::: sol
**(ক)** $A=\dfrac{\pi}{3}$ দুই পক্ষে আলাদা করে বসিয়ে দেখি।

$$\begin{aligned}
\text{বামপক্ষ} &= \tan2A = \tan\frac{2\pi}{3} \\[9pt]
&= \tan\left(\pi-\frac{\pi}{3}\right) \\[9pt]
&= -\tan\frac{\pi}{3} \qquad [\because\ \tan(\pi-\theta)=-\tan\theta] \\[6pt]
&= -\sqrt3
\end{aligned}$$

$$\begin{aligned}
\text{ডানপক্ষ} &= \frac{2\tan A}{1-\tan^2A} = \frac{2\tan\dfrac{\pi}{3}}{1-\tan^2\dfrac{\pi}{3}} \\[9pt]
&= \frac{2\sqrt3}{1-(\sqrt3)^2} \\[9pt]
&= \frac{2\sqrt3}{1-3} = \frac{2\sqrt3}{-2} \\[6pt]
&= -\sqrt3
\end{aligned}$$

$\therefore\ \tan2A=\dfrac{2\tan A}{1-\tan^2A}$ **(দেখানো হলো)**

**(খ)** দেওয়া আছে, $a\cos\theta-b\sin\theta=p$। উভয়পক্ষ বর্গ করি।

$$\begin{aligned}
&(a\cos\theta-b\sin\theta)^2=p^2 \\
\Rightarrow\ & a^2\cos^2\theta-2ab\sin\theta\cos\theta+b^2\sin^2\theta=p^2
\end{aligned}$$

লক্ষ্য $a\sin\theta+b\cos\theta$, তাই $\cos^2\theta=1-\sin^2\theta$ এবং $\sin^2\theta=1-\cos^2\theta$ বসাই।

$$\begin{aligned}
\Rightarrow\ & a^2(1-\sin^2\theta)-2ab\sin\theta\cos\theta+b^2(1-\cos^2\theta)=p^2 \\
\Rightarrow\ & a^2-a^2\sin^2\theta-2ab\sin\theta\cos\theta+b^2-b^2\cos^2\theta=p^2 \\
\Rightarrow\ & a^2+b^2-p^2=a^2\sin^2\theta+2ab\sin\theta\cos\theta+b^2\cos^2\theta \\
\Rightarrow\ & a^2+b^2-p^2=(a\sin\theta+b\cos\theta)^2
\end{aligned}$$

উভয়পক্ষের বর্গমূল নিয়ে পাই

$\therefore\ a\sin\theta+b\cos\theta=\pm\sqrt{a^2+b^2-p^2}$ **(প্রমাণিত)**

**(গ)** $a=\sqrt3$, $b=1$, $p=2$ বসালে সমীকরণটি হয়

$$\sqrt3\cos\theta-\sin\theta=2 \qquad\cdots\cdots(1)$$

$$\begin{aligned}
\Rightarrow\ & \sqrt3\cos\theta-2=\sin\theta \\
\Rightarrow\ & (\sqrt3\cos\theta-2)^2=\sin^2\theta \qquad[\text{বর্গ করে}] \\
\Rightarrow\ & 3\cos^2\theta-4\sqrt3\cos\theta+4=1-\cos^2\theta \\
\Rightarrow\ & 4\cos^2\theta-4\sqrt3\cos\theta+3=0 \\
\Rightarrow\ & (2\cos\theta)^2-2\cdot2\cos\theta\cdot\sqrt3+(\sqrt3)^2=0 \\
\Rightarrow\ & (2\cos\theta-\sqrt3)^2=0 \\[6pt]
\Rightarrow\ & \cos\theta=\frac{\sqrt3}{2}
\end{aligned}$$

$\cos\theta$ ধনাত্মক, তাই $\theta$ প্রথম বা চতুর্থ চতুর্ভাগে।

$$\cos\theta=\cos\frac{\pi}{6}\quad\text{অথবা}\quad\cos\theta=\cos\left(2\pi-\frac{\pi}{6}\right)=\cos\frac{11\pi}{6}$$

$0<\theta<2\pi$ সীমায় সম্ভাব্য মান $\theta=\dfrac{\pi}{6},\ \dfrac{11\pi}{6}$। বর্গ করা হয়েছে বলে মান দুটি $(1)$ সমীকরণে বসিয়ে পরীক্ষা করতেই হবে।

| $\theta$ | $\cos\theta$ | $\sin\theta$ | $\sqrt3\cos\theta-\sin\theta$ | সিদ্ধান্ত |
|---|---|---|---|---|
| $\dfrac{\pi}{6}$ | $\dfrac{\sqrt3}{2}$ | $\dfrac12$ | $\dfrac32-\dfrac12=1\neq2$ | গ্রহণযোগ্য নয় |
| $\dfrac{11\pi}{6}$ | $\dfrac{\sqrt3}{2}$ | $-\dfrac12$ | $\dfrac32+\dfrac12=2$ | গ্রহণযোগ্য |

::: fig চিত্র: একক বৃত্তে $\cos\theta=\dfrac{\sqrt3}{2}$ এর দুটি অবস্থান; সমীকরণ সিদ্ধ হয় শুধু চতুর্থ চতুর্ভাগেরটিতে
<svg viewBox="0 0 340 255" width="320" class="anim">
<line x1="40" y1="130" x2="260" y2="130" class="axis arrow"/>
<line x1="150" y1="235" x2="150" y2="25" class="axis arrow"/>
<text x="269" y="135" class="lbl" text-anchor="middle">X</text>
<text x="150" y="18" class="lbl" text-anchor="middle">Y</text>
<circle cx="150" cy="130" r="85" pathLength="1" class="draw s1"/>
<text x="140" y="146" class="lbl" text-anchor="middle">O</text>
<line x1="150" y1="130" x2="223.6" y2="87.5" class="thick sB s2"/>
<circle cx="223.6" cy="87.5" r="3" class="dot s2"/>
<text x="235.6" y="73.5" class="num tB s2" text-anchor="start">θ = π/6</text>
<text x="235.6" y="90.5" class="bn tB s2" text-anchor="start">গ্রহণযোগ্য নয়</text>
<line x1="150" y1="130" x2="223.6" y2="172.5" class="thick sD s3"/>
<circle cx="223.6" cy="172.5" r="3" class="dot s3"/>
<text x="235.6" y="188.5" class="num tD s3" text-anchor="start">θ = 11π/6</text>
<text x="235.6" y="205.5" class="bn tD s3" text-anchor="start">গ্রহণযোগ্য</text>
<line x1="223.6" y1="87.5" x2="223.6" y2="172.5" class="dash aux s4"/>
</svg>
:::

**উত্তর:** $\theta=\dfrac{11\pi}{6}$

::: warn অবান্তর মূল
$\sqrt3\cos\theta-2=\sin\theta$ আর $\sqrt3\cos\theta-2=-\sin\theta$, দুটো বর্গ করলে একই সমীকরণ হয়। $\dfrac{\pi}{6}$ আসলে দ্বিতীয়টির মূল, আমাদের সমীকরণের নয়। তাই বর্গ করার পর আসল সমীকরণে না বসিয়ে $\dfrac{\pi}{6}$ লিখে দিলে উত্তর ভুল হবে।
:::
:::

::: q ৬
$p=\tan\theta,\ q=\cot\theta$

(ক) $9$ টা $15$ মিনিটের সময় ঘণ্টা ও মিনিটের কাঁটার মধ্যবর্তী কোণের পরিমাণ নির্ণয় করো।

(খ) $p+q=2$ হলে দেখাও যে, $p^n+q^n=2$

(গ) $q=\dfrac34$ এবং $\pi<\theta<\dfrac{3\pi}{2}$ হলে, $\dfrac{\cot(-\theta)+\mathrm{cosec}\,\theta}{\cos\theta+\sin(-\theta)}$ এর মান নির্ণয় করো।
:::
::: sol
**(ক)** ঘড়ির $60$ ঘরে $360^\circ$, তাই প্রতি ঘর $=\dfrac{360^\circ}{60}=6^\circ$।

- মিনিটের কাঁটা থাকে $3$ এর দাগে, অর্থাৎ $12$ থেকে ঘড়ির কাঁটার দিকে $15$ ঘর দূরে।

- ঘণ্টার কাঁটা $60$ মিনিটে $5$ ঘর যায়, তাই $15$ মিনিটে যায় $\dfrac{5}{60}\times15=1\dfrac14$ ঘর। কাঁটাটি $9$ এর দাগ ($45$ ঘর) পেরিয়ে $1\dfrac14$ ঘর এগিয়ে আছে।

$9$ থেকে $12$ পর্যন্ত $15$ ঘর, তার মধ্যে $1\dfrac14$ ঘর পার হয়ে গেছে। তাই ঘণ্টার কাঁটা থেকে মিনিটের কাঁটা পর্যন্ত

$$\left(15-1\tfrac14\right)+15=28\tfrac34\ \text{ঘর}$$

$$\therefore\ \text{মধ্যবর্তী কোণ}=28\tfrac34\times6^\circ=172.5^\circ=172^\circ30'$$

::: fig চিত্র: $9$ টা $15$ মিনিটে ঘড়ির দুই কাঁটা
<svg viewBox="0 0 260 260" width="270" class="anim">
<circle cx="130" cy="130" r="112" class="fillW"/>
<line x1="130.0" y1="18.0" x2="130.0" y2="28.0"/>
<line x1="141.7" y1="18.6" x2="141.2" y2="23.6" class="thin"/>
<line x1="153.3" y1="20.4" x2="152.2" y2="25.3" class="thin"/>
<line x1="164.6" y1="23.5" x2="163.1" y2="28.2" class="thin"/>
<line x1="175.6" y1="27.7" x2="173.5" y2="32.3" class="thin"/>
<line x1="186.0" y1="33.0" x2="181.0" y2="41.7"/>
<line x1="195.8" y1="39.4" x2="192.9" y2="43.4" class="thin"/>
<line x1="204.9" y1="46.8" x2="201.6" y2="50.5" class="thin"/>
<line x1="213.2" y1="55.1" x2="209.5" y2="58.4" class="thin"/>
<line x1="220.6" y1="64.2" x2="216.6" y2="67.1" class="thin"/>
<line x1="227.0" y1="74.0" x2="218.3" y2="79.0"/>
<line x1="232.3" y1="84.4" x2="227.7" y2="86.5" class="thin"/>
<line x1="236.5" y1="95.4" x2="231.8" y2="96.9" class="thin"/>
<line x1="239.6" y1="106.7" x2="234.7" y2="107.8" class="thin"/>
<line x1="241.4" y1="118.3" x2="236.4" y2="118.8" class="thin"/>
<line x1="242.0" y1="130.0" x2="232.0" y2="130.0"/>
<line x1="241.4" y1="141.7" x2="236.4" y2="141.2" class="thin"/>
<line x1="239.6" y1="153.3" x2="234.7" y2="152.2" class="thin"/>
<line x1="236.5" y1="164.6" x2="231.8" y2="163.1" class="thin"/>
<line x1="232.3" y1="175.6" x2="227.7" y2="173.5" class="thin"/>
<line x1="227.0" y1="186.0" x2="218.3" y2="181.0"/>
<line x1="220.6" y1="195.8" x2="216.6" y2="192.9" class="thin"/>
<line x1="213.2" y1="204.9" x2="209.5" y2="201.6" class="thin"/>
<line x1="204.9" y1="213.2" x2="201.6" y2="209.5" class="thin"/>
<line x1="195.8" y1="220.6" x2="192.9" y2="216.6" class="thin"/>
<line x1="186.0" y1="227.0" x2="181.0" y2="218.3"/>
<line x1="175.6" y1="232.3" x2="173.5" y2="227.7" class="thin"/>
<line x1="164.6" y1="236.5" x2="163.1" y2="231.8" class="thin"/>
<line x1="153.3" y1="239.6" x2="152.2" y2="234.7" class="thin"/>
<line x1="141.7" y1="241.4" x2="141.2" y2="236.4" class="thin"/>
<line x1="130.0" y1="242.0" x2="130.0" y2="232.0"/>
<line x1="118.3" y1="241.4" x2="118.8" y2="236.4" class="thin"/>
<line x1="106.7" y1="239.6" x2="107.8" y2="234.7" class="thin"/>
<line x1="95.4" y1="236.5" x2="96.9" y2="231.8" class="thin"/>
<line x1="84.4" y1="232.3" x2="86.5" y2="227.7" class="thin"/>
<line x1="74.0" y1="227.0" x2="79.0" y2="218.3"/>
<line x1="64.2" y1="220.6" x2="67.1" y2="216.6" class="thin"/>
<line x1="55.1" y1="213.2" x2="58.4" y2="209.5" class="thin"/>
<line x1="46.8" y1="204.9" x2="50.5" y2="201.6" class="thin"/>
<line x1="39.4" y1="195.8" x2="43.4" y2="192.9" class="thin"/>
<line x1="33.0" y1="186.0" x2="41.7" y2="181.0"/>
<line x1="27.7" y1="175.6" x2="32.3" y2="173.5" class="thin"/>
<line x1="23.5" y1="164.6" x2="28.2" y2="163.1" class="thin"/>
<line x1="20.4" y1="153.3" x2="25.3" y2="152.2" class="thin"/>
<line x1="18.6" y1="141.7" x2="23.6" y2="141.2" class="thin"/>
<line x1="18.0" y1="130.0" x2="28.0" y2="130.0"/>
<line x1="18.6" y1="118.3" x2="23.6" y2="118.8" class="thin"/>
<line x1="20.4" y1="106.7" x2="25.3" y2="107.8" class="thin"/>
<line x1="23.5" y1="95.4" x2="28.2" y2="96.9" class="thin"/>
<line x1="27.7" y1="84.4" x2="32.3" y2="86.5" class="thin"/>
<line x1="33.0" y1="74.0" x2="41.7" y2="79.0"/>
<line x1="39.4" y1="64.2" x2="43.4" y2="67.1" class="thin"/>
<line x1="46.8" y1="55.1" x2="50.5" y2="58.4" class="thin"/>
<line x1="55.1" y1="46.8" x2="58.4" y2="50.5" class="thin"/>
<line x1="64.2" y1="39.4" x2="67.1" y2="43.4" class="thin"/>
<line x1="74.0" y1="33.0" x2="79.0" y2="41.7"/>
<line x1="84.4" y1="27.7" x2="86.5" y2="32.3" class="thin"/>
<line x1="95.4" y1="23.5" x2="96.9" y2="28.2" class="thin"/>
<line x1="106.7" y1="20.4" x2="107.8" y2="25.3" class="thin"/>
<line x1="118.3" y1="18.6" x2="118.8" y2="23.6" class="thin"/>
<text x="175.0" y="57.1" class="num" text-anchor="middle">1</text>
<text x="207.9" y="90.0" class="num" text-anchor="middle">2</text>
<text x="220.0" y="135.0" class="num" text-anchor="middle">3</text>
<text x="207.9" y="180.0" class="num" text-anchor="middle">4</text>
<text x="175.0" y="212.9" class="num" text-anchor="middle">5</text>
<text x="130.0" y="225.0" class="num" text-anchor="middle">6</text>
<text x="85.0" y="212.9" class="num" text-anchor="middle">7</text>
<text x="52.1" y="180.0" class="num" text-anchor="middle">8</text>
<text x="40.0" y="135.0" class="num" text-anchor="middle">9</text>
<text x="52.1" y="90.0" class="num" text-anchor="middle">10</text>
<text x="85.0" y="57.1" class="num" text-anchor="middle">11</text>
<text x="130.0" y="45.0" class="num" text-anchor="middle">12</text>
<line x1="130" y1="130" x2="206.0" y2="130.0" class="thick sA arrow s1"/>
<text x="168" y="150" class="bn small tA s1" text-anchor="middle">মিনিটের কাঁটা</text>
<line x1="130" y1="130" x2="75.5" y2="122.8" class="thick sB arrow s2"/>
<text x="92" y="150" class="bn small tB s2" text-anchor="middle">ঘণ্টার কাঁটা</text>
<path d="M 98.3 125.8 A 32 32 0 0 1 162.0 130.0" class="arc s3"/>
<text x="132" y="88" class="num s3" text-anchor="middle">172.5°</text>
<circle cx="130" cy="130" r="3.5" class="dot"/>
</svg>
:::

**যাচাই:** $12$ এর দাগ থেকে ঘণ্টার কাঁটা $9\times30^\circ+15\times0.5^\circ=277.5^\circ$ এবং মিনিটের কাঁটা $15\times6^\circ=90^\circ$ ঘুরেছে। পার্থক্য $187.5^\circ$ হলো প্রবৃদ্ধ কোণ; অন্য পাশের কোণ $360^\circ-187.5^\circ=172.5^\circ$।

**উত্তর:** $172.5^\circ$ বা $172^\circ30'$

::: warn
$9$ টা $15$ মিনিটে ঘণ্টার কাঁটা ঠিক $9$ এর দাগে থাকে না। সেটি ধরে নিলে ভুল করে $180^\circ$ পাবে।
:::

**(খ)** $p=\tan\theta$ ও $q=\cot\theta$ বলে $pq=\tan\theta\cot\theta=1$, অর্থাৎ $q=\dfrac1p$।

$$\begin{aligned}
& p+q=2 \\[6pt]
\Rightarrow\ & p+\frac1p=2 \\[6pt]
\Rightarrow\ & p^2+1=2p \\
\Rightarrow\ & p^2-2p+1=0 \\
\Rightarrow\ & (p-1)^2=0 \\
\Rightarrow\ & p=1
\end{aligned}$$

$$\therefore\ q=\frac1p=1$$

$$p^n+q^n=1^n+1^n=1+1=2$$

$\therefore\ p^n+q^n=2$ **(দেখানো হলো)**

**(গ)** $q=\cot\theta=\dfrac34$ এবং $\pi<\theta<\dfrac{3\pi}{2}$, তাই $\theta$ তৃতীয় চতুর্ভাগে। সেখানে $\sin\theta$, $\cos\theta$, $\mathrm{cosec}\,\theta$ ঋণাত্মক, $\tan\theta$ ও $\cot\theta$ ধনাত্মক।

$$\begin{aligned}
\mathrm{cosec}^2\theta &= 1+\cot^2\theta \\[6pt]
&= 1+\frac{9}{16}=\frac{25}{16} \\[9pt]
\therefore\ \mathrm{cosec}\,\theta &= -\frac54 \qquad[\text{তৃতীয় চতুর্ভাগে ঋণাত্মক}]
\end{aligned}$$

$$\therefore\ \sin\theta=\frac{1}{\mathrm{cosec}\,\theta}=-\frac45$$

$$\cos\theta=\cot\theta\cdot\sin\theta=\frac34\times\left(-\frac45\right)=-\frac35$$

::: fig চিত্র: তৃতীয় চতুর্ভাগে $\theta$ কোণ; $P(-3,-4)$ বিন্দুতে $\cot\theta=\dfrac{-3}{-4}=\dfrac34$ এবং $OP=5$
<svg viewBox="0 0 300 235" width="280" class="anim">
<line x1="45" y1="70" x2="270" y2="70" class="axis arrow"/>
<line x1="170" y1="220" x2="170" y2="22" class="axis arrow"/>
<text x="279" y="75" class="lbl" text-anchor="middle">X</text>
<text x="170" y="15" class="lbl" text-anchor="middle">Y</text>
<text x="182" y="88" class="lbl" text-anchor="middle">O</text>
<polygon points="170,70 80,70 80,190" class="fillB s2"/>
<path d="M91 70 v11 h-11" class="thin s2"/>
<line x1="170" y1="70" x2="80" y2="190" class="thick sB s1"/>
<circle cx="80" cy="190" r="3" class="dot s1"/>
<text x="80" y="208" class="num s1" text-anchor="middle">P(−3, −4)</text>
<text x="118" y="62" class="num s2" text-anchor="middle">3</text>
<text x="67" y="136" class="num s2" text-anchor="middle">4</text>
<text x="137" y="144" class="num s2" text-anchor="middle">5</text>
<path d="M 196.0 70.0 A 26 26 0 1 0 154.4 90.8" class="arc arrow s3"/>
<text x="198" y="48" class="lbl s3" text-anchor="middle">θ</text>
</svg>
:::

এখন $\cot(-\theta)=-\cot\theta$ এবং $\sin(-\theta)=-\sin\theta$ ব্যবহার করি।

$$\begin{aligned}
\frac{\cot(-\theta)+\mathrm{cosec}\,\theta}{\cos\theta+\sin(-\theta)}
&= \frac{-\cot\theta+\mathrm{cosec}\,\theta}{\cos\theta-\sin\theta} \\[9pt]
&= \frac{-\dfrac34+\left(-\dfrac54\right)}{-\dfrac35-\left(-\dfrac45\right)} \\[9pt]
&= \frac{-\dfrac84}{\dfrac15} \\[6pt]
&= -2\times5 \\
&= -10
\end{aligned}$$

**উত্তর:** $-10$
:::

### সংক্ষিপ্ত-উত্তর প্রশ্ন

::: q ৭
(ক) $0.9795$ রেডিয়ানকে ষাটমূলক পদ্ধতিতে প্রকাশ করো।

(খ) $\sec\left(-\dfrac{21\pi}{2}\right)$ এর মান নির্ণয় করো।

(গ) $\tan\dfrac{\pi}{12}\tan\dfrac{5\pi}{12}\tan\dfrac{7\pi}{12}\tan\dfrac{11\pi}{12}$ এর মান নির্ণয় করো।

(ঘ) $\sin\alpha=-\dfrac12,\ \dfrac{\pi}{2}<\alpha<\dfrac{3\pi}{2}$ হলে, $\alpha$ এর মান নির্ণয় করো।
:::
::: sol
**(ক)** আমরা জানি, $1$ রেডিয়ান $=\left(\dfrac{180}{\pi}\right)^\circ$। এখানে $\pi=3.1416$ ধরি।

$$\begin{aligned}
0.9795\ \text{রেডিয়ান} &= \left(\frac{0.9795\times180}{3.1416}\right)^\circ \\[9pt]
&= \left(\frac{176.31}{3.1416}\right)^\circ \\[6pt]
&\approx 56.121085^\circ
\end{aligned}$$

দশমিক অংশকে মিনিটে, তারপর মিনিটের দশমিক অংশকে সেকেন্ডে নিই।

$$0.121085^\circ=(0.121085\times60)'=7.2651'$$

$$0.2651'=(0.2651\times60)''\approx15.9''$$

**উত্তর:** $56^\circ7'15.9''$ (প্রায়)

**(খ)** ঋণাত্মক চিহ্ন আগে সরাই।

$$\begin{aligned}
\sec\left(-\frac{21\pi}{2}\right) &= \sec\frac{21\pi}{2} \qquad[\because\ \sec(-\theta)=\sec\theta] \\[9pt]
&= \sec\left(21\times\frac{\pi}{2}+0\right)
\end{aligned}$$

এখানে $n=21$ বিজোড়, তাই $\sec$ বদলে $\mathrm{cosec}$ হয়, আর $\dfrac{21\pi}{2}=5\times2\pi+\dfrac{\pi}{2}$ কোণের প্রান্তিকবাহু $y$-অক্ষের উপর।

$$\therefore\ \sec\left(-\frac{21\pi}{2}\right)=\mathrm{cosec}\,0,\ \text{যা অসংজ্ঞায়িত}$$

**অন্যভাবে:** $\cos\dfrac{21\pi}{2}=\cos\dfrac{\pi}{2}=0$, আর $\sec\theta=\dfrac{1}{\cos\theta}$। হর $0$ বলে মানটি নেই।

**উত্তর:** অসংজ্ঞায়িত (কোনো মান নেই)

**(গ)** প্রতিটি কোণকে $\dfrac{\pi}{12}$ দিয়ে প্রকাশ করি।

$$\begin{aligned}
\tan\frac{5\pi}{12} &= \tan\left(\frac{\pi}{2}-\frac{\pi}{12}\right)=\cot\frac{\pi}{12} \\[9pt]
\tan\frac{7\pi}{12} &= \tan\left(\frac{\pi}{2}+\frac{\pi}{12}\right)=-\cot\frac{\pi}{12} \\[9pt]
\tan\frac{11\pi}{12} &= \tan\left(\pi-\frac{\pi}{12}\right)=-\tan\frac{\pi}{12}
\end{aligned}$$

$$\begin{aligned}
&\tan\frac{\pi}{12}\tan\frac{5\pi}{12}\tan\frac{7\pi}{12}\tan\frac{11\pi}{12} \\[9pt]
&= \tan\frac{\pi}{12}\cdot\cot\frac{\pi}{12}\cdot\left(-\cot\frac{\pi}{12}\right)\cdot\left(-\tan\frac{\pi}{12}\right) \\[9pt]
&= \left(\tan\frac{\pi}{12}\cot\frac{\pi}{12}\right)\left(\cot\frac{\pi}{12}\tan\frac{\pi}{12}\right) \\[6pt]
&= 1\times1 \qquad[\because\ \tan\theta\cot\theta=1] \\
&= 1
\end{aligned}$$

**উত্তর:** $1$

**(ঘ)** $\sin\alpha$ ঋণাত্মক, তাই $\alpha$ তৃতীয় বা চতুর্থ চতুর্ভাগে। দেওয়া সীমা $\dfrac{\pi}{2}<\alpha<\dfrac{3\pi}{2}$ এর মধ্যে আছে শুধু দ্বিতীয় ও তৃতীয় চতুর্ভাগ। অতএব $\alpha$ **তৃতীয় চতুর্ভাগে**।

$$\begin{aligned}
\sin\alpha &= -\frac12 = -\sin\frac{\pi}{6} \\[9pt]
&= \sin\left(\pi+\frac{\pi}{6}\right) \qquad[\because\ \sin(\pi+\theta)=-\sin\theta] \\[9pt]
&= \sin\frac{7\pi}{6}
\end{aligned}$$

$$\therefore\ \alpha=\frac{7\pi}{6}$$

$\sin\dfrac{11\pi}{6}$ এর মানও $-\dfrac12$, কিন্তু $\dfrac{11\pi}{6}>\dfrac{3\pi}{2}$ বলে সেটি গ্রহণযোগ্য নয়।

::: fig চিত্র: একক বৃত্তে $y=-\dfrac12$ রেখা; রঙিন অংশটি দেওয়া সীমা $\dfrac{\pi}{2}<\alpha<\dfrac{3\pi}{2}$
<svg viewBox="0 0 350 250" width="330" class="anim">
<path d="M 150 45 A 85 85 0 0 0 150 215 Z" class="fillC s2"/>
<line x1="25" y1="130" x2="270" y2="130" class="axis arrow"/>
<line x1="150" y1="235" x2="150" y2="25" class="axis arrow"/>
<text x="279" y="135" class="lbl" text-anchor="middle">X</text>
<text x="150" y="18" class="lbl" text-anchor="middle">Y</text>
<circle cx="150" cy="130" r="85" pathLength="1" class="draw s1"/>
<text x="160" y="123" class="lbl" text-anchor="middle">O</text>
<line x1="30" y1="172.5" x2="262" y2="172.5" class="dash aux s3"/>
<text x="268" y="177.5" class="num tA s3" text-anchor="start">y = −1/2</text>
<line x1="150" y1="130" x2="76.4" y2="172.5" class="thick sB s4"/>
<circle cx="76.4" cy="172.5" r="3.5" class="dot s4"/>
<text x="70.4" y="192.5" class="num tB s4" text-anchor="end">α = 7π/6</text>
<circle cx="223.6" cy="172.5" r="3.5" class="dot s5"/>
<text x="231.6" y="194.5" class="bn small s5" text-anchor="start">11π/6 (সীমার বাইরে)</text>
</svg>
:::

**উত্তর:** $\alpha=\dfrac{7\pi}{6}$
:::
