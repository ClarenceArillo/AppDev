# TODO 12 · Test Log and Reflection

Name: [Student Name]  Section: [Section]  Date: [Date]

Device or emulator used (name and API level): Pixel 7 Pro API 34
Does it have a map app? (yes / no / tested both): yes

## Self-check result

LabSelfCheckTest: 8 / 8 passed. If any failed, write the test name and what you think caused it:

## Manual tests

| # | Test | Input or change | Expected result | Actual result | Pass? |
|---|------|-----------------|-----------------|---------------|-------|
| 1 | Valid input | Campus Tech Expo, 40 | Details: Campus Tech Expo · Seats: 40 · National University Manila | Matches expected | Yes |
| 2 | Zero seats | Campus Tech Expo, 0 | Seats: 0 | Matches expected | Yes |
| 3 | Blank title | (spaces), 40 | Error on title, stays on form | Matches expected | Yes |
| 4 | Blank seats | Campus Tech Expo, (blank) | Error on seats, stays on form | Matches expected | Yes |
| 5 | Too large | Campus Tech Expo, 2147483648 | Error on seats, stays on form | Matches expected | Yes |
| 6 | Missing data | SEATS and VENUE putExtra lines commented out | Seats unavailable · Venue unavailable · map button disabled | Matches expected | Yes |
| 7 | Map handoff | Tap Open venue in Maps | Map app opens, or "No map app available." and the screen stays open | Map app opens | Yes |

Screenshots attached (file names): ______________________

## Reflection (3–5 sentences)

1. Why does opening Event Details use an **explicit** Intent?
   The app names the exact screen to open, `EventDetailsActivity`.

2. Why does opening the venue use an **implicit** Intent?
   The app asks Android to open the location in any available map app.

3. How does the receiver tell **0 seats** apart from **missing** seat data?
   `getIntExtra(IntentKeys.SEATS, -1)` returns `0` when zero seats were sent and `-1` when the seat count is missing.
