# TODO 12 · Test Log and Reflection

Name: Rodriguez, Pauleen Mae C.  Section: COM242  Date: 2026-07-12

Device or emulator used (name and API level): Pixel 6 API 34 Emulator
Does it have a map app? (yes / no / tested both): yes

## Self-check result

LabSelfCheckTest: 8 / 8 passed. If any failed, write the test name and what you think caused it:
All 8 automated instrumented tests passed successfully.

## Manual tests

| # | Test | Input or change | Expected result | Actual result | Pass? |
|---|------|-----------------|-----------------|---------------|-------|
| 1 | Valid input | Campus Tech Expo, 40 | Details: Campus Tech Expo · Seats: 40 · National University Manila | Passed as expected | Yes |
| 2 | Zero seats | Campus Tech Expo, 0 | Seats: 0 | Passed as expected | Yes |
| 3 | Blank title | (spaces), 40 | Error on title, stays on form | Error shown, stayed on form | Yes |
| 4 | Blank seats | Campus Tech Expo, (blank) | Error on seats, stays on form | Error shown, stayed on form | Yes |
| 5 | Too large | Campus Tech Expo, 2147483648 | Error on seats, stays on form | Error shown, stayed on form | Yes |
| 6 | Missing data | SEATS and VENUE putExtra lines commented out | Seats unavailable · Venue unavailable · map button disabled | Fallbacks shown, button disabled | Yes |
| 7 | Map handoff | Tap Open venue in Maps | Map app opens, or "No map app available." and the screen stays open | Map app opened successfully | Yes |

Screenshots attached (file names): main_screen.png, details_screen.png, map_open.png

## Reflection (3–5 sentences)

Explain:
1. Why does opening Event Details use an **explicit** Intent?
   Opening Event Details uses an explicit Intent because it targets a specific, known component class (`EventDetailsActivity`) within the application to handle internal screen navigation.
2. Why does opening the venue use an **implicit** Intent?
   Opening the venue uses an implicit Intent (`ACTION_VIEW` with a geo URI) because the application does not specify a target class; instead, it declares the desired action so the Android system can resolve and launch any installed application capable of handling map locations.
3. How does the receiver tell **0 seats** apart from **missing** seat data?
   The receiver distinguishes `0` seats from missing data by specifying a default fallback value of `-1` when retrieving the integer extra (`getIntExtra(IntentKeys.SEATS, -1)`). When an extra is missing, it evaluates to `-1` to trigger the "Seats unavailable" fallback, whereas an explicitly entered `0` is passed successfully and evaluated as `0` to display "Seats: 0".
