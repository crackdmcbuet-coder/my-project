### সমীকরণের মূল

::: concept যে সংখ্যা বসালে কথাটি সত্যি হয়
$x+3=7$ একটি ধাঁধার মতো: কোন সংখ্যার সাথে $3$ যোগ করলে $7$ হয়? একেকটি সংখ্যা বসিয়ে দেখো।

| $x$ এর মান | বামপক্ষ $x+3$ | ডানপক্ষ | সমান? |
|---|---|---|---|
| $2$ | $5$ | $7$ | না |
| $3$ | $6$ | $7$ | না |
| $4$ | $7$ | $7$ | **হ্যাঁ** |
| $5$ | $8$ | $7$ | না |

শুধু $4$ বসালেই দুই পক্ষ মেলে। তাই $4$ হলো সমীকরণটির মূল।
:::

::: formula মূল ও সমীকরণ সিদ্ধ হওয়া
- **মূল:** সমীকরণ সমাধান করে চলকের যে মান পাওয়া যায়।
- **সিদ্ধ হওয়া:** চলকের জায়গায় মূল বসালে বামপক্ষ $=$ ডানপক্ষ হয়। তখন বলি, মূলটি দ্বারা সমীকরণটি সিদ্ধ হয়।
:::

::: example উদাহরণ: মূল কি না যাচাই (বাড়তি)
$2y-1=y+3$ সমীকরণটির মূল $3$, নাকি $4$?

::: sol
**$y=3$ বসিয়ে:** বামপক্ষ $=2\times3-1=5$, ডানপক্ষ $=3+3=6$। দুই পক্ষ সমান নয়, তাই $3$ মূল নয়।

**$y=4$ বসিয়ে:** বামপক্ষ $=2\times4-1=7$, ডানপক্ষ $=4+3=7$। দুই পক্ষ সমান, তাই $4$ দ্বারা সমীকরণটি সিদ্ধ হয়।

**উত্তর:** মূল $4$
:::
:::

::: tip নিজের উত্তর নিজেই পরীক্ষা করো
সমাধান শেষে পাওয়া মানটি **শুরুর সমীকরণে** বসাও। দুই পক্ষ মিললে উত্তর ঠিক, না মিললে কোথাও ভুল আছে।
:::

### সমীকরণ সমাধানের চারটি স্বতঃসিদ্ধ

যে কথা এত স্পষ্ট যে প্রমাণ ছাড়াই মেনে নেওয়া যায়, তাকে বলে **স্বতঃসিদ্ধ**। বারবার সংখ্যা বসিয়ে মূল খোঁজা কষ্টকর। এই চারটি স্বতঃসিদ্ধ দিয়ে সরাসরি মূল পাওয়া যায়।

::: concept দুই পাল্লায় একই কাজ করো
সোজা দাঁড়িপাল্লার এক পাশে কিছু রাখলে সেটি হেলে পড়ে। কিন্তু **দুই পাশে একই ওজন** রাখলে বা দুই পাশ থেকে একই ওজন তুলে নিলে পাল্লা সোজাই থাকে। সমীকরণেও তাই: এক পক্ষে যা করবে, অপর পক্ষেও ঠিক তা-ই করবে।
:::

::: formula চারটি স্বতঃসিদ্ধ
$a=b$ হলে, যেকোনো রাশি $c$ এর জন্য

- **(১) যোগ:** দুই পক্ষে একই রাশি যোগ করা যায়: $a+c=b+c$
- **(২) বিয়োগ:** দুই পক্ষ থেকে একই রাশি বিয়োগ করা যায়: $a-c=b-c$
- **(৩) গুণ:** দুই পক্ষকে একই রাশি দিয়ে গুণ করা যায়: $ac=bc$
- **(৪) ভাগ:** দুই পক্ষকে একই **অশূন্য** রাশি দিয়ে ভাগ করা যায়: $\dfrac ac=\dfrac bc$, যেখানে $c\neq0$
:::

::: fig চিত্র: শুরুতে দুই পাল্লায় $8$ করে ছিল; একই কাজ দুই পাশে করায় পাল্লা সোজাই আছে
<svg viewBox="0 0 540 392" width="480" class="anim">
<rect x="6" y="6" width="258" height="184" rx="8" class="fillW sA"/>
<text x="135" y="28" class="bn b tA" text-anchor="middle">(১) যোগ: দুই পাশে + 2</text>
<polygon points="135,58 122,150 148,150" class="fillD sD "/>
<line x1="101" y1="150" x2="169" y2="150" class="thick "/>
<line x1="67" y1="58" x2="203" y2="58" class="thick "/>
<circle cx="135" cy="58" r="4" class="dot "/>
<line x1="67" y1="58" x2="21" y2="116" class="thin "/>
<line x1="67" y1="58" x2="113" y2="116" class="thin "/>
<line x1="17" y1="116" x2="117" y2="116" class="thick "/>
<line x1="203" y1="58" x2="157" y2="116" class="thin "/>
<line x1="203" y1="58" x2="249" y2="116" class="thin "/>
<line x1="153" y1="116" x2="253" y2="116" class="thick "/>
<rect x="46" y="86" width="42" height="29" rx="4" class="fillA sA s1"/>
<text x="67" y="106" class="num b s1" text-anchor="middle">10</text>
<rect x="182" y="86" width="42" height="29" rx="4" class="fillA sA s1"/>
<text x="203" y="106" class="num b s1" text-anchor="middle">10</text>
<text x="135" y="178" class="bn small s1" text-anchor="middle">দুই পাশেই 8 + 2 = 10</text>
<rect x="276" y="6" width="258" height="184" rx="8" class="fillW sB"/>
<text x="405" y="28" class="bn b tB" text-anchor="middle">(২) বিয়োগ: দুই পাশে − 2</text>
<polygon points="405,58 392,150 418,150" class="fillD sD "/>
<line x1="371" y1="150" x2="439" y2="150" class="thick "/>
<line x1="337" y1="58" x2="473" y2="58" class="thick "/>
<circle cx="405" cy="58" r="4" class="dot "/>
<line x1="337" y1="58" x2="291" y2="116" class="thin "/>
<line x1="337" y1="58" x2="383" y2="116" class="thin "/>
<line x1="287" y1="116" x2="387" y2="116" class="thick "/>
<line x1="473" y1="58" x2="427" y2="116" class="thin "/>
<line x1="473" y1="58" x2="519" y2="116" class="thin "/>
<line x1="423" y1="116" x2="523" y2="116" class="thick "/>
<rect x="316" y="86" width="42" height="29" rx="4" class="fillB sB s2"/>
<text x="337" y="106" class="num b s2" text-anchor="middle">6</text>
<rect x="452" y="86" width="42" height="29" rx="4" class="fillB sB s2"/>
<text x="473" y="106" class="num b s2" text-anchor="middle">6</text>
<text x="405" y="178" class="bn small s2" text-anchor="middle">দুই পাশেই 8 − 2 = 6</text>
<rect x="6" y="202" width="258" height="184" rx="8" class="fillW sC"/>
<text x="135" y="224" class="bn b tC" text-anchor="middle">(৩) গুণ: দুই পাশে × 2</text>
<polygon points="135,254 122,346 148,346" class="fillD sD "/>
<line x1="101" y1="346" x2="169" y2="346" class="thick "/>
<line x1="67" y1="254" x2="203" y2="254" class="thick "/>
<circle cx="135" cy="254" r="4" class="dot "/>
<line x1="67" y1="254" x2="21" y2="312" class="thin "/>
<line x1="67" y1="254" x2="113" y2="312" class="thin "/>
<line x1="17" y1="312" x2="117" y2="312" class="thick "/>
<line x1="203" y1="254" x2="157" y2="312" class="thin "/>
<line x1="203" y1="254" x2="249" y2="312" class="thin "/>
<line x1="153" y1="312" x2="253" y2="312" class="thick "/>
<rect x="46" y="282" width="42" height="29" rx="4" class="fillC sC s3"/>
<text x="67" y="302" class="num b s3" text-anchor="middle">16</text>
<rect x="182" y="282" width="42" height="29" rx="4" class="fillC sC s3"/>
<text x="203" y="302" class="num b s3" text-anchor="middle">16</text>
<text x="135" y="374" class="bn small s3" text-anchor="middle">দুই পাশেই 8 × 2 = 16</text>
<rect x="276" y="202" width="258" height="184" rx="8" class="fillW sD"/>
<text x="405" y="224" class="bn b tD" text-anchor="middle">(৪) ভাগ: দুই পাশে ÷ 2</text>
<polygon points="405,254 392,346 418,346" class="fillD sD "/>
<line x1="371" y1="346" x2="439" y2="346" class="thick "/>
<line x1="337" y1="254" x2="473" y2="254" class="thick "/>
<circle cx="405" cy="254" r="4" class="dot "/>
<line x1="337" y1="254" x2="291" y2="312" class="thin "/>
<line x1="337" y1="254" x2="383" y2="312" class="thin "/>
<line x1="287" y1="312" x2="387" y2="312" class="thick "/>
<line x1="473" y1="254" x2="427" y2="312" class="thin "/>
<line x1="473" y1="254" x2="519" y2="312" class="thin "/>
<line x1="423" y1="312" x2="523" y2="312" class="thick "/>
<rect x="316" y="282" width="42" height="29" rx="4" class="fillD sD s4"/>
<text x="337" y="302" class="num b s4" text-anchor="middle">4</text>
<rect x="452" y="282" width="42" height="29" rx="4" class="fillD sD s4"/>
<text x="473" y="302" class="num b s4" text-anchor="middle">4</text>
<text x="405" y="374" class="bn small s4" text-anchor="middle">দুই পাশেই 8 ÷ 2 = 4</text>
</svg>
:::

::: warn শূন্য দিয়ে ভাগ করা যায় না
$0\times5=0\times2$ কথাটি সত্যি, কারণ দুই পক্ষই $0$। এখন দুই পাশ থেকে $0$ “কেটে” দিলে আসে $5=2$, যা অসম্ভব। তাই চতুর্থ স্বতঃসিদ্ধে **অশূন্য** শর্তটি জরুরি।
:::

এবার দাঁড়িপাল্লায় $x+3=7$ সমাধান করে দেখো।

::: fig চিত্র: দুই পাল্লা থেকে $3$টি করে একক তুলে নিলে $x$ একা থাকে, তাই $x=4$
<svg viewBox="0 0 600 196" width="520" class="anim">
<polygon points="125,56 112,148 138,148" class="fillD sD "/>
<line x1="91" y1="148" x2="159" y2="148" class="thick "/>
<line x1="57" y1="56" x2="193" y2="56" class="thick "/>
<circle cx="125" cy="56" r="4" class="dot "/>
<line x1="57" y1="56" x2="11" y2="114" class="thin "/>
<line x1="57" y1="56" x2="103" y2="114" class="thin "/>
<line x1="7" y1="114" x2="107" y2="114" class="thick "/>
<line x1="193" y1="56" x2="147" y2="114" class="thin "/>
<line x1="193" y1="56" x2="239" y2="114" class="thin "/>
<line x1="143" y1="114" x2="243" y2="114" class="thick "/>
<rect x="12" y="83" width="30" height="30" rx="5" class="fillA sA"/>
<text x="27" y="104" class="lbl b" text-anchor="middle">x</text>
<rect x="45" y="95" width="18" height="18" rx="3" class="fillB sB"/>
<rect x="65" y="95" width="18" height="18" rx="3" class="fillB sB"/>
<rect x="85" y="95" width="18" height="18" rx="3" class="fillB sB"/>
<rect x="154.0" y="95" width="18" height="18" rx="3" class="fillB sB"/>
<rect x="174.0" y="95" width="18" height="18" rx="3" class="fillB sB"/>
<rect x="194.0" y="95" width="18" height="18" rx="3" class="fillB sB"/>
<rect x="214.0" y="95" width="18" height="18" rx="3" class="fillB sB"/>
<rect x="164" y="75" width="18" height="18" rx="3" class="fillB sB"/>
<rect x="184" y="75" width="18" height="18" rx="3" class="fillB sB"/>
<rect x="204" y="75" width="18" height="18" rx="3" class="fillB sB"/>
<text x="125" y="184" class="num b" text-anchor="middle"><tspan font-style="italic">x</tspan> + 3 = 7</text>
<line x1="258" y1="86" x2="342" y2="86" class="arrow s1"/>
<text x="300" y="58" class="bn small s1" text-anchor="middle">দুই পাল্লা থেকেই</text>
<text x="300" y="75" class="bn small s1" text-anchor="middle">3টি করে তুলে নাও</text>
<polygon points="475,56 462,148 488,148" class="fillD sD s2"/>
<line x1="441" y1="148" x2="509" y2="148" class="thick s2"/>
<line x1="407" y1="56" x2="543" y2="56" class="thick s2"/>
<circle cx="475" cy="56" r="4" class="dot s2"/>
<line x1="407" y1="56" x2="361" y2="114" class="thin s2"/>
<line x1="407" y1="56" x2="453" y2="114" class="thin s2"/>
<line x1="357" y1="114" x2="457" y2="114" class="thick s2"/>
<line x1="543" y1="56" x2="497" y2="114" class="thin s2"/>
<line x1="543" y1="56" x2="589" y2="114" class="thin s2"/>
<line x1="493" y1="114" x2="593" y2="114" class="thick s2"/>
<rect x="392" y="83" width="30" height="30" rx="5" class="fillA sA s2"/>
<text x="407" y="104" class="lbl b s2" text-anchor="middle">x</text>
<rect x="504.0" y="95" width="18" height="18" rx="3" class="fillB sB s2"/>
<rect x="524.0" y="95" width="18" height="18" rx="3" class="fillB sB s2"/>
<rect x="544.0" y="95" width="18" height="18" rx="3" class="fillB sB s2"/>
<rect x="564.0" y="95" width="18" height="18" rx="3" class="fillB sB s2"/>
<text x="475" y="184" class="num b tC s3" text-anchor="middle"><tspan font-style="italic">x</tspan> = 4</text>
</svg>
:::

::: steps কোন স্বতঃসিদ্ধ কখন লাগাবে
1. **লক্ষ্য ঠিক করো:** এক পাশে চলককে একা রাখতে হবে।
2. **সঙ্গীকে চেনো:** চলকের সাথে কোন সংখ্যা আছে, আর তা যোগ, বিয়োগ, গুণ না ভাগ হয়ে আছে, দেখো।
3. **উল্টো কাজ করো:** যোগ থাকলে বিয়োগ, বিয়োগ থাকলে যোগ, গুণ থাকলে ভাগ, ভাগ থাকলে গুণ করো, **দুই পক্ষেই**।
4. **যাচাই করো:** পাওয়া মান শুরুর সমীকরণে বসিয়ে দেখো।
:::

::: example উদাহরণ: প্রতিটি স্বতঃসিদ্ধের একটি করে ব্যবহার (বাড়তি)
সমাধান করো: (ক) $x-6=2$  (খ) $x+5=9$  (গ) $\dfrac x3=4$  (ঘ) $3x=15$

::: sol
**(ক)** $x$ থেকে $6$ বিয়োগ আছে, তাই দুই পক্ষে $6$ যোগ করি:
$$\begin{aligned} x-6+6&=2+6 \\ \therefore\ x&=8 \end{aligned}$$
যাচাই: $8-6=2$

**(খ)** $x$ এর সাথে $5$ যোগ আছে, তাই দুই পক্ষ থেকে $5$ বিয়োগ করি:
$$\begin{aligned} x+5-5&=9-5 \\ \therefore\ x&=4 \end{aligned}$$
যাচাই: $4+5=9$

**(গ)** $x$ কে $3$ দিয়ে ভাগ করা আছে, তাই দুই পক্ষকে $3$ দিয়ে গুণ করি:
$$\begin{aligned} \frac x3\times3&=4\times3 \\ \therefore\ x&=12 \end{aligned}$$
যাচাই: $\dfrac{12}3=4$

**(ঘ)** $x$ কে $3$ দিয়ে গুণ করা আছে, তাই দুই পক্ষকে $3$ দিয়ে ভাগ করি ($3\neq0$):
$$\begin{aligned} \frac{3x}3&=\frac{15}3 \\ \therefore\ x&=5 \end{aligned}$$
যাচাই: $3\times5=15$

**উত্তর:** (ক) $8$  (খ) $4$  (গ) $12$  (ঘ) $5$
:::
:::

::: warn শুধু এক পক্ষে কাজ কোরো না
$x+5=9$ থেকে শুধু বামপক্ষের $5$ সরিয়ে $x=9$ লেখা ভুল। ডানপক্ষ থেকেও $5$ বিয়োগ করতে হবে, তাই $x=9-5=4$।
:::

### $x+3=7$ নিয়ে চারটি প্রশ্ন

::: example পাঠ্যবইয়ের প্রশ্ন (পৃষ্ঠা ১০২)
$x+3=7$ সমীকরণটির  
(ক) অজ্ঞাত রাশি বা চলক কোনটি?  
(খ) প্রক্রিয়া চিহ্ন কোনটি?  
(গ) এটি সরল সমীকরণ কি না?  
(ঘ) মূল কত?

::: sol
**(ক)** যে অক্ষরের মান জানা নেই, সেটিই চলক। এখানে চলক $x$।

**(খ)** $x$ ও $3$ এর মাঝে আছে $+$, তাই প্রক্রিয়া চিহ্ন $+$।

**(গ)** $x$ এর ঘাত $1$, তাই এটি সরল সমীকরণ।

**(ঘ)** দুই পক্ষ থেকে $3$ বিয়োগ করি:
$$\begin{aligned} x+3&=7 \\ x+3-3&=7-3 \\ \therefore\ x&=4 \end{aligned}$$
যাচাই: বামপক্ষ $=4+3=7=$ ডানপক্ষ।

**উত্তর:** (ক) $x$  (খ) $+$  (গ) হ্যাঁ, সরল সমীকরণ  (ঘ) $4$
:::
:::

::: warn “$=$” প্রক্রিয়া চিহ্ন নয়
$+,\ -,\ \times,\ \div$ কোনো হিসাব করতে বলে। কিন্তু $=$ শুধু জানায় যে দুই পক্ষ সমান। তাই প্রক্রিয়া চিহ্ন চাইলে $=$ লিখবে না।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১০৩)
$2x-1=0$ সমীকরণটির ঘাত কত? এর প্রক্রিয়া চিহ্ন কোনটি? সমীকরণটির মূল কত?

::: sol
**ঘাত:** চলক $x$ এর সূচক $1$ (কারণ $x=x^1$), তাই সমীকরণটির ঘাত $1$।

**প্রক্রিয়া চিহ্ন:** $2x$ ও $1$ এর মাঝে আছে $-$, তাই প্রক্রিয়া চিহ্ন $-$।
($2x$ মানে $2\times x$; এই গুণ চিহ্নটি লেখা হয় না, উহ্য থাকে।)

**মূল:**
$$\begin{aligned}
2x-1&=0 \\
2x-1+1&=0+1 && \text{[দুই পক্ষে } 1 \text{ যোগ করে]} \\
2x&=1 \\
\frac{2x}2&=\frac12 && \text{[দুই পক্ষকে } 2 \text{ দিয়ে ভাগ করে]} \\
\therefore\ x&=\frac12
\end{aligned}$$
যাচাই: বামপক্ষ $=2\times\dfrac12-1=1-1=0=$ ডানপক্ষ।

**উত্তর:** ঘাত $1$, প্রক্রিয়া চিহ্ন $-$, মূল $\dfrac12$
:::
:::
