# Retro Home

**Лаунчер для ретро-приставок на Android: в горизонтальном положении — консоль, в вертикальном — обычный телефон.**

Создан для Retroid Pocket G2, но работает на любом Android-устройстве с Android 10 и новее: на других ретро-консолях (AYN Odin, Anbernic, Retroid Pocket 4/5/Mini…), планшетах и телефонах с геймпадом.

[English below](#english)

<p align="center">
  <img src="docs/screenshots/home.png" width="49%" alt="Главная вкладка консольного режима">
  <img src="docs/screenshots/game-page.png" width="49%" alt="Страница игры">
</p>
<p align="center">
  <img src="docs/screenshots/achievements.png" width="49%" alt="Достижения RetroAchievements">
  <img src="docs/screenshots/console-tab.png" width="49%" alt="Вкладка консоли">
</p>

> Снимки сделаны автоматическими тестами, поэтому вместо настоящих обложек — цветные заглушки.

## Возможности

### Консольный режим (горизонтально)
- **Вкладки по консолям:** лаунчер сам находит игры в папке ROMs и раскладывает их по системам: PS1, PS2, PSP, GameCube, Wii, Switch, 3DS, DS, GBA, SNES, N64, Mega Drive, Dreamcast и другие.
- **Запуск в нужном эмуляторе одной кнопкой.** Лаунчер распознаёт RetroArch, DuckStation, ARMSX2, NetherSX2/AetherSX2, PPSSPP, Dolphin, Citra/Azahar, Eden/Yuzu, melonDS, DraStic, Flycast, Redream, Mupen64Plus, Lemuroid, MD.emu и другие эмуляторы Explusalpha, My Boy!, Pizza Boy, Vita3K, ScummVM, JoiPlay, MAME4droid и другие. Эмуляторы, которых нет в списке, подхватываются автоматически: лаунчер определяет консоль по названию и запускает игры в них напрямую. Для каждой консоли эмулятор можно выбрать вручную.
- **Обложки и снимки из игр** из открытой базы libretro-thumbnails. Для Switch — свои обложки.
- **Описания, жанр, разработчик и год** из Википедии и Викиданных на русском и английском. Лаунчер учитывает консоль, поэтому ремейк не попадёт вместо оригинала.
- **Страница игры:** описание, факты, время в игре, выбор диска для многодисковых игр.
- **Достижения [RetroAchievements](https://retroachievements.org):** прогресс в процентах и полный список, с фильтром «ещё не открытые». Картриджные игры опознаются по отпечатку файла, как это делает сам эмулятор.
- **Учёт времени в играх.** С доступом к статистике использования Android считается точно, даже если вернуться в игру из списка открытых приложений.
- **Главная вкладка:** последняя игра и избранное со всей информацией об игре.
- **Управление кнопками и касанием:** значки кнопок в стиле консоли (✕○□△ для PlayStation, цветные A/B/X/Y для Nintendo), вибрация, звуки интерфейса и фоновая музыка (все звуки синтезированы с нуля, см. `tools/synth.py`).
- **Оформление:** 4 темы (ночь, OLED-чёрная, графит, светлая), 8 цветов выделения, вкладки окрашиваются в цвет консоли; порядок и скрытие вкладок.

### Телефонный режим (вертикально)
- Рабочий стол с папками, док, список всех приложений с поиском.
- Виджеты Android с перетаскиванием и изменением размера.
- Жесты: свайп вниз — уведомления, вверх — все приложения.
- Наборы значков (формат Nova/ADW) с возможностью вернуть обычные значки.

## Установка

1. Скачайте `RetroHome-*.apk` из раздела [Releases](../../releases) и установите (может понадобиться разрешить установку из неизвестных источников).
2. Нажмите кнопку «Домой» и выберите **Retro Home** как приложение по умолчанию. Если хотите оставить свой лаунчер — просто открывайте Retro Home значком из списка приложений: он запустится как обычное приложение в консольном режиме.
3. В консольном режиме: **START → Папка ROMs**, выберите папку с играми (вложенные папки вида `psx`, `ps2`, `gba`… распознаются автоматически).
4. Дальше обновлять вручную не нужно: лаунчер раз в пару минут проверяет GitHub и присылает уведомление и сообщает о новой версии. **Настройки → Обновление** (или первый пункт меню START) → «Скачать и установить» — файл скачается, лаунчер сверит подпись, и Android попросит подтвердить установку. Первый раз Android попросит разрешить Retro Home устанавливать приложения.

Особые случаи:
- **PS Vita (Vita3K, EmuCoreV):** игры запускаются по номеру вида `PCSE00120`. Подойдут заглушки ES-DE — файлы `.psvita` с номером внутри — или номер в имени файла: `Игра [PCSE00120].vpk`.
- **Lemuroid** открывает игры только из своей библиотеки. Чтобы запускать игру сразу, создайте в Lemuroid её ярлык (удерживайте игру → «Создать ярлык»), когда Retro Home — главный экран.

Необязательные настройки (**START → Настройки**):
- **RetroAchievements.** Логин и ключ Web API с сайта (раздел Settings → Keys) для показа достижений.
- **Доступ к истории использования** — для точного учёта времени в играх.

## Retro Home Pro

Всё, что описано выше, бесплатно. По подписке [Retro Home Pro на Patreon](https://www.patreon.com/cw/Retro_Home) включаются:
- **3D-комната** вместо рядов игр в консольном режиме: полки с консолями, коробки ваших игр, погода и время суток за окном;
- **подсветка стиков** цветом того, что на экране (на приставках с подсветкой стиков: Retroid Pocket и похожие);
- **режим игры**: на время игры приставка работает на максимум, фоновые приложения закрываются;
- **HUD** — панель поверх игр: яркость, громкость, вентилятор, музыка, своя кнопка, счётчик FPS и температуры, 15 видов панели.

Новым подписчикам — 7 дней бесплатно. Вход — в лаунчере: **Настройки → Retro Home Pro → Войти через Patreon** (QR-код для телефона). Пароль вводится только на сайте Patreon. Одна подписка работает на 3 устройствах.

## Конфиденциальность

Лаунчер не отправляет данные о вас. Единственная статистика — анонимная: раз в неделю и после обновления лаунчер сообщает автору фирму и модель устройства, число экранов и их размеры, версии Android и лаунчера, язык и есть ли Pro. Без имени, почты, списка игр и номера устройства (вместо него — случайная метка, созданная при установке). Выключается: Настройки → Данные и сеть → «Анонимная статистика». Остальные запросы идут только туда, откуда берутся обложки, описания и достижения, и на GitHub за обновлениями:

| Куда | Зачем |
|---|---|
| thumbnails.libretro.com | обложки и снимки из игр |
| wikipedia.org, wikidata.org | описания и факты |
| raw.githubusercontent.com, api.github.com | запасной источник обложек (репозитории libretro-thumbnails), если сайт libretro недоступен |
| searching.nintendo-europe.com, nintendo.com, assets.nintendo.eu | обложки игр Switch (каталог Nintendo Europe, поиск по Title ID) |
| www.gametdb.com, art.gametdb.com | сканы коробок игр Switch (список игр раз в месяц, картинки по названию игры) |
| tinfoil.media | обложки и описания игр Switch |
| api.nlib.cc | запасной источник данных Switch (база TitleDB), если tinfoil недоступен |
| api.github.com, github.com, release-assets.githubusercontent.com | обновления лаунчера: раз в пару минут — изменился ли список выпусков (условный запрос, без лишних данных) (можно выключить в Настройки → Обновление), по вашей команде — скачивание APK. Передаётся только номер версии лаунчера в User-Agent |
| retroachievements.org (dorequest.php) | только если включено «Следить за RetroAchievements»: раз в 5 минут (раз в 15, когда лаунчер закрыт) — работает ли сервер достижений; без аккаунта и личных данных |
| connectivitycheck.gstatic.com, cloudflare.com | только если включено «Следить за RetroAchievements в игре» и сервер достижений не ответил: проверить, есть ли интернет вообще (запрос без данных) |
| retroachievements.org, media.retroachievements.org | достижения (только если вы указали аккаунт; ключ уходит только туда) |
| pro.retrohome-pro.workers.dev (/api/ping) | анонимная статистика устройств (см. выше), раз в неделю; можно выключить |
| pro.retrohome-pro.workers.dev, patreon.com | только Retro Home Pro: вход через Patreon и проверка подписки. Лаунчер не видит ваш пароль и почту; сервер хранит только номер участника Patreon, ключ Patreon для продления проверки, срок подписки и до 3 обезличенных номеров устройств |
| images.launchbox-app.com, store.steampowered.com | Pro, 3D-комната: картинки дисков и картриджей, снимки для оборота коробки |
| api.open-meteo.com, geocoding-api.open-meteo.com, date.nager.at | Pro, 3D-комната: погода за окном (если указан город) и праздники в календаре |

Всё загруженное хранится на устройстве; дальше лаунчер работает без интернета.

## Благодарности

- [libretro-thumbnails](https://github.com/libretro-thumbnails/libretro-thumbnails): обложки и снимки.
- [Википедия](https://www.wikipedia.org) и [Викиданные](https://www.wikidata.org): тексты описаний (CC BY-SA) и факты (CC0).
- [RetroAchievements](https://retroachievements.org) и [rcheevos](https://github.com/RetroAchievements/rcheevos): правила подсчёта отпечатков файлов.
- [tinfoil.media](https://tinfoil.media): база игр Switch.
- [GameTDB](https://www.gametdb.com): сканы коробок игр Switch.

Лаунчер не содержит игр и BIOS и не помогает их скачивать.

## Лицензия

С версии 1.0 Retro Home — закрытая программа: APK из раздела [Releases](../../releases) можно бесплатно скачивать и устанавливать, исходный код не публикуется. Подробно — в [LICENSE](LICENSE).

Версии до 0.63 включительно вышли под **GNU GPL v3.0**: их исходный код остаётся в истории этого репозитория (метки `v0.63` и раньше) и доступен на условиях GPL.

Сторонние библиотеки, шрифты и звуки и их лицензии — в лаунчере: **Настройки → Данные → Лицензии**.

---

<a id="english"></a>

# Retro Home (English)

**An Android launcher for retro handhelds: a console UI in landscape, a regular phone home screen in portrait.**

Built for the Retroid Pocket G2, but it works on any device with Android 10+: other handhelds (AYN Odin, Anbernic, Retroid Pocket 4/5/Mini…), tablets and phones with a controller.

### Features
- **Console mode:** tabs per system built automatically from your ROMs folder; one-button launch in the right emulator (RetroArch, DuckStation, ARMSX2, NetherSX2/AetherSX2, PPSSPP, Dolphin, Citra/Azahar, Eden/Yuzu, melonDS, DraStic, Flycast, Redream, Lemuroid, Vita3K, ScummVM, Vita3K, EmuCoreV and more; unknown emulators are detected automatically by name and file support); box art and in-game snaps from libretro-thumbnails; descriptions, genre, developer and year from Wikipedia/Wikidata (in Russian and English, matched to the right console); a game page with playtime and disc selection; **RetroAchievements** progress and full achievement lists; the last-played game and favorites on the home tab; console-styled button glyphs, haptics, UI sounds and music; 4 themes and 8 accent colors.
- **Phone mode:** home screen with folders and dock, app drawer with search, Android widgets, gestures, icon packs.
- The UI is available in Russian and English.

### Install
Download the APK from [Releases](../../releases), set Retro Home as the default home app (or keep your launcher and open Retro Home from the app drawer: it runs as a regular app in console mode), then open **START → ROMs folder** and pick your games folder. PS Vita games need their title ID (ES-DE `.psvita` stubs or `[PCSE00120]` in the file name); Lemuroid launches a game directly once you create its shortcut in Lemuroid while Retro Home is the home screen.

### Retro Home Pro
Everything above is free. A [Retro Home Pro subscription on Patreon](https://www.patreon.com/cw/Retro_Home) adds the **3D game room** for console mode, **stick lights** that follow the screen colours (Retroid Pocket and similar), **game mode** (full performance while you play) and the **HUD** overlay (brightness, volume, fan, music, your own button, FPS counter and temperatures, 15 looks). New members get 7 days free. Sign in inside the launcher: **Settings → Retro Home Pro → Sign in with Patreon** (QR code for your phone). One membership works on 3 devices.

### Privacy
No tracking. The only statistics are anonymous: once a week and after an update the launcher sends the device brand and model, number and size of screens, Android and launcher versions, language and whether Pro is on — no name, email, games or device ID (a random install tag instead); turn it off in Settings → Data → Anonymous statistics. Other network requests go to libretro thumbnails (with the libretro-thumbnails GitHub repos as a fallback), Wikipedia/Wikidata, the Nintendo Europe catalog, GameTDB, tinfoil.media and api.nlib.cc (Switch) and RetroAchievements (only if you add your account). Retro Home Pro also talks to its subscription server (pro.retrohome-pro.workers.dev) and Patreon for sign-in, and the 3D room loads disc images (LaunchBox), Steam screenshots, weather (Open-Meteo) and holidays (date.nager.at).

### License
Since 1.0 Retro Home is closed-source: you may download and install the APKs from [Releases](../../releases) free of charge; the source code is not published. See [LICENSE](LICENSE).
Versions up to 0.63 were released under **GNU GPL v3.0**; their source stays in this repository's history (tags `v0.63` and earlier) under the GPL.
Third-party libraries, fonts and sounds and their licenses: **Settings → Data → Licenses** in the app.
