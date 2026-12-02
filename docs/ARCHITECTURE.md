# Startune Music Architecture

This document outlines the structure of the **Startune Music** repository and Android application (`com.startune.music`).

---

## 1. Repository Layout

```text
startune-music/
├── app/                        # Native Android application (Kotlin, Jetpack Compose, Media3)
├── baselineprofile/            # Macrobenchmark and baseline profile generation
├── fastlane/                   # Store metadata and phone screenshots
├── assets/                     # App icon and visual assets
├── docs/                       # Project documentation, policies, and notices
│   ├── ARCHITECTURE.md         # Repository and app architecture overview
│   ├── DEPENDENCY_LICENSES.md  # Open-source dependency licenses
│   ├── DISCLAIMER.md           # Third-party and usage disclaimer
│   ├── PRIVACY_POLICY.md       # Privacy policy
│   ├── PROVENANCE.md           # Upstream lineage and GPLv3 compliance
│   ├── RELEASE.md              # Build, signing, and release workflow
│   ├── SECURITY.md             # Release verification and security policy
│   └── THIRD_PARTY_NOTICES.md  # Third-party software, fonts, and library notices
├── gradle/                     # Gradle wrapper and version catalog
└── .github/                    # Workflows, contributor script, and contributing guide
```

---

## 2. Android Architecture (`app/`)

The app follows **Modern Android Architecture** (unidirectional state with Jetpack Compose, ViewModels, Room, DataStore, and Hilt).

### Package Organization: `com.startune.music`

| Layer / Package | Responsibilities | Key Components |
|---|---|---|
| **`data/`** | Local storage, media scanning, optional network APIs, caching, and background work | `repository/`, `database/` (Room), `service/` (`MediaLibraryService`), `network/` (Navidrome/Subsonic, Jellyfin, LRCLIB, Deezer, MusicBrainz, Last.fm, ListenBrainz), `backup/`, `equalizer/` |
| **`presentation/`** | UI state holders, Compose navigation, screens, and reusable sheets/components | `viewmodel/`, `screens/` (Home, Search, Library, Player, Artist, Album, Lyrics, Settings, About), `components/`, `navigation/` |
| **`ui/`** | Material 3 Expressive theming, dynamic color palettes, and Glance widgets | `theme/`, `glancewidget/` |
| **`di/`** | Hilt dependency injection modules and qualifiers | App, Database, Network, and Media bindings |
| **`utils/`** | Shared formatters, artwork URI helpers, and system utilities | Shape, string, lyrics, and media utilities |

### Media Playback Pipeline (`androidx.media3`)
- `data/service/`: Foreground `MediaLibraryService` managing Media3/ExoPlayer playback, FFmpeg decoding, lockscreen/media notifications, audio focus, ReplayGain, and equalizer effects.
- `presentation/viewmodel/PlayerViewModel`: Connects to `MediaController` and exposes immutable Compose UI state to the player surfaces.
