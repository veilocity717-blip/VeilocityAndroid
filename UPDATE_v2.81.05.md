# Veilocity Android v2.81.05 — System Dark Mode for PDF Reader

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
