# P2P Copier Android App — Agent Ground Truth

## Stack & Layout
- **Role:** Native Android companion client for P2P file/clipboard transfer (Kotlin, Room, Retrofit, OkHttp, Firebase, ML Kit).
- **SDK Targets:** `minSdk = 24`, `targetSdk = 35`, `compileSdk = 35`.
- **Layout:** `app/` (Android module), `docs/` (`mkdocs.yml`), `scripts/lint-docs.py`.

## System Boundaries (Two-Repo Arrangement)
- **Paired Backend:** Pairs with `P2P Copier WebApp` (`p2p-gateway` / `p2p-webapp` REST API).
- **Strict Isolation:** ZERO direct connections to internal DB (`p2p-db`), Redis (`p2p-cache`), or MinIO (`p2p-storage`).

## Verification Commands (Run Before Finishing)
- **Lint & Unit Tests:** `./gradlew lintDebug testDebugUnitTest`
- **Debug Build:** `./gradlew assembleDebug`
- **Docs:** `python3 scripts/lint-docs.py` and `mkdocs build --strict`

## Repo-Specific Constraints
- Validate QR/ML Kit scanned pairing payloads strictly before initiating transfers.
- Never commit `local.properties` or machine-specific JDK/SDK paths.
