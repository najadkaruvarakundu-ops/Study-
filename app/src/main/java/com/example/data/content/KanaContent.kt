package com.example.data.content

enum class KanaScript { HIRAGANA, KATAKANA }
enum class KanaGroup { BASIC, DAKUTEN, COMBINATION, SPECIAL }

data class KanaChar(
    val symbol: String,
    val romaji: String,
    val malayalamSound: String,
    val pronunciationTip: String,
    val script: KanaScript,
    val group: KanaGroup,
    val rowLabel: String
)

object KanaContent {
    val hiraganaBasic: List<KanaChar> = listOf(
        // A-row
        KanaChar("あ", "a", "അ", "Short 'a' as in 'father'", KanaScript.HIRAGANA, KanaGroup.BASIC, "A"),
        KanaChar("い", "i", "ഇ", "Short 'ee' as in 'see'", KanaScript.HIRAGANA, KanaGroup.BASIC, "A"),
        KanaChar("う", "u", "ഉ", "Soft unrounded 'u'", KanaScript.HIRAGANA, KanaGroup.BASIC, "A"),
        KanaChar("え", "e", "എ", "Short 'e' as in 'met'", KanaScript.HIRAGANA, KanaGroup.BASIC, "A"),
        KanaChar("お", "o", "ഒ", "Short 'o' as in 'more'", KanaScript.HIRAGANA, KanaGroup.BASIC, "A"),
        // K-row
        KanaChar("か", "ka", "ക", "'k' + 'a'", KanaScript.HIRAGANA, KanaGroup.BASIC, "K"),
        KanaChar("き", "ki", "കി", "'k' + 'i'", KanaScript.HIRAGANA, KanaGroup.BASIC, "K"),
        KanaChar("く", "ku", "കു", "'k' + 'u'", KanaScript.HIRAGANA, KanaGroup.BASIC, "K"),
        KanaChar("け", "ke", "കെ", "'k' + 'e'", KanaScript.HIRAGANA, KanaGroup.BASIC, "K"),
        KanaChar("こ", "ko", "കൊ", "'k' + 'o'", KanaScript.HIRAGANA, KanaGroup.BASIC, "K"),
        // S-row
        KanaChar("さ", "sa", "സ", "'s' + 'a'", KanaScript.HIRAGANA, KanaGroup.BASIC, "S"),
        KanaChar("し", "shi", "ഷി", "Soft 'shi' as in 'she'", KanaScript.HIRAGANA, KanaGroup.BASIC, "S"),
        KanaChar("す", "su", "സു", "'s' + 'u'", KanaScript.HIRAGANA, KanaGroup.BASIC, "S"),
        KanaChar("せ", "se", "സെ", "'s' + 'e'", KanaScript.HIRAGANA, KanaGroup.BASIC, "S"),
        KanaChar("そ", "so", "സൊ", "'s' + 'o'", KanaScript.HIRAGANA, KanaGroup.BASIC, "S"),
        // T-row
        KanaChar("た", "ta", "ത", "'t' + 'a'", KanaScript.HIRAGANA, KanaGroup.BASIC, "T"),
        KanaChar("ち", "chi", "ചി", "'chi' as in 'cheese'", KanaScript.HIRAGANA, KanaGroup.BASIC, "T"),
        KanaChar("つ", "tsu", "ത്സു", "'ts' as in 'cats' + 'u'", KanaScript.HIRAGANA, KanaGroup.BASIC, "T"),
        KanaChar("て", "te", "തെ", "'t' + 'e'", KanaScript.HIRAGANA, KanaGroup.BASIC, "T"),
        KanaChar("と", "to", "തൊ", "'t' + 'o'", KanaScript.HIRAGANA, KanaGroup.BASIC, "T"),
        // N-row
        KanaChar("な", "na", "ന", "'n' + 'a'", KanaScript.HIRAGANA, KanaGroup.BASIC, "N"),
        KanaChar("に", "ni", "നി", "'n' + 'i'", KanaScript.HIRAGANA, KanaGroup.BASIC, "N"),
        KanaChar("ぬ", "nu", "നു", "'n' + 'u'", KanaScript.HIRAGANA, KanaGroup.BASIC, "N"),
        KanaChar("ね", "ne", "നെ", "'n' + 'e'", KanaScript.HIRAGANA, KanaGroup.BASIC, "N"),
        KanaChar("の", "no", "നൊ", "'n' + 'o'", KanaScript.HIRAGANA, KanaGroup.BASIC, "N"),
        // H-row
        KanaChar("は", "ha", "ഹ", "'h' + 'a' (pronounced 'wa' as topic particle)", KanaScript.HIRAGANA, KanaGroup.BASIC, "H"),
        KanaChar("ひ", "hi", "ഹി", "'h' + 'i'", KanaScript.HIRAGANA, KanaGroup.BASIC, "H"),
        KanaChar("ふ", "fu", "ഫു", "Soft bilabial 'fu' blown between lips", KanaScript.HIRAGANA, KanaGroup.BASIC, "H"),
        KanaChar("へ", "he", "ഹെ", "'h' + 'e' (pronounced 'e' as direction particle)", KanaScript.HIRAGANA, KanaGroup.BASIC, "H"),
        KanaChar("ほ", "ho", "ഹൊ", "'h' + 'o'", KanaScript.HIRAGANA, KanaGroup.BASIC, "H"),
        // M-row
        KanaChar("ま", "ma", "മ", "'m' + 'a'", KanaScript.HIRAGANA, KanaGroup.BASIC, "M"),
        KanaChar("み", "mi", "മി", "'m' + 'i'", KanaScript.HIRAGANA, KanaGroup.BASIC, "M"),
        KanaChar("む", "mu", "മു", "'m' + 'u'", KanaScript.HIRAGANA, KanaGroup.BASIC, "M"),
        KanaChar("め", "me", "മെ", "'m' + 'e'", KanaScript.HIRAGANA, KanaGroup.BASIC, "M"),
        KanaChar("も", "mo", "മൊ", "'m' + 'o'", KanaScript.HIRAGANA, KanaGroup.BASIC, "M"),
        // Y-row
        KanaChar("や", "ya", "യ", "'y' + 'a'", KanaScript.HIRAGANA, KanaGroup.BASIC, "Y"),
        KanaChar("ゆ", "yu", "യു", "'y' + 'u'", KanaScript.HIRAGANA, KanaGroup.BASIC, "Y"),
        KanaChar("よ", "yo", "യൊ", "'y' + 'o'", KanaScript.HIRAGANA, KanaGroup.BASIC, "Y"),
        // R-row
        KanaChar("ら", "ra", "ര", "Light tapped 'r/l' + 'a'", KanaScript.HIRAGANA, KanaGroup.BASIC, "R"),
        KanaChar("り", "ri", "രി", "Light tapped 'r/l' + 'i'", KanaScript.HIRAGANA, KanaGroup.BASIC, "R"),
        KanaChar("る", "ru", "രു", "Light tapped 'r/l' + 'u'", KanaScript.HIRAGANA, KanaGroup.BASIC, "R"),
        KanaChar("れ", "re", "രെ", "Light tapped 'r/l' + 'e'", KanaScript.HIRAGANA, KanaGroup.BASIC, "R"),
        KanaChar("ろ", "ro", "രൊ", "Light tapped 'r/l' + 'o'", KanaScript.HIRAGANA, KanaGroup.BASIC, "R"),
        // W-row & N
        KanaChar("わ", "wa", "വ", "'w' + 'a'", KanaScript.HIRAGANA, KanaGroup.BASIC, "W"),
        KanaChar("を", "wo", "ഒ", "Object particle pronounced 'o'", KanaScript.HIRAGANA, KanaGroup.BASIC, "W"),
        KanaChar("ん", "n", "ൻ", "Syllabic nasal 'n'", KanaScript.HIRAGANA, KanaGroup.BASIC, "N")
    )

    val hiraganaDakuten: List<KanaChar> = listOf(
        KanaChar("が", "ga", "ഗ", "Voiced 'k' -> 'ga'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("ぎ", "gi", "ഗി", "'g' + 'i'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("ぐ", "gu", "ഗു", "'g' + 'u'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("げ", "ge", "ഗെ", "'g' + 'e'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("ご", "go", "ഗൊ", "'g' + 'o'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("ざ", "za", "സ/സാ", "'z' + 'a'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("じ", "ji", "ജി", "'ji' as in 'jeans'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("ず", "zu", "സു", "'z' + 'u'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("ぜ", "ze", "സെ", "'z' + 'e'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("ぞ", "zo", "സൊ", "'z' + 'o'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("だ", "da", "ദ", "'d' + 'a'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("ぢ", "ji (di)", "ജി", "Same sound as 'ji' in modern Japanese", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("づ", "zu (du)", "സു", "Same sound as 'zu' in modern Japanese", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("で", "de", "ദെ", "'d' + 'e'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("ど", "do", "ദൊ", "'d' + 'o'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("ば", "ba", "ബ", "'b' + 'a'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("び", "bi", "ബി", "'b' + 'i'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("ぶ", "bu", "ബു", "'b' + 'u'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("べ", "be", "ബെ", "'b' + 'e'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("ぼ", "bo", "ബൊ", "'b' + 'o'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("ぱ", "pa", "പ", "Handakuten 'p' + 'a'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "P"),
        KanaChar("ぴ", "pi", "പി", "Handakuten 'p' + 'i'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "P"),
        KanaChar("ぷ", "pu", "പു", "Handakuten 'p' + 'u'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "P"),
        KanaChar("ぺ", "pe", "പെ", "Handakuten 'p' + 'e'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "P"),
        KanaChar("ぽ", "po", "പൊ", "Handakuten 'p' + 'o'", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "P")
    )

    val hiraganaCombinations: List<KanaChar> = listOf(
        KanaChar("きゃ", "kya", "ക്യ", "ki + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "KY"),
        KanaChar("きゅ", "kyu", "ക്യു", "ki + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "KY"),
        KanaChar("きょ", "kyo", "ക്യൊ", "ki + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "KY"),
        KanaChar("しゃ", "sha", "ഷ", "shi + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "SH"),
        KanaChar("しゅ", "shu", "ഷു", "shi + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "SH"),
        KanaChar("しょ", "sho", "ഷൊ", "shi + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "SH"),
        KanaChar("ちゃ", "cha", "ച", "chi + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "CH"),
        KanaChar("ちゅ", "chu", "ചു", "chi + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "CH"),
        KanaChar("ちょ", "cho", "ചൊ", "chi + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "CH"),
        KanaChar("にゃ", "nya", "ന്യ", "ni + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "NY"),
        KanaChar("にゅ", "nyu", "ന്യു", "ni + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "NY"),
        KanaChar("にょ", "nyo", "ന്യൊ", "ni + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "NY"),
        KanaChar("ひゃ", "hya", "ഹ്യ", "hi + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "HY"),
        KanaChar("ひゅ", "hyu", "ഹ്യു", "hi + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "HY"),
        KanaChar("ひょ", "hyo", "ഹ്യൊ", "hi + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "HY"),
        KanaChar("みゃ", "mya", "മ്യ", "mi + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "MY"),
        KanaChar("みゅ", "myu", "മ്യു", "mi + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "MY"),
        KanaChar("みょ", "myo", "മ്യൊ", "mi + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "MY"),
        KanaChar("りゃ", "rya", "ര്യ", "ri + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "RY"),
        KanaChar("りゅ", "ryu", "ര്യു", "ri + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "RY"),
        KanaChar("りょ", "ryo", "ര്യൊ", "ri + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "RY"),
        KanaChar("ぎゃ", "gya", "ഗ്യ", "gi + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "GY"),
        KanaChar("ぎゅ", "gyu", "ഗ്യു", "gi + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "GY"),
        KanaChar("ぎょ", "gyo", "ഗ്യൊ", "gi + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "GY"),
        KanaChar("じゃ", "ja", "ജ", "ji + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "J"),
        KanaChar("じゅ", "ju", "ജു", "ji + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "J"),
        KanaChar("じょ", "jo", "ജൊ", "ji + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "J"),
        KanaChar("びゃ", "bya", "ബ്യ", "bi + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "BY"),
        KanaChar("びゅ", "byu", "ബ്യു", "bi + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "BY"),
        KanaChar("びょ", "byo", "ബ്യൊ", "bi + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "BY"),
        KanaChar("ぴゃ", "pya", "പ്യ", "pi + small ya", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "PY"),
        KanaChar("ぴゅ", "pyu", "പ്യു", "pi + small yu", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "PY"),
        KanaChar("ぴょ", "pyo", "പ്യൊ", "pi + small yo", KanaScript.HIRAGANA, KanaGroup.COMBINATION, "PY")
    )

    val katakanaBasic: List<KanaChar> = listOf(
        KanaChar("ア", "a", "അ", "Katakana 'a'", KanaScript.KATAKANA, KanaGroup.BASIC, "A"),
        KanaChar("イ", "i", "ഇ", "Katakana 'i'", KanaScript.KATAKANA, KanaGroup.BASIC, "A"),
        KanaChar("ウ", "u", "ഉ", "Katakana 'u'", KanaScript.KATAKANA, KanaGroup.BASIC, "A"),
        KanaChar("エ", "e", "എ", "Katakana 'e'", KanaScript.KATAKANA, KanaGroup.BASIC, "A"),
        KanaChar("オ", "o", "ഒ", "Katakana 'o'", KanaScript.KATAKANA, KanaGroup.BASIC, "A"),
        KanaChar("カ", "ka", "ക", "Katakana 'ka'", KanaScript.KATAKANA, KanaGroup.BASIC, "K"),
        KanaChar("キ", "ki", "കി", "Katakana 'ki'", KanaScript.KATAKANA, KanaGroup.BASIC, "K"),
        KanaChar("ク", "ku", "കു", "Katakana 'ku'", KanaScript.KATAKANA, KanaGroup.BASIC, "K"),
        KanaChar("ケ", "ke", "കെ", "Katakana 'ke'", KanaScript.KATAKANA, KanaGroup.BASIC, "K"),
        KanaChar("コ", "ko", "കൊ", "Katakana 'ko'", KanaScript.KATAKANA, KanaGroup.BASIC, "K"),
        KanaChar("サ", "sa", "സ", "Katakana 'sa'", KanaScript.KATAKANA, KanaGroup.BASIC, "S"),
        KanaChar("シ", "shi", "ഷി", "Katakana 'shi' (upward stroke)", KanaScript.KATAKANA, KanaGroup.BASIC, "S"),
        KanaChar("ス", "su", "സു", "Katakana 'su'", KanaScript.KATAKANA, KanaGroup.BASIC, "S"),
        KanaChar("セ", "se", "സെ", "Katakana 'se'", KanaScript.KATAKANA, KanaGroup.BASIC, "S"),
        KanaChar("ソ", "so", "സൊ", "Katakana 'so' (downward stroke)", KanaScript.KATAKANA, KanaGroup.BASIC, "S"),
        KanaChar("タ", "ta", "ത", "Katakana 'ta'", KanaScript.KATAKANA, KanaGroup.BASIC, "T"),
        KanaChar("チ", "chi", "ചി", "Katakana 'chi'", KanaScript.KATAKANA, KanaGroup.BASIC, "T"),
        KanaChar("ツ", "tsu", "ത്സു", "Katakana 'tsu' (downward stroke)", KanaScript.KATAKANA, KanaGroup.BASIC, "T"),
        KanaChar("テ", "te", "തെ", "Katakana 'te'", KanaScript.KATAKANA, KanaGroup.BASIC, "T"),
        KanaChar("ト", "to", "തൊ", "Katakana 'to'", KanaScript.KATAKANA, KanaGroup.BASIC, "T"),
        KanaChar("ナ", "na", "ന", "Katakana 'na'", KanaScript.KATAKANA, KanaGroup.BASIC, "N"),
        KanaChar("ニ", "ni", "നി", "Katakana 'ni'", KanaScript.KATAKANA, KanaGroup.BASIC, "N"),
        KanaChar("ヌ", "nu", "നു", "Katakana 'nu'", KanaScript.KATAKANA, KanaGroup.BASIC, "N"),
        KanaChar("ネ", "ne", "നെ", "Katakana 'ne'", KanaScript.KATAKANA, KanaGroup.BASIC, "N"),
        KanaChar("ノ", "no", "നൊ", "Katakana 'no'", KanaScript.KATAKANA, KanaGroup.BASIC, "N"),
        KanaChar("ハ", "ha", "ഹ", "Katakana 'ha'", KanaScript.KATAKANA, KanaGroup.BASIC, "H"),
        KanaChar("ヒ", "hi", "ഹി", "Katakana 'hi'", KanaScript.KATAKANA, KanaGroup.BASIC, "H"),
        KanaChar("フ", "fu", "ഫു", "Katakana 'fu'", KanaScript.KATAKANA, KanaGroup.BASIC, "H"),
        KanaChar("ヘ", "he", "ഹെ", "Katakana 'he'", KanaScript.KATAKANA, KanaGroup.BASIC, "H"),
        KanaChar("ホ", "ho", "ഹൊ", "Katakana 'ho'", KanaScript.KATAKANA, KanaGroup.BASIC, "H"),
        KanaChar("マ", "ma", "മ", "Katakana 'ma'", KanaScript.KATAKANA, KanaGroup.BASIC, "M"),
        KanaChar("ミ", "mi", "മി", "Katakana 'mi'", KanaScript.KATAKANA, KanaGroup.BASIC, "M"),
        KanaChar("ム", "mu", "മു", "Katakana 'mu'", KanaScript.KATAKANA, KanaGroup.BASIC, "M"),
        KanaChar("メ", "me", "മെ", "Katakana 'me'", KanaScript.KATAKANA, KanaGroup.BASIC, "M"),
        KanaChar("モ", "mo", "മൊ", "Katakana 'mo'", KanaScript.KATAKANA, KanaGroup.BASIC, "M"),
        KanaChar("ヤ", "ya", "യ", "Katakana 'ya'", KanaScript.KATAKANA, KanaGroup.BASIC, "Y"),
        KanaChar("ユ", "yu", "യു", "Katakana 'yu'", KanaScript.KATAKANA, KanaGroup.BASIC, "Y"),
        KanaChar("ヨ", "yo", "യൊ", "Katakana 'yo'", KanaScript.KATAKANA, KanaGroup.BASIC, "Y"),
        KanaChar("ラ", "ra", "ര", "Katakana 'ra'", KanaScript.KATAKANA, KanaGroup.BASIC, "R"),
        KanaChar("リ", "ri", "രി", "Katakana 'ri'", KanaScript.KATAKANA, KanaGroup.BASIC, "R"),
        KanaChar("ル", "ru", "രു", "Katakana 'ru'", KanaScript.KATAKANA, KanaGroup.BASIC, "R"),
        KanaChar("レ", "re", "രെ", "Katakana 're'", KanaScript.KATAKANA, KanaGroup.BASIC, "R"),
        KanaChar("ロ", "ro", "രൊ", "Katakana 'ro'", KanaScript.KATAKANA, KanaGroup.BASIC, "R"),
        KanaChar("ワ", "wa", "വ", "Katakana 'wa'", KanaScript.KATAKANA, KanaGroup.BASIC, "W"),
        KanaChar("ヲ", "wo", "ഒ", "Katakana 'wo'", KanaScript.KATAKANA, KanaGroup.BASIC, "W"),
        KanaChar("ン", "n", "ൻ", "Katakana 'n' (upward stroke)", KanaScript.KATAKANA, KanaGroup.BASIC, "N")
    )

    val katakanaDakuten: List<KanaChar> = listOf(
        KanaChar("ガ", "ga", "ഗ", "Katakana 'ga'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("ギ", "gi", "ഗി", "Katakana 'gi'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("グ", "gu", "ഗു", "Katakana 'gu'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("ゲ", "ge", "ഗെ", "Katakana 'ge'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("ゴ", "go", "ഗൊ", "Katakana 'go'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "G"),
        KanaChar("ザ", "za", "സ/സാ", "Katakana 'za'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("ジ", "ji", "ജി", "Katakana 'ji'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("ズ", "zu", "സു", "Katakana 'zu'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("ゼ", "ze", "സെ", "Katakana 'ze'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("ゾ", "zo", "സൊ", "Katakana 'zo'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "Z"),
        KanaChar("ダ", "da", "ദ", "Katakana 'da'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("ヂ", "ji (di)", "ജി", "Katakana 'ji (di)'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("ヅ", "zu (du)", "സു", "Katakana 'zu (du)'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("デ", "de", "ദെ", "Katakana 'de'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("ド", "do", "ദൊ", "Katakana 'do'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "D"),
        KanaChar("バ", "ba", "ബ", "Katakana 'ba'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("ビ", "bi", "ബി", "Katakana 'bi'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("ブ", "bu", "ബു", "Katakana 'bu'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("ベ", "be", "ബെ", "Katakana 'be'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("ボ", "bo", "ബൊ", "Katakana 'bo'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "B"),
        KanaChar("パ", "pa", "പ", "Katakana 'pa'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "P"),
        KanaChar("ピ", "pi", "പി", "Katakana 'pi'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "P"),
        KanaChar("プ", "pu", "പു", "Katakana 'pu'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "P"),
        KanaChar("ペ", "pe", "പെ", "Katakana 'pe'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "P"),
        KanaChar("ポ", "po", "പൊ", "Katakana 'po'", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "P")
    )

    val katakanaCombinations: List<KanaChar> = listOf(
        KanaChar("キャ", "kya", "ക്യ", "ki + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "KY"),
        KanaChar("キュ", "kyu", "ക്യു", "ki + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "KY"),
        KanaChar("キョ", "kyo", "ക്യൊ", "ki + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "KY"),
        KanaChar("シャ", "sha", "ഷ", "shi + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "SH"),
        KanaChar("シュ", "shu", "ഷു", "shi + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "SH"),
        KanaChar("ショ", "sho", "ഷൊ", "shi + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "SH"),
        KanaChar("チャ", "cha", "ച", "chi + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "CH"),
        KanaChar("チュ", "chu", "ചു", "chi + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "CH"),
        KanaChar("チョ", "cho", "ചൊ", "chi + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "CH"),
        KanaChar("ニャ", "nya", "ന്യ", "ni + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "NY"),
        KanaChar("ニュ", "nyu", "ന്യു", "ni + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "NY"),
        KanaChar("ニョ", "nyo", "ന്യൊ", "ni + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "NY"),
        KanaChar("ヒャ", "hya", "ഹ്യ", "hi + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "HY"),
        KanaChar("ヒュ", "hyu", "ഹ്യു", "hi + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "HY"),
        KanaChar("ヒョ", "hyo", "ഹ്യൊ", "hi + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "HY"),
        KanaChar("ミャ", "mya", "മ്യ", "mi + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "MY"),
        KanaChar("ミュ", "myu", "മ്യു", "mi + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "MY"),
        KanaChar("ミョ", "myo", "മ്യൊ", "mi + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "MY"),
        KanaChar("リャ", "rya", "ര്യ", "ri + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "RY"),
        KanaChar("リュ", "ryu", "ര്യു", "ri + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "RY"),
        KanaChar("リョ", "ryo", "ര്യൊ", "ri + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "RY"),
        KanaChar("ギャ", "gya", "ഗ്യ", "gi + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "GY"),
        KanaChar("ギュ", "gyu", "ഗ്യു", "gi + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "GY"),
        KanaChar("ギョ", "gyo", "ഗ്യൊ", "gi + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "GY"),
        KanaChar("ジャ", "ja", "ജ", "ji + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "J"),
        KanaChar("ジュ", "ju", "ജു", "ji + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "J"),
        KanaChar("ジョ", "jo", "ജൊ", "ji + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "J"),
        KanaChar("ビャ", "bya", "ബ്യ", "bi + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "BY"),
        KanaChar("ビュ", "byu", "ബ്യു", "bi + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "BY"),
        KanaChar("ビョ", "byo", "ബ്യൊ", "bi + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "BY"),
        KanaChar("ピャ", "pya", "പ്യ", "pi + small ya", KanaScript.KATAKANA, KanaGroup.COMBINATION, "PY"),
        KanaChar("ピュ", "pyu", "പ്യു", "pi + small yu", KanaScript.KATAKANA, KanaGroup.COMBINATION, "PY"),
        KanaChar("ピョ", "pyo", "പ്യൊ", "pi + small yo", KanaScript.KATAKANA, KanaGroup.COMBINATION, "PY")
    )

    val hiraganaSpecial: List<KanaChar> = listOf(
        KanaChar("っ", "sokuon (double consonant)", "ഇരട്ടിപ്പ്", "Small tsu: doubles the following consonant (e.g., きって kitte)", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SOKUON"),
        KanaChar("ぁ", "small a", "ചെറിയ അ", "Small vowel 'a' used in dialect/exclamations", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ぃ", "small i", "ചെറിയ ഇ", "Small vowel 'i'", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ぅ", "small u", "ചെറിയ ഉ", "Small vowel 'u'", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ぇ", "small e", "ചെറിയ എ", "Small vowel 'e'", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ぉ", "small o", "ചെറിയ ഒ", "Small vowel 'o'", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ゃ", "small ya", "ചെറിയ യ", "Combines with i-row kana to form yōon (きゃ kya)", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ゅ", "small yu", "ചെറിയ യു", "Combines with i-row kana to form yōon (きゅ kyu)", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ょ", "small yo", "ചെറിയ യൊ", "Combines with i-row kana to form yōon (きょ kyo)", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ゎ", "small wa", "ചെറിയ വ", "Small 'wa' used in classical/regional readings", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ああ", "ā (long a)", "ആ", "Long 'a' vowel (e.g., おかあさん okaasan)", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "LONG"),
        KanaChar("いい", "ī (long i)", "ഈ", "Long 'i' vowel (e.g., おにいさん oniisan)", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "LONG"),
        KanaChar("うう", "ū (long u)", "ഊ", "Long 'u' vowel (e.g., くうき kuuki)", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "LONG"),
        KanaChar("えい", "ē (long e)", "ഏ", "Long 'e' usually spelled えい (e.g., せんせい sensei)", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "LONG"),
        KanaChar("おう", "ō (long o)", "ഓ", "Long 'o' usually spelled おう (e.g., とうきょう Toukyou)", KanaScript.HIRAGANA, KanaGroup.SPECIAL, "LONG")
    )

    val katakanaSpecial: List<KanaChar> = listOf(
        KanaChar("ッ", "sokuon (double consonant)", "ഇരട്ടിപ്പ്", "Small katakana tsu: doubles next consonant (カップ kappu)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "SOKUON"),
        KanaChar("ー", "chōonpu (long vowel)", "ദീർഘം", "Extends the preceding Katakana vowel (コーヒー kōhī)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "LONG"),
        KanaChar("ァ", "small a", "ചെറിയ അ", "Used in foreign combinations like ファ (fa)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ィ", "small i", "ചെറിയ ഇ", "Used in foreign combinations like ティ (ti), フィ (fi)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ゥ", "small u", "ചെറിയ ഉ", "Used in foreign combinations like トゥ (tu)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ェ", "small e", "ചെറിയ എ", "Used in foreign combinations like シェ (she), フェ (fe)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ォ", "small o", "ചെറിയ ഒ", "Used in foreign combinations like フォ (fo), ウォ (wo)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ャ", "small ya", "ചെറിയ യ", "Combines with i-row katakana (キャ kya)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ュ", "small yu", "ചെറിയ യു", "Combines with i-row katakana (キュ kyu)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ョ", "small yo", "ചെറിയ യൊ", "Combines with i-row katakana (キョ kyo)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "SMALL"),
        KanaChar("ファ", "fa", "ഫ", "Foreign 'fa' (ファミリー famirii — family)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("フィ", "fi", "ഫി", "Foreign 'fi' (オフィス ofisu — office)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("フェ", "fe", "ഫെ", "Foreign 'fe' (カフェ kafe — cafe)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("フォ", "fo", "ഫൊ", "Foreign 'fo' (フォーク fōku — fork)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ティ", "ti", "ടി", "Foreign 'ti' (パーティー pātī — party)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ディ", "di", "ഡി", "Foreign 'di' (ディナー dinā — dinner)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("トゥ", "tu", "ടു", "Foreign 'tu' (トゥデイ tudei)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ドゥ", "du", "ഡു", "Foreign 'du' (ドゥー dū)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ウィ", "wi", "വി", "Foreign 'wi' (ウィンドウ windō — window)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ウェ", "we", "വെ", "Foreign 'we' (ウェブサイト webusaito — website)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ウォ", "wo", "വൊ", "Foreign 'wo' (ウォーター wōtā — water)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("シェ", "she", "ഷെ", "Foreign 'she' (シェフ shefu — chef)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ジェ", "je", "ജെ", "Foreign 'je' (ジェット jetto — jet)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("チェ", "che", "ചെ", "Foreign 'che' (チェック chekku — check)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ヴァ", "va", "വ/വാ", "Foreign 'va' (ヴァイオリン vaiorin — violin)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ヴィ", "vi", "വി", "Foreign 'vi' (ヴィザ viza — visa)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ヴ", "vu", "വു", "Foreign 'v' sound (ヴ)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ヴェ", "ve", "വെ", "Foreign 've' (ヴェール vēru — veil)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ヴォ", "vo", "വൊ", "Foreign 'vo' (ヴォーカル vōkaru — vocal)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ツァ", "tsa", "ത്സ", "Foreign 'tsa' (モーツァルト Mozart)", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ツィ", "tsi", "ത്സി", "Foreign 'tsi'", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ツェ", "tse", "ത്സെ", "Foreign 'tse'", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT"),
        KanaChar("ツォ", "tso", "ത്സൊ", "Foreign 'tso'", KanaScript.KATAKANA, KanaGroup.SPECIAL, "EXT")
    )

    val allHiragana: List<KanaChar> = hiraganaBasic + hiraganaDakuten + hiraganaCombinations
    val allKatakana: List<KanaChar> = katakanaBasic + katakanaDakuten + katakanaCombinations
    val allHiraganaWithSpecial: List<KanaChar> = allHiragana + hiraganaSpecial
    val allKatakanaWithSpecial: List<KanaChar> = allKatakana + katakanaSpecial
    val totalKanaCount: Int = allHiraganaWithSpecial.size + allKatakanaWithSpecial.size

    fun getChars(script: KanaScript, group: KanaGroup): List<KanaChar> = when (script) {
        KanaScript.HIRAGANA -> when (group) {
            KanaGroup.BASIC -> hiraganaBasic
            KanaGroup.DAKUTEN -> hiraganaDakuten
            KanaGroup.COMBINATION -> hiraganaCombinations
            KanaGroup.SPECIAL -> hiraganaSpecial
        }
        KanaScript.KATAKANA -> when (group) {
            KanaGroup.BASIC -> katakanaBasic
            KanaGroup.DAKUTEN -> katakanaDakuten
            KanaGroup.COMBINATION -> katakanaCombinations
            KanaGroup.SPECIAL -> katakanaSpecial
        }
    }
}
