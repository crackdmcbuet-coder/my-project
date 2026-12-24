## অনুশীলনী ১.৩

::: tip এই অনুশীলনীতে যা যা লাগবে
- **গ.সা.গু. (মৌলিক গুণনীয়কে):** যে মৌলিক গুণনীয়কগুলো **সব** সংখ্যায় আছে, সেগুলো **সর্বনিম্ন যতবার** আছে, ততবার নিয়ে গুণ করো।
- **গ.সা.গু. (ভাগ প্রক্রিয়ায়):** বড় সংখ্যাকে ছোটটি দিয়ে ভাগ করো, তারপর ভাগশেষ দিয়ে আগের ভাজককে ভাগ করে চলো। ভাগশেষ $0$ হলে **শেষ ভাজক** হলো গ.সা.গু.।
- **ল.সা.গু.:** প্রতিটি মৌলিক গুণনীয়ক **সর্বোচ্চ যতবার** আছে, ততবার নিয়ে গুণ করো; অথবা ইউক্লিডীয় পদ্ধতিতে ভাজকগুলো ও শেষ সারির সংখ্যাগুলো গুণ করো।
- "কোন **বৃহত্তম** সংখ্যা **দ্বারা** ভাগ করলে" থাকলে গ.সা.গু.; "কোন **ক্ষুদ্রতম** সংখ্যা**কে** ভাগ করলে" থাকলে ল.সা.গু.।
- দুইটি সংখ্যার গুণফল $=$ গ.সা.গু. $\times$ ল.সা.গু.
:::

::: q ১
মৌলিক গুণনীয়কের সাহায্যে গ.সা.গু. নির্ণয় করো:

(ক) $144, 240, 612$  (খ) $525, 495, 570$  (গ) $2666, 9699$
:::
::: sol
প্রতিটি সংখ্যাকে মৌলিক সংখ্যা দিয়ে ভাগ করতে করতে ভেঙে ফেলি। তারপর যে মৌলিক গুণনীয়কগুলো সব সংখ্যায় আছে, সেগুলো গুণ করি।

<div style="break-inside:avoid">

**(ক)** $$\begin{array}{r|l}2 & 144 \\ \hline 2 & 72 \\ \hline 2 & 36 \\ \hline 2 & 18 \\ \hline 3 & 9 \\ \hline & 3\end{array}\qquad \begin{array}{r|l}2 & 240 \\ \hline 2 & 120 \\ \hline 2 & 60 \\ \hline 2 & 30 \\ \hline 3 & 15 \\ \hline & 5\end{array}\qquad \begin{array}{r|l}2 & 612 \\ \hline 2 & 306 \\ \hline 3 & 153 \\ \hline 3 & 51 \\ \hline & 17\end{array}$$
$$\begin{aligned}
144 &= 2\times 2\times 2\times 2\times 3\times 3 \\
240 &= 2\times 2\times 2\times 2\times 3\times 5 \\
612 &= 2\times 2\times 3\times 3\times 17
\end{aligned}$$
$2$ তিনটি সংখ্যাতেই আছে অন্তত দুইবার ($612$-এ ঠিক দুইবার), আর $3$ আছে অন্তত একবার ($240$-এ ঠিক একবার)।

</div>

$\therefore$ গ.সা.গু. $= 2\times 2\times 3 = 12$

<div style="break-inside:avoid">

**(খ)** $$\begin{array}{r|l}3 & 525 \\ \hline 5 & 175 \\ \hline 5 & 35 \\ \hline & 7\end{array}\qquad \begin{array}{r|l}3 & 495 \\ \hline 3 & 165 \\ \hline 5 & 55 \\ \hline & 11\end{array}\qquad \begin{array}{r|l}2 & 570 \\ \hline 3 & 285 \\ \hline 5 & 95 \\ \hline & 19\end{array}$$
$$\begin{aligned}
525 &= 3\times 5\times 5\times 7 \\
495 &= 3\times 3\times 5\times 11 \\
570 &= 2\times 3\times 5\times 19
\end{aligned}$$
তিনটি সংখ্যাতেই আছে একটি $3$ ও একটি $5$।

</div>

$\therefore$ গ.সা.গু. $= 3\times 5 = 15$

<div style="break-inside:avoid">

**(গ)** $$\begin{array}{r|l}2 & 2666 \\ \hline 31 & 1333 \\ \hline & 43\end{array}\qquad \begin{array}{r|l}3 & 9699 \\ \hline 53 & 3233 \\ \hline & 61\end{array}$$
$$\begin{aligned}
2666 &= 2\times 31\times 43 \\
9699 &= 3\times 53\times 61
\end{aligned}$$
দুই সংখ্যার মধ্যে কোনো সাধারণ মৌলিক গুণনীয়ক নেই। তাই এদের সাধারণ গুণনীয়ক শুধু $1$, অর্থাৎ সংখ্যা দুইটি সহমৌলিক।

</div>

$\therefore$ গ.সা.গু. $= 1$

**উত্তর:** (ক) $12$  (খ) $15$  (গ) $1$

::: tip বড় সংখ্যা ভাঙার কৌশল
$1333$ কে ভাঙতে $3, 5, 7, 11, 13,\ldots$ এভাবে একে একে মৌলিক সংখ্যা দিয়ে ভাগ করে দেখো। $31$ দিয়ে ভাগ মিলে যায়: $1333\div 31=43$। একইভাবে $3233\div 53=61$।
:::
:::

::: q ২
ভাগ প্রক্রিয়ায় গ.সা.গু. নির্ণয় করো:

(ক) $105, 165$  (খ) $385, 286, 418$
:::
::: sol

<div style="break-inside:avoid">

**(ক)** বড় সংখ্যা $165$ কে ছোট সংখ্যা $105$ দিয়ে ভাগ করি। এরপর প্রতিবার ভাগশেষ দিয়ে আগের ভাজককে ভাগ করি।

::: fig চিত্র: ভাগ প্রক্রিয়ায় $105$ ও $165$ এর গ.সা.গু. (শেষ ভাজক কমলা রঙে)
<svg viewBox="0 0 228 222" width="228" class="anim">
<text x="40" y="26" class="num s1" text-anchor="end">105</text>
<path d="M44 13 q5 8.5 0 17" class="thin s1"/>
<text x="82" y="26" class="num s1" text-anchor="end">165</text>
<path d="M89 13 q-5 8.5 0 17" class="thin s1"/>
<text x="93" y="26" class="num tA s2">1</text>
<text x="82" y="49" class="num s2" text-anchor="end">105</text>
<line x1="54" y1="54" x2="84" y2="54" class="thin s2"/>
<text x="82" y="72" class="num s3" text-anchor="end">60</text>
<path d="M86 59 q5 8.5 0 17" class="thin s3"/>
<text x="124" y="72" class="num s3" text-anchor="end">105</text>
<path d="M130 59 q-5 8.5 0 17" class="thin s3"/>
<text x="134" y="72" class="num tA s4">1</text>
<text x="124" y="95" class="num s4" text-anchor="end">60</text>
<line x1="95" y1="100" x2="126" y2="100" class="thin s4"/>
<text x="124" y="118" class="num s5" text-anchor="end">45</text>
<path d="M128 105 q5 8.5 0 17" class="thin s5"/>
<text x="156" y="118" class="num s5" text-anchor="end">60</text>
<path d="M162 105 q-5 8.5 0 17" class="thin s5"/>
<text x="166" y="118" class="num tA s6">1</text>
<text x="156" y="141" class="num s6" text-anchor="end">45</text>
<line x1="136" y1="146" x2="158" y2="146" class="thin s6"/>
<text x="156" y="164" class="num b tB s7" text-anchor="end">15</text>
<path d="M160 151 q5 8.5 0 17" class="thin s7"/>
<text x="188" y="164" class="num s7" text-anchor="end">45</text>
<path d="M194 151 q-5 8.5 0 17" class="thin s7"/>
<text x="198" y="164" class="num tA s8">3</text>
<text x="188" y="187" class="num s8" text-anchor="end">45</text>
<line x1="168" y1="192" x2="190" y2="192" class="thin s8"/>
<text x="188" y="210" class="num s8" text-anchor="end">0</text>
</svg>
:::

</div>

শেষ ভাজক $15$।

$\therefore$ $105$ ও $165$ এর গ.সা.গু. $15$

<div style="break-inside:avoid">

**(খ)** তিনটি সংখ্যা থাকলে আগে যেকোনো দুইটির গ.সা.গু. বের করি, তারপর সেই গ.সা.গু. দিয়ে তৃতীয় সংখ্যাকে ভাগ করি।

::: fig চিত্র: ভাগ প্রক্রিয়ায় $385$, $286$ ও $418$ এর গ.সা.গু.
<svg viewBox="0 0 363 248" width="363" class="anim">
<text x="12" y="26" class="bn s1">প্রথমে</text>
<text x="40" y="52" class="num s1" text-anchor="end">286</text>
<path d="M44 39 q5 8.5 0 17" class="thin s1"/>
<text x="82" y="52" class="num s1" text-anchor="end">385</text>
<path d="M89 39 q-5 8.5 0 17" class="thin s1"/>
<text x="93" y="52" class="num tA s2">1</text>
<text x="82" y="75" class="num s2" text-anchor="end">286</text>
<line x1="54" y1="80" x2="84" y2="80" class="thin s2"/>
<text x="82" y="98" class="num s3" text-anchor="end">99</text>
<path d="M86 85 q5 8.5 0 17" class="thin s3"/>
<text x="124" y="98" class="num s3" text-anchor="end">286</text>
<path d="M130 85 q-5 8.5 0 17" class="thin s3"/>
<text x="134" y="98" class="num tA s4">2</text>
<text x="124" y="121" class="num s4" text-anchor="end">198</text>
<line x1="95" y1="126" x2="126" y2="126" class="thin s4"/>
<text x="124" y="144" class="num s5" text-anchor="end">88</text>
<path d="M128 131 q5 8.5 0 17" class="thin s5"/>
<text x="156" y="144" class="num s5" text-anchor="end">99</text>
<path d="M162 131 q-5 8.5 0 17" class="thin s5"/>
<text x="166" y="144" class="num tA s6">1</text>
<text x="156" y="167" class="num s6" text-anchor="end">88</text>
<line x1="136" y1="172" x2="158" y2="172" class="thin s6"/>
<text x="156" y="190" class="num b tB s7" text-anchor="end">11</text>
<path d="M160 177 q5 8.5 0 17" class="thin s7"/>
<text x="188" y="190" class="num s7" text-anchor="end">88</text>
<path d="M194 177 q-5 8.5 0 17" class="thin s7"/>
<text x="198" y="190" class="num tA s8">8</text>
<text x="188" y="213" class="num s8" text-anchor="end">88</text>
<line x1="168" y1="218" x2="190" y2="218" class="thin s8"/>
<text x="188" y="236" class="num s8" text-anchor="end">0</text>
<text x="253.0" y="26" class="bn s9">আবার</text>
<text x="272" y="52" class="num b tB s9" text-anchor="end">11</text>
<path d="M276 39 q5 8.5 0 17" class="thin s9"/>
<text x="314" y="52" class="num s9" text-anchor="end">418</text>
<path d="M320 39 q-5 8.5 0 17" class="thin s9"/>
<text x="324" y="52" class="num tA s10">38</text>
<text x="314" y="75" class="num s10" text-anchor="end">418</text>
<line x1="285" y1="80" x2="316" y2="80" class="thin s10"/>
<text x="314" y="98" class="num s10" text-anchor="end">0</text>
</svg>
:::

</div>

$385$ ও $286$ এর গ.সা.গু. $11$; আর $11$ দিয়ে $418$ নিঃশেষে বিভাজ্য।

$\therefore$ $385, 286$ ও $418$ এর গ.সা.গু. $11$

**উত্তর:** (ক) $15$  (খ) $11$
:::

::: q ৩
মৌলিক গুণনীয়কের সাহায্যে ল.সা.গু. নির্ণয় করো:

(ক) $15, 25, 30$  (খ) $22, 88, 132, 198$  (গ) $24, 36, 54, 72, 96$
:::
::: sol
প্রতিটি সংখ্যা মৌলিক গুণনীয়কে ভেঙে দেখি, কোন মৌলিক সংখ্যা সর্বোচ্চ কতবার আছে। ঠিক ততবার নিয়ে গুণ করলেই ল.সা.গু.।

<div style="break-inside:avoid">

**(ক)** $$\begin{aligned}
15 &= 3\times 5 \\
25 &= 5\times 5 \\
30 &= 2\times 3\times 5
\end{aligned}$$

</div>

| সংখ্যা | $2$ আছে | $3$ আছে | $5$ আছে |
|---|---|---|---|
| $15$ | $0$ বার | $1$ বার | $1$ বার |
| $25$ | $0$ বার | $0$ বার | $2$ বার |
| $30$ | $1$ বার | $1$ বার | $1$ বার |
| **সর্বোচ্চ** | **$1$ বার** | **$1$ বার** | **$2$ বার** |

$\therefore$ ল.সা.গু. $= 2\times 3\times 5\times 5 = 150$

<div style="break-inside:avoid">

**(খ)** $$\begin{aligned}
22 &= 2\times 11 \\
88 &= 2\times 2\times 2\times 11 \\
132 &= 2\times 2\times 3\times 11 \\
198 &= 2\times 3\times 3\times 11
\end{aligned}$$

</div>

| সংখ্যা | $2$ আছে | $3$ আছে | $11$ আছে |
|---|---|---|---|
| $22$ | $1$ বার | $0$ বার | $1$ বার |
| $88$ | $3$ বার | $0$ বার | $1$ বার |
| $132$ | $2$ বার | $1$ বার | $1$ বার |
| $198$ | $1$ বার | $2$ বার | $1$ বার |
| **সর্বোচ্চ** | **$3$ বার** | **$2$ বার** | **$1$ বার** |

$\therefore$ ল.সা.গু. $= 2\times 2\times 2\times 3\times 3\times 11 = 792$

<div style="break-inside:avoid">

**(গ)** $$\begin{aligned}
24 &= 2\times 2\times 2\times 3 \\
36 &= 2\times 2\times 3\times 3 \\
54 &= 2\times 3\times 3\times 3 \\
72 &= 2\times 2\times 2\times 3\times 3 \\
96 &= 2\times 2\times 2\times 2\times 2\times 3
\end{aligned}$$

</div>

| সংখ্যা | $2$ আছে | $3$ আছে |
|---|---|---|
| $24$ | $3$ বার | $1$ বার |
| $36$ | $2$ বার | $2$ বার |
| $54$ | $1$ বার | $3$ বার |
| $72$ | $3$ বার | $2$ বার |
| $96$ | $5$ বার | $1$ বার |
| **সর্বোচ্চ** | **$5$ বার** | **$3$ বার** |

$\therefore$ ল.সা.গু. $= 2\times 2\times 2\times 2\times 2\times 3\times 3\times 3 = 864$

**উত্তর:** (ক) $150$  (খ) $792$  (গ) $864$
:::

::: q ৪
ইউক্লিডীয় পদ্ধতিতে ল.সা.গু. নির্ণয় করো:

(ক) $96, 120$  (খ) $35, 49, 91$  (গ) $33, 55, 60, 80, 90$
:::
::: sol
কমপক্ষে দুইটি সংখ্যাকে ভাগ করা যায় এমন মৌলিক সংখ্যা দিয়ে ভাগ করি। যে সংখ্যা বিভাজ্য নয়, সেটি নিচের সারিতে অপরিবর্তিত নামিয়ে লিখি। শেষ সারির সংখ্যাগুলো পরস্পর সহমৌলিক হলে থামি।

<div style="break-inside:avoid">

**(ক)** $$\begin{array}{r|l}2 & 96,\ 120 \\ \hline 2 & 48,\ 60 \\ \hline 2 & 24,\ 30 \\ \hline 3 & 12,\ 15 \\ \hline & 4,\ 5\end{array}$$

</div>

$\therefore$ ল.সা.গু. $= 2\times 2\times 2\times 3\times 4\times 5 = 480$

<div style="break-inside:avoid">

**(খ)** $$\begin{array}{r|l}7 & 35,\ 49,\ 91 \\ \hline & 5,\ 7,\ 13\end{array}$$

</div>

$\therefore$ ল.সা.গু. $= 7\times 5\times 7\times 13 = 3185$

<div style="break-inside:avoid">

**(গ)** $$\begin{array}{r|l}2 & 33,\ 55,\ 60,\ 80,\ 90 \\ \hline 2 & 33,\ 55,\ 30,\ 40,\ 45 \\ \hline 3 & 33,\ 55,\ 15,\ 20,\ 45 \\ \hline 5 & 11,\ 55,\ 5,\ 20,\ 15 \\ \hline 11 & 11,\ 11,\ 1,\ 4,\ 3 \\ \hline & 1,\ 1,\ 1,\ 4,\ 3\end{array}$$

</div>

$\therefore$ ল.সা.গু. $= 2\times 2\times 3\times 5\times 11\times 4\times 3 = 7920$

(শেষ সারির $1$ গুণ করলে গুণফল বদলায় না, তাই $1$ লেখা হয়নি।)

**উত্তর:** (ক) $480$  (খ) $3185$  (গ) $7920$
:::
