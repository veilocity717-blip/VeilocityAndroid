# Veilocity Android v2.80.73 — Translation backup and restore

Added a ⇅ toolbar action for exporting/importing saved Home, Court, Library and Downloads translations to a ZIP through Android's system document picker. Backup includes private translation JSON files, global translation cache files, and the app-level language preference. Import validates entry names, JSON, file sizes and backup format; matching translations are overwritten after confirmation. Existing archive originals are untouched.

Test on device before relying on the backup. No full Android build was performed in this environment.
