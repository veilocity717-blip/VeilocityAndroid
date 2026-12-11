# v2.81.41 — Source-matched Home palette test

Uses the actual supplied `index.html` palette, rather than approximations:

- Outer page background: Home gradient `#e5b894 → #f3d2af → #eac29e`.
- Archive heading/preamble: Home `.shell` colour `rgba(252,240,224,.93)`.
- Country post bubbles: Home `.card` colour `#fff6eb`, border `#e9cfb4`.
- Support boxes: Home side-note `#fff4e6`.
- Preserves Home itself, Android toolbar, links, videos and attachment widgets.
- Removes the aggressive all-element background clearing from v2.81.40.

## Testing

Open Home, English, and Court, scroll through posts, then switch system light/dark modes. Check that text, media and translated views remain legible.

This is an Android Studio source project, **not** a compiled or device-tested APK. Archive HTML files are not modified.
