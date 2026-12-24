### পুরো সমীকরণ সমাধানের পদ্ধতি

সমীকরণে $\sin\theta$ ও $\cos\theta$ দুটি আলাদা অনুপাত থাকলে সেটি যেন দুই অজানার একটি সমীকরণ। অভেদ ব্যবহার করে একটিকে সরিয়ে ফেলো; বাকি থাকবে চেনা বীজগণিত।

::: steps ত্রিকোণমিতিক সমীকরণ সমাধানের পাঁচ ধাপ
1. **এক অনুপাতে আনো:** $\sin^2\theta=1-\cos^2\theta$, $\sec^2\theta=1+\tan^2\theta$ ইত্যাদি অভেদ বসাও, অথবা সরাসরি উৎপাদকে ভাঙো।
2. **বীজগণিত করো:** অনুপাতটিকে $x$ এর মতো ভেবে সমীকরণ সমাধান করো।
3. **অসম্ভব মান বাদ দাও:** যেমন $\cos\theta=2$ হতে পারে না।
4. **কোণ পড়ো:** সূক্ষ্মকোণ ও চতুর্ভাগ থেকে ব্যবধির সব কোণ লেখো।
5. **যাচাই করো:** মূল সমীকরণে বসিয়ে দেখো, যে মান সিদ্ধ করে না তা বাদ দাও।
:::

::: cards কোন চেহারায় কোন কৌশল
- **বর্গ ও একঘাত মিশ্রিত**
  $\sin^2\theta-\cos^2\theta=\cos\theta$ — একঘাত পদটি যে অনুপাতের, সব সেই অনুপাতে আনো।
- **$\sin\theta$ ও $\cos\theta$ এর যোগফল**
  $\sin\theta+\cos\theta=\sqrt2$ — একটিকে ডানে নিয়ে বর্গ করো, শেষে যাচাই আবশ্যক।
- **গুণফল পদ আছে**
  $\sin\theta\cos\theta$ থাকলে সব এক পাশে এনে জোড়ায় জোড়ায় উৎপাদক খোঁজো।
- **$\cot\theta$, $\cosec\theta$ আছে**
  $\sin\theta$ ও $\cos\theta$ তে ভাঙো; মনে রেখো $\sin\theta\neq0$।
:::

::: example উদাহরণ ২৭
সমাধান করো: $\sin\theta+\cos\theta=\sqrt2$, যেখানে $0<\theta<\dfrac{\pi}{2}$।

::: sol
$\cos\theta$ কে ডানে নিয়ে উভয়পক্ষ বর্গ করলে $\sin^2\theta$ আসবে, যা $\cos\theta$ তে বদলানো যায়।

$$\begin{aligned}
&\sin\theta=\sqrt2-\cos\theta\\
\text{বা, }&\sin^2\theta=2-2\sqrt2\cos\theta+\cos^2\theta \quad\text{[বর্গ করে]}\\
\text{বা, }&1-\cos^2\theta=2-2\sqrt2\cos\theta+\cos^2\theta\\
\text{বা, }&2\cos^2\theta-2\sqrt2\cos\theta+1=0\\
\text{বা, }&(\sqrt2\cos\theta)^2-2\cdot\sqrt2\cos\theta\cdot1+1^2=0\\
\text{বা, }&(\sqrt2\cos\theta-1)^2=0\\[6pt]
\text{বা, }&\cos\theta=\frac{1}{\sqrt2}=\cos\frac{\pi}{4}
\end{aligned}$$

$0<\theta<\dfrac{\pi}{2}$ মানে $\theta$ প্রথম চতুর্ভাগে, তাই একটিই মান: $\theta=\dfrac{\pi}{4}$।

**যাচাই** (বর্গ করা হয়েছে, তাই জরুরি)**:** $\sin\dfrac{\pi}{4}+\cos\dfrac{\pi}{4}=\dfrac{1}{\sqrt2}+\dfrac{1}{\sqrt2}=\dfrac{2}{\sqrt2}=\sqrt2$, মিলেছে।

**উত্তর:** $\theta=\dfrac{\pi}{4}$
:::
:::

::: fig চিত্র: $y=\sin\theta+\cos\theta$ লেখটি $y=\sqrt2$ রেখাকে কেবল $\theta=\dfrac{\pi}{4}$ তে ছোঁয়
<svg viewBox="0 0 420 220" width="390" class="anim">
<line x1="205.3" y1="190.0" x2="205.3" y2="38.0" class="grid"/>
<line x1="350.6" y1="190.0" x2="350.6" y2="38.0" class="grid"/>
<line x1="60.0" y1="95.0" x2="350.6" y2="95.0" class="grid"/>
<line x1="60.0" y1="190.0" x2="368.6" y2="190.0" class="axis arrow"/>
<line x1="60.0" y1="190.0" x2="60.0" y2="24.0" class="axis arrow"/>
<text x="377.6" y="194.0" class="lbl" text-anchor="middle">θ</text>
<text x="72.0" y="32.0" class="lbl" text-anchor="middle">y</text>
<text x="53.0" y="99.0" class="num small" text-anchor="end">1</text>
<text x="53.0" y="194.0" class="num small" text-anchor="end">0</text>
<text x="205.3" y="207.0" class="num small" text-anchor="middle">π/4</text>
<text x="350.6" y="207.0" class="num small" text-anchor="middle">π/2</text>
<polyline points="60.0,95.0 63.2,93.4 66.5,91.7 69.7,90.2 72.9,88.6 76.1,87.1 79.4,85.6 82.6,84.1 85.8,82.7 89.1,81.3 92.3,79.9 95.5,78.6 98.7,77.3 102.0,76.1 105.2,74.8 108.4,73.6 111.7,72.5 114.9,71.4 118.1,70.3 121.3,69.2 124.6,68.2 127.8,67.3 131.0,66.3 134.3,65.4 137.5,64.6 140.7,63.8 144.0,63.0 147.2,62.2 150.4,61.5 153.6,60.9 156.9,60.2 160.1,59.6 163.3,59.1 166.6,58.6 169.8,58.1 173.0,57.7 176.2,57.3 179.5,57.0 182.7,56.7 185.9,56.4 189.2,56.2 192.4,56.0 195.6,55.8 198.8,55.7 202.1,55.7 205.3,55.6 208.5,55.7 211.8,55.7 215.0,55.8 218.2,56.0 221.4,56.2 224.7,56.4 227.9,56.7 231.1,57.0 234.4,57.3 237.6,57.7 240.8,58.1 244.0,58.6 247.3,59.1 250.5,59.6 253.7,60.2 257.0,60.9 260.2,61.5 263.4,62.2 266.6,63.0 269.9,63.8 273.1,64.6 276.3,65.4 279.6,66.3 282.8,67.3 286.0,68.2 289.2,69.2 292.5,70.3 295.7,71.4 298.9,72.5 302.2,73.6 305.4,74.8 308.6,76.1 311.9,77.3 315.1,78.6 318.3,79.9 321.5,81.3 324.8,82.7 328.0,84.1 331.2,85.6 334.5,87.1 337.7,88.6 340.9,90.2 344.1,91.7 347.4,93.4 350.6,95.0" pathLength="1" class="sA thick draw s1"/>
<line x1="60.0" y1="55.6" x2="350.6" y2="55.6" pathLength="1" class="hl draw s2"/>
<text x="356.6" y="59.6" class="num tB s2" text-anchor="start">y = √2</text>
<text x="344.6" y="117.0" class="num tA s1" text-anchor="end">y = sin θ + cos θ</text>
<line x1="205.3" y1="55.6" x2="205.3" y2="190.0" class="dash s3"/>
<circle cx="205.3" cy="55.6" r="3.5" class="dot s3"/>
</svg>
:::

লেখচিত্রটি দেখাচ্ছে সমাধান কেন একটিই: $\sin\theta+\cos\theta$ এর সবচেয়ে বড়ো মানই $\sqrt2$, আর রেখাটি লেখের ঠিক চূড়া ছুঁয়ে যায়। বীজগণিতে এই ছোঁয়াটাই পূর্ণবর্গ হয়ে ধরা দিয়েছে।

::: warn বর্গ করলে বাড়তি মূল ঢুকতে পারে
$x=2$ এর উভয়পক্ষ বর্গ করলে $x^2=4$, যার মূল $2$ ও $-2$। $-2$ কিন্তু আসল সমীকরণের মূল নয়; একে বলে **অবান্তর মূল**। ত্রিকোণমিতিক সমীকরণেও একই ঘটনা ঘটে। তাই কোথাও বর্গ করলে প্রতিটি কোণ **মূল** সমীকরণে বসিয়ে যাচাই করো, বর্গ করার পরের সমীকরণে নয়।
:::

::: example উদাহরণ ২৮
$0<\theta<2\pi$ ব্যবধিতে সমাধান করো: $\sin^2\theta-\cos^2\theta=\cos\theta$

::: sol
ডানে একঘাত $\cos\theta$ আছে, তাই $\sin^2\theta=1-\cos^2\theta$ বসিয়ে সব $\cos\theta$ তে আনি।

$$\begin{aligned}
&1-\cos^2\theta-\cos^2\theta=\cos\theta\\
\text{বা, }&1-2\cos^2\theta-\cos\theta=0\\
\text{বা, }&2\cos^2\theta+\cos\theta-1=0 \quad\text{[}{-1}\text{ দ্বারা গুণ করে]}\\
\text{বা, }&2\cos^2\theta+2\cos\theta-\cos\theta-1=0\\
\text{বা, }&2\cos\theta(\cos\theta+1)-1(\cos\theta+1)=0\\
\text{বা, }&(\cos\theta+1)(2\cos\theta-1)=0
\end{aligned}$$

$\therefore\ \cos\theta=-1$ অথবা $\cos\theta=\dfrac12$

- $\cos\theta=-1=\cos\pi$ হলে $\theta=\pi$।

- $\cos\theta=\dfrac12$ হলে $\alpha=\dfrac{\pi}{3}$; $\cos$ ধনাত্মক প্রথম ও চতুর্থ চতুর্ভাগে, তাই $\theta=\dfrac{\pi}{3}$ অথবা $\theta=2\pi-\dfrac{\pi}{3}=\dfrac{5\pi}{3}$।

**যাচাই:** $\theta=\dfrac{\pi}{3}$ ও $\dfrac{5\pi}{3}$ উভয়ের জন্য বামপক্ষ $=\dfrac34-\dfrac14=\dfrac12$, ডানপক্ষ $=\dfrac12$। $\theta=\pi$ হলে বামপক্ষ $=0-1=-1$, ডানপক্ষ $=-1$।

**উত্তর:** $\theta=\dfrac{\pi}{3},\ \pi,\ \dfrac{5\pi}{3}$
:::
:::

::: fig চিত্র: $y=\cos\theta$ লেখটি $y=\dfrac12$ রেখাকে দুই বিন্দুতে ছেদ করে এবং $y=-1$ রেখাকে এক বিন্দুতে ছোঁয়
<svg viewBox="0 0 480 200" width="440" class="anim">
<line x1="114.9" y1="185.5" x2="114.9" y2="24.5" class="grid"/>
<line x1="244.8" y1="185.5" x2="244.8" y2="24.5" class="grid"/>
<line x1="374.6" y1="185.5" x2="374.6" y2="24.5" class="grid"/>
<line x1="439.6" y1="185.5" x2="439.6" y2="24.5" class="grid"/>
<line x1="50.0" y1="35.0" x2="439.6" y2="35.0" class="grid"/>
<line x1="50.0" y1="70.0" x2="439.6" y2="70.0" class="grid"/>
<line x1="50.0" y1="175.0" x2="439.6" y2="175.0" class="grid"/>
<line x1="50.0" y1="105.0" x2="457.6" y2="105.0" class="axis arrow"/>
<line x1="50.0" y1="185.5" x2="50.0" y2="10.5" class="axis arrow"/>
<text x="466.6" y="109.0" class="lbl" text-anchor="middle">θ</text>
<text x="62.0" y="18.5" class="lbl" text-anchor="middle">y</text>
<text x="43.0" y="39.0" class="num small" text-anchor="end">1</text>
<text x="43.0" y="74.0" class="num small" text-anchor="end">½</text>
<text x="43.0" y="179.0" class="num small" text-anchor="end">−1</text>
<text x="43.0" y="109.0" class="num small" text-anchor="end">0</text>
<polyline points="50.0,35.0 54.3,35.2 58.7,35.7 63.0,36.5 67.3,37.7 71.6,39.2 76.0,41.1 80.3,43.2 84.6,45.6 89.0,48.4 93.3,51.4 97.6,54.6 101.9,58.2 106.3,61.9 110.6,65.9 114.9,70.0 119.3,74.3 123.6,78.8 127.9,83.4 132.2,88.1 136.6,92.8 140.9,97.7 145.2,102.6 149.6,107.4 153.9,112.3 158.2,117.2 162.5,121.9 166.9,126.6 171.2,131.2 175.5,135.7 179.9,140.0 184.2,144.1 188.5,148.1 192.8,151.8 197.2,155.4 201.5,158.6 205.8,161.6 210.2,164.4 214.5,166.8 218.8,168.9 223.1,170.8 227.5,172.3 231.8,173.5 236.1,174.3 240.5,174.8 244.8,175.0 249.1,174.8 253.4,174.3 257.8,173.5 262.1,172.3 266.4,170.8 270.7,168.9 275.1,166.8 279.4,164.4 283.7,161.6 288.1,158.6 292.4,155.4 296.7,151.8 301.0,148.1 305.4,144.1 309.7,140.0 314.0,135.7 318.4,131.2 322.7,126.6 327.0,121.9 331.3,117.2 335.7,112.3 340.0,107.4 344.3,102.6 348.7,97.7 353.0,92.8 357.3,88.1 361.6,83.4 366.0,78.8 370.3,74.3 374.6,70.0 379.0,65.9 383.3,61.9 387.6,58.2 391.9,54.6 396.3,51.4 400.6,48.4 404.9,45.6 409.3,43.2 413.6,41.1 417.9,39.2 422.2,37.7 426.6,36.5 430.9,35.7 435.2,35.2 439.6,35.0" pathLength="1" class="sA thick draw s1"/>
<text x="136.9" y="48.0" class="num tA s1" text-anchor="start">y = cos θ</text>
<line x1="50.0" y1="70.0" x2="439.6" y2="70.0" pathLength="1" class="hl draw s2"/>
<text x="244.8" y="64.0" class="num tB s2" text-anchor="middle">y = ½</text>
<line x1="50.0" y1="175.0" x2="439.6" y2="175.0" pathLength="1" class="sC draw s4"/>
<text x="435.6" y="169.0" class="num tC s4" text-anchor="end">y = −1</text>
<line x1="114.9" y1="70.0" x2="114.9" y2="105.0" class="dash s3"/>
<circle cx="114.9" cy="70.0" r="3.5" class="dot s3"/>
<text x="114.9" y="121.0" class="num b s3" text-anchor="middle">π/3</text>
<line x1="374.6" y1="70.0" x2="374.6" y2="105.0" class="dash s3"/>
<circle cx="374.6" cy="70.0" r="3.5" class="dot s3"/>
<text x="374.6" y="121.0" class="num b s3" text-anchor="middle">5π/3</text>
<line x1="244.8" y1="175.0" x2="244.8" y2="105.0" class="dash s5"/>
<circle cx="244.8" cy="175.0" r="3.5" class="dot s5"/>
<text x="244.8" y="98.0" class="num b s5" text-anchor="middle">π</text>
<text x="435.6" y="121.0" class="num small" text-anchor="middle">2π</text>
</svg>
:::

::: tip $x$ ধরে নাও
$2\cos^2\theta+\cos\theta-1=0$ দেখে ঘাবড়ে গেলে খসড়ায় $x=\cos\theta$ বসাও: $2x^2+x-1=0$, অর্থাৎ $(x+1)(2x-1)=0$। এ তো চেনা দ্বিঘাত সমীকরণ। শেষে $x$ এর জায়গায় $\cos\theta$ ফেরাতে ভুলো না।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৮৮)
সমাধান করো: $2\left(\sin\theta\cos\theta+\sqrt3\right)=\sqrt3\cos\theta+4\sin\theta$, যেখানে $0<\theta<2\pi$।

::: sol
গুণফল পদ $\sin\theta\cos\theta$ আছে, তাই সব পদ বামে এনে জোড়ায় জোড়ায় উৎপাদক করি।

$$\begin{aligned}
&2\sin\theta\cos\theta+2\sqrt3=\sqrt3\cos\theta+4\sin\theta\\
\text{বা, }&2\sin\theta\cos\theta-\sqrt3\cos\theta-4\sin\theta+2\sqrt3=0\\
\text{বা, }&\cos\theta(2\sin\theta-\sqrt3)-2(2\sin\theta-\sqrt3)=0\\
\text{বা, }&(2\sin\theta-\sqrt3)(\cos\theta-2)=0
\end{aligned}$$

$\therefore\ 2\sin\theta-\sqrt3=0$ অথবা $\cos\theta-2=0$

**দ্বিতীয়টি অসম্ভব:** $\cos\theta=2$ হতে পারে না, কারণ $-1\le\cos\theta\le1$।

**প্রথমটি থেকে:** $\sin\theta=\dfrac{\sqrt3}{2}$, তাই $\alpha=\dfrac{\pi}{3}$। $\sin$ ধনাত্মক প্রথম ও দ্বিতীয় চতুর্ভাগে, তাই

$$\theta=\frac{\pi}{3}\quad\text{অথবা}\quad\theta=\pi-\frac{\pi}{3}=\frac{2\pi}{3}$$

::: fig চিত্র: $\sin\theta=\dfrac{\sqrt3}{2}$; একক বৃত্তে একই উচ্চতায় দুটি বিন্দু
<svg viewBox="0 0 380 275" width="340" class="anim">
<line x1="35.0" y1="140.0" x2="295.0" y2="140.0" class="axis arrow"/>
<line x1="165.0" y1="260.0" x2="165.0" y2="20.0" class="axis arrow"/>
<text x="306.0" y="145.0" class="lbl" text-anchor="middle">X</text>
<text x="178.0" y="28.0" class="lbl" text-anchor="middle">Y</text>
<circle cx="165" cy="140" r="100" class="thin"/>
<line x1="40.0" y1="53.4" x2="290.0" y2="53.4" class="hl dash s1"/>
<text x="294.0" y="57.4" class="num tB s1" text-anchor="start">y = √3/2</text>
<line x1="165.0" y1="140.0" x2="215.0" y2="53.4" pathLength="1" class="sA draw s2"/>
<circle cx="215.0" cy="53.4" r="3.5" class="dot s2"/>
<path d="M 189.0 140.0 A 24 24 0 0 0 177.0 119.2" pathLength="1" class="draw sA s3"/>
<line x1="165.0" y1="140.0" x2="115.0" y2="53.4" pathLength="1" class="sC draw s4"/>
<circle cx="115.0" cy="53.4" r="3.5" class="dot s4"/>
<path d="M 203.0 140.0 A 38 38 0 0 0 146.0 107.1" pathLength="1" class="draw sC s5"/>
<text x="221.0" y="44.4" class="num b tA s3" text-anchor="start">π/3</text>
<text x="109.0" y="44.4" class="num b tC s5" text-anchor="end">2π/3</text>
<text x="113.0" y="126.0" class="num small s5" text-anchor="middle">π/3</text>
<path d="M 149.0 112.3 A 32 32 0 0 0 133.0 140.0" pathLength="1" class="arc draw s5"/>
<text x="274.0" y="155.0" class="num small" text-anchor="middle">1</text>
</svg>
:::

**যাচাই:** $\theta=\dfrac{\pi}{3}$ হলে

$$\begin{aligned}
\text{বামপক্ষ}&=2\left(\frac{\sqrt3}{2}\cdot\frac12+\sqrt3\right)=\frac{\sqrt3}{2}+2\sqrt3=\frac{5\sqrt3}{2}\\[9pt]
\text{ডানপক্ষ}&=\sqrt3\cdot\frac12+4\cdot\frac{\sqrt3}{2}=\frac{\sqrt3}{2}+2\sqrt3=\frac{5\sqrt3}{2}
\end{aligned}$$

$\theta=\dfrac{2\pi}{3}$ হলে

$$\begin{aligned}
\text{বামপক্ষ}&=2\left(-\frac{\sqrt3}{4}+\sqrt3\right)=-\frac{\sqrt3}{2}+2\sqrt3=\frac{3\sqrt3}{2}\\[9pt]
\text{ডানপক্ষ}&=-\frac{\sqrt3}{2}+2\sqrt3=\frac{3\sqrt3}{2}
\end{aligned}$$

**উত্তর:** $\theta=\dfrac{\pi}{3},\ \dfrac{2\pi}{3}$
:::
:::

### ভাগ করে মূল হারিয়ো না

::: example অতিরিক্ত উদাহরণ: উভয়পক্ষে একই উৎপাদক
সমাধান করো: $\sqrt2\sin\theta\cos\theta=\cos\theta$, যেখানে $0<\theta<2\pi$।

::: sol
উভয়পক্ষকে $\cos\theta$ দিয়ে ভাগ না করে এক পাশে এনে উৎপাদক করি।

$$\begin{aligned}
&\sqrt2\sin\theta\cos\theta-\cos\theta=0\\
\text{বা, }&\cos\theta(\sqrt2\sin\theta-1)=0
\end{aligned}$$

- $\cos\theta=0$ হলে $\theta=\dfrac{\pi}{2},\ \dfrac{3\pi}{2}$।

- $\sin\theta=\dfrac{1}{\sqrt2}$ হলে $\alpha=\dfrac{\pi}{4}$, তাই $\theta=\dfrac{\pi}{4},\ \pi-\dfrac{\pi}{4}=\dfrac{3\pi}{4}$।

**উত্তর:** $\theta=\dfrac{\pi}{4},\ \dfrac{\pi}{2},\ \dfrac{3\pi}{4},\ \dfrac{3\pi}{2}$
:::
:::

::: warn
ওপরের সমীকরণে শুরুতেই $\cos\theta$ দিয়ে ভাগ করলে থাকত শুধু $\sqrt2\sin\theta=1$, আর $\dfrac{\pi}{2}$ ও $\dfrac{3\pi}{2}$ হারিয়ে যেত। যে রাশি শূন্য হতে পারে, তা দিয়ে ভাগ কোরো না; উৎপাদক হিসেবে বের করে আনো।
:::

::: example অতিরিক্ত উদাহরণ: ব্যবধির কারণে মান বাদ
সমাধান করো: $\tan^2\theta=3\sec\theta-3$, যেখানে $0<\theta<2\pi$।

::: sol
একঘাত পদ $\sec\theta$ এর, তাই $\tan^2\theta=\sec^2\theta-1$ বসাই।

$$\begin{aligned}
&\sec^2\theta-1=3\sec\theta-3\\
\text{বা, }&\sec^2\theta-3\sec\theta+2=0\\
\text{বা, }&(\sec\theta-1)(\sec\theta-2)=0
\end{aligned}$$

- $\sec\theta=1$ হলে $\cos\theta=1$, অর্থাৎ $\theta=0$ বা $2\pi$। ব্যবধি $0<\theta<2\pi$ তে প্রান্ত দুটি নেই, তাই বাদ।

- $\sec\theta=2$ হলে $\cos\theta=\dfrac12$, তাই $\theta=\dfrac{\pi}{3}$ অথবা $2\pi-\dfrac{\pi}{3}=\dfrac{5\pi}{3}$।

**যাচাই:** দুটি কোণেই $\tan^2\theta=3$ এবং $3\sec\theta-3=6-3=3$।

**উত্তর:** $\theta=\dfrac{\pi}{3},\ \dfrac{5\pi}{3}$
:::
:::
