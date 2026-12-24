::: goals
- অনুক্রম ও ধারা কী, তা বলতে পারবে এবং দুটির পার্থক্য দেখাতে পারবে।
- সমান্তর ধারা চিনতে ও ব্যাখ্যা করতে পারবে।
- সমান্তর ধারার $n$ তম পদ ও প্রথম $n$ সংখ্যক পদের সমষ্টির সূত্র গঠন করে সমস্যায় প্রয়োগ করতে পারবে।
- স্বাভাবিক সংখ্যার বর্গের সমষ্টি ও ঘনের সমষ্টি নির্ণয় করতে পারবে।
- ধারার কোন সমস্যায় কোন সূত্র লাগবে, তা বেছে নিয়ে সমাধান করতে পারবে।
- গুণোত্তর ধারার $n$ তম পদ ও প্রথম $n$ সংখ্যক পদের সমষ্টির সূত্র গঠন করে সমস্যায় প্রয়োগ করতে পারবে।
:::

## ১৩.১ অনুক্রম ও ধারা

শ্রেণিকক্ষে রোল নম্বর $1, 2, 3, \ldots$ ধরে ডাকা হয়, সিঁড়ির ধাপ একটির পর একটি ওঠে, মাটির ব্যাংকে কেউ প্রতি সপ্তাহে আগের চেয়ে $5$ টাকা বেশি জমায়। সবখানেই একটি **ক্রম** আছে — কে আগে, কে পরে, আর পরেরটি কেমন হবে, তা একটি নিয়ম বলে দেয়। সংখ্যাকে এভাবে নিয়ম মেনে সাজালে হয় *অনুক্রম*, আর সেই সংখ্যাগুলো যোগ চিহ্ন দিয়ে জুড়লে হয় *ধারা*। পুরো অধ্যায়ের পথটি এক নজরে দেখে নাও।

::: tree এক ছবিতে পুরো অধ্যায়
- **অনুক্রম** — নিয়ম মেনে সাজানো রাশি: $1,3,5,7,\ldots$
  - **ধারা** — পদগুলোর মাঝে $+$ চিহ্ন: $1+3+5+7+\cdots$
    - **সমান্তর ধারা** — পরপর দুই পদের পার্থক্য সমান; $n$ তম পদ ও সমষ্টির সূত্র
    - **গুণোত্তর ধারা** — পরপর দুই পদের অনুপাত সমান; $n$ তম পদ ও সমষ্টির সূত্র
    - **বিশেষ সমষ্টি** — স্বাভাবিক সংখ্যার, তাদের বর্গের ও ঘনের সমষ্টি
:::

### অনুক্রম (Sequence)

::: concept নিয়মটা একটা যন্ত্রের মতো
ধরো, একটি যন্ত্রে যে স্বাভাবিক সংখ্যা দাও, সেটি দ্বিগুণ হয়ে বেরিয়ে আসে। $1$ দিলে $2$, $2$ দিলে $4$, $3$ দিলে $6$, $4$ দিলে $8$ — আর $n$ দিলে $2n$। এভাবে স্বাভাবিক সংখ্যার সেট $\{1,2,3,\ldots\}$ থেকে জোড় সংখ্যার সেট $\{2,4,6,\ldots\}$ পাওয়া গেল, এবং প্রতিটি সংখ্যার **জায়গা ঠিক করা**: $6$ আছে তৃতীয় স্থানে, কারণ $3$ দিলেই $6$ আসে।
:::

::: fig চিত্র: প্রতিটি স্বাভাবিক সংখ্যা $n$ তার দ্বিগুণ $2n$-এর সাথে যুক্ত
<svg viewBox="0 0 530 160" width="500" class="anim">
<text x="118" y="44" class="bn tA" text-anchor="end">স্বাভাবিক সংখ্যা</text>
<text x="118" y="134" class="bn tB" text-anchor="end">জোড় সংখ্যা</text>
<rect x="135" y="24" width="40" height="30" rx="6" class="fillA sA s1"/>
<text x="155" y="44" class="num s1" text-anchor="middle">1</text>
<line x1="155" y1="58" x2="155" y2="108" class="arrow s1"/>
<text x="162" y="86" class="num small s1">×2</text>
<rect x="135" y="114" width="40" height="30" rx="6" class="fillB sB s1"/>
<text x="155" y="134" class="num s1" text-anchor="middle">2</text>
<rect x="195" y="24" width="40" height="30" rx="6" class="fillA sA s2"/>
<text x="215" y="44" class="num s2" text-anchor="middle">2</text>
<line x1="215" y1="58" x2="215" y2="108" class="arrow s2"/>
<text x="222" y="86" class="num small s2">×2</text>
<rect x="195" y="114" width="40" height="30" rx="6" class="fillB sB s2"/>
<text x="215" y="134" class="num s2" text-anchor="middle">4</text>
<rect x="255" y="24" width="40" height="30" rx="6" class="fillA sA s3"/>
<text x="275" y="44" class="num s3" text-anchor="middle">3</text>
<line x1="275" y1="58" x2="275" y2="108" class="arrow s3"/>
<text x="282" y="86" class="num small s3">×2</text>
<rect x="255" y="114" width="40" height="30" rx="6" class="fillB sB s3"/>
<text x="275" y="134" class="num s3" text-anchor="middle">6</text>
<rect x="315" y="24" width="40" height="30" rx="6" class="fillA sA s4"/>
<text x="335" y="44" class="num s4" text-anchor="middle">4</text>
<line x1="335" y1="58" x2="335" y2="108" class="arrow s4"/>
<text x="342" y="86" class="num small s4">×2</text>
<rect x="315" y="114" width="40" height="30" rx="6" class="fillB sB s4"/>
<text x="335" y="134" class="num s4" text-anchor="middle">8</text>
<text x="395" y="44" class="num s5" text-anchor="middle">…</text>
<text x="395" y="134" class="num s5" text-anchor="middle">…</text>
<rect x="435" y="24" width="40" height="30" rx="6" class="fillA sA s6"/>
<text x="455" y="44" class="lbl s6" text-anchor="middle">n</text>
<line x1="455" y1="58" x2="455" y2="108" class="arrow s6"/>
<text x="462" y="86" class="num small s6">×2</text>
<rect x="435" y="114" width="40" height="30" rx="6" class="fillB sB s6"/>
<text x="455" y="134" class="lbl s6" text-anchor="middle">2n</text>
<text x="510" y="44" class="num s7" text-anchor="middle">…</text>
<text x="510" y="134" class="num s7" text-anchor="middle">…</text>
</svg>
:::

::: formula অনুক্রম (Sequence)
কতকগুলো রাশিকে যদি একটি নির্দিষ্ট নিয়মে একের পর এক এমনভাবে সাজানো হয় যে, প্রতিটি রাশি তার আগের ও পরের রাশির সাথে কীভাবে সম্পর্কিত তা জানা যায়, তবে সাজানো রাশিগুলোকে **অনুক্রম** বলে।

অনুক্রমের প্রতিটি রাশি একটি **পদ** (term)। স্থান অনুযায়ী তাদের নাম প্রথম পদ, দ্বিতীয় পদ, তৃতীয় পদ, …, $n$ তম পদ।
:::

যেমন, $1,3,5,7,\ldots$ অনুক্রমে প্রথম পদ $=1$, দ্বিতীয় পদ $=3$, তৃতীয় পদ $=5$, চতুর্থ পদ $=7$।

### সাধারণ পদ ও লেখার পদ্ধতি

উপরের যন্ত্রটি আসলে একটি **ফাংশন**: প্রতিটি স্বাভাবিক সংখ্যা $n$-এর জন্য ঠিক একটি মান $f(n)=2n$ পাওয়া যায়। $n$ তম পদের এই রাশিটিই অনুক্রমের পরিচয়পত্র — এটি জানা থাকলে যেকোনো পদ সরাসরি বের করা যায়।

::: formula সাধারণ পদ (General term)
অনুক্রমের $n$ তম পদকে $n$-এর মাধ্যমে প্রকাশ করলে তাকে **সাধারণ পদ** বলে। এতে $n=1,2,3,\ldots$ বসালে একে একে সব পদ পাওয়া যায়।

$f(n)=2n$ হলে সাধারণ পদ $2n$, আর অনুক্রমটি তিনভাবে লেখা যায়:
$$\{2n\},\ n=1,2,3,\ldots \qquad\text{বা}\qquad \{2n\}_{n=1}^{+\infty} \qquad\text{বা}\qquad \{2n\}$$
:::

$\{2n\}_{n=1}^{+\infty}$ চিহ্নটির নিচের $n=1$ বলে কোথা থেকে শুরু, আর উপরের $+\infty$ বলে পদ কখনো শেষ হয় না, অর্থাৎ পদসংখ্যা অসীম।

নিচে চারটি পরিচিত অনুক্রম ও তাদের সাধারণ পদ:

| অনুক্রম | সাধারণ পদ | নিয়মটি কথায় |
|:---|:---:|:---|
| $1,\ 2,\ 3,\ \ldots,\ n,\ \ldots$ | $n$ | স্বাভাবিক সংখ্যা নিজেই |
| $1,\ 3,\ 5,\ \ldots,\ 2n-1,\ \ldots$ | $2n-1$ | দ্বিগুণ থেকে $1$ কম — বিজোড় সংখ্যা |
| $1,\ 4,\ 9,\ \ldots,\ n^2,\ \ldots$ | $n^2$ | স্থানসংখ্যার বর্গ |
| $\dfrac12,\ \dfrac23,\ \dfrac34,\ \ldots,\ \dfrac{n}{n+1},\ \ldots$ | $\dfrac{n}{n+1}$ | লব স্থানসংখ্যা, হর তার চেয়ে $1$ বেশি |

::: fig চিত্র: $1,\ 4,\ 9,\ 16$ — বিন্দু দিয়ে সাজানো বর্গ; কমলা বিন্দুগুলো প্রতি ধাপে নতুন যোগ হয়েছে ($1,3,5,7$টি)
<svg viewBox="0 0 360 145" width="380" class="anim">
<circle cx="30" cy="100" r="6" class="fillB sB s1"/>
<text x="30" y="130" class="num b s1" text-anchor="middle">1² = 1</text>
<circle cx="90" cy="100" r="6" class="fillA sA s2"/>
<circle cx="110" cy="100" r="6" class="fillB sB s2"/>
<circle cx="90" cy="80" r="6" class="fillB sB s2"/>
<circle cx="110" cy="80" r="6" class="fillB sB s2"/>
<text x="100" y="130" class="num b s2" text-anchor="middle">2² = 4</text>
<circle cx="170" cy="100" r="6" class="fillA sA s3"/>
<circle cx="190" cy="100" r="6" class="fillA sA s3"/>
<circle cx="210" cy="100" r="6" class="fillB sB s3"/>
<circle cx="170" cy="80" r="6" class="fillA sA s3"/>
<circle cx="190" cy="80" r="6" class="fillA sA s3"/>
<circle cx="210" cy="80" r="6" class="fillB sB s3"/>
<circle cx="170" cy="60" r="6" class="fillB sB s3"/>
<circle cx="190" cy="60" r="6" class="fillB sB s3"/>
<circle cx="210" cy="60" r="6" class="fillB sB s3"/>
<text x="190" y="130" class="num b s3" text-anchor="middle">3² = 9</text>
<circle cx="270" cy="100" r="6" class="fillA sA s4"/>
<circle cx="290" cy="100" r="6" class="fillA sA s4"/>
<circle cx="310" cy="100" r="6" class="fillA sA s4"/>
<circle cx="330" cy="100" r="6" class="fillB sB s4"/>
<circle cx="270" cy="80" r="6" class="fillA sA s4"/>
<circle cx="290" cy="80" r="6" class="fillA sA s4"/>
<circle cx="310" cy="80" r="6" class="fillA sA s4"/>
<circle cx="330" cy="80" r="6" class="fillB sB s4"/>
<circle cx="270" cy="60" r="6" class="fillA sA s4"/>
<circle cx="290" cy="60" r="6" class="fillA sA s4"/>
<circle cx="310" cy="60" r="6" class="fillA sA s4"/>
<circle cx="330" cy="60" r="6" class="fillB sB s4"/>
<circle cx="270" cy="40" r="6" class="fillB sB s4"/>
<circle cx="290" cy="40" r="6" class="fillB sB s4"/>
<circle cx="310" cy="40" r="6" class="fillB sB s4"/>
<circle cx="330" cy="40" r="6" class="fillB sB s4"/>
<text x="300" y="130" class="num b s4" text-anchor="middle">4² = 16</text>
</svg>
:::

::: cards পদসংখ্যা অনুযায়ী দুই রকম অনুক্রম
- **অসীম অনুক্রম**
  পদ শেষ হয় না; শেষে $\ldots$ থাকে। যেমন $2,4,6,\ldots,2n,\ldots$
- **সসীম অনুক্রম**
  নির্দিষ্ট সংখ্যক পদের পর থেমে যায়। যেমন $1,\dfrac12,\dfrac13,\ldots,\dfrac1n$ — এর শেষ পদ $\dfrac1n$, পদসংখ্যা $n$
:::

::: warn
শেষের $\ldots$ চিহ্নটি খেয়াল করো। $1,\dfrac12,\ldots,\dfrac1n$ সসীম, কিন্তু $1,\dfrac12,\ldots,\dfrac1n,\ldots$ অসীম — শুধু শেষের তিন বিন্দুর কারণে অর্থ বদলে যায়।
:::

### সাধারণ পদ থেকে অনুক্রম

::: steps সাধারণ পদ দেওয়া থাকলে অনুক্রম লেখার ধাপ
1. **মান বসাও:** সাধারণ পদে সব $n$-এর জায়গায় $1$ বসিয়ে প্রথম পদ পাও।
2. **এগিয়ে যাও:** একইভাবে $n=2,3,4$ বসিয়ে পরের পদগুলো বের করো।
3. **সাজিয়ে লেখো:** কমা দিয়ে পদগুলো লেখো, তারপর $\ldots$, সাধারণ পদ, আবার $\ldots$ দাও।
:::

::: example অতিরিক্ত উদাহরণ ১
একটি অনুক্রমের সাধারণ পদ $3n-1$। (ক) অনুক্রমটি লেখো। (খ) $20$ তম পদ কত? (গ) $74$ অনুক্রমটির কততম পদ? (ঘ) $100$ কি এর কোনো পদ?

::: sol
**(ক)** $n=1,2,3,4$ বসিয়ে পাই,
$$\begin{aligned}
\text{প্রথম পদ} &= 3\times1-1=2 \\
\text{দ্বিতীয় পদ} &= 3\times2-1=5 \\
\text{তৃতীয় পদ} &= 3\times3-1=8 \\
\text{চতুর্থ পদ} &= 3\times4-1=11
\end{aligned}$$
অনুক্রমটি $2,\ 5,\ 8,\ 11,\ \ldots,\ 3n-1,\ \ldots$

**(খ)** $20$ তম পদ $=3\times20-1=59$

**(গ)** ধরি, $n$ তম পদ $=74$।
$$\begin{aligned}
3n-1 &= 74 \\
3n &= 75 \\
n &= 25
\end{aligned}$$
$\therefore$ $74$ হলো $25$ তম পদ।

**(ঘ)** $3n-1=100$ হলে $3n=101$, অর্থাৎ $n=\dfrac{101}{3}$, যা স্বাভাবিক সংখ্যা নয়। তাই $100$ এই অনুক্রমের পদ নয়।

**উত্তর:** (ক) $2,5,8,11,\ldots,3n-1,\ldots$; (খ) $59$; (গ) $25$ তম; (ঘ) না
:::
:::

### অনুক্রম থেকে সাধারণ পদ

এবার উল্টো কাজ: কয়েকটি পদ দেখে নিয়ম খুঁজে বের করা। প্রতিটি পদের উপরে তার স্থানসংখ্যা $1,2,3,\ldots$ লিখে ভাবো — *স্থানসংখ্যার সাথে কী করলে পদটি পাওয়া যায়?*

::: example অতিরিক্ত উদাহরণ ২
পদগুলোর সরলতম নিয়ম ধরে সাধারণ পদ নির্ণয় করো:

(ক) $3,\ 7,\ 11,\ 15,\ \ldots$ $\quad$ (খ) $2,\ 5,\ 10,\ 17,\ \ldots$ $\quad$ (গ) $1,\ -\dfrac23,\ \dfrac35,\ -\dfrac47,\ \ldots$

::: sol
**(ক)** প্রতিবার $4$ করে বাড়ছে, তাই $4n$-এর সাথে তুলনা করি। $4n$-এর মান $4,8,12,16,\ldots$; প্রতিটি পদ তার চেয়ে $1$ কম।

$\therefore$ সাধারণ পদ $=4n-1$

**(খ)** $n^2$-এর মান $1,4,9,16,\ldots$; প্রতিটি পদ তার চেয়ে $1$ বেশি: $1+1,\ 4+1,\ 9+1,\ 16+1$।

$\therefore$ সাধারণ পদ $=n^2+1$

**(গ)** তিনটি অংশ আলাদা করে দেখি। প্রথম পদটি $\dfrac11$ লিখলে,

- লব: $1,2,3,4,\ldots$ অর্থাৎ $n$
- হর: $1,3,5,7,\ldots$ অর্থাৎ $2n-1$
- চিহ্ন: $+,-,+,-,\ldots$; বিজোড় স্থানে ধনাত্মক, জোড় স্থানে ঋণাত্মক, অর্থাৎ $(-1)^{n+1}$

$\therefore$ সাধারণ পদ $=(-1)^{n+1}\dfrac{n}{2n-1}$

**উত্তর:** (ক) $4n-1$; (খ) $n^2+1$; (গ) $(-1)^{n+1}\dfrac{n}{2n-1}$
:::
:::

::: tip চিহ্ন পাল্টানোর কৌশল
$(-1)$-এর ঘাত জোড় হলে মান $+1$, বিজোড় হলে $-1$।

- প্রথম পদ **ধনাত্মক** চাইলে $(-1)^{n+1}$ বা $(-1)^{n-1}$; দুটির মান সবসময় সমান, কারণ ঘাত দুটির পার্থক্য $2$।
- প্রথম পদ **ঋণাত্মক** চাইলে $(-1)^{n}$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৫০)
**ক)** সাধারণ পদ দেওয়া আছে; অনুক্রমগুলো লেখো:

(১) $\dfrac1n$ $\quad$ (২) $\dfrac{n-1}{n+1}$ $\quad$ (৩) $\dfrac{1}{2^n}$ $\quad$ (৪) $\dfrac{1}{2^{n-1}}$ $\quad$ (৫) $(-1)^{n+1}\dfrac{n}{n+1}$ $\quad$ (৬) $(-1)^{n-1}\dfrac{n}{2n+1}$

**খ)** নিজের পছন্দমতো একটি সাধারণ পদ লিখে তার অনুক্রমটি লেখো।

::: sol
**ক)** প্রতিটিতে $n=1,2,3,4$ বসাই।

**(১)** $\dfrac11,\ \dfrac12,\ \dfrac13,\ \dfrac14$

অনুক্রম: $1,\ \dfrac12,\ \dfrac13,\ \dfrac14,\ \ldots,\ \dfrac1n,\ \ldots$

**(২)** $\dfrac{1-1}{1+1}=0,\quad \dfrac{2-1}{2+1}=\dfrac13,\quad \dfrac{3-1}{3+1}=\dfrac24=\dfrac12,\quad \dfrac{4-1}{4+1}=\dfrac35$

অনুক্রম: $0,\ \dfrac13,\ \dfrac12,\ \dfrac35,\ \ldots,\ \dfrac{n-1}{n+1},\ \ldots$

**(৩)** $\dfrac1{2^1}=\dfrac12,\quad \dfrac1{2^2}=\dfrac14,\quad \dfrac1{2^3}=\dfrac18,\quad \dfrac1{2^4}=\dfrac1{16}$

অনুক্রম: $\dfrac12,\ \dfrac14,\ \dfrac18,\ \dfrac1{16},\ \ldots,\ \dfrac1{2^n},\ \ldots$

**(৪)** $\dfrac1{2^{0}}=1,\quad \dfrac1{2^{1}}=\dfrac12,\quad \dfrac1{2^{2}}=\dfrac14,\quad \dfrac1{2^{3}}=\dfrac18$

অনুক্রম: $1,\ \dfrac12,\ \dfrac14,\ \dfrac18,\ \ldots,\ \dfrac1{2^{n-1}},\ \ldots$

**(৫)**
$$\begin{aligned}
n=1:&\quad (-1)^{2}\cdot\frac{1}{1+1}=\frac12 \\
n=2:&\quad (-1)^{3}\cdot\frac{2}{2+1}=-\frac23 \\
n=3:&\quad (-1)^{4}\cdot\frac{3}{3+1}=\frac34 \\
n=4:&\quad (-1)^{5}\cdot\frac{4}{4+1}=-\frac45
\end{aligned}$$
অনুক্রম: $\dfrac12,\ -\dfrac23,\ \dfrac34,\ -\dfrac45,\ \ldots,\ (-1)^{n+1}\dfrac{n}{n+1},\ \ldots$

**(৬)**
$$\begin{aligned}
n=1:&\quad (-1)^{0}\cdot\frac{1}{2\times1+1}=\frac13 \\
n=2:&\quad (-1)^{1}\cdot\frac{2}{2\times2+1}=-\frac25 \\
n=3:&\quad (-1)^{2}\cdot\frac{3}{2\times3+1}=\frac37 \\
n=4:&\quad (-1)^{3}\cdot\frac{4}{2\times4+1}=-\frac49
\end{aligned}$$
অনুক্রম: $\dfrac13,\ -\dfrac25,\ \dfrac37,\ -\dfrac49,\ \ldots,\ (-1)^{n-1}\dfrac{n}{2n+1},\ \ldots$

**খ)** এর উত্তর একেকজনের একেক রকম হবে। তিনটি নমুনা:

| সাধারণ পদ | অনুক্রম |
|:---:|:---|
| $n(n+1)$ | $2,\ 6,\ 12,\ 20,\ \ldots,\ n(n+1),\ \ldots$ |
| $\dfrac{n}{2n-1}$ | $1,\ \dfrac23,\ \dfrac35,\ \dfrac47,\ \ldots,\ \dfrac{n}{2n-1},\ \ldots$ |
| $(-1)^n n^2$ | $-1,\ 4,\ -9,\ 16,\ \ldots,\ (-1)^n n^2,\ \ldots$ |
:::
:::

::: warn
$\dfrac1{2^{n}}$ আর $\dfrac1{2^{n-1}}$ গুলিয়ে ফেলো না। প্রথমটি শুরু হয় $\dfrac12$ থেকে, দ্বিতীয়টি $1$ থেকে, কারণ $2^{0}=1$ ($0$ নয়)। $n=1$ বসিয়ে প্রথম পদটি সবসময় মিলিয়ে নাও।
:::
