::: q ৪
দুটি সংখ্যার ১ম সংখ্যাটির $3$ গুণ থেকে ২য় সংখ্যাটির $5$ গুণ বিয়োগ করলে $5$ অপেক্ষা বৃহত্তর হয়। আবার ১ম সংখ্যা থেকে ২য় সংখ্যার $3$ গুণ বিয়োগ করলে অনূর্ধ্ব $9$ হয়।

(ক) উদ্দীপকের সমস্যাগুলোকে অসমতায় দেখাও।

(খ) ১ম সংখ্যাটির $5$ গুণ, ১ম সংখ্যার দ্বিগুণ এবং $15$ এর সমষ্টি অপেক্ষা ছোটো হলে সংখ্যাটির সম্ভাব্য মান অসমতায় প্রকাশ করো।

(গ) (ক) এ প্রাপ্ত অসমতা যুগলের সমাধান সেটের লেখচিত্র অঙ্কন করো।
:::
::: sol
**(ক)** মনে করি, ১ম সংখ্যাটি $x$ এবং ২য় সংখ্যাটি $y$।

- ১ম সংখ্যার $3$ গুণ থেকে ২য় সংখ্যার $5$ গুণ বিয়োগ করলে $3x-5y$; এটি $5$ এর বেশি। তাই $3x-5y>5$।
- ১ম সংখ্যা থেকে ২য় সংখ্যার $3$ গুণ বিয়োগ করলে $x-3y$; «অনূর্ধ্ব $9$» মানে $9$ বা তার কম। তাই $x-3y\leq 9$।

**উত্তর:** $3x-5y>5$ এবং $x-3y\leq 9$

**(খ)** ১ম সংখ্যার $5$ গুণ $=5x$; ১ম সংখ্যার দ্বিগুণ এবং $15$ এর সমষ্টি $=2x+15$। শর্তমতে,

$$\begin{aligned}
5x &< 2x+15 \\
5x-2x &< 15 &&[\text{উভয়পক্ষ থেকে } 2x \text{ বিয়োগ করে}] \\
3x &< 15 \\
x &< 5 &&[\text{উভয়পক্ষকে } 3 \text{ দ্বারা ভাগ করে}]
\end{aligned}$$

**উত্তর:** $x<5$

**(গ)** অসমতা দুটিকে লেখা যায়: $3x-5y-5>0$ এবং $x-3y-9\leq 0$। প্রথমে সীমারেখা দুটি আঁকি।

**১ম রেখা:** $3x-5y-5=0$ বা, $y=\dfrac{3x-5}{5}$

| $x$ | $-5$ | $0$ | $5$ |
|---|---|---|---|
| $y$ | $-4$ | $-1$ | $2$ |

**২য় রেখা:** $x-3y-9=0$ বা, $y=\dfrac{x-9}{3}$

| $x$ | $-3$ | $0$ | $9$ |
|---|---|---|---|
| $y$ | $-4$ | $-3$ | $0$ |

ছক কাগজের ক্ষুদ্রতম বর্গের বাহুর দৈর্ঘ্যকে একক ধরে বিন্দুগুলো বসিয়ে রেখা দুটি আঁকি। এবার মূলবিন্দু $(0,0)$ দিয়ে পাশ পরীক্ষা করি।

| অসমতা | $(0,0)$ বিন্দুতে | সমাধানের অংশ | সীমারেখা |
|---|---|---|---|
| $3x-5y-5>0$ | $-5>0$, মিথ্যা | মূলবিন্দুর বিপরীত পাশ (রেখার নিচে) | অন্তর্ভুক্ত নয় |
| $x-3y-9\leq 0$ | $-9\leq 0$, সত্য | মূলবিন্দুর পাশ (রেখার উপরে) | অন্তর্ভুক্ত |

রেখা দুটির ছেদবিন্দু: ২য় রেখা থেকে $x=3y+9$ ১ম রেখায় বসিয়ে

$$\begin{aligned}
3(3y+9)-5y &= 5 \\
9y+27-5y &= 5 \\
4y &= 5-27=-22 \\
y &= -5.5 \\
\therefore\ x &= 3(-5.5)+9=-7.5
\end{aligned}$$

::: fig চিত্র: $3x-5y>5$ এবং $x-3y\leq 9$ এর সাধারণ সমাধান অঞ্চল
<svg viewBox="0 0 510 310" width="500" class="anim">
<polygon points="80,235 430,25 470,25 470,105" class="fillC s5" style="stroke:none"/>
<line x1="30" y1="285" x2="30" y2="25" class="grid"/>
<line x1="50" y1="285" x2="50" y2="25" class="grid"/>
<line x1="70" y1="285" x2="70" y2="25" class="grid"/>
<line x1="90" y1="285" x2="90" y2="25" class="grid"/>
<line x1="110" y1="285" x2="110" y2="25" class="grid"/>
<line x1="130" y1="285" x2="130" y2="25" class="grid"/>
<line x1="150" y1="285" x2="150" y2="25" class="grid"/>
<line x1="170" y1="285" x2="170" y2="25" class="grid"/>
<line x1="190" y1="285" x2="190" y2="25" class="grid"/>
<line x1="210" y1="285" x2="210" y2="25" class="grid"/>
<line x1="230" y1="285" x2="230" y2="25" class="grid"/>
<line x1="250" y1="285" x2="250" y2="25" class="grid"/>
<line x1="270" y1="285" x2="270" y2="25" class="grid"/>
<line x1="290" y1="285" x2="290" y2="25" class="grid"/>
<line x1="310" y1="285" x2="310" y2="25" class="grid"/>
<line x1="330" y1="285" x2="330" y2="25" class="grid"/>
<line x1="350" y1="285" x2="350" y2="25" class="grid"/>
<line x1="370" y1="285" x2="370" y2="25" class="grid"/>
<line x1="390" y1="285" x2="390" y2="25" class="grid"/>
<line x1="410" y1="285" x2="410" y2="25" class="grid"/>
<line x1="430" y1="285" x2="430" y2="25" class="grid"/>
<line x1="450" y1="285" x2="450" y2="25" class="grid"/>
<line x1="470" y1="285" x2="470" y2="25" class="grid"/>
<line x1="30" y1="285" x2="470" y2="285" class="grid"/>
<line x1="30" y1="265" x2="470" y2="265" class="grid"/>
<line x1="30" y1="245" x2="470" y2="245" class="grid"/>
<line x1="30" y1="225" x2="470" y2="225" class="grid"/>
<line x1="30" y1="205" x2="470" y2="205" class="grid"/>
<line x1="30" y1="185" x2="470" y2="185" class="grid"/>
<line x1="30" y1="165" x2="470" y2="165" class="grid"/>
<line x1="30" y1="145" x2="470" y2="145" class="grid"/>
<line x1="30" y1="125" x2="470" y2="125" class="grid"/>
<line x1="30" y1="105" x2="470" y2="105" class="grid"/>
<line x1="30" y1="85" x2="470" y2="85" class="grid"/>
<line x1="30" y1="65" x2="470" y2="65" class="grid"/>
<line x1="30" y1="45" x2="470" y2="45" class="grid"/>
<line x1="30" y1="25" x2="470" y2="25" class="grid"/>
<line x1="18" y1="125" x2="482" y2="125" class="axis arrow2"/>
<line x1="230" y1="297" x2="230" y2="13" class="axis arrow2"/>
<text x="488" y="143" class="lbl" text-anchor="middle">X</text>
<text x="16" y="143" class="lbl" text-anchor="middle">X′</text>
<text x="244" y="19" class="lbl" text-anchor="middle">Y</text>
<text x="244" y="299" class="lbl" text-anchor="middle">Y′</text>
<text x="220" y="117" class="lbl" text-anchor="middle">O</text>
<text x="330" y="141" class="num small" text-anchor="middle">5</text>
<text x="130" y="141" class="num small" text-anchor="middle">−5</text>
<text x="236" y="229" class="num small" text-anchor="start">−5</text>
<circle cx="230" cy="145" r="3" class="dot s1"/>
<circle cx="330" cy="85" r="3" class="dot s1"/>
<circle cx="130" cy="205" r="3" class="dot s1"/>
<text x="224" y="144" class="num small s1" text-anchor="end">(0, −1)</text>
<text x="326" y="77" class="num small s1" text-anchor="end">(5, 2)</text>
<text x="126" y="195" class="num small s1" text-anchor="end">(−5, −4)</text>
<line x1="30" y1="265" x2="430" y2="25" class="dash sA s2"/>
<text x="356" y="51" class="num tA b s2" text-anchor="end">3<tspan class="lbl">x</tspan> − 5<tspan class="lbl">y</tspan> = 5</text>
<circle cx="230" cy="185" r="3" class="dot s3"/>
<circle cx="410" cy="125" r="3" class="dot s3"/>
<circle cx="170" cy="205" r="3" class="dot s3"/>
<text x="236" y="201" class="num small s3" text-anchor="start">(0, −3)</text>
<text x="412" y="142" class="num small s3" text-anchor="start">(9, 0)</text>
<text x="174" y="221" class="num small s3" text-anchor="start">(−3, −4)</text>
<line x1="30" y1="251.667" x2="470" y2="105" pathLength="1" class="draw sB s4"/>
<text x="322" y="175" class="num tB b s4" text-anchor="start"><tspan class="lbl">x</tspan> − 3<tspan class="lbl">y</tspan> = 9</text>
<circle cx="80" cy="235" r="3" class="fillW s5"/>
<text x="104" y="261" class="num small s5" text-anchor="middle">(−7.5, −5.5)</text>
<text x="410" y="91" class="bn b tC s5" text-anchor="middle">সমাধান</text>
</svg>
:::

দুই অসমতাই যেখানে সত্য, সেই সাধারণ অংশ চিত্রে রঙিন; অঞ্চলটি ডান দিকে অসীম পর্যন্ত বিস্তৃত।

**যাচাই:** রঙিন অংশের $(5,0)$ বিন্দুতে $3\cdot5-5\cdot0=15>5$ এবং $5-3\cdot0=5\leq 9$; দুটিই সত্য।

**উত্তর:** সমাধান সেটের লেখচিত্র হলো ১ম রেখার নিচের এবং ২য় রেখার উপরের সাধারণ অংশ (রঙিন অঞ্চল)। এর কিনারার $x-3y=9$ রেখার অংশ সমাধানের অন্তর্ভুক্ত; $3x-5y=5$ রেখা (ড্যাশ) ও ছেদবিন্দু $(-7.5,-5.5)$ অন্তর্ভুক্ত নয়।
:::

::: q ৫
একটি কলম, একটি রাবার ও একটি খাতার মূল্য $100$ টাকা। খাতার মূল্য দুটি কলমের মূল্যের থেকে বেশি। তিনটি কলমের মূল্য চারটি রাবারের থেকে বেশি এবং তিনটি রাবারের মূল্য একটি খাতার মূল্যের থেকে বেশি। যদি সকল মূল্যই পূর্ণ টাকায় হয় তাহলে প্রত্যেকটির মূল্য কত?
:::
::: sol
মনে করি, একটি কলমের মূল্য $x$ টাকা, একটি রাবারের মূল্য $y$ টাকা এবং একটি খাতার মূল্য $z$ টাকা; $x,y,z$ ধনাত্মক পূর্ণসংখ্যা। শর্তমতে,

$$\begin{aligned}
x+y+z &= 100 &&\ldots(1) \\
z &> 2x &&\ldots(2) \\
3x &> 4y &&\ldots(3) \\
3y &> z &&\ldots(4)
\end{aligned}$$

**কৌশল:** $y$ ও $z$ কে $x$ এর সাথে তুলনা করে $x$ এর সীমা বের করব।

**ধাপ ১ — $x$ এর উপরের সীমা:** (4) ও (2) থেকে $3y>z>2x$, তাই $y>\dfrac{2x}{3}$। তাহলে (1) থেকে

$$\begin{aligned}
100 = x+y+z &> x+\frac{2x}{3}+2x=\frac{11x}{3} \\
\therefore\ x &< \frac{300}{11}=27.27\ldots
\end{aligned}$$

**ধাপ ২ — $x$ এর নিচের সীমা:** (3) থেকে $y<\dfrac{3x}{4}$ এবং (4) থেকে $z<3y<\dfrac{9x}{4}$। তাহলে

$$\begin{aligned}
100 = x+y+z &< x+\frac{3x}{4}+\frac{9x}{4}=4x \\
\therefore\ x &> 25
\end{aligned}$$

$x$ পূর্ণসংখ্যা এবং $25<x<27.27\ldots$, তাই $x=26$ অথবা $x=27$।

**ধাপ ৩ — প্রতিটি মান পরীক্ষা:** $\dfrac{2x}{3}<y<\dfrac{3x}{4}$ থেকে $y$ এর সম্ভাব্য পূর্ণমান নিই এবং $z=100-x-y$ বের করি।

- $x=26$ হলে $17.3\ldots<y<19.5$, অর্থাৎ $y=18$ বা $19$।
- $x=27$ হলে $18<y<20.25$, অর্থাৎ $y=19$ বা $20$।

| $x$ | $y$ | $z$ | $z>2x$ | $3y>z$ | সিদ্ধান্ত |
|---|---|---|---|---|---|
| $26$ | $18$ | $56$ | $56>52$, সত্য | $54>56$, মিথ্যা | বাদ |
| $26$ | $19$ | $55$ | $55>52$, সত্য | $57>55$, সত্য | **গ্রহণযোগ্য** |
| $27$ | $19$ | $54$ | $54>54$, মিথ্যা | $57>54$, সত্য | বাদ |
| $27$ | $20$ | $53$ | $53>54$, মিথ্যা | $60>53$, সত্য | বাদ |

**যাচাই:** $26+19+55=100$; $55>2\times26=52$; $3\times26=78>4\times19=76$; $3\times19=57>55$। সব শর্ত পূরণ হয়।

**উত্তর:** কলমের মূল্য $26$ টাকা, রাবারের মূল্য $19$ টাকা এবং খাতার মূল্য $55$ টাকা।
:::

::: q ৬
তিনটি পূর্ণসংখ্যার গুণফল $720$ হলে সবচেয়ে ছোটো সংখ্যাটি কত বড়ো হতে পারে?
:::
::: sol
মনে করি, সংখ্যা তিনটি $a\leq b\leq c$ এবং $abc=720$। আমরা $a$ এর সর্বোচ্চ মান চাই।

**ধাপ ১ — চিহ্ন:** গুণফল ধনাত্মক, তাই হয় তিনটিই ধনাত্মক, নয়তো দুটি ঋণাত্মক ও একটি ধনাত্মক। দ্বিতীয় ক্ষেত্রে সবচেয়ে ছোটো সংখ্যাটি ঋণাত্মক, অর্থাৎ ধনাত্মক যেকোনো মানের চেয়ে ছোটো। তাই সর্বোচ্চ মানের জন্য তিনটিই ধনাত্মক ধরলেই চলে।

**ধাপ ২ — উপরের সীমা:** $b\geq a$ এবং $c\geq a$, তাই

$$a^3=a\cdot a\cdot a\leq abc=720$$

কিন্তু $9^3=729>720$। তাই $a\geq 9$ হতে পারে না; অর্থাৎ $a\leq 8$।

**ধাপ ৩ — $8$ সত্যিই সম্ভব কি?** $a=8$ হলে $bc=\dfrac{720}{8}=90=9\times10$। তাহলে $8\times9\times10=720$ এবং সবচেয়ে ছোটো সংখ্যাটি $8$।

**উত্তর:** সবচেয়ে ছোটো সংখ্যাটি সর্বোচ্চ $8$ হতে পারে (সংখ্যা তিনটি $8, 9, 10$)।
:::

::: tip
«সর্বোচ্চ কত» ধরনের প্রশ্নে দুটি কাজ করতে হয়: (১) এর চেয়ে বড়ো হওয়া অসম্ভব দেখানো, (২) ওই মানটি সত্যিই পাওয়া যায় এমন একটি উদাহরণ দেওয়া। শুধু একটি করলে উত্তর অসম্পূর্ণ।
:::

::: q ৭
একটি সমদ্বিবাহু ত্রিভুজের কোনো একটি কোণের সমদ্বিখণ্ডক দিয়ে ত্রিভুজকে দুটি সমদ্বিবাহু ত্রিভুজে বিভক্ত করা হলো। প্রথম সমদ্বিবাহু ত্রিভুজের একটি কোণ কত বড়ো হতে পারে? প্রথম সমদ্বিবাহু ত্রিভুজের একটি কোণ কত ছোটো হতে পারে?
:::
::: sol
মনে করি, $\triangle ABC$-এ $AB=AC$; অর্থাৎ $A$ শীর্ষকোণ এবং $\angle B=\angle C$। সমদ্বিখণ্ডকটি হয় শীর্ষকোণের, নয়তো একটি ভূমিসংলগ্ন কোণের। দুটি ক্ষেত্র আলাদা করে দেখি।

**ক্ষেত্র ১: শীর্ষকোণ $A$ এর সমদ্বিখণ্ডক $AD$**

সমদ্বিবাহু ত্রিভুজের শীর্ষকোণের সমদ্বিখণ্ডক ভূমির উপর লম্ব, তাই $\angle ADB=\angle ADC=90^\circ$।

$\triangle ABD$ সমকোণী। সমদ্বিবাহু হতে হলে এর দুটি কোণ সমান হতে হবে। একটি ত্রিভুজে দুটি সমকোণ থাকতে পারে না, তাই বাকি দুটি কোণ সমান:

$$\angle B=\angle BAD=\frac{90^\circ}{2}=45^\circ$$

$\therefore \angle B=\angle C=45^\circ$ এবং $\angle A=2\times45^\circ=90^\circ$।

::: fig চিত্র: ক্ষেত্র ১ — কোণ তিনটি $90^\circ, 45^\circ, 45^\circ$
<svg viewBox="0 0 300 200" width="280" class="anim">
<polygon points="150,40 30,160 270,160" class="fillA"/>
<path d="M141 49 L150 58 L159 49" class="thin"/>
<line x1="150" y1="40" x2="150" y2="160" pathLength="1" class="draw s1 aux"/>
<path d="M150 148 h12 v12" class="thin s2"/>
<path d="M60 160 A30 30 0 0 0 51.2 138.8" class="arc s2"/>
<path d="M240 160 A30 30 0 0 1 248.8 138.8" class="arc s2"/>
<text x="74" y="152" class="num small s2" text-anchor="middle">45°</text>
<text x="226" y="152" class="num small s2" text-anchor="middle">45°</text>
<text x="131" y="84" class="num small s3" text-anchor="middle">45°</text>
<text x="169" y="84" class="num small s3" text-anchor="middle">45°</text>
<text x="150" y="30" class="lbl" text-anchor="middle">A</text>
<text x="18" y="172" class="lbl" text-anchor="middle">B</text>
<text x="282" y="172" class="lbl" text-anchor="middle">C</text>
<text x="150" y="180" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

**ক্ষেত্র ২: ভূমিসংলগ্ন কোণ $B$ এর সমদ্বিখণ্ডক $BD$**

ধরি, $\angle ABD=\angle DBC=\theta$। তাহলে $\angle ABC=\angle C=2\theta$। ভূমিসংলগ্ন কোণ সূক্ষ্মকোণ, তাই $2\theta<90^\circ$, অর্থাৎ $0^\circ<\theta<45^\circ$।

$\triangle BDC$-এর কোণ তিনটি $\theta$, $2\theta$ এবং $\angle BDC=180^\circ-3\theta$। এটি সমদ্বিবাহু হলে যেকোনো দুটি কোণ সমান:

| সমান কোণ | ফল | সিদ্ধান্ত |
|---|---|---|
| $\theta=2\theta$ | $\theta=0^\circ$ | অসম্ভব |
| $\theta=180^\circ-3\theta$ | $\theta=45^\circ$ | $\theta<45^\circ$ নয়, অসম্ভব |
| $2\theta=180^\circ-3\theta$ | $\theta=36^\circ$ | সম্ভব |

$\theta=36^\circ$ হলে $\angle B=\angle C=72^\circ$ এবং $\angle A=180^\circ-2\times72^\circ=36^\circ$।

অপর অংশ $\triangle ABD$-এ $\angle A=36^\circ=\angle ABD$, তাই এটিও সমদ্বিবাহু। অর্থাৎ শর্ত পূরণ হয়।

::: fig চিত্র: ক্ষেত্র ২ — কোণ তিনটি $36^\circ, 72^\circ, 72^\circ$
<svg viewBox="0 0 300 330" width="270" class="anim">
<polygon points="150.0,35.0 65.0,296.6 235.0,296.6" class="fillA"/>
<line x1="65" y1="296.6" x2="202.5" y2="196.7" pathLength="1" class="draw s1 aux"/>
<path d="M95.0 296.6 A30 30 0 0 0 89.3 279.0" class="arc s2"/>
<path d="M94.1 275.4 A36 36 0 0 0 76.1 262.4" class="arc s2"/>
<path d="M227.6 273.8 A24 24 0 0 0 211.0 296.6" class="arc s2"/>
<path d="M139.5 67.3 A34 34 0 0 0 160.5 67.3" class="arc s3"/>
<path d="M186.4 208.4 A20 20 0 0 0 208.7 215.7" class="arc s3"/>
<path d="M198.2 183.4 A14 14 0 0 0 191.2 204.9" class="arc s3"/>
<text x="111.1" y="287.4" class="num small s2" text-anchor="middle">36°</text>
<text x="96.0" y="256.4" class="num small s2" text-anchor="middle">36°</text>
<text x="201.8" y="278.2" class="num small s2" text-anchor="middle">72°</text>
<text x="150.0" y="89.0" class="num small s3" text-anchor="middle">36°</text>
<text x="190.2" y="234.5" class="num small s3" text-anchor="middle">72°</text>
<text x="171.5" y="189.4" class="num small s3" text-anchor="middle">108°</text>
<text x="150" y="25" class="lbl" text-anchor="middle">A</text>
<text x="52" y="308.6" class="lbl" text-anchor="middle">B</text>
<text x="248" y="308.6" class="lbl" text-anchor="middle">C</text>
<text x="216.5" y="196.7" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

$\angle C$ এর সমদ্বিখণ্ডক নিলেও $\angle B=\angle C$ বলে একই ফল আসে।

**সিদ্ধান্ত:** প্রথম ত্রিভুজটি কেবল দুই রকম হতে পারে — কোণগুলো $90^\circ,45^\circ,45^\circ$ অথবা $36^\circ,72^\circ,72^\circ$। তাই এর যেকোনো কোণ $\alpha$ এর জন্য $36^\circ\leq\alpha\leq90^\circ$।

**উত্তর:** একটি কোণ সবচেয়ে বড়ো $90^\circ$ এবং সবচেয়ে ছোটো $36^\circ$ হতে পারে।
:::

