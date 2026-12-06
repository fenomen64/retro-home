package com.retrohome.launcher.data

/** Игровые платформы. Короткое имя показывается на вкладках и значках. */
enum class GameSystem(val short: String, val ru: String, val en: String) {
    NES("NES", "NES / Dendy", "NES"),
    SNES("SNES", "Super Nintendo", "Super Nintendo"),
    N64("N64", "Nintendo 64", "Nintendo 64"),
    GC("GC", "GameCube", "GameCube"),
    WII("Wii", "Wii", "Wii"),
    WIIU("Wii U", "Wii U", "Wii U"),
    SWITCH("Switch", "Nintendo Switch", "Nintendo Switch"),
    SWITCH2("Switch 2", "Nintendo Switch 2", "Nintendo Switch 2"),
    VB("VB", "Virtual Boy", "Virtual Boy"),
    GB("GB", "Game Boy", "Game Boy"),
    GBC("GBC", "Game Boy Color", "Game Boy Color"),
    GBA("GBA", "Game Boy Advance", "Game Boy Advance"),
    NDS("NDS", "Nintendo DS", "Nintendo DS"),
    N3DS("3DS", "Nintendo 3DS", "Nintendo 3DS"),
    PS1("PS1", "PlayStation", "PlayStation"),
    PS2("PS2", "PlayStation 2", "PlayStation 2"),
    PS3("PS3", "PlayStation 3", "PlayStation 3"),
    PS4("PS4", "PlayStation 4", "PlayStation 4"),
    PS5("PS5", "PlayStation 5", "PlayStation 5"),
    PSP("PSP", "PlayStation Portable", "PlayStation Portable"),
    VITA("Vita", "PS Vita", "PS Vita"),
    MD("MD", "Sega Mega Drive", "Sega Genesis / Mega Drive"),
    SMS("SMS", "Sega Master System", "Sega Master System"),
    GG("GG", "Sega Game Gear", "Sega Game Gear"),
    SATURN("Saturn", "Sega Saturn", "Sega Saturn"),
    DC("DC", "Dreamcast", "Dreamcast"),
    ARCADE("Arcade", "Аркадные автоматы", "Arcade"),
    PCE("PCE", "PC Engine", "PC Engine / TurboGrafx-16"),
    SEGACD("Sega CD", "Sega Mega-CD", "Sega CD / Mega-CD"),
    S32X("32X", "Sega 32X", "Sega 32X"),
    XBOX("Xbox", "Xbox", "Xbox"),
    XBOX360("X360", "Xbox 360", "Xbox 360"),
    A2600("2600", "Atari 2600", "Atari 2600"),
    A7800("7800", "Atari 7800", "Atari 7800"),
    LYNX("Lynx", "Atari Lynx", "Atari Lynx"),
    NGP("NGP", "Neo Geo Pocket", "Neo Geo Pocket"),
    WS("WS", "WonderSwan", "WonderSwan"),
    MSX("MSX", "MSX", "MSX"),
    DOS("DOS", "Игры для DOS", "DOS games"),
    PC("PC", "Игры для ПК", "PC games"),
    JOIPLAY("JoiPlay", "RPG Maker / Ren'Py", "RPG Maker / Ren'Py"),
    SCUMMVM("ScummVM", "Квесты ScummVM", "ScummVM adventures");

    fun title(lang: Lang) = if (lang == Lang.RU) ru else en
}

/**
 * Описание известного эмулятора.
 * Распознаём по началу имени пакета или по словам в названии/пакете (это ловит форки).
 */
data class EmulatorDef(
    val id: String,
    val name: String,
    val systems: List<GameSystem>,
    val packagePrefixes: List<String> = emptyList(),
    val keywords: List<String> = emptyList(),
    /** Эмулятор многих систем (RetroArch, Lemuroid). */
    val multi: Boolean = false,
)

object Emulators {
    private val retro = listOf(
        GameSystem.NES, GameSystem.SNES, GameSystem.N64, GameSystem.GB, GameSystem.GBC, GameSystem.GBA,
        GameSystem.NDS, GameSystem.PS1, GameSystem.PSP, GameSystem.MD, GameSystem.SMS, GameSystem.GG,
        GameSystem.SATURN, GameSystem.DC, GameSystem.ARCADE, GameSystem.PCE,
        GameSystem.SEGACD, GameSystem.S32X, GameSystem.VB, GameSystem.A2600, GameSystem.A7800, GameSystem.LYNX,
        GameSystem.NGP, GameSystem.WS, GameSystem.MSX, GameSystem.DOS,
    )

    val all: List<EmulatorDef> = listOf(
        EmulatorDef("retroarch", "RetroArch", retro, listOf("com.retroarch"), listOf("retroarch"), multi = true),
        EmulatorDef(
            "lemuroid", "Lemuroid", Lemuroid.systems,
            listOf(Lemuroid.PACKAGE_PREFIX), listOf("lemuroid"), multi = true,
        ),
        EmulatorDef("ppsspp", "PPSSPP", listOf(GameSystem.PSP), listOf("org.ppsspp."), listOf("ppsspp")),
        EmulatorDef("armsx2", "ARMSX2", listOf(GameSystem.PS2), listOf("com.armsx2"), listOf("armsx2")),
        EmulatorDef(
            "sx2", "NetherSX2 / AetherSX2", listOf(GameSystem.PS2),
            listOf("xyz.aethersx2", "net.pcsx2"), listOf("nethersx2", "aethersx2", "pcsx2", "sx2"),
        ),
        EmulatorDef("damonps2", "DamonPS2", listOf(GameSystem.PS2), listOf("com.damonplay.damonps2"), listOf("damonps2")),
        EmulatorDef("play", "Play!", listOf(GameSystem.PS2), listOf("com.virtualapplications.play"), emptyList()),
        EmulatorDef("duckstation", "DuckStation", listOf(GameSystem.PS1), listOf("com.github.stenzek.duckstation"), listOf("duckstation")),
        EmulatorDef("epsxe", "ePSXe", listOf(GameSystem.PS1), listOf("com.epsxe."), listOf("epsxe")),
        EmulatorDef("fpse", "FPse", listOf(GameSystem.PS1), listOf("com.emulator.fpse"), listOf("fpse")),
        EmulatorDef("melonds", "melonDS", listOf(GameSystem.NDS), listOf("me.magnum.melonds"), listOf("melonds")),
        EmulatorDef("drastic", "DraStic", listOf(GameSystem.NDS), listOf("com.dsemu.drastic"), listOf("drastic")),
        EmulatorDef(
            "citra", "Citra / Azahar", listOf(GameSystem.N3DS),
            listOf(
                "org.citra.", "io.github.lime3ds", "io.github.borked3ds", "org.azahar", "io.github.mandarine3ds",
                "io.github.azaharplus", "org.gamerytb.lemonade",
            ),
            listOf("citra", "lime3ds", "azahar", "azaharplus", "mandarine", "borked3ds"),
        ),
        EmulatorDef("panda3ds", "Panda3DS", listOf(GameSystem.N3DS), listOf("com.panda3ds."), listOf("panda3ds", "pandroid")),
        EmulatorDef(
            "switch", "Eden / Yuzu", listOf(GameSystem.SWITCH),
            listOf("dev.eden.", "dev.legacy.eden", "org.yuzu.", "org.suyu.", "org.sudachi.", "org.citron.", "emu.skyline"),
            listOf("eden_emu", "eden emulator", "yuzu", "suyu", "sudachi", "citron", "strato", "skyline", "torzu"),
        ),
        // Форки Ryujinx (Kenji-NX и др.)
        EmulatorDef("kenjinx", "Kenji-NX / Ryujinx", listOf(GameSystem.SWITCH), listOf("org.kenjinx.", "org.ryujinx."), listOf("kenjinx", "kenji-nx", "ryujinx")),
        EmulatorDef("dolphin", "Dolphin", listOf(GameSystem.GC, GameSystem.WII), listOf("org.dolphinemu."), listOf("dolphin")),
        EmulatorDef("cemu", "Cemu", listOf(GameSystem.WIIU), listOf("info.cemu."), listOf("cemu")),
        EmulatorDef("vita3k", "Vita3K", listOf(GameSystem.VITA), listOf("org.vita3k.", "org.vita3kplus."), listOf("vita3k")),
        EmulatorDef("emucorev", "EmuCoreV", listOf(GameSystem.VITA), listOf("com.sbro.emucorev"), listOf("emucorev")),
        EmulatorDef("ps3", "aPS3e / RPCSX", listOf(GameSystem.PS3), listOf("aenu.aps3e"), listOf("aps3e", "rpcsx", "rpcs3", "armsx3")),
        // Оригинальный Xbox: hakuX (пакет com.rfandango.haku_x, у отладочной сборки «.debug»), X1 BOX и xemu
        EmulatorDef(
            "hakux", "hakuX", listOf(GameSystem.XBOX), listOf("com.rfandango.haku_x"),
            listOf("hakux", "haku_x", "haku x"),
        ),
        EmulatorDef("xemu", "X1 BOX / xemu", listOf(GameSystem.XBOX), emptyList(), listOf("x1 box", "x1box", "xemu")),
        EmulatorDef(
            "xbox360", "aX360e / XenDroid", listOf(GameSystem.XBOX360), listOf("aenu.ax360e"),
            listOf("ax360e", "xendroid", "xenia", "x360 mobile"),
        ),
        // PS4: Bachata S4 (на ядре shadPS4); PS5: первые опыты
        EmulatorDef("ps4", "Bachata S4 / shadPS4", listOf(GameSystem.PS4), emptyList(), listOf("bachata", "shadps4", "fpps4")),
        EmulatorDef("ps5", "PS5", listOf(GameSystem.PS5), emptyList(), listOf("capyps5", "sharpemu")),
        EmulatorDef("flycast", "Flycast", listOf(GameSystem.DC), listOf("com.flycast."), listOf("flycast")),
        EmulatorDef("redream", "Redream", listOf(GameSystem.DC), listOf("io.recompiled.redream"), listOf("redream")),
        EmulatorDef("reicast", "Reicast", listOf(GameSystem.DC), listOf("com.reicast."), listOf("reicast")),
        EmulatorDef("mupen", "Mupen64Plus", listOf(GameSystem.N64), listOf("org.mupen64plusae"), listOf("mupen64")),
        EmulatorDef("yaba", "Yaba Sanshiro", listOf(GameSystem.SATURN), listOf("org.devmiyax."), listOf("yaba")),
        EmulatorDef("myboy", "My Boy!", listOf(GameSystem.GBA), listOf("com.fastemulator.gba"), emptyList()),
        EmulatorDef("myoldboy", "My OldBoy!", listOf(GameSystem.GB, GameSystem.GBC), listOf("com.fastemulator.gbc"), emptyList()),
        EmulatorDef("pizzaboygba", "Pizza Boy GBA", listOf(GameSystem.GBA), listOf("it.dbtecno.pizzaboygba"), listOf("pizza boy gba")),
        EmulatorDef("pizzaboy", "Pizza Boy GBC", listOf(GameSystem.GB, GameSystem.GBC), listOf("it.dbtecno.pizzaboy"), emptyList()),
        EmulatorDef(
            "pc", "GameNative / Winlator", listOf(GameSystem.PC),
            listOf("com.winlator", "app.gamenative", "com.xiaoji.egggame"),
            listOf("gamenative", "winlator", "gamehub", "mobox"),
        ),
        // Эмуляторы Explusalpha (Robert Broglia): в названиях нет слов вроде «Mega Drive», поэтому — по пакету
        EmulatorDef(
            "mdemu", "MD.emu", listOf(GameSystem.MD, GameSystem.SMS, GameSystem.GG, GameSystem.SEGACD, GameSystem.S32X),
            listOf("com.explusalpha.mdemu"), listOf("md.emu"),
        ),
        EmulatorDef("nesemu", "NES.emu", listOf(GameSystem.NES), listOf("com.explusalpha.nesemu"), listOf("nes.emu")),
        EmulatorDef("snes9xplus", "Snes9x EX+", listOf(GameSystem.SNES), listOf("com.explusalpha.snes9x"), listOf("snes9x ex")),
        EmulatorDef("gbaemu", "GBA.emu", listOf(GameSystem.GBA), listOf("com.explusalpha.gbaemu"), listOf("gba.emu")),
        EmulatorDef("gbcemu", "GBC.emu", listOf(GameSystem.GB, GameSystem.GBC), listOf("com.explusalpha.gbcemu"), listOf("gbc.emu")),
        EmulatorDef("pceemu", "PCE.emu", listOf(GameSystem.PCE), listOf("com.explusalpha.pceemu"), listOf("pce.emu")),
        EmulatorDef("neoemu", "NEO.emu", listOf(GameSystem.ARCADE), listOf("com.explusalpha.neoemu"), listOf("neo.emu")),
        EmulatorDef("saturnemu", "Saturn.emu", listOf(GameSystem.SATURN), listOf("com.explusalpha.saturnemu"), listOf("saturn.emu")),
        EmulatorDef("a2600emu", "2600.emu", listOf(GameSystem.A2600), listOf("com.explusalpha.a2600emu"), listOf("2600.emu")),
        EmulatorDef("lynxemu", "Lynx.emu", listOf(GameSystem.LYNX), listOf("com.explusalpha.lynxemu"), listOf("lynx.emu")),
        EmulatorDef("ngpemu", "NGP.emu", listOf(GameSystem.NGP), listOf("com.explusalpha.ngpemu"), listOf("ngp.emu")),
        EmulatorDef("swanemu", "Swan.emu", listOf(GameSystem.WS), listOf("com.explusalpha.swanemu"), listOf("swan.emu")),
        EmulatorDef("msxemu", "MSX.emu", listOf(GameSystem.MSX), listOf("com.explusalpha.msxemu"), listOf("msx.emu")),
        EmulatorDef("fmsx", "fMSX", listOf(GameSystem.MSX), listOf("com.fms.fmsx"), listOf("fmsx")),
        EmulatorDef(
            "dosbox", "DOSBox", listOf(GameSystem.DOS),
            listOf("bruenor.magicbox", "com.fishstix.dosbox", "com.dosbox"), listOf("dosbox", "magic dosbox"),
        ),
        // Многосистемный: PS1, N64, GBA, GB/GBC, NES, SNES, Mega Drive
        EmulatorDef(
            "classicboy", "ClassicBoy",
            listOf(GameSystem.PS1, GameSystem.N64, GameSystem.GBA, GameSystem.GB, GameSystem.GBC, GameSystem.NES, GameSystem.SNES, GameSystem.MD),
            listOf("com.portableandroid.classicboy"), listOf("classicboy"), multi = true,
        ),
        EmulatorDef("joiplay", "JoiPlay", listOf(GameSystem.JOIPLAY), listOf("cyou.joiplay."), listOf("joiplay")),
        EmulatorDef("mame", "MAME4droid", listOf(GameSystem.ARCADE), listOf("com.seleuco.mame4"), listOf("mame4droid")),
        EmulatorDef("scummvm", "ScummVM", listOf(GameSystem.SCUMMVM), listOf("org.scummvm."), listOf("scummvm")),
    )

    /** id эмуляторов, опознанных по названию (нет в списке известных). */
    const val AUTO_PREFIX = "auto:"

    /**
     * Слова в названии или пакете, по которым понятно, для какой консоли эмулятор.
     * Порядок важен: сначала более точные («Wii U» раньше «Wii», «PS2» раньше «PS1»).
     */
    private val systemWords: List<Pair<GameSystem, List<String>>> = listOf(
        GameSystem.PS2 to listOf("ps2", "pcsx2", "sx2", "playstation 2", "playstation2"),
        GameSystem.PS3 to listOf("ps3", "rpcs3", "playstation 3"),
        GameSystem.PS4 to listOf("ps4", "shadps4", "playstation 4"),
        GameSystem.PS5 to listOf("ps5", "playstation 5"),
        GameSystem.XBOX360 to listOf("xbox 360", "xbox360", "x360", "xenia"),
        GameSystem.XBOX to listOf("xbox", "xemu", "original xbox"),
        GameSystem.VITA to listOf("vita", "psvita", "ps vita"),
        GameSystem.PSP to listOf("psp", "playstation portable"),
        GameSystem.PS1 to listOf("ps1", "psx", "psone", "playstation 1"),
        GameSystem.WIIU to listOf("wii u", "wiiu"),
        GameSystem.WII to listOf("wii"),
        GameSystem.GC to listOf("gamecube", "game cube"),
        GameSystem.SWITCH2 to listOf("switch 2", "switch2", "nintendo switch 2", "ns2"),
        GameSystem.SWITCH to listOf("switch", "nintendo switch"),
        GameSystem.VB to listOf("virtual boy", "virtualboy"),
        GameSystem.N3DS to listOf("3ds", "nintendo 3ds"),
        GameSystem.NDS to listOf("nds", "nintendo ds"),
        GameSystem.N64 to listOf("n64", "nintendo 64"),
        GameSystem.GBA to listOf("gba", "game boy advance", "gameboy advance"),
        GameSystem.GBC to listOf("gbc", "game boy color", "gameboy color"),
        GameSystem.GB to listOf("game boy", "gameboy"),
        GameSystem.SNES to listOf("snes", "super nintendo", "super famicom"),
        GameSystem.NES to listOf("nes", "famicom", "dendy"),
        GameSystem.SEGACD to listOf("sega cd", "segacd", "mega cd", "mega-cd", "megacd"),
        GameSystem.S32X to listOf("32x"),
        GameSystem.MD to listOf("genesis", "mega drive", "megadrive"),
        GameSystem.SMS to listOf("master system"),
        GameSystem.GG to listOf("game gear", "gamegear"),
        GameSystem.SATURN to listOf("saturn"),
        GameSystem.DC to listOf("dreamcast"),
        GameSystem.PCE to listOf("pc engine", "pcengine", "turbografx"),
        GameSystem.A2600 to listOf("atari 2600", "atari2600", "a2600"),
        GameSystem.A7800 to listOf("atari 7800", "atari7800", "a7800"),
        GameSystem.LYNX to listOf("atari lynx", "lynx"),
        GameSystem.NGP to listOf("neo geo pocket", "neogeo pocket", "ngp", "ngpc"),
        GameSystem.WS to listOf("wonderswan", "wonder swan"),
        GameSystem.MSX to listOf("msx"),
        GameSystem.DOS to listOf("dosbox", "ms-dos", "msdos"),
        GameSystem.ARCADE to listOf("mame", "arcade"),
    )

    /** Приложения самих Microsoft, Sony, Nintendo (Xbox, Remote Play…) — не эмуляторы, хоть в названии и есть «Xbox», «PS5». */
    private val vendorPrefixes = listOf("com.microsoft.", "com.playstation.", "com.scee.", "com.sony.", "com.nintendo.")

    /** Для каких консолей эмулятор — по словам в названии и пакете (пусто — непонятно). */
    fun guessSystems(packageName: String, label: String): List<GameSystem> {
        // «ps2emu» → «ps2 emu»: приставка «emu» часто приклеена к названию консоли
        val text = "${packageName.lowercase().replace('.', ' ').replace('_', ' ')} ${label.lowercase()}".replace("emu", " emu")
        // Сначала точные слова («Wii U», «Xbox 360», «Switch 2», «Game Boy Advance»), найденное вычёркиваем —
        // чтобы «Wii» не нашлось внутри «Wii U», а «Xbox» — внутри «Xbox 360»
        var rest = text
        val found = ArrayList<GameSystem>()
        for ((system, words) in systemWords) {
            if (words.none { keywordHit(rest, it) }) continue
            found += system
            for (w in words) rest = blank(rest, w)
        }
        return found
    }

    /**
     * Эмулятор, которого нет в списке известных: консоль понятна по названию, и приложение
     * умеет открывать файлы (opensFiles) — значит, это не просто игра с похожим названием.
     */
    fun guess(packageName: String, label: String, opensFiles: Boolean): EmulatorDef? {
        if (!opensFiles) return null
        if (vendorPrefixes.any { packageName.lowercase().startsWith(it) }) return null
        val systems = guessSystems(packageName, label).takeIf { it.isNotEmpty() } ?: return null
        return EmulatorDef(AUTO_PREFIX + packageName, label, systems, listOf(packageName), multi = systems.size > 3)
    }

    /** Подобрать эмулятор по пакету и названию приложения. */
    fun match(packageName: String, label: String): EmulatorDef? {
        val pkg = packageName.lowercase()
        all.firstOrNull { def -> def.packagePrefixes.any { pkg.startsWith(it) } }?.let { return it }
        val text = "$pkg ${label.lowercase()}"
        return all.firstOrNull { def -> def.keywords.any { keywordHit(text, it) } }
    }

    /** Убрать из текста все отдельно стоящие вхождения слова. */
    private fun blank(text: String, keyword: String): String {
        var out = text
        var from = 0
        while (true) {
            val i = out.indexOf(keyword, from)
            if (i < 0) return out
            val before = if (i == 0) ' ' else out[i - 1]
            val afterIdx = i + keyword.length
            val after = if (afterIdx >= out.length) ' ' else out[afterIdx]
            if (!before.isLetterOrDigit() && !after.isLetter()) out = out.replaceRange(i, afterIdx, " ".repeat(keyword.length))
            from = i + 1
        }
    }

    /** Слово должно стоять отдельно, чтобы «eden» не ловился внутри других слов. */
    private fun keywordHit(text: String, keyword: String): Boolean {
        var from = 0
        while (true) {
            val i = text.indexOf(keyword, from)
            if (i < 0) return false
            val before = if (i == 0) ' ' else text[i - 1]
            val afterIdx = i + keyword.length
            val after = if (afterIdx >= text.length) ' ' else text[afterIdx]
            if (!before.isLetterOrDigit() && !after.isLetter()) return true
            from = i + 1
        }
    }
}
