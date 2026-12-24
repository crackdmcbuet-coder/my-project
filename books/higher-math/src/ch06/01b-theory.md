### এক চলকের একঘাত অসমতার সমাধান

::: concept অসমতা «সমাধান করা» মানে কী
$x+1>3$ অসমতায় $x=5$ বসালে $6>3$ — সত্য। $x=2.5$ বসালে $3.5>3$ — সত্য। কিন্তু $x=2$ বসালে $3>3$ — মিথ্যা, $x=0$ বসালেও মিথ্যা। আসলে $2$-এর চেয়ে বড় **প্রতিটি** সংখ্যার জন্য অসমতাটি সত্য, আর বাকি সবার জন্য মিথ্যা।

চলকের যে সব মানের জন্য অসমতাটি সত্য হয়, সেগুলো খুঁজে বের করাই অসমতার সমাধান। উত্তরটি একটি সংখ্যা নয়, বরং একটি সহজ অসমতা: $x>2$। এই মানগুলোর সেটকে বলে **সমাধান সেট**।
:::

কৌশলটি সমীকরণ সমাধানের মতোই: বিধি (খ) ও (গ) ব্যবহার করে ধাপে ধাপে চলককে এক পক্ষে একা করে ফেলা।

::: steps এক চলকের অসমতা সমাধানের ধাপ
1. **সরল করো:** বন্ধনী থাকলে খোলো। ভগ্নাংশ থাকলে হরগুলোর লসাগু (ধনাত্মক সংখ্যা) দিয়ে দুই পক্ষকে গুণ করো — চিহ্ন বদলাবে না।
2. **চলক এক পক্ষে আনো:** দুই পক্ষে একই রাশি যোগ বা বিয়োগ করে চলকযুক্ত পদ এক পক্ষে ও সংখ্যা অন্য পক্ষে নাও — চিহ্ন বদলাবে না।
3. **সহগ দিয়ে ভাগ করো:** চলকের সহগ ধনাত্মক হলে চিহ্ন একই থাকবে; ঋণাত্মক হলে চিহ্নের দিক **উল্টে দাও**।
4. **সমাধান সেট লেখো:** যেমন $S=\{x\in\mathbb{R}: x>3\}$।
5. **সংখ্যারেখায় দেখাও:** প্রান্তবিন্দুতে ফাঁকা বৃত্ত বা ভরাট বিন্দু দিয়ে সঠিক দিকে মোটা রশ্মি আঁকো।
6. **যাচাই করো:** সমাধানের ভেতরের একটি ও বাইরের একটি মান মূল অসমতায় বসিয়ে দেখো।
:::

এখানে $\mathbb{R}$ হলো সব বাস্তব সংখ্যার সেট (পাঠ্যবইয়ে একে $R$ লেখা হয়েছে)। $S=\{x\in\mathbb{R}:x>3\}$ পড়তে হয়: «$S$ হলো সেই সব বাস্তব সংখ্যা $x$-এর সেট, যারা $3$-এর চেয়ে বড়»।

::: formula সংখ্যারেখায় সমাধান সেট দেখানোর নিয়ম
- **প্রান্তবিন্দু:** চিহ্ন $<$ বা $>$ হলে প্রান্তের সংখ্যাটি সমাধানে **নেই** — সেখানে **ফাঁকা বৃত্ত** আঁকো। চিহ্ন $\leq$ বা $\geq$ হলে সংখ্যাটি সমাধানে **আছে** — সেখানে **ভরাট বিন্দু** আঁকো।
- **দিক:** $x>a$ বা $x\geq a$ হলে $a$ থেকে **ডানদিকে**, আর $x<a$ বা $x\leq a$ হলে $a$ থেকে **বাঁদিকে** মোটা রশ্মি আঁকো। রশ্মির মাথায় তীরচিহ্ন বোঝায় সমাধান ওই দিকে অসীম পর্যন্ত চলছে।
:::

::: fig চিত্র: সংখ্যারেখায় সমাধান সেট দেখানোর চার রূপ
<svg viewBox="0 0 540 196" width="540">
<rect x="8" y="2" width="254" height="92" rx="6" class="fillA nostroke"/>
<text x="20" y="26" class="num b big"><tspan class="lbl big">x</tspan> &gt; <tspan class="lbl big">a</tspan></text>
<text x="252" y="24" text-anchor="end" class="bn small">ফাঁকা বৃত্ত, ডানে রশ্মি</text>
<line x1="24" y1="56" x2="246" y2="56" class="thin arrow2"/>
<line x1="135" y1="51" x2="135" y2="61" class="thin"/>
<text x="135" y="81" text-anchor="middle" class="lbl">a</text>
<line x1="139.5" y1="56" x2="246" y2="56" class="thick hl arrow"/>
<circle cx="135" cy="56" r="4.5" class="fillW hl"/>
<rect x="278" y="2" width="254" height="92" rx="6" class="fillC nostroke"/>
<text x="290" y="26" class="num b big"><tspan class="lbl big">x</tspan> ≥ <tspan class="lbl big">a</tspan></text>
<text x="522" y="24" text-anchor="end" class="bn small">ভরাট বিন্দু, ডানে রশ্মি</text>
<line x1="294" y1="56" x2="516" y2="56" class="thin arrow2"/>
<line x1="405" y1="51" x2="405" y2="61" class="thin"/>
<text x="405" y="81" text-anchor="middle" class="lbl">a</text>
<line x1="409.5" y1="56" x2="516" y2="56" class="thick hl arrow"/>
<circle cx="405" cy="56" r="4.5" class="dot"/>
<rect x="8" y="102" width="254" height="92" rx="6" class="fillA nostroke"/>
<text x="20" y="126" class="num b big"><tspan class="lbl big">x</tspan> &lt; <tspan class="lbl big">a</tspan></text>
<text x="252" y="124" text-anchor="end" class="bn small">ফাঁকা বৃত্ত, বাঁয়ে রশ্মি</text>
<line x1="24" y1="156" x2="246" y2="156" class="thin arrow2"/>
<line x1="135" y1="151" x2="135" y2="161" class="thin"/>
<text x="135" y="181" text-anchor="middle" class="lbl">a</text>
<line x1="130.5" y1="156" x2="24" y2="156" class="thick hl arrow"/>
<circle cx="135" cy="156" r="4.5" class="fillW hl"/>
<rect x="278" y="102" width="254" height="92" rx="6" class="fillC nostroke"/>
<text x="290" y="126" class="num b big"><tspan class="lbl big">x</tspan> ≤ <tspan class="lbl big">a</tspan></text>
<text x="522" y="124" text-anchor="end" class="bn small">ভরাট বিন্দু, বাঁয়ে রশ্মি</text>
<line x1="294" y1="156" x2="516" y2="156" class="thin arrow2"/>
<line x1="405" y1="151" x2="405" y2="161" class="thin"/>
<text x="405" y="181" text-anchor="middle" class="lbl">a</text>
<line x1="400.5" y1="156" x2="294" y2="156" class="thick hl arrow"/>
<circle cx="405" cy="156" r="4.5" class="dot"/>
</svg>
:::

::: example উদাহরণ ৩
সমাধান করো ও সমাধান সেটটি সংখ্যারেখায় দেখাও: $4x + 4 > 16$

::: sol
$$\begin{aligned}
4x+4 &> 16 \\
4x+4-4 &> 16-4 && [\text{উভয়পক্ষ থেকে } 4 \text{ বিয়োগ করে}] \\
4x &> 12 \\
\frac{4x}{4} &> \frac{12}{4} && [\text{উভয়পক্ষকে } 4 \text{ দিয়ে ভাগ করে}] \\
x &> 3
\end{aligned}$$

$4$ ধনাত্মক বলে ভাগের সময় চিহ্ন বদলায়নি।

$\therefore$ নির্ণেয় সমাধান $x>3$ এবং সমাধান সেট $S=\{x\in\mathbb{R}: x>3\}$

চিহ্নটি $>$, তাই $3$ নিজে সমাধানে নেই: $3$-এ ফাঁকা বৃত্ত দিয়ে ডানদিকে রশ্মি।

::: fig চিত্র: $x>3$ — সংখ্যারেখায় সমাধান সেট
<svg viewBox="0 0 414 70" width="414" class="anim">
<line x1="14" y1="36" x2="400" y2="36" pathLength="1" class="thin arrow2 draw s1"/>
<line x1="46" y1="31" x2="46" y2="41" class="thin s2"/>
<text x="46" y="60" text-anchor="middle" class="num s2">−1</text>
<line x1="92" y1="31" x2="92" y2="41" class="thin s2"/>
<text x="92" y="60" text-anchor="middle" class="num s2">0</text>
<line x1="138" y1="31" x2="138" y2="41" class="thin s2"/>
<text x="138" y="60" text-anchor="middle" class="num s2">1</text>
<line x1="184" y1="31" x2="184" y2="41" class="thin s2"/>
<text x="184" y="60" text-anchor="middle" class="num s2">2</text>
<line x1="230" y1="31" x2="230" y2="41" class="thin s2"/>
<text x="230" y="60" text-anchor="middle" class="num s2">3</text>
<line x1="276" y1="31" x2="276" y2="41" class="thin s2"/>
<text x="276" y="60" text-anchor="middle" class="num s2">4</text>
<line x1="322" y1="31" x2="322" y2="41" class="thin s2"/>
<text x="322" y="60" text-anchor="middle" class="num s2">5</text>
<line x1="368" y1="31" x2="368" y2="41" class="thin s2"/>
<text x="368" y="60" text-anchor="middle" class="num s2">6</text>
<line x1="234.5" y1="36" x2="400" y2="36" pathLength="1" class="thick hl arrow draw s4"/>
<circle cx="230" cy="36" r="4.5" class="fillW hl s3"/>
<text x="315" y="16" text-anchor="middle" class="num tB b s5"><tspan class="lbl">x</tspan> &gt; 3</text>
</svg>
:::

**যাচাই:** $x=4$ (সমাধানের ভেতরে): $4\cdot4+4=20>16$ — সত্য। $x=3$ (প্রান্তবিন্দু): $16>16$ — মিথ্যা। $x=0$ (বাইরে): $4>16$ — মিথ্যা।

**উত্তর:** $x>3$
:::
:::

::: example উদাহরণ ৪
সমাধান করো এবং সমাধান সেট সংখ্যারেখায় দেখাও: $x - 9 > 3x + 1$

::: sol
$$\begin{aligned}
x-9 &> 3x+1 \\
x-9+9 &> 3x+1+9 && [\text{উভয়পক্ষে } 9 \text{ যোগ করে}] \\
x &> 3x+10 \\
x-3x &> 3x+10-3x && [\text{উভয়পক্ষ থেকে } 3x \text{ বিয়োগ করে}] \\
-2x &> 10 \\
\frac{-2x}{-2} &< \frac{10}{-2} && [-2 \text{ দিয়ে ভাগ: চিহ্ন উল্টে গেল}] \\
x &< -5
\end{aligned}$$

$\therefore$ নির্ণেয় সমাধান $x<-5$ এবং সমাধান সেট $S=\{x\in\mathbb{R}: x<-5\}$

চিহ্নটি $<$, তাই $-5$-এ ফাঁকা বৃত্ত দিয়ে বাঁদিকে রশ্মি।

::: fig চিত্র: $x<-5$ — সংখ্যারেখায় সমাধান সেট
<svg viewBox="0 0 470 70" width="470" class="anim">
<line x1="14" y1="36" x2="456" y2="36" pathLength="1" class="thin arrow2 draw s1"/>
<line x1="46" y1="31" x2="46" y2="41" class="thin s2"/>
<text x="46" y="60" text-anchor="middle" class="num s2">−8</text>
<line x1="88" y1="31" x2="88" y2="41" class="thin s2"/>
<text x="88" y="60" text-anchor="middle" class="num s2">−7</text>
<line x1="130" y1="31" x2="130" y2="41" class="thin s2"/>
<text x="130" y="60" text-anchor="middle" class="num s2">−6</text>
<line x1="172" y1="31" x2="172" y2="41" class="thin s2"/>
<text x="172" y="60" text-anchor="middle" class="num s2">−5</text>
<line x1="214" y1="31" x2="214" y2="41" class="thin s2"/>
<text x="214" y="60" text-anchor="middle" class="num s2">−4</text>
<line x1="256" y1="31" x2="256" y2="41" class="thin s2"/>
<text x="256" y="60" text-anchor="middle" class="num s2">−3</text>
<line x1="298" y1="31" x2="298" y2="41" class="thin s2"/>
<text x="298" y="60" text-anchor="middle" class="num s2">−2</text>
<line x1="340" y1="31" x2="340" y2="41" class="thin s2"/>
<text x="340" y="60" text-anchor="middle" class="num s2">−1</text>
<line x1="382" y1="31" x2="382" y2="41" class="thin s2"/>
<text x="382" y="60" text-anchor="middle" class="num s2">0</text>
<line x1="424" y1="31" x2="424" y2="41" class="thin s2"/>
<text x="424" y="60" text-anchor="middle" class="num s2">1</text>
<line x1="167.5" y1="36" x2="14" y2="36" pathLength="1" class="thick hl arrow draw s4"/>
<circle cx="172" cy="36" r="4.5" class="fillW hl s3"/>
<text x="93" y="16" text-anchor="middle" class="num tB b s5"><tspan class="lbl">x</tspan> &lt; −5</text>
</svg>
:::

**যাচাই:** $x=-6$: বামপক্ষ $-6-9=-15$, ডানপক্ষ $3(-6)+1=-17$; $-15>-17$ — সত্য। $x=0$: $-9>1$ — মিথ্যা।

**উত্তর:** $x<-5$
:::
:::

::: tip ঋণাত্মক সহগ এড়ানোর কৌশল
চলকযুক্ত পদগুলো সেই পক্ষে নাও, যেখানে সহগ ধনাত্মক থাকে। উদাহরণ ৪-এ $x$ ডানপক্ষে নিলে:

$$x-9>3x+1 \ \Rightarrow\ -9-1>3x-x \ \Rightarrow\ -10>2x \ \Rightarrow\ -5>x$$

এবার বিধি (ক) অনুযায়ী $-5>x$ আর $x<-5$ একই কথা। ঋণাত্মক সংখ্যা দিয়ে ভাগই করতে হলো না, তবু উত্তর একই।
:::

পাঠ্যবইয়ের দুটি উদাহরণেই চিহ্ন $>$ বা $<$। $\leq$, $\geq$ চিহ্ন এবং ভগ্নাংশ থাকলে কী করতে হয়, তা নিচের দুটি বাড়তি উদাহরণে দেখো।

::: example বাড়তি উদাহরণ ১ ($\leq$ চিহ্ন ও বন্ধনী)
সমাধান করো এবং সমাধান সেট সংখ্যারেখায় দেখাও: $7 - 2x \leq 3(x - 1)$

::: sol
$$\begin{aligned}
7-2x &\leq 3(x-1) \\
7-2x &\leq 3x-3 && [\text{বন্ধনী খুলে}] \\
7-2x+2x &\leq 3x-3+2x && [\text{উভয়পক্ষে } 2x \text{ যোগ করে}] \\
7 &\leq 5x-3 \\
7+3 &\leq 5x-3+3 && [\text{উভয়পক্ষে } 3 \text{ যোগ করে}] \\
10 &\leq 5x \\
2 &\leq x && [\text{উভয়পক্ষকে } 5 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

$2\leq x$ মানে $x\geq2$ [বিধি (ক)]।

$\therefore$ নির্ণেয় সমাধান $x\geq2$ এবং সমাধান সেট $S=\{x\in\mathbb{R}: x\geq2\}$

চিহ্নটি $\geq$, তাই $2$ নিজেও সমাধানে আছে: $2$-এ ভরাট বিন্দু দিয়ে ডানদিকে রশ্মি।

::: fig চিত্র: $x\geq2$ — সংখ্যারেখায় সমাধান সেট
<svg viewBox="0 0 414 70" width="414" class="anim">
<line x1="14" y1="36" x2="400" y2="36" pathLength="1" class="thin arrow2 draw s1"/>
<line x1="46" y1="31" x2="46" y2="41" class="thin s2"/>
<text x="46" y="60" text-anchor="middle" class="num s2">−1</text>
<line x1="92" y1="31" x2="92" y2="41" class="thin s2"/>
<text x="92" y="60" text-anchor="middle" class="num s2">0</text>
<line x1="138" y1="31" x2="138" y2="41" class="thin s2"/>
<text x="138" y="60" text-anchor="middle" class="num s2">1</text>
<line x1="184" y1="31" x2="184" y2="41" class="thin s2"/>
<text x="184" y="60" text-anchor="middle" class="num s2">2</text>
<line x1="230" y1="31" x2="230" y2="41" class="thin s2"/>
<text x="230" y="60" text-anchor="middle" class="num s2">3</text>
<line x1="276" y1="31" x2="276" y2="41" class="thin s2"/>
<text x="276" y="60" text-anchor="middle" class="num s2">4</text>
<line x1="322" y1="31" x2="322" y2="41" class="thin s2"/>
<text x="322" y="60" text-anchor="middle" class="num s2">5</text>
<line x1="368" y1="31" x2="368" y2="41" class="thin s2"/>
<text x="368" y="60" text-anchor="middle" class="num s2">6</text>
<line x1="188.5" y1="36" x2="400" y2="36" pathLength="1" class="thick hl arrow draw s4"/>
<circle cx="184" cy="36" r="4.5" class="dot s3"/>
<text x="292" y="16" text-anchor="middle" class="num tB b s5"><tspan class="lbl">x</tspan> ≥ 2</text>
</svg>
:::

**যাচাই:** $x=2$: $7-4=3$ এবং $3(2-1)=3$; $3\leq3$ — সত্য। $x=0$: $7\leq-3$ — মিথ্যা।

**উত্তর:** $x\geq2$
:::
:::

::: example বাড়তি উদাহরণ ২ (ভগ্নাংশযুক্ত অসমতা)
সমাধান করো এবং সমাধান সেট সংখ্যারেখায় দেখাও: $\dfrac{x-1}{2} \leq \dfrac{x}{5} + 1$

::: sol
হর $2$ ও $5$-এর লসাগু $10$। $10$ ধনাত্মক, তাই $10$ দিয়ে গুণ করলে চিহ্ন বদলাবে না।

$$\begin{aligned}
\frac{x-1}{2} &\leq \frac{x}{5}+1 \\
10\cdot\frac{x-1}{2} &\leq 10\cdot\frac{x}{5}+10\cdot1 && [\text{উভয়পক্ষকে } 10 \text{ দিয়ে গুণ করে}] \\
5(x-1) &\leq 2x+10 \\
5x-5 &\leq 2x+10 \\
5x-2x &\leq 10+5 && [\text{উভয়পক্ষে } 5 \text{ যোগ ও } 2x \text{ বিয়োগ করে}] \\
3x &\leq 15 \\
x &\leq 5 && [\text{উভয়পক্ষকে } 3 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

$\therefore$ নির্ণেয় সমাধান $x\leq5$ এবং সমাধান সেট $S=\{x\in\mathbb{R}: x\leq5\}$

::: fig চিত্র: $x\leq5$ — $5$-এ ভরাট বিন্দু, বাঁদিকে রশ্মি
<svg viewBox="0 0 470 70" width="470" class="anim">
<line x1="14" y1="36" x2="456" y2="36" pathLength="1" class="thin arrow2 draw s1"/>
<line x1="46" y1="31" x2="46" y2="41" class="thin s2"/>
<text x="46" y="60" text-anchor="middle" class="num s2">−1</text>
<line x1="88" y1="31" x2="88" y2="41" class="thin s2"/>
<text x="88" y="60" text-anchor="middle" class="num s2">0</text>
<line x1="130" y1="31" x2="130" y2="41" class="thin s2"/>
<text x="130" y="60" text-anchor="middle" class="num s2">1</text>
<line x1="172" y1="31" x2="172" y2="41" class="thin s2"/>
<text x="172" y="60" text-anchor="middle" class="num s2">2</text>
<line x1="214" y1="31" x2="214" y2="41" class="thin s2"/>
<text x="214" y="60" text-anchor="middle" class="num s2">3</text>
<line x1="256" y1="31" x2="256" y2="41" class="thin s2"/>
<text x="256" y="60" text-anchor="middle" class="num s2">4</text>
<line x1="298" y1="31" x2="298" y2="41" class="thin s2"/>
<text x="298" y="60" text-anchor="middle" class="num s2">5</text>
<line x1="340" y1="31" x2="340" y2="41" class="thin s2"/>
<text x="340" y="60" text-anchor="middle" class="num s2">6</text>
<line x1="382" y1="31" x2="382" y2="41" class="thin s2"/>
<text x="382" y="60" text-anchor="middle" class="num s2">7</text>
<line x1="424" y1="31" x2="424" y2="41" class="thin s2"/>
<text x="424" y="60" text-anchor="middle" class="num s2">8</text>
<line x1="293.5" y1="36" x2="14" y2="36" pathLength="1" class="thick hl arrow draw s4"/>
<circle cx="298" cy="36" r="4.5" class="dot s3"/>
<text x="156" y="16" text-anchor="middle" class="num tB b s5"><tspan class="lbl">x</tspan> ≤ 5</text>
</svg>
:::

**যাচাই:** $x=5$: বামপক্ষ $\dfrac{5-1}{2}=2$, ডানপক্ষ $\dfrac55+1=2$; $2\leq2$ — সত্য। $x=10$: $4.5\leq3$ — মিথ্যা।

**উত্তর:** $x\leq5$
:::
:::

### সমীকরণের সমাধান বনাম অসমতার সমাধান

সমীকরণ সমাধান করলে শেষে একটি সমতা পাওয়া যায় (যেমন $x=3$)। ঠিক তেমনি অসমতা সমাধান করলে শেষে একটি সহজ **অসমতা** পাওয়া যায় (যেমন $x>3$)। আর এর সমাধান সেটে থাকে অসংখ্য সংখ্যা: $3$-এর চেয়ে বড় বাস্তব সংখ্যা $3.1$, $3.01$, $3.001$, $\ldots$, $4$, $100$, $\ldots$ — গুনে শেষ করা যায় না। তাই অসমতার সমাধান সেট সাধারণত বাস্তব সংখ্যার একটি **অসীম উপসেট**, এবং সেটি তালিকা করে নয়, $\{x\in\mathbb{R}: x>3\}$ আকারে লিখতে হয়।

::: compare সমীকরণ বনাম অসমতা
| বিষয় | সমীকরণ $4x+4=16$ | অসমতা $4x+4>16$ |
|---|---|---|
| সমাধান | $x=3$ (একটি সমতা) | $x>3$ (একটি অসমতা) |
| সমাধান সেট | $\{3\}$ — একটিমাত্র সংখ্যা | $\{x\in\mathbb{R}:x>3\}$ — অসীম সংখ্যক সংখ্যা |
| সংখ্যারেখায় | একটি বিন্দু | একটি রশ্মি |
| ঋণাত্মক সংখ্যা দিয়ে গুণ বা ভাগ | $=$ চিহ্ন যেমন ছিল তেমন | চিহ্নের দিক উল্টে যায় |
:::

«সাধারণত» বলার কারণ, ব্যতিক্রমও আছে: কোনো কোনো অসমতার একটিও সমাধান থাকে না (যেমন $0\cdot x>5$) — তখন সমাধান সেট ফাঁকা সেট $\varnothing$। এমন অবস্থা ঠিক নিচের উদাহরণের শেষেই দেখা যাবে।

### আক্ষরিক অসমতা

সহগ যখন নির্দিষ্ট সংখ্যা নয়, বরং $a$, $b$, $c$-এর মতো অক্ষর, তখন সেই অসমতাকে আক্ষরিক অসমতা বলা যায়। এখানে মূল সমস্যা: $a$ দিয়ে ভাগ করার সময় চিহ্ন একই থাকবে নাকি উল্টাবে, তা নির্ভর করে $a$ ধনাত্মক না ঋণাত্মক তার ওপর। তাই দুটি ক্ষেত্র **আলাদা করে** সমাধান করতে হয়।

::: example উদাহরণ ৫
সমাধান করো: $a(x + b) < c$, $[a \neq 0]$

::: sol
$a\neq0$, তাই $a$ হয় ধনাত্মক, নয় ঋণাত্মক।

**ক্ষেত্র ১: $a>0$।** ধনাত্মক $a$ দিয়ে ভাগ করলে চিহ্ন একই থাকে:

$$\begin{aligned}
\frac{a(x+b)}{a} &< \frac{c}{a} \\
x+b &< \frac{c}{a} \\
x &< \frac{c}{a}-b && [\text{উভয়পক্ষ থেকে } b \text{ বিয়োগ করে}]
\end{aligned}$$

**ক্ষেত্র ২: $a<0$।** ঋণাত্মক $a$ দিয়ে ভাগ করলে চিহ্ন উল্টে যায়:

$$\begin{aligned}
\frac{a(x+b)}{a} &> \frac{c}{a} \\
x+b &> \frac{c}{a} \\
x &> \frac{c}{a}-b && [\text{উভয়পক্ষ থেকে } b \text{ বিয়োগ করে}]
\end{aligned}$$

**উত্তর:** (i) $x<\dfrac{c}{a}-b$, যদি $a>0$ হয়;  (ii) $x>\dfrac{c}{a}-b$, যদি $a<0$ হয়।
:::
:::

সংখ্যা বসিয়ে মিলিয়ে নাও ($b=1$, $c=8$ ধরে):

| $a$ | অসমতা | সরাসরি সমাধান | সূত্র $\dfrac{c}{a}-b$ থেকে |
|---|---|---|---|
| $2$ | $2(x+1)<8$ | $x+1<4$, অর্থাৎ $x<3$ | $x<\dfrac82-1=3$ |
| $-2$ | $-2(x+1)<8$ | $x+1>-4$, অর্থাৎ $x>-5$ | $x>\dfrac{8}{-2}-1=-5$ |

#### $a=0$ হলে কী হবে

উদাহরণ ৫-এ $a\neq0$ শর্ত ছিল, কারণ $0$ দিয়ে ভাগ করা যায় না। $a=0$ হলে বামপক্ষ $0\cdot(x+b)=0$ হয়ে যায় এবং অসমতাটি দাঁড়ায় $0<c$ — এতে $x$ আর থাকেই না। তখন সব কিছু নির্ভর করে $c$-এর ওপর।

::: formula বিশেষ দ্রষ্টব্য: $a(x+b)<c$ অসমতায় $a=0$ হলে
- $c$ ধনাত্মক হলে $0<c$ সত্য, তাই $x$-এর **যেকোনো** মানের জন্য অসমতাটি সত্য; সমাধান সেট $\mathbb{R}$।
- $c$ ঋণাত্মক হলে $0<c$ মিথ্যা, তাই অসমতাটির **কোনো সমাধান নেই**; সমাধান সেট $\varnothing$।
:::

পাঠ্যবইয়ে $a=0$, $c=0$ ক্ষেত্রটি আলাদা করে বলা নেই। তখন অসমতাটি হয় $0<0$, যা মিথ্যা — অর্থাৎ তখনও কোনো সমাধান নেই।

::: tree $a(x+b)<c$ অসমতার সমাধান — $a$-এর মান অনুযায়ী
- **$a(x+b)<c$**
  - **$a>0$** — চিহ্ন একই থাকে: $x<\dfrac{c}{a}-b$
  - **$a<0$** — চিহ্ন উল্টে যায়: $x>\dfrac{c}{a}-b$
  - **$a=0$** — অসমতা দাঁড়ায় $0<c$
    - **$c>0$** — সব বাস্তব সংখ্যাই সমাধান
    - **$c\leq0$** — কোনো সমাধান নেই
:::

::: warn অক্ষর দিয়ে ভাগ করার আগে
অক্ষরটি ধনাত্মক, ঋণাত্মক নাকি শূন্য — তা না জেনে তাকে দিয়ে ভাগ করে একটিমাত্র উত্তর লিখে দিয়ো না। প্রশ্নে শর্ত (যেমন $a>0$) দেওয়া থাকলে সেটি ব্যবহার করো; না থাকলে ক্ষেত্র ভাগ করে আলাদা আলাদা উত্তর দাও।
:::
