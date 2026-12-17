# v2.80.42 — Court translation regression repair

- Rebased on v2.80.40, retaining the previously working ML Kit translation engine.
- Court content collection now targets `.chatlog` and occurs after DOMContentLoaded, not the translation button or an incomplete early page.
- No 3,000-node limit; counts all Court text nodes (including long Court content).
- Restores completed translations and language preference from Android-private app files.
- Cache fingerprint invalidates translations when source text changes.
- Clear saved and Original English controls.
- Original Court HTML and attachment URLs unchanged; other viewers unchanged.

Build/device test not performed. On first translation allow time for all segments to complete before restarting. If any segment fails, the incomplete translation is not cached.
