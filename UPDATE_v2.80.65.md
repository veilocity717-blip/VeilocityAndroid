# Veilocity Android v2.80.65 — Court restoration reliability

- Wait for English Court content to stabilize, then retry saved translation restoration until it is actually displayed.
- Minimum 2-second settling period, bounded retries (approximately 16 seconds).
- Cancel pending restoration if the user manually selects or changes a translation.
- No simulated taps; no changes to Home translation or the Court panel appearance.
- All original archive files remain untouched.

Validation: JavaScript syntax and ZIP integrity checked. Android compilation and device testing not performed.
