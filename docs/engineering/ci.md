# Quality Verification & Local Build Automation

This repository is maintained as a clean, standard Git repository without `.github/` workflows or Dependabot configs. All verification checks run locally before pushing to `dev` and opening a Merge Request into `main`.

---

## 1. Local Verification Checks

| Check | Command | Purpose |
|---|---|---|
| **Documentation Linter** | `python3 scripts/lint-docs.py .` | Validates README length ($\le 150$ lines), link integrity, Mermaid syntax, and secret detection |
| **Android Unit Tests** | `./gradlew test` | Runs JUnit unit tests (including backend constant & model checks) |
| **Debug APK Build** | `./gradlew assembleDebug` | Verifies Kotlin/Java compilation, Room `kapt` processing, and resource merging |

---

## 2. Pre-Push Checklist (Before Pushing to `dev`)

```bash
# 1. Run Documentation Quality Linter
python3 scripts/lint-docs.py .

# 2. Run Android Unit Tests
./gradlew test

# 3. Build Debug APK
./gradlew assembleDebug
```
