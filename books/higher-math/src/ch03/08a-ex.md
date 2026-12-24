## নমুনা প্রশ্ন

::: tip এই প্রশ্নগুলোতে যা যা লাগবে
- **কোণ ও বাহুর বর্গ:** $\angle C=90^\circ$ হলে $AB^2=AC^2+BC^2$; $\angle C$ স্থূলকোণ হলে $AB^2$ বড়, সূক্ষ্মকোণ হলে $AB^2$ ছোট।
- **অ্যাপোলোনিয়াস:** $AD$ মধ্যমা হলে $AB^2+AC^2=2(AD^2+BD^2)$।
- **বাহু ও মধ্যমা:** $3(a^2+b^2+c^2)=4(d^2+e^2+f^2)$; সমকোণী ত্রিভুজে (অতিভুজ $c$) $2(d^2+e^2+f^2)=3c^2$।
- **ভরকেন্দ্র** প্রতিটি মধ্যমাকে শীর্ষের দিক থেকে $2:1$ অনুপাতে ভাগ করে।
- **লম্ববিন্দু ও পরিকেন্দ্র:** লম্ববিন্দু থেকে শীর্ষের দূরত্ব $=2\times$ পরিকেন্দ্র থেকে বিপরীত বাহুর লম্ব দূরত্ব।
:::

### বহুনির্বাচনি প্রশ্ন

::: q ১
একটি সমবাহু ত্রিভুজের প্রতিটি মধ্যমার দৈর্ঘ্য $3$ সে.মি. হলে প্রতিটি বাহুর দৈর্ঘ্য কত?

(ক) $4.5$ সে.মি.  (খ) $3.46$ সে.মি.  (গ) $3.35$ সে.মি.  (ঘ) $2.59$ সে.মি.
:::
::: sol
::: fig চিত্র: সমবাহু ত্রিভুজের মধ্যমা $AD=3$ সে.মি.
<svg viewBox="0 0 280 220" width="250" class="anim">
<polygon points="140.0,30.0 50.0,185.9 230.0,185.9" class="fillA"/>
<line x1="140.0" y1="30.0" x2="140.0" y2="185.9" pathLength="1" class="draw s1 hl thick"/>
<path d="M 140.0 176.9 L 149.0 176.9 L 149.0 185.9" class="thin s2"/>
<line x1="95.0" y1="190.9" x2="95.0" y2="180.9" class="thin s2"/>
<line x1="185.0" y1="190.9" x2="185.0" y2="180.9" class="thin s2"/>
<text x="140.0" y="20.0" class="lbl" text-anchor="middle">A</text>
<text x="38.0" y="198.0" class="lbl" text-anchor="middle">B</text>
<text x="242.0" y="198.0" class="lbl" text-anchor="middle">C</text>
<text x="140.0" y="204.0" class="lbl" text-anchor="middle">D</text>
<text x="134.0" y="120.0" class="num s1" text-anchor="end">3</text>
<text x="82.0" y="102.0" class="lbl" text-anchor="end">a</text>
<text x="198.0" y="102.0" class="lbl" text-anchor="start">a</text>
<text x="95.0" y="178.0" class="num s2" text-anchor="middle">a/2</text>
</svg>
:::

ধরো, বাহু $=a$ সে.মি.। সমবাহু ত্রিভুজের মধ্যমা $AD$ বিপরীত বাহু $BC$ এর উপর লম্ব এবং $BD=\dfrac a2$। সমকোণী $\triangle ABD$-এ পিথাগোরাসের উপপাদ্য অনুসারে,
$$\begin{aligned}
a^2 &= 3^2+\left(\frac a2\right)^2 \\
a^2-\frac{a^2}{4} &= 9 \\
\frac{3a^2}{4} &= 9 \\
a^2 &= 12 \\
a &= 2\sqrt3\approx 3.46
\end{aligned}$$
**উত্তর:** (খ) $3.46$ সে.মি.
:::

::: q ২
$\triangle ABC$ এর ক্ষেত্রে—

(i) $\angle ACB$ স্থূলকোণ হলে $AB^2>AC^2+BC^2$

(ii) $\angle ACB$ সমকোণ হলে $AB^2=AC^2+BC^2$

(iii) $\angle ACB$ সূক্ষ্মকোণ হলে $AB^2<AC^2+BC^2$

(পাঠ্যবইয়ে এই প্রশ্নের শেষ বাক্য ও চারটি বিকল্প ছাপা হয়নি। তাই এখানে কোন কোন উক্তি সঠিক, তা বের করা হলো।)
:::
::: sol
::: fig চিত্র: $AC$ ও $BC$ একই রেখে $\angle ACB$ ছোট করলে বিপরীত বাহু $AB$-ও ছোট হয়
<svg viewBox="0 0 480 210" width="480" class="anim">
<polygon points="35.0,80.7 160.0,150.0 75.0,150.0" class="fillB s1"/>
<line x1="35.0" y1="80.7" x2="160.0" y2="150.0" pathLength="1" class="draw s1 thick hl"/>
<path d="M 67.0 136.1 A 16 16 0 0 1 91.0 150.0" class="arc s1"/>
<text x="35.0" y="72.7" class="lbl s1" text-anchor="middle">A</text>
<text x="170.0" y="158.0" class="lbl s1" text-anchor="middle">B</text>
<text x="66.0" y="163.0" class="lbl s1" text-anchor="middle">C</text>
<text x="105.0" y="178.0" class="bn b s1" text-anchor="middle">স্থূলকোণ</text>
<text x="105.0" y="198.0" class="num small s1" text-anchor="middle">AB² &gt; AC² + BC²</text>
<polygon points="225.0,70.0 310.0,150.0 225.0,150.0" class="fillA s2"/>
<line x1="225.0" y1="70.0" x2="310.0" y2="150.0" pathLength="1" class="draw s2 thick hl"/>
<path d="M 225.0 141.0 L 234.0 141.0 L 234.0 150.0" class="thin s2"/>
<text x="225.0" y="62.0" class="lbl s2" text-anchor="middle">A</text>
<text x="320.0" y="158.0" class="lbl s2" text-anchor="middle">B</text>
<text x="216.0" y="163.0" class="lbl s2" text-anchor="middle">C</text>
<text x="255.0" y="178.0" class="bn b s2" text-anchor="middle">সমকোণ</text>
<text x="255.0" y="198.0" class="num small s2" text-anchor="middle">AB² = AC² + BC²</text>
<polygon points="405.0,80.7 450.0,150.0 365.0,150.0" class="fillC s3"/>
<line x1="405.0" y1="80.7" x2="450.0" y2="150.0" pathLength="1" class="draw s3 thick hl"/>
<path d="M 373.0 136.1 A 16 16 0 0 1 381.0 150.0" class="arc s3"/>
<text x="405.0" y="72.7" class="lbl s3" text-anchor="middle">A</text>
<text x="460.0" y="158.0" class="lbl s3" text-anchor="middle">B</text>
<text x="356.0" y="163.0" class="lbl s3" text-anchor="middle">C</text>
<text x="395.0" y="178.0" class="bn b s3" text-anchor="middle">সূক্ষ্মকোণ</text>
<text x="395.0" y="198.0" class="num small s3" text-anchor="middle">AB² &lt; AC² + BC²</text>
</svg>
:::

তিন ক্ষেত্রেই $AB$ হলো $\angle ACB$ এর বিপরীত বাহু। ধরো, $BC$ রেখার উপর $AC$ এর লম্ব অভিক্ষেপ $CD$।

- **(i) সঠিক:** স্থূলকোণে $AB^2=AC^2+BC^2+2\cdot BC\cdot CD$; ধনাত্মক রাশি যোগ হয়, তাই $AB^2>AC^2+BC^2$।
- **(ii) সঠিক:** এটি পিথাগোরাসের উপপাদ্য; $AB$ অতিভুজ।
- **(iii) সঠিক:** সূক্ষ্মকোণে $AB^2=AC^2+BC^2-2\cdot BC\cdot CD$; ধনাত্মক রাশি বিয়োগ হয়, তাই $AB^2<AC^2+BC^2$।

**উত্তর:** (i), (ii) ও (iii) তিনটিই সঠিক। পরীক্ষায় বিকল্প থাকলে "i, ii ও iii" বেছে নেবে।
:::

::: q ৩
::: fig চিত্র: $D,E,F$ যথাক্রমে $BC,AC,AB$ এর মধ্যবিন্দু
<svg viewBox="0 0 300 255" width="224" class="anim">
<circle cx="150.0" cy="135.0" r="105.0" class="thin"/>
<polygon points="150.0,30.0 59.1,187.5 240.9,187.5" class="fillA"/>
<line x1="150.0" y1="30.0" x2="150.0" y2="187.5" pathLength="1" class="draw s1"/>
<line x1="59.1" y1="187.5" x2="195.5" y2="108.8" pathLength="1" class="draw s2"/>
<line x1="240.9" y1="187.5" x2="104.5" y2="108.8" pathLength="1" class="draw s3"/>
<circle cx="150.0" cy="135.0" r="2.5" class="dot s4"/>
<text x="150.0" y="21.0" class="lbl" text-anchor="middle">A</text>
<text x="47.0" y="200.0" class="lbl" text-anchor="middle">B</text>
<text x="253.0" y="200.0" class="lbl" text-anchor="middle">C</text>
<text x="150.0" y="205.0" class="lbl s1" text-anchor="middle">D</text>
<text x="208.0" y="107.0" class="lbl s2" text-anchor="middle">E</text>
<text x="92.0" y="107.0" class="lbl s3" text-anchor="middle">F</text>
<text x="141.0" y="161.0" class="lbl s4" text-anchor="middle">G</text>
</svg>
:::

উপরের চিত্রে $D,\ E,\ F$ যথাক্রমে $BC,\ AC$ ও $AB$ এর মধ্যবিন্দু। সেই আলোকে ৩-৪ নং প্রশ্নের উত্তর দাও।

$G$ বিন্দুর নাম কী?

(ক) লম্ববিন্দু  (খ) অন্তঃকেন্দ্র  (গ) ভরকেন্দ্র  (ঘ) পরিকেন্দ্র
:::
::: sol
$D,E,F$ বাহুগুলোর মধ্যবিন্দু, তাই $AD,\ BE,\ CF$ ত্রিভুজের তিনটি মধ্যমা। মধ্যমা তিনটি যে বিন্দুতে ছেদ করে, তার নাম ভরকেন্দ্র।

**উত্তর:** (গ) ভরকেন্দ্র

::: warn
চিত্রটি দেখতে সমবাহু ত্রিভুজের মতো, আর সমবাহু ত্রিভুজে চারটি বিন্দুই এক জায়গায় মিলে যায়। কিন্তু প্রশ্নে দেওয়া আছে শুধু *মধ্যবিন্দু*; তাই নিশ্চিতভাবে বলা যায় কেবল $G$ ভরকেন্দ্র।
:::
:::

::: q ৪
(৩ নং প্রশ্নের চিত্র অনুসারে) $\triangle ABC$ এর ক্ষেত্রে নিচের কোনটি অ্যাপোলোনিয়াসের উপপাদ্যকে সমর্থন করে?

(ক) $AB^2+AC^2=BC^2$ &emsp; (খ) $AB^2+AC^2=2(AD^2+BD^2)$

(গ) $AB^2+AC^2=2(AG^2+GD^2)$ &emsp; (ঘ) $AB^2+AC^2=2(BD^2+CD^2)$
:::
::: sol
অ্যাপোলোনিয়াসের উপপাদ্য: ত্রিভুজের দুই বাহুর বর্গের সমষ্টি $=2\times$ (তৃতীয় বাহুর মধ্যমার বর্গ $+$ তৃতীয় বাহুর অর্ধেকের বর্গ)। এখানে তৃতীয় বাহু $BC$, মধ্যমা $AD$ এবং $BC$ এর অর্ধেক $BD$। তাই $AB^2+AC^2=2(AD^2+BD^2)$।

**উত্তর:** (খ)
:::
