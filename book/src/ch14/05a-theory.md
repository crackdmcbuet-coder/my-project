## ১৪.৪ সদৃশ ত্রিভুজের শর্ত ও ক্ষেত্রফলের অনুপাত (উপপাদ্য ৩৪, ৩৫)

দুইটি ত্রিভুজ সদৃশ কি না জানতে তিনটি কোণ বা তিনটি বাহু — সব মাপতেই হবে, এমন নয়। একটি কোণ আর তাকে ঘিরে থাকা দুইটি বাহুই যথেষ্ট (উপপাদ্য ৩৪)। আর সদৃশ প্রমাণ হয়ে গেলে ক্ষেত্রফলের অনুপাতও এক লাইনে পাওয়া যায় (উপপাদ্য ৩৫)।

### এক কোণ ও তার সংলগ্ন দুই বাহু

::: concept কোণ ঠিক রেখে দুই বাহু সমান হারে বাড়ানো
একটি কম্পাস নির্দিষ্ট কোণে খুলে রাখো। দুই পায়ের উপর শীর্ষ থেকে $2$ সেমি ও $3$ সেমি দূরে দাগ দিয়ে দাগ দুইটি যোগ করলে একটি ত্রিভুজ হয়। এবার কোণ না বদলে $4$ সেমি ও $6$ সেমি দূরে দাগ দাও। দুই বাহুই $2$ গুণ হলো, আর তৃতীয় বাহুটি নিজে থেকেই আগেরটির সমান্তরাল হয়ে $2$ গুণ হয়ে গেল। তাই ছোট ও বড় ত্রিভুজের আকৃতি একই, শুধু মাপ আলাদা।

কোণটি বাহু দুইটির **মাঝখানে** (অন্তর্ভুক্ত) আছে বলেই তৃতীয় বাহুর আর বদলানোর সুযোগ থাকে না।
:::

::: formula উপপাদ্য ৩৪ (বাহু-কোণ-বাহু সদৃশতা)
দুইটি ত্রিভুজের একটির এক কোণ অপরটির এক কোণের সমান এবং ঐ সমান কোণ দুইটির সংলগ্ন বাহুগুলো সমানুপাতিক হলে ত্রিভুজ দুইটি সদৃশ।

$$\angle A=\angle D \ \text{ এবং } \ \frac{AB}{DE}=\frac{AC}{DF} \ \Rightarrow\ \triangle ABC \sim \triangle DEF$$

($\sim$ চিহ্নের অর্থ "সদৃশ"। অক্ষরের ক্রমই বলে দেয় কোন শীর্ষ কোনটির অনুরূপ।)
:::

::: fig চিত্র: উপপাদ্য ৩৪ — $AP=DE$, $AQ=DF$ কেটে $P,Q$ যোগ করা হয়েছে
<svg viewBox="0 0 480 220" width="359" class="anim">
<polygon points="105,30 59.5,134 202.5,134" class="fillA s4"/>
<polygon points="345,60 299.5,164 442.5,164" class="fillA s4"/>
<polygon points="105,30 35,190 255,190"/>
<polygon points="345,60 299.5,164 442.5,164"/>
<path d="M 97.8 46.5 A 18 18 0 0 0 117.3 43.1" class="arc s1"/>
<path d="M 337.8 76.5 A 18 18 0 0 0 357.3 73.1" class="arc s1"/>
<line x1="73.1" y1="90.4" x2="82.3" y2="94.4" class="s2"/>
<line x1="313.1" y1="120.4" x2="322.3" y2="124.4" class="s2"/>
<line x1="158.5" y1="94.4" x2="165.8" y2="87.5" class="s2"/>
<line x1="161.2" y1="97.3" x2="168.5" y2="90.4" class="s2"/>
<line x1="398.5" y1="124.4" x2="405.8" y2="117.5" class="s2"/>
<line x1="401.2" y1="127.3" x2="408.5" y2="120.4" class="s2"/>
<circle cx="59.5" cy="134" r="2.5" class="dot s2"/>
<circle cx="202.5" cy="134" r="2.5" class="dot s2"/>
<line x1="59.5" y1="134" x2="202.5" y2="134" pathLength="1" class="draw s3 aux"/>
<path d="M 127 129 L 134 134 L 127 139" class="aux s5"/>
<path d="M 141 185 L 148 190 L 141 195" class="aux s5"/>
<path d="M 65.5 120.3 A 15 15 0 0 1 74.5 134" class="arc s6"/>
<path d="M 41 176.3 A 15 15 0 0 1 50 190" class="arc s6"/>
<path d="M 305.5 150.3 A 15 15 0 0 1 314.5 164" class="arc s6"/>
<path d="M 190.9 121.6 A 17 17 0 0 0 185.5 134" class="arc s6"/>
<path d="M 192.9 123.8 A 14 14 0 0 0 188.5 134" class="arc s6"/>
<path d="M 243.4 177.6 A 17 17 0 0 0 238 190" class="arc s6"/>
<path d="M 245.4 179.8 A 14 14 0 0 0 241 190" class="arc s6"/>
<path d="M 430.9 151.6 A 17 17 0 0 0 425.5 164" class="arc s6"/>
<path d="M 432.9 153.8 A 14 14 0 0 0 428.5 164" class="arc s6"/>
<text x="105" y="20" class="lbl" text-anchor="middle">A</text>
<text x="23" y="202" class="lbl" text-anchor="middle">B</text>
<text x="267" y="202" class="lbl" text-anchor="middle">C</text>
<text x="46.5" y="138" class="lbl s2" text-anchor="middle">P</text>
<text x="215.5" y="135" class="lbl s2" text-anchor="middle">Q</text>
<text x="345" y="50" class="lbl" text-anchor="middle">D</text>
<text x="288.5" y="177" class="lbl" text-anchor="middle">E</text>
<text x="453.5" y="177" class="lbl" text-anchor="middle">F</text>
</svg>
:::

**বিশেষ নির্বচন:** মনে করি, $\triangle ABC$ ও $\triangle DEF$-এ $\angle A=\angle D$ এবং $\dfrac{AB}{DE}=\dfrac{AC}{DF}$। প্রমাণ করতে হবে যে, $\triangle ABC$ ও $\triangle DEF$ সদৃশ।

**অঙ্কন:** ত্রিভুজ দুইটির অনুরূপ বাহুগুলো অসমান ধরি এবং $\triangle ABC$-কে বড় ধরি। $AB$ বাহুতে $P$ এবং $AC$ বাহুতে $Q$ বিন্দু নিই যেন $AP=DE$ ও $AQ=DF$ হয়। $P,Q$ যোগ করি।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle APQ$ ও $\triangle DEF$-এ $AP=DE$, $AQ=DF$<br>এবং অন্তর্ভুক্ত $\angle A=\angle D$ | অঙ্কন ও কল্পনা |
| ২. $\therefore\ \triangle APQ\cong\triangle DEF$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৩. $\therefore\ \angle APQ=\angle E$ এবং $\angle AQP=\angle F$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |
| ৪. $\dfrac{AB}{DE}=\dfrac{AC}{DF}$, সুতরাং $\dfrac{AB}{AP}=\dfrac{AC}{AQ}$ | কল্পনা; $DE=AP$, $DF=AQ$ বসিয়ে |
| ৫. $\therefore\ \dfrac{AB-AP}{AP}=\dfrac{AC-AQ}{AQ}$, অর্থাৎ $\dfrac{PB}{AP}=\dfrac{QC}{AQ}$ | বিয়োজন করে |
| ৬. $\therefore\ PQ\parallel BC$ | উপপাদ্য ২৯ |
| ৭. $\therefore\ \angle ABC=\angle APQ$ এবং $\angle ACB=\angle AQP$ | অনুরূপ কোণ ($PQ\parallel BC$) |
| ৮. $\therefore\ \angle A=\angle D$, $\angle B=\angle E$, $\angle C=\angle F$ | কল্পনা এবং ধাপ ৩ ও ৭ |
| ৯. অর্থাৎ $\triangle ABC$ ও $\triangle DEF$ সদৃশকোণী, তাই সদৃশ | উপপাদ্য ৩২ **(প্রমাণিত)** |

::: tip অনুরূপ বাহু সমান হলে বা $\triangle ABC$ ছোট হলে
- $AB=DE$ হলে অনুপাত $1$, ফলে $AC=DF$। তখন ত্রিভুজ দুইটি সরাসরি সর্বসম, আর সর্বসম ত্রিভুজ সদৃশই।
- $\triangle ABC$ ছোট হলে একই কাজ $\triangle DEF$-এর $DE$ ও $DF$ বাহুতে করতে হবে; যুক্তি হুবহু একই।
:::

::: steps উপপাদ্য ৩৪ দিয়ে সদৃশতা যাচাই
1. **সমান কোণ খোঁজো:** দেওয়া কোণ, সাধারণ কোণ বা বিপ্রতীপ কোণ।
2. **সংলগ্ন বাহু নাও:** ঐ কোণ যে দুই বাহুর মাঝে, শুধু সেই বাহুগুলো।
3. **অনুপাত মেলাও:** ছোটর সাথে ছোট, বড়র সাথে বড় বাহুর অনুপাত নাও।
4. **সিদ্ধান্ত লেখো:** অনুপাত সমান হলে সদৃশ; শীর্ষের ক্রম মিলিয়ে নাম লেখো।
:::

::: example সদৃশতা যাচাই ও তৃতীয় বাহু নির্ণয়
$\triangle ABC$-এ $AB=5$ সেমি, $AC=8$ সেমি, $BC=7$ সেমি, $\angle A=60^\circ$ এবং $\triangle DEF$-এ $DE=7.5$ সেমি, $DF=12$ সেমি, $\angle D=60^\circ$। দেখাও যে ত্রিভুজ দুইটি সদৃশ এবং $EF$ নির্ণয় করো।

::: sol
সমান কোণ: $\angle A=\angle D=60^\circ$। এদের সংলগ্ন বাহুগুলোর অনুপাত

$$\frac{AB}{DE}=\frac{5}{7.5}=\frac23, \qquad \frac{AC}{DF}=\frac{8}{12}=\frac23$$

$\therefore\ \dfrac{AB}{DE}=\dfrac{AC}{DF}$ এবং অন্তর্ভুক্ত কোণ সমান। সুতরাং উপপাদ্য ৩৪ অনুসারে $\triangle ABC$ ও $\triangle DEF$ সদৃশ।

সদৃশ বলে তৃতীয় জোড়া বাহুর অনুপাতও $\dfrac23$:

$$\begin{aligned}
\frac{BC}{EF} &= \frac23 \\
\frac{7}{EF} &= \frac23 \\
2\,EF &= 21 \\
EF &= 10.5
\end{aligned}$$

**উত্তর:** $EF=10.5$ সেমি
:::
:::

::: example সাধারণ কোণওয়ালা দুই ত্রিভুজ
$\triangle ABC$-এ $AB=9$, $AC=12$, $BC=10.5$ সেমি। $AB$-এর উপর $D$ এবং $AC$-এর উপর $E$ এমন দুইটি বিন্দু যে $AD=8$ সেমি ও $AE=6$ সেমি। প্রমাণ করো যে $\angle ADE=\angle ACB$ এবং $DE$ নির্ণয় করো।

::: sol
::: fig চিত্র: $\angle A$ সাধারণ; এখানে $DE$ কিন্তু $BC$-এর সমান্তরাল নয়
<svg viewBox="0 0 280 230" width="270" class="anim">
<polygon points="85.5,43.1 49.5,182.6 159.8,121.6" class="fillA s2"/>
<polygon points="85.5,43.1 45,200 234,200"/>
<line x1="49.5" y1="182.6" x2="159.8" y2="121.6" pathLength="1" class="draw s1 aux"/>
<path d="M 81 60.6 A 18 18 0 0 0 97.9 56.2" class="arc s2"/>
<path d="M 53.5 167.1 A 16 16 0 0 1 63.5 174.8" class="arc hl s3"/>
<path d="M 220.2 185.5 A 20 20 0 0 0 214 200" class="arc hl s3"/>
<text x="85.5" y="33.1" class="lbl" text-anchor="middle">A</text>
<text x="33" y="212" class="lbl" text-anchor="middle">B</text>
<text x="246" y="212" class="lbl" text-anchor="middle">C</text>
<text x="36.5" y="184.6" class="lbl s1" text-anchor="middle">D</text>
<text x="171.8" y="117.6" class="lbl s1" text-anchor="middle">E</text>
</svg>
:::

$\triangle ADE$ ও $\triangle ACB$-এ $\angle A$ সাধারণ কোণ। এর সংলগ্ন বাহু $\triangle ADE$-তে $6$ ও $8$, আর $\triangle ABC$-তে $9$ ও $12$। ছোটর সাথে ছোট, বড়র সাথে বড় মিলিয়ে

$$\frac{AE}{AB}=\frac{6}{9}=\frac23, \qquad \frac{AD}{AC}=\frac{8}{12}=\frac23$$

$\therefore$ উপপাদ্য ৩৪ অনুসারে $\triangle ADE$ ও $\triangle ACB$ সদৃশ। এখানে $D$-এর অনুরূপ শীর্ষ $C$ এবং $E$-এর অনুরূপ শীর্ষ $B$।

$\therefore\ \angle ADE=\angle ACB$ **(প্রমাণিত)**

আবার $\dfrac{DE}{CB}=\dfrac23$, অতএব $DE=\dfrac23\times10.5=7$

**উত্তর:** $DE=7$ সেমি
:::
:::

::: warn সমান কোণটি দুই বাহুর মাঝে না থাকলে উপপাদ্য ৩৪ খাটে না
নিচের দুই ত্রিভুজে $\angle B=\angle E=60^\circ$ এবং $\dfrac{AB}{DE}=\dfrac88=1$, $\dfrac{AC}{DF}=\dfrac77=1$। কোণ এক জোড়া সমান, বাহু দুই জোড়াও সমানুপাতিক; তবু $\dfrac{BC}{EF}=\dfrac53\neq1$, তাই এরা সদৃশ **নয়**। কারণ $60^\circ$ কোণটি $AB$ ও $AC$ বাহুর মাঝে নেই; $AB$ ও $AC$-এর মাঝের কোণ হলো $\angle A$।

::: fig চিত্র: এক কোণ ও দুই জোড়া বাহু মিলেও সদৃশ নয় — কোণটি অন্তর্ভুক্ত নয়
<svg viewBox="0 0 340 220" width="320">
<polygon points="123,37.6 35,190 145,190" class="fillA"/>
<path d="M 44 174.4 A 18 18 0 0 1 53 190" class="arc"/>
<text x="123" y="28.6" class="lbl" text-anchor="middle">A</text>
<text x="23" y="202" class="lbl" text-anchor="middle">B</text>
<text x="155" y="202" class="lbl" text-anchor="middle">C</text>
<text x="59" y="180" class="num" text-anchor="start">60°</text>
<text x="67" y="110" class="num" text-anchor="middle">8</text>
<text x="146" y="122" class="num" text-anchor="middle">7</text>
<text x="90" y="208" class="num" text-anchor="middle">5</text>
<polygon points="308,37.6 220,190 286,190" class="fillB"/>
<path d="M 229 174.4 A 18 18 0 0 1 238 190" class="arc"/>
<text x="308" y="28.6" class="lbl" text-anchor="middle">D</text>
<text x="208" y="202" class="lbl" text-anchor="middle">E</text>
<text x="296" y="202" class="lbl" text-anchor="middle">F</text>
<text x="244" y="180" class="num" text-anchor="start">60°</text>
<text x="252" y="110" class="num" text-anchor="middle">8</text>
<text x="309" y="122" class="num" text-anchor="middle">7</text>
<text x="253" y="208" class="num" text-anchor="middle">3</text>
</svg>
:::
:::
