## ৭.৬ লেখচিত্রে সমীকরণের সমাধান

এর আগে পক্ষান্তর, ভাগ ইত্যাদি করে সমীকরণের মূল বের করেছ। এবার ছক কাগজে বিন্দু বসিয়ে রেখা টানবে, আর মূলটি ছবি থেকেই পড়ে নেবে।

### মূল ধারণা: রেখা কোথায় $x$-অক্ষকে কাটে

::: concept লিফটের গল্প
একটি লিফট মাটির $5$ মিটার নিচ থেকে ছাড়ল। প্রতি সেকেন্ডে এটি $2$ মিটার ওপরে ওঠে। তাহলে $x$ সেকেন্ড পরে মাটি থেকে লিফটের উচ্চতা $2x-5$ মিটার।

- $x=1$ হলে উচ্চতা $2\times1-5=-3$; ঋণাত্মক, মানে লিফট এখনো মাটির নিচে।
- $x=4$ হলে উচ্চতা $2\times4-5=3$; ধনাত্মক, মানে লিফট মাটির ওপরে।

মাঝের কোনো এক সময়ে উচ্চতা ঠিক $0$, অর্থাৎ $2x-5=0$। লেখচিত্রে $x$-অক্ষ যেন **মাটি**। রেখাটি যেখানে $x$-অক্ষকে কাটে, সেখানেই লিফট মাটির সমান উচ্চতায়।
:::

এবার $2x-5=0$ সমীকরণটি লেখচিত্রে দেখি। বামপক্ষের রাশি $2x-5$ এ $x$ এর কয়েকটি মান বসাই। প্রতিবার $x$ এর মানকে **ভুজ** এবং রাশির মানকে **কোটি** ধরলে একটি করে বিন্দু পাই।

| $x$ (ভুজ) | $2x-5$ (কোটি) | বিন্দু |
|---|---|---|
| $0$ | $2\times0-5=-5$ | $(0,-5)$ |
| $1$ | $2\times1-5=-3$ | $(1,-3)$ |
| $4$ | $2\times4-5=3$ | $(4,3)$ |

::: fig চিত্র: $2x-5$ এর লেখ $x$-অক্ষকে $\left(\dfrac52,0\right)$ বিন্দুতে ছেদ করে (ক্ষুদ্রতম $1$ ঘর $=1$ একক)
<svg viewBox="0 0 274 338" width="300" class="anim">
<line x1="28.0" y1="312" x2="28.0" y2="24" class="grid"/>
<line x1="52.0" y1="312" x2="52.0" y2="24" class="grid"/>
<line x1="76.0" y1="312" x2="76.0" y2="24" class="grid"/>
<line x1="100.0" y1="312" x2="100.0" y2="24" class="grid"/>
<line x1="124.0" y1="312" x2="124.0" y2="24" class="grid"/>
<line x1="148.0" y1="312" x2="148.0" y2="24" class="grid"/>
<line x1="172.0" y1="312" x2="172.0" y2="24" class="grid"/>
<line x1="196.0" y1="312" x2="196.0" y2="24" class="grid"/>
<line x1="220.0" y1="312" x2="220.0" y2="24" class="grid"/>
<line x1="244.0" y1="312" x2="244.0" y2="24" class="grid"/>
<line x1="28" y1="312.0" x2="244" y2="312.0" class="grid"/>
<line x1="28" y1="288.0" x2="244" y2="288.0" class="grid"/>
<line x1="28" y1="264.0" x2="244" y2="264.0" class="grid"/>
<line x1="28" y1="240.0" x2="244" y2="240.0" class="grid"/>
<line x1="28" y1="216.0" x2="244" y2="216.0" class="grid"/>
<line x1="28" y1="192.0" x2="244" y2="192.0" class="grid"/>
<line x1="28" y1="168.0" x2="244" y2="168.0" class="grid"/>
<line x1="28" y1="144.0" x2="244" y2="144.0" class="grid"/>
<line x1="28" y1="120.0" x2="244" y2="120.0" class="grid"/>
<line x1="28" y1="96.0" x2="244" y2="96.0" class="grid"/>
<line x1="28" y1="72.0" x2="244" y2="72.0" class="grid"/>
<line x1="28" y1="48.0" x2="244" y2="48.0" class="grid"/>
<line x1="28" y1="24.0" x2="244" y2="24.0" class="grid"/>
<line x1="22" y1="168" x2="250" y2="168" class="axis arrow2 s1"/>
<line x1="76" y1="318" x2="76" y2="18" class="axis arrow2 s1"/>
<text x="254" y="173" class="lbl s1" text-anchor="start">X</text>
<text x="18" y="173" class="lbl s1" text-anchor="end">X′</text>
<text x="76" y="13" class="lbl s1" text-anchor="middle">Y</text>
<text x="76" y="332" class="lbl s1" text-anchor="middle">Y′</text>
<text x="71" y="182" class="lbl small s1" text-anchor="end">O</text>
<text x="124" y="182" class="num small s1" text-anchor="middle">2</text>
<text x="172" y="182" class="num small s1" text-anchor="middle">4</text>
<text x="220" y="182" class="num small s1" text-anchor="middle">6</text>
<text x="71" y="268" class="num small s1" text-anchor="end">−4</text>
<text x="71" y="220" class="num small s1" text-anchor="end">−2</text>
<text x="71" y="124" class="num small s1" text-anchor="end">2</text>
<text x="71" y="76" class="num small s1" text-anchor="end">4</text>
<line x1="66.4" y1="307.2" x2="205.6" y2="28.8" pathLength="1" class="draw thick sA s5"/>
<rect x="83" y="282" width="50.9" height="16" stroke="none" style="stroke:none" class="fillW s2"/>
<text x="108.5" y="294" class="num small  s2" text-anchor="middle">(0, −5)</text>
<circle cx="76" cy="288" r="3.2" class="dot s2"/>
<rect x="107" y="234" width="50.9" height="16" stroke="none" style="stroke:none" class="fillW s3"/>
<text x="132.4" y="246" class="num small  s3" text-anchor="middle">(1, −3)</text>
<circle cx="100" cy="240" r="3.2" class="dot s3"/>
<rect x="179" y="92" width="44.2" height="16" stroke="none" style="stroke:none" class="fillW s4"/>
<text x="201.1" y="104" class="num small  s4" text-anchor="middle">(4, 3)</text>
<circle cx="172" cy="96" r="3.2" class="dot s4"/>
<circle cx="136.0" cy="168" r="7" class="hl s6"/>
<line x1="172" y1="225.6" x2="140.8" y2="177.6" class="hl arrow s6"/>
<text x="198.4" y="242.4" class="bn small tB s6" text-anchor="middle">এখানে মান 0</text>
<text x="198.4" y="261.6" class="num small tB s6" text-anchor="middle">x = 5/2</text>
<circle cx="136.0" cy="168" r="4" class="fillB sB s7"><animate attributeName="cx" values="76;196;76" dur="8s" repeatCount="indefinite"/><animate attributeName="cy" values="288;48;288" dur="8s" repeatCount="indefinite"/></circle>
</svg>
:::

রেখাটি $x$-অক্ষকে যে বিন্দুতে কেটেছে, তার ভুজ $2$ ও $3$ এর ঠিক মাঝখানে, অর্থাৎ $\dfrac52$। তাই সমাধান $x=\dfrac52$।

**শুদ্ধি পরীক্ষা:** $2\times\dfrac52-5=5-5=0$, যা ডানপক্ষের সমান।

::: formula লেখচিত্র থেকে মূল পড়ার নিয়ম
ডানপক্ষ $0$ হলে বামপক্ষের রাশির লেখ আঁকতে হয়। সেই সরলরেখা $x$-অক্ষকে যে বিন্দুতে ছেদ করে, **তার ভুজই সমীকরণের সমাধান**।

**কারণ:** $x$-অক্ষের ওপর প্রতিটি বিন্দুর কোটি $0$। আর এখানে কোটি হলো রাশিটির মান। তাই ছেদবিন্দুতে রাশির মান $0$, যা সমীকরণের ডানপক্ষের সমান।
:::

::: concept বিন্দুগুলো এক সরলরেখায় থাকে কেন?
$x$ এর মান $1$ করে বাড়লে $2x-5$ এর মান প্রতিবার ঠিক $2$ করে বাড়ে: $-5,\ -3,\ -1,\ 1,\ 3,\ldots$। প্রতি ধাপে ডানে $1$ ঘর, ওপরে $2$ ঘর; সব ধাপ একই রকম খাড়া। তাই পথটি বাঁকে না, সোজা থাকে।
:::

### লেখচিত্রে সমাধানের ধাপ

::: steps একটি রেখা এঁকে সমাধান (ডানপক্ষ $0$)
1. **রাশি ঠিক করো:** সমীকরণের ডানপক্ষ $0$ কি না দেখো। না হলে পক্ষান্তর করে $0$ বানাও।
2. **ছক বানাও:** $x$ এর অন্তত তিনটি সহজ মান নিয়ে রাশির মান বের করো।
3. **অক্ষ আঁকো:** পরস্পর লম্ব $XOX'$ ও $YOY'$ রেখা আঁকো, মূলবিন্দু $O$ লেখো এবং কত ঘরে $1$ একক তা ঠিক করো।
4. **বিন্দু বসাও:** ছকের প্রতিটি বিন্দু ছক কাগজে স্থাপন করো।
5. **রেখা টানো:** স্কেল দিয়ে বিন্দুগুলো যোগ করো। দরকার হলে রেখাটি দুদিকে বাড়াও।
6. **উত্তর পড়ো:** রেখা যেখানে $x$-অক্ষকে কাটে, সেই বিন্দুর ভুজ লেখো।
:::

::: tip তিনটি বিন্দু নেব কেন?
সরলরেখা আঁকতে দুটি বিন্দুই যথেষ্ট। তৃতীয় বিন্দুটি **পাহারাদার**: তিনটি বিন্দু এক রেখায় না পড়লে বুঝবে, ছকের হিসাবে বা বিন্দু বসাতে ভুল হয়েছে।
:::

::: example উদাহরণ ২
$3x-6=0$ সমীকরণটি সমাধান করো এবং লেখচিত্রে সমাধান দেখাও।

::: sol
**বীজগণিতের নিয়মে:**
$$\begin{aligned}
& & 3x-6 &= 0 \\
&\text{বা, } & 3x &= 6 & &\quad[\text{পক্ষান্তর করে}] \\[4pt]
&\text{বা, } & \frac{3x}{3} &= \frac{6}{3} & &\quad[\text{উভয়পক্ষকে 3 দ্বারা ভাগ করে}] \\[4pt]
&\therefore & x &= 2
\end{aligned}$$

**লেখচিত্রে:** $x$ এর কয়েকটি মান নিয়ে $3x-6$ এর মান বের করি।

| $x$ | $3x-6$ | $(x,\ 3x-6)$ |
|---|---|---|
| $2$ | $3\times2-6=0$ | $(2,0)$ |
| $5$ | $3\times5-6=9$ | $(5,9)$ |
| $6$ | $3\times6-6=12$ | $(6,12)$ |

মনে করি, $XOX'$ ও $YOY'$ যথাক্রমে $x$-অক্ষ ও $y$-অক্ষ এবং $O$ মূলবিন্দু। উভয় অক্ষে ক্ষুদ্রতম বর্গের এক বাহুর দৈর্ঘ্যকে $1$ একক ধরে $(2,0)$, $(5,9)$ ও $(6,12)$ বিন্দু তিনটি স্থাপন করি। এগুলো যোগ করলে একটি সরলরেখা পাই।

::: fig চিত্র: $3x-6$ এর লেখ $x$-অক্ষকে $(2,0)$ বিন্দুতে ছেদ করেছে (ক্ষুদ্রতম $1$ ঘর $=1$ একক)
<svg viewBox="0 0 305 373" width="310" class="anim">
<line x1="28.0" y1="347" x2="28.0" y2="24" class="grid"/>
<line x1="47.0" y1="347" x2="47.0" y2="24" class="grid"/>
<line x1="66.0" y1="347" x2="66.0" y2="24" class="grid"/>
<line x1="85.0" y1="347" x2="85.0" y2="24" class="grid"/>
<line x1="104.0" y1="347" x2="104.0" y2="24" class="grid"/>
<line x1="123.0" y1="347" x2="123.0" y2="24" class="grid"/>
<line x1="142.0" y1="347" x2="142.0" y2="24" class="grid"/>
<line x1="161.0" y1="347" x2="161.0" y2="24" class="grid"/>
<line x1="180.0" y1="347" x2="180.0" y2="24" class="grid"/>
<line x1="199.0" y1="347" x2="199.0" y2="24" class="grid"/>
<line x1="218.0" y1="347" x2="218.0" y2="24" class="grid"/>
<line x1="237.0" y1="347" x2="237.0" y2="24" class="grid"/>
<line x1="256.0" y1="347" x2="256.0" y2="24" class="grid"/>
<line x1="275.0" y1="347" x2="275.0" y2="24" class="grid"/>
<line x1="28" y1="347.0" x2="275" y2="347.0" class="grid"/>
<line x1="28" y1="328.0" x2="275" y2="328.0" class="grid"/>
<line x1="28" y1="309.0" x2="275" y2="309.0" class="grid"/>
<line x1="28" y1="290.0" x2="275" y2="290.0" class="grid"/>
<line x1="28" y1="271.0" x2="275" y2="271.0" class="grid"/>
<line x1="28" y1="252.0" x2="275" y2="252.0" class="grid"/>
<line x1="28" y1="233.0" x2="275" y2="233.0" class="grid"/>
<line x1="28" y1="214.0" x2="275" y2="214.0" class="grid"/>
<line x1="28" y1="195.0" x2="275" y2="195.0" class="grid"/>
<line x1="28" y1="176.0" x2="275" y2="176.0" class="grid"/>
<line x1="28" y1="157.0" x2="275" y2="157.0" class="grid"/>
<line x1="28" y1="138.0" x2="275" y2="138.0" class="grid"/>
<line x1="28" y1="119.0" x2="275" y2="119.0" class="grid"/>
<line x1="28" y1="100.0" x2="275" y2="100.0" class="grid"/>
<line x1="28" y1="81.0" x2="275" y2="81.0" class="grid"/>
<line x1="28" y1="62.0" x2="275" y2="62.0" class="grid"/>
<line x1="28" y1="43.0" x2="275" y2="43.0" class="grid"/>
<line x1="28" y1="24.0" x2="275" y2="24.0" class="grid"/>
<line x1="22" y1="271" x2="281" y2="271" class="axis arrow2 s1"/>
<line x1="104" y1="353" x2="104" y2="18" class="axis arrow2 s1"/>
<text x="285" y="276" class="lbl s1" text-anchor="start">X</text>
<text x="18" y="276" class="lbl s1" text-anchor="end">X′</text>
<text x="104" y="13" class="lbl s1" text-anchor="middle">Y</text>
<text x="104" y="367" class="lbl s1" text-anchor="middle">Y′</text>
<text x="99" y="285" class="lbl small s1" text-anchor="end">O</text>
<text x="66" y="285" class="num small s1" text-anchor="middle">−2</text>
<text x="218" y="285" class="num small s1" text-anchor="middle">6</text>
<text x="256" y="285" class="num small s1" text-anchor="middle">8</text>
<text x="99" y="313" class="num small s1" text-anchor="end">−2</text>
<text x="99" y="237" class="num small s1" text-anchor="end">2</text>
<text x="99" y="199" class="num small s1" text-anchor="end">4</text>
<text x="99" y="161" class="num small s1" text-anchor="end">6</text>
<text x="99" y="123" class="num small s1" text-anchor="end">8</text>
<text x="99" y="85" class="num small s1" text-anchor="end">10</text>
<text x="99" y="47" class="num small s1" text-anchor="end">12</text>
<line x1="119.2" y1="339.4" x2="222.8" y2="28.8" pathLength="1" class="draw thick sA s5"/>
<rect x="149" y="274" width="44.2" height="16" stroke="none" style="stroke:none" class="fillW s2"/>
<text x="171.1" y="286" class="num small  s2" text-anchor="middle">(2, 0)</text>
<circle cx="142" cy="271" r="3.2" class="dot s2"/>
<rect x="206" y="93" width="44.2" height="16" stroke="none" style="stroke:none" class="fillW s3"/>
<text x="228.1" y="105" class="num small  s3" text-anchor="middle">(5, 9)</text>
<circle cx="199" cy="100" r="3.2" class="dot s3"/>
<rect x="225" y="36" width="50.9" height="16" stroke="none" style="stroke:none" class="fillW s4"/>
<text x="250.4" y="48" class="num small  s4" text-anchor="middle">(6, 12)</text>
<circle cx="218" cy="43" r="3.2" class="dot s4"/>
<circle cx="142" cy="271" r="7" class="hl s6"/>
<text x="152" y="303" class="num small tB b s6" text-anchor="start">x = 2</text>
</svg>
:::

রেখাটি $x$-অক্ষকে $(2,0)$ বিন্দুতে ছেদ করেছে। বিন্দুটির ভুজ $2$।

**উত্তর:** $x=2$ (দুই নিয়মে একই উত্তর)
:::
:::

::: warn ভুজ আর কোটি গুলিয়ে ফেলো না
- উত্তর হলো ছেদবিন্দুর শুধু **ভুজ**। $(2,0)$ পেলে লিখবে $x=2$; পুরো বিন্দুটি বা $0$ সমাধান নয়।
- রেখাটি $y$-অক্ষকেও কাটতে পারে; সেই বিন্দু থেকে মূল পাওয়া যায় না। দেখবে **$x$-অক্ষের** ছেদবিন্দু।
:::
