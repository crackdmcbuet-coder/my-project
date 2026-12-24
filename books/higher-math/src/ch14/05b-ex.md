::: q ৯
একজন লোকের ঢাকা হতে চট্টগ্রাম ট্রেনে যাওয়ার সম্ভাবনা $\dfrac29$, বাসে যাওয়ার সম্ভাবনা $\dfrac37$, প্লেনে যাওয়ার সম্ভাবনা $\dfrac19$। লোকটির চট্টগ্রাম হতে কক্সবাজার বাসে যাওয়ার সম্ভাবনা $\dfrac25$ এবং গাড়িতে যাওয়ার সম্ভাবনা $\dfrac37$। Probability tree ব্যবহার করে লোকটির চট্টগ্রাম ট্রেনে এবং কক্সবাজার বাসে যাওয়ার সম্ভাবনা বের করো।
:::
::: sol
একটি বিন্দু থেকে বের হওয়া সব শাখার সম্ভাবনার যোগফল $1$ হওয়া চাই। প্রশ্নে দেওয়া সম্ভাবনাগুলো যোগ করলে $1$ হয় না, তাই বাকিটুকু “অন্য উপায়” (যেমন অন্য কোনো যানবাহনে যাওয়া) নামে একটি শাখায় রাখি।

ঢাকা হতে চট্টগ্রাম অন্য উপায়ে:
$$\begin{aligned}
1-\left(\frac29+\frac37+\frac19\right) &= 1-\frac{14+27+7}{63} \\
&= 1-\frac{48}{63} \\
&= \frac{15}{63}=\frac{5}{21}
\end{aligned}$$

চট্টগ্রাম হতে কক্সবাজার অন্য উপায়ে:
$$\begin{aligned}
1-\left(\frac25+\frac37\right) &= 1-\frac{14+15}{35} \\
&= 1-\frac{29}{35}=\frac{6}{35}
\end{aligned}$$

::: fig চিত্র: ঢাকা → চট্টগ্রাম → কক্সবাজার যাত্রার probability tree (কমলা পথটি আমাদের দরকার)
<svg viewBox="0 0 550 458" width="550" class="anim">
<rect x="10" y="235" width="56" height="30" rx="6" class="fillC sC "/>
<text x="38" y="255" class="bn " text-anchor="middle">ঢাকা</text>
<text x="205" y="20" class="bn b s1" text-anchor="middle">ঢাকা → চট্টগ্রাম</text>
<text x="425" y="20" class="bn b s3" text-anchor="middle">চট্টগ্রাম → কক্সবাজার</text>
<line x1="66" y1="250" x2="162" y2="97" pathLength="1" class="draw s1 thick sB"/>
<rect x="108.1" y="149.2" width="31" height="18" class="fillW nostroke s1"/>
<text x="123.6" y="163.2" class="num s1" text-anchor="middle">2/9</text>
<rect x="162" y="83" width="86" height="28" rx="6" class="fillB sB s2"/>
<text x="205" y="102" class="bn s2" text-anchor="middle">ট্রেন</text>
<line x1="248" y1="97" x2="382" y2="63" pathLength="1" class="draw s3 thick sB"/>
<rect x="320.9" y="65.6" width="31" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="79.6" class="num s3" text-anchor="middle">2/5</text>
<rect x="382" y="50" width="86" height="26" rx="6" class="fillB sB s4"/>
<text x="425" y="68" class="bn s4" text-anchor="middle">বাস</text>
<text x="512" y="68" class="num b tB s5" text-anchor="middle">4/45</text>
<line x1="248" y1="97" x2="382" y2="97" pathLength="1" class="draw s3 sG"/>
<rect x="320.9" y="88" width="31" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="102" class="num s3" text-anchor="middle">3/7</text>
<rect x="382" y="84" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="102" class="bn s4" text-anchor="middle">গাড়ি</text>
<line x1="248" y1="97" x2="382" y2="131" pathLength="1" class="draw s3 sG"/>
<rect x="316.4" y="110.4" width="40" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="124.4" class="num s3" text-anchor="middle">6/35</text>
<rect x="382" y="118" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="136" class="bn s4" text-anchor="middle">অন্য উপায়</text>
<line x1="66" y1="250" x2="162" y2="199" pathLength="1" class="draw s1 sG"/>
<rect x="108.1" y="210.4" width="31" height="18" class="fillW nostroke s1"/>
<text x="123.6" y="224.4" class="num s1" text-anchor="middle">3/7</text>
<rect x="162" y="185" width="86" height="28" rx="6" class="fillA sA s2"/>
<text x="205" y="204" class="bn s2" text-anchor="middle">বাস</text>
<line x1="248" y1="199" x2="382" y2="165" pathLength="1" class="draw s3 sG"/>
<rect x="320.9" y="167.6" width="31" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="181.6" class="num s3" text-anchor="middle">2/5</text>
<rect x="382" y="152" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="170" class="bn s4" text-anchor="middle">বাস</text>
<line x1="248" y1="199" x2="382" y2="199" pathLength="1" class="draw s3 sG"/>
<rect x="320.9" y="190" width="31" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="204" class="num s3" text-anchor="middle">3/7</text>
<rect x="382" y="186" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="204" class="bn s4" text-anchor="middle">গাড়ি</text>
<line x1="248" y1="199" x2="382" y2="233" pathLength="1" class="draw s3 sG"/>
<rect x="316.4" y="212.4" width="40" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="226.4" class="num s3" text-anchor="middle">6/35</text>
<rect x="382" y="220" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="238" class="bn s4" text-anchor="middle">অন্য উপায়</text>
<line x1="66" y1="250" x2="162" y2="301" pathLength="1" class="draw s1 sG"/>
<rect x="108.1" y="271.6" width="31" height="18" class="fillW nostroke s1"/>
<text x="123.6" y="285.6" class="num s1" text-anchor="middle">1/9</text>
<rect x="162" y="287" width="86" height="28" rx="6" class="fillA sA s2"/>
<text x="205" y="306" class="bn s2" text-anchor="middle">প্লেন</text>
<line x1="248" y1="301" x2="382" y2="267" pathLength="1" class="draw s3 sG"/>
<rect x="320.9" y="269.6" width="31" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="283.6" class="num s3" text-anchor="middle">2/5</text>
<rect x="382" y="254" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="272" class="bn s4" text-anchor="middle">বাস</text>
<line x1="248" y1="301" x2="382" y2="301" pathLength="1" class="draw s3 sG"/>
<rect x="320.9" y="292" width="31" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="306" class="num s3" text-anchor="middle">3/7</text>
<rect x="382" y="288" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="306" class="bn s4" text-anchor="middle">গাড়ি</text>
<line x1="248" y1="301" x2="382" y2="335" pathLength="1" class="draw s3 sG"/>
<rect x="316.4" y="314.4" width="40" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="328.4" class="num s3" text-anchor="middle">6/35</text>
<rect x="382" y="322" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="340" class="bn s4" text-anchor="middle">অন্য উপায়</text>
<line x1="66" y1="250" x2="162" y2="403" pathLength="1" class="draw s1 sG"/>
<rect x="103.6" y="332.8" width="40" height="18" class="fillW nostroke s1"/>
<text x="123.6" y="346.8" class="num s1" text-anchor="middle">5/21</text>
<rect x="162" y="389" width="86" height="28" rx="6" class="fillA sA s2"/>
<text x="205" y="408" class="bn s2" text-anchor="middle">অন্য উপায়</text>
<line x1="248" y1="403" x2="382" y2="369" pathLength="1" class="draw s3 sG"/>
<rect x="320.9" y="371.6" width="31" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="385.6" class="num s3" text-anchor="middle">2/5</text>
<rect x="382" y="356" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="374" class="bn s4" text-anchor="middle">বাস</text>
<line x1="248" y1="403" x2="382" y2="403" pathLength="1" class="draw s3 sG"/>
<rect x="320.9" y="394" width="31" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="408" class="num s3" text-anchor="middle">3/7</text>
<rect x="382" y="390" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="408" class="bn s4" text-anchor="middle">গাড়ি</text>
<line x1="248" y1="403" x2="382" y2="437" pathLength="1" class="draw s3 sG"/>
<rect x="316.4" y="416.4" width="40" height="18" class="fillW nostroke s3"/>
<text x="336.4" y="430.4" class="num s3" text-anchor="middle">6/35</text>
<rect x="382" y="424" width="86" height="26" rx="6" class="fillW sG s4"/>
<text x="425" y="442" class="bn s4" text-anchor="middle">অন্য উপায়</text>
</svg>
:::

আমাদের দরকার একটিই পথ: চট্টগ্রাম ট্রেনে → কক্সবাজার বাসে। পথের শাখা দুটির সম্ভাবনা গুণ করি।
$$\begin{aligned}
P[\text{চট্টগ্রাম ট্রেনে, কক্সবাজার বাসে}] &= \frac29\times\frac25 \\
&= \frac{4}{45}
\end{aligned}$$

“অন্য উপায়” শাখাগুলো শুধু tree-টি সম্পূর্ণ করার জন্য; উত্তরের ওপর এদের কোনো প্রভাব নেই।

**উত্তর:** $\dfrac{4}{45}$
:::

::: q ১০
একটি দুই টাকার মুদ্রা চার বার নিক্ষেপ করা হলো। (এর শাপলার পিঠকে $L$ এবং প্রাথমিক শিক্ষার শিশুর পিঠকে $C$ বিবেচনা করো।)

(ক) যদি মুদ্রাটিকে চারবারের পরিবর্তে দুইবার নিক্ষেপ করা হয় তবে একটি $L$ আসার সম্ভাবনা এবং একটি $C$ না আসার সম্ভাবনা কত?

(খ) সম্ভাব্য ঘটনার probability tree অঙ্কন করো এবং নমুনাক্ষেত্রটি লেখো।

(গ) দেখাও যে, মুদ্রাটি $n$ সংখ্যক বার নিক্ষেপ করলে সংঘটিত ঘটনা সংখ্যা $2^n$ হয়।
:::
::: sol
**(ক)** দুইবার নিক্ষেপ করলে নমুনাক্ষেত্র $S=\{LL, LC, CL, CC\}$, মোট $4$টি নমুনা বিন্দু। মুদ্রাটি নিরপেক্ষ ধরলে এরা সমসম্ভাব্য।

**একটি $L$ আসা:** অর্থাৎ কেবল একটি $L$। অনুকূল ফলাফল $\{LC, CL\}$, অর্থাৎ $2$টি।
$$\therefore P(1L)=\frac24=\frac12$$

**একটি $C$ না আসা:** এটি “কেবল একটি $C$ আসা” ঘটনার বিপরীত। কেবল একটি $C$ আসার অনুকূল ফলাফল $\{LC, CL\}$, তাই
$$P(1C)=\frac24=\frac12$$
$$\therefore P[\text{একটি } C \text{ না আসা}]=1-\frac12=\frac12$$
সরাসরি গুনেও দেখা যায়: কেবল একটি $C$ নেই এমন ফলাফল $\{LL, CC\}$, অর্থাৎ $4$টির মধ্যে $2$টি।

::: warn প্রশ্নের ভাষা খেয়াল করো
“একটি $C$ না আসা” কথাটির আরেকটি অর্থ হতে পারে “একটিও $C$ না আসা”। তখন অনুকূল ফলাফল শুধু $\{LL\}$ এবং সম্ভাবনা $\dfrac14$। পরীক্ষার খাতায় কোন অর্থ ধরেছ, তা এক লাইনে লিখে দাও।
:::

**(খ)** চারবার নিক্ষেপকে চারটি ধাপ ধরি। প্রতি ধাপে ফলাফল $2$টি — $L$ অথবা $C$।

নমুনাক্ষেত্র:
$$\begin{aligned}
S=\{&LLLL, LLLC, LLCL, LLCC, \\
&LCLL, LCLC, LCCL, LCCC, \\
&CLLL, CLLC, CLCL, CLCC, \\
&CCLL, CCLC, CCCL, CCCC\}
\end{aligned}$$
মোট নমুনা বিন্দু $16$টি এবং মুদ্রাটি নিরপেক্ষ হলে প্রতিটির সম্ভাবনা $\dfrac{1}{16}$।

::: fig চিত্র: দুই টাকার মুদ্রা চারবার নিক্ষেপের probability tree
<svg viewBox="0 0 560 452" width="560" class="anim">
<rect x="12" y="234" width="46" height="28" rx="6" class="fillC sC "/>
<text x="35" y="253" class="bn " text-anchor="middle">শুরু</text>
<text x="135" y="20" class="bn b s1" text-anchor="middle">১ম বার</text>
<line x1="58" y1="248" x2="122" y2="148" pathLength="1" class="draw s1 sA"/>
<rect x="122" y="137.5" width="26" height="21" rx="6" class="fillA sA s2"/>
<text x="135" y="153" class="num s2" text-anchor="middle">L</text>
<line x1="58" y1="248" x2="122" y2="348" pathLength="1" class="draw s1 sB"/>
<rect x="122" y="337.5" width="26" height="21" rx="6" class="fillB sB s2"/>
<text x="135" y="353" class="num s2" text-anchor="middle">C</text>
<text x="235" y="20" class="bn b s3" text-anchor="middle">২য় বার</text>
<line x1="148" y1="148" x2="222" y2="98" pathLength="1" class="draw s3 sA"/>
<rect x="222" y="87.5" width="26" height="21" rx="6" class="fillA sA s4"/>
<text x="235" y="103" class="num s4" text-anchor="middle">L</text>
<line x1="148" y1="148" x2="222" y2="198" pathLength="1" class="draw s3 sB"/>
<rect x="222" y="187.5" width="26" height="21" rx="6" class="fillB sB s4"/>
<text x="235" y="203" class="num s4" text-anchor="middle">C</text>
<line x1="148" y1="348" x2="222" y2="298" pathLength="1" class="draw s3 sA"/>
<rect x="222" y="287.5" width="26" height="21" rx="6" class="fillA sA s4"/>
<text x="235" y="303" class="num s4" text-anchor="middle">L</text>
<line x1="148" y1="348" x2="222" y2="398" pathLength="1" class="draw s3 sB"/>
<rect x="222" y="387.5" width="26" height="21" rx="6" class="fillB sB s4"/>
<text x="235" y="403" class="num s4" text-anchor="middle">C</text>
<text x="335" y="20" class="bn b s5" text-anchor="middle">৩য় বার</text>
<line x1="248" y1="98" x2="322" y2="73" pathLength="1" class="draw s5 sA"/>
<rect x="322" y="62.5" width="26" height="21" rx="6" class="fillA sA s6"/>
<text x="335" y="78" class="num s6" text-anchor="middle">L</text>
<line x1="248" y1="98" x2="322" y2="123" pathLength="1" class="draw s5 sB"/>
<rect x="322" y="112.5" width="26" height="21" rx="6" class="fillB sB s6"/>
<text x="335" y="128" class="num s6" text-anchor="middle">C</text>
<line x1="248" y1="198" x2="322" y2="173" pathLength="1" class="draw s5 sA"/>
<rect x="322" y="162.5" width="26" height="21" rx="6" class="fillA sA s6"/>
<text x="335" y="178" class="num s6" text-anchor="middle">L</text>
<line x1="248" y1="198" x2="322" y2="223" pathLength="1" class="draw s5 sB"/>
<rect x="322" y="212.5" width="26" height="21" rx="6" class="fillB sB s6"/>
<text x="335" y="228" class="num s6" text-anchor="middle">C</text>
<line x1="248" y1="298" x2="322" y2="273" pathLength="1" class="draw s5 sA"/>
<rect x="322" y="262.5" width="26" height="21" rx="6" class="fillA sA s6"/>
<text x="335" y="278" class="num s6" text-anchor="middle">L</text>
<line x1="248" y1="298" x2="322" y2="323" pathLength="1" class="draw s5 sB"/>
<rect x="322" y="312.5" width="26" height="21" rx="6" class="fillB sB s6"/>
<text x="335" y="328" class="num s6" text-anchor="middle">C</text>
<line x1="248" y1="398" x2="322" y2="373" pathLength="1" class="draw s5 sA"/>
<rect x="322" y="362.5" width="26" height="21" rx="6" class="fillA sA s6"/>
<text x="335" y="378" class="num s6" text-anchor="middle">L</text>
<line x1="248" y1="398" x2="322" y2="423" pathLength="1" class="draw s5 sB"/>
<rect x="322" y="412.5" width="26" height="21" rx="6" class="fillB sB s6"/>
<text x="335" y="428" class="num s6" text-anchor="middle">C</text>
<text x="430" y="20" class="bn b s7" text-anchor="middle">৪র্থ বার</text>
<line x1="348" y1="73" x2="417" y2="60.5" pathLength="1" class="draw s7 sA"/>
<rect x="417" y="50" width="26" height="21" rx="6" class="fillA sA s8"/>
<text x="430" y="65.5" class="num s8" text-anchor="middle">L</text>
<line x1="348" y1="73" x2="417" y2="85.5" pathLength="1" class="draw s7 sB"/>
<rect x="417" y="75" width="26" height="21" rx="6" class="fillB sB s8"/>
<text x="430" y="90.5" class="num s8" text-anchor="middle">C</text>
<line x1="348" y1="123" x2="417" y2="110.5" pathLength="1" class="draw s7 sA"/>
<rect x="417" y="100" width="26" height="21" rx="6" class="fillA sA s8"/>
<text x="430" y="115.5" class="num s8" text-anchor="middle">L</text>
<line x1="348" y1="123" x2="417" y2="135.5" pathLength="1" class="draw s7 sB"/>
<rect x="417" y="125" width="26" height="21" rx="6" class="fillB sB s8"/>
<text x="430" y="140.5" class="num s8" text-anchor="middle">C</text>
<line x1="348" y1="173" x2="417" y2="160.5" pathLength="1" class="draw s7 sA"/>
<rect x="417" y="150" width="26" height="21" rx="6" class="fillA sA s8"/>
<text x="430" y="165.5" class="num s8" text-anchor="middle">L</text>
<line x1="348" y1="173" x2="417" y2="185.5" pathLength="1" class="draw s7 sB"/>
<rect x="417" y="175" width="26" height="21" rx="6" class="fillB sB s8"/>
<text x="430" y="190.5" class="num s8" text-anchor="middle">C</text>
<line x1="348" y1="223" x2="417" y2="210.5" pathLength="1" class="draw s7 sA"/>
<rect x="417" y="200" width="26" height="21" rx="6" class="fillA sA s8"/>
<text x="430" y="215.5" class="num s8" text-anchor="middle">L</text>
<line x1="348" y1="223" x2="417" y2="235.5" pathLength="1" class="draw s7 sB"/>
<rect x="417" y="225" width="26" height="21" rx="6" class="fillB sB s8"/>
<text x="430" y="240.5" class="num s8" text-anchor="middle">C</text>
<line x1="348" y1="273" x2="417" y2="260.5" pathLength="1" class="draw s7 sA"/>
<rect x="417" y="250" width="26" height="21" rx="6" class="fillA sA s8"/>
<text x="430" y="265.5" class="num s8" text-anchor="middle">L</text>
<line x1="348" y1="273" x2="417" y2="285.5" pathLength="1" class="draw s7 sB"/>
<rect x="417" y="275" width="26" height="21" rx="6" class="fillB sB s8"/>
<text x="430" y="290.5" class="num s8" text-anchor="middle">C</text>
<line x1="348" y1="323" x2="417" y2="310.5" pathLength="1" class="draw s7 sA"/>
<rect x="417" y="300" width="26" height="21" rx="6" class="fillA sA s8"/>
<text x="430" y="315.5" class="num s8" text-anchor="middle">L</text>
<line x1="348" y1="323" x2="417" y2="335.5" pathLength="1" class="draw s7 sB"/>
<rect x="417" y="325" width="26" height="21" rx="6" class="fillB sB s8"/>
<text x="430" y="340.5" class="num s8" text-anchor="middle">C</text>
<line x1="348" y1="373" x2="417" y2="360.5" pathLength="1" class="draw s7 sA"/>
<rect x="417" y="350" width="26" height="21" rx="6" class="fillA sA s8"/>
<text x="430" y="365.5" class="num s8" text-anchor="middle">L</text>
<line x1="348" y1="373" x2="417" y2="385.5" pathLength="1" class="draw s7 sB"/>
<rect x="417" y="375" width="26" height="21" rx="6" class="fillB sB s8"/>
<text x="430" y="390.5" class="num s8" text-anchor="middle">C</text>
<line x1="348" y1="423" x2="417" y2="410.5" pathLength="1" class="draw s7 sA"/>
<rect x="417" y="400" width="26" height="21" rx="6" class="fillA sA s8"/>
<text x="430" y="415.5" class="num s8" text-anchor="middle">L</text>
<line x1="348" y1="423" x2="417" y2="435.5" pathLength="1" class="draw s7 sB"/>
<rect x="417" y="425" width="26" height="21" rx="6" class="fillB sB s8"/>
<text x="430" y="440.5" class="num s8" text-anchor="middle">C</text>
<text x="520" y="20" class="bn b s9" text-anchor="middle">নমুনা বিন্দু</text>
<line x1="447" y1="60.5" x2="486" y2="60.5" class="lead arrow s9"/>
<text x="520" y="65.5" class="num s9" text-anchor="middle">LLLL</text>
<line x1="447" y1="85.5" x2="486" y2="85.5" class="lead arrow s9"/>
<text x="520" y="90.5" class="num s9" text-anchor="middle">LLLC</text>
<line x1="447" y1="110.5" x2="486" y2="110.5" class="lead arrow s9"/>
<text x="520" y="115.5" class="num s9" text-anchor="middle">LLCL</text>
<line x1="447" y1="135.5" x2="486" y2="135.5" class="lead arrow s9"/>
<text x="520" y="140.5" class="num s9" text-anchor="middle">LLCC</text>
<line x1="447" y1="160.5" x2="486" y2="160.5" class="lead arrow s9"/>
<text x="520" y="165.5" class="num s9" text-anchor="middle">LCLL</text>
<line x1="447" y1="185.5" x2="486" y2="185.5" class="lead arrow s9"/>
<text x="520" y="190.5" class="num s9" text-anchor="middle">LCLC</text>
<line x1="447" y1="210.5" x2="486" y2="210.5" class="lead arrow s9"/>
<text x="520" y="215.5" class="num s9" text-anchor="middle">LCCL</text>
<line x1="447" y1="235.5" x2="486" y2="235.5" class="lead arrow s9"/>
<text x="520" y="240.5" class="num s9" text-anchor="middle">LCCC</text>
<line x1="447" y1="260.5" x2="486" y2="260.5" class="lead arrow s9"/>
<text x="520" y="265.5" class="num s9" text-anchor="middle">CLLL</text>
<line x1="447" y1="285.5" x2="486" y2="285.5" class="lead arrow s9"/>
<text x="520" y="290.5" class="num s9" text-anchor="middle">CLLC</text>
<line x1="447" y1="310.5" x2="486" y2="310.5" class="lead arrow s9"/>
<text x="520" y="315.5" class="num s9" text-anchor="middle">CLCL</text>
<line x1="447" y1="335.5" x2="486" y2="335.5" class="lead arrow s9"/>
<text x="520" y="340.5" class="num s9" text-anchor="middle">CLCC</text>
<line x1="447" y1="360.5" x2="486" y2="360.5" class="lead arrow s9"/>
<text x="520" y="365.5" class="num s9" text-anchor="middle">CCLL</text>
<line x1="447" y1="385.5" x2="486" y2="385.5" class="lead arrow s9"/>
<text x="520" y="390.5" class="num s9" text-anchor="middle">CCLC</text>
<line x1="447" y1="410.5" x2="486" y2="410.5" class="lead arrow s9"/>
<text x="520" y="415.5" class="num s9" text-anchor="middle">CCCL</text>
<line x1="447" y1="435.5" x2="486" y2="435.5" class="lead arrow s9"/>
<text x="520" y="440.5" class="num s9" text-anchor="middle">CCCC</text>
</svg>
:::

**(গ)** Tree-এর প্রতি ধাপে কতটি ফলাফল হয়, লক্ষ করো।

| নিক্ষেপ সংখ্যা | ফলাফল | মোট ফলাফল |
|---|---|---|
| $1$ | $L, C$ | $2=2^1$ |
| $2$ | $LL, LC, CL, CC$ | $2\times2=4=2^2$ |
| $3$ | $LLL, LLC, \ldots, CCC$ | $4\times2=8=2^3$ |
| $4$ | $LLLL, LLLC, \ldots, CCCC$ | $8\times2=16=2^4$ |

ধরো, $k$ বার নিক্ষেপের পর মোট ফলাফল $2^k$টি। মুদ্রাটি আরও একবার নিক্ষেপ করলে আগের প্রতিটি ফলাফলের শেষে $L$ অথবা $C$ বসে, অর্থাৎ প্রতিটি ফলাফল থেকে ঠিক $2$টি নতুন ফলাফল হয়। তাই
$$(k+1) \text{ বার নিক্ষেপে মোট ফলাফল}=2^k\times2=2^{k+1}$$

$1$ বার নিক্ষেপে ফলাফল $2^1$টি। প্রতিবার নিক্ষেপে সংখ্যাটি $2$ গুণ হয়। সুতরাং $n$ বার নিক্ষেপ করলে
$$\text{মোট ঘটনা সংখ্যা}=\underbrace{2\times2\times\cdots\times2}_{n \text{ সংখ্যক}}=2^n \qquad \textbf{(দেখানো হলো)}$$

**উত্তর:** (ক) $\dfrac12$ এবং $\dfrac12$ (“একটিও $C$ না আসা” অর্থ ধরলে দ্বিতীয়টি $\dfrac14$); (খ) চিত্র ও $S$ দেখো।
:::

