### সদৃশ চতুর্ভুজ (পাঠ্যবই ১০.৬)

::: formula সদৃশ চতুর্ভুজ
দুটি চতুর্ভুজ সদৃশ হতে হলে **দুটি শর্তই** লাগে:

- (ক) অনুরূপ কোণগুলো সমান, **এবং**
- (খ) অনুরূপ বাহুগুলো সমানুপাতিক।
:::

::: concept ত্রিভুজ শক্ত, চতুর্ভুজ নড়বড়ে
১০.২ অংশে দেখেছ, তিন কাঠির ত্রিভুজ ঠেলা দিলেও কোণ বদলায় না। এবার চারটি সমান কাঠি জোড়া দিয়ে বর্গ বানাও। পাশ থেকে ঠেলা দিলেই সেটি কাত হয়ে রম্বস হয়ে যায়! বাহু একই রইল, কিন্তু কোণ বদলে গেল।

তাই ত্রিভুজে শুধু বাহুর অনুপাত মিললেই কোণ মিলে যায়, চতুর্ভুজে তা হয় না।
:::

::: fig চিত্র: বাহুর অনুপাত $1$, তবু বর্গ ও রম্বস সদৃশ নয় — কোণ আলাদা
<svg viewBox="0 0 400 150" width="400">
<polygon points="30.0,120.0 120.0,120.0 120.0,30.0 30.0,30.0" class="fillA"/>
<polygon points="210.0,120.0 300.0,120.0 345.0,42.1 255.0,42.1" class="fillB"/>
<line x1="75.0" y1="125.0" x2="75.0" y2="115.0" class=""/>
<line x1="125.0" y1="75.0" x2="115.0" y2="75.0" class=""/>
<line x1="75.0" y1="25.0" x2="75.0" y2="35.0" class=""/>
<line x1="25.0" y1="75.0" x2="35.0" y2="75.0" class=""/>
<line x1="255.0" y1="125.0" x2="255.0" y2="115.0" class=""/>
<line x1="326.8" y1="83.5" x2="318.2" y2="78.5" class=""/>
<line x1="300.0" y1="37.1" x2="300.0" y2="47.1" class=""/>
<line x1="228.2" y1="78.5" x2="236.8" y2="83.5" class=""/>
<text x="75.0" y="137.5" class="num" text-anchor="middle">3</text>
<text x="133.0" y="79.5" class="num" text-anchor="middle">3</text>
<text x="255.0" y="137.5" class="num" text-anchor="middle">3</text>
<text x="333.8" y="92.0" class="num" text-anchor="middle">3</text>
<path d="M41.0 120.0 L41.0 109.0 L30.0 109.0" class="thin"/>
<path d="M 225.0 120.0 A 15.0 15.0 0 0 0 217.5 107.0" class="arc"/>
<text x="236.8" y="108.5" class="num small" text-anchor="middle">60°</text>
<path d="M 306.0 109.6 A 12.0 12.0 0 0 0 288.0 120.0" class="arc"/>
<text x="286.5" y="100.6" class="num small" text-anchor="middle">120°</text>
<text x="49.0" y="103.0" class="num small" text-anchor="start">90°</text>
</svg>
:::

::: warn শুধু বাহু সমানুপাতিক হলেই চতুর্ভুজ সদৃশ হয় না
পাঠ্যবইয়ের ১৫৭ পৃষ্ঠার মোটা হরফের বাক্যে শুধু বাহুর কথা বলা আছে; ওটি একা যথেষ্ট নয়, সঙ্গে **কোণও সমান** হতে হবে। উপরের চিত্রে বর্গ ও রম্বসের প্রতিটি বাহু $3$ সেমি, বাহুর অনুপাত সব জায়গায় $1$। কিন্তু বর্গের কোণ $90^\circ$ আর রম্বসের কোণ $60^\circ$ ও $120^\circ$। এরা সদৃশ নয়।
:::

উল্টো দিকটিও দেখো: **শুধু কোণ সমান হলেও চলে না।** নিচের বর্গ ও আয়তের সব কোণ $90^\circ$, কিন্তু $\dfrac24\neq\dfrac22$।

::: fig চিত্র: সব কোণ $90^\circ$, তবু বর্গ ও আয়ত সদৃশ নয় — বাহু সমানুপাতিক নয়
<svg viewBox="0 0 400 130" width="400">
<polygon points="50.0,100.0 120.0,100.0 120.0,30.0 50.0,30.0" class="fillA"/>
<polygon points="210.0,100.0 350.0,100.0 350.0,30.0 210.0,30.0" class="fillC"/>
<text x="85.0" y="117.5" class="num" text-anchor="middle">2</text>
<text x="133.0" y="69.5" class="num" text-anchor="middle">2</text>
<path d="M50.0 92.0 L58.0 92.0 L58.0 100.0" class="thin"/>
<path d="M112.0 100.0 L112.0 92.0 L120.0 92.0" class="thin"/>
<path d="M120.0 38.0 L112.0 38.0 L112.0 30.0" class="thin"/>
<path d="M58.0 30.0 L58.0 38.0 L50.0 38.0" class="thin"/>
<text x="280.0" y="117.5" class="num" text-anchor="middle">4</text>
<text x="363.0" y="69.5" class="num" text-anchor="middle">2</text>
<path d="M210.0 92.0 L218.0 92.0 L218.0 100.0" class="thin"/>
<path d="M342.0 100.0 L342.0 92.0 L350.0 92.0" class="thin"/>
<path d="M350.0 38.0 L342.0 38.0 L342.0 30.0" class="thin"/>
<path d="M218.0 30.0 L218.0 38.0 L210.0 38.0" class="thin"/>
</svg>
:::

::: example বাড়তি উদাহরণ ১৯: কোন আয়ত কোনটির সদৃশ?
আয়ত $ABCD$ এর মাপ $3\times2$ সেমি, $PQRS$ এর মাপ $4.5\times3$ সেমি এবং $EFGH$ এর মাপ $4.5\times2.25$ সেমি। কোন দুটি সদৃশ?

::: sol
::: fig চিত্র: তিনটি আয়ত
<svg viewBox="0 0 500 120" width="500">
<polygon points="25.0,92.0 100.0,92.0 100.0,42.0 25.0,42.0" class="fillA"/>
<text x="15.0" y="103.7" class="lbl" text-anchor="middle">A</text>
<text x="110.0" y="103.7" class="lbl" text-anchor="middle">B</text>
<text x="110.0" y="40.3" class="lbl" text-anchor="middle">C</text>
<text x="15.0" y="40.3" class="lbl" text-anchor="middle">D</text>
<text x="62.5" y="107.0" class="num" text-anchor="middle">3</text>
<text x="31.0" y="71.0" class="num" text-anchor="start">2</text>
<polygon points="170.0,92.0 282.5,92.0 282.5,17.0 170.0,17.0" class="fillA"/>
<text x="160.0" y="103.7" class="lbl" text-anchor="middle">P</text>
<text x="292.5" y="103.7" class="lbl" text-anchor="middle">Q</text>
<text x="292.5" y="15.3" class="lbl" text-anchor="middle">R</text>
<text x="160.0" y="15.3" class="lbl" text-anchor="middle">S</text>
<text x="226.2" y="107.0" class="num" text-anchor="middle">4.5</text>
<text x="176.0" y="58.5" class="num" text-anchor="start">3</text>
<polygon points="355.0,92.0 467.5,92.0 467.5,35.8 355.0,35.8" class="fillB"/>
<text x="344.3" y="102.4" class="lbl" text-anchor="middle">E</text>
<text x="478.2" y="102.4" class="lbl" text-anchor="middle">F</text>
<text x="478.2" y="35.4" class="lbl" text-anchor="middle">G</text>
<text x="344.3" y="35.4" class="lbl" text-anchor="middle">H</text>
<text x="411.2" y="107.0" class="num" text-anchor="middle">4.5</text>
<text x="361.0" y="67.9" class="num" text-anchor="start">2.25</text>
</svg>
:::

**কোণ:** আয়তের সব কোণ $90^\circ$, তাই অনুরূপ কোণগুলো সমান। শুধু বাহু মেলালেই হবে।

$ABCD$ ও $PQRS$:
$$\text{দৈর্ঘ্যের অনুপাত}=\frac{3}{4.5}=\frac{30}{45}=\frac23$$
$$\text{প্রস্থের অনুপাত}=\frac23$$
দুটি অনুপাত সমান, তাই এরা সদৃশ।

$ABCD$ ও $EFGH$:
$$\frac{3}{4.5}=\frac23,\qquad \frac{2}{2.25}=\frac{200}{225}=\frac89$$
সমান নয়, তাই সদৃশ নয়।

$PQRS$ ও $EFGH$:
$$\frac{4.5}{4.5}=1,\qquad \frac{3}{2.25}=\frac{300}{225}=\frac43$$
সমান নয়, তাই সদৃশ নয়।

**উত্তর:** শুধু $ABCD$ ও $PQRS$ সদৃশ
:::
:::

::: tip আয়তের দ্রুত পরীক্ষা
প্রতিটি আয়তের $\dfrac{\text{দৈর্ঘ্য}}{\text{প্রস্থ}}$ বের করো। মান সমান হলে আয়ত দুটি সদৃশ। উপরের তিনটিতে মান $1.5$, $1.5$ ও $2$। যেকোনো দুটি **বর্গ** সব সময় সদৃশ, কারণ এই মান সব সময় $1$।
:::

::: task কাজ ১ (পাঠ্যবই পৃষ্ঠা ১৫৭, প্রথম বক্স)

(ক) $KLMN$ চতুর্ভুজ আঁকো, যার $\angle K=45^\circ$, $KL=3$, $LM=2$, $MN=3$, $NK=2.5$ সেমি।

(খ) $WXYZ$ চতুর্ভুজ আঁকো, যার $\angle W=45^\circ$, $WX=6$, $XY=4$, $YZ=6$, $ZW=5$ সেমি। চতুর্ভুজটি কি অনন্য?

(গ) চতুর্ভুজ দুটির অনুরূপ বাহুর অনুপাত সমান কি?

(ঘ) অনুরূপ কোণগুলো মাপো। সেগুলো কি সমান?

(ঙ) $KLMN$ ও $WXYZ$ সদৃশ কি?

(পাঠ্যবইয়ে শেষ অংশটিতেও ভুল করে “(ঘ)” ছাপা হয়েছে; আমরা (ঙ) লিখেছি।)

::: sol
**(ক)** অঙ্কনের ধাপ:

1. $\angle K=45^\circ$ আঁকি। কোণটির এক বাহু থেকে $KL=3$ সেমি ও অন্য বাহু থেকে $KN=2.5$ সেমি কাটি।
2. $L$ কে কেন্দ্র করে $2$ সেমি ব্যাসার্ধের একটি চাপ আঁকি।
3. $N$ কে কেন্দ্র করে $3$ সেমি ব্যাসার্ধের আরেকটি চাপ আঁকি। চাপ দুটি $M$ বিন্দুতে ছেদ করে।
4. $L,M$ ও $N,M$ যোগ করি। $KLMN$-ই উদ্দিষ্ট চতুর্ভুজ।

::: fig চিত্র: $KLMN$ ও তার দ্বিগুণ মাপের $WXYZ$
<svg viewBox="0 0 510 210" width="510" class="anim">
<polygon points="28.0,175.0 115.0,175.0 163.9,143.8 79.3,123.7" class="fillA s5"/>
<line x1="28.0" y1="175.0" x2="115.0" y2="175.0" pathLength="1" class="draw s1"/>
<line x1="28.0" y1="175.0" x2="79.3" y2="123.7" pathLength="1" class="draw s2"/>
<path d="M 170.0 156.6 A 58.0 58.0 0 0 0 154.9 132.9" pathLength="1" class="arc draw s3"/>
<path d="M 159.7 156.8 A 87.0 87.0 0 0 0 166.0 130.3" pathLength="1" class="arc draw s4"/>
<line x1="115.0" y1="175.0" x2="163.9" y2="143.8" pathLength="1" class="draw s5"/>
<line x1="79.3" y1="123.7" x2="163.9" y2="143.8" pathLength="1" class="draw s5"/>
<path d="M 42.0 175.0 A 14.0 14.0 0 0 0 37.9 165.1" class="arc s2"/>
<text x="54.8" y="167.9" class="num small s2" text-anchor="middle">45°</text>
<text x="17.0" y="183.0" class="lbl s1" text-anchor="middle">K</text>
<text x="119.0" y="191.0" class="lbl s1" text-anchor="middle">L</text>
<text x="180.9" y="147.8" class="lbl s4" text-anchor="middle">M</text>
<text x="73.3" y="114.7" class="lbl s2" text-anchor="middle">N</text>
<text x="71.5" y="192.5" class="num s1" text-anchor="middle">3</text>
<text x="146.4" y="174.9" class="num s5" text-anchor="middle">2</text>
<text x="124.6" y="125.6" class="num s5" text-anchor="middle">3</text>
<text x="41.0" y="141.3" class="num s2" text-anchor="middle">2.5</text>
<polygon points="202.0,175.0 376.0,175.0 473.8,112.7 304.5,72.5" class="fillB s10"/>
<line x1="202.0" y1="175.0" x2="376.0" y2="175.0" pathLength="1" class="draw s6"/>
<line x1="202.0" y1="175.0" x2="304.5" y2="72.5" pathLength="1" class="draw s7"/>
<path d="M 486.0 138.2 A 116.0 116.0 0 0 0 455.8 90.8" pathLength="1" class="arc draw s8"/>
<path d="M 465.5 138.6 A 174.0 174.0 0 0 0 478.0 85.7" pathLength="1" class="arc draw s9"/>
<line x1="376.0" y1="175.0" x2="473.8" y2="112.7" pathLength="1" class="draw s10"/>
<line x1="304.5" y1="72.5" x2="473.8" y2="112.7" pathLength="1" class="draw s10"/>
<path d="M 216.0 175.0 A 14.0 14.0 0 0 0 211.9 165.1" class="arc s7"/>
<text x="228.8" y="167.9" class="num small s7" text-anchor="middle">45°</text>
<text x="191.0" y="183.0" class="lbl s6" text-anchor="middle">W</text>
<text x="380.0" y="191.0" class="lbl s6" text-anchor="middle">X</text>
<text x="490.8" y="116.7" class="lbl s9" text-anchor="middle">Y</text>
<text x="298.5" y="63.5" class="lbl s7" text-anchor="middle">Z</text>
<text x="289.0" y="192.5" class="num s6" text-anchor="middle">6</text>
<text x="431.9" y="159.3" class="num s10" text-anchor="middle">4</text>
<text x="392.2" y="84.4" class="num s10" text-anchor="middle">6</text>
<text x="244.1" y="119.0" class="num s7" text-anchor="middle">5</text>
</svg>
:::

**(খ)** একই ধাপে $\angle W=45^\circ$, $WX=6$, $WZ=5$ সেমি নিয়ে, $X$ থেকে $4$ সেমি ও $Z$ থেকে $6$ সেমি ব্যাসার্ধের চাপ দিয়ে $Y$ পাই।

হ্যাঁ, চতুর্ভুজটি **অনন্য**; এই মাপে সবাই একই চতুর্ভুজ পাবে। কারণ $\angle W$, $WX$, $WZ$ জানা বলে $X$ ও $Z$ বিন্দু নির্দিষ্ট। চাপ দুটি অবশ্য আরেকটি বিন্দুতেও কাটে, কিন্তু সেটি নিলে দুটি বাহু একে অন্যকে কেটে ফেলে, চতুর্ভুজ হয় না। লক্ষ করো, $\angle W$ না দিয়ে শুধু চারটি বাহু দিলে চতুর্ভুজ অনন্য হতো না।

**(গ)**
$$\frac{KL}{WX}=\frac36=\frac12,\qquad \frac{LM}{XY}=\frac24=\frac12$$
$$\frac{MN}{YZ}=\frac36=\frac12,\qquad \frac{NK}{ZW}=\frac{2.5}5=\frac12$$
হ্যাঁ, চারটি অনুপাতই সমান।

**(ঘ)** চাঁদা দিয়ে মাপলে প্রায় এই মান পাওয়া যায়:

| $KLMN$ | $WXYZ$ | মাপ (প্রায়) |
|---|---|---|
| $\angle K$ | $\angle W$ | $45^\circ$ (দেওয়া) |
| $\angle L$ | $\angle X$ | $147^\circ$ |
| $\angle M$ | $\angle Y$ | $46^\circ$ |
| $\angle N$ | $\angle Z$ | $122^\circ$ |

হ্যাঁ, অনুরূপ কোণগুলো সমান। যাচাই: $45^\circ+147^\circ+46^\circ+122^\circ=360^\circ$।

**(ঙ)** অনুরূপ কোণ সমান **এবং** অনুরূপ বাহু সমানুপাতিক। তাই $KLMN$ ও $WXYZ$ **সদৃশ**।

**উত্তর:** (খ) অনন্য; (গ) সমান, $\dfrac12$; (ঘ) সমান; (ঙ) সদৃশ
:::
:::

::: task কাজ ১ (পাঠ্যবই পৃষ্ঠা ১৫৭, দ্বিতীয় বক্স)
ছয়টি চতুর্ভুজ $ABCD$, $EFGH$, $IJKL$, $MNOP$, $QRST$ ও $UVWX$ থেকে সদৃশ জোড়া চিহ্নিত করো এবং যুক্তি দাও।

::: sol
পাঠ্যবইয়ে কোনো মাপ লেখা নেই, তাই **মেপে** দেখতে হবে। নিচের মাপগুলো বইয়ের চিত্র থেকে নেওয়া প্রায়-মান (সেমি)।

::: fig চিত্র: ছয়টি চতুর্ভুজ ও মেপে পাওয়া বাহু
<svg viewBox="0 0 492 330" width="492">
<polygon points="50.0,110.0 100.6,110.0 76.4,68.2 25.8,68.2" class="fillA"/>
<text x="43.6" y="125.1" class="lbl" text-anchor="middle">A</text>
<text x="111.1" y="120.9" class="lbl" text-anchor="middle">B</text>
<text x="82.8" y="63.1" class="lbl" text-anchor="middle">C</text>
<text x="15.3" y="67.3" class="lbl" text-anchor="middle">D</text>
<text x="75.3" y="126.0" class="num" text-anchor="middle">1.05</text>
<text x="95.5" y="93.1" class="num" text-anchor="start">1.0</text>
<polygon points="175.0,110.0 274.6,110.0 249.8,66.5 150.2,66.5" class="fillA"/>
<text x="164.6" y="121.0" class="lbl" text-anchor="middle">E</text>
<text x="285.9" y="119.0" class="lbl" text-anchor="middle">F</text>
<text x="260.2" y="65.5" class="lbl" text-anchor="middle">G</text>
<text x="138.9" y="67.6" class="lbl" text-anchor="middle">H</text>
<text x="224.8" y="126.0" class="num" text-anchor="middle">2.1</text>
<text x="269.2" y="92.3" class="num" text-anchor="start">1.05</text>
<polygon points="346.0,110.0 462.6,110.0 462.6,34.6 346.0,34.6" class="fillB"/>
<text x="335.9" y="121.5" class="lbl" text-anchor="middle">Q</text>
<text x="472.7" y="121.5" class="lbl" text-anchor="middle">R</text>
<text x="472.7" y="33.1" class="lbl" text-anchor="middle">S</text>
<text x="335.9" y="33.1" class="lbl" text-anchor="middle">T</text>
<text x="404.3" y="126.0" class="num" text-anchor="middle">2.45</text>
<text x="469.6" y="76.3" class="num" text-anchor="start">1.6</text>
<polygon points="50.0,300.0 98.4,300.0 98.4,154.2 50.0,154.2" class="fillC"/>
<text x="46.2" y="316.4" class="lbl" text-anchor="middle">I</text>
<text x="102.2" y="316.4" class="lbl" text-anchor="middle">J</text>
<text x="102.2" y="147.9" class="lbl" text-anchor="middle">K</text>
<text x="46.2" y="147.9" class="lbl" text-anchor="middle">L</text>
<text x="74.2" y="316.0" class="num" text-anchor="middle">1.0</text>
<text x="105.4" y="231.1" class="num" text-anchor="start">3.05</text>
<polygon points="175.0,300.0 249.2,300.0 249.2,177.3 175.0,177.3" class="fillB"/>
<text x="168.8" y="315.3" class="lbl" text-anchor="middle">M</text>
<text x="255.5" y="315.3" class="lbl" text-anchor="middle">N</text>
<text x="255.5" y="172.1" class="lbl" text-anchor="middle">O</text>
<text x="168.8" y="172.1" class="lbl" text-anchor="middle">P</text>
<text x="212.1" y="316.0" class="num" text-anchor="middle">1.55</text>
<text x="256.2" y="242.7" class="num" text-anchor="start">2.6</text>
<polygon points="346.0,300.0 413.1,300.0 413.1,263.1 346.0,263.1" class="fillB"/>
<text x="335.5" y="310.8" class="lbl" text-anchor="middle">U</text>
<text x="423.6" y="310.8" class="lbl" text-anchor="middle">V</text>
<text x="423.6" y="262.4" class="lbl" text-anchor="middle">W</text>
<text x="335.5" y="262.4" class="lbl" text-anchor="middle">X</text>
<text x="379.6" y="316.0" class="num" text-anchor="middle">1.4</text>
<text x="420.1" y="285.6" class="num" text-anchor="start">0.8</text>
</svg>
:::

**ধাপ ১: কোণ দেখে দুই দলে ভাগ করি।** $ABCD$ ও $EFGH$ হেলানো (কোণ প্রায় $120^\circ$ ও $60^\circ$); বাকি চারটি আয়ত (কোণ $90^\circ$)। হেলানো চিত্র আয়তের সদৃশ হতে পারে না।

**ধাপ ২: প্রতিটির বড় বাহু ÷ ছোট বাহু বের করি।**

| চতুর্ভুজ | কোণ | বড় বাহু ÷ ছোট বাহু (প্রায়) |
|---|---|---|
| $ABCD$ | $120^\circ,60^\circ$ | $1.05\div1.0=1.05$ |
| $EFGH$ | $120^\circ,60^\circ$ | $2.1\div1.05=2$ |
| $IJKL$ | $90^\circ$ | $3.05\div1.0\approx3.1$ |
| $MNOP$ | $90^\circ$ | $2.6\div1.55\approx1.7$ |
| $QRST$ | $90^\circ$ | $2.45\div1.6\approx1.5$ |
| $UVWX$ | $90^\circ$ | $1.4\div0.8\approx1.8$ |

**ধাপ ৩: একই দলে মান মেলাই।**

- $ABCD$ ও $EFGH$: কোণ সমান, কিন্তু $1.05$ ও $2$ অনেক আলাদা। সদৃশ **নয়**।
- $IJKL$ অন্য আয়তগুলোর চেয়ে অনেক সরু; কারও সঙ্গে সদৃশ **নয়**।
- $MNOP$, $QRST$ ও $UVWX$ এর মান কাছাকাছি, কিন্তু পুরোপুরি সমান নয়।

**উত্তর:** ছাপা চিত্র মাপলে কোনো জোড়াই একেবারে নিখুঁত সদৃশ নয়। বইয়ে মাপ বা উত্তর দেওয়া নেই, তাই ক্লাসে নিজের মাপ ও যুক্তি লিখে দেখাবে। খালি চোখে যে আয়তগুলো সদৃশ মনে হয় (যেমন দাঁড়ানো $MNOP$ ও শোয়ানো $QRST$), তাদের মান $1.7$ ও $1.5$ — কাছাকাছি, তবে সমান নয়।
:::
:::

::: tip ঘুরিয়ে দেখো
একটি আয়ত দাঁড়ানো আর অন্যটি শোয়ানো হলেও তারা সদৃশ হতে পারে। যেমন $2\times3$ ও $6\times4$ মাপের আয়ত সদৃশ: ছোট বাহুর অনুপাত $\dfrac24=\dfrac12$, বড় বাহুর অনুপাত $\dfrac36=\dfrac12$।
:::
