package com.example.data.importer

import com.example.data.local.GrammarEntity
import com.example.data.local.KanjiEntity
import com.example.data.local.LessonEntity
import com.example.data.local.QuestionEntity
import com.example.data.local.VocabularyEntity

object ContentValidators {
    private val validJlptLevels = setOf("N5", "N4", "N3", "N2", "N1", "NAME")
    private val validKanjiCollections = setOf("JOYO", "JINMEIYO")

    fun isCjkIdeograph(ch: Char): Boolean {
        val code = ch.code
        return (code in 0x4E00..0x9FFF) || (code in 0x3400..0x4DBF) || (code in 0xF900..0xFAFF)
    }

    fun containsJapaneseScript(text: String): Boolean = text.any { ch ->
        val c = ch.code
        (c in 0x3040..0x309F) || // Hiragana
            (c in 0x30A0..0x30FF) || // Katakana
            isCjkIdeograph(ch)
    }

    fun containsMalayalamScript(text: String): Boolean = text.any { ch ->
        ch.code in 0x0D00..0x0D7F
    }

    fun hasValidReading(onyomi: String, kunyomi: String): Boolean {
        val hasOn = onyomi.isNotBlank() && onyomi != "—" && containsJapaneseScript(onyomi)
        val hasKun = kunyomi.isNotBlank() && kunyomi != "—" && containsJapaneseScript(kunyomi)
        return hasOn || hasKun
    }

    fun validateKanji(item: KanjiEntity): String? {
        if (item.id.isBlank()) return "Empty kanji id"
        if (item.character.length != 1 || !isCjkIdeograph(item.character[0])) {
            return "Invalid Kanji character: '${item.character}'"
        }
        if (item.strokeCount !in 1..35) return "Invalid stroke count ${item.strokeCount} for ${item.character}"
        if (!hasValidReading(item.onyomi, item.kunyomi)) return "Missing valid reading for ${item.character}"
        if (item.meaningEn.isBlank()) return "Missing English meaning for ${item.character}"
        if (item.meaningMl.isBlank() || !containsMalayalamScript(item.meaningMl)) {
            return "Missing Malayalam meaning for ${item.character}"
        }
        if (item.jlptLevel !in validJlptLevels) return "Invalid JLPT level '${item.jlptLevel}' for ${item.character}"
        if (item.kanjiCollection !in validKanjiCollections) {
            return "Invalid collection '${item.kanjiCollection}' for ${item.character}"
        }
        return null
    }

    fun validateVocabulary(item: VocabularyEntity): String? {
        if (item.id.isBlank()) return "Empty vocabulary id"
        if (item.wordJa.isBlank() || !containsJapaneseScript(item.wordJa)) return "Invalid Japanese word: ${item.id}"
        if (item.readingHira.isBlank() || !containsJapaneseScript(item.readingHira)) return "Invalid reading: ${item.id}"
        if (item.romaji.isBlank()) return "Missing romaji: ${item.id}"
        if (item.meaningEn.isBlank()) return "Missing English meaning: ${item.id}"
        if (item.meaningMl.isBlank() || !containsMalayalamScript(item.meaningMl)) return "Missing Malayalam meaning: ${item.id}"
        if (item.category.isBlank()) return "Missing category: ${item.id}"
        return null
    }

    fun validateGrammar(item: GrammarEntity): String? {
        if (item.id.isBlank()) return "Empty grammar id"
        if (item.structure.isBlank() || !containsJapaneseScript(item.structure)) return "Invalid grammar structure: ${item.id}"
        if (item.meaningEn.isBlank()) return "Missing English meaning: ${item.id}"
        if (item.meaningMl.isBlank() || !containsMalayalamScript(item.meaningMl)) return "Missing Malayalam meaning: ${item.id}"
        if (item.jlptLevel !in setOf("N5", "N4", "N3", "N2", "N1")) return "Invalid JLPT level: ${item.jlptLevel}"
        if (item.example1Ja.isBlank() || item.example1En.isBlank() || !containsMalayalamScript(item.example1Ml)) {
            return "Incomplete example1 for grammar ${item.id}"
        }
        return null
    }

    fun validateLesson(item: LessonEntity): String? {
        if (item.id.isBlank()) return "Empty lesson id"
        if (item.titleJa.isBlank() || item.titleEn.isBlank() || !containsMalayalamScript(item.titleMl)) {
            return "Incomplete trilingual lesson title: ${item.id}"
        }
        if (item.estimatedMinutes <= 0) return "Invalid lesson duration: ${item.id}"
        return null
    }

    fun validateQuestion(item: QuestionEntity): String? {
        if (item.id.isBlank()) return "Empty question id"
        if (item.examTrack.isBlank() || item.section.isBlank()) return "Missing track/section: ${item.id}"
        if (item.promptJa.isBlank() || item.promptEn.isBlank() || !containsMalayalamScript(item.promptMl)) {
            return "Incomplete trilingual prompt: ${item.id}"
        }
        if (item.optionA.isBlank() || item.optionB.isBlank() || item.optionC.isBlank() || item.optionD.isBlank()) {
            return "Incomplete options: ${item.id}"
        }
        if (item.correctIndex !in 0..3) return "Invalid correctIndex: ${item.id}"
        return null
    }
}
