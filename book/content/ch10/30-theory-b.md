## ১০.৪ বৃত্ত সম্পর্কিত উপপাদ্য (বাকি অংশ): সমান জ্যা ও কেন্দ্র থেকে দূরত্ব

::: easy "কেন্দ্র থেকে জ্যা-এর দূরত্ব" মানে কী?
কোনো বিন্দু থেকে একটি রেখার দূরত্ব বলতে সব সময় **লম্ব দূরত্ব** বোঝায় — অর্থাৎ সবচেয়ে ছোট পথ। তাই কেন্দ্র $O$ থেকে জ্যা $AB$-এর দূরত্ব হলো $O$ থেকে $AB$-এর ওপর আঁকা লম্বের দৈর্ঘ্য।

এবার দুটি প্রশ্ন ভাবো:

- একই বৃত্তে দুটি জ্যা **সমান লম্বা** হলে তারা কি কেন্দ্র থেকে সমান দূরে থাকবে? (উপপাদ্য ২ — হ্যাঁ)
- দুটি জ্যা কেন্দ্র থেকে **সমান দূরে** থাকলে তারা কি সমান লম্বা হবে? (উপপাদ্য ৩ — হ্যাঁ)

দুটি উপপাদ্য একটি আরেকটির উল্টো (বিপরীত)। দুটিতেই চিত্র একই, কৌশলও একই: দুটি সমকোণী ত্রিভুজ বানিয়ে তাদের সর্বসম দেখানো।
:::

::: theorem উপপাদ্য ২
**বৃত্তের সকল সমান জ্যা কেন্দ্র থেকে সমদূরবর্তী।**

**বিশেষ নির্বচন:** মনে করি, $O$ বৃত্তের কেন্দ্র এবং $AB$ ও $CD$ বৃত্তের দুটি সমান জ্যা। প্রমাণ করতে হবে যে, $O$ থেকে $AB$ এবং $CD$ জ্যাদ্বয় সমদূরবর্তী।

<svg viewBox="0 0 255 205" width="255" data-caption="চিত্র: উপপাদ্য ২ (AB = CD দেওয়া আছে)">
<circle cx="127" cy="100" r="80" fill="none" stroke="#1e293b" stroke-width="1.5"/>
<line x1="63" y1="148" x2="191" y2="148" stroke="#1e293b" stroke-width="1.6"/>
<line x1="63" y1="52" x2="191" y2="52" stroke="#1e293b" stroke-width="1.6"/>
<line x1="127" y1="100" x2="127" y2="148" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<line x1="127" y1="100" x2="127" y2="52" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<line x1="127" y1="100" x2="63" y2="148" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<line x1="127" y1="100" x2="63" y2="52" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<polyline points="127,139 136,139 136,148" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="127,61 136,61 136,52" fill="none" stroke="#1e293b" stroke-width="1"/>
<line x1="163.7" y1="143" x2="163.7" y2="153" stroke="#b45309" stroke-width="1.3"/>
<line x1="167.2" y1="143" x2="167.2" y2="153" stroke="#b45309" stroke-width="1.3"/>
<line x1="163.7" y1="47" x2="163.7" y2="57" stroke="#b45309" stroke-width="1.3"/>
<line x1="167.2" y1="47" x2="167.2" y2="57" stroke="#b45309" stroke-width="1.3"/>
<line x1="86.8" y1="143" x2="86.8" y2="153" stroke="#b45309" stroke-width="1.3"/>
<line x1="90.3" y1="143" x2="90.3" y2="153" stroke="#b45309" stroke-width="1.3"/>
<line x1="86.8" y1="47" x2="86.8" y2="57" stroke="#b45309" stroke-width="1.3"/>
<line x1="90.3" y1="47" x2="90.3" y2="57" stroke="#b45309" stroke-width="1.3"/>
<circle cx="127" cy="100" r="2.3" fill="#1e293b"/>
<circle cx="63" cy="148" r="2.3" fill="#1e293b"/>
<circle cx="191" cy="148" r="2.3" fill="#1e293b"/>
<circle cx="63" cy="52" r="2.3" fill="#1e293b"/>
<circle cx="191" cy="52" r="2.3" fill="#1e293b"/>
<circle cx="127" cy="148" r="2.3" fill="#1e293b"/>
<circle cx="127" cy="52" r="2.3" fill="#1e293b"/>
<text x="139" y="105" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">O</text>
<text x="52" y="158" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="202" y="158" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="52" y="54" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="202" y="54" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">D</text>
<text x="127" y="166" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">E</text>
<text x="127" y="46" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">F</text>
</svg>

**অঙ্কন:** $O$ থেকে $AB$ এবং $CD$ জ্যা-এর ওপর যথাক্রমে $OE$ এবং $OF$ লম্ব রেখাংশ আঁকি। $O, A$ এবং $O, C$ যোগ করি।

<p style="break-after:avoid"><strong>প্রমাণ:</strong></p>

<table style="break-inside:auto;width:100%"><colgroup><col style="width:57%"><col style="width:43%"></colgroup>
<thead><tr><th>ধাপ</th><th>যথার্থতা</th></tr></thead><tbody>
<tr style="break-inside:avoid"><td style="text-align:left">(১) $OE \perp AB$ ও $OF \perp CD$<br>সুতরাং $AE = BE$ এবং $CF = DF$<br>$\therefore AE = \dfrac{১}{২}AB$ এবং $CF = \dfrac{১}{২}CD$</td><td style="text-align:left">[কেন্দ্র থেকে ব্যাস ভিন্ন যেকোনো জ্যা-এর ওপর অঙ্কিত লম্ব জ্যাকে সমদ্বিখণ্ডিত করে]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(২) কিন্তু $AB = CD$ বা, $\dfrac{১}{২}AB = \dfrac{১}{২}CD$<br>$\therefore AE = CF$</td><td style="text-align:left">[কল্পনা]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৩) এখন $\triangle OAE$ এবং $\triangle OCF$ সমকোণী ত্রিভুজদ্বয়ের মধ্যে<br>অতিভুজ $OA$ = অতিভুজ $OC$</td><td style="text-align:left">[উভয়ে একই বৃত্তের ব্যাসার্ধ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">এবং $AE = CF$</td><td style="text-align:left">[ধাপ (২)]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \triangle OAE \cong \triangle OCF$</td><td style="text-align:left">[সমকোণী ত্রিভুজের অতিভুজ-বাহু সর্বসমতা উপপাদ্য]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore OE = OF$</td><td style="text-align:left">[সর্বসম ত্রিভুজের অনুরূপ বাহু]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৪) কিন্তু $OE$ এবং $OF$ কেন্দ্র $O$ থেকে যথাক্রমে $AB$ জ্যা এবং $CD$ জ্যা-এর দূরত্ব।<br>সুতরাং, $AB$ এবং $CD$ জ্যাদ্বয় বৃত্তের কেন্দ্র থেকে সমদূরবর্তী। <strong>(প্রমাণিত)</strong></td><td style="text-align:left"></td></tr>
</tbody></table>
:::

::: easy উপপাদ্য ২ আসলে কী বলছে
একটি গোল পিৎজার কিনারা থেকে একই মাপের দুটি সোজা টুকরো কাটলে দুটি কাটা দাগই মাঝখান থেকে সমান দূরে থাকবে — বৃত্তের যে দিকেই কাটো না কেন।

**প্রমাণের ধারাটি তিন লাইনে:**

**১.** লম্ব জ্যাকে অর্ধেক করে, তাই সমান জ্যা-এর অর্ধেকগুলোও সমান: $AE = CF$।

**২.** $OAE$ ও $OCF$ দুটি সমকোণী ত্রিভুজ; এদের অতিভুজ (ব্যাসার্ধ) সমান, আরেকটি বাহুও ($AE$, $CF$) সমান — তাই ত্রিভুজ দুটি সর্বসম।

**৩.** সর্বসম ত্রিভুজের বাকি বাহুও সমান: $OE = OF$। এটাই তো কেন্দ্র থেকে দূরত্ব।
:::

::: theorem উপপাদ্য ৩
**বৃত্তের কেন্দ্র থেকে সমদূরবর্তী সকল জ্যা পরস্পর সমান।**

<svg viewBox="0 0 255 205" width="255" data-caption="চিত্র: উপপাদ্য ৩ (OE = OF দেওয়া আছে)">
<circle cx="127" cy="100" r="80" fill="none" stroke="#1e293b" stroke-width="1.5"/>
<line x1="63" y1="148" x2="191" y2="148" stroke="#1e293b" stroke-width="1.6"/>
<line x1="63" y1="52" x2="191" y2="52" stroke="#1e293b" stroke-width="1.6"/>
<line x1="127" y1="100" x2="127" y2="148" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<line x1="127" y1="100" x2="127" y2="52" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<line x1="127" y1="100" x2="63" y2="148" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<line x1="127" y1="100" x2="63" y2="52" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<polyline points="127,139 136,139 136,148" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="127,61 136,61 136,52" fill="none" stroke="#1e293b" stroke-width="1"/>
<line x1="132" y1="124" x2="122" y2="124" stroke="#b45309" stroke-width="1.3"/>
<line x1="122" y1="76" x2="132" y2="76" stroke="#b45309" stroke-width="1.3"/>
<circle cx="127" cy="100" r="2.3" fill="#1e293b"/>
<circle cx="63" cy="148" r="2.3" fill="#1e293b"/>
<circle cx="191" cy="148" r="2.3" fill="#1e293b"/>
<circle cx="63" cy="52" r="2.3" fill="#1e293b"/>
<circle cx="191" cy="52" r="2.3" fill="#1e293b"/>
<circle cx="127" cy="148" r="2.3" fill="#1e293b"/>
<circle cx="127" cy="52" r="2.3" fill="#1e293b"/>
<text x="139" y="105" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">O</text>
<text x="52" y="158" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="202" y="158" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="52" y="54" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="202" y="54" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">D</text>
<text x="127" y="166" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">E</text>
<text x="127" y="46" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">F</text>
</svg>

**বিশেষ নির্বচন:** মনে করি, $O$ বৃত্তের কেন্দ্র এবং $AB$ ও $CD$ দুটি জ্যা। $O$ থেকে $AB$ ও $CD$-এর ওপর যথাক্রমে $OE$ ও $OF$ লম্ব। তাহলে $OE$ ও $OF$ কেন্দ্র থেকে যথাক্রমে $AB$ ও $CD$ জ্যা-এর দূরত্ব নির্দেশ করে। $OE = OF$ হলে প্রমাণ করতে হবে যে, $AB = CD$।

**অঙ্কন:** $O, A$ এবং $O, C$ যোগ করি।

<p style="break-after:avoid"><strong>প্রমাণ:</strong></p>

<table style="break-inside:auto;width:100%"><colgroup><col style="width:57%"><col style="width:43%"></colgroup>
<thead><tr><th>ধাপ</th><th>যথার্থতা</th></tr></thead><tbody>
<tr style="break-inside:avoid"><td style="text-align:left">(১) যেহেতু $OE \perp AB$ এবং $OF \perp CD$<br>সুতরাং $\angle OEA = \angle OFC$ = এক সমকোণ</td><td style="text-align:left">[সমকোণ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(২) এখন, $\triangle OAE$ এবং $\triangle OCF$ সমকোণী ত্রিভুজদ্বয়ের মধ্যে<br>অতিভুজ $OA$ = অতিভুজ $OC$</td><td style="text-align:left">[উভয়ে একই বৃত্তের ব্যাসার্ধ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">এবং $OE = OF$</td><td style="text-align:left">[কল্পনা]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore \triangle OAE \cong \triangle OCF$</td><td style="text-align:left">[সমকোণী ত্রিভুজের অতিভুজ-বাহু সর্বসমতা উপপাদ্য]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">$\therefore AE = CF$</td><td style="text-align:left">[সর্বসম ত্রিভুজের অনুরূপ বাহু]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৩) $AE = \dfrac{১}{২}AB$ এবং $CF = \dfrac{১}{২}CD$</td><td style="text-align:left">[কেন্দ্র থেকে ব্যাস ভিন্ন যেকোনো জ্যা-এর ওপর অঙ্কিত লম্ব জ্যাকে সমদ্বিখণ্ডিত করে]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৪) সুতরাং $\dfrac{১}{২}AB = \dfrac{১}{২}CD$<br>অর্থাৎ $AB = CD$ <strong>(প্রমাণিত)</strong></td><td style="text-align:left">[ধাপ (২) ও (৩)]</td></tr>
</tbody></table>
:::

::: easy উপপাদ্য ৩ আসলে কী বলছে
এবার উল্টো দিক: কেন্দ্র থেকে সমান দূরত্বে যত জ্যা আঁকবে, সবগুলো সমান লম্বা হবে।

উপপাদ্য ২-এ ত্রিভুজ দুটির **অতিভুজ ও জ্যা-এর অর্ধেক** সমান ছিল, পাওয়া গেল দূরত্ব সমান। <span class="nb" style="white-space:nowrap">উপপাদ্য ৩-এ</span> **অতিভুজ ও দূরত্ব** সমান, পাওয়া গেল জ্যা-এর অর্ধেক সমান — তাই পুরো জ্যা-ও সমান।
:::

::: tip দুই উপপাদ্য একসাথে
একই বৃত্তে (বা সমান বৃত্তে):

$$\text{জ্যা সমান} \iff \text{কেন্দ্র থেকে দূরত্ব সমান}$$

আরও একটি কথা (অনুশীলনী ১০.২-এর ৫ নম্বরে প্রমাণ করা হয়েছে): **জ্যা যত বড়, কেন্দ্রের তত কাছে।** সবচেয়ে বড় জ্যা ব্যাস — তার দূরত্ব শূন্য, সে কেন্দ্র দিয়েই যায়।
:::

::: example বাড়তি উদাহরণ (হিসাবে প্রয়োগ)
৫ সেমি ব্যাসার্ধের একটি বৃত্তের কেন্দ্র থেকে একটি জ্যা-এর দূরত্ব ৩ সেমি। জ্যা-টির দৈর্ঘ্য কত?

::: sol
<svg viewBox="0 0 250 205" width="250" data-caption="চিত্র: OEB সমকোণী ত্রিভুজ">
<circle cx="125" cy="100" r="80" fill="none" stroke="#1e293b" stroke-width="1.5"/>
<polygon points="125,100 77,100 77,164" fill="#fef3c7" stroke="none" stroke-width="0"/>
<line x1="125" y1="100" x2="77" y2="164" stroke="#dc2626" stroke-width="1.4" stroke-dasharray="5,4"/>
<text x="101" y="96.1" font-size="11.5" text-anchor="middle" fill="#1e293b">৩</text>
<text x="68" y="136.1" font-size="11.5" text-anchor="middle" fill="#dc2626">?</text>
<text x="110" y="142.3" font-size="12" text-anchor="middle" fill="#1e293b">৫</text>
<line x1="77" y1="36" x2="77" y2="164" stroke="#1e293b" stroke-width="1.6"/>
<line x1="173" y1="36" x2="173" y2="164" stroke="#1e293b" stroke-width="1.6"/>
<line x1="77" y1="100" x2="173" y2="100" stroke="#1e293b" stroke-width="1.4"/>
<polyline points="85,100 85,92 77,92" fill="none" stroke="#1e293b" stroke-width="1"/>
<polyline points="165,100 165,92 173,92" fill="none" stroke="#1e293b" stroke-width="1"/>
<circle cx="125" cy="100" r="2.3" fill="#1e293b"/>
<circle cx="77" cy="36" r="2.3" fill="#1e293b"/>
<circle cx="77" cy="164" r="2.3" fill="#1e293b"/>
<circle cx="173" cy="36" r="2.3" fill="#1e293b"/>
<circle cx="173" cy="164" r="2.3" fill="#1e293b"/>
<circle cx="77" cy="100" r="2.3" fill="#1e293b"/>
<circle cx="173" cy="100" r="2.3" fill="#1e293b"/>
<text x="130" y="94" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">O</text>
<text x="69" y="31" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="69" y="181" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="181" y="31" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="181" y="181" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">D</text>
<text x="66" y="105" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">E</text>
<text x="184" y="105" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">F</text>
</svg>

চিত্রে $OE \perp AB$, $OE = ৩$ সেমি এবং ব্যাসার্ধ $OB = ৫$ সেমি। সমকোণী ত্রিভুজ $OEB$-এ পিথাগোরাসের উপপাদ্য অনুযায়ী,

$$\begin{aligned}
BE^{২} &= OB^{২} - OE^{২} \\
&= ৫^{২} - ৩^{২} = ২৫ - ৯ = ১৬ \\
\therefore BE &= ৪ \text{ সেমি}
\end{aligned}$$

কেন্দ্র থেকে আঁকা লম্ব জ্যাকে সমদ্বিখণ্ডিত করে, তাই $AB = ২ \times BE = ২ \times ৪ = ৮$ সেমি।

**উত্তর:** ৮ সেমি। (উপপাদ্য ৩ অনুযায়ী, কেন্দ্র থেকে ৩ সেমি দূরের অন্য জ্যা $CD$-ও ৮ সেমি।)
:::
:::

::: formula ব্যাসার্ধ, জ্যা ও দূরত্বের সম্পর্ক
ব্যাসার্ধ $r$, জ্যা-এর দৈর্ঘ্য $l$ এবং কেন্দ্র থেকে জ্যা-এর দূরত্ব $p$ হলে (পিথাগোরাসের উপপাদ্য থেকে)

$$r^{২} = p^{২} + \left(\dfrac{l}{২}\right)^{২}$$

অর্থাৎ $(\text{ব্যাসার্ধ})^{২} = (\text{দূরত্ব})^{২} + (\text{অর্ধ-জ্যা})^{২}$।
:::

::: example উদাহরণ ৪ (পাঠ্যবইয়ের পৃষ্ঠা ১৫৩)
প্রমাণ করো যে, বৃত্তের ব্যাসই বৃহত্তম জ্যা।

::: sol
**বিশেষ নির্বচন:** মনে করি, $O$ কেন্দ্রবিশিষ্ট $ABDC$ একটি বৃত্ত। $AB$ ব্যাস এবং $CD$ ব্যাস ভিন্ন যেকোনো একটি জ্যা। প্রমাণ করতে হবে যে, $AB > CD$।

<svg viewBox="0 0 255 200" width="217" data-caption="চিত্র: AB ব্যাস, CD ব্যাস ভিন্ন যেকোনো জ্যা">
<circle cx="127" cy="105" r="80" fill="none" stroke="#1e293b" stroke-width="1.5"/>
<polygon points="127,105 77.7,42 180.5,45.5" fill="#fef3c7" stroke="none" stroke-width="0"/>
<line x1="47" y1="105" x2="207" y2="105" stroke="#1e293b" stroke-width="1.6"/>
<line x1="77.7" y1="42" x2="180.5" y2="45.5" stroke="#1e293b" stroke-width="1.6"/>
<line x1="127" y1="105" x2="77.7" y2="42" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<line x1="127" y1="105" x2="180.5" y2="45.5" stroke="#0f766e" stroke-width="1.4" stroke-dasharray="5,4"/>
<circle cx="127" cy="105" r="2.3" fill="#1e293b"/>
<circle cx="47" cy="105" r="2.3" fill="#1e293b"/>
<circle cx="207" cy="105" r="2.3" fill="#1e293b"/>
<circle cx="77.7" cy="42" r="2.3" fill="#1e293b"/>
<circle cx="180.5" cy="45.5" r="2.3" fill="#1e293b"/>
<text x="127" y="123" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">O</text>
<text x="36" y="110" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">A</text>
<text x="218" y="110" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">B</text>
<text x="68.7" y="38" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">C</text>
<text x="189.5" y="41.6" font-size="14" text-anchor="middle" fill="#1e293b" font-style="italic">D</text>
</svg>

**অঙ্কন:** $O, C$ এবং $O, D$ যোগ করি।

<p style="break-after:avoid"><strong>প্রমাণ:</strong></p>

<table style="break-inside:auto;width:100%"><colgroup><col style="width:57%"><col style="width:43%"></colgroup>
<thead><tr><th>ধাপ</th><th>যথার্থতা</th></tr></thead><tbody>
<tr style="break-inside:avoid"><td style="text-align:left">(১) $OA = OB = OC = OD$</td><td style="text-align:left">[একই বৃত্তের ব্যাসার্ধ]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(২) এখন $\triangle OCD$-এ<br>$OC + OD > CD$</td><td style="text-align:left">[ত্রিভুজের যেকোনো দুই বাহুর সমষ্টি তৃতীয় বাহু অপেক্ষা বৃহত্তর]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">(৩) বা, $OA + OB > CD$</td><td style="text-align:left">[ধাপ (১): $OC = OA$, $OD = OB$]</td></tr>
<tr style="break-inside:avoid"><td style="text-align:left">অর্থাৎ $AB > CD$ <strong>(প্রমাণিত)</strong></td><td style="text-align:left">[$OA + OB = AB$, কারণ $O$ ব্যাস $AB$-এর ওপর]</td></tr>
</tbody></table>

**সহজ কথায়:** $C$ থেকে $D$-তে যাওয়ার দুটি পথ ভাবো — সোজা পথ $CD$, আর কেন্দ্র ঘুরে পথ $C \to O \to D$। ঘুরপথ সব সময় সোজা পথের চেয়ে লম্বা। ঘুরপথের দৈর্ঘ্য = ব্যাসার্ধ + ব্যাসার্ধ = ব্যাস। তাই ব্যাস যেকোনো (ব্যাস নয় এমন) জ্যা-এর চেয়ে বড়।
:::
:::
