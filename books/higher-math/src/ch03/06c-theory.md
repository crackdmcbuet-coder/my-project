### সমকোণী ত্রিভুজের সৃজনশীল উদাহরণ

::: example উদাহরণ ১
$\triangle PQR$-এ $\angle PQR=90^\circ$ এবং $PQ$, $QR$ ও $PR$ বাহুর মধ্যবিন্দু যথাক্রমে $D$, $E$ ও $F$।

(ক) তথ্য অনুযায়ী চিত্র এঁকে ভরকেন্দ্র চিহ্নিত করো।

(খ) প্রমাণ করো যে, $PR^2=PE^2+QE^2+2RE^2$।

(গ) $QF\perp PR$ হলে প্রমাণ করো যে, $QF^2=PF\cdot RF$।

::: sol
**(ক)** শীর্ষবিন্দু ও বিপরীত বাহুর মধ্যবিন্দুর সংযোজক রেখাংশ হলো মধ্যমা। $E$, $F$, $D$ যথাক্রমে $QR$, $PR$, $PQ$ এর মধ্যবিন্দু হওয়ায় $PE$, $QF$ ও $RD$ ত্রিভুজটির তিনটি মধ্যমা। এরা যে বিন্দুতে ছেদ করে, সেই $G$-ই $\triangle PQR$ এর ভরকেন্দ্র।

::: fig চিত্র: মধ্যমা $PE$, $QF$, $RD$ এর ছেদবিন্দু $G$ ভরকেন্দ্র
<svg viewBox="0 0 370 225" width="350" class="anim">
<polygon points="50,40 50,190 330,190" class="fillA s1"/>
<path d="M50 180 L60 180 L60 190" class="thin s1"/>
<text x="50" y="31" class="lbl s1" text-anchor="middle">P</text>
<text x="40" y="204" class="lbl s1" text-anchor="middle">Q</text>
<text x="341" y="204" class="lbl s1" text-anchor="middle">R</text>
<line x1="45" y1="77.5" x2="55" y2="77.5" class="hl s2"/>
<line x1="45" y1="152.5" x2="55" y2="152.5" class="hl s2"/>
<line x1="118" y1="195" x2="118" y2="185" class="hl s2"/>
<line x1="122" y1="195" x2="122" y2="185" class="hl s2"/>
<line x1="258" y1="195" x2="258" y2="185" class="hl s2"/>
<line x1="262" y1="195" x2="262" y2="185" class="hl s2"/>
<line x1="114.1" y1="80" x2="118.8" y2="71.2" class="hl s2"/>
<line x1="117.6" y1="81.9" x2="122.4" y2="73.1" class="hl s2"/>
<line x1="121.2" y1="83.8" x2="125.9" y2="75" class="hl s2"/>
<line x1="254.1" y1="155" x2="258.8" y2="146.2" class="hl s2"/>
<line x1="257.6" y1="156.9" x2="262.4" y2="148.1" class="hl s2"/>
<line x1="261.2" y1="158.8" x2="265.9" y2="150" class="hl s2"/>
<text x="36" y="119" class="lbl s2" text-anchor="middle">D</text>
<text x="190" y="208" class="lbl s2" text-anchor="middle">E</text>
<text x="198" y="107" class="lbl s2" text-anchor="middle">F</text>
<line x1="50" y1="40" x2="190" y2="190" pathLength="1" class="aux draw s3"/>
<line x1="50" y1="190" x2="190" y2="115" pathLength="1" class="aux draw s4"/>
<line x1="330" y1="190" x2="50" y2="115" pathLength="1" class="aux draw s5"/>
<circle cx="143.3" cy="140" r="4" class="fillB hl s6"/>
<text x="146.3" y="128" class="lbl s6" text-anchor="middle">G</text>
</svg>
:::

**(খ)** $P$, $E$ যোগ করি।

::: fig চিত্র: $E$, $QR$ এর মধ্যবিন্দু
<svg viewBox="0 0 370 225" width="340" class="anim">
<polygon points="50,40 50,190 190,190" class="fillA s2"/>
<line x1="50" y1="40" x2="50" y2="190" pathLength="1" class="draw s1"/>
<line x1="50" y1="190" x2="330" y2="190" pathLength="1" class="draw s1"/>
<line x1="50" y1="40" x2="330" y2="190" pathLength="1" class="draw s1"/>
<line x1="50" y1="40" x2="190" y2="190" pathLength="1" class="aux draw s2"/>
<path d="M50 180 L60 180 L60 190" class="thin s1"/>
<line x1="118" y1="195" x2="118" y2="185" class="hl s2"/>
<line x1="122" y1="195" x2="122" y2="185" class="hl s2"/>
<line x1="258" y1="195" x2="258" y2="185" class="hl s2"/>
<line x1="262" y1="195" x2="262" y2="185" class="hl s2"/>
<text x="50" y="31" class="lbl s1" text-anchor="middle">P</text>
<text x="40" y="204" class="lbl s1" text-anchor="middle">Q</text>
<text x="341" y="204" class="lbl s1" text-anchor="middle">R</text>
<text x="190" y="208" class="lbl s2" text-anchor="middle">E</text>
</svg>
:::

**বিশেষ নির্বচন:** $\angle PQR=90^\circ$ এবং $QE=RE$। প্রমাণ করতে হবে, $PR^2=PE^2+QE^2+2RE^2$।

**প্রমাণ:** $\triangle PQE$-এ $\angle PQE=90^\circ$ এবং $PE$ অতিভুজ। পিথাগোরাসের উপপাদ্য থেকে
$$PE^2=PQ^2+QE^2 \;\cdots\cdots (1)$$
আবার $\triangle PQR$-এ $PR$ অতিভুজ। তাই
$$\begin{aligned}
PR^2 &= PQ^2+QR^2 \\
&= PQ^2+(QE+RE)^2 && [\because QR=QE+RE] \\
&= PQ^2+QE^2+2\,QE\cdot RE+RE^2 \\
&= PE^2+2\,QE\cdot RE+RE^2 && [(1) \text{ থেকে}] \\
&= PE^2+2\,RE\cdot RE+QE^2 && [\because QE=RE] \\
&= PE^2+QE^2+2RE^2
\end{aligned}$$
**(প্রমাণিত)**

**(গ)** এখানে $F$ হলো $Q$ থেকে $PR$ এর উপর আঁকা লম্বের পাদবিন্দু। তাই নতুন চিত্র আঁকি।

::: fig চিত্র: $QF\perp PR$; একই রঙের কোণ সমান
<svg viewBox="0 0 370 220" width="340" class="anim">
<polygon points="35,185 143,41 143,185" class="fillA s2"/>
<polygon points="143,41 143,185 335,185" class="fillB s2"/>
<line x1="35" y1="185" x2="143" y2="41" pathLength="1" class="draw s1"/>
<line x1="143" y1="41" x2="335" y2="185" pathLength="1" class="draw s1"/>
<line x1="35" y1="185" x2="335" y2="185" pathLength="1" class="draw s1"/>
<path d="M137 49 L145 55 L151 47" class="thin s1"/>
<line x1="143" y1="41" x2="143" y2="185" pathLength="1" class="aux draw s2"/>
<path d="M143 176 L152 176 L152 185" class="thin s2"/>
<path d="M49.4 165.8 A24 24 0 0 1 59 185" class="arc s3"/>
<path d="M143 75 A34 34 0 0 0 170.2 61.4" class="arc s3"/>
<path d="M127.4 61.8 A26 26 0 0 0 143 67" class="aux s4"/>
<path d="M314.2 169.4 A26 26 0 0 0 309 185" class="aux s4"/>
<text x="25" y="199" class="lbl s1" text-anchor="middle">P</text>
<text x="143" y="32" class="lbl s1" text-anchor="middle">Q</text>
<text x="346" y="199" class="lbl s1" text-anchor="middle">R</text>
<text x="143" y="203" class="lbl s2" text-anchor="middle">F</text>
</svg>
:::

**বিশেষ নির্বচন:** $\angle PQR=90^\circ$ এবং $QF\perp PR$। প্রমাণ করতে হবে, $QF^2=PF\cdot RF$।

<div style="break-after:avoid">

**প্রমাণ:**

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle PQF+\angle FQR=90^\circ$ | $\angle PQR=90^\circ$ |
| ২. $\angle PFQ=\angle QFR=90^\circ$ | $QF\perp PR$ |
| ৩. $\angle PQF+\angle QPF=90^\circ$ | $\triangle PQF$-এ $\angle PFQ=90^\circ$ |
| ৪. $\therefore \angle FQR=\angle QPF$ | ধাপ ১ ও ৩; উভয়ে $\angle PQF$ এর পূরক |

<div style="break-after:avoid">

এবার ত্রিভুজ দুটির সদৃশতা দেখাই।

</div>

| ধাপ | যথার্থতা |
|:---|:---|
| ৫. $\triangle PQF$ ও $\triangle QRF$-এ $\angle PFQ=\angle QFR$, $\angle QPF=\angle RQF$ এবং অবশিষ্ট $\angle PQF=$ অবশিষ্ট $\angle QRF$ | ধাপ ২, ৪ ও ত্রিভুজের তিন কোণের সমষ্টি |
| ৬. $\therefore \triangle PQF$ ও $\triangle QRF$ সদৃশ | সদৃশকোণী ত্রিভুজ সদৃশ |
| ৭. $\dfrac{PF}{QF}=\dfrac{QF}{RF}$ | অনুরূপ বাহুগুলো সমানুপাতিক |
| ৮. $\therefore QF^2=PF\cdot RF$ | আড়গুণন করে **(প্রমাণিত)** |
:::
:::

::: warn (গ)-এর $F$ আর (ক)-এর $F$ এক নয়
উদ্দীপকে $F$ ছিল $PR$ এর **মধ্যবিন্দু**, কিন্তু (গ)-তে $QF\perp PR$ শর্ত থাকায় $F$ হলো **লম্বের পাদবিন্দু**। এই দুটি বিন্দু কেবল তখনই মিলে যায়, যখন $PQ=QR$। তাই (গ)-এর সাধারণ চিত্রে $F$ কে মাঝখানে বসাবে না এবং প্রমাণে $PF=RF$ লিখবে না।
:::

::: tip সংখ্যা দিয়ে যাচাই
$PQ=6$, $QR=8$ হলে $PR=10$।

- **(খ):** $QE=RE=4$, $PE^2=36+16=52$। ডানপক্ষ $=52+16+2\times16=100=PR^2$।
- **(গ):** ক্ষেত্রফল থেকে $QF=\dfrac{6\times8}{10}=4.8$। পিথাগোরাস থেকে $PF=\sqrt{36-23.04}=3.6$ এবং $RF=10-3.6=6.4$। তখন $PF\cdot RF=23.04=4.8^2=QF^2$।
:::

::: tip সদৃশ ত্রিভুজের বাহু মেলানোর কৌশল
কোণ মিলিয়ে শীর্ষগুলো একই ক্রমে লেখো: $P\leftrightarrow Q$, $Q\leftrightarrow R$, $F\leftrightarrow F$। অর্থাৎ $\triangle PQF\sim\triangle QRF$। এবার একই অবস্থানের অক্ষর জোড়া নিলেই অনুরূপ বাহু পাওয়া যায়:
$$\frac{PQ}{QR}=\frac{QF}{RF}=\frac{PF}{QF}$$
:::
