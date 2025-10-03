# Weekly Stock Scanner MVP - Manual Testing Checklist

This checklist guides manual validation of the minimal MVP build in Android Studio / on a device or emulator.

## 1. Environment Preparation
1. Open project in Android Studio Ladybug+.
2. Ensure Gradle sync succeeds.
3. Build Variant: `debug`.
4. Run app on emulator (API 33+) or physical device.

## 2. Launch & Navigation
- [ ] App launches without crash.
- [ ] Main screen shows placeholder user ("demo-user") and status "Ready".
- [ ] From Main screen, navigate to Configuration screen (menu / button if present or via nav graph action ID `action_main_to_config` if using test navigation).
- [ ] Back navigation returns to Main screen.

## 3. Configuration Screen (MVP Scope)
Fields: Watchlist (comma-separated), Email Address; Buttons: Save Configuration, Go To Main.

### 3.1 Positive Flow
1. Enter watchlist: `AAPL, MSFT, GOOGL`.
2. Enter valid email: `test@example.com`.
3. Tap "Save Configuration".
4. EXPECT: Snackbar success message ("Configuration saved").
5. Leave screen and return: Fields auto-populate with saved values.

### 3.2 Validation / Negative Cases
- [ ] Empty watchlist + valid email -> Expect error: must enter at least one ticker.
- [ ] Invalid email `invalid@` -> Expect email validation error.
- [ ] Excess whitespace in tickers (e.g., `  aapl ,  msft `) -> Should normalize to uppercase and trimmed when reloaded.
- [ ] Duplicate tickers (`AAPL, AAPL`) -> On reload: Currently duplicates retained or filtered? (Document actual behavior; optional future enhancement to de-dup.)

### 3.3 Watchlist Persistence
- [ ] After saving, kill app (swipe away) and relaunch: values restored.
- [ ] Confirm database row exists (optional): Use Database Inspector (Room) -> Table `configurations` (email field updated) and `watchlist_items` contains tickers.

## 4. Email Configuration Storage
- [ ] Enter and save email address.
- [ ] Verify encrypted storage: Inspect SharedPreferences/SQLCipher (should not reveal plain email outside DB context). (Manual partial verification: ensure not stored in plain text in standard shared_prefs directory.)

## 5. Main Screen Status
- [ ] Returns to Main: status shows "Ready".
- [ ] (Placeholder) Tap "Run Weekly Scan" if button exists: Should show minimal status update or toast (current implementation: sets status message only; no crash).

## 6. Orientation & Lifecycle
- [ ] Rotate device on Configuration screen: retained text values remain.
- [ ] Rotate device on Main screen: user placeholder and status persist.
- [ ] Background app > return: no crash, state intact.

## 7. Performance Smoke
- [ ] Enter 50 tickers (limit test). Save operation completes < 2s on emulator.
- [ ] Rapid save presses (double tap) does not crash (button should disable while saving).

## 8. Security & Privacy (MVP Level)
- [ ] No API keys or credentials present in logs (use Logcat filter by app package).
- [ ] Email not visible in plain text in unsecured shared preferences.

## 9. Known Limitations (Acceptable for MVP)
- Placeholder user id (`demo-user`) instead of real auth session.
- Scan execution logic stubbed; no real network calls.
- Adapter and results list removed/stubbed.
- Some deprecated API warnings (e.g., `onBackPressed`) still present.
- No dark theme toggling or advanced configuration UI.

## 10. Regression Safety Net
Run existing unit tests:
```
./gradlew test
```
Expect: All tests pass (except any intentionally disabled / legacy integration tests that depend on removed features; track separately if failures appear).

## 11. Exit Criteria for MVP Acceptance
- [ ] App builds and installs without errors.
- [ ] Core configuration (tickers + email) persists across restarts.
- [ ] Validation works (rejects bad input cases above).
- [ ] No crashes during full checklist run.
- [ ] Unit tests green.

If all boxes checked, MVP is ready for stakeholder review.

---
Generated checklist — update as features expand (e.g., real scan, email dispatch, authentication).