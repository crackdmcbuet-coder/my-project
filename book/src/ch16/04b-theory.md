### উদাহরণ

::: example উদাহরণ ১৫
একটি সুষম পঞ্চভুজের প্রতি বাহুর দৈর্ঘ্য $4$ সেমি। এর ক্ষেত্রফল নির্ণয় করো।

::: sol
বাহুর দৈর্ঘ্য দেওয়া আছে, তাই সূত্র ১। এখানে $n=5$, $a=4$ সেমি।

::: fig চিত্র: সুষম পঞ্চভুজ $ABCDE$, $5$টি সর্বসম ত্রিভুজে বিভক্ত
<svg viewBox="0 0 260 230" width="240" class="anim">
<polygon points="77.1,197.8 182.9,197.8 130,125" class="fillB s3"/>
<polygon points="77.1,197.8 182.9,197.8 215.6,97.2 130.0,35.0 44.4,97.2" pathLength="1" class="draw s1"/>
<line x1="130" y1="125" x2="77.1" y2="197.8" class="aux s2"/>
<line x1="130" y1="125" x2="182.9" y2="197.8" class="aux s2"/>
<line x1="130" y1="125" x2="215.6" y2="97.2" class="aux s2"/>
<line x1="130" y1="125" x2="130.0" y2="35.0" class="aux s2"/>
<line x1="130" y1="125" x2="44.4" y2="97.2" class="aux s2"/>
<circle cx="130" cy="125" r="2.5" class="dot s2"/>
<text x="68.9" y="214.1" class="lbl s1" text-anchor="middle">A</text>
<text x="191.1" y="214.1" class="lbl s1" text-anchor="middle">B</text>
<text x="228.9" y="97.9" class="lbl s1" text-anchor="middle">C</text>
<text x="130.0" y="26.0" class="lbl s1" text-anchor="middle">D</text>
<text x="31.1" y="97.9" class="lbl s1" text-anchor="middle">E</text>
<text x="142.0" y="116.0" class="lbl s2" text-anchor="start">O</text>
<text x="130.0" y="216.8" class="bn s3" text-anchor="middle">4 সেমি</text>
</svg>
:::

$$\begin{aligned}
\text{ক্ষেত্রফল} &= \frac{na^2}{4}\cot\frac{180^\circ}{n} \\
&= \frac{5\times4^2}{4}\cot\frac{180^\circ}{5} \\
&= 20\cot36^\circ \\
&= 20\times1.37638 \quad(\text{ক্যালকুলেটরের সাহায্যে}) \\
&= 27.528 \quad(\text{প্রায়})
\end{aligned}$$

**উত্তর:** $27.528$ বর্গ সেমি (প্রায়)
:::
:::

::: warn আগেভাগে আসন্ন মান নিয়ো না
পাঠ্যবইয়ে $\cot36^\circ$ এর মান $1.376$ লেখা, কিন্তু $20\times1.376=27.52$, $27.528$ নয়। $27.528$ আসে ক্যালকুলেটরের পুরো মান $1.37638\ldots$ দিয়ে গুণ করলে। তাই মাঝপথে না কেটে শেষ ধাপে আসন্ন মান নাও।
:::

::: example উদাহরণ ১৬
একটি সুষম ষড়ভুজের কেন্দ্র থেকে কৌণিক বিন্দুর দূরত্ব $4$ মিটার। এর ক্ষেত্রফল নির্ণয় করো।

::: sol
ধরি, $ABCDEF$ সুষম ষড়ভুজের কেন্দ্র $O$। $O$ থেকে শীর্ষবিন্দুগুলো যোগ করলে $6$টি সর্বসম ত্রিভুজ হয়।

::: fig চিত্র: সুষম ষড়ভুজ $ABCDEF$, যেখানে $OC=OD=4$ মিটার
<svg viewBox="0 0 260 235" width="240" class="anim">
<polygon points="222.0,125.0 176.0,45.3 130,125" class="fillB s3"/>
<polygon points="84.0,204.7 176.0,204.7 222.0,125.0 176.0,45.3 84.0,45.3 38.0,125.0" pathLength="1" class="draw s1"/>
<line x1="130" y1="125" x2="84.0" y2="204.7" class="aux s2"/>
<line x1="130" y1="125" x2="176.0" y2="204.7" class="aux s2"/>
<line x1="130" y1="125" x2="222.0" y2="125.0" class="aux s2"/>
<line x1="130" y1="125" x2="176.0" y2="45.3" class="aux s2"/>
<line x1="130" y1="125" x2="84.0" y2="45.3" class="aux s2"/>
<line x1="130" y1="125" x2="38.0" y2="125.0" class="aux s2"/>
<circle cx="130" cy="125" r="2.5" class="dot s2"/>
<text x="77.0" y="221.8" class="lbl s1" text-anchor="middle">A</text>
<text x="183.0" y="221.8" class="lbl s1" text-anchor="middle">B</text>
<text x="236.0" y="130.0" class="lbl s1" text-anchor="middle">C</text>
<text x="183.0" y="38.2" class="lbl s1" text-anchor="middle">D</text>
<text x="77.0" y="38.2" class="lbl s1" text-anchor="middle">E</text>
<text x="24.0" y="130.0" class="lbl s1" text-anchor="middle">F</text>
<path d="M 150.0 125.0 A 20 20 0 0 0 140.0 107.7" class="arc s3"/>
<text x="162.0" y="111.5" class="num tB s3" text-anchor="middle">60°</text>
<text x="111.0" y="119.0" class="lbl s2" text-anchor="middle">O</text>
<text x="180.0" y="142.0" class="bn s3" text-anchor="middle">4 মি</text>
</svg>
:::

$$\angle COD=\frac{360^\circ}{6}=60^\circ,\qquad OC=OD=4 \text{ মিটার}$$

$$\begin{aligned}
\triangle COD \text{ এর ক্ষেত্রফল} &= \frac12\cdot OC\cdot OD\cdot\sin60^\circ \\
&= \frac12\times4\times4\times\frac{\sqrt3}{2} \\
&= 4\sqrt3
\end{aligned}$$

$\therefore$ ষড়ভুজের ক্ষেত্রফল $=6\times4\sqrt3=24\sqrt3$ বর্গমিটার $\approx41.57$ বর্গমিটার।

**যাচাই:** ষড়ভুজে $a=r=4$, তাই সূত্র ১ থেকেও $\dfrac{3\sqrt3}{2}\times4^2=24\sqrt3$।

**উত্তর:** $24\sqrt3$ বর্গমিটার
:::
:::

::: example বাড়তি উদাহরণ: ক্ষেত্রফল থেকে বাহু
একটি সুষম ষড়ভুজের ক্ষেত্রফল $150\sqrt3$ বর্গ সেমি। এর পরিসীমা নির্ণয় করো।

::: sol
ধরি, প্রতি বাহুর দৈর্ঘ্য $a$ সেমি। এখানে $n=6$।

$$\begin{aligned}
\frac{6a^2}{4}\cot30^\circ &= 150\sqrt3 \\
\frac{3a^2}{2}\times\sqrt3 &= 150\sqrt3 \\
\frac{3a^2}{2} &= 150 \\
a^2 &= 100 \\
a &= 10 \qquad[\because a>0]
\end{aligned}$$

পরিসীমা $=6\times10=60$ সেমি।

**উত্তর:** $60$ সেমি
:::
:::

### যৌগিক ক্ষেত্র: আয়ত ও সমদ্বিবাহু ত্রিভুজ

এ অংশের শেষ উদাহরণে বহুভুজটি সুষম নয়। কৌশল কিন্তু একই: চেনা টুকরোয় ভাগ করো, প্রতিটির ক্ষেত্রফল বের করো, তারপর যোগ করো।

::: example উদাহরণ ১৭
চিত্রে $ABCD$ আয়তক্ষেত্রের $AB=14$ সেমি, $BC=50$ সেমি। $AD$ বাহুর উপর $ADE$ সমদ্বিবাহু ত্রিভুজ, যেখানে $AD=AE$ এবং $\angle DAE=73.74^\circ$।

(ক) আয়তক্ষেত্রটির কর্ণের দৈর্ঘ্য নির্ণয় করো।

(খ) সম্পূর্ণ ক্ষেত্রটির ক্ষেত্রফল পূর্ণসংখ্যায় নির্ণয় করো।

(গ) সমদ্বিবাহু ত্রিভুজটির গ্রহণযোগ্য পরিসীমা নির্ণয় করো।

::: fig চিত্র: আয়ত $ABCD$ ও সমদ্বিবাহু ত্রিভুজ $ADE$ (মাপ সেমিতে; মাপ অনুযায়ী আঁকা)
<svg viewBox="0 0 320 310" width="290" class="anim">
<polygon points="60,225 60,281 260,281 260,225" class="fillA s1"/>
<polygon points="60,225 260,225 116,33" class="fillB s2"/>
<line x1="92.1" y1="132.8" x2="82.5" y2="130.0" class="thin s2"/>
<line x1="93.5" y1="128.0" x2="83.9" y2="125.2" class="thin s2"/>
<line x1="157.5" y1="230.0" x2="157.5" y2="220.0" class="thin s2"/>
<line x1="162.5" y1="230.0" x2="162.5" y2="220.0" class="thin s2"/>
<line x1="157.5" y1="286.0" x2="157.5" y2="276.0" class="thin s1"/>
<line x1="162.5" y1="286.0" x2="162.5" y2="276.0" class="thin s1"/>
<line x1="55.0" y1="253.0" x2="65.0" y2="253.0" class="thin s1"/>
<line x1="255.0" y1="253.0" x2="265.0" y2="253.0" class="thin s1"/>
<path d="M 86.0 225.0 A 26 26 0 0 0 67.3 200.0" class="arc s3"/>
<text x="94.0" y="207.0" class="num tB s3" text-anchor="start">73.74°</text>
<line x1="60" y1="225" x2="260" y2="281" class="dash aux s4"/>
<text x="47.0" y="229.0" class="lbl s1" text-anchor="middle">A</text>
<text x="273.0" y="229.0" class="lbl s1" text-anchor="middle">D</text>
<text x="47.0" y="290.0" class="lbl s1" text-anchor="middle">B</text>
<text x="273.0" y="290.0" class="lbl s1" text-anchor="middle">C</text>
<text x="116.0" y="24.0" class="lbl s2" text-anchor="middle">E</text>
<text x="48.0" y="258.0" class="num s1" text-anchor="end">14</text>
<text x="160.0" y="301.0" class="num s1" text-anchor="middle">50</text>
<text x="78.0" y="125.0" class="num s2" text-anchor="end">50</text>
</svg>
:::

::: sol
**(ক)** কর্ণ $AC$ সমকোণী $\triangle ABC$-এর অতিভুজ। পিথাগোরাসের উপপাদ্য থেকে

$$AC=\sqrt{50^2+14^2}=\sqrt{2500+196}=\sqrt{2696}\approx51.92 \text{ সেমি}$$

**(খ)** আয়তক্ষেত্র $ABCD$-এর ক্ষেত্রফল $=50\times14=700$ বর্গ সেমি।

আয়তের বিপরীত বাহু সমান, তাই $AD=BC=50$ সেমি এবং $AE=AD=50$ সেমি। অতএব

$$\begin{aligned}
\triangle ADE \text{ এর ক্ষেত্রফল} &= \frac12\cdot AD\cdot AE\cdot\sin\angle DAE \\
&= \frac12\times50\times50\times\sin73.74^\circ \\
&= 1250\times0.960001 \\
&\approx 1200
\end{aligned}$$

$\therefore$ সম্পূর্ণ ক্ষেত্রফল $=700+1200=1900$ বর্গ সেমি।

**(গ)** ধরি, $AD=AE=a=50$ সেমি এবং ভূমি $DE=b$ সেমি। সমদ্বিবাহু ত্রিভুজের ক্ষেত্রফলের সূত্র থেকে

$$\begin{aligned}
\frac b4\sqrt{4a^2-b^2} &= 1200 \\
b\sqrt{4\times50^2-b^2} &= 4800 \\
b^2(10000-b^2) &= 23040000 \qquad[\text{বর্গ করে}] \\
b^4-10000b^2+23040000 &= 0 \\
b^4-6400b^2-3600b^2+23040000 &= 0 \\
b^2(b^2-6400)-3600(b^2-6400) &= 0 \\
(b^2-6400)(b^2-3600) &= 0
\end{aligned}$$

$\therefore b^2=6400$ অথবা $b^2=3600$। দৈর্ঘ্য ধনাত্মক, তাই $b=80$ অথবা $b=60$।

(পাঠ্যবইয়ের একটি ধাপে $2304000$ ছাপা আছে; সেটি মুদ্রণ-ত্রুটি, সঠিক সংখ্যা $23040000$।)

এবার দেখতে হবে, কোনটি প্রদত্ত কোণ $73.74^\circ$ এর সাথে মেলে। $AD=AE$ বলে $\angle ADE=\angle AED$, এবং এ দুটি কোণ সূক্ষ্মকোণ।

$b=80$ হলে:

$$\begin{aligned}
\frac12\times50\times80\times\sin\angle ADE &= 1200 \\
\sin\angle ADE &= 0.6 \\
\angle ADE &\approx 36.87^\circ
\end{aligned}$$

তিন কোণের সমষ্টি $=73.74^\circ+36.87^\circ+36.87^\circ=147.48^\circ\neq180^\circ$। তাই $b=80$ গ্রহণযোগ্য নয়।

$b=60$ হলে:

$$\begin{aligned}
\frac12\times50\times60\times\sin\angle ADE &= 1200 \\
\sin\angle ADE &= 0.8 \\
\angle ADE &\approx 53.13^\circ
\end{aligned}$$

তিন কোণের সমষ্টি $=73.74^\circ+53.13^\circ+53.13^\circ=180^\circ$। তাই $b=60$ গ্রহণযোগ্য।

$\therefore$ পরিসীমা $=50+50+60=160$ সেমি।

**উত্তর:** (ক) $51.92$ সেমি (প্রায়)  (খ) $1900$ বর্গ সেমি  (গ) $160$ সেমি
:::
:::

::: concept দুটি মান এল কেন
$\sin73.74^\circ=\sin(180^\circ-73.74^\circ)=\sin106.26^\circ$। তাই $50$, $50$ বাহুর মাঝের কোণ $73.74^\circ$ হোক বা $106.26^\circ$ হোক, ক্ষেত্রফল একই, $1200$ (নিচের চিত্রে দুটিতেই $AD=50$ এবং $E$ থেকে $AD$-এর লম্ব দূরত্ব $48$)। শুধু ক্ষেত্রফল দিয়ে সমীকরণ গড়লে দুটি ত্রিভুজই ধরা পড়ে: প্রথমটির $DE=60$, দ্বিতীয়টির $DE=80$। প্রদত্ত কোণটি ব্যবহার করে সঠিকটি বেছে নিতে হয়।
:::

::: fig চিত্র: একই ক্ষেত্রফলের দুই ত্রিভুজ; প্রশ্নের কোণের সাথে মেলে শুধু প্রথমটি
<svg viewBox="0 0 520 240" width="480" class="anim">
<polygon points="40,190 190,190 82.0,46.0" class="fillC s1"/>
<line x1="82.0" y1="46.0" x2="82.0" y2="190" class="dash aux s3"/>
<path d="M82 181 h9 v9" class="thin s3"/>
<text x="88.0" y="125.0" class="num tA s3" text-anchor="start">48</text>
<path d="M 58.0 190.0 A 18 18 0 0 0 45.0 172.7" class="arc s1"/>
<text x="87.0" y="175.0" class="num tB s1" text-anchor="start">73.74°</text>
<text x="38.0" y="206.0" class="lbl s1" text-anchor="middle">A</text>
<text x="194.0" y="206.0" class="lbl s1" text-anchor="middle">D</text>
<text x="82.0" y="37.0" class="lbl s1" text-anchor="middle">E</text>
<text x="115.0" y="206.0" class="num s1" text-anchor="middle">50</text>
<text x="138.0" y="105.0" class="num s1" text-anchor="start">DE = 60</text>
<text x="115.0" y="228.0" class="bn tC s1" text-anchor="middle">কোণের সমষ্টি 180°, মেলে</text>
<polygon points="330,190 480,190 288.0,46.0" class="fillB s2"/>
<line x1="288.0" y1="46.0" x2="288.0" y2="190" class="dash aux s3"/>
<line x1="288.0" y1="190" x2="330" y2="190" class="dash thin s3"/>
<path d="M288 181 h9 v9" class="thin s3"/>
<text x="281.0" y="125.0" class="num tA s3" text-anchor="end">48</text>
<path d="M 348.0 190.0 A 18 18 0 0 0 325.0 172.7" class="arc s2"/>
<text x="350.0" y="175.0" class="num tB s2" text-anchor="start">106.26°</text>
<text x="336.0" y="206.0" class="lbl s2" text-anchor="middle">A</text>
<text x="484.0" y="206.0" class="lbl s2" text-anchor="middle">D</text>
<text x="288.0" y="37.0" class="lbl s2" text-anchor="middle">E</text>
<text x="405.0" y="206.0" class="num s2" text-anchor="middle">50</text>
<text x="396.0" y="98.0" class="num s2" text-anchor="start">DE = 80</text>
<text x="405.0" y="228.0" class="bn tB s2" text-anchor="middle">প্রদত্ত কোণের সাথে মেলে না</text>
</svg>
:::

::: tip (গ)-এর উত্তর দ্রুত যাচাই
$A$ থেকে $DE$-এর উপর লম্ব আঁকলে তা $\angle DAE$ ও $DE$ উভয়কে সমদ্বিখণ্ডিত করে। তাই
$$DE=2\times50\times\sin\frac{73.74^\circ}{2}=100\sin36.87^\circ\approx60 \text{ সেমি}$$
এভাবে একটিই মান আসে, বাদ দেওয়ার ঝামেলা থাকে না।
:::
