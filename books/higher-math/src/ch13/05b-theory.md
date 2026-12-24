### গলানো বা পেটানোর সমস্যা

এক তাল কাদা দিয়ে আগে বল, পরে চাপাতি বানালে আকার বদলায়, কিন্তু কাদার পরিমাণ একই থাকে। ধাতু গলালে বা পেটালেও তা-ই হয়, যদি কিছু নষ্ট না হয়।

::: steps গলানো বা পেটানোর অঙ্কের নিয়ম
1. **আগের আয়তন:** পুরোনো বস্তুর মাপ থেকে আয়তন বের করো। ব্যাস থাকলে ব্যাসার্ধ বানাও।
2. **পরের আয়তন:** নতুন বস্তুর অজানা মাপ বা সংখ্যাকে অক্ষর ধরে আয়তন লেখো।
3. **সমান বসাও:** আগের আয়তন $=$ পরের আয়তন। $\pi$ দুই পাশে থাকলে কেটে দাও।
4. **সমাধান ও যাচাই:** অজানা মান বের করে একক লেখো। বস্তুর সংখ্যা চাইলে পূর্ণসংখ্যা নাও।
:::

::: example উদাহরণ ৫
$4$ সেমি ব্যাসের একটি লোহার গোলককে পিটিয়ে $\dfrac23$ সেমি পুরু একটি বৃত্তাকার পাত তৈরি করা হলো। পাতটির ব্যাসার্ধ কত?

::: sol
::: fig চিত্র: গোলক থেকে পাত (মাপ সেমি এককে)
<svg viewBox="0 0 470 176" width="430" class="anim">
<circle cx="80" cy="90" r="50" class="fillA s1"/>
<path d="M30 90 A50 10 0 0 0 130 90" class="thin s1"/>
<path d="M30 90 A50 10 0 0 1 130 90" class="dash thin s1"/>
<line x1="80" y1="90" x2="130" y2="90" class="hl s1"/>
<circle cx="80" cy="90" r="2.5" class="dot s1"/>
<text x="104" y="77" class="num tB s1" text-anchor="middle">2</text>
<text x="80" y="164" class="bn b s1" text-anchor="middle">গোলক</text>
<line x1="150" y1="90" x2="196" y2="90" class="hl arrow s2"/>
<text x="173" y="78" class="bn s2" text-anchor="middle">পিটিয়ে</text>
<path d="M215 80 V96.7 A100 26 0 0 0 415 96.7 V80" class="fillC s3"/>
<ellipse cx="315" cy="80" rx="100" ry="26" class="fillC s3"/>
<line x1="315" y1="80" x2="415" y2="80" class="hl s3"/>
<circle cx="315" cy="80" r="2.5" class="dot s3"/>
<text x="363" y="75" class="num tB s3" text-anchor="middle">r = ?</text>
<line x1="425" y1="76" x2="425" y2="100.7" class="aux s3"/>
<text x="435" y="93.3" class="num tA s3" text-anchor="start">2/3</text>
<text x="315" y="164" class="bn b s3" text-anchor="middle">বৃত্তাকার পাত</text>
</svg>
:::

গোলকের ব্যাসার্ধ $=\dfrac42=2$ সেমি।

গোলকের আয়তন $=\dfrac43\pi\times2^3=\dfrac{32}{3}\pi$ ঘন সেমি।

পাতটি আসলে খুব কম উচ্চতার একটি সিলিন্ডার। এর ব্যাসার্ধ $r$ সেমি ধরলে, উচ্চতা $\dfrac23$ সেমি বলে

পাতের আয়তন $=\pi r^2\times\dfrac23=\dfrac23\pi r^2$ ঘন সেমি।

লোহার পরিমাণ একই, তাই

$$\begin{aligned}
\frac23\pi r^2 &= \frac{32}{3}\pi \\
2r^2 &= 32 \qquad [\text{উভয়পক্ষকে } \tfrac{3}{\pi} \text{ দিয়ে গুণ করে}] \\
r^2 &= 16 \\
r &= 4 \qquad [\because r>0]
\end{aligned}$$

**উত্তর:** পাতের ব্যাসার্ধ $4$ সেমি।
:::
:::

::: example বাড়তি উদাহরণ: কয়েকটি গোলক মিলিয়ে একটি
$3$ সেমি, $4$ সেমি ও $5$ সেমি ব্যাসার্ধের তিনটি নিরেট ধাতব গোলক গলিয়ে একটি নিরেট গোলক বানানো হলো। নতুন গোলকের ব্যাসার্ধ কত?

::: sol
ধরি, নতুন গোলকের ব্যাসার্ধ $R$ সেমি। আয়তন সমান বলে

$$\begin{aligned}
\frac43\pi R^3 &= \frac43\pi\cdot3^3+\frac43\pi\cdot4^3+\frac43\pi\cdot5^3 \\
R^3 &= 27+64+125 \qquad [\text{উভয়পক্ষকে } \tfrac43\pi \text{ দিয়ে ভাগ করে}] \\
R^3 &= 216=6^3 \\
R &= 6
\end{aligned}$$

**উত্তর:** $6$ সেমি।
:::
:::

::: warn
ব্যাসার্ধ যোগ হয় না, যোগ হয় আয়তন। ওপরের উদাহরণে $R=3+4+5=12$ লিখলে নতুন গোলকের আয়তন আসল ধাতুর $8$ গুণ হয়ে যেত।
:::

::: example উদাহরণ ৭
একটি আয়তাকার লোহার ফলকের দৈর্ঘ্য, প্রস্থ ও উচ্চতা যথাক্রমে $10$, $8$ ও $5\dfrac12$ সেমি। ফলকটি গলিয়ে $\dfrac12$ সেমি ব্যাসার্ধের কতগুলো গোলাকার গুলি বানানো যাবে?

::: sol
::: fig চিত্র: ফলক গলিয়ে গুলি (মাপ সেমি এককে; কয়েকটি গুলি দেখানো হয়েছে)
<svg viewBox="0 0 450 196" width="420" class="anim">
<path d="M20 150 h130 v-71.5 h-130 Z" class="fillA s1"/>
<path d="M20 78.5 l52.0 -31.2 h130 l-52.0 31.2 Z" class="fillA s1"/>
<path d="M150 150 l52.0 -31.2 v-71.5 l-52.0 31.2 Z" class="fillA s1"/>
<text x="85" y="168" class="num s1" text-anchor="middle">10</text>
<text x="186" y="146.4" class="num s1" text-anchor="middle">8</text>
<text x="219" y="88" class="num s1" text-anchor="middle">5.5</text>
<line x1="240" y1="110" x2="284" y2="110" class="hl arrow s2"/>
<text x="262" y="98" class="bn s2" text-anchor="middle">গলিয়ে</text>
<circle cx="310" cy="74" r="6.5" class="fillB sB s3"/>
<circle cx="328" cy="74" r="6.5" class="fillB sB s3"/>
<circle cx="346" cy="74" r="6.5" class="fillB sB s3"/>
<circle cx="364" cy="74" r="6.5" class="fillB sB s3"/>
<circle cx="382" cy="74" r="6.5" class="fillB sB s3"/>
<circle cx="400" cy="74" r="6.5" class="fillB sB s3"/>
<circle cx="418" cy="74" r="6.5" class="fillB sB s3"/>
<circle cx="310" cy="92" r="6.5" class="fillB sB s4"/>
<circle cx="328" cy="92" r="6.5" class="fillB sB s4"/>
<circle cx="346" cy="92" r="6.5" class="fillB sB s4"/>
<circle cx="364" cy="92" r="6.5" class="fillB sB s4"/>
<circle cx="382" cy="92" r="6.5" class="fillB sB s4"/>
<circle cx="400" cy="92" r="6.5" class="fillB sB s4"/>
<circle cx="418" cy="92" r="6.5" class="fillB sB s4"/>
<circle cx="310" cy="110" r="6.5" class="fillB sB s5"/>
<circle cx="328" cy="110" r="6.5" class="fillB sB s5"/>
<circle cx="346" cy="110" r="6.5" class="fillB sB s5"/>
<circle cx="364" cy="110" r="6.5" class="fillB sB s5"/>
<circle cx="382" cy="110" r="6.5" class="fillB sB s5"/>
<circle cx="400" cy="110" r="6.5" class="fillB sB s5"/>
<circle cx="418" cy="110" r="6.5" class="fillB sB s5"/>
<circle cx="310" cy="128" r="6.5" class="fillB sB s6"/>
<circle cx="328" cy="128" r="6.5" class="fillB sB s6"/>
<circle cx="346" cy="128" r="6.5" class="fillB sB s6"/>
<circle cx="364" cy="128" r="6.5" class="fillB sB s6"/>
<circle cx="382" cy="128" r="6.5" class="fillB sB s6"/>
<circle cx="400" cy="128" r="6.5" class="fillB sB s6"/>
<circle cx="418" cy="128" r="6.5" class="fillB sB s6"/>
<circle cx="310" cy="146" r="6.5" class="fillB sB s7"/>
<circle cx="328" cy="146" r="6.5" class="fillB sB s7"/>
<circle cx="346" cy="146" r="6.5" class="fillB sB s7"/>
<circle cx="364" cy="146" r="6.5" class="fillB sB s7"/>
<circle cx="382" cy="146" r="6.5" class="fillB sB s7"/>
<circle cx="400" cy="146" r="6.5" class="fillB sB s7"/>
<circle cx="418" cy="146" r="6.5" class="fillB sB s7"/>
<text x="364" y="186" class="bn s7" text-anchor="middle">প্রতিটির ব্যাসার্ধ 0.5</text>
</svg>
:::

ফলকের আয়তন $=10\times8\times\dfrac{11}{2}=440$ ঘন সেমি।

একটি গুলির আয়তন $=\dfrac43\pi\left(\dfrac12\right)^3=\dfrac43\pi\times\dfrac18=\dfrac{\pi}{6}$ ঘন সেমি।

ধরি, গুলির সংখ্যা $n$। তাহলে

$$\begin{aligned}
n\times\frac{\pi}{6} &= 440 \\
n &= \frac{440\times6}{\pi}=\frac{2640}{\pi} \\
&\approx 840.34
\end{aligned}$$

$840$টি গুলি বানানোর পর যে সামান্য লোহা বাকি থাকে, তা দিয়ে আরেকটি পূর্ণ গুলি হয় না।

**উত্তর:** $840$টি গুলি।
:::
:::

::: warn
কতগুলো *পূর্ণ* বস্তু বানানো যাবে জানতে চাইলে দশমিক অংশ বাদ দাও, আসন্ন মান নিয়ো না। হিসাবে $840.9$ এলেও উত্তর হতো $840$, কারণ $841$তম গুলির জন্য লোহা কম পড়ত।
:::

### একই ভূমি ও উচ্চতায় কোণক, অর্ধগোলক ও সিলিন্ডার

::: example উদাহরণ ৬
একটি সমবৃত্তভূমিক কোণক, একটি অর্ধগোলক ও একটি সিলিন্ডারের উচ্চতা সমান এবং তারা সমান সমান ভূমির ওপর অবস্থিত। দেখাও যে, তাদের আয়তনের অনুপাত $1:2:3$।

::: sol
::: fig চিত্র: তিনটির ভূমির ব্যাসার্ধ $r$ এবং উচ্চতা $h$ সমান
<svg viewBox="0 0 540 236" width="520" class="anim">
<path d="M22.9 114.3 L90 50 L157.1 114.3 A70 20 0 1 1 22.9 114.3 Z" class="fillB sB s1"/>
<path d="M22.9 114.3 A70 20 0 0 1 157.1 114.3" class="dash thin s1"/>
<line x1="90" y1="120" x2="160" y2="120" class="dash s1"/>
<line x1="90" y1="120" x2="90" y2="50" class="dash s1"/>
<circle cx="90" cy="120" r="2.5" class="dot s1"/>
<text x="118" y="131" class="lbl s1" text-anchor="middle">r</text>
<text x="76" y="88" class="lbl s1" text-anchor="middle">h</text>
<text x="90" y="162" class="bn b s1" text-anchor="middle">কোণক</text>
<text x="90" y="182" class="num s1" text-anchor="middle">⅓πr³</text>
<rect x="77" y="192" width="26" height="14" rx="3" class="fillB sB s4"/>
<text x="90" y="224" class="bn s4" text-anchor="middle">১ ভাগ</text>
<path d="M200 120 A70 70 0 0 1 340 120 A70 20 0 0 1 200 120 Z" class="fillC sC s2"/>
<path d="M200 120 A70 20 0 0 1 340 120" class="dash thin s2"/>
<line x1="270" y1="120" x2="340" y2="120" class="dash s2"/>
<line x1="270" y1="120" x2="270" y2="50" class="dash s2"/>
<circle cx="270" cy="120" r="2.5" class="dot s2"/>
<text x="298" y="131" class="lbl s2" text-anchor="middle">r</text>
<text x="256" y="88" class="lbl s2" text-anchor="middle">h</text>
<text x="270" y="162" class="bn b s2" text-anchor="middle">অর্ধগোলক</text>
<text x="270" y="182" class="num s2" text-anchor="middle">⅔πr³</text>
<rect x="242" y="192" width="26" height="14" rx="3" class="fillC sC s5"/>
<rect x="272" y="192" width="26" height="14" rx="3" class="fillC sC s5"/>
<text x="270" y="224" class="bn s5" text-anchor="middle">২ ভাগ</text>
<path d="M380 120 V50 A70 20 0 0 1 520 50 V120 A70 20 0 0 1 380 120 Z" class="fillA sA s3"/>
<path d="M380 50 A70 20 0 0 0 520 50" class="sA s3"/>
<path d="M380 120 A70 20 0 0 1 520 120" class="dash thin s3"/>
<line x1="450" y1="120" x2="520" y2="120" class="dash s3"/>
<line x1="450" y1="120" x2="450" y2="50" class="dash s3"/>
<circle cx="450" cy="120" r="2.5" class="dot s3"/>
<text x="478" y="131" class="lbl s3" text-anchor="middle">r</text>
<text x="436" y="88" class="lbl s3" text-anchor="middle">h</text>
<text x="450" y="162" class="bn b s3" text-anchor="middle">সিলিন্ডার</text>
<text x="450" y="182" class="num s3" text-anchor="middle">πr³</text>
<rect x="407" y="192" width="26" height="14" rx="3" class="fillA sA s6"/>
<rect x="437" y="192" width="26" height="14" rx="3" class="fillA sA s6"/>
<rect x="467" y="192" width="26" height="14" rx="3" class="fillA sA s6"/>
<text x="450" y="224" class="bn s6" text-anchor="middle">৩ ভাগ</text>
</svg>
:::

ধরি, সবার উচ্চতা $h$ একক এবং ভূমির ব্যাসার্ধ $r$ একক। অর্ধগোলকের উচ্চতা তার ব্যাসার্ধের সমান, তাই $h=r$। তিনটির উচ্চতা সমান বলে এই সম্পর্ক কোণক ও সিলিন্ডারেও খাটে।

- কোণকের আয়তন $=\dfrac13\pi r^2h=\dfrac13\pi r^2\cdot r=\dfrac13\pi r^3$ ঘন একক
- অর্ধগোলকের আয়তন $=\dfrac12\times\dfrac43\pi r^3=\dfrac23\pi r^3$ ঘন একক
- সিলিন্ডারের আয়তন $=\pi r^2h=\pi r^2\cdot r=\pi r^3$ ঘন একক

$$\begin{aligned}
\therefore\ \text{আয়তনের অনুপাত} &= \frac13\pi r^3:\frac23\pi r^3:\pi r^3 \\
&= \frac13:\frac23:1 \qquad [\pi r^3 \text{ দিয়ে ভাগ করে}] \\
&= 1:2:3 \qquad [3 \text{ দিয়ে গুণ করে}]
\end{aligned}$$

**(দেখানো হলো)**
:::
:::

::: compare তিনটি ঘনবস্তু পাশাপাশি
| বৈশিষ্ট্য | কোণক | অর্ধগোলক | সিলিন্ডার |
|---|---|---|---|
| সাধারণ আয়তন | $\dfrac13\pi r^2h$ | $\dfrac23\pi r^3$ | $\pi r^2h$ |
| $h=r$ হলে আয়তন | $\dfrac13\pi r^3$ | $\dfrac23\pi r^3$ | $\pi r^3$ |
| বক্রতল | $\pi rl$ | $2\pi r^2$ | $2\pi rh$ |
| $h=r$ হলে বক্রতল | $\sqrt2\,\pi r^2$ | $2\pi r^2$ | $2\pi r^2$ |
:::

::: tip
$1+2=3$, অর্থাৎ এই মাপের কোণক ও অর্ধগোলক মিলে ঠিক সিলিন্ডারটির সমান। আয়তনের সূত্র বের করার সময় ঠিক এটাই ব্যবহার করেছিলে।
:::

### অর্ধশীর্ষকোণ দিয়ে কোণকের সূত্র

১৩.৪ অংশে *অর্ধশীর্ষকোণ* চিনেছ: কোণকের অক্ষ ও হেলানো ধারের মাঝের কোণ। আইসক্রিমের সরু কোনে কোণটি ছোট, চওড়া টোকায় বড়। এই কোণ $\alpha$ জানা থাকলে $r$, $h$, $l$-এর যেকোনো একটি দিয়েই বক্রতল ও আয়তন বের করা যায়।

::: example উদাহরণ ৮
একটি সমবৃত্তভূমিক কোণকের আয়তন $V$, বক্রতলের ক্ষেত্রফল $S$, ভূমির ব্যাসার্ধ $r$, উচ্চতা $h$ এবং অর্ধশীর্ষকোণ $\alpha$। দেখাও যে,

(ক) $S=\dfrac{\pi h^2\tan\alpha}{\cos\alpha}=\dfrac{\pi r^2}{\sin\alpha}$ বর্গ একক

(খ) $V=\dfrac13\pi h^3\tan^2\alpha=\dfrac{\pi r^3}{3\tan\alpha}$ ঘন একক

::: sol
::: fig চিত্র: কোণকের সমকোণী ত্রিভুজ $AOC$, যেখানে $\angle OAC=\alpha$
<svg viewBox="0 0 370 232" width="350" class="anim">
<path d="M60.4 198.7 L150 30 L239.6 198.7" class="s1"/>
<path d="M60.4 198.7 A90 15 0 1 0 239.6 198.7" class="s1"/>
<path d="M150 30 V200 H240 Z" class="fillA thin s2"/>
<path d="M60.4 198.7 A90 15 0 0 1 239.6 198.7" class="dash thin s1"/>
<line x1="150" y1="30" x2="150" y2="200" class="aux thick s2"/>
<line x1="150" y1="200" x2="240" y2="200" class="sC thick s3"/>
<line x1="150" y1="30" x2="240" y2="200" class="hl thick s4"/>
<path d="M150 189 h11 v11" class="thin s3"/>
<path d="M150 72 A42 42 0 0 0 169.7 67.1" class="arc s5"/>
<text x="163" y="90" class="lbl tB s5" text-anchor="middle">α</text>
<text x="150" y="22" class="lbl s1" text-anchor="middle">A</text>
<text x="138" y="205" class="lbl s1" text-anchor="middle">O</text>
<text x="46" y="204" class="lbl s1" text-anchor="middle">B</text>
<text x="254" y="205" class="lbl s1" text-anchor="middle">C</text>
<text x="138" y="127" class="lbl tA s2" text-anchor="middle">h</text>
<text x="190" y="180" class="lbl tC s3" text-anchor="middle">r</text>
<text x="211" y="115" class="lbl tB s4" text-anchor="middle">l</text>
<text x="275" y="70" class="num s6" text-anchor="start">tan α = r/h</text>
<text x="275" y="98" class="num s6" text-anchor="start">sin α = r/l</text>
<text x="275" y="126" class="num s6" text-anchor="start">cos α = h/l</text>
</svg>
:::

চিত্রে উচ্চতা $OA=h$, ভূমির ব্যাসার্ধ $OC=r$, হেলানো উচ্চতা $AC=l$ এবং $\angle OAC=\alpha$। $\triangle AOC$-এ $\angle AOC=90^\circ$, তাই

$$\begin{aligned}
\tan\alpha &= \frac rh &&\Rightarrow\ r=h\tan\alpha,\quad h=\frac{r}{\tan\alpha} \\[6pt]
\cos\alpha &= \frac hl &&\Rightarrow\ l=\frac{h}{\cos\alpha} \\[6pt]
\sin\alpha &= \frac rl &&\Rightarrow\ l=\frac{r}{\sin\alpha}
\end{aligned}$$

**(ক)** বক্রতল $S=\pi rl$।

প্রথমে $r$ ও $l$ দুটিকেই $h$ দিয়ে লিখি:

$$S=\pi\,(h\tan\alpha)\left(\frac{h}{\cos\alpha}\right)=\frac{\pi h^2\tan\alpha}{\cos\alpha}$$

এবার $r$ রেখে শুধু $l$ বদলাই:

$$S=\pi r\cdot\frac{r}{\sin\alpha}=\frac{\pi r^2}{\sin\alpha}$$

$\therefore\ S=\dfrac{\pi h^2\tan\alpha}{\cos\alpha}=\dfrac{\pi r^2}{\sin\alpha}$ বর্গ একক। **(দেখানো হলো)**

**(খ)** আয়তন $V=\dfrac13\pi r^2h$।

$r=h\tan\alpha$ বসিয়ে:

$$V=\frac13\pi\,(h\tan\alpha)^2\,h=\frac13\pi h^3\tan^2\alpha$$

আবার $h=\dfrac{r}{\tan\alpha}$ বসিয়ে:

$$V=\frac13\pi r^2\cdot\frac{r}{\tan\alpha}=\frac{\pi r^3}{3\tan\alpha}$$

$\therefore\ V=\dfrac13\pi h^3\tan^2\alpha=\dfrac{\pi r^3}{3\tan\alpha}$ ঘন একক। **(দেখানো হলো)**
:::
:::

::: tip
$S$ বের করার আরেক পথ: $l=\sqrt{h^2+r^2}=\sqrt{h^2+h^2\tan^2\alpha}=h\sqrt{\sec^2\alpha}=h\sec\alpha$। এখানে $1+\tan^2\alpha=\sec^2\alpha$ ব্যবহার হয়েছে, আর $\alpha$ সূক্ষ্মকোণ বলে $\sec\alpha>0$। ফল একই, তবে $\cos\alpha=\dfrac hl$ থেকে সরাসরি লেখা সহজ।
:::

::: example বাড়তি উদাহরণ: উদাহরণ ৮-এর প্রয়োগ
একটি কোণকের ভূমির ব্যাসার্ধ $3$ সেমি এবং অর্ধশীর্ষকোণ $30^\circ$। বক্রতলের ক্ষেত্রফল ও আয়তন নির্ণয় করো।

::: sol
$r=3$ সেমি, $\alpha=30^\circ$, $\sin30^\circ=\dfrac12$, $\tan30^\circ=\dfrac{1}{\sqrt3}$।

$$\begin{aligned}
S &= \frac{\pi r^2}{\sin\alpha}=\frac{9\pi}{\frac12}=18\pi\approx56.55 \\[4pt]
V &= \frac{\pi r^3}{3\tan\alpha}=\frac{27\pi}{\frac{3}{\sqrt3}}=9\sqrt3\,\pi\approx48.97
\end{aligned}$$

**যাচাই:** $l=\dfrac{r}{\sin30^\circ}=6$ সেমি, $h=\sqrt{6^2-3^2}=3\sqrt3$ সেমি। তাহলে $\pi rl=18\pi$ এবং $\dfrac13\pi r^2h=9\sqrt3\,\pi$; দুটিই মিলে গেল।

**উত্তর:** বক্রতল $56.55$ বর্গ সেমি (প্রায়), আয়তন $48.97$ ঘন সেমি (প্রায়)।
:::
:::

::: warn
$\alpha$ হলো **অর্ধ**শীর্ষকোণ, অর্থাৎ অক্ষের সাথে হেলানো ধারের কোণ। প্রশ্নে পুরো শীর্ষকোণ ($\angle BAC$) দেওয়া থাকলে আগে অর্ধেক করে নাও।
:::
