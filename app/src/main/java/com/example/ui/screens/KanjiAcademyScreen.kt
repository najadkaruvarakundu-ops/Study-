package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.audio.TtsStatus
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.UiStrings
import com.example.data.local.FavoriteEntity
import com.example.data.local.KanjiEntity
import com.example.data.local.QuestionEntity
import com.example.ui.components.GoldBadge
import com.example.ui.components.InteractiveQuizRunner
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.TtsAudioControls
import com.example.ui.components.WritingCanvasPad
import com.example.ui.theme.AntiqueGold

@Composable
fun KanjiAcademyScreen(
    kanjiList: List<KanjiEntity>,
    favorites: List<FavoriteEntity> = emptyList(),
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onToggleFavorite: (String) -> Unit = {},
    onWritingPracticed: () -> Unit = {},
    onQuizCompleted: (score: Int, total: Int, elapsedSeconds: Int) -> Unit,
    onCompleteLesson: (String) -> Unit,
    onBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCollection by remember { mutableStateOf("ALL") } // ALL, JOYO, JINMEIYO, FAVORITES
    var selectedLevel by remember { mutableStateOf("ALL") } // ALL, N5, N4, N3, N2, N1, NAME
    var displayLimit by remember(searchQuery, selectedCollection, selectedLevel) { mutableIntStateOf(60) }
    var expandedId by remember { mutableStateOf<String?>(kanjiList.firstOrNull()?.id) }
    var quizQuestions by remember { mutableStateOf<List<QuestionEntity>?>(null) }

    val favoriteIds = remember(favorites) {
        favorites.filter { it.itemType == "KANJI" }.map { it.itemKey }.toSet()
    }
    val joyoCount = remember(kanjiList) { kanjiList.count { it.kanjiCollection == "JOYO" } }
    val jinmeiyoCount = remember(kanjiList) { kanjiList.count { it.kanjiCollection == "JINMEIYO" } }

    val filtered = remember(kanjiList, searchQuery, selectedCollection, selectedLevel, favoriteIds) {
        val q = searchQuery.trim().lowercase()
        kanjiList.filter { item ->
            val colOk = when (selectedCollection) {
                "JOYO" -> item.kanjiCollection == "JOYO"
                "JINMEIYO" -> item.kanjiCollection == "JINMEIYO"
                "FAVORITES" -> favoriteIds.contains(item.id)
                else -> true
            }
            val lvlOk = selectedLevel == "ALL" || item.jlptLevel == selectedLevel
            val qOk = q.isEmpty() ||
                item.character.contains(q, ignoreCase = true) ||
                item.onyomi.lowercase().contains(q) ||
                item.kunyomi.lowercase().contains(q) ||
                item.meaningEn.lowercase().contains(q) ||
                item.meaningMl.lowercase().contains(q)
            colOk && lvlOk && qOk
        }
    }

    val visibleKanji = remember(filtered, displayLimit) { filtered.take(displayLimit) }

    if (quizQuestions != null) {
        InteractiveQuizRunner(
            title = "${strings.kanjiAcademy} Quiz",
            subtitle = "$selectedCollection • $selectedLevel",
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

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = strings.kanjiAcademy,
            subtitle = "${filtered.size} / ${kanjiList.size} • Jōyō ($joyoCount) & Jinmeiyō ($jinmeiyoCount)",
            onBack = onBack,
            trailing = {
                OutlinedButton(
                    onClick = {
                        val pool = if (filtered.size >= 4) filtered else kanjiList
                        quizQuestions = buildKanjiQuiz(pool)
                    },
                    modifier = Modifier.testTag("start_kanji_quiz_button")
                ) {
                    Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.startQuiz)
                }
            }
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text(strings.searchKanji, maxLines = 1) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Default.Close, contentDescription = strings.clearCanvas)
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .testTag("kanji_search_input")
        )

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = selectedCollection == "ALL",
                    onClick = { selectedCollection = "ALL" },
                    label = { Text("${strings.allCategories} (${kanjiList.size})") },
                    modifier = Modifier.testTag("kanji_col_all")
                )
            }
            item {
                FilterChip(
                    selected = selectedCollection == "JOYO",
                    onClick = { selectedCollection = "JOYO" },
                    label = { Text("${strings.joyoCollection} ($joyoCount)") },
                    modifier = Modifier.testTag("kanji_col_joyo")
                )
            }
            item {
                FilterChip(
                    selected = selectedCollection == "JINMEIYO",
                    onClick = { selectedCollection = "JINMEIYO" },
                    label = { Text("${strings.jinmeiyoCollection} ($jinmeiyoCount)") },
                    modifier = Modifier.testTag("kanji_col_jinmeiyo")
                )
            }
            item {
                FilterChip(
                    selected = selectedCollection == "FAVORITES",
                    onClick = { selectedCollection = "FAVORITES" },
                    label = { Text("${strings.favorites} (${favoriteIds.size})") },
                    modifier = Modifier.testTag("kanji_col_favorites")
                )
            }
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listOf("ALL", "N5", "N4", "N3", "N2", "N1", "NAME")) { lvl ->
                FilterChip(
                    selected = selectedLevel == lvl,
                    onClick = { selectedLevel = lvl },
                    label = {
                        Text(
                            when (lvl) {
                                "ALL" -> strings.allCategories
                                "NAME" -> strings.jinmeiyoCollection
                                else -> lvl
                            }
                        )
                    },
                    modifier = Modifier.testTag("kanji_level_$lvl")
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(visibleKanji, key = { it.id }) { kanji ->
                val isExpanded = expandedId == kanji.id
                val isFav = favoriteIds.contains(kanji.id)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expandedId = if (isExpanded) null else kanji.id }
                        .testTag("kanji_card_${kanji.id}"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(64.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = kanji.character,
                                        fontSize = 34.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    GoldBadge(text = "${kanji.jlptLevel} • ${kanji.strokeCount} ${strings.strokeCount}")
                                    GoldBadge(text = if (kanji.kanjiCollection == "JINMEIYO") strings.jinmeiyoCollection else strings.joyoCollection)
                                }
                                Text(kanji.meaningMl, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(kanji.meaningEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(
                                onClick = { onToggleFavorite(kanji.id) },
                                modifier = Modifier.testTag("kanji_fav_${kanji.id}")
                            ) {
                                Icon(
                                    imageVector = if (isFav) Icons.Filled.Star else Icons.Outlined.StarBorder,
                                    contentDescription = strings.favorites,
                                    tint = if (isFav) AntiqueGold else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            TtsAudioControls(
                                textJa = kanji.exampleSentenceJa,
                                ttsStatus = ttsStatus,
                                strings = strings,
                                onSpeak = onSpeak,
                                compact = true
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(strings.onyomi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                    Text(kanji.onyomi, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(strings.kunyomi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                    Text(kanji.kunyomi, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }

                        if (isExpanded) {
                            Text(kanji.exampleVocab, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(kanji.exampleSentenceJa, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        text = if (language == AppLanguage.MALAYALAM) kanji.exampleSentenceMl else kanji.exampleSentenceEn,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                            Text(strings.strokeGuide, style = MaterialTheme.typography.titleSmall)
                            kanji.strokeHints.split("|").forEach { step ->
                                Text("• $step", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            WritingCanvasPad(
                                guideCharacter = kanji.character,
                                clearLabel = strings.clearCanvas,
                                onStrokeCompleted = onWritingPracticed
                            )
                        }
                    }
                }
            }

            if (filtered.size > visibleKanji.size) {
                item {
                    OutlinedButton(
                        onClick = { displayLimit += 60 },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("kanji_load_more_button")
                    ) {
                        Text("Load More (${visibleKanji.size} / ${filtered.size})")
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        val lessonId = when (selectedCollection) {
                            "JINMEIYO" -> "les_kanji_3"
                            "JOYO" -> "les_kanji_2"
                            else -> "les_kanji_1"
                        }
                        onCompleteLesson(lessonId)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(strings.markLessonComplete)
                }
            }
        }
    }
}

private fun buildKanjiQuiz(pool: List<KanjiEntity>): List<QuestionEntity> {
    if (pool.size < 4) return emptyList()
    val sampled = pool.shuffled().take(8)
    return sampled.mapIndexed { idx, target ->
        val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
        val options = (distractors + target).shuffled()
        val correctIdx = options.indexOfFirst { it.id == target.id }
        QuestionEntity(
            id = "kanji_q_$idx",
            examTrack = "KANJI",
            section = target.jlptLevel,
            promptJa = "漢字「${target.character}」の意味はどれですか？",
            promptEn = "Select the meaning of Kanji '${target.character}' (On: ${target.onyomi} / Kun: ${target.kunyomi}):",
            promptMl = "'${target.character}' എന്ന കാഞ്ചിയുടെ അർത്ഥം തിരഞ്ഞെടുക്കുക:",
            optionA = "${options[0].meaningEn} / ${options[0].meaningMl}",
            optionB = "${options[1].meaningEn} / ${options[1].meaningMl}",
            optionC = "${options[2].meaningEn} / ${options[2].meaningMl}",
            optionD = "${options[3].meaningEn} / ${options[3].meaningMl}",
            correctIndex = correctIdx,
            explanationEn = "${target.character} means '${target.meaningEn}' (${target.strokeCount} strokes). ${target.exampleVocab}",
            explanationMl = "${target.character} എന്നാൽ '${target.meaningMl}' (${target.meaningEn}). ${target.exampleVocab}",
            audioTextJa = target.exampleSentenceJa
        )
    }
}
