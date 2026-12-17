# Veilocity Android v2.81.14 — Auto-detect source for English Reader translation

Based on v2.81.12, the last user-confirmed working PDF Reader extraction build.

- Removed the separate English source-language picker and the Continue button.
- Restored one-tap selection for all Reader translation languages.
- Selecting English uses ML Kit Language Identification to detect the PDF text language, then ML Kit Translation to translate into English.
- All other target languages continue to use English as the source.
- Original PDF text remains a separate one-tap option.
- Added `com.google.mlkit:language-id:17.0.6` dependency. First-time model downloads may require internet.
- Preserved existing extraction, bookmarks, search, Reader theme and cache behavior.
- On unsuccessful detection, unsupported languages or already-English text, Reader restores the original extracted text with a message.

## Test plan
1. Confirm Reader Mode extracts text from an English PDF.
2. Open a selectable-text French/German PDF; choose English once. Check detection and translation progress.
3. Choose French from an English PDF and verify the existing workflow still works.
4. Choose Original PDF text and verify restoration.
5. Test dark mode, bookmarks and search.

Source project ZIP validated; Android APK compilation and on-device tests not performed.
