## ১২.৪ ভেক্টরের সাহায্যে জ্যামিতিক প্রমাণ: উদাহরণ ১-৫

এতক্ষণ যোগ, বিয়োগ আর স্কেলার গুণিতকের যত নিয়ম শিখেছ, এবার সেগুলো কাজে লাগানোর পালা। জ্যামিতির যে প্রমাণে আগে সর্বসম ত্রিভুজ খুঁজতে হতো, ভেক্টরে সেটাই হয়ে যায় কয়েক লাইনের বীজগণিত। কারণ একটি ভেক্টর **একসঙ্গে দুটি খবর** রাখে: কত লম্বা আর কোন দিকে।

::: cards প্রমাণের চারটি হাতিয়ার
- **ত্রিভুজবিধি**
  $\overrightarrow{AB}+\overrightarrow{BC}=\overrightarrow{AC}$ — মাঝের অক্ষর $B$ মিলে গিয়ে বাদ যায়।
- **বিয়োগের ত্রিভুজবিধি**
  $\overrightarrow{AC}-\overrightarrow{AB}=\overrightarrow{BC}$ — আদিবিন্দু একই হতে হবে।
- **বিপরীত ভেক্টর**
  $\overrightarrow{BA}=-\overrightarrow{AB}$ — অক্ষর উল্টালে চিহ্ন বদলায়।
- **মধ্যবিন্দু**
  $AB$ এর মধ্যবিন্দু $D$ হলে $\overrightarrow{AD}=\overrightarrow{DB}=\dfrac12\overrightarrow{AB}$
:::

### চিহ্নের নিয়ম ও একক ভেক্টর

::: concept উল্টোর উল্টো মানে আগের দিক
পূর্ব দিকে মুখ করে দাঁড়াও। একবার পেছন ফিরলে মুখ হবে পশ্চিমে, আরেকবার ফিরলে আবার পূর্বে। ভেক্টরের সামনে "$-$" চিহ্ন ঠিক এই পেছন ফেরার কাজটাই করে: দৈর্ঘ্য বদলায় না, শুধু দিক উল্টে যায়। তাই দুবার "$-$" দিলে আগের ভেক্টরই ফিরে আসে।
:::

::: formula চিহ্নের নিয়ম
যেকোনো ভেক্টর $\underline{a}$ ও স্কেলার $m$ এর জন্য
$$-(-\underline{a})=\underline{a} \qquad\qquad (-m)\underline{a}=m(-\underline{a})=-(m\underline{a})$$
:::

::: fig চিত্র: চিহ্নের নিয়ম, $m=2$ এর জন্য (বিন্দু চিহ্নিত প্রান্তটি আদিবিন্দু)
<svg viewBox="0 0 520 216" width="500" class="anim">
<line x1="150" y1="14" x2="150" y2="206" class="grid"/>
<line x1="230" y1="14" x2="230" y2="206" class="grid"/>
<line x1="310" y1="14" x2="310" y2="206" class="grid"/>
<line x1="150" y1="32" x2="230" y2="32" pathLength="1" class="draw s1 arrow thick "/>
<circle cx="150" cy="32" r="2.8" class="dot s1"/>
<text x="336" y="37" class="num s1" text-anchor="start"><tspan class="lbl" text-decoration="underline">a</tspan></text>
<line x1="230" y1="72" x2="150" y2="72" pathLength="1" class="draw s2 arrow thick hl"/>
<circle cx="230" cy="72" r="2.8" class="dot s2"/>
<text x="336" y="77" class="num s2" text-anchor="start">−<tspan class="lbl" text-decoration="underline">a</tspan></text>
<line x1="150" y1="112" x2="230" y2="112" pathLength="1" class="draw s3 arrow thick "/>
<circle cx="150" cy="112" r="2.8" class="dot s3"/>
<text x="336" y="117" class="num s3" text-anchor="start">−(−<tspan class="lbl" text-decoration="underline">a</tspan>) = <tspan class="lbl" text-decoration="underline">a</tspan></text>
<line x1="150" y1="152" x2="310" y2="152" pathLength="1" class="draw s4 arrow thick aux"/>
<circle cx="150" cy="152" r="2.8" class="dot s4"/>
<text x="336" y="157" class="num s4" text-anchor="start">2<tspan class="lbl" text-decoration="underline">a</tspan></text>
<line x1="310" y1="192" x2="150" y2="192" pathLength="1" class="draw s5 arrow thick hl"/>
<circle cx="310" cy="192" r="2.8" class="dot s5"/>
<text x="336" y="197" class="num s5" text-anchor="start">(−2)<tspan class="lbl" text-decoration="underline">a</tspan> = 2(−<tspan class="lbl" text-decoration="underline">a</tspan>) = −(2<tspan class="lbl" text-decoration="underline">a</tspan>)</text>
<text x="136" y="37" class="bn s1" text-anchor="end">মূল ভেক্টর</text>
<text x="136" y="77" class="bn s2" text-anchor="end">বিপরীত</text>
<text x="136" y="117" class="bn s3" text-anchor="end">বিপরীতের বিপরীত</text>
<text x="136" y="157" class="bn s4" text-anchor="end">দ্বিগুণ</text>
<text x="136" y="197" class="bn s5" text-anchor="end">উল্টো দিকে দ্বিগুণ</text>
</svg>
:::

::: formula $\underline{a}$ এর দিকে একক ভেক্টর $\hat{a}$
একক ভেক্টরের দৈর্ঘ্য $1$ একক (১২.৩ এ দেখেছ)। $\underline{a}\neq\underline{0}$ হলে $\underline{a}$ এর দিকে একক ভেক্টরকে $\hat{a}$ লেখা হয়:
$$\hat{a}=\frac{1}{\lvert\underline{a}\rvert}\,\underline{a} \qquad\text{অর্থাৎ}\qquad \underline{a}=\lvert\underline{a}\rvert\,\hat{a}$$
:::

দ্বিতীয় রূপটি পড়লে মানে দাঁড়ায়: **ভেক্টর = দৈর্ঘ্য × দিক**। $\lvert\underline{a}\rvert$ দৈর্ঘ্যের খবর দেয়, $\hat{a}$ দেয় শুধু দিকের খবর। তাই $\underline{a}$ এর দিকে $k$ একক $(k>0)$ দৈর্ঘ্যের ভেক্টর $k\hat{a}$, আর উল্টো দিকে $k$ একক দৈর্ঘ্যের ভেক্টর $-k\hat{a}$।

::: fig চিত্র: $\lvert\underline{a}\rvert=5$ হলে $\hat{a}=\dfrac15\underline{a}$ — দিক একই, দৈর্ঘ্য $1$
<svg viewBox="0 0 320 232" width="310" class="anim">
<line x1="50" y1="190" x2="270" y2="25" pathLength="1" class="draw s1 arrow"/>
<line x1="90.4" y1="152.2" x2="97.6" y2="161.8" class="thin s2"/>
<line x1="134.4" y1="119.2" x2="141.6" y2="128.8" class="thin s2"/>
<line x1="178.4" y1="86.2" x2="185.6" y2="95.8" class="thin s2"/>
<line x1="222.4" y1="53.2" x2="229.6" y2="62.8" class="thin s2"/>
<circle cx="50" cy="190" r="2.8" class="dot "/>
<line x1="71" y1="218" x2="115" y2="185" pathLength="1" class="draw s3 arrow thick hl"/>
<line x1="50" y1="190" x2="71" y2="218" class="dash thin s3"/>
<line x1="94" y1="157" x2="115" y2="185" class="dash thin s3"/>
<text x="142" y="92" class="bn s1" text-anchor="end"><tspan class="lbl" text-decoration="underline">a</tspan>, দৈর্ঘ্য 5 একক</text>
<text x="126" y="212" class="bn tB s3" text-anchor="start"><tspan class="lbl">â</tspan> , দৈর্ঘ্য 1 একক</text>
</svg>
:::

::: example উদাহরণ ১
দেখাও যে,

(ক) $-(-\underline{a})=\underline{a}$

(খ) $(-m)\underline{a}=m(-\underline{a})=-(m\underline{a})$, যেখানে $m$ একটি স্কেলার (পাঠ্যবইয়ে প্রথম রাশিটি $-m(\underline{a})$ আকারে লেখা)

(গ) $\underline{a}\neq\underline{0}$ হলে $\dfrac{1}{\lvert\underline{a}\rvert}\,\underline{a}$ একটি একক ভেক্টর, যার দিক ও $\underline{a}$ এর দিক একই

::: sol
**মূল কৌশল:** কোনো ভেক্টরের সাথে যা যোগ করলে $\underline{0}$ হয়, সেটাই তার বিপরীত ভেক্টর।

**(ক)** বিপরীত ভেক্টরের ধর্ম থেকে $\underline{a}+(-\underline{a})=\underline{0}$, অর্থাৎ বিনিময়বিধিতে
$$(-\underline{a})+\underline{a}=\underline{0}$$
একই ধর্ম $-\underline{a}$ ভেক্টরটির উপর প্রয়োগ করলে
$$(-\underline{a})+\{-(-\underline{a})\}=\underline{0}$$
দুটির ডানপক্ষ সমান, তাই
$$(-\underline{a})+\{-(-\underline{a})\}=(-\underline{a})+\underline{a}$$
বর্জনবিধি অনুসারে উভয় পক্ষ থেকে $-\underline{a}$ বাদ দিলে $-(-\underline{a})=\underline{a}$। **(দেখানো হলো)**

**(খ)** প্রথমে $m\underline{a}$ এর সাথে $(-m)\underline{a}$ যোগ করি।
$$\begin{aligned}
m\underline{a}+(-m)\underline{a} &= \{m+(-m)\}\underline{a} && [\text{বণ্টন সূত্র } (m+n)\underline{u}=m\underline{u}+n\underline{u}]\\
&= 0\,\underline{a}=\underline{0}
\end{aligned}$$
$$\therefore\ (-m)\underline{a}=-(m\underline{a}) \qquad\cdots\cdots(1)$$
এবার $m\underline{a}$ এর সাথে $m(-\underline{a})$ যোগ করি।
$$\begin{aligned}
m\underline{a}+m(-\underline{a}) &= m\{\underline{a}+(-\underline{a})\} && [\text{বণ্টন সূত্র } m(\underline{u}+\underline{v})=m\underline{u}+m\underline{v}]\\
&= m\,\underline{0}=\underline{0}
\end{aligned}$$
$$\therefore\ m(-\underline{a})=-(m\underline{a}) \qquad\cdots\cdots(2)$$
(1) ও (2) থেকে $(-m)\underline{a}=m(-\underline{a})=-(m\underline{a})$। **(দেখানো হলো)**

**(গ)** $\underline{a}\neq\underline{0}$, তাই $\lvert\underline{a}\rvert\neq0$; ফলে $\dfrac{1}{\lvert\underline{a}\rvert}$ একটি নির্দিষ্ট ধনাত্মক সংখ্যা। ধরি $\hat{a}=\dfrac{1}{\lvert\underline{a}\rvert}\,\underline{a}$।

- **দৈর্ঘ্য:** $m\underline{a}$ এর দৈর্ঘ্য $\lvert m\rvert\lvert\underline{a}\rvert$। এখানে $m=\dfrac{1}{\lvert\underline{a}\rvert}$ বলে $\lvert\hat{a}\rvert=\dfrac{1}{\lvert\underline{a}\rvert}\cdot\lvert\underline{a}\rvert=1$।
- **দিক:** ধনাত্মক সংখ্যা দিয়ে গুণ করলে দিক বদলায় না, তাই $\hat{a}$ ও $\underline{a}$ এর দিক একই।

সুতরাং $\hat{a}$ হলো $\underline{a}$ এর দিকে একক ভেক্টর। **(দেখানো হলো)**
:::
:::

::: warn
$\underline{a}=\underline{0}$ হলে $\hat{a}$ লেখা যায় না। তখন $\lvert\underline{a}\rvert=0$, আর $\dfrac10$ অর্থহীন; তা ছাড়া শূন্য ভেক্টরের নির্দিষ্ট দিকও নেই।
:::

### এক ভেক্টরকে অন্য ভেক্টরের মাধ্যমে প্রকাশ

::: concept ঘুরপথে যাও, একই জায়গায় পৌঁছাও
$A$ থেকে $C$ তে সোজা যেতে পারো, আবার $A\to D\to C$ ঘুরেও যেতে পারো; শুরু আর শেষ একই বলে মোট সরণ সমান। কোনো ভেক্টর প্রকাশ করতে হলে তাই এমন একটি **ঘুরপথ** খোঁজো যার প্রতিটি টুকরো তোমার জানা। কোনো টুকরোয় তীরের উল্টো দিকে হাঁটলে তার আগে "$-$" বসবে।
:::

::: example উদাহরণ ২
$ABCD$ সামান্তরিকের কর্ণদ্বয় $AC$ ও $BD$।

(ক) $\overrightarrow{AC}$ ও $\overrightarrow{BD}$ কে $\overrightarrow{AB}$ ও $\overrightarrow{AD}$ এর মাধ্যমে প্রকাশ করো।

(খ) $\overrightarrow{AB}$ ও $\overrightarrow{AD}$ কে $\overrightarrow{AC}$ ও $\overrightarrow{BD}$ এর মাধ্যমে প্রকাশ করো।

::: sol
**(ক)** সামান্তরিকের বিপরীত বাহু সমান ও সমান্তরাল, তাই $\overrightarrow{DC}=\overrightarrow{AB}$।

$\triangle ADC$ তে ত্রিভুজবিধি থেকে
$$\overrightarrow{AC}=\overrightarrow{AD}+\overrightarrow{DC}=\overrightarrow{AD}+\overrightarrow{AB}$$
$\triangle ABD$ তে ত্রিভুজবিধি থেকে
$$\overrightarrow{AB}+\overrightarrow{BD}=\overrightarrow{AD} \quad\Rightarrow\quad \overrightarrow{BD}=\overrightarrow{AD}-\overrightarrow{AB}$$

::: fig চিত্র: $ABCD$ সামান্তরিক, কর্ণদ্বয়ের ছেদবিন্দু $O$
<svg viewBox="0 0 370 226" width="350" class="anim">
<line x1="60" y1="200" x2="240" y2="200" pathLength="1" class="draw s1 aux arrow thick"/>
<line x1="60" y1="200" x2="130" y2="60" pathLength="1" class="draw s2 hl arrow thick"/>
<line x1="130" y1="60" x2="310" y2="60" pathLength="1" class="draw s3 aux arrow"/>
<line x1="240" y1="200" x2="310" y2="60" pathLength="1" class="draw s3 hl arrow"/>
<line x1="60" y1="200" x2="310" y2="60" pathLength="1" class="draw s4 arrow"/>
<line x1="240" y1="200" x2="130" y2="60" pathLength="1" class="draw s5 arrow"/>
<circle cx="185" cy="130" r="2.8" class="dot s6"/>
<text x="187" y="118" class="lbl s6" text-anchor="middle">O</text>
<text x="46" y="212" class="lbl" text-anchor="middle">A</text>
<text x="254" y="212" class="lbl" text-anchor="middle">B</text>
<text x="324" y="56" class="lbl" text-anchor="middle">C</text>
<text x="116" y="56" class="lbl" text-anchor="middle">D</text>
</svg>
:::

**(খ)** সামান্তরিকের কর্ণদ্বয় পরস্পরকে সমদ্বিখণ্ডিত করে (ভেক্টর দিয়ে এর প্রমাণ উদাহরণ ৪ এ আছে)। তাই $\overrightarrow{AO}=\dfrac12\overrightarrow{AC}$, $\overrightarrow{OB}=\dfrac12\overrightarrow{DB}$ এবং $\overrightarrow{OD}=\dfrac12\overrightarrow{BD}$।
$$\begin{aligned}
\overrightarrow{AB} &= \overrightarrow{AO}+\overrightarrow{OB} \\
&= \frac12\overrightarrow{AC}+\frac12\overrightarrow{DB} \\
&= \frac12\overrightarrow{AC}-\frac12\overrightarrow{BD} && [\because \overrightarrow{DB}=-\overrightarrow{BD}]
\end{aligned}$$
$$\overrightarrow{AD}=\overrightarrow{AO}+\overrightarrow{OD}=\frac12\overrightarrow{AC}+\frac12\overrightarrow{BD}$$

**যাচাই:** (ক) এর মান (খ) এর ডানপক্ষে বসাই।
$$\begin{aligned}
\frac12(\overrightarrow{AD}+\overrightarrow{AB})-\frac12(\overrightarrow{AD}-\overrightarrow{AB}) &= \overrightarrow{AB}\\
\frac12(\overrightarrow{AD}+\overrightarrow{AB})+\frac12(\overrightarrow{AD}-\overrightarrow{AB}) &= \overrightarrow{AD}
\end{aligned}$$

**উত্তর:** (ক) $\overrightarrow{AC}=\overrightarrow{AD}+\overrightarrow{AB}$, $\overrightarrow{BD}=\overrightarrow{AD}-\overrightarrow{AB}$

(খ) $\overrightarrow{AB}=\dfrac12\overrightarrow{AC}-\dfrac12\overrightarrow{BD}$, $\overrightarrow{AD}=\dfrac12\overrightarrow{AC}+\dfrac12\overrightarrow{BD}$
:::
:::

::: tip
(খ) অংশ বীজগণিতের সহসমীকরণের মতোও করা যায়: (ক) এর সমীকরণ দুটি যোগ করলে $\overrightarrow{AC}+\overrightarrow{BD}=2\overrightarrow{AD}$ এবং প্রথমটি থেকে দ্বিতীয়টি বিয়োগ করলে $\overrightarrow{AC}-\overrightarrow{BD}=2\overrightarrow{AB}$। এই পথে কর্ণ সমদ্বিখণ্ডনের তথ্যটি লাগে না।
:::

::: example বাড়তি উদাহরণ ধ: ঘুরপথে মধ্যবিন্দু পর্যন্ত
$ABCD$ সামান্তরিকে $\overrightarrow{AB}=\underline{a}$, $\overrightarrow{AD}=\underline{b}$ এবং $BC$ এর মধ্যবিন্দু $M$। $\overrightarrow{AM}$ ও $\overrightarrow{DM}$ কে $\underline{a}$, $\underline{b}$ এর মাধ্যমে প্রকাশ করো।

::: fig চিত্র: $M$, $BC$ এর মধ্যবিন্দু
<svg viewBox="0 0 370 226" width="340" class="anim">
<line x1="60" y1="200" x2="240" y2="200" pathLength="1" class="draw s1 aux arrow thick"/>
<line x1="60" y1="200" x2="130" y2="60" pathLength="1" class="draw s1 hl arrow thick"/>
<line x1="130" y1="60" x2="310" y2="60" pathLength="1" class="draw s2 "/>
<line x1="240" y1="200" x2="310" y2="60" pathLength="1" class="draw s2 "/>
<circle cx="275" cy="130" r="2.8" class="dot s3"/>
<line x1="60" y1="200" x2="275" y2="130" pathLength="1" class="draw s4 arrow sC"/>
<line x1="130" y1="60" x2="275" y2="130" pathLength="1" class="draw s5 arrow sD"/>
<text x="290" y="136" class="lbl s3" text-anchor="middle">M</text>
<text x="150" y="219" class="lbl s1" text-anchor="middle"><tspan class="lbl" text-decoration="underline">a</tspan></text>
<text x="80" y="130" class="lbl s1" text-anchor="middle"><tspan class="lbl" text-decoration="underline">b</tspan></text>
<text x="46" y="212" class="lbl" text-anchor="middle">A</text>
<text x="254" y="212" class="lbl" text-anchor="middle">B</text>
<text x="324" y="56" class="lbl" text-anchor="middle">C</text>
<text x="116" y="56" class="lbl" text-anchor="middle">D</text>
</svg>
:::

::: sol
সামান্তরিকে $\overrightarrow{BC}=\overrightarrow{AD}=\underline{b}$ এবং $\overrightarrow{DC}=\overrightarrow{AB}=\underline{a}$। $M$ মধ্যবিন্দু বলে $\overrightarrow{BM}=\dfrac12\underline{b}$ এবং $\overrightarrow{CM}=-\overrightarrow{MC}=-\dfrac12\underline{b}$।

$A\to B\to M$ পথে: $\overrightarrow{AM}=\overrightarrow{AB}+\overrightarrow{BM}=\underline{a}+\dfrac12\underline{b}$

$D\to C\to M$ পথে: $\overrightarrow{DM}=\overrightarrow{DC}+\overrightarrow{CM}=\underline{a}-\dfrac12\underline{b}$

**যাচাই:** $\overrightarrow{AM}-\overrightarrow{DM}=\underline{b}$; আবার $\overrightarrow{AD}+\overrightarrow{DM}=\overrightarrow{AM}$ থেকেও $\overrightarrow{AM}-\overrightarrow{DM}=\overrightarrow{AD}=\underline{b}$।

**উত্তর:** $\overrightarrow{AM}=\underline{a}+\dfrac12\underline{b}$, $\overrightarrow{DM}=\underline{a}-\dfrac12\underline{b}$
:::
:::

### মধ্যবিন্দুর অবস্থান ভেক্টর

জ্যামিতির প্রমাণে মধ্যবিন্দু বারবার আসে। তাই এর অবস্থান ভেক্টর একবার বের করে রাখলে অনেক কাজ এক লাইনে হয়ে যায়।

::: formula মধ্যবিন্দুর সূত্র
কোনো মূলবিন্দু $O$ এর সাপেক্ষে $A$ ও $B$ এর অবস্থান ভেক্টর $\underline{a}$ ও $\underline{b}$ এবং $AB$ এর মধ্যবিন্দু $M$ হলে
$$\overrightarrow{OM}=\frac{\underline{a}+\underline{b}}{2}$$
:::

::: fig চিত্র: $\overrightarrow{OM}$ হলো $\underline{a}$ ও $\underline{b}$ এর গড়
<svg viewBox="0 0 370 224" width="340" class="anim">
<line x1="60" y1="200" x2="110" y2="50" pathLength="1" class="draw s1 aux arrow"/>
<line x1="60" y1="200" x2="320" y2="130" pathLength="1" class="draw s1 aux arrow"/>
<line x1="110" y1="50" x2="320" y2="130" pathLength="1" class="draw s2 "/>
<circle cx="215" cy="90" r="2.8" class="dot s3"/>
<line x1="60" y1="200" x2="215" y2="90" pathLength="1" class="draw s4 hl arrow thick"/>
<circle cx="60" cy="200" r="2.8" class="dot "/>
<text x="46" y="212" class="lbl" text-anchor="middle">O</text>
<text x="104" y="40" class="lbl s1" text-anchor="middle">A</text>
<text x="334" y="138" class="lbl s1" text-anchor="middle">B</text>
<text x="221" y="80" class="lbl s3" text-anchor="middle">M</text>
<text x="70" y="126" class="lbl s1" text-anchor="middle"><tspan class="lbl" text-decoration="underline">a</tspan></text>
<text x="200" y="182" class="lbl s1" text-anchor="middle"><tspan class="lbl" text-decoration="underline">b</tspan></text>
<line x1="161" y1="65" x2="158" y2="74.4" class="thin s3"/>
<line x1="269.5" y1="105" x2="266" y2="114.4" class="thin s3"/>
</svg>
:::

**কেন সত্য:** $O\to A\to M$ পথে যাই। এখানে $\overrightarrow{AB}=\underline{b}-\underline{a}$ এবং $\overrightarrow{AM}=\dfrac12\overrightarrow{AB}$।
$$\begin{aligned}
\overrightarrow{OM} &= \overrightarrow{OA}+\overrightarrow{AM} \\
&= \underline{a}+\frac12(\underline{b}-\underline{a}) \\
&= \frac12\underline{a}+\frac12\underline{b}=\frac{\underline{a}+\underline{b}}{2}
\end{aligned}$$
