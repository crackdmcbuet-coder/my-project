## অনুশীলনী ৬.২

::: tip এই অনুশীলনীতে যা যা লাগবে
- **শব্দ থেকে চিহ্ন:** «কম» $\to\ <$; «বেশি» $\to\ >$; «বেশি নয়», «অনূর্ধ্ব», «সর্বাধিক» $\to\ \le$; «কমপক্ষে» $\to\ \ge$।
- **দূরত্ব ও বেগ:** দূরত্ব $=$ বেগ $\times$ সময়, সময় $=\dfrac{\text{দূরত্ব}}{\text{বেগ}}$, গড় বেগ $=\dfrac{\text{মোট দূরত্ব}}{\text{মোট সময়}}$।
- **ক্ষেত্রফল:** আয়তক্ষেত্রের ক্ষেত্রফল $=$ দৈর্ঘ্য $\times$ প্রস্থ।
- **স্বাভাবিক শর্ত:** দূরত্ব, ওজন, দৈর্ঘ্য, বয়স ধনাত্মক; নোটের সংখ্যা পূর্ণসংখ্যা। অসমতা সমাধানের পর এই শর্তগুলোও মিলিয়ে নাও।
:::

প্রশ্ন ১–৫ এর নির্দেশ: সমস্যাগুলো অসমতার মাধ্যমে প্রকাশ করো এবং $x$-এর সম্ভাব্য মান নির্ণয় করো।

::: q ১
এক বালক ঘণ্টায় $x$ কিমি বেগে $3$ ঘণ্টা হাঁটল এবং ঘণ্টায় $(x+2)$ কিমি বেগে $\dfrac12$ ঘণ্টা দৌড়াল এবং তার অতিক্রান্ত পথ $29$ কিমি এর কম।
:::
::: sol
দূরত্ব $=$ বেগ $\times$ সময় সূত্র থেকে,

- হেঁটে অতিক্রান্ত পথ $= 3x$ কিমি
- দৌড়ে অতিক্রান্ত পথ $= \dfrac12(x+2)$ কিমি

মোট পথ $29$ কিমি এর **কম**, তাই চিহ্ন হবে $<$। প্রশ্নমতে,

$$\begin{aligned}
& 3x+\frac{x+2}{2}<29 \\
\Rightarrow\ & 6x+x+2<58 && [\text{উভয়পক্ষকে } 2 \text{ দিয়ে গুণ করে}] \\
\Rightarrow\ & 7x+2<58 \\
\Rightarrow\ & 7x<56 && [\text{উভয়পক্ষ থেকে } 2 \text{ বিয়োগ করে}] \\
\Rightarrow\ & x<8 && [\text{উভয়পক্ষকে } 7 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

বালকটি হেঁটেছে, তাই বেগ ধনাত্মক, অর্থাৎ $x>0$। $\therefore 0<x<8$

::: fig চিত্র: $x$-এর সম্ভাব্য মান $0<x<8$
<svg viewBox="0 0 480 98" width="440" class="anim">
<rect x="50.0" y="52" width="296.0" height="12" class="fillA nostroke s2"/>
<line x1="16" y1="58" x2="464" y2="58" class="axis arrow2"/>
<line x1="50.0" y1="53" x2="50.0" y2="63" class="axis"/>
<text x="50.0" y="84" class="num" text-anchor="middle">0</text>
<line x1="87.0" y1="53" x2="87.0" y2="63" class="axis"/>
<text x="87.0" y="84" class="num" text-anchor="middle">1</text>
<line x1="124.0" y1="53" x2="124.0" y2="63" class="axis"/>
<text x="124.0" y="84" class="num" text-anchor="middle">2</text>
<line x1="161.0" y1="53" x2="161.0" y2="63" class="axis"/>
<text x="161.0" y="84" class="num" text-anchor="middle">3</text>
<line x1="198.0" y1="53" x2="198.0" y2="63" class="axis"/>
<text x="198.0" y="84" class="num" text-anchor="middle">4</text>
<line x1="235.0" y1="53" x2="235.0" y2="63" class="axis"/>
<text x="235.0" y="84" class="num" text-anchor="middle">5</text>
<line x1="272.0" y1="53" x2="272.0" y2="63" class="axis"/>
<text x="272.0" y="84" class="num" text-anchor="middle">6</text>
<line x1="309.0" y1="53" x2="309.0" y2="63" class="axis"/>
<text x="309.0" y="84" class="num" text-anchor="middle">7</text>
<line x1="346.0" y1="53" x2="346.0" y2="63" class="axis"/>
<text x="346.0" y="84" class="num" text-anchor="middle">8</text>
<line x1="383.0" y1="53" x2="383.0" y2="63" class="axis"/>
<text x="383.0" y="84" class="num" text-anchor="middle">9</text>
<line x1="420.0" y1="53" x2="420.0" y2="63" class="axis"/>
<text x="420.0" y="84" class="num" text-anchor="middle">10</text>
<line x1="50.0" y1="58" x2="346.0" y2="58" pathLength="1" class="draw s2 thick sA"/>
<circle cx="50.0" cy="58" r="5.5" class="fillW s1"/>
<circle cx="346.0" cy="58" r="5.5" class="fillW s1"/>
<text x="198.0" y="36" class="num tA s3" text-anchor="middle">0 &lt; x &lt; 8</text>
</svg>
:::

**যাচাই:** $x=8$ হলে পথ $=24+5=29$ কিমি, যা $29$ এর কম নয়; $x=7$ হলে পথ $=21+4.5=25.5$ কিমি, যা $29$ এর কম।

**উত্তর:** অসমতা $3x+\dfrac{x+2}{2}<29$; সম্ভাব্য মান $0<x<8$।
:::

::: q ২
একটি বোর্ডিংয়ে রোজ $4x$ কেজি চাল এবং $(x-3)$ কেজি ডাল লাগে এবং চাল ও ডাল মিলে $40$ কেজির বেশি লাগে না।
:::
::: sol
রোজ চাল ও ডাল মিলে লাগে $4x+(x-3)$ কেজি। এটি $40$ এর **বেশি নয়**, অর্থাৎ $40$ এর সমান বা ছোট; তাই চিহ্ন হবে $\le$। প্রশ্নমতে,

$$\begin{aligned}
& 4x+(x-3)\le 40 \\
\Rightarrow\ & 5x-3\le 40 \\
\Rightarrow\ & 5x\le 43 && [\text{উভয়পক্ষে } 3 \text{ যোগ করে}] \\
\Rightarrow\ & x\le \frac{43}{5} && [\text{উভয়পক্ষকে } 5 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

আবার রোজ ডাল লাগে, তাই ডালের পরিমাণ ধনাত্মক: $x-3>0$, অর্থাৎ $x>3$। (এতে চালের পরিমাণ $4x$-ও ধনাত্মক হয়।)

$\therefore 3<x\le \dfrac{43}{5}$

::: fig চিত্র: $x$-এর সম্ভাব্য মান $3<x\le 8.6$
<svg viewBox="0 0 480 98" width="440" class="anim">
<rect x="161.0" y="52" width="207.2" height="12" class="fillA nostroke s2"/>
<line x1="16" y1="58" x2="464" y2="58" class="axis arrow2"/>
<line x1="50.0" y1="53" x2="50.0" y2="63" class="axis"/>
<text x="50.0" y="84" class="num" text-anchor="middle">0</text>
<line x1="87.0" y1="53" x2="87.0" y2="63" class="axis"/>
<text x="87.0" y="84" class="num" text-anchor="middle">1</text>
<line x1="124.0" y1="53" x2="124.0" y2="63" class="axis"/>
<text x="124.0" y="84" class="num" text-anchor="middle">2</text>
<line x1="161.0" y1="53" x2="161.0" y2="63" class="axis"/>
<text x="161.0" y="84" class="num" text-anchor="middle">3</text>
<line x1="198.0" y1="53" x2="198.0" y2="63" class="axis"/>
<text x="198.0" y="84" class="num" text-anchor="middle">4</text>
<line x1="235.0" y1="53" x2="235.0" y2="63" class="axis"/>
<text x="235.0" y="84" class="num" text-anchor="middle">5</text>
<line x1="272.0" y1="53" x2="272.0" y2="63" class="axis"/>
<text x="272.0" y="84" class="num" text-anchor="middle">6</text>
<line x1="309.0" y1="53" x2="309.0" y2="63" class="axis"/>
<text x="309.0" y="84" class="num" text-anchor="middle">7</text>
<line x1="346.0" y1="53" x2="346.0" y2="63" class="axis"/>
<text x="346.0" y="84" class="num" text-anchor="middle">8</text>
<line x1="383.0" y1="53" x2="383.0" y2="63" class="axis"/>
<text x="383.0" y="84" class="num" text-anchor="middle">9</text>
<line x1="420.0" y1="53" x2="420.0" y2="63" class="axis"/>
<text x="420.0" y="84" class="num" text-anchor="middle">10</text>
<line x1="161.0" y1="58" x2="368.2" y2="58" pathLength="1" class="draw s2 thick sA"/>
<circle cx="161.0" cy="58" r="5.5" class="fillW s1"/>
<circle cx="368.2" cy="58" r="5.5" class="dot s1"/>
<text x="264.6" y="36" class="num tA s3" text-anchor="middle">3 &lt; x ≤ 8.6</text>
</svg>
:::

**যাচাই:** $x=\dfrac{43}{5}=8.6$ হলে চাল $34.4$ কেজি ও ডাল $5.6$ কেজি, মোট ঠিক $40$ কেজি।

**উত্তর:** অসমতা $4x+(x-3)\le 40$; সমাধান $x\le\dfrac{43}{5}$, আর ডালের পরিমাণ ধনাত্মক বলে সম্ভাব্য মান $3<x\le\dfrac{43}{5}$।
:::

::: warn
শুধু $x\le\dfrac{43}{5}$ লিখলে $x=2$-ও চলে আসে, অথচ তখন ডাল লাগে $2-3=-1$ কেজি, যা অসম্ভব। বিয়োগ চিহ্নওয়ালা রাশি থাকলে সেটি ধনাত্মক কি না দেখে নাও।
:::

::: q ৩
সোহরাব সাহেব $70$ টাকা কেজি দরে $x$ কেজি আম কিনলেন। তিনি বিক্রেতাকে $500$ টাকার একখানা নোট দিলেন। বিক্রেতা $20$ টাকার $x$ খানা নোটসহ বাকি টাকা ফেরত দিলেন।
:::
::: sol
- $x$ কেজি আমের দাম $=70x$ টাকা
- $20$ টাকার $x$ খানা নোটে ফেরত $=20x$ টাকা

ফেরত টাকার মধ্যে $20x$ টাকা আছে, সঙ্গে আরও কিছু খুচরা থাকতে পারে। তাই আমের দাম ও এই নোটগুলোর মোট মূল্য $500$ টাকার বেশি হতে পারে না। প্রশ্নমতে,

$$\begin{aligned}
& 70x+20x\le 500 \\
\Rightarrow\ & 90x\le 500 \\
\Rightarrow\ & x\le \frac{500}{90} && [\text{উভয়পক্ষকে } 90 \text{ দিয়ে ভাগ করে}] \\
\Rightarrow\ & x\le \frac{50}{9}=5\frac59
\end{aligned}$$

$x$ হলো নোটের সংখ্যা, তাই $x$ ধনাত্মক পূর্ণসংখ্যা। $5\dfrac59$ এর বড় নয় এমন ধনাত্মক পূর্ণসংখ্যা $1,2,3,4,5$।

::: fig চিত্র: $x$-এর সম্ভাব্য মান — কেবল পাঁচটি বিন্দু
<svg viewBox="0 0 480 98" width="440" class="anim">
<line x1="16" y1="58" x2="464" y2="58" class="axis arrow2"/>
<line x1="50.0" y1="53" x2="50.0" y2="63" class="axis"/>
<text x="50.0" y="84" class="num" text-anchor="middle">0</text>
<line x1="96.2" y1="53" x2="96.2" y2="63" class="axis"/>
<text x="96.2" y="84" class="num" text-anchor="middle">1</text>
<line x1="142.5" y1="53" x2="142.5" y2="63" class="axis"/>
<text x="142.5" y="84" class="num" text-anchor="middle">2</text>
<line x1="188.8" y1="53" x2="188.8" y2="63" class="axis"/>
<text x="188.8" y="84" class="num" text-anchor="middle">3</text>
<line x1="235.0" y1="53" x2="235.0" y2="63" class="axis"/>
<text x="235.0" y="84" class="num" text-anchor="middle">4</text>
<line x1="281.2" y1="53" x2="281.2" y2="63" class="axis"/>
<text x="281.2" y="84" class="num" text-anchor="middle">5</text>
<line x1="327.5" y1="53" x2="327.5" y2="63" class="axis"/>
<text x="327.5" y="84" class="num" text-anchor="middle">6</text>
<line x1="373.8" y1="53" x2="373.8" y2="63" class="axis"/>
<text x="373.8" y="84" class="num" text-anchor="middle">7</text>
<line x1="420.0" y1="53" x2="420.0" y2="63" class="axis"/>
<text x="420.0" y="84" class="num" text-anchor="middle">8</text>
<circle cx="96.2" cy="58" r="5.5" class="dot s1"/>
<circle cx="142.5" cy="58" r="5.5" class="dot s1"/>
<circle cx="188.8" cy="58" r="5.5" class="dot s1"/>
<circle cx="235.0" cy="58" r="5.5" class="dot s1"/>
<circle cx="281.2" cy="58" r="5.5" class="dot s1"/>
<text x="188.8" y="36" class="num tA s2" text-anchor="middle">x = 1, 2, 3, 4, 5</text>
</svg>
:::

**যাচাই:** $x=5$ হলে দাম $350$ টাকা, ফেরত $150$ টাকা; এর মধ্যে $5$ খানা $20$ টাকার নোটে $100$ টাকা ও বাকি $50$ টাকা অন্যভাবে। $x=6$ হলে দাম $420$, ফেরত $80$ টাকা; কিন্তু $6$ খানা নোটেই লাগে $120$ টাকা, যা অসম্ভব।

(নোটের সঙ্গে আরও টাকা ছিলই ধরে নিলে অসমতাটি হয় $90x<500$। তাতেও মানগুলো একই থাকে, কারণ $\dfrac{50}{9}$ পূর্ণসংখ্যা নয়।)

**উত্তর:** অসমতা $70x+20x\le 500$, অর্থাৎ $x\le\dfrac{50}{9}$; সম্ভাব্য মান $x=1,2,3,4,5$ (সর্বাধিক $5$)।
:::

::: q ৪
একটি গাড়ি $4$ ঘণ্টায় যায় $x$ কিমি এবং $5$ ঘণ্টায় যায় $(x+120)$ কিমি। গাড়িটির গড় গতিবেগ ঘণ্টায় $100$ কিমি এর বেশি নয়।
:::
::: sol
যাত্রার দুটি অংশ ধরে মোট হিসাব করি।

| অংশ | সময় (ঘণ্টা) | দূরত্ব (কিমি) |
|---|---|---|
| প্রথম | $4$ | $x$ |
| দ্বিতীয় | $5$ | $x+120$ |
| **মোট** | $9$ | $2x+120$ |

গড় গতিবেগ $=\dfrac{\text{মোট দূরত্ব}}{\text{মোট সময়}}=\dfrac{2x+120}{9}$ কিমি/ঘণ্টা। এটি $100$ এর **বেশি নয়**, তাই প্রশ্নমতে,

$$\begin{aligned}
& \frac{x+(x+120)}{4+5}\le 100 \\
\Rightarrow\ & \frac{2x+120}{9}\le 100 \\
\Rightarrow\ & 2x+120\le 900 && [\text{উভয়পক্ষকে } 9 \text{ দিয়ে গুণ করে}] \\
\Rightarrow\ & 2x\le 780 && [\text{উভয়পক্ষ থেকে } 120 \text{ বিয়োগ করে}] \\
\Rightarrow\ & x\le 390 && [\text{উভয়পক্ষকে } 2 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

গাড়িটি চলেছে, তাই $x>0$। $\therefore 0<x\le 390$

::: fig চিত্র: $x$-এর সম্ভাব্য মান $0<x\le 390$
<svg viewBox="0 0 480 98" width="440" class="anim">
<rect x="50.0" y="52" width="360.8" height="12" class="fillA nostroke s2"/>
<line x1="16" y1="58" x2="464" y2="58" class="axis arrow2"/>
<line x1="50.0" y1="53" x2="50.0" y2="63" class="axis"/>
<text x="50.0" y="84" class="num" text-anchor="middle">0</text>
<line x1="142.5" y1="53" x2="142.5" y2="63" class="axis"/>
<text x="142.5" y="84" class="num" text-anchor="middle">100</text>
<line x1="235.0" y1="53" x2="235.0" y2="63" class="axis"/>
<text x="235.0" y="84" class="num" text-anchor="middle">200</text>
<line x1="327.5" y1="53" x2="327.5" y2="63" class="axis"/>
<text x="327.5" y="84" class="num" text-anchor="middle">300</text>
<line x1="410.8" y1="53" x2="410.8" y2="63" class="axis"/>
<text x="410.8" y="84" class="num" text-anchor="middle">390</text>
<line x1="50.0" y1="58" x2="410.8" y2="58" pathLength="1" class="draw s2 thick sA"/>
<circle cx="50.0" cy="58" r="5.5" class="fillW s1"/>
<circle cx="410.8" cy="58" r="5.5" class="dot s1"/>
<text x="230.4" y="36" class="num tA s3" text-anchor="middle">0 &lt; x ≤ 390</text>
</svg>
:::

**যাচাই:** $x=390$ হলে মোট দূরত্ব $390+510=900$ কিমি এবং গড় বেগ $\dfrac{900}{9}=100$ কিমি/ঘণ্টা, যা অনুমোদিত সর্বোচ্চ মান।

**উত্তর:** অসমতা $\dfrac{x+(x+120)}{9}\le 100$; সম্ভাব্য মান $0<x\le 390$।
:::

::: warn
গড় বেগ মানে দুই অংশের বেগের গড় $\dfrac12\left(\dfrac x4+\dfrac{x+120}{5}\right)$ **নয়**। দুই অংশের সময় সমান না হলে সব সময় মোট দূরত্বকে মোট সময় দিয়ে ভাগ করতে হয়।
:::

::: q ৫
এক টুকরা কাগজের ক্ষেত্রফল $40$ বর্গ সেমি। তা থেকে $x$ সেমি দীর্ঘ এবং $5$ সেমি প্রস্থ বিশিষ্ট আয়তাকার কাগজ কেটে নেওয়া হলো।
:::
::: sol
কেটে নেওয়া আয়তাকার কাগজের ক্ষেত্রফল $=$ দৈর্ঘ্য $\times$ প্রস্থ $=5x$ বর্গ সেমি।

::: fig চিত্র: $40$ বর্গ সেমি কাগজ থেকে $x$ সেমি $\times\,5$ সেমি টুকরো (কাগজটি $8\times5$ মাপের ধরে আঁকা নমুনা)
<svg viewBox="-20 0 330 215" width="310" class="anim">
<rect x="50" y="20" width="240" height="150" class="fillA"/>
<rect x="50" y="20" width="180" height="150" class="fillB sB s1"/>
<line x1="230" y1="20" x2="230" y2="170" pathLength="1" class="draw s2 hl"/>
<text x="140" y="92" class="bn s1" text-anchor="middle">কাটা টুকরো</text>
<text x="140" y="114" class="num s1" text-anchor="middle">5x বর্গ সেমি</text>
<text x="260" y="100" class="bn" text-anchor="middle">বাকি</text>
<line x1="50" y1="184" x2="230" y2="184" class="arrow2 aux s3"/>
<text x="140" y="204" class="num s3" text-anchor="middle">x সেমি</text>
<text x="42" y="99" class="num s3" text-anchor="end">5 সেমি</text>
</svg>
:::

কেটে নেওয়া অংশের ক্ষেত্রফল মূল কাগজের ক্ষেত্রফলের বেশি হতে পারে না। প্রশ্নমতে,

$$\begin{aligned}
& 5x\le 40 \\
\Rightarrow\ & x\le 8 && [\text{উভয়পক্ষকে } 5 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

দৈর্ঘ্য ধনাত্মক, তাই $x>0$। $\therefore 0<x\le 8$

**যাচাই:** $x=8$ হলে কাটা অংশ $5\times8=40$ বর্গ সেমি, অর্থাৎ পুরো কাগজটিই লাগে। $x=9$ হলে লাগে $45$ বর্গ সেমি, যা অসম্ভব।

**উত্তর:** অসমতা $5x\le 40$; সম্ভাব্য মান $0<x\le 8$।
:::

::: tip প্রশ্ন ৫ এর শর্ত নিয়ে দুটি কথা
- কাটার পর কিছু কাগজ অবশ্যই বাকি থাকে ধরলে চিহ্নটি হবে $<$; তখন $5x<40$, অর্থাৎ $0<x<8$।
- দৈর্ঘ্যকে প্রস্থের চেয়ে বড় ধরলে বাড়তি শর্ত আসে $x>5$; তখন $5<x\le 8$।

প্রশ্নে এ দুটির কোনোটি বলা নেই, তাই মূল সমাধানে শুধু ক্ষেত্রফলের শর্ত নেওয়া হয়েছে। বাড়তি শর্ত ধরলে সেটি খাতায় স্পষ্ট লিখে দাও।
:::
