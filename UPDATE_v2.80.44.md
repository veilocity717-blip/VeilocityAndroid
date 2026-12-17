# Veilocity Android v2.80.44 — Manual Court translation viewing

Adds a **View saved** button that applies cached translations on demand after the Court page loads, and an **Original** button to return to English without deleting the cache. Automatic translation restoration is disabled to avoid misleading success notices. Existing native ML Kit translation and private app storage are retained. Cache must match the source text signature and selected language.

Testing: translate Italian completely, leave and reenter Court, select Italian and tap View saved. If content differs, use Clear saved then Translate again. Android build/device verification still required.
