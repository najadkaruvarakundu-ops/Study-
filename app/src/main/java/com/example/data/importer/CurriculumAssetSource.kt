package com.example.data.importer

import android.content.Context
import java.io.File

interface CurriculumAssetSource {
    fun readText(relativePath: String): String?
}

class AndroidCurriculumAssetSource(private val context: Context) : CurriculumAssetSource {
    override fun readText(relativePath: String): String? {
        return runCatching {
            context.assets.open(relativePath).bufferedReader(Charsets.UTF_8).use { it.readText() }
        }.getOrNull()
    }
}

class FileSystemCurriculumAssetSource(private val assetsRootDir: File) : CurriculumAssetSource {
    override fun readText(relativePath: String): String? {
        val file = File(assetsRootDir, relativePath)
        return if (file.exists() && file.isFile) file.readText(Charsets.UTF_8) else null
    }
}
