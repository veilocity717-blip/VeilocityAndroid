# v2.81.37 — HTML Theme Diagnostic Test

Based on v2.81.35 (before the bubble-only experiment).

## What changed
Long-press the **ARKHIVE** heading under the navigation toolbar to inspect the currently visible HTML page's background-producing elements. A read-only report shows selectors, computed background colours/images, shadows, rectangles, inline styles, and page URL. Use **Copy report** to share it.

This build intentionally does **not** strip additional styles or alter the original archive HTML. It is designed to identify which elements actually create the backdrop before attempting another visual fix.

## How to test
1. Build/install the project as usual.
2. Open English, scroll to a problem area, long-press **ARKHIVE**, then tap **Copy report**.
3. Repeat for Court, and optionally Home for comparison.
4. Share the copied diagnostic text along with screenshots.

## Notes
Reports may include local archive URLs and HTML class names. Review before sharing publicly. The report is also written to Android logcat under `VeilocityThemeDiagnostic`.
