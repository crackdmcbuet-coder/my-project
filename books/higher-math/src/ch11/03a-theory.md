## ১১.২ ত্রিভুজক্ষেত্রের ক্ষেত্রফল: বাহুর দৈর্ঘ্য ও পরিসীমার সাহায্যে (পদ্ধতি ১)

আগের অংশে স্থানাঙ্ক থেকে দৈর্ঘ্য বের করতে শিখেছ। এবার সেই দৈর্ঘ্য দিয়েই ত্রিভুজক্ষেত্রের ক্ষেত্রফল (Area of triangles) বের করবে।

::: concept তিন কোণের জমি, উচ্চতা জানা নেই
“$\dfrac12\times$ ভূমি $\times$ উচ্চতা” সূত্রে উচ্চতা লাগে। কিন্তু একটি তিনকোনা জমিতে ফিতা ধরে তিনটি **ধার** মাপা সহজ, উচ্চতা মাপা কঠিন, কারণ আগে ঠিক লম্ব দিকটি খুঁজে নিতে হয়।

তিন বাহুর দৈর্ঘ্য ঠিক হয়ে গেলে ত্রিভুজটিও একেবারে নির্দিষ্ট হয়ে যায়। তিনটি কাঠি দিয়ে বানানো ত্রিভুজ চেপে বাঁকানো যায় না। তাই শুধু তিন বাহু থেকেই ক্ষেত্রফল পাওয়া সম্ভব।
:::

**ত্রিভুজ কখন হয়?** তিনটি ভিন্ন বিন্দু **একই সরলরেখায় না থাকলে** (অসমরেখ হলে) তাদের যোগ করে একটি ত্রিভুজক্ষেত্র পাওয়া যায়। বাহু ও কোণ অনুযায়ী ত্রিভুজ নানা রকম হতে পারে, কিন্তু এই অংশের একটি সূত্রই সবগুলোর জন্য যথেষ্ট। চতুর্ভুজকে একটি কর্ণ দিয়ে দুই ত্রিভুজে ভাগ করলে সেখানেও একই সূত্র চলে।

::: compare ক্ষেত্রফল বের করার দুই পদ্ধতি
| বৈশিষ্ট্য | পদ্ধতি ১ (এই অংশ) | পদ্ধতি ২ (১১.৩) |
|---|---|---|
| কী জানা চাই | বাহুর দৈর্ঘ্য | শীর্ষবিন্দুর স্থানাঙ্ক |
| স্থানাঙ্ক দেওয়া থাকলে | আগে দূরত্ব সূত্রে বাহু বের করতে হয় | সরাসরি সূত্রে বসানো যায় |
| জমি মাপায় | কার্যকর: ধারগুলো ফিতা দিয়ে মাপা যায় | কোণার স্থানাঙ্ক সাধারণত জানা থাকে না |
| চতুর্ভুজে | একটি কর্ণও লাগে | কর্ণ লাগে না |
:::

### বাহুর নাম ও অর্ধপরিসীমা

::: formula বাহুর দৈর্ঘ্য ও পরিসীমা
$A(x_1,y_1)$, $B(x_2,y_2)$ ও $C(x_3,y_3)$ কোনো ত্রিভুজের শীর্ষবিন্দু হলে দূরত্ব সূত্র থেকে
$$\begin{aligned}
c&=AB=\sqrt{(x_1-x_2)^2+(y_1-y_2)^2}\text{ একক} \\
a&=BC=\sqrt{(x_2-x_3)^2+(y_2-y_3)^2}\text{ একক} \\
b&=AC=\sqrt{(x_1-x_3)^2+(y_1-y_3)^2}\text{ একক}
\end{aligned}$$
পরিসীমা (তিন বাহুর সমষ্টি) কে $2s$ ধরা হয়:
$$2s=a+b+c \qquad\Rightarrow\qquad s=\frac12(a+b+c)\text{ একক}$$
এখানে $s$ হলো **পরিসীমার অর্ধেক**, অর্থাৎ অর্ধপরিসীমা।
:::

::: fig চিত্র: $\triangle ABC$ এর বাহুর নামকরণ
<svg viewBox="0 0 376 312" width="360" class="anim">
<line x1="18" y1="242" x2="358" y2="242" class="axis arrow2"/>
<line x1="62" y1="286" x2="62" y2="18" class="axis arrow2"/>
<text x="368" y="247" class="lbl" text-anchor="middle">X</text>
<text x="8" y="247" class="lbl" text-anchor="middle">X′</text>
<text x="62" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="62" y="301" class="lbl" text-anchor="middle">Y′</text>
<text x="56" y="259" class="lbl" text-anchor="end">O</text>
<polygon points="206,62 116,206 278,206" class="fillA nostroke s4"/>
<line x1="206" y1="62" x2="116" y2="206" pathLength="1" class="draw s2 thick sA"/>
<line x1="116" y1="206" x2="278" y2="206" pathLength="1" class="draw s3 thick sB"/>
<line x1="206" y1="62" x2="278" y2="206" pathLength="1" class="draw s4 thick sC"/>
<circle cx="206" cy="62" r="3.2" class="dot s1"/>
<text x="206" y="51" class="lbl s1" text-anchor="middle">A(x₁, y₁)</text>
<circle cx="116" cy="206" r="3.2" class="dot s1"/>
<text x="120" y="226" class="lbl s1" text-anchor="middle">B(x₂, y₂)</text>
<circle cx="278" cy="206" r="3.2" class="dot s1"/>
<text x="282" y="226" class="lbl s1" text-anchor="middle">C(x₃, y₃)</text>
<text x="153" y="134" class="lbl b tA s2" text-anchor="end">c</text>
<text x="197" y="198" class="lbl b tB s3" text-anchor="middle">a</text>
<text x="251" y="134" class="lbl b tC s4" text-anchor="start">b</text>
</svg>
:::

::: tip নাম মনে রাখার উপায়
শীর্ষের নাম বড় হাতের অক্ষরে, আর তার **বিপরীত** বাহুর নাম ছোট হাতের একই অক্ষরে। $A$ এর বিপরীতে $a=BC$, $B$ এর বিপরীতে $b=CA$, $C$ এর বিপরীতে $c=AB$।
:::

### ক্ষেত্রফলের সূত্র

::: formula ত্রিভুজক্ষেত্রের ক্ষেত্রফল
$\triangle ABC$ এর বাহু $AB=c$, $BC=a$, $CA=b$ এবং পরিসীমা $2s$ হলে
$$\triangle ABC\text{ এর ক্ষেত্রফল}=\sqrt{s(s-a)(s-b)(s-c)}\text{ বর্গ একক}$$
**লক্ষণীয়:** বিশেষ বিশেষ ত্রিভুজের জন্য আলাদা সূত্রও আছে, কিন্তু এই একটি সূত্র **সব ত্রিভুজে** খাটে।
:::

::: concept একটি ছোট হিসাবে মিলিয়ে দেখা
বাহু $3$, $4$, $5$ হলে ত্রিভুজটি সমকোণী, তাই ক্ষেত্রফল $\dfrac12\times3\times4=6$।

নতুন সূত্রে $s=\dfrac{3+4+5}{2}=6$, আর ক্ষেত্রফল $=\sqrt{6\times3\times2\times1}=\sqrt{36}=6$। দুই পথে একই উত্তর।
:::

**সূত্রটি কেন সত্য?** পাঠ্যবই প্রমাণের জন্য নবম-দশম শ্রেণির গণিত বইয়ের পরিমিতি অধ্যায় দেখতে বলেছে। মূল ধারণাটি এখানে সংক্ষেপে দেওয়া হলো।

::: fig চিত্র: উচ্চতা $h$ এঁকে সূত্রের প্রমাণ
<svg viewBox="0 30 330 220" width="330" class="anim">
<polygon points="48,206 272,206 128,60" class="fillA nostroke s4"/>
<polygon points="48,206 272,206 128,60" pathLength="1" class="draw s1"/>
<line x1="128" y1="60" x2="128" y2="206" class="dash aux s2"/>
<path d="M128 194h12v12" class="thin s2"/>
<text x="128" y="50" class="lbl" text-anchor="middle">A</text>
<text x="36" y="214" class="lbl" text-anchor="middle">B</text>
<text x="284" y="214" class="lbl" text-anchor="middle">C</text>
<text x="128" y="224" class="lbl s2" text-anchor="middle">D</text>
<text x="78" y="130" class="lbl" text-anchor="end">c</text>
<text x="210" y="130" class="lbl" text-anchor="start">b</text>
<text x="136" y="146" class="lbl tA s2" text-anchor="start">h</text>
<text x="88" y="200" class="lbl tB s3" text-anchor="middle">x</text>
<text x="200" y="200" class="lbl tB s3" text-anchor="middle">a − x</text>
<text x="160" y="243" class="lbl" text-anchor="middle">BC = a</text>
</svg>
:::

**অঙ্কন:** সবচেয়ে বড় বাহুটিকে $BC=a$ ধরি, যাতে $A$ থেকে আঁকা লম্ব $AD$ ত্রিভুজের ভেতরে পড়ে। $AD=h$ ও $BD=x$ হলে $DC=a-x$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $c^2=x^2+h^2$ এবং $b^2=(a-x)^2+h^2$ | $\triangle ABD$ ও $\triangle ACD$ এ পিথাগোরাসের উপপাদ্য |
| ২. $c^2-b^2=2ax-a^2$, তাই $2ax=a^2+c^2-b^2$ | প্রথমটি থেকে দ্বিতীয়টি বিয়োগ |
| ৩. $4a^2h^2=4a^2c^2-(2ax)^2=(2ac)^2-(a^2+c^2-b^2)^2$ | $h^2=c^2-x^2$ কে $4a^2$ দিয়ে গুণ |
| ৪. $4a^2h^2=\{(a+c)^2-b^2\}\{b^2-(a-c)^2\}$ | $p^2-q^2=(p+q)(p-q)$ |
| ৫. ডানপক্ষ $=(a+b+c)(a+c-b)(a+b-c)(b+c-a)$ | আবার $p^2-q^2$ এর সূত্র |
| ৬. $4a^2h^2=2s\cdot2(s-b)\cdot2(s-c)\cdot2(s-a)$ | $a+b+c=2s$, তাই $a+c-b=2s-2b$ ইত্যাদি |
| ৭. $\left(\dfrac12ah\right)^2=s(s-a)(s-b)(s-c)$ | দুই পক্ষকে $16$ দিয়ে ভাগ |
| ৮. ক্ষেত্রফল $=\dfrac12ah=\sqrt{s(s-a)(s-b)(s-c)}$ | ক্ষেত্রফল ধনাত্মক **(প্রমাণিত)** |

::: steps স্থানাঙ্ক থেকে ক্ষেত্রফল (পদ্ধতি ১)
1. **বিন্দু বসাও:** মোটামুটি একটি ছবি আঁকো। ত্রিভুজের ধরনও আন্দাজ করা যাবে।
2. **তিন বাহু:** দূরত্ব সূত্রে $a$, $b$, $c$ বের করো।
3. **অর্ধপরিসীমা:** $s=\dfrac12(a+b+c)$।
4. **বিয়োগ:** $s-a$, $s-b$, $s-c$ আলাদা করে লেখো। তিনটিই ধনাত্মক হবে।
5. **সূত্রে বসাও:** গুণ করে বর্গমূল নাও, শেষে “বর্গ একক” লেখো।
:::

::: tip দুটি দ্রুত যাচাই
- $(s-a)+(s-b)+(s-c)=3s-2s=s$। বিয়োগফল তিনটি যোগ করে $s$ না পেলে কোথাও ভুল আছে।
- $s-a$, $s-b$, $s-c$ এর কোনোটি শূন্য হলে ক্ষেত্রফল $0$, অর্থাৎ বিন্দু তিনটি সমরেখ। যেমন দৈর্ঘ্য $3\sqrt2$, $3\sqrt2$, $6\sqrt2$ হলে $s=6\sqrt2$ এবং $s-6\sqrt2=0$।
:::

::: warn যে ভুলগুলো বেশি হয়
- $s$ এর জায়গায় পুরো পরিসীমা $a+b+c$ বসানো। $s$ হলো তার **অর্ধেক**।
- শুধু $(s-a)(s-b)(s-c)$ গুণ করা, সামনের $s$ ভুলে যাওয়া।
- ক্ষেত্রফলের পাশে “একক” লেখা। দৈর্ঘ্যে “একক”, ক্ষেত্রফলে “**বর্গ একক**”।
:::

### ত্রিভুজের উদাহরণ

::: example উদাহরণ ৬
$A(2,5)$, $B(-1,1)$ ও $C(2,1)$ একটি ত্রিভুজের শীর্ষবিন্দু। একটি মোটামুটি চিত্র এঁকে পরিসীমা ও বাহুর দৈর্ঘ্যের সাহায্যে ক্ষেত্রফল নির্ণয় করো। চিত্র দেখে ত্রিভুজটি কোন ধরনের আন্দাজ করো এবং যুক্তি দাও।

::: sol
::: fig চিত্র: $\triangle ABC$ (উভয় অক্ষে $1$ ঘর $=1$ একক)
<svg viewBox="0 0 392 332" width="380" class="anim">
<path d="M26 26V298M60 26V298M94 26V298M128 26V298M162 26V298M196 26V298M230 26V298M264 26V298M298 26V298M332 26V298M366 26V298M26 298H366M26 264H366M26 230H366M26 196H366M26 162H366M26 128H366M26 94H366M26 60H366M26 26H366" class="grid"/>
<line x1="18" y1="230" x2="374" y2="230" class="axis arrow2"/>
<line x1="162" y1="306" x2="162" y2="18" class="axis arrow2"/>
<text x="384" y="235" class="lbl" text-anchor="middle">X</text>
<text x="8" y="235" class="lbl" text-anchor="middle">X′</text>
<text x="162" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="162" y="321" class="lbl" text-anchor="middle">Y′</text>
<text x="60" y="243" class="num small" text-anchor="middle">−3</text>
<text x="94" y="243" class="num small" text-anchor="middle">−2</text>
<text x="298" y="243" class="num small" text-anchor="middle">4</text>
<text x="332" y="243" class="num small" text-anchor="middle">5</text>
<text x="157" y="98" class="num small" text-anchor="end">4</text>
<text x="157" y="64" class="num small" text-anchor="end">5</text>
<text x="157" y="244" class="lbl" text-anchor="end">O</text>
<polygon points="230,60 128,196 230,196" class="fillA nostroke s4"/>
<line x1="230" y1="60" x2="128" y2="196" pathLength="1" class="draw s2 thick sA"/>
<line x1="128" y1="196" x2="230" y2="196" pathLength="1" class="draw s3 thick sB"/>
<line x1="230" y1="60" x2="230" y2="196" pathLength="1" class="draw s4 thick sC"/>
<path d="M230 185L219 185L219 196" class="thin s5"/>
<circle cx="230" cy="60" r="3.2" class="dot s1"/>
<text x="239" y="64" class="num b s1" text-anchor="start">A(2, 5)</text>
<circle cx="128" cy="196" r="3.2" class="dot s1"/>
<text x="122" y="187" class="num b s1" text-anchor="end">B(−1, 1)</text>
<circle cx="230" cy="196" r="3.2" class="dot s1"/>
<text x="239" y="200" class="num b s1" text-anchor="start">C(2, 1)</text>
<text x="156" y="128" class="num b tA s2" text-anchor="end">c = 5</text>
<text x="193" y="188" class="num b tB s3" text-anchor="middle">a = 3</text>
<text x="238" y="133" class="num b tC s4" text-anchor="start">b = 4</text>
</svg>
:::

**বাহুর দৈর্ঘ্য:**
$$\begin{aligned}
c&=AB=\sqrt{(-1-2)^2+(1-5)^2}=\sqrt{9+16}=5\text{ একক} \\
a&=BC=\sqrt{\{2-(-1)\}^2+(1-1)^2}=\sqrt{9+0}=3\text{ একক} \\
b&=AC=\sqrt{(2-2)^2+(1-5)^2}=\sqrt{0+16}=4\text{ একক}
\end{aligned}$$

**অর্ধপরিসীমা:** $s=\dfrac12(a+b+c)=\dfrac12(3+4+5)=6$ একক

**ক্ষেত্রফল:**
$$\begin{aligned}
\sqrt{s(s-a)(s-b)(s-c)}&=\sqrt{6(6-3)(6-4)(6-5)} \\
&=\sqrt{6\times3\times2\times1} \\
&=\sqrt{36}=6\text{ বর্গ একক}
\end{aligned}$$

**ত্রিভুজের ধরন:** চিত্রে $C$ তে সমকোণ মনে হচ্ছে। যাচাই করি:
$$BC^2+CA^2=3^2+4^2=9+16=25=5^2=AB^2$$
পিথাগোরাসের উপপাদ্যের বিপরীত উপপাদ্য অনুযায়ী ত্রিভুজটি সমকোণী, যার অতিভুজ $AB$ এবং $\angle ACB$ সমকোণ।

**উত্তর:** ক্ষেত্রফল $6$ বর্গ একক; ত্রিভুজটি **সমকোণী**।
:::
:::

::: example উদাহরণ ৭
$A(2,-4)$, $B(-4,4)$ ও $C(3,3)$ একটি ত্রিভুজের তিনটি শীর্ষ। ত্রিভুজটি এঁকে বাহুর দৈর্ঘ্যের মাধ্যমে ক্ষেত্রফল নির্ণয় করো। ত্রিভুজটির একটি নাম দাও এবং তার পক্ষে যুক্তি দেখাও।

::: sol
::: fig চিত্র: $\triangle ABC$ (উভয় অক্ষে $1$ ঘর $=1$ একক)
<svg viewBox="0 0 388 396" width="380" class="anim">
<path d="M26 26V362M54 26V362M82 26V362M110 26V362M138 26V362M166 26V362M194 26V362M222 26V362M250 26V362M278 26V362M306 26V362M334 26V362M362 26V362M26 362H362M26 334H362M26 306H362M26 278H362M26 250H362M26 222H362M26 194H362M26 166H362M26 138H362M26 110H362M26 82H362M26 54H362M26 26H362" class="grid"/>
<line x1="18" y1="194" x2="370" y2="194" class="axis arrow2"/>
<line x1="194" y1="370" x2="194" y2="18" class="axis arrow2"/>
<text x="380" y="199" class="lbl" text-anchor="middle">X</text>
<text x="8" y="199" class="lbl" text-anchor="middle">X′</text>
<text x="194" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="194" y="385" class="lbl" text-anchor="middle">Y′</text>
<text x="54" y="207" class="num small" text-anchor="middle">−5</text>
<text x="138" y="207" class="num small" text-anchor="middle">−2</text>
<text x="334" y="207" class="num small" text-anchor="middle">5</text>
<text x="189" y="338" class="num small" text-anchor="end">−5</text>
<text x="189" y="254" class="num small" text-anchor="end">−2</text>
<text x="189" y="58" class="num small" text-anchor="end">5</text>
<text x="199" y="208" class="lbl" text-anchor="start">O</text>
<polygon points="250,306 82,82 278,110" class="fillA nostroke s4"/>
<line x1="250" y1="306" x2="82" y2="82" pathLength="1" class="draw s2 thick sA"/>
<line x1="82" y1="82" x2="278" y2="110" pathLength="1" class="draw s3 thick sB"/>
<line x1="250" y1="306" x2="278" y2="110" pathLength="1" class="draw s4 thick sC"/>
<path d="M276.4 120.9L265.6 119.3L267.1 108.4" class="thin s5"/>
<circle cx="250" cy="306" r="3.2" class="dot s1"/>
<text x="250" y="325" class="num b s1" text-anchor="middle">A(2, −4)</text>
<circle cx="82" cy="82" r="3.2" class="dot s1"/>
<text x="82" y="71" class="num b s1" text-anchor="middle">B(−4, 4)</text>
<circle cx="278" cy="110" r="3.2" class="dot s1"/>
<text x="296" y="99" class="num b s1" text-anchor="middle">C(3, 3)</text>
<text x="142" y="184" class="num b tA s2" text-anchor="end">c = 10</text>
<text x="230" y="90" class="num b tB s3" text-anchor="middle">a = 5√2</text>
<text x="273" y="226" class="num b tC s4" text-anchor="start">b = 5√2</text>
</svg>
:::

**বাহুর দৈর্ঘ্য:**
$$\begin{aligned}
c&=AB=\sqrt{(-4-2)^2+\{4-(-4)\}^2}=\sqrt{36+64}=10\text{ একক} \\
a&=BC=\sqrt{\{3-(-4)\}^2+(3-4)^2}=\sqrt{49+1}=5\sqrt2\text{ একক} \\
b&=CA=\sqrt{(2-3)^2+(-4-3)^2}=\sqrt{1+49}=5\sqrt2\text{ একক}
\end{aligned}$$

**অর্ধপরিসীমা:** $s=\dfrac12(5\sqrt2+5\sqrt2+10)=5\sqrt2+5$ একক

**বিয়োগফল:** $s-a=5$, $s-b=5$, $s-c=5\sqrt2+5-10=5\sqrt2-5$

**ক্ষেত্রফল:**
$$\begin{aligned}
\sqrt{s(s-a)(s-b)(s-c)}&=\sqrt{(5\sqrt2+5)\cdot5\cdot5\cdot(5\sqrt2-5)} \\
&=5\sqrt{(5\sqrt2+5)(5\sqrt2-5)} \\
&=5\sqrt{(5\sqrt2)^2-5^2} \\
&=5\sqrt{50-25}=5\times5=25\text{ বর্গ একক}
\end{aligned}$$

**ত্রিভুজের ধরন:**

- $BC=CA=5\sqrt2$, অর্থাৎ দুই বাহু সমান। তাই ত্রিভুজটি সমদ্বিবাহু।
- $BC^2+CA^2=50+50=100=10^2=AB^2$। তাই ত্রিভুজটি সমকোণী এবং $\angle ACB$ সমকোণ।

**যাচাই:** $\dfrac12\times BC\times CA=\dfrac12\times5\sqrt2\times5\sqrt2=25$ বর্গ একক।

**উত্তর:** ক্ষেত্রফল $25$ বর্গ একক; এটি একটি **সমকোণী সমদ্বিবাহু** ত্রিভুজ।
:::
:::

::: tip মূল থাকলে জোড়া বানাও
$s$ এ বর্গমূল থাকলে চারটি উৎপাদকের মধ্যে $(p+q)$ ও $(p-q)$ আকারের জোড়া খোঁজো। তখন $(p+q)(p-q)=p^2-q^2$ বসালেই মূল উঠে যায়, দশমিকে যেতে হয় না। উদাহরণ ৭ এ একটি জোড়া ছিল, উদাহরণ ৮ এ দুটি আছে।
:::

::: example উদাহরণ ৮
একটি ত্রিভুজের শীর্ষ তিনটি যথাক্রমে $A(-2,0)$, $B(5,0)$ ও $C(1,4)$। প্রতিটি বাহুর দৈর্ঘ্য এবং ত্রিভুজটির ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: $\triangle ABC$ (উভয় অক্ষে $1$ ঘর $=1$ একক)
<svg viewBox="0 0 426 332" width="400" class="anim">
<path d="M26 26V298M60 26V298M94 26V298M128 26V298M162 26V298M196 26V298M230 26V298M264 26V298M298 26V298M332 26V298M366 26V298M400 26V298M26 298H400M26 264H400M26 230H400M26 196H400M26 162H400M26 128H400M26 94H400M26 60H400M26 26H400" class="grid"/>
<line x1="18" y1="230" x2="408" y2="230" class="axis arrow2"/>
<line x1="162" y1="306" x2="162" y2="18" class="axis arrow2"/>
<text x="418" y="235" class="lbl" text-anchor="middle">X</text>
<text x="8" y="235" class="lbl" text-anchor="middle">X′</text>
<text x="162" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="162" y="321" class="lbl" text-anchor="middle">Y′</text>
<text x="230" y="243" class="num small" text-anchor="middle">2</text>
<text x="264" y="243" class="num small" text-anchor="middle">3</text>
<text x="157" y="166" class="num small" text-anchor="end">2</text>
<text x="157" y="132" class="num small" text-anchor="end">3</text>
<text x="157" y="244" class="lbl" text-anchor="end">O</text>
<polygon points="94,230 332,230 196,94" class="fillA nostroke s4"/>
<line x1="94" y1="230" x2="332" y2="230" pathLength="1" class="draw s2 thick sA"/>
<line x1="332" y1="230" x2="196" y2="94" pathLength="1" class="draw s3 thick sB"/>
<line x1="94" y1="230" x2="196" y2="94" pathLength="1" class="draw s4 thick sC"/>
<circle cx="94" cy="230" r="3.2" class="dot s1"/>
<text x="94" y="250" class="num b s1" text-anchor="middle">A(−2, 0)</text>
<circle cx="332" cy="230" r="3.2" class="dot s1"/>
<text x="332" y="250" class="num b s1" text-anchor="middle">B(5, 0)</text>
<circle cx="196" cy="94" r="3.2" class="dot s1"/>
<text x="200" y="83" class="num b s1" text-anchor="middle">C(1, 4)</text>
<text x="230" y="221" class="num b tA s2" text-anchor="middle">c = 7</text>
<text x="272" y="156" class="num b tB s3" text-anchor="start">a = 4√2</text>
<text x="136" y="159" class="num b tC s4" text-anchor="end">b = 5</text>
</svg>
:::

**বাহুর দৈর্ঘ্য:**
$$\begin{aligned}
c&=AB=\sqrt{\{5-(-2)\}^2+(0-0)^2}=\sqrt{49}=7\text{ একক} \\
a&=BC=\sqrt{(1-5)^2+(4-0)^2}=\sqrt{16+16}=4\sqrt2\text{ একক} \\
b&=CA=\sqrt{(-2-1)^2+(0-4)^2}=\sqrt{9+16}=5\text{ একক}
\end{aligned}$$

**অর্ধপরিসীমা:** $s=\dfrac12(4\sqrt2+5+7)=\dfrac12(12+4\sqrt2)=6+2\sqrt2$ একক

**বিয়োগফল:**
$$\begin{aligned}
s-a&=6+2\sqrt2-4\sqrt2=6-2\sqrt2 \\
s-b&=6+2\sqrt2-5=2\sqrt2+1 \\
s-c&=6+2\sqrt2-7=2\sqrt2-1
\end{aligned}$$

**ক্ষেত্রফল:**
$$\begin{aligned}
&\sqrt{s(s-a)(s-b)(s-c)} \\
&=\sqrt{(6+2\sqrt2)(6-2\sqrt2)(2\sqrt2+1)(2\sqrt2-1)} \\
&=\sqrt{\{6^2-(2\sqrt2)^2\}\{(2\sqrt2)^2-1^2\}} \\
&=\sqrt{(36-8)(8-1)} \\
&=\sqrt{28\times7}=\sqrt{196}=14\text{ বর্গ একক}
\end{aligned}$$

কোনো দুই বাহু সমান নয়, তাই ত্রিভুজটি বিষমবাহু।

**যাচাই:** ভূমি $AB=7$ আছে $x$ অক্ষের উপর, আর $C$ এর কোটি $4$ হলো উচ্চতা। $\dfrac12\times7\times4=14$।

**উত্তর:** $AB=7$, $BC=4\sqrt2$, $CA=5$ একক; ক্ষেত্রফল $14$ বর্গ একক।
:::
:::

::: cards লক্ষণীয়: তিন রকম ত্রিভুজ, সূত্র একটিই
- **উদাহরণ ৬: সমকোণী**
  বাহু $3,\ 4,\ 5$ একক; ক্ষেত্রফল $6$ বর্গ একক।
- **উদাহরণ ৭: সমকোণী ও সমদ্বিবাহু**
  বাহু $5\sqrt2,\ 5\sqrt2,\ 10$ একক; ক্ষেত্রফল $25$ বর্গ একক।
- **উদাহরণ ৮: বিষমবাহু**
  বাহু $4\sqrt2,\ 5,\ 7$ একক; ক্ষেত্রফল $14$ বর্গ একক।
:::

অন্য যেকোনো ত্রিভুজেও ঠিক একইভাবে এগোবে।
