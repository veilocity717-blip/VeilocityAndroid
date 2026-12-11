# v2.80.76 — Court automatic restoration scheduling

Court-only change. Prioritize the saved-language restore shortly after Court page load, after a rendered frame. Remove the expensive initial full-document text collection, postpone scanning all saved-language labels, and avoid the repeated 300 ms full-page scans/clones that could block the WebView. Retry at 1.4-second intervals only when a saved translation exists, and stop on success or a manual language change. Log the successful restoration time in the WebView JavaScript console.

Home, Library, Downloads, shared language preference, import/export, and translation panel layouts are unchanged. The previously observed Court timing issue should be tested on-device; a full Android build was not run here.
