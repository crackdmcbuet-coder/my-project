::: q ২৫
বেগম রোকেয়া কলেজের ছাত্রীদের মধ্যে বিচিত্রা, সন্ধানী ও পূর্বাণী পত্রিকার পাঠ্যাভ্যাস সম্পর্কে পরিচালিত এক সমীক্ষায় দেখা গেল $60\%$ ছাত্রী বিচিত্রা, $50\%$ ছাত্রী সন্ধানী, $50\%$ ছাত্রী পূর্বাণী, $30\%$ ছাত্রী বিচিত্রা ও সন্ধানী, $30\%$ ছাত্রী বিচিত্রা ও পূর্বাণী, $20\%$ ছাত্রী সন্ধানী ও পূর্বাণী এবং $10\%$ ছাত্রী তিনটি পত্রিকাই পড়ে।

(ক) শতকরা কতজন ছাত্রী উক্ত পত্রিকা তিনটির কোনটিই পড়ে না?

(খ) শতকরা কতজন ছাত্রী উক্ত পত্রিকাগুলোর মধ্যে কেবল দুটি পড়ে?
:::
::: sol
মনে করি, মোট ছাত্রী $100$ জন, তাদের সেট $U$। বিচিত্রা, সন্ধানী ও পূর্বাণী পড়ে এমন ছাত্রীদের সেট যথাক্রমে $B$, $S$ ও $P$। তাহলে

$$\begin{aligned}
&n(U)=100,\quad n(B)=60,\quad n(S)=50,\quad n(P)=50\\
&n(B\cap S)=30,\quad n(B\cap P)=30,\quad n(S\cap P)=20\\
&n(B\cap S\cap P)=10
\end{aligned}$$

ভেনচিত্রটি **ভেতর থেকে বাইরের দিকে** পূরণ করি: আগে তিনটির সাধারণ অংশ, তারপর কেবল দুটির অংশ, শেষে কেবল একটির অংশ।

::: fig চিত্র: পত্রিকা পড়ার ভেনচিত্র (সবুজ অংশ = কেবল দুটি পত্রিকা)
<svg viewBox="0 0 380 330" width="350" class="anim">
<path d="M 190.0 199.8 A 90 90 0 0 1 190.0 50.2 A 90 90 0 0 1 190.0 199.8 Z" class="fillC s5"/>
<path d="M 100.2 205.7 A 90 90 0 0 1 229.8 130.9 A 90 90 0 0 1 100.2 205.7 Z" class="fillC s5"/>
<path d="M 150.2 130.9 A 90 90 0 0 1 279.8 205.7 A 90 90 0 0 1 150.2 130.9 Z" class="fillC s5"/>
<path d="M 190.0 199.8 A 90 90 0 0 0 229.8 130.9 A 90 90 0 0 0 150.2 130.9 A 90 90 0 0 0 190.0 199.8 Z" class="fillW s5"/>
<rect x="10" y="10" width="360" height="310"/>
<text x="355" y="30" class="lbl" text-anchor="middle">U</text>
<circle cx="140" cy="125.0" r="90" pathLength="1" class="draw s1"/>
<circle cx="240" cy="125.0" r="90" pathLength="1" class="draw s2"/>
<circle cx="190" cy="211.6" r="90" pathLength="1" class="draw s3"/>
<text x="66" y="48" class="lbl s1" text-anchor="middle">B</text>
<text x="66" y="26" class="bn small s1" text-anchor="middle">বিচিত্রা</text>
<text x="314" y="48" class="lbl s2" text-anchor="middle">S</text>
<text x="314" y="26" class="bn small s2" text-anchor="middle">সন্ধানী</text>
<text x="271" y="285" class="lbl s3" text-anchor="middle">P</text>
<text x="283" y="302" class="bn small s3" text-anchor="middle">পূর্বাণী</text>
<text x="96" y="105" class="num b s6" text-anchor="middle">10</text>
<text x="284" y="105" class="num b s6" text-anchor="middle">10</text>
<text x="190" y="267" class="num b s6" text-anchor="middle">10</text>
<text x="190" y="97" class="num b s5" text-anchor="middle">20</text>
<text x="136" y="190" class="num b s5" text-anchor="middle">20</text>
<text x="244" y="190" class="num b s5" text-anchor="middle">10</text>
<text x="190" y="159" class="num b s4" text-anchor="middle">10</text>
<text x="40" y="297" class="num b s7" text-anchor="middle">10</text>
</svg>
:::

**কেবল দুটি পত্রিকা পড়ে**

“বিচিত্রা ও সন্ধানী পড়ে” এমন $30$ জনের মধ্যে তিনটিই পড়ে এমন $10$ জনও আছে। তাই তিনটির অংশ বাদ দিতে হবে।

- কেবল বিচিত্রা ও সন্ধানী: $30-10=20$ জন
- কেবল বিচিত্রা ও পূর্বাণী: $30-10=20$ জন
- কেবল সন্ধানী ও পূর্বাণী: $20-10=10$ জন

**কেবল একটি পত্রিকা পড়ে**

- কেবল বিচিত্রা: $60-(20+20+10)=10$ জন
- কেবল সন্ধানী: $50-(20+10+10)=10$ জন
- কেবল পূর্বাণী: $50-(20+10+10)=10$ জন

**(ক)** ভেনচিত্রের সাতটি অংশ পরস্পর নিশ্ছেদ। তাই অন্তত একটি পত্রিকা পড়ে এমন ছাত্রীর সংখ্যা অংশগুলোর যোগফল:

$$\begin{aligned}
n(B\cup S\cup P)&=(10+10+10)+(20+20+10)+10\\
&=30+50+10\\
&=90
\end{aligned}$$

কোনোটিই পড়ে না এমন ছাত্রী

$$n(U)-n(B\cup S\cup P)=100-90=10 \text{ জন}$$

$\therefore$ $10\%$ ছাত্রী তিনটি পত্রিকার কোনোটিই পড়ে না।

**(খ)** কেবল দুটি পত্রিকা পড়ে এমন ছাত্রী

$$20+20+10=50 \text{ জন}$$

$\therefore$ $50\%$ ছাত্রী কেবল দুটি পত্রিকা পড়ে।

**মিলিয়ে দেখা:** তিন সেটের সূত্র দিয়েও একই ফল আসে।

$$\begin{aligned}
n(B\cup S\cup P)&=n(B)+n(S)+n(P)-n(B\cap S)-n(B\cap P)\\
&\quad-n(S\cap P)+n(B\cap S\cap P)\\
&=60+50+50-30-30-20+10=90
\end{aligned}$$

::: warn
$30+30+20=80$ লিখে (খ)-এর উত্তর $80\%$ দেওয়া ভুল। ওই যোগফলে তিনটি পত্রিকাই পড়া $10$ জন তিনবার গোনা হয়েছে, অথচ “কেবল দুটি”-র মধ্যে তারা একবারও পড়ে না: $80-3\times 10=50$।
:::

**উত্তর:** (ক) $10\%$; (খ) $50\%$
:::

::: q ২৬
$A=\{x : x\in R \text{ এবং } x^2-(a+b)x+ab=0\}$, $B=\{1,2\}$ এবং $C=\{2,4,5\}$।

(ক) $A$ সেটের উপাদানসমূহ নির্ণয় করো।

(খ) দেখাও যে, $P(B\cap C)=P(B)\cap P(C)$।

(গ) প্রমাণ করো যে, $A\times(B\cup C)=(A\times B)\cup(A\times C)$।
:::
::: sol
**(ক)** $A$ সেটের উপাদান হলো প্রদত্ত সমীকরণের বাস্তব মূলগুলো। এখানে $a$ ও $b$ বাস্তব সংখ্যা।

$$\begin{aligned}
x^2-(a+b)x+ab&=0\\
\text{বা, } x^2-ax-bx+ab&=0\\
\text{বা, } x(x-a)-b(x-a)&=0\\
\text{বা, } (x-a)(x-b)&=0
\end{aligned}$$

দুটি রাশির গুণফল শূন্য হলে অন্তত একটি শূন্য। তাই $x-a=0$ অথবা $x-b=0$, অর্থাৎ $x=a$ অথবা $x=b$।

$\therefore$ $A$ সেটের উপাদান $a$ ও $b$; অর্থাৎ $A=\{a,b\}$। ($a=b$ হলে উপাদান একটিই: $A=\{a\}$।)

**(খ)** কোনো সেটের শক্তি সেট হলো তার সব উপসেটের সেট।

*বামপক্ষ:* $B\cap C=\{1,2\}\cap\{2,4,5\}=\{2\}$

$$\therefore P(B\cap C)=\{\varnothing,\{2\}\}$$

*ডানপক্ষ:*

$$\begin{aligned}
P(B)&=\{\varnothing,\{1\},\{2\},\{1,2\}\}\\
P(C)&=\{\varnothing,\{2\},\{4\},\{5\},\{2,4\},\{2,5\},\{4,5\},\{2,4,5\}\}
\end{aligned}$$

এদের সাধারণ উপাদান কেবল $\varnothing$ ও $\{2\}$।

$$\therefore P(B)\cap P(C)=\{\varnothing,\{2\}\}$$

সুতরাং $P(B\cap C)=P(B)\cap P(C)$ (দেখানো হলো)

**(গ)** দুটি সেট সমান দেখাতে হলে দেখাতে হয়, প্রত্যেকটি অপরটির উপসেট।

**প্রথম অংশ:** মনে করি, $(x,y)\in A\times(B\cup C)$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $x\in A$ এবং $y\in B\cup C$ | কার্তেসীয় গুণজের সংজ্ঞা |
| ২. $x\in A$ এবং ($y\in B$ অথবা $y\in C$) | সংযোগের সংজ্ঞা |
| ৩. ($x\in A$ এবং $y\in B$) অথবা ($x\in A$ এবং $y\in C$) | $y$ যে সেটেই থাকুক, $x\in A$ সত্য |
| ৪. $(x,y)\in A\times B$ অথবা $(x,y)\in A\times C$ | কার্তেসীয় গুণজের সংজ্ঞা |
| ৫. $(x,y)\in(A\times B)\cup(A\times C)$ | সংযোগের সংজ্ঞা |

$$\therefore A\times(B\cup C)\subseteq(A\times B)\cup(A\times C)\qquad\cdots(1)$$

**দ্বিতীয় অংশ:** আবার মনে করি, $(x,y)\in(A\times B)\cup(A\times C)$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $(x,y)\in A\times B$ অথবা $(x,y)\in A\times C$ | সংযোগের সংজ্ঞা |
| ২. ($x\in A$ এবং $y\in B$) অথবা ($x\in A$ এবং $y\in C$) | কার্তেসীয় গুণজের সংজ্ঞা |
| ৩. $x\in A$ এবং ($y\in B$ অথবা $y\in C$) | দুই ক্ষেত্রেই $x\in A$ |
| ৪. $x\in A$ এবং $y\in B\cup C$ | সংযোগের সংজ্ঞা |
| ৫. $(x,y)\in A\times(B\cup C)$ | কার্তেসীয় গুণজের সংজ্ঞা |

$$\therefore (A\times B)\cup(A\times C)\subseteq A\times(B\cup C)\qquad\cdots(2)$$

সুতরাং (1) ও (2) থেকে পাই, $A\times(B\cup C)=(A\times B)\cup(A\times C)$ **(প্রমাণিত)**

**প্রদত্ত সেট দিয়ে মিলিয়ে দেখা:** $A=\{a,b\}$ এবং $B\cup C=\{1,2,4,5\}$, তাই

$$\begin{aligned}
A\times(B\cup C)&=\{(a,1),(a,2),(a,4),(a,5),\\
&\qquad(b,1),(b,2),(b,4),(b,5)\}\\
A\times B&=\{(a,1),(a,2),(b,1),(b,2)\}\\
A\times C&=\{(a,2),(a,4),(a,5),(b,2),(b,4),(b,5)\}
\end{aligned}$$

শেষ দুটি সেটের সংযোগ নিলে প্রথম সেটটিই পাওয়া যায়।

**উত্তর:** (ক) $A$ সেটের উপাদান $a$ ও $b$; (খ) দেখানো হলো; (গ) প্রমাণিত
:::

::: q ২৭
একটি শ্রেণির $100$ জন ছাত্রের মধ্যে $42$ জন ফুটবল, $46$ জন ক্রিকেট এবং $39$ জন দাবা খেলে। এদের মধ্যে $13$ জন ফুটবল ও ক্রিকেট, $14$ জন ক্রিকেট ও দাবা এবং $12$ জন ফুটবল ও দাবা খেলতে পারে। এছাড়া $7$ জন কোনো খেলায় পারদর্শী নয়।

(ক) উল্লিখিত তিনটি খেলায় পারদর্শী এমন ছাত্রদের সেট এবং কোনো খেলায় পারদর্শী নয় এমন ছাত্রদের সেট ভেনচিত্রে দেখাও।

(খ) কতজন ছাত্র উল্লিখিত তিনটি খেলায়ই পারদর্শী তা নির্ণয় করো।

(গ) কতজন ছাত্র কেবলমাত্র একটি খেলায় পারদর্শী? কতজন অন্তত দুটি খেলায় পারদর্শী?
:::
::: sol
মনে করি, শ্রেণির সব ছাত্রের সেট $U$ এবং ফুটবল, ক্রিকেট ও দাবা খেলে এমন ছাত্রদের সেট যথাক্রমে $F$, $C$ ও $D$। তাহলে

$$\begin{aligned}
&n(U)=100,\quad n(F)=42,\quad n(C)=46,\quad n(D)=39\\
&n(F\cap C)=13,\quad n(C\cap D)=14,\quad n(F\cap D)=12
\end{aligned}$$

**(ক)** তিনটি খেলায়ই পারদর্শী ছাত্রদের সেট $F\cap C\cap D$; এটি তিন বৃত্তের সাধারণ অংশ। কোনো খেলায় পারদর্শী নয় এমন ছাত্রদের সেট $(F\cup C\cup D)'$; এটি তিন বৃত্তের বাইরের অংশ, যেখানে $7$ জন আছে।

ধরি, $n(F\cap C\cap D)=x$।

::: fig চিত্র: সবুজ অংশ $F\cap C\cap D$, কমলা অংশ $(F\cup C\cup D)'$
<svg viewBox="0 0 380 330" width="350" class="anim">
<rect x="10" y="10" width="360" height="310" class="fillB s7"/>
<circle cx="140" cy="125.0" r="90" class="fillW"/>
<circle cx="240" cy="125.0" r="90" class="fillW"/>
<circle cx="190" cy="211.6" r="90" class="fillW"/>
<path d="M 190.0 199.8 A 90 90 0 0 0 229.8 130.9 A 90 90 0 0 0 150.2 130.9 A 90 90 0 0 0 190.0 199.8 Z" class="fillC s4"/>
<rect x="10" y="10" width="360" height="310"/>
<text x="355" y="30" class="lbl" text-anchor="middle">U</text>
<circle cx="140" cy="125.0" r="90" pathLength="1" class="draw s1"/>
<circle cx="240" cy="125.0" r="90" pathLength="1" class="draw s2"/>
<circle cx="190" cy="211.6" r="90" pathLength="1" class="draw s3"/>
<text x="66" y="48" class="lbl s1" text-anchor="middle">F</text>
<text x="66" y="26" class="bn small s1" text-anchor="middle">ফুটবল</text>
<text x="314" y="48" class="lbl s2" text-anchor="middle">C</text>
<text x="314" y="26" class="bn small s2" text-anchor="middle">ক্রিকেট</text>
<text x="271" y="285" class="lbl s3" text-anchor="middle">D</text>
<text x="283" y="302" class="bn small s3" text-anchor="middle">দাবা</text>
<text x="96" y="105" class="num s6" text-anchor="middle">17 + <tspan class="lbl">x</tspan></text>
<text x="284" y="105" class="num s6" text-anchor="middle">19 + <tspan class="lbl">x</tspan></text>
<text x="190" y="267" class="num s6" text-anchor="middle">13 + <tspan class="lbl">x</tspan></text>
<text x="190" y="97" class="num s5" text-anchor="middle">13 − <tspan class="lbl">x</tspan></text>
<text x="136" y="190" class="num s5" text-anchor="middle">12 − <tspan class="lbl">x</tspan></text>
<text x="244" y="190" class="num s5" text-anchor="middle">14 − <tspan class="lbl">x</tspan></text>
<text x="190" y="159" class="lbl s4" text-anchor="middle">x</text>
<text x="40" y="297" class="num b s7" text-anchor="middle">7</text>
</svg>
:::

চিত্রের অন্য অংশগুলো এভাবে পাওয়া যায়:

| অংশ | ছাত্রসংখ্যা |
|:---|:---|
| কেবল ফুটবল ও ক্রিকেট | $13-x$ |
| কেবল ক্রিকেট ও দাবা | $14-x$ |
| কেবল ফুটবল ও দাবা | $12-x$ |
| কেবল ফুটবল | $42-(13-x)-(12-x)-x=17+x$ |
| কেবল ক্রিকেট | $46-(13-x)-(14-x)-x=19+x$ |
| কেবল দাবা | $39-(14-x)-(12-x)-x=13+x$ |

**(খ)** অন্তত একটি খেলায় পারদর্শী ছাত্র

$$n(F\cup C\cup D)=100-7=93$$

বৃত্ত তিনটির ভেতরের সাতটি অংশ পরস্পর নিশ্ছেদ, তাই তাদের যোগফল $93$:

$$\begin{aligned}
&(17+x)+(19+x)+(13+x)\\
&\quad+(13-x)+(14-x)+(12-x)+x=93\\
&\text{বা, } (49+3x)+(39-3x)+x=93\\
&\text{বা, } 88+x=93\\
&\therefore x=5
\end{aligned}$$

$\therefore$ $5$ জন ছাত্র তিনটি খেলায়ই পারদর্শী।

**(গ)** $x=5$ বসিয়ে প্রতিটি অংশের সংখ্যা পাই।

::: fig চিত্র: প্রতিটি অংশের ছাত্রসংখ্যা (সবুজ অংশ = কেবল দুটি খেলা)
<svg viewBox="0 0 380 330" width="350" class="anim">
<path d="M 190.0 199.8 A 90 90 0 0 1 190.0 50.2 A 90 90 0 0 1 190.0 199.8 Z" class="fillC s5"/>
<path d="M 100.2 205.7 A 90 90 0 0 1 229.8 130.9 A 90 90 0 0 1 100.2 205.7 Z" class="fillC s5"/>
<path d="M 150.2 130.9 A 90 90 0 0 1 279.8 205.7 A 90 90 0 0 1 150.2 130.9 Z" class="fillC s5"/>
<path d="M 190.0 199.8 A 90 90 0 0 0 229.8 130.9 A 90 90 0 0 0 150.2 130.9 A 90 90 0 0 0 190.0 199.8 Z" class="fillW s5"/>
<rect x="10" y="10" width="360" height="310"/>
<text x="355" y="30" class="lbl" text-anchor="middle">U</text>
<circle cx="140" cy="125.0" r="90" pathLength="1" class="draw s1"/>
<circle cx="240" cy="125.0" r="90" pathLength="1" class="draw s2"/>
<circle cx="190" cy="211.6" r="90" pathLength="1" class="draw s3"/>
<text x="66" y="48" class="lbl s1" text-anchor="middle">F</text>
<text x="66" y="26" class="bn small s1" text-anchor="middle">ফুটবল</text>
<text x="314" y="48" class="lbl s2" text-anchor="middle">C</text>
<text x="314" y="26" class="bn small s2" text-anchor="middle">ক্রিকেট</text>
<text x="271" y="285" class="lbl s3" text-anchor="middle">D</text>
<text x="283" y="302" class="bn small s3" text-anchor="middle">দাবা</text>
<text x="96" y="105" class="num b s6" text-anchor="middle">22</text>
<text x="284" y="105" class="num b s6" text-anchor="middle">24</text>
<text x="190" y="267" class="num b s6" text-anchor="middle">18</text>
<text x="190" y="97" class="num b s5" text-anchor="middle">8</text>
<text x="136" y="190" class="num b s5" text-anchor="middle">7</text>
<text x="244" y="190" class="num b s5" text-anchor="middle">9</text>
<text x="190" y="159" class="num b s4" text-anchor="middle">5</text>
<text x="40" y="297" class="num b s7" text-anchor="middle">7</text>
</svg>
:::

- কেবল ফুটবল: $17+5=22$ জন
- কেবল ক্রিকেট: $19+5=24$ জন
- কেবল দাবা: $13+5=18$ জন

$\therefore$ কেবলমাত্র একটি খেলায় পারদর্শী $22+24+18=64$ জন।

“অন্তত দুটি” মানে দুটি বা তিনটি খেলা। কেবল দুটি খেলায় পারদর্শী

$$(13-5)+(14-5)+(12-5)=8+9+7=24 \text{ জন}$$

$\therefore$ অন্তত দুটি খেলায় পারদর্শী $24+5=29$ জন।

**মিলিয়ে দেখা:** একটি খেলা $64$ + অন্তত দুটি খেলা $29$ + কোনোটিই নয় $7$ = মোট $100$ জন।

**উত্তর:** (ক) ভেনচিত্রে দেখানো হলো; (খ) $5$ জন; (গ) কেবলমাত্র একটি খেলায় $64$ জন, অন্তত দুটি খেলায় $29$ জন
:::
