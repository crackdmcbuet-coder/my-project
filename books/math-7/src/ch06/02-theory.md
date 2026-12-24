## ৬.২ সাধারণ হরবিশিষ্ট ভগ্নাংশ

এতক্ষণ একটি ভগ্নাংশকে ছোট করেছি। এবার উল্টো কাজ: দুই বা তার বেশি ভগ্নাংশের মান না বদলে তাদের **হর সমান** করব। ভগ্নাংশ যোগ-বিয়োগ করতে এই কাজটি সবার আগে লাগে। (পাঠ্যবইয়ে এটি অনুচ্ছেদ ৬.৪।)

### হর সমান করা মানে কী

::: concept সমান মাপের টুকরো
একটি পাউরুটির $\dfrac12$ অংশ তোমার, আরেকটি একই মাপের পাউরুটির $\dfrac13$ অংশ তোমার বন্ধুর। টুকরোগুলোর মাপ আলাদা, তাই সরাসরি তুলনা করা কঠিন।

দুটি পাউরুটিকেই সমান $6$ ভাগে কাটলে তুমি পাও $3$ টুকরো, বন্ধু পায় $2$ টুকরো। এখন সব টুকরো এক মাপের:

$$\frac12=\frac{1\times3}{2\times3}=\frac36, \qquad \frac13=\frac{1\times2}{3\times2}=\frac26$$

ভাগের পরিমাণ বদলায়নি, শুধু লেখার ধরন বদলেছে। আর $6$ হলো $2$ ও $3$-এর ল.সা.গু.।
:::

::: fig চিত্র: $\dfrac12$ ও $\dfrac13$ কে ছয় ভাগের মাপে লেখা
<svg viewBox="0 0 400 250" width="380" class="anim">
<rect x="70" y="12" width="120" height="34" class="fillA s1"/>
<rect x="70" y="12" width="240" height="34" class="s1"/>
<line x1="190" y1="12" x2="190" y2="46" class="s1"/>
<text x="38" y="24" class="num s1" text-anchor="middle">1</text>
<line x1="29" y1="29" x2="47" y2="29" class="thin s1"/>
<text x="38" y="44" class="num s1" text-anchor="middle">2</text>
<rect x="70" y="66" width="80" height="34" class="fillB s2"/>
<rect x="70" y="66" width="240" height="34" class="s2"/>
<line x1="150" y1="66" x2="150" y2="100" class="s2"/>
<line x1="230" y1="66" x2="230" y2="100" class="s2"/>
<text x="38" y="78" class="num s2" text-anchor="middle">1</text>
<line x1="29" y1="83" x2="47" y2="83" class="thin s2"/>
<text x="38" y="98" class="num s2" text-anchor="middle">3</text>
<text x="190" y="128" class="bn s3" text-anchor="middle">দুটিকেই সমান ছয় ভাগ করি</text>
<rect x="70" y="144" width="120" height="34" class="fillA s3"/>
<rect x="70" y="144" width="240" height="34" class="s3"/>
<line x1="190" y1="144" x2="190" y2="178" class="s3"/>
<line x1="110" y1="144" x2="110" y2="178" class="dash hl s4"/>
<line x1="150" y1="144" x2="150" y2="178" class="dash hl s4"/>
<line x1="230" y1="144" x2="230" y2="178" class="dash hl s4"/>
<line x1="270" y1="144" x2="270" y2="178" class="dash hl s4"/>
<text x="38" y="156" class="num s3" text-anchor="middle">1</text>
<line x1="29" y1="161" x2="47" y2="161" class="thin s3"/>
<text x="38" y="176" class="num s3" text-anchor="middle">2</text>
<text x="334" y="166" class="num s4" text-anchor="middle">=</text>
<text x="360" y="156" class="num s4" text-anchor="middle">3</text>
<line x1="351" y1="161" x2="369" y2="161" class="thin s4"/>
<text x="360" y="176" class="num s4" text-anchor="middle">6</text>
<rect x="70" y="198" width="80" height="34" class="fillB s5"/>
<rect x="70" y="198" width="240" height="34" class="s5"/>
<line x1="150" y1="198" x2="150" y2="232" class="s5"/>
<line x1="230" y1="198" x2="230" y2="232" class="s5"/>
<line x1="110" y1="198" x2="110" y2="232" class="dash hl s6"/>
<line x1="190" y1="198" x2="190" y2="232" class="dash hl s6"/>
<line x1="270" y1="198" x2="270" y2="232" class="dash hl s6"/>
<text x="38" y="210" class="num s5" text-anchor="middle">1</text>
<line x1="29" y1="215" x2="47" y2="215" class="thin s5"/>
<text x="38" y="230" class="num s5" text-anchor="middle">3</text>
<text x="334" y="220" class="num s6" text-anchor="middle">=</text>
<text x="360" y="210" class="num s6" text-anchor="middle">2</text>
<line x1="351" y1="215" x2="369" y2="215" class="thin s6"/>
<text x="360" y="230" class="num s6" text-anchor="middle">6</text>
</svg>
:::

::: formula সাধারণ হরবিশিষ্ট (সমহরবিশিষ্ট) ভগ্নাংশ
যেসব ভগ্নাংশের হর একই, তাদের **সাধারণ হরবিশিষ্ট** বা **সমহরবিশিষ্ট** ভগ্নাংশ বলে। যেমন $\dfrac36,\ \dfrac26$ অথবা $\dfrac{a}{x},\ \dfrac{b}{x}$।

হর সমান করার ভিত্তি সমতুল ভগ্নাংশের নিয়ম:

$$\frac{a}{b}=\frac{a\times c}{b\times c} \qquad (b\neq0,\ c\neq0)$$
:::

### অক্ষর থাকলেও একই কাজ

$\dfrac{a}{2b}$ ও $\dfrac{m}{3n}$ ভগ্নাংশ দুটির হর $2b$ ও $3n$। আগে হরের ল.সা.গু. বের করি:

- সংখ্যা: $2$ ও $3$-এর ল.সা.গু. $6$
- অক্ষর: একটিতে $b$, অন্যটিতে $n$; দুটিই নিতে হবে, অর্থাৎ $bn$

তাই $2b$ ও $3n$-এর ল.সা.গু. $6bn$। এটিই হবে দুটি ভগ্নাংশের নতুন হর। কত দিয়ে গুণ করলে পুরোনো হর থেকে $6bn$ হবে, তা ভাগ করলেই জানা যায়।

$$\begin{aligned}
\frac{a}{2b} &= \frac{a\times3n}{2b\times3n} && [\because 6bn\div2b=3n] \\
&= \frac{3an}{6bn}
\end{aligned}$$

$$\begin{aligned}
\frac{m}{3n} &= \frac{m\times2b}{3n\times2b} && [\because 6bn\div3n=2b] \\
&= \frac{2bm}{6bn}
\end{aligned}$$

$\therefore$ সাধারণ হরবিশিষ্ট ভগ্নাংশ দুটি $\dfrac{3an}{6bn},\ \dfrac{2bm}{6bn}$।

### সাধারণ হর করার নিয়ম

::: steps তিন ধাপে সাধারণ হর
1. **ল.সা.গু. বের করো:** সব ভগ্নাংশের হরের ল.সা.গু. নাও। হর যোগ বা বিয়োগ দিয়ে লেখা থাকলে আগে উৎপাদকে ভাঙো।
2. **ভাগ করো:** ল.সা.গু.-কে প্রতিটি ভগ্নাংশের হর দিয়ে আলাদা করে ভাগ করে ভাগফল লেখো।
3. **গুণ করো:** যে হরের জন্য যে ভাগফল পেলে, সেটি দিয়ে সেই ভগ্নাংশের লব ও হর দুটিকেই গুণ করো।
:::

::: concept নিয়মটি কেন কাজ করে
কোনো হর $b$ আর হরগুলোর ল.সা.গু. $L$ হলে $L\div b=c$ মানে $b\times c=L$। তাই

$$\frac{a}{b}=\frac{a\times c}{b\times c}=\frac{a\times c}{L}$$

লব ও হর একই রাশি দিয়ে গুণ হওয়ায় মান একই থাকে, আর হর হয়ে যায় $L$। সব ভগ্নাংশের বেলায় $L$ একই, তাই সবার হর সমান হয়।
:::

::: cards হর দেখে ল.সা.গু. বের করার উপায়
- **আলাদা অক্ষর**
  $2b,\ 3n \to 6bn$ — সংখ্যার ল.সা.গু. নিয়ে সব অক্ষর পাশে লেখো।
- **একই অক্ষরের ঘাত**
  $4x,\ 2x^2 \to 4x^2$ — অক্ষরের সবচেয়ে বড় ঘাতটি নাও।
- **একাধিক পদের হর**
  $a^2-4,\ a^2+3a-10$ — আগে উৎপাদকে ভাঙো, তারপর ল.সা.গু.।
:::

### এক পদের হর

::: example উদাহরণ ৪
সাধারণ হরবিশিষ্ট ভগ্নাংশে প্রকাশ করো: $\dfrac{a}{4x},\ \dfrac{b}{2x^2}$

::: sol
**ধাপ ১ (ল.সা.গু.):** $4$ ও $2$-এর ল.সা.গু. $4$; $x$ ও $x^2$-এর মধ্যে বড় ঘাত $x^2$। তাই হর দুটির ল.সা.গু. $4x^2$।

**ধাপ ২ (ভাগ):** $4x^2\div4x=x$ এবং $4x^2\div2x^2=2$।

**ধাপ ৩ (গুণ):**

$$\frac{a}{4x}=\frac{a\times x}{4x\times x}=\frac{ax}{4x^2}$$

$$\frac{b}{2x^2}=\frac{b\times2}{2x^2\times2}=\frac{2b}{4x^2}$$

**উত্তর:** $\dfrac{ax}{4x^2},\ \dfrac{2b}{4x^2}$
:::
:::

::: warn শুধু হরকে গুণ করলে চলবে না
$\dfrac{a}{4x}$-কে $\dfrac{a}{4x^2}$ লিখলে ভুল। এতে হর বদলেছে, কিন্তু লব বদলায়নি; ফলে ভগ্নাংশের মানই পাল্টে গেছে। হরকে $x$ দিয়ে গুণ করলে লবকেও $x$ দিয়ে গুণ করতে হবে: $\dfrac{ax}{4x^2}$।
:::

::: tip হরগুলো গুণ করলেও হয়, তবে ল.সা.গু. নেওয়াই ভালো
$4x\times2x^2=8x^3$-কেও সাধারণ হর করা যেত। কিন্তু তাতে লব-হর অকারণে বড় হয়। ল.সা.গু. $4x^2$ সবচেয়ে ছোট সাধারণ হর, তাই হিসাবও সবচেয়ে কম।
:::

### একাধিক পদের হর: আগে উৎপাদক

$12$ ও $18$-এর ল.সা.গু. বের করতে যেমন $12=2\times2\times3$ আর $18=2\times3\times3$ ভাঙি, তেমনি $a^2-4$-এর মতো হরকেও আগে উৎপাদকে ভাঙতে হয়। তখন কোন উৎপাদক দুই হরেই আছে তা চোখে পড়ে।

হর ভাঙতে লঘুকরণের সেই একই পথগুলো লাগে: সাধারণ উৎপাদক নেওয়া, দুই বর্গের অন্তরের সূত্র, আর মধ্যপদ বিশ্লেষণ।

::: example উদাহরণ ৫
সাধারণ হরবিশিষ্ট ভগ্নাংশে রূপান্তর করো: $\dfrac{2}{a^2-4},\ \dfrac{5}{a^2+3a-10}$

::: sol
**ধাপ ১ (উৎপাদক ও ল.সা.গু.):**

১ম হর $=a^2-4=a^2-2^2=(a+2)(a-2)$

২য় হরের জন্য এমন দুটি সংখ্যা চাই যাদের গুণফল $-10$, যোগফল $3$। সংখ্যা দুটি $5$ ও $-2$।

$$\begin{aligned}
a^2+3a-10 &= a^2-2a+5a-10 \\
&= a(a-2)+5(a-2) \\
&= (a-2)(a+5)
\end{aligned}$$

$(a-2)$ দুই হরেই আছে, তাই ল.সা.গু.-তে একবারই নেব। ল.সা.গু. $=(a+2)(a-2)(a+5)$।

**ধাপ ২ (ভাগ):** ল.সা.গু.-কে ১ম হর দিয়ে ভাগ করলে থাকে $(a+5)$, ২য় হর দিয়ে ভাগ করলে থাকে $(a+2)$।

**ধাপ ৩ (গুণ):**

$$\begin{aligned}
\frac{2}{a^2-4} &= \frac{2}{(a+2)(a-2)} \\
&= \frac{2\times(a+5)}{(a+2)(a-2)\times(a+5)} \\
&= \frac{2(a+5)}{(a^2-4)(a+5)}
\end{aligned}$$

$$\begin{aligned}
\frac{5}{a^2+3a-10} &= \frac{5}{(a-2)(a+5)} \\
&= \frac{5\times(a+2)}{(a-2)(a+5)\times(a+2)} \\
&= \frac{5(a+2)}{(a^2-4)(a+5)}
\end{aligned}$$

**উত্তর:** $\dfrac{2(a+5)}{(a^2-4)(a+5)},\ \dfrac{5(a+2)}{(a^2-4)(a+5)}$
:::
:::

::: tip সংখ্যা বসিয়ে উত্তর যাচাই
উদাহরণ ৫-এ $a=3$ বসাও।

- ১ম ভগ্নাংশ: $\dfrac{2}{9-4}=\dfrac25$; উত্তর থেকে $\dfrac{2\times8}{5\times8}=\dfrac{16}{40}=\dfrac25$
- ২য় ভগ্নাংশ: $\dfrac{5}{9+9-10}=\dfrac58$; উত্তর থেকে $\dfrac{5\times5}{5\times8}=\dfrac{25}{40}=\dfrac58$

মান মিলেছে, আর দুটির হরই $40$। এমন সংখ্যা বসাবে না যাতে কোনো হর $0$ হয় (এখানে $2,\ -2,\ -5$)।
:::

::: warn উত্তরে আবার কাটাকাটি কোরো না
$\dfrac{2(a+5)}{(a^2-4)(a+5)}$ থেকে $(a+5)$ কেটে দিলে আবার $\dfrac{2}{a^2-4}$ ফিরে আসে, হর আর সমান থাকে না। এখানে কাজ হর সমান করা, লঘিষ্ঠ করা নয়।
:::

### তিনটি ভগ্নাংশ একসঙ্গে

ভগ্নাংশ তিনটি হলেও নিয়ম একই। ল.সা.গু.-তে প্রতিটি আলাদা উৎপাদক থাকবে। তারপর প্রতিটি হরে কোন উৎপাদকগুলো **নেই** তা খুঁজে সেগুলো দিয়ে গুণ করো।

::: example উদাহরণ ৬
সাধারণ হরবিশিষ্ট ভগ্নাংশে পরিণত করো: $\dfrac{1}{x^2+3x},\ \dfrac{2}{x^2+5x+6},\ \dfrac{3}{x^2-x-12}$

::: sol
**ধাপ ১ (উৎপাদক ও ল.সা.গু.):**

১ম হর $=x^2+3x=x(x+3)$

২য় হর (গুণফল $6$, যোগফল $5$: সংখ্যা দুটি $2$ ও $3$):

$$\begin{aligned}
x^2+5x+6 &= x^2+2x+3x+6 \\
&= x(x+2)+3(x+2) \\
&= (x+2)(x+3)
\end{aligned}$$

৩য় হর (গুণফল $-12$, যোগফল $-1$: সংখ্যা দুটি $3$ ও $-4$):

$$\begin{aligned}
x^2-x-12 &= x^2+3x-4x-12 \\
&= x(x+3)-4(x+3) \\
&= (x+3)(x-4)
\end{aligned}$$

আলাদা উৎপাদকগুলো $x,\ (x+2),\ (x+3),\ (x-4)$। তাই ল.সা.গু. $=x(x+2)(x+3)(x-4)$।

::: fig চিত্র: কোন হরে কোন উৎপাদক আছে, কোনটি নেই
<svg viewBox="0 0 520 262" width="500" class="anim">
<text x="118" y="34" class="bn s1" text-anchor="end">১ম হর</text>
<rect x="130" y="12" width="78" height="34" rx="6" class="fillA sA s1"/>
<text x="169" y="34" class="lbl s1" text-anchor="middle">x</text>
<rect x="216" y="12" width="78" height="34" rx="6" class="dash hl s5"/>
<text x="255" y="34" class="lbl tB s5" text-anchor="middle">x <tspan class="num" font-style="normal">+ 2</tspan></text>
<rect x="302" y="12" width="78" height="34" rx="6" class="fillA sA s1"/>
<text x="341" y="34" class="lbl s1" text-anchor="middle">x <tspan class="num" font-style="normal">+ 3</tspan></text>
<rect x="388" y="12" width="78" height="34" rx="6" class="dash hl s5"/>
<text x="427" y="34" class="lbl tB s5" text-anchor="middle">x <tspan class="num" font-style="normal">− 4</tspan></text>
<text x="118" y="80" class="bn s2" text-anchor="end">২য় হর</text>
<rect x="130" y="58" width="78" height="34" rx="6" class="dash hl s6"/>
<text x="169" y="80" class="lbl tB s6" text-anchor="middle">x</text>
<rect x="216" y="58" width="78" height="34" rx="6" class="fillA sA s2"/>
<text x="255" y="80" class="lbl s2" text-anchor="middle">x <tspan class="num" font-style="normal">+ 2</tspan></text>
<rect x="302" y="58" width="78" height="34" rx="6" class="fillA sA s2"/>
<text x="341" y="80" class="lbl s2" text-anchor="middle">x <tspan class="num" font-style="normal">+ 3</tspan></text>
<rect x="388" y="58" width="78" height="34" rx="6" class="dash hl s6"/>
<text x="427" y="80" class="lbl tB s6" text-anchor="middle">x <tspan class="num" font-style="normal">− 4</tspan></text>
<text x="118" y="126" class="bn s3" text-anchor="end">৩য় হর</text>
<rect x="130" y="104" width="78" height="34" rx="6" class="dash hl s7"/>
<text x="169" y="126" class="lbl tB s7" text-anchor="middle">x</text>
<rect x="216" y="104" width="78" height="34" rx="6" class="dash hl s7"/>
<text x="255" y="126" class="lbl tB s7" text-anchor="middle">x <tspan class="num" font-style="normal">+ 2</tspan></text>
<rect x="302" y="104" width="78" height="34" rx="6" class="fillA sA s3"/>
<text x="341" y="126" class="lbl s3" text-anchor="middle">x <tspan class="num" font-style="normal">+ 3</tspan></text>
<rect x="388" y="104" width="78" height="34" rx="6" class="fillA sA s3"/>
<text x="427" y="126" class="lbl s3" text-anchor="middle">x <tspan class="num" font-style="normal">− 4</tspan></text>
<line x1="20" y1="152" x2="470" y2="152" class="thin s4"/>
<text x="118" y="188" class="bn s4" text-anchor="end">হরের ল.সা.গু.</text>
<rect x="130" y="166" width="78" height="34" rx="6" class="fillC sC s4"/>
<text x="169" y="188" class="lbl s4" text-anchor="middle">x</text>
<rect x="216" y="166" width="78" height="34" rx="6" class="fillC sC s4"/>
<text x="255" y="188" class="lbl s4" text-anchor="middle">x <tspan class="num" font-style="normal">+ 2</tspan></text>
<rect x="302" y="166" width="78" height="34" rx="6" class="fillC sC s4"/>
<text x="341" y="188" class="lbl s4" text-anchor="middle">x <tspan class="num" font-style="normal">+ 3</tspan></text>
<rect x="388" y="166" width="78" height="34" rx="6" class="fillC sC s4"/>
<text x="427" y="188" class="lbl s4" text-anchor="middle">x <tspan class="num" font-style="normal">− 4</tspan></text>
<rect x="60" y="222" width="22" height="16" rx="4" class="fillA sA s1"/>
<text x="90" y="235" class="bn small s1">হরে আছে</text>
<rect x="210" y="222" width="22" height="16" rx="4" class="dash hl s5"/>
<text x="240" y="235" class="bn small s5">হরে নেই, তাই এটি দিয়ে লব ও হরকে গুণ করি</text>
</svg>
:::

**ধাপ ২ (ভাগ):** ল.সা.গু.-কে হর দিয়ে ভাগ করলে ঠিক "নেই" উৎপাদকগুলোই পাওয়া যায়।

| ভগ্নাংশ | হর | ভাগফল |
|---|---|---|
| ১ম | $x(x+3)$ | $(x+2)(x-4)$ |
| ২য় | $(x+2)(x+3)$ | $x(x-4)$ |
| ৩য় | $(x+3)(x-4)$ | $x(x+2)$ |

**ধাপ ৩ (গুণ):**

$$\begin{aligned}
\frac{1}{x^2+3x} &= \frac{1\times(x+2)(x-4)}{x(x+3)\times(x+2)(x-4)} \\
&= \frac{(x+2)(x-4)}{x(x+2)(x+3)(x-4)}
\end{aligned}$$

$$\begin{aligned}
\frac{2}{x^2+5x+6} &= \frac{2\times x(x-4)}{(x+2)(x+3)\times x(x-4)} \\
&= \frac{2x(x-4)}{x(x+2)(x+3)(x-4)}
\end{aligned}$$

$$\begin{aligned}
\frac{3}{x^2-x-12} &= \frac{3\times x(x+2)}{(x+3)(x-4)\times x(x+2)} \\
&= \frac{3x(x+2)}{x(x+2)(x+3)(x-4)}
\end{aligned}$$

**উত্তর:** ভগ্নাংশ তিনটি যথাক্রমে

$$\frac{(x+2)(x-4)}{x(x+2)(x+3)(x-4)},\quad \frac{2x(x-4)}{x(x+2)(x+3)(x-4)},\quad \frac{3x(x+2)}{x(x+2)(x+3)(x-4)}$$
:::
:::

::: warn একই উৎপাদক বারবার নিও না
উদাহরণ ৬-এ $(x+3)$ তিনটি হরেই আছে, কিন্তু কোনো হরেই একবারের বেশি নেই। তাই ল.সা.গু.-তে $(x+3)$ একবারই বসবে, $(x+3)^3$ নয়। কোনো হরে $(x+3)^2$ থাকলে তখন $(x+3)^2$ নিতে হতো।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৯৪)
১। রাশি তিনটির ল.সা.গু. নির্ণয় করো: $a^2+3a,\ a^2+5a+6,\ a^2-a-12$

২। সাধারণ হরবিশিষ্ট ভগ্নাংশে প্রকাশ করো: $\dfrac{a}{2x},\ \dfrac{b}{4y}$

::: sol
**১।** প্রতিটি রাশিকে উৎপাদকে ভাঙি।

১ম রাশি $=a^2+3a=a(a+3)$

$$\begin{aligned}
\text{২য় রাশি} &= a^2+5a+6 \\
&= a^2+2a+3a+6 \\
&= a(a+2)+3(a+2) \\
&= (a+2)(a+3)
\end{aligned}$$

$$\begin{aligned}
\text{৩য় রাশি} &= a^2-a-12 \\
&= a^2+3a-4a-12 \\
&= a(a+3)-4(a+3) \\
&= (a+3)(a-4)
\end{aligned}$$

আলাদা উৎপাদকগুলো $a,\ (a+2),\ (a+3),\ (a-4)$; কোনোটিই এক রাশিতে একবারের বেশি নেই।

**উত্তর:** ল.সা.গু. $=a(a+2)(a+3)(a-4)$

**২।** $2$ ও $4$-এর ল.সা.গু. $4$; অক্ষর $x$ ও $y$ আলাদা। তাই হর $2x$ ও $4y$-এর ল.সা.গু. $4xy$।

$$\begin{aligned}
\frac{a}{2x} &= \frac{a\times2y}{2x\times2y} && [\because 4xy\div2x=2y] \\
&= \frac{2ay}{4xy}
\end{aligned}$$

$$\begin{aligned}
\frac{b}{4y} &= \frac{b\times x}{4y\times x} && [\because 4xy\div4y=x] \\
&= \frac{bx}{4xy}
\end{aligned}$$

**উত্তর:** $\dfrac{2ay}{4xy},\ \dfrac{bx}{4xy}$
:::
:::
