package com.example.data.importer

/**
 * Lightweight, zero-dependency pure-Kotlin RFC-8259 JSON parser.
 * Works identically on Android runtime and pure JVM unit tests without org.json stubs.
 */
sealed class JsonValue {
    data class Obj(val map: Map<String, JsonValue>) : JsonValue() {
        fun str(key: String, default: String = ""): String =
            (map[key] as? Str)?.value ?: default

        fun reqStr(key: String): String =
            (map[key] as? Str)?.value ?: throw IllegalArgumentException("Missing string field '$key'")

        fun int(key: String, default: Int? = null): Int =
            (map[key] as? Num)?.value?.toInt()
                ?: default
                ?: throw IllegalArgumentException("Missing int field '$key'")

        fun bool(key: String, default: Boolean = false): Boolean =
            (map[key] as? Bool)?.value ?: default

        fun arr(key: String): List<JsonValue> =
            (map[key] as? Arr)?.items ?: emptyList()

        fun reqArr(key: String): List<JsonValue> =
            (map[key] as? Arr)?.items ?: throw IllegalArgumentException("Missing array field '$key'")
    }

    data class Arr(val items: List<JsonValue>) : JsonValue() {
        fun str(index: Int, default: String = ""): String =
            (items.getOrNull(index) as? Str)?.value ?: default

        fun int(index: Int): Int =
            (items.getOrNull(index) as? Num)?.value?.toInt()
                ?: throw IllegalArgumentException("Missing int at index $index")
    }

    data class Str(val value: String) : JsonValue()
    data class Num(val value: Double) : JsonValue()
    data class Bool(val value: Boolean) : JsonValue()
    data object Null : JsonValue()
}

object SimpleJsonParser {
    fun parseObject(input: String): JsonValue.Obj {
        val parsed = Parser(input).parse()
        return parsed as? JsonValue.Obj
            ?: throw IllegalArgumentException("Expected top-level JSON object")
    }

    private class Parser(private val s: String) {
        private var pos = 0

        fun parse(): JsonValue {
            skipWhitespace()
            val value = parseValue()
            skipWhitespace()
            if (pos != s.length) throw IllegalArgumentException("Unexpected trailing JSON at pos $pos")
            return value
        }

        private fun parseValue(): JsonValue {
            skipWhitespace()
            if (pos >= s.length) throw IllegalArgumentException("Unexpected end of JSON")
            return when (val c = s[pos]) {
                '{' -> parseObject()
                '[' -> parseArray()
                '"' -> JsonValue.Str(parseString())
                't', 'f' -> parseBoolean()
                'n' -> parseNull()
                '-', in '0'..'9' -> parseNumber()
                else -> throw IllegalArgumentException("Unexpected char '$c' at pos $pos")
            }
        }

        private fun parseObject(): JsonValue.Obj {
            pos++ // '{'
            skipWhitespace()
            val map = LinkedHashMap<String, JsonValue>()
            if (peek() == '}') {
                pos++
                return JsonValue.Obj(map)
            }
            while (true) {
                skipWhitespace()
                if (peek() != '"') throw IllegalArgumentException("Expected object key at pos $pos")
                val key = parseString()
                skipWhitespace()
                if (peek() != ':') throw IllegalArgumentException("Expected ':' at pos $pos")
                pos++
                val value = parseValue()
                map[key] = value
                skipWhitespace()
                when (peek()) {
                    ',' -> pos++
                    '}' -> {
                        pos++
                        return JsonValue.Obj(map)
                    }
                    else -> throw IllegalArgumentException("Expected ',' or '}' at pos $pos")
                }
            }
        }

        private fun parseArray(): JsonValue.Arr {
            pos++ // '['
            skipWhitespace()
            val list = ArrayList<JsonValue>()
            if (peek() == ']') {
                pos++
                return JsonValue.Arr(list)
            }
            while (true) {
                list.add(parseValue())
                skipWhitespace()
                when (peek()) {
                    ',' -> pos++
                    ']' -> {
                        pos++
                        return JsonValue.Arr(list)
                    }
                    else -> throw IllegalArgumentException("Expected ',' or ']' at pos $pos")
                }
            }
        }

        private fun parseString(): String {
            pos++ // opening '"'
            val sb = StringBuilder()
            while (pos < s.length) {
                val c = s[pos++]
                when (c) {
                    '"' -> return sb.toString()
                    '\\' -> {
                        if (pos >= s.length) throw IllegalArgumentException("Unterminated escape")
                        when (val esc = s[pos++]) {
                            '"' -> sb.append('"')
                            '\\' -> sb.append('\\')
                            '/' -> sb.append('/')
                            'b' -> sb.append('\b')
                            'f' -> sb.append('\u000C')
                            'n' -> sb.append('\n')
                            'r' -> sb.append('\r')
                            't' -> sb.append('\t')
                            'u' -> {
                                if (pos + 4 > s.length) throw IllegalArgumentException("Invalid unicode escape")
                                val hex = s.substring(pos, pos + 4)
                                sb.append(hex.toInt(16).toChar())
                                pos += 4
                            }
                            else -> throw IllegalArgumentException("Invalid escape '\\$esc'")
                        }
                    }
                    else -> sb.append(c)
                }
            }
            throw IllegalArgumentException("Unterminated JSON string")
        }

        private fun parseNumber(): JsonValue.Num {
            val start = pos
            if (peek() == '-') pos++
            while (pos < s.length && s[pos] in '0'..'9') pos++
            if (peek() == '.') {
                pos++
                while (pos < s.length && s[pos] in '0'..'9') pos++
            }
            if (peek() == 'e' || peek() == 'E') {
                pos++
                if (peek() == '+' || peek() == '-') pos++
                while (pos < s.length && s[pos] in '0'..'9') pos++
            }
            val numStr = s.substring(start, pos)
            return JsonValue.Num(numStr.toDouble())
        }

        private fun parseBoolean(): JsonValue.Bool {
            return if (s.startsWith("true", pos)) {
                pos += 4
                JsonValue.Bool(true)
            } else if (s.startsWith("false", pos)) {
                pos += 5
                JsonValue.Bool(false)
            } else {
                throw IllegalArgumentException("Invalid boolean at pos $pos")
            }
        }

        private fun parseNull(): JsonValue.Null {
            if (s.startsWith("null", pos)) {
                pos += 4
                return JsonValue.Null
            }
            throw IllegalArgumentException("Invalid null at pos $pos")
        }

        private fun skipWhitespace() {
            while (pos < s.length && s[pos] in charArrayOf(' ', '\n', '\r', '\t')) pos++
        }

        private fun peek(): Char = if (pos < s.length) s[pos] else '\u0000'
    }
}
