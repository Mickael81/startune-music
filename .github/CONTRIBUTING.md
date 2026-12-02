# Contributing to Startune Music

Thank you for your interest in contributing to **Startune Music**!

## How You Can Contribute

### 1. Reporting Bugs & Issues
- **Check existing issues** before opening a new report in the [issue tracker](https://github.com/abdrhmniqbal/startune-music/issues).
- **Include reproduction steps** explaining how to trigger the issue.
- **Include device & app details**:
  - Device model and Android version (e.g., Android 14 / 15)
  - App version (e.g., `v2.0.2-beta`)
  - Playback source (Local files, Navidrome/Subsonic, or Jellyfin)
- **Attach logs or screenshots** when helpful.

### 2. Feature Requests & Pull Requests
- For major changes, open an issue first to discuss what you would like to change.
- Keep pull requests focused and run local checks before submitting:

```sh
./gradlew :app:compileDebugKotlin :app:lintDebug :app:testDebugUnitTest
```

### 3. Translations & Documentation
- Help translate Startune Music on [Crowdin](https://crowdin.com/project/startune-music/).
- Documentation improvements and typo fixes are welcome via pull requests against `main`.

## Licensing Notice

By submitting code, documentation, translations, or assets to Startune Music, you agree that your contributions are licensed under the **GNU General Public License v3.0 (`GPL-3.0-or-later`)** as described in [LICENSE](../LICENSE).
