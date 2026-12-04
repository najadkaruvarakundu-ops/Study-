package com.example.core.i18n

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val shortLabel: String
) {
    ENGLISH("en", "English", "EN"),
    MALAYALAM("ml", "മലയാളം", "ML"),
    JAPANESE("ja", "日本語", "日本語");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

enum class ThemeMode(val key: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    companion object {
        fun fromKey(key: String?): ThemeMode =
            entries.firstOrNull { it.key == key } ?: SYSTEM
    }
}
