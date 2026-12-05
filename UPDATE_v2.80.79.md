# v2.80.79 — Court translated-view image synchronization

Keep the working Android-native automatic translation restore from v2.80.78. When the translated Court view is cloned before archive images have populated, synchronize image source attributes from the original document into the translated clone. Preserve lazy loading for most images; prioritize the first six. Disconnect image observers when closing the translated view. The user can still manually reapply a translation.

This addresses the observed image timing race, but requires device verification. No Android APK build performed.
