### চেনা লেখচিত্র সরিয়ে নতুন লেখচিত্র

$2^{x-2}$ বা $-\left(\dfrac12\right)^x$ এর মতো ফাংশন আঁকতে নতুন কিছু শিখতে হয় না। চেনা রেখাটিকে একটু সরালে বা উল্টে দিলেই হয়।

::: compare $y=f(x)$ এর রেখা জানা থাকলে ($c>0$)
| নতুন ফাংশন | রেখাটির কী হয় | উদাহরণ |
|---|---|---|
| $y=f(x)+c$ | $c$ একক উপরে ওঠে | $2^x+3$ |
| $y=f(x)-c$ | $c$ একক নিচে নামে | $2^x-3$ |
| $y=f(x-c)$ | $c$ একক **ডানে** সরে | $2^{x-2}$ |
| $y=f(x+c)$ | $c$ একক **বাঁয়ে** সরে | $2^{x+2}$ |
| $y=-f(x)$ | $x$-অক্ষ সাপেক্ষে উল্টে যায় | $-2^x$ |
| $y=f(-x)$ | $y$-অক্ষ সাপেক্ষে উল্টে যায় | $2^{-x}$ |
:::

::: example অতিরিক্ত উদাহরণ: সরানো ও উল্টানো
লেখচিত্র আঁকো এবং ডোমেন ও রেঞ্জ লেখো: (ক) $y=2^{x-2}$  (খ) $y=-\left(\dfrac12\right)^x$

::: sol
**(ক)**

| $x$ | $0$ | $1$ | $2$ | $3$ | $4$ |
|---|---|---|---|---|---|
| $y=2^{x-2}$ | $\frac14$ | $\frac12$ | $1$ | $2$ | $4$ |

$2^x$ এর মান $1$ হতো $x=0$ তে; এখানে $1$ হচ্ছে $x=2$ তে। পুরো রেখাটিই $2$ একক ডানে সরেছে।

**(খ)**

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|
| $y=-\left(\frac12\right)^x$ | $-4$ | $-2$ | $-1$ | $-\frac12$ | $-\frac14$ |

$\left(\dfrac12\right)^x$ এর প্রতিটি মানের চিহ্ন বদলেছে, তাই রেখাটি $x$-অক্ষের নিচে উল্টে গেছে।

::: fig চিত্র: (ক) $2^x$ থেকে $2^{x-2}$; (খ) $\left(\frac12\right)^x$ থেকে $-\left(\frac12\right)^x$ (ড্যাশ রেখা আগেরটি)
<svg viewBox="0 0 570 280" width="550" class="anim">
<path d="M52 64.2V227M86 64.2V227M120 64.2V227M154 64.2V227M188 64.2V227M222 64.2V227M256 64.2V227M38.4 227H276.4M38.4 205H276.4M38.4 183H276.4M38.4 161H276.4M38.4 139H276.4M38.4 117H276.4M38.4 95H276.4M38.4 73H276.4" class="grid"/><line x1="30.4" y1="205" x2="286.4" y2="205" class="axis arrow2"/><line x1="120" y1="235.0" x2="120" y2="54.2" class="axis arrow2"/>
<text x="291.4" y="210.0" class="lbl" text-anchor="start">X</text><text x="27.4" y="210.0" class="lbl" text-anchor="end">X′</text><text x="120.0" y="48.2" class="lbl" text-anchor="middle">Y</text>
<text x="120.0" y="252.0" class="lbl" text-anchor="middle">Y′</text><text x="115.0" y="219.0" class="lbl" text-anchor="end">O</text><text x="52.0" y="220.0" class="num small" text-anchor="middle">−2</text>
<text x="86.0" y="220.0" class="num small" text-anchor="middle">−1</text><text x="154.0" y="220.0" class="num small" text-anchor="middle">1</text><text x="188.0" y="220.0" class="num small" text-anchor="middle">2</text>
<text x="222.0" y="220.0" class="num small" text-anchor="middle">3</text><text x="256.0" y="220.0" class="num small" text-anchor="middle">4</text><text x="114.0" y="165.5" class="num small" text-anchor="end">2</text>
<text x="114.0" y="121.5" class="num small" text-anchor="end">4</text><text x="114.0" y="77.5" class="num small" text-anchor="end">6</text><path d="M45.2 200.2 L48.6 199.9 L52.0 199.5 L55.4 199.1 L58.8 198.7 L62.2 198.2 L65.6 197.7 L69.0 197.2 L72.4 196.7 L75.8 196.1 L79.2 195.4 L82.6 194.7 L86.0 194.0 L89.4 193.2 L92.8 192.4 L96.2 191.5 L99.6 190.5 L103.0 189.4 L106.4 188.3 L109.8 187.1 L113.2 185.8 L116.6 184.5 L120.0 183.0 L123.4 181.4 L126.8 179.7 L130.2 177.9 L133.6 176.0 L137.0 173.9 L140.4 171.7 L143.8 169.3 L147.2 166.7 L150.6 163.9 L154.0 161.0 L157.4 157.8 L160.8 154.5 L164.2 150.8 L167.6 146.9 L171.0 142.8 L174.4 138.3 L177.8 133.5 L181.2 128.4 L184.6 122.9 L188.0 117.0 L191.4 110.7 L194.8 103.9 L198.2 96.7 L201.6 88.9 L205.0 80.5 L208.4 71.6" class="sA dash s1"/>
<path d="M45.2 203.8 L49.9 203.7 L54.7 203.5 L59.4 203.4 L64.2 203.2 L68.9 203.1 L73.7 202.9 L78.4 202.6 L83.2 202.4 L87.9 202.1 L92.7 201.9 L97.4 201.5 L102.1 201.2 L106.9 200.8 L111.6 200.4 L116.4 199.9 L121.1 199.4 L125.9 198.8 L130.6 198.2 L135.4 197.5 L140.1 196.7 L144.9 195.9 L149.6 194.9 L154.4 193.9 L159.1 192.8 L163.8 191.6 L168.6 190.2 L173.3 188.7 L178.1 187.0 L182.8 185.2 L187.6 183.2 L192.3 181.0 L197.1 178.5 L201.8 175.8 L206.6 172.9 L211.3 169.6 L216.1 166.0 L220.8 162.1 L225.5 157.7 L230.3 152.9 L235.0 147.6 L239.8 141.8 L244.5 135.4 L249.3 128.3 L254.0 120.5 L258.8 111.9 L263.5 102.4 L268.3 92.0 L273.0 80.5" pathLength="1" class="hl thick draw s4"/><line x1="45.2" y1="203.8" x2="40.2" y2="203.9" class="hl thick arrow s5"/><line x1="273.0" y1="80.5" x2="274.9" y2="75.9" class="hl thick arrow s5"/>
<line x1="120" y1="183" x2="188" y2="183" class="aux thin arrow s2"/><circle cx="188" cy="183" r="3" class="dot s3"/><line x1="154" y1="161" x2="222" y2="161" class="aux thin arrow s2"/>
<circle cx="222" cy="161" r="3" class="dot s3"/><line x1="188" y1="117" x2="256" y2="117" class="aux thin arrow s2"/><circle cx="256" cy="117" r="3" class="dot s3"/>
<circle cx="120" cy="183" r="3" class="dot"/><circle cx="154" cy="161" r="3" class="dot"/><circle cx="188" cy="117" r="3" class="dot"/>
<text x="183.4" y="86.2" class="num tA s1" text-anchor="end">2<tspan dy="-6" font-size="12">x</tspan></text><text x="252.6" y="176.4" class="num tB s4" text-anchor="middle">2<tspan dy="-6" font-size="12">x−2</tspan></text><text x="157.0" y="270.0" class="bn" text-anchor="middle">চিত্র (ক)</text>
<path d="M328 29.2V230.8M362 29.2V230.8M396 29.2V230.8M430 29.2V230.8M464 29.2V230.8M498 29.2V230.8M532 29.2V230.8M321.2 220H538.8M321.2 202H538.8M321.2 184H538.8M321.2 166H538.8M321.2 148H538.8M321.2 130H538.8M321.2 112H538.8M321.2 94H538.8M321.2 76H538.8M321.2 58H538.8M321.2 40H538.8" class="grid"/><line x1="313.2" y1="130" x2="548.8" y2="130" class="axis arrow2"/><line x1="430" y1="238.8" x2="430" y2="19.2" class="axis arrow2"/>
<text x="553.8" y="135.0" class="lbl" text-anchor="start">X</text><text x="310.2" y="135.0" class="lbl" text-anchor="end">X′</text><text x="430.0" y="13.2" class="lbl" text-anchor="middle">Y</text>
<text x="430.0" y="255.8" class="lbl" text-anchor="middle">Y′</text><text x="425.0" y="144.0" class="lbl" text-anchor="end">O</text><path d="M350.1 38.2 L354.0 45.2 L357.8 51.6 L361.7 57.5 L365.5 63.0 L369.4 68.1 L373.3 72.8 L377.1 77.1 L381.0 81.1 L384.8 84.8 L388.7 88.2 L392.6 91.4 L396.4 94.3 L400.3 97.0 L404.1 99.5 L408.0 101.8 L411.9 103.9 L415.7 105.9 L419.6 107.7 L423.4 109.4 L427.3 111.0 L431.2 112.4 L435.0 113.8 L438.9 115.0 L442.8 116.1 L446.6 117.2 L450.5 118.1 L454.3 119.0 L458.2 119.9 L462.1 120.6 L465.9 121.3 L469.8 122.0 L473.6 122.6 L477.5 123.2 L481.4 123.7 L485.2 124.2 L489.1 124.6 L492.9 125.0 L496.8 125.4 L500.7 125.7 L504.5 126.1 L508.4 126.4 L512.2 126.6 L516.1 126.9 L520.0 127.1 L523.8 127.3 L527.7 127.5 L531.5 127.7 L535.4 127.9" class="sA dash s1"/>
<path d="M348.4 225.0 L352.3 217.8 L356.2 211.1 L360.1 204.9 L364.0 199.1 L367.9 193.9 L371.8 189.0 L375.7 184.5 L379.6 180.3 L383.5 176.5 L387.4 172.9 L391.3 169.7 L395.1 166.6 L399.0 163.8 L402.9 161.2 L406.8 158.9 L410.7 156.7 L414.6 154.6 L418.5 152.7 L422.4 151.0 L426.3 149.4 L430.2 147.9 L434.1 146.6 L438.0 145.3 L441.9 144.1 L445.8 143.0 L449.7 142.0 L453.6 141.1 L457.5 140.3 L461.4 139.5 L465.3 138.8 L469.2 138.1 L473.1 137.5 L477.0 136.9 L480.9 136.4 L484.8 135.9 L488.6 135.4 L492.5 135.0 L496.4 134.6 L500.3 134.3 L504.2 134.0 L508.1 133.7 L512.0 133.4 L515.9 133.1 L519.8 132.9 L523.7 132.7 L527.6 132.5 L531.5 132.3 L535.4 132.1" pathLength="1" class="hl thick draw s4"/><line x1="348.4" y1="225.0" x2="346.0" y2="229.4" class="hl thick arrow s5"/><line x1="535.4" y1="132.1" x2="540.4" y2="131.8" class="hl thick arrow s5"/>
<line x1="362" y1="58.0" x2="362" y2="202.0" class="aux thin arrow s2"/><circle cx="362" cy="202.0" r="3" class="dot s3"/><circle cx="362" cy="58.0" r="3" class="dot"/>
<line x1="396" y1="94.0" x2="396" y2="166.0" class="aux thin arrow s2"/><circle cx="396" cy="166.0" r="3" class="dot s3"/><circle cx="396" cy="94.0" r="3" class="dot"/>
<line x1="430" y1="112.0" x2="430" y2="148.0" class="aux thin arrow s2"/><circle cx="430" cy="148.0" r="3" class="dot s3"/><circle cx="430" cy="112.0" r="3" class="dot"/>
<text x="395.0" y="65.2" class="num tA s1" text-anchor="start">(½)<tspan dy="-6" font-size="12">x</tspan></text><text x="456.0" y="184.0" class="num tB s4" text-anchor="start">−(½)<tspan dy="-6" font-size="12">x</tspan></text><text x="438.0" y="109.0" class="num small" text-anchor="start">1</text><text x="438.0" y="62.0" class="num small" text-anchor="start">4</text><text x="438.0" y="206.0" class="num small" text-anchor="start">−4</text><text x="358.0" y="143.0" class="num small" text-anchor="end">−2</text><text x="392.0" y="143.0" class="num small" text-anchor="end">−1</text>
<text x="438.0" y="160.0" class="num small s3" text-anchor="start">−1</text><text x="430.0" y="270.0" class="bn" text-anchor="middle">চিত্র (খ)</text>
</svg>
:::

**উত্তর:** (ক) ডোমেন $(-\infty,\infty)$, রেঞ্জ $(0,\infty)$; (খ) ডোমেন $(-\infty,\infty)$, রেঞ্জ $(-\infty,0)$।
:::
:::

### $y=\log_a x$ এর লেখচিত্র

::: concept একই গল্প, উল্টো প্রশ্ন
$2^x$ বলত: "$x$ ঘণ্টা পরে কত একক?" $\log_2x$ জিজ্ঞেস করে: "$x$ একক হতে কত ঘণ্টা লাগবে?" $1$ একক তো এখনই আছে, তাই উত্তর $0$। $2$ একক হতে $1$ ঘণ্টা, $4$ একক হতে $2$ ঘণ্টা, $8$ একক হতে $3$ ঘণ্টা। পরিমাণ দ্বিগুণ হলেও সময় বাড়ে মাত্র $1$ করে; তাই লগের রেখা ওঠে, তবে ক্রমশ ধীরে।
:::

আঁকার মূল কৌশল হলো রূপ বদলানো:
$$y=\log_ax\iff x=a^y\qquad(a>0,\ a\neq1)$$
$a^y$ সবসময় ধনাত্মক, তাই $x>0$। ফলে লগের রেখা পুরোপুরি $y$-অক্ষের **ডান** পাশে থাকে। ছক বানাতেও আগে $y$ এর মান ধরে $x=a^y$ বের করা সুবিধাজনক।

#### (i) যখন $0<a<1$

ভিত্তি $1$ এর চেয়ে ছোট, তাই $x=a^y$ এ $y$ বাড়লে $x$ কমে।

**ধাপ ১ (উপরের দিক):** $y\to\infty$ হলে $x=a^y\to0$। রেখাটি যত উপরে ওঠে, $y$-অক্ষের তত কাছে যায়, কিন্তু ছোঁয় না।

**ধাপ ২ (মাঝখান):** $a^0=1$, তাই $\log_a1=0$। রেখাটি $(1,0)$ বিন্দুগামী।

**ধাপ ৩ (নিচের দিক):** $y\to-\infty$ হলে $x=a^y\to\infty$। রেখাটি যত নিচে নামে, তত ডানে ছড়িয়ে যায়।

::: fig চিত্র: $y=\log_ax$, যখন $0<a<1$ (নিম্নগামী)
<svg viewBox="0 0 370 255" width="360" class="anim">
<path d="M56 34.0V216.0M90 34.0V216.0M124 34.0V216.0M158 34.0V216.0M192 34.0V216.0M226 34.0V216.0M260 34.0V216.0M294 34.0V216.0M328 34.0V216.0M39.0 203H328M39.0 177H328M39.0 151H328M39.0 125H328M39.0 99H328M39.0 73H328M39.0 47H328" class="grid"/><line x1="31.0" y1="125" x2="338.0" y2="125" class="axis arrow2"/><line x1="90" y1="224.0" x2="90" y2="24.0" class="axis arrow2"/>
<text x="343.0" y="130.0" class="lbl" text-anchor="start">X</text><text x="28.0" y="130.0" class="lbl" text-anchor="end">X′</text><text x="90.0" y="18.0" class="lbl" text-anchor="middle">Y</text>
<text x="90.0" y="241.0" class="lbl" text-anchor="middle">Y′</text><text x="85.0" y="139.0" class="lbl" text-anchor="end">O</text><circle cx="124" cy="125" r="3" class="dot s1"/>
<text x="128.0" y="116.0" class="num small s1" text-anchor="start">(1, 0)</text><path d="M124.0 125.0 L125.4 126.6 L126.8 128.2 L128.3 129.8 L129.8 131.4 L131.4 133.0 L133.0 134.6 L134.8 136.1 L136.6 137.7 L138.4 139.3 L140.4 140.9 L142.4 142.5 L144.5 144.1 L146.7 145.7 L149.0 147.3 L151.3 148.9 L153.8 150.5 L156.3 152.1 L159.0 153.7 L161.8 155.3 L164.6 156.9 L167.6 158.4 L170.7 160.0 L174.0 161.6 L177.3 163.2 L180.8 164.8 L184.5 166.4 L188.3 168.0 L192.2 169.6 L196.3 171.2 L200.6 172.8 L205.0 174.4 L209.6 176.0 L214.4 177.6 L219.4 179.1 L224.6 180.7 L230.0 182.3 L235.6 183.9 L241.5 185.5 L247.5 187.1 L253.8 188.7 L260.4 190.3 L267.2 191.9 L274.4 193.5 L281.7 195.1 L289.4 196.7 L297.4 198.3 L305.7 199.8 L314.4 201.4" pathLength="1" class="hl thick draw s2"/><path d="M124.0 125.0 L122.5 123.2 L121.1 121.4 L119.8 119.6 L118.5 117.8 L117.3 116.1 L116.1 114.3 L115.0 112.5 L113.9 110.7 L112.9 108.9 L111.9 107.1 L110.9 105.3 L110.0 103.6 L109.2 101.8 L108.3 100.0 L107.5 98.2 L106.8 96.4 L106.1 94.6 L105.4 92.8 L104.7 91.0 L104.1 89.2 L103.5 87.5 L102.9 85.7 L102.3 83.9 L101.8 82.1 L101.3 80.3 L100.8 78.5 L100.3 76.7 L99.9 75.0 L99.5 73.2 L99.0 71.4 L98.7 69.6 L98.3 67.8 L97.9 66.0 L97.6 64.2 L97.3 62.4 L96.9 60.6 L96.6 58.9 L96.4 57.1 L96.1 55.3 L95.8 53.5 L95.6 51.7 L95.3 49.9 L95.1 48.1 L94.9 46.4 L94.7 44.6 L94.5 42.8 L94.3 41.0 L94.1 39.2" pathLength="1" class="hl thick draw s3"/>
<line x1="314.4" y1="201.4" x2="321.7" y2="202.7" class="hl thick arrow s4"/><line x1="94.1" y1="39.2" x2="93.8" y2="36.6" class="hl thick arrow s4"/><circle cx="154.6" cy="151" r="3" class="dot s5"/>
<circle cx="107.9" cy="99" r="3" class="dot s5"/><text x="116.9" y="97.0" class="num small s5" text-anchor="start">(a, 1)</text><text x="163.0" y="147.0" class="num small s5" text-anchor="start">(1/a, −1)</text><text x="239.6" y="75.6" class="num tB s2" text-anchor="middle">y = log<tspan dy="4" font-size="11">a</tspan><tspan dy="-4"> x</tspan></text>
<text x="239.6" y="94.6" class="num small tB s2" text-anchor="middle">0 &lt; a &lt; 1</text>
</svg>
:::

::: formula $y=\log_ax,\ 0<a<1$
ডোমেন $D_f=(0,\infty)$, রেঞ্জ $R_f=(-\infty,\infty)$। রেখাটি $(1,0)$ বিন্দুগামী এবং সর্বত্র নিম্নগামী।
:::

#### (ii) যখন $a>1$

**ধাপ ১ (উপরের দিক):** $y$ এর সকল মানের জন্য $x=a^y$ ধনাত্মক, আর $y$ বাড়লে $x$ ও বাড়ে। $y\to\infty$ হলে $x\to\infty$।

**ধাপ ২ (মাঝখান):** $a^0=1$, তাই $\log_a1=0$। এই রেখাও $(1,0)$ বিন্দুগামী।

**ধাপ ৩ (নিচের দিক):** $y\to-\infty$ হলে $x=a^y\to0$। রেখাটি নিচে নামতে নামতে $y$-অক্ষের গা ঘেঁষে যায়।

::: fig চিত্র: $y=\log_ax$, যখন $a>1$ (ঊর্ধ্বগামী)
<svg viewBox="0 0 370 255" width="360" class="anim">
<path d="M56 34.0V216.0M90 34.0V216.0M124 34.0V216.0M158 34.0V216.0M192 34.0V216.0M226 34.0V216.0M260 34.0V216.0M294 34.0V216.0M328 34.0V216.0M39.0 203H328M39.0 177H328M39.0 151H328M39.0 125H328M39.0 99H328M39.0 73H328M39.0 47H328" class="grid"/><line x1="31.0" y1="125" x2="338.0" y2="125" class="axis arrow2"/><line x1="90" y1="224.0" x2="90" y2="24.0" class="axis arrow2"/>
<text x="343.0" y="130.0" class="lbl" text-anchor="start">X</text><text x="28.0" y="130.0" class="lbl" text-anchor="end">X′</text><text x="90.0" y="18.0" class="lbl" text-anchor="middle">Y</text>
<text x="90.0" y="241.0" class="lbl" text-anchor="middle">Y′</text><text x="85.0" y="139.0" class="lbl" text-anchor="end">O</text><circle cx="124" cy="125" r="3" class="dot s1"/>
<text x="128.0" y="142.0" class="num small s1" text-anchor="start">(1, 0)</text><path d="M124.0 125.0 L125.4 123.4 L126.8 121.8 L128.3 120.2 L129.8 118.6 L131.4 117.0 L133.0 115.4 L134.8 113.9 L136.6 112.3 L138.4 110.7 L140.4 109.1 L142.4 107.5 L144.5 105.9 L146.7 104.3 L149.0 102.7 L151.3 101.1 L153.8 99.5 L156.3 97.9 L159.0 96.3 L161.8 94.7 L164.6 93.1 L167.6 91.6 L170.7 90.0 L174.0 88.4 L177.3 86.8 L180.8 85.2 L184.5 83.6 L188.3 82.0 L192.2 80.4 L196.3 78.8 L200.6 77.2 L205.0 75.6 L209.6 74.0 L214.4 72.4 L219.4 70.9 L224.6 69.3 L230.0 67.7 L235.6 66.1 L241.5 64.5 L247.5 62.9 L253.8 61.3 L260.4 59.7 L267.2 58.1 L274.4 56.5 L281.7 54.9 L289.4 53.3 L297.4 51.7 L305.7 50.2 L314.4 48.6" pathLength="1" class="hl thick draw s2"/><path d="M124.0 125.0 L122.5 126.8 L121.1 128.6 L119.8 130.4 L118.5 132.2 L117.3 133.9 L116.1 135.7 L115.0 137.5 L113.9 139.3 L112.9 141.1 L111.9 142.9 L110.9 144.7 L110.0 146.4 L109.2 148.2 L108.3 150.0 L107.5 151.8 L106.8 153.6 L106.1 155.4 L105.4 157.2 L104.7 159.0 L104.1 160.8 L103.5 162.5 L102.9 164.3 L102.3 166.1 L101.8 167.9 L101.3 169.7 L100.8 171.5 L100.3 173.3 L99.9 175.1 L99.5 176.8 L99.0 178.6 L98.7 180.4 L98.3 182.2 L97.9 184.0 L97.6 185.8 L97.3 187.6 L96.9 189.4 L96.6 191.1 L96.4 192.9 L96.1 194.7 L95.8 196.5 L95.6 198.3 L95.3 200.1 L95.1 201.9 L94.9 203.6 L94.7 205.4 L94.5 207.2 L94.3 209.0 L94.1 210.8" pathLength="1" class="hl thick draw s3"/>
<line x1="314.4" y1="48.6" x2="321.7" y2="47.3" class="hl thick arrow s4"/><line x1="94.1" y1="210.8" x2="93.8" y2="213.4" class="hl thick arrow s4"/><circle cx="154.6" cy="99" r="3" class="dot s5"/>
<text x="162.6" y="113.0" class="num small s5" text-anchor="start">(a, 1)</text><text x="239.6" y="158.8" class="num tB s2" text-anchor="middle">y = log<tspan dy="4" font-size="11">a</tspan><tspan dy="-4"> x</tspan></text><text x="239.6" y="177.8" class="num small tB s2" text-anchor="middle">a &gt; 1</text>
</svg>
:::

::: formula $y=\log_ax,\ a>1$
ডোমেন $D_f=(0,\infty)$, রেঞ্জ $R_f=(-\infty,\infty)$। রেখাটি $(1,0)$ বিন্দুগামী এবং সর্বত্র ঊর্ধ্বগামী।
:::

::: warn
ডান দিকে লগের রেখা প্রায় সমতল দেখায় বলে মনে হতে পারে, কোথাও গিয়ে থেমে যাবে। থামে না। $\log_{10}x=100$ পেতে $x=10^{100}$ লাগে, তবে পাওয়া যায়। তাই রেঞ্জ $(-\infty,\infty)$, কোনো উপরের সীমা নেই।
:::

::: example উদাহরণ ৩৪
$f(x)=\log_{10}x$ এর লেখচিত্র আঁকো।

::: sol
ধরি, $y=\log_{10}x$, অর্থাৎ $x=10^y$। সংজ্ঞায়িত হতে $x>0$ চাই। $y$ এর সহজ মান ধরে $x$ বের করি:

| $y$ | $-2$ | $-1$ | $0$ | $0.5$ | $1$ |
|---|---|---|---|---|---|
| $x=10^y$ | $0.01$ | $0.1$ | $1$ | $3.16$ | $10$ |

- $10^0=1$, তাই $\log_{10}1=0$; রেখাটি $(1,0)$ বিন্দুগামী।
- $x\to0$ হলে $y\to-\infty$।
- $x\to\infty$ হলে $y\to\infty$; ভিত্তি $10>1$, তাই রেখাটি ঊর্ধ্বগামী।

::: fig চিত্র: $y=\log_{10}x$ (স্কেল: $x$-অক্ষে প্রতি ঘর $1$ একক, $y$-অক্ষে প্রতি ঘর $0.5$ একক)
<svg viewBox="0 0 520 250" width="520" class="anim">
<path d="M44 37.5V208.5M80 37.5V208.5M116 37.5V208.5M152 37.5V208.5M188 37.5V208.5M224 37.5V208.5M260 37.5V208.5M296 37.5V208.5M332 37.5V208.5M368 37.5V208.5M404 37.5V208.5M440 37.5V208.5M476 37.5V208.5M44 195.0H476M44 172.5H476M44 150.0H476M44 127.5H476M44 105.0H476M44 82.5H476M44 60.0H476M44 37.5H476" class="grid"/><line x1="36.0" y1="105" x2="486.0" y2="105" class="axis arrow2"/><line x1="80" y1="216.5" x2="80" y2="27.5" class="axis arrow2"/>
<text x="491.0" y="110.0" class="lbl" text-anchor="start">X</text><text x="33.0" y="110.0" class="lbl" text-anchor="end">X′</text><text x="80.0" y="21.5" class="lbl" text-anchor="middle">Y</text>
<text x="80.0" y="233.5" class="lbl" text-anchor="middle">Y′</text><text x="75.0" y="119.0" class="lbl" text-anchor="end">O</text><text x="224.0" y="120.0" class="num small" text-anchor="middle">4</text>
<text x="296.0" y="120.0" class="num small" text-anchor="middle">6</text><text x="368.0" y="120.0" class="num small" text-anchor="middle">8</text><text x="440.0" y="120.0" class="num small" text-anchor="middle">10</text>
<text x="68.0" y="199.5" class="num small" text-anchor="end">−2</text><text x="74.0" y="154.5" class="num small" text-anchor="end">−1</text><text x="74.0" y="64.5" class="num small" text-anchor="end">1</text>
<circle cx="116" cy="105" r="3" class="dot s1"/><text x="120.0" y="120.0" class="num small s1" text-anchor="start">(1, 0)</text><circle cx="83.6" cy="150" r="3" class="dot s2"/>
<text x="92.6" y="154.0" class="num small s2" text-anchor="start">(0.1, −1)</text><circle cx="80.4" cy="195" r="3" class="dot s3"/><text x="95.0" y="199.0" class="num small s3" text-anchor="start">(0.01, −2)</text>
<circle cx="193.8" cy="82.5" r="3" class="dot s4"/><text x="193.8" y="72.5" class="num small s4" text-anchor="middle">(3.16, 0.5)</text><circle cx="440" cy="60" r="3" class="dot s5"/>
<text x="440.0" y="51.0" class="num small s5" text-anchor="middle">(10, 1)</text><path d="M80.2 204.0 L80.3 201.0 L80.3 197.9 L80.4 194.9 L80.4 191.8 L80.5 188.8 L80.6 185.8 L80.7 182.7 L80.8 179.7 L80.9 176.7 L81.1 173.6 L81.3 170.6 L81.5 167.5 L81.7 164.5 L82.0 161.5 L82.3 158.4 L82.7 155.4 L83.2 152.3 L83.7 149.3 L84.4 146.3 L85.1 143.2 L85.9 140.2 L86.9 137.1 L88.1 134.1 L89.5 131.1 L91.1 128.0 L92.9 125.0 L95.1 122.0 L97.7 118.9 L100.6 115.9 L104.1 112.8 L108.2 109.8 L112.9 106.8 L118.4 103.7 L124.9 100.7 L132.5 97.6 L141.3 94.6 L151.6 91.6 L163.6 88.5 L177.7 85.5 L194.1 82.4 L213.3 79.4 L235.8 76.4 L262.0 73.3 L292.6 70.3 L328.4 67.3 L370.2 64.2 L419.0 61.2 L476.0 58.1" pathLength="1" class="hl thick draw s6"/><line x1="80.2" y1="204.0" x2="80.0" y2="209.0" class="hl thick arrow s7"/>
<line x1="476.0" y1="58.1" x2="481.0" y2="57.8" class="hl thick arrow s7"/><text x="332.0" y="89.2" class="num tB s6" text-anchor="middle">y = log<tspan dy="4" font-size="11">10</tspan><tspan dy="-4"> x</tspan></text>
</svg>
:::

**উত্তর:** লেখচিত্র উপরে; $D_f=(0,\infty)$ এবং $R_f=(-\infty,\infty)$।
:::
:::

::: example উদাহরণ ৩৫
$f(x)=\ln x$ এর লেখচিত্র আঁকো।

::: sol
$\ln x$ মানে $\log_ex$, যেখানে $e\approx2.718$। ধরি, $y=\ln x$, অর্থাৎ $x=e^y$।

| $y$ | $-2$ | $-1$ | $0$ | $1$ | $2$ |
|---|---|---|---|---|---|
| $x=e^y$ (আসন্ন) | $0.14$ | $0.37$ | $1$ | $2.72$ | $7.39$ |

- $e^0=1$, তাই $\ln1=0$; রেখাটি $(1,0)$ বিন্দুগামী।
- $x\to0$ হলে $y\to-\infty$ এবং $x\to\infty$ হলে $y\to\infty$।
- ভিত্তি $e>1$, তাই রেখাটি ঊর্ধ্বগামী।

::: fig চিত্র: $y=\ln x$ (উভয় অক্ষে প্রতি ঘর $1$ একক)
<svg viewBox="0 0 450 250" width="450" class="anim">
<path d="M44 30V210M80 30V210M116 30V210M152 30V210M188 30V210M224 30V210M260 30V210M296 30V210M332 30V210M368 30V210M404 30V210M44 210H404M44 180H404M44 150H404M44 120H404M44 90H404M44 60H404M44 30H404" class="grid"/><line x1="36.0" y1="120" x2="414.0" y2="120" class="axis arrow2"/><line x1="80" y1="218.0" x2="80" y2="20.0" class="axis arrow2"/>
<text x="419.0" y="125.0" class="lbl" text-anchor="start">X</text><text x="33.0" y="125.0" class="lbl" text-anchor="end">X′</text><text x="80.0" y="14.0" class="lbl" text-anchor="middle">Y</text>
<text x="80.0" y="235.0" class="lbl" text-anchor="middle">Y′</text><text x="75.0" y="134.0" class="lbl" text-anchor="end">O</text><text x="224.0" y="135.0" class="num small" text-anchor="middle">4</text>
<text x="296.0" y="135.0" class="num small" text-anchor="middle">6</text><text x="368.0" y="135.0" class="num small" text-anchor="middle">8</text><text x="74.0" y="184.5" class="num small" text-anchor="end">−2</text>
<text x="74.0" y="154.5" class="num small" text-anchor="end">−1</text><text x="74.0" y="94.5" class="num small" text-anchor="end">1</text><text x="74.0" y="64.5" class="num small" text-anchor="end">2</text>
<circle cx="116" cy="120" r="3" class="dot s1"/><text x="120.0" y="135.0" class="num small s1" text-anchor="start">(1, 0)</text><circle cx="93.2" cy="150" r="3" class="dot s2"/>
<text x="102.2" y="155.0" class="num small s2" text-anchor="start">(0.37, −1)</text><circle cx="84.9" cy="180" r="3" class="dot s3"/><text x="93.9" y="185.0" class="num small s3" text-anchor="start">(0.14, −2)</text>
<circle cx="177.9" cy="90" r="3" class="dot s4"/><text x="175.9" y="81.0" class="num small s4" text-anchor="end">(e, 1)</text><circle cx="346.0" cy="60" r="3" class="dot s5"/>
<text x="344.0" y="51.0" class="num small s5" text-anchor="end">(e<tspan dy="-5" font-size="10">2</tspan><tspan dy="5">, 2)</tspan></text><path d="M82.7 198.0 L83.0 195.0 L83.3 192.0 L83.6 189.0 L84.0 186.0 L84.4 183.0 L84.9 180.0 L85.4 177.0 L85.9 174.0 L86.6 171.0 L87.3 168.0 L88.0 165.0 L88.9 162.0 L89.8 159.0 L90.8 156.0 L92.0 153.0 L93.2 150.0 L94.6 147.0 L96.2 144.0 L97.9 141.0 L99.7 138.0 L101.8 135.0 L104.1 132.0 L106.6 129.0 L109.4 126.0 L112.5 123.0 L115.9 120.0 L119.7 117.0 L123.9 114.0 L128.5 111.1 L133.6 108.1 L139.2 105.1 L145.5 102.1 L152.4 99.1 L160.0 96.1 L168.4 93.1 L177.7 90.1 L187.9 87.1 L199.3 84.1 L211.8 81.1 L225.6 78.1 L241.0 75.1 L257.9 72.1 L276.6 69.1 L297.2 66.1 L320.1 63.1 L345.3 60.1 L373.2 57.1 L404.0 54.1" pathLength="1" class="hl thick draw s6"/><line x1="82.7" y1="198.0" x2="82.2" y2="203.0" class="hl thick arrow s7"/>
<line x1="404.0" y1="54.1" x2="409.0" y2="53.6" class="hl thick arrow s7"/><text x="270.8" y="96.0" class="num tB s6" text-anchor="middle">y = ln x</text>
</svg>
:::

**উত্তর:** লেখচিত্র উপরে; $D_f=(0,\infty)$ এবং $R_f=(-\infty,\infty)$।
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২২০)
(ক) টেবিলের $x$ ও $y$ এর মান নিয়ে $y=\log_{10}x$ এর লেখচিত্র আঁকো।

| $x$ | $0.5$ | $1$ | $2$ | $3$ | $4$ | $5$ | $10$ | $12$ |
|---|---|---|---|---|---|---|---|---|
| $y$ | $-0.3$ | $0$ | $0.3$ | $0.5$ | $0.6$ | $0.7$ | $1$ | $1.07$ |

(খ) $y=\log_ex$ এর লেখচিত্র আঁকার জন্য (ক) এর মতো টেবিল তৈরি করো ও লেখচিত্র আঁকো।

::: sol
**(ক)** $x$-অক্ষে প্রতি ঘর $1$ একক এবং $y$-অক্ষে প্রতি ঘর $0.5$ একক ধরে টেবিলের আটটি বিন্দু বসাই এবং মসৃণ রেখায় যোগ করি। ($\log_{10}12=1.0791\ldots$, তাই দুই দশমিক স্থানে সঠিক আসন্ন মান $1.08$; পাঠ্যবইয়ের টেবিলে $1.07$ ছাপা আছে। নিচের ছবিতে $1.08$ নেওয়া হয়েছে; এত ছোট পার্থক্য ছক কাগজে ধরা পড়ে না।)

::: fig চিত্র: টেবিলের বিন্দু থেকে $y=\log_{10}x$
<svg viewBox="0 0 555 300" width="555" class="anim">
<path d="M41 40.0V260.0M75 40.0V260.0M109 40.0V260.0M143 40.0V260.0M177 40.0V260.0M211 40.0V260.0M245 40.0V260.0M279 40.0V260.0M313 40.0V260.0M347 40.0V260.0M381 40.0V260.0M415 40.0V260.0M449 40.0V260.0M483 40.0V260.0M517 40.0V260.0M41 240.0H517M41 200.0H517M41 160.0H517M41 120.0H517M41 80.0H517M41 40.0H517" class="grid"/><line x1="33.0" y1="160" x2="527.0" y2="160" class="axis arrow2"/><line x1="75" y1="268.0" x2="75" y2="30.0" class="axis arrow2"/>
<text x="532.0" y="165.0" class="lbl" text-anchor="start">X</text><text x="30.0" y="165.0" class="lbl" text-anchor="end">X′</text><text x="75.0" y="24.0" class="lbl" text-anchor="middle">Y</text>
<text x="75.0" y="285.0" class="lbl" text-anchor="middle">Y′</text><text x="70.0" y="174.0" class="lbl" text-anchor="end">O</text><text x="211.0" y="175.0" class="num small" text-anchor="middle">4</text>
<text x="279.0" y="175.0" class="num small" text-anchor="middle">6</text><text x="347.0" y="175.0" class="num small" text-anchor="middle">8</text><text x="415.0" y="175.0" class="num small" text-anchor="middle">10</text>
<text x="483.0" y="175.0" class="num small" text-anchor="middle">12</text><text x="69.0" y="244.5" class="num small" text-anchor="end">−1</text><text x="69.0" y="204.5" class="num small" text-anchor="end">−0.5</text>
<text x="69.0" y="124.5" class="num small" text-anchor="end">0.5</text><text x="69.0" y="84.5" class="num small" text-anchor="end">1</text><circle cx="92.0" cy="184.1" r="3" class="dot s1"/>
<text x="102.0" y="189.1" class="num small s1" text-anchor="start">(0.5, −0.3)</text><circle cx="109" cy="160.0" r="3" class="dot s2"/><text x="114.0" y="175.0" class="num small s2" text-anchor="start">(1, 0)</text>
<circle cx="143" cy="135.9" r="3" class="dot s3"/><text x="139.0" y="126.9" class="num small s3" text-anchor="end">(2, 0.3)</text><circle cx="177" cy="121.8" r="3" class="dot s4"/>
<text x="173.0" y="112.8" class="num small s4" text-anchor="end">(3, 0.5)</text><circle cx="211" cy="111.8" r="3" class="dot s5"/><text x="209.0" y="101.8" class="num small s5" text-anchor="middle">(4, 0.6)</text>
<circle cx="245" cy="104.1" r="3" class="dot s6"/><text x="253.0" y="118.1" class="num small s6" text-anchor="start">(5, 0.7)</text><circle cx="415" cy="80.0" r="3" class="dot s7"/>
<text x="415.0" y="70.0" class="num small s7" text-anchor="middle">(10, 1)</text><circle cx="483" cy="73.7" r="3" class="dot s8"/><text x="481.0" y="90.7" class="num small s8" text-anchor="middle">(12, 1.08)</text>
<path d="M77.4 252.0 L77.7 248.2 L78.0 244.5 L78.3 240.7 L78.7 237.0 L79.1 233.2 L79.6 229.4 L80.1 225.7 L80.7 221.9 L81.4 218.1 L82.1 214.4 L82.9 210.6 L83.8 206.9 L84.8 203.1 L86.0 199.3 L87.2 195.6 L88.6 191.8 L90.2 188.0 L91.9 184.3 L93.8 180.5 L96.0 176.8 L98.4 173.0 L101.1 169.2 L104.0 165.5 L107.4 161.7 L111.1 157.9 L115.2 154.2 L119.8 150.4 L124.9 146.7 L130.6 142.9 L137.0 139.1 L144.1 135.4 L152.0 131.6 L160.8 127.9 L170.6 124.1 L181.5 120.3 L193.7 116.6 L207.3 112.8 L222.4 109.0 L239.2 105.3 L258.0 101.5 L278.9 97.8 L302.3 94.0 L328.3 90.2 L357.2 86.5 L389.5 82.7 L425.5 78.9 L465.5 75.2 L510.2 71.4" pathLength="1" class="hl thick draw s9"/><line x1="77.4" y1="252.0" x2="77.0" y2="257.0" class="hl thick arrow s10"/><line x1="510.2" y1="71.4" x2="515.2" y2="71.0" class="hl thick arrow s10"/>
<text x="347.0" y="120.0" class="num tB s9" text-anchor="middle">y = log<tspan dy="4" font-size="11">10</tspan><tspan dy="-4"> x</tspan></text>
</svg>
:::

রেখাটি $(1,0)$ দিয়ে $x$-অক্ষ ছেদ করে, $x<1$ হলে নিচে এবং $x>1$ হলে উপরে থাকে।

**(খ)** একই $x$ গুলো নিয়ে ক্যালকুলেটরের $\ln$ বোতাম থেকে:

| $x$ | $0.5$ | $1$ | $2$ | $3$ | $4$ | $5$ | $10$ | $12$ |
|---|---|---|---|---|---|---|---|---|
| $y=\ln x$ | $-0.69$ | $0$ | $0.69$ | $1.10$ | $1.39$ | $1.61$ | $2.30$ | $2.48$ |

উভয় অক্ষে প্রতি ঘর $1$ একক ধরে বিন্দুগুলো বসিয়ে মসৃণ রেখায় যোগ করি।

::: fig চিত্র: টেবিলের বিন্দু থেকে $y=\log_ex=\ln x$
<svg viewBox="0 0 555 278" width="555" class="anim">
<path d="M41 36V241.2M75 36V241.2M109 36V241.2M143 36V241.2M177 36V241.2M211 36V241.2M245 36V241.2M279 36V241.2M313 36V241.2M347 36V241.2M381 36V241.2M415 36V241.2M449 36V241.2M483 36V241.2M517 36V241.2M41 226H517M41 188H517M41 150H517M41 112H517M41 74H517M41 36H517" class="grid"/><line x1="33.0" y1="150" x2="527.0" y2="150" class="axis arrow2"/><line x1="75" y1="249.2" x2="75" y2="26.0" class="axis arrow2"/>
<text x="532.0" y="155.0" class="lbl" text-anchor="start">X</text><text x="30.0" y="155.0" class="lbl" text-anchor="end">X′</text><text x="75.0" y="20.0" class="lbl" text-anchor="middle">Y</text>
<text x="75.0" y="266.2" class="lbl" text-anchor="middle">Y′</text><text x="70.0" y="164.0" class="lbl" text-anchor="end">O</text><text x="211.0" y="165.0" class="num small" text-anchor="middle">4</text>
<text x="279.0" y="165.0" class="num small" text-anchor="middle">6</text><text x="347.0" y="165.0" class="num small" text-anchor="middle">8</text><text x="415.0" y="165.0" class="num small" text-anchor="middle">10</text>
<text x="483.0" y="165.0" class="num small" text-anchor="middle">12</text><text x="69.0" y="230.5" class="num small" text-anchor="end">−2</text><text x="69.0" y="192.5" class="num small" text-anchor="end">−1</text>
<text x="69.0" y="116.5" class="num small" text-anchor="end">1</text><text x="69.0" y="78.5" class="num small" text-anchor="end">2</text><text x="69.0" y="40.5" class="num small" text-anchor="end">3</text>
<circle cx="92.0" cy="176.3" r="3" class="dot s1"/><text x="102.0" y="181.3" class="num small s1" text-anchor="start">(0.5, −0.69)</text><circle cx="109" cy="150.0" r="3" class="dot s2"/>
<text x="114.0" y="165.0" class="num small s2" text-anchor="start">(1, 0)</text><circle cx="143" cy="123.7" r="3" class="dot s3"/><text x="140.0" y="114.7" class="num small s3" text-anchor="end">(2, 0.69)</text>
<circle cx="177" cy="108.3" r="3" class="dot s4"/><text x="174.0" y="99.3" class="num small s4" text-anchor="end">(3, 1.10)</text><circle cx="211" cy="97.3" r="3" class="dot s5"/>
<text x="208.0" y="87.3" class="num small s5" text-anchor="end">(4, 1.39)</text><circle cx="245" cy="88.8" r="3" class="dot s6"/><text x="251.0" y="103.8" class="num small s6" text-anchor="start">(5, 1.61)</text>
<circle cx="415" cy="62.5" r="3" class="dot s7"/><text x="413.0" y="52.5" class="num small s7" text-anchor="middle">(10, 2.30)</text><circle cx="483" cy="55.6" r="3" class="dot s8"/>
<text x="481.0" y="74.6" class="num small s8" text-anchor="middle">(12, 2.48)</text><path d="M78.6 235.5 L79.0 231.7 L79.4 227.9 L79.8 224.1 L80.3 220.3 L80.9 216.5 L81.5 212.7 L82.2 208.9 L83.0 205.1 L83.8 201.3 L84.7 197.5 L85.8 193.7 L86.9 189.9 L88.1 186.1 L89.5 182.3 L91.1 178.5 L92.7 174.7 L94.6 170.9 L96.7 167.1 L99.0 163.3 L101.5 159.5 L104.3 155.7 L107.3 151.9 L110.7 148.1 L114.5 144.3 L118.6 140.5 L123.2 136.7 L128.3 132.9 L133.9 129.1 L140.1 125.3 L147.0 121.5 L154.5 117.7 L162.9 113.9 L172.1 110.1 L182.3 106.3 L193.6 102.5 L206.1 98.7 L219.9 94.9 L235.1 91.1 L252.0 87.3 L270.6 83.5 L291.1 79.7 L313.9 75.9 L339.0 72.1 L366.7 68.3 L397.4 64.5 L431.3 60.7 L468.8 56.9 L510.2 53.1" pathLength="1" class="hl thick draw s9"/><line x1="78.6" y1="235.5" x2="78.1" y2="240.5" class="hl thick arrow s10"/>
<line x1="510.2" y1="53.1" x2="515.2" y2="52.6" class="hl thick arrow s10"/><text x="347.0" y="112.0" class="num tB s9" text-anchor="middle">y = ln x</text>
</svg>
:::

উভয় ফাংশনের ডোমেন $(0,\infty)$ এবং রেঞ্জ $(-\infty,\infty)$।
:::
:::

::: tip
(ক) এর টেবিল থেকেই (খ) এর টেবিল মিলিয়ে নেওয়া যায়: $\ln x=\ln10\times\log_{10}x\approx2.303\log_{10}x$। যেমন $\ln2\approx2.303\times0.301\approx0.69$। তাই $\ln x$ এর রেখাটি $\log_{10}x$ এর রেখারই প্রায় $2.3$ গুণ উঁচু রূপ।
:::
