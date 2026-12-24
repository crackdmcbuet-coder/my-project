::: q ৭
একটি সমদ্বিবাহু ত্রিভুজের সমান সমান বাহুর দৈর্ঘ্য $10$ মিটার এবং ক্ষেত্রফল $48$ বর্গমিটার হলে, ভূমির দৈর্ঘ্য নির্ণয় করো।
:::
::: sol
ধরি, ভূমি $b$ মিটার। এখানে সমান বাহু $a=10$ মিটার।

সমদ্বিবাহু ত্রিভুজের ক্ষেত্রফলের সূত্র থেকে,
$$\begin{aligned}
\frac b4\sqrt{4a^2-b^2} &= 48 \\
\frac b4\sqrt{4\times10^2-b^2} &= 48 \\
b\sqrt{400-b^2} &= 192 \\
b^2(400-b^2) &= 36864 \qquad [\text{বর্গ করে}] \\
b^4-400b^2+36864 &= 0 \\
b^4-144b^2-256b^2+36864 &= 0 \\
b^2(b^2-144)-256(b^2-144) &= 0 \\
(b^2-144)(b^2-256) &= 0
\end{aligned}$$

হয় $b^2=144$, অর্থাৎ $b=12$; অথবা $b^2=256$, অর্থাৎ $b=16$। (দৈর্ঘ্য বলে ঋণাত্মক মান বাদ।)

**যাচাই:** দুটি মানই সম্ভব।

- $b=12$ হলে উচ্চতা $\sqrt{10^2-6^2}=8$, ক্ষেত্রফল $\dfrac12\times12\times8=48$
- $b=16$ হলে উচ্চতা $\sqrt{10^2-8^2}=6$, ক্ষেত্রফল $\dfrac12\times16\times6=48$

::: fig চিত্র: সমান বাহু $10$ মিটার ও ক্ষেত্রফল $48$ বর্গমিটার — এমন দুটি ত্রিভুজ
<svg viewBox="0 0 460 150" width="430">
<polygon points="45,115 177,115 111,27" class="fillA"/>
<line x1="111" y1="27" x2="111" y2="115" class="dash aux"/>
<path d="M111 105 h10 v10" class="thin"/>
<text x="70" y="66" class="num" text-anchor="end">10</text>
<text x="152" y="66" class="num">10</text>
<text x="106" y="90" class="num tA" text-anchor="end">8</text>
<text x="111" y="135" class="num" text-anchor="middle">12</text>
<polygon points="245,115 421,115 333,49" class="fillB"/>
<line x1="333" y1="49" x2="333" y2="115" class="dash aux"/>
<path d="M333 105 h10 v10" class="thin"/>
<text x="282" y="76" class="num" text-anchor="end">10</text>
<text x="384" y="76" class="num">10</text>
<text x="328" y="95" class="num tA" text-anchor="end">6</text>
<text x="333" y="135" class="num" text-anchor="middle">16</text>
</svg>
:::

**উত্তর:** ভূমির দৈর্ঘ্য $12$ মিটার বা $16$ মিটার।
:::

::: q ৮
একটি নির্দিষ্ট স্থান থেকে দুইটি রাস্তা পরস্পর $135^\circ$ কোণ করে দুই দিকে চলে গেছে। দুই জন লোক ঐ নির্দিষ্ট স্থান থেকে যথাক্রমে ঘণ্টায় $7$ কিলোমিটার ও ঘণ্টায় $5$ কিলোমিটার বেগে বিপরীত মুখে রওনা হলো। $4$ ঘণ্টা পর তাদের মধ্যে সরাসরি দূরত্ব নির্ণয় করো।
:::
::: sol
::: fig চিত্র: $A$ থেকে দুই রাস্তা $AB$ ও $AC$; $BA$ এর বর্ধিতাংশের উপর লম্ব $CD$
<svg viewBox="0 0 390 200" width="370" class="anim">
<line x1="40" y1="150" x2="236" y2="150" pathLength="1" class="draw s1"/>
<line x1="236" y1="150" x2="335" y2="51" pathLength="1" class="draw s2"/>
<path d="M214 150 A22 22 0 0 1 251.6 134.4" class="arc s2"/>
<line x1="236" y1="150" x2="335" y2="150" class="dash aux s3"/>
<line x1="335" y1="51" x2="335" y2="150" class="dash aux s3"/>
<path d="M325 150 v-10 h10" class="thin s3"/>
<path d="M266 150 A30 30 0 0 0 257.2 128.8" class="arc s4"/>
<line x1="40" y1="150" x2="335" y2="51" pathLength="1" class="hl draw s5"/>
<text x="236" y="170" class="lbl s1" text-anchor="middle">A</text>
<text x="28" y="155" class="lbl s1" text-anchor="middle">B</text>
<text x="342" y="42" class="lbl s2" text-anchor="middle">C</text>
<text x="347" y="166" class="lbl s3" text-anchor="middle">D</text>
<text x="138" y="170" class="num s1" text-anchor="middle">28 কিমি</text>
<text x="298" y="106" class="num s2">20</text>
<text x="222" y="122" class="num small s2" text-anchor="middle">135°</text>
<text x="272" y="142" class="num small s4">45°</text>
</svg>
:::

ধরি, $A$ নির্দিষ্ট স্থান। $4$ ঘণ্টা পর প্রথম জন $B$ বিন্দুতে এবং দ্বিতীয় জন $C$ বিন্দুতে পৌঁছায়। সরাসরি দূরত্ব $BC$ বের করতে হবে।

$AB=7\times4=28$ কিলোমিটার, $AC=5\times4=20$ কিলোমিটার, $\angle BAC=135^\circ$।

$C$ থেকে $BA$ এর বর্ধিতাংশের উপর $CD$ লম্ব আঁকি। তাহলে $\angle DAC=180^\circ-135^\circ=45^\circ$।

সমকোণী $\triangle ACD$ থেকে,
$$\begin{aligned}
\frac{CD}{AC} &= \sin45^\circ & \Rightarrow\ CD &= 20\times\frac{1}{\sqrt2}=10\sqrt2 \\
\frac{AD}{AC} &= \cos45^\circ & \Rightarrow\ AD &= 20\times\frac{1}{\sqrt2}=10\sqrt2
\end{aligned}$$

$\therefore BD=AB+AD=28+10\sqrt2$

সমকোণী $\triangle BCD$ থেকে,
$$\begin{aligned}
BC^2 &= BD^2+CD^2 \\
&= (28+10\sqrt2)^2+(10\sqrt2)^2 \\
&= 784+560\sqrt2+200+200 \\
&= 1184+560\sqrt2 \\
&\approx 1184+791.96=1975.96 \\
BC &\approx \sqrt{1975.96}\approx44.45
\end{aligned}$$

**উত্তর:** তাদের মধ্যে সরাসরি দূরত্ব $44.45$ কিলোমিটার (প্রায়)।

(পাঠ্যবইয়ের উত্তরমালায় $44.44$ দেওয়া আছে; আরও সূক্ষ্ম মান $44.4517\ldots$, তাই দুই দশমিক স্থান পর্যন্ত আসন্ন মান $44.45$।)
:::

::: q ৯
একটি সমবাহু ত্রিভুজের অভ্যন্তরস্থ একটি বিন্দু থেকে তিনটি বাহুর উপর অঙ্কিত লম্বের দৈর্ঘ্য যথাক্রমে $6$ সেমি, $7$ সেমি ও $8$ সেমি। ত্রিভুজটির বাহুর দৈর্ঘ্য ও ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
::: fig চিত্র: $P$ বিন্দুকে তিন শীর্ষের সাথে যোগ করলে $\triangle ABC$ তিনটি ত্রিভুজে ভাগ হয়
<svg viewBox="0 0 325 275" width="300" class="anim">
<polygon points="155.5,180 40,240 282.5,240" class="fillA s3"/>
<polygon points="155.5,180 40,240 161.2,30" class="fillB s4"/>
<polygon points="155.5,180 282.5,240 161.2,30" class="fillC s5"/>
<polygon points="40,240 282.5,240 161.2,30"/>
<circle cx="155.5" cy="180" r="2.5" class="dot s1"/>
<line x1="155.5" y1="180" x2="155.5" y2="240" class="hl s1"/>
<line x1="155.5" y1="180" x2="94.9" y2="145" class="hl s1"/>
<line x1="155.5" y1="180" x2="224.8" y2="140" class="hl s1"/>
<path d="M155.5 230 h10 v10" class="thin s1"/>
<path d="M99.9 136.3 L108.5 141.3 L103.5 150" class="thin s1"/>
<path d="M219.8 131.3 L211.1 136.3 L216.1 145" class="thin s1"/>
<line x1="155.5" y1="180" x2="161.2" y2="30" class="dash aux s2"/>
<line x1="155.5" y1="180" x2="40" y2="240" class="dash aux s2"/>
<line x1="155.5" y1="180" x2="282.5" y2="240" class="dash aux s2"/>
<text x="161" y="20" class="lbl" text-anchor="middle">A</text>
<text x="28" y="252" class="lbl" text-anchor="middle">B</text>
<text x="295" y="252" class="lbl" text-anchor="middle">C</text>
<text x="168" y="170" class="lbl s1" text-anchor="middle">P</text>
<text x="155" y="258" class="lbl s1" text-anchor="middle">D</text>
<text x="236" y="136" class="lbl s1" text-anchor="middle">E</text>
<text x="84" y="142" class="lbl s1" text-anchor="middle">F</text>
<text x="149" y="220" class="num s1" text-anchor="end">6</text>
<text x="128" y="156" class="num s1" text-anchor="middle">7</text>
<text x="196" y="174" class="num s1" text-anchor="middle">8</text>
</svg>
:::

ধরি, সমবাহু $\triangle ABC$ এর প্রত্যেক বাহু $a$ সেমি এবং অভ্যন্তরস্থ বিন্দু $P$। $BC$, $AB$ ও $CA$ বাহুর উপর লম্ব যথাক্রমে $PD=6$, $PF=7$ ও $PE=8$ সেমি। $P,A$; $P,B$ ও $P,C$ যোগ করি।

বড় ত্রিভুজের ক্ষেত্রফল তিনটি ছোট ত্রিভুজের ক্ষেত্রফলের যোগফল:
$$\begin{aligned}
\triangle ABC &= \triangle PBC+\triangle PAB+\triangle PCA \\
&= \frac12\cdot a\cdot6+\frac12\cdot a\cdot7+\frac12\cdot a\cdot8 \\
&= \frac12a(6+7+8)=\frac{21a}{2}
\end{aligned}$$

আবার, সমবাহু ত্রিভুজের ক্ষেত্রফল $=\dfrac{\sqrt3}{4}a^2$। সুতরাং
$$\begin{aligned}
\frac{\sqrt3}{4}a^2 &= \frac{21a}{2} \\
\frac{\sqrt3}{4}a &= \frac{21}{2} \qquad [\because a\neq0] \\
a &= \frac{21}{2}\times\frac{4}{\sqrt3}=\frac{42}{\sqrt3} \\
&= \frac{42\sqrt3}{3}=14\sqrt3\approx24.249
\end{aligned}$$

$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac{\sqrt3}{4}\times(14\sqrt3)^2 \\
&= \frac{\sqrt3}{4}\times588=147\sqrt3\approx254.611
\end{aligned}$$

**উত্তর:** বাহুর দৈর্ঘ্য $24.249$ সেমি (প্রায়) এবং ক্ষেত্রফল $254.611$ বর্গ সেমি (প্রায়)।
:::

::: tip
লক্ষ করো, লম্ব তিনটির যোগফল $6+7+8=21$ সেমি আসলে ত্রিভুজটির উচ্চতার সমান: $\dfrac{\sqrt3}{2}\times14\sqrt3=21$। সমবাহু ত্রিভুজের ভেতরের যেকোনো বিন্দুর জন্যই এটি সত্য।
:::

::: q ১০
একটি সমকোণী ত্রিভুজের লম্ব ভূমির $\dfrac{11}{12}$ অংশ থেকে $6$ সেমি কম এবং অতিভুজ ভূমির $\dfrac43$ অংশ থেকে $3$ সেমি কম।

(ক) ভূমি $x$ হলে ত্রিভুজটির ক্ষেত্রফল $x$ এর মাধ্যমে প্রকাশ করো।

(খ) ভূমির দৈর্ঘ্য নির্ণয় করো।

(গ) ত্রিভুজটির ভূমি $12$ সেমি হলে এর পরিসীমার সমান পরিসীমাবিশিষ্ট সমবাহু ত্রিভুজের ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
::: fig চিত্র: ভূমি $x$ এর মাধ্যমে তিন বাহু
<svg viewBox="0 0 400 190" width="350">
<polygon points="40,150 256,150 256,30" class="fillA"/>
<path d="M244 150 v-12 h12" class="thin"/>
<text x="148" y="172" class="lbl" text-anchor="middle">x</text>
<text x="266" y="95" class="num">(11/12)x − 6</text>
<text x="138" y="80" class="num" text-anchor="end">(4/3)x − 3</text>
</svg>
:::

**(ক)** ভূমি $x$ সেমি হলে লম্ব $=\left(\dfrac{11x}{12}-6\right)$ সেমি।
$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac12\times\text{ভূমি}\times\text{লম্ব} \\
&= \frac12\times x\times\left(\frac{11x}{12}-6\right) \\
&= \frac{11x^2}{24}-3x
\end{aligned}$$

**উত্তর:** $\left(\dfrac{11x^2}{24}-3x\right)$ বর্গ সেমি।

**(খ)** অতিভুজ $=\left(\dfrac{4x}{3}-3\right)$ সেমি। পিথাগোরাসের উপপাদ্য অনুসারে,
$$\begin{aligned}
x^2+\left(\frac{11x}{12}-6\right)^2 &= \left(\frac{4x}{3}-3\right)^2 \\
x^2+\frac{121x^2}{144}-11x+36 &= \frac{16x^2}{9}-8x+9
\end{aligned}$$

উভয়পক্ষকে $144$ দ্বারা গুণ করে,
$$\begin{aligned}
144x^2+121x^2-1584x+5184 &= 256x^2-1152x+1296 \\
265x^2-256x^2-1584x+1152x+5184-1296 &= 0 \\
9x^2-432x+3888 &= 0 \\
x^2-48x+432 &= 0 \qquad [9 \text{ দ্বারা ভাগ করে}] \\
x^2-12x-36x+432 &= 0 \\
x(x-12)-36(x-12) &= 0 \\
(x-12)(x-36) &= 0
\end{aligned}$$

$\therefore x=12$ অথবা $x=36$। দুটি মানই গ্রহণযোগ্য কি না দেখি:

| ভূমি $x$ | লম্ব $\dfrac{11x}{12}-6$ | অতিভুজ $\dfrac{4x}{3}-3$ | যাচাই |
|---|---|---|---|
| $12$ | $11-6=5$ | $16-3=13$ | $12^2+5^2=169=13^2$ |
| $36$ | $33-6=27$ | $48-3=45$ | $36^2+27^2=2025=45^2$ |

দুই ক্ষেত্রেই সব বাহু ধনাত্মক এবং ত্রিভুজটি সমকোণী, তাই দুটি মানই গ্রহণযোগ্য।

**উত্তর:** ভূমির দৈর্ঘ্য $12$ সেমি অথবা $36$ সেমি।

**(গ)** ভূমি $12$ সেমি হলে লম্ব $5$ সেমি ও অতিভুজ $13$ সেমি [(খ) থেকে]।

পরিসীমা $=12+5+13=30$ সেমি।

সমবাহু ত্রিভুজের পরিসীমাও $30$ সেমি, তাই এর প্রতি বাহু $a=\dfrac{30}{3}=10$ সেমি।
$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac{\sqrt3}{4}a^2 \\
&= \frac{\sqrt3}{4}\times10^2=25\sqrt3\approx43.30
\end{aligned}$$

**উত্তর:** $25\sqrt3$ বর্গ সেমি বা $43.30$ বর্গ সেমি (প্রায়)।
:::
