# v2.80.46 — Dedicated Saved Court Translation View

- Retains the existing ML Kit Court translation engine and app-private cache.
- The **View saved** action now opens a separate, scrollable clone of the Court chatlog, populated from cached translated text. The original Court DOM is not modified by this operation.
- A sticky **Original Court** button closes the translated view.
- Reports the number of changed segments actually placed into the separate view.
- Preserves the original Court HTML and all other viewers.

Testing: translate and save Italian, restart, open Court, press View saved; check that the dedicated view contains Italian text and that links work.

Not compiled or device-tested.
