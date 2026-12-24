## ৩.৩ ত্রিভুজের সদৃশতা

পাঠ্যবইয়ে এখান থেকে **ত্রিভুজ ও বৃত্তবিষয়ক উপপাদ্য** শুরু। সামনের বড় উপপাদ্যগুলোর (যেমন টলেমির উপপাদ্য) প্রমাণে একটি হাতিয়ার বারবার লাগবে: দুটি ত্রিভুজ সদৃশ দেখিয়ে বাহুর অনুপাত লেখা। তাই আগে সেই হাতিয়ারটি গুছিয়ে নাও।

::: concept সদৃশ মানে "একই আকৃতি, মাপ আলাদা হতে পারে"
মোবাইলে একটি ছবি দুই আঙুলে টেনে বড় করলে ছবির সব দৈর্ঘ্য একই গুণে বাড়ে, কিন্তু কোনো কোণ বদলায় না। বড় ছবি আর ছোট ছবি *সদৃশ*। কিন্তু ছবিটিকে শুধু পাশের দিকে টানলে চেহারা বিকৃত হয়, তখন আর সদৃশ থাকে না।
:::

### সদৃশকোণী ও সদৃশ বহুভুজ

::: formula সদৃশকোণী বহুভুজ (কোণের ক্ষেত্রে সদৃশতা)
দুটি বহুভুজের বাহুর সংখ্যা সমান এবং একটির কোণগুলো ধারাবাহিকভাবে অপরটির কোণগুলোর সমান হলে তারা **সদৃশকোণী বহুভুজ**। এখানে বাহু নিয়ে কোনো শর্ত নেই।
:::

::: formula সদৃশ (similar) বহুভুজ
সমান সংখ্যক বাহুর দুটি বহুভুজের শীর্ষগুলোকে পরপর এমনভাবে জোড়া মেলানো গেলে তারা **সদৃশ**, যখন **দুটি শর্তই** খাটে:

(ক) অনুরূপ কোণগুলো সমান, **এবং**

(খ) অনুরূপ বাহুগুলোর অনুপাত সমান।
:::

দুটি শর্তই কেন দরকার, নিচের তিনটি চতুর্ভুজ তা দেখায়।

::: fig চিত্র: আয়ত $ABCD$, বর্গ $EFGH$ ও রম্বস $KLMN$
<svg viewBox="0 0 590 170" width="530" class="anim">
<polygon points="40,125 40,35 220,35 220,125" class="fillA s1"/>
<text x="30" y="141" class="lbl s1" text-anchor="middle">A</text>
<text x="30" y="29" class="lbl s1" text-anchor="middle">B</text>
<text x="230" y="29" class="lbl s1" text-anchor="middle">C</text>
<text x="230" y="141" class="lbl s1" text-anchor="middle">D</text>
<text x="130" y="27" class="lbl tA s1" text-anchor="middle">2x</text>
<text x="130" y="142" class="lbl tA s1" text-anchor="middle">2x</text>
<text x="28" y="84" class="lbl tA s1" text-anchor="middle">x</text>
<text x="232" y="84" class="lbl tA s1" text-anchor="middle">x</text>
<path d="M 40 116 L 49 116 L 49 125" class="thin s1"/>
<path d="M 49 35 L 49 44 L 40 44" class="thin s1"/>
<path d="M 220 44 L 211 44 L 211 35" class="thin s1"/>
<path d="M 211 125 L 211 116 L 220 116" class="thin s1"/>
<polygon points="290,125 290,35 380,35 380,125" class="fillB s2"/>
<text x="280" y="141" class="lbl s2" text-anchor="middle">E</text>
<text x="280" y="29" class="lbl s2" text-anchor="middle">F</text>
<text x="390" y="29" class="lbl s2" text-anchor="middle">G</text>
<text x="390" y="141" class="lbl s2" text-anchor="middle">H</text>
<text x="335" y="27" class="lbl tB s2" text-anchor="middle">x</text>
<text x="335" y="142" class="lbl tB s2" text-anchor="middle">x</text>
<text x="278" y="84" class="lbl tB s2" text-anchor="middle">x</text>
<text x="392" y="84" class="lbl tB s2" text-anchor="middle">x</text>
<path d="M 290 116 L 299 116 L 299 125" class="thin s2"/>
<path d="M 299 35 L 299 44 L 290 44" class="thin s2"/>
<path d="M 380 44 L 371 44 L 371 35" class="thin s2"/>
<path d="M 371 125 L 371 116 L 380 116" class="thin s2"/>
<polygon points="446,125 476.8,40.4 566.8,40.4 536,125" class="fillC s3"/>
<text x="438" y="141" class="lbl s3" text-anchor="middle">K</text>
<text x="470.8" y="33.4" class="lbl s3" text-anchor="middle">L</text>
<text x="574.8" y="33.4" class="lbl s3" text-anchor="middle">M</text>
<text x="544" y="141" class="lbl s3" text-anchor="middle">N</text>
<text x="521.8" y="32.4" class="lbl tC s3" text-anchor="middle">x</text>
<text x="491" y="142" class="lbl tC s3" text-anchor="middle">x</text>
<text x="448.4" y="84.7" class="lbl tC s3" text-anchor="middle">x</text>
<text x="564.4" y="88.7" class="lbl tC s3" text-anchor="middle">x</text>
<path d="M 451.5 110 A 16 16 0 0 1 462 125" class="arc s3"/>
<path d="M 472.7 51.7 A 12 12 0 0 0 488.8 40.4" class="arc s3"/>
<text x="130" y="164" class="bn s1" text-anchor="middle">আয়ত</text>
<text x="335" y="164" class="bn s2" text-anchor="middle">বর্গ</text>
<text x="504" y="164" class="bn s3" text-anchor="middle">রম্বস</text>
</svg>
:::

::: compare কোন জোড়া সদৃশ?
| যাচাই | আয়ত $ABCD$ ও বর্গ $EFGH$ | বর্গ $EFGH$ ও রম্বস $KLMN$ |
|---|---|---|
| (ক) কোণ সমান? | হ্যাঁ, সব কোণ $90^\circ$ | না, রম্বসের কোণ $90^\circ$ নয় |
| (খ) বাহুর অনুপাত সমান? | না: $\dfrac{AB}{EF}=\dfrac{x}{x}=1$, কিন্তু $\dfrac{BC}{FG}=\dfrac{2x}{x}=2$ | হ্যাঁ, প্রতিটি অনুপাত $\dfrac{x}{x}=1$ |
| সিদ্ধান্ত | সদৃশকোণী, কিন্তু **সদৃশ নয়** | বাহু সমানুপাতিক, কিন্তু **সদৃশ নয়** |
:::

বর্গের সব বাহু সমান, রম্বসেরও তাই। এজন্য শীর্ষগুলো যেভাবেই পরপর মেলাও, বাহুর অনুপাত সমানই থাকে; তবু কোণ মেলে না।

::: example উদাহরণ: দুটি আয়ত কি সদৃশ?
(ক) $4\times 6$ ও $6\times 9$ মাপের দুটি আয়ত এবং (খ) $4\times 6$ ও $6\times 8$ মাপের দুটি আয়ত সদৃশ কি না, বলো।

::: sol
আয়তের সব কোণ $90^\circ$, তাই কোণের শর্ত দুই ক্ষেত্রেই পূরণ হয়। শুধু বাহুর অনুপাত দেখলেই চলবে (ছোট বাহুর সাথে ছোট, বড়র সাথে বড়)।

(ক) $\dfrac{4}{6}=\dfrac{2}{3}$ এবং $\dfrac{6}{9}=\dfrac{2}{3}$। অনুপাত সমান, তাই সদৃশ।

(খ) $\dfrac{4}{6}=\dfrac{2}{3}$ কিন্তু $\dfrac{6}{8}=\dfrac{3}{4}$। অনুপাত সমান নয়, তাই সদৃশ নয়।

**উত্তর:** (ক) সদৃশ, (খ) সদৃশ নয়।
:::
:::

### ত্রিভুজের বিশেষ সুবিধা

ত্রিভুজের বেলায় শর্ত দুটির **যেকোনো একটি সত্য হলে অপরটি আপনা থেকেই সত্য** হয়। কারণ তিন বাহুর দৈর্ঘ্য ঠিক হয়ে গেলে ত্রিভুজের কোণ আর নাড়ানো যায় না। চতুর্ভুজে তা যায়: চারটি কাঠির বর্গ চাপ দিলে হেলে রম্বস হয়ে যায়।

::: cards অনুরূপ কোণ ও অনুরূপ বাহু চেনার নিয়ম
- **(ক) কোণ জানা থাকলে**
  সমান কোণ দুটি *অনুরূপ কোণ*; তাদের বিপরীত বাহু দুটি *অনুরূপ বাহু*।
- **(খ) বাহুর অনুপাত জানা থাকলে**
  সমানুপাতিক বাহু দুটি *অনুরূপ বাহু*; তাদের বিপরীত কোণ দুটি *অনুরূপ কোণ*।
- **(গ) নাম লেখার নিয়ম**
  অনুরূপ শীর্ষ একই ক্রমে লেখো। $\triangle ABC$ ও $\triangle DEF$ লিখলে $A\to D$, $B\to E$, $C\to F$।
:::

::: fig চিত্র: একই রকম চিহ্ন দেওয়া কোণগুলো অনুরূপ
<svg viewBox="0 0 460 220" width="420" class="anim">
<polygon points="40,190 90,40 240,190" class="fillA"/>
<polygon points="320,190 345,115 420,190" class="fillB"/>
<text x="30" y="204" class="lbl" text-anchor="middle">A</text>
<text x="90" y="31" class="lbl" text-anchor="middle">B</text>
<text x="251" y="204" class="lbl" text-anchor="middle">C</text>
<text x="310" y="204" class="lbl" text-anchor="middle">D</text>
<text x="345" y="106" class="lbl" text-anchor="middle">E</text>
<text x="431" y="204" class="lbl" text-anchor="middle">F</text>
<path d="M 45.7 172.9 A 18 18 0 0 1 58 190" class="arc s1"/>
<path d="M 323.5 179.6 A 11 11 0 0 1 331 190" class="arc s1"/>
<path d="M 84.3 57.1 A 18 18 0 0 0 102.7 52.7" class="arc s2"/>
<path d="M 83 60.9 A 22 22 0 0 0 105.6 55.6" class="arc s2"/>
<path d="M 341.5 125.4 A 11 11 0 0 0 352.8 122.8" class="arc s2"/>
<path d="M 340.3 129.2 A 15 15 0 0 0 355.6 125.6" class="arc s2"/>
<path d="M 222 190 A 18 18 0 0 1 227.3 177.3" class="arc s3"/>
<path d="M 218 190 A 22 22 0 0 1 224.4 174.4" class="arc s3"/>
<path d="M 214 190 A 26 26 0 0 1 221.6 171.6" class="arc s3"/>
<path d="M 409 190 A 11 11 0 0 1 412.2 182.2" class="arc s3"/>
<path d="M 405 190 A 15 15 0 0 1 409.4 179.4" class="arc s3"/>
<path d="M 401 190 A 19 19 0 0 1 406.6 176.6" class="arc s3"/>
</svg>
:::

| অনুরূপ কোণ | কোণের বিপরীত বাহু (অনুরূপ বাহু) |
|---|---|
| $\angle A$ ও $\angle D$ | $BC$ ও $EF$ |
| $\angle B$ ও $\angle E$ | $AC$ ও $DF$ |
| $\angle C$ ও $\angle F$ | $AB$ ও $DE$ |

সদৃশতা সংক্ষেপে $\sim$ চিহ্ন দিয়ে লেখা হয়: $\triangle ABC\sim\triangle DEF$।

::: tip নাম থেকেই অনুপাত
$\triangle ABC\sim\triangle DEF$ ঠিক ক্রমে লেখা থাকলে ছবি না দেখেও অনুপাত লেখা যায়: ১ম-২য় অক্ষর $\dfrac{AB}{DE}$, ২য়-৩য় অক্ষর $\dfrac{BC}{EF}$, ১ম-৩য় অক্ষর $\dfrac{AC}{DF}$।
:::

::: example উদাহরণ: অনুরূপ শীর্ষ মেলানো
$\triangle ABC$-এ $\angle A=50^\circ$, $\angle B=60^\circ$ এবং $\triangle PQR$-এ $\angle P=70^\circ$, $\angle Q=50^\circ$। ত্রিভুজ দুটি সদৃশকোণী কি না দেখাও এবং অনুরূপ বাহুর জোড়াগুলো লেখো।

::: sol
তৃতীয় কোণ দুটি বের করি:
$$\begin{aligned}
\angle C &= 180^\circ-(50^\circ+60^\circ)=70^\circ \\
\angle R &= 180^\circ-(70^\circ+50^\circ)=60^\circ
\end{aligned}$$

তাহলে $\angle A=\angle Q=50^\circ$, $\angle B=\angle R=60^\circ$, $\angle C=\angle P=70^\circ$। তাই ত্রিভুজ দুটি সদৃশকোণী।

মিল হলো $A\to Q,\ B\to R,\ C\to P$। কাজেই লিখতে হবে $\triangle ABC$ ও $\triangle QRP$ ($\triangle PQR$ নয়)।

**উত্তর:** অনুরূপ বাহু $AB$ ও $QR$, $BC$ ও $RP$, $AC$ ও $QP$।
:::
:::

::: warn
নামের অক্ষর পরপর আছে বলেই $\dfrac{AB}{PQ}=\dfrac{BC}{QR}$ লিখে ফেলো না। আগে সমান কোণ দেখে শীর্ষ মেলাও, তারপর অনুপাত লেখো।
:::

### উপপাদ্য ৬: কোণ সমান হলে বাহু সমানুপাতিক

::: formula উপপাদ্য ৬
দুটি ত্রিভুজ সদৃশকোণী হলে তাদের অনুরূপ বাহুগুলো সমানুপাতিক। অর্থাৎ $\angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$ হলে
$$\frac{AB}{DE}=\frac{AC}{DF}=\frac{BC}{EF}$$
:::

পাঠ্যবইয়ে শুধু বিবৃতি ও চিত্র আছে। কেন সত্য, তা নিচের প্রমাণে দেখো। মূল কৌশল: ছোট ত্রিভুজটির হুবহু নকল বড়টির কোণায় বসানো।

::: fig চিত্র: $\triangle ABC$-এর $A$ কোণায় $\triangle DEF$-এর নকল $\triangle APQ$
<svg viewBox="0 0 460 225" width="357" class="anim">
<polygon points="40,190 90,40 240,190" class="fillA"/>
<polygon points="320,190 345,115 420,190" class="fillB"/>
<text x="30" y="204" class="lbl" text-anchor="middle">A</text>
<text x="90" y="31" class="lbl" text-anchor="middle">B</text>
<text x="251" y="204" class="lbl" text-anchor="middle">C</text>
<text x="310" y="204" class="lbl" text-anchor="middle">D</text>
<text x="345" y="106" class="lbl" text-anchor="middle">E</text>
<text x="431" y="204" class="lbl" text-anchor="middle">F</text>
<path d="M 45.7 172.9 A 18 18 0 0 1 58 190" class="arc s1"/>
<path d="M 323.8 178.6 A 12 12 0 0 1 332 190" class="arc s1"/>
<path d="M 84.3 57.1 A 18 18 0 0 0 102.7 52.7" class="arc s1"/>
<path d="M 83 60.9 A 22 22 0 0 0 105.6 55.6" class="arc s1"/>
<path d="M 341.5 125.4 A 11 11 0 0 0 352.8 122.8" class="arc s1"/>
<path d="M 340.3 129.2 A 15 15 0 0 0 355.6 125.6" class="arc s1"/>
<circle cx="65" cy="115" r="2.5" class="dot s2"/>
<text x="53" y="117" class="lbl s2" text-anchor="middle">P</text>
<line x1="57.2" y1="154.1" x2="47.8" y2="150.9" class="thin s2"/>
<line x1="337.2" y1="154.1" x2="327.8" y2="150.9" class="thin s2"/>
<circle cx="140" cy="190" r="2.5" class="dot s3"/>
<text x="140" y="207" class="lbl s3" text-anchor="middle">Q</text>
<line x1="88" y1="195" x2="88" y2="185" class="thin s3"/>
<line x1="92" y1="195" x2="92" y2="185" class="thin s3"/>
<line x1="368" y1="195" x2="368" y2="185" class="thin s3"/>
<line x1="372" y1="195" x2="372" y2="185" class="thin s3"/>
<line x1="65" y1="115" x2="140" y2="190" pathLength="1" class="aux draw s4"/>
<path d="M 61.5 125.4 A 11 11 0 0 0 72.8 122.8" class="arc s5"/>
<path d="M 60.3 129.2 A 15 15 0 0 0 75.6 125.6" class="arc s5"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$-এ $\angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$। প্রমাণ করতে হবে, $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$।

**অঙ্কন:** $AB$ ও $AC$ রেখায় (দরকার হলে বর্ধিত অংশে) $AP=DE$ ও $AQ=DF$ কেটে নিই। $P,Q$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle APQ$ ও $\triangle DEF$-এ $AP=DE$, $AQ=DF$, $\angle A=\angle D$ | অঙ্কন ও দেওয়া আছে |
| ২. $\therefore \triangle APQ\cong\triangle DEF$, ফলে $\angle APQ=\angle E$ | বাহু-কোণ-বাহু সর্বসমতা |
| ৩. $\angle E=\angle B$, তাই $\angle APQ=\angle B$ | দেওয়া আছে |
| ৪. $\therefore PQ\parallel BC$ ($AB=DE$ হলে $P$ ও $B$, $Q$ ও $C$ মিলে যায়; তখন ত্রিভুজ দুটি সর্বসম, সব অনুপাত $1$) | অনুরূপ কোণ সমান |
| ৫. $\therefore \dfrac{AB}{AP}=\dfrac{AC}{AQ}$, অর্থাৎ $\dfrac{AB}{DE}=\dfrac{AC}{DF}$ | বাহুর সমান্তরাল রেখা অন্য দুই বাহুকে সমান অনুপাতে ভাগ করে |
| ৬. একইভাবে $BA$ ও $BC$ থেকে $ED$ ও $EF$-এর সমান অংশ কেটে $\dfrac{AB}{DE}=\dfrac{BC}{EF}$ | ১–৫ ধাপের যুক্তি $B$ শীর্ষে |
| ৭. $\therefore \dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$ | ৫ ও ৬ থেকে **(প্রমাণিত)** |

::: formula অনুসিদ্ধান্ত ১
দুটি ত্রিভুজ সদৃশকোণী হলে তারা সদৃশ।
:::

কোণ সমান থাকায় শর্ত (ক) আগেই পূরণ, আর উপপাদ্য ৬ শর্ত (খ) এনে দেয়। দুটি শর্তই খাটে, তাই সদৃশ।

::: tip মন্তব্য: দুটি কোণ মেলালেই যথেষ্ট
ত্রিভুজের তিন কোণের সমষ্টি দুই সমকোণ ($180^\circ$)। তাই দুটি কোণ সমান হলে তৃতীয়টি নিজে থেকেই সমান। আর সমকোণী ত্রিভুজে একটি সূক্ষ্মকোণ মেলালেই হয়, কারণ সমকোণটি আগে থেকেই সমান।
:::

::: example উদাহরণ: অজানা বাহু
$\triangle ABC$ ও $\triangle DEF$ সদৃশকোণী, $\angle A=\angle D$, $\angle B=\angle E$। $AB=6$ সেমি, $AC=8$ সেমি, $BC=7$ সেমি এবং $DE=3$ সেমি হলে $DF$ ও $EF$ নির্ণয় করো।

::: sol
উপপাদ্য ৬ থেকে $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$। এখানে $\dfrac{AB}{DE}=\dfrac{6}{3}=2$।
$$\begin{aligned}
\frac{8}{DF}=2 &\Rightarrow DF=\frac{8}{2}=4 \\
\frac{7}{EF}=2 &\Rightarrow EF=\frac{7}{2}=3.5
\end{aligned}$$
**উত্তর:** $DF=4$ সেমি, $EF=3.5$ সেমি।
:::
:::

::: example উদাহরণ: ছায়া মেপে গাছের উচ্চতা
একই সময়ে $2$ মিটার খাড়া খুঁটির ছায়া $3$ মিটার আর একটি গাছের ছায়া $15$ মিটার। গাছটি কত উঁচু?

::: sol
::: fig চিত্র: একই সময়ে গাছ ও খুঁটির ছায়া (চিত্রটি স্কেল অনুযায়ী নয়)
<svg viewBox="0 0 480 190" width="440" class="anim">
<line x1="20" y1="160" x2="460" y2="160" class="thin"/>
<line x1="60" y1="160" x2="60" y2="40" class="thick sC s1"/>
<line x1="60" y1="160" x2="240" y2="160" class="thick s1"/>
<line x1="60" y1="40" x2="240" y2="160" class="dash hl s2"/>
<line x1="340" y1="160" x2="340" y2="112" class="thick sC s3"/>
<line x1="340" y1="160" x2="412" y2="160" class="thick s3"/>
<line x1="340" y1="112" x2="412" y2="160" class="dash hl s4"/>
<path d="M 60 151 L 69 151 L 69 160" class="thin s1"/>
<path d="M 340 152 L 348 152 L 348 160" class="thin s3"/>
<path d="M 216 160 A 24 24 0 0 1 220 146.7" class="arc s2"/>
<path d="M 396 160 A 16 16 0 0 1 398.7 151.1" class="arc s4"/>
<text x="48" y="102" class="lbl s1" text-anchor="end">h</text>
<text x="150" y="180" class="bn s1" text-anchor="middle">15 মি.</text>
<text x="70" y="34" class="bn s1" text-anchor="start">গাছ</text>
<text x="332" y="140" class="bn s3" text-anchor="end">2 মি.</text>
<text x="376" y="180" class="bn s3" text-anchor="middle">3 মি.</text>
<text x="348" y="108" class="bn s3" text-anchor="start">খুঁটি</text>
</svg>
:::

গাছ ও খুঁটি দুটিই ভূমির উপর লম্ব, তাই একটি করে কোণ $90^\circ$। একই সময়ে সূর্যের আলো একই কোণে পড়ে, তাই ছায়ার মাথার কোণ দুটিও সমান। অতএব ত্রিভুজ দুটি সদৃশকোণী।

গাছের উচ্চতা $h$ মিটার হলে
$$\begin{aligned}
\frac{h}{2} &= \frac{15}{3} \\
h &= 2\times 5=10
\end{aligned}$$
**উত্তর:** $10$ মিটার।
:::
:::

::: example উদাহরণ: ত্রিভুজের ভেতরে সমান্তরাল রেখা
$\triangle ABC$-এ $PQ\parallel BC$; $P$ ও $Q$ যথাক্রমে $AB$ ও $AC$-এর উপর। $AP=4$, $PB=2$, $BC=9$ হলে $PQ$ কত?

::: sol
::: fig চিত্র: $PQ\parallel BC$
<svg viewBox="0 0 300 225" width="270" class="anim">
<polygon points="120,30 40,190 265,190" class="fillA"/>
<line x1="66.7" y1="136.7" x2="216.7" y2="136.7" pathLength="1" class="hl draw s1"/>
<path d="M 72.9 124.1 A 14 14 0 0 1 80.7 136.7" class="arc s2"/>
<path d="M 46.3 177.5 A 14 14 0 0 1 54 190" class="arc s2"/>
<text x="120" y="21" class="lbl" text-anchor="middle">A</text>
<text x="30" y="204" class="lbl" text-anchor="middle">B</text>
<text x="276" y="204" class="lbl" text-anchor="middle">C</text>
<text x="53.7" y="140.7" class="lbl s1" text-anchor="middle">P</text>
<text x="229.7" y="140.7" class="lbl s1" text-anchor="middle">Q</text>
<text x="83.3" y="83.3" class="num" text-anchor="end">4</text>
<text x="43.3" y="169.3" class="num" text-anchor="end">2</text>
<text x="152" y="208" class="num" text-anchor="middle">9</text>
<text x="141.7" y="128.7" class="num tB s1" text-anchor="middle">?</text>
</svg>
:::

$\triangle APQ$ ও $\triangle ABC$-এ $\angle APQ=\angle ABC$ (অনুরূপ কোণ, $PQ\parallel BC$) এবং $\angle A$ সাধারণ। তাই ত্রিভুজ দুটি সদৃশকোণী।

$AB=AP+PB=4+2=6$। উপপাদ্য ৬ থেকে
$$\begin{aligned}
\frac{PQ}{BC} &= \frac{AP}{AB} \\
\frac{PQ}{9} &= \frac{4}{6} \\
PQ &= \frac{4\times 9}{6}=6
\end{aligned}$$
**উত্তর:** $PQ=6$ একক।
:::
:::

::: warn
উপরের অঙ্কে $\dfrac{PQ}{BC}=\dfrac{AP}{PB}$ লেখা ভুল। $PB$ কোনো ত্রিভুজের পুরো বাহু নয়; বড় ত্রিভুজের বাহু $AB$।
:::
