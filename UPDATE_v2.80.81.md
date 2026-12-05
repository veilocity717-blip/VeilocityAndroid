# v2.80.81 — Early Home translation initialization

Based on working v2.80.79. Home-family translation UI now installs at WebView onPageCommitVisible instead of waiting for onPageFinished (images and other resources). Existing onPageFinished fallback, shared language preference, and translation cache are unchanged. Court restoration and image fixes are unchanged. No full Android build/device test performed.
