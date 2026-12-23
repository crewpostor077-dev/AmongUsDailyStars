# Among Us Daily Stars Assistant — 0.1.0

A native Android companion-app starter for tracking the three daily Among Us Stars.

## Current build scope
- Kotlin + Jetpack Compose
- Android minSdk 26, targetSdk 35
- ARM64 support is included by default (no ABI filters exclude it)
- Manual tracker for up to three Stars
- Launches the installed Among Us app when its standard package ID is present; otherwise opens its Play Store listing

## Important limitation
This starter does **not** automatically claim rewards, click through ads, simulate ad views, or modify game data. Rewarded-ad systems generally require a genuine user-initiated ad experience and server-side validation. The next engineering step is to verify the game's supported reward flow and ad-network/terms constraints before implementing any permitted assistance.

## Build
Open this folder in Android Studio (Giraffe or newer), allow Gradle sync, then select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

A local APK could not be produced in this environment because Android SDK/Gradle tooling is not installed here.
