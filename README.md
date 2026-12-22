<a id="readme-top"></a>

<div align="center">

<!-- HERO BANNER -->
<a href="https://github.com/marco666121-ux/Gif-lens">
  <img src="./assets/readme/01-hero-banner.png" alt="GIF Lens — Circle any Instagram GIF to get its exact GIPHY search name, by hani mohd" width="100%" />
</a>

<br /><br />

<!-- CURATED BADGE BAR -->
<p align="center">
  <a href="https://github.com/marco666121-ux/Gif-lens/actions">
    <img src="https://img.shields.io/github/actions/workflow/status/marco666121-ux/Gif-lens/main.yml?branch=main&style=for-the-badge&logo=githubactions&logoColor=white&label=APK%20Build&color=00FF99&labelColor=141419" alt="GitHub Actions APK Build" />
  </a>
  <img src="https://img.shields.io/badge/Version-v3.2.0-00CCFF?style=for-the-badge&labelColor=141419" alt="Version 3.2.0" />
  <img src="https://img.shields.io/badge/Android-8.0%2B%20(API%2026)-9933FF?style=for-the-badge&logo=android&logoColor=white&labelColor=141419" alt="Android 8.0+" />
  <img src="https://img.shields.io/badge/Kotlin-2.0.21-FF6666?style=for-the-badge&logo=kotlin&logoColor=white&labelColor=141419" alt="Kotlin 2.0.21" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-FFF35C?style=for-the-badge&logo=jetpackcompose&logoColor=black&labelColor=141419" alt="Jetpack Compose Material 3" />
  <img src="https://img.shields.io/badge/Created%20by-hani%20mohd-141419?style=for-the-badge&color=141419&labelColor=000000" alt="Created by hani mohd" />
</p>

<!-- ABOVE-THE-FOLD QUICK ACTIONS -->
<p align="center">
  <a href="https://github.com/marco666121-ux/Gif-lens/actions"><strong>Download Latest APK</strong></a>
  &nbsp;·&nbsp;
  <a href="https://github.com/marco666121-ux/Gif-lens/issues/new?labels=bug">Report Bug</a>
  &nbsp;·&nbsp;
  <a href="https://github.com/marco666121-ux/Gif-lens/issues/new?labels=enhancement">Request Feature</a>
  &nbsp;·&nbsp;
  <a href="./CONTRIBUTING.md">Contributing</a>
</p>

<!-- VISUAL TECH STACK ICONS -->
<p align="center">
  <a href="#build-and-architecture">
    <img src="https://skillicons.dev/icons?i=kotlin,androidstudio,githubactions,git&theme=dark" alt="Built with Kotlin, Android Studio, GitHub Actions, and Git" />
  </a>
</p>

</div>

<!-- COLLAPSIBLE TABLE OF CONTENTS -->
<details>
  <summary><strong>Table of Contents</strong></summary>
  <ol>
    <li><a href="#why-gif-lens">Why GIF Lens</a></li>
    <li><a href="#how-it-works">How It Works</a></li>
    <li><a href="#features">Features</a></li>
    <li><a href="#install-and-setup">Install &amp; 1-Minute Setup</a></li>
    <li><a href="#build-and-architecture">Build &amp; Architecture</a></li>
    <li><a href="#privacy-and-scorecard">Privacy Model &amp; Health Scorecard</a></li>
    <li><a href="#faq-and-roadmap">FAQ &amp; Roadmap</a></li>
    <li><a href="#acknowledgments">Acknowledgments</a></li>
  </ol>
</details>

<br />

<img src="./assets/readme/divider.png" alt="" width="100%" />

<!-- WHY GIF LENS -->
<a id="why-gif-lens"></a>

<div align="center">
  <img src="./assets/readme/06-problem-vs-solution.png" alt="Why GIF Lens — Without GIF Lens vs With GIF Lens" width="100%" />
</div>

<p align="right"><a href="#readme-top">↑ Back to top</a></p>

<img src="./assets/readme/divider.png" alt="" width="100%" />

<!-- HOW IT WORKS -->
<a id="how-it-works"></a>

<div align="center">
  <img src="./assets/readme/02-how-it-works.png" alt="How GIF Lens Works — Trigger, Circle, Copy" width="100%" />
</div>

<p align="right"><a href="#readme-top">↑ Back to top</a></p>

<img src="./assets/readme/divider.png" alt="" width="100%" />

<!-- FEATURES BENTO -->
<a id="features"></a>

<div align="center">
  <img src="./assets/readme/03-features-bento.png" alt="GIF Lens Features — Zero-Popup Capture, Two Ways to Trigger, Custom Overlay Image Zoom, Pitch-Black Liquid Glass UI, Visual Setup Demos, Instant Copy & History" width="100%" />
</div>

<p align="right"><a href="#readme-top">↑ Back to top</a></p>

<img src="./assets/readme/divider.png" alt="" width="100%" />

<!-- INSTALL AND SETUP -->
<a id="install-and-setup"></a>

<div align="center">
  <img src="./assets/readme/04-install-and-setup.png" alt="Install and 1-Minute Setup Guide for GIF Lens APK" width="100%" />
</div>

<p align="right"><a href="#readme-top">↑ Back to top</a></p>

<img src="./assets/readme/divider.png" alt="" width="100%" />

<!-- BUILD AND ARCHITECTURE -->
<a id="build-and-architecture"></a>

<div align="center">
  <img src="./assets/readme/05-build-and-architecture.png" alt="GIF Lens Build Pipeline and Android Architecture" width="100%" />
</div>

<details>
  <summary><strong>Interactive Architecture Diagram &amp; Local Build Commands</strong></summary>

<br />

```mermaid
flowchart LR
    A["Floating Pop-Up or<br/>Notification Bar Tile"] --> B["GifLensAccessibilityService<br/>(Instant Screen Capture)"]
    B --> C["LassoOverlayManager<br/>(Rainbow Lasso Crop)"]
    C --> D["GeminiVisionClient<br/>(Visual GIF Recognition)"]
    D --> E["GiphySearchClient<br/>(Exact GIPHY Keyword Match)"]
    E --> F["ResultSheetOverlay<br/>(1-Tap Copy + Local History)"]
```

```bash
# Clone & build locally (Android Studio / Gradle 8.9 / JDK 17)
git clone https://github.com/marco666121-ux/Gif-lens.git
cd Gif-lens
./gradlew assembleDebug
```

> **Note:** GitHub Actions (`.github/workflows/main.yml`) compiles `app-debug.apk` automatically on every push to `main` — no local Android Studio setup required.

</details>

<p align="right"><a href="#readme-top">↑ Back to top</a></p>

<img src="./assets/readme/divider.png" alt="" width="100%" />

<!-- PRIVACY & HEALTH SCORECARD -->
<a id="privacy-and-scorecard"></a>

<div align="center">
  <img src="./assets/readme/07-privacy-and-scorecard.png" alt="GIF Lens Security & Privacy Model and Repository Health Scorecard" width="100%" />
</div>

<p align="right"><a href="#readme-top">↑ Back to top</a></p>

<img src="./assets/readme/divider.png" alt="" width="100%" />

<!-- FAQ & ROADMAP -->
<a id="faq-and-roadmap"></a>

<div align="center">
  <img src="./assets/readme/08-faq-and-roadmap.png" alt="GIF Lens Frequently Asked Questions and Roadmap" width="100%" />
</div>

<p align="right"><a href="#readme-top">↑ Back to top</a></p>

<img src="./assets/readme/divider.png" alt="" width="100%" />

<!-- ACKNOWLEDGMENTS -->
<a id="acknowledgments"></a>

<details>
  <summary><strong>Acknowledgments &amp; Contributing</strong></summary>
  <br />
  <ul>
    <li>Built with <strong>Kotlin</strong>, <strong>Jetpack Compose</strong>, <strong>Material 3</strong>, and <strong>Android Accessibility / Quick Settings APIs</strong>.</li>
    <li>Powered by <strong>GIPHY</strong> search verification and visual recognition.</li>
    <li>Want to report a bug or suggest a feature? Read <a href="./CONTRIBUTING.md">CONTRIBUTING.md</a> or open an issue.</li>
  </ul>
</details>

<br />

<!-- FOOTER BANNER -->
<div align="center">
  <a href="#readme-top">
    <img src="./assets/readme/09-footer-banner.png" alt="GIF Lens — Created by hani mohd" width="100%" />
  </a>
</div>
