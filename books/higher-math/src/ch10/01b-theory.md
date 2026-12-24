### প্যাসকেলের ত্রিভুজের ব্যবহার

::: concept ইটের দেয়াল দিয়ে বোঝা
ইটের দেয়ালের মতো ভাবো। নিচের সারির প্রতিটি ইট উপরের দুটি ইটের মাঝখানে বসে, আর তার গায়ে লেখা থাকে উপরের দুটির যোগফল। দুই ধারের ইটে সবসময় $1$।
:::

::: formula প্যাসকেলের ত্রিভুজ বানানোর নিয়ম
- $n\geq1$ হলে প্রতি সারির বাম ও ডান প্রান্তে $1$ থাকে।
- ভেতরের প্রতিটি সংখ্যা $=$ ঠিক উপরের পাশাপাশি দুটি সংখ্যার যোগফল।
:::

::: fig চিত্র: $n=5$ এর সারি থেকে $n=6$ এর সারি
<svg viewBox="0 0 497.0 162" width="460" class="anim">
<text x="12" y="45" class="num" text-anchor="start">n = 5 →</text>
<rect x="111" y="26" width="38" height="28" rx="6" class="fillA sA"/>
<text x="130" y="45" class="num" text-anchor="middle">1</text>
<rect x="173" y="26" width="38" height="28" rx="6" class="fillA sA"/>
<text x="192" y="45" class="num" text-anchor="middle">5</text>
<rect x="235" y="26" width="38" height="28" rx="6" class="fillA sA"/>
<text x="254" y="45" class="num" text-anchor="middle">10</text>
<rect x="297" y="26" width="38" height="28" rx="6" class="fillA sA"/>
<text x="316" y="45" class="num" text-anchor="middle">10</text>
<rect x="359" y="26" width="38" height="28" rx="6" class="fillA sA"/>
<text x="378" y="45" class="num" text-anchor="middle">5</text>
<rect x="421" y="26" width="38" height="28" rx="6" class="fillA sA"/>
<text x="440" y="45" class="num" text-anchor="middle">1</text>
<text x="12" y="141" class="num s1" text-anchor="start">n = 6 →</text>
<line x1="130" y1="54" x2="99" y2="122" pathLength="1" class="draw s1 sB"/>
<rect x="80" y="122" width="38" height="28" rx="6" class="fillB sB s1"/>
<text x="99" y="141" class="num b s1" text-anchor="middle">1</text>
<line x1="130" y1="54" x2="157" y2="122" pathLength="1" class="draw s2 sB"/>
<line x1="192" y1="54" x2="165" y2="122" pathLength="1" class="draw s2 sB"/>
<text x="161" y="84" class="num b tB s2" text-anchor="middle">+</text>
<rect x="142" y="122" width="38" height="28" rx="6" class="fillC sC s2"/>
<text x="161" y="141" class="num b s2" text-anchor="middle">6</text>
<line x1="192" y1="54" x2="219" y2="122" pathLength="1" class="draw s3 sB"/>
<line x1="254" y1="54" x2="227" y2="122" pathLength="1" class="draw s3 sB"/>
<text x="223" y="84" class="num b tB s3" text-anchor="middle">+</text>
<rect x="204" y="122" width="38" height="28" rx="6" class="fillC sC s3"/>
<text x="223" y="141" class="num b s3" text-anchor="middle">15</text>
<line x1="254" y1="54" x2="281" y2="122" pathLength="1" class="draw s4 sB"/>
<line x1="316" y1="54" x2="289" y2="122" pathLength="1" class="draw s4 sB"/>
<text x="285" y="84" class="num b tB s4" text-anchor="middle">+</text>
<rect x="266" y="122" width="38" height="28" rx="6" class="fillC sC s4"/>
<text x="285" y="141" class="num b s4" text-anchor="middle">20</text>
<line x1="316" y1="54" x2="343" y2="122" pathLength="1" class="draw s5 sB"/>
<line x1="378" y1="54" x2="351" y2="122" pathLength="1" class="draw s5 sB"/>
<text x="347" y="84" class="num b tB s5" text-anchor="middle">+</text>
<rect x="328" y="122" width="38" height="28" rx="6" class="fillC sC s5"/>
<text x="347" y="141" class="num b s5" text-anchor="middle">15</text>
<line x1="378" y1="54" x2="405" y2="122" pathLength="1" class="draw s6 sB"/>
<line x1="440" y1="54" x2="413" y2="122" pathLength="1" class="draw s6 sB"/>
<text x="409" y="84" class="num b tB s6" text-anchor="middle">+</text>
<rect x="390" y="122" width="38" height="28" rx="6" class="fillC sC s6"/>
<text x="409" y="141" class="num b s6" text-anchor="middle">6</text>
<line x1="440" y1="54" x2="471" y2="122" pathLength="1" class="draw s7 sB"/>
<rect x="452" y="122" width="38" height="28" rx="6" class="fillB sB s7"/>
<text x="471" y="141" class="num b s7" text-anchor="middle">1</text>
</svg>
:::

ভেতরের সংখ্যাগুলো এসেছে এভাবে:
$$1+5=6,\quad 5+10=15,\quad 10+10=20,\quad 10+5=15,\quad 5+1=6$$

#### নিয়মটি কেন খাটে

$(1+y)$ দিয়ে গুণ মানে আগের বিস্তৃতিকে একবার $1$ দিয়ে, একবার $y$ দিয়ে গুণ করে যোগ করা। $y$ দিয়ে গুণ করলে প্রতিটি ঘাত $1$ বাড়ে, তাই সহগের সারিটি এক ঘর ডানে সরে যায়। এরপর একই ঘাতের সহগ যোগ করলে আগের সারির **পাশাপাশি দুটি** সংখ্যাই যোগ হয়।

::: fig চিত্র: $(1+y)(1+3y+3y^2+y^3)$; এক ঘর সরিয়ে যোগ করলে $n=4$ এর সারি
<svg viewBox="0 0 460 186" width="440" class="anim">
<text x="170" y="28" class="num small" text-anchor="middle">1</text>
<text x="232" y="28" class="lbl small" text-anchor="middle">y</text>
<text x="294" y="28" class="lbl small" text-anchor="middle">y²</text>
<text x="356" y="28" class="lbl small" text-anchor="middle">y³</text>
<text x="418" y="28" class="lbl small" text-anchor="middle">y⁴</text>
<text x="118" y="28" class="bn small" text-anchor="end">কার সহগ →</text>
<text x="118" y="64" class="bn tA s1" text-anchor="end">1 দিয়ে গুণ</text>
<rect x="148" y="42" width="44" height="32" rx="5" class="fillA sA s1"/>
<text x="170" y="64" class="num s1" text-anchor="middle">1</text>
<rect x="210" y="42" width="44" height="32" rx="5" class="fillA sA s1"/>
<text x="232" y="64" class="num s1" text-anchor="middle">3</text>
<rect x="272" y="42" width="44" height="32" rx="5" class="fillA sA s1"/>
<text x="294" y="64" class="num s1" text-anchor="middle">3</text>
<rect x="334" y="42" width="44" height="32" rx="5" class="fillA sA s1"/>
<text x="356" y="64" class="num s1" text-anchor="middle">1</text>
<text x="118" y="108" class="bn tB s2" text-anchor="end">y দিয়ে গুণ</text>
<rect x="210" y="86" width="44" height="32" rx="5" class="fillB sB s2"/>
<text x="232" y="108" class="num s2" text-anchor="middle">1</text>
<rect x="272" y="86" width="44" height="32" rx="5" class="fillB sB s2"/>
<text x="294" y="108" class="num s2" text-anchor="middle">3</text>
<rect x="334" y="86" width="44" height="32" rx="5" class="fillB sB s2"/>
<text x="356" y="108" class="num s2" text-anchor="middle">3</text>
<rect x="396" y="86" width="44" height="32" rx="5" class="fillB sB s2"/>
<text x="418" y="108" class="num s2" text-anchor="middle">1</text>
<line x1="40" y1="130" x2="446" y2="130" pathLength="1" class="draw thin s3"/>
<text x="118" y="162" class="bn b tC s3" text-anchor="end">যোগফল</text>
<rect x="148" y="140" width="44" height="32" rx="5" class="fillC sC s4"/>
<text x="170" y="162" class="num b s4" text-anchor="middle">1</text>
<rect x="210" y="140" width="44" height="32" rx="5" class="fillC sC s5"/>
<text x="232" y="162" class="num b s5" text-anchor="middle">4</text>
<rect x="272" y="140" width="44" height="32" rx="5" class="fillC sC s6"/>
<text x="294" y="162" class="num b s6" text-anchor="middle">6</text>
<rect x="334" y="140" width="44" height="32" rx="5" class="fillC sC s7"/>
<text x="356" y="162" class="num b s7" text-anchor="middle">4</text>
<rect x="396" y="140" width="44" height="32" rx="5" class="fillC sC s8"/>
<text x="418" y="162" class="num b s8" text-anchor="middle">1</text>
</svg>
:::

প্রথম ও শেষ ঘরে যোগ করার মতো দ্বিতীয় কোনো সংখ্যা নেই, তাই দুই প্রান্তে $1$ থেকেই যায়।

::: steps ত্রিভুজ থেকে $(1+y)^n$ লেখার ধাপ
1. **সারি বানাও:** উপরের সারি থেকে যোগ করে $n$ নম্বর সারি পর্যন্ত নামো। দুই প্রান্তে $1$ বসাও।
2. **ঘাত বসাও:** বাম থেকে সংখ্যাগুলোর পাশে $y^0,\ y^1,\ y^2,\ldots,\ y^n$ লেখো।
3. **যোগ চিহ্ন দিয়ে সরল করো:** $1\cdot y^0$ এর জায়গায় শুধু $1$, $y^1$ এর জায়গায় $y$, আর $1\cdot y^n$ এর জায়গায় $y^n$ লেখো।
4. **যাচাই করো:** পদ $(n+1)$টি কি না এবং সহগগুলোর যোগফল $2^n$ কি না দেখো।
:::

::: tip দুটি দ্রুত যাচাই
- **যোগফল:** $(1+y)^n$-এ $y=1$ বসালে $2^n$ হয়, আর ডানপক্ষে থাকে শুধু সহগগুলোর যোগফল। যেমন $n=5$: $1+5+10+10+5+1=32=2^5$।
- **আয়না:** সারিটি বাম ও ডান দিক থেকে পড়লে একই। তাই অর্ধেক বের করলেই বাকিটা উল্টো ক্রমে লেখা যায়।
:::

::: example বাড়তি উদাহরণ: ত্রিভুজ থেকে $(1+y)^5$ ও $(1+y)^6$
প্যাসকেলের ত্রিভুজের সাহায্যে $(1+y)^5$ ও $(1+y)^6$ এর বিস্তৃতি লেখো।

::: sol
$n=4$ এর সারি $1, 4, 6, 4, 1$। এখান থেকে $n=5$ এর ভেতরের সংখ্যাগুলো:
$$1+4=5,\quad 4+6=10,\quad 6+4=10,\quad 4+1=5$$
দুই প্রান্তে $1$ বসালে সারিটি $1, 5, 10, 10, 5, 1$।
$$\therefore (1+y)^5=1+5y+10y^2+10y^3+5y^4+y^5$$

$n=6$ এর সারি উপরের আঁকাবাঁকা চিত্রেই আছে: $1, 6, 15, 20, 15, 6, 1$।
$$\therefore (1+y)^6=1+6y+15y^2+20y^3+15y^4+6y^5+y^6$$

**যাচাই:** $1+6+15+20+15+6+1=64=2^6$
:::
:::

::: example বাড়তি উদাহরণ: পরের সারি নিজে বানানো
$(1+y)^6$ এর সহগ থেকে $(1+y)^7$ এর বিস্তৃতি নির্ণয় করো।

::: sol
$n=6$ এর সারি: $1, 6, 15, 20, 15, 6, 1$। পাশাপাশি দুটি করে যোগ করি:
$$\begin{aligned}
1+6&=7, & 6+15&=21, & 15+20&=35, \\
20+15&=35, & 15+6&=21, & 6+1&=7
\end{aligned}$$
দুই প্রান্তে $1$ বসালে $n=7$ এর সারি: $1, 7, 21, 35, 35, 21, 7, 1$; মোট $8$টি সংখ্যা।

$$\therefore (1+y)^7=1+7y+21y^2+35y^3+35y^4+21y^5+7y^6+y^7$$

**যাচাই:** $1+7+21+35+35+21+7+1=128=2^7$
:::
:::

::: warn
- যোগ করতে হয় **উপরের** সারির দুটি সংখ্যা, একই সারির দুটি নয়।
- যোগ শেষে দুই প্রান্তের $1$ বসাতে ভুলো না। $n=6$ থেকে যোগ করে $6$টি সংখ্যা পাওয়া যায়; দুটি $1$ মিলে তবেই $8$টি হয়।
- সহগের সাথে $y$ এর ঘাত মিলিয়ে বসাও। সারির প্রথম সংখ্যার পাশে $y^0$, দ্বিতীয় সংখ্যার পাশে $y^1$, তৃতীয় সংখ্যার পাশে $y^2$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২২৫)
উপরের বিস্তৃতিগুলোর সাহায্যে নির্ণয় করো: $(1+y)^8$, $(1+y)^9$ এবং $(1+y)^{10}$।

::: sol
$n=7$ এর সারি জানা আছে। সেখান থেকে এক সারি করে নামি।

::: fig চিত্র: $n=7$ থেকে $n=10$ পর্যন্ত সারি
<svg viewBox="0 0 586 222" width="540" class="anim">
<text x="8" y="30" class="num small s1" text-anchor="start">n = 7</text>
<rect x="143" y="12" width="38" height="26" rx="6" class="fillB sB s1"/>
<text x="162" y="30" class="num s1" text-anchor="middle">1</text>
<rect x="189" y="12" width="38" height="26" rx="6" class="fillA sA s1"/>
<text x="208" y="30" class="num s1" text-anchor="middle">7</text>
<rect x="235" y="12" width="38" height="26" rx="6" class="fillA sA s1"/>
<text x="254" y="30" class="num s1" text-anchor="middle">21</text>
<rect x="281" y="12" width="38" height="26" rx="6" class="fillA sA s1"/>
<text x="300" y="30" class="num s1" text-anchor="middle">35</text>
<rect x="327" y="12" width="38" height="26" rx="6" class="fillA sA s1"/>
<text x="346" y="30" class="num s1" text-anchor="middle">35</text>
<rect x="373" y="12" width="38" height="26" rx="6" class="fillA sA s1"/>
<text x="392" y="30" class="num s1" text-anchor="middle">21</text>
<rect x="419" y="12" width="38" height="26" rx="6" class="fillA sA s1"/>
<text x="438" y="30" class="num s1" text-anchor="middle">7</text>
<rect x="465" y="12" width="38" height="26" rx="6" class="fillB sB s1"/>
<text x="484" y="30" class="num s1" text-anchor="middle">1</text>
<text x="8" y="88" class="num small s2" text-anchor="start">n = 8</text>
<line x1="162" y1="38" x2="139" y2="70" pathLength="1" class="draw thin s2 aux"/>
<rect x="120" y="70" width="38" height="26" rx="6" class="fillB sB s2"/>
<text x="139" y="88" class="num s2" text-anchor="middle">1</text>
<line x1="162" y1="38" x2="181" y2="70" pathLength="1" class="draw thin s2 aux"/>
<line x1="208" y1="38" x2="189" y2="70" pathLength="1" class="draw thin s2 aux"/>
<rect x="166" y="70" width="38" height="26" rx="6" class="fillC sC s2"/>
<text x="185" y="88" class="num s2" text-anchor="middle">8</text>
<line x1="208" y1="38" x2="227" y2="70" pathLength="1" class="draw thin s2 aux"/>
<line x1="254" y1="38" x2="235" y2="70" pathLength="1" class="draw thin s2 aux"/>
<rect x="212" y="70" width="38" height="26" rx="6" class="fillC sC s2"/>
<text x="231" y="88" class="num s2" text-anchor="middle">28</text>
<line x1="254" y1="38" x2="273" y2="70" pathLength="1" class="draw thin s2 aux"/>
<line x1="300" y1="38" x2="281" y2="70" pathLength="1" class="draw thin s2 aux"/>
<rect x="258" y="70" width="38" height="26" rx="6" class="fillC sC s2"/>
<text x="277" y="88" class="num s2" text-anchor="middle">56</text>
<line x1="300" y1="38" x2="319" y2="70" pathLength="1" class="draw thin s2 aux"/>
<line x1="346" y1="38" x2="327" y2="70" pathLength="1" class="draw thin s2 aux"/>
<rect x="304" y="70" width="38" height="26" rx="6" class="fillC sC s2"/>
<text x="323" y="88" class="num s2" text-anchor="middle">70</text>
<line x1="346" y1="38" x2="365" y2="70" pathLength="1" class="draw thin s2 aux"/>
<line x1="392" y1="38" x2="373" y2="70" pathLength="1" class="draw thin s2 aux"/>
<rect x="350" y="70" width="38" height="26" rx="6" class="fillC sC s2"/>
<text x="369" y="88" class="num s2" text-anchor="middle">56</text>
<line x1="392" y1="38" x2="411" y2="70" pathLength="1" class="draw thin s2 aux"/>
<line x1="438" y1="38" x2="419" y2="70" pathLength="1" class="draw thin s2 aux"/>
<rect x="396" y="70" width="38" height="26" rx="6" class="fillC sC s2"/>
<text x="415" y="88" class="num s2" text-anchor="middle">28</text>
<line x1="438" y1="38" x2="457" y2="70" pathLength="1" class="draw thin s2 aux"/>
<line x1="484" y1="38" x2="465" y2="70" pathLength="1" class="draw thin s2 aux"/>
<rect x="442" y="70" width="38" height="26" rx="6" class="fillC sC s2"/>
<text x="461" y="88" class="num s2" text-anchor="middle">8</text>
<line x1="484" y1="38" x2="507" y2="70" pathLength="1" class="draw thin s2 aux"/>
<rect x="488" y="70" width="38" height="26" rx="6" class="fillB sB s2"/>
<text x="507" y="88" class="num s2" text-anchor="middle">1</text>
<text x="8" y="146" class="num small s3" text-anchor="start">n = 9</text>
<line x1="139" y1="96" x2="116" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="97" y="128" width="38" height="26" rx="6" class="fillB sB s3"/>
<text x="116" y="146" class="num s3" text-anchor="middle">1</text>
<line x1="139" y1="96" x2="158" y2="128" pathLength="1" class="draw thin s3 aux"/>
<line x1="185" y1="96" x2="166" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="143" y="128" width="38" height="26" rx="6" class="fillC sC s3"/>
<text x="162" y="146" class="num s3" text-anchor="middle">9</text>
<line x1="185" y1="96" x2="204" y2="128" pathLength="1" class="draw thin s3 aux"/>
<line x1="231" y1="96" x2="212" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="189" y="128" width="38" height="26" rx="6" class="fillC sC s3"/>
<text x="208" y="146" class="num s3" text-anchor="middle">36</text>
<line x1="231" y1="96" x2="250" y2="128" pathLength="1" class="draw thin s3 aux"/>
<line x1="277" y1="96" x2="258" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="235" y="128" width="38" height="26" rx="6" class="fillC sC s3"/>
<text x="254" y="146" class="num s3" text-anchor="middle">84</text>
<line x1="277" y1="96" x2="296" y2="128" pathLength="1" class="draw thin s3 aux"/>
<line x1="323" y1="96" x2="304" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="281" y="128" width="38" height="26" rx="6" class="fillC sC s3"/>
<text x="300" y="146" class="num s3" text-anchor="middle">126</text>
<line x1="323" y1="96" x2="342" y2="128" pathLength="1" class="draw thin s3 aux"/>
<line x1="369" y1="96" x2="350" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="327" y="128" width="38" height="26" rx="6" class="fillC sC s3"/>
<text x="346" y="146" class="num s3" text-anchor="middle">126</text>
<line x1="369" y1="96" x2="388" y2="128" pathLength="1" class="draw thin s3 aux"/>
<line x1="415" y1="96" x2="396" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="373" y="128" width="38" height="26" rx="6" class="fillC sC s3"/>
<text x="392" y="146" class="num s3" text-anchor="middle">84</text>
<line x1="415" y1="96" x2="434" y2="128" pathLength="1" class="draw thin s3 aux"/>
<line x1="461" y1="96" x2="442" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="419" y="128" width="38" height="26" rx="6" class="fillC sC s3"/>
<text x="438" y="146" class="num s3" text-anchor="middle">36</text>
<line x1="461" y1="96" x2="480" y2="128" pathLength="1" class="draw thin s3 aux"/>
<line x1="507" y1="96" x2="488" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="465" y="128" width="38" height="26" rx="6" class="fillC sC s3"/>
<text x="484" y="146" class="num s3" text-anchor="middle">9</text>
<line x1="507" y1="96" x2="530" y2="128" pathLength="1" class="draw thin s3 aux"/>
<rect x="511" y="128" width="38" height="26" rx="6" class="fillB sB s3"/>
<text x="530" y="146" class="num s3" text-anchor="middle">1</text>
<text x="8" y="204" class="num small s4" text-anchor="start">n = 10</text>
<line x1="116" y1="154" x2="93" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="74" y="186" width="38" height="26" rx="6" class="fillB sB s4"/>
<text x="93" y="204" class="num s4" text-anchor="middle">1</text>
<line x1="116" y1="154" x2="135" y2="186" pathLength="1" class="draw thin s4 aux"/>
<line x1="162" y1="154" x2="143" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="120" y="186" width="38" height="26" rx="6" class="fillC sC s4"/>
<text x="139" y="204" class="num s4" text-anchor="middle">10</text>
<line x1="162" y1="154" x2="181" y2="186" pathLength="1" class="draw thin s4 aux"/>
<line x1="208" y1="154" x2="189" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="166" y="186" width="38" height="26" rx="6" class="fillC sC s4"/>
<text x="185" y="204" class="num s4" text-anchor="middle">45</text>
<line x1="208" y1="154" x2="227" y2="186" pathLength="1" class="draw thin s4 aux"/>
<line x1="254" y1="154" x2="235" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="212" y="186" width="38" height="26" rx="6" class="fillC sC s4"/>
<text x="231" y="204" class="num s4" text-anchor="middle">120</text>
<line x1="254" y1="154" x2="273" y2="186" pathLength="1" class="draw thin s4 aux"/>
<line x1="300" y1="154" x2="281" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="258" y="186" width="38" height="26" rx="6" class="fillC sC s4"/>
<text x="277" y="204" class="num s4" text-anchor="middle">210</text>
<line x1="300" y1="154" x2="319" y2="186" pathLength="1" class="draw thin s4 aux"/>
<line x1="346" y1="154" x2="327" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="304" y="186" width="38" height="26" rx="6" class="fillC sC s4"/>
<text x="323" y="204" class="num s4" text-anchor="middle">252</text>
<line x1="346" y1="154" x2="365" y2="186" pathLength="1" class="draw thin s4 aux"/>
<line x1="392" y1="154" x2="373" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="350" y="186" width="38" height="26" rx="6" class="fillC sC s4"/>
<text x="369" y="204" class="num s4" text-anchor="middle">210</text>
<line x1="392" y1="154" x2="411" y2="186" pathLength="1" class="draw thin s4 aux"/>
<line x1="438" y1="154" x2="419" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="396" y="186" width="38" height="26" rx="6" class="fillC sC s4"/>
<text x="415" y="204" class="num s4" text-anchor="middle">120</text>
<line x1="438" y1="154" x2="457" y2="186" pathLength="1" class="draw thin s4 aux"/>
<line x1="484" y1="154" x2="465" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="442" y="186" width="38" height="26" rx="6" class="fillC sC s4"/>
<text x="461" y="204" class="num s4" text-anchor="middle">45</text>
<line x1="484" y1="154" x2="503" y2="186" pathLength="1" class="draw thin s4 aux"/>
<line x1="530" y1="154" x2="511" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="488" y="186" width="38" height="26" rx="6" class="fillC sC s4"/>
<text x="507" y="204" class="num s4" text-anchor="middle">10</text>
<line x1="530" y1="154" x2="553" y2="186" pathLength="1" class="draw thin s4 aux"/>
<rect x="534" y="186" width="38" height="26" rx="6" class="fillB sB s4"/>
<text x="553" y="204" class="num s4" text-anchor="middle">1</text>
</svg>
:::

**(১) $(1+y)^8$:** $n=7$ এর সারি $1, 7, 21, 35, 35, 21, 7, 1$ থেকে
$$1+7=8,\quad 7+21=28,\quad 21+35=56,\quad 35+35=70$$
বাকি তিনটি আয়নার মতো উল্টো ক্রমে $56, 28, 8$।
$$\begin{aligned}
\therefore (1+y)^8 ={}& 1+8y+28y^2+56y^3+70y^4 \\
&+56y^5+28y^6+8y^7+y^8
\end{aligned}$$

**(২) $(1+y)^9$:** $n=8$ এর সারি $1, 8, 28, 56, 70, 56, 28, 8, 1$ থেকে
$$1+8=9,\quad 8+28=36,\quad 28+56=84,\quad 56+70=126$$
বাকি চারটি উল্টো ক্রমে $126, 84, 36, 9$।
$$\begin{aligned}
\therefore (1+y)^9 ={}& 1+9y+36y^2+84y^3+126y^4 \\
&+126y^5+84y^6+36y^7+9y^8+y^9
\end{aligned}$$

**(৩) $(1+y)^{10}$:** $n=9$ এর সারি $1, 9, 36, 84, 126, 126, 84, 36, 9, 1$ থেকে
$$\begin{aligned}
1+9&=10, & 9+36&=45, & 36+84&=120, \\
84+126&=210, & 126+126&=252
\end{aligned}$$
বাকি চারটি উল্টো ক্রমে $210, 120, 45, 10$।
$$\begin{aligned}
\therefore (1+y)^{10} ={}& 1+10y+45y^2+120y^3+210y^4+252y^5 \\
&+210y^6+120y^7+45y^8+10y^9+y^{10}
\end{aligned}$$

**যাচাই ($y=1$ বসিয়ে সহগের যোগফল):**

| $n$ | পদসংখ্যা | সহগের যোগফল | $2^n$ |
|:---:|:---:|:---:|:---:|
| $8$ | $9$ | $2(1+8+28+56)+70=256$ | $2^8=256$ |
| $9$ | $10$ | $2(1+9+36+84+126)=512$ | $2^9=512$ |
| $10$ | $11$ | $2(1+10+45+120+210)+252=1024$ | $2^{10}=1024$ |
:::
:::
