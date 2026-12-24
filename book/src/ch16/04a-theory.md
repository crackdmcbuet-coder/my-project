## ১৬.৩ সুষম বহুভুজের ক্ষেত্রফল

ত্রিভুজ আর চতুর্ভুজের ক্ষেত্রফল আমরা বের করতে পারি। এবার বাহু পাঁচটি, ছয়টি, এমনকি $n$টি হলেও যেন এক সূত্রে কাজ হয়, সেই পথ বের করব। শর্ত একটাই: বহুভুজটিকে **সুষম** হতে হবে।

### সুষম বহুভুজ কী

::: formula সংজ্ঞা: সুষম বহুভুজ (regular polygon)
যে বহুভুজের **সব বাহু সমান** এবং **সব কোণও সমান**, তাকে সুষম বহুভুজ বলে।

যেমন: সমবাহু ত্রিভুজ $(n=3)$, বর্গ $(n=4)$, সুষম পঞ্চভুজ $(n=5)$, সুষম ষড়ভুজ $(n=6)$।
:::

::: warn
দুটি শর্তই লাগবে। রম্বসের চার বাহু সমান, কিন্তু কোণগুলো সমান না-ও হতে পারে; আয়তের চার কোণ সমান, কিন্তু বাহুগুলো সমান না-ও হতে পারে। তাই রম্বস বা আয়ত হলেই সুষম বহুভুজ হয় না; বর্গ হলে তবেই হয়।
:::

::: concept পিৎজার মতো টুকরো করা
সমান বাহুর একটি পিৎজা ভাবো, যার কিনারা গোল নয়, ছয় কোণা। মাঝখান থেকে প্রতিটি কোণা পর্যন্ত ছুরি চালালে ঠিক ছয়টি একই মাপের ত্রিভুজ পাওয়া যায়। একটি টুকরোর ক্ষেত্রফল জানলে তাকে $6$ দিয়ে গুণ করলেই পুরো পিৎজার ক্ষেত্রফল।

বাহু $n$টি হলে টুকরোও $n$টি।
:::

::: fig চিত্র: কেন্দ্র থেকে শীর্ষবিন্দুগুলো যোগ করলে যত বাহু, তত ত্রিভুজ
<svg viewBox="0 0 560 225" width="520" class="anim">
<polygon points="27.5,151.0 162.5,151.0 95,112" class="fillB s2"/>
<polygon points="27.5,151.0 162.5,151.0 95.0,34.0" pathLength="1" class="draw s1"/>
<line x1="95" y1="112" x2="27.5" y2="151.0" class="aux s2"/>
<line x1="95" y1="112" x2="162.5" y2="151.0" class="aux s2"/>
<line x1="95" y1="112" x2="95.0" y2="34.0" class="aux s2"/>
<circle cx="95" cy="112" r="2.5" class="dot s2"/>
<text x="95.0" y="195.0" class="num s1" text-anchor="middle">n = 3</text>
<text x="95.0" y="215.0" class="bn tA s2" text-anchor="middle">৩টি ত্রিভুজ</text>
<polygon points="224.8,151.2 335.2,151.2 280,96" class="fillB s4"/>
<polygon points="224.8,151.2 335.2,151.2 335.2,40.8 224.8,40.8" pathLength="1" class="draw s3"/>
<line x1="280" y1="96" x2="224.8" y2="151.2" class="aux s4"/>
<line x1="280" y1="96" x2="335.2" y2="151.2" class="aux s4"/>
<line x1="280" y1="96" x2="335.2" y2="40.8" class="aux s4"/>
<line x1="280" y1="96" x2="224.8" y2="40.8" class="aux s4"/>
<circle cx="280" cy="96" r="2.5" class="dot s4"/>
<text x="280.0" y="195.0" class="num s3" text-anchor="middle">n = 4</text>
<text x="280.0" y="215.0" class="bn tA s4" text-anchor="middle">৪টি ত্রিভুজ</text>
<polygon points="426.0,163.5 504.0,163.5 465,96" class="fillB s6"/>
<polygon points="426.0,163.5 504.0,163.5 543.0,96.0 504.0,28.5 426.0,28.5 387.0,96.0" pathLength="1" class="draw s5"/>
<line x1="465" y1="96" x2="426.0" y2="163.5" class="aux s6"/>
<line x1="465" y1="96" x2="504.0" y2="163.5" class="aux s6"/>
<line x1="465" y1="96" x2="543.0" y2="96.0" class="aux s6"/>
<line x1="465" y1="96" x2="504.0" y2="28.5" class="aux s6"/>
<line x1="465" y1="96" x2="426.0" y2="28.5" class="aux s6"/>
<line x1="465" y1="96" x2="387.0" y2="96.0" class="aux s6"/>
<circle cx="465" cy="96" r="2.5" class="dot s6"/>
<text x="465.0" y="195.0" class="num s5" text-anchor="middle">n = 6</text>
<text x="465.0" y="215.0" class="bn tA s6" text-anchor="middle">৬টি ত্রিভুজ</text>
</svg>
:::

টুকরোগুলো কেন সমান? সুষম বহুভুজের **কেন্দ্র** $O$ থেকে সব শীর্ষবিন্দুর দূরত্ব সমান। তাই প্রতিটি টুকরোর দুটি বাহু সমান, অর্থাৎ সেটি **সমদ্বিবাহু**। আবার প্রতিটির ভূমি বহুভুজের একটি বাহু, আর সেগুলোও সমান। তিন বাহু সমান হওয়ায় ত্রিভুজগুলো সর্বসম।

::: formula মূল ধারণা
$$\text{সুষম বহুভুজের ক্ষেত্রফল} = n \times \text{একটি ত্রিভুজক্ষেত্রের ক্ষেত্রফল}$$
:::

### বাহুর দৈর্ঘ্য জানা থাকলে: সূত্র প্রতিষ্ঠা

ধরো, $ABCDEF\cdots$ একটি সুষম বহুভুজ, যার কেন্দ্র $O$, বাহু $n$টি এবং প্রতি বাহুর দৈর্ঘ্য $a$। $\triangle OAB$-এ $ON \perp AB$, উচ্চতা $ON=h$ এবং $\angle OAB=\theta$।

::: fig চিত্র: বহুভুজ থেকে একটি ত্রিভুজ $OAB$ আলাদা করে দেখা
<svg viewBox="0 0 520 245" width="480" class="anim">
<polygon points="84.0,204.7 176.0,204.7 130,125" class="fillB s3"/>
<polygon points="84.0,204.7 176.0,204.7 222.0,125.0 176.0,45.3 84.0,45.3 38.0,125.0" pathLength="1" class="draw s1"/>
<line x1="130" y1="125" x2="84.0" y2="204.7" class="aux s2"/>
<line x1="130" y1="125" x2="176.0" y2="204.7" class="aux s2"/>
<line x1="130" y1="125" x2="222.0" y2="125.0" class="aux s2"/>
<line x1="130" y1="125" x2="176.0" y2="45.3" class="aux s2"/>
<line x1="130" y1="125" x2="84.0" y2="45.3" class="aux s2"/>
<line x1="130" y1="125" x2="38.0" y2="125.0" class="aux s2"/>
<circle cx="130" cy="125" r="2.5" class="dot s2"/>
<text x="77.0" y="221.8" class="lbl s1" text-anchor="middle">A</text>
<text x="183.0" y="221.8" class="lbl s1" text-anchor="middle">B</text>
<text x="236.0" y="130.0" class="lbl s1" text-anchor="middle">C</text>
<text x="183.0" y="38.2" class="lbl s1" text-anchor="middle">D</text>
<text x="77.0" y="38.2" class="lbl s1" text-anchor="middle">E</text>
<text x="24.0" y="130.0" class="lbl s1" text-anchor="middle">F</text>
<text x="147.0" y="118.0" class="lbl s2" text-anchor="middle">O</text>
<line x1="236" y1="165" x2="292" y2="165" class="hl arrow s4"/>
<polygon points="320,212 480,212 400,73.4" class="fillB s4"/>
<line x1="400" y1="73.4" x2="400" y2="212" class="dash aux s5"/>
<path d="M400 201 h11 v11" class="thin s5"/>
<path d="M 346.0 212.0 A 26 26 0 0 0 333.0 189.5" class="arc s6"/>
<path d="M 467.0 189.5 A 26 26 0 0 0 454.0 212.0" class="arc s6"/>
<text x="400.0" y="64.4" class="lbl s4" text-anchor="middle">O</text>
<text x="307.0" y="217.0" class="lbl s4" text-anchor="middle">A</text>
<text x="493.0" y="217.0" class="lbl s4" text-anchor="middle">B</text>
<text x="400.0" y="229.0" class="lbl s5" text-anchor="middle">N</text>
<text x="408.0" y="150.0" class="lbl tA s5" text-anchor="start">h</text>
<text x="353.2" y="198.6" class="lbl tB s6" text-anchor="middle">θ</text>
<text x="446.8" y="198.6" class="lbl tB s6" text-anchor="middle">θ</text>
<text x="360.0" y="229.0" class="num s5" text-anchor="middle">a/2</text>
<text x="440.0" y="229.0" class="num s5" text-anchor="middle">a/2</text>
</svg>
:::

**ধাপ ১: $\theta$ নির্ণয়।** $\triangle OAB$ সমদ্বিবাহু, তাই $\angle OAB=\angle OBA=\theta$। প্রতিটি শীর্ষে পাশাপাশি দুটি ত্রিভুজের একটি করে $\theta$ কোণ বসে, তাই বহুভুজের প্রতিটি শীর্ষকোণ $2\theta$।

এখন $n$টি ত্রিভুজের সব কোণের সমষ্টি দুইভাবে গোনা যায়:

- প্রতি ত্রিভুজে $180^\circ$, তাই মোট $n\times180^\circ$।
- $n$টি শীর্ষে মোট $n\times2\theta$, আর কেন্দ্র $O$-এর চারদিকে মোট $360^\circ$।

$$\begin{aligned}
n\cdot 2\theta + 360^\circ &= n\cdot180^\circ \\
2n\theta &= n\cdot180^\circ-360^\circ \\
\theta &= \frac{n\cdot180^\circ}{2n}-\frac{360^\circ}{2n} \\
\therefore\ \theta &= 90^\circ-\frac{180^\circ}{n}
\end{aligned}$$

::: tip পাঠ্যবইয়ের «সমকোণ» লেখাটি যেভাবে পড়বে
পাঠ্যবইয়ে একই হিসাব সমকোণের এককে করা: $1$ সমকোণ $=90^\circ$, তাই $360^\circ=4$ সমকোণ এবং $n\cdot180^\circ=2n$ সমকোণ। সেখানে «$(2\theta n+4)$ সমকোণ» লেখা থাকলে বুঝবে, $2\theta n$ কোণটির সাথে $4$ সমকোণ যোগ করা হয়েছে। দুই রকম একক না মিশিয়ে সবকিছু ডিগ্রিতে লিখলে ভুলের ভয় থাকে না।
:::

**ধাপ ২: উচ্চতা $h$ নির্ণয়।** সমদ্বিবাহু ত্রিভুজের শীর্ষ থেকে আঁকা লম্ব ভূমিকে সমদ্বিখণ্ডিত করে, তাই $AN=\dfrac a2$। সমকোণী $\triangle OAN$ থেকে

$$\tan\theta=\frac{ON}{AN}=\frac{h}{\frac a2}=\frac{2h}{a}
\qquad\therefore\ h=\frac a2\tan\theta$$

**ধাপ ৩: একটি ত্রিভুজের ক্ষেত্রফল।**

$$\begin{aligned}
\triangle OAB \text{ এর ক্ষেত্রফল} &= \frac12\times a\times h \\
&= \frac12\times a\times\frac a2\tan\theta \\
&= \frac{a^2}{4}\tan\left(90^\circ-\frac{180^\circ}{n}\right) \\
&= \frac{a^2}{4}\cot\frac{180^\circ}{n} \qquad [\because \tan(90^\circ-A)=\cot A]
\end{aligned}$$

**ধাপ ৪:** এমন ত্রিভুজ $n$টি, তাই $n$ দিয়ে গুণ করলেই সূত্র।

::: formula সূত্র ১: বাহুর দৈর্ঘ্য $a$ জানা থাকলে
$n$ সংখ্যক সমান বাহুবিশিষ্ট সুষম বহুভুজের প্রতি বাহুর দৈর্ঘ্য $a$ হলে $(n\ge3)$,
$$\text{ক্ষেত্রফল}=\frac{na^2}{4}\cot\frac{180^\circ}{n}$$
:::

### কেন্দ্র থেকে শীর্ষের দূরত্ব জানা থাকলে

অনেক প্রশ্নে বাহু নয়, কেন্দ্র থেকে কৌণিক বিন্দুর (শীর্ষের) দূরত্ব $r$ দেওয়া থাকে। তখন বাহু বের করার দরকার নেই। কেন্দ্রের $360^\circ$ কোণ $n$টি সমান ভাগ হয়, তাই প্রতিটি ত্রিভুজে দুটি বাহু $r$, $r$ এবং তাদের **অন্তর্ভুক্ত কোণ** $\dfrac{360^\circ}{n}$।

::: fig চিত্র: দুই বাহু $r$ ও অন্তর্ভুক্ত কোণ $\dfrac{360^\circ}{n}$
<svg viewBox="0 0 280 220" width="240">
<polygon points="60,190 220,190 140,79.9" class="fillC"/>
<line x1="140" y1="79.9" x2="60" y2="190" class="aux thick"/>
<line x1="140" y1="79.9" x2="220" y2="190" class="aux thick"/>
<path d="M 125.9 99.3 A 24 24 0 0 0 154.1 99.3" class="arc"/>
<text x="140.0" y="71.9" class="lbl" text-anchor="middle">O</text>
<text x="47.0" y="196.0" class="lbl" text-anchor="middle">A</text>
<text x="233.0" y="196.0" class="lbl" text-anchor="middle">B</text>
<text x="88.0" y="132.0" class="lbl tA" text-anchor="end">r</text>
<text x="192.0" y="132.0" class="lbl tA" text-anchor="start">r</text>
<text x="140.0" y="123.9" class="num tB" text-anchor="middle">360°/n</text>
<text x="140.0" y="208.0" class="lbl" text-anchor="middle">a</text>
</svg>
:::

দুই বাহু ও অন্তর্ভুক্ত কোণের সূত্র $\dfrac12 bc\sin A$ থেকে একটি ত্রিভুজের ক্ষেত্রফল $\dfrac12\cdot r\cdot r\cdot\sin\dfrac{360^\circ}{n}$।

::: formula সূত্র ২: কেন্দ্র থেকে শীর্ষের দূরত্ব $r$ জানা থাকলে
$$\text{ক্ষেত্রফল}=n\times\frac12r^2\sin\frac{360^\circ}{n}$$
:::

::: compare কোন সূত্র কখন
| বিষয় | সূত্র ১ | সূত্র ২ |
|---|---|---|
| প্রশ্নে দেওয়া থাকে | বাহুর দৈর্ঘ্য $a$ | কেন্দ্র থেকে শীর্ষের দূরত্ব $r$ |
| ক্ষেত্রফল | $\dfrac{na^2}{4}\cot\dfrac{180^\circ}{n}$ | $\dfrac{n r^2}{2}\sin\dfrac{360^\circ}{n}$ |
| কোণ | $180^\circ$ কে $n$ দিয়ে ভাগ | $360^\circ$ কে $n$ দিয়ে ভাগ |
:::

### পরিচিত আকৃতিতে সূত্র মিলিয়ে দেখা

নতুন সূত্র ঠিক আছে কি না, জানা আকৃতিতে বসিয়ে পরীক্ষা করা যায়:

| $n$ | আকৃতি | $\cot\dfrac{180^\circ}{n}$ | বাহু $a$ হলে ক্ষেত্রফল | কেন্দ্র-শীর্ষ দূরত্ব $r$ হলে ক্ষেত্রফল |
|---|---|---|---|---|
| $3$ | সমবাহু ত্রিভুজ | $\cot60^\circ=\dfrac1{\sqrt3}$ | $\dfrac{3a^2}{4}\cdot\dfrac1{\sqrt3}=\dfrac{\sqrt3}{4}a^2$ | $\dfrac{3\sqrt3}{4}r^2$ |
| $4$ | বর্গ | $\cot45^\circ=1$ | $\dfrac{4a^2}{4}\cdot1=a^2$ | $2r^2$ |
| $6$ | সুষম ষড়ভুজ | $\cot30^\circ=\sqrt3$ | $\dfrac{6a^2}{4}\cdot\sqrt3=\dfrac{3\sqrt3}{2}a^2$ | $\dfrac{3\sqrt3}{2}r^2$ |

প্রথম দুই সারিতে আগের জানা সূত্রই ফিরে এসেছে: সমবাহু ত্রিভুজের $\dfrac{\sqrt3}{4}a^2$ আর বর্গের $a^2$।

::: tip ষড়ভুজের বিশেষ সুবিধা
$n=6$ হলে $\theta=90^\circ-30^\circ=60^\circ$, তাই ছয়টি ত্রিভুজই **সমবাহু**। ফলে সুষম ষড়ভুজে কেন্দ্র থেকে শীর্ষের দূরত্ব আর বাহুর দৈর্ঘ্য **সমান** $(r=a)$। অন্য কোনো সুষম বহুভুজে এটি হয় না।
:::

::: steps সুষম বহুভুজের ক্ষেত্রফল নির্ণয়ের ধাপ
1. **$n$ লেখো:** পঞ্চভুজ $5$, ষড়ভুজ $6$, অষ্টভুজ $8$।
2. **কী দেওয়া আছে দেখো:** বাহু $a$, নাকি কেন্দ্র থেকে শীর্ষের দূরত্ব $r$।
3. **সূত্র বাছো:** $a$ থাকলে সূত্র ১, $r$ থাকলে সূত্র ২।
4. **মান বসাও:** পরিচিত কোণ হলে সঠিক মান, না হলে ক্যালকুলেটর; শেষে বর্গ একক ও প্রয়োজনে «প্রায়» লেখো।
:::

::: warn
- ক্যালকুলেটর যেন **ডিগ্রি (D)** মোডে থাকে।
- বেশির ভাগ ক্যালকুলেটরে $\cot$ বোতাম নেই; $\cot36^\circ=\dfrac1{\tan36^\circ}$ হিসেবে চাপো। $\tan^{-1}$ বোতামটি $\cot$ নয়, সেটি কোণ বের করে।
- সূত্র ১-এ $180^\circ$, সূত্র ২-এ $360^\circ$; এ দুটি অদলবদল কোরো না।
:::
