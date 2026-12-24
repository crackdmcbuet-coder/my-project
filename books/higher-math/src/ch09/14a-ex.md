::: q ৬
ডোমেন এবং রেঞ্জ উল্লেখসহ লেখচিত্র অঙ্কন করো।

(ক) $f(x)=|x|$, যখন $-5\le x\le 5$

(খ) $f(x)=x+|x|$, যখন $-2\le x\le 2$

(গ) $f(x)=\begin{cases}\dfrac{|x|}{x}, & \text{যখন } x\neq 0\\[2mm] 0, & \text{যখন } x=0\end{cases}$
:::
::: sol
তিনটিতেই পরমমানের সংজ্ঞা লাগবে:
$$|x|=\begin{cases}x, & \text{যখন } x\ge 0\\ -x, & \text{যখন } x<0\end{cases}$$

::: steps পরমমানযুক্ত ফাংশনের লেখচিত্র আঁকার ধাপ
1. **ভেঙে লেখো:** $x\ge0$ ও $x<0$ ধরে $|x|$ চিহ্ন তুলে দাও।
2. **বিন্দু নাও:** প্রতি অংশের জন্য কয়েকটি $(x,\,y)$ এর ছক করো।
3. **আঁকো:** প্রতি অংশ তার নিজের ব্যবধিতেই আঁকো।
4. **পড়ো:** লেখচিত্র $x$-অক্ষ বরাবর যতটুকু ছড়ানো তা ডোমেন, $y$-অক্ষ বরাবর যতটুকু ছড়ানো তা রেঞ্জ।
:::

**(ক)** ধরি, $y=f(x)=|x|$। প্রদত্ত ব্যবধিতে
$$y=\begin{cases}x, & \text{যখন } 0\le x\le 5\\ -x, & \text{যখন } -5\le x<0\end{cases}$$

| $x$ | $-5$ | $-3$ | $-1$ | $0$ | $1$ | $3$ | $5$ |
|---|---|---|---|---|---|---|---|
| $y=\lvert x\rvert$ | $5$ | $3$ | $1$ | $0$ | $1$ | $3$ | $5$ |

ছক কাগজে $1$ ঘর $=1$ একক ধরে বিন্দুগুলো বসিয়ে যোগ করি। মূলবিন্দুতে মিলিত দুটি রেখাংশ পাওয়া যায়।

::: fig চিত্র: $f(x)=|x|$, $-5\le x\le5$
<svg viewBox="0 0 392 252" width="400" class="anim">
<path d="M28 28V224M56 28V224M84 28V224M112 28V224M140 28V224M168 28V224M196 28V224M224 28V224M252 28V224M280 28V224M308 28V224M336 28V224M364 28V224M28 224H364M28 196H364M28 168H364M28 140H364M28 112H364M28 84H364M28 56H364M28 28H364" class="grid"/>
<line x1="19" y1="196" x2="373" y2="196" class="axis arrow2"/>
<line x1="196" y1="233" x2="196" y2="19" class="axis arrow2"/>
<text x="383" y="201" class="lbl small" text-anchor="middle">X</text>
<text x="9" y="201" class="lbl small" text-anchor="middle">X′</text>
<text x="210" y="15" class="lbl small" text-anchor="middle">Y</text>
<text x="210" y="245" class="lbl small" text-anchor="middle">Y′</text>
<text x="188" y="211" class="lbl small" text-anchor="middle">O</text>
<text x="28" y="211" class="num small" text-anchor="middle">−6</text>
<text x="56" y="211" class="num small" text-anchor="middle">−5</text>
<text x="84" y="211" class="num small" text-anchor="middle">−4</text>
<text x="112" y="211" class="num small" text-anchor="middle">−3</text>
<text x="140" y="211" class="num small" text-anchor="middle">−2</text>
<text x="168" y="211" class="num small" text-anchor="middle">−1</text>
<text x="224" y="211" class="num small" text-anchor="middle">1</text>
<text x="252" y="211" class="num small" text-anchor="middle">2</text>
<text x="280" y="211" class="num small" text-anchor="middle">3</text>
<text x="308" y="211" class="num small" text-anchor="middle">4</text>
<text x="336" y="211" class="num small" text-anchor="middle">5</text>
<text x="364" y="211" class="num small" text-anchor="middle">6</text>
<text x="190" y="228" class="num small" text-anchor="end">−1</text>
<text x="190" y="172" class="num small" text-anchor="end">1</text>
<text x="190" y="144" class="num small" text-anchor="end">2</text>
<text x="190" y="116" class="num small" text-anchor="end">3</text>
<text x="190" y="88" class="num small" text-anchor="end">4</text>
<text x="190" y="60" class="num small" text-anchor="end">5</text>
<text x="190" y="32" class="num small" text-anchor="end">6</text>
<circle cx="56" cy="56" r="3" class="dot s1"/>
<circle cx="84" cy="84" r="3" class="dot s1"/>
<circle cx="112" cy="112" r="3" class="dot s1"/>
<circle cx="140" cy="140" r="3" class="dot s1"/>
<circle cx="168" cy="168" r="3" class="dot s1"/>
<circle cx="196" cy="196" r="3" class="dot s1"/>
<circle cx="224" cy="168" r="3" class="dot s1"/>
<circle cx="252" cy="140" r="3" class="dot s1"/>
<circle cx="280" cy="112" r="3" class="dot s1"/>
<circle cx="308" cy="84" r="3" class="dot s1"/>
<circle cx="336" cy="56" r="3" class="dot s1"/>
<path d="M196 196 L56 56" pathLength="1" class="draw thick sA s2"/>
<path d="M196 196 L336 56" pathLength="1" class="draw thick sB s3"/>
<text x="103" y="116" class="num tA b s2" text-anchor="end">y = −x</text>
<text x="290" y="117" class="num tB b s3" text-anchor="start">y = x</text>
<text x="56" y="47" class="num small s2" text-anchor="middle">(−5, 5)</text>
<text x="336" y="47" class="num small s3" text-anchor="middle">(5, 5)</text>
</svg>
:::

**ডোমেন:** শর্তেই দেওয়া আছে $-5\le x\le5$, তাই $D_f=[-5,\,5]$।

**রেঞ্জ:** $x=0$ তে $y$ এর ক্ষুদ্রতম মান $0$, আর $x=\pm5$ এ বৃহত্তম মান $5$। মাঝের সব মানও পাওয়া যায়, তাই $R_f=[0,\,5]$।

**উত্তর:** ডোমেন $[-5,\,5]$, রেঞ্জ $[0,\,5]$

**(খ)** ধরি, $y=f(x)=x+|x|$।

- $0\le x\le2$ হলে $|x|=x$, তাই $y=x+x=2x$
- $-2\le x<0$ হলে $|x|=-x$, তাই $y=x-x=0$

$$\therefore\ y=\begin{cases}2x, & \text{যখন } 0\le x\le 2\\ 0, & \text{যখন } -2\le x<0\end{cases}$$

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $1.5$ | $2$ |
|---|---|---|---|---|---|---|
| $y=x+\lvert x\rvert$ | $0$ | $0$ | $0$ | $2$ | $3$ | $4$ |

বাম অংশটি $x$-অক্ষের সাথে মিলে যায় (কারণ সেখানে $y=0$), ডান অংশটি $y=2x$ রেখার একটি অংশ।

::: fig চিত্র: $f(x)=x+|x|$, $-2\le x\le2$
<svg viewBox="0 0 296 296" width="360" class="anim">
<path d="M28 28V268M68 28V268M108 28V268M148 28V268M188 28V268M228 28V268M268 28V268M28 268H268M28 228H268M28 188H268M28 148H268M28 108H268M28 68H268M28 28H268" class="grid"/>
<line x1="19" y1="228" x2="277" y2="228" class="axis arrow2"/>
<line x1="148" y1="277" x2="148" y2="19" class="axis arrow2"/>
<text x="287" y="233" class="lbl small" text-anchor="middle">X</text>
<text x="9" y="233" class="lbl small" text-anchor="middle">X′</text>
<text x="162" y="15" class="lbl small" text-anchor="middle">Y</text>
<text x="162" y="289" class="lbl small" text-anchor="middle">Y′</text>
<text x="140" y="243" class="lbl small" text-anchor="middle">O</text>
<text x="28" y="243" class="num small" text-anchor="middle">−3</text>
<text x="68" y="243" class="num small" text-anchor="middle">−2</text>
<text x="108" y="243" class="num small" text-anchor="middle">−1</text>
<text x="188" y="243" class="num small" text-anchor="middle">1</text>
<text x="228" y="243" class="num small" text-anchor="middle">2</text>
<text x="268" y="243" class="num small" text-anchor="middle">3</text>
<text x="142" y="272" class="num small" text-anchor="end">−1</text>
<text x="142" y="192" class="num small" text-anchor="end">1</text>
<text x="142" y="152" class="num small" text-anchor="end">2</text>
<text x="142" y="112" class="num small" text-anchor="end">3</text>
<text x="142" y="72" class="num small" text-anchor="end">4</text>
<text x="142" y="32" class="num small" text-anchor="end">5</text>
<path d="M68 228 L148 228" pathLength="1" class="draw thick sA s2"/>
<path d="M148 228 L228 68" pathLength="1" class="draw thick sB s3"/>
<circle cx="68" cy="228" r="3" class="dot s1"/>
<circle cx="108" cy="228" r="3" class="dot s1"/>
<circle cx="148" cy="228" r="3" class="dot s1"/>
<circle cx="188" cy="148" r="3" class="dot s1"/>
<circle cx="208" cy="108" r="3" class="dot s1"/>
<circle cx="228" cy="68" r="3" class="dot s1"/>
<text x="106" y="218" class="num tA b s2" text-anchor="middle">y = 0</text>
<text x="218" y="120" class="num tB b s3" text-anchor="start">y = 2x</text>
<text x="60" y="218" class="num small s2" text-anchor="middle">(−2, 0)</text>
<text x="228" y="58" class="num small s3" text-anchor="middle">(2, 4)</text>
</svg>
:::

**ডোমেন:** $D_f=[-2,\,2]$ (দেওয়া আছে)।

**রেঞ্জ:** বাম অংশে $y=0$। ডান অংশে $0\le x\le2$ হলে $0\le2x\le4$। দুই অংশ মিলে $R_f=[0,\,4]$।

**উত্তর:** ডোমেন $[-2,\,2]$, রেঞ্জ $[0,\,4]$

**(গ)** ধরি, $y=f(x)$।

- $x>0$ হলে $y=\dfrac{|x|}{x}=\dfrac{x}{x}=1$
- $x<0$ হলে $y=\dfrac{|x|}{x}=\dfrac{-x}{x}=-1$
- $x=0$ হলে $y=0$ (দেওয়া আছে)

| $x$ | $-4$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $4$ |
|---|---|---|---|---|---|---|---|
| $y$ | $-1$ | $-1$ | $-1$ | $0$ | $1$ | $1$ | $1$ |

$x>0$ অংশে $y=1$ রেখার এবং $x<0$ অংশে $y=-1$ রেখার অর্ধেক পাই। $x=0$ তে মান $1$ বা $-1$ নয়, তাই $(0,\,1)$ ও $(0,\,-1)$ বিন্দুতে **ফাঁকা বৃত্ত**, আর মূলবিন্দুতে **ভরাট বিন্দু** দিই।

::: fig চিত্র: লেখচিত্রটি তিন টুকরো — দুটি অর্ধরেখা ও মূলবিন্দু
<svg viewBox="0 0 396 260" width="400" class="anim">
<path d="M28 28V232M62 28V232M96 28V232M130 28V232M164 28V232M198 28V232M232 28V232M266 28V232M300 28V232M334 28V232M368 28V232M28 232H368M28 198H368M28 164H368M28 130H368M28 96H368M28 62H368M28 28H368" class="grid"/>
<line x1="19" y1="130" x2="377" y2="130" class="axis arrow2"/>
<line x1="198" y1="241" x2="198" y2="19" class="axis arrow2"/>
<text x="387" y="135" class="lbl small" text-anchor="middle">X</text>
<text x="9" y="135" class="lbl small" text-anchor="middle">X′</text>
<text x="212" y="15" class="lbl small" text-anchor="middle">Y</text>
<text x="212" y="253" class="lbl small" text-anchor="middle">Y′</text>
<text x="190" y="145" class="lbl small" text-anchor="middle">O</text>
<text x="28" y="145" class="num small" text-anchor="middle">−5</text>
<text x="62" y="145" class="num small" text-anchor="middle">−4</text>
<text x="96" y="145" class="num small" text-anchor="middle">−3</text>
<text x="130" y="145" class="num small" text-anchor="middle">−2</text>
<text x="164" y="145" class="num small" text-anchor="middle">−1</text>
<text x="232" y="145" class="num small" text-anchor="middle">1</text>
<text x="266" y="145" class="num small" text-anchor="middle">2</text>
<text x="300" y="145" class="num small" text-anchor="middle">3</text>
<text x="334" y="145" class="num small" text-anchor="middle">4</text>
<text x="368" y="145" class="num small" text-anchor="middle">5</text>
<text x="192" y="236" class="num small" text-anchor="end">−3</text>
<text x="192" y="202" class="num small" text-anchor="end">−2</text>
<text x="192" y="66" class="num small" text-anchor="end">2</text>
<text x="192" y="32" class="num small" text-anchor="end">3</text>
<line x1="198" y1="96" x2="368" y2="96" class="thick arrow sB s2"/>
<line x1="198" y1="164" x2="28" y2="164" class="thick arrow sA s1"/>
<circle cx="198" cy="96" r="4" class="fillW s2 sB"/>
<circle cx="198" cy="164" r="4" class="fillW s1 sA"/>
<circle cx="198" cy="130" r="3" class="dot s3"/>
<text x="189" y="100" class="num small" text-anchor="end">1</text>
<text x="207" y="168" class="num small" text-anchor="start">−1</text>
<text x="283" y="86" class="num tB b s2" text-anchor="middle">y = 1</text>
<text x="113" y="184" class="num tA b s1" text-anchor="middle">y = −1</text>
<text x="204" y="123" class="num small s3" text-anchor="start">(0, 0)</text>
</svg>
:::

**ডোমেন:** $x\neq0$ এর জন্য $\dfrac{|x|}{x}$ সংজ্ঞায়িত, আর $x=0$ এর মান আলাদা করে দেওয়া আছে। তাই $D_f=R$।

**রেঞ্জ:** $y$ শুধু তিনটি মান নেয়, তাই $R_f=\{-1,\,0,\,1\}$।

**উত্তর:** ডোমেন $R$, রেঞ্জ $\{-1,\,0,\,1\}$

::: warn
(গ)-এর রেঞ্জ $[-1,\,1]$ ব্যবধি নয়। $0.5$ এর মতো মাঝের মান ফাংশনটি কখনো নেয় না। তাই টুকরোগুলোকে খাড়া রেখা দিয়ে জুড়বে না।
:::
:::

::: q ৭
দেওয়া আছে, $2^{2x}\cdot2^{y-1}=64\ \cdots(i)$ এবং $6^x\cdot\dfrac{6^{y-2}}{3}=72\ \cdots(ii)$

(ক) $(i)$ ও $(ii)$ কে $x$ ও $y$ চলকবিশিষ্ট সরল সমীকরণে পরিণত করো।

(খ) সমীকরণদ্বয় সমাধান করে শুদ্ধতা যাচাই করো।

(গ) $x$ ও $y$ এর মান যদি কোনো চতুর্ভুজের সন্নিহিত বাহুর দৈর্ঘ্য হয় (যেখানে বাহুদ্বয়ের অন্তর্ভুক্ত কোণ $90^\circ$), তবে চতুর্ভুজটি আয়ত না বর্গ উল্লেখ করো এবং এর ক্ষেত্রফল ও কর্ণের দৈর্ঘ্য নির্ণয় করো।
:::
::: sol
(পাঠ্যবইয়ে $(ii)$ নং সমীকরণের সূচকে বিয়োগ চিহ্নটি নিচে সরে ছাপা হয়েছে; সেটি $6^{y-2}$ ধরে সমাধান করা হলো।)

**(ক)** কৌশল: দুই পক্ষকে একই ভিত্তির ঘাত বানিয়ে সূচক সমান করা।

$(i)$ থেকে, ভিত্তি $2$ নিয়ে:
$$\begin{aligned}
2^{2x}\cdot2^{y-1} &= 64 \\
\Rightarrow 2^{2x+y-1} &= 2^6 && [\because a^m\cdot a^n=a^{m+n}] \\
\Rightarrow 2x+y-1 &= 6 && [\because a^m=a^n \Rightarrow m=n] \\
\Rightarrow 2x+y &= 7 && \cdots(iii)
\end{aligned}$$

$(ii)$ থেকে, ভিত্তি $6$ নিয়ে:
$$\begin{aligned}
6^x\cdot\frac{6^{y-2}}{3} &= 72 \\
\Rightarrow 6^x\cdot6^{y-2} &= 216 && [\text{উভয়পক্ষকে } 3 \text{ দ্বারা গুণ করে}] \\
\Rightarrow 6^{x+y-2} &= 6^3 && [\because 216=6^3] \\
\Rightarrow x+y-2 &= 3 \\
\Rightarrow x+y &= 5 && \cdots(iv)
\end{aligned}$$

**উত্তর:** $2x+y=7$ এবং $x+y=5$

**(খ)** $(iii)$ থেকে $(iv)$ বিয়োগ করি:
$$\begin{aligned}
(2x+y)-(x+y) &= 7-5 \\
\Rightarrow x &= 2
\end{aligned}$$
$x=2$ মানটি $(iv)$ এ বসিয়ে, $2+y=5$, তাই $y=3$।

**শুদ্ধতা যাচাই:** মূল সমীকরণ দুটিতে $x=2,\ y=3$ বসাই।

- $(i)$ বামপক্ষ $=2^{2\cdot2}\cdot2^{3-1}=2^4\cdot2^2=16\times4=64=$ ডানপক্ষ
- $(ii)$ বামপক্ষ $=6^2\cdot\dfrac{6^{3-2}}{3}=36\times\dfrac63=36\times2=72=$ ডানপক্ষ

দুটি সমীকরণই সিদ্ধ হয়, তাই সমাধান শুদ্ধ।

**উত্তর:** $(x,\,y)=(2,\,3)$

**(গ)** সন্নিহিত বাহু দুটি $2$ একক ও $3$ একক, আর এদের অন্তর্ভুক্ত কোণ $90^\circ$। প্রশ্ন অনুযায়ী চতুর্ভুজটি আয়ত অথবা বর্গ। বর্গ হলে সন্নিহিত বাহু সমান হতো, কিন্তু $2\neq3$। তাই চতুর্ভুজটি **আয়ত**।

::: fig চিত্র: আয়ত $ABCD$, যার বাহু $2$ ও $3$ একক এবং কর্ণ $AC$
<svg viewBox="0 0 300 200" width="290" class="anim">
<rect x="60" y="34" width="180" height="120" class="fillA"/>
<path d="M240 142 h-12 v12" class="thin s1"/>
<line x1="60" y1="154" x2="240" y2="34" pathLength="1" class="draw hl s2"/>
<text x="150" y="174" class="num" text-anchor="middle">y = 3</text>
<text x="250" y="98" class="num" text-anchor="start">x = 2</text>
<text x="222" y="136" class="num small s1" text-anchor="end">90°</text>
<text x="138" y="84" class="num tB b s2" text-anchor="end">√13</text>
<text x="50" y="168" class="lbl" text-anchor="middle">A</text>
<text x="250" y="168" class="lbl" text-anchor="middle">B</text>
<text x="250" y="30" class="lbl" text-anchor="middle">C</text>
<text x="50" y="30" class="lbl" text-anchor="middle">D</text>
</svg>
:::

ক্ষেত্রফল $=$ দৈর্ঘ্য $\times$ প্রস্থ $=3\times2=6$ বর্গ একক।

$\triangle ABC$ এ $\angle B=90^\circ$, $AB=3$ ও $BC=2$। পিথাগোরাসের উপপাদ্য থেকে,
$$\begin{aligned}
AC^2 &= AB^2+BC^2 = 3^2+2^2 = 13 \\
\therefore AC &= \sqrt{13}\approx3.61
\end{aligned}$$

**উত্তর:** চতুর্ভুজটি আয়ত; ক্ষেত্রফল $6$ বর্গ একক; কর্ণের দৈর্ঘ্য $\sqrt{13}$ একক (প্রায় $3.61$ একক)
:::
