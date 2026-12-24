## ১৪.৩ সদৃশতা ও সদৃশকোণী ত্রিভুজ (উপপাদ্য ৩২, ৩৩)

### সর্বসমতা থেকে সদৃশতা

::: concept একই আকৃতি, মাপ আলাদা হতে পারে
ফোনে একটি ছবি দুই আঙুলে টেনে বড় করো। ছবির মাপ বাড়ে, কিন্তু আকৃতি বদলায় না: কোণগুলো আগের মতোই থাকে, আর প্রতিটি দৈর্ঘ্য **একই গুণে** বাড়ে। এমন দুটি চিত্র *সদৃশ* (similar)। গুণটি যদি ঠিক $1$ হয়, তবে মাপও এক; তখন চিত্র দুটি *সর্বসম* (congruent)।
:::

তাই সর্বসমতা হলো সদৃশতার একটি বিশেষ রূপ।

- দুটি চিত্র সর্বসম হলে তারা **অবশ্যই** সদৃশ।
- দুটি চিত্র সদৃশ হলে তারা সর্বসম **নাও হতে পারে**। যেমন, $3$ সেমি ও $5$ সেমি বাহুর দুটি বর্গ সদৃশ, কিন্তু সর্বসম নয়।

### সদৃশকোণী বহুভুজ ও সদৃশ বহুভুজ

::: formula সংজ্ঞা: সদৃশকোণী বহুভুজ (equiangular)
দুটি বহুভুজের **বাহুর সংখ্যা সমান** এবং একটির কোণগুলো **ধারাবাহিকভাবে** অপরটির কোণগুলোর সমান হলে, বহুভুজ দুটি সদৃশকোণী।
:::

::: formula সংজ্ঞা: সদৃশ বহুভুজ (similar)
সমান সংখ্যক বাহুর দুটি বহুভুজের শীর্ষবিন্দুগুলো যদি ধারাবাহিকভাবে এমনভাবে মেলানো যায় যে নিচের **দুটি শর্তই** খাটে, তবে বহুভুজ দুটি সদৃশ:

(১) অনুরূপ কোণগুলো সমান;

(২) অনুরূপ বাহুগুলোর অনুপাত সমান।
:::

"অনুরূপ" মানে মেলানোর পর যে কোণ বা বাহু পরস্পরের জোড়া হয়। $\triangle ABC$ ও $\triangle PQR$-এ $A \to P$, $B \to Q$, $C \to R$ মেলালে $AB$-এর অনুরূপ বাহু $PQ$, $BC$-এর $QR$ এবং $CA$-এর $RP$।

::: fig চিত্র: সদৃশ দুটি ত্রিভুজ; সদৃশকোণী কিন্তু সদৃশ নয় এমন আয়ত ও বর্গ
<svg viewBox="0 0 560 215" width="540" class="anim">
<polygon points="30,90 42,150 102,150" class="fillA s1"/>
<text x="26" y="82" class="lbl s1" text-anchor="middle">A</text>
<text x="36" y="166" class="lbl s1" text-anchor="middle">B</text>
<text x="108" y="166" class="lbl s1" text-anchor="middle">C</text>
<polygon points="150,60 168,150 258,150" class="fillA s2"/>
<text x="146" y="52" class="lbl s2" text-anchor="middle">P</text>
<text x="162" y="166" class="lbl s2" text-anchor="middle">Q</text>
<text x="264" y="166" class="lbl s2" text-anchor="middle">R</text>
<text x="145" y="200" class="bn tD s3" text-anchor="middle">সদৃশকোণী ও সদৃশ</text>
<rect x="310" y="80" width="110" height="70" class="fillB s4"/>
<path d="M310 140 h10 v10 M410 150 v-10 h10 M420 90 h-10 v-10 M320 80 v10 h-10" class="thin s4"/>
<text x="304" y="166" class="lbl s4" text-anchor="middle">A</text>
<text x="426" y="166" class="lbl s4" text-anchor="middle">B</text>
<text x="426" y="73" class="lbl s4" text-anchor="middle">C</text>
<text x="304" y="73" class="lbl s4" text-anchor="middle">D</text>
<rect x="464" y="80" width="70" height="70" class="fillB s5"/>
<path d="M464 140 h10 v10 M524 150 v-10 h10 M534 90 h-10 v-10 M474 80 v10 h-10" class="thin s5"/>
<text x="458" y="166" class="lbl s5" text-anchor="middle">P</text>
<text x="540" y="166" class="lbl s5" text-anchor="middle">Q</text>
<text x="540" y="73" class="lbl s5" text-anchor="middle">R</text>
<text x="458" y="73" class="lbl s5" text-anchor="middle">S</text>
<text x="422" y="200" class="bn tB s6" text-anchor="middle">সদৃশকোণী, কিন্তু সদৃশ নয়</text>
</svg>
:::

**আয়ত $ABCD$ ও বর্গ $PQRS$:** দুটিরই বাহু $4$টি এবং সব কোণ $90^\circ$, তাই এরা সদৃশকোণী। কিন্তু বর্গে $PQ=QR$, অথচ আয়তে $AB \neq BC$। তাই $\dfrac{AB}{PQ} \neq \dfrac{BC}{QR}$, অর্থাৎ শর্ত (২) খাটে না। এরা সদৃশ নয়।

উল্টো ঘটনাও ঘটে: বাহুর অনুপাত সমান, কিন্তু কোণ অসমান।

::: fig চিত্র: বর্গ ও রম্বস — বাহু সমানুপাতিক, কিন্তু কোণ সমান নয়
<svg viewBox="0 0 330 160" width="310">
<rect x="40" y="35" width="80" height="80" class="fillC"/>
<path d="M40 105 h10 v10" class="thin"/>
<text x="80" y="134" class="num" text-anchor="middle">4</text>
<text x="28" y="80" class="num" text-anchor="middle">4</text>
<polygon points="200,115 260,115 290,63 230,63" class="fillC"/>
<path d="M 218 115 A 18 18 0 0 0 209 99.4" class="arc"/>
<text x="224" y="106" class="num small">60°</text>
<text x="230" y="134" class="num" text-anchor="middle">3</text>
<text x="205" y="86" class="num" text-anchor="middle">3</text>
<text x="80" y="153" class="bn" text-anchor="middle">বর্গ</text>
<text x="230" y="153" class="bn" text-anchor="middle">রম্বস</text>
</svg>
:::

এখানে প্রতি জোড়া বাহুর অনুপাত $4:3$, তবু কোণ $90^\circ$ আর $60^\circ$ বলে চিত্র দুটি সদৃশ নয়। তাই চতুর্ভুজ বা তার বেশি বাহুর বহুভুজে **দুটি শর্তই আলাদা করে যাচাই করতে হয়**।

::: compare সর্বসম, সদৃশ ও সদৃশকোণী: তুলনা
| বৈশিষ্ট্য | সর্বসম | সদৃশ | সদৃশকোণী |
|---|---|---|---|
| অনুরূপ কোণ | সমান | সমান | সমান |
| অনুরূপ বাহু | সমান | সমানুপাতিক | কোনো শর্ত নেই |
| বাহুর অনুপাত | $1$ | যেকোনো ধ্রুবক $k>0$ | সমান নাও হতে পারে |
| উদাহরণ | $3$ সেমি বাহুর দুটি বর্গ | $3$ ও $5$ সেমি বাহুর দুটি বর্গ | একটি আয়ত ও একটি বর্গ |
| ত্রিভুজের বেলায় | সদৃশও বটে | সদৃশকোণীও বটে | সদৃশও বটে |
:::

::: example উদাহরণ (নিজস্ব): দুটি আয়ত সদৃশ কি না
নিচের আয়ত-জোড়া দুটি সদৃশ কি না যাচাই করো।

(ক) $6$ সেমি $\times\ 4$ সেমি এবং $9$ সেমি $\times\ 6$ সেমি

(খ) $5$ সেমি $\times\ 3$ সেমি এবং $7$ সেমি $\times\ 5$ সেমি

::: sol
আয়তের সব কোণ $90^\circ$, তাই শর্ত (১) দুই ক্ষেত্রেই খাটে। এখন শর্ত (২) দেখি: বড় বাহুর সাথে বড়, ছোট বাহুর সাথে ছোট।

**(ক)** $\dfrac{6}{9}=\dfrac23$ এবং $\dfrac46=\dfrac23$। অনুপাত দুটি সমান, তাই আয়ত দুটি সদৃশ।

**(খ)** $\dfrac57$ ও $\dfrac35$ তুলনা করি: $5\times5=25$, কিন্তু $7\times3=21$। অনুপাত দুটি সমান নয়, তাই আয়ত দুটি সদৃশ নয়।

**উত্তর:** (ক) সদৃশ; (খ) সদৃশ নয় (শুধু সদৃশকোণী)।
:::
:::

### ত্রিভুজ কেন আলাদা

চতুর্ভুজের কোণ ঠিক রেখেও একদিকে টেনে লম্বা করা যায়; বর্গ তখন আয়ত হয়ে যায়। ত্রিভুজে তা সম্ভব নয়: কোণ তিনটি ঠিক হলে আকৃতিও ঠিক হয়ে যায়, শুধু মাপ ছোট-বড় করা যায়। তাই ত্রিভুজে সদৃশতার একটি শর্ত খাটলে অন্যটি আপনা-আপনি খাটে।

::: formula ত্রিভুজের বিশেষ ধর্ম
- দুটি সদৃশ ত্রিভুজ সর্বদা সদৃশকোণী, এবং দুটি সদৃশকোণী ত্রিভুজ সর্বদা সদৃশ।
- দুটি সদৃশকোণী ত্রিভুজের **এক জোড়া অনুরূপ বাহু সমান** হলে ত্রিভুজ দুটি সর্বসম।
- দুটি সদৃশকোণী ত্রিভুজের অনুরূপ বাহুগুলোর অনুপাত ধ্রুবক।
:::

**দ্বিতীয় ধর্মটি কেন সত্য:** ধরো $\angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$ এবং $BC=EF$। তাহলে $BC$ বাহু ও তার দুই প্রান্তের কোণ $\angle B$, $\angle C$ যথাক্রমে $EF$ বাহু ও $\angle E$, $\angle F$-এর সমান। তাই কোণ-বাহু-কোণ উপপাদ্য অনুসারে $\triangle ABC \cong \triangle DEF$।

তৃতীয় ধর্মটিই উপপাদ্য ৩২, আর তার বিপরীতটি উপপাদ্য ৩৩।

::: tip
ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$। তাই **দুই জোড়া** কোণ সমান দেখালেই তৃতীয় জোড়াও সমান, অর্থাৎ ত্রিভুজ দুটি সদৃশকোণী।
:::

### উপপাদ্য ৩২

::: formula উপপাদ্য ৩২
দুটি ত্রিভুজ সদৃশকোণী হলে তাদের অনুরূপ বাহুগুলো সমানুপাতিক।
:::

**মূল ভাবনা:** ছোট ত্রিভুজটি তুলে এনে বড়টির $A$ কোণে বসাও। কোণ সমান বলে সেটি ঠিকঠাক বসে যায়, আর তার তৃতীয় বাহু $BC$-এর সমান্তরাল হয়। এরপর সমান্তরাল রেখার উপপাদ্যই অনুপাত দিয়ে দেয়।

::: fig চিত্র: উপপাদ্য ৩২ — $AP=DE$ ও $AQ=DF$ কেটে $P, Q$ যোগ
<svg viewBox="0 0 580 235" width="520" class="anim">
<polygon points="130,34 40,206 310,206" pathLength="1" class="draw s1"/>
<text x="130" y="24" class="lbl s1" text-anchor="middle">A</text>
<text x="28" y="222" class="lbl s1" text-anchor="middle">B</text>
<text x="322" y="222" class="lbl s1" text-anchor="middle">C</text>
<polygon points="430,80 371.5,191.8 547,191.8" pathLength="1" class="draw s2"/>
<text x="430" y="70" class="lbl s2" text-anchor="middle">D</text>
<text x="360" y="208" class="lbl s2" text-anchor="middle">E</text>
<text x="559" y="208" class="lbl s2" text-anchor="middle">F</text>
<path d="M 121.7 49.9 A 18 18 0 0 0 143.0 46.4" class="arc s3"/>
<path d="M 421.7 95.9 A 18 18 0 0 0 443.0 92.4" class="arc s3"/>
<path d="M 48.3 190.1 A 18 18 0 0 1 58.0 206.0" class="thin sA s4"/>
<path d="M 379.8 175.9 A 18 18 0 0 1 389.5 191.8" class="thin sA s4"/>
<path d="M 297.0 193.6 A 18 18 0 0 0 292.0 206.0" class="thin sC s4"/>
<path d="M 534.0 179.4 A 18 18 0 0 0 529.0 191.8" class="thin sC s4"/>
<circle cx="71.5" cy="145.8" r="2.5" class="dot s5"/>
<circle cx="247" cy="145.8" r="2.5" class="dot s6"/>
<text x="58" y="146" class="lbl s5" text-anchor="middle">P</text>
<text x="261" y="146" class="lbl s6" text-anchor="middle">Q</text>
<path d="M95.5 87.1 L106.1 92.7 M395.5 133.1 L406.1 138.7" class="s5"/>
<path d="M182.5 92.5 L190.8 83.8 M186.2 96.0 L194.5 87.3 M482.5 138.5 L490.8 129.8 M486.2 142.0 L494.5 133.3" class="s6"/>
<line x1="71.5" y1="145.8" x2="247" y2="145.8" pathLength="1" class="aux draw s7"/>
<path d="M 79.8 129.9 A 18 18 0 0 1 89.5 145.8" class="thin sA s8"/>
<path d="M 234.0 133.4 A 18 18 0 0 0 229.0 145.8" class="thin sC s8"/>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ ও $\triangle DEF$-এ $\angle A=\angle D$, $\angle B=\angle E$ এবং $\angle C=\angle F$। প্রমাণ করতে হবে, $\dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$।

**অঙ্কন:** অনুরূপ বাহুর প্রতিটি জোড়া অসমান ধরি। $AB$ বাহুতে $P$ এবং $AC$ বাহুতে $Q$ বিন্দু নিই, যেন $AP=DE$ এবং $AQ=DF$ হয়। $P, Q$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AP=DE$, $AQ=DF$, অন্তর্ভুক্ত $\angle A=\angle D$ | অঙ্কন ও কল্পনা |
| ২. $\therefore \triangle APQ \cong \triangle DEF$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৩. $\angle APQ=\angle E=\angle B$ এবং $\angle AQP=\angle F=\angle C$ | সর্বসমতা ও কল্পনা |
| ৪. $\therefore PQ \parallel BC$ | অনুরূপ কোণজোড়া সমান |
| ৫. $\therefore \dfrac{AB}{AP}=\dfrac{AC}{AQ}$ | উপপাদ্য ২৮-এর অনুসিদ্ধান্ত ১ |
| ৬. $\therefore \dfrac{AB}{DE}=\dfrac{AC}{DF}$ | $AP=DE$, $AQ=DF$ |

বাকি রইল $BC$ ও $EF$। একই কাজ $B$ শীর্ষ থেকে করি: $BA$ থেকে $BM=ED$ এবং $BC$ থেকে $BN=EF$ কেটে $M, N$ যোগ করি।

::: fig চিত্র: একই অঙ্কন $B$ শীর্ষ থেকে, $BM=ED$ ও $BN=EF$
<svg viewBox="0 0 580 235" width="460" class="anim">
<polygon points="130,34 40,206 310,206"/>
<text x="130" y="24" class="lbl" text-anchor="middle">A</text>
<text x="28" y="222" class="lbl" text-anchor="middle">B</text>
<text x="322" y="222" class="lbl" text-anchor="middle">C</text>
<polygon points="430,80 371.5,191.8 547,191.8"/>
<text x="430" y="70" class="lbl" text-anchor="middle">D</text>
<text x="360" y="208" class="lbl" text-anchor="middle">E</text>
<text x="559" y="208" class="lbl" text-anchor="middle">F</text>
<path d="M 48.3 190.1 A 18 18 0 0 1 58.0 206.0" class="arc s1"/>
<path d="M 379.8 175.9 A 18 18 0 0 1 389.5 191.8" class="arc s1"/>
<circle cx="98.5" cy="94.2" r="2.5" class="dot s2"/>
<text x="84" y="94" class="lbl s2" text-anchor="middle">M</text>
<path d="M74.5 152.9 L63.9 147.3 M406.1 138.7 L395.5 133.1" class="s2"/>
<circle cx="215.5" cy="206" r="2.5" class="dot s3"/>
<text x="215.5" y="224" class="lbl s3" text-anchor="middle">N</text>
<path d="M125.3 212 V200 M130.3 212 V200 M456.7 197.8 V185.8 M461.7 197.8 V185.8" class="s3"/>
<line x1="98.5" y1="94.2" x2="215.5" y2="206" pathLength="1" class="aux draw s4"/>
</svg>
:::

| ধাপ | যথার্থতা |
|:---|:---|
| ৭. $\triangle MBN \cong \triangle DEF$ | $BM=ED$, $BN=EF$, $\angle B=\angle E$ |
| ৮. $\angle BMN=\angle D=\angle A$, তাই $MN \parallel AC$ | $BA$ ছেদকের অনুরূপ কোণ সমান |
| ৯. $\therefore \dfrac{BA}{ED}=\dfrac{BC}{EF}$, অর্থাৎ $\dfrac{AB}{DE}=\dfrac{BC}{EF}$ | অনুসিদ্ধান্ত ১ |
| ১০. $\therefore \dfrac{AB}{DE}=\dfrac{AC}{DF}=\dfrac{BC}{EF}$ | ধাপ ৬ ও ৯ — **(প্রমাণিত)** |

**"অসমান ধরি" কেন?** কোনো এক জোড়া অনুরূপ বাহু সমান হলে ত্রিভুজ দুটি সর্বসম, তখন তিনটি অনুপাতই $1$; আলাদা প্রমাণ লাগে না। আর $\triangle DEF$ বড় হলে একই অঙ্কন $\triangle DEF$-এর ভেতরে করলেই চলে।

::: steps সদৃশ ত্রিভুজ দিয়ে অজানা বাহু বের করার ধাপ
1. **কোণ মেলাও:** দুই জোড়া সমান কোণ খুঁজে বের করো।
2. **ক্রম ঠিক করে নাম লেখো:** সমান কোণের শীর্ষ একই স্থানে বসাও, যেমন $\triangle ABC$ ও $\triangle DEF$-এ $A\to D$, $B\to E$, $C\to F$।
3. **অনুপাত লেখো:** একই স্থানের অক্ষর নিয়ে $\dfrac{AB}{DE}=\dfrac{BC}{EF}=\dfrac{AC}{DF}$।
4. **মান বসাও:** জানা এক জোড়া থেকে অনুপাত বের করে আড়গুণন করো।
:::

::: example উদাহরণ (নিজস্ব): সদৃশকোণী ত্রিভুজের বাহু নির্ণয়
$\triangle ABC$ ও $\triangle DEF$-এ $\angle A=\angle D$, $\angle B=\angle E$। $AB=6$ সেমি, $AC=9$ সেমি, $BC=12$ সেমি এবং $DE=4$ সেমি হলে $DF$ ও $EF$ কত?

::: sol
দুই জোড়া কোণ সমান, তাই $\angle C=\angle F$; ত্রিভুজ দুটি সদৃশকোণী। উপপাদ্য ৩২ অনুসারে

$$\frac{AB}{DE}=\frac{AC}{DF}=\frac{BC}{EF} \quad\text{এবং}\quad \frac{AB}{DE}=\frac64=\frac32$$

$$\begin{aligned}
\frac{9}{DF}&=\frac32 &\Rightarrow\ 3\,DF&=18 &\Rightarrow\ DF&=6 \\
\frac{12}{EF}&=\frac32 &\Rightarrow\ 3\,EF&=24 &\Rightarrow\ EF&=8
\end{aligned}$$

**উত্তর:** $DF=6$ সেমি, $EF=8$ সেমি।
:::
:::

::: example উদাহরণ (নিজস্ব): ছায়া মেপে গাছের উচ্চতা
একই সময়ে $1.5$ মিটার লম্বা একটি খাড়া খুঁটির ছায়া $2$ মিটার এবং পাশের একটি গাছের ছায়া $12$ মিটার। গাছটির উচ্চতা কত?

::: sol
::: fig চিত্র: গাছ ও খুঁটির ছায়া (একই মাপনীতে)
<svg viewBox="0 0 400 225" width="360" class="anim">
<line x1="60" y1="190" x2="60" y2="46" class="thick sC s1"/>
<line x1="60" y1="190" x2="252" y2="190" class="s2"/>
<line x1="60" y1="46" x2="252" y2="190" class="hl dash s2"/>
<path d="M60 180 h10 v10" class="thin s2"/>
<path d="M 232 190 A 20 20 0 0 1 236 178" class="arc s2"/>
<text x="48" y="112" class="lbl s1" text-anchor="end">h</text>
<text x="156" y="209" class="num s2" text-anchor="middle">12 মি</text>
<line x1="320" y1="190" x2="320" y2="166" class="thick sC s3"/>
<line x1="320" y1="190" x2="352" y2="190" class="s4"/>
<line x1="320" y1="166" x2="352" y2="190" class="hl dash s4"/>
<path d="M320 184 h6 v6" class="thin s4"/>
<path d="M 340 190 A 12 12 0 0 1 342.4 182.8" class="arc s4"/>
<text x="313" y="182" class="num s3" text-anchor="end">1.5 মি</text>
<text x="336" y="209" class="num s4" text-anchor="middle">2 মি</text>
<text x="60" y="34" class="bn s1" text-anchor="middle">গাছ</text>
<text x="320" y="154" class="bn s3" text-anchor="middle">খুঁটি</text>
</svg>
:::

গাছ ও খুঁটি দুটিই মাটির সাথে $90^\circ$ কোণে দাঁড়িয়ে। একই সময়ে সূর্যের রশ্মিগুলো সমান্তরাল, তাই মাটির সাথে সমান কোণ করে। দুই জোড়া কোণ সমান, তাই ত্রিভুজ দুটি সদৃশকোণী।

গাছের উচ্চতা $h$ মিটার হলে উপপাদ্য ৩২ অনুসারে

$$\begin{aligned}
\frac{h}{1.5}&=\frac{12}{2} \\
h&=6\times1.5=9
\end{aligned}$$

**উত্তর:** $9$ মিটার।
:::
:::

::: example উদাহরণ (নিজস্ব): সমান্তরাল রেখাংশের দৈর্ঘ্য
$\triangle ABC$-এ $DE \parallel BC$; $D$ ও $E$ যথাক্রমে $AB$ ও $AC$-এর উপর। $AD=3$ সেমি, $DB=2$ সেমি, $BC=10$ সেমি হলে $DE$ কত?

::: sol
::: fig চিত্র: $DE \parallel BC$
<svg viewBox="0 0 330 220" width="270">
<polygon points="130,30 40,190 290,190"/>
<polygon points="130,30 76,126 226,126" class="fillA"/>
<text x="130" y="20" class="lbl" text-anchor="middle">A</text>
<text x="28" y="204" class="lbl" text-anchor="middle">B</text>
<text x="302" y="204" class="lbl" text-anchor="middle">C</text>
<text x="62" y="128" class="lbl" text-anchor="middle">D</text>
<text x="240" y="128" class="lbl" text-anchor="middle">E</text>
<text x="93" y="76" class="num" text-anchor="end">3</text>
<text x="48" y="160" class="num" text-anchor="end">2</text>
<text x="165" y="208" class="num" text-anchor="middle">10</text>
<text x="151" y="143" class="num" text-anchor="middle">?</text>
</svg>
:::

$DE \parallel BC$ বলে $\angle ADE=\angle ABC$ এবং $\angle AED=\angle ACB$ (অনুরূপ কোণ), আর $\angle A$ সাধারণ। তাই $\triangle ADE$ ও $\triangle ABC$ সদৃশকোণী।

$$\begin{aligned}
\frac{DE}{BC}&=\frac{AD}{AB} && [\text{উপপাদ্য ৩২}] \\
\frac{DE}{10}&=\frac{3}{3+2}=\frac35 \\
DE&=6
\end{aligned}$$

**উত্তর:** $DE=6$ সেমি।
:::
:::

::: warn
$\dfrac{DE}{BC}=\dfrac{AD}{DB}$ লেখা ভুল। $DB$ সদৃশ ত্রিভুজ দুটির ($\triangle ADE$ ও $\triangle ABC$) কোনোটিরই বাহু নয়, $AB$ বাহুর একটি অংশ মাত্র। $DE$ ও $BC$-এর অনুপাতে সবসময় **পুরো বাহু** $AB$ নাও: $\dfrac{DE}{BC}=\dfrac{AD}{AB}$।
:::

::: example উদাহরণ (নিজস্ব): সমান্তরাল নয়, তবু সদৃশ
$\triangle ABC$-এর $AB$ ও $AC$ বাহুর উপর $D$ ও $E$ বিন্দু এমন যে, $\angle ADE=\angle ACB$। প্রমাণ করো যে, $AD\cdot AB=AE\cdot AC$। $AD=6$, $AB=12$, $AC=9$, $BC=10.5$ সেমি হলে $AE$ ও $DE$ নির্ণয় করো।

::: sol
::: fig চিত্র: $\angle ADE=\angle ACB$; $DE$ ও $BC$ সমান্তরাল নয়
<svg viewBox="0 0 310 225" width="290" class="anim">
<polygon points="30,190 270,190 125.6,37.5"/>
<line x1="150" y1="190" x2="115" y2="54.4" pathLength="1" class="aux draw s1"/>
<path d="M 132 190 A 18 18 0 0 1 145.5 172.6" class="arc s2"/>
<path d="M 119.2 47.7 A 12 12 0 0 0 133.9 46.2" class="arc s2"/>
<text x="18" y="204" class="lbl" text-anchor="middle">A</text>
<text x="282" y="204" class="lbl" text-anchor="middle">B</text>
<text x="125.6" y="27" class="lbl" text-anchor="middle">C</text>
<text x="150" y="208" class="lbl s1" text-anchor="middle">D</text>
<text x="101" y="54" class="lbl s1" text-anchor="middle">E</text>
</svg>
:::

**প্রমাণ:** $\triangle ADE$ ও $\triangle ACB$-এ

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle DAE=\angle CAB$ | একই কোণ $\angle A$ |
| ২. $\angle ADE=\angle ACB$ | দেওয়া আছে |
| ৩. $\angle AED=\angle ABC$ | ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$ |
| ৪. $\therefore \dfrac{AD}{AC}=\dfrac{AE}{AB}=\dfrac{DE}{CB}$ | উপপাদ্য ৩২; মিল $A\to A$, $D\to C$, $E\to B$ |
| ৫. $\therefore AD\cdot AB=AE\cdot AC$ | আড়গুণন — **(প্রমাণিত)** |

**মান নির্ণয়:**

$$\begin{aligned}
6\times12&=AE\times9 &\Rightarrow\ AE&=8 \\
\frac{DE}{10.5}&=\frac{AD}{AC}=\frac69 &\Rightarrow\ DE&=10.5\times\frac23=7
\end{aligned}$$

**উত্তর:** $AE=8$ সেমি, $DE=7$ সেমি।
:::
:::

::: warn
চিত্রে পাশাপাশি আছে বলেই $AD$-এর অনুরূপ বাহু $AB$ ধরে নিও না। আগের উদাহরণে $AD$-এর অনুরূপ ছিল $AB$, এখানে $AC$। অনুরূপ বাহু চেনার নিয়ম: **সমান কোণের বিপরীত বাহু** দুটি পরস্পর অনুরূপ।
:::
