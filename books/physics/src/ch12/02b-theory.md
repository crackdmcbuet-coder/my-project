### ডিসি মোটর (পাঠ্যবই ১২.২.৪)

::: concept একটি তার থেকে আর্মেচার
একটিমাত্র তারের ভেতর দিয়ে খুব বেশি তড়িৎ পাঠানো যায় না। তাই তার ক্ষেত্রও ছোট, তার ওপর বলও কম। সমাধান তুমি আগের অংশেই পেয়েছ: তারটিকে অনেক প্যাঁচে জড়িয়ে কয়েল বানাও, প্রতিটি প্যাঁচের ক্ষেত্র একসাথে কাজ করবে। ভেতরে লোহা থাকলে লোহার নিজের ক্ষেত্রও যোগ হয়, তখন হালকা তড়িৎপ্রবাহেই শক্তিশালী তাড়িতচুম্বক পাওয়া যায়।
:::

::: formula ডিসি মোটর ও আর্মেচার
**ডিসি মোটর (DC motor):** যে যন্ত্র একমুখী (ডিসি) তড়িৎপ্রবাহ নিয়ে চৌম্বক বলের সাহায্যে তার কয়েলকে অবিরাম ঘোরায়, অর্থাৎ তড়িৎশক্তিকে যান্ত্রিক শক্তিতে (ঘূর্ণনে) বদলায়।

**আর্মেচার (armature):** মোটরের তারের কুণ্ডলীর ভেতরে রাখা লোহার টুকরা। কয়েলে তড়িৎ গেলে কয়েল ও আর্মেচার মিলে তাড়িতচুম্বক হয়ে ঘোরে।
:::

::: fig চিত্র: একটি তার → কয়েল ও আর্মেচার → দণ্ড চুম্বক
<svg viewBox="0 0 550 142" width="520" class="anim">
<rect x="20" y="72" width="120" height="8" rx="3" class="fillGold s1"/>
<line x1="30.0" y1="60.0" x2="70.0" y2="60.0" class="hl arrow s1"/>
<text x="50" y="50" class="lbl tB s1" text-anchor="middle">I</text>
<text x="80" y="112" class="bn b s1" text-anchor="middle">একটি তার</text>
<text x="80" y="131" class="bn small s1" text-anchor="middle">দুর্বল ক্ষেত্র, অল্প বল</text>
<rect x="205" y="58" width="130" height="34" rx="3" class="fillGray sG s2"/>
<line x1="219" y1="93" x2="225" y2="57" class="s2" style="stroke:#b45309;stroke-width:3.4"/>
<line x1="231" y1="93" x2="237" y2="57" class="s2" style="stroke:#b45309;stroke-width:3.4"/>
<line x1="243" y1="93" x2="249" y2="57" class="s2" style="stroke:#b45309;stroke-width:3.4"/>
<line x1="255" y1="93" x2="261" y2="57" class="s2" style="stroke:#b45309;stroke-width:3.4"/>
<line x1="267" y1="93" x2="273" y2="57" class="s2" style="stroke:#b45309;stroke-width:3.4"/>
<line x1="279" y1="93" x2="285" y2="57" class="s2" style="stroke:#b45309;stroke-width:3.4"/>
<line x1="291" y1="93" x2="297" y2="57" class="s2" style="stroke:#b45309;stroke-width:3.4"/>
<line x1="303" y1="93" x2="309" y2="57" class="s2" style="stroke:#b45309;stroke-width:3.4"/>
<line x1="315" y1="93" x2="321" y2="57" class="s2" style="stroke:#b45309;stroke-width:3.4"/>
<line x1="250.0" y1="30.0" x2="212.0" y2="66.0" class="lead s2"/>
<text x="265" y="24" class="bn tB s2" text-anchor="middle">ভেতরের লোহা = আর্মেচার</text>
<text x="270" y="112" class="bn b s2" text-anchor="middle">অনেক প্যাঁচের কয়েল</text>
<text x="270" y="131" class="bn small s2" text-anchor="middle">হালকা প্রবাহেই শক্তিশালী</text>
<text x="172" y="82" class="num big s2" text-anchor="middle">→</text>
<text x="367" y="82" class="num big s3" text-anchor="middle">≡</text>
<rect x="400" y="58" width="65" height="34" rx="2" class="fillRed s3"/>
<rect x="465" y="58" width="65" height="34" rx="2" class="fillBlue s3"/>
<text x="430" y="81" class="num b tW s3" text-anchor="middle">N</text>
<text x="500" y="81" class="num b tW s3" text-anchor="middle">S</text>
<text x="465" y="112" class="bn b s3" text-anchor="middle">যেন একটি দণ্ড চুম্বক</text>
<text x="465" y="131" class="bn small s3" text-anchor="middle">বিকর্ষণ-আকর্ষণ হিসাব সহজ</text>
</svg>
:::

**হিসাব সহজ করার কৌশল:** তড়িৎপ্রবাহী কয়েলকে একটি দণ্ড চুম্বক ধরে নাও, যার এক মাথা N, অন্য মাথা S। তখন আর প্রতিটি তারের বল আলাদা করে ভাবতে হয় না। শুধু দেখো, কয়েলের কোন মেরু স্থায়ী চুম্বকের কোন মেরুর সামনে: **সমমেরুতে বিকর্ষণ, বিপরীত মেরুতে আকর্ষণ।**

#### ঘোরায় কে? টর্ক বা ভ্রামক

কয়েলটি তার কেন্দ্র বরাবর একটি অক্ষে আটকানো, তাই সে সরে যেতে পারে না, শুধু ঘুরতে পারে। দুই মাথায় বল দুই বিপরীত দিকে কাজ করে, ঠিক যেমন দুই হাতে গাড়ির স্টিয়ারিং ঘোরাও।

::: formula টর্ক বা ভ্রামক (torque)
যে ক্রিয়া কোনো বস্তুকে অক্ষের চারদিকে ঘোরায় বা ঘোরাতে চায়, তা-ই **টর্ক বা ভ্রামক**। মোটরে কয়েলের দুই মেরুর ওপর বিপরীতমুখী বল এই টর্ক তৈরি করে।
:::

::: fig চিত্র: কয়েলের দুই মেরুর ওপর বিপরীতমুখী বল থেকে টর্ক
<svg viewBox="0 0 540 205" width="470" class="anim">
<rect x="20" y="30" width="60" height="150" rx="0" class="fillR sR"/>
<rect x="460" y="30" width="60" height="150" rx="0" class="fillA sA"/>
<text x="50" y="112" class="num b big tR" text-anchor="middle">N</text>
<text x="490" y="112" class="num b big tA" text-anchor="middle">S</text>
<line x1="80.0" y1="45.0" x2="460.0" y2="45.0" class="aux thin"/>
<polygon points="404.5,45.0 396.4,48.4 396.4,41.6" class="nostroke" style="fill:#1b6ca8"/>
<line x1="80.0" y1="165.0" x2="460.0" y2="165.0" class="aux thin"/>
<polygon points="404.5,165.0 396.4,168.4 396.4,161.6" class="nostroke" style="fill:#1b6ca8"/>
<g transform="translate(270 105) rotate(50)">
<rect x="-65" y="-17" width="65" height="34" rx="2" class="fillRed"/>
<rect x="0" y="-17" width="65" height="34" rx="2" class="fillBlue"/>
<line x1="-47.5" y1="18.0" x2="-42.5" y2="-18.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-32.5" y1="18.0" x2="-27.5" y2="-18.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-17.5" y1="18.0" x2="-12.5" y2="-18.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-2.5" y1="18.0" x2="2.5" y2="-18.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="12.5" y1="18.0" x2="17.5" y2="-18.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="27.5" y1="18.0" x2="32.5" y2="-18.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="42.5" y1="18.0" x2="47.5" y2="-18.0" style="stroke:#f7c948;stroke-width:2.6"/>
</g>
<text x="234.004" y="67.1015" class="num b tW " text-anchor="middle">N</text>
<text x="305.996" y="152.898" class="num b tW " text-anchor="middle">S</text>
<circle cx="270" cy="105" r="5" class="fillW thick"/>
<polygon points="250.0,58.6 322.3,58.6 322.3,63.1 334.0,54.1 322.3,45.1 322.3,49.6 250.0,49.6" class="s1" style="fill:#e5484d;stroke:#7f1d1d;stroke-width:1"/>
<polygon points="290.0,151.4 217.7,151.4 217.7,146.9 206.0,155.9 217.7,164.9 217.7,160.4 290.0,160.4" class="s1" style="fill:#3b82f6;stroke:#7f1d1d;stroke-width:1"/>
<text x="342.004" y="59.1015" class="bn small tR s1" text-anchor="start">N মেরুতে বল →</text>
<text x="197.996" y="160.898" class="bn small tA s1" text-anchor="end">← S মেরুতে বল</text>
<path d="M300 85 A36 36 0 0 1 300 125" class="hl thick arrow s2"/>
<text x="318" y="110" class="bn tB s2" text-anchor="start">টর্ক: ঘড়ির কাঁটার দিকে</text>
<line x1="140.0" y1="105.0" x2="264.0" y2="105.0" class="lead"/>
<text x="136" y="110" class="bn" text-anchor="end">অক্ষ</text>
</svg>
:::

### মোটর ঘোরার ধাপগুলো

নিচের ছবিতে কয়েলের একটি মাথায় সোনালি ফোঁটা দেওয়া আছে, যাতে সে কতটুকু ঘুরল তা ধরতে পারো। লাল মাথা N, নীল মাথা S। ঘূর্ণন ঘড়ির কাঁটার দিকে।

::: fig চিত্র: আধপাক ঘোরা এবং তড়িৎপ্রবাহ উল্টানোর মুহূর্ত (পাঠ্যবইয়ের চিত্র ১২.১০ অবলম্বনে; কয়েলের মেরু এবং শেষের দুটি ছবি বোঝার সুবিধার জন্য আমাদের যোগ করা)
<svg viewBox="0 0 572 360" width="520" class="anim">
<rect x="8" y="8" width="180" height="168" rx="8" class="fillW sG s1"/>
<line x1="42.0" y1="32.0" x2="154.0" y2="32.0" class="aux thin s1"/>
<polygon points="147.6,32.0 141.1,34.7 141.1,29.3" class="nostroke s1" style="fill:#1b6ca8"/>
<line x1="42.0" y1="51.0" x2="154.0" y2="51.0" class="aux thin s1"/>
<polygon points="147.6,51.0 141.1,53.7 141.1,48.3" class="nostroke s1" style="fill:#1b6ca8"/>
<line x1="42.0" y1="70.0" x2="154.0" y2="70.0" class="aux thin s1"/>
<polygon points="152.6,70.0 146.1,72.7 146.1,67.3" class="nostroke s1" style="fill:#1b6ca8"/>
<line x1="42.0" y1="89.0" x2="154.0" y2="89.0" class="aux thin s1"/>
<polygon points="147.6,89.0 141.1,91.7 141.1,86.3" class="nostroke s1" style="fill:#1b6ca8"/>
<line x1="42.0" y1="108.0" x2="154.0" y2="108.0" class="aux thin s1"/>
<polygon points="147.6,108.0 141.1,110.7 141.1,105.3" class="nostroke s1" style="fill:#1b6ca8"/>
<rect x="14" y="22" width="28" height="96" rx="0" class="fillR sR s1"/>
<rect x="154" y="22" width="28" height="96" rx="0" class="fillA sA s1"/>
<text x="28" y="76" class="num b tR s1" text-anchor="middle">N</text>
<text x="168" y="76" class="num b tA s1" text-anchor="middle">S</text>
<g class="s1" transform="translate(98 70) rotate(0)">
<rect x="-38" y="-13" width="38" height="26" rx="2" class="fillRed"/>
<rect x="0" y="-13" width="38" height="26" rx="2" class="fillBlue"/>
<line x1="-20.5" y1="14.0" x2="-15.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-14.5" y1="14.0" x2="-9.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-8.5" y1="14.0" x2="-3.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-2.5" y1="14.0" x2="2.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="3.5" y1="14.0" x2="8.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="9.5" y1="14.0" x2="14.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="15.5" y1="14.0" x2="20.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<circle cx="-30.0" cy="-19.0" r="4" class="fillGold"/>
</g>
<text x="69" y="75" class="num b tW s1" text-anchor="middle">N</text>
<text x="127" y="75" class="num b tW s1" text-anchor="middle">S</text>
<path d="M51.4 58.4 A48 48 0 0 1 62.3 37.9" class="hl thick arrow s1"/>
<text x="98" y="140" class="bn b s1" text-anchor="middle">১. বিকর্ষণ শুরু</text>
<text x="98" y="160" class="bn small s1" text-anchor="middle">প্রবাহ এইমাত্র উল্টেছে</text>
<rect x="196" y="8" width="180" height="168" rx="8" class="fillW sG s2"/>
<line x1="230.0" y1="32.0" x2="342.0" y2="32.0" class="aux thin s2"/>
<polygon points="335.6,32.0 329.1,34.7 329.1,29.3" class="nostroke s2" style="fill:#1b6ca8"/>
<line x1="230.0" y1="51.0" x2="342.0" y2="51.0" class="aux thin s2"/>
<polygon points="335.6,51.0 329.1,53.7 329.1,48.3" class="nostroke s2" style="fill:#1b6ca8"/>
<line x1="230.0" y1="70.0" x2="342.0" y2="70.0" class="aux thin s2"/>
<polygon points="340.6,70.0 334.1,72.7 334.1,67.3" class="nostroke s2" style="fill:#1b6ca8"/>
<line x1="230.0" y1="89.0" x2="342.0" y2="89.0" class="aux thin s2"/>
<polygon points="335.6,89.0 329.1,91.7 329.1,86.3" class="nostroke s2" style="fill:#1b6ca8"/>
<line x1="230.0" y1="108.0" x2="342.0" y2="108.0" class="aux thin s2"/>
<polygon points="335.6,108.0 329.1,110.7 329.1,105.3" class="nostroke s2" style="fill:#1b6ca8"/>
<rect x="202" y="22" width="28" height="96" rx="0" class="fillR sR s2"/>
<rect x="342" y="22" width="28" height="96" rx="0" class="fillA sA s2"/>
<text x="216" y="76" class="num b tR s2" text-anchor="middle">N</text>
<text x="356" y="76" class="num b tA s2" text-anchor="middle">S</text>
<g class="s2" transform="translate(286 70) rotate(45)">
<rect x="-38" y="-13" width="38" height="26" rx="2" class="fillRed"/>
<rect x="0" y="-13" width="38" height="26" rx="2" class="fillBlue"/>
<line x1="-20.5" y1="14.0" x2="-15.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-14.5" y1="14.0" x2="-9.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-8.5" y1="14.0" x2="-3.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-2.5" y1="14.0" x2="2.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="3.5" y1="14.0" x2="8.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="9.5" y1="14.0" x2="14.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="15.5" y1="14.0" x2="20.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<circle cx="-30.0" cy="-19.0" r="4" class="fillGold"/>
</g>
<text x="265.494" y="54.4939" class="num b tW s2" text-anchor="middle">N</text>
<text x="306.506" y="95.5061" class="num b tW s2" text-anchor="middle">S</text>
<path d="M261.3 28.9 A48 48 0 0 1 283.5 22.1" class="hl thick arrow s2"/>
<text x="286" y="140" class="bn b s2" text-anchor="middle">২. বিকর্ষণ + আকর্ষণ</text>
<text x="286" y="160" class="bn small s2" text-anchor="middle">টর্ক ঘোরাচ্ছে</text>
<rect x="384" y="8" width="180" height="168" rx="8" class="fillW sG s3"/>
<line x1="418.0" y1="32.0" x2="530.0" y2="32.0" class="aux thin s3"/>
<polygon points="523.6,32.0 517.1,34.7 517.1,29.3" class="nostroke s3" style="fill:#1b6ca8"/>
<line x1="418.0" y1="51.0" x2="530.0" y2="51.0" class="aux thin s3"/>
<polygon points="523.6,51.0 517.1,53.7 517.1,48.3" class="nostroke s3" style="fill:#1b6ca8"/>
<line x1="418.0" y1="70.0" x2="530.0" y2="70.0" class="aux thin s3"/>
<polygon points="528.6,70.0 522.1,72.7 522.1,67.3" class="nostroke s3" style="fill:#1b6ca8"/>
<line x1="418.0" y1="89.0" x2="530.0" y2="89.0" class="aux thin s3"/>
<polygon points="523.6,89.0 517.1,91.7 517.1,86.3" class="nostroke s3" style="fill:#1b6ca8"/>
<line x1="418.0" y1="108.0" x2="530.0" y2="108.0" class="aux thin s3"/>
<polygon points="523.6,108.0 517.1,110.7 517.1,105.3" class="nostroke s3" style="fill:#1b6ca8"/>
<rect x="390" y="22" width="28" height="96" rx="0" class="fillR sR s3"/>
<rect x="530" y="22" width="28" height="96" rx="0" class="fillA sA s3"/>
<text x="404" y="76" class="num b tR s3" text-anchor="middle">N</text>
<text x="544" y="76" class="num b tA s3" text-anchor="middle">S</text>
<g class="s3" transform="translate(474 70) rotate(90)">
<rect x="-38" y="-13" width="38" height="26" rx="2" class="fillRed"/>
<rect x="0" y="-13" width="38" height="26" rx="2" class="fillBlue"/>
<line x1="-20.5" y1="14.0" x2="-15.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-14.5" y1="14.0" x2="-9.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-8.5" y1="14.0" x2="-3.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-2.5" y1="14.0" x2="2.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="3.5" y1="14.0" x2="8.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="9.5" y1="14.0" x2="14.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="15.5" y1="14.0" x2="20.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<circle cx="-30.0" cy="-19.0" r="4" class="fillGold"/>
</g>
<text x="474" y="46" class="num b tW s3" text-anchor="middle">N</text>
<text x="474" y="104" class="num b tW s3" text-anchor="middle">S</text>
<path d="M485.6 23.4 A48 48 0 0 1 506.1 34.3" class="hl thick arrow s3"/>
<text x="474" y="140" class="bn b s3" text-anchor="middle">৩. টর্ক সবচেয়ে বেশি</text>
<text x="474" y="160" class="bn small s3" text-anchor="middle">আধপাকের অর্ধেক পথ</text>
<rect x="8" y="184" width="180" height="168" rx="8" class="fillW sG s4"/>
<line x1="42.0" y1="208.0" x2="154.0" y2="208.0" class="aux thin s4"/>
<polygon points="147.6,208.0 141.1,210.7 141.1,205.3" class="nostroke s4" style="fill:#1b6ca8"/>
<line x1="42.0" y1="227.0" x2="154.0" y2="227.0" class="aux thin s4"/>
<polygon points="147.6,227.0 141.1,229.7 141.1,224.3" class="nostroke s4" style="fill:#1b6ca8"/>
<line x1="42.0" y1="246.0" x2="154.0" y2="246.0" class="aux thin s4"/>
<polygon points="152.6,246.0 146.1,248.7 146.1,243.3" class="nostroke s4" style="fill:#1b6ca8"/>
<line x1="42.0" y1="265.0" x2="154.0" y2="265.0" class="aux thin s4"/>
<polygon points="147.6,265.0 141.1,267.7 141.1,262.3" class="nostroke s4" style="fill:#1b6ca8"/>
<line x1="42.0" y1="284.0" x2="154.0" y2="284.0" class="aux thin s4"/>
<polygon points="147.6,284.0 141.1,286.7 141.1,281.3" class="nostroke s4" style="fill:#1b6ca8"/>
<rect x="14" y="198" width="28" height="96" rx="0" class="fillR sR s4"/>
<rect x="154" y="198" width="28" height="96" rx="0" class="fillA sA s4"/>
<text x="28" y="252" class="num b tR s4" text-anchor="middle">N</text>
<text x="168" y="252" class="num b tA s4" text-anchor="middle">S</text>
<g class="s4" transform="translate(98 246) rotate(135)">
<rect x="-38" y="-13" width="38" height="26" rx="2" class="fillRed"/>
<rect x="0" y="-13" width="38" height="26" rx="2" class="fillBlue"/>
<line x1="-20.5" y1="14.0" x2="-15.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-14.5" y1="14.0" x2="-9.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-8.5" y1="14.0" x2="-3.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-2.5" y1="14.0" x2="2.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="3.5" y1="14.0" x2="8.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="9.5" y1="14.0" x2="14.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="15.5" y1="14.0" x2="20.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<circle cx="-30.0" cy="-19.0" r="4" class="fillGold"/>
</g>
<text x="118.506" y="230.494" class="num b tW s4" text-anchor="middle">N</text>
<text x="77.4939" y="271.506" class="num b tW s4" text-anchor="middle">S</text>
<path d="M139.1 221.3 A48 48 0 0 1 145.9 243.5" class="hl thick arrow s4"/>
<text x="98" y="316" class="bn b s4" text-anchor="middle">৪. বিপরীত মেরুর টান</text>
<text x="98" y="336" class="bn small s4" text-anchor="middle">ঘোরা চলছে</text>
<rect x="196" y="184" width="180" height="168" rx="8" class="fillW sG s5"/>
<line x1="230.0" y1="208.0" x2="342.0" y2="208.0" class="aux thin s5"/>
<polygon points="335.6,208.0 329.1,210.7 329.1,205.3" class="nostroke s5" style="fill:#1b6ca8"/>
<line x1="230.0" y1="227.0" x2="342.0" y2="227.0" class="aux thin s5"/>
<polygon points="335.6,227.0 329.1,229.7 329.1,224.3" class="nostroke s5" style="fill:#1b6ca8"/>
<line x1="230.0" y1="246.0" x2="342.0" y2="246.0" class="aux thin s5"/>
<polygon points="340.6,246.0 334.1,248.7 334.1,243.3" class="nostroke s5" style="fill:#1b6ca8"/>
<line x1="230.0" y1="265.0" x2="342.0" y2="265.0" class="aux thin s5"/>
<polygon points="335.6,265.0 329.1,267.7 329.1,262.3" class="nostroke s5" style="fill:#1b6ca8"/>
<line x1="230.0" y1="284.0" x2="342.0" y2="284.0" class="aux thin s5"/>
<polygon points="335.6,284.0 329.1,286.7 329.1,281.3" class="nostroke s5" style="fill:#1b6ca8"/>
<rect x="202" y="198" width="28" height="96" rx="0" class="fillR sR s5"/>
<rect x="342" y="198" width="28" height="96" rx="0" class="fillA sA s5"/>
<text x="216" y="252" class="num b tR s5" text-anchor="middle">N</text>
<text x="356" y="252" class="num b tA s5" text-anchor="middle">S</text>
<g class="s5" transform="translate(286 246) rotate(180)">
<rect x="-38" y="-13" width="38" height="26" rx="2" class="fillRed"/>
<rect x="0" y="-13" width="38" height="26" rx="2" class="fillBlue"/>
<line x1="-20.5" y1="14.0" x2="-15.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-14.5" y1="14.0" x2="-9.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-8.5" y1="14.0" x2="-3.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-2.5" y1="14.0" x2="2.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="3.5" y1="14.0" x2="8.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="9.5" y1="14.0" x2="14.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="15.5" y1="14.0" x2="20.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<circle cx="-30.0" cy="-19.0" r="4" class="fillGold"/>
</g>
<text x="315" y="251" class="num b tW s5" text-anchor="middle">N</text>
<text x="257" y="251" class="num b tW s5" text-anchor="middle">S</text>
<text x="286" y="316" class="bn b s5" text-anchor="middle">৫. সাম্যাবস্থান</text>
<text x="286" y="336" class="bn small s5" text-anchor="middle">N–S মুখোমুখি, টর্ক নেই</text>
<rect x="384" y="184" width="180" height="168" rx="8" class="fillY sB s6"/>
<line x1="418.0" y1="208.0" x2="530.0" y2="208.0" class="aux thin s6"/>
<polygon points="523.6,208.0 517.1,210.7 517.1,205.3" class="nostroke s6" style="fill:#1b6ca8"/>
<line x1="418.0" y1="227.0" x2="530.0" y2="227.0" class="aux thin s6"/>
<polygon points="523.6,227.0 517.1,229.7 517.1,224.3" class="nostroke s6" style="fill:#1b6ca8"/>
<line x1="418.0" y1="246.0" x2="530.0" y2="246.0" class="aux thin s6"/>
<polygon points="528.6,246.0 522.1,248.7 522.1,243.3" class="nostroke s6" style="fill:#1b6ca8"/>
<line x1="418.0" y1="265.0" x2="530.0" y2="265.0" class="aux thin s6"/>
<polygon points="523.6,265.0 517.1,267.7 517.1,262.3" class="nostroke s6" style="fill:#1b6ca8"/>
<line x1="418.0" y1="284.0" x2="530.0" y2="284.0" class="aux thin s6"/>
<polygon points="523.6,284.0 517.1,286.7 517.1,281.3" class="nostroke s6" style="fill:#1b6ca8"/>
<rect x="390" y="198" width="28" height="96" rx="0" class="fillR sR s6"/>
<rect x="530" y="198" width="28" height="96" rx="0" class="fillA sA s6"/>
<text x="404" y="252" class="num b tR s6" text-anchor="middle">N</text>
<text x="544" y="252" class="num b tA s6" text-anchor="middle">S</text>
<g class="s6" transform="translate(474 246) rotate(180)">
<rect x="-38" y="-13" width="38" height="26" rx="2" class="fillBlue"/>
<rect x="0" y="-13" width="38" height="26" rx="2" class="fillRed"/>
<line x1="-20.5" y1="14.0" x2="-15.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-14.5" y1="14.0" x2="-9.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-8.5" y1="14.0" x2="-3.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-2.5" y1="14.0" x2="2.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="3.5" y1="14.0" x2="8.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="9.5" y1="14.0" x2="14.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="15.5" y1="14.0" x2="20.5" y2="-14.0" style="stroke:#f7c948;stroke-width:2.6"/>
<circle cx="-30.0" cy="-19.0" r="4" class="fillGold"/>
</g>
<text x="503" y="251" class="num b tW s6" text-anchor="middle">S</text>
<text x="445" y="251" class="num b tW s6" text-anchor="middle">N</text>
<path d="M520.6 257.6 A48 48 0 0 1 509.7 278.1" class="hl thick arrow s6"/>
<text x="474" y="316" class="bn b tB s6" text-anchor="middle">৬. প্রবাহ উল্টাও!</text>
<text x="474" y="336" class="bn small s6" text-anchor="middle">মেরু বদল, আবার বিকর্ষণ</text>
</svg>
:::

::: steps ছবিটি ধাপে ধাপে পড়ো
1. **আনুভূমিক, সমমেরু মুখোমুখি:** কয়েলের N মাথা স্থায়ী চুম্বকের N-এর সামনে, S মাথা S-এর সামনে। দুই পাশেই বিকর্ষণ, তাই কয়েল এই অবস্থান ছেড়ে সরে যেতে চায়।
2. **প্রায় ৪৫° কাত:** বিকর্ষণ দুই মাথাকে দুই দিকে ঠেলছে, টর্ক কয়েলকে ঘোরাচ্ছে।
3. **খাড়া:** কয়েলের N মাথা উপরে। N মাথা চুম্বকের S-এর দিকে আর S মাথা চুম্বকের N-এর দিকে যেতে চায়। এই অবস্থানে টর্ক সবচেয়ে বেশি।
4. **অন্য দিকে কাত:** এখন বিপরীত মেরু কাছে এসে গেছে, আকর্ষণে কয়েল একই দিকে ঘুরে চলে।
5. **আবার আনুভূমিক:** কয়েলের N মাথা চুম্বকের S-এর সামনে। এটি **সাম্যাবস্থান**; তড়িৎ না বদলালে কয়েল এখানেই থেমে যেত।
6. **তড়িৎ উল্টে দাও:** কয়েলের N হয়ে যায় S, আর S হয়ে যায় N। সমমেরু মুখোমুখি, আবার বিকর্ষণ, আবার ঘোরা শুরু। ছবি ১-এর অবস্থাই ফিরে এল, শুধু ফোঁটাওয়ালা মাথাটি এখন অন্য পাশে।
:::

::: concept মোটর কেন কখনো থামে না?
গাধার সামনে লাঠির আগায় গাজর ঝুলিয়ে দিলে গাধা যত এগোয়, গাজরও তত এগিয়ে যায়। কয়েলও সবসময় পরের **স্থায়ী অবস্থানে** পৌঁছাতে চায়। কিন্তু সেখানে পৌঁছানোমাত্র তড়িতের দিক উল্টে দেওয়া হয়, ফলে জায়গাটি আর আরামের থাকে না, উল্টো ঠেলা খেয়ে তাকে পরের অবস্থানের দিকে ছুটতে হয়। প্রতিটি সাম্যাবস্থানে এটি ঘটতে থাকলে ঘোরা আর শেষ হয় না।
:::

::: warn সাম্যাবস্থানে টর্ক নেই, তবু থামে না
কয়েল যখন ঠিক মেরু বরাবর থাকে, তখন দুই বল একই সরলরেখায় পড়ে, তাই ঘোরানোর টর্ক শূন্য। কয়েল এই অবস্থানটুকু পার হয় **ঘূর্ণন গতি জড়তা**র কারণে; সামান্য পেরোলেই বিকর্ষণের টর্ক আবার কাজ শুরু করে।
:::

### কম্যুটেটর (Commutator): তড়িৎ উল্টানোর যান্ত্রিক কৌশল

ঠিক সময়ে হাতে করে ব্যাটারির সংযোগ উল্টানো অসম্ভব, মোটর সেকেন্ডে অনেকবার ঘোরে। তাই কাজটি কয়েল নিজেই ঘুরতে ঘুরতে করে নেয়।

::: formula কম্যুটেটর
যে যান্ত্রিক ব্যবস্থা ঘূর্ণায়মান কয়েলের তড়িৎপ্রবাহের দিক ঠিক সময়ে (সাম্যাবস্থানে) উল্টে দেয়, যাতে তাড়িতচুম্বকটি সবসময় ঘোরার টর্ক পায়, তাকে **কম্যুটেটর** বলে।
:::

**গঠন:** কয়েল যে অক্ষে ঘোরে, তার দুই পাশে কয়েলের তারের দুটি মাথা বসানো থাকে; এরা অক্ষের সাথে ঘোরে। মূল বিদ্যুৎ সরবরাহের দুটি **টার্মিনাল** কিন্তু স্থির থাকে। ঘুরতে ঘুরতে তারের মাথা দুটি টার্মিনাল ছুঁলে কয়েলে তড়িৎ যায়।

::: fig চিত্র: অক্ষ বরাবর তাকিয়ে কম্যুটেটরের কাজ (কমলা ও বেগুনি: কয়েলের তারের দুই মাথার পাত; উপরে + এবং নিচে − টার্মিনাল স্থির)
<svg viewBox="0 0 572 230" width="520" class="anim">
<rect x="6" y="6" width="180" height="218" rx="8" class="fillW sG s1"/>
<g class="s1" transform="translate(96 92) rotate(45)">
<rect x="-70" y="-12" width="70" height="24" rx="2" class="fillRed"/>
<rect x="0" y="-12" width="70" height="24" rx="2" class="fillBlue"/>
<line x1="-52.5" y1="13.0" x2="-47.5" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-35.8" y1="13.0" x2="-30.8" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-19.2" y1="13.0" x2="-14.2" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-2.5" y1="13.0" x2="2.5" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="14.2" y1="13.0" x2="19.2" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="30.8" y1="13.0" x2="35.8" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="47.5" y1="13.0" x2="52.5" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
</g>
<text x="52.8665" y="53.8665" class="num b tW s1" text-anchor="middle">N</text>
<text x="139.134" y="140.134" class="num b tW s1" text-anchor="middle">S</text>
<circle cx="96" cy="92" r="33" class="fillW nostroke s1"/>
<path d="M74.6 104.9 A25.0 25.0 0 0 1 108.9 70.6 L103.2 80.0 A14.0 14.0 0 0 0 84.0 99.2 Z" class="s1" style="fill:#f59e0b"/>
<path d="M117.4 79.1 A25.0 25.0 0 0 1 83.1 113.4 L88.8 104.0 A14.0 14.0 0 0 0 108.0 84.8 Z" class="s1" style="fill:#a78bfa"/>
<circle cx="96" cy="92" r="8" class="fillGray s1"/>
<polygon points="96,66.0 87,51.0 105,51.0" class="fillRed s1"/>
<polygon points="96,118.0 87,133.0 105,133.0" class="fillBlue s1"/>
<text x="112" y="60" class="num b tR s1" text-anchor="start">+</text>
<text x="80" y="135" class="num b tA s1" text-anchor="end">−</text>
<text x="96" y="186" class="bn b s1" text-anchor="middle">ক. ছুঁয়ে আছে</text>
<text x="96" y="207" class="bn small s1" text-anchor="middle">কমলা পাত +, বেগুনি পাত −</text>
<path d="M132.0 29.6 A72 72 0 0 1 161.3 61.6" class="hl thick arrow s1"/>
<rect x="196" y="6" width="180" height="218" rx="8" class="fillGray sG s2"/>
<rect x="216" y="80" width="140" height="24" rx="2" class="fillN s2"/>
<circle cx="286" cy="92" r="33" class="fillW nostroke s2"/>
<path d="M292.0 67.7 A25.0 25.0 0 0 1 292.0 116.3 L289.4 105.6 A14.0 14.0 0 0 0 289.4 78.4 Z" class="s2" style="fill:#f59e0b"/>
<path d="M280.0 116.3 A25.0 25.0 0 0 1 280.0 67.7 L282.6 78.4 A14.0 14.0 0 0 0 282.6 105.6 Z" class="s2" style="fill:#a78bfa"/>
<circle cx="286" cy="92" r="8" class="fillGray s2"/>
<polygon points="286,66.0 277,51.0 295,51.0" class="fillRed s2"/>
<polygon points="286,118.0 277,133.0 295,133.0" class="fillBlue s2"/>
<text x="302" y="60" class="num b tR s2" text-anchor="start">+</text>
<text x="270" y="135" class="num b tA s2" text-anchor="end">−</text>
<text x="286" y="186" class="bn b s2" text-anchor="middle">খ. ফাঁকের মুহূর্ত</text>
<text x="286" y="207" class="bn small s2" text-anchor="middle">স্পর্শ নেই, প্রবাহ নেই</text>
<path d="M322.0 29.6 A72 72 0 0 1 351.3 61.6" class="hl thick arrow s2"/>
<rect x="386" y="6" width="180" height="218" rx="8" class="fillW sG s3"/>
<g class="s3" transform="translate(476 92) rotate(225)">
<rect x="-70" y="-12" width="70" height="24" rx="2" class="fillBlue"/>
<rect x="0" y="-12" width="70" height="24" rx="2" class="fillRed"/>
<line x1="-52.5" y1="13.0" x2="-47.5" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-35.8" y1="13.0" x2="-30.8" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-19.2" y1="13.0" x2="-14.2" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="-2.5" y1="13.0" x2="2.5" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="14.2" y1="13.0" x2="19.2" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="30.8" y1="13.0" x2="35.8" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
<line x1="47.5" y1="13.0" x2="52.5" y2="-13.0" style="stroke:#f7c948;stroke-width:2.6"/>
</g>
<text x="519.134" y="140.134" class="num b tW s3" text-anchor="middle">S</text>
<text x="432.866" y="53.8665" class="num b tW s3" text-anchor="middle">N</text>
<circle cx="476" cy="92" r="33" class="fillW nostroke s3"/>
<path d="M497.4 79.1 A25.0 25.0 0 0 1 463.1 113.4 L468.8 104.0 A14.0 14.0 0 0 0 488.0 84.8 Z" class="s3" style="fill:#f59e0b"/>
<path d="M454.6 104.9 A25.0 25.0 0 0 1 488.9 70.6 L483.2 80.0 A14.0 14.0 0 0 0 464.0 99.2 Z" class="s3" style="fill:#a78bfa"/>
<circle cx="476" cy="92" r="8" class="fillGray s3"/>
<polygon points="476,66.0 467,51.0 485,51.0" class="fillRed s3"/>
<polygon points="476,118.0 467,133.0 485,133.0" class="fillBlue s3"/>
<text x="492" y="60" class="num b tR s3" text-anchor="start">+</text>
<text x="460" y="135" class="num b tA s3" text-anchor="end">−</text>
<text x="476" y="186" class="bn b s3" text-anchor="middle">গ. আবার ছুঁয়েছে</text>
<text x="476" y="207" class="bn small s3" text-anchor="middle">এবার বেগুনি +, কমলা −</text>
<path d="M512.0 29.6 A72 72 0 0 1 541.3 61.6" class="hl thick arrow s3"/>
</svg>
:::

::: steps কম্যুটেটর যেভাবে কাজ করে
1. **প্রথম স্পর্শ:** কমলা পাত + টার্মিনাল ছোঁয়, বেগুনি পাত − টার্মিনাল। তড়িৎ এমন দিকে যায় যে তাড়িতচুম্বকটি বিকর্ষণ খেয়ে ঘোরে।
2. **মাঝের ফাঁক:** পাত দুটি টার্মিনাল থেকে সরে যায়। কয়েলে কোনো তড়িৎপ্রবাহ নেই, তাই চৌম্বক বলও নেই। তবু **ঘূর্ণন গতি জড়তা** কয়েলকে ঘুরিয়ে নেয়।
3. **উল্টো স্পর্শ:** আধপাক ঘোরার পর পাত দুটি জায়গা বদল করেছে। এবার বেগুনি পাত + টার্মিনালে। কয়েলে তড়িৎ উল্টো দিকে বয়, মেরু পাল্টে যায়, আবার বিকর্ষণ।
4. **বারবার একই ঘটনা:** প্রতি আধপাকে একবার করে তড়িৎ উল্টায়, মোটর একই দিকে ঘুরতে থাকে।
:::

::: tip লক্ষ করো
ছবিতে কয়েলের যে মাথাই উপরের দিকে আসুক, সেটিই N হয়ে যাচ্ছে। উপরের মাথা সবসময় ডানের S-এর দিকে ছোটে, নিচের মাথা বাঁয়ের N-এর দিকে। তাই ঘোরার দিক কখনো বদলায় না।
:::

::: fig চিত্র: চলন্ত মোটর। কয়েলের মাথার রং (লাল N, নীল S) প্রতি আধপাকে বদলায় (ওয়েব সংস্করণে ঘোরে)
<svg viewBox="0 0 580 250" width="480">
<rect x="120" y="40" width="50" height="170" rx="0" class="fillR sR"/>
<rect x="410" y="40" width="50" height="170" rx="0" class="fillA sA"/>
<text x="145" y="132" class="num b big tR" text-anchor="middle">N</text>
<text x="435" y="132" class="num b big tA" text-anchor="middle">S</text>
<line x1="170.0" y1="50.0" x2="410.0" y2="50.0" class="aux thin"/>
<polygon points="384.5,50.0 376.4,53.4 376.4,46.6" class="nostroke" style="fill:#1b6ca8"/>
<line x1="170.0" y1="200.0" x2="410.0" y2="200.0" class="aux thin"/>
<polygon points="384.5,200.0 376.4,203.4 376.4,196.6" class="nostroke" style="fill:#1b6ca8"/>
<g>
<animateTransform attributeName="transform" type="rotate" from="0 290 125" to="360 290 125" dur="6s" repeatCount="indefinite"/>
<g transform="translate(290 125) rotate(60)">
<rect x="-75" y="-16" width="75" height="32" style="fill:#e5484d"><animate attributeName="fill" values="#e5484d;#3b82f6;#e5484d" keyTimes="0;0.3333;0.8333" calcMode="discrete" dur="6s" repeatCount="indefinite"/></rect>
<rect x="0" y="-16" width="75" height="32" style="fill:#3b82f6"><animate attributeName="fill" values="#3b82f6;#e5484d;#3b82f6" keyTimes="0;0.3333;0.8333" calcMode="discrete" dur="6s" repeatCount="indefinite"/></rect>
<line x1="-60" y1="17" x2="-56" y2="-17" style="stroke:#f7c948;stroke-width:3"/>
<line x1="-52" y1="17" x2="-48" y2="-17" style="stroke:#f7c948;stroke-width:3"/>
<line x1="-44" y1="17" x2="-40" y2="-17" style="stroke:#f7c948;stroke-width:3"/>
<line x1="-36" y1="17" x2="-32" y2="-17" style="stroke:#f7c948;stroke-width:3"/>
<line x1="32" y1="17" x2="36" y2="-17" style="stroke:#f7c948;stroke-width:3"/>
<line x1="40" y1="17" x2="44" y2="-17" style="stroke:#f7c948;stroke-width:3"/>
<line x1="48" y1="17" x2="52" y2="-17" style="stroke:#f7c948;stroke-width:3"/>
<line x1="56" y1="17" x2="60" y2="-17" style="stroke:#f7c948;stroke-width:3"/>
</g>
<circle cx="290" cy="125" r="33" class="fillW nostroke"/>
<path d="M266.0 131.9 A25.0 25.0 0 0 1 308.0 107.6 L300.1 115.3 A14.0 14.0 0 0 0 276.5 128.9 Z" class="" style="fill:#f59e0b"/>
<path d="M314.0 118.1 A25.0 25.0 0 0 1 272.0 142.4 L279.9 134.7 A14.0 14.0 0 0 0 303.5 121.1 Z" class="" style="fill:#a78bfa"/>
<circle cx="290" cy="125" r="8" class="fillGray "/>
</g>
<polygon points="290,99.0 281,84.0 299,84.0" class="fillRed "/>
<polygon points="290,151.0 281,166.0 299,166.0" class="fillBlue "/>
<text x="290" y="24" class="bn tR" text-anchor="middle">টার্মিনাল (+)</text>
<line x1="290.0" y1="29.0" x2="290.0" y2="84.0" class="lead"/>
<text x="290" y="240" class="bn tA" text-anchor="middle">টার্মিনাল (−)</text>
<line x1="290.0" y1="226.0" x2="290.0" y2="167.0" class="lead"/>
<text x="104" y="64" class="bn" text-anchor="end">স্থায়ী চুম্বক</text>
<line x1="107.0" y1="60.0" x2="124.0" y2="62.0" class="lead"/>
<text x="208" y="24" class="bn" text-anchor="middle">কয়েল</text>
<line x1="212.0" y1="29.0" x2="250.0" y2="66.0" class="lead"/>
<text x="200" y="240" class="bn" text-anchor="middle">কম্যুটেটর</text>
<line x1="205.0" y1="226.0" x2="272.0" y2="136.0" class="lead"/>
<path d="M352 65 A86 86 0 0 1 375 112" class="hl thick arrow"/>
</svg>
:::

::: warn ব্যাটারির তড়িৎ উল্টায় না
ব্যাটারি থেকে সবসময় একমুখী (ডিসি) তড়িৎই আসে। দিক উল্টায় শুধু **কয়েলের ভেতরে**, কারণ কয়েলের কোন মাথা কোন টার্মিনাল ছুঁয়ে আছে, তা প্রতি আধপাকে বদলে যায়। তাই কয়েলের নিজের দিক থেকে দেখলে প্রবাহটি **পরিবর্তী**: একবার এদিকে, একবার ওদিকে।
:::
