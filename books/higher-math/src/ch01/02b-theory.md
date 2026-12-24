### ভেনচিত্র (Venn Diagram)

::: concept সেটের মানচিত্র
সেটের সম্পর্ক কথায় বা প্রতীকে লিখলে অনেক সময় ধরতে কষ্ট হয়, ছবিতে এক পলকে বোঝা যায়। ছবিতে সার্বিক সেট $U$ একটি আয়তক্ষেত্র, আর তার উপসেটগুলো ভেতরের বৃত্ত বা বদ্ধ ক্ষেত্র। কোনো উপাদান যে ক্ষেত্রের ভেতরে বসে, সে সেই সেটের সদস্য।
:::

গণিতবিদ জন ভেন (John Venn, ১৮৩৪–১৯২৩) এই চিত্রের উদ্ভাবক। তাঁর নামেই এর নাম **ভেনচিত্র**।

::: example উদাহরণ ৭
সার্বিক সেট $U$ এর সাপেক্ষে $A$ সেটের পূরক সেট $A'$ ভেনচিত্রে দেখাও।

::: sol
আয়তক্ষেত্রটি $U$, বৃত্তটি $A$। $A'=U\setminus A$, তাই $A'$ হলো আয়তক্ষেত্রের ভেতরের কিন্তু বৃত্তের বাইরের অংশ।

::: fig চিত্র: $U$ এর সাপেক্ষে $A'$ (রঙিন অংশ)
<svg viewBox="0 0 320 190" width="300" class="anim">
<rect x="20" y="15" width="260" height="160" class="fillB s3 nostroke"/>
<circle cx="190" cy="95" r="54" class="fillW s3 nostroke"/>
<rect x="20" y="15" width="260" height="160" pathLength="1" class="draw s1"/>
<circle cx="190" cy="95" r="54" pathLength="1" class="draw s2 sA"/>
<text x="296" y="28" class="lbl s1" text-anchor="middle">U</text>
<text x="190" y="101" class="lbl tA s2" text-anchor="middle">A</text>
<text x="80" y="101" class="lbl tB s3" text-anchor="middle">A′</text>
</svg>
:::

(পাঠ্যবইয়ের ছবিতে $A$ বৃত্তটি ছায়া করা; এখানে $A'$ অংশটি রঙিন, কারণ আমরা $A'$ খুঁজছি। সেট দুটি একই।)
:::
:::

### সেটের সংযোগ (Union) ও সেটের ছেদ (Intersection)

::: concept দুই ক্লাবের সদস্য
বিতর্ক ক্লাবে আছে রিমা, সজীব, তানিয়া। বিজ্ঞান ক্লাবে আছে তানিয়া, আরিফ। দুই ক্লাব মিলে পিকনিকে গেলে যাবে রিমা, সজীব, তানিয়া, আরিফ — এটি **সংযোগ**। তানিয়া দুই ক্লাবের সদস্য হলেও মানুষ একজনই, তাই একবারই গোনা হয়। দুই ক্লাবেই আছে শুধু তানিয়া — এটি **ছেদ**।
:::

::: formula সংযোগ সেট ও ছেদ সেট
$$A\cup B=\{x : x\in A \text{ অথবা } x\in B\}$$
$$A\cap B=\{x : x\in A \text{ এবং } x\in B\}$$
$A\cup B$ গঠিত হয় দুই সেটের সকল উপাদান নিয়ে, আর $A\cap B$ গঠিত হয় শুধু সাধারণ উপাদানগুলো নিয়ে।
:::

::: fig চিত্র: সংযোগ (বামে) ও ছেদ (ডানে)
<svg viewBox="0 0 520 215" width="500" class="anim">
<rect x="15" y="25" width="230" height="155"/>
<path d="M130 58.9 A55 55 0 1 0 130 151.1 A55 55 0 1 0 130 58.9 Z" class="fillA nostroke s2"/>
<circle cx="100" cy="105" r="55" pathLength="1" class="draw s1"/>
<circle cx="160" cy="105" r="55" pathLength="1" class="draw s1"/>
<text x="54" y="56" class="lbl s1" text-anchor="middle">A</text>
<text x="206" y="56" class="lbl s1" text-anchor="middle">B</text>
<text x="245" y="18" class="lbl" text-anchor="middle">U</text>
<rect x="275" y="25" width="230" height="155"/>
<path d="M390 58.9 A55 55 0 0 1 390 151.1 A55 55 0 0 1 390 58.9 Z" class="fillC nostroke s3"/>
<circle cx="360" cy="105" r="55" pathLength="1" class="draw s1"/>
<circle cx="420" cy="105" r="55" pathLength="1" class="draw s1"/>
<text x="314" y="56" class="lbl s1" text-anchor="middle">A</text>
<text x="466" y="56" class="lbl s1" text-anchor="middle">B</text>
<text x="505" y="18" class="lbl" text-anchor="middle">U</text>
<text x="130" y="205" class="lbl tA s2" text-anchor="middle">A ∪ B</text>
<text x="390" y="205" class="lbl tC s3" text-anchor="middle">A ∩ B</text>
</svg>
:::

::: warn
গণিতে “অথবা” মানে “অন্তত একটিতে”। যে উপাদান দুটি সেটেই আছে, সে-ও $A\cup B$ তে থাকে। শুধু যেকোনো একটিতে আছে — এমন উপাদান নিয়ে $A\cup B$ বানালে ভুল হবে।
:::

::: compare চারটি প্রক্রিয়া পাশাপাশি ($U=\{1,2,3,4,5\}$, $A=\{1,2,3\}$, $B=\{3,4\}$)
| প্রক্রিয়া | $x$ থাকার শর্ত | মূল শব্দ | ফল |
|---|---|---|---|
| $A\cup B$ | $x\in A$ অথবা $x\in B$ | অথবা | $\{1,2,3,4\}$ |
| $A\cap B$ | $x\in A$ এবং $x\in B$ | এবং | $\{3\}$ |
| $A\setminus B$ | $x\in A$ এবং $x\notin B$ | বাদ | $\{1,2\}$ |
| $A'$ | $x\in U$ এবং $x\notin A$ | নয় | $\{4,5\}$ |
:::

::: example উদাহরণ ৮
সার্বিক সেট $U=\{0,1,2,3,4,5,6,7,8,9\}$ এর দুটি উপসেট $A=\{x : x \text{ মৌলিক সংখ্যা}\}$ এবং $B=\{x : x \text{ বিজোড় সংখ্যা}\}$। নির্ণয় করো: $A\cup B$, $A\cap B$, $A'$, $B'$, $A'\cup B'$, $A'\cap B'$, $(A\cap B)'$ এবং $(A\cup B)'$।

::: sol
**প্রথমে তালিকা করি।** $1$ মৌলিক নয়, কিন্তু $2$ মৌলিক।
$$A=\{2,3,5,7\},\qquad B=\{1,3,5,7,9\}$$

**সংযোগ ও ছেদ:**
$$A\cup B=\{1,2,3,5,7,9\},\qquad A\cap B=\{3,5,7\}$$

**পূরক:** $U$ থেকে $A$ ও $B$ এর উপাদান আলাদা করে বাদ দিই।
$$A'=\{0,1,4,6,8,9\},\qquad B'=\{0,2,4,6,8\}$$

**দুই পূরকের সংযোগ ও ছেদ:**
$$A'\cup B'=\{0,1,2,4,6,8,9\},\qquad A'\cap B'=\{0,4,6,8\}$$

**সংযোগ ও ছেদের পূরক:** $U$ থেকে যথাক্রমে $A\cap B$ ও $A\cup B$ বাদ দিই।
$$(A\cap B)'=\{0,1,2,4,6,8,9\},\qquad (A\cup B)'=\{0,4,6,8\}$$

**লক্ষ করো:** এখানে $(A\cap B)'=A'\cup B'$ এবং $(A\cup B)'=A'\cap B'$। এটি কাকতালীয় নয়। সব সেটের জন্যই এমন হয়, যার প্রমাণ পাবে পরের অংশে।
:::
:::

::: warn
- $1$ মৌলিক সংখ্যা নয়, আর $2$ একমাত্র জোড় মৌলিক সংখ্যা। এই দুটিতেই সবচেয়ে বেশি ভুল হয়।
- $0$ সার্বিক সেটে আছে। পূরক লেখার সময় $0$ বাদ দিয়ো না।
:::

::: steps ভেনচিত্রে উপাদান বসানোর নিয়ম
1. **কাঠামো আঁকো:** $U$ এর আয়তক্ষেত্র ও ভেতরে পরস্পরকে কাটা দুটি বৃত্ত $A$, $B$।
2. **মাঝখান আগে:** সাধারণ অংশে $A\cap B$ এর উপাদান বসাও।
3. **বাকি $A$:** শুধু $A$ তে আছে এমন উপাদান, অর্থাৎ $A\setminus B$।
4. **বাকি $B$:** শুধু $B$ তে আছে এমন উপাদান, অর্থাৎ $B\setminus A$।
5. **বাইরে:** $U$ এর যেসব উপাদান কোনো বৃত্তে নেই, অর্থাৎ $(A\cup B)'$।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৬)
আগের পৃষ্ঠার উদাহরণের (উদাহরণ ৮) সেটগুলোকে ভেনচিত্রে দেখাও।

::: sol
**ধাপ ১: উপাদান বসানো।** মাঝখানে $A\cap B=\{3,5,7\}$; শুধু $A$ তে $\{2\}$; শুধু $B$ তে $\{1,9\}$; দুই বৃত্তের বাইরে $\{0,4,6,8\}$। মোট $3+1+2+4=10$টি, $U$ এর সব উপাদান বসে গেছে।

::: fig চিত্র: $U$, $A$ ও $B$ এর সব উপাদান
<svg viewBox="0 0 400 235" width="380" class="anim">
<rect x="20" y="20" width="350" height="195"/>
<text x="384" y="32" class="lbl" text-anchor="middle">U</text>
<circle cx="155" cy="115" r="68" pathLength="1" class="draw s1 sA"/>
<circle cx="235" cy="115" r="68" pathLength="1" class="draw s1 sB"/>
<text x="98" y="62" class="lbl tA s1" text-anchor="middle">A</text>
<text x="292" y="62" class="lbl tB s1" text-anchor="middle">B</text>
<text x="195" y="92" class="num s2" text-anchor="middle">3</text>
<text x="195" y="120" class="num s2" text-anchor="middle">5</text>
<text x="195" y="148" class="num s2" text-anchor="middle">7</text>
<text x="122" y="120" class="num s3" text-anchor="middle">2</text>
<text x="268" y="104" class="num s4" text-anchor="middle">1</text>
<text x="268" y="136" class="num s4" text-anchor="middle">9</text>
<text x="48" y="48" class="num s5" text-anchor="middle">0</text>
<text x="48" y="198" class="num s5" text-anchor="middle">4</text>
<text x="195" y="205" class="num s5" text-anchor="middle">6</text>
<text x="344" y="198" class="num s5" text-anchor="middle">8</text>
</svg>
:::

**ধাপ ২: প্রতিটি সেটের অংশ রং করা।** রঙিন অংশের ভেতরের সংখ্যাগুলোই নির্ণেয় সেট।

::: fig চিত্র: উদাহরণ ৮ এর সেটগুলো
<svg viewBox="0 0 548 292" width="540" class="anim">
<path d="M92 31.76 A36 36 0 1 0 92 90.24 A36 36 0 1 0 92 31.76 Z" class="fillA nostroke s1"/>
<rect x="8" y="8" width="168" height="108"/>
<circle cx="71" cy="61" r="36"/>
<circle cx="113" cy="61" r="36"/>
<text x="57" y="66" class="num small" text-anchor="middle">2</text>
<text x="92" y="48" class="num small" text-anchor="middle">3</text>
<text x="92" y="66" class="num small" text-anchor="middle">5</text>
<text x="92" y="84" class="num small" text-anchor="middle">7</text>
<text x="129" y="56" class="num small" text-anchor="middle">1</text>
<text x="129" y="78" class="num small" text-anchor="middle">9</text>
<text x="20" y="26" class="num small" text-anchor="middle">0</text>
<text x="20" y="110" class="num small" text-anchor="middle">4</text>
<text x="92" y="112" class="num small" text-anchor="middle">6</text>
<text x="164" y="110" class="num small" text-anchor="middle">8</text>
<text x="30" y="42" class="lbl small" text-anchor="middle">A</text>
<text x="154" y="42" class="lbl small" text-anchor="middle">B</text>
<text x="54" y="137" class="bn" text-anchor="end">(১)</text>
<text x="62" y="138" class="lbl" text-anchor="start">A ∪ B</text>
<path d="M274 31.76 A36 36 0 0 1 274 90.24 A36 36 0 0 1 274 31.76 Z" class="fillC nostroke s2"/>
<rect x="190" y="8" width="168" height="108"/>
<circle cx="253" cy="61" r="36"/>
<circle cx="295" cy="61" r="36"/>
<text x="239" y="66" class="num small" text-anchor="middle">2</text>
<text x="274" y="48" class="num small" text-anchor="middle">3</text>
<text x="274" y="66" class="num small" text-anchor="middle">5</text>
<text x="274" y="84" class="num small" text-anchor="middle">7</text>
<text x="311" y="56" class="num small" text-anchor="middle">1</text>
<text x="311" y="78" class="num small" text-anchor="middle">9</text>
<text x="202" y="26" class="num small" text-anchor="middle">0</text>
<text x="202" y="110" class="num small" text-anchor="middle">4</text>
<text x="274" y="112" class="num small" text-anchor="middle">6</text>
<text x="346" y="110" class="num small" text-anchor="middle">8</text>
<text x="212" y="42" class="lbl small" text-anchor="middle">A</text>
<text x="336" y="42" class="lbl small" text-anchor="middle">B</text>
<text x="236" y="137" class="bn" text-anchor="end">(২)</text>
<text x="244" y="138" class="lbl" text-anchor="start">A ∩ B</text>
<rect x="372" y="8" width="168" height="108" class="fillB nostroke s3"/>
<circle cx="435" cy="61" r="36" class="fillW nostroke s3"/>
<rect x="372" y="8" width="168" height="108"/>
<circle cx="435" cy="61" r="36"/>
<circle cx="477" cy="61" r="36"/>
<text x="421" y="66" class="num small" text-anchor="middle">2</text>
<text x="456" y="48" class="num small" text-anchor="middle">3</text>
<text x="456" y="66" class="num small" text-anchor="middle">5</text>
<text x="456" y="84" class="num small" text-anchor="middle">7</text>
<text x="493" y="56" class="num small" text-anchor="middle">1</text>
<text x="493" y="78" class="num small" text-anchor="middle">9</text>
<text x="384" y="26" class="num small" text-anchor="middle">0</text>
<text x="384" y="110" class="num small" text-anchor="middle">4</text>
<text x="456" y="112" class="num small" text-anchor="middle">6</text>
<text x="528" y="110" class="num small" text-anchor="middle">8</text>
<text x="394" y="42" class="lbl small" text-anchor="middle">A</text>
<text x="518" y="42" class="lbl small" text-anchor="middle">B</text>
<text x="418" y="137" class="bn" text-anchor="end">(৩)</text>
<text x="426" y="138" class="lbl" text-anchor="start">A′</text>
<rect x="8" y="158" width="168" height="108" class="fillB nostroke s4"/>
<circle cx="113" cy="211" r="36" class="fillW nostroke s4"/>
<rect x="8" y="158" width="168" height="108"/>
<circle cx="71" cy="211" r="36"/>
<circle cx="113" cy="211" r="36"/>
<text x="57" y="216" class="num small" text-anchor="middle">2</text>
<text x="92" y="198" class="num small" text-anchor="middle">3</text>
<text x="92" y="216" class="num small" text-anchor="middle">5</text>
<text x="92" y="234" class="num small" text-anchor="middle">7</text>
<text x="129" y="206" class="num small" text-anchor="middle">1</text>
<text x="129" y="228" class="num small" text-anchor="middle">9</text>
<text x="20" y="176" class="num small" text-anchor="middle">0</text>
<text x="20" y="260" class="num small" text-anchor="middle">4</text>
<text x="92" y="262" class="num small" text-anchor="middle">6</text>
<text x="164" y="260" class="num small" text-anchor="middle">8</text>
<text x="30" y="192" class="lbl small" text-anchor="middle">A</text>
<text x="154" y="192" class="lbl small" text-anchor="middle">B</text>
<text x="54" y="287" class="bn" text-anchor="end">(৪)</text>
<text x="62" y="288" class="lbl" text-anchor="start">B′</text>
<rect x="190" y="158" width="168" height="108" class="fillD nostroke s5"/>
<path d="M274 181.76 A36 36 0 0 1 274 240.24 A36 36 0 0 1 274 181.76 Z" class="fillW nostroke s5"/>
<rect x="190" y="158" width="168" height="108"/>
<circle cx="253" cy="211" r="36"/>
<circle cx="295" cy="211" r="36"/>
<text x="239" y="216" class="num small" text-anchor="middle">2</text>
<text x="274" y="198" class="num small" text-anchor="middle">3</text>
<text x="274" y="216" class="num small" text-anchor="middle">5</text>
<text x="274" y="234" class="num small" text-anchor="middle">7</text>
<text x="311" y="206" class="num small" text-anchor="middle">1</text>
<text x="311" y="228" class="num small" text-anchor="middle">9</text>
<text x="202" y="176" class="num small" text-anchor="middle">0</text>
<text x="202" y="260" class="num small" text-anchor="middle">4</text>
<text x="274" y="262" class="num small" text-anchor="middle">6</text>
<text x="346" y="260" class="num small" text-anchor="middle">8</text>
<text x="212" y="192" class="lbl small" text-anchor="middle">A</text>
<text x="336" y="192" class="lbl small" text-anchor="middle">B</text>
<text x="236" y="287" class="bn" text-anchor="end">(৫)</text>
<text x="244" y="288" class="lbl" text-anchor="start">A′ ∪ B′</text>
<rect x="372" y="158" width="168" height="108" class="fillY nostroke s6"/>
<path d="M456 181.76 A36 36 0 1 0 456 240.24 A36 36 0 1 0 456 181.76 Z" class="fillW nostroke s6"/>
<rect x="372" y="158" width="168" height="108"/>
<circle cx="435" cy="211" r="36"/>
<circle cx="477" cy="211" r="36"/>
<text x="421" y="216" class="num small" text-anchor="middle">2</text>
<text x="456" y="198" class="num small" text-anchor="middle">3</text>
<text x="456" y="216" class="num small" text-anchor="middle">5</text>
<text x="456" y="234" class="num small" text-anchor="middle">7</text>
<text x="493" y="206" class="num small" text-anchor="middle">1</text>
<text x="493" y="228" class="num small" text-anchor="middle">9</text>
<text x="384" y="176" class="num small" text-anchor="middle">0</text>
<text x="384" y="260" class="num small" text-anchor="middle">4</text>
<text x="456" y="262" class="num small" text-anchor="middle">6</text>
<text x="528" y="260" class="num small" text-anchor="middle">8</text>
<text x="394" y="192" class="lbl small" text-anchor="middle">A</text>
<text x="518" y="192" class="lbl small" text-anchor="middle">B</text>
<text x="418" y="287" class="bn" text-anchor="end">(৬)</text>
<text x="426" y="288" class="lbl" text-anchor="start">A′ ∩ B′</text>
</svg>
:::

| ছবি | রঙিন অংশের উপাদান |
|---|---|
| (১) $A\cup B$ | $1,2,3,5,7,9$ |
| (২) $A\cap B$ | $3,5,7$ |
| (৩) $A'$ | $0,1,4,6,8,9$ |
| (৪) $B'$ | $0,2,4,6,8$ |
| (৫) $A'\cup B'$ এবং $(A\cap B)'$ | $0,1,2,4,6,8,9$ |
| (৬) $A'\cap B'$ এবং $(A\cup B)'$ | $0,4,6,8$ |

ছবি (৫)-এ দুটি সেটের জন্য একই অংশ রঙিন, ছবি (৬)-এও তাই। এ কারণেই আটটি সেটের জন্য ছয়টি ছবিই যথেষ্ট।
:::
:::
