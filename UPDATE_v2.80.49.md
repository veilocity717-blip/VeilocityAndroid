# Veilocity Android v2.80.49 — Archive language selection and multiple saved Court translations

- Expanded Court language selector to languages represented in the archive and supported by the bundled Google ML Kit translation engine.
- Each translated language now uses its own app-private cache file; translating a new language does not overwrite previously saved languages.
- Language options display ✓ Saved when an offline translation exists.
- View saved opens the selected language's translated Court page, including the introduction and table of contents.
- Delete language removes only the selected translation; other languages remain.
- Selected language is remembered.
- Languages not available in the installed ML Kit translation model are intentionally not shown (e.g., Cantonese as a distinct spoken language, Amharic, Bosnian, Mongolian, Nepali, Filipino, Zulu). Mandarin/Taiwan share the ML Kit Chinese code; regional output cannot be independently selected.
- Existing Court HTML, media and PDF viewers are unchanged.

Note: v2.80.48's single-language v2 cache is not migrated; translate each language once with v2.80.49 to save it in the new format.
