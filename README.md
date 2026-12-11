# P2P Copier Android App

> **Status: Work in Progress (WIP) · Hobby Project (Built to Scale) · Contributors Welcome!**  
> P2P Copier is a personal hobby project designed to pair with the scalable, containerized [P2P Copier WebApp](https://github.com/Niccher/PC-to-Phone-Copier-WebApp) backend (Caddy, PHP-FPM, MySQL 8.4, Redis 7, MinIO S3). Fellow Android/Kotlin/Java developers are welcome to contribute — see [CONTRIBUTING.md](CONTRIBUTING.md) (`dev` → `main` workflow).

The mobile client for the P2P Copier ecosystem, enabling bidirectional file transfers, typed notes, on-device camera OCR extractions, and QR code pairing with desktop web browsers.

**Tech Stack:** Kotlin 1.9 · Java 11 · Android SDK 24–35 · Jetpack MVVM & LiveData · Room 2.6 · Jetpack DataStore · Retrofit 2 / OkHttp · Google ML Kit OCR · ZXing QR · AndroidX BiometricPrompt.

```mermaid
flowchart TD
    subgraph Mobile["Android Client Architecture"]
        UI["UI Layer<br/>(Activities / Fragments / Adapters)"]
        VM["Architecture Layer<br/>(FileViewModel / TextViewModel / LiveData)"]
        ML["ML & Hardware Services<br/>(ML Kit OCR / ZXing Scanner / BiometricPrompt)"]
        NET["Networking & Persistence<br/>(Retrofit 2 / OkHttp / Room / DataStore)"]
    end
    subgraph Backend["P2P Copier WebApp Container Stack"]
        API["p2p-gateway (Caddy :80/:443)<br/>→ p2p-webapp (CI4 /api/v1/) + MinIO S3 + Redis + MySQL"]
    end
    UI --> VM
    UI --> ML
    VM --> NET
    NET <-->|JSON / Multipart HTTP| API
```

**If you only need to run the app, this page is enough.**  
Software engineers: [docs/README.md](docs/README.md).

## What “running” looks like

| Screen / Flow | How to Open | Expected Behavior |
|---|---|---|
| **Splash / Launcher** | Launch App | Checks biometric lock & existing session; routes to pairing or main hub |
| **Session Pairing** | Initial Launch / Profile | Launches QR scanner for 1-tap server auto-discovery & pairing |
| **Unified Feed** | "Uploaded" Tab | Lists synced files, text items, and on-device OCR extractions |

## Prerequisites

- **Android Device** (Android 7.0+ / API 24+) or **Android Emulator**
- **Android Studio** Jellyfish+ with JDK 11+ (or command-line Gradle 8.7)
- Running [P2P Copier WebApp](https://github.com/Niccher/PC-to-Phone-Copier-WebApp) backend (local LAN, Docker Compose, or cloud host)

## Setup and run

From a fresh machine, numbered, copy-pasteable:

1. Clone the repository:
   ```bash
   git clone https://github.com/Niccher/PC-to-Phone-Copier-App.git
   cd PC-to-Phone-Copier-App
   ```
2. Build the debug APK:
   ```bash
   ./gradlew assembleDebug
   ```
3. Install on a connected Android device or running emulator:
   ```bash
   ./gradlew installDebug
   ```
4. Connect to your backend:
   - Open **P2P Copier App** and tap **Scan QR Code**.
   - Scan the QR code displayed on the WebApp landing page (`http://<host>/`).
   - The app auto-discovers the server URL/port, registers the device, and pairs seamlessly.

## Configuration users may change

| Setting | Location | Purpose |
|---|---|---|
| **Server Connection** | Auto-configured via Pairing QR | Hostname, protocol, and port auto-detected on QR scan |
| **Biometric Gate** | App Settings Tab | Enables fingerprint or face lock on launch |

Full configuration reference: [docs/user/configuration.md](docs/user/configuration.md).

## Something went wrong?

- **App cannot reach server on Emulator**: Ensure the URL uses `http://10.0.2.2/` on port `80` (not `localhost`).
- **Physical phone cannot reach server over Wi-Fi**: Verify phone and PC share the same LAN and firewall permits port `80`.
- **Camera permission denied**: Grant Camera permission when prompted for QR pairing and OCR text scanning.

Detailed troubleshooting: [docs/user/troubleshooting.md](docs/user/troubleshooting.md).

## Sibling Ecosystem Repositories

| Component | Responsibility | Repository | Documentation |
|---|---|---|---|
| **Web App** | CodeIgniter 4 Relay Server, Web UI & Container Stack | [PC-to-Phone-Copier-WebApp](https://github.com/Niccher/PC-to-Phone-Copier-WebApp) | [docs/](https://github.com/Niccher/PC-to-Phone-Copier-WebApp/tree/main/docs) |
| **Android App** | Kotlin/Java Client (ML Kit OCR, ZXing QR, Room, Retrofit) | [PC-to-Phone-Copier-App](https://github.com/Niccher/PC-to-Phone-Copier-App) | [docs/](docs/README.md) |

## Software engineers & Contributors

- Master Index: [docs/README.md](docs/README.md)
- Architecture Overview: [docs/architecture/overview.md](docs/architecture/overview.md)
- Client Communication & Retrofit: [docs/architecture/communication.md](docs/architecture/communication.md)
- Android Service Guide: [docs/services/android.md](docs/services/android.md)
- Contributing (`dev` → `main`): [CONTRIBUTING.md](CONTRIBUTING.md) · [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md) · [SECURITY.md](SECURITY.md) · [LICENSE](LICENSE) (MIT)
