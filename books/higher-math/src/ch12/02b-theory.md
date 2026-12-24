### শূন্য ভেক্টর

::: concept গিয়ে আবার ফিরে আসা
বাড়ি $A$ থেকে দোকান $B$-তে গিয়ে আবার বাড়ি ফিরলে তুমি হেঁটেছ ঠিকই, কিন্তু মোট সরণ শূন্য; শুরু আর শেষ একই বিন্দু। এই «কোথাও না যাওয়া» সরণটিই শূন্য ভেক্টর।
:::

::: formula সংজ্ঞা: শূন্য ভেক্টর
যে ভেক্টরের **মান শূন্য** এবং যার **দিক নির্ণয় করা যায় না**, তাকে শূন্য ভেক্টর বলে। একে $\underline{0}$ দিয়ে সূচিত করা হয়।
:::

::: fig চিত্র: $A$ থেকে $B$, আবার $B$ থেকে $A$ — শেষে যেখানে শুরু (বোঝার সুবিধায় তীর দুটি একটু সরিয়ে আঁকা)
<svg viewBox="0 0 320 120" width="300" class="anim">
<line x1="50" y1="50" x2="270" y2="50" class="sA thick arrow s1"/>
<text x="160" y="43" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="270" y1="72" x2="50" y2="72" class="sC thick arrow s2"/>
<text x="160" y="95" class="lbl tC s2" text-anchor="middle">−<tspan text-decoration="underline">u</tspan></text>
<circle cx="50" cy="61" r="3.5" class="dot s3"/>
<text x="34" y="66" class="lbl s1" text-anchor="middle">A</text>
<text x="286" y="66" class="lbl s1" text-anchor="middle">B</text>
</svg>
:::

**$\underline{u}+(-\underline{u})$ কত?** ধরি, $\underline{u}=\overrightarrow{AB}$; তাহলে $-\underline{u}=\overrightarrow{BA}$। ত্রিভুজবিধি অনুযায়ী
$$\begin{aligned}
\underline{u}+(-\underline{u})&=\overrightarrow{AB}+\overrightarrow{BA}\\
&=\overrightarrow{AA}
\end{aligned}$$
$\overrightarrow{AA}$-এর আদিবিন্দু ও অন্তবিন্দু একই। তাই এটি একটি **বিন্দু ভেক্টর**, এর দৈর্ঘ্য শূন্য এবং এটি কেবল $A$ বিন্দুকেই বোঝায়। অর্থাৎ $\overrightarrow{AA}=\underline{0}$।

::: formula শূন্য ভেক্টরের ধর্ম
$$\underline{u}+(-\underline{u})=\underline{0}$$
$$\underline{u}+\underline{0}=\underline{0}+\underline{u}=\underline{u}$$
শূন্য ভেক্টরই **একমাত্র** ভেক্টর, যার কোনো নির্দিষ্ট দিক বা ধারক রেখা নেই।
:::

দ্বিতীয় ধর্মটি কেন সত্য? $\underline{u}=\overrightarrow{AB}$ হলে
$$\underline{u}+\underline{0}=\overrightarrow{AB}+\overrightarrow{BB}=\overrightarrow{AB}=\underline{u},\qquad \underline{0}+\underline{u}=\overrightarrow{AA}+\overrightarrow{AB}=\overrightarrow{AB}=\underline{u}$$

::: warn $\underline{0}$ আর $0$ এক নয়
$0$ একটি সংখ্যা (স্কেলার), $\underline{0}$ একটি ভেক্টর। ভেক্টরের যোগ-বিয়োগের ফল সব সময় ভেক্টর, তাই $\underline{u}-\underline{u}=\underline{0}$ লেখো, $\underline{u}-\underline{u}=0$ নয়। আর মান লিখতে হলে $\lvert\underline{0}\rvert=0$।
:::

::: example বাড়তি উদাহরণ ঝ: অক্ষর মিলিয়ে সরল করা
সরল করো: (ক) $\overrightarrow{AB}-\overrightarrow{CB}$  (খ) $\overrightarrow{OA}-\overrightarrow{OB}+\overrightarrow{AB}$  (গ) $\overrightarrow{PQ}-\overrightarrow{RQ}+\overrightarrow{RS}-\overrightarrow{PS}$

::: sol
কৌশল: প্রতিটি বিয়োগকে বিপরীত ভেক্টরের যোগে বদলাও, তারপর একই অক্ষর পাশাপাশি আনো।

**(ক)** $-\overrightarrow{CB}=\overrightarrow{BC}$, তাই
$$\overrightarrow{AB}-\overrightarrow{CB}=\overrightarrow{AB}+\overrightarrow{BC}=\overrightarrow{AC}$$

**(খ)** একই আদিবিন্দু $O$, তাই বিয়োগের ত্রিভুজবিধি থেকে $\overrightarrow{OA}-\overrightarrow{OB}=\overrightarrow{BA}$।
$$\overrightarrow{OA}-\overrightarrow{OB}+\overrightarrow{AB}=\overrightarrow{BA}+\overrightarrow{AB}=\overrightarrow{BB}=\underline{0}$$

**(গ)** $-\overrightarrow{RQ}=\overrightarrow{QR}$ এবং $-\overrightarrow{PS}=\overrightarrow{SP}$, তাই
$$\begin{aligned}
\overrightarrow{PQ}-\overrightarrow{RQ}+\overrightarrow{RS}-\overrightarrow{PS}&=\overrightarrow{PQ}+\overrightarrow{QR}+\overrightarrow{RS}+\overrightarrow{SP}\\
&=\overrightarrow{PR}+\overrightarrow{RS}+\overrightarrow{SP}\\
&=\overrightarrow{PS}+\overrightarrow{SP}\\
&=\overrightarrow{PP}=\underline{0}
\end{aligned}$$

**উত্তর:** (ক) $\overrightarrow{AC}$; (খ) $\underline{0}$; (গ) $\underline{0}$
:::
:::

### ভেক্টর যোগের বিধিসমূহ

সংখ্যার যোগে $2+3=3+2$ বা $(2+3)+4=2+(3+4)$ আমরা না ভেবেই ব্যবহার করি। ভেক্টরের যোগ আলাদা নিয়মে হয়, তাই এখানে বিধিগুলো ছবি থেকে প্রমাণ করে নিতে হয়।

::: cards তিনটি বিধি এক নজরে
- **বিনিময়বিধি**
  $\underline{u}+\underline{v}=\underline{v}+\underline{u}$;
  ক্রম বদলালে ফল বদলায় না।
- **সংযোগবিধি**
  $(\underline{u}+\underline{v})+\underline{w}=\underline{u}+(\underline{v}+\underline{w})$;
  কোন দুটি আগে, তাতে কিছু যায় আসে না।
- **বর্জনবিধি**
  $\underline{u}+\underline{v}=\underline{u}+\underline{w}$ হলে $\underline{v}=\underline{w}$;
  দুই পাশের একই ভেক্টর কাটা যায়।
:::

### বিনিময়বিধি (Commutative law)

::: formula বিনিময়বিধি
যেকোনো $\underline{u}$, $\underline{v}$ ভেক্টরের জন্য
$$\underline{u}+\underline{v}=\underline{v}+\underline{u}$$
:::

**বিশেষ নির্বচন:** $\overrightarrow{OA}=\underline{u}$ এবং $\overrightarrow{OB}=\underline{v}$। প্রমাণ করতে হবে, $\underline{u}+\underline{v}=\underline{v}+\underline{u}$।

**অঙ্কন:** $OACB$ সামান্তরিক ও তার কর্ণ $OC$ আঁকি।

::: fig চিত্র: বিনিময়বিধি — দুই পথ, একই গন্তব্য $C$
<svg viewBox="0 0 340 225" width="320" class="anim">
<polygon points="50,190 210,190 280,60" class="fillA nostroke s3"/>
<polygon points="50,190 280,60 120,60" class="fillC nostroke s6"/>
<line x1="50" y1="190" x2="210" y2="190" class="sA thick arrow s1"/>
<text x="130" y="211" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="210" y1="190" x2="280" y2="60" class="sC thick arrow s2"/>
<text x="253.8" y="134.7" class="lbl tC s2" text-anchor="start"><tspan text-decoration="underline">v</tspan></text>
<line x1="50" y1="190" x2="120" y2="60" class="sC thick arrow s4"/>
<text x="76.2" y="125.3" class="lbl tC s4" text-anchor="end"><tspan text-decoration="underline">v</tspan></text>
<line x1="120" y1="60" x2="280" y2="60" class="sA thick arrow s5"/>
<text x="200" y="53" class="lbl tA s5" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="50" y1="190" x2="280" y2="60" class="hl thick arrow s3"/>
<text x="184.4" y="137.4" class="lbl tB s3" text-anchor="start"><tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">v</tspan></text>
<line x1="50" y1="190" x2="280" y2="60" class="hl thick arrow s6"/>
<text x="169.6" y="111.3" class="lbl tB s6" text-anchor="end"><tspan text-decoration="underline">v</tspan> + <tspan text-decoration="underline">u</tspan></text>
<text x="36" y="199" class="lbl s1" text-anchor="middle">O</text>
<text x="220" y="211" class="lbl s1" text-anchor="middle">A</text>
<text x="294" y="59" class="lbl s2" text-anchor="middle">C</text>
<text x="110" y="53" class="lbl s4" text-anchor="middle">B</text>
</svg>
:::

**প্রমাণ:**

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\overrightarrow{AC}=\overrightarrow{OB}=\underline{v}$ | $OB$ ও $AC$ সমান ও সমান্তরাল |
| ২. $\overrightarrow{BC}=\overrightarrow{OA}=\underline{u}$ | $OA$ ও $BC$ সমান ও সমান্তরাল |
| ৩. $\overrightarrow{OC}=\overrightarrow{OA}+\overrightarrow{AC}=\underline{u}+\underline{v}$ | $\triangle OAC$-এ ত্রিভুজবিধি |
| ৪. $\overrightarrow{OC}=\overrightarrow{OB}+\overrightarrow{BC}=\underline{v}+\underline{u}$ | $\triangle OBC$-এ ত্রিভুজবিধি |
| ৫. $\therefore\ \underline{u}+\underline{v}=\underline{v}+\underline{u}$ | দুটিই $\overrightarrow{OC}$ **(প্রমাণিত)** |

$\underline{u}$ ও $\underline{v}$ সমান্তরাল হলে সামান্তরিক হয় না, তবু বিধিটি সত্য: একই রেখা বরাবর $5$ ঘর এগিয়ে $3$ ঘর পিছালে যেখানে পৌঁছাও, আগে $3$ ঘর পিছিয়ে পরে $5$ ঘর এগোলেও সেখানেই পৌঁছাও।

::: warn বিয়োগে বিনিময়বিধি নেই
$\underline{u}-\underline{v}$ ও $\underline{v}-\underline{u}$ সাধারণত সমান নয়; একটি অপরটির বিপরীত। $\overrightarrow{AB}-\overrightarrow{AC}=\overrightarrow{CB}$, কিন্তু $\overrightarrow{AC}-\overrightarrow{AB}=\overrightarrow{BC}$।
:::

### সংযোগবিধি (Associative law)

::: formula সংযোগবিধি
যেকোনো $\underline{u}$, $\underline{v}$, $\underline{w}$ ভেক্টরের জন্য
$$(\underline{u}+\underline{v})+\underline{w}=\underline{u}+(\underline{v}+\underline{w})$$
:::

::: fig চিত্র: সংযোগবিধি — $OB$ হয়ে গেলেও $OC$, $AC$ হয়ে গেলেও $OC$
<svg viewBox="0 0 340 325" width="300" class="anim">
<line x1="50" y1="130" x2="130" y2="290" class="sA thick arrow s1"/>
<text x="79.3" y="220.4" class="lbl tA s1" text-anchor="end"><tspan text-decoration="underline">u</tspan></text>
<line x1="130" y1="290" x2="290" y2="130" class="sC thick arrow s2"/>
<text x="218.5" y="223.5" class="lbl tC s2" text-anchor="start"><tspan text-decoration="underline">v</tspan></text>
<line x1="290" y1="130" x2="210" y2="50" class="sD thick arrow s3"/>
<text x="258.5" y="86.5" class="lbl tD s3" text-anchor="start"><tspan text-decoration="underline">w</tspan></text>
<line x1="50" y1="130" x2="290" y2="130" class="sB arrow s4"/>
<text x="117.2" y="153" class="lbl tB s4" text-anchor="middle"><tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">v</tspan></text>
<line x1="130" y1="290" x2="210" y2="50" class="sB arrow s5"/>
<text x="146.1" y="215" class="lbl tB s5" text-anchor="end"><tspan text-decoration="underline">v</tspan> + <tspan text-decoration="underline">w</tspan></text>
<line x1="50" y1="130" x2="210" y2="50" class="hl thick arrow s6"/>
<text x="125" y="82" class="lbl tB s6" text-anchor="middle" transform="rotate(-26.6 125 82)"><tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">v</tspan> + <tspan text-decoration="underline">w</tspan></text>
<text x="36" y="135" class="lbl s1" text-anchor="middle">O</text>
<text x="130" y="313" class="lbl s1" text-anchor="middle">A</text>
<text x="304" y="137" class="lbl s2" text-anchor="middle">B</text>
<text x="214" y="41" class="lbl s3" text-anchor="middle">C</text>
</svg>
:::

**বিশেষ নির্বচন:** $\overrightarrow{OA}=\underline{u}$, $\overrightarrow{AB}=\underline{v}$, $\overrightarrow{BC}=\underline{w}$; অর্থাৎ $\underline{u}$-এর প্রান্তবিন্দু থেকে $\underline{v}$ এবং $\underline{v}$-এর প্রান্তবিন্দু থেকে $\underline{w}$ আঁকা হয়েছে। প্রমাণ করতে হবে, $(\underline{u}+\underline{v})+\underline{w}=\underline{u}+(\underline{v}+\underline{w})$।

**অঙ্কন:** $O,C$; $O,B$ এবং $A,C$ যোগ করি।

**প্রমাণ:** আগে $\underline{u}+\underline{v}$ ধরলে, $\triangle OAB$ ও $\triangle OBC$-এ ত্রিভুজবিধি থেকে
$$\begin{aligned}
(\underline{u}+\underline{v})+\underline{w}&=(\overrightarrow{OA}+\overrightarrow{AB})+\overrightarrow{BC}\\
&=\overrightarrow{OB}+\overrightarrow{BC}\\
&=\overrightarrow{OC}
\end{aligned}$$
আবার আগে $\underline{v}+\underline{w}$ ধরলে, $\triangle ABC$ ও $\triangle OAC$-এ ত্রিভুজবিধি থেকে
$$\begin{aligned}
\underline{u}+(\underline{v}+\underline{w})&=\overrightarrow{OA}+(\overrightarrow{AB}+\overrightarrow{BC})\\
&=\overrightarrow{OA}+\overrightarrow{AC}\\
&=\overrightarrow{OC}
\end{aligned}$$
$\therefore\ (\underline{u}+\underline{v})+\underline{w}=\underline{u}+(\underline{v}+\underline{w})$ **(প্রমাণিত)**

::: tip অনেক ভেক্টরের যোগ একবারে
সংযোগবিধির কারণে বন্ধনী ছাড়াই $\underline{u}+\underline{v}+\underline{w}$ লেখা যায়। যত ভেক্টরই থাকুক, পরপর মাথায় লেজ জুড়ে গেলে যোগফল হয় প্রথমটির শুরু থেকে শেষটির শেষ পর্যন্ত:
$$\overrightarrow{OA}+\overrightarrow{AB}+\overrightarrow{BC}+\overrightarrow{CD}=\overrightarrow{OD}$$
:::

::: fig চিত্র: মাথা-লেজ জুড়ে অনেক ভেক্টরের যোগ
<svg viewBox="0 0 310 245" width="270" class="anim">
<line x1="45" y1="190" x2="150" y2="215" class="sA thick arrow s1"/>
<line x1="150" y1="215" x2="250" y2="165" class="sC thick arrow s2"/>
<line x1="250" y1="165" x2="235" y2="80" class="sD thick arrow s3"/>
<line x1="235" y1="80" x2="135" y2="40" class="sA thick arrow s4"/>
<line x1="45" y1="190" x2="135" y2="40" class="hl thick arrow s5"/>
<text x="31" y="199" class="lbl s1" text-anchor="middle">O</text>
<text x="150" y="238" class="lbl s1" text-anchor="middle">A</text>
<text x="264" y="176" class="lbl s2" text-anchor="middle">B</text>
<text x="249" y="81" class="lbl s3" text-anchor="middle">C</text>
<text x="131" y="31" class="lbl s4" text-anchor="middle">D</text>
</svg>
:::

### অনুসিদ্ধান্ত ১: ত্রিভুজের তিন বাহু

::: formula অনুসিদ্ধান্ত ১
কোনো ত্রিভুজের তিনটি বাহু **একই ক্রমে** নিলে তাদের দ্বারা সূচিত ভেক্টর তিনটির যোগফল শূন্য ভেক্টর। যেমন $\triangle OAB$-এ
$$\overrightarrow{OB}+\overrightarrow{BA}+\overrightarrow{AO}=\underline{0}$$
:::

::: fig চিত্র: $O\to B\to A\to O$ — একই ক্রমে তিন বাহু
<svg viewBox="0 0 330 225" width="280" class="anim">
<polygon points="50,60 130,190 280,60" class="fillA nostroke s4"/>
<line x1="50" y1="60" x2="280" y2="60" class="sA thick arrow s1"/>
<line x1="280" y1="60" x2="130" y2="190" class="sC thick arrow s2"/>
<line x1="130" y1="190" x2="50" y2="60" class="sD thick arrow s3"/>
<text x="36" y="61" class="lbl s1" text-anchor="middle">O</text>
<text x="130" y="213" class="lbl s2" text-anchor="middle">A</text>
<text x="294" y="61" class="lbl s1" text-anchor="middle">B</text>
</svg>
:::

**প্রমাণ:** $\triangle OAB$-এ প্রথম দুটি ভেক্টরে ত্রিভুজবিধি প্রয়োগ করি।
$$\begin{aligned}
\overrightarrow{OB}+\overrightarrow{BA}+\overrightarrow{AO}&=\overrightarrow{OA}+\overrightarrow{AO} &&[\text{ত্রিভুজবিধি}]\\
&=-\overrightarrow{AO}+\overrightarrow{AO} &&[\overrightarrow{OA}=-\overrightarrow{AO}]\\
&=\underline{0}
\end{aligned}$$
**(প্রমাণিত)**

সহজ কথায়, ত্রিভুজের ধার ধরে এক চক্কর ঘুরলে আবার শুরুর বিন্দুতেই ফিরে আসো, তাই মোট সরণ শূন্য।

::: warn «একই ক্রম» শর্তটি ভুলো না
$\triangle ABC$-এ $\overrightarrow{AB}+\overrightarrow{BC}+\overrightarrow{CA}=\underline{0}$, কিন্তু $\overrightarrow{AB}+\overrightarrow{BC}+\overrightarrow{AC}$ শূন্য নয়; সেটি $\overrightarrow{AC}+\overrightarrow{AC}$। যোগের আগে দেখে নাও, প্রতিটি ভেক্টরের শেষ অক্ষর পরেরটির প্রথম অক্ষর কি না এবং শেষটি শুরুর অক্ষরে ফিরেছে কি না।
:::

### বর্জনবিধি (Cancellation law)

::: formula বর্জনবিধি
যেকোনো $\underline{u}$, $\underline{v}$, $\underline{w}$ ভেক্টরের জন্য
$$\underline{u}+\underline{v}=\underline{u}+\underline{w}\ \text{ হলে }\ \underline{v}=\underline{w}$$
:::

::: fig চিত্র: বর্জনবিধি — $OBCA$ সামান্তরিক, $\overrightarrow{OB}=\overrightarrow{AC}$
<svg viewBox="0 0 340 225" width="320" class="anim">
<line x1="50" y1="55" x2="210" y2="55" class="sA thick arrow s1"/>
<text x="130" y="48" class="lbl tA s1" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<line x1="210" y1="55" x2="280" y2="185" class="sD thick arrow s2"/>
<text x="253.8" y="120.3" class="lbl tD s2" text-anchor="start"><tspan text-decoration="underline">w</tspan></text>
<line x1="50" y1="55" x2="280" y2="185" class="hl thick arrow s3"/>
<text x="171.9" y="112.8" class="lbl tB s3" text-anchor="middle" transform="rotate(29.5 171.9 112.8)"><tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">w</tspan> = <tspan text-decoration="underline">u</tspan> + <tspan text-decoration="underline">v</tspan></text>
<line x1="50" y1="55" x2="120" y2="185" class="sC thick arrow s4"/>
<text x="76.2" y="129.7" class="lbl tC s4" text-anchor="end"><tspan text-decoration="underline">v</tspan></text>
<line x1="120" y1="185" x2="280" y2="185" class="sA thick arrow s4"/>
<text x="200" y="206" class="lbl tA s4" text-anchor="middle"><tspan text-decoration="underline">u</tspan></text>
<text x="36" y="56" class="lbl s1" text-anchor="middle">O</text>
<text x="222" y="52" class="lbl s1" text-anchor="middle">A</text>
<text x="294" y="196" class="lbl s2" text-anchor="middle">C</text>
<text x="110" y="204" class="lbl s4" text-anchor="middle">B</text>
</svg>
:::

ছবিতে $\overrightarrow{OA}=\underline{u}$, $\overrightarrow{AC}=\underline{w}$ এবং $\overrightarrow{OB}=\underline{v}$, $\overrightarrow{BC}=\underline{u}$। দুই পথেই $O$ থেকে $C$-তে পৌঁছানো যায়, অর্থাৎ যোগফল একই। দুই পথেই $\underline{u}$ অংশটি এক, তাই বাকি অংশ $\underline{v}$ ও $\underline{w}$-ও সমান হতে বাধ্য।

**প্রমাণ:** দেওয়া আছে, $\underline{u}+\underline{v}=\underline{u}+\underline{w}$।

| ধাপ | যথার্থতা |
|:---|:---|
| ১. $\underline{u}+\underline{v}+(-\underline{u})=\underline{u}+\underline{w}+(-\underline{u})$ | উভয়পক্ষে $-\underline{u}$ যোগ করে |
| ২. $(\underline{u}-\underline{u})+\underline{v}=(\underline{u}-\underline{u})+\underline{w}$ | বিনিময় ও সংযোগবিধি |
| ৩. $\underline{0}+\underline{v}=\underline{0}+\underline{w}$ | $\underline{u}+(-\underline{u})=\underline{0}$ |
| ৪. $\therefore\ \underline{v}=\underline{w}$ | $\underline{0}+\underline{v}=\underline{v}$ **(প্রমাণিত)** |

::: example বাড়তি উদাহরণ ঞ: অজানা ভেক্টর বের করা
$ABCD$ একটি চতুর্ভুজ এবং $\overrightarrow{AB}+\underline{x}=\overrightarrow{AD}+\overrightarrow{DC}$। $\underline{x}$ নির্ণয় করো।

::: sol
$$\begin{aligned}
\overrightarrow{AB}+\underline{x}&=\overrightarrow{AD}+\overrightarrow{DC}\\
&=\overrightarrow{AC} &&[\triangle ADC\text{-এ ত্রিভুজবিধি}]\\
&=\overrightarrow{AB}+\overrightarrow{BC} &&[\triangle ABC\text{-এ ত্রিভুজবিধি}]
\end{aligned}$$
উভয়পক্ষে $\overrightarrow{AB}$ আছে, তাই বর্জনবিধি অনুযায়ী $\underline{x}=\overrightarrow{BC}$।

**উত্তর:** $\underline{x}=\overrightarrow{BC}$
:::
:::

::: example বাড়তি উদাহরণ ট: সুষম ষড়ভুজে সব নিয়ম একসঙ্গে
$ABCDEF$ সুষম ষড়ভুজে $\overrightarrow{AB}=\underline{a}$ এবং $\overrightarrow{BC}=\underline{b}$। $\overrightarrow{AC}$, $\overrightarrow{CD}$, $\overrightarrow{DE}$, $\overrightarrow{EF}$, $\overrightarrow{FA}$-কে $\underline{a}$ ও $\underline{b}$-এর মাধ্যমে প্রকাশ করো এবং দেখাও যে, ছয়টি বাহু একই ক্রমে নিলে যোগফল $\underline{0}$।

::: sol
::: fig চিত্র: সুষম ষড়ভুজ $ABCDEF$, কেন্দ্র $O$
<svg viewBox="0 0 340 285" width="300" class="anim">
<polygon points="120,226.6 220,226.6 270,140 220,53.4 120,53.4 70,140" class="fillA s1"/>
<line x1="120" y1="226.6" x2="220" y2="226.6" class="sA thick arrow s2"/>
<text x="170" y="247.6" class="lbl tA s2" text-anchor="middle"><tspan text-decoration="underline">a</tspan></text>
<line x1="220" y1="226.6" x2="270" y2="140" class="sC thick arrow s2"/>
<text x="253.7" y="193.3" class="lbl tC s2" text-anchor="start"><tspan text-decoration="underline">b</tspan></text>
<line x1="120" y1="226.6" x2="170" y2="140" pathLength="1" class="draw aux s3"/>
<line x1="220" y1="226.6" x2="170" y2="140" pathLength="1" class="draw aux s3"/>
<line x1="270" y1="140" x2="170" y2="140" pathLength="1" class="draw aux s3"/>
<line x1="220" y1="53.4" x2="170" y2="140" pathLength="1" class="draw aux s3"/>
<line x1="120" y1="53.4" x2="170" y2="140" pathLength="1" class="draw aux s3"/>
<line x1="70" y1="140" x2="170" y2="140" pathLength="1" class="draw aux s3"/>
<line x1="270" y1="140" x2="220" y2="53.4" class="hl thick arrow s4"/>
<circle cx="170" cy="140" r="2.5" class="dot s3"/>
<text x="112" y="247.6" class="lbl s1" text-anchor="middle">A</text>
<text x="228" y="247.6" class="lbl s1" text-anchor="middle">B</text>
<text x="286" y="145" class="lbl s1" text-anchor="middle">C</text>
<text x="228" y="44.4" class="lbl s1" text-anchor="middle">D</text>
<text x="112" y="44.4" class="lbl s1" text-anchor="middle">E</text>
<text x="54" y="145" class="lbl s1" text-anchor="middle">F</text>
<text x="170" y="126" class="lbl s3" text-anchor="middle">O</text>
</svg>
:::

কেন্দ্র $O$-কে শীর্ষগুলোর সঙ্গে যোগ করলে ষড়ভুজটি ছয়টি সমান সমবাহু ত্রিভুজে ভাগ হয়। তাই $ABCO$ ও $BCDO$ দুটি সামান্তরিক (আসলে রম্বস)।

**$\overrightarrow{AC}$:** ত্রিভুজবিধি থেকে $\overrightarrow{AC}=\overrightarrow{AB}+\overrightarrow{BC}=\underline{a}+\underline{b}$।

**$\overrightarrow{CD}$:** $ABCO$ সামান্তরিক, তাই $\overrightarrow{AO}=\overrightarrow{BC}=\underline{b}$। আবার $BCDO$ সামান্তরিক, তাই $\overrightarrow{CD}=\overrightarrow{BO}$। তাহলে
$$\begin{aligned}
\overrightarrow{CD}=\overrightarrow{BO}&=\overrightarrow{AO}-\overrightarrow{AB} &&[\text{বিয়োগের ত্রিভুজবিধি}]\\
&=\underline{b}-\underline{a}
\end{aligned}$$

**বাকি তিনটি:** সুষম ষড়ভুজের বিপরীত বাহু সমান ও সমান্তরাল, কিন্তু একই ক্রমে ঘুরলে দিক বিপরীত। তাই
$$\overrightarrow{DE}=-\overrightarrow{AB}=-\underline{a},\qquad \overrightarrow{EF}=-\overrightarrow{BC}=-\underline{b}$$
$$\overrightarrow{FA}=-\overrightarrow{CD}=-(\underline{b}-\underline{a})=\underline{a}-\underline{b}$$
শেষ ধাপে $-\overrightarrow{BO}=\overrightarrow{OB}=\overrightarrow{AB}-\overrightarrow{AO}=\underline{a}-\underline{b}$ ধরলেও একই ফল পাওয়া যায়।

**ছয় বাহুর যোগফল:** প্রতিটি বাহুর সঙ্গে তার বিপরীত বাহুটি জোড়া নিই (বিনিময় ও সংযোগবিধি)।
$$\begin{aligned}
&(\overrightarrow{AB}+\overrightarrow{DE})+(\overrightarrow{BC}+\overrightarrow{EF})+(\overrightarrow{CD}+\overrightarrow{FA})\\
&=(\underline{a}-\underline{a})+(\underline{b}-\underline{b})+(\overrightarrow{CD}-\overrightarrow{CD})\\
&=\underline{0}+\underline{0}+\underline{0}=\underline{0}
\end{aligned}$$

**উত্তর:** $\overrightarrow{AC}=\underline{a}+\underline{b}$, $\overrightarrow{CD}=\underline{b}-\underline{a}$, $\overrightarrow{DE}=-\underline{a}$, $\overrightarrow{EF}=-\underline{b}$, $\overrightarrow{FA}=\underline{a}-\underline{b}$; যোগফল $\underline{0}$ (দেখানো হলো)।
:::
:::

::: steps ভেক্টরের যোগ-বিয়োগের অঙ্ক যেভাবে ধরবে
1. **বিয়োগ সরাও:** $-\overrightarrow{XY}$ দেখলে $\overrightarrow{YX}$ লেখো।
2. **সাজাও:** বিনিময় ও সংযোগবিধি দিয়ে এমনভাবে সাজাও যেন এক ভেক্টরের শেষ অক্ষর পরেরটির প্রথম অক্ষর হয়।
3. **জোড়ো:** ত্রিভুজবিধি দিয়ে মাঝের অক্ষর বাদ দাও।
4. **শেষটা দেখো:** শুরু ও শেষ অক্ষর একই হলে উত্তর $\underline{0}$; সংখ্যা $0$ নয়।
:::
