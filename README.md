# GIF Lens






**Circle any GIF on Instagram (or any Android app) and copy its exact GIPHY search name in seconds.**

*Created by **hani mohd***

---

## Features

- **Circle-to-Search Instant Capture** — Draw a quick circle around any GIF in Instagram comments without leaving the app. Powered by Android Accessibility (`takeScreenshot()`) for instant capture with zero screen-share popups.
- **Two Ways to Launch**
  - **Floating Pop-Up Button** — Toggle a movable floating button on or off over any app.
  - **Notification Bar Quick Settings Tile** — Add a one-tap **GIF Lens** tile right next to Wi-Fi and Flashlight (supports one-tap system add on Android 13+).
- **AI + GIPHY Verification** — Reads the circled frame with Gemini vision models, cross-checks search terms with the GIPHY API, copies the top match in one tap, and includes a **Search in Google Lens** fallback.
- **Custom Overlay Editor & Image Zoom** — Use the default pixel-art magnifying glass logo or pick any image from your gallery. Pinch-to-zoom or adjust image zoom (`50%–250%`), size (`40–96 dp`), opacity (`20%–100%`), shape (`Circle`, `Squircle`, `Pill`), and border style (`Logo` multicolor rainbow, Mint, Cyan, Purple, Coral, or Dark).
- **Liquid Glass UI & Animations** — Pitch-black canvas layered with translucent Liquid Glass panels, logo-spectrum buttons, a spring-animated floating capsule bottom bar, shimmer loading skeletons, and swipe-to-delete search history.
- **4-Page Visual Setup Pager** — Interactive animated demos guide first-time users through **Appear on Top**, **Instant Capture**, and **Notification Bar Tile** setup before entering the app.

---

## Installation & Setup

1. Open the **Actions** tab in this repository, select the latest successful **Build APKs** workflow run, and download the APK artifact.
2. Install the APK on your Android device (Android 8.0+ required; Android 11+ recommended for instant Accessibility capture).
3. Launch **GIF Lens** and follow the 4-page visual setup guide:
   - **Page 1:** See how Circle-to-Search works.
   - **Page 2:** Tap **Enable Pop-Up Permission** and toggle **GIF Lens** on under *Appear on top*.
   - **Page 3:** Tap **Enable Instant Capture** and turn on **GifLens Instant Capture** under *Accessibility → Installed apps*.
     > **Android 13+ / Samsung One UI note:** If the Accessibility toggle is greyed out for a sideloaded APK, open *Settings → Apps → GIF Lens → ⋮ (top right) → Allow restricted settings*, then return to Accessibility and turn it on.
   - **Page 4:** Tap **Add to Notification Bar** to place the **GIF Lens** tile in Quick Settings.

---

## Building with GitHub Actions

This repository compiles the Android APK automatically using GitHub Actions (`.github/workflows/main.yml`):

1. Replace `GifLens-Android.zip` in the root of the repository with an updated archive.
2. Commit the change to `main` — GitHub Actions unzips the project, sets up JDK 17 + Android SDK (`compileSdk 34`), and builds the APK.
3. Download the compiled APK from the completed workflow run under **Actions**.

---

## Tech Stack & Project Structure

- **Language & UI:** Kotlin 2.0.21, Jetpack Compose (`compose-bom:2024.09.03`), Material 3
- **Minimum / Target SDK:** `minSdk 26` / `targetSdk 34` / `compileSdk 34`

```text
app/src/main/java/tech/opena/giflens/
├── MainActivity.kt             # 4-page setup pager, Finder, Style & Zoom editor, History
├── CaptureOverlayActivity.kt   # Circle-to-search canvas, shimmer loader & GIPHY result sheet
├── LiquidGlassComponents.kt    # Liquid Glass panels, rainbow buttons, toggles, sliders & tab bar
├── InteractiveDemos.kt         # Animated visual phone mockups for setup & home cards
├── GifAccessibilityService.kt  # Zero-popup instant screen capture service
├── GifBubbleService.kt         # Customizable floating overlay bubble & foreground notification
├── GifQuickTileService.kt      # Android Quick Settings notification bar tile
├── GifFinderEngine.kt          # Gemini vision fallback chain + GIPHY Search API verification
├── GifLensTokens.kt            # Centralized color, spacing, radius & spring motion tokens
├── GifLensStore.kt             # Local preferences, custom bubble image & history storage
└── SecretVault.kt              # Obfuscated credential loader
```

---

## Author

Built by **hani mohd** ([@marco666121-ux](https://www.google.com/search?q=https://github.com/marco666121-ux/Gif-lens)).
