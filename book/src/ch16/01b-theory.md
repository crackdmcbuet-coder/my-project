### ৩. তিন বাহু দেওয়া থাকলে

::: concept ধারণাটি
তিন বাহুর দৈর্ঘ্য ঠিক হয়ে গেলে ত্রিভুজের আকারও ঠিক হয়ে যায়, তাই উচ্চতাও তিন বাহু থেকেই বেরোনোর কথা। কৌশল: একই উচ্চতাকে দুটি সমকোণী ত্রিভুজ থেকে দুইভাবে লিখে সমান ধরা।
:::

ধরি $BC=a$, $CA=b$, $AB=c$ এবং পরিসীমা $2s=a+b+c$। এখানে $s$ হলো **অর্ধপরিসীমা**। $AD\perp BC$ আঁকি এবং ধরি $BD=x$; তাহলে $CD=a-x$। (সবচেয়ে বড় বাহুকে $BC$ ধরলে $D$ অবশ্যই $B$ ও $C$-এর মাঝে পড়ে।)

::: fig চিত্র: একই উচ্চতা $h$ দুই সমকোণী ত্রিভুজের সাধারণ বাহু
<svg viewBox="0 0 330 275" width="280" class="anim">
<polygon points="130,38 50,220 130,220" class="fillA s3"/>
<polygon points="130,38 130,220 266.5,220" class="fillB s4"/>
<polygon points="50,220 266.5,220 130,38" pathLength="1" class="draw s1"/>
<text x="130" y="28" class="lbl s1" text-anchor="middle">A</text>
<text x="38" y="234" class="lbl s1" text-anchor="middle">B</text>
<text x="279" y="234" class="lbl s1" text-anchor="middle">C</text>
<text x="78" y="126" class="lbl s1" text-anchor="middle">c</text>
<text x="212" y="126" class="lbl s1" text-anchor="middle">b</text>
<text x="158" y="264" class="lbl s1" text-anchor="middle">a</text>
<line x1="150" y1="259" x2="52" y2="259" class="thin arrow s1"/>
<line x1="166" y1="259" x2="264" y2="259" class="thin arrow s1"/>
<line x1="130" y1="38" x2="130" y2="220" pathLength="1" class="aux draw s2"/>
<path d="M130 208 h12 v12" class="thin s2"/>
<text x="130" y="238" class="lbl s2" text-anchor="middle">D</text>
<text x="141" y="150" class="lbl tA s2" text-anchor="middle">h</text>
<text x="90" y="238" class="lbl s3" text-anchor="middle">x</text>
<text x="200" y="238" class="lbl s4" text-anchor="middle">a − x</text>
</svg>
:::

**প্রথম কাজ: $x$ বের করা।** $\triangle ABD$ ও $\triangle ACD$ সমকোণী, তাই পিথাগোরাসের উপপাদ্য থেকে $AD^2=AB^2-BD^2$ এবং $AD^2=AC^2-CD^2$। অতএব,

$$\begin{aligned}
c^2-x^2 &= b^2-(a-x)^2 \\
c^2-x^2 &= b^2-a^2+2ax-x^2 \\
2ax &= c^2+a^2-b^2 \\
\therefore\ x &= \frac{c^2+a^2-b^2}{2a}
\end{aligned}$$

**দ্বিতীয় কাজ: $AD$ বের করা।** এখানে বারবার $p^2-q^2=(p+q)(p-q)$ ব্যবহার করা হয়েছে।

$$\begin{aligned}
AD^2 &= c^2-x^2=(c+x)(c-x) \\
&= \left(c+\frac{c^2+a^2-b^2}{2a}\right)\left(c-\frac{c^2+a^2-b^2}{2a}\right) \\
&= \frac{2ac+c^2+a^2-b^2}{2a}\cdot\frac{2ac-c^2-a^2+b^2}{2a} \\
&= \frac{\{(c+a)^2-b^2\}\{b^2-(c-a)^2\}}{4a^2} \\
&= \frac{(c+a+b)(c+a-b)(b+c-a)(b-c+a)}{4a^2}
\end{aligned}$$

এবার $a+b+c=2s$ বসাই। তাহলে $c+a-b=2s-2b$, $\ b+c-a=2s-2a$ এবং $b-c+a=2s-2c$।

$$\begin{aligned}
AD^2 &= \frac{2s\cdot2(s-b)\cdot2(s-a)\cdot2(s-c)}{4a^2} \\
&= \frac{4s(s-a)(s-b)(s-c)}{a^2} \\
\therefore\ AD &= \frac2a\sqrt{s(s-a)(s-b)(s-c)}
\end{aligned}$$

**তৃতীয় কাজ: মূল সূত্রে বসানো।**

$$\text{ক্ষেত্রফল}=\frac12\cdot a\cdot\frac2a\sqrt{s(s-a)(s-b)(s-c)}=\sqrt{s(s-a)(s-b)(s-c)}$$

::: formula তিন বাহু জানা থাকলে
বাহু $a,\ b,\ c$ এবং অর্ধপরিসীমা $s=\dfrac{a+b+c}{2}$ হলে,

$$\text{ক্ষেত্রফল}=\sqrt{s(s-a)(s-b)(s-c)}$$

(সূত্রটি **হেরনের সূত্র** নামে পরিচিত।)
:::

::: example উদাহরণ ৩
একটি ত্রিভুজের তিন বাহু $7$ সেমি, $8$ সেমি ও $9$ সেমি। ক্ষেত্রফল নির্ণয় করো।

::: sol
ধরি $a=7$, $b=8$, $c=9$ (সেমি)।

অর্ধপরিসীমা $s=\dfrac{7+8+9}{2}=12$ সেমি।

::: fig চিত্র: তিন বাহু $7,\ 8,\ 9$ সেমি
<svg viewBox="0 0 300 215" width="230">
<polygon points="80,175 220,175 174.3,21.7" class="fillA"/>
<text x="150" y="197" class="num" text-anchor="middle">7 সেমি</text>
<text x="208" y="96" class="num">8 সেমি</text>
<text x="117" y="96" class="num" text-anchor="end">9 সেমি</text>
</svg>
:::

$$\begin{aligned}
\text{ক্ষেত্রফল} &= \sqrt{s(s-a)(s-b)(s-c)} \\
&= \sqrt{12(12-7)(12-8)(12-9)} \\
&= \sqrt{12\times5\times4\times3} \\
&= \sqrt{720} \\
&\approx 26.83
\end{aligned}$$

**উত্তর:** $26.83$ বর্গ সেমি (প্রায়)
:::
:::

::: tip দ্রুত যাচাই
$(s-a)+(s-b)+(s-c)=s$ হয়। উপরের উদাহরণে $5+4+3=12$ — মিলে গেছে। যোগফল $s$ না হলে বুঝবে, বিয়োগে কোথাও ভুল হয়েছে।
:::

::: warn
- সূত্রে $s$ পরিসীমা নয়, পরিসীমার **অর্ধেক**।
- কোনো $(s-a)$ শূন্য বা ঋণাত্মক হলে থামো: ঐ তিন দৈর্ঘ্যে ত্রিভুজই হয় না, কারণ ত্রিভুজের দুই বাহুর যোগফল তৃতীয় বাহুর চেয়ে বড়।
:::

### ৪. সমবাহু ত্রিভুজ

ধরি সমবাহু $\triangle ABC$-এর প্রতি বাহু $a$। $AD\perp BC$ আঁকি। সমকোণী $\triangle ABD$ ও $\triangle ACD$-এ অতিভুজ $AB=AC$ এবং $AD$ সাধারণ বাহু, তাই ত্রিভুজ দুটি সর্বসম। অতএব $BD=CD=\dfrac a2$।

::: fig চিত্র: প্রতি বাহু $a$, উচ্চতা $AD=\dfrac{\sqrt3}{2}a$
<svg viewBox="0 0 320 255" width="260" class="anim">
<polygon points="60,205 260,205 160,31.8" class="fillC s1"/>
<text x="160" y="22" class="lbl s1" text-anchor="middle">A</text>
<text x="48" y="219" class="lbl s1" text-anchor="middle">B</text>
<text x="272" y="219" class="lbl s1" text-anchor="middle">C</text>
<text x="98" y="112" class="lbl s1" text-anchor="middle">a</text>
<text x="222" y="112" class="lbl s1" text-anchor="middle">a</text>
<line x1="160" y1="31.8" x2="160" y2="205" pathLength="1" class="aux draw s2"/>
<path d="M160 193 h12 v12" class="thin s2"/>
<text x="160" y="224" class="lbl s2" text-anchor="middle">D</text>
<path d="M110 200 v10 M210 200 v10" class="thin s3"/>
<text x="110" y="228" class="lbl s3" text-anchor="middle">a/2</text>
<text x="210" y="228" class="lbl s3" text-anchor="middle">a/2</text>
</svg>
:::

সমকোণী $\triangle ABD$ থেকে,

$$\begin{aligned}
AD^2 &= AB^2-BD^2=a^2-\left(\frac a2\right)^2=a^2-\frac{a^2}{4}=\frac{3a^2}{4} \\
\therefore\ AD &= \frac{\sqrt3}{2}\,a \\
\text{ক্ষেত্রফল} &= \frac12\cdot BC\cdot AD=\frac12\cdot a\cdot\frac{\sqrt3}{2}\,a=\frac{\sqrt3}{4}\,a^2
\end{aligned}$$

::: formula সমবাহু ত্রিভুজ
প্রতি বাহু $a$ হলে, $\text{উচ্চতা}=\dfrac{\sqrt3}{2}\,a$ এবং $\text{ক্ষেত্রফল}=\dfrac{\sqrt3}{4}\,a^2$
:::

::: tip অন্য পথেও একই ফল
সমবাহু ত্রিভুজের প্রতিটি কোণ $60^\circ$। তাই $\dfrac12\cdot a\cdot a\cdot\sin60^\circ=\dfrac12\,a^2\cdot\dfrac{\sqrt3}{2}=\dfrac{\sqrt3}{4}\,a^2$। সূত্র ভুলে গেলে এভাবে এক লাইনে বের করে নাও।
:::

::: example উদাহরণ ৪
একটি সমবাহু ত্রিভুজের প্রত্যেক বাহু $1$ মিটার বাড়ালে ক্ষেত্রফল $3\sqrt3$ বর্গমিটার বেড়ে যায়। ত্রিভুজটির বাহুর দৈর্ঘ্য নির্ণয় করো।

::: sol
ধরি ত্রিভুজটির প্রতি বাহু $a$ মিটার। তাহলে আগের ক্ষেত্রফল $\dfrac{\sqrt3}{4}a^2$ এবং বাড়ানোর পরের ক্ষেত্রফল $\dfrac{\sqrt3}{4}(a+1)^2$ বর্গমিটার।

::: fig চিত্র: কমলা অংশটুকুই বাড়তি $3\sqrt3$ বর্গমিটার
<svg viewBox="0 0 310 255" width="240" class="anim">
<polygon points="50,205 258,205 154,24.9" class="fillB s2"/>
<polygon points="50,205 226,205 138,52.6" class="fillW s1"/>
<polygon points="50,205 226,205 138,52.6" class="fillA s1"/>
<text x="138" y="196" class="lbl s1" text-anchor="middle">a</text>
<text x="242" y="222" class="num s2" text-anchor="middle">1</text>
<path d="M226 209 v8 M258 209 v8" class="thin s2"/>
<text x="154" y="245" class="lbl s2" text-anchor="middle">a + 1</text>
<line x1="128" y1="240" x2="52" y2="240" class="thin arrow s2"/>
<line x1="180" y1="240" x2="256" y2="240" class="thin arrow s2"/>
</svg>
:::

প্রশ্নানুসারে,

$$\begin{aligned}
\frac{\sqrt3}{4}(a+1)^2-\frac{\sqrt3}{4}a^2 &= 3\sqrt3 \\
(a+1)^2-a^2 &= 12 && \left[\tfrac{\sqrt3}{4}\text{ দ্বারা ভাগ করে}\right] \\
a^2+2a+1-a^2 &= 12 \\
2a &= 11 \\
a &= 5.5
\end{aligned}$$

**উত্তর:** $5.5$ মিটার
:::
:::

::: warn
"বাহু $1$ মিটার বাড়ল" মানে নতুন ক্ষেত্রফলে $(a+1)^2$ বসবে, $a^2+1$ নয়।
:::

### ৫. সমদ্বিবাহু ত্রিভুজ

ধরি $AB=AC=a$ এবং ভূমি $BC=b$। $AD\perp BC$ আঁকি। সমবাহু ত্রিভুজের মতো এখানেও $\triangle ABD\cong\triangle ACD$ (অতিভুজ-বাহু সর্বসমতা), তাই $BD=CD=\dfrac b2$।

::: fig চিত্র: $AB=AC=a$, $BC=b$
<svg viewBox="0 0 320 270" width="250" class="anim">
<polygon points="80,210 240,210 160,35" class="fillB s1"/>
<path d="M115 120 l10 5 M205 120 l-10 5" class="thin s1"/>
<text x="160" y="25" class="lbl s1" text-anchor="middle">A</text>
<text x="68" y="224" class="lbl s1" text-anchor="middle">B</text>
<text x="252" y="224" class="lbl s1" text-anchor="middle">C</text>
<text x="104" y="118" class="lbl s1" text-anchor="middle">a</text>
<text x="216" y="118" class="lbl s1" text-anchor="middle">a</text>
<line x1="160" y1="35" x2="160" y2="210" pathLength="1" class="aux draw s2"/>
<path d="M160 198 h12 v12" class="thin s2"/>
<text x="160" y="229" class="lbl s2" text-anchor="middle">D</text>
<text x="120" y="229" class="lbl s3" text-anchor="middle">b/2</text>
<text x="200" y="229" class="lbl s3" text-anchor="middle">b/2</text>
<text x="160" y="258" class="lbl s1" text-anchor="middle">b</text>
<line x1="152" y1="253" x2="82" y2="253" class="thin arrow s1"/>
<line x1="168" y1="253" x2="238" y2="253" class="thin arrow s1"/>
</svg>
:::

সমকোণী $\triangle ABD$ থেকে,

$$\begin{aligned}
AD^2 &= AB^2-BD^2=a^2-\left(\frac b2\right)^2=\frac{4a^2-b^2}{4} \\
\therefore\ AD &= \frac{\sqrt{4a^2-b^2}}{2} \\
\text{ক্ষেত্রফল} &= \frac12\cdot BC\cdot AD=\frac12\cdot b\cdot\frac{\sqrt{4a^2-b^2}}{2}=\frac b4\sqrt{4a^2-b^2}
\end{aligned}$$

::: formula সমদ্বিবাহু ত্রিভুজ
সমান বাহু দুটির প্রতিটি $a$ এবং ভূমি $b$ হলে,

$$\text{উচ্চতা}=\frac{\sqrt{4a^2-b^2}}{2},\qquad \text{ক্ষেত্রফল}=\frac b4\sqrt{4a^2-b^2}$$
:::

::: warn $a$ আর $b$ গুলিয়ে ফেলো না
এই সূত্রে $a$ হলো *সমান* বাহু আর $b$ হলো *ভূমি*। মনে রাখার উপায়: $b=a$ বসালে সূত্রটি $\dfrac a4\sqrt{3a^2}=\dfrac{\sqrt3}{4}a^2$ হয়, অর্থাৎ সমবাহু ত্রিভুজের সূত্র।
:::

::: example উদাহরণ ৫
একটি সমদ্বিবাহু ত্রিভুজের ভূমি $60$ সেমি এবং ক্ষেত্রফল $1200$ বর্গ সেমি। সমান সমান বাহুর দৈর্ঘ্য নির্ণয় করো।

::: sol
ধরি সমান বাহু দুটির প্রতিটি $a$ সেমি; ভূমি $b=60$ সেমি।

প্রশ্নানুসারে,

$$\begin{aligned}
\frac b4\sqrt{4a^2-b^2} &= 1200 \\
\frac{60}{4}\sqrt{4a^2-60^2} &= 1200 \\
15\sqrt{4a^2-3600} &= 1200 \\
\sqrt{4a^2-3600} &= 80 \\
4a^2-3600 &= 6400 && [\text{বর্গ করে}] \\
4a^2 &= 10000 \\
a^2 &= 2500 \\
a &= 50 && [\text{দৈর্ঘ্য ধনাত্মক}]
\end{aligned}$$

**উত্তর:** $50$ সেমি

**যাচাই:** উচ্চতা $=\dfrac{2\times1200}{60}=40$ সেমি, অর্ধভূমি $30$ সেমি; $\sqrt{40^2+30^2}=50$ ✓
:::
:::

### কোন তথ্যে কোন সূত্র

::: compare যা দেওয়া আছে, তা দেখে সূত্র বাছাই
| দেওয়া আছে | ক্ষেত্রফল | মনে রাখো |
|---|---|---|
| ভূমি ও উচ্চতা | $\dfrac12\times$ ভূমি $\times$ উচ্চতা | সব সূত্রের উৎস |
| সমকোণ-সংলগ্ন দুই বাহু $a,\ b$ | $\dfrac12\,ab$ | অতিভুজ বসবে না |
| দুই বাহু $a,\ b$ ও মাঝের কোণ $C$ | $\dfrac12\,ab\sin C$ | কোণটি অন্তর্ভুক্ত কি না দেখো |
| তিন বাহু $a,\ b,\ c$ | $\sqrt{s(s-a)(s-b)(s-c)}$ | $s$ অর্ধপরিসীমা |
| সমবাহু, বাহু $a$ | $\dfrac{\sqrt3}{4}\,a^2$ | উচ্চতা $\dfrac{\sqrt3}{2}a$ |
| সমদ্বিবাহু, সমান বাহু $a$, ভূমি $b$ | $\dfrac b4\sqrt{4a^2-b^2}$ | $a$ সমান বাহু |
:::

::: steps ত্রিভুজের কথার অঙ্ক সমাধানের ধাপ
1. **ছবি আঁকো:** যা দেওয়া আছে ছবিতে বসাও, যা চাই তাকে $a$ বা $x$ ধরো।
2. **একক মেলাও:** সব দৈর্ঘ্য একই এককে নাও।
3. **সূত্র বাছো:** উপরের তালিকা দেখে ঠিক করো।
4. **সমীকরণ গড়ো:** "প্রশ্নানুসারে" লিখে সূত্রটি প্রদত্ত মানের সমান ধরো।
5. **সমাধান ও যাচাই:** ঋণাত্মক দৈর্ঘ্য বাদ দাও, উত্তরে একক লেখো।
:::

### লম্ব এঁকে দূরত্ব ও ক্ষেত্রফলের সমস্যা

দুই বাহু ও মাঝের কোণ জানা থাকলে তৃতীয় বাহুও বের করা যায়: লম্ব এঁকে ত্রিভুজটিকে সমকোণী ত্রিভুজের অংশ বানাও, তারপর $\sin$, $\cos$ ও পিথাগোরাস ব্যবহার করো।

::: example উদাহরণ ৬
একটি নির্দিষ্ট স্থান থেকে দুইটি রাস্তা $120^\circ$ কোণে চলে গেছে। দুজন লোক ঐ স্থান থেকে দুই রাস্তা ধরে যথাক্রমে ঘণ্টায় $10$ কিলোমিটার ও ঘণ্টায় $8$ কিলোমিটার বেগে রওনা হলো। $5$ ঘণ্টা পরে তাদের মধ্যে সরাসরি দূরত্ব নির্ণয় করো।

::: sol
::: fig চিত্র: $BA$-কে $D$ পর্যন্ত বাড়িয়ে $CD\perp BD$
<svg viewBox="0 0 440 260" width="400" class="anim">
<line x1="290" y1="215" x2="40" y2="215" pathLength="1" class="draw s1"/>
<line x1="290" y1="215" x2="390" y2="41.8" pathLength="1" class="draw s2"/>
<circle cx="290" cy="215" r="2.5" class="dot"/>
<text x="290" y="234" class="lbl" text-anchor="middle">A</text>
<text x="28" y="230" class="lbl s1" text-anchor="middle">B</text>
<text x="165" y="234" class="num s1" text-anchor="middle">50 কিমি</text>
<text x="396" y="32" class="lbl s2" text-anchor="middle">C</text>
<text x="331" y="112" class="num s2" text-anchor="end">40 কিমি</text>
<path d="M260 215 A30 30 0 0 1 305 189" class="arc s3"/>
<text x="262" y="180" class="num s3" text-anchor="middle">120°</text>
<line x1="40" y1="215" x2="390" y2="41.8" pathLength="1" class="draw hl s4"/>
<text x="195" y="124" class="num tB s4" text-anchor="middle">?</text>
<line x1="290" y1="215" x2="390" y2="215" class="dash aux s5"/>
<line x1="390" y1="41.8" x2="390" y2="215" class="dash aux s5"/>
<path d="M378 215 v-12 h12" class="thin s5"/>
<text x="402" y="230" class="lbl s5" text-anchor="middle">D</text>
<path d="M332 215 A42 42 0 0 0 311 178.6" class="arc s6"/>
<text x="332" y="192" class="num s6">60°</text>
<text x="342" y="234" class="num tA s6" text-anchor="middle">20</text>
<text x="398" y="135" class="num tA s6">20√3</text>
</svg>
:::

ধরি $A$ থেকে রওনা হয়ে $5$ ঘণ্টা পর তারা $B$ ও $C$ স্থানে পৌঁছাল। তাহলে

$AB=5\times10=50$ কিমি, $\ AC=5\times8=40$ কিমি, $\ \angle BAC=120^\circ$; নির্ণয় করতে হবে $BC$।

$BA$-এর বর্ধিতাংশের উপর $CD$ লম্ব আঁকি। তখন $\angle DAC=180^\circ-120^\circ=60^\circ$।

সমকোণী $\triangle ACD$ থেকে,

$$\begin{aligned}
CD &= AC\sin60^\circ=40\times\frac{\sqrt3}{2}=20\sqrt3 \\
AD &= AC\cos60^\circ=40\times\frac12=20
\end{aligned}$$

আবার $BD=BA+AD=50+20=70$। সমকোণী $\triangle BCD$ থেকে,

$$\begin{aligned}
BC^2 &= BD^2+CD^2 \\
&= 70^2+(20\sqrt3)^2 \\
&= 4900+1200=6100 \\
\therefore\ BC &= \sqrt{6100}\approx78.1
\end{aligned}$$

**উত্তর:** $78.1$ কিলোমিটার (প্রায়)

(পাঠ্যবইয়ের প্রশ্নে "বিপরীত দিকে" কথাটি আছে; এর অর্থ দুজন আলাদা দুই রাস্তায় গেছে। তাদের পথের মাঝের কোণ $120^\circ$, $180^\circ$ নয়।)
:::
:::

::: tip লম্ব কোথায় পড়বে
মাঝের কোণ **স্থূলকোণ** হলে লম্ব পড়ে বর্ধিতাংশে, তাই $BD=BA+AD$। কোণ **সূক্ষ্মকোণ** হলে লম্ব পড়ে ঐ বাহুর দিকেই, তখন $BD$ হয় $BA$ ও $AD$-এর **অন্তর**।
:::

এবার এমন সমস্যা, যেখানে *একই ত্রিভুজের ক্ষেত্রফল দুইভাবে লিখে* অজানা উচ্চতা পাওয়া যায়।

::: example উদাহরণ ৭
চিত্রে $\triangle ABC$-এ $\angle ABC=90^\circ$, $AB=15$ সেমি, $AC=25$ সেমি এবং $BD\perp AC$।

**(ক)** $BC$ বাহুর দৈর্ঘ্য নির্ণয় করো।

**(খ)** $BD$ এর মান নির্ণয় করো।

**(গ)** $\triangle ABD$ ও $\triangle BCD$ এর ক্ষেত্রফলদ্বয়ের অনুপাত নির্ণয় করো।

::: fig চিত্র: সমকোণী $\triangle ABC$-এ অতিভুজের উপর লম্ব $BD$
<svg viewBox="0 0 350 260" width="310" class="anim">
<polygon points="70,215 70,35 156.4,99.8" class="fillA s3"/>
<polygon points="70,215 156.4,99.8 310,215" class="fillB s3"/>
<polygon points="70,35 70,215 310,215" pathLength="1" class="draw s1"/>
<path d="M70 203 h12 v12" class="thin s1"/>
<text x="66" y="24" class="lbl s1" text-anchor="middle">A</text>
<text x="58" y="230" class="lbl s1" text-anchor="middle">B</text>
<text x="322" y="230" class="lbl s1" text-anchor="middle">C</text>
<text x="60" y="130" class="num s1" text-anchor="end">15 সেমি</text>
<text x="232" y="136" class="num s1">AC = 25 সেমি</text>
<line x1="70" y1="215" x2="156.4" y2="99.8" pathLength="1" class="aux draw s2"/>
<path d="M164.4 105.8 L158.4 113.8 L150.4 107.8" class="thin s2"/>
<text x="164" y="90" class="lbl s2" text-anchor="middle">D</text>
</svg>
:::

::: sol
**(ক)** $\triangle ABC$-এ $\angle B=90^\circ$, তাই $AC$ অতিভুজ। পিথাগোরাসের উপপাদ্য থেকে,

$$BC=\sqrt{AC^2-AB^2}=\sqrt{25^2-15^2}=\sqrt{625-225}=\sqrt{400}=20$$

$\therefore BC=20$ সেমি। (পাঠ্যবইয়ে বর্গমূলের ভেতরে $(25)^2-(15)^2$ লিখতে মুদ্রণত্রুটি আছে; ফল $20$ ঠিক।)

**(খ)** $\triangle ABC$-এর ক্ষেত্রফল দুইভাবে লেখা যায়: ভূমি $BC$ ও উচ্চতা $AB$ নিয়ে, অথবা ভূমি $AC$ ও উচ্চতা $BD$ নিয়ে।

$$\begin{aligned}
\frac12\,AC\cdot BD &= \frac12\,BC\cdot AB \\
25\times BD &= 20\times15 \\
BD &= \frac{300}{25}=12
\end{aligned}$$

$\therefore BD=12$ সেমি।

**(গ)** সমকোণী $\triangle ABD$ থেকে,

$$AD=\sqrt{AB^2-BD^2}=\sqrt{225-144}=\sqrt{81}=9$$

তাহলে $CD=AC-AD=25-9=16$ সেমি।

দুই ত্রিভুজের ভূমি $AD$ ও $CD$ একই রেখায়, আর উচ্চতা একই $BD$:

$$\frac{\triangle ABD}{\triangle BCD}=\frac{\frac12\cdot AD\cdot BD}{\frac12\cdot CD\cdot BD}=\frac{AD}{CD}=\frac{9}{16}$$

**উত্তর:** (ক) $20$ সেমি; (খ) $12$ সেমি; (গ) $9:16$
:::
:::

::: tip দুটি কাজের কৌশল
- সমকোণী ত্রিভুজে অতিভুজের উপর লম্ব $=\dfrac{\text{সমকোণ-সংলগ্ন দুই বাহুর গুণফল}}{\text{অতিভুজ}}$, যেমন $\dfrac{15\times20}{25}=12$।
- উচ্চতা একই হলে ক্ষেত্রফলের অনুপাত $=$ ভূমির অনুপাত। তাই (গ)-তে ক্ষেত্রফল আলাদা করে বের করার দরকার নেই।
:::
