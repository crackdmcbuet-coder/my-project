## ১৩.৩ ধারার বিভিন্ন সূত্র: স্বাভাবিক সংখ্যার বর্গ ও ঘনের সমষ্টি

$1+2+3+\cdots+n$ ধারাটি সমান্তর, তাই এর সমষ্টি $\dfrac{n(n+1)}{2}$ আমরা আগেই পেয়েছি। কিন্তু পদগুলোকে বর্গ বা ঘন করে দিলে কী হয়?

- $1^2+2^2+3^2+4^2+\cdots = 1+4+9+16+\cdots$; পরপর পদের অন্তর $3, 5, 7, \ldots$, সমান নয়।
- $1^3+2^3+3^3+4^3+\cdots = 1+8+27+64+\cdots$; অন্তর $7, 19, 37, \ldots$, এটিও সমান নয়।

অর্থাৎ ধারা দুটি সমান্তর নয়, তাই $\dfrac n2\{2a+(n-1)d\}$ এখানে চলবে না। এদের জন্য আলাদা সূত্র লাগবে। দুটি সূত্রই বের হয় একটি কৌশলে: **একটি অভেদ লিখে পরপর মান বসিয়ে যোগ করা, যাতে মাঝের পদগুলো কাটাকাটি যায়**।

::: concept কাটাকাটির কৌশল
ধরো, তুমি সিঁড়ির $0$ নম্বর ধাপ থেকে $4$ নম্বর ধাপে উঠলে। প্রতি ধাপে কতটা উঠলে তা যোগ করলে মোট উচ্চতা পাওয়া যায়; মাঝের ধাপগুলোর উচ্চতা আলাদা করে জানতে হয় না:

$$(h_1-h_0)+(h_2-h_1)+(h_3-h_2)+(h_4-h_3)=h_4-h_0$$

প্রতিটি মাঝের $h$ একবার যোগ হয়, একবার বিয়োগ হয়। তাই থাকে শুধু শেষেরটি আর প্রথমটি।
:::

::: steps সমষ্টির সূত্র বের করার চার ধাপ
1. **অভেদ বাছাই:** এমন অভেদ নাও, যার বামপক্ষ পরপর দুটি মানের বিয়োগফল আর ডানপক্ষে $r^2$ বা $r^3$ আছে।
2. **মান বসাও:** $r=1,2,3,\ldots,n$ বসিয়ে $n$টি সমীকরণ লেখো।
3. **যোগ করো:** বামপক্ষের মাঝের সব পদ কাটাকাটি যায়, থাকে শুধু দুই প্রান্তের পদ।
4. **$S_n$ আলাদা করো:** জানা সমষ্টি বসিয়ে সমীকরণটি থেকে $S_n$ বের করো।
:::

### প্রথম $n$ সংখ্যক স্বাভাবিক সংখ্যার বর্গের সমষ্টি

::: formula বর্গের সমষ্টির সূত্র
$n$ যেকোনো স্বাভাবিক সংখ্যা হলে,
$$1^2+2^2+3^2+\cdots+n^2=\frac{n(n+1)(2n+1)}{6}$$
:::

#### অভেদ ও কাটাকাটি

ধরি, $S_n=1^2+2^2+3^2+\cdots+n^2$। আমরা জানি, $(r-1)^3=r^3-3r^2+3r-1$। সুতরাং

$$\begin{aligned}
r^3-(r-1)^3 &= r^3-(r^3-3r^2+3r-1) \\
&= 3r^2-3r+1
\end{aligned}$$

আগে $r=1,2,3,4$ বসিয়ে ছোট ক্ষেত্রে দেখো, কোন পদের সাথে কোন পদ কাটা যায়।

::: fig চিত্র: চারটি সমীকরণ যোগ করলে বামপক্ষে শুধু $4^3-0^3$ থাকে
<svg viewBox="0 0 520 262" width="500" class="anim">
<text x="62" y="36" class="num big b tA s1" text-anchor="middle">1³</text>
<text x="101" y="36" class="num big s1" text-anchor="middle">−</text>
<text x="140" y="36" class="num big b  s1" text-anchor="middle">0³</text>
<text x="190" y="36" class="num big s1" text-anchor="middle">=</text>
<text x="222" y="36" class="num big s1">3·1² − 3·1 + 1</text>
<text x="62" y="78" class="num big b tB s2" text-anchor="middle">2³</text>
<text x="101" y="78" class="num big s2" text-anchor="middle">−</text>
<text x="140" y="78" class="num big b tA s2" text-anchor="middle">1³</text>
<text x="190" y="78" class="num big s2" text-anchor="middle">=</text>
<text x="222" y="78" class="num big s2">3·2² − 3·2 + 1</text>
<text x="62" y="120" class="num big b tD s3" text-anchor="middle">3³</text>
<text x="101" y="120" class="num big s3" text-anchor="middle">−</text>
<text x="140" y="120" class="num big b tB s3" text-anchor="middle">2³</text>
<text x="190" y="120" class="num big s3" text-anchor="middle">=</text>
<text x="222" y="120" class="num big s3">3·3² − 3·3 + 1</text>
<text x="62" y="162" class="num big b  s4" text-anchor="middle">4³</text>
<text x="101" y="162" class="num big s4" text-anchor="middle">−</text>
<text x="140" y="162" class="num big b tD s4" text-anchor="middle">3³</text>
<text x="190" y="162" class="num big s4" text-anchor="middle">=</text>
<text x="222" y="162" class="num big s4">3·4² − 3·4 + 1</text>
<line x1="46" y1="40" x2="78" y2="22" class="thick sA s5"/>
<line x1="124" y1="82" x2="156" y2="64" class="thick sA s5"/>
<line x1="80" y1="39" x2="122" y2="63" class="dash sA s5"/>
<line x1="46" y1="82" x2="78" y2="64" class="thick sB s6"/>
<line x1="124" y1="124" x2="156" y2="106" class="thick sB s6"/>
<line x1="80" y1="81" x2="122" y2="105" class="dash sB s6"/>
<line x1="46" y1="124" x2="78" y2="106" class="thick sD s7"/>
<line x1="124" y1="166" x2="156" y2="148" class="thick sD s7"/>
<line x1="80" y1="123" x2="122" y2="147" class="dash sD s7"/>
<text x="400" y="92" class="bn small s5">একই রঙের জোড়া</text><text x="400" y="110" class="bn small s5">কাটাকাটি যায়</text>
<line x1="30" y1="182" x2="490" y2="182" class="s8"/>
<rect x="30" y="194" width="460" height="44" rx="6" class="fillC sC s8"/>
<text x="101" y="222" class="num big b s8" text-anchor="middle">4³ − 0³</text><text x="190" y="222" class="num big s8" text-anchor="middle">=</text>
<text x="212" y="222" class="num s8">3(1²+2²+3²+4²) − 3(1+2+3+4) + 4</text></svg>
:::

মিলিয়ে দেখো: বামপক্ষ $=64$ এবং ডানপক্ষ $=3\times30-3\times10+4=64$।

#### সাধারণ প্রমাণ

অভেদটিতে $r=1,2,3,\ldots,n$ পর্যায়ক্রমে বসিয়ে পাই,

$$\begin{aligned}
1^3-0^3 &= 3\cdot1^2-3\cdot1+1 \\
2^3-1^3 &= 3\cdot2^2-3\cdot2+1 \\
3^3-2^3 &= 3\cdot3^2-3\cdot3+1 \\
&\ \,\vdots \\
n^3-(n-1)^3 &= 3\cdot n^2-3\cdot n+1
\end{aligned}$$

$n$টি সমীকরণ যোগ করি। বামপক্ষে থাকে $n^3-0^3=n^3$। ডানপক্ষে তিনটি আলাদা দল হয়:

$$n^3=3(1^2+2^2+\cdots+n^2)-3(1+2+\cdots+n)+\underbrace{(1+1+\cdots+1)}_{n\text{টি}}$$

প্রথম বন্ধনীটি $S_n$, দ্বিতীয়টি $\dfrac{n(n+1)}{2}$, আর তৃতীয়টি $n$। অতএব

$$\begin{aligned}
n^3 &= 3S_n-\frac{3n(n+1)}{2}+n \\[5pt]
\text{বা, } 3S_n &= n^3+\frac{3n(n+1)}{2}-n && [\text{পক্ষান্তর করে}] \\[5pt]
&= \frac{2n^3+3n^2+3n-2n}{2} && [\text{সাধারণ হর } 2] \\[5pt]
&= \frac{2n^3+3n^2+n}{2} \\[5pt]
&= \frac{n(2n^2+3n+1)}{2} && [n \text{ সাধারণ উৎপাদক}] \\[5pt]
&= \frac{n(2n^2+2n+n+1)}{2} && [3n=2n+n] \\[5pt]
&= \frac{n\{2n(n+1)+1(n+1)\}}{2} \\[5pt]
&= \frac{n(n+1)(2n+1)}{2} \\[5pt]
\therefore\ S_n &= \frac{n(n+1)(2n+1)}{6} && [3 \text{ দ্বারা ভাগ করে}]
\end{aligned}$$

**(প্রমাণিত)**

#### ছবিতে একই সূত্র

$1^2+2^2+3^2$ এর তিনটি কপি নিলে ফাঁক না রেখে একটি আয়ত বানানো যায়। তৃতীয় কপিটিকে আগে ভেঙে নিতে হয়: $1^2=1$, $2^2=3+1$, $3^2=5+3+1$।

আয়তটির প্রস্থ $2n+1$ এবং উচ্চতা $1+2+\cdots+n=\dfrac{n(n+1)}{2}$। তাই $3S_n=(2n+1)\cdot\dfrac{n(n+1)}{2}$, যা প্রমাণে পাওয়া $3S_n$ এর সমান।

::: fig চিত্র: বর্গের সমষ্টির তিন কপি মিলে একটি আয়ত ($n=3$)
<svg viewBox="0 0 520 270" width="500" class="anim">
<rect x="60" y="44" width="32" height="32" class="fillA sA s1"/><rect x="252" y="44" width="32" height="32" class="fillB sB s4"/>
<path d="M60 44h32v32h-32z" class="thin sA s1"/><path d="M252 44h32v32h-32z" class="thin sB s4"/>
<text x="76.0" y="65.0" class="num b tA s1" text-anchor="middle">1²</text>
<text x="268.0" y="65.0" class="num b tB s4" text-anchor="middle">1²</text>
<rect x="92" y="44" width="160" height="32" class="fillC sC s7"/><path d="M92 44h160v32h-160zM124 44v32M156 44v32M188 44v32M220 44v32" class="thin sC s7"/>
<text x="172.0" y="65.0" class="num b tC s7" text-anchor="middle">5</text>
<rect x="60" y="76" width="64" height="64" class="fillA sA s2"/><rect x="220" y="76" width="64" height="64" class="fillB sB s5"/>
<path d="M60 76h64v64h-64zM92 76v64M60 108h64" class="thin sA s2"/><path d="M220 76h64v64h-64zM252 76v64M220 108h64" class="thin sB s5"/>
<rect x="79.0" y="97.0" width="26" height="22" rx="5" class="fillW sA s2"/><text x="92.0" y="113.0" class="num b tA s2" text-anchor="middle">2²</text>
<rect x="239.0" y="97.0" width="26" height="22" rx="5" class="fillW sB s5"/><text x="252.0" y="113.0" class="num b tB s5" text-anchor="middle">2²</text>
<rect x="124" y="76" width="96" height="32" class="fillC sC s7"/><path d="M124 76h96v32h-96zM156 76v32M188 76v32" class="thin sC s7"/>
<text x="172.0" y="97.0" class="num b tC s7" text-anchor="middle">3</text>
<rect x="124" y="108" width="96" height="32" class="fillC sC s7"/><path d="M124 108h96v32h-96zM156 108v32M188 108v32" class="thin sC s7"/>
<text x="172.0" y="129.0" class="num b tC s7" text-anchor="middle">3</text>
<rect x="60" y="140" width="96" height="96" class="fillA sA s3"/><rect x="188" y="140" width="96" height="96" class="fillB sB s6"/>
<path d="M60 140h96v96h-96zM92 140v96M124 140v96M60 172h96M60 204h96" class="thin sA s3"/><path d="M188 140h96v96h-96zM220 140v96M252 140v96M188 172h96M188 204h96" class="thin sB s6"/>
<rect x="95.0" y="177.0" width="26" height="22" rx="5" class="fillW sA s3"/><text x="108.0" y="193.0" class="num b tA s3" text-anchor="middle">3²</text>
<rect x="223.0" y="177.0" width="26" height="22" rx="5" class="fillW sB s6"/><text x="236.0" y="193.0" class="num b tB s6" text-anchor="middle">3²</text>
<rect x="156" y="140" width="32" height="32" class="fillC sC s7"/><path d="M156 140h32v32h-32z" class="thin sC s7"/>
<text x="172.0" y="161.0" class="num b tC s7" text-anchor="middle">1</text>
<rect x="156" y="172" width="32" height="32" class="fillC sC s7"/><path d="M156 172h32v32h-32z" class="thin sC s7"/>
<text x="172.0" y="193.0" class="num b tC s7" text-anchor="middle">1</text>
<rect x="156" y="204" width="32" height="32" class="fillC sC s7"/><path d="M156 204h32v32h-32z" class="thin sC s7"/>
<text x="172.0" y="225.0" class="num b tC s7" text-anchor="middle">1</text>
<rect x="60" y="44" width="224" height="192" class="thick s8"/>
<line x1="62" y1="30" x2="282" y2="30" class="arrow2 s8"/><text x="172.0" y="20" class="num s8" text-anchor="middle">2n + 1 = 7</text>
<line x1="46" y1="46" x2="46" y2="234" class="arrow2 s8"/><text x="30" y="145" class="num s8" text-anchor="middle">6</text>
<rect x="312" y="44" width="196" height="46" rx="6" class="fillA sA s3"/><text x="410" y="63" class="bn small tA s3" text-anchor="middle">প্রথম কপি</text><text x="410" y="82" class="num s3" text-anchor="middle">1² + 2² + 3² = 14</text>
<rect x="312" y="98" width="196" height="46" rx="6" class="fillB sB s6"/><text x="410" y="117" class="bn small tB s6" text-anchor="middle">দ্বিতীয় কপি</text><text x="410" y="136" class="num s6" text-anchor="middle">1² + 2² + 3² = 14</text>
<rect x="312" y="152" width="196" height="46" rx="6" class="fillC sC s7"/><text x="410" y="171" class="bn small tC s7" text-anchor="middle">তৃতীয় কপি (সারি সাজিয়ে)</text><text x="410" y="190" class="num s7" text-anchor="middle">1 + (3+1) + (5+3+1) = 14</text>
<text x="410" y="224" class="num b s8" text-anchor="middle">3 × 14 = 7 × 6 = 42</text></svg>
:::


::: example অতিরিক্ত উদাহরণ ৭: সূত্রে সরাসরি মান বসানো
(ক) $n=4$ নিয়ে সূত্রটি যাচাই করো।  (খ) $1^2+2^2+3^2+\cdots+20^2$ এর মান নির্ণয় করো।

::: sol
**(ক)** সরাসরি যোগ করে, $1+4+9+16=30$।

সূত্র থেকে, $S_4=\dfrac{4(4+1)(2\cdot4+1)}{6}=\dfrac{4\times5\times9}{6}=\dfrac{180}{6}=30$। দুটি মান সমান।

**(খ)** এখানে $n=20$।

$$\begin{aligned}
S_{20} &= \frac{20(20+1)(2\cdot20+1)}{6} \\[5pt]
&= \frac{20\times21\times41}{6} \\[5pt]
&= \frac{17220}{6} \\[5pt]
&= 2870
\end{aligned}$$

**উত্তর:** (খ) $2870$
:::
:::

::: example অতিরিক্ত উদাহরণ ৮: ধারা যখন $1$ থেকে শুরু নয়
$11^2+12^2+13^2+\cdots+20^2$ এর মান নির্ণয় করো।

::: sol
সূত্রটি কেবল $1^2$ থেকে শুরু হওয়া ধারার জন্য। তাই $1^2$ থেকে $20^2$ পর্যন্ত যোগ করে $1^2$ থেকে $10^2$ পর্যন্ত অংশটি বাদ দিই।

$$\begin{aligned}
11^2+12^2+\cdots+20^2 &= S_{20}-S_{10} \\
&= \frac{20\times21\times41}{6}-\frac{10\times11\times21}{6} \\[5pt]
&= 2870-385 \\
&= 2485
\end{aligned}$$

**উত্তর:** $2485$
:::
:::

::: warn
$11^2$ থেকে যোগ চাইলে $S_{10}$ বাদ দেবে, $S_{11}$ নয়। $S_{11}$ বাদ দিলে $11^2$ পদটিও চলে যায়। নিয়ম: $m$ তম পদ থেকে $n$ তম পদ পর্যন্ত সমষ্টি $=S_n-S_{m-1}$।
:::
