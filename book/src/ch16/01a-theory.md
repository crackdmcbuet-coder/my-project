::: goals
- ত্রিভুজ ও চতুর্ভুজের সূত্র ব্যবহার করে বহুভুজক্ষেত্রের ক্ষেত্রফল বের করতে ও এ-সংক্রান্ত সমস্যা সমাধান করতে পারবে।
- বৃত্তের পরিধি এবং বৃত্তচাপের দৈর্ঘ্য নির্ণয় করতে পারবে।
- বৃত্তের ক্ষেত্রফল নির্ণয় করতে পারবে।
- বৃত্তক্ষেত্রের অংশবিশেষের (যেমন বৃত্তকলার) ক্ষেত্রফল বের করে বাস্তব সমস্যা সমাধান করতে পারবে।
- আয়তাকার ঘনবস্তু, ঘনক ও বেলনের পরিমাপ-সংক্রান্ত সমস্যা সমাধান করতে পারবে।
- সুষম ও যৌগিক ঘনবস্তুর পৃষ্ঠতলের ক্ষেত্রফল নির্ণয় করতে পারবে।
:::

## ১৬.১ ত্রিভুজক্ষেত্রের ক্ষেত্রফল

ঘরের মেঝেতে কত টাইলস লাগবে, জমির দাম কত হবে, ট্যাংকে কত পানি ধরবে — সব প্রশ্নের উত্তর দিতে কিছু না কিছু *মাপতে* হয়। রেখার দৈর্ঘ্য, তলের ক্ষেত্রফল ও ঘনবস্তুর আয়তন মাপার গণিতই **পরিমিতি** (Mensuration)। এ অধ্যায়ের শুরু ত্রিভুজ দিয়ে, কারণ বহুভুজকে সব সময় কয়েকটি ত্রিভুজে ভাগ করা যায়।

::: fig এক ছবিতে পুরো অধ্যায়: ত্রিভুজ থেকে ঘনবস্তু
<svg viewBox="0 0 560 136" width="540" class="anim">
<polygon points="56,20 24,76 88,76" class="fillA sA s1"/>
<text x="56" y="102" class="bn b tA s1" text-anchor="middle">ত্রিভুজ</text>
<text x="56" y="122" class="bn small s1" text-anchor="middle">১৬.১</text>
<line x1="98" y1="50" x2="126" y2="50" class="arrow s2"/>
<polygon points="148,28 204,28 190,76 134,76" class="fillB sB s2"/>
<line x1="148" y1="28" x2="190" y2="76" class="dash thin s2"/>
<text x="168" y="102" class="bn b tB s2" text-anchor="middle">চতুর্ভুজ</text>
<text x="168" y="122" class="bn small s2" text-anchor="middle">১৬.২</text>
<line x1="211" y1="50" x2="239" y2="50" class="arrow s3"/>
<polygon points="310,50 295,24 265,24 250,50 265,76 295,76" class="fillC sC s3"/>
<path d="M310 50 L250 50 M295 24 L265 76 M265 24 L295 76" class="dash thin s3"/>
<text x="280" y="102" class="bn b tC s3" text-anchor="middle">সুষম বহুভুজ</text>
<text x="280" y="122" class="bn small s3" text-anchor="middle">১৬.৩</text>
<line x1="320" y1="50" x2="350" y2="50" class="arrow s4"/>
<circle cx="392" cy="50" r="29" class="fillD sD s4"/>
<line x1="392" y1="50" x2="421" y2="50" class="thin s4"/>
<circle cx="392" cy="50" r="2.5" class="dot s4"/>
<text x="406" y="44" class="lbl small s4" text-anchor="middle">r</text>
<text x="392" y="102" class="bn b tD s4" text-anchor="middle">বৃত্ত</text>
<text x="392" y="122" class="bn small s4" text-anchor="middle">১৬.৪</text>
<line x1="428" y1="50" x2="456" y2="50" class="arrow s5"/>
<path d="M466 44 h28 v32 h-28 z M466 44 l10 -12 h28 l-10 12 M504 32 v32 l-10 12" class="sA s5"/>
<path d="M516 34 v38 a13 4 0 0 0 26 0 v-38" class="sB s5"/>
<ellipse cx="529" cy="34" rx="13" ry="4" class="fillB sB s5"/>
<text x="504" y="102" class="bn b s5" text-anchor="middle">ঘনবস্তু</text>
<text x="504" y="122" class="bn small s5" text-anchor="middle">১৬.৫</text>
</svg>
:::

::: steps একটি ধারণা থেকে পরেরটি
1. **ত্রিভুজ:** মূল সূত্র $\dfrac12\times$ ভূমি $\times$ উচ্চতা; বাকি সূত্রগুলো এখান থেকেই আসে।
2. **চতুর্ভুজ:** কর্ণ টানলেই দুটি ত্রিভুজ — আয়ত, বর্গ, সামান্তরিক, রম্বস, ট্রাপিজিয়াম।
3. **সুষম বহুভুজ:** কেন্দ্র থেকে শীর্ষে রেখা টানলে সমান সমান ত্রিভুজ।
4. **বৃত্ত:** পরিধি, চাপের দৈর্ঘ্য, বৃত্তক্ষেত্র ও বৃত্তকলা।
5. **ঘনবস্তু:** আয়তাকার ঘনবস্তু, ঘনক ও বেলনের পৃষ্ঠতল ও আয়তন।
:::

### পরিমাপ ও একক

::: concept মাপা মানে তুলনা করা
একটি বেঞ্চের পাশে $1$ মিটার লম্বা একটি কাঠি পরপর বসিয়ে দেখলে ঠিক $5$ বার বসল। তাই আমরা বলি, বেঞ্চটি $5$ মিটার লম্বা। এখানে কাঠির দৈর্ঘ্য হলো **একক** (unit), আর $5$ হলো এককের তুলনায় বেঞ্চের **পরিমাপ**। দৈর্ঘ্য মাপতে একক একটি দৈর্ঘ্য, ক্ষেত্রফল মাপতে একটি ক্ষেত্র, আর আয়তন মাপতে একটি ঘনবস্তু — একক সব সময় *একই জাতীয়* রাশি।
:::

::: formula পরিমাপ
$$\text{পরিমাপ}=\frac{\text{পরিমাপকৃত রাশি}}{\text{একক রাশি}}$$

পরিমাপ একটি **সংখ্যা**; পরিমাপকৃত রাশিটি একক রাশির কত গুণ, সংখ্যাটি তা-ই জানায়।
:::

::: fig চিত্র: $3$ সেমি $\times\ 2$ সেমি আয়তে $1$ বর্গ সেমি একক বসে $6$ বার, তাই ক্ষেত্রফল $6$ বর্গ সেমি
<svg viewBox="0 0 320 170" width="280" class="anim">
<rect x="80" y="20" width="180" height="120"/>
<rect x="80" y="80" width="60" height="60" class="fillB s1"/>
<rect x="140" y="80" width="60" height="60" class="fillA s2"/>
<rect x="200" y="80" width="60" height="60" class="fillA s3"/>
<rect x="80" y="20" width="60" height="60" class="fillA s4"/>
<rect x="140" y="20" width="60" height="60" class="fillA s5"/>
<rect x="200" y="20" width="60" height="60" class="fillA s6"/>
<text x="110" y="115" class="num s1" text-anchor="middle">1</text>
<text x="170" y="115" class="num s2" text-anchor="middle">2</text>
<text x="230" y="115" class="num s3" text-anchor="middle">3</text>
<text x="110" y="55" class="num s4" text-anchor="middle">4</text>
<text x="170" y="55" class="num s5" text-anchor="middle">5</text>
<text x="230" y="55" class="num s6" text-anchor="middle">6</text>
<text x="170" y="160" class="num" text-anchor="middle">3 সেমি</text>
<text x="70" y="85" class="num" text-anchor="end">2 সেমি</text>
</svg>
:::

::: warn একক মিলিয়ে নাও
- সূত্রে বসানোর আগে সব দৈর্ঘ্য একই এককে আনো।
- $1$ মিটার $=100$ সেমি, কিন্তু $1$ বর্গমিটার $=100\times100=10000$ বর্গ সেমি; $100$ বর্গ সেমি নয়।
- উত্তরে একক লেখো: দৈর্ঘ্যে মিটার, ক্ষেত্রফলে **বর্গ**মিটার।
:::

### মূল সূত্র: ভূমি ও উচ্চতা জানা থাকলে

::: concept ত্রিভুজ হলো আয়তের অর্ধেক
ত্রিভুজের সবচেয়ে বড় বাহুকে ভূমি নাও, তাহলে লম্বের পাদবিন্দু $D$ ভূমির ভেতরেই পড়ে। ভূমিকে এক বাহু ধরে ঠিক ত্রিভুজের সমান উঁচু একটি আয়ত আঁকো। উচ্চতা $AD$ আয়তটিকে দুই ভাগ করে, আর $AB$ ও $AC$ প্রতিটি ভাগকে সমান দুই টুকরো করে। প্রতি ভাগের অর্ধেক ত্রিভুজের ভেতরে, তাই পুরো ত্রিভুজ আয়তের অর্ধেক।
:::

::: fig চিত্র: $\triangle ABC$ আয়ত $BCFE$-এর অর্ধেক
<svg viewBox="0 0 320 240" width="290" class="anim">
<polygon points="40,195 280,195 120,45" class="fillA s1"/>
<rect x="40" y="45" width="240" height="150" class="dash s2"/>
<line x1="120" y1="45" x2="120" y2="195" class="aux s3"/>
<path d="M120 183 h12 v12" class="thin s3"/>
<text x="120" y="34" class="lbl s1" text-anchor="middle">A</text>
<text x="28" y="210" class="lbl s1" text-anchor="middle">B</text>
<text x="292" y="210" class="lbl s1" text-anchor="middle">C</text>
<text x="28" y="44" class="lbl s2" text-anchor="middle">E</text>
<text x="292" y="44" class="lbl s2" text-anchor="middle">F</text>
<text x="120" y="212" class="lbl s3" text-anchor="middle">D</text>
<text x="128" y="140" class="bn tA s3">উচ্চতা</text>
<text x="200" y="214" class="bn s1" text-anchor="middle">ভূমি</text>
</svg>
:::

::: formula ত্রিভুজক্ষেত্রের ক্ষেত্রফল
$$\text{ত্রিভুজক্ষেত্রের ক্ষেত্রফল}=\frac12\times\text{ভূমি}\times\text{উচ্চতা}$$

যেকোনো বাহুকে ভূমি ধরা যায়; উচ্চতা হলো বিপরীত শীর্ষ থেকে ঐ ভূমির (বা তার বর্ধিতাংশের) উপর **লম্ব** দূরত্ব।
:::

অনেক সময় উচ্চতা সরাসরি দেওয়া থাকে না। তখন যা দেওয়া আছে তা থেকে উচ্চতা বের করে এই সূত্রেই বসানো হয়। নিচের পাঁচটি ক্ষেত্রই সেই একই কাজের পাঁচ রূপ।

### ১. সমকোণী ত্রিভুজ

সমকোণী ত্রিভুজের সমকোণ-সংলগ্ন দুই বাহু পরস্পরের উপর লম্ব। তাই একটিকে ভূমি ধরলে অন্যটিই উচ্চতা; আলাদা করে লম্ব আঁকতে হয় না।

::: fig চিত্র: $\angle B=90^\circ$, $BC=a$, $AB=b$
<svg viewBox="0 0 290 200" width="260">
<polygon points="40,160 240,160 240,35" class="fillA"/>
<path d="M228 160 v-12 h12" class="thin"/>
<text x="28" y="174" class="lbl" text-anchor="middle">C</text>
<text x="252" y="174" class="lbl" text-anchor="middle">B</text>
<text x="246" y="28" class="lbl" text-anchor="middle">A</text>
<text x="140" y="180" class="lbl" text-anchor="middle">a</text>
<text x="256" y="102" class="lbl" text-anchor="middle">b</text>
</svg>
:::

::: formula সমকোণী ত্রিভুজ
সমকোণ-সংলগ্ন বাহুদ্বয় $a$ ও $b$ হলে, $\text{ক্ষেত্রফল}=\dfrac12\,ab$
:::

::: example উদাহরণ ১
একটি সমকোণী ত্রিভুজের সমকোণ-সংলগ্ন দুই বাহু $6$ সেমি ও $8$ সেমি। এর ক্ষেত্রফল নির্ণয় করো।

::: sol
এখানে $a=6$ সেমি, $b=8$ সেমি।

$$\text{ক্ষেত্রফল}=\frac12\,ab=\frac12\times6\times8=24$$

**উত্তর:** $24$ বর্গ সেমি
:::
:::

::: warn
অতিভুজ এই সূত্রে বসে না। উপরের ত্রিভুজের অতিভুজ $\sqrt{6^2+8^2}=10$ সেমি; $\dfrac12\times6\times10$ লিখলে ভুল হবে, কারণ $6$ ও $10$ বাহু দুটি পরস্পর লম্ব নয়।
:::

### ২. দুই বাহু ও তাদের অন্তর্ভুক্ত কোণ দেওয়া থাকলে

::: concept কোণ থেকে উচ্চতা
দুটি কাঠির এক প্রান্ত কবজা দিয়ে জোড়া। কাঠির দৈর্ঘ্য বদলায় না, কিন্তু মাঝের কোণ বদলালে ত্রিভুজের উচ্চতা বদলায়, ক্ষেত্রফলও বদলায়। কোণ থেকে উচ্চতা পাওয়ার কাজটি করে $\sin$।
:::

$\triangle ABC$-এ $BC=a$, $CA=b$, $AB=c$। $A$ থেকে $BC$-এর উপর $AD$ লম্ব আঁকি; ধরি $AD=h$।

::: fig চিত্র: $AD\perp BC$, $AD=h=b\sin C$
<svg viewBox="0 0 320 240" width="290" class="anim">
<polygon points="50,190 270,190 120,50" class="fillA s1"/>
<text x="120" y="40" class="lbl s1" text-anchor="middle">A</text>
<text x="38" y="204" class="lbl s1" text-anchor="middle">B</text>
<text x="283" y="204" class="lbl s1" text-anchor="middle">C</text>
<text x="72" y="118" class="lbl s1" text-anchor="middle">c</text>
<text x="208" y="112" class="lbl s1" text-anchor="middle">b</text>
<text x="160" y="228" class="lbl s1" text-anchor="middle">a</text>
<line x1="152" y1="223" x2="52" y2="223" class="thin arrow s1"/>
<line x1="168" y1="223" x2="268" y2="223" class="thin arrow s1"/>
<path d="M240 190 A30 30 0 0 1 248.1 169.5" class="arc s2"/>
<line x1="120" y1="50" x2="120" y2="190" pathLength="1" class="aux draw s3"/>
<path d="M120 178 h12 v12" class="thin s3"/>
<text x="120" y="208" class="lbl s3" text-anchor="middle">D</text>
<text x="132" y="132" class="lbl tA s3" text-anchor="middle">h</text>
</svg>
:::

সমকোণী $\triangle ACD$ থেকে, $\sin C=\dfrac{AD}{CA}=\dfrac hb$, অর্থাৎ $h=b\sin C$। এখন মূল সূত্রে বসাই:

$$\text{ক্ষেত্রফল}=\frac12\times BC\times AD=\frac12\times a\times b\sin C=\frac12\,ab\sin C$$

একইভাবে অন্য দুই শীর্ষ থেকে লম্ব আঁকলে বাকি দুটি রূপ পাওয়া যায়।

::: formula দুই বাহু ও অন্তর্ভুক্ত কোণ
$$\text{ক্ষেত্রফল}=\frac12\,ab\sin C=\frac12\,bc\sin A=\frac12\,ca\sin B$$

অর্থাৎ $\dfrac12\times$ দুই বাহুর গুণফল $\times$ তাদের **মাঝের** কোণের $\sin$।
:::

::: concept কোণটি স্থূলকোণ হলেও কি সূত্রটি খাটে?
হ্যাঁ। $\angle C$ স্থূলকোণ হলে লম্বটি পড়ে $BC$-এর বর্ধিতাংশে। তখন $\angle ACD=180^\circ-C$, আর $\sin(180^\circ-C)=\sin C$। তাই $h=b\sin(180^\circ-C)=b\sin C$ একই থাকে।
:::

::: fig চিত্র: $\angle C$ স্থূলকোণ হলে $D$ বিন্দু $BC$-এর বর্ধিতাংশে
<svg viewBox="0 0 320 210" width="280" class="anim">
<polygon points="40,170 150,170 270,40" class="fillA s1"/>
<text x="28" y="184" class="lbl s1" text-anchor="middle">B</text>
<text x="150" y="190" class="lbl s1" text-anchor="middle">C</text>
<text x="276" y="30" class="lbl s1" text-anchor="middle">A</text>
<text x="95" y="188" class="lbl s1" text-anchor="middle">a</text>
<text x="200" y="100" class="lbl s1" text-anchor="middle">b</text>
<path d="M128 170 A22 22 0 0 1 164.9 153.8" class="arc s1"/>
<line x1="150" y1="170" x2="270" y2="170" class="dash s2"/>
<line x1="270" y1="40" x2="270" y2="170" class="aux dash s2"/>
<path d="M258 170 v-12 h12" class="thin s2"/>
<text x="282" y="184" class="lbl s2" text-anchor="middle">D</text>
<text x="283" y="110" class="lbl tA s2" text-anchor="middle">h</text>
<path d="M184 170 A34 34 0 0 0 173.1 145" class="arc s3"/>
<text x="189" y="161" class="num small s3">180°−C</text>
</svg>
:::

::: example উদাহরণ ২
একটি ত্রিভুজের দুই বাহু $9$ সেমি ও $10$ সেমি এবং তাদের অন্তর্ভুক্ত কোণ $60^\circ$। ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: দুই বাহু ও মাঝের কোণ
<svg viewBox="0 0 300 215" width="240">
<polygon points="60,175 260,175 150,19.1" class="fillA"/>
<path d="M88 175 A28 28 0 0 0 74 150.8" class="arc"/>
<text x="94" y="160" class="num">60°</text>
<text x="94" y="92" class="num" text-anchor="end">9 সেমি</text>
<text x="160" y="197" class="num" text-anchor="middle">10 সেমি</text>
</svg>
:::

ধরি $a=9$ সেমি, $b=10$ সেমি এবং অন্তর্ভুক্ত কোণ $\theta=60^\circ$।

$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac12\,ab\sin\theta \\
&= \frac12\times9\times10\times\sin60^\circ \\
&= 45\times\frac{\sqrt3}{2} \\
&\approx 38.97
\end{aligned}$$

**উত্তর:** $38.97$ বর্গ সেমি (প্রায়)
:::
:::

::: tip মাঝের কোণ $90^\circ$ হলে
$\sin90^\circ=1$, তাই সূত্রটি হয়ে যায় $\dfrac12\,ab$ — সমকোণী ত্রিভুজের সূত্র। আবার $\sin\theta$-র সর্বোচ্চ মান $1$; তাই দুই বাহু স্থির থাকলে কোণ $90^\circ$ হলেই ক্ষেত্রফল সবচেয়ে বড়।
:::

