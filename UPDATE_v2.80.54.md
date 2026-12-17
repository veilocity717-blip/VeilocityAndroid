# v2.80.54 — XLSX time formatting correction

Fixes stray currency symbols appearing before formatted times (e.g. `$9:30:00 AM`). Date/time output now strips currency and quoted literal tokens before constructing the Java date/time display pattern, while numeric currency and accounting formatting remains unchanged. The viewer still reads each cell's own XLSX style reference. CSV support retained.

Validation: XlsxViewer.java compiled with javac; targeted formatting tests passed. Android APK was not built or device-tested.
