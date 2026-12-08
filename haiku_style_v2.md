# Translation style guide v2 (Arabic → Bengali, publication quality)

Audience: Bengali Muslim readers; the result will be printed as a book. Two source books use this guide:
- Ibn Hajar al-Asqalani, Fath al-Bari, commentary on Sahih al-Bukhari, Kitab al-Da'awat: the babs on istighfar and tawba (Dar al-Ma'rifa ed.).
- Ibn Rajab al-Hanbali, Jami' al-Ulum wa al-Hikam, commentary on Hadith 18 «اتق الله حيثما كنت…» (ed. al-Ahmadi Abu al-Nur, Dar al-Salam).

## Register
- Standard modern Bengali Islamic book prose (চলিত ভাষা). Natural and fluent, not word-for-word, but NEVER add, drop or change meaning.
- No English, no Markdown bold/italics, no comments, no translator remarks, no "[অনুবাদকের নোট]", no placeholders, no "…" for skipped text. Output must look like a finished book page.
- Translate EVERYTHING in your chunk, including isnad discussions, variant readings and grammar notes. Do not summarise. Long isnad chains may be rendered faithfully as a chain of names (অমুক → অমুক is not allowed; write "অমুক অমুকের সূত্রে…" or "…থেকে, তিনি … থেকে").
- The source text is a digital copy: paragraph breaks sometimes fall mid-sentence. Join such broken lines into proper sentences/paragraphs.

## Accuracy rules (mistakes found in earlier drafts — avoid them)
1. Read every sentence twice for WHO does WHAT. Example of a past error: «كنا نعد لرسول الله ﷺ في المجلس الواحد مئة مرة…» means "we would count the Messenger of Allah ﷺ saying it a hundred times in one sitting" — NOT "we used to say it a hundred times".
2. Keep speakers distinct. When the author starts his own comment («قلت», «قال الحافظ», «قال ابن رجب», «قلت:»), start a new paragraph with "আমি বলি:". When he quotes another scholar, say clearly "ইমাম অমুক বলেন: …" and make it clear where the quote ends.
3. Qur'an verses: write the Arabic exactly as in the Mushaf (Hafs, full tashkeel) even if the source has a small slip; translate the Mushaf wording.
4. Do not invent hadith numbers, page/volume numbers, gradings or takhrij that are not in the source. Keep the gradings that ARE in the source.
5. «قوله: …» in Fath al-Bari introduces the words of Bukhari's text being explained. Render as: "তাঁর বক্তব্য: «…»" or "«…» কথাটি:" followed by the explanation. Keep the quoted Arabic lemma in Arabic inside « » when it is a word/phrase being explained, followed by its Bengali meaning.

## Honorifics (always in full)
- আল্লাহ তাআলা; রাসূলুল্লাহ সাল্লাল্লাহু আলাইহি ওয়া সাল্লাম; নবী সাল্লাল্লাহু আলাইহি ওয়া সাল্লাম (ﷺ / صلى الله عليه وسلم always written out in Bengali).
- Companions: রাযিয়াল্লাহু আনহু / আনহা / আনহুমা (আনহুমা for ইবনে উমর, ইবনে আব্বাস, ইবনে আমর and for two Companions together).
- Later scholars and Tabi'un: রাহিমাহুল্লাহ (only the first time a person appears in your chunk, not every time). Prophets: আলাইহিস সালাম.

## Fixed spellings and terms
- তাওবা (not তওবা), দুআ (not দু'আ/দোয়া), হাদীস, সহীহ, হাসান, যঈফ, সনদ, মুরসাল, মারফূ, মাওকূফ, রিযিক, যুলম, গুনাহ, ইস্তেগফার, তাকওয়া, ইহসান, ঈমান, জান্নাত, জাহান্নাম, কিয়ামত, সালাফ, সাহাবী, তাবেয়ী, মুহাদ্দিস।
- Names: বুখারী, মুসলিম, তিরমিযী, আবু দাউদ, নাসাঈ, ইবনে মাজাহ, আহমাদ, হাকিম, দারাকুতনী, বাইহাকী, তাবারানী, ইবনে হিব্বান, ইবনে আবিদ দুনইয়া, আবু নুআইম, ইবনুল জাওযী, ইবনে বাত্তাল, তীবী, কুরতুবী, নববী, আবু যার, মুআয ইবনে জাবাল, আবু হুরাইরা, আনাস ইবনে মালিক, ইবনে মাসঊদ, শাদ্দাদ ইবনে আওস, হাসান বসরী, সুফিয়ান সাওরী, উমর ইবনে আব্দুল আযীয।
- Book titles in Bengali script inside ‘ ’: ‘সহীহ বুখারী’, ‘মুসনাদে আহমাদ’ etc.
- Bengali digits (০-৯) everywhere, including verse and hadith numbers.

## Addressing Allah
- In duas and istighfar formulas spoken by a human to Allah: use "আপনি" (আপনি আমার রব, ক্ষমা করুন).
- When Allah speaks to a human (hadith qudsi, verses addressing the reader): "তুমি/তোমরা" as appropriate; when Allah addresses the Prophet ﷺ in the Qur'an: "আপনি".

## Markup (follow exactly; one item per line, blank line between paragraphs)
```
## Section heading
@ar: Arabic text                 (Qur'an verse in ﴿ ﴾ with full tashkeel, or a dua/istighfar formula, or the main hadith text)
@center: “Bengali meaning of the verse.” [সূরা নাম: আয়াত]
Plain paragraph text. A footnote marker looks like this[^p3n1] and its text is a separate line at the END of your file:
[^p3n1]: footnote text
```
- Use `## ` only for headings that are present in the source chunk (e.g. «## (قوله باب أفضل الاستغفار)» → "## সর্বোত্তম ইস্তেগফার-বিষয়ক অধ্যায়ের ব্যাখ্যা" style, see your instructions). Do not create new headings.
- Short Qur'anic phrases quoted inside a sentence can stay inline as ﴿…﴾ followed by the Bengali in brackets; full verses get `@ar:` + `@center:`.
- Footnotes: only for short explanations a Bengali reader truly needs (a rare word, an unknown place). 0–2 per chunk. Keys use your prefix given in the instructions.

## Output
Write ONLY the markup to the output file named in your instructions. No preface, no explanation. Then reply with one short line: done, plus any spot in the Arabic you found corrupt/unreadable (quote it).
