### প্রমাণ ২ (বিকল্প): সদৃশকোণী ত্রিভুজের সাহায্যে

::: tip আগে মনে করে নাও: সদৃশ ত্রিভুজ
দুইটি ত্রিভুজের **আকৃতি এক রকম কিন্তু মাপ আলাদা** হলে তাদের সদৃশ ত্রিভুজ বলে (যেমন একই ছবির ছোট ও বড় প্রিন্ট)।

- একটি ত্রিভুজের দুইটি কোণ অন্য ত্রিভুজের দুইটি কোণের সমান হলেই ত্রিভুজ দুইটি সদৃশ (তৃতীয় কোণ তখন আপনিই সমান হয়)।
- সদৃশ ত্রিভুজের **অনুরূপ বাহুগুলো সমানুপাতিক**। অনুরূপ বাহু মানে সমান সমান কোণের বিপরীত বাহু।
:::

**বিশেষ নির্বচন:** মনে করি, $ABC$ সমকোণী ত্রিভুজের $\angle C = ৯০^{\circ}$ এবং অতিভুজ $AB = c$, $BC = a$, $AC = b$।
প্রমাণ করতে হবে যে, $AB^{২} = AC^{২} + BC^{২}$, অর্থাৎ $c^{২} = a^{২} + b^{২}$।

<svg viewBox="0 0 320 185" width="320" data-caption="চিত্র: সমকোণ C থেকে অতিভুজ AB-এর ওপর CH লম্ব">
<polygon points="35,150 195,150 195,30" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="195,150 285,150 195,30" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="203,150 203,142 195,142" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="188.6,34.8 193.4,41.2 199.8,36.4" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="23" y="154.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="297" y="154.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="195" y="22.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="195" y="168.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">H</text>
<text x="107.8" y="85" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="249.6" y="87.3" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="107" y="167.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">d</text>
<text x="244.5" y="167.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">e</text>
<line x1="35" y1="181" x2="285" y2="181" stroke="#64748b" stroke-width="0.9" stroke-linecap="round"/>
<line x1="35" y1="184.5" x2="35" y2="177.5" stroke="#64748b" stroke-width="0.9" stroke-linecap="round"/>
<line x1="285" y1="184.5" x2="285" y2="177.5" stroke="#64748b" stroke-width="0.9" stroke-linecap="round"/>
<rect x="149" y="174" width="22" height="14" rx="3" fill="#ffffff" opacity="0.92"/>
<text x="160" y="185.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
</svg>

**অঙ্কন:** $C$ বিন্দু থেকে অতিভুজ $AB$-এর ওপর লম্ব $CH$ অঙ্কন করি। $AB$ অতিভুজ $H$ বিন্দুতে $d$ ও $e$ অংশে বিভক্ত হলো, অর্থাৎ $AH = d$ এবং $HB = e$।

**প্রমাণ:**

<table style="break-inside:auto;width:calc(100% - 2px)"><thead><tr><th style="width:57%">ধাপ</th><th>যথার্থতা</th></tr></thead><tbody>
<tr style="break-inside:avoid"><td style="text-align:left">(১) $\triangle CBH$ ও $\triangle ABC$-এ $\angle BHC = \angle ACB$</td><td style="text-align:left">[প্রত্যেকেই সমকোণ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">এবং $\angle CBH = \angle ABC$</td><td style="text-align:left">[সাধারণ কোণ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \triangle CBH$ ও $\triangle ABC$ সদৃশ।</td><td style="text-align:left">[দুইটি কোণ সমান]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \dfrac{BC}{AB} = \dfrac{BH}{BC}$, অর্থাৎ $\dfrac{a}{c} = \dfrac{e}{a}$ ......... (১)</td><td style="text-align:left">[সদৃশ ত্রিভুজদ্বয়ের অনুরূপ বাহুগুলো সমানুপাতিক]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(২) অনুরূপভাবে, $\triangle ACH$ ও $\triangle ABC$ সদৃশ।</td><td style="text-align:left">[(i) উভয় ত্রিভুজ সমকোণী, (ii) $\angle A$ সাধারণ কোণ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \dfrac{AC}{AB} = \dfrac{AH}{AC}$, অর্থাৎ $\dfrac{b}{c} = \dfrac{d}{b}$ ......... (২)</td><td style="text-align:left">[অনুরূপ বাহুগুলো সমানুপাতিক]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৩) অনুপাত দুইটি থেকে পাই, ${a^{২} = c \times e}$ এবং ${b^{২} = c \times d}$</td><td style="text-align:left">[আড়গুণন করে]</td></tr>
</tbody></table>

এখন দুইটি যোগ করি:

$$\begin{aligned}
a^{২} + b^{২} &= c \times e + c \times d \\
&= c(e + d) \\
&= c \times c \qquad [\because c = e + d] \\
&= c^{২}
\end{aligned}$$

$$\therefore\ c^{২} = a^{২} + b^{২} \qquad \text{(প্রমাণিত)}$$

::: warn অনুপাত লেখার সময় সাবধান
সদৃশ ত্রিভুজের অনুপাতে **একই ত্রিভুজের বাহু ওপরে ওপরে, অন্য ত্রিভুজের বাহু নিচে নিচে** (বা উল্টোটা) রাখতে হয়, এবং ওপর-নিচের বাহু দুইটি অনুরূপ হতে হয়। যেমন (১)-এ $\dfrac{BC}{AB}$: ছোট ত্রিভুজের অতিভুজ ÷ বড় ত্রিভুজের অতিভুজ; $\dfrac{BH}{BC}$: ছোটটির ($\angle BCH$-এর বিপরীত) বাহু ÷ বড়টির ($\angle A$-এর বিপরীত) বাহু।
:::

::: easy প্রমাণ ২ আসলে কী বলছে
লম্ব $CH$ আঁকায় বড় ত্রিভুজটি দুইটি ছোট ত্রিভুজে ভাগ হয়েছে। মজার ব্যাপার হলো, ছোট দুইটিও **বড়টির মতোই দেখতে** — তিনটিতেই একটি সমকোণ, একটি $\angle A$-এর সমান কোণ এবং একটি $\angle B$-এর সমান কোণ আছে। নিচে তিনটিকে আলাদা করে একই ভঙ্গিতে বসানো হলো:

<svg viewBox="0 0 430 185" width="430" data-caption="চিত্র: একই তিনটি ত্রিভুজ আলাদা করে, একই ভঙ্গিতে বসানো — তিনটিই দেখতে এক রকম, শুধু মাপে ছোট-বড়">
<polygon points="30,140 150,140 30,50" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="37,140 37,133 30,133" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="21.8" y="153.2" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="158.2" y="153.2" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="30" y="43.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="90" y="156.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="19" y="99.5" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="96.6" y="90.8" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="90" y="178.2" font-size="12" text-anchor="middle" fill="#1e293b">△ABC</text>
<polygon points="198,140 294,140 198,68" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="205,140 205,133 198,133" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="189.8" y="153.2" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">H</text>
<text x="302.2" y="153.2" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="198" y="61.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="246" y="156.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">d</text>
<text x="252.6" y="99.8" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="246" y="178.2" font-size="12" text-anchor="middle" fill="#1e293b">△ACH</text>
<polygon points="336,140 408,140 336,86" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="343,140 343,133 336,133" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="327.8" y="153.2" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">H</text>
<text x="416.2" y="153.2" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="336" y="79.9" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="325" y="117.5" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">e</text>
<text x="378.6" y="108.8" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="372" y="178.2" font-size="12" text-anchor="middle" fill="#1e293b">△CBH</text>
</svg>

- বড় ত্রিভুজের অতিভুজ $c$, মাঝেরটির $b$, ছোটটির $a$।
- ছোটটিকে বড়টির সাথে তুলনা করে পাই $a^{২} = c \times e$।
- মাঝেরটিকে বড়টির সাথে তুলনা করে পাই $b^{২} = c \times d$।
- $e$ আর $d$ হলো অতিভুজ $c$-এরই দুই টুকরা, তাই যোগ করলে $c \times (e + d) = c \times c = c^{২}$।

৩, ৪, ৫ দিয়ে মিলিয়ে দেখো: এখানে $d = \dfrac{১৬}{৫} = ৩.২$ এবং $e = \dfrac{৯}{৫} = ১.৮$। তাহলে ${c \times e} = {৫ \times ১.৮} = ৯ = ৩^{২}$ এবং ${c \times d} = {৫ \times ৩.২} = ১৬ = ৪^{২}$। ঠিক মিলে গেল।
:::

### প্রমাণ ৩ (বিকল্প): বীজগণিতের সাহায্যে

**বিশেষ নির্বচন:** মনে করি, একটি সমকোণী ত্রিভুজের অতিভুজ $c$ এবং $a$, $b$ যথাক্রমে অন্য দুই বাহু।
প্রমাণ করতে হবে, $c^{২} = a^{২} + b^{২}$।

<svg viewBox="0 0 400 250" width="350" data-caption="চিত্র: বামে প্রদত্ত ত্রিভুজ; ডানে একই রকম চারটি ত্রিভুজ দিয়ে তৈরি বড় বর্গক্ষেত্র">
<polygon points="25.2,166 137.2,166 25.2,82" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="32.2,166 32.2,159 25.2,159" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="81.2" y="182.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="14.2" y="128.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="87.8" y="119.8" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<polygon points="179.2,222 375.2,222 375.2,26 179.2,26" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="291.2,26 375.2,138 263.2,222 179.2,110" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="186.2,222 186.2,215 179.2,215" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="368.2,222 368.2,215 375.2,215" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="375.2,33 368.2,33 368.2,26" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="179.2,33 186.2,33 186.2,26" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="235.2" y="19.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="333.2" y="19.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="386.2" y="86.5" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="386.2" y="184.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="221.2" y="238.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="319.2" y="238.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="168.2" y="72.5" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="168.2" y="170.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="324.4" y="93.1" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="312.6" y="175.8" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="230" y="164" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="241.8" y="81.3" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
</svg>

**অঙ্কন:** প্রদত্ত ত্রিভুজটির সমান করে চারটি ত্রিভুজ চিত্রে প্রদর্শিত উপায়ে আঁকি। অর্থাৎ $(a + b)$ বাহুর একটি বড় বর্গক্ষেত্র নিই এবং তার চার কোনায় ত্রিভুজ চারটি এমনভাবে বসাই যেন প্রতিটি ত্রিভুজের সমকোণ বর্গের একটি কোনায় পড়ে, আর বর্গের প্রতিটি বাহু $a$ ও $b$ — এই দুই অংশে ভাগ হয়।

**প্রমাণ:**

<table style="break-inside:auto;width:calc(100% - 2px)"><thead><tr><th style="width:57%">ধাপ</th><th>যথার্থতা</th></tr></thead><tbody>
<tr style="break-inside:avoid"><td style="text-align:left">(১) অঙ্কিত বড় ক্ষেত্রটি বর্গক্ষেত্র। এর ক্ষেত্রফল $(a + b)^{২}$</td><td style="text-align:left">[বাহুগুলোর প্রত্যেকটির দৈর্ঘ্য $a + b$ এবং কোণগুলো সমকোণ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(২) ভেতরের ছোট চতুর্ভুজ ক্ষেত্রটি বর্গক্ষেত্র। এর ক্ষেত্রফল $c^{২}$</td><td style="text-align:left">[বাহুগুলোর প্রত্যেকটির দৈর্ঘ্য $c$ এবং কোণগুলো সমকোণ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৩) অঙ্কনানুসারে, বড় বর্গক্ষেত্রের ক্ষেত্রফল চারটি ত্রিভুজক্ষেত্র ও ছোট বর্গক্ষেত্রের ক্ষেত্রফলের সমষ্টির সমান।</td><td style="text-align:left">[পুরো ক্ষেত্র তার অংশগুলোর যোগফল]</td></tr>
</tbody></table>

$$\begin{aligned}
\text{অর্থাৎ, } (a + b)^{২} &= ৪ \times \dfrac{১}{২} \times a \times b + c^{২} \\
\text{বা, } a^{২} + ২ab + b^{২} &= ২ab + c^{২} \\
\therefore\ c^{২} &= a^{২} + b^{২} \qquad \text{(প্রমাণিত)}
\end{aligned}$$

::: easy প্রমাণ ৩ আসলে কী বলছে
এখানেও বুদ্ধি একই: **বড় বর্গটির ক্ষেত্রফল দুইভাবে হিসাব।**

- সরাসরি: বাহু $(a + b)$, তাই ক্ষেত্রফল $(a + b)^{২} = a^{২} + ২ab + b^{২}$।
- টুকরা জুড়ে: চারটি ত্রিভুজ (প্রতিটি $\dfrac{১}{২}ab$, মোট $২ab$) + মাঝের বর্গ ($c^{২}$)।
- দুই হিসাব সমান লিখলে $২ab$ কেটে যায়, থাকে $a^{২} + b^{২} = c^{২}$।

**মাঝের চতুর্ভুজটির কোণ সমকোণ কেন?** বড় বর্গের যেকোনো বাহুর ওপরের একটি বিন্দু দেখো, যেখানে দুইটি ত্রিভুজ এসে মিলেছে। সেখানে সরলরেখার এক পাশে তিনটি কোণ আছে: দুই ত্রিভুজের দুইটি সূক্ষ্মকোণ এবং মাঝের চতুর্ভুজের একটি কোণ। তিনটি মিলে $১৮০^{\circ}$। সূক্ষ্মকোণ দুইটি একই ত্রিভুজের দুই সূক্ষ্মকোণের সমান, তাই তাদের যোগফল $৯০^{\circ}$। অতএব চতুর্ভুজের কোণটি $১৮০^{\circ} - ৯০^{\circ} = ৯০^{\circ}$।
:::

### প্রমাণ ৪: $(a - b)^{২}$-এর বিস্তৃতির সাহায্যে (পাঠ্যবইয়ের কাজ)

::: work কাজ ১ (পৃষ্ঠা ১৪৪)
$(a - b)^{২}$ এর বিস্তৃতির সাহায্যে পিথাগোরাসের উপপাদ্যটি প্রমাণ করো।

::: sol
**বিশেষ নির্বচন:** মনে করি, একটি সমকোণী ত্রিভুজের অতিভুজ $c$ এবং অপর দুই বাহু $a$ ও $b$, যেখানে $a > b$।
প্রমাণ করতে হবে, $c^{২} = a^{২} + b^{২}$।

<svg viewBox="0 0 290 270" width="246" data-caption="চিত্র: c বাহুর বর্গক্ষেত্রের ভেতরে চারটি সমকোণী ত্রিভুজ ও মাঝখানে (a − b) বাহুর ছোট বর্গক্ষেত্র">
<polygon points="35,245 255,245 255,25 35,25" fill="#ffffff" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="35,245 255,245 175.8,139.4" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.3" stroke-linejoin="round"/>
<polygon points="255,245 255,25 149.4,104.2" fill="#dbeafe" stroke="#1e293b" stroke-width="1.3" stroke-linejoin="round"/>
<polygon points="255,25 35,25 114.2,130.6" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.3" stroke-linejoin="round"/>
<polygon points="35,25 35,245 140.6,165.8" fill="#dbeafe" stroke="#1e293b" stroke-width="1.3" stroke-linejoin="round"/>
<polygon points="175.8,139.4 149.4,104.2 114.2,130.6 140.6,165.8" fill="#fef3c7" stroke="#1e293b" stroke-width="1.3" stroke-linejoin="round"/>
<polygon points="35,245 255,245 255,25 35,25" fill="none" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polyline points="170.2,143.6 174.4,149.2 180,145" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="153.6,109.8 159.2,105.6 155,100" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="119.8,126.4 115.6,120.8 110,125" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="136.4,160.2 130.8,164.4 135,170" fill="none" stroke="#1e293b" stroke-width="1"/>
<text x="145" y="261.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="267" y="139.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="145" y="17.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="23" y="139.6" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">c</text>
<text x="104.4" y="210" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="207.4" y="202.8" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="215.5" y="180.2" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="208.2" y="77.1" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="185.6" y="69.1" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="82.6" y="76.3" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="74.5" y="98.9" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">a</text>
<text x="81.8" y="202" font-size="13" text-anchor="middle" fill="#1e293b" font-style="italic">b</text>
<text x="145" y="138.8" font-size="11" text-anchor="middle" fill="#1e293b" font-style="italic">a−b</text>
</svg>

**অঙ্কন:** $c$ বাহুবিশিষ্ট একটি বর্গক্ষেত্র আঁকি। এর প্রতিটি বাহুকে অতিভুজ ধরে বর্গক্ষেত্রের **ভেতরের দিকে** প্রদত্ত ত্রিভুজের সমান একটি করে মোট চারটি সমকোণী ত্রিভুজ চিত্রের মতো আঁকি। তাহলে মাঝখানে একটি ছোট চতুর্ভুজ ফাঁকা থাকে।

**প্রমাণ:**

<table style="break-inside:auto;width:calc(100% - 2px)"><thead><tr><th style="width:57%">ধাপ</th><th>যথার্থতা</th></tr></thead><tbody>
<tr style="break-inside:avoid"><td style="text-align:left">(১) বড় ক্ষেত্রটি বর্গক্ষেত্র; এর ক্ষেত্রফল $c^{২}$</td><td style="text-align:left">[প্রত্যেক বাহুর দৈর্ঘ্য $c$]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(২) মাঝের ছোট চতুর্ভুজটি বর্গক্ষেত্র, যার প্রত্যেক বাহু $(a - b)$; এর ক্ষেত্রফল $(a - b)^{২}$</td><td style="text-align:left">[প্রত্যেক বাহু ${a - b}$ একক এবং প্রত্যেক কোণ সমকোণ; কারণ নিচে দেওয়া হলো]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৩) চারটি ত্রিভুজক্ষেত্রের প্রত্যেকটির ক্ষেত্রফল $\dfrac{১}{২}ab$</td><td style="text-align:left">[সমকোণ-সংলগ্ন বাহু $a$ ও $b$]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৪) বড় বর্গক্ষেত্রের ক্ষেত্রফল $=$ চারটি ত্রিভুজক্ষেত্রের ক্ষেত্রফল $+$ ছোট বর্গক্ষেত্রের ক্ষেত্রফল</td><td style="text-align:left">[পুরো ক্ষেত্র তার অংশগুলোর যোগফল]</td></tr>
</tbody></table>

$$\begin{aligned}
\text{অর্থাৎ, } c^{২} &= ৪ \times \dfrac{১}{২}ab + (a - b)^{২} \\
&= ২ab + a^{২} - ২ab + b^{২} \qquad [(a - b)^{২} = a^{২} - ২ab + b^{২}] \\
&= a^{২} + b^{২}
\end{aligned}$$

$$\therefore\ c^{২} = a^{২} + b^{২} \qquad \text{(প্রমাণিত)}$$

**(২) নম্বর ধাপের কারণ:** বড় বর্গের প্রতিটি কোনায় পাশাপাশি দুই ত্রিভুজের দুইটি সূক্ষ্মকোণ মিলেছে, আর এরা একই ত্রিভুজের দুই সূক্ষ্মকোণের সমান; তাই এদের সমষ্টি $৯০^{\circ}$, অর্থাৎ বর্গের কোণের সমান। ফলে একটি ত্রিভুজের $a$ বাহু বরাবরই পাশের ত্রিভুজের $b$ বাহু বসে, আর বাকি থাকে ${a - b}$ একক — এটিই মাঝের চতুর্ভুজের বাহু। আবার এই চতুর্ভুজের প্রতিটি কোণ একটি ত্রিভুজের সমকোণের সম্পূরক কোণ, তাই প্রতিটি কোণ $১৮০^{\circ} - ৯০^{\circ} = ৯০^{\circ}$।

**মিলিয়ে দেখো:** $a = ৪$, $b = ৩$, $c = ৫$ হলে চারটি ত্রিভুজ $= ৪ \times ৬ = ২৪$ এবং ছোট বর্গ $= (৪ - ৩)^{২} = ১$; মোট $২৪ + ১ = ২৫ = ৫^{২}$।

*দ্রষ্টব্য:* $a = b$ হলে মাঝের বর্গটি থাকে না ($a - b = ০$); তখনও $c^{২} = ২ab = a^{২} + b^{২}$ ঠিক থাকে।
:::
:::

::: tip পরীক্ষার জন্য
- প্রশ্নে নির্দিষ্ট পদ্ধতির কথা বলা থাকলে (যেমন "দুইটি সমকোণী ত্রিভুজের সাহায্যে" বা "বীজগণিতের সাহায্যে") সেই পদ্ধতিতেই প্রমাণ করতে হবে। কিছু বলা না থাকলে যেকোনো একটি প্রমাণ লিখলেই চলবে।
- প্রশ্নের ত্রিভুজের নাম ($PQR$, $LMN$ ইত্যাদি) আলাদা হলে প্রমাণের ভেতরের অক্ষরগুলোও সেই অনুযায়ী বদলে লিখবে।
- প্রতিটি প্রমাণে চারটি অংশ থাকবে: চিত্র, বিশেষ নির্বচন, অঙ্কন, প্রমাণ (ধাপ ও যথার্থতা)।
:::
