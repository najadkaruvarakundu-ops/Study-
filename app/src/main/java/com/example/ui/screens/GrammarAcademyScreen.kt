package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.audio.TtsStatus
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.UiStrings
import com.example.data.local.GrammarEntity
import com.example.data.local.LearningProgressEntity
import com.example.data.local.QuestionEntity
import com.example.ui.components.GoldBadge
import com.example.ui.components.InteractiveQuizRunner
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.TtsAudioControls
import com.example.ui.theme.JadeSuccess

@Composable
fun GrammarAcademyScreen(
    grammarList: List<GrammarEntity>,
    grammarQuestions: List<QuestionEntity>,
    progress: List<LearningProgressEntity>,
    language: AppLanguage,
    strings: UiStrings,
    ttsStatus: TtsStatus,
    onSpeak: (String, Boolean) -> Unit,
    onCompleteGrammarLesson: (String) -> Unit,
    onQuizCompleted: (score: Int, total: Int, elapsedSeconds: Int) -> Unit,
    onBack: () -> Unit
) {
    var selectedLevel by remember { mutableStateOf("ALL") }
    var expandedId by remember { mutableStateOf<String?>(grammarList.firstOrNull()?.id) }
    var activeQuiz by remember { mutableStateOf<List<QuestionEntity>?>(null) }

    val completedKeys = remember(progress) { progress.filter { it.isCompleted }.map { it.itemKey }.toSet() }
    val filtered = remember(grammarList, selectedLevel) {
        if (selectedLevel == "ALL") grammarList else grammarList.filter { it.jlptLevel == selectedLevel }
    }

    if (activeQuiz != null) {
        InteractiveQuizRunner(
            title = "${strings.grammarAcademy} Quiz",
            subtitle = selectedLevel,
            questions = activeQuiz!!,
            language = language,
            strings = strings,
            ttsStatus = ttsStatus,
            onSpeak = onSpeak,
            onComplete = onQuizCompleted,
            onClose = { activeQuiz = null }
        )
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenTopBar(
            title = strings.grammarAcademy,
            subtitle = "${filtered.size} Lessons • JLPT N5 – N1",
            onBack = onBack,
            trailing = {
                OutlinedButton(
                    onClick = {
                        val pool = grammarQuestions.filter { it.section == "Grammar" }.ifEmpty { grammarQuestions }
                        activeQuiz = pool.shuffled().take(6)
                    },
                    modifier = Modifier.testTag("start_grammar_quiz_button")
                ) {
                    Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.startQuiz)
                }
            }
        )

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listOf("ALL", "N5", "N4", "N3", "N2", "N1")) { lvl ->
                FilterChip(
                    selected = selectedLevel == lvl,
                    onClick = { selectedLevel = lvl },
                    label = { Text(if (lvl == "ALL") strings.allCategories else lvl) },
                    modifier = Modifier.testTag("grammar_level_$lvl")
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filtered, key = { it.id }) { item ->
                val isExpanded = expandedId == item.id
                val isCompleted = completedKeys.contains("grammar_${item.id}")
                val usageText = when (language) {
                    AppLanguage.MALAYALAM -> item.usageMl
                    AppLanguage.ENGLISH -> item.usageEn
                    AppLanguage.JAPANESE -> item.usageJa
                }
                val mistakeText = if (language == AppLanguage.MALAYALAM) item.commonMistakeMl else item.commonMistakeEn

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expandedId = if (isExpanded) null else item.id }
                        .testTag("grammar_card_${item.id}"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, if (isCompleted) JadeSuccess.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                GoldBadge(text = "JLPT ${item.jlptLevel}")
                                Text(item.structure, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                                Text(item.meaningMl, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                Text(item.meaningEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            if (isCompleted) {
                                Icon(Icons.Default.CheckCircle, contentDescription = strings.lessonDone, tint = JadeSuccess)
                            }
                        }

                        if (isExpanded) {
                            Text(usageText, style = MaterialTheme.typography.bodyMedium)

                            GrammarExampleBlock(
                                ja = item.example1Ja,
                                romaji = item.example1Romaji,
                                ml = item.example1Ml,
                                en = item.example1En,
                                ttsStatus = ttsStatus,
                                strings = strings,
                                onSpeak = onSpeak
                            )
                            GrammarExampleBlock(
                                ja = item.example2Ja,
                                romaji = item.example2Romaji,
                                ml = item.example2Ml,
                                en = item.example2En,
                                ttsStatus = ttsStatus,
                                strings = strings,
                                onSpeak = onSpeak
                            )

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(Icons.Default.WarningAmber, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(20.dp))
                                    Column {
                                        Text(strings.commonMistake, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                                        Text(mistakeText, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }

                            Button(
                                onClick = { onCompleteGrammarLesson(item.id) },
                                enabled = !isCompleted,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("complete_grammar_${item.id}")
                            ) {
                                Text(if (isCompleted) strings.lessonDone else strings.markLessonComplete)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GrammarExampleBlock(
    ja: String,
    romaji: String,
    ml: String,
    en: String,
    ttsStatus: TtsStatus,
    strings: UiStrings,
    onSpeak: (String, Boolean) -> Unit
) {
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
                Text(ja, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                TtsAudioControls(textJa = ja, ttsStatus = ttsStatus, strings = strings, onSpeak = onSpeak, compact = true)
            }
            Text(romaji, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
            Text(ml, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
            Text(en, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
