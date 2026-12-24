### আয়তলেখ ছাড়াই গণসংখ্যা বহুভুজ

বহুভুজ আঁকতে আসলে দরকার শুধু $(\text{মধ্যবিন্দু},\text{গণসংখ্যা})$ বিন্দুগুলো; আয়তলেখ কেবল সেগুলো খুঁজে পেতে সাহায্য করে। তাই মধ্যবিন্দু হিসাব করে নিলে আয়ত আঁকার দরকার পড়ে না। শ্রেণি বিচ্ছিন্ন হলেও ক্ষতি নেই, কারণ অবিচ্ছিন্ন করলেও মধ্যবিন্দু একই থাকে:

$$\frac{31+40}{2}=35.5\qquad\text{এবং}\qquad\frac{30.5+40.5}{2}=35.5$$

::: example উদাহরণ ৫
দশম শ্রেণির $50$ জন শিক্ষার্থীর বিজ্ঞানে প্রাপ্ত নম্বরের গণসংখ্যা নিবেশন দেওয়া হলো। আয়তলেখ ব্যবহার না করে গণসংখ্যা বহুভুজ আঁকো।

| শ্রেণি ব্যবধান | $31-40$ | $41-50$ | $51-60$ | $61-70$ | $71-80$ | $81-90$ | $91-100$ |
|---|---|---|---|---|---|---|---|
| গণসংখ্যা | $6$ | $8$ | $10$ | $12$ | $5$ | $7$ | $2$ |

::: sol
**ধাপ ১:** প্রথম শ্রেণির মধ্যবিন্দু $\dfrac{31+40}{2}=35.5$। পরপর শ্রেণির মধ্যবিন্দু $10$ করে বাড়ে।

| শ্রেণি ব্যবধান | $31-40$ | $41-50$ | $51-60$ | $61-70$ | $71-80$ | $81-90$ | $91-100$ |
|---|---|---|---|---|---|---|---|
| মধ্যবিন্দু | $35.5$ | $45.5$ | $55.5$ | $65.5$ | $75.5$ | $85.5$ | $95.5$ |
| গণসংখ্যা | $6$ | $8$ | $10$ | $12$ | $5$ | $7$ | $2$ |

**ধাপ ২:** স্কেল — $x$-অক্ষে প্রতি ঘর $=10$ একক, $y$-অক্ষে প্রতি ঘর $=2$ একক গণসংখ্যা।

**ধাপ ৩:** $(35.5,6)$, $(45.5,8)$, $(55.5,10)$, $(65.5,12)$, $(75.5,5)$, $(85.5,7)$, $(95.5,2)$ বিন্দুগুলো বসাই।

**ধাপ ৪:** দুই প্রান্তের শূন্য শ্রেণি $21-30$ ও $101-110$; এদের মধ্যবিন্দু $25.5$ ও $105.5$। তাই $(25.5,0)$ ও $(105.5,0)$ সহ সব বিন্দু পরপর যোগ করি।

::: fig চিত্র: উদাহরণ ৫-এর গণসংখ্যা বহুভুজ (আয়তলেখ ছাড়া)
<svg viewBox="0 0 546 294" width="540" class="anim">
<path d="M62 26V250M102 26V250M142 26V250M182 26V250M222 26V250M262 26V250M302 26V250M342 26V250M382 26V250M422 26V250M462 26V250M502 26V250M62 250H502M62 218H502M62 186H502M62 154H502M62 122H502M62 90H502M62 58H502M62 26H502" class="grid"/>
<polygon points="164,250 204,154 244,122 284,90 324,58 364,170 404,138 444,218 484,250" class="fillA nostroke s11"/>
<line x1="164" y1="250" x2="204" y2="154" pathLength="1" class="draw s3 hl thick"/>
<line x1="204" y1="154" x2="244" y2="122" pathLength="1" class="draw s4 hl thick"/>
<line x1="244" y1="122" x2="284" y2="90" pathLength="1" class="draw s5 hl thick"/>
<line x1="284" y1="90" x2="324" y2="58" pathLength="1" class="draw s6 hl thick"/>
<line x1="324" y1="58" x2="364" y2="170" pathLength="1" class="draw s7 hl thick"/>
<line x1="364" y1="170" x2="404" y2="138" pathLength="1" class="draw s8 hl thick"/>
<line x1="404" y1="138" x2="444" y2="218" pathLength="1" class="draw s9 hl thick"/>
<line x1="444" y1="218" x2="484" y2="250" pathLength="1" class="draw s10 hl thick"/>
<circle cx="164" cy="250" r="3.2" class="dot s2"/>
<text x="149" y="242" class="num small b tB s2" text-anchor="middle">25.5</text>
<circle cx="204" cy="154" r="3.2" class="dot s1"/>
<text x="196" y="148" class="num small b tB s1" text-anchor="middle">6</text>
<circle cx="244" cy="122" r="3.2" class="dot s1"/>
<text x="238" y="114" class="num small b tB s1" text-anchor="middle">8</text>
<circle cx="284" cy="90" r="3.2" class="dot s1"/>
<text x="278" y="82" class="num small b tB s1" text-anchor="middle">10</text>
<circle cx="324" cy="58" r="3.2" class="dot s1"/>
<text x="324" y="49" class="num small b tB s1" text-anchor="middle">12</text>
<circle cx="364" cy="170" r="3.2" class="dot s1"/>
<text x="364" y="188" class="num small b tB s1" text-anchor="middle">5</text>
<circle cx="404" cy="138" r="3.2" class="dot s1"/>
<text x="410" y="130" class="num small b tB s1" text-anchor="middle">7</text>
<circle cx="444" cy="218" r="3.2" class="dot s1"/>
<text x="453" y="212" class="num small b tB s1" text-anchor="middle">2</text>
<circle cx="484" cy="250" r="3.2" class="dot s2"/>
<text x="490" y="238" class="num small b tB s2" text-anchor="middle">105.5</text>
<line x1="62" y1="250" x2="522" y2="250" class="axis arrow"/>
<line x1="62" y1="250" x2="62" y2="12" class="axis arrow"/>
<text x="534" y="255" class="lbl" text-anchor="middle">X</text>
<text x="48" y="18" class="lbl" text-anchor="middle">Y</text>
<text x="102" y="267" class="num small" text-anchor="middle">10</text>
<text x="142" y="267" class="num small" text-anchor="middle">20</text>
<text x="182" y="267" class="num small" text-anchor="middle">30</text>
<text x="222" y="267" class="num small" text-anchor="middle">40</text>
<text x="262" y="267" class="num small" text-anchor="middle">50</text>
<text x="302" y="267" class="num small" text-anchor="middle">60</text>
<text x="342" y="267" class="num small" text-anchor="middle">70</text>
<text x="382" y="267" class="num small" text-anchor="middle">80</text>
<text x="422" y="267" class="num small" text-anchor="middle">90</text>
<text x="462" y="267" class="num small" text-anchor="middle">100</text>
<text x="502" y="267" class="num small" text-anchor="middle">110</text>
<text x="56" y="222" class="num small" text-anchor="end">2</text>
<text x="56" y="190" class="num small" text-anchor="end">4</text>
<text x="56" y="158" class="num small" text-anchor="end">6</text>
<text x="56" y="126" class="num small" text-anchor="end">8</text>
<text x="56" y="94" class="num small" text-anchor="end">10</text>
<text x="56" y="62" class="num small" text-anchor="end">12</text>
<text x="56" y="30" class="num small" text-anchor="end">14</text>
<text x="56" y="264" class="num small" text-anchor="end">0</text>
<text x="282" y="287" class="bn" text-anchor="middle">প্রাপ্ত নম্বর</text>
<text x="100" y="138" class="bn" text-anchor="middle" transform="translate(20 138) rotate(-90) translate(-100 -138)">গণসংখ্যা</text>
</svg>
:::

(পাঠ্যবইয়ে $x$-অক্ষে প্রতি ঘরে এক একক লেখা আছে, কিন্তু ছবিটি আঁকা প্রতি ঘরে $10$ একক ধরে; এখানে $10$ একক নেওয়া হয়েছে। ছবিতে প্রান্ত দুটিও প্রায় $30$ ও $100$-তে নামানো; শূন্য শ্রেণির মধ্যবিন্দু অনুযায়ী তা $25.5$ ও $105.5$।)
:::
:::

::: tip মধ্যবিন্দু দ্রুত বের করা
শুধু প্রথম মধ্যবিন্দুটি হিসাব করো, তারপর শ্রেণি ব্যবধান যোগ করতে থাকো। প্রথম মধ্যবিন্দু থেকে একবার *বিয়োগ* আর শেষটির সাথে একবার *যোগ* করলেই $x$-অক্ষের দুই প্রান্তবিন্দু পেয়ে যাবে।
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ৩৩২)
$100$ জন কলেজ ছাত্রের উচ্চতার গণসংখ্যা নিবেশন থেকে গণসংখ্যা বহুভুজ আঁকো।

| উচ্চতা (সেমি) | $141-150$ | $151-160$ | $161-170$ | $171-180$ | $181-190$ |
|---|---|---|---|---|---|
| গণসংখ্যা | $5$ | $16$ | $56$ | $11$ | $12$ |

::: sol
প্রথম শ্রেণির মধ্যবিন্দু $\dfrac{141+150}{2}=145.5$ এবং শ্রেণি ব্যবধান $10$।

| উচ্চতা (সেমি) | মধ্যবিন্দু | গণসংখ্যা | বিন্দু |
|---|---|---|---|
| $141-150$ | $145.5$ | $5$ | $(145.5,\ 5)$ |
| $151-160$ | $155.5$ | $16$ | $(155.5,\ 16)$ |
| $161-170$ | $165.5$ | $56$ | $(165.5,\ 56)$ |
| $171-180$ | $175.5$ | $11$ | $(175.5,\ 11)$ |
| $181-190$ | $185.5$ | $12$ | $(185.5,\ 12)$ |

- **স্কেল:** $x$-অক্ষে প্রতি ঘর $=10$ সেমি, $y$-অক্ষে প্রতি ঘর $=5$ একক গণসংখ্যা। $x$-অক্ষে মূলবিন্দু থেকে $135.5$ পর্যন্ত অংশ ছেদ চিহ্ন দিয়ে বাদ দেওয়া হয়েছে।
- **প্রান্তবিন্দু:** $145.5-10=135.5$ এবং $185.5+10=195.5$, অর্থাৎ $(135.5,0)$ ও $(195.5,0)$।
- বিন্দুগুলো পরপর রেখাংশ দিয়ে যোগ করি।

::: fig চিত্র: কলেজ ছাত্রদের উচ্চতার গণসংখ্যা বহুভুজ
<svg viewBox="0 0 526 346" width="526" class="anim">
<path d="M98 26V302M162 26V302M226 26V302M290 26V302M354 26V302M418 26V302M482 26V302M62 302H482M62 279H482M62 256H482M62 233H482M62 210H482M62 187H482M62 164H482M62 141H482M62 118H482M62 95H482M62 72H482M62 49H482M62 26H482" class="grid"/>
<polygon points="98,302 162,279 226,228.4 290,44.4 354,251.4 418,246.8 482,302" class="fillA nostroke s9"/>
<line x1="98" y1="302" x2="162" y2="279" pathLength="1" class="draw s3 hl thick"/>
<line x1="162" y1="279" x2="226" y2="228.4" pathLength="1" class="draw s4 hl thick"/>
<line x1="226" y1="228.4" x2="290" y2="44.4" pathLength="1" class="draw s5 hl thick"/>
<line x1="290" y1="44.4" x2="354" y2="251.4" pathLength="1" class="draw s6 hl thick"/>
<line x1="354" y1="251.4" x2="418" y2="246.8" pathLength="1" class="draw s7 hl thick"/>
<line x1="418" y1="246.8" x2="482" y2="302" pathLength="1" class="draw s8 hl thick"/>
<circle cx="98" cy="302" r="3.2" class="dot s2"/>
<circle cx="162" cy="279" r="3.2" class="dot s1"/>
<text x="158" y="270" class="num small b tB s1" text-anchor="middle">5</text>
<circle cx="226" cy="228.4" r="3.2" class="dot s1"/>
<text x="216" y="222.4" class="num small b tB s1" text-anchor="middle">16</text>
<circle cx="290" cy="44.4" r="3.2" class="dot s1"/>
<text x="290" y="35.4" class="num small b tB s1" text-anchor="middle">56</text>
<circle cx="354" cy="251.4" r="3.2" class="dot s1"/>
<text x="358" y="269.4" class="num small b tB s1" text-anchor="middle">11</text>
<circle cx="418" cy="246.8" r="3.2" class="dot s1"/>
<text x="425" y="238.8" class="num small b tB s1" text-anchor="middle">12</text>
<circle cx="482" cy="302" r="3.2" class="dot s2"/>
<line x1="62" y1="302" x2="76" y2="302" class="axis"/>
<path d="M72 309l8 -14M80 309l8 -14" class="axis"/>
<line x1="84" y1="302" x2="502" y2="302" class="axis arrow"/>
<line x1="62" y1="302" x2="62" y2="12" class="axis arrow"/>
<text x="514" y="307" class="lbl" text-anchor="middle">X</text>
<text x="48" y="18" class="lbl" text-anchor="middle">Y</text>
<text x="98" y="319" class="num small" text-anchor="middle">135.5</text>
<text x="162" y="319" class="num small" text-anchor="middle">145.5</text>
<text x="226" y="319" class="num small" text-anchor="middle">155.5</text>
<text x="290" y="319" class="num small" text-anchor="middle">165.5</text>
<text x="354" y="319" class="num small" text-anchor="middle">175.5</text>
<text x="418" y="319" class="num small" text-anchor="middle">185.5</text>
<text x="482" y="319" class="num small" text-anchor="middle">195.5</text>
<text x="56" y="283" class="num small" text-anchor="end">5</text>
<text x="56" y="260" class="num small" text-anchor="end">10</text>
<text x="56" y="237" class="num small" text-anchor="end">15</text>
<text x="56" y="214" class="num small" text-anchor="end">20</text>
<text x="56" y="191" class="num small" text-anchor="end">25</text>
<text x="56" y="168" class="num small" text-anchor="end">30</text>
<text x="56" y="145" class="num small" text-anchor="end">35</text>
<text x="56" y="122" class="num small" text-anchor="end">40</text>
<text x="56" y="99" class="num small" text-anchor="end">45</text>
<text x="56" y="76" class="num small" text-anchor="end">50</text>
<text x="56" y="53" class="num small" text-anchor="end">55</text>
<text x="56" y="30" class="num small" text-anchor="end">60</text>
<text x="56" y="316" class="num small" text-anchor="end">0</text>
<text x="290" y="339" class="bn" text-anchor="middle">উচ্চতা (সেমি), শ্রেণি মধ্যবিন্দু</text>
<text x="100" y="164" class="bn" text-anchor="middle" transform="translate(20 164) rotate(-90) translate(-100 -164)">গণসংখ্যা</text>
</svg>
:::

চূড়াটি খুব উঁচু ও সরু: অর্ধেকের বেশি ছাত্রের ($56$ জন) উচ্চতা $161-170$ সেমি শ্রেণিতে।
:::
:::
