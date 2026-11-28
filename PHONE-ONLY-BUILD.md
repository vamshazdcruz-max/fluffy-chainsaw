# Build the APK using only an Android phone

This project now includes a GitHub Actions workflow at `.github/workflows/build-apk.yml`.

1. Download and extract the project ZIP on your Android phone.
2. Create a free repository on https://github.com (choose **Public** if you want to use GitHub Actions without spending minutes on a private-repository plan; do not upload personal data or secrets).
3. Upload the extracted project files and folders to the repository, preserving their folder structure. Make sure `.github/workflows/build-apk.yml` is included at the repository root.
4. Open the repository's **Actions** tab. If GitHub asks, enable workflows.
5. Select **Build Shadowfax Filter APK**, tap **Run workflow**, and wait for it to finish successfully.
6. Open the completed workflow run, scroll to **Artifacts**, and download `ShadowfaxOrderFilter-debug-apk`.
7. Extract the downloaded artifact ZIP. It contains `app-debug.apk`. Tap it to install. Android may ask you to allow installs from your browser or file manager.

Notes:
- GitHub's mobile website may make uploading a whole folder awkward. If so, use the GitHub website in Chrome with **Desktop site** enabled, or use a Git client app on Android to push the extracted folder.
- The workflow builds a debug APK; it is not a Play Store release.
- The app is still a starter prototype. Its screen-text parser has not been tested against your actual Shadowfax order screen, and no successful build/install test has yet been performed. Do not rely on it for live order decisions until we test it safely.
