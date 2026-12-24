### যেকোনো কোণের জন্য সাধারণ পদ্ধতি: $\left(n\times\dfrac{\pi}{2}\pm\theta\right)$

::: concept সমকোণ গুনে গুনে এগোনো
যেকোনো কোণকে কয়েকটি পুরো সমকোণ আর একটি বাড়তি (বা কমতি) সূক্ষ্মকোণে ভাগ করা যায়; কোণটি ঠিক সমকোণের গুণিতক হলে বাড়তি অংশ $0$। যেমন $\dfrac{19\pi}{3}$ মানে $12$টি সমকোণ আর $\dfrac{\pi}{3}$ বাড়তি; $\dfrac{11\pi}{6}$ মানে $4$টি সমকোণ থেকে $\dfrac{\pi}{6}$ কম। সমকোণের সংখ্যা $n$ বলে দেয় অনুপাতের নাম বদলাবে কি না, আর চতুর্ভাগ বলে দেয় চিহ্ন কী হবে।
:::

::: steps $\left(n\times\dfrac{\pi}{2}\pm\theta\right)$ কোণের অনুপাত নির্ণয়, $0<\theta<\dfrac{\pi}{2}$
1. **কোণটি ভাঙো:** প্রদত্ত কোণকে $n\times\dfrac{\pi}{2}\pm\theta$ আকারে লেখো, যেখানে $n$ পূর্ণসংখ্যা ও $\theta$ সূক্ষ্মকোণ।
2. **নাম ঠিক করো:** $n$ জোড় হলে অনুপাতের নাম একই থাকে। $n$ বিজোড় হলে $\sin\leftrightarrow\cos$, $\tan\leftrightarrow\cot$, $\sec\leftrightarrow\cosec$ বদল হয়।
3. **চিহ্ন বসাও:** কোণটি কোন চতুর্ভাগে পড়ে দেখো। সেই চতুর্ভাগে **প্রদত্ত** অনুপাতের যে চিহ্ন, ধাপ ২ এর অনুপাতের আগে সেটিই বসাও।
:::

::: compare $n$ জোড় নাকি বিজোড়
| প্রদত্ত অনুপাত | $n$ জোড় হলে | $n$ বিজোড় হলে |
|---|---|---|
| $\sin$ | $\sin\theta$ | $\cos\theta$ |
| $\cos$ | $\cos\theta$ | $\sin\theta$ |
| $\tan$ | $\tan\theta$ | $\cot\theta$ |
| $\cot$ | $\cot\theta$ | $\tan\theta$ |
| $\sec$ | $\sec\theta$ | $\cosec\theta$ |
| $\cosec$ | $\cosec\theta$ | $\sec\theta$ |
:::

**নিয়মটি কেন কাজ করে?** প্রতি সমকোণ ঘোরায় বিন্দুর $x$ ও $y$ স্থানাঙ্ক একবার জায়গা বদলায় (চিহ্নসহ)। বিজোড় সংখ্যক বার ঘুরলে তারা বদলানো অবস্থায় থাকে, তাই $\sin$ $\left(\dfrac{y}{r}\right)$ হয়ে যায় $\cos$ $\left(\dfrac{x}{r}\right)$। জোড় সংখ্যক বার ঘুরলে তারা নিজের জায়গায় ফেরে, তাই নাম বদলায় না। $+\theta$ এর বদলে $-\theta$ নিলে শুধু $y$ এর চিহ্ন বদলায়, নামের উপর তার প্রভাব নেই। বাকি থাকে শুধু চিহ্ন, আর $\theta$ সূক্ষ্মকোণ হওয়ায় $\sin\theta,\cos\theta,\ldots$ সবই ধনাত্মক; কাজেই চিহ্নটি আসে চতুর্ভাগ থেকে।

#### চতুর্ভাগ বের করার সহজ উপায়

$n$ ধনাত্মক হলে $n\times\dfrac{\pi}{2}+\theta$ থাকে $(n+1)$-তম চতুর্ভাগে, আর $n\times\dfrac{\pi}{2}-\theta$ থাকে $n$-তম চতুর্ভাগে। প্রতি $4$ চতুর্ভাগে এক পাক পূর্ণ হয়, তাই ক্রমসংখ্যাটিকে $4$ দিয়ে ভাগ করে ভাগশেষ দেখো।

::: cards ক্রমসংখ্যা $\div\,4$ এর ভাগশেষ থেকে চতুর্ভাগ
- **ভাগশেষ $1$: প্রথম**
  সব অনুপাত ধনাত্মক
- **ভাগশেষ $2$: দ্বিতীয়**
  $\sin$ ও $\cosec$ ধনাত্মক
- **ভাগশেষ $3$: তৃতীয়**
  $\tan$ ও $\cot$ ধনাত্মক
- **ভাগশেষ $0$: চতুর্থ**
  $\cos$ ও $\sec$ ধনাত্মক
:::

::: fig চিত্র: $n$ কে $4$ দিয়ে ভাগ করলে যে ভাগশেষ থাকে, $n\times\dfrac{\pi}{2}$ সেই অক্ষে থামে; $+\theta$ সামনের চতুর্ভাগে, $-\theta$ পেছনেরটিতে
<svg viewBox="0 0 540 340" width="500" class="anim">
<path d="M 270 170 L 378.0 170.0 A 108 108 0 0 0 270.0 62.0 Z" class="fillA sA s2"/>
<path d="M 270 170 L 270.0 62.0 A 108 108 0 0 0 162.0 170.0 Z" class="fillC sC s4"/>
<path d="M 270 170 L 162.0 170.0 A 108 108 0 0 0 270.0 278.0 Z" class="fillB sB s6"/>
<path d="M 270 170 L 270.0 278.0 A 108 108 0 0 0 378.0 170.0 Z" class="fillD sD s8"/>
<text x="315.3" y="121.7" class="bn b tA s2" text-anchor="middle">১ম</text>
<text x="315.3" y="139.7" class="bn small tA s2" text-anchor="middle">সব +</text>
<text x="224.7" y="121.7" class="bn b tC s4" text-anchor="middle">২য়</text>
<text x="224.7" y="139.7" class="num small tC s4" text-anchor="middle">sin, cosec +</text>
<text x="224.7" y="212.3" class="bn b tB s6" text-anchor="middle">৩য়</text>
<text x="224.7" y="230.3" class="num small tB s6" text-anchor="middle">tan, cot +</text>
<text x="315.3" y="212.3" class="bn b tD s8" text-anchor="middle">৪র্থ</text>
<text x="315.3" y="230.3" class="num small tD s8" text-anchor="middle">cos, sec +</text>
<line x1="270.0" y1="170.0" x2="386.0" y2="170.0" class="thick s1"/>
<rect x="390" y="147" width="120" height="46" rx="8" class="fillW s1"/>
<text x="450.0" y="166.0" class="bn b s1" text-anchor="middle">ভাগশেষ ০</text>
<text x="450.0" y="184.0" class="num small s1" text-anchor="middle">n = 4, 8, 12, …</text>
<line x1="270.0" y1="170.0" x2="270.0" y2="54.0" class="thick s3"/>
<rect x="210" y="4" width="120" height="46" rx="8" class="fillW s3"/>
<text x="270.0" y="23.0" class="bn b s3" text-anchor="middle">ভাগশেষ ১</text>
<text x="270.0" y="41.0" class="num small s3" text-anchor="middle">n = 1, 5, 9, …</text>
<line x1="270.0" y1="170.0" x2="154.0" y2="170.0" class="thick s5"/>
<rect x="30" y="147" width="120" height="46" rx="8" class="fillW s5"/>
<text x="90.0" y="166.0" class="bn b s5" text-anchor="middle">ভাগশেষ ২</text>
<text x="90.0" y="184.0" class="num small s5" text-anchor="middle">n = 2, 6, 10, …</text>
<line x1="270.0" y1="170.0" x2="270.0" y2="286.0" class="thick s7"/>
<rect x="210" y="290" width="120" height="46" rx="8" class="fillW s7"/>
<text x="270.0" y="309.0" class="bn b s7" text-anchor="middle">ভাগশেষ ৩</text>
<text x="270.0" y="327.0" class="num small s7" text-anchor="middle">n = 3, 7, 11, …</text>
</svg>
:::

::: warn
চিহ্ন দেখবে **প্রদত্ত** অনুপাতের, বদলে যাওয়া অনুপাতের নয়। যেমন $\cos\left(\dfrac{3\pi}{2}+\theta\right)$ এর কোণটি চতুর্থ চতুর্ভাগে। সেখানে $\cos$ ধনাত্মক, তাই উত্তর $+\sin\theta$। “চতুর্থ চতুর্ভাগে $\sin$ ঋণাত্মক” ভেবে $-\sin\theta$ লিখলে ভুল হবে।
:::

::: tip
- **ভগ্নাংশ কোণে $n$ খোঁজা:** কোণকে $\dfrac{\pi}{2}$ দিয়ে ভাগ করো, ভাগফলের ঠিক আগের বা ঠিক পরের পূর্ণসংখ্যাটিই $n$। যেমন $\dfrac{19\pi}{3}\div\dfrac{\pi}{2}=\dfrac{38}{3}=12\dfrac{2}{3}$; এখানে $n=12$ নিলে বাড়তি $\dfrac{\pi}{3}$, আর $n=13$ নিলে কমতি $\dfrac{\pi}{6}$। দুভাবেই একই উত্তর আসে।

- **ঋণাত্মক কোণে:** আগে $\sin(-\alpha)=-\sin\alpha$, $\cos(-\alpha)=\cos\alpha$ ইত্যাদি দিয়ে কোণকে ধনাত্মক করে নাও।

- **বিশেষ দ্রষ্টব্য:** এই একটি পদ্ধতিতেই সব কোণের অনুপাত বের করা যায়, তাই পাঠ্যবইও এটি ব্যবহারের পরামর্শ দেয়।
:::

::: example উদাহরণ ২২
$\sin\left(\dfrac{9\pi}{2}\pm\theta\right)$ ও $\tan\left(\dfrac{9\pi}{2}\pm\theta\right)$ কে $\theta$ কোণের অনুপাতে প্রকাশ করো। $\left(0<\theta<\dfrac{\pi}{2}\right)$

::: sol
**ধাপ ১:** $\dfrac{9\pi}{2}\pm\theta=9\times\dfrac{\pi}{2}\pm\theta$, অর্থাৎ $n=9$।

**ধাপ ২:** $9$ বিজোড়, তাই $\sin\to\cos$ এবং $\tan\to\cot$।

**ধাপ ৩:** এবার দুটি কোণের চতুর্ভাগ ও চিহ্ন দেখি।

- $\dfrac{9\pi}{2}+\theta$ থাকে $10$-তম চতুর্ভাগে; $10=4\times2+2$, অর্থাৎ দ্বিতীয় চতুর্ভাগ। সেখানে $\sin$ ধনাত্মক, $\tan$ ঋণাত্মক।

- $\dfrac{9\pi}{2}-\theta$ থাকে $9$-তম চতুর্ভাগে; $9=4\times2+1$, অর্থাৎ প্রথম চতুর্ভাগ। সেখানে দুটিই ধনাত্মক।

$$\begin{aligned}
\sin\left(\frac{9\pi}{2}+\theta\right)&=\cos\theta &\qquad \sin\left(\frac{9\pi}{2}-\theta\right)&=\cos\theta \\[9pt]
\tan\left(\frac{9\pi}{2}+\theta\right)&=-\cot\theta &\qquad \tan\left(\frac{9\pi}{2}-\theta\right)&=\cot\theta
\end{aligned}$$

**উত্তর:** $\sin\left(\dfrac{9\pi}{2}\pm\theta\right)=\cos\theta$; $\ \tan\left(\dfrac{9\pi}{2}+\theta\right)=-\cot\theta$, $\ \tan\left(\dfrac{9\pi}{2}-\theta\right)=\cot\theta$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৮৪)
$\sin\left(\dfrac{11\pi}{2}\pm\theta\right)$, $\cos(11\pi\pm\theta)$, $\tan\left(\dfrac{17\pi}{2}\pm\theta\right)$, $\cot(18\pi\pm\theta)$, $\sec\left(\dfrac{19\pi}{2}\pm\theta\right)$ এবং $\cosec(8\pi\pm\theta)$ অনুপাতগুলোকে $\theta$ কোণের অনুপাতে প্রকাশ করো।

::: sol
$\theta$ কে সূক্ষ্মকোণ ধরে তিন ধাপের পদ্ধতি প্রয়োগ করি। $+\theta$ হলে চতুর্ভাগের ক্রমসংখ্যা $n+1$, $-\theta$ হলে $n$।

**ধাপ ১ ও ২: $n$ এবং নাম**

| কোণ | $n$ | জোড়/বিজোড় | নামের বদল |
|---|---|---|---|
| $\frac{11\pi}{2}\pm\theta$ | $11$ | বিজোড় | $\sin\to\cos$ |
| $11\pi\pm\theta$ | $22$ | জোড় | $\cos$ থাকে |
| $\frac{17\pi}{2}\pm\theta$ | $17$ | বিজোড় | $\tan\to\cot$ |
| $18\pi\pm\theta$ | $36$ | জোড় | $\cot$ থাকে |
| $\frac{19\pi}{2}\pm\theta$ | $19$ | বিজোড় | $\sec\to\cosec$ |
| $8\pi\pm\theta$ | $16$ | জোড় | $\cosec$ থাকে |

**ধাপ ৩: চতুর্ভাগ, চিহ্ন ও ফল**

| প্রদত্ত অনুপাত | চতুর্ভাগ | চিহ্ন | ফল |
|---|---|---|---|
| $\sin\left(\frac{11\pi}{2}+\theta\right)$ | $12$-তম বা চতুর্থ | $-$ | $-\cos\theta$ |
| $\sin\left(\frac{11\pi}{2}-\theta\right)$ | $11$-তম বা তৃতীয় | $-$ | $-\cos\theta$ |
| $\cos(11\pi+\theta)$ | $23$-তম বা তৃতীয় | $-$ | $-\cos\theta$ |
| $\cos(11\pi-\theta)$ | $22$-তম বা দ্বিতীয় | $-$ | $-\cos\theta$ |
| $\tan\left(\frac{17\pi}{2}+\theta\right)$ | $18$-তম বা দ্বিতীয় | $-$ | $-\cot\theta$ |
| $\tan\left(\frac{17\pi}{2}-\theta\right)$ | $17$-তম বা প্রথম | $+$ | $\cot\theta$ |
| $\cot(18\pi+\theta)$ | $37$-তম বা প্রথম | $+$ | $\cot\theta$ |
| $\cot(18\pi-\theta)$ | $36$-তম বা চতুর্থ | $-$ | $-\cot\theta$ |
| $\sec\left(\frac{19\pi}{2}+\theta\right)$ | $20$-তম বা চতুর্থ | $+$ | $\cosec\theta$ |
| $\sec\left(\frac{19\pi}{2}-\theta\right)$ | $19$-তম বা তৃতীয় | $-$ | $-\cosec\theta$ |
| $\cosec(8\pi+\theta)$ | $17$-তম বা প্রথম | $+$ | $\cosec\theta$ |
| $\cosec(8\pi-\theta)$ | $16$-তম বা চতুর্থ | $-$ | $-\cosec\theta$ |

**উত্তর:** $\sin\left(\dfrac{11\pi}{2}\pm\theta\right)=-\cos\theta$; $\ \cos(11\pi\pm\theta)=-\cos\theta$; $\ \tan\left(\dfrac{17\pi}{2}\pm\theta\right)=\mp\cot\theta$; $\ \cot(18\pi\pm\theta)=\pm\cot\theta$; $\ \sec\left(\dfrac{19\pi}{2}\pm\theta\right)=\pm\cosec\theta$; $\ \cosec(8\pi\pm\theta)=\pm\cosec\theta$

(উপরের চিহ্ন $+\theta$ এর জন্য, নিচের চিহ্ন $-\theta$ এর জন্য।)
:::
:::
