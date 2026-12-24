### (গ) অনুপাতগুলোর পারস্পরিক সম্পর্ক

ছয়টি অনুপাত আসলে তিনটি জোড়া। প্রতি জোড়ার একটি অপরটির **উল্টা ভগ্নাংশ** (গুণাত্মক বিপরীত)। যেমন $\sin\theta=\dfrac yr$ আর $\cosec\theta=\dfrac ry$, তাই

$$\cosec\theta=\frac{r}{y}=\frac{1}{\;\dfrac{y}{r}\;}=\frac{1}{\sin\theta}$$

একইভাবে

$$\sec\theta=\frac rx=\frac{1}{\;\dfrac xr\;}=\frac{1}{\cos\theta} \qquad\qquad \cot\theta=\frac xy=\frac{1}{\;\dfrac yx\;}=\frac{1}{\tan\theta}$$

::: formula পারস্পরিক সম্পর্ক
$$\begin{aligned}
\sin\theta&=\frac{1}{\cosec\theta} &\qquad \cosec\theta&=\frac{1}{\sin\theta}\\[9pt]
\cos\theta&=\frac{1}{\sec\theta} &\qquad \sec\theta&=\frac{1}{\cos\theta}\\[9pt]
\tan\theta&=\frac{1}{\cot\theta} &\qquad \cot\theta&=\frac{1}{\tan\theta}
\end{aligned}$$

প্রতিটি সম্পর্ক খাটে যখন এর অনুপাত দুটি সংজ্ঞায়িত এবং হর শূন্য নয়।
:::

::: cards গুণফল ১ (অনুপাত দুটি সংজ্ঞায়িত হলে)
- **$\sin$ ও $\cosec$**
  $\sin\theta\cdot\cosec\theta=1$
- **$\cos$ ও $\sec$**
  $\cos\theta\cdot\sec\theta=1$
- **$\tan$ ও $\cot$**
  $\tan\theta\cdot\cot\theta=1$
:::

::: warn
নামের মিল দেখে জোড়া মেলাবে না। $\sin$-এর জোড়া $\sec$ **নয়**, $\cosec$; আর $\cos$-এর জোড়া $\sec$। প্রতি জোড়ায় ঠিক একটি নামের শুরুতে "co" আছে।
:::

::: example উদাহরণ: উল্টে মান বের করা
$\sin\theta=\dfrac{8}{17}$, $\sec\theta=-\dfrac{17}{15}$ এবং $\cot\theta=-\dfrac{15}{8}$ হলে $\cosec\theta$, $\cos\theta$ ও $\tan\theta$ কত?

::: sol
$$\cosec\theta=\frac{1}{\sin\theta}=\frac{17}{8} \qquad \cos\theta=\frac{1}{\sec\theta}=-\frac{15}{17} \qquad \tan\theta=\frac{1}{\cot\theta}=-\frac{8}{15}$$

উল্টালে চিহ্ন বদলায় না: ঋণাত্মকের উল্টা ঋণাত্মকই থাকে।
:::
:::

### ত্রিকোণমিতিক অনুপাতের সহজ অভেদাবলি (Identities)

::: concept সমীকরণ আর অভেদ এক নয়
$x+2=5$ শুধু $x=3$ হলে সত্য; এটি *সমীকরণ*। কিন্তু $(x+1)^2=x^2+2x+1$ যেকোনো $x$-এর জন্য সত্য; এটি **অভেদ**।

ত্রিকোণমিতিক অভেদও তেমন: দুই পক্ষ সংজ্ঞায়িত হয় এমন **প্রতিটি** $\theta$-এর জন্য সত্য। নিচের তিনটি অভেদের মূলে আছে একটিই কথা, পিথাগোরাসের $x^2+y^2=r^2$।
:::

মূলবিন্দুকে কেন্দ্র করে $1$ একক ব্যাসার্ধের বৃত্ত আঁকো এবং বৃত্তের উপর $P(x,y)$ নাও। তখন $r=1$, তাই $\cos\theta=x$ এবং $\sin\theta=y$। বিন্দুটি বৃত্তের যেখানেই যাক, $x^2+y^2$ সবসময় $1$ থাকে।

::: fig চিত্র: $r=1$ হলে $\cos\theta=x$, $\sin\theta=y$ (ওয়েব সংস্করণে বিন্দুটি বৃত্তে ঘোরে)
<svg viewBox="0 0 480 275" width="460" class="anim">
<line x1="28" y1="140" x2="272" y2="140" class="axis arrow2"/>
<line x1="150" y1="258" x2="150" y2="22" class="axis arrow2"/>
<text x="284" y="145" class="lbl" text-anchor="middle">X</text>
<text x="15" y="145" class="lbl" text-anchor="middle">X′</text>
<text x="163" y="26" class="lbl" text-anchor="middle">Y</text>
<text x="165" y="260" class="lbl" text-anchor="middle">Y′</text>
<circle cx="150" cy="140" r="95" class="thin"/>
<line x1="150" y1="140" x2="222.8" y2="140" class="sA thick"><animate attributeName="x2" dur="14s" repeatCount="indefinite" values="222.8;211.1;197.5;182.5;166.5;150;133.5;117.5;102.5;88.9;77.2;67.7;60.7;56.4;55;56.4;60.7;67.7;77.2;88.9;102.5;117.5;133.5;150;166.5;182.5;197.5;211.1;222.8;232.3;239.3;243.6;245;243.6;239.3;232.3;222.8"/></line>
<line x1="222.8" y1="140" x2="222.8" y2="78.9" class="sB thick"><animate attributeName="x1" dur="14s" repeatCount="indefinite" values="222.8;211.1;197.5;182.5;166.5;150;133.5;117.5;102.5;88.9;77.2;67.7;60.7;56.4;55;56.4;60.7;67.7;77.2;88.9;102.5;117.5;133.5;150;166.5;182.5;197.5;211.1;222.8;232.3;239.3;243.6;245;243.6;239.3;232.3;222.8"/><animate attributeName="x2" dur="14s" repeatCount="indefinite" values="222.8;211.1;197.5;182.5;166.5;150;133.5;117.5;102.5;88.9;77.2;67.7;60.7;56.4;55;56.4;60.7;67.7;77.2;88.9;102.5;117.5;133.5;150;166.5;182.5;197.5;211.1;222.8;232.3;239.3;243.6;245;243.6;239.3;232.3;222.8"/><animate attributeName="y2" dur="14s" repeatCount="indefinite" values="78.9;67.2;57.7;50.7;46.4;45;46.4;50.7;57.7;67.2;78.9;92.5;107.5;123.5;140;156.5;172.5;187.5;201.1;212.8;222.3;229.3;233.6;235;233.6;229.3;222.3;212.8;201.1;187.5;172.5;156.5;140;123.5;107.5;92.5;78.9"/></line>
<line x1="150" y1="140" x2="222.8" y2="78.9" class="sC thick"><animate attributeName="x2" dur="14s" repeatCount="indefinite" values="222.8;211.1;197.5;182.5;166.5;150;133.5;117.5;102.5;88.9;77.2;67.7;60.7;56.4;55;56.4;60.7;67.7;77.2;88.9;102.5;117.5;133.5;150;166.5;182.5;197.5;211.1;222.8;232.3;239.3;243.6;245;243.6;239.3;232.3;222.8"/><animate attributeName="y2" dur="14s" repeatCount="indefinite" values="78.9;67.2;57.7;50.7;46.4;45;46.4;50.7;57.7;67.2;78.9;92.5;107.5;123.5;140;156.5;172.5;187.5;201.1;212.8;222.3;229.3;233.6;235;233.6;229.3;222.3;212.8;201.1;187.5;172.5;156.5;140;123.5;107.5;92.5;78.9"/></line>
<circle cx="222.8" cy="78.9" r="3.5" class="dot"><animate attributeName="cx" dur="14s" repeatCount="indefinite" values="222.8;211.1;197.5;182.5;166.5;150;133.5;117.5;102.5;88.9;77.2;67.7;60.7;56.4;55;56.4;60.7;67.7;77.2;88.9;102.5;117.5;133.5;150;166.5;182.5;197.5;211.1;222.8;232.3;239.3;243.6;245;243.6;239.3;232.3;222.8"/><animate attributeName="cy" dur="14s" repeatCount="indefinite" values="78.9;67.2;57.7;50.7;46.4;45;46.4;50.7;57.7;67.2;78.9;92.5;107.5;123.5;140;156.5;172.5;187.5;201.1;212.8;222.3;229.3;233.6;235;233.6;229.3;222.3;212.8;201.1;187.5;172.5;156.5;140;123.5;107.5;92.5;78.9"/></circle>
<circle r="20" transform="translate(150 140) scale(1 -1)" pathLength="360" stroke-dasharray="40 320" class="arc"><animate attributeName="stroke-dasharray" dur="14s" repeatCount="indefinite" values="40 320;360 0;0 360;40 320" keyTimes="0;0.8889;0.8889;1"/></circle>
<text x="180" y="134" class="lbl" text-anchor="middle">θ</text>
<text x="140" y="157" class="lbl" text-anchor="middle">O</text>
<line x1="315" y1="80" x2="345" y2="80" class="sC thick"/>
<text x="355" y="85" class="num tC" text-anchor="start">r = 1</text>
<line x1="315" y1="115" x2="345" y2="115" class="sA thick"/>
<text x="355" y="120" class="num tA" text-anchor="start">x = cos θ</text>
<line x1="315" y1="150" x2="345" y2="150" class="sB thick"/>
<text x="355" y="155" class="num tB" text-anchor="start">y = sin θ</text>
<rect x="310" y="175" width="155" height="34" rx="6" class="fillC sC"/>
<text x="387" y="197" class="num tC" text-anchor="middle">x² + y² = r² = 1</text>
</svg>
:::

::: formula অভেদ (i)
$$\sin^2\theta+\cos^2\theta=1$$

সাজিয়ে লিখলে: $\quad\sin^2\theta=1-\cos^2\theta\quad$ এবং $\quad\cos^2\theta=1-\sin^2\theta$
:::

::: fig চিত্র: অভেদের প্রমাণে ব্যবহৃত ত্রিভুজ, $OM=x$, $PM=y$, $OP=r$
<svg viewBox="0 0 300 215" width="290" class="anim">
<polygon points="60,170 210,170 210,60" class="fillA"/>
<line x1="30" y1="170" x2="265" y2="170" class="axis arrow2"/>
<line x1="60" y1="198" x2="60" y2="35" class="axis arrow2"/>
<text x="277" y="175" class="lbl" text-anchor="middle">X</text>
<text x="73" y="39" class="lbl" text-anchor="middle">Y</text>
<line x1="60" y1="170" x2="250.5" y2="30.3" class="s1 arrow"/>
<text x="262" y="34" class="lbl s1" text-anchor="middle">A</text>
<path d="M 92 170 A 32 32 0 0 0 85.8 151.1" pathLength="1" class="draw arc s1"/>
<text x="103" y="158" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="210" cy="60" r="3" class="dot s2"/>
<text x="204" y="50" class="lbl s2" text-anchor="end">P(x, y)</text>
<line x1="210" y1="60" x2="210" y2="170" pathLength="1" class="draw s3 sB thick"/>
<path d="M 199 170 v -11 h 11" class="thin s3"/>
<text x="210" y="189" class="lbl s3" text-anchor="middle">M</text>
<text x="219" y="120" class="lbl tB s3" text-anchor="start">y</text>
<text x="135" y="189" class="lbl tA s3" text-anchor="middle">x</text>
<text x="128" y="106" class="lbl tC s3" text-anchor="end">r</text>
<text x="48" y="188" class="lbl" text-anchor="middle">O</text>
</svg>
:::

**প্রমাণ:** $\theta$ কোণের প্রান্তিকবাহুর উপর $P(x,y)$ বিন্দু এবং $OP=r$। তাহলে $r^2=x^2+y^2$, $\sin\theta=\dfrac yr$, $\cos\theta=\dfrac xr$।

$$\begin{aligned}
\sin^2\theta+\cos^2\theta&=\left(\frac yr\right)^2+\left(\frac xr\right)^2\\[9pt]
&=\frac{y^2+x^2}{r^2}\\[9pt]
&=\frac{r^2}{r^2}\qquad[\because x^2+y^2=r^2]\\[6pt]
&=1 \qquad\textbf{(প্রমাণিত)}
\end{aligned}$$

$r>0$, তাই $r^2$ দিয়ে ভাগে কোনো বাধা নেই; অভেদটি **সব** কোণের জন্য সত্য। ছবিটি প্রথম চতুর্ভাগের হলেও প্রমাণে শুধু $r^2=x^2+y^2$ লেগেছে, যা যেকোনো চতুর্ভাগে ও অক্ষের উপরেও ঠিক।

::: formula অভেদ (ii) ও (iii)
$$\text{(ii)}\quad 1+\tan^2\theta=\sec^2\theta \qquad\text{বা,}\quad \sec^2\theta-1=\tan^2\theta \qquad[x\neq0]$$
$$\text{(iii)}\quad 1+\cot^2\theta=\cosec^2\theta \qquad\text{বা,}\quad \cosec^2\theta-1=\cot^2\theta \qquad[y\neq0]$$
:::

**প্রমাণ (ii):** $x\neq0$ হলে

$$1+\tan^2\theta=1+\frac{y^2}{x^2}=\frac{x^2+y^2}{x^2}=\frac{r^2}{x^2}=\left(\frac rx\right)^2=\sec^2\theta \quad\textbf{(প্রমাণিত)}$$

**প্রমাণ (iii):** $y\neq0$ হলে

$$1+\cot^2\theta=1+\frac{x^2}{y^2}=\frac{y^2+x^2}{y^2}=\frac{r^2}{y^2}=\left(\frac ry\right)^2=\cosec^2\theta \quad\textbf{(প্রমাণিত)}$$

::: tree একটি সূত্র থেকে তিনটি অভেদ
- **$x^2+y^2=r^2$** — পিথাগোরাসের উপপাদ্য
  - **$r^2$ দিয়ে ভাগ** — $\cos^2\theta+\sin^2\theta=1$
  - **$x^2$ দিয়ে ভাগ** — $1+\tan^2\theta=\sec^2\theta$
  - **$y^2$ দিয়ে ভাগ** — $\cot^2\theta+1=\cosec^2\theta$
:::

::: tip মনে রাখার উপায়
$\tan$-এর সঙ্গী $\sec$, $\cot$-এর সঙ্গী $\cosec$ ("co"-র সাথে "co")। আর $1$ সবসময় $\tan^2\theta$ বা $\cot^2\theta$-এর সাথে যোগ হয়, $\sec^2\theta$ বা $\cosec^2\theta$-এর সাথে নয়।
:::

::: warn
- $\sin^2\theta$ মানে $(\sin\theta)^2$; এটি $\sin(\theta^2)$ নয়।

- $\sin^2\theta+\cos^2\theta=1$ থেকে $\sin\theta+\cos\theta=1$ লেখা যায় না। $\theta$ সূক্ষ্মকোণ ও $\sin\theta=\dfrac35$ হলে $\cos\theta=\dfrac45$, কিন্তু যোগফল $\dfrac75$।

- বর্গমূল নিলে $\cos\theta=\pm\sqrt{1-\sin^2\theta}$। কোন চিহ্নটি হবে তা $\theta$-এর চতুর্ভাগ ঠিক করে; সূক্ষ্মকোণে $+$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৬৫)
চিত্রের সাহায্যে প্রমাণ করো যে, (ক) $\sec^2\theta-\tan^2\theta=1$  (খ) $\cosec^2\theta-\cot^2\theta=1$

::: sol
::: fig চিত্র: প্রান্তিকবাহুর উপর $P(x,y)$, $PM\perp OX$, $OP=r$
<svg viewBox="0 0 300 215" width="290" class="anim">
<polygon points="60,170 210,170 210,60" class="fillA s4"/>
<line x1="30" y1="170" x2="265" y2="170" class="axis arrow2"/>
<line x1="60" y1="198" x2="60" y2="35" class="axis arrow2"/>
<text x="277" y="175" class="lbl" text-anchor="middle">X</text>
<text x="73" y="39" class="lbl" text-anchor="middle">Y</text>
<line x1="60" y1="170" x2="250.5" y2="30.3" class="s1 arrow"/>
<text x="262" y="34" class="lbl s1" text-anchor="middle">A</text>
<path d="M 92 170 A 32 32 0 0 0 85.8 151.1" pathLength="1" class="draw arc s1"/>
<text x="103" y="158" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="210" cy="60" r="3" class="dot s2"/>
<text x="204" y="50" class="lbl s2" text-anchor="end">P(x, y)</text>
<line x1="210" y1="60" x2="210" y2="170" pathLength="1" class="draw s3 sB thick"/>
<path d="M 199 170 v -11 h 11" class="thin s3"/>
<text x="210" y="189" class="lbl s3" text-anchor="middle">M</text>
<text x="219" y="120" class="lbl tB s3" text-anchor="start">y</text>
<text x="135" y="189" class="lbl tA s3" text-anchor="middle">x</text>
<text x="128" y="106" class="lbl tC s3" text-anchor="end">r</text>
<text x="48" y="188" class="lbl" text-anchor="middle">O</text>
</svg>
:::

$\theta$ কোণের প্রান্তিকবাহু $OA$-এর উপর $P(x,y)$ বিন্দু নিয়ে $OX$-এর উপর $PM$ লম্ব আঁকি। সমকোণী $\triangle OPM$-এ $OM=x$, $PM=y$, $OP=r$। পিথাগোরাসের উপপাদ্য থেকে

$$r^2=x^2+y^2 \quad\Rightarrow\quad r^2-y^2=x^2 \quad\text{এবং}\quad r^2-x^2=y^2$$

**(ক)** $\sec\theta=\dfrac{OP}{OM}=\dfrac rx$ এবং $\tan\theta=\dfrac{PM}{OM}=\dfrac yx$, যেখানে $x\neq0$।

$$\begin{aligned}
\text{বামপক্ষ}&=\sec^2\theta-\tan^2\theta\\[6pt]
&=\frac{r^2}{x^2}-\frac{y^2}{x^2}\\[9pt]
&=\frac{r^2-y^2}{x^2}\\[9pt]
&=\frac{x^2}{x^2}=1=\text{ডানপক্ষ}
\end{aligned}$$

$\therefore\ \sec^2\theta-\tan^2\theta=1$ **(প্রমাণিত)**

**(খ)** $\cosec\theta=\dfrac{OP}{PM}=\dfrac ry$ এবং $\cot\theta=\dfrac{OM}{PM}=\dfrac xy$, যেখানে $y\neq0$।

$$\begin{aligned}
\text{বামপক্ষ}&=\cosec^2\theta-\cot^2\theta\\[6pt]
&=\frac{r^2}{y^2}-\frac{x^2}{y^2}\\[9pt]
&=\frac{r^2-x^2}{y^2}\\[9pt]
&=\frac{y^2}{y^2}=1=\text{ডানপক্ষ}
\end{aligned}$$

$\therefore\ \cosec^2\theta-\cot^2\theta=1$ **(প্রমাণিত)**

ছবিতে $\theta$ সূক্ষ্মকোণ। অন্য চতুর্ভাগে $x$ বা $y$ ঋণাত্মক হতে পারে, কিন্তু প্রমাণে শুধু তাদের বর্গ আছে, তাই প্রমাণ একই থাকে।
:::
:::

সূক্ষ্মকোণে এ দুটি অভেদ ছবিতেই পড়া যায়। ভূমি $1$ একক নিলে লম্ব হয় $\tan\theta$ ও অতিভুজ $\sec\theta$; লম্ব $1$ একক নিলে ভূমি হয় $\cot\theta$ ও অতিভুজ $\cosec\theta$। এবার পিথাগোরাস লাগালেই অভেদ।

::: fig চিত্র: বামে $\sec^2\theta=1+\tan^2\theta$, ডানে $\cosec^2\theta=1+\cot^2\theta$
<svg viewBox="0 0 480 205" width="460" class="anim">
<line x1="45" y1="155" x2="165" y2="155" pathLength="1" class="draw s1 sA thick"/>
<line x1="165" y1="155" x2="165" y2="65" pathLength="1" class="draw s2 sB thick"/>
<line x1="45" y1="155" x2="165" y2="65" pathLength="1" class="draw s3 sC thick"/>
<path d="M 154 155 v -11 h 11" class="thin s2"/>
<path d="M 71 155 A 26 26 0 0 0 65.8 139.4" pathLength="1" class="draw arc s1"/>
<text x="84" y="148" class="lbl s1" text-anchor="middle">θ</text>
<text x="105" y="175" class="num tA s1" text-anchor="middle">1</text>
<text x="175" y="115" class="num tB s2" text-anchor="start">tan θ</text>
<text x="95" y="104" class="num tC s3" text-anchor="end">sec θ</text>
<text x="110" y="198" class="bn b s3" text-anchor="middle">ভূমি = 1</text>
<line x1="295" y1="155" x2="415" y2="155" pathLength="1" class="draw s4 sA thick"/>
<line x1="415" y1="155" x2="415" y2="65" pathLength="1" class="draw s5 sB thick"/>
<line x1="295" y1="155" x2="415" y2="65" pathLength="1" class="draw s6 sC thick"/>
<path d="M 404 155 v -11 h 11" class="thin s5"/>
<path d="M 321 155 A 26 26 0 0 0 315.8 139.4" pathLength="1" class="draw arc s4"/>
<text x="334" y="148" class="lbl s4" text-anchor="middle">θ</text>
<text x="355" y="175" class="num tA s4" text-anchor="middle">cot θ</text>
<text x="425" y="115" class="num tB s5" text-anchor="start">1</text>
<text x="345" y="104" class="num tC s6" text-anchor="end">cosec θ</text>
<text x="360" y="198" class="bn b s6" text-anchor="middle">লম্ব = 1</text>
</svg>
:::

#### অভেদ কোথায় কাজে লাগে

::: cards তিন ধরনের ব্যবহার
- **মান নির্ণয়**
  একটি অনুপাত থেকে আরেকটি, ত্রিভুজ না এঁকেই।
- **সরলীকরণ ও প্রমাণ**
  $1-\sin^2\theta$ দেখলে $\cos^2\theta$, $1+\tan^2\theta$ দেখলে $\sec^2\theta$ বসাও।
- **উৎপাদকে ভাঙা**
  $\sec^2\theta-\tan^2\theta=(\sec\theta+\tan\theta)(\sec\theta-\tan\theta)=1$
:::

::: example উদাহরণ: অভেদ দিয়ে মান নির্ণয়
$\theta$ সূক্ষ্মকোণ এবং $\sin\theta=\dfrac{8}{17}$ হলে $\cos\theta$ ও $\sec\theta$ নির্ণয় করো।

::: sol
$$\begin{aligned}
\cos^2\theta&=1-\sin^2\theta\\[6pt]
&=1-\frac{64}{289}=\frac{225}{289}\\[9pt]
\therefore\ \cos\theta&=\frac{15}{17}\qquad[\theta\text{ সূক্ষ্মকোণ, তাই } \cos\theta>0]
\end{aligned}$$

$$\sec\theta=\frac{1}{\cos\theta}=\frac{17}{15}$$

**উত্তর:** $\cos\theta=\dfrac{15}{17},\ \sec\theta=\dfrac{17}{15}$
:::
:::

::: example উদাহরণ: অভেদ দিয়ে প্রমাণ
প্রমাণ করো যে, $\left(1-\sin^2\theta\right)\left(1+\tan^2\theta\right)=1$

::: sol
$$\begin{aligned}
\text{বামপক্ষ}&=\left(1-\sin^2\theta\right)\left(1+\tan^2\theta\right)\\
&=\cos^2\theta\cdot\sec^2\theta &&[\text{অভেদ (i) ও (ii)}]\\[6pt]
&=\cos^2\theta\cdot\frac{1}{\cos^2\theta} &&\left[\sec\theta=\frac{1}{\cos\theta}\right]\\[6pt]
&=1=\text{ডানপক্ষ}
\end{aligned}$$
**(প্রমাণিত)**
:::
:::

::: example উদাহরণ: উৎপাদকে ভেঙে মান নির্ণয়
$\sec\theta-\tan\theta=\dfrac13$ হলে $\sec\theta+\tan\theta$, $\sec\theta$ ও $\tan\theta$ নির্ণয় করো।

::: sol
$$\begin{aligned}
\sec^2\theta-\tan^2\theta&=1\\
\text{বা, }(\sec\theta+\tan\theta)(\sec\theta-\tan\theta)&=1\\[6pt]
\text{বা, }(\sec\theta+\tan\theta)\times\frac13&=1\\[6pt]
\therefore\ \sec\theta+\tan\theta&=3
\end{aligned}$$

দুটি সমীকরণ যোগ করে: $2\sec\theta=3+\dfrac13=\dfrac{10}{3}$, তাই $\sec\theta=\dfrac53$।

বিয়োগ করে: $2\tan\theta=3-\dfrac13=\dfrac83$, তাই $\tan\theta=\dfrac43$।

**যাচাই:** $\sec^2\theta-\tan^2\theta=\dfrac{25}{9}-\dfrac{16}{9}=\dfrac99=1$, মিলে গেছে।

**উত্তর:** $\sec\theta+\tan\theta=3,\ \sec\theta=\dfrac53,\ \tan\theta=\dfrac43$
:::
:::
