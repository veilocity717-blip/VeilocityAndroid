# Veilocity Android v2.80.56 — Global Language Selector (preview)

- Added a persistent language selector aligned at the upper-right of the Android application, including native PDF and spreadsheet viewer screens.
- Reuses Google ML Kit on-device translation for local HTML page text, on demand. Translation models require an internet connection on first download; downloaded models can be reused offline.
- Preserves the existing Court page translation interface, separate saved translations and Cantonese-as-Chinese-model preview.
- Stores the selected language in app preferences. Switching back to English restores original HTML text.
- Maintains v2.80.55 CSV, XLSX formatting, PDF, image and Library behavior.

## Current limitations

- PDF page content and XLSX/CSV cell content are **not translated**. The global language selector remains visible in those viewers; their underlying content is unchanged.
- HTML translation assumes English source content, is not cached outside the existing Court implementation, and only applies to text present when a page loads (maximum 1,200 segments per page). It does not translate image text or attributes.
- The existing native navigation symbols are language-neutral. Not all static native messages are localized yet.
- Cantonese currently uses the Chinese ML Kit model, not authentic Cantonese.
- Requires Android Studio compilation and device testing; ZIP packaging is not APK validation.
