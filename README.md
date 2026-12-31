# BroDue

BroDue is a simple, offline-first Android expense tracker for tracking who owes
whom. Add a person, record money sent (`Send`) and received (`Receive`), and
BroDue keeps a clear running net balance per person and per currency.

The UI is built entirely with Jetpack Compose using the
[mochi-compose](https://github.com/feice11/mochi-compose) component library
(liquid glass, spring animations, drawers, pickers, and more).

## Features

- **People and balances** — add people (name + optional mobile number), filter
  by custom lists or Favorites, and see each person's net balance at a glance.
- **Send / Receive entries** — amounts, notes, categories, custom date/time,
  full edit history, and long-press edit/delete with undo.
- **Categories** — built-in categories plus custom ones with icons, reordering,
  and hide/show.
- **Lists** — group people into custom lists (defaults: All, Favorite).
- **Search** — Home searches names, numbers, and balances; Logs searches
  amounts and notes.
- **Archive** — hide people without deleting them; view, share, restore, or
  permanently delete them later.
- **Graph drawer** — net balance, send/receive, and per-category charts with
  rolling ranges.
- **Export** — share or download a person's statement as PDF or JPG.
- **Backup & restore** — manual `.brodue` backups, automatic backups on a
  schedule, merge or replace restore.
- **Appearance** — Light / Dark / Follow System themes, pure black background
  option, liquid glass, glass optics, and top bar styles.
- **First-run onboarding** — a short mandatory setup for theme and currency.

All data stays on the device (SharedPreferences + JSON stores). Backups are
written to `Download/BroDue/` only when you create them.

## Build

Requirements:

- JDK 17
- Android SDK (compile SDK 37.1, target SDK 37, minimum SDK 24)
- Gradle 9.9.4 (via the included wrapper)

```bash
git clone https://github.com/Arun-Kaswan-x/BroDue.git
cd BroDue
./gradlew assembleDebug        # Windows: .\gradlew.bat assembleDebug
```

The debug APK is produced at `app/build/outputs/apk/debug/app-debug.apk`.
Debug builds use the application id `com.akk.brodue.debug` and a `.debug`
version suffix, so they can be installed alongside a release build.

## Tech stack

| Component | Version |
| --- | --- |
| Kotlin | 2.5.0 |
| Android Gradle Plugin | 9.5.3 |
| Jetpack Compose (BOM) | 2026.12.00 |
| mochi-compose | 0.8.8 |
| AndroidX Core / Activity Compose | 1.20.0 / 1.13.1 |

## Project structure

```text
app/src/main/java/com/akk/brodue/
├── pages/       Home (pages/home), Logs (pages/logs), Person, Settings, Onboarding screens
├── common/      Shared drawers, sheets, dialogs, effects, and the update drawer
├── navigation/  Central route names and page navigation actions
├── data/        SharedPreferences-backed stores (people, entries, backup, ...)
├── model/       Person, FilterList, and related types
├── theme/       App theme and appearance settings
└── icons/       Generated Ionicons and Material Symbols vectors
```

## Contributing

Issues and pull requests are welcome. Please keep changes focused, and never
commit keystores, `key.properties`, `local.properties`, Google services files,
or any other secrets (see `.gitignore`).

## Author

Arun Kaswan — [github.com/Arun-Kaswan-x](https://github.com/Arun-Kaswan-x)

## License

MIT. See [LICENSE](LICENSE). The UI is built with
[mochi-compose](https://github.com/feice11/mochi-compose), also MIT licensed.
