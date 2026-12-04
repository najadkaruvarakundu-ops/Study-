package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.NihongoDatabase
import com.example.data.repository.NihongoRepository
import com.example.domain.ReviewQuality
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class NihongoDatabaseRobolectricTest {

    private lateinit var db: NihongoDatabase
    private lateinit var repository: NihongoRepository

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, NihongoDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = NihongoRepository(db.nihongoDao())
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun seedDatabase_isIdempotentAndPopulatesAllCurriculumTables() = runTest {
        repository.seedDatabaseIfNeeded()
        repository.seedDatabaseIfNeeded()

        assertTrue(repository.vocabulary.first().size >= 60)
        assertTrue(repository.kanji.first().size >= 20)
        assertTrue(repository.grammar.first().size >= 10)
        assertTrue(repository.lessons.first().size >= 5)
        assertTrue(repository.questions.first().size >= 25)
        assertTrue(repository.achievements.first().size >= 5)
        assertEquals(0, repository.userProfile.first()?.totalXp)
    }

    @Test
    fun flashcardReviewQuizAndFavorites_persistAndResetCleanly() = runTest {
        repository.seedDatabaseIfNeeded()

        // Toggle favorite on and verify
        repository.toggleFavorite("v01", "VOCAB")
        assertTrue(repository.favorites.first().any { it.itemKey == "v01" })

        // Record flashcard review and quiz result
        repository.recordFlashcardReview("v01", ReviewQuality.GOOD)
        val xpFromQuiz = repository.recordQuizResult(
            examType = "JFT-Basic Mock",
            level = "A2",
            score = 7,
            totalQuestions = 8,
            durationSeconds = 180
        )
        assertTrue(xpFromQuiz > 0)

        val profile = repository.userProfile.first()!!
        assertTrue(profile.totalXp >= xpFromQuiz)
        assertEquals(1, profile.currentStreak)
        assertEquals(1, repository.quizResults.first().size)

        // Achievement for first exam & first XP should unlock
        val unlockedIds = repository.achievements.first().filter { it.isUnlocked }.map { it.id }.toSet()
        assertTrue(unlockedIds.contains("ach_first_xp"))
        assertTrue(unlockedIds.contains("ach_exam_1"))

        // Reset progress keeps curriculum intact while clearing learner stats
        repository.resetUserProgress()
        val resetProfile = repository.userProfile.first()!!
        assertEquals(0, resetProfile.totalXp)
        assertEquals(0, resetProfile.currentStreak)
        assertTrue(repository.quizResults.first().isEmpty())
        assertFalse(repository.favorites.first().any { it.itemKey == "v01" })
        assertTrue(repository.vocabulary.first().size >= 60)
    }
}
