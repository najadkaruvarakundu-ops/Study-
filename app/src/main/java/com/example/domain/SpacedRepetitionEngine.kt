package com.example.domain

import com.example.data.local.FlashcardEntity
import kotlin.math.max
import kotlin.math.roundToInt

enum class ReviewQuality(val score: Int) {
    AGAIN(1),
    HARD(3),
    GOOD(4),
    EASY(5)
}

object SpacedRepetitionEngine {
    private const val DAY_MILLIS = 86_400_000L

    /**
     * SM-2 inspired spaced repetition update.
     * Prioritizes difficult and forgotten cards by shortening their review interval,
     * while spacing well-known words progressively further into the future.
     */
    fun calculateNextReview(
        current: FlashcardEntity,
        quality: ReviewQuality,
        nowMillis: Long = System.currentTimeMillis()
    ): FlashcardEntity {
        val q = quality.score
        val wasCorrect = q >= 3

        val newRepetitions: Int
        val newIntervalDays: Int
        var newEase = current.easeFactor

        if (!wasCorrect) {
            newRepetitions = 0
            newIntervalDays = 0 // Re-queue immediately / today
            newEase = max(1.3f, current.easeFactor - 0.2f)
        } else {
            newRepetitions = current.repetitions + 1
            newIntervalDays = when (newRepetitions) {
                1 -> if (quality == ReviewQuality.EASY) 3 else 1
                2 -> if (quality == ReviewQuality.HARD) 3 else 6
                else -> {
                    val multiplier = when (quality) {
                        ReviewQuality.HARD -> 1.2f
                        ReviewQuality.GOOD -> current.easeFactor
                        ReviewQuality.EASY -> current.easeFactor * 1.3f
                        ReviewQuality.AGAIN -> 1.0f
                    }
                    max(1, (current.intervalDays * multiplier).roundToInt())
                }
            }
            val delta = 0.1f - (5 - q) * (0.08f + (5 - q) * 0.02f)
            newEase = max(1.3f, current.easeFactor + delta)
        }

        val updatedCorrect = current.correctCount + if (wasCorrect) 1 else 0
        val updatedIncorrect = current.incorrectCount + if (wasCorrect) 0 else 1
        val isDifficult = !wasCorrect ||
            quality == ReviewQuality.HARD ||
            (updatedIncorrect > 0 && updatedIncorrect >= updatedCorrect)

        val nextReviewAt = if (newIntervalDays == 0) {
            nowMillis + 10 * 60_000L // Due again in 10 minutes
        } else {
            nowMillis + newIntervalDays * DAY_MILLIS
        }

        return current.copy(
            easeFactor = newEase,
            intervalDays = newIntervalDays,
            repetitions = newRepetitions,
            nextReviewAt = nextReviewAt,
            correctCount = updatedCorrect,
            incorrectCount = updatedIncorrect,
            isDifficult = isDifficult,
            lastReviewedAt = nowMillis
        )
    }

    /**
     * Returns cards prioritized for revision:
     * 1. Difficult & due cards first
     * 2. Overdue cards
     * 3. Never-reviewed new cards (capped gently)
     * Mastered cards not yet due are excluded so learners are not repeatedly shown words they know well.
     */
    fun prioritizeRevisionQueue(
        cards: List<FlashcardEntity>,
        nowMillis: Long = System.currentTimeMillis()
    ): List<FlashcardEntity> {
        val dueOrDifficult = cards.filter { card ->
            card.lastReviewedAt > 0L && (card.nextReviewAt <= nowMillis || card.isDifficult)
        }.sortedWith(
            compareByDescending<FlashcardEntity> { it.isDifficult }
                .thenBy { it.nextReviewAt }
        )

        val unseen = cards.filter { it.lastReviewedAt == 0L }.take(10)
        return dueOrDifficult + unseen
    }

    fun isMastered(card: FlashcardEntity): Boolean {
        return card.repetitions >= 2 && !card.isDifficult && card.intervalDays >= 6
    }
}
