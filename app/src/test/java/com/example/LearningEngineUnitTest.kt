package com.example

import com.example.core.i18n.AppLanguage
import com.example.core.i18n.LocalizedStrings
import com.example.data.content.GrammarContent
import com.example.data.content.KanaContent
import com.example.data.content.KanjiContent
import com.example.data.content.ReadingListeningWorkplaceContent
import com.example.data.content.VocabularyContent
import com.example.data.local.FlashcardEntity
import com.example.data.local.UserProfileEntity
import com.example.domain.GamificationEngine
import com.example.domain.ReviewQuality
import com.example.domain.SpacedRepetitionEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LearningEngineUnitTest {

    @Test
    fun spacedRepetition_prioritizesDifficultAndSpacesMasteredCards() {
        val now = 1_700_000_000_000L
        val freshCard = FlashcardEntity(vocabId = "v01")

        // Failing a card resets repetitions and marks it difficult
        val failed = SpacedRepetitionEngine.calculateNextReview(freshCard, ReviewQuality.AGAIN, now)
        assertTrue(failed.isDifficult)
        assertEquals(0, failed.repetitions)
        assertEquals(0, failed.intervalDays)
        assertEquals(1, failed.incorrectCount)

        // Two good reviews should space card into the future and mark mastered
        val firstGood = SpacedRepetitionEngine.calculateNextReview(freshCard, ReviewQuality.GOOD, now)
        assertEquals(1, firstGood.intervalDays)
        assertFalse(firstGood.isDifficult)

        val secondGood = SpacedRepetitionEngine.calculateNextReview(firstGood, ReviewQuality.GOOD, now + 86_400_000L)
        assertEquals(6, secondGood.intervalDays)
        assertTrue(SpacedRepetitionEngine.isMastered(secondGood))

        // Mastered card due 6 days in future should not appear in current revision queue
        val queue = SpacedRepetitionEngine.prioritizeRevisionQueue(
            cards = listOf(secondGood.copy(vocabId = "v02"), failed),
            nowMillis = now + 86_400_000L
        )
        assertEquals(1, queue.size)
        assertEquals("v01", queue.first().vocabId)
    }

    @Test
    fun gamification_rewardsRealLearningOnlyAndAdvancesStreak() {
        val base = UserProfileEntity(totalXp = 0, currentStreak = 0, lastStudyDateEpochDay = 0L)

        // Zero XP does not change streak or level
        val untouched = GamificationEngine.applyLearningActivity(base, xpEarned = 0, todayEpochDay = 20_000L)
        assertEquals(0, untouched.currentStreak)
        assertEquals(0, untouched.totalXp)

        // Day 1 real study
        val day1 = GamificationEngine.applyLearningActivity(base, xpEarned = 50, todayEpochDay = 20_000L)
        assertEquals(1, day1.currentStreak)
        assertEquals(50, day1.totalXp)

        // Day 2 consecutive study increments streak and advances level past 100 XP
        val day2 = GamificationEngine.applyLearningActivity(day1, xpEarned = 60, todayEpochDay = 20_001L)
        assertEquals(2, day2.currentStreak)
        assertEquals(2, day2.longestStreak)
        assertEquals(110, day2.totalXp)
        assertEquals("N5 Apprentice", day2.currentLevel)
    }

    @Test
    fun speechSimilarity_normalizesJapanesePunctuation() {
        val exact = GamificationEngine.calculateJapaneseSpeechSimilarity("水をください。", "水をください")
        assertEquals(100, exact)

        val partial = GamificationEngine.calculateJapaneseSpeechSimilarity("おはようございます", "おはよう")
        assertTrue(partial in 30..60)
    }

    @Test
    fun verifiedLearningContent_meetsMinimumCurriculumRequirements() {
        assertEquals(104, KanaContent.allHiragana.size)
        assertEquals(104, KanaContent.allKatakana.size)
        assertTrue(VocabularyContent.initialVocabulary.size >= 50)
        assertTrue(GrammarContent.initialGrammar.size >= 10)
        assertTrue(KanjiContent.initialKanji.size >= 20)
        assertTrue(ReadingListeningWorkplaceContent.readingPassages.size >= 5)
        assertTrue(ReadingListeningWorkplaceContent.listeningExercises.size >= 5)
        assertTrue(ReadingListeningWorkplaceContent.conversationScenarios.count { !it.isWorkplace } >= 3)
        assertTrue(ReadingListeningWorkplaceContent.conversationScenarios.count { it.isWorkplace } >= 2)

        // Every vocabulary item must have non-blank Japanese, Hiragana, Romaji, Malayalam, and English
        VocabularyContent.initialVocabulary.forEach { v ->
            assertTrue("Missing Japanese for ${v.id}", v.wordJa.isNotBlank())
            assertTrue("Missing Hiragana for ${v.id}", v.readingHira.isNotBlank())
            assertTrue("Missing Romaji for ${v.id}", v.romaji.isNotBlank())
            assertTrue("Missing Malayalam for ${v.id}", v.meaningMl.isNotBlank())
            assertTrue("Missing English for ${v.id}", v.meaningEn.isNotBlank())
            assertTrue("Missing example for ${v.id}", v.exampleJa.isNotBlank() && v.exampleMl.isNotBlank())
        }

        // All 3 interface languages return distinct localized strings
        val en = LocalizedStrings.forLanguage(AppLanguage.ENGLISH)
        val ml = LocalizedStrings.forLanguage(AppLanguage.MALAYALAM)
        val ja = LocalizedStrings.forLanguage(AppLanguage.JAPANESE)
        assertEquals("Nihongo Academy", en.appTitle)
        assertEquals("നിഹോംഗോ അക്കാദമി", ml.appTitle)
        assertEquals("日本語アカデミー", ja.appTitle)
    }
}
