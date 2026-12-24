## ৫.৩ বাস্তব সমস্যার ভিত্তিতে সমীকরণ গঠন ও সমাধান

*(পাঠ্যবইয়ের অনুচ্ছেদ ৫.৪, পৃষ্ঠা ৯৯–১০৩)*

সমীকরণ সমাধান করতে তো শিখলে। কিন্তু দোকানে, খেলার মাঠে বা বাড়িতে কেউ তোমাকে তৈরি সমীকরণ দেয় না, দেয় একটা **গল্প**। গল্পের কথাগুলোকে গণিতের ভাষায় লিখলেই সমীকরণ পাওয়া যায়; তারপর সমাধান করবে আগের নিয়মেই।

### গল্প থেকে সমীকরণ

::: concept চকলেটের গল্প
তোমার কাছে কিছু চকলেট ছিল। বোন রিতাকে $3$টি দেওয়ার পর রইল $7$টি। শুরুতে কয়টি ছিল?

শুরুর সংখ্যাটাই **অজানা**, তাই তার একটা নাম দিই: $x$। এবার গল্পটা ধাপে ধাপে পড়ো।

- শুরুতে ছিল $x$টি।
- $3$টি দেওয়ায় কমে হলো $(x-3)$টি।
- গল্প বলছে, এখন আছে $7$টি।

$(x-3)$ আর $7$ একই জিনিসের দুটি নাম: "এখন যে কয়টি চকলেট আছে"। তাই এদের মাঝে সমান চিহ্ন বসে: $x-3=7$।
:::

::: fig চিত্র: শুরুর $x$টি চকলেট = রিতাকে দেওয়া $3$টি + হাতে থাকা $7$টি
<svg viewBox="0 0 426 140" width="426" class="anim">
<rect x="30" y="56" width="28" height="34" rx="5" class="fillB sB"/>
<rect x="66" y="56" width="28" height="34" rx="5" class="fillB sB"/>
<rect x="102" y="56" width="28" height="34" rx="5" class="fillB sB"/>
<rect x="152" y="56" width="28" height="34" rx="5" class="fillA sA"/>
<rect x="188" y="56" width="28" height="34" rx="5" class="fillA sA"/>
<rect x="224" y="56" width="28" height="34" rx="5" class="fillA sA"/>
<rect x="260" y="56" width="28" height="34" rx="5" class="fillA sA"/>
<rect x="296" y="56" width="28" height="34" rx="5" class="fillA sA"/>
<rect x="332" y="56" width="28" height="34" rx="5" class="fillA sA"/>
<rect x="368" y="56" width="28" height="34" rx="5" class="fillA sA"/>
<path d="M30 48 V40 H396 V48" class="thin s1"/>
<text x="213" y="28" class="bn s1" text-anchor="middle">শুরুতে ছিল x টি</text>
<path d="M30 98 V106 H130 V98" class="hl s2"/>
<text x="80" y="126" class="bn tB s2" text-anchor="middle">রিতাকে 3 টি</text>
<path d="M152 98 V106 H396 V98" class="aux s3"/>
<text x="274" y="126" class="bn tA s3" text-anchor="middle">থাকল 7 টি</text>
</svg>
:::

সমাধান করি:

$$\begin{aligned}
x-3 &= 7 \\
\text{বা, } x-3+3 &= 7+3 && \text{[উভয়পক্ষে 3 যোগ করে]} \\
\text{বা, } x &= 10
\end{aligned}$$

$\therefore$ শুরুতে $10$টি চকলেট ছিল। **যাচাই:** $10$টি থেকে $3$টি দিলে থাকে $10-3=7$টি, গল্পের সাথে মিলে গেল।

এখানে **গঠিত সমীকরণ** $x-3=7$ এবং **সমীকরণের সমাধান** $x=10$।

::: steps কথার সমস্যা সমাধানের পাঁচ ধাপ
1. **পড়ো ও খোঁজো:** কী দেওয়া আছে, আর কী বের করতে হবে (কোনটি অজানা)?
2. **অজানাকে $x$ ধরো:** পরিষ্কার করে লেখো, যেমন "ধরি, সংখ্যাটি $x$"।
3. **সমীকরণ গঠন করো:** গল্পের কথাগুলো $x$ দিয়ে লেখো; যে দুটি রাশি সমান, তাদের মাঝে $=$ বসাও।
4. **সমাধান করো:** উভয়পক্ষে একই যোগ, বিয়োগ, গুণ বা ভাগ করে $x$ এর মান বের করো।
5. **যাচাই করে উত্তর দাও:** মানটি গল্পে বসিয়ে মেলাও, তারপর একক (টাকা, টি, মিটার) সহ উত্তর লেখো।
:::

### কথাকে গণিতের ভাষায় বদলানো

সমীকরণ গঠনের আসল কাজ হলো কথার অনুবাদ। অজানা সংখ্যাটি $x$ হলে:

| কথায় | গণিতের ভাষায় | $x=10$ হলে |
|:---|:---:|:---:|
| সংখ্যাটির দ্বিগুণ / তিনগুণ / চারগুণ | $2x$ / $3x$ / $4x$ | $20$ / $30$ / $40$ |
| সংখ্যাটির সাথে $5$ যোগ | $x+5$ | $15$ |
| সংখ্যাটি থেকে $5$ বিয়োগ | $x-5$ | $5$ |
| $12$ থেকে সংখ্যাটি বিয়োগ | $12-x$ | $2$ |
| সংখ্যাটি অপেক্ষা $3$ বেশি | $x+3$ | $13$ |
| সংখ্যাটি অপেক্ষা $3$ কম | $x-3$ | $7$ |
| দ্বিগুণের সাথে $5$ যোগ | $2x+5$ | $25$ |
| চারগুণ থেকে $5$ বিয়োগ | $4x-5$ | $35$ |
| "হবে", "হয়", "থাকল", "সমান" | $=$ | — |

::: warn বিয়োগে কার আগে কে?
"সংখ্যাটি **থেকে** $5$ বিয়োগ" মানে $x-5$, কিন্তু "$5$ **থেকে** সংখ্যাটি বিয়োগ" মানে $5-x$। যার পরে "থেকে" আছে, সেটি আগে বসে। যোগে উল্টে লিখলেও ক্ষতি নেই ($x+5=5+x$), বিয়োগে আছে।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৯৯)
একটি আয়তাকার বাগানের দৈর্ঘ্য অপেক্ষা প্রস্থ $3$ মিটার কম। বাগানটির দৈর্ঘ্য ও প্রস্থ $x$ এর মাধ্যমে লেখো।

::: sol
প্রস্থকে তুলনা করা হয়েছে দৈর্ঘ্যের সাথে। তাই দৈর্ঘ্যকে $x$ ধরা সুবিধাজনক।

ধরি, বাগানটির দৈর্ঘ্য $x$ মিটার। প্রস্থ তার চেয়ে $3$ মিটার কম, অর্থাৎ $(x-3)$ মিটার।

::: fig চিত্র: দৈর্ঘ্য $x$ মিটার হলে প্রস্থ $(x-3)$ মিটার
<svg viewBox="0 0 330 220" width="300" class="anim">
<rect x="40" y="40" width="220" height="154" class="fillC sC"/>
<text x="150" y="28" class="lbl s1" text-anchor="middle">x</text>
<text x="150" y="122" class="bn" text-anchor="middle">বাগান</text>
<text x="272" y="122" class="lbl s2" text-anchor="start">x<tspan class="num"> − 3</tspan></text>
<line x1="260" y1="40" x2="260" y2="194" class="aux s2"/>
<line x1="40" y1="40" x2="260" y2="40" class="hl s1"/>
</svg>
:::

**উত্তর:** দৈর্ঘ্য $x$ মিটার, প্রস্থ $(x-3)$ মিটার (এখানে $x$ অবশ্যই $3$ এর চেয়ে বড়)।

**অন্যভাবে:** প্রস্থকে $x$ মিটার ধরলে দৈর্ঘ্য হবে $(x+3)$ মিটার। দুটিই ঠিক; কোনটিকে $x$ ধরেছ, সেটা লিখে দিতে হবে।
:::
:::

### ধরন ১: একটি অজানা সংখ্যা

::: example উদাহরণ ৬
কোন সংখ্যার দ্বিগুণের সাথে $5$ যোগ করলে যোগফল $17$ হবে?

::: sol
ধরি, সংখ্যাটি $x$।

তাহলে সংখ্যাটির দ্বিগুণ $2x$, আর তার সাথে $5$ যোগ করলে হয় $2x+5$।

::: fig চিত্র: দুটি সমান ঘর $x$ আর একটি $5$ মিলে $17$
<svg viewBox="0 0 400 140" width="400" class="anim">
<rect x="30" y="50" width="120" height="40" class="fillA sA"/>
<rect x="150" y="50" width="120" height="40" class="fillA sA"/>
<rect x="270" y="50" width="100" height="40" class="fillB sB s1"/>
<text x="90" y="75" class="lbl" text-anchor="middle">x</text>
<text x="210" y="75" class="lbl" text-anchor="middle">x</text>
<text x="320" y="75" class="num s1" text-anchor="middle">5</text>
<path d="M30 42 V34 H370 V42" class="thin s2"/>
<text x="200" y="24" class="bn s2" text-anchor="middle">মোট 17</text>
<path d="M30 98 V106 H270 V98" class="aux s3"/>
<text x="150" y="126" class="num tA s3" text-anchor="middle">2x = 17 − 5 = 12</text>
</svg>
:::

প্রশ্নমতে,

$$\begin{aligned}
2x+5 &= 17 \\
\text{বা, } 2x+5-5 &= 17-5 && \text{[উভয়পক্ষ থেকে 5 বিয়োগ করে]} \\
\text{বা, } 2x &= 12 \\
\text{বা, } \frac{2x}{2} &= \frac{12}{2} && \text{[উভয়পক্ষকে 2 দ্বারা ভাগ করে]} \\
\text{বা, } x &= 6
\end{aligned}$$

**যাচাই:** $6$ এর দ্বিগুণ $12$, আর $12+5=17$। মিলেছে।

**উত্তর:** সংখ্যাটি $6$
:::
:::

::: warn "দ্বিগুণের সাথে যোগ", না "যোগফলের দ্বিগুণ"?
"সংখ্যার দ্বিগুণের সাথে $5$ যোগ" মানে আগে দ্বিগুণ, পরে যোগ: $2x+5$। কিন্তু "সংখ্যার সাথে $5$ যোগ করে যোগফলের দ্বিগুণ" মানে আগে যোগ, পরে দ্বিগুণ: $2(x+5)$। $x=6$ হলে প্রথমটি $17$, দ্বিতীয়টি $22$।
:::

### ধরন ২: ক্রমিক সংখ্যা

::: concept পাশের সংখ্যাটি কত দূরে?
**ক্রমিক** মানে পরপর, মাঝে কেউ বাদ নেই। $5, 6, 7$ ক্রমিক স্বাভাবিক সংখ্যা; প্রতিবার $1$ বাড়ে। $7, 9, 11$ ক্রমিক বিজোড় সংখ্যা; মাঝের জোড় সংখ্যাটি ডিঙিয়ে যেতে হয়, তাই প্রতিবার $2$ বাড়ে। $6, 8, 10$ ক্রমিক জোড় সংখ্যাতেও একই কারণে $2$ বাড়ে।
:::

::: fig চিত্র: ক্রমিক সংখ্যায় লাফ $1$ এর; ক্রমিক বিজোড় ও ক্রমিক জোড় সংখ্যায় লাফ $2$ এর
<svg viewBox="0 0 500 318" width="480" class="anim">
<text x="12" y="75" class="bn tA" text-anchor="start">ক্রমিক</text>
<line x1="110" y1="70" x2="488" y2="70" class="thin"/>
<line x1="110" y1="67" x2="110" y2="73" class="thin"/>
<text x="110" y="88" class="num small" text-anchor="middle">4</text>
<circle cx="156" cy="70" r="13" class="fillA sA s1"/>
<text x="156" y="75" class="num s1" text-anchor="middle">5</text>
<circle cx="202" cy="70" r="13" class="fillA sA s1"/>
<text x="202" y="75" class="num s1" text-anchor="middle">6</text>
<circle cx="248" cy="70" r="13" class="fillA sA s1"/>
<text x="248" y="75" class="num s1" text-anchor="middle">7</text>
<line x1="294" y1="67" x2="294" y2="73" class="thin"/>
<text x="294" y="88" class="num small" text-anchor="middle">8</text>
<line x1="340" y1="67" x2="340" y2="73" class="thin"/>
<text x="340" y="88" class="num small" text-anchor="middle">9</text>
<line x1="386" y1="67" x2="386" y2="73" class="thin"/>
<text x="386" y="88" class="num small" text-anchor="middle">10</text>
<line x1="432" y1="67" x2="432" y2="73" class="thin"/>
<text x="432" y="88" class="num small" text-anchor="middle">11</text>
<line x1="478" y1="67" x2="478" y2="73" class="thin"/>
<text x="478" y="88" class="num small" text-anchor="middle">12</text>
<path d="M156 55 Q179.0 28 200 55" class="aux arrow s1"/>
<text x="179.0" y="36" class="num tA s1" text-anchor="middle">+1</text>
<path d="M202 55 Q225.0 28 246 55" class="aux arrow s1"/>
<text x="225.0" y="36" class="num tA s1" text-anchor="middle">+1</text>
<text x="156" y="102" class="lbl s1" text-anchor="middle">x</text>
<text x="202" y="102" class="lbl s1" text-anchor="middle">x<tspan class="num"> + 1</tspan></text>
<text x="248" y="102" class="lbl s1" text-anchor="middle">x<tspan class="num"> + 2</tspan></text>
<text x="12" y="175" class="bn tB" text-anchor="start">ক্রমিক বিজোড়</text>
<line x1="110" y1="170" x2="488" y2="170" class="thin"/>
<line x1="110" y1="167" x2="110" y2="173" class="thin"/>
<text x="110" y="188" class="num small" text-anchor="middle">4</text>
<line x1="156" y1="167" x2="156" y2="173" class="thin"/>
<text x="156" y="188" class="num small" text-anchor="middle">5</text>
<line x1="202" y1="167" x2="202" y2="173" class="thin"/>
<text x="202" y="188" class="num small" text-anchor="middle">6</text>
<circle cx="248" cy="170" r="13" class="fillB sB s2"/>
<text x="248" y="175" class="num s2" text-anchor="middle">7</text>
<line x1="294" y1="167" x2="294" y2="173" class="thin"/>
<text x="294" y="188" class="num small" text-anchor="middle">8</text>
<circle cx="340" cy="170" r="13" class="fillB sB s2"/>
<text x="340" y="175" class="num s2" text-anchor="middle">9</text>
<line x1="386" y1="167" x2="386" y2="173" class="thin"/>
<text x="386" y="188" class="num small" text-anchor="middle">10</text>
<circle cx="432" cy="170" r="13" class="fillB sB s2"/>
<text x="432" y="175" class="num s2" text-anchor="middle">11</text>
<line x1="478" y1="167" x2="478" y2="173" class="thin"/>
<text x="478" y="188" class="num small" text-anchor="middle">12</text>
<path d="M248 155 Q294.0 128 338 155" class="hl arrow s2"/>
<text x="294.0" y="136" class="num tB s2" text-anchor="middle">+2</text>
<path d="M340 155 Q386.0 128 430 155" class="hl arrow s2"/>
<text x="386.0" y="136" class="num tB s2" text-anchor="middle">+2</text>
<text x="248" y="202" class="lbl s2" text-anchor="middle">x</text>
<text x="340" y="202" class="lbl s2" text-anchor="middle">x<tspan class="num"> + 2</tspan></text>
<text x="432" y="202" class="lbl s2" text-anchor="middle">x<tspan class="num"> + 4</tspan></text>
<text x="12" y="275" class="bn tC" text-anchor="start">ক্রমিক জোড়</text>
<line x1="110" y1="270" x2="488" y2="270" class="thin"/>
<line x1="110" y1="267" x2="110" y2="273" class="thin"/>
<text x="110" y="288" class="num small" text-anchor="middle">4</text>
<line x1="156" y1="267" x2="156" y2="273" class="thin"/>
<text x="156" y="288" class="num small" text-anchor="middle">5</text>
<circle cx="202" cy="270" r="13" class="fillC sC s3"/>
<text x="202" y="275" class="num s3" text-anchor="middle">6</text>
<line x1="248" y1="267" x2="248" y2="273" class="thin"/>
<text x="248" y="288" class="num small" text-anchor="middle">7</text>
<circle cx="294" cy="270" r="13" class="fillC sC s3"/>
<text x="294" y="275" class="num s3" text-anchor="middle">8</text>
<line x1="340" y1="267" x2="340" y2="273" class="thin"/>
<text x="340" y="288" class="num small" text-anchor="middle">9</text>
<circle cx="386" cy="270" r="13" class="fillC sC s3"/>
<text x="386" y="275" class="num s3" text-anchor="middle">10</text>
<line x1="432" y1="267" x2="432" y2="273" class="thin"/>
<text x="432" y="288" class="num small" text-anchor="middle">11</text>
<line x1="478" y1="267" x2="478" y2="273" class="thin"/>
<text x="478" y="288" class="num small" text-anchor="middle">12</text>
<path d="M202 255 Q248.0 228 292 255" class="sC arrow s3"/>
<text x="248.0" y="236" class="num tC s3" text-anchor="middle">+2</text>
<path d="M294 255 Q340.0 228 384 255" class="sC arrow s3"/>
<text x="340.0" y="236" class="num tC s3" text-anchor="middle">+2</text>
<text x="202" y="302" class="lbl s3" text-anchor="middle">x</text>
<text x="294" y="302" class="lbl s3" text-anchor="middle">x<tspan class="num"> + 2</tspan></text>
<text x="386" y="302" class="lbl s3" text-anchor="middle">x<tspan class="num"> + 4</tspan></text>
</svg>
:::

::: formula ক্রমিক সংখ্যা লেখার নিয়ম
| সংখ্যার ধরন | ১মটি | ২য়টি | ৩য়টি | শর্ত |
|---|:---:|:---:|:---:|---|
| ক্রমিক স্বাভাবিক সংখ্যা | $x$ | $x+1$ | $x+2$ | $x$ স্বাভাবিক সংখ্যা |
| ক্রমিক বিজোড় সংখ্যা | $x$ | $x+2$ | $x+4$ | $x$ বিজোড় |
| ক্রমিক জোড় সংখ্যা | $x$ | $x+2$ | $x+4$ | $x$ জোড় |
:::

::: warn বিজোড় বলে $x+1$ আর $x+3$ নয়
অনেকে ভাবে, $1, 3$ বিজোড়, তাই বিজোড় সংখ্যা মানে $x+1, x+3$। আসলে জোড় আর বিজোড়, দুই ক্ষেত্রেই ফাঁক $2$ এর। প্রথমটি $x$ ধরলে পরেরটি $x+2$।
:::

::: example উদাহরণ ৭
দুইটি ক্রমিক স্বাভাবিক বিজোড় সংখ্যার যোগফল $16$ হলে, সংখ্যা দুইটি নির্ণয় করো।

::: sol
ধরি, ১ম বিজোড় সংখ্যাটি $x$। তাহলে ২য় বিজোড় সংখ্যাটি $x+2$।

প্রশ্নমতে,

$$\begin{aligned}
x+(x+2) &= 16 \\
\text{বা, } 2x+2 &= 16 \\
\text{বা, } 2x+2-2 &= 16-2 && \text{[উভয়পক্ষ থেকে 2 বিয়োগ করে]} \\
\text{বা, } 2x &= 14 \\
\text{বা, } \frac{2x}{2} &= \frac{14}{2} && \text{[উভয়পক্ষকে 2 দ্বারা ভাগ করে]} \\
\text{বা, } x &= 7
\end{aligned}$$

$\therefore$ ১ম সংখ্যাটি $7$ এবং ২য় সংখ্যাটি $x+2=7+2=9$।

**যাচাই:** $7$ ও $9$ দুটিই বিজোড়, পরপর, এবং $7+9=16$।

**উত্তর:** সংখ্যা দুইটি $7, 9$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১০০)
উদাহরণ ৭ এর আলোকে একটি সমস্যা তৈরি করো এবং সমাধান করো।

::: sol
নিজে সমস্যা বানানোর সহজ উপায়: **আগে উত্তর ঠিক করো**। যেমন পাশাপাশি দুটি জোড় সংখ্যা নিলাম $10$ ও $12$; যোগফল $22$। এবার সংখ্যা দুটি লুকিয়ে শুধু যোগফলটি বলো।

**সমস্যা:** দুইটি ক্রমিক স্বাভাবিক জোড় সংখ্যার যোগফল $22$। সংখ্যা দুইটি কত?

**সমাধান:** ধরি, ১ম জোড় সংখ্যাটি $x$। তাহলে ২য় জোড় সংখ্যাটি $x+2$।

প্রশ্নমতে,

$$\begin{aligned}
x+(x+2) &= 22 \\
\text{বা, } 2x+2 &= 22 \\
\text{বা, } 2x+2-2 &= 22-2 && \text{[উভয়পক্ষ থেকে 2 বিয়োগ করে]} \\
\text{বা, } 2x &= 20 \\
\text{বা, } \frac{2x}{2} &= \frac{20}{2} && \text{[উভয়পক্ষকে 2 দ্বারা ভাগ করে]} \\
\text{বা, } x &= 10
\end{aligned}$$

$\therefore$ ২য় সংখ্যাটি $10+2=12$। **যাচাই:** $10+12=22$।

**উত্তর:** সংখ্যা দুইটি $10, 12$

(তুমি অন্য সংখ্যা নিয়েও বানাতে পারো। যেমন বিজোড় $11$ ও $13$ নিলে সমস্যা হবে: "দুইটি ক্রমিক বিজোড় সংখ্যার যোগফল $24$।")
:::
:::
