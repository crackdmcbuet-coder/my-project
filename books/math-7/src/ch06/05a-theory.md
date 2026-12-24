## ৬.৩ বীজগণিতীয় ভগ্নাংশের যোগ, বিয়োগ ও সরলীকরণ

আগের অংশে কয়েকটি ভগ্নাংশকে সাধারণ হরবিশিষ্ট করতে শিখেছ। এবার সেটিই কাজে লাগবে: হর এক হয়ে গেলে ভগ্নাংশ যোগ-বিয়োগ করা মানে শুধু লবগুলোর যোগ-বিয়োগ। (পাঠ্যবইয়ে এটি অনুচ্ছেদ ৬.৫।)

### ছবিতে যোগ ও বিয়োগ

::: concept চার টুকরো বর্গ: সংখ্যা আর অক্ষরে একই নিয়ম
একটি বর্গকে সমান $4$ টুকরো করো। $2$ টুকরো নীল রং করো (পাঠ্যবইয়ের ছবিতে কালো), $1$ টুকরোয় দাগ টানো, $1$ টুকরো সাদা রাখো।

- পুরো বর্গের মান $1$ ধরলে প্রতি টুকরো $\dfrac14$।
- পুরো বর্গের মান $x$ ধরলে প্রতি টুকরো $x$-এর $\dfrac14$, অর্থাৎ $\dfrac x4$।

টুকরো গোনার কাজ দুই ক্ষেত্রেই এক। শুধু $1$-এর জায়গায় $x$ বসেছে।
:::

::: fig চিত্র: একই বর্গ, বাঁয়ে পুরোটা $1$, ডানে পুরোটা $x$
<svg viewBox="0 0 535 284" width="530" class="anim">
<text x="135" y="18" class="bn b" text-anchor="middle">পাটিগণিত</text>
<rect x="20" y="52" width="120" height="120" class=""/>
<rect x="20" y="52" width="120" height="60" class="fillA s1"/>
<line x1="80" y1="52" x2="80" y2="172"/><line x1="20" y1="112" x2="140" y2="112"/>
<rect x="20" y="112" width="60" height="60" class="fillB s2"/>
<line x1="20" y1="124" x2="32" y2="112" class="thin sB s2"/>
<line x1="20" y1="136" x2="44" y2="112" class="thin sB s2"/>
<line x1="20" y1="148" x2="56" y2="112" class="thin sB s2"/>
<line x1="20" y1="160" x2="68" y2="112" class="thin sB s2"/>
<line x1="20" y1="172" x2="80" y2="112" class="thin sB s2"/>
<line x1="32" y1="172" x2="80" y2="124" class="thin sB s2"/>
<line x1="44" y1="172" x2="80" y2="136" class="thin sB s2"/>
<line x1="56" y1="172" x2="80" y2="148" class="thin sB s2"/>
<line x1="68" y1="172" x2="80" y2="160" class="thin sB s2"/>
<text x="80" y="42" class="bn " text-anchor="end">পুরো বর্গ =</text>
<text x="88" y="42" class="num b" text-anchor="start">1</text>
<text x="154" y="77" class="bn tA s1" text-anchor="start">নীল</text>
<text x="230" y="66" class="num tA s1" text-anchor="middle">2</text><line x1="222.0" y1="72" x2="238.0" y2="72" class="s1"/><text x="230" y="88" class="num tA s1" text-anchor="middle">4</text>
<text x="154" y="119" class="bn tB s2" text-anchor="start">দাগটানা</text>
<text x="230" y="108" class="num tB s2" text-anchor="middle">1</text><line x1="222.0" y1="114" x2="238.0" y2="114" class="s2"/><text x="230" y="130" class="num tB s2" text-anchor="middle">4</text>
<text x="154" y="161" class="bn tC s4" text-anchor="start">সাদা</text>
<text x="230" y="150" class="num tC s4" text-anchor="middle">1</text><line x1="222.0" y1="156" x2="238.0" y2="156" class="s4"/><text x="230" y="172" class="num tC s4" text-anchor="middle">4</text>
<text x="20" y="213" class="bn s3 small" text-anchor="start">রঙিন অংশ:</text>
<text x="102" y="202" class="num s3" text-anchor="middle">2</text><line x1="94.0" y1="208" x2="110.0" y2="208" class="s3"/><text x="102" y="224" class="num s3" text-anchor="middle">4</text>
<text x="124" y="213" class="num s3" text-anchor="middle">+</text>
<text x="144" y="202" class="num s3" text-anchor="middle">1</text><line x1="136.0" y1="208" x2="152.0" y2="208" class="s3"/><text x="144" y="224" class="num s3" text-anchor="middle">4</text>
<text x="166" y="213" class="num s3" text-anchor="middle">=</text>
<text x="190" y="202" class="num s3 b" text-anchor="middle">3</text><line x1="182.0" y1="208" x2="198.0" y2="208" class="s3"/><text x="190" y="224" class="num s3 b" text-anchor="middle">4</text>
<text x="20" y="261" class="bn s4 small" text-anchor="start">সাদা অংশ:</text>
<text x="98" y="261" class="num s4" text-anchor="middle">1</text>
<text x="117" y="261" class="num s4" text-anchor="middle">−</text>
<text x="142" y="250" class="num s4" text-anchor="middle">3</text><line x1="134.0" y1="256" x2="150.0" y2="256" class="s4"/><text x="142" y="272" class="num s4" text-anchor="middle">4</text>
<text x="167" y="261" class="num s4" text-anchor="middle">=</text>
<text x="190" y="250" class="num s4 b" text-anchor="middle">1</text><line x1="182.0" y1="256" x2="198.0" y2="256" class="s4"/><text x="190" y="272" class="num s4 b" text-anchor="middle">4</text>
<text x="405" y="18" class="bn b" text-anchor="middle">বীজগণিত</text>
<rect x="290" y="52" width="120" height="120" class=""/>
<rect x="290" y="52" width="120" height="60" class="fillA s1"/>
<line x1="350" y1="52" x2="350" y2="172"/><line x1="290" y1="112" x2="410" y2="112"/>
<rect x="290" y="112" width="60" height="60" class="fillB s2"/>
<line x1="290" y1="124" x2="302" y2="112" class="thin sB s2"/>
<line x1="290" y1="136" x2="314" y2="112" class="thin sB s2"/>
<line x1="290" y1="148" x2="326" y2="112" class="thin sB s2"/>
<line x1="290" y1="160" x2="338" y2="112" class="thin sB s2"/>
<line x1="290" y1="172" x2="350" y2="112" class="thin sB s2"/>
<line x1="302" y1="172" x2="350" y2="124" class="thin sB s2"/>
<line x1="314" y1="172" x2="350" y2="136" class="thin sB s2"/>
<line x1="326" y1="172" x2="350" y2="148" class="thin sB s2"/>
<line x1="338" y1="172" x2="350" y2="160" class="thin sB s2"/>
<text x="350" y="42" class="bn " text-anchor="end">পুরো বর্গ =</text>
<text x="358" y="42" class="num b" text-anchor="start"><tspan class="lbl">x</tspan></text>
<text x="424" y="77" class="bn tA s1" text-anchor="start">নীল</text>
<text x="500" y="66" class="num tA s1" text-anchor="middle">2<tspan class="lbl">x</tspan></text><line x1="488.0" y1="72" x2="512.0" y2="72" class="s1"/><text x="500" y="88" class="num tA s1" text-anchor="middle">4</text>
<text x="424" y="119" class="bn tB s2" text-anchor="start">দাগটানা</text>
<text x="500" y="108" class="num tB s2" text-anchor="middle"><tspan class="lbl">x</tspan></text><line x1="492.0" y1="114" x2="508.0" y2="114" class="s2"/><text x="500" y="130" class="num tB s2" text-anchor="middle">4</text>
<text x="424" y="161" class="bn tC s4" text-anchor="start">সাদা</text>
<text x="500" y="150" class="num tC s4" text-anchor="middle"><tspan class="lbl">x</tspan></text><line x1="492.0" y1="156" x2="508.0" y2="156" class="s4"/><text x="500" y="172" class="num tC s4" text-anchor="middle">4</text>
<text x="290" y="213" class="bn s3 small" text-anchor="start">রঙিন অংশ:</text>
<text x="372" y="202" class="num s3" text-anchor="middle">2<tspan class="lbl">x</tspan></text><line x1="360.0" y1="208" x2="384.0" y2="208" class="s3"/><text x="372" y="224" class="num s3" text-anchor="middle">4</text>
<text x="394" y="213" class="num s3" text-anchor="middle">+</text>
<text x="414" y="202" class="num s3" text-anchor="middle"><tspan class="lbl">x</tspan></text><line x1="406.0" y1="208" x2="422.0" y2="208" class="s3"/><text x="414" y="224" class="num s3" text-anchor="middle">4</text>
<text x="436" y="213" class="num s3" text-anchor="middle">=</text>
<text x="460" y="202" class="num s3 b" text-anchor="middle">3<tspan class="lbl">x</tspan></text><line x1="448.0" y1="208" x2="472.0" y2="208" class="s3"/><text x="460" y="224" class="num s3 b" text-anchor="middle">4</text>
<text x="290" y="261" class="bn s4 small" text-anchor="start">সাদা অংশ:</text>
<text x="368" y="261" class="num s4" text-anchor="middle"><tspan class="lbl">x</tspan></text>
<text x="387" y="261" class="num s4" text-anchor="middle">−</text>
<text x="412" y="250" class="num s4" text-anchor="middle">3<tspan class="lbl">x</tspan></text><line x1="400.0" y1="256" x2="424.0" y2="256" class="s4"/><text x="412" y="272" class="num s4" text-anchor="middle">4</text>
<text x="437" y="261" class="num s4" text-anchor="middle">=</text>
<text x="460" y="250" class="num s4 b" text-anchor="middle"><tspan class="lbl">x</tspan></text><line x1="452.0" y1="256" x2="468.0" y2="256" class="s4"/><text x="460" y="272" class="num s4 b" text-anchor="middle">4</text>
<line x1="268" y1="6" x2="268" y2="278" class="thin dash"/>
</svg>
:::

::: compare পাটিগণিত ও বীজগণিত পাশাপাশি
| কী বের করছি | পুরো বর্গ $=1$ | পুরো বর্গ $=x$ |
|---|---|---|
| নীল অংশ | $\dfrac24$ | $\dfrac{2x}4$ |
| দাগটানা অংশ | $\dfrac14$ | $\dfrac x4$ |
| মোট রঙিন অংশ (যোগ) | $\dfrac24+\dfrac14=\dfrac{2+1}4=\dfrac34$ | $\dfrac{2x}4+\dfrac x4=\dfrac{2x+x}4=\dfrac{3x}4$ |
| সাদা অংশ (বিয়োগ) | $1-\dfrac34=\dfrac{4-3}4=\dfrac14$ | $x-\dfrac{3x}4=\dfrac{4x-3x}4=\dfrac x4$ |
:::

বিয়োগের সারিতে $1$-কে $\dfrac44$ আর $x$-কে $\dfrac{4x}4$ লেখা হয়েছে, যাতে দুটি ভগ্নাংশের হর একই ($4$) হয়।

### হর আলাদা হলে কী করি

::: concept অসমান টুকরো সরাসরি গোনা যায় না
একটি কেকের $\dfrac12$ আর $\dfrac13$ একসঙ্গে কতটুকু? টুকরো দুটি সমান মাপের নয়, তাই "$2$ টুকরো" বললে কিছু বোঝা যায় না। $2$ ও $3$-এর ল.সা.গু. $6$; কেকটি সমান $6$ টুকরো ভাবলে টুকরোর মাপ (হর) এক হয়ে যায়:
$$\frac12+\frac13=\frac36+\frac26=\frac56$$
:::

::: fig চিত্র: $\dfrac12$ ও $\dfrac13$-কে সমান মাপের টুকরো করে যোগ
<svg viewBox="0 0 440 168" width="430" class="anim">
<rect x="70" y="14" width="300" height="34" class=""/>
<rect x="70" y="14" width="150.0" height="34" class="fillA"/>
<line x1="220.0" y1="14" x2="220.0" y2="48"/>
<text x="38" y="25.0" class="num " text-anchor="middle">1</text><line x1="30.0" y1="31.0" x2="46.0" y2="31.0" class=""/><text x="38" y="47.0" class="num " text-anchor="middle">2</text>
<line x1="120.0" y1="14" x2="120.0" y2="48" class="thin dash aux s1"/>
<line x1="170.0" y1="14" x2="170.0" y2="48" class="thin dash aux s1"/>
<line x1="270.0" y1="14" x2="270.0" y2="48" class="thin dash aux s1"/>
<line x1="320.0" y1="14" x2="320.0" y2="48" class="thin dash aux s1"/>
<rect x="70" y="62" width="300" height="34" class=""/>
<rect x="70" y="62" width="100.0" height="34" class="fillB"/>
<line x1="170.0" y1="62" x2="170.0" y2="96"/>
<line x1="270.0" y1="62" x2="270.0" y2="96"/>
<text x="38" y="73.0" class="num " text-anchor="middle">1</text><line x1="30.0" y1="79.0" x2="46.0" y2="79.0" class=""/><text x="38" y="95.0" class="num " text-anchor="middle">3</text>
<line x1="120.0" y1="62" x2="120.0" y2="96" class="thin dash aux s1"/>
<line x1="220.0" y1="62" x2="220.0" y2="96" class="thin dash aux s1"/>
<line x1="320.0" y1="62" x2="320.0" y2="96" class="thin dash aux s1"/>
<text x="385" y="36" class="num s1" text-anchor="middle">=</text>
<text x="410" y="25" class="num s1 tA" text-anchor="middle">3</text><line x1="402.0" y1="31" x2="418.0" y2="31" class="s1"/><text x="410" y="47" class="num s1 tA" text-anchor="middle">6</text>
<text x="385" y="84" class="num s1" text-anchor="middle">=</text>
<text x="410" y="73" class="num s1 tB" text-anchor="middle">2</text><line x1="402.0" y1="79" x2="418.0" y2="79" class="s1"/><text x="410" y="95" class="num s1 tB" text-anchor="middle">6</text>
<rect x="70" y="122" width="300" height="34" class="s2"/>
<rect x="70" y="122" width="150.0" height="34" class="fillA s2"/>
<rect x="220.0" y="122" width="100.0" height="34" class="fillB s3"/>
<line x1="120.0" y1="122" x2="120.0" y2="156" class="s2"/>
<line x1="170.0" y1="122" x2="170.0" y2="156" class="s2"/>
<line x1="220.0" y1="122" x2="220.0" y2="156" class="s2"/>
<line x1="270.0" y1="122" x2="270.0" y2="156" class="s2"/>
<line x1="320.0" y1="122" x2="320.0" y2="156" class="s2"/>
<text x="38" y="144" class="bn s2" text-anchor="middle">যোগফল</text>
<text x="385" y="144" class="num s4" text-anchor="middle">=</text>
<text x="410" y="133" class="num s4 b" text-anchor="middle">5</text><line x1="402.0" y1="139" x2="418.0" y2="139" class="s4"/><text x="410" y="155" class="num s4 b" text-anchor="middle">6</text>
</svg>
:::

::: formula বীজগণিতীয় ভগ্নাংশের যোগ ও বিয়োগের নিয়ম
- প্রথমে ভগ্নাংশগুলোকে **লঘিষ্ঠ সাধারণ হরবিশিষ্ট** করতে হয়।
- **যোগফলের** হর $=$ লঘিষ্ঠ সাধারণ হর, আর লব $=$ রূপান্তরিত ভগ্নাংশগুলোর লবের যোগফল।
- **বিয়োগফলের** হর $=$ লঘিষ্ঠ সাধারণ হর, আর লব $=$ রূপান্তরিত ভগ্নাংশগুলোর লবের বিয়োগফল।

$$\frac ac+\frac bc=\frac{a+b}c \qquad\qquad \frac ac-\frac bc=\frac{a-b}c \qquad (c\neq0)$$
:::

**নিয়মটি কেন সত্য?** $\dfrac ac$ মানে $a$-কে $c$ দিয়ে ভাগ, অর্থাৎ $a\times\dfrac1c$। তাই
$$\frac ac+\frac bc=a\times\frac1c+b\times\frac1c=(a+b)\times\frac1c=\frac{a+b}c$$
বিয়োগেও ঠিক একইভাবে $(a-b)\times\dfrac1c$ আসে।

::: steps যোগ বা বিয়োগ করার ধাপ
1. **হর দেখো:** হরে একাধিক পদ থাকলে আগে উৎপাদকে বিশ্লেষণ করো।
2. **ল.সা.গু. নাও:** হরগুলোর ল.সা.গু.-ই লঘিষ্ঠ সাধারণ হর।
3. **রূপ বদলাও:** প্রতিটি হরে যে উৎপাদকটি কম আছে, তা দিয়ে লব ও হর দুটোকেই গুণ করো।
4. **লব মেলাও:** হর একবার লিখে লবগুলো যোগ বা বিয়োগ করো।
5. **ছোট করো:** লব ও হরে সাধারণ উৎপাদক থাকলে কেটে লঘিষ্ঠ আকারে নাও।
:::

### যোগ

::: example উদাহরণ ৭ (হর একই)
যোগ করো: $\dfrac xa$ এবং $\dfrac ya$

::: sol
দুটি ভগ্নাংশেরই হর $a$। তাই হর একবার লিখে লব দুটি যোগ করি।
$$\frac xa+\frac ya=\frac{x+y}a$$
**সংখ্যা বসিয়ে দেখি:** $x=2$, $y=3$, $a=7$ হলে $\dfrac27+\dfrac37=\dfrac57$, আর $\dfrac{x+y}a=\dfrac{2+3}7=\dfrac57$। মিলে গেছে।

**উত্তর:** $\dfrac{x+y}a$
:::
:::

::: warn হর কখনো যোগ হয় না
$\dfrac xa+\dfrac ya$ করতে গিয়ে $\dfrac{x+y}{a+a}=\dfrac{x+y}{2a}$ লেখা ভুল।

সংখ্যায় দেখো: $\dfrac12+\dfrac12=1$, কিন্তু হর যোগ করলে আসে $\dfrac{1+1}{2+2}=\dfrac12$। হর বলে টুকরোর মাপ। যোগ করলে টুকরোর সংখ্যা বাড়ে, মাপ বদলায় না।
:::

::: example উদাহরণ ৮ (হর আলাদা)
যোগফল নির্ণয় করো: $\dfrac{3a}{2x}+\dfrac b{2y}$

::: sol
হর $2x$ ও $2y$-এর ল.সা.গু. $=2xy$।

- $2x$-কে $2xy$ বানাতে $y$ দিয়ে গুণ করতে হবে।
- $2y$-কে $2xy$ বানাতে $x$ দিয়ে গুণ করতে হবে।

::: fig চিত্র: দুটি ভগ্নাংশকে একই হরে আনা
<svg viewBox="0 0 460 214" width="440" class="anim">
<rect x="10" y="30" width="200" height="84" rx="8" class="fillA sA"/>
<text x="46" y="66" class="num " text-anchor="middle">3<tspan class="lbl">a</tspan></text><line x1="34.0" y1="72" x2="58.0" y2="72" class=""/><text x="46" y="88" class="num " text-anchor="middle">2<tspan class="lbl">x</tspan></text>
<line x1="76" y1="68" x2="146" y2="68" class="arrow s1"/>
<text x="111" y="58" class="num b s1 tA" text-anchor="middle">× <tspan class="lbl">y</tspan></text>
<text x="111" y="90" class="bn small s1" text-anchor="middle">ওপরে-নিচে</text>
<text x="178" y="66" class="num s2" text-anchor="middle">3<tspan class="lbl">a</tspan><tspan class="lbl">y</tspan></text><line x1="162.0" y1="72" x2="194.0" y2="72" class="s2"/><text x="178" y="88" class="num s2" text-anchor="middle">2<tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text>
<rect x="250" y="30" width="200" height="84" rx="8" class="fillB sB"/>
<text x="286" y="66" class="num " text-anchor="middle"><tspan class="lbl">b</tspan></text><line x1="274.0" y1="72" x2="298.0" y2="72" class=""/><text x="286" y="88" class="num " text-anchor="middle">2<tspan class="lbl">y</tspan></text>
<line x1="316" y1="68" x2="386" y2="68" class="arrow s1"/>
<text x="351" y="58" class="num b s1 tB" text-anchor="middle">× <tspan class="lbl">x</tspan></text>
<text x="351" y="90" class="bn small s1" text-anchor="middle">ওপরে-নিচে</text>
<text x="418" y="66" class="num s2" text-anchor="middle"><tspan class="lbl">b</tspan><tspan class="lbl">x</tspan></text><line x1="402.0" y1="72" x2="434.0" y2="72" class="s2"/><text x="418" y="88" class="num s2" text-anchor="middle">2<tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text>
<text x="230" y="18" class="bn " text-anchor="end">লক্ষ্য হর (ল.সা.গু.)</text>
<text x="238" y="18" class="num b" text-anchor="start">= 2<tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text>
<text x="230" y="78" class="num b" text-anchor="middle">+</text>
<line x1="110" y1="116" x2="196" y2="146" class="arrow s3"/><line x1="350" y1="116" x2="264" y2="146" class="arrow s3"/>
<rect x="160" y="150" width="140" height="58" rx="8" class="fillC sC s3"/>
<text x="230" y="174" class="num s3 b" text-anchor="middle">3<tspan class="lbl">a</tspan><tspan class="lbl">y</tspan> + <tspan class="lbl">b</tspan><tspan class="lbl">x</tspan></text><line x1="191.0" y1="180" x2="269.0" y2="180" class="s3"/><text x="230" y="196" class="num s3 b" text-anchor="middle">2<tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text>
</svg>
:::

$$\begin{aligned}
\frac{3a}{2x}+\frac b{2y} &= \frac{3a\times y}{2x\times y}+\frac{b\times x}{2y\times x} \\[10pt]
&= \frac{3ay}{2xy}+\frac{bx}{2xy} \\[10pt]
&= \frac{3ay+bx}{2xy}
\end{aligned}$$
$3ay$ ও $bx$ সদৃশ পদ নয়, তাই লব আর ছোট হয় না।

**উত্তর:** $\dfrac{3ay+bx}{2xy}$
:::
:::

::: tip সাধারণ হর কত ছোট হবে?
$2x\times2y=4xy$ হর নিলেও চলে, তবে শেষে $2$ দিয়ে কাটতে হয়। ল.সা.গু. নিলে তা লাগে না।
:::

### বিয়োগ

::: example উদাহরণ ৯ (হর একই)
বিয়োগ করো: $\dfrac ax$ থেকে $\dfrac bx$

::: sol
"$\dfrac ax$ **থেকে**" বলা আছে, তাই $\dfrac ax$ আগে বসবে।
$$\frac ax-\frac bx=\frac{a-b}x$$
**উত্তর:** $\dfrac{a-b}x$
:::
:::

::: example উদাহরণ ১০ (হর আলাদা)
$\dfrac{2a}{3x}$ থেকে $\dfrac b{3y}$ বিয়োগ করো।

::: sol
হর $3x$ ও $3y$-এর ল.সা.গু. $=3xy$।
$$\begin{aligned}
\frac{2a}{3x}-\frac b{3y} &= \frac{2a\times y}{3x\times y}-\frac{b\times x}{3y\times x} \\[10pt]
&= \frac{2ay}{3xy}-\frac{bx}{3xy} \\[10pt]
&= \frac{2ay-bx}{3xy}
\end{aligned}$$
**উত্তর:** $\dfrac{2ay-bx}{3xy}$
:::
:::

::: example উদাহরণ ১১ (আগে হরের উৎপাদক)
বিয়োগফল নির্ণয় করো: $\dfrac1{a+2}-\dfrac1{a^2-4}$

::: sol
দ্বিতীয় হরটিকে উৎপাদকে ভাঙি। $x^2-y^2=(x+y)(x-y)$ সূত্রে
$$a^2-4=a^2-2^2=(a+2)(a-2)$$
হর দুটি $(a+2)$ ও $(a+2)(a-2)$; ল.সা.গু. $=(a+2)(a-2)$। প্রথম হরে $(a-2)$ নেই, তাই প্রথম ভগ্নাংশের লব ও হরকে $(a-2)$ দিয়ে গুণ করি।
$$\begin{aligned}
\frac1{a+2}-\frac1{a^2-4} &= \frac1{a+2}-\frac1{(a+2)(a-2)} \\[10pt]
&= \frac{1\times(a-2)}{(a+2)(a-2)}-\frac1{(a+2)(a-2)} \\[10pt]
&= \frac{(a-2)-1}{(a+2)(a-2)} \\[10pt]
&= \frac{a-2-1}{(a+2)(a-2)} \\[10pt]
&= \frac{a-3}{a^2-4}
\end{aligned}$$
**যাচাই:** $a=5$ হলে বামপক্ষ $=\dfrac17-\dfrac1{21}=\dfrac{3-1}{21}=\dfrac2{21}$, আর ডানপক্ষ $=\dfrac{5-3}{25-4}=\dfrac2{21}$। মিলে গেছে।

**উত্তর:** $\dfrac{a-3}{a^2-4}$
:::
:::

### বিয়োগে চিহ্নের ফাঁদ

যে ভগ্নাংশটি বিয়োগ হচ্ছে তার লবে একাধিক পদ থাকলে বিয়োগ চিহ্নটি **পুরো লবের** জন্য। তাই লবটি প্রথমে বন্ধনীতে লেখো, তারপর বন্ধনী তোলার সময় প্রতিটি পদের চিহ্ন বদলাও।

::: fig চিত্র: $5-(x-2)$ থেকে বন্ধনী তুললে দুটি পদেরই চিহ্ন বদলায়
<svg viewBox="0 0 420 148" width="390" class="anim">
<text x="60" y="60" class="num big" text-anchor="middle">5</text>
<text x="90" y="60" class="num big b tB" text-anchor="middle">−</text>
<text x="116" y="60" class="num big" text-anchor="middle">(</text>
<text x="140" y="60" class="num big" text-anchor="middle"><tspan class="lbl">x</tspan></text>
<text x="168" y="60" class="num big" text-anchor="middle">−</text>
<text x="194" y="60" class="num big" text-anchor="middle">2</text>
<text x="216" y="60" class="num big" text-anchor="middle">)</text>
<path d="M90 42 Q115 14 138 42" class="hl arrow s1"/><path d="M90 42 Q140 -14 184 42" class="hl arrow s2"/>
<text x="60" y="130" class="num big" text-anchor="middle">5</text>
<text x="120" y="130" class="num big b tB s1" text-anchor="middle">−</text>
<text x="140" y="130" class="num big s1" text-anchor="middle"><tspan class="lbl">x</tspan></text>
<text x="174" y="130" class="num big b tB s2" text-anchor="middle">+</text>
<text x="194" y="130" class="num big s2" text-anchor="middle">2</text>
<line x1="140" y1="70" x2="140" y2="110" class="aux arrow s1"/><line x1="194" y1="70" x2="194" y2="110" class="aux arrow s2"/>
<text x="250" y="42" class="bn " text-anchor="start">বিয়োগ চিহ্নটি বন্ধনীর</text>
<text x="250" y="62" class="bn " text-anchor="start">প্রতিটি পদে পৌঁছায়</text>
<text x="250" y="130" class="num big b tC s3" text-anchor="start">= 7 − <tspan class="lbl">x</tspan></text>
</svg>
:::

::: example বাড়তি উদাহরণ: লবে দুটি পদ
$\dfrac5x-\dfrac{x-2}x$ নির্ণয় করো।

::: sol
$$\begin{aligned}
\frac5x-\frac{x-2}x &= \frac{5-(x-2)}x \\[10pt]
&= \frac{5-x+2}x \\[10pt]
&= \frac{7-x}x
\end{aligned}$$
**যাচাই:** $x=3$ হলে $\dfrac53-\dfrac13=\dfrac43$ এবং $\dfrac{7-3}3=\dfrac43$।

**উত্তর:** $\dfrac{7-x}x$
:::
:::

::: warn শুধু প্রথম পদের চিহ্ন বদলানো
$\dfrac5x-\dfrac{x-2}x=\dfrac{5-x-2}x=\dfrac{3-x}x$ — এটি **ভুল**। $x=3$ বসালে আসে $0$, অথচ সঠিক মান $\dfrac43$। বন্ধনী না দেওয়াতেই ভুলটি হয়।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৯৭)
ছকের যোগ ও বিয়োগগুলো সম্পূর্ণ করো:

| যোগ | বিয়োগ |
|---|---|
| (১) $\dfrac15+\dfrac35$ | (২) $\dfrac45-\dfrac25$ |
| (৩) $\dfrac3m+\dfrac2n$ | (৪) $\dfrac5{ab}-\dfrac1a$ |
| (৫) $\dfrac2x+\dfrac5{2x}$ | (৬) $\dfrac7{xyz}-\dfrac{2z}{xy}$ |
| (৭) $\dfrac3m+\dfrac2{m^2}$ | (৮) $\dfrac5{p^2}-\dfrac2{3p}$ |

(পাঠ্যবইয়ে ঘরগুলোর নম্বর নেই; বোঝার সুবিধার জন্য এখানে নম্বর দেওয়া হলো।)

::: sol
**(১)** হর একই।
$$\frac15+\frac35=\frac{1+3}5=\frac45$$

**(২)** হর একই।
$$\frac45-\frac25=\frac{4-2}5=\frac25$$

**(৩)** $m$ ও $n$-এর ল.সা.গু. $=mn$।
$$\frac3m+\frac2n=\frac{3\times n}{m\times n}+\frac{2\times m}{n\times m}=\frac{3n+2m}{mn}$$

**(৪)** $ab$ ও $a$-এর ল.সা.গু. $=ab$। শুধু দ্বিতীয় ভগ্নাংশটি বদলাতে হবে।
$$\frac5{ab}-\frac1a=\frac5{ab}-\frac{1\times b}{a\times b}=\frac{5-b}{ab}$$

**(৫)** $x$ ও $2x$-এর ল.সা.গু. $=2x$।
$$\frac2x+\frac5{2x}=\frac{2\times2}{x\times2}+\frac5{2x}=\frac{4+5}{2x}=\frac9{2x}$$

**(৬)** $xyz$ ও $xy$-এর ল.সা.গু. $=xyz$।
$$\frac7{xyz}-\frac{2z}{xy}=\frac7{xyz}-\frac{2z\times z}{xy\times z}=\frac{7-2z^2}{xyz}$$

**(৭)** $m$ ও $m^2$-এর ল.সা.গু. $=m^2$।
$$\frac3m+\frac2{m^2}=\frac{3\times m}{m\times m}+\frac2{m^2}=\frac{3m+2}{m^2}$$

**(৮)** $p^2$ ও $3p$-এর ল.সা.গু. $=3p^2$।
$$\frac5{p^2}-\frac2{3p}=\frac{5\times3}{p^2\times3}-\frac{2\times p}{3p\times p}=\frac{15-2p}{3p^2}$$

**উত্তর:** (১) $\dfrac45$  (২) $\dfrac25$  (৩) $\dfrac{3n+2m}{mn}$  (৪) $\dfrac{5-b}{ab}$  (৫) $\dfrac9{2x}$  (৬) $\dfrac{7-2z^2}{xyz}$  (৭) $\dfrac{3m+2}{m^2}$  (৮) $\dfrac{15-2p}{3p^2}$
:::
:::
