## ১৫.৩ ক্ষেত্রফল সংক্রান্ত সম্পাদ্য ১৩, ১৪ ও ১৫

এতক্ষণ প্রমাণ করেছ কোন কোন ক্ষেত্রের ক্ষেত্রফল সমান। এবার উল্টো কাজ: একটি ক্ষেত্র দেওয়া আছে, তার **সমান ক্ষেত্রফলের** অন্য আকৃতির ক্ষেত্র শুধু রুলার আর কম্পাস দিয়ে আঁকতে হবে। কোথাও দৈর্ঘ্য মেপে ক্ষেত্রফল হিসাব করার দরকার নেই।

::: fig চিত্র: আকৃতি বদলায়, ক্ষেত্রফল ($14$ বর্গ একক) বদলায় না
<svg viewBox="0 0 560 170" width="540" class="anim">
<polygon points="8,125 96,125 140,81 52,37" class="fillA sA s1"/>
<line x1="52" y1="37" x2="96" y2="125" class="dash s1"/>
<polygon points="182,125 336,125 226,37" class="fillB sB s3"/>
<polygon points="384,125 461,125 549,37 472,37" class="fillC sC s5"/>
<line x1="150" y1="60" x2="182" y2="60" class="aux arrow s2"/>
<text x="166" y="48" class="bn small s2" text-anchor="middle">সম্পাদ্য ১৪</text>
<line x1="342" y1="60" x2="374" y2="60" class="aux arrow s4"/>
<text x="356" y="48" class="bn small s4" text-anchor="middle">সম্পাদ্য ১৩</text>
<text x="56" y="150" class="bn tA s1" text-anchor="middle">চতুর্ভুজক্ষেত্র</text>
<text x="259" y="150" class="bn tB s3" text-anchor="middle">ত্রিভুজক্ষেত্র</text>
<text x="424" y="150" class="bn tC s5" text-anchor="middle">সামান্তরিকক্ষেত্র</text>
<text x="62" y="95" class="num b s1" text-anchor="middle">14</text>
<text x="248" y="100" class="num b s3" text-anchor="middle">14</text>
<text x="464" y="88" class="num b s5" text-anchor="middle">14</text>
</svg>
:::

::: cards এই অংশের তিনটি সম্পাদ্য
- **সম্পাদ্য ১৩**
  ত্রিভুজ $\rightarrow$ সামান্তরিক, যার একটি কোণ দেওয়া $\angle x$ এর সমান
- **সম্পাদ্য ১৪**
  চতুর্ভুজ $\rightarrow$ ত্রিভুজ
- **সম্পাদ্য ১৫**
  চতুর্ভুজ $\rightarrow$ সামান্তরিক, যার একটি কোণ দেওয়া $\angle x$ এর সমান
:::

### মূল কৌশল: সমান্তরাল রেখা বরাবর শীর্ষ সরানো

::: concept শীর্ষ সরাও, ক্ষেত্রফল ঠিক থাকবে
$BC$ ভূমি স্থির রেখে $A$ শীর্ষকে $BC$ এর সমান্তরাল রেখা বরাবর ডানে-বাঁয়ে সরাও। ত্রিভুজের চেহারা বদলায়, কিন্তু ভূমি ও উচ্চতা একই থাকে। তাই ক্ষেত্রফলও একই থাকে। এটাই উপপাদ্য ৩৬, আর এই একটি কৌশলই নিচের তিনটি সম্পাদ্যের ভিত।

::: fig চিত্র: একই ভূমি $BC$, একই সমান্তরাল যুগল — সব ত্রিভুজের ক্ষেত্রফল সমান
<svg viewBox="0 0 420 200" width="380">
<line x1="20" y1="50" x2="400" y2="50" class="aux"/>
<line x1="20" y1="160" x2="400" y2="160" class="aux"/>
<polygon points="320,50 130,160 260,160" class="dash"/>
<polygon points="70,50 130,160 260,160" class="dash"/>
<polygon points="180,50 130,160 260,160" class="fillA"><animate attributeName="points" dur="8s" repeatCount="indefinite" values="180,50 130,160 260,160;70,50 130,160 260,160;180,50 130,160 260,160;320,50 130,160 260,160;180,50 130,160 260,160"/></polygon>
<text x="130" y="178" class="lbl" text-anchor="middle">B</text>
<text x="260" y="178" class="lbl" text-anchor="middle">C</text>
<text x="180" y="38" class="lbl" text-anchor="middle">A</text>
<text x="70" y="38" class="lbl" text-anchor="middle">A′</text>
<text x="320" y="38" class="lbl" text-anchor="middle">A″</text>
</svg>
:::
:::

::: formula যে দুটি ফল বারবার লাগবে
- **উপপাদ্য ৩৬:** একই ভূমির উপর ও একই সমান্তরাল যুগলের মধ্যে অবস্থিত সকল ত্রিভুজক্ষেত্রের ক্ষেত্রফল সমান।
- **উপপাদ্য ৩৬ এর অনুসিদ্ধান্ত ২:** একটি ত্রিভুজ ও একটি সামান্তরিক একই ভূমির উপর ও একই সমান্তরাল যুগলের মধ্যে থাকলে, সামান্তরিকক্ষেত্রের ক্ষেত্রফল $=2\times$ ত্রিভুজক্ষেত্রের ক্ষেত্রফল।
:::

### ঝালিয়ে নাও: তিনটি মৌলিক অঙ্কন

তিনটি সম্পাদ্যই নিচের তিনটি ছোট কাজ জুড়ে তৈরি। এগুলো হাতে এলে বাকিটা শুধু ক্রম মনে রাখা।

#### (ক) রেখাংশকে সমদ্বিখণ্ডিত করা

::: fig চিত্র: $BC$ এর মধ্যবিন্দু $E$ নির্ণয়
<svg viewBox="0 5 280 190" width="215" class="anim">
<line x1="50" y1="105" x2="230" y2="105" class=""/>
<text x="36" y="110" class="lbl" text-anchor="middle">B</text>
<text x="244" y="110" class="lbl" text-anchor="middle">C</text>
<path d="M 145.3 40.7 A 115 115 0 0 0 134.1 26.6" pathLength="1" class="arc draw s1"/>
<path d="M 145.9 26.6 A 115 115 0 0 0 134.7 40.7" pathLength="1" class="arc draw s1"/>
<path d="M 134.1 183.4 A 115 115 0 0 0 145.3 169.3" pathLength="1" class="arc draw s1"/>
<path d="M 134.7 169.3 A 115 115 0 0 0 145.9 183.4" pathLength="1" class="arc draw s1"/>
<line x1="140" y1="23.4" x2="140" y2="186.6" class="dash aux s2"/>
<circle cx="140" cy="105" r="2.5" class="dot s3"/>
<text x="153" y="97" class="lbl s3" text-anchor="middle">E</text>
<line x1="95" y1="100" x2="95" y2="110" class="thin s3"/>
<line x1="185" y1="100" x2="185" y2="110" class="thin s3"/>
</svg>
:::

1. $B$ ও $C$ কে কেন্দ্র করে $BC$ এর অর্ধেকের চেয়ে বড় **একই ব্যাসার্ধ** নিয়ে $BC$ এর দুই পাশে বৃত্তচাপ আঁকো।
2. চাপ দুটি দুই পাশে যে দুই বিন্দুতে ছেদ করে, সেগুলো যোগ করো। যোগরেখা $BC$ কে মধ্যবিন্দু $E$ তে ছেদ করে।

#### (খ) একটি কোণের সমান কোণ আঁকা

::: fig চিত্র: $E$ বিন্দুতে $\angle x$ এর সমান কোণ
<svg viewBox="0 25 440 152" width="370" class="anim">
<line x1="30" y1="140" x2="190" y2="140" class=""/>
<line x1="30" y1="140" x2="101.7" y2="37.6" class=""/>
<line x1="230" y1="140" x2="410" y2="140" pathLength="1" class="draw  s1"/>
<path d="M 85 140 A 55 55 0 0 0 61.5 94.9" pathLength="1" class="arc draw s2"/>
<text x="58" y="130" class="lbl" text-anchor="middle">x</text>
<text x="18" y="154" class="lbl" text-anchor="middle">O</text>
<circle cx="85" cy="140" r="2.5" class="dot s2"/>
<circle cx="61.5" cy="94.9" r="2.5" class="dot s2"/>
<text x="85" y="162" class="lbl s2" text-anchor="middle">P</text>
<text x="48.5" y="91.9" class="lbl s2" text-anchor="middle">Q</text>
<path d="M 285 140 A 55 55 0 0 0 250.6 89" pathLength="1" class="arc draw s3"/>
<circle cx="285" cy="140" r="2.5" class="dot s3"/>
<text x="287" y="162" class="lbl s3" text-anchor="middle">P′</text>
<line x1="85" y1="140" x2="61.5" y2="94.9" class="dash aux s4"/>
<path d="M 271.8 91 A 50.8 50.8 0 0 0 252.4 101" pathLength="1" class="arc draw s5"/>
<circle cx="261.5" cy="94.9" r="2.5" class="dot s5"/>
<text x="240" y="88" class="lbl s5" text-anchor="middle">Q′</text>
<line x1="230" y1="140" x2="301.7" y2="37.6" pathLength="1" class="draw hl s6"/>
<text x="258" y="130" class="lbl s6" text-anchor="middle">x</text>
<text x="218" y="154" class="lbl s1" text-anchor="middle">E</text>
<text x="414" y="157" class="lbl s1" text-anchor="middle">C</text>
</svg>
:::

1. $O$ কে কেন্দ্র করে একটি চাপ আঁকো; চাপটি $\angle x$ এর দুই বাহুকে $P$ ও $Q$ তে কাটে।
2. **একই ব্যাসার্ধে** $E$ কে কেন্দ্র করে চাপ আঁকো; এটি $EC$ কে $P'$ এ কাটে।
3. কম্পাসে $PQ$ এর সমান দূরত্ব নাও। $P'$ কে কেন্দ্র করে সেই ব্যাসার্ধে আগের চাপটিকে $Q'$ এ কাটো।
4. $E,Q'$ যোগ করে বাড়াও। $\angle P'EQ'=\angle x$, কারণ $\triangle OPQ\cong\triangle EP'Q'$ (বাহু-বাহু-বাহু)।

#### (গ) একটি বিন্দু দিয়ে সমান্তরাল রেখা আঁকা

::: fig চিত্র: $A$ দিয়ে $BC$ এর সমান্তরাল $AG$ ($\angle 1=\angle 2$)
<svg viewBox="0 6 400 184" width="320" class="anim">
<line x1="50" y1="150" x2="350" y2="150" class=""/>
<circle cx="90" cy="40" r="2.5" class="dot"/>
<text x="90" y="28" class="lbl" text-anchor="middle">A</text>
<text x="40" y="165" class="lbl" text-anchor="middle">B</text>
<text x="252" y="168" class="lbl" text-anchor="middle">C</text>
<line x1="90" y1="40" x2="250" y2="150" pathLength="1" class="draw aux s1"/>
<path d="M 212.9 124.5 A 45 45 0 0 0 205 150" pathLength="1" class="arc draw s2"/>
<path d="M 127.1 65.5 A 45 45 0 0 0 134.3 32.2" pathLength="1" class="arc draw s3"/>
<path d="M 141.3 42.9 A 26.7 26.7 0 0 0 128.1 38.8" pathLength="1" class="arc draw s4"/>
<line x1="90" y1="40" x2="370" y2="40" class="hl arrow s5"/>
<text x="352" y="30" class="lbl s5" text-anchor="middle">G</text>
<text x="192" y="143" class="num s2" text-anchor="middle">1</text>
<text x="152" y="56" class="num s4" text-anchor="middle">2</text>
</svg>
:::

1. $A,C$ যোগ করো ($AC$ ছেদক)।
2. $A$ বিন্দুতে $AC$ এর যে পাশে $B$ আছে তার **বিপরীত পাশে** $\angle ACB$ এর সমান $\angle CAG$ আঁকো।
3. $\angle ACB$ ও $\angle CAG$ একান্তর কোণ এবং সমান, তাই $AG\parallel BC$।

::: tip একান্তর না অনুরূপ?
সমান্তরাল রেখা আঁকতে একান্তর কোণ বা অনুরূপ কোণ, যেকোনোটি সমান করলেই চলে। সম্পাদ্য ১৩-তে $AG$ আঁকা হয় একান্তর কোণ দিয়ে, আর $CG$ আঁকা হয় $E$ এর কোণের অনুরূপ কোণ $C$ তে এঁকে।
:::

### সম্পাদ্য ১৩: ত্রিভুজের সমান সামান্তরিক

::: concept ভূমি কেন অর্ধেক করতে হয়
একটি ত্রিভুজের ভূমি $6$ ও উচ্চতা $4$ হলে ক্ষেত্রফল $\dfrac12\times6\times4=12$। সামান্তরিকের ক্ষেত্রফলের সূত্রে $\dfrac12$ নেই; তাই উচ্চতা $4$ রেখে $12$ পেতে ভূমি নিতে হবে $3$, অর্থাৎ ত্রিভুজের ভূমির **অর্ধেক**।
$$\frac12\times b\times h=\frac b2\times h$$
কোণ যা-ই হোক, ভূমি $\dfrac b2$ আর উচ্চতা $h$ থাকলেই ক্ষেত্রফল ঠিক থাকে। তাই $\angle x$ ইচ্ছামতো দেওয়া যায়।
:::

::: formula সম্পাদ্য ১৩
এমন একটি সামান্তরিক আঁকতে হবে, যার একটি কোণ একটি নির্দিষ্ট কোণের সমান এবং যার ক্ষেত্রফল একটি নির্দিষ্ট ত্রিভুজক্ষেত্রের ক্ষেত্রফলের সমান।
:::

**বিশেষ নির্বচন:** $ABC$ একটি নির্দিষ্ট ত্রিভুজ এবং $\angle x$ একটি নির্দিষ্ট কোণ। এমন সামান্তরিক আঁকতে হবে, যার একটি কোণ $=\angle x$ এবং ক্ষেত্রফল $=\triangle ABC$ এর ক্ষেত্রফল।

::: fig চিত্র: সম্পাদ্য ১৩ এর অঙ্কন — সামান্তরিক $ECGF$
<svg viewBox="0 52 600 240" width="500" class="anim">
<polygon points="200,230 290,230 370.8,90 280.8,90" class="fillC s14"/>
<polygon points="60,90 110,230 290,230" class=""/>
<line x1="290" y1="230" x2="345" y2="230" pathLength="1" class="draw thin s1"/>
<text x="48" y="86" class="lbl" text-anchor="middle">A</text>
<text x="98" y="240" class="lbl" text-anchor="middle">B</text>
<text x="294" y="248" class="lbl" text-anchor="middle">C</text>
<line x1="480" y1="230" x2="580" y2="230" class=""/>
<line x1="480" y1="230" x2="537.5" y2="130.4" class=""/>
<path d="M 514 230 A 34 34 0 0 0 497 200.6" class="arc"/>
<text x="499" y="222" class="lbl" text-anchor="middle">x</text>
<text x="528" y="262" class="bn" text-anchor="middle">দেওয়া কোণ</text>
<path d="M 203.2 199.6 A 98 98 0 0 0 196.1 183.1" pathLength="1" class="arc draw s1"/>
<path d="M 203.9 183.1 A 98 98 0 0 0 196.8 199.6" pathLength="1" class="arc draw s1"/>
<path d="M 196.1 276.9 A 98 98 0 0 0 203.2 260.4" pathLength="1" class="arc draw s1"/>
<path d="M 196.8 260.4 A 98 98 0 0 0 203.9 276.9" pathLength="1" class="arc draw s1"/>
<line x1="200" y1="181.2" x2="200" y2="278.8" class="dash aux s2"/>
<circle cx="200" cy="230" r="2.5" class="dot s3"/>
<text x="189" y="245" class="lbl s3" text-anchor="middle">E</text>
<path d="M 234 230 A 34 34 0 0 0 211.6 198.1" pathLength="1" class="arc draw s4"/>
<path d="M 223.4 197.7 A 34 34 0 0 0 211.3 204.7" pathLength="1" class="arc draw s5"/>
<line x1="200" y1="230" x2="296.8" y2="62.3" class="hl arrow s6"/>
<text x="219" y="222" class="lbl s6" text-anchor="middle">x</text>
<path d="M 252.4 207.1 A 44 44 0 0 0 246 230" pathLength="1" class="arc draw s7"/>
<path d="M 97.6 112.9 A 44 44 0 0 0 103.3 82.4" pathLength="1" class="arc draw s8"/>
<path d="M 110.4 92.8 A 23.8 23.8 0 0 0 97.1 89.1" pathLength="1" class="arc draw s9"/>
<line x1="60" y1="90" x2="430" y2="90" class="aux arrow s10"/>
<text x="272.8" y="80" class="lbl s10" text-anchor="middle">F</text>
<path d="M 324 230 A 34 34 0 0 0 301.6 198.1" pathLength="1" class="arc draw s11"/>
<path d="M 313.4 197.7 A 34 34 0 0 0 301.3 204.7" pathLength="1" class="arc draw s12"/>
<line x1="290" y1="230" x2="386.8" y2="62.3" class="hl arrow s13"/>
<text x="309" y="222" class="lbl s13" text-anchor="middle">x</text>
<text x="362.8" y="80" class="lbl s13" text-anchor="middle">G</text>
</svg>
:::

**অঙ্কনের বিবরণ:**

1. $BC$ বাহুকে $E$ বিন্দুতে সমদ্বিখণ্ডিত করি।
2. $EC$ রেখাংশের $E$ বিন্দুতে $\angle x$ এর সমান $\angle CEF$ আঁকি।
3. $A$ বিন্দু দিয়ে $BC$ এর সমান্তরাল $AG$ রশ্মি টানি। এটি $EF$ রশ্মিকে $F$ বিন্দুতে ছেদ করে।
4. $C$ বিন্দু দিয়ে $EF$ এর সমান্তরাল $CG$ রশ্মি টানি। এটি $AG$ রশ্মিকে $G$ বিন্দুতে ছেদ করে।

তাহলে $ECGF$-ই উদ্দিষ্ট সামান্তরিক।

::: fig চিত্র: সম্পাদ্য ১৩ এর প্রমাণ — $AE$ যোগ করা হলো
<svg viewBox="0 4 450 200" width="300" class="anim">
<polygon points="40,35 90,175 180,175" class="fillB s2"/>
<polygon points="180,175 270,175 350.8,35 260.8,35" class="fillC s3"/>
<polygon points="40,35 180,175 270,175" class="fillA s2"/>
<polygon points="40,35 90,175 270,175" class=""/>
<line x1="40" y1="35" x2="430" y2="35" class="aux"/>
<line x1="180" y1="175" x2="260.8" y2="35" class="hl"/>
<line x1="270" y1="175" x2="350.8" y2="35" class="hl"/>
<line x1="260.8" y1="35" x2="350.8" y2="35" class="hl"/>
<line x1="180" y1="175" x2="270" y2="175" class="hl"/>
<line x1="40" y1="35" x2="180" y2="175" pathLength="1" class="draw thick s1"/>
<line x1="135" y1="169" x2="135" y2="181" class="thin s1"/>
<line x1="225" y1="169" x2="225" y2="181" class="thin s1"/>
<path d="M 206 175 A 26 26 0 0 0 193 152.5" class="arc"/>
<text x="220" y="166" class="lbl" text-anchor="middle">x</text>
<text x="28" y="31" class="lbl" text-anchor="middle">A</text>
<text x="80" y="189" class="lbl" text-anchor="middle">B</text>
<text x="274" y="192" class="lbl" text-anchor="middle">C</text>
<text x="180" y="192" class="lbl" text-anchor="middle">E</text>
<text x="256.8" y="26" class="lbl" text-anchor="middle">F</text>
<text x="354.8" y="26" class="lbl" text-anchor="middle">G</text>
</svg>
:::

**প্রমাণ:** $A,E$ যোগ করি।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $ECGF$ একটি সামান্তরিক | অঙ্কন অনুসারে $FG\parallel EC$ এবং $CG\parallel EF$ |
| ২. $\triangle ABE$ এর ক্ষেত্রফল $=\triangle AEC$ এর ক্ষেত্রফল | ভূমি $BE=$ ভূমি $EC$ এবং $A$ থেকে উভয়ের উচ্চতা একই |
| ৩. $\therefore\triangle ABC$ এর ক্ষেত্রফল $=2\times\triangle AEC$ এর ক্ষেত্রফল | $\triangle ABC=\triangle ABE+\triangle AEC$ (ক্ষেত্রফলে) |
| ৪. সামান্তরিকক্ষেত্র $ECGF$ এর ক্ষেত্রফল $=2\times\triangle AEC$ এর ক্ষেত্রফল | একই ভূমি $EC$ এবং একই সমান্তরাল যুগল $EC$ ও $AG$ [অনুসিদ্ধান্ত ২] |
| ৫. $\therefore$ সামান্তরিকক্ষেত্র $ECGF$ এর ক্ষেত্রফল $=\triangle ABC$ এর ক্ষেত্রফল | ধাপ ৩ ও ৪ এর ডানপক্ষ একই |
| ৬. $\angle CEF=\angle x$ | অঙ্কন অনুসারে |

অতএব, $ECGF$-ই নির্ণেয় সামান্তরিক। **(প্রমাণিত)**

::: warn যে ভুলগুলো বেশি হয়
- পুরো $BC$ কে ভূমি ধরে সামান্তরিক আঁকলে ক্ষেত্রফল **দ্বিগুণ** হয়ে যায়। ভূমি হবে $EC=\dfrac12BC$।
- সামান্তরিকের ভূমি $EC$ নিলে $\angle x$ আঁকতে হবে মধ্যবিন্দু $E$ তে; $\angle ABC$ বা $\angle ACB$ কে $\angle x$ ধরে নেওয়া যাবে না।
- $F$ বিন্দু $AC$ বাহুর উপর নয়; $F$ হলো $EF$ রশ্মি ও **সমান্তরাল রেখা $AG$** এর ছেদবিন্দু।
:::

::: example উদাহরণ ১৩: মাপ দিয়ে যাচাই
$\triangle ABC$ এ $AB=AC=5$ সেমি এবং $BC=6$ সেমি। সম্পাদ্য ১৩ অনুসারে এর সমান ক্ষেত্রফলের সামান্তরিক $ECGF$ আঁকা হলো।

(ক) $\angle x=60^\circ$ হলে সামান্তরিকের বাহু দুটির দৈর্ঘ্য ও ক্ষেত্রফল নির্ণয় করো।

(খ) $\angle x=90^\circ$ হলে কী রকম চিত্র পাওয়া যাবে?

::: sol
::: fig চিত্র: ভূমি $EC=3$ সেমি, উচ্চতা $4$ সেমি
<svg viewBox="0 0 420 200" width="380" class="anim">
<polygon points="126,165 222,165 295.9,37 199.9,37" class="fillC sC s3"/>
<polygon points="126,37 30,165 222,165" class=""/>
<line x1="30" y1="37" x2="400" y2="37" pathLength="1" class="draw aux s1"/>
<line x1="126" y1="37" x2="126" y2="165" class="dash s2"/>
<path d="M 116 165 v-10 h10" class="thin s2"/>
<text x="116" y="103" class="num s2" text-anchor="middle">4</text>
<text x="78" y="182" class="num s2" text-anchor="middle">3</text>
<text x="174" y="182" class="num s2" text-anchor="middle">3</text>
<text x="64" y="98" class="num" text-anchor="middle">5</text>
<path d="M 150 165 A 24 24 0 0 0 138 144.2" pathLength="1" class="arc draw s3"/>
<text x="162" y="156" class="num s3" text-anchor="middle">60°</text>
<text x="126" y="27" class="lbl" text-anchor="middle">A</text>
<text x="20" y="171" class="lbl" text-anchor="middle">B</text>
<text x="228" y="182" class="lbl" text-anchor="middle">C</text>
<text x="126" y="182" class="lbl" text-anchor="middle">E</text>
<text x="199.9" y="27" class="lbl s3" text-anchor="middle">F</text>
<text x="295.9" y="27" class="lbl s3" text-anchor="middle">G</text>
</svg>
:::

$E$, $BC$ এর মধ্যবিন্দু; তাই $BE=EC=\dfrac62=3$ সেমি। ত্রিভুজটি সমদ্বিবাহু বলে $AE\perp BC$। পিথাগোরাসের উপপাদ্য থেকে,
$$AE=\sqrt{AB^2-BE^2}=\sqrt{5^2-3^2}=\sqrt{16}=4\text{ সেমি}$$
$$\triangle ABC\text{ এর ক্ষেত্রফল}=\frac12\times6\times4=12\text{ বর্গ সেমি}$$

**(ক)** $AG\parallel BC$, তাই সামান্তরিকের উচ্চতাও $4$ সেমি। $F$ থেকে ভূমির উপর লম্ব টানলে $\sin60^\circ=\dfrac{4}{EF}$, অর্থাৎ
$$EF=\frac{4}{\sin60^\circ}=\frac{8}{\sqrt3}\approx4.62\text{ সেমি}$$
সামান্তরিকের ক্ষেত্রফল $=EC\times$ উচ্চতা $=3\times4=12$ বর্গ সেমি, যা ত্রিভুজের ক্ষেত্রফলের সমান।

**(খ)** একটি কোণ $90^\circ$ হলে সামান্তরিকটি হয় **আয়তক্ষেত্র**। এখানে তার বাহু $3$ সেমি ও $4$ সেমি, ক্ষেত্রফল আবারও $12$ বর্গ সেমি। (এই ত্রিভুজে $AE\perp BC$ বলে $F$ বিন্দু $A$ এর সাথে মিলে যায়।)

**উত্তর:** (ক) $EC=3$ সেমি, $EF\approx4.62$ সেমি, ক্ষেত্রফল $12$ বর্গ সেমি; (খ) $3$ সেমি $\times\,4$ সেমি আয়তক্ষেত্র।
:::
:::

::: tip ত্রিভুজের সমান আয়তক্ষেত্র
প্রশ্নে "ত্রিভুজের সমান ক্ষেত্রফলের **আয়তক্ষেত্র** আঁকো" বললে সম্পাদ্য ১৩-ই করবে, শুধু $\angle x$ এর জায়গায় $90^\circ$ কোণ নেবে।
:::
