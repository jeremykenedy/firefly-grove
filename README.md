<p align="center">
    <picture>
        <source media="(prefers-color-scheme: dark)" srcset="art/banner-dark.svg">
        <source media="(prefers-color-scheme: light)" srcset="art/banner-light.svg">
        <img src="art/banner-light.svg" alt="Firefly Grove animated screensaver with no ads, analytics, or tracking" width="800">
    </picture>
</p>

<p align="center">An animated firefly night scene for Fire TV, Android TV, and Google TV.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
<a href="https://github.com/jeremykenedy/firefly-grove/releases"><img src="https://img.shields.io/github/downloads/jeremykenedy/firefly-grove/total" alt="Release downloads"></a>
<a href="https://github.com/jeremykenedy/firefly-grove/releases"><img src="https://img.shields.io/github/v/release/jeremykenedy/firefly-grove?label=latest%20release" alt="Latest release"></a>
<a href="https://github.com/jeremykenedy/firefly-grove/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/firefly-grove/actions/workflows/ci.yml/badge.svg" alt="CI"></a>
<a href="https://github.com/jeremykenedy/firefly-grove/actions/workflows/style.yml"><img src="https://github.com/jeremykenedy/firefly-grove/actions/workflows/style.yml/badge.svg" alt="Style"></a>
<a href="https://github.com/jeremykenedy/firefly-grove/actions/workflows/docs.yml"><img src="https://github.com/jeremykenedy/firefly-grove/actions/workflows/docs.yml/badge.svg" alt="Documentation checks"></a>
<a href="https://github.com/jeremykenedy/firefly-grove/actions/workflows/security.yml"><img src="https://github.com/jeremykenedy/firefly-grove/actions/workflows/security.yml/badge.svg" alt="Security checks"></a>
<a href="LICENSE"><img src="https://img.shields.io/badge/license-Apache--2.0-blue.svg" alt="Apache 2.0 license"></a>
<a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow&style=social" alt="Follow jeremykenedy"></a>
<a href="https://github.com/jeremykenedy/firefly-grove"><img src="https://img.shields.io/badge/Star-this%20repo-yellow?logo=github&style=social" alt="Star this repository"></a>
<a href="https://github.com/jeremykenedy/firefly-grove/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/firefly-grove?style=social" alt="Repository stars"></a>
<a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-jeremykenedy-ea4aaa?logo=githubsponsors" alt="Sponsor jeremykenedy"></a>
</p>

## Table of Contents

- [Privacy](#privacy)
- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Configuration](#configuration)
- [Screenshots](#screenshots)
- [Building and testing](#building-and-testing)
- [Documentation](#documentation)
- [Releases](#releases)
- [License](#license)

## Privacy

Firefly Grove has no ads, analytics, tracking, telemetry, crash reporting, or runtime network access. The app does not request internet permission. The optional standalone installer makes a user-initiated request to GitHub to download this repository's latest APK and checksum; it sends no device or usage data.

## Features

| Feature | What it does | Guide |
| --- | --- | --- |
| Live flight | Independent insect paths, depth and light pulses across detailed habitats. | [Architecture](docs/ARCHITECTURE.md) |
| Three habitats | Moonlit woodland, twilight meadow and shaded riverbank. | [Configuration](docs/CONFIGURATION.md) |
| Lighting and atmosphere | Set bloom, exposure, mist and nearby wing detail. | [Configuration](docs/CONFIGURATION.md) |
| Motion controls | Choose density, speed, color and frame rate. | [Configuration](docs/CONFIGURATION.md) |
| TV integration | DreamService, remote settings, preview and exported settings provider. | [Installation](docs/INSTALLATION.md) |

## Requirements

Android 6.0 (API 23) or later. The app is built for Android TV-class devices. Fire TV, Android TV, and Google TV activation depends on each vendor's system screensaver support. Tested device results are documented in [verification](docs/VERIFICATION.md).

## Installation

Connect to the TV with ADB, then run `python3 install.py --serial TV_IP:5555`. The installer verifies the release APK against its published SHA-256 before installing or updating. Select Firefly Grove in the TV's screensaver or ambient display settings afterward. See [installation](docs/INSTALLATION.md) for local builds and removal.

## Configuration

Open Firefly Grove from the TV launcher to change habitat, firefly density, speed, glow color, and per-setting random choices. See [configuration](docs/CONFIGURATION.md) for the settings-provider contract.

## Screenshots

Firefly Grove 1.1.0 on a Google TV API 34 emulator. [Compare all three habitats](docs/SCREENSHOTS.md).

<p align="center"><img src="art/screenshots/firefly-grove-woodland-v1.1.0.png" alt="Animated amber fireflies over a woodland night habitat" width="800"></p>

<p align="center"><img src="art/screenshots/firefly-grove-settings-v1.1.0.png" alt="Firefly Grove settings activity navigable with a TV remote" width="800"></p>

## Building and testing

Requires JDK 17+, Android SDK platform 36, build-tools 36.0.0, Python 3, and ADB for device installation. Run `bash build.sh` to build a signed local APK. Run `bash test.sh`, `bash scripts/test-coverage.sh`, `bash scripts/test-python-coverage.sh`, `bash scripts/check-style.sh`, `python3 scripts/check-docs.py`, and `python3 scripts/check-privacy.py` for checks. Details are in [building](docs/BUILDING.md), [testing](docs/TESTING.md), and [CI](docs/CI.md).

## Documentation

- [Screenshot gallery](docs/SCREENSHOTS.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Building](docs/BUILDING.md)
- [CI](docs/CI.md)
- [Configuration](docs/CONFIGURATION.md)
- [Installation and removal](docs/INSTALLATION.md)
- [Release process](docs/RELEASING.md)
- [Testing](docs/TESTING.md)
- [Troubleshooting](docs/TROUBLESHOOTING.md)
- [Device verification](docs/VERIFICATION.md)

Show some love by starring this repository on GitHub. The link opens the repository so signed-in visitors can select Star.

## Releases

- [Firefly Grove 1.1.0 release notes](docs/releases/v1.1.0.md)
- [Firefly Grove 1.0.0 release notes](docs/releases/v1.0.0.md)

## License

Firefly Grove is licensed under the [Apache License, Version 2.0](LICENSE). See [NOTICE](NOTICE) for project notices.
