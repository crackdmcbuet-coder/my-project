::: q ১১
চারটি কুকুর এক কিলোমিটার বাহুবিশিষ্ট একটি বর্গক্ষেত্রের চার কোণায় দাঁড়িয়ে আছে। এবার প্রতিটি কুকুর একই বেগে সরাসরি ডানের কুকুরের দিকে চোখ বন্ধ করে অর্ধেক দূরত্ব অতিক্রম করে। চোখ খুলেই আবার ডানে অবস্থিত কুকুরের দিকে একইভাবে অর্ধেক দূরত্ব দৌড়ায়।

(ক) এভাবে দৌড়াতে থাকলে পরিশেষে কুকুরগুলোর অবস্থান কী হবে? তারা প্রত্যেকে কত দূরত্বই বা অতিক্রম করবে?

(খ) অর্ধেক দূরত্ব পর দিক পরিবর্তন না করে যদি $k$ ভাগের একভাগ অতিক্রম করে দিক পরিবর্তন করে তাহলে উপরের প্রশ্নের উত্তর দাও।

(গ) ক্ষেত্রটি বর্গক্ষেত্র না হয়ে যদি সমবাহু ত্রিভুজ হতো তাহলে উপরের প্রশ্নগুলোর উত্তর দাও।
:::
::: sol
::: steps সমাধানের পরিকল্পনা
1. **এক ধাপ দেখো:** একবার দৌড়ের পর কুকুর চারটি আবার একটি ছোট বর্গের চার কোণায় থাকে।
2. **অনুপাত বের করো:** নতুন বাহু ÷ পুরোনো বাহু $=r$; প্রতি ধাপে এই অনুপাত একই।
3. **ধারা বানাও:** প্রতি ধাপের দৌড়ের দূরত্ব একটি গুণোত্তর ধারা, যার অনুপাত $r$।
4. **যোগ করো:** $|r|<1$ হলে মোট দূরত্ব $S_\infty=\dfrac{a}{1-r}$।
:::

**(ক)** ধরি, বর্গক্ষেত্র $ABCD$-এর কেন্দ্র $O$ এবং $AB=1$ কিমি। কেন্দ্রের দিকে মুখ করে দাঁড়ালে $A$-এর ডানে $B$, $B$-এর ডানে $C$, $C$-এর ডানে $D$, $D$-এর ডানে $A$।

**প্রথম দৌড়ের পর:** কুকুরগুলো $AB, BC, CD, DA$ বাহুর মধ্যবিন্দু $P, Q, R, S$-এ পৌঁছায়। প্রত্যেকে দৌড়ায় $\dfrac12$ কিমি।

সমকোণী $\triangle PBQ$-এ $PB=BQ=\dfrac12$, তাই পিথাগোরাসের উপপাদ্য অনুসারে

$$PQ=\sqrt{\left(\frac12\right)^2+\left(\frac12\right)^2}=\sqrt{\frac12}=\frac{1}{\sqrt2}$$

একইভাবে $QR=RS=SP=\dfrac{1}{\sqrt2}$। আবার $\angle BPQ=\angle APS=45^\circ$, তাই $\angle SPQ=180^\circ-45^\circ-45^\circ=90^\circ$; অন্য কোণগুলোও এভাবে $90^\circ$। $\therefore PQRS$ একটি বর্গ, যার বাহু আগের বাহুর $\dfrac{1}{\sqrt2}$ গুণ।

::: fig চিত্র: প্রতি ধাপে নতুন ছোট বর্গ; কমলা রেখা $A$ কোণার কুকুরের পথ
<svg viewBox="0 0 340 300" width="340" class="anim">
<polygon points="50,30 50,270 290,270 290,30" class="fillA"/>
<polygon points="50,150 170,270 290,150 170,30" pathLength="1" class="draw s2 aux"/>
<polygon points="110,210 230,210 230,90 110,90" pathLength="1" class="draw s4 aux"/>
<polygon points="170,210 230,150 170,90 110,150" pathLength="1" class="draw s6 aux"/>
<polygon points="200,180 200,120 140,120 140,180" pathLength="1" class="draw s8 aux"/>
<polygon points="200,150 170,120 140,150 170,180" pathLength="1" class="draw s10 aux"/>
<line x1="50" y1="30" x2="50" y2="150" pathLength="1" class="draw s1 hl thick"/>
<line x1="50" y1="150" x2="110" y2="210" pathLength="1" class="draw s3 hl thick"/>
<line x1="110" y1="210" x2="170" y2="210" pathLength="1" class="draw s5 hl thick"/>
<line x1="170" y1="210" x2="200" y2="180" pathLength="1" class="draw s7 hl thick"/>
<line x1="200" y1="180" x2="200" y2="150" pathLength="1" class="draw s9 hl thick"/>
<circle cx="170" cy="150" r="2.5" class="dot"/>
<text x="177" y="154" class="lbl small">O</text>
<circle cx="50" cy="30" r="5" class="fillB sB"><animate attributeName="cx" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.2517;0.4297;0.5556;0.6446;0.7076;0.7521;0.7835;0.8058;0.8215;0.8326;0.8405;0.8461;0.8500;1" values="50;50;110;170;200;200;185;170;162.5;162.5;166.2;170;171.9;171.9;171.9"/><animate attributeName="cy" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.2517;0.4297;0.5556;0.6446;0.7076;0.7521;0.7835;0.8058;0.8215;0.8326;0.8405;0.8461;0.8500;1" values="30;150;210;210;180;150;135;135;142.5;150;153.8;153.8;151.9;150;150"/></circle>
<circle cx="50" cy="270" r="5" class="fillB sB"><animate attributeName="cx" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.2517;0.4297;0.5556;0.6446;0.7076;0.7521;0.7835;0.8058;0.8215;0.8326;0.8405;0.8461;0.8500;1" values="50;170;230;230;200;170;155;155;162.5;170;173.8;173.8;171.9;170;170"/><animate attributeName="cy" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.2517;0.4297;0.5556;0.6446;0.7076;0.7521;0.7835;0.8058;0.8215;0.8326;0.8405;0.8461;0.8500;1" values="270;270;210;150;120;120;135;150;157.5;157.5;153.8;150;148.1;148.1;148.1"/></circle>
<circle cx="290" cy="270" r="5" class="fillB sB"><animate attributeName="cx" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.2517;0.4297;0.5556;0.6446;0.7076;0.7521;0.7835;0.8058;0.8215;0.8326;0.8405;0.8461;0.8500;1" values="290;290;230;170;140;140;155;170;177.5;177.5;173.8;170;168.1;168.1;168.1"/><animate attributeName="cy" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.2517;0.4297;0.5556;0.6446;0.7076;0.7521;0.7835;0.8058;0.8215;0.8326;0.8405;0.8461;0.8500;1" values="270;150;90;90;120;150;165;165;157.5;150;146.2;146.2;148.1;150;150"/></circle>
<circle cx="290" cy="30" r="5" class="fillB sB"><animate attributeName="cx" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.2517;0.4297;0.5556;0.6446;0.7076;0.7521;0.7835;0.8058;0.8215;0.8326;0.8405;0.8461;0.8500;1" values="290;170;110;110;140;170;185;185;177.5;170;166.2;166.2;168.1;170;170"/><animate attributeName="cy" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.2517;0.4297;0.5556;0.6446;0.7076;0.7521;0.7835;0.8058;0.8215;0.8326;0.8405;0.8461;0.8500;1" values="30;30;90;150;180;180;165;150;142.5;142.5;146.2;150;151.9;151.9;151.9"/></circle>
<text x="36" y="26" class="lbl" text-anchor="middle">A</text>
<text x="36" y="284" class="lbl" text-anchor="middle">B</text>
<text x="304" y="284" class="lbl" text-anchor="middle">C</text>
<text x="304" y="26" class="lbl" text-anchor="middle">D</text>
<text x="36" y="155" class="lbl s2" text-anchor="middle">P</text>
<text x="170" y="288" class="lbl s2" text-anchor="middle">Q</text>
<text x="304" y="155" class="lbl s2" text-anchor="middle">R</text>
<text x="170" y="22" class="lbl s2" text-anchor="middle">S</text>
</svg>
:::

**পরের ধাপগুলো:** প্রতিবার একই ঘটনা ঘটে, শুধু বাহু $\dfrac{1}{\sqrt2}$ গুণ হয়।

| দৌড় | শুরুতে বর্গের বাহু (কিমি) | প্রত্যেকের দৌড় (কিমি) |
|---|---|---|
| ১ম | $1$ | $\dfrac12$ |
| ২য় | $\dfrac{1}{\sqrt2}$ | $\dfrac12\cdot\dfrac{1}{\sqrt2}$ |
| ৩য় | $\left(\dfrac{1}{\sqrt2}\right)^2=\dfrac12$ | $\dfrac12\cdot\left(\dfrac{1}{\sqrt2}\right)^2$ |
| $n$ তম | $\left(\dfrac{1}{\sqrt2}\right)^{n-1}$ | $\dfrac12\cdot\left(\dfrac{1}{\sqrt2}\right)^{n-1}$ |

**শেষ অবস্থান:** $\triangle OAP$ ও $\triangle OBQ$-এ $OA=OB$, $AP=BQ$ এবং $\angle OAP=\angle OBQ=45^\circ$। তাই ত্রিভুজ দুটি সর্বসম এবং $OP=OQ$। একইভাবে $OP=OQ=OR=OS$, অর্থাৎ নতুন বর্গের কেন্দ্রও $O$। সব বর্গের কেন্দ্র একই, আর $n$ যথেষ্ট বড় হলে বাহু $\left(\dfrac{1}{\sqrt2}\right)^{n-1}\to0$। তাই কুকুর চারটি পরিশেষে বর্গক্ষেত্রের **কেন্দ্র $O$-তে** (কর্ণদ্বয়ের ছেদবিন্দুতে) মিলিত হবে।

**প্রত্যেকের মোট দূরত্ব:** $\dfrac12+\dfrac12\cdot\dfrac{1}{\sqrt2}+\dfrac12\cdot\left(\dfrac{1}{\sqrt2}\right)^2+\cdots$ একটি অসীম গুণোত্তর ধারা, যেখানে $a=\dfrac12$ এবং $r=\dfrac{1}{\sqrt2}<1$।

$$\begin{aligned}
S_\infty &= \frac{a}{1-r}=\frac{\dfrac12}{1-\dfrac{1}{\sqrt2}}=\frac12\times\frac{\sqrt2}{\sqrt2-1} \\
&= \frac12\times\frac{\sqrt2(\sqrt2+1)}{(\sqrt2-1)(\sqrt2+1)}=\frac12\times\frac{2+\sqrt2}{2-1} \\
&= \frac{2+\sqrt2}{2}\approx1.707
\end{aligned}$$

**উত্তর:** চারটি কুকুরই বর্গক্ষেত্রের কেন্দ্রে মিলিত হবে; প্রত্যেকে $\dfrac{2+\sqrt2}{2}$ কিমি বা প্রায় $1.707$ কিমি দৌড়াবে।

**(খ)** এবার প্রতি দৌড়ে কুকুরগুলো ডানের কুকুরের দূরত্বের $\dfrac1k$ অংশ যায় $(k>1)$।

::: fig চিত্র: একবার দৌড়ের পর ($k=3$ ধরে আঁকা)
<svg viewBox="0 0 340 310" width="320" class="anim">
<polygon points="50,30 50,270 290,270 290,30"/>
<polygon points="50,110 50,270 130,270" class="fillB s3"/>
<line x1="50" y1="30" x2="50" y2="110" pathLength="1" class="draw s1 hl thick"/>
<line x1="50" y1="270" x2="130" y2="270" pathLength="1" class="draw s1 hl thick"/>
<polygon points="50,110 130,270 290,190 210,30" pathLength="1" class="draw s2 aux"/>
<path d="M50 258 h12 v12" class="thin s3"/>
<circle cx="50" cy="110" r="2.5" class="dot s1"/><circle cx="130" cy="270" r="2.5" class="dot s1"/><circle cx="290" cy="190" r="2.5" class="dot s1"/><circle cx="210" cy="30" r="2.5" class="dot s1"/>
<text x="36" y="26" class="lbl" text-anchor="middle">A</text>
<text x="36" y="284" class="lbl" text-anchor="middle">B</text>
<text x="304" y="284" class="lbl" text-anchor="middle">C</text>
<text x="304" y="26" class="lbl" text-anchor="middle">D</text>
<text x="36" y="114" class="lbl s1" text-anchor="middle">P</text>
<text x="130" y="288" class="lbl s1" text-anchor="middle">Q</text>
<text x="304" y="194" class="lbl s1" text-anchor="middle">R</text>
<text x="210" y="22" class="lbl s1" text-anchor="middle">S</text>
<text x="40" y="74" class="num tB s1" text-anchor="end">1/k</text>
<text x="42" y="204" class="num s3" text-anchor="end">1−1/k</text>
<text x="90" y="288" class="num tB s1" text-anchor="middle">1/k</text>
<text x="100" y="188" class="num tA s3">r</text>
</svg>
:::

**প্রথম দৌড়ের পর:** $AP=BQ=CR=DS=\dfrac1k$ এবং $PB=1-\dfrac1k=\dfrac{k-1}{k}$। সমকোণী $\triangle PBQ$ থেকে নতুন বাহু

$$\begin{aligned}
PQ &= \sqrt{PB^2+BQ^2}=\sqrt{\left(\frac{k-1}{k}\right)^2+\left(\frac1k\right)^2} \\
&= \sqrt{\frac{k^2-2k+1+1}{k^2}}=\frac{\sqrt{k^2-2k+2}}{k}
\end{aligned}$$

চার কোণার সমকোণী ত্রিভুজ চারটি সর্বসম (বাহু-কোণ-বাহু), তাই $PQ=QR=RS=SP$। আবার $\angle APS=\angle BQP$ এবং $\angle BQP+\angle BPQ=90^\circ$, তাই $\angle SPQ=180^\circ-90^\circ=90^\circ$। $\therefore PQRS$ আবার একটি বর্গ। প্রতি ধাপে বাহু গুণ হয়

$$r=\frac{\sqrt{k^2-2k+2}}{k}$$

মূলের ভিতরের রাশি $k^2-2k+2=(k-1)^2+1>0$, তাই $r>0$। আবার $k>1$ হলে $-2k+2<0$, তাই $k^2-2k+2<k^2$ এবং $r<1$। অর্থাৎ $0<r<1$।

**শেষ অবস্থান:** (ক)-এর মতোই $\triangle OAP\cong\triangle OBQ\cong\triangle OCR\cong\triangle ODS$, তাই সব বর্গের কেন্দ্র $O$ এবং বাহু $r^{n-1}\to0$। কুকুরগুলো আগের মতোই কেন্দ্র $O$-তে মিলিত হবে।

**প্রত্যেকের মোট দূরত্ব:** $\dfrac1k+\dfrac1k\,r+\dfrac1k\,r^2+\cdots$ ধারাটির প্রথম পদ $\dfrac1k$, সাধারণ অনুপাত $r$।

$$\begin{aligned}
S_\infty &= \frac{\dfrac1k}{1-\dfrac{\sqrt{k^2-2k+2}}{k}}=\frac{1}{k-\sqrt{k^2-2k+2}} \\
&= \frac{k+\sqrt{k^2-2k+2}}{k^2-(k^2-2k+2)} \qquad [\text{হরের অনুবন্ধী দিয়ে গুণ}] \\
&= \frac{k+\sqrt{k^2-2k+2}}{2(k-1)}
\end{aligned}$$

**যাচাই:** $k=2$ বসালে $\dfrac{2+\sqrt{4-4+2}}{2\cdot1}=\dfrac{2+\sqrt2}{2}$, যা (ক)-এর উত্তর।

**উত্তর:** কুকুরগুলো বর্গক্ষেত্রের কেন্দ্রেই মিলিত হবে; প্রত্যেকে $\dfrac{1}{k-\sqrt{k^2-2k+2}}=\dfrac{k+\sqrt{k^2-2k+2}}{2(k-1)}$ কিমি দৌড়াবে $(k>1)$।

**(গ)** এবার তিনটি কুকুর $1$ কিমি বাহুবিশিষ্ট সমবাহু $\triangle ABC$-এর তিন কোণায় আছে ধরি। ত্রিভুজটির ভরকেন্দ্র $G$।

**প্রতিবার অর্ধেক দূরত্ব গেলে:**

::: fig চিত্র: প্রতি ধাপে বাহু অর্ধেক হয়; কমলা রেখা $A$ কোণার কুকুরের পথ
<svg viewBox="0 0 360 300" width="340" class="anim">
<polygon points="180,30 40,272.5 320,272.5" class="fillA"/>
<polygon points="110,151.2 180,272.5 250,151.2" pathLength="1" class="draw s2 aux"/>
<polygon points="145,211.9 215,211.9 180,151.2" pathLength="1" class="draw s4 aux"/>
<polygon points="180,211.9 197.5,181.6 162.5,181.6" pathLength="1" class="draw s6 aux"/>
<line x1="180" y1="30" x2="110" y2="151.2" pathLength="1" class="draw s1 hl thick"/>
<line x1="110" y1="151.2" x2="145" y2="211.9" pathLength="1" class="draw s3 hl thick"/>
<line x1="145" y1="211.9" x2="180" y2="211.9" pathLength="1" class="draw s5 hl thick"/>
<circle cx="180" cy="191.7" r="2.5" class="dot"/>
<line x1="180" y1="191.7" x2="282" y2="82" class="thin dash"/>
<text x="287" y="80" class="lbl">G</text>
<circle cx="180" cy="30" r="5" class="fillB sB"><animate attributeName="cx" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.4251;0.6376;0.7438;0.7970;0.8235;0.8368;0.8435;0.8468;0.8484;0.8493;0.8497;0.8499;0.8500;1" values="180;110;145;180;188.8;184.4;180;178.9;179.5;180;180.1;180.1;180;180;180"/><animate attributeName="cy" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.4251;0.6376;0.7438;0.7970;0.8235;0.8368;0.8435;0.8468;0.8484;0.8493;0.8497;0.8499;0.8500;1" values="30;151.2;211.9;211.9;196.7;189.1;189.1;191;192;192;191.7;191.6;191.6;191.6;191.6"/></circle>
<circle cx="40" cy="272.5" r="5" class="fillB sB"><animate attributeName="cx" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.4251;0.6376;0.7438;0.7970;0.8235;0.8368;0.8435;0.8468;0.8484;0.8493;0.8497;0.8499;0.8500;1" values="40;180;215;197.5;180;175.6;177.8;180;180.5;180.3;180;179.9;180;180;180"/><animate attributeName="cy" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.4251;0.6376;0.7438;0.7970;0.8235;0.8368;0.8435;0.8468;0.8484;0.8493;0.8497;0.8499;0.8500;1" values="272.5;272.5;211.9;181.6;181.6;189.1;192.9;192.9;192;191.5;191.5;191.6;191.7;191.7;191.7"/></circle>
<circle cx="320" cy="272.5" r="5" class="fillB sB"><animate attributeName="cx" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.4251;0.6376;0.7438;0.7970;0.8235;0.8368;0.8435;0.8468;0.8484;0.8493;0.8497;0.8499;0.8500;1" values="320;250;180;162.5;171.2;180;182.2;181.1;180;179.7;179.9;180;180;180;180"/><animate attributeName="cy" dur="8s" repeatCount="indefinite" keyTimes="0.0000;0.4251;0.6376;0.7438;0.7970;0.8235;0.8368;0.8435;0.8468;0.8484;0.8493;0.8497;0.8499;0.8500;1" values="272.5;151.2;151.2;181.6;196.7;196.7;192.9;191;191;191.5;191.7;191.7;191.7;191.6;191.6"/></circle>
<text x="180" y="18" class="lbl" text-anchor="middle">A</text>
<text x="26" y="288.5" class="lbl" text-anchor="middle">B</text>
<text x="334" y="288.5" class="lbl" text-anchor="middle">C</text>
<text x="96" y="151.2" class="lbl s2" text-anchor="middle">P</text>
<text x="180" y="290.5" class="lbl s2" text-anchor="middle">Q</text>
<text x="264" y="151.2" class="lbl s2" text-anchor="middle">R</text>
</svg>
:::

প্রথম দৌড়ের পর কুকুরগুলো বাহুগুলোর মধ্যবিন্দু $P, Q, R$-এ থাকে। ত্রিভুজের দুই বাহুর মধ্যবিন্দুর সংযোজক রেখাংশ তৃতীয় বাহুর অর্ধেক, তাই $PQ=QR=RP=\dfrac12$। অর্থাৎ $\triangle PQR$-ও সমবাহু এবং প্রতি ধাপে বাহু $\dfrac12$ গুণ হয়।

প্রত্যেকের দৌড়ের দূরত্ব $\dfrac12+\dfrac14+\dfrac18+\cdots$, যেখানে $a=\dfrac12,\ r=\dfrac12<1$।

$$S_\infty=\frac{a}{1-r}=\frac{\dfrac12}{1-\dfrac12}=1$$

**প্রতিবার $k$ ভাগের একভাগ গেলে $(k>1)$:**

::: fig চিত্র: একবার দৌড়ের পর ($k=4$ ধরে আঁকা); $QN\perp AB$
<svg viewBox="0 0 360 300" width="330" class="anim">
<polygon points="180,30 40,272.5 320,272.5"/>
<polygon points="145,90.6 40,272.5 110,272.5" class="fillB s3"/>
<line x1="180" y1="30" x2="145" y2="90.6" pathLength="1" class="draw s1 hl thick"/>
<line x1="40" y1="272.5" x2="110" y2="272.5" pathLength="1" class="draw s1 hl thick"/>
<polygon points="145,90.6 110,272.5 285,211.9" pathLength="1" class="draw s2 aux"/>
<line x1="110" y1="272.5" x2="57.5" y2="242.2" class="dash s4"/>
<polyline points="62.5,233.5 71.2,238.5 66.2,247.2" class="thin s4"/>
<path d="M 62 272.5 A 22 22 0 0 0 51 253.4" class="arc s3"/>
<circle cx="145" cy="90.6" r="2.5" class="dot s1"/><circle cx="110" cy="272.5" r="2.5" class="dot s1"/><circle cx="285" cy="211.9" r="2.5" class="dot s1"/>
<text x="180" y="18" class="lbl" text-anchor="middle">A</text>
<text x="26" y="288.5" class="lbl" text-anchor="middle">B</text>
<text x="334" y="288.5" class="lbl" text-anchor="middle">C</text>
<text x="132" y="90.6" class="lbl s1" text-anchor="middle">P</text>
<text x="110" y="290.5" class="lbl s1" text-anchor="middle">Q</text>
<text x="299" y="213.9" class="lbl s1" text-anchor="middle">R</text>
<text x="44.5" y="242.2" class="lbl s4" text-anchor="middle">N</text>
<text x="152" y="62" class="num tB s1" text-anchor="end">1/k</text>
<text x="70" y="290.5" class="num tB s1" text-anchor="middle">1/k</text>
<text x="137.5" y="181.6" class="num tA s3">r</text>
</svg>
:::

এখানে $AP=BQ=CR=\dfrac1k$ এবং $PB=\dfrac{k-1}{k}$, $\angle PBQ=60^\circ$। $Q$ থেকে $AB$-এর উপর লম্ব $QN$ আঁকি। তাহলে

$$BN=BQ\cos60^\circ=\frac{1}{2k},\qquad QN=BQ\sin60^\circ=\frac{\sqrt3}{2k}$$

$$PN=PB-BN=\frac{k-1}{k}-\frac{1}{2k}=\frac{2k-3}{2k}$$

($k<\dfrac32$ হলে $N$ থাকে $P$-এর উপরে; তখন $PN=\dfrac{3-2k}{2k}$, কিন্তু $PN^2$ একই থাকে। $k=\dfrac32$ হলে $N$ ও $P$ একই বিন্দু, $PN=0$ ও $PQ=QN$; নিচের সূত্রটি তখনও খাটে।)

সমকোণী $\triangle PNQ$ থেকে

$$\begin{aligned}
PQ^2 &= PN^2+QN^2=\frac{(2k-3)^2}{4k^2}+\frac{3}{4k^2} \\
&= \frac{4k^2-12k+9+3}{4k^2}=\frac{k^2-3k+3}{k^2} \\
\therefore\ PQ &= \frac{\sqrt{k^2-3k+3}}{k}
\end{aligned}$$

$\triangle PBQ,\ \triangle QCR,\ \triangle RAP$ সর্বসম (বাহু-কোণ-বাহু), তাই $PQ=QR=RP$; নতুন ত্রিভুজটিও সমবাহু। প্রতি ধাপে বাহুর অনুপাত $r=\dfrac{\sqrt{k^2-3k+3}}{k}$। মূলের ভিতরের রাশি $k^2-3k+3=\left(k-\dfrac32\right)^2+\dfrac34>0$, তাই $r>0$। আবার $k>1$ হলে $-3k+3<0$, তাই $k^2-3k+3<k^2$ এবং $r<1$। অর্থাৎ $0<r<1$।

$$\begin{aligned}
S_\infty &= \frac{\dfrac1k}{1-\dfrac{\sqrt{k^2-3k+3}}{k}}=\frac{1}{k-\sqrt{k^2-3k+3}} \\
&= \frac{k+\sqrt{k^2-3k+3}}{k^2-(k^2-3k+3)}=\frac{k+\sqrt{k^2-3k+3}}{3(k-1)}
\end{aligned}$$

**যাচাই:** $k=2$ বসালে $\dfrac{2+\sqrt{4-6+3}}{3\cdot1}=\dfrac{2+1}{3}=1$, যা অর্ধেক দূরত্বের উত্তরের সাথে মিলে যায়।

**শেষ অবস্থান:** $\triangle GAP,\ \triangle GBQ,\ \triangle GCR$-এ $GA=GB=GC$, $AP=BQ=CR$ এবং $\angle GAP=\angle GBQ=\angle GCR=30^\circ$। তাই ত্রিভুজ তিনটি সর্বসম এবং $GP=GQ=GR$। অর্থাৎ সব ত্রিভুজের কেন্দ্র একই বিন্দু $G$, আর বাহু $r^{n-1}\to0$। তাই দুই ক্ষেত্রেই কুকুর তিনটি ভরকেন্দ্র $G$-তে মিলিত হবে।

**উত্তর:** কুকুর তিনটি ত্রিভুজের ভরকেন্দ্রে মিলিত হবে। প্রতিবার অর্ধেক দূরত্ব গেলে প্রত্যেকে $1$ কিমি দৌড়াবে; $k$ ভাগের একভাগ গেলে $\dfrac{1}{k-\sqrt{k^2-3k+3}}=\dfrac{k+\sqrt{k^2-3k+3}}{3(k-1)}$ কিমি দৌড়াবে $(k>1)$।

::: compare এক নজরে: বাহু $1$ কিমি হলে প্রত্যেকের মোট দূরত্ব
| বিষয় | বর্গক্ষেত্র | সমবাহু ত্রিভুজ |
|---|---|---|
| মিলনস্থান | কেন্দ্র (কর্ণের ছেদবিন্দু) | ভরকেন্দ্র |
| অর্ধেক করে গেলে $r$ | $\dfrac{1}{\sqrt2}$ | $\dfrac12$ |
| অর্ধেক করে গেলে দূরত্ব | $\dfrac{2+\sqrt2}{2}$ কিমি | $1$ কিমি |
| $\dfrac1k$ অংশ করে গেলে $r$ | $\dfrac{\sqrt{k^2-2k+2}}{k}$ | $\dfrac{\sqrt{k^2-3k+3}}{k}$ |
| $\dfrac1k$ অংশ করে গেলে দূরত্ব | $\dfrac{1}{k-\sqrt{k^2-2k+2}}$ কিমি | $\dfrac{1}{k-\sqrt{k^2-3k+3}}$ কিমি |
:::
:::

::: warn
$k=1$ হলে প্রতিটি কুকুর পুরো দূরত্ব দৌড়ে শুধু জায়গা বদল করে; বাহু ছোট হয় না, $r=1$, তাই মোট দূরত্বের কোনো সসীম সমষ্টি নেই। এজন্যই $k>1$ শর্তটি দরকার।
:::
