# v2.80.77 — Court manual-equivalent automatic restoration

Court automatic saved-translation restoration now invokes the exact existing **View saved** button handler, rather than a separate collect/apply polling loop. It is scheduled once 2.2 seconds after Court initialization and after the document is present, with a one-time readiness check. Multiple overlapping restoration scans and rapid retries are removed. The user can still tap View saved or Translate manually. No changes to Home, Library, Downloads, shared language settings or translation backup.

**Important:** The WebView DOM must still be processed on its UI thread; this is not a separate OS process or guaranteed priority interrupt. If the document is blocked by other JavaScript, the callback may still be delayed. Build/device testing pending.
