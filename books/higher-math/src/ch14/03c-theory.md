### কাজের সমাধান

::: task কাজ (ক) (পাঠ্যবই পৃষ্ঠা ৩১২)
Probability tree-র সাহায্যে তিনবার মুদ্রা নিক্ষেপের সকল সম্ভাব্য ফলাফল লেখো এবং নমুনাক্ষেত্র তৈরি করো। এখান থেকে (i) $3$টিতে একই ফলাফল (ii) কমপক্ষে $2T$ (iii) বড়োজোর $2T$ আসার সম্ভাবনা নির্ণয় করো।

::: sol
একটি মুদ্রা তিনবার ছোড়া আর তিনটি মুদ্রা একবার ছোড়ার নমুনাক্ষেত্র একই; শুধু ধাপগুলো এখন “প্রথমবার, দ্বিতীয়বার, তৃতীয়বার”। মুদ্রাটি নিরপেক্ষ ধরা হলো।

::: fig চিত্র: তিনবার মুদ্রা নিক্ষেপের tree; নিচে প্রতি ফলাফলে $T$-এর সংখ্যা (একই রং মানে সমান সংখ্যক $T$)
<svg viewBox="0 0 560 286" width="550" class="anim">
<rect x="220" y="7" width="120" height="26" rx="6" class="fillA sA s1"/>
<text x="280" y="25" class="bn tA s1" text-anchor="middle">প্রথমবার</text>
<line x1="280" y1="33" x2="140" y2="82" pathLength="1" class="draw s2"/>
<rect x="201" y="48.5" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="210" y="63" class="lbl tB s2" text-anchor="middle">H</text>
<rect x="80" y="82" width="120" height="26" rx="6" class="fillA sA s3"/>
<text x="140" y="100" class="bn tA s3" text-anchor="middle">দ্বিতীয়বার</text>
<line x1="280" y1="33" x2="420" y2="82" pathLength="1" class="draw s2"/>
<rect x="341" y="48.5" width="18" height="18" rx="4" class="fillW nostroke s2"/>
<text x="350" y="63" class="lbl tB s2" text-anchor="middle">T</text>
<rect x="360" y="82" width="120" height="26" rx="6" class="fillA sA s3"/>
<text x="420" y="100" class="bn tA s3" text-anchor="middle">দ্বিতীয়বার</text>
<line x1="140" y1="108" x2="70" y2="157" pathLength="1" class="draw s4"/>
<rect x="96" y="123.5" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="105" y="138" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="13" y="157" width="114" height="26" rx="6" class="fillA sA s5"/>
<text x="70" y="175" class="bn tA s5" text-anchor="middle">তৃতীয়বার</text>
<line x1="140" y1="108" x2="210" y2="157" pathLength="1" class="draw s4"/>
<rect x="166" y="123.5" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="175" y="138" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="153" y="157" width="114" height="26" rx="6" class="fillA sA s5"/>
<text x="210" y="175" class="bn tA s5" text-anchor="middle">তৃতীয়বার</text>
<line x1="420" y1="108" x2="350" y2="157" pathLength="1" class="draw s4"/>
<rect x="376" y="123.5" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="385" y="138" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="293" y="157" width="114" height="26" rx="6" class="fillA sA s5"/>
<text x="350" y="175" class="bn tA s5" text-anchor="middle">তৃতীয়বার</text>
<line x1="420" y1="108" x2="490" y2="157" pathLength="1" class="draw s4"/>
<rect x="446" y="123.5" width="18" height="18" rx="4" class="fillW nostroke s4"/>
<text x="455" y="138" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="433" y="157" width="114" height="26" rx="6" class="fillA sA s5"/>
<text x="490" y="175" class="bn tA s5" text-anchor="middle">তৃতীয়বার</text>
<line x1="70" y1="183" x2="35" y2="226" pathLength="1" class="draw s6"/>
<rect x="43.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="52.5" y="210" class="lbl tB s6" text-anchor="middle">H</text>
<ellipse cx="35" cy="241" rx="29" ry="15" class="fillA sA s7"/>
<text x="35" y="246.5" class="lbl s7" text-anchor="middle">HHH</text>
<text x="35" y="276" class="bn tD s8" text-anchor="middle">T: 0টি</text>
<line x1="70" y1="183" x2="105" y2="226" pathLength="1" class="draw s6"/>
<rect x="78.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="87.5" y="210" class="lbl tB s6" text-anchor="middle">T</text>
<ellipse cx="105" cy="241" rx="29" ry="15" class="fillC sC s7"/>
<text x="105" y="246.5" class="lbl s7" text-anchor="middle">HHT</text>
<text x="105" y="276" class="bn tD s8" text-anchor="middle">T: 1টি</text>
<line x1="210" y1="183" x2="175" y2="226" pathLength="1" class="draw s6"/>
<rect x="183.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="192.5" y="210" class="lbl tB s6" text-anchor="middle">H</text>
<ellipse cx="175" cy="241" rx="29" ry="15" class="fillC sC s7"/>
<text x="175" y="246.5" class="lbl s7" text-anchor="middle">HTH</text>
<text x="175" y="276" class="bn tD s8" text-anchor="middle">T: 1টি</text>
<line x1="210" y1="183" x2="245" y2="226" pathLength="1" class="draw s6"/>
<rect x="218.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="227.5" y="210" class="lbl tB s6" text-anchor="middle">T</text>
<ellipse cx="245" cy="241" rx="29" ry="15" class="fillB sB s7"/>
<text x="245" y="246.5" class="lbl s7" text-anchor="middle">HTT</text>
<text x="245" y="276" class="bn tD s8" text-anchor="middle">T: 2টি</text>
<line x1="350" y1="183" x2="315" y2="226" pathLength="1" class="draw s6"/>
<rect x="323.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="332.5" y="210" class="lbl tB s6" text-anchor="middle">H</text>
<ellipse cx="315" cy="241" rx="29" ry="15" class="fillC sC s7"/>
<text x="315" y="246.5" class="lbl s7" text-anchor="middle">THH</text>
<text x="315" y="276" class="bn tD s8" text-anchor="middle">T: 1টি</text>
<line x1="350" y1="183" x2="385" y2="226" pathLength="1" class="draw s6"/>
<rect x="358.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="367.5" y="210" class="lbl tB s6" text-anchor="middle">T</text>
<ellipse cx="385" cy="241" rx="29" ry="15" class="fillB sB s7"/>
<text x="385" y="246.5" class="lbl s7" text-anchor="middle">THT</text>
<text x="385" y="276" class="bn tD s8" text-anchor="middle">T: 2টি</text>
<line x1="490" y1="183" x2="455" y2="226" pathLength="1" class="draw s6"/>
<rect x="463.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="472.5" y="210" class="lbl tB s6" text-anchor="middle">H</text>
<ellipse cx="455" cy="241" rx="29" ry="15" class="fillB sB s7"/>
<text x="455" y="246.5" class="lbl s7" text-anchor="middle">TTH</text>
<text x="455" y="276" class="bn tD s8" text-anchor="middle">T: 2টি</text>
<line x1="490" y1="183" x2="525" y2="226" pathLength="1" class="draw s6"/>
<rect x="498.5" y="195.5" width="18" height="18" rx="4" class="fillW nostroke s6"/>
<text x="507.5" y="210" class="lbl tB s6" text-anchor="middle">T</text>
<ellipse cx="525" cy="241" rx="29" ry="15" class="fillD sD s7"/>
<text x="525" y="246.5" class="lbl s7" text-anchor="middle">TTT</text>
<text x="525" y="276" class="bn tD s8" text-anchor="middle">T: 3টি</text>
</svg>
:::

$$S=\{HHH,\ HHT,\ HTH,\ HTT,\ THH,\ THT,\ TTH,\ TTT\}$$

মোট নমুনা বিন্দু $8$টি।

**(i)** তিনবারই একই ফলাফল: $\{HHH,\ TTT\}$, অর্থাৎ $2$টি।

$\therefore P(\text{একই ফলাফল})=\dfrac28=\dfrac14$

**(ii)** কমপক্ষে $2T$ মানে $2$টি বা $3$টি $T$: $\{HTT,\ THT,\ TTH,\ TTT\}$, অর্থাৎ $4$টি।

$\therefore P(\text{কমপক্ষে } 2T)=\dfrac48=\dfrac12$

**(iii)** বড়োজোর $2T$ মানে $0$, $1$ বা $2$টি $T$। শুধু $TTT$ বাদ যায়, বাকি $8-1=7$টি অনুকূল: $\{HHH,\ HHT,\ HTH,\ HTT,\ THH,\ THT,\ TTH\}$

$\therefore P(\text{বড়োজোর } 2T)=\dfrac78$

**উত্তর:** (i) $\dfrac14$ (ii) $\dfrac12$ (iii) $\dfrac78$
:::
:::

::: task কাজ (খ) (পাঠ্যবই পৃষ্ঠা ৩১২)
$1$টি ছক্কা ও $2$টি মুদ্রা নিক্ষেপ ঘটনার probability tree তৈরি করো।

::: sol
ধাপ তিনটি: ছক্কা ($6$টি শাখা), প্রথম মুদ্রা ($2$টি শাখা), দ্বিতীয় মুদ্রা ($2$টি শাখা)। মোট প্রান্ত $24$টি।

প্রতিটি পথের ফলাফল পরপর লিখলে নমুনাক্ষেত্র:
$$\begin{aligned}
S=\{&1HH, 1HT, 1TH, 1TT,\ \ 2HH, 2HT, 2TH, 2TT, \\
&3HH, 3HT, 3TH, 3TT,\ \ 4HH, 4HT, 4TH, 4TT, \\
&5HH, 5HT, 5TH, 5TT,\ \ 6HH, 6HT, 6TH, 6TT\}
\end{aligned}$$

মোট $6\times2\times2=24$টি। ছক্কা ও মুদ্রা নিরপেক্ষ হলে প্রতিটি নমুনা বিন্দুর সম্ভাবনা $\dfrac16\times\dfrac12\times\dfrac12=\dfrac1{24}$।

::: fig চিত্র: $1$টি ছক্কা ও $2$টি মুদ্রার probability tree ($24$টি নমুনা বিন্দু)
<svg viewBox="0 0 515 504" width="500" class="anim">
<rect x="15" y="237" width="70" height="26" rx="6" class="fillA sA s1"/>
<text x="50" y="255" class="bn tA s1" text-anchor="middle">ছক্কা</text>
<line x1="85" y1="250" x2="170" y2="52" pathLength="1" class="draw s2"/>
<rect x="139.2" y="98.44" width="14" height="18" rx="4" class="fillW nostroke s2"/>
<text x="146.2" y="112.94" class="num tB s2" text-anchor="middle">1</text>
<rect x="170" y="40" width="60" height="24" rx="6" class="fillA sA s3"/>
<text x="200" y="57" class="bn tA s3" text-anchor="middle">মুদ্রা ১</text>
<line x1="230" y1="52" x2="310" y2="32" pathLength="1" class="draw s4"/>
<rect x="262" y="34" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="47.5" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="310" y="20" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="37" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="32" x2="455" y2="22" pathLength="1" class="draw s6"/>
<rect x="415.7" y="19.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="31.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="13.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="26.5" class="num small s7" text-anchor="middle">1HH</text>
<line x1="370" y1="32" x2="455" y2="42" pathLength="1" class="draw s6"/>
<rect x="415.7" y="31.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="43.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="33.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="46.5" class="num small s7" text-anchor="middle">1HT</text>
<line x1="230" y1="52" x2="310" y2="72" pathLength="1" class="draw s4"/>
<rect x="262" y="54" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="67.5" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="310" y="60" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="77" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="72" x2="455" y2="62" pathLength="1" class="draw s6"/>
<rect x="415.7" y="59.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="71.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="53.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="66.5" class="num small s7" text-anchor="middle">1TH</text>
<line x1="370" y1="72" x2="455" y2="82" pathLength="1" class="draw s6"/>
<rect x="415.7" y="71.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="83.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="73.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="86.5" class="num small s7" text-anchor="middle">1TT</text>
<line x1="85" y1="250" x2="170" y2="132" pathLength="1" class="draw s2"/>
<rect x="139.2" y="156.04" width="14" height="18" rx="4" class="fillW nostroke s2"/>
<text x="146.2" y="170.54" class="num tB s2" text-anchor="middle">2</text>
<rect x="170" y="120" width="60" height="24" rx="6" class="fillA sA s3"/>
<text x="200" y="137" class="bn tA s3" text-anchor="middle">মুদ্রা ১</text>
<line x1="230" y1="132" x2="310" y2="112" pathLength="1" class="draw s4"/>
<rect x="262" y="114" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="127.5" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="310" y="100" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="117" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="112" x2="455" y2="102" pathLength="1" class="draw s6"/>
<rect x="415.7" y="99.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="111.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="93.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="106.5" class="num small s7" text-anchor="middle">2HH</text>
<line x1="370" y1="112" x2="455" y2="122" pathLength="1" class="draw s6"/>
<rect x="415.7" y="111.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="123.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="113.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="126.5" class="num small s7" text-anchor="middle">2HT</text>
<line x1="230" y1="132" x2="310" y2="152" pathLength="1" class="draw s4"/>
<rect x="262" y="134" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="147.5" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="310" y="140" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="157" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="152" x2="455" y2="142" pathLength="1" class="draw s6"/>
<rect x="415.7" y="139.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="151.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="133.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="146.5" class="num small s7" text-anchor="middle">2TH</text>
<line x1="370" y1="152" x2="455" y2="162" pathLength="1" class="draw s6"/>
<rect x="415.7" y="151.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="163.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="153.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="166.5" class="num small s7" text-anchor="middle">2TT</text>
<line x1="85" y1="250" x2="170" y2="212" pathLength="1" class="draw s2"/>
<rect x="139.2" y="213.64" width="14" height="18" rx="4" class="fillW nostroke s2"/>
<text x="146.2" y="228.14" class="num tB s2" text-anchor="middle">3</text>
<rect x="170" y="200" width="60" height="24" rx="6" class="fillA sA s3"/>
<text x="200" y="217" class="bn tA s3" text-anchor="middle">মুদ্রা ১</text>
<line x1="230" y1="212" x2="310" y2="192" pathLength="1" class="draw s4"/>
<rect x="262" y="194" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="207.5" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="310" y="180" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="197" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="192" x2="455" y2="182" pathLength="1" class="draw s6"/>
<rect x="415.7" y="179.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="191.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="173.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="186.5" class="num small s7" text-anchor="middle">3HH</text>
<line x1="370" y1="192" x2="455" y2="202" pathLength="1" class="draw s6"/>
<rect x="415.7" y="191.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="203.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="193.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="206.5" class="num small s7" text-anchor="middle">3HT</text>
<line x1="230" y1="212" x2="310" y2="232" pathLength="1" class="draw s4"/>
<rect x="262" y="214" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="227.5" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="310" y="220" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="237" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="232" x2="455" y2="222" pathLength="1" class="draw s6"/>
<rect x="415.7" y="219.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="231.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="213.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="226.5" class="num small s7" text-anchor="middle">3TH</text>
<line x1="370" y1="232" x2="455" y2="242" pathLength="1" class="draw s6"/>
<rect x="415.7" y="231.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="243.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="233.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="246.5" class="num small s7" text-anchor="middle">3TT</text>
<line x1="85" y1="250" x2="170" y2="292" pathLength="1" class="draw s2"/>
<rect x="139.2" y="271.24" width="14" height="18" rx="4" class="fillW nostroke s2"/>
<text x="146.2" y="285.74" class="num tB s2" text-anchor="middle">4</text>
<rect x="170" y="280" width="60" height="24" rx="6" class="fillA sA s3"/>
<text x="200" y="297" class="bn tA s3" text-anchor="middle">মুদ্রা ১</text>
<line x1="230" y1="292" x2="310" y2="272" pathLength="1" class="draw s4"/>
<rect x="262" y="274" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="287.5" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="310" y="260" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="277" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="272" x2="455" y2="262" pathLength="1" class="draw s6"/>
<rect x="415.7" y="259.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="271.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="253.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="266.5" class="num small s7" text-anchor="middle">4HH</text>
<line x1="370" y1="272" x2="455" y2="282" pathLength="1" class="draw s6"/>
<rect x="415.7" y="271.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="283.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="273.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="286.5" class="num small s7" text-anchor="middle">4HT</text>
<line x1="230" y1="292" x2="310" y2="312" pathLength="1" class="draw s4"/>
<rect x="262" y="294" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="307.5" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="310" y="300" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="317" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="312" x2="455" y2="302" pathLength="1" class="draw s6"/>
<rect x="415.7" y="299.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="311.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="293.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="306.5" class="num small s7" text-anchor="middle">4TH</text>
<line x1="370" y1="312" x2="455" y2="322" pathLength="1" class="draw s6"/>
<rect x="415.7" y="311.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="323.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="313.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="326.5" class="num small s7" text-anchor="middle">4TT</text>
<line x1="85" y1="250" x2="170" y2="372" pathLength="1" class="draw s2"/>
<rect x="139.2" y="328.84" width="14" height="18" rx="4" class="fillW nostroke s2"/>
<text x="146.2" y="343.34" class="num tB s2" text-anchor="middle">5</text>
<rect x="170" y="360" width="60" height="24" rx="6" class="fillA sA s3"/>
<text x="200" y="377" class="bn tA s3" text-anchor="middle">মুদ্রা ১</text>
<line x1="230" y1="372" x2="310" y2="352" pathLength="1" class="draw s4"/>
<rect x="262" y="354" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="367.5" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="310" y="340" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="357" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="352" x2="455" y2="342" pathLength="1" class="draw s6"/>
<rect x="415.7" y="339.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="351.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="333.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="346.5" class="num small s7" text-anchor="middle">5HH</text>
<line x1="370" y1="352" x2="455" y2="362" pathLength="1" class="draw s6"/>
<rect x="415.7" y="351.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="363.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="353.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="366.5" class="num small s7" text-anchor="middle">5HT</text>
<line x1="230" y1="372" x2="310" y2="392" pathLength="1" class="draw s4"/>
<rect x="262" y="374" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="387.5" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="310" y="380" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="397" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="392" x2="455" y2="382" pathLength="1" class="draw s6"/>
<rect x="415.7" y="379.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="391.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="373.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="386.5" class="num small s7" text-anchor="middle">5TH</text>
<line x1="370" y1="392" x2="455" y2="402" pathLength="1" class="draw s6"/>
<rect x="415.7" y="391.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="403.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="393.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="406.5" class="num small s7" text-anchor="middle">5TT</text>
<line x1="85" y1="250" x2="170" y2="452" pathLength="1" class="draw s2"/>
<rect x="139.2" y="386.44" width="14" height="18" rx="4" class="fillW nostroke s2"/>
<text x="146.2" y="400.94" class="num tB s2" text-anchor="middle">6</text>
<rect x="170" y="440" width="60" height="24" rx="6" class="fillA sA s3"/>
<text x="200" y="457" class="bn tA s3" text-anchor="middle">মুদ্রা ১</text>
<line x1="230" y1="452" x2="310" y2="432" pathLength="1" class="draw s4"/>
<rect x="262" y="434" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="447.5" class="lbl tB s4" text-anchor="middle">H</text>
<rect x="310" y="420" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="437" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="432" x2="455" y2="422" pathLength="1" class="draw s6"/>
<rect x="415.7" y="419.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="431.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="413.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="426.5" class="num small s7" text-anchor="middle">6HH</text>
<line x1="370" y1="432" x2="455" y2="442" pathLength="1" class="draw s6"/>
<rect x="415.7" y="431.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="443.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="433.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="446.5" class="num small s7" text-anchor="middle">6HT</text>
<line x1="230" y1="452" x2="310" y2="472" pathLength="1" class="draw s4"/>
<rect x="262" y="454" width="16" height="16" rx="4" class="fillW nostroke s4"/>
<text x="270" y="467.5" class="lbl tB s4" text-anchor="middle">T</text>
<rect x="310" y="460" width="60" height="24" rx="6" class="fillA sA s5"/>
<text x="340" y="477" class="bn tA s5" text-anchor="middle">মুদ্রা ২</text>
<line x1="370" y1="472" x2="455" y2="462" pathLength="1" class="draw s6"/>
<rect x="415.7" y="459.3" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="471.3" class="lbl small tB s6" text-anchor="middle">H</text>
<rect x="455" y="453.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="466.5" class="num small s7" text-anchor="middle">6TH</text>
<line x1="370" y1="472" x2="455" y2="482" pathLength="1" class="draw s6"/>
<rect x="415.7" y="471.7" width="14" height="13" rx="4" class="fillW nostroke s6"/>
<text x="422.7" y="483.7" class="lbl small tB s6" text-anchor="middle">T</text>
<rect x="455" y="473.5" width="50" height="17" rx="6" class="fillC sC s7"/>
<text x="480" y="486.5" class="num small s7" text-anchor="middle">6TT</text>
</svg>
:::
:::
:::

