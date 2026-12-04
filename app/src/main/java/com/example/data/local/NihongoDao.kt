package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NihongoDao {
    // User Profile
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun observeUserProfile(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    suspend fun getUserProfileOnce(): UserProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserProfile(profile: UserProfileEntity)

    // Lessons
    @Query("SELECT * FROM lessons ORDER BY sortOrder ASC")
    fun observeLessons(): Flow<List<LessonEntity>>

    @Query("SELECT COUNT(*) FROM lessons")
    suspend fun countLessons(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLessons(lessons: List<LessonEntity>)

    // Vocabulary
    @Query("SELECT * FROM vocabulary ORDER BY id ASC")
    fun observeVocabulary(): Flow<List<VocabularyEntity>>

    @Query("SELECT COUNT(*) FROM vocabulary")
    suspend fun countVocabulary(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocabulary(items: List<VocabularyEntity>)

    // Kanji
    @Query("SELECT * FROM kanji ORDER BY id ASC")
    fun observeKanji(): Flow<List<KanjiEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertKanji(items: List<KanjiEntity>)

    // Grammar
    @Query("SELECT * FROM grammar ORDER BY id ASC")
    fun observeGrammar(): Flow<List<GrammarEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGrammar(items: List<GrammarEntity>)

    // Questions
    @Query("SELECT * FROM questions")
    fun observeAllQuestions(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE examTrack = :track")
    suspend fun getQuestionsByTrack(track: String): List<QuestionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(items: List<QuestionEntity>)

    // Quiz Results
    @Query("SELECT * FROM quiz_results ORDER BY completedAt DESC LIMIT 30")
    fun observeQuizResults(): Flow<List<QuizResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizResult(result: QuizResultEntity)

    @Query("DELETE FROM quiz_results")
    suspend fun clearQuizResults()

    // Learning Progress
    @Query("SELECT * FROM learning_progress")
    fun observeLearningProgress(): Flow<List<LearningProgressEntity>>

    @Query("SELECT * FROM learning_progress WHERE itemKey = :key")
    suspend fun getProgressOnce(key: String): LearningProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: LearningProgressEntity)

    @Query("DELETE FROM learning_progress")
    suspend fun clearLearningProgress()

    // Flashcards (Spaced Repetition)
    @Query("SELECT * FROM flashcards")
    fun observeFlashcards(): Flow<List<FlashcardEntity>>

    @Query("SELECT * FROM flashcards WHERE vocabId = :vocabId")
    suspend fun getFlashcardOnce(vocabId: String): FlashcardEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFlashcard(flashcard: FlashcardEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertFlashcardsIgnore(flashcards: List<FlashcardEntity>)

    @Query("DELETE FROM flashcards")
    suspend fun clearFlashcards()

    // Favorites
    @Query("SELECT * FROM favorites ORDER BY createdAt DESC")
    fun observeFavorites(): Flow<List<FavoriteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE itemKey = :key)")
    suspend fun isFavorite(key: String): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE itemKey = :key")
    suspend fun removeFavorite(key: String)

    @Query("DELETE FROM favorites")
    suspend fun clearFavorites()

    // Review History
    @Query("SELECT * FROM review_history ORDER BY reviewedAt DESC LIMIT 100")
    fun observeReviewHistory(): Flow<List<ReviewHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReviewHistory(entry: ReviewHistoryEntity)

    @Query("DELETE FROM review_history")
    suspend fun clearReviewHistory()

    // Daily Goals
    @Query("SELECT * FROM daily_goals ORDER BY epochDay DESC LIMIT 14")
    fun observeRecentDailyGoals(): Flow<List<DailyGoalEntity>>

    @Query("SELECT * FROM daily_goals WHERE epochDay = :epochDay")
    suspend fun getDailyGoalOnce(epochDay: Long): DailyGoalEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDailyGoal(goal: DailyGoalEntity)

    @Query("DELETE FROM daily_goals")
    suspend fun clearDailyGoals()

    // Achievements
    @Query("SELECT * FROM achievements ORDER BY id ASC")
    fun observeAchievements(): Flow<List<AchievementEntity>>

    @Query("SELECT * FROM achievements")
    suspend fun getAchievementsOnce(): List<AchievementEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAchievements(items: List<AchievementEntity>)

    // Additive-only batch import helpers (NEVER overwrite existing content)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertLessonsIgnore(lessons: List<LessonEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertVocabularyIgnore(items: List<VocabularyEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertKanjiIgnore(items: List<KanjiEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertGrammarIgnore(items: List<GrammarEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertQuestionsIgnore(items: List<QuestionEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAchievementsIgnore(items: List<AchievementEntity>)

    @Query("SELECT id FROM lessons")
    suspend fun getAllLessonIds(): List<String>

    @Query("SELECT id FROM vocabulary")
    suspend fun getAllVocabularyIds(): List<String>

    @Query("SELECT wordJa FROM vocabulary")
    suspend fun getAllVocabularyWords(): List<String>

    @Query("SELECT id FROM kanji")
    suspend fun getAllKanjiIds(): List<String>

    @Query("SELECT character FROM kanji")
    suspend fun getAllKanjiCharacters(): List<String>

    @Query("SELECT COUNT(*) FROM kanji")
    suspend fun countKanji(): Int

    @Query("SELECT COUNT(*) FROM kanji WHERE kanjiCollection = :collection")
    suspend fun countKanjiByCollection(collection: String): Int

    @Query("SELECT id FROM grammar")
    suspend fun getAllGrammarIds(): List<String>

    @Query("SELECT structure FROM grammar")
    suspend fun getAllGrammarStructures(): List<String>

    @Query("SELECT COUNT(*) FROM grammar")
    suspend fun countGrammar(): Int

    @Query("SELECT id FROM questions")
    suspend fun getAllQuestionIds(): List<String>

    @Query("SELECT COUNT(*) FROM questions")
    suspend fun countQuestions(): Int

    // Content Import Batch Tracking
    @Query("SELECT * FROM content_import_batches ORDER BY importedAt DESC, batchId ASC")
    fun observeImportBatches(): Flow<List<ContentImportBatchEntity>>

    @Query("SELECT * FROM content_import_batches WHERE batchId = :batchId")
    suspend fun getImportBatchOnce(batchId: String): ContentImportBatchEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertImportBatch(batch: ContentImportBatchEntity)
}
