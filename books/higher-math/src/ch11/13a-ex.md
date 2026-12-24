## নমুনা প্রশ্ন

::: tip এই অংশে যা যা লাগবে
- **দূরত্ব:** $(x_1,y_1)$ ও $(x_2,y_2)$ এর দূরত্ব $\sqrt{(x_1-x_2)^2+(y_1-y_2)^2}$
- **ঢাল:** $m=\dfrac{y_1-y_2}{x_1-x_2}=\tan\theta$, যেখানে $\theta$ হলো $x$ অক্ষের ধনাত্মক দিকের সাথে রেখার কোণ
- **রেখার সমীকরণ:** $y=mx+c$ অথবা $y-y_1=m(x-x_1)$; $x$ অক্ষে $y=0$, $y$ অক্ষে $x=0$
- **ক্ষেত্রফল (পদ্ধতি ২):** শীর্ষগুলো ঘড়ির কাঁটার বিপরীত দিকে নিয়ে $\dfrac12\begin{vmatrix}x_1&x_2&x_3&x_1\\y_1&y_2&y_3&y_1\end{vmatrix}$
- **সমরেখ হওয়ার শর্ত:** তিন বিন্দুর ত্রিভুজের ক্ষেত্রফল $0$, অথবা জোড়ায় জোড়ায় ঢাল সমান
:::

### বহুনির্বাচনি প্রশ্ন

::: q ১
$x-2y-10=0$ এবং $2x+y-3=0$ রেখাদ্বয়ের ঢালদ্বয়ের গুণফল

(ক) $-2$  (খ) $2$  (গ) $1$  (ঘ) $-1$
:::

::: sol
দুটি সমীকরণকেই $y=mx+c$ আকারে সাজাই; তখন $x$ এর সহগই ঢাল।

$x-2y-10=0$ বা, $2y=x-10$ বা, $y=\dfrac12x-5$; ঢাল $m_1=\dfrac12$

$2x+y-3=0$ বা, $y=-2x+3$; ঢাল $m_2=-2$

$$m_1\times m_2=\frac12\times(-2)=-1$$

**উত্তর:** (ঘ)
:::

::: q ২
$A(-1,3)$ এবং $B(2,5)$ হলে $AB$ এর

($i$) দৈর্ঘ্য $\sqrt{13}$ একক

($ii$) ঢাল $\dfrac23$

($iii$) সমীকরণ $2x-3y=11$

নিচের কোনটি সঠিক?

(ক) $i,\ ii$  (খ) $i,\ iii$  (গ) $ii,\ iii$  (ঘ) $i,\ ii$ ও $iii$
:::

::: sol
($i$) $AB=\sqrt{(2+1)^2+(5-3)^2}=\sqrt{9+4}=\sqrt{13}$ একক — **সঠিক**।

($ii$) ঢাল $=\dfrac{5-3}{2-(-1)}=\dfrac23$ — **সঠিক**।

($iii$) $AB$ রেখার সমীকরণ:

$$\begin{aligned}
y-3&=\frac23(x+1)\\
3y-9&=2x+2\\
2x-3y&=-11
\end{aligned}$$

ডানপক্ষে $11$ নয়, $-11$ হবে। $A(-1,3)$ বসালেও দেখা যায় $2(-1)-3(3)=-11\neq 11$। তাই ($iii$) **ভুল**।

**উত্তর:** (ক)
:::

**নিচের তথ্যের আলোকে ৩ ও ৪ নং প্রশ্নের উত্তর দাও:** $P(6,-3)$ এবং $Q(-1,4)$ বিন্দুগামী রেখাটি $y$ অক্ষকে $R$ বিন্দুতে ছেদ করে।

::: q ৩
রেখাটি $x$ অক্ষের ধনাত্মক দিকের সাথে কত ডিগ্রি কোণ উৎপন্ন করে?

(ক) $30^\circ$  (খ) $45^\circ$  (গ) $90^\circ$  (ঘ) $135^\circ$
:::

::: sol
::: fig চিত্র: $P(6,-3)$ ও $Q(-1,4)$ বিন্দুগামী রেখা
<svg viewBox="0 0 356 300" width="356" class="anim">
<path d="M24 276V24M52 276V24M80 276V24M108 276V24M136 276V24M164 276V24M192 276V24M220 276V24M248 276V24M276 276V24M304 276V24M332 276V24M24 276H332M24 248H332M24 220H332M24 192H332M24 164H332M24 136H332M24 108H332M24 80H332M24 52H332M24 24H332" class="grid"/>
<line x1="12" y1="164" x2="344" y2="164" class="axis arrow2"/>
<line x1="108" y1="288" x2="108" y2="12" class="axis arrow2"/>
<text x="344" y="155" class="lbl" text-anchor="middle">X</text>
<text x="121" y="15" class="lbl" text-anchor="middle">Y</text>
<line x1="52" y1="24" x2="304" y2="276" pathLength="1" class="draw s3 sA thick"/>
<circle cx="276" cy="248" r="3" class="dot s1"/>
<text x="285" y="244" class="num b s1" text-anchor="start">P(6, −3)</text>
<circle cx="80" cy="52" r="3" class="dot s2"/>
<text x="72" y="66" class="num b s2" text-anchor="end">Q(−1, 4)</text>
<circle cx="108" cy="80" r="3" class="dot s5"/>
<text x="117" y="76" class="lbl s5" text-anchor="start">R</text>
<path d="M 216.0 164.0 A 24 24 0 0 0 175.0 147.0" pathLength="1" class="arc draw s4"/>
<text x="216" y="140" class="num s4" text-anchor="start">135°</text>
</svg>
:::

$PQ$ রেখার ঢাল, $m=\dfrac{4-(-3)}{-1-6}=\dfrac{7}{-7}=-1$

রেখাটি $\theta$ কোণ উৎপন্ন করলে $\tan\theta=-1$। ঢাল ঋণাত্মক, তাই $\theta$ স্থূলকোণ। আর $\tan45^\circ=1$ বলে

$$\theta=180^\circ-45^\circ=135^\circ$$

**উত্তর:** (ঘ)
:::

::: q ৪
$R$ বিন্দুর স্থানাঙ্ক কত?

(ক) $(0,3)$  (খ) $(0,-3)$  (গ) $(-3,0)$  (ঘ) $(3,0)$
:::

::: sol
৩ নং প্রশ্ন থেকে রেখার ঢাল $-1$। $Q(-1,4)$ বিন্দুগামী বলে সমীকরণ

$$\begin{aligned}
y-4&=-1(x+1)\\
y&=-x+3
\end{aligned}$$

$y$ অক্ষের উপর $x=0$; তখন $y=3$। অতএব $R$ এর স্থানাঙ্ক $(0,3)$।

**উত্তর:** (ক)
:::

### সৃজনশীল প্রশ্ন

::: q ৫
$A(-4,13)$, $B(8,8)$, $C(13,-4)$ এবং $D(1,1)$ একটি চতুর্ভুজের চারটি শীর্ষবিন্দু।

(ক) $BD$ রেখা $x$ অক্ষের সাথে কত ডিগ্রি কোণ উৎপন্ন করে তা নির্ণয় করো।

(খ) $ABCD$ চতুর্ভুজের প্রকৃতি নির্ণয় করো।

(গ) $ABCD$ চতুর্ভুজের যে অংশ $x$ অক্ষের সাথে ত্রিভুজ উৎপন্ন করে তার ক্ষেত্রফল নির্ণয় করো।
:::

::: sol
::: fig চিত্র: $ABCD$ চতুর্ভুজ ও $x$ অক্ষের নিচের $\triangle ECF$
<svg viewBox="0 0 405 405" width="405" class="anim">
<path d="M24 381V24M41 381V24M58 381V24M75 381V24M92 381V24M109 381V24M126 381V24M143 381V24M160 381V24M177 381V24M194 381V24M211 381V24M228 381V24M245 381V24M262 381V24M279 381V24M296 381V24M313 381V24M330 381V24M347 381V24M364 381V24M381 381V24M24 381H381M24 364H381M24 347H381M24 330H381M24 313H381M24 296H381M24 279H381M24 262H381M24 245H381M24 228H381M24 211H381M24 194H381M24 177H381M24 160H381M24 143H381M24 126H381M24 109H381M24 92H381M24 75H381M24 58H381M24 41H381M24 24H381" class="grid"/>
<polygon points="58,58 262,143 347,347 143,262" class="fillA nostroke s6"/>
<polygon points="183.8,279 347,347 318.7,279" class="fillB nostroke s8"/>
<line x1="12" y1="279" x2="393" y2="279" class="axis arrow2"/>
<line x1="126" y1="393" x2="126" y2="12" class="axis arrow2"/>
<text x="393" y="270" class="lbl" text-anchor="middle">X</text>
<text x="139" y="15" class="lbl" text-anchor="middle">Y</text>
<text x="41" y="293" class="num small" text-anchor="middle">−5</text>
<text x="296" y="293" class="num small" text-anchor="middle">10</text>
<text x="381" y="293" class="num small" text-anchor="middle">15</text>
<text x="121" y="368" class="num small" text-anchor="end">−5</text>
<text x="131" y="198" class="num small" text-anchor="start">5</text>
<text x="121" y="113" class="num small" text-anchor="end">10</text>
<text x="121" y="28" class="num small" text-anchor="end">15</text>
<line x1="58" y1="58" x2="262" y2="143" pathLength="1" class="draw s2 sA"/>
<line x1="262" y1="143" x2="347" y2="347" pathLength="1" class="draw s3 sA"/>
<line x1="347" y1="347" x2="143" y2="262" pathLength="1" class="draw s4 sA"/>
<line x1="143" y1="262" x2="58" y2="58" pathLength="1" class="draw s5 sA"/>
<line x1="262" y1="143" x2="143" y2="262" class="dash aux s7"/>
<circle cx="58" cy="58" r="3" class="dot s1"/>
<text x="58" y="48" class="num b s1" text-anchor="middle">A(−4, 13)</text>
<circle cx="262" cy="143" r="3" class="dot s1"/>
<text x="270" y="139" class="num b s1" text-anchor="start">B(8, 8)</text>
<circle cx="347" cy="347" r="3" class="dot s1"/>
<text x="347" y="365" class="num b s1" text-anchor="middle">C(13, −4)</text>
<circle cx="143" cy="262" r="3" class="dot s1"/>
<text x="157" y="264" class="num b s1" text-anchor="start">D(1, 1)</text>
<circle cx="183.8" cy="279" r="3" class="dot s8"/>
<text x="177.8" y="296" class="lbl s8" text-anchor="middle">E</text>
<circle cx="318.7" cy="279" r="3" class="dot s8"/>
<text x="326.7" y="272" class="lbl s8" text-anchor="start">F</text>
</svg>
:::

**(ক)** $B(8,8)$ ও $D(1,1)$ বিন্দুগামী রেখার ঢাল

$$m=\frac{8-1}{8-1}=\frac77=1$$

রেখাটি $x$ অক্ষের ধনাত্মক দিকের সাথে $\theta$ কোণ উৎপন্ন করলে $\tan\theta=1=\tan45^\circ$

$\therefore \theta=45^\circ$

**(খ)** দূরত্বের সূত্র দিয়ে চারটি বাহুর দৈর্ঘ্য বের করি।

$$\begin{aligned}
AB&=\sqrt{(8+4)^2+(8-13)^2}=\sqrt{144+25}=13\\
BC&=\sqrt{(13-8)^2+(-4-8)^2}=\sqrt{25+144}=13\\
CD&=\sqrt{(1-13)^2+(1+4)^2}=\sqrt{144+25}=13\\
DA&=\sqrt{(-4-1)^2+(13-1)^2}=\sqrt{25+144}=13
\end{aligned}$$

চারটি বাহুই সমান, তাই $ABCD$ হয় রম্বস, নয় বর্গ। কোনটি তা বুঝতে কর্ণ দুটি তুলনা করি।

$$\begin{aligned}
AC&=\sqrt{(13+4)^2+(-4-13)^2}=\sqrt{289+289}=17\sqrt2\\
BD&=\sqrt{(1-8)^2+(1-8)^2}=\sqrt{49+49}=7\sqrt2
\end{aligned}$$

কর্ণ দুটি অসমান $(AC\neq BD)$, তাই এটি বর্গ নয়। অতএব $ABCD$ একটি **রম্বস**।

**(গ)** $A$, $B$, $D$ এর $y$ স্থানাঙ্ক ধনাত্মক, কেবল $C(13,-4)$ এর $y$ স্থানাঙ্ক ঋণাত্মক। তাই $x$ অক্ষ চতুর্ভুজটির $C$ কোণাটি কেটে একটি ত্রিভুজ তৈরি করে। ধরি, $x$ অক্ষ $CD$ কে $E$ ও $BC$ কে $F$ বিন্দুতে ছেদ করে।

$CD$ রেখা: ঢাল $=\dfrac{-4-1}{13-1}=-\dfrac{5}{12}$, সমীকরণ $y-1=-\dfrac5{12}(x-1)$। $y=0$ বসিয়ে

$$\begin{aligned}
-1&=-\frac5{12}(x-1)\\
x-1&=\frac{12}5\\
x&=\frac{17}5
\end{aligned}$$

$\therefore E\left(\dfrac{17}5,0\right)$

$BC$ রেখা: ঢাল $=\dfrac{-4-8}{13-8}=-\dfrac{12}5$, সমীকরণ $y-8=-\dfrac{12}5(x-8)$। $y=0$ বসিয়ে

$$\begin{aligned}
-8&=-\frac{12}5(x-8)\\
x-8&=\frac{40}{12}=\frac{10}3\\
x&=\frac{34}3
\end{aligned}$$

$\therefore F\left(\dfrac{34}3,0\right)$

$\triangle ECF$ এর ভূমি $EF=\dfrac{34}3-\dfrac{17}5=\dfrac{170-51}{15}=\dfrac{119}{15}$ একক এবং উচ্চতা ($x$ অক্ষ থেকে $C$ এর দূরত্ব) $=4$ একক।

$$\triangle ECF=\frac12\times\frac{119}{15}\times4=\frac{238}{15}\text{ বর্গ একক}$$

**যাচাই (পদ্ধতি ২):** ঘড়ির কাঁটার বিপরীত ক্রম $E$, $C$, $F$ নিয়ে

$$\begin{aligned}
\frac12\begin{vmatrix}\frac{17}5&13&\frac{34}3&\frac{17}5\\0&-4&0&0\end{vmatrix}
&=\frac12\left\{-\frac{68}5-\left(-\frac{136}3\right)\right\}\\
&=\frac12\times\frac{476}{15}=\frac{238}{15}
\end{aligned}$$

**উত্তর:** (ক) $45^\circ$; (খ) রম্বস; (গ) $\dfrac{238}{15}$ বর্গ একক (প্রায় $15.87$ বর্গ একক)
:::
