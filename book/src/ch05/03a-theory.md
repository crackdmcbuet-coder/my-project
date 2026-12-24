## ৫.৩ একঘাত সমীকরণের ব্যবহার

সমীকরণ সমাধান করতে শিখেছ; এবার সেটি দিয়ে বাস্তব সমস্যার উত্তর বের করবে। এখানে সমীকরণটি দেওয়া থাকে না — প্রশ্নের কথা পড়ে তোমাকেই তা গঠন করতে হয়।

::: concept কথা থেকে সমীকরণ
তোমার বন্ধু বলল, "আমি একটি সংখ্যা ভেবেছি। তাকে দ্বিগুণ করে $3$ যোগ করলে $17$ হয়।" সংখ্যাটি জানা নেই, তাই তার একটা নাম দাও: $x$। এবার বন্ধুর কথাটি গণিতের ভাষায় লেখো:

$$2x+3=17 \;\Rightarrow\; 2x=14 \;\Rightarrow\; x=7$$

অজানা সংখ্যার **নাম** দেওয়া আর একই রাশিকে **দুইভাবে** প্রকাশ করে সমান বসানো — সব সমস্যাতেই মূল কাজ এই দুটি।
:::

::: steps বাস্তব সমস্যা সমাধানের পাঁচ ধাপ
1. **পড়ো:** কী দেওয়া আছে আর কী চাওয়া হয়েছে, আলাদা করে লেখো।
2. **চলক ধরো:** অজ্ঞাত সংখ্যাটিকে $x$ ধরো; অন্য অজানা রাশিগুলোও $x$ দিয়ে প্রকাশ করো।
3. **সমীকরণ গঠন করো:** প্রশ্নের যে শর্তটি এখনো ব্যবহার হয়নি, সেটি দিয়ে সমান চিহ্নের দুই পাশ লেখো।
4. **সমাধান করো:** পক্ষান্তর ও সরল করে $x$ এর মান বের করো, তারপর যা চাওয়া হয়েছে তা লেখো।
5. **যাচাই করো:** উত্তরটি প্রশ্নের *মূল কথায়* বসিয়ে দেখো সব শর্ত মেলে কি না।
:::

বাংলা কথাকে গাণিতিক রাশিতে বদলানোর কয়েকটি নমুনা:

| প্রশ্নের কথা | গাণিতিক রূপ |
|:---|:---|
| $x$ অপেক্ষা $2$ বেশি | $x+2$ |
| $x$ এর দ্বিগুণ অপেক্ষা $6$ কম | $2x-6$ |
| দুইটি অংশের সমষ্টি $S$, একটি অংশ $x$ | অপর অংশ $S-x$ |
| $x$ এর $12\%$ | $\dfrac{12x}{100}$ |
| পরপর দুইটি স্বাভাবিক সংখ্যা | $x$ ও $x+1$ |

::: warn
"$A$ হলো $B$ অপেক্ষা $6$ কম" মানে $A=B-6$। ভুল করে অনেকে $A-6=B$ লেখে। সন্দেহ হলে ভাবো কোনটি ছোট: $A$ ছোট, তাই বড় $B$ থেকেই $6$ বিয়োগ হবে।
:::

### কোন সমস্যায় কী চলক ধরবে

::: cards সংখ্যা ও টাকার সমস্যায়
- **সংখ্যা ও অঙ্ক**
  দশক স্থানীয় অঙ্ক $x$ ধরে একক স্থানীয় অঙ্ক $x$ দিয়ে লেখো। সংখ্যা $=10\times$ দশক $+$ একক।
- **ভগ্নাংশ**
  লব বা হরের একটিকে $x$ ধরো, অন্যটি সম্পর্ক থেকে লেখো। যোগ-বিয়োগের সংখ্যা অজানা হলে সেটিই $x$।
- **মুনাফা**
  এক হারে বিনিয়োগ $x$, অন্য হারে (মোট $-\,x$)। এক বছরের মুনাফা $=$ আসল $\times\dfrac{\text{হার}}{100}$।
- **মুদ্রা, টিকিট**
  এক প্রকারের সংখ্যা $x$, অন্য প্রকারের (মোট সংখ্যা $-\,x$)। তারপর মোট *মূল্যের* সমীকরণ।
:::

::: cards পথ ও বসার সমস্যায়
- **বেগ ও সময়**
  দূরত্ব $x$ ধরলে সময় $=\dfrac{\text{দূরত্ব}}{\text{বেগ}}$। সময়ের শর্ত দিয়ে সমীকরণ।
- **বেঞ্চ, সারি**
  ছাত্রসংখ্যা $x$ ধরে বেঞ্চের সংখ্যা দুইভাবে লেখো; দুটি সমান।
:::

### সংখ্যা ও অঙ্কের সমস্যা

::: concept অঙ্ক আর সংখ্যা এক নয়
$24$ সংখ্যাটির অঙ্ক দুটি $2$ ও $4$, কিন্তু সংখ্যাটি $2+4$ নয়, $24$ মানে $2$টি দশ আর $4$টি এক: $24=10\times2+4$। অঙ্ক দুটি জায়গা বদলালে হয় $42=10\times4+2$।
:::

::: formula দুই অঙ্কের সংখ্যা
দশক স্থানীয় অঙ্ক $a$ ও একক স্থানীয় অঙ্ক $b$ হলে

$$\text{সংখ্যা}=10a+b,\qquad \text{অঙ্কদ্বয় স্থান বিনিময় করলে}=10b+a$$

এখানে $a$ ও $b$ পূর্ণসংখ্যা, $1\le a\le 9$ এবং $0\le b\le 9$। ($b=0$ হলে স্থান বিনিময়ে আর দুই অঙ্কের সংখ্যা থাকে না; যেমন $20$ থেকে হয় $02$, অর্থাৎ $2$।)
:::

::: example উদাহরণ ৫
দুই অঙ্কবিশিষ্ট একটি সংখ্যার একক স্থানীয় অঙ্ক দশক স্থানীয় অঙ্ক অপেক্ষা $2$ বেশি। অঙ্কদ্বয় স্থান বিনিময় করলে যে সংখ্যা হয়, তা প্রদত্ত সংখ্যার দ্বিগুণ অপেক্ষা $6$ কম। সংখ্যাটি কত?

::: sol
মনে করি, দশক স্থানীয় অঙ্ক $x$। তাহলে একক স্থানীয় অঙ্ক $x+2$।

::: fig চিত্র: অঙ্ক দুটি জায়গা বদলালে সংখ্যাটি কীভাবে বদলায়
<svg viewBox="0 0 520 170" width="500" class="anim">
<text x="115" y="20" class="bn b" text-anchor="middle">প্রদত্ত সংখ্যা</text>
<rect x="40" y="52" width="70" height="50" rx="6" class="fillA sA s1"/>
<rect x="120" y="52" width="70" height="50" rx="6" class="fillB sB s1"/>
<text x="75" y="43" class="bn small s1" text-anchor="middle">দশক</text>
<text x="155" y="43" class="bn small s1" text-anchor="middle">একক</text>
<text x="75" y="83" class="lbl tA s1" text-anchor="middle">x</text>
<text x="155" y="83" class="lbl tB s1" text-anchor="middle">x<tspan class="num"> + 2</tspan></text>
<text x="115" y="130" class="num s2" text-anchor="middle">10x + (x + 2)</text>
<text x="115" y="152" class="num b s2" text-anchor="middle">= 11x + 2</text>
<line x1="212" y1="77" x2="306" y2="77" class="arrow s3"/>
<text x="258" y="65" class="bn small s3" text-anchor="middle">স্থান বিনিময়</text>
<text x="405" y="20" class="bn b s4" text-anchor="middle">নতুন সংখ্যা</text>
<rect x="330" y="52" width="70" height="50" rx="6" class="fillB sB s4"/>
<rect x="410" y="52" width="70" height="50" rx="6" class="fillA sA s4"/>
<text x="365" y="43" class="bn small s4" text-anchor="middle">দশক</text>
<text x="445" y="43" class="bn small s4" text-anchor="middle">একক</text>
<text x="365" y="83" class="lbl tB s4" text-anchor="middle">x<tspan class="num"> + 2</tspan></text>
<text x="445" y="83" class="lbl tA s4" text-anchor="middle">x</text>
<text x="405" y="130" class="num s5" text-anchor="middle">10(x + 2) + x</text>
<text x="405" y="152" class="num b s5" text-anchor="middle">= 11x + 20</text>
</svg>
:::

প্রশ্নমতে, নতুন সংখ্যা $=2\times$ প্রদত্ত সংখ্যা $-\,6$, অর্থাৎ

$$\begin{aligned}
11x+20&=2(11x+2)-6\\
\text{বা, } 11x+20&=22x+4-6\\
\text{বা, } 11x+20&=22x-2\\
\text{বা, } 20+2&=22x-11x \quad [\text{পক্ষান্তর করে}]\\
\text{বা, } 22&=11x\\
\therefore\ x&=2
\end{aligned}$$

$\therefore$ সংখ্যাটি $11x+2=11\times2+2=24$।

**যাচাই:** একক অঙ্ক $4$, দশক অঙ্ক $2$; পার্থক্য $2$। স্থান বিনিময়ে $42$, আর $2\times24-6=42$। দুই শর্তই মেলে।

**উত্তর:** $24$
:::
:::

::: warn
$x=2$ পেয়েই থেমে যেয়ো না। $x$ হলো দশক স্থানীয় অঙ্ক, চাওয়া হয়েছে পুরো সংখ্যাটি। আর দুই অঙ্কের সংখ্যাকে $x(x+2)$ লিখো না; ওটি অঙ্ক দুটির *গুণফল*।
:::

### একই রাশিকে দুইভাবে প্রকাশ: বেঞ্চের সমস্যা

::: concept যা বদলায় না, সেটি ধরো
ছাত্ররা যেভাবেই বসুক, শ্রেণিকক্ষের বেঞ্চের সংখ্যা বদলায় না। তাই বেঞ্চের সংখ্যা দুই রকম বসার হিসাব থেকে আলাদা করে লিখে সমান বসালেই সমীকরণ তৈরি।
:::

::: example উদাহরণ ৬
একটি শ্রেণিতে প্রতি বেঞ্চে $4$ জন করে ছাত্র বসালে $3$টি বেঞ্চ খালি থাকে। আবার, প্রতি বেঞ্চে $3$ জন করে বসালে $6$ জন ছাত্রকে দাঁড়িয়ে থাকতে হয়। শ্রেণিটির ছাত্রসংখ্যা কত?

::: sol
মনে করি, ছাত্রসংখ্যা $x$।

- **প্রথম নিয়মে:** $4$ জন করে বসলে $\dfrac{x}{4}$টি বেঞ্চ ভরে, আরও $3$টি খালি থাকে। তাই মোট বেঞ্চ $=\dfrac{x}{4}+3$।
- **দ্বিতীয় নিয়মে:** $6$ জন দাঁড়িয়ে, বসে আছে $(x-6)$ জন। তাই মোট বেঞ্চ $=\dfrac{x-6}{3}$।

বেঞ্চের সংখ্যা একই, সুতরাং

$$\begin{aligned}
\frac{x}{4}+3&=\frac{x-6}{3}\\
\text{বা, } \frac{x+12}{4}&=\frac{x-6}{3}\\
\text{বা, } 3(x+12)&=4(x-6) \quad [\text{আড়গুণন করে}]\\
\text{বা, } 3x+36&=4x-24\\
\text{বা, } 36+24&=4x-3x\\
\therefore\ x&=60
\end{aligned}$$

**যাচাই:** $\dfrac{60}{4}+3=18$ এবং $\dfrac{60-6}{3}=18$; দুইভাবেই বেঞ্চ $18$টি।

::: fig চিত্র: একই $18$টি বেঞ্চে $60$ জন ছাত্রের দুই রকম বসা
<svg viewBox="0 0 560 290" width="540" class="anim">
<text x="14" y="18" class="bn b tA s2">প্রতি বেঞ্চে ৪ জন: ১৫টি বেঞ্চ ভরা, ৩টি খালি</text>
<rect x="14" y="42" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="22" cy="35" r="4" class="fillA sA s2"/>
<circle cx="34" cy="35" r="4" class="fillA sA s2"/>
<circle cx="46" cy="35" r="4" class="fillA sA s2"/>
<circle cx="58" cy="35" r="4" class="fillA sA s2"/>
<rect x="74" y="42" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="82" cy="35" r="4" class="fillA sA s2"/>
<circle cx="94" cy="35" r="4" class="fillA sA s2"/>
<circle cx="106" cy="35" r="4" class="fillA sA s2"/>
<circle cx="118" cy="35" r="4" class="fillA sA s2"/>
<rect x="134" y="42" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="142" cy="35" r="4" class="fillA sA s2"/>
<circle cx="154" cy="35" r="4" class="fillA sA s2"/>
<circle cx="166" cy="35" r="4" class="fillA sA s2"/>
<circle cx="178" cy="35" r="4" class="fillA sA s2"/>
<rect x="194" y="42" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="202" cy="35" r="4" class="fillA sA s2"/>
<circle cx="214" cy="35" r="4" class="fillA sA s2"/>
<circle cx="226" cy="35" r="4" class="fillA sA s2"/>
<circle cx="238" cy="35" r="4" class="fillA sA s2"/>
<rect x="254" y="42" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="262" cy="35" r="4" class="fillA sA s2"/>
<circle cx="274" cy="35" r="4" class="fillA sA s2"/>
<circle cx="286" cy="35" r="4" class="fillA sA s2"/>
<circle cx="298" cy="35" r="4" class="fillA sA s2"/>
<rect x="314" y="42" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="322" cy="35" r="4" class="fillA sA s2"/>
<circle cx="334" cy="35" r="4" class="fillA sA s2"/>
<circle cx="346" cy="35" r="4" class="fillA sA s2"/>
<circle cx="358" cy="35" r="4" class="fillA sA s2"/>
<rect x="374" y="42" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="382" cy="35" r="4" class="fillA sA s2"/>
<circle cx="394" cy="35" r="4" class="fillA sA s2"/>
<circle cx="406" cy="35" r="4" class="fillA sA s2"/>
<circle cx="418" cy="35" r="4" class="fillA sA s2"/>
<rect x="434" y="42" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="442" cy="35" r="4" class="fillA sA s2"/>
<circle cx="454" cy="35" r="4" class="fillA sA s2"/>
<circle cx="466" cy="35" r="4" class="fillA sA s2"/>
<circle cx="478" cy="35" r="4" class="fillA sA s2"/>
<rect x="494" y="42" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="502" cy="35" r="4" class="fillA sA s2"/>
<circle cx="514" cy="35" r="4" class="fillA sA s2"/>
<circle cx="526" cy="35" r="4" class="fillA sA s2"/>
<circle cx="538" cy="35" r="4" class="fillA sA s2"/>
<rect x="14" y="84" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="22" cy="77" r="4" class="fillA sA s2"/>
<circle cx="34" cy="77" r="4" class="fillA sA s2"/>
<circle cx="46" cy="77" r="4" class="fillA sA s2"/>
<circle cx="58" cy="77" r="4" class="fillA sA s2"/>
<rect x="74" y="84" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="82" cy="77" r="4" class="fillA sA s2"/>
<circle cx="94" cy="77" r="4" class="fillA sA s2"/>
<circle cx="106" cy="77" r="4" class="fillA sA s2"/>
<circle cx="118" cy="77" r="4" class="fillA sA s2"/>
<rect x="134" y="84" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="142" cy="77" r="4" class="fillA sA s2"/>
<circle cx="154" cy="77" r="4" class="fillA sA s2"/>
<circle cx="166" cy="77" r="4" class="fillA sA s2"/>
<circle cx="178" cy="77" r="4" class="fillA sA s2"/>
<rect x="194" y="84" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="202" cy="77" r="4" class="fillA sA s2"/>
<circle cx="214" cy="77" r="4" class="fillA sA s2"/>
<circle cx="226" cy="77" r="4" class="fillA sA s2"/>
<circle cx="238" cy="77" r="4" class="fillA sA s2"/>
<rect x="254" y="84" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="262" cy="77" r="4" class="fillA sA s2"/>
<circle cx="274" cy="77" r="4" class="fillA sA s2"/>
<circle cx="286" cy="77" r="4" class="fillA sA s2"/>
<circle cx="298" cy="77" r="4" class="fillA sA s2"/>
<rect x="314" y="84" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="322" cy="77" r="4" class="fillA sA s2"/>
<circle cx="334" cy="77" r="4" class="fillA sA s2"/>
<circle cx="346" cy="77" r="4" class="fillA sA s2"/>
<circle cx="358" cy="77" r="4" class="fillA sA s2"/>
<rect x="374" y="84" width="52" height="9" rx="3" class="fillB sB s1"/>
<rect x="434" y="84" width="52" height="9" rx="3" class="fillB sB s1"/>
<rect x="494" y="84" width="52" height="9" rx="3" class="fillB sB s1"/>
<text x="14" y="146" class="bn b tC s3">প্রতি বেঞ্চে ৩ জন: ১৮টি বেঞ্চই ভরা, ৬ জন দাঁড়িয়ে</text>
<rect x="14" y="170" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="28" cy="163" r="4" class="fillC sC s3"/>
<circle cx="40" cy="163" r="4" class="fillC sC s3"/>
<circle cx="52" cy="163" r="4" class="fillC sC s3"/>
<rect x="74" y="170" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="88" cy="163" r="4" class="fillC sC s3"/>
<circle cx="100" cy="163" r="4" class="fillC sC s3"/>
<circle cx="112" cy="163" r="4" class="fillC sC s3"/>
<rect x="134" y="170" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="148" cy="163" r="4" class="fillC sC s3"/>
<circle cx="160" cy="163" r="4" class="fillC sC s3"/>
<circle cx="172" cy="163" r="4" class="fillC sC s3"/>
<rect x="194" y="170" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="208" cy="163" r="4" class="fillC sC s3"/>
<circle cx="220" cy="163" r="4" class="fillC sC s3"/>
<circle cx="232" cy="163" r="4" class="fillC sC s3"/>
<rect x="254" y="170" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="268" cy="163" r="4" class="fillC sC s3"/>
<circle cx="280" cy="163" r="4" class="fillC sC s3"/>
<circle cx="292" cy="163" r="4" class="fillC sC s3"/>
<rect x="314" y="170" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="328" cy="163" r="4" class="fillC sC s3"/>
<circle cx="340" cy="163" r="4" class="fillC sC s3"/>
<circle cx="352" cy="163" r="4" class="fillC sC s3"/>
<rect x="374" y="170" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="388" cy="163" r="4" class="fillC sC s3"/>
<circle cx="400" cy="163" r="4" class="fillC sC s3"/>
<circle cx="412" cy="163" r="4" class="fillC sC s3"/>
<rect x="434" y="170" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="448" cy="163" r="4" class="fillC sC s3"/>
<circle cx="460" cy="163" r="4" class="fillC sC s3"/>
<circle cx="472" cy="163" r="4" class="fillC sC s3"/>
<rect x="494" y="170" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="508" cy="163" r="4" class="fillC sC s3"/>
<circle cx="520" cy="163" r="4" class="fillC sC s3"/>
<circle cx="532" cy="163" r="4" class="fillC sC s3"/>
<rect x="14" y="212" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="28" cy="205" r="4" class="fillC sC s3"/>
<circle cx="40" cy="205" r="4" class="fillC sC s3"/>
<circle cx="52" cy="205" r="4" class="fillC sC s3"/>
<rect x="74" y="212" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="88" cy="205" r="4" class="fillC sC s3"/>
<circle cx="100" cy="205" r="4" class="fillC sC s3"/>
<circle cx="112" cy="205" r="4" class="fillC sC s3"/>
<rect x="134" y="212" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="148" cy="205" r="4" class="fillC sC s3"/>
<circle cx="160" cy="205" r="4" class="fillC sC s3"/>
<circle cx="172" cy="205" r="4" class="fillC sC s3"/>
<rect x="194" y="212" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="208" cy="205" r="4" class="fillC sC s3"/>
<circle cx="220" cy="205" r="4" class="fillC sC s3"/>
<circle cx="232" cy="205" r="4" class="fillC sC s3"/>
<rect x="254" y="212" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="268" cy="205" r="4" class="fillC sC s3"/>
<circle cx="280" cy="205" r="4" class="fillC sC s3"/>
<circle cx="292" cy="205" r="4" class="fillC sC s3"/>
<rect x="314" y="212" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="328" cy="205" r="4" class="fillC sC s3"/>
<circle cx="340" cy="205" r="4" class="fillC sC s3"/>
<circle cx="352" cy="205" r="4" class="fillC sC s3"/>
<rect x="374" y="212" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="388" cy="205" r="4" class="fillC sC s3"/>
<circle cx="400" cy="205" r="4" class="fillC sC s3"/>
<circle cx="412" cy="205" r="4" class="fillC sC s3"/>
<rect x="434" y="212" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="448" cy="205" r="4" class="fillC sC s3"/>
<circle cx="460" cy="205" r="4" class="fillC sC s3"/>
<circle cx="472" cy="205" r="4" class="fillC sC s3"/>
<rect x="494" y="212" width="52" height="9" rx="3" class="fillW s1"/>
<circle cx="508" cy="205" r="4" class="fillC sC s3"/>
<circle cx="520" cy="205" r="4" class="fillC sC s3"/>
<circle cx="532" cy="205" r="4" class="fillC sC s3"/>
<circle cx="24" cy="262" r="5" class="fillB sB s4"/>
<circle cx="40" cy="262" r="5" class="fillB sB s4"/>
<circle cx="56" cy="262" r="5" class="fillB sB s4"/>
<circle cx="72" cy="262" r="5" class="fillB sB s4"/>
<circle cx="88" cy="262" r="5" class="fillB sB s4"/>
<circle cx="104" cy="262" r="5" class="fillB sB s4"/>
<text x="122" y="267" class="bn tB s4">দাঁড়িয়ে থাকা ৬ জন</text>
</svg>
:::

**উত্তর:** ছাত্রসংখ্যা $60$ জন।
:::
:::

::: tip
চাইলে বেঞ্চের সংখ্যাকেই $y$ ধরতে পারো। তখন ছাত্রসংখ্যা দুইভাবে $4(y-3)$ ও $3y+6$। সমীকরণ $4(y-3)=3y+6$, অর্থাৎ $y=18$, ছাত্র $3\times18+6=60$ জন। এভাবে ভগ্নাংশ আসে না, তাই হিসাব সহজ।
:::

::: warn
"$3$টি বেঞ্চ খালি" মানে মোট বেঞ্চ ভরা বেঞ্চের চেয়ে *বেশি*, তাই $\dfrac{x}{4}+3$, বিয়োগ নয়। আর "$6$ জন দাঁড়িয়ে" মানে আগে $x$ থেকে $6$ বাদ, তারপর $3$ দিয়ে ভাগ। তাই লিখবে $\dfrac{x-6}{3}$; $\dfrac{x}{3}-6$ লেখা ভুল।
:::
