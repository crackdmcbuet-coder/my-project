### প্রতিজ্ঞা ৩: রেডিয়ান একটি ধ্রুব কোণ

::: formula প্রতিজ্ঞা ৩
রেডিয়ান একটি ধ্রুব কোণ; বৃত্ত যা-ই হোক, এর মান বদলায় না:

$$1 \text{ রেডিয়ান} = \frac{2}{\pi} \text{ সমকোণ}$$
:::

::: fig চিত্র: $\angle POB=1$ রেডিয়ান, $OA\perp OB$
<svg viewBox="0 0 320 250" width="300" class="anim">
<circle cx="160" cy="135" r="95"/>
<circle cx="160" cy="135" r="2.5" class="dot"/>
<text x="147" y="150" class="lbl" text-anchor="middle">O</text>
<line x1="160" y1="135" x2="255" y2="135" pathLength="1" class="draw s1"/>
<text x="269" y="140" class="lbl s1" text-anchor="middle">B</text>
<path d="M 255 135 A 95 95 0 0 0 211.3 55.1" pathLength="1" class="hl thick draw s2"/>
<text x="255.4" y="89.3" class="lbl tB s2" text-anchor="middle">r</text>
<line x1="160" y1="135" x2="211.3" y2="55.1" pathLength="1" class="hl draw s2"/>
<text x="219.4" y="47.4" class="lbl s2" text-anchor="middle">P</text>
<line x1="160" y1="135" x2="160" y2="40" pathLength="1" class="aux draw s3"/>
<text x="160" y="33" class="lbl s3" text-anchor="middle">A</text>
<path d="M160 122 h13 v13" class="thin s3"/>
<path d="M 211.3 55.1 A 95 95 0 0 0 160 40" pathLength="1" class="aux thick draw s4"/>
<path d="M 190 135 A 30 30 0 0 0 176.2 109.8" pathLength="1" class="arc draw s2"/>
<text x="200.6" y="118.4" class="num s2" text-anchor="middle">1ᶜ</text>
<text x="70.7" y="202.5" class="lbl" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট $ABC$ বৃত্তে $\angle POB=1$ রেডিয়ান। প্রমাণ করতে হবে, $\angle POB$ একটি ধ্রুব কোণ।

**অঙ্কন:** $OB$ ব্যাসার্ধের উপর $O$ বিন্দুতে $OA$ লম্ব আঁকি; তা পরিধিকে $A$ বিন্দুতে ছেদ করে।

**প্রমাণ:** ধরি, ব্যাসার্ধ $OB=r$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle AOB=1$ সমকোণ | অঙ্কন অনুসারে $OA\perp OB$ |
| ২. চাপ $AB=\dfrac14\times 2\pi r=\dfrac{\pi r}{2}$ | এক সমকোণ পূর্ণ কোণের এক-চতুর্থাংশ, তাই চাপটিও পরিধির এক-চতুর্থাংশ |
| ৩. চাপ $PB=r$ | $\angle POB=1$ রেডিয়ান, রেডিয়ানের সংজ্ঞা |
| ৪. $\dfrac{\angle POB}{\angle AOB}=\dfrac{\text{চাপ } PB}{\text{চাপ } AB}$ | প্রতিজ্ঞা ২ |
| ৫. $\angle POB=\dfrac{r}{\pi r/2}\times 1$ সমকোণ $=\dfrac{2}{\pi}$ সমকোণ | ধাপ ১, ২, ৩ বসিয়ে; $r$ কেটে গেছে |
| ৬. $\therefore \angle POB$ ধ্রুব কোণ | সমকোণ ও $\pi$ দুটিই ধ্রুবক; **(প্রমাণিত)** |

::: tip মূল কথা কোথায়
ধাপ ৫-এ $r$ কেটে যাওয়াটাই আসল। ফলাফলে ব্যাসার্ধ নেই, মানে ছোটো-বড়ো সব বৃত্তেই $1$ রেডিয়ান একই কোণ।
:::

পুরো পরিধি $2\pi r$, অর্থাৎ ব্যাসার্ধের $2\pi$ গুণ। তাই কেন্দ্রের চারদিকে এক পাকে মোট $2\pi$ রেডিয়ান।

::: fig চিত্র: পুরো পরিধিতে ব্যাসার্ধ ধরে $2\pi\approx 6.28$ বার, তাই এক পাকে $2\pi$ রেডিয়ান
<svg viewBox="0 0 400 260" width="350" class="anim">
<path d="M 170 135 L 268 135 A 98 98 0 0 0 222.9 52.5 Z" stroke="none" class="fillA s1"/>
<path d="M 170 135 L 222.9 52.5 A 98 98 0 0 0 129.2 45.9 Z" stroke="none" class="fillB s2"/>
<path d="M 170 135 L 129.2 45.9 A 98 98 0 0 0 73 121.2 Z" stroke="none" class="fillC s3"/>
<path d="M 170 135 L 73 121.2 A 98 98 0 0 0 105.9 209.2 Z" stroke="none" class="fillD s4"/>
<path d="M 170 135 L 105.9 209.2 A 98 98 0 0 0 197.8 229 Z" stroke="none" class="fillA s5"/>
<path d="M 170 135 L 197.8 229 A 98 98 0 0 0 264.1 162.4 Z" stroke="none" class="fillB s6"/>
<path d="M 170 135 L 264.1 162.4 A 98 98 0 0 0 268 135 Z" stroke="none" class="fillW s7"/>
<circle cx="170" cy="135" r="98"/>
<line x1="170" y1="135" x2="268" y2="135" pathLength="1" class="thin draw s1"/>
<line x1="170" y1="135" x2="222.9" y2="52.5" pathLength="1" class="thin draw s1"/>
<line x1="170" y1="135" x2="129.2" y2="45.9" pathLength="1" class="thin draw s2"/>
<line x1="170" y1="135" x2="73" y2="121.2" pathLength="1" class="thin draw s3"/>
<line x1="170" y1="135" x2="105.9" y2="209.2" pathLength="1" class="thin draw s4"/>
<line x1="170" y1="135" x2="197.8" y2="229" pathLength="1" class="thin draw s5"/>
<line x1="170" y1="135" x2="264.1" y2="162.4" pathLength="1" class="thin draw s6"/>
<text x="224.4" y="110.3" class="num b s1" text-anchor="middle">1</text>
<text x="268.3" y="86.3" class="lbl s1" text-anchor="middle">r</text>
<text x="174.4" y="78.2" class="num b s2" text-anchor="middle">2</text>
<text x="177.9" y="28.3" class="lbl s2" text-anchor="middle">r</text>
<text x="120.3" y="102.9" class="num b s3" text-anchor="middle">3</text>
<text x="80.3" y="73" class="lbl s3" text-anchor="middle">r</text>
<text x="111.9" y="161.7" class="num b s4" text-anchor="middle">4</text>
<text x="65.1" y="179.3" class="lbl s4" text-anchor="middle">r</text>
<text x="156.9" y="200.6" class="num b s5" text-anchor="middle">5</text>
<text x="146.4" y="249.5" class="lbl s5" text-anchor="middle">r</text>
<text x="213.9" y="183.7" class="num b s6" text-anchor="middle">6</text>
<text x="249.4" y="219" class="lbl s6" text-anchor="middle">r</text>
<text x="276.9" y="158" class="bn small tB s7" text-anchor="start">বাকি প্রায় 0.28r</text>
<circle cx="170" cy="135" r="2.5" class="dot"/>
</svg>
:::

### কোণের বৃত্তীয় পরিমাপ

::: formula সংজ্ঞা ১: বৃত্তীয় পরিমাপ (Circular Measure)
বৃত্তীয় পদ্ধতিতে, অর্থাৎ রেডিয়ান এককে, কোনো কোণের যে পরিমাপ পাওয়া যায় তাকে ঐ কোণের **বৃত্তীয় পরিমাপ** বলে।
:::

::: concept চাপের ভেতর কয়টি ব্যাসার্ধ আঁটে?
কোনো কোণের চাপের মধ্যে ব্যাসার্ধ-মাপের সুতা যদি ঠিক দুবার বসে, কোণটি $2$ রেডিয়ান; দেড়বার বসলে $1.5$ রেডিয়ান। তাই রেডিয়ানে কোণ মাপা মানে চাপকে ব্যাসার্ধ দিয়ে ভাগ করা।
:::

::: fig চিত্র: বাঁয়ে $1$ রেডিয়ানের মাপকাঠি $AP=r$, ডানে মাপতে চাওয়া কোণের চাপ $AB=s$
<svg viewBox="0 0 470 225" width="450" class="anim">
<circle cx="110" cy="135" r="72" class="s2"/>
<circle cx="110" cy="135" r="2.5" class="dot"/>
<text x="97" y="149" class="lbl" text-anchor="middle">O</text>
<line x1="110" y1="135" x2="222" y2="135" pathLength="1" class="draw s1"/>
<line x1="110" y1="135" x2="70.7" y2="26.9" pathLength="1" class="draw s1"/>
<text x="220" y="154" class="lbl s1" text-anchor="middle">M</text>
<text x="85.5" y="24.6" class="lbl s1" text-anchor="middle">N</text>
<text x="193" y="154" class="lbl s2" text-anchor="middle">A</text>
<text x="69.2" y="63.2" class="lbl s2" text-anchor="middle">B</text>
<circle cx="182" cy="135" r="2.5" class="dot s2"/>
<circle cx="85.4" cy="67.3" r="2.5" class="dot s2"/>
<path d="M 182 135 A 72 72 0 0 0 148.9 74.4" pathLength="1" class="hl thick draw s3"/>
<line x1="110" y1="135" x2="148.9" y2="74.4" pathLength="1" class="hl draw s3"/>
<text x="155.9" y="68.5" class="lbl s3" text-anchor="middle">P</text>
<text x="186.4" y="102.7" class="lbl tB s3" text-anchor="middle">r</text>
<path d="M 130 135 A 20 20 0 0 0 120.8 118.2" pathLength="1" class="arc draw s3"/>
<text x="141.8" y="123.1" class="num small s3" text-anchor="middle">1ᶜ</text>
<circle cx="345" cy="135" r="72" class="s2"/>
<circle cx="345" cy="135" r="2.5" class="dot"/>
<text x="332" y="149" class="lbl" text-anchor="middle">O</text>
<line x1="345" y1="135" x2="457" y2="135" pathLength="1" class="draw s1"/>
<line x1="345" y1="135" x2="305.7" y2="26.9" pathLength="1" class="draw s1"/>
<text x="455" y="154" class="lbl s1" text-anchor="middle">M</text>
<text x="320.5" y="24.6" class="lbl s1" text-anchor="middle">N</text>
<text x="428" y="154" class="lbl s2" text-anchor="middle">A</text>
<text x="304.2" y="63.2" class="lbl s2" text-anchor="middle">B</text>
<circle cx="417" cy="135" r="2.5" class="dot s2"/>
<circle cx="320.4" cy="67.3" r="2.5" class="dot s2"/>
<path d="M 417 135 A 72 72 0 0 0 320.4 67.3" pathLength="1" class="aux thick draw s4"/>
<text x="397.3" y="73" class="lbl tA s4" text-anchor="middle">s</text>
<path d="M 365 135 A 20 20 0 0 0 338.2 116.2" pathLength="1" class="arc draw s4"/>
<text x="366.9" y="114" class="num s4" text-anchor="middle">?</text>
</svg>
:::

ধরো, $\angle MON$-এর বৃত্তীয় পরিমাপ বের করতে হবে। $O$ কে কেন্দ্র করে $OA=r$ ব্যাসার্ধের বৃত্ত আঁকি; বৃত্তটি $OM$ ও $ON$ কে যথাক্রমে $A$ ও $B$ বিন্দুতে ছেদ করে। ধরি, চাপ $AB=s$। এবার বৃত্ত বরাবর $r$-এর সমান চাপ $AP$ নিই। তাহলে $\angle AOP=1$ রেডিয়ান, আর প্রতিজ্ঞা ২ অনুসারে

$$\begin{aligned}
\frac{\angle MON}{\angle AOP} &= \frac{\text{চাপ } AB}{\text{চাপ } AP} = \frac{s}{r} \\[9pt]
\therefore \angle MON &= \frac{s}{r}\times\angle AOP \\[9pt]
&= \frac{s}{r}\times 1 \text{ রেডিয়ান} = \frac{s}{r} \text{ রেডিয়ান}
\end{aligned}$$

::: formula বৃত্তীয় পরিমাপের সূত্র
$$\text{কোণের বৃত্তীয় পরিমাপ}=\frac{s}{r}=\frac{\text{চাপের দৈর্ঘ্য}}{\text{ব্যাসার্ধ}}$$

এখানে কোণের শীর্ষবিন্দু বৃত্তের কেন্দ্র, $r$ ব্যাসার্ধ এবং $s$ কোণটির দ্বারা খণ্ডিত চাপ। **$s$ ও $r$ একই এককে** থাকতে হবে।
:::

::: example বাড়তি উদাহরণ ৪
$8$ সেমি ব্যাসার্ধের বৃত্তে $120$ মিমি লম্বা একটি চাপ কেন্দ্রে কত রেডিয়ান কোণ তৈরি করে?

::: sol
আগে একক এক করি: $s=120$ মিমি $=12$ সেমি, $r=8$ সেমি।

$$\text{কোণ}=\frac{s}{r}=\frac{12}{8}=1.5 \text{ রেডিয়ান}$$

**উত্তর:** $1.5$ রেডিয়ান
:::
:::

### প্রতিজ্ঞা ৪: চাপের দৈর্ঘ্যের সূত্র $s=r\theta$

::: formula প্রতিজ্ঞা ৪
$r$ ব্যাসার্ধের বৃত্তে $s$ দৈর্ঘ্যের চাপ কেন্দ্রে $\theta$ **রেডিয়ান** কোণ তৈরি করলে

$$s=r\theta$$
:::

::: fig চিত্র: চাপ $AB=s$, $\angle AOB=\theta^c$, $\angle POB=1^c$; বাইরের তিরচিহ্ন শুধু দেখায়, বৃত্তের $B$ থেকে $P$ পর্যন্ত চাপটির দৈর্ঘ্য $r$
<svg viewBox="0 0 350 250" width="315" class="anim">
<circle cx="165" cy="130" r="95"/>
<circle cx="165" cy="130" r="2.5" class="dot"/>
<text x="152" y="136" class="lbl" text-anchor="middle">O</text>
<line x1="165" y1="130" x2="260" y2="130" pathLength="1" class="draw s1"/>
<text x="270" y="149" class="lbl s1" text-anchor="middle">B</text>
<text x="215" y="148" class="lbl s1" text-anchor="middle">r</text>
<line x1="165" y1="130" x2="239.9" y2="71.5" pathLength="1" class="aux draw s2"/>
<text x="251.7" y="67.3" class="lbl s2" text-anchor="middle">A</text>
<path d="M 260 130 A 95 95 0 0 0 239.9 71.5" pathLength="1" class="aux thick draw s2"/>
<text x="267.7" y="101.6" class="lbl tA s2" text-anchor="middle">s</text>
<path d="M 199 130 A 34 34 0 0 0 191.8 109.1" pathLength="1" class="aux draw s2"/>
<text x="210.7" y="120.2" class="lbl s2" text-anchor="middle">θ</text>
<line x1="165" y1="130" x2="216.3" y2="50.1" pathLength="1" class="hl draw s3"/>
<path d="M 239.9 71.5 A 95 95 0 0 0 216.3 50.1" pathLength="1" class="hl thick draw s3"/>
<text x="207" y="35" class="lbl s3" text-anchor="middle">P</text>
<line x1="264" y1="130" x2="299" y2="130" class="thin dash s4"/>
<line x1="218.5" y1="46.7" x2="237.4" y2="17.2" class="thin dash s4"/>
<path d="M 293 130 A 128 128 0 0 0 234.2 22.3" class="arc arrow2 s4"/>
<text x="289.5" y="68.8" class="lbl tB s4" text-anchor="middle">r</text>
<text x="56" y="135" class="lbl" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট $ABC$ বৃত্তের ব্যাসার্ধ $OB=r$ একক, চাপ $AB=s$ একক এবং কেন্দ্রস্থ $\angle AOB=\theta^c$। প্রমাণ করতে হবে, $s=r\theta$।

**অঙ্কন:** $B$ থেকে বৃত্ত বরাবর ব্যাসার্ধ $OB$-এর সমান দৈর্ঘ্যের চাপ $BP$ নিই। $O, P$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. চাপ $PB=r$, তাই $\angle POB=1^c$ | অঙ্কন ও রেডিয়ানের সংজ্ঞা |
| ২. $\dfrac{\text{চাপ } AB}{\text{চাপ } PB}=\dfrac{\angle AOB}{\angle POB}$ | প্রতিজ্ঞা ২ |
| ৩. $\dfrac{s}{r}=\dfrac{\theta^c}{1^c}=\theta$ | মান বসিয়ে |
| ৪. $\therefore s=r\theta$ | উভয় পক্ষকে $r$ দিয়ে গুণ; **(প্রমাণিত)** |

::: warn অঙ্কনে সাবধান
পাঠ্যবইয়ে $B$-কে কেন্দ্র করে $OB$-এর সমান ব্যাসার্ধের চাপ দিয়ে $P$ বিন্দু নেওয়ার কথা আছে। কম্পাস দিয়ে সত্যিই তা করলে **জ্যা** $BP=r$ হয়, আর তখন $\angle POB=60^\circ$, $1$ রেডিয়ান নয়। প্রমাণের জন্য দরকার **চাপ** $BP=r$, তাই উপরে দৈর্ঘ্যটি বৃত্ত বরাবর নেওয়া হয়েছে।
:::

::: cards এক সূত্রের তিন রূপ
- **চাপ চাই**
  $s=r\theta$
- **ব্যাসার্ধ চাই**
  $r=\dfrac{s}{\theta}$
- **কোণ চাই**
  $\theta=\dfrac{s}{r}$
:::

::: example বাড়তি উদাহরণ ৫
(ক) $r=10$ সেমি, $\theta=2.5$ রেডিয়ান হলে $s$ কত? (খ) $s=18$ সেমি, $\theta=1.2$ রেডিয়ান হলে $r$ কত? (গ) $6$ সেমি ব্যাসার্ধের বৃত্তে যে চাপ কেন্দ্রে এক সমকোণ তৈরি করে, তার দৈর্ঘ্য কত?

::: sol
**(ক)** $s=r\theta=10\times 2.5=25$ সেমি।

**(খ)** $r=\dfrac{s}{\theta}=\dfrac{18}{1.2}=15$ সেমি।

**(গ)** প্রতিজ্ঞা ৩ থেকে $1$ রেডিয়ান $=\dfrac{2}{\pi}$ সমকোণ, তাই $1$ সমকোণ $=\dfrac{\pi}{2}$ রেডিয়ান, অর্থাৎ $\theta=\dfrac{\pi}{2}$।

$$s=r\theta=6\times\frac{\pi}{2}=3\pi=3\times 3.1416=9.4248 \text{ সেমি (প্রায়)}$$

মিলিয়ে দেখি: পরিধির এক-চতুর্থাংশ $=\dfrac14\times 2\pi\times 6=3\pi$ সেমি, একই ফল।

**উত্তর:** (ক) $25$ সেমি; (খ) $15$ সেমি; (গ) $9.4248$ সেমি (প্রায়)
:::
:::

::: warn
$s=r\theta$ সূত্রে $\theta$ অবশ্যই **রেডিয়ানে**। $6$ সেমি ব্যাসার্ধে $90^\circ$ কোণের চাপ $6\times 90=540$ সেমি লিখলে হাস্যকর ফল আসে, কারণ পুরো পরিধিই মাত্র $37.7$ সেমির মতো। কোণ ডিগ্রিতে থাকলে আগে রেডিয়ানে নাও।
:::

### ডিগ্রি ও রেডিয়ানের সম্পর্ক

প্রতিজ্ঞা ৩ থেকেই সম্পর্কটি বেরিয়ে আসে:

$$\begin{aligned}
1^c &= \frac{2}{\pi} \text{ সমকোণ} \\[9pt]
\therefore 1 \text{ সমকোণ} &= \left(\frac{\pi}{2}\right)^c \\[9pt]
\text{বা, } 90^\circ &= \left(\frac{\pi}{2}\right)^c
\end{aligned}$$

দুই পক্ষকে $90$ দিয়ে ভাগ করলে $1^\circ=\left(\dfrac{\pi}{180}\right)^c$। আবার $1$ সমকোণ $=90^\circ$ বলে $1^c=\dfrac{2}{\pi}\times 90^\circ=\left(\dfrac{180}{\pi}\right)^\circ$।

::: formula প্রতিজ্ঞা ৫
$$1^\circ=\left(\frac{\pi}{180}\right)^c \qquad\text{এবং}\qquad 1^c=\left(\frac{180}{\pi}\right)^\circ$$
:::

::: formula লক্ষণীয়
**(i)** $90^\circ=1$ সমকোণ $=\left(\dfrac{\pi}{2}\right)^c$ এবং $180^\circ=2$ সমকোণ $=\pi^c$।

**(ii)** একই কোণের পরিমাপ ষাটমূলক পদ্ধতিতে $D^\circ$ ও বৃত্তীয় পদ্ধতিতে $R^c$ হলে

$$\frac{D}{180}=\frac{R}{\pi}$$
:::

**(ii) কেন সত্য:** $1^\circ=\left(\dfrac{\pi}{180}\right)^c$ বলে $D^\circ=\left(D\times\dfrac{\pi}{180}\right)^c$। এটিই $R^c$, তাই $D\times\dfrac{\pi}{180}=R$; উভয় পক্ষকে $\pi$ দিয়ে ভাগ করলে $\dfrac{D}{180}=\dfrac{R}{\pi}$।

::: steps একক বদলানোর নিয়ম
1. **একটাই কথা মনে রাখো:** $180^\circ=\pi$ রেডিয়ান।
2. **ডিগ্রি থেকে রেডিয়ান:** $\dfrac{\pi}{180}$ দিয়ে গুণ করো। মিনিট-সেকেন্ড থাকলে আগে সবটা ডিগ্রিতে নাও।
3. **রেডিয়ান থেকে ডিগ্রি:** $\dfrac{180}{\pi}$ দিয়ে গুণ করো। কোণে $\pi$ থাকলে তা কেটে যাবে।
:::

#### বহুল ব্যবহৃত কোণ

| ক্রম | ডিগ্রি | হিসাব | রেডিয়ান |
|---|---|---|---|
| (i) | $1^\circ$ | $1\times\dfrac{\pi}{180}$ | $\left(\dfrac{\pi}{180}\right)^c$ |
| (ii) | $30^\circ$ | $30\times\dfrac{\pi}{180}$ | $\left(\dfrac{\pi}{6}\right)^c$ |
| (iii) | $45^\circ$ | $45\times\dfrac{\pi}{180}$ | $\left(\dfrac{\pi}{4}\right)^c$ |
| (iv) | $60^\circ$ | $60\times\dfrac{\pi}{180}$ | $\left(\dfrac{\pi}{3}\right)^c$ |
| (v) | $90^\circ$ | $90\times\dfrac{\pi}{180}$ | $\left(\dfrac{\pi}{2}\right)^c$ |
| (vi) | $180^\circ$ | $180\times\dfrac{\pi}{180}$ | $\pi^c$ |
| (vii) | $360^\circ$ | $360\times\dfrac{\pi}{180}$ | $(2\pi)^c$ |

::: fig চিত্র: বহুল ব্যবহৃত কোণ — ডিগ্রি ও রেডিয়ানে পাশাপাশি
<svg viewBox="0 0 460 300" width="430" class="anim">
<circle cx="230" cy="165" r="100"/>
<line x1="118" y1="165" x2="342" y2="165" class="axis"/>
<line x1="230" y1="277" x2="230" y2="53" class="axis"/>
<line x1="230" y1="165" x2="316.6" y2="115" pathLength="1" class="hl draw s1"/>
<circle cx="316.6" cy="115" r="2.5" class="dot s1"/>
<text x="330.5" y="113" class="num s1" text-anchor="start">30° = π/6</text>
<line x1="230" y1="165" x2="300.7" y2="94.3" pathLength="1" class="hl draw s2"/>
<circle cx="300.7" cy="94.3" r="2.5" class="dot s2"/>
<text x="312" y="87" class="num s2" text-anchor="start">45° = π/4</text>
<line x1="230" y1="165" x2="280" y2="78.4" pathLength="1" class="hl draw s3"/>
<circle cx="280" cy="78.4" r="2.5" class="dot s3"/>
<text x="288" y="64.5" class="num s3" text-anchor="start">60° = π/3</text>
<line x1="230" y1="165" x2="230" y2="65" pathLength="1" class="aux draw s4"/>
<circle cx="230" cy="65" r="2.5" class="dot s4"/>
<text x="234" y="45" class="num s4" text-anchor="middle">90° = π/2</text>
<line x1="230" y1="165" x2="130" y2="165" pathLength="1" class="aux draw s5"/>
<circle cx="130" cy="165" r="2.5" class="dot s5"/>
<text x="112" y="159" class="num s5" text-anchor="end">180° = π</text>
<path d="M 254 165 A 24 24 0 1 0 253.6 169.2" class="arc arrow s6"/>
<text x="348" y="158" class="num" text-anchor="start">0°</text>
<text x="348" y="184" class="num tB s6" text-anchor="start">360° = 2π</text>
</svg>
:::

::: tip রেডিয়ান চিহ্ন $c$ উহ্য থাকে
সাধারণত $c$ লেখা হয় না: $30^\circ=\dfrac{\pi}{6}$, $45^\circ=\dfrac{\pi}{4}$, $180^\circ=\pi$, $360^\circ=2\pi$। কোণের পাশে কোনো একক না থাকলে সেটি **রেডিয়ান** ধরবে। তাই ডিগ্রি বোঝাতে $^\circ$ চিহ্ন কখনো বাদ দেবে না: $30$ আর $30^\circ$ এক কোণ নয়।
:::

::: warn $\pi$ নিজে $180$ নয়
$\pi$ একটি সংখ্যা, মান প্রায় $3.1416$। $\pi=180^\circ$ লেখার অর্থ "$\pi$ **রেডিয়ান** কোণ $=180^\circ$"। তাই $2\pi r$-এর মতো দৈর্ঘ্যের সূত্রে $\pi$-এর জায়গায় $180$ বসানো যায় না।
:::

::: example বাড়তি উদাহরণ ৬
রেডিয়ানে প্রকাশ করো: (ক) $75^\circ$ (খ) $22^\circ30'$।

::: sol
**(ক)** $75^\circ=75\times\dfrac{\pi}{180}=\dfrac{5\pi}{12}$ রেডিয়ান।

**(খ)** $22^\circ30'=\left(22+\dfrac{30}{60}\right)^\circ=\left(\dfrac{45}{2}\right)^\circ$

$$\frac{45}{2}\times\frac{\pi}{180}=\frac{\pi}{8} \text{ রেডিয়ান}$$

**উত্তর:** (ক) $\dfrac{5\pi}{12}$; (খ) $\dfrac{\pi}{8}$
:::
:::

::: example বাড়তি উদাহরণ ৭
ডিগ্রিতে প্রকাশ করো: (ক) $\dfrac{3\pi}{5}$ (খ) $0.8$ রেডিয়ান ($\pi=3.1416$)।

::: sol
**(ক)** $\dfrac{3\pi}{5}\times\dfrac{180}{\pi}=3\times 36=108$, অর্থাৎ $108^\circ$।

**(খ)** এখানে কোণে $\pi$ নেই, তাই তা কাটবে না:

$$0.8\times\frac{180}{3.1416}=\frac{144}{3.1416}\approx 45.8365$$

$\therefore 0.8$ রেডিয়ান $=45.8365^\circ$ (প্রায়)।

মিনিটে চাইলে $0.8365\times 60\approx 50.2$, অর্থাৎ প্রায় $45^\circ50'$।

**উত্তর:** (ক) $108^\circ$; (খ) $45.8365^\circ$ (প্রায়)
:::
:::

#### এক ডিগ্রি আর এক রেডিয়ান কত বড়ো

::: formula দ্রষ্টব্য: আসন্ন মান
$$1^\circ=\left(\frac{\pi}{180}\right)^c=0.01745^c \text{ (পাঁচ দশমিক স্থান পর্যন্ত, প্রায়)}$$

$$1^c=\left(\frac{180}{\pi}\right)^\circ=57.29578^\circ=57^\circ17'44.81'' \text{ (প্রায়)}$$
:::

দ্বিতীয় মানটি ভেঙে দেখি ($\pi=3.14159265\ldots$ ধরে):

$$\begin{aligned}
\frac{180}{\pi} &= 57.2957795\ldots \\[6pt]
0.2957795\times 60' &\approx 17.74677' \\
0.74677\times 60'' &\approx 44.81''
\end{aligned}$$

::: tip ক্যালকুলেটরে একটু আলাদা এলে
পাঠ্যবইয়ে বলা আছে এই মানগুলোতে $\pi=3.1416$ নেওয়া হয়েছে। কিন্তু $180\div 3.1416=57.29565$, যা থেকে আসে $57^\circ17'44.32''$; $57.29578^\circ$ ও $44.81''$ পেতে হলে ক্যালকুলেটরের $\pi$ (আরও নিখুঁত মান) লাগে। $1^\circ=0.01745^c$ দুইভাবেই একই আসে।
:::

::: compare দুই পদ্ধতি পাশাপাশি
| বৈশিষ্ট্য | ষাটমূলক পদ্ধতি | বৃত্তীয় পদ্ধতি |
|---|---|---|
| মূল একক | সমকোণ; তার $90$ ভাগের $1$ ভাগ $=1$ ডিগ্রি | রেডিয়ান (ব্যাসার্ধ-সমান চাপের কোণ) |
| চিহ্ন | $^\circ,\ ',\ ''$ | $c$, সাধারণত উহ্য |
| এক সমকোণ | $90^\circ$ | $\dfrac{\pi}{2}$ |
| এক পূর্ণ পাক | $360^\circ$ | $2\pi$ |
| চাপের সূত্র | $s=\dfrac{\pi r D}{180}$ | $s=r\theta$ |
:::

চাপের সূত্রটি রেডিয়ানেই সবচেয়ে ছোটো। পরের অংশে এই সম্পর্ক আর $s=r\theta$ দিয়ে চাকা, পৃথিবীর দূরত্ব ও পাহাড়ের উচ্চতার সমস্যা সমাধান করবে।
