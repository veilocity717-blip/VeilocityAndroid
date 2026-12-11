# Veilocity Android v2.81.18 — PDF Aspect Ratio Test

Based on v2.81.17. Fixes PDF distortion by replacing ImageView FIT_XY with FIT_CENTER and giving the image explicit width and height matching the page container, calculated with one scale factor. The rounded navigation theme is unchanged.

Test: open a PDF, compare text proportions at fit width, tap + twice and pan horizontally, then tap Fit Width. Check portrait and landscape. This project has not been compiled or tested on Android hardware.

Suggested commit: `fix(pdf): preserve page aspect ratio at all zoom levels (v2.81.18)`
