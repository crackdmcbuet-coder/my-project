# Islah-ur-Rusum (Thanvi) → Bengali: instructions for each page-batch agent

Source: scanned Urdu book "اصلاح الرسوم", Darul Isha'at Karachi edition. Page images:
/home/user/my-project/islahur-rusum/src/hi/q-NNN.png (NNN = PDF page; printed book page = PDF page + 3 from PDF 4 onward — always use the number printed at the page top).

For EACH page in your range, do two things.

## A. Faithful Urdu transcription  → /home/user/my-project/islahur-rusum/src/ur/qNNN-MMM.txt
- Open each image with Read. Transcribe the Urdu (and Arabic) text EXACTLY, line order preserved, in Unicode Urdu. Do not guess or "improve"; if a word is genuinely unreadable write ⟨?⟩.
- Before each page write a marker line: `=== ص <printed page number> (PDF NNN) ===`
- Headings (باب / فصل / bold titles) on their own line prefixed with `# `.
- Footnotes at page bottom (after the rule line, e.g. "(۱) ہلکا سمجھنا ۱۲"): put them after the page's text under a line `--- حواشی ---`, keeping their numbers.
- Ignore the running header "اصلاح الرسوم", the page number, and the "Telegram ..." watermark.
- Keep Qur'an/hadith Arabic exactly as printed, with diacritics if printed.

## B. Bengali translation  → /home/user/my-project/islahur-rusum/bn/qNNN-MMM.txt
Translate from YOUR transcription (re-check the image whenever unsure). Publication-grade standard Bengali Islamic-book prose (সাধু নয়, চলিত; শুদ্ধ, মার্জিত), faithful to meaning, not word-for-word, nothing added or softened. A sentence cut at a page break must be joined and translated whole (do not mark page breaks in Bengali). If your range starts mid-sentence, begin your Bengali from the first complete sentence and report the cut fragment; if it ends mid-sentence, finish the sentence using the next page image.

Markup (plain text, no Markdown other than this):
```
# অধ্যায়/বাব শিরোনাম          (e.g. "# দ্বিতীয় অধ্যায়" — only where the book has a باب)
## পরিচ্ছেদ শিরোনাম           (فصل → "## ষষ্ঠ পরিচ্ছেদ: বিবাহের রসম")
@sub: bold run-in sub-heading  (for bold inline titles like "منگنی", "ساچق")
@ar: Arabic line as printed (Qur'an/hadith/dua Arabic text)
@center: "Bengali meaning of the ayah" [সূরা নাম: আয়াত]
| verse line (poetry; meaning translation)
Paragraphs separated by a blank line. Numbered points keep their numbers: "১. ...", "২. ..."
Footnote: text[^1] in body, and a separate line  [^1]: footnote text   (number footnotes 1,2,3… within your file)
```
Conventions:
- Honorifics in full: আল্লাহ তাআলা; রাসূলুল্লাহ সাল্লাল্লাহু আলাইহি ওয়া সাল্লাম (for ﷺ / صلی اللہ علیہ وسلم); রাযিয়াল্লাহু আনহু/আনহা/আনহুম; রাহিমাহুল্লাহ; আলাইহিস সালাম.
- Bengali digits everywhere. Surah names in Bengali (সূরা নূর, সূরা বনী ইসরাঈল…).
- Thanvi's own glossary footnotes (e.g. "(۱) ہلکا سمجھنا ۱۲") → keep as footnotes, translated; drop the trailing "۱۲".
- Hadith references the author gives (e.g. "رواہ ابوداؤد", "مشکوۃ") keep in the text as he does.
- Keep Islamic/Urdu technical terms in Bengali script with established spellings: রসম (pl. রসম/রসমসমূহ), বিদআত, শিরক, ইসরাফ, রিয়া, তাফাখুর, মাহর/মোহর (use মোহর), নিকাহ, ওলিমা, জাহেয/যৌতুক (use "জাহেয (কন্যাকে দেওয়া উপঢৌকন)" on first use, then জাহেয), মঙ্গনি/বাগদান (use "মঙ্গনি (বাগদান)" first use), বরযাত্রী for برات, দুলহা/বর, দুলহান/কনে (use বর/কনে), ঢোল/দফ, মিরাসি (পেশাদার গায়ক) etc. Subcontinental custom names (ساچق, مہندی, منڈھا, بری, رتجگا, چوتھی, کنگنا…) → transliterate in Bengali + one-time short bracket gloss.
- Book/person names: হযরত ফাতিমা যাহরা রাযিয়াল্লাহু আনহা, উম্মাহাতুল মুমিনীন, মিশকাত, আবু দাউদ, তিরমিযী, বুখারী, মুসলিম, হেদায়া, দুররে মুখতার, শামী, ফাতাওয়া আলমগীরী.
- Absolutely no English, no translator comments, no [?] in the Bengali file.

## C. Notes → /home/user/my-project/islahur-rusum/notes/qNNN-MMM.txt
Bengali/English short list: unreadable words, uncertain readings, doubtful choices of meaning, custom-name glosses you invented, any suspected misprint, fragments at range edges. These never go into the Bengali file.

Final reply to the orchestrator: ≤6 lines — pages done, headings found (with PDF page), edge fragments, serious doubts.

## Book structure (for headings)
- باب = "# <ordinal> অধ্যায়" (দ্বিতীয় অধ্যায়, তৃতীয় অধ্যায়); فصل = "## <ordinal> পরিচ্ছেদ" (ordinal only, as the book prints; never invent topic titles). Bold topic titles inside a fasl = "@sub:".
- The ضمیمہ (appendix) at the end = "# পরিশিষ্ট", its فصلیں = "## প্রথম পরিচ্ছেদ" etc.
- Your range may begin mid-sentence: start from the first complete sentence. If it ends mid-sentence, finish the sentence from the next page image (src/hi/q-NNN.png) and stop.
