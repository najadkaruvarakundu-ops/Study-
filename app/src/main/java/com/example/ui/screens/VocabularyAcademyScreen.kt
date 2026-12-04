package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.core.audio.TtsStatus
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.UiStrings
import com.example.data.content.VocabularyContent
import com.example.data.local.FavoriteEntity
import com.example.data.local.FlashcardEntity
import com.example.data.local.QuestionEntity
import com.example.data.local.VocabularyEntity
import com.example.domain.ReviewQuality
import com.example.domain.SpacedRepetitionEngine
import com.example.ui.components.GoldBadge
import com.example.ui.components.InteractiveQuizRunner
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.TtsAudioControls
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.JadeSuccess

@Composable
fun VocabularyAcademyScreen(
    vocabulary: List<VocabularyEntity>,
    flashcards: List<FlashcardEntity>,
    favorites: List<FavoriteEntity>,
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onReviewCard: (String, ReviewQuality) -> Unit,
    onQuizCompleted: (score: Int, total: Int, elapsedSeconds: Int) -> Unit,
    onBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("ALL") }
    var favoritesOnly by remember { mutableStateOf(false) }
    var flashcardMode by remember { mutableStateOf(false) }
    var quizQuestions by remember { mutableStateOf<List<QuestionEntity>?>(null) }

    val favoriteKeys = remember(favorites) { favorites.map { it.itemKey }.toSet() }
    val flashcardMap = remember(flashcards) { flashcards.associateBy { it.vocabId } }

    val filtered = remember(vocabulary, searchQuery, selectedCategory, favoritesOnly, favoriteKeys) {
        vocabulary.filter { v ->
            val matchesCat = selectedCategory == "ALL" || v.category == selectedCategory
            val matchesFav = !favoritesOnly || favoriteKeys.contains(v.id)
            val q = searchQuery.trim().lowercase()
            val matchesQuery = q.isEmpty() ||
                v.wordJa.lowercase().contains(q) ||
                v.readingHira.lowercase().contains(q) ||
                v.romaji.lowercase().contains(q) ||
                v.meaningEn.lowercase().contains(q) ||
                v.meaningMl.lowercase().contains(q)
            matchesCat && matchesFav && matchesQuery
        }
    }

    if (quizQuestions != null) {
        InteractiveQuizRunner(
            title = "${strings.vocabularyAcademy} Quiz",
            subtitle = if (selectedCategory == "ALL") strings.allCategories else selectedCategory,
            questions = quizQuestions!!,
            language = language,
            strings = strings,
            ttsStatus = ttsStatus,
            onSpeak = onSpeak,
            onComplete = onQuizCompleted,
            onClose = { quizQuestions = null }
        )
        return
    }

    if (flashcardMode) {
        FlashcardStudyMode(
            deck = filtered.ifEmpty { vocabulary },
            strings = strings,
            ttsStatus = ttsStatus,
            onSpeak = onSpeak,
            onRate = onReviewCard,
            onClose = { flashcardMode = false }
        )
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = strings.vocabularyAcademy,
            subtitle = "${filtered.size} / ${vocabulary.size} words",
            onBack = onBack,
            trailing = {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    IconButton(
                        onClick = { flashcardMode = true },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("vocab_flashcards_button")
                    ) {
                        Icon(Icons.Default.Style, contentDescription = strings.flashcards, tint = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(
                        onClick = {
                            val pool = if (filtered.size >= 4) filtered else vocabulary
                            quizQuestions = buildVocabularyQuiz(pool)
                        },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("vocab_quiz_button")
                    ) {
                        Icon(Icons.Default.Quiz, contentDescription = strings.startQuiz, tint = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text(strings.searchVocabulary, maxLines = 1) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .testTag("vocab_search_field")
        )

        Spacer(Modifier.height(10.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = selectedCategory == "ALL" && !favoritesOnly,
                    onClick = {
                        selectedCategory = "ALL"
                        favoritesOnly = false
                    },
                    label = { Text(strings.allCategories) }
                )
            }
            item {
                FilterChip(
                    selected = favoritesOnly,
                    onClick = { favoritesOnly = !favoritesOnly },
                    label = { Text("${strings.favorites} (${favoriteKeys.size})") }
                )
            }
            items(VocabularyContent.categories) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = if (selectedCategory == cat) "ALL" else cat },
                    label = { Text(cat) }
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        if (filtered.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Text(
                    text = if (favoritesOnly) strings.noFavoritesYet else "No matching vocabulary found.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filtered, key = { it.id }) { word ->
                    val cardState = flashcardMap[word.id]
                    val isFav = favoriteKeys.contains(word.id)
                    val isMastered = cardState != null && SpacedRepetitionEngine.isMastered(cardState)
                    val isDifficult = cardState?.isDifficult == true

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                        GoldBadge(text = "${word.category} • ${word.jlptLevel}")
                                        if (isMastered) {
                                            Text(strings.learned, style = MaterialTheme.typography.labelSmall, color = JadeSuccess, fontWeight = FontWeight.Bold)
                                        } else if (isDifficult) {
                                            Text(strings.difficult, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                    Spacer(Modifier.height(6.dp))
                                    Text(word.wordJa, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
                                    Text("${word.readingHira}  •  ${word.romaji}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    TtsAudioControls(
                                        textJa = word.wordJa,
                                        ttsStatus = ttsStatus,
                                        strings = strings,
                                        onSpeak = onSpeak,
                                        compact = true
                                    )
                                    IconButton(
                                        onClick = { onToggleFavorite(word.id) },
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("fav_toggle_${word.id}")
                                    ) {
                                        Icon(
                                            imageVector = if (isFav) Icons.Default.Star else Icons.Outlined.StarBorder,
                                            contentDescription = strings.favorites,
                                            tint = if (isFav) AntiqueGold else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(strings.meaningMalayalam, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                    Text(word.meaningMl, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(strings.meaningEnglish, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                    Text(word.meaningEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(word.exampleJa, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                                        TtsAudioControls(
                                            textJa = word.exampleJa,
                                            ttsStatus = ttsStatus,
                                            strings = strings,
                                            onSpeak = onSpeak,
                                            compact = true
                                        )
                                    }
                                    Text(word.exampleReading, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(
                                        text = if (language == AppLanguage.MALAYALAM) word.exampleMl else word.exampleEn,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FlashcardStudyMode(
    deck: List<VocabularyEntity>,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onRate: (String, ReviewQuality) -> Unit,
    onClose: () -> Unit
) {
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = strings.flashcards,
            subtitle = "${(index + 1).coerceAtMost(deck.size)} / ${deck.size}",
            onBack = onClose
        )
        if (deck.isEmpty() || index >= deck.size) {
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(strings.quizCompleted, style = MaterialTheme.typography.headlineSmall)
                    Text(strings.noDueCards, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
                    Button(onClick = onClose) { Text(strings.backToHub) }
                }
            }
            return
        }

        val current = deck[index]
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clickable { flipped = !flipped }
                    .testTag("flashcard_surface"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline)
            ) {
                AnimatedContent(targetState = flipped, label = "flashcard_flip") { isBack ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        GoldBadge(text = "${current.category} • ${current.jlptLevel}")
                        Spacer(Modifier.height(18.dp))
                        Text(
                            text = current.wordJa,
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "${current.readingHira} (${current.romaji})",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(16.dp))
                        TtsAudioControls(
                            textJa = current.wordJa,
                            ttsStatus = ttsStatus,
                            strings = strings,
                            onSpeak = onSpeak,
                            compact = true
                        )
                        Spacer(Modifier.height(20.dp))
                        if (!isBack) {
                            Text(
                                text = strings.tapToFlip,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        } else {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(current.meaningMl, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                    Text(current.meaningEn, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
                                    Spacer(Modifier.height(4.dp))
                                    Text(current.exampleJa, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
                                    Text(current.exampleMl, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val ratings = listOf(
                    ReviewQuality.AGAIN to strings.rateAgain,
                    ReviewQuality.HARD to strings.rateHard,
                    ReviewQuality.GOOD to strings.rateGood,
                    ReviewQuality.EASY to strings.rateEasy
                )
                ratings.forEach { (quality, label) ->
                    val btnColor = when (quality) {
                        ReviewQuality.AGAIN -> MaterialTheme.colorScheme.error
                        ReviewQuality.HARD -> MaterialTheme.colorScheme.secondary
                        ReviewQuality.GOOD -> MaterialTheme.colorScheme.primary
                        ReviewQuality.EASY -> JadeSuccess
                    }
                    Button(
                        onClick = {
                            onRate(current.id, quality)
                            flipped = false
                            index++
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = btnColor),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("srs_rate_${quality.name.lowercase()}")
                    ) {
                        Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1)
                    }
                }
            }
        }
    }
}

private fun buildVocabularyQuiz(pool: List<VocabularyEntity>): List<QuestionEntity> {
    if (pool.size < 4) return emptyList()
    val targets = pool.shuffled().take(8)
    return targets.mapIndexed { idx, target ->
        val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
        val options = (distractors + target).shuffled()
        val correctIdx = options.indexOfFirst { it.id == target.id }
        QuestionEntity(
            id = "voc_q_$idx",
            examTrack = "VOCAB",
            section = target.category,
            promptJa = "${target.wordJa} (${target.readingHira})",
            promptEn = "Choose the accurate meaning for ${target.wordJa} (${target.romaji}):",
            promptMl = "${target.wordJa} (${target.romaji}) എന്നതിന്റെ ശരിയായ അർത്ഥം തിരഞ്ഞെടുക്കുക:",
            optionA = "${options[0].meaningEn} / ${options[0].meaningMl}",
            optionB = "${options[1].meaningEn} / ${options[1].meaningMl}",
            optionC = "${options[2].meaningEn} / ${options[2].meaningMl}",
            optionD = "${options[3].meaningEn} / ${options[3].meaningMl}",
            correctIndex = correctIdx,
            explanationEn = "${target.wordJa} (${target.readingHira}) means '${target.meaningEn}'. Example: ${target.exampleJa}",
            explanationMl = "${target.wordJa} എന്നാൽ '${target.meaningMl}' (${target.meaningEn}). ഉദാഹരണം: ${target.exampleJa}",
            audioTextJa = target.wordJa
        )
    }
}
