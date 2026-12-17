# Veilocity Android v2.80.95 — Experimental PDF Reader Mode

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
