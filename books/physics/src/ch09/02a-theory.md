## ৯.২ পূর্ণ অভ্যন্তরীণ প্রতিফলন, রংধনু ও মরীচিকা

আয়নায় পড়া আলোর সবটা ফিরে আসে না, কিছুটা হারিয়ে যায়। অথচ আয়না ছাড়াই, শুধু স্বচ্ছ কাচ বা পানি দিয়ে আলোকে **পুরোপুরি** ফিরিয়ে দেওয়া যায়। কৌশলটি সহজ: আলোকে ঘন মাধ্যমের ভেতর থেকে হালকা মাধ্যমের দিকে যথেষ্ট হেলিয়ে পাঠাতে হয়। এই ঘটনার নাম পূর্ণ অভ্যন্তরীণ প্রতিফলন (Total Internal Reflection)।

এই অংশে **ঘন মাধ্যম** মানে যার প্রতিসরণাঙ্ক বেশি, আর **হালকা মাধ্যম** মানে যার প্রতিসরণাঙ্ক কম।

::: cards এই অংশে যা যা আসছে
- **ক্রান্তি কোণ**
  কোন কোণের পর আলো আর বের হতে পারে না
- **প্রিজম**
  কাচ দিয়ে আয়নার চেয়েও নিখুঁত প্রতিফলন
- **রংধনু**
  পানির কণার ভেতরে আলোর প্রতিফলন ও রঙের আলাদা হওয়া
- **মরীচিকা**
  গরম বাতাসের স্তরে আলোর ফিরে আসা
:::

### কীভাবে ঘটে

::: concept সহজ ভাষায়: দুই দৌড়বিদ
মনে করো দুটি কোণ দৌড় দিচ্ছে, দুজনেরই শেষ সীমা $90^\circ$। একজন ঘন মাধ্যমের কোণ $\theta_2$, অন্যজন হালকা মাধ্যমের কোণ $\theta_1$। আলো ঘন থেকে হালকা মাধ্যমে গেলে $\theta_1$ সব সময় $\theta_2$-এর চেয়ে এগিয়ে থাকে। তাই $\theta_1$ যখন $90^\circ$ ছুঁয়ে ফেলে, $\theta_2$ তখনো $90^\circ$-এর পেছনে। এরপর $\theta_2$ আরও বাড়লে $\theta_1$-এর আর যাওয়ার জায়গা থাকে না। আলো তাই বের হতে না পেরে পুরোটাই ঘন মাধ্যমে ফিরে আসে।
:::

প্রতিসরণের সূত্র থেকেই ব্যাপারটি দেখা যায়। ধরো ঘন মাধ্যমের প্রতিসরণাঙ্ক $n_2$, হালকা মাধ্যমের $n_1$। তাহলে

$$n_1\sin\theta_1 = n_2\sin\theta_2$$

$n_2 > n_1$ বলে $\sin\theta_1 > \sin\theta_2$, অর্থাৎ $\theta_1 > \theta_2$।

::: steps আপতন কোণ একটু একটু করে বাড়ালে কী হয়
1. **ছোট আপতন কোণ:** আলোর কিছুটা প্রতিফলিত হয়ে ঘন মাধ্যমে ফেরে, কিছুটা প্রতিসরিত হয়ে হালকা মাধ্যমে বেরিয়ে যায়।
2. **$\theta_2$ বাড়ানো হলো:** প্রতিসরণ কোণ $\theta_1$-ও বাড়ে এবং সব সময় $\theta_2$-এর চেয়ে বড় থাকে।
3. **$\theta_1 = 90^\circ$ হলো:** প্রতিসরিত রশ্মি দুই মাধ্যমের বিভেদতল ঘেঁষে চলে। তখনো $\theta_2 < 90^\circ$। এই $\theta_2$-ই ক্রান্তি কোণ।
4. **$\theta_2$ আরও বাড়ানো হলো:** প্রতিসরিত হওয়ার কোনো সুযোগ নেই। সবটুকু আলো প্রতিফলিত হয়ে ঘন মাধ্যমেই ফিরে আসে।
:::

::: fig চিত্র ৯.০৬: ঘন মাধ্যম ($n_2$) থেকে হালকা মাধ্যমে ($n_1$) যাওয়ার সময় আপতন কোণ $\theta_2$ বাড়ানোর তিনটি অবস্থা
<svg viewBox="0 0 546 268" width="520" class="anim">
<rect x="2" y="18" width="176" height="92" class="nostroke" style="fill:#fbfcfe"/>
<rect x="2" y="110" width="176" height="104" class="fillA nostroke"/>
<line x1="2" y1="110" x2="178" y2="110" class="thick"/>
<line x1="90" y1="24" x2="90" y2="204" class="dash thin"/>
<text x="10" y="64" class="lbl" text-anchor="start">n<tspan dy="4" font-size="11">1</tspan></text>
<text x="10" y="132" class="lbl" text-anchor="start">n<tspan dy="4" font-size="11">2</tspan></text>
<line x1="51.1" y1="193.4" x2="90" y2="110" pathLength="1" class="sB thick draw s1"/>
<line x1="59" y1="176.5" x2="62.8" y2="168.4" class="sB thick arrow s1"/>
<path d="M90 150 A40 40 0 0 1 73.1 146.3" class="arc s1"/>
<text x="76.9" y="169.7" class="lbl s1" text-anchor="middle">θ<tspan dy="4" font-size="11">2</tspan></text>
<line x1="90" y1="110" x2="128.9" y2="193.4" pathLength="1" class="sC thin draw s2"/>
<line x1="109.5" y1="151.9" x2="113.3" y2="160" class="sC thin arrow s2"/>
<path d="M104.4 140.8 A34 34 0 0 1 90 144" class="arc s2"/>
<text x="101.8" y="163.8" class="lbl s2" text-anchor="middle">θ<tspan dy="4" font-size="11">2</tspan></text>
<line x1="90" y1="110" x2="146.5" y2="42.6" pathLength="1" class="sA thick draw s3"/>
<line x1="123.8" y1="69.7" x2="129.6" y2="62.8" class="sA thick arrow s3"/>
<path d="M90 76 A34 34 0 0 1 111.8 83.9" class="arc s3"/>
<text x="107.1" y="67" class="lbl s3" text-anchor="middle">θ<tspan dy="4" font-size="11">1</tspan></text>
<text x="90" y="238" class="lbl s1" text-anchor="middle">θ<tspan dy="4" font-size="11">2</tspan><tspan dy="-4"> &lt; </tspan>θ<tspan dy="4" font-size="11">c</tspan></text>
<text x="90" y="260" class="bn b tA s3" text-anchor="middle">কিছু বের হয়</text>
<rect x="184" y="18" width="176" height="92" class="nostroke" style="fill:#fbfcfe"/>
<rect x="184" y="110" width="176" height="104" class="fillA nostroke"/>
<line x1="184" y1="110" x2="360" y2="110" class="thick"/>
<line x1="272" y1="24" x2="272" y2="204" class="dash thin"/>
<text x="192" y="64" class="lbl" text-anchor="start">n<tspan dy="4" font-size="11">1</tspan></text>
<text x="192" y="132" class="lbl" text-anchor="start">n<tspan dy="4" font-size="11">2</tspan></text>
<line x1="210.7" y1="178.6" x2="272" y2="110" pathLength="1" class="sB thick draw s5"/>
<line x1="230.4" y1="156.5" x2="236.4" y2="149.8" class="sB thick arrow s5"/>
<path d="M272 150 A40 40 0 0 1 245.3 139.8" class="arc s5"/>
<text x="251" y="167.3" class="lbl s5" text-anchor="middle">θ<tspan dy="4" font-size="11">2</tspan></text>
<line x1="272" y1="110" x2="333.3" y2="178.6" pathLength="1" class="sC thin draw s6"/>
<line x1="302.8" y1="144.4" x2="308.8" y2="151.2" class="sC thin arrow s6"/>
<path d="M294.7 135.3 A34 34 0 0 1 272 144" class="arc s6"/>
<text x="290.8" y="161.7" class="lbl s6" text-anchor="middle">θ<tspan dy="4" font-size="11">2</tspan></text>
<line x1="272" y1="110" x2="356" y2="110" pathLength="1" class="sA thick draw s7"/>
<line x1="330.2" y1="110" x2="339.2" y2="110" class="sA thick arrow s7"/>
<path d="M272 80 A30 30 0 0 1 302 110" class="arc s7"/>
<text x="294" y="70" class="lbl s7" text-anchor="start">θ<tspan dy="4" font-size="11">1</tspan><tspan dy="-4"> = 90°</tspan></text>
<text x="272" y="238" class="lbl s5" text-anchor="middle">θ<tspan dy="4" font-size="11">2</tspan><tspan dy="-4"> = </tspan>θ<tspan dy="4" font-size="11">c</tspan></text>
<text x="272" y="260" class="bn b tB s7" text-anchor="middle">তল ঘেঁষে যায়</text>
<rect x="366" y="18" width="176" height="92" class="nostroke" style="fill:#fbfcfe"/>
<rect x="366" y="110" width="176" height="104" class="fillA nostroke"/>
<line x1="366" y1="110" x2="542" y2="110" class="thick"/>
<line x1="454" y1="24" x2="454" y2="204" class="dash thin"/>
<text x="374" y="64" class="lbl" text-anchor="start">n<tspan dy="4" font-size="11">1</tspan></text>
<text x="374" y="132" class="lbl" text-anchor="start">n<tspan dy="4" font-size="11">2</tspan></text>
<line x1="377.7" y1="161.4" x2="454" y2="110" pathLength="1" class="sB thick draw s9"/>
<line x1="402.3" y1="144.9" x2="409.8" y2="139.8" class="sB thick arrow s9"/>
<path d="M454 150 A40 40 0 0 1 420.8 132.4" class="arc s9"/>
<text x="426.7" y="164.4" class="lbl s9" text-anchor="middle">θ<tspan dy="4" font-size="11">2</tspan></text>
<line x1="454" y1="110" x2="530.3" y2="161.4" pathLength="1" class="sC thick draw s10"/>
<line x1="492.3" y1="135.8" x2="499.8" y2="140.9" class="sC thick arrow s10"/>
<path d="M482.2 129 A34 34 0 0 1 454 144" class="arc s10"/>
<text x="478.5" y="159.1" class="lbl s10" text-anchor="middle">θ<tspan dy="4" font-size="11">2</tspan></text>
<rect x="402" y="40" width="104" height="18" class="nostroke s11" style="fill:#fbfcfe"/>
<text x="454" y="53" class="bn small tR s11" text-anchor="middle">প্রতিসরিত রশ্মি নেই</text>
<text x="454" y="238" class="lbl s9" text-anchor="middle">θ<tspan dy="4" font-size="11">2</tspan><tspan dy="-4"> &gt; </tspan>θ<tspan dy="4" font-size="11">c</tspan></text>
<text x="454" y="260" class="bn b tC s11" text-anchor="middle">পুরোটাই ফেরে</text>
</svg>
:::

| চিত্রের অংশ | কী বোঝায় |
|:---|:---|
| কমলা রশ্মি | ঘন মাধ্যমের ভেতর দিয়ে আসা আপতিত রশ্মি |
| নীল রশ্মি | হালকা মাধ্যমে বের হওয়া প্রতিসরিত রশ্মি |
| সবুজ রশ্মি | ঘন মাধ্যমে ফিরে আসা প্রতিফলিত রশ্মি; এর কোণও $\theta_2$ |
| খাড়া ড্যাশ রেখা | লম্ব; সব কোণ এখান থেকে মাপা হয় |

কাচ ($n_2=1.52$) থেকে বাতাসে ($n_1=1.00$) আলো পাঠালে $\theta_1$ কত দ্রুত বাড়ে, হিসাব করে দেখো:

| কাচের ভেতরে $\theta_2$ | $10^\circ$ | $20^\circ$ | $30^\circ$ | $40^\circ$ | $50^\circ$ |
|---|---|---|---|---|---|
| বাতাসে $\theta_1$ | $15.3^\circ$ | $31.3^\circ$ | $49.5^\circ$ | $77.7^\circ$ | বের হয় না |

::: fig চিত্র: কাচ থেকে বাতাসে যাওয়ার সময় $\theta_1$ বনাম $\theta_2$ লেখচিত্র। $\theta_c$-তে পৌঁছেই $\theta_1 = 90^\circ$
<svg viewBox="0 0 400 316" width="380" class="anim">
<rect x="199.9" y="65" width="166.1" height="207" class="fillC nostroke s5"/>
<line x1="60" y1="272" x2="60" y2="65" class="grid"/>
<line x1="60" y1="272" x2="366" y2="272" class="grid"/>
<line x1="111" y1="272" x2="111" y2="65" class="grid"/>
<line x1="60" y1="237.5" x2="366" y2="237.5" class="grid"/>
<line x1="162" y1="272" x2="162" y2="65" class="grid"/>
<line x1="60" y1="203" x2="366" y2="203" class="grid"/>
<line x1="213" y1="272" x2="213" y2="65" class="grid"/>
<line x1="60" y1="168.5" x2="366" y2="168.5" class="grid"/>
<line x1="264" y1="272" x2="264" y2="65" class="grid"/>
<line x1="60" y1="134" x2="366" y2="134" class="grid"/>
<line x1="315" y1="272" x2="315" y2="65" class="grid"/>
<line x1="60" y1="99.5" x2="366" y2="99.5" class="grid"/>
<line x1="366" y1="272" x2="366" y2="65" class="grid"/>
<line x1="60" y1="65" x2="366" y2="65" class="grid"/>
<text x="60" y="289" class="num" text-anchor="middle">0°</text>
<text x="53" y="277" class="num" text-anchor="end">0°</text>
<text x="162" y="289" class="num" text-anchor="middle">30°</text>
<text x="53" y="208" class="num" text-anchor="end">30°</text>
<text x="264" y="289" class="num" text-anchor="middle">60°</text>
<text x="53" y="139" class="num" text-anchor="end">60°</text>
<text x="366" y="289" class="num" text-anchor="middle">90°</text>
<text x="53" y="70" class="num" text-anchor="end">90°</text>
<line x1="60" y1="272" x2="379.6" y2="272" class="axis arrow"/>
<line x1="60" y1="272" x2="60" y2="44.3" class="axis arrow"/>
<path d="M60 272 L69.2 262.6 L78 253.4 L86.6 244.6 L94.8 235.9 L102.7 227.6 L110.4 219.4 L117.7 211.5 L124.7 203.7 L131.3 196.2 L137.7 188.8 L143.8 181.6 L149.5 174.5 L155 167.6 L160.1 160.8 L164.9 154.2 L169.4 147.7 L173.6 141.3 L177.5 135 L181.1 128.8 L184.3 122.7 L187.3 116.7 L189.9 110.8 L192.3 104.9 L194.3 99.1 L196 93.3 L197.4 87.6 L198.5 81.9 L199.3 76.3 L199.7 70.6 L199.9 65" pathLength="1" class="draw s2 sB thick"/>
<line x1="60" y1="272" x2="366" y2="65" class="dash sG s1"/>
<text x="311.6" y="163.9" class="bn small s1" text-anchor="middle">θ₁ = θ₂ হলে</text>
<circle cx="199.9" cy="65" r="4" class="fillRed nostroke s3"/>
<line x1="199.9" y1="65" x2="199.9" y2="272" class="dash sR s4"/>
<text x="199.9" y="289" class="lbl tR s4" text-anchor="middle">θ<tspan dy="4" font-size="11">c</tspan></text>
<text x="270.8" y="81.1" class="bn small tC b s5" text-anchor="middle">পূর্ণ অভ্যন্তরীণ প্রতিফলন</text>
<text x="250.4" y="101.8" class="bn small tC s5" text-anchor="middle">(প্রতিসরণ নেই)</text>
<text x="128" y="138.6" class="bn small tB s2" text-anchor="middle">প্রতিসরণ হয়</text>
<text x="213" y="310" class="bn" text-anchor="middle">ঘন মাধ্যমে আপতন কোণ θ<tspan dy="4" font-size="11">2</tspan></text>
<text x="52" y="28.2" class="bn" text-anchor="start">হালকা মাধ্যমে প্রতিসরণ কোণ θ<tspan dy="4" font-size="11">1</tspan></text>
</svg>
:::

::: formula পূর্ণ অভ্যন্তরীণ প্রতিফলন (Total Internal Reflection)
আলো ঘন মাধ্যম থেকে হালকা মাধ্যমের দিকে যাওয়ার সময় আপতন কোণ ক্রান্তি কোণের চেয়ে বড় হলে আলো প্রতিসরিত না হয়ে সম্পূর্ণটাই বিভেদতল থেকে প্রতিফলিত হয়ে ঘন মাধ্যমে ফিরে আসে। একে পূর্ণ অভ্যন্তরীণ প্রতিফলন বলে।
:::

::: tree পূর্ণ অভ্যন্তরীণ প্রতিফলনের দুটি শর্ত
- **দুটি শর্তই একসঙ্গে চাই**
  - **মাধ্যমের শর্ত** — আলোকে ঘন মাধ্যম থেকে হালকা মাধ্যমের দিকে যেতে হবে
  - **কোণের শর্ত** — ঘন মাধ্যমে আপতন কোণ ক্রান্তি কোণের চেয়ে বড় হতে হবে
:::

::: tip নামটা ভেঙে মনে রাখো
**পূর্ণ** = সবটুকু আলো ফেরে, **অভ্যন্তরীণ** = ঘন মাধ্যমের ভেতরেই ফেরে, **প্রতিফলন** = আপতন কোণ ও প্রতিফলন কোণ সমান। শর্ত মনে রাখার সংকেত: “**ঘন থেকে হালকা, কোণ ক্রান্তির বেশি**”।
:::

### ক্রান্তি কোণ বা সংকট কোণ

::: formula ক্রান্তি কোণ বা সংকট কোণ (Critical Angle)
আলো ঘন মাধ্যম থেকে হালকা মাধ্যমে যাওয়ার সময় ঘন মাধ্যমের যে আপতন কোণের জন্য হালকা মাধ্যমে প্রতিসরণ কোণ ঠিক $90^\circ$ হয়, সেই আপতন কোণকে ক্রান্তি কোণ বলে। একে $\theta_c$ দিয়ে লেখা হয়।

$$\sin\theta_c=\frac{n_1}{n_2}\qquad\text{বা}\qquad \theta_c=\sin^{-1}\!\left(\frac{n_1}{n_2}\right)$$
:::

**সূত্রটি কোথা থেকে এল?** প্রতিসরণের সূত্রে ক্রান্তি কোণের সংজ্ঞা বসালেই পাওয়া যায়।

::: steps $\sin\theta_c = n_1/n_2$ প্রতিপাদন
1. **প্রতিসরণের সূত্র লেখো:** $n_1\sin\theta_1=n_2\sin\theta_2$
2. **সংজ্ঞা বসাও:** $\theta_2=\theta_c$ হলে $\theta_1=90^\circ$, তাই $n_1\sin90^\circ=n_2\sin\theta_c$
3. **$\sin90^\circ=1$ বসাও:** $n_1=n_2\sin\theta_c$
4. **$n_2$ দিয়ে ভাগ করো:** $\sin\theta_c=\dfrac{n_1}{n_2}$
5. **কোণটি বের করো:** $\theta_c=\sin^{-1}\!\left(\dfrac{n_1}{n_2}\right)$
:::

| প্রতীক | অর্থ | একক |
|---|:---|:---|
| $n_1$ | হালকা মাধ্যমের প্রতিসরণাঙ্ক | নেই (অনুপাত) |
| $n_2$ | ঘন মাধ্যমের প্রতিসরণাঙ্ক | নেই (অনুপাত) |
| $\theta_1$ | হালকা মাধ্যমে প্রতিসরণ কোণ | ডিগ্রি ($^\circ$) |
| $\theta_2$ | ঘন মাধ্যমে আপতন কোণ | ডিগ্রি ($^\circ$) |
| $\theta_c$ | ক্রান্তি কোণ ($\theta_1=90^\circ$ হলে $\theta_2$-এর মান) | ডিগ্রি ($^\circ$) |

::: warn কোনটি উপরে, কোনটি নিচে?
ভাগফলটি সব সময় **ছোট ÷ বড়**, অর্থাৎ $\dfrac{\text{হালকা মাধ্যমের } n}{\text{ঘন মাধ্যমের } n}$। উল্টো বসালে $\sin\theta_c$ হবে $1$-এর বেশি, যা অসম্ভব। প্রশ্নে কোন মাধ্যমকে $1$ আর কোনটিকে $2$ বলা হয়েছে তা বদলাতে পারে। তাই প্রতীক মুখস্থ না করে কোন মাধ্যমটি ঘন, সেটি দেখো।
:::

**কাচ ও বাতাসের ক্রান্তি কোণ:** কাচের $n_2=1.52$, বাতাসের $n_1=1.00$।

$$\begin{aligned}
\sin\theta_c &= \frac{n_1}{n_2}=\frac{1.00}{1.52}=0.66\\
\theta_c &= \sin^{-1}(0.66)=41.8^\circ
\end{aligned}$$

অর্থাৎ কাচের ভেতর থেকে আলো $41.8^\circ$-এর বেশি কোণে কাচ-বাতাস বিভেদতলে পড়লে আর বাতাসে বের হয় না, পুরোটাই কাচে ফিরে আসে।

::: tip ক্যালকুলেটরে একটু আলাদা মান এলে
$41.8^\circ$ পাঠ্যবইয়ের দেওয়া মান। ক্যালকুলেটরে $\sin^{-1}(1.00\div1.52)$ চাপলে প্রায় $41.1^\circ$ আসে, আর আগে $0.66$ লিখে $\sin^{-1}(0.66)$ চাপলে আসে প্রায় $41.3^\circ$। কোনো সিদ্ধান্ত এতে বদলায় না। এই বইয়ে পাঠ্যবইয়ের $41.8^\circ$ ব্যবহার করা হয়েছে।
:::

### প্রিজমে পূর্ণ অভ্যন্তরীণ প্রতিফলন

একটি সমকোণী কাচের প্রিজমের দুটি সূক্ষ্মকোণই $45^\circ$ হলে সেটি চমৎকার আয়নার কাজ করে। নিচের ফুল থেকে আলো সোজা উপরে উঠে প্রিজমের নিচের তলে লম্বভাবে পড়ে, তাই না বেঁকে ভেতরে ঢোকে। এরপর অতিভুজে পড়ে $45^\circ$ কোণে।

::: fig চিত্র ৯.০৭: প্রিজমের অতিভুজে পূর্ণ অভ্যন্তরীণ প্রতিফলন। আপতন কোণ $45^\circ$, ক্রান্তি কোণ $41.8^\circ$
<svg viewBox="0 0 470 290" width="440" class="anim">
<polygon points="173,157 297,157 297,33" style="fill:#cfe8f7;stroke:#1b6ca8"/>
<path d="M287 157 v-10 h10" class="thin"/>
<g transform="translate(235 235)">
<path d="M0 8 Q-3 24 0 42" style="stroke:#2f9e44;stroke-width:2.6"/>
<path d="M-1 28 Q-18 26 -20 14 Q-6 14 -1 28 z" class="fillGreen nostroke"/>
<circle cx="0" cy="-8.5" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="8.1" cy="-2.6" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="5" cy="6.9" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="-5" cy="6.9" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="-8.1" cy="-2.6" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="0" cy="0" r="5" class="fillGold nostroke"/>
</g>
<line x1="201" y1="61" x2="267" y2="127" class="dash thin s2"/>
<line x1="235" y1="218" x2="235" y2="95" pathLength="1" class="sB thick draw s1"/>
<line x1="235" y1="171.7" x2="235" y2="162.7" class="sB thick arrow s1"/>
<line x1="235" y1="95" x2="392" y2="95" pathLength="1" class="sC thick draw s3"/>
<line x1="323.3" y1="95" x2="332.3" y2="95" class="sC thick arrow s3"/>
<path d="M252 112 A24 24 0 0 1 235 119" class="arc s2"/>
<path d="M265 95 A30 30 0 0 1 256.2 116.2" class="arc s3"/>
<text x="250" y="137" class="num small s2" text-anchor="middle">45°</text>
<text x="279" y="115" class="num small s3" text-anchor="middle">45°</text>
<path d="M424 95 Q407 78 394 95 Q407 112 424 95 z" class="fillW"/>
<circle cx="403" cy="95" r="6.5" class="fillBlue nostroke"/>
<circle cx="401" cy="95" r="3" class="dot"/>
<g class="s4">
<g style="opacity:.55" transform="matrix(0 -1 -1 0 95 95)">
<path d="M0 8 Q-3 24 0 42" style="stroke:#2f9e44;stroke-width:2.6"/>
<path d="M-1 28 Q-18 26 -20 14 Q-6 14 -1 28 z" class="fillGreen nostroke"/>
<circle cx="0" cy="-8.5" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="8.1" cy="-2.6" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="5" cy="6.9" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="-5" cy="6.9" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="-8.1" cy="-2.6" r="7" style="fill:#ec6fa3;stroke:#b83a74;stroke-width:.8"/>
<circle cx="0" cy="0" r="5" class="fillGold nostroke"/>
</g>
</g>
<line x1="235" y1="95" x2="113" y2="95" class="dash sR s4"/>
<text x="95" y="136" class="bn tR s4" text-anchor="middle">অবাস্তব ফুল</text>
<text x="95" y="153" class="bn small s4" text-anchor="middle">(এখানে আছে মনে হয়)</text>
<text x="268" y="250" class="bn" text-anchor="start">আসল ফুল</text>
<text x="409" y="128" class="bn" text-anchor="middle">চোখ</text>
<text x="330" y="176" class="bn tA" text-anchor="start">সমকোণী কাচের প্রিজম</text>
<line x1="328" y1="171" x2="286" y2="140" class="lead"/>
<text x="165" y="18" class="bn tB s2" text-anchor="middle">অতিভুজ: এখানেই পূর্ণ</text>
<text x="165" y="36" class="bn tB s2" text-anchor="middle">অভ্যন্তরীণ প্রতিফলন</text>
<line x1="236" y1="32" x2="264" y2="64" class="lead s2"/>
<text x="196" y="68" class="bn small s2" text-anchor="end">লম্ব</text>
</svg>
:::

::: steps ফুলের আলো চোখে পৌঁছানোর পথ
1. **ঢোকা:** আলো নিচের তলে লম্বভাবে পড়ে সোজা কাচে ঢোকে।
2. **অতিভুজে পড়া:** কাচ-বাতাস বিভেদতলে আপতন কোণ $45^\circ$। এটি $41.8^\circ$-এর বেশি।
3. **পুরোপুরি প্রতিফলন:** প্রতিফলন কোণও $45^\circ$, তাই রশ্মি মোট $90^\circ$ ঘুরে অনুভূমিক হয়ে যায়।
4. **চোখে পৌঁছানো:** পাশের তল দিয়ে সোজা বেরিয়ে চোখে ঢোকে। চোখ মনে করে আলো সোজা সামনে থেকে এসেছে, তাই ফুলটিকে সামনে দেখে। সেখানে আসলে কোনো ফুল নেই, এটি অবাস্তব প্রতিবিম্ব।
:::

::: task হাতে-কলমে: প্রিজমে পূর্ণ অভ্যন্তরীণ প্রতিফলন (পাঠ্যবই পৃষ্ঠা ২৫০)
একটি সমকোণী কাচের প্রিজম জোগাড় করে নিজের চোখে ঘটনাটি দেখো।

::: sol
**কী করবে:** প্রিজমের সমকোণ যে দুটি তলের মাঝে, তার একটিকে নিচে আর অন্যটিকে খাড়া রাখো। নিচের তলের তলায় একটি ফুল বা রঙিন কাগজ রাখো। খাড়া তলের সামনে চোখ রেখে প্রিজমের ভেতরে তাকাও।

**কী দেখবে:** নিচে রাখা ফুলটিকে মনে হবে সোজা সামনে আছে। অতিভুজটি ঝকঝকে আয়নার মতো দেখাবে।

**সিদ্ধান্ত:** অতিভুজে আপতন কোণ $45^\circ > 41.8^\circ$, তাই সেখানে কোনো প্রলেপ ছাড়াই পূর্ণ অভ্যন্তরীণ প্রতিফলন হয়।
:::
:::

::: compare সাধারণ প্রতিফলন বনাম পূর্ণ অভ্যন্তরীণ প্রতিফলন
| বৈশিষ্ট্য | সাধারণ প্রতিফলন | পূর্ণ অভ্যন্তরীণ প্রতিফলন |
|---|---|---|
| কোন দিক থেকে আলো আসে | যেকোনো মাধ্যম থেকে হতে পারে | শুধু ঘন থেকে হালকা মাধ্যমের দিকে |
| আপতন কোণ | যেকোনো কোণে হয় | ক্রান্তি কোণের চেয়ে বড় হতে হয় |
| কতটুকু আলো ফেরে | আংশিক; বাকিটা প্রতিসরিত বা শোষিত হয় | সবটুকু |
| প্রতিসরিত রশ্মি | থাকতে পারে | থাকে না |
| আয়না বা প্রলেপ | ভালো প্রতিফলনের জন্য দরকার | লাগে না, স্বচ্ছ মাধ্যমই যথেষ্ট |
| প্রতিফলনের সূত্র | মেনে চলে | মেনে চলে |
| উদাহরণ | আয়নায় মুখ দেখা | প্রিজম, রংধনু, মরীচিকা |
:::

::: warn দুটি প্রচলিত ভুল
- **হালকা থেকে ঘন মাধ্যমে** (যেমন বাতাস থেকে কাচে) আলো গেলে কোনো কোণেই পূর্ণ অভ্যন্তরীণ প্রতিফলন হয় না। তখন প্রতিসরণ কোণ আপতন কোণের চেয়ে ছোট, তাই তা কখনো $90^\circ$-এ পৌঁছায় না।
- আপতন কোণ ক্রান্তি কোণের **ঠিক সমান** হলে প্রতিসরিত রশ্মি বিভেদতল ঘেঁষে চলে। পূর্ণ অভ্যন্তরীণ প্রতিফলন হয় কোণটি এর চেয়ে **বড়** হলে।
:::
