### সসীম সেট (Finite Set)

::: concept গোনা কি শেষ হবে?
একটি বাক্সের মার্বেল গুনতে শুরু করলে একসময় গোনা শেষ হয়, মার্বেল যত বেশিই হোক। কিন্তু $1,2,3,\ldots$ করে সব স্বাভাবিক সংখ্যা বলতে শুরু করলে কোনো দিনই শেষ হবে না। প্রথমটি সসীম, দ্বিতীয়টি অসীম।
:::

::: formula সসীম সেট
যে সেটের উপাদান সংখ্যা গণনা করে নির্ধারণ করা যায়, তাকে **সসীম সেট** বলে।
:::

::: example অতিরিক্ত উদাহরণ: সসীম সেটের উপাদান গোনা
নিচের প্রতিটি সেটে কয়টি উপাদান আছে?

$D=\{x,y,z\}$, $\ E=\{3,6,9,\ldots,60\}$, $\ F=\{x : x$ মৌলিক সংখ্যা এবং $30<x<70\}$

::: sol
**$D$ সেট:** উপাদান $x,y,z$; মোট $3$টি।

**$E$ সেট:** উপাদানগুলো $3$-এর গুণিতক: $3\times1,\ 3\times2,\ \ldots,\ 3\times20$। তাই উপাদান $60\div3=20$টি।

**$F$ সেট:** $30$ ও $70$-এর মাঝের মৌলিক সংখ্যাগুলো লিখি:

$$F=\{31,37,41,43,47,53,59,61,67\}$$

তাই উপাদান $9$টি।

**উত্তর:** $D$-তে $3$টি, $E$-তে $20$টি, $F$-এ $9$টি। তিনটিই সসীম সেট।
:::
:::

### অসীম সেট (Infinite Set)

::: formula অসীম সেট
যে সেটের উপাদান সংখ্যা গণনা করে শেষ করা যায় না, তাকে **অসীম সেট** বলে।
:::

বিজোড় স্বাভাবিক সংখ্যার সেট $\{x : x$ বিজোড় স্বাভাবিক সংখ্যা$\}=\{1,3,5,7,\ldots\}$ একটি অসীম সেট। আমাদের চেনা সংখ্যার সেটগুলোও অসীম। এদের নামের অক্ষরগুলো মনে রাখো, বারবার লাগবে।

| নাম | সেট | তালিকা বা শর্ত |
|---|:---|:---|
| $N$ | স্বাভাবিক সংখ্যা | $\{1,2,3,4,\ldots\}$ |
| $Z$ | পূর্ণসংখ্যা | $\{\ldots,-3,-2,-1,0,1,2,3,\ldots\}$ |
| $Q$ | মূলদ সংখ্যা | $\left\{\dfrac{a}{b} : a \text{ ও } b \text{ পূর্ণসংখ্যা এবং } b\neq0\right\}$ |
| $R$ | বাস্তব সংখ্যা | সব মূলদ ও অমূলদ সংখ্যা একসঙ্গে |

::: example উদাহরণ ৪
দেখাও যে, সকল স্বাভাবিক সংখ্যার সেট $N$ একটি অসীম সেট।

::: sol
**কৌশল:** উল্টোটা ধরে নেব। তারপর দেখাব, তাতে অসম্ভব কিছু ঘটে।

::: steps বিরোধে পৌঁছানোর ধাপ
1. **উল্টো অনুমান:** ধরি, $N$ একটি সসীম সেট।
2. **সর্বোচ্চ উপাদান:** সসীম সংখ্যক সংখ্যার মধ্যে একটি সবচেয়ে বড় হয়। তাই $N$-এর একটি সর্বোচ্চ উপাদান থাকবে। ধরি সেটি $K$; তাহলে $K\in N$।
3. **আরেকটি উপাদান:** যেকোনো স্বাভাবিক সংখ্যার সাথে $1$ যোগ করলে আবার স্বাভাবিক সংখ্যা পাওয়া যায়। তাই $K+1\in N$।
4. **বিরোধ:** কিন্তু $K+1>K$। অর্থাৎ $N$ সেটে $K$-এর চেয়েও বড় উপাদান আছে। অথচ ধাপ ২-এ $K$-কে সর্বোচ্চ ধরা হয়েছিল। এটি অসম্ভব।
5. **সিদ্ধান্ত:** অতএব শুরুর অনুমানটি ভুল; $N$ সসীম হতে পারে না।
:::

$\therefore$ স্বাভাবিক সংখ্যার সেট $N$ একটি অসীম সেট। **(দেখানো হলো)**

::: fig চিত্র: যে সংখ্যাতেই থামো, $1$ যোগ করলে আরও বড় একটি পাওয়া যায়
<svg viewBox="0 30 490 112" width="430" class="anim">
<line x1="20" y1="90" x2="474" y2="90" class="axis arrow"/>
<circle cx="40" cy="90" r="3.5" class="dot"/>
<text x="40" y="112" class="num" text-anchor="middle">1</text>
<circle cx="85" cy="90" r="3.5" class="dot"/>
<text x="85" y="112" class="num" text-anchor="middle">2</text>
<circle cx="130" cy="90" r="3.5" class="dot"/>
<text x="130" y="112" class="num" text-anchor="middle">3</text>
<circle cx="230" cy="90" r="3.5" class="dot s1"/>
<text x="230" y="112" class="num tB b s1" text-anchor="middle">K</text>
<circle cx="310" cy="90" r="3.5" class="dot s3"/>
<text x="310" y="112" class="num tB b s3" text-anchor="middle">K+1</text>
<circle cx="390" cy="90" r="3.5" class="dot s4"/>
<text x="390" y="112" class="num tB b s4" text-anchor="middle">K+2</text>
<text x="180" y="112" class="num" text-anchor="middle">…</text>
<text x="445" y="112" class="num s5" text-anchor="middle">…</text>
<text x="230" y="136" class="bn tB s1" text-anchor="middle">সর্বোচ্চ বলে ধরা হয়েছিল</text>
<path d="M 234 80 Q 270 34 306 80" class="aux arrow s3"/>
<text x="270" y="46" class="num tA s3" text-anchor="middle">+1</text>
<path d="M 314 80 Q 350 34 386 80" class="aux arrow s4"/>
<text x="350" y="46" class="num tA s4" text-anchor="middle">+1</text>
<path d="M 394 80 Q 422 34 452 80" class="aux arrow s5"/>
<text x="422" y="46" class="num tA s5" text-anchor="middle">+1</text>
</svg>
:::
:::
:::

::: tip
যা প্রমাণ করতে হবে তার উল্টোটা ধরে নিয়ে বিরোধে পৌঁছানোর এই কৌশলের নাম **বিরোধ পদ্ধতি**। $\sqrt2$ অমূলদ, এই প্রমাণেও একই কৌশল কাজে লাগে।
:::

::: warn
- '$\ldots$' দেখলেই সেট অসীম নয়। $\{3,6,9,\ldots,60\}$-এর শুরু ও শেষ দুটিই লেখা আছে, আর মাঝে উপাদান নির্দিষ্ট সংখ্যক; তাই এটি সসীম। $\{3,6,9,\ldots\}$-এর ডানে শেষ নেই, তাই অসীম। $\{\ldots,-1,0,1,2\}$-এর শেষ উপাদান $2$ লেখা থাকলেও বাঁয়ে শেষ নেই, তাই এটিও অসীম।
- অনেক বড় মানেই অসীম নয়। পৃথিবীর সব মানুষের সেট বিশাল, তবু সসীম।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৪)
সসীম সেট ও অসীম সেট নির্ণয় করো:

(ক) $\{3,5,7\}$

(খ) $\{1,2,2^2,\ldots,2^{10}\}$

(গ) $\{3,3^2,3^3,\ldots\}$

(ঘ) $\{x : x$ পূর্ণসংখ্যা এবং $x<4\}$

(ঙ) $\left\{\dfrac{p}{q} : p \text{ ও } q \text{ পরস্পর সহমৌলিক এবং } q>1\right\}$

(চ) $\{y : y\in N$ এবং $y^2<100<y^3\}$

::: sol
**(ক)** উপাদান মাত্র $3$টি। তাই **সসীম সেট**।

**(খ)** $1=2^0$ এবং $2=2^1$। তাই উপাদানগুলো $2^0,2^1,2^2,\ldots,2^{10}$; সূচক $0$ থেকে $10$ পর্যন্ত, অর্থাৎ মোট $11$টি উপাদান। তাই **সসীম সেট**।

**(গ)** সূচক $1,2,3,\ldots$ করে বাড়তেই থাকে, কোনো শেষ পদ নেই। প্রতিটি উপাদানকে $3$ দিয়ে গুণ করলে আরও বড় নতুন উপাদান পাওয়া যায়। তাই **অসীম সেট**।

**(ঘ)** সেটটি $\{\ldots,-3,-2,-1,0,1,2,3\}$। ডান দিকে $3$-এ শেষ হলেও বাঁ দিকে শেষ নেই। তাই **অসীম সেট**।

**(ঙ)** এখানে $p$ ও $q$ পূর্ণসংখ্যা। সহমৌলিক মানে $1$ ছাড়া কোনো সাধারণ গুণনীয়ক নেই। শুধু $p=1$ নিলেই পাওয়া যায়

$$\frac12,\ \frac13,\ \frac14,\ \frac15,\ \ldots$$

$1$ যেকোনো $q$-এর সাথে সহমৌলিক, আর $q$-এর মান $2,3,4,\ldots$ করে যত খুশি বড় নেওয়া যায়। এই ভগ্নাংশগুলোর প্রতিটি আলাদা। শুধু এগুলোই গুনে শেষ করা যায় না, তাই পুরো সেটটি **অসীম সেট**।

**(চ)** এখানে শর্ত দুটি: $y^2<100$ এবং $y^3>100$।

- $9^2=81<100$, কিন্তু $10^2=100$ (যা $100$-এর ছোট নয়)। তাই $y\leq9$।
- $4^3=64<100$, কিন্তু $5^3=125>100$। তাই $y\geq5$।

::: fig চিত্র: দুই শর্তের মিলিত অংশ $5,6,7,8,9$
<svg viewBox="0 0 490 168" width="460" class="anim">
<rect x="185" y="14" width="174" height="126" rx="6" class="fillC s3" style="stroke:none"/>
<line x1="30" y1="116" x2="480" y2="116" class="axis arrow"/>
<circle cx="56" cy="116" r="3.5" class="dot"/>
<text x="56" y="135" class="num" text-anchor="middle">1</text>
<circle cx="92" cy="116" r="3.5" class="dot"/>
<text x="92" y="135" class="num" text-anchor="middle">2</text>
<circle cx="128" cy="116" r="3.5" class="dot"/>
<text x="128" y="135" class="num" text-anchor="middle">3</text>
<circle cx="164" cy="116" r="3.5" class="dot"/>
<text x="164" y="135" class="num" text-anchor="middle">4</text>
<circle cx="200" cy="116" r="3.5" class="dot"/>
<text x="200" y="135" class="num b tC" text-anchor="middle">5</text>
<circle cx="236" cy="116" r="3.5" class="dot"/>
<text x="236" y="135" class="num b tC" text-anchor="middle">6</text>
<circle cx="272" cy="116" r="3.5" class="dot"/>
<text x="272" y="135" class="num b tC" text-anchor="middle">7</text>
<circle cx="308" cy="116" r="3.5" class="dot"/>
<text x="308" y="135" class="num b tC" text-anchor="middle">8</text>
<circle cx="344" cy="116" r="3.5" class="dot"/>
<text x="344" y="135" class="num b tC" text-anchor="middle">9</text>
<circle cx="380" cy="116" r="3.5" class="dot"/>
<text x="380" y="135" class="num" text-anchor="middle">10</text>
<circle cx="416" cy="116" r="3.5" class="dot"/>
<text x="416" y="135" class="num" text-anchor="middle">11</text>
<circle cx="452" cy="116" r="3.5" class="dot"/>
<text x="452" y="135" class="num" text-anchor="middle">12</text>
<line x1="56" y1="46" x2="344" y2="46" class="thick sA s1"/>
<circle cx="56" cy="46" r="3.5" class="dot s1"/>
<circle cx="344" cy="46" r="3.5" class="dot s1"/>
<text x="113.6" y="36" class="num tA s1" text-anchor="middle">y² &lt; 100</text>
<line x1="200" y1="82" x2="474" y2="82" class="thick sB arrow s2"/>
<circle cx="200" cy="82" r="3.5" class="dot s2"/>
<text x="416" y="72" class="num tB s2" text-anchor="middle">y³ &gt; 100</text>
<text x="272" y="158" class="bn tC s3" text-anchor="middle">দুই শর্তই মানে</text>
</svg>
:::

সেটটি $\{5,6,7,8,9\}$; উপাদান $5$টি। তাই **সসীম সেট**।

**উত্তর:** সসীম: (ক), (খ), (চ); অসীম: (গ), (ঘ), (ঙ)।
:::
:::

### ফাঁকা সেট (Empty Set)

::: concept খালি বাক্সও একটি বাক্স
টিফিন বক্সে কোনো খাবার না থাকলেও বক্সটি থাকে। তেমনি শর্ত মেনে একটিও বস্তু না পাওয়া গেলেও আমরা একটি সেট পাই, যার ভিতরে কিছু নেই। যেমন একটি বালিকা বিদ্যালয়ের তিনজন ছাত্রের সেট: সেখানে ছাত্র নেই, তাই সেটটি ফাঁকা।
:::

::: formula ফাঁকা সেট
যে সেটের কোনো উপাদান নেই, তাকে **ফাঁকা সেট** বলে। একে $\varnothing$ অথবা $\{\ \}$ দিয়ে প্রকাশ করা হয়।
:::

ফাঁকা সেটের উপাদান সংখ্যা $0$, যা নির্দিষ্ট। তাই ফাঁকা সেট একটি সসীম সেট।

::: example অতিরিক্ত উদাহরণ: ফাঁকা সেট চেনা
দেখাও যে, নিচের দুটি সেটই ফাঁকা:

(ক) $\{x\in N : 10<x<11\}$

(খ) $\{x\in N : x$ মৌলিক সংখ্যা এবং $23<x<29\}$

::: sol
**(ক)** $10$-এর ঠিক পরের স্বাভাবিক সংখ্যাই $11$। তাই এদের মাঝে কোনো স্বাভাবিক সংখ্যা নেই।

$\therefore \{x\in N : 10<x<11\}=\varnothing$

**(খ)** $23$ ও $29$-এর মাঝের স্বাভাবিক সংখ্যা $24,25,26,27,28$। একে একে দেখি:

::: fig চিত্র: $23$ ও $29$-এর মাঝে কোনো মৌলিক সংখ্যা নেই
<svg viewBox="0 0 490 106" width="460" class="anim">
<rect x="10" y="14" width="60" height="58" rx="6" class="fillA sA s1"/>
<text x="40" y="38" class="num b s1" text-anchor="middle">23</text>
<text x="40" y="60" class="bn small s1" text-anchor="middle">মৌলিক</text>
<rect x="78" y="14" width="60" height="58" rx="6" class="fillB sB s2"/>
<text x="108" y="38" class="num b s2" text-anchor="middle">24</text>
<text x="108" y="60" class="num small s2" text-anchor="middle">2 × 12</text>
<rect x="146" y="14" width="60" height="58" rx="6" class="fillB sB s3"/>
<text x="176" y="38" class="num b s3" text-anchor="middle">25</text>
<text x="176" y="60" class="num small s3" text-anchor="middle">5 × 5</text>
<rect x="214" y="14" width="60" height="58" rx="6" class="fillB sB s4"/>
<text x="244" y="38" class="num b s4" text-anchor="middle">26</text>
<text x="244" y="60" class="num small s4" text-anchor="middle">2 × 13</text>
<rect x="282" y="14" width="60" height="58" rx="6" class="fillB sB s5"/>
<text x="312" y="38" class="num b s5" text-anchor="middle">27</text>
<text x="312" y="60" class="num small s5" text-anchor="middle">3 × 9</text>
<rect x="350" y="14" width="60" height="58" rx="6" class="fillB sB s6"/>
<text x="380" y="38" class="num b s6" text-anchor="middle">28</text>
<text x="380" y="60" class="num small s6" text-anchor="middle">4 × 7</text>
<rect x="418" y="14" width="60" height="58" rx="6" class="fillA sA s1"/>
<text x="448" y="38" class="num b s1" text-anchor="middle">29</text>
<text x="448" y="60" class="bn small s1" text-anchor="middle">মৌলিক</text>
<text x="248" y="96" class="bn tB s7" text-anchor="middle">মাঝের পাঁচটিই যৌগিক, তাই শর্তমতো কেউ নেই</text>
</svg>
:::

পাঁচটির প্রতিটিকেই $1$-এর চেয়ে বড় দুটি সংখ্যার গুণফল আকারে লেখা গেল, তাই কোনোটিই মৌলিক নয়।

$\therefore \{x\in N : x$ মৌলিক সংখ্যা এবং $23<x<29\}=\varnothing$ **(দেখানো হলো)**
:::
:::

::: warn
$\varnothing$, $\{0\}$ ও $\{\varnothing\}$ তিনটি আলাদা জিনিস। $\varnothing$-এ কোনো উপাদান নেই। কিন্তু $\{0\}$-তে একটি উপাদান আছে, সেটি $0$। আবার $\{\varnothing\}$-তেও একটি উপাদান আছে, সেটি ফাঁকা সেট নিজে। তাই ফাঁকা সেট বোঝাতে কখনো $\{0\}$ বা $\{\varnothing\}$ লিখবে না।
:::

::: tip
সংখ্যার ধরন বদলালে সেটও বদলায়। $10<x<11$ শর্তে $x\in N$ হলে সেটটি ফাঁকা, কিন্তু $x\in R$ হলে $10.1,\ 10.25,\ 10.5$ সহ অসংখ্য সংখ্যা আছে; তখন সেটটি অসীম। তাই আগে দেখো $x$ কোন সেট থেকে নেওয়া।
:::

::: tree উপাদান সংখ্যা অনুযায়ী সেটের ধরন
- **সেট**
  - **সসীম সেট** — গোনা শেষ হয়
    - **ফাঁকা সেট** — উপাদান $0$টি; $\varnothing$
    - **অন্যান্য সসীম সেট** — যেমন $\{3,5,7\}$, উপাদান $3$টি
  - **অসীম সেট** — গোনা শেষ হয় না; যেমন $N,\ Z,\ Q,\ R$
:::
