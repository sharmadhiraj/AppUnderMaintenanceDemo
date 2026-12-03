# App Under Maintenance Demo

Android demo (Kotlin, Compose, Firebase Realtime Database) that blocks the app while a flag is on.
Companion web panel lives in `app-under-maintenance-control-panel` (`projects/javascript`). Docs: `README.md`.

## Commands

- Build: `./gradlew assembleDebug`
- Unit tests: `./gradlew testDebugUnitTest`
- Do not run the app or an emulator unless asked.
- Build needs `app/google-services.json` (git-ignored). Never commit it.

## Layout

`app/src/main/java/com/sharmadhiraj/appundermaintenancedemo/`: `data/` (model, repository),
`maintenance/` (ViewModel, `MaintenanceGate`), `ui/` (theme, home).

## Rules

- The database keys `is_under_maintenance` and `under_maintenance_message` are shared with the panel.
  Change both repos together.
- User-facing text goes in `strings.xml`.
- Versions live only in `gradle/libs.versions.toml`.
- Keep it small and readable. Minimal code, clear names, few comments.
