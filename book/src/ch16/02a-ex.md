## অনুশীলনী ১৬.১

::: tip এই অনুশীলনীতে যা যা লাগবে
- **পিথাগোরাস:** সমকোণী ত্রিভুজে $\text{অতিভুজ}^2=\text{লম্ব}^2+\text{ভূমি}^2$
- **সাধারণ সূত্র:** ক্ষেত্রফল $=\dfrac12\times$ ভূমি $\times$ উচ্চতা
- **দুই বাহু ও অন্তর্ভুক্ত কোণ:** ক্ষেত্রফল $=\dfrac12ab\sin C$
- **তিন বাহু:** ক্ষেত্রফল $=\sqrt{s(s-a)(s-b)(s-c)}$, যেখানে অর্ধপরিসীমা $s=\dfrac{a+b+c}{2}$
- **সমবাহু (বাহু $a$):** ক্ষেত্রফল $=\dfrac{\sqrt3}{4}a^2$
- **সমদ্বিবাহু (সমান বাহু $a$, ভূমি $b$):** ক্ষেত্রফল $=\dfrac b4\sqrt{4a^2-b^2}$
:::

::: q ১
একটি সমকোণী ত্রিভুজের অতিভুজ $25$ মিটার। এর অপর বাহুদ্বয়ের একটি বাহু অপরটির $\dfrac34$ অংশ হলে, বাহু দুইটির দৈর্ঘ্য নির্ণয় করো।
:::
::: sol
::: fig চিত্র: অতিভুজ $25$ মিটার, অপর দুই বাহু $x$ ও $\dfrac{3x}{4}$
<svg viewBox="0 0 300 215" width="270">
<polygon points="40,180 240,180 240,30" class="fillA"/>
<path d="M228 180 v-12 h12" class="thin"/>
<text x="140" y="200" class="lbl" text-anchor="middle">x</text>
<text x="250" y="110" class="num">3x/4</text>
<text x="128" y="96" class="num" text-anchor="end">25 মি</text>
</svg>
:::

ধরি, একটি বাহু $x$ মিটার। তাহলে অপর বাহুটি $\dfrac{3x}{4}$ মিটার।

পিথাগোরাসের উপপাদ্য অনুসারে,
$$\begin{aligned}
x^2+\left(\frac{3x}{4}\right)^2 &= 25^2 \\
x^2+\frac{9x^2}{16} &= 625 \\
\frac{25x^2}{16} &= 625 \\
x^2 &= \frac{625\times16}{25}=400 \\
x &= 20 \qquad [\text{দৈর্ঘ্য ধনাত্মক}]
\end{aligned}$$

অপর বাহু $=\dfrac34\times20=15$ মিটার।

**যাচাই:** $20^2+15^2=400+225=625=25^2$

**উত্তর:** বাহু দুইটির দৈর্ঘ্য $20$ মিটার ও $15$ মিটার।
:::

::: q ২
$20$ মিটার লম্বা একটি মই দেওয়ালের সাথে খাড়াভাবে আছে। মইটির গোড়া দেওয়াল থেকে কত দূরে সরালে ওপরের প্রান্ত $4$ মিটার নিচে নামবে?
:::
::: sol
::: fig চিত্র: মইয়ের প্রথম অবস্থান $AC$ (ড্যাশ রেখা), পরের অবস্থান $BD$
<svg viewBox="0 0 300 262" width="290" class="anim">
<rect x="44" y="20" width="12" height="210" class="fillC"/>
<line x1="30" y1="230" x2="280" y2="230"/>
<line x1="60" y1="30" x2="60" y2="230" class="dash aux s1"/>
<circle cx="60" cy="30" r="2.5" class="dot s1"/>
<circle cx="60" cy="230" r="2.5" class="dot s1"/>
<text x="74" y="30" class="lbl s1" text-anchor="middle">A</text>
<text x="60" y="250" class="lbl s1" text-anchor="middle">C</text>
<circle cx="60" cy="70" r="2.5" class="dot s2"/>
<text x="76" y="72" class="lbl s2" text-anchor="middle">B</text>
<text x="38" y="54" class="num s2" text-anchor="end">4 মি</text>
<line x1="60" y1="70" x2="180" y2="230" pathLength="1" class="thick hl draw s3"/>
<circle cx="180" cy="230" r="2.5" class="dot s3"/>
<text x="180" y="250" class="lbl s3" text-anchor="middle">D</text>
<text x="132" y="144" class="num s3">20 মি</text>
<path d="M60 218 h12 v12" class="thin s4"/>
<text x="38" y="155" class="num s4" text-anchor="end">16 মি</text>
<text x="120" y="250" class="num s4" text-anchor="middle">x মি</text>
</svg>
:::

মইটি প্রথমে খাড়া ছিল, তাই $AC=20$ মিটার। গোড়া $C$ থেকে $D$ বিন্দুতে সরালে ওপরের প্রান্ত $A$ থেকে $B$ বিন্দুতে নামে, যেখানে $AB=4$ মিটার।

$\therefore BC=AC-AB=20-4=16$ মিটার। মইয়ের দৈর্ঘ্য বদলায় না, তাই $BD=20$ মিটার।

ধরি, $CD=x$ মিটার। সমকোণী $\triangle BCD$-এ অতিভুজ $BD$। সুতরাং
$$\begin{aligned}
CD^2+BC^2 &= BD^2 \\
x^2+16^2 &= 20^2 \\
x^2 &= 400-256=144 \\
x &= 12
\end{aligned}$$

**উত্তর:** মইটির গোড়া দেওয়াল থেকে $12$ মিটার দূরে সরাতে হবে।
:::

::: q ৩
একটি সমদ্বিবাহু ত্রিভুজের পরিসীমা $16$ মিটার। এর সমান সমান বাহুর দৈর্ঘ্য ভূমির $\dfrac56$ অংশ হলে, ত্রিভুজটির ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
::: fig চিত্র: ভূমি $x$, প্রতিটি সমান বাহু $\dfrac{5x}{6}$
<svg viewBox="0 0 280 185" width="260">
<polygon points="50,150 230,150 140,30" class="fillA"/>
<line x1="91" y1="86" x2="99" y2="94" class="thin"/>
<line x1="189" y1="86" x2="181" y2="94" class="thin"/>
<text x="82" y="84" class="num" text-anchor="end">5x/6</text>
<text x="198" y="84" class="num">5x/6</text>
<text x="140" y="170" class="lbl" text-anchor="middle">x</text>
</svg>
:::

ধরি, ভূমি $x$ মিটার। তাহলে সমান বাহু দুইটির প্রতিটি $\dfrac{5x}{6}$ মিটার।

প্রশ্নমতে,
$$\begin{aligned}
x+\frac{5x}{6}+\frac{5x}{6} &= 16 \\
\frac{6x+5x+5x}{6} &= 16 \\
16x &= 96 \\
x &= 6
\end{aligned}$$

$\therefore$ ভূমি $b=6$ মিটার এবং সমান বাহু $a=\dfrac56\times6=5$ মিটার।

সমদ্বিবাহু ত্রিভুজের ক্ষেত্রফলের সূত্র থেকে,
$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac b4\sqrt{4a^2-b^2} \\
&= \frac64\sqrt{4\times5^2-6^2} \\
&= \frac64\sqrt{100-36} \\
&= \frac64\times8=12
\end{aligned}$$

**উত্তর:** ত্রিভুজটির ক্ষেত্রফল $12$ বর্গমিটার।
:::

::: q ৪
একটি ত্রিভুজের দুইটি বাহুর দৈর্ঘ্য $25$ সেমি, $27$ সেমি এবং পরিসীমা $84$ সেমি। ত্রিভুজটির ক্ষেত্রফল নির্ণয় করো।
:::
::: sol
::: fig চিত্র: দুই বাহু $25$ ও $27$ সেমি, তৃতীয় বাহু পরিসীমা থেকে পাওয়া যায়
<svg viewBox="0 0 330 230" width="280">
<polygon points="37,194 293,194 152,30.4" class="fillA"/>
<text x="84" y="108" class="num" text-anchor="end">25 সেমি</text>
<text x="234" y="108" class="num">27 সেমি</text>
<text x="165" y="215" class="num" text-anchor="middle">32 সেমি</text>
</svg>
:::

তৃতীয় বাহু $=84-(25+27)=84-52=32$ সেমি।

অর্ধপরিসীমা $s=\dfrac{84}{2}=42$ সেমি।

ধরি, $a=25$, $b=27$, $c=32$। তিন বাহু জানা থাকলে,
$$\begin{aligned}
\text{ক্ষেত্রফল} &= \sqrt{s(s-a)(s-b)(s-c)} \\
&= \sqrt{42(42-25)(42-27)(42-32)} \\
&= \sqrt{42\times17\times15\times10} \\
&= \sqrt{107100} \\
&\approx 327.26
\end{aligned}$$

**উত্তর:** ত্রিভুজটির ক্ষেত্রফল $327.26$ বর্গ সেমি (প্রায়)।
:::

::: q ৫
একটি সমবাহু ত্রিভুজের প্রত্যেক বাহুর দৈর্ঘ্য $2$ মিটার বাড়ালে এর ক্ষেত্রফল $6\sqrt3$ বর্গমিটার বেড়ে যায়। ত্রিভুজটির বাহুর দৈর্ঘ্য নির্ণয় করো।
:::
::: sol
::: fig চিত্র: ভেতরের ত্রিভুজের বাহু $a$, বড় ত্রিভুজের বাহু $a+2$; কমলা অংশটুকু $6\sqrt3$ বর্গমিটার
<svg viewBox="0 0 300 262" width="270" class="anim">
<polygon points="45,205 255,205 150,23.1" class="fillB s2"/>
<polygon points="45,205 195,205 120,75.1" class="fillW"/>
<polygon points="45,205 195,205 120,75.1" class="fillA"/>
<text x="120" y="223" class="lbl" text-anchor="middle">a</text>
<line x1="45" y1="234" x2="255" y2="234" class="thin arrow2 s2"/>
<text x="150" y="252" class="num s2" text-anchor="middle">a + 2</text>
<text x="225" y="223" class="num s2" text-anchor="middle">2</text>
</svg>
:::

ধরি, সমবাহু ত্রিভুজের প্রত্যেক বাহু $a$ মিটার। এর ক্ষেত্রফল $\dfrac{\sqrt3}{4}a^2$ বর্গমিটার।

বাহু $2$ মিটার বাড়ালে ক্ষেত্রফল হয় $\dfrac{\sqrt3}{4}(a+2)^2$ বর্গমিটার।

প্রশ্নমতে,
$$\begin{aligned}
\frac{\sqrt3}{4}(a+2)^2-\frac{\sqrt3}{4}a^2 &= 6\sqrt3 \\
(a+2)^2-a^2 &= 24 \qquad \left[\text{উভয়পক্ষকে } \tfrac{4}{\sqrt3} \text{ দ্বারা গুণ করে}\right] \\
a^2+4a+4-a^2 &= 24 \\
4a &= 20 \\
a &= 5
\end{aligned}$$

**উত্তর:** ত্রিভুজটির বাহুর দৈর্ঘ্য $5$ মিটার।
:::

::: q ৬
একটি ত্রিভুজের দুই বাহুর দৈর্ঘ্য যথাক্রমে $26$ মিটার, $28$ মিটার এবং ক্ষেত্রফল $182$ বর্গমিটার হলে, বাহুদ্বয়ের অন্তর্ভুক্ত কোণ নির্ণয় করো।
:::
::: sol
ধরি, $a=26$ মিটার, $b=28$ মিটার এবং এদের অন্তর্ভুক্ত কোণ $\theta$।

আমরা জানি, ক্ষেত্রফল $=\dfrac12ab\sin\theta$। প্রশ্নমতে,
$$\begin{aligned}
\frac12\times26\times28\times\sin\theta &= 182 \\
364\sin\theta &= 182 \\
\sin\theta &= \frac{182}{364}=\frac12 \\
\sin\theta &= \sin30^\circ \\
\theta &= 30^\circ \qquad [\theta \text{ সূক্ষ্মকোণ হলে}]
\end{aligned}$$

আবার $\sin150^\circ=\sin(180^\circ-30^\circ)=\sin30^\circ=\dfrac12$। ত্রিভুজের কোণ স্থূলকোণও হতে পারে, তাই $\theta=150^\circ$ হলেও ক্ষেত্রফল $182$ বর্গমিটার হয়।

::: fig চিত্র: একই দুই বাহু, একই উচ্চতা — অন্তর্ভুক্ত কোণ $30^\circ$ অথবা $150^\circ$
<svg viewBox="0 0 500 135" width="470">
<polygon points="30,95 170,95 142.6,30" class="fillA"/>
<path d="M60 95 A30 30 0 0 0 56 80" class="arc"/>
<text x="66" y="90" class="num small">30°</text>
<text x="100" y="114" class="num" text-anchor="middle">28 মি</text>
<text x="78" y="56" class="num" text-anchor="end">26 মি</text>
<polygon points="332.6,95 472.6,95 220,30" class="fillB"/>
<path d="M344.6 95 A12 12 0 0 0 322.2 89" class="arc"/>
<text x="340" y="79" class="num small" text-anchor="middle">150°</text>
<text x="402" y="114" class="num" text-anchor="middle">28 মি</text>
<text x="264" y="78" class="num" text-anchor="end">26 মি</text>
</svg>
:::

**উত্তর:** অন্তর্ভুক্ত কোণ $30^\circ$ (কোণটি স্থূলকোণ হলে $150^\circ$)।

(পাঠ্যবইয়ের উত্তরমালায় শুধু সূক্ষ্মকোণ $30^\circ$ দেওয়া আছে।)
:::
