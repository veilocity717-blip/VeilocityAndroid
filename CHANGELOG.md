## v2.81.24 — Seam colour test

ARKHIVE title and the HTML backdrop behind Translate with Google now share the cream/beige (light) or warm brown (dark) palette. No changes to PDF rendering, Reader Mode or translation logic.

## 2.81.23 — Seamless header colour test

Matched the native ARKHIVE title/WebView underlay to the archive peach header (warm brown in dark mode), without changing page layout or the working PDF/Reader features. See `UPDATE_v2.81.23.md`.

## v2.81.22 — Compact translation header test

The injected top-right Translate control no longer reserves a full-width header row on supported pages. Court HTML-owned header spacing is preserved. See `UPDATE_v2.81.22.md`.

## v2.81.21 — Edge-to-edge archive content

Removed Android-owned 12 dp side gutters around the WebView/PDF viewport while preserving inset beige navigation controls. No changes to page HTML, PDF scaling, Reader Mode or translation. See `UPDATE_v2.81.21.md`.

## v2.81.20 — Full navigation beige theme (test)
- Extend v2.81.19 beige/warm-brown system theme to the main toolbar, Hide/Show controls, ARKHIVE title and surrounding native navigation background.
- Preserve PDF aspect-ratio rendering, fit-width, zoom, Reader Mode, search, bookmarks and translations.
- Apply theme at UI creation and on Android configuration/resume updates.
- APK compilation and device testing pending.

## v2.81.19 — Beige PDF navigation theme (test)
- Matched PDF toolbar and Reader Mode surfaces to the warm beige archive web palette; added complementary warm dark theme.
- Preserved v2.81.18 proportional PDF zoom and Fit Width.

## v2.81.18 — PDF aspect ratio correction (test)
- Prevent PDF image stretching by switching to FIT_CENTER and explicitly sizing the image and page layer to the same proportional dimensions.
- Retain fit-width default, zoom, panning, Reader Mode and the v2.81.17 toolbar theme.
- Build and on-device testing pending.

## v2.81.16 — Documentation refresh (user-confirmed Reader translation)
- Refresh the primary README to describe one-tap, automatic source-language detection for **all** Reader translation targets.
- Clarify English selection, original-text restoration, ML Kit prerequisites and guide availability.
- Update Android version metadata to 2.81.16 (versionCode 391).
- No intentional Reader or translation code changes from user-tested v2.81.15.

## v2.81.15 — Reader source language detection for all targets
- Automatically detect the source language for each Reader translation target.
- Retain one-tap selection and Original PDF text.

## v2.81.14 — English Reader auto-detect translation
- One-tap Reader translation menu; English auto-detects source language and translates into English.
- Removed English-specific second dialog and Continue confirmation.
- Based on working v2.81.12 PDF extraction code.
- Added ML Kit language identification dependency.

## v2.81.11 — English PDF Reader translation (clean v2.81.06 baseline)
- Added functional source-to-English Reader translation selection; separated original text from English target; corrected ML Kit source language and cache keys.
- Retained v2.81.06 features; omitted intermediate experimental changes.

# Veilocity Android — Consolidated Release History

Release history is reconstructed from the versioned `UPDATE_*.md` files included in the project. Individual release notes remain in the repository.

## v2.81.05

- Reader Mode background and text follow Android's system light/dark setting.
- Changes apply when entering Reader Mode, returning to the app, or changing the system theme while the app is open.
- Original PDF rendering, translations, search, bookmarks, and other app screens remain unchanged.
- Dark colours: #14161B background, #EBEDF2 text; light colours retain the previous cream background and charcoal text.
- Android `uiMode` configuration changes are handled without recreating the activity, preserving the reader's position.

## Test
1. Open a PDF and enable Reader Mode.
2. Change Android's system theme to Dark and return to Veilocity. Confirm the Reader Mode colours update without losing scroll position.
3. Switch back to Light and repeat. Check search highlighting and translated text.

ZIP packaging validated; Android compilation and on-device testing not performed.

## v2.81.04

- Added completed English v2.81.03 illustrated user guide to Documentation/User_Guides.
- Added multilingual guide links and naming convention to main README.
- Added documentation folder README and pending-language clarification.
- App functionality unchanged; no translated PDF editions are included yet.
- Android APK not compiled or device tested.

## v2.81.03

Based on v2.81.02.

- Replaced PDF viewer and Reader Mode toolbar text with compact icons, including mode switching, bookmark save/list, zoom fit, and translation selection.
- Preserved the page counter as numbers and its tap-to-jump behavior.
- Changed the PDF search panel Previous/Next controls to arrow icons.
- Added accessibility descriptions for icon-only buttons.
- Kept dialog labels and editable bookmark names as text.
- No changes to PDF extraction, search, translation caching, or bookmark storage.

Build and on-device testing not performed.

## v2.81.02

- PDF previous/next and page-jump controls now navigate the reflowed Reader Mode.
- Reader bookmarks capture the first visible readable line as an editable title.
- Reader bookmarks support open, rename, and delete, separate from existing PDF page bookmarks.
- Reader bookmark positions are saved per document; original PDF bookmarks remain unchanged.

Known limitation: on previously translated Reader text, page locations may be approximate because ML Kit can translate or alter page separator text. The original English reader uses exact page markers. Bookmark offsets are most accurate in the language in which they were saved.

ZIP/source only; Android build and device validation outstanding.

## v2.81.01

- Renamed PDF Reader translation backup menu actions to “Export PDF Reader translations to ZIP” and “Import PDF Reader translations from ZIP”.
- No changes to backup behaviour or the existing HTML translation import/export actions.

## v2.81.00

Added two options to the existing **Saved translations** dialog: **Export with previously cached .pdf translations** and **Import with previously cached .pdf translations**. These actions export/import only the `pdf_reader_translations` cache, in a distinct ZIP format, leaving the existing Home/Court/Country/Library/Downloads translation import/export unchanged. Import skips existing cache filenames. ZIP entries are validated and size-limited.

The PDF Reader cache keys are based on document key, extracted text length/hash, and language; restored caches are reusable only if the same document and extracted text produce the same key. PDF documents are not included. Build/device testing not performed.

## v2.80.99

- Adds a persistent progress indicator immediately below Reader Mode controls.
- Shows an indeterminate loading indicator while the offline translation model is prepared/downloaded.
- Displays a percentage and completed/total segment count as PDF text is translated.
- Hides progress on completion, failure, returning to original English, switching out of Reader Mode, or closing the PDF.
- Reuses saved translations without displaying a redundant progress indicator.

Note: The percentage tracks translated text segments, not ML Kit model-download bytes.
Build not compiled or device-tested in this environment.

## v2.80.98

- Reader Mode automatically uses the language selected in Court HTML (global shared language, falling back to Court preference).
- Translation begins after all extractable PDF text is loaded, using the existing offline ML Kit engine and translation cache.
- English selection keeps original extracted text.
- Existing manual translation button remains available for override, and Reader Mode search highlighting remains in place.
- Language is read from app-private saved preferences even while the Court WebView is hidden.
- Original PDF and archive files remain unchanged.

Test: select French in Court, open a text-based multi-page PDF, enter Reader Mode, wait for extraction and verify automatic translation. Repeat offline after the language model has been downloaded. Test English and original PDF switching.

Not compiled or device-tested.

## v2.80.97

- Highlights all Reader Mode text matches in yellow; active match in orange.
- Previous/Next moves between matches and scrolls active match into view.
- Applies to original and translated Reader Mode text.
- Original PDF page search remains unchanged.
- Reader search clears when closed; changing modes closes the search panel.

Not compiled or device tested.

## v2.80.96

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

## v2.80.95

- Added a **Reader Mode / Original PDF** toggle in the integrated PDF viewer.
- Reader Mode extracts available text page-by-page and displays it in one vertically scrolling, selectable reading surface.
- Added A− and A+ controls to change Reader Mode font size.
- Kept existing original PDF renderer, search, zoom, page jump and bookmarks intact.
- Cancels pending reader extraction when the PDF is closed or replaced.

## Testing notes

- Android PDF text extraction depends on device/platform support (typically Android 15+). Image-only scanned PDFs have no extractable text unless OCR is added.
- Reader Mode is a **text-only preview**; PDF columns, tables, page geometry and formatting may not be preserved.
- The original PDF still displays one rendered page at a time; continuous *rendered-page* scrolling is not yet implemented.
- Very large extracted text is capped at roughly 2 million characters to protect memory.
- This is a source project for testing. No APK build or device testing has been performed in this environment.


## v2.81.12
- Fixed Reader Mode stuck at “Extracting document text…” due to stale language checks following the English/original split.

## v2.81.17
- PDF viewer defaults to Fit Width; zoom preserves aspect ratio with horizontal panning.
- Refreshed PDF navigation and control rows with rounded, system-aware styling.
- Reader extraction and translation unchanged.

## v2.81.25
- Test: unify Court and country outer backgrounds with Home cream palette without changing document cards or navigation.
