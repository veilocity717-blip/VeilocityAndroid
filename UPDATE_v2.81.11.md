# Veilocity Android v2.81.11 — Reader English translation from clean baseline

Base: user-supplied working v2.81.06. No changes from v2.81.07–v2.81.10 were carried forward.

- Reader translation selector lists **English** alphabetically after Dutch.
- **Original PDF text** is a separate first option, no longer conflated with English.
- Selecting English opens a source-language picker with an explicit Translate action.
- ML Kit translator is configured with the selected source language and English as the target, rather than English-to-English.
- Translation cache keys include both source and target language; translator instances are keyed by language pair.
- Retains existing Reader Mode, bookmarks, translation progress, documentation, and system dark mode from v2.81.06.
- Does not bundle Gradle build outputs or local .gradle lock/cache directories.

## Testing
Open a PDF containing selectable text in another language, activate Reader Mode, choose English, select the PDF source language, tap Translate. The model may download on first use. Original PDF text restores the extracted source. Image-only PDFs need OCR.

## Build note
The supplied baseline does not include a Gradle wrapper (`gradlew` or `gradle/wrapper`). Build using an installed Gradle toolchain or Android Studio. No compilation or device verification was performed here.
