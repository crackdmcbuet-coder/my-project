### আদর্শ কোণের মান বসিয়ে হিসাব

::: formula মান বসাতে যা লাগবে
| কোণ | $\sin$ | $\cos$ | $\tan$ | $\cot$ | $\sec$ | $\cosec$ |
|---|---|---|---|---|---|---|
| $\dfrac{\pi}{6}$ | $\dfrac12$ | $\dfrac{\sqrt3}{2}$ | $\dfrac{1}{\sqrt3}$ | $\sqrt3$ | $\dfrac{2}{\sqrt3}$ | $2$ |
| $\dfrac{\pi}{4}$ | $\dfrac{1}{\sqrt2}$ | $\dfrac{1}{\sqrt2}$ | $1$ | $1$ | $\sqrt2$ | $\sqrt2$ |
| $\dfrac{\pi}{3}$ | $\dfrac{\sqrt3}{2}$ | $\dfrac12$ | $\sqrt3$ | $\dfrac{1}{\sqrt3}$ | $2$ | $\dfrac{2}{\sqrt3}$ |
| $\dfrac{\pi}{2}$ | $1$ | $0$ | অসংজ্ঞায়িত | $0$ | অসংজ্ঞায়িত | $1$ |
:::

$\sin^2\dfrac{\pi}{6}$ মানে $\left(\sin\dfrac{\pi}{6}\right)^2$: আগে অনুপাতের মান, তারপর বর্গ।

::: example উদাহরণ ১৩
মান নির্ণয় করো: $\sin^2\dfrac{\pi}{6}+\cos^2\dfrac{\pi}{4}+\tan^2\dfrac{\pi}{3}+\cot^2\dfrac{\pi}{2}$

::: sol
এখানে $\sin\dfrac{\pi}{6}=\dfrac12$, $\cos\dfrac{\pi}{4}=\dfrac{1}{\sqrt2}$, $\tan\dfrac{\pi}{3}=\sqrt3$ এবং $\cot\dfrac{\pi}{2}=\dfrac{\cos\frac{\pi}{2}}{\sin\frac{\pi}{2}}=\dfrac01=0$।

$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \left(\frac12\right)^2+\left(\frac{1}{\sqrt2}\right)^2+\left(\sqrt3\right)^2+0^2 \\[9pt]
&= \frac14+\frac12+3 \\[9pt]
&= \frac{1+2+12}{4}=\frac{15}{4}=3\frac34
\end{aligned}$$

**উত্তর:** $3\dfrac34$
:::
:::

::: warn
$\tan\dfrac{\pi}{2}$ অসংজ্ঞায়িত বলে $\cot\dfrac{\pi}{2}$-কেও অসংজ্ঞায়িত ভেবো না। $\cot\theta=\dfrac{\cos\theta}{\sin\theta}$, আর $\sin\dfrac{\pi}{2}=1\neq0$; তাই $\cot\dfrac{\pi}{2}=0$। এ ক্ষেত্রে $\cot\theta=\dfrac{1}{\tan\theta}$ ব্যবহার করা যায় না।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৭২)
(ক) $\sin^2\dfrac{\pi}{4}\cos^2\dfrac{\pi}{3}+\tan^2\dfrac{\pi}{6}\sec^2\dfrac{\pi}{3}+\cot^2\dfrac{\pi}{3}\cosec^2\dfrac{\pi}{4}$ এর মান নির্ণয় করো।

(খ) সরল করো:
$$\frac{\sin^2\frac{\pi}{3}+\sin\frac{\pi}{3}\cos\frac{\pi}{3}+\cos^2\frac{\pi}{3}}{\sin\frac{\pi}{3}+\cos\frac{\pi}{3}}-\frac{\sin^2\frac{\pi}{3}-\sin\frac{\pi}{3}\cos\frac{\pi}{3}+\cos^2\frac{\pi}{3}}{\sin\frac{\pi}{3}-\cos\frac{\pi}{3}}$$

::: sol
**(ক)**
$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \left(\frac{1}{\sqrt2}\right)^2\left(\frac12\right)^2+\left(\frac{1}{\sqrt3}\right)^2(2)^2+\left(\frac{1}{\sqrt3}\right)^2\left(\sqrt2\right)^2 \\[9pt]
&= \frac12\cdot\frac14+\frac13\cdot4+\frac13\cdot2 \\[9pt]
&= \frac18+\frac43+\frac23 \\[9pt]
&= \frac18+2=\frac{17}{8}=2\frac18
\end{aligned}$$

**উত্তর:** $2\dfrac18$

**(খ)** লেখা ছোটো করতে $s=\sin\dfrac{\pi}{3}=\dfrac{\sqrt3}{2}$ এবং $c=\cos\dfrac{\pi}{3}=\dfrac12$ ধরি। তাহলে
$$s^2+c^2=1,\qquad sc=\frac{\sqrt3}{4},\qquad s^2-c^2=\frac34-\frac14=\frac12$$

$$\begin{aligned}
\text{প্রদত্ত রাশি} &= \frac{1+sc}{s+c}-\frac{1-sc}{s-c} \\[9pt]
&= \frac{(1+sc)(s-c)-(1-sc)(s+c)}{(s+c)(s-c)} \\[9pt]
&= \frac{(s-c+s^2c-sc^2)-(s+c-s^2c-sc^2)}{s^2-c^2} \\[9pt]
&= \frac{-2c+2s^2c}{s^2-c^2} \\[9pt]
&= \frac{-2c(1-s^2)}{s^2-c^2} \\[9pt]
&= \frac{-2c^3}{s^2-c^2} \qquad [\because 1-s^2=c^2]
\end{aligned}$$

এখন $c=\dfrac12$ ও $s^2-c^2=\dfrac12$ বসিয়ে
$$\frac{-2\left(\frac12\right)^3}{\frac12}=-\frac14\times2=-\frac12$$

**উত্তর:** $-\dfrac12$
:::
:::

::: tip
বারবার আসা অনুপাতকে $s$, $c$ ধরে আগে বীজগণিতে সরল করলে $\sqrt3$ নিয়ে লম্বা হিসাব এড়ানো যায়। তবে $s$, $c$ কী, তা উত্তরে লিখে নেবে।
:::

### শর্ত দেওয়া থাকলে অনুপাত নির্ণয়

::: concept দুই অজানাকে এক অজানা বানাও
$7\sin^2\theta+3\cos^2\theta=4$ সমীকরণে $\sin\theta$ ও $\cos\theta$ দেখতে দুটি অজানা রাশি। কিন্তু $\sin^2\theta+\cos^2\theta=1$ সম্পর্কে তারা বাঁধা। তাই একটির জায়গায় অন্যটি বসালে থাকে একটিমাত্র অজানার সাধারণ বীজগাণিতিক সমীকরণ।
:::

::: steps শর্ত থেকে মান বের করার ধাপ
1. **এক অনুপাতে আনো:** যে অনুপাতের শুধু বর্গ আছে, সেটিকে $1-(\ldots)^2$ লিখে বদলাও।
2. **সমাধান করো:** পাওয়া একঘাত বা দ্বিঘাত সমীকরণ থেকে অনুপাতটির মান বের করো।
3. **যাচাই করো:** $-1\leq\sin\theta\leq1$, $-1\leq\cos\theta\leq1$ এবং $\theta$ এর প্রদত্ত সীমার সাথে মেলাও।
4. **চাওয়া অনুপাত লেখো:** প্রতিটি গ্রহণযোগ্য মানের জন্য আলাদা করে উত্তর বের করো।
:::

::: example উদাহরণ ১৪
$7\sin^2\theta+3\cos^2\theta=4$ হলে প্রমাণ করো যে, $\tan\theta=\pm\dfrac{1}{\sqrt3}$।

::: sol
$$\begin{aligned}
& 7\sin^2\theta+3\cos^2\theta=4 \\
\Rightarrow\ & 7\sin^2\theta+3(1-\sin^2\theta)=4 \\
\Rightarrow\ & 7\sin^2\theta+3-3\sin^2\theta=4 \\
\Rightarrow\ & 4\sin^2\theta=1 \\[6pt]
\Rightarrow\ & \sin^2\theta=\frac14
\end{aligned}$$

তাহলে $\cos^2\theta=1-\dfrac14=\dfrac34$।

$$\begin{aligned}
\tan^2\theta &= \frac{\sin^2\theta}{\cos^2\theta}=\frac14\times\frac43=\frac13 \\[9pt]
\therefore \tan\theta &= \pm\frac{1}{\sqrt3}
\end{aligned}$$
**(প্রমাণিত)**

**বিকল্প (ভাগ করে):** $\cos\theta=0$ হলে $\sin^2\theta=1$, তখন বামপক্ষ $7\neq4$। কাজেই $\cos\theta\neq0$; উভয়পক্ষকে $\cos^2\theta$ দিয়ে ভাগ করি।
$$\begin{aligned}
& 7\tan^2\theta+3=4\sec^2\theta \\
\Rightarrow\ & 7\tan^2\theta+3=4(1+\tan^2\theta) \\
\Rightarrow\ & 3\tan^2\theta=1 \\[6pt]
\Rightarrow\ & \tan\theta=\pm\frac{1}{\sqrt3}
\end{aligned}$$
:::
:::

এখানে $\pm$ থেকে একটি বাদ দেওয়া হয়নি কেন? কারণ $\theta$ এর কোনো সীমা দেওয়া নেই; চার চতুর্ভাগেই এমন একটি করে রশ্মি আছে, যা শর্তটি মানে।

::: fig চিত্র: $\sin^2\theta=\dfrac14$ মানা চারটি রশ্মি; নীল রশ্মিতে $\tan\theta$ ধনাত্মক, কমলা রশ্মিতে ঋণাত্মক
<svg viewBox="-25 0 395 285" width="350" class="anim">
<line x1="30" y1="145" x2="310" y2="145" class="axis arrow"/>
<line x1="170" y1="270" x2="170" y2="20" class="axis arrow"/>
<text x="313" y="161" class="lbl" text-anchor="middle">X</text>
<text x="183" y="28" class="lbl" text-anchor="middle">Y</text>
<circle cx="170" cy="145" r="100" class="thin"/>
<text x="161" y="164" class="lbl" text-anchor="middle">O</text>
<line x1="170" y1="145" x2="256.6" y2="95" pathLength="1" class="aux draw s1"/>
<circle cx="256.6" cy="95" r="3" class="dot s1"/>
<line x1="170" y1="145" x2="83.4" y2="195" pathLength="1" class="aux draw s1"/>
<circle cx="83.4" cy="195" r="3" class="dot s1"/>
<line x1="170" y1="145" x2="83.4" y2="95" pathLength="1" class="hl draw s2"/>
<circle cx="83.4" cy="95" r="3" class="dot s2"/>
<line x1="170" y1="145" x2="256.6" y2="195" pathLength="1" class="hl draw s2"/>
<circle cx="256.6" cy="195" r="3" class="dot s2"/>
<text x="262" y="87" class="num tA s1" text-anchor="start">tan θ = 1/√3</text>
<text x="78" y="213" class="num tA s1" text-anchor="end">tan θ = 1/√3</text>
<text x="78" y="87" class="num tB s2" text-anchor="end">tan θ = −1/√3</text>
<text x="262" y="213" class="num tB s2" text-anchor="start">tan θ = −1/√3</text>
</svg>
:::

::: example উদাহরণ ১৫
$15\cos^2\theta+2\sin\theta=7$ এবং $-\dfrac{\pi}{2}<\theta<\dfrac{\pi}{2}$ হলে $\cot\theta$ এর মান নির্ণয় করো।

::: sol
$\cos\theta$ আছে কেবল বর্গ আকারে, তাই সেটিকেই $\sin\theta$ দিয়ে বদলাই।

$$\begin{aligned}
& 15(1-\sin^2\theta)+2\sin\theta=7 \\
\Rightarrow\ & 15-15\sin^2\theta+2\sin\theta-7=0 \\
\Rightarrow\ & 15\sin^2\theta-2\sin\theta-8=0 \\
\Rightarrow\ & 15\sin^2\theta-12\sin\theta+10\sin\theta-8=0 \\
\Rightarrow\ & 3\sin\theta(5\sin\theta-4)+2(5\sin\theta-4)=0 \\
\Rightarrow\ & (5\sin\theta-4)(3\sin\theta+2)=0
\end{aligned}$$

$$\therefore \sin\theta=\frac45 \quad\text{অথবা}\quad \sin\theta=-\frac23$$

**কোনটি গ্রহণযোগ্য?** $-\dfrac{\pi}{2}<\theta<\dfrac{\pi}{2}$ সীমায় $\sin\theta$ এর মান $-1$ ও $1$ এর মধ্যে ধনাত্মক বা ঋণাত্মক দুটোই হতে পারে। তাই দুটি মানই গ্রহণযোগ্য। আর এই সীমায় (১ম ও ৪র্থ চতুর্ভাগ) $\cos\theta$ সব সময় **ধনাত্মক**।

::: fig চিত্র: সবুজ অংশে $-\dfrac{\pi}{2}<\theta<\dfrac{\pi}{2}$; $\theta$ এর দুটি অবস্থানেই $\cos\theta$ ধনাত্মক
<svg viewBox="0 0 310 285" width="310" class="anim">
<path d="M110 245 A100 100 0 0 0 110 45 Z" class="fillC"/>
<line x1="30" y1="145" x2="265" y2="145" class="axis arrow"/>
<line x1="110" y1="270" x2="110" y2="20" class="axis arrow"/>
<text x="268" y="161" class="lbl" text-anchor="middle">X</text>
<text x="123" y="28" class="lbl" text-anchor="middle">Y</text>
<text x="99" y="161" class="lbl" text-anchor="middle">O</text>
<line x1="110" y1="145" x2="170" y2="65" pathLength="1" class="aux draw s1"/>
<circle cx="170" cy="65" r="3" class="dot s1"/>
<line x1="170" y1="65" x2="170" y2="145" class="dash s1"/>
<text x="182" y="63" class="num tA s1" text-anchor="start">sin θ = 4/5</text>
<line x1="110" y1="145" x2="184.5" y2="211.7" pathLength="1" class="hl draw s2"/>
<circle cx="184.5" cy="211.7" r="3" class="dot s2"/>
<line x1="184.5" y1="211.7" x2="184.5" y2="145" class="dash s2"/>
<text x="196.5" y="223.7" class="num tB s2" text-anchor="start">sin θ = −2/3</text>
<text x="144" y="136" class="num tA s1" text-anchor="middle">3/5</text>
<text x="152" y="162" class="num tB s2" text-anchor="middle">√5/3</text>
</svg>
:::

**$\sin\theta=\dfrac45$ হলে:**
$$\begin{aligned}
\cos\theta &= \sqrt{1-\frac{16}{25}}=\sqrt{\frac{9}{25}}=\frac35 \\[9pt]
\cot\theta &= \frac{\cos\theta}{\sin\theta}=\frac35\times\frac54=\frac34
\end{aligned}$$

**$\sin\theta=-\dfrac23$ হলে:**
$$\begin{aligned}
\cos\theta &= \sqrt{1-\frac49}=\sqrt{\frac59}=\frac{\sqrt5}{3} \\[9pt]
\cot\theta &= \frac{\cos\theta}{\sin\theta}=\frac{\sqrt5}{3}\times\left(-\frac32\right)=-\frac{\sqrt5}{2}
\end{aligned}$$

**যাচাই:** $\sin\theta=\dfrac45$ হলে $15\cdot\dfrac{9}{25}+\dfrac85=\dfrac{27+8}{5}=7$; আর $\sin\theta=-\dfrac23$ হলে $15\cdot\dfrac59-\dfrac43=\dfrac{25-4}{3}=7$।

**উত্তর:** $\cot\theta=\dfrac34$ অথবা $-\dfrac{\sqrt5}{2}$
:::
:::

::: warn
- $\sin\theta$ ঋণাত্মক এলেই বাদ দেবে না; আগে $\theta$ এর সীমা দেখো। এখানে সীমা $0<\theta<\dfrac{\pi}{2}$ হলে $-\dfrac23$ বাদ যেত, কারণ প্রথম চতুর্ভাগে $\sin\theta$ ধনাত্মক।

- $\sin\theta=\dfrac32$ বা $\cos\theta=-2$ এর মতো মান এলে সেটি অবশ্যই বাদ, কারণ $\lvert\sin\theta\rvert\leq1$ ও $\lvert\cos\theta\rvert\leq1$।
:::

### নির্দিষ্ট কোণে সূত্র যাচাই

::: concept $\sin(A+B)$ কি $\sin A+\sin B$?
$A=\dfrac{\pi}{3}$, $B=\dfrac{\pi}{6}$ নিয়ে দেখি। $\sin(A+B)=\sin\dfrac{\pi}{2}=1$। কিন্তু $\sin A+\sin B=\dfrac{\sqrt3}{2}+\dfrac12\approx1.37$, যা $1$ এর চেয়ে বড়ো। তাহলে $\sin$ আলাদা আলাদা করে যোগ করা যায় না। সঠিক সম্পর্কে $\sin$ ও $\cos$ মিশে থাকে: $\sin A\cos B+\cos A\sin B=\dfrac34+\dfrac14=1$।
:::

::: fig চিত্র: $A=\dfrac{\pi}{3}$, $B=\dfrac{\pi}{6}$ এর জন্য তিনটি রাশির মান তুলনা
<svg viewBox="0 -10 430 262" width="400" class="anim">
<line x1="40" y1="205" x2="420" y2="205" class="axis"/>
<line x1="40" y1="55" x2="420" y2="55" class="dash aux s1"/>
<text x="34" y="60" class="num tA s1" text-anchor="end">1</text>
<rect x="70" y="55" width="60" height="150" class="fillA sA s1"/>
<text x="100" y="135" class="num s1" text-anchor="middle">1</text>
<rect x="190" y="92.5" width="60" height="112.5" class="fillC sC s2"/>
<text x="220" y="153.8" class="num s2" text-anchor="middle">3/4</text>
<rect x="190" y="55" width="60" height="37.5" class="fillB sB s2"/>
<text x="220" y="78.8" class="num s2" text-anchor="middle">1/4</text>
<rect x="330" y="75.1" width="60" height="129.9" class="fillC sC s3"/>
<text x="360" y="145" class="num s3" text-anchor="middle">√3/2</text>
<rect x="330" y="0.1" width="60" height="75" class="fillB sB s3"/>
<text x="360" y="42.6" class="num s3" text-anchor="middle">1/2</text>
<text x="100" y="223" class="num s1" text-anchor="middle">sin(A+B)</text>
<text x="220" y="223" class="num small s2" text-anchor="middle">sin A cos B + cos A sin B</text>
<text x="360" y="223" class="num s3" text-anchor="middle">sin A + sin B</text>
<text x="220" y="241" class="bn tC s2" text-anchor="middle">সমান</text>
<text x="360" y="241" class="bn tB s3" text-anchor="middle">বেশি, মেলে না</text>
</svg>
:::

এ ধরনের প্রশ্নে বামপক্ষ আর ডানপক্ষের মান **আলাদা করে** বের করে দেখাতে হয় যে দুটি সমান।

::: example উদাহরণ ১৬
$A=\dfrac{\pi}{3}$ ও $B=\dfrac{\pi}{6}$ হলে প্রমাণ করো যে,

(ক) $\sin(A+B)=\sin A\cos B+\cos A\sin B$

(খ) $\tan(A-B)=\dfrac{\tan A-\tan B}{1+\tan A\tan B}$

::: sol
**(ক)** বামপক্ষ $=\sin\left(\dfrac{\pi}{3}+\dfrac{\pi}{6}\right)=\sin\dfrac{\pi}{2}=1$

$$\begin{aligned}
\text{ডানপক্ষ} &= \sin\frac{\pi}{3}\cos\frac{\pi}{6}+\cos\frac{\pi}{3}\sin\frac{\pi}{6} \\[9pt]
&= \frac{\sqrt3}{2}\cdot\frac{\sqrt3}{2}+\frac12\cdot\frac12 \\[9pt]
&= \frac34+\frac14=1
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ **(প্রমাণিত)**

**(খ)** বামপক্ষ $=\tan\left(\dfrac{\pi}{3}-\dfrac{\pi}{6}\right)=\tan\dfrac{\pi}{6}=\dfrac{1}{\sqrt3}$

$$\begin{aligned}
\text{ডানপক্ষ} &= \frac{\tan\dfrac{\pi}{3}-\tan\dfrac{\pi}{6}}{1+\tan\dfrac{\pi}{3}\tan\dfrac{\pi}{6}} \\[9pt]
&= \frac{\sqrt3-\dfrac{1}{\sqrt3}}{1+\sqrt3\cdot\dfrac{1}{\sqrt3}} \\[9pt]
&= \frac{\dfrac{3-1}{\sqrt3}}{1+1} \\[9pt]
&= \frac{2}{\sqrt3}\times\frac12=\frac{1}{\sqrt3}
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ **(প্রমাণিত)**
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৭৪)
$A=\dfrac{\pi}{3}$ ও $B=\dfrac{\pi}{6}$ এর জন্য প্রমাণ করো:

(ক) $\sin(A-B)=\sin A\cos B-\cos A\sin B$

(খ) $\cos(A+B)=\cos A\cos B-\sin A\sin B$

(গ) $\cos(A-B)=\cos A\cos B+\sin A\sin B$

(ঘ) $\tan 2B=\dfrac{2\tan B}{1-\tan^2B}$

::: sol
এখানে $A+B=\dfrac{\pi}{2}$, $A-B=\dfrac{\pi}{6}$ এবং $2B=\dfrac{\pi}{3}$।

**(ক)** বামপক্ষ $=\sin\dfrac{\pi}{6}=\dfrac12$
$$\begin{aligned}
\text{ডানপক্ষ} &= \sin\frac{\pi}{3}\cos\frac{\pi}{6}-\cos\frac{\pi}{3}\sin\frac{\pi}{6} \\[9pt]
&= \frac{\sqrt3}{2}\cdot\frac{\sqrt3}{2}-\frac12\cdot\frac12=\frac34-\frac14=\frac12
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ **(প্রমাণিত)**

**(খ)** বামপক্ষ $=\cos\dfrac{\pi}{2}=0$
$$\begin{aligned}
\text{ডানপক্ষ} &= \cos\frac{\pi}{3}\cos\frac{\pi}{6}-\sin\frac{\pi}{3}\sin\frac{\pi}{6} \\[9pt]
&= \frac12\cdot\frac{\sqrt3}{2}-\frac{\sqrt3}{2}\cdot\frac12=\frac{\sqrt3}{4}-\frac{\sqrt3}{4}=0
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ **(প্রমাণিত)**

**(গ)** বামপক্ষ $=\cos\dfrac{\pi}{6}=\dfrac{\sqrt3}{2}$
$$\begin{aligned}
\text{ডানপক্ষ} &= \cos\frac{\pi}{3}\cos\frac{\pi}{6}+\sin\frac{\pi}{3}\sin\frac{\pi}{6} \\[9pt]
&= \frac{\sqrt3}{4}+\frac{\sqrt3}{4}=\frac{2\sqrt3}{4}=\frac{\sqrt3}{2}
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ **(প্রমাণিত)**

**(ঘ)** বামপক্ষ $=\tan\dfrac{\pi}{3}=\sqrt3$
$$\begin{aligned}
\text{ডানপক্ষ} &= \frac{2\tan\dfrac{\pi}{6}}{1-\tan^2\dfrac{\pi}{6}}
= \frac{2\cdot\dfrac{1}{\sqrt3}}{1-\dfrac13} \\[9pt]
&= \frac{2}{\sqrt3}\times\frac32=\frac{3}{\sqrt3}=\sqrt3
\end{aligned}$$
$\therefore$ বামপক্ষ $=$ ডানপক্ষ **(প্রমাণিত)**
:::
:::

::: warn
- এখানে সূত্রগুলো কেবল $A=\dfrac{\pi}{3}$, $B=\dfrac{\pi}{6}$ এর জন্য দেখানো হলো। একটি মানে মিললেই সব কোণের জন্য প্রমাণ হয়ে যায় না; সাধারণ প্রমাণ আলাদা, আর তা উচ্চতর শ্রেণিতে শিখবে।

- যা প্রমাণ করতে হবে তা ধরে নিয়ে শুরু কোরো না। দুই পক্ষের মান আলাদা বের করো, শেষে সমান দেখাও।

- $\tan2B\neq2\tan B$। এখানে $\tan2B=\sqrt3$, কিন্তু $2\tan B=\dfrac{2}{\sqrt3}$।
:::
