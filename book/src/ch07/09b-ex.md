::: q ৯
রম্বসের একটি বাহু এবং একটি কর্ণের দৈর্ঘ্য দেওয়া আছে। রম্বসটি আঁকো।
:::
::: sol
**ভাবনা:** কর্ণটি রম্বসকে দুইটি ত্রিভুজে ভাগ করে। প্রতিটি ত্রিভুজের তিন বাহু জানা: $a$, $a$ ও $d$। তাই কর্ণের দুই পাশে একই মাপের দুইটি ত্রিভুজ আঁকলেই রম্বস পাওয়া যায়।

**বিশেষ নির্বচন:** মনে করি, একটি রম্বসের বাহুর দৈর্ঘ্য $a$ এবং একটি কর্ণের দৈর্ঘ্য $d$ দেওয়া আছে। রম্বসটি আঁকতে হবে।

::: fig চিত্র: বাহু $a$ ও কর্ণ $d$ থেকে রম্বস $ABCD$ অঙ্কন
<svg viewBox="0 0 370 290" width="350" class="anim">
<text x="18" y="25" class="lbl" text-anchor="middle">a</text>
<line x1="30" y1="20" x2="155" y2="20" class="thick"/>
<path d="M30 16 v8 M155 16 v8" class="thin"/>
<text x="18" y="49" class="lbl" text-anchor="middle">d</text>
<line x1="30" y1="44" x2="230" y2="44" class="thick"/>
<path d="M30 40 v8 M230 40 v8" class="thin"/>
<polygon points="75,170 175,245 275,170 175,95" class="fillA s4"/>
<line x1="75" y1="170" x2="335" y2="170" class="arrow s1"/>
<text x="347" y="175" class="lbl s1" text-anchor="middle">X</text>
<path d="M 274.7 181 A 200 200 0 0 0 274.7 159" pathLength="1" class="arc s1 draw"/>
<circle cx="75" cy="170" r="2.5" class="dot s1"/>
<circle cx="275" cy="170" r="2.5" class="dot s1"/>
<text x="62" y="175" class="lbl s1" text-anchor="middle">A</text>
<text x="289" y="187" class="lbl s1" text-anchor="middle">C</text>
<text x="175" y="163" class="lbl s1" text-anchor="middle">d</text>
<path d="M 190.2 121.4 A 125 125 0 0 0 153.9 73" pathLength="1" class="arc s2 draw"/>
<path d="M 153.9 267 A 125 125 0 0 0 190.2 218.6" pathLength="1" class="arc s2 draw"/>
<path d="M 196.1 73 A 125 125 0 0 0 159.8 121.4" pathLength="1" class="arc s3 draw"/>
<path d="M 159.8 218.6 A 125 125 0 0 0 196.1 267" pathLength="1" class="arc s3 draw"/>
<circle cx="175" cy="245" r="2.5" class="dot s3"/>
<circle cx="175" cy="95" r="2.5" class="dot s3"/>
<text x="175" y="268" class="lbl s3" text-anchor="middle">B</text>
<text x="175" y="82" class="lbl s3" text-anchor="middle">D</text>
<line x1="75" y1="170" x2="175" y2="245" pathLength="1" class="thick s4 draw"/>
<text x="115" y="221.5" class="lbl s4" text-anchor="middle">a</text>
<line x1="175" y1="245" x2="275" y2="170" pathLength="1" class="thick s4 draw"/>
<text x="235" y="221.5" class="lbl s4" text-anchor="middle">a</text>
<line x1="275" y1="170" x2="175" y2="95" pathLength="1" class="thick s4 draw"/>
<text x="235" y="127.5" class="lbl s4" text-anchor="middle">a</text>
<line x1="175" y1="95" x2="75" y2="170" pathLength="1" class="thick s4 draw"/>
<text x="115" y="127.5" class="lbl s4" text-anchor="middle">a</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. যেকোনো রশ্মি $AX$ থেকে $AC=d$ কেটে নিই।
2. $A$ বিন্দুকে কেন্দ্র করে $a$-এর সমান ব্যাসার্ধ নিয়ে $AC$-এর উভয় পাশে দুইটি বৃত্তচাপ আঁকি।
3. $C$ বিন্দুকে কেন্দ্র করে একই ব্যাসার্ধ $a$ নিয়ে $AC$-এর উভয় পাশে আরও দুইটি বৃত্তচাপ আঁকি। এগুলো আগের চাপ দুইটিকে $B$ ও $D$ বিন্দুতে ছেদ করে।
4. $A,B$; $B,C$; $C,D$ এবং $D,A$ যোগ করি।

তাহলে, $ABCD$-ই উদ্দিষ্ট রম্বস।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AB=AD=a$ | $A$ কেন্দ্রিক চাপের ব্যাসার্ধ |
| ২. $CB=CD=a$ | $C$ কেন্দ্রিক চাপের ব্যাসার্ধ |
| ৩. $AB=BC=CD=DA=a$, তাই $ABCD$ একটি রম্বস | চার বাহু সমান |
| ৪. কর্ণ $AC=d$ | অঙ্কন অনুসারে |

অতএব, $ABCD$-ই নির্ণেয় রম্বস। **(প্রমাণিত)**

::: warn অঙ্কনের শর্ত
$\triangle ABC$-এর দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড় হতে হবে, অর্থাৎ $a+a>d$ বা $d<2a$। তা না হলে চাপগুলো ছেদ করে চতুর্ভুজ তৈরি করবে না।
:::
:::

::: q ১০
রম্বসের দুইটি কর্ণের দৈর্ঘ্য দেওয়া আছে। রম্বসটি আঁকো।
:::
::: sol
**ভাবনা:** রম্বসের কর্ণ দুইটি পরস্পরকে **সমকোণে সমদ্বিখণ্ডিত** করে। তাই এক কর্ণের লম্বসমদ্বিখণ্ডকের উপর অন্য কর্ণের অর্ধেক করে দুই দিকে বসালেই বাকি দুই শীর্ষ পাওয়া যায়।

**বিশেষ নির্বচন:** মনে করি, একটি রম্বসের দুইটি কর্ণের দৈর্ঘ্য $a$ ও $b$ দেওয়া আছে। রম্বসটি আঁকতে হবে।

::: fig চিত্র: দুই কর্ণ $a$ ও $b$ থেকে রম্বস $ABCD$ অঙ্কন
<svg viewBox="0 0 370 345" width="350" class="anim">
<text x="18" y="21" class="lbl" text-anchor="middle">a</text>
<line x1="30" y1="16" x2="230" y2="16" class="thick"/>
<path d="M30 12 v8 M230 12 v8" class="thin"/>
<text x="18" y="71" class="lbl" text-anchor="middle">b</text>
<line x1="30" y1="66" x2="170" y2="66" class="thick"/>
<path d="M30 62 v8 M170 62 v8" class="thin"/>
<path d="M 102.7 43.9 A 76 76 0 0 0 96.5 29.2" pathLength="1" class="arc s3 draw"/>
<path d="M 96.5 102.8 A 76 76 0 0 0 102.7 88.1" pathLength="1" class="arc s3 draw"/>
<path d="M 97.3 88.1 A 76 76 0 0 0 103.5 102.8" pathLength="1" class="arc s3 draw"/>
<path d="M 103.5 29.2 A 76 76 0 0 0 97.3 43.9" pathLength="1" class="arc s3 draw"/>
<line x1="100" y1="29" x2="100" y2="103" pathLength="1" class="aux s3 draw"/>
<text x="68" y="87" class="lbl small s3" text-anchor="middle">b/2</text>
<polygon points="75,210 175,280 275,210 175,140" class="fillA s5"/>
<line x1="75" y1="210" x2="335" y2="210" class="arrow s1"/>
<text x="347" y="215" class="lbl s1" text-anchor="middle">X</text>
<path d="M 274.7 221 A 200 200 0 0 0 274.7 199" pathLength="1" class="arc s1 draw"/>
<circle cx="75" cy="210" r="2.5" class="dot s1"/>
<circle cx="275" cy="210" r="2.5" class="dot s1"/>
<text x="62" y="215" class="lbl s1" text-anchor="middle">A</text>
<text x="289" y="227" class="lbl s1" text-anchor="middle">C</text>
<path d="M 184.1 128.8 A 136 136 0 0 0 164.8 107.9" pathLength="1" class="arc s2 draw"/>
<path d="M 185.2 107.9 A 136 136 0 0 0 165.9 128.8" pathLength="1" class="arc s2 draw"/>
<path d="M 164.8 312.1 A 136 136 0 0 0 184.1 291.2" pathLength="1" class="arc s2 draw"/>
<path d="M 165.9 291.2 A 136 136 0 0 0 185.2 312.1" pathLength="1" class="arc s2 draw"/>
<line x1="175" y1="100" x2="175" y2="320" pathLength="1" class="aux s2 draw"/>
<text x="189" y="107" class="lbl s2" text-anchor="middle">M</text>
<text x="189" y="327" class="lbl s2" text-anchor="middle">N</text>
<circle cx="175" cy="210" r="2.5" class="dot s2"/>
<text x="163" y="226" class="lbl s2" text-anchor="middle">O</text>
<path d="M 184 210 L 184 201 L 175 201" class="thin s2"/>
<path d="M 164 279.1 A 70 70 0 0 0 186 279.1" pathLength="1" class="arc s4 draw"/>
<path d="M 186 140.9 A 70 70 0 0 0 164 140.9" pathLength="1" class="arc s4 draw"/>
<circle cx="175" cy="280" r="2.5" class="dot s4"/>
<circle cx="175" cy="140" r="2.5" class="dot s4"/>
<text x="191" y="294" class="lbl s4" text-anchor="middle">B</text>
<text x="191" y="137" class="lbl s4" text-anchor="middle">D</text>
<text x="160" y="180" class="lbl small s4" text-anchor="middle">b/2</text>
<text x="125" y="204" class="lbl small s2" text-anchor="middle">a/2</text>
<line x1="75" y1="210" x2="175" y2="280" pathLength="1" class="thick s5 draw"/>
<line x1="175" y1="280" x2="275" y2="210" pathLength="1" class="thick s5 draw"/>
<line x1="275" y1="210" x2="175" y2="140" pathLength="1" class="thick s5 draw"/>
<line x1="175" y1="140" x2="75" y2="210" pathLength="1" class="thick s5 draw"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. যেকোনো রশ্মি $AX$ থেকে $AC=a$ কেটে নিই।
2. $A$ ও $C$-কে কেন্দ্র করে $\dfrac a2$-এর বেশি একই ব্যাসার্ধ নিয়ে $AC$-এর উভয় পাশে চাপ এঁকে $AC$-এর লম্বসমদ্বিখণ্ডক $MN$ আঁকি। $MN$ রেখা $AC$-কে $O$ বিন্দুতে ছেদ করে।
3. একইভাবে $b$ রেখাংশকে সমদ্বিখণ্ডিত করে $\dfrac b2$ নির্ণয় করি।
4. $O$-কে কেন্দ্র করে $\dfrac b2$ ব্যাসার্ধ নিয়ে $AC$-এর দুই পাশে চাপ আঁকি। চাপ দুইটি $ON$ ও $OM$-কে যথাক্রমে $B$ ও $D$ বিন্দুতে ছেদ করে।
5. $A,B$; $B,C$; $C,D$ এবং $D,A$ যোগ করি।

তাহলে, $ABCD$-ই উদ্দিষ্ট রম্বস।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OA=OC=\dfrac a2$, $OB=OD=\dfrac b2$ | অঙ্কন অনুসারে |
| ২. $\angle AOB=\angle BOC=\angle COD=\angle DOA=90^\circ$ | $MN\perp AC$ |
| ৩. $\triangle AOB\cong\triangle COB\cong\triangle COD\cong\triangle AOD$ | বাহু-কোণ-বাহু: বাহু $\dfrac a2$ ও $\dfrac b2$, অন্তর্ভুক্ত কোণ $90^\circ$ |
| ৪. $AB=BC=CD=DA$, তাই $ABCD$ একটি রম্বস | সর্বসম ত্রিভুজের অনুরূপ বাহু (অতিভুজ) |
| ৫. কর্ণ $AC=a$ এবং $BD=OB+OD=\dfrac b2+\dfrac b2=b$ | অঙ্কন অনুসারে |

অতএব, $ABCD$-ই নির্ণেয় রম্বস। **(প্রমাণিত)**

::: tip
কর্ণ দুইটি সমান ($a=b$) হলে একই অঙ্কনে রম্বসটি একটি বর্গ হয়ে যায়।
:::
:::

::: q ১১
বর্গক্ষেত্রের পরিসীমা দেওয়া আছে। বর্গক্ষেত্রটি আঁকো।
:::
::: sol
**ভাবনা:** বর্গের পরিসীমা $=4\times$ বাহু। তাই পরিসীমা $p$ হলে বাহু $=\dfrac p4$। একটি রেখাংশকে পরপর দুইবার সমদ্বিখণ্ডিত করলেই তার চার ভাগের এক ভাগ পাওয়া যায়।

**বিশেষ নির্বচন:** মনে করি, একটি বর্গক্ষেত্রের পরিসীমা $p$ দেওয়া আছে। বর্গক্ষেত্রটি আঁকতে হবে।

::: fig চিত্র: পরিসীমা $p$ থেকে বর্গ $ABCD$ অঙ্কন
<svg viewBox="0 0 400 320" width="380" class="anim">
<line x1="60" y1="88" x2="340" y2="88" class="thick"/>
<text x="48" y="93" class="lbl" text-anchor="middle">P</text>
<text x="352" y="93" class="lbl" text-anchor="middle">Q</text>
<text x="285" y="80" class="lbl" text-anchor="middle">p</text>
<path d="M 203.4 25.3 A 156.5 156.5 0 0 0 196.2 11" pathLength="1" class="arc s1 draw"/>
<path d="M 203.8 11 A 156.5 156.5 0 0 0 196.6 25.3" pathLength="1" class="arc s1 draw"/>
<path d="M 196.2 165 A 156.5 156.5 0 0 0 203.4 150.7" pathLength="1" class="arc s1 draw"/>
<path d="M 196.6 150.7 A 156.5 156.5 0 0 0 203.8 165" pathLength="1" class="arc s1 draw"/>
<line x1="200" y1="6" x2="200" y2="170" pathLength="1" class="aux s1 draw"/>
<circle cx="200" cy="88" r="2.5" class="dot s1"/>
<text x="211" y="105" class="lbl s1" text-anchor="middle">R</text>
<path d="M 134.7 37.9 A 90 90 0 0 0 124.7 25.4" pathLength="1" class="arc s2 draw"/>
<path d="M 135.3 25.4 A 90 90 0 0 0 125.3 37.9" pathLength="1" class="arc s2 draw"/>
<path d="M 124.7 150.6 A 90 90 0 0 0 134.7 138.1" pathLength="1" class="arc s2 draw"/>
<path d="M 125.3 138.1 A 90 90 0 0 0 135.3 150.6" pathLength="1" class="arc s2 draw"/>
<line x1="130" y1="20" x2="130" y2="156" pathLength="1" class="aux s2 draw"/>
<circle cx="130" cy="88" r="2.5" class="dot s2"/>
<text x="141" y="105" class="lbl s2" text-anchor="middle">S</text>
<text x="95" y="81" class="lbl small s2" text-anchor="middle">p/4</text>
<polygon points="200,280 130,280 130,210 200,210" class="fillA s6"/>
<line x1="70" y1="280" x2="290" y2="280" class="arrow s3"/>
<text x="302" y="285" class="lbl s3" text-anchor="middle">X</text>
<circle cx="130" cy="280" r="2.5" class="dot s3"/>
<text x="120" y="299" class="lbl s3" text-anchor="middle">B</text>
<path d="M 199.1 291 A 70 70 0 0 0 199.1 269" pathLength="1" class="arc s3 draw"/>
<circle cx="200" cy="280" r="2.5" class="dot s3"/>
<text x="211" y="299" class="lbl s3" text-anchor="middle">A</text>
<text x="165" y="298" class="lbl small s3" text-anchor="middle">p/4</text>
<path d="M 160 280 A 30 30 0 0 0 100 280" pathLength="1" class="arc s4 draw"/>
<path d="M 137.7 250.3 A 48 48 0 0 0 120.7 236.7" pathLength="1" class="arc s4 draw"/>
<path d="M 139.3 236.7 A 48 48 0 0 0 122.3 250.3" pathLength="1" class="arc s4 draw"/>
<line x1="130" y1="280" x2="130" y2="186" pathLength="1" class="aux s4 draw"/>
<text x="130" y="181" class="lbl s4" text-anchor="middle">E</text>
<path d="M 139 280 L 139 271 L 130 271" class="thin s4"/>
<path d="M 141 210.9 A 70 70 0 0 0 119 210.9" pathLength="1" class="arc s5 draw"/>
<circle cx="130" cy="210" r="2.5" class="dot s5"/>
<text x="115" y="211" class="lbl s5" text-anchor="middle">C</text>
<path d="M 211 210.9 A 70 70 0 0 0 189 210.9" pathLength="1" class="arc s6 draw"/>
<path d="M 199.1 221 A 70 70 0 0 0 199.1 199" pathLength="1" class="arc s6 draw"/>
<circle cx="200" cy="210" r="2.5" class="dot s6"/>
<text x="216" y="206" class="lbl s6" text-anchor="middle">D</text>
<line x1="200" y1="280" x2="130" y2="280" pathLength="1" class="thick s7 draw"/>
<line x1="130" y1="280" x2="130" y2="210" pathLength="1" class="thick s7 draw"/>
<line x1="130" y1="210" x2="200" y2="210" pathLength="1" class="thick s7 draw"/>
<line x1="200" y1="210" x2="200" y2="280" pathLength="1" class="thick s7 draw"/>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. $PQ=p$ রেখাংশ নিই এবং একে $R$ বিন্দুতে সমদ্বিখণ্ডিত করি; ফলে $PR=\dfrac p2$।
2. $PR$-কে $S$ বিন্দুতে সমদ্বিখণ্ডিত করি; ফলে $PS=\dfrac p4$।
3. যেকোনো রশ্মি $BX$ থেকে $BA=PS=\dfrac p4$ কেটে নিই।
4. $B$ বিন্দুতে $BX$-এর উপর $BE$ লম্ব আঁকি (লম্বের চাপ আঁকার জন্য $XB$-কে একটু পিছনে বাড়িয়ে নাও)।
5. $BE$ থেকে $BC=\dfrac p4$ কেটে নিই।
6. $A$ ও $C$-কে কেন্দ্র করে $\dfrac p4$ ব্যাসার্ধ নিয়ে $\angle ABC$-এর অভ্যন্তরে দুইটি বৃত্তচাপ আঁকি। চাপ দুইটি পরস্পর $D$ বিন্দুতে ছেদ করে।
7. $A,D$ এবং $C,D$ যোগ করি।

তাহলে, $ABCD$-ই উদ্দিষ্ট বর্গক্ষেত্র।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $PS=\dfrac12PR=\dfrac12\cdot\dfrac12PQ=\dfrac p4$ | $R$, $S$ যথাক্রমে $PQ$ ও $PR$-এর মধ্যবিন্দু |
| ২. $AB=BC=CD=DA=\dfrac p4$, তাই $ABCD$ একটি রম্বস | অঙ্কন অনুসারে চার বাহু সমান |
| ৩. $\angle ABC=90^\circ$ | $BE\perp BX$ |
| ৪. $ABCD$ একটি বর্গ | রম্বসের একটি কোণ সমকোণ হলে তা বর্গ |
| ৫. পরিসীমা $=4\times\dfrac p4=p$ | ধাপ ২ |

অতএব, $ABCD$-ই নির্ণেয় বর্গক্ষেত্র। **(প্রমাণিত)**

::: warn
$p$-কে সরাসরি বাহু ধরে ফেলো না। $p$ চার বাহুর **সমষ্টি**; যেমন $p=12$ সে.মি. হলে বাহু $\dfrac{12}4=3$ সে.মি.।
:::
:::
