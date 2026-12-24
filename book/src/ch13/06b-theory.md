### গুণোত্তর ধারার সমষ্টি

::: concept এক ঘর সরিয়ে বিয়োগ
$S=2+4+8+16+32$ বের করতে সবটাকে $2$ দিয়ে গুণ করো: $2S=4+8+16+32+64$। দুই সারির মাঝের $4, 8, 16, 32$ হুবহু এক। তাই বিয়োগ করলে প্রায় সব কেটে যায়: $2S-S=64-2$, অর্থাৎ $S=62$। যেকোনো গুণোত্তর ধারায় এই কৌশল খাটে।
:::

ধরো, প্রথম পদ $a$, সাধারণ অনুপাত $r$ এবং প্রথম $n$ সংখ্যক পদের সমষ্টি $S_n$।

$$\begin{aligned}
S_n &= a+ar+ar^2+\cdots+ar^{n-1} &&\cdots(1)\\
rS_n &= ar+ar^2+\cdots+ar^{n-1}+ar^n &&\cdots(2)\quad[(1)\text{ কে } r \text{ দ্বারা গুণ করে}]
\end{aligned}$$

::: fig চিত্র: একই রকম পদগুলো কেটে গিয়ে শুধু প্রথম সারির $a$ ও দ্বিতীয় সারির $ar^n$ থাকে
<svg viewBox="0 0 540 222" width="500" class="anim">
<text x="80" y="45" class="lbl s1" text-anchor="end">S<tspan dy="4" font-size="10">n</tspan><tspan dy="-4"> =</tspan></text>
<text x="80" y="107" class="lbl s2" text-anchor="end">rS<tspan dy="4" font-size="10">n</tspan><tspan dy="-4"> =</tspan></text>
<rect x="92" y="22" width="66" height="36" rx="6" class="fillC sC s1"/>
<rect x="164" y="22" width="66" height="36" rx="6" class="fillA sA s1"/>
<rect x="236" y="22" width="66" height="36" rx="6" class="fillA sA s1"/>
<rect x="308" y="22" width="66" height="36" rx="6" class="fillA sA s1"/>
<rect x="380" y="22" width="66" height="36" rx="6" class="fillA sA s1"/>
<rect x="164" y="84" width="66" height="36" rx="6" class="fillA sA s2"/>
<rect x="236" y="84" width="66" height="36" rx="6" class="fillA sA s2"/>
<rect x="308" y="84" width="66" height="36" rx="6" class="fillA sA s2"/>
<rect x="380" y="84" width="66" height="36" rx="6" class="fillA sA s2"/>
<rect x="452" y="84" width="66" height="36" rx="6" class="fillB sB s2"/>
<line x1="169.0" y1="54" x2="225.0" y2="26" pathLength="1" class="draw thin sB s3"/>
<line x1="169.0" y1="116" x2="225.0" y2="88" pathLength="1" class="draw thin sB s3"/>
<line x1="241.0" y1="54" x2="297.0" y2="26" pathLength="1" class="draw thin sB s4"/>
<line x1="241.0" y1="116" x2="297.0" y2="88" pathLength="1" class="draw thin sB s4"/>
<line x1="313.0" y1="54" x2="369.0" y2="26" pathLength="1" class="draw thin sB s5"/>
<line x1="313.0" y1="116" x2="369.0" y2="88" pathLength="1" class="draw thin sB s5"/>
<line x1="385.0" y1="54" x2="441.0" y2="26" pathLength="1" class="draw thin sB s6"/>
<line x1="385.0" y1="116" x2="441.0" y2="88" pathLength="1" class="draw thin sB s6"/>
<text x="125" y="45" class="lbl s1" text-anchor="middle">a</text>
<text x="197" y="45" class="lbl s1" text-anchor="middle">ar</text>
<text x="269" y="45" class="lbl s1" text-anchor="middle">ar<tspan dy="-5" font-size="10">2</tspan></text>
<text x="341" y="45" class="lbl s1" text-anchor="middle">⋯</text>
<text x="413" y="45" class="lbl s1" text-anchor="middle">ar<tspan dy="-5" font-size="10">n−1</tspan></text>
<text x="197" y="107" class="lbl s2" text-anchor="middle">ar</text>
<text x="269" y="107" class="lbl s2" text-anchor="middle">ar<tspan dy="-5" font-size="10">2</tspan></text>
<text x="341" y="107" class="lbl s2" text-anchor="middle">⋯</text>
<text x="413" y="107" class="lbl s2" text-anchor="middle">ar<tspan dy="-5" font-size="10">n−1</tspan></text>
<text x="485" y="107" class="lbl s2" text-anchor="middle">ar<tspan dy="-5" font-size="10">n</tspan></text>
<line x1="20" y1="142" x2="524" y2="142" class="thin s7"/>
<text x="24" y="75" class="bn small tB s7" text-anchor="start">বিয়োগ (−)</text>
<text x="80" y="181" class="lbl s7" text-anchor="end">S<tspan dy="4" font-size="10">n</tspan><tspan dy="-4"> − rS</tspan><tspan dy="4" font-size="10">n</tspan><tspan dy="-4"> =</tspan></text>
<rect x="92" y="158" width="66" height="36" rx="6" class="fillC sC s7"/>
<text x="125" y="181" class="lbl s7" text-anchor="middle">a</text>
<text x="305" y="181" class="num big s8" text-anchor="middle">−</text>
<rect x="452" y="158" width="66" height="36" rx="6" class="fillB sB s8"/>
<text x="485" y="181" class="lbl s8" text-anchor="middle">ar<tspan dy="-5" font-size="10">n</tspan></text>
</svg>
:::

**$(1)$ থেকে $(2)$ বিয়োগ করে:**

$$\begin{aligned}
S_n-rS_n &= a-ar^n \\
S_n(1-r) &= a(1-r^n) \\
\therefore\ S_n &= \frac{a(1-r^n)}{1-r} && [\,1-r\neq0\text{ বলে ভাগ করা যায়}\,]
\end{aligned}$$

**$(2)$ থেকে $(1)$ বিয়োগ করে:**

$$\begin{aligned}
rS_n-S_n &= ar^n-a \\
S_n(r-1) &= a(r^n-1) \\
\therefore\ S_n &= \frac{a(r^n-1)}{r-1}
\end{aligned}$$

::: formula গুণোত্তর ধারার প্রথম $n$ পদের সমষ্টি
$$S_n=\frac{a(1-r^n)}{1-r}\quad (r<1)\qquad\qquad S_n=\frac{a(r^n-1)}{r-1}\quad (r>1)$$

$r=1$ হলে প্রতিটি পদ $a$; ধারাটি তখন সমান্তরও (সাধারণ অন্তর $0$), আর
$$S_n=a+a+a+\cdots\ (n\text{ পদ পর্যন্ত})=an$$
:::

**দুটি সূত্র কি আলাদা?** না। প্রথমটির লব ও হর দুটোকেই $-1$ দিয়ে গুণ করলে দ্বিতীয়টি পাওয়া যায়। তাই $r\neq1$ হলে, এমনকি $r$ ঋণাত্মক হলেও, দুটি সূত্রই একই সঠিক মান দেয়। $r<1$ আর $r>1$ ভাগ করা হয় শুধু সুবিধার জন্য, যেন হরটি ধনাত্মক থাকে এবং চিহ্নের ভুল কম হয়।

::: tree কোন সূত্রটি নেবে?
- **$r$ কত?**
  - **$r=1$** — $S_n=an$
  - **$r>1$** — $S_n=\dfrac{a(r^n-1)}{r-1}$
  - **$r<1$** — $S_n=\dfrac{a(1-r^n)}{1-r}$; ঋণাত্মক $r$-ও এর মধ্যে
:::

::: steps গুণোত্তর ধারার সমষ্টি বের করার ধাপ
1. **ধারা চেনো:** পাশাপাশি পদের অনুপাত মিলিয়ে $a$ ও $r$ লেখো।
2. **$n$ জানো কি না দেখো:** না জানলে শেষ পদকে $ar^{n-1}$-এর সমান ধরে $n$ বের করো।
3. **সূত্র বাছো:** $r$ আর $1$ তুলনা করে সুবিধার রূপটি নাও।
4. **মান বসাও:** আগে $r^n$, তারপর বন্ধনী, শেষে গুণ-ভাগ।
:::

::: example উদাহরণ ১০
$12+24+48+\cdots+768$ ধারাটির সমষ্টি কত?

::: sol
$a=12$, $r=\dfrac{24}{12}=\dfrac{48}{24}=2>1$। পদসংখ্যা দেওয়া নেই, তাই আগে $n$ চাই। ধরো, $n$ তম পদ $768$।

$$\begin{aligned}
ar^{n-1} &= 768 \\
12\times2^{n-1} &= 768 \\
2^{n-1} &= \frac{768}{12} = 64 = 2^6 \\
n-1 &= 6 \\
\therefore\ n &= 7
\end{aligned}$$

এবার সমষ্টি:

$$\begin{aligned}
S_7 &= \frac{a(r^7-1)}{r-1} = \frac{12(2^7-1)}{2-1} \\
&= 12\times(128-1) = 12\times127 = 1524
\end{aligned}$$

**উত্তর:** $1524$
:::
:::

::: tip
শেষ পদ $l=ar^{n-1}$ জানা থাকলে $ar^n=lr$, তাই $S_n=\dfrac{lr-a}{r-1}$। উদাহরণ ১০ মিলিয়ে দেখো: $\dfrac{768\times2-12}{2-1}=1524$। উত্তর যাচাইয়ে এটি খুব দ্রুত কাজ করে; খাতায় মূল সূত্র দিয়েই লেখো।
:::

::: example উদাহরণ ১১
$1+\dfrac12+\dfrac14+\dfrac18+\cdots$ ধারাটির প্রথম আটটি পদের সমষ্টি নির্ণয় করো।

::: sol
$a=1$, $r=\dfrac12\div1=\dfrac12<1$ এবং $n=8$।

$$\begin{aligned}
S_8 &= \frac{a(1-r^8)}{1-r} = \frac{1\times\left\{1-\left(\frac12\right)^8\right\}}{1-\frac12} \\
&= \frac{1-\frac1{256}}{\frac12} = 2\times\frac{255}{256} \\
&= \frac{255}{128} = 1\frac{127}{128}
\end{aligned}$$

**উত্তর:** $1\dfrac{127}{128}$

::: fig চিত্র: প্রতিটি পদ $2$ পর্যন্ত বাকি পথের অর্ধেক ঢেকে দেয়; আট পদ শেষে বাকি থাকে মাত্র $\frac{1}{128}$
<svg viewBox="0 0 540 130" width="500" class="anim">
<rect x="30" y="40" width="240" height="44" class="fillA sA s1"/>
<text x="150" y="67" class="num s1" text-anchor="middle">1</text>
<rect x="270" y="40" width="120" height="44" class="fillB sB s2"/>
<text x="330" y="67" class="num s2" text-anchor="middle">1/2</text>
<rect x="390" y="40" width="60" height="44" class="fillC sC s3"/>
<text x="420" y="67" class="num s3" text-anchor="middle">1/4</text>
<rect x="450" y="40" width="30" height="44" class="fillD sD s4"/>
<text x="465" y="67" class="num small s4" text-anchor="middle">1/8</text>
<rect x="480" y="40" width="15" height="44" class="fillA sA s5"/>
<rect x="495" y="40" width="7.5" height="44" class="fillB sB s6"/>
<rect x="502.5" y="40" width="3.75" height="44" class="fillC sC s7"/>
<rect x="506.25" y="40" width="1.875" height="44" class="fillD sD s8"/>
<rect x="30" y="40" width="480" height="44" class="thin"/>
<line x1="30" y1="84" x2="30" y2="94" class="thin"/>
<text x="30" y="110" class="num" text-anchor="middle">0</text>
<line x1="270" y1="84" x2="270" y2="94" class="thin"/>
<text x="270" y="110" class="num" text-anchor="middle">1</text>
<line x1="510" y1="84" x2="510" y2="94" class="thin"/>
<text x="510" y="110" class="num" text-anchor="middle">2</text>
<line x1="462" y1="24" x2="504" y2="37" class="hl arrow s9"/>
<text x="456" y="26" class="bn tB s9" text-anchor="end">আট পদ শেষে 255/128</text>
</svg>
:::
:::
:::

::: example অতিরিক্ত উদাহরণ ১৪: ঋণাত্মক সাধারণ অনুপাত
$2-6+18-54+\cdots$ ধারাটির প্রথম ছয়টি পদের সমষ্টি নির্ণয় করো।

::: sol
$a=2$, $r=\dfrac{-6}{2}=-3<1$ এবং $n=6$। জোড় ঘাত বলে $(-3)^6=729$।

$$\begin{aligned}
S_6 &= \frac{a(1-r^6)}{1-r} = \frac{2\{1-(-3)^6\}}{1-(-3)} \\
&= \frac{2(1-729)}{4} = \frac{2\times(-728)}{4} = -364
\end{aligned}$$

**যাচাই:** $2-6+18-54+162-486=-364$

**উত্তর:** $-364$
:::
:::

::: warn
- ঋণাত্মক $r$ সব সময় বন্ধনীতে লেখো: $(-3)^6=729$, কিন্তু $-3^6=-729$।
- সাধারণ পদে ঘাত $n-1$, সমষ্টির সূত্রে ঘাত $n$। দুটো গুলিয়ে ফেলো না।
- $r=1$ হলে সমষ্টির সূত্র দুটি চলবে না, হর শূন্য হয়ে যায়; তখন $S_n=an$।
:::

::: example অতিরিক্ত উদাহরণ ১৫: সমষ্টি থেকে পদসংখ্যা
$4+12+36+\cdots$ ধারাটির প্রথম কতটি পদের সমষ্টি $1456$?

::: sol
$a=4$, $r=\dfrac{12}4=3>1$। ধরো, $n$টি পদের সমষ্টি $1456$।

$$\begin{aligned}
\frac{4(3^n-1)}{3-1} &= 1456 \\
2(3^n-1) &= 1456 \\
3^n-1 &= 728 \\
3^n &= 729 = 3^6 \\
\therefore\ n &= 6
\end{aligned}$$

**উত্তর:** প্রথম $6$টি পদের
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৬১)
ছেলেকে স্কুলে আনা-নেওয়ার জন্য ক নামের এক অভিভাবক একজন লোককে $1$ এপ্রিল থেকে এক মাসের জন্য নিয়োগ করলেন। পারিশ্রমিক প্রথম দিন $1$ পয়সা, দ্বিতীয় দিন তার দ্বিগুণ $2$ পয়সা, তৃতীয় দিন আবার দ্বিগুণ $4$ পয়সা, এভাবে চলবে। সাপ্তাহিক ছুটির দিনও ধরা হলে এক মাস পরে লোকটি মোট কত টাকা পাবেন?

::: sol
এপ্রিল মাস $30$ দিনের; ছুটির দিনও হিসাবে আছে, তাই পদসংখ্যা $n=30$। পয়সায় মোট পারিশ্রমিক

$$1+2+4+8+\cdots\ (30\text{ টি পদ})$$

এটি গুণোত্তর ধারা; $a=1$, $r=2>1$।

$$\begin{aligned}
S_{30} &= \frac{a(r^{30}-1)}{r-1} = \frac{1\times(2^{30}-1)}{2-1} \\
&= 1073741824-1 = 1073741823 \text{ পয়সা}
\end{aligned}$$

$100$ পয়সা $=1$ টাকা, তাই $1073741823\div100=10737418.23$ টাকা।

**উত্তর:** $10737418.23$ টাকা (এক কোটি টাকারও বেশি)

মাত্র $1$ পয়সা থেকে এত টাকা কীভাবে হলো, দিনের হিসাবে দেখো:

| দিন | $1$ | $10$ | $20$ | $30$ |
|---|---|---|---|---|
| সেদিনের পারিশ্রমিক (পয়সা) | $1$ | $2^{9}=512$ | $2^{19}=524288$ | $2^{29}=536870912$ |
| টাকায় | $0.01$ | $5.12$ | $5242.88$ | $5368709.12$ |
:::
:::

### সমান্তর না গুণোত্তর?

::: compare সমান্তর ধারা বনাম গুণোত্তর ধারা
| বৈশিষ্ট্য | সমান্তর ধারা | গুণোত্তর ধারা |
|---|---|---|
| পরের পদ পাওয়ার নিয়ম | একই সংখ্যা $d$ **যোগ** | একই সংখ্যা $r$ দিয়ে **গুণ** |
| কী সমান থাকে | সাধারণ অন্তর $d$ = পদ $-$ আগের পদ | সাধারণ অনুপাত $r$ = পদ $\div$ আগের পদ |
| ধারার রূপ | $a+(a+d)+(a+2d)+\cdots$ | $a+ar+ar^2+\cdots$ |
| $n$ তম পদ | $a+(n-1)d$ | $ar^{n-1}$ |
| প্রথম $n$ পদের সমষ্টি | $\dfrac n2\{2a+(n-1)d\}$ | $\dfrac{a(r^n-1)}{r-1}$, $r\neq1$ |
| উদাহরণ | $2+4+6+8+\cdots$ | $2+4+8+16+\cdots$ |
| বাস্তবে | প্রতি বছর নির্দিষ্ট টাকার বেতন বৃদ্ধি | চক্রবৃদ্ধি মুনাফা |
:::

::: fig চিত্র: দুটি ধারাই $2, 4$ দিয়ে শুরু, কিন্তু ষষ্ঠ পদে সমান্তর $12$ আর গুণোত্তর $64$
<svg viewBox="0 0 440 290" width="400" class="anim">
<line x1="50" y1="216" x2="380" y2="216" class="grid"/>
<line x1="50" y1="182" x2="380" y2="182" class="grid"/>
<line x1="50" y1="148" x2="380" y2="148" class="grid"/>
<line x1="50" y1="114" x2="380" y2="114" class="grid"/>
<line x1="50" y1="80" x2="380" y2="80" class="grid"/>
<line x1="50" y1="46" x2="380" y2="46" class="grid"/>
<text x="42" y="254" class="num small" text-anchor="end">0</text>
<text x="42" y="220" class="num small" text-anchor="end">10</text>
<text x="42" y="186" class="num small" text-anchor="end">20</text>
<text x="42" y="152" class="num small" text-anchor="end">30</text>
<text x="42" y="118" class="num small" text-anchor="end">40</text>
<text x="42" y="84" class="num small" text-anchor="end">50</text>
<text x="42" y="50" class="num small" text-anchor="end">60</text>
<line x1="50" y1="250" x2="392" y2="250" class="axis arrow"/>
<line x1="50" y1="250" x2="50" y2="18" class="axis arrow"/>
<text x="102" y="266" class="num small" text-anchor="middle">1</text>
<text x="154" y="266" class="num small" text-anchor="middle">2</text>
<text x="206" y="266" class="num small" text-anchor="middle">3</text>
<text x="258" y="266" class="num small" text-anchor="middle">4</text>
<text x="310" y="266" class="num small" text-anchor="middle">5</text>
<text x="362" y="266" class="num small" text-anchor="middle">6</text>
<text x="215" y="284" class="bn small" text-anchor="middle">পদের ক্রম n</text>
<text x="60" y="20" class="bn small" text-anchor="start">পদের মান</text>
<polyline points="102,243.2 154,236.4 206,229.6 258,222.8 310,216 362,209.2" class="dash sA s7"/>
<circle cx="102" cy="243.2" r="3.5" class="fillA sA s1"/>
<circle cx="154" cy="236.4" r="3.5" class="fillA sA s2"/>
<circle cx="206" cy="229.6" r="3.5" class="fillA sA s3"/>
<circle cx="258" cy="222.8" r="3.5" class="fillA sA s4"/>
<circle cx="310" cy="216" r="3.5" class="fillA sA s5"/>
<circle cx="362" cy="209.2" r="3.5" class="fillA sA s6"/>
<polyline points="102,243.2 154,236.4 206,222.8 258,195.6 310,141.2 362,32.4" class="dash sB s14"/>
<circle cx="102" cy="243.2" r="3.5" class="fillB sB s8"/>
<circle cx="154" cy="236.4" r="3.5" class="fillB sB s9"/>
<circle cx="206" cy="222.8" r="3.5" class="fillB sB s10"/>
<circle cx="258" cy="195.6" r="3.5" class="fillB sB s11"/>
<circle cx="310" cy="141.2" r="3.5" class="fillB sB s12"/>
<circle cx="362" cy="32.4" r="3.5" class="fillB sB s13"/>
<text x="372" y="213.2" class="num tA s7" text-anchor="start">12</text>
<text x="372" y="36.4" class="num tB s14" text-anchor="start">64</text>
<text x="330" y="198" class="bn tA s7" text-anchor="middle">সমান্তর</text>
<text x="282" y="120.8" class="bn tB s14" text-anchor="end">গুণোত্তর</text>
</svg>
:::

নিচের উদাহরণে একই সমস্যায় দুই রকম ধারাই লাগে।

::: example উদাহরণ ১২
পলাশ সরকার $2005$ সালের জানুয়ারিতে বার্ষিক $120000$ টাকা বেতনে চাকরিতে যোগ দিলেন। প্রতি বছর তাঁর বেতন $5000$ টাকা বাড়ে। প্রতি বছর বেতনের $10\%$ ভবিষ্যতহবিলের জন্য কাটা হয়। তিনি বেতন থেকে প্রতি বছরের শেষে $12000$ টাকা একটি ব্যাংকে জমা রাখেন, চক্রবৃদ্ধি মুনাফার হার বার্ষিক $12\%$। তিনি $2030$ সালের $31$ ডিসেম্বর অবসরে যাবেন।

(ক) তাঁর মূল বেতন কোন ধরনের ধারা মেনে চলে? ধারাটি লেখো।

(খ) ভবিষ্যতহবিল বাদে চাকরিজীবনে তিনি বেতন হিসেবে মোট কত টাকা পাবেন?

(গ) $2031$ সালের $31$ ডিসেম্বর ব্যাংকে মুনাফাসহ তাঁর মোট কত টাকা জমা হবে?

::: sol
**(ক)** প্রতি বছর একই পরিমাণ $5000$ টাকা *যোগ* হয়, তাই মূল বেতন **সমান্তর ধারা** মেনে চলে। প্রথম পদ $120000$, সাধারণ অন্তর $5000$।

দ্বিতীয় পদ $=120000+5000=125000$, তৃতীয় পদ $=125000+5000=130000$।

$\therefore$ ধারাটি $120000+125000+130000+\cdots$

**(খ)** $2005$ সালের শুরু থেকে $2030$ সালের শেষ পর্যন্ত চাকরিকাল $2030-2005+1=26$ বছর।

$10\%$ কাটার পর হাতে থাকে বেতনের $90\%$:

- প্রথম বছর: $120000\times\frac{90}{100}=108000$ টাকা
- দ্বিতীয় বছর: $125000\times\frac{90}{100}=112500$ টাকা
- তৃতীয় বছর: $130000\times\frac{90}{100}=117000$ টাকা

প্রাপ্ত ধারা $108000+112500+117000+\cdots$ সমান্তর; $a=108000$, $d=4500$, $n=26$।

$$\begin{aligned}
S_{26} &= \frac{26}{2}\{2\times108000+(26-1)\times4500\} \\
&= 13(216000+112500) \\
&= 13\times328500 = 4270500
\end{aligned}$$

$\therefore$ তিনি মোট $4270500$ টাকা পাবেন।

**(গ)** জমা হয় প্রতি বছরের *শেষে*। তাই $2005$ সালের শেষে রাখা টাকা $2031$ সালের শেষ পর্যন্ত $2031-2005=26$ বছর মুনাফা পায়, $2006$ সালের টাকা $25$ বছর, আর $2030$ সালের শেষ জমাটি মাত্র $1$ বছর।

চক্রবৃদ্ধি মূলধন $C=P(1+r)^n$ (এখানে $r$ হলো মুনাফার হার, সাধারণ অনুপাত নয়) অনুযায়ী $12000$ টাকা $1$ বছরে হয় $12000\left(1+\dfrac{12}{100}\right)=12000\times1.12$ টাকা, $2$ বছরে $12000\times(1.12)^2$ টাকা, এভাবে $26$ বছরে $12000\times(1.12)^{26}$ টাকা।

::: fig চিত্র: কোন বছরের জমা কত বছর মুনাফা পায় ($12000$ টাকার $26$টি কিস্তি)
<svg viewBox="0 0 560 262" width="540" class="anim">
<line x1="50" y1="40" x2="50" y2="226" class="grid"/>
<text x="50" y="28" class="num" text-anchor="middle">2005</text>
<line x1="110" y1="40" x2="110" y2="226" class="grid"/>
<text x="110" y="28" class="num" text-anchor="middle">2006</text>
<line x1="170" y1="40" x2="170" y2="226" class="grid"/>
<text x="170" y="28" class="num" text-anchor="middle">2007</text>
<line x1="330" y1="40" x2="330" y2="226" class="grid"/>
<text x="330" y="28" class="num" text-anchor="middle">2030</text>
<line x1="390" y1="40" x2="390" y2="226" class="grid"/>
<text x="390" y="28" class="num" text-anchor="middle">2031</text>
<text x="250" y="28" class="num" text-anchor="middle">⋯</text>
<text x="20" y="12" class="bn small" text-anchor="start">বছরের শেষ (31 ডিসেম্বর)</text>
<text x="480" y="28" class="bn small" text-anchor="middle">2031 শেষে মান (টাকা)</text>
<line x1="50" y1="64" x2="387" y2="64" class="aux arrow s1"/>
<circle cx="50" cy="64" r="3.5" class="dot s1"/>
<text x="220" y="57" class="bn small s1" text-anchor="middle">26 বছর</text>
<text x="480" y="69" class="num s1" text-anchor="middle">12000 × (1.12)<tspan dy="-5" font-size="10">26</tspan></text>
<line x1="110" y1="102" x2="387" y2="102" class="aux arrow s2"/>
<circle cx="110" cy="102" r="3.5" class="dot s2"/>
<text x="250" y="95" class="bn small s2" text-anchor="middle">25 বছর</text>
<text x="480" y="107" class="num s2" text-anchor="middle">12000 × (1.12)<tspan dy="-5" font-size="10">25</tspan></text>
<line x1="170" y1="140" x2="387" y2="140" class="aux arrow s3"/>
<circle cx="170" cy="140" r="3.5" class="dot s3"/>
<text x="280" y="133" class="bn small s3" text-anchor="middle">24 বছর</text>
<text x="480" y="145" class="num s3" text-anchor="middle">12000 × (1.12)<tspan dy="-5" font-size="10">24</tspan></text>
<text x="220" y="178" class="num big s4" text-anchor="middle">⋮</text>
<text x="480" y="178" class="num big s4" text-anchor="middle">⋮</text>
<line x1="330" y1="212" x2="387" y2="212" class="hl arrow s5"/>
<circle cx="330" cy="212" r="3.5" class="dot s5"/>
<text x="360" y="205" class="bn small s5" text-anchor="middle">1 বছর</text>
<text x="480" y="217" class="num s5" text-anchor="middle">12000 × 1.12</text>
<line x1="412" y1="230" x2="548" y2="230" class="thin s6"/>
<text x="480" y="250" class="bn small tB s6" text-anchor="middle">যোগফল = মোট জমা</text>
</svg>
:::


শেষ কিস্তি থেকে প্রথম কিস্তির দিকে যোগ করলে মোট টাকা

$$12000\{1.12+(1.12)^2+(1.12)^3+\cdots+(1.12)^{26}\}$$

বন্ধনীর ভেতরে গুণোত্তর ধারা; প্রথম পদ $1.12$, সাধারণ অনুপাত $1.12>1$, পদসংখ্যা $26$। ক্যালকুলেটরে $(1.12)^{26}\approx19.04007$।

$$\begin{aligned}
\text{মোট} &= 12000\times1.12\times\frac{(1.12)^{26}-1}{1.12-1} \\
&\approx 12000\times1.12\times\frac{18.04007}{0.12} \\
&\approx 2020488
\end{aligned}$$

$\therefore$ ব্যাংকে মোট জমা হবে প্রায় $2020488$ টাকা।

(পাঠ্যবইয়ে $18.04007$-কে সংক্ষেপে $18.04$ লেখা হয়েছে। ঠিক $18.04$ বসালে পাবে $2020480$ টাকা; $2020488$ পেতে দশমিকের পরের বাকি অঙ্কগুলোও রাখতে হয়।)

**উত্তর:** (ক) সমান্তর ধারা, $120000+125000+130000+\cdots$; (খ) $4270500$ টাকা; (গ) $2020488$ টাকা (প্রায়)
:::
:::

::: warn
বছরের হিসাবে দুই রকম গণনা আলাদা রাখো। **কতটি বেতন** গুনতে দুই প্রান্তের বছরই ধরতে হয়, তাই $2030-2005+1=26$। **কত বছর মুনাফা** গুনতে এক বছরের শেষ থেকে আরেক বছরের শেষের ব্যবধান লাগে, তাই $2031-2005=26$, এখানে $+1$ নেই।
:::
