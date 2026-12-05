package com.retrohome.launcher

import com.retrohome.launcher.data.UpdateCheck
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Проверка обновлений без траты лимита GitHub API (60 запросов в час без входа). */
class UpdateLimitTest {
    @Test fun tagFromRedirect() {
        assertEquals("0.61", UpdateCheck.tagFromLocation("https://github.com/fenomen64/retro-home/releases/tag/v0.61"))
        assertEquals("0.38.1", UpdateCheck.tagFromLocation("https://github.com/fenomen64/retro-home/releases/tag/v0.38.1?x=1"))
        // Выпусков нет — GitHub ведёт на общий список
        assertNull(UpdateCheck.tagFromLocation("https://github.com/fenomen64/retro-home/releases"))
        assertNull(UpdateCheck.tagFromLocation(null))
    }

    @Test fun waitUntilLimitReset() {
        val now = 1_000_000_000_000L
        assertEquals(now + 600_000, UpdateCheck.limitedUntil(now, ((now + 600_000) / 1000).toString(), null))
        assertEquals(now + 120_000, UpdateCheck.limitedUntil(now, null, "120"))
        // Без заголовков — час; странное время сброса в прошлом — тоже час
        assertEquals(now + 3_600_000, UpdateCheck.limitedUntil(now, null, null))
        assertEquals(now + 3_600_000, UpdateCheck.limitedUntil(now, "5", null))
    }

    @Test fun bareReleaseLinksToApk() {
        val r = UpdateCheck.bareRelease("0.61")
        assertEquals("https://github.com/fenomen64/retro-home/releases/download/v0.61/RetroHome-0.61.apk", r.apkUrl)
        assertEquals(listOf("0.61" to ""), r.changes)
    }

    @Test fun autoCheckIsRare() {
        // Каждые 15 минут — 4 запроса к сайту в час, к API — только когда вышла новая версия
        assertEquals(15 * 60_000L, UpdateCheck.INTERVAL_MS)
    }
}
