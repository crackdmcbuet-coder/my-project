### শাখায় সম্ভাবনা লেখা tree

এতক্ষণ প্রতি ধাপের ফলাফলগুলো সমসম্ভাব্য ছিল, তাই শেষ প্রান্ত গুনলেই চলত। কিন্তু কেউ বাসে যাবে তার সম্ভাবনা $\dfrac25$, আর বাসে যাবে না তার সম্ভাবনা $\dfrac35$ হলে শাখা দুটি সমান নয়। তখন প্রান্ত না গুনে **প্রতিটি শাখার গায়ে তার সম্ভাবনা** লিখতে হয়।

::: formula Tree-তে সম্ভাবনা হিসাবের তিনটি নিয়ম
1. **‘নয়’ শাখা:** $P(\text{ঘটবে না})=1-P(\text{ঘটবে})$। তাই একই মোড় থেকে বের হওয়া সব শাখার সম্ভাবনার যোগফল $1$।
2. **একটি পথ বরাবর গুণ:** কোনো শেষ প্রান্তে পৌঁছানোর সম্ভাবনা = সেই পথের সব শাখার সম্ভাবনার গুণফল।
3. **আলাদা আলাদা পথের যোগ:** একাধিক শেষ প্রান্ত অনুকূল হলে তাদের সম্ভাবনা যোগ করো, কারণ প্রান্তগুলো পরস্পর বিচ্ছিন্ন।

**খেয়াল রাখো:** পরের ধাপের শাখায় সেই সম্ভাবনাই বসে, যা আগের ধাপের ফলাফলটি ঘটে যাওয়ার পরে প্রযোজ্য।
:::

পাঠ্যবইয়ে নিয়মগুলো আলাদা করে লেখা নেই, উদাহরণ ৯-এ সরাসরি ব্যবহার করা হয়েছে।

::: concept পথ বরাবর কেন গুণ
ধরো, একই যাত্রা $40$ বার হলো, আর ফলাফলগুলো ঠিক সম্ভাবনার অনুপাতেই এল।

- $40$ বারের $\dfrac25$ অংশে বাসে খুলনা: $40\times\dfrac25=16$ বার।

- ঐ $16$ বারের $\dfrac38$ অংশে তারপর ট্রেনে নয়: $16\times\dfrac38=6$ বার।

তাহলে দুটিই ঘটল $40$ বারে $6$ বার, অর্থাৎ $\dfrac6{40}$ অংশে। সরাসরি গুণ করলেও $\dfrac25\times\dfrac38=\dfrac6{40}$। গুণ মানে আসলে **অংশের অংশ** নেওয়া।

::: fig চিত্র: $5\times8=40$টি সমান ঘরে $\dfrac25$ অংশের $\dfrac38$ অংশ
<svg viewBox="0 0 480 225" width="460" class="anim">
<rect x="110" y="44" width="34" height="21" class="fillW thin sG"/>
<rect x="144" y="44" width="34" height="21" class="fillW thin sG"/>
<rect x="178" y="44" width="34" height="21" class="fillW thin sG"/>
<rect x="212" y="44" width="34" height="21" class="fillW thin sG"/>
<rect x="246" y="44" width="34" height="21" class="fillW thin sG"/>
<rect x="110" y="65" width="34" height="21" class="fillW thin sG"/>
<rect x="144" y="65" width="34" height="21" class="fillW thin sG"/>
<rect x="178" y="65" width="34" height="21" class="fillW thin sG"/>
<rect x="212" y="65" width="34" height="21" class="fillW thin sG"/>
<rect x="246" y="65" width="34" height="21" class="fillW thin sG"/>
<rect x="110" y="86" width="34" height="21" class="fillW thin sG"/>
<rect x="144" y="86" width="34" height="21" class="fillW thin sG"/>
<rect x="178" y="86" width="34" height="21" class="fillW thin sG"/>
<rect x="212" y="86" width="34" height="21" class="fillW thin sG"/>
<rect x="246" y="86" width="34" height="21" class="fillW thin sG"/>
<rect x="110" y="107" width="34" height="21" class="fillW thin sG"/>
<rect x="144" y="107" width="34" height="21" class="fillW thin sG"/>
<rect x="178" y="107" width="34" height="21" class="fillW thin sG"/>
<rect x="212" y="107" width="34" height="21" class="fillW thin sG"/>
<rect x="246" y="107" width="34" height="21" class="fillW thin sG"/>
<rect x="110" y="128" width="34" height="21" class="fillW thin sG"/>
<rect x="144" y="128" width="34" height="21" class="fillW thin sG"/>
<rect x="178" y="128" width="34" height="21" class="fillW thin sG"/>
<rect x="212" y="128" width="34" height="21" class="fillW thin sG"/>
<rect x="246" y="128" width="34" height="21" class="fillW thin sG"/>
<rect x="110" y="149" width="34" height="21" class="fillW thin sG"/>
<rect x="144" y="149" width="34" height="21" class="fillW thin sG"/>
<rect x="178" y="149" width="34" height="21" class="fillW thin sG"/>
<rect x="212" y="149" width="34" height="21" class="fillW thin sG"/>
<rect x="246" y="149" width="34" height="21" class="fillW thin sG"/>
<rect x="110" y="170" width="34" height="21" class="fillW thin sG"/>
<rect x="144" y="170" width="34" height="21" class="fillW thin sG"/>
<rect x="178" y="170" width="34" height="21" class="fillW thin sG"/>
<rect x="212" y="170" width="34" height="21" class="fillW thin sG"/>
<rect x="246" y="170" width="34" height="21" class="fillW thin sG"/>
<rect x="110" y="191" width="34" height="21" class="fillW thin sG"/>
<rect x="144" y="191" width="34" height="21" class="fillW thin sG"/>
<rect x="178" y="191" width="34" height="21" class="fillW thin sG"/>
<rect x="212" y="191" width="34" height="21" class="fillW thin sG"/>
<rect x="246" y="191" width="34" height="21" class="fillW thin sG"/>
<rect x="110" y="44" width="68" height="168" class="fillA sA s1"/>
<rect x="110" y="149" width="68" height="63" class="fillB sB s2"/>
<line x1="110" y1="44" x2="110" y2="212" class="thin sG"/>
<line x1="144" y1="44" x2="144" y2="212" class="thin sG"/>
<line x1="178" y1="44" x2="178" y2="212" class="thin sG"/>
<line x1="212" y1="44" x2="212" y2="212" class="thin sG"/>
<line x1="246" y1="44" x2="246" y2="212" class="thin sG"/>
<line x1="280" y1="44" x2="280" y2="212" class="thin sG"/>
<line x1="110" y1="44" x2="280" y2="44" class="thin sG"/>
<line x1="110" y1="65" x2="280" y2="65" class="thin sG"/>
<line x1="110" y1="86" x2="280" y2="86" class="thin sG"/>
<line x1="110" y1="107" x2="280" y2="107" class="thin sG"/>
<line x1="110" y1="128" x2="280" y2="128" class="thin sG"/>
<line x1="110" y1="149" x2="280" y2="149" class="thin sG"/>
<line x1="110" y1="170" x2="280" y2="170" class="thin sG"/>
<line x1="110" y1="191" x2="280" y2="191" class="thin sG"/>
<line x1="110" y1="212" x2="280" y2="212" class="thin sG"/>
<line x1="178" y1="38" x2="178" y2="212" class="aux thick s1"/>
<line x1="104" y1="149" x2="280" y2="149" class="hl thick s2"/>
<text x="144" y="30" class="bn tA s1" text-anchor="middle">বাসে 2 ভাগ</text>
<text x="229" y="30" class="bn s1" text-anchor="middle">বাসে নয় 3 ভাগ</text>
<text x="98" y="101.5" class="bn s2" text-anchor="end">ট্রেনে 5 ভাগ</text>
<text x="98" y="185.5" class="bn tB s2" text-anchor="end">ট্রেনে নয় 3 ভাগ</text>
<line x1="161.0" y1="180.5" x2="318" y2="180.5" class="lead arrow s3"/>
<text x="326" y="176.5" class="bn tB b s3" text-anchor="start">বাসে এবং ট্রেনে নয়</text>
<text x="326" y="196.5" class="bn tB s3" text-anchor="start">40টি ঘরের মধ্যে 6টি</text>
</svg>
:::
:::

মুদ্রার বেলায়ও নিয়মটি মেলে। উদাহরণ ৬-এ প্রতি শাখার সম্ভাবনা $\dfrac12$, তাই $P(HT)=\dfrac12\times\dfrac12=\dfrac14$, যা গুনে পাওয়া উত্তরের সমান।

::: example উদাহরণ ৯ (বাস ও ট্রেন)
একজন লোকের ঢাকা থেকে খুলনায় বাসে যাওয়ার সম্ভাবনা $\dfrac25$ এবং খুলনা থেকে রাজশাহী ট্রেনে যাওয়ার সম্ভাবনা $\dfrac58$। লোকটির খুলনায় বাসে এবং রাজশাহীতে ট্রেনে না যাওয়ার সম্ভাবনা কত? Probability tree ব্যবহার করে দেখাও।

::: sol
আগে ‘নয়’ শাখা দুটির সম্ভাবনা বের করি। খুলনায় যেভাবেই পৌঁছাক, সেখান থেকে ট্রেনে যাওয়ার সম্ভাবনা একই $\left(\dfrac58\right)$ ধরা হয়েছে, তাই দুই পাশের দ্বিতীয় ধাপ একই রকম।

$$\begin{aligned}
P(\text{বাসে নয়}) &= 1-\frac25=\frac35 \\
P(\text{ট্রেনে নয়}) &= 1-\frac58=\frac38
\end{aligned}$$

আমাদের পথ (নিচের চিত্রে কমলা): ঢাকা থেকে বাসে খুলনা, তারপর ট্রেনে নয়। এই পথের দুটি শাখার সম্ভাবনা গুণ করি।

$$\begin{aligned}
P(\text{খুলনা বাসে, রাজশাহী ট্রেনে নয়}) &= \frac25\times\frac38 \\
&= \frac{6}{40} \\
&= \frac{3}{20}
\end{aligned}$$

::: fig চিত্র: শাখায় সম্ভাবনা লেখা tree; সবার নিচে প্রতিটি পথের গুণফল
<svg viewBox="0 0 560 272" width="540" class="anim">
<rect x="235" y="7" width="90" height="26" rx="6" class="fillA sA s1"/>
<text x="280" y="25" class="bn tA s1" text-anchor="middle">ঢাকা</text>
<line x1="280" y1="33" x2="140" y2="97" pathLength="1" class="draw s2 hl thick"/>
<text x="196" y="58" class="bn s2" text-anchor="end">বাসে</text>
<text x="226" y="79" class="num tB s2" text-anchor="middle">2</text>
<line x1="220.5" y1="83" x2="231.5" y2="83" class="thin s2"/>
<text x="226" y="96" class="num tB s2" text-anchor="middle">5</text>
<rect x="95" y="97" width="90" height="26" rx="6" class="fillA sA s3"/>
<text x="140" y="115" class="bn tA s3" text-anchor="middle">খুলনা</text>
<line x1="140" y1="123" x2="68" y2="197" pathLength="1" class="draw s4"/>
<text x="94" y="157" class="bn s4" text-anchor="end">ট্রেনে</text>
<text x="120" y="175" class="num tB s4" text-anchor="middle">5</text>
<line x1="114.5" y1="179" x2="125.5" y2="179" class="thin s4"/>
<text x="120" y="192" class="num tB s4" text-anchor="middle">8</text>
<rect x="20" y="198" width="96" height="26" rx="6" class="fillC sC s5"/>
<text x="68" y="216" class="bn tC s5" text-anchor="middle">রাজশাহী</text>
<text x="68" y="247" class="num tD s6" text-anchor="middle">10</text>
<line x1="59" y1="251" x2="77" y2="251" class="thin s6"/>
<text x="68" y="264" class="num tD s6" text-anchor="middle">40</text>
<line x1="140" y1="123" x2="212" y2="197" pathLength="1" class="draw s4 hl thick"/>
<text x="186" y="157" class="bn s4" text-anchor="start">ট্রেনে নয়</text>
<text x="160" y="175" class="num tB s4" text-anchor="middle">3</text>
<line x1="154.5" y1="179" x2="165.5" y2="179" class="thin s4"/>
<text x="160" y="192" class="num tB s4" text-anchor="middle">8</text>
<rect x="164" y="198" width="96" height="26" rx="6" class="fillB sB s5"/>
<text x="212" y="216" class="bn tB s5" text-anchor="middle">রাজশাহী</text>
<text x="212" y="247" class="num tD s6" text-anchor="middle">6</text>
<line x1="203" y1="251" x2="221" y2="251" class="thin s6"/>
<text x="212" y="264" class="num tD s6" text-anchor="middle">40</text>
<line x1="280" y1="33" x2="420" y2="97" pathLength="1" class="draw s2"/>
<text x="364" y="58" class="bn s2" text-anchor="start">বাসে নয়</text>
<text x="334" y="79" class="num tB s2" text-anchor="middle">3</text>
<line x1="328.5" y1="83" x2="339.5" y2="83" class="thin s2"/>
<text x="334" y="96" class="num tB s2" text-anchor="middle">5</text>
<rect x="375" y="97" width="90" height="26" rx="6" class="fillA sA s3"/>
<text x="420" y="115" class="bn tA s3" text-anchor="middle">খুলনা</text>
<line x1="420" y1="123" x2="348" y2="197" pathLength="1" class="draw s4"/>
<text x="374" y="157" class="bn s4" text-anchor="end">ট্রেনে</text>
<text x="400" y="175" class="num tB s4" text-anchor="middle">5</text>
<line x1="394.5" y1="179" x2="405.5" y2="179" class="thin s4"/>
<text x="400" y="192" class="num tB s4" text-anchor="middle">8</text>
<rect x="300" y="198" width="96" height="26" rx="6" class="fillC sC s5"/>
<text x="348" y="216" class="bn tC s5" text-anchor="middle">রাজশাহী</text>
<text x="348" y="247" class="num tD s6" text-anchor="middle">15</text>
<line x1="339" y1="251" x2="357" y2="251" class="thin s6"/>
<text x="348" y="264" class="num tD s6" text-anchor="middle">40</text>
<line x1="420" y1="123" x2="492" y2="197" pathLength="1" class="draw s4"/>
<text x="466" y="157" class="bn s4" text-anchor="start">ট্রেনে নয়</text>
<text x="440" y="175" class="num tB s4" text-anchor="middle">3</text>
<line x1="434.5" y1="179" x2="445.5" y2="179" class="thin s4"/>
<text x="440" y="192" class="num tB s4" text-anchor="middle">8</text>
<rect x="444" y="198" width="96" height="26" rx="6" class="fillC sC s5"/>
<text x="492" y="216" class="bn tC s5" text-anchor="middle">রাজশাহী</text>
<text x="492" y="247" class="num tD s6" text-anchor="middle">9</text>
<line x1="483" y1="251" x2="501" y2="251" class="thin s6"/>
<text x="492" y="264" class="num tD s6" text-anchor="middle">40</text>
</svg>
:::

**যাচাই:** চার পথের যোগফল $\dfrac{10}{40}+\dfrac{6}{40}+\dfrac{15}{40}+\dfrac{9}{40}=\dfrac{40}{40}=1$, তাই tree ঠিক আছে।

**উত্তর:** $\dfrac{3}{20}$
:::
:::

::: warn “এবং ট্রেনে না” কথাটির অর্থ
“খুলনায় বাসে **এবং** রাজশাহীতে ট্রেনে না” মানে খুলনায় বাসেই গেছে, শুধু রাজশাহীতে ট্রেনে যায়নি। ‘না’ কথাটি দ্বিতীয় যাত্রার জন্য। দুটিতেই ‘নয়’ ধরে $\dfrac35\times\dfrac38$ করলে ভুল হবে। আবার দুই ধাপের সম্ভাবনা যোগ করাও ভুল: $\dfrac25+\dfrac58=\dfrac{41}{40}$, যা $1$-এর বেশি, অথচ সম্ভাবনা কখনো $1$-এর বেশি হয় না।
:::

::: example অতিরিক্ত উদাহরণ ৪ (একাধিক পথের যোগ)
উদাহরণ ৯-এর লোকটি দুটি যাত্রার **ঠিক একটিতে** উল্লেখিত যান ব্যবহার করবে (হয় শুধু খুলনায় বাসে, নয়তো শুধু রাজশাহীতে ট্রেনে), এর সম্ভাবনা কত?

::: sol
অনুকূল পথ দুটি:

$$\begin{aligned}
P(\text{বাসে, তারপর ট্রেনে নয়}) &= \frac25\times\frac38=\frac6{40} \\[4pt]
P(\text{বাসে নয়, তারপর ট্রেনে}) &= \frac35\times\frac58=\frac{15}{40}
\end{aligned}$$

দুটি পথ একসাথে ঘটতে পারে না, তাই যোগ করি:
$$\frac6{40}+\frac{15}{40}=\frac{21}{40}$$

**উত্তর:** $\dfrac{21}{40}$
:::
:::

::: example অতিরিক্ত উদাহরণ ৫ (বল ফেরত না দিলে)
একটি থলিতে $3$টি লাল ও $2$টি নীল বল আছে। দৈবভাবে একটির পর একটি করে $2$টি বল তোলা হলো এবং প্রথমটি ফেরত রাখা হলো না। দুটিই লাল হওয়ার সম্ভাবনা কত?

::: sol
প্রথমবার বল $5$টি। দ্বিতীয়বার থলিতে থাকে $4$টি, তাই দ্বিতীয় ধাপের হর $4$। প্রথমটি লাল হলে লাল বাকি থাকে $2$টি, আর প্রথমটি নীল হলে লাল থাকে $3$টিই। এ কারণে দুই পাশের দ্বিতীয় ধাপের সম্ভাবনা আলাদা।

::: fig চিত্র: ফেরত না দিয়ে দুটি বল তোলার tree (কমলা পথে দুটিই লাল)
<svg viewBox="0 0 560 272" width="540" class="anim">
<rect x="235" y="7" width="90" height="26" rx="6" class="fillA sA s1"/>
<text x="280" y="25" class="bn tA s1" text-anchor="middle">প্রথম বল</text>
<line x1="280" y1="33" x2="140" y2="97" pathLength="1" class="draw s2 hl thick"/>
<text x="196" y="58" class="bn s2" text-anchor="end">লাল</text>
<text x="226" y="79" class="num tB s2" text-anchor="middle">3</text>
<line x1="220.5" y1="83" x2="231.5" y2="83" class="thin s2"/>
<text x="226" y="96" class="num tB s2" text-anchor="middle">5</text>
<rect x="95" y="97" width="90" height="26" rx="6" class="fillA sA s3"/>
<text x="140" y="115" class="bn tA s3" text-anchor="middle">দ্বিতীয় বল</text>
<line x1="140" y1="123" x2="68" y2="197" pathLength="1" class="draw s4 hl thick"/>
<text x="94" y="157" class="bn s4" text-anchor="end">লাল</text>
<text x="120" y="175" class="num tB s4" text-anchor="middle">2</text>
<line x1="114.5" y1="179" x2="125.5" y2="179" class="thin s4"/>
<text x="120" y="192" class="num tB s4" text-anchor="middle">4</text>
<rect x="20" y="198" width="96" height="26" rx="6" class="fillB sB s5"/>
<text x="68" y="216" class="bn tB s5" text-anchor="middle">লাল, লাল</text>
<text x="68" y="247" class="num tD s6" text-anchor="middle">6</text>
<line x1="59" y1="251" x2="77" y2="251" class="thin s6"/>
<text x="68" y="264" class="num tD s6" text-anchor="middle">20</text>
<line x1="140" y1="123" x2="212" y2="197" pathLength="1" class="draw s4"/>
<text x="186" y="157" class="bn s4" text-anchor="start">নীল</text>
<text x="160" y="175" class="num tB s4" text-anchor="middle">2</text>
<line x1="154.5" y1="179" x2="165.5" y2="179" class="thin s4"/>
<text x="160" y="192" class="num tB s4" text-anchor="middle">4</text>
<rect x="164" y="198" width="96" height="26" rx="6" class="fillC sC s5"/>
<text x="212" y="216" class="bn tC s5" text-anchor="middle">লাল, নীল</text>
<text x="212" y="247" class="num tD s6" text-anchor="middle">6</text>
<line x1="203" y1="251" x2="221" y2="251" class="thin s6"/>
<text x="212" y="264" class="num tD s6" text-anchor="middle">20</text>
<line x1="280" y1="33" x2="420" y2="97" pathLength="1" class="draw s2"/>
<text x="364" y="58" class="bn s2" text-anchor="start">নীল</text>
<text x="334" y="79" class="num tB s2" text-anchor="middle">2</text>
<line x1="328.5" y1="83" x2="339.5" y2="83" class="thin s2"/>
<text x="334" y="96" class="num tB s2" text-anchor="middle">5</text>
<rect x="375" y="97" width="90" height="26" rx="6" class="fillA sA s3"/>
<text x="420" y="115" class="bn tA s3" text-anchor="middle">দ্বিতীয় বল</text>
<line x1="420" y1="123" x2="348" y2="197" pathLength="1" class="draw s4"/>
<text x="374" y="157" class="bn s4" text-anchor="end">লাল</text>
<text x="400" y="175" class="num tB s4" text-anchor="middle">3</text>
<line x1="394.5" y1="179" x2="405.5" y2="179" class="thin s4"/>
<text x="400" y="192" class="num tB s4" text-anchor="middle">4</text>
<rect x="300" y="198" width="96" height="26" rx="6" class="fillC sC s5"/>
<text x="348" y="216" class="bn tC s5" text-anchor="middle">নীল, লাল</text>
<text x="348" y="247" class="num tD s6" text-anchor="middle">6</text>
<line x1="339" y1="251" x2="357" y2="251" class="thin s6"/>
<text x="348" y="264" class="num tD s6" text-anchor="middle">20</text>
<line x1="420" y1="123" x2="492" y2="197" pathLength="1" class="draw s4"/>
<text x="466" y="157" class="bn s4" text-anchor="start">নীল</text>
<text x="440" y="175" class="num tB s4" text-anchor="middle">1</text>
<line x1="434.5" y1="179" x2="445.5" y2="179" class="thin s4"/>
<text x="440" y="192" class="num tB s4" text-anchor="middle">4</text>
<rect x="444" y="198" width="96" height="26" rx="6" class="fillC sC s5"/>
<text x="492" y="216" class="bn tC s5" text-anchor="middle">নীল, নীল</text>
<text x="492" y="247" class="num tD s6" text-anchor="middle">2</text>
<line x1="483" y1="251" x2="501" y2="251" class="thin s6"/>
<text x="492" y="264" class="num tD s6" text-anchor="middle">20</text>
</svg>
:::

$$P(\text{দুটিই লাল})=\frac35\times\frac24=\frac6{20}=\frac3{10}$$

**যাচাই:** $\dfrac6{20}+\dfrac6{20}+\dfrac6{20}+\dfrac2{20}=\dfrac{20}{20}=1$

**উত্তর:** $\dfrac3{10}$
:::
:::

::: cards কখন কোনটি করবে
- **প্রান্ত গোনো**
  প্রতি ধাপের শাখাগুলো সমসম্ভাব্য হলে (নিরপেক্ষ মুদ্রা, ছক্কা)।
- **শাখা বরাবর গুণ করো**
  শাখায় আলাদা সম্ভাবনা দেওয়া থাকলে; “প্রথমে এটি **এবং** তারপর ওটি”।
- **পথগুলো যোগ করো**
  একাধিক শেষ প্রান্ত অনুকূল হলে; “এই পথ **অথবা** ওই পথ”।
- **$1$ থেকে বিয়োগ করো**
  ‘নয়’ শাখায় বা “কমপক্ষে একটি” প্রশ্নে।
:::

::: tip Tree ঠিক হলো কি না, দ্রুত যাচাই
প্রতিটি মোড়ের শাখাগুলোর যোগফল $1$ কি না দেখো, তারপর সব শেষ প্রান্তের সম্ভাবনার যোগফলও $1$ কি না দেখো। কোথাও না মিললে কোনো শাখা বাদ পড়েছে বা ভুল বসেছে।
:::

