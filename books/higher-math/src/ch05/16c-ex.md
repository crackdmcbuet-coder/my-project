::: q ১১
ঘড়ির ঘণ্টা ও মিনিটের কাঁটা কতবার পরস্পর ঠিক বিপরীত দিকে বসে? সময়গুলো বের করো।
:::
::: sol
কত সময়ের মধ্যে, তা প্রশ্নে বলা নেই। ঘড়ির কাঁটা $12$ ঘণ্টা পরপর একই অবস্থানে ফেরে, তাই $12$ ঘণ্টার হিসাব করি; শেষে $24$ ঘণ্টার সংখ্যাও বলে দেব।

**চলক ও কোণ:** মনে করি, সময় $h$ টা $m$ মিনিট, যেখানে $h=0,1,2,\ldots,11$ ($12$ টাকে $h=0$ ধরি) এবং $0\leq m<60$। দুটি কোণই $12$ এর দাগ থেকে ঘড়ির কাঁটার দিকে মাপি।

- মিনিটের কাঁটা $60$ মিনিটে $360^\circ$ ঘোরে, অর্থাৎ মিনিটে $6^\circ$। তার কোণ $6m^\circ$।
- ঘণ্টার কাঁটা $12$ ঘণ্টায় $360^\circ$ ঘোরে, অর্থাৎ ঘণ্টায় $30^\circ$ ও মিনিটে $\left(\dfrac12\right)^\circ$। তার কোণ $\left(30h+\dfrac m2\right)^\circ$।

::: fig চিত্র: $h$ টা $m$ মিনিটে দুই কাঁটার কোণ (কমলা: ঘণ্টার কাঁটা, নীল: মিনিটের কাঁটা)
<svg viewBox="0 0 440 240" width="420" class="anim">
<circle cx="120" cy="120" r="100" class="fillW"/>
<path d="M120 20 L120 29 M170 33.4 L165.5 41.2 M206.6 70 L198.8 74.5 M220 120 L211 120 M206.6 170 L198.8 165.5 M170 206.6 L165.5 198.8 M120 220 L120 211 M70 206.6 L74.5 198.8 M33.4 170 L41.2 165.5 M20 120 L29 120 M33.4 70 L41.2 74.5 M70 33.4 L74.5 41.2" class="thin"/>
<text x="159.5" y="55.6" class="num small" text-anchor="middle">1</text>
<text x="188.4" y="84.5" class="num small" text-anchor="middle">2</text>
<text x="199" y="124" class="num small" text-anchor="middle">3</text>
<text x="188.4" y="163.5" class="num small" text-anchor="middle">4</text>
<text x="159.5" y="192.4" class="num small" text-anchor="middle">5</text>
<text x="120" y="203" class="num small" text-anchor="middle">6</text>
<text x="80.5" y="192.4" class="num small" text-anchor="middle">7</text>
<text x="51.6" y="163.5" class="num small" text-anchor="middle">8</text>
<text x="41" y="124" class="num small" text-anchor="middle">9</text>
<text x="51.6" y="84.5" class="num small" text-anchor="middle">10</text>
<text x="80.5" y="55.6" class="num small" text-anchor="middle">11</text>
<text x="120" y="45" class="num small" text-anchor="middle">12</text>
<line x1="120" y1="120" x2="163.9" y2="110.3" class="thick sB"/>
<line x1="120" y1="120" x2="88" y2="175.4" class="sA"/>
<circle cx="120" cy="120" r="2.5" class="dot"/>
<line x1="120" y1="120" x2="120" y2="56" class="dash thin s1"/>
<path d="M120 90 A30 30 0 0 1 149.3 113.5" pathLength="1" class="arc draw s2"/>
<path d="M120 72 A48 48 0 1 1 96 161.6" pathLength="1" class="aux draw s3"/>
<rect x="246" y="50" width="184" height="54" rx="6" class="fillB sB s2"/><text x="338" y="72" class="bn tB small s2" text-anchor="middle">ঘণ্টার কাঁটার কোণ</text><text x="338" y="93" class="num s2" text-anchor="middle">30h + m/2</text>
<rect x="246" y="130" width="184" height="54" rx="6" class="fillA sA s3"/><text x="338" y="152" class="bn tA small s3" text-anchor="middle">মিনিটের কাঁটার কোণ</text><text x="338" y="173" class="num s3" text-anchor="middle">6m</text>
</svg>
:::

**সমীকরণ গঠন:** কাঁটা দুটি বিপরীত দিকে থাকলে কোণ দুটির পার্থক্য $180^\circ$। মিনিটের কাঁটা এগিয়ে থাকলে $+$, পিছিয়ে থাকলে $-$ নিই:
$$\begin{aligned}
6m-\left(30h+\frac m2\right) &= \pm 180 \\
12m-60h-m &= \pm 360 \\
11m &= 60h\pm 360 \\
m &= \frac{60h\pm 360}{11}
\end{aligned}$$

**কোন $h$ এ কোন চিহ্ন:** $0\leq m<60$ অর্থাৎ $0\leq 60h\pm 360<660$ হতে হবে।

- $+$ নিলে: $60h+360<660$, অর্থাৎ $h<5$। তাই $h=0,1,2,3,4$ ($5$ টি)।
- $-$ নিলে: $60h-360\geq 0$, অর্থাৎ $h\geq 6$। তাই $h=6,7,8,9,10,11$ ($6$ টি)।
- $h=5$ এ কোনো সমাধান নেই। $+$ নিলে $m=60$ হয়, যা আসলে $6$ টা; সেটি $h=6$ এই গোনা হয়েছে।

মোট $5+6=11$ বার। $h$ এর মান বসিয়ে সময়গুলো পাই:

| ক্রম | $h$ | $m$ | সময় |
|---|---|---|---|
| ১ | $0$ | $\frac{60\times 0+360}{11}=32\frac{8}{11}$ | $12$ টা $32\frac{8}{11}$ মিনিট |
| ২ | $1$ | $\frac{60\times 1+360}{11}=38\frac{2}{11}$ | $1$ টা $38\frac{2}{11}$ মিনিট |
| ৩ | $2$ | $\frac{60\times 2+360}{11}=43\frac{7}{11}$ | $2$ টা $43\frac{7}{11}$ মিনিট |
| ৪ | $3$ | $\frac{60\times 3+360}{11}=49\frac{1}{11}$ | $3$ টা $49\frac{1}{11}$ মিনিট |
| ৫ | $4$ | $\frac{60\times 4+360}{11}=54\frac{6}{11}$ | $4$ টা $54\frac{6}{11}$ মিনিট |
| ৬ | $6$ | $0$ | ঠিক $6$ টা |
| ৭ | $7$ | $\frac{60\times 7-360}{11}=5\frac{5}{11}$ | $7$ টা $5\frac{5}{11}$ মিনিট |
| ৮ | $8$ | $\frac{60\times 8-360}{11}=10\frac{10}{11}$ | $8$ টা $10\frac{10}{11}$ মিনিট |
| ৯ | $9$ | $\frac{60\times 9-360}{11}=16\frac{4}{11}$ | $9$ টা $16\frac{4}{11}$ মিনিট |
| ১০ | $10$ | $\frac{60\times 10-360}{11}=21\frac{9}{11}$ | $10$ টা $21\frac{9}{11}$ মিনিট |
| ১১ | $11$ | $\frac{60\times 11-360}{11}=27\frac{3}{11}$ | $11$ টা $27\frac{3}{11}$ মিনিট |

::: fig চিত্র: $12$ ঘণ্টায় $11$ বার বিপরীত অবস্থান (ক্রম সারণির মতো; সময় কাছাকাছি মিনিটে)
<svg viewBox="0 0 560 400" width="520" class="anim">
<circle cx="70" cy="58" r="46" class="fillW s1"/>
<path d="M70 12 L70 16.1 M93 18.2 L90.9 21.7 M109.8 35 L106.3 37.1 M116 58 L111.9 58 M109.8 81 L106.3 78.9 M93 97.8 L90.9 94.3 M70 104 L70 99.9 M47 97.8 L49.1 94.3 M30.2 81 L33.7 78.9 M24 58 L28.1 58 M30.2 35 L33.7 37.1 M47 18.2 L49.1 21.7" class="thin s1"/>
<line x1="70" y1="58" x2="75.8" y2="38.1" class="thick sB s1"/>
<line x1="70" y1="58" x2="59.6" y2="93.3" class="sA s1"/>
<circle cx="70" cy="58" r="2.5" class="dot s1"/>
<text x="70" y="122" class="num small s1" text-anchor="middle">(১)  ≈ 12:33</text>
<circle cx="210" cy="58" r="46" class="fillW s2"/>
<path d="M210 12 L210 16.1 M233 18.2 L230.9 21.7 M249.8 35 L246.3 37.1 M256 58 L251.9 58 M249.8 81 L246.3 78.9 M233 97.8 L230.9 94.3 M210 104 L210 99.9 M187 97.8 L189.1 94.3 M170.2 81 L173.7 78.9 M164 58 L168.1 58 M170.2 35 L173.7 37.1 M187 18.2 L189.1 21.7" class="thin s2"/>
<line x1="210" y1="58" x2="225.6" y2="44.4" class="thick sB s2"/>
<line x1="210" y1="58" x2="182.2" y2="82.1" class="sA s2"/>
<circle cx="210" cy="58" r="2.5" class="dot s2"/>
<text x="210" y="122" class="num small s2" text-anchor="middle">(২)  ≈ 1:38</text>
<circle cx="350" cy="58" r="46" class="fillW s3"/>
<path d="M350 12 L350 16.1 M373 18.2 L370.9 21.7 M389.8 35 L386.3 37.1 M396 58 L391.9 58 M389.8 81 L386.3 78.9 M373 97.8 L370.9 94.3 M350 104 L350 99.9 M327 97.8 L329.1 94.3 M310.2 81 L313.7 78.9 M304 58 L308.1 58 M310.2 35 L313.7 37.1 M327 18.2 L329.1 21.7" class="thin s3"/>
<line x1="350" y1="58" x2="370.5" y2="55.1" class="thick sB s3"/>
<line x1="350" y1="58" x2="313.6" y2="63.2" class="sA s3"/>
<circle cx="350" cy="58" r="2.5" class="dot s3"/>
<text x="350" y="122" class="num small s3" text-anchor="middle">(৩)  ≈ 2:44</text>
<circle cx="490" cy="58" r="46" class="fillW s4"/>
<path d="M490 12 L490 16.1 M513 18.2 L510.9 21.7 M529.8 35 L526.3 37.1 M536 58 L531.9 58 M529.8 81 L526.3 78.9 M513 97.8 L510.9 94.3 M490 104 L490 99.9 M467 97.8 L469.1 94.3 M450.2 81 L453.7 78.9 M444 58 L448.1 58 M450.2 35 L453.7 37.1 M467 18.2 L469.1 21.7" class="thin s4"/>
<line x1="490" y1="58" x2="508.8" y2="66.6" class="thick sB s4"/>
<line x1="490" y1="58" x2="456.5" y2="42.7" class="sA s4"/>
<circle cx="490" cy="58" r="2.5" class="dot s4"/>
<text x="490" y="122" class="num small s4" text-anchor="middle">(৪)  ≈ 3:49</text>
<circle cx="70" cy="188" r="46" class="fillW s5"/>
<path d="M70 142 L70 146.1 M93 148.2 L90.9 151.7 M109.8 165 L106.3 167.1 M116 188 L111.9 188 M109.8 211 L106.3 208.9 M93 227.8 L90.9 224.3 M70 234 L70 229.9 M47 227.8 L49.1 224.3 M30.2 211 L33.7 208.9 M24 188 L28.1 188 M30.2 165 L33.7 167.1 M47 148.2 L49.1 151.7" class="thin s5"/>
<line x1="70" y1="188" x2="81.2" y2="205.4" class="thick sB s5"/>
<line x1="70" y1="188" x2="50.1" y2="157" class="sA s5"/>
<circle cx="70" cy="188" r="2.5" class="dot s5"/>
<text x="70" y="252" class="num small s5" text-anchor="middle">(৫)  ≈ 4:55</text>
<circle cx="210" cy="188" r="46" class="fillW s6"/>
<path d="M210 142 L210 146.1 M233 148.2 L230.9 151.7 M249.8 165 L246.3 167.1 M256 188 L251.9 188 M249.8 211 L246.3 208.9 M233 227.8 L230.9 224.3 M210 234 L210 229.9 M187 227.8 L189.1 224.3 M170.2 211 L173.7 208.9 M164 188 L168.1 188 M170.2 165 L173.7 167.1 M187 148.2 L189.1 151.7" class="thin s6"/>
<line x1="210" y1="188" x2="210" y2="208.7" class="thick sB s6"/>
<line x1="210" y1="188" x2="210" y2="151.2" class="sA s6"/>
<circle cx="210" cy="188" r="2.5" class="dot s6"/>
<text x="210" y="252" class="num small s6" text-anchor="middle">(৬)  6:00</text>
<circle cx="350" cy="188" r="46" class="fillW s7"/>
<path d="M350 142 L350 146.1 M373 148.2 L370.9 151.7 M389.8 165 L386.3 167.1 M396 188 L391.9 188 M389.8 211 L386.3 208.9 M373 227.8 L370.9 224.3 M350 234 L350 229.9 M327 227.8 L329.1 224.3 M310.2 211 L313.7 208.9 M304 188 L308.1 188 M310.2 165 L313.7 167.1 M327 148.2 L329.1 151.7" class="thin s7"/>
<line x1="350" y1="188" x2="338.8" y2="205.4" class="thick sB s7"/>
<line x1="350" y1="188" x2="369.9" y2="157" class="sA s7"/>
<circle cx="350" cy="188" r="2.5" class="dot s7"/>
<text x="350" y="252" class="num small s7" text-anchor="middle">(৭)  ≈ 7:05</text>
<circle cx="490" cy="188" r="46" class="fillW s8"/>
<path d="M490 142 L490 146.1 M513 148.2 L510.9 151.7 M529.8 165 L526.3 167.1 M536 188 L531.9 188 M529.8 211 L526.3 208.9 M513 227.8 L510.9 224.3 M490 234 L490 229.9 M467 227.8 L469.1 224.3 M450.2 211 L453.7 208.9 M444 188 L448.1 188 M450.2 165 L453.7 167.1 M467 148.2 L469.1 151.7" class="thin s8"/>
<line x1="490" y1="188" x2="471.2" y2="196.6" class="thick sB s8"/>
<line x1="490" y1="188" x2="523.5" y2="172.7" class="sA s8"/>
<circle cx="490" cy="188" r="2.5" class="dot s8"/>
<text x="490" y="252" class="num small s8" text-anchor="middle">(৮)  ≈ 8:11</text>
<circle cx="140" cy="318" r="46" class="fillW s9"/>
<path d="M140 272 L140 276.1 M163 278.2 L160.9 281.7 M179.8 295 L176.3 297.1 M186 318 L181.9 318 M179.8 341 L176.3 338.9 M163 357.8 L160.9 354.3 M140 364 L140 359.9 M117 357.8 L119.1 354.3 M100.2 341 L103.7 338.9 M94 318 L98.1 318 M100.2 295 L103.7 297.1 M117 278.2 L119.1 281.7" class="thin s9"/>
<line x1="140" y1="318" x2="119.5" y2="315.1" class="thick sB s9"/>
<line x1="140" y1="318" x2="176.4" y2="323.2" class="sA s9"/>
<circle cx="140" cy="318" r="2.5" class="dot s9"/>
<text x="140" y="382" class="num small s9" text-anchor="middle">(৯)  ≈ 9:16</text>
<circle cx="280" cy="318" r="46" class="fillW s10"/>
<path d="M280 272 L280 276.1 M303 278.2 L300.9 281.7 M319.8 295 L316.3 297.1 M326 318 L321.9 318 M319.8 341 L316.3 338.9 M303 357.8 L300.9 354.3 M280 364 L280 359.9 M257 357.8 L259.1 354.3 M240.2 341 L243.7 338.9 M234 318 L238.1 318 M240.2 295 L243.7 297.1 M257 278.2 L259.1 281.7" class="thin s10"/>
<line x1="280" y1="318" x2="264.4" y2="304.4" class="thick sB s10"/>
<line x1="280" y1="318" x2="307.8" y2="342.1" class="sA s10"/>
<circle cx="280" cy="318" r="2.5" class="dot s10"/>
<text x="280" y="382" class="num small s10" text-anchor="middle">(১০)  ≈ 10:22</text>
<circle cx="420" cy="318" r="46" class="fillW s11"/>
<path d="M420 272 L420 276.1 M443 278.2 L440.9 281.7 M459.8 295 L456.3 297.1 M466 318 L461.9 318 M459.8 341 L456.3 338.9 M443 357.8 L440.9 354.3 M420 364 L420 359.9 M397 357.8 L399.1 354.3 M380.2 341 L383.7 338.9 M374 318 L378.1 318 M380.2 295 L383.7 297.1 M397 278.2 L399.1 281.7" class="thin s11"/>
<line x1="420" y1="318" x2="414.2" y2="298.1" class="thick sB s11"/>
<line x1="420" y1="318" x2="430.4" y2="353.3" class="sA s11"/>
<circle cx="420" cy="318" r="2.5" class="dot s11"/>
<text x="420" y="382" class="num small s11" text-anchor="middle">(১১)  ≈ 11:27</text>
</svg>
:::

**অন্যভাবে যাচাই:** মিনিটের কাঁটা প্রতি মিনিটে ঘণ্টার কাঁটার চেয়ে $6-\dfrac12=\dfrac{11}{2}$ ডিগ্রি বেশি ঘোরে। তাই একবার বিপরীত হওয়ার পর আবার বিপরীত হতে লাগে $360\div\dfrac{11}{2}=\dfrac{720}{11}=65\frac{5}{11}$ মিনিট। $12$ ঘণ্টায় এমন ঘটনা $720\div\dfrac{720}{11}=11$ বার।

**উত্তর:** $12$ ঘণ্টায় $11$ বার (দিনরাত $24$ ঘণ্টায় $22$ বার)। সময়গুলো উপরের সারণিতে; এর মধ্যে পূর্ণ মিনিটে মেলে কেবল ঠিক $6$ টা।

::: warn
"প্রতি ঘণ্টায় একবার, তাই $12$ বার" ভাবা ভুল। $5$ টা থেকে $6$ টা এবং $6$ টা থেকে $7$ টা, এই দুই ঘণ্টার বিপরীত অবস্থান একটিই: ঠিক $6$ টা।
:::
:::

::: q ১২
ঘড়ির ঘণ্টা ও মিনিটের কাঁটা কতবার ঠিক লম্বালম্বি হয়ে বসে? সময়গুলো বের করো।
:::
::: sol
আগের প্রশ্নের মতোই $12$ ঘণ্টার হিসাব করি। সময় $h$ টা $m$ মিনিট, $h=0,1,\ldots,11$ ($12$ টাকে $h=0$ ধরি) এবং $0\leq m<60$। মিনিটের কাঁটার কোণ $6m^\circ$, ঘণ্টার কাঁটার কোণ $\left(30h+\dfrac m2\right)^\circ$।

::: fig চিত্র: পরপর তিনটি লম্ব অবস্থান (কমলা: ঘণ্টার কাঁটা, নীল: মিনিটের কাঁটা; সময় কাছাকাছি মিনিটে)
<svg viewBox="0 0 560 210" width="520" class="anim">
<circle cx="95" cy="95" r="78" class="fillW s1"/>
<path d="M95 17 L95 24 M134 27.5 L130.5 33.5 M162.5 56 L156.5 59.5 M173 95 L166 95 M162.5 134 L156.5 130.5 M134 162.5 L130.5 156.5 M95 173 L95 166 M56 162.5 L59.5 156.5 M27.5 134 L33.5 130.5 M17 95 L24 95 M27.5 56 L33.5 59.5 M56 27.5 L59.5 33.5" class="thin s1"/>
<text x="125.8" y="45.6" class="num small s1" text-anchor="middle">1</text>
<text x="148.4" y="68.2" class="num small s1" text-anchor="middle">2</text>
<text x="156.6" y="99" class="num small s1" text-anchor="middle">3</text>
<text x="148.4" y="129.8" class="num small s1" text-anchor="middle">4</text>
<text x="125.8" y="152.4" class="num small s1" text-anchor="middle">5</text>
<text x="95" y="160.6" class="num small s1" text-anchor="middle">6</text>
<text x="64.2" y="152.4" class="num small s1" text-anchor="middle">7</text>
<text x="41.6" y="129.8" class="num small s1" text-anchor="middle">8</text>
<text x="33.4" y="99" class="num small s1" text-anchor="middle">9</text>
<text x="41.6" y="68.2" class="num small s1" text-anchor="middle">10</text>
<text x="64.2" y="45.6" class="num small s1" text-anchor="middle">11</text>
<text x="95" y="37.4" class="num small s1" text-anchor="middle">12</text>
<path d="M104 95 L104 86 L95 86" class="arc s1"/>
<line x1="95" y1="95" x2="130.1" y2="95" class="thick sB s1"/>
<line x1="95" y1="95" x2="95" y2="45.1" class="sA s1"/>
<circle cx="95" cy="95" r="2.5" class="dot s1"/>
<text x="95" y="197" class="num small s1" text-anchor="middle">3:00</text>
<circle cx="280" cy="95" r="78" class="fillW s2"/>
<path d="M280 17 L280 24 M319 27.5 L315.5 33.5 M347.5 56 L341.5 59.5 M358 95 L351 95 M347.5 134 L341.5 130.5 M319 162.5 L315.5 156.5 M280 173 L280 166 M241 162.5 L244.5 156.5 M212.5 134 L218.5 130.5 M202 95 L209 95 M212.5 56 L218.5 59.5 M241 27.5 L244.5 33.5" class="thin s2"/>
<text x="310.8" y="45.6" class="num small s2" text-anchor="middle">1</text>
<text x="333.4" y="68.2" class="num small s2" text-anchor="middle">2</text>
<text x="341.6" y="99" class="num small s2" text-anchor="middle">3</text>
<text x="333.4" y="129.8" class="num small s2" text-anchor="middle">4</text>
<text x="310.8" y="152.4" class="num small s2" text-anchor="middle">5</text>
<text x="280" y="160.6" class="num small s2" text-anchor="middle">6</text>
<text x="249.2" y="152.4" class="num small s2" text-anchor="middle">7</text>
<text x="226.6" y="129.8" class="num small s2" text-anchor="middle">8</text>
<text x="218.4" y="99" class="num small s2" text-anchor="middle">9</text>
<text x="226.6" y="68.2" class="num small s2" text-anchor="middle">10</text>
<text x="249.2" y="45.6" class="num small s2" text-anchor="middle">11</text>
<text x="280" y="37.4" class="num small s2" text-anchor="middle">12</text>
<path d="M288.6 97.5 L286.1 106.1 L277.5 103.6" class="arc s2"/>
<line x1="280" y1="95" x2="313.7" y2="104.9" class="thick sB s2"/>
<line x1="280" y1="95" x2="265.9" y2="142.9" class="sA s2"/>
<circle cx="280" cy="95" r="2.5" class="dot s2"/>
<text x="280" y="197" class="num small s2" text-anchor="middle">≈ 3:33</text>
<circle cx="465" cy="95" r="78" class="fillW s3"/>
<path d="M465 17 L465 24 M504 27.5 L500.5 33.5 M532.5 56 L526.5 59.5 M543 95 L536 95 M532.5 134 L526.5 130.5 M504 162.5 L500.5 156.5 M465 173 L465 166 M426 162.5 L429.5 156.5 M397.5 134 L403.5 130.5 M387 95 L394 95 M397.5 56 L403.5 59.5 M426 27.5 L429.5 33.5" class="thin s3"/>
<text x="495.8" y="45.6" class="num small s3" text-anchor="middle">1</text>
<text x="518.4" y="68.2" class="num small s3" text-anchor="middle">2</text>
<text x="526.6" y="99" class="num small s3" text-anchor="middle">3</text>
<text x="518.4" y="129.8" class="num small s3" text-anchor="middle">4</text>
<text x="495.8" y="152.4" class="num small s3" text-anchor="middle">5</text>
<text x="465" y="160.6" class="num small s3" text-anchor="middle">6</text>
<text x="434.2" y="152.4" class="num small s3" text-anchor="middle">7</text>
<text x="411.6" y="129.8" class="num small s3" text-anchor="middle">8</text>
<text x="403.4" y="99" class="num small s3" text-anchor="middle">9</text>
<text x="411.6" y="68.2" class="num small s3" text-anchor="middle">10</text>
<text x="434.2" y="45.6" class="num small s3" text-anchor="middle">11</text>
<text x="465" y="37.4" class="num small s3" text-anchor="middle">12</text>
<path d="M472.6 99.9 L477.5 92.3 L469.9 87.4" class="arc s3"/>
<line x1="465" y1="95" x2="494.5" y2="114" class="thick sB s3"/>
<line x1="465" y1="95" x2="492" y2="53" class="sA s3"/>
<circle cx="465" cy="95" r="2.5" class="dot s3"/>
<text x="465" y="197" class="num small s3" text-anchor="middle">≈ 4:05</text>
</svg>
:::

**সমীকরণ গঠন:** কাঁটা দুটি লম্ব হলে তাদের কোণের পার্থক্য $90^\circ$ অথবা $270^\circ$ — ছোট কোণটি $90^\circ$ হলে ঘুরপথে মাপা কোণটি $360^\circ-90^\circ=270^\circ$।
$$\begin{aligned}
6m-\left(30h+\frac m2\right) &= \pm 90 \ \text{ অথবা } \pm 270 \\
11m &= 60h\pm 180 \ \text{ অথবা } 60h\pm 540 \\
m &= \frac{60(h\pm 3)}{11} \ \text{ অথবা } \frac{60(h\pm 9)}{11}
\end{aligned}$$
সব ক্ষেত্রে $m=\dfrac{60r}{11}$, যেখানে $r$ হলো $h+3,\ h-3,\ h+9,\ h-9$ এর কোনো একটি। আর $0\leq m<60$ বলে $0\leq r<11$।

**কয়টি সমাধান:**

- $r=h+3$ হলে $h=0,1,2,\ldots,7$; অর্থাৎ $8$ বার
- $r=h-3$ হলে $h=3,4,5,\ldots,11$; অর্থাৎ $9$ বার
- $r=h+9$ হলে $h=0,1$; অর্থাৎ $2$ বার
- $r=h-9$ হলে $h=9,10,11$; অর্থাৎ $3$ বার

মোট $8+9+2+3=22$ বার।

**সময়গুলো:** প্রতিটি $h$ এর জন্য $r$ বসিয়ে $m=\dfrac{60r}{11}$ বের করি। যেমন $h=4$ হলে $r=4-3=1$ ও $r=4+3=7$; তাই $m=\dfrac{60}{11}=5\frac{5}{11}$ ও $m=\dfrac{420}{11}=38\frac{2}{11}$।

| $h$ | $r$ | সময় | কতবার |
|---|---|:---|---|
| $0$ | $3$, $9$ | $12$ টা $16\frac{4}{11}$ মিনিট এবং $12$ টা $49\frac{1}{11}$ মিনিট | $2$ |
| $1$ | $4$, $10$ | $1$ টা $21\frac{9}{11}$ মিনিট এবং $1$ টা $54\frac{6}{11}$ মিনিট | $2$ |
| $2$ | $5$ | $2$ টা $27\frac{3}{11}$ মিনিট | $1$ |
| $3$ | $0$, $6$ | ঠিক $3$ টা এবং $3$ টা $32\frac{8}{11}$ মিনিট | $2$ |
| $4$ | $1$, $7$ | $4$ টা $5\frac{5}{11}$ মিনিট এবং $4$ টা $38\frac{2}{11}$ মিনিট | $2$ |
| $5$ | $2$, $8$ | $5$ টা $10\frac{10}{11}$ মিনিট এবং $5$ টা $43\frac{7}{11}$ মিনিট | $2$ |
| $6$ | $3$, $9$ | $6$ টা $16\frac{4}{11}$ মিনিট এবং $6$ টা $49\frac{1}{11}$ মিনিট | $2$ |
| $7$ | $4$, $10$ | $7$ টা $21\frac{9}{11}$ মিনিট এবং $7$ টা $54\frac{6}{11}$ মিনিট | $2$ |
| $8$ | $5$ | $8$ টা $27\frac{3}{11}$ মিনিট | $1$ |
| $9$ | $0$, $6$ | ঠিক $9$ টা এবং $9$ টা $32\frac{8}{11}$ মিনিট | $2$ |
| $10$ | $1$, $7$ | $10$ টা $5\frac{5}{11}$ মিনিট এবং $10$ টা $38\frac{2}{11}$ মিনিট | $2$ |
| $11$ | $2$, $8$ | $11$ টা $10\frac{10}{11}$ মিনিট এবং $11$ টা $43\frac{7}{11}$ মিনিট | $2$ |

$h=2$ ও $h=8$ এ একটি করে সময় আছে, কারণ তাদের দ্বিতীয়টি ($r=11$, $m=60$) আসলে ঠিক $3$ টা ও ঠিক $9$ টা, যা পরের সারিতে গোনা হয়েছে।

**অন্যভাবে যাচাই:** মিনিটের কাঁটা প্রতি মিনিটে $\dfrac{11}{2}$ ডিগ্রি এগিয়ে যায়। এক লম্ব অবস্থান থেকে পরের লম্ব অবস্থানে যেতে পার্থক্য বদলায় $180^\circ$; সময় লাগে $180\div\dfrac{11}{2}=\dfrac{360}{11}=32\frac{8}{11}$ মিনিট। $12$ ঘণ্টায় তা ঘটে $720\div\dfrac{360}{11}=22$ বার।

**উত্তর:** $12$ ঘণ্টায় $22$ বার (দিনরাত $24$ ঘণ্টায় $44$ বার)। সময়গুলো উপরের সারণিতে; এর মধ্যে পূর্ণ মিনিটে মেলে কেবল ঠিক $3$ টা ও ঠিক $9$ টা।
:::
