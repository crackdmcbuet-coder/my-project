### ত্রিভুজের বহিঃস্থ ও অন্তঃস্থ কোণ

::: concept রাস্তার মোড়ে বাঁক নেওয়া
তুমি $B$ থেকে $C$-এর দিকে সোজা হাঁটছ। $C$-তে পৌঁছে সোজা গেলে $D$-এর দিকে যেতে, কিন্তু তুমি ঘুরে $A$-এর দিকে গেলে। সোজা পথ $CD$ থেকে যতটা ঘুরতে হলো, সেই $\angle ACD$-ই $C$ বিন্দুতে ত্রিভুজের **বহিঃস্থ কোণ**।
:::

::: formula বহিঃস্থ ও অন্তঃস্থ কোণ
$\triangle ABC$-এর $BC$ বাহুকে $D$ পর্যন্ত বর্ধিত করলে—

- **বহিঃস্থ কোণ (exterior angle):** $\angle ACD$
- **অন্তঃস্থ কোণ (interior angle):** $\angle ABC$, $\angle BAC$, $\angle ACB$
- **সন্নিহিত অন্তঃস্থ কোণ:** $\angle ACB$, যা $\angle ACD$-এর ঠিক পাশে
- **বিপরীত অন্তঃস্থ কোণ:** $\angle ABC$ ও $\angle BAC$, অর্থাৎ বাকি দুটি
:::

::: fig চিত্র: $BC$ বাহু $D$ পর্যন্ত বর্ধিত; $\angle ACD$ বহিঃস্থ কোণ
<svg viewBox="-40 0 430 215" width="380" class="anim">
<polygon points="120,35 50,170 230,170" class="fillA"/>
<line x1="230" y1="170" x2="350" y2="170" pathLength="1" class="draw s1 hl"/>
<text x="120" y="24" class="lbl" text-anchor="middle">A</text>
<text x="38" y="182" class="lbl" text-anchor="middle">B</text>
<text x="230" y="188" class="lbl" text-anchor="middle">C</text>
<text x="361" y="175" class="lbl s1" text-anchor="middle">D</text>
<path d="M 230 170 L 211 146.7 A 30 30 0 0 1 260 170 Z" class="fillB sB s2"/>
<text x="250" y="122" class="bn tB s2" text-anchor="start">বহিঃস্থ</text>
<path d="M 214.8 151.4 A 24 24 0 0 0 206 170" class="arc s3"/>
<text x="196" y="162" class="bn small s3" text-anchor="end">সন্নিহিত</text>
<path d="M 120 35 L 108 58.1 A 26 26 0 0 0 136.4 55.2 Z" class="fillC sC s4"/>
<path d="M 50 170 L 62 146.9 A 26 26 0 0 1 76 170 Z" class="fillC sC s4"/>
<line x1="180" y1="45" x2="145" y2="55" class="aux arrow s4"/>
<text x="184" y="42" class="bn tC small s4" text-anchor="start">বিপরীত অন্তঃস্থ</text>
<line x1="22" y1="114" x2="54" y2="148" class="aux arrow s4"/>
<text x="-32" y="106" class="bn tC small s4" text-anchor="start">বিপরীত অন্তঃস্থ</text>
</svg>
:::

$B$, $C$, $D$ একই সরলরেখায় থাকায় বহিঃস্থ কোণ ও তার সন্নিহিত অন্তঃস্থ কোণ একই রেখার এক পাশে পাশাপাশি বসে। এমন কোণ-জোড়াকে **রৈখিক যুগল** বলে; উপপাদ্য ১ অনুযায়ী এদের সমষ্টি দুই সমকোণ:

$$\angle ACD+\angle ACB=180^\circ$$

::: warn বহিঃস্থ কোণ চিনতে ভুল
বহিঃস্থ কোণের এক বাহু ত্রিভুজের একটি বাহু, আর অন্য বাহুটি আরেকটি বাহুর **বর্ধিত অংশ**। ত্রিভুজের বাইরে যেকোনো কোণ আঁকলেই তা বহিঃস্থ কোণ হয় না।
:::

### উপপাদ্য ৪: ত্রিভুজের তিন কোণের সমষ্টি

::: concept কাগজ ছিঁড়ে দেখো
কাগজের একটি ত্রিভুজ কেটে তিনটি কোণ ছিঁড়ে নাও। কোণগুলোর মাথা এক বিন্দুতে রেখে পাশাপাশি বসালে দুই প্রান্ত মিলে একটি সরলরেখা হয়, অর্থাৎ মোট $180^\circ$। যেকোনো আকারের ত্রিভুজেই এমন হয়। তবে এটি পরীক্ষা, প্রমাণ নয়; প্রমাণ নিচে।
:::

::: fig চিত্র: তিন কোণ পাশাপাশি বসালে সরলরেখা হয়
<svg viewBox="0 0 500 205" width="460" class="anim">
<polygon points="100,45 35,165 205,165"/>
<path d="M 100 45 L 83.8 74.9 A 34 34 0 0 0 122.4 70.6 Z" class="fillA sA"/>
<path d="M 35 165 L 51.2 135.1 A 34 34 0 0 1 69 165 Z" class="fillB sB"/>
<path d="M 205 165 L 182.6 139.4 A 34 34 0 0 0 171 165 Z" class="fillC sC"/>
<text x="102.3" y="70.4" class="num" text-anchor="middle">1</text>
<text x="53.9" y="158.2" class="num" text-anchor="middle">2</text>
<text x="183.1" y="159.6" class="num" text-anchor="middle">3</text>
<line x1="235" y1="115" x2="285" y2="115" class="arrow s1"/>
<text x="260" y="103" class="bn small s1" text-anchor="middle">কোণ ছিঁড়ে বসাও</text>
<line x1="315" y1="165" x2="485" y2="165" class="thin s1"/>
<path d="M 400 165 L 455 165 A 55 55 0 0 0 426.2 116.6 Z" class="fillB sB s2"/>
<text x="430.9" y="151.1" class="num s2" text-anchor="middle">2</text>
<path d="M 400 165 L 426.2 116.6 A 55 55 0 0 0 363.8 123.6 Z" class="fillA sA s3"/>
<text x="396" y="133.7" class="num s3" text-anchor="middle">1</text>
<path d="M 400 165 L 363.8 123.6 A 55 55 0 0 0 345 165 Z" class="fillC sC s4"/>
<text x="365.4" y="153.8" class="num s4" text-anchor="middle">3</text>
<text x="400" y="190" class="bn s5" text-anchor="middle">সরলরেখা = 180°</text>
</svg>
:::

::: formula উপপাদ্য ৪
ত্রিভুজের তিন কোণের সমষ্টি দুই সমকোণের সমান।
$$\angle BAC+\angle ABC+\angle ACB=180^\circ$$
:::

::: fig চিত্র: উপপাদ্য ৪-এর প্রমাণ; $CE\parallel BA$, $\angle x=\angle 1$, $\angle y=\angle 2$
<svg viewBox="0 0 390 220" width="350" class="anim">
<polygon points="120,40 50,175 230,175" class="fillA"/>
<text x="120" y="29" class="lbl" text-anchor="middle">A</text>
<text x="38" y="188" class="lbl" text-anchor="middle">B</text>
<text x="230" y="194" class="lbl" text-anchor="middle">C</text>
<path d="M 109.9 59.5 A 22 22 0 0 0 133.9 57.1" class="arc s1"/>
<text x="123.7" y="80.3" class="num s1" text-anchor="middle">1</text>
<path d="M 60.1 155.5 A 22 22 0 0 1 72 175" class="arc s1"/>
<text x="80.8" y="160.8" class="num s1" text-anchor="middle">2</text>
<path d="M 213.6 154.8 A 26 26 0 0 0 204 175" class="arc s1"/>
<text x="193.9" y="162.3" class="num s1" text-anchor="middle">3</text>
<line x1="230" y1="175" x2="350" y2="175" pathLength="1" class="draw s2 aux"/>
<text x="361" y="180" class="lbl s2" text-anchor="middle">D</text>
<line x1="230" y1="175" x2="282.9" y2="72.9" pathLength="1" class="draw s3 aux"/>
<text x="290.9" y="68.9" class="lbl s3" text-anchor="middle">E</text>
<path d="M 230 175 L 242.9 150.1 A 28 28 0 0 1 258 175 Z" class="fillC sC s4"/>
<text x="265.9" y="157.7" class="lbl s4" text-anchor="middle">y</text>
<path d="M 230 175 L 208.5 148.6 A 34 34 0 0 1 245.7 144.8 Z" class="fillB sB s5"/>
<text x="225.1" y="131.8" class="lbl s5" text-anchor="middle">x</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $ABC$ একটি ত্রিভুজ। প্রমাণ করতে হবে যে, $\angle BAC+\angle ABC+\angle ACB=$ দুই সমকোণ।

**অঙ্কন:** $BC$ বাহুকে $D$ পর্যন্ত বর্ধিত করি। $C$ বিন্দু দিয়ে $BA$-এর সমান্তরাল রেখা $CE$ আঁকি, যেন $E$ ও $A$ বিন্দু $BD$-এর একই পাশে থাকে।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ABC=\angle ECD$ | $BA\parallel CE$, ছেদক $BD$; অনুরূপ কোণ |
| ২. $\angle BAC=\angle ACE$ | $BA\parallel CE$, ছেদক $AC$; একান্তর কোণ |
| ৩. $\angle ABC+\angle BAC=\angle ECD+\angle ACE=\angle ACD$ | ধাপ ১ ও ২ যোগ করে; $CE$ রেখা $\angle ACD$-এর ভিতরে |
| ৪. $\angle ABC+\angle BAC+\angle ACB=\angle ACD+\angle ACB$ | উভয়পক্ষে $\angle ACB$ যোগ করে |
| ৫. $\angle ACD+\angle ACB=$ দুই সমকোণ | $BCD$ সরলরেখা; রৈখিক যুগল কোণ |
| ৬. $\therefore \angle BAC+\angle ABC+\angle ACB=$ দুই সমকোণ | ধাপ ৪ ও ৫ থেকে **(প্রমাণিত)** |

::: tip প্রমাণটি মনে রাখার উপায়
পুরো বুদ্ধিটা এক লাইনে: $\angle 1$ ও $\angle 2$-কে $C$ বিন্দুতে "সরিয়ে আনো", যেন তিনটি কোণ মিলে $BCD$ সরলরেখার ওপর বসে। সমান্তরাল রেখা $CE$ ঠিক এই কাজটিই করে।
:::

::: example অতিরিক্ত উদাহরণ: তৃতীয় কোণ
একটি ত্রিভুজের দুটি কোণ $52^\circ$ ও $71^\circ$। তৃতীয় কোণটি কত? ত্রিভুজটি কোণভেদে কোন প্রকারের?

::: sol
$$\begin{aligned}
\text{তৃতীয় কোণ} &= 180^\circ-(52^\circ+71^\circ) \\
&= 180^\circ-123^\circ \\
&= 57^\circ
\end{aligned}$$
সবচেয়ে বড় কোণ $71^\circ<90^\circ$, তাই ত্রিভুজটি সূক্ষ্মকোণী।

**উত্তর:** $57^\circ$; সূক্ষ্মকোণী
:::
:::

::: example অতিরিক্ত উদাহরণ: কোণের অনুপাত দেওয়া থাকলে
একটি ত্রিভুজের কোণ তিনটির অনুপাত $2:3:7$। কোণগুলো নির্ণয় করো।

::: sol
ধরি, কোণ তিনটি $2x$, $3x$ ও $7x$। উপপাদ্য ৪ অনুযায়ী,
$$\begin{aligned}
2x+3x+7x &= 180^\circ \\
12x &= 180^\circ \\
x &= 15^\circ
\end{aligned}$$
$\therefore$ কোণগুলো $2x=30^\circ$, $3x=45^\circ$, $7x=105^\circ$।

যাচাই: $30^\circ+45^\circ+105^\circ=180^\circ$।

**উত্তর:** $30^\circ,\ 45^\circ,\ 105^\circ$
:::
:::

::: concept কেন দুটি সমকোণ বা দুটি স্থূলকোণ থাকতে পারে না?
দুটি কোণ $90^\circ$ করে হলে তাদের যোগফলই $180^\circ$; তৃতীয় কোণের জন্য কিছুই থাকে না। দুটি স্থূলকোণ হলে যোগফল $180^\circ$ ছাড়িয়ে যায়। তাই ত্রিভুজে সমকোণ বা স্থূলকোণ বড়জোর **একটি**, আর বাকি অন্তত দুটি সূক্ষ্মকোণ।
:::

### উপপাদ্য ৪-এর অনুসিদ্ধান্ত

পাঠ্যবইয়ের এই অংশে অনুসিদ্ধান্তের নম্বর ২ থেকে শুরু; এখানেও সেই নম্বরই রাখা হলো।

::: formula অনুসিদ্ধান্ত ২
ত্রিভুজের একটি বাহু বর্ধিত করলে উৎপন্ন বহিঃস্থ কোণ তার বিপরীত অন্তঃস্থ কোণ দুটির সমষ্টির সমান।
$$\angle ACD=\angle BAC+\angle ABC$$
:::

**কেন সত্য:** $\angle ACD$ আর $\angle BAC+\angle ABC$, দুটোই $\angle ACB$-এর সঙ্গে যোগ করলে $180^\circ$ হয়।

$$\begin{aligned}
\angle ACD+\angle ACB &= 180^\circ && \text{[রৈখিক যুগল]} \\
\angle BAC+\angle ABC+\angle ACB &= 180^\circ && \text{[উপপাদ্য ৪]} \\
\therefore\ \angle ACD+\angle ACB &= \angle BAC+\angle ABC+\angle ACB \\
\therefore\ \angle ACD &= \angle BAC+\angle ABC && \text{[উভয়পক্ষ থেকে } \angle ACB \text{ বাদ দিয়ে]}
\end{aligned}$$

::: formula অনুসিদ্ধান্ত ৩
ত্রিভুজের একটি বাহু বর্ধিত করলে উৎপন্ন বহিঃস্থ কোণ তার বিপরীত অন্তঃস্থ কোণ দুটির **প্রত্যেকটি** অপেক্ষা বৃহত্তর।
$$\angle ACD>\angle BAC \qquad \angle ACD>\angle ABC$$
:::

সংখ্যায় দেখো: বিপরীত অন্তঃস্থ কোণ দুটি $40^\circ$ ও $75^\circ$ হলে বহিঃস্থ কোণ $115^\circ$, যা $40^\circ$ ও $75^\circ$ দুটোর চেয়েই বড়। পূর্ণ প্রমাণ নিচের কাজে আছে।

::: warn সন্নিহিত কোণের সঙ্গে গুলিয়ে ফেলো না
অনুসিদ্ধান্ত ২ ও ৩ শুধু **বিপরীত** অন্তঃস্থ কোণের কথা বলে। বহিঃস্থ কোণ তার *সন্নিহিত* অন্তঃস্থ কোণের চেয়ে ছোটও হতে পারে: সন্নিহিত কোণ $110^\circ$ হলে বহিঃস্থ কোণ মাত্র $70^\circ$।
:::

::: formula অনুসিদ্ধান্ত ৪
সমকোণী ত্রিভুজের সূক্ষ্মকোণ দুটি পরস্পর পূরক, অর্থাৎ তাদের সমষ্টি $90^\circ$।
:::

::: fig চিত্র: $\triangle DEF$-এ $\angle F=90^\circ$, তাই $\angle x+\angle y=90^\circ$
<svg viewBox="0 0 240 195" width="220">
<polygon points="190,35 50,165 190,165" class="fillC"/>
<path d="M 190 152 L 177 152 L 177 165" class="hl"/>
<path d="M 173.9 50 A 22 22 0 0 0 190 57" class="arc"/>
<path d="M 67.6 148.7 A 24 24 0 0 1 74 165" class="arc"/>
<text x="175.6" y="72.5" class="lbl" text-anchor="middle">x</text>
<text x="85.4" y="155.6" class="lbl" text-anchor="middle">y</text>
<text x="190" y="24" class="lbl" text-anchor="middle">D</text>
<text x="38" y="178" class="lbl" text-anchor="middle">E</text>
<text x="203" y="178" class="lbl" text-anchor="middle">F</text>
</svg>
:::

**কেন সত্য:** চিত্রে $\angle x=\angle EDF$ ও $\angle y=\angle DEF$। $\triangle DEF$-এ $\angle DFE=90^\circ$, তাই

$$\begin{aligned}
\angle EDF+\angle DEF+\angle DFE &= 180^\circ && \text{[উপপাদ্য ৪]} \\
\angle EDF+\angle DEF+90^\circ &= 180^\circ \\
\therefore\ \angle EDF+\angle DEF &= 90^\circ
\end{aligned}$$

::: steps অজানা কোণ বের করার পথ
1. **কী দেওয়া আছে দেখো:** ভিতরের কোণ, বহিঃস্থ কোণ, নাকি সমকোণ?
2. **দুটি অন্তঃস্থ কোণ জানা:** তৃতীয়টি $=180^\circ-$ জানা দুটির যোগফল।
3. **বহিঃস্থ কোণ জড়িত:** বহিঃস্থ কোণ $=$ বিপরীত অন্তঃস্থ কোণ দুটির যোগফল।
4. **সমকোণী ত্রিভুজ:** এক সূক্ষ্মকোণ $=90^\circ-$ অন্য সূক্ষ্মকোণ।
5. **যাচাই করো:** তিন অন্তঃস্থ কোণের যোগফল $180^\circ$ হচ্ছে কি না।
:::

::: example অতিরিক্ত উদাহরণ: বহিঃস্থ কোণ নির্ণয়
$\triangle ABC$-এ $\angle A=67^\circ$, $\angle B=48^\circ$। $BC$ বাহুকে $D$ পর্যন্ত বর্ধিত করা হলো। $\angle ACD$ ও $\angle ACB$ নির্ণয় করো।

::: sol
::: fig চিত্র: $\angle ACD$ নির্ণয়
<svg viewBox="0 0 330 215" width="280">
<polygon points="138.8,75.2 40,185 190,185" class="fillA"/>
<line x1="190" y1="185" x2="300" y2="185" class=""/>
<path d="M 126.8 88.6 A 18 18 0 0 0 146.4 91.6" class="arc"/>
<text x="134.1" y="111.4" class="num" text-anchor="middle">67°</text>
<path d="M 54.7 168.7 A 22 22 0 0 1 62 185" class="arc"/>
<text x="74.7" y="174" class="num" text-anchor="middle">48°</text>
<path d="M 180.7 165.1 A 22 22 0 0 1 212 185" class="hl"/>
<text x="208.3" y="160.8" class="num b" text-anchor="middle">?</text>
<text x="138.8" y="65.2" class="lbl" text-anchor="middle">A</text>
<text x="28" y="198" class="lbl" text-anchor="middle">B</text>
<text x="190" y="203" class="lbl" text-anchor="middle">C</text>
<text x="311" y="190" class="lbl" text-anchor="middle">D</text>
</svg>
:::

$\angle ACD$ বহিঃস্থ কোণ; এর বিপরীত অন্তঃস্থ কোণ $\angle A$ ও $\angle B$।
$$\begin{aligned}
\angle ACD &= \angle A+\angle B && \text{[অনুসিদ্ধান্ত ২]} \\
&= 67^\circ+48^\circ \\
&= 115^\circ
\end{aligned}$$
$\angle ACB=180^\circ-\angle ACD=180^\circ-115^\circ=65^\circ$ [রৈখিক যুগল]

যাচাই: $67^\circ+48^\circ+65^\circ=180^\circ$।

**উত্তর:** $\angle ACD=115^\circ$, $\angle ACB=65^\circ$
:::
:::

::: example অতিরিক্ত উদাহরণ: বহিঃস্থ কোণ থেকে উল্টো পথে
একটি ত্রিভুজের বহিঃস্থ কোণ $126^\circ$ এবং তার বিপরীত অন্তঃস্থ কোণ দুটি $(2x+6)^\circ$ ও $(3x-5)^\circ$। কোণ দুটি নির্ণয় করো।

::: sol
অনুসিদ্ধান্ত ২ অনুযায়ী,
$$\begin{aligned}
(2x+6)+(3x-5) &= 126 \\
5x+1 &= 126 \\
5x &= 125 \\
x &= 25
\end{aligned}$$
$\therefore$ কোণ দুটি $(2\times25+6)^\circ=56^\circ$ এবং $(3\times25-5)^\circ=70^\circ$।

যাচাই: $56^\circ+70^\circ=126^\circ$।

**উত্তর:** $56^\circ$ ও $70^\circ$
:::
:::

::: example অতিরিক্ত উদাহরণ: সমকোণী ত্রিভুজের সূক্ষ্মকোণ
একটি সমকোণী ত্রিভুজের একটি সূক্ষ্মকোণ অপরটির চেয়ে $18^\circ$ বড়। সূক্ষ্মকোণ দুটি নির্ণয় করো।

::: sol
ধরি, ছোট সূক্ষ্মকোণটি $x$; তাহলে বড়টি $x+18^\circ$। অনুসিদ্ধান্ত ৪ অনুযায়ী,
$$\begin{aligned}
x+(x+18^\circ) &= 90^\circ \\
2x &= 72^\circ \\
x &= 36^\circ
\end{aligned}$$
$\therefore$ বড় কোণটি $36^\circ+18^\circ=54^\circ$।

**উত্তর:** $36^\circ$ ও $54^\circ$
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১২৫)
প্রমাণ করো যে, ত্রিভুজের একটি বাহুকে বর্ধিত করলে যে বহিঃস্থ কোণ উৎপন্ন হয়, তা এর বিপরীত অন্তঃস্থ কোণ দুটির প্রত্যেকটি অপেক্ষা বৃহত্তর।

::: sol
::: fig চিত্র: $\angle ACD$ বহিঃস্থ; $\angle BAC$ ও $\angle ABC$ বিপরীত অন্তঃস্থ
<svg viewBox="0 0 390 205" width="320" class="anim">
<polygon points="120,35 50,170 230,170" class="fillA"/>
<text x="120" y="24" class="lbl" text-anchor="middle">A</text>
<text x="38" y="182" class="lbl" text-anchor="middle">B</text>
<text x="230" y="188" class="lbl" text-anchor="middle">C</text>
<line x1="230" y1="170" x2="350" y2="170" pathLength="1" class="draw s1 aux"/>
<text x="361" y="175" class="lbl s1" text-anchor="middle">D</text>
<path d="M 109 56.3 A 24 24 0 0 0 135.2 53.6" class="arc s2"/>
<path d="M 61 148.7 A 24 24 0 0 1 74 170" class="arc s2"/>
<path d="M 230 170 L 212.3 148.3 A 28 28 0 0 1 258 170 Z" class="fillB sB s3"/>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$-এর $BC$ বাহুকে $D$ পর্যন্ত বর্ধিত করায় বহিঃস্থ $\angle ACD$ উৎপন্ন হয়েছে। প্রমাণ করতে হবে যে, $\angle ACD>\angle BAC$ এবং $\angle ACD>\angle ABC$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle BAC+\angle ABC+\angle ACB=$ দুই সমকোণ | ত্রিভুজের তিন কোণের সমষ্টি (উপপাদ্য ৪) |
| ২. $\angle ACD+\angle ACB=$ দুই সমকোণ | $BCD$ সরলরেখা; রৈখিক যুগল কোণ |
| ৩. $\angle ACD+\angle ACB=\angle BAC+\angle ABC+\angle ACB$ | ধাপ ১ ও ২ থেকে |
| ৪. $\angle ACD=\angle BAC+\angle ABC$ | উভয়পক্ষ থেকে $\angle ACB$ বাদ দিয়ে |
| ৫. $\angle ACD>\angle BAC$ | $\angle ABC>0^\circ$; সমষ্টি তার অংশের চেয়ে বড় |
| ৬. $\angle ACD>\angle ABC$ | $\angle BAC>0^\circ$; একই যুক্তি |

অতএব বহিঃস্থ $\angle ACD$ বিপরীত অন্তঃস্থ কোণ দুটির প্রত্যেকটি অপেক্ষা বৃহত্তর। **(প্রমাণিত)**
:::
:::
