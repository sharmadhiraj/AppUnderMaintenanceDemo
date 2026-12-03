# App Under Maintenance Demo

Block an Android app in real time from a Firebase switch. Flip it on, every open copy of the app
shows a "Under maintenance" dialog with your message. Flip it off, the dialog goes away.

Companion web app to flip the switch:
[app-under-maintenance-control-panel](https://github.com/sharmadhiraj/app-under-maintenance-control-panel)
([live demo](https://sharmadhiraj.github.io/app-under-maintenance-control-panel/)).

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/demo-dark.gif">
  <img src="docs/demo-light.gif" width="640" alt="Toggling maintenance in the control panel blocks the app instantly">
</picture>

## How it works

```
Control panel  --writes-->  Firebase Realtime Database  --live-->  Android app
                            is_under_maintenance: true            blocking dialog
                            under_maintenance_message: "..."
```

The app listens to the two keys above. `MaintenanceGate` wraps your content and shows a
non-dismissable dialog while maintenance is on.

## Setup

1. Create a Firebase project and a **Realtime Database**.
2. Add an Android app with package `com.sharmadhiraj.appundermaintenancedemo`, then put the
   downloaded `google-services.json` in `app/` (git-ignored).
3. Set the database rules from the control panel
   ([database.rules.json](https://github.com/sharmadhiraj/app-under-maintenance-control-panel/blob/master/database.rules.json)):
   anyone can read, only your account can write.
4. Run the app, then use the control panel to switch maintenance on.

Requires JDK 17+ and Android SDK 37. Min SDK 24.

```sh
./gradlew installDebug
./gradlew testDebugUnitTest
```

## Use it in your app

1. **Copy** the `data/` and `maintenance/` folders into your project and change the `package` lines.
   Copy the `maintenance_*` and `close_app` strings from `strings.xml`.
2. **Add Firebase** (skip if you already use it). In `libs.versions.toml` or your Gradle files:

   ```kotlin
   // app/build.gradle.kts
   plugins { id("com.google.gms.google-services") }
   dependencies {
       implementation(platform("com.google.firebase:firebase-bom:35.2.0"))
       implementation("com.google.firebase:firebase-database")
   }
   // root build.gradle.kts plugins: id("com.google.gms.google-services") version "4.6.0" apply false
   ```

3. **Wrap your UI** once, at the top:

   ```kotlin
   setContent { MaintenanceGate { YourApp() } }
   ```

   Not on Compose? Put the same call in a `ComposeView`, or collect
   `FirebaseMaintenanceRepository().observe()` and show your own dialog.
4. **Create the database keys** with the [control panel](https://github.com/sharmadhiraj/app-under-maintenance-control-panel)
   (or by hand in the Firebase console): `is_under_maintenance` and `under_maintenance_message`.

## Project layout

```
app/src/main/java/com/sharmadhiraj/appundermaintenancedemo/
├── MainActivity.kt                  hosts the gate and the home screen
├── data/                            Maintenance model, Firebase repository
├── maintenance/                     ViewModel and the blocking dialog
└── ui/                              theme and home screen
```

## Original article

The idea started with
[this article](https://medium.com/@sharmadhiraj.np/build-an-app-under-maintenance-feature-with-the-control-panel-using-the-firebase-real-time-f0815ef38c20).
It is the original idea but now stale: the project has since been rewritten in Kotlin and Compose
and the panel gained sign-in and a live preview. Follow this README instead.
