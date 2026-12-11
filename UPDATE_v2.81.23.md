# Veilocity Android v2.81.23 — Seamless header colour test

Based on v2.81.22. This is a targeted colour-only change to reduce the apparent seam between the persistent ARKHIVE title and the peach-coloured archive webpage header.

- Light theme: ARKHIVE title background and WebView underlay use the archive peach `#EAC3A1`.
- Dark theme: use a complementary warm brown `#352C25`.
- No HTML margins, WebView dimensions, injected translation button layout, PDF zoom, Reader Mode, or translation logic changed.

**Test:** open Home, Court, Library and language pages; inspect the boundary directly beneath ARKHIVE in light and dark modes. This blends the native title into the archive header; it does **not** remove whitespace authored inside a page's own HTML. APK build/device verification pending.
