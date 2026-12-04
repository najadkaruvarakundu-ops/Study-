package com.example

import com.example.data.local.AchievementEntity
import com.example.data.local.ContentImportBatchEntity
import com.example.data.local.DailyGoalEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.FlashcardEntity
import com.example.data.local.GrammarEntity
import com.example.data.local.KanjiEntity
import com.example.data.local.LearningProgressEntity
import com.example.data.local.LessonEntity
import com.example.data.local.NihongoDao
import com.example.data.local.QuestionEntity
import com.example.data.local.QuizResultEntity
import com.example.data.local.ReviewHistoryEntity
import com.example.data.local.UserProfileEntity
import com.example.data.local.VocabularyEntity
import com.example.data.repository.NihongoRepository
import com.example.domain.ReviewQuality
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NihongoRepositoryUnitTest {

    @Test
    fun repository_seedsIdempotentlyAndPersistsLearningProgress() = runTest {
        val fakeDao = InMemoryNihongoDao()
        val repo = NihongoRepository(fakeDao)

        repo.seedDatabaseIfNeeded()
        repo.seedDatabaseIfNeeded()

        assertTrue(repo.vocabulary.first().size >= 60)
        assertTrue(repo.kanji.first().size >= 20)
        assertTrue(repo.grammar.first().size >= 10)
        assertTrue(repo.lessons.first().size >= 5)
        assertTrue(repo.questions.first().size >= 25)
        assertEquals(0, repo.userProfile.first()?.totalXp)

        // Favorites toggle on and off
        repo.toggleFavorite("v01", "VOCAB")
        assertTrue(repo.favorites.first().any { it.itemKey == "v01" })

        // Record flashcard review + lesson completion + quiz result
        repo.recordFlashcardReview("v01", ReviewQuality.GOOD)
        repo.completeLesson("les_kana_1", "KANA", xpReward = 25)
        val quizXp = repo.recordQuizResult(
            examType = "JFT-Basic Mock",
            level = "A2",
            score = 7,
            totalQuestions = 8,
            durationSeconds = 200
        )

        val profile = repo.userProfile.first()!!
        assertEquals(8 + 25 + quizXp, profile.totalXp)
        assertEquals(1, profile.currentStreak)
        assertEquals(1, repo.quizResults.first().size)

        val unlocked = repo.achievements.first().filter { it.isUnlocked }.map { it.id }.toSet()
        assertTrue(unlocked.contains("ach_first_xp"))
        assertTrue(unlocked.contains("ach_exam_1"))

        // Reset clears learner stats while retaining curriculum
        repo.resetUserProgress()
        val afterReset = repo.userProfile.first()!!
        assertEquals(0, afterReset.totalXp)
        assertEquals(0, afterReset.currentStreak)
        assertTrue(repo.quizResults.first().isEmpty())
        assertFalse(repo.favorites.first().any { it.itemKey == "v01" })
        assertTrue(repo.vocabulary.first().size >= 60)
    }

    internal class InMemoryNihongoDao : NihongoDao {
        private val profile = MutableStateFlow<UserProfileEntity?>(null)
        private val lessons = MutableStateFlow<List<LessonEntity>>(emptyList())
        private val vocab = MutableStateFlow<List<VocabularyEntity>>(emptyList())
        private val kanji = MutableStateFlow<List<KanjiEntity>>(emptyList())
        private val grammar = MutableStateFlow<List<GrammarEntity>>(emptyList())
        private val questions = MutableStateFlow<List<QuestionEntity>>(emptyList())
        private val quizResults = MutableStateFlow<List<QuizResultEntity>>(emptyList())
        private val progress = MutableStateFlow<List<LearningProgressEntity>>(emptyList())
        private val flashcards = MutableStateFlow<List<FlashcardEntity>>(emptyList())
        private val favorites = MutableStateFlow<List<FavoriteEntity>>(emptyList())
        private val reviewHistory = MutableStateFlow<List<ReviewHistoryEntity>>(emptyList())
        private val dailyGoals = MutableStateFlow<List<DailyGoalEntity>>(emptyList())
        private val achievements = MutableStateFlow<List<AchievementEntity>>(emptyList())
        private val importBatches = MutableStateFlow<List<ContentImportBatchEntity>>(emptyList())
        private var quizIdSeq = 1L
        private var revIdSeq = 1L

        override fun observeUserProfile(): Flow<UserProfileEntity?> = profile
        override suspend fun getUserProfileOnce(): UserProfileEntity? = profile.value
        override suspend fun upsertUserProfile(profile: UserProfileEntity) { this.profile.value = profile }

        override fun observeLessons(): Flow<List<LessonEntity>> = lessons
        override suspend fun countLessons(): Int = lessons.value.size
        override suspend fun insertLessons(lessons: List<LessonEntity>) { this.lessons.value = lessons }

        override fun observeVocabulary(): Flow<List<VocabularyEntity>> = vocab
        override suspend fun countVocabulary(): Int = vocab.value.size
        override suspend fun insertVocabulary(items: List<VocabularyEntity>) { this.vocab.value = items }

        override fun observeKanji(): Flow<List<KanjiEntity>> = kanji
        override suspend fun insertKanji(items: List<KanjiEntity>) { this.kanji.value = items }

        override fun observeGrammar(): Flow<List<GrammarEntity>> = grammar
        override suspend fun insertGrammar(items: List<GrammarEntity>) { this.grammar.value = items }

        override fun observeAllQuestions(): Flow<List<QuestionEntity>> = questions
        override suspend fun getQuestionsByTrack(track: String): List<QuestionEntity> = questions.value.filter { it.examTrack == track }
        override suspend fun insertQuestions(items: List<QuestionEntity>) { this.questions.value = items }

        override fun observeQuizResults(): Flow<List<QuizResultEntity>> = quizResults
        override suspend fun insertQuizResult(result: QuizResultEntity) {
            quizResults.value = listOf(result.copy(id = quizIdSeq++)) + quizResults.value
        }
        override suspend fun clearQuizResults() { quizResults.value = emptyList() }

        override fun observeLearningProgress(): Flow<List<LearningProgressEntity>> = progress
        override suspend fun getProgressOnce(key: String): LearningProgressEntity? = progress.value.firstOrNull { it.itemKey == key }
        override suspend fun upsertProgress(progress: LearningProgressEntity) {
            this.progress.value = this.progress.value.filterNot { it.itemKey == progress.itemKey } + progress
        }
        override suspend fun clearLearningProgress() { progress.value = emptyList() }

        override fun observeFlashcards(): Flow<List<FlashcardEntity>> = flashcards
        override suspend fun getFlashcardOnce(vocabId: String): FlashcardEntity? = flashcards.value.firstOrNull { it.vocabId == vocabId }
        override suspend fun upsertFlashcard(flashcard: FlashcardEntity) {
            flashcards.value = flashcards.value.filterNot { it.vocabId == flashcard.vocabId } + flashcard
        }
        override suspend fun insertFlashcardsIgnore(flashcards: List<FlashcardEntity>) {
            val existing = this.flashcards.value.map { it.vocabId }.toSet()
            this.flashcards.value = this.flashcards.value + flashcards.filterNot { existing.contains(it.vocabId) }
        }
        override suspend fun clearFlashcards() { flashcards.value = emptyList() }

        override fun observeFavorites(): Flow<List<FavoriteEntity>> = favorites
        override suspend fun isFavorite(key: String): Boolean = favorites.value.any { it.itemKey == key }
        override suspend fun insertFavorite(favorite: FavoriteEntity) {
            favorites.value = favorites.value.filterNot { it.itemKey == favorite.itemKey } + favorite
        }
        override suspend fun removeFavorite(key: String) {
            favorites.value = favorites.value.filterNot { it.itemKey == key }
        }
        override suspend fun clearFavorites() { favorites.value = emptyList() }

        override fun observeReviewHistory(): Flow<List<ReviewHistoryEntity>> = reviewHistory
        override suspend fun insertReviewHistory(entry: ReviewHistoryEntity) {
            reviewHistory.value = listOf(entry.copy(id = revIdSeq++)) + reviewHistory.value
        }
        override suspend fun clearReviewHistory() { reviewHistory.value = emptyList() }

        override fun observeRecentDailyGoals(): Flow<List<DailyGoalEntity>> = dailyGoals
        override suspend fun getDailyGoalOnce(epochDay: Long): DailyGoalEntity? = dailyGoals.value.firstOrNull { it.epochDay == epochDay }
        override suspend fun upsertDailyGoal(goal: DailyGoalEntity) {
            dailyGoals.value = dailyGoals.value.filterNot { it.epochDay == goal.epochDay } + goal
        }
        override suspend fun clearDailyGoals() { dailyGoals.value = emptyList() }

        override fun observeAchievements(): Flow<List<AchievementEntity>> = achievements
        override suspend fun getAchievementsOnce(): List<AchievementEntity> = achievements.value
        override suspend fun upsertAchievements(items: List<AchievementEntity>) { achievements.value = items }

        override suspend fun insertLessonsIgnore(lessons: List<LessonEntity>) {
            val existing = this.lessons.value.map { it.id }.toSet()
            this.lessons.value = (this.lessons.value + lessons.filterNot { existing.contains(it.id) }).sortedBy { it.sortOrder }
        }
        override suspend fun insertVocabularyIgnore(items: List<VocabularyEntity>) {
            val existing = this.vocab.value.map { it.id }.toSet()
            this.vocab.value = this.vocab.value + items.filterNot { existing.contains(it.id) }
        }
        override suspend fun insertKanjiIgnore(items: List<KanjiEntity>) {
            val existing = this.kanji.value.map { it.id }.toSet()
            this.kanji.value = this.kanji.value + items.filterNot { existing.contains(it.id) }
        }
        override suspend fun insertGrammarIgnore(items: List<GrammarEntity>) {
            val existing = this.grammar.value.map { it.id }.toSet()
            this.grammar.value = this.grammar.value + items.filterNot { existing.contains(it.id) }
        }
        override suspend fun insertQuestionsIgnore(items: List<QuestionEntity>) {
            val existing = this.questions.value.map { it.id }.toSet()
            this.questions.value = this.questions.value + items.filterNot { existing.contains(it.id) }
        }
        override suspend fun insertAchievementsIgnore(items: List<AchievementEntity>) {
            val existing = this.achievements.value.map { it.id }.toSet()
            this.achievements.value = this.achievements.value + items.filterNot { existing.contains(it.id) }
        }

        override suspend fun getAllLessonIds(): List<String> = lessons.value.map { it.id }
        override suspend fun getAllVocabularyIds(): List<String> = vocab.value.map { it.id }
        override suspend fun getAllVocabularyWords(): List<String> = vocab.value.map { it.wordJa }
        override suspend fun getAllKanjiIds(): List<String> = kanji.value.map { it.id }
        override suspend fun getAllKanjiCharacters(): List<String> = kanji.value.map { it.character }
        override suspend fun countKanji(): Int = kanji.value.size
        override suspend fun countKanjiByCollection(collection: String): Int = kanji.value.count { it.kanjiCollection == collection }
        override suspend fun getAllGrammarIds(): List<String> = grammar.value.map { it.id }
        override suspend fun getAllGrammarStructures(): List<String> = grammar.value.map { it.structure }
        override suspend fun countGrammar(): Int = grammar.value.size
        override suspend fun getAllQuestionIds(): List<String> = questions.value.map { it.id }
        override suspend fun countQuestions(): Int = questions.value.size

        override fun observeImportBatches(): Flow<List<ContentImportBatchEntity>> = importBatches
        override suspend fun getImportBatchOnce(batchId: String): ContentImportBatchEntity? =
            importBatches.value.firstOrNull { it.batchId == batchId }
        override suspend fun upsertImportBatch(batch: ContentImportBatchEntity) {
            importBatches.value = importBatches.value.filterNot { it.batchId == batch.batchId } + batch
        }
    }
}
