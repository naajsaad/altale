# Project: altale (Personal Life OS - Android Native)

## Overview
altale is an offline-first, voice-first Personal Life OS built natively for Android. It unifies academic/personal schedules, categorized to-do lists with time-blocking, and single-pool financial tracking into a single, distraction-free minimalist interface.

## Tech Stack & Architecture
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Material 3 stripped down to a custom monochrome system)
- **Home Screen Widgets:** Jetpack Glance
- **Local Database:** Room (SQLite) — 100% offline-first with manual JSON/DB backup & restore
- **AI Integration:** Google AI SDK for Android (Gemini API — Multimodal Voice Dumping + Vision OCR for blu by BCA transaction screenshots)
- **Export Engine:** Native CSV/Spreadsheet exporter (for transactions, tasks, and time-blocking logs) + Android `PdfDocument` API (for monthly financial & productivity evaluations)
- **Architecture:** Clean MVVM + Repository Pattern

## Strict Design System (Moodboard: Lazy Weather / Digital Minimalism)
- **Background:** Pure AMOLED Black (`#000000`) across all screens, transparent overlay bottom-sheets, and home screen widgets.
- **Surfaces & Dividers:** Minimal hairline borders (`#1F1F1F`). Strictly NO heavy elevated cards, NO drop shadows, NO colorful blocks, and NO decorative wallet/category icons.
- **Typography:** Clean, consistent sans-serif (Inter / system default sans-serif) across the entire app, widgets, and generated PDF reports. High-contrast pure white (`#FFFFFF`) for primary data, muted gray (`#8E8E93`) for secondary metadata, and subtle crimson/emerald accents only for critical negative/positive financial deltas.
- **Vibe:** Straightforward, zero clutter, zero gamification, data speaks directly.

## Core Product Rules & Domain Logic
1. **Schedule & Time-Blocking:**
   - Supports recurring weekly university classes with one-off exception overrides (cancellations, room swaps, reschedules) without breaking the recurring template.
   - Displays a clean vertical weekly/daily agenda list.
   - Tasks can exist either as unscheduled due-date items or be time-blocked into specific hours on the daily schedule.
2. **Categorized Task Lists (Google Tasks Style):**
   - Tasks are separated into user-defined lists (e.g., `Academic`, `Organization / E2C`, `Daily Life`).
   - Users can switch lists seamlessly inside the app and on the home screen widget.
3. **Single-Pool Financial Engine (blu by BCA / QRIS):**
   - Treats all spendable funds as ONE unified pool (no separate cash/bank/e-wallet accounts).
   - Supports category sub-budgets (e.g., Food, Campus/Printing, Transport) and upfront recurring fixed-cost deductions (e.g., rent/kos, subscriptions) at the start of each cycle.
   - **Over-Budget Approval Rule:** When daily spending exceeds the daily allowance, the system MUST NOT silently auto-deduct from future days. It must prompt the user for explicit approval on how to cover the deficit (e.g., deduct from tomorrow's limit vs. absorb from the weekly buffer).
4. **Multimodal Built-in AI (Gemini API):**
   - **Voice Dump:** A single mic trigger (in-app and inside widget pop-ups) transcribes and parses natural-language brain dumps via Gemini Structured Outputs / Function Calling to execute multiple database actions at once (add/reschedule classes, create tasks, log expenses).
   - **Screenshot Parsing:** Accepts gallery uploads or Android Share intents of `blu by BCA` transaction history screenshots, extracting date, amount, and merchant details automatically.
5. **Modular Home Screen Widgets & Translucent Pop-ups:**
   - **Widget 1 (Weekly Schedule):** Vertical agenda list for the current week with a top-right `+` button.
   - **Widget 2 (Interactive To-Do List):** Displays active tasks from a selectable list with direct home-screen checkboxes and a top-right `+` button.
   - **Widget 3 (Quick Finance Bar):** Minimal horizontal bar with `+ Income` and `- Expense` triggers (no decorative icons).
   - **Zero-Opening Friction:** Tapping `+` or `-` on any widget launches a `Theme.Translucent.NoTitleBar` Activity showing a `#000000` bottom-sheet directly above the keyboard while keeping the home screen dimmed in the background.
6. **Notifications & Exports:**
   - High-priority alerts (sound/vibrate) only for 15-minute pre-class reminders and urgent task deadlines (H-6h, H-1h). Silent notifications for morning daily summaries and 80% daily budget warnings.
   - Export raw logs to `.csv` and generate clean monochrome monthly evaluation reports in `.pdf`.

## Development & Build Rules
1. Never add unrequested features, complex charts, or visual clutter.
2. Maintain strict design and font consistency across screens, widgets, bottom-sheets, and PDF exports.
3. Always verify compilation by running `./gradlew assembleDebug` after structural or dependency changes, and deploy to the connected device using `adb install -r app/build/outputs/apk/debug/app-debug.apk`.