## ১৪.৩ নমুনাক্ষেত্র ও Probability Tree দ্বারা সম্ভাবনা নির্ণয়

সম্ভাবনা বের করতে দুটি সংখ্যা লাগে: মোট নমুনা বিন্দু কয়টি, আর তার মধ্যে অনুকূল কয়টি। একটি মুদ্রা বা একটি ছক্কায় এগুলো মুখে মুখেই গোনা যায়। কিন্তু মুদ্রা, ছক্কা বা ধাপের সংখ্যা বাড়লে নমুনাক্ষেত্র দ্রুত বড়ো হয়:

| পরীক্ষা | নমুনা বিন্দুর সংখ্যা |
|:---|---|
| $1$টি মুদ্রা | $2$ |
| $3$টি মুদ্রা | $2\times2\times2=8$ |
| $1$টি ছক্কা ও $2$টি মুদ্রা | $6\times2\times2=24$ |

মন থেকে এত ফলাফল লিখতে সময় লাগে; কোনোটি বাদ পড়তে পারে, কোনোটি দুবার লেখা হয়ে যেতে পারে। তাই ফলাফলগুলো সাজিয়ে লেখার একটি নিয়ম দরকার। সেই নিয়মটিই **probability tree**।

### Probability tree কী

::: concept রাস্তার মোড়ের মতো ভাবো
তুমি এমন রাস্তায় হাঁটছ, যার প্রতিটি মোড়ে কয়েকটি পথ। প্রথম মোড়ে $2$টি পথ, আর যেটিতেই যাও, পরের মোড়ে আবার $2$টি পথ। তাহলে শেষে পৌঁছানোর আলাদা রাস্তা $2\times2=4$টি।

Probability tree-তে প্রতিটি **মোড়** পরীক্ষার একটি ধাপ, প্রতিটি **শাখা** সেই ধাপের একটি ফলাফল, আর শুরু থেকে শেষ পর্যন্ত প্রতিটি **পুরো পথ** একটি নমুনা বিন্দু।
:::

::: steps Probability tree আঁকার ধাপ
1. **ধাপে ভাগ করো:** পুরো পরীক্ষায় কোন কাজের পরে কোন কাজ, ঠিক করো। একসাথে ছোড়া দুটি মুদ্রাকেও “প্রথম মুদ্রা, তারপর দ্বিতীয় মুদ্রা” ভাবা যায়।
2. **প্রথম ধাপের শাখা আঁকো:** প্রথম ধাপে যতগুলো ফলাফল সম্ভব, শুরু থেকে ততগুলো শাখা। প্রতি শাখায় ফলাফলের নাম লেখো।
3. **প্রতিটি শাখার মাথা থেকে আবার শাখা আঁকো:** পরের ধাপের সব ফলাফল বসাও। ধাপ শেষ না হওয়া পর্যন্ত এভাবে চালাও।
4. **শেষ প্রান্তে নমুনা বিন্দু লেখো:** শুরু থেকে শেষ পর্যন্ত পথের অক্ষরগুলো পরপর লিখলেই একটি নমুনা বিন্দু।
5. **গোনো:** সব শেষ প্রান্ত মিলে নমুনাক্ষেত্র $S$। এর মধ্যে অনুকূলগুলো বেছে সম্ভাবনা বের করো।
:::

::: formula Tree থেকে সম্ভাবনা (নমুনা বিন্দুগুলো সমসম্ভাব্য হলে)
ধাপগুলোতে যথাক্রমে $m, n, r, \ldots$টি করে শাখা থাকলে মোট নমুনা বিন্দু $= m\times n\times r\times\cdots$

$$P(\text{ঘটনা})=\frac{\text{অনুকূল শেষ প্রান্তের সংখ্যা}}{\text{মোট শেষ প্রান্তের সংখ্যা}}$$

**শর্ত:** মুদ্রা ও ছক্কা নিরপেক্ষ, অর্থাৎ প্রতি ধাপের শাখাগুলো সমান সম্ভাব্য হতে হবে।
:::

::: example উদাহরণ ৬ (দুটি মুদ্রা)
দুটি নিরপেক্ষ মুদ্রা একসাথে একবার নিক্ষেপ করা হলো। নমুনাক্ষেত্র তৈরি করো এবং প্রথম মুদ্রায় $H$ ও দ্বিতীয় মুদ্রায় $T$ আসার সম্ভাবনা নির্ণয় করো।

::: sol
পরীক্ষাটির ধাপ দুটি: প্রথম মুদ্রা, তারপর দ্বিতীয় মুদ্রা। প্রতি ধাপে ফলাফল $2$টি, $H$ অথবা $T$।

::: fig চিত্র: দুটি মুদ্রার probability tree (কমলা প্রান্তটি $HT$)
<svg viewBox="0 0 400 195" width="390" class="anim">
<rect x="140" y="7" width="120" height="26" rx="6" class="fillA sA s1"/>
<text x="200" y="25" class="bn tA s1" text-anchor="middle">প্রথম মুদ্রা</text>
<line x1="200" y1="33" x2="100" y2="82" pathLength="1" class="draw s2"/>
<rect x="141" y="48.5" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="150" y="63" class="lbl tB s2" text-anchor="middle">H</text>
<rect x="40" y="82" width="120" height="26" rx="6" class="fillA sA s3"/>
<text x="100" y="100" class="bn tA s3" text-anchor="middle">দ্বিতীয় মুদ্রা</text>
<line x1="100" y1="108" x2="50" y2="156" pathLength="1" class="draw s4"/>
<rect x="66" y="123" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="75" y="137.5" class="lbl tB s4" text-anchor="middle">H</text>
<ellipse cx="50" cy="170" rx="24" ry="15" class="fillC sC s5"/>
<text x="50" y="175.5" class="lbl s5" text-anchor="middle">HH</text>
<line x1="100" y1="108" x2="150" y2="156" pathLength="1" class="draw s4"/>
<rect x="116" y="123" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="125" y="137.5" class="lbl tB s4" text-anchor="middle">T</text>
<ellipse cx="150" cy="170" rx="24" ry="15" class="fillB sB s5"/>
<text x="150" y="175.5" class="lbl s5" text-anchor="middle">HT</text>
<line x1="200" y1="33" x2="300" y2="82" pathLength="1" class="draw s2"/>
<rect x="241" y="48.5" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="250" y="63" class="lbl tB s2" text-anchor="middle">T</text>
<rect x="240" y="82" width="120" height="26" rx="6" class="fillA sA s3"/>
<text x="300" y="100" class="bn tA s3" text-anchor="middle">দ্বিতীয় মুদ্রা</text>
<line x1="300" y1="108" x2="250" y2="156" pathLength="1" class="draw s4"/>
<rect x="266" y="123" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="275" y="137.5" class="lbl tB s4" text-anchor="middle">H</text>
<ellipse cx="250" cy="170" rx="24" ry="15" class="fillC sC s5"/>
<text x="250" y="175.5" class="lbl s5" text-anchor="middle">TH</text>
<line x1="300" y1="108" x2="350" y2="156" pathLength="1" class="draw s4"/>
<rect x="316" y="123" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="325" y="137.5" class="lbl tB s4" text-anchor="middle">T</text>
<ellipse cx="350" cy="170" rx="24" ry="15" class="fillC sC s5"/>
<text x="350" y="175.5" class="lbl s5" text-anchor="middle">TT</text>
</svg>
:::

চারটি শেষ প্রান্ত থেকে নমুনাক্ষেত্র, $S=\{HH,\ HT,\ TH,\ TT\}$

মোট নমুনা বিন্দু $2\times2=4$টি। মুদ্রা দুটি নিরপেক্ষ, তাই প্রতিটির সম্ভাবনা $\dfrac14$।

প্রথমটিতে $H$ ও দ্বিতীয়টিতে $T$, এমন প্রান্ত শুধু $HT$, অর্থাৎ $1$টি।

**উত্তর:** $S=\{HH, HT, TH, TT\}$ এবং $P(HT)=\dfrac14$
:::
:::

::: warn “$HT$” আর “একটি $H$ ও একটি $T$” এক প্রশ্ন নয়
$HT$ মানে ক্রম নির্দিষ্ট: প্রথমটিতে হেড, দ্বিতীয়টিতে টেল; সম্ভাবনা $\dfrac14$। কিন্তু প্রশ্নে শুধু “একটি হেড ও একটি টেল” চাইলে $HT$ ও $TH$ দুটিই অনুকূল; সম্ভাবনা $\dfrac24=\dfrac12$।
:::

### ‘ঠিক’, ‘কমপক্ষে’ ও ‘বড়োজোর’

অনুকূল প্রান্ত বাছার আগে প্রশ্নের শব্দটি বুঝতে হবে। তিনটি মুদ্রা ছুড়লে টেলের সংখ্যা হতে পারে $0, 1, 2$ বা $3$। কোন শব্দে কোনগুলো ধরা হয়, চিত্রে দেখো।

::: fig চিত্র: তিনটি মুদ্রায় টেলের সংখ্যা; ভরাট বিন্দুগুলো অনুকূল
<svg viewBox="0 0 440 165" width="420" class="anim">
<text x="190" y="22" class="num b" text-anchor="middle">0</text>
<text x="260" y="22" class="num b" text-anchor="middle">1</text>
<text x="330" y="22" class="num b" text-anchor="middle">2</text>
<text x="400" y="22" class="num b" text-anchor="middle">3</text>
<text x="20" y="22" class="bn b" text-anchor="start">টেলের সংখ্যা</text>
<text x="20" y="61" class="bn s1" text-anchor="start">ঠিক (কেবল) 2টি</text>
<line x1="172" y1="56" x2="418" y2="56" class="grid"/>
<rect x="314" y="42" width="32" height="28" rx="14" class="fillB sB s1"/>
<circle cx="190" cy="56" r="5" class="fillW sG"/>
<circle cx="260" cy="56" r="5" class="fillW sG"/>
<circle cx="330" cy="56" r="5" class="dot s1"/>
<circle cx="400" cy="56" r="5" class="fillW sG"/>
<text x="20" y="103" class="bn s2" text-anchor="start">কমপক্ষে 2টি</text>
<line x1="172" y1="98" x2="418" y2="98" class="grid"/>
<rect x="314" y="84" width="102" height="28" rx="14" class="fillC sC s2"/>
<circle cx="190" cy="98" r="5" class="fillW sG"/>
<circle cx="260" cy="98" r="5" class="fillW sG"/>
<circle cx="330" cy="98" r="5" class="dot s2"/>
<circle cx="400" cy="98" r="5" class="dot s2"/>
<text x="20" y="145" class="bn s3" text-anchor="start">বড়োজোর 2টি</text>
<line x1="172" y1="140" x2="418" y2="140" class="grid"/>
<rect x="174" y="126" width="172" height="28" rx="14" class="fillD sD s3"/>
<circle cx="190" cy="140" r="5" class="dot s3"/>
<circle cx="260" cy="140" r="5" class="dot s3"/>
<circle cx="330" cy="140" r="5" class="dot s3"/>
<circle cx="400" cy="140" r="5" class="fillW sG"/>
</svg>
:::

::: compare শব্দের অর্থ
| প্রশ্নের শব্দ | অর্থ | $3$টি মুদ্রায় টেলের সংখ্যা |
|---|---|---|
| কেবল / ঠিক $2$টি টেল | $2$টিই, কমও নয় বেশিও নয় | $2$ |
| কমপক্ষে $2$টি টেল | $2$ বা তার বেশি $(\geq 2)$ | $2, 3$ |
| বড়োজোর $2$টি টেল | $2$ বা তার কম $(\leq 2)$ | $0, 1, 2$ |
:::

::: warn বড়োজোর-এ শূন্যও থাকে
“বড়োজোর $2$টি টেল” বললে একটিও টেল না আসা $(HHH)$ ফলাফলটিও অনুকূল। এটি বাদ দেওয়া খুব সাধারণ ভুল।
:::

::: example উদাহরণ ৭ (তিনটি মুদ্রা)
তিনটি নিরপেক্ষ মুদ্রা একসাথে একবার নিক্ষেপ করা হলো। Probability tree এঁকে নমুনাক্ষেত্র দেখাও এবং সম্ভাবনা নির্ণয় করো: (ক) কেবল একটি টেল (খ) তিনটিই হেড (গ) কমপক্ষে একটি টেল।

::: sol
এখানে ধাপ তিনটি, প্রতি ধাপে শাখা $2$টি। তাই মোট নমুনা বিন্দু $2\times2\times2=8$টি।

::: fig চিত্র: তিনটি মুদ্রার probability tree (কমলা প্রান্তগুলোতে ঠিক একটি টেল)
<svg viewBox="0 0 560 262" width="550" class="anim">
<rect x="220" y="7" width="120" height="26" rx="6" class="fillA sA s1"/>
<text x="280" y="25" class="bn tA s1" text-anchor="middle">প্রথম মুদ্রা</text>
<line x1="280" y1="33" x2="140" y2="82" pathLength="1" class="draw s2"/>
<rect x="201" y="48.5" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="210" y="63" class="lbl tB s2" text-anchor="middle">H</text>
<rect x="80" y="82" width="120" height="26" rx="6" class="fillA sA s3"/>
<text x="140" y="100" class="bn tA s3" text-anchor="middle">দ্বিতীয় মুদ্রা</text>
<line x1="280" y1="33" x2="420" y2="82" pathLength="1" class="draw s2"/>
<rect x="341" y="48.5" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="350" y="63" class="lbl tB s2" text-anchor="middle">T</text>
<rect x="360" y="82" width="120" height="26" rx="6" class="fillA sA s3"/>
<text x="420" y="100" class="bn tA s3" text-anchor="middle">দ্বিতীয় মুদ্রা</text>
<line x1="140" y1="108" x2="70" y2="157" pathLength="1" class="draw s4"/>
<rect x="96" y="123.5" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="105" y="138" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="13" y="157" width="114" height="26" rx="6" class="fillA sA s5"/>
<text x="70" y="175" class="bn tA s5" text-anchor="middle">তৃতীয় মুদ্রা</text>
<line x1="140" y1="108" x2="210" y2="157" pathLength="1" class="draw s4"/>
<rect x="166" y="123.5" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="175" y="138" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="153" y="157" width="114" height="26" rx="6" class="fillA sA s5"/>
<text x="210" y="175" class="bn tA s5" text-anchor="middle">তৃতীয় মুদ্রা</text>
<line x1="420" y1="108" x2="350" y2="157" pathLength="1" class="draw s4"/>
<rect x="376" y="123.5" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="385" y="138" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="293" y="157" width="114" height="26" rx="6" class="fillA sA s5"/>
<text x="350" y="175" class="bn tA s5" text-anchor="middle">তৃতীয় মুদ্রা</text>
<line x1="420" y1="108" x2="490" y2="157" pathLength="1" class="draw s4"/>
<rect x="446" y="123.5" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="455" y="138" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="433" y="157" width="114" height="26" rx="6" class="fillA sA s5"/>
<text x="490" y="175" class="bn tA s5" text-anchor="middle">তৃতীয় মুদ্রা</text>
<line x1="70" y1="183" x2="35" y2="226" pathLength="1" class="draw s6"/>
<rect x="43.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="52.5" y="210" class="lbl tB s6" text-anchor="middle">H</text>
<ellipse cx="35" cy="241" rx="29" ry="15" class="fillC sC s7"/>
<text x="35" y="246.5" class="lbl s7" text-anchor="middle">HHH</text>
<line x1="70" y1="183" x2="105" y2="226" pathLength="1" class="draw s6"/>
<rect x="78.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="87.5" y="210" class="lbl tB s6" text-anchor="middle">T</text>
<ellipse cx="105" cy="241" rx="29" ry="15" class="fillB sB s7"/>
<text x="105" y="246.5" class="lbl s7" text-anchor="middle">HHT</text>
<line x1="210" y1="183" x2="175" y2="226" pathLength="1" class="draw s6"/>
<rect x="183.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="192.5" y="210" class="lbl tB s6" text-anchor="middle">H</text>
<ellipse cx="175" cy="241" rx="29" ry="15" class="fillB sB s7"/>
<text x="175" y="246.5" class="lbl s7" text-anchor="middle">HTH</text>
<line x1="210" y1="183" x2="245" y2="226" pathLength="1" class="draw s6"/>
<rect x="218.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="227.5" y="210" class="lbl tB s6" text-anchor="middle">T</text>
<ellipse cx="245" cy="241" rx="29" ry="15" class="fillC sC s7"/>
<text x="245" y="246.5" class="lbl s7" text-anchor="middle">HTT</text>
<line x1="350" y1="183" x2="315" y2="226" pathLength="1" class="draw s6"/>
<rect x="323.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="332.5" y="210" class="lbl tB s6" text-anchor="middle">H</text>
<ellipse cx="315" cy="241" rx="29" ry="15" class="fillB sB s7"/>
<text x="315" y="246.5" class="lbl s7" text-anchor="middle">THH</text>
<line x1="350" y1="183" x2="385" y2="226" pathLength="1" class="draw s6"/>
<rect x="358.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="367.5" y="210" class="lbl tB s6" text-anchor="middle">T</text>
<ellipse cx="385" cy="241" rx="29" ry="15" class="fillC sC s7"/>
<text x="385" y="246.5" class="lbl s7" text-anchor="middle">THT</text>
<line x1="490" y1="183" x2="455" y2="226" pathLength="1" class="draw s6"/>
<rect x="463.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="472.5" y="210" class="lbl tB s6" text-anchor="middle">H</text>
<ellipse cx="455" cy="241" rx="29" ry="15" class="fillC sC s7"/>
<text x="455" y="246.5" class="lbl s7" text-anchor="middle">TTH</text>
<line x1="490" y1="183" x2="525" y2="226" pathLength="1" class="draw s6"/>
<rect x="498.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="507.5" y="210" class="lbl tB s6" text-anchor="middle">T</text>
<ellipse cx="525" cy="241" rx="29" ry="15" class="fillC sC s7"/>
<text x="525" y="246.5" class="lbl s7" text-anchor="middle">TTT</text>
</svg>
:::

$$S=\{HHH,\ HHT,\ HTH,\ HTT,\ THH,\ THT,\ TTH,\ TTT\}$$

মুদ্রাগুলো নিরপেক্ষ, তাই প্রতিটি নমুনা বিন্দুর সম্ভাবনা $\dfrac18$।

**(ক)** ঠিক একটি $T$ আছে $\{HHT,\ HTH,\ THH\}$-এ, অর্থাৎ $3$টিতে।

$\therefore P(1T)=\dfrac38$

**(খ)** তিনটিই $H$, এমন প্রান্ত শুধু $\{HHH\}$, অর্থাৎ $1$টি।

$\therefore P(HHH)=\dfrac18$

**(গ)** কমপক্ষে একটি $T$ মানে $1$, $2$ বা $3$টি $T$। শুধু $HHH$-এ কোনো $T$ নেই, তাই বাকি $8-1=7$টিই অনুকূল।

$\therefore P(\text{কমপক্ষে } 1T)=\dfrac78$

**উত্তর:** (ক) $\dfrac38$ (খ) $\dfrac18$ (গ) $\dfrac78$
:::
:::

::: tip ‘কমপক্ষে একটি’ দেখলে উল্টো দিক থেকে ভাবো
“কমপক্ষে একটি টেল” না ঘটার একটাই উপায়, কোনো টেলই না আসা। তাই
$$P(\text{কমপক্ষে } 1T)=1-P(\text{কোনো } T \text{ নেই})=1-\frac18=\frac78$$
নমুনা বিন্দু অনেক হলে এভাবে গোনার কাজ অনেক কমে যায়।
:::

::: example উদাহরণ ৮ (একটি ছক্কা ও একটি মুদ্রা)
একটি নিরপেক্ষ ছক্কা ও একটি মুদ্রা একবার নিক্ষেপ করা হলো। Probability tree এঁকে নমুনাক্ষেত্র লেখো এবং ছক্কায় $5$ ও মুদ্রায় $H$ আসার সম্ভাবনা নির্ণয় করো।

::: sol
সব ধাপে শাখার সংখ্যা সমান হতেই হবে, এমন নয়। প্রথম ধাপে ছক্কার $6$টি শাখা, দ্বিতীয় ধাপে মুদ্রার $2$টি।

::: fig চিত্র: একটি ছক্কা ও একটি মুদ্রার probability tree (কমলা প্রান্তটি $5H$)
<svg viewBox="0 0 576 210" width="560" class="anim">
<rect x="253" y="7" width="70" height="26" rx="6" class="fillA sA s1"/>
<text x="288" y="25" class="bn tA s1" text-anchor="middle">ছক্কা</text>
<line x1="288" y1="33" x2="48" y2="102" pathLength="1" class="draw s2"/>
<rect x="130.2" y="66.78" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="139.2" y="81.28" class="num tB s2" text-anchor="middle">1</text>
<rect x="20" y="102" width="56" height="26" rx="6" class="fillA sA s3"/>
<text x="48" y="120" class="bn tA s3" text-anchor="middle">মুদ্রা</text>
<line x1="48" y1="128" x2="25" y2="174" pathLength="1" class="draw s4"/>
<rect x="28.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="36.5" y="156.5" class="lbl tB s4" text-anchor="middle">H</text>
<ellipse cx="25" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="25" y="193.5" class="num s5" text-anchor="middle">1H</text>
<line x1="48" y1="128" x2="71" y2="174" pathLength="1" class="draw s4"/>
<rect x="51.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="59.5" y="156.5" class="lbl tB s4" text-anchor="middle">T</text>
<ellipse cx="71" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="71" y="193.5" class="num s5" text-anchor="middle">1T</text>
<line x1="288" y1="33" x2="144" y2="102" pathLength="1" class="draw s2"/>
<rect x="189.72" y="66.78" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="198.72" y="81.28" class="num tB s2" text-anchor="middle">2</text>
<rect x="116" y="102" width="56" height="26" rx="6" class="fillA sA s3"/>
<text x="144" y="120" class="bn tA s3" text-anchor="middle">মুদ্রা</text>
<line x1="144" y1="128" x2="121" y2="174" pathLength="1" class="draw s4"/>
<rect x="124.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="132.5" y="156.5" class="lbl tB s4" text-anchor="middle">H</text>
<ellipse cx="121" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="121" y="193.5" class="num s5" text-anchor="middle">2H</text>
<line x1="144" y1="128" x2="167" y2="174" pathLength="1" class="draw s4"/>
<rect x="147.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="155.5" y="156.5" class="lbl tB s4" text-anchor="middle">T</text>
<ellipse cx="167" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="167" y="193.5" class="num s5" text-anchor="middle">2T</text>
<line x1="288" y1="33" x2="240" y2="102" pathLength="1" class="draw s2"/>
<rect x="249.24" y="66.78" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="258.24" y="81.28" class="num tB s2" text-anchor="middle">3</text>
<rect x="212" y="102" width="56" height="26" rx="6" class="fillA sA s3"/>
<text x="240" y="120" class="bn tA s3" text-anchor="middle">মুদ্রা</text>
<line x1="240" y1="128" x2="217" y2="174" pathLength="1" class="draw s4"/>
<rect x="220.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="228.5" y="156.5" class="lbl tB s4" text-anchor="middle">H</text>
<ellipse cx="217" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="217" y="193.5" class="num s5" text-anchor="middle">3H</text>
<line x1="240" y1="128" x2="263" y2="174" pathLength="1" class="draw s4"/>
<rect x="243.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="251.5" y="156.5" class="lbl tB s4" text-anchor="middle">T</text>
<ellipse cx="263" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="263" y="193.5" class="num s5" text-anchor="middle">3T</text>
<line x1="288" y1="33" x2="336" y2="102" pathLength="1" class="draw s2"/>
<rect x="308.76" y="66.78" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="317.76" y="81.28" class="num tB s2" text-anchor="middle">4</text>
<rect x="308" y="102" width="56" height="26" rx="6" class="fillA sA s3"/>
<text x="336" y="120" class="bn tA s3" text-anchor="middle">মুদ্রা</text>
<line x1="336" y1="128" x2="313" y2="174" pathLength="1" class="draw s4"/>
<rect x="316.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="324.5" y="156.5" class="lbl tB s4" text-anchor="middle">H</text>
<ellipse cx="313" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="313" y="193.5" class="num s5" text-anchor="middle">4H</text>
<line x1="336" y1="128" x2="359" y2="174" pathLength="1" class="draw s4"/>
<rect x="339.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="347.5" y="156.5" class="lbl tB s4" text-anchor="middle">T</text>
<ellipse cx="359" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="359" y="193.5" class="num s5" text-anchor="middle">4T</text>
<line x1="288" y1="33" x2="432" y2="102" pathLength="1" class="draw s2"/>
<rect x="368.28" y="66.78" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="377.28" y="81.28" class="num tB s2" text-anchor="middle">5</text>
<rect x="404" y="102" width="56" height="26" rx="6" class="fillA sA s3"/>
<text x="432" y="120" class="bn tA s3" text-anchor="middle">মুদ্রা</text>
<line x1="432" y1="128" x2="409" y2="174" pathLength="1" class="draw s4"/>
<rect x="412.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="420.5" y="156.5" class="lbl tB s4" text-anchor="middle">H</text>
<ellipse cx="409" cy="188" rx="20" ry="14" class="fillB sB s5"/>
<text x="409" y="193.5" class="num s5" text-anchor="middle">5H</text>
<line x1="432" y1="128" x2="455" y2="174" pathLength="1" class="draw s4"/>
<rect x="435.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="443.5" y="156.5" class="lbl tB s4" text-anchor="middle">T</text>
<ellipse cx="455" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="455" y="193.5" class="num s5" text-anchor="middle">5T</text>
<line x1="288" y1="33" x2="528" y2="102" pathLength="1" class="draw s2"/>
<rect x="427.8" y="66.78" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="436.8" y="81.28" class="num tB s2" text-anchor="middle">6</text>
<rect x="500" y="102" width="56" height="26" rx="6" class="fillA sA s3"/>
<text x="528" y="120" class="bn tA s3" text-anchor="middle">মুদ্রা</text>
<line x1="528" y1="128" x2="505" y2="174" pathLength="1" class="draw s4"/>
<rect x="508.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="516.5" y="156.5" class="lbl tB s4" text-anchor="middle">H</text>
<ellipse cx="505" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="505" y="193.5" class="num s5" text-anchor="middle">6H</text>
<line x1="528" y1="128" x2="551" y2="174" pathLength="1" class="draw s4"/>
<rect x="531.5" y="142" width="16" height="18" rx="4" class="fillW nostroke s4"/>
<text x="539.5" y="156.5" class="lbl tB s4" text-anchor="middle">T</text>
<ellipse cx="551" cy="188" rx="20" ry="14" class="fillC sC s5"/>
<text x="551" y="193.5" class="num s5" text-anchor="middle">6T</text>
</svg>
:::

$$S=\{1H,1T,\ 2H,2T,\ 3H,3T,\ 4H,4T,\ 5H,5T,\ 6H,6T\}$$

মোট নমুনা বিন্দু $6\times2=12$টি। মুদ্রাটিও নিরপেক্ষ ধরলে প্রতিটির সম্ভাবনা $\dfrac1{12}$। ছক্কায় $5$ ও মুদ্রায় $H$, এমন প্রান্ত শুধু $5H$।

**উত্তর:** $P(5H)=\dfrac1{12}$
:::
:::

