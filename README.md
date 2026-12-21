<div align="center">

<img src="logo.png" alt="Cast Tube Pods logo" width="160">

# Cast Tube Pods

**Listen to the podcast. Watch the video. Never lose your place.**

A free, independent Android podcast app for people whose
podcasts live in two places at once: audio in a podcast app, and a full video
version on YouTube / YouTube Music.

[![Buy Me a Coffee](https://img.shields.io/badge/☕_Support_Cast_Tube_Pods-Buy_Me_a_Coffee-FFDD00?style=for-the-badge&logo=buymeacoffee&logoColor=black)](https://buymeacoffee.com/casttubepodcasts)

</div>

## The idea

Plenty of great podcasts — *Guardian Football Weekly*, *The Rest Is Football*,
*The Diary of a CEO*, *Bad Friends* and loads more — publish a full video
version on YouTube, but podcast apps don't tell you it exists. So you either
miss the video, or you go hunting for it and scrub around trying to find where
you got to in the audio.

**Cast Tube Pods fixes that, in both directions:**

- 🎧 **Listen as normal** — subscribe by RSS, search/discover shows, or
  **import your OPML** to bring your whole library over from Pocket Casts,
  Apple Podcasts or AntennaPod in one go.
- ▶️ **Video available? You'll know.** Cast Tube Pods automatically detects
  when an episode has a video version on YouTube — even when the RSS feed
  never mentions it — and badges it in red: **▶ VIDEO AVAILABLE**.
- 📺 **One tap to watch, at exactly your timestamp.** Tap *Watch video* and
  pick YouTube or YouTube Music; it opens at the precise second you reached
  in the audio (`&t=123s`). No scrubbing, no guessing.
- 🎧 **And back again.** Share or open a YouTube / YouTube Music link with
  Cast Tube Pods and it offers to resume the **audio** at that same timestamp —
  perfect for switching from the TV to a walk or the car.

## Features

- Clean Pocket Casts-style UI with an obvious **▶ NOW PLAYING** player
  (artwork, seek bar, ↺10s / play-pause / 30s↻, speed 0.75–2×, buffering
  status, time remaining, favourite/share, older/newer episode)
- **⏰ Sleep timer** — presets, custom minutes, pause at a set time, or end
  of episode; optional default that starts on play (Settings)
- **🎨 Themes** — tap 🎨 in the header: red & black by default, 6 colour
  themes and 18 app looks including Pocket Smash, Aerial Pod and Spootiffy
  of colour themes
- **Automatic video detection** — matched on episode title, channel,
  **upload date and length**, so the video is found even when the YouTube
  title is completely different. Length matching allows for adverts
  dynamically inserted into RSS audio (which makes it longer than the
  video). Known-channel hints, per-podcast channel learning and caching
  included; clips/trailers/Shorts are filtered out. Caveat: because of
  those inserted adverts, matching can't be perfect and timestamps may
  drift slightly after an ad break
- **Offline downloads** for audio, with a Downloads tab — validated,
  playable files, storage totals and a verify check in Settings
- **⚙ Settings** — home page, colour theme (red/purple/blue/green/amber on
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
- **🔔 New episode notifications** — feeds checked about every 6 hours
- **✨ Recommended for you** in Discover, based on your subscriptions
- **🎲 Surprise me** — a random episode from your library, audio or video
- **Responsive** — compact layout for small phones, two-column grids on
  foldables unfolded and tablets, centred max-width content on big
  screens, side-by-side player in landscape; reflows live on fold/unfold
- Android 8.0+ (API 26), tiny APK (~300 KB), no accounts, no tracking

## Download

Grab the latest **`CastTubePods-vX.Y.Z.apk`** (version in the filename) from this repo and install it (you may need
to allow "install from unknown apps"). Updates install straight over the top —
your subscriptions, downloads and positions are kept.

## Support development ☕

Cast Tube Pods is free and built independently. If it helps you move your
podcasts over — or just saves you scrubbing through YouTube looking for your
place — please consider supporting development:

<div align="center">

[![Buy Me a Coffee](https://img.shields.io/badge/☕_buymeacoffee.com%2Fcasttubepodcasts-Donate-E50914?style=for-the-badge&logo=buymeacoffee&logoColor=white)](https://buymeacoffee.com/casttubepodcasts)

</div>

## Build from source

```bash
./build-apk.sh
```

Needs JDK 17 + Android SDK build-tools 34 in `tools/` (see the script), or
open the project in Android Studio — Gradle files are included.

## Changelog

See [CHANGELOG.md](CHANGELOG.md) for what changed in each version.
