### কাজের সমাধান

::: task কাজ (পাঠ্যবই পৃষ্ঠা ২১১)
**(ক)** $\dfrac{\log a}{b-c}=\dfrac{\log b}{c-a}=\dfrac{\log c}{a-b}$ হলে $a^a\cdot b^b\cdot c^c$ এর মান নির্ণয় করো।

::: sol
ধরি, প্রতিটি অনুপাত $=k$। তাহলে $\log a=k(b-c)$, $\log b=k(c-a)$, $\log c=k(a-b)$।
$$\begin{aligned}
\log(a^a\cdot b^b\cdot c^c) &= a\log a+b\log b+c\log c \\
&= k\{a(b-c)+b(c-a)+c(a-b)\} \\
&= k(ab-ca+bc-ab+ca-bc) \\
&= 0=\log1
\end{aligned}$$
**উত্তর:** $a^a\cdot b^b\cdot c^c=1$
:::

**(খ)** $a,\ b,\ c$ পরপর তিনটি ধনাত্মক অখণ্ড সংখ্যা হলে প্রমাণ করো যে, $\log(1+ac)=2\log b$।

::: sol
সংখ্যা তিনটি পরপর, তাই মাঝের সংখ্যা $b$ হলে $a=b-1$ এবং $c=b+1$।
$$\begin{aligned}
1+ac &= 1+(b-1)(b+1) \\
&= 1+b^2-1 \\
&= b^2
\end{aligned}$$
দুই পাশে লগ নিয়ে, $\log(1+ac)=\log b^2=2\log b$ **(প্রমাণিত)**

**সংখ্যা দিয়ে দেখো:** $4,5,6$ নিলে $1+4\times6=25=5^2$।
:::

**(গ)** $a^2+b^2=7ab$ হলে দেখাও যে, $\log\left(\dfrac{a+b}3\right)=\dfrac12\log(ab)=\dfrac12(\log a+\log b)$।

::: sol
লগ আছে বলে $a>0,\ b>0$। দেওয়া আছে, $a^2+b^2=7ab$। বামপক্ষে $(a+b)^2$ বানাতে দুই পাশে $2ab$ যোগ করি:
$$\begin{aligned}
a^2+2ab+b^2 &= 9ab \\
(a+b)^2 &= 9ab \\
\left(\frac{a+b}3\right)^2 &= ab
\end{aligned}$$
দুই পাশে লগ নিয়ে,
$$\begin{aligned}
2\log\left(\frac{a+b}3\right) &= \log(ab) \\
\log\left(\frac{a+b}3\right) &= \frac12\log(ab)=\frac12(\log a+\log b)
\end{aligned}$$
**(দেখানো হলো)**
:::

**(ঘ)** $\log\left(\dfrac{x+y}3\right)=\dfrac12(\log x+\log y)$ হলে দেখাও যে, $\dfrac xy+\dfrac yx=7$।

::: sol
$$\begin{aligned}
2\log\left(\frac{x+y}3\right) &= \log x+\log y \\
\log\left(\frac{x+y}3\right)^2 &= \log(xy) \\
\left(\frac{x+y}3\right)^2 &= xy \qquad[\log m=\log n\Rightarrow m=n] \\
x^2+2xy+y^2 &= 9xy \\
x^2+y^2 &= 7xy
\end{aligned}$$
$x>0,\ y>0$ বলে $xy\neq0$; দুই পাশকে $xy$ দিয়ে ভাগ করে,
$$\frac{x^2}{xy}+\frac{y^2}{xy}=7 \quad\Rightarrow\quad \frac xy+\frac yx=7$$
**(দেখানো হলো)**
:::

**(ঙ)** $x=1+\log_a(bc)$, $y=1+\log_b(ca)$ এবং $z=1+\log_c(ab)$ হলে প্রমাণ করো যে, $xyz=xy+yz+zx$।

::: sol
$1$ কে যথাক্রমে $\log_a a$, $\log_b b$, $\log_c c$ লিখি:
$$\begin{aligned}
x &= \log_a a+\log_a(bc)=\log_a(abc) \\
y &= \log_b b+\log_b(ca)=\log_b(abc) \\
z &= \log_c c+\log_c(ab)=\log_c(abc)
\end{aligned}$$
প্রথমে ধরি $abc\neq1$; তখন $x,y,z$ কোনোটি শূন্য নয়। $abc=m$ লিখলে $\dfrac1x=\log_m a$, $\dfrac1y=\log_m b$, $\dfrac1z=\log_m c$।
$$\begin{aligned}
\frac1x+\frac1y+\frac1z &= \log_m a+\log_m b+\log_m c \\
&= \log_m(abc)=\log_m m=1
\end{aligned}$$
দুই পাশকে $xyz$ দিয়ে গুণ করে, $yz+zx+xy=xyz$।

আর $abc=1$ হলে $x=y=z=0$, তখন দুই পাশই $0$।

$\therefore xyz=xy+yz+zx$ **(প্রমাণিত)**
:::

**(চ)** $2\log_8(A)=p$, $2\log_2(2A)=q$ এবং $q-p=4$ হলে $A$ এর মান নির্ণয় করো।

::: sol
দুই লগের ভিত্তি আলাদা, তাই আগে সব ভিত্তি $2$-এ আনি। ধরি, $\log_2 A=t$।
$$\begin{aligned}
p &= 2\log_8 A=2\cdot\frac{\log_2 A}{\log_2 8}=\frac{2t}3 \\
q &= 2\log_2(2A)=2(\log_2 2+\log_2 A)=2+2t
\end{aligned}$$
$q-p=4$ থেকে,
$$\begin{aligned}
2+2t-\frac{2t}3 &= 4 \\
\frac{4t}3 &= 2 \\
t &= \frac32
\end{aligned}$$
$\therefore A=2^{\frac32}=\sqrt{2^3}=2\sqrt2$

**যাচাই:** $p=\dfrac23\cdot\dfrac32=1$, $q=2+3=5$; $q-p=4$, মিলে যায়।

**উত্তর:** $A=2\sqrt2$
:::
:::
