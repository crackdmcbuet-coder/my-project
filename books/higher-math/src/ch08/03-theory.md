## ৮.৩ রেডিয়ান পরিমাপের প্রয়োগ

ডিগ্রি ও রেডিয়ানের সম্পর্ক এবং $s=r\theta$ সূত্রটি জানা হয়ে গেছে। এবার এ দুটি দিয়ে তিন ধরনের কাজ করব: এককের রূপান্তর, কোণের বৃত্তীয় মান নির্ণয় এবং বৃত্তচাপ দিয়ে দূরত্ব, গতিবেগ ও উচ্চতা মাপা।

::: formula $\pi$ এর মান ও ‘প্রায়’ লেখার নিয়ম
- এই অংশের সব উদাহরণ ও অনুশীলনীর সমস্যায় $\pi$ এর আসন্ন মান চার দশমিক স্থান পর্যন্ত নিতে হবে: $\pi=3.1416$।
- $\pi$ এর এই আসন্ন মান বসালে উত্তরের পাশে অবশ্যই **‘প্রায়’** লিখতে হবে।
- উত্তরে $\pi$ অক্ষর হিসেবেই থাকলে (যেমন $\dfrac{\pi}{4}$) মানটি সঠিক; সেখানে ‘প্রায়’ লাগে না।
:::

::: tip
$3.1416$ বসাবে একেবারে শেষ ধাপে। আগে $\pi$ রেখে কাটাকাটি করলে হিসাব ছোট থাকে, আসন্ন মানের ভুলও জমে না।
:::

### একক রূপান্তর: ডিগ্রি-মিনিট-সেকেন্ড ও রেডিয়ান

::: concept ঘড়ির সময়ের মতো ভাবো
$1$ ঘণ্টা $30$ মিনিট মানে $1.5$ ঘণ্টা, কারণ $30$ মিনিটকে $60$ দিয়ে ভাগ করলে $0.5$ ঘণ্টা হয়। কোণেও একই নিয়ম: $1^\circ=60'$ এবং $1'=60''$। তাই $1^\circ30'=1.5^\circ$। রেডিয়ানে যেতে হলে আগে পুরো কোণটিকে শুধু ডিগ্রিতে আনতে হয়, তারপর $\dfrac{\pi}{180}$ দিয়ে গুণ।
:::

::: formula রূপান্তরের দুটি সম্পর্ক
$$1^\circ=\left(\frac{\pi}{180}\right)^c \qquad\qquad 1^c=\left(\frac{180}{\pi}\right)^\circ$$
দুটিই এসেছে $180^\circ=\pi^c$ থেকে: একবার দুই পাশকে $180$ দিয়ে, আরেকবার $\pi$ দিয়ে ভাগ করে।
:::

::: fig চিত্র: একক বদলের মই
<svg viewBox="0 0 550 162" width="540" class="anim">
<rect x="10" y="62" width="92" height="40" rx="8" class="fillA sA s1"/>
<text x="56" y="88" class="bn b tA s1" text-anchor="middle">সেকেন্ড</text>
<rect x="156" y="62" width="92" height="40" rx="8" class="fillD sD s2"/>
<text x="202" y="88" class="bn b tD s2" text-anchor="middle">মিনিট</text>
<rect x="302" y="62" width="92" height="40" rx="8" class="fillB sB s3"/>
<text x="348" y="88" class="bn b tB s3" text-anchor="middle">ডিগ্রি</text>
<rect x="448" y="62" width="92" height="40" rx="8" class="fillC sC s4"/>
<text x="494" y="88" class="bn b tC s4" text-anchor="middle">রেডিয়ান</text>
<line x1="106" y1="72" x2="152" y2="72" class="arrow sA s2"/>
<text x="129" y="54" class="num tA s2" text-anchor="middle">÷ 60</text>
<line x1="152" y1="92" x2="106" y2="92" class="arrow sB s7"/>
<text x="129" y="120" class="num tB s7" text-anchor="middle">× 60</text>
<line x1="252" y1="72" x2="298" y2="72" class="arrow sA s3"/>
<text x="275" y="54" class="num tA s3" text-anchor="middle">÷ 60</text>
<line x1="298" y1="92" x2="252" y2="92" class="arrow sB s6"/>
<text x="275" y="120" class="num tB s6" text-anchor="middle">× 60</text>
<line x1="398" y1="72" x2="444" y2="72" class="arrow sA s4"/>
<text x="421" y="54" class="num tA s4" text-anchor="middle">× π/180</text>
<line x1="444" y1="92" x2="398" y2="92" class="arrow sB s5"/>
<text x="421" y="120" class="num tB s5" text-anchor="middle">× 180/π</text>
<text x="275" y="24" class="bn tA s4" text-anchor="middle">উপরের তীর: রেডিয়ানে যাওয়া</text>
<text x="275" y="150" class="bn tB s5" text-anchor="middle">নিচের তীর: ডিগ্রি, মিনিট, সেকেন্ডে ফেরা</text>
</svg>
:::

::: steps ডিগ্রি-মিনিট-সেকেন্ড থেকে রেডিয়ান
1. **সেকেন্ডকে মিনিট করো:** সেকেন্ডকে $60$ দিয়ে ভাগ করে মিনিটের সাথে যোগ করো।
2. **মিনিটকে ডিগ্রি করো:** মোট মিনিটকে $60$ দিয়ে ভাগ করে ডিগ্রির সাথে যোগ করো।
3. **রেডিয়ান করো:** মোট ডিগ্রিকে $\dfrac{\pi}{180}$ দিয়ে গুণ করো।
4. **মান বসাও:** দশমিকে উত্তর চাইলে $\pi=3.1416$ বসিয়ে ‘প্রায়’ লেখো।
:::

::: steps রেডিয়ান থেকে ডিগ্রি-মিনিট-সেকেন্ড
1. **ডিগ্রি করো:** রেডিয়ানকে $\dfrac{180}{\pi}$ দিয়ে গুণ করো। পূর্ণ অংশটি ডিগ্রি।
2. **মিনিট বের করো:** ডিগ্রির ভগ্নাংশটুকুকে $60$ দিয়ে গুণ করো। পূর্ণ অংশটি মিনিট।
3. **সেকেন্ড বের করো:** মিনিটের ভগ্নাংশটুকুকে আবার $60$ দিয়ে গুণ করো। এটিই সেকেন্ড।
:::

::: example উদাহরণ ৩
(ক) $30^\circ12'36''$ কে রেডিয়ানে প্রকাশ করো।

(খ) $\dfrac{3\pi}{13}$ রেডিয়ানকে ডিগ্রি, মিনিট ও সেকেন্ডে প্রকাশ করো।

::: sol
**(ক)** প্রথমে সেকেন্ডকে মিনিটে আনি:
$$12'36''=\left(12+\frac{36}{60}\right)'=\left(12+\frac35\right)'=\left(\frac{63}{5}\right)'$$
এবার মিনিটকে ডিগ্রিতে আনি:
$$\left(\frac{63}{5}\right)'=\left(\frac{63}{5\times60}\right)^\circ=\left(\frac{21}{100}\right)^\circ$$
অতএব পুরো কোণটি
$$30^\circ12'36''=\left(30+\frac{21}{100}\right)^\circ=\left(\frac{3021}{100}\right)^\circ$$
এখন $1^\circ=\left(\dfrac{\pi}{180}\right)^c$ ব্যবহার করে,
$$\begin{aligned}
\left(\frac{3021}{100}\right)^\circ &= \frac{3021}{100}\times\frac{\pi}{180}\text{ রেডিয়ান} \\[5pt]
&= \frac{3021\times3.1416}{18000}\text{ রেডিয়ান (প্রায়)} \\[5pt]
&= 0.5273\text{ রেডিয়ান (প্রায়)}
\end{aligned}$$

**(খ)** $1^c=\left(\dfrac{180}{\pi}\right)^\circ$ ব্যবহার করে,
$$\frac{3\pi}{13}\text{ রেডিয়ান}=\left(\frac{3\pi}{13}\times\frac{180}{\pi}\right)^\circ=\left(\frac{540}{13}\right)^\circ=\left(41\frac{7}{13}\right)^\circ$$
ডিগ্রির ভগ্নাংশ থেকে মিনিট:
$$\left(\frac{7}{13}\right)^\circ=\left(\frac{7\times60}{13}\right)'=\left(\frac{420}{13}\right)'=\left(32\frac{4}{13}\right)'$$
মিনিটের ভগ্নাংশ থেকে সেকেন্ড:
$$\left(\frac{4}{13}\right)'=\left(\frac{4\times60}{13}\right)''=\left(\frac{240}{13}\right)''=18.46''\text{ (প্রায়)}$$

**উত্তর:** (ক) $0.5273$ রেডিয়ান (প্রায়); (খ) $41^\circ32'18.46''$ (প্রায়)
:::
:::

(খ)-তে $\pi$ কাটা গেছে, তাই $3.1416$ বসাতে হয়নি। কেবল সেকেন্ডের দশমিক মানটি আসন্ন। কিন্তু রেডিয়ানের মান সাধারণ দশমিক সংখ্যা হলে $\pi$ কাটা যায় না। নিচের উদাহরণটি সেই রকম।

::: example অতিরিক্ত উদাহরণ: $\pi$ ছাড়া রেডিয়ান মান
$0.5$ রেডিয়ানকে ডিগ্রি, মিনিট ও সেকেন্ডে প্রকাশ করো।

::: sol
$$0.5\text{ রেডিয়ান}=\left(0.5\times\frac{180}{\pi}\right)^\circ=\left(\frac{90}{3.1416}\right)^\circ=28.6478^\circ\text{ (প্রায়)}$$
মিনিট: $0.6478\times60=38.868$, অর্থাৎ $38'$ এবং বাকি $0.868'$।

সেকেন্ড: $0.868\times60=52.08$, অর্থাৎ $52''$ (প্রায়)।

**উত্তর:** $28^\circ38'52''$ (প্রায়)
:::
:::

::: warn
- $30^\circ12'$ মানে $30.12^\circ$ **নয়**। $12'=\left(\dfrac{12}{60}\right)^\circ=0.2^\circ$, তাই কোণটি $30.2^\circ$।
- কোন ভগ্নাংশ দিয়ে গুণ করবে তা গুলিয়ে গেলে মনে রাখো: রেডিয়ানে **যেতে** $\pi$ উপরে $\left(\dfrac{\pi}{180}\right)$, রেডিয়ান **থেকে ফিরতে** $\pi$ নিচে $\left(\dfrac{180}{\pi}\right)$।
:::

### ত্রিভুজের কোণের বৃত্তীয় মান

ত্রিভুজের তিন কোণের সমষ্টি দুই সমকোণ, অর্থাৎ $180^\circ=\pi^c$। কোণগুলোর অনুপাত দেওয়া থাকলে শুরু থেকেই রেডিয়ানে হিসাব করা যায়; ডিগ্রিতে গিয়ে আবার ফেরার দরকার হয় না।

::: example উদাহরণ ৪
একটি ত্রিভুজের কোণ তিনটির অনুপাত $3:4:5$। কোণ তিনটির বৃত্তীয় মান কত?

::: sol
::: fig চিত্র: কোণ তিনটির অনুপাত $3:4:5$
<svg viewBox="0 0 320 235" width="290" class="anim">
<polygon points="50,195 270,195 189.5,55.5" class="fillA s1"/>
<text x="38" y="207" class="lbl s1" text-anchor="middle">A</text>
<text x="282" y="207" class="lbl s1" text-anchor="middle">B</text>
<text x="189.5" y="45.5" class="lbl s1" text-anchor="middle">C</text>
<path d="M 80.0 195.0 A 30 30 0 0 0 71.2 173.8" pathLength="1" class="draw arc s2"/>
<path d="M 257.0 172.5 A 26 26 0 0 0 244.0 195.0" pathLength="1" class="draw arc s3"/>
<path d="M 173.9 71.1 A 22 22 0 0 0 200.5 74.6" pathLength="1" class="draw arc s4"/>
<text x="100" y="181" class="lbl s2" text-anchor="middle">3x</text>
<text x="228" y="181" class="lbl s3" text-anchor="middle">4x</text>
<text x="187.5" y="97.5" class="lbl s4" text-anchor="middle">5x</text>
<text x="80" y="221" class="num tB s5" text-anchor="middle">π/4</text>
<text x="244" y="221" class="num tB s5" text-anchor="middle">π/3</text>
<text x="207.5" y="57.5" class="num tB s5" text-anchor="start">5π/12</text>
</svg>
:::

ধরি, কোণ তিনটি $3x$, $4x$ ও $5x$ রেডিয়ান। ত্রিভুজের তিন কোণের সমষ্টি $\pi$ রেডিয়ান, তাই
$$\begin{aligned}
3x+4x+5x&=\pi \\[5pt]
\text{বা, } 12x&=\pi \\[5pt]
\therefore x&=\frac{\pi}{12}
\end{aligned}$$
অতএব কোণ তিনটি
$$3x=\frac{3\pi}{12}=\frac{\pi}{4},\qquad 4x=\frac{4\pi}{12}=\frac{\pi}{3},\qquad 5x=\frac{5\pi}{12}$$

**যাচাই:** $\dfrac{\pi}{4}+\dfrac{\pi}{3}+\dfrac{5\pi}{12}=\dfrac{3\pi+4\pi+5\pi}{12}=\pi$। ডিগ্রিতে কোণগুলো $45^\circ,\ 60^\circ,\ 75^\circ$; সমষ্টি $180^\circ$।

**উত্তর:** $\dfrac{\pi}{4},\ \dfrac{\pi}{3},\ \dfrac{5\pi}{12}$
:::
:::

### চাকার ঘূর্ণন ও অতিক্রান্ত দূরত্ব

::: concept চাকা একবার ঘুরলে কত দূর যায়?
চাকার গায়ে এক জায়গায় ভেজা রঙের ফোঁটা দাও। চাকা না পিছলে গড়ালে রাস্তায় পরপর দুটি দাগ পড়বে ঠিক একবার পুরো ঘোরার পর। দুই দাগের দূরত্ব চাকার পরিধির সমান, কারণ এর মধ্যে পরিধির প্রতিটি বিন্দু একবার করে রাস্তা ছুঁয়েছে।
:::

::: fig চিত্র: একবার ঘুরলে চাকা পরিধির সমান পথ যায়
<svg viewBox="0 0 360 170" width="340" class="anim">
<line x1="15" y1="120" x2="345" y2="120" class="axis"/>
<circle cx="60" cy="86" r="34" class="fillA"/>
<line x1="60" y1="86" x2="60" y2="120" class="aux s1"/>
<text x="69" y="107" class="lbl s1" text-anchor="middle">r</text>
<circle cx="60" cy="120" r="3" class="dot"/>
<line x1="102" y1="86" x2="231.60000000000002" y2="86" class="arrow sB s2"/>
<text x="166.8" y="76" class="bn tB s2" text-anchor="middle">1 বার ঘুরল</text>
<circle cx="273.6" cy="86" r="34" class="fillB s3"/>
<circle cx="273.6" cy="120" r="3" class="dot s3"/>
<line x1="273.6" y1="86" x2="273.6" y2="120" class="aux s3"/>
<line x1="60" y1="138" x2="273.6" y2="138" class="arrow2 hl s4"/>
<text x="166.8" y="158" class="bn s4" text-anchor="middle">অতিক্রান্ত দূরত্ব = পরিধি = 2πr</text>
</svg>
:::

::: formula চাকার দূরত্বের সূত্র
$r$ ব্যাসার্ধের চাকা $n$ বার ঘুরলে অতিক্রান্ত দূরত্ব
$$d=n\times2\pi r \qquad\Rightarrow\qquad r=\frac{d}{2\pi n}$$
এটি $s=r\theta$ এরই রূপ: $n$ বার ঘোরা মানে চাকা মোট $\theta=2\pi n$ রেডিয়ান ঘুরেছে।
:::

::: example উদাহরণ ৫
একটি চাকা $1.75$ কিলোমিটার পথ যেতে $40$ বার ঘোরে। চাকাটির ব্যাসার্ধ কত?

::: sol
ধরি, চাকার ব্যাসার্ধ $r$ মিটার। তাহলে পরিধি $2\pi r$ মিটার।

মোট দূরত্ব $=1.75$ কিমি $=1.75\times1000$ মিটার $=1750$ মিটার।

$40$ বার ঘুরে যায় $40\times2\pi r=80\pi r$ মিটার। প্রশ্নমতে,
$$\begin{aligned}
80\pi r&=1750 \\[5pt]
\text{বা, } r&=\frac{1750}{80\pi}=\frac{1750}{80\times3.1416} \\[5pt]
&=\frac{1750}{251.328}=6.963\text{ (প্রায়)}
\end{aligned}$$

**উত্তর:** চাকার ব্যাসার্ধ $6.963$ মিটার (প্রায়)
:::
:::

### $s=r\theta$ দিয়ে দূরত্ব, কোণ, গতিবেগ ও উচ্চতা

::: formula এক সূত্র, তিন রূপ
$r$ ব্যাসার্ধের বৃত্তে $s$ দৈর্ঘ্যের চাপ কেন্দ্রে $\theta$ রেডিয়ান কোণ উৎপন্ন করলে
$$s=r\theta \qquad\qquad \theta=\frac{s}{r} \qquad\qquad r=\frac{s}{\theta}$$
**শর্ত:** $\theta$ অবশ্যই **রেডিয়ানে** এবং $s$ ও $r$ একই দৈর্ঘ্যের এককে হতে হবে।
:::

::: compare কোন সমস্যায় কোনটি $r$, $\theta$ ও $s$
| সমস্যা | $r$ | $\theta$ | $s$ |
|---|---|---|---|
| পৃথিবীর উপর দুই স্থানের দূরত্ব | পৃথিবীর ব্যাসার্ধ | পৃথিবীর কেন্দ্রে উৎপন্ন কোণ | স্থান দুটির দূরত্ব |
| বৃত্তাকার পথে গতিবেগ | পথের ব্যাসার্ধ (ব্যাসের অর্ধেক) | কেন্দ্রে উৎপন্ন কোণ | অতিক্রান্ত পথ; এরপর সময় দিয়ে ভাগ |
| দূরের পাহাড়ের উচ্চতা | পাহাড় পর্যন্ত দূরত্ব | চোখের বিন্দুতে উৎপন্ন কোণ | উচ্চতা (প্রায়) |
:::

::: steps $s=r\theta$ এর সমস্যা সমাধানের ধাপ
1. **ছবি আঁকো:** কেন্দ্র $O$, ব্যাসার্ধ ও চাপ চিহ্নিত করে কোনটি জানা, কোনটি অজানা লেখো।
2. **ব্যাসার্ধ দেখো:** ব্যাস দেওয়া থাকলে অর্ধেক করো; একক মেলাও।
3. **কোণ রেডিয়ানে নাও:** ডিগ্রিকে $\dfrac{\pi}{180}$ দিয়ে গুণ করো; মিনিট থাকলে আগে $60$ দিয়ে ভাগ।
4. **সূত্র বসাও:** অজানা রাশি অনুযায়ী $s=r\theta$, $\theta=\dfrac sr$ বা $r=\dfrac s\theta$ নাও।
5. **শেষ করো:** $\pi=3.1416$ বসিয়ে একক ও ‘প্রায়’ সহ উত্তর লেখো।
:::

::: example উদাহরণ ৬
পৃথিবীর ব্যাসার্ধ $6440$ কিলোমিটার। ঢাকা ও জামালপুর পৃথিবীর কেন্দ্রে $2^\circ$ কোণ উৎপন্ন করে। স্থান দুটির দূরত্ব কত?

::: sol
এখানে $r=6440$ কিমি এবং
$$\theta=2^\circ=2\times\frac{\pi}{180}\text{ রেডিয়ান}=\frac{\pi}{90}\text{ রেডিয়ান}$$

::: fig চিত্র: ঢাকা ও জামালপুরের দূরত্ব একটি বৃত্তচাপ (বোঝার জন্য কোণটি বড়ো করে আঁকা)
<svg viewBox="0 0 300 295" width="240" class="anim">
<circle cx="150" cy="160" r="125" class="fillA"/>
<circle cx="150" cy="160" r="2.5" class="dot"/>
<text x="138" y="174" class="lbl" text-anchor="middle">O</text>
<line x1="150" y1="160" x2="208.7" y2="49.6" pathLength="1" class="draw s1"/>
<line x1="150" y1="160" x2="154.4" y2="35.1" pathLength="1" class="draw s1"/>
<circle cx="208.7" cy="49.6" r="3" class="dot s1"/>
<circle cx="154.4" cy="35.1" r="3" class="dot s1"/>
<text x="218.7" y="43.6" class="bn s1" text-anchor="start">ঢাকা</text>
<text x="146.4" y="25.1" class="bn s1" text-anchor="end">জামালপুর</text>
<path d="M 168.8 124.7 A 40 40 0 0 0 151.4 120.0" pathLength="1" class="draw arc s2"/>
<text x="165.0" y="108.0" class="num s2" text-anchor="middle">2°</text>
<text x="195.8" y="104.4" class="lbl s2" text-anchor="middle">r</text>
<text x="150" y="210" class="bn s2" text-anchor="middle">r = 6440 কিমি</text>
<path d="M 208.7 49.6 A 125 125 0 0 0 154.4 35.1" pathLength="1" class="draw hl thick s3"/>
<text x="187.7" y="26.7" class="lbl tB s3" text-anchor="middle">s</text>
</svg>
:::

ভূপৃষ্ঠ বরাবর দূরত্বটিই চাপের দৈর্ঘ্য $s$। অতএব
$$\begin{aligned}
s=r\theta&=6440\times\frac{\pi}{90}=\frac{644\pi}{9} \\[5pt]
&=\frac{644\times3.1416}{9}=224.8\text{ (প্রায়)}
\end{aligned}$$

**উত্তর:** ঢাকা ও জামালপুরের দূরত্ব $224.8$ কিমি (প্রায়)
:::
:::

::: example উদাহরণ ৭
একটি বৃত্তের ব্যাসার্ধ $7$ সেমি। বৃত্তটির $11$ সেমি দীর্ঘ চাপ কেন্দ্রে কত কোণ উৎপন্ন করে?

::: sol
::: fig চিত্র: চাপ $AB=11$ সেমি, ব্যাসার্ধ $OB=7$ সেমি
<svg viewBox="0 0 290 245" width="270" class="anim">
<circle cx="140" cy="130" r="100"/>
<circle cx="140" cy="130" r="2.5" class="dot"/>
<text x="130" y="146" class="lbl" text-anchor="middle">O</text>
<text x="26" y="135" class="lbl" text-anchor="middle">C</text>
<line x1="140" y1="130" x2="240.0" y2="130.0" pathLength="1" class="draw s1"/>
<text x="253.0" y="135.0" class="lbl s1" text-anchor="middle">B</text>
<text x="190" y="150" class="bn s1" text-anchor="middle">7 সেমি</text>
<path d="M 240.0 130.0 A 100 100 0 0 0 139.9 30.0" pathLength="1" class="draw hl thick s2"/>
<text x="220" y="52" class="bn tB s2" text-anchor="start">11 সেমি</text>
<line x1="140" y1="130" x2="139.9" y2="30.0" pathLength="1" class="draw s3"/>
<text x="139.9" y="21.0" class="lbl s3" text-anchor="middle">A</text>
<path d="M 166.0 130.0 A 26 26 0 0 0 140.0 104.0" pathLength="1" class="draw arc s4"/>
<text x="170" y="106" class="lbl s4" text-anchor="middle">θ</text>
</svg>
:::

ধরি, $ABC$ বৃত্তের কেন্দ্র $O$, ব্যাসার্ধ $r=OB=7$ সেমি, চাপ $AB=s=11$ সেমি এবং কেন্দ্রস্থ কোণ $\angle AOB=\theta$।
$$\begin{aligned}
s&=r\theta \\[5pt]
\text{বা, }\theta&=\frac{s}{r}=\frac{11}{7} \\[5pt]
&=1.57\text{ (প্রায়)}
\end{aligned}$$

**উত্তর:** কেন্দ্রস্থ কোণ $1.57$ রেডিয়ান (প্রায়)
:::
:::

::: tip
$\theta=\dfrac sr$ থেকে পাওয়া মান সরাসরি **রেডিয়ানে** আসে; পাশে ডিগ্রি চিহ্ন দিও না। আন্দাজে মেলাও: $\dfrac{\pi}{2}=1.5708$ (প্রায়), তাই $1.57$ রেডিয়ান প্রায় এক সমকোণ। ছবিতেও তাই দেখা যাচ্ছে।
:::

::: example উদাহরণ ৮
এহসান সাইকেলে চড়ে বৃত্তাকার পথে $10$ সেকেন্ডে একটি বৃত্তচাপ অতিক্রম করে। চাপটি কেন্দ্রে $28^\circ$ কোণ উৎপন্ন করে এবং বৃত্তের ব্যাস $180$ মিটার। এহসানের গতিবেগ নির্ণয় করো।

::: sol
::: fig চিত্র: এহসান $B$ থেকে $A$ বিন্দুতে যায়
<svg viewBox="0 0 385 245" width="350" class="anim">
<circle cx="140" cy="130" r="100"/>
<circle cx="140" cy="130" r="2.5" class="dot"/>
<text x="140" y="120" class="lbl" text-anchor="middle">O</text>
<line x1="40" y1="130" x2="240.0" y2="130.0" pathLength="1" class="draw s1"/>
<text x="26" y="135" class="lbl s1" text-anchor="middle">C</text>
<text x="253.0" y="138.0" class="lbl s1" text-anchor="middle">B</text>
<text x="140" y="152" class="bn s1" text-anchor="middle">ব্যাস 180 মি</text>
<line x1="140" y1="130" x2="228.3" y2="83.1" pathLength="1" class="draw s2"/>
<text x="238.3" y="77.1" class="lbl s2" text-anchor="middle">A</text>
<path d="M 178.0 130.0 A 38 38 0 0 0 173.6 112.2" pathLength="1" class="draw arc s3"/>
<text x="194.3" y="121.5" class="num s3" text-anchor="middle">28°</text>
<path d="M 240.0 130.0 A 100 100 0 0 0 228.3 83.1" pathLength="1" class="draw hl thick s4"/>
<text x="248.7" y="107.9" class="bn tB s4" text-anchor="start">s মি (10 সেকেন্ডে)</text>
<circle cx="240.0" cy="130.0" r="4.5" class="fillB sB s4"><animateMotion dur="4s" repeatCount="indefinite" path="M 0 0 A 100 100 0 0 0 -11.7 -46.9"/></circle>
</svg>
:::

ধরি, এহসান $B$ বিন্দু থেকে রওনা হয়ে $10$ সেকেন্ডে $A$ বিন্দুতে পৌঁছায় এবং চাপ $AB=s$ মিটার।

ব্যাসার্ধ $r=OB=\dfrac{180}{2}=90$ মিটার।

কেন্দ্রস্থ কোণ $\theta=\angle AOB=28^\circ=\dfrac{28\pi}{180}$ রেডিয়ান।
$$\begin{aligned}
s=r\theta&=90\times\frac{28\pi}{180}=14\pi \\[5pt]
&=14\times3.1416=43.98\text{ মিটার (প্রায়)}
\end{aligned}$$
$$\text{গতিবেগ}=\frac{\text{দূরত্ব}}{\text{সময়}}=\frac{43.98}{10}=4.398=4.4\text{ মিটার/সেকেন্ড (প্রায়)}$$

**উত্তর:** এহসানের গতিবেগ $4.4$ মিটার/সেকেন্ড (প্রায়)
:::
:::

::: warn
- $s=90\times28=2520$ মিটার লিখলে ভুল। $s=r\theta$ সূত্রে ডিগ্রির মান সরাসরি বসানো যায় না, আগে রেডিয়ান করতে হয়।
- প্রশ্নে **ব্যাস** দেওয়া আছে কি না খেয়াল করো। $r$ এর জায়গায় $180$ বসালে উত্তর দ্বিগুণ হয়ে যায়।
:::

::: concept ছোট কোণে উচ্চতা আর চাপ প্রায় সমান কেন?
অনেক দূর থেকে পাহাড় দেখলে চোখে উৎপন্ন কোণটি খুব ছোট হয়। চোখকে কেন্দ্র ধরে পাহাড়ের গোড়া দিয়ে বৃত্ত আঁকলে ওই ছোট কোণের চাপটুকু এত কম বাঁকে যে তাকে প্রায় খাড়া সরলরেখা মনে হয়। তাই পাহাড়ের উচ্চতার বদলে চাপের দৈর্ঘ্য নেওয়া চলে।
:::

::: example উদাহরণ ৯
$540$ কিলোমিটার দূরের একটি বিন্দুতে একটি পাহাড় $7'$ কোণ উৎপন্ন করে। পাহাড়টির উচ্চতা কত?

::: sol
::: fig চিত্র: পাহাড়ের উচ্চতা ও চাপ $AB$ প্রায় সমান (কোণটি অনেক বড়ো করে আঁকা)
<svg viewBox="0 0 410 150" width="390" class="anim">
<polygon points="335,120 335,45.2 393,120" class="fillC s1"/>
<text x="357" y="108" class="bn s1" text-anchor="middle">পাহাড়</text>
<line x1="35" y1="120" x2="335" y2="120" pathLength="1" class="draw s1"/>
<text x="23" y="126" class="lbl s1" text-anchor="middle">O</text>
<text x="335" y="138" class="lbl s1" text-anchor="middle">A</text>
<text x="185" y="140" class="bn s1" text-anchor="middle">r = 540 কিমি</text>
<line x1="35" y1="120" x2="335" y2="45.2" pathLength="1" class="draw s2"/>
<path d="M 97.0 120.0 A 62 62 0 0 0 95.2 105.0" pathLength="1" class="draw arc s2"/>
<text x="114.6" y="115.6" class="num s2" text-anchor="middle">7'</text>
<path d="M 335.0 120.0 A 300 300 0 0 0 326.1 47.4" pathLength="1" class="draw hl thick s3"/>
<circle cx="326.1" cy="47.4" r="2.5" class="dot s3"/>
<text x="316.1" y="39.4" class="lbl s3" text-anchor="middle">B</text>
<text x="321" y="86" class="lbl tB s3" text-anchor="middle">s</text>
</svg>
:::

ধরি, পাহাড়ের পাদবিন্দু $A$ থেকে $540$ কিমি দূরের বিন্দু $O$-তে পাহাড়টি $7'$ কোণ উৎপন্ন করে। $O$ কে কেন্দ্র ধরলে $r=OA=540$ কিমি এবং
$$\theta=7'=\left(\frac{7}{60}\right)^\circ=\frac{7}{60}\times\frac{\pi}{180}\text{ রেডিয়ান}=\frac{7\pi}{60\times180}\text{ রেডিয়ান}$$
কোণটি খুব ছোট, তাই পাহাড়ের উচ্চতা $\approx$ চাপ $AB=s$।
$$\begin{aligned}
s=r\theta&=540\times\frac{7\pi}{60\times180}=\frac{7\pi}{20} \\[5pt]
&=\frac{7\times3.1416}{20}=1.1\text{ কিমি (প্রায়)}
\end{aligned}$$

**উত্তর:** পাহাড়টির উচ্চতা $1.1$ কিমি (প্রায়) বা $1100$ মিটার (প্রায়)
:::
:::

::: warn
$7'$ আর $7^\circ$ এক নয়। $60$ দিয়ে ভাগ করতে ভুলে গেলে উচ্চতা আসবে প্রায় $66$ কিমি, যা কোনো পাহাড়ের পক্ষে অসম্ভব। উত্তরটি বাস্তবসম্মত কি না, শেষে একবার ভেবে দেখো। চাপকে উচ্চতা ধরার কৌশলটিও কেবল খুব ছোট কোণের জন্য।
:::

এবার $s=r\theta$ এর তৃতীয় রূপ, যেখানে ব্যাসার্ধ অজানা।

::: example অতিরিক্ত উদাহরণ: ব্যাসার্ধ নির্ণয়
একটি বৃত্তের $12$ সেমি দীর্ঘ চাপ কেন্দ্রে $30^\circ$ কোণ উৎপন্ন করে। বৃত্তটির ব্যাসার্ধ কত?

::: sol
এখানে $s=12$ সেমি এবং $\theta=30^\circ=30\times\dfrac{\pi}{180}=\dfrac{\pi}{6}$ রেডিয়ান।
$$\begin{aligned}
r=\frac{s}{\theta}&=12\div\frac{\pi}{6}=\frac{12\times6}{\pi} \\[5pt]
&=\frac{72}{3.1416}=22.92\text{ (প্রায়)}
\end{aligned}$$

**উত্তর:** ব্যাসার্ধ $22.92$ সেমি (প্রায়)
:::
:::
