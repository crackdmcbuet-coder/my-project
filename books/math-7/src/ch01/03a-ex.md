## অনুশীলনী ১.১

::: tip এই অনুশীলনীতে যা যা লাগবে
- **মৌলিক গুণনীয়কে বর্গমূল:** সংখ্যাকে মৌলিক গুণনীয়কে ভাঙো, একই গুণনীয়ক জোড়ায় জোড়ায় সাজাও, প্রতি জোড়া থেকে একটি করে নিয়ে গুণ করো। যেমন $36=(2\times2)\times(3\times3)$, তাই $\sqrt{36}=2\times3=6$।
- **পূর্ণবর্গ চেনার উপায়:** পূর্ণবর্গ সংখ্যার প্রতিটি মৌলিক গুণনীয়ক জোড়ায় থাকে; কেউ একা থাকে না।
- **ভাগের সাহায্যে বর্গমূল:** ডান দিক থেকে দুটি করে অঙ্কে জোড়া বানিয়ে, বাম দিকের জোড়া (বা একা অঙ্ক) থেকে কাজ শুরু করো।
- **পূর্ণবর্গ বানাতে বিয়োগ:** ভাগের নিয়মে বর্গমূল করলে শেষে যা অবশিষ্ট থাকে, সেটিই বাদ দাও।
- **পূর্ণবর্গ বানাতে যোগ:** বর্গমূলের সাথে $1$ যোগ করে তার বর্গ করো, সেখান থেকে দেওয়া সংখ্যাটি বিয়োগ করো।
:::

::: q ১
মৌলিক গুণনীয়কের সাহায্যে বর্গমূল নির্ণয় করো:

(ক) $169$  (খ) $529$  (গ) $1521$  (ঘ) $11025$
:::
::: sol
প্রথমে প্রতিটি সংখ্যাকে ছোট মৌলিক সংখ্যা দিয়ে পরপর ভাগ করি।

::: fig চিত্র: মৌলিক গুণনীয়কে বিশ্লেষণ (বামের সংখ্যাগুলো ও সবার নিচের সংখ্যাটি মৌলিক গুণনীয়ক)
<svg viewBox="0 0 590 192" width="560" class="anim">
<text x="70" y="20" class="bn b" text-anchor="middle">(ক)</text>
<text x="98" y="48" class="num b" text-anchor="end">169</text>
<text x="32" y="48" class="num tB s1" text-anchor="end">13</text>
<path d="M40 32 V55 H104" pathLength="1" class="draw s1 thin"/>
<text x="98" y="74" class="num b tB s2" text-anchor="end">13</text>
<text x="220" y="20" class="bn b" text-anchor="middle">(খ)</text>
<text x="248" y="48" class="num b" text-anchor="end">529</text>
<text x="182" y="48" class="num tB s1" text-anchor="end">23</text>
<path d="M190 32 V55 H254" pathLength="1" class="draw s1 thin"/>
<text x="248" y="74" class="num b tB s2" text-anchor="end">23</text>
<text x="370" y="20" class="bn b" text-anchor="middle">(গ)</text>
<text x="398" y="48" class="num b" text-anchor="end">1521</text>
<text x="332" y="48" class="num tB s1" text-anchor="end">3</text>
<path d="M340 32 V55 H404" pathLength="1" class="draw s1 thin"/>
<text x="398" y="74" class="num s2" text-anchor="end">507</text>
<text x="332" y="74" class="num tB s2" text-anchor="end">3</text>
<path d="M340 58 V81 H404" pathLength="1" class="draw s2 thin"/>
<text x="398" y="100" class="num s3" text-anchor="end">169</text>
<text x="332" y="100" class="num tB s3" text-anchor="end">13</text>
<path d="M340 84 V107 H404" pathLength="1" class="draw s3 thin"/>
<text x="398" y="126" class="num b tB s4" text-anchor="end">13</text>
<text x="520" y="20" class="bn b" text-anchor="middle">(ঘ)</text>
<text x="548" y="48" class="num b" text-anchor="end">11025</text>
<text x="482" y="48" class="num tB s1" text-anchor="end">3</text>
<path d="M490 32 V55 H554" pathLength="1" class="draw s1 thin"/>
<text x="548" y="74" class="num s2" text-anchor="end">3675</text>
<text x="482" y="74" class="num tB s2" text-anchor="end">3</text>
<path d="M490 58 V81 H554" pathLength="1" class="draw s2 thin"/>
<text x="548" y="100" class="num s3" text-anchor="end">1225</text>
<text x="482" y="100" class="num tB s3" text-anchor="end">5</text>
<path d="M490 84 V107 H554" pathLength="1" class="draw s3 thin"/>
<text x="548" y="126" class="num s4" text-anchor="end">245</text>
<text x="482" y="126" class="num tB s4" text-anchor="end">5</text>
<path d="M490 110 V133 H554" pathLength="1" class="draw s4 thin"/>
<text x="548" y="152" class="num s5" text-anchor="end">49</text>
<text x="482" y="152" class="num tB s5" text-anchor="end">7</text>
<path d="M490 136 V159 H554" pathLength="1" class="draw s5 thin"/>
<text x="548" y="178" class="num b tB s6" text-anchor="end">7</text>
</svg>
:::

**(ক)** $169 = 13\times13$

একটিই জোড়া আছে। জোড়া থেকে একটি গুণনীয়ক নিয়ে পাই $13$।

$\therefore \sqrt{169}=13$

**(খ)** $529 = 23\times23$

জোড়া থেকে একটি গুণনীয়ক নিয়ে পাই $23$।

$\therefore \sqrt{529}=23$

**(গ)** $1521 = 3\times3\times13\times13=(3\times3)\times(13\times13)$

প্রতি জোড়া থেকে একটি করে গুণনীয়ক নিয়ে পাই $3\times13=39$।

$\therefore \sqrt{1521}=39$

**(ঘ)** $11025 = 3\times3\times5\times5\times7\times7=(3\times3)\times(5\times5)\times(7\times7)$

প্রতি জোড়া থেকে একটি করে গুণনীয়ক নিয়ে পাই $3\times5\times7=105$।

$\therefore \sqrt{11025}=105$

**যাচাই:** $13\times13=169$, $23\times23=529$, $39\times39=1521$, $105\times105=11025$।

**উত্তর:** (ক) $13$  (খ) $23$  (গ) $39$  (ঘ) $105$
:::

::: q ২
ভাগের সাহায্যে বর্গমূল নির্ণয় করো:

(ক) $225$  (খ) $961$  (গ) $3969$  (ঘ) $10404$
:::
::: sol
::: fig চিত্র: ভাগের সাহায্যে বর্গমূল (খাড়া দাগের ডানের সংখ্যাটি বর্গমূল)
<svg viewBox="0 0 660 178" width="560" class="anim">
<text x="88" y="20" class="bn b" text-anchor="middle">(ক)</text>
<text x="64" y="56" class="num" text-anchor="middle">2</text>
<text x="83" y="56" class="num" text-anchor="middle">2</text>
<text x="96" y="56" class="num" text-anchor="middle">5</text>
<line x1="58" y1="39" x2="70" y2="39" class="thin hl s1"/>
<line x1="77" y1="39" x2="102" y2="39" class="thin hl s1"/>
<line x1="109" y1="36" x2="109" y2="86" class="thin"/>
<text x="121" y="56" class="num b tB s2" text-anchor="middle">1</text>
<text x="64" y="82" class="num s2" text-anchor="middle">1</text>
<line x1="55" y1="90" x2="109" y2="90" class="thin s2"/>
<text x="132" y="56" class="num b tB s4" text-anchor="middle">5</text>
<text x="96" y="110" class="num s3" text-anchor="middle">5</text>
<text x="83" y="110" class="num s3" text-anchor="middle">2</text>
<text x="64" y="110" class="num s3" text-anchor="middle">1</text>
<line x1="55" y1="90" x2="55" y2="144" class="thin s3"/>
<text x="49" y="110" class="num tA s4" text-anchor="end">25</text>
<text x="96" y="136" class="num s4" text-anchor="middle">5</text>
<text x="83" y="136" class="num s4" text-anchor="middle">2</text>
<text x="64" y="136" class="num s4" text-anchor="middle">1</text>
<line x1="55" y1="144" x2="109" y2="144" class="thin s4"/>
<text x="96" y="164" class="num b tC s5" text-anchor="middle">0</text>
<text x="239" y="20" class="bn b" text-anchor="middle">(খ)</text>
<text x="215" y="56" class="num" text-anchor="middle">9</text>
<text x="234" y="56" class="num" text-anchor="middle">6</text>
<text x="247" y="56" class="num" text-anchor="middle">1</text>
<line x1="209" y1="39" x2="221" y2="39" class="thin hl s1"/>
<line x1="228" y1="39" x2="253" y2="39" class="thin hl s1"/>
<line x1="260" y1="36" x2="260" y2="86" class="thin"/>
<text x="272" y="56" class="num b tB s2" text-anchor="middle">3</text>
<text x="215" y="82" class="num s2" text-anchor="middle">9</text>
<line x1="206" y1="90" x2="260" y2="90" class="thin s2"/>
<text x="283" y="56" class="num b tB s4" text-anchor="middle">1</text>
<text x="247" y="110" class="num s3" text-anchor="middle">1</text>
<text x="234" y="110" class="num s3" text-anchor="middle">6</text>
<line x1="206" y1="90" x2="206" y2="144" class="thin s3"/>
<text x="200" y="110" class="num tA s4" text-anchor="end">61</text>
<text x="247" y="136" class="num s4" text-anchor="middle">1</text>
<text x="234" y="136" class="num s4" text-anchor="middle">6</text>
<line x1="206" y1="144" x2="260" y2="144" class="thin s4"/>
<text x="247" y="164" class="num b tC s5" text-anchor="middle">0</text>
<text x="390" y="20" class="bn b" text-anchor="middle">(গ)</text>
<text x="366" y="56" class="num" text-anchor="middle">3</text>
<text x="379" y="56" class="num" text-anchor="middle">9</text>
<text x="398" y="56" class="num" text-anchor="middle">6</text>
<text x="411" y="56" class="num" text-anchor="middle">9</text>
<line x1="360" y1="39" x2="385" y2="39" class="thin hl s1"/>
<line x1="392" y1="39" x2="417" y2="39" class="thin hl s1"/>
<line x1="424" y1="36" x2="424" y2="86" class="thin"/>
<text x="436" y="56" class="num b tB s2" text-anchor="middle">6</text>
<text x="379" y="82" class="num s2" text-anchor="middle">6</text>
<text x="366" y="82" class="num s2" text-anchor="middle">3</text>
<line x1="357" y1="90" x2="424" y2="90" class="thin s2"/>
<text x="447" y="56" class="num b tB s4" text-anchor="middle">3</text>
<text x="411" y="110" class="num s3" text-anchor="middle">9</text>
<text x="398" y="110" class="num s3" text-anchor="middle">6</text>
<text x="379" y="110" class="num s3" text-anchor="middle">3</text>
<line x1="357" y1="90" x2="357" y2="144" class="thin s3"/>
<text x="351" y="110" class="num tA s4" text-anchor="end">123</text>
<text x="411" y="136" class="num s4" text-anchor="middle">9</text>
<text x="398" y="136" class="num s4" text-anchor="middle">6</text>
<text x="379" y="136" class="num s4" text-anchor="middle">3</text>
<line x1="357" y1="144" x2="424" y2="144" class="thin s4"/>
<text x="411" y="164" class="num b tC s5" text-anchor="middle">0</text>
<text x="554" y="20" class="bn b" text-anchor="middle">(ঘ)</text>
<text x="530" y="56" class="num" text-anchor="middle">1</text>
<text x="549" y="56" class="num" text-anchor="middle">0</text>
<text x="562" y="56" class="num" text-anchor="middle">4</text>
<text x="581" y="56" class="num" text-anchor="middle">0</text>
<text x="594" y="56" class="num" text-anchor="middle">4</text>
<line x1="524" y1="39" x2="536" y2="39" class="thin hl s1"/>
<line x1="543" y1="39" x2="568" y2="39" class="thin hl s1"/>
<line x1="575" y1="39" x2="600" y2="39" class="thin hl s1"/>
<line x1="607" y1="36" x2="607" y2="86" class="thin"/>
<text x="619" y="56" class="num b tB s2" text-anchor="middle">1</text>
<text x="530" y="82" class="num s2" text-anchor="middle">1</text>
<line x1="521" y1="90" x2="607" y2="90" class="thin s2"/>
<text x="630" y="56" class="num b tB s3" text-anchor="middle">0</text>
<text x="641" y="56" class="num b tB s5" text-anchor="middle">2</text>
<text x="594" y="110" class="num s4" text-anchor="middle">4</text>
<text x="581" y="110" class="num s4" text-anchor="middle">0</text>
<text x="562" y="110" class="num s4" text-anchor="middle">4</text>
<line x1="521" y1="90" x2="521" y2="144" class="thin s4"/>
<text x="515" y="110" class="num tA s5" text-anchor="end">202</text>
<text x="594" y="136" class="num s5" text-anchor="middle">4</text>
<text x="581" y="136" class="num s5" text-anchor="middle">0</text>
<text x="562" y="136" class="num s5" text-anchor="middle">4</text>
<line x1="521" y1="144" x2="607" y2="144" class="thin s5"/>
<text x="594" y="164" class="num b tC s6" text-anchor="middle">0</text>
</svg>
:::

**(ক)** ডান দিক থেকে জোড়া করলে $225$ হয় $2$ ও $25$।

1. $2$ এর মধ্যে সবচেয়ে বড় বর্গসংখ্যা $1=1\times1$। তাই বর্গমূলে $1$ বসাই। $2-1=1$।
2. $1$ এর পাশে পরের জোড়া $25$ নামিয়ে পাই $125$।
3. বর্গমূল $1$ এর দ্বিগুণ $2$। এখন $2$ এর ডানে সবচেয়ে বড় এমন একটি অঙ্ক বসাতে হবে, যেন নতুন সংখ্যাটিকে ওই একই অঙ্ক দিয়ে গুণ করলে গুণফল $125$ বা তার কম হয়। $2$ এর ডানে $5$ বসালে হয় $25$, আর $25\times5=125$। তাই অঙ্কটি $5$। $125-125=0$, অর্থাৎ ভাগশেষ $0$।

$\therefore \sqrt{225}=15$

**(খ)** $961$ এর জোড়া: $9$ ও $61$।

1. $9=3\times3$, তাই বর্গমূলে $3$ বসাই। $9-9=0$।
2. পরের জোড়া $61$ নামাই।
3. $3$ এর দ্বিগুণ $6$। $61\times1=61$, তাই পরের অঙ্ক $1$। ভাগশেষ $0$।

$\therefore \sqrt{961}=31$

**(গ)** $3969$ এর জোড়া: $39$ ও $69$।

1. $39$ এর মধ্যে সবচেয়ে বড় বর্গসংখ্যা $36=6\times6$। বর্গমূলে $6$ বসাই। $39-36=3$।
2. পরের জোড়া $69$ নামিয়ে পাই $369$।
3. $6$ এর দ্বিগুণ $12$। $123\times3=369$, তাই পরের অঙ্ক $3$। ভাগশেষ $0$।

$\therefore \sqrt{3969}=63$

**(ঘ)** $10404$ এর জোড়া: $1$, $04$ ও $04$।

1. $1=1\times1$, তাই বর্গমূলে $1$ বসাই। $1-1=0$।
2. পরের জোড়া $04$ নামাই, অর্থাৎ $4$। বর্গমূল $1$ এর দ্বিগুণ $2$। $2$ এর ডানে $1$ বসালেও $21\times1=21$, যা $4$ এর চেয়ে বড়। তাই বর্গমূলে $0$ বসাই; বর্গমূল হলো $10$।
3. এবার শেষ জোড়া $04$ নামিয়ে পাই $404$।
4. $10$ এর দ্বিগুণ $20$। $202\times2=404$, তাই পরের অঙ্ক $2$। ভাগশেষ $0$।

$\therefore \sqrt{10404}=102$

::: warn (ঘ)-এর শূন্যটি ভুলো না
মাঝের $0$ না বসালে উত্তর ভুল করে $12$ হয়ে যায়। জোড়া তিনটি, তাই বর্গমূলেও তিনটি অঙ্ক থাকবে। আর $12\times12=144$, $10404$ নয়।
:::

**উত্তর:** (ক) $15$  (খ) $31$  (গ) $63$  (ঘ) $102$
:::

