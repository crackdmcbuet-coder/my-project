### সরলীকরণ

::: concept অনেক ভগ্নাংশ থেকে একটি
$\dfrac12+\dfrac14-\dfrac18$ দেখে মান আন্দাজ করা কঠিন, কিন্তু $\dfrac{4+2-1}8=\dfrac58$ দেখলেই বোঝা যায়। যোগ-বিয়োগ চিহ্নে জোড়া কয়েকটি ভগ্নাংশকে এভাবে একটিমাত্র ছোট রূপে আনাই সরল করা।
:::

::: formula সরলীকরণ
প্রক্রিয়া চিহ্ন ($+$, $-$ ইত্যাদি) দিয়ে যুক্ত দুই বা ততোধিক বীজগণিতীয় ভগ্নাংশকে **একটি ভগ্নাংশ বা একটি রাশিতে** পরিণত করাকে ভগ্নাংশের **সরলীকরণ** বলে। পাওয়া ভগ্নাংশটিকে **লঘিষ্ঠ আকারে** লিখতে হয়।
:::

::: example উদাহরণ ১২
সরল করো: $\dfrac a{a+b}+\dfrac b{a-b}$

::: sol
হর $(a+b)$ ও $(a-b)$-এর মধ্যে কোনো সাধারণ উৎপাদক নেই। তাই ল.সা.গু. $=(a+b)(a-b)$। প্রথম ভগ্নাংশের লব ও হরকে $(a-b)$ দিয়ে আর দ্বিতীয়টির লব ও হরকে $(a+b)$ দিয়ে গুণ করি।
$$\begin{aligned}
\frac a{a+b}+\frac b{a-b} &= \frac{a(a-b)}{(a+b)(a-b)}+\frac{b(a+b)}{(a+b)(a-b)} \\[10pt]
&= \frac{a(a-b)+b(a+b)}{(a+b)(a-b)} \\[10pt]
&= \frac{a^2-ab+ab+b^2}{(a+b)(a-b)} \\[10pt]
&= \frac{a^2+b^2}{a^2-b^2}
\end{aligned}$$
$-ab$ ও $+ab$ মিলে $0$ হয়েছে, আর হরে $(a+b)(a-b)=a^2-b^2$ সূত্রটি বসেছে।

**যাচাই:** $a=3$, $b=1$ হলে $\dfrac34+\dfrac12=\dfrac54$ এবং $\dfrac{9+1}{9-1}=\dfrac{10}8=\dfrac54$।

**উত্তর:** $\dfrac{a^2+b^2}{a^2-b^2}$
:::
:::

::: example উদাহরণ ১৩
সরল করো: $\dfrac{x+y}{xy}-\dfrac{y+z}{yz}$

::: sol
$xy$ ও $yz$-এর ল.সা.গু. $=xyz$। প্রথম হরে $z$ নেই, তাই প্রথম ভগ্নাংশের লব ও হরকে $z$ দিয়ে গুণ করি; দ্বিতীয় হরে $x$ নেই, তাই সেখানে $x$ দিয়ে।
$$\begin{aligned}
\frac{x+y}{xy}-\frac{y+z}{yz} &= \frac{z(x+y)}{xyz}-\frac{x(y+z)}{xyz} \\[10pt]
&= \frac{z(x+y)-x(y+z)}{xyz} \\[10pt]
&= \frac{zx+yz-xy-zx}{xyz} \\[10pt]
&= \frac{yz-xy}{xyz} \\[10pt]
&= \frac{y(z-x)}{xyz} \\[10pt]
&= \frac{z-x}{xz}
\end{aligned}$$
- বন্ধনী তোলার সময় $-x(y+z)=-xy-zx$, দুটি পদেরই চিহ্ন বিয়োগ।
- শেষ লাইনে লব ও হরের সাধারণ উৎপাদক $y$ কাটা হয়েছে। এটি না কাটলে উত্তর লঘিষ্ঠ আকারে থাকত না।

**যাচাই:** $x=1$, $y=2$, $z=3$ হলে $\dfrac32-\dfrac56=\dfrac{9-5}6=\dfrac23$ এবং $\dfrac{3-1}{1\times3}=\dfrac23$।

**উত্তর:** $\dfrac{z-x}{xz}$
:::
:::

::: example উদাহরণ ১৪ (তিনটি ভগ্নাংশ)
সরল করো: $\dfrac{x-y}{xy}+\dfrac{y-z}{yz}-\dfrac{z-x}{zx}$

::: sol
::: fig চিত্র: কোন হরে কোন অক্ষরটি নেই, সেটি দিয়েই লব ও হরকে গুণ
<svg viewBox="0 0 420 164" width="400" class="anim">
<rect x="10" y="8" width="120" height="74" rx="8" class="fillA sA"/>
<text x="52" y="32" class="bn small" text-anchor="middle">হর</text>
<text x="72" y="32" class="num b" text-anchor="start"><tspan class="lbl">x</tspan><tspan class="lbl">y</tspan></text>
<text x="64" y="64" class="bn small s1" text-anchor="middle">নেই</text>
<text x="88" y="64" class="num b s1 tA" text-anchor="start"><tspan class="lbl">z</tspan></text>
<line x1="70" y1="84" x2="150" y2="116" class="arrow s4"/>
<rect x="150" y="8" width="120" height="74" rx="8" class="fillB sB"/>
<text x="192" y="32" class="bn small" text-anchor="middle">হর</text>
<text x="212" y="32" class="num b" text-anchor="start"><tspan class="lbl">y</tspan><tspan class="lbl">z</tspan></text>
<text x="204" y="64" class="bn small s2" text-anchor="middle">নেই</text>
<text x="228" y="64" class="num b s2 tB" text-anchor="start"><tspan class="lbl">x</tspan></text>
<line x1="210" y1="84" x2="210" y2="116" class="arrow s4"/>
<rect x="290" y="8" width="120" height="74" rx="8" class="fillD sD"/>
<text x="332" y="32" class="bn small" text-anchor="middle">হর</text>
<text x="352" y="32" class="num b" text-anchor="start"><tspan class="lbl">z</tspan><tspan class="lbl">x</tspan></text>
<text x="344" y="64" class="bn small s3" text-anchor="middle">নেই</text>
<text x="368" y="64" class="num b s3 tD" text-anchor="start"><tspan class="lbl">y</tspan></text>
<line x1="350" y1="84" x2="270" y2="116" class="arrow s4"/>
<rect x="110" y="120" width="200" height="38" rx="8" class="fillC sC s4"/>
<text x="204" y="144" class="bn s4" text-anchor="end">ল.সা.গু.</text>
<text x="214" y="144" class="num b s4" text-anchor="start">= <tspan class="lbl">x</tspan><tspan class="lbl">y</tspan><tspan class="lbl">z</tspan></text>
</svg>
:::

$$\begin{aligned}
&\frac{x-y}{xy}+\frac{y-z}{yz}-\frac{z-x}{zx} \\[10pt]
&= \frac{z(x-y)+x(y-z)-y(z-x)}{xyz} \\[10pt]
&= \frac{zx-yz+xy-zx-yz+xy}{xyz} \\[10pt]
&= \frac{2xy-2yz}{xyz} \\[10pt]
&= \frac{2y(x-z)}{xyz} \\[10pt]
&= \frac{2(x-z)}{xz}
\end{aligned}$$
- তৃতীয় ভগ্নাংশের আগে বিয়োগ, তাই $-y(z-x)=-yz+xy$।
- $zx$ ও $-zx$ মিলে $0$; $xy+xy=2xy$; $-yz-yz=-2yz$।
- শেষে লব ও হরের সাধারণ উৎপাদক $y$ কাটা হয়েছে।

**যাচাই:** $x=3$, $y=2$, $z=1$ হলে তৃতীয় ভগ্নাংশটি $\dfrac{1-3}{1\times3}=\dfrac{-2}3$। তাই
$$\frac16+\frac12-\frac{-2}3=\frac16+\frac36+\frac46=\frac86=\frac43$$
আর $\dfrac{2(3-1)}{3\times1}=\dfrac43$। মিলে গেছে।

**উত্তর:** $\dfrac{2(x-z)}{xz}$
:::
:::

কখনো সরল করার পরে উত্তর আরও অনেক ছোট হয়ে যায়, এমনকি ভগ্নাংশই থাকে না।

::: example বাড়তি উদাহরণ: শেষে কাটাকাটি
সরল করো: (ক) $\dfrac x{x+1}+\dfrac1{x+1}$  (খ) $\dfrac a{a^2-b^2}-\dfrac b{a^2-b^2}$

::: sol
**(ক)** লব ও হর সমান হয়ে যায়, তাই ভাগফল $1$।
$$\frac x{x+1}+\frac1{x+1}=\frac{x+1}{x+1}=1$$

**(খ)** হরকে উৎপাদকে ভেঙে $(a-b)$ কাটি।
$$\begin{aligned}
\frac a{a^2-b^2}-\frac b{a^2-b^2} &= \frac{a-b}{a^2-b^2} \\[10pt]
&= \frac{a-b}{(a+b)(a-b)} \\[10pt]
&= \frac1{a+b}
\end{aligned}$$
**উত্তর:** (ক) $1$  (খ) $\dfrac1{a+b}$
:::
:::

::: cards হর দেখে কৌশল ঠিক করো
- **হর একই**

  $$\dfrac xa+\dfrac ya$$

  সরাসরি লব যোগ বা বিয়োগ।
- **একটি হর অন্যটির গুণিতক**

  $$\dfrac2x+\dfrac5{2x}$$

  বড় হরটিই ল.সা.গু.; শুধু একটি ভগ্নাংশ বদলাও।
- **সাধারণ উৎপাদক নেই**

  $$\dfrac a{a+b}+\dfrac b{a-b}$$

  হর দুটির গুণফলই ল.সা.গু.।
- **হরে একাধিক পদ**

  $$\dfrac1{a+2}-\dfrac1{a^2-4}$$

  আগে হরের উৎপাদক বের করো।
:::
