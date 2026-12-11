# Veilocity Android v2.81.15 — Automatic Source Detection for All Reader Translations

- All Reader translation targets now identify the PDF source language using ML Kit Language Identification before starting ML Kit Translation.
- Removed English-only source detection special case; one-tap language selection is unchanged.
- The selected source and target language pair is used for translation and cache lookup.
- When the source and target are the same, the original extracted text is displayed.
- If detection fails or the source language is unsupported, the original text is restored and an explanation appears.
- Original PDF text selection remains available and bypasses language detection.
- Reader extraction, search, bookmarks, navigation and dark mode are preserved.
- Source test project; not yet compiled or device-verified.
