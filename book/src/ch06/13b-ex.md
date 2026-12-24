#### সৃজনশীল প্রশ্ন

::: q ৫
$ABC$ ত্রিভুজের $\angle A=$ এক সমকোণ। $BC$ বাহুর মধ্যবিন্দু $D$।

(ক) $\angle DEF$ ও $\angle PEF$ কোণদ্বয় পরস্পর সন্নিহিত ও পূরক কোণ হলে, চিত্র অঙ্কন করে কোণদ্বয় চিহ্নিত করো।

(খ) দেখাও যে, $AB+AC>2AD$

(গ) প্রমাণ করো যে, $AD=\dfrac12BC$
:::
::: sol
**(ক)** দুটি কোণ *সন্নিহিত* হলে তাদের শীর্ষ এক, একটি বাহু সাধারণ এবং কোণ দুটি সাধারণ বাহুর দুই পাশে থাকে। *পূরক* হলে তাদের সমষ্টি $90^\circ$। এখানে শীর্ষ $E$ এবং সাধারণ বাহু $EF$।

১. $\angle DEP=90^\circ$ আঁকি।

২. $\angle DEP$-এর ভেতরে যেকোনো রশ্মি $EF$ আঁকি।

::: fig চিত্র: সন্নিহিত ও পূরক কোণ $\angle DEF$ ও $\angle PEF$
<svg viewBox="0 0 270 225" width="250" class="anim">
<line x1="60.0" y1="190.0" x2="230.0" y2="190.0" pathLength="1" class="arrow draw s1"/>
<line x1="60.0" y1="190.0" x2="60.0" y2="30.0" pathLength="1" class="arrow draw s1"/>
<line x1="60.0" y1="190.0" x2="194.0" y2="85.3" pathLength="1" class="hl arrow draw s2"/>
<path d="M 74.0 190.0 L 74.0 176.0 L 60.0 176.0" class="thin s1"/>
<path d="M 102.0 190.0 A 42 42 0 0 0 93.1 164.1" class="arc s3"/>
<path d="M 86.8 169.1 A 34 34 0 0 0 60.0 156.0" class="arc aux s4"/>
<text x="48.0" y="205.0" class="lbl" text-anchor="middle">E</text>
<text x="242.0" y="195.0" class="lbl s1" text-anchor="middle">D</text>
<text x="46.0" y="37.0" class="lbl s1" text-anchor="middle">P</text>
<text x="206.0" y="86.3" class="lbl s2" text-anchor="middle">F</text>
<text x="114.8" y="176.1" class="bn tB b big s3" text-anchor="middle">১</text>
<text x="81.9" y="150.1" class="bn tA b big s4" text-anchor="middle">২</text>
</svg>
:::

তাহলে $\angle DEF$ (১ নং) ও $\angle PEF$ (২ নং) সন্নিহিত, এবং $\angle DEF+\angle PEF=\angle DEP=90^\circ$ বলে তারা পূরকও।

*(এই অংশের $D$ বিন্দুর সাথে উদ্দীপকের $D$ বিন্দুর কোনো সম্পর্ক নেই।)*

**(খ)** **বিশেষ নির্বচন:** $\triangle ABC$-এ $\angle A=$ এক সমকোণ এবং $BC$-এর মধ্যবিন্দু $D$, অর্থাৎ $BD=CD$। $A$, $D$ যোগ করা হলো। দেখাতে হবে যে, $AB+AC>2AD$।

**অঙ্কন:** $AD$-কে $N$ পর্যন্ত বর্ধিত করি যেন $DN=AD$ হয়। $C$, $N$ যোগ করি।

::: fig চিত্র: $AD$-কে $N$ পর্যন্ত বর্ধিত, $DN=AD$
<svg viewBox="0 0 320 230" width="300" class="anim">
<polygon points="60.0,190.0 60.0,60.0 260.0,190.0" class="fillA"/>
<line x1="60.0" y1="190.0" x2="160.0" y2="125.0" pathLength="1" class="hl draw s1"/>
<line x1="160.0" y1="125.0" x2="260.0" y2="60.0" class="aux dash s2"/>
<line x1="260.0" y1="190.0" x2="260.0" y2="60.0" pathLength="1" class="aux draw s3"/>
<path d="M 60.0 179.0 L 71.0 179.0 L 71.0 190.0" class="thin"/>
<circle cx="160.0" cy="125.0" r="2.5" class="dot s1"/>
<text x="48.0" y="203.0" class="lbl" text-anchor="middle">A</text>
<text x="48.0" y="59.0" class="lbl" text-anchor="middle">B</text>
<text x="272.0" y="203.0" class="lbl" text-anchor="middle">C</text>
<text x="272.0" y="59.0" class="lbl s2" text-anchor="middle">N</text>
<text x="160.0" y="114.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="107.3" y1="96.7" x2="112.7" y2="88.3" class="thin s1"/>
<line x1="207.3" y1="161.7" x2="212.7" y2="153.3" class="thin s1"/>
<line x1="110.6" y1="163.1" x2="105.2" y2="154.7" class="thin s2"/>
<line x1="114.8" y1="160.3" x2="109.4" y2="151.9" class="thin s2"/>
<line x1="210.6" y1="98.1" x2="205.2" y2="89.7" class="thin s2"/>
<line x1="214.8" y1="95.3" x2="209.4" y2="86.9" class="thin s2"/>
<path d="M 146.6 133.7 A 16 16 0 0 1 146.6 116.3" class="arc s4"/>
<path d="M 173.4 116.3 A 16 16 0 0 1 173.4 133.7" class="arc s4"/>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$ ও $\triangle NCD$-এ $BD=CD$ | $D$, $BC$-এর মধ্যবিন্দু |
| ২. $AD=ND$ | অঙ্কন অনুসারে |
| ৩. অন্তর্ভুক্ত $\angle ADB=$ অন্তর্ভুক্ত $\angle NDC$ | বিপ্রতীপ কোণ |
| ৪. $\therefore \triangle ABD\cong\triangle NCD$, তাই $AB=NC$ | বাহু-কোণ-বাহু (উপপাদ্য ৫) |

এবার $\triangle ACN$-এর দুই বাহুর সমষ্টি দেখি।

| ধাপ | যথার্থতা |
|:---|:---|
| ৫. $\triangle ACN$-এ $NC+AC>AN$ | দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড় (উপপাদ্য ১৩) |
| ৬. $\therefore AB+AC>AN$ | ধাপ ৪ থেকে $NC=AB$ |
| ৭. $AN=AD+DN=2AD$ | ধাপ ২ |
| ৮. $\therefore AB+AC>2AD$ | ধাপ ৬ ও ৭ **(দেখানো হলো)** |

**(গ)** **বিশেষ নির্বচন:** $\triangle ABC$-এ $\angle BAC=90^\circ$ এবং $BD=CD$। প্রমাণ করতে হবে যে, $AD=\dfrac12BC$।

**অঙ্কন:** (খ)-এর মতোই $AD$-কে $N$ পর্যন্ত বর্ধিত করি যেন $DN=AD$ হয়, এবং $C$, $N$ যোগ করি।

::: fig চিত্র: $AB\parallel NC$, তাই $\angle NCA=90^\circ$
<svg viewBox="0 0 320 230" width="300" class="anim">
<polygon points="60.0,190.0 60.0,60.0 260.0,190.0" class="fillA"/>
<line x1="60.0" y1="190.0" x2="160.0" y2="125.0" pathLength="1" class="hl draw s1"/>
<line x1="160.0" y1="125.0" x2="260.0" y2="60.0" class="aux dash s2"/>
<line x1="260.0" y1="190.0" x2="260.0" y2="60.0" pathLength="1" class="aux draw s3"/>
<path d="M 60.0 179.0 L 71.0 179.0 L 71.0 190.0" class="thin"/>
<circle cx="160.0" cy="125.0" r="2.5" class="dot s1"/>
<text x="48.0" y="203.0" class="lbl" text-anchor="middle">A</text>
<text x="48.0" y="59.0" class="lbl" text-anchor="middle">B</text>
<text x="272.0" y="203.0" class="lbl" text-anchor="middle">C</text>
<text x="272.0" y="59.0" class="lbl s2" text-anchor="middle">N</text>
<text x="160.0" y="114.0" class="lbl s1" text-anchor="middle">D</text>
<line x1="107.3" y1="96.7" x2="112.7" y2="88.3" class="thin s1"/>
<line x1="207.3" y1="161.7" x2="212.7" y2="153.3" class="thin s1"/>
<line x1="110.6" y1="163.1" x2="105.2" y2="154.7" class="thin s2"/>
<line x1="114.8" y1="160.3" x2="109.4" y2="151.9" class="thin s2"/>
<line x1="210.6" y1="98.1" x2="205.2" y2="89.7" class="thin s2"/>
<line x1="214.8" y1="95.3" x2="209.4" y2="86.9" class="thin s2"/>
<path d="M 60.0 84.0 A 24 24 0 0 0 80.1 73.1" class="arc s4"/>
<path d="M 260.0 166.0 A 24 24 0 0 0 239.9 176.9" class="arc s4"/>
<path d="M 249.0 190.0 L 249.0 179.0 L 260.0 179.0" class="thin hl s5"/>
<line x1="65.0" y1="130.0" x2="55.0" y2="130.0" class="thin s5"/>
<line x1="65.0" y1="125.0" x2="55.0" y2="125.0" class="thin s5"/>
<line x1="65.0" y1="120.0" x2="55.0" y2="120.0" class="thin s5"/>
<line x1="265.0" y1="130.0" x2="255.0" y2="130.0" class="thin s5"/>
<line x1="265.0" y1="125.0" x2="255.0" y2="125.0" class="thin s5"/>
<line x1="265.0" y1="120.0" x2="255.0" y2="120.0" class="thin s5"/>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD\cong\triangle NCD$ | (খ)-এর ধাপ ১–৪ |
| ২. $\therefore AB=NC$ এবং $\angle ABD=\angle NCD$ | সর্বসম ত্রিভুজের অনুরূপ বাহু ও কোণ |
| ৩. $\therefore AB\parallel NC$ | সমান একান্তর কোণ ($BC$ ছেদক) |
| ৪. $\angle BAC+\angle NCA=180^\circ$ | $AC$ ছেদকের একই পাশের অন্তঃস্থ কোণ |
| ৫. $\therefore \angle NCA=180^\circ-90^\circ=90^\circ$ | $\angle BAC=90^\circ$ |

এবার $\triangle ABC$ ও $\triangle CNA$ তুলনা করি।

| ধাপ | যথার্থতা |
|:---|:---|
| ৬. $\triangle ABC$ ও $\triangle CNA$-এ $AB=CN$, $AC=CA$ | ধাপ ২; সাধারণ বাহু |
| ৭. অন্তর্ভুক্ত $\angle BAC=$ অন্তর্ভুক্ত $\angle NCA$ | প্রত্যেকে $90^\circ$ |
| ৮. $\therefore \triangle ABC\cong\triangle CNA$, তাই $BC=NA$ | বাহু-কোণ-বাহু (উপপাদ্য ৫) |
| ৯. $BC=2AD$ | $AN=AD+DN=2AD$ |
| ১০. $\therefore AD=\dfrac12BC$ | উভয়পক্ষকে $2$ দিয়ে ভাগ করে **(প্রমাণিত)** |

::: tip
(খ)-এর প্রমাণে $\angle A=90^\circ$ কোথাও লাগেনি; তাই $AB+AC>2AD$ যেকোনো ত্রিভুজের মধ্যমার জন্য সত্য। কিন্তু (গ) শুধু সমকোণী ত্রিভুজে সত্য।
:::
:::

::: q ৬
$\triangle ABC$-এর $D$ ও $E$ যথাক্রমে $AB$ ও $AC$-এর মধ্যবিন্দু এবং $\angle B$ ও $\angle C$-এর সমদ্বিখণ্ডকদ্বয় $O$ বিন্দুতে মিলিত হয়েছে।

(ক) $\triangle PQR$ সমবাহু ত্রিভুজের $QR$ বাহুকে $S$ পর্যন্ত বর্ধিত করা হলে $R$ বিন্দুতে উৎপন্ন সন্নিহিত অন্তঃস্থ কোণের পরিমাণ নির্ণয় করো।

(খ) প্রমাণ করো যে, $DE\parallel BC$ এবং $DE=\dfrac12BC$

(গ) প্রমাণ করো যে, $\angle BOC=90^\circ+\dfrac12\angle A$
:::
::: sol
**(ক)** $QR$-কে $S$ পর্যন্ত বর্ধিত করায় $R$ বিন্দুতে বহিঃস্থ কোণ $\angle PRS$; তার সন্নিহিত অন্তঃস্থ কোণ $\angle PRQ$।

::: fig চিত্র: সমবাহু $\triangle PQR$-এর $QR$ বাহু $S$ পর্যন্ত বর্ধিত
<svg viewBox="0 0 330 195" width="310" class="anim">
<polygon points="115.0,35.0 40.0,164.9 190.0,164.9" class="fillA"/>
<line x1="190.0" y1="164.9" x2="300.0" y2="164.9" pathLength="1" class="arrow draw s1"/>
<text x="115.0" y="26.0" class="lbl" text-anchor="middle">P</text>
<text x="34.0" y="185.9" class="lbl" text-anchor="middle">Q</text>
<text x="190.0" y="185.9" class="lbl" text-anchor="middle">R</text>
<text x="300.0" y="185.9" class="lbl s1" text-anchor="middle">S</text>
<path d="M 179.0 145.9 A 22 22 0 0 1 212.0 164.9" class="arc s2"/>
<text x="211.0" y="133.5" class="num s2" text-anchor="middle">120°</text>
<path d="M 164.0 164.9 A 26 26 0 0 1 177.0 142.4" class="arc s3"/>
<text x="151.9" y="147.9" class="num tB b s3" text-anchor="middle">60°</text>
<line x1="73.2" y1="97.5" x2="81.8" y2="102.5" class="thin"/>
<line x1="115.0" y1="169.9" x2="115.0" y2="159.9" class="thin"/>
<line x1="156.8" y1="97.5" x2="148.2" y2="102.5" class="thin"/>
</svg>
:::

$PQ=QR=RP$ বলে ত্রিভুজটির তিনটি কোণই সমান (উপপাদ্য ৬)। তিন কোণের সমষ্টি $180^\circ$, তাই

$$3\angle PRQ=180^\circ \quad\Rightarrow\quad \angle PRQ=60^\circ$$

**উত্তর:** সন্নিহিত অন্তঃস্থ কোণ $\angle PRQ=60^\circ$। (আর বহিঃস্থ $\angle PRS=180^\circ-60^\circ=120^\circ$।)

**(খ)** **বিশেষ নির্বচন:** $\triangle ABC$-এ $AB$ ও $AC$-এর মধ্যবিন্দু যথাক্রমে $D$ ও $E$। $D$, $E$ যোগ করা হলো। প্রমাণ করতে হবে যে, $DE\parallel BC$ এবং $DE=\dfrac12BC$।

**অঙ্কন:** $DE$-কে $F$ পর্যন্ত বর্ধিত করি যেন $EF=DE$ হয়। $C$, $F$ যোগ করি।

::: fig চিত্র: $EF=DE$ এবং $CF$ যোগ করা হলো
<svg viewBox="0 0 330 230" width="310" class="anim">
<polygon points="130.0,35.0 50.0,195.0 250.0,195.0" class="fillA"/>
<line x1="90.0" y1="115.0" x2="190.0" y2="115.0" pathLength="1" class="hl draw s1"/>
<line x1="190.0" y1="115.0" x2="290.0" y2="115.0" class="aux dash s2"/>
<line x1="250.0" y1="195.0" x2="290.0" y2="115.0" pathLength="1" class="aux draw s3"/>
<line x1="105.5" y1="72.8" x2="114.5" y2="77.2" class="thin"/>
<line x1="65.5" y1="152.8" x2="74.5" y2="157.2" class="thin"/>
<line x1="154.5" y1="76.0" x2="162.5" y2="70.0" class="thin"/>
<line x1="157.5" y1="80.0" x2="165.5" y2="74.0" class="thin"/>
<line x1="214.5" y1="156.0" x2="222.5" y2="150.0" class="thin"/>
<line x1="217.5" y1="160.0" x2="225.5" y2="154.0" class="thin"/>
<line x1="135.0" y1="120.0" x2="135.0" y2="110.0" class="thin s2"/>
<line x1="140.0" y1="120.0" x2="140.0" y2="110.0" class="thin s2"/>
<line x1="145.0" y1="120.0" x2="145.0" y2="110.0" class="thin s2"/>
<line x1="235.0" y1="120.0" x2="235.0" y2="110.0" class="thin s2"/>
<line x1="240.0" y1="120.0" x2="240.0" y2="110.0" class="thin s2"/>
<line x1="245.0" y1="120.0" x2="245.0" y2="110.0" class="thin s2"/>
<path d="M 174.0 115.0 A 16 16 0 0 1 180.4 102.2" class="arc s4"/>
<path d="M 206.0 115.0 A 16 16 0 0 1 199.6 127.8" class="arc s4"/>
<text x="130.0" y="26.0" class="lbl" text-anchor="middle">A</text>
<text x="38.0" y="208.0" class="lbl" text-anchor="middle">B</text>
<text x="258.0" y="214.0" class="lbl" text-anchor="middle">C</text>
<text x="76.0" y="116.0" class="lbl s1" text-anchor="middle">D</text>
<text x="200.0" y="106.0" class="lbl s1" text-anchor="middle">E</text>
<text x="304.0" y="120.0" class="lbl s2" text-anchor="middle">F</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ADE$ ও $\triangle CFE$-এ $AE=CE$ | $E$, $AC$-এর মধ্যবিন্দু |
| ২. $DE=FE$ | অঙ্কন অনুসারে |
| ৩. অন্তর্ভুক্ত $\angle AED=$ অন্তর্ভুক্ত $\angle CEF$ | বিপ্রতীপ কোণ |
| ৪. $\therefore \triangle ADE\cong\triangle CFE$ | বাহু-কোণ-বাহু (উপপাদ্য ৫) |
| ৫. $\therefore AD=CF$ এবং $\angle ADE=\angle CFE$ | সর্বসম ত্রিভুজের অনুরূপ বাহু ও কোণ |
| ৬. $\therefore AD\parallel CF$, অর্থাৎ $BD\parallel CF$ | $\angle ADE$ ও $\angle CFE$ সমান একান্তর কোণ ($DF$ ছেদক) |

এবার দেখাই যে $BDFC$ একটি সামান্তরিক।

| ধাপ | যথার্থতা |
|:---|:---|
| ৭. $BD=AD=CF$ | $D$, $AB$-এর মধ্যবিন্দু; ধাপ ৫ |
| ৮. $\therefore BDFC$ একটি সামান্তরিক | $BD$ ও $CF$ সমান ও সমান্তরাল |
| ৯. $\therefore DF\parallel BC$, অর্থাৎ $DE\parallel BC$ | সামান্তরিকের বিপরীত বাহু সমান্তরাল |
| ১০. $DF=BC$ | সামান্তরিকের বিপরীত বাহু সমান |
| ১১. $DF=DE+EF=2DE$, তাই $2DE=BC$ | ধাপ ২ |
| ১২. $\therefore DE\parallel BC$ এবং $DE=\dfrac12BC$ | ধাপ ৯ ও ১১ **(প্রমাণিত)** |

**(গ)** **বিশেষ নির্বচন:** $\triangle ABC$-এর $\angle B$ ও $\angle C$-এর সমদ্বিখণ্ডক $BO$ ও $CO$ পরস্পর $O$ বিন্দুতে মিলিত হয়েছে। প্রমাণ করতে হবে যে, $\angle BOC=90^\circ+\dfrac12\angle A$।

::: fig চিত্র: $\angle B$ ও $\angle C$-এর সমদ্বিখণ্ডক $O$ বিন্দুতে মিলিত
<svg viewBox="0 0 330 235" width="310" class="anim">
<polygon points="140.0,30.0 40.0,200.0 290.0,200.0" class="fillA"/>
<line x1="40.0" y1="200.0" x2="150.3" y2="136.9" pathLength="1" class="hl draw s1"/>
<line x1="290.0" y1="200.0" x2="150.3" y2="136.9" pathLength="1" class="aux draw s2"/>
<circle cx="150.3" cy="136.9" r="2.5" class="dot s2"/>
<path d="M 74.0 200.0 A 34 34 0 0 0 69.5 183.1" class="arc s1"/>
<path d="M 74.7 180.1 A 40 40 0 0 0 60.3 165.5" class="arc s1"/>
<path d="M 252.0 200.0 A 38 38 0 0 1 255.4 184.4" class="arc aux s2"/>
<path d="M 249.9 181.9 A 44 44 0 0 1 260.9 167.0" class="arc aux s2"/>
<path d="M 136.4 144.9 A 16 16 0 0 0 164.8 143.5" class="arc s3"/>
<text x="140.0" y="21.0" class="lbl" text-anchor="middle">A</text>
<text x="28.0" y="213.0" class="lbl" text-anchor="middle">B</text>
<text x="302.0" y="213.0" class="lbl" text-anchor="middle">C</text>
<text x="150.3" y="127.9" class="lbl s2" text-anchor="middle">O</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle OBC=\dfrac12\angle B$, $\angle OCB=\dfrac12\angle C$ | $BO$ ও $CO$ সমদ্বিখণ্ডক |
| ২. $\angle A+\angle B+\angle C=180^\circ$ | ত্রিভুজের তিন কোণের সমষ্টি (উপপাদ্য ৪) |
| ৩. $\dfrac12\angle B+\dfrac12\angle C=90^\circ-\dfrac12\angle A$ | ধাপ ২-কে $2$ দিয়ে ভাগ করে পক্ষান্তর |
| ৪. $\angle BOC+\angle OBC+\angle OCB=180^\circ$ | $\triangle BOC$-এ উপপাদ্য ৪ |
| ৫. $\angle BOC=180^\circ-\left(\dfrac12\angle B+\dfrac12\angle C\right)$ | ধাপ ১ ও ৪ |
| ৬. $\angle BOC=180^\circ-\left(90^\circ-\dfrac12\angle A\right)$ | ধাপ ৩ বসিয়ে |
| ৭. $\therefore \angle BOC=90^\circ+\dfrac12\angle A$ | সরল করে **(প্রমাণিত)** |

::: tip
সংখ্যা দিয়ে মিলিয়ে নাও: $\angle A=60^\circ$ হলে $\angle BOC=90^\circ+30^\circ=120^\circ$। $\angle BOC$ সবসময় $90^\circ$-এর চেয়ে বড়, অর্থাৎ স্থূলকোণ।
:::
:::

#### সংক্ষিপ্ত-উত্তর প্রশ্ন

::: q ৭
(ক) $\triangle ABC$-এ $AB=AC$, $\angle BAC=80^\circ$ এবং $BC$-কে $D$ পর্যন্ত বর্ধিত করা হলে, $\angle ACD$ নির্ণয় করো।

(খ) $\triangle PQR$-এ $PQ=PR$ এবং $QR$, $PR$ ও $PQ$ বাহুর মধ্যবিন্দু যথাক্রমে $D$, $E$ ও $F$ হলে দেখাও যে, $DE=DF$।

(গ) $\angle C$ ও $\angle D$ পরস্পর সম্পূরক এবং $\angle C-\angle D=60^\circ$ হলে, $\angle C$-এর মান নির্ণয় করো।

(ঘ) $\triangle ABC$-এর $BC$ বাহুর ওপর যেকোনো বিন্দু $D$ হলে প্রমাণ করো যে, $AB+BC+AC>2AD$।
:::
::: sol
**(ক)** $AB=AC$ বলে $\angle ABC=\angle ACB$ (উপপাদ্য ৬)।

::: fig চিত্র: $AB=AC$, $BC$ বাহু $D$ পর্যন্ত বর্ধিত
<svg viewBox="0 0 380 210" width="340" class="anim">
<polygon points="140.0,35.0 22.5,175.0 257.5,175.0" class="fillA"/>
<line x1="257.5" y1="175.0" x2="357.5" y2="175.0" pathLength="1" class="arrow draw s1"/>
<line x1="77.4" y1="101.8" x2="85.1" y2="108.2" class="thin"/>
<line x1="194.9" y1="108.2" x2="202.6" y2="101.8" class="thin"/>
<path d="M 125.9 51.9 A 22 22 0 0 0 154.1 51.9" class="arc"/>
<text x="140.0" y="78.0" class="num" text-anchor="middle">80°</text>
<path d="M 38.0 156.6 A 24 24 0 0 1 46.5 175.0" class="arc s2"/>
<path d="M 242.0 156.6 A 24 24 0 0 0 233.5 175.0" class="arc s2"/>
<text x="60.6" y="162.3" class="num s2" text-anchor="middle">50°</text>
<text x="219.4" y="162.3" class="num s2" text-anchor="middle">50°</text>
<path d="M 244.6 159.7 A 20 20 0 0 1 277.5 175.0" class="arc s3"/>
<text x="274.4" y="143.7" class="num tB b s3" text-anchor="middle">130°</text>
<text x="140.0" y="26.0" class="lbl" text-anchor="middle">A</text>
<text x="16.5" y="196.0" class="lbl" text-anchor="middle">B</text>
<text x="257.5" y="196.0" class="lbl" text-anchor="middle">C</text>
<text x="357.5" y="196.0" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

ত্রিভুজের তিন কোণের সমষ্টি $180^\circ$, তাই

$$\begin{aligned}
\angle BAC+\angle ABC+\angle ACB &= 180^\circ \\
80^\circ+2\angle ABC &= 180^\circ \\
2\angle ABC &= 100^\circ \\
\angle ABC &= 50^\circ
\end{aligned}$$

বহিঃস্থ $\angle ACD$ বিপরীত অন্তঃস্থ কোণ দুটির সমষ্টির সমান (অনুসিদ্ধান্ত ২):

$$\angle ACD=\angle BAC+\angle ABC=80^\circ+50^\circ=130^\circ$$

**যাচাই:** $\angle ACB+\angle ACD=50^\circ+130^\circ=180^\circ$ (রৈখিক যুগল)।

**উত্তর:** $\angle ACD=130^\circ$

**(খ)** **বিশেষ নির্বচন:** $\triangle PQR$-এ $PQ=PR$; $QR$, $PR$, $PQ$-এর মধ্যবিন্দু যথাক্রমে $D$, $E$, $F$। $D,E$ ও $D,F$ যোগ করা হলো। দেখাতে হবে যে, $DE=DF$।

::: fig চিত্র: $PQ=PR$; $D$, $E$, $F$ মধ্যবিন্দু
<svg viewBox="0 0 300 230" width="280" class="anim">
<polygon points="150.0,35.0 60.0,195.0 240.0,195.0" class="fillA"/>
<circle cx="150.0" cy="195.0" r="2.5" class="dot s1"/>
<circle cx="195.0" cy="115.0" r="2.5" class="dot s1"/>
<circle cx="105.0" cy="115.0" r="2.5" class="dot s1"/>
<line x1="150.0" y1="195.0" x2="195.0" y2="115.0" pathLength="1" class="hl draw s2"/>
<line x1="150.0" y1="195.0" x2="105.0" y2="115.0" pathLength="1" class="aux draw s3"/>
<line x1="123.1" y1="72.5" x2="131.9" y2="77.5" class="thin s1"/>
<line x1="78.1" y1="152.5" x2="86.9" y2="157.5" class="thin s1"/>
<line x1="168.1" y1="77.5" x2="176.9" y2="72.5" class="thin s1"/>
<line x1="213.1" y1="157.5" x2="221.9" y2="152.5" class="thin s1"/>
<line x1="102.5" y1="200.0" x2="102.5" y2="190.0" class="thin s1"/>
<line x1="107.5" y1="200.0" x2="107.5" y2="190.0" class="thin s1"/>
<line x1="192.5" y1="200.0" x2="192.5" y2="190.0" class="thin s1"/>
<line x1="197.5" y1="200.0" x2="197.5" y2="190.0" class="thin s1"/>
<text x="150.0" y="26.0" class="lbl" text-anchor="middle">P</text>
<text x="48.0" y="208.0" class="lbl" text-anchor="middle">Q</text>
<text x="252.0" y="208.0" class="lbl" text-anchor="middle">R</text>
<text x="150.0" y="216.0" class="lbl s1" text-anchor="middle">D</text>
<text x="209.0" y="116.0" class="lbl s1" text-anchor="middle">E</text>
<text x="91.0" y="116.0" class="lbl s1" text-anchor="middle">F</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $DE=\dfrac12PQ$ | $D$, $E$ যথাক্রমে $QR$, $PR$-এর মধ্যবিন্দু; তৃতীয় বাহু $PQ$ (উপপাদ্য ১৪) |
| ২. $DF=\dfrac12PR$ | $D$, $F$ যথাক্রমে $QR$, $PQ$-এর মধ্যবিন্দু; তৃতীয় বাহু $PR$ (উপপাদ্য ১৪) |
| ৩. $\dfrac12PQ=\dfrac12PR$ | দেওয়া আছে $PQ=PR$ |
| ৪. $\therefore DE=DF$ | ধাপ ১, ২ ও ৩ **(দেখানো হলো)** |

**(গ)** সম্পূরক কোণের সমষ্টি $180^\circ$। তাই

$$\begin{aligned}
\angle C+\angle D &= 180^\circ \quad\cdots(1) \\
\angle C-\angle D &= 60^\circ \quad\;\;\cdots(2)
\end{aligned}$$

$(1)$ ও $(2)$ যোগ করে,

$$2\angle C=240^\circ \quad\Rightarrow\quad \angle C=120^\circ$$

**যাচাই:** $\angle D=180^\circ-120^\circ=60^\circ$ এবং $120^\circ-60^\circ=60^\circ$।

**উত্তর:** $\angle C=120^\circ$

**(ঘ)** **বিশেষ নির্বচন:** $\triangle ABC$-এর $BC$ বাহুর ওপর $D$ যেকোনো একটি বিন্দু। $A$, $D$ যোগ করা হলো। প্রমাণ করতে হবে যে, $AB+BC+AC>2AD$।

::: fig চিত্র: $BC$-এর ওপর যেকোনো বিন্দু $D$
<svg viewBox="0 0 310 220" width="290" class="anim">
<polygon points="120.0,35.0 45.0,185.0 175.0,185.0" class="fillA s2"/>
<polygon points="120.0,35.0 175.0,185.0 275.0,185.0" class="fillC s3"/>
<polygon points="120.0,35.0 45.0,185.0 275.0,185.0"/>
<line x1="120.0" y1="35.0" x2="175.0" y2="185.0" pathLength="1" class="hl draw s1"/>
<text x="120.0" y="26.0" class="lbl" text-anchor="middle">A</text>
<text x="33.0" y="198.0" class="lbl" text-anchor="middle">B</text>
<text x="287.0" y="198.0" class="lbl" text-anchor="middle">C</text>
<text x="175.0" y="206.0" class="lbl s1" text-anchor="middle">D</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\triangle ABD$-এ $AB+BD>AD$ | দুই বাহুর সমষ্টি তৃতীয় বাহুর চেয়ে বড় (উপপাদ্য ১৩) |
| ২. $\triangle ACD$-এ $AC+CD>AD$ | একই কারণে (উপপাদ্য ১৩) |
| ৩. $AB+(BD+CD)+AC>2AD$ | ধাপ ১ ও ২ যোগ করে |
| ৪. $BD+CD=BC$ | $D$ বিন্দু $BC$ বাহুর ওপর |
| ৫. $\therefore AB+BC+AC>2AD$ | ধাপ ৩ ও ৪ **(প্রমাণিত)** |

$D$ বিন্দু $B$-এর সাথে মিলে গেলে $AD=AB$; তখন $BC+AC>AB$ থেকে সরাসরি $AB+BC+AC>2AB=2AD$। $D$ বিন্দু $C$-এর সাথে মিললেও একইভাবে দেখানো যায়।
:::
