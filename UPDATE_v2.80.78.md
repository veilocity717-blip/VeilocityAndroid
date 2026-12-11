# v2.80.78 — Native Court restoration trigger

Android schedules a one-shot restoration 2 seconds after Court navigation begins, checks readiness, and invokes the existing View saved handler. Up to 12 short readiness retries avoid concurrent full-document scans. Previous JS auto trigger disabled. Manual translation and other pages unchanged. This is a native scheduler, not a separate OS process; WebView DOM work still runs on its JavaScript thread. Device testing required.
