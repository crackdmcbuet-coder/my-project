## ১১.৩ শীর্ষবিন্দুর স্থানাঙ্কের সাহায্যে ক্ষেত্রফল (পদ্ধতি ২): ত্রিভুজ, চতুর্ভুজ ও বহুভুজ

পদ্ধতি ১ এ আগে তিনটি বাহুর দৈর্ঘ্য, তারপর অর্ধপরিসীমা, তারপর বর্গমূল লাগে। শীর্ষগুলোর স্থানাঙ্ক জানা থাকলে এত ঘুরপথে যেতে হয় না। স্থানাঙ্কগুলো একটি ছকে সাজিয়ে শুধু গুণ, যোগ আর বিয়োগ করলেই ক্ষেত্রফল পাওয়া যায়। এটিই পদ্ধতি ২।

::: compare কখন কোন পদ্ধতি?
| বৈশিষ্ট্য | পদ্ধতি ১: বাহুর দৈর্ঘ্য | পদ্ধতি ২: শীর্ষের স্থানাঙ্ক |
|---|---|---|
| যা জানা দরকার | তিন বাহুর দৈর্ঘ্য | শীর্ষগুলোর স্থানাঙ্ক |
| সূত্র | $\sqrt{s(s-a)(s-b)(s-c)}$ | দুই সারির ছকের কোনাকুনি গুণ |
| হিসাব | বর্গমূল আসে, আসন্ন মান নিতে হতে পারে | বর্গমূল নেই, মান সঠিক |
| চতুর্ভুজ বা বহুভুজ | ত্রিভুজে ভাগ করে আলাদা হিসাব | একটি ছকেই পুরো কাজ |
| কোথায় সুবিধা | বাস্তব জমি: ফিতা দিয়ে বাহু মাপা যায়, কোণার স্থানাঙ্ক জানা থাকে না | ছক কাগজ বা অঙ্কে স্থানাঙ্ক দেওয়া থাকলে |
| যা খেয়াল রাখবে | $s$ হলো পরিসীমার অর্ধেক | শীর্ষ নিতে হবে ঘড়ির কাঁটার বিপরীত দিকে |
:::

### ত্রিভুজক্ষেত্রের সাধারণ সূত্র

::: concept “নিচের ছায়া” যোগ-বিয়োগ
$x$ অক্ষকে মেঝে ভাবো। ত্রিভুজের প্রতিটি বাহু থেকে মেঝে পর্যন্ত জায়গাটুকু একটি ট্রাপিজিয়াম। উপরের দুই বাহুর নিচের জায়গা যোগ করে নিচের বাহুর তলার জায়গা বাদ দিলে পড়ে থাকে শুধু ত্রিভুজটি।

$A(5,1),\ B(3,4),\ C(1,2)$ নিয়ে দেখো। এখানে $D(1,0),\ E(3,0),\ F(5,0)$ যথাক্রমে $C,\ B,\ A$ থেকে $x$ অক্ষের উপর লম্বের পাদবিন্দু।

::: fig চিত্র: দুই ট্রাপিজিয়ামের যোগফল থেকে তৃতীয়টি বাদ দিলে ত্রিভুজ
<svg viewBox="0 0 560 156" width="540" class="anim">
<polygon points="102,92 62,32 62,112 102,112" class="fillA sA s1"/>
<polygon points="102,92 62,32 22,72" class="thin dash s1"/>
<line x1="16" y1="112" x2="116" y2="112" class="axis s1"/>
<text x="111" y="89" class="lbl small s1" text-anchor="middle">A</text>
<text x="62" y="24" class="lbl small s1" text-anchor="middle">B</text>
<text x="15" y="66" class="lbl small s1" text-anchor="middle">C</text>
<text x="62" y="126" class="lbl small s1" text-anchor="middle">E</text>
<text x="102" y="126" class="lbl small s1" text-anchor="middle">F</text>
<text x="62" y="146" class="num b tA s1" text-anchor="middle">ABEF = 5</text>
<text x="134" y="80" class="num big b s2" text-anchor="middle">+</text>
<polygon points="202,32 162,72 162,112 202,112" class="fillC sC s2"/>
<polygon points="242,92 202,32 162,72" class="thin dash s2"/>
<line x1="156" y1="112" x2="256" y2="112" class="axis s2"/>
<text x="251" y="89" class="lbl small s2" text-anchor="middle">A</text>
<text x="202" y="24" class="lbl small s2" text-anchor="middle">B</text>
<text x="155" y="66" class="lbl small s2" text-anchor="middle">C</text>
<text x="162" y="126" class="lbl small s2" text-anchor="middle">D</text>
<text x="202" y="126" class="lbl small s2" text-anchor="middle">E</text>
<text x="202" y="146" class="num b tC s2" text-anchor="middle">BCDE = 6</text>
<text x="274" y="80" class="num big b s3" text-anchor="middle">−</text>
<polygon points="382,92 302,72 302,112 382,112" class="fillB sB s3"/>
<polygon points="382,92 342,32 302,72" class="thin dash s3"/>
<line x1="296" y1="112" x2="396" y2="112" class="axis s3"/>
<text x="391" y="89" class="lbl small s3" text-anchor="middle">A</text>
<text x="342" y="24" class="lbl small s3" text-anchor="middle">B</text>
<text x="295" y="66" class="lbl small s3" text-anchor="middle">C</text>
<text x="302" y="126" class="lbl small s3" text-anchor="middle">D</text>
<text x="382" y="126" class="lbl small s3" text-anchor="middle">F</text>
<text x="342" y="146" class="num b tB s3" text-anchor="middle">ACDF = 6</text>
<text x="414" y="80" class="num big b s4" text-anchor="middle">=</text>
<polygon points="522,92 482,32 442,72" class="fillD sD s4"/>
<polygon points="522,92 482,32 442,72" class="thin dash s4"/>
<line x1="436" y1="112" x2="536" y2="112" class="axis s4"/>
<text x="531" y="89" class="lbl small s4" text-anchor="middle">A</text>
<text x="482" y="24" class="lbl small s4" text-anchor="middle">B</text>
<text x="435" y="66" class="lbl small s4" text-anchor="middle">C</text>
<text x="482" y="146" class="num b tD s4" text-anchor="middle">△ABC = 5</text>
</svg>
:::

$$\begin{aligned}
ABEF&=\tfrac12(4+1)\times2=5,\quad BCDE=\tfrac12(2+4)\times2=6,\quad ACDF=\tfrac12(2+1)\times4=6\\
\triangle ABC&=5+6-6=5\ \text{বর্গ একক}
\end{aligned}$$
:::

এবার সংখ্যার জায়গায় অক্ষর বসিয়ে একই কাজ করলে সাধারণ সূত্র পাওয়া যায়।

::: fig চিত্র: $A,\ B,\ C$ ঘড়ির কাঁটার বিপরীত দিকে সাজানো; $D,\ E,\ F$ লম্বের পাদবিন্দু
<svg viewBox="0 0 448 310" width="460" class="anim">
<polygon points="368,195.2 249.2,62 69.2,155.6" class="fillA nostroke s5"/>
<line x1="18" y1="242" x2="430" y2="242" class="axis arrow2"/>
<line x1="134" y1="286" x2="134" y2="18" class="axis arrow2"/>
<text x="440" y="247" class="lbl" text-anchor="middle">X</text>
<text x="8" y="247" class="lbl" text-anchor="middle">X′</text>
<text x="134" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="134" y="301" class="lbl" text-anchor="middle">Y′</text>
<text x="129" y="258" class="lbl" text-anchor="end">O</text>
<circle cx="368" cy="195.2" r="3.2" class="dot s1"/>
<text x="376" y="191.2" class="lbl s1" text-anchor="start">A(x₁, y₁)</text>
<circle cx="249.2" cy="62" r="3.2" class="dot s1"/>
<text x="249.2" y="52" class="lbl s1" text-anchor="middle">B(x₂, y₂)</text>
<circle cx="69.2" cy="155.6" r="3.2" class="dot s1"/>
<text x="73.2" y="144.6" class="lbl s1" text-anchor="end">C(x₃, y₃)</text>
<line x1="368" y1="195.2" x2="249.2" y2="62" pathLength="1" class="draw s2 "/>
<line x1="249.2" y1="62" x2="69.2" y2="155.6" pathLength="1" class="draw s2 "/>
<line x1="69.2" y1="155.6" x2="368" y2="195.2" pathLength="1" class="draw s2 "/>
<line x1="69.2" y1="155.6" x2="69.2" y2="242" class="dash aux s3"/>
<text x="69.2" y="260" class="lbl s3" text-anchor="middle">D(x₃, <tspan class="num">0</tspan>)</text>
<path d="M69.2 233L78.2 233L78.2 242" class="thin s3"/>
<line x1="249.2" y1="62" x2="249.2" y2="242" class="dash aux s3"/>
<text x="249.2" y="260" class="lbl s3" text-anchor="middle">E(x₂, <tspan class="num">0</tspan>)</text>
<path d="M249.2 233L258.2 233L258.2 242" class="thin s3"/>
<line x1="368" y1="195.2" x2="368" y2="242" class="dash aux s3"/>
<text x="368" y="260" class="lbl s3" text-anchor="middle">F(x₁, <tspan class="num">0</tspan>)</text>
<path d="M368 233L377 233L377 242" class="thin s3"/>
<text x="63.2" y="202.4" class="lbl tA s4" text-anchor="end">y₃</text>
<text x="243.2" y="202.4" class="lbl tA s4" text-anchor="end">y₂</text>
<text x="375" y="223.4" class="lbl tA s4" text-anchor="start">y₁</text>
<text x="191.6" y="134" class="lbl b s5" text-anchor="middle">△ABC</text>
</svg>
:::

**ধরি,** $A(x_1,y_1),\ B(x_2,y_2),\ C(x_3,y_3)$ ত্রিভুজ $ABC$ এর তিনটি শীর্ষ এবং এরা ঘড়ির কাঁটার বিপরীত দিকে সাজানো।

**অঙ্কন:** $C,\ B,\ A$ থেকে $x$ অক্ষের উপর যথাক্রমে $CD,\ BE,\ AF$ লম্ব আঁকি। পাদবিন্দু তিনটি হলো $D(x_3,0)$, $E(x_2,0)$ ও $F(x_1,0)$।

**প্রতিপাদন:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AF=y_1,\ BE=y_2,\ CD=y_3$ | শীর্ষগুলোর কোটি |
| ২. $EF=x_1-x_2,\ DE=x_2-x_3,\ DF=x_1-x_3$ | $x$ অক্ষের উপর ভুজের অন্তর |
| ৩. $\triangle ABC+ACDF=ABEF+BCDE$ | দুই পাশই বহুভুজ $ABCDF$ এর ক্ষেত্রফল |
| ৪. $\triangle ABC=ABEF+BCDE-ACDF$ | ৩ থেকে পক্ষান্তর করে |

প্রতিটি ট্রাপিজিয়ামের ক্ষেত্রফল $=\dfrac12\times$ (সমান্তরাল বাহু দুইটির যোগফল) $\times$ (তাদের মধ্যবর্তী দূরত্ব)। তাই

$$\begin{aligned}
\triangle ABC&=\tfrac12(BE+AF)\cdot EF+\tfrac12(CD+BE)\cdot DE-\tfrac12(CD+AF)\cdot DF\\
&=\tfrac12\bigl[(y_2+y_1)(x_1-x_2)+(y_3+y_2)(x_2-x_3)-(y_3+y_1)(x_1-x_3)\bigr]
\end{aligned}$$

তিনটি গুণফল আলাদা করে ভাঙি:

$$\begin{aligned}
(y_2+y_1)(x_1-x_2)&=x_1y_2-x_2y_2+x_1y_1-x_2y_1\\
(y_3+y_2)(x_2-x_3)&=x_2y_3-x_3y_3+x_2y_2-x_3y_2\\
-(y_3+y_1)(x_1-x_3)&=-x_1y_3+x_3y_3-x_1y_1+x_3y_1
\end{aligned}$$

যোগ করলে $x_1y_1,\ x_2y_2,\ x_3y_3$ যুক্ত পদগুলো কেটে যায়। থাকে

$$\triangle ABC=\tfrac12\,(x_1y_2+x_2y_3+x_3y_1-x_2y_1-x_3y_2-x_1y_3)\ \text{বর্গ একক}$$

::: concept ত্রিভুজ $x$ অক্ষের নিচে নামলেও কি সূত্র চলে?
হ্যাঁ। পুরো ত্রিভুজকে $k$ একক উপরে তুললে ক্ষেত্রফল বদলায় না, আর প্রতিটি কোটি $y$ বদলে হয় $y+k$। সূত্রে তখন বাড়তি যোগ হয়
$$\tfrac12\,k\,(x_1+x_2+x_3-x_2-x_3-x_1)=0$$
তাই $k$ যথেষ্ট বড় নিয়ে ত্রিভুজটিকে অক্ষের উপরে তুলে নিলেও সূত্রের মান একই থাকে।

চিত্রে মাঝের শীর্ষ $B$ বাকি দুই শীর্ষের সংযোগ রেখা $CA$ এর উপরে আছে। মাঝের শীর্ষটি নিচে থাকলে দুই ট্রাপিজিয়ামের যোগফলই ছোট হয়, তখন বড় ট্রাপিজিয়াম থেকে ওই দুটি বাদ দিতে হয়। শীর্ষগুলো ঘড়ির কাঁটার বিপরীত দিকে নিলে তাতেও ঠিক একই সূত্র আসে।
:::

### মনে রাখার ছক: দুই সারি ও তীরচিহ্ন

ছয়টি পদ মুখস্থ করার দরকার নেই। উপরের সারিতে ভুজ, নিচের সারিতে কোটি লেখো, আর **শেষে প্রথম শীর্ষটি আবার** লেখো।

::: fig চিত্র: নীল ↘ গুণফল যোগ হবে, কমলা ↗ গুণফল বিয়োগ হবে
<svg viewBox="0 0 320 150" width="330" class="anim">
<path d="M14 14V108M306 14V108" class="thick"/>
<text x="46" y="32" class="lbl big" text-anchor="middle">x₁</text>
<text x="46" y="102" class="lbl big" text-anchor="middle">y₁</text>
<text x="122" y="32" class="lbl big" text-anchor="middle">x₂</text>
<text x="122" y="102" class="lbl big" text-anchor="middle">y₂</text>
<text x="198" y="32" class="lbl big" text-anchor="middle">x₃</text>
<text x="198" y="102" class="lbl big" text-anchor="middle">y₃</text>
<text x="274" y="32" class="lbl big tD" text-anchor="middle">x₁</text>
<text x="274" y="102" class="lbl big tD" text-anchor="middle">y₁</text>
<line x1="58" y1="40" x2="109" y2="84" class="arrow sA s1"/>
<line x1="58" y1="84" x2="109" y2="40" class="arrow sB s4"/>
<line x1="134" y1="40" x2="185" y2="84" class="arrow sA s2"/>
<line x1="134" y1="84" x2="185" y2="40" class="arrow sB s5"/>
<line x1="210" y1="40" x2="261" y2="84" class="arrow sA s3"/>
<line x1="210" y1="84" x2="261" y2="40" class="arrow sB s6"/>
<text x="150" y="138" class="bn tA b s1" text-anchor="end">↘ যোগ (+)</text>
<text x="170" y="138" class="bn tB b s4" text-anchor="start">↗ বিয়োগ (−)</text>
</svg>
:::

::: formula ত্রিভুজক্ষেত্রের ক্ষেত্রফল (স্থানাঙ্ক সূত্র)
$A(x_1,y_1),\ B(x_2,y_2),\ C(x_3,y_3)$ **ঘড়ির কাঁটার বিপরীত দিকে** নেওয়া হলে
$$\triangle ABC\ \text{এর ক্ষেত্রফল}=\frac12\begin{vmatrix}x_1&x_2&x_3&x_1\\y_1&y_2&y_3&y_1\end{vmatrix}\ \text{বর্গ একক}$$
$$=\frac12\bigl\{\underbrace{(x_1y_2+x_2y_3+x_3y_1)}_{↘\ \text{গুণফল}}-\underbrace{(x_2y_1+x_3y_2+x_1y_3)}_{↗\ \text{গুণফল}}\bigr\}\ \text{বর্গ একক}$$
ছকের দুই পাশের খাড়া দাগ এখানে শুধু একটি সংকেত: ↘ যোগ, ↗ বিয়োগ। এটি পরমমানের চিহ্ন নয়।
:::

::: steps পদ্ধতি ২ প্রয়োগের ধাপ
1. **খসড়া আঁকো:** বিন্দুগুলো মোটামুটি বসিয়ে কোনটি কোথায় দেখে নাও।
2. **ক্রম ঠিক করো:** যেকোনো শীর্ষ থেকে শুরু করে ঘড়ির কাঁটার বিপরীত দিকে এগোও।
3. **ছক লেখো:** উপরে ভুজ, নিচে কোটি; শেষে প্রথম শীর্ষটি আবার।
4. **দুই রকম গুণ করো:** ↘ গুণফলগুলোর যোগফল থেকে ↗ গুণফলগুলোর যোগফল বিয়োগ করো।
5. **অর্ধেক নাও:** $\dfrac12$ দিয়ে গুণ করে “বর্গ একক” লেখো।
:::

::: tip ঘড়ির কাঁটার বিপরীত দিক চেনার উপায়
কল্পনা করো, তুমি ত্রিভুজের কিনারা ধরে $A\to B\to C\to A$ হাঁটছ। ভিতরের অংশ সবসময় তোমার **বাম হাতের** দিকে থাকলে ক্রমটি ঘড়ির কাঁটার বিপরীত। ডান হাতের দিকে থাকলে ক্রমটি ঘড়ির কাঁটার দিকে।
:::

::: example উদাহরণ ১২
$A(2,3),\ B(5,6),\ C(-1,4)$ শীর্ষবিশিষ্ট $ABC$ ত্রিভুজের ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: $A\to B\to C\to A$ ঘড়ির কাঁটার বিপরীত দিকে
<svg viewBox="0 0 352 298" width="340" class="anim">
<polygon points="176,146 266,56 86,116" class="fillA nostroke s4"/>
<path d="M26 26V266M56 26V266M86 26V266M116 26V266M146 26V266M176 26V266M206 26V266M236 26V266M266 26V266M296 26V266M326 26V266M26 266H326M26 236H326M26 206H326M26 176H326M26 146H326M26 116H326M26 86H326M26 56H326M26 26H326" class="grid"/>
<line x1="18" y1="236" x2="334" y2="236" class="axis arrow2"/>
<line x1="116" y1="274" x2="116" y2="18" class="axis arrow2"/>
<text x="344" y="241" class="lbl" text-anchor="middle">X</text>
<text x="8" y="241" class="lbl" text-anchor="middle">X′</text>
<text x="116" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="116" y="289" class="lbl" text-anchor="middle">Y′</text>
<text x="146" y="249" class="num small" text-anchor="middle">1</text>
<text x="176" y="249" class="num small" text-anchor="middle">2</text>
<text x="206" y="249" class="num small" text-anchor="middle">3</text>
<text x="236" y="249" class="num small" text-anchor="middle">4</text>
<text x="266" y="249" class="num small" text-anchor="middle">5</text>
<text x="296" y="249" class="num small" text-anchor="middle">6</text>
<text x="111" y="210" class="num small" text-anchor="end">1</text>
<text x="111" y="180" class="num small" text-anchor="end">2</text>
<text x="111" y="150" class="num small" text-anchor="end">3</text>
<text x="111" y="90" class="num small" text-anchor="end">5</text>
<text x="111" y="60" class="num small" text-anchor="end">6</text>
<text x="111" y="250" class="lbl" text-anchor="end">O</text>
<circle cx="176" cy="146" r="3.2" class="dot s1"/>
<text x="183" y="161" class="num b  s1" text-anchor="start">A(2, 3)</text>
<circle cx="266" cy="56" r="3.2" class="dot s2"/>
<text x="273" y="49" class="num b  s2" text-anchor="start">B(5, 6)</text>
<circle cx="86" cy="116" r="3.2" class="dot s3"/>
<text x="88" y="106" class="num b  s3" text-anchor="end">C(−1, 4)</text>
<line x1="176" y1="146" x2="266" y2="56" pathLength="1" class="draw s4 sA arrow"/>
<line x1="266" y1="56" x2="86" y2="116" pathLength="1" class="draw s5 sA arrow"/>
<line x1="86" y1="116" x2="176" y2="146" pathLength="1" class="draw s6 sA arrow"/>
</svg>
:::

চিত্রে $A\to B\to C$ ক্রমটি ঘড়ির কাঁটার বিপরীত দিকে। তাই এই ক্রমেই ছক লিখি:
$$\triangle ABC=\frac12\begin{vmatrix}2&5&-1&2\\3&6&4&3\end{vmatrix}$$

| গুণের দিক | গুণফল | যোগফল |
|---|---|---|
| ↘ (যোগ) | $2\cdot6=12,\quad 5\cdot4=20,\quad (-1)\cdot3=-3$ | $29$ |
| ↗ (বিয়োগ) | $5\cdot3=15,\quad (-1)\cdot6=-6,\quad 2\cdot4=8$ | $17$ |

$$\triangle ABC=\frac12(29-17)=\frac12\times12=6\ \text{বর্গ একক}$$

**যাচাই (পদ্ধতি ১):** দূরত্ব সূত্রে $c^2=AB^2=18,\ a^2=BC^2=40,\ b^2=CA^2=10$। সূত্র $\sqrt{s(s-a)(s-b)(s-c)}$ কে ভেঙে লেখা যায় $\dfrac14\sqrt{4a^2c^2-(a^2+c^2-b^2)^2}$। এর মান
$$\frac14\sqrt{4\cdot40\cdot18-(40+18-10)^2}=\frac14\sqrt{2880-2304}=\frac{24}{4}=6$$

**উত্তর:** $6$ বর্গ একক
:::
:::

::: warn ক্রম উল্টো হলে ঋণাত্মক মান আসে
উদাহরণ ১২ এর একই ত্রিভুজ, কিন্তু ঘড়ির কাঁটার দিকে $A\to C\to B$ ক্রমে নিলে
$$\frac12\begin{vmatrix}2&-1&5&2\\3&4&6&3\end{vmatrix}=\frac12\{(8-6+15)-(-3+20+12)\}=\frac12(17-29)=-6$$
ক্ষেত্রফল কখনো ঋণাত্মক হয় না। তাই পাঠ্যবইয়ের নিয়ম হলো শীর্ষগুলো **অবশ্যই ঘড়ির কাঁটার বিপরীত দিকে** নিতে হবে। ঋণাত্মক মান পেলে বুঝবে ক্রম উল্টো হয়েছে; ক্রম শুধরে আবার লেখো। তখন সংখ্যাটি একই থাকে, শুধু চিহ্ন বদলে ধনাত্মক হয়।
:::

::: warn আরও তিনটি প্রচলিত ভুল
- শেষ কলামে প্রথম শীর্ষটি আবার না লেখা। তখন দুটি গুণফল বাদ পড়ে।
- ঋণাত্মক গুণফল বিয়োগের সময় চিহ্ন ভুল করা, যেমন $-(-6)$ কে $-6$ লেখা। আগে ↗ গুণফলগুলো বন্ধনীতে যোগ করে নাও।
- শেষে $\dfrac12$ দিয়ে গুণ করতে ভুলে যাওয়া।
:::

### ক্ষেত্রফল দেওয়া, স্থানাঙ্ক অজানা

অজানা শীর্ষটি কোথায় জানা না থাকলে ক্রম ঘড়ির কাঁটার দিকে না বিপরীতে, তা আগে বলা যায় না। তখন ছকের মান ধনাত্মক বা ঋণাত্মক দুটোই হতে পারে। তাই মানটির **পরমমান** নিয়ে দেওয়া ক্ষেত্রফলের সমান লিখি।

::: example উদাহরণ ১৩
$A(1,3),\ B(5,1),\ C(3,r)$ শীর্ষবিশিষ্ট ত্রিভুজের ক্ষেত্রফল $4$ বর্গ একক হলে $r$ এর সম্ভাব্য মানসমূহ নির্ণয় করো।

::: sol
$A,\ B,\ C$ ক্রমে ছকের মান
$$\begin{aligned}
\frac12\begin{vmatrix}1&5&3&1\\3&1&r&3\end{vmatrix}
&=\frac12\{(1+5r+9)-(15+3+r)\}\\
&=\frac12(4r-8)=2r-4
\end{aligned}$$
ক্ষেত্রফল $4$, তাই
$$\lvert 2r-4\rvert=4\quad\Rightarrow\quad 2r-4=4\ \text{ অথবা }\ 2r-4=-4$$
$$\therefore\ r=4\ \text{ অথবা }\ r=0$$

::: fig চিত্র: $C$ বিন্দু $AB$ এর উপরে ($r=4$) বা নিচে ($r=0$) থাকতে পারে
<svg viewBox="0 0 356 286" width="360" class="anim">
<polygon points="102,102 254,178 178,64" class="fillA nostroke s3"/>
<polygon points="102,102 254,178 178,216" class="fillB nostroke s5"/>
<path d="M26 26V254M64 26V254M102 26V254M140 26V254M178 26V254M216 26V254M254 26V254M292 26V254M330 26V254M26 254H330M26 216H330M26 178H330M26 140H330M26 102H330M26 64H330M26 26H330" class="grid"/>
<line x1="18" y1="216" x2="338" y2="216" class="axis arrow2"/>
<line x1="64" y1="262" x2="64" y2="18" class="axis arrow2"/>
<text x="348" y="221" class="lbl" text-anchor="middle">X</text>
<text x="8" y="221" class="lbl" text-anchor="middle">X′</text>
<text x="64" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="64" y="277" class="lbl" text-anchor="middle">Y′</text>
<text x="102" y="229" class="num small" text-anchor="middle">1</text>
<text x="140" y="229" class="num small" text-anchor="middle">2</text>
<text x="254" y="229" class="num small" text-anchor="middle">5</text>
<text x="292" y="229" class="num small" text-anchor="middle">6</text>
<text x="59" y="182" class="num small" text-anchor="end">1</text>
<text x="59" y="144" class="num small" text-anchor="end">2</text>
<text x="59" y="106" class="num small" text-anchor="end">3</text>
<text x="59" y="68" class="num small" text-anchor="end">4</text>
<text x="59" y="230" class="lbl" text-anchor="end">O</text>
<line x1="178" y1="26" x2="178" y2="254" class="dash thin s2"/>
<line x1="102" y1="102" x2="254" y2="178" pathLength="1" class="draw s1 thick"/>
<line x1="254" y1="178" x2="178" y2="64" pathLength="1" class="draw s3 sA"/>
<line x1="178" y1="64" x2="102" y2="102" pathLength="1" class="draw s3 sA"/>
<line x1="254" y1="178" x2="178" y2="216" pathLength="1" class="draw s5 sB"/>
<line x1="178" y1="216" x2="102" y2="102" pathLength="1" class="draw s5 sB"/>
<circle cx="102" cy="102" r="3.2" class="dot s1"/>
<text x="94" y="90" class="num b  s1" text-anchor="middle">A(1, 3)</text>
<circle cx="254" cy="178" r="3.2" class="dot s1"/>
<text x="262" y="182" class="num b  s1" text-anchor="start">B(5, 1)</text>
<circle cx="178" cy="64" r="3.2" class="dot s3"/>
<text x="186" y="59" class="num b tA s3" text-anchor="start">C(3, 4)</text>
<circle cx="178" cy="216" r="3.2" class="dot s5"/>
<text x="186" y="233" class="num b tB s5" text-anchor="start">C(3, 0)</text>
</svg>
:::

**যাচাই:** $AB$ রেখায় $x=3$ হলে $y=2$ (এটি $AB$ এর মধ্যবিন্দু)। $C$ সেখান থেকে খাড়াভাবে $\lvert r-2\rvert$ দূরে, আর $A$ ও $B$ এর ভুজের অন্তর $4$। তাই ক্ষেত্রফল $=\dfrac12\times\lvert r-2\rvert\times4=2\lvert r-2\rvert$। $r=0$ ও $r=4$ দুটিতেই এটি $4$।

**উত্তর:** $r=0,\ 4$
:::
:::

::: tip দুটি সহজ কৌশল
**একটি শীর্ষ মূলবিন্দুতে আনো।** সব বিন্দু থেকে একই শীর্ষ বিয়োগ করলে ক্ষেত্রফল বদলায় না। শীর্ষ $(0,0),\ (p,q),\ (u,v)$ হলে ক্ষেত্রফল $=\dfrac12\lvert pv-uq\rvert$। উদাহরণ ১২ এ $A$ বিয়োগ করলে $B$ হয় $(3,3)$, $C$ হয় $(-3,1)$; ক্ষেত্রফল $\dfrac12\lvert3\cdot1-(-3)\cdot3\rvert=6$।

**মান শূন্য হলে ত্রিভুজ হয় না।** $(-3,-3),\ (0,0),\ (3,3)$ এর ছকের মান $\dfrac12\{(0+0-9)-(0+0-9)\}=0$; বিন্দু তিনটি একই সরলরেখায় আছে।
:::
