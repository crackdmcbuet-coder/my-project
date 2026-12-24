## ৮.৪ চতুর্ভুজ ক্ষেত্রের ক্ষেত্রফল

::: easy ক্ষেত্রফল মানে কী, আর চতুর্ভুজে তা কীভাবে পাই
কোনো আকৃতি সমতলে **কতটুকু জায়গা দখল করে**, সেটিই তার ক্ষেত্রফল। ঘরের মেঝেতে কয়টি টাইলস লাগবে, জমিটা কত বড়, দেয়াল রং করতে কতটুকু রং লাগবে — এসবই ক্ষেত্রফলের হিসাব। ক্ষেত্রফলের একক বর্গ সেমি, বর্গ মিটার ইত্যাদি।

চতুর্ভুজের ক্ষেত্রফল বের করার মূল বুদ্ধি সেই পুরোনো কৌশল: **একটি কর্ণ আঁকলে চতুর্ভুজ দুটি ত্রিভুজে ভাগ হয়।** তাই

চতুর্ভুজ ক্ষেত্রের ক্ষেত্রফল = ত্রিভুজ দুটির ক্ষেত্রফলের যোগফল।
:::

::: formula আগে থেকে জানা সূত্র
- ত্রিভুজক্ষেত্রের ক্ষেত্রফল $= \dfrac{১}{২} \times \text{ভূমি} \times \text{উচ্চতা}$
- আয়তক্ষেত্রের ক্ষেত্রফল $= \text{দৈর্ঘ্য} \times \text{প্রস্থ}$
- বর্গক্ষেত্রের ক্ষেত্রফল $= (\text{বাহু})^{২}$
- সামান্তরিকক্ষেত্রের ক্ষেত্রফল $= \text{ভূমি} \times \text{উচ্চতা}$
:::

পাঠ্যবই মনে করিয়ে দিয়েছে: একটি আয়ত ও একটি সামান্তরিকের **ভূমি ও উচ্চতা একই** হলে তাদের ক্ষেত্রফলও সমান। নিচের চিত্রে কারণটা দেখো — সামান্তরিকের এক পাশের বাড়তি ত্রিভুজটি কেটে অন্য পাশে বসালে সেটি ঠিক একটি আয়ত হয়ে যায়; জায়গা একটুও বাড়ে-কমে না।

<svg viewBox="0 0 444.1 121.3" width="444" data-caption="চিত্র: সামান্তরিকের বাঁ পাশের ত্রিভুজটি কেটে ডান পাশে বসালে একই ভূমি ও উচ্চতার আয়ত হয়">
<polygon points="16,86 146,86 181,16 51,16" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="16,86 51,86 51,16" fill="#fecaca" stroke="#1e293b" stroke-width="1.1" stroke-linejoin="round"/>
<text x="81" y="103.1" font-size="11.5" text-anchor="middle" fill="#1e293b">ভূমি</text>
<text x="61" y="54.8" font-size="10.5" text-anchor="start" fill="#1e293b">উচ্চতা</text>
<line x1="196" y1="51" x2="231" y2="51" stroke="#475569" stroke-width="1.3"/>
<polygon points="231,51 225,54 225,48" fill="#475569"/>
<polygon points="251,86 381,86 381,16 251,16" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="346,86 381,86 381,16" fill="#fecaca" stroke="#1e293b" stroke-width="1.1" stroke-linejoin="round"/>
<text x="316" y="103.1" font-size="11.5" text-anchor="middle" fill="#1e293b">ভূমি</text>
<text x="389" y="54.8" font-size="10.5" text-anchor="start" fill="#1e293b">উচ্চতা</text>
</svg>

::: warn
সামান্তরিকের "উচ্চতা" মানে তার হেলানো বাহুর দৈর্ঘ্য **নয়**। উচ্চতা হলো সমান্তরাল দুই বাহুর মধ্যকার **লম্ব দূরত্ব** (খাড়া মাপ)।
:::

এবার দুটি নতুন সূত্র — ট্রাপিজিয়াম ও রম্বসের।

### (ক) ট্রাপিজিয়াম ক্ষেত্রের ক্ষেত্রফল

মনে করি, $ABCD$ একটি ট্রাপিজিয়াম যেখানে $AB \parallel CD$, $AB = a$, $CD = b$ এবং $AB$ ও $CD$-এর লম্ব দূরত্ব $= h$।

<svg viewBox="0 0 272 194.3" width="272" data-caption="চিত্র: ট্রাপিজিয়াম = সামান্তরিক AECD + ত্রিভুজ CEB">
<polygon points="41,122.2 166,122.2 201,42.2 76,42.2" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="166,122.2 231,122.2 201,42.2" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<line x1="76" y1="42.2" x2="76" y2="122.2" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<line x1="201" y1="42.2" x2="201" y2="122.2" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<polyline points="76,115.2 69,115.2 69,122.2" fill="none" stroke="#1e293b" stroke-width="1.1"/>
<polyline points="201,115.2 208,115.2 208,122.2" fill="none" stroke="#1e293b" stroke-width="1.1"/>
<text x="84" y="86.8" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">h</text>
<text x="209" y="86.8" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">h</text>
<text x="138" y="35.8" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">b</text>
<line x1="41" y1="152.2" x2="231" y2="152.2" stroke="#475569" stroke-width="1"/>
<polygon points="231,152.2 225,155.2 225,149.2" fill="#475569"/>
<polygon points="41,152.2 47,149.2 47,155.2" fill="#475569"/>
<text x="136" y="167.8" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a</text>
<text x="103" y="137.8" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">b</text>
<text x="198" y="137.8" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a − b</text>
<text x="30" y="127.2" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">A</text>
<text x="242" y="127.2" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">B</text>
<text x="210.2" y="38" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">C</text>
<text x="66.8" y="38" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">D</text>
<text x="166" y="138.2" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">E</text>
</svg>

$C$ বিন্দু দিয়ে $DA \parallel CE$ আঁকি, যা $AB$-কে $E$ বিন্দুতে ছেদ করে। তাহলে $AECD$ চতুর্ভুজের $AE \parallel DC$ এবং $DA \parallel CE$, অর্থাৎ $AECD$ একটি সামান্তরিক।

সামান্তরিকের বিপরীত বাহু সমান বলে $AE = DC = b$। সুতরাং $EB = AB - AE = a - b$।

এখন চিত্র থেকে,

ট্রাপিজিয়াম $ABCD$-এর ক্ষেত্রফল = সামান্তরিক $AECD$-এর ক্ষেত্রফল + $\triangle CEB$-এর ক্ষেত্রফল

সামান্তরিক $AECD$-এর ভূমি $AE = b$ ও উচ্চতা $h$; আর $\triangle CEB$-এর ভূমি $EB = a - b$ ও উচ্চতা $h$। সুতরাং,

$$\begin{aligned}
\text{ট্রাপিজিয়াম ক্ষেত্রের ক্ষেত্রফল} &= b \times h + \dfrac{১}{২}(a - b) \times h \\
&= bh + \dfrac{১}{২}ah - \dfrac{১}{২}bh \\
&= \dfrac{১}{২}ah + \dfrac{১}{২}bh \\
&= \dfrac{১}{২}(a + b) \times h
\end{aligned}$$

::: formula ট্রাপিজিয়াম
ট্রাপিজিয়ামক্ষেত্রের ক্ষেত্রফল $= \dfrac{১}{২}(a + b) \times h$

অর্থাৎ, **ট্রাপিজিয়াম ক্ষেত্রের ক্ষেত্রফল = সমান্তরাল বাহুদ্বয়ের গড় × উচ্চতা**

(এখানে $a$ ও $b$ সমান্তরাল বাহু দুটির দৈর্ঘ্য, $h$ তাদের মধ্যকার লম্ব দূরত্ব।)
:::

::: easy সূত্রটি মনে রাখার যুক্তি
ট্রাপিজিয়ামের ওপরের বাহু ছোট, নিচের বাহু বড়। এই দুইয়ের **গড়** নিলে যে "মাঝারি" দৈর্ঘ্য পাওয়া যায়, সেই দৈর্ঘ্যের ও একই উচ্চতার একটি আয়ত ঠিক ততটুকুই জায়গা নেয়। তাই: গড় $\dfrac{a + b}{২}$, তারপর গুণ উচ্চতা $h$।

**একটি হিসাব:** কোনো ট্রাপিজিয়ামের সমান্তরাল বাহু দুটি ১২ সেমি ও ৮ সেমি এবং তাদের লম্ব দূরত্ব ৫ সেমি হলে,

ক্ষেত্রফল $= \dfrac{১}{২}(১২ + ৮) \times ৫ = \dfrac{১}{২} \times ২০ \times ৫ = ৫০$ বর্গ সেমি।
:::

::: work কাজ (পৃষ্ঠা ১৩০)
**১।** বিকল্প পদ্ধতিতে ট্রাপিজিয়াম ক্ষেত্রের ক্ষেত্রফল নির্ণয় করো।

::: sol
**কর্ণ এঁকে দুটি ত্রিভুজে ভাগ করার পদ্ধতি:**

মনে করি, $ABCD$ ট্রাপিজিয়ামে $AB \parallel CD$, $AB = a$, $CD = b$ এবং সমান্তরাল বাহুদ্বয়ের লম্ব দূরত্ব $h$। $A$ ও $C$ যোগ করি। $AC$ কর্ণ ট্রাপিজিয়ামটিকে $\triangle ABC$ ও $\triangle ACD$-তে ভাগ করে।

<svg viewBox="0 0 270.5 167.2" width="270" data-caption="চিত্র: AC কর্ণ ট্রাপিজিয়ামকে দুটি ত্রিভুজে ভাগ করে; দুটিরই উচ্চতা h">
<polygon points="39.2,123.5 229.2,123.5 199.2,43.5" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="39.2,123.5 199.2,43.5 74.2,43.5" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<line x1="74.2" y1="43.5" x2="39.2" y2="43.5" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<line x1="39.2" y1="123.5" x2="39.2" y2="43.5" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<line x1="199.2" y1="43.5" x2="199.2" y2="123.5" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<polyline points="39.2,50.5 46.2,50.5 46.2,43.5" fill="none" stroke="#1e293b" stroke-width="1.1"/>
<polyline points="199.2,116.5 206.2,116.5 206.2,123.5" fill="none" stroke="#1e293b" stroke-width="1.1"/>
<text x="30.2" y="88.2" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">h</text>
<text x="207.2" y="92.2" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">h</text>
<text x="136.2" y="37.2" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">b</text>
<text x="134.2" y="140.2" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a</text>
<text x="30" y="137.8" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">A</text>
<text x="240.5" y="135.1" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">B</text>
<text x="208.4" y="39.4" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">C</text>
<text x="76.3" y="36.7" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">D</text>
<text x="30" y="39.4" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">M</text>
<text x="199.2" y="140.6" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">N</text>
</svg>

$C$ থেকে $AB$-এর ওপর $CN$ লম্ব আঁকি এবং $A$ থেকে $CD$-এর বর্ধিতাংশের ওপর $AM$ লম্ব আঁকি। $AB \parallel CD$ বলে দুই রেখার লম্ব দূরত্ব সব জায়গায় সমান, তাই $CN = AM = h$।

- $\triangle ABC$-এর ভূমি $AB = a$, উচ্চতা $CN = h$; ক্ষেত্রফল $= \dfrac{১}{২}ah$
- $\triangle ACD$-এর ভূমি $CD = b$, উচ্চতা $AM = h$; ক্ষেত্রফল $= \dfrac{১}{২}bh$

ট্রাপিজিয়াম $ABCD$-এর ক্ষেত্রফল = $\triangle ABC$-এর ক্ষেত্রফল + $\triangle ACD$-এর ক্ষেত্রফল। সুতরাং,

$$\begin{aligned}
\text{ট্রাপিজিয়াম ক্ষেত্রের ক্ষেত্রফল} &= \dfrac{১}{২}ah + \dfrac{১}{২}bh \\
&= \dfrac{১}{২}(a + b) \times h
\end{aligned}$$

দুই পদ্ধতিতেই একই সূত্র পাওয়া গেল।
:::
:::

### (খ) রম্বস ক্ষেত্রের ক্ষেত্রফল

রম্বসের কর্ণদ্বয় পরস্পরকে সমকোণে সমদ্বিখণ্ডিত করে (উপপাদ্য ৫)। তাই রম্বসের শুধু দুই কর্ণের দৈর্ঘ্য জানা থাকলেই তার ক্ষেত্রফল বের করা যায়।

মনে করি, $ABCD$ রম্বসের $AC$ ও $BD$ কর্ণদ্বয় পরস্পরকে $O$ বিন্দুতে ছেদ করে। কর্ণদ্বয়ের দৈর্ঘ্যকে যথাক্রমে $a$ ও $b$ দ্বারা নির্দেশ করি, অর্থাৎ $AC = a$ এবং $BD = b$।

<svg viewBox="0 0 283.3 186.7" width="283" data-caption="চিত্র: ABCD রম্বস; AC = a, BD = b">
<polygon points="116.6,43.3 41.6,143.3 166.6,143.3" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="116.6,43.3 166.6,143.3 241.6,43.3" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<line x1="41.6" y1="143.3" x2="241.6" y2="43.3" stroke="#1e293b" stroke-width="1.4"/>
<polyline points="145.2,100.5 152.4,96.9 148.8,89.7" fill="none" stroke="#1e293b" stroke-width="1.1"/>
<text x="110.8" y="36.7" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">A</text>
<text x="30" y="154.2" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">B</text>
<text x="172.4" y="160" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">C</text>
<text x="253.3" y="42.6" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">D</text>
<text x="126.9" y="95.8" font-size="14" text-anchor="middle" font-style="italic" fill="#1e293b">O</text>
</svg>

$BD \perp AC$ এবং $O$, $BD$-এর মধ্যবিন্দু। তাই $DO = BO = \dfrac{১}{২}b$। ফলে

- $\triangle DAC$-এর ভূমি $AC = a$ এবং উচ্চতা $DO = \dfrac{১}{২}b$
- $\triangle BAC$-এর ভূমি $AC = a$ এবং উচ্চতা $BO = \dfrac{১}{২}b$

রম্বস $ABCD$-এর ক্ষেত্রফল = $\triangle DAC$-এর ক্ষেত্রফল + $\triangle BAC$-এর ক্ষেত্রফল। সুতরাং,

$$\begin{aligned}
\text{রম্বস ক্ষেত্রের ক্ষেত্রফল} &= \dfrac{১}{২} \cdot a \times \dfrac{১}{২}b + \dfrac{১}{২} \cdot a \times \dfrac{১}{২}b \\
&= \dfrac{১}{৪}ab + \dfrac{১}{৪}ab \\
&= \dfrac{১}{২}a \times b
\end{aligned}$$

::: formula রম্বস
রম্বসক্ষেত্রের ক্ষেত্রফল $= \dfrac{১}{২} \times a \times b$

অর্থাৎ, **রম্বস ক্ষেত্রের ক্ষেত্রফল = কর্ণদ্বয়ের গুণফলের অর্ধেক**
:::

::: easy ছবিতে বুঝে নাও
রম্বসটিকে এমনভাবে বসাও যেন কর্ণ দুটি আড়াআড়ি ও খাড়াখাড়ি থাকে। এবার তার চার কোনা ছুঁয়ে একটি আয়ত আঁকো। আয়তটির দৈর্ঘ্য $a$, প্রস্থ $b$; ক্ষেত্রফল $a \times b$। রম্বসের বাইরে চার কোনায় যে চারটি ছোট ত্রিভুজ পড়ে থাকে, সেগুলো ভেতরের চারটি ত্রিভুজের হুবহু সমান। অর্থাৎ রম্বসটি আয়তের ঠিক **অর্ধেক**: $\dfrac{১}{২}ab$।

<svg viewBox="0 0 238 173.2" width="238" data-caption="চিত্র: রম্বসটি বাইরের আয়তের ঠিক অর্ধেক জায়গা নেয়">
<rect x="24" y="24" width="170" height="104" fill="#f1f5f9" stroke="#64748b" stroke-width="1.1"/>
<polygon points="24,76 109,128 194,76 109,24" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<line x1="24" y1="76" x2="194" y2="76" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<line x1="109" y1="128" x2="109" y2="24" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<text x="109" y="146.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a</text>
<text x="208" y="80.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">b</text>
</svg>

**একটি হিসাব:** কোনো রম্বসের কর্ণ দুটি ১০ সেমি ও ৮ সেমি হলে ক্ষেত্রফল $= \dfrac{১}{২} \times ১০ \times ৮ = ৪০$ বর্গ সেমি।
:::

::: warn
- রম্বসের ক্ষেত্রফল "বাহু × বাহু" **নয়** — ওটা শুধু বর্গের জন্য। রম্বসে লাগবে দুই **কর্ণ**।
- গুণফলের **অর্ধেক** নিতে ভুলো না। $\dfrac{১}{২}$ বাদ পড়লে উত্তর দ্বিগুণ হয়ে যাবে।
- ট্রাপিজিয়ামে $h$ হলো সমান্তরাল বাহু দুটির লম্ব দূরত্ব, হেলানো বাহুর দৈর্ঘ্য নয়।
:::

## ৮.৫ ঘনবস্তু

::: easy সমতল চিত্র বনাম ঘনবস্তু
এতক্ষণ যা পড়লে — ত্রিভুজ, চতুর্ভুজ — সব কাগজের ওপর আঁকা **চ্যাপ্টা** চিত্র; এদের শুধু দৈর্ঘ্য ও প্রস্থ আছে। কিন্তু বই, বাক্স, ইট, ফুটবল হাতে ধরা যায়, জায়গা দখল করে। এদের **দৈর্ঘ্য, প্রস্থ ও উচ্চতা** — তিনটিই আছে। এ রকম বস্তুই **ঘনবস্তু**। ঘনবস্তু আয়তাকার, বর্গাকার, গোলাকার বা অন্য নানা আকারের হতে পারে।
:::

<svg viewBox="0 0 237 168.2" width="237" data-caption="চিত্র-১: আয়তাকার ঘনবস্তু (দৈর্ঘ্য a, প্রস্থ b, উচ্চতা c)">
<polygon points="41,124 171,124 171,52 41,52" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="41,52 171,52 213,24 83,24" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="171,124 213,96 213,24 171,52" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<line x1="41" y1="124" x2="83" y2="96" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<line x1="83" y1="96" x2="213" y2="96" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<line x1="83" y1="96" x2="83" y2="24" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<text x="106" y="141.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a</text>
<text x="201" y="122.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">b</text>
<text x="30" y="92.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">c</text>
</svg>

::: def আয়তাকার ঘনবস্তু
ইট, বই, ম্যাচবাক্স, আলমারির মতো যে ঘনবস্তুর **ছয়টি পৃষ্ঠ বা তলের প্রত্যেকটি একটি আয়তক্ষেত্র**, তা আয়তাকার ঘনবস্তু (চিত্র-১)। এর পরস্পর বিপরীত পাশের পৃষ্ঠদ্বয় সমান ও সমান্তরাল। কাজেই বিপরীত দুইটি পৃষ্ঠের ক্ষেত্রফল সমান।
:::

<svg viewBox="0 0 174 168.2" width="174" data-caption="চিত্র-২: ঘনক (সব ধার সমান, a)">
<polygon points="41,124 119,124 119,46 41,46" fill="#dbeafe" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="41,46 119,46 149,24 71,24" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<polygon points="119,124 149,102 149,24 119,46" fill="#fef3c7" stroke="#1e293b" stroke-width="1.5" stroke-linejoin="round"/>
<line x1="41" y1="124" x2="71" y2="102" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<line x1="71" y1="102" x2="149" y2="102" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<line x1="71" y1="102" x2="71" y2="24" stroke="#1e293b" stroke-width="1.1" stroke-dasharray="5 4"/>
<text x="80" y="141.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a</text>
<text x="144" y="124.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a</text>
<text x="30" y="89.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a</text>
</svg>

::: def ঘনক
লুডুর ছক্কা, বরফের টুকরা বা রুবিকস কিউবের মতো যে ঘনবস্তুর **ছয়টি পৃষ্ঠই পরস্পর সমান বর্গক্ষেত্র**, তা বর্গাকার ঘনবস্তু বা **ঘনক** (চিত্র-২)। দুইটি পৃষ্ঠ যে রেখাংশে মিলিত হয়, তাকে ঘনকের **ধার** বা বাহু বলে। ঘনকের সব ধার পরস্পর সমান; কাজেই সব পৃষ্ঠের ক্ষেত্রফলও পরস্পর সমান।
:::

| | পৃষ্ঠ (তল) | ধার | শীর্ষ (কোনা) |
|:---|:---:|:---:|:---:|
| আয়তাকার ঘনবস্তু | ৬টি আয়তক্ষেত্র | ১২টি | ৮টি |
| ঘনক | ৬টি সমান বর্গক্ষেত্র | ১২টি (সব সমান) | ৮টি |

চিত্রে ভাঙা রেখাগুলো হলো পেছনের সেই ধার, যেগুলো সামনে থেকে দেখা যায় না।

### ঘনবস্তুর পৃষ্ঠের ক্ষেত্রফল নির্ণয়

::: easy "সমগ্র পৃষ্ঠের ক্ষেত্রফল" মানে কী
একটি বাক্সকে চারদিক থেকে রঙিন কাগজে মুড়তে চাও। মোট কতটুকু কাগজ লাগবে? বাক্সের ছয়টি পিঠের ক্ষেত্রফল আলাদা করে বের করে যোগ করলেই উত্তর পাবে। এই যোগফলই **সমগ্র পৃষ্ঠের ক্ষেত্রফল**।
:::

#### (ক) আয়তাকার ঘনবস্তু

মনে করি, একটি আয়তাকার ঘনবস্তুর দৈর্ঘ্য $a$ একক, প্রস্থ $b$ একক এবং উচ্চতা $c$ একক। বাক্সটির জোড়াগুলো খুলে ছয়টি পৃষ্ঠ সমতলে বিছিয়ে দিলে নিচের মতো দেখাবে:

<svg viewBox="0 0 332 211.2" width="332" data-caption="চিত্র: আয়তাকার ঘনবস্তুর ছয়টি পৃষ্ঠ খুলে সমতলে বিছানো হয়েছে (একই রঙের পৃষ্ঠ দুটি সমান)">
<rect x="30" y="66" width="92" height="60" fill="#dbeafe" stroke="#1e293b" stroke-width="1.4"/>
<text x="76" y="101.4" font-size="15" text-anchor="middle" font-weight="700" fill="#1e293b">১</text>
<rect x="122" y="66" width="52" height="60" fill="#fef3c7" stroke="#1e293b" stroke-width="1.4"/>
<text x="148" y="101.4" font-size="15" text-anchor="middle" font-weight="700" fill="#1e293b">২</text>
<rect x="174" y="66" width="92" height="60" fill="#dbeafe" stroke="#1e293b" stroke-width="1.4"/>
<text x="220" y="101.4" font-size="15" text-anchor="middle" font-weight="700" fill="#1e293b">৩</text>
<rect x="266" y="66" width="52" height="60" fill="#fef3c7" stroke="#1e293b" stroke-width="1.4"/>
<text x="292" y="101.4" font-size="15" text-anchor="middle" font-weight="700" fill="#1e293b">৪</text>
<rect x="174" y="14" width="92" height="52" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.4"/>
<text x="220" y="45.4" font-size="15" text-anchor="middle" font-weight="700" fill="#1e293b">৬</text>
<rect x="174" y="126" width="92" height="52" fill="#e6f4f1" stroke="#1e293b" stroke-width="1.4"/>
<text x="220" y="157.4" font-size="15" text-anchor="middle" font-weight="700" fill="#1e293b">৫</text>
<text x="76" y="142.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a</text>
<text x="148" y="142.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">b</text>
<text x="292" y="142.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">b</text>
<text x="220" y="194.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">a</text>
<text x="20" y="100.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">c</text>
<text x="164" y="44.7" font-size="13" text-anchor="middle" font-style="italic" fill="#1e293b">b</text>
</svg>

| পৃষ্ঠ | মাপ | প্রতিটির ক্ষেত্রফল | দুটি মিলে |
|:---|:---:|:---:|:---:|
| ১ ও ৩ (সামনে ও পেছনে) | $a \times c$ | $ac$ | $২ac$ |
| ২ ও ৪ (দুই পাশে) | $b \times c$ | $bc$ | $২bc$ |
| ৫ ও ৬ (নিচে ও ওপরে) | $a \times b$ | $ab$ | $২ab$ |

$$\begin{aligned}
\therefore \text{সমগ্র পৃষ্ঠের ক্ষেত্রফল} &= \{(ab + ab) + (bc + bc) + (ac + ac)\} \text{ বর্গ একক} \\
&= (২ab + ২bc + ২ac) \text{ বর্গ একক} \\
&= ২(ab + bc + ac) \text{ বর্গ একক}
\end{aligned}$$

::: formula আয়তাকার ঘনবস্তু
দৈর্ঘ্য $a$, প্রস্থ $b$ ও উচ্চতা $c$ একক হলে,

সমগ্র পৃষ্ঠের ক্ষেত্রফল $= ২(ab + bc + ac)$ বর্গ একক
:::

#### (খ) ঘনক

একটি ঘনকের ধার $a$ একক হলে এর ছয়টি পৃষ্ঠের প্রতিটি $a$ একক বাহুর একটি বর্গক্ষেত্র; প্রতিটির ক্ষেত্রফল $= a \times a = a^{২}$ বর্গ একক।

::: formula ঘনক
ধার $a$ একক হলে, ঘনকের সমগ্র পৃষ্ঠের ক্ষেত্রফল $= ৬a^{২}$ বর্গ একক
:::

আয়তাকার ঘনবস্তুর সূত্রে $b = a$ ও $c = a$ বসালেও একই ফল আসে: $২(a \cdot a + a \cdot a + a \cdot a) = ২ \times ৩a^{২} = ৬a^{২}$।

::: example উদাহরণ (পৃষ্ঠা ১৩১)
একটি আয়তাকার ঘনবস্তুর দৈর্ঘ্য ৭.৫ সে.মি., প্রস্থ ৬ সে.মি. ও উচ্চতা ৪ সে.মি.। ঘনবস্তুটির সমগ্র পৃষ্ঠের ক্ষেত্রফল নির্ণয় করো।

::: sol
আমরা জানি, কোনো আয়তাকার ঘনবস্তুর দৈর্ঘ্য $a$ একক, প্রস্থ $b$ একক ও উচ্চতা $c$ একক হলে, বস্তুটির সমগ্র পৃষ্ঠের ক্ষেত্রফল $= ২(ab + bc + ac)$ বর্গ একক।

এখানে, $a = ৭.৫$ সে.মি., $b = ৬$ সে.মি. এবং $c = ৪$ সে.মি.

আগে তিনটি গুণফল আলাদা করে নিই: $ab = ৭.৫ \times ৬ = ৪৫$, $\;bc = ৬ \times ৪ = ২৪$, $\;ac = ৭.৫ \times ৪ = ৩০$।

$$\begin{aligned}
\therefore \text{সমগ্র পৃষ্ঠের ক্ষেত্রফল} &= ২(৭.৫ \times ৬ + ৬ \times ৪ + ৭.৫ \times ৪) \text{ বর্গ সে.মি.} \\
&= ২(৪৫ + ২৪ + ৩০) \text{ বর্গ সে.মি.} \\
&= ২ \times ৯৯ \text{ বর্গ সে.মি.} \\
&= ১৯৮ \text{ বর্গ সে.মি.}
\end{aligned}$$

**উত্তর:** ১৯৮ বর্গ সে.মি.
:::
:::

::: example আরও একটি উদাহরণ (ঘনক)
একটি ঘনকের ধার ৫ সে.মি. হলে এর সমগ্র পৃষ্ঠের ক্ষেত্রফল কত?

::: sol
ঘনকের একটি পৃষ্ঠের ক্ষেত্রফল $= ৫^{২} = ২৫$ বর্গ সে.মি.। পৃষ্ঠ আছে ৬টি।

$\therefore$ সমগ্র পৃষ্ঠের ক্ষেত্রফল $= ৬a^{২} = ৬ \times ২৫ = ১৫০$ বর্গ সে.মি.

**উত্তর:** ১৫০ বর্গ সে.মি.
:::
:::

::: warn
- সমগ্র পৃষ্ঠের ক্ষেত্রফল একটি **ক্ষেত্রফল**, তাই একক হবে **বর্গ** সে.মি. বা বর্গ মিটার — ঘন সে.মি. নয়।
- দৈর্ঘ্য, প্রস্থ ও উচ্চতা একই এককে না থাকলে আগে এক এককে আনো, তারপর সূত্রে বসাও।
- $২(ab + bc + ac)$-এ আগে বন্ধনীর ভেতরের তিনটি গুণফল যোগ করো, তারপর ২ দিয়ে গুণ করো। শুধু একটি পদকে ২ দিয়ে গুণ করলে ভুল হবে।
:::
