### ৯.১.১ প্রতিসরণের সূত্র

প্রতিফলনের মতো এখানেও প্রথম কাজ হলো, রশ্মি যে বিন্দুতে সীমানায় পড়েছে সেখানে একটি **লম্ব** (বা অভিলম্ব) কল্পনা করা। সব কোণ মাপা হয় এই লম্ব থেকে, সীমানার তল থেকে নয়।

::: fig চিত্র ৯.০১: প্রথম মাধ্যম থেকে দ্বিতীয় মাধ্যমে আলোর প্রতিসরণ
<svg viewBox="0 0 560 330" width="480" class="anim">
<polygon points="187.0,131.0 373.0,199.0 373.0,311.0 187.0,243.0" class="thin" style="fill:#fff7ed;fill-opacity:.9"/>
<polygon points="95.0,188.0 281.0,256.0 465.0,142.0 279.0,74.0" class="thin sA" style="fill:#bfdcf7;fill-opacity:.72"/>
<polygon points="187.0,131.0 373.0,199.0 373.0,87.0 187.0,19.0" class="thin" style="fill:#fff3e0;fill-opacity:.62"/>
<line x1="280.0" y1="59.0" x2="280.0" y2="271.0" class="dash s1"/>
<line x1="202.4" y1="53.2" x2="280.0" y2="165.0" pathLength="1" class="draw sR thick s2"/>
<polygon points="247.9,118.8 238.5,113.1 245.9,108.0" class="nostroke s2" style="fill:#d92d20"/>
<line x1="280.0" y1="165.0" x2="323.0" y2="267.1" pathLength="1" class="draw sA thick s4"/>
<polygon points="322.8,266.6 314.7,259.2 323.0,255.7" class="nostroke s4" style="fill:#1b6ca8"/>
<path d="M280.0 121.0 L277.3 120.1 L274.7 119.4 L272.0 118.9 L269.4 118.6 L266.8 118.5 L264.3 118.6 L261.9 118.9 L259.5 119.4 L257.3 120.1 L255.1 121.0 L253.0 122.1 L251.1 123.3" class="arc s3"/>
<path d="M280.0 215.0 L281.9 215.7 L283.8 216.2 L285.7 216.7 L287.6 217.1 L289.4 217.4 L291.3 217.6 L293.1 217.8 L294.9 217.8 L296.7 217.8 L298.5 217.6 L300.2 217.4 L301.9 217.1" class="arc s5"/>
<text x="258.1" y="107.0" class="lbl s3" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan></text>
<text x="295.8" y="239.5" class="lbl s5" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan></text>
<path d="M173.0 139.7 L173.0 125.7 L187.0 117.0" class="sB"/>
<text x="165.0" y="123.7" class="num" text-anchor="end">90°</text>
<text x="462.0" y="72.0" class="bn b" text-anchor="start">প্রথম মাধ্যম</text>
<text x="462.0" y="264.0" class="bn b tA" text-anchor="start">দ্বিতীয় মাধ্যম</text>
<text x="462.0" y="166.0" class="bn tA" text-anchor="start">বিভেদতল</text>
<line x1="458.0" y1="162.0" x2="407.1" y2="150.4" class="lead"/>
<text x="440.0" y="28.0" class="bn small" text-anchor="middle">খাড়া তল (আপতিত রশ্মি ও</text>
<text x="440.0" y="44.0" class="bn small" text-anchor="middle">লম্ব দিয়ে তৈরি)</text>
<line x1="366.0" y1="40.0" x2="360.0" y2="100.2" class="lead"/>
<text x="262.0" y="22.0" class="bn s1" text-anchor="middle">লম্ব</text>
<line x1="268.0" y1="28.0" x2="280.0" y2="58.0" class="lead s1"/>
<text x="100.0" y="34.0" class="bn tR s2" text-anchor="middle">আপতিত রশ্মি</text>
<line x1="144.0" y1="38.0" x2="208.2" y2="64.4" class="lead s2"/>
<text x="170.0" y="316.0" class="bn tA s4" text-anchor="middle">প্রতিসরিত রশ্মি</text>
<line x1="222.0" y1="312.0" x2="317.0" y2="261.1" class="lead s4"/>
</svg>
:::

| চিত্রের অংশ | পরিচয় |
|:---|:---|
| বিভেদতল | দুই মাধ্যমের সীমানা; চিত্রে অনুভূমিক নীল তল |
| লম্ব | আপতন বিন্দুতে বিভেদতলের সাথে $90^\circ$ কোণে আঁকা রেখা |
| আপতিত রশ্মি | প্রথম মাধ্যমে যে রশ্মি এসে বিভেদতলে পড়ে |
| প্রতিসরিত রশ্মি | দ্বিতীয় মাধ্যমে যে রশ্মি এগিয়ে যায় |
| আপতন কোণ, $\theta_1$ | লম্বের সাথে আপতিত রশ্মির কোণ |
| প্রতিসরণ কোণ, $\theta_2$ | দ্বিতীয় মাধ্যমে লম্বের সাথে প্রতিসরিত রশ্মির কোণ |

::: formula প্রতিসরণের প্রথম সূত্র
আপতিত রশ্মি এবং লম্ব মিলে যে সমতল ঠিক করে দেয়, প্রতিসরিত রশ্মি সেই সমতলেই থাকে।
:::

::: formula প্রতিসরণের দ্বিতীয় সূত্র
$$n_1\sin\theta_1=n_2\sin\theta_2$$

$n_1$ = প্রথম মাধ্যমের প্রতিসরণাঙ্ক, $n_2$ = দ্বিতীয় মাধ্যমের প্রতিসরণাঙ্ক (দুটিরই একক নেই); $\theta_1$ = আপতন কোণ, $\theta_2$ = প্রতিসরণ কোণ (ডিগ্রিতে লেখা হয়)।
:::

::: concept সূত্রটি আসলে কী বলছে?
সীমানার দুই পাশে $n\sin\theta$ গুণফলটা সমান থাকে। যে পাশে $n$ বড়, সেই পাশে $\sin\theta$ ছোট হতে হবে, তাই কোণও ছোট। অর্থাৎ বেশি প্রতিসরণাঙ্কের মাধ্যমে রশ্মি লম্বের বেশি কাছে থাকে।
:::

**বেগ থেকে সূত্রটি মিলিয়ে দেখা (বাড়তি)।** কাদায় নামা সারির ছবিটি আবার দেখো। সারি যেদিকে চলে তার সাথে সারিটি লম্বভাবে থাকে, তাই সীমানার সাথে সারির কোণ আর লম্বের সাথে চলার দিকের কোণ সমান। এ জন্য ছবির $\theta_1$ আপতন কোণের এবং $\theta_2$ প্রতিসরণ কোণের সমান। একই সময় $t$-তে সারির $B$ প্রান্ত যায় $BC=v_1t$, আর $A$ প্রান্ত যায় $AD=v_2t$। $ABC$ ও $ADC$ ত্রিভুজে $B$ ও $D$ কোণ সমকোণ, দুটিরই অতিভুজ $AC$:

$$\begin{aligned}
\sin\theta_1&=\frac{BC}{AC}=\frac{v_1t}{AC},\qquad \sin\theta_2=\frac{AD}{AC}=\frac{v_2t}{AC}\\
\therefore\ \frac{\sin\theta_1}{\sin\theta_2}&=\frac{v_1}{v_2}=\frac{c/n_1}{c/n_2}=\frac{n_2}{n_1}\\
\therefore\ n_1\sin\theta_1&=n_2\sin\theta_2
\end{aligned}$$

### ঘন মাধ্যম, হালকা মাধ্যম ও রশ্মি বাঁকার দিক

প্রথম মাধ্যম শূন্য বা বাতাস হলে $n_1=1$। তখন দ্বিতীয় সূত্র থেকে পাই

::: formula বাতাস বা শূন্য মাধ্যম থেকে আপতিত হলে
$$n_2=\frac{\sin\theta_1}{\sin\theta_2}$$

$n_2>1$ বলে $\sin\theta_2<\sin\theta_1$, অর্থাৎ $\theta_2<\theta_1$। প্রতিসরণের পর রশ্মি লম্বের দিকে সরে আসে।
:::

::: fig চিত্র: আলোর হিসাবে কে কত ঘন, তা ঠিক করে প্রতিসরণাঙ্ক
<svg viewBox="0 0 560 176" width="500" class="anim">
<line x1="40.0" y1="90.0" x2="540.0" y2="90.0" class="arrow axis thick"/>
<circle cx="60.0" cy="90.0" r="8" class="fillGold nostroke s1"/>
<text x="60.0" y="72.0" class="num b s1" text-anchor="middle">1.00</text>
<text x="66.0" y="118.0" class="bn small s1" text-anchor="middle">শূন্য ও বাতাস</text>
<circle cx="159.0" cy="90.0" r="8" class="fillBlue nostroke s2"/>
<text x="159.0" y="72.0" class="num b s2" text-anchor="middle">1.33</text>
<text x="155.0" y="118.0" class="bn small s2" text-anchor="middle">পানি</text>
<circle cx="216.0" cy="90.0" r="8" class="fillGreen nostroke s3"/>
<text x="216.0" y="72.0" class="num b s3" text-anchor="middle">1.52</text>
<text x="232.0" y="118.0" class="bn small s3" text-anchor="middle">সাধারণ কাচ</text>
<circle cx="486.0" cy="90.0" r="8" class="nostroke s4" style="fill:#8b6fd0"/>
<text x="486.0" y="72.0" class="num b s4" text-anchor="middle">2.42</text>
<text x="486.0" y="118.0" class="bn small s4" text-anchor="middle">হীরা</text>
<text x="545.0" y="74.0" class="lbl" text-anchor="middle">n</text>
<line x1="150.0" y1="28.0" x2="420.0" y2="28.0" class="arrow sB thick s5"/>
<text x="285.0" y="20.0" class="bn tB s5" text-anchor="middle">আলোর জন্য বেশি ঘন, বেগ কম</text>
<line x1="420.0" y1="150.0" x2="150.0" y2="150.0" class="arrow sA thick s6"/>
<text x="285.0" y="170.0" class="bn tA s6" text-anchor="middle">আলোর জন্য বেশি হালকা, বেগ বেশি</text>
</svg>
:::

::: warn "ঘন" মানে এখানে ভারী নয়
আলোর আলোচনায় **ঘন মাধ্যম** মানে যার প্রতিসরণাঙ্ক $n$ তুলনায় বেশি, আর **হালকা মাধ্যম** মানে যার $n$ তুলনায় কম। ভরের ঘনত্ব দিয়ে এখানে ঘন বা হালকা বলা হয় না। আবার কথাটা তুলনামূলক: কাচ পানির তুলনায় ঘন, কিন্তু হীরার তুলনায় হালকা।
:::

::: fig চিত্র ৯.০২: হালকা থেকে ঘন মাধ্যমে রশ্মি লম্বের দিকে বাঁকে, ঘন থেকে হালকা মাধ্যমে লম্ব থেকে দূরে সরে (ধূসর ড্যাশ রেখা: না বাঁকলে যে পথে যেত)
<svg viewBox="0 0 560 312" width="520" class="anim">
<rect x="10.0" y="40.0" width="255.0" height="115.0" class="nostroke" style="fill:#f7fbff"/>
<rect x="10.0" y="155.0" width="255.0" height="130.0" class="nostroke" style="fill:#cfe6fb"/>
<line x1="10.0" y1="155.0" x2="265.0" y2="155.0" class=""/>
<line x1="137.5" y1="44.0" x2="137.5" y2="281.0" class="dash thin"/>
<text x="137.0" y="24.0" class="bn b tA" text-anchor="middle">হালকা → ঘন</text>
<line x1="43.8" y1="51.0" x2="137.5" y2="155.0" pathLength="1" class="draw sR thick s1"/>
<polygon points="98.7,111.9 88.7,107.5 95.3,101.5" class="nostroke s1" style="fill:#d92d20"/>
<path d="M110.7 125.3 A40 40 0 0 1 137.5 115.0" class="arc s2"/>
<text x="117.4" y="106.7" class="lbl s2" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan></text>
<line x1="137.5" y1="155.0" x2="209.8" y2="235.3" class="dash thin sG s3"/>
<line x1="137.5" y1="155.0" x2="191.9" y2="264.2" pathLength="1" class="draw sA thick s4"/>
<polygon points="169.7,219.5 161.2,212.6 169.2,208.6" class="nostroke s4" style="fill:#1b6ca8"/>
<path d="M137.5 203.0 A48 48 0 0 0 158.9 198.0" class="arc s5"/>
<text x="152.2" y="222.3" class="lbl s5" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan></text>
<text x="255.0" y="62.0" class="bn" text-anchor="end">হালকা মাধ্যম</text>
<text x="246.0" y="84.0" class="lbl" text-anchor="end">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan></text>
<text x="20.0" y="270.0" class="bn" text-anchor="start">ঘন মাধ্যম</text>
<text x="20.0" y="248.0" class="lbl" text-anchor="start">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan></text>
<text x="137.0" y="305.0" class="bn b tC s5" text-anchor="middle">লম্বের দিকে বাঁকে</text>
<rect x="295.0" y="40.0" width="255.0" height="115.0" class="nostroke" style="fill:#f7fbff"/>
<rect x="295.0" y="155.0" width="255.0" height="130.0" class="nostroke" style="fill:#cfe6fb"/>
<line x1="295.0" y1="155.0" x2="550.0" y2="155.0" class=""/>
<line x1="422.5" y1="44.0" x2="422.5" y2="281.0" class="dash thin"/>
<text x="422.0" y="24.0" class="bn b tB" text-anchor="middle">ঘন → হালকা</text>
<line x1="368.1" y1="264.2" x2="422.5" y2="155.0" pathLength="1" class="draw sR thick s6"/>
<polygon points="400.2,199.7 399.8,210.6 391.8,206.6" class="nostroke s6" style="fill:#d92d20"/>
<path d="M422.5 203.0 A48 48 0 0 1 401.1 198.0" class="arc s7"/>
<text x="407.8" y="222.3" class="lbl s7" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan></text>
<line x1="422.5" y1="155.0" x2="470.7" y2="58.3" class="dash thin sG s8"/>
<line x1="422.5" y1="155.0" x2="516.2" y2="51.0" pathLength="1" class="draw sA thick s9"/>
<polygon points="477.4,94.1 474.0,104.5 467.3,98.5" class="nostroke s9" style="fill:#1b6ca8"/>
<path d="M422.5 115.0 A40 40 0 0 1 449.3 125.3" class="arc s10"/>
<text x="437.0" y="98.0" class="lbl s10" text-anchor="middle">θ<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan></text>
<text x="305.0" y="62.0" class="bn" text-anchor="start">হালকা মাধ্যম</text>
<text x="305.0" y="84.0" class="lbl" text-anchor="start">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">1</tspan></text>
<text x="540.0" y="270.0" class="bn" text-anchor="end">ঘন মাধ্যম</text>
<text x="532.0" y="248.0" class="lbl" text-anchor="end">n<tspan dy="4" class="num" style="font-size:11px;font-style:normal">2</tspan></text>
<text x="422.0" y="305.0" class="bn b tB s10" text-anchor="middle">লম্ব থেকে দূরে সরে</text>
</svg>
:::

ডান পাশের ছবিতে আলো আসছে ঘন মাধ্যম থেকে, তাই সেখানে $\theta_2$ হলো আপতন কোণ আর $\theta_1$ প্রতিসরণ কোণ। চিহ্ন যেভাবেই দাও, নিয়ম একটাই: যে মাধ্যমের $n$, সেই মাধ্যমের $\theta$-র সাইনের সাথে গুণ হবে।

::: compare হালকা → ঘন বনাম ঘন → হালকা
| বৈশিষ্ট্য | হালকা থেকে ঘন | ঘন থেকে হালকা |
|---|---|---|
| উদাহরণ | বাতাস থেকে পানি | পানি থেকে বাতাস |
| প্রতিসরণাঙ্ক | বাড়ে | কমে |
| আলোর বেগ | কমে | বাড়ে |
| রশ্মি কোন দিকে যায় | লম্বের দিকে | লম্ব থেকে দূরে |
| কোণের তুলনা | প্রতিসরণ কোণ < আপতন কোণ | প্রতিসরণ কোণ > আপতন কোণ |
:::

::: tip মনে রাখার উপায়
**"ঘনে ঘনিষ্ঠ, হালকায় হটে"**: ঘন মাধ্যমে ঢুকলে রশ্মি লম্বের ঘনিষ্ঠ হয়, হালকা মাধ্যমে ঢুকলে লম্ব থেকে হটে যায়।
:::

### প্রতিসরণের সাথে প্রতিফলনও হয়

প্রতিসরণের ছবিতে সাধারণত শুধু আপতিত আর প্রতিসরিত রশ্মি আঁকা হয়। কিন্তু আলো এক মাধ্যম থেকে আরেক মাধ্যমে ঢোকার সময় **সব সময়ই** খানিকটা আলো প্রতিফলিতও হয়। কতটা প্রতিফলিত আর কতটা প্রতিসরিত হবে, তা নির্ভর করে দুটি বিষয়ের ওপর:

- মাধ্যম দুটি কী কী;
- আপতন কোণ কত। আপতন কোণ বাড়তে থাকলে প্রতিফলনও বাড়তে থাকে।

::: fig চিত্র: বাতাস থেকে পানিতে আপতন কোণ বাড়লে রশ্মি বেশি বাঁকে, প্রতিফলিত আলোও (কমলা রশ্মি) বাড়ে
<svg viewBox="0 0 560 250" width="520" class="anim">
<rect x="10.0" y="28.0" width="172.0" height="95.0" class="nostroke" style="fill:#f7fbff"/>
<rect x="10.0" y="123.0" width="172.0" height="100.0" class="nostroke" style="fill:#cfe6fb"/>
<line x1="10.0" y1="123.0" x2="182.0" y2="123.0" class=""/>
<line x1="96.0" y1="32.0" x2="96.0" y2="219.0" class="dash thin"/>
<text x="96.0" y="18.0" class="bn small b" text-anchor="middle">লম্ব বরাবর (0°)</text>
<line x1="96.0" y1="33.0" x2="96.0" y2="123.0" pathLength="1" class="draw sR thick s1"/>
<polygon points="96.0,87.5 91.5,77.5 100.5,77.5" class="nostroke s1" style="fill:#d92d20"/>
<line x1="96.0" y1="123.0" x2="96.0" y2="215.0" pathLength="1" class="draw sA thick s2"/>
<polygon points="96.0,178.6 91.5,168.6 100.5,168.6" class="nostroke s2" style="fill:#1b6ca8"/>
<text x="96.0" y="242.0" class="bn small s2" text-anchor="middle">বাঁকে না, সোজা যায়</text>
<rect x="194.0" y="28.0" width="172.0" height="95.0" class="nostroke" style="fill:#f7fbff"/>
<rect x="194.0" y="123.0" width="172.0" height="100.0" class="nostroke" style="fill:#cfe6fb"/>
<line x1="194.0" y1="123.0" x2="366.0" y2="123.0" class=""/>
<line x1="280.0" y1="32.0" x2="280.0" y2="219.0" class="dash thin"/>
<text x="280.0" y="18.0" class="bn small b" text-anchor="middle">মাঝারি কোণ (30°)</text>
<line x1="235.0" y1="45.1" x2="280.0" y2="123.0" pathLength="1" class="draw sR thick s3"/>
<polygon points="262.2,92.3 253.4,85.8 261.1,81.3" class="nostroke s3" style="fill:#d92d20"/>
<line x1="280.0" y1="123.0" x2="314.6" y2="208.3" pathLength="1" class="draw sA thick s4"/>
<polygon points="300.9,174.5 293.0,166.9 301.3,163.6" class="nostroke s4" style="fill:#1b6ca8"/>
<line x1="280.0" y1="123.0" x2="322.0" y2="50.3" pathLength="1" class="draw sB s4" style="stroke-width:0.9"/>
<polygon points="305.6,78.7 304.5,89.6 296.7,85.1" class="nostroke s4" style="fill:#c2410c"/>
<path d="M266.0 98.8 A28 28 0 0 1 280.0 95.0" class="arc s3"/>
<path d="M280.0 155.0 A32 32 0 0 0 292.0 152.7" class="arc s4"/>
<text x="238.0" y="89.0" class="num s3" text-anchor="middle">30°</text>
<text x="272.0" y="175.0" class="num s4" text-anchor="end">22°</text>
<text x="280.0" y="242.0" class="bn small s4" text-anchor="middle">অল্প বাঁকে</text>
<rect x="378.0" y="28.0" width="172.0" height="95.0" class="nostroke" style="fill:#f7fbff"/>
<rect x="378.0" y="123.0" width="172.0" height="100.0" class="nostroke" style="fill:#cfe6fb"/>
<line x1="378.0" y1="123.0" x2="550.0" y2="123.0" class=""/>
<line x1="464.0" y1="32.0" x2="464.0" y2="219.0" class="dash thin"/>
<text x="464.0" y="18.0" class="bn small b" text-anchor="middle">বড় কোণ (60°)</text>
<line x1="386.1" y1="78.0" x2="464.0" y2="123.0" pathLength="1" class="draw sR thick s5"/>
<polygon points="433.3,105.2 422.3,104.1 426.8,96.4" class="nostroke s5" style="fill:#d92d20"/>
<line x1="464.0" y1="123.0" x2="523.9" y2="192.8" pathLength="1" class="draw sA thick s6"/>
<polygon points="500.2,165.2 490.3,160.5 497.1,154.7" class="nostroke s6" style="fill:#1b6ca8"/>
<line x1="464.0" y1="123.0" x2="536.7" y2="81.0" pathLength="1" class="draw sB s6" style="stroke-width:1.7"/>
<polygon points="508.3,97.4 501.9,106.3 497.4,98.5" class="nostroke s6" style="fill:#c2410c"/>
<path d="M439.8 109.0 A28 28 0 0 1 464.0 95.0" class="arc s5"/>
<path d="M464.0 155.0 A32 32 0 0 0 484.8 147.3" class="arc s6"/>
<text x="440.0" y="81.0" class="num s5" text-anchor="middle">60°</text>
<text x="456.0" y="175.0" class="num s6" text-anchor="end">41°</text>
<text x="464.0" y="242.0" class="bn small s6" text-anchor="middle">বেশি বাঁকে</text>
<text x="16.0" y="44.0" class="bn small" text-anchor="start">বাতাস</text>
<text x="16.0" y="216.0" class="bn small" text-anchor="start">পানি</text>
</svg>
:::

লম্ব বরাবর পড়লেও সামান্য আলো একই পথে ফিরে আসে; আপতিত রশ্মির ওপর পড়ে যায় বলে প্রথম ছবিতে সেটি আলাদা করে আঁকা হয়নি।

### ভরের ঘনত্বের সাথে প্রতিসরণাঙ্কের সম্পর্ক

::: cards তিনটি কথা মনে রাখো
- **সরাসরি সম্পর্ক নেই**
  শুধু ভরের ঘনত্ব জেনে প্রতিসরণাঙ্ক বলে দেওয়া যায় না।
- **সাধারণ প্রবণতা**
  বেশি ঘনত্বের মাধ্যমের প্রতিসরণাঙ্ক সাধারণত বেশি হয়, তবে ব্যতিক্রম আছে।
- **বায়ুর বেলায়**
  কম ঘনত্বের বায়ুর চেয়ে বেশি ঘনত্বের বায়ুর প্রতিসরণাঙ্ক বেশি। মরীচিকা বুঝতে এটি লাগবে।
:::

একটি পরিচিত ব্যতিক্রম: রান্নার তেলের ঘনত্ব পানির চেয়ে কম বলে তা পানিতে ভাসে, অথচ তেলের প্রতিসরণাঙ্ক প্রায় $1.47$, যা পানির $1.33$ থেকে বেশি।

### নিজে করো: পানি ঢাললেই মুদ্রা হাজির

::: task নিজে করো (পাঠ্যবই পৃষ্ঠা ২৪৬): কাপে মুদ্রা
**যা লাগবে:** একটি অস্বচ্ছ কাপ, একটি মুদ্রা, পানি।

::: steps যা করবে
1. **মুদ্রা রাখো:** কাপের তলায় মুদ্রাটি রাখো।
2. **আড়াল করো:** কাপটি সামনে এমন জায়গায় রাখো, যেন কাপের কিনারার আড়ালে মুদ্রাটি আর দেখা না যায়।
3. **মাথা স্থির রাখো:** মাথা একটুও নাড়াবে না।
4. **পানি ঢালো:** আস্তে আস্তে কাপে পানি ঢালো। মুদ্রা যেন সরে না যায়।
:::

::: fig চিত্র ৯.০৩: পানি ঢাললে আলো বেঁকে চোখে আসে, মুদ্রাটি উপরে উঠে এসেছে বলে মনে হয়
<svg viewBox="0 0 600 262" width="520" class="anim">
<path d="M112 102 V194 Q112 202 120 202 H254 Q262 202 262 194 V102" class="thick"/>
<path d="M6.7 48.0 Q20.7 34.0 36.7 54.0 Q18.7 63.0 6.7 48.0 Z" class="fillW"/>
<circle cx="25.7" cy="51.0" r="6" class="fillBlue"/>
<circle cx="27.2" cy="51.8" r="2.6" class="dot"/>
<path d="M4.7 38.0 Q20.7 24.0 36.7 41.0" class="thick"/>
<text x="21.7" y="81.0" class="bn small" text-anchor="middle">চোখ</text>
<rect x="194.4" y="194.0" width="28.0" height="6.0" rx="2" class="fillGold sN thin"/>
<line x1="35.8" y1="58.0" x2="262.0" y2="188.6" pathLength="1" class="draw sG s1"/>
<text x="80.0" y="68.0" class="num big b tR s2" text-anchor="middle" style="font-size:26px">?</text>
<text x="187.0" y="228.0" class="bn small b" text-anchor="middle">খালি কাপ: মুদ্রা দেখা যায় না</text>
<text x="156.0" y="180.0" class="bn small" text-anchor="middle">মুদ্রা</text>
<line x1="172.0" y1="180.0" x2="194.4" y2="196.5" class="lead"/>
<text x="216.0" y="90.0" class="bn small s1" text-anchor="middle">সোজা দৃষ্টিরেখা</text>
<line x1="204.0" y1="94.0" x2="178.0" y2="138.1" class="lead s1"/>
<rect x="414.0" y="122.0" width="150.0" height="80.0" class="nostroke s3" style="fill:#cfe6fb"/>
<line x1="414.0" y1="122.0" x2="564.0" y2="122.0" class="sA s3"/>
<path d="M414 102 V194 Q414 202 422 202 H556 Q564 202 564 194 V102" class="thick"/>
<path d="M308.7 48.0 Q322.7 34.0 338.7 54.0 Q320.7 63.0 308.7 48.0 Z" class="fillW"/>
<circle cx="327.7" cy="51.0" r="6" class="fillBlue"/>
<circle cx="329.2" cy="51.8" r="2.6" class="dot"/>
<path d="M306.7 38.0 Q322.7 24.0 338.7 41.0" class="thick"/>
<text x="323.7" y="81.0" class="bn small" text-anchor="middle">চোখ</text>
<rect x="496.4" y="194.0" width="28.0" height="6.0" rx="2" class="fillGold sN thin"/>
<line x1="510.4" y1="194.0" x2="448.6" y2="122.0" pathLength="1" class="draw sR thick s4"/>
<polygon points="476.4,154.4 486.3,159.1 479.5,164.9" class="nostroke s4" style="fill:#d92d20"/>
<line x1="448.6" y1="122.0" x2="337.8" y2="58.0" pathLength="1" class="draw sR thick s5"/>
<polygon points="364.5,73.4 375.4,74.5 370.9,82.3" class="nostroke s5" style="fill:#d92d20"/>
<line x1="448.6" y1="122.0" x2="510.4" y2="157.7" class="dash sA s6"/>
<rect x="496.4" y="154.7" width="28.0" height="6.0" rx="2" class="dash fillY sN thin s6"/>
<line x1="448.6" y1="98.0" x2="448.6" y2="160.0" class="dash thin s4"/>
<text x="489.0" y="228.0" class="bn small b s5" text-anchor="middle">পানি ঢালার পর: মুদ্রা দেখা যায়</text>
<text x="526.0" y="88.0" class="bn small tA s6" text-anchor="middle">মুদ্রার আপাত অবস্থান</text>
<line x1="538.0" y1="93.0" x2="516.4" y2="154.7" class="lead s6"/>
<text x="452.0" y="192.0" class="bn small" text-anchor="middle">আসল মুদ্রা</text>
<line x1="480.0" y1="190.0" x2="496.4" y2="197.0" class="lead"/>
<text x="430.0" y="162.0" class="bn small tA s3" text-anchor="middle">পানি</text>
</svg>
:::

**যা দেখবে:** পানি ঢালার পর লুকানো মুদ্রাটি দেখা যায়, আর মনে হয় সেটি উপরে উঠে এসেছে।

**কারণ:** খালি কাপে মুদ্রা থেকে সোজা পথে চোখ পর্যন্ত আলো আসতে পারে না, কাপের দেয়াল আটকে দেয়। পানি থাকলে মুদ্রার আলো পানি (ঘন) থেকে বাতাসে (হালকা) বেরোনোর সময় লম্ব থেকে দূরে সরে, তাই কিনারা পেরিয়ে চোখে পৌঁছায়। চোখ ধরে নেয় আলো সোজা পথেই এসেছে। তাই বাঁকা রশ্মির দিক বরাবর পেছনে (ড্যাশ রেখা) মুদ্রাটিকে দেখে, আসল জায়গার চেয়ে উপরে।

**সিদ্ধান্ত:** প্রতিসরণের জন্য পানির নিচের জিনিসকে তার আসল গভীরতার চেয়ে কম গভীরে মনে হয়। পুকুর বা সুইমিংপুলকে তাই যতটা অগভীর দেখায়, আসলে তা তার চেয়ে গভীর।
:::
