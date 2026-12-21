<div align="center">

<img src="logo.png" alt="Pod Tube logo" width="160">

# Pod Tube

**Listen to the podcast. Watch the video. Never lose your place.**

Free via GitHub, with donations very much appreciated. An independent Android podcast app for people whose
podcasts live in two places at once: audio in a podcast app, and a full video
version on YouTube / YouTube Music.

[![Buy Me a Coffee](https://img.shields.io/badge/☕_Support_Pod_Tube-Buy_Me_a_Coffee-FFDD00?style=for-the-badge&logo=buymeacoffee&logoColor=black)](https://buymeacoffee.com/podtube)

</div>

## The idea

Plenty of great podcasts — *Guardian Football Weekly*, *The Rest Is Football*,
*The Diary of a CEO*, *Bad Friends* and loads more — publish a full video
version on YouTube, but podcast apps don't tell you it exists. So you either
miss the video, or you go hunting for it and scrub around trying to find where
you got to in the audio.

**Pod Tube fixes that, in both directions:**

- 🎧 **Listen as normal** — subscribe by RSS, search/discover shows, or
  **import your OPML** to bring your whole library over from Pocket Casts,
  Apple Podcasts or AntennaPod in one go.
- ▶️ **Video available? You'll know.** Pod Tube automatically detects
  when an episode has a video version on YouTube — even when the RSS feed
  never mentions it — and badges it in red: **▶ VIDEO AVAILABLE**.
- 📺 **One tap to watch, at exactly your timestamp.** Tap *Watch video* and
  pick YouTube or YouTube Music; it opens at the precise second you reached
  in the audio (`&t=123s`). No scrubbing, no guessing.
- 🎧 **And back again.** Share or open a YouTube / YouTube Music link with
  Pod Tube and it offers to resume the **audio** at that same timestamp —
  perfect for switching from the TV to a walk or the car.

## Features

- Clean Pocket Casts-style UI with an obvious **▶ NOW PLAYING** player
  (artwork, seek bar, ↺10s / play-pause / 30s↻, speed 0.75–2×, buffering
  status, time remaining, favourite/share, older/newer episode)
- **⏰ Sleep timer** — presets, custom minutes, pause at a set time, or end
  of episode; optional default that starts on play (Settings)
- **🎨 Themes** — tap 🎨 in the header: Spootiffy by default, 6 colour
  themes and 19 app looks including Pocket Smash, Aerial Pod, Spootiffy,
  Beeb Sounds and Beeb Beeb Sea; splash screen and hideable theme button
- **Automatic video detection** — matched on episode title, channel,
  **upload date and length**, and for close calls the video's spoken
  **transcript** is checked for distinctive episode phrases (guest,
  chapters, description phrases) as a confidence booster, so the video
  is found even when the YouTube title is completely different. Length matching allows for adverts
  dynamically inserted into RSS audio (which makes it longer than the
  video). Known-channel hints, per-podcast channel learning and caching
  included; clips/trailers/Shorts are filtered out. Wrong match? Change
  it once and the choice, channel and typical advert-length offset are
  remembered for next time. Matching also uses episode-description
  evidence, exact video length/upload time fetched for ambiguous
  candidates, and each podcast's learned advert offset. Caveat: because of
  those inserted adverts, matching can't be perfect and timestamps may
  drift slightly after an ad break. If a match ever needs picking by
  hand, the **"Which is the video?"** picker shows thumbnails, lengths,
  upload times and match reasons, best guess first — and your timestamp
  is always carried across. **🧪 Advanced advert detection**
  (experimental, on by default, Settings → Advanced) spots advert
  breaks from RSS chapters, episode notes and dynamic-advert feeds and
  allows for them at their real position when syncing audio ⇄ video
- **Offline downloads** for audio, with a Downloads tab — validated,
  playable files, storage totals and a verify check in Settings
- **🏠 Blended Home + tabs** — Home mixes Continue listening, the Latest
  feed and Discover recommendations, with separate **Continue** and
  **Latest** tabs at the top (scrollable on phones); episode dates read
  naturally ("6h ago", "3d ago", then the plain date after a month)
- **⚙ Settings** — default opening screen (Home blend, Continue, Latest
  or any other tab), colour theme (red/purple/blue/green/amber on
  black, or light), default speed/sort, notifications, video detection
- **⬇ Automatic downloads** — newest 1–4 episodes for all or selected
  podcasts, on the new-episode check, on open/refresh, or daily at a set
  time; Wi-Fi/charging conditions; older auto-downloads pruned
- **🧹 Storage clean-up** — optional delete-after-finishing and a
  daily/weekly reminder at your chosen time to clear downloads
- **💾 Backup & restore** — one file with subscriptions (OPML), settings,
  progress, favourites and play counts; merge or replace on restore
- **Background playback** — foreground service with notification and
  lock-screen MediaSession controls, Bluetooth/headset support, audio-focus
  handling
- Resume positions saved per episode, episode notes, tidy ellipsised titles
- **Sort** by 🆕 Latest, ➕ Recently added, 🔥 Most listened or 🔤 A–Z;
  **search** titles; ⏯ Continue listening; ★ favourites; ✓ mark played;
  📊 stats; share episodes; OPML **export** as well as import
- **🔔 New episode notifications** — feed refresh manual / on open / every 1–24 hours (Settings)
- **ℹ️ Episode details** — tap any episode for its full description,
  length, release date/time and matching detail (audio vs video length,
  advert offset, confidence); descriptions also expand in the player
- **✨ Recommended for you** in Discover, based on your subscriptions,
  with a **Details** view (podcast description, latest episodes with
  lengths/descriptions, play-latest preview) before you subscribe
- **🎲 Surprise me** — latest unplayed episode on Home; a popular
  taste-matched recommendation in Discover
- **🚗 Android Auto** — browse podcasts/episodes and play from the car
- **📶 Mobile-data control** — never allow or allow offline downloads
  over mobile data; manual downloads ask first
- **⬆ Share** podcasts/episodes with an app download link included
- **Responsive** — compact layout for small phones, two-column grids on
  foldables unfolded and tablets, centred max-width content on big
  screens, side-by-side player in landscape; reflows live on fold/unfold
- Android 8.0+ (API 26), small APK (~2.9 MB with ExoPlayer), no accounts, no tracking

## Download

Pod Tube is **free via GitHub**. Grab the latest **`PodTube-vX.Y.Z.apk`** (version in the filename) from this repo and install it (you may need
to allow "install from unknown apps"). Updates install straight over the top —
your subscriptions, downloads and positions are kept.

A free Google Play version is planned for people who prefer installing and
updating through Play, with an optional Supporter unlock. The GitHub version
will remain free and the core matching/timestamp handoff will stay free.

## Queue, favourites and updates

- **Up next queue** — add episodes, Play next, reorder/remove/clear; queued episodes play automatically.
- **Favourite podcasts** — star podcasts to steer Discover/Home suggestions.
- **Updates** — Pod Tube checks GitHub about once a day and has Settings → About → Check for update. When a newer version is available it downloads the APK **inside the app** (with progress), verifies it, and opens Android's installer for your confirmation — Android security prevents silent installs for sideloaded apps, so one tap is needed, but there's no need to go into GitHub. If Android needs the "install unknown apps" permission for Pod Tube, the app explains it and links to the setting. Installs over the top; your data is kept.
- **Battery** — a one-time first-run prompt offers unrestricted battery use so playback, new-episode checks and update checks aren't killed by battery optimisation; change it any time in Settings → About.

## Feedback, problems and ideas

Found a bug, a matching problem, or have an idea? Please use the
**[Pod Tube feedback forms](https://github.com/podtube-app/PodTube/issues/new/choose)**:

- **Report a problem** — crashes, playback, downloads or anything odd.
- **Matching problem** — wrong/no video found, poor suggestions or timestamp drift. Podcast/episode details and the correct YouTube link help hugely.
- **Suggest an idea** — features and improvements.
- **Request a supporter theme** — supporters can request their own named theme, colours and style, within reason.

GitHub issues are public, so please do not include personal details.

## Support development ☕

Pod Tube is free via GitHub and built independently. Donations are very
much appreciated. If it helps you move your
podcasts over — or just saves you scrubbing through YouTube looking for your
place — please consider supporting development:

<div align="center">

[![Buy Me a Coffee](https://img.shields.io/badge/☕_buymeacoffee.com%2Fpodtube-Donate-E50914?style=for-the-badge&logo=buymeacoffee&logoColor=white)](https://buymeacoffee.com/podtube)

</div>

## Build from source

```bash
./build-apk.sh
```

Needs JDK 17 + Android SDK build-tools 34 in `tools/` (see the script), or
open the project in Android Studio — Gradle files are included.

## Changelog

See [CHANGELOG.md](CHANGELOG.md) for what changed in each version.

## Building from source

Requirements: JDK 17 and the Android SDK (platform 34, build-tools 34).

```bash
git clone https://github.com/podtube-app/PodTube.git
cd PodTube
./gradlew assembleFdroidRelease   # F-Droid/IzzyOnDroid flavour, no self-update
./gradlew assembleGithubRelease   # GitHub flavour, in-app updater enabled
```

Unsigned release APKs are produced unless signing is configured via
environment variables (`PODTUBE_KEYSTORE`, `PODTUBE_KEYSTORE_PASSWORD`,
`PODTUBE_KEY_ALIAS`, `PODTUBE_KEY_PASSWORD`). No keystore or passwords
are stored in this repository.

The `fdroid` flavour omits `REQUEST_INSTALL_PACKAGES` and the in-app
self-updater; updates are handled by the F-Droid/IzzyOnDroid client.
The `github` flavour enables the in-app GitHub update check/download.

Cleartext (HTTP) traffic is permitted only for user-supplied podcast
RSS feeds, episode audio and artwork, some of which are still served
HTTP-only by third parties. Pod Tube's own service endpoints
(GitHub, YouTube, iTunes search, Buy Me a Coffee) are HTTPS.

## Licence

Pod Tube is free software licensed under **GPL-3.0-or-later** — see
[`LICENSE`](LICENSE). Third-party library notices are in
[`NOTICE.md`](NOTICE.md). Privacy policy: [`PRIVACY.md`](PRIVACY.md).
