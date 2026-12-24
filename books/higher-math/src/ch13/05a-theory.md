## ১৩.৫ গোলক ও আরও উদাহরণ

### গোলক কীভাবে তৈরি হয়

::: concept ঘুরন্ত পয়সা থেকে বল
টেবিলের ওপর একটি পয়সা খাড়া করে জোরে ঘোরাও। চ্যাপ্টা পয়সাটিকে তখন একটি বলের মতো দেখায়। ঠিক এভাবেই একটি অর্ধবৃত্তকে তার ব্যাসের চারদিকে ঘোরালে *গোলক* তৈরি হয়। সমকোণী ত্রিভুজ ঘুরিয়ে যেমন কোণক পেয়েছিলে, এখানে ত্রিভুজের জায়গায় শুধু অর্ধবৃত্ত।
:::

::: formula গোলক (Sphere)
একটি অর্ধবৃত্ত ক্ষেত্রকে তার ব্যাসকে অক্ষ ধরে একবার সম্পূর্ণ ঘোরালে যে ঘনবস্তু উৎপন্ন হয়, তা **গোলক**।

- অর্ধবৃত্তের কেন্দ্রই **গোলকের কেন্দ্র**, আর অর্ধবৃত্তের ব্যাসার্ধই **গোলকের ব্যাসার্ধ**।
- ঘোরার সময় অর্ধবৃত্তের চাপটি যে তল তৈরি করে, তা **গোলকের তল**। এই তলের প্রতিটি বিন্দু কেন্দ্র থেকে সমান দূরে।
:::

::: fig চিত্র: ব্যাস $AC$-এর চারদিকে অর্ধবৃত্ত ঘুরে গোলক তৈরি করছে
<svg viewBox="0 0 570 242" width="540" class="anim">
<path d="M95 30 A80 80 0 0 1 95 190 Z" class="fillA sA s1"/>
<line x1="95" y1="16" x2="95" y2="204" class="dash s1"/>
<circle cx="95" cy="110" r="2.5" class="dot s1"/>
<text x="83" y="115" class="lbl s1" text-anchor="middle">O</text>
<text x="83" y="34" class="lbl s1" text-anchor="middle">A</text>
<text x="83" y="196" class="lbl s1" text-anchor="middle">C</text>
<text x="121" y="148" class="bn s1" text-anchor="middle">অর্ধবৃত্ত</text>
<line x1="285" y1="7" x2="285" y2="204" class="dash s2"/>
<path d="M285 30 A80 80 0 0 1 285 190" class="aux s3"/>
<path d="M285 30 A62 80 0 0 1 285 190" class="aux s4"/>
<path d="M285 30 A40 80 0 0 1 285 190" class="aux s5"/>
<path d="M285 30 A14 80 0 0 1 285 190" class="aux s6"/>
<path d="M285 30 A80 80 0 0 0 285 190" class="dash s7"/>
<path d="M263 13 A22 6 0 0 0 307 13" class="hl arrow s2"/>
<circle cx="285" cy="110" r="2.5" class="dot s2"/>
<text x="273" y="115" class="lbl s2" text-anchor="middle">O</text>
<text x="271" y="46" class="lbl s2" text-anchor="middle">A</text>
<text x="271" y="184" class="lbl s2" text-anchor="middle">C</text>
<circle cx="475" cy="110" r="80" class="fillA s8"/>
<path d="M395 110 A80 16 0 0 1 555 110" class="dash thin s8"/>
<path d="M395 110 A80 16 0 0 0 555 110" class="thin s8"/>
<ellipse cx="475" cy="110" rx="34" ry="80" class="aux thin s8"><animate attributeName="rx" values="80;0;80" dur="6s" repeatCount="indefinite"/></ellipse>
<line x1="475" y1="30" x2="475" y2="190" class="dash s8"/>
<circle cx="475" cy="110" r="2.5" class="dot s8"/>
<text x="463" y="106" class="lbl s8" text-anchor="middle">O</text>
<text x="475" y="23" class="lbl s8" text-anchor="middle">A</text>
<text x="475" y="207" class="lbl s8" text-anchor="middle">C</text>
<text x="95" y="232" class="bn b s1" text-anchor="middle">১. অক্ষ AC</text>
<text x="285" y="232" class="bn b s2" text-anchor="middle">২. ঘোরানো</text>
<text x="475" y="232" class="bn b s8" text-anchor="middle">৩. গোলক</text>
<line x1="180" y1="110" x2="198" y2="110" class="hl arrow s2"/>
<line x1="368" y1="110" x2="386" y2="110" class="hl arrow s8"/>
</svg>
:::

### সমতল দিয়ে গোলক কাটলে কী পাওয়া যায়

একটি কমলা ছুরি দিয়ে সোজা কাটো। যেখানেই কাটো, কাটা মুখটি সব সময় গোল। মাঝ বরাবর কাটলে বৃত্তটি সবচেয়ে বড়, আর মাঝখান থেকে যত দূরে কাটবে বৃত্তটি তত ছোট। কত ছোট, তা পিথাগোরাসের উপপাদ্য থেকেই বের করা যায়।

::: fig চিত্র: কেন্দ্র $O$ থেকে $h$ দূরত্বে সমতল গোলকটিকে $QBR$ বৃত্তে ছেদ করেছে
<svg viewBox="0 0 500 282" width="480" class="anim">
<circle cx="150" cy="150" r="110" class="fillA s1"/>
<path d="M150 42.2 L142.3 44.5 L134.7 48 L127.3 52.5 L120.1 58.2 L113.2 64.8 L106.7 72.4 L100.7 80.8 L95.3 90 L90.5 99.9 L86.3 110.3 L82.8 121.1 L80 132.2 L78 143.6 L76.8 155 L76.4 166.3 L76.8 177.5 L78 188.4 L80 198.9 L82.8 208.8 L86.3 218 L90.5 226.6 L95.3 234.3 L100.7 241 L106.7 246.8 L113.2 251.5 L120.1 255.1 L127.3 257.6 L134.7 258.8 L142.3 258.9 L150 257.8" class="thin s1"/>
<line x1="150" y1="42.2" x2="150" y2="257.8" class="dash s1"/>
<circle cx="150" cy="150" r="2.5" class="dot s1"/>
<text x="163" y="155" class="lbl s1" text-anchor="middle">O</text>
<text x="150" y="33" class="lbl s1" text-anchor="middle">A</text>
<text x="150" y="277" class="lbl s1" text-anchor="middle">C</text>
<ellipse cx="150" cy="85.3" rx="88" ry="17.6" class="fillB sB s2"/>
<text x="48" y="87.3" class="lbl s2" text-anchor="middle">Q</text>
<text x="252" y="87.3" class="lbl s2" text-anchor="middle">R</text>
<circle cx="150" cy="85.3" r="2.5" class="dot s3"/>
<text x="162" y="90.3" class="lbl s3" text-anchor="middle">P</text>
<line x1="150" y1="85.3" x2="150" y2="150" class="aux thick s3"/>
<text x="162" y="127.7" class="lbl tA s3" text-anchor="middle">h</text>
<line x1="150" y1="85.3" x2="91.1" y2="98.4" class="thick sC s4"/>
<circle cx="91.1" cy="98.4" r="2.5" class="dot s4"/>
<text x="69.1" y="111.4" class="lbl s4" text-anchor="middle">B</text>
<line x1="150" y1="150" x2="91.1" y2="98.4" class="hl thick s5"/>
<text x="112.6" y="138.2" class="lbl tB s5" text-anchor="middle">r</text>
<path d="M139.3 87.7 l0 11 L150 96.3" class="thin s4"/>
<path d="M440 206 L440 126.8 L334.4 126.8 Z" class="fillC s6"/>
<line x1="440" y1="206" x2="440" y2="126.8" class="aux thick s6"/>
<line x1="440" y1="126.8" x2="334.4" y2="126.8" class="thick sC s6"/>
<line x1="440" y1="206" x2="334.4" y2="126.8" class="hl thick s6"/>
<path d="M429 126.8 v11 h11" class="thin s6"/>
<text x="453" y="212" class="lbl s6" text-anchor="middle">O</text>
<text x="453" y="126.8" class="lbl s6" text-anchor="middle">P</text>
<text x="322.4" y="128.8" class="lbl s6" text-anchor="middle">B</text>
<text x="453" y="171.4" class="lbl tA s6" text-anchor="middle">h</text>
<text x="377.2" y="186.4" class="lbl tB s6" text-anchor="middle">r</text>
<text x="387.2" y="114.8" class="num tC s6" text-anchor="middle">√(r² − h²)</text>
<text x="387.2" y="240" class="bn s6" text-anchor="middle">ত্রিভুজ OPB (আসল আকার)</text>
</svg>
:::

ধরো, $CQAR$ গোলকের কেন্দ্র $O$ এবং ব্যাসার্ধ $OA=OB=OC=r$। কেন্দ্র থেকে $h$ দূরত্বে $OA$-এর ওপর $P$ একটি বিন্দু। $P$ দিয়ে $OA$-এর সাথে লম্ব একটি সমতল গোলকটিকে $QBR$ বৃত্তে ছেদ করেছে। $P$ এই বৃত্তের কেন্দ্র, আর $PB$ তার ব্যাসার্ধ।

$OP$ রেখাটি ছেদক সমতলের ওপর লম্ব, আর $PB$ ঐ সমতলেই আছে। তাই $\angle OPB=90^\circ$ এবং $OB$ অতিভুজ।

$$\begin{aligned}
OB^2 &= OP^2+PB^2 \\
\therefore\ PB^2 &= OB^2-OP^2 = r^2-h^2 \\
\therefore\ PB &= \sqrt{r^2-h^2}
\end{aligned}$$

$B$ বৃত্তটির যেকোনো বিন্দু হলেও $PB$-এর মান একই থাকে। এ কারণেই ছেদটি একটি বৃত্ত।

::: cards দূরত্ব $h$ বদলালে ছেদ কেমন হয়
- **$h=0$**
  সমতলটি কেন্দ্র দিয়ে যায়। ছেদবৃত্তের ব্যাসার্ধ $r$, অর্থাৎ সবচেয়ে বড় বৃত্ত।
- **$0<h<r$**
  ছেদবৃত্তের ব্যাসার্ধ $\sqrt{r^2-h^2}$, যা $r$-এর চেয়ে ছোট।
- **$h=r$**
  ব্যাসার্ধ $0$। সমতলটি গোলককে শুধু একটি বিন্দুতে ছোঁয়।
- **$h>r$**
  সমতলটি গোলকের বাইরে। কোনো ছেদ নেই।
:::

### গোলকের সূত্র

::: formula গোলকের তিনটি সূত্র
গোলকের ব্যাসার্ধ $r$ একক হলে,

- **(ক)** পৃষ্ঠতলের ক্ষেত্রফল $=4\pi r^2$ বর্গ একক
- **(খ)** আয়তন $=\dfrac43\pi r^3$ ঘন একক
- **(গ)** কেন্দ্র থেকে $h$ উচ্চতায় $(h<r)$ তলচ্ছেদে উৎপন্ন বৃত্তের ব্যাসার্ধ $=\sqrt{r^2-h^2}$ একক
:::

::: formula মনে করে নাও: সমবৃত্তভূমিক সিলিন্ডার
ভূমির ব্যাসার্ধ $r$ ও উচ্চতা $h$ হলে আয়তন $=\pi r^2h$ এবং বক্রতলের ক্ষেত্রফল $=2\pi rh$। এই অধ্যায়ে সিলিন্ডারের সংজ্ঞা আলাদা করে নেই, কিন্তু উদাহরণ ও অনুশীলনীতে সূত্র দুটি লাগে।
:::

#### আয়তন কেন $\dfrac43\pi r^3$

$r$ ব্যাসার্ধের একটি অর্ধগোলক নাও। পাশে $r$ ব্যাসার্ধ ও $r$ উচ্চতার একটি সিলিন্ডার নাও, যার ভেতর থেকে একটি উল্টানো কোণক ফেলে দেওয়া হয়েছে। কোণকটির শীর্ষ নিচের তলের কেন্দ্রে, আর ভূমি ওপরের তল।

::: fig চিত্র: একই উচ্চতা $x$-এ দুটি ঘনবস্তুর কাটা অংশের ক্ষেত্রফল সমান
<svg viewBox="0 0 530 250" width="500" class="anim">
<path d="M20 165 A95 95 0 0 1 210 165" class="s1"/>
<path d="M20 165 A95 30.4 0 0 1 210 165" class="dash thin s1"/>
<path d="M20 165 A95 30.4 0 0 0 210 165" class="s1"/>
<ellipse cx="115" cy="111" rx="76" ry="24.3" class="fillB sB s3"/>
<line x1="115" y1="111" x2="115" y2="165" class="aux s2"/>
<text x="126" y="155" class="lbl tA s2" text-anchor="middle">x</text>
<line x1="115" y1="165" x2="39" y2="111" class="hl s2"/>
<text x="89" y="160" class="lbl tB s2" text-anchor="middle">r</text>
<circle cx="115" cy="165" r="2.5" class="dot s1"/>
<circle cx="115" cy="111" r="2" class="dot s2"/>
<text x="115" y="218" class="bn b s1" text-anchor="middle">অর্ধগোলক</text>
<text x="115" y="239" class="bn tB s3" text-anchor="middle">চাকতি: π(r² − x²)</text>
<line x1="290" y1="165" x2="290" y2="75" class="s1"/>
<line x1="480" y1="165" x2="480" y2="75" class="s1"/>
<ellipse cx="385" cy="75" rx="95" ry="30.4" class="s1"/>
<path d="M290 165 A95 30.4 0 0 1 480 165" class="dash thin s1"/>
<path d="M290 165 A95 30.4 0 0 0 480 165" class="s1"/>
<line x1="290" y1="75" x2="385" y2="165" class="dash s1"/>
<line x1="480" y1="75" x2="385" y2="165" class="dash s1"/>
<ellipse cx="385" cy="111" rx="95" ry="30.4" class="fillB sB s3"/>
<ellipse cx="385" cy="111" rx="57" ry="18.2" class="fillW sB s3"/>
<line x1="385" y1="111" x2="385" y2="165" class="aux s2"/>
<line x1="276" y1="165" x2="276" y2="111" class="aux arrow2 s2"/>
<text x="264" y="142" class="lbl tA s2" text-anchor="middle">x</text>
<line x1="385" y1="111" x2="442" y2="111" class="aux s2"/>
<text x="411" y="123" class="lbl tA s2" text-anchor="middle">x</text>
<line x1="494" y1="165" x2="494" y2="75" class="thin arrow2 s1"/>
<text x="506" y="125" class="lbl s1" text-anchor="middle">r</text>
<text x="385" y="218" class="bn b s1" text-anchor="middle">সিলিন্ডার − কোণক</text>
<text x="385" y="239" class="bn tB s3" text-anchor="middle">আংটি: πr² − πx²</text>
<text x="236" y="115" class="num big b s4" text-anchor="middle">=</text>
</svg>
:::

- অর্ধগোলকে $x$ উচ্চতার চাকতির ব্যাসার্ধ $\sqrt{r^2-x^2}$, তাই ক্ষেত্রফল $\pi(r^2-x^2)$।
- কোণকটির উচ্চতা ও ভূমির ব্যাসার্ধ সমান। তাই শীর্ষ থেকে $x$ উচ্চতায় তার ব্যাসার্ধও $x$। সিলিন্ডার থেকে এটুকু বাদ গেলে আংটির ক্ষেত্রফল $\pi r^2-\pi x^2$।

প্রতিটি উচ্চতায় দুটি ক্ষেত্রফল সমান, তাই দুটি ঘনবস্তুর আয়তনও সমান।

$$\begin{aligned}
\text{অর্ধগোলকের আয়তন} &= \text{সিলিন্ডার}-\text{কোণক} \\
&= \pi r^2\cdot r-\frac13\pi r^2\cdot r \\
&= \frac23\pi r^3
\end{aligned}$$

$\therefore$ সম্পূর্ণ গোলকের আয়তন $=2\times\dfrac23\pi r^3=\dfrac43\pi r^3$।

#### পৃষ্ঠতল কেন $4\pi r^2$

::: fig চিত্র: গোলককে কেন্দ্রে শীর্ষবিন্দু রেখে অসংখ্য সরু পিরামিডে ভাগ করা
<svg viewBox="0 0 430 228" width="400" class="anim">
<circle cx="130" cy="120" r="95" class="fillA s1"/>
<circle cx="130" cy="120" r="2.5" class="dot s1"/>
<text x="118" y="134" class="lbl s1" text-anchor="middle">O</text>
<path d="M35 120 A95 19 0 0 0 225 120" class="thin s1"/>
<path d="M35 120 A95 19 0 0 1 225 120" class="dash thin s1"/>
<path d="M161.4 91.9 L186.1 88.8 L174.2 62.9 L154.7 65.3 Z" class="fillB sB s2"/>
<line x1="130" y1="120" x2="161.4" y2="91.9" class="aux thin s3"/>
<line x1="130" y1="120" x2="186.1" y2="88.8" class="aux thin s3"/>
<line x1="130" y1="120" x2="174.2" y2="62.9" class="aux thin s3"/>
<line x1="130" y1="120" x2="154.7" y2="65.3" class="aux thin s3"/>
<text x="167.1" y="117.4" class="lbl tA s3" text-anchor="middle">r</text>
<line x1="236" y1="58" x2="192.1" y2="75.8" class="hl arrow s2"/>
<text x="242" y="56" class="bn tB s2" text-anchor="start">ভূমি: তলের ছোট টুকরো</text>
<text x="242" y="100" class="bn s3" text-anchor="start">শীর্ষ: কেন্দ্র O</text>
<text x="242" y="126" class="bn tA s3" text-anchor="start">উচ্চতা ≈ r</text>
<text x="242" y="152" class="bn b s4" text-anchor="start">আয়তন ≈ ⅓ × ভূমি × r</text>
</svg>
:::

গোলকের তলকে খুব ছোট ছোট টুকরোয় ভাগ করে প্রতিটি টুকরোকে কেন্দ্রের সাথে যোগ করো। প্রতিটি অংশ প্রায় একটি পিরামিড, যার উচ্চতা $r$। টুকরো যত ছোট, হিসাব তত নিখুঁত। সব পিরামিডের ভূমি মিলে হয় পুরো পৃষ্ঠতল $S$। তাই

$$\begin{aligned}
\frac13\,S\,r &= \frac43\pi r^3 \\
\therefore\ S &= \frac43\pi r^3\times\frac3r = 4\pi r^2
\end{aligned}$$

::: cards গোলক থেকে পাওয়া আরও দুটি ঘনবস্তু
- **নিরেট অর্ধগোলক**
  আয়তন $\dfrac23\pi r^3$, বক্রতল $2\pi r^2$, আর সমতল মুখটি $(\pi r^2)$ ধরলে সমগ্রতল $3\pi r^2$।
- **ফাঁপা গোলক**
  বাইরের ব্যাসার্ধ $R$ ও ভেতরের ব্যাসার্ধ $r$ হলে উপাদানের আয়তন $\dfrac43\pi(R^3-r^3)$, আর পুরুত্ব $R-r$।
:::

::: warn
- প্রশ্নে **ব্যাস** দেওয়া থাকলে আগে অর্ধেক করে ব্যাসার্ধ বের করো। ব্যাসকে $r$ ধরে বসালে আয়তন $8$ গুণ বড় হয়ে যায়।
- ফাঁপা গোলকে $R^3-r^3$ লাগবে, $(R-r)^3$ নয়।
- $4\pi r^2$ ক্ষেত্রফল (বর্গ একক), $\dfrac43\pi r^3$ আয়তন (ঘন একক)। একক দেখেই সূত্র ঠিক হয়েছে কি না বোঝা যায়।
:::

::: tip
ব্যাসার্ধ $k$ গুণ হলে গোলকের পৃষ্ঠতল $k^2$ গুণ এবং আয়তন $k^3$ গুণ হয়। যেমন ব্যাসার্ধ দ্বিগুণ করলে পৃষ্ঠতল $4$ গুণ, আয়তন $8$ গুণ।
:::

::: example বাড়তি উদাহরণ: তিনটি সূত্র একসাথে
$10$ সেমি ব্যাসার্ধের একটি গোলকের পৃষ্ঠতলের ক্ষেত্রফল ও আয়তন নির্ণয় করো। কেন্দ্র থেকে $6$ সেমি দূরে একটি সমতল গোলকটিকে ছেদ করলে উৎপন্ন বৃত্তের ক্ষেত্রফল কত?

::: sol
এখানে $r=10$ সেমি, $h=6$ সেমি।

পৃষ্ঠতলের ক্ষেত্রফল $=4\pi r^2=4\pi\times10^2=400\pi\approx1256.64$ বর্গ সেমি।

আয়তন $=\dfrac43\pi r^3=\dfrac43\pi\times10^3=\dfrac{4000}{3}\pi\approx4188.79$ ঘন সেমি।

ছেদবৃত্তের ব্যাসার্ধ $=\sqrt{r^2-h^2}=\sqrt{100-36}=\sqrt{64}=8$ সেমি।

ছেদবৃত্তের ক্ষেত্রফল $=\pi\times8^2=64\pi\approx201.06$ বর্গ সেমি।

**উত্তর:** পৃষ্ঠতল $1256.64$ বর্গ সেমি (প্রায়), আয়তন $4188.79$ ঘন সেমি (প্রায়), ছেদবৃত্তের ক্ষেত্রফল $201.06$ বর্গ সেমি (প্রায়)।
:::
:::

::: example বাড়তি উদাহরণ: পৃষ্ঠতল থেকে আয়তন
একটি গোলকের পৃষ্ঠতলের ক্ষেত্রফল $100\pi$ বর্গ সেমি। গোলকটির আয়তন কত?

::: sol
ধরি, ব্যাসার্ধ $r$ সেমি। তাহলে

$$\begin{aligned}
4\pi r^2 &= 100\pi \\
r^2 &= 25 \\
r &= 5 \qquad [\because r>0]
\end{aligned}$$

$\therefore$ আয়তন $=\dfrac43\pi\times5^3=\dfrac{500}{3}\pi\approx523.60$ ঘন সেমি।

**উত্তর:** $523.60$ ঘন সেমি (প্রায়)।
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৯৮)
একটি খেলনা বল বা ফুটবল নিয়ে তার ব্যাসার্ধ ও আয়তন নির্ণয় করো।

::: sol
বলের কেন্দ্রে স্কেল পৌঁছায় না, তাই ব্যাসার্ধ সরাসরি মাপা যায় না। নিচের দুটি উপায়ের যেকোনো একটি নাও। এখানে মাপগুলো নমুনা; তুমি নিজের বলের মাপ বসাবে।

**উপায় ১: ফুটবল, সুতা দিয়ে পরিধি মেপে**

বলের ঠিক মাঝ বরাবর একবার সুতা জড়িয়ে সুতার দৈর্ঘ্য মাপো। ধরি, পাওয়া গেল $70$ সেমি। এটি বলের সবচেয়ে বড় বৃত্তের পরিধি।

$$\begin{aligned}
2\pi r &= 70 \\
r &= \frac{35}{\pi} \approx 11.14 \text{ সেমি}
\end{aligned}$$

$$\begin{aligned}
\text{আয়তন} &= \frac43\pi r^3=\frac43\pi\left(\frac{35}{\pi}\right)^3 \\
&= \frac{4\times35^3}{3\pi^2}=\frac{171500}{3\pi^2} \\
&\approx 5792 \text{ ঘন সেমি}
\end{aligned}$$

**উপায় ২: খেলনা বল, দুটি বইয়ের মাঝে রেখে**

বলটিকে টেবিলে রেখে দুই পাশে দুটি বই খাড়া ও সমান্তরাল করে বলের গায়ে লাগাও। বই দুটির মাঝের দূরত্বই বলের ব্যাস। ধরি, ব্যাস $6$ সেমি।

ব্যাসার্ধ $r=\dfrac62=3$ সেমি।

আয়তন $=\dfrac43\pi\times3^3=36\pi\approx113.10$ ঘন সেমি।

**উত্তর:** নমুনা মাপে ফুটবলের ব্যাসার্ধ $11.14$ সেমি ও আয়তন $5792$ ঘন সেমি (প্রায়); খেলনা বলের ব্যাসার্ধ $3$ সেমি ও আয়তন $113.10$ ঘন সেমি (প্রায়)।
:::
:::

::: tip
সুতা মাঝ বরাবর না গেলে পরিধি কম আসে। তাই তিনবার আলাদা জায়গায় মেপে সবচেয়ে বড় মাপটি নাও।
:::
