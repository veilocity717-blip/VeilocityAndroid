# v2.80.94 — Translate country Table of Contents heading

Fixes country TOC headings that use styled div/strong rather than h1–h6. The exact TABLE OF CONTENTS or CONTENTS text is now eligible for translation regardless of element tag, while the surrounding TOC entries, dates, and jump links remain protected. Return-to-top labels remain eligible. Cache scope is incremented to interface-only-v3 so a previous v2 translation that omitted the heading is not automatically reused; translate once to regenerate the saved version. No changes to Home, Court, Library, or Downloads.

JavaScript syntax and ZIP integrity checked; Android compilation/device testing outstanding.
