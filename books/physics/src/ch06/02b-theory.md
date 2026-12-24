### তিন সহগের সম্পর্ক: $\beta=2\alpha$ ও $\gamma=3\alpha$

$\alpha$ খুব ছোট সংখ্যা বলে $\beta$ আর $\gamma$ আলাদা করে মাপার দরকার হয় না; $\alpha$ জানলেই বাকি দুটি বের করা যায়। নিচে $\Delta T=T_2-T_1$ ধরা হয়েছে।

::: concept কয় দিকে বাড়ছে, গুনে ফেলো
দণ্ড বাড়ে $1$ দিকে, পাত বাড়ে $2$ দিকে, কিউব বাড়ে $3$ দিকে। প্রতিটি দিকের জন্য একটি করে $\alpha$। তাই সহগগুলো দাঁড়ায় $\alpha$, $2\alpha$ ও $3\alpha$।
:::

#### $\beta=2\alpha$ প্রতিপাদন

::: fig চিত্র: বর্গের ক্ষেত্রফল বাড়ে মূলত দুই পাশের দুটি ফালিতে (ফালির প্রস্থ বড় করে আঁকা)
<svg viewBox="0 0 500 300" width="450" class="anim">
<rect x="70" y="84" width="170" height="170" class="fillA sA s1"/>
<rect x="240" y="84" width="24" height="170" class="fillB sB s2"/>
<rect x="70" y="60" width="170" height="24" class="fillB sB s3"/>
<rect x="240" y="60" width="24" height="24" class="fillRed s4"/>
<text x="155" y="165" class="bn s1" text-anchor="middle">আদি ক্ষেত্রফল</text>
<text x="155" y="187" class="lbl s1" text-anchor="middle">A₁ = L₁²</text>
<line x1="70" y1="270" x2="240" y2="270" class="arrow2 sA s1"/>
<text x="155" y="288" class="lbl s1" text-anchor="middle">L₁</text>
<text x="256" y="288" class="lbl s2 tB" text-anchor="start">αL₁ΔT</text>
<line x1="252" y1="256" x2="262" y2="276" class="lead s2"/>
<line x1="54" y1="84" x2="54" y2="254" class="arrow2 sA s1"/>
<text x="38" y="173" class="lbl s1" text-anchor="middle">L₁</text>
<line x1="320" y1="78" x2="259" y2="72" class="lead s4"/>
<text x="325" y="72" class="bn s4" text-anchor="start">কোণের ছোট বর্গ:</text>
<text x="325" y="92" class="bn s4 tB" text-anchor="start">α²L₁²(ΔT)² (নগণ্য)</text>
<line x1="320" y1="160" x2="259" y2="160" class="lead s2"/>
<text x="325" y="156" class="bn s2" text-anchor="start">ডান পাশের ফালি:</text>
<text x="325" y="176" class="lbl s2 tB" text-anchor="start">L₁ × αL₁ΔT</text>
<line x1="130" y1="34" x2="130" y2="68" class="lead s3"/>
<text x="130" y="26" class="bn s3" text-anchor="middle">ওপরের ফালি: L₁ × αL₁ΔT</text>
</svg>
:::

ধরো, $T_1$ তাপমাত্রায় একটি বর্গাকার পাতের বাহু $L_1$, তাই ক্ষেত্রফল $A_1=L_1^2$। তাপমাত্রা $T_2$ হলে বাহু হয় $L_2=L_1+\alpha L_1\Delta T$।

::: steps ধাপে ধাপে
1. **নতুন ক্ষেত্রফল লেখো:** $A_2=L_2^2=[L_1+\alpha L_1\Delta T]^2$
2. **বর্গ ভাঙো:** $A_2=L_1^2+2\alpha L_1^2\Delta T+\alpha^2L_1^2(\Delta T)^2$
3. **$L_1^2=A_1$ বসাও:** $A_2=A_1+2\alpha A_1\Delta T+\alpha^2A_1(\Delta T)^2$
4. **নগণ্য পদ বাদ দাও:** $\alpha$ খুব ছোট, $\alpha^2$ আরও অনেক ছোট। তাই $A_2=A_1+2\alpha A_1\Delta T$
5. **সংজ্ঞার সাথে মেলাও:** $A_2=A_1+\beta A_1\Delta T$। দুটি তুলনা করলে $\beta=2\alpha$
:::

::: concept সত্যিই কি $\alpha^2$ বাদ দেওয়া যায়?
তামার পাতে $\Delta T=100\,\mathrm{K}$ নিয়ে দেখো। $\alpha\Delta T=1.67\times10^{-3}$।

- রাখা পদ: $2\alpha\Delta T=3.34\times10^{-3}$
- বাদ দেওয়া পদ: $(\alpha\Delta T)^2\approx2.79\times10^{-6}$

বাদ দেওয়া অংশটি রাখা অংশের প্রায় $1200$ ভাগের এক ভাগ। তাই হিসাবে কোনো ক্ষতি হয় না।
:::

#### $\gamma=3\alpha$ প্রতিপাদন

::: fig চিত্র: কিউবের আয়তন বাড়ে মূলত তিন দিকের তিনটি পাতলা পাতে (বোঝার জন্য আলাদা করে আঁকা)
<svg viewBox="0 0 520 280" width="480" class="anim">
<polygon points="230,40 307.9,85 230,130 152.1,85" class="s1" style="fill:#dceefb;stroke:#1f4e79"/><polygon points="152.1,175 230,220 230,130 152.1,85" class="s1" style="fill:#a9d2f3;stroke:#1f4e79"/><polygon points="307.9,175 230,220 230,130 307.9,85" class="s1" style="fill:#7fb8e6;stroke:#1f4e79"/>
<polygon points="230,15 307.9,60 230,105 152.1,60" class="s2" style="fill:#ffe6c7;stroke:#1f4e79"/><polygon points="152.1,69 230,114 230,105 152.1,60" class="s2" style="fill:#ffc98a;stroke:#1f4e79"/><polygon points="307.9,69 230,114 230,105 307.9,60" class="s2" style="fill:#f7ad5c;stroke:#1f4e79"/>
<polygon points="138.2,93 216.1,138 208.3,142.5 130.4,97.5" class="s3" style="fill:#ffe6c7;stroke:#1f4e79"/><polygon points="130.4,187.5 208.3,232.5 208.3,142.5 130.4,97.5" class="s3" style="fill:#ffc98a;stroke:#1f4e79"/><polygon points="216.1,228 208.3,232.5 208.3,142.5 216.1,138" class="s3" style="fill:#f7ad5c;stroke:#1f4e79"/>
<polygon points="321.8,93 329.6,97.5 251.7,142.5 243.9,138" class="s4" style="fill:#ffe6c7;stroke:#1f4e79"/><polygon points="243.9,228 251.7,232.5 251.7,142.5 243.9,138" class="s4" style="fill:#ffc98a;stroke:#1f4e79"/><polygon points="329.6,187.5 251.7,232.5 251.7,142.5 329.6,97.5" class="s4" style="fill:#f7ad5c;stroke:#1f4e79"/>
<line x1="385" y1="40" x2="272.9" y2="57.8" class="lead s2"/>
<text x="390" y="36" class="bn s2 b" text-anchor="start">ওপরের পাত</text>
<text x="390" y="55" class="lbl s2 tB" text-anchor="start">L₁² × αL₁ΔT</text>
<line x1="385" y1="159.5" x2="314" y2="151.5" class="lead s4"/>
<text x="390" y="155.5" class="bn s4 b" text-anchor="start">ডান পাশের পাত</text>
<text x="390" y="174.5" class="lbl s4 tB" text-anchor="start">L₁² × αL₁ΔT</text>
<line x1="108" y1="151" x2="138.2" y2="147" class="lead s3"/>
<text x="104" y="145" class="bn s3 b" text-anchor="end">বাঁ পাশের পাত</text>
<text x="104" y="164" class="lbl s3 tB" text-anchor="end">L₁² × αL₁ΔT</text>
<text x="230" y="268" class="bn s5" text-anchor="middle">মাঝে আদি কিউব V₁ = L₁³; তিনটি পাত মিলে বাড়ে 3αL₁³ΔT</text>
</svg>
:::

ধরো, $T_1$ তাপমাত্রায় একটি কিউবের দৈর্ঘ্য, প্রস্থ ও উচ্চতা প্রত্যেকটি $L_1$, তাই $V_1=L_1^3$।

::: steps ধাপে ধাপে
1. **নতুন আয়তন লেখো:** $V_2=L_2^3=[L_1+\alpha L_1\Delta T]^3$
2. **ঘন ভাঙো:** $V_2=L_1^3+3\alpha L_1^3\Delta T+3\alpha^2L_1^3(\Delta T)^2+\alpha^3L_1^3(\Delta T)^3$
3. **নগণ্য পদ বাদ দাও:** $\alpha^2$ ও $\alpha^3$ যুক্ত পদ বাদ দিলে $V_2=L_1^3+3\alpha L_1^3\Delta T$
4. **$L_1^3=V_1$ বসাও:** $V_2=V_1+3\alpha V_1\Delta T$
5. **সংজ্ঞার সাথে মেলাও:** $V_2=V_1+\gamma V_1\Delta T$। দুটি তুলনা করলে $\gamma=3\alpha$
:::

::: formula তিন সহগের সম্পর্ক
$$\beta=2\alpha\qquad\qquad\gamma=3\alpha$$
$$\alpha:\beta:\gamma=1:2:3\qquad\text{অর্থাৎ}\qquad \alpha=\frac{\beta}{2}=\frac{\gamma}{3}$$
:::

::: compare $\alpha$, $\beta$ ও $\gamma$ পাশাপাশি
| বৈশিষ্ট্য | $\alpha$ | $\beta$ | $\gamma$ |
|---|---|---|---|
| নাম | দৈর্ঘ্য প্রসারণ সহগ | ক্ষেত্রফল প্রসারণ সহগ | আয়তন প্রসারণ সহগ |
| কী বাড়ে | দৈর্ঘ্য | ক্ষেত্রফল | আয়তন |
| কয় দিকের প্রসারণ | $1$ | $2$ | $3$ |
| সূত্র | $\dfrac{L_2-L_1}{L_1\Delta T}$ | $\dfrac{A_2-A_1}{A_1\Delta T}$ | $\dfrac{V_2-V_1}{V_1\Delta T}$ |
| $\alpha$-এর সাথে সম্পর্ক | $\alpha$ | $2\alpha$ | $3\alpha$ |
| একক | $\mathrm{K^{-1}}$ | $\mathrm{K^{-1}}$ | $\mathrm{K^{-1}}$ |
| তামার মান $(\mathrm{K^{-1}})$ | $16.7\times10^{-6}$ | $33.4\times10^{-6}$ | $50.1\times10^{-6}$ |
:::

::: tip মনে রাখার উপায়: “দৈ-ক্ষে-আ = ১-২-৩”
**দৈ**র্ঘ্য, **ক্ষে**ত্রফল, **আ**য়তন — এককে $\mathrm{m}$-এর ঘাত যথাক্রমে $1,2,3$ ($\mathrm{m},\mathrm{m^2},\mathrm{m^3}$)। $\alpha$-এর গুণকও ঠিক তা-ই: $1\alpha,\ 2\alpha,\ 3\alpha$।
:::

::: example বাড়তি উদাহরণ ২
$20^\circ\mathrm{C}$ তাপমাত্রায় একটি বর্গাকার তামার পাতের বাহু $0.5\,\mathrm{m}$। তাপমাত্রা $100^\circ\mathrm{C}$ করলে ক্ষেত্রফল কত বাড়বে? (তামার $\alpha=16.7\times10^{-6}\,\mathrm{K^{-1}}$)

::: sol
**দেওয়া আছে:** $A_1=(0.5\,\mathrm{m})^2=0.25\,\mathrm{m^2}$, $T_2-T_1=100-20=80\,\mathrm{K}$

**নির্ণেয়:** ক্ষেত্রফল বৃদ্ধি $A_2-A_1$

**সূত্র ও হিসাব:**
$$\begin{aligned}
\beta &= 2\alpha = 2\times16.7\times10^{-6} = 33.4\times10^{-6}\,\mathrm{K^{-1}} \\
A_2-A_1 &= \beta A_1(T_2-T_1) \\
&= 33.4\times10^{-6}\times0.25\times80\,\mathrm{m^2} \\
&= 6.68\times10^{-4}\,\mathrm{m^2}
\end{aligned}$$
**উত্তর:** ক্ষেত্রফল $6.68\times10^{-4}\,\mathrm{m^2}$ (অর্থাৎ $6.68\,\mathrm{cm^2}$) বাড়বে।
:::
:::
