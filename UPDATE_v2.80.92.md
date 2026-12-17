# v2.80.92 — Country index interface-only translation

Based on uploaded v2.80.91. Country translation excludes Table of Contents areas, document-jump links and entries, and standalone country names. Other text, including contact and donation descriptions, remains eligible. Translations update text nodes in place; existing styling, link targets and country index HTML files remain unchanged. The saved translation format now has `scope: interface-only-v1`, so old full-page caches are not applied to the reduced text set. Previously saved full-page country translations need to be regenerated. Shared language selection and Home/Court/Library/Downloads behavior are unchanged.

Detection is heuristic: inspect a real country page to verify that its TOC structure is excluded. Android compilation/device testing have not been performed.
