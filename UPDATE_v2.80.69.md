# v2.80.69 — Home Original button fix

Removed calls to Court-only `cancelCourtRestore()` from Home translation handlers. The undefined function prevented the Home Original button and other controls from completing their actions. Home Original now calls its existing `restore()` function, which removes the saved-language overlay and restores English without retranslation. Court and layout are unchanged.

Full Android build and device testing not performed.
