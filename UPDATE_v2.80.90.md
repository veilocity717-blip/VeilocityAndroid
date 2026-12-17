# v2.80.90 — Unified country language selector

The country translation destination dropdown now matches the Court and Home language names and order, including Mandarin/Taiwan, Cantonese approximation, Persian (Iran) and Portuguese (Brazil). The first entry is **Original [source language]** and always restores the country page's own language, rather than assuming English. Saved translations display **✓ Saved** only for languages cached for that country page and source/target combination. The shared language setting continues to synchronize with other pages, and selecting Original synchronizes the actual source language. The country DOM text replacement and existing page layout are unchanged.

Validation: country JS syntax and ZIP integrity. Android build and on-device testing outstanding.
