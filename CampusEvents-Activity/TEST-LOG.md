# TODO 12 · Test Log and Reflection

Name: ____________________  Section: ________  Date: ____________

Device or emulator used (name and API level): ______________________
Does it have a map app? (yes / no / tested both): ______________________

## Self-check result

LabSelfCheckTest: ___ / 8 passed. If any failed, write the test name and what you think caused it:

## Manual tests

| # | Test | Input or change | Expected result | Actual result | Pass? |
|---|------|-----------------|-----------------|---------------|-------|
| 1 | Valid input | Campus Tech Expo, 40 | Details: Campus Tech Expo · Seats: 40 · National University Manila | | |
| 2 | Zero seats | Campus Tech Expo, 0 | Seats: 0 | | |
| 3 | Blank title | (spaces), 40 | Error on title, stays on form | | |
| 4 | Blank seats | Campus Tech Expo, (blank) | Error on seats, stays on form | | |
| 5 | Too large | Campus Tech Expo, 2147483648 | Error on seats, stays on form | | |
| 6 | Missing data | SEATS and VENUE putExtra lines commented out | Seats unavailable · Venue unavailable · map button disabled | | |
| 7 | Map handoff | Tap Open venue in Maps | Map app opens, or "No map app available." and the screen stays open | | |

Screenshots attached (file names): ______________________

## Reflection (3–5 sentences)

Explain:
1. Why does opening Event Details use an **explicit** Intent?
2. Why does opening the venue use an **implicit** Intent?
3. How does the receiver tell **0 seats** apart from **missing** seat data?

> 
