# Veilocity Android v2.80.98 — PDF Reader Auto Translation

- Reader Mode automatically uses the language selected in Court HTML (global shared language, falling back to Court preference).
- Translation begins after all extractable PDF text is loaded, using the existing offline ML Kit engine and translation cache.
- English selection keeps original extracted text.
- Existing manual translation button remains available for override, and Reader Mode search highlighting remains in place.
- Language is read from app-private saved preferences even while the Court WebView is hidden.
- Original PDF and archive files remain unchanged.

Test: select French in Court, open a text-based multi-page PDF, enter Reader Mode, wait for extraction and verify automatic translation. Repeat offline after the language model has been downloaded. Test English and original PDF switching.

Not compiled or device-tested.
