# Translation style guide (Arabic → Bengali, publication quality)

Source: Imam al-Nawawi, al-Adhkar, "Kitab al-Istighfar" (ed. Muhyiddin Mistu, Dar Ibn Kathir 1990).
Audience: Bengali Muslim readers; the result will be printed as a book.

## Register
- Standard Bengali Islamic book prose (সাধু-মিশ্রিত নয়, চলিত ভাষা). Natural, fluent, not word-for-word.
- No English, no Markdown bold/italics, no comments, no translator remarks, no "[অনুবাদকের নোট]", no placeholders. Output must look like a finished book page.

## Honorifics (always in full)
- আল্লাহ তাআলা; রাসূলুল্লাহ সাল্লাল্লাহু আলাইহি ওয়া সাল্লাম; নবী সাল্লাল্লাহু আলাইহি ওয়া সাল্লাম
- রাযিয়াল্লাহু আনহু / আনহা / আনহুমা (two people or father+son like ইবনে উমর, ইবনে আব্বাস, ইবনে মাসঊদ → আনহু for ইবনে মাসঊদ; আনহুমা for ইবনে উমর, ইবনে আব্বাস)
- Later scholars: রাহিমাহুল্লাহ. Prophets: আলাইহিস সালাম.
- When Nawawi writes "رضي الله عنه" for a non-Companion (e.g. al-Rabi' ibn Khuthaym, al-Fudayl, Rabi'a, al-Khattabi), render it as রাহিমাহুল্লাহ / রাহিমাহাল্লাহ.

## Spellings
তিরমিযী, আবু দাউদ, ইবনে মাজাহ, বুখারী, মুসলিম, হাকিম, খাত্তাবী, আবু হুরাইরা, ইবনে উমর, ইবনে আব্বাস, ইবনে মাসঊদ, শাদ্দাদ ইবনে আওস, আগার আল-মুযানী, আনাস, আব্দুল্লাহ ইবনে বুসর, রবী' ইবনে খুসাইম, ফুযাইল, রাবেয়া আল-আদাবিয়্যা, আবু বকর সিদ্দীক।
Terms kept in Bengali script: ইস্তেগফার, তাওবা, সহীহ, হাসান, সনদ, মাজলিস। Use Bengali digits (০-৯) everywhere.
"روينا في صحيح مسلم" → "সহীহ মুসলিমে আমরা বর্ণনা করেছি" (keep Nawawi's first person "আমরা বর্ণনা করেছি").
"قلت:" → "আমি বলি:".

## Markup (follow exactly; one item per line, blank line between paragraphs)
```
## Section heading               (for باب / فصل headings)
@ar: Arabic text                 (Qur'an verse in ﴿ ﴾ with full tashkeel, or the Arabic wording of a dua/istighfar formula)
@center: “Bengali meaning of the verse.” [সূরা নাম: আয়াত]
Plain paragraph text. A footnote marker looks like this[^p3n1] and its text is a separate line:
[^p3n1]: footnote text
```
- Chapter headings: "## কিতাবুল ইস্তেগফার" style is NOT needed — use exactly the headings given in your instructions.
- Hadith numbering: begin each hadith paragraph with its number in Bengali, e.g. "১. সহীহ মুসলিমে ..." (use the first number in the source bracket, e.g. [3/ 1051] → ৩).
- Qur'an: every verse quoted gets an `@ar:` line (correct Uthmani-style tashkeel, in ﴿ ﴾) followed by an `@center:` line with the Bengali meaning in “ ” and the reference in [ ]. Surah names in Bengali (সূরা গাফির, সূরা মুহাম্মাদ, সূরা নিসা, সূরা আলে ইমরান, সূরা আনফাল, সূরা হূদ, সূরা নূহ). If the source quotes a verse only partially and says "الآية", translate the part quoted.
- Istighfar/dua formulas inside hadiths: give the Arabic once on an `@ar:` line with full tashkeel, then the Bengali meaning in the paragraph.
- Footnotes: only for short word explanations that a Bengali reader needs, or to note that a hadith is from the Qur'an verse etc. Do NOT invent hadith numbers, page numbers or gradings. Do NOT add takhrij. Keep footnotes rare (0–2 per part). Footnote keys must use your part's prefix (p1n1, p1n2 … for part 1; p2n1 … for part 2, etc.).
- Nawawi's own lexical notes ("قلت: أبوء ...") stay in the body as a normal paragraph starting "আমি বলি:".

## Output
Write ONLY the markup to the output file named in your instructions. No preface, no explanation.
