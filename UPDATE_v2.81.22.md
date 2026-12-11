# Veilocity Android v2.81.22 — Compact translation header test

Based on the tested v2.81.21 project.

- Removes reserved vertical space from the **Android-injected** translation controls on Home, Library, Downloads, and supported language pages by positioning the top-right Translate button as an overlay instead of a normal-flow row.
- Retains the Translate button and translation panel.
- Does **not** change the archive's own Court HTML/CSS or remove the Court page's native header, which may still reserve its own space. This is intentional to avoid hiding content or breaking existing archive documents.
- Keeps v2.81.21 edge-to-edge WebView, beige navigation, PDF aspect ratio, Reader Mode, search, bookmarks and automatic language detection.

Test Home, Court, Library and language pages. Confirm that the translation control is accessible and that no text is obscured. The Court HTML's native top header may require a separate page-specific adjustment.

Source-only test release; Android compilation and on-device verification pending.
