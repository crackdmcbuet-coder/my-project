### সংক্ষিপ্ত-উত্তর প্রশ্ন

::: q ৬
(ক) একটি ছক্কা একবার নিক্ষেপ করা হলে জোড় সংখ্যা অথবা তিন দ্বারা বিভাজ্য সংখ্যা ওঠার সম্ভাবনা কত?

(খ) একটি নিরপেক্ষ মুদ্রা তিনবার নিক্ষেপ করা হলো। মুদ্রা তিনটিতে বড়োজোর $2T$ আসার সম্ভাবনা নির্ণয় করো।

(গ) একটি নিরপেক্ষ ছক্কা ও একটি মুদ্রা একবার নিক্ষেপ করা হলো। ছক্কায় $5$ এবং মুদ্রায় $H$ আসার সম্ভাবনা নির্ণয় করো।

(ঘ) $20$টি টিকিটে $1$ থেকে $20$ পর্যন্ত ক্রমিক নম্বর দেওয়া আছে। টিকিটগুলো ভালোভাবে মিশিয়ে একটি টিকিট দৈবভাবে নেওয়া হলো। টিকিটটির ক্রমিক নম্বর $20$ এর গুণনীয়ক হওয়ার সম্ভাবনা নির্ণয় করো।
:::
::: sol
**(ক)** ছক্কার সম্ভাব্য ফলাফল $\{1,2,3,4,5,6\}$, মোট $6$টি।

জোড় সংখ্যা $\{2,4,6\}$ এবং $3$ দ্বারা বিভাজ্য সংখ্যা $\{3,6\}$। “অথবা” বলায় দুটি সেটের সংযোগ নিতে হবে:

$$\{2,4,6\}\cup\{3,6\}=\{2,3,4,6\}$$

অনুকূল ফলাফল $4$টি ($6$ দুই সেটেই আছে, কিন্তু একবারই গোনা হয়)।

::: fig চিত্র: ছক্কার অনুকূল ফলাফলগুলো রঙিন
<svg viewBox="0 0 324 64" width="324" class="anim">
<rect x="10" y="10" width="44" height="44" rx="6"/>
<text x="32.0" y="37.0" class="num" text-anchor="middle">1</text>
<rect x="62" y="10" width="44" height="44" rx="6"/>
<rect x="62" y="10" width="44" height="44" rx="6" class="fillC sC s1"/>
<text x="84.0" y="37.0" class="num" text-anchor="middle">2</text>
<rect x="114" y="10" width="44" height="44" rx="6"/>
<rect x="114" y="10" width="44" height="44" rx="6" class="fillC sC s2"/>
<text x="136.0" y="37.0" class="num" text-anchor="middle">3</text>
<rect x="166" y="10" width="44" height="44" rx="6"/>
<rect x="166" y="10" width="44" height="44" rx="6" class="fillC sC s3"/>
<text x="188.0" y="37.0" class="num" text-anchor="middle">4</text>
<rect x="218" y="10" width="44" height="44" rx="6"/>
<text x="240.0" y="37.0" class="num" text-anchor="middle">5</text>
<rect x="270" y="10" width="44" height="44" rx="6"/>
<rect x="270" y="10" width="44" height="44" rx="6" class="fillC sC s4"/>
<text x="292.0" y="37.0" class="num" text-anchor="middle">6</text>
</svg>
:::

$$\therefore \text{নির্ণেয় সম্ভাবনা}=\frac46=\frac23$$

**(খ)** প্রতিটি নিক্ষেপে $H$ অথবা $T$ আসে।

::: fig চিত্র: তিনবার মুদ্রা নিক্ষেপের probability tree; সবুজগুলো অনুকূল ফলাফল
<svg viewBox="0 0 520 304" width="520" class="anim">
<rect x="208.0" y="14" width="104" height="28" rx="6" class="fillA sA s1"/>
<text x="260.0" y="33" class="bn s1" text-anchor="middle">প্রথম নিক্ষেপ</text>
<line x1="260.0" y1="44" x2="130.0" y2="96" pathLength="1" class="draw s2"/>
<text x="179.0" y="70.0" class="lbl s2" text-anchor="middle">H</text>
<rect x="78.0" y="96" width="104" height="28" rx="6" class="fillA sA s3"/>
<text x="130.0" y="115" class="bn s3" text-anchor="middle">দ্বিতীয় নিক্ষেপ</text>
<line x1="260.0" y1="44" x2="390.0" y2="96" pathLength="1" class="draw s2"/>
<text x="341.0" y="70.0" class="lbl s2" text-anchor="middle">T</text>
<rect x="338.0" y="96" width="104" height="28" rx="6" class="fillA sA s3"/>
<text x="390.0" y="115" class="bn s3" text-anchor="middle">দ্বিতীয় নিক্ষেপ</text>
<line x1="130.0" y1="124" x2="65.0" y2="176" pathLength="1" class="draw s4"/>
<text x="86.5" y="150.0" class="lbl s4" text-anchor="middle">H</text>
<rect x="13.0" y="176" width="104" height="28" rx="6" class="fillA sA s5"/>
<text x="65.0" y="195" class="bn s5" text-anchor="middle">তৃতীয় নিক্ষেপ</text>
<line x1="130.0" y1="124" x2="195.0" y2="176" pathLength="1" class="draw s4"/>
<text x="173.5" y="150.0" class="lbl s4" text-anchor="middle">T</text>
<rect x="143.0" y="176" width="104" height="28" rx="6" class="fillA sA s5"/>
<text x="195.0" y="195" class="bn s5" text-anchor="middle">তৃতীয় নিক্ষেপ</text>
<line x1="390.0" y1="124" x2="325.0" y2="176" pathLength="1" class="draw s4"/>
<text x="346.5" y="150.0" class="lbl s4" text-anchor="middle">H</text>
<rect x="273.0" y="176" width="104" height="28" rx="6" class="fillA sA s5"/>
<text x="325.0" y="195" class="bn s5" text-anchor="middle">তৃতীয় নিক্ষেপ</text>
<line x1="390.0" y1="124" x2="455.0" y2="176" pathLength="1" class="draw s4"/>
<text x="433.5" y="150.0" class="lbl s4" text-anchor="middle">T</text>
<rect x="403.0" y="176" width="104" height="28" rx="6" class="fillA sA s5"/>
<text x="455.0" y="195" class="bn s5" text-anchor="middle">তৃতীয় নিক্ষেপ</text>
<line x1="65.0" y1="204" x2="32.5" y2="253" pathLength="1" class="draw s6"/>
<text x="37.8" y="228.5" class="lbl s6" text-anchor="middle">H</text>
<rect x="8.5" y="253" width="48" height="34" rx="17" class="fillC sC s7"/>
<text x="32.5" y="275" class="num s7" text-anchor="middle">HHH</text>
<line x1="65.0" y1="204" x2="97.5" y2="253" pathLength="1" class="draw s6"/>
<text x="92.2" y="228.5" class="lbl s6" text-anchor="middle">T</text>
<rect x="73.5" y="253" width="48" height="34" rx="17" class="fillC sC s7"/>
<text x="97.5" y="275" class="num s7" text-anchor="middle">HHT</text>
<line x1="195.0" y1="204" x2="162.5" y2="253" pathLength="1" class="draw s6"/>
<text x="167.8" y="228.5" class="lbl s6" text-anchor="middle">H</text>
<rect x="138.5" y="253" width="48" height="34" rx="17" class="fillC sC s7"/>
<text x="162.5" y="275" class="num s7" text-anchor="middle">HTH</text>
<line x1="195.0" y1="204" x2="227.5" y2="253" pathLength="1" class="draw s6"/>
<text x="222.2" y="228.5" class="lbl s6" text-anchor="middle">T</text>
<rect x="203.5" y="253" width="48" height="34" rx="17" class="fillC sC s7"/>
<text x="227.5" y="275" class="num s7" text-anchor="middle">HTT</text>
<line x1="325.0" y1="204" x2="292.5" y2="253" pathLength="1" class="draw s6"/>
<text x="297.8" y="228.5" class="lbl s6" text-anchor="middle">H</text>
<rect x="268.5" y="253" width="48" height="34" rx="17" class="fillC sC s7"/>
<text x="292.5" y="275" class="num s7" text-anchor="middle">THH</text>
<line x1="325.0" y1="204" x2="357.5" y2="253" pathLength="1" class="draw s6"/>
<text x="352.2" y="228.5" class="lbl s6" text-anchor="middle">T</text>
<rect x="333.5" y="253" width="48" height="34" rx="17" class="fillC sC s7"/>
<text x="357.5" y="275" class="num s7" text-anchor="middle">THT</text>
<line x1="455.0" y1="204" x2="422.5" y2="253" pathLength="1" class="draw s6"/>
<text x="427.8" y="228.5" class="lbl s6" text-anchor="middle">H</text>
<rect x="398.5" y="253" width="48" height="34" rx="17" class="fillC sC s7"/>
<text x="422.5" y="275" class="num s7" text-anchor="middle">TTH</text>
<line x1="455.0" y1="204" x2="487.5" y2="253" pathLength="1" class="draw s6"/>
<text x="482.2" y="228.5" class="lbl s6" text-anchor="middle">T</text>
<rect x="463.5" y="253" width="48" height="34" rx="17" class="fillB sB s7"/>
<text x="487.5" y="275" class="num s7" text-anchor="middle">TTT</text>
</svg>
:::

নমুনাক্ষেত্র $\{HHH,HHT,HTH,HTT,THH,THT,TTH,TTT\}$, মোট $8$টি নমুনা বিন্দু।

বড়োজোর $2T$ মানে $T$ আসবে $0$, $1$ অথবা $2$টি। শুধু $TTT$ ছাড়া বাকি সব ফলাফলই অনুকূল:

$$\{HHH,HHT,HTH,HTT,THH,THT,TTH\},\ \text{ অর্থাৎ } 7\text{টি}$$

$$\therefore P(\text{বড়োজোর } 2T)=\frac78$$

**যাচাই:** $1-P(TTT)=1-\dfrac18=\dfrac78$।

**(গ)** ছক্কার $6$টি ফলাফলের প্রতিটির সাথে মুদ্রার $2$টি ফলাফল আসতে পারে। তাই মোট নমুনা বিন্দু $6\times2=12$টি।

::: fig চিত্র: একটি ছক্কা ও একটি মুদ্রার নমুনাক্ষেত্র
<svg viewBox="0 0 440 150" width="400" class="anim">
<text x="248" y="18" class="bn" text-anchor="middle">ছক্কার ফলাফল</text>
<text x="38" y="86" class="bn" text-anchor="middle">মুদ্রা</text>
<text x="123" y="40" class="num s1" text-anchor="middle">1</text>
<text x="173" y="40" class="num s1" text-anchor="middle">2</text>
<text x="223" y="40" class="num s1" text-anchor="middle">3</text>
<text x="273" y="40" class="num s1" text-anchor="middle">4</text>
<text x="323" y="40" class="num s1" text-anchor="middle">5</text>
<text x="373" y="40" class="num s1" text-anchor="middle">6</text>
<text x="82" y="71" class="lbl s1" text-anchor="middle">H</text>
<rect x="100" y="48" width="46" height="40" rx="5" class="s2"/>
<text x="123" y="73" class="num s2" text-anchor="middle">1H</text>
<rect x="150" y="48" width="46" height="40" rx="5" class="s2"/>
<text x="173" y="73" class="num s2" text-anchor="middle">2H</text>
<rect x="200" y="48" width="46" height="40" rx="5" class="s2"/>
<text x="223" y="73" class="num s2" text-anchor="middle">3H</text>
<rect x="250" y="48" width="46" height="40" rx="5" class="s2"/>
<text x="273" y="73" class="num s2" text-anchor="middle">4H</text>
<rect x="300" y="48" width="46" height="40" rx="5" class="s2"/>
<rect x="300" y="48" width="46" height="40" rx="5" class="fillC sC s3"/>
<text x="323" y="73" class="num s2" text-anchor="middle">5H</text>
<rect x="350" y="48" width="46" height="40" rx="5" class="s2"/>
<text x="373" y="73" class="num s2" text-anchor="middle">6H</text>
<text x="82" y="117" class="lbl s1" text-anchor="middle">T</text>
<rect x="100" y="94" width="46" height="40" rx="5" class="s2"/>
<text x="123" y="119" class="num s2" text-anchor="middle">1T</text>
<rect x="150" y="94" width="46" height="40" rx="5" class="s2"/>
<text x="173" y="119" class="num s2" text-anchor="middle">2T</text>
<rect x="200" y="94" width="46" height="40" rx="5" class="s2"/>
<text x="223" y="119" class="num s2" text-anchor="middle">3T</text>
<rect x="250" y="94" width="46" height="40" rx="5" class="s2"/>
<text x="273" y="119" class="num s2" text-anchor="middle">4T</text>
<rect x="300" y="94" width="46" height="40" rx="5" class="s2"/>
<text x="323" y="119" class="num s2" text-anchor="middle">5T</text>
<rect x="350" y="94" width="46" height="40" rx="5" class="s2"/>
<text x="373" y="119" class="num s2" text-anchor="middle">6T</text>
</svg>
:::

ছক্কায় $5$ এবং মুদ্রায় $H$ — অনুকূল নমুনা বিন্দু শুধু $5H$, অর্থাৎ $1$টি।

$$\therefore P(5H)=\frac{1}{12}$$

**যাচাই:** $P(5)\times P(H)=\dfrac16\times\dfrac12=\dfrac{1}{12}$।

**(ঘ)** মোট টিকিট $20$টি, তাই সমগ্র সম্ভাব্য ফলাফল $20$টি।

$20=1\times20=2\times10=4\times5$; তাই $20$ এর গুণনীয়কগুলো $1,2,4,5,10,20$, অর্থাৎ $6$টি।

::: fig চিত্র: $20$ এর গুণনীয়ক লেখা টিকিটগুলো রঙিন
<svg viewBox="0 0 472 104" width="472" class="anim">
<rect x="10" y="10" width="38" height="38" rx="6"/>
<rect x="10" y="10" width="38" height="38" rx="6" class="fillC sC s1"/>
<text x="29.0" y="34.0" class="num" text-anchor="middle">1</text>
<rect x="56" y="10" width="38" height="38" rx="6"/>
<rect x="56" y="10" width="38" height="38" rx="6" class="fillC sC s2"/>
<text x="75.0" y="34.0" class="num" text-anchor="middle">2</text>
<rect x="102" y="10" width="38" height="38" rx="6"/>
<text x="121.0" y="34.0" class="num" text-anchor="middle">3</text>
<rect x="148" y="10" width="38" height="38" rx="6"/>
<rect x="148" y="10" width="38" height="38" rx="6" class="fillC sC s3"/>
<text x="167.0" y="34.0" class="num" text-anchor="middle">4</text>
<rect x="194" y="10" width="38" height="38" rx="6"/>
<rect x="194" y="10" width="38" height="38" rx="6" class="fillC sC s4"/>
<text x="213.0" y="34.0" class="num" text-anchor="middle">5</text>
<rect x="240" y="10" width="38" height="38" rx="6"/>
<text x="259.0" y="34.0" class="num" text-anchor="middle">6</text>
<rect x="286" y="10" width="38" height="38" rx="6"/>
<text x="305.0" y="34.0" class="num" text-anchor="middle">7</text>
<rect x="332" y="10" width="38" height="38" rx="6"/>
<text x="351.0" y="34.0" class="num" text-anchor="middle">8</text>
<rect x="378" y="10" width="38" height="38" rx="6"/>
<text x="397.0" y="34.0" class="num" text-anchor="middle">9</text>
<rect x="424" y="10" width="38" height="38" rx="6"/>
<rect x="424" y="10" width="38" height="38" rx="6" class="fillC sC s5"/>
<text x="443.0" y="34.0" class="num" text-anchor="middle">10</text>
<rect x="10" y="56" width="38" height="38" rx="6"/>
<text x="29.0" y="80.0" class="num" text-anchor="middle">11</text>
<rect x="56" y="56" width="38" height="38" rx="6"/>
<text x="75.0" y="80.0" class="num" text-anchor="middle">12</text>
<rect x="102" y="56" width="38" height="38" rx="6"/>
<text x="121.0" y="80.0" class="num" text-anchor="middle">13</text>
<rect x="148" y="56" width="38" height="38" rx="6"/>
<text x="167.0" y="80.0" class="num" text-anchor="middle">14</text>
<rect x="194" y="56" width="38" height="38" rx="6"/>
<text x="213.0" y="80.0" class="num" text-anchor="middle">15</text>
<rect x="240" y="56" width="38" height="38" rx="6"/>
<text x="259.0" y="80.0" class="num" text-anchor="middle">16</text>
<rect x="286" y="56" width="38" height="38" rx="6"/>
<text x="305.0" y="80.0" class="num" text-anchor="middle">17</text>
<rect x="332" y="56" width="38" height="38" rx="6"/>
<text x="351.0" y="80.0" class="num" text-anchor="middle">18</text>
<rect x="378" y="56" width="38" height="38" rx="6"/>
<text x="397.0" y="80.0" class="num" text-anchor="middle">19</text>
<rect x="424" y="56" width="38" height="38" rx="6"/>
<rect x="424" y="56" width="38" height="38" rx="6" class="fillC sC s6"/>
<text x="443.0" y="80.0" class="num" text-anchor="middle">20</text>
</svg>
:::

$$\therefore \text{নির্ণেয় সম্ভাবনা}=\frac{6}{20}=\frac{3}{10}$$

**উত্তর:** (ক) $\dfrac23$; (খ) $\dfrac78$; (গ) $\dfrac{1}{12}$; (ঘ) $\dfrac{3}{10}$
:::

