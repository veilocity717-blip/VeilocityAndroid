# v2.80.93 — Translate country contents headings and back-to-top labels

Based on working v2.80.92. Country translation now permits the standalone **TABLE OF CONTENTS** heading and **Return to top / Back to top** controls to be translated, while continuing to exclude the TOC entries, dates, country names and document-jump links. Translation still changes text nodes in place and preserves existing HTML/CSS and link destinations.

Country cache scope is incremented to `interface-only-v2` so previously saved translations from the narrower selection are not automatically applied to the new text selection. Translate each country-language pair once to populate its updated cache. Existing Home/Court/Library/Downloads behavior remains unchanged.

Note: The exceptions match the English labels shown above. Other localized heading/button wording can be added if examples are supplied. JavaScript syntax and ZIP integrity checked; full Android compilation/device testing not performed.
