### কোণ নির্ণয়ের উদাহরণ

::: steps অজানা কোণ বের করার ধাপ
1. **সমান্তরাল রেখা চেনো:** কোন দুটি রেখা সমান্তরাল আর কোনটি ছেদক, দেখে নাও।
2. **জোড়ার নাম দাও:** জানা ও অজানা কোণের জোড়াটি F, Z, নাকি C আকারের?
3. **সম্পর্ক লেখো:** F বা Z হলে "সমান", C হলে "সমষ্টি $180^\circ$"।
4. **সরাসরি জোড়া না হলে:** মাঝে বিপ্রতীপ কোণ বা এক সরলরেখার ওপরের সন্নিহিত কোণ ব্যবহার করো।
:::

::: example অতিরিক্ত উদাহরণ: একটি কোণ থেকে বাকি সাতটি
প্রথম চিত্রে $AB\parallel CD$ এবং $\angle 2=65^\circ$ হলে বাকি সাতটি কোণ নির্ণয় করো।

::: sol
::: fig চিত্র: $\angle 2=65^\circ$ জানা
<svg viewBox="0 0 410 250" width="360" class="anim">
<line x1="40" y1="85" x2="370" y2="85" pathLength="1" class="draw s1"/>
<line x1="40" y1="165" x2="370" y2="165" pathLength="1" class="draw s1"/>
<text x="28" y="90" class="lbl s1" text-anchor="middle">A</text>
<text x="382" y="90" class="lbl s1" text-anchor="middle">B</text>
<text x="28" y="170" class="lbl s1" text-anchor="middle">C</text>
<text x="382" y="170" class="lbl s1" text-anchor="middle">D</text>
<line x1="155.2" y1="223.9" x2="249.6" y2="21.6" pathLength="1" class="hl draw s2"/>
<text x="255.1" y="14.8" class="lbl s2" text-anchor="middle">F</text>
<text x="149.7" y="240.7" class="lbl s2" text-anchor="middle">E</text>
<circle cx="220" cy="85" r="2.5" class="dot s3"/>
<circle cx="182.7" cy="165" r="2.5" class="dot s3"/>
<text x="210.5" y="74.7" class="lbl s3" text-anchor="middle">P</text>
<text x="192.2" y="185.3" class="lbl s3" text-anchor="middle">Q</text>
<path d="M 220 85 L 238 85 A 18 18 0 0 0 227.6 68.7 Z" class="fillB s4" stroke="none"/>
<path d="M 238 85 A 18 18 0 0 0 227.6 68.7" class="arc s4"/>
<text x="251.2" y="72" class="num s4" text-anchor="middle">65°</text>
</svg>
:::

**$P$ বিন্দুতে:**

- $\angle 3=\angle 2=65^\circ$ (বিপ্রতীপ কোণ)
- $\angle 1=180^\circ-\angle 2=180^\circ-65^\circ=115^\circ$ (এক সরলরেখার ওপর সন্নিহিত কোণ)
- $\angle 4=\angle 1=115^\circ$ (বিপ্রতীপ কোণ)

**$Q$ বিন্দুতে** (অনুরূপ কোণ সমান):

- $\angle 5=\angle 1=115^\circ$ এবং $\angle 6=\angle 2=65^\circ$
- $\angle 7=\angle 3=65^\circ$ এবং $\angle 8=\angle 4=115^\circ$

**যাচাই:** $\angle 4+\angle 6=115^\circ+65^\circ=180^\circ$, অর্থাৎ একই পাশের অন্তঃস্থ কোণ সম্পূরক।

**উত্তর:** $\angle 1=\angle 4=\angle 5=\angle 8=115^\circ$ এবং $\angle 3=\angle 6=\angle 7=65^\circ$
:::
:::

::: tip
সমান্তরাল রেখার ছেদকে আট কোণে মাত্র **দুটি** মাপ থাকে: চারটি সূক্ষ্মকোণ পরস্পর সমান, চারটি স্থূলকোণ পরস্পর সমান, আর একটি সূক্ষ্ম ও একটি স্থূল মিলে $180^\circ$। (ছেদক লম্ব হলে আটটিই $90^\circ$।)
:::

::: example অতিরিক্ত উদাহরণ: বীজগণিতের সাহায্যে কোণ
$AB\parallel CD$ এবং ছেদক $PQ$ তাদের $E$ ও $F$ বিন্দুতে ছেদ করেছে। $\angle BEF=(3x+10)^\circ$ এবং $\angle EFD=(2x+20)^\circ$ হলে $x$ এবং $\angle AEF$-এর মান নির্ণয় করো।

::: sol
$\angle BEF$ ও $\angle EFD$ ছেদকের একই পাশের অন্তঃস্থ কোণ, তাই তাদের সমষ্টি $180^\circ$।
$$\begin{aligned}
(3x+10)+(2x+20) &= 180 \\
5x+30 &= 180 \\
5x &= 150 \\
x &= 30
\end{aligned}$$
$\therefore \angle BEF=(3\times 30+10)^\circ=100^\circ$ এবং $\angle EFD=(2\times 30+20)^\circ=80^\circ$।

$\angle AEF=\angle EFD=80^\circ$ (একান্তর কোণ)।

**উত্তর:** $x=30$, $\angle AEF=80^\circ$
:::
:::

::: example অতিরিক্ত উদাহরণ: রেখা দুটি কি সমান্তরাল?
$AB$ ও $CD$-কে $PQ$ যথাক্রমে $E$ ও $F$ বিন্দুতে ছেদ করেছে। প্রতি ক্ষেত্রে বলো $AB\parallel CD$ কি না।

(ক) $\angle PEB=72^\circ$, $\angle EFD=72^\circ$  (খ) $\angle AEF=68^\circ$, $\angle EFD=65^\circ$  (গ) $\angle BEF=125^\circ$, $\angle EFD=55^\circ$

::: sol
**(ক)** অনুরূপ কোণ দুটি সমান, তাই $AB\parallel CD$।

**(খ)** একান্তর কোণ দুটি সমান নয় ($68^\circ\neq 65^\circ$), তাই $AB$ ও $CD$ সমান্তরাল নয়। এখানে $\angle BEF=180^\circ-68^\circ=112^\circ$ এবং $112^\circ+65^\circ=177^\circ<180^\circ$, তাই তারা $B$, $D$-এর দিকে গিয়ে মিলবে।

**(গ)** $125^\circ+55^\circ=180^\circ$, অর্থাৎ একই পাশের অন্তঃস্থ কোণ সম্পূরক, তাই $AB\parallel CD$।

**উত্তর:** (ক) হ্যাঁ, (খ) না, (গ) হ্যাঁ
:::
:::

::: example অতিরিক্ত উদাহরণ: মাঝখানে ভাঙা রেখা
$AB\parallel CD$ এবং $E$ বিন্দুটি এদের মাঝে; $B$ ও $D$ বিন্দু $AC$ রেখার যে পাশে, $E$ বিন্দুটিও সেই পাশে। $\angle BAE=40^\circ$ ও $\angle DCE=35^\circ$ হলে $\angle AEC$ নির্ণয় করো।

::: sol
এখানে কোনো একক ছেদক নেই। তাই $E$ দিয়ে একটি সাহায্যকারী সমান্তরাল রেখা এঁকে ছেদক বানিয়ে নিই।

::: fig চিত্র: $E$ দিয়ে $EF\parallel AB\parallel CD$
<svg viewBox="0 0 330 215" width="300" class="anim">
<line x1="60" y1="40" x2="290" y2="40" pathLength="1" class="draw s1"/>
<line x1="60" y1="180" x2="290" y2="180" pathLength="1" class="draw s1"/>
<text x="46" y="45" class="lbl s1" text-anchor="middle">A</text>
<text x="303" y="45" class="lbl s1" text-anchor="middle">B</text>
<text x="46" y="185" class="lbl s1" text-anchor="middle">C</text>
<text x="303" y="185" class="lbl s1" text-anchor="middle">D</text>
<line x1="60" y1="40" x2="151" y2="116.3" pathLength="1" class="draw s2"/>
<line x1="60" y1="180" x2="151" y2="116.3" pathLength="1" class="draw s2"/>
<text x="165" y="121.3" class="lbl s2" text-anchor="middle">E</text>
<path d="M 78.4 55.4 A 24 24 0 0 0 84 40" class="arc s3"/>
<text x="99.7" y="58.7" class="num s3" text-anchor="middle">40°</text>
<path d="M 84 180 A 24 24 0 0 0 79.7 166.2" class="arc s3"/>
<text x="100.4" y="173.4" class="num s3" text-anchor="middle">35°</text>
<line x1="30" y1="116.3" x2="151" y2="116.3" class="dash aux s4"/>
<text x="18" y="121.3" class="lbl s4" text-anchor="middle">F</text>
<path d="M 131 99.6 A 26 26 0 0 0 125 116.3" class="arc s5"/>
<path d="M 131 116.3 A 20 20 0 0 0 134.6 127.8" class="arc s5"/>
</svg>
:::

**অঙ্কন:** $E$ দিয়ে $AB$-এর সমান্তরাল $EF$ আঁকি। $AB\parallel CD$ বলে $EF\parallel CD$-ও হবে (একই রেখার সমান্তরাল দুটি রেখা পরস্পর সমান্তরাল; পরের অংশের প্রমাণ ৩)।

- $AB\parallel EF$ এবং $AE$ ছেদক: $\angle AEF=\angle BAE=40^\circ$ (একান্তর কোণ)
- $CD\parallel EF$ এবং $CE$ ছেদক: $\angle CEF=\angle DCE=35^\circ$ (একান্তর কোণ)

$\therefore \angle AEC=\angle AEF+\angle CEF=40^\circ+35^\circ=75^\circ$

**উত্তর:** $75^\circ$
:::
:::
