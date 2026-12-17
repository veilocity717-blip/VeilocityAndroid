# Veilocity Android v2.80.96 — PDF Reader Translation Test

- Adds a **🌐 Translate** button beside Reader Mode font controls, visible only in Reader Mode.
- Choose from the same target-language list used elsewhere in Veilocity. **Original English** restores the extracted source text.
- Uses the existing Google ML Kit on-device translation engine. The language model may need to download on first use; subsequent use can work offline.
- Waits until the full PDF text has been extracted, translates in bounded segments, displays progress, and caches successful results privately per document/content/language.
- Switching documents cancels in-flight translation callbacks. Original PDF pages are not modified.

## Testing

1. Open a multi-page English text PDF, switch to Reader Mode, and wait until extraction finishes.
2. Tap 🌐 Translate, select a language, and allow first-use model download if prompted by connectivity.
3. Check long-document progress, scroll, and return to Original English.
4. Reopen the document and select the same language to test the saved translation cache.
5. Switch documents during a translation and verify the old result does not appear in the new PDF.

## Limitations

- Source language is currently **English**, matching the existing Court/Home translation configuration. PDFs in other source languages are not automatically detected.
- Scanned/image-only PDFs still require OCR before translation.
- Translations are reading aids; verify legal evidence against the original PDF.
- Translation caches are stored privately on-device; the existing general translation backup does not yet include PDF Reader caches.
- Not compiled or device-tested in this environment.
