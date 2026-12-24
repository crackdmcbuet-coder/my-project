## ৮.৬ অনুপাত ও অভেদের প্রয়োগ

সংজ্ঞা, অভেদ, চতুর্ভাগের চিহ্ন আর আদর্শ কোণের মান — চারটি হাতিয়ারই এখন তোমার হাতে। এই অংশে এগুলো দিয়ে চার ধরনের সমস্যা সমাধান করব।

::: cards এই অংশের চার ধরনের সমস্যা
- **একটি থেকে সব অনুপাত**
  $\cos\theta$ জানা, বাকি পাঁচটি চাই (উদাহরণ ১১, ১২)
- **মান বসিয়ে হিসাব**
  $\dfrac{\pi}{6},\dfrac{\pi}{4},\dfrac{\pi}{3},\dfrac{\pi}{2}$ কোণের মান বসাও (উদাহরণ ১৩)
- **শর্ত থেকে মান**
  $\sin\theta$, $\cos\theta$ মেশানো সমীকরণ দেওয়া (উদাহরণ ১৪, ১৫)
- **সূত্র যাচাই**
  $A$, $B$ এর নির্দিষ্ট মানে দুই পক্ষ মেলাও (উদাহরণ ১৬)
:::

### একটি অনুপাত থেকে বাকি সবগুলো

::: concept একটি অনুপাত মানেই ত্রিভুজের আকৃতি
$\cos\theta=\dfrac45$ বললে বোঝায়, ভূমি আর অতিভুজের অনুপাত $4:5$। দুই বাহুর অনুপাত জানলে পিথাগোরাসের উপপাদ্য থেকে তৃতীয় বাহুও পাওয়া যায়: $\sqrt{5^2-4^2}=3$। তিন বাহুর অনুপাত জানা হয়ে গেলে ছয়টি ত্রিকোণমিতিক অনুপাতই জানা হয়ে যায়।

ত্রিভুজ শুধু **সংখ্যাটা** দেয়। যোগ না বিয়োগ **চিহ্ন** হবে, তা বলে দেয় $\theta$ কোন চতুর্ভাগে আছে।
:::

::: formula কাজে লাগবে যে সম্পর্কগুলো
$$\sin^2\theta+\cos^2\theta=1,\qquad \sec^2\theta-\tan^2\theta=1,\qquad \cosec^2\theta-\cot^2\theta=1$$
$$\tan\theta=\frac{\sin\theta}{\cos\theta},\quad \cot\theta=\frac{\cos\theta}{\sin\theta},\quad \sec\theta=\frac1{\cos\theta},\quad \cosec\theta=\frac1{\sin\theta}$$
প্রতিটি সম্পর্ক সেই সব $\theta$ এর জন্য সত্য, যেখানে ব্যবহৃত অনুপাতগুলো সংজ্ঞায়িত (হর $0$ নয়)।
:::

::: steps একটি অনুপাত ও চতুর্ভাগ থেকে সব অনুপাত
1. **চতুর্ভাগ ঠিক করো:** $\theta$ এর সীমা দেখে লেখো কোন অনুপাত ধনাত্মক, কোনটি ঋণাত্মক।
2. **মান বের করো:** অভেদ ব্যবহার করো, অথবা $P(x,y)$ বিন্দু নিয়ে সমকোণী ত্রিভুজ আঁকো।
3. **চিহ্ন বাছো:** বর্গমূলের $\pm$ থেকে চতুর্ভাগের সাথে মেলে এমন চিহ্নটি রাখো।
4. **বাকিগুলো লেখো:** $\sin\theta$ ও $\cos\theta$ জানা হলে ভাগ করে আর উল্টে অন্য চারটি পাও।
:::

::: example উদাহরণ ১১
$\theta$ সূক্ষ্মকোণ $\left(0<\theta<\dfrac{\pi}{2}\right)$ এবং $\cos\theta=\dfrac45$ হলে অন্য ত্রিকোণমিতিক অনুপাতগুলোর মান নির্ণয় করো।

::: sol
**পদ্ধতি ১: অভেদের সাহায্যে**

$$\begin{aligned}
\sin^2\theta &= 1-\cos^2\theta \\[6pt]
&= 1-\left(\frac45\right)^2 \\[9pt]
&= \frac{25-16}{25}=\frac{9}{25} \\[9pt]
\therefore \sin\theta &= \pm\frac35
\end{aligned}$$

$\theta$ সূক্ষ্মকোণ, অর্থাৎ প্রথম চতুর্ভাগে; সেখানে সব অনুপাত ধনাত্মক। তাই $\sin\theta=\dfrac35$।

$$\begin{aligned}
\tan\theta &= \frac{\sin\theta}{\cos\theta}=\frac35\div\frac45=\frac35\times\frac54=\frac34 \\[9pt]
\cot\theta &= \frac{\cos\theta}{\sin\theta}=\frac45\div\frac35=\frac45\times\frac53=\frac43 \\[9pt]
\sec\theta &= \frac{1}{\cos\theta}=\frac54 \\[9pt]
\cosec\theta &= \frac{1}{\sin\theta}=\frac53
\end{aligned}$$

**অন্য অভেদ দিয়ে মিলিয়ে নেওয়া:** $\theta$ প্রথম চতুর্ভাগে বলে ধনাত্মক বর্গমূল নিয়ে

$$\begin{aligned}
\tan\theta &= \sqrt{\sec^2\theta-1}=\sqrt{\frac{25}{16}-1}=\sqrt{\frac{9}{16}}=\frac34 \\[9pt]
\cot\theta &= \sqrt{\cosec^2\theta-1}=\sqrt{\frac{25}{9}-1}=\sqrt{\frac{16}{9}}=\frac43
\end{aligned}$$

**পদ্ধতি ২ (বিকল্প): সমকোণী ত্রিভুজের সাহায্যে**

$\cos\theta=\dfrac{\text{ভূমি}}{\text{অতিভুজ}}=\dfrac45$, তাই ভূমি $OQ=4$ একক ও অতিভুজ $OP=5$ একক ধরি।

::: fig চিত্র: $OQ=4$, $OP=5$ নিয়ে সমকোণী ত্রিভুজ $POQ$; $PQ=3$
<svg viewBox="0 0 300 220" width="300" class="anim">
<line x1="20" y1="175" x2="275" y2="175" class="axis arrow"/>
<line x1="60" y1="205" x2="60" y2="20" class="axis arrow"/>
<text x="278" y="191" class="lbl" text-anchor="middle">X</text>
<text x="73" y="28" class="lbl" text-anchor="middle">Y</text>
<polygon points="60,175 204,175 204,67" class="fillA s4"/>
<line x1="60" y1="175" x2="240" y2="40" pathLength="1" class="draw s1"/>
<path d="M84 175 A24 24 0 0 0 79.2 160.6" pathLength="1" class="arc draw s1"/>
<text x="95.1" y="168.3" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="204" cy="67" r="3" class="dot s2"/>
<text x="198" y="54" class="lbl s2" text-anchor="middle">P</text>
<line x1="204" y1="67" x2="204" y2="175" pathLength="1" class="aux draw s3"/>
<path d="M194 175 v-10 h10" class="thin s3"/>
<text x="204" y="193" class="lbl s3" text-anchor="middle">Q</text>
<text x="132" y="193" class="num tA s2" text-anchor="middle">4</text>
<text x="212" y="126" class="num tB s4" text-anchor="start">3</text>
<text x="122.4" y="113.2" class="num s2" text-anchor="middle">5</text>
<text x="49" y="191" class="lbl" text-anchor="middle">O</text>
</svg>
:::

$$\begin{aligned}
PQ &= \sqrt{OP^2-OQ^2} \\
&= \sqrt{5^2-4^2}=\sqrt9=3 \text{ একক}
\end{aligned}$$

$$\begin{aligned}
\sin\theta &= \frac{PQ}{OP}=\frac35, & \tan\theta &= \frac{PQ}{OQ}=\frac34, & \cot\theta &= \frac{OQ}{PQ}=\frac43 \\[9pt]
\sec\theta &= \frac{OP}{OQ}=\frac54, & \cosec\theta &= \frac{OP}{PQ}=\frac53
\end{aligned}$$

**উত্তর:** $\sin\theta=\dfrac35,\ \tan\theta=\dfrac34,\ \cot\theta=\dfrac43,\ \sec\theta=\dfrac54,\ \cosec\theta=\dfrac53$
:::
:::

### বর্গমূলের চিহ্ন কীভাবে বাছবে

::: concept একই $\sin\theta$, দুই জায়গায়
$\sin\theta=\dfrac35$ হলে $\cos^2\theta=\dfrac{16}{25}$, অর্থাৎ $\cos\theta=\pm\dfrac45$। দুটি চিহ্নই কেন আসে, ছবিতে দেখো: একক বৃত্তে $y=\dfrac35$ উচ্চতায় দুটি বিন্দু আছে, একটি $y$-অক্ষের ডানে, একটি বাঁয়ে। কোন বিন্দুটি তোমার, তা $\theta$ এর চতুর্ভাগ না জানলে বলা যায় না।
:::

::: fig চিত্র: একক বৃত্তে $\sin\theta=\dfrac35$ এর দুটি অবস্থান $P$ ও $P'$
<svg viewBox="0 0 330 275" width="320" class="anim">
<line x1="30" y1="140" x2="290" y2="140" class="axis arrow"/>
<line x1="160" y1="262" x2="160" y2="18" class="axis arrow"/>
<text x="293" y="156" class="lbl" text-anchor="middle">X</text>
<text x="173" y="26" class="lbl" text-anchor="middle">Y</text>
<circle cx="160" cy="140" r="100" class="thin"/>
<text x="149" y="156" class="lbl" text-anchor="middle">O</text>
<line x1="35" y1="80" x2="285" y2="80" class="aux dash s1"/>
<text x="287" y="74" class="num tA s1" text-anchor="middle">y = 3/5</text>
<line x1="160" y1="140" x2="240" y2="80" pathLength="1" class="hl draw s2"/>
<circle cx="240" cy="80" r="3" class="dot s2"/>
<line x1="240" y1="80" x2="240" y2="140" class="dash s2"/>
<text x="200" y="157" class="num tB s2" text-anchor="middle">4/5</text>
<line x1="160" y1="140" x2="80" y2="80" pathLength="1" class="hl draw s3"/>
<circle cx="80" cy="80" r="3" class="dot s3"/>
<line x1="80" y1="80" x2="80" y2="140" class="dash s3"/>
<text x="120" y="157" class="num tB s3" text-anchor="middle">−4/5</text>
<text x="238" y="68" class="lbl s2" text-anchor="middle">P</text>
<text x="82" y="68" class="lbl s3" text-anchor="middle">P′</text>
<text x="250" y="40" class="bn s2" text-anchor="middle">cos ধনাত্মক</text>
<text x="72" y="40" class="bn s3" text-anchor="middle">cos ঋণাত্মক</text>
</svg>
:::

| $\theta$ এর অবস্থান | $\sin\theta=\pm\sqrt{1-\cos^2\theta}$ | $\cos\theta=\pm\sqrt{1-\sin^2\theta}$ | $\tan\theta=\pm\sqrt{\sec^2\theta-1}$ |
|---|---|---|---|
| ১ম: $0<\theta<\dfrac{\pi}{2}$ | $+$ | $+$ | $+$ |
| ২য়: $\dfrac{\pi}{2}<\theta<\pi$ | $+$ | $-$ | $-$ |
| ৩য়: $\pi<\theta<\dfrac{3\pi}{2}$ | $-$ | $-$ | $+$ |
| ৪র্থ: $\dfrac{3\pi}{2}<\theta<2\pi$ | $-$ | $+$ | $-$ |

::: tip চতুর্ভাগ সরাসরি বলা না থাকলে
প্রশ্নে কখনো কখনো দুটি অনুপাতের চিহ্ন দিয়ে চতুর্ভাগ বোঝানো হয়। যেমন $\tan\theta<0$ (২য় বা ৪র্থ) এবং $\sin\theta>0$ (১ম বা ২য়) হলে দুটিতেই আছে শুধু **২য়** চতুর্ভাগ। কোনো তথ্যই না থাকলে $\pm$ রেখে দুটি মানই লেখো।
:::

::: warn
$\sin^2\theta=\dfrac{9}{25}$ থেকে না ভেবেই $\sin\theta=\dfrac35$ লিখো না। আগে $\pm\dfrac35$ লেখো, তারপর **কারণ উল্লেখ করে** একটি চিহ্ন বাছো। আর ত্রিভুজ পদ্ধতিতে $OP$ একটি দূরত্ব, তাই তা সব সময় ধনাত্মক; ঋণাত্মক হতে পারে কেবল $x$ ও $y$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৭১)
$\theta$ স্থূলকোণ $\left(\dfrac{\pi}{2}<\theta<\pi\right)$ এবং $\tan\theta=-\dfrac12$ হলে অন্য ত্রিকোণমিতিক অনুপাতগুলো সমকোণী ত্রিভুজ এবং ত্রিকোণমিতিক অভেদের সাহায্যে নির্ণয় করো।

::: sol
$\theta$ দ্বিতীয় চতুর্ভাগে। তাই $\sin\theta$ ও $\cosec\theta$ ধনাত্মক, বাকি চারটি ঋণাত্মক।

**পদ্ধতি ১: সমকোণী ত্রিভুজের সাহায্যে**

$\tan\theta=\dfrac{y}{x}=-\dfrac12$। দ্বিতীয় চতুর্ভাগে $x<0$, $y>0$; তাই $x=-2$, $y=1$ ধরি। প্রান্তিক রশ্মির ওপর $P(-2,1)$ বিন্দু নিয়ে $PQ\perp OX'$ আঁকি।

::: fig চিত্র: দ্বিতীয় চতুর্ভাগে $P(-2,1)$ বিন্দু; $OP=\sqrt5$
<svg viewBox="0 0 330 200" width="330" class="anim">
<line x1="20" y1="155" x2="305" y2="155" class="axis arrow"/>
<line x1="215" y1="185" x2="215" y2="20" class="axis arrow"/>
<text x="308" y="171" class="lbl" text-anchor="middle">X</text>
<text x="228" y="28" class="lbl" text-anchor="middle">Y</text>
<polygon points="215,155 75,155 75,85" class="fillA s4"/>
<line x1="215" y1="155" x2="40" y2="67.5" pathLength="1" class="draw s1"/>
<path d="M239 155 A24 24 0 0 0 193.5 144.3" pathLength="1" class="arc draw s1"/>
<text x="223.5" y="124" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="75" cy="85" r="3" class="dot s2"/>
<text x="73" y="72" class="lbl s2" text-anchor="middle">P</text>
<line x1="75" y1="85" x2="75" y2="155" pathLength="1" class="aux draw s3"/>
<path d="M85 155 v-10 h-10" class="thin s3"/>
<text x="75" y="173" class="lbl s3" text-anchor="middle">Q</text>
<text x="145" y="173" class="num tA s2" text-anchor="middle">−2</text>
<text x="67" y="125" class="num tB s4" text-anchor="end">1</text>
<text x="152.2" y="110.7" class="num s2" text-anchor="middle">√5</text>
<text x="226" y="171" class="lbl" text-anchor="middle">O</text>
</svg>
:::

$$r=OP=\sqrt{(-2)^2+1^2}=\sqrt5$$

$$\begin{aligned}
\sin\theta &= \frac{y}{r}=\frac{1}{\sqrt5}, & \cos\theta &= \frac{x}{r}=-\frac{2}{\sqrt5}, & \cot\theta &= \frac{x}{y}=-2 \\[9pt]
\sec\theta &= \frac{r}{x}=-\frac{\sqrt5}{2}, & \cosec\theta &= \frac{r}{y}=\sqrt5
\end{aligned}$$

**পদ্ধতি ২: অভেদের সাহায্যে**

$$\cot\theta=\frac{1}{\tan\theta}=-2$$

$$\begin{aligned}
\sec^2\theta &= 1+\tan^2\theta=1+\frac14=\frac54 \\[9pt]
\therefore \sec\theta &= -\frac{\sqrt5}{2} \qquad [\text{২য় চতুর্ভাগে } \sec\theta<0] \\[9pt]
\cos\theta &= \frac{1}{\sec\theta}=-\frac{2}{\sqrt5} \\[9pt]
\sin\theta &= \tan\theta\cdot\cos\theta=\left(-\frac12\right)\left(-\frac{2}{\sqrt5}\right)=\frac{1}{\sqrt5} \\[9pt]
\cosec\theta &= \frac{1}{\sin\theta}=\sqrt5
\end{aligned}$$

দুই পদ্ধতিতে একই মান পাওয়া গেল।

**উত্তর:** $\sin\theta=\dfrac{1}{\sqrt5},\ \cos\theta=-\dfrac{2}{\sqrt5},\ \cot\theta=-2,\ \sec\theta=-\dfrac{\sqrt5}{2},\ \cosec\theta=\sqrt5$
:::
:::

::: example অতিরিক্ত উদাহরণ: চতুর্থ চতুর্ভাগ
$\sec\theta=\dfrac{13}{5}$ এবং $\dfrac{3\pi}{2}<\theta<2\pi$ হলে $\sin\theta$ ও $\tan\theta$ এর মান নির্ণয় করো।

::: sol
$\cos\theta=\dfrac{1}{\sec\theta}=\dfrac{5}{13}$। চতুর্থ চতুর্ভাগে $\sin\theta$ ও $\tan\theta$ দুটিই ঋণাত্মক।

::: fig চিত্র: চতুর্থ চতুর্ভাগে $P(5,-12)$ বিন্দু; ঘড়ির কাঁটার বিপরীতে ঘুরে $\theta$ কোণ
<svg viewBox="0 0 300 300" width="270" class="anim">
<line x1="30" y1="60" x2="270" y2="60" class="axis arrow"/>
<line x1="95" y1="285" x2="95" y2="15" class="axis arrow"/>
<text x="273" y="76" class="lbl" text-anchor="middle">X</text>
<text x="108" y="23" class="lbl" text-anchor="middle">Y</text>
<polygon points="95,60 167.5,60 167.5,234" class="fillA s4"/>
<line x1="95" y1="60" x2="185.6" y2="277.5" pathLength="1" class="draw s1"/>
<path d="M119 60 A24 24 0 1 0 104.2 82.2" pathLength="1" class="arc draw s1"/>
<text x="68.8" y="38.8" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="167.5" cy="234" r="3" class="dot s2"/>
<text x="152.5" y="239" class="lbl s2" text-anchor="middle">P</text>
<line x1="167.5" y1="234" x2="167.5" y2="60" pathLength="1" class="aux draw s3"/>
<path d="M157.5 60 v10 h10" class="thin s3"/>
<text x="167.5" y="52" class="lbl s3" text-anchor="middle">Q</text>
<text x="131.2" y="52" class="num tA s2" text-anchor="middle">5</text>
<text x="175.5" y="152" class="num tB s4" text-anchor="start">−12</text>
<text x="116.5" y="158.2" class="num s2" text-anchor="middle">13</text>
<text x="85" y="77" class="lbl" text-anchor="middle">O</text>
</svg>
:::

$$\begin{aligned}
\sin\theta &= -\sqrt{1-\cos^2\theta}=-\sqrt{1-\frac{25}{169}} \\[9pt]
&= -\sqrt{\frac{144}{169}}=-\frac{12}{13} \\[9pt]
\tan\theta &= \frac{\sin\theta}{\cos\theta}=-\frac{12}{13}\times\frac{13}{5}=-\frac{12}{5}
\end{aligned}$$

**যাচাই:** $\sec^2\theta-\tan^2\theta=\dfrac{169}{25}-\dfrac{144}{25}=\dfrac{25}{25}=1$, মিলেছে।

**উত্তর:** $\sin\theta=-\dfrac{12}{13},\ \tan\theta=-\dfrac{12}{5}$
:::
:::

::: tip পরিচিত ত্রয়ী মনে রাখো
$(3,4,5)$, $(5,12,13)$, $(8,15,17)$, $(7,24,25)$ — সমকোণী ত্রিভুজের এই বাহুগুলো চিনলে বর্গমূল না কষেই তৃতীয় বাহু বলতে পারবে। তবে পরীক্ষার খাতায় পিথাগোরাসের ধাপটি লিখে দেবে।
:::

### দুটি কোণের অনুপাত একসাথে

রাশিতে দুটি কোণ থাকলে প্রতিটির জন্য আলাদা ত্রিভুজ ভাবো। আগে রাশিতে যা যা দরকার (এখানে $\tan A$ ও $\tan B$) সেগুলো বের করো, শেষে একবারে বসাও।

::: example উদাহরণ ১২
$\cos A=\dfrac45$, $\sin B=\dfrac{12}{13}$ এবং $A$ ও $B$ উভয়ই সূক্ষ্মকোণ হলে $\dfrac{\tan B-\tan A}{1+\tan B\cdot\tan A}$ এর মান নির্ণয় করো।

::: sol
::: fig চিত্র: $A$ কোণের $3$-$4$-$5$ ত্রিভুজ এবং $B$ কোণের $5$-$12$-$13$ ত্রিভুজ
<svg viewBox="0 0 450 275" width="450" class="anim">
<line x1="15" y1="240" x2="215" y2="240" class="axis arrow"/>
<line x1="40" y1="265" x2="40" y2="30" class="axis arrow"/>
<text x="218" y="256" class="lbl" text-anchor="middle">X</text>
<text x="53" y="38" class="lbl" text-anchor="middle">Y</text>
<polygon points="40,240 184,240 184,132" class="fillA s4"/>
<line x1="40" y1="240" x2="220" y2="105" pathLength="1" class="draw s1"/>
<path d="M64 240 A24 24 0 0 0 59.2 225.6" pathLength="1" class="arc draw s1"/>
<text x="75.1" y="233.3" class="lbl s1" text-anchor="middle">A</text>
<circle cx="184" cy="132" r="3" class="dot s2"/>
<text x="178" y="119" class="lbl s2" text-anchor="middle">P</text>
<line x1="184" y1="132" x2="184" y2="240" pathLength="1" class="aux draw s3"/>
<path d="M174 240 v-10 h10" class="thin s3"/>
<text x="184" y="258" class="lbl s3" text-anchor="middle">Q</text>
<text x="112" y="258" class="num tA s2" text-anchor="middle">4</text>
<text x="192" y="191" class="num tB s4" text-anchor="start">3</text>
<text x="102.4" y="178.2" class="num s2" text-anchor="middle">5</text>
<text x="29" y="256" class="lbl" text-anchor="middle">O</text>
<line x1="265" y1="240" x2="430" y2="240" class="axis arrow"/>
<line x1="290" y1="265" x2="290" y2="30" class="axis arrow"/>
<text x="433" y="256" class="lbl" text-anchor="middle">X</text>
<text x="303" y="38" class="lbl" text-anchor="middle">Y</text>
<polygon points="290,240 362.5,240 362.5,66" class="fillA s8"/>
<line x1="290" y1="240" x2="380.6" y2="22.5" pathLength="1" class="draw s5"/>
<path d="M314 240 A24 24 0 0 0 299.2 217.8" pathLength="1" class="arc draw s5"/>
<text x="320.8" y="224.5" class="lbl s5" text-anchor="middle">B</text>
<circle cx="362.5" cy="66" r="3" class="dot s6"/>
<text x="356.5" y="53" class="lbl s6" text-anchor="middle">P</text>
<line x1="362.5" y1="66" x2="362.5" y2="240" pathLength="1" class="aux draw s7"/>
<path d="M352.5 240 v-10 h10" class="thin s7"/>
<text x="362.5" y="258" class="lbl s7" text-anchor="middle">Q</text>
<text x="326.2" y="258" class="num tA s6" text-anchor="middle">5</text>
<text x="370.5" y="158" class="num tB s8" text-anchor="start">12</text>
<text x="311.5" y="151.8" class="num s6" text-anchor="middle">13</text>
<text x="279" y="256" class="lbl" text-anchor="middle">O</text>
</svg>
:::

$A$ ও $B$ সূক্ষ্মকোণ, তাই সব অনুপাত ধনাত্মক।

**$\tan A$ নির্ণয়:**
$$\begin{aligned}
\sin A &= \sqrt{1-\cos^2A}=\sqrt{1-\frac{16}{25}}=\sqrt{\frac{9}{25}}=\frac35 \\[9pt]
\tan A &= \frac{\sin A}{\cos A}=\frac35\times\frac54=\frac34
\end{aligned}$$

**$\tan B$ নির্ণয়:**
$$\begin{aligned}
\cos B &= \sqrt{1-\sin^2B}=\sqrt{1-\frac{144}{169}}=\sqrt{\frac{25}{169}}=\frac{5}{13} \\[9pt]
\tan B &= \frac{\sin B}{\cos B}=\frac{12}{13}\times\frac{13}{5}=\frac{12}{5}
\end{aligned}$$

**মান বসিয়ে:**
$$\begin{aligned}
\frac{\tan B-\tan A}{1+\tan B\cdot\tan A} &= \frac{\dfrac{12}{5}-\dfrac34}{1+\dfrac{12}{5}\cdot\dfrac34} \\[9pt]
&= \frac{\dfrac{48-15}{20}}{\dfrac{20+36}{20}} \\[9pt]
&= \frac{33}{20}\times\frac{20}{56}=\frac{33}{56}
\end{aligned}$$

**উত্তর:** $\dfrac{33}{56}$
:::
:::

::: tip জটিল ভগ্নাংশ দ্রুত সরল করা
লব ও হর দুটিকেই ভেতরের হরগুলোর লসাগু দিয়ে গুণ করো। ওপরের রাশিতে $20$ দিয়ে গুণ করলে লব $48-15=33$, হর $20+36=56$, এক লাইনেই উত্তর।
:::
