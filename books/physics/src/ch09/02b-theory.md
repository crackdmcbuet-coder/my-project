### গাণিতিক উদাহরণ

::: steps ঘন থেকে হালকা মাধ্যমের অঙ্ক করার নিয়ম
1. **ঘন মাধ্যম চেনো:** যার প্রতিসরণাঙ্ক বড়, সেটিই ঘন। আলো ঘন দিক থেকে আসছে কি না দেখো।
2. **আগে ক্রান্তি কোণ বের করো:** $\sin\theta_c=\dfrac{\text{ছোট } n}{\text{বড় } n}$
3. **তুলনা করো:** আপতন কোণ $>\theta_c$ হলে পূর্ণ অভ্যন্তরীণ প্রতিফলন, অঙ্ক শেষ।
4. **ছোট হলে এগোও:** আপতন কোণ $<\theta_c$ হলে $n_1\sin\theta_1=n_2\sin\theta_2$ দিয়ে প্রতিসরণ কোণ বের করো।
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ২৫০): পানিতে ডোবানো প্রিজম
প্রিজমের পরীক্ষাটি (চিত্র ৯.০৭) পানিতে ডুবে করলে কী হবে? কাচের $n_2=1.52$, পানির $n_1=1.33$।

::: sol
**দেওয়া আছে:** ঘন মাধ্যম কাচ, $n_2=1.52$; হালকা মাধ্যম পানি, $n_1=1.33$; অতিভুজে আপতন কোণ $45^\circ$

**নির্ণেয়:** পূর্ণ অভ্যন্তরীণ প্রতিফলন হবে কি না

**সূত্র:** $\sin\theta_c=\dfrac{n_1}{n_2}$

**হিসাব:**

$$\begin{aligned}
\sin\theta_c &= \frac{1.33}{1.52}=0.88\\
\theta_c &= \sin^{-1}(0.88)=61.6^\circ
\end{aligned}$$

আপতন কোণ $45^\circ$, যা $61.6^\circ$-এর চেয়ে কম। দ্বিতীয় শর্তটি পূরণ হলো না।

**উত্তর:** পানির ভেতরে পূর্ণ অভ্যন্তরীণ প্রতিফলন হবে না। বেশির ভাগ আলো অতিভুজ পেরিয়ে পানিতে চলে যাবে, তাই ফুলটি আর আগের মতো সামনে স্পষ্ট দেখা যাবে না।
:::
:::

::: fig চিত্র: পানিতে ডোবানো প্রিজমে আলো অতিভুজ পেরিয়ে বেরিয়ে যায়। প্রতিসরণ কোণ $\sin^{-1}\!\left(\dfrac{1.52\times\sin45^\circ}{1.33}\right)\approx 53.9^\circ$
<svg viewBox="0 0 440 270" width="400" class="anim">
<rect x="0" y="0" width="440" height="270" rx="10" class="nostroke" style="fill:#dff1fb"/>
<polygon points="172,178 288,178 288,62" style="fill:#fff;stroke:#1b6ca8"/>
<line x1="162.8" y1="52.8" x2="263.9" y2="153.9" class="dash thin"/>
<line x1="230" y1="245" x2="230" y2="120" pathLength="1" class="sB thick draw s1"/>
<line x1="230" y1="204" x2="230" y2="195" class="sB thick arrow s1"/>
<path d="M247 137 A24 24 0 0 1 230 144" class="arc s1"/>
<text x="243" y="162" class="num small s1" text-anchor="middle">45°</text>
<line x1="230" y1="120" x2="246.3" y2="16.3" pathLength="1" class="sA thick draw s2"/>
<line x1="240" y1="56.3" x2="241.4" y2="47.4" class="sA thick arrow s2"/>
<path d="M203.1 93.1 A38 38 0 0 1 235.9 82.5" class="arc s2"/>
<text x="213.3" y="72.7" class="num s2" text-anchor="middle">53.9°</text>
<line x1="230" y1="120" x2="395" y2="120" pathLength="1" class="sC thin draw s3"/>
<line x1="336.5" y1="120" x2="345.5" y2="120" class="sC thin arrow s3"/>
<text x="400" y="112" class="bn small tC s3" text-anchor="end">সামান্য</text>
<text x="400" y="140" class="bn small tC s3" text-anchor="end">প্রতিফলিত</text>
<text x="258" y="24" class="bn small tA s2" text-anchor="start">বেশির ভাগ আলো</text>
<text x="258" y="41" class="bn small tA s2" text-anchor="start">পানিতে বেরিয়ে যায়</text>
<text x="20" y="200" class="bn" text-anchor="start">পানি, n<tspan dy="4" font-size="11">1</tspan><tspan dy="-4"> = 1.33</tspan></text>
<text x="300" y="215" class="bn" text-anchor="start">কাচ, n<tspan dy="4" font-size="11">2</tspan><tspan dy="-4"> = 1.52</tspan></text>
<line x1="298" y1="208" x2="275" y2="160" class="lead"/>
<text x="112" y="70" class="bn small" text-anchor="end">লম্ব</text>
<line x1="114" y1="66" x2="172" y2="62" class="lead"/>
<text x="240" y="250" class="bn tB s1" text-anchor="start">আপতিত রশ্মি</text>
</svg>
:::

::: concept একই প্রিজম, দুই রকম ফল কেন?
ক্রান্তি কোণ শুধু কাচের গুণ নয়, কাচ ও তার **বাইরের মাধ্যম** দুটির উপরই নির্ভর করে। দুই মাধ্যমের প্রতিসরণাঙ্ক যত কাছাকাছি, ক্রান্তি কোণ তত বড় এবং পূর্ণ অভ্যন্তরীণ প্রতিফলন তত কঠিন। বাইরে বাতাস থাকলে $\theta_c=41.8^\circ$, বাইরে পানি থাকলে $\theta_c=61.6^\circ$।
:::

::: example উদাহরণ (পাঠ্যবই পৃষ্ঠা ২৫০-২৫১): $75^\circ$ কোণে আপতিত আলো
$1.45$ প্রতিসরণাঙ্কের একটি মাধ্যমের ভেতর থেকে আলো $75^\circ$ কোণে আপতিত হয়েছে (চিত্র ৯.০৮)। অন্য পাশে বাতাস থাকলে আলো কত ডিগ্রি কোণে বের হয়ে আসবে?

::: sol
**দেওয়া আছে:** আলো যে মাধ্যমে আছে তার $n_1=1.45$ (ঘন); বাতাসের $n_2=1.00$ (হালকা); আপতন কোণ $\theta_1=75^\circ$

**নির্ণেয়:** প্রতিসরণ কোণ $\theta_2$

**সূত্র:** $n_1\sin\theta_1=n_2\sin\theta_2$

**হিসাব:**

$$\begin{aligned}
1.45\times\sin75^\circ &= 1\times\sin\theta_2\\
\sin\theta_2 &= 1.40
\end{aligned}$$

কিন্তু $\sin$-এর মান কখনো $1$-এর বেশি হতে পারে না। তাই এমন কোনো $\theta_2$ নেই, অর্থাৎ প্রতিসরিত রশ্মিই নেই।

**ক্রান্তি কোণ দিয়ে যাচাই:**

$$\begin{aligned}
\sin\theta_c &= \frac{1}{1.45}=0.69\\
\theta_c &= 43.6^\circ
\end{aligned}$$

$75^\circ>43.6^\circ$, তাই দুটি শর্তই পূরণ হয়েছে।

**উত্তর:** আলো বাতাসে বের হবে না। পূর্ণ অভ্যন্তরীণ প্রতিফলন হয়ে $75^\circ$ কোণেই মাধ্যমটির ভেতরে ফিরে যাবে।
:::
:::

::: fig চিত্র ৯.০৮: $n_1=1.45$ মাধ্যমের ভেতর থেকে $75^\circ$ কোণে আপতিত আলোর সবটুকু প্রতিফলিত হয়
<svg viewBox="0 0 460 205" width="430" class="anim">
<rect x="30" y="20" width="400" height="105" class="nostroke" style="fill:#f9c3dd"/>
<rect x="30" y="125" width="400" height="75" class="nostroke" style="fill:#fbfcfe"/>
<line x1="30" y1="125" x2="430" y2="125" class="thick"/>
<line x1="230" y1="25" x2="230" y2="195" class="dash"/>
<line x1="41.6" y1="74.5" x2="230" y2="125" pathLength="1" class="sB thick draw s1"/>
<line x1="136.5" y1="100" x2="145.2" y2="102.3" class="sB thick arrow s1"/>
<path d="M191.4 114.6 A40 40 0 0 1 230 85" class="arc s1"/>
<text x="194" y="87" class="num s1" text-anchor="middle">75°</text>
<line x1="230" y1="125" x2="418.4" y2="74.5" pathLength="1" class="sC thick draw s3"/>
<line x1="334.3" y1="97" x2="343" y2="94.7" class="sC thick arrow s3"/>
<path d="M230 91 A34 34 0 0 1 262.8 116.2" class="arc s3"/>
<text x="262" y="89" class="num s3" text-anchor="middle">75°</text>
<text x="44" y="42" class="num" text-anchor="start">n<tspan dy="4" font-size="11">1</tspan><tspan dy="-4"> = 1.45</tspan></text>
<text x="44" y="190" class="bn" text-anchor="start">n<tspan dy="4" font-size="11">2</tspan><tspan dy="-4"> = 1.00 (বাতাস)</tspan></text>
<text x="82" y="118" class="bn small tB s1" text-anchor="middle">আপতিত রশ্মি</text>
<text x="380" y="118" class="bn small tC s3" text-anchor="middle">প্রতিফলিত রশ্মি</text>
<text x="334" y="160" class="bn tR s2" text-anchor="middle">প্রতিসরিত রশ্মি নেই</text>
</svg>
:::

::: warn এখানে প্রতীক উল্টো
ক্রান্তি কোণের সূত্র বের করার সময় ঘন মাধ্যম ছিল $n_2$। এই উদাহরণে ঘন মাধ্যমটি $n_1$ ($1.45$)। তাই এখানে $\sin\theta_c=\dfrac{n_2}{n_1}=\dfrac{1}{1.45}$। যেভাবেই লেখা থাক, ছোট মানটি উপরে বসবে।
:::

::: tip সময় বাঁচাও
ঘন থেকে হালকা মাধ্যমের অঙ্কে প্রথমেই ক্রান্তি কোণ বের করে নাও। আপতন কোণ তার চেয়ে কম হলেই শুধু প্রতিসরণ কোণ বের করার চেষ্টা করবে।
:::

::: example বাড়তি উদাহরণ ১: পানি ও হীরার ক্রান্তি কোণ
বাতাসের সাপেক্ষে পানি ($n=1.33$) ও হীরার ($n=2.42$) ক্রান্তি কোণ বের করো। কোনটিতে আলো সহজে আটকা পড়ে?

::: sol
**দেওয়া আছে:** বাতাস (হালকা) $n_1=1.00$; পানি $n_2=1.33$; হীরা $n_2=2.42$

**সূত্র:** $\sin\theta_c=\dfrac{n_1}{n_2}$

**পানির জন্য:**

$$\begin{aligned}
\sin\theta_c &= \frac{1.00}{1.33}=0.752\\
\theta_c &= \sin^{-1}(0.752)=48.8^\circ
\end{aligned}$$

**হীরার জন্য:**

$$\begin{aligned}
\sin\theta_c &= \frac{1.00}{2.42}=0.413\\
\theta_c &= \sin^{-1}(0.413)=24.4^\circ
\end{aligned}$$

**উত্তর:** পানির ক্রান্তি কোণ $48.8^\circ$, হীরার $24.4^\circ$। হীরায় $24.4^\circ$-এর বেশি যেকোনো কোণেই আলো পুরোপুরি ফিরে আসে, তাই হীরায় আলো সহজে আটকা পড়ে। কাটা হীরা এত ঝলমল করার এটি একটি কারণ।
:::
:::

::: example বাড়তি উদাহরণ ২: দুটি আপতন কোণ
$1.6$ প্রতিসরণাঙ্কের একটি মাধ্যম থেকে আলো বাতাসে যাচ্ছে। আপতন কোণ (ক) $30^\circ$ ও (খ) $50^\circ$ হলে কী ঘটবে?

::: sol
**দেওয়া আছে:** ঘন মাধ্যমের $n_2=1.6$; বাতাসের $n_1=1.00$

**প্রথমে ক্রান্তি কোণ:**

$$\begin{aligned}
\sin\theta_c &= \frac{1.00}{1.6}=0.625\\
\theta_c &= 38.7^\circ
\end{aligned}$$

**(ক)** $30^\circ<38.7^\circ$, তাই আলো প্রতিসরিত হয়ে বের হবে।

$$\begin{aligned}
1.00\times\sin\theta_1 &= 1.6\times\sin30^\circ=0.80\\
\theta_1 &= \sin^{-1}(0.80)=53.1^\circ
\end{aligned}$$

**(খ)** $50^\circ>38.7^\circ$, তাই পূর্ণ অভ্যন্তরীণ প্রতিফলন হবে।

**উত্তর:** (ক) আলো $53.1^\circ$ কোণে বাতাসে বের হবে, সঙ্গে সামান্য আলো প্রতিফলিতও হবে। (খ) সবটুকু আলো $50^\circ$ কোণে মাধ্যমটির ভেতরে ফিরে আসবে।
:::
:::
