# Release Train & Version Compatibility Matrix

This document defines versioning standards, release cycles, and API compatibility for the P2P Copier Android client.

---

## 1. Versioning Matrix

| Specification | Current Value | Notes |
|---|---|---|
| **Version Name** (`versionName`) | `2.1.0` | Loaded dynamically from root `VERSION` file |
| **Compile SDK** (`compileSdk`) | `35` | Android 15 platform APIs |
| **Minimum SDK** (`minSdkVersion`) | `24` | Android 7.0 (Nougat) platform base |
| **Target SDK** (`targetSdkVersion`) | `35` | Target platform compliance |
| **Backend API Target** | `/api/v1/` | Compatible with `PC-to-Phone-Copier-WebApp` `v2.2.0` |

---

## 2. Release Steps (`dev` → `main`)

1. Update `VERSION` in repository root and `CHANGELOG.md`.
2. Verify documentation using `python3 scripts/lint-docs.py .`.
3. Run test suites:
   ```bash
   ./gradlew test
   ```
4. Assemble release APK (with R8 minification & resource shrinking enabled):
   ```bash
   ./gradlew assembleRelease
   ```
5. Sign APK with production keystore (never commit signing credentials to Git).
6. Merge `dev` → `main` via Merge Request, then tag the release:
   ```bash
   git tag -a android-v2.1.0 -m "Release Android Client v2.1.0"
   ```
