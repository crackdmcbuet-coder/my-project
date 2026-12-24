### চতুর্ভুজক্ষেত্রের ক্ষেত্রফল

::: concept কর্ণ টেনে দুই ত্রিভুজ
ত্রিভুজের সূত্র জানা আছে। চতুর্ভুজে একটি কর্ণ টানলেই দুটি ত্রিভুজ পাওয়া যায়। দুটির ক্ষেত্রফল যোগ করলেই হলো। মজার ব্যাপার, কর্ণটির পদগুলো একবার যোগ আর একবার বিয়োগ হয়ে কেটে যায়। তাই শেষ সূত্রে কর্ণের কোনো চিহ্নই থাকে না।
:::

::: fig চিত্র: চতুর্ভুজ $ABCD$; কর্ণ $AC$ একে $\triangle ABC$ (①) ও $\triangle ACD$ (②) এ ভাগ করে
<svg viewBox="0 0 436 282" width="460" class="anim">
<polygon points="122,224.4 314,224.4 346,74" class="fillA nostroke s6"/>
<polygon points="122,224.4 346,74 90,74" class="fillB nostroke s7"/>
<line x1="18" y1="186" x2="418" y2="186" class="axis arrow2"/>
<line x1="186" y1="258" x2="186" y2="18" class="axis arrow2"/>
<text x="428" y="191" class="lbl" text-anchor="middle">X</text>
<text x="8" y="191" class="lbl" text-anchor="middle">X′</text>
<text x="186" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="186" y="273" class="lbl" text-anchor="middle">Y′</text>
<text x="191" y="202" class="lbl" text-anchor="start">O</text>
<line x1="122" y1="224.4" x2="314" y2="224.4" pathLength="1" class="draw s1 "/>
<line x1="314" y1="224.4" x2="346" y2="74" pathLength="1" class="draw s2 "/>
<line x1="346" y1="74" x2="90" y2="74" pathLength="1" class="draw s3 "/>
<line x1="90" y1="74" x2="122" y2="224.4" pathLength="1" class="draw s4 "/>
<circle cx="122" cy="224.4" r="3.2" class="dot s1"/>
<text x="113" y="238.4" class="lbl s1" text-anchor="end">A(x₁, y₁)</text>
<circle cx="314" cy="224.4" r="3.2" class="dot s2"/>
<text x="323" y="238.4" class="lbl s2" text-anchor="start">B(x₂, y₂)</text>
<circle cx="346" cy="74" r="3.2" class="dot s3"/>
<text x="353" y="65" class="lbl s3" text-anchor="start">C(x₃, y₃)</text>
<circle cx="90" cy="74" r="3.2" class="dot s4"/>
<text x="83" y="65" class="lbl s4" text-anchor="end">D(x₄, y₄)</text>
<line x1="122" y1="224.4" x2="346" y2="74" class="dash hl s5"/>
<text x="272.7" y="166.3" class="num b tA s6" text-anchor="middle">①</text>
<text x="164" y="124.1" class="num b tB s7" text-anchor="middle">②</text>
</svg>
:::

**প্রতিপাদন:** $A(x_1,y_1),\ B(x_2,y_2),\ C(x_3,y_3),\ D(x_4,y_4)$ শীর্ষগুলো ঘড়ির কাঁটার বিপরীত দিকে নেওয়া। তাহলে $\triangle ABC$ ও $\triangle ACD$ এর শীর্ষগুলোও একই দিকে সাজানো।

$$\begin{aligned}
ABCD&=\triangle ABC+\triangle ACD\\
&=\frac12\begin{vmatrix}x_1&x_2&x_3&x_1\\y_1&y_2&y_3&y_1\end{vmatrix}+\frac12\begin{vmatrix}x_1&x_3&x_4&x_1\\y_1&y_3&y_4&y_1\end{vmatrix}\\
&=\tfrac12\,(x_1y_2+x_2y_3+\cancel{x_3y_1}-x_2y_1-x_3y_2-\cancel{x_1y_3})\\
&\quad+\tfrac12\,(\cancel{x_1y_3}+x_3y_4+x_4y_1-\cancel{x_3y_1}-x_4y_3-x_1y_4)\\
&=\tfrac12\,(x_1y_2+x_2y_3+x_3y_4+x_4y_1-x_2y_1-x_3y_2-x_4y_3-x_1y_4)
\end{aligned}$$

$x_3y_1$ ও $x_1y_3$ পদ দুটি কর্ণ $AC$ থেকে আসে, আর এরাই কেটে গেল। বাকি আটটি পদ ঠিক আগের মতো একটি ছকে বসে, শুধু একটি কলাম বেশি।

::: formula চতুর্ভুজক্ষেত্রের ক্ষেত্রফল
$A,\ B,\ C,\ D$ **ঘড়ির কাঁটার বিপরীত দিকে** পরপর নেওয়া হলে
$$ABCD\ \text{এর ক্ষেত্রফল}=\frac12\begin{vmatrix}x_1&x_2&x_3&x_4&x_1\\y_1&y_2&y_3&y_4&y_1\end{vmatrix}\ \text{বর্গ একক}$$
$$=\tfrac12\{(x_1y_2+x_2y_3+x_3y_4+x_4y_1)-(x_2y_1+x_3y_2+x_4y_3+x_1y_4)\}\ \text{বর্গ একক}$$
:::

::: example উদাহরণ ১৪
$A(1,4),\ B(-4,3),\ C(1,-2),\ D(4,0)$ শীর্ষবিশিষ্ট চতুর্ভুজক্ষেত্র $ABCD$ এর ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: $A\to B\to C\to D$ ঘড়ির কাঁটার বিপরীত দিকে; $\triangle ABC=15$, $\triangle ACD=9$
<svg viewBox="0 0 404 314" width="380" class="anim">
<polygon points="218,58 58,90 218,250" class="fillA nostroke s6"/>
<polygon points="218,58 218,250 314,186" class="fillB nostroke s7"/>
<path d="M26 26V282M58 26V282M90 26V282M122 26V282M154 26V282M186 26V282M218 26V282M250 26V282M282 26V282M314 26V282M346 26V282M378 26V282M26 282H378M26 250H378M26 218H378M26 186H378M26 154H378M26 122H378M26 90H378M26 58H378M26 26H378" class="grid"/>
<line x1="18" y1="186" x2="386" y2="186" class="axis arrow2"/>
<line x1="186" y1="290" x2="186" y2="18" class="axis arrow2"/>
<text x="396" y="191" class="lbl" text-anchor="middle">X</text>
<text x="8" y="191" class="lbl" text-anchor="middle">X′</text>
<text x="186" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="186" y="305" class="lbl" text-anchor="middle">Y′</text>
<text x="58" y="199" class="num small" text-anchor="middle">−4</text>
<text x="90" y="199" class="num small" text-anchor="middle">−3</text>
<text x="122" y="199" class="num small" text-anchor="middle">−2</text>
<text x="250" y="199" class="num small" text-anchor="middle">2</text>
<text x="282" y="199" class="num small" text-anchor="middle">3</text>
<text x="181" y="158" class="num small" text-anchor="end">1</text>
<text x="181" y="126" class="num small" text-anchor="end">2</text>
<text x="181" y="254" class="num small" text-anchor="end">−2</text>
<text x="181" y="200" class="lbl" text-anchor="end">O</text>
<line x1="218" y1="58" x2="58" y2="90" pathLength="1" class="draw s1 arrow"/>
<line x1="58" y1="90" x2="218" y2="250" pathLength="1" class="draw s2 arrow"/>
<line x1="218" y1="250" x2="314" y2="186" pathLength="1" class="draw s3 arrow"/>
<line x1="314" y1="186" x2="218" y2="58" pathLength="1" class="draw s4 arrow"/>
<line x1="218" y1="58" x2="218" y2="250" class="dash hl s5"/>
<circle cx="218" cy="58" r="3.2" class="dot s1"/>
<text x="225" y="51" class="num b  s1" text-anchor="start">A(1, 4)</text>
<circle cx="58" cy="90" r="3.2" class="dot s2"/>
<text x="58" y="80" class="num b  s2" text-anchor="middle">B(−4, 3)</text>
<circle cx="218" cy="250" r="3.2" class="dot s3"/>
<text x="222" y="268" class="num b  s3" text-anchor="start">C(1, −2)</text>
<circle cx="314" cy="186" r="3.2" class="dot s4"/>
<text x="312" y="204" class="num b  s4" text-anchor="start">D(4, 0)</text>
<text x="144.4" y="131.6" class="num big b tA s6" text-anchor="middle">15</text>
<text x="253.2" y="154" class="num big b tB s7" text-anchor="middle">9</text>
</svg>
:::

চিত্রে $A\to B\to C\to D$ ঘড়ির কাঁটার বিপরীত দিকে। তাই
$$\begin{aligned}
ABCD&=\frac12\begin{vmatrix}1&-4&1&4&1\\4&3&-2&0&4\end{vmatrix}\\
&=\frac12\bigl[\{1\cdot3+(-4)(-2)+1\cdot0+4\cdot4\}\\
&\qquad-\{(-4)\cdot4+1\cdot3+4\cdot(-2)+1\cdot0\}\bigr]\\
&=\frac12\{(3+8+0+16)-(-16+3-8+0)\}\\
&=\frac12\{27-(-21)\}=\frac12\times48=24
\end{aligned}$$

**যাচাই:** $A$ ও $C$ এর ভুজ একই ($1$), তাই $AC$ খাড়া এবং $AC=4-(-2)=6$। $AC$ থেকে $B$ এর দূরত্ব $1-(-4)=5$, $D$ এর দূরত্ব $4-1=3$। তাই
$$\triangle ABC+\triangle ACD=\frac12\cdot6\cdot5+\frac12\cdot6\cdot3=15+9=24$$

**উত্তর:** $24$ বর্গ একক
:::
:::

::: warn শীর্ষগুলো কিনারা ধরে পরপর নাও
ত্রিভুজে ভুল ক্রমে শুধু চিহ্ন বদলায়। চতুর্ভুজে আরেকটি বিপদ আছে: শীর্ষ টপকে গেলে বাহুগুলো কাটাকাটি করে, তখন মানটিই ভুল হয়। $A(0,0),\ B(2,0),\ C(2,2),\ D(0,2)$ বর্গটির ক্ষেত্রফল $4$। তিন রকম ক্রমে ছকের মান দেখো।

::: fig চিত্র: একই চার বিন্দু, তিন রকম ক্রম; শুধু প্রথমটি ঠিক
<svg viewBox="0 0 500 190" width="480" class="anim">
<polygon points="40,130 130,130 130,40 40,40" class="fillC nostroke s1"/>
<line x1="40" y1="130" x2="130" y2="130" class="arrow sC s1"/>
<line x1="130" y1="130" x2="130" y2="40" class="arrow sC s1"/>
<line x1="130" y1="40" x2="40" y2="40" class="arrow sC s1"/>
<line x1="40" y1="40" x2="40" y2="130" class="arrow sC s1"/>
<text x="32" y="146" class="lbl" text-anchor="middle">A</text>
<text x="139" y="146" class="lbl" text-anchor="middle">B</text>
<text x="139" y="34" class="lbl" text-anchor="middle">C</text>
<text x="32" y="34" class="lbl" text-anchor="middle">D</text>
<text x="85" y="166" class="lbl b" text-anchor="middle">A → B → C → D</text>
<text x="85" y="184" class="bn b tC s2" text-anchor="middle">মান = 4</text>
<polygon points="205,130 205,40 295,40 295,130" class="fillA nostroke s3"/>
<line x1="205" y1="130" x2="205" y2="40" class="arrow sA s3"/>
<line x1="205" y1="40" x2="295" y2="40" class="arrow sA s3"/>
<line x1="295" y1="40" x2="295" y2="130" class="arrow sA s3"/>
<line x1="295" y1="130" x2="205" y2="130" class="arrow sA s3"/>
<text x="197" y="146" class="lbl" text-anchor="middle">A</text>
<text x="304" y="146" class="lbl" text-anchor="middle">B</text>
<text x="304" y="34" class="lbl" text-anchor="middle">C</text>
<text x="197" y="34" class="lbl" text-anchor="middle">D</text>
<text x="250" y="166" class="lbl b" text-anchor="middle">A → D → C → B</text>
<text x="250" y="184" class="bn b tA s4" text-anchor="middle">মান = −4</text>
<polygon points="370,130 460,40 460,130 370,40" class="fillB nostroke s5"/>
<line x1="370" y1="130" x2="460" y2="40" class="arrow sB s5"/>
<line x1="460" y1="40" x2="460" y2="130" class="arrow sB s5"/>
<line x1="460" y1="130" x2="370" y2="40" class="arrow sB s5"/>
<line x1="370" y1="40" x2="370" y2="130" class="arrow sB s5"/>
<text x="362" y="146" class="lbl" text-anchor="middle">A</text>
<text x="469" y="146" class="lbl" text-anchor="middle">B</text>
<text x="469" y="34" class="lbl" text-anchor="middle">C</text>
<text x="362" y="34" class="lbl" text-anchor="middle">D</text>
<text x="415" y="166" class="lbl b" text-anchor="middle">A → C → B → D</text>
<text x="415" y="184" class="bn b tB s6" text-anchor="middle">মান = 0</text>
</svg>
:::

তৃতীয় ক্রমে পরমমান নিলেও উত্তর ঠিক হয় না। তাই চতুর্ভুজ বা বহুভুজে আগে খসড়া এঁকে ক্রম দেখে নাও, প্রশ্নে যে ক্রমে বিন্দু লেখা আছে অন্ধভাবে তা বসিয়ো না।
:::

### পঞ্চভুজ ও যেকোনো বহুভুজ

পঞ্চভুজ $ABCDE$ তে $A$ থেকে $AC$ ও $AD$ কর্ণ টানলে তিনটি ত্রিভুজ হয়।

::: fig চিত্র: পঞ্চভুজ $=\triangle ABC$ (①) $+\ \triangle ACD$ (②) $+\ \triangle ADE$ (③)
<svg viewBox="0 0 444 310" width="460" class="anim">
<polygon points="278,238.8 348,166 250,76.4" class="fillA nostroke s7"/>
<polygon points="278,238.8 250,76.4 110,76.4" class="fillB nostroke s8"/>
<polygon points="278,238.8 110,76.4 110,222" class="fillC nostroke s9"/>
<line x1="18" y1="194" x2="426" y2="194" class="axis arrow2"/>
<line x1="194" y1="286" x2="194" y2="18" class="axis arrow2"/>
<text x="436" y="199" class="lbl" text-anchor="middle">X</text>
<text x="8" y="199" class="lbl" text-anchor="middle">X′</text>
<text x="194" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="194" y="301" class="lbl" text-anchor="middle">Y′</text>
<text x="189" y="209" class="lbl" text-anchor="end">O</text>
<line x1="278" y1="238.8" x2="348" y2="166" pathLength="1" class="draw s1 "/>
<line x1="348" y1="166" x2="250" y2="76.4" pathLength="1" class="draw s2 "/>
<line x1="250" y1="76.4" x2="110" y2="76.4" pathLength="1" class="draw s3 "/>
<line x1="110" y1="76.4" x2="110" y2="222" pathLength="1" class="draw s4 "/>
<line x1="110" y1="222" x2="278" y2="238.8" pathLength="1" class="draw s5 "/>
<circle cx="278" cy="238.8" r="3.2" class="dot s1"/>
<text x="287" y="252.8" class="lbl s1" text-anchor="start">A(x₁, y₁)</text>
<circle cx="348" cy="166" r="3.2" class="dot s2"/>
<text x="357" y="166" class="lbl s2" text-anchor="start">B(x₂, y₂)</text>
<circle cx="250" cy="76.4" r="3.2" class="dot s3"/>
<text x="257" y="67.4" class="lbl s3" text-anchor="start">C(x₃, y₃)</text>
<circle cx="110" cy="76.4" r="3.2" class="dot s4"/>
<text x="103" y="67.4" class="lbl s4" text-anchor="end">D(x₄, y₄)</text>
<circle cx="110" cy="222" r="3.2" class="dot s5"/>
<text x="101" y="236" class="lbl s5" text-anchor="end">E(x₅, y₅)</text>
<line x1="278" y1="238.8" x2="250" y2="76.4" class="dash hl s6"/>
<line x1="278" y1="238.8" x2="110" y2="76.4" class="dash hl s6"/>
<text x="292" y="165.4" class="num b tA s7" text-anchor="middle">①</text>
<text x="212.7" y="116.5" class="num b tB s8" text-anchor="middle">②</text>
<text x="138" y="173.1" class="num b tC s9" text-anchor="middle">③</text>
</svg>
:::

::: formula পঞ্চভুজক্ষেত্রের ক্ষেত্রফল
$A(x_1,y_1),\ B(x_2,y_2),\ C(x_3,y_3),\ D(x_4,y_4),\ E(x_5,y_5)$ **ঘড়ির কাঁটার বিপরীত দিকে** নেওয়া হলে
$$ABCDE\ \text{এর ক্ষেত্রফল}=\frac12\begin{vmatrix}x_1&x_2&x_3&x_4&x_5&x_1\\y_1&y_2&y_3&y_4&y_5&y_1\end{vmatrix}\ \text{বর্গ একক}$$
:::

**কেন?** প্রথম দুই ত্রিভুজ মিলে চতুর্ভুজ $ABCD$, যার সূত্র আমরা জানি। এর সঙ্গে $\triangle ADE$ যোগ করি:

$$\begin{aligned}
ABCDE&=ABCD+\triangle ADE\\
&=\tfrac12(x_1y_2+x_2y_3+x_3y_4+\cancel{x_4y_1}-x_2y_1-x_3y_2-x_4y_3-\cancel{x_1y_4})\\
&\quad+\tfrac12(\cancel{x_1y_4}+x_4y_5+x_5y_1-\cancel{x_4y_1}-x_5y_4-x_1y_5)\\
&=\tfrac12\{(x_1y_2+x_2y_3+x_3y_4+x_4y_5+x_5y_1)\\
&\qquad-(x_2y_1+x_3y_2+x_4y_3+x_5y_4+x_1y_5)\}
\end{aligned}$$

এবারও কর্ণের পদগুলো কেটে গেল, থাকল শুধু **বাহুগুলোর** পদ। একটি শীর্ষ বাড়লে ছকে একটি কলাম বাড়ে, নিয়ম একই থাকে।

::: cards শীর্ষ বাড়লে ছক কীভাবে বাড়ে
- **ত্রিভুজ**
  $1$টি ত্রিভুজ; ছকে $4$ কলাম; $3$টি ↘ ও $3$টি ↗ গুণফল
- **চতুর্ভুজ**
  $2$টি ত্রিভুজ; ছকে $5$ কলাম; $4$টি ↘ ও $4$টি ↗ গুণফল
- **পঞ্চভুজ**
  $3$টি ত্রিভুজ; ছকে $6$ কলাম; $5$টি ↘ ও $5$টি ↗ গুণফল
- **$n$ বাহুর বহুভুজ**
  $n-2$টি ত্রিভুজ; ছকে $n+1$ কলাম; $n$টি ↘ ও $n$টি ↗ গুণফল
:::

::: formula যেকোনো বহুভুজের ক্ষেত্রফল
$n$ টি শীর্ষ $(x_1,y_1),\ (x_2,y_2),\ \ldots,\ (x_n,y_n)$ কিনারা ধরে ঘড়ির কাঁটার বিপরীত দিকে নেওয়া হলে (বাহুগুলো পরস্পরকে কাটে না)
$$\text{ক্ষেত্রফল}=\frac12\begin{vmatrix}x_1&x_2&x_3&\cdots&x_n&x_1\\y_1&y_2&y_3&\cdots&y_n&y_1\end{vmatrix}\ \text{বর্গ একক}$$
:::

::: example পঞ্চভুজের ক্ষেত্রফল
$A(2,-2),\ B(4,1),\ C(1,4),\ D(-3,3),\ E(-3,-1)$ শীর্ষবিশিষ্ট পঞ্চভুজের ক্ষেত্রফল নির্ণয় করো।

::: sol
::: fig চিত্র: পঞ্চভুজ $ABCDE$, শীর্ষগুলো ঘড়ির কাঁটার বিপরীত দিকে
<svg viewBox="0 0 404 314" width="380" class="anim">
<polygon points="282,250 346,154 250,58 122,90 122,218" class="fillC nostroke s6"/>
<path d="M26 26V282M58 26V282M90 26V282M122 26V282M154 26V282M186 26V282M218 26V282M250 26V282M282 26V282M314 26V282M346 26V282M378 26V282M26 282H378M26 250H378M26 218H378M26 186H378M26 154H378M26 122H378M26 90H378M26 58H378M26 26H378" class="grid"/>
<line x1="18" y1="186" x2="386" y2="186" class="axis arrow2"/>
<line x1="218" y1="290" x2="218" y2="18" class="axis arrow2"/>
<text x="396" y="191" class="lbl" text-anchor="middle">X</text>
<text x="8" y="191" class="lbl" text-anchor="middle">X′</text>
<text x="218" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="218" y="305" class="lbl" text-anchor="middle">Y′</text>
<text x="154" y="199" class="num small" text-anchor="middle">−2</text>
<text x="186" y="199" class="num small" text-anchor="middle">−1</text>
<text x="250" y="199" class="num small" text-anchor="middle">1</text>
<text x="282" y="199" class="num small" text-anchor="middle">2</text>
<text x="346" y="199" class="num small" text-anchor="middle">4</text>
<text x="213" y="158" class="num small" text-anchor="end">1</text>
<text x="213" y="126" class="num small" text-anchor="end">2</text>
<text x="213" y="94" class="num small" text-anchor="end">3</text>
<text x="213" y="222" class="num small" text-anchor="end">−1</text>
<text x="213" y="254" class="num small" text-anchor="end">−2</text>
<text x="213" y="200" class="lbl" text-anchor="end">O</text>
<line x1="282" y1="250" x2="346" y2="154" pathLength="1" class="draw s1 arrow"/>
<line x1="346" y1="154" x2="250" y2="58" pathLength="1" class="draw s2 arrow"/>
<line x1="250" y1="58" x2="122" y2="90" pathLength="1" class="draw s3 arrow"/>
<line x1="122" y1="90" x2="122" y2="218" pathLength="1" class="draw s4 arrow"/>
<line x1="122" y1="218" x2="282" y2="250" pathLength="1" class="draw s5 arrow"/>
<circle cx="282" cy="250" r="3.2" class="dot s1"/>
<text x="284" y="268" class="num b  s1" text-anchor="start">A(2, −2)</text>
<circle cx="346" cy="154" r="3.2" class="dot s2"/>
<text x="353" y="152" class="num b  s2" text-anchor="start">B(4, 1)</text>
<circle cx="250" cy="58" r="3.2" class="dot s3"/>
<text x="257" y="51" class="num b  s3" text-anchor="start">C(1, 4)</text>
<circle cx="122" cy="90" r="3.2" class="dot s4"/>
<text x="115" y="85" class="num b  s4" text-anchor="end">D(−3, 3)</text>
<circle cx="122" cy="218" r="3.2" class="dot s5"/>
<text x="114" y="223" class="num b  s5" text-anchor="end">E(−3, −1)</text>
</svg>
:::

$$ABCDE=\frac12\begin{vmatrix}2&4&1&-3&-3&2\\-2&1&4&3&-1&-2\end{vmatrix}$$

| পাশাপাশি দুই কলাম | ↘ গুণফল | ↗ গুণফল |
|---|---|---|
| $A,\ B$ | $2\cdot1=2$ | $4\cdot(-2)=-8$ |
| $B,\ C$ | $4\cdot4=16$ | $1\cdot1=1$ |
| $C,\ D$ | $1\cdot3=3$ | $(-3)\cdot4=-12$ |
| $D,\ E$ | $(-3)(-1)=3$ | $(-3)\cdot3=-9$ |
| $E,\ A$ | $(-3)(-2)=6$ | $2\cdot(-1)=-2$ |
| **যোগফল** | $30$ | $-30$ |

$$ABCDE=\frac12\{30-(-30)\}=\frac12\times60=30\ \text{বর্গ একক}$$

**যাচাই:** $\triangle ABC=\dfrac{15}{2},\ \triangle ACD=\dfrac{25}{2},\ \triangle ADE=10$; যোগফল $\dfrac{15}{2}+\dfrac{25}{2}+10=30$।

**উত্তর:** $30$ বর্গ একক
:::
:::

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২৫৫)
চতুর্ভুজক্ষেত্রের ক্ষেত্রফল নির্ণয়ের পদ্ধতির সাহায্যে ষড়ভুজক্ষেত্রের ক্ষেত্রফল নির্ণয়ের সূত্র প্রতিপাদন করো।

::: sol
**ধরি,** ষড়ভুজ $ABCDEF$ এর শীর্ষগুলো $A(x_1,y_1),\ B(x_2,y_2),\ C(x_3,y_3),\ D(x_4,y_4),\ E(x_5,y_5),\ F(x_6,y_6)$ এবং এরা ঘড়ির কাঁটার বিপরীত দিকে সাজানো।

**অঙ্কন:** $A,\ C$; $A,\ D$ ও $A,\ E$ যোগ করি। ষড়ভুজটি চারটি ত্রিভুজে ভাগ হলো।

::: fig চিত্র: ষড়ভুজ $=\triangle ABC$ (①) $+\ \triangle ACD$ (②) $+\ \triangle ADE$ (③) $+\ \triangle AEF$ (④)
<svg viewBox="0 0 472 310" width="480" class="anim">
<polygon points="292,250 376,171.6 339.6,87.6" class="fillA nostroke s8"/>
<polygon points="292,250 339.6,87.6 199.6,65.2" class="fillB nostroke s9"/>
<polygon points="292,250 199.6,65.2 110,132.4" class="fillC nostroke s10"/>
<polygon points="292,250 110,132.4 152,233.2" class="fillD nostroke s11"/>
<line x1="18" y1="194" x2="454" y2="194" class="axis arrow2"/>
<line x1="222" y1="286" x2="222" y2="18" class="axis arrow2"/>
<text x="464" y="199" class="lbl" text-anchor="middle">X</text>
<text x="8" y="199" class="lbl" text-anchor="middle">X′</text>
<text x="222" y="13" class="lbl" text-anchor="middle">Y</text>
<text x="222" y="301" class="lbl" text-anchor="middle">Y′</text>
<text x="227" y="189" class="lbl" text-anchor="start">O</text>
<line x1="292" y1="250" x2="376" y2="171.6" pathLength="1" class="draw s1 "/>
<line x1="376" y1="171.6" x2="339.6" y2="87.6" pathLength="1" class="draw s2 "/>
<line x1="339.6" y1="87.6" x2="199.6" y2="65.2" pathLength="1" class="draw s3 "/>
<line x1="199.6" y1="65.2" x2="110" y2="132.4" pathLength="1" class="draw s4 "/>
<line x1="110" y1="132.4" x2="152" y2="233.2" pathLength="1" class="draw s5 "/>
<line x1="152" y1="233.2" x2="292" y2="250" pathLength="1" class="draw s6 "/>
<circle cx="292" cy="250" r="3.2" class="dot s1"/>
<text x="301" y="264" class="lbl s1" text-anchor="start">A(x₁, y₁)</text>
<circle cx="376" cy="171.6" r="3.2" class="dot s2"/>
<text x="385" y="171.6" class="lbl s2" text-anchor="start">B(x₂, y₂)</text>
<circle cx="339.6" cy="87.6" r="3.2" class="dot s3"/>
<text x="346.6" y="78.6" class="lbl s3" text-anchor="start">C(x₃, y₃)</text>
<circle cx="199.6" cy="65.2" r="3.2" class="dot s4"/>
<text x="191.6" y="58.2" class="lbl s4" text-anchor="end">D(x₄, y₄)</text>
<circle cx="110" cy="132.4" r="3.2" class="dot s5"/>
<text x="103" y="123.4" class="lbl s5" text-anchor="end">E(x₅, y₅)</text>
<circle cx="152" cy="233.2" r="3.2" class="dot s6"/>
<text x="143" y="247.2" class="lbl s6" text-anchor="end">F(x₆, y₆)</text>
<line x1="292" y1="250" x2="339.6" y2="87.6" class="dash hl s7"/>
<line x1="292" y1="250" x2="199.6" y2="65.2" class="dash hl s7"/>
<line x1="292" y1="250" x2="110" y2="132.4" class="dash hl s7"/>
<text x="339.9" y="174.7" class="num b tA s8" text-anchor="middle">①</text>
<text x="277.1" y="128.3" class="num b tB s9" text-anchor="middle">②</text>
<text x="194.5" y="143.2" class="num b tC s10" text-anchor="middle">③</text>
<text x="172.7" y="217.2" class="num b tD s11" text-anchor="middle">④</text>
</svg>
:::

**প্রতিপাদন:** ত্রিভুজের সূত্র থেকে প্রতিটি ক্ষেত্রফলের **দ্বিগুণ** লিখি:

$$\begin{aligned}
2\,\triangle ABC&=x_1y_2+x_2y_3+\cancel{x_3y_1}-x_2y_1-x_3y_2-\cancel{x_1y_3}\\
2\,\triangle ACD&=\cancel{x_1y_3}+x_3y_4+\cancel{x_4y_1}-\cancel{x_3y_1}-x_4y_3-\cancel{x_1y_4}\\
2\,\triangle ADE&=\cancel{x_1y_4}+x_4y_5+\cancel{x_5y_1}-\cancel{x_4y_1}-x_5y_4-\cancel{x_1y_5}\\
2\,\triangle AEF&=\cancel{x_1y_5}+x_5y_6+x_6y_1-\cancel{x_5y_1}-x_6y_5-x_1y_6
\end{aligned}$$

যোগ করলে $AC,\ AD,\ AE$ কর্ণের পদগুলো জোড়ায় জোড়ায় কেটে যায়। তাই

$$\begin{aligned}
ABCDEF&=\tfrac12\{(x_1y_2+x_2y_3+x_3y_4+x_4y_5+x_5y_6+x_6y_1)\\
&\qquad-(x_2y_1+x_3y_2+x_4y_3+x_5y_4+x_6y_5+x_1y_6)\}
\end{aligned}$$

$$\therefore\ ABCDEF=\frac12\begin{vmatrix}x_1&x_2&x_3&x_4&x_5&x_6&x_1\\y_1&y_2&y_3&y_4&y_5&y_6&y_1\end{vmatrix}\ \text{বর্গ একক}$$

**(প্রতিপাদিত)**

**সংখ্যা দিয়ে পরীক্ষা:** $(0,0),\ (2,0),\ (3,1),\ (2,2),\ (0,2),\ (-1,1)$ ষড়ভুজটির মাঝখানে $2\times2$ মাপের বর্গ (ক্ষেত্রফল $4$), আর দুই পাশে দুটি ত্রিভুজ, প্রতিটির ক্ষেত্রফল $\dfrac12\cdot2\cdot1=1$। মোট $6$। সূত্র থেকে
$$\begin{aligned}
\frac12\begin{vmatrix}0&2&3&2&0&-1&0\\0&0&1&2&2&1&0\end{vmatrix}
&=\frac12\{(0+2+6+4+0+0)-(0+0+2+0-2+0)\}\\
&=\frac12(12-0)=6
\end{aligned}$$
:::
:::

::: concept বহুভুজের কোনো কোণ ভিতরে ঢোকানো থাকলে?
$A(0,0),\ B(4,0),\ C(1,1),\ D(0,4)$ চতুর্ভুজে $C$ কোণটি ভিতরের দিকে ঢোকানো। কর্ণ $BD$ টানলে সেটি চতুর্ভুজের বাইরে পড়ে। তখন $\triangle ABD=8$ থেকে বাইরের $\triangle BCD=4$ বাদ দিতে হয়, ক্ষেত্রফল $8-4=4$।

সূত্র এই বিয়োগ নিজেই করে নেয়, কারণ $B\to C\to D$ ক্রমটি ঘড়ির কাঁটার দিকে, তাই তার মান ঋণাত্মক:
$$\frac12\begin{vmatrix}0&4&1&0&0\\0&0&1&4&0\end{vmatrix}=\frac12\{(0+4+4+0)-(0+0+0+0)\}=4$$
তাই এমন বহুভুজেও আলাদা কিছু ভাবতে হয় না; শুধু কিনারা ধরে ঠিক ক্রমে শীর্ষ নিলেই হলো।
:::
