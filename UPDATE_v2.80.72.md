# Veilocity Android v2.80.72 — Library and Downloads translation persistence fix

## Root cause
The HomeTranslationBridge.file() allowlist only accepted `veilocity.home.*` keys, but the Library and Downloads translation scripts use `veilocity.library.*` and `veilocity.downloads.*` keys. Consequently, their save and restore requests silently failed.

## Fix
Expand the private-file key allowlist to accept the three exact page families (home, library, downloads) for language preferences and translation caches. No other arbitrary file keys are permitted.

Home and Court translation UI and behaviour are unchanged.

## Test
Translate Downloads to a non-English language; confirm it reports saved, navigate away and return; confirm the saved view is restored. Repeat in Library. Existing Home and Court behaviour should remain unchanged.

Android compilation and device testing have not been performed.
