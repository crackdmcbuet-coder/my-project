### উপপাদ্য ২৬: বহিঃস্থ বিন্দু থেকে দুই স্পর্শক

::: concept সহজ ভাষায়: থালার দুই পাশে টানা দুই সুতা
গোল থালার বাইরের একটি পেরেক থেকে থালার দুই ধার ছুঁয়ে দুইটি সুতা টানটান করে ধরো। পেরেক থেকে দুই স্পর্শবিন্দু পর্যন্ত সুতার মাপ সমান হবে, কারণ পেরেক ও থালার কেন্দ্র দিয়ে যাওয়া রেখার দুই পাশ হুবহু এক রকম।
:::

::: formula উপপাদ্য ২৬
বৃত্তের বহিঃস্থ কোনো বিন্দু থেকে বৃত্তে দুইটি স্পর্শক টানলে, ঐ বিন্দু থেকে স্পর্শবিন্দু দুইটির দূরত্ব **সমান**: $PA=PB$
:::

::: fig চিত্র: বহিঃস্থ বিন্দু $P$ থেকে দুই স্পর্শক $PA$ ও $PB$
<svg viewBox="0 0 370 240" width="340" class="anim">
<circle cx="270" cy="120" r="75"/>
<circle cx="270" cy="120" r="2.5" class="dot"/>
<text x="284" y="124" class="lbl" text-anchor="middle">O</text>
<circle cx="70" cy="120" r="2.5" class="dot"/>
<text x="56" y="124" class="lbl" text-anchor="middle">P</text>
<line x1="70" y1="120" x2="241.9" y2="189.5" pathLength="1" class="hl s1 draw"/>
<line x1="70" y1="120" x2="241.9" y2="50.5" pathLength="1" class="hl s1 draw"/>
<circle cx="241.9" cy="189.5" r="2.5" class="dot s1"/>
<circle cx="241.9" cy="50.5" r="2.5" class="dot s1"/>
<text x="235.9" y="207.5" class="lbl s1" text-anchor="middle">A</text>
<text x="235.9" y="41.5" class="lbl s1" text-anchor="middle">B</text>
<text x="355" y="124" class="lbl" text-anchor="middle">C</text>
<line x1="270" y1="120" x2="241.9" y2="189.5" pathLength="1" class="aux s2 draw"/>
<line x1="270" y1="120" x2="241.9" y2="50.5" pathLength="1" class="aux s2 draw"/>
<line x1="70" y1="120" x2="270" y2="120" class="dash s3"/>
<path d="M 245.6 180.3 L 236.4 176.5 L 232.6 185.8" class="thin s4"/>
<path d="M 245.6 59.7 L 236.4 63.5 L 232.6 54.2" class="thin s4"/>
</svg>
:::

**বিশেষ নির্বচন:** $O$ কেন্দ্রবিশিষ্ট $ABC$ বৃত্তের বহিঃস্থ বিন্দু $P$। $PA$ ও $PB$ রেখাংশ বৃত্তকে $A$ ও $B$ বিন্দুতে স্পর্শ করে। প্রমাণ করতে হবে, $PA=PB$।

**অঙ্কন:** $O,A$; $O,B$ এবং $O,P$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $PA\perp OA$, $\therefore \angle PAO=90^\circ$ | স্পর্শক স্পর্শবিন্দুগামী ব্যাসার্ধের ওপর লম্ব |
| ২. অনুরূপভাবে $\angle PBO=90^\circ$ | একই কারণ |
| ৩. $\triangle PAO$ ও $\triangle PBO$ সমকোণী; অতিভুজ $PO$ = অতিভুজ $PO$ | সাধারণ বাহু |
| ৪. $OA=OB$ | একই বৃত্তের ব্যাসার্ধ |
| ৫. $\therefore \triangle PAO\cong\triangle PBO$ | সমকোণী ত্রিভুজের অতিভুজ-বাহু সর্বসমতা |
| ৬. $\therefore PA=PB$ | সর্বসম ত্রিভুজের অনুরূপ বাহু **(প্রমাণিত)** |

::: tip এক সর্বসমতা থেকে আরও পাওয়া
$\triangle PAO\cong\triangle PBO$ বলে অনুরূপ কোণও সমান: $\angle APO=\angle BPO$ এবং $\angle AOP=\angle BOP$। আবার $OAPB$ চতুর্ভুজের চার কোণের যোগফল $360^\circ$, যার দুইটি সমকোণ; তাই
$$\angle APB+\angle AOB=180^\circ$$
:::

::: example উদাহরণ (অতিরিক্ত) — দুই স্পর্শকের মাঝের কোণ
$O$ কেন্দ্রবিশিষ্ট বৃত্তে $P$ বিন্দু থেকে টানা স্পর্শক $PA$ ও $PB$। $\angle APB=50^\circ$ হলে $\angle AOB$ ও $\angle OAB$ নির্ণয় করো।

::: sol
$\angle OAP=\angle OBP=90^\circ$ [উপপাদ্য ২৫]। $OAPB$ চতুর্ভুজে,
$$\begin{aligned}
\angle AOB &= 360^\circ-90^\circ-90^\circ-50^\circ \\
&= 130^\circ
\end{aligned}$$
$\triangle OAB$-এ $OA=OB$ [একই বৃত্তের ব্যাসার্ধ], তাই $\angle OAB=\angle OBA$।
$$\therefore \angle OAB=\frac{180^\circ-130^\circ}{2}=25^\circ$$
**উত্তর:** $\angle AOB=130^\circ$, $\angle OAB=25^\circ$
:::
:::

::: example উদাহরণ (অতিরিক্ত) — পরিলিখিত চতুর্ভুজের বাহু
$ABCD$ চতুর্ভুজের চার বাহুই একটি বৃত্তকে স্পর্শ করে। দেখাও যে, $AB+CD=BC+AD$। $AB=6$ সেমি, $BC=7$ সেমি ও $CD=5$ সেমি হলে $AD$ কত?

::: sol
::: fig চিত্র: বৃত্তের পরিলিখিত চতুর্ভুজ $ABCD$
<svg viewBox="0 0 340 240" width="300" class="anim">
<circle cx="170" cy="125" r="70" class="fillA"/>
<polygon points="105.4,60.4 247,48 234.1,195 93.6,195" pathLength="1" class="draw s1"/>
<text x="96.4" y="54.4" class="lbl s1" text-anchor="middle">A</text>
<text x="257" y="42" class="lbl s1" text-anchor="middle">B</text>
<text x="245.1" y="209" class="lbl s1" text-anchor="middle">C</text>
<text x="82.6" y="209" class="lbl s1" text-anchor="middle">D</text>
<circle cx="163.9" cy="55.3" r="2.5" class="dot s2"/>
<circle cx="239.7" cy="131.1" r="2.5" class="dot s2"/>
<circle cx="170" cy="195" r="2.5" class="dot s2"/>
<circle cx="100.3" cy="118.9" r="2.5" class="dot s2"/>
<text x="163.9" y="46.3" class="lbl s2" text-anchor="middle">P</text>
<text x="251.7" y="135.1" class="lbl s2" text-anchor="middle">Q</text>
<text x="170" y="212" class="lbl s2" text-anchor="middle">R</text>
<text x="88.3" y="122.9" class="lbl s2" text-anchor="middle">S</text>
</svg>
:::

ধরি, $AB,BC,CD,DA$ বাহু বৃত্তকে যথাক্রমে $P,Q,R,S$ বিন্দুতে স্পর্শ করে। একই বহিঃস্থ বিন্দু থেকে স্পর্শবিন্দু দুইটির দূরত্ব সমান [উপপাদ্য ২৬], তাই
$$AP=AS,\quad BP=BQ,\quad CR=CQ,\quad DR=DS$$
$$\begin{aligned}
AB+CD &= (AP+BP)+(CR+DR) \\
&= (AS+BQ)+(CQ+DS) \\
&= (BQ+CQ)+(AS+DS) \\
&= BC+AD \qquad \textbf{(দেখানো হলো)}
\end{aligned}$$
এখন $6+5=7+AD$, সুতরাং $AD=11-7=4$।

**উত্তর:** $AD=4$ সেমি
:::
:::

::: steps স্পর্শকের যেকোনো সমস্যা শুরু করার ধাপ
1. **ব্যাসার্ধ টানো:** কেন্দ্র থেকে প্রতিটি স্পর্শবিন্দুতে ব্যাসার্ধ আঁকো।
2. **সমকোণ বসাও:** প্রতিটি স্পর্শবিন্দুতে $90^\circ$ চিহ্ন দাও (উপপাদ্য ২৫)।
3. **সমান রেখাংশ চিহ্নিত করো:** একই বহিঃস্থ বিন্দু থেকে টানা স্পর্শকগুলো সমান (উপপাদ্য ২৬)।
4. **সমকোণী ত্রিভুজ ব্যবহার করো:** দৈর্ঘ্য চাইলে পিথাগোরাস, সমতা চাইলে অতিভুজ-বাহু সর্বসমতা।
:::

### উপপাদ্য ২৭: বহিঃস্পর্শে কেন্দ্রদ্বয় ও স্পর্শবিন্দু

::: concept সহজ ভাষায়: পাশাপাশি দুই মুদ্রা
টেবিলে দুইটি মুদ্রা এমনভাবে রাখো যেন তারা একে অপরকে শুধু ছুঁয়ে থাকে। এক মুদ্রার কেন্দ্র থেকে অন্যটির কেন্দ্রে সোজা রেখা টানলে তা ঠিক ছোঁয়ার জায়গা দিয়েই যায়।
:::

::: formula উপপাদ্য ২৭
দুইটি বৃত্ত পরস্পর বহিঃস্পর্শ করলে তাদের কেন্দ্রদ্বয় ও স্পর্শবিন্দু **সমরেখ**।
:::

::: fig চিত্র: $O$ বিন্দুতে বহিঃস্পর্শ ও সাধারণ স্পর্শক $POQ$
<svg viewBox="0 0 370 230" width="340" class="anim">
<circle cx="110" cy="115" r="60"/>
<circle cx="250" cy="115" r="80"/>
<circle cx="110" cy="115" r="2.5" class="dot"/>
<circle cx="250" cy="115" r="2.5" class="dot"/>
<text x="98" y="119" class="lbl" text-anchor="middle">A</text>
<text x="263" y="119" class="lbl" text-anchor="middle">B</text>
<circle cx="170" cy="115" r="2.5" class="dot"/>
<text x="180" y="109" class="lbl" text-anchor="start">O</text>
<line x1="170" y1="18" x2="170" y2="212" class="arrow2 hl s1"/>
<text x="183" y="28" class="lbl s1" text-anchor="middle">P</text>
<text x="183" y="212" class="lbl s1" text-anchor="middle">Q</text>
<line x1="170" y1="115" x2="110" y2="115" pathLength="1" class="aux s2 draw"/>
<line x1="170" y1="115" x2="250" y2="115" pathLength="1" class="aux s3 draw"/>
<path d="M 170 106 L 161 106 L 161 115" class="thin s2"/>
<path d="M 170 124 L 179 124 L 179 115" class="thin s3"/>
</svg>
:::

**বিশেষ নির্বচন:** $A$ ও $B$ কেন্দ্রবিশিষ্ট দুইটি বৃত্ত পরস্পর $O$ বিন্দুতে বহিঃস্পর্শ করে। প্রমাণ করতে হবে, $A,O,B$ সমরেখ।

**অঙ্কন:** বৃত্ত দুইটি $O$ বিন্দুতে স্পর্শ করে বলে ঐ বিন্দুতে তাদের একটি সাধারণ স্পর্শক আছে। $O$ বিন্দুতে সেই সাধারণ স্পর্শক $POQ$ আঁকি এবং $O,A$ ও $O,B$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\angle POA=90^\circ$ | $A$ কেন্দ্রিক বৃত্তে $POQ$ স্পর্শক, $OA$ স্পর্শবিন্দুগামী ব্যাসার্ধ |
| ২. $\angle POB=90^\circ$ | $B$ কেন্দ্রিক বৃত্তে একই যুক্তি |
| ৩. $A$ ও $B$ বিন্দু $PQ$-এর বিপরীত পাশে | বহিঃস্পর্শের সংজ্ঞা |
| ৪. $\angle AOB=\angle POA+\angle POB=90^\circ+90^\circ=180^\circ$ | $\angle POA$ ও $\angle POB$ সন্নিহিত কোণ |
| ৫. $\therefore \angle AOB$ সরলকোণ, অর্থাৎ $A,O,B$ সমরেখ | সরলকোণের দুই বাহু একই সরলরেখায় থাকে **(প্রমাণিত)** |

::: task কাজ (পাঠ্যবই পৃষ্ঠা ১৬৬)
প্রমাণ করো যে, দুইটি বৃত্ত পরস্পর অন্তঃস্পর্শ করলে এদের কেন্দ্রদ্বয় ও স্পর্শবিন্দু সমরেখ হবে।

::: sol
::: fig চিত্র: $O$ বিন্দুতে অন্তঃস্পর্শ
<svg viewBox="0 0 300 240" width="270" class="anim">
<circle cx="130" cy="120" r="90"/>
<circle cx="170" cy="120" r="50"/>
<circle cx="130" cy="120" r="2.5" class="dot"/>
<circle cx="170" cy="120" r="2.5" class="dot"/>
<circle cx="220" cy="120" r="2.5" class="dot"/>
<text x="108" y="125" class="lbl" text-anchor="middle">A</text>
<text x="170" y="138" class="lbl" text-anchor="middle">B</text>
<text x="231" y="125" class="lbl" text-anchor="middle">O</text>
<line x1="220" y1="20" x2="220" y2="220" class="arrow2 hl s1"/>
<text x="233" y="30" class="lbl s1" text-anchor="middle">P</text>
<text x="233" y="220" class="lbl s1" text-anchor="middle">Q</text>
<line x1="220" y1="120" x2="170" y2="120" pathLength="1" class="aux s2 draw"/>
<line x1="220" y1="120" x2="130" y2="120" pathLength="1" class="aux s3 draw"/>
<path d="M 220 110 L 210 110 L 210 120" class="thin s4"/>
</svg>
:::

**বিশেষ নির্বচন:** $A$ ও $B$ কেন্দ্রবিশিষ্ট দুইটি বৃত্ত পরস্পর $O$ বিন্দুতে অন্তঃস্পর্শ করে। প্রমাণ করতে হবে, $A,B,O$ সমরেখ।

**অঙ্কন:** $O$ বিন্দুতে বৃত্ত দুইটির সাধারণ স্পর্শক $POQ$ আঁকি। $O,A$ ও $O,B$ যোগ করি।

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $OA\perp PQ$ | $A$ কেন্দ্রিক বৃত্তে $PQ$ স্পর্শক, $OA$ স্পর্শবিন্দুগামী ব্যাসার্ধ |
| ২. $OB\perp PQ$ | $B$ কেন্দ্রিক বৃত্তে একই যুক্তি |
| ৩. $OA$ ও $OB$ উভয়ই $O$ বিন্দুতে $PQ$-এর ওপর লম্ব | ধাপ ১ ও ২ |
| ৪. $\therefore OA$ ও $OB$ একই সরলরেখায় অবস্থিত | কোনো রেখার একটি বিন্দুতে তার ওপর একটিমাত্র লম্ব আঁকা যায় |
| ৫. $\therefore A,B,O$ সমরেখ | ধাপ ৪ **(প্রমাণিত)** |
:::
:::

::: warn দুই প্রমাণের পার্থক্য
বহিঃস্পর্শে কেন্দ্র দুইটি $PQ$-এর **বিপরীত** পাশে, তাই $\angle AOB=180^\circ$। অন্তঃস্পর্শে তারা **একই** পাশে, তাই $OA$ ও $OB$ একটির ওপর আরেকটি পড়ে এবং দুই সমকোণ যোগ করা যায় না। অন্তঃস্পর্শের প্রমাণে "$90^\circ+90^\circ=180^\circ$" লিখলে ভুল হবে।
:::

### কেন্দ্রদ্বয়ের দূরত্ব: অনুসিদ্ধান্ত ১১ ও ১২

::: formula অনুসিদ্ধান্ত ১১ ও ১২
বৃত্ত দুইটির ব্যাসার্ধ $R$ ও $r$ $(R>r)$ এবং কেন্দ্র $A$ ও $B$ হলে,

- **অনুসিদ্ধান্ত ১১ (বহিঃস্পর্শ):** কেন্দ্রদ্বয়ের দূরত্ব ব্যাসার্ধদ্বয়ের সমষ্টির সমান, $AB=R+r$
- **অনুসিদ্ধান্ত ১২ (অন্তঃস্পর্শ):** কেন্দ্রদ্বয়ের দূরত্ব ব্যাসার্ধদ্বয়ের অন্তরের সমান, $AB=R-r$

(অনুসিদ্ধান্ত ১১-তে $R=r$ হলেও চলে।)
:::

::: fig চিত্র: কেন্দ্রদ্বয়ের দূরত্ব — বহিঃস্পর্শে যোগ, অন্তঃস্পর্শে বিয়োগ
<svg viewBox="0 0 500 225" width="470" class="anim">
<circle cx="85" cy="100" r="60"/>
<circle cx="185" cy="100" r="40"/>
<circle cx="85" cy="100" r="2.5" class="dot"/>
<circle cx="185" cy="100" r="2.5" class="dot"/>
<circle cx="145" cy="100" r="2.5" class="dot"/>
<line x1="85" y1="100" x2="145" y2="100" pathLength="1" class="aux s1 draw"/>
<line x1="145" y1="100" x2="185" y2="100" pathLength="1" class="hl s2 draw"/>
<text x="76" y="115" class="lbl" text-anchor="middle">A</text>
<text x="194" y="115" class="lbl" text-anchor="middle">B</text>
<text x="147" y="137" class="lbl" text-anchor="middle">O</text>
<text x="115" y="93" class="lbl tA s1" text-anchor="middle">R</text>
<text x="165" y="93" class="lbl tB s2" text-anchor="middle">r</text>
<text x="130" y="212" class="num s3" text-anchor="middle">AB = R + r</text>
<circle cx="360" cy="100" r="75"/>
<circle cx="400" cy="100" r="35" class="fillB"/>
<circle cx="360" cy="100" r="2.5" class="dot"/>
<circle cx="400" cy="100" r="2.5" class="dot"/>
<circle cx="435" cy="100" r="2.5" class="dot"/>
<line x1="360" y1="100" x2="400" y2="100" pathLength="1" class="aux s4 draw"/>
<line x1="400" y1="100" x2="435" y2="100" pathLength="1" class="hl s5 draw"/>
<text x="350" y="105" class="lbl" text-anchor="middle">A</text>
<text x="400" y="117" class="lbl" text-anchor="middle">B</text>
<text x="447" y="105" class="lbl" text-anchor="middle">O</text>
<text x="418" y="93" class="lbl tB s5" text-anchor="middle">r</text>
<text x="360" y="212" class="num s6" text-anchor="middle">AB = R − r</text>
</svg>
:::

**কেন সত্য?**

- **বহিঃস্পর্শ:** $A,O,B$ সমরেখ এবং $O$ বিন্দুটি $A$ ও $B$-এর মাঝে [উপপাদ্য ২৭]। তাই $AB=AO+OB=R+r$।
- **অন্তঃস্পর্শ:** $A,B,O$ সমরেখ [ওপরের কাজ], $A$ ও $B$ স্পর্শবিন্দু $O$-এর একই পাশে এবং $OB=r<R=OA$। তাই $B$ বিন্দুটি $A$ ও $O$-এর মাঝে; সুতরাং $AB=OA-OB=R-r$।

::: compare বহিঃস্পর্শ বনাম অন্তঃস্পর্শ
| বৈশিষ্ট্য | বহিঃস্পর্শ | অন্তঃস্পর্শ |
|---|---|---|
| ছোট বৃত্তের অবস্থান | বড় বৃত্তের বাইরে | বড় বৃত্তের ভেতরে |
| কেন্দ্র দুইটি সাধারণ স্পর্শকের | বিপরীত পাশে | একই পাশে |
| কেন্দ্রদ্বয় ও স্পর্শবিন্দু | সমরেখ, স্পর্শবিন্দু মাঝে | সমরেখ, স্পর্শবিন্দু এক প্রান্তে |
| কেন্দ্রদ্বয়ের দূরত্ব | $R+r$ | $R-r$ |
:::

::: formula মন্তব্য: স্পর্শবিন্দু ছাড়া অন্য বিন্দুগুলো কোথায়?
- **(১)** দুইটি বৃত্ত **বহিঃস্পর্শ** করলে স্পর্শবিন্দু ছাড়া প্রত্যেক বৃত্তের অন্য সকল বিন্দু অপর বৃত্তের **বাইরে** থাকে।
- **(২)** দুইটি বৃত্ত **অন্তঃস্পর্শ** করলে স্পর্শবিন্দু ছাড়া ছোট বৃত্তের অন্য সকল বিন্দু বড় বৃত্তের **অভ্যন্তরে** থাকে।
:::

::: fig চিত্র: স্পর্শবিন্দু $O$ ছাড়া অন্য বিন্দু $Q$-এর অবস্থান
<svg viewBox="0 0 500 220" width="470" class="anim">
<circle cx="90" cy="100" r="55"/>
<circle cx="185" cy="100" r="40"/>
<circle cx="90" cy="100" r="2.5" class="dot"/>
<circle cx="185" cy="100" r="2.5" class="dot"/>
<circle cx="145" cy="100" r="2.5" class="dot"/>
<line x1="90" y1="100" x2="185" y2="100"/>
<text x="80" y="112" class="lbl" text-anchor="middle">A</text>
<text x="195" y="112" class="lbl" text-anchor="middle">B</text>
<text x="147" y="136" class="lbl" text-anchor="middle">O</text>
<circle cx="117.5" cy="52.4" r="2.5" class="dot s1"/>
<text x="123.5" y="43.4" class="lbl s1" text-anchor="middle">Q</text>
<line x1="90" y1="100" x2="117.5" y2="52.4" class="aux s1"/>
<line x1="185" y1="100" x2="117.5" y2="52.4" class="hl s2"/>
<text x="135" y="208" class="bn s2" text-anchor="middle">(১) বহিঃস্পর্শ: Q অপর বৃত্তের বাইরে</text>
<circle cx="370" cy="100" r="75"/>
<circle cx="405" cy="100" r="40"/>
<circle cx="370" cy="100" r="2.5" class="dot"/>
<circle cx="405" cy="100" r="2.5" class="dot"/>
<circle cx="445" cy="100" r="2.5" class="dot"/>
<line x1="370" y1="100" x2="445" y2="100"/>
<text x="352" y="105" class="lbl" text-anchor="middle">A</text>
<text x="405" y="117" class="lbl" text-anchor="middle">B</text>
<text x="457" y="105" class="lbl" text-anchor="middle">O</text>
<circle cx="391.3" cy="62.4" r="2.5" class="dot s3"/>
<text x="392.3" y="53.4" class="lbl s3" text-anchor="middle">Q</text>
<line x1="405" y1="100" x2="391.3" y2="62.4" class="aux s3"/>
<line x1="370" y1="100" x2="391.3" y2="62.4" class="hl s4"/>
<text x="372" y="208" class="bn s4" text-anchor="middle">(২) অন্তঃস্পর্শ: Q বড় বৃত্তের ভেতরে</text>
</svg>
:::

**কেন সত্য?** ত্রিভুজের দুই বাহুর যোগফল তৃতীয় বাহুর চেয়ে বড়, এই কথাটিই যথেষ্ট। $A$ কেন্দ্রিক বৃত্তের ব্যাসার্ধ $R$, $B$ কেন্দ্রিক বৃত্তের ব্যাসার্ধ $r$।

- **(১)** ধরি, $A$ কেন্দ্রিক বৃত্তের ওপর $O$ ছাড়া যেকোনো বিন্দু $Q$। $AQ+QB>AB$, অর্থাৎ $R+QB>R+r$। তাই $QB>r$, সুতরাং $Q$ অপর বৃত্তের বাইরে। $B$ কেন্দ্রিক বৃত্তের বিন্দুর বেলায়ও একই যুক্তি খাটে।
- **(২)** এখানে $R>r$। ধরি, ছোট বৃত্তের ওপর $O$ ছাড়া যেকোনো বিন্দু $Q$। $AQ<AB+BQ=(R-r)+r=R$। তাই $Q$ বড় বৃত্তের ভেতরে।

($Q$ বিন্দু $AB$ রেখার ওপর, অর্থাৎ $O$-এর বিপরীত প্রান্তে পড়লে ত্রিভুজ হয় না, কিন্তু অসমতা দুইটি তখনও সত্য।)

::: example উদাহরণ (অতিরিক্ত) — দূরত্ব থেকে ব্যাসার্ধ
দুইটি বৃত্ত বহিঃস্পর্শ করলে কেন্দ্রদ্বয়ের দূরত্ব হয় $10$ সেমি, আর অন্তঃস্পর্শ করলে হয় $4$ সেমি। বৃত্ত দুইটির ব্যাসার্ধ কত?

::: sol
ধরি, ব্যাসার্ধ $R$ ও $r$ সেমি, $R>r$।
$$\begin{aligned}
R+r &= 10 \qquad \text{[অনুসিদ্ধান্ত ১১]} \\
R-r &= 4 \qquad\ \, \text{[অনুসিদ্ধান্ত ১২]}
\end{aligned}$$
যোগ করে $2R=14$, $\therefore R=7$। তাহলে $r=10-7=3$।

**উত্তর:** $7$ সেমি ও $3$ সেমি
:::
:::

::: example উদাহরণ (অতিরিক্ত) — পরস্পরকে ছুঁয়ে থাকা তিন বৃত্ত
$A,B,C$ কেন্দ্রবিশিষ্ট তিনটি বৃত্ত জোড়ায় জোড়ায় বহিঃস্পর্শ করে। $AB=7$ সেমি, $BC=8$ সেমি ও $CA=9$ সেমি হলে ব্যাসার্ধ তিনটি নির্ণয় করো।

::: sol
::: fig চিত্র: তিনটি বৃত্ত জোড়ায় জোড়ায় বহিঃস্পর্শ করেছে
<svg viewBox="0 0 270 275" width="240">
<circle cx="163" cy="107.8" r="52"/>
<circle cx="189" cy="195" r="39"/>
<circle cx="85" cy="195" r="65"/>
<polygon points="163,107.8 189,195 85,195" class="aux"/>
<circle cx="163" cy="107.8" r="2.5" class="dot"/>
<circle cx="189" cy="195" r="2.5" class="dot"/>
<circle cx="85" cy="195" r="2.5" class="dot"/>
<text x="163" y="97.8" class="lbl" text-anchor="middle">A</text>
<text x="200" y="207" class="lbl" text-anchor="middle">B</text>
<text x="75" y="207" class="lbl" text-anchor="middle">C</text>
<circle cx="150" cy="195" r="2.5" class="dot"/>
<circle cx="177.9" cy="157.6" r="2.5" class="dot"/>
<circle cx="128.3" cy="146.6" r="2.5" class="dot"/>
</svg>
:::

ধরি, ব্যাসার্ধ যথাক্রমে $a,b,c$ সেমি। অনুসিদ্ধান্ত ১১ থেকে,
$$a+b=7,\qquad b+c=8,\qquad c+a=9$$
তিনটি যোগ করে $2(a+b+c)=24$, $\therefore a+b+c=12$।
$$\begin{aligned}
a &= 12-(b+c)=12-8=4 \\
b &= 12-(c+a)=12-9=3 \\
c &= 12-(a+b)=12-7=5
\end{aligned}$$
**উত্তর:** $A,B,C$ কেন্দ্রিক বৃত্তের ব্যাসার্ধ যথাক্রমে $4$, $3$ ও $5$ সেমি
:::
:::

::: example উদাহরণ (অতিরিক্ত) — সরল সাধারণ স্পর্শকের দৈর্ঘ্য
$9$ সেমি ও $4$ সেমি ব্যাসার্ধের দুইটি বৃত্ত পরস্পর বহিঃস্পর্শ করেছে। এদের একটি সরল সাধারণ স্পর্শক বৃত্ত দুইটিকে $P$ ও $Q$ বিন্দুতে স্পর্শ করে। $PQ$ কত?

::: sol
::: fig চিত্র: বহিঃস্পর্শী দুই বৃত্তের সরল সাধারণ স্পর্শক $PQ$
<svg viewBox="0 0 310 235" width="300" class="anim">
<circle cx="110" cy="110" r="90"/>
<circle cx="230" cy="160" r="40"/>
<circle cx="110" cy="110" r="2.5" class="dot"/>
<circle cx="230" cy="160" r="2.5" class="dot"/>
<text x="100" y="106" class="lbl" text-anchor="middle">A</text>
<text x="241" y="156" class="lbl" text-anchor="middle">B</text>
<line x1="20" y1="200" x2="295" y2="200" pathLength="1" class="hl s1 draw"/>
<circle cx="110" cy="200" r="2.5" class="dot s1"/>
<circle cx="230" cy="200" r="2.5" class="dot s1"/>
<text x="110" y="219" class="lbl s1" text-anchor="middle">P</text>
<text x="230" y="219" class="lbl s1" text-anchor="middle">Q</text>
<line x1="110" y1="110" x2="110" y2="200" pathLength="1" class="s2 draw"/>
<line x1="230" y1="160" x2="230" y2="200" pathLength="1" class="s2 draw"/>
<path d="M 110 191 L 119 191 L 119 200" class="thin s2"/>
<path d="M 230 191 L 239 191 L 239 200" class="thin s2"/>
<line x1="110" y1="110" x2="230" y2="160" pathLength="1" class="aux s3 draw"/>
<circle cx="193.1" cy="144.6" r="2.5" class="dot s3"/>
<line x1="230" y1="160" x2="110" y2="160" class="dash aux s4"/>
<path d="M 110 151 L 119 151 L 119 160" class="thin s4"/>
<text x="98" y="164" class="lbl s4" text-anchor="middle">C</text>
</svg>
:::

কেন্দ্র $A$ ও $B$ নিই; $AP=9$, $BQ=4$। বহিঃস্পর্শ বলে $AB=9+4=13$ [অনুসিদ্ধান্ত ১১]।

$AP\perp PQ$ ও $BQ\perp PQ$ [উপপাদ্য ২৫]। $B$ থেকে $AP$-এর ওপর $BC$ লম্ব আঁকি। তাহলে $BCPQ$ একটি আয়ত, তাই $CP=BQ=4$ এবং $BC=PQ$।

সমকোণী $\triangle ACB$-এ $AC=AP-CP=9-4=5$ এবং অতিভুজ $AB=13$।
$$\begin{aligned}
PQ=BC &= \sqrt{AB^2-AC^2} \\
&= \sqrt{13^2-5^2}=\sqrt{144}=12
\end{aligned}$$
**উত্তর:** $12$ সেমি
:::
:::

::: tip দূরত্ব দেখেই দুই বৃত্তের অবস্থান বলা (বাড়তি জানা)
কেন্দ্রদ্বয়ের দূরত্ব $d$ এবং ব্যাসার্ধ $R>r$ হলে নিচের ছকটি কাজে লাগে।

| দূরত্ব | বৃত্ত দুইটির অবস্থান | সাধারণ স্পর্শক কয়টি |
|---|---|---|
| $d>R+r$ | একটি অন্যটির পুরো বাইরে | $4$ ($2$টি সরল, $2$টি তির্যক) |
| $d=R+r$ | বহিঃস্পর্শ | $3$ ($2$টি সরল, $1$টি স্পর্শবিন্দুতে) |
| $R-r<d<R+r$ | দুই বিন্দুতে ছেদ | $2$ (দুইটিই সরল) |
| $d=R-r$ | অন্তঃস্পর্শ | $1$ (স্পর্শবিন্দুতে) |
| $d<R-r$ | ছোটটি বড়টির পুরো ভেতরে | $0$ |
:::
