# Veilocity Android v2.80.52 — XLSX saved number formatting

The offline read-only XLSX preview now loads `xl/styles.xml`, resolves each cell's style index, and applies supported Excel built-in and custom number formats to numeric cells. Includes dates (1900 and 1904 date systems), time, elapsed time, currency symbols, accounting negative parentheses, percentages, grouping and decimal precision. CSV support from v2.80.51 is retained.

Limitations: this is a lightweight preview, not Excel's complete number-format engine. Complex conditional formats, locale-dependent tokens, fractional formats, some custom time/date patterns, visual styling and formula recalculation are not guaranteed. The workbook remains unchanged. An Android APK has not been built or tested on-device.
