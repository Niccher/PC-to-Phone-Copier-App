# Contributing Guidelines

This document outlines the contribution workflow, branch conventions, and quality standards for the **P2P Copier Android App**. This is a **Work in Progress (WIP) hobby project** designed to scale with the containerized WebApp backend, and fellow developers are very welcome to contribute.

---

## 1. Branching Strategy

- **`main`**: Production-ready branch. Only updated via Merge Request / Pull Request from `dev`.
- **`dev`**: Active integration and staging branch where all new work is staged and tested.
- **`feature/<name>`**: New screens, activities, viewmodels, or integrations (branched from `dev`).
- **`bugfix/<name>`**: Bug fixes and patches (branched from `dev`).
- **`chore/<name>`**: Dependencies, Gradle updates, and documentation (branched from `dev`).

---

## 2. Contribution Workflow

1. Fork or clone the repository and branch from **`dev`**:
   ```bash
   git checkout dev
   git checkout -b feature/my-new-screen
   ```
2. Make your modifications adhering to Android Jetpack MVVM guidelines.
3. Ensure no hardcoded strings in layout XML (use `res/values/strings.xml`).
4. Validate documentation with the `project-docs` linter:
   ```bash
   python3 scripts/lint-docs.py .
   ```
5. Ensure `./gradlew assembleDebug` and `./gradlew test` pass.
6. Commit with clear, descriptive commit messages:
   ```bash
   git commit -m "feat(ui): add badge indicator to uploaded cards"
   ```
7. Push your branch and submit a Pull Request targeting **`dev`**.
