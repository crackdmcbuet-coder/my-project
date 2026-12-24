::: q ৪
নিচের ফাংশনের বিপরীত ফাংশন লেখো এবং লেখচিত্র অঙ্কন করে ডোমেন ও রেঞ্জ নির্ণয় করো।

(ক) $y=1-2^x$  (খ) $y=\log_{10}x$  (গ) $y=x^2,\ x>0$
:::
::: sol
::: steps বিপরীত ফাংশন বের করার ধাপ
1. **ধরে নাও:** $y=f(x)$, তাহলে $x=f^{-1}(y)$।
2. **$x$ আলাদা করো:** সমীকরণ থেকে $x$ কে $y$ এর মাধ্যমে প্রকাশ করো।
3. **চলক বদলাও:** $y$ এর জায়গায় $x$ লিখে $f^{-1}(x)$ পাও।
:::

মনে রেখো, $f$ এর ডোমেন হলো $f^{-1}$ এর রেঞ্জ, আর $f$ এর রেঞ্জ হলো $f^{-1}$ এর ডোমেন। দুটির লেখ $y=x$ রেখার সাপেক্ষে পরস্পরের প্রতিবিম্ব।

**(ক)** $y=1-2^x$

**বিপরীত ফাংশন:** ধরি, $y=f(x)=1-2^x$, তাহলে $x=f^{-1}(y)$।
$$\begin{aligned}
y &= 1-2^x \\
\Rightarrow\ 2^x &= 1-y \\
\Rightarrow\ x &= \log_2(1-y) \qquad [\,a^x=N \Rightarrow x=\log_a N\,] \\
\Rightarrow\ f^{-1}(y) &= \log_2(1-y) \\
\therefore\ f^{-1}(x) &= \log_2(1-x),\quad x<1 \qquad [\text{চলক পরিবর্তন করে}]
\end{aligned}$$

**লেখচিত্র:**

| $x$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
|---|---|---|---|---|---|---|---|
| $2^x$ | $\dfrac18$ | $\dfrac14$ | $\dfrac12$ | $1$ | $2$ | $4$ | $8$ |
| $y=1-2^x$ | $\dfrac78$ | $\dfrac34$ | $\dfrac12$ | $0$ | $-1$ | $-3$ | $-7$ |

উভয় অক্ষে ক্ষুদ্রতম বর্গের $1$ বাহু $=1$ একক ধরে বিন্দুগুলো বসিয়ে মসৃণভাবে যোগ করি। লেখটি মূলবিন্দুগামী ও ডানে নিম্নগামী। $x\to-\infty$ হলে $2^x\to0$, তাই $y\to1$; লেখটি $y=1$ রেখার কাছে যায় কিন্তু ছোঁয় না।

::: fig চিত্র: $y=1-2^x$ (নীল), বিপরীত ফাংশন $y=\log_2(1-x)$ (কমলা, ভাঙা রেখা)
<svg viewBox="0 0 364 340" width="364" class="anim">
<path d="M26 314 V26 M50 314 V26 M74 314 V26 M98 314 V26 M122 314 V26 M146 314 V26 M170 314 V26 M194 314 V26 M218 314 V26 M242 314 V26 M266 314 V26 M290 314 V26 M314 314 V26 M338 314 V26 M26 314 H338 M26 290 H338 M26 266 H338 M26 242 H338 M26 218 H338 M26 194 H338 M26 170 H338 M26 146 H338 M26 122 H338 M26 98 H338 M26 74 H338 M26 50 H338 M26 26 H338" class="grid"/>
<line x1="16" y1="122" x2="348" y2="122" class="axis arrow2 s1"/>
<line x1="218" y1="324" x2="218" y2="16" class="axis arrow2 s1"/>
<text x="355" y="115" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="115" class="lbl s1" text-anchor="middle">X′</text>
<text x="231" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="233" y="334" class="lbl s1" text-anchor="middle">Y′</text>
<text x="26" y="136" class="num small s1" text-anchor="middle">−8</text>
<text x="50" y="136" class="num small s1" text-anchor="middle">−7</text>
<text x="74" y="136" class="num small s1" text-anchor="middle">−6</text>
<text x="98" y="136" class="num small s1" text-anchor="middle">−5</text>
<text x="122" y="136" class="num small s1" text-anchor="middle">−4</text>
<text x="146" y="136" class="num small s1" text-anchor="middle">−3</text>
<text x="170" y="136" class="num small s1" text-anchor="middle">−2</text>
<text x="190" y="136" class="num small s1" text-anchor="middle">−1</text>
<text x="266" y="136" class="num small s1" text-anchor="middle">2</text>
<text x="290" y="136" class="num small s1" text-anchor="middle">3</text>
<text x="314" y="136" class="num small s1" text-anchor="middle">4</text>
<text x="338" y="136" class="num small s1" text-anchor="middle">5</text>
<text x="213" y="318" class="num small s1" text-anchor="end">−8</text>
<text x="213" y="294" class="num small s1" text-anchor="end">−7</text>
<text x="213" y="270" class="num small s1" text-anchor="end">−6</text>
<text x="213" y="246" class="num small s1" text-anchor="end">−5</text>
<text x="213" y="222" class="num small s1" text-anchor="end">−4</text>
<text x="213" y="198" class="num small s1" text-anchor="end">−3</text>
<text x="213" y="174" class="num small s1" text-anchor="end">−2</text>
<text x="213" y="150" class="num small s1" text-anchor="end">−1</text>
<text x="213" y="78" class="num small s1" text-anchor="end">2</text>
<text x="213" y="54" class="num small s1" text-anchor="end">3</text>
<text x="213" y="30" class="num small s1" text-anchor="end">4</text>
<text x="203" y="131.5" class="lbl small s1" text-anchor="middle">O</text>
<line x1="26" y1="98" x2="338" y2="98" class="dash thin s1"/>
<text x="335.6" y="92" class="lbl small s1" text-anchor="end">y = <tspan class="num small" font-style="normal">1</tspan></text>
<circle cx="146" cy="101" r="3" class="dot s2"/>
<circle cx="170" cy="104" r="3" class="dot s3"/>
<circle cx="194" cy="110" r="3" class="dot s4"/>
<circle cx="218" cy="122" r="3" class="dot s5"/>
<circle cx="242" cy="146" r="3" class="dot s6"/>
<circle cx="266" cy="194" r="3" class="dot s7"/>
<circle cx="290" cy="290" r="3" class="dot s8"/>
<text x="251" y="153" class="num small s6" text-anchor="start">(1, −1)</text>
<text x="275" y="198" class="num small s7" text-anchor="start">(2, −3)</text>
<text x="299" y="294" class="num small s8" text-anchor="start">(3, −7)</text>
<path d="M26 98.1 C32.4 98.1 38.7 98.1 45.1 98.2 C51.5 98.2 57.9 98.2 64.2 98.3 C70.6 98.3 77 98.4 83.4 98.5 C89.7 98.6 96.1 98.7 102.5 98.9 C108.9 99 115.2 99.2 121.6 99.5 C128 99.8 134.4 100.1 140.7 100.6 C147.1 101.1 153.5 101.7 159.8 102.5 C166.2 103.3 172.6 104.3 179 105.8 C185.3 107.2 191.7 109 198.1 111.5 C204.5 114 210.8 117.1 217.2 121.5 C223.6 125.8 230 131.2 236.3 138.7 C242.7 146.2 249.1 155.8 255.4 168.8 C261.8 181.8 268.2 198.3 274.6 221 C280.9 243.6 287.3 272.3 293.7 311.6" pathLength="1" class="draw aux thick s9"/>
<line x1="26" y1="314" x2="314" y2="26" class="dash thin s10"/>
<text x="93.2" y="270.8" class="lbl small s10" text-anchor="start">y = x</text>
<path d="M241.9 314 C241.9 307.6 241.9 301.3 241.8 294.9 C241.8 288.5 241.8 282.1 241.7 275.8 C241.7 269.4 241.6 263 241.5 256.6 C241.4 250.3 241.3 243.9 241.1 237.5 C241 231.1 240.8 224.8 240.5 218.4 C240.2 212 239.9 205.6 239.4 199.3 C238.9 192.9 238.3 186.5 237.5 180.2 C236.7 173.8 235.7 167.4 234.2 161 C232.8 154.7 231 148.3 228.5 141.9 C226 135.5 222.9 129.2 218.5 122.8 C214.2 116.4 208.8 110 201.3 103.7 C193.8 97.3 184.2 90.9 171.2 84.6 C158.2 78.2 141.7 71.8 119 65.4 C96.4 59.1 67.7 52.7 28.4 46.3" class="dash hl s11"/>
<text x="30.8" y="90.8" class="lbl tA s9" text-anchor="start">y = <tspan class="num" font-style="normal">1</tspan> − <tspan class="num" font-style="normal">2</tspan><tspan dy="-6" font-size="12">x</tspan></text>
<text x="40.4" y="40.4" class="lbl tB s11" text-anchor="start">y = <tspan class="num" font-style="normal">log</tspan><tspan dy="4" font-size="11"><tspan class="num small" font-style="normal">2</tspan></tspan><tspan dy="-4">(<tspan class="num small" font-style="normal">1</tspan> − x)</tspan></text>
</svg>
:::

**ডোমেন:** $x$ এর সকল বাস্তব মানের জন্য $1-2^x$ বাস্তব। $\therefore D_f=\mathbb{R}=(-\infty,\infty)$

**রেঞ্জ:** $x=\log_2(1-y)$ বাস্তব হবে যদি ও কেবল যদি $1-y>0$, অর্থাৎ $y<1$ হয়। $\therefore R_f=(-\infty,1)$

**উত্তর:** $f^{-1}(x)=\log_2(1-x)$; ডোমেন $(-\infty,\infty)$, রেঞ্জ $(-\infty,1)$

**(খ)** $y=\log_{10}x$

**বিপরীত ফাংশন:** ধরি, $y=f(x)=\log_{10}x$, তাহলে $x=f^{-1}(y)$।
$$\begin{aligned}
y &= \log_{10}x \\
\Rightarrow\ x &= 10^y \qquad [\,\log_a N=x \Rightarrow N=a^x\,] \\
\Rightarrow\ f^{-1}(y) &= 10^y \\
\therefore\ f^{-1}(x) &= 10^x \qquad [\text{চলক পরিবর্তন করে}]
\end{aligned}$$

**লেখচিত্র:** (মানগুলো প্রায়, দুই দশমিক স্থান পর্যন্ত)

| $x$ | $0.1$ | $0.5$ | $1$ | $2$ | $5$ | $10$ |
|---|---|---|---|---|---|---|
| $y=\log_{10}x$ | $-1$ | $-0.30$ | $0$ | $0.30$ | $0.70$ | $1$ |

উভয় অক্ষে ক্ষুদ্রতম বর্গের $1$ বাহু $=1$ একক ধরে বিন্দুগুলো বসিয়ে যোগ করি। $\log_{10}1=0$, তাই লেখটি $(1,0)$ বিন্দুগামী। ভিত্তি $10>1$, তাই লেখটি ঊর্ধ্বগামী: $x\to\infty$ হলে $y\to\infty$ এবং $x\to0$ হলে $y\to-\infty$।

::: fig চিত্র: $y=\log_{10}x$ (নীল), বিপরীত ফাংশন $y=10^x$ (কমলা, ভাঙা রেখা)
<svg viewBox="0 0 364 364" width="364" class="anim">
<path d="M26 338 V26 M50 338 V26 M74 338 V26 M98 338 V26 M122 338 V26 M146 338 V26 M170 338 V26 M194 338 V26 M218 338 V26 M242 338 V26 M266 338 V26 M290 338 V26 M314 338 V26 M338 338 V26 M26 338 H338 M26 314 H338 M26 290 H338 M26 266 H338 M26 242 H338 M26 218 H338 M26 194 H338 M26 170 H338 M26 146 H338 M26 122 H338 M26 98 H338 M26 74 H338 M26 50 H338 M26 26 H338" class="grid"/>
<line x1="16" y1="290" x2="348" y2="290" class="axis arrow2 s1"/>
<line x1="74" y1="348" x2="74" y2="16" class="axis arrow2 s1"/>
<text x="355" y="283" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="283" class="lbl s1" text-anchor="middle">X′</text>
<text x="87" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="89" y="358" class="lbl s1" text-anchor="middle">Y′</text>
<text x="26" y="304" class="num small s1" text-anchor="middle">−2</text>
<text x="46" y="304" class="num small s1" text-anchor="middle">−1</text>
<text x="98" y="304" class="num small s1" text-anchor="middle">1</text>
<text x="122" y="304" class="num small s1" text-anchor="middle">2</text>
<text x="146" y="304" class="num small s1" text-anchor="middle">3</text>
<text x="170" y="304" class="num small s1" text-anchor="middle">4</text>
<text x="194" y="304" class="num small s1" text-anchor="middle">5</text>
<text x="218" y="304" class="num small s1" text-anchor="middle">6</text>
<text x="242" y="304" class="num small s1" text-anchor="middle">7</text>
<text x="266" y="304" class="num small s1" text-anchor="middle">8</text>
<text x="290" y="304" class="num small s1" text-anchor="middle">9</text>
<text x="314" y="304" class="num small s1" text-anchor="middle">10</text>
<text x="338" y="304" class="num small s1" text-anchor="middle">11</text>
<text x="69" y="342" class="num small s1" text-anchor="end">−2</text>
<text x="69" y="318" class="num small s1" text-anchor="end">−1</text>
<text x="69" y="246" class="num small s1" text-anchor="end">2</text>
<text x="69" y="222" class="num small s1" text-anchor="end">3</text>
<text x="69" y="198" class="num small s1" text-anchor="end">4</text>
<text x="69" y="174" class="num small s1" text-anchor="end">5</text>
<text x="69" y="150" class="num small s1" text-anchor="end">6</text>
<text x="69" y="126" class="num small s1" text-anchor="end">7</text>
<text x="69" y="102" class="num small s1" text-anchor="end">8</text>
<text x="69" y="78" class="num small s1" text-anchor="end">9</text>
<text x="69" y="54" class="num small s1" text-anchor="end">10</text>
<text x="69" y="30" class="num small s1" text-anchor="end">11</text>
<text x="59" y="299.5" class="lbl small s1" text-anchor="middle">O</text>
<circle cx="76.4" cy="314" r="3" class="dot s2"/>
<circle cx="86" cy="297.2" r="3" class="dot s3"/>
<circle cx="98" cy="290" r="3" class="dot s4"/>
<circle cx="122" cy="282.8" r="3" class="dot s5"/>
<circle cx="194" cy="273.2" r="3" class="dot s6"/>
<circle cx="314" cy="266" r="3" class="dot s7"/>
<text x="102" y="276" class="num small s4" text-anchor="start">(1, 0)</text>
<text x="314" y="256" class="num small s7" text-anchor="middle">(10, 1)</text>
<path d="M74.2 338 C74.3 336.3 74.3 334.5 74.4 332.8 C74.5 331 74.5 329.3 74.7 327.6 C74.8 325.8 74.9 324.1 75.1 322.4 C75.3 320.6 75.5 318.9 75.8 317.1 C76.1 315.4 76.4 313.7 76.9 311.9 C77.4 310.2 78 308.5 78.8 306.7 C79.6 305 80.6 303.2 82 301.5 C83.3 299.8 84.9 298 87.1 296.3 C89.3 294.6 92 292.8 95.6 291.1 C99.3 289.3 103.7 287.6 109.7 285.9 C115.6 284.1 123.1 282.4 132.9 280.6 C142.7 278.9 154.9 277.2 171.1 275.4 C187.3 273.7 207.4 272 234.1 270.2 C260.8 268.5 294 266.7 338 265" pathLength="1" class="draw aux thick s8"/>
<line x1="26" y1="338" x2="338" y2="26" class="dash thin s9"/>
<text x="266" y="76.4" class="lbl small s9" text-anchor="end">y = x</text>
<path d="M26 289.8 C27.7 289.7 29.5 289.7 31.2 289.6 C33 289.5 34.7 289.5 36.4 289.3 C38.2 289.2 39.9 289.1 41.6 288.9 C43.4 288.7 45.1 288.5 46.9 288.2 C48.6 287.9 50.3 287.6 52.1 287.1 C53.8 286.6 55.5 286 57.3 285.2 C59 284.4 60.8 283.4 62.5 282 C64.2 280.7 66 279.1 67.7 276.9 C69.4 274.7 71.2 272 72.9 268.4 C74.7 264.7 76.4 260.3 78.1 254.3 C79.9 248.4 81.6 240.9 83.4 231.1 C85.1 221.3 86.8 209.1 88.6 192.9 C90.3 176.7 92 156.6 93.8 129.9 C95.5 103.2 97.3 70 99 26" class="dash hl s10"/>
<text x="203.6" y="256.4" class="lbl tA s8" text-anchor="start">y = <tspan class="num" font-style="normal">log</tspan><tspan dy="4" font-size="11"><tspan class="num small" font-style="normal">10</tspan></tspan><tspan dy="-4"> x</tspan></text>
<text x="110" y="74" class="lbl tB s10" text-anchor="start">y = <tspan class="num" font-style="normal">10</tspan><tspan dy="-6" font-size="12">x</tspan></text>
</svg>
:::

**ডোমেন:** কেবল ধনাত্মক সংখ্যার লগারিদম সংজ্ঞায়িত, তাই $x>0$। $\therefore D_f=(0,\infty)$

**রেঞ্জ:** $y$ এর যেকোনো বাস্তব মানের জন্য $x=10^y$ একটি ধনাত্মক বাস্তব সংখ্যা, অর্থাৎ ডোমেনের সদস্য। $\therefore R_f=\mathbb{R}=(-\infty,\infty)$

**উত্তর:** $f^{-1}(x)=10^x$; ডোমেন $(0,\infty)$, রেঞ্জ $(-\infty,\infty)$

**(গ)** $y=x^2,\ x>0$

**বিপরীত ফাংশন:** ধরি, $y=f(x)=x^2$, যেখানে $x>0$; তাহলে $x=f^{-1}(y)$।
$$\begin{aligned}
y &= x^2 \\
\Rightarrow\ x &= \sqrt{y} \qquad [\,\because x>0,\ \text{তাই } -\sqrt y \text{ গ্রহণযোগ্য নয়}\,] \\
\Rightarrow\ f^{-1}(y) &= \sqrt y \\
\therefore\ f^{-1}(x) &= \sqrt{x},\quad x>0 \qquad [\text{চলক পরিবর্তন করে}]
\end{aligned}$$

::: warn
$x>0$ শর্তটি না থাকলে $2$ ও $-2$ দুটি থেকেই $y=4$ আসত। তখন ফাংশনটি এক-এক হতো না এবং বিপরীত ফাংশনও থাকত না।
:::

**লেখচিত্র:**

| $x$ | $0.5$ | $1$ | $1.5$ | $2$ | $3$ |
|---|---|---|---|---|---|
| $y=x^2$ | $0.25$ | $1$ | $2.25$ | $4$ | $9$ |

উভয় অক্ষে ক্ষুদ্রতম বর্গের $1$ বাহু $=1$ একক ধরে বিন্দুগুলো বসিয়ে যোগ করি। $x>0$ বলে লেখটি শুধু প্রথম চতুর্ভাগে থাকে। $x=0$ ডোমেনে নেই, তাই $(0,0)$ বিন্দুটি লেখের অন্তর্ভুক্ত নয়; ছবিতে সেখানে ফাঁকা বৃত্ত দেওয়া হয়েছে।

::: fig চিত্র: $y=x^2,\ x>0$ (নীল), বিপরীত ফাংশন $y=\sqrt{x}$ (কমলা, ভাঙা রেখা)
<svg viewBox="0 0 316 316" width="316" class="anim">
<path d="M26 290 V26 M50 290 V26 M74 290 V26 M98 290 V26 M122 290 V26 M146 290 V26 M170 290 V26 M194 290 V26 M218 290 V26 M242 290 V26 M266 290 V26 M290 290 V26 M26 290 H290 M26 266 H290 M26 242 H290 M26 218 H290 M26 194 H290 M26 170 H290 M26 146 H290 M26 122 H290 M26 98 H290 M26 74 H290 M26 50 H290 M26 26 H290" class="grid"/>
<line x1="16" y1="266" x2="300" y2="266" class="axis arrow2 s1"/>
<line x1="50" y1="300" x2="50" y2="16" class="axis arrow2 s1"/>
<text x="307" y="259" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="259" class="lbl s1" text-anchor="middle">X′</text>
<text x="63" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="65" y="310" class="lbl s1" text-anchor="middle">Y′</text>
<text x="22" y="280" class="num small s1" text-anchor="middle">−1</text>
<text x="74" y="280" class="num small s1" text-anchor="middle">1</text>
<text x="98" y="280" class="num small s1" text-anchor="middle">2</text>
<text x="122" y="280" class="num small s1" text-anchor="middle">3</text>
<text x="146" y="280" class="num small s1" text-anchor="middle">4</text>
<text x="170" y="280" class="num small s1" text-anchor="middle">5</text>
<text x="194" y="280" class="num small s1" text-anchor="middle">6</text>
<text x="218" y="280" class="num small s1" text-anchor="middle">7</text>
<text x="242" y="280" class="num small s1" text-anchor="middle">8</text>
<text x="266" y="280" class="num small s1" text-anchor="middle">9</text>
<text x="290" y="280" class="num small s1" text-anchor="middle">10</text>
<text x="45" y="294" class="num small s1" text-anchor="end">−1</text>
<text x="45" y="246" class="num small s1" text-anchor="end">1</text>
<text x="45" y="222" class="num small s1" text-anchor="end">2</text>
<text x="45" y="198" class="num small s1" text-anchor="end">3</text>
<text x="45" y="174" class="num small s1" text-anchor="end">4</text>
<text x="45" y="150" class="num small s1" text-anchor="end">5</text>
<text x="45" y="126" class="num small s1" text-anchor="end">6</text>
<text x="45" y="102" class="num small s1" text-anchor="end">7</text>
<text x="45" y="78" class="num small s1" text-anchor="end">8</text>
<text x="45" y="54" class="num small s1" text-anchor="end">9</text>
<text x="45" y="30" class="num small s1" text-anchor="end">10</text>
<text x="41" y="280" class="lbl small s1" text-anchor="middle">O</text>
<circle cx="62" cy="260" r="3" class="dot s2"/>
<circle cx="74" cy="242" r="3" class="dot s3"/>
<circle cx="86" cy="212" r="3" class="dot s4"/>
<circle cx="98" cy="170" r="3" class="dot s5"/>
<circle cx="122" cy="50" r="3" class="dot s6"/>
<text x="89" y="174" class="num small s5" text-anchor="end">(2, 4)</text>
<text x="131" y="54" class="num small s6" text-anchor="start">(3, 9)</text>
<path d="M50 266 C51.8 266 53.6 265.6 55.4 264.8 C57.2 264 59 262.8 60.8 261.1 C62.6 259.5 64.4 257.5 66.2 255.1 C68 252.6 69.8 249.8 71.6 246.6 C73.4 243.3 75.2 239.7 77 235.7 C78.8 231.6 80.6 227.2 82.4 222.3 C84.2 217.5 86 212.2 87.8 206.6 C89.6 200.9 91.4 194.8 93.2 188.4 C95 181.9 96.8 175 98.6 167.8 C100.4 160.5 102.1 152.8 103.9 144.7 C105.7 136.7 107.5 128.2 109.3 119.3 C111.1 110.4 112.9 101.1 114.7 91.4 C116.5 81.7 118.3 71.6 120.1 61.1 C121.9 50.6 123.7 39.7 125.5 28.4" pathLength="1" class="draw aux thick s7"/>
<line x1="50" y1="266" x2="290" y2="26" class="dash thin s8"/>
<text x="242" y="52.4" class="lbl small s8" text-anchor="end">y = x</text>
<path d="M50 266 C50 264.2 50.4 262.4 51.2 260.6 C52 258.8 53.2 257 54.9 255.2 C56.5 253.4 58.5 251.6 60.9 249.8 C63.4 248 66.2 246.2 69.4 244.4 C72.7 242.6 76.3 240.8 80.3 239 C84.4 237.2 88.8 235.4 93.7 233.6 C98.5 231.8 103.8 230 109.4 228.2 C115.1 226.4 121.2 224.6 127.6 222.8 C134.1 221 141 219.2 148.2 217.4 C155.5 215.6 163.2 213.9 171.3 212.1 C179.3 210.3 187.8 208.5 196.7 206.7 C205.6 204.9 214.9 203.1 224.6 201.3 C234.3 199.5 244.4 197.7 254.9 195.9 C265.4 194.1 276.3 192.3 287.6 190.5" class="dash hl s9"/>
<circle cx="50" cy="266" r="3.5" class="fillW s7"/>
<text x="126.8" y="98" class="lbl tA s7" text-anchor="start">y = x<tspan dy="-6" font-size="12"><tspan class="num small" font-style="normal">2</tspan></tspan></text>
<text x="198.8" y="222.8" class="lbl tB s9" text-anchor="start">y = √x</text>
</svg>
:::

**ডোমেন:** শর্তে $x>0$ দেওয়া আছে। $\therefore D_f=(0,\infty)$

**রেঞ্জ:** $x>0$ হলে $y=x^2>0$। আবার যেকোনো $y>0$ এর জন্য $x=\sqrt y>0$ পাওয়া যায়। $\therefore R_f=(0,\infty)$

**উত্তর:** $f^{-1}(x)=\sqrt x,\ x>0$; ডোমেন $(0,\infty)$, রেঞ্জ $(0,\infty)$
:::

::: q ৫
$f(x)=\ln\dfrac{1-x}{1+x}$ ফাংশনটির ডোমেন এবং রেঞ্জ নির্ণয় করো।
:::
::: sol
**ডোমেন:** কেবল ধনাত্মক সংখ্যার লগারিদম সংজ্ঞায়িত। তাই $f(x)\in\mathbb{R}$ হবে যদি $\dfrac{1-x}{1+x}>0$ হয়।

ভগ্নাংশটি ধনাত্মক হবে যদি লব ও হরের চিহ্ন একই হয়, অর্থাৎ

$(i)$ $1-x>0$ এবং $1+x>0$ হয়, অথবা $(ii)$ $1-x<0$ এবং $1+x<0$ হয়।

$(i)$ থেকে: $x<1$ এবং $x>-1$
$$\therefore\ \text{ডোমেন} = (-\infty,1)\cap(-1,\infty) = (-1,1)$$

$(ii)$ থেকে: $x>1$ এবং $x<-1$; একই সংখ্যা $1$ এর বড় আবার $-1$ এর ছোট হতে পারে না।
$$\therefore\ \text{ডোমেন} = (1,\infty)\cap(-\infty,-1) = \varnothing$$

সুতরাং $D_f=(-1,1)\cup\varnothing=(-1,1)$

**রেঞ্জ:** ধরি, $y=f(x)=\ln\dfrac{1-x}{1+x}$
$$\begin{aligned}
\Rightarrow\ e^y &= \frac{1-x}{1+x} \\
\Rightarrow\ e^y+xe^y &= 1-x \\
\Rightarrow\ x+xe^y &= 1-e^y \\
\Rightarrow\ x(1+e^y) &= 1-e^y \\
\Rightarrow\ x &= \frac{1-e^y}{1+e^y}
\end{aligned}$$

$e^y>0$ বলে হর $1+e^y$ কখনো শূন্য নয়; তাই $y$ এর সকল বাস্তব মানের জন্য $x$ বাস্তব। এই $x$ ডোমেনের ভেতরেও থাকে, কারণ
$$1+x=\frac{2}{1+e^y}>0 \quad\text{এবং}\quad 1-x=\frac{2e^y}{1+e^y}>0 \quad\Rightarrow\quad -1<x<1$$

$\therefore R_f=\mathbb{R}$

নিচের ছবিতে $y$-অক্ষের তুলনায় $x$-অক্ষের একক বড় নেওয়া হয়েছে, যাতে $-1$ ও $1$ এর মাঝের অংশ স্পষ্ট দেখা যায়।

::: fig চিত্র: $f(x)=\ln\dfrac{1-x}{1+x}$ — লেখটি $x=-1$ ও $x=1$ রেখা দুটির মাঝখানে থাকে
<svg viewBox="0 0 352 276" width="352" class="anim">
<path d="M76 250 V26 M176 250 V26 M276 250 V26 M26 250 H326 M26 222 H326 M26 194 H326 M26 166 H326 M26 138 H326 M26 110 H326 M26 82 H326 M26 54 H326 M26 26 H326" class="grid"/>
<line x1="16" y1="138" x2="336" y2="138" class="axis arrow2 s1"/>
<line x1="176" y1="260" x2="176" y2="16" class="axis arrow2 s1"/>
<text x="343" y="131" class="lbl s1" text-anchor="middle">X</text>
<text x="11" y="131" class="lbl s1" text-anchor="middle">X′</text>
<text x="189" y="16" class="lbl s1" text-anchor="middle">Y</text>
<text x="191" y="270" class="lbl s1" text-anchor="middle">Y′</text>
<text x="171" y="254" class="num small s1" text-anchor="end">−4</text>
<text x="171" y="226" class="num small s1" text-anchor="end">−3</text>
<text x="171" y="198" class="num small s1" text-anchor="end">−2</text>
<text x="171" y="170" class="num small s1" text-anchor="end">−1</text>
<text x="171" y="114" class="num small s1" text-anchor="end">1</text>
<text x="171" y="86" class="num small s1" text-anchor="end">2</text>
<text x="171" y="58" class="num small s1" text-anchor="end">3</text>
<text x="171" y="30" class="num small s1" text-anchor="end">4</text>
<text x="167" y="152" class="lbl small s1" text-anchor="middle">O</text>
<line x1="126" y1="250" x2="126" y2="26" class="grid"/>
<text x="126" y="153" class="num small s1" text-anchor="middle">−0.5</text>
<line x1="226" y1="250" x2="226" y2="26" class="grid"/>
<text x="226" y="131" class="num small s1" text-anchor="middle">0.5</text>
<line x1="76" y1="250" x2="76" y2="26" class="dash hl s1"/>
<line x1="276" y1="250" x2="276" y2="26" class="dash hl s1"/>
<text x="70" y="153" class="num small s1" text-anchor="end">−1</text>
<text x="282" y="153" class="num small s1" text-anchor="start">1</text>
<circle cx="86" cy="55.6" r="3" class="dot s2"/>
<circle cx="126" cy="107.2" r="3" class="dot s3"/>
<circle cx="176" cy="138" r="3" class="dot s4"/>
<circle cx="226" cy="168.8" r="3" class="dot s5"/>
<circle cx="266" cy="220.4" r="3" class="dot s6"/>
<path d="M80 28.8 C82.6 48 85.3 54.2 88 60.9 C90.6 67.5 93.3 72.3 96 76.4 C98.6 80.6 101.3 84 104 87.1 C106.6 90.2 109.3 93 112 95.5 C114.6 98.1 117.3 100.4 120 102.5 C122.6 104.7 125.3 106.8 128 108.7 C130.7 110.6 133.3 112.5 136 114.3 C138.7 116 141.3 117.8 144 119.4 C146.7 121.1 149.3 122.7 152 124.3 C154.7 125.9 157.3 127.4 160 129 C162.7 130.5 165.3 132 168 133.5 C170.7 135 173.3 136.5 176 138 C178.7 139.5 181.3 141 184 142.5 C186.7 144 189.3 145.5 192 147 C194.7 148.6 197.3 150.1 200 151.7 C202.7 153.3 205.3 154.9 208 156.6 C210.7 158.2 213.3 160 216 161.7 C218.7 163.5 221.3 165.4 224 167.3 C226.7 169.2 229.4 171.3 232 173.5 C234.7 175.6 237.4 177.9 240 180.5 C242.7 183 245.4 185.8 248 188.9 C250.7 192 253.4 195.4 256 199.6 C258.7 203.7 261.4 208.5 264 215.1 C266.7 221.8 269.4 228 272 247.2" pathLength="1" class="draw aux thick s7"/>
<text x="70" y="54" class="lbl small tB s1" text-anchor="end">x = −<tspan class="num small" font-style="normal">1</tspan></text>
<text x="282" y="54" class="lbl small tB s1" text-anchor="start">x = <tspan class="num small" font-style="normal">1</tspan></text>
<text x="188" y="98.8" class="lbl tA s7" text-anchor="start">y = f(x)</text>
</svg>
:::

**যাচাই:** $x=0$ হলে $f(0)=\ln1=0$। $x=0.9$ হলে $f(x)=\ln\dfrac{0.1}{1.9}\approx-2.94$ এবং $x=-0.9$ হলে $f(x)=\ln19\approx2.94$। $x$ যত $1$ এর কাছে যায় $y$ তত $-\infty$ এর দিকে, আর $x$ যত $-1$ এর কাছে যায় $y$ তত $\infty$ এর দিকে যায়; ছবির সাথে মিলে গেল।

**উত্তর:** ডোমেন $D_f=(-1,1)$, রেঞ্জ $R_f=\mathbb{R}$
:::
