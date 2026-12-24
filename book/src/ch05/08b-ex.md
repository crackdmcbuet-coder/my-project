::: q ১০
সমাধান করো: $\dfrac{x-2}{x+2}+\dfrac{6(x-2)}{x-6}=1$
:::
::: sol
হর শূন্য হতে পারে না, তাই $x\neq-2$ এবং $x\neq6$।

$$\begin{aligned}
&\frac{x-2}{x+2}+\frac{6(x-2)}{x-6}=1 \\[4pt]
\text{বা, }\ &\frac{(x-2)(x-6)+6(x-2)(x+2)}{(x+2)(x-6)}=1 \\[4pt]
\text{বা, }\ &\frac{(x^2-8x+12)+6(x^2-4)}{x^2-4x-12}=1 \\[4pt]
\text{বা, }\ &\frac{7x^2-8x-12}{x^2-4x-12}=1 \\[4pt]
\text{বা, }\ &7x^2-8x-12=x^2-4x-12 \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &7x^2-8x-12-x^2+4x+12=0 \qquad [\,\text{পক্ষান্তর করে}\,] \\
\text{বা, }\ &6x^2-4x=0 \\
\text{বা, }\ &2x(3x-2)=0
\end{aligned}$$

$\therefore 2x=0$ অথবা $3x-2=0$

$2x=0$ হলে, $x=0$; আবার $3x-2=0$ হলে, $x=\dfrac23$। কোনো মানই হরকে শূন্য করে না।

**শুদ্ধি পরীক্ষা:** $x=0$ হলে $\dfrac{-2}{2}+\dfrac{-12}{-6}=-1+2=1$; $x=\dfrac23$ হলে $\dfrac{-4/3}{8/3}+\dfrac{-8}{-16/3}=-\dfrac12+\dfrac32=1$।

**উত্তর:** $x=0$ অথবা $x=\dfrac23$
:::

::: warn
$6x^2-4x=0$ এর উভয়পক্ষকে $x$ দিয়ে ভাগ কোরো না। তাতে $x=0$ মূলটি হারিয়ে যায়। সবসময় সাধারণ উৎপাদক হিসেবে $x$ বের করে নাও।
:::

::: q ১১
সমাধান করো: $\dfrac xa+\dfrac ax=\dfrac xb+\dfrac bx$
:::
::: sol
চলক $x$; $a,\ b$ ধ্রুবক। হরে আছে বলে $a,\ b,\ x$ কোনোটিই শূন্য নয়। আরও ধরি $a\neq b$, কারণ $a=b$ হলে দুই পক্ষ একই হয়ে যায় এবং $x$ এর যেকোনো অশূন্য মানে তা সত্য।

$$\begin{aligned}
&\frac xa+\frac ax=\frac xb+\frac bx \\[4pt]
\text{বা, }\ &\frac xa-\frac xb=\frac bx-\frac ax \qquad [\,\text{পক্ষান্তর করে}\,] \\[4pt]
\text{বা, }\ &\frac{bx-ax}{ab}=\frac{b-a}{x} \\[4pt]
\text{বা, }\ &\frac{x(b-a)}{ab}=\frac{b-a}{x} \\[4pt]
\text{বা, }\ &x^2(b-a)=ab(b-a) \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &x^2=ab \qquad [\,b-a\neq0 \text{ দ্বারা ভাগ করে}\,] \\
\text{বা, }\ &x=\pm\sqrt{ab}
\end{aligned}$$

বাস্তব মূলের জন্য $ab>0$ হতে হবে, অর্থাৎ $a$ ও $b$ একই চিহ্নের।

**শুদ্ধি পরীক্ষা:** $x^2=ab$ হলে $\dfrac ax=\dfrac{ax}{x^2}=\dfrac{ax}{ab}=\dfrac xb$ এবং একইভাবে $\dfrac bx=\dfrac xa$। তাই $x=\sqrt{ab}$ ও $x=-\sqrt{ab}$ দুটিতেই দুই পক্ষ সমান।

**উত্তর:** $x=\pm\sqrt{ab}$

(পাঠ্যবইয়ের উত্তরমালায় শুধু $\sqrt{ab}$ দেওয়া আছে; ঋণাত্মক মূল $-\sqrt{ab}$-ও সমীকরণটি সিদ্ধ করে।)
:::

::: q ১২
সমাধান করো: $\dfrac{x-a}{x-b}+\dfrac{x-b}{x-a}=\dfrac ab+\dfrac ba$
:::
::: sol
এখানে $a\neq0,\ b\neq0,\ x\neq a,\ x\neq b$; আরও ধরি $a\neq b$ (কারণ $a=b$ হলে দুই পক্ষই সবসময় $2$)। বামপক্ষের পদ দুটি একে অপরের উল্টো, তাই উদাহরণ ১১-এর মতো একটি অক্ষর ধরে নিলে কাজ সহজ হয়।

ধরি, $\dfrac{x-a}{x-b}=y$। তাহলে $\dfrac{x-b}{x-a}=\dfrac1y$ এবং সমীকরণটি দাঁড়ায়:

$$\begin{aligned}
&y+\frac1y=\frac ab+\frac ba \\[4pt]
\text{বা, }\ &y-\frac ab=\frac ba-\frac1y \qquad [\,\text{পক্ষান্তর করে}\,] \\[4pt]
\text{বা, }\ &\frac{by-a}{b}=\frac{by-a}{ay} \\[4pt]
\text{বা, }\ &ay(by-a)=b(by-a) \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &ay(by-a)-b(by-a)=0 \\
\text{বা, }\ &(by-a)(ay-b)=0
\end{aligned}$$

$\therefore by-a=0$ অথবা $ay-b=0$, অর্থাৎ $y=\dfrac ab$ অথবা $y=\dfrac ba$।

$y=\dfrac ab$ হলে,

$$\begin{aligned}
&\frac{x-a}{x-b}=\frac ab \\[4pt]
\text{বা, }\ &bx-ab=ax-ab \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &bx-ax=0 \\
\text{বা, }\ &x(b-a)=0 \\
\text{বা, }\ &x=0 \qquad [\,b-a\neq0\,]
\end{aligned}$$

আবার, $y=\dfrac ba$ হলে,

$$\begin{aligned}
&\frac{x-a}{x-b}=\frac ba \\[4pt]
\text{বা, }\ &ax-a^2=bx-b^2 \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &ax-bx=a^2-b^2 \\
\text{বা, }\ &x(a-b)=(a+b)(a-b) \\
\text{বা, }\ &x=a+b \qquad [\,a-b\neq0 \text{ দ্বারা ভাগ করে}\,]
\end{aligned}$$

**শুদ্ধি পরীক্ষা:** $x=0$ হলে বামপক্ষ $=\dfrac{-a}{-b}+\dfrac{-b}{-a}=\dfrac ab+\dfrac ba$; $x=a+b$ হলে বামপক্ষ $=\dfrac ba+\dfrac ab$। দুটিই ডানপক্ষের সমান।

**উত্তর:** $x=0$ অথবা $x=a+b$
:::

::: q ১৩
সমাধান সেট নির্ণয় করো: $\dfrac3x+\dfrac{4}{x+1}=2$
:::
::: sol
হর শূন্য হতে পারে না, তাই $x\neq0$ এবং $x\neq-1$।

$$\begin{aligned}
&\frac3x+\frac{4}{x+1}=2 \\[4pt]
\text{বা, }\ &\frac{3(x+1)+4x}{x(x+1)}=2 \\[4pt]
\text{বা, }\ &\frac{7x+3}{x^2+x}=2 \\[4pt]
\text{বা, }\ &2x^2+2x=7x+3 \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &2x^2-5x-3=0 \qquad [\,\text{পক্ষান্তর করে}\,] \\
\text{বা, }\ &2x^2-6x+x-3=0 \\
\text{বা, }\ &2x(x-3)+1(x-3)=0 \\
\text{বা, }\ &(x-3)(2x+1)=0
\end{aligned}$$

$\therefore x-3=0$ অথবা $2x+1=0$

$x-3=0$ হলে, $x=3$; আবার $2x+1=0$ হলে, $x=-\dfrac12$। কোনো মানই হরকে শূন্য করে না।

**শুদ্ধি পরীক্ষা:** $x=3$ হলে $\dfrac33+\dfrac44=2$; $x=-\dfrac12$ হলে $-6+8=2$।

**উত্তর:** সমাধান সেট $\left\{3,\ -\dfrac12\right\}$
:::

::: q ১৪
সমাধান সেট নির্ণয় করো: $\dfrac{x+7}{x+1}+\dfrac{2x+6}{2x+1}=5$
:::
::: sol
হর শূন্য হতে পারে না, তাই $x\neq-1$ এবং $x\neq-\dfrac12$।

লবগুলোকে হরের সাহায্যে ভেঙে লিখলে হিসাব ছোট হয়: $x+7=(x+1)+6$ এবং $2x+6=(2x+1)+5$।

$$\begin{aligned}
&\frac{(x+1)+6}{x+1}+\frac{(2x+1)+5}{2x+1}=5 \\[4pt]
\text{বা, }\ &1+\frac{6}{x+1}+1+\frac{5}{2x+1}=5 \\[4pt]
\text{বা, }\ &\frac{6}{x+1}+\frac{5}{2x+1}=3 \qquad [\,\text{পক্ষান্তর করে}\,] \\[4pt]
\text{বা, }\ &\frac{6(2x+1)+5(x+1)}{(x+1)(2x+1)}=3 \\[4pt]
\text{বা, }\ &\frac{17x+11}{2x^2+3x+1}=3 \\[4pt]
\text{বা, }\ &6x^2+9x+3=17x+11 \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &6x^2-8x-8=0 \qquad [\,\text{পক্ষান্তর করে}\,] \\
\text{বা, }\ &3x^2-4x-4=0 \qquad [\,2 \text{ দ্বারা ভাগ করে}\,] \\
\text{বা, }\ &3x^2-6x+2x-4=0 \\
\text{বা, }\ &3x(x-2)+2(x-2)=0 \\
\text{বা, }\ &(x-2)(3x+2)=0
\end{aligned}$$

$\therefore x-2=0$ অথবা $3x+2=0$

$x-2=0$ হলে, $x=2$; আবার $3x+2=0$ হলে, $x=-\dfrac23$। কোনো মানই হরকে শূন্য করে না।

**শুদ্ধি পরীক্ষা:** $x=2$ হলে $\dfrac93+\dfrac{10}{5}=3+2=5$; $x=-\dfrac23$ হলে $\dfrac{19/3}{1/3}+\dfrac{14/3}{-1/3}=19-14=5$।

**উত্তর:** সমাধান সেট $\left\{2,\ -\dfrac23\right\}$
:::

::: q ১৫
সমাধান সেট নির্ণয় করো: $\dfrac1x+\dfrac1a+\dfrac1b=\dfrac{1}{x+a+b}$
:::
::: sol
এখানে $a,\ b,\ x$ ও $x+a+b$ কোনোটিই শূন্য নয়; আরও ধরি $a+b\neq0$ (কারণ $a+b=0$ হলে দুই পক্ষই $\dfrac1x$ হয়ে যায়)। $x$ যুক্ত পদ দুটিকে এক পক্ষে আনি।

$$\begin{aligned}
&\frac1x+\frac1a+\frac1b=\frac{1}{x+a+b} \\[4pt]
\text{বা, }\ &\frac1a+\frac1b=\frac{1}{x+a+b}-\frac1x \qquad [\,\text{পক্ষান্তর করে}\,] \\[4pt]
\text{বা, }\ &\frac{b+a}{ab}=\frac{x-(x+a+b)}{x(x+a+b)} \\[4pt]
\text{বা, }\ &\frac{a+b}{ab}=\frac{-(a+b)}{x(x+a+b)} \\[4pt]
\text{বা, }\ &\frac{1}{ab}=\frac{-1}{x(x+a+b)} \qquad [\,a+b\neq0 \text{ দ্বারা ভাগ করে}\,] \\[4pt]
\text{বা, }\ &x(x+a+b)=-ab \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &x^2+ax+bx+ab=0 \\
\text{বা, }\ &x(x+a)+b(x+a)=0 \\
\text{বা, }\ &(x+a)(x+b)=0
\end{aligned}$$

$\therefore x+a=0$ অথবা $x+b=0$

$x+a=0$ হলে, $x=-a$; আবার $x+b=0$ হলে, $x=-b$।

**শুদ্ধি পরীক্ষা:** $x=-a$ হলে বামপক্ষ $=-\dfrac1a+\dfrac1a+\dfrac1b=\dfrac1b$ এবং ডানপক্ষ $=\dfrac{1}{-a+a+b}=\dfrac1b$। একইভাবে $x=-b$ হলে দুই পক্ষই $\dfrac1a$।

**উত্তর:** সমাধান সেট $\{-a,\ -b\}$
:::

::: q ১৬
সমাধান সেট নির্ণয় করো: $x+\dfrac1x=2$
:::
::: sol
হর শূন্য হতে পারে না, তাই $x\neq0$।

$$\begin{aligned}
&x+\frac1x=2 \\[4pt]
\text{বা, }\ &\frac{x^2+1}{x}=2 \\[4pt]
\text{বা, }\ &x^2+1=2x \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &x^2-2x+1=0 \qquad [\,\text{পক্ষান্তর করে}\,] \\
\text{বা, }\ &(x-1)^2=0 \qquad [\,a^2-2ab+b^2=(a-b)^2\,] \\
\text{বা, }\ &(x-1)(x-1)=0
\end{aligned}$$

$\therefore x-1=0$ অথবা $x-1=0$, অর্থাৎ $x=1,\ 1$।

মূল দুটি সমান। সেটে একই উপাদান একবারই লেখা হয়, তাই সমাধান সেটে উপাদান একটি।

**শুদ্ধি পরীক্ষা:** $x=1$ হলে $1+\dfrac11=2$।

**উত্তর:** সমাধান সেট $\{1\}$

(পাঠ্যবইয়ের উত্তরমালায় মূল দুটি আলাদা করে $1,\ 1$ লেখা আছে; সেট আকারে তা $\{1\}$।)
:::

::: q ১৭
সমাধান সেট নির্ণয় করো: $\dfrac{(x+1)^3-(x-1)^3}{(x+1)^2-(x-1)^2}=2$
:::
::: sol
আগে লব ও হর আলাদাভাবে সরল করি।

$$\begin{aligned}
\text{লব} &= (x+1)^3-(x-1)^3 \\
&= (x^3+3x^2+3x+1)-(x^3-3x^2+3x-1) \\
&= 6x^2+2
\end{aligned}$$

$$\begin{aligned}
\text{হর} &= (x+1)^2-(x-1)^2 \\
&= 4\cdot x\cdot1 \qquad [\,(a+b)^2-(a-b)^2=4ab\,] \\
&= 4x
\end{aligned}$$

হর শূন্য হতে পারে না, তাই $x\neq0$। এখন সমীকরণটি:

$$\begin{aligned}
&\frac{6x^2+2}{4x}=2 \\[4pt]
\text{বা, }\ &6x^2+2=8x \qquad [\,\text{আড়গুণন করে}\,] \\
\text{বা, }\ &6x^2-8x+2=0 \qquad [\,\text{পক্ষান্তর করে}\,] \\
\text{বা, }\ &3x^2-4x+1=0 \qquad [\,2 \text{ দ্বারা ভাগ করে}\,] \\
\text{বা, }\ &3x^2-3x-x+1=0 \\
\text{বা, }\ &3x(x-1)-1(x-1)=0 \\
\text{বা, }\ &(x-1)(3x-1)=0
\end{aligned}$$

$\therefore x-1=0$ অথবা $3x-1=0$

$x-1=0$ হলে, $x=1$; আবার $3x-1=0$ হলে, $x=\dfrac13$। কোনো মানই হরকে শূন্য করে না।

**শুদ্ধি পরীক্ষা:** $x=1$ হলে $\dfrac{6+2}{4}=2$; $x=\dfrac13$ হলে লব $=\dfrac69+2=\dfrac83$, হর $=\dfrac43$, তাই ভাগফল $2$।

**উত্তর:** সমাধান সেট $\left\{1,\ \dfrac13\right\}$
:::
