## ১.৮ এক-এক ফাংশন ও সার্বিক ফাংশন

আগের অনুচ্ছেদে দেখেছ, বিপরীত ফাংশন পেতে হলে ফাংশনটিকে **এক-এক** ও **সার্বিক** হতে হয়। এবার শব্দ দুটির অর্থ, পরীক্ষা করার নিয়ম এবং $f^{-1}$ বের করার পুরো পদ্ধতি শিখবে।

### এক-এক ফাংশন (One-One Function)

::: concept প্রত্যেকের আলাদা রোল নম্বর
একটি শ্রেণিতে প্রত্যেক শিক্ষার্থীর একটি করে রোল নম্বর আছে, এবং দুজনের রোল কখনো এক হয় না। তাই "শিক্ষার্থী $\to$ রোল" ফাংশনটি *এক-এক*: রোল জানলেই নিশ্চিতভাবে বলা যায় কোন শিক্ষার্থী।

কিন্তু "শিক্ষার্থী $\to$ জন্মমাস" ফাংশনে দুজনের জন্মমাস একই হতে পারে। তখন শুধু মাস শুনে মানুষটিকে চেনা যায় না — এটি এক-এক নয়।
:::

::: fig চিত্র: বাঁয়ে ভিন্ন সদস্যের ভিন্ন প্রতিবিম্ব (এক-এক); ডানে $1$ ও $2$ এর একই প্রতিবিম্ব (এক-এক নয়)
<svg viewBox="0 0 440 185" width="430" class="anim">
<ellipse cx="48" cy="90" rx="26" ry="51" class="fillA sA s1"/>
<ellipse cx="172" cy="90" rx="26" ry="51" class="fillC sC s1"/>
<text x="48" y="31" class="lbl s1" text-anchor="middle">A</text>
<text x="172" y="31" class="lbl s1" text-anchor="middle">B</text>
<text x="110" y="31" class="lbl s1" text-anchor="middle">f</text>
<text x="48" y="69" class="num s1" text-anchor="middle">1</text>
<text x="48" y="95" class="num s1" text-anchor="middle">2</text>
<text x="48" y="121" class="num s1" text-anchor="middle">3</text>
<text x="172" y="69" class="num s1" text-anchor="middle">3</text>
<text x="172" y="95" class="num s1" text-anchor="middle">4</text>
<text x="172" y="121" class="num s1" text-anchor="middle">7</text>
<line x1="61" y1="64" x2="157" y2="64" class="arrow aux s2"/>
<line x1="61" y1="90" x2="157" y2="90" class="arrow aux s3"/>
<line x1="61" y1="116" x2="157" y2="116" class="arrow aux s4"/>
<text x="110" y="163" class="bn tC b s5" text-anchor="middle">এক-এক</text>
<ellipse cx="268" cy="90" rx="26" ry="51" class="fillA sA s6"/>
<ellipse cx="392" cy="90" rx="26" ry="51" class="fillC sC s6"/>
<text x="268" y="31" class="lbl s6" text-anchor="middle">A</text>
<text x="392" y="31" class="lbl s6" text-anchor="middle">B</text>
<text x="330" y="31" class="lbl s6" text-anchor="middle">f</text>
<text x="268" y="69" class="num s6" text-anchor="middle">1</text>
<text x="268" y="95" class="num s6" text-anchor="middle">2</text>
<text x="268" y="121" class="num s6" text-anchor="middle">3</text>
<text x="392" y="82" class="num s6" text-anchor="middle">3</text>
<text x="392" y="108" class="num s6" text-anchor="middle">4</text>
<line x1="281" y1="64" x2="377" y2="77" class="arrow hl s7"/>
<line x1="281" y1="90" x2="377" y2="77" class="arrow hl s8"/>
<line x1="281" y1="116" x2="377" y2="103" class="arrow aux s9"/>
<text x="330" y="163" class="bn tB b s10" text-anchor="middle">এক-এক নয়</text>
</svg>
:::

::: formula সংজ্ঞা ১০: এক-এক ফাংশন (one-one function)
কোনো ফাংশন $f$ এর ডোমেনের ভিন্ন ভিন্ন সদস্যের প্রতিবিম্ব সর্বদা ভিন্ন হলে $f$ কে এক-এক ফাংশন বলে। অর্থাৎ $x_1, x_2\in$ ডোম $f$ এর জন্য

$$x_1\neq x_2 \ \Rightarrow\ f(x_1)\neq f(x_2)$$

**যাচাইয়ের রূপ:** $f:A\to B$ এক-এক হবে যদি ও কেবল যদি সকল $x_1,x_2\in A$ এর জন্য

$$f(x_1)=f(x_2)\ \Rightarrow\ x_1=x_2$$
:::

**দুটি রূপ একই কথা কেন?** প্রথম রূপ বলে "ইনপুট আলাদা হলে আউটপুটও আলাদা"। তাহলে আউটপুট দুটি যদি সমান হয়, ইনপুট দুটি আলাদা হওয়ার আর উপায় নেই, অর্থাৎ $x_1=x_2$। দ্বিতীয় রূপে সমীকরণ (=) নিয়ে কাজ করা যায় বলে প্রমাণে এটিই সুবিধাজনক।

::: cards কীভাবে লিখবে: এক-এক, না কি এক-এক নয়?
- **এক-এক প্রমাণ করতে**
  $f(a)=f(b)$ ধরে শুরু করো, সরল করে $a=b$ তে পৌঁছাও। $a,b$ হবে ডোমেনের *যেকোনো* সদস্য।
- **এক-এক নয় দেখাতে**
  এমন *একটি* জোড়া দাও যেখানে $a\neq b$ কিন্তু $f(a)=f(b)$। একটি বিপরীত উদাহরণই যথেষ্ট।
- **ছবি দেখে বুঝতে**
  তীরচিত্রে কোনো উপাদানে দুটি তীর ঢুকলে এক-এক নয়। লেখচিত্রে কোনো অনুভূমিক রেখা একাধিক বিন্দুতে ছেদ করলে এক-এক নয়।
:::

::: example উদাহরণ ৩০
$f(x)=3x+5,\ x\in\mathbb{R}$ ফাংশনটি কি এক-এক?

::: sol
ধরি, $a,b\in\mathbb{R}$ এবং $f(a)=f(b)$। তাহলে

$$\begin{aligned}
3a+5 &= 3b+5 \\
3a &= 3b &&[\text{উভয়পক্ষ থেকে } 5 \text{ বিয়োগ করে}] \\
a &= b &&[\text{উভয়পক্ষকে } 3 \text{ দ্বারা ভাগ করে}]
\end{aligned}$$

$f(a)=f(b)$ হলে $a=b$ হতেই হয়।

**উত্তর:** হ্যাঁ, $f$ এক-এক ফাংশন।
:::
:::

::: example উদাহরণ ৩১
দেখাও যে, $F:\mathbb{R}\to\mathbb{R},\ F(x)=x^2$ ফাংশনটি এক-এক নয়।

::: sol
$x_1=-1$ ও $x_2=1$ নিই। দুটিই ডোম $F=\mathbb{R}$ এর সদস্য এবং $x_1\neq x_2$। কিন্তু

$$F(x_1)=(-1)^2=1,\qquad F(x_2)=(1)^2=1$$

অর্থাৎ $x_1\neq x_2$ হওয়া সত্ত্বেও $F(x_1)=F(x_2)$।

$\therefore F$ এক-এক নয়। **(দেখানো হলো)**
:::
:::

::: fig চিত্র: অনুভূমিক রেখার পরীক্ষা — বাঁয়ে $y=3x+5$ কে রেখাটি একটিমাত্র বিন্দুতে, ডানে $y=x^2$ কে দুটি বিন্দুতে ছেদ করে
<svg viewBox="0 0 470 250" width="460" class="anim">
<line x1="17.6" y1="205" x2="202.4" y2="205" class="axis arrow s1"/>
<line x1="110" y1="228.8" x2="110" y2="26.5" class="axis arrow s1"/>
<text x="198.4" y="196" class="lbl s1" text-anchor="middle">X</text>
<text x="98" y="34.5" class="lbl s1" text-anchor="middle">Y</text>
<path d="M 66.0 222.0 L 145.2 38.4" pathLength="1" class="draw sA thick s2"/>
<line x1="22" y1="171" x2="198" y2="171" class="hl dash s3"/><circle cx="88" cy="171" r="4" class="dot s4"/>
<text x="147.4" y="77.5" class="lbl tA s2">y <tspan class="num">= 3</tspan>x<tspan class="num"> + 5</tspan></text><text x="110" y="246" class="bn tC b s4" text-anchor="middle">এক-এক</text>
<line x1="251.4" y1="205" x2="448.6" y2="205" class="axis arrow s5"/>
<line x1="350" y1="232" x2="350" y2="28" class="axis arrow s5"/>
<text x="444.6" y="196" class="lbl s5" text-anchor="middle">X</text>
<text x="338" y="36" class="lbl s5" text-anchor="middle">Y</text>
<path d="M 271.8 46.3 L 275.2 59.8 L 278.6 72.7 L 282.0 85.0 L 285.4 96.7 L 288.8 107.8 L 292.2 118.3 L 295.6 128.2 L 299.0 137.5 L 302.4 146.2 L 305.8 154.3 L 309.2 161.8 L 312.6 168.7 L 316.0 175.0 L 319.4 180.7 L 322.8 185.8 L 326.2 190.3 L 329.6 194.2 L 333.0 197.5 L 336.4 200.2 L 339.8 202.3 L 343.2 203.8 L 346.6 204.7 L 350.0 205.0 L 353.4 204.7 L 356.8 203.8 L 360.2 202.3 L 363.6 200.2 L 367.0 197.5 L 370.4 194.2 L 373.8 190.3 L 377.2 185.8 L 380.6 180.7 L 384.0 175.0 L 387.4 168.7 L 390.8 161.8 L 394.2 154.3 L 397.6 146.2 L 401.0 137.5 L 404.4 128.2 L 407.8 118.3 L 411.2 107.8 L 414.6 96.7 L 418.0 85.0 L 421.4 72.7 L 424.8 59.8 L 428.2 46.3" pathLength="1" class="draw sA thick s6"/>
<line x1="258.2" y1="175" x2="441.8" y2="175" class="hl dash s7"/><circle cx="316" cy="175" r="4" class="dot s8"/><circle cx="384" cy="175" r="4" class="dot s8"/>
<line x1="316" y1="175" x2="316" y2="205" class="dash thin s8"/><line x1="384" y1="175" x2="384" y2="205" class="dash thin s8"/>
<text x="316" y="220" class="num s8" text-anchor="middle">−1</text><text x="384" y="220" class="num s8" text-anchor="middle">1</text><text x="360.2" y="79" class="lbl tA s6">y <tspan class="num">=</tspan> x²</text><text x="350" y="246" class="bn tB b s8" text-anchor="middle">এক-এক নয়</text>
</svg>
:::

::: warn এক-এক প্রমাণে তিনটি ভুল
- $a=b$ ধরে $f(a)=f(b)$ দেখালে কিছুই প্রমাণ হয় না; এটি *সব* ফাংশনেই সত্য। শুরু করতে হবে $f(a)=f(b)$ থেকে।
- কয়েকটি সংখ্যা বসিয়ে আউটপুট আলাদা পেলেই এক-এক প্রমাণ হয় না, কারণ ডোমেনে আরও অসংখ্য সদস্য থাকতে পারে।
- $a^2=b^2$ থেকে সরাসরি $a=b$ লেখা যায় না; হয় $a=b$, নয়তো $a=-b$।
:::

### ফাংশনের বিপরীত সবসময় ফাংশন হয় না

পাঠ্যবইয়ের দ্রষ্টব্যটির অর্থ এই: ফাংশনের ক্রমজোড়গুলো উল্টে দিলে একটি অন্বয় সবসময়ই পাওয়া যায়, কিন্তু সেই অন্বয় ফাংশন না-ও হতে পারে। $F(x)=x^2$ এর তীরগুলো উল্টালে $1$ থেকে দুটি তীর বের হয়, একটি $-1$ এ, একটি $1$ এ। এক ইনপুটের দুই আউটপুট, তাই এটি ফাংশন নয়।

::: fig চিত্র: $F(x)=x^2$ এর তীর উল্টালে $1$ থেকে দুটি তীর বের হয়, তাই বিপরীত অন্বয়টি ফাংশন নয়
<svg viewBox="0 0 440 185" width="430" class="anim">
<ellipse cx="48" cy="90" rx="26" ry="51" class="fillA sA s1"/>
<ellipse cx="172" cy="90" rx="26" ry="51" class="fillC sC s1"/>
<text x="48" y="31" class="lbl s1" text-anchor="middle">X</text>
<text x="172" y="31" class="lbl s1" text-anchor="middle">Y</text>
<text x="110" y="31" class="lbl s1" text-anchor="middle">F</text>
<text x="48" y="69" class="num s1" text-anchor="middle">−1</text>
<text x="48" y="95" class="num s1" text-anchor="middle">0</text>
<text x="48" y="121" class="num s1" text-anchor="middle">1</text>
<text x="172" y="82" class="num s1" text-anchor="middle">0</text>
<text x="172" y="108" class="num s1" text-anchor="middle">1</text>
<line x1="61" y1="64" x2="157" y2="103" class="arrow hl s2"/>
<line x1="61" y1="90" x2="157" y2="77" class="arrow aux s3"/>
<line x1="61" y1="116" x2="157" y2="103" class="arrow hl s4"/>
<text x="110" y="163" class="bn tC b s5" text-anchor="middle">ফাংশন</text>
<ellipse cx="268" cy="90" rx="26" ry="51" class="fillC sC s6"/>
<ellipse cx="392" cy="90" rx="26" ry="51" class="fillA sA s6"/>
<text x="268" y="31" class="lbl s6" text-anchor="middle">Y</text>
<text x="392" y="31" class="lbl s6" text-anchor="middle">X</text>
<text x="330" y="31" class="lbl s6" text-anchor="middle">F<tspan class="num small" dx="1" dy="-6">−1</tspan></text>
<text x="268" y="82" class="num s6" text-anchor="middle">0</text>
<text x="268" y="108" class="num s6" text-anchor="middle">1</text>
<text x="392" y="69" class="num s6" text-anchor="middle">−1</text>
<text x="392" y="95" class="num s6" text-anchor="middle">0</text>
<text x="392" y="121" class="num s6" text-anchor="middle">1</text>
<line x1="281" y1="77" x2="377" y2="90" class="arrow aux s7"/>
<line x1="281" y1="103" x2="377" y2="64" class="arrow hl s8"/>
<line x1="281" y1="103" x2="377" y2="116" class="arrow hl s9"/>
<text x="330" y="163" class="bn tB b s10" text-anchor="middle">ফাংশন নয়</text>
</svg>
:::

::: tip ডোমেন ছোট করলে এক-এক হয়ে যেতে পারে
এক-এক হওয়া শুধু সূত্রের নয়, **ডোমেনেরও** ব্যাপার। $x\geq 0$ শর্তে $f(x)=x^2$ নিলে $a^2=b^2$ থেকে $a=b$ পাওয়া যায়, কারণ $a,b\geq0$ বলে $a=-b$ কেবল $a=b=0$ হলেই সম্ভব। তখন ফাংশনটি এক-এক এবং এর বিপরীত $f^{-1}(x)=\sqrt{x},\ x\geq0$।
:::

### বিপরীত ফাংশন $f^{-1}$ নির্ণয়

::: concept উল্টো পথে হাঁটা
$f$ যদি $x$ থেকে $y$ তে নিয়ে যায়, $f^{-1}$ সেই $y$ থেকে আবার $x$ এ ফেরত আনে:

$$f(a)=b \iff f^{-1}(b)=a$$

তাই $f^{-1}(2)$ চাওয়ার অর্থ প্রশ্ন করা, "কোন ইনপুট দিলে $f$ এর আউটপুট $2$ হবে?"
:::

::: steps $f^{-1}(x)$ নির্ণয়ের ধাপ
1. **$y$ বসাও:** $y=f(x)$ লেখো।
2. **$x$ বের করো:** সমীকরণটি সমাধান করে $x$ কে $y$ এর মাধ্যমে প্রকাশ করো। এটিই $x=f^{-1}(y)$।
3. **অক্ষর বদলাও:** $y$ এর জায়গায় $x$ লিখে $f^{-1}(x)$ পাও।
4. **শর্ত লেখো:** হর যেন $0$ না হয়। $f^{-1}$ এর ডোমেন হলো $f$ এর রেঞ্জ।
5. **যাচাই করো:** $f\left(f^{-1}(x)\right)=x$ হয় কি না দেখো।
:::

::: warn
$f^{-1}(x)$ আর $\dfrac{1}{f(x)}$ এক নয়। এখানে $-1$ ঘাত নয়, "বিপরীত ফাংশন" বোঝানোর চিহ্ন। যেমন $f(x)=x+5$ হলে $f^{-1}(x)=x-5$, কিন্তু $\dfrac{1}{f(x)}=\dfrac{1}{x+5}$।
:::

::: example উদাহরণ ৩২
$f(x)=\dfrac{x}{x-2},\ x\neq2$ ফাংশনের জন্য নির্ণয় করো: (ক) $f(5)$&emsp; (খ) $f^{-1}(2)$

::: sol
**(ক)** $x=5$ বসিয়ে,
$$f(5)=\frac{5}{5-2}=\frac53=1\frac23$$

**(খ)** ধরি, $f^{-1}(2)=a$। তাহলে $f(a)=2$, অর্থাৎ

$$\begin{aligned}
\frac{a}{a-2} &= 2 \\
a &= 2(a-2) = 2a-4 \\
4 &= 2a-a \\
a &= 4
\end{aligned}$$

যাচাই: $f(4)=\dfrac{4}{4-2}=2$, মিলে গেছে।

**উত্তর:** (ক) $\dfrac53$&emsp; (খ) $4$
:::
:::

::: tip একটি মান চাইলে পুরো সূত্র লাগে না
শুধু $f^{-1}(2)$ চাইলে $f(a)=2$ সমাধান করাই দ্রুততম। একাধিক মান বা $f^{-1}(x)$ নিয়ে সমীকরণ থাকলে আগে $f^{-1}(x)$ এর সূত্র বের করে নাও।
:::

::: example উদাহরণ ৩৩
$f(x)=3x+1,\ 0\leq x\leq 2$

(ক) $f$ এর রেঞ্জ নির্ণয় করো।  
(খ) দেখাও যে, $f$ এক-এক ফাংশন।  
(গ) $f^{-1}$ নির্ণয় করো এবং $f$ ও $f^{-1}$ এর লেখচিত্র অঙ্কন করো।

::: sol
**(ক)** $x$ এর সীমা থেকে $3x+1$ এর সীমা বানাই:

$$\begin{aligned}
0 \leq x &\leq 2 \\
0 \leq 3x &\leq 6 \\
1 \leq 3x+1 &\leq 7
\end{aligned}$$

প্রান্তে $f(0)=1$ ও $f(2)=7$। আবার $1\leq y\leq7$ এর প্রতিটি $y$ এর জন্য $x=\dfrac{y-1}{3}$ নিলে $0\leq x\leq2$ এবং $f(x)=y$ হয়, তাই মাঝের কোনো মান বাদ পড়ে না।

$\therefore$ রেঞ্জ $f=\{y: 1\leq y\leq 7\}$

**(খ)** ধরি, $a,b\in$ ডোম $f$ এবং $f(a)=f(b)$। তাহলে $3a+1=3b+1$ বা, $3a=3b$ বা, $a=b$।

$\therefore f$ এক-এক ফাংশন। **(দেখানো হলো)**

**(গ)** ধরি, $y=f(x)=3x+1$। তাহলে

$$\begin{aligned}
3x &= y-1 \\
x &= \frac13(y-1) \\
\therefore\ f^{-1}(y) &= \frac13(y-1)
\end{aligned}$$

$y$ এর স্থলে $x$ লিখে, $f^{-1}(x)=\dfrac13(x-1)$। এর ডোমেন হলো $f$ এর রেঞ্জ, অর্থাৎ $1\leq x\leq7$।

লেখচিত্রের জন্য দুই প্রান্তবিন্দু ও মাঝের একটি বিন্দু নিই:

| $f$ এর বিন্দু $(x,\,3x+1)$ | $(0,1)$ | $(1,4)$ | $(2,7)$ |
|---|---|---|---|
| **$f^{-1}$ এর বিন্দু** $\left(x,\,\frac13(x-1)\right)$ | $(1,0)$ | $(4,1)$ | $(7,2)$ |

ছক কাগজে বিন্দুগুলো বসিয়ে যোগ করলে দুটি রেখাংশ পাওয়া যায়।

::: fig চিত্র: $f(x)=3x+1$ ও $f^{-1}(x)=\frac13(x-1)$ এর লেখচিত্র; $y=x$ রেখাটি আয়নার মতো কাজ করে
<svg viewBox="0 0 400 372" width="380" class="anim">
<line x1="44" y1="340" x2="44" y2="36" class="grid"/>
<line x1="44" y1="340" x2="348" y2="340" class="grid"/>
<line x1="82" y1="340" x2="82" y2="36" class="grid"/>
<line x1="44" y1="302" x2="348" y2="302" class="grid"/>
<line x1="120" y1="340" x2="120" y2="36" class="grid"/>
<line x1="44" y1="264" x2="348" y2="264" class="grid"/>
<line x1="158" y1="340" x2="158" y2="36" class="grid"/>
<line x1="44" y1="226" x2="348" y2="226" class="grid"/>
<line x1="196" y1="340" x2="196" y2="36" class="grid"/>
<line x1="44" y1="188" x2="348" y2="188" class="grid"/>
<line x1="234" y1="340" x2="234" y2="36" class="grid"/>
<line x1="44" y1="150" x2="348" y2="150" class="grid"/>
<line x1="272" y1="340" x2="272" y2="36" class="grid"/>
<line x1="44" y1="112" x2="348" y2="112" class="grid"/>
<line x1="310" y1="340" x2="310" y2="36" class="grid"/>
<line x1="44" y1="74" x2="348" y2="74" class="grid"/>
<line x1="348" y1="340" x2="348" y2="36" class="grid"/>
<line x1="44" y1="36" x2="348" y2="36" class="grid"/>
<line x1="28.8" y1="340" x2="370.8" y2="340" class="axis arrow s1"/>
<line x1="44" y1="355.2" x2="44" y2="13.2" class="axis arrow s1"/>
<text x="378.8" y="358" class="lbl s1" text-anchor="middle">X</text>
<text x="28" y="23.2" class="lbl s1" text-anchor="middle">Y</text>
<text x="34" y="358" class="num s1" text-anchor="middle">0</text>
<text x="82" y="358" class="num s1" text-anchor="middle">1</text>
<text x="36" y="307" class="num s1" text-anchor="end">1</text>
<text x="120" y="358" class="num s1" text-anchor="middle">2</text>
<text x="36" y="269" class="num s1" text-anchor="end">2</text>
<text x="158" y="358" class="num s1" text-anchor="middle">3</text>
<text x="36" y="231" class="num s1" text-anchor="end">3</text>
<text x="196" y="358" class="num s1" text-anchor="middle">4</text>
<text x="36" y="193" class="num s1" text-anchor="end">4</text>
<text x="234" y="358" class="num s1" text-anchor="middle">5</text>
<text x="36" y="155" class="num s1" text-anchor="end">5</text>
<text x="272" y="358" class="num s1" text-anchor="middle">6</text>
<text x="36" y="117" class="num s1" text-anchor="end">6</text>
<text x="310" y="358" class="num s1" text-anchor="middle">7</text>
<text x="36" y="79" class="num s1" text-anchor="end">7</text>
<text x="348" y="358" class="num s1" text-anchor="middle">8</text>
<text x="36" y="41" class="num s1" text-anchor="end">8</text>
<line x1="44" y1="340" x2="336.6" y2="47.4" class="dash thin s6"/><text x="313.8" y="51.2" class="lbl s6" text-anchor="end">y <tspan class="num">=</tspan> x</text>
<circle cx="44" cy="302" r="3.5" class="dot s2"/>
<circle cx="82" cy="188" r="3.5" class="dot s2"/>
<circle cx="120" cy="74" r="3.5" class="dot s2"/>
<line x1="44" y1="302" x2="120" y2="74" pathLength="1" class="draw thick sA s3"/>
<circle cx="82" cy="340" r="3.5" class="dot s4"/>
<circle cx="196" cy="302" r="3.5" class="dot s4"/>
<circle cx="310" cy="264" r="3.5" class="dot s4"/>
<line x1="82" y1="340" x2="310" y2="264" pathLength="1" class="draw thick sB s5"/>
<line x1="82" y1="188" x2="196" y2="302" class="dash thin s7"/>
<text x="125.7" y="70.2" class="num s2" text-anchor="start">(2, 7)</text>
<text x="48.56" y="302" class="num small s2" text-anchor="start">(0, 1)</text>
<text x="82" y="326.32" class="num small s4" text-anchor="start">(1, 0)</text>
<text x="87.7" y="189.9" class="num s2" text-anchor="start">(1, 4)</text>
<text x="311.9" y="256.4" class="num s4" text-anchor="start">(7, 2)</text>
<text x="199.8" y="316.44" class="num s4" text-anchor="start">(4, 1)</text>
<text x="89.6" y="131" class="lbl tA b s3" text-anchor="end">f</text>
<text x="249.2" y="271.6" class="lbl tB b s5" text-anchor="end">f<tspan class="num small" dx="1" dy="-6">−1</tspan></text>
</svg>
:::

**উত্তর:** (ক) $\{y:1\leq y\leq7\}$&emsp; (গ) $f^{-1}(x)=\dfrac13(x-1),\ 1\leq x\leq7$
:::
:::

::: tip $y=x$ আয়না
$(a,b)$ বিন্দু $f$ এর লেখচিত্রে থাকলে $(b,a)$ বিন্দু $f^{-1}$ এর লেখচিত্রে থাকে। তাই দুটি লেখচিত্র $y=x$ রেখার সাপেক্ষে পরস্পরের প্রতিচ্ছবি। $f^{-1}$ আঁকতে $f$ এর বিন্দুগুলোর স্থানাঙ্ক দুটি অদলবদল করলেই চলে।
:::
