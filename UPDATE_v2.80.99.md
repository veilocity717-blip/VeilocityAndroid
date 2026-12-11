# Veilocity Android v2.80.99 — PDF Reader translation progress

- Adds a persistent progress indicator immediately below Reader Mode controls.
- Shows an indeterminate loading indicator while the offline translation model is prepared/downloaded.
- Displays a percentage and completed/total segment count as PDF text is translated.
- Hides progress on completion, failure, returning to original English, switching out of Reader Mode, or closing the PDF.
- Reuses saved translations without displaying a redundant progress indicator.

Note: The percentage tracks translated text segments, not ML Kit model-download bytes.
Build not compiled or device-tested in this environment.
