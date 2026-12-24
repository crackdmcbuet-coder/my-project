## ৯.২ ত্রিকোণমিতিক অভেদাবলি

সমীকরণ ও অভেদ এক জিনিস নয়। $\tan\theta=1$ একটি **সমীকরণ** — সূক্ষ্মকোণের মধ্যে এটি শুধু $\theta=45^\circ$ হলেই সত্য। কিন্তু $\tan\theta=\dfrac{\sin\theta}{\cos\theta}$ *যেকোনো* সূক্ষ্মকোণের জন্যই সত্য। কোণের যেসব মানে দুই পক্ষ অর্থবহ, তার প্রতিটির জন্য যে সম্পর্ক সত্য থাকে, তাকে বলে **ত্রিকোণমিতিক অভেদ**। এই অংশে তিনটি মূল অভেদ শিখবে; তিনটিই এসেছে একটিমাত্র উৎস থেকে — পিথাগোরাসের উপপাদ্য।

### প্রথম অভেদ: $\sin^2\theta+\cos^2\theta=1$

::: formula অভেদ (i)
$\theta$ যেকোনো সূক্ষ্মকোণ হলে
$$\sin^2\theta+\cos^2\theta=1$$
প্রয়োজনে এভাবেও লেখা যায়: $\ \sin^2\theta=1-\cos^2\theta$ এবং $\cos^2\theta=1-\sin^2\theta$
:::

::: concept অতিভুজ $1$ হলে পিথাগোরাসই অভেদ
এমন একটি সমকোণী ত্রিভুজ ভাবো যার অতিভুজ $1$ একক। তখন $\sin\theta=\dfrac{\text{বিপরীত}}{1}$, অর্থাৎ বিপরীত বাহুটির দৈর্ঘ্যই $\sin\theta$; একইভাবে সন্নিহিত বাহুটির দৈর্ঘ্যই $\cos\theta$। পিথাগোরাসের উপপাদ্য বলে, ছোট দুই বাহুর উপর আঁকা বর্গের ক্ষেত্রফলের যোগফল অতিভুজের উপর আঁকা বর্গের সমান। তাই $\sin^2\theta+\cos^2\theta=1^2=1$।

::: fig চিত্র: অতিভুজ $1$ একক — নীল ও কমলা বর্গ মিলে সবুজ বর্গের সমান
<svg viewBox="0 0 370 350" width="300" class="anim">
<polygon points="120.0,220.0 240.0,220.0 240.0,340.0 120.0,340.0" class="fillA sA s2"/>
<polygon points="240.0,220.0 330.0,220.0 330.0,130.0 240.0,130.0" class="fillB sB s3"/>
<polygon points="120.0,220.0 240.0,130.0 150.0,10.0 30.0,100.0" class="fillC sC s4"/>
<polygon points="120.0,220.0 240.0,220.0 240.0,130.0" pathLength="1" class="draw s1 thick"/>
<path d="M229.0 220.0 v-11 h11" class="thin s1"/>
<path d="M 148.0 220.0 A 28 28 0 0 0 142.4 203.2" class="arc s1"/>
<text x="158.0" y="212.0" class="lbl s1" text-anchor="middle">θ</text>
<text x="180.0" y="236.0" class="num s1" text-anchor="middle">cos θ</text>
<text x="233.0" y="190.0" class="num s1" text-anchor="end">sin θ</text>
<text x="173.0" y="168.0" class="num s1" text-anchor="middle">1</text>
<text x="180.0" y="288.0" class="num big tA s2" text-anchor="middle">cos²θ</text>
<text x="285.0" y="180.0" class="num big tB s3" text-anchor="middle">sin²θ</text>
<text x="135.0" y="120.0" class="num big tC s4" text-anchor="middle">1² = 1</text>
</svg>
:::
:::

অতিভুজ $1$ না হলেও অভেদটি সত্য। নিচের ত্রিভুজ থেকে সাধারণ প্রমাণটি দেখো; পরের দুটি অভেদের প্রমাণেও এই চিত্রটিই লাগবে।

::: fig চিত্র: সমকোণী $\triangle POM$, যেখানে $\angle POM=\theta$ এবং $PM\perp OX$
<svg viewBox="0 0 345 240" width="320" class="anim">
<polygon points="45.0,205.0 226.2,205.0 226.2,63.4" class="fillA s3"/>
<line x1="45.0" y1="205.0" x2="315.0" y2="205.0" pathLength="1" class="draw s1"/>
<line x1="45.0" y1="205.0" x2="269.6" y2="29.5" pathLength="1" class="draw s1"/>
<path d="M 83.0 205.0 A 38 38 0 0 0 74.9 181.6" pathLength="1" class="arc draw s1"/>
<circle cx="226.2" cy="63.4" r="2.5" class="dot s2"/>
<line x1="226.2" y1="63.4" x2="226.2" y2="205.0" pathLength="1" class="draw s2 hl thick"/>
<path d="M215.2 205.0 v-11 h11" class="thin s2"/>
<text x="33.0" y="211.0" class="lbl s1" text-anchor="middle">O</text>
<text x="326.0" y="210.0" class="lbl s1" text-anchor="middle">X</text>
<text x="279.6" y="31.5" class="lbl s1" text-anchor="middle">A</text>
<text x="96.0" y="196.0" class="lbl s1" text-anchor="middle">θ</text>
<text x="217.2" y="54.4" class="lbl s2" text-anchor="middle">P</text>
<text x="226.2" y="223.0" class="lbl s2" text-anchor="middle">M</text>
<text x="234.2" y="140.0" class="bn tB s3" text-anchor="start">বিপরীত</text>
<text x="135.0" y="223.0" class="bn tA s3" text-anchor="middle">সন্নিহিত</text>
<text x="121.6" y="124.2" class="bn s3" text-anchor="end">অতিভুজ</text>
</svg>
:::

**প্রমাণ:** $\triangle POM$-এ $\angle PMO=90^\circ$, তাই $OP$ অতিভুজ এবং পিথাগোরাসের উপপাদ্য অনুযায়ী $PM^2+OM^2=OP^2$।

$$\begin{aligned}
(\sin\theta)^2+(\cos\theta)^2 &= \left(\frac{PM}{OP}\right)^2+\left(\frac{OM}{OP}\right)^2 \\[4pt]
&= \frac{PM^2}{OP^2}+\frac{OM^2}{OP^2} \\[4pt]
&= \frac{PM^2+OM^2}{OP^2} \\[4pt]
&= \frac{OP^2}{OP^2} \qquad [\,PM^2+OM^2=OP^2\,] \\[4pt]
&= 1
\end{aligned}$$

$\therefore\ \sin^2\theta+\cos^2\theta=1$ **(প্রমাণিত)**

::: formula ঘাত লেখার নিয়ম (মন্তব্য)
পূর্ণসংখ্যা সূচক $n$-এর জন্য $(\sin\theta)^n$-কে সংক্ষেপে $\sin^n\theta$, $(\cos\theta)^n$-কে $\cos^n\theta$ লেখা হয়। অন্য অনুপাতগুলোর বেলায়ও একই নিয়ম। যেমন $(\sin\theta)^2=\sin^2\theta$, $(\tan\theta)^3=\tan^3\theta$। ব্যতিক্রম শুধু $n=-1$: $(\sin\theta)^{-1}$-কে $\sin^{-1}\theta$ লেখা হয় না (কারণ নিচের সতর্কতায়)।
:::

::: warn চিহ্ন লেখার তিনটি ভুল
- $\sin^2\theta$ মানে $\sin\theta\times\sin\theta$ — আগে অনুপাত, পরে বর্গ। এটি $\sin\theta^2$ নয়; সেখানে কোণটিরই বর্গ বোঝায়।
- $\sin^2\theta+\cos^2\theta=1$ থেকে $\sin\theta+\cos\theta=1$ লেখা যায় না। $3,4,5$ বাহুর ত্রিভুজে $\dfrac35+\dfrac45=\dfrac75$, যা $1$ নয়।
- $\dfrac{1}{\sin\theta}$ বোঝাতে $\sin^{-1}\theta$ লিখো না, লেখো $\operatorname{cosec}\theta$। উচ্চতর গণিতে $\sin^{-1}$ চিহ্নটির অন্য অর্থ আছে।
:::

### দ্বিতীয় অভেদ: $\sec^2\theta=1+\tan^2\theta$

::: concept একই ত্রিভুজ, এবার অন্য বাহু দিয়ে ভাগ
$PM^2+OM^2=OP^2$ সম্পর্কটিকে $OP^2$ দিয়ে ভাগ করলে প্রথম অভেদ মেলে। এবার $OM^2$ দিয়ে ভাগ করো: $\dfrac{PM}{OM}$ হয় $\tan\theta$, আর $\dfrac{OP}{OM}$ হয় $\sec\theta$। ব্যস, নতুন একটি অভেদ তৈরি।
:::

::: formula অভেদ (ii)
$\theta$ সূক্ষ্মকোণ হলে
$$\sec^2\theta=1+\tan^2\theta$$
অন্য দুই রূপ: $\ \sec^2\theta-\tan^2\theta=1$ এবং $\tan^2\theta=\sec^2\theta-1$
:::

**প্রমাণ:** উপরের $\triangle POM$ থেকে,

$$\begin{aligned}
\sec^2\theta &= (\sec\theta)^2=\left(\frac{OP}{OM}\right)^2 \\[4pt]
&= \frac{OP^2}{OM^2} \\[4pt]
&= \frac{OM^2+PM^2}{OM^2} \qquad [\,OP \text{ অতিভুজ}\,] \\[4pt]
&= \frac{OM^2}{OM^2}+\frac{PM^2}{OM^2} \\[4pt]
&= 1+\left(\frac{PM}{OM}\right)^2 \\[4pt]
&= 1+\tan^2\theta
\end{aligned}$$

$\therefore\ \sec^2\theta-\tan^2\theta=1$ এবং $\tan^2\theta=\sec^2\theta-1$ **(প্রমাণিত)**

### তৃতীয় অভেদ: $\operatorname{cosec}^2\theta=1+\cot^2\theta$

এবার ভাগ করার পালা বাকি বাহুটি, অর্থাৎ বিপরীত বাহু $PM$ দিয়ে।

::: formula অভেদ (iii)
$\theta$ সূক্ষ্মকোণ হলে
$$\operatorname{cosec}^2\theta=1+\cot^2\theta$$
অন্য দুই রূপ: $\ \operatorname{cosec}^2\theta-\cot^2\theta=1$ এবং $\cot^2\theta=\operatorname{cosec}^2\theta-1$
:::

**প্রমাণ:** একই $\triangle POM$ থেকে,

$$\begin{aligned}
\operatorname{cosec}^2\theta &= (\operatorname{cosec}\theta)^2=\left(\frac{OP}{PM}\right)^2 \\[4pt]
&= \frac{OP^2}{PM^2} \\[4pt]
&= \frac{PM^2+OM^2}{PM^2} \qquad [\,OP \text{ অতিভুজ}\,] \\[4pt]
&= \frac{PM^2}{PM^2}+\frac{OM^2}{PM^2} \\[4pt]
&= 1+\left(\frac{OM}{PM}\right)^2 \\[4pt]
&= 1+\cot^2\theta
\end{aligned}$$

$\therefore\ \operatorname{cosec}^2\theta-\cot^2\theta=1$ এবং $\cot^2\theta=\operatorname{cosec}^2\theta-1$ **(প্রমাণিত)**

(পাঠ্যবইয়ের ১৭৯ পৃষ্ঠায় এই প্রমাণের প্রথম লাইনে $(\operatorname{cosec}^2\theta)^2$ ছাপা হয়েছে; সেটি মুদ্রণ-ত্রুটি, হবে $(\operatorname{cosec}\theta)^2$।)

::: fig চিত্র: একই আকৃতির ত্রিভুজের বাহুগুলোকে তিনভাবে ভাগ করে তিনটি অভেদ
<svg viewBox="0 0 570 268" width="440" class="anim">
<polygon points="62.0,170.0 123.1,170.0 123.1,97.2" class="fillA sA s1"/>
<path d="M114.1 170.0 v-9 h9" class="thin s1"/>
<path d="M 79.0 170.0 A 17 17 0 0 0 72.9 157.0" class="arc s1"/>
<text x="87.0" y="164.0" class="lbl s1" text-anchor="middle">θ</text>
<text x="92.5" y="187.0" class="num s1" text-anchor="middle">cos θ</text>
<text x="130.1" y="138.6" class="num s1" text-anchor="start">sin θ</text>
<text x="85.5" y="130.6" class="num s1" text-anchor="end">1</text>
<rect x="10" y="204" width="170" height="54" rx="6" class="fillA sA s1"/>
<text x="95.0" y="225.0" class="bn s1" text-anchor="middle">OP দিয়ে ভাগ</text>
<text x="95.0" y="247.0" class="num tA s1" text-anchor="middle">sin²θ + cos²θ = 1</text>
<polygon points="238.0,170.0 333.0,170.0 333.0,56.8" class="fillB sB s2"/>
<path d="M324.0 170.0 v-9 h9" class="thin s2"/>
<path d="M 255.0 170.0 A 17 17 0 0 0 248.9 157.0" class="arc s2"/>
<text x="263.0" y="164.0" class="lbl s2" text-anchor="middle">θ</text>
<text x="285.5" y="187.0" class="num s2" text-anchor="middle">1</text>
<text x="340.0" y="118.4" class="num s2" text-anchor="start">tan θ</text>
<text x="278.5" y="110.4" class="num s2" text-anchor="end">sec θ</text>
<rect x="200" y="204" width="170" height="54" rx="6" class="fillB sB s2"/>
<text x="285.0" y="225.0" class="bn s2" text-anchor="middle">OM দিয়ে ভাগ</text>
<text x="285.0" y="247.0" class="num tB s2" text-anchor="middle">1 + tan²θ = sec²θ</text>
<polygon points="430.0,170.0 509.7,170.0 509.7,75.0" class="fillC sC s3"/>
<path d="M500.7 170.0 v-9 h9" class="thin s3"/>
<path d="M 447.0 170.0 A 17 17 0 0 0 440.9 157.0" class="arc s3"/>
<text x="455.0" y="164.0" class="lbl s3" text-anchor="middle">θ</text>
<text x="469.9" y="187.0" class="num s3" text-anchor="middle">cot θ</text>
<text x="516.7" y="127.5" class="num s3" text-anchor="start">1</text>
<text x="462.9" y="119.5" class="num s3" text-anchor="end">cosec θ</text>
<rect x="388" y="204" width="170" height="54" rx="6" class="fillC sC s3"/>
<text x="473.0" y="225.0" class="bn s3" text-anchor="middle">PM দিয়ে ভাগ</text>
<text x="473.0" y="247.0" class="num tC s3" text-anchor="middle">cot²θ + 1 = cosec²θ</text>
</svg>
:::

::: compare তিন অভেদ পাশাপাশি
| বৈশিষ্ট্য | অভেদ (i) | অভেদ (ii) | অভেদ (iii) |
|---|---|---|---|
| যা দিয়ে ভাগ | অতিভুজ $OP$ | সন্নিহিত বাহু $OM$ | বিপরীত বাহু $PM$ |
| মূল রূপ | $\sin^2\theta+\cos^2\theta=1$ | $\sec^2\theta=1+\tan^2\theta$ | $\operatorname{cosec}^2\theta=1+\cot^2\theta$ |
| বিয়োগ রূপ | $1-\sin^2\theta=\cos^2\theta$ | $\sec^2\theta-\tan^2\theta=1$ | $\operatorname{cosec}^2\theta-\cot^2\theta=1$ |
| যাচাই | $\dfrac{16}{25}+\dfrac{9}{25}=1$ | $\dfrac{25}{9}-\dfrac{16}{9}=1$ | $\dfrac{25}{16}-\dfrac{9}{16}=1$ |

যাচাইয়ের সারিতে $3,4,5$ বাহুর ত্রিভুজ নেওয়া হয়েছে: $\theta$-এর বিপরীত বাহু $4$, সন্নিহিত বাহু $3$।
:::

::: warn চিহ্ন ও জোড়া গুলিয়ে ফেলো না
যোগফল $1$ হয় শুধু $\sin^2\theta$ ও $\cos^2\theta$-এর। বাকি দুটিতে **বিয়োগফল** $1$, আর বড়টি আগে বসে: $\sec^2\theta-\tan^2\theta$ এবং $\operatorname{cosec}^2\theta-\cot^2\theta$। জোড়াও নির্দিষ্ট — $\sec$-এর সঙ্গী $\tan$, $\operatorname{cosec}$-এর সঙ্গী $\cot$।
:::

### সূত্রের তালিকা

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৮০)
ত্রিকোণমিতিক সূত্রগুলো সহজে মনে রাখার জন্য একটি তালিকা তৈরি করো।

::: sol
::: cards সূত্রের তালিকা
- **বিপরীত (উল্টানো) সম্পর্ক**
  $\operatorname{cosec}\theta=\tfrac{1}{\sin\theta}$

  $\sec\theta=\tfrac{1}{\cos\theta}$

  $\cot\theta=\tfrac{1}{\tan\theta}$
- **ভাগের সম্পর্ক**
  $\tan\theta=\tfrac{\sin\theta}{\cos\theta}$

  $\cot\theta=\tfrac{\cos\theta}{\sin\theta}$
- **বর্গের সম্পর্ক**
  $\sin^2\theta+\cos^2\theta=1$

  $\sec^2\theta=1+\tan^2\theta$

  $\operatorname{cosec}^2\theta=1+\cot^2\theta$
:::

সব সূত্র এক ছবিতে ধরে রাখতে নিচের ষড়ভুজটি আঁকতে পারো।

::: fig চিত্র: সূত্রের ষড়ভুজ
<svg viewBox="0 0 410 310" width="360" class="anim">
<polygon points="146.0,57.8 264.0,57.8 323.0,160.0 264.0,262.2 146.0,262.2 87.0,160.0" class="thin s1"/>
<polygon points="146.0,57.8 264.0,57.8 205.0,160.0" class="fillA sA s2"/>
<polygon points="87.0,160.0 205.0,160.0 146.0,262.2" class="fillB sB s3"/>
<polygon points="205.0,160.0 323.0,160.0 264.0,262.2" class="fillC sC s4"/>
<circle cx="146.0" cy="57.8" r="28" class="fillW s1"/>
<text x="146.0" y="62.8" class="num s1" text-anchor="middle">sin θ</text>
<circle cx="264.0" cy="57.8" r="28" class="fillW s1"/>
<text x="264.0" y="62.8" class="num s1" text-anchor="middle">cos θ</text>
<circle cx="87.0" cy="160.0" r="28" class="fillW s1"/>
<text x="87.0" y="165.0" class="num s1" text-anchor="middle">tan θ</text>
<circle cx="323.0" cy="160.0" r="28" class="fillW s1"/>
<text x="323.0" y="165.0" class="num s1" text-anchor="middle">cot θ</text>
<circle cx="146.0" cy="262.2" r="28" class="fillW s1"/>
<text x="146.0" y="267.2" class="num s1" text-anchor="middle">sec θ</text>
<circle cx="264.0" cy="262.2" r="28" class="fillW s1"/>
<text x="264.0" y="267.2" class="num s1" text-anchor="middle">cosec θ</text>
<circle cx="205.0" cy="160.0" r="28" class="fillW s1"/>
<text x="205.0" y="165.0" class="num b s1" text-anchor="middle">1</text>
</svg>
:::

**ছবিটি পড়ার নিয়ম:**

- **রঙিন ত্রিভুজ:** উপরের দুই কোনার বর্গের যোগফল = নিচের কোনার বর্গ। নীল: $\sin^2\theta+\cos^2\theta=1$; কমলা: $\tan^2\theta+1=\sec^2\theta$; সবুজ: $1+\cot^2\theta=\operatorname{cosec}^2\theta$।
- **মাঝের $1$-এর দুই পাশে মুখোমুখি দুই শীর্ষ:** গুণফল $1$, অর্থাৎ একে অন্যের গুণাত্মক বিপরীত। যেমন $\sin\theta\cdot\operatorname{cosec}\theta=1$।
- **ষড়ভুজের ধারে পরপর তিন শীর্ষ:** মাঝেরটি = দুই পাশের দুটির গুণফল। যেমন $\sin\theta=\tan\theta\cdot\cos\theta$, যেখান থেকে $\tan\theta=\dfrac{\sin\theta}{\cos\theta}$।
:::
:::

### একটি অনুপাত থেকে বাকিগুলো

::: concept অনুপাত দেওয়া মানে ত্রিভুজের আকৃতি দেওয়া
$\tan A$ এর মান $4/3$ বললে বাহু দুটি ঠিক $4$ ও $3$ — এমন নয়; তারা $8$ ও $6$ কিংবা $40$ ও $30$-ও হতে পারে। কিন্তু এসব ত্রিভুজ পরস্পর সদৃশ, তাই প্রতিটিতে অনুপাতের মান একই। এজন্য হিসাবের সুবিধায় সবচেয়ে সহজ ত্রিভুজটি নিলেই চলে।
:::

::: steps একটি অনুপাত জানা থাকলে বাকি পাঁচটি বের করার ধাপ
1. **বাহু বসাও:** দেওয়া অনুপাতের লব ও হর দেখে সমকোণী ত্রিভুজের দুটি বাহু চিহ্নিত করো।
2. **তৃতীয় বাহু:** পিথাগোরাসের উপপাদ্য দিয়ে বাকি বাহুটি বের করো।
3. **অনুপাত লেখো:** সংজ্ঞা থেকে $\sin$, $\cos$, $\tan$-এর মান লেখো।
4. **উল্টে দাও:** এগুলোর বিপরীত ভগ্নাংশই $\operatorname{cosec}$, $\sec$, $\cot$।
5. **যাচাই:** $\sin^2A+\cos^2A=1$ মেলে কি না দেখো।
:::

::: example উদাহরণ ৩
$\tan A=\dfrac43$ হলে, $A$ কোণের অন্যান্য ত্রিকোণমিতিক অনুপাতগুলো নির্ণয় করো।

::: sol
$\tan A=\dfrac{\text{বিপরীত বাহু}}{\text{সন্নিহিত বাহু}}=\dfrac43$। তাই এমন একটি সমকোণী $\triangle ABC$ আঁকি যার $\angle B=90^\circ$, $A$ কোণের বিপরীত বাহু $BC=4$ এবং সন্নিহিত বাহু $AB=3$।

::: fig চিত্র: $\tan A=\dfrac43$ অনুযায়ী আঁকা ত্রিভুজ
<svg viewBox="0 0 250 235" width="220" class="anim">
<polygon points="60.0,195.0 165.0,195.0 165.0,55.0" pathLength="1" class="fillA draw s1"/>
<path d="M154.0 195.0 v-11 h11" class="thin s1"/>
<path d="M 86.0 195.0 A 26 26 0 0 0 75.6 174.2" class="arc s1"/>
<text x="48.0" y="208.0" class="lbl s1" text-anchor="middle">A</text>
<text x="177.0" y="208.0" class="lbl s1" text-anchor="middle">B</text>
<text x="165.0" y="45.0" class="lbl s1" text-anchor="middle">C</text>
<text x="112.0" y="214.0" class="num s2" text-anchor="middle">3</text>
<text x="176.0" y="130.0" class="num s2" text-anchor="start">4</text>
<text x="102.0" y="118.0" class="num tB b s3" text-anchor="end">5</text>
</svg>
:::

পিথাগোরাসের উপপাদ্য থেকে অতিভুজ,
$$AC=\sqrt{BC^2+AB^2}=\sqrt{4^2+3^2}=\sqrt{25}=5$$

এখন সংজ্ঞা থেকে,
$$\begin{aligned}
\sin A&=\frac{BC}{AC}=\frac45, & \cos A&=\frac{AB}{AC}=\frac35, & \cot A&=\frac{AB}{BC}=\frac34, \\[4pt]
\operatorname{cosec}A&=\frac{AC}{BC}=\frac54, & \sec A&=\frac{AC}{AB}=\frac53
\end{aligned}$$

**যাচাই:** $\sin^2A+\cos^2A=\dfrac{16}{25}+\dfrac{9}{25}=1$, ঠিক আছে।

**উত্তর:** $\sin A=\dfrac45,\ \cos A=\dfrac35,\ \cot A=\dfrac34,\ \operatorname{cosec}A=\dfrac54,\ \sec A=\dfrac53$
:::
:::

ত্রিভুজ না এঁকে শুধু অভেদ দিয়েও একই কাজ করা যায়।

::: example অতিরিক্ত উদাহরণ: অভেদ দিয়ে মান নির্ণয়
$\theta$ সূক্ষ্মকোণ এবং $\cos\theta=\dfrac{7}{25}$ হলে, অভেদ ব্যবহার করে বাকি পাঁচটি অনুপাত নির্ণয় করো।

::: sol
অভেদ (i) থেকে,
$$\begin{aligned}
\sin^2\theta &= 1-\cos^2\theta \\[4pt]
&= 1-\left(\frac{7}{25}\right)^2 \\[4pt]
&= 1-\frac{49}{625} \\[4pt]
&= \frac{625-49}{625}=\frac{576}{625} \\[4pt]
\therefore\ \sin\theta &= \sqrt{\frac{576}{625}}=\frac{24}{25}
\end{aligned}$$

সূক্ষ্মকোণের $\sin\theta$ দুটি ধনাত্মক দৈর্ঘ্যের অনুপাত, তাই শুধু ধনাত্মক বর্গমূল নেওয়া হয়েছে। এবার,
$$\begin{aligned}
\tan\theta &= \frac{\sin\theta}{\cos\theta}=\frac{24}{25}\times\frac{25}{7}=\frac{24}{7} \\[4pt]
\cot\theta &= \frac{1}{\tan\theta}=\frac{7}{24} \\[4pt]
\sec\theta &= \frac{1}{\cos\theta}=\frac{25}{7} \\[4pt]
\operatorname{cosec}\theta &= \frac{1}{\sin\theta}=\frac{25}{24}
\end{aligned}$$

**উত্তর:** $\sin\theta=\dfrac{24}{25},\ \tan\theta=\dfrac{24}{7},\ \cot\theta=\dfrac{7}{24},\ \sec\theta=\dfrac{25}{7},\ \operatorname{cosec}\theta=\dfrac{25}{24}$
:::
:::

::: tip চেনা ত্রিভুজ মনে রাখো
$(3,4,5)$, $(5,12,13)$, $(8,15,17)$, $(7,24,25)$ ও $(20,21,29)$ — এই পাঁচ গুচ্ছ বাহু সমকোণী ত্রিভুজ গঠন করে। দুটি বাহু দেখলেই তৃতীয়টি অনুমান করে দ্রুত উত্তর মেলাতে পারবে; তবে খাতায় পিথাগোরাসের ধাপটি অবশ্যই লেখো।
:::

::: example উদাহরণ ৪
$ABC$ সমকোণী ত্রিভুজে $\angle B=90^\circ$ এবং $\tan A=1$। $2\sin A\cos A=1$ উক্তিটি সত্য কি না যাচাই করো।

::: sol
$\tan A=\dfrac{BC}{AB}=1$, অতএব $BC=AB$। ধরি, $BC=AB=a$, যেখানে $a>0$।

::: fig চিত্র: $\tan A=1$ হলে দুই ছোট বাহু সমান
<svg viewBox="0 0 250 215" width="180" class="anim">
<polygon points="55.0,175.0 180.0,175.0 180.0,50.0" pathLength="1" class="fillA draw s1"/>
<path d="M169.0 175.0 v-11 h11" class="thin s1"/>
<path d="M 83.0 175.0 A 28 28 0 0 0 74.8 155.2" class="arc s1"/>
<text x="43.0" y="188.0" class="lbl s1" text-anchor="middle">A</text>
<text x="192.0" y="188.0" class="lbl s1" text-anchor="middle">B</text>
<text x="180.0" y="40.0" class="lbl s1" text-anchor="middle">C</text>
<text x="118.0" y="194.0" class="lbl s2" text-anchor="middle">a</text>
<text x="191.0" y="118.0" class="lbl s2" text-anchor="start">a</text>
<text x="108.0" y="103.0" class="num tB b s3" text-anchor="end">√2<tspan font-style="italic"> a</tspan></text>
</svg>
:::

$$AC=\sqrt{AB^2+BC^2}=\sqrt{a^2+a^2}=\sqrt{2a^2}=\sqrt2\,a$$

$$\sin A=\frac{BC}{AC}=\frac{a}{\sqrt2\,a}=\frac{1}{\sqrt2}, \qquad \cos A=\frac{AB}{AC}=\frac{a}{\sqrt2\,a}=\frac{1}{\sqrt2}$$

$$\begin{aligned}
\text{বামপক্ষ} &= 2\sin A\cos A \\[4pt]
&= 2\cdot\frac{1}{\sqrt2}\cdot\frac{1}{\sqrt2} \\[4pt]
&= 2\cdot\frac12 \\[4pt]
&= 1=\text{ডানপক্ষ}
\end{aligned}$$

**উত্তর:** $2\sin A\cos A=1$ উক্তিটি সত্য।
:::
:::

::: warn এটি অভেদ নয়
$2\sin A\cos A=1$ সব কোণের জন্য সত্য নয়; এখানে মিলেছে $\tan A=1$ বলে। উদাহরণ ৩-এর কোণে $2\cdot\dfrac45\cdot\dfrac35=\dfrac{24}{25}$, যা $1$ নয়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৮০)
$ABC$ সমকোণী ত্রিভুজে $\angle C$ সমকোণ, $AB=29$ সেমি, $BC=21$ সেমি এবং $\angle ABC=\theta$ হলে, $\cos^2\theta-\sin^2\theta$ এর মান বের করো।

::: sol
::: fig চিত্র: $\angle C=90^\circ$, তাই অতিভুজ $AB$ (মাপ সেমি-তে)
<svg viewBox="0 0 280 225" width="240" class="anim">
<polygon points="60.0,180.0 207.0,180.0 207.0,40.0" pathLength="1" class="fillA draw s1"/>
<path d="M196.0 180.0 v-11 h11" class="thin s1"/>
<path d="M 88.0 180.0 A 28 28 0 0 0 80.3 160.7" class="arc s1"/>
<text x="48.0" y="193.0" class="lbl s1" text-anchor="middle">B</text>
<text x="219.0" y="193.0" class="lbl s1" text-anchor="middle">C</text>
<text x="207.0" y="30.0" class="lbl s1" text-anchor="middle">A</text>
<text x="98.0" y="171.0" class="lbl s1" text-anchor="middle">θ</text>
<text x="133.0" y="199.0" class="num s2" text-anchor="middle">21</text>
<text x="124.0" y="103.0" class="num s2" text-anchor="end">29</text>
<text x="217.0" y="115.0" class="num tB b s3" text-anchor="start">20</text>
</svg>
:::

$\angle C=90^\circ$, তাই $AB$ অতিভুজ। $\theta$ কোণটি $B$ বিন্দুতে, তাই এর সন্নিহিত বাহু $BC$ এবং বিপরীত বাহু $AC$।

$$\begin{aligned}
AC &= \sqrt{AB^2-BC^2} \\
&= \sqrt{29^2-21^2} \\
&= \sqrt{841-441} \\
&= \sqrt{400}=20 \text{ সেমি}
\end{aligned}$$

$\therefore\ \cos\theta=\dfrac{BC}{AB}=\dfrac{21}{29}$ এবং $\sin\theta=\dfrac{AC}{AB}=\dfrac{20}{29}$

$$\begin{aligned}
\cos^2\theta-\sin^2\theta &= \left(\frac{21}{29}\right)^2-\left(\frac{20}{29}\right)^2 \\[4pt]
&= \frac{441}{841}-\frac{400}{841} \\[4pt]
&= \frac{441-400}{841} \\[4pt]
&= \frac{41}{841}
\end{aligned}$$

**উত্তর:** $\dfrac{41}{841}$
:::
:::

::: tip অভেদ দিয়ে এক লাইনে
$\sin^2\theta=1-\cos^2\theta$ বসালে $\cos^2\theta-\sin^2\theta=2\cos^2\theta-1$। উপরের কাজটিতে শুধু $\cos\theta=\dfrac{21}{29}$ জানলেই $2\cdot\dfrac{441}{841}-1=\dfrac{882-841}{841}=\dfrac{41}{841}$; $AC$ বের করতেই হয় না।
:::
