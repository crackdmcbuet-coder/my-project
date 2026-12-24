## ১০.৪ বৈদ্যুতিক বল ও কুলম্বের সূত্র

সমচার্জ একে অন্যকে ঠেলে, বিপরীত চার্জ একে অন্যকে টানে — এটুকু তুমি জানো। কিন্তু সেই ঠেলা বা টান *কতখানি*? $5$ নিউটন, নাকি $5$ কোটি নিউটন? এই হিসাবের নিয়মটি বের করেছিলেন বিজ্ঞানী কুলম্ব (Coulomb)। তাঁর সূত্র দিয়ে দুটি চার্জের মধ্যে কাজ করা **বৈদ্যুতিক বল** (electric force) মাপা যায়।

### চেনা একটি সূত্রের সাথে মিল

::: concept নিউটনের সূত্রের যমজ ভাই
নিউটনের মহাকর্ষ সূত্র তুমি আগেই পড়েছ: দুটি ভর যত বড়, টান তত বেশি; আর দূরত্ব যত বেশি, টান তত কম। সূত্রটি $F = G\dfrac{m_1 m_2}{r^2}$। এবার ভর $m_1, m_2$-এর জায়গায় চার্জ $q_1, q_2$ বসাও, আর ধ্রুবক $G$-এর জায়গায় $k$ বসাও। পেয়ে গেলে কুলম্বের সূত্র! একটি সূত্র মনে থাকলে অন্যটিও মনে থাকবে।
:::

::: fig চিত্র: একই ছাঁচের দুটি সূত্র — ভরের জন্য মহাকর্ষ, চার্জের জন্য বৈদ্যুতিক বল
<svg viewBox="0 0 520 176" width="520" class="anim">
<rect x="6" y="6" width="248" height="164" rx="8" class="fillGray nostroke"/>
<rect x="266" y="6" width="248" height="164" rx="8" class="fillY nostroke"/>
<text x="130" y="30" class="bn b " text-anchor="middle">মহাকর্ষ: ভরের টান</text>
<circle cx="50" cy="86" r="20" class="fillN sN s1"/>
<text x="50" y="91" class="num b s1" text-anchor="middle">m<tspan dy="4" font-size="11">1</tspan></text>
<circle cx="210" cy="86" r="20" class="fillN sN s1"/>
<text x="210" y="91" class="num b s1" text-anchor="middle">m<tspan dy="4" font-size="11">2</tspan></text>
<line x1="72" y1="86" x2="112" y2="86" class="thick arrow hl s2"/>
<line x1="188" y1="86" x2="148" y2="86" class="thick arrow hl s2"/>
<text x="92" y="76" class="lbl s2" text-anchor="middle">F</text>
<text x="168" y="76" class="lbl s2" text-anchor="middle">F</text>
<line x1="50" y1="126" x2="50" y2="138" class="thin s1"/>
<line x1="210" y1="126" x2="210" y2="138" class="thin s1"/>
<line x1="52" y1="132" x2="208" y2="132" class="thin arrow2 s1"/>
<text x="130.0" y="125" class="lbl s1" text-anchor="middle">r</text>
<text x="130" y="158" class="bn s2" text-anchor="middle">শুধু আকর্ষণ</text>
<text x="390" y="30" class="bn b small " text-anchor="middle">বৈদ্যুতিক বল: চার্জের টান বা ঠেলা</text>
<circle cx="310" cy="86" r="20" class="fillR sR s3"/>
<text x="310" y="91" class="num b s3" text-anchor="middle">q<tspan dy="4" font-size="11">1</tspan></text>
<circle cx="470" cy="86" r="20" class="fillA sA s3"/>
<text x="470" y="91" class="num b s3" text-anchor="middle">q<tspan dy="4" font-size="11">2</tspan></text>
<line x1="332" y1="86" x2="372" y2="86" class="thick arrow hl s4"/>
<line x1="448" y1="86" x2="408" y2="86" class="thick arrow hl s4"/>
<text x="352" y="76" class="lbl s4" text-anchor="middle">F</text>
<text x="428" y="76" class="lbl s4" text-anchor="middle">F</text>
<line x1="310" y1="126" x2="310" y2="138" class="thin s3"/>
<line x1="470" y1="126" x2="470" y2="138" class="thin s3"/>
<line x1="312" y1="132" x2="468" y2="132" class="thin arrow2 s3"/>
<text x="390.0" y="125" class="lbl s3" text-anchor="middle">r</text>
<text x="390" y="158" class="bn s4" text-anchor="middle">আকর্ষণ অথবা বিকর্ষণ</text>
</svg>
:::

তবে একটি বড় পার্থক্য আছে। ভর কখনো নেগেটিভ হয় না, তাই মহাকর্ষ শুধু টানে। চার্জ পজিটিভ ও নেগেটিভ দুই রকম, তাই বৈদ্যুতিক বল টানতেও পারে, ঠেলতেও পারে।

::: compare দুটি সূত্র পাশাপাশি
| বৈশিষ্ট্য | মহাকর্ষ বল | বৈদ্যুতিক (কুলম্ব) বল |
|---|---|---|
| কাদের মধ্যে কাজ করে | দুটি ভর | দুটি চার্জ |
| সূত্র | $F = G\dfrac{m_1m_2}{r^2}$ | $F = k\dfrac{q_1q_2}{r^2}$ |
| ধ্রুবক | $G = 6.67\times10^{-11}\,\mathrm{N\,kg^{-2}\,m^2}$ | $k = 9\times10^{9}\,\mathrm{N\,m^2/C^2}$ |
| বলের ধরন | শুধু আকর্ষণ | আকর্ষণ অথবা বিকর্ষণ |
| দূরত্বের প্রভাব | $r^2$-এর ব্যস্তানুপাতিক | $r^2$-এর ব্যস্তানুপাতিক |
| $1\,\mathrm{m}$ দূরে এক একক করে রাখলে | $6.67\times10^{-11}\,\mathrm{N}$ (খুব দুর্বল) | $9\times10^{9}\,\mathrm{N}$ (খুব শক্তিশালী) |
:::

### কুলম্বের সূত্র

সূত্রটি **বিন্দু চার্জ** (point charge)-এর জন্য। দুটি আহিত বস্তুর মধ্যকার দূরত্বের তুলনায় বস্তু দুটি যদি এত ছোট হয় যে এদের আকার হিসাবে না ধরলেও চলে, তবে প্রতিটিকে একটি বিন্দুতে জমা থাকা চার্জ, অর্থাৎ বিন্দু চার্জ, ভাবা যায়।

::: formula কুলম্বের সূত্র (Coulomb's law)
দুটি বিন্দু চার্জের মধ্যে যে বল কাজ করে, তার মান চার্জ দুটির গুণফলের সমানুপাতিক এবং এদের দূরত্বের বর্গের ব্যস্তানুপাতিক। বলটি কাজ করে চার্জ দুটির সংযোজক রেখা বরাবর।

$$F = k\,\frac{q_1 q_2}{r^2}, \qquad k = 9\times10^{9}\,\mathrm{N\,m^2/C^2}$$
:::

| প্রতীক | অর্থ | একক (SI) |
|:---:|:---|:---:|
| $F$ | চার্জ দুটির মধ্যকার বৈদ্যুতিক বল | নিউটন, $\mathrm{N}$ |
| $q_1,\ q_2$ | দুটি বিন্দু চার্জ (চিহ্নসহ) | কুলম্ব, $\mathrm{C}$ |
| $r$ | চার্জ দুটির মধ্যকার দূরত্ব | মিটার, $\mathrm{m}$ |
| $k$ | ধ্রুবক, মান $9\times10^9$ | $\mathrm{N\,m^2/C^2}$ |

::: steps $k$-এর একক কীভাবে এলো
1. **$k$-কে একা করো:** $F = k\dfrac{q_1q_2}{r^2}$ থেকে $k = \dfrac{F\,r^2}{q_1q_2}$।
2. **একক বসাও:** $F$-এর একক $\mathrm{N}$, $r^2$-এর একক $\mathrm{m^2}$, আর $q_1q_2$-এর একক $\mathrm{C\times C = C^2}$।
3. **ফল:** $k$-এর একক $\mathrm{N\,m^2/C^2}$। এই একক থাকলে তবেই চার্জ কুলম্বে আর দূরত্ব মিটারে বসালে বল নিউটনে আসে।
:::

::: warn দুই পাশে বল সমান
ছোট চার্জটি "কম বল" আর বড় চার্জটি "বেশি বল" অনুভব করে — এটি ভুল ধারণা। $F$-এর সূত্রে $q_1q_2$ গুণফল একটিই, তাই দুটি চার্জের উপর বলের মান **সমান**, দিক **বিপরীত** (নিউটনের তৃতীয় সূত্র)।
:::

::: fig চিত্র: চার্জ অসমান হলেও দুটির উপর বল সমান
<svg viewBox="0 0 520 126" width="520" class="anim">
<line x1="207" y1="60" x2="313" y2="60" class="thin dash "/>
<circle cx="190" cy="60" r="24" class="fillR sR "/>
<text x="190" y="65" class="num b " text-anchor="middle">+1 C</text>
<circle cx="330" cy="60" r="24" class="fillR sR "/>
<text x="330" y="65" class="num b " text-anchor="middle">+4 C</text>
<line x1="164" y1="60" x2="94" y2="60" class="thick arrow hl s1"/>
<line x1="356" y1="60" x2="426" y2="60" class="thick arrow hl s1"/>
<text x="129" y="48" class="lbl s1" text-anchor="middle">F</text>
<text x="391" y="48" class="lbl s1" text-anchor="middle">F</text>
<text x="129" y="86" class="bn small s1" text-anchor="middle">+4 C-এর ঠেলা</text>
<text x="391" y="86" class="bn small s1" text-anchor="middle">+1 C-এর ঠেলা</text>
<text x="260" y="116" class="bn s2" text-anchor="middle">চার্জ অসমান, তবু দুই পাশের বল সমান ও বিপরীতমুখী</text>
</svg>
:::

### এক কুলম্ব কতটুকু চার্জ?

::: formula কুলম্ব (Coulomb, C)
চার্জের একক কুলম্ব। এক সেকেন্ড ধরে এক অ্যাম্পিয়ার কারেন্ট প্রবাহিত হলে মোট যে পরিমাণ চার্জ প্রবাহিত হয়, তা-ই এক কুলম্ব।

$$1\,\mathrm{C} = 1\,\mathrm{A} \times 1\,\mathrm{s}$$
:::

চার্জের প্রবাহই বৈদ্যুতিক প্রবাহ বা কারেন্ট, আর তার একক অ্যাম্পিয়ার ($\mathrm{A}$)। এ নিয়ে পরের অধ্যায়ে বিস্তারিত পড়বে।

::: fig চিত্র: এক কুলম্বের সংজ্ঞা
<svg viewBox="0 0 520 204" width="520" class="anim">
<rect x="70" y="62" width="380" height="56" rx="6" class="fillN sN"/>
<ellipse cx="70" cy="90" rx="10" ry="28" class="fillN sN"/>
<ellipse cx="260" cy="90" rx="10" ry="28" class="fillB sB"/>
<g>
<animateTransform attributeName="transform" type="translate" from="0 0" to="85 0" dur="3s" repeatCount="indefinite"/>
<circle cx="90" cy="79" r="9" class="fillA sA"/>
<text x="90" y="84" class="num" text-anchor="middle">−</text>
<circle cx="175" cy="79" r="9" class="fillA sA"/>
<text x="175" y="84" class="num" text-anchor="middle">−</text>
<circle cx="260" cy="79" r="9" class="fillA sA"/>
<text x="260" y="84" class="num" text-anchor="middle">−</text>
<circle cx="345" cy="79" r="9" class="fillA sA"/>
<text x="345" y="84" class="num" text-anchor="middle">−</text>
<circle cx="132" cy="103" r="9" class="fillA sA"/>
<text x="132" y="108" class="num" text-anchor="middle">−</text>
<circle cx="217" cy="103" r="9" class="fillA sA"/>
<text x="217" y="108" class="num" text-anchor="middle">−</text>
<circle cx="302" cy="103" r="9" class="fillA sA"/>
<text x="302" y="108" class="num" text-anchor="middle">−</text>
</g>
<g class="s1">
<line x1="200" y1="140" x2="100" y2="140" class="thick arrow aux "/>
<text x="212" y="145" class="bn small " text-anchor="start">কারেন্ট 1 A (ইলেকট্রন চলে উল্টো দিকে)</text>
</g>
<line x1="260" y1="62" x2="260" y2="44" class="lead s2"/>
<text x="260" y="38" class="bn s2" text-anchor="middle">তারের এই প্রস্থচ্ছেদ দিয়ে 1 সেকেন্ডে যত চার্জ যায় = 1 C</text>
<rect x="110" y="162" width="300" height="32" rx="8" class="fillY sG s3"/>
<text x="260" y="183" class="num b s3" text-anchor="middle">1 C = 1 A × 1 s</text>
</svg>
:::

কুলম্বকে আরও ভালো করে বোঝা যায় ইলেকট্রন ও প্রোটনের চার্জ দিয়ে।

::: cards প্রকৃতির নিজস্ব চার্জ
- **ইলেকট্রনের চার্জ**
  $-1.6\times10^{-19}\,\mathrm{C}$
- **প্রোটনের চার্জ**
  $+1.6\times10^{-19}\,\mathrm{C}$
- **1 C মানে কত ইলেকট্রন?**
  $\dfrac{1}{1.6\times10^{-19}} = 6.25\times10^{18}$ সংখ্যক ইলেকট্রনের চার্জের সমান
:::

অর্থাৎ $1\,\mathrm{C}$ বিশাল পরিমাণ চার্জ। তাই ছোট চার্জের হিসাবে প্রায়ই মাইক্রোকুলম্ব ব্যবহার করা হয়: $1\,\mathrm{\mu C} = 10^{-6}\,\mathrm{C}$।

### বলের চিহ্ন কী বলে?

চার্জ দুটি **চিহ্নসহ** সূত্রে বসালে $F$-এর চিহ্ন দেখেই বোঝা যায় বলটি আকর্ষণ নাকি বিকর্ষণ।

::: tree F-এর চিহ্ন দেখে বলের ধরন
- **কুলম্বের বল $F$** — চিহ্ন ঠিক করে $q_1q_2$ গুণফল
  - **$F$ পজিটিভ: বিকর্ষণ** — চার্জ দুটি একই চিহ্নের
    - **$(+)\times(+) = (+)$**
    - **$(-)\times(-) = (+)$**
  - **$F$ নেগেটিভ: আকর্ষণ** — চার্জ দুটি বিপরীত চিহ্নের
    - **$(+)\times(-) = (-)$**
    - **$(-)\times(+) = (-)$**
:::

::: fig চিত্র ১০.০৯ অবলম্বনে: দুটি চার্জের মধ্যকার বল $F$ — সমচার্জে তীর বাইরের দিকে, বিপরীত চার্জে ভেতরের দিকে
<svg viewBox="0 0 520 242" width="520" class="anim">
<line x1="180" y1="18" x2="180" y2="30" class="thin s1"/>
<line x1="340" y1="18" x2="340" y2="30" class="thin s1"/>
<line x1="182" y1="24" x2="338" y2="24" class="thin arrow2 s1"/>
<text x="260.0" y="17" class="lbl s1" text-anchor="middle">r</text>
<text x="6" y="77" class="bn small s2" text-anchor="start">দুটিই পজিটিভ</text>
<line x1="197" y1="72" x2="323" y2="72" class="thin dash s2"/>
<circle cx="180" cy="72" r="17" class="fillR sR s2"/>
<text x="180" y="77" class="num b s2" text-anchor="middle">+</text>
<circle cx="340" cy="72" r="17" class="fillR sR s2"/>
<text x="340" y="77" class="num b s2" text-anchor="middle">+</text>
<line x1="161" y1="72" x2="117" y2="72" class="thick arrow hl s3"/>
<line x1="359" y1="72" x2="403" y2="72" class="thick arrow hl s3"/>
<text x="139" y="63" class="lbl s3" text-anchor="middle">F</text>
<text x="381" y="63" class="lbl s3" text-anchor="middle">F</text>
<rect x="430" y="57" width="84" height="30" rx="7" class="fillB sB s3"/>
<text x="472" y="77" class="bn b s3" text-anchor="middle">বিকর্ষণ</text>
<text x="6" y="139" class="bn small s4" text-anchor="start">দুটিই নেগেটিভ</text>
<line x1="197" y1="134" x2="323" y2="134" class="thin dash s4"/>
<circle cx="180" cy="134" r="17" class="fillA sA s4"/>
<text x="180" y="139" class="num b s4" text-anchor="middle">−</text>
<circle cx="340" cy="134" r="17" class="fillA sA s4"/>
<text x="340" y="139" class="num b s4" text-anchor="middle">−</text>
<line x1="161" y1="134" x2="117" y2="134" class="thick arrow hl s5"/>
<line x1="359" y1="134" x2="403" y2="134" class="thick arrow hl s5"/>
<text x="139" y="125" class="lbl s5" text-anchor="middle">F</text>
<text x="381" y="125" class="lbl s5" text-anchor="middle">F</text>
<rect x="430" y="119" width="84" height="30" rx="7" class="fillB sB s5"/>
<text x="472" y="139" class="bn b s5" text-anchor="middle">বিকর্ষণ</text>
<text x="6" y="201" class="bn small s6" text-anchor="start">একটি +, একটি −</text>
<line x1="197" y1="196" x2="323" y2="196" class="thin dash s6"/>
<circle cx="180" cy="196" r="17" class="fillR sR s6"/>
<text x="180" y="201" class="num b s6" text-anchor="middle">+</text>
<circle cx="340" cy="196" r="17" class="fillA sA s6"/>
<text x="340" y="201" class="num b s6" text-anchor="middle">−</text>
<line x1="199" y1="196" x2="243" y2="196" class="thick arrow hl s7"/>
<line x1="321" y1="196" x2="277" y2="196" class="thick arrow hl s7"/>
<text x="221" y="187" class="lbl s7" text-anchor="middle">F</text>
<text x="299" y="187" class="lbl s7" text-anchor="middle">F</text>
<rect x="430" y="181" width="84" height="30" rx="7" class="fillC sC s7"/>
<text x="472" y="201" class="bn b s7" text-anchor="middle">আকর্ষণ</text>
<text x="180" y="232" class="lbl " text-anchor="middle">q<tspan dy="4" font-size="11">1</tspan></text>
<text x="340" y="232" class="lbl " text-anchor="middle">q<tspan dy="4" font-size="11">2</tspan></text>
</svg>
:::

::: warn নেগেটিভ বল মানে "কম বল" নয়
$F=-6\,\mathrm{N}$ এবং $F=+6\,\mathrm{N}$ — দুই ক্ষেত্রেই বলের মান $6\,\mathrm{N}$। ঋণচিহ্ন শুধু জানায় যে চার্জ দুটি পরস্পরকে **টানছে**; এটি "বাম দিক" বা "শূন্যের চেয়ে ছোট বল" বোঝায় না।
:::

### চার্জ বা দূরত্ব বদলালে বল কত গুণ হয়?

সূত্রে চার্জ আছে উপরে, আর দূরত্ব আছে নিচে, তা-ও আবার বর্গ হয়ে। তাই চার্জ বাড়লে বল বাড়ে, কিন্তু দূরত্ব বাড়লে বল কমে খুব দ্রুত।

::: fig চিত্র: দূরত্ব দ্বিগুণ বা তিনগুণ হলে বলের তীর কত ছোট হয় (ডান দিকের চার্জের উপর বল দেখানো হয়েছে)
<svg viewBox="0 0 520 216" width="520" class="anim">
<line x1="120" y1="40" x2="184" y2="40" class="thin dash s1"/>
<circle cx="120" cy="40" r="13" class="fillR sR s1"/>
<text x="120" y="45" class="num b s1" text-anchor="middle">+</text>
<circle cx="184" cy="40" r="13" class="fillR sR s1"/>
<text x="184" y="45" class="num b s1" text-anchor="middle">+</text>
<line x1="199" y1="40" x2="379.0" y2="40" class="thick arrow hl s1"/>
<line x1="120" y1="68" x2="120" y2="80" class="thin s1"/>
<line x1="184" y1="68" x2="184" y2="80" class="thin s1"/>
<line x1="122" y1="74" x2="182" y2="74" class="thin arrow2 s1"/>
<text x="152.0" y="67" class="lbl s1" text-anchor="middle">r</text>
<text x="434" y="45" class="bn b s1" text-anchor="start">বল = F</text>
<line x1="120" y1="106" x2="248" y2="106" class="thin dash s2"/>
<circle cx="120" cy="106" r="13" class="fillR sR s2"/>
<text x="120" y="111" class="num b s2" text-anchor="middle">+</text>
<circle cx="248" cy="106" r="13" class="fillR sR s2"/>
<text x="248" y="111" class="num b s2" text-anchor="middle">+</text>
<line x1="263" y1="106" x2="308.0" y2="106" class="thick arrow hl s2"/>
<line x1="120" y1="134" x2="120" y2="146" class="thin s2"/>
<line x1="248" y1="134" x2="248" y2="146" class="thin s2"/>
<line x1="122" y1="140" x2="246" y2="140" class="thin arrow2 s2"/>
<text x="184.0" y="133" class="lbl s2" text-anchor="middle">2r</text>
<text x="434" y="111" class="bn b s2" text-anchor="start">বল = F/4</text>
<line x1="120" y1="172" x2="312" y2="172" class="thin dash s3"/>
<circle cx="120" cy="172" r="13" class="fillR sR s3"/>
<text x="120" y="177" class="num b s3" text-anchor="middle">+</text>
<circle cx="312" cy="172" r="13" class="fillR sR s3"/>
<text x="312" y="177" class="num b s3" text-anchor="middle">+</text>
<line x1="327" y1="172" x2="347.0" y2="172" class="thick arrow hl s3"/>
<line x1="120" y1="200" x2="120" y2="212" class="thin s3"/>
<line x1="312" y1="200" x2="312" y2="212" class="thin s3"/>
<line x1="122" y1="206" x2="310" y2="206" class="thin arrow2 s3"/>
<text x="216.0" y="199" class="lbl s3" text-anchor="middle">3r</text>
<text x="434" y="177" class="bn b s3" text-anchor="start">বল = F/9</text>
</svg>
:::

| কী বদলাল | নতুন বল |
|:---|:---:|
| একটি চার্জ দ্বিগুণ | $2$ গুণ |
| দুটি চার্জই দ্বিগুণ | $2\times2 = 4$ গুণ |
| দূরত্ব দ্বিগুণ | $\dfrac{1}{2^2} = \dfrac14$ গুণ |
| দূরত্ব তিনগুণ | $\dfrac{1}{3^2} = \dfrac19$ গুণ |
| দূরত্ব অর্ধেক | $\dfrac{1}{(1/2)^2} = 4$ গুণ |
| দুটি চার্জ ও দূরত্ব সবই দ্বিগুণ | $\dfrac{4}{4} = 1$ গুণ (একই থাকে) |

এবার সংখ্যা দিয়ে লেখচিত্র আঁকি। ধরো, $q_1=q_2=1\,\mathrm{\mu C}$। তাহলে $kq_1q_2 = 9\times10^{9}\times10^{-12} = 9\times10^{-3}\,\mathrm{N\,m^2}$, একে $r^2$ দিয়ে ভাগ করলেই বল।

| $r$ (cm) | $10$ | $20$ | $30$ | $40$ |
|:---:|:---:|:---:|:---:|:---:|
| $r$ (m) | $0.10$ | $0.20$ | $0.30$ | $0.40$ |
| $F$ (N) | $0.9$ | $0.225$ | $0.1$ | $0.056$ |

::: fig চিত্র: দূরত্বের সাথে বৈদ্যুতিক বলের লেখচিত্র ($q_1=q_2=1\,\mathrm{\mu C}$)
<svg viewBox="0 0 520 308" width="480" class="anim">
<line x1="150" y1="40" x2="150" y2="260" class="grid "/>
<line x1="230" y1="40" x2="230" y2="260" class="grid "/>
<line x1="310" y1="40" x2="310" y2="260" class="grid "/>
<line x1="390" y1="40" x2="390" y2="260" class="grid "/>
<line x1="70" y1="216.0" x2="470" y2="216.0" class="grid "/>
<line x1="70" y1="172.0" x2="470" y2="172.0" class="grid "/>
<line x1="70" y1="128.0" x2="470" y2="128.0" class="grid "/>
<line x1="70" y1="84.0" x2="470" y2="84.0" class="grid "/>
<line x1="70" y1="40.0" x2="470" y2="40.0" class="grid "/>
<line x1="70" y1="260" x2="486" y2="260" class="axis arrow "/>
<line x1="70" y1="260" x2="70" y2="22" class="axis arrow "/>
<text x="70" y="278" class="num small " text-anchor="middle">0</text>
<text x="150" y="278" class="num small " text-anchor="middle">10</text>
<text x="230" y="278" class="num small " text-anchor="middle">20</text>
<text x="310" y="278" class="num small " text-anchor="middle">30</text>
<text x="390" y="278" class="num small " text-anchor="middle">40</text>
<text x="62" y="220.0" class="num small " text-anchor="end">0.2</text>
<text x="62" y="176.0" class="num small " text-anchor="end">0.4</text>
<text x="62" y="132.0" class="num small " text-anchor="end">0.6</text>
<text x="62" y="88.0" class="num small " text-anchor="end">0.8</text>
<text x="62" y="44.0" class="num small " text-anchor="end">1.0</text>
<text x="275" y="300" class="bn " text-anchor="middle">দূরত্ব r (cm)</text>
<text x="82" y="24" class="bn " text-anchor="start">বল F (N)</text>
<path d="M 146.8 45.2 L 150.0 62.0 L 153.2 76.9 L 156.4 90.2 L 159.6 102.2 L 162.8 112.9 L 166.0 122.5 L 169.2 131.2 L 172.4 139.2 L 175.6 146.4 L 178.8 152.9 L 182.0 159.0 L 185.2 164.5 L 188.4 169.6 L 191.6 174.3 L 194.8 178.6 L 198.0 182.7 L 201.2 186.4 L 204.4 189.8 L 207.6 193.1 L 210.8 196.1 L 214.0 198.9 L 217.2 201.5 L 220.4 204.0 L 223.6 206.3 L 226.8 208.5 L 230.0 210.5 L 233.2 212.4 L 236.4 214.2 L 239.6 215.9 L 242.8 217.6 L 246.0 219.1 L 249.2 220.5 L 252.4 221.9 L 255.6 223.2 L 258.8 224.4 L 262.0 225.6 L 265.2 226.7 L 268.4 227.8 L 271.6 228.8 L 274.8 229.8 L 278.0 230.7 L 281.2 231.6 L 284.4 232.4 L 287.6 233.2 L 290.8 234.0 L 294.0 234.7 L 297.2 235.5 L 300.4 236.1 L 303.6 236.8 L 306.8 237.4 L 310.0 238.0 L 313.2 238.6 L 316.4 239.1 L 319.6 239.7 L 322.8 240.2 L 326.0 240.7 L 329.2 241.1 L 332.4 241.6 L 335.6 242.0 L 338.8 242.5 L 342.0 242.9 L 345.2 243.3 L 348.4 243.7 L 351.6 244.0 L 354.8 244.4 L 358.0 244.7 L 361.2 245.1 L 364.4 245.4 L 367.6 245.7 L 370.8 246.0 L 374.0 246.3 L 377.2 246.6 L 380.4 246.8 L 383.6 247.1 L 386.8 247.4 L 390.0 247.6 L 393.2 247.9 L 396.4 248.1 L 399.6 248.3 L 402.8 248.6 L 406.0 248.8 L 409.2 249.0 L 412.4 249.2 L 415.6 249.4 L 418.8 249.6 L 422.0 249.8 L 425.2 250.0 L 428.4 250.1 L 431.6 250.3 L 434.8 250.5 L 438.0 250.6 L 441.2 250.8 L 444.4 251.0 L 447.6 251.1 L 450.8 251.3 L 454.0 251.4 L 457.2 251.5 L 460.4 251.7 L 463.6 251.8" pathLength="1" class="draw s5 thick aux"/>
<line x1="70" y1="62.0" x2="150" y2="62.0" class="thin dash s1"/>
<circle cx="150" cy="62.0" r="4.5" class="fillRed nostroke s1"/>
<text x="160" y="54.0" class="bn small s1" text-anchor="start">10 cm, 0.9 N</text>
<line x1="70" y1="210.5" x2="230" y2="210.5" class="thin dash s2"/>
<circle cx="230" cy="210.5" r="4.5" class="fillRed nostroke s2"/>
<text x="240" y="202.5" class="bn small s2" text-anchor="start">20 cm, 0.225 N (চার ভাগের এক ভাগ)</text>
<circle cx="310" cy="238.0" r="4.5" class="fillRed nostroke s3"/>
<text x="320" y="230.0" class="bn small s3" text-anchor="start">30 cm, 0.1 N (নয় ভাগের এক ভাগ)</text>
<circle cx="390" cy="247.6" r="4.5" class="fillRed nostroke s4"/>
</svg>
:::

লেখচিত্রটি সরলরেখা নয়, বাঁকা। চার্জ কাছাকাছি থাকলে রেখা খুব খাড়া, আর দূরে গেলে বল শূন্যের কাছাকাছি নেমে আসে, তবে একেবারে শূন্য হয় না।

::: tip এক লাইনে "কত গুণ" বের করার কৌশল
$$\frac{F_2}{F_1} = \frac{\text{চার্জের গুণফল যত গুণ হলো}}{(\text{দূরত্ব যত গুণ হলো})^2}$$
$k$ বা আসল চার্জের মান জানার দরকারই নেই।
:::
