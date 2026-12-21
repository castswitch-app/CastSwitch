# Cast Tube Pods changelog

## v2.0.1 — Theme button-text fix
- **Fixed invisible button labels:** the Mono aesthetic sets the accent
  colour to white, but accent buttons (selected tab, Play, Surprise me,
  selected sort, Search, Donate…) always used white text — white-on-white
  pills with no readable label. Button text is now chosen automatically
  for contrast against its background (black on white/amber/green/blue
  accents, white on red/purple and dark buttons), in every theme and
  aesthetic combination.

## v2.0.0 — Sleep timer, aesthetics, smarter player, playback & matching fixes
- **⏰ Proper sleep timer** (player + Home): presets 5/10/15/20/30/45/60/90
  minutes, **custom minutes**, **pause at a set clock time**, or **end of
  episode**. It lives in the playback service, so it works with the screen
  off, shows time left in the player/notification, and a **default sleep
  timer** in Settings can start automatically on play.
- **🎨 Aesthetic options** in Settings, on top of colour themes: Studio
  (clean), Glass (soft/rounded), Bold (punchy borders), Midnight (deep) and
  Mono (black/white/grey) — corners, cards and contrast change instantly.
- **Smarter player:** buffering/loading status, time remaining, sleep-timer
  and favourite buttons, share, and older/newer episode navigation.
- **Playback fix (e.g. Alan Carr / Megaphone):** audio redirects are now
  resolved before playback with a proper user-agent, signed links are
  re-resolved and retried once on error, and failures now tell you instead
  of silently doing nothing. Feed parsing also handles more enclosure
  styles (media:content audio, Atom enclosure links, GUID audio URLs).
- **Better YouTube matching:** series/episode prefixes ("S11 EP15:") and
  "(Video Edition)" are stripped, guest-name and exact-title searches added,
  season/episode agreement boosts confidence, more known channels (Alan
  Carr's Life's A Beach Podcast and others), simpleText titles parsed, and
  a near-miss now offers "Is this the video?" instead of just failing.
## v1.9.0 — Settings, auto-downloads, backup & restore
- **⚙ Settings screen** (gear in the header): choose your **home page**
  (Home / Library / Downloads / Discover / Add / Settings), **colour theme**
  (red, purple, blue, green or amber on black, or light), default playback
  speed, default sort, new-episode notifications, auto video detection and
  refresh-on-open. The current tab is highlighted.
- **⬇ Automatic downloads:** keep the newest **1–4 episodes** (your choice)
  for **all podcasts or selected podcasts only**. Choose **when** — on the
  ~6-hourly new-episode check, when you open/refresh the app, or daily at a
  set time — and the **connection** (Wi-Fi only, any, charging only, or
  Wi-Fi + charging). Older auto-downloads beyond your chosen number are
  removed; manual downloads are never auto-deleted. Optional notification
  when episodes auto-download, plus "download now".
- **Offline downloads verified:** manual and automatic downloads now share
  one validated path — download to a partial file, check the server really
  returned audio, require a real file size, verify it is playable media,
  then save it. Broken downloads fall back to streaming instead of failing.
  Settings shows storage used and a **Verify offline downloads** check;
  Downloads shows episode count and space used.
- **🗑 Delete after finishing:** optional setting to remove an episode's
  offline file automatically once it completes (it is marked played too).
- **🧹 Clean-up reminder:** optional daily/weekly prompt at a time you set
  to clear downloaded episodes and save space, with a picker showing sizes
  and played status (played episodes pre-ticked, or delete played only).
- **💾 Backup & restore:** export one backup file with your subscriptions
  (OPML), settings, progress, favourites and play counts, then restore it
  (merge or replace) on this or a new phone. Plain OPML files can also be
  restored, and OPML-only export remains available.
- APK releases are now named with their version, e.g.
  `CastTubePods-v1.9.0.apk`.

## v1.8.0 — Faster, steadier, donation out of the way
- **Lag/crash fixes:** artwork is downsampled and kept in a bounded cache
  (full-size podcast images were exhausting memory); podcast pages show
  50 episodes at a time with "Show more" instead of building a row for
  every episode in huge feeds; dates/keys are cached instead of recomputed
  in every sort; saving happens debounced in the background instead of
  serialising everything on the UI thread; video scanning is throttled and
  badge refreshes are batched instead of rebuilding the screen per match;
  episode descriptions are trimmed; the sleep timer no longer gets
  cancelled by the player tick.
- **☕ Donation moved:** no more Donate button crowding the header or a
  support bar at the top of Home. There's now a clear support card at the
  foot of Home and Add / Import — obvious when you scroll there, never in
  the way of listening.

## v1.7.0 — Responsive: small phones, foldables & tablets
- **Adapts to your device width** (Material window-size classes):
  - **Small phones (<360dp):** compact header/tabs, shorter labels, sort
    chips in a 2×2 grid, episode actions in two tidy rows, mini-player
    drops the skip buttons so play stays big and reachable.
  - **Phones / foldable folded (<600dp):** the familiar single column.
  - **Foldable unfolded / small tablet (600–839dp):** two-column card
    grids for episodes, library, downloads, Discover and Add; player goes
    side-by-side (artwork left, controls right).
  - **Tablet (≥840dp):** content centred at a readable max width instead
    of stretching edge-to-edge, 2–3 column grids, larger artwork/type.
- **Live relayout:** unfold/fold, rotate or enter split-screen and the UI
  reflows instantly for the new width, keeping your screen and playback.
- Landscape phones get the side-by-side player too, so controls stay
  on-screen without scrolling.

## v1.6.0 — Notifications, recommendations & Surprise Me
- **🔔 New episode notifications:** Cast Tube Pods checks your subscribed
  feeds about every 6 hours (and after reboot) and notifies you when a new
  episode lands — tap to open and refresh. Toggle and "check now" in
  Add / Import. First check seeds silently, so no notification spam.
- **✨ Recommended for you** in Discover: personalised picks based on the
  podcasts you subscribe to (recurring themes/authors), excluding anything
  you already have, each with artwork and a one-tap Subscribe. New users
  get popular starter picks.
- **🎲 Surprise me** on Home and Discover: picks a random episode from your
  library — play the audio, watch the video if there is one, or roll again.


## v1.5.0 — Sort, search & useful extras
- **Sort your way:** 🆕 Latest, ➕ Recently added, 🔥 Most listened and
  🔤 A–Z — on Home (episodes), Library (podcasts) and Downloads. Your choice
  is remembered. Most-listened is based on your real play counts in the app.
- **Search** episodes and podcasts by title from Home, Library and Downloads.
- **⏯ Continue listening** row on Home for episodes you've started.
- **★ Favourites:** star episodes (⋯ menu) and filter Home to favourites.
- **⋯ Episode menu:** favourite, mark played/unplayed, reset progress,
  share episode, download/remove — played episodes get a ✓ badge.
- **⏰ Sleep timer** (15/30/45/60 minutes) and **📊 Stats** (podcasts,
  episodes, video matches, downloads, favourites, plays).
- **📤 Export OPML** — back up or move your subscriptions anywhere, to match
  the existing OPML import.


## v1.4.1 — Install fix
- Rebuilt for reliable sideloading: v1+v2+v3 signing schemes all enabled,
  16 KB zip alignment, explicit dex min-API, version bump so it installs
  cleanly over earlier builds. App name is now **Cast Tube Pods**.

## v1.4 — Automatic video detection
- **Finds the video version for you.** CastTube now searches YouTube (no API
  key needed) and matches episodes by title, channel and duration — so shows
  like *Guardian Football Weekly*, whose RSS feed never links the video, now
  get the red **▶ VIDEO AVAILABLE** badge automatically.
- Known-channel hints for popular video podcasts (Guardian Football, The Rest
  Is Football/Entertainment/History, Diary of a CEO, PowerfulJRE, Bad Friends,
  Kermode and Mayo, The Stacey West, Undr The Cosh, The Overlap and more), and
  the matched channel is *learned* per podcast so later episodes match better.
- Results are cached: matches forever, misses retried after 3 days (a manual
  **Find video** tap always searches fresh). Background scanning checks the
  latest episodes on Home and the newest 12 on each podcast page.
- Clips, trailers, highlights and Shorts are rejected when the audio episode
  is a full-length show; the manual YouTube / YouTube Music search fallback
  remains if nothing matches confidently.

## v1.3 — Tidy UI, obvious Now Playing
- Titles no longer wrap mid-word ("podca/sts"): single-line ellipsised titles
  everywhere, episode titles capped at two lines.
- Obvious red-outlined **▶ NOW PLAYING** mini-player with artwork and
  ↺10 / play-pause / 30↻ controls; tap to open the full player with big
  controls, seek bar and speed.
- YouTube / YouTube Music handoff always carries your exact live timestamp
  (`&t=123s`), and audio pauses at handoff so the position can't drift.

## v1.2 — (internal build)
- Player/UI iteration on the way to v1.3; not released separately.

## v1.1 — Background playback
- Foreground playback service: audio keeps playing with the screen off or the
  app backgrounded, with notification and lock-screen MediaSession controls
  (play/pause, ±skip, stop), Bluetooth/headset support and audio-focus
  handling (pauses for calls, ducks for notifications).

## v1.0 — First release
- Clean red/black Pocket Casts-style UI with the CastTube tube-TV logo.
- Subscribe by RSS, search/discover podcasts, **import OPML** to bring your
  library over from Pocket Casts, Apple Podcasts or AntennaPod.
- ▶ Video-available badge when a feed links a YouTube version; one tap
  continues on YouTube / YouTube Music at exactly the same timestamp.
- Share/open a YouTube link with CastTube to resume the **audio** at that
  timestamp — the switch works both ways.
- Offline downloads, playback speed (0.75–2×), skip −10s/+30s, resume
  positions, episode notes.
- Support development: https://buymeacoffee.com/casttubepodcasts ☕
