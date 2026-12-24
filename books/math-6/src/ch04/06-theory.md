## ৪.৪ সদৃশ ও বিসদৃশ পদ

পদ, সহগ আর সূচক তুমি এখন চেনো। এবার শিখব দুটি পদ "একই জাতের" কি না, তা কীভাবে চেনা যায়। বীজগণিতীয় রাশির যোগ ও বিয়োগ করতে হলে এটি আগে জানা চাই।

### সদৃশ পদ কী

::: concept একই জাতের জিনিস একসাথে গোনা যায়
ঝুড়িতে $3$টি আপেল আছে, আরও $2$টি আপেল রাখলে। এখন এক কথায় বলা যায়, $5$টি আপেল। কিন্তু $3$টি আপেলের সাথে $2$টি আম রাখলে "$5$টি আপেল" বা "$5$টি আম" কোনোটিই বলা যায় না।

বীজগণিতের পদও এমন। $3x$ ও $2x$ দুটিই $x$ জাতের। কিন্তু $3x$ ও $2y$ আলাদা জাতের। পদের **জাত** ঠিক করে তার অক্ষর অংশ; সামনের সংখ্যাটি শুধু বলে, সেই জিনিস **কয়টি** আছে।
:::

::: fig চিত্র: একই জাতের জিনিস আর আলাদা জাতের জিনিস
<svg viewBox="0 0 520 190" width="480" class="anim">
<rect x="8" y="8" width="244" height="174" rx="6" class="fillW sC"/>
<rect x="268" y="8" width="244" height="174" rx="6" class="fillW sB"/>
<circle cx="38" cy="62" r="11" class="fillB sB s1"/><line x1="38" y1="51" x2="42" y2="44" class="sC s1"/>
<circle cx="66" cy="62" r="11" class="fillB sB s1"/><line x1="66" y1="51" x2="70" y2="44" class="sC s1"/>
<circle cx="94" cy="62" r="11" class="fillB sB s1"/><line x1="94" y1="51" x2="98" y2="44" class="sC s1"/>
<text x="66" y="100" class="bn s1" text-anchor="middle">৩টি আপেল</text>
<text x="128" y="68" class="num big s1" text-anchor="middle">+</text>
<circle cx="170" cy="62" r="11" class="fillB sB s1"/><line x1="170" y1="51" x2="174" y2="44" class="sC s1"/>
<circle cx="198" cy="62" r="11" class="fillB sB s1"/><line x1="198" y1="51" x2="202" y2="44" class="sC s1"/>
<text x="184" y="100" class="bn s1" text-anchor="middle">২টি আপেল</text>
<text x="130" y="136" class="bn b tC s2" text-anchor="middle">একই জিনিস</text>
<text x="130" y="162" class="bn s2" text-anchor="middle">একসাথে ৫টি আপেল</text>
<circle cx="298" cy="62" r="11" class="fillB sB s3"/><line x1="298" y1="51" x2="302" y2="44" class="sC s3"/>
<circle cx="326" cy="62" r="11" class="fillB sB s3"/><line x1="326" y1="51" x2="330" y2="44" class="sC s3"/>
<circle cx="354" cy="62" r="11" class="fillB sB s3"/><line x1="354" y1="51" x2="358" y2="44" class="sC s3"/>
<text x="326" y="100" class="bn s3" text-anchor="middle">৩টি আপেল</text>
<text x="388" y="68" class="num big s3" text-anchor="middle">+</text>
<ellipse cx="430" cy="62" rx="9" ry="13" class="fillC sC s3"/><line x1="430" y1="49" x2="427" y2="43" class="sC s3"/>
<ellipse cx="458" cy="62" rx="9" ry="13" class="fillC sC s3"/><line x1="458" y1="49" x2="455" y2="43" class="sC s3"/>
<text x="444" y="100" class="bn s3" text-anchor="middle">২টি আম</text>
<text x="390" y="136" class="bn b tB s4" text-anchor="middle">আলাদা জিনিস</text>
<text x="390" y="162" class="bn s4" text-anchor="middle">আলাদাই লিখতে হয়</text>
</svg>
:::

$7a^2bx$ ও $8a^2bx$ পদ দুটি পাশাপাশি রেখে দেখো:

| পদ | সাংখ্যিক সহগ | অক্ষর অংশ |
|---|---|---|
| $7a^2bx$ | $7$ | $a^2bx$ |
| $8a^2bx$ | $8$ | $a^2bx$ |

অক্ষর অংশ হুবহু এক; পার্থক্য কেবল $7$ আর $8$-এ। তাই পদ দুটি সদৃশ।

::: formula সদৃশ ও বিসদৃশ পদের সংজ্ঞা
**সদৃশ পদ:** এক বা একাধিক বীজগণিতীয় রাশির যেসব পদের মধ্যে পার্থক্য শুধু সাংখ্যিক সহগে, তারা সদৃশ পদ। অর্থাৎ তাদের অক্ষরগুলো একই এবং প্রতিটি অক্ষরের সূচকও একই।

**বিসদৃশ পদ:** পদগুলো সদৃশ না হলে তারা বিসদৃশ পদ।
:::

এবার $9ax$ ও $9ay$ দেখো। দুটিরই সাংখ্যিক সহগ $9$। কিন্তু একটির অক্ষর অংশ $ax$, অন্যটির $ay$। তাই এরা **বিসদৃশ**।

::: warn সহগ দেখে জাত ঠিক কোরো না
"সামনের সংখ্যা এক, তাই পদ দুটি সদৃশ" — এটি ভুল। $9ax$ ও $9ay$-এর সহগ সমান, তবু এরা বিসদৃশ। আবার $7a^2bx$ ও $8a^2bx$-এর সহগ আলাদা, তবু এরা সদৃশ।
:::

::: compare সদৃশ পদ বনাম বিসদৃশ পদ
| কী দেখব | সদৃশ পদ | বিসদৃশ পদ |
|---|---|---|
| অক্ষর | সব একই | অন্তত একটি আলাদা হতে পারে |
| অক্ষরের সূচক | প্রতিটির একই | অক্ষর একই হলে অন্তত একটির সূচক আলাদা |
| সাংখ্যিক সহগ | সমান বা আলাদা, দুটিই হতে পারে | সমান বা আলাদা, দুটিই হতে পারে |
| উদাহরণ | $5a,\ 6a$ | $5abx,\ 5aby$ |
:::

### সদৃশ না বিসদৃশ: চেনার ধাপ

::: steps দুটি পদ মিলিয়ে দেখার ধাপ
1. **সহগ সরিয়ে রাখো:** চিহ্নসহ সামনের সংখ্যাটি আলাদা করো। সংখ্যা লেখা না থাকলে সহগ $1$ বা $-1$।
2. **অক্ষর সাজাও:** বাকি অক্ষরগুলো ইংরেজি বর্ণমালার ক্রমে লেখো।
3. **অক্ষর মেলাও:** দুই পদে একই অক্ষর আছে কি? না থাকলে বিসদৃশ।
4. **সূচক মেলাও:** প্রতিটি অক্ষরের সূচক এক কি? এক হলে সদৃশ, নইলে বিসদৃশ।
:::

::: example পাঠ্যবইয়ের সদৃশ পদগুলো কেন সদৃশ
কারণসহ দেখাও যে, প্রতিটি দলের পদগুলো সদৃশ।

(i) $5a,\ 6a$ &emsp; (ii) $3a^2,\ 5a^2$ &emsp; (iii) $5abx,\ 8xab$

(iv) $2x^2ab,\ -x^2ab$ &emsp; (v) $3x^2yz,\ 5yx^2z,\ 7yzx^2$

::: sol
সহগ আলাদা করি, তারপর অক্ষরগুলো ক্রমে সাজাই।

| দল | সাংখ্যিক সহগ | সাজানো অক্ষর অংশ |
|---|---|---|
| (i) | $5,\ 6$ | দুটিতেই $a$ |
| (ii) | $3,\ 5$ | দুটিতেই $a^2$ |
| (iii) | $5,\ 8$ | দুটিতেই $abx$ |
| (iv) | $2,\ -1$ | দুটিতেই $abx^2$ |
| (v) | $3,\ 5,\ 7$ | তিনটিতেই $x^2yz$ |

প্রতি দলে পার্থক্য শুধু সাংখ্যিক সহগে।

**উত্তর:** প্রতিটি দলের পদগুলো সদৃশ।
:::
:::

(v) নম্বর দলটি দেখতে সবচেয়ে গোলমেলে। ছবিতে দেখো, সাজিয়ে নিলে কত সহজ হয়ে যায়।

::: fig চিত্র: অক্ষর সাজিয়ে নিলে সদৃশ পদ চেনা যায়
<svg viewBox="0 0 520 226" width="480" class="anim">
<text x="70" y="22" class="bn b" text-anchor="middle">দেওয়া পদ</text>
<text x="200" y="22" class="bn b" text-anchor="middle">সহগ</text>
<text x="330" y="22" class="bn b" text-anchor="middle">অক্ষর অংশ</text>
<text x="330" y="40" class="bn small" text-anchor="middle">(x, y, z ক্রমে সাজানো)</text>
<rect x="20" y="54" width="100" height="32" rx="6" class="fillW"/>
<text x="70" y="76" class="lbl" text-anchor="middle">3x²yz</text>
<line x1="126" y1="70" x2="168" y2="70" class="arrow s1"/>
<rect x="176" y="54" width="48" height="32" rx="6" class="fillB sB s1"/>
<text x="200" y="76" class="num tB s1" text-anchor="middle">3</text>
<text x="235" y="75" class="num s1" text-anchor="middle">×</text>
<rect x="254" y="54" width="46" height="32" rx="6" class="fillA sA s1"/>
<text x="277" y="76" class="lbl tA s1" text-anchor="middle">x²</text>
<rect x="308" y="54" width="46" height="32" rx="6" class="fillA sA s1"/>
<text x="331" y="76" class="lbl tA s1" text-anchor="middle">y</text>
<rect x="362" y="54" width="46" height="32" rx="6" class="fillA sA s1"/>
<text x="385" y="76" class="lbl tA s1" text-anchor="middle">z</text>
<rect x="20" y="98" width="100" height="32" rx="6" class="fillW"/>
<text x="70" y="120" class="lbl" text-anchor="middle">5yx²z</text>
<line x1="126" y1="114" x2="168" y2="114" class="arrow s2"/>
<rect x="176" y="98" width="48" height="32" rx="6" class="fillB sB s2"/>
<text x="200" y="120" class="num tB s2" text-anchor="middle">5</text>
<text x="235" y="119" class="num s2" text-anchor="middle">×</text>
<rect x="254" y="98" width="46" height="32" rx="6" class="fillA sA s2"/>
<text x="277" y="120" class="lbl tA s2" text-anchor="middle">x²</text>
<rect x="308" y="98" width="46" height="32" rx="6" class="fillA sA s2"/>
<text x="331" y="120" class="lbl tA s2" text-anchor="middle">y</text>
<rect x="362" y="98" width="46" height="32" rx="6" class="fillA sA s2"/>
<text x="385" y="120" class="lbl tA s2" text-anchor="middle">z</text>
<rect x="20" y="142" width="100" height="32" rx="6" class="fillW"/>
<text x="70" y="164" class="lbl" text-anchor="middle">7yzx²</text>
<line x1="126" y1="158" x2="168" y2="158" class="arrow s3"/>
<rect x="176" y="142" width="48" height="32" rx="6" class="fillB sB s3"/>
<text x="200" y="164" class="num tB s3" text-anchor="middle">7</text>
<text x="235" y="163" class="num s3" text-anchor="middle">×</text>
<rect x="254" y="142" width="46" height="32" rx="6" class="fillA sA s3"/>
<text x="277" y="164" class="lbl tA s3" text-anchor="middle">x²</text>
<rect x="308" y="142" width="46" height="32" rx="6" class="fillA sA s3"/>
<text x="331" y="164" class="lbl tA s3" text-anchor="middle">y</text>
<rect x="362" y="142" width="46" height="32" rx="6" class="fillA sA s3"/>
<text x="385" y="164" class="lbl tA s3" text-anchor="middle">z</text>
<rect x="246" y="48" width="170" height="132" rx="8" class="dash sC s4"/>
<text x="426" y="106" class="bn tC s4" text-anchor="start">তিনটিই</text>
<text x="426" y="126" class="bn tC s4" text-anchor="start">হুবহু এক</text>
<text x="260" y="210" class="bn b tC s5" text-anchor="middle">শুধু সহগ আলাদা, তাই তিনটি পদ সদৃশ</text>
</svg>
:::

::: example পাঠ্যবইয়ের বিসদৃশ পদগুলো কেন বিসদৃশ
কারণসহ দেখাও যে, প্রতিটি দলের পদগুলো বিসদৃশ।

(i) $3xy^2,\ 3x^2y$ &emsp; (ii) $5abx,\ 5aby$

(iii) $ax^2y^2,\ bx^2y^2z,\ cxy^2$ &emsp; (iv) $ax^3yz,\ bxy^2z,\ cxyz$

::: sol
| দল | অক্ষর অংশ | অমিল কোথায় |
|---|---|:---|
| (i) | $xy^2,\ x^2y$ | অক্ষর একই, কিন্তু $x$ ও $y$-এর সূচক আলাদা |
| (ii) | $abx,\ aby$ | একটিতে $x$, অন্যটিতে $y$ |
| (iii) | $ax^2y^2,\ bx^2y^2z,\ cxy^2$ | $a,\ b,\ c$ আলাদা; $z$ আছে শুধু একটিতে; $x$-এর সূচকও সব জায়গায় এক নয় |
| (iv) | $ax^3yz,\ bxy^2z,\ cxyz$ | $a,\ b,\ c$ আলাদা; $x$ ও $y$-এর সূচকও সব জায়গায় এক নয় |

(iii) ও (iv)-এ $a,\ b,\ c$ বাদ দিয়ে শুধু $x,\ y,\ z$ দেখলেও অংশগুলো মেলে না।

**উত্তর:** প্রতিটি দলের পদগুলো বিসদৃশ।
:::
:::

### লক্ষ করো: ঘাত বদলালে জাত বদলায়, ক্রম বদলালে নয়

::: concept দুটি কাছাকাছি ঘটনা
**ক্রম বদল:** $2\times 5$ আর $5\times 2$ সমান। তেমনি $a\times x^2$ আর $x^2\times a$ সমান। তাই $3ax^2$ ও $3x^2a$ **সদৃশ**।

**ঘাত বদল:** $ab^2$ মানে $a\times b\times b$, আর $a^2b$ মানে $a\times a\times b$। দুটিতে একই অক্ষর $a$ ও $b$ আছে, কিন্তু সমান সংখ্যক বার নেই। তাই $5ab^2$ ও $5a^2b$ **বিসদৃশ**, যদিও দুটিরই সহগ $5$।

(পাঠ্যবইয়ের "লক্ষ করি" অংশের কথাটির অর্থ এটিই: প্রতীক ও সহগ এক হলেও **ঘাত আলাদা হলে** পদগুলো বিসদৃশ।)
:::

::: fig চিত্র: $5ab^2$ ও $5a^2b$-কে গুণ আকারে ভেঙে দেখা
<svg viewBox="0 0 440 190" width="410" class="anim">
<text x="50" y="40" class="lbl big s1" text-anchor="middle">5ab²</text>
<text x="92" y="40" class="num s1" text-anchor="middle">=</text>
<rect x="112" y="16" width="44" height="36" rx="6" class="fillW s1"/>
<text x="134" y="40" class="num s1" text-anchor="middle">5</text>
<text x="168" y="39" class="num s1" text-anchor="middle">×</text>
<rect x="180" y="16" width="44" height="36" rx="6" class="fillA sA s1"/>
<text x="202" y="40" class="lbl tA s1" text-anchor="middle">a</text>
<text x="240" y="39" class="num s1" text-anchor="middle">×</text>
<rect x="256" y="16" width="44" height="36" rx="6" class="fillB sB s1"/>
<text x="278" y="40" class="lbl tB s1" text-anchor="middle">b</text>
<text x="316" y="39" class="num s1" text-anchor="middle">×</text>
<rect x="332" y="16" width="44" height="36" rx="6" class="fillB sB s1"/>
<text x="354" y="40" class="lbl tB s1" text-anchor="middle">b</text>
<text x="50" y="96" class="lbl big s2" text-anchor="middle">5a²b</text>
<text x="92" y="96" class="num s2" text-anchor="middle">=</text>
<rect x="112" y="72" width="44" height="36" rx="6" class="fillW s2"/>
<text x="134" y="96" class="num s2" text-anchor="middle">5</text>
<text x="168" y="95" class="num s2" text-anchor="middle">×</text>
<rect x="180" y="72" width="44" height="36" rx="6" class="fillA sA s2"/>
<text x="202" y="96" class="lbl tA s2" text-anchor="middle">a</text>
<text x="240" y="95" class="num s2" text-anchor="middle">×</text>
<rect x="256" y="72" width="44" height="36" rx="6" class="fillA sA s2"/>
<text x="278" y="96" class="lbl tA s2" text-anchor="middle">a</text>
<text x="316" y="95" class="num s2" text-anchor="middle">×</text>
<rect x="332" y="72" width="44" height="36" rx="6" class="fillB sB s2"/>
<text x="354" y="96" class="lbl tB s2" text-anchor="middle">b</text>
<rect x="250" y="8" width="56" height="108" rx="8" class="dash sD s3"/>
<text x="278" y="138" class="bn tD s3" text-anchor="middle">এখানেই অমিল</text>
<text x="220" y="172" class="bn b s4" text-anchor="middle">অক্ষর একই, কিন্তু কয়বার আছে তা আলাদা</text>
</svg>
:::

<div style="break-inside:avoid">

সংখ্যা বসিয়েও পরখ করা যায়। $a=2,\ b=3$ হলে

$$\begin{aligned}
5ab^2 &= 5\times 2\times 3\times 3 = 90 \\
5a^2b &= 5\times 2\times 2\times 3 = 60
\end{aligned}$$

</div>

<div style="break-inside:avoid">

মান আলাদা, অর্থাৎ $ab^2$ ও $a^2b$ এক জিনিস নয়। কিন্তু $a=2,\ x=3$ হলে

$$\begin{aligned}
3ax^2 &= 3\times 2\times 3\times 3 = 54 \\
3x^2a &= 3\times 3\times 3\times 2 = 54
\end{aligned}$$

</div>

$a$ ও $x$-এর অন্য যেকোনো মানেও এ দুটি সমান হবে, কারণ শুধু গুণের ক্রম বদলেছে।

::: cards মনে রাখার চারটি অবস্থা
- **শুধু সহগ আলাদা**
  $2x^2ab$ ও $-x^2ab$ — সদৃশ
- **শুধু ক্রম আলাদা**
  $3ax^2$ ও $3x^2a$ — সদৃশ
- **অক্ষর আলাদা**
  $9ax$ ও $9ay$ — বিসদৃশ
- **ঘাত আলাদা**
  $5ab^2$ ও $5a^2b$ — বিসদৃশ
:::

::: warn ঘাতটি কোন অক্ষরের, খেয়াল করো
$xy^2$-এ ঘাত $2$ শুধু $y$-এর। তাই $xy^2$ ও $y^2x$ সদৃশ, কিন্তু $xy^2$ ও $yx^2$ বিসদৃশ। অক্ষর সরালে তার ঘাতটিও সঙ্গে নিয়ে সরাও।
:::

### অনেক পদ থেকে সদৃশ পদ বাছাই

অনেকগুলো পদ থাকলে অক্ষর অংশ দেখে একেকটি ঘর বানাও, তারপর প্রতিটি পদ নিজের ঘরে রাখো।

::: fig চিত্র: ছয়টি পদকে তিন ঘরে বাছাই
<svg viewBox="0 0 520 260" width="490" class="anim">
<text x="260" y="20" class="bn b" text-anchor="middle">এলোমেলো কার্ড</text>
<rect x="14" y="32" width="72" height="34" rx="6" class="fillW"/>
<text x="50" y="55" class="lbl" text-anchor="middle">4xy</text>
<rect x="98" y="32" width="72" height="34" rx="6" class="fillW"/>
<text x="134" y="55" class="lbl" text-anchor="middle">7x</text>
<rect x="182" y="32" width="72" height="34" rx="6" class="fillW"/>
<text x="218" y="55" class="lbl" text-anchor="middle">3xy²</text>
<rect x="266" y="32" width="72" height="34" rx="6" class="fillW"/>
<text x="302" y="55" class="lbl" text-anchor="middle">−2yx</text>
<rect x="350" y="32" width="72" height="34" rx="6" class="fillW"/>
<text x="386" y="55" class="lbl" text-anchor="middle">5y²x</text>
<rect x="434" y="32" width="72" height="34" rx="6" class="fillW"/>
<text x="470" y="55" class="lbl" text-anchor="middle">½x</text>
<line x1="90" y1="76" x2="90" y2="104" class="arrow s1"/>
<rect x="14" y="110" width="152" height="112" rx="6" class="fillA sA s1"/>
<text x="90" y="134" class="bn tA s1" text-anchor="middle">অক্ষর অংশ: <tspan class="lbl">x</tspan></text>
<rect x="20" y="152" width="68" height="34" rx="6" class="fillW s2"/>
<text x="54" y="175" class="lbl s2" text-anchor="middle">7x</text>
<rect x="92" y="152" width="68" height="34" rx="6" class="fillW s2"/>
<text x="126" y="175" class="lbl s2" text-anchor="middle">½x</text>
<text x="90" y="209" class="bn small s2" text-anchor="middle">এরা সদৃশ</text>
<line x1="260" y1="76" x2="260" y2="104" class="arrow s3"/>
<rect x="184" y="110" width="152" height="112" rx="6" class="fillB sB s3"/>
<text x="260" y="134" class="bn tB s3" text-anchor="middle">অক্ষর অংশ: <tspan class="lbl">xy</tspan></text>
<rect x="190" y="152" width="68" height="34" rx="6" class="fillW s4"/>
<text x="224" y="175" class="lbl s4" text-anchor="middle">4xy</text>
<rect x="262" y="152" width="68" height="34" rx="6" class="fillW s4"/>
<text x="296" y="175" class="lbl s4" text-anchor="middle">−2yx</text>
<text x="260" y="209" class="bn small s4" text-anchor="middle">এরা সদৃশ</text>
<line x1="430" y1="76" x2="430" y2="104" class="arrow s5"/>
<rect x="354" y="110" width="152" height="112" rx="6" class="fillC sC s5"/>
<text x="430" y="134" class="bn tC s5" text-anchor="middle">অক্ষর অংশ: <tspan class="lbl">xy²</tspan></text>
<rect x="360" y="152" width="68" height="34" rx="6" class="fillW s6"/>
<text x="394" y="175" class="lbl s6" text-anchor="middle">3xy²</text>
<rect x="432" y="152" width="68" height="34" rx="6" class="fillW s6"/>
<text x="466" y="175" class="lbl s6" text-anchor="middle">5y²x</text>
<text x="430" y="209" class="bn small s6" text-anchor="middle">এরা সদৃশ</text>
<text x="260" y="248" class="bn b s7" text-anchor="middle">এক ঘরের পদ সদৃশ, ভিন্ন ঘরের পদ বিসদৃশ</text>
</svg>
:::

::: example বাড়তি উদাহরণ: দলে ভাগ করা

<div style="break-inside:avoid">

নিচের পদগুলো থেকে সদৃশ পদগুলো আলাদা আলাদা দলে লেখো:

$$6p^2q,\quad 4pq^2,\quad -qp^2,\quad 8pq,\quad 9q^2p,\quad \frac{1}{2}p^2q$$

</div>

::: sol
অক্ষরগুলো $p,\ q$ ক্রমে সাজাই: $-qp^2=-p^2q$ এবং $9q^2p=9pq^2$।

| অক্ষর অংশ | যে পদগুলো এই দলে |
|---|---|
| $p^2q$ | $6p^2q,\ -qp^2,\ \dfrac{1}{2}p^2q$ |
| $pq^2$ | $4pq^2,\ 9q^2p$ |
| $pq$ | $8pq$ |

$8pq$-এর কোনো সঙ্গী নেই; এখানে এটি বাকি সব পদের সাথে বিসদৃশ।

**উত্তর:** সদৃশ পদের দল দুটি: $6p^2q,\ -qp^2,\ \dfrac{1}{2}p^2q$ এবং $4pq^2,\ 9q^2p$।
:::
:::

::: example বাড়তি উদাহরণ: দুটি রাশির মধ্যে সদৃশ পদ খোঁজা
$4x^2y+3xy-7z$ এবং $2x^2y-yx+5xy^2$ রাশি দুটির কোন কোন পদ সদৃশ?

::: sol
প্রথম রাশির পদ: $4x^2y,\ 3xy,\ -7z$

দ্বিতীয় রাশির পদ: $2x^2y,\ -yx,\ 5xy^2$

- $4x^2y$ ও $2x^2y$: দুটিরই অক্ষর অংশ $x^2y$, তাই সদৃশ।
- $3xy$ ও $-yx$: $yx=xy$, তাই সদৃশ। সহগ $3$ ও $-1$।
- $-7z$ ও $5xy^2$: এদের অক্ষর অংশ $z$ ও $xy^2$ আর কোনো পদে নেই।

**উত্তর:** $4x^2y$ ও $2x^2y$ সদৃশ; $3xy$ ও $-yx$ সদৃশ।
:::
:::

::: example বাড়তি উদাহরণ: নিজে সদৃশ পদ তৈরি করা
$-2ab^2$-এর তিনটি সদৃশ পদ এবং একটি বিসদৃশ পদ লেখো।

::: sol
অক্ষর অংশ $ab^2$ ঠিক রেখে শুধু সহগ বদলাই: $ab^2,\ 5ab^2,\ -9ab^2$।

বিসদৃশ পদের জন্য ঘাত বা অক্ষর বদলাই: $-2a^2b$।

**উত্তর:** সদৃশ পদ $ab^2,\ 5ab^2,\ -9ab^2$; বিসদৃশ পদ $-2a^2b$। (আরও অনেক সঠিক উত্তর হতে পারে।)
:::
:::

::: tip দ্রুত চেনার উপায়
আঙুল দিয়ে সামনের সংখ্যা ও চিহ্ন ঢেকে ফেলো। যা দেখা যাচ্ছে, তা যদি দুই পদে একই হয় (অক্ষরের ক্রম আলাদা হলেও চলবে), তবে পদ দুটি সদৃশ।
:::
