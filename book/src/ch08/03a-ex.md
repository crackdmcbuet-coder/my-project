::: q ৭
দেখাও যে, বৃত্তের দুইটি জ্যা-এর মধ্যে বৃহত্তর জ্যাটি ক্ষুদ্রতর জ্যা অপেক্ষা কেন্দ্রের নিকটতর।
:::
::: sol
কেন্দ্র থেকে জ্যা-এর দূরত্ব মানে কেন্দ্র থেকে জ্যা-এর ওপর লম্বের দৈর্ঘ্য। তাই দুই জ্যা-এর ওপর লম্ব এঁকে দুইটি সমকোণী ত্রিভুজে পিথাগোরাসের উপপাদ্য লাগাব।

::: fig চিত্র: বৃহত্তর জ্যা $AB$ ও ক্ষুদ্রতর জ্যা $CD$
<svg viewBox="0 0 320 275" width="300" class="anim">
<circle cx="160" cy="140" r="110"/>
<circle cx="160" cy="140" r="2.5" class="dot"/>
<text x="146" y="141" class="lbl" text-anchor="middle">O</text>
<line x1="55.7" y1="175" x2="264.3" y2="175" pathLength="1" class="draw s1"/>
<text x="42.4" y="184.5" class="lbl s1" text-anchor="middle">A</text>
<text x="277.6" y="184.5" class="lbl s1" text-anchor="middle">B</text>
<line x1="144" y1="31.2" x2="267.7" y2="117.8" pathLength="1" class="draw s1"/>
<text x="142" y="22.3" class="lbl s1" text-anchor="middle">C</text>
<text x="281.4" y="119.9" class="lbl s1" text-anchor="middle">D</text>
<line x1="160" y1="140" x2="160" y2="175" pathLength="1" class="draw s2 aux"/>
<line x1="160" y1="140" x2="205.9" y2="74.5" pathLength="1" class="draw s2 aux"/>
<path d="M 160 165 L 170 165 L 170 175" class="thin s2"/>
<path d="M 200.2 82.7 L 208.3 88.4 L 214.1 80.2" class="thin s2"/>
<text x="160" y="195" class="lbl s2" text-anchor="middle">E</text>
<text x="213.9" y="68" class="lbl s2" text-anchor="middle">F</text>
<line x1="160" y1="140" x2="55.7" y2="175" pathLength="1" class="draw s3 hl"/>
<line x1="160" y1="140" x2="144" y2="31.2" pathLength="1" class="draw s3 hl"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট বৃত্তে $AB$ ও $CD$ দুইটি জ্যা এবং $AB>CD$। $O$ থেকে $AB$ ও $CD$-এর ওপর লম্ব যথাক্রমে $OE$ ও $OF$। দেখাতে হবে, $OE<OF$।

**অঙ্কন:** $O,A$ এবং $O,C$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $AE=\dfrac12AB$ এবং $CF=\dfrac12CD$ | কেন্দ্র থেকে ব্যাস ভিন্ন কোনো জ্যা-এর ওপর অঙ্কিত লম্ব জ্যাকে সমদ্বিখণ্ডিত করে |
| ২. $AE>CF$, অতএব $AE^2>CF^2$ | $AB>CD$ (দেওয়া আছে) |
| ৩. $OE^2=OA^2-AE^2$ | সমকোণী $\triangle OAE$-এ পিথাগোরাসের উপপাদ্য |
| ৪. $OF^2=OC^2-CF^2$ | সমকোণী $\triangle OCF$-এ পিথাগোরাসের উপপাদ্য |
| ৫. $OA^2=OC^2$ | একই বৃত্তের ব্যাসার্ধ |
| ৬. $OA^2-AE^2<OC^2-CF^2$ | সমান রাশি থেকে বড়টি বিয়োগ করলে বিয়োগফল ছোট হয় (ধাপ ২ ও ৫) |
| ৭. $OE^2<OF^2$, অর্থাৎ $OE<OF$ | ধাপ ৩, ৪ ও ৬ |

**বিশেষ ক্ষেত্র:** $AB$ ব্যাস হলে কেন্দ্র থেকে তার দূরত্ব $0$, আর $CD$ ব্যাস নয় বলে $OF>0$; তাই তখনও কথাটি সত্য।

$\therefore$ বৃহত্তর জ্যা $AB$ ক্ষুদ্রতর জ্যা $CD$ অপেক্ষা কেন্দ্রের নিকটতর। **(দেখানো হলো)**
:::

::: q ৮
$O$ কেন্দ্রবিশিষ্ট বৃত্তে জ্যা $PQ=x$ সে.মি. এবং $OR\perp PQ$।

::: fig চিত্র: প্রশ্নের চিত্র ($\angle OQR=30^\circ$, $PR=RQ$)
<svg viewBox="0 0 320 275" width="300">
<circle cx="160" cy="140" r="110"/>
<line x1="64.7" y1="195" x2="255.3" y2="195"/>
<line x1="64.7" y1="195" x2="255.3" y2="85"/>
<line x1="160" y1="140" x2="255.3" y2="195"/>
<line x1="160" y1="140" x2="160" y2="195"/>
<line x1="255.3" y1="195" x2="255.3" y2="85"/>
<circle cx="160" cy="140" r="2.5" class="dot"/>
<text x="152" y="131" class="lbl" text-anchor="middle">O</text>
<text x="52.6" y="207" class="lbl" text-anchor="middle">P</text>
<text x="267.4" y="207" class="lbl" text-anchor="middle">Q</text>
<text x="267.4" y="83" class="lbl" text-anchor="middle">S</text>
<text x="160" y="215" class="lbl" text-anchor="middle">R</text>
<line x1="112.4" y1="200" x2="112.4" y2="190" class="thin"/>
<line x1="207.6" y1="200" x2="207.6" y2="190" class="thin"/>
<path d="M 225.8 178 A 34 34 0 0 0 221.3 195" class="arc"/>
<text x="203.3" y="187" class="num" text-anchor="middle">30°</text>
<path d="M 179.1 151 A 22 22 0 0 0 179.1 129" class="arc"/>
</svg>
:::

(ক) $\angle QOS$ কোণের পরিমাণ কত?

(খ) প্রমাণ করো যে, $PS$ জ্যা বৃত্তটির বৃহত্তম জ্যা।

(গ) $OR=\left(\dfrac{x}{2}-2\right)$ সে.মি. হলে, $x$ এর মান নির্ণয় করো।
:::
::: sol
চিত্র থেকে পাই: $P$, $O$, $S$ একই সরলরেখায়, অর্থাৎ $PS$ একটি ব্যাস; আর $\angle OQP=30^\circ$।

**(ক)** $\triangle OPQ$-এ $OP=OQ$ (একই বৃত্তের ব্যাসার্ধ)। সমান বাহুর বিপরীত কোণ সমান, তাই
$$\angle OPQ=\angle OQP=30^\circ$$
$PO$ বাহুকে $S$ পর্যন্ত বাড়ানোয় $\angle QOS$ হলো $\triangle OPQ$-এর বহিঃস্থ কোণ। বহিঃস্থ কোণ বিপরীত অন্তঃস্থ কোণ দুইটির সমষ্টির সমান।
$$\begin{aligned}
\angle QOS &= \angle OPQ+\angle OQP \\
&= 30^\circ+30^\circ \\
&= 60^\circ
\end{aligned}$$
**উত্তর:** $\angle QOS=60^\circ$

**(খ)** $PS$ ব্যাস। দেখাব, ব্যাস ভিন্ন যেকোনো জ্যা $PS$-এর চেয়ে ছোট।

::: fig চিত্র: ব্যাস $PS$ ও ব্যাস ভিন্ন যেকোনো জ্যা $AB$
<svg viewBox="0 0 320 275" width="300" class="anim">
<circle cx="160" cy="140" r="110"/>
<line x1="64.7" y1="195" x2="255.3" y2="85"/>
<circle cx="160" cy="140" r="2.5" class="dot"/>
<text x="170" y="159" class="lbl" text-anchor="middle">O</text>
<text x="52.6" y="207" class="lbl" text-anchor="middle">P</text>
<text x="267.4" y="83" class="lbl" text-anchor="middle">S</text>
<line x1="56.6" y1="102.4" x2="188.5" y2="33.7" pathLength="1" class="draw s1 hl"/>
<text x="43.5" y="102.6" class="lbl s1" text-anchor="middle">A</text>
<text x="192.1" y="25.2" class="lbl s1" text-anchor="middle">B</text>
<line x1="160" y1="140" x2="56.6" y2="102.4" pathLength="1" class="draw s2 aux"/>
<line x1="160" y1="140" x2="188.5" y2="33.7" pathLength="1" class="draw s2 aux"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট বৃত্তে $PS$ কেন্দ্রগামী জ্যা, অর্থাৎ ব্যাস। $AB$ ব্যাস ভিন্ন যেকোনো জ্যা। প্রমাণ করতে হবে, $PS>AB$।

**অঙ্কন:** $O,A$ এবং $O,B$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OA=OB=OP=OS$ | একই বৃত্তের ব্যাসার্ধ |
| ২. $\triangle OAB$-এ $OA+OB>AB$ | ত্রিভুজের যেকোনো দুই বাহুর সমষ্টি তৃতীয় বাহু অপেক্ষা বৃহত্তর |
| ৩. $OP+OS>AB$ | ধাপ ১ ও ২ |
| ৪. $PS>AB$ | $O$ বিন্দু $PS$-এর ওপর, তাই $OP+OS=PS$ |

$AB$ ব্যাস ভিন্ন যেকোনো জ্যা, তাই $PS$ বৃত্তটির বৃহত্তম জ্যা। **(প্রমাণিত)**

**(গ)** আগে দেখাই $OR$ ব্যাসার্ধের অর্ধেক, তারপর সমকোণী $\triangle ORQ$-এ পিথাগোরাসের উপপাদ্য লাগাই।

::: fig চিত্র: $\triangle OQS$ সমবাহু এবং $OR=\dfrac12QS$
<svg viewBox="0 0 320 275" width="300" class="anim">
<polygon points="160,140 255.3,195 255.3,85" class="fillB s1"/>
<circle cx="160" cy="140" r="110"/>
<line x1="64.7" y1="195" x2="255.3" y2="195"/>
<line x1="64.7" y1="195" x2="255.3" y2="85"/>
<line x1="160" y1="140" x2="255.3" y2="195"/>
<line x1="160" y1="140" x2="160" y2="195"/>
<line x1="255.3" y1="195" x2="255.3" y2="85"/>
<circle cx="160" cy="140" r="2.5" class="dot"/>
<text x="152" y="131" class="lbl" text-anchor="middle">O</text>
<text x="52.6" y="207" class="lbl" text-anchor="middle">P</text>
<text x="267.4" y="207" class="lbl" text-anchor="middle">Q</text>
<text x="267.4" y="83" class="lbl" text-anchor="middle">S</text>
<text x="160" y="215" class="lbl" text-anchor="middle">R</text>
<line x1="112.4" y1="200" x2="112.4" y2="190" class="thin"/>
<line x1="207.6" y1="200" x2="207.6" y2="190" class="thin"/>
<path d="M 225.8 178 A 34 34 0 0 0 221.3 195" class="arc"/>
<text x="203.3" y="187" class="num" text-anchor="middle">30°</text>
<path d="M 160 185 L 150 185 L 150 195" class="thin"/>
<path d="M 179.1 151 A 22 22 0 0 0 179.1 129" class="arc s1"/>
<text x="198" y="145" class="num s1" text-anchor="middle">60°</text>
<line x1="203" y1="170.6" x2="208" y2="161.9" class="thin s2"/>
<line x1="207.3" y1="173.1" x2="212.3" y2="164.4" class="thin s2"/>
<line x1="208" y1="118.1" x2="203" y2="109.4" class="thin s2"/>
<line x1="212.3" y1="115.6" x2="207.3" y2="106.9" class="thin s2"/>
<line x1="260.3" y1="142.5" x2="250.3" y2="142.5" class="thin s2"/>
<line x1="260.3" y1="137.5" x2="250.3" y2="137.5" class="thin s2"/>
<line x1="160" y1="140" x2="160" y2="195" pathLength="1" class="draw hl s3"/>
<line x1="255.3" y1="195" x2="255.3" y2="85" pathLength="1" class="draw hl s3"/>
</svg>
:::

**ধাপ ১ ($QS$ ও ব্যাসার্ধের সম্পর্ক):** $\triangle OQS$-এ $OQ=OS$, তাই $\angle OQS=\angle OSQ$। আবার $\angle QOS=60^\circ$ [(ক) থেকে]।
$$\angle OQS=\angle OSQ=\frac{180^\circ-60^\circ}{2}=60^\circ$$
তিনটি কোণই $60^\circ$, তাই $\triangle OQS$ সমবাহু এবং $QS=OQ$।

**ধাপ ২ ($OR$ ও ব্যাসার্ধের সম্পর্ক):** $O$ হলো $PS$ ব্যাসের মধ্যবিন্দু। $OR\perp PQ$, তাই $R$ হলো $PQ$-এর মধ্যবিন্দু। ত্রিভুজের দুই বাহুর মধ্যবিন্দুর সংযোজক রেখাংশ তৃতীয় বাহুর অর্ধেক। $\triangle PQS$ থেকে পাই
$$OR=\frac12QS=\frac12OQ \qquad \therefore OQ=2\,OR$$

**ধাপ ৩ (পিথাগোরাস):** সমকোণী $\triangle ORQ$-এ $RQ=\dfrac12PQ=\dfrac x2$।
$$\begin{aligned}
RQ^2 &= OQ^2-OR^2 \\
&= (2\,OR)^2-OR^2 \\
&= 3\,OR^2 \\
\therefore RQ &= \sqrt3\,OR
\end{aligned}$$

**ধাপ ৪ (সমীকরণ সমাধান):** $RQ=\dfrac x2$ ও $OR=\dfrac x2-2$ বসিয়ে
$$\begin{aligned}
\frac x2 &= \sqrt3\left(\frac x2-2\right) \\
x &= \sqrt3\,x-4\sqrt3 && [\text{উভয়পক্ষকে } 2 \text{ দ্বারা গুণ করে}] \\
\sqrt3\,x-x &= 4\sqrt3 \\
x(\sqrt3-1) &= 4\sqrt3 \\
x &= \frac{4\sqrt3}{\sqrt3-1} \\
&= \frac{4\sqrt3(\sqrt3+1)}{(\sqrt3-1)(\sqrt3+1)} \\
&= \frac{12+4\sqrt3}{2} \\
&= 6+2\sqrt3
\end{aligned}$$

**যাচাই:** $\dfrac x2=3+\sqrt3$, তাই $OR=1+\sqrt3$ এবং $\sqrt3\,OR=\sqrt3+3=\dfrac x2$।

**উত্তর:** $x=6+2\sqrt3\approx 9.46$ (অর্থাৎ $PQ\approx 9.46$ সে.মি.)
:::
