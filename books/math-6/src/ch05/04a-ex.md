## অনুশীলনী ৫

::: tip এই অনুশীলনীতে যা যা লাগবে
- **যোগ-বিয়োগ:** উভয়পক্ষে একই সংখ্যা যোগ করলে বা উভয়পক্ষ থেকে একই সংখ্যা বিয়োগ করলে পক্ষ দুটি সমান থাকে।
- **গুণ-ভাগ:** উভয়পক্ষকে একই সংখ্যা দ্বারা গুণ করলে, অথবা শূন্য ছাড়া একই সংখ্যা দ্বারা ভাগ করলেও পক্ষ দুটি সমান থাকে।
- **উল্টো কাজ:** চলকের সাথে যোগ থাকলে বিয়োগ, বিয়োগ থাকলে যোগ, গুণ থাকলে ভাগ করো।
- **শুদ্ধি পরীক্ষা:** পাওয়া মানটি মূল সমীকরণে বসিয়ে দেখো দুই পক্ষ সমান হয় কি না।
- **কথার অঙ্ক (১৩-১৮):** অজানা রাশিটিকে $x$ ধরো, শর্ত থেকে সমীকরণ লেখো, তারপর সমাধান করো।
:::

### প্রশ্ন ১-১২: সমীকরণ সমাধান

::: q ১
সমাধান করো: $x+4=13$
:::
::: sol
$x$ এর সাথে $4$ যোগ আছে। $x$ কে একা করতে উভয়পক্ষ থেকে $4$ বিয়োগ করি।

::: fig চিত্র: দুই পাল্লা থেকে $4$ করে সরালেও দাঁড়িপাল্লা সমান থাকে
<svg viewBox="0 40 520 150" width="480" class="anim">
<line x1="40" y1="100" x2="220" y2="100" class="thick"/>
<polygon points="130,100 114,140 146,140" class="fillA"/>
<path d="M50 92 h64 M146 92 h64" class="thick"/>
<path d="M82 92 V100 M178 92 V100" class="thin"/>
<rect x="52" y="60" width="32" height="32" rx="4" class="fillB sB"/>
<text x="68" y="81" class="lbl" text-anchor="middle">x</text>
<rect x="88" y="68" width="24" height="24" rx="4" class="fillC sC"/>
<text x="100" y="85" class="num" text-anchor="middle">4</text>
<rect x="160" y="60" width="36" height="32" rx="4" class="fillA sA"/>
<text x="178" y="81" class="num" text-anchor="middle">13</text>
<text x="130" y="168" class="num" text-anchor="middle">x + 4 = 13</text>
<line x1="230" y1="96" x2="290" y2="96" class="aux arrow s1"/>
<text x="260" y="66" class="bn tA s1" text-anchor="middle">দুই পাশে</text>
<text x="260" y="84" class="num tA s1" text-anchor="middle">− 4</text>
<g class="s2">
<line x1="300" y1="100" x2="480" y2="100" class="thick"/>
<polygon points="390,100 374,140 406,140" class="fillA"/>
<path d="M310 92 h64 M406 92 h64" class="thick"/>
<path d="M342 92 V100 M438 92 V100" class="thin"/>
</g>
<g class="s3">
<rect x="326" y="60" width="32" height="32" rx="4" class="fillB sB"/>
<text x="342" y="81" class="lbl" text-anchor="middle">x</text>
<rect x="422" y="60" width="32" height="32" rx="4" class="fillA sA"/>
<text x="438" y="81" class="num" text-anchor="middle">9</text>
<text x="390" y="168" class="num" text-anchor="middle">x = 9</text>
</g>
</svg>
:::

$$\begin{aligned}
x+4 &= 13 \\
\text{বা, }\ x+4-4 &= 13-4 && [\text{উভয়পক্ষ থেকে }4\text{ বিয়োগ করে}] \\
\text{বা, }\ x &= 9
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=9+4=13$, ডানপক্ষ $=13$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $x=9$
:::

::: q ২
সমাধান করো: $x+5=9$
:::
::: sol
$$\begin{aligned}
x+5 &= 9 \\
\text{বা, }\ x+5-5 &= 9-5 && [\text{উভয়পক্ষ থেকে }5\text{ বিয়োগ করে}] \\
\text{বা, }\ x &= 4
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=4+5=9$, ডানপক্ষ $=9$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $x=4$
:::

::: q ৩
সমাধান করো: $y+1=10$
:::
::: sol
$$\begin{aligned}
y+1 &= 10 \\
\text{বা, }\ y+1-1 &= 10-1 && [\text{উভয়পক্ষ থেকে }1\text{ বিয়োগ করে}] \\
\text{বা, }\ y &= 9
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=9+1=10$, ডানপক্ষ $=10$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $y=9$
:::

::: q ৪
সমাধান করো: $y-5=11$
:::
::: sol
এখানে $y$ থেকে $5$ বিয়োগ আছে, তাই উল্টো কাজ হলো $5$ যোগ করা।

$$\begin{aligned}
y-5 &= 11 \\
\text{বা, }\ y-5+5 &= 11+5 && [\text{উভয়পক্ষে }5\text{ যোগ করে}] \\
\text{বা, }\ y &= 16
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=16-5=11$, ডানপক্ষ $=11$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $y=16$
:::

::: q ৫
সমাধান করো: $z+3=15$
:::
::: sol
$$\begin{aligned}
z+3 &= 15 \\
\text{বা, }\ z+3-3 &= 15-3 && [\text{উভয়পক্ষ থেকে }3\text{ বিয়োগ করে}] \\
\text{বা, }\ z &= 12
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=12+3=15$, ডানপক্ষ $=15$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $z=12$
:::

::: q ৬
সমাধান করো: $3x=12$
:::
::: sol
$3x$ মানে $3\times x$। গুণের উল্টো কাজ ভাগ, তাই উভয়পক্ষকে $3$ দ্বারা ভাগ করি।

$$\begin{aligned}
3x &= 12 \\
\text{বা, }\ \dfrac{3x}{3} &= \dfrac{12}{3} && [\text{উভয়পক্ষকে }3\text{ দ্বারা ভাগ করে}] \\
\text{বা, }\ x &= 4
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=3\times 4=12$, ডানপক্ষ $=12$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $x=4$
:::

::: q ৭
সমাধান করো: $2x+1=9$
:::
::: sol
আগে যোগ করা $1$ সরাই, তারপর $x$ এর সহগ $2$ সরাই।

$$\begin{aligned}
2x+1 &= 9 \\
\text{বা, }\ 2x+1-1 &= 9-1 && [\text{উভয়পক্ষ থেকে }1\text{ বিয়োগ করে}] \\
\text{বা, }\ 2x &= 8 \\
\text{বা, }\ \dfrac{2x}{2} &= \dfrac{8}{2} && [\text{উভয়পক্ষকে }2\text{ দ্বারা ভাগ করে}] \\
\text{বা, }\ x &= 4
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=2\times 4+1=8+1=9$, ডানপক্ষ $=9$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $x=4$
:::

::: q ৮
সমাধান করো: $4x-5=11$
:::
::: sol
$$\begin{aligned}
4x-5 &= 11 \\
\text{বা, }\ 4x-5+5 &= 11+5 && [\text{উভয়পক্ষে }5\text{ যোগ করে}] \\
\text{বা, }\ 4x &= 16 \\
\text{বা, }\ \dfrac{4x}{4} &= \dfrac{16}{4} && [\text{উভয়পক্ষকে }4\text{ দ্বারা ভাগ করে}] \\
\text{বা, }\ x &= 4
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=4\times 4-5=16-5=11$, ডানপক্ষ $=11$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $x=4$
:::

::: q ৯
সমাধান করো: $3x-5=17$
:::
::: sol
$$\begin{aligned}
3x-5 &= 17 \\
\text{বা, }\ 3x-5+5 &= 17+5 && [\text{উভয়পক্ষে }5\text{ যোগ করে}] \\
\text{বা, }\ 3x &= 22 \\
\text{বা, }\ \dfrac{3x}{3} &= \dfrac{22}{3} && [\text{উভয়পক্ষকে }3\text{ দ্বারা ভাগ করে}] \\
\text{বা, }\ x &= \dfrac{22}{3}
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=3\times \dfrac{22}{3}-5=22-5=17$, ডানপক্ষ $=17$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $x=\dfrac{22}{3}$

::: tip
সমীকরণের মূল ভগ্নাংশও হতে পারে। $22$ কে $3$ দিয়ে ভাগ করলে মেলে না, তাই উত্তর $\dfrac{22}{3}$ রেখে দাও। মিশ্র ভগ্নাংশে এটি $7\dfrac{1}{3}$।
:::
:::

::: q ১০
সমাধান করো: $7x-2=x+16$
:::
::: sol
দুই পক্ষেই $x$ আছে। তাই $x$ যুক্ত পদ বামপক্ষে আর শুধু সংখ্যা ডানপক্ষে আনি।

$$\begin{aligned}
7x-2 &= x+16 \\
\text{বা, }\ 7x-2+2 &= x+16+2 && [\text{উভয়পক্ষে }2\text{ যোগ করে}] \\
\text{বা, }\ 7x &= x+18 \\
\text{বা, }\ 7x-x &= x+18-x && [\text{উভয়পক্ষ থেকে }x\text{ বিয়োগ করে}] \\
\text{বা, }\ 6x &= 18 \\
\text{বা, }\ \dfrac{6x}{6} &= \dfrac{18}{6} && [\text{উভয়পক্ষকে }6\text{ দ্বারা ভাগ করে}] \\
\text{বা, }\ x &= 3
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=7\times 3-2=21-2=19$, ডানপক্ষ $=3+16=19$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $x=3$
:::

::: q ১১
সমাধান করো: $3-x=14$
:::
::: sol
$3$ থেকে কত বিয়োগ করলে $3$ এর চেয়ে বড় সংখ্যা $14$ হয়? কেবল ঋণাত্মক সংখ্যা বিয়োগ করলেই তা সম্ভব। তাই উত্তর ঋণাত্মক হবে।

$$\begin{aligned}
3-x &= 14 \\
\text{বা, }\ 3-x-3 &= 14-3 && [\text{উভয়পক্ষ থেকে }3\text{ বিয়োগ করে}] \\
\text{বা, }\ -x &= 11 \\
\text{বা, }\ (-x)\times(-1) &= 11\times(-1) && [\text{উভয়পক্ষকে }(-1)\text{ দ্বারা গুণ করে}] \\
\text{বা, }\ x &= -11
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=3-(-11)=3+11=14$, ডানপক্ষ $=14$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $x=-11$

::: warn
$-x=11$ পেয়েই থেমে যেয়ো না। আমাদের দরকার $x$, $-x$ নয়। উভয়পক্ষকে $(-1)$ দ্বারা গুণ করে $x=-11$ বের করতে হবে।
:::

::: fig চিত্র: $3-(-11)=14$, তাই সংখ্যারেখায় $3$ থেকে $-11$ এর দূরত্ব $14$ ঘর
<svg viewBox="0 0 520 110" width="500" class="anim">
<line x1="16" y1="70" x2="504" y2="70" class="axis arrow2"/>
<line x1="30" y1="65" x2="30" y2="75" class="thin"/>
<text x="30" y="92" class="num small" text-anchor="middle">−12</text>
<line x1="60" y1="65" x2="60" y2="75" class="thin"/>
<text x="60" y="92" class="num small" text-anchor="middle">−11</text>
<line x1="90" y1="65" x2="90" y2="75" class="thin"/>
<text x="90" y="92" class="num small" text-anchor="middle">−10</text>
<line x1="120" y1="65" x2="120" y2="75" class="thin"/>
<text x="120" y="92" class="num small" text-anchor="middle">−9</text>
<line x1="150" y1="65" x2="150" y2="75" class="thin"/>
<text x="150" y="92" class="num small" text-anchor="middle">−8</text>
<line x1="180" y1="65" x2="180" y2="75" class="thin"/>
<text x="180" y="92" class="num small" text-anchor="middle">−7</text>
<line x1="210" y1="65" x2="210" y2="75" class="thin"/>
<text x="210" y="92" class="num small" text-anchor="middle">−6</text>
<line x1="240" y1="65" x2="240" y2="75" class="thin"/>
<text x="240" y="92" class="num small" text-anchor="middle">−5</text>
<line x1="270" y1="65" x2="270" y2="75" class="thin"/>
<text x="270" y="92" class="num small" text-anchor="middle">−4</text>
<line x1="300" y1="65" x2="300" y2="75" class="thin"/>
<text x="300" y="92" class="num small" text-anchor="middle">−3</text>
<line x1="330" y1="65" x2="330" y2="75" class="thin"/>
<text x="330" y="92" class="num small" text-anchor="middle">−2</text>
<line x1="360" y1="65" x2="360" y2="75" class="thin"/>
<text x="360" y="92" class="num small" text-anchor="middle">−1</text>
<line x1="390" y1="65" x2="390" y2="75" class="thin"/>
<text x="390" y="92" class="num small" text-anchor="middle">0</text>
<line x1="420" y1="65" x2="420" y2="75" class="thin"/>
<text x="420" y="92" class="num small" text-anchor="middle">1</text>
<line x1="450" y1="65" x2="450" y2="75" class="thin"/>
<text x="450" y="92" class="num small" text-anchor="middle">2</text>
<line x1="480" y1="65" x2="480" y2="75" class="thin"/>
<text x="480" y="92" class="num small" text-anchor="middle">3</text>
<circle cx="480" cy="70" r="4" class="dot s1"/>
<path d="M480 62 C480 20 60 20 60 60" class="hl arrow s2"/>
<text x="270" y="20" class="bn tB s2" text-anchor="middle">14 ঘর বামে</text>
<circle cx="60" cy="70" r="4" class="dot s3"/>
</svg>
:::
:::

::: q ১২
সমাধান করো: $2x+9=3$
:::
::: sol
লক্ষ করো, $3$ থেকে $9$ বিয়োগ করলে $3-9=-6$, অর্থাৎ ঋণাত্মক সংখ্যা।

$$\begin{aligned}
2x+9 &= 3 \\
\text{বা, }\ 2x+9-9 &= 3-9 && [\text{উভয়পক্ষ থেকে }9\text{ বিয়োগ করে}] \\
\text{বা, }\ 2x &= -6 \\
\text{বা, }\ \dfrac{2x}{2} &= \dfrac{-6}{2} && [\text{উভয়পক্ষকে }2\text{ দ্বারা ভাগ করে}] \\
\text{বা, }\ x &= -3
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** বামপক্ষ $=2\times(-3)+9=-6+9=3$, ডানপক্ষ $=3$। দুই পক্ষ সমান, তাই সমাধান সঠিক।

**উত্তর:** $x=-3$
:::
