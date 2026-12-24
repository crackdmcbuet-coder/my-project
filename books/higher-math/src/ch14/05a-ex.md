::: q ৬
$1$টি মুদ্রা ও $1$টি ছক্কা নিক্ষেপ ঘটনার probability tree তৈরি করো।
:::
::: sol
পরীক্ষাটিকে দুই ধাপে ভাবো।

- **প্রথম ধাপ (মুদ্রা):** ফলাফল $2$টি — $H$ অথবা $T$।
- **দ্বিতীয় ধাপ (ছক্কা):** মুদ্রায় যা-ই আসুক, ছক্কায় ফলাফল $6$টি — $1, 2, 3, 4, 5, 6$।

তাই মুদ্রার প্রতিটি শাখা থেকে আবার $6$টি করে শাখা বের হবে।

::: fig চিত্র: $1$টি মুদ্রা ও $1$টি ছক্কা নিক্ষেপের probability tree
<svg viewBox="0 0 580 250" width="560" class="anim">
<rect x="258" y="16" width="64" height="30" rx="6" class="fillC sC "/>
<text x="290" y="36" class="bn " text-anchor="middle">মুদ্রা</text>
<line x1="290" y1="46" x2="145" y2="88" pathLength="1" class="draw s1 sA"/>
<rect x="207.5" y="58" width="20" height="18" class="fillW nostroke s1"/>
<text x="217.5" y="72" class="lbl s1" text-anchor="middle">H</text>
<rect x="116" y="88" width="58" height="30" rx="6" class="fillA sA s2"/>
<text x="145" y="108" class="bn s2" text-anchor="middle">ছক্কা</text>
<line x1="122.5" y1="118" x2="25" y2="200" pathLength="1" class="draw s3 sA"/>
<rect x="55.5" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="62" y="173.8" class="num s3" text-anchor="middle">1</text>
<circle cx="25" cy="219" r="19" class="fillA sA s4"/>
<text x="25" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">H</tspan>1</text>
<line x1="131.5" y1="118" x2="73" y2="200" pathLength="1" class="draw s3 sA"/>
<rect x="88.7" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="95.2" y="173.8" class="num s3" text-anchor="middle">2</text>
<circle cx="73" cy="219" r="19" class="fillA sA s4"/>
<text x="73" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">H</tspan>2</text>
<line x1="140.5" y1="118" x2="121" y2="200" pathLength="1" class="draw s3 sA"/>
<rect x="121.9" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="128.4" y="173.8" class="num s3" text-anchor="middle">3</text>
<circle cx="121" cy="219" r="19" class="fillA sA s4"/>
<text x="121" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">H</tspan>3</text>
<line x1="149.5" y1="118" x2="169" y2="200" pathLength="1" class="draw s3 sA"/>
<rect x="155.1" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="161.6" y="173.8" class="num s3" text-anchor="middle">4</text>
<circle cx="169" cy="219" r="19" class="fillA sA s4"/>
<text x="169" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">H</tspan>4</text>
<line x1="158.5" y1="118" x2="217" y2="200" pathLength="1" class="draw s3 sA"/>
<rect x="188.3" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="194.8" y="173.8" class="num s3" text-anchor="middle">5</text>
<circle cx="217" cy="219" r="19" class="fillA sA s4"/>
<text x="217" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">H</tspan>5</text>
<line x1="167.5" y1="118" x2="265" y2="200" pathLength="1" class="draw s3 sA"/>
<rect x="221.4" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="227.9" y="173.8" class="num s3" text-anchor="middle">6</text>
<circle cx="265" cy="219" r="19" class="fillA sA s4"/>
<text x="265" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">H</tspan>6</text>
<line x1="290" y1="46" x2="435" y2="88" pathLength="1" class="draw s1 sB"/>
<rect x="352.5" y="58" width="20" height="18" class="fillW nostroke s1"/>
<text x="362.5" y="72" class="lbl s1" text-anchor="middle">T</text>
<rect x="406" y="88" width="58" height="30" rx="6" class="fillB sB s2"/>
<text x="435" y="108" class="bn s2" text-anchor="middle">ছক্কা</text>
<line x1="412.5" y1="118" x2="315" y2="200" pathLength="1" class="draw s3 sB"/>
<rect x="345.6" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="352.1" y="173.8" class="num s3" text-anchor="middle">1</text>
<circle cx="315" cy="219" r="19" class="fillB sB s4"/>
<text x="315" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">T</tspan>1</text>
<line x1="421.5" y1="118" x2="363" y2="200" pathLength="1" class="draw s3 sB"/>
<rect x="378.7" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="385.2" y="173.8" class="num s3" text-anchor="middle">2</text>
<circle cx="363" cy="219" r="19" class="fillB sB s4"/>
<text x="363" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">T</tspan>2</text>
<line x1="430.5" y1="118" x2="411" y2="200" pathLength="1" class="draw s3 sB"/>
<rect x="411.9" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="418.4" y="173.8" class="num s3" text-anchor="middle">3</text>
<circle cx="411" cy="219" r="19" class="fillB sB s4"/>
<text x="411" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">T</tspan>3</text>
<line x1="439.5" y1="118" x2="459" y2="200" pathLength="1" class="draw s3 sB"/>
<rect x="445.1" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="451.6" y="173.8" class="num s3" text-anchor="middle">4</text>
<circle cx="459" cy="219" r="19" class="fillB sB s4"/>
<text x="459" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">T</tspan>4</text>
<line x1="448.5" y1="118" x2="507" y2="200" pathLength="1" class="draw s3 sB"/>
<rect x="478.3" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="484.8" y="173.8" class="num s3" text-anchor="middle">5</text>
<circle cx="507" cy="219" r="19" class="fillB sB s4"/>
<text x="507" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">T</tspan>5</text>
<line x1="457.5" y1="118" x2="555" y2="200" pathLength="1" class="draw s3 sB"/>
<rect x="511.5" y="159.8" width="13" height="18" class="fillW nostroke s3"/>
<text x="518" y="173.8" class="num s3" text-anchor="middle">6</text>
<circle cx="555" cy="219" r="19" class="fillB sB s4"/>
<text x="555" y="224" class="num s4" text-anchor="middle"><tspan font-style="italic">T</tspan>6</text>
</svg>
:::

প্রতিটি পথ ধরে ওপর থেকে নিচে নামলে একটি করে নমুনা বিন্দু পাওয়া যায়। যেমন $H$ শাখা ধরে নেমে $4$ শাখায় গেলে $H4$।

নমুনাক্ষেত্র:
$$\begin{aligned}
S = \{&H1, H2, H3, H4, H5, H6, \\
&T1, T2, T3, T4, T5, T6\}
\end{aligned}$$

মোট নমুনা বিন্দু $= 2\times 6 = 12$টি। মুদ্রা ও ছক্কা নিরপেক্ষ হলে প্রতিটি নমুনা বিন্দুর সম্ভাবনা $\dfrac{1}{12}$।

**উত্তর:** চিত্রের tree-টিই নির্ণেয় probability tree; এতে নমুনা বিন্দু $12$টি।
:::

::: tip
আগে ছক্কা, পরে মুদ্রা ধরেও tree আঁকা যায়। তখন প্রথমে $6$টি শাখা, তারপর প্রতিটি থেকে $2$টি শাখা হবে এবং বিন্দুগুলো $1H, 1T, 2H, \ldots$ আকারে লেখা হবে। মোট সংখ্যা তখনও $6\times2=12$।
:::

::: q ৭
Probability tree-এর সাহায্যে নিচের ছকটি পূরণ করো:

| মুদ্রা নিক্ষেপ | সকল সম্ভাব্য ফলাফল | সম্ভাবনা |
|---|---|---|
| একবার মুদ্রা নিক্ষেপ | | $P(T)=$ |
| দুইবার মুদ্রা নিক্ষেপ | | $P(1H)=$ <br> $P(HT)=$ |
| তিনবার মুদ্রা নিক্ষেপ | | $P(HHT)=$ <br> $P(2H)=$ |
:::
::: sol
আলাদা তিনটি tree না এঁকে একটিই আঁকা যায়। প্রতিটি নিক্ষেপের পর যে ঘরগুলো পাওয়া যায়, সেগুলোই ততবার নিক্ষেপের সকল সম্ভাব্য ফলাফল।

::: fig চিত্র: একই tree-এ একবার, দুইবার ও তিনবার মুদ্রা নিক্ষেপের সব ফলাফল
<svg viewBox="0 0 520 308" width="520" class="anim">
<rect x="12" y="162" width="46" height="28" rx="6" class="fillC sC "/>
<text x="35" y="181" class="bn " text-anchor="middle">শুরু</text>
<text x="160" y="20" class="bn b s1" text-anchor="middle">১ম নিক্ষেপের পর</text>
<line x1="58" y1="176" x2="147" y2="112" pathLength="1" class="draw s1 sA"/>
<rect x="147" y="101.5" width="26" height="21" rx="6" class="fillA sA s2"/>
<text x="160" y="117" class="num s2" text-anchor="middle">H</text>
<line x1="58" y1="176" x2="147" y2="240" pathLength="1" class="draw s1 sB"/>
<rect x="147" y="229.5" width="26" height="21" rx="6" class="fillB sB s2"/>
<text x="160" y="245" class="num s2" text-anchor="middle">T</text>
<text x="300" y="20" class="bn b s3" text-anchor="middle">২য় নিক্ষেপের পর</text>
<line x1="173" y1="112" x2="282" y2="80" pathLength="1" class="draw s3 sA"/>
<rect x="282" y="69.5" width="36" height="21" rx="6" class="fillA sA s4"/>
<text x="300" y="85" class="num s4" text-anchor="middle">HH</text>
<line x1="173" y1="112" x2="282" y2="144" pathLength="1" class="draw s3 sB"/>
<rect x="282" y="133.5" width="36" height="21" rx="6" class="fillB sB s4"/>
<text x="300" y="149" class="num s4" text-anchor="middle">HT</text>
<line x1="173" y1="240" x2="282" y2="208" pathLength="1" class="draw s3 sA"/>
<rect x="282" y="197.5" width="36" height="21" rx="6" class="fillA sA s4"/>
<text x="300" y="213" class="num s4" text-anchor="middle">TH</text>
<line x1="173" y1="240" x2="282" y2="272" pathLength="1" class="draw s3 sB"/>
<rect x="282" y="261.5" width="36" height="21" rx="6" class="fillB sB s4"/>
<text x="300" y="277" class="num s4" text-anchor="middle">TT</text>
<text x="450" y="20" class="bn b s5" text-anchor="middle">৩য় নিক্ষেপের পর</text>
<line x1="318" y1="80" x2="427" y2="64" pathLength="1" class="draw s5 sA"/>
<rect x="427" y="53.5" width="46" height="21" rx="6" class="fillA sA s6"/>
<text x="450" y="69" class="num s6" text-anchor="middle">HHH</text>
<line x1="318" y1="80" x2="427" y2="96" pathLength="1" class="draw s5 sB"/>
<rect x="427" y="85.5" width="46" height="21" rx="6" class="fillB sB s6"/>
<text x="450" y="101" class="num s6" text-anchor="middle">HHT</text>
<line x1="318" y1="144" x2="427" y2="128" pathLength="1" class="draw s5 sA"/>
<rect x="427" y="117.5" width="46" height="21" rx="6" class="fillA sA s6"/>
<text x="450" y="133" class="num s6" text-anchor="middle">HTH</text>
<line x1="318" y1="144" x2="427" y2="160" pathLength="1" class="draw s5 sB"/>
<rect x="427" y="149.5" width="46" height="21" rx="6" class="fillB sB s6"/>
<text x="450" y="165" class="num s6" text-anchor="middle">HTT</text>
<line x1="318" y1="208" x2="427" y2="192" pathLength="1" class="draw s5 sA"/>
<rect x="427" y="181.5" width="46" height="21" rx="6" class="fillA sA s6"/>
<text x="450" y="197" class="num s6" text-anchor="middle">THH</text>
<line x1="318" y1="208" x2="427" y2="224" pathLength="1" class="draw s5 sB"/>
<rect x="427" y="213.5" width="46" height="21" rx="6" class="fillB sB s6"/>
<text x="450" y="229" class="num s6" text-anchor="middle">THT</text>
<line x1="318" y1="272" x2="427" y2="256" pathLength="1" class="draw s5 sA"/>
<rect x="427" y="245.5" width="46" height="21" rx="6" class="fillA sA s6"/>
<text x="450" y="261" class="num s6" text-anchor="middle">TTH</text>
<line x1="318" y1="272" x2="427" y2="288" pathLength="1" class="draw s5 sB"/>
<rect x="427" y="277.5" width="46" height="21" rx="6" class="fillB sB s6"/>
<text x="450" y="293" class="num s6" text-anchor="middle">TTT</text>
</svg>
:::

মুদ্রাটি নিরপেক্ষ, তাই একই স্তম্ভের ফলাফলগুলো সমসম্ভাব্য। সূত্র:
$$\text{সম্ভাবনা}=\frac{\text{অনুকূল ফলাফল}}{\text{সমগ্র সম্ভাব্য ফলাফল}}$$

**একবার নিক্ষেপ:** নমুনাক্ষেত্র $\{H, T\}$, মোট $2$টি বিন্দু। $T$ আছে $1$টি।
$$\therefore P(T)=\frac12$$

**দুইবার নিক্ষেপ:** নমুনাক্ষেত্র $\{HH, HT, TH, TT\}$, মোট $4$টি বিন্দু।

- $P(1H)$ মানে কেবল একটি $H$ আসার সম্ভাবনা। অনুকূল ফলাফল $\{HT, TH\}$, অর্থাৎ $2$টি। $\therefore P(1H)=\dfrac24=\dfrac12$
- $P(HT)$ মানে প্রথমে $H$, পরে $T$ আসার সম্ভাবনা। অনুকূল ফলাফল শুধু $\{HT\}$, অর্থাৎ $1$টি। $\therefore P(HT)=\dfrac14$

**তিনবার নিক্ষেপ:** নমুনাক্ষেত্র $\{HHH, HHT, HTH, HTT, THH, THT, TTH, TTT\}$, মোট $8$টি বিন্দু।

- $P(HHT)$-এর অনুকূল ফলাফল শুধু $\{HHT\}$, অর্থাৎ $1$টি। $\therefore P(HHT)=\dfrac18$
- $P(2H)$ মানে ঠিক দুটি $H$ আসার সম্ভাবনা। অনুকূল ফলাফল $\{HHT, HTH, THH\}$, অর্থাৎ $3$টি। $\therefore P(2H)=\dfrac38$

**উত্তর:** পূরণ করা ছক —

| মুদ্রা নিক্ষেপ | সকল সম্ভাব্য ফলাফল | সম্ভাবনা |
|---|---|---|
| একবার মুদ্রা নিক্ষেপ | $H,\ T$ | $P(T)=\dfrac12$ |
| দুইবার মুদ্রা নিক্ষেপ | $HH,\ HT,\ TH,\ TT$ | $P(1H)=\dfrac12,\ \ P(HT)=\dfrac14$ |
| তিনবার মুদ্রা নিক্ষেপ | $HHH,\ HHT,\ HTH,\ HTT,$ <br> $THH,\ THT,\ TTH,\ TTT$ | $P(HHT)=\dfrac18,\ \ P(2H)=\dfrac38$ |
:::

::: warn
$P(1H)$ আর $P(HT)$ এক নয়। $HT$-তে ক্রম নির্দিষ্ট (আগে $H$, পরে $T$)। $1H$-এ ক্রম যা-ই হোক, $H$ একটি হলেই চলে। তাই $HT$ ও $TH$ দুটিই গুনতে হয়।
:::

::: q ৮
কোনো একজন লোকের ঢাকা হতে রাজশাহী ট্রেনে যাওয়ার সম্ভাবনা $\dfrac59$ এবং রাজশাহী হতে দিনাজপুর বাসে যাওয়ার সম্ভাবনা $\dfrac27$। Probability tree ব্যবহার করে —

(ক) লোকটি ঢাকা হতে রাজশাহী ট্রেনে নয় এবং রাজশাহী হতে দিনাজপুর বাসে যাওয়ার সম্ভাবনা কত বের করো।

(খ) লোকটি রাজশাহী ট্রেনে কিন্তু দিনাজপুর বাসে না যাওয়ার সম্ভাবনা বের করো।
:::
::: sol
কোনো ঘটনা ঘটা ও না ঘটার সম্ভাবনার যোগফল $1$। তাই “নয়” শাখাগুলোর সম্ভাবনা:
$$\begin{aligned}
P[\text{রাজশাহী ট্রেনে নয়}] &= 1-\frac59=\frac49 \\
P[\text{দিনাজপুর বাসে নয়}] &= 1-\frac27=\frac57
\end{aligned}$$

::: fig চিত্র: ঢাকা → রাজশাহী → দিনাজপুর যাত্রার probability tree (নিচে প্রতিটি পথের সম্ভাবনা)
<svg viewBox="0 0 560 290" width="560" class="anim">
<rect x="250" y="9" width="60" height="30" rx="6" class="fillC sC "/>
<text x="280" y="29" class="bn " text-anchor="middle">ঢাকা</text>
<line x1="265" y1="39" x2="145" y2="108" pathLength="1" class="draw s1 sA"/>
<text x="167" y="66" class="bn s1" text-anchor="middle">ট্রেনে</text>
<rect x="189.5" y="66" width="31" height="18" class="fillW nostroke s1"/>
<text x="205" y="80" class="num s1" text-anchor="middle">5/9</text>
<rect x="107" y="108" width="76" height="30" rx="6" class="fillA sA s2"/>
<text x="145" y="128" class="bn s2" text-anchor="middle">রাজশাহী</text>
<line x1="131" y1="138" x2="79" y2="208" pathLength="1" class="draw s3 sG"/>
<text x="75" y="164" class="bn s3" text-anchor="middle">বাসে</text>
<rect x="89.5" y="166" width="31" height="18" class="fillW nostroke s3"/>
<text x="105" y="180" class="num s3" text-anchor="middle">2/7</text>
<rect x="39" y="208" width="80" height="30" rx="6" class="fillW sG s4"/>
<text x="79" y="228" class="bn s4" text-anchor="middle">দিনাজপুর</text>
<text x="79" y="258" class="num s5" text-anchor="middle">10/63</text>
<line x1="159" y1="138" x2="211" y2="208" pathLength="1" class="draw s3 thick sD"/>
<text x="225" y="164" class="bn s3" text-anchor="middle">বাসে নয়</text>
<rect x="169.5" y="166" width="31" height="18" class="fillW nostroke s3"/>
<text x="185" y="180" class="num s3" text-anchor="middle">5/7</text>
<rect x="171" y="208" width="80" height="30" rx="6" class="fillD sD s4"/>
<text x="211" y="228" class="bn s4" text-anchor="middle">দিনাজপুর</text>
<text x="211" y="258" class="num b s5" text-anchor="middle">25/63</text>
<text x="211" y="280" class="bn b s5 tD" text-anchor="middle">(খ)</text>
<line x1="295" y1="39" x2="415" y2="108" pathLength="1" class="draw s1 sB"/>
<text x="401" y="66" class="bn s1" text-anchor="middle">ট্রেনে নয়</text>
<rect x="339.5" y="66" width="31" height="18" class="fillW nostroke s1"/>
<text x="355" y="80" class="num s1" text-anchor="middle">4/9</text>
<rect x="377" y="108" width="76" height="30" rx="6" class="fillB sB s2"/>
<text x="415" y="128" class="bn s2" text-anchor="middle">রাজশাহী</text>
<line x1="401" y1="138" x2="349" y2="208" pathLength="1" class="draw s3 thick sC"/>
<text x="345" y="164" class="bn s3" text-anchor="middle">বাসে</text>
<rect x="359.5" y="166" width="31" height="18" class="fillW nostroke s3"/>
<text x="375" y="180" class="num s3" text-anchor="middle">2/7</text>
<rect x="309" y="208" width="80" height="30" rx="6" class="fillC sC s4"/>
<text x="349" y="228" class="bn s4" text-anchor="middle">দিনাজপুর</text>
<text x="349" y="258" class="num b s5" text-anchor="middle">8/63</text>
<text x="349" y="280" class="bn b s5 tC" text-anchor="middle">(ক)</text>
<line x1="429" y1="138" x2="481" y2="208" pathLength="1" class="draw s3 sG"/>
<text x="495" y="164" class="bn s3" text-anchor="middle">বাসে নয়</text>
<rect x="439.5" y="166" width="31" height="18" class="fillW nostroke s3"/>
<text x="455" y="180" class="num s3" text-anchor="middle">5/7</text>
<rect x="441" y="208" width="80" height="30" rx="6" class="fillW sG s4"/>
<text x="481" y="228" class="bn s4" text-anchor="middle">দিনাজপুর</text>
<text x="481" y="258" class="num s5" text-anchor="middle">20/63</text>
</svg>
:::

একটি পথের সম্ভাবনা পেতে সেই পথের শাখাগুলোর সম্ভাবনা গুণ করতে হয়।

**(ক)** পথ: রাজশাহী ট্রেনে নয় → দিনাজপুর বাসে।
$$\begin{aligned}
P[\text{রাজশাহী ট্রেনে নয়, দিনাজপুর বাসে}] &= \frac49\times\frac27 \\
&= \frac{8}{63}
\end{aligned}$$

**(খ)** পথ: রাজশাহী ট্রেনে → দিনাজপুর বাসে নয়।
$$\begin{aligned}
P[\text{রাজশাহী ট্রেনে, দিনাজপুর বাসে নয়}] &= \frac59\times\frac57 \\
&= \frac{25}{63}
\end{aligned}$$

**যাচাই:** চারটি পথের সম্ভাবনার যোগফল $\dfrac{10}{63}+\dfrac{25}{63}+\dfrac{8}{63}+\dfrac{20}{63}=\dfrac{63}{63}=1$, তাই tree-টি ঠিক আছে।

**উত্তর:** (ক) $\dfrac{8}{63}$; (খ) $\dfrac{25}{63}$
:::

