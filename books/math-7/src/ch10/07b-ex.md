::: q ১২
$ABC$ সমদ্বিবাহু ত্রিভুজের $AB=AC$, এর অভ্যন্তরে $D$ এমন একটি বিন্দু যেন $BDC$ সমদ্বিবাহু ত্রিভুজ হয়।

(ক) $\triangle CDE$ এর $\angle C=90^\circ$ এবং $CD=CE$ হলে, ত্রিভুজটি কী ধরনের তা কারণসহ লেখো।

(খ) প্রমাণ করো যে, $\angle ABC=\angle ACB$

(গ) দেখাও যে, $\triangle ABD\cong\triangle ACD$
:::
::: sol
$BDC$ সমদ্বিবাহু ত্রিভুজের ভূমি $BC$ এবং সমান বাহু দুটি $BD=CD$ ধরা হলো। (গ) অংশের জন্য এটিই দরকার।

::: fig চিত্র: $AB=AC$ এবং $BD=CD$
<svg viewBox="0 0 320 240" width="215">
<polygon points="160,30 60,220 260,220" class="fillA"/>
<line x1="60" y1="220" x2="160" y2="150" class=""/>
<line x1="260" y1="220" x2="160" y2="150" class=""/>
<line x1="104.7" y1="122.2" x2="115.3" y2="127.8" class=""/>
<line x1="204.7" y1="127.8" x2="215.3" y2="122.2" class=""/>
<line x1="111.4" y1="191.3" x2="104.5" y2="181.5" class=""/>
<line x1="115.5" y1="188.5" x2="108.6" y2="178.7" class=""/>
<line x1="215.5" y1="181.5" x2="208.6" y2="191.3" class=""/>
<line x1="211.4" y1="178.7" x2="204.5" y2="188.5" class=""/>
<text x="160" y="21" class="lbl" text-anchor="middle">A</text>
<text x="48" y="228" class="lbl" text-anchor="middle">B</text>
<text x="272" y="228" class="lbl" text-anchor="middle">C</text>
<text x="160" y="141" class="lbl" text-anchor="middle">D</text>
</svg>
:::

**(ক)** $\triangle CDE$ এ $\angle C=90^\circ$। একটি কোণ সমকোণ, তাই ত্রিভুজটি সমকোণী।

আবার $CD=CE$। দুটি বাহু সমান, তাই ত্রিভুজটি সমদ্বিবাহু।

::: fig চিত্র: সমকোণী সমদ্বিবাহু ত্রিভুজ $CDE$
<svg viewBox="0 0 240 200" width="165">
<polygon points="60,170 60,50 180,170" class="fillB"/>
<path d="M60 159 L71 159 L71 170" class="thin"/>
<line x1="66" y1="110" x2="54" y2="110" class=""/>
<line x1="120" y1="176" x2="120" y2="164" class=""/>
<path d="M60 70 A20 20 0 0 0 74.1 64.1" class="arc"/>
<path d="M160 170 A20 20 0 0 1 165.9 155.9" class="arc"/>
<text x="48" y="182" class="lbl" text-anchor="middle">C</text>
<text x="56" y="41" class="lbl" text-anchor="middle">D</text>
<text x="192" y="182" class="lbl" text-anchor="middle">E</text>
<text x="65" y="90" class="num" text-anchor="start">45°</text>
<text x="138" y="160" class="num" text-anchor="middle">45°</text>
</svg>
:::

সমান বাহুর বিপরীত কোণ সমান বলে $\angle D=\angle E$। আর $\angle D+\angle E=180^\circ-90^\circ=90^\circ$। তাই $\angle D=\angle E=45^\circ$।

**উত্তর:** $\triangle CDE$ একটি **সমকোণী সমদ্বিবাহু** ত্রিভুজ।

**(খ)**

::: fig চিত্র: $\angle BAC$ এর সমদ্বিখণ্ডক $AM$
<svg viewBox="0 0 320 245" width="270" class="anim">
<polygon points="160,30 60,220 260,220" pathLength="1" class="draw s1"/>
<line x1="104.7" y1="122.2" x2="115.3" y2="127.8" class="s2"/>
<line x1="204.7" y1="127.8" x2="215.3" y2="122.2" class="s2"/>
<line x1="160" y1="30" x2="160" y2="220" class="dash aux s3"/>
<path d="M145.1 58.3 A32 32 0 0 0 160 62" class="arc s3"/>
<path d="M160 68 A38 38 0 0 0 177.7 63.6" class="arc s3"/>
<path d="M82 220 A22 22 0 0 0 70.2 200.5" class="arc s4"/>
<path d="M238 220 A22 22 0 0 1 249.8 200.5" class="arc s4"/>
<text x="160" y="21" class="lbl s1" text-anchor="middle">A</text>
<text x="48" y="228" class="lbl s1" text-anchor="middle">B</text>
<text x="272" y="228" class="lbl s1" text-anchor="middle">C</text>
<text x="160" y="237" class="lbl s3" text-anchor="middle">M</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এ $AB=AC$। প্রমাণ করতে হবে যে, $\angle ABC=\angle ACB$।

**অঙ্কন:** $\angle BAC$ এর সমদ্বিখণ্ডক $AM$ আঁকি, যা $BC$ কে $M$ বিন্দুতে ছেদ করে।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABM$ ও $\triangle ACM$ এ $AB=AC$ | দেওয়া আছে |
| ২. $AM=AM$ | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle BAM=$ অন্তর্ভুক্ত $\angle CAM$ | $AM$ কোণটির সমদ্বিখণ্ডক |
| ৪. $\therefore \triangle ABM\cong\triangle ACM$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore \angle ABM=\angle ACM$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |

অর্থাৎ $\angle ABC=\angle ACB$। **(প্রমাণিত)**

**(গ)** $A$ ও $D$ যোগ করি।

::: fig চিত্র: $\triangle ABD$ ও $\triangle ACD$
<svg viewBox="0 0 320 240" width="280" class="anim">
<polygon points="160,30 60,220 160,150" class="fillA s4"/>
<polygon points="160,30 260,220 160,150" class="fillB s4"/>
<polygon points="160,30 60,220 260,220" pathLength="1" class="draw s1"/>
<line x1="104.7" y1="122.2" x2="115.3" y2="127.8" class="s1"/>
<line x1="204.7" y1="127.8" x2="215.3" y2="122.2" class="s1"/>
<line x1="60" y1="220" x2="160" y2="150" pathLength="1" class="draw s2"/>
<line x1="260" y1="220" x2="160" y2="150" pathLength="1" class="draw s2"/>
<line x1="111.4" y1="191.3" x2="104.5" y2="181.5" class="s2"/>
<line x1="115.5" y1="188.5" x2="108.6" y2="178.7" class="s2"/>
<line x1="215.5" y1="181.5" x2="208.6" y2="191.3" class="s2"/>
<line x1="211.4" y1="178.7" x2="204.5" y2="188.5" class="s2"/>
<line x1="160" y1="30" x2="160" y2="150" pathLength="1" class="draw aux s3"/>
<text x="160" y="21" class="lbl" text-anchor="middle">A</text>
<text x="48" y="228" class="lbl" text-anchor="middle">B</text>
<text x="272" y="228" class="lbl" text-anchor="middle">C</text>
<text x="160" y="168" class="lbl s2" text-anchor="middle">D</text>
</svg>
:::

**বিশেষ নির্বচন:** $AB=AC$ এবং $BD=CD$। দেখাতে হবে যে, $\triangle ABD\cong\triangle ACD$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ ও $\triangle ACD$ এ $AB=AC$ | দেওয়া আছে |
| ২. $BD=CD$ | $BDC$ সমদ্বিবাহু ত্রিভুজ |
| ৩. $AD=AD$ | সাধারণ বাহু |
| ৪. $\therefore \triangle ABD\cong\triangle ACD$ | বাহু-বাহু-বাহু উপপাদ্য |

**(দেখানো হলো)**
:::

::: q ১৩
$\triangle ABC$ এ $AB=AC$ এবং $BE$ ও $CF$ যথাক্রমে $AC$ ও $AB$ এর উপর লম্ব।

(ক) $\triangle PQR$ এর $\angle P=60^\circ$ এবং $PQ=PR$ হলে, ত্রিভুজটি কী ধরনের তা কারণসহ লেখো।

(খ) দেখাও যে, $\angle B=\angle C$

(গ) প্রমাণ করো যে, $BE=CF$
:::
::: sol
**(ক)** আগে কোণগুলো বের করি।

::: fig চিত্র: $\triangle PQR$; $RT$ হলো $\angle R$ এর সমদ্বিখণ্ডক
<svg viewBox="0 0 260 225" width="190">
<polygon points="130,51.4 50,190 210,190" class="fillB"/>
<line x1="210" y1="190" x2="90" y2="120.7" class="dash aux"/>
<line x1="100.8" y1="90" x2="111.2" y2="96" class=""/>
<line x1="148.8" y1="96" x2="159.2" y2="90" class=""/>
<path d="M121 67 A18 18 0 0 0 139 67" class="arc"/>
<path d="M68 190 A18 18 0 0 0 59 174.4" class="arc"/>
<text x="130" y="42.4" class="lbl" text-anchor="middle">P</text>
<text x="40" y="204" class="lbl" text-anchor="middle">Q</text>
<text x="220" y="204" class="lbl" text-anchor="middle">R</text>
<text x="77" y="120.7" class="lbl" text-anchor="middle">T</text>
<text x="130" y="92" class="num" text-anchor="middle">60°</text>
<text x="82" y="180" class="num" text-anchor="middle">60°</text>
</svg>
:::

$PQ=PR$ বলে তাদের বিপরীত কোণ দুটি সমান, অর্থাৎ $\angle R=\angle Q$।

$$\begin{aligned}
\angle P+\angle Q+\angle R &= 180^\circ \\
60^\circ+\angle Q+\angle Q &= 180^\circ \\
2\angle Q &= 120^\circ \\
\angle Q &= 60^\circ
\end{aligned}$$

$\therefore \angle P=\angle Q=\angle R=60^\circ$।

এবার দেখি বাহুগুলোও সমান কি না। $\angle R$ এর সমদ্বিখণ্ডক $RT$ আঁকি, যা $PQ$ কে $T$ বিন্দুতে ছেদ করে। $\triangle PRT$ ও $\triangle QRT$ এ

- $\angle P=\angle Q$ [প্রত্যেকে $60^\circ$]
- $\angle PRT=\angle QRT$ [$RT$ সমদ্বিখণ্ডক]
- $RT=RT$ [সাধারণ বাহু]

দুই কোণ ও অনুরূপ এক বাহু সমান, তাই $\triangle PRT\cong\triangle QRT$। সুতরাং $PR=QR$। আবার $PQ=PR$ দেওয়া আছে। অতএব $PQ=PR=QR$।

**উত্তর:** $\triangle PQR$ একটি **সমবাহু** ত্রিভুজ, কারণ এর তিনটি বাহুই সমান (এবং প্রতিটি কোণ $60^\circ$)।

**(খ)** $\angle BAC$ এর সমদ্বিখণ্ডক $AM$ আঁকি, যা $BC$ কে $M$ বিন্দুতে ছেদ করে। (চিত্র ১২ নং প্রশ্নের (খ) অংশের মতো।)

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABM$ ও $\triangle ACM$ এ $AB=AC$ | দেওয়া আছে |
| ২. $AM=AM$ | সাধারণ বাহু |
| ৩. অন্তর্ভুক্ত $\angle BAM=$ অন্তর্ভুক্ত $\angle CAM$ | $AM$ কোণটির সমদ্বিখণ্ডক |
| ৪. $\therefore \triangle ABM\cong\triangle ACM$ | বাহু-কোণ-বাহু উপপাদ্য |
| ৫. $\therefore \angle ABM=\angle ACM$ | সর্বসম ত্রিভুজের অনুরূপ কোণ |

অর্থাৎ $\angle B=\angle C$। **(দেখানো হলো)**

**(গ)** যে দুটি ত্রিভুজে $BE$ ও $CF$ বাহু আছে, সেই $\triangle BEC$ ও $\triangle CFB$ তুলনা করব।

::: fig চিত্র: $AB=AC$, $BE\perp AC$, $CF\perp AB$; $\triangle BEC$ ও $\triangle CFB$ এর সাধারণ বাহু $BC$
<svg viewBox="0 0 320 245" width="290" class="anim">
<polygon points="160,30 65,225 255,225" pathLength="1" class="draw s1"/>
<line x1="65" y1="225" x2="218.6" y2="150.2" pathLength="1" class="draw aux s2"/>
<line x1="255" y1="225" x2="101.4" y2="150.2" pathLength="1" class="draw hl s2"/>
<path d="M222.9 159.2 L213.9 163.6 L209.6 154.6" class="thin s3"/>
<path d="M97.1 159.2 L106.1 163.6 L110.4 154.6" class="thin s3"/>
<path d="M89 225 A24 24 0 0 0 75.5 203.4" class="arc s4"/>
<path d="M231 225 A24 24 0 0 1 244.5 203.4" class="arc s4"/>
<line x1="65" y1="225" x2="255" y2="225" pathLength="1" class="draw thick sC s5"/>
<text x="160" y="21" class="lbl" text-anchor="middle">A</text>
<text x="53" y="233" class="lbl" text-anchor="middle">B</text>
<text x="267" y="233" class="lbl" text-anchor="middle">C</text>
<text x="230.6" y="146.2" class="lbl s2" text-anchor="middle">E</text>
<text x="89.4" y="146.2" class="lbl s2" text-anchor="middle">F</text>
</svg>
:::

**বিশেষ নির্বচন:** $\triangle ABC$ এ $AB=AC$, $BE\perp AC$ এবং $CF\perp AB$। প্রমাণ করতে হবে যে, $BE=CF$।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle BEC$ ও $\triangle CFB$ এ $\angle BEC=\angle CFB$ | প্রত্যেকে এক সমকোণ, কারণ $BE\perp AC$ ও $CF\perp AB$ |
| ২. $\angle BCE=\angle CBF$ | (খ) থেকে $\angle C=\angle B$ |
| ৩. $BC=CB$ | সাধারণ বাহু; দুই ত্রিভুজেই সমকোণের বিপরীত বাহু |
| ৪. $\therefore \triangle BEC\cong\triangle CFB$ | দুই কোণ ও অনুরূপ এক বাহু সমান (উপপাদ্য ৪ এর অনুসিদ্ধান্ত) |
| ৫. $\therefore BE=CF$ | সর্বসম ত্রিভুজের অনুরূপ বাহু |

**(প্রমাণিত)**
:::
