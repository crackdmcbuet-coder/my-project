## ৯.৫ শূন্য ও সমকোণের অনুপাত, মানের ছক ও প্রয়োগ

এ পর্যন্ত $\theta$ ছিল সমকোণী ত্রিভুজের একটি সূক্ষ্মকোণ, অর্থাৎ $0^\circ<\theta<90^\circ$। কিন্তু ঠিক $0^\circ$ বা ঠিক $90^\circ$ হলে ত্রিভুজটাই আর থাকে না — বাহু দুটি একটির উপর আরেকটি পড়ে যায়। তাহলে $\sin 0^\circ$ বা $\cos 90^\circ$ বলতে কী বুঝব? উত্তর পেতে কোণটিকে একটু একটু করে $0^\circ$ বা $90^\circ$-এর দিকে নিয়ে গিয়ে দেখব, অনুপাতগুলো কোন মানের দিকে যাচ্ছে।

::: concept রেলগেটের দণ্ড দিয়ে ভাবো
রেলগেটের একটি দণ্ডের দৈর্ঘ্য $1$ একক। দণ্ডটি অতিভুজ $OP$, মাটি থেকে তার আগার উচ্চতা $PN$, আর মাটি বরাবর তার ছায়ার মতো অংশ $ON$। অতিভুজ $1$ বলে $\sin\theta=PN$ এবং $\cos\theta=ON$।

- দণ্ড **শোয়ানো** ($\theta=0^\circ$): উচ্চতা $0$, ভূমি পুরো $1$।
- দণ্ড **খাড়া** ($\theta=90^\circ$): উচ্চতা পুরো $1$, ভূমি $0$।

এই একটি ছবি মনে থাকলে $\sin$ ও $\cos$-এর প্রান্তের মান আর ভুল হবে না।
:::

### কোণ যখন $0^\circ$-এর দিকে যায়

$\triangle PON$-এ $\angle N=90^\circ$ এবং $\angle PON=\theta$। $ON$ স্থির রেখে $P$ বিন্দুকে $N$-এর দিকে নামাতে থাকো।

::: fig চিত্র: $\theta$ ছোট হতে থাকলে $PN$ (কমলা) শূন্যের দিকে যায়, $OP$ প্রায় $ON$-এর উপর শুয়ে পড়ে
<svg viewBox="0 0 600 190" width="560" class="anim">
<polygon points="24,135 94,135 94,35" class="fillA s1"/>
<line x1="94" y1="135" x2="94" y2="35" class="hl thick s1"/>
<path d="M 86 135 v-8 h8" class="thin s1"/>
<path d="M 46 135 A 22 22 0 0 0 36.6 117" class="arc s1"/>
<text x="20" y="151" class="lbl s1" text-anchor="middle">O</text>
<text x="94" y="151" class="lbl s1" text-anchor="middle">N</text>
<text x="101" y="35" class="lbl s1">P</text>
<text x="59" y="173" class="num s1" text-anchor="middle">θ = 55°</text>
<path d="M 142 135 L 212 35 L 212 80.3" class="thin dash s2"/>
<polygon points="142,135 212,135 212,80.3" class="fillA s2"/>
<line x1="212" y1="135" x2="212" y2="80.3" class="hl thick s2"/>
<path d="M 204 135 v-8 h8" class="thin s2"/>
<path d="M 164 135 A 22 22 0 0 0 159.3 121.5" class="arc s2"/>
<text x="138" y="151" class="lbl s2" text-anchor="middle">O</text>
<text x="212" y="151" class="lbl s2" text-anchor="middle">N</text>
<text x="219" y="84.3" class="lbl s2">P</text>
<text x="177" y="173" class="num s2" text-anchor="middle">θ = 38°</text>
<path d="M 260 135 L 330 35 L 330 109.5" class="thin dash s3"/>
<polygon points="260,135 330,135 330,109.5" class="fillA s3"/>
<line x1="330" y1="135" x2="330" y2="109.5" class="hl thick s3"/>
<path d="M 322 135 v-8 h8" class="thin s3"/>
<path d="M 294 135 A 34 34 0 0 0 291.9 123.4" class="arc s3"/>
<text x="256" y="151" class="lbl s3" text-anchor="middle">O</text>
<text x="330" y="151" class="lbl s3" text-anchor="middle">N</text>
<text x="337" y="113.5" class="lbl s3">P</text>
<text x="295" y="173" class="num s3" text-anchor="middle">θ = 20°</text>
<path d="M 378 135 L 448 35 L 448 123.9" class="thin dash s4"/>
<polygon points="378,135 448,135 448,123.9" class="fillA s4"/>
<line x1="448" y1="135" x2="448" y2="123.9" class="hl thick s4"/>
<path d="M 412 135 A 34 34 0 0 0 411.6 129.7" class="arc s4"/>
<text x="374" y="151" class="lbl s4" text-anchor="middle">O</text>
<text x="448" y="151" class="lbl s4" text-anchor="middle">N</text>
<text x="455" y="127.9" class="lbl s4">P</text>
<text x="413" y="173" class="num s4" text-anchor="middle">θ = 9°</text>
<path d="M 496 135 L 566 35 L 566 132.6" class="thin dash s5"/>
<polygon points="496,135 566,135 566,132.6" class="fillA s5"/>
<line x1="566" y1="135" x2="566" y2="132.6" class="hl thick s5"/>
<text x="492" y="151" class="lbl s5" text-anchor="middle">O</text>
<text x="566" y="151" class="lbl s5" text-anchor="middle">N</text>
<text x="574" y="130" class="lbl s5">P</text>
<text x="531" y="173" class="num s5" text-anchor="middle">θ = 2°</text>
</svg>
:::

ছবিতে দুটি ঘটনা একসঙ্গে ঘটছে:

- বিপরীত বাহু $PN$ ছোট হতে হতে প্রায় $0$ হচ্ছে, তাই $\sin\theta=\dfrac{PN}{OP}$ প্রায় $0$;
- অতিভুজ $OP$ আর সন্নিহিত বাহু $ON$ প্রায় সমান হচ্ছে, তাই $\cos\theta=\dfrac{ON}{OP}$ প্রায় $1$।

ক্যালকুলেটরের মানও একই কথা বলে (আসন্ন মান):

| $\theta$ | $\sin\theta$ | $\cos\theta$ | $\tan\theta$ | $\operatorname{cosec}\theta$ |
|---|---|---|---|---|
| $10^\circ$ | $0.1736$ | $0.9848$ | $0.1763$ | $5.76$ |
| $5^\circ$ | $0.0872$ | $0.9962$ | $0.0875$ | $11.47$ |
| $1^\circ$ | $0.0175$ | $0.9998$ | $0.0175$ | $57.30$ |

তাই $0^\circ$ কোণের ক্ষেত্রে ধরে নেওয়া হয়, কোণটির **আদি বাহু ও প্রান্তীয় বাহু একই রশ্মি**, এবং $\sin$ ও $\cos$-এর মান উপরের ধারার সঙ্গে মিলিয়ে স্থির করা হয়। বাকি অনুপাতগুলো আসে জানা সম্পর্ক $\tan\theta=\dfrac{\sin\theta}{\cos\theta}$, $\sec\theta=\dfrac{1}{\cos\theta}$ ইত্যাদি থেকে।

::: formula $0^\circ$ কোণের ত্রিকোণমিতিক অনুপাত
$$\sin0^\circ=0 \qquad\qquad \cos0^\circ=1$$
$$\tan0^\circ=\frac{\sin0^\circ}{\cos0^\circ}=\frac01=0 \qquad\qquad \sec0^\circ=\frac{1}{\cos0^\circ}=\frac11=1$$
$\operatorname{cosec}0^\circ=\dfrac{1}{\sin0^\circ}$ ও $\cot0^\circ=\dfrac{\cos0^\circ}{\sin0^\circ}$ — দুটিরই হরে $0$ আসে, তাই এরা **অসংজ্ঞায়িত**।
:::

::: concept “অসংজ্ঞায়িত” মানে কী?
$6\div2=3$, কারণ $2\times3=6$। তাহলে $\dfrac10$ যদি কোনো সংখ্যা $k$ হতো, তবে $0\times k=1$ হতে হতো। কিন্তু $0$ দিয়ে যা-ই গুণ করো, ফল $0$; তাই এমন কোনো $k$ নেই। উপরের ছকে $\operatorname{cosec}\theta$ দেখো: $\theta$ যত $0^\circ$-এর কাছে যায়, মান তত বড় হতে থাকে, কোনো নির্দিষ্ট সংখ্যায় থামে না।
:::

### কোণ যখন $90^\circ$-এর দিকে যায়

এবার $PN$ স্থির রেখে $O$ বিন্দুকে $N$-এর দিকে সরাও। $\theta$ বাড়তে বাড়তে $90^\circ$-এর কাছে চলে যায়।

::: fig চিত্র: $\theta$ বড় হতে থাকলে $ON$ (নীল) শূন্যের দিকে যায়, $OP$ প্রায় $PN$-এর সমান হয়
<svg viewBox="0 0 560 190" width="540" class="anim">
<polygon points="30,135 100,135 100,35" class="fillB s1"/>
<line x1="30" y1="135" x2="100" y2="135" class="aux thick s1"/>
<path d="M 93 135 v-7 h7" class="thin s1"/>
<path d="M 46 135 A 16 16 0 0 0 39.2 121.9" class="arc s1"/>
<text x="23" y="151" class="lbl s1" text-anchor="middle">O</text>
<text x="105" y="151" class="lbl s1" text-anchor="middle">N</text>
<text x="100" y="27" class="lbl s1" text-anchor="middle">P</text>
<text x="65" y="173" class="num s1" text-anchor="middle">θ = 55°</text>
<polygon points="175.6,135 212,135 212,35" class="fillB s2"/>
<line x1="175.6" y1="135" x2="212" y2="135" class="aux thick s2"/>
<path d="M 205 135 v-7 h7" class="thin s2"/>
<path d="M 191.6 135 A 16 16 0 0 0 181.1 120" class="arc s2"/>
<text x="168.6" y="151" class="lbl s2" text-anchor="middle">O</text>
<text x="217" y="151" class="lbl s2" text-anchor="middle">N</text>
<text x="212" y="27" class="lbl s2" text-anchor="middle">P</text>
<text x="202" y="173" class="num s2" text-anchor="middle">θ = 70°</text>
<polygon points="296.7,135 318,135 318,35" class="fillB s3"/>
<line x1="296.7" y1="135" x2="318" y2="135" class="aux thick s3"/>
<path d="M 311 135 v-7 h7" class="thin s3"/>
<text x="289.7" y="151" class="lbl s3" text-anchor="middle">O</text>
<text x="323" y="151" class="lbl s3" text-anchor="middle">N</text>
<text x="318" y="27" class="lbl s3" text-anchor="middle">P</text>
<text x="308" y="173" class="num s3" text-anchor="middle">θ = 78°</text>
<polygon points="409.5,135 420,135 420,35" class="fillB s4"/>
<line x1="409.5" y1="135" x2="420" y2="135" class="aux thick s4"/>
<text x="402.5" y="151" class="lbl s4" text-anchor="middle">O</text>
<text x="425" y="151" class="lbl s4" text-anchor="middle">N</text>
<text x="420" y="27" class="lbl s4" text-anchor="middle">P</text>
<text x="410" y="173" class="num s4" text-anchor="middle">θ = 84°</text>
<polygon points="518.3,135 520,135 520,35" class="fillB s5"/>
<line x1="518.3" y1="135" x2="520" y2="135" class="aux thick s5"/>
<text x="511.3" y="151" class="lbl s5" text-anchor="middle">O</text>
<text x="525" y="151" class="lbl s5" text-anchor="middle">N</text>
<text x="520" y="27" class="lbl s5" text-anchor="middle">P</text>
<text x="510" y="173" class="num s5" text-anchor="middle">θ = 89°</text>
</svg>
:::

- অতিভুজ $OP$ প্রায় $PN$-এর সমান হয়, তাই $\sin\theta=\dfrac{PN}{OP}$ প্রায় $1$;
- সন্নিহিত বাহু $ON$ প্রায় $0$ হয়, তাই $\cos\theta=\dfrac{ON}{OP}$ প্রায় $0$।

| $\theta$ | $\sin\theta$ | $\cos\theta$ | $\cot\theta$ | $\tan\theta$ |
|---|---|---|---|---|
| $80^\circ$ | $0.9848$ | $0.1736$ | $0.1763$ | $5.67$ |
| $85^\circ$ | $0.9962$ | $0.0872$ | $0.0875$ | $11.43$ |
| $89^\circ$ | $0.9998$ | $0.0175$ | $0.0175$ | $57.29$ |

::: formula $90^\circ$ কোণের ত্রিকোণমিতিক অনুপাত
$$\sin90^\circ=1 \qquad\qquad \cos90^\circ=0$$
$$\cot90^\circ=\frac{\cos90^\circ}{\sin90^\circ}=\frac01=0 \qquad\qquad \operatorname{cosec}90^\circ=\frac{1}{\sin90^\circ}=\frac11=1$$
$\tan90^\circ=\dfrac{\sin90^\circ}{\cos90^\circ}$ ও $\sec90^\circ=\dfrac{1}{\cos90^\circ}$ — হরে $0$ আসে, তাই এরা **অসংজ্ঞায়িত**।
:::

::: compare $0^\circ$ বনাম $90^\circ$
| বৈশিষ্ট্য | $0^\circ$ | $90^\circ$ |
|---|---|---|
| ত্রিভুজে কী ঘটে | $PN\to0$, $OP\to ON$ | $ON\to0$, $OP\to PN$ |
| মান $0$ | $\sin,\ \tan$ | $\cos,\ \cot$ |
| মান $1$ | $\cos,\ \sec$ | $\sin,\ \operatorname{cosec}$ |
| অসংজ্ঞায়িত | $\operatorname{cosec},\ \cot$ | $\sec,\ \tan$ |
:::

::: tip
পূরক কোণের সূত্র এখানেও মিলে যায়: $\sin90^\circ=\cos0^\circ=1$, $\cos90^\circ=\sin0^\circ=0$, $\cot90^\circ=\tan0^\circ=0$, $\operatorname{cosec}90^\circ=\sec0^\circ=1$। তাই $0^\circ$-এর মানগুলো জানলে $90^\circ$-এর মান আলাদা করে মুখস্থ করতে হয় না।
:::

::: example অতিরিক্ত উদাহরণ: প্রান্তের কোণের মান
(ক) $\sin90^\circ+\cos0^\circ-\tan0^\circ+\sec0^\circ\cdot\operatorname{cosec}90^\circ$ এর মান নির্ণয় করো।

(খ) $\theta=90^\circ$ হলে $\dfrac{1+\cos\theta}{\sin\theta}$ ও $\dfrac{\sin\theta}{\cos\theta}$ রাশি দুটির কোনটির মান আছে?

::: sol
**(ক)**
$$\begin{aligned}
\text{প্রদত্ত রাশি} &= 1+1-0+1\cdot1 \\
&= 3
\end{aligned}$$

**(খ)** $\theta=90^\circ$ বসালে প্রথম রাশি $=\dfrac{1+0}{1}=1$, অর্থাৎ মান আছে। দ্বিতীয় রাশিতে পাই $\dfrac{1}{0}$; হর $0$ বলে এর মান নেই, রাশিটি অসংজ্ঞায়িত।

**উত্তর:** (ক) $3$; (খ) প্রথমটির মান আছে, মান $1$; দ্বিতীয়টি অসংজ্ঞায়িত।
:::
:::

### পাঁচটি কোণের মান এক ছকে

$30^\circ$, $45^\circ$ ও $60^\circ$-এর মান আগের অংশে জ্যামিতি থেকে পেয়েছ। তার সঙ্গে $0^\circ$ ও $90^\circ$ জুড়ে দিলে পুরো ছকটি দাঁড়ায়:

::: formula বিশেষ কোণগুলোর ত্রিকোণমিতিক অনুপাতের ছক
| অনুপাত | $0^\circ$ | $30^\circ$ | $45^\circ$ | $60^\circ$ | $90^\circ$ |
|---|---|---|---|---|---|
| $\sin$ | $0$ | $\dfrac12$ | $\dfrac1{\sqrt2}$ | $\dfrac{\sqrt3}2$ | $1$ |
| $\cos$ | $1$ | $\dfrac{\sqrt3}2$ | $\dfrac1{\sqrt2}$ | $\dfrac12$ | $0$ |
| $\tan$ | $0$ | $\dfrac1{\sqrt3}$ | $1$ | $\sqrt3$ | অসংজ্ঞায়িত |
| $\cot$ | অসংজ্ঞায়িত | $\sqrt3$ | $1$ | $\dfrac1{\sqrt3}$ | $0$ |
| $\sec$ | $1$ | $\dfrac2{\sqrt3}$ | $\sqrt2$ | $2$ | অসংজ্ঞায়িত |
| $\operatorname{cosec}$ | অসংজ্ঞায়িত | $2$ | $\sqrt2$ | $\dfrac2{\sqrt3}$ | $1$ |
:::

নিচের ছবিতে $1$ একক ব্যাসার্ধের বৃত্তের চার ভাগের এক ভাগ আঁকা হয়েছে, কেন্দ্র $O$। চাপের উপরের বিন্দুটি $P$, আর $P$ থেকে ভূমির উপর লম্বের পাদবিন্দু $N$। ব্যাসার্ধ $OP$ ঘুরে পাঁচটি কোণে থামছে; বাঁ দিকের অক্ষে $\sin$-এর মান আর নিচের অক্ষে $\cos$-এর মান সরাসরি পড়া যায়।

::: fig চিত্র: একই ছবিতে পাঁচটি কোণের $\sin$ (উচ্চতা) ও $\cos$ (ভূমি)
<svg viewBox="0 0 380 354" width="380" class="anim">
<line x1="62" y1="300" x2="336" y2="300" class="axis"/>
<line x1="62" y1="300" x2="62" y2="30" class="axis"/>
<text x="36" y="324" class="lbl" text-anchor="middle">O</text>
<path d="M 302 300 A 240 240 0 0 0 62 60" pathLength="1" class="draw s1"/>
<line x1="62" y1="300" x2="302" y2="300" class="thick s2"/>
<circle cx="302" cy="300" r="3" class="dot s2"/>
<text x="323" y="296" class="num b s2" text-anchor="middle">0°</text>
<text x="55" y="304" class="num tB s2" text-anchor="end">0</text>
<text x="302" y="318" class="num tA s2" text-anchor="middle">1</text>
<line x1="62" y1="300" x2="269.8" y2="180" class="s3"/>
<line x1="269.8" y1="180" x2="269.8" y2="300" class="dash aux s3"/>
<line x1="269.8" y1="180" x2="62" y2="180" class="dash hl s3"/>
<circle cx="269.8" cy="180" r="3" class="dot s3"/>
<text x="284.6" y="175.5" class="num b s3" text-anchor="middle">30°</text>
<text x="55" y="184" class="num tB s3" text-anchor="end">1/2</text>
<text x="269.8" y="318" class="num tA s3" text-anchor="middle">√3/2</text>
<line x1="62" y1="300" x2="231.7" y2="130.3" class="s4"/>
<line x1="231.7" y1="130.3" x2="231.7" y2="300" class="dash aux s4"/>
<line x1="231.7" y1="130.3" x2="62" y2="130.3" class="dash hl s4"/>
<circle cx="231.7" cy="130.3" r="3" class="dot s4"/>
<text x="243.7" y="122.3" class="num b s4" text-anchor="middle">45°</text>
<text x="55" y="134.3" class="num tB s4" text-anchor="end">1/√2</text>
<text x="231.7" y="318" class="num tA s4" text-anchor="middle">1/√2</text>
<line x1="62" y1="300" x2="182" y2="92.2" class="s5"/>
<line x1="182" y1="92.2" x2="182" y2="300" class="dash aux s5"/>
<line x1="182" y1="92.2" x2="62" y2="92.2" class="dash hl s5"/>
<circle cx="182" cy="92.2" r="3" class="dot s5"/>
<text x="190.5" y="81.4" class="num b s5" text-anchor="middle">60°</text>
<text x="55" y="96.2" class="num tB s5" text-anchor="end">√3/2</text>
<text x="182" y="318" class="num tA s5" text-anchor="middle">1/2</text>
<line x1="62" y1="300" x2="62" y2="60" class="thick s6"/>
<circle cx="62" cy="60" r="3" class="dot s6"/>
<text x="78" y="49" class="num b s6" text-anchor="middle">90°</text>
<text x="55" y="64" class="num tB s6" text-anchor="end">1</text>
<text x="62" y="318" class="num tA s6" text-anchor="middle">0</text>
<line x1="62" y1="300" x2="302" y2="300" transform="rotate(-30 62 300)" class="sD thick"><animateTransform attributeName="transform" type="rotate" values="0 62 300;-90 62 300;0 62 300" dur="10s" repeatCount="indefinite"/></line>
<text x="182.0" y="342" class="bn tA" text-anchor="middle">ভূমি ON = cos θ</text>
<text x="8" y="14" class="bn tB">উচ্চতা PN = sin θ</text>
</svg>
:::

::: cards ছক থেকে যা চোখে পড়ে
- **বাড়ে**
  $0^\circ$ থেকে $90^\circ$-এর দিকে গেলে $\sin$, $\tan$, $\sec$-এর মান বাড়ে।
- **কমে**
  $\cos$, $\cot$, $\operatorname{cosec}$ — যাদের নামের শুরুতে “কো”, তাদের মান কমে।
- **উল্টো সারি**
  $\sin$-এর সারি উল্টো দিক থেকে পড়লে $\cos$-এর সারি। $\tan$–$\cot$ এবং $\sec$–$\operatorname{cosec}$ জোড়াতেও তাই।
- **সীমা**
  $\sin$ ও $\cos$ কখনো $1$-এর বেশি নয়; $\sec$ ও $\operatorname{cosec}$ কখনো $1$-এর কম নয়।
:::

### ছক মনে রাখার সহজ উপায়

$\sin$-এর জন্য কোণের ক্রমে $0,1,2,3,4$ লেখো। প্রতিটিকে $4$ দিয়ে ভাগ করে বর্গমূল নাও:

| কোণ | $0^\circ$ | $30^\circ$ | $45^\circ$ | $60^\circ$ | $90^\circ$ |
|---|---|---|---|---|---|
| সংখ্যা | $0$ | $1$ | $2$ | $3$ | $4$ |
| বর্গমূল | $\sqrt{\dfrac04}$ | $\sqrt{\dfrac14}$ | $\sqrt{\dfrac24}$ | $\sqrt{\dfrac34}$ | $\sqrt{\dfrac44}$ |
| $\sin$-এর মান | $0$ | $\dfrac12$ | $\dfrac1{\sqrt2}$ | $\dfrac{\sqrt3}2$ | $1$ |

বাকি তিনটিও একই কৌশলে:

::: cards চারটি অনুপাতের সংখ্যা-সারি
- **$\sin$: $0,1,2,3,4$**
  $4$ দিয়ে ভাগ, তারপর বর্গমূল। পাঁচটি কোণের মানই পাওয়া যায়, $0^\circ$ থেকে শুরু।
- **$\cos$: $4,3,2,1,0$**
  $4$ দিয়ে ভাগ, তারপর বর্গমূল। পাঁচটি কোণের মানই পাওয়া যায়, $0^\circ$ থেকে শুরু।
- **$\tan$: $0,1,3,9$**
  $3$ দিয়ে ভাগ, তারপর বর্গমূল। কোণ $0^\circ,30^\circ,45^\circ,60^\circ$; $\tan90^\circ$ সংজ্ঞায়িত নয়।
- **$\cot$: $9,3,1,0$**
  $3$ দিয়ে ভাগ, তারপর বর্গমূল। কোণ $30^\circ,45^\circ,60^\circ,90^\circ$; $\cot0^\circ$ সংজ্ঞায়িত নয়।
:::

যেমন, $\tan60^\circ=\sqrt{\dfrac93}=\sqrt3$ এবং $\cot60^\circ=\sqrt{\dfrac13}=\dfrac1{\sqrt3}$।

::: tip পরীক্ষার হলে
খাতার কোনায় শুধু $\sin$-এর সারিটি লেখো। উল্টে লিখলে $\cos$; $\sin$-কে $\cos$ দিয়ে ভাগ করলে $\tan$; আর $\cos$, $\sin$, $\tan$-এর মান উল্টে দিলে যথাক্রমে $\sec$, $\operatorname{cosec}$, $\cot$ (হরে $0$ এলে লেখো “অসংজ্ঞায়িত”; $\cot90^\circ=0$)। এক মিনিটেই পুরো ছক তৈরি।
:::
