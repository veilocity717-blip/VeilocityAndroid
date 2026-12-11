# v2.81.44 — Native navigation translation test

- Page-level **Translate with Google** triggers are hidden on Home, Court (where controlled by the app), country archive, Library, and Downloads.
- Use the existing **⇅** navigation button to open **Translation & backups**. Select **Translate current page** to open the existing translation panel.
- The **Saved translation backups** action remains accessible through the same button.
- Existing saved translations, models, PDF Reader translation and cache formats remain unchanged.
- Diagnostic goal: check whether removing the page-level translation control eliminates the thin seam and corner artifact.

Note: The archive's own HTML may contain external Google Translate links independent of the app-injected controls. Those are not modified in the archive files.
