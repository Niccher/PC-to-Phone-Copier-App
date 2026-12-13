# P2P Copier Android App

[![Status](https://img.shields.io/badge/Status-Work_in_Progress-orange.svg)](CONTRIBUTING.md)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Android](https://img.shields.io/badge/Android-API_24--35-3DDC84.svg)](app/build.gradle)
[![Kotlin](https://img.shields.io/badge/Kotlin_1.9_/_Java_11-7F52FF.svg)](app/build.gradle)
[![Backend](https://img.shields.io/badge/Backend-P2P--Copier--WebApp-blue.svg)](https://github.com/Niccher/PC-to-Phone-Copier-WebApp)

> **Status: Work in Progress (WIP) · Hobby Project (Built to Scale) · Contributors Welcome!**  
> P2P Copier is a personal hobby project designed to pair with the scalable, containerized [P2P Copier WebApp](https://github.com/Niccher/PC-to-Phone-Copier-WebApp) backend (Caddy, PHP-FPM, MySQL 8.4, Redis 7, MinIO S3). Fellow Android/Kotlin/Java developers are welcome to contribute — see [CONTRIBUTING.md](CONTRIBUTING.md) (`dev` → `main` workflow).

The native mobile client for the **P2P Copier** ecosystem, enabling bidirectional file transfers, synced clipboard/text notes, on-device camera OCR extractions, and 1-tap QR code pairing with desktop web browsers.

**If you only need to build and run the app, this page is enough.**  
Software engineers & contributors: see [docs/README.md](docs/README.md) and [AGENTS.md](AGENTS.md).

---

## Key Capabilities & Feature Matrix

| Capability | How It Works | Status |
| :--- | :--- | :---: |
| **1-Tap QR Session Pairing** | ZXing QR scanner reads the WebApp landing page QR code to auto-discover host/port and pair the device | Implemented |
| **Bidirectional File Transfer** | Multipart HTTP uploads & downloads routed through `p2p-gateway` to MinIO-backed WebApp storage | Implemented |
| **Synced Text & Notes** | Instant text snippet sharing between desktop browser and Android client | Implemented |
| **On-Device Camera OCR** | Google ML Kit extracts text from camera captures locally before syncing | Implemented |
| **Offline Local Feed** | Room SQLite (`AppDatabase` + exported `app/schemas/`) + Jetpack DataStore cache synced items locally | Implemented |
| **Biometric App Gate** | Optional `AndroidX BiometricPrompt` fingerprint/face lock on app launch | Implemented |

---

## High-Level Two-Repo Architecture

```mermaid
flowchart LR
    subgraph Mobile["P2P-Copier-App (Native Android Client)"]
        UI["UI Layer\nActivities · Fragments · Adapters"]
        VM["MVVM Layer\nFileViewModel · TextViewModel · LiveData"]
        ML["Hardware & ML\nML Kit OCR · ZXing QR · BiometricPrompt"]
        NET["Persistence & Network\nRoom + DataStore · Retrofit 2 / OkHttp"]
        UI --> VM
        UI --> ML
        VM --> NET
    end

    subgraph Backend["P2P-Copier-WebApp (Containerized Stack)"]
        GW["p2p-gateway (Caddy :80/:443)"]
        WEB["p2p-webapp (CodeIgniter 4 PHP-FPM)"]
        STORE["p2p-db (MySQL 8.4) · p2p-cache (Redis 7)\np2p-storage (MinIO S3)"]
        GW <--> WEB
        WEB <--> STORE
    end

    NET -- "JSON / Multipart HTTP (/api/v1/*)" --> GW
```

> **Strict Boundary:** The Android client communicates **exclusively** with `p2p-gateway` → `p2p-webapp` (`/api/v1/*`). It has **zero** direct connections to `p2p-db`, `p2p-cache`, or `p2p-storage`.

---

## Tech Stack Summary

| Layer | Technology | Role |
| :--- | :--- | :--- |
| **Language & SDK** | Kotlin 1.9, Java 11, Android SDK 24–35 | Supports Android 7.0+ through Android 15 |
| **Architecture** | Jetpack MVVM, `ViewModel`, `LiveData` | Lifecycle-aware UI state for files, text snippets, and pairing |
| **Persistence** | AndroidX Room 2.6 (`app/schemas/`), Jetpack DataStore | Local feed cache and typed pairing/settings storage |
| **Networking** | Retrofit 2, OkHttp | JSON & multipart file upload/download against `/api/v1/*` |
| **ML & Hardware** | Google ML Kit OCR, ZXing QR, AndroidX BiometricPrompt | On-device text extraction, QR pairing, and biometric launch gate |

---

## Prerequisites

- **Android Device** (Android 7.0+ / `minSdk = 24`) or **Android Emulator**
- **Android Studio** Jellyfish+ with **JDK 11+** (or Gradle 8.7 CLI)
- A running [P2P Copier WebApp](https://github.com/Niccher/PC-to-Phone-Copier-WebApp) backend (local LAN, Docker Compose, or cloud host)

---

## Quick Start (Clone, Build & Pair)

```bash
# 1. Clone the repository
git clone https://github.com/Niccher/PC-to-Phone-Copier-App.git
cd PC-to-Phone-Copier-App

# 2. Build the debug APK
./gradlew assembleDebug

# 3. Install on a connected Android device or running emulator
./gradlew installDebug
```

### Pairing with Your Backend
1. Start [P2P Copier WebApp](https://github.com/Niccher/PC-to-Phone-Copier-WebApp) and open its landing page (`http://<host>/`).
2. Launch **P2P Copier App** on Android and tap **Scan QR Code**.
3. Scan the WebApp QR code — the app auto-discovers the server URL/port, registers the device, and opens the unified synced feed.

### What "Running" Looks Like

| Screen / Flow | How to Open | Expected Behavior |
| :--- | :--- | :--- |
| **Splash / Launcher** | Launch App | Checks biometric lock & active session; routes to pairing or main hub |
| **Session Pairing** | Initial Launch / Profile | Opens ZXing QR scanner for 1-tap server discovery & pairing |
| **Unified Feed** | "Uploaded" Tab | Displays synced files, text notes, and on-device ML Kit OCR extractions |

---

## Configuration Reference

| Setting | Location | Purpose |
| :--- | :--- | :--- |
| **Server Connection** | Auto-configured via Pairing QR | Hostname, protocol, and port detected automatically on QR scan |
| **Biometric Gate** | App Settings Tab | Enables fingerprint or face unlock on app startup |
| **`VERSION`** | Root `VERSION` file | Canonical SemVer version consumed automatically by `app/build.gradle` |

Full configuration reference: [docs/user/configuration.md](docs/user/configuration.md).

---

## Verification & Testing Commands

Run these checks locally before committing or opening a pull request:

```bash
# Run Android Lint & JVM unit tests
./gradlew lintDebug testDebugUnitTest

# Build debug APK (also validates Room schema export to app/schemas/)
./gradlew assembleDebug

# Lint docs & validate strict MkDocs build
python3 scripts/lint-docs.py
mkdocs build --strict
```

---

## Troubleshooting Quick Reference

| Symptom | Likely Cause | Fix |
| :--- | :--- | :--- |
| Emulator cannot reach server | Using `localhost` instead of host bridge | Use `http://10.0.2.2/` on port `80` (not `localhost`) |
| Physical phone cannot connect on Wi-Fi | Different subnet or host firewall blocking port `80` | Confirm both devices share the same LAN and allow inbound port `80`/`443` |
| Camera permission denied | Runtime permission declined | Grant Camera permission in Android App Settings for QR pairing and ML Kit OCR |

Detailed troubleshooting: [docs/user/troubleshooting.md](docs/user/troubleshooting.md).

---

## Project Layout & Documentation Map

```text
P2P_Copier_App/
├── app/
│   ├── build.gradle          # Kotlin/Java/KAPT config + Room schema export
│   ├── schemas/              # Exported Room JSON schemas for safe DB migrations
│   └── src/main/             # Activities, ViewModels, Room DB, Retrofit, ML Kit OCR
├── docs/                     # Architecture, ADRs, local dev & user guides
├── scripts/lint-docs.py      # Automated documentation linter
├── VERSION                   # Canonical semantic version
└── AGENTS.md                 # Ground-truth boundaries & commands for AI coding agents
```

### Sibling Ecosystem Repositories

| Component | Responsibility | Repository | Documentation |
| :--- | :--- | :--- | :--- |
| **Web App** | CodeIgniter 4 Relay Server, Web UI & Container Stack | [PC-to-Phone-Copier-WebApp](https://github.com/Niccher/PC-to-Phone-Copier-WebApp) | [WebApp Docs](https://github.com/Niccher/PC-to-Phone-Copier-WebApp/tree/main/docs) |
| **Android App** | Kotlin/Java Client (ML Kit OCR, ZXing QR, Room, Retrofit) | [PC-to-Phone-Copier-App](https://github.com/Niccher/PC-to-Phone-Copier-App) | [docs/README.md](docs/README.md) |

| Audience | Document |
| :--- | :--- |
| **Engineers (Start Here)** | [docs/README.md](docs/README.md) · [AGENTS.md](AGENTS.md) |
| **Architecture & Retrofit** | [docs/architecture/overview.md](docs/architecture/overview.md) · [docs/architecture/communication.md](docs/architecture/communication.md) |
| **Android Service & Local Dev** | [docs/services/android.md](docs/services/android.md) · [docs/engineering/local-development.md](docs/engineering/local-development.md) |
| **Governance & Releases** | [CONTRIBUTING.md](CONTRIBUTING.md) · [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md) · [SECURITY.md](SECURITY.md) · [CHANGELOG.md](CHANGELOG.md) |

---

## Roadmap, Contributing & License

- **Branch Workflow:** Stage pull requests against `dev` (`dev` → `main` for releases).
- **Focus Areas:** Scoped `network_security_config.xml` for cleartext dev traffic, automated Room migration tests via `app/schemas/`, and GitHub Actions Gradle CI.
- **License:** Released under the [MIT License](LICENSE).
