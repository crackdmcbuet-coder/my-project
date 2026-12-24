## ১.৭ বিপরীত ফাংশন ও ফাংশনের ডোমেন-রেঞ্জ নির্ণয়

ফাংশন $x$ থেকে $f(x)$-এ নিয়ে যায়। এই অংশে দেখবে, কখন উল্টো পথে ফেরা যায়; কোন অন্বয় ফাংশন আর কোনটি নয়; আর ফাংশনের সূত্র থেকে কীভাবে ডোমেন ও রেঞ্জ বের করতে হয়।

### বিপরীত ফাংশন (Inverse Function)

::: concept উল্টো পথে ফেরা
ক্লাসের প্রত্যেকের একটি করে রোল নম্বর আছে। নাম বললে রোল পাওয়া যায়; আবার রোল বললেও ঠিক একজনের নাম পাওয়া যায়। তাই "নাম $\to$ রোল" নিয়মটি উল্টানো যায়।

কিন্তু "নাম $\to$ জন্মমাস" নিয়মটি উল্টাতে গেলে সমস্যা হয়। কেউ "মার্চ" বললে হয়তো তিনজনের নাম আসে, আবার কোনো মাসে হয়তো কারও জন্মই হয়নি। উল্টো পথে তখন উত্তর একটিমাত্র থাকে না।
:::

নিচের তিনটি চিত্রের প্রতিটিই ফাংশন, কারণ $A$ এর প্রত্যেক সদস্য থেকে ঠিক একটি করে তীর বেরিয়েছে। পার্থক্যটা ডান দিকে।

::: fig চিত্র: $A=\{a,b,c\}$ থেকে তিনটি ফাংশন
<svg viewBox="0 0 560 178" width="540" class="anim">
<ellipse cx="50" cy="88" rx="27" ry="58" class="fillA sA"/>
<ellipse cx="140" cy="88" rx="27" ry="58" class="fillC sC"/>
<text x="50" y="22" class="lbl" text-anchor="middle">A</text>
<text x="140" y="22" class="lbl" text-anchor="middle">B</text>
<text x="50" y="69" class="lbl" text-anchor="middle">a</text>
<text x="50" y="93" class="lbl" text-anchor="middle">b</text>
<text x="50" y="117" class="lbl" text-anchor="middle">c</text>
<text x="140" y="57" class="num" text-anchor="middle">1</text>
<text x="140" y="81" class="num" text-anchor="middle">2</text>
<text x="140" y="105" class="num tB b" text-anchor="middle">3</text>
<text x="140" y="129" class="num" text-anchor="middle">4</text>
<line x1="63" y1="64" x2="127" y2="52" class="arrow thin s1"/>
<line x1="63" y1="88" x2="127" y2="76" class="arrow thin s2"/>
<line x1="63" y1="112" x2="127" y2="124" class="arrow thin s3"/>
<text x="95" y="168" class="bn small tB s3" text-anchor="middle">এক-এক, সার্বিক নয়</text>
<ellipse cx="240" cy="88" rx="27" ry="58" class="fillA sA"/>
<ellipse cx="330" cy="88" rx="27" ry="58" class="fillC sC"/>
<text x="240" y="22" class="lbl" text-anchor="middle">A</text>
<text x="330" y="22" class="lbl" text-anchor="middle">C</text>
<text x="240" y="69" class="lbl" text-anchor="middle">a</text>
<text x="240" y="93" class="lbl" text-anchor="middle">b</text>
<text x="240" y="117" class="lbl" text-anchor="middle">c</text>
<text x="330" y="81" class="num" text-anchor="middle">1</text>
<text x="330" y="105" class="num" text-anchor="middle">2</text>
<line x1="253" y1="64" x2="317" y2="76" class="arrow thin s4"/>
<line x1="253" y1="88" x2="317" y2="100" class="arrow hl s5"/>
<line x1="253" y1="112" x2="317" y2="100" class="arrow hl s6"/>
<text x="285" y="168" class="bn small tB s6" text-anchor="middle">সার্বিক, এক-এক নয়</text>
<ellipse cx="430" cy="88" rx="27" ry="58" class="fillA sA"/>
<ellipse cx="520" cy="88" rx="27" ry="58" class="fillC sC"/>
<text x="430" y="22" class="lbl" text-anchor="middle">A</text>
<text x="520" y="22" class="lbl" text-anchor="middle">D</text>
<text x="430" y="69" class="lbl" text-anchor="middle">a</text>
<text x="430" y="93" class="lbl" text-anchor="middle">b</text>
<text x="430" y="117" class="lbl" text-anchor="middle">c</text>
<text x="520" y="69" class="num" text-anchor="middle">1</text>
<text x="520" y="93" class="num" text-anchor="middle">2</text>
<text x="520" y="117" class="num" text-anchor="middle">3</text>
<line x1="443" y1="64" x2="507" y2="88" class="arrow thin s7"/>
<line x1="443" y1="88" x2="507" y2="64" class="arrow thin s8"/>
<line x1="443" y1="112" x2="507" y2="112" class="arrow thin s9"/>
<text x="475" y="168" class="bn small tC s9" text-anchor="middle">এক-এক ও সার্বিক</text>
</svg>
:::

- **(ক) $A\to B$:** $a\to1,\ b\to2,\ c\to4$। প্রতিবিম্বগুলো সব ভিন্ন, তাই ফাংশনটি **এক-এক**। কিন্তু $3$ এর কোনো প্রাক প্রতিবিম্ব নেই, তাই এটি **সার্বিক নয়**।
- **(খ) $A\to C$:** $a\to1,\ b\to2,\ c\to2$। $C$ এর প্রত্যেক সদস্যের কাছে তীর পৌঁছেছে, তাই এটি **সার্বিক**। কিন্তু $b$ ও $c$ দুজনেরই প্রতিবিম্ব $2$, তাই এটি **এক-এক নয়**।
- **(গ) $A\to D$:** $a\to2,\ b\to1,\ c\to3$। ভিন্ন সদস্যের প্রতিবিম্ব ভিন্ন, আর $D$ এর কেউ বাদ পড়েনি। তাই এটি **এক-এক ও সার্বিক**।

(এক-এক ও সার্বিক ফাংশন নিয়ে পরের অনুচ্ছেদে বিস্তারিত আছে।) এবার তিনটি চিত্রেই তীরগুলো উল্টে দাও।

::: fig চিত্র: তীর উল্টালে কেবল ডানেরটি ফাংশন থাকে
<svg viewBox="0 0 560 178" width="540" class="anim">
<ellipse cx="50" cy="88" rx="27" ry="58" class="fillA sA"/>
<ellipse cx="140" cy="88" rx="27" ry="58" class="fillC sC"/>
<text x="50" y="22" class="lbl" text-anchor="middle">A</text>
<text x="140" y="22" class="lbl" text-anchor="middle">B</text>
<text x="50" y="69" class="lbl" text-anchor="middle">a</text>
<text x="50" y="93" class="lbl" text-anchor="middle">b</text>
<text x="50" y="117" class="lbl" text-anchor="middle">c</text>
<text x="140" y="57" class="num" text-anchor="middle">1</text>
<text x="140" y="81" class="num" text-anchor="middle">2</text>
<text x="140" y="105" class="num tB b" text-anchor="middle">3</text>
<text x="140" y="129" class="num" text-anchor="middle">4</text>
<line x1="127" y1="52" x2="63" y2="64" class="arrow thin s1"/>
<line x1="127" y1="76" x2="63" y2="88" class="arrow thin s2"/>
<line x1="127" y1="124" x2="63" y2="112" class="arrow thin s3"/>
<text x="95" y="168" class="bn small tB s3" text-anchor="middle">3 কোথায় যাবে?</text>
<ellipse cx="240" cy="88" rx="27" ry="58" class="fillA sA"/>
<ellipse cx="330" cy="88" rx="27" ry="58" class="fillC sC"/>
<text x="240" y="22" class="lbl" text-anchor="middle">A</text>
<text x="330" y="22" class="lbl" text-anchor="middle">C</text>
<text x="240" y="69" class="lbl" text-anchor="middle">a</text>
<text x="240" y="93" class="lbl" text-anchor="middle">b</text>
<text x="240" y="117" class="lbl" text-anchor="middle">c</text>
<text x="330" y="81" class="num" text-anchor="middle">1</text>
<text x="330" y="105" class="num tB b" text-anchor="middle">2</text>
<line x1="317" y1="76" x2="253" y2="64" class="arrow thin s4"/>
<line x1="317" y1="100" x2="253" y2="88" class="arrow hl s5"/>
<line x1="317" y1="100" x2="253" y2="112" class="arrow hl s6"/>
<text x="285" y="168" class="bn small tB s6" text-anchor="middle">2 যাবে b-তে, না c-তে?</text>
<ellipse cx="430" cy="88" rx="27" ry="58" class="fillA sA"/>
<ellipse cx="520" cy="88" rx="27" ry="58" class="fillC sC"/>
<text x="430" y="22" class="lbl" text-anchor="middle">A</text>
<text x="520" y="22" class="lbl" text-anchor="middle">D</text>
<text x="430" y="69" class="lbl" text-anchor="middle">a</text>
<text x="430" y="93" class="lbl" text-anchor="middle">b</text>
<text x="430" y="117" class="lbl" text-anchor="middle">c</text>
<text x="520" y="69" class="num" text-anchor="middle">1</text>
<text x="520" y="93" class="num" text-anchor="middle">2</text>
<text x="520" y="117" class="num" text-anchor="middle">3</text>
<line x1="507" y1="88" x2="443" y2="64" class="arrow thin s7"/>
<line x1="507" y1="64" x2="443" y2="88" class="arrow thin s8"/>
<line x1="507" y1="112" x2="443" y2="112" class="arrow thin s9"/>
<text x="475" y="168" class="bn small tC s9" text-anchor="middle">প্রত্যেকের একটিই গন্তব্য</text>
</svg>
:::

::: compare তীর উল্টালে কী হয়?
| ফাংশন | উল্টানোর পর | বিপরীত ফাংশন |
|---|---|---|
| (ক) $A\to B$ | $3$ থেকে কোনো তীর নেই | নেই |
| (খ) $A\to C$ | $2$ থেকে দুটি তীর, $b$ ও $c$-তে | নেই |
| (গ) $A\to D$ | প্রত্যেক সদস্য থেকে ঠিক একটি তীর | আছে |
:::

::: formula সংজ্ঞা ৯: বিপরীত ফাংশন
$f:A\to B$ একটি **এক-এক ও সার্বিক** ফাংশন হলে, যে ফাংশন $g:B\to A$ এর জন্য প্রত্যেক $b\in B$ তে
$$g(b)=a \quad\text{যদি ও কেবল যদি}\quad f(a)=b$$
তাকে $f$ এর **বিপরীত ফাংশন** বলে। একে $f^{-1}$ দিয়ে লেখা হয়, অর্থাৎ $g=f^{-1}$।
:::

**শর্ত দুটি কেন লাগে:** $g$ ফাংশন হতে হলে প্রত্যেক $b\in B$ এর জন্য ঠিক একটি $a$ চাই।

- $f$ সার্বিক হলে এমন $a$ **অন্তত একটি** থাকে, কারণ $B$ এর কেউ বাদ পড়ে না।
- $f$ এক-এক হলে এমন $a$ **একটির বেশি** থাকে না, কারণ দুটি ভিন্ন সদস্যের প্রতিবিম্ব এক হয় না।

সংজ্ঞা থেকে সরাসরি পাওয়া যায়: $f^{-1}$ এর ডোমেন হলো $f$ এর রেঞ্জ, আর $f^{-1}$ এর রেঞ্জ হলো $f$ এর ডোমেন। গিয়ে আবার ফিরে এলে আগের জায়গাই পাওয়া যায়:
$$f^{-1}\big(f(a)\big)=a,\qquad f\big(f^{-1}(b)\big)=b$$

::: example উদাহরণ: তৃতীয় চিত্রের বিপরীত ফাংশন
উপরের তৃতীয় চিত্রের ফাংশনটি $f:A\to D$ হলে $f^{-1}$ বর্ণনা করো।

::: sol
$f$ এক-এক ও সার্বিক, তাই $f^{-1}:D\to A$ আছে। প্রতিটি সম্পর্ক উল্টে লিখি:

| $f$ | $f^{-1}$ |
|---|---|
| $f(a)=2$ | $f^{-1}(2)=a$ |
| $f(b)=1$ | $f^{-1}(1)=b$ |
| $f(c)=3$ | $f^{-1}(3)=c$ |

**উত্তর:** $f^{-1}(1)=b,\ f^{-1}(2)=a,\ f^{-1}(3)=c$
:::
:::

::: example উদাহরণ: ক্রমজোড় থেকে বিপরীত ফাংশন
$A=\{1,2,3\}$ ও $B=\{4,7,10\}$ এবং $f:A\to B$, $f(x)=3x+1$। $f^{-1}$ আছে কি? থাকলে ক্রমজোড়ের সেট হিসেবে লেখো।

::: sol
$f(1)=4,\ f(2)=7,\ f(3)=10$। অতএব $f=\{(1,4),(2,7),(3,10)\}$।

দ্বিতীয় অংশকগুলো ভিন্ন ভিন্ন, তাই $f$ এক-এক। $B$ এর $4,7,10$ সবাই এসেছে, তাই $f$ সার্বিক। সুতরাং $f^{-1}$ আছে, আর তা পেতে প্রতিটি ক্রমজোড়ের অংশক দুটি অদলবদল করলেই হয়।

**উত্তর:** $f^{-1}=\{(4,1),(7,2),(10,3)\}$
:::
:::

::: warn
$f^{-1}(x)$ মানে $\dfrac{1}{f(x)}$ **নয়**। এখানে $-1$ কোনো ঘাত নয়, "বিপরীত" বোঝানোর চিহ্ন। উপরের উদাহরণে $f^{-1}(4)=1$, অথচ $\dfrac{1}{f(4)}$ এর কোনো অর্থই নেই, কারণ $4\notin A$।
:::

### অন্বয়কে ক্রমজোড়ের সেট হিসেবে দেখা

::: example উদাহরণ ২৪
$A=\{2,3,5,7\}$ ও $B=\{1,2,4,7,10\}$। $A$ এর যে সদস্য দ্বারা $B$ এর যে সদস্য বিভাজ্য, তাদের তীর দিয়ে যুক্ত করো এবং অন্বয়টিকে ক্রমজোড়ের সেট $D$ আকারে লেখো।

::: sol
$A$ এর প্রতিটি সদস্য নিয়ে পরীক্ষা করি, $B$ এর কোন কোন সদস্য তা দিয়ে নিঃশেষে ভাগ যায়:

| $x\in A$ | বিভাজ্য $y\in B$ | ক্রমজোড় |
|---|---|---|
| $2$ | $2,4,10$ | $(2,2),(2,4),(2,10)$ |
| $3$ | নেই | — |
| $5$ | $10$ | $(5,10)$ |
| $7$ | $7$ | $(7,7)$ |

::: fig চিত্র: বিভাজ্যতার অন্বয় $D$
<svg viewBox="0 0 320 190" width="310" class="anim">
<ellipse cx="95" cy="104" rx="36" ry="72" class="fillA sA"/>
<ellipse cx="225" cy="104" rx="36" ry="72" class="fillC sC"/>
<text x="95" y="24" class="lbl" text-anchor="middle">A</text>
<text x="225" y="24" class="lbl" text-anchor="middle">B</text>
<text x="95" y="71.5" class="num" text-anchor="middle">2</text>
<text x="95" y="96.5" class="num" text-anchor="middle">3</text>
<text x="95" y="121.5" class="num" text-anchor="middle">5</text>
<text x="95" y="146.5" class="num" text-anchor="middle">7</text>
<text x="225" y="59" class="num" text-anchor="middle">1</text>
<text x="225" y="84" class="num" text-anchor="middle">2</text>
<text x="225" y="109" class="num" text-anchor="middle">4</text>
<text x="225" y="134" class="num" text-anchor="middle">7</text>
<text x="225" y="159" class="num" text-anchor="middle">10</text>
<line x1="108" y1="66.5" x2="212" y2="79" class="arrow thin s1"/>
<line x1="108" y1="66.5" x2="212" y2="104" class="arrow thin s2"/>
<line x1="108" y1="66.5" x2="208" y2="154" class="arrow thin s3"/>
<line x1="108" y1="116.5" x2="208" y2="154" class="arrow thin s4"/>
<line x1="108" y1="141.5" x2="212" y2="129" class="arrow thin s5"/>
</svg>
:::

**উত্তর:** $D=\{(2,2),(2,4),(2,10),(5,10),(7,7)\}$

প্রতিটি ক্রমজোড়ের প্রথম অংশক $A$ থেকে, দ্বিতীয় অংশক $B$ থেকে নেওয়া। তাই $D\subset A\times B$, অর্থাৎ $D$ হলো $A$ থেকে $B$ তে একটি অন্বয়। গঠন পদ্ধতিতে,
$$D=\{(x,y): x\in A,\ y\in B \text{ এবং } x \text{ দ্বারা } y \text{ বিভাজ্য}\}$$
:::
:::

::: tip
$D$ অন্বয়, কিন্তু $A$ থেকে $B$ তে ফাংশন নয়: $2$ থেকে তিনটি তীর বেরিয়েছে, আর $3$ থেকে একটিও নয়। সব ফাংশনই অন্বয়, কিন্তু সব অন্বয় ফাংশন নয়।
:::

::: example উদাহরণ ২৫
$L=\{(x,y): x\in\mathbb{R},\ y\in\mathbb{R} \text{ এবং } x<y\}$ সেটটি কোন সম্পর্ক বোঝায়? $(1,3)$ ও $(3,1)$ কি $L$ এর সদস্য?

::: sol
কোনো ক্রমজোড় $(a,b)$ তখনই $L$ এ থাকে, যখন $a<b$; আর $a<b$ হলে $(a,b)$ অবশ্যই $L$ এ থাকে। অর্থাৎ
$$(a,b)\in L \quad\text{যদি ও কেবল যদি}\quad a<b$$
তাই $L$ হলো বাস্তব সংখ্যার **ছোটো-বড়ো সম্পর্ক**।

- $1<3$ সত্য, তাই $(1,3)\in L$।
- $3<1$ মিথ্যা, তাই $(3,1)\notin L$।

::: fig চিত্র: $L$ হলো $y=x$ রেখার উপরের অঞ্চল (রেখাটি নিজে বাদ)
<svg viewBox="0 0 320 260" width="300" class="anim">
<polygon points="46,234 254,26 46,26" class="fillA nostroke s2"/>
<line x1="46" y1="234" x2="46" y2="26" class="grid"/>
<line x1="72" y1="234" x2="72" y2="26" class="grid"/>
<line x1="98" y1="234" x2="98" y2="26" class="grid"/>
<line x1="124" y1="234" x2="124" y2="26" class="grid"/>
<line x1="150" y1="234" x2="150" y2="26" class="grid"/>
<line x1="176" y1="234" x2="176" y2="26" class="grid"/>
<line x1="202" y1="234" x2="202" y2="26" class="grid"/>
<line x1="228" y1="234" x2="228" y2="26" class="grid"/>
<line x1="254" y1="234" x2="254" y2="26" class="grid"/>
<line x1="46" y1="234" x2="254" y2="234" class="grid"/>
<line x1="46" y1="208" x2="254" y2="208" class="grid"/>
<line x1="46" y1="182" x2="254" y2="182" class="grid"/>
<line x1="46" y1="156" x2="254" y2="156" class="grid"/>
<line x1="46" y1="130" x2="254" y2="130" class="grid"/>
<line x1="46" y1="104" x2="254" y2="104" class="grid"/>
<line x1="46" y1="78" x2="254" y2="78" class="grid"/>
<line x1="46" y1="52" x2="254" y2="52" class="grid"/>
<line x1="46" y1="26" x2="254" y2="26" class="grid"/>
<line x1="38" y1="130" x2="270" y2="130" class="axis arrow"/>
<line x1="150" y1="242" x2="150" y2="10" class="axis arrow"/>
<text x="278" y="135" class="lbl" text-anchor="middle">x</text>
<text x="162" y="18" class="lbl" text-anchor="middle">y</text>
<text x="46" y="145" class="num small" text-anchor="middle">−4</text>
<text x="72" y="145" class="num small" text-anchor="middle">−3</text>
<text x="98" y="145" class="num small" text-anchor="middle">−2</text>
<text x="124" y="145" class="num small" text-anchor="middle">−1</text>
<text x="176" y="145" class="num small" text-anchor="middle">1</text>
<text x="202" y="145" class="num small" text-anchor="middle">2</text>
<text x="228" y="145" class="num small" text-anchor="middle">3</text>
<text x="254" y="145" class="num small" text-anchor="middle">4</text>
<text x="143" y="238" class="num small" text-anchor="end">−4</text>
<text x="143" y="212" class="num small" text-anchor="end">−3</text>
<text x="143" y="186" class="num small" text-anchor="end">−2</text>
<text x="143" y="160" class="num small" text-anchor="end">−1</text>
<text x="143" y="108" class="num small" text-anchor="end">1</text>
<text x="143" y="82" class="num small" text-anchor="end">2</text>
<text x="143" y="56" class="num small" text-anchor="end">3</text>
<text x="143" y="30" class="num small" text-anchor="end">4</text>
<text x="160" y="145" class="lbl small" text-anchor="middle">O</text>
<line x1="46" y1="234" x2="254" y2="26" class="dash hl s1"/>
<text x="260" y="23" class="lbl tB s1" text-anchor="start">y = x</text>
<text x="87.6" y="67.6" class="lbl b tA s2" text-anchor="middle">x &lt; y</text>
<circle cx="176" cy="52" r="3.5" class="dot s3"/>
<text x="176" y="43" class="num small b tA s3" text-anchor="middle">(1, 3)</text>
<circle cx="228" cy="104" r="3.5" class="dot s4"/>
<text x="228" y="95" class="num small b tB s4" text-anchor="middle">(3, 1)</text>
</svg>
:::

$L$ একটি অন্বয়, কিন্তু ফাংশন নয়: একই $x=1$ এর জন্য $(1,2),(1,3),(1,4)$ সবই $L$ এ আছে।
:::
:::

### কোন অন্বয় ফাংশন, কোনটি নয়

::: steps তীরচিত্র দেখে ফাংশন চেনা
1. **বাম সেট দেখো:** ডান সেটের কথা আপাতত ভুলে যাও।
2. **তীর গোনো:** বাম সেটের প্রত্যেক সদস্য থেকে কয়টি তীর বেরিয়েছে, তা গোনো।
3. **সিদ্ধান্ত নাও:** প্রত্যেকের ঠিক $1$টি হলে ফাংশন। কারও $0$টি বা একাধিক হলে ফাংশন নয়।
:::

::: example উদাহরণ ২৬
নিচের কোন অন্বয়টি ফাংশন নয়? যুক্তি দাও।

::: fig চিত্র: $X$ থেকে $Y$ তে চারটি অন্বয়
<svg viewBox="0 0 562 170" width="540" class="anim">
<ellipse cx="36" cy="82" rx="25" ry="58" class="fillA sA"/>
<ellipse cx="112" cy="82" rx="25" ry="58" class="fillC sC"/>
<text x="36" y="16" class="lbl" text-anchor="middle">X</text>
<text x="112" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="36" y="63" class="num" text-anchor="middle">1</text>
<text x="36" y="87" class="num" text-anchor="middle">2</text>
<text x="36" y="111" class="num" text-anchor="middle">3</text>
<text x="112" y="63" class="num" text-anchor="middle">2</text>
<text x="112" y="87" class="num" text-anchor="middle">4</text>
<text x="112" y="111" class="num" text-anchor="middle">5</text>
<line x1="49" y1="58" x2="99" y2="58" class="arrow thin s1"/>
<line x1="49" y1="82" x2="99" y2="82" class="arrow thin s1"/>
<line x1="49" y1="82" x2="99" y2="106" class="arrow thin s1"/>
<line x1="49" y1="106" x2="99" y2="82" class="arrow thin s1"/>
<line x1="49" y1="106" x2="99" y2="106" class="arrow thin s1"/>
<text x="74" y="160" class="bn small" text-anchor="middle">চিত্র ১</text>
<ellipse cx="174" cy="82" rx="25" ry="58" class="fillA sA"/>
<ellipse cx="250" cy="82" rx="25" ry="58" class="fillC sC"/>
<text x="174" y="16" class="lbl" text-anchor="middle">X</text>
<text x="250" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="174" y="63" class="num" text-anchor="middle">1</text>
<text x="174" y="87" class="num" text-anchor="middle">2</text>
<text x="174" y="111" class="num" text-anchor="middle">3</text>
<text x="250" y="63" class="num" text-anchor="middle">2</text>
<text x="250" y="87" class="num" text-anchor="middle">4</text>
<text x="250" y="111" class="num" text-anchor="middle">7</text>
<line x1="187" y1="58" x2="237" y2="58" class="arrow thin s2"/>
<line x1="187" y1="82" x2="237" y2="82" class="arrow thin s2"/>
<line x1="187" y1="106" x2="237" y2="106" class="arrow thin s2"/>
<text x="212" y="160" class="bn small" text-anchor="middle">চিত্র ২</text>
<ellipse cx="312" cy="82" rx="25" ry="58" class="fillA sA"/>
<ellipse cx="388" cy="82" rx="25" ry="58" class="fillC sC"/>
<text x="312" y="16" class="lbl" text-anchor="middle">X</text>
<text x="388" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="312" y="63" class="num" text-anchor="middle">1</text>
<text x="312" y="87" class="num" text-anchor="middle">2</text>
<text x="312" y="111" class="num" text-anchor="middle">3</text>
<text x="388" y="51" class="num" text-anchor="middle">2</text>
<text x="388" y="75" class="num" text-anchor="middle">4</text>
<text x="388" y="99" class="num" text-anchor="middle">7</text>
<text x="388" y="123" class="num" text-anchor="middle">8</text>
<line x1="325" y1="58" x2="375" y2="46" class="arrow thin s3"/>
<line x1="325" y1="82" x2="375" y2="94" class="arrow thin s3"/>
<line x1="325" y1="106" x2="375" y2="118" class="arrow thin s3"/>
<text x="350" y="160" class="bn small" text-anchor="middle">চিত্র ৩</text>
<ellipse cx="450" cy="82" rx="25" ry="58" class="fillA sA"/>
<ellipse cx="526" cy="82" rx="25" ry="58" class="fillC sC"/>
<text x="450" y="16" class="lbl" text-anchor="middle">X</text>
<text x="526" y="16" class="lbl" text-anchor="middle">Y</text>
<text x="450" y="63" class="num" text-anchor="middle">1</text>
<text x="450" y="87" class="num" text-anchor="middle">2</text>
<text x="450" y="111" class="num" text-anchor="middle">3</text>
<text x="526" y="63" class="num" text-anchor="middle">8</text>
<text x="526" y="111" class="num" text-anchor="middle">2</text>
<line x1="463" y1="58" x2="513" y2="58" class="arrow thin s4"/>
<line x1="463" y1="82" x2="513" y2="106" class="arrow thin s4"/>
<line x1="463" y1="106" x2="513" y2="106" class="arrow thin s4"/>
<text x="488" y="160" class="bn small" text-anchor="middle">চিত্র ৪</text>
</svg>
:::

::: sol
$X$ এর প্রত্যেক সদস্য থেকে বের হওয়া তীর লিখি:

| চিত্র | $1$ থেকে | $2$ থেকে | $3$ থেকে | ফাংশন? |
|---|---|---|---|---|
| ১ | $2$ | $4,\ 5$ | $4,\ 5$ | না |
| ২ | $2$ | $4$ | $7$ | হ্যাঁ |
| ৩ | $2$ | $7$ | $8$ | হ্যাঁ |
| ৪ | $8$ | $2$ | $2$ | হ্যাঁ |

চিত্র ১-এ $2\to4,\ 2\to5$ এবং $3\to4,\ 3\to5$; অর্থাৎ $2$ ও $3$ প্রত্যেকের দুটি করে প্রতিবিম্ব। ফাংশনে একটি সদস্যের প্রতিবিম্ব একটিই হয়।

**উত্তর:** চিত্র ১ (সবচেয়ে বামেরটি) ফাংশন নয়; বাকি তিনটি ফাংশন।
:::
:::

::: warn
- চিত্র ৩-এ $Y$ এর $4$ এর কাছে কোনো তীর আসেনি। তাতে ফাংশন হতে বাধা নেই; ফাংশনটি শুধু সার্বিক নয়।
- চিত্র ৪-এ $2$ ও $3$ দুজনেই $2$ তে গেছে। তাতেও বাধা নেই; ফাংশনটি শুধু এক-এক নয়।

নিষেধ কেবল **বাম** দিকের জন্য: একজন থেকে একাধিক তীর, বা একটিও নয়।
:::
