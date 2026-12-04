package com.example.data.importer

import com.example.data.local.ContentImportBatchEntity
import com.example.data.local.FlashcardEntity
import com.example.data.local.GrammarEntity
import com.example.data.local.KanjiEntity
import com.example.data.local.LessonEntity
import com.example.data.local.NihongoDao
import com.example.data.local.QuestionEntity
import com.example.data.local.VocabularyEntity

data class BatchDescriptor(
    val batchId: String,
    val datasetType: String,
    val assetPath: String,
    val version: Int = 1
)

data class BatchImportSummary(
    val batchesProcessed: Int,
    val totalInserted: Int,
    val totalSkippedDuplicates: Int,
    val totalInvalid: Int,
    val failedBatches: List<String>
)

/**
 * Safe, additive, duplicate-checked, idempotent batch importer for Nihongo Academy.
 * - Never deletes or overwrites existing learning records or user progress.
 * - Deduplicates using both stable content IDs and natural Japanese keys.
 * - Validates Japanese script, readings, stroke counts, and Malayalam/English meanings.
 * - Isolates failures per batch so a failing batch cannot corrupt previously imported data.
 */
class ContentBatchImporter(
    private val dao: NihongoDao,
    private val assetSource: CurriculumAssetSource,
    private val runInTransaction: suspend (suspend () -> Unit) -> Unit = { block -> block() }
) {
    companion object {
        const val MANIFEST_PATH = "curriculum/curriculum_manifest.json"
    }

    fun loadManifest(): List<BatchDescriptor> {
        val raw = assetSource.readText(MANIFEST_PATH) ?: return emptyList()
        val root = SimpleJsonParser.parseObject(raw)
        return root.arr("batches").mapNotNull { entry ->
            val obj = entry as? JsonValue.Obj ?: return@mapNotNull null
            BatchDescriptor(
                batchId = obj.reqStr("batchId"),
                datasetType = obj.reqStr("datasetType"),
                assetPath = obj.reqStr("assetPath"),
                version = obj.int("version", 1)
            )
        }
    }

    suspend fun importAllPendingBatches(
        forceRetryFailed: Boolean = true,
        nowMillis: Long = System.currentTimeMillis()
    ): BatchImportSummary {
        val descriptors = loadManifest()
        var processed = 0
        var inserted = 0
        var skipped = 0
        var invalid = 0
        val failed = mutableListOf<String>()

        for (descriptor in descriptors) {
            val existing = dao.getImportBatchOnce(descriptor.batchId)
            if (existing != null && existing.status == "COMPLETED" && existing.batchVersion >= descriptor.version) {
                continue
            }
            if (existing != null && existing.status == "FAILED" && !forceRetryFailed) {
                continue
            }

            val result = importSingleBatch(descriptor, nowMillis)
            processed++
            inserted += result.insertedCount
            skipped += result.skippedDuplicatesCount
            invalid += result.invalidCount
            if (result.status == "FAILED") {
                failed.add(descriptor.batchId)
            }
        }

        return BatchImportSummary(
            batchesProcessed = processed,
            totalInserted = inserted,
            totalSkippedDuplicates = skipped,
            totalInvalid = invalid,
            failedBatches = failed
        )
    }

    suspend fun importSingleBatch(
        descriptor: BatchDescriptor,
        nowMillis: Long = System.currentTimeMillis()
    ): ContentImportBatchEntity {
        val raw = assetSource.readText(descriptor.assetPath)
        if (raw == null) {
            val failedRecord = ContentImportBatchEntity(
                batchId = descriptor.batchId,
                datasetType = descriptor.datasetType,
                batchVersion = descriptor.version,
                totalItems = 0,
                insertedCount = 0,
                skippedDuplicatesCount = 0,
                invalidCount = 0,
                status = "FAILED",
                errorMessage = "Asset not found: ${descriptor.assetPath}",
                importedAt = nowMillis
            )
            dao.upsertImportBatch(failedRecord)
            return failedRecord
        }

        return try {
            var batchEntity: ContentImportBatchEntity? = null
            runInTransaction {
                batchEntity = when (descriptor.datasetType) {
                    "KANJI_JOYO", "KANJI_JINMEIYO" -> importKanjiBatch(descriptor, raw, nowMillis)
                    "VOCABULARY" -> importVocabularyBatch(descriptor, raw, nowMillis)
                    "GRAMMAR" -> importGrammarBatch(descriptor, raw, nowMillis)
                    "LESSONS" -> importLessonsBatch(descriptor, raw, nowMillis)
                    "QUESTIONS" -> importQuestionsBatch(descriptor, raw, nowMillis)
                    else -> throw IllegalArgumentException("Unsupported datasetType: ${descriptor.datasetType}")
                }
                dao.upsertImportBatch(batchEntity!!)
            }
            batchEntity!!
        } catch (e: Exception) {
            val failedRecord = ContentImportBatchEntity(
                batchId = descriptor.batchId,
                datasetType = descriptor.datasetType,
                batchVersion = descriptor.version,
                totalItems = 0,
                insertedCount = 0,
                skippedDuplicatesCount = 0,
                invalidCount = 0,
                status = "FAILED",
                errorMessage = e.message ?: e.javaClass.simpleName,
                importedAt = nowMillis
            )
            dao.upsertImportBatch(failedRecord)
            failedRecord
        }
    }

    private suspend fun importKanjiBatch(
        descriptor: BatchDescriptor,
        rawJson: String,
        nowMillis: Long
    ): ContentImportBatchEntity {
        val root = SimpleJsonParser.parseObject(rawJson)
        val collection = root.str(
            "collection",
            if (descriptor.datasetType == "KANJI_JINMEIYO") "JINMEIYO" else "JOYO"
        )
        val itemsArray = root.reqArr("items")
        val existingIds = dao.getAllKanjiIds().toMutableSet()
        val existingChars = dao.getAllKanjiCharacters().toMutableSet()

        val toInsert = mutableListOf<KanjiEntity>()
        var skipped = 0
        var invalid = 0

        for (rawItem in itemsArray) {
            val entity = parseKanjiItem(rawItem, collection)
            if (entity == null || ContentValidators.validateKanji(entity) != null) {
                invalid++
                continue
            }
            if (existingIds.contains(entity.id) || existingChars.contains(entity.character)) {
                skipped++
                continue
            }
            existingIds.add(entity.id)
            existingChars.add(entity.character)
            toInsert.add(entity)
        }

        if (toInsert.isNotEmpty()) {
            dao.insertKanjiIgnore(toInsert)
        }

        return ContentImportBatchEntity(
            batchId = descriptor.batchId,
            datasetType = descriptor.datasetType,
            batchVersion = descriptor.version,
            totalItems = itemsArray.size,
            insertedCount = toInsert.size,
            skippedDuplicatesCount = skipped,
            invalidCount = invalid,
            status = "COMPLETED",
            errorMessage = "",
            importedAt = nowMillis
        )
    }

    private fun parseKanjiItem(rawItem: JsonValue, defaultCollection: String): KanjiEntity? {
        return when (rawItem) {
            is JsonValue.Arr -> {
                if (rawItem.items.size < 8) return null
                val ch = rawItem.str(0).trim()
                if (ch.length != 1) return null
                val codeHex = ch[0].code.toString(16).uppercase().padStart(4, '0')
                val prefix = if (defaultCollection == "JINMEIYO") "jinmeiyo" else "joyo"
                val id = "kanji_${prefix}_u$codeHex"
                val on = rawItem.str(1).trim().ifEmpty { "—" }
                val kun = rawItem.str(2).trim().ifEmpty { "—" }
                val strokes = rawItem.int(3)
                val jlpt = rawItem.str(4).trim()
                val grade = rawItem.str(5).trim()
                val meaningEn = rawItem.str(6).trim()
                val meaningMl = rawItem.str(7).trim()
                val exampleVocab = rawItem.str(8).ifBlank {
                    val primaryReading = if (kun != "—") kun else on
                    "$ch ($primaryReading — $meaningEn)"
                }
                val sentJa = rawItem.str(9).ifBlank { "「$ch」の漢字を練習しましょう。" }
                val sentEn = rawItem.str(10).ifBlank { "Practice the Kanji '$ch' ($meaningEn)." }
                val sentMl = rawItem.str(11).ifBlank { "'$ch' ($meaningMl) എന്ന കാഞ്ചി പരിശീലിക്കാം." }
                val strokeHints = "1. Top-to-bottom & left-to-right balance ($strokes strokes total)|2. Follow standard horizontal-before-vertical order|3. Trace smoothly inside the square guide"
                KanjiEntity(
                    id = id,
                    character = ch,
                    meaningEn = meaningEn,
                    meaningMl = meaningMl,
                    onyomi = on,
                    kunyomi = kun,
                    strokeCount = strokes,
                    jlptLevel = jlpt,
                    strokeHints = strokeHints,
                    exampleVocab = exampleVocab,
                    exampleSentenceJa = sentJa,
                    exampleSentenceEn = sentEn,
                    exampleSentenceMl = sentMl,
                    kanjiCollection = defaultCollection,
                    grade = grade
                )
            }
            is JsonValue.Obj -> {
                val ch = rawItem.reqStr("character").trim()
                val codeHex = if (ch.isNotEmpty()) ch[0].code.toString(16).uppercase().padStart(4, '0') else "0000"
                val collection = rawItem.str("kanjiCollection", defaultCollection)
                val id = rawItem.str("id", "kanji_${collection.lowercase()}_u$codeHex")
                val meaningEn = rawItem.reqStr("meaningEn")
                KanjiEntity(
                    id = id,
                    character = ch,
                    meaningEn = meaningEn,
                    meaningMl = rawItem.reqStr("meaningMl"),
                    onyomi = rawItem.str("onyomi", "—"),
                    kunyomi = rawItem.str("kunyomi", "—"),
                    strokeCount = rawItem.int("strokeCount"),
                    jlptLevel = rawItem.reqStr("jlptLevel"),
                    strokeHints = rawItem.str("strokeHints", "Follow standard Japanese stroke order."),
                    exampleVocab = rawItem.str("exampleVocab", "$ch ($meaningEn)"),
                    exampleSentenceJa = rawItem.str("exampleSentenceJa", "「$ch」を使います。"),
                    exampleSentenceEn = rawItem.str("exampleSentenceEn", "Uses Kanji '$ch'."),
                    exampleSentenceMl = rawItem.str("exampleSentenceMl", "'$ch' എന്ന കാഞ്ചി ഉപയോഗിക്കുന്നു."),
                    kanjiCollection = collection,
                    grade = rawItem.str("grade", "S")
                )
            }
            else -> null
        }
    }

    private suspend fun importVocabularyBatch(
        descriptor: BatchDescriptor,
        rawJson: String,
        nowMillis: Long
    ): ContentImportBatchEntity {
        val root = SimpleJsonParser.parseObject(rawJson)
        val itemsArray = root.reqArr("items")
        val existingIds = dao.getAllVocabularyIds().toMutableSet()
        val existingWords = dao.getAllVocabularyWords().toMutableSet()

        val toInsert = mutableListOf<VocabularyEntity>()
        var skipped = 0
        var invalid = 0

        for (rawItem in itemsArray) {
            val obj = rawItem as? JsonValue.Obj
            if (obj == null) {
                invalid++
                continue
            }
            val entity = VocabularyEntity(
                id = obj.reqStr("id"),
                wordJa = obj.reqStr("wordJa"),
                readingHira = obj.reqStr("readingHira"),
                romaji = obj.reqStr("romaji"),
                meaningEn = obj.reqStr("meaningEn"),
                meaningMl = obj.reqStr("meaningMl"),
                category = obj.reqStr("category"),
                jlptLevel = obj.reqStr("jlptLevel"),
                exampleJa = obj.reqStr("exampleJa"),
                exampleReading = obj.reqStr("exampleReading"),
                exampleEn = obj.reqStr("exampleEn"),
                exampleMl = obj.reqStr("exampleMl"),
                isWorkplace = obj.bool("isWorkplace", false)
            )
            if (ContentValidators.validateVocabulary(entity) != null) {
                invalid++
                continue
            }
            if (existingIds.contains(entity.id) || existingWords.contains(entity.wordJa)) {
                skipped++
                continue
            }
            existingIds.add(entity.id)
            existingWords.add(entity.wordJa)
            toInsert.add(entity)
        }

        if (toInsert.isNotEmpty()) {
            dao.insertVocabularyIgnore(toInsert)
            dao.insertFlashcardsIgnore(toInsert.map { FlashcardEntity(vocabId = it.id) })
        }

        return ContentImportBatchEntity(
            batchId = descriptor.batchId,
            datasetType = descriptor.datasetType,
            batchVersion = descriptor.version,
            totalItems = itemsArray.size,
            insertedCount = toInsert.size,
            skippedDuplicatesCount = skipped,
            invalidCount = invalid,
            status = "COMPLETED",
            errorMessage = "",
            importedAt = nowMillis
        )
    }

    private suspend fun importGrammarBatch(
        descriptor: BatchDescriptor,
        rawJson: String,
        nowMillis: Long
    ): ContentImportBatchEntity {
        val root = SimpleJsonParser.parseObject(rawJson)
        val itemsArray = root.reqArr("items")
        val existingIds = dao.getAllGrammarIds().toMutableSet()
        val existingStructures = dao.getAllGrammarStructures().toMutableSet()

        val toInsert = mutableListOf<GrammarEntity>()
        var skipped = 0
        var invalid = 0

        for (rawItem in itemsArray) {
            val obj = rawItem as? JsonValue.Obj
            if (obj == null) {
                invalid++
                continue
            }
            val entity = GrammarEntity(
                id = obj.reqStr("id"),
                structure = obj.reqStr("structure"),
                meaningEn = obj.reqStr("meaningEn"),
                meaningMl = obj.reqStr("meaningMl"),
                jlptLevel = obj.reqStr("jlptLevel"),
                usageEn = obj.reqStr("usageEn"),
                usageMl = obj.reqStr("usageMl"),
                usageJa = obj.reqStr("usageJa"),
                example1Ja = obj.reqStr("example1Ja"),
                example1Romaji = obj.reqStr("example1Romaji"),
                example1En = obj.reqStr("example1En"),
                example1Ml = obj.reqStr("example1Ml"),
                example2Ja = obj.reqStr("example2Ja"),
                example2Romaji = obj.reqStr("example2Romaji"),
                example2En = obj.reqStr("example2En"),
                example2Ml = obj.reqStr("example2Ml"),
                commonMistakeEn = obj.reqStr("commonMistakeEn"),
                commonMistakeMl = obj.reqStr("commonMistakeMl")
            )
            if (ContentValidators.validateGrammar(entity) != null) {
                invalid++
                continue
            }
            if (existingIds.contains(entity.id) || existingStructures.contains(entity.structure)) {
                skipped++
                continue
            }
            existingIds.add(entity.id)
            existingStructures.add(entity.structure)
            toInsert.add(entity)
        }

        if (toInsert.isNotEmpty()) {
            dao.insertGrammarIgnore(toInsert)
        }

        return ContentImportBatchEntity(
            batchId = descriptor.batchId,
            datasetType = descriptor.datasetType,
            batchVersion = descriptor.version,
            totalItems = itemsArray.size,
            insertedCount = toInsert.size,
            skippedDuplicatesCount = skipped,
            invalidCount = invalid,
            status = "COMPLETED",
            errorMessage = "",
            importedAt = nowMillis
        )
    }

    private suspend fun importLessonsBatch(
        descriptor: BatchDescriptor,
        rawJson: String,
        nowMillis: Long
    ): ContentImportBatchEntity {
        val root = SimpleJsonParser.parseObject(rawJson)
        val itemsArray = root.reqArr("items")
        val existingIds = dao.getAllLessonIds().toMutableSet()

        val toInsert = mutableListOf<LessonEntity>()
        var skipped = 0
        var invalid = 0

        for (rawItem in itemsArray) {
            val obj = rawItem as? JsonValue.Obj
            if (obj == null) {
                invalid++
                continue
            }
            val entity = LessonEntity(
                id = obj.reqStr("id"),
                moduleType = obj.reqStr("moduleType"),
                titleJa = obj.reqStr("titleJa"),
                titleEn = obj.reqStr("titleEn"),
                titleMl = obj.reqStr("titleMl"),
                level = obj.reqStr("level"),
                summaryEn = obj.reqStr("summaryEn"),
                summaryMl = obj.reqStr("summaryMl"),
                summaryJa = obj.reqStr("summaryJa"),
                estimatedMinutes = obj.int("estimatedMinutes"),
                sortOrder = obj.int("sortOrder")
            )
            if (ContentValidators.validateLesson(entity) != null) {
                invalid++
                continue
            }
            if (existingIds.contains(entity.id)) {
                skipped++
                continue
            }
            existingIds.add(entity.id)
            toInsert.add(entity)
        }

        if (toInsert.isNotEmpty()) {
            dao.insertLessonsIgnore(toInsert)
        }

        return ContentImportBatchEntity(
            batchId = descriptor.batchId,
            datasetType = descriptor.datasetType,
            batchVersion = descriptor.version,
            totalItems = itemsArray.size,
            insertedCount = toInsert.size,
            skippedDuplicatesCount = skipped,
            invalidCount = invalid,
            status = "COMPLETED",
            errorMessage = "",
            importedAt = nowMillis
        )
    }

    private suspend fun importQuestionsBatch(
        descriptor: BatchDescriptor,
        rawJson: String,
        nowMillis: Long
    ): ContentImportBatchEntity {
        val root = SimpleJsonParser.parseObject(rawJson)
        val itemsArray = root.reqArr("items")
        val existingIds = dao.getAllQuestionIds().toMutableSet()

        val toInsert = mutableListOf<QuestionEntity>()
        var skipped = 0
        var invalid = 0

        for (rawItem in itemsArray) {
            val obj = rawItem as? JsonValue.Obj
            if (obj == null) {
                invalid++
                continue
            }
            val entity = QuestionEntity(
                id = obj.reqStr("id"),
                examTrack = obj.reqStr("examTrack"),
                section = obj.reqStr("section"),
                promptJa = obj.reqStr("promptJa"),
                promptEn = obj.reqStr("promptEn"),
                promptMl = obj.reqStr("promptMl"),
                optionA = obj.reqStr("optionA"),
                optionB = obj.reqStr("optionB"),
                optionC = obj.reqStr("optionC"),
                optionD = obj.reqStr("optionD"),
                correctIndex = obj.int("correctIndex"),
                explanationEn = obj.reqStr("explanationEn"),
                explanationMl = obj.reqStr("explanationMl"),
                audioTextJa = obj.str("audioTextJa", ""),
                lessonId = obj.str("lessonId", "")
            )
            if (ContentValidators.validateQuestion(entity) != null) {
                invalid++
                continue
            }
            if (existingIds.contains(entity.id)) {
                skipped++
                continue
            }
            existingIds.add(entity.id)
            toInsert.add(entity)
        }

        if (toInsert.isNotEmpty()) {
            dao.insertQuestionsIgnore(toInsert)
        }

        return ContentImportBatchEntity(
            batchId = descriptor.batchId,
            datasetType = descriptor.datasetType,
            batchVersion = descriptor.version,
            totalItems = itemsArray.size,
            insertedCount = toInsert.size,
            skippedDuplicatesCount = skipped,
            invalidCount = invalid,
            status = "COMPLETED",
            errorMessage = "",
            importedAt = nowMillis
        )
    }
}
