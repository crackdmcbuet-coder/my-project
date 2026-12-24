# অধ্যায় ১১ «বীজগাণিতিক অনুপাত ও সমানুপাত» — উত্তরমালা (answer key) transcription

Source: textbook উত্তরমালা, PDF page 356 (printed ৩৫১, bottom half: অনুশীলনী ১১.১ and ১১.২ up to প্রশ্ন ৯) and
PDF page 357 (printed ৩৫২, top: অনুশীলনী ১১.২ প্রশ্ন ১০–১৭; then অনুশীলনী ১২.১ begins).
Zoomed at 170 dpi; nothing illegible — no [?] marks.

"checked" = the mapper's own sympy / arithmetic verification (script:
/tmp/claude-0/s/518729737290/scratchpad/work/ch11/scripts/verify.py); it is not part of the key.

## অনুশীলনী ১১.১ (questions on PDF 221–222)

| প্রশ্ন | উত্তর (key, as printed) | checked |
|---|---|---|
| ১ | $a^2 : b^2$ | ok |
| ২ | $\pi : 2\sqrt{\pi}$ | ok (বৃত্তের পরিধি : বর্গের পরিসীমা $=2\pi r : 4r\sqrt{\pi}$; সরল করলে $\sqrt{\pi}:2$) |
| ৩ | $45,\ 60$ | ok |
| ৪ | $20\%$ | ok |
| ৫ | $18 : 25$ | ok (বিক্রয়মূল্য : ক্রয়মূল্য $=72:100$) |
| ৬ | $13 : 7$ | ok (বর্তমান বয়স $47$ ও $23$) |
| ৮ (ক) | $\dfrac{3}{4}$ | ok |
| ৮ (খ) | $\pm\sqrt{2ab-b^2}$ | ok (both signs satisfy the original equation, e.g. $a=2,b=1$) |
| ৮ (গ) | $\dfrac{1}{2},\ 2$ | ok |

**NO entry in the key:** ৭ (ক, খ, গ), ৯ (ক, খ), ১০, ১১, ১২, ১৩, ১৪, ১৫, ১৬, ১৭, ১৮, ১৯, ২০ — all are
"প্রমাণ করো / দেখাও যে" questions. Every one of these identities was confirmed true by sympy/numeric check as
transcribed in outline.md (see the remark on প্রশ্ন ১৩ there: needs $a\neq c$).

## অনুশীলনী ১১.২ (questions on PDF 226–227)

| প্রশ্ন | উত্তর (key, as printed) | checked |
|---|---|---|
| ৬ | $70\%$ | ok |
| ৭ | ক $40$ টাকা, খ $60$ টাকা, গ $120$ টাকা, ঘ $80$ টাকা | ok (ক : খ : গ : ঘ $=2:3:6:4$) |
| ৮ | $200,\ 240,\ 250$ | ok ($20:24:25$) |
| ৯ | $9,\ 15,\ 21$ (সে.মি.) | ok |
| ১০ | $81$ রান, $54$ রান, $36$ রান | ok ($9:6:4$) |
| ১১ | কর্মকর্তা $24000$ টাকা, অফিস সহকারী $12000$ টাকা, অফিস সহায়ক $6000$ টাকা | ok (প্রত্যেকের বেতন; $2\cdot4+7\cdot2+3\cdot1=25$ ভাগ) |
| ১২ | $44\%$ | ok |
| ১৩ | $1\%$ হ্রাস | ok |
| ১৪ | $532$ কুইন্টাল | ok |
| ১৫ | $8 : 9$ | ok ($\frac23:\frac34$) |
| ১৬ | $1440$ বর্গমিটার | ok |
| ১৭ | $13 : 12$ | ok (জেমির ঋণ : সিমির ঋণ $=1.3:1.2$) |

**NO entry in the key:** ১, ২, ৩, ৪, ৫ (বহুনির্বাচনি) and ১৮ (সৃজনশীল ক, খ, গ).

Mapper-computed answers for the unkeyed questions (verify again when solving):
- ১: (খ) $b^2=ac$
- ২: (গ) $8$ বছর (আরিফ $20$, আকিব $12$; $\frac{20+t}{12+t}=\frac75$)
- ৩: (খ) $35:35$ ($x:z=7:7=1:1$)
- ৪: (ঘ) $i$, $ii$ ও $iii$ ($x=4z$, $y=2z$: $y^2=zx$; $z:x=1:4$; $y^2+zx=8z^2=4yz$)
- ৫: (খ) $\dfrac{m+n}{m-n}$ (যোজন-বিয়োজন: $\frac{a+x}{a-x}=\frac{(m+n)^2}{(m-n)^2}$)
- ১৮ (ক): $11:10$ · ১৮ (খ): proof — $(y^2+z^2)(x+y)^2-(x^2+y^2)(y+z)^2=-2y(x-z)(xz-y^2)$, and $x\neq z$, $y\neq 0$ ·
  ১৮ (গ): $10\%$ (only the height changes: new volume $=xy\cdot 0.9z$)

## নমুনা প্রশ্ন (PDF 227–228)

**The key has NO entries at all for নমুনা প্রশ্ন (১–৬).**

Mapper-computed answers (verify again when solving):
- ১: side doubled ⇒ new area $=4$ গুণ, so the *increase* is $3$ গুণ → (খ) $3$ গুণ. (The wording "কতগুণ বৃদ্ধি পাবে"
  asks for the increase; option (গ) $4$ গুণ is the trap "কতগুণ হবে".)
- ২: (গ) $i$ ও $iii$ — $b:a=a:c$ gives $a^2=bc$ (i true); (ii) $\frac ba=\frac ca$ would force $b=c$ (false in general);
  (iii) from $\frac ab=\frac ca$ by যোজন-বিয়োজন (true).
- ৩: sides $9,12,15$ ⇒ difference $6$ → (খ)
- ৪: right triangle $9$-$12$-$15$ ⇒ area $54$ → (খ)
- ৫ (ক): $360:400=9:10$ · (খ): $50$ জন (অনুপস্থিত $10$, উপস্থিত $40$; $\frac{x-5}{4x+5}=\frac19$) ·
  (গ): $630$ বর্গ একক ($2x\cdot4y=336\Rightarrow xy=42$; $3x\cdot5y=15xy$)
- ৬ (ক): সংখ্যা $20$ ও $28$, ল.সা.গু. $140$ · (খ): proof ($(x^2+y^2)z-x(y^2+z^2)=(x-z)(xz-y^2)$) ·
  (গ): $7:10$ ($700$ মি.গ্রা. $=0.7$ গ্রাম; পানি $1$ গ্রাম) · (ঘ): proof ($x:y:z=3:4:6$)

## Answers to the textbook "কাজ" boxes (not in the key; mapper-computed)

- PDF 212 কাজ (ক): $3.5:5.6=1:1.6$ এবং $0.625:1$ (অর্থাৎ $a=1.6=\frac85$, $b=0.625=\frac58$) · (খ): $3x:5y=15:30=1:2$
- PDF 214 কাজ (ক): $t$ বছর পূর্বে বয়সের সমষ্টি $s-2t$; মাতা $\dfrac{r(s-2t)}{r+p}$, কন্যা $\dfrac{p(s-2t)}{r+p}$;
  $x$ বছর পরে অনুপাত $=\{r(s-2t)+(t+x)(r+p)\}:\{p(s-2t)+(t+x)(r+p)\}$
- PDF 214 কাজ (খ): সদৃশ ত্রিভুজ থেকে $\dfrac{h}{p+s}=\dfrac{r}{s}$ ⇒ ল্যাম্পপোস্টের উচ্চতা $h=\dfrac{r(p+s)}{s}$ মিটার
- PDF 224 কাজ (ক): ambiguous (see outline notes). If every student gives the same total amount:
  চাল : ডাল $=\left(35\cdot\frac34+25\cdot\frac57\right):\left(35\cdot\frac14+25\cdot\frac27\right)=\frac{1235}{28}:\frac{445}{28}=247:89$.
  (If read literally as "$3$ ভাগ ও $1$ ভাগ", "$5$ ভাগ ও $2$ ভাগ" per head: $230:85=46:17$.)
- PDF 224 কাজ (খ): আয় $=75\cdot100 : 100\cdot120 : 525\cdot30=7500:12000:15750=10:16:21$
