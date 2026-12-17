# v2.80.85 — Country Translate button injection fix

Fixes an escaping error in v2.80.84 that caused the injected country translation JavaScript to contain literal `\\n` tokens rather than line breaks. This prevented the entire script from executing, including creating the button. The country translation feature is otherwise unchanged. Based on v2.80.84, which was based on stable v2.80.83. Android device/build validation remains outstanding.
