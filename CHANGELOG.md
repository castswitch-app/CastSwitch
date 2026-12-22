## v2.47.0
- Android Auto sections: Latest, Favourites, Downloads, Continue, Library. Match persistence and play/pause fixes.

## v2.41.0
- Consolidated matching/UI update: multi-signal scoring, channel XML/UULF-first discovery, background pre-matching, stable match memory, audio-only detection, Watch & Link launch fix, bottom navigation, compact cards, mini-player YouTube handoff, chapter/sync-offset timestamp alignment, playback stall watchdog.

## v2.30.0
- Consolidated: Podnews/channel discovery retry on manual Find, whole-token brand match, learned channel hint, native-video alternate preference/reset, playback stall watchdog + current-position retry/download fallback, search in Add, HLS native video.

## v2.29.0
- Matching fix for channels like Podnews: distinctive brand-token channel discovery (Podnews Daily -> Podnews podcasting news, @podnews handle), exact episode-title query first on manual Find, manual Find bypasses search backoff once. Native RSS video in feed takes priority.

## v2.28.0
- Search podcasts added to Add / Import as well as Discover.

## v2.27.0
- Native RSS video also recognises HLS alternateEnclosure (application/x-mpegURL / .m3u8).

## v2.26.0
- Native RSS video: recognises video enclosures, Podcasting 2.0 alternateEnclosure/source and media:content; Watch native video plays in-app at audio timestamp, closing resumes audio at video position.

## v2.25.0
- Picking a video from suggestions now opens YouTube directly at timestamp (no second dialog), with Back to CastSwitch notification.

## v2.24.0
- Video-picker fix: explicit Use this button on every suggestion (best guess highlighted), whole row clickable, dialog buttons readable in theme accent.

## v2.23.0
- Optional Exact sync: with Android Notification Access, reads YouTube/YouTube Music playback position so skips/pauses are accounted for on return. Off by default, one-time explanatory pop-up, never reads notification contents, estimate remains fallback.

## v2.22.0
- New CastSwitch Default theme for fresh installs: Beeb Beeb Sea layout with toned-down neutral plum/soft-pink colours. Beeb Beeb Sea itself unchanged; existing users keep their chosen theme.

## v2.21.0
- Continue on YouTube / YouTube Music button moved directly under playback controls so no scrolling is needed; artwork slightly smaller on phones to fit.

## v2.20.0
- Renamed Pod Tube to CastSwitch to avoid confusion with existing PodTube apps/services. Same app, data and package; upgrades in place.
- Back to CastSwitch notification: continuing on YouTube/YouTube Music leaves a one-tap notification to resume audio near where the video reached, with −30s/+30s actions. On by default, can be turned off in Settings → Playback & discovery. Estimate assumes continuous playback; Share → CastSwitch remains exact.

# CastSwitch changelog

## v2.19.0 — Transcript-assisted matching, in-app updates, battery prompt
- **Transcript-assisted matching (conservative):** for close calls only, CastSwitch checks the spoken transcript/captions of the top few plausible video candidates for distinctive episode phrases — guest names, title phrases, chapter labels and quoted/capitalised description phrases. A strong transcript match only ever *boosts* confidence and is shown in the picker (“✓ transcript matches episode”), episode matching details and Settings diagnostics. No captions, a blocked fetch or a weak transcript changes nothing: existing matches, suggestions and timestamps are untouched, and transcript fetches are paced, capped and cached. A transcript intro-time estimate is shown as a diagnostic only and is not applied to timestamps.
- **In-app updates:** Check for update (and the daily automatic check) now downloads the new APK inside CastSwitch with a progress bar, verifies it (size, package, newer version, space-free filename), then opens Android's installer for your confirmation. Android security prevents silent installs for sideloaded apps, so one confirmation tap is still needed — but there's no need to go into GitHub. If Android needs the “install unknown apps” permission for CastSwitch, the app explains it, links to the setting, and offers the downloaded update again when you return. Installs over the top, keeping all data.
- **Battery optimisation prompt:** new users (and existing users never asked) get a one-time prompt explaining that battery optimisation can kill playback, new-episode checks and update checks, with Allow unrestricted battery / Not now. The choice is remembered and never nagged about; Settings → About keeps the status and button.

## v2.18.0 — New donation link, feedback forms and supporter themes
- Donation link updated to https://buymeacoffee.com/podtube everywhere in the app.
- Support card now has **Report a problem**, **Matching problem** and **Suggest an idea** buttons opening the GitHub feedback forms, with a public-issues privacy warning.
- **Up next queue:** add episodes to a queue or Play next from ⋯ More; queue screen to play now, reorder with ↑/↓, remove or clear. The next queued episode plays automatically when the current one finishes.
- **Favourite podcasts:** star a podcast from its page; favourite podcasts (plus favourite episodes and play counts) weigh Discover/Home suggestions.
- **Updates:** automatic GitHub update check about once a day plus Settings → About → Check for update. Android requires user confirmation to install sideloaded updates, so CastSwitch prompts with the APK download and keeps your data.
- **Battery optimisation:** Settings → About shows whether Android battery optimisation may kill playback/checks and offers the unrestricted-battery setting if needed; playback progress saving reduced to every 15 seconds while playing.
- Supporters get something special without paywalling the app: Supporter Gold and Supporter Coffee themes plus a supporter badge, unlocked with the honour-system “I donated” button after donating, and a Request your supporter theme form to suggest their own named theme, colours and style within reason for a future update. Core matching, timestamp handoff, downloads, OPML and Android Auto stay free for everyone.

## v2.17.0 — Matching for any podcast: generic channel discovery, suggestions that never come back empty, faster artwork
- **Root cause of the Rest Is Science failure, proven from code:**
  that podcast had no known channel name/ID, so it was search-only
  with no channel-feed fallback. When YouTube search returned
  nothing on the phone, there were zero candidates — no auto-match
  and no suggestions, for an episode whose exact-title video was
  the channel's latest upload. Several other podcasts were in the
  same search-only position.
- **Generic channel discovery for any podcast** (known IDs are now
  only accelerators): channel link in the RSS feed itself, then
  @handle guessed from the podcast/author name and verified
  against the channel's own feed title, then the channel result
  from YouTube search. Name matching is strict — "Huberman Lab"
  will not resolve to "Huberman Lab Clips", nor "The Daily" to
  "The Daily Show" (both verified live). Found channels are
  learned per-podcast and persisted.
- **More verified channel IDs** (Rest Is Science/Classified,
  Monday Morning Podcast, Whiskey Ginger, Chris DeMakes, Football
  Daily, Adam Buxton, Casefile, Football Clichés, Journey Through
  Time, Finding Freedom). All 42 existing IDs re-audited live.
- **Channel feeds cached 10 minutes** instead of refetching per
  episode; search responses with no results at all are treated as
  a bot/consent wall and backed off, not fired through; enrichment
  calls paced.
- **Suggestions:** even a remote hint is suggested. The picker
  tops up with the same-channel uploads closest in upload date to
  the episode, labelled "closest upload on this channel", even if
  titles don't match. Auto-match confidence is unchanged — weak
  suggestions are for you to judge, never auto-accepted.
- **Manual route always visible:** the picker now has
  "None of these — YouTube" and "YouTube Music" buttons alongside
  the suggestions, not only in the empty box.
- **Diagnostics:** Settings → About shows the last match check
  (feed/search/candidates/top score/outcome).
- **Artwork:** persistent disk cache (survives restarts, ~60MB cap)
  plus memory cache, dedicated loading pool, request dedupe with
  waiters (a second row asking for loading art now actually gets
  it), and library/latest artwork prefetched on launch and feed
  refresh — thumbnails are already there when scrolling, still
  decoded at display size so they stay sharp.

## v2.16.0 — Matching: stop hammering YouTube search; channel feeds first
- **Why obvious episodes still failed, with no suggestions at all**
  (e.g. The Rest Is History 733 Dickens, whose video was the top
  YouTube search result): matching relied on YouTube *search*, and
  background scanning fired up to ~10 searches plus enrichment
  lookups per episode for up to 30 episodes — hundreds of requests
  in minutes. YouTube rate-limits/bot-checks that, after which
  every search fails, so there were no candidates to match *or*
  to suggest. The scoring was fine; the gathering was being blocked.
- **Channel upload feeds first, for far more podcasts.** Verified
  channel IDs added for The Rest Is History, The Rest Is Politics,
  Great Company, Diary Of A CEO, Joe Rogan, Kermode and Mayo,
  Under The Cosh, The Overlap, Off Menu, StarTalk, Happy Hour,
  Tom Scott, Romesh, Chatabix, Athletico Mince, Danny Jones,
  Crime Junkie, Bill Burr, Price of Football, Totally Football,
  Two Pints, Business of Sport, Heretics, Peter McCormack,
  Nik Nocturnal, Metal Roundup, True Geordie, Elis James and
  John Robins and Theo Von. One cheap feed request with exact
  publish times replaces searching.
- **Channels are learned from any right-channel result**, even
  without a confident match, so every other podcast migrates to
  feed-first matching after its first search.
- **Search is paced and capped:** one at a time, ~1.2s apart,
  max 3 queries per background episode / 6 for manual Find,
  stopping as soon as a right-channel similar-title candidate is
  found, with a 60s backoff after a hard failure instead of
  firing the remaining queries into the block. Enrichment no
  longer fetches the multi-MB watch page when the length is
  already known; background queue capped at 18 episodes.
- **Suggestions even when search is blocked:** if search returns
  nothing, the channel's latest uploads are shown as suggestions
  rather than an empty box. The truly-empty box now says search
  may be rate-limiting and to retry in a minute.
- Fixed stale channel names that vetoed real channels
  ("Undr The Cosh" → Under The Cosh, "Off Menu Podcast" → Off
  Menu, "JaackMaate's Happy Hour" → Happy Hour Podcast).
- Verified live: Rest Is History Dickens video
  "How Dickens Became Britain's Greatest Novelist" (1:13:43 vs
  1:20:24 audio, posted ~18h after the RSS) is the top search
  result and in the channel feed; title/channel/date/length all
  pass the confident-match rules.

## v2.15.0 — Now called CastSwitch; matching: reworded titles, wrong channel names, Shorts
- **Renamed: Cast Tube Pods is now CastSwitch** — in the app, on GitHub
  and on Buy Me a Coffee. Same app: updates install over the top and
  subscriptions, downloads and positions are kept. The logo now
  shows on the GitHub page too.
- **Fin vs History** mapped to a channel name that does not exist
  ("Fin vs History"); the real channel is **FinTaylor**, so every
  candidate scored as wrong-channel and was blocked however obvious
  ("Shaving Your Bush For Saddam"). Fixed, with the channel feed
  added. A stale known-name mapping can no longer veto a byline that
  matches the podcast author, for any show.
- **The Luke and Pete Show** ("Suddenly Bowling" vs "My brilliant
  new TV idea") and **Modern Wisdom** (guest after the dash, A/B
  tested YouTube titles) now have their channel feeds checked
  directly, and "Title - Guest Name" is recognised as the guest for
  searching and scoring on every podcast.
- **Exact video length via YouTube's player endpoint** for leading
  candidates: the watch page had stopped reliably carrying it, so
  same-day Shorts/clips on the right channel (unknown length) could
  erode the margin and block an obvious episode match. Shorts are
  now identified and filtered across the board.
- Short search queries keep title words **in order** (they were
  scrambled by a HashSet) and skip stretched-letter junk
  ("reeeeeeeall"); show-name and author queries are added when the
  channel name differs from the podcast name; Innertube search is
  tried even if no API key could be fetched.
- The suggested-matches list is never empty unless there are truly
  no candidates at all (even on a search failure, whatever was
  gathered is shown).
- Verified live: FinTaylor "Shaving Your Bush For Saddam" (58:36),
  Luke and Pete "My brilliant new TV idea" (30:35 vs 30:39 audio)
  and Modern Wisdom / Jonny Thomson (1:38:36 vs 1:38:50 audio) are
  in their channel feeds and top search results, with exact lengths
  from the player endpoint.

## v2.14.0 — Matching actually finds the video (all podcasts)
- **Root cause found:** YouTube search was scraped from the results
  page, and YouTube answers LONG queries (channel + full episode
  title) with an AI-chat page containing zero videos. Exact-title
  episodes — Bad Friends "Felipe Navidad", The Stacey West 520,
  Football Weekly "Merry Christos!" — could therefore never match
  automatically or even populate the picker, however obvious they
  were. Short queries returned them instantly.
- **Search now uses YouTube's own Innertube API** (what the website
  itself calls), which returns proper results for every query, with
  the old page scrape as fallback. Queries are also shortened
  (channel + first distinctive title words first, full title later).
- **Empty search no longer counts as "no video":** a search returning
  nothing is not cached as a miss, so the episode keeps being
  rechecked instead of being written off.
- **Picker never empty:** manual Find video always shows the
  best-ranked candidates found.
- **Exact title on the right channel is accepted outright**, and
  collaborator bylines ("Guardian Football Weekly and 3 more") count
  as the right channel. Channel feeds added for Bad Friends, The
  Stacey West and Football Weekly; every podcast benefits from the
  search fix, and matched channels are learned for all the rest.
- Verified live: all three reported episodes are the top search
  result and in their channel feeds with exact titles/lengths.

## v2.13.0 — Picker shows the right podcast, consistent buttons
- **Fixed: "Which is the video?" showed the same list for every
  podcast.** Candidate videos lived in one shared list that background
  auto-scanning kept overwriting, so tapping Find video on (say) Bad
  Friends could show The Rest Is Football's videos — complete with that
  podcast's "✓ right channel / ✓ title matches" reasons. Candidates are
  now kept per-request: background scans can never touch a manual
  picker, a failed search can never leave a previous podcast's list
  behind, every candidate is re-scored against the episode you tapped,
  and the picker header names the podcast and episode being matched.
  One failed YouTube search no longer abandons the remaining searches.
- **Consistent episode buttons:** every episode card now uses the same
  two equal-width rows — ▶ Play audio / ▶ Find video, then
  ⬇ Download / ⋯ More — on every screen size. Previously wider phones
  squeezed everything into one row, truncating "Find video" to
  "Find vid…" and clipping the ⋯ button to a blank circle. The header
  🎨 themes button no longer collapses to "…" either.
- Verified live: searches for the reported episodes (Bad Friends
  "Felipe Navidad", Chris DeMakes Ep. 333, Modern Wisdom / Jonny
  Thomson) return the correct channels and videos.

## v2.12.0 — Smarter picker, advert-aware sync, polished finish
- **▶ "Which is the video?" picker improved:** up to eight candidates,
  junk-filtered and re-ranked the way a person would judge them — right
  channel first, then upload timing, then a length that fits (allowing
  for RSS adverts), then title similarity. Clips, trailers, same-day
  shorts and different-channel uploads are pushed down. Each option now
  shows a thumbnail, channel, upload time, length, how much longer the
  audio is, and the reasons ("✓ right channel • ✓ uploaded at release
  time • ✓ length fits"), with the best guess marked. An extra
  channel + release-month search helps when YouTube titles are reworded.
- **Manual picks always carry your timestamp:** whichever video you
  choose, it opens at your current place (adjusted for adverts), the
  choice is remembered, and the channel/advert offset are learned so
  the next episode matches by itself.
- **🧪 Advanced advert detection (experimental, on by default):**
  advert breaks are detected from RSS chapter markers labelled
  advert/sponsor, timestamped advert lines in episode notes, and
  known dynamic-advert-insertion feeds. Detected breaks are allowed
  for at their real position when jumping between audio and video;
  otherwise the podcast's learned advert load is spread where adverts
  actually sit (pre-roll, mid-rolls, post-roll). Turn it off in
  Settings → Advanced if sync ever feels worse — the simpler
  learned-offset adjustment is used instead. Episode details show
  what was detected.
- **Player:** the large artwork is now the podcast thumbnail alone;
  the app logo + podcast logo side-by-side pairing stays in the
  mini-player at the bottom, as requested.
- **Professional polish:** hairline-edged cards and controls, rounded
  artwork throughout, refined header/tabs/buttons and spacing, and a
  cleaner pause glyph — same themes, tidier finish.

## v2.11.0 — Matching actually checks everything, and keeps rechecking
- **Root cause found:** automatic video checking only ever queued the
  first 10 subscriptions in list order, so the newest episodes of every
  other podcast (The Athletic FC, Football Ramble, The Rest Is Football
  in testing) were never auto-checked at all, however obvious the match.
  Checking now prioritises the **newest episodes across all
  subscriptions**, up to 30 at a time, and episodes that are already
  matched or not yet due a recheck no longer waste queue slots.
- **Keeps rechecking until the video posts:** a "no match yet" for a
  fresh episode is now trusted for only **45 minutes** (then 3h / 12h /
  24h as the episode ages), instead of a flat 24 hours. Rechecks happen
  on opening/returning to the app, after feed refreshes and on the
  Latest/Home/Continue screens — so when YouTube posts the video hours
  after the RSS audio, the match appears by itself.
- **Known channels** added for The Athletic FC Podcast, Football Ramble,
  The Rest Is Football and Overlap Daily, so their channel upload feeds
  are checked directly; a channel-name search also surfaces the latest
  uploads when the YouTube title shares no words with the RSS title.
- **Length evidence fixed:** the watch page no longer reliably carries
  the video length, so candidate lengths are now also fetched from
  search results. Same-day clips/shorts on the right channel can no
  longer steal a match on upload date alone, and a different-channel
  video needs a near-exact title to be accepted.
- Remembered matches are reapplied after feed refreshes (previously a
  refresh could drop the video badge until the episode was re-scanned).
- Verified live against the reported episodes: The Athletic FC and
  Football Ramble now match confidently to the correct videos; The Rest
  Is Football correctly stays unmatched while its video is not yet
  posted, and will recheck automatically.

## v2.10.0 — Episode/Discover details, deeper matching
- **ℹ️ Episode details** — tap any episode (or ⋯ → Episode details) for
  the full description (fetched in full on demand), length, release
  date/time, progress/download state and **matching detail**: audio vs
  video length, how much longer the audio is (dynamically inserted
  adverts), video upload time, match confidence and the podcast's
  learned advert offset. Episode rows now show duration and a
  description snippet; the player description expands with Read more.
- **✨ Discover detail** — tap a recommendation/search result (or its
  Details button) for artwork, genre, episode count, latest release,
  podcast description and the latest five episodes with lengths and
  descriptions, plus Play latest preview before subscribing.
- **🎧 Shared YouTube links fixed** — sharing/opening a YouTube or
  YouTube Music link with Cast Tube Pods now actually plays: exact
  matches resume audio immediately at the shared timestamp (adjusted
  for adverts), unmatched videos are reverse-matched against your
  whole library by title/channel/date/length/description with a
  pick-list if ambiguous, and Watch/Search fallbacks if there's no
  match. More link/timestamp formats recognised (m.youtube.com,
  #t=, start=, 1h30m, shared text with titles).
- **▶ Matching initiative** — distinctive episode-description words are
  now matching evidence (boilerplate removed); ambiguous candidates are
  enriched with exact video length, upload time and description from
  the watch page and re-scored before any manual pick; length scoring
  uses each podcast's learned advert offset once known; missing RSS
  durations fall back to the downloaded file's real length; candidate
  picker shows audio-vs-video length difference and match percentage.

## v2.9.0 — Blended Home, Continue/Latest tabs, relative dates
- **🏠 Home is now a proper landing page** blending a Continue listening
  preview, the newest episodes from the Latest feed, and Discover
  recommendations matched to your subscriptions — each section links
  through to its full screen. Search and ★ Favourites still work from Home.
- **⏯ Continue and 🆕 Latest tabs** at the top, alongside Home, Library,
  Downloads, Discover and Add. The tab bar scrolls sideways on phones so
  labels stay readable, and shares the width on foldables/tablets.
- **⚙ Default opening screen** (Settings) now includes the blended Home,
  Continue listening and Latest feed, so the app can open wherever suits
  you best.
- **🕐 Relative episode dates** — "6h ago" today, "3d ago" through the
  month, then the plain date (e.g. 12 Nov 2026) once an episode is a
  month old, instead of long raw RSS dates.

## v2.8.0 — Android Auto, bolder matching, Spootiffy default
- **🚗 Android Auto** — browse subscribed podcasts and latest episodes
  from the car and play/pause/seek; playback stays in the ExoPlayer
  service with your saved position and offline downloads used where present.
- **▶ Bolder, smarter video matching** — release date now carries real
  weight (YouTube titles often differ completely from RSS titles, but
  episodes publish at near-identical times), so same-channel/same-day
  matches are accepted without manual picking. If a match is wrong,
  **Wrong video? Change match** (episode menu and player) lets you pick
  the right one — the choice is **remembered**, the channel is learned,
  and the app learns each podcast's typical audio-minus-video length
  (the dynamically inserted advert load) to adjust handoff timestamps
  in both directions.
- **🟢 Spootiffy is the new default theme** for fresh installs; existing
  choices are kept. Beeb Sounds redrawn closer to the real thing and a
  new **📺 Beeb Beeb Sea** iPlayer-style pink-on-black theme added
  (19 looks). The 🎨 theme button can be hidden in Settings.
- **🎬 Splash screen** on open (logo + tagline), can be turned off in
  Settings.
- **📶 Mobile-data download control** — Never allow / Allow offline
  downloads over mobile data (Settings → Automatic downloads). Manual
  downloads on mobile data ask first (once / always / cancel).
- **↻ Feed refresh frequency** — manual, on open, or every 1/3/6/12/24
  hours (Settings), driving both launch refresh and background checks.
- **Thumbnails fixed** — artwork now follows redirects (including
  http→https), sends a browser user-agent, upgrades protocol-relative
  and http URLs, and falls back to podcast artwork when an episode has
  none, so far fewer blank tiles.
- **⬆ Share podcast/episode** now includes an app download link
  (Library, podcast screen, episode menu and player).
- **🎲 Surprise me** on Home picks the latest unplayed episode from a
  random podcast; in Discover it recommends a popular podcast matched
  to your taste, with one-tap subscribe.
- **▶ Now Playing** shows the Cast Tube Pods logo and the podcast logo
  side by side, in the player and the mini-player.

## v2.7.0 — Seamless video matching (date + length, not just title)
- **Matching rebuilt around how podcasts actually publish.** Candidates are
  now scored on title, channel, **upload date** and **length** together, so
  the video is found automatically even when the YouTube title is completely
  reworded — no manual picking unless genuinely ambiguous.
- **Length scoring understands adverts:** RSS audio usually runs longer than
  the video because adverts are dynamically inserted into the feed, so a
  video a few minutes (or up to ~15%) shorter than the RSS now scores as a
  perfect fit instead of being penalised. A video much *longer* than the
  RSS is treated as suspicious.
- **Upload dates are parsed** from YouTube search ("3 days ago", streamed/
  premiered) and, for known/learned channels, from the channel's own
  YouTube uploads feed with exact publish timestamps. Same-day + right
  channel + right length = accepted. A week out is recognised as probably
  the neighbouring episode.
- Episode dates are stored in full (time + timezone, not just the day);
  guest names in video descriptions and episode-number agreement/
  disagreement are used as evidence; near-miss picker now shows upload
  date and length.
- **Caveat explained in the app** (Settings and the player): matching
  can't be perfect because dynamically inserted RSS adverts make audio
  longer than video, so timestamps may drift slightly after an ad break.
- Added `PROMOTION-AND-MONETISATION.md` — positioning, 90-day promotion
  plan and monetisation options (donations, supporter unlock, sponsors).

## v2.6.1 — YouTube matching fixed (direct video, not search)
- **Root cause:** the YouTube results parser was capturing empty video
  titles (a missing quote in the title pattern), so every candidate scored
  near zero and Alan Carr / The Rest Is Entertainment fell back to opening
  YouTube search for you to find the video manually.
- Titles, channel names and channel IDs now parse correctly (verified live:
  Alan Carr and Rest Is Entertainment episodes resolve to the exact video).
- Known channel IDs for Alan Carr's Life's A Beach and The Rest Is
  Entertainment; an exact-channel match with a decent title match is now
  accepted even when YouTube shortens the RSS episode title.
- Episode titles are no longer truncated at hyphens (only genuine show-name
  suffixes are stripped), extra exact-title/guest queries are tried, and
  near-misses offer a pick-list of the top 3 videos instead of search.

## v2.6.0 — crash fix for big feeds (Rest Is Entertainment, Alan Carr)
- **Root cause:** tapping Play put the entire podcast object — every episode,
  345 on The Rest Is Entertainment, 323 on Alan Carr's Life's a Beach — into
  the playback Intent. That blows Android's ~1MB binder transaction limit
  (TransactionTooLargeException) and crashed the app before playback started.
  Smaller feeds (e.g. Guardian Football Weekly) stayed under the limit, which
  is why some podcasts played and others didn't.
- Playback now hands over slim episode/podcast copies in-process; Intent
  extras carry only the audio URL, position, key and speed. Every service
  start is guarded so a start failure shows a message instead of crashing.
- Stored library trimmed to the latest 100 episodes per podcast (existing
  libraries are trimmed once on first launch) and show notes capped at
  1,000 characters — much smaller/faster saves and loads.
- Verified both feeds and their latest episode audio (Megaphone redirect
  chain + range request, 206 audio/mpeg) are healthy; ExoPlayer playback
  with retry/download fallback unchanged.

## v2.5.1 — Themes easy to find, red & black default
- New obvious **🎨 Themes** button in the header and at the top of
  Settings, opening a dedicated Themes screen with every colour theme
  and all 18 app themes (Pocket Smash, Aerial Pod, Spootiffy and more)
  shown as tappable buttons — no hidden picker.
- **Default is red & black** (Studio look). Updating to v2.5.1 resets
  appearance once to red & black; theme choices after that are kept.
- Choosing a colour theme now returns to the Studio look so the colour
  actually shows instead of being overridden by another theme.
- One-tap **Reset to red & black** on the Themes screen.

## v2.5.0 — More pun app themes, recognisable colours
- Renamed the inspired-by looks to **👖 Pocket Smash**, **📡 Aerial Pod**
  and **🟢 Spootiffy**, with palettes/shapes closer to the apps they nod
  to (clean dark + red, teal + tidy, black + green pills).
- Six more pun themes: **🍎 Cider Casts** (purple-pink gradient),
  **📺 Tube Tunes** (black/red/white), **📻 Beeb Sounds** (dark plum,
  pink-orange), **☁️ Overcastaway** (bright orange on charcoal),
  **🤡 Sound Clown** (orange on near-black, uppercase) and
  **🔍 Goggle Pods** (white, primary colours, soft shadows).
  Eighteen aesthetics in total. Original palettes, no copied branding.

## v2.4.0 — Pun-inspired aesthetics
- Three new looks in Settings → Aesthetic, pun-named and inspired by
  familiar podcast/music apps (original palettes, no copied branding):
  **👖 Pocket Full of Casts** (clean dark, red accent, rounded cards),
  **📡 Antenna Party** (teal, tidy, airy) and **🟢 Spot-a-Pod** (black,
  bright green, pill-shaped buttons). Twelve aesthetics in total.

## v2.3.0 — Nine genuinely distinct aesthetics
- Settings → Aesthetic now changes palette, shape, typography, borders
  and depth together, not just corner radius: **Studio** (clean, pill
  buttons), **Glass** (deep-blue gradient, soft floaty cards), **Brutalist**
  (square corners, thick yellow borders, monospace, uppercase), **Midnight**
  (navy gradient, elegant serif), **Mono** (pure black & white typewriter),
  **Retro Tube** (cream/brown/burnt-orange, serif), **Neon Arcade** (purple
  glow, pink neon borders, mono uppercase), **Paper** (warm off-white, ink
  text, green accent, serif) and **Sunset** (plum gradient, coral glow).
  Backgrounds are gradients where it suits, cards gain/lose elevation and
  padding, and the mini-player follows the chosen shape.

## v2.2.0 — ExoPlayer playback engine, crash fixes
- **Replaced the playback engine with Media3 ExoPlayer** (the player used
  by most podcast apps). The old MediaPlayer + custom range-streaming
  source could silently fail on Megaphone/DAI shows (Alan Carr, Rest Is
  Science) and deadlock the app when stopping/switching episodes —
  the likely cause of "no playback" and crashes. ExoPlayer handles
  redirects, signed URLs, buffering, seeking and speed properly.
- **Automatic recovery:** if streaming fails, the app retries once, then
  falls back to downloading the episode to cache and playing that, then
  shows a clear error — never a silent failure or crash.
- **Crash guards:** every playback entry point is guarded (including
  foreground-service start restrictions), and any crash is recorded so
  it can be diagnosed.

## v2.1.0 — Megaphone playback fix, all-pods check, sharp artwork
- **Fixed Alan Carr / Rest Is Science (and other Megaphone shows) not
  playing:** those feeds bounce through signed Megaphone DAI URLs that
  Android's built-in player (NuPlayer) silently fails on. Cast Tube Pods
  now streams through its own range-request engine — fetching the audio
  itself in chunks and feeding the player from memory — bypassing the
  broken HTTP stack entirely. Signed links that expire mid-episode are
  re-resolved automatically, and direct-URL fallbacks remain as backup.
- **Checked every subscribed podcast** (all 47): redirect chains from
  analytics prefixes (podtrac/pdst/pscrb/claritas…) run to 10 hops, but
  the app only followed 6 — Monday Morning Podcast, Whiskey Ginger,
  Theo Von and Bad Friends could fail the same way. It now follows 15.
  (One Overlap Daily episode is genuinely 404 at Acast, and the Brydon &
  feed itself is dead — nothing the app can do about those.)
- **Sharp thumbnails:** artwork is now decoded at the size it's actually
  shown at (player art at full resolution, rows at row size) instead of
  a fixed small downsample that got stretched blurry. Discover/search
  also upgrades iTunes' 100px thumbs to the 600px versions.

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
