package com.example.data.content

data class RomajiLetter(
    val letter: String,
    val isCoreJapanese: Boolean,
    val kanaExamples: String,
    val malayalamSound: String,
    val phoneticNoteEn: String,
    val phoneticNoteMl: String,
    val sampleWordJa: String,
    val sampleWordRomaji: String,
    val sampleMeaningEn: String,
    val sampleMeaningMl: String
)

object RomajiContent {
    val lettersAZ: List<RomajiLetter> = listOf(
        RomajiLetter("A", true, "あ / ア", "അ", "Short, crisp 'a' like 'father'. Never 'ae' as in 'cat'.", "'അ' എന്ന ഹ്രസ്വ സ്വരം.", "あさ (朝)", "asa", "Morning", "രാവിലെ"),
        RomajiLetter("B", true, "ば・び・ぶ・べ・ぼ", "ബ", "Voiced bilabial 'b', same as English/Malayalam 'ബ'.", "സാധാരണ 'ബ' ശബ്ദം.", "べんきょう (勉強)", "benkyou", "Study", "പഠനം"),
        RomajiLetter("C", false, "ち (chi) • ちゃ (cha)", "ച", "Never stands alone in Hepburn Romaji; only appears in 'ch' (ち/ちゃ/ちゅ/ちょ).", "തനിച്ച് ഉപയോഗിക്കാറില്ല; 'ch' (ച/ചി) ആയി മാത്രം വരുന്നു.", "ちかてつ (地下鉄)", "chikatetsu", "Subway", "മെട്രോ / സബ്‌വേ"),
        RomajiLetter("D", true, "だ・で・ど", "ദ", "Soft dental 'd' as in Malayalam 'ദ'. Before 'i'/'u', Hepburn writes 'ji'/'zu'.", "മൃദുവായ 'ദ' ശബ്ദം.", "でんしゃ (電車)", "densha", "Train", "ട്രെയിൻ"),
        RomajiLetter("E", true, "え / エ", "എ", "Pure short 'e' as in 'met'.", "'എ' എന്ന ശുദ്ധ സ്വരം.", "えき (駅)", "eki", "Station", "സ്റ്റേഷൻ"),
        RomajiLetter("F", true, "ふ (fu) • ファ–フォ", "ഫ", "Soft bilabial 'f' blown gently between both lips without biting the lower lip.", "ചുണ്ടുകൾ തമ്മിൽ ചേർക്കാതെ മൃദുവായി ഊതുന്ന 'ഫു'.", "ふじさん (富士山)", "Fujisan", "Mt. Fuji", "ഫുജി പർവ്വതം"),
        RomajiLetter("G", true, "が・ぎ・ぐ・げ・ご", "ഗ", "Always hard 'g' as in 'go', never soft 'j'.", "എപ്പോഴും 'ഗ' ശബ്ദം.", "がっこう (学校)", "gakkou", "School", "സ്കൂൾ"),
        RomajiLetter("H", true, "は・ひ・へ・ほ", "ഹ", "Breathy 'h'. Note: particle は is pronounced 'wa', and へ is 'e'.", "'ഹ' ശബ്ദം (പാർട്ടിക്കിൾ は = 'വ').", "はたらく (働く)", "hataraku", "To work", "ജോലി ചെയ്യുക"),
        RomajiLetter("I", true, "い / イ", "ഇ", "Short 'ee' as in 'machine'.", "'ഇ' എന്ന ഹ്രസ്വ സ്വരം.", "いしゃ (医者)", "isha", "Doctor", "ഡോക്ടർ"),
        RomajiLetter("J", true, "じ・じゃ・じゅ・じょ", "ജ", "Soft 'j' as in 'jeans'.", "'ജ' / 'ജി' ശബ്ദം.", "じかん (時間)", "jikan", "Time", "സമയം"),
        RomajiLetter("K", true, "か・き・く・け・こ", "ക", "Clean unaspirated 'k' as in 'sky'.", "'ക' ശബ്ദം.", "かいしゃ (会社)", "kaisha", "Company", "കമ്പനി"),
        RomajiLetter("L", false, "ら行 (R-row used)", "ല / ര", "Not used in native Hepburn Romaji; foreign 'L' sounds are adapted using the R-row (らりるれろ).", "ജാപ്പനീസിൽ പ്രത്യേക 'L' ഇല്ല; പകരം R-നിര (ら・り・る・れ・ろ) ഉപയോഗിക്കുന്നു.", "レモン", "remon", "Lemon", "നാരങ്ങ"),
        RomajiLetter("M", true, "ま・み・む・め・も", "മ", "Same as English 'm'. Syllabic ん also sounds like 'm' before b/p/m.", "'മ' ശബ്ദം (b/p/m മുമ്പ് ん ഉം 'മ' ആകും).", "みず (水)", "mizu", "Water", "വെള്ളം"),
        RomajiLetter("N", true, "な・に・ぬ・ね・の・ん", "ന / ൻ", "Both the N-row (na-no) and standalone nasal ん (n). Use apostrophe n' before vowels (しんい shin'i).", "'ന' നിരയും സ്വതന്ത്ര 'ൻ' (ん) ശബ്ദവും.", "にほん (日本)", "Nihon", "Japan", "ജപ്പാൻ"),
        RomajiLetter("O", true, "お / オ", "ഒ", "Pure rounded 'o' as in 'more'.", "'ഒ' എന്ന ശുദ്ധ സ്വരം.", "おちゃ (お茶)", "ocha", "Green tea", "ചായ"),
        RomajiLetter("P", true, "ぱ・ぴ・ぷ・ぺ・ぽ", "പ", "Crisp 'p' formed with handakuten circle (゜).", "'പ' ശബ്ദം (ഹന്ദകുതെൻ ゜).", "パソコン", "pasokon", "Personal computer", "കമ്പ്യൂട്ടർ"),
        RomajiLetter("Q", false, "ク / キュー (loanwords)", "ക്യു", "Not used in Japanese Romaji; English 'Q' is transliterated as ク (ku) or キュー (kyū).", "ജാപ്പനീസ് റോമാജിയിൽ ഇല്ല; വിദേശ പദങ്ങളിൽ ク/キュー ആയി എഴുതുന്നു.", "クイズ", "kuizu", "Quiz", "ക്വിസ്"),
        RomajiLetter("R", true, "ら・り・る・れ・ろ", "ര", "Light single tongue-tap between English 'r' and 'l' (similar to Malayalam 'ര').", "നാവ് മൃദുവായി തട്ടുന്ന 'ര' ശബ്ദം.", "りょこう (旅行)", "ryokou", "Travel", "യാത്ര"),
        RomajiLetter("S", true, "さ・す・せ・そ・し (shi)", "സ / ഷ", "Always sharp 's' (never 'z'). Before 'i', becomes 'shi' (し).", "'സ' ശബ്ദം; 'i' യ്ക്ക് മുമ്പ് 'ഷി' (し).", "さくら (桜)", "sakura", "Cherry blossom", "ചെറി പൂവ്"),
        RomajiLetter("T", true, "た・て・と・ち (chi)・つ (tsu)", "ത", "Clean 't'. Changes to 'chi' (ち) before i and 'tsu' (つ) before u.", "'ത' ശബ്ദം; ち='ചി', つ='ത്സു'.", "たべる (食べる)", "taberu", "To eat", "കഴിക്കുക"),
        RomajiLetter("U", true, "う / ウ", "ഉ", "Soft unrounded 'u' with relaxed lips (not tightly rounded).", "ചുണ്ടുകൾ അധികം ഉരുട്ടാതെ പറയുന്ന മൃദു 'ഉ'.", "うみ (海)", "umi", "Ocean / Sea", "കടൽ"),
        RomajiLetter("V", false, "ヴ / バ行 (loanwords)", "വ / ബ", "Only used in foreign loanwords with ヴ (va/vi/vu/ve/vo); often pronounced like 'b' in speech.", "വിദേശ പദങ്ങളിൽ ヴ ആയി ഉപയോഗിക്കുന്നു; പലപ്പോഴും 'ബ' പോലെ ഉച്ചരിക്കുന്നു.", "ヴァイオリン", "vaiorin", "Violin", "വയലിൻ"),
        RomajiLetter("W", true, "わ (wa) • を (wo/o)", "വ", "Used in わ (wa) and particle を (written wo, pronounced o). Also in Katakana ウィ/ウェ/ウォ.", "'വ' ശബ്ദം; പാർട്ടിക്കിൾ を 'ഒ' എന്നാണ് ഉച്ചരിക്കുന്നത്.", "わたし (私)", "watashi", "I / Me", "ഞാൻ"),
        RomajiLetter("X", false, "クス / IME small-kana prefix", "ക്സ്", "Not a Japanese sound. On Japanese keyboards, typing 'x' before a vowel/tsu makes it small (xa→ぁ, xtu→っ).", "ജാപ്പനീസ് ശബ്ദമല്ല; കീബോർഡിൽ ചെറിയ കാന ടൈപ്പ് ചെയ്യാൻ (xtu→っ) ഉപയോഗിക്കുന്നു.", "タクシー", "takushii", "Taxi", "ടാക്സി"),
        RomajiLetter("Y", true, "や・ゆ・よ", "യ", "Glide 'y' as in 'yes'. Also forms yōon combinations (kya, sha, cha).", "'യ' ശബ്ദം (や・ゆ・よ, きゃ).", "やま (山)", "yama", "Mountain", "മല"),
        RomajiLetter("Z", true, "ざ・ず・ぜ・ぞ", "സ (voiced)", "Voiced 'z' as in 'zoo'. Before 'i', Hepburn uses 'ji' (じ).", "'സ' യുടെ ഘോഷരൂപം (z).", "ぜんぶ (全部)", "zenbu", "All / Everything", "എല്ലാം")
    )

    val hepburnRules: List<Pair<String, String>> = listOf(
        "Long Vowels (長音)" to "Double vowels double duration: おばさん (obasan = aunt) vs おばあさん (obaasan = grandmother).",
        "Double Consonants (促音 っ/ッ)" to "Add a crisp 1-beat pause: きって (kitte = stamp) vs きて (kite = come).",
        "Hepburn vs Kunrei-shiki" to "Hepburn matches English sound (shi, chi, tsu, fu, ji), while Kunrei uses systematic table spelling (si, ti, tu, hu, zi).",
        "Malayalam Learner Tip" to "Japanese vowels (あいうえお = അ ഇ ഉ എ ഒ) match Malayalam pure short vowels closely—never turn them into English diphthongs!"
    )
}
