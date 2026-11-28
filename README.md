# Shadowfax Order Filter — Android Studio starter project

This is source code, not a compiled/verified APK.

## Rules
- Minimum earning ₹100 inclusive.
- Combined pickup + delivery distance maximum 10 km inclusive.
- Green overlay + spoken announcement for matches.
- Red overlay for non-matches; amber for missing/ambiguous data.
- No network access, API interception, automatic taps, accept/reject actions, or Shadowfax APK modification.

## Build
1. Open this folder in Android Studio (SDK Platform 35 required).
2. Sync Gradle.
3. Build > Build Bundle(s) / APK(s) > Build APK(s).
4. Install the debug APK on your own Android device.
5. Enable the companion Accessibility service and overlay permission in Android Settings.

## Critical testing limitation
The parser expects visible text labelled like `₹120`, `Pickup 2 km`, `Delivery 5 km`. Actual Shadowfax screens may use other wording or inaccessible graphics. The uploaded APK alone does not establish what the live order screen exposes to Accessibility. Test with real order cards before relying on this app. Missing values are marked UNVERIFIED. Add target-package allowlisting and robust order-card parsing before production use.

Accessibility and overlay permissions are powerful. Review the code and grant them only if you are comfortable. Comply with Android and Google Play disclosure/consent requirements.
