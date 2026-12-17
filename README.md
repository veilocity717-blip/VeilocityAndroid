## v2.81.24 — Seam colour test

ARKHIVE title and the HTML backdrop behind Translate with Google now share the cream/beige (light) or warm brown (dark) palette. No changes to PDF rendering, Reader Mode or translation logic.

## v2.81.23 — Seamless archive header colour test

Matched the native ARKHIVE title/WebView underlay to the archive peach header (warm brown in dark mode), without changing page layout or the working PDF/Reader features. See `UPDATE_v2.81.23.md`.

## v2.81.22 — Compact translation header test

The injected top-right Translate control no longer reserves a full-width header row on supported pages. Court HTML-owned header spacing is preserved. See `UPDATE_v2.81.22.md`.

## v2.81.21 — Edge-to-edge archive content

Removed Android-owned 12 dp side gutters around the WebView/PDF viewport while preserving inset beige navigation controls. No changes to page HTML, PDF scaling, Reader Mode or translation. See `UPDATE_v2.81.21.md`.

> **Current test release: v2.81.20.** The archive-inspired beige/warm-brown theme now covers the entire native navigation area (top toolbar, show/hide controls, ARKHIVE heading and PDF controls). See `UPDATE_v2.81.20.md`.

# Veilocity Android — v2.81.20

Veilocity is an Android application for browsing an offline multilingual Arkhive of HTML pages, PDFs, images, videos and supporting documents. Archive volumes are downloaded separately from the application.

## Current release: v2.81.20

**v2.81.16 is a documentation and release-metadata update of the user-tested v2.81.15 source.** No Reader translation logic or other application behaviour was intentionally changed in this release.

### PDF viewer: fit-width default, proportional zoom and refreshed controls

- PDF pages open in **Fit Width** mode at 1×, using the actual viewer width.
- Zoom +/− scales width and height equally, maintaining the PDF page aspect ratio.
- At larger magnifications, horizontal and vertical scrolling remain available.
- The four-corner fit button returns to Fit Width.
- PDF page navigation, zoom, bookmarks and Reader controls now use rounded, outlined buttons and system-aware light/dark colours.
- Reader Mode translation and text extraction were not changed.

### PDF Reader Mode: automatic source-language detection

- Open a text-based PDF and enter **Reader Mode**.
- Open the translation menu and **tap the desired target language once**. There is no Continue button and no second source-language dialog.
- The app uses **ML Kit Language Identification** to detect the source language from extracted PDF text, then **ML Kit Translation** to translate into the selected language. This applies to **English and every other translation target**.
- **English** is named simply “English” and appears alphabetically in the language list.
- **Original PDF text** restores the unmodified extracted text.
- If the detected source already matches the target, Reader displays the original extracted text. If detection is unavailable or unsupported, it retains the original and reports the problem.
- Translation models may need an initial internet download. Scanned/image-only PDFs require extractable text to work in Reader Mode.

**User test result:** The v2.81.15 all-language auto-detection workflow was reported working on device. This v2.81.16 package has not been separately compiled or tested on device.

### Other existing features

- PDF text extraction, Reader Mode, page navigation and editable bookmarks.
- Reader text search and highlighting; saved Reader translations and their import/export controls.
- Reader Mode light/dark colours follow the Android system theme.
- Offline archive browsing and local HTML, media, Library and document previews (subject to format support).

## Installation and use

1. Open the project in Android Studio and build/install the debug APK, or use a compatible signed APK.
2. Download and extract the archive volumes separately into one parent folder (for example `/sdcard/Arkhive/`).
3. Select that parent folder in the app and grant Android's folder access permission.
4. Open a PDF, activate Reader Mode, and choose a translation target if needed.

The source ZIP is an Android Studio project, **not a prebuilt APK**. A compatible Android build toolchain is required; Gradle wrapper availability depends on the project contents.

## User guides

- [Integrated illustrated English user guide (PDF)](Documentation/User_Guides/Veilocity_Offline_User_Guide_v2.81.03_English.pdf)
- [User guide index and translation status](Documentation/User_Guides/README.md)

The integrated English PDF includes the icon-navigation reference. Other language editions are a separate, currently paused documentation translation task; **do not assume they are included in this ZIP**.

## Release history

- [v2.81.17 PDF viewer update](UPDATE_v2.81.17.md)
- [Changelog](CHANGELOG.md)
- [v2.81.16 documentation release](UPDATE_v2.81.16.md)
- [v2.81.15 all-language auto-detection](UPDATE_v2.81.15.md)
- [v2.81.14 English auto-detection](UPDATE_v2.81.14.md)
- [v2.81.12 Reader extraction fix](UPDATE_v2.81.12.md)
- [v2.81.05 Reader system dark mode](UPDATE_v2.81.05.md)

## Suggested Git commit

After extracting this project and copying it into your Git repository:

```bash
git add -A
git commit -m "feat(pdf): default to fit-width proportional zoom and refresh navigation theme"
git push origin main
```

Use your configured remote name instead of `origin` if different. The ZIP does not contain a new Git commit, and no remote repository has been modified.

## Earlier project documentation


# Veilocity Android v2.80.60 — Home translation save fix

This update is built from the **user-uploaded v2.80.58 project**, not v2.80.59 (which was not supplied). It incorporates the requested Home/Court-only translation restriction.

- Home page (`/files/index.html`): upper-right translation selector, per-language private offline save, saved-language restoration, and a verified save result.
- Court page: existing independent Court translation and save interface unchanged.
- Country, Library, and document pages: no new global translation control.
- Translation is on-demand, using ML Kit's English-source models. Automatic source-language detection is not included.
- Original files are never changed. Translation saving is only confirmed when the write succeeds.

**Testing:** Full Android Gradle build and device tests have not been run. Test the Home page with a short translation, close/reopen the app, select View saved, and confirm offline behavior. ML Kit model downloads require connectivity initially.

# Veilocity Android v2.80.58

**Page-level translation preview:** The toolbar language dropdown is removed. A matching “🌐 Translate with Google” control appears at the upper-right of local HTML pages. Non-Court HTML translations are cached per page and language in private app storage, with offline reuse after first translation. Court retains its existing saved-language controls. PDF and spreadsheet contents are not translated. See `UPDATE_v2.80.58.md`.

# VeilocityAndroid

**Veilocity — multilingual archive viewer for Android**  
**Version:** 2.80.58

VeilocityAndroid is an Android Studio project for browsing a locally stored multilingual archive of HTML pages, documents, images, and videos. The app displays its bundled homepage immediately, even without a selected archive folder. Select an Arkhive folder on your device to browse its HTML pages, documents, images, and videos offline using the WebView and native document controls.

> The app bundles starter homepage artwork and a download catalogue. Full country, Court, and Library archive content is supplied separately.

## Offline Word and Outlook previews (v2.80.40)

- `.docx`: offline, read-only extraction of paragraph text from Word XML (not pixel-perfect layout; tables are presented as text).
- `.msg`: offline, read-only Microsoft Outlook OLE email preview, including available headers, plain-text body, and attachment filenames. Attachments are not yet extracted/opened.
- `.doc`: recognized as a legacy Word OLE file; full text extraction is not yet supported and is explicitly reported rather than guessing document content.
- Existing `.wav`, other audio/video, PDF, HTML, XLSX, image, and archive handling is unchanged.
- Preview pages include basic text magnification. No network connection or external Office application is required.

## Offline XLSX and CSV spreadsheet previews (v2.80.55)

Place `.xlsx` and `.csv` files within the selected `Arkhive/1_Library/` folder, including subfolders. Open **Library** and select a file for an offline, read-only preview. No external spreadsheet application is required.

- **XLSX:** multiple worksheet tabs, horizontal and vertical scrolling, text and numeric values, and text search. The viewer reads saved per-cell number formats from the workbook to display dates, clock times, elapsed times, currencies, accounting negatives, percentages, thousands separators and decimal precision where supported. Time values should not inherit currency symbols. Formats are interpreted from the workbook's styles; complex custom formats may not be reproduced exactly.
- **CSV:** offline table preview of comma-separated data, including quoted fields and UTF-8 text. CSV does not store Excel cell-format metadata, so currency/date/time presentation is limited to the actual text in the file.
- **Limits:** XLSX previews are limited to 12 worksheets, 1,000 rows per worksheet, 80 columns, 50,000 populated cells and 120,000 displayed cells. Large workbooks may show a limit notice.
- **Not supported:** recalculating formulas, faithful chart/merged-cell rendering, legacy `.xls` or `.ods`. Files are never modified by the viewer.

## Release v2.80.55

This is a version and documentation update based on the user-tested v2.80.54 time/currency formatting fix. No additional viewer behavior changes are intended. Android `versionName` is now `2.80.55` and `versionCode` is `331`; generated APK filenames follow the configured version.

## Download Archives (MEGA)

Use the **Download Archives** button beside Contact and GitHub in VeilocityAndroid, or open the direct links below. The English Bundle includes English and Court content for a simplified setup.

### VeilocityAndroid with English Bundle
**Included:** English and Court archives  
**Download:** [https://mega.nz/folder/PHglWQgS#3tiuOKGQWo_W3ViS2na04Q](https://mega.nz/folder/PHglWQgS#3tiuOKGQWo_W3ViS2na04Q)

### VeilocityAndroid & PC Offline Frontend
**Included:** Android and PC offline frontend  
**Download:** [https://mega.nz/folder/IVo13S6D#noNLsVue5xmSCg9wbaaZAA](https://mega.nz/folder/IVo13S6D#noNLsVue5xmSCg9wbaaZAA)

### Court of Illusions
**Included:** Court of Illusions archive  
**Download:** [https://mega.nz/folder/cUllmLKB#LZAmfGupLr4RnC6HARe6Iw](https://mega.nz/folder/cUllmLKB#LZAmfGupLr4RnC6HARe6Iw)

### Volume 1
**Included:** Arabic, Bosnia, Bulgaria  
**Download:** [https://mega.nz/folder/DvZk3LDD#jlR6em7WKG1MuIvETs9-Dg](https://mega.nz/folder/DvZk3LDD#jlR6em7WKG1MuIvETs9-Dg)

### Volume 2
**Included:** French, German, Taiwan-Mandarin  
**Download:** [https://mega.nz/folder/e6hGRJrT#aowV_WD5DXNNabhuLRNKgA](https://mega.nz/folder/e6hGRJrT#aowV_WD5DXNNabhuLRNKgA)

### Volume 3
**Included:** Ethiopia, Korean, Türkiye, Ukrainian  
**Download:** [https://mega.nz/folder/2vpRiL7Y#GH2nJQz6dCg_cNeXGaP_6w](https://mega.nz/folder/2vpRiL7Y#GH2nJQz6dCg_cNeXGaP_6w)

### Volume 4
**Included:** Iran, Japan, Polish  
**Download:** [https://mega.nz/folder/Gu4HUZra#JIl85Uuev52Enbu6_M9iaA](https://mega.nz/folder/Gu4HUZra#JIl85Uuev52Enbu6_M9iaA)

### Volume 5
**Included:** English, Hebrew, Slovenia  
**Download:** [https://mega.nz/folder/8zhCUbAb#CNPaxsmqwrBGiL6VTZm1Pg](https://mega.nz/folder/8zhCUbAb#CNPaxsmqwrBGiL6VTZm1Pg)

### Volume 6
**Included:** Afrikaans, Greece, Hindi, Iceland  
**Download:** [https://mega.nz/folder/EqhjRZQD#REsKXwwW-UtJmTqSrX2EXg](https://mega.nz/folder/EqhjRZQD#REsKXwwW-UtJmTqSrX2EXg)

### Volume 7
**Included:** Cantonese, Danish, Thailand  
**Download:** [https://mega.nz/folder/IYMEVYgR#TXgEEP5kBlgGURh5hmRJgw](https://mega.nz/folder/IYMEVYgR#TXgEEP5kBlgGURh5hmRJgw)

### Volume 8
**Included:** Dutch, Italy, Vietnam  
**Download:** [https://mega.nz/folder/uvZB1ZwR#lCamVpOHDmKRObZ0MWeYnQ](https://mega.nz/folder/uvZB1ZwR#lCamVpOHDmKRObZ0MWeYnQ)

### Volume 9
**Included:** Nepal, Sweden, Taiwan, Zulu  
**Download:** [https://mega.nz/folder/hAUlFC6Q#E4SHZy0hFOXgFFfUPHy_Xg](https://mega.nz/folder/hAUlFC6Q#E4SHZy0hFOXgFFfUPHy_Xg)

### Volume 10
**Included:** Japan, Norwegian, Russia  
**Download:** [https://mega.nz/folder/G5gjGSjI#SYwDWOSt3Dx27Np0iy3Diw](https://mega.nz/folder/G5gjGSjI#SYwDWOSt3Dx27Np0iy3Diw)

### Volume 11
**Included:** Court of Illusions, Czech Republic, Georgia, Mongolia, Portuguese (Brazil), Romania  
**Download:** [https://mega.nz/folder/IYEVjCyD#AHtyxit0-0K7odi1tRZR8Q](https://mega.nz/folder/IYEVjCyD#AHtyxit0-0K7odi1tRZR8Q)

### Volume 12
**Included:** Albania, Spanish, Ukrainian  
**Download:** [https://mega.nz/folder/KoRSFLbK#BKiOgAo7XFqp2eIC8V1W1w](https://mega.nz/folder/KoRSFLbK#BKiOgAo7XFqp2eIC8V1W1w)

### Volume 13
**Included:** Mongolia, Philippines, Romania, Sweden  
**Download:** [https://mega.nz/folder/wJY2VJSY#KUqFBlrvW_TwZgim0XaeyQ](https://mega.nz/folder/wJY2VJSY#KUqFBlrvW_TwZgim0XaeyQ)

## Google Drive Downloads (Older Copies)

**Note:** These Google Drive archives are **not as current as the MEGA downloads above**. For the latest available collections, use MEGA first.

### Court of Illusions
**Download:** [https://drive.google.com/drive/folders/10nZ6r3ow37llZDy6O6JXmwQ1Y30JDtvU?usp=sharing](https://drive.google.com/drive/folders/10nZ6r3ow37llZDy6O6JXmwQ1Y30JDtvU?usp=sharing)

### Additional archive downloads
**Download:** [https://drive.google.com/drive/folders/1-ITJtqt2EpUfz6eDd1i8JW6zalth44Ed?usp=sharing](https://drive.google.com/drive/folders/1-ITJtqt2EpUfz6eDd1i8JW6zalth44Ed?usp=sharing)


### Simple setup and additional countries

The **VeilocityAndroid with English Bundle** is the easiest starting point: it already contains the **English** and **Court of Illusions** archives in the `Arkhive` folder. Copy the extracted `Arkhive` folder to the root of Android shared internal storage, commonly shown as `/sdcard/Arkhive/`. Open VeilocityAndroid, select the **Arkhive** folder using the Android folder picker, and grant access.

To expand your archive, download other countries from the volumes above and place their country folders alongside the existing English and Court folders **inside the same `Arkhive` root**. Preserve each folder's internal HTML and media paths, and use the app's Refresh control after adding content. You can also select an archive folder stored elsewhere on your device.

The archive files are usable offline after copying them to the device; opening MEGA download links requires an internet connection.


## Features

- **Offline archive browsing:** Select an archive root folder using Android's system folder picker. The app reads files through the Storage Access Framework.
- **Bundled homepage:** Displays the Veilocity landing page, artwork, and downloads without requiring a selected archive folder. Available country folders are discovered after folder selection; missing manifests can be generated in memory.
- **Contextual setup guidance:** When no Arkhive folder is selected, the Download Country Archives card shows the folder-picker guidance and button. The guidance disappears once a folder is selected; the toolbar picker remains available.
- **Court and Library empty states:** Missing Court and Library content is explained with consistent styled pages rather than a raw missing-file error.
- **Floating Find panels:** Compact, draggable search panels for HTML and searchable PDF documents; PDF search navigates matching pages.
- **HTML navigation:** Home, Back, Forward, Refresh, search within a page, and scroll-to-top/bottom controls.
- **Native PDF viewer:** Page navigation, zoom, text search, and per-document bookmarks.
- **Unified image viewer:** Opens local archive images with filename display, Zoom Out, Fit, Zoom In, zoom percentage, and touch zoom/pan controls.
- **Court and country images:** Supports the shared image viewer across archive pages while preserving clickable country flags and Back navigation with scroll-position restoration.
- **Video playback:** Click-to-load video placeholders reduce automatic media loading. Playback supports local byte-range requests and pauses other HTML5 videos on the same page.
- **Compact native controls:** Collapsible navigation toolbar and subtly rounded buttons.
- **Download Archives page:** A dedicated page provides MEGA links to the English Bundle, PC frontend, Court archive, and Volumes 1–13. External download links require internet access.
- **Local-first:** Archive files are served to the embedded WebView through an app-local HTTP server. The app does not require a hosted archive.

## Requirements

- Android Studio with an Android SDK supporting **compileSdk 35**
- Android device running **Android 8.0 (API 26)** or newer
- An archive folder copied to the device for offline Court, Library, and country content (not required to display the bundled homepage)

The Android project uses the application ID `org.veilocity.arkhive` and Android Studio project name `VeilocityAndroid`.

## Build from source

1. Clone or download this repository.
2. Open the **`VeilocityAndroid`** project folder in Android Studio (the folder containing `settings.gradle`).
3. Allow Gradle to sync and install any required SDK components.
4. Build a debug APK for testing, or use **Build → Generate Signed Bundle / APK** for a release APK.
5. For app updates, sign release builds using the same signing key as earlier releases.

Expected release APK name: **`Veilocity-v2.8.10-release.apk`** (subject to the project’s release build configuration).

> This repository does not include a prebuilt APK or signing credentials. The source archive was inspected, but a full Android build and device test have not been performed in this environment.

## Set up your offline archive

1. Download the **VeilocityAndroid with English Bundle** from MEGA and extract it. The included `Arkhive` folder already contains the English and Court archives.
2. Copy the complete `Arkhive` folder to the root of your Android internal storage, for example **`/sdcard/Arkhive/`**, preserving its subfolders and companion asset directories.
3. Optionally download additional country/language volumes from MEGA and add their archive folders alongside English and Court within `Arkhive` (do not nest an extra `Arkhive` folder).
4. Open Veilocity and tap the **folder selection** control (`▣`).
5. Select the **`Arkhive` root**, not an individual language or document folder, and grant access.
6. Browse the landing page; after adding or replacing archive content, use Refresh to update the listings.

Example structure:

```text
/sdcard/Arkhive/
├── index.html                    # Optional custom landing page
├── logo.png                      # Optional archive logo
├── archives.js                   # Optional pre-generated listing
├── court-of-illusions-trafficking/
│   ├── ENGLISH - Court.html
│   └── ENGLISH - Court.html_Files/
│       ├── screenshot-example-1234.png
│       └── document-example-5678.pdf
├── English v101/                 # Example language folder; version may vary
├── 1_Library/
└── [additional country/language folders]/
```

**Important:** HTML exports often refer to companion folders such as `ENGLISH - Court.html_Files`. Keep the HTML file and its matching asset folder together, with their original filenames. The display name of an attachment can differ from its actual stored filename.

### Is a PC manifest-generation script required?

**No.** The Android app can generate basic archive listings/manifests in memory. The included Python scripts are optional utilities for preparing a standalone desktop/browser archive or pre-generating metadata. They are not required for normal Android use.

## Privacy and connectivity

The app primarily reads the folder you explicitly select. It serves archive files to its own WebView through a localhost HTTP endpoint (`127.0.0.1`); that does **not** mean the archive is uploaded to a public web server. HTML pages may nevertheless contain external links or resources, so offline availability depends on the archive's contents.

## Known limitations

- Very large HTML pages and media-heavy archives may still strain Android WebView memory.
- Local video playback depends on formats/codecs supported by the device's Android WebView.
- Some Android document providers may not support efficient random access or report file sizes, which can affect video seeking.
- Verify image navigation and external download links on your target device before publishing a release APK.

## Project layout

```text
VeilocityAndroid/
├── app/
│   ├── src/main/java/org/veilocity/arkhive/MainActivity.java
│   ├── src/main/assets/
│   └── build.gradle
├── settings.gradle
├── build.gradle
├── README.md
└── [optional archive preparation scripts and historical notes]
```

## Version

**2.80.32** — Prevent duplicate Download Archives links in the left sidebar on both bundled and selected-folder homepages. Retain one link regardless of archive-folder selection; preserve the separate country-download notice.

**2.80.31** — Render PDF search highlighting in a separate transparent overlay above the PDF page. The overlay follows page zoom and scrolling, uses Android PDF search geometry when available, and falls back to extractable text bounds. The PDF file and bitmap remain unchanged.

**2.8.29** — Highlight PDF search matches in translucent yellow on rendered pages (Android 15+ with selectable text). Highlights follow Find navigation and clear when Find closes.

**2.8.27** — Floating, draggable Go to Page panel matching Find styling, with page-range validation and current-page prefill.

**2.8.26** — Bundled homepage, contextual archive setup guidance, consistent Court and Library empty states, and floating HTML/PDF search.

## License

No open-source license is specified in this project. If you intend others to reuse, modify, or redistribute the code, add an appropriate `LICENSE` file before publishing.


## Image viewer return fix (v2.8.10)

When opening a local image from a section of an indexed HTML archive, the Android viewer now saves the active section and scroll offset. Returning with Back restores the section and position even if WebView reconstructs the document.

## v2.8.10 image overlay

Archive images now open in a full-screen overlay on top of the existing HTML page. Use the top-right X or Android Back to dismiss, preserving the original page and scroll position without a reload. Zoom, Fit and pinch gestures are available.


## v2.8.10 image overlay routing fix

Archive image links now use the same in-page overlay across HTML archives and generated Library pages. The WebView main-frame image fallback invokes the overlay instead of navigating to a separate image-viewer document. Close with X or Android Back; the underlying document stays loaded.


## v2.8.10 image overlay improvements

- Full directional panning, including beyond the image boundaries.
- Separate toolbar above the photo, with Fit, zoom and close controls.
- Pointer-event drag/pinch handling, async image decoding, and no underlying document reload.
- Existing inline archive images and local image routing preserved.


## v2.8.12 Fold5 overlay layout correction

The photo overlay now sizes itself to the visible viewport, including foldable screen changes, and reserves extra inset space for the close/zoom toolbar. It retains the existing Court image cache and panning.


## v2.8.16 — Country image overlay fit/pan correction

The image overlay uses a viewport-sized image canvas with `object-fit: contain`, so country and Court images begin centered and fully visible, and drag/zoom transforms are independent of original image dimensions. The original page remains loaded beneath the overlay.

### v2.8.29 — PDF search highlight compatibility
- Support integer and floating-point PDF text bounds.
- Highlight matches across adjacent PDF text runs where coordinates are available.
- Log highlight extraction errors for troubleshooting instead of suppressing them.

### v2.80.35 — Spreadsheet zoom controls
- Added zoom-out, zoom-in, 50–200% slider and reset controls to the offline XLSX viewer.
- Added two-finger pinch zoom over spreadsheet grids, preserving worksheet tabs and scrolling.
- Zoom level persists when switching worksheets; workbook remains read-only.

### v2.80.34 — Android XLSX XML compatibility fix

- Avoid crashing when Android XML parsers do not support optional Xerces security features.
- Reject DTDs and external XML entity resolution while reading OOXML parts.
- Keep offline read-only XLSX viewing and existing PDF/HTML features unchanged.

## v2.80.40 — Court-only in-app translation

The installed `ENGLISH - Court.html` page now has a floating language selector backed by Google ML Kit on-device translation. The first use of each language requires an internet connection to download its model; subsequent use can be offline. Translation affects visible Court HTML text only, never archive files or attachment URLs. Original English can be restored. Translation is machine-generated and should not be relied upon as an authoritative legal translation. Large pages may take time and complex dynamic content may not be covered. All other HTML pages and document/audio viewers are unchanged.


## CSV support (v2.80.51)

Place `.csv` files in `1_Library` or its subfolders. Tap to open a read-only offline table preview. UTF-8 CSV with quoted fields is supported; the source file is not modified.


## v2.80.61 — Saved Home translations indicator

The Home page language dropdown now shows **✓ Saved** next to languages whose translated page content is confirmed in persistent local storage. The labels refresh when opening the selector and immediately after a successful save. The Court translation system remains unchanged; country pages do not show the global translation selector.


## v2.80.62 translation interface
Home and Court use matching bottom translation panels, with separate saved-language preferences and offline translations. The last viewed saved language is restored on reopening each page. Country pages do not show the global translator.

### v2.80.63 — Home translation button and Court English-first restoration
- Home displays the Court-style **Translate with Google** button at the upper-right; it opens the existing bottom translation panel.
- Court now waits for the original English page to finish rendering before initializing translation and restoring the last saved language.
- Last-used saved languages remain separate for Home and Court.
- Country pages remain unchanged.
- No source documents are modified.

### v2.80.64 — Home/Court translation controls and Court restoration
- Home translation trigger now uses compact Court-style upper-right spacing and appearance.
- Translate with Google opens the bottom translation panel, including from saved-translation overlays.
- Court waits for the original English document's text structure to stabilize before restoring the last saved language.
- Independent Home/Court language storage, saved indicators, CSV/XLSX/PDF viewers and country-page restrictions remain intact.
- No original archive documents are modified.
- Full Android compilation and device testing are still required.

### v2.80.65 — Court automatic restore reliability
Court waits for stable English content and retries loading the last saved language until successful or timed out. Manual language actions cancel pending automatic restoration. Home translation and viewer features are unchanged.

### v2.80.66
Court automatic saved-language restoration uses bounded retries without the strict content-stability gate.

### v2.80.67 — Minimal translation panel layout
Court panel centered along the bottom; Home panel initially hidden until top-right translation button is tapped. No floating or draggable UI.

### v2.80.68
Home translation panel is centered at the bottom, matching Court; it stays hidden until opened.

### v2.80.69
Fixed Home Original action by removing invalid Court-only cancellation calls. Home and Court panels remain bottom-centered.

### v2.80.70
Home Delete now deletes the selected saved language and returns to English without deleting other saved translations.

### v2.80.71
The top-right Translate with Google button now appears on Home, Library folder browsers and Download Archives. Each section stores translations independently; panels open only when tapped.

### v2.80.72 — Downloads and Library translation save/restore
Fixed the Android translation storage allowlist so Library and Downloads can persist their own saved translations and language selections. Home and Court unchanged.

### v2.80.74 — Translation backup import fix
Accepts JSON string language preference files alongside JSON object translation caches when importing v2.80.73 backup ZIPs.

### v2.80.75
Home, Court, Library and Downloads share the last selected translation language, applying independently saved translations when available.

### v2.80.75
Home, Court, Library and Downloads share the last selected translation language, applying independently saved translations when available.

### v2.80.75
Home, Court, Library and Downloads share the last selected translation language, applying independently saved translations when available.

### v2.80.76 — Court auto-restore responsiveness
Reduced competing full-document scans during Court startup and prioritized a single saved-language restoration after the first painted frame. Manual controls remain available.

### v2.81.12 Reader fix
Reader text extraction now uses the `Original PDF text` state; English remains a separate translation target. See `UPDATE_v2.81.12.md`.


### v2.81.18 PDF aspect-ratio test

- Restores aspect-preserving PDF image display (`FIT_CENTER`) instead of `FIT_XY`.
- Sets both the page container and its image to the same dimensions computed from one zoom scale.
- Fit Width remains the default; the four-corner button restores Fit Width.
- Zoom buttons continue to scale width and height together. Horizontal scrolling remains available for enlarged pages.
- Keeps the v2.81.17 rounded PDF toolbar and existing Reader translation features.
- Test with the same Gmail PDF in portrait and landscape; verify circular logos and text are not stretched.
