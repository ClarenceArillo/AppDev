# Campus Events · Lecture Demo

CTAPDEVL · Android Intents (Weeks 5–6) · Android Studio · Java

This is the complete app from the lecture. Open it, run it, and read the code alongside the slides. Comments
in the code name the lecture slide each part comes from (slide numbers refer to the 32-slide lecture deck).

The lab project uses a different app ID, so this demo and your lab project can be installed side by side.

## Run it

1. **File → Open** and select the `CampusEvents-Demo` folder. Wait for Gradle sync.
2. Start an emulator (API 24+) and press **Run**.
3. Tap **View event details**, then try **Open venue in Maps** and **Share event**.

## What to look for

| Step | Intent type | Where in the code | Lecture slide |
|------|-------------|-------------------|---------------|
| Main → Event Details | Explicit: names `EventDetailsActivity.class` | `MainActivity` click listener | 13 |
| Title and seats travel along | Extras: `EXTRA_TITLE` (String), `EXTRA_SEATS` (int) | `putExtra` in MainActivity, `getStringExtra` / `getIntExtra` in EventDetailsActivity | 15–17 |
| Event Details registered | Manifest `<activity>` entry | `AndroidManifest.xml` | 12 |
| Open venue in Maps | Implicit: `ACTION_VIEW` + `geo:` URI | `openMap` listener | 19–21 |
| Share event (bonus) | Implicit: `ACTION_SEND` + `text/plain`, through a chooser | `shareEvent` listener | 22 |

## Try this (and predict first)

1. Change `40` to `25` in MainActivity. What changes on the second screen?
2. Comment out the `EXTRA_TITLE` line. What does the title show, and why?
3. Send the seats as `"40"` (a String). Why does the screen show `Seats available: 0`? (Slide 18)
4. Move both `putExtra` lines **after** `startActivity(intent)`. What arrives?
5. Delete the `<activity android:name=".EventDetailsActivity" …/>` line from the manifest and tap the
   button. Read the error in Logcat, then put the line back.
6. Run on an emulator image **without** Google Play and tap **Open venue in Maps**. Which line keeps the app
   from crashing?

The lab (`CampusEvents-Activity`) builds the same app with real user input, a third extra (venue), input
validation, and `-1` for missing seats.
