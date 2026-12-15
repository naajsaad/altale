# PROGRESS.md — altale (Project Altale)

> Handoff file. Read this first, then `CLAUDE.md` (design system + product rules). Update at the end of every task.
> Last updated: end of Phase 0.

## Status

| Phase | Name | Status |
|---|---|---|
| 0 | UI skeleton & config | DONE (written, NOT yet compiled — see "Verify first") |
| 1 | Room Database entities & DAOs | NEXT |
| 2+ | Repositories/ViewModels, Gemini voice dump + OCR, widgets, exports, notifications | not started |

## Phase 0 — completed

### Files modified
- `app/build.gradle.kts`
  - Added `import java.util.Properties`; reads `GEMINI_API_KEY` from root `local.properties` (empty string if file/key missing; quotes/backslashes escaped).
  - `defaultConfig`: `buildConfigField("String", "GEMINI_API_KEY", "\"<key>\"")`.
  - `buildFeatures`: `buildConfig = true` (alongside `compose = true`).
  - No new dependencies added.
- `app/src/main/res/values/colors.xml` — stripped to `black`, `white`, `hairline` (#1F1F1F), `muted` (#8E8E93).
- `app/src/main/res/values/themes.xml` — `Theme.Altale` now parent `android:Theme.Material.NoActionBar` (dark), black window background, transparent system bars (no white flash on cold start).
- `app/src/main/java/com/altale/app/MainActivity.kt` — edge-to-edge with black dark-style system bars; sets content to `AltaleTheme { AltaleApp() }`.

### Files created (all under `app/src/main/java/com/altale/app/ui/`)
- `theme/Color.kt` — `AmoledBlack`, `TextPrimary`, `TextMuted`, `HairlineColor`, `DeltaPositive` (emerald), `DeltaNegative` (crimson).
- `theme/Type.kt` — `AltaleFontFamily = FontFamily.SansSerif` + `AltaleTypography` (swap to Inter by changing that one value).
- `theme/Theme.kt` — `AltaleTheme`: single dark `darkColorScheme`, every surface/container = #000000, no dynamic color, no surface tint.
- `components/Components.kt` — `HairlineDivider`, `ScreenHeader`, `SectionLabel`, `AgendaRow`, `ValueRow`, `ScreenHorizontalPadding`.
- `screens/TodayScreen.kt`, `screens/ScheduleScreen.kt`, `screens/TasksScreen.kt`, `screens/FinanceScreen.kt` — static dummy data. Schedule includes one cancelled class + one room swap; Tasks has 3 switchable lists with working checkboxes (in-memory); Finance shows single pool, budgets, fixed costs, recent items.
- `AltaleApp.kt` — `AltaleTab` enum (Today, Schedule, Tasks, Finance) + `AltaleApp()` Scaffold with custom text-only bottom bar (hairline top border, no icons, no pill indicator, 2dp white tick on the selected tab). Tab state via `rememberSaveable`; no navigation-compose dependency.

## Current architecture & package structure

```
com.altale.app
├── MainActivity.kt
└── ui
    ├── AltaleApp.kt            (Scaffold + bottom bar + tab switch)
    ├── theme/    Color.kt, Type.kt, Theme.kt
    ├── components/ Components.kt
    └── screens/  TodayScreen.kt, ScheduleScreen.kt, TasksScreen.kt, FinanceScreen.kt
```
- Planned (not yet created): `data/local` (Room entities, DAOs, database), `data/repository`, `ui/<feature>/…ViewModel`, `ai/` (Gemini), `widget/` (Glance), `export/`.
- Stack versions (from `gradle/libs.versions.toml`): AGP 9.5.3, Kotlin 2.2.10, Compose BOM 2026.02.01, minSdk 26, compileSdk/targetSdk 37, namespace/applicationId `com.altale.app`.
- Design tokens: bg #000000, hairline #1F1F1F, primary text #FFFFFF, muted #8E8E93; emerald/crimson ONLY for financial deltas. No icons, no elevation, no shadows.

## Verify first (not done in Phase 0 — no terminal access)
1. Ensure `local.properties` contains a line `GEMINI_API_KEY=your_key` (not read/inspected by the agent).
2. Run `./gradlew assembleDebug`; fix any compile errors (code was written without compiling; likely issues would be minor import/API-version mismatches).
3. `adb install -r app/build/outputs/apk/debug/app-debug.apk` and eyeball the 4 tabs.
4. Confirm `local.properties` is in `.gitignore`.

## NEXT STEP — Phase 1: Room Database Entities & DAOs
1. In `libs.versions.toml` add `room` version + `androidx-room-runtime`, `androidx-room-ktx`, `androidx-room-compiler`; add KSP plugin (`com.google.devtools.ksp`, version compatible with Kotlin 2.2.10) to root + app `build.gradle.kts`; wire `ksp(libs.androidx.room.compiler)` and a `room.schemaLocation` arg. (Check AGP 9 built-in-Kotlin / KSP compatibility before choosing versions.)
2. Create package `com.altale.app.data.local` with entities, matching `CLAUDE.md` rules:
   - `ClassTemplate` (recurring weekly class) + `ClassException` (one-off cancel / room swap / reschedule, keyed to template + date).
   - `TaskList` (user-defined lists: Academic, Organization / E2C, Daily Life) + `Task` (listId, title, dueAt?, done, optional timeBlockStart/End).
   - Finance (single pool): `Transaction` (amount, merchant, category, timestamp, source), `BudgetCategory` (sub-budgets), `FixedCost` (recurring, deducted at cycle start), `BudgetCycle`/settings (daily allowance), `OverBudgetDecision` (explicit user approval record — never silent auto-deduct).
3. DAOs with `Flow` queries per entity, `AltaleDatabase` (`RoomDatabase`), type converters (java.time via epoch millis), database singleton/provider.
4. Do NOT wire UI to the database yet; Phase 2 adds Repositories + ViewModels replacing dummy data.
5. Update this file when done.
