## ১৬.৪ বৃত্ত সংক্রান্ত পরিমাপ

এতক্ষণ আমরা সোজা বাহু দিয়ে ঘেরা ক্ষেত্র মেপেছি। এবার বাঁকা রেখার পালা: বৃত্তের চারপাশের দৈর্ঘ্য কত, তার একটি টুকরোর দৈর্ঘ্য কত, আর ভেতরের জায়গাটুকু কত। সব মাপের চাবি একটিই, ব্যাসার্ধ $r$।

::: cards এক নজরে বৃত্তের পাঁচটি মাপ (ব্যাসার্ধ $r$, কেন্দ্রস্থ কোণ $\theta^\circ$)
- **পরিধি**
  $c=2\pi r$ — পুরো বৃত্তরেখার দৈর্ঘ্য
- **চাপের দৈর্ঘ্য**
  $s=\dfrac{\pi r\theta}{180}$ — বৃত্তরেখার একটি অংশের দৈর্ঘ্য
- **বৃত্তের ক্ষেত্রফল**
  $\pi r^2$ — বৃত্তের ভেতরের পুরো জায়গা
- **বৃত্তকলার ক্ষেত্রফল**
  $\dfrac{\theta}{360}\times\pi r^2$ — দুই ব্যাসার্ধ ও একটি চাপে ঘেরা ফালি
- **বলয়ের ক্ষেত্রফল**
  $\pi(R^2-r^2)$ — দুই সমকেন্দ্রিক বৃত্তের মাঝের জায়গা
:::

### ১. বৃত্তের পরিধি

::: concept চাকা একবার ঘুরলে কত দূর যায়?
চাকার গায়ে একটি রঙের ফোঁটা দাও। ফোঁটাটি মাটি ছুঁয়ে আছে, এমন অবস্থা থেকে চাকাটি গড়িয়ে দাও। ফোঁটা আবার মাটি ছুঁলে চাকা ঠিক এক পাক ঘুরেছে, আর চাকার পুরো ধারটি পথের উপর একবার বিছিয়ে গেছে। এই পথটুকুই চাকার **পরিধি**। ছোট-বড় যে চাকাই নাও, পরিধি সবসময় ব্যাসের একই গুণ, $3$ গুণের সামান্য বেশি। এই নির্দিষ্ট অনুপাতটির নাম $\pi$ (পাই)।
:::

::: fig চিত্র: এক পাকে চাকা তার পরিধির সমান পথ যায়
<svg viewBox="0 0 330 150" width="330" class="anim">
<line x1="20" y1="100" x2="310" y2="100"/>
<circle cx="258.5" cy="70" r="30" class="dash"/>
<circle cx="258.5" cy="100" r="3.5" class="dot"/>
<g>
<animateTransform attributeName="transform" type="translate" values="0 0;188.5 0;188.5 0" keyTimes="0;0.8;1" dur="5s" repeatCount="indefinite"/>
<g>
<animateTransform attributeName="transform" type="rotate" values="0 70 70;360 70 70;360 70 70" keyTimes="0;0.8;1" dur="5s" repeatCount="indefinite"/>
<circle cx="70" cy="70" r="30" class="fillA"/>
<line x1="70" y1="70" x2="70" y2="100" class="hl"/>
<circle cx="70" cy="70" r="2.5" class="dot"/>
<circle cx="70" cy="100" r="3.5" class="dot"/>
<text x="78" y="88" class="lbl">r</text>
</g>
</g>
<line x1="70" y1="116" x2="258.5" y2="116" class="aux arrow2"/>
<text x="164" y="136" class="num tA" text-anchor="middle">2πr</text>
</svg>
:::

::: formula বৃত্তের পরিধি
বৃত্তের দৈর্ঘ্যকে পরিধি বলে। ব্যাসার্ধ $r$ হলে
$$c = 2\pi r = \pi\times\text{ব্যাস}$$
এখানে $\pi = 3.14159265\ldots$ একটি **অমূলদ** সংখ্যা; হিসাবে আসন্ন মান $\pi\approx 3.1416$ ব্যবহার করা হয়।
:::

::: tip উত্তরে "(প্রায়)" লেখো কেন?
$\pi$ অমূলদ, তাই $3.1416$ বসালেই উত্তর আসন্ন হয়ে যায়। সে কারণে উত্তরের পাশে **(প্রায়)** লিখতে হয়। আর মাঝের ধাপে গোল না করে একেবারে শেষে দুই দশমিক স্থানে গোল করো; তাহলে ভুল জমে না।
:::

::: example উদাহরণ ১৮ — ব্যাস থেকে পরিধি
একটি বৃত্তের ব্যাস $26$ সেমি। এর পরিধি নির্ণয় করো।

::: sol
ব্যাসার্ধ $r=\dfrac{26}{2}=13$ সেমি।

$$\begin{aligned}
\text{পরিধি} &= 2\pi r \\
&= 2\times 3.1416\times 13 \\
&= 81.6816
\end{aligned}$$
**উত্তর:** $81.68$ সেমি (প্রায়)
:::
:::

::: example উদাহরণ ২০ — পরিধি ও ব্যাসের পার্থক্য থেকে ব্যাসার্ধ
একটি বৃত্তের পরিধি ও ব্যাসের পার্থক্য $90$ সেমি। বৃত্তটির ব্যাসার্ধ নির্ণয় করো।

::: sol
ব্যাসার্ধ $r$ সেমি হলে ব্যাস $2r$ সেমি ও পরিধি $2\pi r$ সেমি। $\pi>1$ বলে পরিধিই বড়। প্রশ্নমতে,

$$\begin{aligned}
2\pi r-2r &= 90 \\
2r(\pi-1) &= 90 \\
r &= \frac{90}{2(\pi-1)} = \frac{45}{3.1416-1} \\
&= \frac{45}{2.1416} \approx 21.01
\end{aligned}$$
**যাচাই:** $r=21.01$ হলে পরিধি $\approx 132.01$ ও ব্যাস $=42.02$; পার্থক্য $\approx 89.99$, যা $90$-এর খুব কাছে।

**উত্তর:** $21.01$ সেমি (প্রায়)
:::
:::

::: steps চাকার অঙ্ক করার ধাপ
1. **একক মেলাও:** পথ ও ব্যাসার্ধ একই এককে নাও (সবই মিটার, নয়তো সবই সেমি)।
2. **এক পাকের পথ:** এটি চাকার পরিধি $2\pi r$।
3. **সম্পর্ক লেখো:** পাক সংখ্যা $n$ হলে মোট পথ $= n\times 2\pi r$।
4. **অজানাটি বের করো:** $n$, $r$ বা পথ, যেটি চাওয়া হয়েছে।
:::

::: example উদাহরণ ২৩ — চাকা কতবার ঘুরবে
একটি চাকার ব্যাস $4.5$ মিটার। $360$ মিটার পথ যেতে চাকাটি কতবার ঘুরবে?

::: sol
ব্যাসার্ধ $r=\dfrac{4.5}{2}=2.25$ মিটার। ধরি, চাকাটি $n$ বার ঘুরবে।

$$\begin{aligned}
n\times 2\pi r &= 360 \\
n &= \frac{360}{2\times 3.1416\times 2.25} \\
&= \frac{360}{14.1372} \approx 25.46
\end{aligned}$$
অর্থাৎ $25$টি পূর্ণ পাকের পর আরও প্রায় অর্ধেক পাক লাগে।

**উত্তর:** প্রায় $25$ বার
:::
:::

::: example উদাহরণ ২৪ — দুই চাকার ব্যাসার্ধের অন্তর
$211$ মিটার $20$ সেমি পথ যেতে দুটি চাকা যথাক্রমে $32$ ও $48$ বার ঘোরে। চাকা দুটির ব্যাসার্ধের অন্তর নির্ণয় করো।

::: sol
পথ $=211\times100+20=21120$ সেমি। যে চাকা কম ঘোরে সেটিই বড়। তাই $32$ বার ঘোরা চাকার ব্যাসার্ধ $R$ সেমি, $48$ বার ঘোরা চাকার ব্যাসার্ধ $r$ সেমি ধরি; $R>r$।

বড় চাকার জন্য:
$$\begin{aligned}
32\times 2\pi R &= 21120 \\
R &= \frac{21120}{64\times 3.1416} \approx 105.04
\end{aligned}$$
ছোট চাকার জন্য:
$$\begin{aligned}
48\times 2\pi r &= 21120 \\
r &= \frac{21120}{96\times 3.1416} \approx 70.03
\end{aligned}$$
$\therefore R-r = 105.04-70.03 = 35.01$ সেমি $\approx 0.35$ মিটার।

**উত্তর:** $0.35$ মিটার (প্রায়)
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৩১৪)
একটি বৃত্তের পরিধি $440$ মিটার। ওই বৃত্তে অন্তর্লিখিত বর্গক্ষেত্রের বাহুর দৈর্ঘ্য নির্ণয় করো।

::: sol
::: fig চিত্র: অন্তর্লিখিত বর্গের কর্ণ বৃত্তের ব্যাস
<svg viewBox="0 0 240 230" width="230" class="anim">
<circle cx="120" cy="115" r="85" pathLength="1" class="draw s1"/>
<polygon points="59.9,54.9 180.1,54.9 180.1,175.1 59.9,175.1" class="fillA s2"/>
<line x1="59.9" y1="175.1" x2="180.1" y2="54.9" pathLength="1" class="draw s3 hl"/>
<path d="M168.1 175.1 v-12 h12" class="thin s2"/>
<circle cx="120" cy="115" r="2.5" class="dot s1"/>
<text x="50" y="50" class="lbl s2" text-anchor="middle">A</text>
<text x="50" y="190" class="lbl s2" text-anchor="middle">B</text>
<text x="190" y="190" class="lbl s2" text-anchor="middle">C</text>
<text x="190" y="50" class="lbl s2" text-anchor="middle">D</text>
<text x="126" y="132" class="lbl s1">O</text>
<text x="120" y="170" class="lbl tA s2" text-anchor="middle">a</text>
<text x="170" y="122" class="lbl tA s2" text-anchor="middle">a</text>
<text x="106" y="102" class="num tB s3" text-anchor="middle">2r</text>
</svg>
:::

ধরি, বৃত্তের ব্যাসার্ধ $r$ মিটার ও বর্গের বাহু $a$ মিটার।

$$\begin{aligned}
2\pi r &= 440 \\
2r &= \frac{440}{3.1416} \approx 140.056
\end{aligned}$$
বৃত্তস্থ $\angle BCD=90^\circ$ (বর্গের কোণ), তাই কর্ণ $BD$ বৃত্তের ব্যাস, অর্থাৎ $BD=2r$। সমকোণী $\triangle BCD$-এ পিথাগোরাসের উপপাদ্য থেকে

$$\begin{aligned}
a^2+a^2 &= (2r)^2 \\
\sqrt2\,a &= 2r \\
a &= \frac{140.056}{\sqrt2} \approx 99.03
\end{aligned}$$
**উত্তর:** $99.03$ মিটার (প্রায়)
:::
:::

### ২. বৃত্তচাপের দৈর্ঘ্য

::: concept পিৎজার ধারের টুকরো
একটি গোল পিৎজা সমান $4$ ভাগ করলে প্রতি টুকরোর কোণ $360^\circ\div4=90^\circ$, আর প্রতি টুকরো পায় পুরো ধারের $\dfrac14$ অংশ। $6$ ভাগ করলে কোণ $60^\circ$, ধারও পুরোটার $\dfrac16$। অর্থাৎ **কেন্দ্রে কোণ $360^\circ$-এর যত ভাগ, চাপও পরিধির ঠিক তত ভাগ।**
:::

::: fig চিত্র: কোণ যত ভাগ, বৃত্তের তত ভাগ অংশ
<svg viewBox="0 0 520 170" width="500" class="anim">
<circle cx="65" cy="65" r="48" class="thin"/>
<path d="M65 65 L113 65 A48 48 0 0 0 89.0 23.4 Z" class="fillA s1"/>
<text x="85.8" y="57.0" class="num small s1" text-anchor="middle">60°</text>
<circle cx="65" cy="65" r="2.5" class="dot"/>
<text x="65" y="138" class="num s2" text-anchor="middle">60/360 = 1/6</text>
<text x="65" y="160" class="bn small s2" text-anchor="middle">বৃত্তের 1/6 অংশ</text>
<circle cx="195" cy="65" r="48" class="thin"/>
<path d="M195 65 L243 65 A48 48 0 0 0 195.0 17.0 Z" class="fillB s3"/>
<text x="212.0" y="52.0" class="num small s3" text-anchor="middle">90°</text>
<circle cx="195" cy="65" r="2.5" class="dot"/>
<text x="195" y="138" class="num s4" text-anchor="middle">90/360 = 1/4</text>
<text x="195" y="160" class="bn small s4" text-anchor="middle">বৃত্তের 1/4 অংশ</text>
<circle cx="325" cy="65" r="48" class="thin"/>
<path d="M325 65 L373 65 A48 48 0 0 0 301.0 23.4 Z" class="fillC s5"/>
<text x="337.0" y="48.2" class="num small s5" text-anchor="middle">120°</text>
<circle cx="325" cy="65" r="2.5" class="dot"/>
<text x="325" y="138" class="num s6" text-anchor="middle">120/360 = 1/3</text>
<text x="325" y="160" class="bn small s6" text-anchor="middle">বৃত্তের 1/3 অংশ</text>
<circle cx="455" cy="65" r="48" class="thin"/>
<path d="M455 65 L503 65 A48 48 0 0 0 407.0 65.0 Z" class="fillD s7"/>
<text x="455.0" y="47.0" class="num small s7" text-anchor="middle">180°</text>
<circle cx="455" cy="65" r="2.5" class="dot"/>
<text x="455" y="138" class="num s8" text-anchor="middle">180/360 = 1/2</text>
<text x="455" y="160" class="bn small s8" text-anchor="middle">বৃত্তের 1/2 অংশ</text>
</svg>
:::

মনে করো, $O$ কেন্দ্র ও $r$ ব্যাসার্ধের বৃত্তে $AB$ চাপের দৈর্ঘ্য $s$, এবং চাপটি কেন্দ্রে $\theta^\circ$ কোণ উৎপন্ন করে।

::: fig চিত্র: $AB$ চাপ কেন্দ্রে $\theta^\circ$ কোণ উৎপন্ন করে
<svg viewBox="0 0 260 235" width="250" class="anim">
<circle cx="130" cy="120" r="85" pathLength="1" class="draw s1"/>
<line x1="130" y1="120" x2="215" y2="120" pathLength="1" class="draw s2"/>
<line x1="130" y1="120" x2="184.6" y2="54.9" pathLength="1" class="draw s3"/>
<path d="M158 120 A28 28 0 0 0 148 98.6" pathLength="1" class="arc draw s4"/>
<path d="M215 120 A85 85 0 0 0 184.6 54.9" pathLength="1" class="hl thick draw s5"/>
<circle cx="130" cy="120" r="2.5" class="dot s1"/>
<text x="122" y="136" class="lbl s1" text-anchor="middle">O</text>
<text x="228" y="125" class="lbl s2" text-anchor="middle">A</text>
<text x="193" y="47" class="lbl s3" text-anchor="middle">B</text>
<text x="180" y="136" class="lbl s2" text-anchor="middle">r</text>
<text x="166" y="106" class="lbl tB s4" text-anchor="middle">θ</text>
<text x="222" y="82" class="lbl tB s5" text-anchor="middle">s</text>
</svg>
:::

কেন্দ্রস্থ কোণ তার চাপের সমানুপাতিক। পুরো বৃত্তের জন্য কোণ $360^\circ$ ও চাপ $2\pi r$, তাই

$$\begin{aligned}
\frac{\theta}{360} &= \frac{s}{2\pi r} \\
s &= \frac{\theta}{360}\times 2\pi r = \frac{\pi r\theta}{180}
\end{aligned}$$

::: formula বৃত্তচাপের (বৃত্তাংশের) দৈর্ঘ্য
ব্যাসার্ধ $r$ এবং কেন্দ্রস্থ কোণের ডিগ্রি পরিমাপ $\theta$ হলে
$$s=\frac{\pi r\theta}{180} \qquad\text{এবং উল্টো দিকে}\qquad \theta=\frac{180\,s}{\pi r}$$
:::

::: warn
সূত্রে **ব্যাসার্ধ** বসে, ব্যাস নয়। প্রশ্নে ব্যাস দেওয়া থাকলে আগে $2$ দিয়ে ভাগ করে নাও। আর $180$ দিয়ে ভাগ হয় চাপের **দৈর্ঘ্যে**, $360$ দিয়ে ভাগ হয় বৃত্তকলার **ক্ষেত্রফলে**; দুটি গুলিয়ে ফেলো না।
:::

::: example উদাহরণ ২২ — চাপ থেকে কেন্দ্রস্থ কোণ
একটি বৃত্তের ব্যাসার্ধ $12$ সেমি এবং একটি চাপের দৈর্ঘ্য $14$ সেমি। চাপটি কেন্দ্রে যে কোণ উৎপন্ন করে তা নির্ণয় করো।

::: sol
এখানে $r=12$ সেমি, $s=14$ সেমি, কোণ $\theta^\circ$।

$$\begin{aligned}
s &= \frac{\pi r\theta}{180} \\
\pi r\theta &= 180\,s \\
\theta &= \frac{180\,s}{\pi r} = \frac{180\times 14}{3.1416\times 12} \\
&= \frac{2520}{37.6992} \approx 66.84
\end{aligned}$$
**উত্তর:** $66.84^\circ$ (প্রায়)
:::
:::
