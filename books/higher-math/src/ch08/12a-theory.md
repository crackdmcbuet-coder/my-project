## ৮.৮ বড়ো কোণের অনুপাত ও সাধারণ পদ্ধতি

আগের অনুচ্ছেদে $-\theta$, $\dfrac{\pi}{2}\pm\theta$ ও $\pi\pm\theta$ কোণের অনুপাতকে $\theta$ এর অনুপাতে বদলেছ। এবার বাকি এক চক্কর শেষ করব: $\dfrac{3\pi}{2}\pm\theta$ এবং $2\pi\pm\theta$। তারপর এমন একটি নিয়ম শিখব, যা দিয়ে $\dfrac{19\pi}{3}$ বা $-\dfrac{17\pi}{2}$ এর মতো যেকোনো বড়ো কোণও সামলানো যায়।

::: concept নতুন কিছু মুখস্থ নয়, দুই ধাপে হাঁটা
ধরো, কোনো বাড়ির সরাসরি ঠিকানা জানো না, কিন্তু চেনা মোড় থেকে পথ জানো। তাহলে আগে মোড়ে যাও, তারপর বাকিটুকু হাঁটো। কোণের বেলাতেও তাই: $\dfrac{3\pi}{2}-\theta$ অচেনা হলেও $\pi+\left(\dfrac{\pi}{2}-\theta\right)$ লিখলে দুটি অংশই চেনা।

সংখ্যা দিয়ে দেখো: $240^\circ=180^\circ+60^\circ$ এবং $60^\circ=90^\circ-30^\circ$। তাই $\sin 240^\circ=-\sin 60^\circ=-\cos 30^\circ$।
:::

### $\left(\dfrac{3\pi}{2}-\theta\right)$ কোণের অনুপাত

$0<\theta<\dfrac{\pi}{2}$ হলে $\dfrac{3\pi}{2}-\theta$ কোণটি তৃতীয় চতুর্ভাগে থাকে। প্রথমে $\pi+\alpha$ এর সূত্র, পরে $\dfrac{\pi}{2}-\theta$ এর সূত্র বসাও:

$$\begin{aligned}
\sin\left(\frac{3\pi}{2}-\theta\right) &= \sin\left\{\pi+\left(\frac{\pi}{2}-\theta\right)\right\} = -\sin\left(\frac{\pi}{2}-\theta\right) = -\cos\theta \\[9pt]
\cos\left(\frac{3\pi}{2}-\theta\right) &= \cos\left\{\pi+\left(\frac{\pi}{2}-\theta\right)\right\} = -\cos\left(\frac{\pi}{2}-\theta\right) = -\sin\theta \\[9pt]
\tan\left(\frac{3\pi}{2}-\theta\right) &= \tan\left\{\pi+\left(\frac{\pi}{2}-\theta\right)\right\} = \tan\left(\frac{\pi}{2}-\theta\right) = \cot\theta
\end{aligned}$$

বাকি তিনটি এগুলোর গুণাত্মক বিপরীত; যেমন $\cosec\left(\dfrac{3\pi}{2}-\theta\right)=\dfrac{1}{-\cos\theta}=-\sec\theta$।

::: formula $\left(\dfrac{3\pi}{2}-\theta\right)$ কোণের অনুপাত
$$\begin{aligned}
\sin\left(\tfrac{3\pi}{2}-\theta\right)&=-\cos\theta &\qquad \cosec\left(\tfrac{3\pi}{2}-\theta\right)&=-\sec\theta \\
\cos\left(\tfrac{3\pi}{2}-\theta\right)&=-\sin\theta &\qquad \sec\left(\tfrac{3\pi}{2}-\theta\right)&=-\cosec\theta \\
\tan\left(\tfrac{3\pi}{2}-\theta\right)&=\cot\theta &\qquad \cot\left(\tfrac{3\pi}{2}-\theta\right)&=\tan\theta
\end{aligned}$$
সূত্রগুলো শুধু সূক্ষ্মকোণ নয়, যেকোনো $\theta$ এর জন্য সত্য (যেখানে অনুপাতগুলো সংজ্ঞায়িত)।
:::

ছবিতেও একই ফল মেলে। $OP=OQ=r$ নিয়ে $P$ থেকে $x$-অক্ষে এবং $Q$ থেকে $y$-অক্ষে লম্ব টানো। $\triangle OPM$ ও $\triangle OQN$ এ অতিভুজ সমান এবং $O$ বিন্দুর কোণ দুটিই $\theta$, তাই ত্রিভুজ দুটি সর্বসম: $ON=OM=x$ এবং $QN=PM=y$। অতএব $Q$ এর স্থানাঙ্ক $(-y,-x)$, আর $\sin\left(\dfrac{3\pi}{2}-\theta\right)=\dfrac{-x}{r}=-\cos\theta$।

::: fig চিত্র: $\dfrac{3\pi}{2}-\theta$ কোণে $x$ ও $y$ জায়গা বদলায়, দুটিই ঋণাত্মক হয়
<svg viewBox="0 0 380 330" width="350" class="anim">
<line x1="40.0" y1="165.0" x2="340.0" y2="165.0" class="axis arrow2"/>
<line x1="190.0" y1="305.0" x2="190.0" y2="25.0" class="axis arrow2"/>
<text x="349.0" y="170.0" class="lbl" text-anchor="middle">x</text>
<text x="190.0" y="18.0" class="lbl" text-anchor="middle">y</text>
<polygon points="190,165 287.0,109.0 287.0,165" class="fillA s1"/>
<polygon points="190,165 134.0,262.0 190,262.0" class="fillB s4"/>
<line x1="190.0" y1="165.0" x2="287.0" y2="109.0" pathLength="1" class="draw s1 thick sA"/>
<circle cx="287.0" cy="109.0" r="2.8" class="dot s1"/>
<text x="295.0" y="103.0" class="lbl tA s1" text-anchor="start">P(x, y)</text>
<text x="289.0" y="182.0" class="lbl s1" text-anchor="middle">M</text>
<line x1="278.0" y1="165.0" x2="278.0" y2="156.0" class="thin s1"/>
<line x1="278.0" y1="156.0" x2="287.0" y2="156.0" class="thin s1"/>
<path d="M 236.0 165.0 L 235.9 162.0 L 235.6 159.0 L 235.1 156.0 L 234.4 153.1 L 233.6 150.2 L 232.5 147.4 L 231.3 144.7 L 229.8 142.0" pathLength="1" class="draw arc s1"/>
<text x="248.0" y="154.5" class="lbl s1" text-anchor="middle">θ</text>
<text x="240.0" y="181.0" class="lbl tA s1" text-anchor="middle">x</text>
<text x="298.0" y="141.0" class="lbl tA s1" text-anchor="middle">y</text>
<path d="M 214.0 165.0 L 213.9 162.5 L 213.5 160.0 L 212.8 157.6 L 211.9 155.2 L 210.8 153.0 L 209.4 150.9 L 207.8 148.9 L 206.1 147.2 L 204.1 145.6 L 202.0 144.2 L 199.8 143.1 L 197.4 142.2 L 195.0 141.5 L 192.5 141.1 L 190.0 141.0 L 187.5 141.1 L 185.0 141.5 L 182.6 142.2 L 180.2 143.1 L 178.0 144.2 L 175.9 145.6 L 173.9 147.2 L 172.2 148.9 L 170.6 150.9 L 169.2 153.0 L 168.1 155.2 L 167.2 157.6 L 166.5 160.0 L 166.1 162.5 L 166.0 165.0 L 166.1 167.5 L 166.5 170.0 L 167.2 172.4 L 168.1 174.8 L 169.2 177.0 L 170.6 179.1 L 172.2 181.1 L 173.9 182.8 L 175.9 184.4 L 178.0 185.8" pathLength="1" class="draw arc s2"/>
<line x1="178.0" y1="185.8" x2="175.4" y2="179.3" class="arc s2"/>
<line x1="178.0" y1="185.8" x2="171.1" y2="184.8" class="arc s2"/>
<text x="164.0" y="141.0" class="num tB s2" text-anchor="end">3π/2 − θ</text>
<line x1="190.0" y1="165.0" x2="134.0" y2="262.0" pathLength="1" class="draw s3 thick sB"/>
<circle cx="134.0" cy="262.0" r="2.8" class="dot s3"/>
<text x="124.0" y="279.0" class="lbl tB s3" text-anchor="end">Q(−y, −x)</text>
<text x="203.0" y="267.0" class="lbl s4" text-anchor="middle">N</text>
<line x1="181.0" y1="262.0" x2="181.0" y2="253.0" class="thin s4"/>
<line x1="181.0" y1="253.0" x2="190.0" y2="253.0" class="thin s4"/>
<path d="M 167.0 204.8 L 169.7 206.3 L 172.4 207.5 L 175.2 208.6 L 178.1 209.4 L 181.0 210.1 L 184.0 210.6 L 187.0 210.9 L 190.0 211.0" pathLength="1" class="draw arc s4"/>
<text x="174.5" y="228.0" class="lbl s4" text-anchor="middle">θ</text>
<text x="160.0" y="276.0" class="lbl tB s4" text-anchor="middle">y</text>
<text x="201.0" y="217.0" class="lbl tB s4" text-anchor="middle">x</text>
<text x="182.0" y="160.0" class="lbl" text-anchor="middle">O</text>
</svg>
:::

### $(2\pi-\theta)$ ও $(2\pi+\theta)$ কোণের অনুপাত

::: concept পুরো এক চক্কর ঘুরলে যেখানে ছিলে সেখানেই
$2\pi$ মানে পুরো এক পাক। মাঠের চারদিকে ঠিক এক চক্কর দিলে তুমি শুরুর জায়গাতেই ফেরো। তাই কোনো কোণের সাথে $2\pi$ যোগ করলে প্রান্তিক রশ্মি বদলায় না, অনুপাতও বদলায় না। এ কারণে $2\pi+\theta$ আর $\theta$ এর রশ্মি একই; $2\pi-\theta$ আর $-\theta$ এর রশ্মিও একই।
:::

::: fig চিত্র: $2\pi-\theta$ মেলে $-\theta$ এর সাথে, $2\pi+\theta$ মেলে $\theta$ এর সাথে
<svg viewBox="0 0 550 252" width="540" class="anim">
<line x1="25.0" y1="118.0" x2="227.0" y2="118.0" class="axis arrow2"/>
<line x1="125.0" y1="216.0" x2="125.0" y2="20.0" class="axis arrow2"/>
<text x="236.0" y="123.0" class="lbl" text-anchor="middle">x</text>
<text x="125.0" y="13.0" class="lbl" text-anchor="middle">y</text>
<line x1="125.0" y1="118.0" x2="197.1" y2="67.5" pathLength="1" class="draw s1 thick sA"/>
<circle cx="197.1" cy="67.5" r="2.8" class="dot s1"/>
<text x="203.1" y="61.5" class="lbl tA s1" text-anchor="start">P(x, y)</text>
<path d="M 159.0 118.0 L 158.9 115.4 L 158.6 112.8 L 158.1 110.3 L 157.4 107.8 L 156.6 105.3 L 155.5 103.0 L 154.3 100.7 L 152.9 98.5" pathLength="1" class="draw arc s1"/>
<text x="169.9" y="109.3" class="lbl s1" text-anchor="middle">θ</text>
<path d="M 147.0 118.0 L 146.9 115.7 L 146.5 113.4 L 145.9 111.2 L 145.1 109.0 L 144.0 107.0 L 142.8 105.0 L 141.3 103.2 L 139.7 101.6 L 137.9 100.2 L 135.9 98.9 L 133.9 97.9 L 131.7 97.1 L 129.5 96.5 L 127.2 96.1 L 124.9 96.0 L 122.6 96.1 L 120.3 96.5 L 118.1 97.1 L 115.9 98.0 L 113.9 99.0 L 111.9 100.3 L 110.2 101.8 L 108.5 103.4 L 107.1 105.2 L 105.9 107.2 L 104.8 109.2 L 104.0 111.4 L 103.4 113.6 L 103.1 115.9 L 103.0 118.2 L 103.1 120.5 L 103.5 122.8 L 104.2 125.0 L 105.0 127.2 L 106.1 129.2 L 107.4 131.1 L 108.8 132.9 L 110.5 134.5 L 112.3 136.0 L 114.2 137.2 L 116.3 138.2 L 118.5 139.0 L 120.7 139.6 L 123.0 139.9 L 125.3 140.0 L 127.6 139.8 L 129.9 139.4 L 132.1 138.8 L 134.3 138.0 L 136.3 136.9 L 138.2 135.6 L 140.0 134.1 L 141.6 132.4 L 143.0 130.6" pathLength="1" class="draw arc s2"/>
<line x1="143.0" y1="130.6" x2="136.3" y2="132.7" class="arc s2"/>
<line x1="143.0" y1="130.6" x2="141.4" y2="137.4" class="arc s2"/>
<text x="99.0" y="92.0" class="num tB s2" text-anchor="end">2π − θ</text>
<line x1="125.0" y1="118.0" x2="197.1" y2="168.5" pathLength="1" class="draw s3 thick sB"/>
<circle cx="197.1" cy="168.5" r="2.8" class="dot s3"/>
<text x="203.1" y="184.5" class="lbl tB s3" text-anchor="start">Q(x, −y)</text>
<path d="M 175.0 118.0 L 174.9 121.8 L 174.4 125.6 L 173.7 129.4 L 172.7 133.0 L 171.4 136.6 L 169.8 140.1 L 168.0 143.5 L 166.0 146.7" pathLength="1" class="draw sC s4"/>
<line x1="166.0" y1="146.7" x2="171.8" y2="142.9" class="sC s4"/>
<line x1="166.0" y1="146.7" x2="165.6" y2="139.7" class="sC s4"/>
<text x="189.2" y="142.0" class="lbl tC s4" text-anchor="middle">−θ</text>
<line x1="305.0" y1="118.0" x2="507.0" y2="118.0" class="axis arrow2"/>
<line x1="405.0" y1="216.0" x2="405.0" y2="20.0" class="axis arrow2"/>
<text x="516.0" y="123.0" class="lbl" text-anchor="middle">x</text>
<text x="405.0" y="13.0" class="lbl" text-anchor="middle">y</text>
<line x1="405.0" y1="118.0" x2="477.1" y2="67.5" pathLength="1" class="draw s5 thick sA"/>
<circle cx="477.1" cy="67.5" r="2.8" class="dot s5"/>
<text x="483.1" y="61.5" class="lbl tA s5" text-anchor="start">P(x, y)</text>
<path d="M 453.0 118.0 L 452.9 114.3 L 452.4 110.7 L 451.7 107.1 L 450.8 103.6 L 449.5 100.1 L 448.0 96.8 L 446.3 93.5 L 444.3 90.5" pathLength="1" class="draw sC s5"/>
<text x="463.3" y="105.2" class="lbl tC s5" text-anchor="middle">θ</text>
<path d="M 423.0 118.0 L 423.1 116.1 L 423.1 114.1 L 422.8 112.1 L 422.3 110.2 L 421.6 108.3 L 420.7 106.4 L 419.5 104.7 L 418.2 103.0 L 416.7 101.5 L 415.0 100.1 L 413.1 99.0 L 411.2 98.0 L 409.0 97.2 L 406.8 96.6 L 404.6 96.3 L 402.2 96.2 L 399.9 96.4 L 397.6 96.8 L 395.3 97.5 L 393.0 98.5 L 390.9 99.6 L 388.8 101.1 L 386.9 102.7 L 385.2 104.6 L 383.7 106.6 L 382.4 108.9 L 381.3 111.2 L 380.5 113.7 L 379.9 116.3 L 379.6 119.0 L 379.6 121.7 L 379.9 124.5 L 380.5 127.2 L 381.4 129.8 L 382.6 132.4 L 384.1 134.8 L 385.8 137.1 L 387.8 139.2 L 390.0 141.1 L 392.4 142.8 L 395.0 144.3 L 397.8 145.4 L 400.7 146.3 L 403.7 146.8 L 406.8 147.0 L 409.9 146.9 L 413.0 146.5 L 416.0 145.7 L 419.0 144.6 L 421.9 143.2 L 424.6 141.4 L 427.2 139.4 L 429.5 137.1 L 431.6 134.5 L 433.4 131.7 L 434.9 128.7 L 436.1 125.5 L 437.0 122.2 L 437.5 118.8 L 437.7 115.4 L 437.4 111.9 L 436.8 108.4 L 435.9 105.0 L 434.5 101.7 L 432.9 98.5" pathLength="1" class="draw arc s6"/>
<line x1="432.9" y1="98.5" x2="432.5" y2="105.5" class="arc s6"/>
<line x1="432.9" y1="98.5" x2="438.7" y2="102.3" class="arc s6"/>
<text x="371.0" y="92.0" class="num tB s6" text-anchor="end">2π + θ</text>
<text x="125.0" y="242.0" class="bn b tB s4" text-anchor="middle">2π − θ ও −θ: একই রশ্মি OQ</text>
<text x="405.0" y="242.0" class="bn b tA s6" text-anchor="middle">2π + θ ও θ: একই রশ্মি OP</text>
</svg>
:::

$0<\theta<\dfrac{\pi}{2}$ হলে $2\pi-\theta$ থাকে চতুর্থ চতুর্ভাগে, আর $2\pi+\theta$ প্রথম চতুর্ভাগে।

::: formula $(2\pi-\theta)$ কোণের অনুপাত: $(-\theta)$ এর সমান
$$\begin{aligned}
\sin(2\pi-\theta)&=\sin(-\theta)=-\sin\theta &\quad \cosec(2\pi-\theta)&=-\cosec\theta \\
\cos(2\pi-\theta)&=\cos(-\theta)=\cos\theta &\quad \sec(2\pi-\theta)&=\sec\theta \\
\tan(2\pi-\theta)&=\tan(-\theta)=-\tan\theta &\quad \cot(2\pi-\theta)&=-\cot\theta
\end{aligned}$$
যেকোনো $\theta$ এর জন্য প্রযোজ্য (যেখানে অনুপাতগুলো সংজ্ঞায়িত)।
:::

::: formula $(2\pi+\theta)$ কোণের অনুপাত: $\theta$ এর সমান
$$\begin{aligned}
\sin(2\pi+\theta)&=\sin\theta &\qquad \cosec(2\pi+\theta)&=\cosec\theta \\
\cos(2\pi+\theta)&=\cos\theta &\qquad \sec(2\pi+\theta)&=\sec\theta \\
\tan(2\pi+\theta)&=\tan\theta &\qquad \cot(2\pi+\theta)&=\cot\theta
\end{aligned}$$
যেকোনো $\theta$ এর জন্য প্রযোজ্য (যেখানে অনুপাতগুলো সংজ্ঞায়িত)।
:::

### $\left(\dfrac{3\pi}{2}+\theta\right)$ কোণের অনুপাত

এখানে $2\pi-\alpha$ এর সূত্র কাজে লাগবে। হিসাব করে দেখো: $2\pi-\left(\dfrac{\pi}{2}-\theta\right)=2\pi-\dfrac{\pi}{2}+\theta=\dfrac{3\pi}{2}+\theta$। তাই

$$\begin{aligned}
\sin\left(\frac{3\pi}{2}+\theta\right) &= \sin\left\{2\pi-\left(\frac{\pi}{2}-\theta\right)\right\} = -\sin\left(\frac{\pi}{2}-\theta\right) = -\cos\theta \\[9pt]
\cos\left(\frac{3\pi}{2}+\theta\right) &= \cos\left\{2\pi-\left(\frac{\pi}{2}-\theta\right)\right\} = \cos\left(\frac{\pi}{2}-\theta\right) = \sin\theta \\[9pt]
\tan\left(\frac{3\pi}{2}+\theta\right) &= \tan\left\{2\pi-\left(\frac{\pi}{2}-\theta\right)\right\} = -\tan\left(\frac{\pi}{2}-\theta\right) = -\cot\theta
\end{aligned}$$

::: formula $\left(\dfrac{3\pi}{2}+\theta\right)$ কোণের অনুপাত
$$\begin{aligned}
\sin\left(\tfrac{3\pi}{2}+\theta\right)&=-\cos\theta &\qquad \cosec\left(\tfrac{3\pi}{2}+\theta\right)&=-\sec\theta \\
\cos\left(\tfrac{3\pi}{2}+\theta\right)&=\sin\theta &\qquad \sec\left(\tfrac{3\pi}{2}+\theta\right)&=\cosec\theta \\
\tan\left(\tfrac{3\pi}{2}+\theta\right)&=-\cot\theta &\qquad \cot\left(\tfrac{3\pi}{2}+\theta\right)&=-\tan\theta
\end{aligned}$$
$0<\theta<\dfrac{\pi}{2}$ হলে কোণটি চতুর্থ চতুর্ভাগে; তবে সূত্রগুলো যেকোনো $\theta$ এর জন্য সত্য (যেখানে অনুপাতগুলো সংজ্ঞায়িত)।
:::

::: fig চিত্র: $\dfrac{3\pi}{2}+\theta$ কোণে $Q$ এর স্থানাঙ্ক $(y,-x)$
<svg viewBox="0 0 380 330" width="350" class="anim">
<line x1="40.0" y1="165.0" x2="340.0" y2="165.0" class="axis arrow2"/>
<line x1="190.0" y1="305.0" x2="190.0" y2="25.0" class="axis arrow2"/>
<text x="349.0" y="170.0" class="lbl" text-anchor="middle">x</text>
<text x="190.0" y="18.0" class="lbl" text-anchor="middle">y</text>
<polygon points="190,165 287.0,109.0 287.0,165" class="fillA s1"/>
<polygon points="190,165 246.0,262.0 190,262.0" class="fillB s4"/>
<line x1="190.0" y1="165.0" x2="287.0" y2="109.0" pathLength="1" class="draw s1 thick sA"/>
<circle cx="287.0" cy="109.0" r="2.8" class="dot s1"/>
<text x="295.0" y="103.0" class="lbl tA s1" text-anchor="start">P(x, y)</text>
<text x="289.0" y="182.0" class="lbl s1" text-anchor="middle">M</text>
<line x1="278.0" y1="165.0" x2="278.0" y2="156.0" class="thin s1"/>
<line x1="278.0" y1="156.0" x2="287.0" y2="156.0" class="thin s1"/>
<path d="M 236.0 165.0 L 235.9 162.0 L 235.6 159.0 L 235.1 156.0 L 234.4 153.1 L 233.6 150.2 L 232.5 147.4 L 231.3 144.7 L 229.8 142.0" pathLength="1" class="draw arc s1"/>
<text x="248.0" y="154.5" class="lbl s1" text-anchor="middle">θ</text>
<text x="240.0" y="181.0" class="lbl tA s1" text-anchor="middle">x</text>
<text x="298.0" y="141.0" class="lbl tA s1" text-anchor="middle">y</text>
<path d="M 214.0 165.0 L 213.9 162.5 L 213.5 160.0 L 212.8 157.6 L 211.9 155.2 L 210.8 153.0 L 209.4 150.9 L 207.8 148.9 L 206.1 147.2 L 204.1 145.6 L 202.0 144.2 L 199.8 143.1 L 197.4 142.2 L 195.0 141.5 L 192.5 141.1 L 190.0 141.0 L 187.5 141.1 L 185.0 141.5 L 182.6 142.2 L 180.2 143.1 L 178.0 144.2 L 175.9 145.6 L 173.9 147.2 L 172.2 148.9 L 170.6 150.9 L 169.2 153.0 L 168.1 155.2 L 167.2 157.6 L 166.5 160.0 L 166.1 162.5 L 166.0 165.0 L 166.1 167.5 L 166.5 170.0 L 167.2 172.4 L 168.1 174.8 L 169.2 177.0 L 170.6 179.1 L 172.2 181.1 L 173.9 182.8 L 175.9 184.4 L 178.0 185.8 L 180.2 186.9 L 182.6 187.8 L 185.0 188.5 L 187.5 188.9 L 190.0 189.0 L 192.5 188.9 L 195.0 188.5 L 197.4 187.8 L 199.8 186.9 L 202.0 185.8" pathLength="1" class="draw arc s2"/>
<line x1="202.0" y1="185.8" x2="195.1" y2="184.8" class="arc s2"/>
<line x1="202.0" y1="185.8" x2="197.7" y2="191.3" class="arc s2"/>
<text x="164.0" y="141.0" class="num tB s2" text-anchor="end">3π/2 + θ</text>
<line x1="190.0" y1="165.0" x2="246.0" y2="262.0" pathLength="1" class="draw s3 thick sB"/>
<circle cx="246.0" cy="262.0" r="2.8" class="dot s3"/>
<text x="256.0" y="279.0" class="lbl tB s3" text-anchor="start">Q(y, −x)</text>
<text x="177.0" y="267.0" class="lbl s4" text-anchor="middle">N</text>
<line x1="199.0" y1="262.0" x2="199.0" y2="253.0" class="thin s4"/>
<line x1="199.0" y1="253.0" x2="190.0" y2="253.0" class="thin s4"/>
<path d="M 190.0 211.0 L 193.0 210.9 L 196.0 210.6 L 199.0 210.1 L 201.9 209.4 L 204.8 208.6 L 207.6 207.5 L 210.3 206.3 L 213.0 204.8" pathLength="1" class="draw arc s4"/>
<text x="205.5" y="228.0" class="lbl s4" text-anchor="middle">θ</text>
<text x="220.0" y="276.0" class="lbl tB s4" text-anchor="middle">y</text>
<text x="179.0" y="217.0" class="lbl tB s4" text-anchor="middle">x</text>
<text x="182.0" y="159.0" class="lbl" text-anchor="middle">O</text>
</svg>
:::

::: example অতিরিক্ত উদাহরণ: চারটি সূত্রের সরাসরি ব্যবহার
মান নির্ণয় করো: (ক) $\sin\dfrac{4\pi}{3}$ ও $\tan\dfrac{4\pi}{3}$  (খ) $\sec\dfrac{5\pi}{3}$  (গ) $\cot\dfrac{7\pi}{4}$  (ঘ) $\cos\dfrac{13\pi}{6}$

::: sol
**(ক)** $\dfrac{3\pi}{2}-\dfrac{\pi}{6}=\dfrac{9\pi-\pi}{6}=\dfrac{4\pi}{3}$, তাই

$$\begin{aligned}
\sin\frac{4\pi}{3} &= \sin\left(\frac{3\pi}{2}-\frac{\pi}{6}\right) = -\cos\frac{\pi}{6} = -\frac{\sqrt3}{2} \\[9pt]
\tan\frac{4\pi}{3} &= \tan\left(\frac{3\pi}{2}-\frac{\pi}{6}\right) = \cot\frac{\pi}{6} = \sqrt3
\end{aligned}$$

**(খ)** $\dfrac{3\pi}{2}+\dfrac{\pi}{6}=\dfrac{9\pi+\pi}{6}=\dfrac{5\pi}{3}$, তাই $\sec\dfrac{5\pi}{3}=\sec\left(\dfrac{3\pi}{2}+\dfrac{\pi}{6}\right)=\cosec\dfrac{\pi}{6}=2$

**(গ)** $\cot\dfrac{7\pi}{4}=\cot\left(2\pi-\dfrac{\pi}{4}\right)=-\cot\dfrac{\pi}{4}=-1$

**(ঘ)** $\cos\dfrac{13\pi}{6}=\cos\left(2\pi+\dfrac{\pi}{6}\right)=\cos\dfrac{\pi}{6}=\dfrac{\sqrt3}{2}$

**উত্তর:** (ক) $-\dfrac{\sqrt3}{2}$ ও $\sqrt3$; (খ) $2$; (গ) $-1$; (ঘ) $\dfrac{\sqrt3}{2}$
:::
:::

### সব সূত্র এক ছকে

$-\theta$ থেকে $2\pi+\theta$ পর্যন্ত সব সম্পর্ক এক জায়গায়:

| কোণ | $\sin$ | $\cos$ | $\tan$ | $\cosec$ | $\sec$ | $\cot$ |
|---|---|---|---|---|---|---|
| $-\theta$ | $-\sin\theta$ | $\cos\theta$ | $-\tan\theta$ | $-\cosec\theta$ | $\sec\theta$ | $-\cot\theta$ |
| $\frac{\pi}{2}-\theta$ | $\cos\theta$ | $\sin\theta$ | $\cot\theta$ | $\sec\theta$ | $\cosec\theta$ | $\tan\theta$ |
| $\frac{\pi}{2}+\theta$ | $\cos\theta$ | $-\sin\theta$ | $-\cot\theta$ | $\sec\theta$ | $-\cosec\theta$ | $-\tan\theta$ |
| $\pi-\theta$ | $\sin\theta$ | $-\cos\theta$ | $-\tan\theta$ | $\cosec\theta$ | $-\sec\theta$ | $-\cot\theta$ |
| $\pi+\theta$ | $-\sin\theta$ | $-\cos\theta$ | $\tan\theta$ | $-\cosec\theta$ | $-\sec\theta$ | $\cot\theta$ |
| $\frac{3\pi}{2}-\theta$ | $-\cos\theta$ | $-\sin\theta$ | $\cot\theta$ | $-\sec\theta$ | $-\cosec\theta$ | $\tan\theta$ |
| $\frac{3\pi}{2}+\theta$ | $-\cos\theta$ | $\sin\theta$ | $-\cot\theta$ | $-\sec\theta$ | $\cosec\theta$ | $-\tan\theta$ |
| $2\pi-\theta$ | $-\sin\theta$ | $\cos\theta$ | $-\tan\theta$ | $-\cosec\theta$ | $\sec\theta$ | $-\cot\theta$ |
| $2\pi+\theta$ | $\sin\theta$ | $\cos\theta$ | $\tan\theta$ | $\cosec\theta$ | $\sec\theta$ | $\cot\theta$ |

ছকে দুটি নিয়ম লুকিয়ে আছে। $\dfrac{\pi}{2}$ ও $\dfrac{3\pi}{2}$ এর সারিতে অনুপাতের নাম বদলেছে, কিন্তু $\pi$ ও $2\pi$ এর সারিতে বদলায়নি। আর চিহ্ন ঠিক হয়েছে কোণটি কোন চতুর্ভাগে, তা দেখে। এই দুটি জানলে ছকটি মুখস্থ করার দরকার নেই।
