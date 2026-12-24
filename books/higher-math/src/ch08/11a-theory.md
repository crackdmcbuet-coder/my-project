## ৮.৭ ঋণাত্মক, পূরক ও সম্পূরক কোণের অনুপাত

সূক্ষ্মকোণ $\theta$ $\left(0<\theta<\dfrac{\pi}{2}\right)$ এর অনুপাত তুমি জানো; বিভিন্ন চতুর্ভাগে অনুপাতের চিহ্নও জানো। এবার এই দুটি জ্ঞান জুড়ে আমরা $-\theta$, $\tfrac{\pi}{2}\pm\theta$, $\pi\pm\theta$ ধরনের কোণের অনুপাত বের করব — অর্থাৎ যেকোনো বড়ো বা ঋণাত্মক কোণের হিসাবকে ফিরিয়ে আনব চেনা সূক্ষ্মকোণে।

::: tree কোন কোন কোণ নিয়ে আলোচনা হবে
- **বিভিন্ন কোণের অনুপাত**
  - **এই অনুচ্ছেদ**
    - **ঋণাত্মক** — $-\theta$
    - **$\dfrac{\pi}{2}$-এর সাথে** — $\dfrac{\pi}{2}-\theta$ (পূরক), $\dfrac{\pi}{2}+\theta$
    - **$\pi$-এর সাথে** — $\pi+\theta$, $\pi-\theta$ (সম্পূরক)
  - **পরের অনুচ্ছেদ**
    - **বড়ো কোণ** — $\dfrac{3\pi}{2}\pm\theta$, $2\pi\pm\theta$
    - **সাধারণ রূপ** — $\dfrac{n\pi}{2}\pm\theta$, $n$ ধনাত্মক পূর্ণসংখ্যা
:::

::: concept মূল কৌশল: কোণ বদলায়, ত্রিভুজ বদলায় না
প্রান্তিক রশ্মির উপর $O$ থেকে $r$ দূরত্বে $(x,y)$ বিন্দু থাকলে $\sin\theta=\dfrac{y}{r}$, $\cos\theta=\dfrac{x}{r}$, $\tan\theta=\dfrac{y}{x}$ — চতুর্ভাগ যেটাই হোক।

$\theta$ কোণের রশ্মিতে $P(x,y)$ নিই। রশ্মিটিকে আয়নায় উল্টালে বা $\dfrac{\pi}{2}$, $\pi$ ঘোরালে $P$ গিয়ে পড়ে নতুন বিন্দু $Q$-তে। সমকোণী ত্রিভুজটির মাপ একই থাকে; কেবল স্থানাঙ্কের **চিহ্ন** বা **জায়গা** বদলায়। যেমন $P(4,3)$ হলে $OX$ রেখার আয়নায় তার প্রতিবিম্ব $Q(4,-3)$। তাই $Q$-এর স্থানাঙ্ক জানলেই নতুন কোণের সব অনুপাত জানা হয়ে যায়।
:::

::: steps প্রতিটি সূত্র বের করার একই চার ধাপ
1. **রশ্মি আঁকো:** $\angle XOA=\theta$ এবং নতুন কোণের রশ্মি $OA'$ আঁকো।
2. **বিন্দু নাও:** $OA$-তে $P(x,y)$ ও $OA'$-এ $Q$ নাও, যেন $OP=OQ=r$; দুটি থেকেই $x$-অক্ষে লম্ব টানো।
3. **সর্বসমতা দেখাও:** দুটি সমকোণী ত্রিভুজ সর্বসম; সেখান থেকে $Q$-এর স্থানাঙ্ক লেখো।
4. **অনুপাত লেখো:** $\sin=\dfrac{\text{কোটি}}{r}$, $\cos=\dfrac{\text{ভুজ}}{r}$, $\tan=\dfrac{\text{কোটি}}{\text{ভুজ}}$; বাকি তিনটি এদের বিপরীত।
:::

### $(-\theta)$ কোণের অনুপাত

::: concept আয়নার ছবি
$\theta$ মানে $OX$ থেকে ঘড়ির কাঁটার বিপরীতে ঘোরা, $-\theta$ মানে ঠিক ততটাই ঘড়ির কাঁটার দিকে ঘোরা। তাই দুটি রশ্মি $OX$ রেখার দুই পাশে একে অপরের প্রতিবিম্ব: ডানে-বামে দূরত্ব (ভুজ) একই, উপর-নিচ (কোটি) উল্টো।
:::

::: fig চিত্র: $P(x,y)$ ও তার প্রতিবিম্ব $Q(x,-y)$ — $OX$ রেখা আয়নার কাজ করে
<svg viewBox="0 0 440 320" width="420" class="anim">
<polygon points="220.0,160.0 314.2,160.0 314.2,94.0" class="fillA s2" style="stroke:none"/>
<polygon points="220.0,160.0 314.2,160.0 314.2,226.0" class="fillB s5" style="stroke:none"/>
<line x1="35.0" y1="160.0" x2="405.0" y2="160.0" class="axis arrow2"/>
<line x1="220.0" y1="298.0" x2="220.0" y2="22.0" class="axis arrow2"/>
<text x="417.0" y="165.0" class="lbl small" text-anchor="middle">X</text>
<text x="22.0" y="165.0" class="lbl small" text-anchor="middle">X′</text>
<text x="233.0" y="24.0" class="lbl small" text-anchor="middle">Y</text>
<text x="234.0" y="302.0" class="lbl small" text-anchor="middle">Y′</text>
<line x1="220.0" y1="160.0" x2="348.6" y2="69.9" pathLength="1" class="draw s1 sA arrow"/>
<text x="360.1" y="65.9" class="lbl tA s1" text-anchor="middle">A</text>
<path d="M 250.0 160.0 L 249.9 157.7 L 249.7 155.4 L 249.2 153.2 L 248.6 151.0 L 247.8 148.8 L 246.9 146.7 L 245.8 144.7 L 244.6 142.8" pathLength="1" class="draw arc sA s1"/>
<text x="261.0" y="152.1" class="lbl tA s1" text-anchor="middle">θ</text>
<line x1="314.2" y1="94.0" x2="314.2" y2="160.0" pathLength="1" class="draw s2 sA"/>
<circle cx="314.2" cy="94.0" r="3" class="dot s2"/>
<text x="324.2" y="102.0" class="lbl tA s2" text-anchor="start">P(x, y)</text>
<path d="M 305.2 160 v -9 h 9" class="thin s2"/>
<text x="211.0" y="176.0" class="lbl small" text-anchor="middle">O</text>
<path d="M 256.0 160.0 L 255.9 162.7 L 255.6 165.5 L 255.1 168.2 L 254.3 170.8 L 253.4 173.4 L 252.3 175.9 L 251.0 178.3 L 249.5 180.6" pathLength="1" class="draw arc arrow sB s3"/>
<text x="277.4" y="182.5" class="num b tB s3" text-anchor="middle">−θ</text>
<line x1="220.0" y1="160.0" x2="348.6" y2="250.1" pathLength="1" class="draw s4 sB arrow"/>
<text x="360.1" y="262.1" class="lbl tB s4" text-anchor="middle">A′</text>
<line x1="314.2" y1="226.0" x2="314.2" y2="160.0" pathLength="1" class="draw s5 sB"/>
<circle cx="314.2" cy="226.0" r="3" class="dot s5"/>
<path d="M 305.2 160 v 9 h 9" class="thin s5"/>
<text x="325.2" y="154.0" class="lbl s2" text-anchor="middle">N</text>
<text x="324.2" y="230.0" class="lbl tB b s6" text-anchor="start">Q(x, −y)</text>
<text x="275.9" y="111.5" class="lbl small tA s2" text-anchor="middle">r</text>
<text x="275.9" y="216.5" class="lbl small tB s5" text-anchor="middle">r</text>
<text x="290.0" y="155.0" class="lbl small tA s2" text-anchor="middle">x</text>
<text x="325.2" y="132.0" class="lbl small tA s2" text-anchor="middle">y</text>
<text x="325.2" y="198.0" class="lbl small tB s5" text-anchor="middle">y</text>
</svg>
:::

$OA$ রশ্মির উপর $P(x,y)$ নিয়ে $PN\perp OX$ আঁকি এবং $PN$-কে বাড়িয়ে $OA'$-কে $Q$ বিন্দুতে ছেদ করাই। $P$ প্রথম চতুর্ভাগে, তাই $x>0$, $y>0$; $ON=x$, $PN=y$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle PON=\angle QON$ | উভয়ের পরিমাণ $\theta$ |
| ২. $\angle ONP=\angle ONQ$ | $PQ\perp OX$, উভয়ই এক সমকোণ |
| ৩. $ON$ সাধারণ বাহু | — |
| ৪. $\triangle OPN\cong\triangle OQN$ | কোণ-বাহু-কোণ উপপাদ্য |
| ৫. $QN=PN=y$ এবং $OQ=OP=r$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |
| ৬. $Q$-এর স্থানাঙ্ক $(x,-y)$ | $Q$ চতুর্থ চতুর্ভাগে, কোটি ঋণাত্মক |

$$\begin{aligned}
\sin(-\theta)&=\frac{-y}{r}=-\frac{y}{r}=-\sin\theta\\[9pt]
\cos(-\theta)&=\frac{x}{r}=\cos\theta\\[9pt]
\tan(-\theta)&=\frac{-y}{x}=-\frac{y}{x}=-\tan\theta
\end{aligned}$$

বাকি তিনটি এদের বিপরীত ভগ্নাংশ, যেমন $\operatorname{cosec}(-\theta)=\dfrac{1}{\sin(-\theta)}=\dfrac{1}{-\sin\theta}=-\operatorname{cosec}\theta$।

::: formula $(-\theta)$ কোণের ছয়টি অনুপাত
$$\begin{aligned}
\sin(-\theta)&=-\sin\theta &\qquad \operatorname{cosec}(-\theta)&=-\operatorname{cosec}\theta\\
\cos(-\theta)&=\cos\theta & \sec(-\theta)&=\sec\theta\\
\tan(-\theta)&=-\tan\theta & \cot(-\theta)&=-\cot\theta
\end{aligned}$$
সূত্রগুলো প্রমাণ করা হলো $0<\theta<\dfrac{\pi}{2}$ ধরে, কিন্তু **যেকোনো** $\theta$-র জন্যই এগুলো সত্য (যেখানে অনুপাতটি সংজ্ঞায়িত)।
:::

যেকোনো $\theta$-র জন্য কেন সত্য? $P(x,y)$ যে চতুর্ভাগেই থাকুক, $OX$ রেখায় তার প্রতিবিম্ব সবসময় $(x,-y)$। উপরের হিসাবে $x$, $y$ ধনাত্মক কি না, তা কোথাও কাজে লাগেনি। একই যুক্তি এ অনুচ্ছেদের বাকি সূত্রগুলোর জন্যও খাটে।

::: tip কেবল দুটি অনুপাত "মাইনাস গিলে ফেলে"
$\cos$ ও তার বিপরীত $\sec$ — এ দুটিতে $-\theta$ আর $\theta$ একই। বাকি চারটিতে মাইনাস চিহ্ন বাইরে চলে আসে।
:::

::: example উদাহরণ ১৭
ধনাত্মক কোণের অনুপাতে প্রকাশ করে মান লেখো: $\sin\left(-\dfrac{\pi}{6}\right)$, $\cos\left(-\dfrac{\pi}{4}\right)$, $\tan\left(-\dfrac{\pi}{4}\right)$, $\operatorname{cosec}\left(-\dfrac{\pi}{3}\right)$, $\sec\left(-\dfrac{\pi}{3}\right)$, $\cot\left(-\dfrac{\pi}{6}\right)$।

::: sol
$\cos$ ও $\sec$-এ চিহ্ন বদলাবে না, বাকি চারটিতে মাইনাস বাইরে আসবে।
$$\begin{aligned}
\sin\left(-\frac{\pi}{6}\right)&=-\sin\frac{\pi}{6}=-\frac12 &\qquad \operatorname{cosec}\left(-\frac{\pi}{3}\right)&=-\operatorname{cosec}\frac{\pi}{3}=-\frac{2}{\sqrt3}\\[9pt]
\cos\left(-\frac{\pi}{4}\right)&=\cos\frac{\pi}{4}=\frac{1}{\sqrt2} & \sec\left(-\frac{\pi}{3}\right)&=\sec\frac{\pi}{3}=2\\[9pt]
\tan\left(-\frac{\pi}{4}\right)&=-\tan\frac{\pi}{4}=-1 & \cot\left(-\frac{\pi}{6}\right)&=-\cot\frac{\pi}{6}=-\sqrt3
\end{aligned}$$
:::
:::

::: example বাড়তি উদাহরণ: অনুপাত দেওয়া থাকলে
$\tan\theta=\dfrac34$ এবং $0<\theta<\dfrac{\pi}{2}$ হলে $\sin(-\theta)+\cos(-\theta)$ এর মান কত?

::: sol
লম্ব $3$, ভূমি $4$ ধরলে অতিভুজ $=\sqrt{3^2+4^2}=5$। $\theta$ সূক্ষ্মকোণ, তাই $\sin\theta=\dfrac35$, $\cos\theta=\dfrac45$।
$$\sin(-\theta)+\cos(-\theta)=-\sin\theta+\cos\theta=-\frac35+\frac45=\frac15$$
**উত্তর:** $\dfrac15$
:::
:::

::: warn
$\cos(-\theta)=-\cos\theta$ লেখা খুব প্রচলিত ভুল। যাচাই করো: $-\dfrac{\pi}{3}$ কোণের রশ্মি চতুর্থ চতুর্ভাগে, সেখানে $\cos$ ধনাত্মক — তাই $\cos\left(-\dfrac{\pi}{3}\right)=+\dfrac12$।
:::

### $\left(\dfrac{\pi}{2}-\theta\right)$ বা পূরক কোণের অনুপাত

::: concept একই ত্রিভুজকে দুই কোনা থেকে দেখা
সমকোণী ত্রিভুজের সূক্ষ্মকোণ দুটির যোগফল $\dfrac{\pi}{2}$। একটি $\theta$ হলে অন্যটি $\dfrac{\pi}{2}-\theta$। এক কোণের কাছে যে বাহু **লম্ব**, অন্য কোণের কাছে সেটিই **ভূমি**; অতিভুজ একই। তাই একটির $\sin$ হয়ে যায় অন্যটির $\cos$।
:::

$OX$ থেকে $\dfrac{\pi}{2}$ ঘুরে $OY$-তে পৌঁছে সেখান থেকে $\theta$ পরিমাণ পেছনে (ঘড়ির কাঁটার দিকে) এলে রশ্মিটি $OA'$ অবস্থানে আসে। তাই $\angle XOA'=\dfrac{\pi}{2}+(-\theta)=\dfrac{\pi}{2}-\theta$। $OA$ ও $OA'$ থেকে $OP=OQ=r$ নিয়ে $PM\perp OX$ ও $QN\perp OX$ আঁকি।

::: fig চিত্র: $P(x,y)$ থেকে $Q(y,x)$ — ভূমি ও লম্ব জায়গা বদল করে
<svg viewBox="0 0 440 290" width="420" class="anim">
<polygon points="212.0,225.0 334.4,225.0 334.4,167.9" class="fillA s2" style="stroke:none"/>
<polygon points="212.0,225.0 269.1,225.0 269.1,102.6" class="fillB s5" style="stroke:none"/>
<line x1="27.0" y1="225.0" x2="397.0" y2="225.0" class="axis arrow2"/>
<line x1="212.0" y1="268.0" x2="212.0" y2="22.0" class="axis arrow2"/>
<text x="409.0" y="230.0" class="lbl small" text-anchor="middle">X</text>
<text x="14.0" y="230.0" class="lbl small" text-anchor="middle">X′</text>
<text x="225.0" y="24.0" class="lbl small" text-anchor="middle">Y</text>
<text x="226.0" y="272.0" class="lbl small" text-anchor="middle">Y′</text>
<line x1="212.0" y1="225.0" x2="372.4" y2="150.2" pathLength="1" class="draw s1 sA arrow"/>
<text x="385.1" y="148.3" class="lbl tA s1" text-anchor="middle">A</text>
<path d="M 242.0 225.0 L 242.0 223.4 L 241.8 221.7 L 241.6 220.1 L 241.3 218.5 L 240.9 216.9 L 240.4 215.4 L 239.8 213.8 L 239.2 212.3" pathLength="1" class="draw arc sA s1"/>
<text x="254.0" y="220.7" class="lbl tA s1" text-anchor="middle">θ</text>
<line x1="334.4" y1="167.9" x2="334.4" y2="225.0" pathLength="1" class="draw s2 sA"/>
<circle cx="334.4" cy="167.9" r="3" class="dot s2"/>
<text x="344.4" y="175.9" class="lbl tA s2" text-anchor="start">P(x, y)</text>
<path d="M 325.4 225 v -9 h 9" class="thin s2"/>
<text x="203.0" y="241.0" class="lbl small" text-anchor="middle">O</text>
<text x="334.4" y="242.0" class="lbl s2" text-anchor="middle">M</text>
<path d="M 292.0 225.0 L 291.7 218.0 L 290.8 211.1 L 289.3 204.3 L 287.2 197.6 L 284.5 191.2 L 281.3 185.0 L 277.5 179.1 L 273.3 173.6 L 268.6 168.4 L 263.4 163.7 L 257.9 159.5 L 252.0 155.7 L 245.8 152.5" pathLength="1" class="draw arc arrow sB s3"/>
<text x="278.2" y="159.1" class="num b tB s3" text-anchor="start">π/2 − θ</text>
<line x1="212.0" y1="225.0" x2="286.8" y2="64.6" pathLength="1" class="draw s4 sB arrow"/>
<text x="292.7" y="55.9" class="lbl tB s4" text-anchor="middle">A′</text>
<line x1="269.1" y1="102.6" x2="269.1" y2="225.0" pathLength="1" class="draw s5 sB"/>
<circle cx="269.1" cy="102.6" r="3" class="dot s5"/>
<path d="M 278.1 225 v -9 h -9" class="thin s5"/>
<text x="269.1" y="242.0" class="lbl s5" text-anchor="middle">N</text>
<text x="280.1" y="104.6" class="lbl tB b s6" text-anchor="start">Q(y, x)</text>
<text x="288.1" y="181.4" class="lbl small tA s2" text-anchor="middle">r</text>
<text x="239.7" y="143.6" class="lbl small tB s5" text-anchor="middle">r</text>
<path d="M 212.0 187.0 L 214.1 187.1 L 216.1 187.2 L 218.2 187.5 L 220.2 187.9 L 222.2 188.4 L 224.2 189.0 L 226.2 189.7 L 228.1 190.6" pathLength="1" class="draw arc s4"/>
<text x="222.8" y="179.1" class="lbl small s4" text-anchor="middle">θ</text>
<path d="M 256.4 129.8 L 257.9 130.5 L 259.4 131.1 L 261.0 131.5 L 262.6 131.9 L 264.2 132.2 L 265.8 132.5 L 267.4 132.6 L 269.1 132.6" pathLength="1" class="draw arc s5"/>
<text x="260.1" y="149.7" class="lbl small s5" text-anchor="middle">θ</text>
<text x="345.4" y="201.5" class="lbl small tA s2" text-anchor="middle">y</text>
<text x="279.1" y="129.8" class="lbl small tB s5" text-anchor="middle">x</text>
<text x="240.5" y="240.0" class="lbl small tB s5" text-anchor="middle">y</text>
</svg>
:::

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle OMP=\angle ONQ$ | উভয়ই এক সমকোণ |
| ২. $\angle OQN=\dfrac{\pi}{2}-\left(\dfrac{\pi}{2}-\theta\right)=\theta=\angle POM$ | $\triangle QON$-এ $\angle QON=\dfrac{\pi}{2}-\theta$ |
| ৩. $OP=OQ=r$ | অঙ্কন অনুসারে |
| ৪. $\triangle POM\cong\triangle OQN$ | কোণ-কোণ-বাহু |
| ৫. $ON=PM=y$, $QN=OM=x$ | সমান কোণের বিপরীত বাহু |
| ৬. $Q$-এর স্থানাঙ্ক $(y,x)$ | $Q$ প্রথম চতুর্ভাগে |

$$\begin{aligned}
\sin\left(\frac{\pi}{2}-\theta\right)&=\frac{x}{r}=\cos\theta\\[9pt]
\cos\left(\frac{\pi}{2}-\theta\right)&=\frac{y}{r}=\sin\theta\\[9pt]
\tan\left(\frac{\pi}{2}-\theta\right)&=\frac{x}{y}=\cot\theta
\end{aligned}$$

::: formula $\left(\dfrac{\pi}{2}-\theta\right)$ কোণের ছয়টি অনুপাত
$$\begin{aligned}
\sin\left(\frac{\pi}{2}-\theta\right)&=\cos\theta &\qquad \operatorname{cosec}\left(\frac{\pi}{2}-\theta\right)&=\sec\theta\\[9pt]
\cos\left(\frac{\pi}{2}-\theta\right)&=\sin\theta & \sec\left(\frac{\pi}{2}-\theta\right)&=\operatorname{cosec}\theta\\[9pt]
\tan\left(\frac{\pi}{2}-\theta\right)&=\cot\theta & \cot\left(\frac{\pi}{2}-\theta\right)&=\tan\theta
\end{aligned}$$
$\theta$-র যেকোনো মানের জন্য সত্য (যেখানে অনুপাতটি সংজ্ঞায়িত)।
:::

::: formula পূরক কোণ (Complement Angle)
$\theta$ ও $\dfrac{\pi}{2}-\theta$ পরস্পর **পূরক কোণ**; এদের যোগফল $\dfrac{\pi}{2}$। দুটি পূরক কোণের একটির sine, tangent ও secant যথাক্রমে অন্যটির cosine, cotangent ও cosecant-এর সমান।
:::

::: tip নামেই সূত্র
cosine, cotangent, cosecant নামের "co" এসেছে complement থেকে: **co**sine = পূরক কোণের sine। তাই "co" বসালে বা সরালেই সূত্র: $\sin\leftrightarrow\cos$, $\tan\leftrightarrow\cot$, $\sec\leftrightarrow\operatorname{cosec}$।
:::

::: example উদাহরণ ১৮
পূরক কোণের অনুপাতে প্রকাশ করো: $\sin\dfrac{\pi}{3}$, $\tan\dfrac{\pi}{6}$, $\sec\dfrac{\pi}{4}$।

::: sol
প্রতিটি কোণকে $\dfrac{\pi}{2}-\theta$ আকারে লিখি; $\theta=\dfrac{\pi}{2}-(\text{দেওয়া কোণ})$।
$$\begin{aligned}
\sin\frac{\pi}{3}&=\sin\left(\frac{\pi}{2}-\frac{\pi}{6}\right)=\cos\frac{\pi}{6}\\[9pt]
\tan\frac{\pi}{6}&=\tan\left(\frac{\pi}{2}-\frac{\pi}{3}\right)=\cot\frac{\pi}{3}\\[9pt]
\sec\frac{\pi}{4}&=\sec\left(\frac{\pi}{2}-\frac{\pi}{4}\right)=\operatorname{cosec}\frac{\pi}{4}
\end{aligned}$$
**মিলিয়ে দেখো:** মানগুলো যথাক্রমে $\dfrac{\sqrt3}{2}$, $\dfrac{1}{\sqrt3}$ ও $\sqrt2$ — দুই পাশেই একই।
:::
:::

::: example বাড়তি উদাহরণ: অচেনা কোণ, তবু মান বের হয়
$\sin^2\dfrac{\pi}{5}+\sin^2\dfrac{3\pi}{10}$ এর মান নির্ণয় করো।

::: sol
কোণ দুটির যোগফল $\dfrac{\pi}{5}+\dfrac{3\pi}{10}=\dfrac{5\pi}{10}=\dfrac{\pi}{2}$, অর্থাৎ এরা পরস্পর পূরক।
$$\begin{aligned}
\sin^2\frac{\pi}{5}+\sin^2\frac{3\pi}{10}
&=\sin^2\frac{\pi}{5}+\sin^2\left(\frac{\pi}{2}-\frac{\pi}{5}\right)\\[9pt]
&=\sin^2\frac{\pi}{5}+\cos^2\frac{\pi}{5}\\[5pt]
&=1
\end{aligned}$$
**উত্তর:** $1$
:::
:::

::: warn
$\cos\left(\dfrac{\pi}{2}-\theta\right)$ কে ভেঙে $\cos\dfrac{\pi}{2}-\cos\theta$ লেখা যায় না। $\cos$ কোনো গুণক নয় যে বন্ধনীর ভেতরে বণ্টিত হবে। $\theta=\dfrac{\pi}{3}$ বসালে বামপক্ষ $\dfrac{\sqrt3}{2}$, অথচ ভুল রূপটি দেয় $-\dfrac12$।
:::
