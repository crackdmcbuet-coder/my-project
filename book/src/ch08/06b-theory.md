### অনুসিদ্ধান্ত ৬: বহিঃস্থ কোণ

::: concept কোণটি যেন উল্টো পাশে চলে গেল
$AB$ বাহুকে $B$-এর বাইরে টেনে নিলে $B$ বিন্দুতে দুটি কোণ মিলে সরল কোণ হয়: ভেতরের $\angle ABC$ আর বাইরের $\angle CBE$। ভেতরের $\angle ABC$-এর সাথে বাইরের কোণটি যোগ করলে $180^\circ$ হয়, আবার বিপরীত কোণ $\angle D$ যোগ করলেও $180^\circ$ হয়। তাই বাইরের কোণ ও $\angle D$ সমান।
:::

::: formula অনুসিদ্ধান্ত ৬
বৃত্তে অন্তর্লিখিত চতুর্ভুজের একটি বাহু বর্ধিত করলে যে বহিঃস্থ কোণ উৎপন্ন হয়, তা **বিপরীত অন্তঃস্থ কোণের সমান**।
$$\angle CBE=\angle ADC$$
:::

::: fig চিত্র: $AB$ বাহু $E$ পর্যন্ত বর্ধিত; কমলা কোণ দুটি সমান
<svg viewBox="0 0 340 285" width="300" class="anim">
<circle cx="150.0" cy="140.0" r="100" pathLength="1" class="draw s1"/>
<polygon points="65.2,193.0 214.3,216.6 244.0,105.8 112.5,47.3" pathLength="1" class="draw s2"/>
<text x="52.2" y="204.0" class="lbl s2" text-anchor="middle">A</text>
<text x="214.3" y="237.6" class="lbl s2" text-anchor="middle">B</text>
<text x="257.1" y="106.0" class="lbl s2" text-anchor="middle">C</text>
<text x="107.3" y="39.3" class="lbl s2" text-anchor="middle">D</text>
<line x1="214.3" y1="216.6" x2="308.1" y2="231.5" pathLength="1" class="draw s3 hl"/>
<text x="320.1" y="236.5" class="lbl s3" text-anchor="middle">E</text>
<path d="M112.5 47.3 L104.5 72.0 A26 26 0 0 0 136.3 57.9 Z" class="fillB sB s4"/>
<path d="M214.3 216.6 L194.5 213.5 A20 20 0 0 1 219.5 197.3 Z" class="fillA sA s5"/>
<path d="M214.3 216.6 L240.0 220.7 A26 26 0 0 0 221.0 191.5 Z" class="fillB sB s6"/>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ একটি বৃত্তস্থ চতুর্ভুজ। $AB$ বাহুকে $E$ পর্যন্ত বর্ধিত করায় বহিঃস্থ $\angle CBE$ উৎপন্ন হয়েছে। প্রমাণ করতে হবে, $\angle CBE=\angle ADC$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle ABC+\angle ADC=$ দুই সমকোণ | উপপাদ্য ২৩ |
| ২. $\angle ABC+\angle CBE=$ দুই সমকোণ | $ABE$ সরলরেখা, তাই রৈখিক যুগল কোণ |
| ৩. $\angle ABC+\angle CBE=\angle ABC+\angle ADC$ | ধাপ ১ ও ২ থেকে |
| ৪. $\therefore \angle CBE=\angle ADC$ | উভয় পক্ষ থেকে $\angle ABC$ বাদ দিয়ে **(প্রমাণিত)** |

::: example উদাহরণ ঙ: বহিঃস্থ কোণের ব্যবহার
$ABCD$ বৃত্তস্থ চতুর্ভুজের $AB$ বাহু $E$ পর্যন্ত বর্ধিত। $\angle CBE=82^\circ$ এবং $\angle BCD=105^\circ$ হলে চতুর্ভুজের বাকি তিনটি কোণ নির্ণয় করো।

::: sol
::: fig চিত্র: $\angle CBE=82^\circ$, $\angle BCD=105^\circ$
<svg viewBox="0 0 370 275" width="300">
<circle cx="145.0" cy="140.0" r="100"/>
<polygon points="66.2,201.6 223.8,201.6 237.7,102.5 107.5,47.3"/>
<line x1="223.8" y1="201.6" x2="313.8" y2="201.6"/>
<text x="55.2" y="215.6" class="lbl " text-anchor="middle">A</text>
<text x="223.8" y="222.6" class="lbl " text-anchor="middle">B</text>
<text x="250.7" y="102.3" class="lbl " text-anchor="middle">C</text>
<text x="102.3" y="39.3" class="lbl " text-anchor="middle">D</text>
<text x="325.8" y="206.6" class="lbl " text-anchor="middle">E</text>
<path d="M243.8 201.6 A20 20 0 0 0 226.6 181.8" class="arc "/>
<text x="255.5" y="178.0" class="num small " text-anchor="middle">82°</text>
<path d="M235.2 120.4 A18 18 0 0 1 221.1 95.5" class="arc "/>
<text x="208.1" y="123.3" class="num small " text-anchor="middle">105°</text>
</svg>
:::

$$\begin{aligned}
\angle ADC &= \angle CBE=82^\circ && [\text{অনুসিদ্ধান্ত ৬}]\\
\angle ABC &= 180^\circ-82^\circ=98^\circ && [\text{রৈখিক যুগল}]\\
\angle BAD &= 180^\circ-105^\circ=75^\circ && [\text{উপপাদ্য ২৩}]
\end{aligned}$$
**উত্তর:** $\angle ADC=82^\circ$, $\angle ABC=98^\circ$, $\angle BAD=75^\circ$
:::
:::

### অনুসিদ্ধান্ত ৭: বৃত্তস্থ সামান্তরিক

::: concept হেলানো সামান্তরিক বৃত্তে বসে না
সামান্তরিকের বিপরীত কোণ দুটি **সমান**। আবার বৃত্তস্থ হলে তাদের **সমষ্টি** $180^\circ$। দুটি সমান সংখ্যার যোগফল $180$ হলে প্রতিটি অবশ্যই $90$। তাই বৃত্তে বসতে হলে সামান্তরিককে সোজা হয়ে আয়তক্ষেত্র হতেই হবে।
:::

::: formula অনুসিদ্ধান্ত ৭
বৃত্তে অন্তর্লিখিত সামান্তরিক একটি আয়তক্ষেত্র।
:::

::: fig চিত্র: বৃত্তস্থ সামান্তরিক $ABCD$-এর প্রতিটি কোণ সমকোণ, তাই কর্ণ দুটি ব্যাস
<svg viewBox="0 0 320 270" width="300" class="anim">
<circle cx="160.0" cy="135.0" r="100" pathLength="1" class="draw s1"/>
<polygon points="80.1,195.2 239.9,195.2 239.9,74.8 80.1,74.8" pathLength="1" class="draw s2"/>
<text x="69.0" y="208.6" class="lbl s2" text-anchor="middle">A</text>
<text x="251.0" y="208.6" class="lbl s2" text-anchor="middle">B</text>
<text x="251.0" y="71.4" class="lbl s2" text-anchor="middle">C</text>
<text x="69.0" y="71.4" class="lbl s2" text-anchor="middle">D</text>
<path d="M93.1 195.2 L93.1 182.2 L80.1 182.2" class="thin s3"/>
<path d="M239.9 87.8 L226.9 87.8 L226.9 74.8" class="thin s3"/>
<path d="M226.9 195.2 L226.9 182.2 L239.9 182.2" class="thin s4"/>
<path d="M80.1 87.8 L93.1 87.8 L93.1 74.8" class="thin s4"/>
<circle cx="160.0" cy="135.0" r="2.5" class="dot s5"/>
<line x1="80.1" y1="195.2" x2="239.9" y2="74.8" class="s5 dash aux"/>
<line x1="239.9" y1="195.2" x2="80.1" y2="74.8" class="s5 dash aux"/>
<text x="160.0" y="126.0" class="lbl s5" text-anchor="middle">O</text>
</svg>
:::

**বিশেষ নির্বচন:** $ABCD$ সামান্তরিকটি একটি বৃত্তে অন্তর্লিখিত। প্রমাণ করতে হবে, $ABCD$ একটি আয়তক্ষেত্র।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle BAD=\angle BCD$ | সামান্তরিকের বিপরীত কোণ সমান |
| ২. $\angle BAD+\angle BCD=$ দুই সমকোণ | উপপাদ্য ২৩ |
| ৩. $2\angle BAD=$ দুই সমকোণ, $\therefore \angle BAD=$ এক সমকোণ | ধাপ ১ ও ২ থেকে |
| ৪. $\therefore ABCD$ একটি আয়তক্ষেত্র | যে সামান্তরিকের একটি কোণ সমকোণ, তা আয়তক্ষেত্র **(প্রমাণিত)** |

::: example উদাহরণ চ: বৃত্তস্থ সামান্তরিক থেকে ব্যাসার্ধ
একটি বৃত্তে অন্তর্লিখিত সামান্তরিক $ABCD$-এর $AB=8$ সেমি ও $BC=6$ সেমি। বৃত্তটির ব্যাসার্ধ নির্ণয় করো।

::: sol
অনুসিদ্ধান্ত ৭ অনুযায়ী $ABCD$ আয়তক্ষেত্র, তাই $\angle ABC=90^\circ$। বৃত্তস্থ কোণ $\angle ABC$ সমকোণ, তাই একই চাপের উপর কেন্দ্রস্থ কোণ $2\times90^\circ=180^\circ$ (উপপাদ্য ২০), অর্থাৎ $AC$ কেন্দ্র দিয়ে যায় এবং এটি বৃত্তটির ব্যাস। সমকোণী $\triangle ABC$-এ পিথাগোরাসের উপপাদ্য থেকে
$$\begin{aligned}
AC^2 &= AB^2+BC^2=8^2+6^2=100\\
AC &= 10
\end{aligned}$$
ব্যাসার্ধ $=\dfrac{10}{2}=5$ সেমি।

**উত্তর:** $5$ সেমি
:::
:::

::: cards পরিচিত চতুর্ভুজগুলোর কোনটি বৃত্তস্থ?
- **আয়তক্ষেত্র ও বর্গক্ষেত্র**
  সব সময় বৃত্তস্থ, কারণ $90^\circ+90^\circ=180^\circ$।
- **সমদ্বিবাহু ট্রাপিজিয়াম**
  সব সময় বৃত্তস্থ (উদাহরণ জ দেখো)।
- **সামান্তরিক**
  শুধু আয়তক্ষেত্র হলে বৃত্তস্থ।
- **রম্বস**
  শুধু বর্গক্ষেত্র হলে বৃত্তস্থ।
:::
