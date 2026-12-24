::: q ৫
মান নির্ণয় করো:

(ক) $\cos\dfrac{9\pi}{4}+\cos\dfrac{5\pi}{4}+\sin\dfrac{31\pi}{36}-\sin\dfrac{5\pi}{36}$

(খ) $\cot\dfrac{\pi}{20}\cot\dfrac{3\pi}{20}\cot\dfrac{5\pi}{20}\cot\dfrac{7\pi}{20}\cot\dfrac{9\pi}{20}$

(গ) $\sin^2\dfrac{\pi}{4}+\sin^2\dfrac{3\pi}{4}+\sin^2\dfrac{5\pi}{4}+\sin^2\dfrac{7\pi}{4}$

(ঘ) $\cos^2\dfrac{\pi}{8}+\cos^2\dfrac{3\pi}{8}+\cos^2\dfrac{5\pi}{8}+\cos^2\dfrac{7\pi}{8}$

(ঙ) $\sin^2\dfrac{17\pi}{18}+\sin^2\dfrac{5\pi}{8}+\cos^2\dfrac{37\pi}{18}+\cos^2\dfrac{3\pi}{8}$
:::
::: sol
::: steps এ ধরনের অঙ্কের কৌশল
1. **কোণ ভাঙো:** প্রতিটি কোণকে $n\times\dfrac{\pi}{2}\pm\theta$ আকারে লেখো, যেন $\theta$ সূক্ষ্মকোণ হয়।
2. **অনুপাত ঠিক করো:** $n$ জোড় হলে অনুপাত একই থাকে; $n$ বিজোড় হলে $\sin\leftrightarrow\cos$, $\tan\leftrightarrow\cot$ হয়।
3. **চিহ্ন বসাও:** মূল কোণটি যে চতুর্ভাগে আছে, সেখানে মূল অনুপাতের যে চিহ্ন, সেটিই বসবে।
4. **জোড়া মেলাও:** বিপরীত চিহ্নের পদ কেটে যায়, আর $\sin^2\theta+\cos^2\theta=1$ বা $\tan\theta\cot\theta=1$ কাজে লাগে।
:::

**(ক)** আগে প্রথম তিনটি পদ আলাদা করে সরল করি।

$$\begin{aligned}
\cos\frac{9\pi}{4} &= \cos\left(2\pi+\frac{\pi}{4}\right)=\cos\frac{\pi}{4}=\frac{1}{\sqrt2} \\[9pt]
\cos\frac{5\pi}{4} &= \cos\left(\pi+\frac{\pi}{4}\right)=-\cos\frac{\pi}{4}=-\frac{1}{\sqrt2} \\[9pt]
\sin\frac{31\pi}{36} &= \sin\left(\pi-\frac{5\pi}{36}\right)=\sin\frac{5\pi}{36}
\end{aligned}$$

এখন মান বসিয়ে পাই,

$$\begin{aligned}
&\cos\frac{9\pi}{4}+\cos\frac{5\pi}{4}+\sin\frac{31\pi}{36}-\sin\frac{5\pi}{36} \\[9pt]
&= \frac{1}{\sqrt2}-\frac{1}{\sqrt2}+\sin\frac{5\pi}{36}-\sin\frac{5\pi}{36} \\[6pt]
&= 0
\end{aligned}$$

**উত্তর:** $0$

**(খ)** প্রথম ও শেষ কোণের যোগফল $\dfrac{\pi}{20}+\dfrac{9\pi}{20}=\dfrac{\pi}{2}$, আবার $\dfrac{3\pi}{20}+\dfrac{7\pi}{20}=\dfrac{\pi}{2}$। তাই পূরক কোণের সূত্র $\cot\left(\dfrac{\pi}{2}-\theta\right)=\tan\theta$ ব্যবহার করি।

$$\begin{aligned}
\cot\frac{9\pi}{20} &= \cot\left(\frac{\pi}{2}-\frac{\pi}{20}\right)=\tan\frac{\pi}{20} \\[9pt]
\cot\frac{7\pi}{20} &= \cot\left(\frac{\pi}{2}-\frac{3\pi}{20}\right)=\tan\frac{3\pi}{20} \\[9pt]
\cot\frac{5\pi}{20} &= \cot\frac{\pi}{4}=1
\end{aligned}$$

::: fig চিত্র: জোড়ায় জোড়ায় গুণফল $1$; মাঝের উৎপাদকটিও $1$
<svg viewBox="0 0 400 190" width="380" class="anim">
<rect x="7" y="80" width="66" height="34" rx="6" class="fillA sA"/>
<text x="40" y="102" class="num" text-anchor="middle">cot π/20</text>
<rect x="87" y="80" width="66" height="34" rx="6" class="fillC sC"/>
<text x="120" y="102" class="num" text-anchor="middle">cot 3π/20</text>
<rect x="167" y="80" width="66" height="34" rx="6" class="fillB sB"/>
<text x="200" y="102" class="num" text-anchor="middle">cot 5π/20</text>
<rect x="247" y="80" width="66" height="34" rx="6" class="fillC sC"/>
<text x="280" y="102" class="num" text-anchor="middle">cot 7π/20</text>
<rect x="327" y="80" width="66" height="34" rx="6" class="fillA sA"/>
<text x="360" y="102" class="num" text-anchor="middle">cot 9π/20</text>
<path d="M 40 78 C 40 5 360 5 360 78" pathLength="1" class="draw sA s1"/>
<text x="200" y="16" class="num tA s1" text-anchor="middle">π/20 + 9π/20 = π/2, <tspan class="bn">গুণফল</tspan> 1</text>
<path d="M 120 116 C 120 172 280 172 280 116" pathLength="1" class="draw sC s2"/>
<text x="200" y="178" class="num tC s2" text-anchor="middle">3π/20 + 7π/20 = π/2, <tspan class="bn">গুণফল</tspan> 1</text>
<text x="200" y="134" class="num tB s3" text-anchor="middle">cot π/4 = 1</text>
</svg>
:::

$$\begin{aligned}
&\cot\frac{\pi}{20}\cot\frac{3\pi}{20}\cot\frac{5\pi}{20}\cot\frac{7\pi}{20}\cot\frac{9\pi}{20} \\[9pt]
&= \cot\frac{\pi}{20}\cdot\cot\frac{3\pi}{20}\cdot 1\cdot\tan\frac{3\pi}{20}\cdot\tan\frac{\pi}{20} \\[9pt]
&= \left(\cot\frac{\pi}{20}\tan\frac{\pi}{20}\right)\left(\cot\frac{3\pi}{20}\tan\frac{3\pi}{20}\right) \\[6pt]
&= 1\times 1 \qquad [\because\ \tan\theta\cot\theta=1] \\
&= 1
\end{aligned}$$

**উত্তর:** $1$

**(গ)** প্রতিটি কোণকে $\dfrac{\pi}{4}$ দিয়ে প্রকাশ করি।

$$\begin{aligned}
\sin\frac{3\pi}{4} &= \sin\left(\pi-\frac{\pi}{4}\right)=\sin\frac{\pi}{4}=\frac{1}{\sqrt2} \\[9pt]
\sin\frac{5\pi}{4} &= \sin\left(\pi+\frac{\pi}{4}\right)=-\sin\frac{\pi}{4}=-\frac{1}{\sqrt2} \\[9pt]
\sin\frac{7\pi}{4} &= \sin\left(2\pi-\frac{\pi}{4}\right)=-\sin\frac{\pi}{4}=-\frac{1}{\sqrt2}
\end{aligned}$$

$$\begin{aligned}
&\sin^2\frac{\pi}{4}+\sin^2\frac{3\pi}{4}+\sin^2\frac{5\pi}{4}+\sin^2\frac{7\pi}{4} \\[9pt]
&= \left(\frac{1}{\sqrt2}\right)^2+\left(\frac{1}{\sqrt2}\right)^2+\left(-\frac{1}{\sqrt2}\right)^2+\left(-\frac{1}{\sqrt2}\right)^2 \\[9pt]
&= \frac12+\frac12+\frac12+\frac12 \\[6pt]
&= 2
\end{aligned}$$

**উত্তর:** $2$

**(ঘ)** $\dfrac{\pi}{8}$ আদর্শ কোণ নয়, কিন্তু আলাদা করে এর মান জানার দরকার নেই। প্রতিটি কোণকে $\dfrac{\pi}{8}$ দিয়ে প্রকাশ করি।

$$\begin{aligned}
\cos\frac{3\pi}{8} &= \cos\left(\frac{\pi}{2}-\frac{\pi}{8}\right)=\sin\frac{\pi}{8} \\[9pt]
\cos\frac{5\pi}{8} &= \cos\left(\frac{\pi}{2}+\frac{\pi}{8}\right)=-\sin\frac{\pi}{8} \\[9pt]
\cos\frac{7\pi}{8} &= \cos\left(\pi-\frac{\pi}{8}\right)=-\cos\frac{\pi}{8}
\end{aligned}$$

::: fig চিত্র: $\theta=\dfrac{\pi}{8}$ হলে একক বৃত্তে চারটি কোণের প্রান্তবিন্দু; প্রতিটি বিন্দুর ভুজই ওই কোণের $\cos$
<svg viewBox="0 0 400 200" width="380" class="anim">
<line x1="60" y1="150" x2="340" y2="150" class="axis arrow"/>
<line x1="200" y1="170" x2="200" y2="22" class="axis arrow"/>
<text x="350" y="155" class="lbl" text-anchor="middle">X</text>
<text x="200" y="16" class="lbl" text-anchor="middle">Y</text>
<path d="M 305 150 A 105 105 0 0 0 95 150" class="thin"/>
<line x1="200" y1="150" x2="297" y2="109.8" pathLength="1" class="draw sA s1"/>
<line x1="297" y1="109.8" x2="297" y2="150" class="dash thin s1"/>
<circle cx="297" cy="109.8" r="2.8" class="dot s1"/>
<text x="308.1" y="107.2" class="num s1" text-anchor="start">π/8</text>
<text x="301" y="168" class="num small tA s1" text-anchor="middle">cos θ</text>
<line x1="200" y1="150" x2="240.2" y2="53" pathLength="1" class="draw sB s2"/>
<line x1="240.2" y1="53" x2="240.2" y2="150" class="dash thin s2"/>
<circle cx="240.2" cy="53" r="2.8" class="dot s2"/>
<text x="244.8" y="43.9" class="num s2" text-anchor="start">3π/8</text>
<text x="240.2" y="168" class="num small tB s2" text-anchor="middle">sin θ</text>
<line x1="200" y1="150" x2="159.8" y2="53" pathLength="1" class="draw sB s3"/>
<line x1="159.8" y1="53" x2="159.8" y2="150" class="dash thin s3"/>
<circle cx="159.8" cy="53" r="2.8" class="dot s3"/>
<text x="155.2" y="43.9" class="num s3" text-anchor="end">5π/8</text>
<text x="159.8" y="168" class="num small tB s3" text-anchor="middle">−sin θ</text>
<line x1="200" y1="150" x2="103" y2="109.8" pathLength="1" class="draw sA s4"/>
<line x1="103" y1="109.8" x2="103" y2="150" class="dash thin s4"/>
<circle cx="103" cy="109.8" r="2.8" class="dot s4"/>
<text x="91.9" y="107.2" class="num s4" text-anchor="end">7π/8</text>
<text x="99" y="168" class="num small tA s4" text-anchor="middle">−cos θ</text>
</svg>
:::

$$\begin{aligned}
&\cos^2\frac{\pi}{8}+\cos^2\frac{3\pi}{8}+\cos^2\frac{5\pi}{8}+\cos^2\frac{7\pi}{8} \\[9pt]
&= \cos^2\frac{\pi}{8}+\sin^2\frac{\pi}{8}+\left(-\sin\frac{\pi}{8}\right)^2+\left(-\cos\frac{\pi}{8}\right)^2 \\[9pt]
&= \left(\cos^2\frac{\pi}{8}+\sin^2\frac{\pi}{8}\right)+\left(\sin^2\frac{\pi}{8}+\cos^2\frac{\pi}{8}\right) \\[6pt]
&= 1+1 \qquad [\because\ \sin^2\theta+\cos^2\theta=1] \\
&= 2
\end{aligned}$$

**উত্তর:** $2$

**(ঙ)** হর $18$-এর কোণ দুটিকে $\dfrac{\pi}{18}$ দিয়ে, আর হর $8$-এর কোণ দুটিকে $\dfrac{3\pi}{8}$ দিয়ে মেলাই।

$$\begin{aligned}
\sin\frac{17\pi}{18} &= \sin\left(\pi-\frac{\pi}{18}\right)=\sin\frac{\pi}{18} \\[9pt]
\cos\frac{37\pi}{18} &= \cos\left(2\pi+\frac{\pi}{18}\right)=\cos\frac{\pi}{18} \\[9pt]
\sin\frac{5\pi}{8} &= \sin\left(\pi-\frac{3\pi}{8}\right)=\sin\frac{3\pi}{8}
\end{aligned}$$

$$\begin{aligned}
&\sin^2\frac{17\pi}{18}+\sin^2\frac{5\pi}{8}+\cos^2\frac{37\pi}{18}+\cos^2\frac{3\pi}{8} \\[9pt]
&= \sin^2\frac{\pi}{18}+\sin^2\frac{3\pi}{8}+\cos^2\frac{\pi}{18}+\cos^2\frac{3\pi}{8} \\[9pt]
&= \left(\sin^2\frac{\pi}{18}+\cos^2\frac{\pi}{18}\right)+\left(\sin^2\frac{3\pi}{8}+\cos^2\frac{3\pi}{8}\right) \\[6pt]
&= 1+1 \\
&= 2
\end{aligned}$$

**উত্তর:** $2$

::: warn
$\cos\dfrac{5\pi}{8}=-\sin\dfrac{\pi}{8}$ — এখানে ঋণাত্মক চিহ্ন আছে। বর্গ করলে চিহ্ন মুছে যায় বলে (গ), (ঘ), (ঙ)-তে চিহ্ন ভুল করলেও উত্তর মিলে যেতে পারে, কিন্তু (ক)-এর মতো বর্গহীন অঙ্কে উত্তর ভুল হবে। তাই চিহ্ন সবসময় চতুর্ভাগ দেখে লেখো।
:::
:::
