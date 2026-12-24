## নমুনা প্রশ্ন

::: tip শুরুর আগে মনে রাখো
- **“অথবা”:** দুটি ঘটনার সাধারণ ফলাফল থাকলে সেটি একবারই গুনবে।
- **“প্রতিস্থাপন না করে”:** প্রতিবার তোলার পরে মোট সংখ্যা $1$ করে কমে, তাই প্রতি ধাপে সম্ভাবনা বদলায়।
- **“বড়োজোর একটি”** মানে $0$ বা $1$টি; **“কমপক্ষে একটি”** মানে $1$ বা তার বেশি।
:::

### বহুনির্বাচনি প্রশ্ন

::: q ১
একটি ছক্কা নিক্ষেপ করলে $3$ ওঠার সম্ভাবনা কোনটি?

(ক) $\dfrac16$  (খ) $\dfrac13$  (গ) $\dfrac23$  (ঘ) $\dfrac12$
:::
::: sol
ছক্কার সমসম্ভাব্য ফলাফল $\{1,2,3,4,5,6\}$, মোট $6$টি। $3$ ওঠার অনুকূল ফলাফল শুধু $\{3\}$, অর্থাৎ $1$টি।

$$\therefore P(3)=\frac{1}{6}$$

**উত্তর:** (ক)
:::

::: q ২
দুটি মুদ্রা নিক্ষেপের ক্ষেত্রে —

($i$) বড়োজোর একটি $H$ পাওয়ার সম্ভাবনা $=0.75$

($ii$) কমপক্ষে একটি $H$ পাওয়ার সম্ভাবনা $=0.75$

($iii$) $HH$ একটি নমুনা বিন্দু।

নিচের কোনটি সঠিক?

(ক) $i, ii$  (খ) $i, iii$  (গ) $ii, iii$  (ঘ) $i, ii, iii$
:::
::: sol
নমুনাক্ষেত্র $S=\{HH,HT,TH,TT\}$, মোট নমুনা বিন্দু $4$টি।

- ($i$) বড়োজোর একটি $H$, অর্থাৎ $0$ বা $1$টি $H$: $\{HT,TH,TT\}$। সম্ভাবনা $=\frac34=0.75$; সঠিক।
- ($ii$) কমপক্ষে একটি $H$, অর্থাৎ $1$ বা $2$টি $H$: $\{HH,HT,TH\}$। সম্ভাবনা $=\frac34=0.75$; সঠিক।
- ($iii$) $HH\in S$, তাই $HH$ একটি নমুনা বিন্দু; সঠিক।

::: fig চিত্র: দুটি মুদ্রা নিক্ষেপের probability tree
<svg viewBox="0 0 360 224" width="360" class="anim">
<rect x="128.0" y="14" width="104" height="28" rx="6" class="fillA sA s1"/>
<text x="180.0" y="33" class="bn s1" text-anchor="middle">প্রথম মুদ্রা</text>
<line x1="180.0" y1="44" x2="90.0" y2="96" pathLength="1" class="draw s2"/>
<text x="119.0" y="70.0" class="lbl s2" text-anchor="middle">H</text>
<rect x="38.0" y="96" width="104" height="28" rx="6" class="fillA sA s3"/>
<text x="90.0" y="115" class="bn s3" text-anchor="middle">দ্বিতীয় মুদ্রা</text>
<line x1="180.0" y1="44" x2="270.0" y2="96" pathLength="1" class="draw s2"/>
<text x="241.0" y="70.0" class="lbl s2" text-anchor="middle">T</text>
<rect x="218.0" y="96" width="104" height="28" rx="6" class="fillA sA s3"/>
<text x="270.0" y="115" class="bn s3" text-anchor="middle">দ্বিতীয় মুদ্রা</text>
<line x1="90.0" y1="124" x2="45.0" y2="173" pathLength="1" class="draw s4"/>
<text x="56.5" y="148.5" class="lbl s4" text-anchor="middle">H</text>
<rect x="21.0" y="173" width="48" height="34" rx="17" class="fillC sC s5"/>
<text x="45.0" y="195" class="num s5" text-anchor="middle">HH</text>
<line x1="90.0" y1="124" x2="135.0" y2="173" pathLength="1" class="draw s4"/>
<text x="123.5" y="148.5" class="lbl s4" text-anchor="middle">T</text>
<rect x="111.0" y="173" width="48" height="34" rx="17" class="fillC sC s5"/>
<text x="135.0" y="195" class="num s5" text-anchor="middle">HT</text>
<line x1="270.0" y1="124" x2="225.0" y2="173" pathLength="1" class="draw s4"/>
<text x="236.5" y="148.5" class="lbl s4" text-anchor="middle">H</text>
<rect x="201.0" y="173" width="48" height="34" rx="17" class="fillC sC s5"/>
<text x="225.0" y="195" class="num s5" text-anchor="middle">TH</text>
<line x1="270.0" y1="124" x2="315.0" y2="173" pathLength="1" class="draw s4"/>
<text x="303.5" y="148.5" class="lbl s4" text-anchor="middle">T</text>
<rect x="291.0" y="173" width="48" height="34" rx="17" class="fillC sC s5"/>
<text x="315.0" y="195" class="num s5" text-anchor="middle">TT</text>
</svg>
:::

**উত্তর:** (ঘ)
:::

::: q ৩
**নিচের তথ্য থেকে ৩ ও ৪ নম্বর প্রশ্নের উত্তর দাও:** একটি থলিতে নীল বল $12$টি, সাদা বল $16$টি এবং কালো বল $20$টি আছে। দৈবভাবে একটি বল নেওয়া হলো।

বলটি নীল হওয়ার সম্ভাবনা কত?

(ক) $\dfrac{1}{16}$  (খ) $\dfrac{1}{12}$  (গ) $\dfrac18$  (ঘ) $\dfrac14$
:::
::: sol
মোট বল $=12+16+20=48$টি; নীল বল (অনুকূল ফলাফল) $12$টি।

$$P(\text{নীল})=\frac{12}{48}=\frac14$$

::: fig চিত্র: থলির বলগুলোর ভাগ (দৈর্ঘ্য বলের সংখ্যার সমানুপাতিক)
<svg viewBox="0 0 500 92" width="460" class="anim">
<rect x="10" y="14" width="120" height="44" class="fillA sA s1"/>
<text x="70.0" y="42" class="bn s1" text-anchor="middle">নীল 12টি</text>
<rect x="130" y="14" width="160" height="44" class="fillW s2"/>
<text x="210.0" y="42" class="bn s2" text-anchor="middle">সাদা 16টি</text>
<rect x="290" y="14" width="200" height="44" class="fillD sD s3"/>
<text x="390.0" y="42" class="bn s3" text-anchor="middle">কালো 20টি</text>
<line x1="10" y1="72" x2="490" y2="72" class="thin arrow2 s4"/>
<text x="250" y="88" class="bn s4" text-anchor="middle">মোট 48টি বল</text>
</svg>
:::

**উত্তর:** (ঘ)
:::

::: q ৪
(উপরের থলি থেকে নেওয়া) বলটি সাদা না হওয়ার সম্ভাবনা কত?

(ক) $\dfrac13$  (খ) $\dfrac23$  (গ) $\dfrac{1}{16}$  (ঘ) $\dfrac{1}{48}$
:::
::: sol
বলটি সাদা না হলে সেটি নীল বা কালো। এমন বল $12+20=32$টি, মোট বল $48$টি। $\therefore P(\text{সাদা নয়})=\dfrac{32}{48}=\dfrac23$

**যাচাই:** $P(\text{সাদা})=\dfrac{16}{48}=\dfrac13$, তাই $P(\text{সাদা নয়})=1-\dfrac13=\dfrac23$।

**উত্তর:** (খ)
:::

### সৃজনশীল প্রশ্ন

::: q ৫
একটি ঝুড়িতে $8$টি লাল, $10$টি সাদা ও $7$টি কালো মার্বেল আছে। দৈবভাবে একটি মার্বেল নেওয়া হলো।

(ক) কোনো ঘটনা $A$ হলে, প্রমাণ করো যে, $0\leq P(A)\leq 1$।

(খ) মার্বেলটি (১) লাল হওয়ার সম্ভাবনা এবং (২) সাদা না হওয়ার সম্ভাবনা নির্ণয় করো।

(গ) যদি প্রতিস্থাপন না করে একটি করে পরপর চারটি মার্বেল তুলে নেওয়া হয়, তবে সবগুলো মার্বেল সাদা হওয়ার সম্ভাবনা নির্ণয় করো।
:::
::: sol
**(ক)** মনে করো, কোনো দৈব পরীক্ষায় সমগ্র সম্ভাব্য (সমসম্ভাব্য) ফলাফল $n$টি এবং এদের মধ্যে $A$ ঘটনার অনুকূল ফলাফল $m$টি। এখানে $n>0$।

সংজ্ঞা অনুযায়ী, $P(A)=\dfrac{m}{n}$।

অনুকূল ফলাফলগুলো সমগ্র ফলাফলেরই একটি অংশ। তাই $m$ সবচেয়ে কম $0$ (একটিও অনুকূল নয়) এবং সবচেয়ে বেশি $n$ (সবগুলোই অনুকূল) হতে পারে।

$$\begin{aligned}
& 0\leq m\leq n \\
\Rightarrow\ & \frac{0}{n}\leq\frac{m}{n}\leq\frac{n}{n} \qquad [\,n>0 \text{ দ্বারা ভাগ করে}\,] \\
\Rightarrow\ & 0\leq P(A)\leq 1
\end{aligned}$$

**(প্রমাণিত)**

::: fig চিত্র: যেকোনো ঘটনার সম্ভাবনা $0$ থেকে $1$ এর মধ্যে থাকে
<svg viewBox="0 0 440 104" width="400" class="anim">
<line x1="50" y1="50" x2="390" y2="50" pathLength="1" class="draw thick s1"/>
<circle cx="50" cy="50" r="4" class="dot s2"/>
<circle cx="390" cy="50" r="4" class="dot s2"/>
<text x="50" y="34" class="num s2" text-anchor="middle">0</text>
<text x="390" y="34" class="num s2" text-anchor="middle">1</text>
<text x="50" y="78" class="bn s3" text-anchor="middle">অসম্ভব ঘটনা</text>
<text x="390" y="78" class="bn s3" text-anchor="middle">নিশ্চিত ঘটনা</text>
<text x="50" y="96" class="num s3" text-anchor="middle">m = 0</text>
<text x="390" y="96" class="num s3" text-anchor="middle">m = n</text>
<text x="220" y="78" class="bn s4" text-anchor="middle">অন্য সব ঘটনা এর মাঝে</text>
</svg>
:::

**(খ)** মোট মার্বেল $=8+10+7=25$টি। যেকোনো একটি মার্বেল আসার সম্ভাবনা সমান।

**(১) লাল:** লাল মার্বেল $8$টি।

$$\therefore P(\text{লাল})=\frac{8}{25}$$

**(২) সাদা নয়:** সাদা নয় এমন মার্বেল, অর্থাৎ লাল বা কালো মার্বেল $=8+7=15$টি।

$$\therefore P(\text{সাদা নয়})=\frac{15}{25}=\frac35$$

**যাচাই:** $1-P(\text{সাদা})=1-\dfrac{10}{25}=\dfrac{15}{25}=\dfrac35$।

**(গ)** তোলা মার্বেল আর ঝুড়িতে ফেরত রাখা হয় না। তাই প্রতিবার একটি সাদা মার্বেল উঠলে সাদা মার্বেল ও মোট মার্বেল — দুটিই $1$ করে কমে।

| কততম মার্বেল | ঝুড়িতে সাদা | ঝুড়িতে মোট | সাদা ওঠার সম্ভাবনা |
|---|---|---|---|
| ১ম | $10$ | $25$ | $\dfrac{10}{25}$ |
| ২য় | $9$ | $24$ | $\dfrac{9}{24}$ |
| ৩য় | $8$ | $23$ | $\dfrac{8}{23}$ |
| ৪র্থ | $7$ | $22$ | $\dfrac{7}{22}$ |

::: fig চিত্র: প্রতিস্থাপন না করে পরপর চারটি মার্বেল তোলা (উপরের পথটিই আমাদের দরকার)
<svg viewBox="0 0 560 176" width="470" class="anim">
<circle cx="24" cy="50" r="5" class="dot"/>
<line x1="29" y1="50" x2="128" y2="50" pathLength="1" class="draw sC s1"/>
<text x="79.0" y="40" class="num s1" text-anchor="middle">10/25</text>
<circle cx="150" cy="50" r="22" class="fillW sC s1"/>
<text x="150" y="55" class="bn s1" text-anchor="middle">সাদা</text>
<text x="150" y="18" class="bn small s1" text-anchor="middle">১ম</text>
<line x1="28" y1="53" x2="124" y2="128" class="dash s1"/>
<text x="96" y="92" class="num s1" text-anchor="start">15/25</text>
<rect x="94" y="130" width="76" height="28" rx="6" class="fillB sB s1"/>
<text x="132" y="149" class="bn s1" text-anchor="middle">সাদা নয়</text>
<line x1="172" y1="50" x2="254" y2="50" pathLength="1" class="draw sC s2"/>
<text x="213.0" y="40" class="num s2" text-anchor="middle">9/24</text>
<circle cx="276" cy="50" r="22" class="fillW sC s2"/>
<text x="276" y="55" class="bn s2" text-anchor="middle">সাদা</text>
<text x="276" y="18" class="bn small s2" text-anchor="middle">২য়</text>
<line x1="166" y1="66" x2="250" y2="128" class="dash s2"/>
<text x="222" y="92" class="num s2" text-anchor="start">15/24</text>
<rect x="220" y="130" width="76" height="28" rx="6" class="fillB sB s2"/>
<text x="258" y="149" class="bn s2" text-anchor="middle">সাদা নয়</text>
<line x1="298" y1="50" x2="380" y2="50" pathLength="1" class="draw sC s3"/>
<text x="339.0" y="40" class="num s3" text-anchor="middle">8/23</text>
<circle cx="402" cy="50" r="22" class="fillW sC s3"/>
<text x="402" y="55" class="bn s3" text-anchor="middle">সাদা</text>
<text x="402" y="18" class="bn small s3" text-anchor="middle">৩য়</text>
<line x1="292" y1="66" x2="376" y2="128" class="dash s3"/>
<text x="348" y="92" class="num s3" text-anchor="start">15/23</text>
<rect x="346" y="130" width="76" height="28" rx="6" class="fillB sB s3"/>
<text x="384" y="149" class="bn s3" text-anchor="middle">সাদা নয়</text>
<line x1="424" y1="50" x2="506" y2="50" pathLength="1" class="draw sC s4"/>
<text x="465.0" y="40" class="num s4" text-anchor="middle">7/22</text>
<circle cx="528" cy="50" r="22" class="fillW sC s4"/>
<text x="528" y="55" class="bn s4" text-anchor="middle">সাদা</text>
<text x="528" y="18" class="bn small s4" text-anchor="middle">৪র্থ</text>
<line x1="418" y1="66" x2="502" y2="128" class="dash s4"/>
<text x="474" y="92" class="num s4" text-anchor="start">15/22</text>
<rect x="472" y="130" width="76" height="28" rx="6" class="fillB sB s4"/>
<text x="510" y="149" class="bn s4" text-anchor="middle">সাদা নয়</text>
</svg>
:::

Probability tree-এর একই পথের শাখাগুলোর সম্ভাবনা গুণ করে পাই,

$$\begin{aligned}
P(\text{চারটিই সাদা}) &= \frac{10}{25}\times\frac{9}{24}\times\frac{8}{23}\times\frac{7}{22} \\
&= \frac{2}{5}\times\frac{3}{8}\times\frac{8}{23}\times\frac{7}{22} \\
&= \frac{2\times3\times7}{5\times23\times22} \qquad [\,8 \text{ কাটা গেল}\,] \\
&= \frac{42}{2530} \\
&= \frac{21}{1265}
\end{aligned}$$

**উত্তর:** (খ) (১) $\dfrac{8}{25}$, (২) $\dfrac35$; (গ) $\dfrac{21}{1265}$
:::

::: warn
“প্রতিস্থাপন না করে” কথাটি খেয়াল না করে $\left(\dfrac{10}{25}\right)^4$ লিখলে ভুল হবে। সেটি হতো প্রতিবার মার্বেল ফেরত রেখে তুললে।
:::

