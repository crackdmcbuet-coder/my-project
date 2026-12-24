### সেমিকন্ডাক্টর (পাঠ্যবই ১৩.৪)

ট্রানজিস্টর আর আইসি যে পদার্থে তৈরি, তার নাম **অর্ধপরিবাহী বা সেমিকন্ডাক্টর (Semiconductor)**। পুরো আধুনিক ইলেকট্রনিকস এই পদার্থের ওপর দাঁড়িয়ে। পরিবাহী ও অপরিবাহীর মাঝামাঝি এই পদার্থকে বুঝতে হলে পরমাণুর শেষ কক্ষপথের দিকে তাকাতে হবে।

::: compare পরিবাহী, অর্ধপরিবাহী ও অপরিবাহী
| বৈশিষ্ট্য | পরিবাহী | অর্ধপরিবাহী | অপরিবাহী |
|---|---|---|---|
| মুক্ত ইলেকট্রন | প্রচুর | খুব কম, তাপমাত্রায় বাড়ে | নেই বললেই চলে |
| বিদ্যুৎ পরিবহন | সহজে করে | মাঝামাঝি | করে না |
| উদাহরণ | তামা, রুপা | সিলিকন | কাচ, প্লাস্টিক |
:::

#### সিলিকন কেলাস: চারটি ইলেকট্রন, তবু আটটি

::: formula স্থিতিশীলতার নিয়ম
পরমাণুর শেষ কক্ষপথে **আটটি** ইলেকট্রন থাকলে সেটি একভাবে পরিপূর্ণ হয় এবং পরমাণুটি অনেক স্থিতিশীল হয়।
:::

সবচেয়ে বেশি ব্যবহৃত সেমিকন্ডাক্টর **সিলিকন (Si)**। এর শেষ কক্ষপথে ইলেকট্রন মাত্র চারটি। বাকি চারটি আসে কোথা থেকে? পাশের পরমাণুর সাথে ভাগাভাগি করে।

::: concept চার বন্ধুর ভাগাভাগি
তোমার চার পাশে চার বন্ধু। তুমি প্রত্যেকের সাথে একটি করে বই ভাগ করে পড়ো, আর প্রত্যেকে তোমার সাথে তার একটি করে বই ভাগ করে। তোমার নিজের বই $4$ টি, কিন্তু পড়তে পারছ $4+4=8$ টি। সিলিকন কেলাসে প্রতিটি পরমাণু ঠিক এভাবে চারটি ভিন্ন পরমাণুর সাথে যুক্ত, তাই প্রত্যেকেরই মনে হয় তার আটটি ইলেকট্রন আছে।
:::

::: fig চিত্র: চারটি ইলেকট্রন কীভাবে আটটি হয়
<svg viewBox="20 14 540 254" width="480" class="anim">
<circle cx="106" cy="130" r="36" class="fillA sA"/><circle cx="106" cy="130" r="13" class="fillW sG"/><text x="106" y="135" class="num b" text-anchor="middle">Si</text><circle cx="142" cy="130" r="4" class="fillBlue nostroke"/><circle cx="70" cy="130" r="4" class="fillBlue nostroke"/>
<circle cx="106" cy="166" r="4" class="fillBlue nostroke"/><circle cx="106" cy="94" r="4" class="fillBlue nostroke"/><text x="106" y="210" class="bn b" text-anchor="middle">একা সিলিকন পরমাণু</text><text x="106" y="229" class="bn small" text-anchor="middle">শেষ কক্ষপথে 4 টি ইলেকট্রন</text>
<line x1="170" y1="130" x2="222" y2="130" class="arrow thick sB s1"/>
<g class="s2"><circle cx="330" cy="130" r="36" class="fillA sA"/><circle cx="402" cy="130" r="36" class="fillC sC" style="stroke-width:1"/><text x="402" y="135" class="num" text-anchor="middle">Si</text><circle cx="258" cy="130" r="36" class="fillC sC" style="stroke-width:1"/><text x="258" y="135" class="num" text-anchor="middle">Si</text><circle cx="330" cy="202" r="36" class="fillC sC" style="stroke-width:1"/><text x="330" y="207" class="num" text-anchor="middle">Si</text><circle cx="330" cy="58" r="36" class="fillC sC" style="stroke-width:1"/><text x="330" y="63" class="num" text-anchor="middle">Si</text><circle cx="330" cy="130" r="13" class="fillW sG"/><text x="330" y="135" class="num b" text-anchor="middle">Si</text><circle cx="366" cy="136" r="4" class="fillBlue nostroke"/><circle cx="366" cy="124" r="4" class="fillGreen nostroke"/><circle cx="294" cy="124" r="4" class="fillBlue nostroke"/><circle cx="294" cy="136" r="4" class="fillGreen nostroke"/><circle cx="336" cy="166" r="4" class="fillBlue nostroke"/><circle cx="324" cy="166" r="4" class="fillGreen nostroke"/><circle cx="324" cy="94" r="4" class="fillBlue nostroke"/><circle cx="336" cy="94" r="4" class="fillGreen nostroke"/><text x="510" y="94" class="bn tA" text-anchor="middle">নিজের 4 টি</text><circle cx="468" cy="89" r="4" class="fillBlue nostroke"/><circle cx="468" cy="117" r="4" class="fillGreen nostroke"/><text x="510" y="122" class="bn tC" text-anchor="middle">পাশের 4 টি</text><text x="508" y="152" class="bn b tB" text-anchor="middle">মোট 8 টি</text><text x="330" y="258" class="bn b" text-anchor="middle">কেলাসে: ভাগাভাগি করে আটটি</text></g>
</svg>
:::

::: fig চিত্র ১৩.০৫ অবলম্বনে: সিলিকন কেলাস
<svg viewBox="24 18 540 250" width="500">
<circle cx="66" cy="60" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="66" cy="60" r="2.6" class="dot"/><circle cx="114" cy="60" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="114" cy="60" r="2.6" class="dot"/><circle cx="162" cy="60" r="24" class="fillA sA" style="stroke-width:1"/>
<circle cx="162" cy="60" r="2.6" class="dot"/><circle cx="210" cy="60" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="210" cy="60" r="2.6" class="dot"/><circle cx="258" cy="60" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="258" cy="60" r="2.6" class="dot"/>
<circle cx="66" cy="108" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="66" cy="108" r="2.6" class="dot"/><circle cx="114" cy="108" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="114" cy="108" r="2.6" class="dot"/><circle cx="162" cy="108" r="24" class="fillA sA" style="stroke-width:1"/>
<circle cx="162" cy="108" r="2.6" class="dot"/><circle cx="210" cy="108" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="210" cy="108" r="2.6" class="dot"/><circle cx="258" cy="108" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="258" cy="108" r="2.6" class="dot"/>
<circle cx="66" cy="156" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="66" cy="156" r="2.6" class="dot"/><circle cx="114" cy="156" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="114" cy="156" r="2.6" class="dot"/><circle cx="162" cy="156" r="24" class="fillA sA" style="stroke-width:1"/>
<circle cx="162" cy="156" r="2.6" class="dot"/><circle cx="210" cy="156" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="210" cy="156" r="2.6" class="dot"/><circle cx="258" cy="156" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="258" cy="156" r="2.6" class="dot"/>
<circle cx="66" cy="204" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="66" cy="204" r="2.6" class="dot"/><circle cx="114" cy="204" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="114" cy="204" r="2.6" class="dot"/><circle cx="162" cy="204" r="24" class="fillA sA" style="stroke-width:1"/>
<circle cx="162" cy="204" r="2.6" class="dot"/><circle cx="210" cy="204" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="210" cy="204" r="2.6" class="dot"/><circle cx="258" cy="204" r="24" class="fillA sA" style="stroke-width:1"/><circle cx="258" cy="204" r="2.6" class="dot"/>
<circle cx="42" cy="54" r="3.1" class="fillBlue nostroke"/><circle cx="42" cy="66" r="3.1" class="fillBlue nostroke"/><circle cx="90" cy="54" r="3.1" class="fillBlue nostroke"/><circle cx="90" cy="66" r="3.1" class="fillBlue nostroke"/><circle cx="138" cy="54" r="3.1" class="fillBlue nostroke"/>
<circle cx="138" cy="66" r="3.1" class="fillBlue nostroke"/><circle cx="186" cy="54" r="3.1" class="fillBlue nostroke"/><circle cx="186" cy="66" r="3.1" class="fillBlue nostroke"/><circle cx="234" cy="54" r="3.1" class="fillBlue nostroke"/><circle cx="234" cy="66" r="3.1" class="fillBlue nostroke"/>
<circle cx="282" cy="54" r="3.1" class="fillBlue nostroke"/><circle cx="282" cy="66" r="3.1" class="fillBlue nostroke"/><circle cx="42" cy="102" r="3.1" class="fillBlue nostroke"/><circle cx="42" cy="114" r="3.1" class="fillBlue nostroke"/><circle cx="90" cy="102" r="3.1" class="fillBlue nostroke"/>
<circle cx="90" cy="114" r="3.1" class="fillBlue nostroke"/><circle cx="138" cy="102" r="3.1" class="fillBlue nostroke"/><circle cx="138" cy="114" r="3.1" class="fillBlue nostroke"/><circle cx="186" cy="102" r="3.1" class="fillBlue nostroke"/><circle cx="186" cy="114" r="3.1" class="fillBlue nostroke"/>
<circle cx="234" cy="102" r="3.1" class="fillBlue nostroke"/><circle cx="234" cy="114" r="3.1" class="fillBlue nostroke"/><circle cx="282" cy="102" r="3.1" class="fillBlue nostroke"/><circle cx="282" cy="114" r="3.1" class="fillBlue nostroke"/><circle cx="42" cy="150" r="3.1" class="fillBlue nostroke"/>
<circle cx="42" cy="162" r="3.1" class="fillBlue nostroke"/><circle cx="90" cy="150" r="3.1" class="fillBlue nostroke"/><circle cx="90" cy="162" r="3.1" class="fillBlue nostroke"/><circle cx="138" cy="150" r="3.1" class="fillBlue nostroke"/><circle cx="138" cy="162" r="3.1" class="fillBlue nostroke"/>
<circle cx="186" cy="150" r="3.1" class="fillBlue nostroke"/><circle cx="186" cy="162" r="3.1" class="fillBlue nostroke"/><circle cx="234" cy="150" r="3.1" class="fillBlue nostroke"/><circle cx="234" cy="162" r="3.1" class="fillBlue nostroke"/><circle cx="282" cy="150" r="3.1" class="fillBlue nostroke"/>
<circle cx="282" cy="162" r="3.1" class="fillBlue nostroke"/><circle cx="42" cy="198" r="3.1" class="fillBlue nostroke"/><circle cx="42" cy="210" r="3.1" class="fillBlue nostroke"/><circle cx="90" cy="198" r="3.1" class="fillBlue nostroke"/><circle cx="90" cy="210" r="3.1" class="fillBlue nostroke"/>
<circle cx="138" cy="198" r="3.1" class="fillBlue nostroke"/><circle cx="138" cy="210" r="3.1" class="fillBlue nostroke"/><circle cx="186" cy="198" r="3.1" class="fillBlue nostroke"/><circle cx="186" cy="210" r="3.1" class="fillBlue nostroke"/><circle cx="234" cy="198" r="3.1" class="fillBlue nostroke"/>
<circle cx="234" cy="210" r="3.1" class="fillBlue nostroke"/><circle cx="282" cy="198" r="3.1" class="fillBlue nostroke"/><circle cx="282" cy="210" r="3.1" class="fillBlue nostroke"/><circle cx="60" cy="36" r="3.1" class="fillBlue nostroke"/><circle cx="72" cy="36" r="3.1" class="fillBlue nostroke"/>
<circle cx="108" cy="36" r="3.1" class="fillBlue nostroke"/><circle cx="120" cy="36" r="3.1" class="fillBlue nostroke"/><circle cx="156" cy="36" r="3.1" class="fillBlue nostroke"/><circle cx="168" cy="36" r="3.1" class="fillBlue nostroke"/><circle cx="204" cy="36" r="3.1" class="fillBlue nostroke"/>
<circle cx="216" cy="36" r="3.1" class="fillBlue nostroke"/><circle cx="252" cy="36" r="3.1" class="fillBlue nostroke"/><circle cx="264" cy="36" r="3.1" class="fillBlue nostroke"/><circle cx="60" cy="84" r="3.1" class="fillBlue nostroke"/><circle cx="72" cy="84" r="3.1" class="fillBlue nostroke"/>
<circle cx="108" cy="84" r="3.1" class="fillBlue nostroke"/><circle cx="120" cy="84" r="3.1" class="fillBlue nostroke"/><circle cx="156" cy="84" r="3.1" class="fillBlue nostroke"/><circle cx="168" cy="84" r="3.1" class="fillBlue nostroke"/><circle cx="204" cy="84" r="3.1" class="fillBlue nostroke"/>
<circle cx="216" cy="84" r="3.1" class="fillBlue nostroke"/><circle cx="252" cy="84" r="3.1" class="fillBlue nostroke"/><circle cx="264" cy="84" r="3.1" class="fillBlue nostroke"/><circle cx="60" cy="132" r="3.1" class="fillBlue nostroke"/><circle cx="72" cy="132" r="3.1" class="fillBlue nostroke"/>
<circle cx="108" cy="132" r="3.1" class="fillBlue nostroke"/><circle cx="120" cy="132" r="3.1" class="fillBlue nostroke"/><circle cx="156" cy="132" r="3.1" class="fillBlue nostroke"/><circle cx="168" cy="132" r="3.1" class="fillBlue nostroke"/><circle cx="204" cy="132" r="3.1" class="fillBlue nostroke"/>
<circle cx="216" cy="132" r="3.1" class="fillBlue nostroke"/><circle cx="252" cy="132" r="3.1" class="fillBlue nostroke"/><circle cx="264" cy="132" r="3.1" class="fillBlue nostroke"/><circle cx="60" cy="180" r="3.1" class="fillBlue nostroke"/><circle cx="72" cy="180" r="3.1" class="fillBlue nostroke"/>
<circle cx="108" cy="180" r="3.1" class="fillBlue nostroke"/><circle cx="120" cy="180" r="3.1" class="fillBlue nostroke"/><circle cx="156" cy="180" r="3.1" class="fillBlue nostroke"/><circle cx="168" cy="180" r="3.1" class="fillBlue nostroke"/><circle cx="204" cy="180" r="3.1" class="fillBlue nostroke"/>
<circle cx="216" cy="180" r="3.1" class="fillBlue nostroke"/><circle cx="252" cy="180" r="3.1" class="fillBlue nostroke"/><circle cx="264" cy="180" r="3.1" class="fillBlue nostroke"/><circle cx="60" cy="228" r="3.1" class="fillBlue nostroke"/><circle cx="72" cy="228" r="3.1" class="fillBlue nostroke"/>
<circle cx="108" cy="228" r="3.1" class="fillBlue nostroke"/><circle cx="120" cy="228" r="3.1" class="fillBlue nostroke"/><circle cx="156" cy="228" r="3.1" class="fillBlue nostroke"/><circle cx="168" cy="228" r="3.1" class="fillBlue nostroke"/><circle cx="204" cy="228" r="3.1" class="fillBlue nostroke"/>
<circle cx="216" cy="228" r="3.1" class="fillBlue nostroke"/><circle cx="252" cy="228" r="3.1" class="fillBlue nostroke"/><circle cx="264" cy="228" r="3.1" class="fillBlue nostroke"/><text x="162" y="258" class="bn b" text-anchor="middle">সমতলে আঁকা মডেল</text>
<text x="338" y="60" class="bn" text-anchor="middle">নিউক্লিয়াস</text><line x1="300" y1="56" x2="260" y2="60" class="lead"/><text x="346" y="118" class="bn" text-anchor="middle">ভাগাভাগি করা</text><text x="346" y="136" class="bn" text-anchor="middle">ইলেকট্রন</text><line x1="300" y1="116" x2="238" y2="102" class="lead"/>
<line x1="480" y1="130" x2="480" y2="70" class="" style="stroke:#8a94a3;stroke-width:6"/><line x1="480" y1="130" x2="430" y2="158" class="" style="stroke:#8a94a3;stroke-width:6"/><line x1="480" y1="130" x2="530" y2="158" class="" style="stroke:#8a94a3;stroke-width:6"/>
<line x1="480" y1="130" x2="486" y2="196" class="" style="stroke:#8a94a3;stroke-width:6"/><circle cx="480" cy="70" r="17" class="fillC sC"/><circle cx="430" cy="158" r="17" class="fillC sC"/><circle cx="530" cy="158" r="17" class="fillC sC"/><circle cx="480" cy="130" r="19" class="fillA sA"/>
<circle cx="486" cy="196" r="19" class="fillC sC"/><text x="480" y="258" class="bn b" text-anchor="middle">ত্রিমাত্রিক রূপ</text><text x="480" y="34" class="bn small" text-anchor="middle">মাঝের একটির সাথে চারটি</text>
</svg>
:::

::: warn
বইয়ের পাতায় কেলাসটি সমতলে আঁকা, কিন্তু সত্যিকারের সিলিকন কেলাস **ত্রিমাত্রিক**। সেখানে প্রতিটি পরমাণু অন্য চারটি পরমাণুকে স্পর্শ করে থাকে, ঠিক ডান পাশের ছবির মতো।
:::

#### তাপমাত্রা বাড়ালে কী হয়

এমনিতে সেমিকন্ডাক্টরের ইলেকট্রন পরমাণুর সাথে আটকে থাকে, তাই বিদ্যুৎ বহন করার মতো ইলেকট্রন প্রায় থাকে না। তাপমাত্রা বাড়ালে একটা-দুটো ইলেকট্রন মুক্ত হতে পারে। পরিবাহীতে মুক্ত ইলেকট্রন থাকে; এখানেও তা এসে যাওয়ায় সেমিকন্ডাক্টর তখন খানিকটা পরিবাহীর মতো আচরণ করে। অর্থাৎ তাপমাত্রা বাড়লে এর **রোধ কমে**।

::: fig চিত্র: তাপমাত্রা বাড়লে সেমিকন্ডাক্টরে কিছু ইলেকট্রন মুক্ত হয়
<svg viewBox="14 8 556 188" width="500" class="anim">
<text x="114" y="26" class="bn b tA" text-anchor="middle">কম তাপমাত্রা</text><circle cx="54" cy="70" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="54" cy="70" r="11" class="fillW thin sG"/><text x="54" y="74.5" class="num small" text-anchor="middle">Si</text>
<circle cx="114" cy="70" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="114" cy="70" r="11" class="fillW thin sG"/><text x="114" y="74.5" class="num small" text-anchor="middle">Si</text><circle cx="174" cy="70" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="174" cy="70" r="11" class="fillW thin sG"/>
<text x="174" y="74.5" class="num small" text-anchor="middle">Si</text><circle cx="54" cy="130" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="54" cy="130" r="11" class="fillW thin sG"/><text x="54" y="134.5" class="num small" text-anchor="middle">Si</text>
<circle cx="114" cy="130" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="114" cy="130" r="11" class="fillW thin sG"/><text x="114" y="134.5" class="num small" text-anchor="middle">Si</text><circle cx="174" cy="130" r="30" class="fillA sA" style="stroke-width:1"/>
<circle cx="174" cy="130" r="11" class="fillW thin sG"/><text x="174" y="134.5" class="num small" text-anchor="middle">Si</text><circle cx="24" cy="64" r="3.1" class="fillBlue nostroke"/><circle cx="24" cy="76" r="3.1" class="fillBlue nostroke"/><circle cx="84" cy="64" r="3.1" class="fillBlue nostroke"/>
<circle cx="84" cy="76" r="3.1" class="fillBlue nostroke"/><circle cx="144" cy="64" r="3.1" class="fillBlue nostroke"/><circle cx="144" cy="76" r="3.1" class="fillBlue nostroke"/><circle cx="204" cy="64" r="3.1" class="fillBlue nostroke"/><circle cx="204" cy="76" r="3.1" class="fillBlue nostroke"/>
<circle cx="24" cy="124" r="3.1" class="fillBlue nostroke"/><circle cx="24" cy="136" r="3.1" class="fillBlue nostroke"/><circle cx="84" cy="124" r="3.1" class="fillBlue nostroke"/><circle cx="84" cy="136" r="3.1" class="fillBlue nostroke"/><circle cx="144" cy="124" r="3.1" class="fillBlue nostroke"/>
<circle cx="144" cy="136" r="3.1" class="fillBlue nostroke"/><circle cx="204" cy="124" r="3.1" class="fillBlue nostroke"/><circle cx="204" cy="136" r="3.1" class="fillBlue nostroke"/><circle cx="48" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="60" cy="40" r="3.1" class="fillBlue nostroke"/>
<circle cx="108" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="120" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="168" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="180" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="48" cy="100" r="3.1" class="fillBlue nostroke"/>
<circle cx="60" cy="100" r="3.1" class="fillBlue nostroke"/><circle cx="108" cy="100" r="3.1" class="fillBlue nostroke"/><circle cx="120" cy="100" r="3.1" class="fillBlue nostroke"/><circle cx="168" cy="100" r="3.1" class="fillBlue nostroke"/><circle cx="180" cy="100" r="3.1" class="fillBlue nostroke"/>
<circle cx="48" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="60" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="108" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="120" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="168" cy="160" r="3.1" class="fillBlue nostroke"/>
<circle cx="180" cy="160" r="3.1" class="fillBlue nostroke"/><text x="114" y="186" class="bn small" text-anchor="middle">সব ইলেকট্রন বন্ধনে আটকে</text><line x1="232" y1="100" x2="292" y2="100" class="arrow thick sB s1"/><text x="262" y="88" class="bn small tB s1" text-anchor="middle">তাপ দিলে</text>
<g class="s2"><text x="394" y="26" class="bn b tB" text-anchor="middle">বেশি তাপমাত্রা</text><circle cx="334" cy="70" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="334" cy="70" r="11" class="fillW thin sG"/><text x="334" y="74.5" class="num small" text-anchor="middle">Si</text><circle cx="394" cy="70" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="394" cy="70" r="11" class="fillW thin sG"/><text x="394" y="74.5" class="num small" text-anchor="middle">Si</text><circle cx="454" cy="70" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="454" cy="70" r="11" class="fillW thin sG"/><text x="454" y="74.5" class="num small" text-anchor="middle">Si</text><circle cx="334" cy="130" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="334" cy="130" r="11" class="fillW thin sG"/><text x="334" y="134.5" class="num small" text-anchor="middle">Si</text><circle cx="394" cy="130" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="394" cy="130" r="11" class="fillW thin sG"/><text x="394" y="134.5" class="num small" text-anchor="middle">Si</text><circle cx="454" cy="130" r="30" class="fillA sA" style="stroke-width:1"/><circle cx="454" cy="130" r="11" class="fillW thin sG"/><text x="454" y="134.5" class="num small" text-anchor="middle">Si</text><circle cx="304" cy="64" r="3.1" class="fillBlue nostroke"/><circle cx="304" cy="76" r="3.1" class="fillBlue nostroke"/><circle cx="364" cy="64" r="3.1" class="fillBlue nostroke"/><circle cx="424" cy="64" r="3.1" class="fillBlue nostroke"/><circle cx="424" cy="76" r="3.1" class="fillBlue nostroke"/><circle cx="484" cy="64" r="3.1" class="fillBlue nostroke"/><circle cx="484" cy="76" r="3.1" class="fillBlue nostroke"/><circle cx="304" cy="124" r="3.1" class="fillBlue nostroke"/><circle cx="304" cy="136" r="3.1" class="fillBlue nostroke"/><circle cx="364" cy="124" r="3.1" class="fillBlue nostroke"/><circle cx="364" cy="136" r="3.1" class="fillBlue nostroke"/><circle cx="424" cy="124" r="3.1" class="fillBlue nostroke"/><circle cx="424" cy="136" r="3.1" class="fillBlue nostroke"/><circle cx="484" cy="124" r="3.1" class="fillBlue nostroke"/><circle cx="484" cy="136" r="3.1" class="fillBlue nostroke"/><circle cx="328" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="340" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="388" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="400" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="448" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="460" cy="40" r="3.1" class="fillBlue nostroke"/><circle cx="328" cy="100" r="3.1" class="fillBlue nostroke"/><circle cx="340" cy="100" r="3.1" class="fillBlue nostroke"/><circle cx="388" cy="100" r="3.1" class="fillBlue nostroke"/><circle cx="400" cy="100" r="3.1" class="fillBlue nostroke"/><circle cx="460" cy="100" r="3.1" class="fillBlue nostroke"/><circle cx="328" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="340" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="388" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="400" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="448" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="460" cy="160" r="3.1" class="fillBlue nostroke"/><circle cx="364" cy="76" r="3.6" class="thin sG"/><circle cx="448" cy="100" r="3.6" class="thin sG"/><text x="394" y="186" class="bn small" text-anchor="middle">একটা-দুটো ইলেকট্রন মুক্ত</text></g>
<g class="s3"><circle cx="364" cy="102" r="5" class="fillGold nostroke"/><circle cx="424" cy="102" r="5" class="fillGold nostroke"/><text x="536" y="112" class="bn tB" text-anchor="middle">মুক্ত</text><text x="536" y="130" class="bn tB" text-anchor="middle">ইলেকট্রন</text><line x1="510" y1="114" x2="429" y2="104" class="lead"/></g>
</svg>
:::

::: warn
ধাতব পরিবাহী আর সেমিকন্ডাক্টর তাপমাত্রায় উল্টো আচরণ করে। তাপমাত্রা বাড়লে ধাতব পরিবাহীর রোধ **বাড়ে**, কিন্তু সেমিকন্ডাক্টরের রোধ **কমে**, কারণ এতে নতুন মুক্ত ইলেকট্রন তৈরি হয়।
:::

শুধু তাপ দিয়ে পাওয়া এই পরিবাহিতা ব্যবহারের জন্য ততটা সুবিধাজনক নয়। তাই অন্য কৌশল নেওয়া হয়: সিলিকন কেলাসে অন্য মৌলের কিছু পরমাণু মিশিয়ে দেওয়া। কোন মৌল মেশানো হলো, তার ওপর নির্ভর করে দুই ধরনের সেমিকন্ডাক্টর হয়।

::: tree সেমিকন্ডাক্টর
- **সেমিকন্ডাক্টর (সিলিকন)**
  - **বিশুদ্ধ** — ইলেকট্রন আটকে থাকে; তাপমাত্রা বাড়লে একটা-দুটো মুক্ত হয়
  - **অন্য মৌল মেশানো**
    - **n ধরনের** — ফসফরাস (শেষ কক্ষপথে $5$); বাহক মুক্ত ইলেকট্রন
    - **p ধরনের** — বোরন (শেষ কক্ষপথে $3$); বাহক হোল
:::
