## ৭.৪ চতুর্ভুজ অঙ্কন ও সামান্তরিক সংক্রান্ত সম্পাদ্য ৪ ও ৫

ত্রিভুজের তিনটি বাহু জানলেই ত্রিভুজটি নির্দিষ্ট হয়ে যায়। চতুর্ভুজের চারটি বাহু জানলে কি তা-ই হয়? আগে সেটাই পরখ করে দেখি।

### চতুর্ভুজ আঁকতে কয়টি উপাত্ত লাগে

::: concept চার কাঠির ফ্রেম হেলে যায়
চারটি কাঠির মাথা পিন দিয়ে জুড়ে একটি চতুর্ভুজ ফ্রেম বানাও। এক কোনায় চাপ দিলে ফ্রেমটি হেলে যায়: কাঠির দৈর্ঘ্য একই থাকে, কিন্তু কোণ আর আকার বদলে যায়। তিন কাঠির ত্রিভুজ ফ্রেম এভাবে হেলে না।

তাই **শুধু চারটি বাহু দিয়ে নির্দিষ্ট চতুর্ভুজ আঁকা যায় না**। একটি কোণ বা একটি কর্ণ আটকে দিলে ফ্রেম আর নড়ে না; অর্থাৎ আরও একটি উপাত্ত চাই।

::: fig চিত্র: চার বাহু একই, আকার আলাদা (মাপ সেমি-তে; ওয়েব সংস্করণে ডানের ফ্রেমটি নড়ে)
<svg viewBox="-14 -111 539 167" width="540">
<polygon points="41.5,-78.1 0.0,0.0 115.6,0.0 121.3,-95.0" class="fillA"/>
<circle cx="41.5" cy="-78.1" r="2.5" class="dot"/>
<circle cx="0.0" cy="0.0" r="2.5" class="dot"/>
<circle cx="115.6" cy="0.0" r="2.5" class="dot"/>
<circle cx="121.3" cy="-95.0" r="2.5" class="dot"/>
<text x="57.8" y="17.0" class="num small" text-anchor="middle">3.4</text>
<text x="7.5" y="-41.1" class="num small" text-anchor="middle">2.6</text>
<text x="134.4" y="-41.6" class="num small" text-anchor="middle">2.8</text>
<text x="79.1" y="-92.3" class="num small" text-anchor="middle">2.4</text>
<path d="M 16.0 0.0 A 16.0 16.0 0 0 0 7.5 -14.1" class="arc"/>
<text x="24.0" y="-9.4" class="num small" text-anchor="middle">62°</text>
<text x="55.0" y="47.0" class="bn small" text-anchor="middle">প্রথম আকার</text>
<polygon points="179.7,-87.5 192.0,0.0 307.6,0.0 261.2,-83.1" class="fillB"/>
<circle cx="179.7" cy="-87.5" r="2.5" class="dot"/>
<circle cx="192.0" cy="0.0" r="2.5" class="dot"/>
<circle cx="307.6" cy="0.0" r="2.5" class="dot"/>
<circle cx="261.2" cy="-83.1" r="2.5" class="dot"/>
<text x="249.8" y="17.0" class="num small" text-anchor="middle">3.4</text>
<text x="171.0" y="-36.7" class="num small" text-anchor="middle">2.6</text>
<text x="298.4" y="-44.4" class="num small" text-anchor="middle">2.8</text>
<text x="221.0" y="-91.3" class="num small" text-anchor="middle">2.4</text>
<path d="M 208.0 0.0 A 16.0 16.0 0 0 0 189.8 -15.8" class="arc"/>
<text x="210.4" y="-16.1" class="num small" text-anchor="middle">98°</text>
<text x="247.0" y="47.0" class="bn small" text-anchor="middle">দ্বিতীয় আকার</text>
<polygon points="391.4,-87.1 376.0,0.0 491.6,0.0 472.7,-93.3" class="fillC"><animate attributeName="points" dur="6s" repeatCount="indefinite" values="391.4,-87.1 376.0,0.0 491.6,0.0 472.7,-93.3;372.9,-88.3 376.0,0.0 491.6,0.0 454.5,-87.7;354.6,-85.8 376.0,0.0 491.6,0.0 435.8,-77.1;372.9,-88.3 376.0,0.0 491.6,0.0 454.5,-87.7;391.4,-87.1 376.0,0.0 491.6,0.0 472.7,-93.3;409.1,-82.0 376.0,0.0 491.6,0.0 489.6,-95.2;422.8,-75.0 376.0,0.0 491.6,0.0 502.0,-94.6;409.1,-82.0 376.0,0.0 491.6,0.0 489.6,-95.2;391.4,-87.1 376.0,0.0 491.6,0.0 472.7,-93.3"/></polygon>
<circle cx="391.4" cy="-87.1" r="3.5" class="dot"><animate attributeName="cx" dur="6s" repeatCount="indefinite" values="391.4;372.9;354.6;372.9;391.4;409.1;422.8;409.1;391.4"/><animate attributeName="cy" dur="6s" repeatCount="indefinite" values="-87.1;-88.3;-85.8;-88.3;-87.1;-82.0;-75.0;-82.0;-87.1"/></circle>
<circle cx="376.0" cy="0.0" r="3.5" class="dot"></circle>
<circle cx="491.6" cy="0.0" r="3.5" class="dot"></circle>
<circle cx="472.7" cy="-93.3" r="3.5" class="dot"><animate attributeName="cx" dur="6s" repeatCount="indefinite" values="472.7;454.5;435.8;454.5;472.7;489.6;502.0;489.6;472.7"/><animate attributeName="cy" dur="6s" repeatCount="indefinite" values="-93.3;-87.7;-77.1;-87.7;-93.3;-95.2;-94.6;-95.2;-93.3"/></circle>
<text x="431.0" y="47.0" class="bn small" text-anchor="middle">চাপ দিলেই হেলে যায়</text>
</svg>
:::
:::

::: concept মোট পাঁচটি কেন?
কর্ণ টানলে চতুর্ভুজ দুটি ত্রিভুজে ভাগ হয়। প্রথম ত্রিভুজটি আঁকতে লাগে $3$টি উপাত্ত। দ্বিতীয় ত্রিভুজের একটি বাহু (কর্ণটি) তখন আঁকাই আছে, তাই তার জন্য লাগে আর মাত্র $2$টি। মোট $3+2=5$টি।

::: fig চিত্র: প্রথম ত্রিভুজে ৩টি, দ্বিতীয় ত্রিভুজে আরও ২টি উপাত্ত
<svg viewBox="-26 -114 236 232" width="205" class="anim">
<polygon points="69.7,-87.6 0.0,0.0 184.0,0.0" class="fillA s1"/>
<polygon points="0.0,0.0 103.1,88.7 184.0,0.0" class="fillB s3"/>
<line x1="0.0" y1="0.0" x2="184.0" y2="0.0" pathLength="1" class="draw thick hl s2"/>
<text x="69.7" y="-95.6" class="lbl s1" text-anchor="middle">A</text>
<circle cx="69.7" cy="-87.6" r="2.5" class="dot s1"/>
<text x="-13.0" y="5.0" class="lbl s1" text-anchor="middle">B</text>
<circle cx="0.0" cy="0.0" r="2.5" class="dot s1"/>
<text x="197.0" y="5.0" class="lbl s1" text-anchor="middle">D</text>
<circle cx="184.0" cy="0.0" r="2.5" class="dot s1"/>
<text x="103.1" y="108.7" class="lbl s3" text-anchor="middle">C</text>
<circle cx="103.1" cy="88.7" r="2.5" class="dot s3"/>
<text x="88.0" y="-21.0" class="bn b tA s1" text-anchor="middle">৩টি উপাত্ত</text>
<text x="92.0" y="39.0" class="bn b tB s3" text-anchor="middle">আরও ২টি</text>
<text x="102.0" y="-3.0" class="bn small s2" text-anchor="middle">কর্ণ</text>
</svg>
:::
:::

::: formula নির্দিষ্ট চতুর্ভুজ আঁকার শর্ত
একটি নির্দিষ্ট চতুর্ভুজ আঁকতে **পাঁচটি অনির্ভরশীল উপাত্ত** দরকার। নিচের যেকোনো একটি দল জানা থাকলেই চলে:

১. চারটি বাহু ও একটি কোণ

২. চারটি বাহু ও একটি কর্ণ

৩. তিনটি বাহু ও দুইটি কর্ণ

৪. তিনটি বাহু ও এদের অন্তর্ভুক্ত দুইটি কোণ

৫. দুইটি বাহু ও তিনটি কোণ
:::

::: warn "অনির্ভরশীল" কথাটি বাদ দিও না
যে উপাত্ত অন্যগুলো থেকে হিসাব করেই পাওয়া যায়, সেটি নতুন তথ্য নয়। যেমন চতুর্ভুজের তিনটি কোণ $80^\circ, 90^\circ, 100^\circ$ হলে চতুর্থটি $360^\circ-270^\circ=90^\circ$ হতে বাধ্য। তাই চার কোণ আর এক বাহু দিলে গুনতিতে পাঁচটি হলেও অনির্ভরশীল উপাত্ত আসলে চারটি; নির্দিষ্ট চতুর্ভুজ পাওয়া যাবে না।
:::

### কোন পথে আঁকবে: সরাসরি, না ত্রিভুজ দিয়ে

::: tree উপাত্ত দেখে কৌশল বাছাই
- **পাঁচটি উপাত্ত**
  - **কর্ণ দেওয়া আছে** — আগে ত্রিভুজ, তারপর চতুর্ভুজ
    - **একটি কর্ণ** — কর্ণের দুই পাশে দুটি ত্রিভুজ
    - **দুইটি কর্ণ** — এক কর্ণে প্রথম ত্রিভুজ, অন্য কর্ণ দিয়ে চতুর্থ শীর্ষ
  - **কোণ দেওয়া আছে** — একটি বাহু নিয়ে সরাসরি শুরু
    - **একটি কোণ** — কোণ এঁকে তিন শীর্ষ, শেষ শীর্ষ বৃত্তচাপে
    - **দুই বা তিন কোণ** — বাহুর প্রান্তে কোণ এঁকে রশ্মি
:::

পাঁচটি অঙ্কনেই মূল কাজ এক: **শীর্ষ চারটির অবস্থান একে একে বের করা**। প্রথম দুটি শীর্ষ আসে একটি রেখাংশ থেকে; বাকি দুটি আসে দুই বৃত্তচাপ, দুই রশ্মি, অথবা রশ্মি ও চাপের ছেদ থেকে।

### মৌলিক অঙ্কন ১: চারটি বাহু ও একটি কোণ

**দেওয়া আছে:** চার বাহু $a, b, c, d$ এবং $a$ ও $b$ বাহুর অন্তর্ভুক্ত $\angle x$।

::: fig চিত্র: $BC=a,\ BA=b,\ AD=c,\ CD=d,\ \angle ABC=\angle x$
<svg viewBox="-3 -134 384 164" width="384" class="anim">
<text x="10.0" y="-115.0" class="lbl tA" text-anchor="middle">a</text>
<line x1="20.0" y1="-120.0" x2="156.0" y2="-120.0" class="thick"/>
<line x1="20.0" y1="-124.0" x2="20.0" y2="-116.0" class="thin"/>
<line x1="156.0" y1="-124.0" x2="156.0" y2="-116.0" class="thin"/>
<text x="10.0" y="-93.0" class="lbl tA" text-anchor="middle">b</text>
<line x1="20.0" y1="-98.0" x2="108.4" y2="-98.0" class="thick"/>
<line x1="20.0" y1="-102.0" x2="20.0" y2="-94.0" class="thin"/>
<line x1="108.4" y1="-102.0" x2="108.4" y2="-94.0" class="thin"/>
<text x="10.0" y="-71.0" class="lbl tA" text-anchor="middle">c</text>
<line x1="20.0" y1="-76.0" x2="139.0" y2="-76.0" class="thick"/>
<line x1="20.0" y1="-80.0" x2="20.0" y2="-72.0" class="thin"/>
<line x1="139.0" y1="-80.0" x2="139.0" y2="-72.0" class="thin"/>
<text x="10.0" y="-49.0" class="lbl tA" text-anchor="middle">d</text>
<line x1="20.0" y1="-54.0" x2="132.2" y2="-54.0" class="thick"/>
<line x1="20.0" y1="-58.0" x2="20.0" y2="-50.0" class="thin"/>
<line x1="132.2" y1="-58.0" x2="132.2" y2="-50.0" class="thin"/>
<line x1="20.0" y1="2.0" x2="60.0" y2="2.0"/>
<line x1="20.0" y1="2.0" x2="35.0" y2="-35.1"/>
<path d="M 38.0 2.0 A 18 18 0 0 0 26.7 -14.7" class="arc"/>
<text x="42.4" y="-9.1" class="lbl small" text-anchor="middle">x</text>
<line x1="190.0" y1="0.0" x2="370.2" y2="0.0" class="arrow s1"/>
<text x="368.2" y="20.0" class="lbl s1" text-anchor="middle">E</text>
<text x="178.0" y="11.0" class="lbl s1" text-anchor="middle">B</text>
<path d="M 325.4 13.0 A 136.0 136.0 0 0 0 325.4 -13.0" pathLength="1" class="draw arc s2"/>
<text x="337.0" y="19.0" class="lbl s2" text-anchor="middle">C</text>
<text x="258.0" y="18.0" class="lbl tA s2" text-anchor="middle">a</text>
<path d="M 212.0 0.0 A 22.0 22.0 0 0 0 198.2 -20.4" pathLength="1" class="draw arc s3"/>
<path d="M 204.5 -23.4 A 24.6 24.6 0 0 0 193.1 -15.7" pathLength="1" class="draw arc s3"/>
<text x="201.3" y="-2.6" class="lbl small s3" text-anchor="middle">x</text>
<line x1="190.0" y1="0.0" x2="235.9" y2="-113.5" class="aux arrow s4"/>
<text x="221.9" y="-108.5" class="lbl s4" text-anchor="middle">F</text>
<path d="M 234.8 -76.2 A 88.4 88.4 0 0 0 210.7 -85.9" pathLength="1" class="draw arc s5"/>
<text x="201.1" y="-78.0" class="lbl s5" text-anchor="middle">A</text>
<text x="194.5" y="-40.9" class="lbl tA s5" text-anchor="middle">b</text>
<path d="M 340.9 -98.8 A 119.0 119.0 0 0 0 334.5 -123.9" pathLength="1" class="draw arc s6"/>
<path d="M 351.2 -109.3 A 112.2 112.2 0 0 0 325.4 -112.2" pathLength="1" class="draw arc s7"/>
<text x="355.4" y="-115.5" class="lbl s7" text-anchor="middle">D</text>
<line x1="223.1" y1="-82.0" x2="338.4" y2="-111.5" pathLength="1" class="draw thick s8"/>
<line x1="326.0" y1="0.0" x2="338.4" y2="-111.5" pathLength="1" class="draw thick s8"/>
<line x1="223.1" y1="-82.0" x2="190.0" y2="0.0" pathLength="1" class="draw thick s8"/>
<line x1="190.0" y1="0.0" x2="326.0" y2="0.0" pathLength="1" class="draw thick s8"/>
<text x="277.5" y="-104.3" class="lbl tA s8" text-anchor="middle">c</text>
<text x="345.1" y="-49.3" class="lbl tA s8" text-anchor="middle">d</text>
</svg>
:::

::: steps অঙ্কনের ধাপ
1. **ভূমি:** যেকোনো রশ্মি $BE$ থেকে $BC=a$ কেটে নাও।
2. **কোণ:** $B$ বিন্দুতে $\angle CBF=\angle x$ আঁকো।
3. **তৃতীয় শীর্ষ:** $BF$ থেকে $BA=b$ কেটে নাও।
4. **চতুর্থ শীর্ষ:** $A$ কেন্দ্র করে $c$ এবং $C$ কেন্দ্র করে $d$ ব্যাসার্ধ নিয়ে $\angle ABC$ এর ভেতরে দুটি বৃত্তচাপ আঁকো; এরা $D$ বিন্দুতে ছেদ করে।
5. **যোগ:** $A,D$ ও $C,D$ যোগ করো। $ABCD$ উদ্দিষ্ট চতুর্ভুজ।
:::

::: tip $D$ কোন পাশে?
চাপ দুটি সাধারণত $AC$ রেখার দুই পাশে দুই বিন্দুতে ছেদ করে। $AC$ এর যে পাশে $B$, তার **বিপরীত পাশের** বিন্দুটিকে $D$ নাও; তাহলে $AC$ সত্যিই কর্ণ হবে। চাপ দুটি ছেদ করার শর্ত: $A, C$ এর দূরত্ব $c+d$ এর চেয়ে ছোট এবং $c$ ও $d$ এর পার্থক্যের চেয়ে বড় হতে হবে।
:::

::: example অতিরিক্ত উদাহরণ: চার বাহু ও এক কোণ
$ABCD$ চতুর্ভুজ আঁকো, যেখানে $AB=3$ সেমি, $BC=4$ সেমি, $CD=5$ সেমি, $DA=5$ সেমি এবং $\angle B$ সমকোণ। মেপে মেলানোর জন্য $AC$ এর দৈর্ঘ্যও হিসাব করো।

::: sol
::: fig চিত্র: মাপগুলো সেমি-তে
<svg viewBox="-26 -218 239 248" width="290" class="anim">
<line x1="0.0" y1="0.0" x2="160.0" y2="0.0" pathLength="1" class="draw thick s1"/>
<text x="-12.0" y="13.0" class="lbl s1" text-anchor="middle">B</text>
<text x="164.0" y="21.0" class="lbl s1" text-anchor="middle">C</text>
<text x="80.0" y="18.0" class="num s1" text-anchor="middle">4</text>
<line x1="0.0" y1="0.0" x2="0.0" y2="-120.0" pathLength="1" class="draw thick s2"/>
<path d="M 10.0 0.0 l 0.0 -10.0 l -10.0 0.0" class="thin s2"/>
<text x="-13.0" y="-119.0" class="lbl s2" text-anchor="middle">A</text>
<text x="-12.0" y="-55.0" class="num s2" text-anchor="middle">3</text>
<path d="M 188.6 -186.5 A 200.0 200.0 0 0 0 178.4 -210.3" pathLength="1" class="draw arc s3"/>
<path d="M 196.8 -196.6 A 200.0 200.0 0 0 0 171.0 -199.7" pathLength="1" class="draw arc s4"/>
<text x="199.9" y="-199.6" class="lbl s4" text-anchor="middle">D</text>
<line x1="0.0" y1="-120.0" x2="183.9" y2="-198.6" pathLength="1" class="draw thick s5"/>
<line x1="160.0" y1="0.0" x2="183.9" y2="-198.6" pathLength="1" class="draw thick s5"/>
<text x="87.2" y="-165.3" class="num s5" text-anchor="middle">5</text>
<text x="184.9" y="-92.7" class="num s5" text-anchor="middle">5</text>
<line x1="0.0" y1="-120.0" x2="160.0" y2="0.0" class="dash aux s6"/>
<text x="86.6" y="-63.8" class="num tA s6" text-anchor="middle">5</text>
</svg>
:::

১. $BC=4$ সেমি আঁকি।

২. $B$ বিন্দুতে $BC$ এর উপর লম্ব টেনে তা থেকে $BA=3$ সেমি কেটে নিই।

৩. $A$ ও $C$ কে কেন্দ্র করে $5$ সেমি সমান ব্যাসার্ধ নিয়ে $AC$ এর যে পাশে $B$, তার বিপরীত পাশে দুটি বৃত্তচাপ আঁকি। এরা $D$ বিন্দুতে ছেদ করে।

৪. $A,D$ ও $C,D$ যোগ করি। $ABCD$ উদ্দিষ্ট চতুর্ভুজ।

**যাচাই:** $\triangle ABC$ সমকোণী, তাই পিথাগোরাসের উপপাদ্য থেকে
$$AC=\sqrt{AB^2+BC^2}=\sqrt{3^2+4^2}=\sqrt{25}=5 \text{ সেমি}$$
অর্থাৎ $AC=CD=DA$, ফলে $\triangle ACD$ সমবাহু। চাঁদা দিয়ে মাপলে $\angle D=60^\circ$ পাওয়া উচিত।

**উত্তর:** $AC=5$ সেমি; চতুর্ভুজটি চিত্রে দেখানো হলো।
:::
:::

### মৌলিক অঙ্কন ২: চারটি বাহু ও একটি কর্ণ

**দেওয়া আছে:** চার বাহু $a, b, c, d$ এবং কর্ণ $e$। এখানে $a, b$ কর্ণের এক পাশের দুই বাহু, $c, d$ অন্য পাশের।

::: fig চিত্র: $BD=e$; উপরে $\triangle ABD$, নিচে $\triangle CBD$
<svg viewBox="-3 -99 421 209" width="421" class="anim">
<text x="10.0" y="-55.0" class="lbl tA" text-anchor="middle">a</text>
<line x1="20.0" y1="-60.0" x2="139.0" y2="-60.0" class="thick"/>
<line x1="20.0" y1="-64.0" x2="20.0" y2="-56.0" class="thin"/>
<line x1="139.0" y1="-64.0" x2="139.0" y2="-56.0" class="thin"/>
<text x="10.0" y="-33.0" class="lbl tA" text-anchor="middle">b</text>
<line x1="20.0" y1="-38.0" x2="122.0" y2="-38.0" class="thick"/>
<line x1="20.0" y1="-42.0" x2="20.0" y2="-34.0" class="thin"/>
<line x1="122.0" y1="-42.0" x2="122.0" y2="-34.0" class="thin"/>
<text x="10.0" y="-11.0" class="lbl tA" text-anchor="middle">c</text>
<line x1="20.0" y1="-16.0" x2="108.4" y2="-16.0" class="thick"/>
<line x1="20.0" y1="-20.0" x2="20.0" y2="-12.0" class="thin"/>
<line x1="108.4" y1="-20.0" x2="108.4" y2="-12.0" class="thin"/>
<text x="10.0" y="11.0" class="lbl tA" text-anchor="middle">d</text>
<line x1="20.0" y1="6.0" x2="142.4" y2="6.0" class="thick"/>
<line x1="20.0" y1="2.0" x2="20.0" y2="10.0" class="thin"/>
<line x1="142.4" y1="2.0" x2="142.4" y2="10.0" class="thin"/>
<text x="10.0" y="33.0" class="lbl tA" text-anchor="middle">e</text>
<line x1="20.0" y1="28.0" x2="176.4" y2="28.0" class="thick"/>
<line x1="20.0" y1="24.0" x2="20.0" y2="32.0" class="thin"/>
<line x1="176.4" y1="24.0" x2="176.4" y2="32.0" class="thin"/>
<line x1="210.0" y1="0.0" x2="407.2" y2="0.0" class="arrow s1"/>
<text x="405.2" y="20.0" class="lbl s1" text-anchor="middle">E</text>
<text x="197.0" y="5.0" class="lbl s1" text-anchor="middle">B</text>
<path d="M 365.9 13.0 A 156.4 156.4 0 0 0 365.9 -13.0" pathLength="1" class="draw arc s2"/>
<text x="377.4" y="18.0" class="lbl s2" text-anchor="middle">D</text>
<text x="288.2" y="-6.0" class="lbl tA s2" text-anchor="middle">e</text>
<path d="M 274.8 -60.1 A 88.4 88.4 0 0 0 254.6 -76.3" pathLength="1" class="draw arc s3"/>
<path d="M 273.2 -79.3 A 122.4 122.4 0 0 0 258.5 -57.9" pathLength="1" class="draw arc s4"/>
<text x="265.3" y="-81.0" class="lbl s4" text-anchor="middle">A</text>
<line x1="210.0" y1="0.0" x2="265.3" y2="-69.0" pathLength="1" class="draw thick s5"/>
<line x1="366.4" y1="0.0" x2="265.3" y2="-69.0" pathLength="1" class="draw thick s5"/>
<text x="228.3" y="-37.0" class="lbl tA s5" text-anchor="middle">c</text>
<text x="322.6" y="-39.4" class="lbl tA s5" text-anchor="middle">d</text>
<path d="M 291.2 87.0 A 119.0 119.0 0 0 0 308.1 67.3" pathLength="1" class="draw arc s6"/>
<path d="M 290.9 68.6 A 102.0 102.0 0 0 0 310.6 85.4" pathLength="1" class="draw arc s7"/>
<text x="300.2" y="100.6" class="lbl s7" text-anchor="middle">C</text>
<line x1="210.0" y1="0.0" x2="300.2" y2="77.6" pathLength="1" class="draw thick s8"/>
<line x1="366.4" y1="0.0" x2="300.2" y2="77.6" pathLength="1" class="draw thick s8"/>
<text x="247.3" y="52.9" class="lbl tA s8" text-anchor="middle">a</text>
<text x="342.4" y="51.6" class="lbl tA s8" text-anchor="middle">b</text>
</svg>
:::

::: steps অঙ্কনের ধাপ
1. **কর্ণ:** যেকোনো রশ্মি $BE$ থেকে $BD=e$ কেটে নাও।
2. **প্রথম ত্রিভুজ:** $B$ ও $D$ কেন্দ্র করে যথাক্রমে $c$ ও $d$ ব্যাসার্ধ নিয়ে $BD$ এর এক পাশে দুটি চাপ আঁকো; ছেদবিন্দু $A$।
3. **দ্বিতীয় ত্রিভুজ:** $B$ ও $D$ কেন্দ্র করে যথাক্রমে $a$ ও $b$ ব্যাসার্ধ নিয়ে $BD$ এর **অপর পাশে** দুটি চাপ আঁকো; ছেদবিন্দু $C$।
4. **যোগ:** $AB, AD, BC, CD$ যোগ করো। $ABCD$ উদ্দিষ্ট চতুর্ভুজ।
:::

::: warn কর্ণ খুব বড় হলে আঁকা যাবে না
কর্ণটি দুই ত্রিভুজেরই বাহু। তাই দুই ত্রিভুজেই "যেকোনো দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড়" শর্তটি মিলতে হবে; বিশেষ করে $a+b>e$ এবং $c+d>e$।
:::

::: example অতিরিক্ত উদাহরণ: আঁকা সম্ভব কি?
$ABCD$ চতুর্ভুজে $AB=3$, $BC=4$, $CD=5$, $DA=6$ (সেমি)। কর্ণ $AC$ এর মান (ক) $6$ সেমি, (খ) $8$ সেমি হলে চতুর্ভুজটি আঁকা সম্ভব কি?

::: sol
$AC$ কর্ণ চতুর্ভুজকে $\triangle ABC$ ও $\triangle ACD$-এ ভাগ করে। দুটি ত্রিভুজই আঁকা যেতে হবে। প্রতিটিতে সবচেয়ে বড় বাহুটির সাথে অন্য দুটির সমষ্টি তুলনা করলেই যথেষ্ট।

**(ক)** $\triangle ABC$-এ $3+4=7>6$; $\triangle ACD$-এ $5+6=11>6$। দুটিই আঁকা যায়, তাই চতুর্ভুজ আঁকা **সম্ভব**।

**(খ)** $\triangle ABC$-এ $3+4=7<8$। এই ত্রিভুজই হয় না, তাই চতুর্ভুজ আঁকা **সম্ভব নয়**।

**উত্তর:** (ক) সম্ভব; (খ) সম্ভব নয়।
:::
:::
