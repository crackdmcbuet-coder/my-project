::: q ১৩
আড়গুণন পদ্ধতিতে সমাধান করো:
$$\begin{aligned}
ax+by &= a^2+b^2 \\
2bx-ay &= ab
\end{aligned}$$
:::
::: sol
পক্ষান্তর করে দুটি সমীকরণেরই ডানপক্ষ $0$ করি:
$$\begin{aligned}
ax+by-(a^2+b^2) &= 0 \qquad\cdots(1) \\
2bx-ay-ab &= 0 \qquad\cdots(2)
\end{aligned}$$

$a_1x+b_1y+c_1=0$ ও $a_2x+b_2y+c_2=0$ এর সাথে তুলনা করে পাই,

$a_1=a,\ b_1=b,\ c_1=-(a^2+b^2)$ এবং $a_2=2b,\ b_2=-a,\ c_2=-ab$

$$\text{মনে রাখার ছক:}\qquad\begin{array}{r|rcrcrcr}
 & & x & & y & & 1 & \\
a & b & & -(a^2+b^2) & & a & & b \\
2b & -a & & -ab & & 2b & & -a
\end{array}$$

আড়গুণন সূত্র
$$\frac{x}{b_1c_2-b_2c_1}=\frac{y}{c_1a_2-c_2a_1}=\frac{1}{a_1b_2-a_2b_1}$$
এর হর তিনটি আলাদা করে বের করি।

**$x$ এর হর:**
$$\begin{aligned}
b_1c_2-b_2c_1 &= b\times(-ab)-(-a)\times\{-(a^2+b^2)\} \\
&= -ab^2-a(a^2+b^2) \\
&= -ab^2-a^3-ab^2 \\
&= -a^3-2ab^2 \\
&= -a(a^2+2b^2)
\end{aligned}$$

**$y$ এর হর:**
$$\begin{aligned}
c_1a_2-c_2a_1 &= -(a^2+b^2)\times 2b-(-ab)\times a \\
&= -2a^2b-2b^3+a^2b \\
&= -a^2b-2b^3 \\
&= -b(a^2+2b^2)
\end{aligned}$$

**$1$ এর হর:**
$$\begin{aligned}
a_1b_2-a_2b_1 &= a\times(-a)-2b\times b \\
&= -a^2-2b^2 \\
&= -(a^2+2b^2)
\end{aligned}$$

$$\therefore\ \frac{x}{-a(a^2+2b^2)}=\frac{y}{-b(a^2+2b^2)}=\frac{1}{-(a^2+2b^2)}$$

$a$ ও $b$ একসাথে $0$ না হলে $a^2+2b^2\neq0$, তাই এই উৎপাদকটি কাটা যায়।

সুতরাং, $x=\dfrac{-a(a^2+2b^2)}{-(a^2+2b^2)}=a$

আবার, $y=\dfrac{-b(a^2+2b^2)}{-(a^2+2b^2)}=b$

**শুদ্ধি পরীক্ষা:** $a\cdot a+b\cdot b=a^2+b^2$ এবং $2b\cdot a-a\cdot b=ab$।

**উত্তর:** $(x,y)=(a,b)$
:::

::: q ১৪
আড়গুণন পদ্ধতিতে সমাধান করো:
$$\begin{aligned}
y(3+x)&=x(6+y) \\
3(3+x)&=5(y-1)
\end{aligned}$$
:::
::: sol
আগে গুণ করে সমীকরণ দুটিকে $ax+by+c=0$ আকারে আনি।

**প্রথম সমীকরণ:**
$$\begin{aligned}
y(3+x) &= x(6+y) \\
\text{বা, } 3y+xy &= 6x+xy \\
\text{বা, } 3y &= 6x \qquad [\text{উভয়পক্ষ থেকে } xy \text{ বিয়োগ করে}] \\
\text{বা, } y &= 2x \qquad [\text{উভয়পক্ষকে } 3 \text{ দ্বারা ভাগ করে}] \\
\text{বা, } 2x-y &= 0
\end{aligned}$$

**দ্বিতীয় সমীকরণ:**
$$\begin{aligned}
3(3+x) &= 5(y-1) \\
\text{বা, } 9+3x &= 5y-5 \\
\text{বা, } 3x-5y+9+5 &= 0 \\
\text{বা, } 3x-5y+14 &= 0
\end{aligned}$$

অর্থাৎ সমীকরণ দুটি হলো
$$\begin{aligned}
2x-y+0 &= 0 \qquad\cdots(1) \\
3x-5y+14 &= 0 \qquad\cdots(2)
\end{aligned}$$

$a_1x+b_1y+c_1=0$ ও $a_2x+b_2y+c_2=0$ এর সাথে তুলনা করে পাই,

$a_1=2,\ b_1=-1,\ c_1=0$ এবং $a_2=3,\ b_2=-5,\ c_2=14$

$$\text{মনে রাখার ছক:}\qquad\begin{array}{r|rcrcrcr}
 & & x & & y & & 1 & \\
2 & -1 & & 0 & & 2 & & -1 \\
3 & -5 & & 14 & & 3 & & -5
\end{array}$$

আড়গুণন সূত্র $\dfrac{x}{b_1c_2-b_2c_1}=\dfrac{y}{c_1a_2-c_2a_1}=\dfrac{1}{a_1b_2-a_2b_1}$ থেকে পাই,
$$
\frac{x}{(-1)\times 14-(-5)\times 0}=\frac{y}{0\times 3-14\times 2}=\frac{1}{2\times (-5)-3\times (-1)}$$
বা, $\dfrac{x}{-14-0}=\dfrac{y}{0-28}=\dfrac{1}{-10+3}$

বা, $\dfrac{x}{-14}=\dfrac{y}{-28}=\dfrac{1}{-7}$

সুতরাং, $\dfrac{x}{-14}=\dfrac{1}{-7}$ বা, $x=\dfrac{-14}{-7}=2$

আবার, $\dfrac{y}{-28}=\dfrac{1}{-7}$ বা, $y=\dfrac{-28}{-7}=4$

**শুদ্ধি পরীক্ষা:** প্রথমটিতে $4(3+2)=20$ ও $2(6+4)=20$; দ্বিতীয়টিতে $3(3+2)=15$ ও $5(4-1)=15$। দুটিতেই উভয়পক্ষ সমান।

**উত্তর:** $(x,y)=(2,4)$
:::

::: q ১৫
আড়গুণন পদ্ধতিতে সমাধান করো:
$$\begin{aligned}
(x+2)(y-3)&=y(x-1) \\
5x-11y-8&=0
\end{aligned}$$
:::
::: sol
দ্বিতীয় সমীকরণটি $ax+by+c=0$ আকারেই আছে। প্রথমটিকে গুণ করে এই আকারে আনি:
$$\begin{aligned}
(x+2)(y-3) &= y(x-1) \\
\text{বা, } xy-3x+2y-6 &= xy-y \\
\text{বা, } -3x+2y-6 &= -y \qquad [\text{উভয়পক্ষ থেকে } xy \text{ বিয়োগ করে}] \\
\text{বা, } -3x+3y-6 &= 0 \\
\text{বা, } x-y+2 &= 0 \qquad [\text{উভয়পক্ষকে } -3 \text{ দ্বারা ভাগ করে}]
\end{aligned}$$

অর্থাৎ সমীকরণ দুটি হলো
$$\begin{aligned}
x-y+2 &= 0 \qquad\cdots(1) \\
5x-11y-8 &= 0 \qquad\cdots(2)
\end{aligned}$$

$a_1x+b_1y+c_1=0$ ও $a_2x+b_2y+c_2=0$ এর সাথে তুলনা করে পাই,

$a_1=1,\ b_1=-1,\ c_1=2$ এবং $a_2=5,\ b_2=-11,\ c_2=-8$

$$\text{মনে রাখার ছক:}\qquad\begin{array}{r|rcrcrcr}
 & & x & & y & & 1 & \\
1 & -1 & & 2 & & 1 & & -1 \\
5 & -11 & & -8 & & 5 & & -11
\end{array}$$

আড়গুণন সূত্র $\dfrac{x}{b_1c_2-b_2c_1}=\dfrac{y}{c_1a_2-c_2a_1}=\dfrac{1}{a_1b_2-a_2b_1}$ থেকে পাই,
$$
\frac{x}{(-1)\times (-8)-(-11)\times 2}=\frac{y}{2\times 5-(-8)\times 1}=\frac{1}{1\times (-11)-5\times (-1)}$$
বা, $\dfrac{x}{8+22}=\dfrac{y}{10+8}=\dfrac{1}{-11+5}$

বা, $\dfrac{x}{30}=\dfrac{y}{18}=\dfrac{1}{-6}$

সুতরাং, $\dfrac{x}{30}=\dfrac{1}{-6}$ বা, $x=\dfrac{30}{-6}=-5$

আবার, $\dfrac{y}{18}=\dfrac{1}{-6}$ বা, $y=\dfrac{18}{-6}=-3$

**শুদ্ধি পরীক্ষা:** প্রথমটিতে $(-5+2)(-3-3)=(-3)\times(-6)=18$ ও $-3(-5-1)=18$, উভয়পক্ষ সমান; দ্বিতীয়টিতে $5(-5)-11(-3)-8=-25+33-8=0$।

**উত্তর:** $(x,y)=(-5,-3)$
:::
