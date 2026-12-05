package com.retrohome.launcher

import com.retrohome.launcher.data.GameSystem
import com.retrohome.launcher.data.Lang
import com.retrohome.launcher.i18n.EN
import com.retrohome.launcher.i18n.RU
import com.retrohome.launcher.i18n.stringsFor
import org.junit.Assert.assertTrue
import org.junit.Test
import java.lang.reflect.Modifier
import java.util.IdentityHashMap

/** Английский интерфейс не должен показывать ни одной русской буквы. */
class EnglishTextsTest {
    private val cyr = Regex("[А-Яа-яЁёІіЇїЄєҐґ]")

    /** Обходит все поля-строки (и вложенные наборы текстов) и собирает строки с кириллицей. */
    private fun collect(obj: Any?, path: String, out: MutableList<String>, seen: IdentityHashMap<Any, Unit>) {
        when (obj) {
            null -> return
            is String -> if (cyr.containsMatchIn(obj)) out += "$path = \"$obj\""
            is Enum<*>, is Number, is Boolean, is Char -> return
            is Collection<*> -> obj.forEachIndexed { i, v -> collect(v, "$path[$i]", out, seen) }
            is Map<*, *> -> obj.forEach { (k, v) -> collect(k, "$path.key", out, seen); collect(v, "$path[$k]", out, seen) }
            is Array<*> -> obj.forEachIndexed { i, v -> collect(v, "$path[$i]", out, seen) }
            else -> {
                if (!obj.javaClass.name.startsWith("com.retrohome")) return
                if (seen.put(obj, Unit) != null) return
                var c: Class<*>? = obj.javaClass
                while (c != null && c != Any::class.java) {
                    for (f in c.declaredFields) {
                        if (Modifier.isStatic(f.modifiers)) continue
                        f.isAccessible = true
                        collect(f.get(obj), "$path.${f.name}", out, seen)
                    }
                    c = c.superclass
                }
            }
        }
    }

    @Test fun englishStringsHaveNoCyrillic() {
        val bad = mutableListOf<String>()
        collect(EN, "EN", bad, IdentityHashMap())
        assertTrue("Русский текст в английском интерфейсе:\n" + bad.joinToString("\n"), bad.isEmpty())
    }

    @Test fun stringsForEnglishIsEnglish() {
        assertTrue(stringsFor(Lang.EN) === EN)
        assertTrue(stringsFor(Lang.RU) === RU)
    }

    @Test fun firstLaunchLanguageFollowsSystem() {
        assertTrue(Lang.system(java.util.Locale("ru", "RU")) == Lang.RU)
        assertTrue(Lang.system(java.util.Locale.US) == Lang.EN)
        assertTrue(Lang.system(java.util.Locale("de")) == Lang.EN)
    }

    @Test fun updateCheckProblemsAreTranslated() {
        val codes = listOf(com.retrohome.launcher.data.UpdateState.Sign.CORRUPT, com.retrohome.launcher.data.UpdateState.Sign.NOT_NEWER,
            com.retrohome.launcher.data.UpdateState.Sign.MISMATCH, com.retrohome.launcher.data.UpdateState.Sign.OTHER_APP + "com.x")
        codes.forEach { c ->
            val en = EN.ext.upd.signProblem(c); val ru = RU.ext.upd.signProblem(c)
            assertTrue(en, !cyr.containsMatchIn(en) && en != c)
            assertTrue(ru, cyr.containsMatchIn(ru))
        }
    }

    @Test fun consoleTitlesInEnglish() {
        val bad = GameSystem.entries.map { it.title(Lang.EN) }.filter { cyr.containsMatchIn(it) }
        assertTrue("Русские названия консолей: $bad", bad.isEmpty())
    }
}
