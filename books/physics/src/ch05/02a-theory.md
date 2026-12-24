## ৫.২ তরলের ভেতর চাপ, আর্কিমিডিসের নীতি ও প্লবতা

এই অংশে পাঠ্যবইয়ের ৫.৩, ৫.৩.১ ও ৫.৩.২ অনুচ্ছেদ (পৃষ্ঠা ১৩৪-১৪০) আলোচনা করা হয়েছে। মূল সূত্র মাত্র দুটি: তরলের গভীরে চাপ $P=h\rho g$, আর ডোবানো বস্তুর উপর ঊর্ধ্বমুখী বল $F=Ah\rho g$। দ্বিতীয়টি প্রথমটি থেকেই বের হয়।

### তরলের ভেতর চাপ (Pressure in Liquids)

::: concept মাথার উপর পানির বোঝা
একটার উপর একটা বই রেখে হাতে ধরো। বই যত বেশি, হাতে চাপ তত বেশি। পানির নিচে ডুব দিলেও তা-ই হয়: তোমার উপরে যে পানিটুকু আছে, তার ওজনটাই তোমার উপর চাপ দেয়। যত গভীরে যাবে, উপরের পানির স্তম্ভ তত লম্বা, তাই চাপও তত বেশি।
:::

**বায়ুর চাপ টের পাই না কেন?** আমাদের উপরে বিশাল বায়ুমণ্ডল আছে, সেটিও চাপ দেয়। কিন্তু শরীরের ভেতর থেকেও বাইরের দিকে সমান চাপ কাজ করে। দুই চাপ সমান বলে আমরা আলাদা করে কিছু অনুভব করি না।

::: fig চিত্র: বাইরের বায়ুচাপ ও শরীরের ভেতরের চাপ সমান, তাই আমরা চাপ টের পাই না
<svg viewBox="0 0 540 225" width="440" class="anim">
<ellipse cx="270" cy="110" rx="52" ry="72" class="fillN sN"/>
<text x="270" y="106" class="bn" text-anchor="middle">শরীরের</text>
<text x="270" y="124" class="bn" text-anchor="middle">ভেতর</text>
<line x1="354.997" y1="150.564" x2="322.661" y2="139.467" class="aux arrow s1"/>
<line x1="297.716" y1="129.134" x2="314.346" y2="136.022" class="hl arrow s2"/>
<line x1="305.207" y1="207.931" x2="291.813" y2="181.139" class="aux arrow s1"/>
<line x1="279.95" y1="152.498" x2="288.369" y2="172.824" class="hl arrow s2"/>
<line x1="234.793" y1="207.931" x2="248.187" y2="181.139" class="aux arrow s1"/>
<line x1="260.05" y1="152.498" x2="251.631" y2="172.824" class="hl arrow s2"/>
<line x1="185.003" y1="150.564" x2="217.339" y2="139.467" class="aux arrow s1"/>
<line x1="242.284" y1="129.134" x2="225.654" y2="136.022" class="hl arrow s2"/>
<line x1="185.003" y1="69.4356" x2="217.339" y2="80.5334" class="aux arrow s1"/>
<line x1="242.284" y1="90.8658" x2="225.654" y2="83.9775" class="hl arrow s2"/>
<line x1="234.793" y1="12.0688" x2="248.187" y2="38.8613" class="aux arrow s1"/>
<line x1="260.05" y1="67.5015" x2="251.631" y2="47.1762" class="hl arrow s2"/>
<line x1="305.207" y1="12.0688" x2="291.813" y2="38.8613" class="aux arrow s1"/>
<line x1="279.95" y1="67.5015" x2="288.369" y2="47.1762" class="hl arrow s2"/>
<line x1="354.997" y1="69.4356" x2="322.661" y2="80.5334" class="aux arrow s1"/>
<line x1="297.716" y1="90.8658" x2="314.346" y2="83.9775" class="hl arrow s2"/>
<text x="118" y="72" class="bn tA s1" text-anchor="end">বাইরে থেকে</text>
<text x="118" y="90" class="bn tA s1" text-anchor="end">বায়ুর চাপ</text>
<line x1="122" y1="78" x2="182" y2="72" class="lead s1"/>
<text x="420" y="142" class="bn tB s2" text-anchor="start">ভেতর থেকে</text>
<text x="420" y="160" class="bn tB s2" text-anchor="start">সমান চাপ</text>
<line x1="416" y1="146" x2="309" y2="134" class="lead s2"/>
</svg>
:::

#### কাল্পনিক স্তম্ভ দিয়ে চাপের হিসাব

তরলের $h$ গভীরতায় চাপ জানতে চাই। সেখানে $A$ ক্ষেত্রফলের একটি অনুভূমিক পৃষ্ঠ কল্পনা করো। এর ঠিক উপরে তরলের একটি খাড়া স্তম্ভ দাঁড়িয়ে আছে; স্তম্ভটির ওজনই $A$ পৃষ্ঠে বল দেয়।

::: fig চিত্র ৫.০২ অবলম্বনে: $h$ উচ্চতার তরল স্তম্ভের ওজন নিচের $A$ পৃষ্ঠে চাপ দেয়
<svg viewBox="0 0 540 295" width="500" class="anim">
<rect x="200" y="90" width="160" height="180" rx="0" class="fillA nostroke"/>
<ellipse cx="280" cy="270" rx="80" ry="14" class="fillA sG"/>
<rect x="201" y="255" width="158" height="14" rx="0" class="fillA nostroke"/>
<ellipse cx="280" cy="90" rx="80" ry="14" class="fillA sA"/>
<line x1="200" y1="40" x2="200" y2="270" class="thick sG"/>
<line x1="360" y1="40" x2="360" y2="270" class="thick sG"/>
<ellipse cx="280" cy="40" rx="86" ry="14" class="thick sG"/>
<rect x="245" y="90" width="60" height="115" rx="0" class="nostroke s2" style="fill:#7fb8ea"/>
<ellipse cx="275" cy="205" rx="30" ry="8" class="sB fillB s1"/>
<ellipse cx="275" cy="90" rx="30" ry="6" class="sA s2" style="fill:#a9d0f2"/>
<line x1="245" y1="90" x2="245" y2="205" class="sA s2"/>
<line x1="305" y1="90" x2="305" y2="205" class="sA s2"/>
<text x="275" y="209" class="lbl small s1" text-anchor="middle">A</text>
<line x1="328" y1="90" x2="328" y2="205" class="hl arrow2 s3"/>
<text x="343" y="152" class="lbl tB s3" text-anchor="middle">h</text>
<line x1="306" y1="205" x2="336" y2="205" class="thin hl s3"/>
<line x1="275" y1="214" x2="275" y2="252" class="sR thick arrow s4"/>
<text x="168" y="72" class="bn" text-anchor="end">তরলের পৃষ্ঠ</text>
<line x1="172" y1="68" x2="215" y2="90" class="lead"/>
<text x="168" y="136" class="bn tA s2" text-anchor="end">কাল্পনিক তরল স্তম্ভ</text>
<text x="168" y="154" class="bn tA small s2" text-anchor="end">(আয়তন Ah)</text>
<line x1="172" y1="132" x2="250" y2="132" class="lead s2"/>
<text x="168" y="212" class="bn tB s1" text-anchor="end">A ক্ষেত্রফলের পৃষ্ঠ</text>
<line x1="172" y1="207" x2="247" y2="206" class="lead s1"/>
<text x="392" y="120" class="bn" text-anchor="start">তরলের ঘনত্ব ρ</text>
<line x1="388" y1="116" x2="348" y2="116" class="lead"/>
<text x="392" y="232" class="bn tR s4" text-anchor="start">স্তম্ভের ওজন</text>
<text x="392" y="250" class="num tR s4" text-anchor="start">F = Ahρg</text>
<line x1="388" y1="234" x2="279" y2="234" class="lead s4"/>
</svg>
:::

::: steps প্রতিপাদন: $P=h\rho g$
1. **স্তম্ভের আয়তন:** ভূমির ক্ষেত্রফল $A$ ও উচ্চতা $h$, তাই আয়তন $V=Ah$।
2. **স্তম্ভের ভর:** ভর = আয়তন × ঘনত্ব, তাই $m=Ah\rho$।
3. **স্তম্ভের ওজন বা বল:** $F=mg=(Ah\rho)g$।
4. **চাপ:** $P=\dfrac{F}{A}=\dfrac{Ah\rho g}{A}=h\rho g$। উপরে-নিচে $A$ কাটা যায়।
:::

::: formula তরলের ভেতর চাপ
$$P = h\rho g$$

| প্রতীক | অর্থ | একক (SI) |
|---|---|---|
| $P$ | তরলের জন্য $h$ গভীরতায় চাপ | $\mathrm{Pa}$ বা $\mathrm{N\,m^{-2}}$ |
| $h$ | তরলের মুক্ত পৃষ্ঠ থেকে গভীরতা | $\mathrm{m}$ |
| $\rho$ | তরলের ঘনত্ব | $\mathrm{kg\,m^{-3}}$ |
| $g$ | মাধ্যাকর্ষণজনিত ত্বরণ, $9.8$ | $\mathrm{m\,s^{-2}}$ বা $\mathrm{N\,kg^{-1}}$ |
:::

::: cards সূত্রটি কী বলে
- **গভীরতা বাড়লে চাপ বাড়ে**
  $P\propto h$ (একই তরলে)। গভীরতা দ্বিগুণ হলে চাপও দ্বিগুণ।
- **তরলের ঘনত্ব বেশি হলে চাপ বেশি**
  $P\propto\rho$ (একই গভীরতায়)। তাই পানির চেয়ে পারদে চাপ বেশি।
- **ক্ষেত্রফল লাগে না**
  সূত্রে $A$ নেই। পাত্র সরু না চওড়া, তাতে নির্দিষ্ট গভীরতার চাপ বদলায় না।
- **চাপ সব দিকে**
  তরলের কোনো বিন্দুতে চাপ শুধু নিচের দিকে নয়, সব দিকে সমানভাবে কাজ করে।
:::

::: fig চিত্র: তরলের কোনো বিন্দুতে চাপ সব দিকে সমান; গভীরতা বাড়লে সব দিকের চাপই বাড়ে
<svg viewBox="0 0 500 292" width="430" class="anim">
<rect x="90" y="35" width="210" height="245" rx="0" class="fillA nostroke"/>
<line x1="90" y1="35" x2="300" y2="35" class="sA"/>
<path d="M90 15 V280 H300 V15" class="thick sG"/>
<line x1="225" y1="100" x2="203" y2="100" class="aux arrow s1"/>
<line x1="216.213" y1="121.213" x2="200.657" y2="105.657" class="aux arrow s1"/>
<line x1="195" y1="130" x2="195" y2="108" class="aux arrow s1"/>
<line x1="173.787" y1="121.213" x2="189.343" y2="105.657" class="aux arrow s1"/>
<line x1="165" y1="100" x2="187" y2="100" class="aux arrow s1"/>
<line x1="173.787" y1="78.7868" x2="189.343" y2="94.3431" class="aux arrow s1"/>
<line x1="195" y1="70" x2="195" y2="92" class="aux arrow s1"/>
<line x1="216.213" y1="78.7868" x2="200.657" y2="94.3431" class="aux arrow s1"/>
<circle cx="195" cy="100" r="4" class="fillRed nostroke s1"/>
<text x="330" y="105" class="bn s1" text-anchor="start">কম গভীর: চাপ কম</text>
<line x1="326" y1="100" x2="228" y2="100" class="lead s1"/>
<line x1="257" y1="208" x2="203" y2="208" class="aux arrow s2"/>
<line x1="238.841" y1="251.841" x2="200.657" y2="213.657" class="aux arrow s2"/>
<line x1="195" y1="270" x2="195" y2="216" class="aux arrow s2"/>
<line x1="151.159" y1="251.841" x2="189.343" y2="213.657" class="aux arrow s2"/>
<line x1="133" y1="208" x2="187" y2="208" class="aux arrow s2"/>
<line x1="151.159" y1="164.159" x2="189.343" y2="202.343" class="aux arrow s2"/>
<line x1="195" y1="146" x2="195" y2="200" class="aux arrow s2"/>
<line x1="238.841" y1="164.159" x2="200.657" y2="202.343" class="aux arrow s2"/>
<circle cx="195" cy="208" r="4" class="fillRed nostroke s2"/>
<text x="330" y="213" class="bn s2" text-anchor="start">বেশি গভীর: চাপ বেশি</text>
<line x1="326" y1="208" x2="260" y2="208" class="lead s2"/>
<text x="80" y="40" class="bn small" text-anchor="end">তরলের পৃষ্ঠ</text>
</svg>
:::

::: warn $h$ মানে গভীরতা, উচ্চতা নয়
$h$ সব সময় তরলের **উপরের পৃষ্ঠ থেকে নিচের দিকে** মাপবে, পাত্রের তলা থেকে নয়। আবার $P=h\rho g$ শুধু তরলের দেওয়া চাপ। বিন্দুটির উপর মোট চাপ চাইলে বায়ুর চাপও যোগ করতে হয়।
:::

### প্রতি 10 মিটারে প্রায় 1 atm

ভূপৃষ্ঠে বায়ুমণ্ডলের চাপকে $1\,\mathrm{atm}$ বলে।

::: formula বায়ুমণ্ডলীয় চাপের একক
$$1\,\mathrm{atm} = 101325\,\mathrm{Pa}$$
পানিতে প্রায় প্রতি $10\,\mathrm{m}$ গভীরতায় চাপ $1\,\mathrm{atm}$ করে বাড়ে।
:::

যাচাই করে দেখো: $10\,\mathrm{m}$ পানির চাপ $=10\times1000\times9.8=98{,}000\,\mathrm{Pa}$, যা $101325\,\mathrm{Pa}$-এর খুব কাছাকাছি। তাই মিটারে গভীরতাকে $10$ দিয়ে ভাগ করলেই atm এককে পানির চাপ মোটামুটি পাওয়া যায়।

#### তরল সংকুচিত হয় না, গ্যাস হয়

চাপ দিয়ে গ্যাসকে ছোট জায়গায় ঠেসে ঘনত্ব বাড়ানো যায়। তরলকে সেভাবে সংকুচিত করা যায় না, কঠিনকে তো নয়ই। এ কারণে সমুদ্রের উপরে ও গভীরে পানির ঘনত্ব প্রায় একই থাকে। $\rho$ ও $g$ না বদলালে $P=h\rho g$ অনুযায়ী চাপ গভীরতার সাথে **সমান হারে** বাড়ে।

::: fig চিত্র: একই রকম চাপে গ্যাস সংকুচিত হয়, তরল প্রায় হয় না
<svg viewBox="0 0 560 256" width="500" class="anim">
<rect x="30" y="82" width="80" height="118" rx="0" class="fillW nostroke"/>
<path d="M30 50 V200 H110 V50" class="thick sG"/>
<rect x="31" y="72" width="78" height="10" rx="0" class="fillGray sG"/>
<line x1="70" y1="72" x2="70" y2="48" class="sG thick"/>
<circle cx="38.7" cy="94.8" r="4" class="fillGold nostroke"/>
<circle cx="59.5" cy="95.1" r="4" class="fillGold nostroke"/>
<circle cx="77.9" cy="96.3" r="4" class="fillGold nostroke"/>
<circle cx="102.0" cy="98.2" r="4" class="fillGold nostroke"/>
<circle cx="41.3" cy="124.9" r="4" class="fillGold nostroke"/>
<circle cx="60.2" cy="125.2" r="4" class="fillGold nostroke"/>
<circle cx="78.4" cy="124.4" r="4" class="fillGold nostroke"/>
<circle cx="98.6" cy="128.3" r="4" class="fillGold nostroke"/>
<circle cx="41.6" cy="157.2" r="4" class="fillGold nostroke"/>
<circle cx="61.4" cy="154.3" r="4" class="fillGold nostroke"/>
<circle cx="79.1" cy="156.4" r="4" class="fillGold nostroke"/>
<circle cx="101.1" cy="157.5" r="4" class="fillGold nostroke"/>
<circle cx="41.8" cy="183.3" r="4" class="fillGold nostroke"/>
<circle cx="60.5" cy="186.1" r="4" class="fillGold nostroke"/>
<circle cx="80.0" cy="183.7" r="4" class="fillGold nostroke"/>
<circle cx="99.9" cy="183.3" r="4" class="fillGold nostroke"/>
<rect x="155" y="145" width="80" height="55" rx="0" class="fillY nostroke s1"/>
<path d="M155 50 V200 H235 V50" class="thick sG s1"/>
<rect x="156" y="135" width="78" height="10" rx="0" class="fillGray sG s1"/>
<line x1="195" y1="135" x2="195" y2="123" class="sG thick s1"/>
<circle cx="167.1" cy="153.6" r="4" class="fillGold nostroke s1"/>
<circle cx="185.2" cy="150.9" r="4" class="fillGold nostroke s1"/>
<circle cx="207.0" cy="152.2" r="4" class="fillGold nostroke s1"/>
<circle cx="226.8" cy="153.5" r="4" class="fillGold nostroke s1"/>
<circle cx="165.0" cy="165.2" r="4" class="fillGold nostroke s1"/>
<circle cx="185.5" cy="165.3" r="4" class="fillGold nostroke s1"/>
<circle cx="203.4" cy="164.7" r="4" class="fillGold nostroke s1"/>
<circle cx="226.5" cy="163.4" r="4" class="fillGold nostroke s1"/>
<circle cx="162.8" cy="180.0" r="4" class="fillGold nostroke s1"/>
<circle cx="183.9" cy="179.5" r="4" class="fillGold nostroke s1"/>
<circle cx="204.9" cy="178.6" r="4" class="fillGold nostroke s1"/>
<circle cx="227.4" cy="177.9" r="4" class="fillGold nostroke s1"/>
<circle cx="164.6" cy="191.7" r="4" class="fillGold nostroke s1"/>
<circle cx="185.6" cy="192.1" r="4" class="fillGold nostroke s1"/>
<circle cx="204.3" cy="194.3" r="4" class="fillGold nostroke s1"/>
<circle cx="224.1" cy="193.4" r="4" class="fillGold nostroke s1"/>
<line x1="195" y1="83" x2="195" y2="121" class="sR thick arrow s1"/>
<rect x="320" y="92" width="80" height="108" rx="0" class="fillA nostroke"/>
<path d="M320 50 V200 H400 V50" class="thick sG"/>
<rect x="321" y="82" width="78" height="10" rx="0" class="fillGray sG"/>
<line x1="360" y1="82" x2="360" y2="58" class="sG thick"/>
<circle cx="328.0" cy="96.7" r="4" class="fillBlue nostroke"/>
<circle cx="338.6" cy="97.1" r="4" class="fillBlue nostroke"/>
<circle cx="354.2" cy="98.4" r="4" class="fillBlue nostroke"/>
<circle cx="365.8" cy="97.5" r="4" class="fillBlue nostroke"/>
<circle cx="379.0" cy="97.9" r="4" class="fillBlue nostroke"/>
<circle cx="391.9" cy="98.6" r="4" class="fillBlue nostroke"/>
<circle cx="327.9" cy="111.5" r="4" class="fillBlue nostroke"/>
<circle cx="340.8" cy="111.5" r="4" class="fillBlue nostroke"/>
<circle cx="351.8" cy="109.3" r="4" class="fillBlue nostroke"/>
<circle cx="368.2" cy="110.9" r="4" class="fillBlue nostroke"/>
<circle cx="379.7" cy="111.4" r="4" class="fillBlue nostroke"/>
<circle cx="393.7" cy="111.0" r="4" class="fillBlue nostroke"/>
<circle cx="326.0" cy="121.0" r="4" class="fillBlue nostroke"/>
<circle cx="339.8" cy="120.8" r="4" class="fillBlue nostroke"/>
<circle cx="353.0" cy="123.5" r="4" class="fillBlue nostroke"/>
<circle cx="366.1" cy="120.4" r="4" class="fillBlue nostroke"/>
<circle cx="378.5" cy="120.9" r="4" class="fillBlue nostroke"/>
<circle cx="394.2" cy="121.6" r="4" class="fillBlue nostroke"/>
<circle cx="326.0" cy="132.7" r="4" class="fillBlue nostroke"/>
<circle cx="341.5" cy="133.8" r="4" class="fillBlue nostroke"/>
<circle cx="352.4" cy="132.6" r="4" class="fillBlue nostroke"/>
<circle cx="365.2" cy="132.9" r="4" class="fillBlue nostroke"/>
<circle cx="380.6" cy="132.9" r="4" class="fillBlue nostroke"/>
<circle cx="391.9" cy="134.0" r="4" class="fillBlue nostroke"/>
<circle cx="325.9" cy="147.6" r="4" class="fillBlue nostroke"/>
<circle cx="338.8" cy="146.1" r="4" class="fillBlue nostroke"/>
<circle cx="354.2" cy="145.7" r="4" class="fillBlue nostroke"/>
<circle cx="368.2" cy="145.9" r="4" class="fillBlue nostroke"/>
<circle cx="379.2" cy="145.7" r="4" class="fillBlue nostroke"/>
<circle cx="391.9" cy="145.7" r="4" class="fillBlue nostroke"/>
<circle cx="325.9" cy="159.2" r="4" class="fillBlue nostroke"/>
<circle cx="341.1" cy="158.0" r="4" class="fillBlue nostroke"/>
<circle cx="351.8" cy="157.2" r="4" class="fillBlue nostroke"/>
<circle cx="365.8" cy="157.1" r="4" class="fillBlue nostroke"/>
<circle cx="379.1" cy="159.2" r="4" class="fillBlue nostroke"/>
<circle cx="392.2" cy="156.6" r="4" class="fillBlue nostroke"/>
<circle cx="328.0" cy="170.2" r="4" class="fillBlue nostroke"/>
<circle cx="341.6" cy="169.7" r="4" class="fillBlue nostroke"/>
<circle cx="354.6" cy="170.5" r="4" class="fillBlue nostroke"/>
<circle cx="367.6" cy="170.8" r="4" class="fillBlue nostroke"/>
<circle cx="380.0" cy="168.7" r="4" class="fillBlue nostroke"/>
<circle cx="392.4" cy="171.2" r="4" class="fillBlue nostroke"/>
<circle cx="327.9" cy="183.4" r="4" class="fillBlue nostroke"/>
<circle cx="339.5" cy="182.5" r="4" class="fillBlue nostroke"/>
<circle cx="354.3" cy="182.5" r="4" class="fillBlue nostroke"/>
<circle cx="367.7" cy="182.1" r="4" class="fillBlue nostroke"/>
<circle cx="380.5" cy="182.6" r="4" class="fillBlue nostroke"/>
<circle cx="392.6" cy="183.4" r="4" class="fillBlue nostroke"/>
<circle cx="328.1" cy="192.6" r="4" class="fillBlue nostroke"/>
<circle cx="341.5" cy="195.5" r="4" class="fillBlue nostroke"/>
<circle cx="353.9" cy="192.5" r="4" class="fillBlue nostroke"/>
<circle cx="367.9" cy="192.8" r="4" class="fillBlue nostroke"/>
<circle cx="381.5" cy="194.5" r="4" class="fillBlue nostroke"/>
<circle cx="391.9" cy="192.9" r="4" class="fillBlue nostroke"/>
<rect x="445" y="92" width="80" height="108" rx="0" class="fillA nostroke s2"/>
<path d="M445 50 V200 H525 V50" class="thick sG s2"/>
<rect x="446" y="82" width="78" height="10" rx="0" class="fillGray sG s2"/>
<line x1="485" y1="82" x2="485" y2="70" class="sG thick s2"/>
<circle cx="452.1" cy="98.2" r="4" class="fillBlue nostroke s2"/>
<circle cx="465.8" cy="99.4" r="4" class="fillBlue nostroke s2"/>
<circle cx="477.4" cy="96.4" r="4" class="fillBlue nostroke s2"/>
<circle cx="493.0" cy="96.4" r="4" class="fillBlue nostroke s2"/>
<circle cx="506.2" cy="96.8" r="4" class="fillBlue nostroke s2"/>
<circle cx="519.3" cy="98.9" r="4" class="fillBlue nostroke s2"/>
<circle cx="452.9" cy="110.2" r="4" class="fillBlue nostroke s2"/>
<circle cx="466.2" cy="109.0" r="4" class="fillBlue nostroke s2"/>
<circle cx="478.9" cy="109.5" r="4" class="fillBlue nostroke s2"/>
<circle cx="492.9" cy="110.9" r="4" class="fillBlue nostroke s2"/>
<circle cx="504.9" cy="110.1" r="4" class="fillBlue nostroke s2"/>
<circle cx="516.8" cy="108.5" r="4" class="fillBlue nostroke s2"/>
<circle cx="452.0" cy="122.0" r="4" class="fillBlue nostroke s2"/>
<circle cx="466.2" cy="122.3" r="4" class="fillBlue nostroke s2"/>
<circle cx="477.2" cy="121.6" r="4" class="fillBlue nostroke s2"/>
<circle cx="492.5" cy="122.1" r="4" class="fillBlue nostroke s2"/>
<circle cx="503.4" cy="123.1" r="4" class="fillBlue nostroke s2"/>
<circle cx="519.4" cy="120.7" r="4" class="fillBlue nostroke s2"/>
<circle cx="451.8" cy="133.6" r="4" class="fillBlue nostroke s2"/>
<circle cx="465.9" cy="133.4" r="4" class="fillBlue nostroke s2"/>
<circle cx="477.5" cy="134.0" r="4" class="fillBlue nostroke s2"/>
<circle cx="493.2" cy="132.7" r="4" class="fillBlue nostroke s2"/>
<circle cx="503.8" cy="134.4" r="4" class="fillBlue nostroke s2"/>
<circle cx="519.6" cy="134.0" r="4" class="fillBlue nostroke s2"/>
<circle cx="451.5" cy="147.1" r="4" class="fillBlue nostroke s2"/>
<circle cx="465.9" cy="144.6" r="4" class="fillBlue nostroke s2"/>
<circle cx="479.6" cy="145.0" r="4" class="fillBlue nostroke s2"/>
<circle cx="491.0" cy="147.1" r="4" class="fillBlue nostroke s2"/>
<circle cx="504.8" cy="147.0" r="4" class="fillBlue nostroke s2"/>
<circle cx="517.3" cy="147.2" r="4" class="fillBlue nostroke s2"/>
<circle cx="450.6" cy="156.9" r="4" class="fillBlue nostroke s2"/>
<circle cx="465.0" cy="157.5" r="4" class="fillBlue nostroke s2"/>
<circle cx="478.5" cy="159.3" r="4" class="fillBlue nostroke s2"/>
<circle cx="492.3" cy="156.4" r="4" class="fillBlue nostroke s2"/>
<circle cx="504.4" cy="158.1" r="4" class="fillBlue nostroke s2"/>
<circle cx="518.3" cy="158.7" r="4" class="fillBlue nostroke s2"/>
<circle cx="451.6" cy="168.6" r="4" class="fillBlue nostroke s2"/>
<circle cx="464.2" cy="171.1" r="4" class="fillBlue nostroke s2"/>
<circle cx="477.9" cy="170.9" r="4" class="fillBlue nostroke s2"/>
<circle cx="493.2" cy="170.4" r="4" class="fillBlue nostroke s2"/>
<circle cx="505.6" cy="170.4" r="4" class="fillBlue nostroke s2"/>
<circle cx="517.7" cy="171.3" r="4" class="fillBlue nostroke s2"/>
<circle cx="451.6" cy="183.3" r="4" class="fillBlue nostroke s2"/>
<circle cx="464.4" cy="183.2" r="4" class="fillBlue nostroke s2"/>
<circle cx="479.3" cy="182.4" r="4" class="fillBlue nostroke s2"/>
<circle cx="491.5" cy="180.9" r="4" class="fillBlue nostroke s2"/>
<circle cx="505.9" cy="181.6" r="4" class="fillBlue nostroke s2"/>
<circle cx="518.9" cy="180.8" r="4" class="fillBlue nostroke s2"/>
<circle cx="450.3" cy="192.9" r="4" class="fillBlue nostroke s2"/>
<circle cx="466.0" cy="193.0" r="4" class="fillBlue nostroke s2"/>
<circle cx="479.6" cy="193.6" r="4" class="fillBlue nostroke s2"/>
<circle cx="491.9" cy="193.5" r="4" class="fillBlue nostroke s2"/>
<circle cx="505.4" cy="192.7" r="4" class="fillBlue nostroke s2"/>
<circle cx="518.0" cy="195.4" r="4" class="fillBlue nostroke s2"/>
<line x1="485" y1="30" x2="485" y2="68" class="sR thick arrow s2"/>
<text x="70" y="220" class="bn" text-anchor="middle">গ্যাস</text>
<text x="195" y="220" class="bn s1" text-anchor="middle">চাপ দেওয়ার পর</text>
<text x="360" y="220" class="bn" text-anchor="middle">তরল</text>
<text x="485" y="220" class="bn s2" text-anchor="middle">চাপ দেওয়ার পর</text>
<text x="132" y="244" class="bn tB s1" text-anchor="middle">আয়তন কমে, ঘনত্ব বাড়ে</text>
<text x="422" y="244" class="bn tA s2" text-anchor="middle">আয়তন ও ঘনত্ব প্রায় একই</text>
<text x="214" y="96" class="bn tR small s1" text-anchor="start">চাপ</text>
<text x="504" y="46" class="bn tR small s2" text-anchor="start">চাপ</text>
</svg>
:::

::: compare গ্যাস বনাম তরল
| বৈশিষ্ট্য | গ্যাস | তরল |
|---|---|---|
| চাপে আয়তন | অনেক কমে | প্রায় বদলায় না |
| চাপে ঘনত্ব | বাড়ে | প্রায় একই থাকে |
| কণার মাঝে ফাঁক | অনেক বেশি | খুব কম |
| $P=h\rho g$-এ $\rho$ | ধ্রুব ধরা যায় না, উপরে-নিচে আলাদা | ধ্রুব ধরা যায় |
| চাপ বদলের ধরন | সমান হারে নয় | গভীরতার সাথে সমান হারে |
:::

::: fig চিত্র ৫.০৩ অবলম্বনে: সমুদ্রের গভীরতা বনাম পানির চাপ একটি সরলরেখা
<svg viewBox="0 0 520 312" width="470" class="anim">
<line x1="145" y1="260" x2="145" y2="50" class="grid"/>
<line x1="80" y1="225" x2="470" y2="225" class="grid"/>
<line x1="210" y1="260" x2="210" y2="50" class="grid"/>
<line x1="80" y1="190" x2="470" y2="190" class="grid"/>
<line x1="275" y1="260" x2="275" y2="50" class="grid"/>
<line x1="80" y1="155" x2="470" y2="155" class="grid"/>
<line x1="340" y1="260" x2="340" y2="50" class="grid"/>
<line x1="80" y1="120" x2="470" y2="120" class="grid"/>
<line x1="405" y1="260" x2="405" y2="50" class="grid"/>
<line x1="80" y1="85" x2="470" y2="85" class="grid"/>
<line x1="470" y1="260" x2="470" y2="50" class="grid"/>
<line x1="80" y1="50" x2="470" y2="50" class="grid"/>
<line x1="80" y1="260" x2="494" y2="260" class="axis arrow"/>
<line x1="80" y1="260" x2="80" y2="28" class="axis arrow"/>
<text x="80" y="277" class="num small" text-anchor="middle">0</text>
<text x="145" y="277" class="num small" text-anchor="middle">1</text>
<text x="210" y="277" class="num small" text-anchor="middle">2</text>
<text x="275" y="277" class="num small" text-anchor="middle">3</text>
<text x="340" y="277" class="num small" text-anchor="middle">4</text>
<text x="405" y="277" class="num small" text-anchor="middle">5</text>
<text x="470" y="277" class="num small" text-anchor="middle">6</text>
<text x="72" y="229.0" class="num small" text-anchor="end">100</text>
<text x="72" y="194.0" class="num small" text-anchor="end">200</text>
<text x="72" y="159.0" class="num small" text-anchor="end">300</text>
<text x="72" y="124.0" class="num small" text-anchor="end">400</text>
<text x="72" y="89.0" class="num small" text-anchor="end">500</text>
<text x="72" y="54.0" class="num small" text-anchor="end">600</text>
<text x="275" y="300" class="bn" text-anchor="middle">গভীরতা (km)</text>
<text x="92" y="30" class="bn" text-anchor="start">পানির চাপ (atm)</text>
<circle cx="80" cy="260" r="4" class="fillRed nostroke s1"/>
<circle cx="145" cy="225" r="4" class="fillRed nostroke s2"/>
<circle cx="210" cy="190" r="4" class="fillRed nostroke s3"/>
<circle cx="275" cy="155" r="4" class="fillRed nostroke s4"/>
<circle cx="340" cy="120" r="4" class="fillRed nostroke s5"/>
<circle cx="405" cy="85" r="4" class="fillRed nostroke s6"/>
<circle cx="470" cy="50" r="4" class="fillRed nostroke s7"/>
<line x1="80" y1="260" x2="470" y2="50" pathLength="1" class="thick hl draw s8"/>
<text x="155" y="241.0" class="num small tB s2" text-anchor="start">(1, 100)</text>
<text x="285" y="171.0" class="num small tB s4" text-anchor="start">(3, 300)</text>
<text x="460" y="42.0" class="num small tB s7" text-anchor="end">(6, 600)</text>
</svg>
:::

লেখচিত্রটি মূলবিন্দুগামী **সরলরেখা**। এখানে শুধু পানির চাপ দেখানো হয়েছে, তাই সমুদ্রপৃষ্ঠে মান শূন্য। প্রতি $1\,\mathrm{km}$-এ চাপ বাড়ে $100\,\mathrm{atm}$, অর্থাৎ $6\,\mathrm{km}$ গভীরে $600\,\mathrm{atm}$।
