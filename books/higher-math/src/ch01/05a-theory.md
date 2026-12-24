## ১.৫ বাস্তব সমস্যা সমাধানে সেট

"কতজন দুটোই পারে?", "কতজন একটিও নেয়নি?" — এমন প্রশ্নে একই মানুষ একাধিক দলে থাকতে পারে, তাই শুধু যোগ-বিয়োগে ভুল হয়। ভেনচিত্রের প্রতিটি অঞ্চলে সদস্যসংখ্যা লিখে নিলে প্রত্যেকে ঠিক একবার করে গোনা হয়।

::: concept ভেনচিত্রের প্রতিটি অঞ্চল একটি আলাদা দল
এতদিন ভেনচিত্রের ভেতরে *উপাদান* লিখেছ। এবার লিখবে *উপাদানের সংখ্যা*।

ধরো, $10$ জন বন্ধুর মধ্যে $6$ জন চা, $5$ জন কফি এবং $3$ জন দুটোই পছন্দ করে। $6+5=11$, অথচ বন্ধু মাত্র $10$ জন! কারণ, যে $3$ জন দুটোই পছন্দ করে, তাদের দুবার গোনা হয়েছে। অঞ্চলে ভাগ করলে গোলমাল থাকে না:

- শুধু চা: $6-3=3$ জন
- চা ও কফি দুটোই: $3$ জন
- শুধু কফি: $5-3=2$ জন
- কোনোটিই নয়: $10-(3+3+2)=2$ জন
:::

::: fig চিত্র: চা ($A$) ও কফি ($B$) — চারটি অঞ্চলের যোগফল $3+3+2+2=10$
<svg viewBox="0 0 320 215" width="310" class="anim">
<rect x="20" y="24" width="280" height="172" class="s1"/>
<path d="M 160 56 A 66 66 0 1 0 160 168 A 66 66 0 0 1 160 56 Z" class="fillA s4"/>
<path d="M 160 56 A 66 66 0 1 1 160 168 A 66 66 0 0 0 160 56 Z" class="fillC s5"/>
<path d="M 160 56 A 66 66 0 0 1 160 168 A 66 66 0 0 1 160 56 Z" class="fillB s3"/>
<circle cx="125" cy="112" r="66" pathLength="1" class="draw s2 sA"/>
<circle cx="195" cy="112" r="66" pathLength="1" class="draw s2 sC"/>
<text x="20" y="16" class="lbl s1" text-anchor="start">n<tspan class="num" font-style="normal">(</tspan>U<tspan class="num" font-style="normal">)</tspan> <tspan class="num" font-style="normal">=</tspan> <tspan class="num" font-style="normal">10</tspan></text>
<text x="70" y="48" class="lbl tA s2" text-anchor="middle">A</text>
<text x="250" y="48" class="lbl tC s2" text-anchor="middle">B</text>
<text x="92" y="116" class="num s4" text-anchor="middle">3</text>
<text x="160" y="116" class="num s3" text-anchor="middle">3</text>
<text x="228" y="116" class="num s5" text-anchor="middle">2</text>
<text x="272" y="186" class="num s6" text-anchor="middle">2</text>
</svg>
:::

### প্রশ্নের ভাষা থেকে সেটের ভাষা

অঙ্কের অর্ধেক কাজ হলো কথাটি কোন অঞ্চলকে বোঝাচ্ছে তা ধরা। এখানে $U$ সবার সেট এবং $A$, $B$ দুটি দল।

| প্রশ্নের কথা | সেট | সংখ্যা |
|:---|---|---|
| $A$ ও $B$ দুটোই / উভয় | $A\cap B$ | $n(A\cap B)$ |
| অন্তত একটি / কমপক্ষে একটি | $A\cup B$ | $n(A)+n(B)-n(A\cap B)$ |
| কেবল $A$ / শুধু $A$ / $A$ কিন্তু $B$ নয় | $A\setminus B=A\cap B'$ | $n(A)-n(A\cap B)$ |
| ঠিক একটি | $(A\setminus B)\cup(B\setminus A)$ | $n(A\cup B)-n(A\cap B)$ |
| কোনোটিই নয় | $(A\cup B)'$ | $n(U)-n(A\cup B)$ |
| প্রত্যেকে অন্তত একটি | $A\cup B=U$ | $n(A\cup B)=n(U)$ |

::: formula দুই সেটের সদস্যসংখ্যার সূত্র
$A$ ও $B$ সান্ত সেট হলে,
$$n(A\cup B)=n(A)+n(B)-n(A\cap B)$$
$$n(A)=n(A\setminus B)+n(A\cap B)$$
$A$ ও $B$ নিশ্ছেদ হলে $n(A\cap B)=0$, তখন $n(A\cup B)=n(A)+n(B)$।
:::

**কেন সত্য:** $A\setminus B$, $A\cap B$ ও $B\setminus A$ অঞ্চল তিনটি পরস্পর নিশ্ছেদ। $n(A)+n(B)$ যোগ করলে প্রথম ও তৃতীয় অঞ্চল একবার, কিন্তু মাঝের $A\cap B$ দুবার গোনা হয়। তাই একবার $n(A\cap B)$ বিয়োগ করলেই প্রত্যেকে ঠিক একবার গণনায় থাকে।

::: steps দুই সেটের সমস্যা সমাধানের ধাপ
1. **নাম দাও:** সবার সেট ও দল দুটির সেট কোনটি, তা লিখে নাও।
2. **তথ্য লেখো:** প্রতিটি সংখ্যাকে $n(\cdot)$ দিয়ে লেখো; অজানা সংখ্যাকে $x$ ধরো।
3. **মাঝখান আগে:** ভেনচিত্রে প্রথমে $n(A\cap B)$ বসাও।
4. **দুই পাশ:** $n(A)$ ও $n(B)$ থেকে মাঝের সংখ্যা বাদ দিয়ে "শুধু" অঞ্চল দুটি পূরণ করো।
5. **সমীকরণ ও যাচাই:** সূত্র বসিয়ে অজানা বের করো; শেষে সব অঞ্চলের যোগফল মোট সংখ্যার সমান কি না দেখো।
:::

::: example উদাহরণ ১৫
$50$ জন লোকের মধ্যে $35$ জন ইংরেজি বলতে পারে, $25$ জন ইংরেজি ও বাংলা দুটোই বলতে পারে। প্রত্যেকেই ভাষা দুটির অন্তত একটি বলতে পারে। কতজন বাংলা বলতে পারে? কতজন কেবল বাংলা বলতে পারে?

::: sol
ধরি, সব লোকের সেট $S$, ইংরেজি বলতে পারা লোকের সেট $E$ এবং বাংলা বলতে পারা লোকের সেট $B$।

দেওয়া আছে, $n(S)=50$, $n(E)=35$, $n(E\cap B)=25$। প্রত্যেকে অন্তত একটি ভাষা পারে, তাই $E\cup B=S$, অর্থাৎ $n(E\cup B)=50$।

**কতজন বাংলা পারে:** ধরি, $n(B)=x$।
$$\begin{aligned}
n(E\cup B)&=n(E)+n(B)-n(E\cap B)\\
50&=35+x-25\\
50&=10+x\\
x&=40
\end{aligned}$$

**কতজন কেবল বাংলা পারে:** এদের সেট $B\setminus E$।
$$\begin{aligned}
n(B\setminus E)&=n(B)-n(E\cap B)\\
&=40-25\\
&=15
\end{aligned}$$

::: fig চিত্র: মাঝের $25$ আগে, তারপর শুধু ইংরেজি $35-25=10$, শেষে শুধু বাংলা $15$
<svg viewBox="0 0 320 215" width="310" class="anim">
<rect x="20" y="24" width="280" height="172" class="s1"/>
<path d="M 160 56 A 66 66 0 1 0 160 168 A 66 66 0 0 1 160 56 Z" class="fillA s4"/>
<path d="M 160 56 A 66 66 0 1 1 160 168 A 66 66 0 0 0 160 56 Z" class="fillC s5"/>
<path d="M 160 56 A 66 66 0 0 1 160 168 A 66 66 0 0 1 160 56 Z" class="fillB s3"/>
<circle cx="125" cy="112" r="66" pathLength="1" class="draw s2 sA"/>
<circle cx="195" cy="112" r="66" pathLength="1" class="draw s2 sC"/>
<text x="20" y="16" class="lbl s1" text-anchor="start">n<tspan class="num" font-style="normal">(</tspan>S<tspan class="num" font-style="normal">)</tspan> <tspan class="num" font-style="normal">=</tspan> <tspan class="num" font-style="normal">50</tspan></text>
<text x="70" y="48" class="lbl tA s2" text-anchor="middle">E</text>
<text x="250" y="48" class="lbl tC s2" text-anchor="middle">B</text>
<text x="92" y="106" class="lbl s4" text-anchor="middle">E∖B</text>
<text x="92" y="126" class="num s4" text-anchor="middle">10</text>
<text x="160" y="106" class="lbl s3" text-anchor="middle">E∩B</text>
<text x="160" y="126" class="num s3" text-anchor="middle">25</text>
<text x="228" y="106" class="lbl s5" text-anchor="middle">B∖E</text>
<text x="228" y="126" class="num s5" text-anchor="middle">15</text>
</svg>
:::

**যাচাই:** $10+25+15=50$।

**উত্তর:** বাংলা বলতে পারে $40$ জন এবং কেবল বাংলা বলতে পারে $15$ জন।
:::
:::

::: tip
সবাই অন্তত একটি দলে থাকলে "কেবল বাংলা" এক ধাপেই বের হয়: যারা ইংরেজি পারে না, তারা সবাই কেবল বাংলা পারে। তাই $n(B\setminus E)=50-35=15$।
:::

::: warn
"বাংলা বলতে পারে" ও "কেবল বাংলা বলতে পারে" এক কথা নয়। প্রথমটি পুরো $B$ বৃত্ত (এখানে $40$), দ্বিতীয়টি বৃত্তের শুধু $E$-এর বাইরের অংশ (এখানে $15$)।
:::

### তিনটি সেট: কেন্দ্র থেকে বাইরের দিকে

তিনটি বৃত্ত পরস্পরকে ছেদ করলে বৃত্তগুলোর ভেতরে $7$টি এবং বাইরে $1$টি, মোট $8$টি অঞ্চল হয়। অঞ্চলগুলো পূরণের ক্রমটিই আসল কৌশল।

::: fig চিত্র: অঞ্চল পূরণের ক্রম — ১ (তিনটিই), ২ (ঠিক দুটি), ৩ (ঠিক একটি), ৪ (কোনোটিই নয়)
<svg viewBox="0 0 360 300" width="320" class="anim">
<rect x="20" y="28" width="320" height="256" class="s1"/>
<text x="20" y="20" class="lbl s1" text-anchor="start">U</text>
<path d="M 180 249.9 A 72 72 0 0 1 148.1 185.6 A 72 72 0 0 1 108.1 125.4 A 72 72 0 1 0 180 249.9 Z" class="fillA s5"/>
<path d="M 180 249.9 A 72 72 0 0 0 211.9 185.6 A 72 72 0 0 0 251.9 125.4 A 72 72 0 1 1 180 249.9 Z" class="fillA s5"/>
<path d="M 108.1 125.4 A 72 72 0 0 1 180 130.1 A 72 72 0 0 1 251.9 125.4 A 72 72 0 1 0 108.1 125.4 Z" class="fillA s5"/>
<path d="M 180 249.9 A 72 72 0 0 0 211.9 185.6 A 72 72 0 0 1 148.1 185.6 A 72 72 0 0 0 180 249.9 Z" class="fillC s4"/>
<path d="M 108.1 125.4 A 72 72 0 0 1 180 130.1 A 72 72 0 0 0 148.1 185.6 A 72 72 0 0 1 108.1 125.4 Z" class="fillC s4"/>
<path d="M 251.9 125.4 A 72 72 0 0 0 180 130.1 A 72 72 0 0 1 211.9 185.6 A 72 72 0 0 0 251.9 125.4 Z" class="fillC s4"/>
<path d="M 180 130.1 A 72 72 0 0 1 211.9 185.6 A 72 72 0 0 1 148.1 185.6 A 72 72 0 0 1 180 130.1 Z" class="fillB s3"/>
<circle cx="140" cy="190" r="72" pathLength="1" class="draw s2"/>
<circle cx="220" cy="190" r="72" pathLength="1" class="draw s2"/>
<circle cx="180" cy="121" r="72" pathLength="1" class="draw s2"/>
<text x="72" y="254" class="lbl s2" text-anchor="middle">A</text>
<text x="288" y="254" class="lbl s2" text-anchor="middle">B</text>
<text x="252" y="78" class="lbl s2" text-anchor="middle">C</text>
<text x="180" y="173" class="bn b big s3" text-anchor="middle">১</text>
<text x="180" y="219" class="bn b big s4" text-anchor="middle">২</text>
<text x="137" y="148" class="bn b big s4" text-anchor="middle">২</text>
<text x="223" y="148" class="bn b big s4" text-anchor="middle">২</text>
<text x="106" y="220" class="bn b big s5" text-anchor="middle">৩</text>
<text x="254" y="220" class="bn b big s5" text-anchor="middle">৩</text>
<text x="180" y="88" class="bn b big s5" text-anchor="middle">৩</text>
<text x="312" y="270" class="bn b big s6" text-anchor="middle">৪</text>
</svg>
:::

::: steps তিন সেটের ভেনচিত্র পূরণের ধাপ
1. **কেন্দ্র:** $n(A\cap B\cap C)$ বসাও। না জানা থাকলে একটি চলক ধরো।
2. **ঠিক দুটি:** প্রতিটি জোড়ার সংখ্যা থেকে কেন্দ্র বাদ দাও; যেমন $n(A\cap B)-n(A\cap B\cap C)$।
3. **ঠিক একটি:** বৃত্তের মোট সংখ্যা থেকে তার ভেতরে আগে বসানো তিনটি সংখ্যা বাদ দাও।
4. **বাইরে:** $n(U)$ থেকে ভেতরের সাতটি সংখ্যার যোগফল বাদ দাও।
:::

::: warn "$A$ ও $B$" বনাম "$A$ ও $B$ কিন্তু $C$ নয়"
"$10$ জন $A$ ও $B$ নিয়েছে" বললে যারা তিনটিই নিয়েছে তারাও এই $10$ জনের মধ্যে আছে; তাই কেন্দ্র বাদ দিতে হবে। কিন্তু "$7$ জন $A$ ও $B$ নিয়েছে, $C$ নয়" বললে $7$ সরাসরি অঞ্চলে বসবে, কিছু বাদ যাবে না।
:::

::: example উদাহরণ ১৬
একটি শ্রেণির $35$ জন বালিকার প্রত্যেকে দৌড়, সাঁতার ও নাচের কমপক্ষে একটি পছন্দ করে। তাদের মধ্যে $15$ জন দৌড় পছন্দ করে; $4$ জন সাঁতার, দৌড় ও নাচ তিনটিই; $2$ জন শুধু দৌড়; $7$ জন দৌড় ও সাঁতার কিন্তু নাচ নয়; $x$ জন সাঁতার ও নাচ কিন্তু দৌড় নয়; $2x$ জন শুধু নাচ এবং $2$ জন শুধু সাঁতার পছন্দ করে।

(ক) তথ্যগুলো ভেনচিত্রে দেখাও।

(খ) $x$ নির্ণয় করো।

(গ) যারা দৌড় ও নাচ পছন্দ করে কিন্তু সাঁতার নয়, তাদের সেটের মাধ্যমে প্রকাশ করো।

(ঘ) কতজন বালিকা দৌড় ও নাচ পছন্দ করে কিন্তু সাঁতার পছন্দ করে না?

::: sol
**(ক)** ধরি, দৌড় পছন্দ করা বালিকাদের সেট $J$, সাঁতারের সেট $S$ এবং নাচের সেট $D$। দৌড় ও নাচ কিন্তু সাঁতার নয় — এই অঞ্চলের সংখ্যা দেওয়া নেই, তাই সেটি $y$ ধরি।

::: fig চিত্র: দৌড় ($J$), সাঁতার ($S$) ও নাচ ($D$); মোট $35$ জন
<svg viewBox="0 0 360 300" width="320" class="anim">
<rect x="20" y="28" width="320" height="256" class="s1"/>
<text x="20" y="20" class="lbl s1" text-anchor="start">n<tspan class="num" font-style="normal">(</tspan>U<tspan class="num" font-style="normal">)</tspan> <tspan class="num" font-style="normal">=</tspan> <tspan class="num" font-style="normal">35</tspan></text>
<path d="M 180 249.9 A 72 72 0 0 1 148.1 185.6 A 72 72 0 0 1 108.1 125.4 A 72 72 0 1 0 180 249.9 Z" class="fillA s5"/>
<path d="M 180 249.9 A 72 72 0 0 0 211.9 185.6 A 72 72 0 0 0 251.9 125.4 A 72 72 0 1 1 180 249.9 Z" class="fillA s5"/>
<path d="M 108.1 125.4 A 72 72 0 0 1 180 130.1 A 72 72 0 0 1 251.9 125.4 A 72 72 0 1 0 108.1 125.4 Z" class="fillA s5"/>
<path d="M 180 249.9 A 72 72 0 0 0 211.9 185.6 A 72 72 0 0 1 148.1 185.6 A 72 72 0 0 0 180 249.9 Z" class="fillC s4"/>
<path d="M 108.1 125.4 A 72 72 0 0 1 180 130.1 A 72 72 0 0 0 148.1 185.6 A 72 72 0 0 1 108.1 125.4 Z" class="fillC s4"/>
<path d="M 251.9 125.4 A 72 72 0 0 0 180 130.1 A 72 72 0 0 1 211.9 185.6 A 72 72 0 0 0 251.9 125.4 Z" class="fillC s4"/>
<path d="M 180 130.1 A 72 72 0 0 1 211.9 185.6 A 72 72 0 0 1 148.1 185.6 A 72 72 0 0 1 180 130.1 Z" class="fillB s3"/>
<circle cx="140" cy="190" r="72" pathLength="1" class="draw s2"/>
<circle cx="220" cy="190" r="72" pathLength="1" class="draw s2"/>
<circle cx="180" cy="121" r="72" pathLength="1" class="draw s2"/>
<text x="72" y="254" class="lbl s2" text-anchor="middle">J</text>
<text x="288" y="254" class="lbl s2" text-anchor="middle">S</text>
<text x="252" y="78" class="lbl s2" text-anchor="middle">D</text>
<text x="180" y="173" class="num s3" text-anchor="middle">4</text>
<text x="180" y="219" class="num s4" text-anchor="middle">7</text>
<text x="137" y="148" class="lbl s4" text-anchor="middle">y</text>
<text x="223" y="148" class="lbl s4" text-anchor="middle">x</text>
<text x="106" y="220" class="num s5" text-anchor="middle">2</text>
<text x="254" y="220" class="num s5" text-anchor="middle">2</text>
<text x="180" y="88" class="lbl s5" text-anchor="middle"><tspan class="num" font-style="normal">2</tspan>x</text>
</svg>
:::

**(খ)** দৌড় পছন্দ করে $15$ জন, তাই দৌড় পছন্দ করে না এমন বালিকা
$$n(J')=35-15=20$$
ভেনচিত্রে $J$ বৃত্তের বাইরে তিনটি অঞ্চল আছে: $2x$, $x$ ও $2$। প্রত্যেকে অন্তত একটি পছন্দ করে বলে তিন বৃত্তের বাইরে কেউ নেই। সুতরাং
$$\begin{aligned}
2x+x+2&=20\\
3x&=18\\
x&=6
\end{aligned}$$

**(গ)** দৌড় ও নাচ দুটোই পছন্দ করে বলে তারা $J\cap D$-তে আছে, আর সাঁতার পছন্দ করে না বলে $S'$-এ আছে। অতএব সেটটি $J\cap D\cap S'$, অর্থাৎ $(J\cap D)\setminus S$।

**(ঘ)** ভেনচিত্রে $n(J\cap D\cap S')=y$। $J$ বৃত্তের চারটি অঞ্চলের যোগফল $n(J)=15$:
$$\begin{aligned}
2+7+4+y&=15\\
13+y&=15\\
y&=2
\end{aligned}$$

**যাচাই:** $J$ বৃত্তে $15$, বাইরে $2x+x+2=12+6+2=20$; মোট $15+20=35$।

**উত্তর:** (খ) $x=6$; (গ) $J\cap D\cap S'$; (ঘ) $2$ জন।
:::
:::

::: tip
(খ)-তে $y$ অজানা থাকলেও সমস্যা হয়নি, কারণ $J$-এর বাইরের অংশে $y$ নেই। একাধিক অজানা থাকলে এমন অংশ খোঁজো যেখানে মাত্র একটি অজানা আছে।
:::

### তিন সেটের সূত্র (যাচাইয়ের জন্য)

অঞ্চল ধরে সমাধান করাই মূল পদ্ধতি; নিচের সূত্রটি দিয়ে উত্তর দ্রুত মিলিয়ে নেওয়া যায়।

::: formula তিন সেটের সদস্যসংখ্যা
$A$, $B$, $C$ সান্ত সেট হলে,
$$\begin{aligned}
n(A\cup B\cup C)={}&n(A)+n(B)+n(C)\\
&-n(A\cap B)-n(B\cap C)-n(C\cap A)\\
&+n(A\cap B\cap C)
\end{aligned}$$
:::

**কেন সত্য:** একজন সদস্য ডানপক্ষে মোট কতবার গোনা হচ্ছে দেখো।

| সদস্যটি আছে | একক সেটে | জোড়া সেটে | তিনটির ছেদে | মোট |
|:---|---|---|---|---|
| ঠিক একটি সেটে | $+1$ | $0$ | $0$ | $1$ |
| ঠিক দুটি সেটে | $+2$ | $-1$ | $0$ | $1$ |
| তিনটি সেটেই | $+3$ | $-3$ | $+1$ | $1$ |

প্রত্যেকে ঠিক একবার গোনা হয়, তাই ডানপক্ষ $=n(A\cup B\cup C)$।
