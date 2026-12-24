## ৮.৪ ত্রিকোণমিতিক অনুপাত ও সহজ অভেদাবলি

কোণ মাপতে শেখা হলো। এবার কোণের সাথে *দৈর্ঘ্যের* সম্পর্ক। একটি কোণ জানা থাকলে সমকোণী ত্রিভুজের বাহুগুলোর **অনুপাত** ঠিক হয়ে যায়, ত্রিভুজটি ছোট হোক বা বড়ো। এই অনুপাতগুলোই ত্রিকোণমিতিক অনুপাত (Trigonometric Ratios)।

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

- **সা**গরে **ল**বণ **অ**নেক: $\sin\theta=\dfrac{\text{ল}}{\text{অ}}$
- **ক**বরে **ভূ**ত **অ**নেক: $\cos\theta=\dfrac{\text{ভূ}}{\text{অ}}$
- **ট্যা**রা **ল**ম্বা **ভূ**ত: $\tan\theta=\dfrac{\text{ল}}{\text{ভূ}}$

বাকি তিনটি এদের উল্টানো রূপ: $\sin$ উল্টালে $\cosec$, $\cos$ উল্টালে $\sec$, $\tan$ উল্টালে $\cot$।
:::

::: warn
- $\sin\theta$ মানে $\sin$ ও $\theta$-এর গুণফল **নয়**। $\theta$ ছাড়া শুধু "$\sin$" লেখার কোনো অর্থ নেই।
- ভূমি মানে সবসময় ছবির *নিচের* বাহু নয়। কোন কোণের কথা হচ্ছে তার উপর ভূমি ও লম্ব নির্ভর করে; কোণ বদলালে এ দুটি অদলবদল হয়।
:::

::: example উদাহরণ: তিন বাহু জানা থাকলে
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

### (খ) যেকোনো কোণের ত্রিকোণমিতিক অনুপাত

::: concept ত্রিভুজ কখন যথেষ্ট নয়
সমকোণী ত্রিভুজের ভেতরে $120^\circ$ বা $-300^\circ$ কোণ আঁকা যায় না। কিন্তু একটি রশ্মিকে ঘুরিয়ে এসব কোণ সহজেই বানানো যায়। তাই ত্রিভুজের বাহুর বদলে ঘূর্ণায়মান রশ্মির উপরের একটি বিন্দুর **স্থানাঙ্ক** ব্যবহার করি। ভূমির জায়গায় বসে $x$, লম্বের জায়গায় $y$, অতিভুজের জায়গায় মূলবিন্দু থেকে দূরত্ব $r$।
:::

::: formula কোণের প্রমিত বা আদর্শ অবস্থান (Standard position)
কোণের শীর্ষ মূলবিন্দু $O$-তে এবং ঘূর্ণনের শুরু ধনাত্মক $x$-অক্ষ $OX$ থেকে হলে কোণটি **প্রমিত অবস্থানে** আছে।

- **আদিবাহু (initial side):** যে রশ্মি থেকে ঘূর্ণন শুরু, অর্থাৎ $OX$।
- **প্রান্তিকবাহু (terminal side):** ঘূর্ণন শেষে রশ্মিটি যেখানে থামে, অর্থাৎ $OA$।

$\theta$ এখানে ত্রিকোণমিতিক কোণ, তাই এর মান কোনো নির্দিষ্ট সীমায় আটকে নেই।
:::

প্রান্তিকবাহু $OA$-এর উপর $O$ ছাড়া যেকোনো বিন্দু $P(x,y)$ নাও। $P$ থেকে $x$-অক্ষের উপর $PQ$ লম্ব টানো। সমকোণী $\triangle OPQ$-এর দুই বাহুর দৈর্ঘ্য $\lvert x\rvert$ ও $\lvert y\rvert$, তাই

$$r=OP=\sqrt{\lvert x\rvert^2+\lvert y\rvert^2}=\sqrt{x^2+y^2}$$

::: fig চিত্র: প্রমিত অবস্থানে $\theta$ কোণ, প্রান্তিকবাহু দ্বিতীয় চতুর্ভাগে
<svg viewBox="0 0 400 320" width="380" class="anim">
<line x1="30" y1="170" x2="355" y2="170" class="axis arrow2"/>
<line x1="190" y1="300" x2="190" y2="15" class="axis arrow2"/>
<text x="367" y="175" class="lbl" text-anchor="middle">X</text>
<text x="17" y="175" class="lbl" text-anchor="middle">X′</text>
<text x="203" y="19" class="lbl" text-anchor="middle">Y</text>
<text x="205" y="302" class="lbl" text-anchor="middle">Y′</text>
<line x1="190" y1="170" x2="330" y2="170" pathLength="1" class="draw s1 sA thick"/>
<text x="285" y="192" class="bn tA s1" text-anchor="middle">আদিবাহু</text>
<path d="M 224 170 A 34 34 0 0 0 172 141.2" pathLength="1" class="draw arrow arc s2"/>
<text x="226" y="140" class="lbl s2" text-anchor="middle">θ</text>
<line x1="190" y1="170" x2="70.3" y2="17" class="s3 hl arrow"/>
<text x="57.3" y="19" class="lbl s3" text-anchor="middle">A</text>
<text x="86.3" y="25" class="bn tB s3" text-anchor="start">প্রান্তিকবাহু</text>
<circle cx="100" cy="55" r="3" class="dot s4"/>
<text x="90" y="59" class="lbl s4" text-anchor="end">P(x, y)</text>
<line x1="100" y1="55" x2="100" y2="170" class="s5 dash aux"/>
<path d="M 111 170 v -11 h -11" class="thin s5"/>
<text x="100" y="190" class="lbl s5" text-anchor="middle">Q</text>
<text x="90" y="122.5" class="lbl s5" text-anchor="end">|y|</text>
<text x="145" y="190" class="lbl s5" text-anchor="middle">|x|</text>
<text x="155" y="108.5" class="lbl s6" text-anchor="start">r</text>
<text x="203" y="189" class="lbl" text-anchor="middle">O</text>
</svg>
:::

::: formula যেকোনো কোণের ছয়টি অনুপাত
$P(x,y)$ প্রান্তিকবাহুর উপর মূলবিন্দু ছাড়া যেকোনো বিন্দু এবং $r=\sqrt{x^2+y^2}$ হলে

$$\begin{aligned}
\sin\theta&=\frac{y}{r} &\qquad \cosec\theta&=\frac{r}{y}\quad[y\neq0]\\[6pt]
\cos\theta&=\frac{x}{r} &\qquad \sec\theta&=\frac{r}{x}\quad[x\neq0]\\[6pt]
\tan\theta&=\frac{y}{x}\quad[x\neq0] &\qquad \cot\theta&=\frac{x}{y}\quad[y\neq0]
\end{aligned}$$
:::

::: warn
$x$ ও $y$ বসাতে হয় **চিহ্নসহ**, কিন্তু $r$ দূরত্ব বলে সবসময় **ধনাত্মক**। $(-3)^2=9$, $-9$ নয়; $r$ বের করতে এই ভুলটি প্রায়ই হয়।
:::

::: example উদাহরণ: প্রান্তিকবাহুর একটি বিন্দু জানা থাকলে
প্রমিত অবস্থানে $\theta$ কোণের প্রান্তিকবাহু $P(-3,4)$ বিন্দু দিয়ে যায়। $\theta$ কোণের ছয়টি অনুপাত নির্ণয় করো।

::: sol
::: fig চিত্র: $P(-3,4)$ বিন্দুর জন্য $r=5$
<svg viewBox="0 0 290 195" width="300" class="anim">
<line x1="36" y1="10" x2="36" y2="170" class="grid"/>
<line x1="62" y1="10" x2="62" y2="170" class="grid"/>
<line x1="88" y1="10" x2="88" y2="170" class="grid"/>
<line x1="114" y1="10" x2="114" y2="170" class="grid"/>
<line x1="140" y1="10" x2="140" y2="170" class="grid"/>
<line x1="166" y1="10" x2="166" y2="170" class="grid"/>
<line x1="192" y1="10" x2="192" y2="170" class="grid"/>
<line x1="218" y1="10" x2="218" y2="170" class="grid"/>
<line x1="20" y1="166" x2="240" y2="166" class="grid"/>
<line x1="20" y1="140" x2="240" y2="140" class="grid"/>
<line x1="20" y1="114" x2="240" y2="114" class="grid"/>
<line x1="20" y1="88" x2="240" y2="88" class="grid"/>
<line x1="20" y1="62" x2="240" y2="62" class="grid"/>
<line x1="20" y1="36" x2="240" y2="36" class="grid"/>
<line x1="22" y1="140" x2="255" y2="140" class="axis arrow2"/>
<line x1="140" y1="170" x2="140" y2="12" class="axis arrow2"/>
<text x="267" y="145" class="lbl" text-anchor="middle">X</text>
<text x="9" y="145" class="lbl" text-anchor="middle">X′</text>
<text x="153" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="155" y="172" class="lbl" text-anchor="middle">Y′</text>
<line x1="140" y1="140" x2="62" y2="36" pathLength="1" class="draw s1 sC thick"/>
<circle cx="62" cy="36" r="3" class="dot s1"/>
<text x="54" y="30" class="num s1" text-anchor="middle">P(−3, 4)</text>
<line x1="62" y1="36" x2="62" y2="140" pathLength="1" class="draw s2 sB"/>
<line x1="62" y1="140" x2="140" y2="140" pathLength="1" class="draw s2 sA thick"/>
<path d="M 73 140 v -11 h -11" class="thin s2"/>
<text x="54" y="93" class="num tB s2" text-anchor="end">4</text>
<text x="101" y="158" class="num tA s2" text-anchor="middle">3</text>
<text x="109" y="84" class="num tC s3" text-anchor="start">5</text>
<path d="M 162 140 A 22 22 0 0 0 126.8 122.4" pathLength="1" class="draw arc s3"/>
<text x="167" y="126" class="lbl s3" text-anchor="middle">θ</text>
<text x="150" y="157" class="lbl" text-anchor="middle">O</text>
</svg>
:::

এখানে $x=-3,\ y=4$।

$$r=\sqrt{(-3)^2+4^2}=\sqrt{9+16}=5$$

$$\sin\theta=\frac yr=\frac45 \qquad \cos\theta=\frac xr=-\frac35 \qquad \tan\theta=\frac yx=-\frac43$$
$$\cosec\theta=\frac ry=\frac54 \qquad \sec\theta=\frac rx=-\frac53 \qquad \cot\theta=\frac xy=-\frac34$$

$\theta$ দ্বিতীয় চতুর্ভাগের কোণ। $x$ ঋণাত্মক বলেই $\cos\theta$, $\sec\theta$, $\tan\theta$ ও $\cot\theta$ ঋণাত্মক হয়েছে।
:::
:::

#### লক্ষণীয় ১: কোন অনুপাত কখন নেই

$P$ ও $O$ ভিন্ন বিন্দু, তাই $r>0$। $\sin\theta=\dfrac yr$ ও $\cos\theta=\dfrac xr$-এর হর কখনো শূন্য হয় না, অর্থাৎ **যেকোনো কোণের $\sin$ ও $\cos$ আছে**। বাকি চারটির হরে $x$ বা $y$ থাকে, যা অক্ষের উপর শূন্য হয়ে যায়। শূন্য দিয়ে ভাগ করা যায় না বলে সেখানে অনুপাতটি সংজ্ঞায়িত নয়।

::: fig চিত্র: প্রান্তিকবাহু অক্ষের উপর থাকলে $P$ বিন্দুর স্থানাঙ্ক
<svg viewBox="0 0 500 255" width="480" class="anim">
<line x1="35" y1="110" x2="205" y2="110" class="axis arrow2"/>
<line x1="120" y1="190" x2="120" y2="25" class="axis arrow2"/>
<text x="217" y="115" class="lbl" text-anchor="middle">X</text>
<text x="22" y="115" class="lbl" text-anchor="middle">X′</text>
<text x="133" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="135" y="192" class="lbl" text-anchor="middle">Y′</text>
<line x1="120" y1="110" x2="182" y2="110" pathLength="1" class="draw s1 hl thick"/>
<circle cx="182" cy="110" r="3" class="dot s1"/>
<text x="170" y="98" class="num s1" text-anchor="middle">(r, 0)</text>
<line x1="120" y1="110" x2="58" y2="110" pathLength="1" class="draw s2 aux thick"/>
<circle cx="58" cy="110" r="3" class="dot s2"/>
<text x="70" y="98" class="num s2" text-anchor="middle">(−r, 0)</text>
<text x="120" y="222" class="bn b" text-anchor="middle">x-অক্ষের উপর: y = 0</text>
<text x="120" y="243" class="bn small" text-anchor="middle">cosec θ, cot θ নেই</text>
<line x1="290" y1="110" x2="460" y2="110" class="axis arrow2"/>
<line x1="375" y1="190" x2="375" y2="25" class="axis arrow2"/>
<text x="472" y="115" class="lbl" text-anchor="middle">X</text>
<text x="277" y="115" class="lbl" text-anchor="middle">X′</text>
<text x="388" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="390" y="192" class="lbl" text-anchor="middle">Y′</text>
<line x1="375" y1="110" x2="375" y2="50" pathLength="1" class="draw s3 hl thick"/>
<circle cx="375" cy="50" r="3" class="dot s3"/>
<text x="385" y="60" class="num s3" text-anchor="start">(0, r)</text>
<line x1="375" y1="110" x2="375" y2="165" pathLength="1" class="draw s4 aux thick"/>
<circle cx="375" cy="165" r="3" class="dot s4"/>
<text x="385" y="158" class="num s4" text-anchor="start">(0, −r)</text>
<text x="375" y="222" class="bn b" text-anchor="middle">y-অক্ষের উপর: x = 0</text>
<text x="375" y="243" class="bn small" text-anchor="middle">sec θ, tan θ নেই</text>
</svg>
:::

::: compare প্রান্তিকবাহু অক্ষের উপর থাকলে
| বিষয় | $x$-অক্ষের উপর | $y$-অক্ষের উপর |
|---|---|---|
| কোন কোণে | $0^\circ,\ 180^\circ,\ 360^\circ,\ldots$ | $90^\circ,\ 270^\circ,\ldots$ |
| কে শূন্য | $y=0$ | $x=0$ |
| সংজ্ঞায়িত নয় | $\cosec\theta,\ \cot\theta$ | $\sec\theta,\ \tan\theta$ |
| সংজ্ঞায়িত | $\sin\theta,\ \cos\theta,\ \tan\theta,\ \sec\theta$ | $\sin\theta,\ \cos\theta,\ \cot\theta,\ \cosec\theta$ |
:::

::: example উদাহরণ: প্রান্তিকবাহু $y$-অক্ষের উপর
$\theta=270^\circ$ কোণের ছয়টি অনুপাতের কোনগুলো আছে? মান কত?

::: sol
$270^\circ$ ঘুরলে রশ্মিটি ঋণাত্মক $y$-অক্ষের উপর আসে। তার উপর $P(0,-2)$ বিন্দু নিই। তাহলে $x=0,\ y=-2$ এবং $r=\sqrt{0^2+(-2)^2}=2$।

$$\sin270^\circ=\frac{-2}{2}=-1 \qquad \cos270^\circ=\frac02=0$$
$$\cosec270^\circ=\frac{2}{-2}=-1 \qquad \cot270^\circ=\frac{0}{-2}=0$$

$\tan270^\circ=\dfrac yx$ ও $\sec270^\circ=\dfrac rx$-এর হর $x=0$, তাই এ দুটি **সংজ্ঞায়িত নয়**।
:::
:::

::: warn
$\dfrac{0}{-2}=0$, এর মান আছে। কিন্তু $\dfrac{-2}{0}$ সংজ্ঞায়িত নয়। লব শূন্য আর হর শূন্য এক কথা নয়।
:::

#### লক্ষণীয় ২: বিন্দু বদলালে কি মান বদলায়?

সংজ্ঞায় বলা হয়েছে প্রান্তিকবাহুর *যেকোনো* বিন্দু নেওয়া যায়। ভিন্ন বিন্দু নিলেও যে একই মান আসবে, তা প্রমাণ করা দরকার।

::: fig চিত্র: প্রান্তিকবাহুর উপর দুটি বিন্দু $P$ ও $P_1$ (বামে প্রথম চতুর্ভাগ, ডানে তৃতীয় চতুর্ভাগ)
<svg viewBox="0 0 560 260" width="540" class="anim">
<line x1="60" y1="170" x2="250" y2="170" class="axis arrow2"/>
<line x1="110" y1="220" x2="110" y2="30" class="axis arrow2"/>
<text x="262" y="175" class="lbl" text-anchor="middle">X</text>
<text x="47" y="175" class="lbl" text-anchor="middle">X′</text>
<text x="123" y="34" class="lbl" text-anchor="middle">Y</text>
<text x="125" y="222" class="lbl" text-anchor="middle">Y′</text>
<line x1="110" y1="170" x2="228.9" y2="62.9" class="s1 arrow"/>
<text x="240.9" y="62.9" class="lbl s1" text-anchor="middle">A</text>
<path d="M 136 170 A 26 26 0 0 0 129.3 152.6" pathLength="1" class="draw arc s1"/>
<text x="148" y="158" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="162" cy="123.2" r="3" class="dot s2"/>
<line x1="162" y1="123.2" x2="162" y2="170" pathLength="1" class="draw s2 sA thick"/>
<circle cx="202.9" cy="86.4" r="3" class="dot s3"/>
<line x1="202.9" y1="86.4" x2="202.9" y2="170" pathLength="1" class="draw s3 sB thick"/>
<path d="M 154 170 v -8 h 8" class="thin s2"/>
<path d="M 194.9 170 v -8 h 8" class="thin s3"/>
<text x="162" y="189" class="lbl tA s2" text-anchor="middle">M</text>
<text x="202.9" y="189" class="lbl tB s3" text-anchor="middle">M<tspan dy="4" font-size="11">1</tspan></text>
<text x="153" y="116.2" class="lbl tA s2" text-anchor="end">P(x, y)</text>
<text x="193.9" y="77.4" class="lbl tB s3" text-anchor="end">P<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">(x</tspan><tspan dy="4" font-size="11">1</tspan><tspan dy="-4">, y</tspan><tspan dy="4" font-size="11">1</tspan><tspan dy="-4">)</tspan></text>
<text x="99" y="187" class="lbl" text-anchor="middle">O</text>
<line x1="300" y1="85" x2="510" y2="85" class="axis arrow2"/>
<line x1="445" y1="225" x2="445" y2="25" class="axis arrow2"/>
<text x="522" y="90" class="lbl" text-anchor="middle">X</text>
<text x="287" y="90" class="lbl" text-anchor="middle">X′</text>
<text x="458" y="29" class="lbl" text-anchor="middle">Y</text>
<text x="460" y="227" class="lbl" text-anchor="middle">Y′</text>
<line x1="445" y1="85" x2="326.1" y2="192.1" class="s1 arrow"/>
<text x="314.1" y="200.1" class="lbl s1" text-anchor="middle">A</text>
<path d="M 471 85 A 26 26 0 1 0 425.7 102.4" pathLength="1" class="draw arc s1"/>
<text x="473" y="63" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="393" cy="131.8" r="3" class="dot s2"/>
<line x1="393" y1="131.8" x2="393" y2="85" pathLength="1" class="draw s2 sA thick"/>
<circle cx="352.1" cy="168.6" r="3" class="dot s3"/>
<line x1="352.1" y1="168.6" x2="352.1" y2="85" pathLength="1" class="draw s3 sB thick"/>
<path d="M 401 85 v 8 h -8" class="thin s2"/>
<path d="M 360.1 85 v 8 h -8" class="thin s3"/>
<text x="393" y="76" class="lbl tA s2" text-anchor="middle">M</text>
<text x="352.1" y="76" class="lbl tB s3" text-anchor="middle">M<tspan dy="4" font-size="11">1</tspan></text>
<text x="402" y="145.8" class="lbl tA s2" text-anchor="start">P(x, y)</text>
<text x="361.1" y="182.6" class="lbl tB s3" text-anchor="start">P<tspan dy="4" font-size="11">1</tspan><tspan dy="-4">(x</tspan><tspan dy="4" font-size="11">1</tspan><tspan dy="-4">, y</tspan><tspan dy="4" font-size="11">1</tspan><tspan dy="-4">)</tspan></text>
<text x="458" y="102" class="lbl" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $\theta$ কোণের প্রান্তিকবাহু $OA$-এর উপর $P(x,y)$ ও $P_1(x_1,y_1)$ দুটি বিন্দু; $OP=r$, $OP_1=r_1$। দেখাতে হবে, দুটি বিন্দু থেকেই অনুপাতের মান একই।

**অঙ্কন:** $x$-অক্ষের উপর $PM$ ও $P_1M_1$ লম্ব আঁকি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle OPM$ ও $\triangle OP_1M_1$-এ $\angle OMP=\angle OM_1P_1=90^\circ$ | অঙ্কন অনুসারে |
| ২. $\angle POM=\angle P_1OM_1$ | একই কোণ |
| ৩. $\triangle OPM\sim\triangle OP_1M_1$ | দুটি কোণ সমান |
| ৪. $\dfrac{\lvert x\rvert}{\lvert x_1\rvert}=\dfrac{\lvert y\rvert}{\lvert y_1\rvert}=\dfrac{r}{r_1}$ | সদৃশ ত্রিভুজের অনুরূপ বাহু সমানুপাতিক |
| ৫. $\dfrac{x}{x_1}=\dfrac{y}{y_1}=\dfrac{r}{r_1}$ | $P$ ও $P_1$ একই চতুর্ভাগে, তাই $x,x_1$ একই চিহ্নের এবং $y,y_1$ একই চিহ্নের |
| ৬. $\dfrac{x}{r}=\dfrac{x_1}{r_1}$ এবং $\dfrac{y}{r}=\dfrac{y_1}{r_1}$ | ৫ নম্বর ধাপ সাজিয়ে লিখে |

সুতরাং

$$\sin\theta=\frac yr=\frac{y_1}{r_1},\qquad \cos\theta=\frac xr=\frac{x_1}{r_1},\qquad \tan\theta=\frac yx=\frac{y_1}{x_1}$$

বাকি তিনটি অনুপাতেও একই কথা খাটে। **(দেখানো হলো)**

প্রান্তিকবাহু কোনো অক্ষের উপর থাকলে ত্রিভুজ হয় না। তখন $x$ বা $y$ শূন্য এবং অপরটি $r$ বা $-r$, তাই মান এমনিতেই বিন্দুর উপর নির্ভর করে না।

::: formula সিদ্ধান্ত
ত্রিকোণমিতিক অনুপাতের মান শুধু $\theta$ কোণের উপর নির্ভর করে; প্রান্তিকবাহুর উপর কোন বিন্দু $P$ নেওয়া হলো তার উপর নির্ভর করে না।
:::

সংখ্যা দিয়ে মিলিয়ে দেখো। $(-3,-4)$ ও $(-6,-8)$ তৃতীয় চতুর্ভাগের একই প্রান্তিকবাহুর দুটি বিন্দু।

| বিন্দু | $r$ | $\sin\theta$ | $\cos\theta$ | $\tan\theta$ |
|---|---|---|---|---|
| $(-3,-4)$ | $5$ | $-\dfrac45$ | $-\dfrac35$ | $\dfrac43$ |
| $(-6,-8)$ | $10$ | $-\dfrac{8}{10}=-\dfrac45$ | $-\dfrac{6}{10}=-\dfrac35$ | $\dfrac86=\dfrac43$ |

::: tip
যে বিন্দু নিলে হিসাব সহজ হয় সেটিই নাও। প্রান্তিকবাহু অক্ষের উপর থাকলে $r=1$ নেওয়া সবচেয়ে সুবিধার, যেমন $(0,1)$ বা $(-1,0)$।
:::

#### লক্ষণীয় ৩: সূক্ষ্মকোণে দুই সংজ্ঞা একই

$\theta$ সূক্ষ্মকোণ হলে প্রান্তিকবাহু প্রথম চতুর্ভাগে থাকে, তাই $x$ ও $y$ দুটিই ধনাত্মক।

::: fig চিত্র: সূক্ষ্মকোণে ভূমি $=x$, লম্ব $=y$, অতিভুজ $=r$
<svg viewBox="0 0 300 215" width="290" class="anim">
<polygon points="60,170 210,170 210,60" class="fillA s4"/>
<line x1="30" y1="170" x2="265" y2="170" class="axis arrow2"/>
<line x1="60" y1="198" x2="60" y2="35" class="axis arrow2"/>
<text x="277" y="175" class="lbl" text-anchor="middle">X</text>
<text x="73" y="39" class="lbl" text-anchor="middle">Y</text>
<line x1="60" y1="170" x2="250.5" y2="30.3" class="s1 arrow"/>
<text x="262" y="34" class="lbl s1" text-anchor="middle">A</text>
<path d="M 92 170 A 32 32 0 0 0 85.8 151.1" pathLength="1" class="draw arc s1"/>
<text x="103" y="158" class="lbl s1" text-anchor="middle">θ</text>
<circle cx="210" cy="60" r="3" class="dot s2"/>
<text x="204" y="50" class="lbl s2" text-anchor="end">P(x, y)</text>
<line x1="210" y1="60" x2="210" y2="170" pathLength="1" class="draw s3 sB thick"/>
<path d="M 199 170 v -11 h 11" class="thin s3"/>
<text x="210" y="189" class="lbl s3" text-anchor="middle">M</text>
<text x="219" y="120" class="lbl tB s3" text-anchor="start">y</text>
<text x="135" y="189" class="lbl tA s3" text-anchor="middle">x</text>
<text x="128" y="106" class="lbl tC s3" text-anchor="end">r</text>
<text x="48" y="188" class="lbl" text-anchor="middle">O</text>
</svg>
:::

$\triangle OPM$-এ ভূমি $OM=x$, লম্ব $PM=y$, অতিভুজ $OP=r$। তাই যেমন

$$\sin\theta=\frac{\text{লম্ব}}{\text{অতিভুজ}}=\frac{PM}{OP}=\frac yr$$

অর্থাৎ (ক) অংশের ত্রিভুজের সংজ্ঞা আর (খ) অংশের স্থানাঙ্কের সংজ্ঞা একই মান দেয়। নতুন সংজ্ঞাটি পুরোনোটিকে বাতিল করে না, সব কোণের জন্য বাড়িয়ে নেয়।
