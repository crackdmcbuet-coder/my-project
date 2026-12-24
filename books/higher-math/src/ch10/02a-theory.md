## ১০.২ দ্বিপদী সহগের চিহ্ন ও সরাসরি বিস্তৃতির সূত্র

### প্যাসকেলের ত্রিভুজের দুর্বলতা

প্যাসকেলের ত্রিভুজ সহজ, কিন্তু তার একটি বড় অসুবিধা আছে: কোনো সারি লিখতে হলে তার আগের সারিটি জানা চাই। $(1+y)^5$ এর সহগ পেতে $(1+y)^4$ এর সহগ লাগে, তার জন্য লাগে $(1+y)^3$ এর সহগ, এভাবে একেবারে চূড়া পর্যন্ত। প্রতিটি সহগের জন্যও ঠিক উপরের দুটি সহগ জানতে হয়।

::: concept সিঁড়ি বনাম লিফট
প্যাসকেলের ত্রিভুজ যেন সিঁড়ি: দশ তলায় যেতে হলে নয়টি তলা পেরোতে হবে। আমরা চাই একটি লিফট, অর্থাৎ এমন একটি সূত্র, যাতে শুধু তলার নম্বর ($n$) আর ঘরের নম্বর ($r$) বসালেই সহগটি সরাসরি বেরিয়ে আসে।

এটি সম্ভব, কারণ একটি সহগ ঠিক দুটি জিনিসের উপর নির্ভর করে: **ঘাত কত** এবং **পদটি কোন অবস্থানে আছে**।
:::

::: compare প্যাসকেলের ত্রিভুজ বনাম সরাসরি সূত্র
| বৈশিষ্ট্য | প্যাসকেলের ত্রিভুজ | সরাসরি সূত্র |
|---|---|---|
| যা জানতে হয় | আগের সব সারি | শুধু $n$ ও $r$ |
| কাজের ধরন | যোগ | গুণ ও ভাগ |
| একটিমাত্র সহগ চাইলে | তবু পুরো ত্রিভুজ লাগে | এক ধাপেই পাওয়া যায় |
| কখন সুবিধা | $n$ ছোট হলে, সব পদ লাগলে | $n$ বড় হলে বা নির্দিষ্ট পদ চাইলে |
:::

### নতুন চিহ্ন $\dbinom{n}{r}$

দ্বিপদী সহগ বোঝাতে আমরা $\dbinom{n}{r}$ চিহ্নটি ব্যবহার করব। এখানে $n$ হলো ঘাত, আর $r$ পদের অবস্থানের সাথে যুক্ত। $n=4$ নিয়ে দেখো। $(1+y)^4 = 1+4y+6y^2+4y^3+y^4$ এর পদ $5$টি।

::: fig চিত্র: $(1+y)^4$ এর পাঁচটি পদ, তাদের সহগ ও নতুন চিহ্ন
<svg viewBox="0 0 545 206" width="500" class="anim">
<text x="14" y="39" class="bn" text-anchor="start">পদের নাম</text><text x="14" y="83" class="bn" text-anchor="start">পদ</text>
<text x="14" y="127" class="bn" text-anchor="start">সহগ</text><text x="14" y="181" class="bn" text-anchor="start">নতুন চিহ্ন</text>
<rect x="118" y="16" width="64" height="34" rx="6" class="fillA sA s1"/><text x="150" y="38" class="lbl s1" text-anchor="middle">T<tspan dy="4" font-size="11" font-family="KaTeX_Main" font-style="normal">1</tspan></text>
<text x="150" y="83" class="lbl s1" text-anchor="middle"><tspan font-family="KaTeX_Main" font-style="normal">1</tspan></text><text x="150" y="127" class="num b tB s1" text-anchor="middle">1</text>
<path d="M141 159 Q133 176 141 193" class="thin s1"/><path d="M159 159 Q167 176 159 193" class="thin s1"/>
<text x="150" y="173" class="num tA s1" text-anchor="middle">4</text><text x="150" y="190" class="num tA s1" text-anchor="middle">0</text>
<rect x="203" y="16" width="64" height="34" rx="6" class="fillA sA s2"/><text x="235" y="38" class="lbl s2" text-anchor="middle">T<tspan dy="4" font-size="11" font-family="KaTeX_Main" font-style="normal">2</tspan></text>
<text x="235" y="83" class="lbl s2" text-anchor="middle"><tspan font-family="KaTeX_Main" font-style="normal">4</tspan>y</text><text x="235" y="127" class="num b tB s2" text-anchor="middle">4</text>
<path d="M226 159 Q218 176 226 193" class="thin s2"/><path d="M244 159 Q252 176 244 193" class="thin s2"/>
<text x="235" y="173" class="num tA s2" text-anchor="middle">4</text><text x="235" y="190" class="num tA s2" text-anchor="middle">1</text>
<rect x="288" y="16" width="64" height="34" rx="6" class="fillA sA s3"/><text x="320" y="38" class="lbl s3" text-anchor="middle">T<tspan dy="4" font-size="11" font-family="KaTeX_Main" font-style="normal">3</tspan></text>
<text x="320" y="83" class="lbl s3" text-anchor="middle"><tspan font-family="KaTeX_Main" font-style="normal">6</tspan>y²</text><text x="320" y="127" class="num b tB s3" text-anchor="middle">6</text>
<path d="M311 159 Q303 176 311 193" class="thin s3"/><path d="M329 159 Q337 176 329 193" class="thin s3"/>
<text x="320" y="173" class="num tA s3" text-anchor="middle">4</text><text x="320" y="190" class="num tA s3" text-anchor="middle">2</text>
<rect x="373" y="16" width="64" height="34" rx="6" class="fillA sA s4"/><text x="405" y="38" class="lbl s4" text-anchor="middle">T<tspan dy="4" font-size="11" font-family="KaTeX_Main" font-style="normal">4</tspan></text>
<text x="405" y="83" class="lbl s4" text-anchor="middle"><tspan font-family="KaTeX_Main" font-style="normal">4</tspan>y³</text><text x="405" y="127" class="num b tB s4" text-anchor="middle">4</text>
<path d="M396 159 Q388 176 396 193" class="thin s4"/><path d="M414 159 Q422 176 414 193" class="thin s4"/>
<text x="405" y="173" class="num tA s4" text-anchor="middle">4</text><text x="405" y="190" class="num tA s4" text-anchor="middle">3</text>
<rect x="458" y="16" width="64" height="34" rx="6" class="fillA sA s5"/><text x="490" y="38" class="lbl s5" text-anchor="middle">T<tspan dy="4" font-size="11" font-family="KaTeX_Main" font-style="normal">5</tspan></text>
<text x="490" y="83" class="lbl s5" text-anchor="middle">y⁴</text><text x="490" y="127" class="num b tB s5" text-anchor="middle">1</text>
<path d="M481 159 Q473 176 481 193" class="thin s5"/><path d="M499 159 Q507 176 499 193" class="thin s5"/>
<text x="490" y="173" class="num tA s5" text-anchor="middle">4</text><text x="490" y="190" class="num tA s5" text-anchor="middle">4</text>
<line x1="10" y1="102" x2="535" y2="102" class="grid"/><line x1="10" y1="146" x2="535" y2="146" class="grid"/>
<line x1="10" y1="60" x2="535" y2="60" class="grid"/>
</svg>
:::

লক্ষ করো, নিচের সংখ্যাটি $1$ থেকে নয়, $0$ থেকে শুরু হয়েছে। কারণ প্রথম পদে $y$ এর ঘাত $0$। তাই $r$ আসলে ওই পদে $y$ এর ঘাত, আর পদের ক্রমিক নম্বর তার চেয়ে $1$ বেশি।

::: formula $(r+1)$ তম পদের সহগ
$(1+y)^n$ এর বিস্তৃতিতে $(r+1)$ তম পদ $T_{r+1}$ এর সহগ $\dbinom{n}{r}$, অর্থাৎ

$$T_{r+1}=\binom{n}{r}y^r \qquad (r=0,\,1,\,2,\,\ldots,\,n)$$

এখানে $n$ একটি অঋণাত্মক পূর্ণসংখ্যা।
:::

::: warn
- $\dbinom{n}{r}$ ভগ্নাংশ **নয়**, মাঝে কোনো দাগ নেই। $\dbinom{4}{2}=6$, কিন্তু $\dfrac{4}{2}=2$।
- তৃতীয় পদের জন্য $r=3$ নয়, $r=2$। পদের নম্বর থেকে সব সময় $1$ বাদ দাও।
:::

::: example বাড়তি উদাহরণ: পদ থেকে চিহ্ন
নিচের পদগুলোর সহগ $\dbinom{n}{r}$ চিহ্নে লেখো: (ক) $(1+y)^4$ এর তৃতীয় পদ, (খ) $(1+y)^5$ এর তৃতীয় ও চতুর্থ পদ।

::: sol
**(ক)** তৃতীয় পদ $=T_3=T_{2+1}$, তাই $r=2$। এখানে $n=4$। সহগ $\dbinom{4}{2}$।

**(খ)** তৃতীয় পদ $T_{2+1}$, তাই $r=2$ এবং সহগ $\dbinom{5}{2}$। চতুর্থ পদ $T_{3+1}$, তাই $r=3$ এবং সহগ $\dbinom{5}{3}$।

**উত্তর:** (ক) $\dbinom{4}{2}$; (খ) $\dbinom{5}{2}$ ও $\dbinom{5}{3}$
:::
:::

### নতুন চিহ্নে প্যাসকেলের ত্রিভুজ

এবার $n=1$ থেকে $n=5$ পর্যন্ত পুরো ত্রিভুজটি নতুন চিহ্নে সাজাই। প্রতিটি ঘরে চিহ্নের পাশে তার মানও দেওয়া আছে।

নিচের ত্রিভুজের বাম দিকের হেলানো ধার ধরে নামলে দুটি সহজ নিয়ম চোখে পড়ে।

- **একেবারে ধারের ঘর:** $\dbinom{1}{0}=1,\ \dbinom{2}{0}=1,\ \dbinom{3}{0}=1,\ \ldots$ তাই $\dbinom{n}{0}=1$
- **তার ঠিক পরের হেলানো সারি:** $\dbinom{1}{1}=1,\ \dbinom{2}{1}=2,\ \dbinom{3}{1}=3,\ \ldots$ তাই $\dbinom{n}{1}=n$

::: fig চিত্র: নতুন চিহ্নে প্যাসকেলের ত্রিভুজ ($n=1$ থেকে $5$)। সবুজ: প্রান্তের $1$; কমলা: দ্বিতীয় ঘর, যার মান $n$ ($n=1$ এ দ্বিতীয় ঘরটিই ডান প্রান্ত)
<svg viewBox="0 0 545 292" width="500" class="anim">
<text x="14" y="35" class="lbl s1" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 1</tspan></text><rect x="226.0" y="7" width="68" height="46" rx="6" class="fillC sC s1"/>
<path d="M238.0 13 Q230.0 30 238.0 47" class="thin s1"/><path d="M256.0 13 Q264.0 30 256.0 47" class="thin s1"/>
<text x="247.0" y="27" class="num  s1" text-anchor="middle">1</text><text x="247.0" y="44" class="num  s1" text-anchor="middle">0</text>
<text x="278.0" y="35" class="num b tD s1" text-anchor="middle">1</text><rect x="306.0" y="7" width="68" height="46" rx="6" class="fillC sC s1"/>
<path d="M318.0 13 Q310.0 30 318.0 47" class="thin s1"/><path d="M336.0 13 Q344.0 30 336.0 47" class="thin s1"/>
<text x="327.0" y="27" class="num  s1" text-anchor="middle">1</text><text x="327.0" y="44" class="num  s1" text-anchor="middle">1</text>
<text x="358.0" y="35" class="num b tD s1" text-anchor="middle">1</text><text x="14" y="93" class="lbl s2" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 2</tspan></text>
<rect x="186.0" y="65" width="68" height="46" rx="6" class="fillC sC s2"/><path d="M198.0 71 Q190.0 88 198.0 105" class="thin s2"/>
<path d="M216.0 71 Q224.0 88 216.0 105" class="thin s2"/><text x="207.0" y="85" class="num  s2" text-anchor="middle">2</text>
<text x="207.0" y="102" class="num  s2" text-anchor="middle">0</text><text x="238.0" y="93" class="num b tD s2" text-anchor="middle">1</text>
<rect x="266.0" y="65" width="68" height="46" rx="6" class="fillB sB s2"/><path d="M278.0 71 Q270.0 88 278.0 105" class="thin s2"/>
<path d="M296.0 71 Q304.0 88 296.0 105" class="thin s2"/><text x="287.0" y="85" class="num  s2" text-anchor="middle">2</text>
<text x="287.0" y="102" class="num  s2" text-anchor="middle">1</text><text x="318.0" y="93" class="num b tD s2" text-anchor="middle">2</text>
<rect x="346.0" y="65" width="68" height="46" rx="6" class="fillC sC s2"/><path d="M358.0 71 Q350.0 88 358.0 105" class="thin s2"/>
<path d="M376.0 71 Q384.0 88 376.0 105" class="thin s2"/><text x="367.0" y="85" class="num  s2" text-anchor="middle">2</text>
<text x="367.0" y="102" class="num  s2" text-anchor="middle">2</text><text x="398.0" y="93" class="num b tD s2" text-anchor="middle">1</text>
<text x="14" y="151" class="lbl s3" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 3</tspan></text><rect x="146.0" y="123" width="68" height="46" rx="6" class="fillC sC s3"/>
<path d="M158.0 129 Q150.0 146 158.0 163" class="thin s3"/><path d="M176.0 129 Q184.0 146 176.0 163" class="thin s3"/>
<text x="167.0" y="143" class="num  s3" text-anchor="middle">3</text><text x="167.0" y="160" class="num  s3" text-anchor="middle">0</text>
<text x="198.0" y="151" class="num b tD s3" text-anchor="middle">1</text><rect x="226.0" y="123" width="68" height="46" rx="6" class="fillB sB s3"/>
<path d="M238.0 129 Q230.0 146 238.0 163" class="thin s3"/><path d="M256.0 129 Q264.0 146 256.0 163" class="thin s3"/>
<text x="247.0" y="143" class="num  s3" text-anchor="middle">3</text><text x="247.0" y="160" class="num  s3" text-anchor="middle">1</text>
<text x="278.0" y="151" class="num b tD s3" text-anchor="middle">3</text><rect x="306.0" y="123" width="68" height="46" rx="6" class="fillW s3"/>
<path d="M318.0 129 Q310.0 146 318.0 163" class="thin s3"/><path d="M336.0 129 Q344.0 146 336.0 163" class="thin s3"/>
<text x="327.0" y="143" class="num  s3" text-anchor="middle">3</text><text x="327.0" y="160" class="num  s3" text-anchor="middle">2</text>
<text x="358.0" y="151" class="num b tD s3" text-anchor="middle">3</text><rect x="386.0" y="123" width="68" height="46" rx="6" class="fillC sC s3"/>
<path d="M398.0 129 Q390.0 146 398.0 163" class="thin s3"/><path d="M416.0 129 Q424.0 146 416.0 163" class="thin s3"/>
<text x="407.0" y="143" class="num  s3" text-anchor="middle">3</text><text x="407.0" y="160" class="num  s3" text-anchor="middle">3</text>
<text x="438.0" y="151" class="num b tD s3" text-anchor="middle">1</text><text x="14" y="209" class="lbl s4" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 4</tspan></text>
<rect x="106.0" y="181" width="68" height="46" rx="6" class="fillC sC s4"/><path d="M118.0 187 Q110.0 204 118.0 221" class="thin s4"/>
<path d="M136.0 187 Q144.0 204 136.0 221" class="thin s4"/><text x="127.0" y="201" class="num  s4" text-anchor="middle">4</text>
<text x="127.0" y="218" class="num  s4" text-anchor="middle">0</text><text x="158.0" y="209" class="num b tD s4" text-anchor="middle">1</text>
<rect x="186.0" y="181" width="68" height="46" rx="6" class="fillB sB s4"/><path d="M198.0 187 Q190.0 204 198.0 221" class="thin s4"/>
<path d="M216.0 187 Q224.0 204 216.0 221" class="thin s4"/><text x="207.0" y="201" class="num  s4" text-anchor="middle">4</text>
<text x="207.0" y="218" class="num  s4" text-anchor="middle">1</text><text x="238.0" y="209" class="num b tD s4" text-anchor="middle">4</text>
<rect x="266.0" y="181" width="68" height="46" rx="6" class="fillW s4"/><path d="M278.0 187 Q270.0 204 278.0 221" class="thin s4"/>
<path d="M296.0 187 Q304.0 204 296.0 221" class="thin s4"/><text x="287.0" y="201" class="num  s4" text-anchor="middle">4</text>
<text x="287.0" y="218" class="num  s4" text-anchor="middle">2</text><text x="318.0" y="209" class="num b tD s4" text-anchor="middle">6</text>
<rect x="346.0" y="181" width="68" height="46" rx="6" class="fillW s4"/><path d="M358.0 187 Q350.0 204 358.0 221" class="thin s4"/>
<path d="M376.0 187 Q384.0 204 376.0 221" class="thin s4"/><text x="367.0" y="201" class="num  s4" text-anchor="middle">4</text>
<text x="367.0" y="218" class="num  s4" text-anchor="middle">3</text><text x="398.0" y="209" class="num b tD s4" text-anchor="middle">4</text>
<rect x="426.0" y="181" width="68" height="46" rx="6" class="fillC sC s4"/><path d="M438.0 187 Q430.0 204 438.0 221" class="thin s4"/>
<path d="M456.0 187 Q464.0 204 456.0 221" class="thin s4"/><text x="447.0" y="201" class="num  s4" text-anchor="middle">4</text>
<text x="447.0" y="218" class="num  s4" text-anchor="middle">4</text><text x="478.0" y="209" class="num b tD s4" text-anchor="middle">1</text>
<text x="14" y="267" class="lbl s5" text-anchor="start">n <tspan font-family="KaTeX_Main" font-style="normal">= 5</tspan></text><rect x="66.0" y="239" width="68" height="46" rx="6" class="fillC sC s5"/>
<path d="M78.0 245 Q70.0 262 78.0 279" class="thin s5"/><path d="M96.0 245 Q104.0 262 96.0 279" class="thin s5"/>
<text x="87.0" y="259" class="num  s5" text-anchor="middle">5</text><text x="87.0" y="276" class="num  s5" text-anchor="middle">0</text>
<text x="118.0" y="267" class="num b tD s5" text-anchor="middle">1</text><rect x="146.0" y="239" width="68" height="46" rx="6" class="fillB sB s5"/>
<path d="M158.0 245 Q150.0 262 158.0 279" class="thin s5"/><path d="M176.0 245 Q184.0 262 176.0 279" class="thin s5"/>
<text x="167.0" y="259" class="num  s5" text-anchor="middle">5</text><text x="167.0" y="276" class="num  s5" text-anchor="middle">1</text>
<text x="198.0" y="267" class="num b tD s5" text-anchor="middle">5</text><rect x="226.0" y="239" width="68" height="46" rx="6" class="fillW s5"/>
<path d="M238.0 245 Q230.0 262 238.0 279" class="thin s5"/><path d="M256.0 245 Q264.0 262 256.0 279" class="thin s5"/>
<text x="247.0" y="259" class="num  s5" text-anchor="middle">5</text><text x="247.0" y="276" class="num  s5" text-anchor="middle">2</text>
<text x="278.0" y="267" class="num b tD s5" text-anchor="middle">10</text><rect x="306.0" y="239" width="68" height="46" rx="6" class="fillW s5"/>
<path d="M318.0 245 Q310.0 262 318.0 279" class="thin s5"/><path d="M336.0 245 Q344.0 262 336.0 279" class="thin s5"/>
<text x="327.0" y="259" class="num  s5" text-anchor="middle">5</text><text x="327.0" y="276" class="num  s5" text-anchor="middle">3</text>
<text x="358.0" y="267" class="num b tD s5" text-anchor="middle">10</text><rect x="386.0" y="239" width="68" height="46" rx="6" class="fillW s5"/>
<path d="M398.0 245 Q390.0 262 398.0 279" class="thin s5"/><path d="M416.0 245 Q424.0 262 416.0 279" class="thin s5"/>
<text x="407.0" y="259" class="num  s5" text-anchor="middle">5</text><text x="407.0" y="276" class="num  s5" text-anchor="middle">4</text>
<text x="438.0" y="267" class="num b tD s5" text-anchor="middle">5</text><rect x="466.0" y="239" width="68" height="46" rx="6" class="fillC sC s5"/>
<path d="M478.0 245 Q470.0 262 478.0 279" class="thin s5"/><path d="M496.0 245 Q504.0 262 496.0 279" class="thin s5"/>
<text x="487.0" y="259" class="num  s5" text-anchor="middle">5</text><text x="487.0" y="276" class="num  s5" text-anchor="middle">5</text>
<text x="518.0" y="267" class="num b tD s5" text-anchor="middle">1</text>
</svg>
:::

### $\dbinom{n}{r}$ এর মান বের করার নিয়ম

বাকি সহগগুলোও একটি নির্দিষ্ট ধাঁচ মেনে চলে। আগে $n=4$ এর মানগুলো দেখো।

$$\begin{aligned}
\binom{4}{0}&=1, \qquad \binom{4}{1}=\frac{4}{1}=4, \qquad \binom{4}{2}=\frac{4\times 3}{1\times 2}=6 \\[6pt]
\binom{4}{3}&=\frac{4\times 3\times 2}{1\times 2\times 3}=4, \qquad \binom{4}{4}=\frac{4\times 3\times 2\times 1}{1\times 2\times 3\times 4}=1
\end{aligned}$$

মানগুলো $1, 4, 6, 4, 1$, অর্থাৎ ত্রিভুজের $n=4$ সারি। $n=5$ এর জন্যও একই ধাঁচ খাটে।

$$\begin{aligned}
\binom{5}{0}&=1, \qquad \binom{5}{1}=\frac{5}{1}=5, \qquad \binom{5}{2}=\frac{5\times 4}{1\times 2}=10 \\[6pt]
\binom{5}{3}&=\frac{5\times 4\times 3}{1\times 2\times 3}=10, \qquad \binom{5}{4}=\frac{5\times 4\times 3\times 2}{1\times 2\times 3\times 4}=5 \\[6pt]
\binom{5}{5}&=\frac{5\times 4\times 3\times 2\times 1}{1\times 2\times 3\times 4\times 5}=1
\end{aligned}$$

প্রতিবার নিচের সংখ্যা $r$ যত, লবে ততটি এবং হরেও ততটি উৎপাদক। লবের উৎপাদকগুলো $n$ থেকে এক এক করে কমে:

$$\binom{5}{3}=\frac{5(5-1)(5-2)}{1\times 2\times 3}, \qquad \binom{6}{4}=\frac{6(6-1)(6-2)(6-3)}{1\times 2\times 3\times 4}$$

::: fig চিত্র: $\dbinom{6}{4}$ এর ভগ্নাংশটি যেভাবে তৈরি হয়
<svg viewBox="0 0 480 158" width="420" class="anim">
<path d="M51 63 Q43 80 51 97" class="thin "/><path d="M69 63 Q77 80 69 97" class="thin "/>
<text x="60" y="77" class="num b " text-anchor="middle">6</text><text x="60" y="94" class="num b " text-anchor="middle">4</text>
<text x="92" y="85" class="num" text-anchor="middle">=</text><line x1="112" y1="80" x2="376" y2="80" class="thick"/>
<rect x="125" y="36" width="40" height="32" rx="6" class="fillB sB s1"/><text x="145" y="57" class="num b s1" text-anchor="middle">6</text>
<rect x="125" y="92" width="40" height="32" rx="6" class="fillA sA s1"/><text x="145" y="113" class="num b s1" text-anchor="middle">1</text>
<rect x="191" y="36" width="40" height="32" rx="6" class="fillB sB s2"/><text x="211" y="57" class="num b s2" text-anchor="middle">5</text>
<rect x="191" y="92" width="40" height="32" rx="6" class="fillA sA s2"/><text x="211" y="113" class="num b s2" text-anchor="middle">2</text>
<text x="178" y="57" class="num s2" text-anchor="middle">×</text><text x="178" y="113" class="num s2" text-anchor="middle">×</text>
<rect x="257" y="36" width="40" height="32" rx="6" class="fillB sB s3"/><text x="277" y="57" class="num b s3" text-anchor="middle">4</text>
<rect x="257" y="92" width="40" height="32" rx="6" class="fillA sA s3"/><text x="277" y="113" class="num b s3" text-anchor="middle">3</text>
<text x="244" y="57" class="num s3" text-anchor="middle">×</text><text x="244" y="113" class="num s3" text-anchor="middle">×</text>
<rect x="323" y="36" width="40" height="32" rx="6" class="fillB sB s4"/><text x="343" y="57" class="num b s4" text-anchor="middle">3</text>
<rect x="323" y="92" width="40" height="32" rx="6" class="fillA sA s4"/><text x="343" y="113" class="num b s4" text-anchor="middle">4</text>
<text x="310" y="57" class="num s4" text-anchor="middle">×</text><text x="310" y="113" class="num s4" text-anchor="middle">×</text>
<text x="244" y="22" class="bn tB" text-anchor="middle">উপরে: ৬ থেকে কমতে থাকা ৪টি সংখ্যা</text><text x="244" y="146" class="bn tA" text-anchor="middle">নিচে: ১ থেকে বাড়তে থাকা ৪টি সংখ্যা</text>
<text x="404" y="85" class="num b s5" text-anchor="middle">= 15</text>
</svg>
:::

শেষ উৎপাদকটি খেয়াল করো। $r=3$ হলে তা $(5-2)$, $r=4$ হলে $(6-3)$, অর্থাৎ $n$ থেকে $(r-1)$ বাদ। তাই সাধারণভাবে শেষ উৎপাদক $n-(r-1)=n-r+1$।

::: formula দ্বিপদী সহগের মান
$$\binom{n}{0}=1, \qquad \binom{n}{n}=1$$

$$\binom{n}{r}=\frac{n(n-1)(n-2)\cdots(n-r+1)}{1\times 2\times 3\times\cdots\times r}$$

লবে ঠিক $r$টি উৎপাদক, হরেও ঠিক $r$টি ($n$ অঋণাত্মক পূর্ণসংখ্যা, $1\leq r\leq n$)।
:::

::: concept সূত্রটি কেন সত্য
$(1+y)^4=(1+y)(1+y)(1+y)(1+y)$। গুণ করার সময় প্রতিটি বন্ধনী থেকে হয় $1$, নয় $y$ নিতে হয়। $y^2$ পেতে হলে ঠিক দুটি বন্ধনী থেকে $y$ নিতে হবে। কতভাবে?

- প্রথম $y$ নেওয়ার বন্ধনী বাছা যায় $4$ ভাবে, দ্বিতীয়টির জন্য বাকি থাকে $3$টি। মোট $4\times 3=12$।
- কিন্তু "আগে ১ নম্বর, পরে ২ নম্বর" আর "আগে ২ নম্বর, পরে ১ নম্বর" একই জোড়া। তাই প্রতিটি জোড়া $1\times 2=2$ বার গোনা হয়েছে।

অতএব $y^2$ আসে $\dfrac{4\times 3}{1\times 2}=6$ বার, আর এটিই তার সহগ। একই যুক্তিতে $n$টি বন্ধনী থেকে $r$টি বাছলে লবে আসে $n(n-1)\cdots(n-r+1)$ এবং হরে $1\times2\times\cdots\times r$।
:::

::: fig চিত্র: চারটি বন্ধনীর দুটি থেকে $y$ নেওয়ার $6$টি উপায় (নিচে বন্ধনীর নম্বর)
<svg viewBox="0 0 548 160" width="500" class="anim">
<rect x="10" y="10" width="168" height="64" rx="6" class="fillW s1"/><circle cx="37" cy="36" r="14" class="fillB sB s1"/>
<text x="37" y="41" class="lbl b tB s1" text-anchor="middle">y</text><text x="37" y="66" class="bn small s1" text-anchor="middle">১</text>
<circle cx="75" cy="36" r="14" class="fillB sB s1"/><text x="75" y="41" class="lbl b tB s1" text-anchor="middle">y</text>
<text x="75" y="66" class="bn small s1" text-anchor="middle">২</text><circle cx="113" cy="36" r="14" class="fillA sA s1"/>
<text x="113" y="41" class="num s1" text-anchor="middle">1</text><text x="113" y="66" class="bn small s1" text-anchor="middle">৩</text>
<circle cx="151" cy="36" r="14" class="fillA sA s1"/><text x="151" y="41" class="num s1" text-anchor="middle">1</text>
<text x="151" y="66" class="bn small s1" text-anchor="middle">৪</text><rect x="190" y="10" width="168" height="64" rx="6" class="fillW s2"/>
<circle cx="217" cy="36" r="14" class="fillB sB s2"/><text x="217" y="41" class="lbl b tB s2" text-anchor="middle">y</text>
<text x="217" y="66" class="bn small s2" text-anchor="middle">১</text><circle cx="255" cy="36" r="14" class="fillA sA s2"/>
<text x="255" y="41" class="num s2" text-anchor="middle">1</text><text x="255" y="66" class="bn small s2" text-anchor="middle">২</text>
<circle cx="293" cy="36" r="14" class="fillB sB s2"/><text x="293" y="41" class="lbl b tB s2" text-anchor="middle">y</text>
<text x="293" y="66" class="bn small s2" text-anchor="middle">৩</text><circle cx="331" cy="36" r="14" class="fillA sA s2"/>
<text x="331" y="41" class="num s2" text-anchor="middle">1</text><text x="331" y="66" class="bn small s2" text-anchor="middle">৪</text>
<rect x="370" y="10" width="168" height="64" rx="6" class="fillW s3"/><circle cx="397" cy="36" r="14" class="fillB sB s3"/>
<text x="397" y="41" class="lbl b tB s3" text-anchor="middle">y</text><text x="397" y="66" class="bn small s3" text-anchor="middle">১</text>
<circle cx="435" cy="36" r="14" class="fillA sA s3"/><text x="435" y="41" class="num s3" text-anchor="middle">1</text>
<text x="435" y="66" class="bn small s3" text-anchor="middle">২</text><circle cx="473" cy="36" r="14" class="fillA sA s3"/>
<text x="473" y="41" class="num s3" text-anchor="middle">1</text><text x="473" y="66" class="bn small s3" text-anchor="middle">৩</text>
<circle cx="511" cy="36" r="14" class="fillB sB s3"/><text x="511" y="41" class="lbl b tB s3" text-anchor="middle">y</text>
<text x="511" y="66" class="bn small s3" text-anchor="middle">৪</text><rect x="10" y="86" width="168" height="64" rx="6" class="fillW s4"/>
<circle cx="37" cy="112" r="14" class="fillA sA s4"/><text x="37" y="117" class="num s4" text-anchor="middle">1</text>
<text x="37" y="142" class="bn small s4" text-anchor="middle">১</text><circle cx="75" cy="112" r="14" class="fillB sB s4"/>
<text x="75" y="117" class="lbl b tB s4" text-anchor="middle">y</text><text x="75" y="142" class="bn small s4" text-anchor="middle">২</text>
<circle cx="113" cy="112" r="14" class="fillB sB s4"/><text x="113" y="117" class="lbl b tB s4" text-anchor="middle">y</text>
<text x="113" y="142" class="bn small s4" text-anchor="middle">৩</text><circle cx="151" cy="112" r="14" class="fillA sA s4"/>
<text x="151" y="117" class="num s4" text-anchor="middle">1</text><text x="151" y="142" class="bn small s4" text-anchor="middle">৪</text>
<rect x="190" y="86" width="168" height="64" rx="6" class="fillW s5"/><circle cx="217" cy="112" r="14" class="fillA sA s5"/>
<text x="217" y="117" class="num s5" text-anchor="middle">1</text><text x="217" y="142" class="bn small s5" text-anchor="middle">১</text>
<circle cx="255" cy="112" r="14" class="fillB sB s5"/><text x="255" y="117" class="lbl b tB s5" text-anchor="middle">y</text>
<text x="255" y="142" class="bn small s5" text-anchor="middle">২</text><circle cx="293" cy="112" r="14" class="fillA sA s5"/>
<text x="293" y="117" class="num s5" text-anchor="middle">1</text><text x="293" y="142" class="bn small s5" text-anchor="middle">৩</text>
<circle cx="331" cy="112" r="14" class="fillB sB s5"/><text x="331" y="117" class="lbl b tB s5" text-anchor="middle">y</text>
<text x="331" y="142" class="bn small s5" text-anchor="middle">৪</text><rect x="370" y="86" width="168" height="64" rx="6" class="fillW s6"/>
<circle cx="397" cy="112" r="14" class="fillA sA s6"/><text x="397" y="117" class="num s6" text-anchor="middle">1</text>
<text x="397" y="142" class="bn small s6" text-anchor="middle">১</text><circle cx="435" cy="112" r="14" class="fillA sA s6"/>
<text x="435" y="117" class="num s6" text-anchor="middle">1</text><text x="435" y="142" class="bn small s6" text-anchor="middle">২</text>
<circle cx="473" cy="112" r="14" class="fillB sB s6"/><text x="473" y="117" class="lbl b tB s6" text-anchor="middle">y</text>
<text x="473" y="142" class="bn small s6" text-anchor="middle">৩</text><circle cx="511" cy="112" r="14" class="fillB sB s6"/>
<text x="511" y="117" class="lbl b tB s6" text-anchor="middle">y</text><text x="511" y="142" class="bn small s6" text-anchor="middle">৪</text>
</svg>
:::

::: steps $\dbinom{n}{r}$ এর মান বের করার ধাপ
1. **প্রান্ত দেখো:** $r=0$ বা $r=n$ হলে মান সরাসরি $1$।
2. **লব লেখো:** $n$ থেকে শুরু করে এক এক কমিয়ে ঠিক $r$টি সংখ্যা গুণ আকারে লেখো।
3. **হর লেখো:** $1$ থেকে $r$ পর্যন্ত সংখ্যাগুলো গুণ আকারে লেখো।
4. **কাটাকাটি করো:** মান সব সময় পূর্ণসংখ্যা হবে। ভগ্নাংশ থেকে গেলে কোথাও ভুল হয়েছে।
:::

::: example বাড়তি উদাহরণ: সহগের মান
মান নির্ণয় করো: (ক) $\dbinom{7}{3}$  (খ) $\dbinom{8}{5}$  (গ) $(1+y)^9$ এর বিস্তৃতির পঞ্চম পদের সহগ।

::: sol
**(ক)** $r=3$, তাই লবে ও হরে তিনটি করে উৎপাদক।

$$\binom{7}{3}=\frac{7\times 6\times 5}{1\times 2\times 3}=\frac{210}{6}=35$$

**(খ)** $r=5$, তাই পাঁচটি করে উৎপাদক।

$$\binom{8}{5}=\frac{8\times 7\times 6\times 5\times 4}{1\times 2\times 3\times 4\times 5}=\frac{6720}{120}=56$$

**(গ)** পঞ্চম পদ $T_5=T_{4+1}$, তাই $r=4$ এবং $n=9$।

$$\binom{9}{4}=\frac{9\times 8\times 7\times 6}{1\times 2\times 3\times 4}=\frac{3024}{24}=126$$

**উত্তর:** (ক) $35$; (খ) $56$; (গ) $126$
:::
:::

::: tip অর্ধেক হিসাবেই কাজ শেষ
ত্রিভুজের প্রতিটি সারি বাম-ডানে প্রতিসম। যেমন $\dbinom{5}{2}=\dbinom{5}{3}=10$, $\dbinom{4}{1}=\dbinom{4}{3}=4$। তাই $\dbinom{8}{5}$ এর বদলে $\dbinom{8}{3}=\dfrac{8\times7\times6}{1\times2\times3}=56$ বের করা অনেক সহজ। নিচের সংখ্যাটি $n$ এর অর্ধেকের বেশি হলে $r$ এর জায়গায় $n-r$ নাও।
:::

::: warn
লবের শেষ উৎপাদক $(n-r)$ নয়, $(n-r+1)$। $\dbinom{7}{3}$ এ শেষ উৎপাদক $7-3+1=5$। $\dfrac{7\times6\times5\times4}{1\times2\times3}$ লিখলে একটি উৎপাদক বেশি হয়ে যায়। উপর-নিচে সমান সংখ্যক উৎপাদক আছে কি না, গুনে দেখো।
:::
