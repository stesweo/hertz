

## Ported from upstream BitChord
- Auto-play on Bluetooth (off by default): resumes when headphones or a speaker connect, unless you paused.
- Keep screen on while the player is open (off by default).
- Option to hide the drag handle at the top of the player.
- Haptic feedback switch; pause, resume and outside skips now buzz too (on by default).
- Library artists, albums and playlists pages: list view toggle, item count, and search that matches every word in any order.
- Lyrics: LRCLIB `[bg:]` backing vocals show under their line, and HTML entities are decoded.
- Redesigned queue: shuffle, repeat and autoplay pills over headed "continue playing" sections.
- Scrolling lyrics line under the artwork.
- Songs credited to several artists ask which one to open.
- "4:3 cover art" option for the full-bleed player (off by default).
- Karaoke (beta, off by default): a mic in the lyrics turns the vocals down; on fast phones drums, bass and instruments too. The model (up to 27 MB) is downloaded when first used.

## Unreleased (cont.)
- Liked songs and listening stats files are also rewritten every 15 minutes, even with the app closed.
- Removed liquid glass, animated cover art and the Listen Together setting.
- "Legacy" player theme replaced by "Black" (pure black player, saves energy on OLED).
- Direct volume control accelerates the longer a volume button is held.
- Artist pictures (and the cover search) now come from Spotify (anonymous web-player lookup, ported from FoamPlayer) instead of Deezer/iTunes.
- New app icon (adaptive + legacy + themed).
- Song menu: "Get sharper cover" fetches a Spotify cover now and says what happened. Liked songs backup is on by default (Documents/BitChord). Lighter silver, smaller-note app icon; monochrome welcome pages.
- Liked songs backup now saves in Music/BitChord (plus Documents). "Get sharper cover" no longer fails on the main thread and reports why a lookup found nothing. Background cover fetching pauses in battery saver.
- Liked songs backup: pick a folder in Settings and the liked songs/playlists are kept there; pick it again after a reinstall to get them back.
- Low-resolution covers on liked/playlist songs are replaced by sharper Spotify covers, saved on the device.
- Artists and playlists on this device can be given your own cover (three-dot menu: Change cover / Reset cover), now for every playlist too, with in-app cover search (iTunes/Deezer) or a gallery pick.
# Changelog (latest)

- Automix removed: toggle, art transition, mini-player transition, model download and performance settings are gone from Settings; Automix and its transitions stay off; the Automix model files are deleted. Crossfade slider is always shown.
- Upstream BitChord v1.10.1 fixes ported (audio / bit-perfect / USB, playback and crossfade queue handling, startup, log redaction, "Hide Lyrics Preview" label).
- Pop EQ preset sits directly below Spoken word; settings footer text removed.
- Check workflow publishes the small R8-shrunk APK.
