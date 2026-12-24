### সার্বিক ফাংশন (Onto Function)

::: concept কোনো চেয়ার খালি নেই
অতিথিদের সেট $A$, চেয়ারের সেট $B$; প্রত্যেক অতিথি একটি চেয়ারে বসে। সব চেয়ারে কেউ না কেউ বসলে, একটিও খালি না থাকলে, "অতিথি $\to$ চেয়ার" ফাংশনটি *সার্বিক*। একটি চেয়ারও খালি থাকলে সার্বিক নয়।

এক চেয়ারে দুজন বসলেও সার্বিক হতে বাধা নেই। সেটি এক-এক হওয়ার প্রশ্ন, সার্বিক হওয়ার নয়।
:::

$A=\{1,2,3\}$, $B=\{5,7,9\}$ এবং $1\to5,\ 2\to7,\ 3\to9$ হলে $B$ এর প্রত্যেক উপাদান $A$ এর কোনো না কোনো উপাদানের প্রতিবিম্ব। তাই $f$ সার্বিক। $B$ তে বাড়তি একটি $11$ থাকলে সেটিতে কোনো তীর পৌঁছাত না, তখন $f$ আর সার্বিক হতো না।

::: fig চিত্র: বাঁয়ে $B$ এর সবাই তীর পেয়েছে (সার্বিক); ডানে $11$ বাদ পড়েছে (সার্বিক নয়)
<svg viewBox="0 0 440 200" width="430" class="anim">
<ellipse cx="48" cy="96" rx="26" ry="51" class="fillA sA s1"/>
<ellipse cx="172" cy="96" rx="26" ry="51" class="fillC sC s1"/>
<text x="48" y="37" class="lbl s1" text-anchor="middle">A</text>
<text x="172" y="37" class="lbl s1" text-anchor="middle">B</text>
<text x="110" y="37" class="lbl s1" text-anchor="middle">f</text>
<text x="48" y="75" class="num s1" text-anchor="middle">1</text>
<text x="48" y="101" class="num s1" text-anchor="middle">2</text>
<text x="48" y="127" class="num s1" text-anchor="middle">3</text>
<text x="172" y="75" class="num s1" text-anchor="middle">5</text>
<text x="172" y="101" class="num s1" text-anchor="middle">7</text>
<text x="172" y="127" class="num s1" text-anchor="middle">9</text>
<line x1="61" y1="70" x2="157" y2="70" class="arrow aux s2"/>
<line x1="61" y1="96" x2="157" y2="96" class="arrow aux s3"/>
<line x1="61" y1="122" x2="157" y2="122" class="arrow aux s4"/>
<text x="110" y="169" class="bn tC b s5" text-anchor="middle">সার্বিক</text>
<ellipse cx="268" cy="96" rx="26" ry="64" class="fillA sA s6"/>
<ellipse cx="392" cy="96" rx="26" ry="64" class="fillC sC s6"/>
<text x="268" y="24" class="lbl s6" text-anchor="middle">A</text>
<text x="392" y="24" class="lbl s6" text-anchor="middle">B</text>
<text x="330" y="24" class="lbl s6" text-anchor="middle">f</text>
<text x="268" y="75" class="num s6" text-anchor="middle">1</text>
<text x="268" y="101" class="num s6" text-anchor="middle">2</text>
<text x="268" y="127" class="num s6" text-anchor="middle">3</text>
<text x="392" y="62" class="num s6" text-anchor="middle">5</text>
<text x="392" y="88" class="num s6" text-anchor="middle">7</text>
<text x="392" y="114" class="num s6" text-anchor="middle">9</text>
<text x="392" y="140" class="num tB b s6" text-anchor="middle">11</text>
<line x1="281" y1="70" x2="377" y2="57" class="arrow aux s7"/>
<line x1="281" y1="96" x2="377" y2="83" class="arrow aux s8"/>
<line x1="281" y1="122" x2="377" y2="109" class="arrow aux s9"/>
<text x="330" y="182" class="bn tB b s10" text-anchor="middle">সার্বিক নয়</text>
</svg>
:::

::: formula সংজ্ঞা ১১: সার্বিক ফাংশন (onto function)
$f:A\to B$ কে সার্বিক ফাংশন বলে, যদি প্রত্যেক $b\in B$ এর জন্য এমন একটি $a\in A$ পাওয়া যায় যেন $f(a)=b$ হয়। অর্থাৎ

$$B=\text{রেঞ্জ } f$$

(কোডোমেন আর রেঞ্জ একই সেট।)
:::

::: steps সার্বিক কি না যাচাইয়ের ধাপ
1. **$y$ ধরো:** কোডোমেন $B$ এর যেকোনো সদস্য $y$ নাও।
2. **$x$ বের করো:** $f(x)=y$ সমাধান করো।
3. **$x$ কে পরীক্ষা করো:** সব $y\in B$ এর জন্য $x$ কি ডোমেন $A$ তে আছে? থাকলে সার্বিক।
4. **না হলে উদাহরণ দাও:** এমন একটি $y\in B$ দেখাও যার জন্য কোনো $x\in A$ নেই।
:::

::: example অতিরিক্ত উদাহরণ: একই সূত্র, ভিন্ন সিদ্ধান্ত
নিচের ফাংশনগুলো সার্বিক কি না নির্ণয় করো।

(১) $f:\mathbb{R}\to\mathbb{R},\ f(x)=2x-3$  
(২) $g:\mathbb{R}\to\mathbb{R},\ g(x)=x^2$  
(৩) $h:\mathbb{R}\to\{y\in\mathbb{R}:y\geq0\},\ h(x)=x^2$

::: sol
**(১)** যেকোনো $y\in\mathbb{R}$ নিই। $2x-3=y$ হলে $x=\dfrac{y+3}{2}$, যা সবসময় বাস্তব সংখ্যা। আর $f\left(\dfrac{y+3}{2}\right)=(y+3)-3=y$। তাই $f$ সার্বিক।

**(২)** $y=-1$ কোডোমেন $\mathbb{R}$ এর সদস্য, কিন্তু কোনো বাস্তব $x$ এর জন্য $x^2=-1$ হয় না। তাই $g$ সার্বিক নয়।

**(৩)** এবার $y\geq0$। $x=\sqrt{y}$ নিলে $x\in\mathbb{R}$ এবং $h(x)=(\sqrt{y})^2=y$। তাই $h$ সার্বিক।

**উত্তর:** (১) সার্বিক&emsp; (২) সার্বিক নয়&emsp; (৩) সার্বিক
:::
:::

::: warn
সার্বিক হওয়া **কোডোমেনের** উপর নির্ভর করে। (২) ও (৩) এ সূত্র ও ডোমেন একই, শুধু কোডোমেন আলাদা। তাই $f:A\to B$ এর $B$ না দেখে "সার্বিক" বলবে না।
:::

### চার রকম ফাংশন এক ছবিতে

এক-এক ও সার্বিক দুটি আলাদা গুণ। একটি ফাংশনে দুটিই, যেকোনো একটি, অথবা কোনোটিই না থাকতে পারে।

::: fig চিত্র: এক-এক ও সার্বিক হওয়ার চারটি সম্ভাবনা
<svg viewBox="0 0 440 370" width="430" class="anim">
<ellipse cx="48" cy="88" rx="26" ry="51" class="fillA sA s1"/>
<ellipse cx="172" cy="88" rx="26" ry="51" class="fillC sC s1"/>
<text x="48" y="29" class="lbl s1" text-anchor="middle">A</text>
<text x="172" y="29" class="lbl s1" text-anchor="middle">B</text>
<text x="48" y="67" class="num s1" text-anchor="middle">1</text>
<text x="48" y="93" class="num s1" text-anchor="middle">2</text>
<text x="48" y="119" class="num s1" text-anchor="middle">3</text>
<text x="172" y="67" class="num s1" text-anchor="middle">a</text>
<text x="172" y="93" class="num s1" text-anchor="middle">b</text>
<text x="172" y="119" class="num s1" text-anchor="middle">c</text>
<line x1="61" y1="62" x2="157" y2="88" class="arrow aux s2"/>
<line x1="61" y1="88" x2="157" y2="62" class="arrow aux s3"/>
<line x1="61" y1="114" x2="157" y2="114" class="arrow aux s4"/>
<text x="110" y="161" class="bn tC b s5" text-anchor="middle">এক-এক ও সার্বিক</text>
<ellipse cx="268" cy="88" rx="26" ry="51" class="fillA sA s6"/>
<ellipse cx="392" cy="88" rx="26" ry="51" class="fillC sC s6"/>
<text x="268" y="29" class="lbl s6" text-anchor="middle">A</text>
<text x="392" y="29" class="lbl s6" text-anchor="middle">B</text>
<text x="268" y="80" class="num s6" text-anchor="middle">1</text>
<text x="268" y="106" class="num s6" text-anchor="middle">2</text>
<text x="392" y="67" class="num s6" text-anchor="middle">a</text>
<text x="392" y="93" class="num s6" text-anchor="middle">b</text>
<text x="392" y="119" class="num tB b s6" text-anchor="middle">c</text>
<line x1="281" y1="75" x2="377" y2="62" class="arrow aux s7"/>
<line x1="281" y1="101" x2="377" y2="88" class="arrow aux s8"/>
<text x="330" y="161" class="bn tA b s9" text-anchor="middle">শুধু এক-এক</text>
<ellipse cx="48" cy="278" rx="26" ry="51" class="fillA sA s10"/>
<ellipse cx="172" cy="278" rx="26" ry="51" class="fillC sC s10"/>
<text x="48" y="219" class="lbl s10" text-anchor="middle">A</text>
<text x="172" y="219" class="lbl s10" text-anchor="middle">B</text>
<text x="48" y="257" class="num s10" text-anchor="middle">1</text>
<text x="48" y="283" class="num s10" text-anchor="middle">2</text>
<text x="48" y="309" class="num s10" text-anchor="middle">3</text>
<text x="172" y="270" class="num s10" text-anchor="middle">a</text>
<text x="172" y="296" class="num s10" text-anchor="middle">b</text>
<line x1="61" y1="252" x2="157" y2="265" class="arrow aux s11"/>
<line x1="61" y1="278" x2="157" y2="291" class="arrow hl s12"/>
<line x1="61" y1="304" x2="157" y2="291" class="arrow hl s13"/>
<text x="110" y="351" class="bn tD b s14" text-anchor="middle">শুধু সার্বিক</text>
<ellipse cx="268" cy="278" rx="26" ry="51" class="fillA sA s15"/>
<ellipse cx="392" cy="278" rx="26" ry="51" class="fillC sC s15"/>
<text x="268" y="219" class="lbl s15" text-anchor="middle">A</text>
<text x="392" y="219" class="lbl s15" text-anchor="middle">B</text>
<text x="268" y="257" class="num s15" text-anchor="middle">1</text>
<text x="268" y="283" class="num s15" text-anchor="middle">2</text>
<text x="268" y="309" class="num s15" text-anchor="middle">3</text>
<text x="392" y="257" class="num s15" text-anchor="middle">a</text>
<text x="392" y="283" class="num s15" text-anchor="middle">b</text>
<text x="392" y="309" class="num tB b s15" text-anchor="middle">c</text>
<line x1="281" y1="252" x2="377" y2="252" class="arrow hl s16"/>
<line x1="281" y1="278" x2="377" y2="252" class="arrow hl s17"/>
<line x1="281" y1="304" x2="377" y2="278" class="arrow aux s18"/>
<text x="330" y="351" class="bn tB b s19" text-anchor="middle">কোনোটিই নয়</text>
</svg>
:::

::: compare এক-এক, সার্বিক এবং দুটোই
| বৈশিষ্ট্য | এক-এক | সার্বিক | এক-এক ও সার্বিক |
|---|---|---|---|
| $B$ এর প্রতি উপাদানে তীর ঢোকে | সর্বোচ্চ $1$টি | কমপক্ষে $1$টি | ঠিক $1$টি |
| যা দেখাতে হয় | $f(a)=f(b)\Rightarrow a=b$ | রেঞ্জ $f=B$ | দুটোই |
| সসীম $A$, $B$ হলে | $n(A)\leq n(B)$ | $n(A)\geq n(B)$ | $n(A)=n(B)$ |
| $f^{-1}:B\to A$ ফাংশন? | সার্বিক না হলে নয় | এক-এক না হলে নয় | হ্যাঁ |
| উদাহরণ | $\{1,2,3,4\}\to\mathbb{R}$, $2x+1$ | $\mathbb{R}\to\{y\geq0\}$, $x^2$ | $\mathbb{R}\to\mathbb{R}$, $x+5$ |
:::

::: tip $f^{-1}$ এর জন্য দুটি গুণই কেন লাগে?
এক-এক না হলে $B$ এর কোনো উপাদান থেকে ফেরার *দুটি* পথ থাকে; সার্বিক না হলে কোনো উপাদান থেকে ফেরার *একটিও* পথ থাকে না। দুটি গুণ থাকলে প্রত্যেক $b\in B$ থেকে ফেরার পথ ঠিক একটি, আর সেটিই ফাংশনের শর্ত।

শুধু সূত্র দেওয়া থাকলে (কোডোমেন বলা না থাকলে) রেঞ্জকেই কোডোমেন ধরা হয়। তখন ফাংশনটি এমনিতেই সার্বিক, তাই এক-এক হলেই $f^{-1}$ পাওয়া যায়।
:::

::: example উদাহরণ ৩৪
$f:\mathbb{R}\to\mathbb{R}$ এবং $g:\mathbb{R}\to\mathbb{R}$ ফাংশন দুটি $f(x)=x+5$ ও $g(x)=x-5$ দ্বারা সংজ্ঞায়িত। দেখাও যে, $g$ হলো $f$ এর বিপরীত ফাংশন।

::: sol
**এক-এক:** $f(x_1)=f(x_2)$ হলে $x_1+5=x_2+5$ বা, $x_1=x_2$। তাই $f$ এক-এক।

**সার্বিক:** যেকোনো $y\in\mathbb{R}$ নিই। $x=y-5$ নিলে $x\in\mathbb{R}$ এবং $f(x)=(y-5)+5=y$। তাই $f$ সার্বিক।

সুতরাং $f^{-1}:\mathbb{R}\to\mathbb{R}$ বিদ্যমান।

**বিপরীত ফাংশন:** ধরি, $f^{-1}(x)=y$। তাহলে $f(y)=x$, অর্থাৎ

$$\begin{aligned}
y+5 &= x \\
y &= x-5 \\
\therefore\ f^{-1}(x) &= x-5=g(x)
\end{aligned}$$

$f^{-1}$ ও $g$ উভয়ের ডোমেন $\mathbb{R}$ এবং প্রত্যেক $x$ এ মান সমান। $\therefore f^{-1}=g$ **(দেখানো হলো)**
:::
:::

::: fig চিত্র: $f$ যোগ করে $5$, $g$ বিয়োগ করে $5$ — ঘুরে আবার শুরুর সংখ্যায় ফেরা
<svg viewBox="0 0 480 150" width="470" class="anim">
<circle cx="50" cy="75" r="24" class="fillA sA s1"/><text x="50" y="80" class="lbl s1" text-anchor="middle">x</text>
<path d="M 68 54 Q 130 18 196 44" class="aux arrow s2"/><rect x="104" y="12" width="56" height="26" rx="6" class="fillA sA s2"/>
<text x="132" y="30" class="num s2" text-anchor="middle"><tspan class="lbl">f</tspan>: +5</text>
<rect x="200" y="52" width="80" height="46" rx="10" class="fillC sC s3"/><text x="240" y="80" class="lbl s3" text-anchor="middle">x<tspan class="num"> + 5</tspan></text>
<path d="M 284 75 L 410 75" class="hl arrow s4"/><rect x="316" y="40" width="58" height="26" rx="6" class="fillB sB s4"/>
<text x="345" y="58" class="num s4" text-anchor="middle"><tspan class="lbl">g</tspan>: −5</text>
<circle cx="438" cy="75" r="24" class="fillA sA s5"/><text x="438" y="80" class="lbl s5" text-anchor="middle">x</text>
<path d="M 438 103 Q 240 165 54 104" class="dash thin arrow s6"/><text x="240" y="122" class="bn small s6" text-anchor="middle">আবার শুরুর সংখ্যায়</text>
</svg>
:::
