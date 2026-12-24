### বহুপদীকে একপদী দ্বারা ভাগ

::: concept সবাইকে সমান ভাগ
$6$টি আম, $4$টি কলা ও $8$টি লিচু $2$ জনের মধ্যে সমান ভাগ করবে। প্রত্যেকে পাবে $3$টি আম, $2$টি কলা ও $4$টি লিচু। প্রতিটি ফলই $2$ দিয়ে ভাগ হলো, কোনোটি বাদ গেল না।

সংখ্যায়: $\dfrac{6+4+8}{2}=\dfrac{18}{2}=9$, আবার $\dfrac62+\dfrac42+\dfrac82=3+2+4=9$।
:::

বহুপদীর বেলাতেও ভাজক প্রতিটি পদের নিচে বসে। গুণের বণ্টনবিধি দিয়ে তা দেখানো যায়; মনে রাখো, $d$ দিয়ে ভাগ করা আর $\dfrac1d$ দিয়ে গুণ করা একই কথা।

$$\begin{aligned}
(a+b+c)\div d &= (a+b+c)\times\frac1d \\[6pt]
&= a\times\frac1d+b\times\frac1d+c\times\frac1d \qquad [\text{গুণের বণ্টনবিধি}] \\[6pt]
&= \frac ad+\frac bd+\frac cd
\end{aligned}$$

::: formula বহুপদী ÷ একপদী
$$(a+b+c)\div d=\frac{a+b+c}{d}=\frac ad+\frac bd+\frac cd,\qquad d\neq0$$
পদ বিয়োগ আকারে থাকলে বিয়োগ চিহ্নই থাকে: $\dfrac{a-b}{d}=\dfrac ad-\dfrac bd$।
:::

::: fig চিত্র: উচ্চতা $d$ হলে তিন টুকরার প্রস্থ $\dfrac ad,\ \dfrac bd,\ \dfrac cd$; পুরো প্রস্থ তাদের যোগফল
<svg viewBox="0 0 440 190" width="420" class="anim">
<rect x="60" y="50" width="140" height="80" class="fillA sA s2"/>
<text x="130" y="96" class="lbl big s2" text-anchor="middle">a</text>
<text x="130" y="156" class="lbl s5" text-anchor="middle">a/d</text>
<rect x="200" y="50" width="100" height="80" class="fillB sB s3"/>
<text x="250" y="96" class="lbl big s3" text-anchor="middle">b</text>
<text x="250" y="156" class="lbl s5" text-anchor="middle">b/d</text>
<rect x="300" y="50" width="110" height="80" class="fillC sC s4"/>
<text x="355" y="96" class="lbl big s4" text-anchor="middle">c</text>
<text x="355" y="156" class="lbl s5" text-anchor="middle">c/d</text>
<rect x="60" y="50" width="350" height="80" pathLength="1" class="draw thick s1"/>
<text x="42" y="95" class="lbl s1" text-anchor="middle">d</text>
<text x="235" y="24" class="bn s1" text-anchor="middle">মোট ক্ষেত্রফল = a + b + c</text>
<line x1="62" y1="168" x2="408" y2="168" class="aux arrow2 s6"/>
<text x="235" y="185" class="bn tA s6" text-anchor="middle">পুরো প্রস্থ</text>
</svg>
:::

ছবিতে $a$, $b$, $c$ হলো তিনটি আয়তের ক্ষেত্রফল। ক্ষেত্রফলকে উচ্চতা $d$ দিয়ে ভাগ করলে প্রস্থ পাওয়া যায়। তিনটি প্রস্থ জুড়লে পুরো প্রস্থ, অর্থাৎ $\dfrac{a+b+c}{d}$।

::: steps বহুপদী ÷ একপদী
1. **ভেঙে লেখো:** প্রতিটি পদের নিচে ভাজক বসাও, মাঝের $+$ ও $-$ চিহ্ন ঠিক রাখো।
2. **প্রতিটি ভাগ করো:** একপদী ÷ একপদীর নিয়মে সহগ ভাগ, সূচক বিয়োগ।
3. **গুনে দেখো:** ভাজ্যে যতগুলো পদ, ভাগফলেও ততগুলো পদ আছে কি না।
:::

::: example উদাহরণ ১৪
$10x^5y^3-12x^3y^8+6x^4y^7$ কে $2x^2y^2$ দ্বারা ভাগ করো।

::: sol
$$\begin{aligned}
&\frac{10x^5y^3-12x^3y^8+6x^4y^7}{2x^2y^2} \\[6pt]
&= \frac{10x^5y^3}{2x^2y^2}-\frac{12x^3y^8}{2x^2y^2}+\frac{6x^4y^7}{2x^2y^2} \\[6pt]
&= 5x^{5-2}y^{3-2}-6x^{3-2}y^{8-2}+3x^{4-2}y^{7-2} \\
&= 5x^3y-6xy^6+3x^2y^5
\end{aligned}$$

**উত্তর:** $5x^3y-6xy^6+3x^2y^5$
:::
:::

::: example উদাহরণ ১৫
$35a^5b^4c+20a^6b^8c^3-40a^5b^6c^4$ কে $5a^2b^3c$ দ্বারা ভাগ করো।

::: sol
$$\begin{aligned}
&\frac{35a^5b^4c+20a^6b^8c^3-40a^5b^6c^4}{5a^2b^3c} \\[6pt]
&= \frac{35a^5b^4c}{5a^2b^3c}+\frac{20a^6b^8c^3}{5a^2b^3c}-\frac{40a^5b^6c^4}{5a^2b^3c} \\[6pt]
&= 7a^{5-2}b^{4-3}c^{1-1}+4a^{6-2}b^{8-3}c^{3-1}-8a^{5-2}b^{6-3}c^{4-1} \\
&= 7a^3bc^0+4a^4b^5c^2-8a^3b^3c^3 \\
&= 7a^3b+4a^4b^5c^2-8a^3b^3c^3 \qquad [\because c^0=1]
\end{aligned}$$

**উত্তর:** $7a^3b+4a^4b^5c^2-8a^3b^3c^3$
:::
:::

::: example উদাহরণ (ভাজক ঋণাত্মক)
$8x^3y^2-6x^2y^3+2xy$ কে $-2xy$ দ্বারা ভাগ করো।

::: sol
প্রতিটি পদকে নিজের চিহ্নসহ $-2xy$ দিয়ে ভাগ করি।

$$\begin{aligned}
&\frac{8x^3y^2-6x^2y^3+2xy}{-2xy} \\[6pt]
&= \frac{8x^3y^2}{-2xy}+\frac{-6x^2y^3}{-2xy}+\frac{2xy}{-2xy} \\[6pt]
&= -4x^{3-1}y^{2-1}+3x^{2-1}y^{3-1}-1 \\
&= -4x^2y+3xy^2-1
\end{aligned}$$

**উত্তর:** $-4x^2y+3xy^2-1$
:::
:::

::: warn
- শুধু প্রথম পদকে ভাগ করে থেমে যেও না: $\dfrac{6x^2+4x}{2x}=3x+2$, কিন্তু $3x+4x$ নয়।
- পুরো পদ কাটা গেলে $0$ নয়, $1$ থাকে: $\dfrac{4x^2+x}{x}=4x+1$, কিন্তু শুধু $4x$ নয়।
- ভাজক ঋণাত্মক হলে **প্রতিটি** পদের চিহ্ন বদলায়।
:::

::: task কাজ ১ (পাঠ্যবই পৃষ্ঠা ৬০)
$9x^4y^5+12x^8y^5+21x^9y^6$ কে $3x^3y^2$ দ্বারা ভাগ করো।

::: sol
$$\begin{aligned}
&\frac{9x^4y^5+12x^8y^5+21x^9y^6}{3x^3y^2} \\[6pt]
&= \frac{9x^4y^5}{3x^3y^2}+\frac{12x^8y^5}{3x^3y^2}+\frac{21x^9y^6}{3x^3y^2} \\[6pt]
&= 3x^{4-3}y^{5-2}+4x^{8-3}y^{5-2}+7x^{9-3}y^{6-2} \\
&= 3xy^3+4x^5y^3+7x^6y^4
\end{aligned}$$

**উত্তর:** $3xy^3+4x^5y^3+7x^6y^4$
:::
:::

::: task কাজ ২ (পাঠ্যবই পৃষ্ঠা ৬০)
$28a^5b^6-16a^6b^8-20a^7b^5$ কে $4a^4b^3$ দ্বারা ভাগ করো।

::: sol
$$\begin{aligned}
&\frac{28a^5b^6-16a^6b^8-20a^7b^5}{4a^4b^3} \\[6pt]
&= \frac{28a^5b^6}{4a^4b^3}-\frac{16a^6b^8}{4a^4b^3}-\frac{20a^7b^5}{4a^4b^3} \\[6pt]
&= 7a^{5-4}b^{6-3}-4a^{6-4}b^{8-3}-5a^{7-4}b^{5-3} \\
&= 7ab^3-4a^2b^5-5a^3b^2
\end{aligned}$$

**উত্তর:** $7ab^3-4a^2b^5-5a^3b^2$
:::
:::
