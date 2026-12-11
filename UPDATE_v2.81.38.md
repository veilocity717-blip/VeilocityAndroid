# v2.81.38 — Background-only cleanup test

Based on Chromium DevTools evidence of a gradient applied to `html, body` with `!important`.

- Replaces page-level gradient with a uniform neutral cream canvas.
- Makes only oversized background-bearing layout wrappers transparent.
- Preserves article bubbles, cards, panels, text, media, links, PDF and translation controls.
- Runs after each local HTML page load, including Home, Court, Country and Library.
- Does not edit original archive HTML files on disk.
- Existing long-press ARKHIVE diagnostics remain available.

Test: compare Home, Court, Country and Library; check light and dark system themes.
This is a source project, not a compiled APK. Gradle build not verified here.
