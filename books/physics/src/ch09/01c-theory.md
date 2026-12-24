### গাণিতিক উদাহরণ

::: steps প্রতিসরণের অঙ্ক করার ধাপ
1. **মাধ্যম চেনো:** আলো কোথা থেকে আসছে (প্রথম), কোথায় যাচ্ছে (দ্বিতীয়)। বাতাস হলে $n=1$ লেখো।
2. **কোণ দেখো:** কোণটি লম্বের সাথে মাপা তো? সীমানার সাথে দেওয়া থাকলে $90^\circ$ থেকে বিয়োগ করো।
3. **সূত্রে বসাও:** $n_1\sin\theta_1=n_2\sin\theta_2$
4. **যাচাই করো:** যে মাধ্যমের $n$ বড়, সেখানে কোণ ছোট এসেছে কি?
:::

::: example উদাহরণ: প্রতিসরণ কোণ নির্ণয় (পাঠ্যবই পৃষ্ঠা ২৪৬)
বাতাস থেকে একটি আলোক রশ্মি $n=1.6$ প্রতিসরণাঙ্কের মাধ্যমে $45^\circ$ কোণে আপতিত হলো। দ্বিতীয় মাধ্যমে রশ্মিটি কত ডিগ্রি কোণে প্রবেশ করবে?

::: fig চিত্র ৯.০৪ (a): বাতাস থেকে $45^\circ$ কোণে আপতন
<svg viewBox="0 0 300 250" width="280" class="anim">
<rect x="10.0" y="10.0" width="280.0" height="110.0" class="nostroke" style="fill:#f7fbff"/>
<rect x="10.0" y="120.0" width="280.0" height="120.0" class="nostroke" style="fill:#cfe6fb"/>
<line x1="10.0" y1="120.0" x2="290.0" y2="120.0" class=""/>
<line x1="150.0" y1="14.0" x2="150.0" y2="236.0" class="dash thin"/>
<line x1="49.6" y1="19.6" x2="150.0" y2="120.0" pathLength="1" class="draw sR thick s1"/>
<polygon points="108.4,78.4 98.1,74.5 104.5,68.1" class="nostroke s1" style="fill:#d92d20"/>
<path d="M124.5 94.5 A36 36 0 0 1 150.0 84.0" class="arc s2"/>
<text x="129.3" y="74.1" class="num b s2" text-anchor="middle">45°</text>
<line x1="150.0" y1="120.0" x2="201.3" y2="224.1" pathLength="1" class="draw sA thick s3"/>
<polygon points="180.4,181.7 171.9,174.7 180.0,170.8" class="nostroke s3" style="fill:#1b6ca8"/>
<path d="M150.0 164.0 A44 44 0 0 0 169.4 159.5" class="arc s4"/>
<text x="164.6" y="184.4" class="lbl s4" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan></text>
<text x="20.0" y="112.0" class="bn" text-anchor="start">বাতাস</text>
<text x="284.0" y="64.0" class="lbl" text-anchor="end">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan><tspan dy="-4" class="num" style="font-style:normal"> = 1</tspan></text>
<text x="20.0" y="146.0" class="bn tA" text-anchor="start">ভিন্ন মাধ্যম</text>
<text x="284.0" y="146.0" class="lbl" text-anchor="end">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan><tspan dy="-4" class="num" style="font-style:normal"> = 1.6</tspan></text>
</svg>
:::

::: sol
**দেওয়া আছে:** $n_1=1$ (বাতাস), $n_2=1.6$, $\theta_1=45^\circ$

**নির্ণেয়:** প্রতিসরণ কোণ $\theta_2$

**সূত্র:** $n_1\sin\theta_1=n_2\sin\theta_2$

$$\begin{aligned}
\sin\theta_2&=\frac{n_1}{n_2}\sin\theta_1\\
&=\frac{1}{1.6}\times\sin45^\circ\\
&=\frac{1}{1.6}\times\frac{1}{\sqrt2}=0.44\\
\therefore\ \theta_2&=\sin^{-1}(0.44)=26^\circ
\end{aligned}$$

**উত্তর:** রশ্মিটি প্রায় $26^\circ$ কোণে দ্বিতীয় মাধ্যমে প্রবেশ করবে। ($26^\circ<45^\circ$, অর্থাৎ লম্বের দিকে বেঁকেছে।)
:::
:::

::: example উদাহরণ: প্রতিসরণাঙ্ক নির্ণয় (পাঠ্যবই পৃষ্ঠা ২৪৬-২৪৭)
একটি রশ্মি $60^\circ$ কোণে বাতাস থেকে একটি মাধ্যমে ঢুকে $45^\circ$ কোণে প্রতিসরিত হলো। দ্বিতীয় মাধ্যমটির প্রতিসরণাঙ্ক কত?

::: fig চিত্র ৯.০৪ (b): $60^\circ$ কোণে আপতিত রশ্মি $45^\circ$ কোণে প্রতিসরিত
<svg viewBox="0 0 300 250" width="280" class="anim">
<rect x="10.0" y="10.0" width="280.0" height="110.0" class="nostroke" style="fill:#f7fbff"/>
<rect x="10.0" y="120.0" width="280.0" height="120.0" class="nostroke" style="fill:#cfe6fb"/>
<line x1="10.0" y1="120.0" x2="290.0" y2="120.0" class=""/>
<line x1="150.0" y1="14.0" x2="150.0" y2="236.0" class="dash thin"/>
<line x1="20.1" y1="45.0" x2="150.0" y2="120.0" pathLength="1" class="draw sR thick s1"/>
<polygon points="95.9,88.8 85.0,87.6 89.5,79.9" class="nostroke s1" style="fill:#d92d20"/>
<path d="M118.8 102.0 A36 36 0 0 1 150.0 84.0" class="arc s2"/>
<text x="123.0" y="77.2" class="num b s2" text-anchor="middle">60°</text>
<line x1="150.0" y1="120.0" x2="232.0" y2="202.0" pathLength="1" class="draw sA thick s3"/>
<polygon points="198.6,168.6 188.4,164.8 194.8,158.4" class="nostroke s3" style="fill:#1b6ca8"/>
<path d="M150.0 164.0 A44 44 0 0 0 181.1 151.1" class="arc s4"/>
<text x="175.0" y="180.4" class="num b s4" text-anchor="middle">45°</text>
<text x="20.0" y="112.0" class="bn" text-anchor="start">বাতাস</text>
<text x="284.0" y="64.0" class="lbl" text-anchor="end">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan><tspan dy="-4" class="num" style="font-style:normal"> = 1</tspan></text>
<text x="20.0" y="146.0" class="bn tA" text-anchor="start">ভিন্ন মাধ্যম</text>
<text x="284.0" y="146.0" class="lbl" text-anchor="end">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan><tspan dy="-4" class="num" style="font-style:normal"> = ?</tspan></text>
</svg>
:::

::: sol
**দেওয়া আছে:** $n_1=1$ (বাতাস), $\theta_1=60^\circ$, $\theta_2=45^\circ$

**নির্ণেয়:** দ্বিতীয় মাধ্যমের প্রতিসরণাঙ্ক $n_2$

**সূত্র:** $n_1\sin\theta_1=n_2\sin\theta_2$

$$\begin{aligned}
1\times\sin60^\circ&=n_2\sin45^\circ\\
\therefore\ n_2&=\frac{\sin60^\circ}{\sin45^\circ}=\frac{0.866}{0.707}=1.22
\end{aligned}$$

**উত্তর:** দ্বিতীয় মাধ্যমের প্রতিসরণাঙ্ক $1.22$।
:::
:::

::: example বাড়তি উদাহরণ: কাচ থেকে বাতাসে
সাধারণ কাচের ($n=1.52$) ভেতর থেকে একটি রশ্মি $30^\circ$ কোণে কাচ ও বাতাসের বিভেদতলে পড়ল। বাতাসে প্রতিসরণ কোণ কত?

::: sol
**দেওয়া আছে:** $n_1=1.52$ (কাচ), $n_2=1$ (বাতাস), $\theta_1=30^\circ$

**নির্ণেয়:** $\theta_2$

**সূত্র:** $n_1\sin\theta_1=n_2\sin\theta_2$

$$\begin{aligned}
\sin\theta_2&=\frac{n_1}{n_2}\sin\theta_1=\frac{1.52}{1}\times0.5=0.76\\
\therefore\ \theta_2&=\sin^{-1}(0.76)=49.5^\circ
\end{aligned}$$

::: fig চিত্র: কাচ থেকে বেরিয়ে রশ্মি লম্ব থেকে দূরে সরে
<svg viewBox="0 0 300 250" width="280" class="anim">
<rect x="10.0" y="10.0" width="280.0" height="120.0" class="nostroke" style="fill:#f7fbff"/>
<rect x="10.0" y="130.0" width="280.0" height="110.0" class="nostroke" style="fill:#cdebdf"/>
<line x1="10.0" y1="130.0" x2="290.0" y2="130.0" class=""/>
<line x1="150.0" y1="14.0" x2="150.0" y2="236.0" class="dash thin"/>
<line x1="94.0" y1="227.0" x2="150.0" y2="130.0" pathLength="1" class="draw sR thick s1"/>
<polygon points="127.3,169.3 126.2,180.2 118.4,175.7" class="nostroke s1" style="fill:#d92d20"/>
<path d="M150.0 172.0 A42 42 0 0 1 129.0 166.4" class="arc s2"/>
<text x="133.6" y="213.6" class="num b s2" text-anchor="middle">30°</text>
<line x1="150.0" y1="130.0" x2="248.8" y2="45.5" pathLength="1" class="draw sA thick s3"/>
<polygon points="208.1,80.3 203.5,90.2 197.6,83.4" class="nostroke s3" style="fill:#1b6ca8"/>
<path d="M150.0 94.0 A36 36 0 0 1 177.4 106.6" class="arc s4"/>
<text x="173.8" y="86.8" class="lbl s4" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan></text>
<text x="20.0" y="34.0" class="bn" text-anchor="start">বাতাস</text>
<text x="20.0" y="58.0" class="lbl" text-anchor="start">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan><tspan dy="-4" class="num" style="font-style:normal"> = 1</tspan></text>
<text x="284.0" y="206.0" class="bn tC" text-anchor="end">কাচ</text>
<text x="284.0" y="230.0" class="lbl" text-anchor="end">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan><tspan dy="-4" class="num" style="font-style:normal"> = 1.52</tspan></text>
</svg>
:::

**উত্তর:** প্রতিসরণ কোণ প্রায় $49.5^\circ$, যা আপতন কোণ $30^\circ$ থেকে বড়।
:::
:::

### ৯.১.২ আপেক্ষিক প্রতিসরণাঙ্ক

এতক্ষণ সব প্রতিসরণাঙ্ক মেপেছি শূন্য মাধ্যমের তুলনায়, তাই মান সব সময় $1$ থেকে বেশি এসেছে। কখনো কখনো এক মাধ্যমকে শূন্যের বদলে **আরেকটি মাধ্যমের** সাথে তুলনা করা হয়। তখন মানটি $1$ থেকে বেশিও হতে পারে, কমও হতে পারে।

::: concept কার তুলনায়?
তোমার উচ্চতা ছোট ভাইয়ের তুলনায় $1$ গুণের বেশি, আবার বাবার তুলনায় $1$ গুণের কম হতে পারে। তোমার উচ্চতা কিন্তু একই আছে, বদলেছে কার সাথে তুলনা করছ। আপেক্ষিক প্রতিসরণাঙ্কও তেমনই।
:::

::: formula আপেক্ষিক প্রতিসরণাঙ্ক
প্রথম মাধ্যমের সাপেক্ষে দ্বিতীয় মাধ্যমের প্রতিসরণাঙ্ক:

$$\frac{v_1}{v_2}=\frac{n_2}{n_1}=\frac{\sin\theta_1}{\sin\theta_2}$$

**নিয়ম:** যার প্রতিসরণাঙ্ক বের করতে চাও তার $n$ থাকবে উপরে, যার সাপেক্ষে চাও তার $n$ থাকবে নিচে।
:::

| প্রতীক | অর্থ | একক |
|:---:|:---|:---:|
| $v_0$ | শূন্য মাধ্যমে আলোর বেগ (আগে যাকে $c$ লিখেছি) | $\mathrm{m\,s^{-1}}$ |
| $v_1,\ v_2$ | প্রথম ও দ্বিতীয় মাধ্যমে আলোর বেগ | $\mathrm{m\,s^{-1}}$ |
| $n_1,\ n_2$ | শূন্যের সাপেক্ষে দুই মাধ্যমের প্রতিসরণাঙ্ক | একক নেই |
| $\theta_1,\ \theta_2$ | আপতন কোণ ও প্রতিসরণ কোণ | ডিগ্রি |

::: fig চিত্র ৯.০৫: পানি ও কাচের ভেতর আলোর প্রতিসরণ
<svg viewBox="0 0 420 270" width="380" class="anim">
<rect x="90.0" y="10.0" width="320.0" height="120.0" class="nostroke" style="fill:#cfe6fb"/>
<rect x="90.0" y="130.0" width="320.0" height="130.0" class="nostroke" style="fill:#cdebdf"/>
<line x1="90.0" y1="130.0" x2="410.0" y2="130.0" class="thick"/>
<line x1="250.0" y1="16.0" x2="250.0" y2="254.0" class="dash thin"/>
<line x1="108.7" y1="54.9" x2="250.0" y2="130.0" pathLength="1" class="draw sR thick s1"/>
<polygon points="190.8,98.5 179.9,97.8 184.1,89.9" class="nostroke s1" style="fill:#d92d20"/>
<path d="M216.4 112.2 A38 38 0 0 1 250.0 92.0" class="arc s2"/>
<text x="221.2" y="86.0" class="lbl s2" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan></text>
<line x1="250.0" y1="130.0" x2="348.9" y2="182.6" class="dash thin sG s3"/>
<line x1="250.0" y1="130.0" x2="355.1" y2="216.3" pathLength="1" class="draw sA thick s4"/>
<polygon points="311.7,180.7 301.1,177.8 306.8,170.8" class="nostroke s4" style="fill:#1b6ca8"/>
<path d="M250.0 174.0 A44 44 0 0 0 284.0 157.9" class="arc s5"/>
<text x="276.5" y="191.1" class="lbl s5" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan></text>
<text x="80.0" y="76.0" class="bn b tA" text-anchor="end">পানি</text>
<text x="80.0" y="200.0" class="bn b tC" text-anchor="end">কাচ</text>
<text x="398.0" y="50.0" class="lbl" text-anchor="end">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan><tspan dy="-4" class="num" style="font-style:normal"> = 1.33</tspan></text>
<text x="104.0" y="240.0" class="lbl" text-anchor="start">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan><tspan dy="-4" class="num" style="font-style:normal"> = 1.52</tspan></text>
</svg>
:::

#### সূত্রটি কীভাবে এলো

পানিকে প্রথম মাধ্যম ($n_1=1.33$) আর কাচকে দ্বিতীয় মাধ্যম ($n_2=1.52$) ধরো।

**ধাপ ১।** প্রতিসরণাঙ্কের সংজ্ঞা থেকে $n_1=\dfrac{v_0}{v_1}$ এবং $n_2=\dfrac{v_0}{v_2}$।

**ধাপ ২।** পানির সাপেক্ষে কাচের প্রতিসরণাঙ্ক মানে পানিতে আলোর বেগ কাচে আলোর বেগের কত গুণ, অর্থাৎ $\dfrac{v_1}{v_2}$। লব ও হর সাজিয়ে লেখো:

$$\frac{v_1}{v_2}=\frac{v_0/v_2}{v_0/v_1}=\frac{n_2}{n_1}$$

**ধাপ ৩।** দ্বিতীয় সূত্র $n_1\sin\theta_1=n_2\sin\theta_2$ থেকে $\dfrac{n_2}{n_1}=\dfrac{\sin\theta_1}{\sin\theta_2}$। সব মিলিয়ে

$$\frac{v_1}{v_2}=\frac{v_0/v_2}{v_0/v_1}=\frac{n_2}{n_1}=\frac{\sin\theta_1}{\sin\theta_2}=\frac{1.52}{1.33}=1.14$$

মানটি $1$ থেকে বেশি। এবার উল্টো দিক থেকে, কাচের তুলনায় পানির প্রতিসরণাঙ্ক:

$$\frac{n_1}{n_2}=\frac{\sin\theta_2}{\sin\theta_1}=\frac{1.33}{1.52}=0.88$$

এটি $1$ থেকে কম। সংখ্যা দুটি একে অপরের উল্টো: $\dfrac{1}{1.14}=0.88$।

**কয়েক জোড়া মাধ্যমের আপেক্ষিক প্রতিসরণাঙ্ক**

| কার প্রতিসরণাঙ্ক | কার তুলনায় | হিসাব | মান |
|:---:|:---:|:---:|:---:|
| কাচ | পানি | $1.52\div1.33$ | $1.14$ |
| পানি | কাচ | $1.33\div1.52$ | $0.88$ |
| হীরা | পানি | $2.42\div1.33$ | $1.82$ |
| পানি | হীরা | $1.33\div2.42$ | $0.55$ |
| হীরা | কাচ | $2.42\div1.52$ | $1.59$ |
| কাচ | হীরা | $1.52\div2.42$ | $0.63$ |

::: compare প্রতিসরণাঙ্ক বনাম আপেক্ষিক প্রতিসরণাঙ্ক
| বৈশিষ্ট্য | প্রতিসরণাঙ্ক | আপেক্ষিক প্রতিসরণাঙ্ক |
|---|---|---|
| কার তুলনায় | শূন্য মাধ্যম | অন্য যেকোনো মাধ্যম |
| সূত্র | $n=\dfrac cv$ | $\dfrac{v_1}{v_2}=\dfrac{n_2}{n_1}$ |
| মান | $1$ থেকে বেশি (শূন্য মাধ্যমে $1$) | $1$ থেকে বেশি বা কম |
| উদাহরণ | কাচ $1.52$ | পানির তুলনায় কাচ $1.14$ |
| ব্যবহার | সাধারণত এটিই হিসাব করা হয় | তুলনার প্রয়োজনে |
:::

::: warn "প্রতিসরণাঙ্ক" বললে কোনটি?
শুধু "কাচের প্রতিসরণাঙ্ক" বললে শূন্য মাধ্যমের সাপেক্ষে মান বোঝায়, পদার্থবিজ্ঞানে সাধারণত এভাবেই হিসাব হয়। অন্য মাধ্যমের সাথে তুলনা হলে "পানির সাপেক্ষে" বা "পানির তুলনায়" কথাটি অবশ্যই লিখবে।
:::

::: example বাড়তি উদাহরণ: বেগ থেকে আপেক্ষিক প্রতিসরণাঙ্ক
প্রথম মাধ্যমে আলোর বেগ $2\times10^8\,\mathrm{m\,s^{-1}}$, দ্বিতীয় মাধ্যমে $1.5\times10^8\,\mathrm{m\,s^{-1}}$। প্রথম মাধ্যমের সাপেক্ষে দ্বিতীয় মাধ্যমের প্রতিসরণাঙ্ক কত?

::: sol
**দেওয়া আছে:** $v_1=2\times10^8\,\mathrm{m\,s^{-1}}$, $v_2=1.5\times10^8\,\mathrm{m\,s^{-1}}$

**নির্ণেয়:** $\dfrac{n_2}{n_1}$

**সূত্র:** $\dfrac{n_2}{n_1}=\dfrac{v_1}{v_2}$

$$\frac{n_2}{n_1}=\frac{2\times10^8\,\mathrm{m\,s^{-1}}}{1.5\times10^8\,\mathrm{m\,s^{-1}}}=1.33$$

**উত্তর:** $1.33$। মান $1$ থেকে বেশি, তাই দ্বিতীয় মাধ্যমটি প্রথমটির তুলনায় ঘন।
:::
:::

::: example বাড়তি উদাহরণ: পানি থেকে কাচে
পানি থেকে একটি রশ্মি $60^\circ$ কোণে কাচের ওপর পড়ল। কাচে প্রতিসরণ কোণ কত? (পানি $1.33$, কাচ $1.52$)

::: sol
**দেওয়া আছে:** $n_1=1.33$, $n_2=1.52$, $\theta_1=60^\circ$

**নির্ণেয়:** $\theta_2$

**সূত্র:** $n_1\sin\theta_1=n_2\sin\theta_2$

$$\begin{aligned}
\sin\theta_2&=\frac{n_1}{n_2}\sin\theta_1=\frac{1.33}{1.52}\times0.866=0.758\\
\therefore\ \theta_2&=\sin^{-1}(0.758)=49.3^\circ
\end{aligned}$$

**উত্তর:** প্রায় $49.3^\circ$।
:::
:::

### ভেবে দেখো: আলোর চেয়ে দ্রুত?

::: task চিন্তার প্রশ্ন (পাঠ্যবই পৃষ্ঠা ২৪৮)
ঘন মাধ্যমে আলোর বেগ কম। এমন অবস্থায় কোনো কিছু কি আলো থেকে দ্রুত যেতে পারবে?

::: sol
**হ্যাঁ, ওই মাধ্যমের ভেতরে পারে; কিন্তু শূন্যস্থানে আলোর বেগ $c$-কে কেউ ছাড়াতে পারে না।**

প্রকৃতির সর্বোচ্চ বেগ হলো $c$, অর্থাৎ শূন্যস্থানে আলোর বেগ। পানিতে আলো চলে মাত্র $2.26\times10^8\,\mathrm{m\,s^{-1}}$ বেগে। কোনো শক্তিশালী ইলেকট্রন যদি পানির ভেতর দিয়ে $2.9\times10^8\,\mathrm{m\,s^{-1}}$ বেগে ছোটে, তবে সে পানির আলোকে পেছনে ফেলে দেয়, অথচ তার বেগ $c$ থেকে কমই থাকে। তাই কোনো নিয়ম ভাঙে না।

::: fig চিত্র: পানিতে দ্রুত কণা আলোকে হারাতে পারে, কিন্তু $c$-এর সীমা পেরোতে পারে না
<svg viewBox="0 0 560 196" width="500" class="anim">
<rect x="10.0" y="34.0" width="540.0" height="120.0" rx="8" class="nostroke" style="fill:#cfe6fb"/>
<text x="20.0" y="24.0" class="bn b" text-anchor="start">পানির ভেতরে একই সময়ে কে কত দূর যায়</text>
<line x1="130.0" y1="42.0" x2="130.0" y2="146.0" class="thin"/>
<text x="120.0" y="72.0" class="bn b tR" text-anchor="end">আলো</text>
<line x1="130.0" y1="67.0" x2="401.2" y2="67.0" class="arrow thick sR s1"/>
<text x="411.2" y="72.0" class="num b s1" text-anchor="start">2.26</text>
<text x="120.0" y="122.0" class="bn b tA" text-anchor="end">দ্রুত কণা</text>
<line x1="130.0" y1="117.0" x2="478.0" y2="117.0" class="arrow thick sA s2"/>
<text x="456.0" y="108.0" class="num b s2" text-anchor="middle">2.9</text>
<line x1="490.0" y1="40.0" x2="490.0" y2="148.0" class="dash sB"/>
<text x="550.0" y="172.0" class="bn small tB" text-anchor="end">সর্বোচ্চ সীমা c = 3</text>
<text x="130.0" y="172.0" class="bn small" text-anchor="start">বেগ (×10⁸ ms⁻¹)</text>
</svg>
:::

এমন ঘটনা সত্যিই ঘটে: পারমাণবিক চুল্লির পানিতে আধানযুক্ত দ্রুত কণা ছুটলে নীল আভা দেখা যায়। এর নাম চেরেনকভ বিকিরণ (Cherenkov radiation)।
:::
:::

### নিজেকে যাচাই করো

::: q ক্যু ১
প্রতিসরণাঙ্কের একক নেই কেন?
:::
::: sol
প্রতিসরণাঙ্ক হলো শূন্যস্থানে আলোর বেগ ও মাধ্যমে আলোর বেগের অনুপাত, $n=\dfrac cv$। একই একক লব ও হর থেকে কেটে যায়, তাই এটি এককহীন একটি সংখ্যা।
:::

::: q ক্যু ২
প্রতিসরণের দ্বিতীয় সূত্রটি লেখো।
:::
::: sol
প্রথম ও দ্বিতীয় মাধ্যমের প্রতিসরণাঙ্ক $n_1$ ও $n_2$, আপতন কোণ $\theta_1$ এবং প্রতিসরণ কোণ $\theta_2$ হলে $n_1\sin\theta_1=n_2\sin\theta_2$।
:::

::: q ক্যু ৩
আলো পানি থেকে বাতাসে গেলে রশ্মি কোন দিকে বাঁকবে এবং কেন?
:::
::: sol
রশ্মি লম্ব থেকে দূরে সরে যাবে। পানির প্রতিসরণাঙ্ক ($1.33$) বাতাসের ($1$) চেয়ে বেশি। $n_1\sin\theta_1=n_2\sin\theta_2$ সমান থাকতে হলে কম প্রতিসরণাঙ্কের বাতাসে কোণটি বড় হতে হয়।
:::

::: q ক্যু ৪
কোনো পদার্থের ভরের ঘনত্ব বেশি হলেই কি তার প্রতিসরণাঙ্ক বেশি হবে?
:::
::: sol
না। ভরের ঘনত্বের সাথে প্রতিসরণাঙ্কের সরাসরি সম্পর্ক নেই। সাধারণত বেশি ঘনত্বের মাধ্যমের প্রতিসরণাঙ্ক বেশি হয়, তবে ব্যতিক্রমও আছে।
:::

::: q ক্যু ৫
বাতাস থেকে $30^\circ$ কোণে একটি রশ্মি পানিতে ($n=1.33$) পড়ল। প্রতিসরণ কোণ কত?
:::
::: sol
$$\begin{aligned}
1\times\sin30^\circ&=1.33\times\sin\theta_2\\
\sin\theta_2&=\frac{0.5}{1.33}=0.376\\
\therefore\ \theta_2&=22^\circ
\end{aligned}$$
**উত্তর:** প্রায় $22^\circ$।
:::

::: q MCQ ১
কোন মাধ্যমে আলোর বেগ সবচেয়ে কম?

(ক) পানি  (খ) সাধারণ কাচ  (গ) হীরা  (ঘ) বাতাস
:::
::: sol
$v=\dfrac cn$, তাই যার $n$ সবচেয়ে বড় তার ভেতর আলো সবচেয়ে ধীর। হীরার $n=2.42$ সবচেয়ে বড়।

**উত্তর:** (গ)
:::

::: q MCQ ২
একটি মাধ্যমে আলোর বেগ $2.5\times10^8\,\mathrm{m\,s^{-1}}$। মাধ্যমটির প্রতিসরণাঙ্ক কত?

(ক) $0.83$  (খ) $1.2$  (গ) $1.5$  (ঘ) $7.5$
:::
::: sol
$n=\dfrac{3\times10^8}{2.5\times10^8}=1.2$। উল্টো ভাগ করলে $0.83$ আসে, কিন্তু মাধ্যমের প্রতিসরণাঙ্ক $1$ থেকে কম হতে পারে না।

**উত্তর:** (খ)
:::

::: q MCQ ৩
আলোক রশ্মি লম্ব বরাবর বাতাস থেকে কাচে পড়লে প্রতিসরণ কোণ কত হবে?

(ক) $0^\circ$  (খ) $45^\circ$  (গ) $60^\circ$  (ঘ) $90^\circ$
:::
::: sol
লম্ব বরাবর পড়লে আপতন কোণ $\theta_1=0^\circ$, তাই $\sin\theta_2=0$ এবং $\theta_2=0^\circ$। রশ্মি বাঁকে না, যদিও বেগ কমে যায়।

**উত্তর:** (ক)
:::

::: q MCQ ৪
হীরার তুলনায় পানির প্রতিসরণাঙ্ক কত?

(ক) $1.82$  (খ) $1.09$  (গ) $0.63$  (ঘ) $0.55$
:::
::: sol
পানির প্রতিসরণাঙ্ক চাই, তাই পানির $n$ উপরে: $\dfrac{1.33}{2.42}=0.55$। (ক)-এর $1.82$ হলো পানির তুলনায় হীরার মান।

**উত্তর:** (ঘ)
:::

::: q MCQ ৫
আলো বাতাস থেকে কাচে প্রবেশ করলে

i. আলোর বেগ কমে

ii. রশ্মি লম্ব থেকে দূরে সরে যায়

iii. খানিকটা আলো প্রতিফলিতও হয়

নিচের কোনটি সঠিক?

(ক) i ও ii  (খ) i ও iii  (গ) ii ও iii  (ঘ) i, ii ও iii
:::
::: sol
i ঠিক: কাচে $n$ বেশি, তাই বেগ কম। ii ভুল: হালকা থেকে ঘন মাধ্যমে তেরছাভাবে ঢুকলে রশ্মি লম্বের দিকে বাঁকে। iii ঠিক: প্রতিসরণের সাথে সব সময় কিছু প্রতিফলনও হয়।

**উত্তর:** (খ)
:::
