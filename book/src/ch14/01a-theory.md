::: goals
- জ্যামিতিক অনুপাত কী, তা ব্যাখ্যা করতে পারবে।
- একটি রেখাংশকে নির্দিষ্ট অনুপাতে অন্তর্বিভক্ত করার অর্থ ও পদ্ধতি বলতে পারবে।
- অনুপাত সম্পর্কিত উপপাদ্যগুলো যাচাই ও প্রমাণ করতে পারবে।
- সদৃশতার অনুপাত সংক্রান্ত উপপাদ্যগুলো যাচাই ও প্রমাণ করতে পারবে।
- প্রতিসমতার ধারণা ব্যাখ্যা করতে পারবে।
- কাগজ ভাঁজ করা বা ঘোরানোর মতো হাতে-কলমে কাজ করে রেখা ও ঘূর্ণন প্রতিসমতা যাচাই করতে পারবে।
:::

## ১৪.১ অনুপাত ও সমানুপাতের ধর্ম এবং জ্যামিতিক সমানুপাত (উপপাদ্য ২৮, ২৯)

মোবাইলে একটি ছবি বড় করলে ছবির মানুষটি মোটা বা চিকন হয়ে যায় না, কারণ দৈর্ঘ্য ও প্রস্থ একই অনুপাতে বাড়ে। আবার একটি প্রজাপতির দুই ডানা ভাঁজ করলে মিলে যায়। প্রথমটির নাম **সদৃশতা**, দ্বিতীয়টির নাম **প্রতিসমতা**। অধ্যায়টি শুরু হবে অনুপাত দিয়ে, কারণ সদৃশতার সব প্রমাণ দাঁড়িয়ে আছে অনুপাতের ওপর।

::: tree এক নজরে পুরো অধ্যায়
- **অধ্যায় ১৪**
  - **অনুপাত**
    - **সমানুপাতের ৭টি ধর্ম**
    - **সমান্তরাল রেখা ও বাহুর অনুপাত** — উপপাদ্য ২৮, ২৯
    - **কোণের সমদ্বিখণ্ডক** — উপপাদ্য ৩০, ৩১
  - **সদৃশতা**
    - **সদৃশ ত্রিভুজের শর্ত** — উপপাদ্য ৩২–৩৪
    - **ক্ষেত্রফলের অনুপাত** — উপপাদ্য ৩৫
    - **রেখাংশের বিভক্তিকরণ** — সম্পাদ্য ১২
  - **প্রতিসমতা**
    - **রেখা প্রতিসমতা** — ভাঁজ করলে মেলে
    - **ঘূর্ণন প্রতিসমতা** — ঘোরালে মেলে
:::

### অনুপাত: আগে একক মেলাও

::: concept অনুপাত মানে «কত গুণ»-এর তুলনা
একটি কাঠির দৈর্ঘ্য $75$ সেমি, আরেকটির $2$ মিটার। শুধু সংখ্যা দেখে $75:2$ লিখলে মনে হবে প্রথমটিই অনেক বড়, যা ভুল। দুটিকেই সেন্টিমিটারে মাপলে পাই $75:200=3:8$। অর্থাৎ $25$ সেমির টুকরো দিয়ে মাপলে প্রথমটিতে $3$ টুকরো, দ্বিতীয়টিতে $8$ টুকরো।
:::

::: fig চিত্র: $75$ সেমি ও $2$ মিটার, একই মাপের টুকরোয় $3:8$
<svg viewBox="0 0 510 134" width="460" class="anim">
<rect x="90" y="24" width="50" height="26" class="fillB sB s1"/>
<rect x="140" y="24" width="50" height="26" class="fillB sB s2"/>
<rect x="190" y="24" width="50" height="26" class="fillB sB s3"/>
<rect x="90" y="74" width="50" height="26" class="fillA sA s4"/>
<rect x="140" y="74" width="50" height="26" class="fillA sA s5"/>
<rect x="190" y="74" width="50" height="26" class="fillA sA s6"/>
<rect x="240" y="74" width="50" height="26" class="fillA sA s7"/>
<rect x="290" y="74" width="50" height="26" class="fillA sA s8"/>
<rect x="340" y="74" width="50" height="26" class="fillA sA s9"/>
<rect x="390" y="74" width="50" height="26" class="fillA sA s10"/>
<rect x="440" y="74" width="50" height="26" class="fillA sA s11"/>
<text x="80" y="42" class="bn" text-anchor="end">75 সেমি</text>
<text x="80" y="92" class="bn" text-anchor="end">200 সেমি</text>
<text x="250" y="42" class="bn tB s3" text-anchor="start">3 টুকরো</text>
<text x="290" y="122" class="bn tA s11" text-anchor="middle">8 টুকরো (প্রতিটি 25 সেমি)</text>
</svg>
:::

::: formula অনুপাত ও সমানুপাত
- **অনুপাত (Ratio):** একই জাতীয় দুটি রাশিকে **একই এককে** মেপে তুলনা করা হয় ভাগের মাধ্যমে: $a:b=\dfrac ab$ $(b\neq0)$। অনুপাতের নিজের কোনো একক নেই।
- **সমানুপাত (Proportion):** দুটি অনুপাত সমান হলে, যেমন $a:b=x:y$, রাশি চারটি সমানুপাতিক।
:::

### অনুপাত ও সমানুপাতের ধর্ম

জ্যামিতির রাশিগুলো দৈর্ঘ্য বা ক্ষেত্রফল, তাই নিচে $a,b,c,d,x,y$ সবই **ধনাত্মক**। প্রতিটি ধর্ম মাত্র এক লাইনের যুক্তিতে পাওয়া যায়।

::: formula সমানুপাতের সাতটি ধর্ম
| ধর্ম | শর্ত | সিদ্ধান্ত |
|:---|:---|:---|
| $(i)$ সমান অনুপাতের তুলনা | $a:b=x:y$ এবং $c:d=x:y$ | $a:b=c:d$ |
| $(ii)$ উল্টালেও একই | $a:b=b:a$ | $a=b$ |
| $(iii)$ ব্যস্তকরণ | $a:b=x:y$ | $b:a=y:x$ |
| $(iv)$ একান্তরকরণ | $a:b=x:y$ | $a:x=b:y$ |
| $(v)$ আড়গুণন | $a:b=c:d$ | $ad=bc$ |
| $(vi)$ যোজন | $a:b=x:y$ | $a+b:b=x+y:y$ |
| $(vi)$ বিয়োজন | $a:b=x:y$ | $a-b:b=x-y:y$ |
| $(vii)$ যোজন ও বিয়োজন | $\dfrac ab=\dfrac cd$ $(a\neq b)$ | $\dfrac{a+b}{a-b}=\dfrac{c+d}{c-d}$ |
:::

এবার প্রতিটি ধর্ম সংখ্যা দিয়ে মিলিয়ে দেখো। $6:4$ আর $9:6$ দুটিই $3:2$ এর সমান, তাই $6:4=9:6$।

| ধর্ম | কেন সত্য | সংখ্যায় মিলিয়ে দেখা |
|:---|:---|:---|
| $(i)$ | দুটি অনুপাতই $\dfrac xy$ এর সমান, তাই পরস্পর সমান | $6:4=3:2$ ও $9:6=3:2$, তাই $6:4=9:6$ |
| $(ii)$ | $\dfrac ab=\dfrac ba\Rightarrow a^2=b^2\Rightarrow a=b$ (ধনাত্মক) | $5:b=b:5$ হলে $b^2=25$, $b=5$ |
| $(iii)$ | সমান দুটি ভগ্নাংশের বিপরীতও সমান | $4:6=6:9$ (দুটিই $2:3$) |
| $(iv)$ | $\dfrac ab=\dfrac xy$ এর দুই পক্ষকে $\dfrac bx$ দিয়ে গুণ | $6:9=4:6$ (দুটিই $2:3$) |
| $(v)$ | $\dfrac ab=\dfrac cd$ এর দুই পক্ষকে $bd$ দিয়ে গুণ | $6\times6=4\times9=36$ |
| $(vi)$ যোজন | দুই পক্ষে $1$ যোগ: $\dfrac ab+1=\dfrac xy+1$ | $10:4=15:6$ (দুটিই $5:2$) |
| $(vi)$ বিয়োজন | দুই পক্ষ থেকে $1$ বিয়োগ: $\dfrac ab-1=\dfrac xy-1$ | $2:4=3:6$ (দুটিই $1:2$) |
| $(vii)$ | যোজনের ফলকে বিয়োজনের ফল দিয়ে ভাগ | $\dfrac{10}{2}=\dfrac{15}{3}=5$ |

::: tip কোন ধর্ম কখন কাজে লাগে
- অজানা দৈর্ঘ্য বের করতে: **আড়গুণন**।
- বাহুর «অংশ : অংশ» থেকে «পুরো : অংশ» পেতে: **যোজন**। এই অধ্যায়ের জ্যামিতিতে এটিই সবচেয়ে বেশি লাগবে।
- $\dfrac{x+k}{x-k}$ ধরনের সমীকরণ দেখলে: **যোজন ও বিয়োজন**।
:::

::: warn
$a:b=3:2$ হলেই $a=3$, $b=2$ হবে, এমন **নয়**। এর মানে হলো $a=3k$, $b=2k$, যেখানে $k$ যেকোনো ধনাত্মক সংখ্যা। যেমন $a=6,\ b=4$ বা $a=15,\ b=10$।
:::

::: example উদাহরণ: ধর্ম ব্যবহার করে মান নির্ণয়
(ক) $a:b=5:3$ হলে $\dfrac{a+b}{a-b}$ এর মান কত?

(খ) $\dfrac{x+3}{x-3}=\dfrac73$ হলে $x$ এর মান কত?

::: sol
**(ক)** $\dfrac ab=\dfrac53$; যোজন ও বিয়োজন করে,
$$\frac{a+b}{a-b}=\frac{5+3}{5-3}=\frac82=4$$

**(খ)** আবার যোজন ও বিয়োজন করি:
$$\begin{aligned}
\frac{(x+3)+(x-3)}{(x+3)-(x-3)} &= \frac{7+3}{7-3} \\[5pt]
\frac{2x}{6} &= \frac{10}{4} \\[5pt]
\frac x3 &= \frac52 \\[5pt]
2x &= 15 \qquad \text{[আড়গুণন]} \\
x &= 7.5
\end{aligned}$$
যাচাই: $\dfrac{7.5+3}{7.5-3}=\dfrac{10.5}{4.5}=\dfrac73$

**উত্তর:** (ক) $4$; (খ) $7.5$
:::
:::

### জ্যামিতিক সমানুপাত (Geometric proportions)

ত্রিভুজের ক্ষেত্রফল $=\dfrac12\times$ ভূমি $\times$ উচ্চতা। এখানে দুটি জিনিস বদলাতে পারে: ভূমি ও উচ্চতা। একটিকে স্থির রাখলে ক্ষেত্রফল অন্যটির সাথে সমান তালে বাড়ে-কমে। এ থেকেই নিচের দুটি তথ্য।

::: concept পাউরুটির টুকরোর মতো ভাবো
একই উচ্চতার দুটি ত্রিভুজের একটির ভূমি অন্যটির দ্বিগুণ হলে তার ক্ষেত্রফলও দ্বিগুণ। ভূমি তিন গুণ হলে ক্ষেত্রফল তিন গুণ। ত্রিভুজ হেলানো না সোজা, তাতে কিছু যায় আসে না।
:::

::: formula তথ্য ১: উচ্চতা সমান হলে ক্ষেত্রফল ভূমির সমানুপাতিক
$\triangle ABC$ ও $\triangle DEF$ এর উচ্চতা সমান হলে,
$$\triangle ABC \text{ এর ক্ষেত্রফল} : \triangle DEF \text{ এর ক্ষেত্রফল} = BC:EF$$
:::

::: fig চিত্র: উচ্চতা $h$ সমান, ভূমি $a$ ও $d$
<svg viewBox="0 0 420 180" width="400" class="anim">
<polygon points="110,40 30,150 210,150" class="fillA s1"/>
<polygon points="290,40 270,150 390,150" class="fillB s1"/>
<line x1="15" y1="40" x2="410" y2="40" class="dash aux s2"/>
<line x1="110" y1="40" x2="110" y2="150" pathLength="1" class="draw aux s3"/>
<line x1="290" y1="40" x2="290" y2="150" pathLength="1" class="draw aux s3"/>
<path d="M110 141 h9 v9" class="thin s3"/>
<path d="M290 141 h9 v9" class="thin s3"/>
<text x="110" y="30" class="lbl s1" text-anchor="middle">A</text>
<text x="20" y="164" class="lbl s1" text-anchor="middle">B</text>
<text x="222" y="164" class="lbl s1" text-anchor="middle">C</text>
<text x="290" y="30" class="lbl s1" text-anchor="middle">D</text>
<text x="260" y="164" class="lbl s1" text-anchor="middle">E</text>
<text x="402" y="164" class="lbl s1" text-anchor="middle">F</text>
<text x="118" y="112" class="lbl s3" text-anchor="start">h</text>
<text x="298" y="112" class="lbl s3" text-anchor="start">h</text>
<text x="120" y="170" class="lbl tA s4" text-anchor="middle">a</text>
<text x="330" y="170" class="lbl tB s4" text-anchor="middle">d</text>
</svg>
:::

**কেন সত্য:** ধরি, ভূমি $BC=a$, $EF=d$ এবং দুটিরই উচ্চতা $h$। তাহলে

$$\frac{\triangle ABC \text{ এর ক্ষেত্রফল}}{\triangle DEF \text{ এর ক্ষেত্রফল}}=\frac{\frac12\times a\times h}{\frac12\times d\times h}=\frac ad=\frac{BC}{EF}$$

::: formula তথ্য ২: ভূমি সমান হলে ক্ষেত্রফল উচ্চতার সমানুপাতিক
$\triangle ABC$ ও $\triangle DEF$ এর ভূমি সমান এবং উচ্চতা যথাক্রমে $AP$ ও $DQ$ হলে,
$$\triangle ABC \text{ এর ক্ষেত্রফল} : \triangle DEF \text{ এর ক্ষেত্রফল} = AP:DQ$$
:::

::: fig চিত্র: ভূমি $b$ সমান, উচ্চতা $AP=h$ ও $DQ=k$
<svg viewBox="0 0 425 178" width="400" class="anim">
<polygon points="95,30 30,150 180,150" class="fillA s1"/>
<polygon points="275,70 245,150 395,150" class="fillB s1"/>
<line x1="95" y1="30" x2="95" y2="150" pathLength="1" class="draw aux s2"/>
<line x1="275" y1="70" x2="275" y2="150" pathLength="1" class="draw aux s2"/>
<path d="M95 141 h9 v9" class="thin s2"/>
<path d="M275 141 h9 v9" class="thin s2"/>
<text x="95" y="20" class="lbl s1" text-anchor="middle">A</text>
<text x="20" y="164" class="lbl s1" text-anchor="middle">B</text>
<text x="192" y="164" class="lbl s1" text-anchor="middle">C</text>
<text x="275" y="60" class="lbl s1" text-anchor="middle">D</text>
<text x="235" y="164" class="lbl s1" text-anchor="middle">E</text>
<text x="407" y="164" class="lbl s1" text-anchor="middle">F</text>
<text x="95" y="166" class="lbl s2" text-anchor="middle">P</text>
<text x="275" y="166" class="lbl s2" text-anchor="middle">Q</text>
<text x="103" y="110" class="lbl s2" text-anchor="start">h</text>
<text x="283" y="122" class="lbl s2" text-anchor="start">k</text>
<text x="140" y="168" class="lbl tA s3" text-anchor="middle">b</text>
<text x="337" y="168" class="lbl tB s3" text-anchor="middle">b</text>
</svg>
:::

**কেন সত্য:** ধরি, উচ্চতা $AP=h$, $DQ=k$ এবং দুটিরই ভূমি $BC=EF=b$। তাহলে

$$\frac{\triangle ABC \text{ এর ক্ষেত্রফল}}{\triangle DEF \text{ এর ক্ষেত্রফল}}=\frac{\frac12\times b\times h}{\frac12\times b\times k}=\frac hk=\frac{AP}{DQ}$$

::: tip একই শীর্ষ মানেই একই উচ্চতা
দুটি ত্রিভুজের শীর্ষ একই বিন্দু এবং ভূমি দুটি একই সরলরেখায় থাকলে তাদের উচ্চতা **একই**, কারণ শীর্ষ থেকে ওই রেখায় লম্ব একটিই। তখন সরাসরি তথ্য ১ বসাও। উপপাদ্য ২৮-এর প্রমাণের চাবিকাঠি এটিই।
:::

::: example উদাহরণ: ভূমিকে ভাগ করে ক্ষেত্রফল ভাগ
$\triangle ABC$ এর $BC$ বাহুর ওপর $D$ এমন একটি বিন্দু যেন $BD=4$ সেমি ও $DC=6$ সেমি। $\triangle ABC$ এর ক্ষেত্রফল $35$ বর্গ সেমি হলে $\triangle ABD$ ও $\triangle ADC$ এর ক্ষেত্রফল কত?

::: sol
::: fig চিত্র: $\triangle ABD$ ও $\triangle ADC$ এর উচ্চতা $h$ একই
<svg viewBox="0 0 310 180" width="290" class="anim">
<polygon points="170,30 30,150 130,150" class="fillA s1"/>
<polygon points="170,30 130,150 280,150" class="fillB s2"/>
<line x1="170" y1="30" x2="170" y2="150" class="dash aux s3"/>
<path d="M170 141 h9 v9" class="thin s3"/>
<text x="170" y="20" class="lbl" text-anchor="middle">A</text>
<text x="20" y="164" class="lbl" text-anchor="middle">B</text>
<text x="130" y="168" class="lbl" text-anchor="middle">D</text>
<text x="292" y="164" class="lbl" text-anchor="middle">C</text>
<text x="80" y="168" class="num s1" text-anchor="middle">4</text>
<text x="205" y="168" class="num s2" text-anchor="middle">6</text>
<text x="178" y="125" class="lbl s3" text-anchor="start">h</text>
</svg>
:::

$\triangle ABD$ ও $\triangle ADC$ এর শীর্ষ একই বিন্দু $A$ এবং ভূমি একই রেখা $BC$ তে। তাই উচ্চতা একই।

$\therefore \triangle ABD:\triangle ADC=BD:DC=4:6=2:3$

অনুপাতের রাশি দুটির যোগফল $2+3=5$। অতএব,

$\triangle ABD=35\times\dfrac25=14$ বর্গ সেমি এবং $\triangle ADC=35\times\dfrac35=21$ বর্গ সেমি।

**উত্তর:** $14$ বর্গ সেমি ও $21$ বর্গ সেমি
:::
:::

::: example উদাহরণ: সমান ভূমি, ভিন্ন উচ্চতা
সমান ভূমির দুটি ত্রিভুজের উচ্চতা $9$ সেমি ও $6$ সেমি। প্রথমটির ক্ষেত্রফল $36$ বর্গ সেমি হলে দ্বিতীয়টির ক্ষেত্রফল কত?

::: sol
ধরি, দ্বিতীয়টির ক্ষেত্রফল $S$ বর্গ সেমি। ভূমি সমান, তাই ক্ষেত্রফলের অনুপাত উচ্চতার অনুপাতের সমান:
$$\begin{aligned}
\frac{36}{S} &= \frac96 \\[5pt]
9S &= 36\times6 \qquad \text{[আড়গুণন]} \\
S &= 24
\end{aligned}$$
**উত্তর:** $24$ বর্গ সেমি
:::
:::
