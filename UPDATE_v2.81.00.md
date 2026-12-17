# v2.81.00 — Separate PDF Reader translation backups

Added two options to the existing **Saved translations** dialog: **Export with previously cached .pdf translations** and **Import with previously cached .pdf translations**. These actions export/import only the `pdf_reader_translations` cache, in a distinct ZIP format, leaving the existing Home/Court/Country/Library/Downloads translation import/export unchanged. Import skips existing cache filenames. ZIP entries are validated and size-limited.

The PDF Reader cache keys are based on document key, extracted text length/hash, and language; restored caches are reusable only if the same document and extracted text produce the same key. PDF documents are not included. Build/device testing not performed.
