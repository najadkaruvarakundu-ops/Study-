package com.example

import com.example.data.content.AdvancedCoursesContent
import com.example.data.content.KanaContent
import com.example.data.content.KanaGroup
import com.example.data.content.KanaScript
import com.example.data.content.KanjiContent
import com.example.data.content.RomajiContent
import com.example.data.importer.BatchDescriptor
import com.example.data.importer.ContentBatchImporter
import com.example.data.importer.FileSystemCurriculumAssetSource
import com.example.data.importer.JsonValue
import com.example.data.importer.SimpleJsonParser
import com.example.data.local.NihongoDatabase
import com.example.data.repository.NihongoRepository
import com.example.domain.ReviewQuality
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class CurriculumExpansionTest {

    private fun resolveAssetsDir(): File {
        val candidates = listOf(
            File("src/main/assets"),
            File("app/src/main/assets")
        )
        return candidates.firstOrNull { it.exists() && it.isDirectory }
            ?: error("Could not locate src/main/assets from ${File(".").absolutePath}")
    }

    @Test
    fun expansion_preservesAllV1ContentAndUserProgressAndReachesCompleteCurriculum() = runTest {
        val assetsDir = resolveAssetsDir()
        val dao = NihongoRepositoryUnitTest.InMemoryNihongoDao()

        // 1. Simulate existing v1 installation with active user progress
        val v1Repo = NihongoRepository(dao, batchImporter = null)
        v1Repo.seedDatabaseIfNeeded()

        val v1LessonsCount = dao.countLessons()
        val v1VocabCount = dao.countVocabulary()
        val v1KanjiCount = dao.countKanji()
        val v1GrammarCount = dao.countGrammar()
        val v1QuestionsCount = dao.countQuestions()
        val v1FirstKanjiSnapshot = dao.observeKanji().first().first { it.id == "k01" }

        // User earns XP, completes a lesson, reviews a flashcard, bookmarks a word, takes a quiz
        v1Repo.toggleFavorite("v01", "VOCAB")
        v1Repo.recordFlashcardReview("v01", ReviewQuality.GOOD)
        v1Repo.completeLesson("les_kana_1", "KANA", xpReward = 25)
        val quizXp = v1Repo.recordQuizResult("JFT-Basic Mock", "A2", 6, 8, 180)
        val expectedXpBeforeUpgrade = 8 + 25 + quizXp
        val expectedStreakBeforeUpgrade = dao.getUserProfileOnce()!!.currentStreak

        // 2. Upgrade to v2 with ContentBatchImporter (additive only)
        val importer = ContentBatchImporter(dao, FileSystemCurriculumAssetSource(assetsDir))
        val v2Repo = NihongoRepository(dao, batchImporter = importer)
        v2Repo.seedDatabaseIfNeeded()

        // 3. Verify 100% of v1 backup IDs are preserved & untouched
        val backupJson = SimpleJsonParser.parseObject(File(assetsDir, "backups/curriculum_v1_backup.json").readText())
        val allLessonIds = dao.getAllLessonIds().toSet()
        backupJson.arr("lessonIds").map { (it as JsonValue.Str).value }.forEach { id ->
            assertTrue("Missing v1 lesson $id", allLessonIds.contains(id))
        }

        val allVocabIds = dao.getAllVocabularyIds().toSet()
        backupJson.arr("vocabularyIds").map { (it as JsonValue.Str).value }.forEach { id ->
            assertTrue("Missing v1 vocab $id", allVocabIds.contains(id))
        }

        val allKanjiIds = dao.getAllKanjiIds().toSet()
        backupJson.arr("kanjiIds").map { (it as JsonValue.Str).value }.forEach { id ->
            assertTrue("Missing v1 kanji $id", allKanjiIds.contains(id))
        }
        // Existing Kanji k01 must NOT be overwritten
        assertEquals(v1FirstKanjiSnapshot, dao.observeKanji().first().first { it.id == "k01" })

        val allGrammarIds = dao.getAllGrammarIds().toSet()
        backupJson.arr("grammarIds").map { (it as JsonValue.Str).value }.forEach { id ->
            assertTrue("Missing v1 grammar $id", allGrammarIds.contains(id))
        }

        val allQuestionIds = dao.getAllQuestionIds().toSet()
        backupJson.arr("questionIds").map { (it as JsonValue.Str).value }.forEach { id ->
            assertTrue("Missing v1 question $id", allQuestionIds.contains(id))
        }

        // 4. Verify 100% of existing user progress is preserved untouched
        val profileAfter = dao.getUserProfileOnce()!!
        assertEquals(expectedXpBeforeUpgrade, profileAfter.totalXp)
        assertEquals(expectedStreakBeforeUpgrade, profileAfter.currentStreak)
        assertTrue(dao.isFavorite("v01"))
        assertTrue(dao.getProgressOnce("les_kana_1")?.isCompleted == true)
        assertEquals(1, dao.observeQuizResults().first().size)
        assertEquals(1, dao.getFlashcardOnce("v01")?.correctCount)

        // 5. Verify expanded record counts and zero invalid entries
        val batches = dao.observeImportBatches().first()
        assertTrue("All batches must complete", batches.all { it.status == "COMPLETED" })
        assertEquals("Zero invalid items expected across all batches", 0, batches.sumOf { it.invalidCount })

        val joyoCount = dao.countKanjiByCollection("JOYO")
        val jinmeiyoCount = dao.countKanjiByCollection("JINMEIYO")
        val totalKanji = dao.countKanji()
        val uniqueChars = dao.getAllKanjiCharacters().toSet()
        println("AUDIT_COUNTS => v1Kanji=$v1KanjiCount -> totalKanji=$totalKanji (JOYO=$joyoCount, JINMEIYO=$jinmeiyoCount, uniqueChars=${uniqueChars.size})")
        println("AUDIT_COUNTS => vocab: $v1VocabCount -> ${dao.countVocabulary()}, grammar: $v1GrammarCount -> ${dao.countGrammar()}, lessons: $v1LessonsCount -> ${dao.countLessons()}, questions: $v1QuestionsCount -> ${dao.countQuestions()}")

        assertEquals("No duplicate kanji characters allowed", totalKanji, uniqueChars.size)
        assertEquals("Complete 2,136 official Jōyō Kanji required", 2136, joyoCount)
        assertTrue("Jinmeiyō reference collection should have 200+ kanji", jinmeiyoCount >= 200)
        assertTrue("Vocabulary must expand substantially", dao.countVocabulary() >= v1VocabCount + 55)
        assertTrue("Grammar must cover all JLPT N5–N1", dao.observeGrammar().first().map { it.jlptLevel }.toSet().containsAll(setOf("N5", "N4", "N3", "N2", "N1")))
        assertTrue("Lessons must expand", dao.countLessons() >= v1LessonsCount + 9)
        assertTrue("Questions must expand", dao.countQuestions() >= v1QuestionsCount + 25)

        // 6. Verify idempotent re-run creates ZERO duplicates
        val rerunSummary = importer.importAllPendingBatches()
        assertEquals(0, rerunSummary.batchesProcessed)
        assertEquals(totalKanji, dao.countKanji())

        // 7. Verify failing batch is isolated and does not corrupt prior data
        val failResult = importer.importSingleBatch(
            BatchDescriptor("bad_missing_batch", "KANJI_JOYO", "curriculum/does_not_exist.json", 1)
        )
        assertEquals("FAILED", failResult.status)
        assertEquals(totalKanji, dao.countKanji())
        assertEquals(expectedXpBeforeUpgrade, dao.getUserProfileOnce()!!.totalXp)
    }

    @Test
    fun kanaRomajiAndAdvancedContentAreComplete() {
        assertEquals(46, KanaContent.hiraganaBasic.size)
        assertEquals(46, KanaContent.katakanaBasic.size)
        assertEquals(25, KanaContent.hiraganaDakuten.size)
        assertEquals(25, KanaContent.katakanaDakuten.size)
        assertEquals(33, KanaContent.hiraganaCombinations.size)
        assertEquals(33, KanaContent.katakanaCombinations.size)
        assertTrue(KanaContent.getChars(KanaScript.HIRAGANA, KanaGroup.SPECIAL).size >= 15)
        assertTrue(KanaContent.getChars(KanaScript.KATAKANA, KanaGroup.SPECIAL).size >= 30)
        assertEquals(26, RomajiContent.lettersAZ.size)
        assertEquals(('A'..'Z').map { it.toString() }, RomajiContent.lettersAZ.map { it.letter })
        assertTrue(AdvancedCoursesContent.keigoMatrix.size >= 6)
        assertTrue(AdvancedCoursesContent.fillInTheBlankExercises.size >= 5)
        assertEquals(1, NihongoDatabase.MIGRATION_1_2.startVersion)
        assertEquals(2, NihongoDatabase.MIGRATION_1_2.endVersion)
        assertEquals(24, KanjiContent.initialKanji.size)
    }
}
