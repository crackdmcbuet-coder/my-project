## ৮.৪ ত্রিকোণমিতিক অনুপাত ও সহজ অভেদাবলি

কোণ মাপতে শেখা হলো। এবার কোণের সাথে *দৈর্ঘ্যের* সম্পর্ক। একটি কোণ জানা থাকলে সমকোণী ত্রিভুজের বাহুগুলোর **অনুপাত** ঠিক হয়ে যায়, ত্রিভুজটি ছোটো হোক বা বড়ো। এই অনুপাতগুলোই ত্রিকোণমিতিক অনুপাত (Trigonometric Ratios)।

::: steps ত্রিকোণমিতিক অনুপাত অংশের পথরেখা
1. **সূক্ষ্মকোণের অনুপাত:** সমকোণী ত্রিভুজের বাহু দিয়ে ছয়টি অনুপাতের সংজ্ঞা।
2. **যেকোনো কোণের অনুপাত:** স্থানাঙ্ক $(x,y)$ দিয়ে একই ছয়টি অনুপাতের সংজ্ঞা, তাই কোণ যত বড়োই হোক, অসুবিধা নেই।
3. **পারস্পরিক সম্পর্ক ও অভেদ:** একটি অনুপাত থেকে আরেকটি বের করার সূত্র।
4. **চিহ্ন ও আদর্শ কোণ:** কোন চতুর্ভাগে কোন অনুপাত ধনাত্মক; $0,\ \dfrac{\pi}{6},\ \dfrac{\pi}{4},\ \dfrac{\pi}{3},\ \dfrac{\pi}{2}$ কোণের মান; অনুপাতের সর্বোচ্চ ও সর্বনিম্ন মান (পরের ৮.৫ অংশে)।
:::

### (ক) সূক্ষ্মকোণের ত্রিকোণমিতিক অনুপাত

::: concept অনুপাত কেন কোণের পরিচয়
একটি মই দেয়ালে হেলান দেওয়া আছে। মইয়ের গোড়া দেয়াল থেকে $3$ মিটার দূরে, মাথা $4$ মিটার উঁচুতে। একই ঢালে দ্বিগুণ লম্বা একটি মই রাখলে গোড়া থাকবে $6$ মিটার দূরে, মাথা $8$ মিটার উঁচুতে।

দুই ক্ষেত্রেই $\dfrac{\text{উচ্চতা}}{\text{দূরত্ব}}=\dfrac43=\dfrac86$। দৈর্ঘ্য বদলেছে, অনুপাত বদলায়নি, কারণ মাটির সাথে মইয়ের কোণ একই আছে। তাই অনুপাতটি আসলে কোণটিরই একটি বৈশিষ্ট্য।
:::

সমকোণী $\triangle OPQ$-এ $\angle OQP=90^\circ$ এবং $\angle POQ=\theta$ একটি সূক্ষ্মকোণ। $\theta$ কোণের সাপেক্ষে তিনটি বাহুর নাম:

::: cards $\theta$ কোণের সাপেক্ষে বাহুর নাম
- **অতিভুজ (hypotenuse)**
  সমকোণের বিপরীত বাহু $OP$; এটিই সবচেয়ে বড়ো বাহু।
- **ভূমি (adjacent side)**
  $\theta$ কোণের সন্নিহিত বাহু $OQ$, যেটি $\theta$ ও সমকোণ দুটিকেই ছুঁয়ে আছে।
- **লম্ব (opposite side)**
  $\theta$ কোণের বিপরীত বাহু $PQ$, যেটি $\theta$-কে ছোঁয় না।
:::

::: fig চিত্র: সমকোণী ত্রিভুজ $OPQ$ এবং $\theta$ কোণের সাপেক্ষে ভূমি, লম্ব ও অতিভুজ
<svg viewBox="0 0 400 240" width="390" class="anim">
<line x1="50" y1="200" x2="270" y2="200" pathLength="1" class="draw s1 sA thick"/>
<line x1="270" y1="200" x2="270" y2="50" pathLength="1" class="draw s2 sB thick"/>
<line x1="50" y1="200" x2="270" y2="50" pathLength="1" class="draw s3 sC thick"/>
<path d="M 259 200 v -11 h 11" class="thin s2"/>
<path d="M 92 200 A 42 42 0 0 0 84.7 176.3" pathLength="1" class="draw arc s4"/>
<text x="36" y="206" class="lbl s1" text-anchor="middle">O</text>
<text x="270" y="222" class="lbl s1" text-anchor="middle">Q</text>
<text x="270" y="40" class="lbl s2" text-anchor="middle">P</text>
<text x="104" y="188" class="lbl s4" text-anchor="middle">θ</text>
<text x="160" y="224" class="bn tA s1" text-anchor="middle">ভূমি (adjacent)</text>
<text x="282" y="130" class="bn tB s2" text-anchor="start">লম্ব (opposite)</text>
<text x="150" y="108" class="bn tC s3" text-anchor="end">অতিভুজ (hypotenuse)</text>
</svg>
:::

তিনটি বাহু থেকে দুটি করে নিয়ে মোট ছয়টি অনুপাত বানানো যায়। প্রত্যেকটির আলাদা নাম আছে।

::: formula সূক্ষ্মকোণের ছয়টি ত্রিকোণমিতিক অনুপাত
$$\begin{aligned}
\sin\theta&=\frac{PQ}{OP}=\frac{\text{লম্ব}}{\text{অতিভুজ}} &\qquad \cosec\theta&=\frac{OP}{PQ}=\frac{\text{অতিভুজ}}{\text{লম্ব}}\\[8pt]
\cos\theta&=\frac{OQ}{OP}=\frac{\text{ভূমি}}{\text{অতিভুজ}} &\qquad \sec\theta&=\frac{OP}{OQ}=\frac{\text{অতিভুজ}}{\text{ভূমি}}\\[8pt]
\tan\theta&=\frac{PQ}{OQ}=\frac{\text{লম্ব}}{\text{ভূমি}} &\qquad \cot\theta&=\frac{OQ}{PQ}=\frac{\text{ভূমি}}{\text{লম্ব}}
\end{aligned}$$
:::

**দ্রষ্টব্য:** অনুপাতগুলোর পুরো নাম বড়ো, তাই সংক্ষেপে লেখা হয়।

| পুরো নাম | sine | cosine | tangent | secant | cosecant | cotangent |
|---|---|---|---|---|---|---|
| **সংক্ষেপ** | $\sin$ | $\cos$ | $\tan$ | $\sec$ | $\cosec$ | $\cot$ |

::: tip মনে রাখার উপায়
**ল** = লম্ব, **ভূ** = ভূমি, **অ** = অতিভুজ ধরে তিনটি বাক্য মনে রাখো:

- **সা**গরে **ল**বণ **অ**নেক: $\sin\theta=\text{ল}\div\text{অ}$
- **ক**বরে **ভূ**ত **অ**নেক: $\cos\theta=\text{ভূ}\div\text{অ}$
- **ট্যা**রা **ল**ম্বা **ভূ**ত: $\tan\theta=\text{ল}\div\text{ভূ}$

বাকি তিনটি এদের উল্টানো রূপ: $\sin$ উল্টালে $\cosec$, $\cos$ উল্টালে $\sec$, $\tan$ উল্টালে $\cot$।
:::

::: warn
- $\sin\theta$ মানে $\sin$ ও $\theta$-এর গুণফল **নয়**। $\theta$ ছাড়া শুধু "$\sin$" লেখার কোনো অর্থ নেই।
- ভূমি মানে সবসময় ছবির *নিচের* বাহু নয়। কোন কোণের কথা হচ্ছে তার উপর ভূমি ও লম্ব নির্ভর করে; কোণ বদলালে এ দুটি অদলবদল হয়।
:::

::: example উদাহরণ: দুই বাহু জানা থাকলে
$\triangle OPQ$-এ $\angle Q=90^\circ$, $OQ=12$ সেমি, $PQ=5$ সেমি। $\angle POQ=\theta$ ও $\angle OPQ=\varphi$ হলে $\theta$ কোণের ছয়টি অনুপাত এবং $\sin\varphi,\ \cos\varphi,\ \tan\varphi$ নির্ণয় করো।

::: sol
::: fig চিত্র: একই ত্রিভুজে $\theta$ ও $\varphi$ দুটি সূক্ষ্মকোণ
<svg viewBox="0 0 340 170" width="320">
<polygon points="50,135 278,135 278,40" class="fillA"/>
<path d="M 267 135 v -11 h 11" class="thin "/>
<path d="M 96 135 A 46 46 0 0 0 92.5 117.3" pathLength="1" class="arc "/>
<path d="M 278 64 A 24 24 0 0 1 255.8 49.2" pathLength="1" class="arc "/>
<text x="36" y="141" class="lbl" text-anchor="middle">O</text>
<text x="290" y="151" class="lbl" text-anchor="middle">Q</text>
<text x="288" y="36" class="lbl" text-anchor="middle">P</text>
<text x="107" y="128" class="lbl" text-anchor="middle">θ</text>
<text x="262" y="78" class="lbl" text-anchor="middle">φ</text>
<text x="164" y="155" class="num" text-anchor="middle">12</text>
<text x="290" y="93" class="num" text-anchor="start">5</text>
<text x="155" y="78" class="num" text-anchor="end">13</text>
</svg>
:::

পিথাগোরাসের উপপাদ্য থেকে $OP=\sqrt{12^2+5^2}=\sqrt{169}=13$ সেমি।

**$\theta$ কোণের জন্য** লম্ব $=PQ=5$, ভূমি $=OQ=12$, অতিভুজ $=13$:

$$\sin\theta=\frac{5}{13},\quad \cos\theta=\frac{12}{13},\quad \tan\theta=\frac{5}{12}$$
$$\cosec\theta=\frac{13}{5},\quad \sec\theta=\frac{13}{12},\quad \cot\theta=\frac{12}{5}$$

**$\varphi$ কোণের জন্য** বিপরীত বাহু $OQ$, তাই লম্ব $=12$, ভূমি $=5$:

$$\sin\varphi=\frac{12}{13},\quad \cos\varphi=\frac{5}{13},\quad \tan\varphi=\frac{12}{5}$$

লক্ষ করো, লব ও হর দুটিতেই "সেমি" ছিল, ভাগ করায় কেটে গেছে।
:::
:::

::: formula লক্ষণীয়: অনুপাতের একক নেই
ত্রিকোণমিতিক ছয়টি অনুপাতের প্রত্যেকটি দুটি দৈর্ঘ্যের ভাগফল। দৈর্ঘ্যের একক কাটাকাটি হয়ে যায়, তাই এগুলো **এককবিহীন সংখ্যা**।
:::

#### একটি অনুপাত জানা থাকলে বাকি পাঁচটি

::: steps একটি থেকে বাকি পাঁচটি বের করার ধাপ
1. **ভগ্নাংশ করো:** দেওয়া মানকে $\dfrac{\text{লব}}{\text{হর}}$ আকারে লেখো; পূর্ণসংখ্যা হলে হর $1$।
2. **দুই বাহু বসাও:** সংজ্ঞা দেখে লব ও হরকে ত্রিভুজের দুটি বাহু ধরো।
3. **তৃতীয় বাহু:** পিথাগোরাসের উপপাদ্য দিয়ে বের করো।
4. **বাকি পাঁচটি লেখো:** তিন বাহু থেকে সংজ্ঞা অনুযায়ী।
:::

::: example উদাহরণ ১০
একটি সমকোণী ত্রিভুজের ক্ষেত্রে $\tan\theta=3$ হলে অন্য ত্রিকোণমিতিক অনুপাতগুলো নির্ণয় করো।

::: sol
::: fig চিত্র: $\tan\theta=3$ হলে লম্ব $3$, ভূমি $1$, অতিভুজ $\sqrt{10}$
<svg viewBox="0 0 190 240" width="190" class="anim">
<line x1="60" y1="210" x2="120" y2="210" pathLength="1" class="draw s1 sA"/>
<line x1="120" y1="210" x2="120" y2="30" pathLength="1" class="draw s2 sB"/>
<line x1="60" y1="210" x2="120" y2="30" pathLength="1" class="draw s3 sC"/>
<path d="M 109 210 v -11 h 11" class="thin s2"/>
<path d="M 90 210 A 30 30 0 0 0 69.5 181.5" pathLength="1" class="draw arc s1"/>
<text x="48" y="216" class="lbl s1" text-anchor="middle">A</text>
<text x="130" y="226" class="lbl s1" text-anchor="middle">B</text>
<text x="130" y="24" class="lbl s2" text-anchor="middle">C</text>
<text x="94.1" y="190.4" class="lbl s1" text-anchor="middle">θ</text>
<text x="90" y="230" class="num tA s1" text-anchor="middle">1</text>
<text x="132" y="125" class="num tB s2" text-anchor="start">3</text>
<text x="80" y="114" class="num tC s3" text-anchor="end">√10</text>
</svg>
:::

ধরি, $\triangle ABC$-এ $\angle B=90^\circ$ এবং $\angle BAC=\theta$। তাহলে ভূমি $AB$, লম্ব $BC$, অতিভুজ $AC$।

$$\tan\theta=\frac{\text{লম্ব}}{\text{ভূমি}}=\frac{BC}{AB}=\frac{3}{1}$$

তাই $BC=3$ একক ও $AB=1$ একক ধরা যায়। পিথাগোরাসের উপপাদ্য থেকে

$$AC=\sqrt{AB^2+BC^2}=\sqrt{1^2+3^2}=\sqrt{10}\ \text{ একক}$$

এবার সংজ্ঞা থেকে:

$$\sin\theta=\frac{BC}{AC}=\frac{3}{\sqrt{10}} \qquad \cosec\theta=\frac{AC}{BC}=\frac{\sqrt{10}}{3}$$
$$\cos\theta=\frac{AB}{AC}=\frac{1}{\sqrt{10}} \qquad \sec\theta=\frac{AC}{AB}=\sqrt{10}$$
$$\cot\theta=\frac{AB}{BC}=\frac13$$

**উত্তর:** $\sin\theta=\dfrac{3}{\sqrt{10}},\ \cos\theta=\dfrac{1}{\sqrt{10}},\ \cosec\theta=\dfrac{\sqrt{10}}{3},\ \sec\theta=\sqrt{10},\ \cot\theta=\dfrac13$
:::
:::

::: tip কেন $3$ ও $1$ ধরা চলে
আসল বাহু $6$ ও $2$, বা $3k$ ও $k$ হতে পারে। তখন অতিভুজ হবে $\sqrt{10}\,k$ এবং প্রতিটি অনুপাতে $k$ কেটে যাবে। উত্তর একই থাকে বলে সবচেয়ে সহজ মানটিই ধরা হয়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৬২)
$ABC$ একটি সমকোণী ত্রিভুজ এবং $\sin\theta=\dfrac{2}{\sqrt5}$। অন্য ত্রিকোণমিতিক অনুপাতগুলো নির্ণয় করো।

::: sol
::: fig চিত্র: $\sin\theta=\dfrac{2}{\sqrt5}$ হলে লম্ব $2$, অতিভুজ $\sqrt5$, ভূমি $1$
<svg viewBox="0 0 210 225" width="200" class="anim">
<line x1="60" y1="195" x2="140" y2="195" pathLength="1" class="draw s1 sA"/>
<line x1="140" y1="195" x2="140" y2="35" pathLength="1" class="draw s2 sB"/>
<line x1="60" y1="195" x2="140" y2="35" pathLength="1" class="draw s3 sC"/>
<path d="M 129 195 v -11 h 11" class="thin s2"/>
<path d="M 90 195 A 30 30 0 0 0 73.4 168.2" pathLength="1" class="draw arc s1"/>
<text x="48" y="201" class="lbl s1" text-anchor="middle">A</text>
<text x="150" y="211" class="lbl s1" text-anchor="middle">B</text>
<text x="150" y="29" class="lbl s2" text-anchor="middle">C</text>
<text x="95.7" y="177.9" class="lbl s1" text-anchor="middle">θ</text>
<text x="100" y="215" class="num tA s1" text-anchor="middle">1</text>
<text x="152" y="120" class="num tB s2" text-anchor="start">2</text>
<text x="90" y="109" class="num tC s3" text-anchor="end">√5</text>
</svg>
:::

ধরি, $\angle B=90^\circ$ এবং $\angle BAC=\theta$। তাহলে

$$\sin\theta=\frac{\text{লম্ব}}{\text{অতিভুজ}}=\frac{BC}{AC}=\frac{2}{\sqrt5}$$

তাই লম্ব $BC=2$ একক ও অতিভুজ $AC=\sqrt5$ একক ধরি। পিথাগোরাসের উপপাদ্য থেকে

$$\begin{aligned}
AB&=\sqrt{AC^2-BC^2}\\
&=\sqrt{(\sqrt5)^2-2^2}\\
&=\sqrt{5-4}=1\ \text{ একক}
\end{aligned}$$

$$\cos\theta=\frac{AB}{AC}=\frac{1}{\sqrt5} \qquad \sec\theta=\frac{AC}{AB}=\sqrt5$$
$$\tan\theta=\frac{BC}{AB}=\frac21=2 \qquad \cot\theta=\frac{AB}{BC}=\frac12$$
$$\cosec\theta=\frac{AC}{BC}=\frac{\sqrt5}{2}$$

**উত্তর:** $\cos\theta=\dfrac{1}{\sqrt5},\ \tan\theta=2,\ \cot\theta=\dfrac12,\ \sec\theta=\sqrt5,\ \cosec\theta=\dfrac{\sqrt5}{2}$
:::
:::

::: warn
$\sin\theta$ দেওয়া থাকলে হর হলো **অতিভুজ**, ভূমি নয়। তখন তৃতীয় বাহু বের করতে বর্গের *বিয়োগ* লাগে। $\tan\theta$ দেওয়া থাকলে অতিভুজ অজানা, তখন লাগে বর্গের *যোগ*।
:::
