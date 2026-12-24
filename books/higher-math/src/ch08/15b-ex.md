::: q ৬
$\theta=\dfrac{\pi}{3}$ হলে নিচের অভেদগুলো যাচাই করো:

(ক) $\sin2\theta=2\sin\theta\cos\theta=\dfrac{2\tan\theta}{1+\tan^2\theta}$

(খ) $\sin3\theta=3\sin\theta-4\sin^3\theta$

(গ) $\cos3\theta=4\cos^3\theta-3\cos\theta$

(ঘ) $\tan2\theta=\dfrac{2\tan\theta}{1-\tan^2\theta}$
:::
::: sol
"যাচাই করো" মানে $\theta=\dfrac{\pi}{3}$ বসিয়ে প্রতিটি পক্ষের মান আলাদাভাবে বের করে দেখানো যে মানগুলো সমান।

::: fig চিত্র: $\dfrac{\pi}{3}$ কোণের অনুপাত মনে রাখার সমকোণী ত্রিভুজ
<svg viewBox="0 0 260 225" width="230">
<polygon points="70,195 165,195 165,30.5" class="fillA"/>
<path d="M 153 195 v -12 h 12" class="thin"/>
<path d="M 94 195 A 24 24 0 0 0 82 174.2" class="arc"/>
<text x="102" y="181" class="num">π/3</text>
<text x="117.5" y="212" class="num" text-anchor="middle">1</text>
<text x="175" y="117.7" class="num">√3</text>
<text x="105.5" y="112.7" class="num" text-anchor="end">2</text>
</svg>
:::

চিত্র থেকে, $\sin\dfrac{\pi}{3}=\dfrac{\sqrt3}{2}$, $\cos\dfrac{\pi}{3}=\dfrac12$, $\tan\dfrac{\pi}{3}=\sqrt3$। এই তিনটি মান সব অংশেই লাগবে।

**(ক)** এখানে তিনটি রাশি আছে, তাই তিনটিরই মান বের করি।

$$\begin{aligned}
\text{প্রথম রাশি} &= \sin2\theta=\sin\frac{2\pi}{3} \\[9pt]
&= \sin\left(\pi-\frac{\pi}{3}\right)=\sin\frac{\pi}{3}=\frac{\sqrt3}{2}
\end{aligned}$$

$$\begin{aligned}
\text{দ্বিতীয় রাশি} &= 2\sin\theta\cos\theta=2\sin\frac{\pi}{3}\cos\frac{\pi}{3} \\[9pt]
&= 2\times\frac{\sqrt3}{2}\times\frac12=\frac{\sqrt3}{2}
\end{aligned}$$

$$\begin{aligned}
\text{তৃতীয় রাশি} &= \frac{2\tan\theta}{1+\tan^2\theta}=\frac{2\tan\frac{\pi}{3}}{1+\tan^2\frac{\pi}{3}} \\[9pt]
&= \frac{2\sqrt3}{1+(\sqrt3)^2}=\frac{2\sqrt3}{4}=\frac{\sqrt3}{2}
\end{aligned}$$

$\therefore\ \sin2\theta=2\sin\theta\cos\theta=\dfrac{2\tan\theta}{1+\tan^2\theta}$ **(যাচাই করা হলো)**

**(খ)**

$$\text{বামপক্ষ}=\sin3\theta=\sin\left(3\times\frac{\pi}{3}\right)=\sin\pi=0$$

$$\begin{aligned}
\text{ডানপক্ষ} &= 3\sin\theta-4\sin^3\theta \\[6pt]
&= 3\sin\frac{\pi}{3}-4\sin^3\frac{\pi}{3} \\[9pt]
&= 3\times\frac{\sqrt3}{2}-4\times\left(\frac{\sqrt3}{2}\right)^3 \\[9pt]
&= \frac{3\sqrt3}{2}-4\times\frac{3\sqrt3}{8} \qquad [\because\ (\sqrt3)^3=3\sqrt3] \\[9pt]
&= \frac{3\sqrt3}{2}-\frac{3\sqrt3}{2} \\[6pt]
&= 0
\end{aligned}$$

$\therefore$ বামপক্ষ = ডানপক্ষ, অর্থাৎ $\sin3\theta=3\sin\theta-4\sin^3\theta$ **(যাচাই করা হলো)**

**(গ)**

$$\text{বামপক্ষ}=\cos3\theta=\cos\left(3\times\frac{\pi}{3}\right)=\cos\pi=-1$$

$$\begin{aligned}
\text{ডানপক্ষ} &= 4\cos^3\theta-3\cos\theta \\[6pt]
&= 4\cos^3\frac{\pi}{3}-3\cos\frac{\pi}{3} \\[9pt]
&= 4\times\left(\frac12\right)^3-3\times\frac12 \\[9pt]
&= 4\times\frac18-\frac32 \\[9pt]
&= \frac12-\frac32 \\[6pt]
&= -1
\end{aligned}$$

$\therefore$ বামপক্ষ = ডানপক্ষ, অর্থাৎ $\cos3\theta=4\cos^3\theta-3\cos\theta$ **(যাচাই করা হলো)**

**(ঘ)**

$$\begin{aligned}
\text{বামপক্ষ} &= \tan2\theta=\tan\frac{2\pi}{3} \\[9pt]
&= \tan\left(\pi-\frac{\pi}{3}\right) \\[9pt]
&= -\tan\frac{\pi}{3} \qquad [\text{দ্বিতীয় চতুর্ভাগে } \tan \text{ ঋণাত্মক}] \\[6pt]
&= -\sqrt3
\end{aligned}$$

$$\begin{aligned}
\text{ডানপক্ষ} &= \frac{2\tan\theta}{1-\tan^2\theta}=\frac{2\tan\frac{\pi}{3}}{1-\tan^2\frac{\pi}{3}} \\[9pt]
&= \frac{2\sqrt3}{1-(\sqrt3)^2}=\frac{2\sqrt3}{1-3} \\[9pt]
&= \frac{2\sqrt3}{-2}=-\sqrt3
\end{aligned}$$

$\therefore$ বামপক্ষ = ডানপক্ষ, অর্থাৎ $\tan2\theta=\dfrac{2\tan\theta}{1-\tan^2\theta}$ **(যাচাই করা হলো)**

::: warn
$\sin2\theta$ আর $2\sin\theta$ এক জিনিস নয়। এখানে $\sin2\theta=\dfrac{\sqrt3}{2}$, কিন্তু $2\sin\theta=2\times\dfrac{\sqrt3}{2}=\sqrt3$। আগে কোণ দ্বিগুণ করো, তারপর অনুপাত নাও।
:::
:::

::: q ৭
প্রদত্ত শর্ত পূরণ করে $\alpha$ (আলফা) এর মান নির্ণয় করো:

(ক) $\cot\alpha=-\sqrt3,\ \dfrac{3\pi}{2}<\alpha<2\pi$

(খ) $\cos\alpha=-\dfrac12,\ \dfrac{\pi}{2}<\alpha<\dfrac{3\pi}{2}$

(গ) $\sin\alpha=-\dfrac{\sqrt3}{2},\ \dfrac{\pi}{2}<\alpha<\dfrac{3\pi}{2}$

(ঘ) $\cot\alpha=-1,\ \pi<\alpha<2\pi$
:::
::: sol
::: steps $\alpha$ বের করার ধাপ
1. **চতুর্ভাগ বাছো:** অনুপাতের চিহ্ন ও দেওয়া ব্যবধি মিলিয়ে দেখো $\alpha$ কোন চতুর্ভাগে থাকতে পারে।
2. **সূক্ষ্মকোণ বের করো:** চিহ্ন বাদ দিয়ে মানটি কোন সূক্ষ্মকোণ $\theta$-এর, তা ঠিক করো।
3. **কোণ বসাও:** দ্বিতীয় চতুর্ভাগে $\pi-\theta$, তৃতীয় চতুর্ভাগে $\pi+\theta$, চতুর্থ চতুর্ভাগে $2\pi-\theta$।
:::

**(ক)** $\dfrac{3\pi}{2}<\alpha<2\pi$, অর্থাৎ $\alpha$ চতুর্থ চতুর্ভাগে। সেখানে $\cot$ ঋণাত্মক, তাই দেওয়া মানের চিহ্ন ব্যবধির সাথে মিলে যায়। আমরা জানি $\cot\dfrac{\pi}{6}=\sqrt3$।

$$\begin{aligned}
\cot\alpha &= -\sqrt3=-\cot\frac{\pi}{6} \\[9pt]
&= \cot\left(2\pi-\frac{\pi}{6}\right) \\[9pt]
&= \cot\frac{11\pi}{6}
\end{aligned}$$

$\dfrac{3\pi}{2}<\dfrac{11\pi}{6}<2\pi$, তাই মানটি গ্রহণযোগ্য।

::: fig চিত্র: চতুর্থ চতুর্ভাগে $\alpha=\dfrac{11\pi}{6}$; $X$ অক্ষের সাথে সূক্ষ্মকোণ $\dfrac{\pi}{6}$
<svg viewBox="0 0 380 280" width="340" class="anim">
<path d="M 190 142 L 190 232 A 90 90 0 0 0 280 142 Z" class="fillA s1" stroke="none"/>
<line x1="72" y1="142" x2="310" y2="142" class="axis arrow"/>
<line x1="190" y1="258" x2="190" y2="26" class="axis arrow"/>
<text x="320" y="147" class="lbl" text-anchor="middle">X</text>
<text x="190" y="20" class="lbl" text-anchor="middle">Y</text>
<circle cx="190" cy="142" r="90" class="thin"/>
<text x="262" y="252" class="bn small tA s1" text-anchor="middle">প্রদত্ত ব্যবধি</text>
<line x1="190" y1="142" x2="267.9" y2="187" pathLength="1" class="draw thick sA s2"/>
<circle cx="267.9" cy="187" r="3" class="dot s2"/>
<path d="M 216 142 A 26 26 0 1 0 212.5 155" pathLength="1" class="arc draw s3"/>
<text x="279.2" y="204.5" class="num s3" text-anchor="start">α = 11π/6</text>
<text x="253.8" y="163.1" class="num small tB s4" text-anchor="middle">π/6</text>
<path d="M 233.3 167 A 50 50 0 0 0 240 142" class="hl s4"/>
</svg>
:::

**উত্তর:** $\alpha=\dfrac{11\pi}{6}$

**(খ)** $\cos\alpha$ ঋণাত্মক হয় দ্বিতীয় ও তৃতীয় চতুর্ভাগে। দেওয়া ব্যবধি $\dfrac{\pi}{2}<\alpha<\dfrac{3\pi}{2}$ এই দুটি চতুর্ভাগকেই ধারণ করে, তাই $\alpha$-এর দুটি মান পাওয়া যাবে। আমরা জানি $\cos\dfrac{\pi}{3}=\dfrac12$।

দ্বিতীয় চতুর্ভাগে,

$$\cos\alpha=-\cos\frac{\pi}{3}=\cos\left(\pi-\frac{\pi}{3}\right)=\cos\frac{2\pi}{3}
\qquad\therefore\ \alpha=\frac{2\pi}{3}$$

তৃতীয় চতুর্ভাগে,

$$\cos\alpha=-\cos\frac{\pi}{3}=\cos\left(\pi+\frac{\pi}{3}\right)=\cos\frac{4\pi}{3}
\qquad\therefore\ \alpha=\frac{4\pi}{3}$$

$\dfrac{2\pi}{3}$ ও $\dfrac{4\pi}{3}$ দুটিই $\dfrac{\pi}{2}$ ও $\dfrac{3\pi}{2}$ এর মাঝে, তাই দুটি মানই গ্রহণযোগ্য।

::: fig চিত্র: $\cos\alpha=-\dfrac12$ এর দুটি অবস্থান $\dfrac{2\pi}{3}$ ও $\dfrac{4\pi}{3}$
<svg viewBox="0 0 380 280" width="340" class="anim">
<path d="M 190 142 L 190 52 A 90 90 0 0 0 190 232 Z" class="fillA s1" stroke="none"/>
<line x1="72" y1="142" x2="310" y2="142" class="axis arrow"/>
<line x1="190" y1="258" x2="190" y2="26" class="axis arrow"/>
<text x="320" y="147" class="lbl" text-anchor="middle">X</text>
<text x="190" y="20" class="lbl" text-anchor="middle">Y</text>
<circle cx="190" cy="142" r="90" class="thin"/>
<text x="48" y="122" class="bn small tA s1" text-anchor="middle">প্রদত্ত ব্যবধি</text>
<line x1="190" y1="142" x2="145" y2="64.1" pathLength="1" class="draw thick sA s2"/>
<circle cx="145" cy="64.1" r="3" class="dot s2"/>
<path d="M 210 142 A 20 20 0 0 0 180 124.7" pathLength="1" class="arc draw s3"/>
<text x="138.5" y="53.8" class="num s3" text-anchor="end">α = 2π/3</text>
<line x1="190" y1="142" x2="145" y2="219.9" pathLength="1" class="draw thick sD s4"/>
<circle cx="145" cy="219.9" r="3" class="dot s4"/>
<path d="M 220 142 A 30 30 0 1 0 175 168" pathLength="1" class="arc draw s5"/>
<text x="138.5" y="242.2" class="num s5" text-anchor="end">α = 4π/3</text>
<text x="132.8" y="113" class="num small tB s6" text-anchor="middle">π/3</text>
<text x="132.8" y="179" class="num small tB s6" text-anchor="middle">π/3</text>
<path d="M 165 98.7 A 50 50 0 0 0 140 142" class="hl s6"/>
<path d="M 140 142 A 50 50 0 0 0 165 185.3" class="hl s6"/>
</svg>
:::

**উত্তর:** $\alpha=\dfrac{2\pi}{3},\ \dfrac{4\pi}{3}$

**(গ)** ব্যবধিটি (খ)-এর মতোই দ্বিতীয় ও তৃতীয় চতুর্ভাগ জুড়ে। কিন্তু $\sin$ দ্বিতীয় চতুর্ভাগে ধনাত্মক, তৃতীয় চতুর্ভাগে ঋণাত্মক। $\sin\alpha$ ঋণাত্মক বলে $\alpha$ শুধু তৃতীয় চতুর্ভাগে থাকতে পারে। আমরা জানি $\sin\dfrac{\pi}{3}=\dfrac{\sqrt3}{2}$।

$$\begin{aligned}
\sin\alpha &= -\frac{\sqrt3}{2}=-\sin\frac{\pi}{3} \\[9pt]
&= \sin\left(\pi+\frac{\pi}{3}\right) \\[9pt]
&= \sin\frac{4\pi}{3}
\end{aligned}$$

$\dfrac{\pi}{2}<\dfrac{4\pi}{3}<\dfrac{3\pi}{2}$, তাই মানটি গ্রহণযোগ্য।

::: fig চিত্র: তৃতীয় চতুর্ভাগে $\alpha=\dfrac{4\pi}{3}$; ঋণাত্মক $X$ অক্ষের সাথে সূক্ষ্মকোণ $\dfrac{\pi}{3}$
<svg viewBox="0 0 380 280" width="340" class="anim">
<path d="M 190 142 L 190 52 A 90 90 0 0 0 190 232 Z" class="fillA s1" stroke="none"/>
<line x1="72" y1="142" x2="310" y2="142" class="axis arrow"/>
<line x1="190" y1="258" x2="190" y2="26" class="axis arrow"/>
<text x="320" y="147" class="lbl" text-anchor="middle">X</text>
<text x="190" y="20" class="lbl" text-anchor="middle">Y</text>
<circle cx="190" cy="142" r="90" class="thin"/>
<text x="48" y="122" class="bn small tA s1" text-anchor="middle">প্রদত্ত ব্যবধি</text>
<line x1="190" y1="142" x2="145" y2="219.9" pathLength="1" class="draw thick sA s2"/>
<circle cx="145" cy="219.9" r="3" class="dot s2"/>
<path d="M 216 142 A 26 26 0 1 0 177 164.5" pathLength="1" class="arc draw s3"/>
<text x="138.5" y="242.2" class="num s3" text-anchor="end">α = 4π/3</text>
<text x="132.8" y="179" class="num small tB s4" text-anchor="middle">π/3</text>
<path d="M 140 142 A 50 50 0 0 0 165 185.3" class="hl s4"/>
</svg>
:::

**উত্তর:** $\alpha=\dfrac{4\pi}{3}$

::: warn
$-\sin\dfrac{\pi}{3}=\sin\left(2\pi-\dfrac{\pi}{3}\right)=\sin\dfrac{5\pi}{3}$-ও সত্য, কিন্তু $\dfrac{5\pi}{3}>\dfrac{3\pi}{2}$, অর্থাৎ ব্যবধির বাইরে। তাই $\dfrac{5\pi}{3}$ উত্তর নয়।
:::

**(ঘ)** $\pi<\alpha<2\pi$, অর্থাৎ তৃতীয় ও চতুর্থ চতুর্ভাগ জুড়ে ব্যবধি। $\cot$ তৃতীয় চতুর্ভাগে ধনাত্মক, চতুর্থ চতুর্ভাগে ঋণাত্মক। $\cot\alpha$ ঋণাত্মক বলে $\alpha$ চতুর্থ চতুর্ভাগে। আমরা জানি $\cot\dfrac{\pi}{4}=1$।

$$\begin{aligned}
\cot\alpha &= -1=-\cot\frac{\pi}{4} \\[9pt]
&= \cot\left(2\pi-\frac{\pi}{4}\right) \\[9pt]
&= \cot\frac{7\pi}{4}
\end{aligned}$$

$\pi<\dfrac{7\pi}{4}<2\pi$, তাই মানটি গ্রহণযোগ্য।

::: fig চিত্র: চতুর্থ চতুর্ভাগে $\alpha=\dfrac{7\pi}{4}$; $X$ অক্ষের সাথে সূক্ষ্মকোণ $\dfrac{\pi}{4}$
<svg viewBox="0 0 380 280" width="340" class="anim">
<path d="M 190 142 L 100 142 A 90 90 0 0 0 280 142 Z" class="fillA s1" stroke="none"/>
<line x1="72" y1="142" x2="310" y2="142" class="axis arrow"/>
<line x1="190" y1="258" x2="190" y2="26" class="axis arrow"/>
<text x="320" y="147" class="lbl" text-anchor="middle">X</text>
<text x="190" y="20" class="lbl" text-anchor="middle">Y</text>
<circle cx="190" cy="142" r="90" class="thin"/>
<text x="82" y="252" class="bn small tA s1" text-anchor="middle">প্রদত্ত ব্যবধি</text>
<line x1="190" y1="142" x2="253.6" y2="205.6" pathLength="1" class="draw thick sA s2"/>
<circle cx="253.6" cy="205.6" r="3" class="dot s2"/>
<path d="M 216 142 A 26 26 0 1 0 208.4 160.4" pathLength="1" class="arc draw s3"/>
<text x="262.8" y="225.8" class="num s3" text-anchor="start">α = 7π/4</text>
<text x="251" y="171.3" class="num small tB s4" text-anchor="middle">π/4</text>
<path d="M 225.4 177.4 A 50 50 0 0 0 240 142" class="hl s4"/>
</svg>
:::

**উত্তর:** $\alpha=\dfrac{7\pi}{4}$
:::
