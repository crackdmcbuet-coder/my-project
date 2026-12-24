### টলেমির উপপাদ্য

::: concept আয়তক্ষেত্র দিয়ে শুরু
একটি আয়তের বাহু $3$ ও $4$ সেমি হলে প্রতিটি কর্ণ $5$ সেমি। এখন তিনটি গুণফল দেখো:

- দুই কর্ণের গুণফল $5\times5=25$
- এক জোড়া বিপরীত বাহুর গুণফল $3\times3=9$
- অন্য জোড়া বিপরীত বাহুর গুণফল $4\times4=16$

আর $25=9+16$। টলেমির উপপাদ্য বলে, এই মিল শুধু আয়তের নয়; বৃত্তে অন্তর্লিখিত **যেকোনো** চতুর্ভুজেই তা ঘটে।
:::

::: formula উপপাদ্য ১২ (টলেমির উপপাদ্য)
বৃত্তে অন্তর্লিখিত কোনো চতুর্ভুজের কর্ণ দুটির অন্তর্গত আয়তক্ষেত্রের ক্ষেত্রফল, তার দুই জোড়া বিপরীত বাহুর অন্তর্গত আয়তক্ষেত্র দুটির ক্ষেত্রফলের সমষ্টির সমান। $ABCD$ চতুর্ভুজের জন্য
$$AC\cdot BD=AB\cdot CD+BC\cdot AD$$
:::

"দুটি রেখাংশের অন্তর্গত আয়তক্ষেত্র" মানে ওই রেখাংশ দুটিকে দৈর্ঘ্য ও প্রস্থ ধরে আঁকা আয়তক্ষেত্র। তার ক্ষেত্রফল রেখাংশ দুটির দৈর্ঘ্যের গুণফল।

::: fig চিত্র: টলেমির উপপাদ্য — $\angle DAP=\angle BAC=x$
<svg viewBox="0 0 340 334" width="320" class="anim">
<circle cx="170" cy="166" r="138" pathLength="1" class="draw s1"/>
<line x1="158" y1="28.5" x2="44.9" y2="224.3" pathLength="1" class="draw s2"/>
<line x1="44.9" y1="224.3" x2="122.8" y2="295.7" pathLength="1" class="draw s2"/>
<line x1="122.8" y1="295.7" x2="295.1" y2="224.3" pathLength="1" class="draw s2"/>
<line x1="295.1" y1="224.3" x2="158" y2="28.5" pathLength="1" class="draw s2"/>
<line x1="158" y1="28.5" x2="122.8" y2="295.7" pathLength="1" class="draw s3"/>
<line x1="44.9" y1="224.3" x2="295.1" y2="224.3" pathLength="1" class="draw s3"/>
<path d="M141 58 A34 34 0 0 0 153.5 62.2" class="arc s4"/>
<text x="143.2" y="76.1" class="lbl small s4" text-anchor="middle">x</text>
<line x1="158" y1="28.5" x2="201.4" y2="224.3" pathLength="1" class="aux draw s5"/>
<path d="M165.3 61.7 A34 34 0 0 0 177.5 56.4" class="arc s5"/>
<text x="176.5" y="74.6" class="lbl small s5" text-anchor="middle">x</text>
<line x1="44.9" y1="224.3" x2="201.4" y2="224.3" pathLength="1" class="hl draw s6"/>
<line x1="201.4" y1="224.3" x2="295.1" y2="224.3" pathLength="1" class="sC thick draw s7"/>
<text x="156.8" y="19.6" class="lbl s2" text-anchor="middle">A</text>
<text x="32.2" y="235.2" class="lbl s2" text-anchor="middle">B</text>
<text x="118" y="313.8" class="lbl s2" text-anchor="middle">C</text>
<text x="307.8" y="235.2" class="lbl s2" text-anchor="middle">D</text>
<circle cx="201.4" cy="224.3" r="2.5" class="dot s5"/>
<text x="201.4" y="242.3" class="lbl s5" text-anchor="middle">P</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, বৃত্তে অন্তর্লিখিত $ABCD$ চতুর্ভুজের কর্ণ $AC$ ও $BD$। এর এক জোড়া বিপরীত বাহু $AB$ ও $CD$, অন্য জোড়া $BC$ ও $AD$। প্রমাণ করতে হবে যে, $AC\cdot BD=AB\cdot CD+BC\cdot AD$।

**অঙ্কন:** $\angle BAC$ কে $\angle DAC$ থেকে ছোট ধরি। $AD$ রেখাংশের $A$ বিন্দুতে $\angle BAC$ এর সমান করে $\angle DAP$ আঁকি, যেন $AP$ রেখা $BD$ কর্ণকে $P$ বিন্দুতে ছেদ করে।

::: concept $P$ বিন্দুটি কেন দরকার?
ডানপক্ষে দুটি আলাদা গুণফল আছে। $P$ বিন্দু $BD$ কর্ণকে দুই টুকরো করে: $BP$ টুকরোটি দেয় $AB\cdot CD$, আর $PD$ টুকরোটি দেয় $BC\cdot AD$। প্রতিটি টুকরোর জন্য এক জোড়া সদৃশকোণী ত্রিভুজ লাগে।
:::

::: fig চিত্র: দুই জোড়া সদৃশকোণী ত্রিভুজ আলাদা করে আঁকা; প্রতি জোড়ায় একই রঙের কোণ সমান
<svg viewBox="0 0 560 212" width="540" class="anim">
<polygon points="89.8,58.5 22,176 115.9,176" class="fillA s1"/>
<path d="M80.8 74.1 A18 18 0 0 0 93.7 76.1" class="arc s1"/>
<path d="M31 160.4 A18 18 0 0 1 40 176" class="aux s1"/>
<text x="89.8" y="51.5" class="lbl s1" text-anchor="middle">A</text>
<text x="13" y="189" class="lbl s1" text-anchor="middle">B</text>
<text x="124.9" y="189" class="lbl s1" text-anchor="middle">P</text>
<polygon points="244.7,36 163.9,176 275.7,176" class="fillA s2"/>
<path d="M235.7 51.6 A18 18 0 0 0 248.6 53.6" class="arc s2"/>
<path d="M172.9 160.4 A18 18 0 0 1 181.9 176" class="aux s2"/>
<text x="244.7" y="29" class="lbl s2" text-anchor="middle">A</text>
<text x="154.9" y="189" class="lbl s2" text-anchor="middle">C</text>
<text x="284.7" y="189" class="lbl s2" text-anchor="middle">D</text>
<polygon points="338.4,43.6 367.7,176 431.1,176" class="fillB s3"/>
<path d="M342.3 61.1 A18 18 0 0 0 348.7 58.3" class="arc s3"/>
<path d="M413.1 176 A18 18 0 0 1 420.8 161.3" class="aux s3"/>
<text x="338.4" y="36.6" class="lbl s3" text-anchor="middle">A</text>
<text x="358.7" y="189" class="lbl s3" text-anchor="middle">B</text>
<text x="440.1" y="189" class="lbl s3" text-anchor="middle">C</text>
<polygon points="457.1,58.5 483.1,176 539.3,176" class="fillB s4"/>
<path d="M461 76.1 A18 18 0 0 0 467.4 73.3" class="arc s4"/>
<path d="M521.3 176 A18 18 0 0 1 529 161.3" class="aux s4"/>
<text x="457.1" y="51.5" class="lbl s4" text-anchor="middle">A</text>
<text x="474.1" y="189" class="lbl s4" text-anchor="middle">P</text>
<text x="548.3" y="189" class="lbl s4" text-anchor="middle">D</text>
<text x="148.9" y="206" class="bn" text-anchor="middle">জোড়া ১</text>
<text x="453.5" y="206" class="bn" text-anchor="middle">জোড়া ২</text>
<line x1="301.7" y1="14" x2="301.7" y2="200" class="dash thin"/>
</svg>
:::

<div style="break-after:avoid">

**প্রমাণ:** প্রথম জোড়া ত্রিভুজ $\triangle ABP$ ও $\triangle ACD$ নিই।

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle BAC=\angle DAP$ | অঙ্কন অনুসারে |
| ২. $\angle BAC+\angle CAP=\angle DAP+\angle CAP$, অর্থাৎ $\angle BAP=\angle CAD$ | উভয়পক্ষে $\angle CAP$ যোগ করে |
| ৩. $\angle ABD=\angle ACD$, অর্থাৎ $\angle ABP=\angle ACD$ | একই চাপ $AD$ এর উপর বৃত্তস্থ কোণ |
| ৪. অবশিষ্ট $\angle APB=$ অবশিষ্ট $\angle ADC$ | তিন কোণের সমষ্টি দুই সমকোণ |
| ৫. $\therefore \triangle ABP$ ও $\triangle ACD$ সদৃশকোণী | ধাপ ২, ৩ ও ৪ |
| ৬. $\dfrac{BP}{CD}=\dfrac{AB}{AC}$, অর্থাৎ $AC\cdot BP=AB\cdot CD \;\cdots (1)$ | অনুরূপ বাহুগুলো সমানুপাতিক |

<div style="break-after:avoid">

এবার দ্বিতীয় জোড়া $\triangle ABC$ ও $\triangle APD$ নিই।

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ৭. $\angle BAC=\angle PAD$ | অঙ্কন অনুসারে |
| ৮. $\angle ACB=\angle ADB$, অর্থাৎ $\angle ACB=\angle ADP$ | একই চাপ $AB$ এর উপর বৃত্তস্থ কোণ |
| ৯. অবশিষ্ট $\angle ABC=$ অবশিষ্ট $\angle APD$ | তিন কোণের সমষ্টি দুই সমকোণ |
| ১০. $\therefore \triangle ABC$ ও $\triangle APD$ সদৃশকোণী | ধাপ ৭, ৮ ও ৯ |
| ১১. $\dfrac{AD}{AC}=\dfrac{PD}{BC}$, অর্থাৎ $AC\cdot PD=BC\cdot AD \;\cdots (2)$ | অনুরূপ বাহুগুলো সমানুপাতিক |

সমীকরণ $(1)$ ও $(2)$ যোগ করে পাই,
$$\begin{aligned}
AC\cdot BP+AC\cdot PD &= AB\cdot CD+BC\cdot AD \\
AC\,(BP+PD) &= AB\cdot CD+BC\cdot AD
\end{aligned}$$
$P$ বিন্দু $BD$ এর উপর থাকায় $BP+PD=BD$।
$$\therefore AC\cdot BD=AB\cdot CD+BC\cdot AD \qquad \textbf{(প্রমাণিত)}$$

::: tip $\angle BAC$ ছোট না হলে?
- $\angle BAC=\angle DAC$ হলে $AP$ রেখা $AC$ এর সাথে মিলে যায়, অর্থাৎ $P$ হয় কর্ণ দুটির ছেদবিন্দু। তখন $\angle CAP=0^\circ$; প্রমাণের বাকি অংশ একই থাকে।
- $\angle BAC>\angle DAC$ হলে $B$ ও $D$ এর ভূমিকা অদলবদল করো, অর্থাৎ $AB$ এর সাথে $\angle DAC$ এর সমান করে $\angle BAP$ আঁকো। প্রমাণ হুবহু একই পথে এগোয়।
:::

::: warn
$AC\cdot BD$ তে দুটি **কর্ণ**, আর ডানপক্ষের প্রতিটি পদে দুটি **বিপরীত** বাহু থাকে। $AB\cdot BC$ বা $CD\cdot AD$ এর মতো পাশাপাশি বাহুর গুণফল লিখলে সূত্র ভুল হয়ে যায়।
:::

<div style="break-inside:avoid">

::: steps টলেমির উপপাদ্য দিয়ে অজানা দৈর্ঘ্য বের করার নিয়ম
1. **বৃত্তস্থ কি না দেখো:** চারটি শীর্ষ একই বৃত্তে আছে তা নিশ্চিত করো (যেমন বিপরীত কোণের সমষ্টি $180^\circ$)।
2. **ক্রম ঠিক করো:** বৃত্ত বরাবর শীর্ষগুলো পরপর লেখো; তবেই কোনটি কর্ণ আর কোনটি বাহু বোঝা যাবে।
3. **সূত্রে বসাও:** কর্ণের গুণফল $=$ দুই জোড়া বিপরীত বাহুর গুণফলের যোগফল।
4. **সমাধান করো:** একটি মাত্র অজানা থাকলে সরল সমীকরণ থেকেই তা পাওয়া যায়।
:::

</div>

::: example নিজস্ব উদাহরণ: অজানা কর্ণ নির্ণয়
$ABCD$ চতুর্ভুজটি বৃত্তে অন্তর্লিখিত। $AB=7$, $BC=15$, $CD=20$, $AD=24$ এবং কর্ণ $BD=25$ সেমি হলে $AC$ কত?

::: sol
::: fig চিত্র: বৃত্তে অন্তর্লিখিত $ABCD$, অজানা কর্ণ $AC$ (কমলা)
<svg viewBox="0 0 340 322" width="221">
<circle cx="170" cy="160" r="137.5"/>
<polygon points="54.1,86.1 32.5,160 131.5,292 307.5,160" class="fillA"/>
<line x1="32.5" y1="160" x2="307.5" y2="160"/>
<line x1="54.1" y1="86.1" x2="131.5" y2="292" class="hl"/>
<text x="42.3" y="83.6" class="lbl" text-anchor="middle">A</text>
<text x="18.5" y="165" class="lbl" text-anchor="middle">B</text>
<text x="127.6" y="310.4" class="lbl" text-anchor="middle">C</text>
<text x="321.5" y="165" class="lbl" text-anchor="middle">D</text>
<text x="52.9" y="129.8" class="num" text-anchor="middle">7</text>
<text x="91.6" y="222.8" class="num" text-anchor="middle">15</text>
<text x="212.3" y="220.4" class="num" text-anchor="middle">20</text>
<text x="177.4" y="138.6" class="num" text-anchor="middle">24</text>
<text x="215" y="176" class="num" text-anchor="middle">25</text>
</svg>
:::

টলেমির উপপাদ্য অনুসারে
$$\begin{aligned}
AC\cdot BD &= AB\cdot CD+BC\cdot AD \\
AC\times25 &= 7\times20+15\times24 \\
25\,AC &= 140+360=500 \\
\therefore AC &= 20
\end{aligned}$$

**উত্তর:** $AC=20$ সেমি
:::
:::

::: example নিজস্ব উদাহরণ: টলেমি থেকে পিথাগোরাস
টলেমির উপপাদ্য ব্যবহার করে দেখাও যে, সমকোণী $\triangle ABC$-এ $\angle B=90^\circ$ হলে $AC^2=AB^2+BC^2$।

::: sol
::: fig চিত্র: আয়ত $ABCD$ বৃত্তে অন্তর্লিখিত
<svg viewBox="0 0 300 270" width="250">
<circle cx="150" cy="135" r="133.1"/>
<polygon points="38,63 38,207 262,207 262,63" class="fillA"/>
<line x1="38" y1="63" x2="262" y2="207" class="hl"/>
<line x1="38" y1="207" x2="262" y2="63" class="hl"/>
<path d="M38 198 L47 198 L47 207" class="thin"/>
<text x="28.7" y="62.1" class="lbl" text-anchor="middle">A</text>
<text x="28.7" y="217.9" class="lbl" text-anchor="middle">B</text>
<text x="271.3" y="217.9" class="lbl" text-anchor="middle">C</text>
<text x="271.3" y="62.1" class="lbl" text-anchor="middle">D</text>
</svg>
:::

$ABCD$ আয়তটি সম্পূর্ণ করি। আয়তের বিপরীত কোণ দুটির সমষ্টি $90^\circ+90^\circ=180^\circ$, তাই এটি বৃত্তে অন্তর্লিখিত। আয়তে $CD=AB$, $AD=BC$ এবং $BD=AC$।

টলেমির উপপাদ্যে মানগুলো বসিয়ে পাই,
$$\begin{aligned}
AC\cdot BD &= AB\cdot CD+BC\cdot AD \\
AC\cdot AC &= AB\cdot AB+BC\cdot BC \\
\therefore AC^2 &= AB^2+BC^2
\end{aligned}$$
**(দেখানো হলো)**
:::
:::

::: example নিজস্ব উদাহরণ: সমবাহু ত্রিভুজ ও পরিবৃত্তের বিন্দু
$ABC$ একটি সমবাহু ত্রিভুজ। এর পরিবৃত্তের $BC$ চাপের (যে চাপে $A$ নেই) ভিতরে $P$ যেকোনো বিন্দু। প্রমাণ করো যে, $PA=PB+PC$।

::: sol
::: fig চিত্র: সমবাহু $\triangle ABC$ এবং $BC$ চাপের উপর $P$ বিন্দু
<svg viewBox="0 0 320 316" width="290" class="anim">
<circle cx="160" cy="150" r="125"/>
<polygon points="160,25 51.7,212.5 268.3,212.5" class="fillA s1"/>
<line x1="117.2" y1="267.5" x2="51.7" y2="212.5" pathLength="1" class="sB draw s2"/>
<line x1="117.2" y1="267.5" x2="268.3" y2="212.5" pathLength="1" class="sC draw s2"/>
<line x1="117.2" y1="267.5" x2="160" y2="25" pathLength="1" class="aux draw s3"/>
<line x1="101.5" y1="116.2" x2="110.2" y2="121.2" class="hl s1"/>
<line x1="209.8" y1="121.3" x2="218.5" y2="116.3" class="hl s1"/>
<line x1="160" y1="217.5" x2="160" y2="207.5" class="hl s1"/>
<text x="160" y="16" class="lbl s1" text-anchor="middle">A</text>
<text x="39.6" y="224.5" class="lbl s1" text-anchor="middle">B</text>
<text x="280.4" y="224.5" class="lbl s1" text-anchor="middle">C</text>
<text x="112.5" y="285.6" class="lbl s2" text-anchor="middle">P</text>
</svg>
:::

**বিশেষ নির্বচন:** $AB=BC=CA$ এবং $P$ বিন্দু $BC$ চাপের উপর। প্রমাণ করতে হবে, $PA=PB+PC$।

**প্রমাণ:** বৃত্ত বরাবর শীর্ষগুলোর ক্রম $A,B,P,C$। তাই $ABPC$ বৃত্তে অন্তর্লিখিত চতুর্ভুজ; এর কর্ণ $AP$ ও $BC$ এবং বিপরীত বাহু $AB$ ও $PC$, $BP$ ও $AC$। টলেমির উপপাদ্য অনুসারে
$$AP\cdot BC=AB\cdot PC+BP\cdot AC$$
ধরি, $AB=BC=CA=a$। তাহলে
$$\begin{aligned}
AP\cdot a &= a\cdot PC+BP\cdot a \\
\therefore PA &= PC+PB \qquad [a\neq0 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$
**(প্রমাণিত)**
:::
:::

::: compare ব্রহ্মগুপ্ত ও টলেমির উপপাদ্য পাশাপাশি
| বিষয় | ব্রহ্মগুপ্ত (উপপাদ্য ১১) | টলেমি (উপপাদ্য ১২) |
|:---|:---|:---|
| চতুর্ভুজ | বৃত্তে অন্তর্লিখিত | বৃত্তে অন্তর্লিখিত |
| বাড়তি শর্ত | কর্ণ দুটি পরস্পর লম্ব | নেই |
| কী বলে | লম্ব বিপরীত বাহুকে সমদ্বিখণ্ডিত করে | $AC\cdot BD=AB\cdot CD+BC\cdot AD$ |
| প্রমাণের হাতিয়ার | সমান কোণ ও সমদ্বিবাহু ত্রিভুজ | দুই জোড়া সদৃশকোণী ত্রিভুজ |
| কখন ভাববে | মধ্যবিন্দু বা লম্ব নিয়ে প্রশ্ন | দৈর্ঘ্যের গুণফল নিয়ে প্রশ্ন |
:::
