# Contributing to P2P Copier Android App

Thank you for checking out **P2P Copier Android App**! This is an open-source **hobby project** currently **Work in Progress (WIP)**, built to pair seamlessly with the scalable [P2P Copier WebApp](https://github.com/Niccher/PC-to-Phone-Copier-WebApp) backend. Fellow Android/Kotlin/Java developers are very welcome to help improve the app, squash bugs, add tests, or refine the UI.

## Branching Model

This repository uses a two-branch workflow:
- **`main`**: Stable, release-ready code only.
- **`dev`**: Active integration and staging branch where all new work lands first.

All Pull Requests / Merge Requests should target **`dev`** (never `main` directly). Once changes are verified on `dev`, a maintainer opens a Merge Request from `dev` into `main`.

## How to Contribute

### Reporting Bugs & Suggesting Features
- Search existing issues first to avoid duplicates.
- Include Android version, device/emulator model, WebApp version, and clear reproduction steps.

### Submitting a Pull Request
1. Fork the repository and branch off **`dev`**:
   ```bash
   git checkout dev
   git checkout -b feature/my-improvement
   ```
2. Follow Android Jetpack MVVM conventions and avoid hardcoded strings in XML layouts (use `res/values/strings.xml`).
3. If you add or change API calls, keep them aligned with the WebApp contract (`docs/architecture/communication.md`).
4. Verify your changes locally:
   ```bash
   python3 scripts/lint-docs.py .
   ./gradlew test
   ./gradlew assembleDebug
   ```
5. Commit using clear, imperative messages (e.g., `feat(ui): add upload progress indicator`).
6. Push your branch and open a Pull Request targeting **`dev`**.

See [docs/engineering/contributing.md](docs/engineering/contributing.md) for full engineering guidelines and [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md) for community standards.
