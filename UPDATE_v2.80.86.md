# v2.80.86 — Country HTML translation visibility fix

Country translation detection now supports `.html` and `.htm` pages within country archive folders, not just files literally named `index.html`. The Home, Court, Library and Downloads URLs are excluded. The translation UI is injected on visible commit and page finish, with one bounded follow-up check for pages that replace their body after initial load. Duplicate controls are prevented by the existing installed guard. Diagnostic URL and match results are logged under `VeilocityCountryTranslate`.

Based on v2.80.85, retaining v2.80.83 Home/Court fixes. Full Android build and device validation outstanding.
