package com.retrohome.launcher

import android.app.Application
import android.content.Intent
import android.net.Uri
import com.retrohome.launcher.data.Emulators
import com.retrohome.launcher.data.FolderNames
import com.retrohome.launcher.data.GameFiles
import com.retrohome.launcher.data.GameSystem
import com.retrohome.launcher.data.LaunchContext
import com.retrohome.launcher.data.Launchers
import com.retrohome.launcher.data.Thumbnails
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Xbox (hakuX), Xbox 360, PS4/PS5, Switch 2 и старые консоли: эмуляторы узнаются, папки и файлы игр находятся. */
class AllConsolesEmulatorsTest {
    @Test fun hakuXIsAnXboxEmulator() {
        val def = Emulators.match("com.rfandango.haku_x", "hakuX")!!
        assertEquals("hakux", def.id)
        assertEquals(listOf(GameSystem.XBOX), def.systems)
        // Отладочная сборка — другой пакет
        assertEquals("hakux", Emulators.match("com.rfandango.haku_x.debug", "hakuX Debug")!!.id)
        assertEquals(listOf("hakux"), Launchers.available(GameSystem.XBOX, setOf("com.rfandango.haku_x")).map { it.id })
        assertTrue(Launchers.knows("com.rfandango.haku_x"))
    }

    @Test fun modernConsoleEmulatorsAreRecognized() {
        fun sys(pkg: String, label: String) = Emulators.match(pkg, label)?.systems
        assertEquals(listOf(GameSystem.XBOX), sys("com.example.x1box", "X1 BOX"))
        assertEquals(listOf(GameSystem.XBOX360), sys("aenu.ax360e", "aX360e"))
        assertEquals(listOf(GameSystem.XBOX360), sys("aenu.ax360e.free", "aX360e Free"))
        assertEquals(listOf(GameSystem.XBOX360), sys("com.rfandango.xendroid", "XenDroid"))
        assertEquals(listOf(GameSystem.PS3), sys("aenu.aps3e", "aPS3e"))
        assertEquals(listOf(GameSystem.PS4), sys("com.example.bachata", "Bachata S4"))
        assertEquals(listOf(GameSystem.SWITCH), sys("org.kenjinx.android", "Kenji-NX"))
        assertEquals(listOf(GameSystem.N3DS), sys("io.github.azaharplus.android", "Azahar Plus"))
        assertEquals(listOf(GameSystem.PS2), sys("com.virtualapplications.play", "Play!"))
    }

    @Test fun retroEmulatorsAreRecognized() {
        fun sys(pkg: String, label: String) = Emulators.match(pkg, label)?.systems
        assertEquals(listOf(GameSystem.A2600), sys("com.explusalpha.A2600Emu", "2600.emu"))
        assertEquals(listOf(GameSystem.LYNX), sys("com.explusalpha.LynxEmu", "Lynx.emu"))
        assertEquals(listOf(GameSystem.NGP), sys("com.explusalpha.NgpEmu", "NGP.emu"))
        assertEquals(listOf(GameSystem.WS), sys("com.explusalpha.SwanEmu", "Swan.emu"))
        assertEquals(listOf(GameSystem.MSX), sys("com.explusalpha.MsxEmu", "MSX.emu"))
        assertEquals(listOf(GameSystem.DOS), sys("bruenor.magicbox", "Magic DosBox"))
        assertTrue(GameSystem.SEGACD in sys("com.explusalpha.MdEmu", "MD.emu")!!)
        assertEquals(GameSystem.A2600, Launchers.choose(GameSystem.A2600, setOf("com.explusalpha.A2600Emu"), null)!!.systems.single())
        // RetroArch умеет и старые консоли
        assertTrue(Launchers.available(GameSystem.LYNX, setOf("com.retroarch.aarch64")).any { it.id == "retroarch" })
    }

    @Test fun unknownEmulatorsGuessedByName() {
        fun g(pkg: String, label: String) = Emulators.guessSystems(pkg, label)
        assertEquals(listOf(GameSystem.XBOX), g("org.someone.emu", "Original Xbox Emulator"))
        assertEquals(listOf(GameSystem.XBOX360), g("org.someone.emu", "Xbox 360 Emulator"))
        assertEquals(listOf(GameSystem.PS4), g("com.dev.ps4emu", "Some Emu"))
        assertEquals(listOf(GameSystem.PS5), g("com.dev.app", "PS5 Emulator"))
        assertEquals(listOf(GameSystem.SWITCH2), g("com.dev.app", "Switch 2 Emulator"))
        assertEquals(listOf(GameSystem.SWITCH), g("com.dev.app", "Switch Emulator"))
        assertEquals(listOf(GameSystem.WIIU), g("com.foo.wiiuemu", "Wii U Emulator"))
        assertEquals(listOf(GameSystem.WII, GameSystem.GC), g("com.foo.app", "Wii and GameCube"))
        assertEquals(listOf(GameSystem.SEGACD), g("com.foo.app", "Sega CD Emulator"))
        assertEquals(listOf(GameSystem.NGP), g("com.foo.app", "Neo Geo Pocket Emu"))
        // Приложения Microsoft и Sony — не эмуляторы
        assertNull(Emulators.guess("com.microsoft.xboxone.smartglass", "Xbox", opensFiles = true))
        assertNull(Emulators.guess("com.playstation.remoteplay", "PS Remote Play PS5", opensFiles = true))
        assertNotNull(Emulators.guess("org.someone.emu", "Original Xbox Emulator", opensFiles = true))
    }

    @Test fun foldersAndFiles() {
        assertEquals(GameSystem.XBOX, FolderNames.systemFor("xbox"))
        assertEquals(GameSystem.XBOX360, FolderNames.systemFor("Xbox 360"))
        assertEquals(GameSystem.PS4, FolderNames.systemFor("ps4"))
        assertEquals(GameSystem.PS5, FolderNames.systemFor("PlayStation 5"))
        assertEquals(GameSystem.SWITCH2, FolderNames.systemFor("switch2"))
        assertEquals(GameSystem.SEGACD, FolderNames.systemFor("segacd"))
        assertEquals(GameSystem.A2600, FolderNames.systemFor("atari2600"))
        assertEquals(GameSystem.WS, FolderNames.systemFor("wonderswancolor"))
        assertEquals(GameSystem.DOS, FolderNames.systemFor("dos"))
        assertTrue(GameFiles.accepts(GameSystem.XBOX, "Halo.xiso.iso"))
        assertTrue(GameFiles.accepts(GameSystem.XBOX, "Halo.xiso"))
        assertTrue(GameFiles.accepts(GameSystem.A2600, "Pitfall.a26"))
        // Каждая консоль с папкой имеет список файлов игр
        val noFiles = GameSystem.entries.filter { it !in GameFiles.extensions && it != GameSystem.PC && it != GameSystem.JOIPLAY }
        assertTrue("нет расширений: $noFiles", noFiles.isEmpty())
    }

    @Test fun coversRepoForXbox() {
        assertEquals("Microsoft_-_Xbox", Thumbnails.mirrorRepo(GameSystem.XBOX))
        assertEquals("Microsoft_-_Xbox_360", Thumbnails.mirrorRepo(GameSystem.XBOX360))
    }
}

@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class, sdk = [35])
class AllConsolesIntentTest {
    private val uri = Uri.parse("content://com.android.externalstorage.documents/tree/primary%3AROMs/document/primary%3AROMs%2Fxbox%2FHalo.iso")

    @Test fun hakuXOpensTheGameFile() {
        val r = Launchers.byId("hakux")!!
        val i = r.build(LaunchContext("com.rfandango.haku_x", r.activities.first(), uri, "/storage/emulated/0/ROMs/xbox/Halo.iso", GameSystem.XBOX))
        assertEquals("com.rfandango.haku_x", i.component!!.packageName)
        assertEquals("com.rfandango.haku_x.LauncherActivity", i.component!!.className)
        assertEquals(Intent.ACTION_VIEW, i.action)
        assertEquals(uri, i.data)
        assertTrue(i.flags and Intent.FLAG_GRANT_READ_URI_PERMISSION != 0)
    }

    @Test fun emulatorWithoutFileOpeningIsOpenedItself() {
        val r = Launchers.openApp("com.example.bachata", "Bachata S4", setOf(GameSystem.PS4), "com.example.Main")
        val i = r.build(LaunchContext("com.example.bachata", "com.example.Main", uri, "/x", GameSystem.PS4))
        assertEquals(Intent.ACTION_MAIN, i.action)
        assertEquals("com.example.Main", i.component!!.className)
        assertNull(i.data)
    }
}
