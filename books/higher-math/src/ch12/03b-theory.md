### ভেক্টরের সাংখ্যগুণিতক সংক্রান্ত বণ্টন সূত্র

::: concept বন্ধনী খোলা যায়, সংখ্যার মতোই
পূর্ব দিকে $3$ কদম গিয়ে আবার পূর্ব দিকে $2$ কদম গেলে মোট $5$ কদম: $3\underline{u}+2\underline{u}=5\underline{u}$। আবার $3$ কদম এগিয়ে $2$ কদম পিছিয়ে এলে থাকে $1$ কদম: $3\underline{u}+(-2)\underline{u}=1\underline{u}$। এটাই প্রথম সূত্র। দ্বিতীয় সূত্র বলে, একটি ত্রিভুজের সব বাহু একই গুণে বড় করলে ত্রিভুজের আকৃতি বদলায় না, তাই যোগফলও একই গুণে বড় হয়।
:::

::: formula বণ্টন সূত্র
$m,n$ দুটি স্কেলার এবং $\underline{u},\underline{v}$ দুটি ভেক্টর হলে

১. $(m+n)\underline{u}=m\underline{u}+n\underline{u}$

২. $m(\underline{u}+\underline{v})=m\underline{u}+m\underline{v}$
:::

### সূত্র ১: $(m+n)\underline{u}=m\underline{u}+n\underline{u}$

::: fig চিত্র: $m,n$ দুটিই ধনাত্মক হলে $\overrightarrow{AC}=\overrightarrow{AB}+\overrightarrow{BC}$
<svg viewBox="0 0 330 160" width="330" class="anim">
<line x1="40" y1="28" x2="90" y2="28" class="arrow thick"/>
<text x="65" y="20" class="lbl" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<text x="130" y="33" class="bn small" text-anchor="start">(এখানে m = 3, n = 2)</text>
<line x1="40" y1="85" x2="190" y2="85" class="arrow thick sA s1"/>
<line x1="190" y1="85" x2="290" y2="85" class="arrow thick sB s2"/>
<circle cx="40" cy="85" r="3" class="dot "/>
<circle cx="190" cy="85" r="3" class="dot s1"/>
<circle cx="290" cy="85" r="3" class="dot s2"/>
<line x1="90" y1="81" x2="90" y2="89" class="s1"/>
<line x1="140" y1="81" x2="140" y2="89" class="s1"/>
<line x1="240" y1="81" x2="240" y2="89" class="s2"/>
<text x="40" y="106" class="lbl" text-anchor="middle">A</text>
<text x="190" y="106" class="lbl s1" text-anchor="middle">B</text>
<text x="290" y="106" class="lbl s2" text-anchor="middle">C</text>
<text x="115" y="76" class="lbl tA s1" text-anchor="middle">m<tspan text-decoration="underline">u</tspan></text>
<text x="240" y="76" class="lbl tB s2" text-anchor="middle">n<tspan text-decoration="underline">u</tspan></text>
<line x1="40" y1="130" x2="290" y2="130" class="arrow thick sC s3"/>
<text x="165" y="150" class="lbl tC s3" text-anchor="middle"><tspan class="num" font-style="normal">(</tspan>m<tspan class="num" font-style="normal"> + </tspan>n<tspan class="num" font-style="normal">)</tspan><tspan text-decoration="underline">u</tspan></text>
</svg>
:::

**প্রমাণ:** $\underline{u}=\underline{0}$ হলে দুই পক্ষই $\underline{0}$। তাই $\underline{u}\neq\underline{0}$ ধরি। $m$ ও $n$ এর চিহ্ন অনুসারে চারটি ক্ষেত্র আছে।

::: tree $m$ ও $n$ এর সব ক্ষেত্র
- **$m,n$ এর চিহ্ন**
  - **ক্ষেত্র ১** — অন্তত একটি শূন্য
  - **ক্ষেত্র ২** — দুটিই ধনাত্মক
  - **ক্ষেত্র ৩** — দুটিই ঋণাত্মক
  - **ক্ষেত্র ৪** — একটি ধনাত্মক, অন্যটি ঋণাত্মক
:::

**ক্ষেত্র ১ (অন্তত একটি শূন্য):** $n=0$ হলে বামপক্ষ $(m+0)\underline{u}=m\underline{u}$ এবং ডানপক্ষ $m\underline{u}+0\underline{u}=m\underline{u}+\underline{0}=m\underline{u}$। দুই পক্ষ সমান। $m=0$ হলেও একইভাবে মেলে।

**ক্ষেত্র ২ ($m>0,\ n>0$):**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\overrightarrow{AB}=m\underline{u}$ আঁকি। $\therefore \lvert \overrightarrow{AB}\rvert=m\lvert \underline{u}\rvert$ | $m>0$ |
| ২. $AB$ কে $C$ পর্যন্ত বাড়াই যেন $\lvert \overrightarrow{BC}\rvert=n\lvert \underline{u}\rvert$ হয়। $\therefore \overrightarrow{BC}=n\underline{u}$ | একই ধারক, একই দিক, $n>0$ |
| ৩. $\lvert \overrightarrow{AC}\rvert=\lvert \overrightarrow{AB}\rvert+\lvert \overrightarrow{BC}\rvert=(m+n)\lvert \underline{u}\rvert$ | $B$, $A$ ও $C$ এর মাঝে অবস্থিত |
| ৪. $\therefore \overrightarrow{AC}=(m+n)\underline{u}$ | $\overrightarrow{AC}$ ও $\underline{u}$ এর দিক একই এবং $m+n>0$ |
| ৫. কিন্তু $\overrightarrow{AC}=\overrightarrow{AB}+\overrightarrow{BC}=m\underline{u}+n\underline{u}$ | ভেক্টর যোগের ত্রিভুজবিধি |
| ৬. $\therefore (m+n)\underline{u}=m\underline{u}+n\underline{u}$ | ধাপ ৪ ও ৫ |

**ক্ষেত্র ৩ ($m<0,\ n<0$):**

- $m\underline{u}$ ও $n\underline{u}$ দুটিই $\underline{u}$ এর বিপরীতমুখী, তাই যোগফল $m\underline{u}+n\underline{u}$ এর দিকও $\underline{u}$ এর বিপরীত এবং দৈর্ঘ্য $\lvert m\rvert\,\lvert \underline{u}\rvert+\lvert n\rvert\,\lvert \underline{u}\rvert=(\lvert m\rvert+\lvert n\rvert)\lvert \underline{u}\rvert$।
- $m+n<0$, তাই $(m+n)\underline{u}$ এর দিক $\underline{u}$ এর বিপরীত এবং দৈর্ঘ্য $\lvert m+n\rvert\,\lvert \underline{u}\rvert$।
- $m,n$ দুটিই ঋণাত্মক হলে $\lvert m\rvert+\lvert n\rvert=\lvert m+n\rvert$। দৈর্ঘ্য ও দিক দুটোই মিলল, তাই $(m+n)\underline{u}=m\underline{u}+n\underline{u}$।

**ক্ষেত্র ৪ (বিপরীত চিহ্ন):** ধরি $m>0$ এবং $n<0$। (উল্টোটি হলে $m$ ও $n$ এর নাম অদলবদল করলেই চলবে, কারণ যোগের ক্রম বদলানো যায়।) $\overrightarrow{AB}=m\underline{u}$ গিয়ে $B$ থেকে উল্টো দিকে $\overrightarrow{BC}=n\underline{u}$ ফিরে আসি। তখন $\overrightarrow{AC}=m\underline{u}+n\underline{u}$।

::: fig চিত্র: $m$ ও $n$ বিপরীত চিহ্নের হলে সামনে গিয়ে পিছনে ফেরা (বোঝার জন্য তীরগুলো নিচে নিচে আঁকা)
<svg viewBox="0 0 420 275" width="420" class="anim">
<text x="10" y="25" class="bn b" text-anchor="start">m = 5, n = −2: |m| &gt; |n|</text>
<line x1="170" y1="55" x2="370" y2="55" class="arrow thick sA s1"/>
<circle cx="170" cy="55" r="3" class="dot "/>
<circle cx="370" cy="55" r="3" class="dot s1"/>
<text x="170" y="45" class="lbl" text-anchor="middle">A</text>
<text x="382" y="59" class="lbl s1" text-anchor="start">B</text>
<text x="270" y="46" class="lbl tA s1" text-anchor="middle">m<tspan text-decoration="underline">u</tspan></text>
<line x1="370" y1="81" x2="290" y2="81" class="arrow thick sB s2"/>
<line x1="370" y1="59" x2="370" y2="81" class="dash lead s2"/>
<text x="330" y="73" class="lbl tB s2" text-anchor="middle">n<tspan text-decoration="underline">u</tspan></text>
<line x1="290" y1="81" x2="290" y2="111" class="dash lead s3"/>
<line x1="170" y1="59" x2="170" y2="111" class="dash lead s3"/>
<line x1="170" y1="111" x2="290" y2="111" class="arrow thick sC s3"/>
<text x="230" y="130" class="lbl tC s3" text-anchor="middle"><tspan class="num" font-style="normal">(</tspan>m<tspan class="num" font-style="normal"> + </tspan>n<tspan class="num" font-style="normal">)</tspan><tspan text-decoration="underline">u</tspan></text>
<text x="302" y="116" class="lbl s3" text-anchor="middle">C</text>
<text x="10" y="160" class="bn b" text-anchor="start">m = 2, n = −5: |m| &lt; |n|</text>
<line x1="170" y1="190" x2="250" y2="190" class="arrow thick sA s4"/>
<circle cx="170" cy="190" r="3" class="dot "/>
<circle cx="250" cy="190" r="3" class="dot s4"/>
<text x="170" y="180" class="lbl" text-anchor="middle">A</text>
<text x="262" y="194" class="lbl s4" text-anchor="start">B</text>
<text x="210" y="181" class="lbl tA s4" text-anchor="middle">m<tspan text-decoration="underline">u</tspan></text>
<line x1="250" y1="216" x2="50" y2="216" class="arrow thick sB s5"/>
<line x1="250" y1="194" x2="250" y2="216" class="dash lead s5"/>
<text x="150" y="208" class="lbl tB s5" text-anchor="middle">n<tspan text-decoration="underline">u</tspan></text>
<line x1="50" y1="216" x2="50" y2="246" class="dash lead s6"/>
<line x1="170" y1="194" x2="170" y2="246" class="dash lead s6"/>
<line x1="170" y1="246" x2="50" y2="246" class="arrow thick sC s6"/>
<text x="110" y="265" class="lbl tC s6" text-anchor="middle"><tspan class="num" font-style="normal">(</tspan>m<tspan class="num" font-style="normal"> + </tspan>n<tspan class="num" font-style="normal">)</tspan><tspan text-decoration="underline">u</tspan></text>
<text x="38" y="251" class="lbl s6" text-anchor="middle">C</text>
</svg>
:::

| তুলনা | $m\underline{u}+n\underline{u}=\overrightarrow{AC}$ | $(m+n)\underline{u}$ |
|---|:---|:---|
| ${\lvert m\rvert>\lvert n\rvert}$ | $C$, $A$ এর সামনে: দিক $\underline{u}$ এর দিক,<br>দৈর্ঘ্য $(\lvert m\rvert-\lvert n\rvert)\lvert \underline{u}\rvert$ | $m+n>0$: দিক $\underline{u}$ এর দিক,<br>দৈর্ঘ্য $(\lvert m\rvert-\lvert n\rvert)\lvert \underline{u}\rvert$ |
| ${\lvert m\rvert<\lvert n\rvert}$ | $C$, $A$ এর পিছনে: দিক $\underline{u}$ এর বিপরীত,<br>দৈর্ঘ্য $(\lvert n\rvert-\lvert m\rvert)\lvert \underline{u}\rvert$ | $m+n<0$: দিক $\underline{u}$ এর বিপরীত,<br>দৈর্ঘ্য $(\lvert n\rvert-\lvert m\rvert)\lvert \underline{u}\rvert$ |
| ${\lvert m\rvert=\lvert n\rvert}$ | $C$ ও $A$ একই বিন্দু, যোগফল $\underline{0}$ | $m+n=0$: $0\underline{u}=\underline{0}$ |

তিন অবস্থাতেই দৈর্ঘ্য ও দিক মিলে যায়। সুতরাং সব $m,n$ এর জন্য $(m+n)\underline{u}=m\underline{u}+n\underline{u}$। **(প্রমাণিত)**

::: warn
বিপরীত চিহ্নের ক্ষেত্রে $\lvert m+n\rvert=\lvert m\rvert+\lvert n\rvert$ **নয়**। যেমন $m=5,\ n=-2$ হলে $\lvert m+n\rvert=3$, কিন্তু $\lvert m\rvert+\lvert n\rvert=7$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৮০)
$m$ ও $n$ এর বিভিন্ন প্রকার সাংখ্যিক মান নিয়ে $\underline{u}$ ভেক্টরের জন্য $(m+n)\underline{u}=m\underline{u}+n\underline{u}$ সূত্রটি যাচাই করো।

::: sol
ধরি, $\underline{u}$ এর দৈর্ঘ্য $2$ সেমি ও দিক ডানদিকে। একই রেখা বরাবর চলছি বলে ডানদিকে সরণকে $(+)$ ও বামদিকে সরণকে $(-)$ চিহ্ন দিয়ে সেমিতে লিখি। তাহলে $k\underline{u}$ মানে $2k$ সেমি সরণ।

| $m$ | $n$ | $m\underline{u}$ | $n\underline{u}$ | $m\underline{u}+n\underline{u}$ | $m+n$ | $(m+n)\underline{u}$ |
|---|---|---|---|---|---|---|
| $2$ | $3$ | $+4$ | $+6$ | $4+6=+10$ | $5$ | $+10$ |
| $5$ | $-2$ | $+10$ | $-4$ | $10-4=+6$ | $3$ | $+6$ |
| $2$ | $-5$ | $+4$ | $-10$ | $4-10=-6$ | $-3$ | $-6$ |
| $-1$ | $-3$ | $-2$ | $-6$ | $-2-6=-8$ | $-4$ | $-8$ |
| $\dfrac12$ | $\dfrac32$ | $+1$ | $+3$ | $1+3=+4$ | $2$ | $+4$ |
| $3$ | $-3$ | $+6$ | $-6$ | $6-6=0$ | $0$ | $0$ |
| $4$ | $0$ | $+8$ | $0$ | $8+0=+8$ | $4$ | $+8$ |

পঞ্চম ও সপ্তম কলাম সব সারিতে সমান। যেমন তৃতীয় সারিতে দুই পক্ষই বামদিকে $6$ সেমি। ষষ্ঠ সারিতে দুই পক্ষই শূন্য ভেক্টর $\underline{0}$।

::: fig চিত্র: দুটি সারির যাচাই; নিচের রেখায় সরণ সেমিতে
<svg viewBox="0 0 375 268" width="375" class="anim">
<text x="10" y="18" class="bn b" text-anchor="start">m = 2, n = 3</text>
<line x1="140" y1="46" x2="224" y2="46" class="arrow thick sA s1"/>
<text x="182" y="38" class="lbl tA s1" text-anchor="middle"><tspan class="num" font-style="normal">2</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="224" y1="46" x2="350" y2="46" class="arrow thick sB s2"/>
<text x="287" y="38" class="lbl tB s2" text-anchor="middle"><tspan class="num" font-style="normal">3</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="140" y1="78" x2="350" y2="78" class="arrow thick sC s3"/>
<text x="245" y="71" class="lbl tC s3" text-anchor="middle"><tspan class="num" font-style="normal">5</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="2" y1="94" x2="362" y2="94" class="axis"/>
<line x1="14" y1="91" x2="14" y2="97" class="axis"/>
<text x="14" y="111" class="num small" text-anchor="middle">−6</text>
<line x1="56" y1="91" x2="56" y2="97" class="axis"/>
<text x="56" y="111" class="num small" text-anchor="middle">−4</text>
<line x1="98" y1="91" x2="98" y2="97" class="axis"/>
<text x="98" y="111" class="num small" text-anchor="middle">−2</text>
<line x1="140" y1="91" x2="140" y2="97" class="axis"/>
<text x="140" y="111" class="num small" text-anchor="middle">0</text>
<line x1="182" y1="91" x2="182" y2="97" class="axis"/>
<text x="182" y="111" class="num small" text-anchor="middle">2</text>
<line x1="224" y1="91" x2="224" y2="97" class="axis"/>
<text x="224" y="111" class="num small" text-anchor="middle">4</text>
<line x1="266" y1="91" x2="266" y2="97" class="axis"/>
<text x="266" y="111" class="num small" text-anchor="middle">6</text>
<line x1="308" y1="91" x2="308" y2="97" class="axis"/>
<text x="308" y="111" class="num small" text-anchor="middle">8</text>
<line x1="350" y1="91" x2="350" y2="97" class="axis"/>
<text x="350" y="111" class="num small" text-anchor="middle">10</text>
<text x="10" y="150" class="bn b" text-anchor="start">m = 2, n = −5</text>
<line x1="140" y1="178" x2="224" y2="178" class="arrow thick sA s4"/>
<text x="182" y="170" class="lbl tA s4" text-anchor="middle"><tspan class="num" font-style="normal">2</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="224" y1="202" x2="14" y2="202" class="arrow thick sB s5"/>
<text x="182" y="196" class="lbl tB s5" text-anchor="middle"><tspan class="num" font-style="normal">−5</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="140" y1="228" x2="14" y2="228" class="arrow thick sC s6"/>
<text x="77" y="221" class="lbl tC s6" text-anchor="middle"><tspan class="num" font-style="normal">−3</tspan><tspan text-decoration="underline">u</tspan></text>
<line x1="2" y1="244" x2="362" y2="244" class="axis"/>
<line x1="14" y1="241" x2="14" y2="247" class="axis"/>
<text x="14" y="261" class="num small" text-anchor="middle">−6</text>
<line x1="56" y1="241" x2="56" y2="247" class="axis"/>
<text x="56" y="261" class="num small" text-anchor="middle">−4</text>
<line x1="98" y1="241" x2="98" y2="247" class="axis"/>
<text x="98" y="261" class="num small" text-anchor="middle">−2</text>
<line x1="140" y1="241" x2="140" y2="247" class="axis"/>
<text x="140" y="261" class="num small" text-anchor="middle">0</text>
<line x1="182" y1="241" x2="182" y2="247" class="axis"/>
<text x="182" y="261" class="num small" text-anchor="middle">2</text>
<line x1="224" y1="241" x2="224" y2="247" class="axis"/>
<text x="224" y="261" class="num small" text-anchor="middle">4</text>
<line x1="266" y1="241" x2="266" y2="247" class="axis"/>
<text x="266" y="261" class="num small" text-anchor="middle">6</text>
<line x1="308" y1="241" x2="308" y2="247" class="axis"/>
<text x="308" y="261" class="num small" text-anchor="middle">8</text>
<line x1="350" y1="241" x2="350" y2="247" class="axis"/>
<text x="350" y="261" class="num small" text-anchor="middle">10</text>
</svg>
:::

সুতরাং ধনাত্মক, ঋণাত্মক, ভগ্নাংশ ও শূন্য, সব ধরনের মানেই $(m+n)\underline{u}=m\underline{u}+n\underline{u}$ মিলেছে। **(যাচাই করা হলো)**
:::
:::

### সূত্র ২: $m(\underline{u}+\underline{v})=m\underline{u}+m\underline{v}$

::: fig চিত্র: $m>0$ হলে $C$ ও $A$, $O$ এর একই পাশে
<svg viewBox="0 0 300 235" width="300" class="anim">
<line x1="30" y1="170" x2="222" y2="170" class="lead"/>
<line x1="30" y1="170" x2="150" y2="170" class="arrow thick sA s1"/>
<line x1="150" y1="170" x2="175" y2="95" class="arrow thick sB s2"/>
<line x1="30" y1="170" x2="175" y2="95" class="arrow thick sC s3"/>
<line x1="150" y1="170" x2="222" y2="170" class="arrow sA s4"/>
<line x1="222" y1="170" x2="262" y2="50" class="arrow thick sB s5"/>
<line x1="175" y1="95" x2="262" y2="50" class="arrow sC s6"/>
<text x="18" y="176" class="lbl" text-anchor="middle">O</text>
<text x="150" y="189" class="lbl s1" text-anchor="middle">A</text>
<text x="222" y="189" class="lbl s4" text-anchor="middle">C</text>
<text x="168" y="86" class="lbl s3" text-anchor="end">B</text>
<text x="266" y="42" class="lbl s6" text-anchor="middle">D</text>
<text x="90" y="189" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<text x="170" y="140" class="lbl tB s2" text-anchor="start"><tspan text-decoration="underline">v</tspan></text>
<text x="92" y="117" class="lbl tC s3" text-anchor="end"><tspan text-decoration="underline">u</tspan><tspan class="num" font-style="normal"> + </tspan><tspan text-decoration="underline">v</tspan></text>
<line x1="30" y1="208" x2="222" y2="208" class="arrow thick sA s7"/>
<text x="126" y="227" class="lbl tA s7" text-anchor="middle">m<tspan text-decoration="underline">u</tspan></text>
<text x="252" y="116" class="lbl tB s7" text-anchor="start">m<tspan text-decoration="underline">v</tspan></text>
<text x="206" y="60" class="lbl tC s7" text-anchor="end">m<tspan class="num" font-style="normal">(</tspan><tspan text-decoration="underline">u</tspan><tspan class="num" font-style="normal"> + </tspan><tspan text-decoration="underline">v</tspan><tspan class="num" font-style="normal">)</tspan></text>
</svg>
:::

::: fig চিত্র: $m<0$ হলে $C$, $O$ এর অপর পাশে; তিনটি ভেক্টরই উল্টো দিকে
<svg viewBox="0 0 320 185" width="320" class="anim">
<line x1="150" y1="105" x2="270" y2="105" class="arrow thick sA s1"/>
<line x1="270" y1="105" x2="295" y2="30" class="arrow thick sB s2"/>
<line x1="150" y1="105" x2="295" y2="30" class="arrow thick sC s3"/>
<line x1="150" y1="105" x2="66" y2="105" class="arrow thick sA s4"/>
<line x1="66" y1="105" x2="48.5" y2="157.5" class="arrow thick sB s5"/>
<line x1="150" y1="105" x2="48.5" y2="157.5" class="arrow thick sC s6"/>
<text x="152" y="125" class="lbl" text-anchor="middle">O</text>
<text x="276" y="124" class="lbl s1" text-anchor="middle">A</text>
<text x="304" y="28" class="lbl s2" text-anchor="middle">B</text>
<text x="56" y="101" class="lbl s4" text-anchor="end">C</text>
<text x="44" y="174" class="lbl s5" text-anchor="middle">D</text>
<text x="212" y="124" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<text x="292" y="76" class="lbl tB s2" text-anchor="start"><tspan text-decoration="underline">v</tspan></text>
<text x="212" y="60" class="lbl tC s3" text-anchor="end"><tspan text-decoration="underline">u</tspan><tspan class="num" font-style="normal"> + </tspan><tspan text-decoration="underline">v</tspan></text>
<text x="108" y="96" class="lbl tA s4" text-anchor="middle">m<tspan text-decoration="underline">u</tspan></text>
<text x="39" y="134" class="lbl tB s5" text-anchor="end">m<tspan text-decoration="underline">v</tspan></text>
<text x="106" y="156" class="lbl tC s6" text-anchor="start">m<tspan class="num" font-style="normal">(</tspan><tspan text-decoration="underline">u</tspan><tspan class="num" font-style="normal"> + </tspan><tspan text-decoration="underline">v</tspan><tspan class="num" font-style="normal">)</tspan></text>
</svg>
:::

**প্রমাণ:** $m=0$ হলে দুই পক্ষই $\underline{0}$। $m\neq0$ ধরি, এবং ধরি $\underline{u},\underline{v}$ অশূন্য ও অসমান্তরাল।

**অঙ্কন:** $\overrightarrow{OA}=\underline{u}$ ও $\overrightarrow{AB}=\underline{v}$ আঁকি। তাহলে $\overrightarrow{OB}=\overrightarrow{OA}+\overrightarrow{AB}=\underline{u}+\underline{v}$। এবার $OA$ রেখার উপর $C$ বিন্দু নিই যেন $OC=\lvert m\rvert\cdot OA$ হয়: $m>0$ হলে $C$, $O$ এর যে পাশে $A$ সেই পাশে; $m<0$ হলে $O$ এর অপর পাশে। $C$ দিয়ে $AB$ এর সমান্তরাল রেখা আঁকি; তা $OB$ রেখাকে (প্রয়োজনে বাড়িয়ে) $D$ বিন্দুতে ছেদ করে।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AOB=\angle COD$ | $m>0$ হলে একই কোণ; $m<0$ হলে বিপ্রতীপ কোণ |
| ২. $\angle OAB=\angle OCD$ | $AB\parallel CD$; $m>0$ হলে অনুরূপ কোণ, $m<0$ হলে একান্তর কোণ |
| ৩. $\therefore \triangle OAB$ ও $\triangle OCD$ সদৃশ | দুই কোণ সমান, তাই তৃতীয় কোণও সমান |
| ৪. $\dfrac{OC}{OA}=\dfrac{CD}{AB}=\dfrac{OD}{OB}=\lvert m\rvert$ | অনুরূপ বাহু সমানুপাতিক; $OC=\lvert m\rvert\cdot OA$ |
| ৫. $\overrightarrow{OC}=m\underline{u}$, $\overrightarrow{CD}=m\underline{v}$,<br>$\overrightarrow{OD}=m(\underline{u}+\underline{v})$ | দৈর্ঘ্য $\lvert m\rvert$ গুণ; দিক যথাক্রমে $\overrightarrow{OA},\overrightarrow{AB},\overrightarrow{OB}$ এর<br>একমুখী ($m>0$) বা বিপরীতমুখী ($m<0$) |
| ৬. $\overrightarrow{OC}+\overrightarrow{CD}=\overrightarrow{OD}$ | $\triangle OCD$ এ ত্রিভুজবিধি |
| ৭. $\therefore m\underline{u}+m\underline{v}=m(\underline{u}+\underline{v})$ | ধাপ ৫ ও ৬ **(প্রমাণিত)** |

::: tip $\underline{u}$ ও $\underline{v}$ সমান্তরাল হলে
তখন ত্রিভুজ তৈরি হয় না, তবু সূত্রটি সত্য। $\underline{u}\neq\underline{0}$ হলে $\underline{v}=k\underline{u}$ লেখা যায়। তাই সূত্র ১ ও গুণিতকের নিয়ম দিয়ে
$$\begin{aligned}
m(\underline{u}+\underline{v}) &= m(1\underline{u}+k\underline{u})=m\{(1+k)\underline{u}\} \\
&= (m+mk)\underline{u} = m\underline{u}+m(k\underline{u})=m\underline{u}+m\underline{v}
\end{aligned}$$
$\underline{u}=\underline{0}$ হলে দুই পক্ষই $m\underline{v}$। অতএব $m$ এর **সকল মানের** জন্য এবং সব $\underline{u},\underline{v}$ এর জন্য সূত্রটি খাটে।
:::

::: warn
$m<0$ হলে বাহুর **অনুপাত** $m$ নয়, $\lvert m\rvert$, কারণ দৈর্ঘ্যের অনুপাত ঋণাত্মক হতে পারে না। ঋণাত্মক চিহ্নটি আসে দিক উল্টে যাওয়া থেকে।
:::
