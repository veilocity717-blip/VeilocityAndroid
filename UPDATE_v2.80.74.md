# Veilocity Android v2.80.74 — Translation import fix

Fixes import error `Value en of type java.lang.String cannot be converted to JSONObject`. Language preferences are JSON string scalars; translation caches and manifest are JSON objects. Existing v2.80.73 export ZIPs remain compatible, and validation happens before writing any files. No change to export, translation interfaces or archive originals.

Android compilation/device test not performed.
