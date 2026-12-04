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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Draw
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.UiStrings
import com.example.data.content.KanaContent
import com.example.data.local.LearningProgressEntity
import com.example.data.local.LessonEntity
import com.example.ui.components.GoldBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.JadeSuccess

@Composable
fun LearnScreen(
    lessons: List<LessonEntity>,
    progress: List<LearningProgressEntity>,
    vocabCount: Int,
    kanjiCount: Int,
    grammarCount: Int,
    language: AppLanguage,
    strings: UiStrings,
    onOpenKana: () -> Unit,
    onOpenRomaji: () -> Unit = {},
    onOpenVocabulary: () -> Unit,
    onOpenKanji: () -> Unit,
    onOpenGrammar: () -> Unit,
    onOpenWorkplace: () -> Unit,
    onOpenAdvanced: () -> Unit = {},
    onOpenLessonModule: (String) -> Unit
) {
    val completedKeys = progress.filter { it.isCompleted }.map { it.itemKey }.toSet()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("learn_hub_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(strings.navLearn, style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = "Beginner to JLPT N1 • JFT-Basic A2 • Japanese Workplace",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            AcademyModuleCard(
                title = strings.romajiAcademy,
                jpLabel = "ローマ字 A〜Z 発音",
                meta = "26 Letters • Hepburn Rules • Malayalam Phonetics • Quiz",
                icon = Icons.Default.Spellcheck,
                onClick = onOpenRomaji,
                tag = "module_romaji_card"
            )
        }
        item {
            AcademyModuleCard(
                title = strings.kanaAcademy,
                jpLabel = "ひらがな・カタカナ",
                meta = "${KanaContent.totalKanaCount} Characters • Basic, Dakuten, Yōon & Special • Pad",
                icon = Icons.Default.Abc,
                onClick = onOpenKana,
                tag = "module_kana_card"
            )
        }
        item {
            AcademyModuleCard(
                title = strings.vocabularyAcademy,
                jpLabel = "語彙アカデミー",
                meta = "$vocabCount Words • 13 Categories • Flashcards & SRS",
                icon = Icons.Default.Translate,
                onClick = onOpenVocabulary,
                tag = "module_vocab_card"
            )
        }
        item {
            AcademyModuleCard(
                title = strings.kanjiAcademy,
                jpLabel = "漢字アカデミー（常用・人名用）",
                meta = "$kanjiCount Kanji • 2,136 Jōyō & Jinmeiyō • Search & Stroke Pad",
                icon = Icons.Default.Draw,
                onClick = onOpenKanji,
                tag = "module_kanji_card"
            )
        }
        item {
            AcademyModuleCard(
                title = strings.grammarAcademy,
                jpLabel = "文法アカデミー",
                meta = "$grammarCount Lessons • Complete N5–N1 • Malayalam & English",
                icon = Icons.AutoMirrored.Filled.LibraryBooks,
                onClick = onOpenGrammar,
                tag = "module_grammar_card"
            )
        }
        item {
            AcademyModuleCard(
                title = strings.workplaceAcademy,
                jpLabel = "日本の職場・工場",
                meta = "Factory • Safety • Warehouse • Supervisor Dialogues",
                icon = Icons.Default.Engineering,
                onClick = onOpenWorkplace,
                tag = "module_workplace_card"
            )
        }
        item {
            AcademyModuleCard(
                title = strings.advancedCourses,
                jpLabel = "敬語・ビジネス・ニュース読解",
                meta = "Sonkeigo & Kenjougo Matrix • Emails • Formal である Style",
                icon = Icons.Default.School,
                onClick = onOpenAdvanced,
                tag = "module_advanced_card"
            )
        }

        item {
            Spacer(Modifier.height(4.dp))
            SectionHeader(title = "Structured Curriculum", subtitle = "Complete lessons to earn XP and badges")
        }

        items(lessons, key = { it.id }) { lesson ->
            val isDone = completedKeys.contains(lesson.id)
            val title = when (language) {
                AppLanguage.MALAYALAM -> lesson.titleMl
                AppLanguage.ENGLISH -> lesson.titleEn
                AppLanguage.JAPANESE -> lesson.titleJa
            }
            val summary = when (language) {
                AppLanguage.MALAYALAM -> lesson.summaryMl
                AppLanguage.ENGLISH -> lesson.summaryEn
                AppLanguage.JAPANESE -> lesson.summaryJa
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenLessonModule(lesson.moduleType) },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, if (isDone) JadeSuccess.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            GoldBadge(text = lesson.level)
                            Text("${lesson.estimatedMinutes} min", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text("${lesson.titleJa} • $title", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(Modifier.width(8.dp))
                    if (isDone) {
                        Icon(Icons.Default.CheckCircle, contentDescription = strings.lessonDone, tint = JadeSuccess)
                    } else {
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Open", tint = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}

@Composable
private fun AcademyModuleCard(
    title: String,
    jpLabel: String,
    meta: String,
    icon: ImageVector,
    onClick: () -> Unit,
    tag: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(tag),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(54.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(jpLabel, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                Text(meta, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Open $title", tint = MaterialTheme.colorScheme.primary)
        }
    }
}
