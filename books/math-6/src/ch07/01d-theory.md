### সম্পাদ্য ৩: রেখাংশকে সমদ্বিখণ্ডিত করা

::: concept সমদ্বিখণ্ডন মানে সমান দুই ভাগ
একটা ফিতা দুই বন্ধু সমান ভাগে নিতে চাইলে ফিতার দুই মাথা এক করে ভাঁজ করো; ভাঁজের জায়গাটাই ঠিক মাঝখান। রেখাংশকেও এভাবে **সমান দুই ভাগে** ভাগ করাকে বলে *সমদ্বিখণ্ডিত করা*, আর মাঝের বিন্দুটি হলো *মধ্যবিন্দু*। খাতার রেখাংশ তো ভাঁজ করা যায় না, তাই মাঝখান খুঁজে দেয় কম্পাস।
:::

::: formula সম্পাদ্য ৩
$AB$ একটি নির্দিষ্ট রেখাংশ। একে **সমদ্বিখণ্ডিত** করতে হবে, অর্থাৎ $AB$-এর উপর এমন বিন্দু $O$ বের করতে হবে যেন
$$AO=OB=\dfrac{1}{2}AB$$
:::

::: fig চিত্র: $AB$ রেখাংশের সমদ্বিখণ্ডন
<svg viewBox="0 11 376 310" width="340" class="anim">
<line x1="50" y1="165.7" x2="326" y2="165.7" pathLength="1" class="draw thick s1"/>
<circle cx="50" cy="165.7" r="3" class="dot s1"/>
<circle cx="326" cy="165.7" r="3" class="dot s1"/>
<text x="36" y="171.7" class="lbl s1" text-anchor="middle">A</text>
<text x="340" y="171.7" class="lbl s1" text-anchor="middle">B</text>
<path d="M211.8 78.2 A184 184 0 0 0 157.1 16.1" pathLength="1" class="draw arc s2"/>
<path d="M157.1 315.3 A184 184 0 0 0 211.8 253.2" pathLength="1" class="draw arc s2"/>
<path d="M218.9 16.1 A184 184 0 0 0 164.2 78.2" pathLength="1" class="draw arc sD s3"/>
<path d="M164.2 253.2 A184 184 0 0 0 218.9 315.3" pathLength="1" class="draw arc sD s3"/>
<circle cx="188" cy="44" r="3" class="dot s4"/>
<circle cx="188" cy="287.4" r="3" class="dot s4"/>
<text x="206" y="48" class="lbl s4" text-anchor="start">D</text>
<text x="206" y="293.4" class="lbl s4" text-anchor="start">C</text>
<line x1="188" y1="44" x2="188" y2="287.4" class="dash aux s5"/>
<circle cx="188" cy="165.7" r="3" class="dot s6"/>
<text x="201" y="157.7" class="lbl s6" text-anchor="middle">O</text>
<line x1="117" y1="171.7" x2="121" y2="159.7" class="hl s6"/>
<line x1="255" y1="171.7" x2="259" y2="159.7" class="hl s6"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. $AB$ রেখাংশ আঁকো।
2. $A$-কে কেন্দ্র করে $AB$-এর **অর্ধেকের বেশি** ব্যাসার্ধ নিয়ে $AB$-এর দুই পাশে দুটি বৃত্তচাপ আঁকো।
3. ফাঁক না বদলে, $B$-কে কেন্দ্র করে **একই ব্যাসার্ধ** নিয়ে $AB$-এর দুই পাশে আরও দুটি বৃত্তচাপ আঁকো। চাপগুলো পরস্পরকে $C$ ও $D$ বিন্দুতে ছেদ করে।
4. $C$ ও $D$ যোগ করো। $CD$ রেখাংশ $AB$-কে $O$ বিন্দুতে ছেদ করে। $O$ বিন্দুতেই $AB$ সমদ্বিখণ্ডিত হলো।

#### কেন $O$ ঠিক মাঝখানে?

::: fig চিত্র: চারটি নীল রেখাংশই সমান (একই ব্যাসার্ধ)
<svg viewBox="0 9 450 261" width="380" class="anim">
<polygon points="50,139.8 170,34 170,245.7" class="fillA nostroke s3"/>
<polygon points="290,139.8 170,34 170,245.7" class="fillB nostroke s3"/>
<line x1="50" y1="139.8" x2="290" y2="139.8" class="thick"/>
<circle cx="50" cy="139.8" r="3" class="dot "/>
<circle cx="290" cy="139.8" r="3" class="dot "/>
<text x="36" y="145.8" class="lbl" text-anchor="middle">A</text>
<text x="304" y="145.8" class="lbl" text-anchor="middle">B</text>
<line x1="50" y1="139.8" x2="170" y2="245.7" pathLength="1" class="draw aux s1"/>
<line x1="106" y1="197.2" x2="114" y2="188.2" class="aux s1"/>
<line x1="50" y1="139.8" x2="170" y2="34" pathLength="1" class="draw aux s1"/>
<line x1="114" y1="91.4" x2="106" y2="82.4" class="aux s1"/>
<line x1="290" y1="139.8" x2="170" y2="245.7" pathLength="1" class="draw aux s1"/>
<line x1="226" y1="188.2" x2="234" y2="197.2" class="aux s1"/>
<line x1="290" y1="139.8" x2="170" y2="34" pathLength="1" class="draw aux s1"/>
<line x1="234" y1="82.4" x2="226" y2="91.4" class="aux s1"/>
<line x1="170" y1="245.7" x2="170" y2="34" class="dash hl s2"/>
<circle cx="170" cy="245.7" r="3" class="dot "/>
<circle cx="170" cy="34" r="3" class="dot "/>
<circle cx="170" cy="139.8" r="3" class="dot s2"/>
<text x="170" y="24" class="lbl" text-anchor="middle">D</text>
<text x="170" y="265.7" class="lbl" text-anchor="middle">C</text>
<text x="182" y="131.8" class="lbl s2" text-anchor="middle">O</text>
<text x="330" y="42" class="bn tB s2" text-anchor="start">CD বরাবর ভাঁজ</text>
<text x="330" y="62" class="bn tB s2" text-anchor="start">করলে A গিয়ে</text>
<text x="330" y="82" class="bn tB s2" text-anchor="start">B-এর উপর পড়ে</text>
</svg>
:::

1. চারটি চাপই একই ব্যাসার্ধে আঁকা, তাই $AC=BC$ এবং $AD=BD$।
2. অর্থাৎ $CD$-এর বাম পাশের ছবি আর ডান পাশের ছবি হুবহু এক মাপের, আয়নায় দেখা ছবির মতো।
3. তাই $CD$ বরাবর কাগজ ভাঁজ করলে $A$ বিন্দু ঠিক $B$ বিন্দুর উপর পড়ে, আর $O$ থাকে ভাঁজের উপরেই।
4. তখন $AO$ রেখাংশ $OB$-এর সঙ্গে মিলে যায়। সুতরাং $AO=OB$।

একটি পাতলা কাগজে এঁকে, $CD$ বরাবর ভাঁজ করে আলোর সামনে ধরো; নিজের চোখেই মিলটা দেখতে পাবে।

#### ব্যাসার্ধ কেন অর্ধেকের বেশি?

::: fig চিত্র: তিন রকম ব্যাসার্ধে কী হয়
<svg viewBox="0 17 544 212" width="510">
<line x1="24" y1="100" x2="156" y2="100" class="thick"/>
<circle cx="24" cy="100" r="3" class="dot "/>
<circle cx="156" cy="100" r="3" class="dot "/>
<text x="22" y="120" class="lbl" text-anchor="middle">A</text>
<text x="158" y="120" class="lbl" text-anchor="middle">B</text>
<path d="M44.7 138.8 A44 44 0 0 0 44.7 61.2" class="arc"/>
<path d="M135.3 61.2 A44 44 0 0 0 135.3 138.8" class="arc sD"/>
<text x="90" y="204" class="bn b" text-anchor="middle">ব্যাসার্ধ &lt; অর্ধেক</text>
<text x="90" y="224" class="bn tR" text-anchor="middle">চাপ মেলে না</text>
<line x1="206" y1="100" x2="338" y2="100" class="thick"/>
<circle cx="206" cy="100" r="3" class="dot "/>
<circle cx="338" cy="100" r="3" class="dot "/>
<text x="204" y="120" class="lbl" text-anchor="middle">A</text>
<text x="340" y="120" class="lbl" text-anchor="middle">B</text>
<path d="M237 158.3 A66 66 0 0 0 237 41.7" class="arc"/>
<path d="M307 41.7 A66 66 0 0 0 307 158.3" class="arc sD"/>
<text x="272" y="204" class="bn b" text-anchor="middle">ব্যাসার্ধ = অর্ধেক</text>
<text x="272" y="224" class="bn tR" text-anchor="middle">একটিমাত্র বিন্দুতে ছোঁয়</text>
<circle cx="272" cy="100" r="3" class="dot "/>
<line x1="388" y1="100" x2="520" y2="100" class="thick"/>
<circle cx="388" cy="100" r="3" class="dot "/>
<circle cx="520" cy="100" r="3" class="dot "/>
<text x="386" y="120" class="lbl" text-anchor="middle">A</text>
<text x="522" y="120" class="lbl" text-anchor="middle">B</text>
<path d="M429.3 177.7 A88 88 0 0 0 429.3 22.3" class="arc"/>
<path d="M478.7 22.3 A88 88 0 0 0 478.7 177.7" class="arc sD"/>
<text x="454" y="204" class="bn b" text-anchor="middle">ব্যাসার্ধ &gt; অর্ধেক</text>
<text x="454" y="224" class="bn tC" text-anchor="middle">দুই বিন্দুতে ছেদ করে</text>
<circle cx="454" cy="41.8" r="3" class="dot "/>
<circle cx="454" cy="158.2" r="3" class="dot "/>
<line x1="454" y1="41.8" x2="454" y2="158.2" class="dash aux"/>
</svg>
:::

$AB=6$ সেমি হলে অর্ধেক $3$ সেমি। $A$ থেকে $2$ সেমি আর $B$ থেকে $2$ সেমি এগোলে মাঝে $6-2-2=2$ সেমি ফাঁকা থেকে যায়, তাই চাপ দুটি মেলে না। ব্যাসার্ধ $3$ সেমির বেশি (যেমন $4$ সেমি) নিলে তবেই উপরে ও নিচে দুটি ছেদবিন্দু পাওয়া যায়।

::: tip ব্যাসার্ধ বাছার সহজ উপায়
অর্ধেক কত, তা মাপার দরকার নেই। চোখে দেখে মাঝখান পেরিয়ে যায় এমন ফাঁক নাও। এমনকি পুরো $AB$-এর সমান ফাঁক নিলেও কাজ হবে। আসল শর্ত দুটি: ফাঁক **অর্ধেকের বেশি**, আর $A$ ও $B$ দুই জায়গাতেই **একই**।
:::

::: warn
$A$ থেকে চাপ আঁকার পর কম্পাসের ফাঁক বদলে গেলে $O$ আর মাঝখানে পড়বে না; যে দিকে ফাঁক ছোট, সেদিকে সরে যাবে।
:::

::: task কাজ ১ (পাঠ্যবই পৃষ্ঠা ১২৮)
রুলারের সাহায্যে $7$ সেমি একটি রেখাংশ আঁকো। রুলার ও কম্পাসের সাহায্যে একে সমদ্বিখণ্ডিত করো। ভাগ দুটি মেপে দেখো সমান হয়েছে কি না।

::: sol
::: fig চিত্র: $7$ সেমি রেখাংশের সমদ্বিখণ্ডন
<svg viewBox="0 8 394 309" width="360" class="anim">
<line x1="50" y1="162.8" x2="344" y2="162.8" pathLength="1" class="draw thick s1"/>
<circle cx="50" cy="162.8" r="3" class="dot s1"/>
<circle cx="344" cy="162.8" r="3" class="dot s1"/>
<text x="36" y="168.8" class="lbl s1" text-anchor="middle">A</text>
<text x="358" y="168.8" class="lbl s1" text-anchor="middle">B</text>
<path d="M220 80.1 A189 189 0 0 0 166.5 14" pathLength="1" class="draw arc s2"/>
<path d="M166.5 311.6 A189 189 0 0 0 220 245.5" pathLength="1" class="draw arc s2"/>
<path d="M227.5 14 A189 189 0 0 0 174 80.1" pathLength="1" class="draw arc sD s3"/>
<path d="M174 245.5 A189 189 0 0 0 227.5 311.6" pathLength="1" class="draw arc sD s3"/>
<circle cx="197" cy="44" r="3" class="dot s4"/>
<circle cx="197" cy="281.6" r="3" class="dot s4"/>
<text x="215" y="48" class="lbl s4" text-anchor="start">D</text>
<text x="215" y="287.6" class="lbl s4" text-anchor="start">C</text>
<line x1="197" y1="44" x2="197" y2="281.6" class="dash aux s5"/>
<circle cx="197" cy="162.8" r="3" class="dot s6"/>
<text x="210" y="154.8" class="lbl s6" text-anchor="middle">O</text>
<line x1="121.5" y1="168.8" x2="125.5" y2="156.8" class="hl s6"/>
<line x1="268.5" y1="168.8" x2="272.5" y2="156.8" class="hl s6"/>
<text x="123.5" y="186.8" class="bn tB s7" text-anchor="middle">3.5 সেমি</text>
<text x="270.5" y="186.8" class="bn tB s7" text-anchor="middle">3.5 সেমি</text>
</svg>
:::

1. রুলার দিয়ে $AB=7$ সেমি আঁকো। এর অর্ধেক $7\div 2=3.5$ সেমি। তাই ব্যাসার্ধ $3.5$ সেমির বেশি নিতে হবে; ধরো $4.5$ সেমি।
2. $A$-কে কেন্দ্র করে $4.5$ সেমি ব্যাসার্ধে $AB$-এর দুই পাশে দুটি বৃত্তচাপ আঁকো।
3. $B$-কে কেন্দ্র করে একই ব্যাসার্ধে দুই পাশে দুটি বৃত্তচাপ আঁকো। চাপগুলো $C$ ও $D$ বিন্দুতে ছেদ করে।
4. $C$, $D$ যোগ করো। $CD$ রেখাংশ $AB$-কে $O$ বিন্দুতে ছেদ করে।
5. **মেপে দেখা:** রুলারে $AO=3.5$ সেমি, $OB=3.5$ সেমি। যোগফল $3.5+3.5=7$ সেমি, মিলে গেল।

**উত্তর:** ভাগ দুটি সমান; প্রতিটি $3.5$ সেমি।
:::
:::

::: task কাজ ২ (পাঠ্যবই পৃষ্ঠা ১২৮)
রুলারের সাহায্যে $8$ সেমি একটি রেখাংশ আঁকো। রুলার ও কম্পাসের সাহায্যে একে সমান চার ভাগে ভাগ করো।

::: sol
**বুদ্ধি:** একবার সমদ্বিখণ্ডিত করলে $2$ ভাগ। প্রতিটি ভাগকে আবার সমদ্বিখণ্ডিত করলে $2\times 2=4$ ভাগ।

::: fig চিত্র: $8$ সেমি রেখাংশকে সমান চার ভাগ
<svg viewBox="0 7 460 338" width="340" class="anim">
<line x1="46" y1="176" x2="414" y2="176" pathLength="1" class="draw thick s1"/>
<path d="M248.6 67 A230 230 0 0 0 207.3 12.1" pathLength="1" class="draw arc s2"/>
<path d="M211.4 285 A230 230 0 0 0 252.7 339.9" pathLength="1" class="draw arc sD s2"/>
<path d="M207.3 339.9 A230 230 0 0 0 248.6 285" pathLength="1" class="draw arc s2"/>
<path d="M252.7 12.1 A230 230 0 0 0 211.4 67" pathLength="1" class="draw arc sD s2"/>
<line x1="230" y1="38" x2="230" y2="314" class="dash aux s3"/>
<circle cx="230" cy="38" r="2.5" class="dot s2"/>
<circle cx="230" cy="314" r="2.5" class="dot s2"/>
<path d="M160.6 99.1 A138 138 0 0 0 109.7 53.6" pathLength="1" class="draw arc s4"/>
<path d="M115.4 252.9 A138 138 0 0 0 166.3 298.4" pathLength="1" class="draw arc sD s4"/>
<path d="M109.7 298.4 A138 138 0 0 0 160.6 252.9" pathLength="1" class="draw arc s4"/>
<path d="M166.3 53.6 A138 138 0 0 0 115.4 99.1" pathLength="1" class="draw arc sD s4"/>
<line x1="138" y1="73.1" x2="138" y2="278.9" class="dash aux s5"/>
<circle cx="138" cy="73.1" r="2.5" class="dot s4"/>
<circle cx="138" cy="278.9" r="2.5" class="dot s4"/>
<path d="M344.6 99.1 A138 138 0 0 0 293.7 53.6" pathLength="1" class="draw arc s6"/>
<path d="M299.4 252.9 A138 138 0 0 0 350.3 298.4" pathLength="1" class="draw arc sD s6"/>
<path d="M293.7 298.4 A138 138 0 0 0 344.6 252.9" pathLength="1" class="draw arc s6"/>
<path d="M350.3 53.6 A138 138 0 0 0 299.4 99.1" pathLength="1" class="draw arc sD s6"/>
<line x1="322" y1="73.1" x2="322" y2="278.9" class="dash aux s7"/>
<circle cx="322" cy="73.1" r="2.5" class="dot s6"/>
<circle cx="322" cy="278.9" r="2.5" class="dot s6"/>
<circle cx="46" cy="176" r="3" class="dot s1"/>
<circle cx="414" cy="176" r="3" class="dot s1"/>
<circle cx="230" cy="176" r="3" class="dot s3"/>
<circle cx="138" cy="176" r="3" class="dot s5"/>
<circle cx="322" cy="176" r="3" class="dot s7"/>
<text x="32" y="182" class="lbl s1" text-anchor="middle">A</text>
<text x="428" y="182" class="lbl s1" text-anchor="middle">B</text>
<text x="242" y="168" class="lbl s3" text-anchor="middle">O</text>
<text x="150" y="168" class="lbl s5" text-anchor="middle">P</text>
<text x="334" y="168" class="lbl s7" text-anchor="middle">Q</text>
<text x="244" y="40" class="lbl s2" text-anchor="start">D</text>
<text x="244" y="320" class="lbl s2" text-anchor="start">C</text>
<text x="92" y="198" class="bn tB s8" text-anchor="middle">2 সেমি</text>
<text x="184" y="198" class="bn tB s8" text-anchor="middle">2 সেমি</text>
<text x="276" y="198" class="bn tB s8" text-anchor="middle">2 সেমি</text>
<text x="368" y="198" class="bn tB s8" text-anchor="middle">2 সেমি</text>
</svg>
:::

1. রুলার দিয়ে $AB=8$ সেমি আঁকো।
2. $A$ ও $B$-কে কেন্দ্র করে $4$ সেমির বেশি একই ব্যাসার্ধ (ধরো $5$ সেমি) নিয়ে দুই পাশে চাপ আঁকো। চাপগুলো $C$ ও $D$-তে ছেদ করে। $CD$ যোগ করে মধ্যবিন্দু $O$ পাও। এখন $AO=OB=8\div 2=4$ সেমি।
3. এবার $AO$-কে সমদ্বিখণ্ডিত করো: $A$ ও $O$-কে কেন্দ্র করে $2$ সেমির বেশি একই ব্যাসার্ধ (ধরো $3$ সেমি) নিয়ে চাপ আঁকো, ছেদবিন্দু দুটি যোগ করো। মধ্যবিন্দু $P$ পাও।
4. একইভাবে $O$ ও $B$-কে কেন্দ্র করে $OB$-কে সমদ্বিখণ্ডিত করো। মধ্যবিন্দু $Q$ পাও।
5. **মেপে দেখা:** $AP=PO=OQ=QB=4\div 2=2$ সেমি এবং $2+2+2+2=8$ সেমি।

**উত্তর:** $P$, $O$, $Q$ বিন্দুতে $AB$ সমান চার ভাগে ভাগ হয়েছে; প্রতিটি ভাগ $2$ সেমি।
:::
:::

::: steps তিন সম্পাদ্যের সারকথা
1. **সম্পাদ্য ১ (মাপ দেওয়া):** রুলার থেকে মাপ কম্পাসে তোলো, রেখায় বসাও।
2. **সম্পাদ্য ২ (রেখাংশ দেওয়া):** রেখাংশ থেকে সরাসরি মাপ কম্পাসে তোলো, রশ্মিতে বসাও।
3. **সম্পাদ্য ৩ (সমান দুই ভাগ):** দুই প্রান্ত থেকে একই ফাঁকে (অর্ধেকের বেশি) চাপ আঁকো, ছেদবিন্দু যোগ করো।
:::
