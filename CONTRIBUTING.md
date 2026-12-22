# Contributing to GIF Lens

Thanks for your interest in improving **GIF Lens** (`by hani mohd`).

## Ways to Contribute

- **Report a bug**: Open an issue with your Android version, phone brand (e.g., Samsung One UI, Pixel, Xiaomi), and steps to reproduce.
- **Suggest a feature**: Open an enhancement issue describing what would make finding Instagram comment GIFs faster or smoother.
- **Submit a pull request**: Keep changes focused, preserve the pitch-black Liquid Glass design tokens (`GifLensTokens.kt` and `design-system/MASTER.md`), and verify `./gradlew assembleDebug` passes cleanly.

## Design & Code Standards

1. **Preserve the Visual Identity**: Keep the pitch-black (`#000000`) canvas, Liquid Glass (`#141419`) surfaces, rainbow spectrum highlights, and un-zoomed pixel-art logo intact.
2. **Respect Privacy & Security**: Never commit plaintext API keys, tokens, or background screen-capture code.
3. **Keep Setup Accessible**: Maintain 48dp minimum touch targets and clear visual guidance for Android 13+ / Samsung Restricted Settings.

## Local Build Verification

```bash
git clone https://github.com/marco666121-ux/Gif-lens.git
cd Gif-lens
./gradlew assembleDebug
```

Every pull request and push to `main` is also verified automatically by GitHub Actions (`.github/workflows/main.yml`).
