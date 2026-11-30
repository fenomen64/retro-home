package com.retrohome.launcher

import com.retrohome.launcher.data.GameMeta
import com.retrohome.launcher.data.GameSystem
import com.retrohome.launcher.data.Game
import com.retrohome.launcher.data.LauncherData
import com.retrohome.launcher.data.Thumbnails
import com.retrohome.launcher.data.Wiki
import com.retrohome.launcher.i18n.EN
import com.retrohome.launcher.i18n.RU
import com.retrohome.launcher.ui.console.GamesInfo
import com.retrohome.launcher.ui.console.buildConsoleTabs
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CoverMatchTest {
    /** Настоящий список обложек PS2 из libretro (8,5 тыс. имён). */
    private val ps2: List<String> by lazy {
        javaClass.classLoader!!.getResourceAsStream("ps2_boxarts.txt")!!.bufferedReader().readLines()
    }

    @Test fun exactFileName() {
        assertEquals("God of War II (USA)", Thumbnails.match("God of War II (USA).iso", ps2))
    }

    @Test fun titleWithoutTagsPrefersUsa() {
        assertEquals("God of War II (USA)", Thumbnails.match("God of War II.iso", ps2))
        assertEquals("Shadow of the Colossus (USA)", Thumbnails.match("Shadow of the Colossus.chd", ps2))
    }

    @Test fun abbreviationsMatch() {
        val idx = Thumbnails.Index(ps2)
        // Сокращение из первых букв: GTA = Grand Theft Auto
        assertEquals("Grand Theft Auto - San Andreas (USA) (v1.03)", Thumbnails.match("GTA San Andreas.iso", idx))
        assertEquals("Grand Theft Auto - San Andreas (USA) (v1.03)", Thumbnails.match("GTA San Andreas.iso", idx, "GTA: San Andreas"))
        assertTrue(Thumbnails.match("GTA Vice City.iso", idx)!!.startsWith("Grand Theft Auto - Vice City (USA)"))
        assertTrue(Thumbnails.match("GTA 3.iso", idx)!!.startsWith("Grand Theft Auto III"))
        // Если лучшей картинки нет на сервере — есть запасные варианты той же игры
        val all = Thumbnails.matches("GTA San Andreas.iso", idx)
        assertEquals(3, all.size)
        assertTrue(all.all { it.startsWith("Grand Theft Auto - San Andreas") })
    }

    @Test fun romhackVersionAndPal() {
        val gc = Thumbnails.Index(listOf(
            "Legend of Zelda, The - Ocarina of Time _ Master Quest (Europe) (En,Fr,De)",
            "Legend of Zelda, The - Ocarina of Time _ Master Quest (USA)",
            "Legend of Zelda, The - The Wind Waker (USA)",
        ))
        // Номер версии перевода в конце названия не мешает, PAL = Европа
        assertEquals(
            "Legend of Zelda, The - Ocarina of Time _ Master Quest (Europe) (En,Fr,De)",
            Thumbnails.match("Legend of Zelda - Ocarina of Time (N64) (PAL) (RUS)-(ZELDA64RUS) 2.32.iso", gc),
        )
        assertEquals("Pokemon Odyssey", com.retrohome.launcher.data.TitleParser.full("Pokemon Odyssey v4.1.1 (bag expansion).zip").title)
        assertEquals("Pokemon Odyssey", com.retrohome.launcher.data.TitleParser.full("Pokemon Odyssey 4.1.1.gba").title)
        // Метка (N64) в папке GC — обложку ищем в списке N64: там обычная Ocarina of Time
        val file = "Legend of Zelda - Ocarina of Time (N64) (PAL) (RUS)-(ZELDA64RUS) 2.32.iso"
        assertEquals(GameSystem.N64, Thumbnails.otherSystem(file, GameSystem.GC))
        assertNull(Thumbnails.otherSystem("Zelda (N64).z64", GameSystem.N64))
        assertNull(Thumbnails.otherSystem("Skies of Arcadia Legends (Europe).iso", GameSystem.GC))
        val n64 = Thumbnails.Index(listOf(
            "Legend of Zelda, The - Ocarina of Time (Europe) (En,Fr,De)",
            "Legend of Zelda, The - Ocarina of Time (USA)",
            "Legend of Zelda, The - Ocarina of Time - Master Quest (USA) (GameCube)",
        ))
        assertEquals("Legend of Zelda, The - Ocarina of Time (Europe) (En,Fr,De)", Thumbnails.match(file, n64))
        // Для GameCube у Ocarina of Time есть своя (японская) коробка
        assertEquals("Zelda no Densetsu - Toki no Ocarina GC (Japan)", Thumbnails.portCover(file, GameSystem.GC))
        assertNull(Thumbnails.portCover("Legend of Zelda - Ocarina of Time (Europe).z64", GameSystem.N64))
        // Номер части не трогаем
        assertEquals("Kingdom Hearts HD 2.5 ReMIX", com.retrohome.launcher.data.TitleParser.full("Kingdom Hearts HD 2.5 ReMIX.iso").title)
    }

    @Test fun regionFromFileWins() {
        assertEquals(
            "Shadow of the Colossus (Europe, Australia) (En,Fr,De,Es,It)",
            Thumbnails.match("Shadow of the Colossus (Europe).iso", ps2),
        )
    }

    @Test fun ampersandAndAvoidsDemos() {
        assertEquals("Ratchet _ Clank (USA) (En,Fr,De,Es,It)", Thumbnails.match("Ratchet & Clank (USA).iso", ps2))
        // У Ico есть пробная версия (Taikenban) — её брать не надо
        val ico = Thumbnails.match("Ico.iso", ps2)!!
        assertFalse(ico, ico.contains("Taikenban"))
    }

    @Test fun unknownGameHasNoCover() {
        assertNull(Thumbnails.match("Совсем Неизвестная Игра.iso", ps2))
    }

    @Test fun indexAndUrls() {
        val html = """<tr><td><a href="God%20of%20War%20II%20(USA).png">God of War II (USA).png</a></td></tr>
            <tr><td><a href="Ratchet%20_%20Clank.png">Ratchet _ Clank &amp; Co.png</a></td></tr>"""
        assertEquals(listOf("God of War II (USA)", "Ratchet _ Clank & Co"), Thumbnails.parseIndex(html))
        assertEquals(
            "https://thumbnails.libretro.com/Sony%20-%20PlayStation%202/Named_Boxarts/God%20of%20War%20II%20%28USA%29.png",
            Thumbnails.imageUrl(GameSystem.PS2, "God of War II (USA)"),
        )
        assertNull(Thumbnails.indexUrl(GameSystem.SWITCH))
    }
}

class WikiTest {
    @Test fun parsesApiResponses() {
        val search = """{"batchcomplete":true,"query":{"searchinfo":{"totalhits":3},"search":[
            {"ns":0,"title":"Shadow of the Colossus","pageid":1},{"ns":0,"title":"Ico","pageid":2}]}}"""
        assertEquals(listOf("Shadow of the Colossus", "Ico"), Wiki.parseSearch(search))

        val links = """{"batchcomplete":true,"query":{"pages":[{"pageid":1,"ns":0,"title":"Shadow of the Colossus",
            "langlinks":[{"lang":"ru","title":"Shadow of the Colossus"}]}]}}"""
        assertEquals("Shadow of the Colossus", Wiki.parseLangLink(links))
        assertNull(Wiki.parseLangLink("""{"query":{"pages":[{"pageid":1,"title":"X"}]}}"""))

        val summary = """{"type":"standard","title":"Shadow of the Colossus","description":"2005 video game",
            "extract":"Shadow of the Colossus is an action-adventure game..."}"""
        val s = Wiki.parseSummary(summary)!!
        assertTrue(Wiki.looksLikeGame(s, "en"))
        assertNull(Wiki.parseSummary("""{"type":"disambiguation","title":"Ico","extract":"Ico may refer to"}"""))

        val ru = Wiki.Summary("Shadow of the Colossus", "компьютерная игра 2005 года", "Shadow of the Colossus — компьютерная игра…")
        assertTrue(Wiki.looksLikeGame(ru, "ru"))
        assertFalse(Wiki.looksLikeGame(Wiki.Summary("Colossus", "statue", "A colossus is a statue"), "en"))
    }

    @Test fun picksTheRightArticle() {
        assertEquals(
            listOf("Shadow of the Colossus", "Shadow of the Colossus (2018 video game)"),
            Wiki.rankTitles(listOf("Colossus", "Shadow of the Colossus (2018 video game)", "Shadow of the Colossus"), "Shadow of the Colossus"),
        )
        // «Persona 4» — полное название статьи длиннее, но подходит
        assertEquals("Shin Megami Tensei: Persona 4", Wiki.rankTitles(listOf("Shin Megami Tensei: Persona 4", "Atlus"), "Persona 4").first())
        assertEquals("Pokémon Emerald", Wiki.rankTitles(listOf("Pokémon Emerald"), "Pokemon - Emerald Version").first())
        // Совсем другие статьи не берём
        assertTrue(Wiki.rankTitles(listOf("Sony", "PlayStation 2"), "God of War II").isEmpty())
    }
}

class MetaInTabsTest {
    private val game = Game("g1", "/r/ps2/x.iso", GameSystem.PS2, "Ico", emptyList(), "ps2")

    @Test fun descriptionFollowsLanguageWithFallback() {
        val both = mapOf("g1" to GameMeta(cover = "c.webp", descEn = "EN text", descRu = "RU текст"))
        val ruTab = buildConsoleTabs(emptyList(), LauncherData(), RU, GamesInfo(listOf(game), true, both))[1]
        val e = ruTab.rows[0].entries[0]
        assertEquals("RU текст", e.description)
        assertEquals("c.webp", e.cover)
        assertFalse(e.descFallback)
        assertEquals("EN text", buildConsoleTabs(emptyList(), LauncherData(), EN, GamesInfo(listOf(game), true, both))[1].rows[0].entries[0].description)

        val enOnly = mapOf("g1" to GameMeta(descEn = "EN text"))
        val f = buildConsoleTabs(emptyList(), LauncherData(), RU, GamesInfo(listOf(game), true, enOnly))[1].rows[0].entries[0]
        assertEquals("EN text", f.description)
        assertTrue(f.descFallback)
    }
}


@org.junit.runner.RunWith(org.robolectric.RobolectricTestRunner::class)
class ShortTitleMatchTest {
    @Test fun oneWordTitleDoesNotMatchLongerArticle() {
        // «The Captain» — другая игра, не «Captain Toad: Treasure Tracker»
        assertNull(Wiki.similarity("Captain Toad: Treasure Tracker", "The Captain"))
        assertTrue(Wiki.rankTitles(listOf("Captain Toad: Treasure Tracker", "Captain (video game)"), "The Captain") == listOf("Captain (video game)"))
        assertEquals(0, Wiki.similarity("Captain Toad: Treasure Tracker", "Captain Toad - Treasure Tracker"))
        assertNull(Wiki.similarity("Tetris Effect", "Tetris"))
        assertEquals(0, Wiki.similarity("Doom (1993 video game)", "Doom"))
        // Длинные названия по-прежнему находят статьи с уточнением
        assertEquals(1, Wiki.similarity("Skies of Arcadia Legends", "Skies of Arcadia"))
    }

    @Test fun shortTitles() {
        assertTrue(Wiki.isShortTitle("The Captain"))
        assertTrue(Wiki.isShortTitle("Okami"))
        assertFalse(Wiki.isShortTitle("Captain Toad: Treasure Tracker"))
    }

    @Test fun gameTdbParse() {
        val xml = """<?xml version="1.0" encoding="UTF-8"?><datafile><SwitchTDB version="1" games="2"/>
            <game name="Pokémon Brilliant Diamond (EN,FR)"><id>AX7QA</id><type>Switch</type>
            <locale lang="EN"><title>Pokémon Brilliant Diamond</title><synopsis>x</synopsis></locale>
            <locale lang="FR"><title>Pokémon Diamant Étincelant</title></locale></game>
            <game name="Some Game (JA)"><id>AAAAB</id><locale lang="JA"><title>ゲーム</title></locale></game>
            <game name="The Captain (EN)"><id>A85HA</id><type>eShop</type><locale lang="EN"><title>The Captain</title></locale></game></datafile>"""
        val list = com.retrohome.launcher.data.SwitchDb.parseTdb(xml.byteInputStream())
        assertEquals(listOf("AX7QA" to "Pokémon Brilliant Diamond", "AAAAB" to "Some Game"), list)
    }

    @Test fun oldWrongMatchIsDetected() {
        assertTrue(Wiki.looseOnly("Captain Toad: Treasure Tracker", "The Captain"))
        assertFalse(Wiki.looseOnly("Captain Toad: Treasure Tracker", "Captain Toad: Treasure Tracker"))
        assertFalse(Wiki.looseOnly("Skies of Arcadia Legends", "Skies of Arcadia"))
    }
}
