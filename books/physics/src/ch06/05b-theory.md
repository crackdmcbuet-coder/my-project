### ক্যালোরিমিতির মূলনীতি (পাঠ্যবই ৬.৬)

::: concept শীতের গোসলের বালতি
বালতির ঠান্ডা পানিতে খানিকটা ফুটন্ত পানি ঢাললে কিছুক্ষণ পর পুরো পানিটাই আরামদায়ক গরম হয়ে যায়। গরম পানি তাপ ছেড়ে ঠান্ডা হয়েছে, আর ঠান্ডা পানি সেই তাপটুকু নিয়ে গরম হয়েছে। তাপের এই লেনদেনে টাকার হিসাবের মতোই একজন যতটুকু দেয়, অন্যজন ঠিক ততটুকু পায়।
:::

::: fig চিত্র: ক্যালোরিমিতির মূলনীতি
<svg viewBox="0 0 560 290" width="520" class="anim">
<rect x="50" y="34" width="140" height="74" rx="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<text x="120" y="66" class="bn b s1" text-anchor="middle">গরম বস্তু</text>
<text x="120" y="90" class="bn small s1" text-anchor="middle">বেশি তাপমাত্রা</text>
<rect x="370" y="34" width="140" height="74" rx="8" class="fillA sA s1"/>
<text x="440" y="66" class="bn b s1" text-anchor="middle">শীতল বস্তু</text>
<text x="440" y="90" class="bn small s1" text-anchor="middle">কম তাপমাত্রা</text>
<line x1="200" y1="58" x2="360" y2="58" class="arrow hl s2"/>
<line x1="200" y1="76" x2="360" y2="76" class="arrow hl s2"/>
<line x1="200" y1="94" x2="360" y2="94" class="arrow hl s2"/>
<text x="280" y="44" class="bn b tB s2" text-anchor="middle">তাপ</text>
<text x="120" y="130" class="bn small s2" text-anchor="middle">তাপ পরিত্যাগ করে</text>
<text x="440" y="130" class="bn small s2" text-anchor="middle">তাপ গ্রহণ করে</text>
<line x1="280" y1="112" x2="280" y2="158" class="arrow s3"/>
<rect x="150" y="166" width="130" height="62" rx="8" class="fillB sB s3"/>
<rect x="280" y="166" width="130" height="62" rx="8" class="fillB sB s3"/>
<text x="215" y="202" class="bn b s3" text-anchor="middle">তাপমাত্রা T</text>
<text x="345" y="202" class="bn b s3" text-anchor="middle">তাপমাত্রা T</text>
<text x="425" y="194" class="bn small s3" text-anchor="start">সমান হলে তাপ</text>
<text x="425" y="212" class="bn small s3" text-anchor="start">যাওয়া থামে</text>
<rect x="140" y="246" width="280" height="34" rx="8" class="fillC sC s4"/>
<text x="280" y="268" class="bn b tC s4" text-anchor="middle">পরিত্যক্ত তাপ = গৃহীত তাপ</text>
<circle cx="200" cy="76" r="5" class="fillRed nostroke s2"><animate attributeName="cx" values="200;350" dur="1.6s" repeatCount="indefinite"/></circle>
</svg>
:::

::: formula ক্যালোরিমিতির মূলনীতি (Fundamental Principles of Calorimetry)
**(i)** বেশি তাপমাত্রার বস্তু কম তাপমাত্রার বস্তুকে তাপ দিতে থাকে, যতক্ষণ না দুটির তাপমাত্রা সমান হয়।

**(ii)** উত্তপ্ত বস্তু যতটুকু তাপ ছাড়ে, শীতল বস্তু ঠিক ততটুকু তাপ নেয়।

$$\text{পরিত্যক্ত তাপ}=\text{গৃহীত তাপ}$$

**শর্ত:** ধরে নেওয়া হয়, এই আদান-প্রদানে অন্য কোনোভাবে (পাত্রে বা বাতাসে) তাপ নষ্ট হচ্ছে না।
:::

::: formula দুটি বস্তু মেশালে মিশ্রণের তাপমাত্রা
উত্তপ্ত বস্তু: ভর $m_1$, আপেক্ষিক তাপ $s_1$, তাপমাত্রা $T_1$। শীতল বস্তু: $m_2$, $s_2$, $T_2$। শেষ তাপমাত্রা $T$।

$$\begin{aligned}
m_1s_1(T_1-T) &= m_2s_2(T-T_2) \\
m_1s_1T_1-m_1s_1T &= m_2s_2T-m_2s_2T_2 \\
m_1s_1T_1+m_2s_2T_2 &= (m_1s_1+m_2s_2)\,T \\
T &= \frac{m_1s_1T_1+m_2s_2T_2}{m_1s_1+m_2s_2}
\end{aligned}$$

দুটিই একই পদার্থ হলে $s$ কেটে যায়: $T=\dfrac{m_1T_1+m_2T_2}{m_1+m_2}$।
:::

::: cards কোথায় কোন সূত্র
- **তাপমাত্রা বদলায়**
  অবস্থা একই থাকে (পানি পানিই থাকে): $Q=ms(T_2-T_1)$
- **অবস্থা বদলায়**
  তাপমাত্রা একই থাকে ($0^\circ\mathrm{C}$ বরফ গলে $0^\circ\mathrm{C}$ পানি): $Q=mL$
- **দুটোই ঘটে**
  বরফ গলে তারপর গরম হয়: দুই ধাপের তাপ যোগ করো, $mL+ms(T-0)$
:::

এখানে $L$ হলো একক ভরের সুপ্ততাপ; বরফ গলার জন্য $L=334\,\mathrm{kJ/kg}=334\times10^3\,\mathrm{J\,kg^{-1}}$।

::: steps ক্যালোরিমিতির অঙ্ক করার ধাপ
1. **দল ভাগ করো:** কে তাপ ছাড়ছে (উত্তপ্ত), কে তাপ নিচ্ছে (শীতল)।
2. **একক ঠিক করো:** ভর $\mathrm{kg}$-তে, $L$ ও $s$ জুলের এককে। $1\,\mathrm{liter}$ পানির ভর $1\,\mathrm{kg}$।
3. **শেষ তাপমাত্রা ধরো:** সবার চূড়ান্ত তাপমাত্রা $T$।
4. **তাপ লেখো:** ছাড়া তাপে $(\text{বেশি}-T)$, নেওয়া তাপে $(T-\text{কম})$; বরফ থাকলে $mL$ যোগ করো।
5. **সমান করে সমাধান করো:** পরিত্যক্ত তাপ $=$ গৃহীত তাপ।
6. **যাচাই করো:** শুধু তাপমাত্রা বদলালে $T$ অবশ্যই দুই শুরুর তাপমাত্রার মাঝখানে থাকবে।
:::

::: example উদাহরণ ৬.৯ (পাঠ্যবই পৃষ্ঠা ১৭৯-১৮০)
$30^\circ\mathrm{C}$ তাপমাত্রার $1\,\mathrm{liter}$ পানিতে $100\,\mathrm{gm}$ বরফ ছেড়ে দেওয়া হলো। সব বরফ গলে যাওয়ার পর মোট পানির তাপমাত্রা কত হবে? (বরফ গলনের সুপ্ততাপ $L=334\,\mathrm{kJ/kg}$)

::: sol
**দেওয়া আছে:** বরফের তাপমাত্রা $0^\circ\mathrm{C}$ ধরা হলো।

- বরফের ভর $m_1=100\,\mathrm{gm}=0.1\,\mathrm{kg}$
- পানির ভর $m_2=1\,\mathrm{kg}$
- পানির আপেক্ষিক তাপ $s=4.2\times10^3\,\mathrm{J\,kg^{-1}\,K^{-1}}$
- $L=334\times10^3\,\mathrm{J\,kg^{-1}}$

**নির্ণেয়:** চূড়ান্ত তাপমাত্রা $T$

**সূত্র:** গৃহীত তাপ $=$ পরিত্যক্ত তাপ

::: fig চিত্র: উদাহরণ ৬.৯-এর তাপের হিসাব ধাপে ধাপে
<svg viewBox="0 0 560 282" width="520" class="anim">
<text x="20" y="24" class="bn b tA" text-anchor="start">তাপ গ্রহণ করে (0.1 kg)</text>
<rect x="20" y="36" width="120" height="56" rx="8" class="fillA sA s1"/>
<text x="80" y="60" class="bn b s1" text-anchor="middle">বরফ</text>
<text x="80" y="82" class="num s1" text-anchor="middle">0°C</text>
<line x1="146" y1="64" x2="214" y2="64" class="arrow hl s2"/>
<text x="180" y="54" class="num b s2" text-anchor="middle">m₁L</text>
<text x="180" y="84" class="bn small s2" text-anchor="middle">গলা</text>
<rect x="220" y="36" width="120" height="56" rx="8" class="fillA sA s2"/>
<text x="280" y="60" class="bn b s2" text-anchor="middle">গলা পানি</text>
<text x="280" y="82" class="num s2" text-anchor="middle">0°C</text>
<line x1="346" y1="64" x2="414" y2="64" class="arrow hl s3"/>
<text x="380" y="54" class="num b s3" text-anchor="middle">m₁sT</text>
<text x="380" y="84" class="bn small s3" text-anchor="middle">গরম হওয়া</text>
<rect x="420" y="36" width="120" height="56" rx="8" class="fillB sB s3"/>
<text x="480" y="60" class="bn b s3" text-anchor="middle">পানি</text>
<text x="480" y="82" class="lbl s3" text-anchor="middle">T</text>
<line x1="280" y1="164" x2="280" y2="102" class="arrow thick hl s2"/>
<text x="292" y="138" class="bn b tB s2" text-anchor="start">তাপ</text>
<rect x="20" y="170" width="120" height="56" rx="8" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<text x="80" y="194" class="bn b s1" text-anchor="middle">পানি</text>
<text x="80" y="216" class="num s1" text-anchor="middle">30°C</text>
<line x1="146" y1="198" x2="414" y2="198" class="arrow s2"/>
<text x="280" y="188" class="num b s2" text-anchor="middle">m₂s(30 − T)</text>
<text x="280" y="218" class="bn small s2" text-anchor="middle">ঠান্ডা হওয়া</text>
<rect x="420" y="170" width="120" height="56" rx="8" class="fillB sB s3"/>
<text x="480" y="194" class="bn b s3" text-anchor="middle">পানি</text>
<text x="480" y="216" class="lbl s3" text-anchor="middle">T</text>
<text x="20" y="250" class="bn b tB" text-anchor="start">তাপ ত্যাগ করে (1 kg)</text>
<rect x="230" y="240" width="310" height="32" rx="8" class="fillC sC s4"/>
<text x="385" y="261" class="num b s4" text-anchor="middle">m₁L + m₁sT = m₂s(30 − T)</text>
</svg>
:::

**গৃহীত তাপ:** বরফ গলতে $m_1L$, তারপর গলা পানি $0^\circ\mathrm{C}$ থেকে $T$ পর্যন্ত উঠতে $m_1s(T-0)$।

**পরিত্যক্ত তাপ:** $1\,\mathrm{kg}$ পানি $30^\circ\mathrm{C}$ থেকে $T$-তে নামতে $m_2s(30-T)$।

$$\begin{aligned}
m_1L+m_1sT &= m_2s(30-T) \\
(m_1+m_2)sT &= 30\,m_2s-m_1L \\
T &= \frac{30\,m_2s-m_1L}{(m_1+m_2)s} \\
&= \frac{30\times1\times4.2\times10^3-0.1\times334\times10^3}{(0.1+1)\times4.2\times10^3} \\
&= \frac{126000-33400}{4620} \\
&= \frac{92600}{4620}\approx20
\end{aligned}$$

**উত্তর:** চূড়ান্ত তাপমাত্রা প্রায় $20^\circ\mathrm{C}$।
:::
:::

::: fig চিত্র: উদাহরণ ৬.৯-এ তাপের জমা-খরচ (দণ্ডের দৈর্ঘ্য তাপের সমানুপাতিক)
<svg viewBox="0 0 560 184" width="520" class="anim">
<text x="40" y="22" class="bn" text-anchor="start">30°C পানি যে তাপ ছাড়ল</text>
<rect x="40" y="30" width="476.725" height="40" rx="0" class="s1" style="fill:#f4a8a8;stroke:#b54848"/>
<text x="278.36260000000004" y="56" class="bn b s1" text-anchor="middle">41,800 J (প্রায়)</text>
<text x="40" y="102" class="bn" text-anchor="start">বরফ যে তাপ নিল</text>
<rect x="40" y="110" width="380.76" height="40" rx="0" class="fillA sA s2"/>
<rect x="420.76" y="110" width="95.9652" height="40" rx="0" class="fillB sB s3"/>
<text x="230.38" y="136" class="num b s2" text-anchor="middle">33,400 J</text>
<text x="468.7426" y="136" class="num b s3" text-anchor="middle">8,400 J</text>
<text x="230.38" y="172" class="bn small s2" text-anchor="middle">শুধু গলতে (m₁L)</text>
<text x="468.7426" y="172" class="bn small s3" text-anchor="middle">0°C থেকে T</text>
</svg>
:::

লক্ষ করো, বরফের নেওয়া তাপের বেশির ভাগই গেছে শুধু গলতে। তাই $0^\circ\mathrm{C}$ পানির চেয়ে $0^\circ\mathrm{C}$ বরফ পানীয়কে অনেক বেশি ঠান্ডা করে।

::: example উদাহরণ ৬.১০ (পাঠ্যবই পৃষ্ঠা ১৮০-১৮১)
$75^\circ\mathrm{C}$ তাপমাত্রার $2\,\mathrm{liter}$ পানিতে $20^\circ\mathrm{C}$ তাপমাত্রার $1\,\mathrm{liter}$ পানি মেশানো হলো। চূড়ান্ত তাপমাত্রা কত?

::: sol
**দেওয়া আছে:**

- গরম পানি: $m_1=2\,\mathrm{kg}$, তাপমাত্রা $75^\circ\mathrm{C}$
- ঠান্ডা পানি: $m_2=1\,\mathrm{kg}$, তাপমাত্রা $20^\circ\mathrm{C}$
- পানির আপেক্ষিক তাপ $s=4.2\times10^3\,\mathrm{J\,kg^{-1}\,K^{-1}}$

**নির্ণেয়:** চূড়ান্ত তাপমাত্রা $T$

**সূত্র:** পরিত্যক্ত তাপ $=$ গৃহীত তাপ

$$\begin{aligned}
m_1s(75-T) &= m_2s(T-20) \\
75m_1-m_1T &= m_2T-20m_2 \\
T &= \frac{75m_1+20m_2}{m_1+m_2} \\
&= \frac{75\times2+20\times1}{2+1} \\
&= \frac{170}{3}=56.66\ldots
\end{aligned}$$

**উত্তর:** প্রায় $56.6^\circ\mathrm{C}$ (আসন্ন মানে $56.7^\circ\mathrm{C}$)।
:::
:::

::: warn পাঠ্যবইয়ের সূচকের দিকে খেয়াল রাখো
পাঠ্যবইয়ে শুরুতে $1\,\mathrm{liter}$ পানির ভরকে $m_1$ আর $2\,\mathrm{liter}$ পানির ভরকে $m_2$ বলা হয়েছে, কিন্তু সমীকরণে $75^\circ\mathrm{C}$-এর (অর্থাৎ $2\,\mathrm{liter}$) পানির সাথে $m_1$ বসেছে। ওপরের সমাধানে তাই গরম পানির ভরই $m_1=2\,\mathrm{kg}$ ধরা হয়েছে। উত্তর একই থাকে। নিজে লেখার সময় যার ভর, তার তাপমাত্রার সাথেই গুণ করো।
:::

::: fig চিত্র: ভর দ্বিগুণ, তাই তাপমাত্রার পরিবর্তন অর্ধেক
<svg viewBox="0 0 560 166" width="520" class="anim">
<line x1="40" y1="100" x2="515" y2="100" class="thick"/>
<line x1="50" y1="92" x2="50" y2="108" class="thick"/>
<text x="50.0" y="130" class="num b" text-anchor="middle">20°C</text>
<line x1="501" y1="92" x2="501" y2="108" class="thick"/>
<text x="500.99999999999994" y="130" class="num b" text-anchor="middle">75°C</text>
<text x="54.0" y="154" class="num" text-anchor="middle">1 kg</text>
<text x="496.99999999999994" y="154" class="num" text-anchor="middle">2 kg</text>
<line x1="52" y1="72" x2="346.667" y2="72" class="arrow aux s1"/>
<text x="200.33333333333331" y="58" class="bn tA s1" text-anchor="middle">36.7° ওঠে</text>
<line x1="499" y1="72" x2="354.667" y2="72" class="arrow s2 sR"/>
<text x="425.83333333333326" y="58" class="bn s2" text-anchor="middle">18.3° নামে</text>
<circle cx="350.667" cy="100" r="6" class="fillGreen s3"/>
<text x="350.66666666666663" y="130" class="num b s3" text-anchor="middle">56.7°C</text>
<text x="350.66666666666663" y="30" class="bn b tC s3" text-anchor="middle">মেলার তাপমাত্রা T</text>
<line x1="350.667" y1="38" x2="350.667" y2="92" class="lead s3"/>
</svg>
:::

::: fig চিত্র: গরম পানি ঠান্ডা হয়, শীতল পানি গরম হয়, শেষে দুটি একই তাপমাত্রায় মেলে (সময়ের অক্ষ প্রতীকী)
<svg viewBox="0 0 530 270" width="480" class="anim">
<line x1="80" y1="190" x2="420" y2="190" class="grid"/>
<text x="72" y="195.0" class="num" text-anchor="end">20</text>
<line x1="80" y1="140" x2="420" y2="140" class="grid"/>
<text x="72" y="145.0" class="num" text-anchor="end">40</text>
<line x1="80" y1="90" x2="420" y2="90" class="grid"/>
<text x="72" y="95.0" class="num" text-anchor="end">60</text>
<line x1="80" y1="40" x2="420" y2="40" class="grid"/>
<text x="72" y="45.0" class="num" text-anchor="end">80</text>
<text x="72" y="245" class="num" text-anchor="end">0</text>
<line x1="80" y1="240" x2="436" y2="240" class="axis"/>
<line x1="80" y1="240" x2="80" y2="26" class="axis"/>
<text x="88" y="24" class="bn small" text-anchor="start">তাপমাত্রা (°C)</text>
<text x="420" y="260" class="bn small" text-anchor="middle">সময়</text>
<path d="M80.0 52.5 L92.4 60.8 L104.8 67.6 L117.2 73.2 L129.6 77.7 L142.0 81.5 L154.4 84.5 L166.8 87.0 L179.2 89.1 L191.6 90.8 L204.0 92.1 L216.4 93.3 L228.8 94.2 L241.2 94.9 L253.6 95.5 L266.0 96.1 L278.4 96.5 L290.8 96.8 L303.2 97.1 L315.6 97.3 L328.0 97.5 L340.4 97.6 L352.8 97.8 L365.2 97.9 L377.6 98.0 L390.0 98.0 L402.4 98.1" pathLength="1" class="draw s1 thick" style="stroke:#c0392b"/>
<path d="M80.0 190.0 L92.4 173.4 L104.8 159.8 L117.2 148.6 L129.6 139.5 L142.0 132.1 L154.4 125.9 L166.8 120.9 L179.2 116.8 L191.6 113.5 L204.0 110.7 L216.4 108.5 L228.8 106.6 L241.2 105.1 L253.6 103.9 L266.0 102.9 L278.4 102.1 L290.8 101.4 L303.2 100.8 L315.6 100.4 L328.0 100.0 L340.4 99.7 L352.8 99.5 L365.2 99.3 L377.6 99.1 L390.0 99.0 L402.4 98.8" pathLength="1" class="draw s2 thick aux"/>
<line x1="80" y1="98.3333" x2="420" y2="98.3333" class="dash thin s3"/>
<text x="150" y="56.5" class="bn small s1" text-anchor="start">75°C-এর 2 kg পানি</text>
<text x="180" y="157.5" class="bn small tA s2" text-anchor="start">20°C-এর 1 kg পানি</text>
<text x="428" y="103.33333333333334" class="num b s3" text-anchor="start">T = 56.7°C</text>
</svg>
:::

::: example উদাহরণ ৬.১১ (পাঠ্যবই পৃষ্ঠা ১৮১)
$120^\circ\mathrm{C}$ তাপমাত্রার $10\,\mathrm{gm}$ ভরের এক টুকরা লোহা $30^\circ\mathrm{C}$ তাপমাত্রার $1\,\mathrm{kg}$ পানিতে ছেড়ে দেওয়া হলো। পানির তাপমাত্রা কত হবে?

::: sol
**দেওয়া আছে:**

- লোহা: $m_1=10\,\mathrm{gm}=0.01\,\mathrm{kg}$, $s_1=0.45\times10^3\,\mathrm{J\,kg^{-1}\,K^{-1}}$, তাপমাত্রা $120^\circ\mathrm{C}$
- পানি: $m_2=1\,\mathrm{kg}$, $s_2=4.2\times10^3\,\mathrm{J\,kg^{-1}\,K^{-1}}$, তাপমাত্রা $30^\circ\mathrm{C}$

**নির্ণেয়:** চূড়ান্ত তাপমাত্রা $T$

**সূত্র:** লোহার পরিত্যক্ত তাপ $=$ পানির গৃহীত তাপ

$$\begin{aligned}
m_1s_1(120-T) &= m_2s_2(T-30) \\
T &= \frac{120\,m_1s_1+30\,m_2s_2}{m_1s_1+m_2s_2} \\
&= \frac{120\times0.01\times450+30\times1\times4200}{0.01\times450+1\times4200} \\
&= \frac{540+126000}{4.5+4200} \\
&= \frac{126540}{4204.5}\approx30.1
\end{aligned}$$

**উত্তর:** পানির তাপমাত্রা হবে প্রায় $30.1^\circ\mathrm{C}$।
:::
:::

::: fig চিত্র: ছোট এক টুকরা গরম লোহা অনেকটা পানিতে পড়লে
<svg viewBox="0 0 520 232" width="460" class="anim">
<rect x="62" y="100" width="136" height="98" rx="0" class="fillA nostroke s1"/>
<path d="M60 60 V200 H200 V60" class="thick s1"/>
<rect x="116" y="30" width="28" height="28" rx="3" class="s1" style="fill:#e88;stroke:#a33"/>
<line x1="130" y1="64" x2="130" y2="92" class="arrow hl s1"/>
<line x1="208" y1="34" x2="146" y2="42" class="lead s1"/>
<text x="212" y="38" class="bn s1" text-anchor="start">লোহা 0.01 kg</text>
<text x="212" y="56" class="num s1" text-anchor="start">120°C</text>
<text x="130" y="150" class="bn s1" text-anchor="middle">পানি 1 kg</text>
<text x="130" y="172" class="num s1" text-anchor="middle">30°C</text>
<line x1="222" y1="140" x2="312" y2="140" class="arrow s2"/>
<text x="267" y="130" class="bn small s2" text-anchor="middle">তাপ বিনিময়</text>
<rect x="342" y="100" width="136" height="98" rx="0" class="fillA nostroke s3"/>
<path d="M340 60 V200 H480 V60" class="thick s3"/>
<rect x="396" y="168" width="28" height="28" rx="3" class="fillGray sN s3"/>
<text x="410" y="130" class="bn s3" text-anchor="middle">পানি ও লোহা</text>
<text x="410" y="154" class="num b s3" text-anchor="middle">30.1°C</text>
<text x="130" y="222" class="bn b s1" text-anchor="middle">শুরুতে</text>
<text x="410" y="222" class="bn b s3" text-anchor="middle">শেষে</text>
</svg>
:::

লোহা প্রায় $90^\circ\mathrm{C}$ ঠান্ডা হলেও পানি গরম হয়েছে মাত্র প্রায় $0.1^\circ\mathrm{C}$। কারণ তাপ ধারণক্ষমতা: লোহার টুকরার $m_1s_1=4.5\,\mathrm{J\,K^{-1}}$, আর পানির $m_2s_2=4200\,\mathrm{J\,K^{-1}}$।

::: example বাড়তি উদাহরণ: অজানা ধাতুর আপেক্ষিক তাপ
$100^\circ\mathrm{C}$ তাপমাত্রার $0.5\,\mathrm{kg}$ ভরের একটি ধাতুখণ্ড $20^\circ\mathrm{C}$ তাপমাত্রার $0.8\,\mathrm{kg}$ পানিতে ছাড়া হলো। চূড়ান্ত তাপমাত্রা $25^\circ\mathrm{C}$ হলে ধাতুটির আপেক্ষিক তাপ কত?

::: sol
**দেওয়া আছে:** ধাতু $m_1=0.5\,\mathrm{kg}$, $100^\circ\mathrm{C}$; পানি $m_2=0.8\,\mathrm{kg}$, $20^\circ\mathrm{C}$, $s_2=4200\,\mathrm{J\,kg^{-1}\,K^{-1}}$; $T=25^\circ\mathrm{C}$

**নির্ণেয়:** ধাতুর আপেক্ষিক তাপ $s_1$

$$\begin{aligned}
m_1s_1(100-25) &= m_2s_2(25-20) \\
0.5\times s_1\times75 &= 0.8\times4200\times5 \\
37.5\,s_1 &= 16800 \\
s_1 &= 448
\end{aligned}$$

**উত্তর:** $448\,\mathrm{J\,kg^{-1}\,K^{-1}}$ (লোহার মানের খুব কাছাকাছি)।
:::
:::

::: example বাড়তি উদাহরণ: সব বরফ কি গলবে?
$30^\circ\mathrm{C}$ তাপমাত্রার $1\,\mathrm{kg}$ পানিতে $0^\circ\mathrm{C}$ তাপমাত্রার $0.5\,\mathrm{kg}$ বরফ দেওয়া হলো। সব বরফ গলবে কি? শেষ তাপমাত্রা কত?

::: sol
**পানি সবচেয়ে বেশি যতটা তাপ দিতে পারে** ($30^\circ\mathrm{C}$ থেকে $0^\circ\mathrm{C}$ পর্যন্ত নেমে):

$$1\times4200\times30=126000\,\mathrm{J}$$

**সব বরফ গলতে লাগবে:**

$$0.5\times334\times10^3=167000\,\mathrm{J}$$

$126000<167000$, তাই সব বরফ গলবে না। গলবে

$$m=\frac{126000}{334\times10^3}\approx0.377\,\mathrm{kg}$$

**উত্তর:** প্রায় $0.377\,\mathrm{kg}$ বরফ গলবে, বাকি প্রায় $0.123\,\mathrm{kg}$ বরফ হয়েই থাকবে এবং শেষ তাপমাত্রা হবে $0^\circ\mathrm{C}$।
:::
:::

::: warn বরফের অঙ্কে $mL$ ভুলে যেয়ো না
শুধু $ms(T-0)$ লিখলে ধরে নেওয়া হয় বরফ আগে থেকেই পানি ছিল। আগে গলার তাপ $mL$, তারপর গরম হওয়ার তাপ। আর সূত্রে $T$ ঋণাত্মক এলে বুঝবে, সব বরফ গলেনি।
:::
