## ৪.৪ বহুপদী রাশিকে বহুপদী রাশি দ্বারা ভাগ

একপদী দিয়ে ভাগ করার সময় প্রতিটি পদকে আলাদা করে ভাগ করা যেত। ভাজকেই যদি দুই বা তার বেশি পদ থাকে, যেমন $x+2$, তখন পদ ধরে ধরে ভাগ চলে না। তখন কাজে লাগে তোমার চেনা **লম্বা ভাগ** — পাটিগণিতে যেভাবে $276$ কে $12$ দিয়ে ভাগ করো, ঠিক সেভাবে। (পাঠ্যবইয়ে এটি অনুচ্ছেদ ৪.১০।)

### ভাগ মানে অজানা বাহু খোঁজা

::: concept আয়তাকার জমির ছবি
একটি আয়তাকার জমির ক্ষেত্রফল $2x^2+7x+6$, আর এক বাহু $x+2$। অন্য বাহু কত? আয়তক্ষেত্রের ক্ষেত্রফল = দৈর্ঘ্য $\times$ প্রস্থ, তাই অন্য বাহু $=(2x^2+7x+6)\div(x+2)$।

জমিটা টুকরো টুকরো করে ভরাই:

- $2x^2$ পেতে $x$-কে $2x$ দিয়ে গুণ করতে হয়। তাহলে $2$-এর সারিতে বসে $2\times2x=4x$।
- $7x$-এর মধ্যে $4x$ খরচ হলো, বাকি $3x$। $3x$ পেতে $x$-কে $3$ দিয়ে গুণ করতে হয়।
- তখন $2$-এর সারিতে বসে $2\times3=6$, যা ঠিক ধ্রুবক পদটির সমান। কিছুই বাকি থাকল না।

তাই অন্য বাহু $2x+3$।
:::

::: fig চিত্র: ক্ষেত্রফল $2x^2+7x+6$, এক বাহু $x+2$; অন্য বাহু $2x+3$
<svg viewBox="0 0 300 176" width="330" class="anim">
<rect x="70" y="40" width="124" height="62" class="fillA sA s1"/><text x="132.0" y="76.0" class="num s1" text-anchor="middle">2<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><rect x="70" y="102" width="124" height="44" class="fillA sA s2"/>
<text x="132.0" y="129.0" class="num s2" text-anchor="middle">4<tspan class="lbl">x</tspan></text><rect x="194" y="40" width="84" height="62" class="fillC sC s3"/><text x="235.8" y="76.0" class="num s3" text-anchor="middle">3<tspan class="lbl">x</tspan></text><rect x="194" y="102" width="84" height="44" class="fillC sC s4"/>
<text x="235.8" y="129.0" class="num s4" text-anchor="middle">6</text><text x="58.0" y="76.0" class="num b" text-anchor="end"><tspan class="lbl">x</tspan></text><text x="58.0" y="129.0" class="num b" text-anchor="end">2</text><text x="132.0" y="30.0" class="num b tA s1" text-anchor="middle">2<tspan class="lbl">x</tspan></text>
<text x="235.8" y="30.0" class="num b tC s3" text-anchor="middle">3</text><text x="173.8" y="12.0" class="bn small tB" text-anchor="middle">অজানা বাহু = ভাগফল</text><text x="173.8" y="166.0" class="bn small tB" text-anchor="middle">মোট ক্ষেত্রফল = ভাজ্য</text>
<text x="4.0" y="98.0" class="bn small tB" text-anchor="start">ভাজক</text>
</svg>
:::

এই কাজটাই যখন ওপর-নিচে সাজিয়ে লেখা হয়, তখন তার নাম লম্বা ভাগ। নিচে সংখ্যার ভাগ আর রাশির ভাগ পাশাপাশি দেখো।

::: fig চিত্র: $276\div12$ আর $(2x^2+7x+6)\div(x+2)$ — একই নিয়ম
<svg viewBox="0 0 488 204" width="547" class="anim">
<text x="80.0" y="20.0" class="bn b tA" text-anchor="middle">পাটিগণিত</text><text x="6.0" y="52.0" class="num" text-anchor="start">12</text><path d="M26 36 q8 11 0 22" class="thin"/><path d="M96 36 q-8 11 0 22" class="thin"/><text x="44.0" y="52.0" class="num" text-anchor="middle">2</text>
<text x="60.0" y="52.0" class="num" text-anchor="middle">7</text><text x="76.0" y="52.0" class="num" text-anchor="middle">6</text><text x="102.0" y="52.0" class="num b tA s1" text-anchor="start">2</text><text x="112.0" y="52.0" class="num b tC s4" text-anchor="start">3</text>
<text x="44.0" y="76.0" class="num tA s2" text-anchor="middle">2</text><text x="60.0" y="76.0" class="num tA s2" text-anchor="middle">4</text><line x1="34" y1="101" x2="88" y2="101" class="thin s3"/><text x="60.0" y="122.0" class="num s3" text-anchor="middle">3</text>
<text x="76.0" y="122.0" class="num s3" text-anchor="middle">6</text><text x="60.0" y="146.0" class="num tC s5" text-anchor="middle">3</text><text x="76.0" y="146.0" class="num tC s5" text-anchor="middle">6</text><line x1="50" y1="171" x2="88" y2="171" class="thin s6"/>
<text x="76.0" y="192.0" class="num b s6" text-anchor="middle">0</text><line x1="150" y1="14" x2="150" y2="192" class="lead dash"/><text x="290.0" y="20.0" class="bn b tA" text-anchor="middle">বীজগণিত</text><text x="172.0" y="52.0" class="num" text-anchor="start"><tspan class="lbl">x</tspan></text>
<text x="188.0" y="52.0" class="num" text-anchor="start">+</text><text x="203.0" y="52.0" class="num" text-anchor="start">2</text><path d="M216 36 q8 11 0 22" class="thin"/><path d="M356 36 q-8 11 0 22" class="thin"/><text x="364.2" y="52.0" class="num b tA s1" text-anchor="start">2<tspan class="lbl">x</tspan></text>
<text x="387.6" y="52.0" class="num b tC s4" text-anchor="start">+</text><text x="402.6" y="52.0" class="num b tC s4" text-anchor="start">3</text><text x="356.2" y="76.0" class="bn small tA s1" text-anchor="start">১ম:</text>
<text x="386.2" y="76.0" class="num tA s1" text-anchor="start">2<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="414.2" y="76.0" class="num tA s1" text-anchor="start">÷</text><text x="428.2" y="76.0" class="num tA s1" text-anchor="start"><tspan class="lbl">x</tspan></text>
<text x="443.2" y="76.0" class="num tA s1" text-anchor="start">=</text><text x="457.2" y="76.0" class="num tA s1" text-anchor="start">2<tspan class="lbl">x</tspan></text><text x="356.2" y="146.0" class="bn small tC s4" text-anchor="start">২য়:</text>
<text x="386.2" y="146.0" class="num tC s4" text-anchor="start">3<tspan class="lbl">x</tspan></text><text x="408.6" y="146.0" class="num tC s4" text-anchor="start">÷</text><text x="422.6" y="146.0" class="num tC s4" text-anchor="start"><tspan class="lbl">x</tspan></text>
<text x="437.6" y="146.0" class="num tC s4" text-anchor="start">=</text><text x="451.6" y="146.0" class="num tC s4" text-anchor="start">3</text><text x="241.4" y="52.0" class="num" text-anchor="start">2<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text>
<text x="274.4" y="52.0" class="num" text-anchor="start">+</text><text x="288.4" y="52.0" class="num" text-anchor="start">7<tspan class="lbl">x</tspan></text><text x="317.8" y="52.0" class="num" text-anchor="start">+</text><text x="331.8" y="52.0" class="num" text-anchor="start">6</text>
<text x="241.4" y="76.0" class="num tA s2" text-anchor="start">2<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="274.4" y="76.0" class="num tA s2" text-anchor="start">+</text><text x="288.4" y="76.0" class="num tA s2" text-anchor="start">4<tspan class="lbl">x</tspan></text>
<text x="232.4" y="94.0" class="num small tB s3" text-anchor="start">(−)</text><text x="276.4" y="94.0" class="num small tB s3" text-anchor="start">(−)</text><line x1="230" y1="101" x2="346" y2="101" class="thin s3"/><text x="288.4" y="122.0" class="num s3" text-anchor="start">3<tspan class="lbl">x</tspan></text>
<text x="317.8" y="122.0" class="num s3" text-anchor="start">+</text><text x="331.8" y="122.0" class="num s3" text-anchor="start">6</text><text x="288.4" y="146.0" class="num tC s5" text-anchor="start">3<tspan class="lbl">x</tspan></text><text x="317.8" y="146.0" class="num tC s5" text-anchor="start">+</text>
<text x="331.8" y="146.0" class="num tC s5" text-anchor="start">6</text><text x="276.4" y="164.0" class="num small tB s6" text-anchor="start">(−)</text><text x="319.8" y="164.0" class="num small tB s6" text-anchor="start">(−)</text><line x1="271" y1="171" x2="346" y2="171" class="thin s6"/>
<text x="331.8" y="192.0" class="num b s6" text-anchor="start">0</text>
</svg>
:::

::: compare সংখ্যার ভাগ আর রাশির ভাগ
| কী করি | $276\div12$ | $(2x^2+7x+6)\div(x+2)$ |
|---|---|---|
| ঘর সাজানো | শতক, দশক, একক | $x^2$, $x$, ধ্রুবক |
| ভাগফলের প্রথম অংশ | $2$ (দশকের ঘরে) | $2x$ |
| গুণ করে নিচে বসাই | $24$ | $2x^2+4x$ |
| বিয়োগ করে যা থাকে | $36$ | $3x+6$ |
| ভাগফলের পরের অংশ | $3$ | $3$ |
| ভাগফল | $23$ | $2x+3$ |
:::

$x=10$ বসালে মিলটা আরও স্পষ্ট: ভাজ্য $2\times10^2+7\times10+6=276$, ভাজক $10+2=12$, আর ভাগফল $2\times10+3=23$।

### ভাগের আগে সাজানো: ঘাতের অধঃক্রম

::: concept বড় থেকে ছোট
সংখ্যা লেখার সময় বড় স্থান আগে বসে: শতক, তারপর দশক, তারপর একক। রাশিতেও তেমনি বড় **ঘাত** আগে, ছোট ঘাত পরে। একেই বলে *ঘাতের অধঃক্রম* — ঘাত নামতে থাকে। যে পদে ওই প্রতীকটি নেই (যেমন ধ্রুবক পদ $110$), সেটি বসে সবার শেষে।
:::

::: formula সাজানোর নিয়ম
ভাজ্য ও ভাজক দুটিতেই আছে এমন **একটি** প্রতীক বেছে নাও। তারপর **একই** প্রতীকের ঘাতের অধঃক্রমে দুটি রাশিকেই সাজাও। যেমন, $x$-এর ঘাতের অধঃক্রমে
$$x^2+2x^4+110-48x \;=\; 2x^4+x^2-48x+110$$
:::

::: fig চিত্র: $x$-এর ঘাতের অধঃক্রমে সাজানো
<svg viewBox="0 0 410 208" width="430" class="anim">
<text x="205.0" y="16.0" class="bn small tB" text-anchor="middle">এলোমেলো ভাজ্য</text><rect x="20" y="26" width="70" height="32" rx="6" class="fillA sA "/><text x="55.0" y="47.0" class="num " text-anchor="middle"><tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text>
<rect x="120" y="26" width="70" height="32" rx="6" class="fillB sB "/><text x="155.0" y="47.0" class="num " text-anchor="middle">2<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">4</tspan></text>
<rect x="220" y="26" width="70" height="32" rx="6" class="fillC sC "/><text x="255.0" y="47.0" class="num " text-anchor="middle">110</text><rect x="320" y="26" width="70" height="32" rx="6" class="fillD sD "/><text x="355.0" y="47.0" class="num " text-anchor="middle">−48<tspan class="lbl">x</tspan></text>
<text x="105.0" y="47.0" class="num" text-anchor="middle">+</text><text x="205.0" y="47.0" class="num" text-anchor="middle">+</text><line x1="55" y1="60" x2="155" y2="124" class="arrow sA s2"/>
<rect x="120" y="128" width="70" height="32" rx="6" class="fillA sA s2"/><text x="155.0" y="149.0" class="num s2" text-anchor="middle"><tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">2</tspan></text><text x="155.0" y="176.0" class="bn small s2" text-anchor="middle">ঘাত ২</text>
<line x1="155" y1="60" x2="55" y2="124" class="arrow sB s1"/><rect x="20" y="128" width="70" height="32" rx="6" class="fillB sB s1"/><text x="55.0" y="149.0" class="num s1" text-anchor="middle">2<tspan class="lbl">x</tspan><tspan dy="-6" font-size="10.5">4</tspan></text>
<text x="55.0" y="176.0" class="bn small s1" text-anchor="middle">ঘাত ৪</text><line x1="255" y1="60" x2="355" y2="124" class="arrow sC s4"/><rect x="320" y="128" width="70" height="32" rx="6" class="fillC sC s4"/><text x="355.0" y="149.0" class="num s4" text-anchor="middle">110</text>
<text x="355.0" y="176.0" class="bn small s4" text-anchor="middle"><tspan class="lbl">x</tspan> নেই</text><line x1="355" y1="60" x2="255" y2="124" class="arrow sD s3"/>
<rect x="220" y="128" width="70" height="32" rx="6" class="fillD sD s3"/><text x="255.0" y="149.0" class="num s3" text-anchor="middle">−48<tspan class="lbl">x</tspan></text><text x="255.0" y="176.0" class="bn small s3" text-anchor="middle">ঘাত ১</text><text x="105.0" y="149.0" class="num s2" text-anchor="middle">+</text>
<text x="305.0" y="149.0" class="num s4" text-anchor="middle">+</text><text x="205.0" y="200.0" class="bn small tB s5" text-anchor="middle">বড় ঘাত থেকে ছোট ঘাত — অধঃক্রম</text>
</svg>
:::

পদ সরালে তার সামনের চিহ্নটিও সঙ্গে যায়। তাই $-48x$ সরে গিয়েও $-48x$-ই থাকে। রাশির মান এতে বদলায় না, কারণ যোগ যেকোনো ক্রমে করা যায়।

::: tip দুটি অক্ষর থাকলে
$6y^2+2x^2-7xy$ রাশিতে $x$ ও $y$ দুটিই আছে। $x$ বেছে নিলে $x$-এর ঘাত দেখো: $x^2$, তারপর $xy$ (এখানে $x$-এর ঘাত $1$), তারপর $y^2$ (এখানে $x$ নেই)। সাজালে হয় $2x^2-7xy+6y^2$।
:::

### লম্বা ভাগের পাঁচ ধাপ

::: steps বহুপদীকে বহুপদী দিয়ে ভাগ
1. **প্রথম পদে প্রথম পদ ভাগ:** (সাজানোর পর) ভাজ্যের প্রথম পদকে ভাজকের প্রথম পদ দিয়ে ভাগ করো। যা পাবে তা ভাগফলের প্রথম পদ।
2. **গুণ করে বিয়োগ:** ভাগফলের ওই পদ দিয়ে ভাজকের **প্রতিটি** পদকে গুণ করো। গুণফল ভাজ্যের নিচে সদৃশ পদের ঘরে ঘরে বসিয়ে বিয়োগ করো।
3. **নতুন ভাজ্য:** বিয়োগফলই নতুন ভাজ্য। এটিও অধঃক্রমে সাজিয়ে লেখো।
4. **আবার প্রথম পদে প্রথম পদ ভাগ:** নতুন ভাজ্যের প্রথম পদকে ভাজকের প্রথম পদ দিয়ে ভাগ করো। পাবে ভাগফলের দ্বিতীয় পদ।
5. **পুনরাবৃত্তি:** একইভাবে গুণ, বিয়োগ, ভাগ চালিয়ে যাও। এখানকার অঙ্কগুলোতে শেষে $0$ থাকে, তখন ভাগ শেষ।
:::

মনে রাখার ছোট মন্ত্র: **ভাগ → গুণ → বিয়োগ → আবার**।

::: tip বিয়োগ করার সহজ উপায়
কোনো রাশি বিয়োগ করা মানে তার প্রতিটি পদের চিহ্ন উল্টে যোগ করা। তাই গুণফলের নিচে উল্টানো চিহ্নটি বন্ধনীতে লেখা হয়: $+$ পদের নিচে $(-)$, আর $-$ পদের নিচে $(+)$। তারপর বন্ধনীর চিহ্ন ধরে যোগ করো।
:::

::: formula উত্তর যাচাই
ভাগ শেষে কিছু বাকি না থাকলে (ভাগশেষ $0$)
$$\text{ভাগফল}\times\text{ভাজক}=\text{ভাজ্য}$$
তাই ভাগফল আর ভাজক গুণ করে ভাজ্য ফিরে পেলে উত্তর নিশ্চিতভাবে ঠিক।
:::
