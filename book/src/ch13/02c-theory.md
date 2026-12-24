### প্রথম $n$ সংখ্যক স্বাভাবিক সংখ্যার সমষ্টি

::: concept বিন্দু সাজিয়ে দেখা
$1+2+3+4+5$ কে সিঁড়ির মতো সাজাও। একই মাপের আরেকটি সিঁড়ি উল্টো করে পাশে বসালে $5$ সারি ও $6$ কলামের আয়ত হয়। আয়তে মোট বিন্দু $5\times 6=30$টি, তাই একটি সিঁড়িতে $15$টি।
:::

::: fig চিত্র: $1+2+3+4+5=\dfrac{5\times 6}{2}=15$
<svg viewBox="0 0 460 208" width="430" class="anim">
<circle cx="70" cy="40" r="10" class="fillA sA s1"/>
<circle cx="100" cy="40" r="10" class="fillB sB s7"/>
<circle cx="130" cy="40" r="10" class="fillB sB s7"/>
<circle cx="160" cy="40" r="10" class="fillB sB s7"/>
<circle cx="190" cy="40" r="10" class="fillB sB s7"/>
<circle cx="220" cy="40" r="10" class="fillB sB s7"/>
<text x="48" y="45" class="num tA s1" text-anchor="end">1</text>
<text x="244" y="45" class="num tB s7" text-anchor="start">5</text>
<circle cx="70" cy="70" r="10" class="fillA sA s2"/>
<circle cx="100" cy="70" r="10" class="fillA sA s2"/>
<circle cx="130" cy="70" r="10" class="fillB sB s8"/>
<circle cx="160" cy="70" r="10" class="fillB sB s8"/>
<circle cx="190" cy="70" r="10" class="fillB sB s8"/>
<circle cx="220" cy="70" r="10" class="fillB sB s8"/>
<text x="48" y="75" class="num tA s2" text-anchor="end">2</text>
<text x="244" y="75" class="num tB s8" text-anchor="start">4</text>
<circle cx="70" cy="100" r="10" class="fillA sA s3"/>
<circle cx="100" cy="100" r="10" class="fillA sA s3"/>
<circle cx="130" cy="100" r="10" class="fillA sA s3"/>
<circle cx="160" cy="100" r="10" class="fillB sB s9"/>
<circle cx="190" cy="100" r="10" class="fillB sB s9"/>
<circle cx="220" cy="100" r="10" class="fillB sB s9"/>
<text x="48" y="105" class="num tA s3" text-anchor="end">3</text>
<text x="244" y="105" class="num tB s9" text-anchor="start">3</text>
<circle cx="70" cy="130" r="10" class="fillA sA s4"/>
<circle cx="100" cy="130" r="10" class="fillA sA s4"/>
<circle cx="130" cy="130" r="10" class="fillA sA s4"/>
<circle cx="160" cy="130" r="10" class="fillA sA s4"/>
<circle cx="190" cy="130" r="10" class="fillB sB s10"/>
<circle cx="220" cy="130" r="10" class="fillB sB s10"/>
<text x="48" y="135" class="num tA s4" text-anchor="end">4</text>
<text x="244" y="135" class="num tB s10" text-anchor="start">2</text>
<circle cx="70" cy="160" r="10" class="fillA sA s5"/>
<circle cx="100" cy="160" r="10" class="fillA sA s5"/>
<circle cx="130" cy="160" r="10" class="fillA sA s5"/>
<circle cx="160" cy="160" r="10" class="fillA sA s5"/>
<circle cx="190" cy="160" r="10" class="fillA sA s5"/>
<circle cx="220" cy="160" r="10" class="fillB sB s11"/>
<text x="48" y="165" class="num tA s5" text-anchor="end">5</text>
<text x="244" y="165" class="num tB s11" text-anchor="start">1</text>
<path d="M85 25 V55 H115 V85 H145 V115 H175 V145 H205 V175" pathLength="1" class="hl draw s6"/>
<text x="145" y="196" class="bn s12" text-anchor="middle">প্রতি সারিতে n + 1 = 6টি</text>
<text x="290" y="84" class="bn tA s6" text-anchor="start">নীল: 1+2+3+4+5</text>
<text x="290" y="110" class="bn tB s11" text-anchor="start">কমলা: 5+4+3+2+1</text>
<text x="290" y="136" class="bn s12" text-anchor="start">মোট 5 × 6 = 30</text>
<text x="290" y="162" class="bn b s12" text-anchor="start">এক ভাগ = 15</text>
</svg>
:::

একই কৌশলে প্রথম $n$ সংখ্যক স্বাভাবিক সংখ্যার সমষ্টি $S_n$ বের করি।

$$\begin{aligned}
S_n &= 1+2+3+\cdots+(n-1)+n \quad\ldots (1) \\
S_n &= n+(n-1)+(n-2)+\cdots+2+1 \quad\ldots (2)
\end{aligned}$$

$(1)$ ও $(2)$ যোগ করে,

$$\begin{aligned}
2S_n &= (n+1)+(n+1)+\cdots+(n+1) \quad [n \text{ সংখ্যক পদ}] \\
\text{বা, } 2S_n &= n(n+1) \\
\therefore S_n &= \frac{n(n+1)}{2}
\end{aligned}$$

::: formula প্রথম $n$ সংখ্যক স্বাভাবিক সংখ্যার সমষ্টি
$$1+2+3+\cdots+n=\frac{n(n+1)}{2}$$
:::

সমষ্টির সাধারণ সূত্র $(4)$-এ $a=1$, $d=1$ বসালেও একই ফল আসে: $\dfrac n2\{2+(n-1)\}=\dfrac{n(n+1)}{2}$।

::: example উদাহরণ ৩
প্রথম $50$টি স্বাভাবিক সংখ্যার যোগফল নির্ণয় করো।

::: sol
এখানে $n=50$।

$$\begin{aligned}
S_{50} &= \frac{50(50+1)}{2} \\
&= 25\times 51 \\
&= 1275
\end{aligned}$$

**উত্তর:** $1275$
:::
:::

::: example উদাহরণ ৪
$1+2+3+4+\cdots+99=$ কত?

::: sol
প্রথম পদ $a=1$, সাধারণ অন্তর $d=2-1=1$ এবং শেষ পদ $p=99$। এটি একটি সমান্তর ধারা।

**পদসংখ্যা:** ধরি, $n$ তম পদ $=99$।

$$\begin{aligned}
a+(n-1)d &= 99 \\
\text{বা, } 1+(n-1)\times 1 &= 99 \\
\text{বা, } 1+n-1 &= 99 \\
\therefore n &= 99
\end{aligned}$$

**সমষ্টি:** সূত্র $(4)$ থেকে

$$\begin{aligned}
S_{99} &= \frac{99}{2}\{2\times 1+(99-1)\times 1\} \\[6pt]
&= \frac{99}{2}(2+98) \\[6pt]
&= \frac{99\times 100}{2} \\
&= 4950
\end{aligned}$$

**বিকল্প পদ্ধতি:** শেষ পদ জানা, তাই সূত্র $(3)$ থেকে

$$S_{99}=\frac{99}{2}(1+99)=\frac{99\times 100}{2}=4950$$

**উত্তর:** $4950$
:::
:::

::: example উদাহরণ ৫
$7+12+17+\cdots$ ধারাটির প্রথম $30$টি পদের সমষ্টি কত?

::: sol
$a=7$ এবং $d=12-7=17-12=5$; এটি সমান্তর ধারা। পদসংখ্যা $n=30$। শেষ পদ জানা নেই, তাই সূত্র $(4)$ ব্যবহার করি।

$$\begin{aligned}
S_{30} &= \frac{30}{2}\{2\times 7+(30-1)\times 5\} \\
&= 15(14+29\times 5) \\
&= 15(14+145) \\
&= 15\times 159 \\
&= 2385
\end{aligned}$$

**উত্তর:** $2385$
:::
:::

::: steps শেষ পদ দেওয়া ধারার যোগফল বের করার ধাপ
1. **$a$, $d$, $p$ লেখো:** চিহ্নসহ।
2. **পদসংখ্যা বের করো:** $a+(n-1)d=p$ থেকে $n$।
3. **যোগ করো:** $S_n=\dfrac n2(a+p)$।
:::

::: example অতিরিক্ত উদাহরণ ৬: পদ কমতে থাকলে
$20+17+14+\cdots-10$ ধারাটির সমষ্টি নির্ণয় করো।

::: sol
$a=20$, $d=17-20=-3$ এবং শেষ পদ $p=-10$।

$$\begin{aligned}
20+(n-1)(-3) &= -10 \\
\text{বা, } 20-3n+3 &= -10 \\
\text{বা, } {-3n} &= -33 \\
\therefore n &= 11
\end{aligned}$$

$$S_{11}=\frac{11}{2}\{20+(-10)\}=\frac{11}{2}\times 10=55$$

**উত্তর:** $55$
:::
:::

::: example উদাহরণ ৬
রশিদ বেতন থেকে প্রথম মাসে $1200$ টাকা সঞ্চয় করেন। পরের প্রতি মাসে তিনি আগের মাসের চেয়ে $100$ টাকা বেশি সঞ্চয় করেন।

(ক) সমস্যাটিকে $n$ সংখ্যক পদ পর্যন্ত ধারায় প্রকাশ করো।

(খ) তিনি $18$ তম মাসে কত টাকা এবং প্রথম $18$ মাসে মোট কত টাকা সঞ্চয় করেন?

(গ) তিনি কত বছরে মোট $106200$ টাকা সঞ্চয় করেন?

::: sol
::: fig চিত্র: রশিদের মাসিক সঞ্চয় (বাছাই করা কয়েকটি মাস)
<svg viewBox="0 0 490 254" width="430" class="anim">
<line x1="60" y1="66" x2="460" y2="66" class="grid"/>
<line x1="60" y1="102" x2="460" y2="102" class="grid"/>
<line x1="60" y1="138" x2="460" y2="138" class="grid"/>
<line x1="60" y1="174" x2="460" y2="174" class="grid"/>
<line x1="60" y1="210" x2="470" y2="210" class="axis arrow"/>
<line x1="60" y1="210" x2="60" y2="14" class="axis arrow"/>
<text x="54" y="178.0" class="num small" text-anchor="end">1000</text>
<text x="54" y="142.0" class="num small" text-anchor="end">2000</text>
<text x="54" y="106.00000000000001" class="num small" text-anchor="end">3000</text>
<text x="54" y="70.0" class="num small" text-anchor="end">4000</text>
<rect x="80" y="166.8" width="36" height="43.2" class="fillA sA s1"/>
<text x="98" y="160.8" class="num b s1" text-anchor="middle">1200</text>
<text x="98" y="226" class="num s1" text-anchor="middle">1</text>
<rect x="130" y="163.2" width="36" height="46.8" class="fillA sA s2"/>
<text x="148" y="157.2" class="num b s2" text-anchor="middle">1300</text>
<text x="148" y="226" class="num s2" text-anchor="middle">2</text>
<rect x="180" y="159.6" width="36" height="50.4" class="fillA sA s3"/>
<text x="198" y="153.6" class="num b s3" text-anchor="middle">1400</text>
<text x="198" y="226" class="num s3" text-anchor="middle">3</text>
<rect x="275" y="105.6" width="36" height="104.4" class="fillB sB s4"/>
<text x="293" y="99.60000000000001" class="num b s4" text-anchor="middle">2900</text>
<text x="293" y="226" class="num s4" text-anchor="middle">18</text>
<rect x="370" y="40.8" width="36" height="169.2" class="fillB sB s5"/>
<text x="388" y="34.80000000000001" class="num b s5" text-anchor="middle">4700</text>
<text x="388" y="226" class="num s5" text-anchor="middle">36</text>
<text x="246" y="204" class="num s4" text-anchor="middle">…</text>
<text x="341" y="204" class="num s5" text-anchor="middle">…</text>
<text x="260" y="246" class="bn" text-anchor="middle">মাস</text>
<text x="70" y="20" class="bn small" text-anchor="start">সঞ্চয় (টাকা)</text>
</svg>
:::

**(ক)** প্রতি মাসে সঞ্চয় সমান পরিমাণে বাড়ে, তাই সঞ্চয়গুলো সমান্তর ধারা গঠন করে। এখানে $a=1200$, $d=100$।

দ্বিতীয় পদ $=1200+100=1300$ এবং তৃতীয় পদ $=1300+100=1400$।

$$\begin{aligned}
n \text{ তম পদ} &= a+(n-1)d \\
&= 1200+(n-1)\times 100 \\
&= 1200+100n-100 \\
&= 1100+100n
\end{aligned}$$

$\therefore$ ধারাটি $1200+1300+1400+\cdots+(1100+100n)$

(পাঠ্যবইয়ের ২৫৪ পৃষ্ঠায় ধারাটির শেষ পদ $(1100-100n)$ ছাপা হয়েছে; সঠিক রূপ $(1100+100n)$।)

**(খ)** $18$ তম মাসের সঞ্চয় হলো $18$ তম পদ:

$$1200+(18-1)\times 100=1200+1700=2900 \text{ টাকা}$$

প্রথম $18$ মাসের মোট সঞ্চয় হলো $18$টি পদের সমষ্টি:

$$\begin{aligned}
S_{18} &= \frac{18}{2}\{2\times 1200+(18-1)\times 100\} \\
&= 9(2400+1700) \\
&= 9\times 4100 \\
&= 36900 \text{ টাকা}
\end{aligned}$$

**(গ)** ধরি, $n$ মাসে মোট $106200$ টাকা সঞ্চয় হয়। তাহলে $S_n=106200$।

$$\begin{aligned}
\frac{n}{2}\{2\times 1200+(n-1)\times 100\} &= 106200 \\
\text{বা, } n(2400+100n-100) &= 212400 \\
\text{বা, } 100n^2+2300n-212400 &= 0 \\
\text{বা, } n^2+23n-2124 &= 0 \quad [100 \text{ দিয়ে ভাগ করে}] \\
\text{বা, } n^2+59n-36n-2124 &= 0 \\
\text{বা, } n(n+59)-36(n+59) &= 0 \\
\text{বা, } (n+59)(n-36) &= 0
\end{aligned}$$

$\therefore n=-59$ অথবা $n=36$। মাসের সংখ্যা ঋণাত্মক হতে পারে না, তাই $n=36$।

$36$ মাস $=\dfrac{36}{12}$ বছর $=3$ বছর।

**উত্তর:** (ক) $1200+1300+1400+\cdots+(1100+100n)$; (খ) $2900$ টাকা ও $36900$ টাকা; (গ) $3$ বছর।
:::
:::

::: warn "$18$ তম মাসে" আর "প্রথম $18$ মাসে" এক কথা নয়
"$18$ তম মাসে" বললে শুধু একটি পদ, $a+(n-1)d$ বের করতে হয়। "প্রথম $18$ মাসে মোট" বললে $18$টি পদের সমষ্টি, $S_n$ বের করতে হয়।
:::

::: tree সমান্তর ধারার অঙ্কে কী চাওয়া হয়েছে
- **সমান্তর ধারা**
  - **একটি পদ** — $n$ তম পদ $=a+(n-1)d$
    - **মান চাই** — $n$ বসাও
    - **কততম চাই** — $n$ এর সমীকরণ সমাধান করো
  - **অনেক পদের যোগফল**
    - **শেষ পদ জানা** — $S_n=\dfrac n2(a+p)$
    - **$d$ জানা** — $S_n=\dfrac n2\{2a+(n-1)d\}$
    - **$1+2+\cdots+n$** — $\dfrac{n(n+1)}2$
:::
