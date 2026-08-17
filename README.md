# Bot Builder — Native Android UI (UI-only)

This is your Stitch UI (Dashboard, Auto Replies, Bot Commands, AI Settings,
Bot Settings, Broadcast, Plans & Usage, File Links, Profile) rebuilt as a
**real native Android app** — Kotlin + XML layouts, Material 3 components —
not a webview, not JavaScript.

It matches the exact package name and Activity names/paths used in the
`TelegramBotBuilder-Normal.zip` core project you uploaded earlier, so that
project's business logic (Room database, Telegram polling service, Retrofit
API client, AI provider router, billing, Supabase auth/sync) can be dropped
in later without renaming anything.

## What's real vs. placeholder right now

This build is **UI-only**, same scope as what you originally asked for:

- ✅ Real native navigation between all 9 screens (Activities + Intents)
- ✅ Real bottom nav bar, back buttons, add/delete on lists (in-memory only)
- ✅ Real day/night theme toggle (Profile → App Theme), matching your two
  Stitch color palettes exactly (`values/colors.xml` + `values-night/colors.xml`)
- ✅ Real Material 3 components — TextInputLayout, Slider, Switch, etc.
- ⏳ No networking, no database, no billing, no auth yet — buttons that would
  need those show a short "connects once core logic is added" message instead
  of doing nothing silently

## Project layout

```
app/src/main/java/com/botbuilder/app/ui/
  MainActivity.kt              → Dashboard
  settings/SettingsActivity.kt  → Bot Settings
  ai/AiSettingsActivity.kt      → AI Settings
  commands/BotCommandsActivity.kt
  replies/AutoRepliesActivity.kt
  broadcast/BroadcastActivity.kt
  files/FileLinksActivity.kt
  plans/PlansActivity.kt
  profile/ProfileActivity.kt
  common/TwoLineListAdapter.kt  → shared list adapter (replies/commands/files)
  BaseNavActivity.kt            → shared toolbar + bottom nav wiring
app/src/main/res/
  layout/     → one XML layout per screen, plus shared partials/items
  values/     → light color tokens, typography, theme
  values-night/ → dark color tokens (auto-applied by Android in dark mode)
  drawable/   → hand-built vector icons (back arrow, home, person, etc.)
  font/       → your Inter variable font, reused from the core zip
```

## Dependencies — intentionally minimal for now

`app/build.gradle.kts` only pulls in what pure UI needs (AppCompat, Material,
ConstraintLayout, RecyclerView, lifecycle). Room, Retrofit, OkHttp, Play
Billing, and the encrypted-storage library are commented out at the bottom of
that file with the exact lines to uncomment once the core zip's code is back
in the project — they were left out on purpose per your instruction to keep
this build UI-only for now.

The `AndroidManifest.xml` also has a comment block noting what to restore
when the core zip comes back: the `BotBuilderApp` Application class, the
`BotPollingService` entry, the FileProvider entry, and the network/foreground
service permissions.

## Building the APK on GitHub (no Android Studio needed)

1. Unzip this project.
2. Create a new repo on GitHub, and push everything (including the hidden
   `.github` folder — see below if your uploader hides it).
3. The **Build Android APK** workflow runs automatically on push. Check the
   **Actions** tab in your repo.
4. When it finishes, open the run → **Artifacts** → download
   **bot-builder-debug-apk** → unzip to get `app-debug.apk`.
5. Copy that APK to your phone and install it (allow "install unknown apps"
   for whichever app you use to open it).

### If GitHub's uploader hides the `.github` folder

That's normal — it's a hidden dotfolder. On GitHub's website: **Add file →
Create new file**, type the full path `.github/workflows/build-apk.yml` as
the filename (GitHub creates the folders for you), paste the workflow
content from this repo, and commit.

## Merging in the core app zip later

When you're ready, drop the core zip's `data/`, `service/`, `billing/`, and
`BotBuilderApp.kt` files into this project's `com.botbuilder.app` package
(alongside `ui/`), uncomment the dependencies in `app/build.gradle.kts`,
restore the manifest entries noted above, and wire each Activity's buttons
to the repository/service classes instead of the placeholder Toasts.
