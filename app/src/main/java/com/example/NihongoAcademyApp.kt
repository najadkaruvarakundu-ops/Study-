package com.example

import android.app.Application
import androidx.room.withTransaction
import com.example.core.audio.JapaneseAudioManager
import com.example.core.prefs.PreferencesManager
import com.example.data.importer.AndroidCurriculumAssetSource
import com.example.data.importer.ContentBatchImporter
import com.example.data.local.NihongoDatabase
import com.example.data.repository.NihongoRepository

class NihongoAcademyApp : Application() {
    val database: NihongoDatabase by lazy { NihongoDatabase.getInstance(this) }
    val batchImporter: ContentBatchImporter by lazy {
        ContentBatchImporter(
            dao = database.nihongoDao(),
            assetSource = AndroidCurriculumAssetSource(this),
            runInTransaction = { block -> database.withTransaction { block() } }
        )
    }
    val repository: NihongoRepository by lazy {
        NihongoRepository(
            dao = database.nihongoDao(),
            batchImporter = batchImporter
        )
    }
    val preferencesManager: PreferencesManager by lazy { PreferencesManager(this) }
    val audioManager: JapaneseAudioManager by lazy { JapaneseAudioManager(this) }
}
