# v2.81.02 — PDF Reader navigation and bookmarks (test)

- PDF previous/next and page-jump controls now navigate the reflowed Reader Mode.
- Reader bookmarks capture the first visible readable line as an editable title.
- Reader bookmarks support open, rename, and delete, separate from existing PDF page bookmarks.
- Reader bookmark positions are saved per document; original PDF bookmarks remain unchanged.

Known limitation: on previously translated Reader text, page locations may be approximate because ML Kit can translate or alter page separator text. The original English reader uses exact page markers. Bookmark offsets are most accurate in the language in which they were saved.

ZIP/source only; Android build and device validation outstanding.
