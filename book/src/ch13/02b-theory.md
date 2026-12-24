### সমান্তর ধারার $n$ সংখ্যক পদের সমষ্টি

::: concept উল্টো করে বসিয়ে সমান জোড়া বানানো
$3+5+7+9+11$ ধারার নিচে একই ধারা উল্টো করে লেখো: $11+9+7+5+3$। এবার উপর-নিচ যোগ করলে প্রতি জোড়ায় $14$ হয়: $3+11$, $5+9$, $7+7$, $9+5$, $11+3$। মোট $5$ জোড়া, তাই দুইটি ধারার যোগফল $5\times 14=70$। একটি ধারার যোগফল তার অর্ধেক, $35$।
:::

::: fig চিত্র: একই ধারার দুই কপি মিলে একটি আয়ত হয়; ধারার সমষ্টি তার অর্ধেক, $\dfrac{5\times 14}{2}=35$
<svg viewBox="0 0 500 258" width="460" class="anim">
<rect x="70" y="176" width="50" height="36" class="fillA sA s1"/>
<text x="95.0" y="199.0" class="num b tA s1" text-anchor="middle">3</text>
<rect x="120" y="152" width="50" height="60" class="fillA sA s2"/>
<text x="145.0" y="187.0" class="num b tA s2" text-anchor="middle">5</text>
<rect x="170" y="128" width="50" height="84" class="fillA sA s3"/>
<text x="195.0" y="175.0" class="num b tA s3" text-anchor="middle">7</text>
<rect x="220" y="104" width="50" height="108" class="fillA sA s4"/>
<text x="245.0" y="163.0" class="num b tA s4" text-anchor="middle">9</text>
<rect x="270" y="80" width="50" height="132" class="fillA sA s5"/>
<text x="295.0" y="151.0" class="num b tA s5" text-anchor="middle">11</text>
<rect x="70" y="44" width="50" height="132" class="fillB sB s7"/>
<text x="95.0" y="115.0" class="num b tB s7" text-anchor="middle">11</text>
<rect x="120" y="44" width="50" height="108" class="fillB sB s8"/>
<text x="145.0" y="103.0" class="num b tB s8" text-anchor="middle">9</text>
<rect x="170" y="44" width="50" height="84" class="fillB sB s9"/>
<text x="195.0" y="91.0" class="num b tB s9" text-anchor="middle">7</text>
<rect x="220" y="44" width="50" height="60" class="fillB sB s10"/>
<text x="245.0" y="79.0" class="num b tB s10" text-anchor="middle">5</text>
<rect x="270" y="44" width="50" height="36" class="fillB sB s11"/>
<text x="295.0" y="67.0" class="num b tB s11" text-anchor="middle">3</text>
<rect x="70" y="44" width="250" height="168" pathLength="1" class="thick draw s13"/>
<line x1="336" y1="46" x2="336" y2="210" class="arrow2 s13"/>
<text x="346" y="132" class="num s13" text-anchor="start">a + p = 3 + 11 = 14</text>
<line x1="72" y1="228" x2="318" y2="228" class="arrow2 s13"/>
<text x="195" y="248" class="bn s13" text-anchor="middle">n = 5টি স্তম্ভ</text>
<text x="195" y="30" class="bn tB s7" text-anchor="middle">উল্টো করে বসানো একই ধারা</text>
<text x="60" y="204" class="bn tA s1" text-anchor="end">মূল ধারা</text>
</svg>
:::

জোড়ার যোগফল সমান থাকে কেন? মূল ধারায় এক ঘর ডানে গেলে পদ $d$ পরিমাণ বাড়ে, আর উল্টো ধারায় ঠিক $d$ পরিমাণ কমে। তাই জোড়ার যোগফল বদলায় না।

**সূত্র প্রতিষ্ঠা:** ধরি, সমান্তর ধারার প্রথম পদ $a$, শেষ পদ $p$, সাধারণ অন্তর $d$, পদসংখ্যা $n$ এবং $n$ সংখ্যক পদের সমষ্টি $S_n$। ধারাটি একবার সোজা, একবার উল্টো করে লিখি।

$$\begin{aligned}
S_n &= a+(a+d)+(a+2d)+\cdots+(p-2d)+(p-d)+p \quad\ldots (1) \\
S_n &= p+(p-d)+(p-2d)+\cdots+(a+2d)+(a+d)+a \quad\ldots (2)
\end{aligned}$$

::: fig চিত্র: $(1)$ ও $(2)$ উপর-নিচ যোগ করলে প্রতি ঘরে $a+p$
<svg viewBox="0 0 500 178" width="470" class="anim">
<rect x="73" y="14" width="54" height="30" rx="6" class="fillA sA s1"/>
<text x="100.0" y="34" class="lbl s1" text-anchor="middle">a</text>
<rect x="73" y="58" width="54" height="30" rx="6" class="fillB sB s2"/>
<text x="100.0" y="78" class="lbl s2" text-anchor="middle">p</text>
<line x1="100.0" y1="92" x2="100.0" y2="110" class="arrow thin s3"/>
<rect x="73" y="114" width="54" height="30" rx="6" class="fillC sC s3"/>
<text x="100.0" y="134" class="lbl s3" text-anchor="middle">a+p</text>
<rect x="133" y="14" width="54" height="30" rx="6" class="fillA sA s1"/>
<text x="160.0" y="34" class="lbl s1" text-anchor="middle">a+d</text>
<rect x="133" y="58" width="54" height="30" rx="6" class="fillB sB s2"/>
<text x="160.0" y="78" class="lbl s2" text-anchor="middle">p−d</text>
<line x1="160.0" y1="92" x2="160.0" y2="110" class="arrow thin s4"/>
<rect x="133" y="114" width="54" height="30" rx="6" class="fillC sC s4"/>
<text x="160.0" y="134" class="lbl s4" text-anchor="middle">a+p</text>
<rect x="193" y="14" width="54" height="30" rx="6" class="fillA sA s1"/>
<text x="220.0" y="34" class="lbl s1" text-anchor="middle">a+<tspan class="num">2</tspan>d</text>
<rect x="193" y="58" width="54" height="30" rx="6" class="fillB sB s2"/>
<text x="220.0" y="78" class="lbl s2" text-anchor="middle">p−<tspan class="num">2</tspan>d</text>
<line x1="220.0" y1="92" x2="220.0" y2="110" class="arrow thin s5"/>
<rect x="193" y="114" width="54" height="30" rx="6" class="fillC sC s5"/>
<text x="220.0" y="134" class="lbl s5" text-anchor="middle">a+p</text>
<rect x="253" y="14" width="54" height="30" rx="6" class="fillA sA s1"/>
<text x="280.0" y="34" class="lbl s1" text-anchor="middle">…</text>
<rect x="253" y="58" width="54" height="30" rx="6" class="fillB sB s2"/>
<text x="280.0" y="78" class="lbl s2" text-anchor="middle">…</text>
<line x1="280.0" y1="92" x2="280.0" y2="110" class="arrow thin s6"/>
<rect x="253" y="114" width="54" height="30" rx="6" class="fillC sC s6"/>
<text x="280.0" y="134" class="lbl s6" text-anchor="middle">…</text>
<rect x="313" y="14" width="54" height="30" rx="6" class="fillA sA s1"/>
<text x="340.0" y="34" class="lbl s1" text-anchor="middle">p−<tspan class="num">2</tspan>d</text>
<rect x="313" y="58" width="54" height="30" rx="6" class="fillB sB s2"/>
<text x="340.0" y="78" class="lbl s2" text-anchor="middle">a+<tspan class="num">2</tspan>d</text>
<line x1="340.0" y1="92" x2="340.0" y2="110" class="arrow thin s7"/>
<rect x="313" y="114" width="54" height="30" rx="6" class="fillC sC s7"/>
<text x="340.0" y="134" class="lbl s7" text-anchor="middle">a+p</text>
<rect x="373" y="14" width="54" height="30" rx="6" class="fillA sA s1"/>
<text x="400.0" y="34" class="lbl s1" text-anchor="middle">p−d</text>
<rect x="373" y="58" width="54" height="30" rx="6" class="fillB sB s2"/>
<text x="400.0" y="78" class="lbl s2" text-anchor="middle">a+d</text>
<line x1="400.0" y1="92" x2="400.0" y2="110" class="arrow thin s8"/>
<rect x="373" y="114" width="54" height="30" rx="6" class="fillC sC s8"/>
<text x="400.0" y="134" class="lbl s8" text-anchor="middle">a+p</text>
<rect x="433" y="14" width="54" height="30" rx="6" class="fillA sA s1"/>
<text x="460.0" y="34" class="lbl s1" text-anchor="middle">p</text>
<rect x="433" y="58" width="54" height="30" rx="6" class="fillB sB s2"/>
<text x="460.0" y="78" class="lbl s2" text-anchor="middle">a</text>
<line x1="460.0" y1="92" x2="460.0" y2="110" class="arrow thin s9"/>
<rect x="433" y="114" width="54" height="30" rx="6" class="fillC sC s9"/>
<text x="460.0" y="134" class="lbl s9" text-anchor="middle">a+p</text>
<text x="62" y="34" class="lbl s1" text-anchor="end">S<tspan dy="4" font-size="10">n</tspan><tspan dy="-4"> =</tspan></text>
<text x="62" y="78" class="lbl s2" text-anchor="end">S<tspan dy="4" font-size="10">n</tspan><tspan dy="-4"> =</tspan></text>
<text x="62" y="134" class="lbl s3" text-anchor="end"><tspan class="num">2</tspan>S<tspan dy="4" font-size="10">n</tspan><tspan dy="-4"> =</tspan></text>
<text x="280" y="168" class="bn tC s10" text-anchor="middle">মোট n টি জোড়া, প্রতিটির যোগফল (a + p)</text>
</svg>
:::

$(1)$ ও $(2)$ যোগ করে,

$$\begin{aligned}
2S_n &= (a+p)+(a+p)+\cdots+(a+p) \quad [n \text{ সংখ্যক পদ}] \\
\text{বা, } 2S_n &= n(a+p) \\
\therefore S_n &= \frac{n}{2}(a+p) \quad\ldots (3)
\end{aligned}$$

আবার শেষ পদটিই $n$ তম পদ, অর্থাৎ $p=a+(n-1)d$। $(3)$-এ এই মান বসিয়ে,

$$\begin{aligned}
S_n &= \frac{n}{2}\left[a+\{a+(n-1)d\}\right] \\[6pt]
\therefore S_n &= \frac{n}{2}\{2a+(n-1)d\} \quad\ldots (4)
\end{aligned}$$

::: formula সমান্তর ধারার $n$ সংখ্যক পদের সমষ্টি
$$S_n=\frac{n}{2}(a+p) \quad\ldots (3) \qquad\qquad S_n=\frac{n}{2}\{2a+(n-1)d\} \quad\ldots (4)$$

এখানে $a$ প্রথম পদ, $p$ শেষ পদ ($n$ তম পদ), $d$ সাধারণ অন্তর এবং $n$ পদসংখ্যা।
:::

::: compare কখন কোন সূত্র
| প্রশ্ন | সূত্র $(3)$ | সূত্র $(4)$ |
|---|---|---|
| সূত্র | $S_n=\dfrac n2(a+p)$ | $S_n=\dfrac n2\{2a+(n-1)d\}$ |
| যা জানা থাকতে হবে | $a,\ p,\ n$ | $a,\ d,\ n$ |
| কখন সুবিধা | শেষ পদ দেওয়া থাকলে | শেষ পদ দেওয়া না থাকলে |
| উদাহরণ | $1+2+3+\cdots+99$ | $7+12+17+\cdots$ এর প্রথম $30$ পদ |
:::

::: warn
শেষ পদ দেওয়া থাকলেও পদসংখ্যা $n$ আলাদা করে বের করতে হয়। যেমন $3+5+7+9+11$ ধারার শেষ পদ $11$ হলেও পদসংখ্যা $n=5$।
:::

::: tip পদসংখ্যা বিজোড় হলে
মাঝের পদটি প্রথম ও শেষ পদের গড়, $\dfrac{a+p}{2}$। তাই $S_n=n\times$ মাঝের পদ। যেমন $3+5+7+9+11=5\times 7=35$।
:::

