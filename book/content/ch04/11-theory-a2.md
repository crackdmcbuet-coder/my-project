### তিন পদের বর্গ: $(a+b+c)^{২}$

এবার বাহুটিকে তিন টুকরো করি: $a$, $b$ ও $c$। তাহলে বর্গাকার জমির প্রতিটি বাহু $(a+b+c)$। দুটি খাড়া ও দুটি আড়াআড়ি দাগ টানলে জমিটি $৩ \times ৩ = ৯$টি ঘরে ভাগ হয়।

<svg viewBox="0 0 340 300" width="340" data-caption="চিত্র: (a + b + c) বাহুর বর্গক্ষেত্রকে ৯টি অংশে ভাগ করা হয়েছে">
<rect x="80" y="50" width="100" height="100" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5"/>
<rect x="180" y="50" width="70" height="100" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5"/>
<rect x="250" y="50" width="50" height="100" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5"/>
<rect x="80" y="150" width="100" height="70" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5"/>
<rect x="180" y="150" width="70" height="70" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5"/>
<rect x="250" y="150" width="50" height="70" fill="#ede9fe" stroke="#1e293b" stroke-width="1.5"/>
<rect x="80" y="220" width="100" height="50" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5"/>
<rect x="180" y="220" width="70" height="50" fill="#ede9fe" stroke="#1e293b" stroke-width="1.5"/>
<rect x="250" y="220" width="50" height="50" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5"/>
<text x="122" y="106" font-size="15" font-style="italic">a<tspan dy="-6" font-size="10">২</tspan></text>
<text x="206" y="106" font-size="15" font-style="italic">ab</text>
<text x="266" y="106" font-size="15" font-style="italic">ac</text>
<text x="122" y="190" font-size="15" font-style="italic">ab</text>
<text x="207" y="190" font-size="15" font-style="italic">b<tspan dy="-6" font-size="10">২</tspan></text>
<text x="266" y="190" font-size="15" font-style="italic">bc</text>
<text x="122" y="250" font-size="15" font-style="italic">ac</text>
<text x="206" y="250" font-size="15" font-style="italic">bc</text>
<text x="267" y="250" font-size="15" font-style="italic">c<tspan dy="-6" font-size="10">২</tspan></text>
<text x="126" y="43" font-size="14" font-style="italic">a</text>
<text x="211" y="43" font-size="14" font-style="italic">b</text>
<text x="271" y="43" font-size="14" font-style="italic">c</text>
<text x="64" y="105" font-size="14" font-style="italic">a</text>
<text x="64" y="190" font-size="14" font-style="italic">b</text>
<text x="64" y="250" font-size="14" font-style="italic">c</text>
<line x1="80" y1="20" x2="300" y2="20" stroke="#1e293b" stroke-width="1.2"/>
<line x1="80" y1="15" x2="80" y2="25" stroke="#1e293b" stroke-width="1.2"/>
<line x1="300" y1="15" x2="300" y2="25" stroke="#1e293b" stroke-width="1.2"/>
<text x="160" y="14" font-size="13" font-style="italic">a + b + c</text>
</svg>

**পুরো জমির ক্ষেত্রফল** $= (a+b+c) \times (a+b+c) = (a+b+c)^{২}$

**৯টি ঘরের ক্ষেত্রফল যোগ করলে** (ছবি থেকে সারি ধরে ধরে পড়ো):

$$\begin{aligned}
& a^{২} + ab + ac + ab + b^{২} + bc + ac + bc + c^{২} \\
&= a^{২} + b^{২} + c^{২} + ২ab + ২bc + ২ca
\end{aligned}$$

লক্ষ করো: কোনাকুনি তিনটি ঘরে তিনটি বর্গ ($a^{২}$, $b^{২}$, $c^{২}$), আর বাকি ছয়টি ঘরে $ab$, $bc$, $ca$ — প্রতিটি **দুবার করে**।

দুইভাবে মাপা ক্ষেত্রফল সমান, তাই:

::: formula তিন পদের বর্গের সূত্র
$$(a+b+c)^{২} = a^{২} + b^{২} + c^{২} + ২ab + ২bc + ২ca$$

**কথায়:** তিনটি রাশির যোগফলের বর্গ = তিনটির বর্গের যোগফল $+$ প্রতি জোড়ার গুণফলের দ্বিগুণ।
:::

গুণ করেও একই ফল আসে:

$$\begin{aligned}
(a+b+c)^{২} &= a(a+b+c) + b(a+b+c) + c(a+b+c) \\
&= a^{২} + ab + ac + ab + b^{২} + bc + ca + bc + c^{২} \\
&= a^{২} + b^{২} + c^{২} + ২ab + ২bc + ২ca
\end{aligned}$$

::: tip মনে রাখার উপায়
প্রথমে **তিনটি বর্গ**, তারপর **তিনটি জোড়া** — (১ম, ২য়), (২য়, ৩য়), (৩য়, ১ম) — প্রতিটি জোড়ার গুণফলের $২$ গুণ। মোট $৬$টি পদ হবে; গুনে দেখে নাও কোনোটি বাদ পড়ল কি না।
:::

::: warn বিয়োগ চিহ্ন থাকলে
কোনো পদের আগে বিয়োগ থাকলে সেটিকে **চিহ্নসহ** ধরো। যেমন $(a-b+c)^{২}$-এ ২য় রাশি হলো $-b$। তখন

- বর্গের পদ তিনটি সবসময় যোগ: $(-b)^{২} = b^{২}$
- জোড়ার গুণফলে চিহ্নের নিয়ম খাটবে: $২ \times a \times (-b) = -২ab$, $২ \times (-b) \times c = -২bc$
:::

::: example উদাহরণ ১৪
$২x + ৩y + ৫z$ এর বর্গ নির্ণয় করো।

::: sol
ধরি, $২x = a$, $৩y = b$ এবং $৫z = c$।

$$\begin{aligned}
\text{প্রদত্ত রাশির বর্গ} &= (a+b+c)^{২} \\
&= a^{২} + b^{২} + c^{২} + ২ab + ২bc + ২ac
\end{aligned}$$

এখন $a$, $b$, $c$-এর মান বসাই:

$$\begin{aligned}
(২x+৩y+৫z)^{২} &= (২x)^{২} + (৩y)^{২} + (৫z)^{২} \\
&\quad + ২ \times ২x \times ৩y + ২ \times ৩y \times ৫z + ২ \times ২x \times ৫z \\
&= ৪x^{২} + ৯y^{২} + ২৫z^{২} + ১২xy + ৩০yz + ২০xz
\end{aligned}$$

**উত্তর:** $৪x^{২} + ৯y^{২} + ২৫z^{২} + ১২xy + ৩০yz + ২০xz$
:::
:::

::: example উদাহরণ ১৫
$৫a - ৬b - ৭c$ এর বর্গ নির্ণয় করো।

::: sol
**প্রথম পদ্ধতি (দুই পদ বানিয়ে):** শেষের দুটি পদকে একসাথে বন্ধনীতে নিলে রাশিটি দুই পদের বিয়োগ হয়ে যায়: $৫a - ৬b - ৭c = ৫a - (৬b + ৭c)$। এবার সূত্র ২:

$$\begin{aligned}
(৫a-৬b-৭c)^{২} &= \{৫a - (৬b+৭c)\}^{২} \\
&= (৫a)^{২} - ২ \times ৫a \times (৬b+৭c) + (৬b+৭c)^{২} \\
&= ২৫a^{২} - ১০a(৬b+৭c) + (৬b)^{২} + ২ \times ৬b \times ৭c + (৭c)^{২} \\
&= ২৫a^{২} - ৬০ab - ৭০ac + ৩৬b^{২} + ৮৪bc + ৪৯c^{২} \\
&= ২৫a^{২} + ৩৬b^{২} + ৪৯c^{২} - ৬০ab + ৮৪bc - ৭০ac
\end{aligned}$$

**বিকল্প পদ্ধতি (তিন পদের সূত্র দিয়ে):** $(x+y+z)^{২} = x^{২} + y^{২} + z^{২} + ২xy + ২yz + ২xz$ সূত্রে $x = ৫a$, $y = -৬b$, $z = -৭c$ ধরি।

$$\begin{aligned}
(৫a-৬b-৭c)^{২} &= (৫a)^{২} + (-৬b)^{২} + (-৭c)^{২} + ২ \times (৫a) \times (-৬b) \\
&\quad + ২ \times (-৬b) \times (-৭c) + ২ \times (৫a) \times (-৭c) \\
&= ২৫a^{২} + ৩৬b^{২} + ৪৯c^{২} - ৬০ab + ৮৪bc - ৭০ac
\end{aligned}$$

দুই পদ্ধতিতেই একই উত্তর। $২ \times (-৬b) \times (-৭c) = +৮৪bc$ — দুটি ঋণাত্মকের গুণফল ধনাত্মক, তাই $bc$-এর পদটি যোগ হয়েছে।

**উত্তর:** $২৫a^{২} + ৩৬b^{২} + ৪৯c^{২} - ৬০ab + ৮৪bc - ৭০ac$
:::
:::

::: work কাজ (পাঠ্যবইয়ের পৃষ্ঠা ৫৩)
সূত্রের সাহায্যে বর্গ নির্ণয় করো: &emsp; ১. $ax + by + c$ &emsp; ২. $৪x + ৫y - ৭z$

::: sol ১-এর সমাধান
তিন পদের সূত্রে ১ম রাশি $ax$, ২য় রাশি $by$, ৩য় রাশি $c$।

$$\begin{aligned}
(ax+by+c)^{২} &= (ax)^{২} + (by)^{২} + c^{২} + ২ \times ax \times by \\
&\quad + ২ \times by \times c + ২ \times c \times ax \\
&= a^{২}x^{২} + b^{২}y^{২} + c^{২} + ২abxy + ২bcy + ২cax
\end{aligned}$$

**উত্তর:** $a^{২}x^{২} + b^{২}y^{২} + c^{২} + ২abxy + ২bcy + ২cax$
:::

::: sol ২-এর সমাধান
১ম রাশি $৪x$, ২য় রাশি $৫y$, ৩য় রাশি $-৭z$ (চিহ্নসহ)।

$$\begin{aligned}
(৪x+৫y-৭z)^{২} &= (৪x)^{২} + (৫y)^{২} + (-৭z)^{২} + ২ \times ৪x \times ৫y \\
&\quad + ২ \times ৫y \times (-৭z) + ২ \times (-৭z) \times ৪x \\
&= ১৬x^{২} + ২৫y^{২} + ৪৯z^{২} + ৪০xy - ৭০yz - ৫৬zx
\end{aligned}$$

**উত্তর:** $১৬x^{২} + ২৫y^{২} + ৪৯z^{২} + ৪০xy - ৭০yz - ৫৬zx$
:::
:::
