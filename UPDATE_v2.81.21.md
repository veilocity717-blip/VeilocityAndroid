# Veilocity Android v2.81.21 — Edge-to-edge page spacing test

Based on v2.81.20 (working full beige navigation theme).

- Removed the 12 dp left/right padding from the Android root layout that exposed beige gutters around every HTML page and the PDF viewer.
- Preserved 12 dp inset around the top toolbar and Hide/Show controls by applying margins to those controls only.
- Left HTML content, PDF rendering/zoom, Reader Mode, language auto-detection, and navigation logic unchanged.
- Preserved Android system status/navigation bar insets.

Test Home, Court, Library, language pages and PDFs in light/dark mode. Look for edge-to-edge page content without beige side gutters. The webpage's own padding is intentionally retained.

Source-only test release: Android compilation and on-device verification pending.
