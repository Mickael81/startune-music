<div align="center">
  <img src="assets/startune-icon.png" width="108" alt="Startune Music icon" />
  <h1>Startune Music</h1>
  <p><strong>An offline-first Material 3 music player built for your local library and self-hosted servers.</strong></p>

  <p>
    <a href="https://github.com/abdrhmniqbal/startune-music/releases">
      <img src="https://img.shields.io/github/v/release/abdrhmniqbal/startune-music?include_prereleases&style=for-the-badge&color=6750A4" alt="GitHub Release" />
    </a>
    <a href="https://crowdin.com/project/startune-music/">
      <img src="https://img.shields.io/badge/Crowdin-Translate-4F46E5?style=for-the-badge&logo=crowdin&logoColor=white" alt="Crowdin" />
    </a>
    <a href="LICENSE">
      <img src="https://img.shields.io/badge/License-GPLv3-blue?style=for-the-badge" alt="License: GPL v3" />
    </a>
    <img src="https://img.shields.io/badge/Android-11%2B%20(API%2030)-3DDC84?style=for-the-badge&logo=android&logoColor=black" alt="Android 11+" />
  </p>

  <p>
    <a href="#download">Download</a> ·
    <a href="#screenshots">Screenshots</a> ·
    <a href="#features">Features</a> ·
    <a href="https://crowdin.com/project/startune-music/">Translate</a> ·
    <a href="CHANGELOG.md">Changelog</a> ·
    <a href="https://github.com/abdrhmniqbal/startune-music/issues">Issues</a>
  </p>
</div>

<p align="center">
  No ads, no analytics, and no account needed. Everything works offline out of the box—online lookups and server streaming stay off until you turn them on.
</p>

---

## Screenshots

<table align="center">
  <tr>
    <td align="center">
      <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/01-home.png" width="220" alt="Home" /><br />
      <sub><b>Home</b></sub>
    </td>
    <td align="center">
      <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/02-now-playing.png" width="220" alt="Now Playing" /><br />
      <sub><b>Now Playing</b></sub>
    </td>
    <td align="center">
      <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/03-lyrics.png" width="220" alt="Synced Lyrics" /><br />
      <sub><b>Synced Lyrics</b></sub>
    </td>
  </tr>
  <tr>
    <td align="center">
      <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/04-library.png" width="220" alt="Library" /><br />
      <sub><b>Library</b></sub>
    </td>
    <td align="center">
      <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/05-search.png" width="220" alt="Search" /><br />
      <sub><b>Search</b></sub>
    </td>
    <td align="center">
      <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/06-artist-details.png" width="220" alt="Artist Details" /><br />
      <sub><b>Artist Details</b></sub>
    </td>
  </tr>
</table>

---

## Features

- **Playback & Audio**: Media3 engine with FFmpeg decoding (MP3, FLAC, AAC, OGG, WAV, M4A, Opus, and more), gapless playback, crossfade, custom track transitions, ReplayGain, equalizer, playback speed controls, sleep timer, queue editing, and external audio file playback.
- **Smart Library**: Organize by Songs, Albums, Artists, Genres, Folders, Favorites, and Playlists (with M3U import/export), build dynamic mixes by combining artists and rules, and edit tags or cover art in-app.
- **Discovery & Stats**: *Jump Back In*, *For You Mix*, *Daily Mix*, *Forgotten Favorites*, *Fresh Finds*, Top Songs, listening history stats, and seasonal Year Recap.
- **Synced Lyrics**: Read embedded tags or local `.lrc` files, adjust sync offsets, or enable LRCLIB lookups with word-level highlighting, translation, and romanization.
- **Expressive Material 3 UI**: Album-art dynamic color palettes, Light / Dark / Pure Black modes, custom color schemes, customizable navigation bar and player layouts, and Glance home-screen widgets.
- **Self-Hosted Streaming**: Connect your [Navidrome/Subsonic](https://www.navidrome.org/) or [Jellyfin](https://jellyfin.org/) server to sync libraries, stream music, and save app-private offline copies.
- **Metadata, Scrobbling & Backups**: On-demand MusicBrainz matching, optional Deezer artist artwork, Last.fm / ListenBrainz scrobbling, and encrypted or plain `.starbk` backups for your library state.
- **And much more…**

<details>
<summary><b>Online Services (all optional, off by default)</b></summary>

| Service | Purpose | Default |
| --- | --- | --- |
| **Navidrome / Subsonic** | Self-hosted library sync, streaming, and offline downloads | Requires sign-in |
| **Jellyfin** | Self-hosted library sync, streaming, and offline downloads | Requires sign-in |
| **LRCLIB** | Search online synced lyrics when local tags are missing | Off |
| **Deezer** | Fetch missing artist photos and cache them locally | Off |
| **MusicBrainz** | On-demand metadata and identifier matching | Manual trigger only |
| **Last.fm / ListenBrainz** | Scrobble played tracks | Requires sign-in |

</details>

---

## Download

- **GitHub Releases**: Grab the latest APK from [Releases](https://github.com/abdrhmniqbal/startune-music/releases) (full notes in [CHANGELOG.md](CHANGELOG.md)).
- **Requirements**: Android 11 or newer (`API 30+`).

---

## Build From Source

<details>
<summary><b>Requirements &amp; Gradle commands</b></summary>

Requires **JDK 21** and **Android SDK 37** (`compileSdk` / `targetSdk` 37, `minSdk` 30).

```sh
git clone -b main https://github.com/abdrhmniqbal/startune-music.git
cd startune-music

# Universal debug APK
./gradlew :app:assembleDebug -Pstartune.enableAbiSplits=false

# Universal unsigned release APK
./gradlew :app:assembleRelease -Pstartune.enableAbiSplits=false -Pstartune.disableReleaseSigning=true

# Compile, lint, and unit tests
./gradlew :app:compileDebugKotlin :app:lintDebug :app:testDebugUnitTest
```

</details>

---

## Translations & Contributing

- **Translate**: Help bring Startune Music to more languages on [Crowdin](https://crowdin.com/project/startune-music/).
- **Contribute**: Bug reports, ideas, and pull requests are welcome on [GitHub](https://github.com/abdrhmniqbal/startune-music/issues)—see the [Contributing Guide](.github/CONTRIBUTING.md).
- **Documentation**: [Privacy Policy](docs/PRIVACY_POLICY.md) · [Security Policy](docs/SECURITY.md) · [Disclaimer](docs/DISCLAIMER.md) · [Architecture](docs/ARCHITECTURE.md) · [Release Process](docs/RELEASE.md)

---

## Credits & License

Startune Music is licensed under the [GNU General Public License v3.0](LICENSE) (`GPL-3.0-or-later`).

Based on [PixelPlayerOSS](https://github.com/lostf1sh/PixelPlayerOSS) by Theo Vilardo and `@lostf1sh` (Duhan Yağmur Delikkulak) (see [Provenance](docs/PROVENANCE.md)). Third-party notices and dependency licenses are listed in [Third-Party Notices](docs/THIRD_PARTY_NOTICES.md) and [Dependency Licenses](docs/DEPENDENCY_LICENSES.md).
