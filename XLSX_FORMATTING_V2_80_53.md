# XLSX formatting correction — v2.80.53

- Distinguishes date/time format tokens from literal currency labels and locale markers.
- Continues applying each cell's own style index and `xl/styles.xml` number format.
- Preserves CSV support and existing read-only/offline viewers.
- Tested classification against the supplied Google Timeline workbook's custom time/date format codes and currency-label regression cases.
- Source-only package; Android APK compilation and device testing still required.
