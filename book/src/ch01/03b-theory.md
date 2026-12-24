### ভাগশেষ কেন ঘুরে আসে?

::: concept ছয়টি চেয়ার, সাতজন অতিথি
$1$ কে $7$ দিয়ে ভাগ করছ। ভাগ না মিললে ভাগশেষ হতে পারে কেবল $1,2,3,4,5,6$, মোট ছয় রকম। ভাগ চালিয়ে গেলে সপ্তম ভাগশেষটির জন্য আর নতুন সংখ্যা নেই, যেমন ছয়টি চেয়ারে সাতজন আলাদা বসতে পারে না। তাই পুরোনো কোনো ভাগশেষ ফিরে আসবেই। আর একই ভাগশেষ মানে একই ভাগ, একই অঙ্ক; সেখান থেকে সব আবার ঘুরতে থাকে।
:::

::: fig চিত্র: $1\div7$ এর ভাগশেষের চাকা; তাই $\dfrac17=0.\dot14285\dot7$
<svg viewBox="0 0 340 296" width="320" class="anim">
<path d="M 193.3 52.8 A 100 100 0 0 1 238.8 77.5" class="aux arrow s2"/>
<text x="232.0" y="47.6" class="num b tB s2" text-anchor="middle">1</text>
<path d="M 265.9 121.6 A 100 100 0 0 1 267.2 173.3" class="aux arrow s3"/>
<text x="294.0" y="155.0" class="num b tB s3" text-anchor="middle">4</text>
<path d="M 242.5 218.8 A 100 100 0 0 1 198.4 245.9" class="aux arrow s4"/>
<text x="232.0" y="262.4" class="num b tB s4" text-anchor="middle">2</text>
<path d="M 146.7 247.2 A 100 100 0 0 1 101.2 222.5" class="aux arrow s5"/>
<text x="108.0" y="262.4" class="num b tB s5" text-anchor="middle">8</text>
<path d="M 74.1 178.4 A 100 100 0 0 1 72.8 126.7" class="aux arrow s6"/>
<text x="46.0" y="155.0" class="num b tB s6" text-anchor="middle">5</text>
<path d="M 97.5 81.2 A 100 100 0 0 1 141.6 54.1" class="aux arrow s7"/>
<text x="108.0" y="47.6" class="num b tB s7" text-anchor="middle">7</text>
<circle cx="170.0" cy="50.0" r="17" class="fillB sB s1"/>
<text x="170.0" y="55.0" class="num b s1" text-anchor="middle">1</text>
<circle cx="256.6" cy="100.0" r="17" class="fillA sA s2"/>
<text x="256.6" y="105.0" class="num b s2" text-anchor="middle">3</text>
<circle cx="256.6" cy="200.0" r="17" class="fillA sA s3"/>
<text x="256.6" y="205.0" class="num b s3" text-anchor="middle">2</text>
<circle cx="170.0" cy="250.0" r="17" class="fillA sA s4"/>
<text x="170.0" y="255.0" class="num b s4" text-anchor="middle">6</text>
<circle cx="83.4" cy="200.0" r="17" class="fillA sA s5"/>
<text x="83.4" y="205.0" class="num b s5" text-anchor="middle">4</text>
<circle cx="83.4" cy="100.0" r="17" class="fillA sA s6"/>
<text x="83.4" y="105.0" class="num b s6" text-anchor="middle">5</text>
<text x="170" y="138" class="num b" text-anchor="middle">1 ÷ 7</text>
<text x="170" y="162" class="bn small tA" text-anchor="middle">বৃত্তে: ভাগশেষ</text>
<text x="170" y="182" class="bn small tB" text-anchor="middle">তীরে: ভাগফলের অঙ্ক</text>
</svg>
:::

চাকাটি পড়ো এভাবে: ভাগশেষ $1$ এর ডানে $0$ বসালে $10$; $10\div7$ এ ভাগফল $1$, ভাগশেষ $3$। এরপর $30\div7$ এ ভাগফল $4$, ভাগশেষ $2$। এভাবে ছয় ধাপ পরে আবার ভাগশেষ $1$।

::: formula কখন ভাগ শেষ হয়, কখন আবৃত্ত হয়
$\dfrac pq$ ভগ্নাংশটি **লঘিষ্ঠ আকারে** থাকলে:

- $q$ এর মৌলিক উৎপাদক শুধু $2$ বা $5$ (বা দুটিই) হলে দশমিকটি সসীম। ($q=1$ হলে সংখ্যাটি পূর্ণসংখ্যা।)
- $q$ এর $2$ ও $5$ ছাড়া অন্য কোনো মৌলিক উৎপাদক থাকলে ভাগ কখনো মেলে না; দশমিকটি আবৃত্ত।
- আবৃত্ত অংশের অঙ্কসংখ্যা সব সময় $q$ এর চেয়ে ছোট।
:::

**কেন শুধু $2$ আর $5$?** ভাগ যদি $k$ ঘর পরে মিলে যায়, তবে $\dfrac pq=\dfrac{n}{10^k}$, অর্থাৎ $p\times10^k=n\times q$। $p$ ও $q$ এর সাধারণ উৎপাদক নেই, তাই $q$ কে $10^k$ এর উৎপাদক হতে হবে। কিন্তু $10^k=2^k\times5^k$; এতে $2$ ও $5$ ছাড়া কোনো মৌলিক উৎপাদক নেই।

উল্টো দিকে, $q$ তে শুধু $2$ ও $5$ থাকলে লব-হরকে উপযুক্ত সংখ্যা দিয়ে গুণ করে হরকে $10,100,1000,\ldots$ বানানো যায়। যেমন $\dfrac{7}{40}=\dfrac{7\times25}{40\times25}=\dfrac{175}{1000}=0.175$।

**কেন অঙ্কসংখ্যা $q$ এর চেয়ে ছোট?** ভাগ না মিললে ভাগশেষ হতে পারে $1,2,3,\ldots,q-1$; মোট $(q-1)$ রকম। তাই সবচেয়ে বেশি $(q-1)$ ধাপের মধ্যেই চক্র পুরো হয়ে যায়।

| ভগ্নাংশ | হর $q$ | আবৃত্ত অঙ্কসংখ্যা |
|---|---|---|
| $\dfrac{23}{6}=3.8\dot3$ | $6$ | $1$ |
| $\dfrac17=0.\dot14285\dot7$ | $7$ | $6$ |
| $\dfrac{3}{11}=0.\dot2\dot7$ | $11$ | $2$ |
| $\dfrac{95}{37}=2.\dot56\dot7$ | $37$ | $3$ |

::: warn
- পাঠ্যবইয়ে সম্ভাব্য ভাগশেষ হিসেবে $1,2,\ldots,9$ লেখা আছে। কথাটি আসলে ভাজকের উপর নির্ভর করে: ভাজক $q$ হলে ভাগশেষ $1$ থেকে $q-1$ পর্যন্ত যেকোনোটি হতে পারে। যেমন $95\div37$ এ ভাগশেষ আসে $21,\ 25,\ 28$।
- হর পরীক্ষা করার আগে ভগ্নাংশটি **লঘিষ্ঠ** করো। $\dfrac{9}{15}$ এর হরে $3$ আছে, তবু $\dfrac{9}{15}=\dfrac35=0.6$ সসীম।
:::

::: example ভাগ না করে সসীম না আবৃত্ত বলা
$\dfrac{7}{40},\ \dfrac{5}{12},\ \dfrac{9}{15},\ \dfrac{3}{14}$ এর কোনগুলো সসীম দশমিক, কোনগুলো আবৃত্ত দশমিক?

::: sol
প্রতিটিকে লঘিষ্ঠ করে হরের মৌলিক উৎপাদক দেখি।

| ভগ্নাংশ | লঘিষ্ঠ আকার | হরের উৎপাদক | সিদ্ধান্ত | মিলিয়ে দেখা |
|---|---|---|---|---|
| $\dfrac{7}{40}$ | $\dfrac{7}{40}$ | $2^3\times5$ | সসীম | $0.175$ |
| $\dfrac{5}{12}$ | $\dfrac{5}{12}$ | $2^2\times3$ | আবৃত্ত ($3$ আছে) | $0.41\dot6$ |
| $\dfrac{9}{15}$ | $\dfrac{3}{5}$ | $5$ | সসীম | $0.6$ |
| $\dfrac{3}{14}$ | $\dfrac{3}{14}$ | $2\times7$ | আবৃত্ত ($7$ আছে) | $0.2\dot14285\dot7$ |

**উত্তর:** সসীম: $\dfrac{7}{40},\ \dfrac{9}{15}$; আবৃত্ত: $\dfrac{5}{12},\ \dfrac{3}{14}$।
:::
:::

### সাধারণ ভগ্নাংশকে দশমিকে প্রকাশ

::: steps ভাগ করে আবৃত্ত দশমিক বের করার ধাপ
1. **ভাগ শুরু করো:** লবকে হর দিয়ে ভাগ করো। লব ছোট হলে ভাগফলে আগে $0$ ও দশমিক বিন্দু বসাও।
2. **শূন্য নামাও:** বিন্দু বসানোর পর প্রতিটি ভাগশেষের ডানে $0$ বসিয়ে ভাগ চালাও।
3. **ভাগশেষ মিলাও:** পূর্ণ অংশ বের করার পর যে ভাগশেষ থাকে, সেটি থেকে গোনা শুরু করো (লব হরের চেয়ে ছোট হলে লবটিই প্রথম ভাগশেষ)। দেখো, কোনো ভাগশেষ আবার ফিরে এল কি না।
4. **বিন্দু দাও:** একই ভাগশেষ দুবার আসার মাঝখানে ভাগফলে যে অঙ্কগুলো বসেছে, সেগুলোই আবৃত্ত অংশ। তার প্রথম ও শেষ অঙ্কে পৌনঃপুনিক বিন্দু দাও।
:::

::: example উদাহরণ ৩
$\dfrac{3}{11}$ ও $\dfrac{95}{37}$ কে দশমিক ভগ্নাংশে প্রকাশ করো।

::: sol
**প্রথম ভগ্নাংশ, $\dfrac{3}{11}$:** এখানে $3<11$, তাই $3$ এর মধ্যে $11$ একবারও নেই। এজন্য ভাগফলে প্রথমে $0$, তারপর দশমিক বিন্দু বসে। বিন্দু বসানোর ফলে $3$ এর ডানে $0$ নিয়ে $30$ কে ভাগ করা যায়।

::: fig চিত্র: $3\div11$ — ভাগশেষ $8,3,8,3$
<svg viewBox="0 0 330 208" width="330" class="anim">
<text x="20" y="26" class="num b" text-anchor="middle">1</text>
<text x="33" y="26" class="num b" text-anchor="middle">1</text>
<path d="M 43 10 q 8 11 0 22" class="thin"/>
<text x="62" y="26" class="num b" text-anchor="middle">3</text>
<text x="75" y="26" class="num b" text-anchor="middle">0</text>
<path d="M 91 10 q -8 11 0 22" class="thin"/>
<text x="101" y="26" class="num b tA" text-anchor="middle">0</text>
<text x="111" y="26" class="num b tA" text-anchor="middle">.</text>
<text x="119" y="26" class="num b tA s1" text-anchor="middle">2</text>
<text x="62" y="47" class="num s1" text-anchor="middle">2</text>
<text x="75" y="47" class="num s1" text-anchor="middle">2</text>
<line x1="55" y1="52" x2="82" y2="52" pathLength="1" class="thin draw s2"/>
<rect x="66.5" y="53.5" width="17" height="18" rx="4" class="fillA sA s2"/>
<text x="75" y="68" class="num b s2" text-anchor="middle">8</text>
<text x="88" y="68" class="num s2" text-anchor="middle">0</text>
<line x1="139" y1="63" x2="100" y2="63" class="thin dash s2"/>
<text x="144" y="68" class="bn small tA s2" text-anchor="start">ভাগশেষ 8</text>
<text x="132" y="26" class="num b tA s3" text-anchor="middle">7</text>
<text x="75" y="89" class="num s3" text-anchor="middle">7</text>
<text x="88" y="89" class="num s3" text-anchor="middle">7</text>
<line x1="68" y1="94" x2="95" y2="94" pathLength="1" class="thin draw s4"/>
<rect x="79.5" y="95.5" width="17" height="18" rx="4" class="fillB sB s4"/>
<text x="88" y="110" class="num b s4" text-anchor="middle">3</text>
<text x="101" y="110" class="num s4" text-anchor="middle">0</text>
<line x1="139" y1="105" x2="113" y2="105" class="thin dash s4"/>
<text x="144" y="110" class="bn small tB s4" text-anchor="start">ভাগশেষ 3 = শুরুর লব</text>
<text x="145" y="26" class="num b tA s5" text-anchor="middle">2</text>
<text x="88" y="131" class="num s5" text-anchor="middle">2</text>
<text x="101" y="131" class="num s5" text-anchor="middle">2</text>
<line x1="81" y1="136" x2="108" y2="136" pathLength="1" class="thin draw s6"/>
<rect x="92.5" y="137.5" width="17" height="18" rx="4" class="fillA sA s6"/>
<text x="101" y="152" class="num b s6" text-anchor="middle">8</text>
<text x="114" y="152" class="num s6" text-anchor="middle">0</text>
<line x1="139" y1="147" x2="126" y2="147" class="thin dash s6"/>
<text x="144" y="152" class="bn small tA s6" text-anchor="start">আবার 8</text>
<text x="158" y="26" class="num b tA s7" text-anchor="middle">7</text>
<text x="101" y="173" class="num s7" text-anchor="middle">7</text>
<text x="114" y="173" class="num s7" text-anchor="middle">7</text>
<line x1="94" y1="178" x2="121" y2="178" pathLength="1" class="thin draw s8"/>
<rect x="105.5" y="179.5" width="17" height="18" rx="4" class="fillB sB s8"/>
<text x="114" y="194" class="num b s8" text-anchor="middle">3</text>
<line x1="139" y1="189" x2="126" y2="189" class="thin dash s8"/>
<text x="144" y="194" class="bn small tB s8" text-anchor="start">আবার 3</text>
</svg>
:::

ভাগশেষ $3$ ফিরে এসেছে, আর $3$ দিয়েই ভাগ শুরু হয়েছিল। মাঝে ভাগফলে বসেছে $2$ ও $7$; সুতরাং $27$ বারবার আসবে।

$$\therefore\ \dfrac{3}{11}=0.2727\ldots=0.\dot2\dot7$$

**দ্বিতীয় ভগ্নাংশ, $\dfrac{95}{37}$:** এখানে $95>37$, তাই আগে পূর্ণ অংশ $2$ পাওয়া যায়, ভাগশেষ থাকে $95-74=21$। এরপর বিন্দু দিয়ে $210$ কে ভাগ করি।

::: fig চিত্র: $95\div37$ — ভাগশেষ $21,25,28$ ঘুরে ঘুরে আসে
<svg viewBox="0 0 360 334" width="360" class="anim">
<text x="20" y="26" class="num b" text-anchor="middle">3</text>
<text x="33" y="26" class="num b" text-anchor="middle">7</text>
<path d="M 43 10 q 8 11 0 22" class="thin"/>
<text x="62" y="26" class="num b" text-anchor="middle">9</text>
<text x="75" y="26" class="num b" text-anchor="middle">5</text>
<path d="M 91 10 q -8 11 0 22" class="thin"/>
<text x="101" y="26" class="num b tA s1" text-anchor="middle">2</text>
<text x="62" y="47" class="num s1" text-anchor="middle">7</text>
<text x="75" y="47" class="num s1" text-anchor="middle">4</text>
<line x1="55" y1="52" x2="82" y2="52" pathLength="1" class="thin draw s2"/>
<rect x="53.5" y="53.5" width="30" height="18" rx="4" class="fillB sB s2"/>
<text x="62" y="68" class="num b s2" text-anchor="middle">2</text>
<text x="75" y="68" class="num b s2" text-anchor="middle">1</text>
<text x="88" y="68" class="num s2" text-anchor="middle">0</text>
<line x1="178" y1="63" x2="100" y2="63" class="thin dash s2"/>
<text x="183" y="68" class="bn small tB s2" text-anchor="start">ভাগশেষ 21</text>
<text x="110.5" y="26" class="num b tA s3" text-anchor="middle">.</text>
<text x="119" y="26" class="num b tA s3" text-anchor="middle">5</text>
<text x="62" y="89" class="num s3" text-anchor="middle">1</text>
<text x="75" y="89" class="num s3" text-anchor="middle">8</text>
<text x="88" y="89" class="num s3" text-anchor="middle">5</text>
<line x1="55" y1="94" x2="95" y2="94" pathLength="1" class="thin draw s4"/>
<rect x="66.5" y="95.5" width="30" height="18" rx="4" class="fillA sA s4"/>
<text x="75" y="110" class="num b s4" text-anchor="middle">2</text>
<text x="88" y="110" class="num b s4" text-anchor="middle">5</text>
<text x="101" y="110" class="num s4" text-anchor="middle">0</text>
<line x1="178" y1="105" x2="113" y2="105" class="thin dash s4"/>
<text x="183" y="110" class="bn small tA s4" text-anchor="start">ভাগশেষ 25</text>
<text x="132" y="26" class="num b tA s5" text-anchor="middle">6</text>
<text x="75" y="131" class="num s5" text-anchor="middle">2</text>
<text x="88" y="131" class="num s5" text-anchor="middle">2</text>
<text x="101" y="131" class="num s5" text-anchor="middle">2</text>
<line x1="68" y1="136" x2="108" y2="136" pathLength="1" class="thin draw s6"/>
<rect x="79.5" y="137.5" width="30" height="18" rx="4" class="fillC sC s6"/>
<text x="88" y="152" class="num b s6" text-anchor="middle">2</text>
<text x="101" y="152" class="num b s6" text-anchor="middle">8</text>
<text x="114" y="152" class="num s6" text-anchor="middle">0</text>
<line x1="178" y1="147" x2="126" y2="147" class="thin dash s6"/>
<text x="183" y="152" class="bn small tC s6" text-anchor="start">ভাগশেষ 28</text>
<text x="145" y="26" class="num b tA s7" text-anchor="middle">7</text>
<text x="88" y="173" class="num s7" text-anchor="middle">2</text>
<text x="101" y="173" class="num s7" text-anchor="middle">5</text>
<text x="114" y="173" class="num s7" text-anchor="middle">9</text>
<line x1="81" y1="178" x2="121" y2="178" pathLength="1" class="thin draw s8"/>
<rect x="92.5" y="179.5" width="30" height="18" rx="4" class="fillB sB s8"/>
<text x="101" y="194" class="num b s8" text-anchor="middle">2</text>
<text x="114" y="194" class="num b s8" text-anchor="middle">1</text>
<text x="127" y="194" class="num s8" text-anchor="middle">0</text>
<line x1="178" y1="189" x2="139" y2="189" class="thin dash s8"/>
<text x="183" y="194" class="bn small tB s8" text-anchor="start">আবার 21</text>
<text x="158" y="26" class="num b tA s9" text-anchor="middle">5</text>
<text x="101" y="215" class="num s9" text-anchor="middle">1</text>
<text x="114" y="215" class="num s9" text-anchor="middle">8</text>
<text x="127" y="215" class="num s9" text-anchor="middle">5</text>
<line x1="94" y1="220" x2="134" y2="220" pathLength="1" class="thin draw s10"/>
<rect x="105.5" y="221.5" width="30" height="18" rx="4" class="fillA sA s10"/>
<text x="114" y="236" class="num b s10" text-anchor="middle">2</text>
<text x="127" y="236" class="num b s10" text-anchor="middle">5</text>
<text x="140" y="236" class="num s10" text-anchor="middle">0</text>
<line x1="178" y1="231" x2="152" y2="231" class="thin dash s10"/>
<text x="183" y="236" class="bn small tA s10" text-anchor="start">আবার 25</text>
<text x="171" y="26" class="num b tA s11" text-anchor="middle">6</text>
<text x="114" y="257" class="num s11" text-anchor="middle">2</text>
<text x="127" y="257" class="num s11" text-anchor="middle">2</text>
<text x="140" y="257" class="num s11" text-anchor="middle">2</text>
<line x1="107" y1="262" x2="147" y2="262" pathLength="1" class="thin draw s12"/>
<rect x="118.5" y="263.5" width="30" height="18" rx="4" class="fillC sC s12"/>
<text x="127" y="278" class="num b s12" text-anchor="middle">2</text>
<text x="140" y="278" class="num b s12" text-anchor="middle">8</text>
<text x="153" y="278" class="num s12" text-anchor="middle">0</text>
<line x1="178" y1="273" x2="165" y2="273" class="thin dash s12"/>
<text x="183" y="278" class="bn small tC s12" text-anchor="start">আবার 28</text>
<text x="184" y="26" class="num b tA s13" text-anchor="middle">7</text>
<text x="127" y="299" class="num s13" text-anchor="middle">2</text>
<text x="140" y="299" class="num s13" text-anchor="middle">5</text>
<text x="153" y="299" class="num s13" text-anchor="middle">9</text>
<line x1="120" y1="304" x2="160" y2="304" pathLength="1" class="thin draw s14"/>
<rect x="131.5" y="305.5" width="30" height="18" rx="4" class="fillB sB s14"/>
<text x="140" y="320" class="num b s14" text-anchor="middle">2</text>
<text x="153" y="320" class="num b s14" text-anchor="middle">1</text>
<line x1="178" y1="315" x2="165" y2="315" class="thin dash s14"/>
<text x="183" y="320" class="bn small tB s14" text-anchor="start">আবার 21</text>
</svg>
:::

ভাগশেষ $21$ ফিরে আসার আগে ভাগফলে বসেছে $5,6,7$; তাই আবৃত্ত অংশ $567$।

$$\therefore\ \dfrac{95}{37}=2.567567\ldots=2.\dot56\dot7$$

**উত্তর:** $\dfrac{3}{11}=0.\dot2\dot7$ এবং $\dfrac{95}{37}=2.\dot56\dot7$
:::
:::

উদাহরণ ৩-এর দুটি ফলই বিশুদ্ধ পৌনঃপুনিক। এবার এমন একটি দেখো, যেখানে আবৃত্ত অংশের আগে অন্য অঙ্ক আছে।

::: example মিশ্র পৌনঃপুনিক ফল
$\dfrac{7}{22}$ কে দশমিক ভগ্নাংশে প্রকাশ করো।

::: sol
$7<22$, তাই ভাগফল শুরু হবে $0.$ দিয়ে। প্রতিটি ধাপ ছোট করে ছকে লিখি:

| ভাজ্য | হিসাব | ভাগফলের অঙ্ক | ভাগশেষ |
|---|---|---|---|
| $70$ | $70=22\times3+4$ | $3$ | $4$ |
| $40$ | $40=22\times1+18$ | $1$ | $18$ |
| $180$ | $180=22\times8+4$ | $8$ | $4$ (আবার) |

ভাগশেষ $4$ দ্বিতীয়বার এল। প্রথম $4$ এর **পরে** ভাগফলে বসেছে $1$ ও $8$, তাই আবৃত্ত অংশ $18$। শুরুর $3$ অঙ্কটি $4$ আসার আগেই বসেছে, তাই তা অনাবৃত্ত।

**উত্তর:** $\dfrac{7}{22}=0.3181818\ldots=0.3\dot1\dot8$
:::
:::

::: warn
ভাগফলে একই **অঙ্ক** দুবার এলেই থেমে যেও না; থামবে একই **ভাগশেষ** ফিরে এলে। যেমন $\dfrac{5}{44}=0.113636\ldots$ এ বিন্দুর পরে $1$ পরপর দুবার আসে, কিন্তু তখন ভাগশেষ আলাদা ($6$ ও $16$), তাই $1$ আবৃত্ত নয়। ভাগশেষ $16$ ফিরে আসে $3$ ও $6$ বসার পরে; তাই $\dfrac{5}{44}=0.11\dot3\dot6$।
:::
