# GITU AI - Stage 1

Stage 2: AI chat through server/worker.js (Cloudflare Worker, secrets GEMINI_API_KEY and APP_TOKEN).

## Architecture (MVVM + Clean Architecture)
UI (Compose) -> ViewModel -> UseCase -> Repository interface -> Data (Room, DataStore, Retrofit)
The AI key lives only on your backend: App -> HTTPS -> your server -> AI provider.
Stage 1 contains the UI and ViewModel layers only; domain/ and data/ arrive with the AI stage.

## Folders
    settings.gradle.kts, build.gradle.kts, gradle.properties
    .github/workflows/build.yml     builds the APK on GitHub
    app/build.gradle.kts
    app/src/main/AndroidManifest.xml
    app/src/main/res/               Odia strings, theme, icon
    app/src/main/java/com/gitu/ai/
        MainActivity.kt
        navigation/AppNavigation.kt
        ui/theme/  ui/components/  ui/home/  ui/screens/

## Build
Android Studio (computer): Open this folder, let Gradle sync, press Run.
GitHub: push all files (including .github) to a repository, open Actions > Build APK,
then download the artifact, unzip it and install app-debug.apk.

## Works now
Home screen, animated orb, navigation, voice-to-text (depends on the phone's speech
service; Odia may be unavailable), open dialer, open browser.

## Not built yet
Spoken replies, memory, history, documents, images, agent.
Splash, onboarding and permission screens.
