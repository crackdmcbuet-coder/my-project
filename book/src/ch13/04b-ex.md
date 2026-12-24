::: q ২১
কোনো সমান্তর ধারায় $p$ তম, $q$ তম ও $r$ তম পদ যথাক্রমে $a, b, c$ হলে, দেখাও যে,
$$a(q-r)+b(r-p)+c(p-q)=0$$
:::
::: sol
প্রশ্নে $a$ দিয়ে $p$ তম পদ বোঝানো হয়েছে। তাই ধরি, ধারাটির প্রথম পদ $x$ এবং সাধারণ অন্তর $d$।

$n$ তম পদ $=x+(n-1)d$ সূত্র থেকে,

$$\begin{aligned}
p \text{ তম পদ}:\quad & a=x+(p-1)d \\
q \text{ তম পদ}:\quad & b=x+(q-1)d \\
r \text{ তম পদ}:\quad & c=x+(r-1)d
\end{aligned}$$

জোড়ায় জোড়ায় বিয়োগ করে পাই,

$$\begin{aligned}
a-b &= (p-q)d \quad\ldots(1) \\
b-c &= (q-r)d \quad\ldots(2)
\end{aligned}$$

$(1)$ কে $(q-r)$ দ্বারা এবং $(2)$ কে $(p-q)$ দ্বারা গুণ করলে দুটির ডানপক্ষ সমান হয়:

$$\begin{aligned}
& (a-b)(q-r)=(p-q)(q-r)d=(b-c)(p-q) \\
\text{বা, }\ & a(q-r)-b(q-r)=b(p-q)-c(p-q) \\
\text{বা, }\ & a(q-r)-b(q-r)-b(p-q)+c(p-q)=0 \\
\text{বা, }\ & a(q-r)-b(q-r+p-q)+c(p-q)=0 \\
\text{বা, }\ & a(q-r)-b(p-r)+c(p-q)=0 \\
\therefore\ & a(q-r)+b(r-p)+c(p-q)=0
\end{aligned}$$

**(দেখানো হলো)**
:::

::: q ২২
দেখাও যে, $1+3+5+7+\cdots+125=169+171+173+\cdots+209$।
:::
::: sol
দুই পক্ষই সমান্তর ধারা। প্রতিটির পদসংখ্যা বের করে $S_n=\dfrac{n}{2}(a+p)$ সূত্রে সমষ্টি নির্ণয় করি; এখানে $p$ শেষ পদ।

**বামপক্ষ:** প্রথম পদ $a=1$, সাধারণ অন্তর $d=3-1=2$, শেষ পদ $125$। ধরি, পদসংখ্যা $n$।

$$\begin{aligned}
& 1+(n-1)\times2=125 \\
\text{বা, }\ & 2(n-1)=124 \\
\text{বা, }\ & n-1=62 \\
\therefore\ & n=63
\end{aligned}$$

$$\therefore\ \text{বামপক্ষ}=\frac{63}{2}(1+125)=\frac{63}{2}\times126=63\times63=3969$$

**ডানপক্ষ:** প্রথম পদ $a=169$, সাধারণ অন্তর $d=171-169=2$, শেষ পদ $209$। ধরি, পদসংখ্যা $m$।

$$\begin{aligned}
& 169+(m-1)\times2=209 \\
\text{বা, }\ & 2(m-1)=40 \\
\text{বা, }\ & m-1=20 \\
\therefore\ & m=21
\end{aligned}$$

$$\therefore\ \text{ডানপক্ষ}=\frac{21}{2}(169+209)=\frac{21}{2}\times378=21\times189=3969$$

$\therefore$ বামপক্ষ $=$ ডানপক্ষ। **(দেখানো হলো)**
:::

::: q ২৩
এক ব্যক্তি $2500$ টাকার একটি ঋণ কিছুসংখ্যক কিস্তিতে পরিশোধ করতে রাজি হন। প্রত্যেক কিস্তি পূর্বের কিস্তি থেকে $2$ টাকা বেশি। যদি প্রথম কিস্তি $1$ টাকা হয়, তবে কতগুলো কিস্তিতে ঐ ব্যক্তি তার ঋণ শোধ করতে পারবেন?
:::
::: sol
কিস্তিগুলো পরপর $1, 3, 5, 7,\ldots$ টাকা। এরা একটি সমান্তর ধারা গঠন করে, যার প্রথম পদ $a=1$ এবং সাধারণ অন্তর $d=2$।

ধরি, $n$টি কিস্তিতে ঋণ শোধ হবে। তাহলে প্রথম $n$ পদের সমষ্টি $S_n=2500$।

$$\begin{aligned}
& \frac{n}{2}\{2a+(n-1)d\}=2500 \\[5pt]
\text{বা, }\ & \frac{n}{2}\{2\times1+(n-1)\times2\}=2500 \\[5pt]
\text{বা, }\ & \frac{n}{2}(2+2n-2)=2500 \\[5pt]
\text{বা, }\ & \frac{n}{2}\times2n=2500 \\
\text{বা, }\ & n^2=2500 \\
\therefore\ & n=50 \qquad [\text{কিস্তির সংখ্যা ঋণাত্মক হতে পারে না}]
\end{aligned}$$

**উত্তর:** $50$টি কিস্তিতে

::: fig চিত্র: প্রতিটি নতুন কিস্তি বর্গটিকে এক ঘর বড় করে, তাই $n$টি কিস্তিতে মোট শোধ $n^2$ টাকা (প্রতি ঘর $=1$ টাকা)
<svg viewBox="0 0 440 170" width="420" class="anim">
<rect x="20" y="124" width="24" height="24" rx="3" class="fillA sA s1"/>
<text x="185" y="38" class="bn tA s1">১ম কিস্তি 1 টাকা, মোট শোধ 1 = 1² টাকা</text>
<rect x="20" y="98" width="24" height="24" rx="3" class="fillB sB s2"/>
<rect x="46" y="124" width="24" height="24" rx="3" class="fillB sB s2"/>
<rect x="46" y="98" width="24" height="24" rx="3" class="fillB sB s2"/>
<text x="185" y="64" class="bn tB s2">২য় কিস্তি 3 টাকা, মোট শোধ 4 = 2² টাকা</text>
<rect x="20" y="72" width="24" height="24" rx="3" class="fillC sC s3"/>
<rect x="46" y="72" width="24" height="24" rx="3" class="fillC sC s3"/>
<rect x="72" y="124" width="24" height="24" rx="3" class="fillC sC s3"/>
<rect x="72" y="98" width="24" height="24" rx="3" class="fillC sC s3"/>
<rect x="72" y="72" width="24" height="24" rx="3" class="fillC sC s3"/>
<text x="185" y="90" class="bn tC s3">৩য় কিস্তি 5 টাকা, মোট শোধ 9 = 3² টাকা</text>
<rect x="20" y="46" width="24" height="24" rx="3" class="fillD sD s4"/>
<rect x="46" y="46" width="24" height="24" rx="3" class="fillD sD s4"/>
<rect x="72" y="46" width="24" height="24" rx="3" class="fillD sD s4"/>
<rect x="98" y="124" width="24" height="24" rx="3" class="fillD sD s4"/>
<rect x="98" y="98" width="24" height="24" rx="3" class="fillD sD s4"/>
<rect x="98" y="72" width="24" height="24" rx="3" class="fillD sD s4"/>
<rect x="98" y="46" width="24" height="24" rx="3" class="fillD sD s4"/>
<text x="185" y="116" class="bn tD s4">৪র্থ কিস্তি 7 টাকা, মোট শোধ 16 = 4² টাকা</text>
<rect x="20" y="20" width="24" height="24" rx="3" class="fillA sA s5"/>
<rect x="46" y="20" width="24" height="24" rx="3" class="fillA sA s5"/>
<rect x="72" y="20" width="24" height="24" rx="3" class="fillA sA s5"/>
<rect x="98" y="20" width="24" height="24" rx="3" class="fillA sA s5"/>
<rect x="124" y="124" width="24" height="24" rx="3" class="fillA sA s5"/>
<rect x="124" y="98" width="24" height="24" rx="3" class="fillA sA s5"/>
<rect x="124" y="72" width="24" height="24" rx="3" class="fillA sA s5"/>
<rect x="124" y="46" width="24" height="24" rx="3" class="fillA sA s5"/>
<rect x="124" y="20" width="24" height="24" rx="3" class="fillA sA s5"/>
<text x="185" y="142" class="bn tA s5">৫ম কিস্তি 9 টাকা, মোট শোধ 25 = 5² টাকা</text>
</svg>
:::
:::

::: q ২৪
কোনো সমান্তর ধারার দুইটি নির্দিষ্ট পদ, $l$ তম পদ $l^2$ এবং $k$ তম পদ $k^2$।

(ক) ধারাটির প্রথম পদ $a$ এবং সাধারণ অন্তর $d$ ধরে উদ্দীপকের আলোকে দুইটি সমীকরণ তৈরি করো।

(খ) $(l+k)$ তম পদ নির্ণয় করো।

(গ) প্রমাণ করো, ধারাটির প্রথম $(l+k)$ সংখ্যক পদের সমষ্টি $\dfrac{l+k}{2}(l^2+k^2+l+k)$।
:::
::: sol
**(ক)** আমরা জানি, প্রথম পদ $a$ ও সাধারণ অন্তর $d$ হলে $n$ তম পদ $=a+(n-1)d$।

$l$ তম পদ $l^2$ এবং $k$ তম পদ $k^2$ বলে,

$$\begin{aligned}
a+(l-1)d &= l^2 \quad\ldots(1) \\
a+(k-1)d &= k^2 \quad\ldots(2)
\end{aligned}$$

**উত্তর:** $a+(l-1)d=l^2$ এবং $a+(k-1)d=k^2$

**(খ)** পদ দুইটি ভিন্ন, তাই $l\neq k$। $(1)$ থেকে $(2)$ বিয়োগ করে পাই,

$$\begin{aligned}
& (l-1)d-(k-1)d=l^2-k^2 \\
\text{বা, }\ & (l-k)d=(l+k)(l-k) \\
\therefore\ & d=l+k \qquad [(l-k)\neq0 \text{ দিয়ে ভাগ করে}]
\end{aligned}$$

$d$ এর মান $(1)$ এ বসিয়ে,

$$\begin{aligned}
a &= l^2-(l-1)(l+k) \\
&= l^2-(l^2+lk-l-k) \\
&= l+k-lk
\end{aligned}$$

$$\begin{aligned}
\therefore\ (l+k) \text{ তম পদ} &= a+(l+k-1)d \\
&= (l+k-lk)+(l+k-1)(l+k) \\
&= l+k-lk+(l+k)^2-(l+k) \\
&= (l+k)^2-lk \\
&= l^2+2lk+k^2-lk \\
&= l^2+lk+k^2
\end{aligned}$$

**উত্তর:** $l^2+lk+k^2$

**(গ)** প্রথম $(l+k)$ সংখ্যক পদের মধ্যে প্রথম পদ $a=l+k-lk$ এবং শেষ পদ, অর্থাৎ $(l+k)$ তম পদ, $p=l^2+lk+k^2$ [(খ) হতে]।

$S_n=\dfrac{n}{2}(a+p)$ সূত্রে $n=l+k$ বসিয়ে পাই,

$$\begin{aligned}
S_{l+k} &= \frac{l+k}{2}\{(l+k-lk)+(l^2+lk+k^2)\} \\[5pt]
&= \frac{l+k}{2}(l+k-lk+l^2+lk+k^2) \\[5pt]
&= \frac{l+k}{2}(l^2+k^2+l+k)
\end{aligned}$$

**(প্রমাণিত)**

**সংখ্যা দিয়ে যাচাই:** $l=2,\ k=3$ হলে $d=5,\ a=-1$; ধারাটি $-1+4+9+14+19+\cdots$। এর ২য় পদ $4=2^2$ ও ৩য় পদ $9=3^2$। প্রথম $5$ পদের সমষ্টি $45$, সূত্রেও $\dfrac52(4+9+2+3)=45$ ✓
:::
