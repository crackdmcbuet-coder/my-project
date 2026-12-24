::: q ৭
একটি গাড়ির সামনের চাকার ব্যাস $28$ সেমি এবং পিছনের চাকার ব্যাস $35$ সেমি। $88$ মিটার পথ যেতে সামনের চাকা পিছনের চাকা অপেক্ষা কত পূর্ণসংখ্যক বার বেশি ঘুরবে?
:::
::: sol
::: fig চিত্র: ছোট চাকার পরিধি কম, তাই একই পথে সেটি বেশি বার ঘোরে
<svg viewBox="0 0 400 225" width="330">
<line x1="20" y1="170" x2="380" y2="170"/>
<circle cx="110" cy="114" r="56" class="fillA"/>
<g><line x1="110" y1="114" x2="158.5" y2="86.0" class="thin"/><line x1="110" y1="114" x2="110.0" y2="58.0" class="hl"/><line x1="110" y1="114" x2="61.5" y2="86.0" class="thin"/><line x1="110" y1="114" x2="61.5" y2="142.0" class="thin"/><line x1="110" y1="114" x2="110.0" y2="170.0" class="thin"/><line x1="110" y1="114" x2="158.5" y2="142.0" class="thin"/><animateTransform attributeName="transform" type="rotate" from="0 110 114" to="360 110 114" dur="4s" repeatCount="indefinite"/></g>
<text x="110" y="194" class="bn" text-anchor="middle">সামনের চাকা</text>
<text x="110" y="214" class="bn" text-anchor="middle">ব্যাস 28 সেমি</text>
<circle cx="280" cy="100" r="70" class="fillA"/>
<g><line x1="280" y1="100" x2="340.6" y2="65.0" class="thin"/><line x1="280" y1="100" x2="280.0" y2="30.0" class="hl"/><line x1="280" y1="100" x2="219.4" y2="65.0" class="thin"/><line x1="280" y1="100" x2="219.4" y2="135.0" class="thin"/><line x1="280" y1="100" x2="280.0" y2="170.0" class="thin"/><line x1="280" y1="100" x2="340.6" y2="135.0" class="thin"/><animateTransform attributeName="transform" type="rotate" from="0 280 100" to="360 280 100" dur="5s" repeatCount="indefinite"/></g>
<text x="280" y="194" class="bn" text-anchor="middle">পিছনের চাকা</text>
<text x="280" y="214" class="bn" text-anchor="middle">ব্যাস 35 সেমি</text>
</svg>
:::

সব মাপ একই এককে নিই: $88$ মিটার $=88\times100=8800$ সেমি।

ব্যাস $d$ হলে পরিধি $=\pi d$, আর চাকা একবার ঘুরলে পরিধির সমান পথ যায়।

**সামনের চাকা:** পরিধি $=28\pi$ সেমি।
$$\text{ঘূর্ণনসংখ্যা}=\frac{8800}{28\pi}=\frac{8800}{28\times3.1416}=\frac{8800}{87.9648}\approx100.04$$

**পিছনের চাকা:** পরিধি $=35\pi$ সেমি।
$$\text{ঘূর্ণনসংখ্যা}=\frac{8800}{35\pi}=\frac{8800}{35\times3.1416}=\frac{8800}{109.956}\approx80.03$$

সামনের চাকা বেশি ঘুরবে $100.04-80.03=20.01$ বার (প্রায়), যার পূর্ণসংখ্যক অংশ $20$।

**উত্তর:** $20$ বার
:::

::: q ৮
একটি বৃত্তের পরিধি $220$ মিটার। ঐ বৃত্তে অন্তর্লিখিত বর্গক্ষেত্রের বাহুর দৈর্ঘ্য নির্ণয় করো।
:::
::: sol
::: fig চিত্র: বৃত্তে অন্তর্লিখিত বর্গক্ষেত্র $ABCD$; কর্ণ $AC$ বৃত্তের ব্যাস
<svg viewBox="0 0 320 240" width="270" class="anim">
<circle cx="160" cy="120" r="90" pathLength="1" class="draw s1"/>
<rect x="96.4" y="56.4" width="127.3" height="127.3" class="fillA s2"/>
<line x1="96.4" y1="183.6" x2="223.6" y2="56.4" pathLength="1" class="hl draw s3"/>
<path d="M211.6 183.6 v-12 h12" class="thin s4"/>
<circle cx="160" cy="120" r="2.5" class="dot s1"/>
<text x="172" y="130" class="lbl s1" text-anchor="middle">O</text>
<text x="86.4" y="197.6" class="lbl s2" text-anchor="middle">A</text>
<text x="233.6" y="197.6" class="lbl s2" text-anchor="middle">B</text>
<text x="233.6" y="52.4" class="lbl s2" text-anchor="middle">C</text>
<text x="86.4" y="52.4" class="lbl s2" text-anchor="middle">D</text>
<text x="160" y="176.6" class="lbl s4" text-anchor="middle">a</text>
<text x="213.6" y="125" class="lbl s4" text-anchor="middle">a</text>
<text x="140" y="112" class="num tB s3" text-anchor="middle">2r</text>
</svg>
:::

মনে করি, বৃত্তের ব্যাসার্ধ $r$ মিটার এবং অন্তর্লিখিত বর্গক্ষেত্র $ABCD$-এর বাহুর দৈর্ঘ্য $a$ মিটার।

**ব্যাস নির্ণয়:** প্রশ্নানুসারে, $2\pi r=220$
$$\therefore\ 2r=\frac{220}{\pi}$$

**কর্ণ ও ব্যাসের সম্পর্ক:** $\angle ABC=90^\circ$; বৃত্তস্থ কোণ সমকোণ হলে তা অর্ধবৃত্তস্থ কোণ, তাই কর্ণ $AC$ বৃত্তের ব্যাস, অর্থাৎ $AC=2r$।

সমকোণী $\triangle ABC$-এ পিথাগোরাসের উপপাদ্য অনুসারে,
$$\begin{aligned}
AB^2+BC^2 &= AC^2 \\
\text{বা, } a^2+a^2 &= (2r)^2 \\
\text{বা, } 2a^2 &= (2r)^2 \\
\text{বা, } \sqrt2\,a &= 2r \\
\text{বা, } a &= \frac{2r}{\sqrt2} \\[5pt]
&= \frac{220}{\sqrt2\,\pi} \\[5pt]
&= \frac{110\sqrt2}{\pi} \qquad [\because 220=110\times\sqrt2\times\sqrt2] \\[5pt]
&= \frac{155.5635}{3.1416} \\[5pt]
&\approx 49.517
\end{aligned}$$

**উত্তর:** $49.517$ মিটার (প্রায়)
:::

::: q ৯
একটি বৃত্তের পরিধি একটি সমবাহু ত্রিভুজের পরিসীমার সমান। এদের ক্ষেত্রফলের অনুপাত নির্ণয় করো।
:::
::: sol
::: fig চিত্র: পরিধি ও পরিসীমা সমান, কিন্তু ক্ষেত্রফল সমান নয়
<svg viewBox="0 0 380 200" width="320">
<circle cx="90" cy="90" r="60" class="fillA"/>
<line x1="90" y1="90" x2="150" y2="90"/>
<circle cx="90" cy="90" r="2.5" class="dot"/>
<text x="120" y="83" class="lbl" text-anchor="middle">r</text>
<text x="90" y="182" class="bn" text-anchor="middle">পরিধি = 2πr</text>
<polygon points="217.2,150 342.8,150 280,41.2" class="fillB"/>
<text x="280" y="142" class="lbl" text-anchor="middle">a</text>
<text x="236.6" y="95.6" class="lbl" text-anchor="middle">a</text>
<text x="323.4" y="95.6" class="lbl" text-anchor="middle">a</text>
<text x="280" y="182" class="bn" text-anchor="middle">পরিসীমা = 3a</text>
</svg>
:::

মনে করি, বৃত্তের ব্যাসার্ধ $r$ এবং সমবাহু ত্রিভুজের বাহুর দৈর্ঘ্য $a$।

বৃত্তের পরিধি $=2\pi r$ এবং ত্রিভুজের পরিসীমা $=3a$। প্রশ্নানুসারে,
$$2\pi r=3a \qquad \therefore\ a=\frac{2\pi r}{3}$$

বৃত্তের ক্ষেত্রফল $=\pi r^2$ এবং
$$\begin{aligned}
\text{সমবাহু ত্রিভুজের ক্ষেত্রফল} &= \frac{\sqrt3}{4}a^2 \\[5pt]
&= \frac{\sqrt3}{4}\left(\frac{2\pi r}{3}\right)^2 \\[5pt]
&= \frac{\sqrt3}{4}\times\frac{4\pi^2r^2}{9} \\[5pt]
&= \frac{\sqrt3\,\pi^2r^2}{9}
\end{aligned}$$

$$\begin{aligned}
\therefore\ \frac{\text{বৃত্তের ক্ষেত্রফল}}{\text{ত্রিভুজের ক্ষেত্রফল}} &= \pi r^2\div\frac{\sqrt3\,\pi^2r^2}{9} \\[5pt]
&= \pi r^2\times\frac{9}{\sqrt3\,\pi^2r^2} \\[5pt]
&= \frac{9}{\sqrt3\,\pi} \\[5pt]
&= \frac{3\sqrt3}{\pi} \qquad [\because 9=3\sqrt3\times\sqrt3]
\end{aligned}$$

**উত্তর:** বৃত্তের ক্ষেত্রফল : ত্রিভুজের ক্ষেত্রফল $=3\sqrt3:\pi$
:::

::: q ১০
নিচের চিত্রের তথ্য অনুযায়ী গাঢ় চিহ্নিত ক্ষেত্রগুলোর ক্ষেত্রফল নির্ণয় করো।

::: fig চিত্র: গাঢ় চিহ্নিত (রঙিন) ক্ষেত্রগুলোর ক্ষেত্রফল বের করতে হবে
<svg viewBox="0 0 550 480" width="450">
<path d="M50 110 A63 63 0 0 1 176 110 L85.0 216.4 Z" class="fillB"/>
<line x1="50" y1="110" x2="176" y2="110"/>
<text x="113" y="101" class="bn" text-anchor="middle">9 সেমি</text>
<text x="58" y="172" class="bn" text-anchor="end">8 সেমি</text>
<text x="140" y="175" class="bn">10 সেমি</text>
<text x="113" y="240" class="bn b" text-anchor="middle">১ম চিত্র</text>
<path d="M340 110 A50 50 0 0 1 440 110 V210 H340 Z" class="fillB"/>
<line x1="340" y1="110" x2="440" y2="110"/>
<path d="M428 210 v-12 h12" class="thin"/>
<path d="M390 105 v10 M390 205 v10 M335 160 h10 M435 160 h10" class="thin"/>
<text x="328" y="165" class="bn" text-anchor="end">4 সেমি</text>
<text x="390" y="240" class="bn b" text-anchor="middle">২য় চিত্র</text>
<rect x="30" y="280" width="168" height="140" class="fillB"/>
<path d="M30 420 A84 84 0 0 1 198 420 Z" class="fillW"/>
<path d="M186 420 v-12 h12" class="thin"/>
<text x="206" y="354" class="bn">10 সেমি</text>
<text x="114" y="438" class="bn" text-anchor="middle">12 সেমি</text>
<text x="114" y="466" class="bn b" text-anchor="middle">৩য় চিত্র</text>
<rect x="306" y="270" width="168" height="168" class="fillB"/>
<circle cx="390" cy="354" r="84" class="fillW"/>
<circle cx="390" cy="354" r="2.5" class="dot"/>
<path d="M462 438 v-12 h12" class="thin"/>
<text x="482" y="359" class="bn">12 সেমি</text>
<text x="390" y="466" class="bn b" text-anchor="middle">৪র্থ চিত্র</text>
</svg>
:::
:::
::: sol
আগে ঠিক করো, গাঢ় অংশটি কোন কোন চেনা ক্ষেত্রের যোগফল বা বিয়োগফল।

| চিত্র | গাঢ় অংশ |
|---|:---|
| ১ম | ত্রিভুজক্ষেত্র $+$ অর্ধবৃত্ত |
| ২য় | বর্গক্ষেত্র $+$ অর্ধবৃত্ত |
| ৩য় | আয়তক্ষেত্র $-$ অর্ধবৃত্ত |
| ৪র্থ | বর্গক্ষেত্র $-$ বৃত্তক্ষেত্র |

#### ১ম চিত্র

::: fig চিত্র: ত্রিভুজ $ABC$ এবং $AB$ ব্যাসের উপর অর্ধবৃত্ত (মাপ সেমিতে)
<svg viewBox="0 0 330 280" width="270" class="anim">
<polygon points="60,110 222,110 105.0,246.8" class="fillA s1"/>
<path d="M60 110 A81.0 81.0 0 0 1 222 110 Z" class="fillB s2"/>
<circle cx="141.0" cy="110" r="2.5" class="dot s2"/>
<line x1="141.0" y1="110" x2="181.5" y2="39.9" class="hl s2"/>
<text x="149.0" y="68" class="num s2" text-anchor="end">4.5</text>
<text x="48" y="114" class="lbl s1" text-anchor="middle">A</text>
<text x="234" y="114" class="lbl s1" text-anchor="middle">B</text>
<text x="105.0" y="264.8" class="lbl s1" text-anchor="middle">C</text>
<text x="141.0" y="128" class="num s1" text-anchor="middle">9</text>
<text x="72.5" y="182.4" class="num s1" text-anchor="end">8</text>
<text x="173.5" y="186.4" class="num s1">10</text>
</svg>
:::

**ত্রিভুজক্ষেত্র:** ধরি, বাহু তিনটি $a=9$ সেমি, $b=8$ সেমি ও $c=10$ সেমি। অর্ধপরিসীমা
$$s=\frac{a+b+c}{2}=\frac{9+8+10}{2}=\frac{27}{2}=13.5\text{ সেমি}$$
$$\begin{aligned}
\text{ত্রিভুজের ক্ষেত্রফল} &= \sqrt{s(s-a)(s-b)(s-c)} \\
&= \sqrt{13.5(13.5-9)(13.5-8)(13.5-10)} \\
&= \sqrt{13.5\times4.5\times5.5\times3.5} \\
&= \sqrt{1169.4375} \\
&\approx 34.197\text{ বর্গ সেমি}
\end{aligned}$$

**অর্ধবৃত্ত:** ব্যাস $9$ সেমি, তাই ব্যাসার্ধ $r=4.5$ সেমি।
$$\begin{aligned}
\text{অর্ধবৃত্তের ক্ষেত্রফল} &= \frac12\pi r^2 \\[5pt]
&= \frac12\times3.1416\times(4.5)^2 \\[5pt]
&= 1.5708\times20.25 \\
&\approx 31.809\text{ বর্গ সেমি}
\end{aligned}$$

$\therefore$ গাঢ় অংশের ক্ষেত্রফল $=34.197+31.809=66.006\approx66.01$ বর্গ সেমি।

::: warn
পাঠ্যবইয়ের ছবিতে ত্রিভুজটি সমকোণী বলে মনে হতে পারে, কিন্তু সমকোণের চিহ্ন নেই। তাছাড়া $8^2+9^2=145$, অথচ $10^2=100$; তাই ত্রিভুজটি সমকোণী নয়। এখানে $\dfrac12\times9\times8$ লিখলে ভুল হবে। (আমাদের চিত্রে ত্রিভুজটি সঠিক অনুপাতে আঁকা।)
:::

#### ২য় চিত্র

চার বাহু সমান (সমান চিহ্ন দেওয়া) ও একটি কোণ সমকোণ, তাই চতুর্ভুজটি বর্গক্ষেত্র; বাহু $4$ সেমি।

বর্গক্ষেত্রের ক্ষেত্রফল $=4^2=16$ বর্গ সেমি।

অর্ধবৃত্তের ব্যাস বর্গের বাহুর সমান, তাই ব্যাসার্ধ $r=\dfrac42=2$ সেমি।
$$\begin{aligned}
\text{অর্ধবৃত্তের ক্ষেত্রফল} &= \frac12\pi r^2 \\[5pt]
&= \frac12\times3.1416\times2^2 \\[5pt]
&= 6.2832\text{ বর্গ সেমি}
\end{aligned}$$

$\therefore$ গাঢ় অংশের ক্ষেত্রফল $=16+6.2832=22.2832\approx22.28$ বর্গ সেমি।

#### ৩য় চিত্র

আয়তক্ষেত্রের ক্ষেত্রফল $=12\times10=120$ বর্গ সেমি।

অর্ধবৃত্তের ব্যাস $12$ সেমি, তাই ব্যাসার্ধ $r=6$ সেমি।
$$\begin{aligned}
\text{অর্ধবৃত্তের ক্ষেত্রফল} &= \frac12\pi r^2 \\[5pt]
&= \frac12\times3.1416\times6^2 \\[5pt]
&= 56.5488\text{ বর্গ সেমি}
\end{aligned}$$

$\therefore$ গাঢ় অংশের ক্ষেত্রফল $=120-56.5488=63.4512\approx63.45$ বর্গ সেমি।

#### ৪র্থ চিত্র

বর্গক্ষেত্রের ক্ষেত্রফল $=12^2=144$ বর্গ সেমি।

বৃত্তটি বর্গের চার বাহুকে স্পর্শ করে, তাই বৃত্তের ব্যাস $=12$ সেমি এবং ব্যাসার্ধ $r=6$ সেমি।

বৃত্তের ক্ষেত্রফল $=\pi r^2=3.1416\times6^2=113.0976$ বর্গ সেমি।

$\therefore$ গাঢ় অংশের ক্ষেত্রফল $=144-113.0976=30.9024\approx30.90$ বর্গ সেমি।

**উত্তর:** ১ম চিত্র: $66.01$ বর্গ সেমি (প্রায়); ২য় চিত্র: $22.28$ বর্গ সেমি (প্রায়); ৩য় চিত্র: $63.45$ বর্গ সেমি (প্রায়); ৪র্থ চিত্র: $30.90$ বর্গ সেমি (প্রায়)
:::
