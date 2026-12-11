# Veilocity Android v2.80.58 — Page-level translation preview

- Removed the separate native language dropdown above the navigation toolbar.
- Injected a matching “🌐 Translate with Google” control into the top-right of local HTML pages.
- Uses the existing Google ML Kit translator bridge for non-Court HTML text.
- Saves complete successful translations per HTML page and language in app-private files; restores saved translations offline.
- Preserves the Court page’s existing independent saved-language translation interface.
- Does not translate PDF content or spreadsheet cells; original archive files are never changed.
- Translation model download is required for first-time translation.
- This is a source preview; Android device build and UI testing are still required.
