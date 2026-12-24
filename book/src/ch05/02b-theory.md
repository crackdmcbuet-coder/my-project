### হরে চলকযুক্ত সমীকরণ

এক পাশে একটি ভগ্নাংশ, অন্য পাশে আরেকটি ভগ্নাংশ থাকলে **আড়গুণন** করে হর সরানো যায়।

::: formula আড়গুণন
$b\neq0,\ d\neq0$ এবং $\dfrac{a}{b}=\dfrac{c}{d}$ হলে, $ad=bc$

**কেন সত্য:** উভয়পক্ষকে $bd$ দিয়ে গুণ করলে বামে $\dfrac ab\times bd=ad$, ডানে $\dfrac cd\times bd=bc$।
:::

::: fig চিত্র: আড়গুণনে কোনাকুনি গুণ হয়
<svg viewBox="0 0 440 130" width="400" class="anim">
<text x="60" y="44" class="lbl big s1" text-anchor="middle">a</text>
<line x1="42" y1="62" x2="78" y2="62" class="s1"/>
<text x="60" y="92" class="lbl big s1" text-anchor="middle">b</text>
<text x="110" y="68" class="num big s1" text-anchor="middle">=</text>
<text x="160" y="44" class="lbl big s1" text-anchor="middle">c</text>
<line x1="142" y1="62" x2="178" y2="62" class="s1"/>
<text x="160" y="92" class="lbl big s1" text-anchor="middle">d</text>
<line x1="93" y1="53" x2="72" y2="42" class="sA arrow s2"/>
<line x1="127" y1="71" x2="148" y2="82" class="sA arrow s2"/>
<line x1="93" y1="71" x2="72" y2="82" class="sB arrow s3"/>
<line x1="127" y1="53" x2="148" y2="42" class="sB arrow s3"/>
<line x1="200" y1="62" x2="238" y2="62" class="aux arrow s4"/>
<rect x="252" y="36" width="170" height="52" rx="8" class="fillW sD s4"/>
<text x="290" y="68" class="lbl b tA s4" text-anchor="middle">a × d</text>
<text x="337" y="68" class="num s4" text-anchor="middle">=</text>
<text x="384" y="68" class="lbl b tB s4" text-anchor="middle">b × c</text>
</svg>
:::

::: example উদাহরণ ৩
সমাধান করো ও সমাধান সেট লেখো: $\dfrac{6x+1}{15}-\dfrac{2x-4}{7x-1}=\dfrac{2x-1}{5}$

::: sol
হরে $7x-1$ আছে, তাই $7x-1\neq0$, অর্থাৎ $x\neq\dfrac17$।

ধ্রুবক হরের পদ দুটিকে এক পাশে আনলে কাজ সহজ হয়।
$$\begin{aligned}
& \frac{6x+1}{15}-\frac{2x-4}{7x-1}=\frac{2x-1}{5} \\[8pt]
\text{বা, } & \frac{6x+1}{15}-\frac{2x-1}{5}=\frac{2x-4}{7x-1} && [\text{পক্ষান্তর করে}] \\[8pt]
\text{বা, } & \frac{6x+1-3(2x-1)}{15}=\frac{2x-4}{7x-1} \\[8pt]
\text{বা, } & \frac{6x+1-6x+3}{15}=\frac{2x-4}{7x-1} \\[8pt]
\text{বা, } & \frac{4}{15}=\frac{2x-4}{7x-1}
\end{aligned}$$

এবার দুই পাশে একটি করে ভগ্নাংশ, তাই আড়গুণন করা যায়।
$$\begin{aligned}
& 15(2x-4)=4(7x-1) && [\text{আড়গুণন করে}] \\
\text{বা, } & 30x-60=28x-4 \\
\text{বা, } & 30x-28x=60-4 && [\text{পক্ষান্তর করে}] \\
\text{বা, } & 2x=56 \\
\text{বা, } & x=28
\end{aligned}$$

$x=28$ হলে $7x-1=195\neq0$, তাই মানটি গ্রহণযোগ্য।

**যাচাই:** বামপক্ষ $=\dfrac{169}{15}-\dfrac{52}{195}=\dfrac{169}{15}-\dfrac{4}{15}=\dfrac{165}{15}=11$, ডানপক্ষ $=\dfrac{55}{5}=11$।

**উত্তর:** সমাধান $x=28$ এবং সমাধান সেট $S=\{28\}$
:::
:::

::: warn বিয়োগ চিহ্নের পরের লব
উদাহরণ ৩-এ ভগ্নাংশ দুটি এক করার সময় বিয়োগ চিহ্নটি খেয়াল করো। $\dfrac{6x+1}{15}-\dfrac{2x-1}{5}$ এর লব $6x+1-3(2x-1)=6x+1-6x+3$। চিহ্নটি বন্ধনীর **দুটি পদেই** কাজ করে; তাই $-3$ নয়, $+3$ হবে।
:::

::: warn হর শূন্য হয় এমন মান বাদ
হরে চলক থাকলে শুরুতেই দেখে নাও কোন মানে হর শূন্য হয়। শেষে সেই মানটিই এলে তা সমাধান **নয়**, কারণ শূন্য হরের ভগ্নাংশ অর্থহীন। নিচের উদাহরণে ঠিক এটাই ঘটে।
:::

::: example অতিরিক্ত উদাহরণ ৫ — পাওয়া মান বাদ পড়ে
সমাধান সেট নির্ণয় করো: $\dfrac{x}{x-2}=3+\dfrac{2}{x-2}$

::: sol
এখানে $x-2\neq0$, অর্থাৎ $x\neq2$। উভয়পক্ষকে $(x-2)$ দিয়ে গুণ করে পাই,
$$\begin{aligned}
& x=3(x-2)+2 \\
\text{বা, } & x=3x-6+2 \\
\text{বা, } & x-3x=-4 && [\text{পক্ষান্তর করে}] \\
\text{বা, } & -2x=-4 \\
\text{বা, } & x=2
\end{aligned}$$

কিন্তু $x=2$ হলে হর $x-2=0$ হয়ে যায়। তাই মানটি গ্রহণযোগ্য নয়; সমীকরণটির কোনো সমাধান নেই।

**উত্তর:** $S=\varnothing$
:::
:::

### লব সমান, হর অসমান

::: concept দুটি ভগ্নাংশের লব এক, হর আলাদা, তবু মান সমান?
সমান মাপের দুটি রুটির কথা ভাবো। $\dfrac34$ আর $\dfrac35$ সমান নয়, কারণ টুকরোর মাপ আলাদা। কিন্তু **কোনো টুকরোই না নিলে** টুকরোর মাপে কিছু আসে যায় না: $\dfrac04=\dfrac05=0$। অর্থাৎ লব এক ও হর আলাদা হলে ভগ্নাংশ দুটি সমান হয় কেবল লব শূন্য হলে।
:::

::: fig চিত্র: লব শূন্য হলেই কেবল দুটি ভগ্নাংশ সমান
<svg viewBox="0 0 540 176" width="500" class="anim">
<text x="150" y="22" class="bn b s1" text-anchor="middle">লব 3, হর আলাদা</text>
<rect x="60" y="38" width="45" height="30" class="fillB s1"/>
<rect x="105" y="38" width="45" height="30" class="fillB s1"/>
<rect x="150" y="38" width="45" height="30" class="fillB s1"/>
<rect x="195" y="38" width="45" height="30" class="fillW s1"/>
<text x="50" y="58" class="num s1" text-anchor="end">3/4</text>
<rect x="60" y="88" width="36" height="30" class="fillB s2"/>
<rect x="96" y="88" width="36" height="30" class="fillB s2"/>
<rect x="132" y="88" width="36" height="30" class="fillB s2"/>
<rect x="168" y="88" width="36" height="30" class="fillW s2"/>
<rect x="204" y="88" width="36" height="30" class="fillW s2"/>
<text x="50" y="108" class="num s2" text-anchor="end">3/5</text>
<text x="150" y="148" class="bn b tB s3" text-anchor="middle">রঙিন অংশ অসমান</text>
<text x="150" y="169" class="num s3" text-anchor="middle">3/4 ≠ 3/5</text>
<text x="425" y="22" class="bn b s4" text-anchor="middle">লব 0, হর আলাদা</text>
<rect x="335" y="38" width="45" height="30" class="fillW s4"/>
<rect x="380" y="38" width="45" height="30" class="fillW s4"/>
<rect x="425" y="38" width="45" height="30" class="fillW s4"/>
<rect x="470" y="38" width="45" height="30" class="fillW s4"/>
<text x="325" y="58" class="num s4" text-anchor="end">0/4</text>
<rect x="335" y="88" width="36" height="30" class="fillW s5"/>
<rect x="371" y="88" width="36" height="30" class="fillW s5"/>
<rect x="407" y="88" width="36" height="30" class="fillW s5"/>
<rect x="443" y="88" width="36" height="30" class="fillW s5"/>
<rect x="479" y="88" width="36" height="30" class="fillW s5"/>
<text x="325" y="108" class="num s5" text-anchor="end">0/5</text>
<text x="425" y="148" class="bn b tC s6" text-anchor="middle">দুটোই শূন্য, তাই সমান</text>
<text x="425" y="169" class="num s6" text-anchor="middle">0/4 = 0/5 = 0</text>
</svg>
:::

::: formula সমান লবের নিয়ম
$\dfrac{N}{P}=\dfrac{N}{Q}$ এবং $P\neq Q$ (যেখানে $P,\ Q\neq0$) হলে, $N=0$

**কেন সত্য:** আড়গুণন করে $NQ=NP$, বা $N(Q-P)=0$। $Q-P\neq0$ বলে উভয়পক্ষকে $(Q-P)$ দিয়ে ভাগ করলে $N=0$।
:::

::: example উদাহরণ ৪
সমাধান করো: $\dfrac{1}{x-3}+\dfrac{1}{x-4}=\dfrac{1}{x-2}+\dfrac{1}{x-5}$

::: sol
হরগুলো শূন্য হতে পারে না, তাই $x\neq2,\,3,\,4,\,5$।
$$\begin{aligned}
& \frac{1}{x-3}+\frac{1}{x-4}=\frac{1}{x-2}+\frac{1}{x-5} \\[8pt]
\text{বা, } & \frac{(x-4)+(x-3)}{(x-3)(x-4)}=\frac{(x-5)+(x-2)}{(x-2)(x-5)} \\[8pt]
\text{বা, } & \frac{2x-7}{x^2-7x+12}=\frac{2x-7}{x^2-7x+10}
\end{aligned}$$

দুই পক্ষের লব একই, $2x-7$। কিন্তু হর দুটি সমান নয়; $x$ এর মান যা-ই হোক, এদের পার্থক্য $12-10=2$। তাই ভগ্নাংশ দুটি সমান হতে হলে লবকে শূন্য হতে হবে।
$$\begin{aligned}
\therefore\ & 2x-7=0 \\
\text{বা, } & 2x=7 \\
\text{বা, } & x=\frac72
\end{aligned}$$

**যাচাই:** $x=\dfrac72$ হলে $x-3=\dfrac12$, $x-4=-\dfrac12$, $x-2=\dfrac32$, $x-5=-\dfrac32$। বামপক্ষ $=2-2=0$, ডানপক্ষ $=\dfrac23-\dfrac23=0$।

**উত্তর:** $x=\dfrac72$
:::
:::

::: warn লব কেটে দিও না
উদাহরণ ৪-এর শেষ দিকে লব কাটার লোভ হতে পারে। কিন্তু $\dfrac{2x-7}{x^2-7x+12}=\dfrac{2x-7}{x^2-7x+10}$ থেকে দুই পাশের $2x-7$ কেটে দিলে থাকে $12=10$, যা অসম্ভব। মনে হবে সমাধান নেই! আসলে $2x-7$ দিয়ে ভাগ করা যায় শুধু $2x-7\neq0$ হলে, অথচ সমাধানটি লুকিয়ে আছে ঠিক $2x-7=0$-তেই।
:::

::: tip জোড়া বাছাইয়ের কৌশল
উদাহরণ ৪-এ $3+4=2+5$, তাই ভগ্নাংশগুলো যোগ করলেই দুই পাশের লব মিলে যায়। যোগ করার আগে হরের ধ্রুবক সংখ্যাগুলোর যোগফল মিলিয়ে নাও; না মিললে পক্ষান্তর করে অন্যভাবে জোড়া বানাও।
:::

### অক্ষর বা অমূলদ সহগ থাকলে

সহগ সংখ্যা না হয়ে $a,\ b$ এর মতো ধ্রুবক অক্ষর বা $\sqrt5+1$ এর মতো অমূলদ সংখ্যা হলেও পথ একই: চলকের পদ এক পাশে এনে চলকের পুরো সহগ দিয়ে ভাগ।

::: example অতিরিক্ত উদাহরণ ৬ — অক্ষর সহগ
সমাধান করো: $ax-a^2=bx-b^2$, যেখানে $a\neq b$

::: sol
$$\begin{aligned}
& ax-a^2=bx-b^2 \\
\text{বা, } & ax-bx=a^2-b^2 && [\text{পক্ষান্তর করে}] \\
\text{বা, } & (a-b)x=(a+b)(a-b) \\
\text{বা, } & x=a+b && [a-b\neq0 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

**উত্তর:** $x=a+b$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৯৭)
$(\sqrt5+1)x+4=4\sqrt5$ হলে, দেখাও যে, $x=6-2\sqrt5$

::: sol
$$\begin{aligned}
& (\sqrt5+1)x+4=4\sqrt5 \\
\text{বা, } & (\sqrt5+1)x=4\sqrt5-4 && [\text{পক্ষান্তর করে}] \\
\text{বা, } & (\sqrt5+1)x=4(\sqrt5-1) \\[2pt]
\text{বা, } & x=\frac{4(\sqrt5-1)}{\sqrt5+1} && [\text{উভয়পক্ষকে } \sqrt5+1 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

হরকে মূলদ করতে লব ও হরকে $(\sqrt5-1)$ দিয়ে গুণ করি।
$$\begin{aligned}
x &= \frac{4(\sqrt5-1)(\sqrt5-1)}{(\sqrt5+1)(\sqrt5-1)} \\[8pt]
&= \frac{4(\sqrt5-1)^2}{(\sqrt5)^2-1^2} \\[8pt]
&= \frac{4(5-2\sqrt5+1)}{5-1} \\[8pt]
&= \frac{4(6-2\sqrt5)}{4} \\[8pt]
&= 6-2\sqrt5
\end{aligned}$$

$\therefore x=6-2\sqrt5$ **(দেখানো হলো)**
:::
:::

::: tip হর মূলদ করার নিয়ম
হরে $\sqrt a+b$ থাকলে লব ও হরকে $\sqrt a-b$ দিয়ে গুণ করো, আর $\sqrt a-b$ থাকলে $\sqrt a+b$ দিয়ে। তখন $(\sqrt a+b)(\sqrt a-b)=a-b^2$, তাই হরে আর বর্গমূল থাকে না।
:::

::: compare কোন সমীকরণে প্রথম পদক্ষেপ কী
| সমীকরণের ধরন | প্রথমে যা করবে | উদাহরণ |
|---|---|---|
| হর ধ্রুবক | ল.সা.গু. দিয়ে গুণ | উদাহরণ ১ |
| দুই পাশে রাশির গুণফল | গুণ করে সরল; বর্গের পদ কেটে যায় | উদাহরণ ২ |
| হরে চলক | শূন্য-হরের মান বাদ, তারপর আড়গুণন | উদাহরণ ৩ |
| দুই পাশে দুটি করে ভগ্নাংশ | যোগ করে লব মেলানো, লব $=0$ | উদাহরণ ৪ |
| অমূলদ সহগ | সহগ দিয়ে ভাগ, হর মূলদ করা | কাজ, পৃষ্ঠা ৯৭ |
:::
