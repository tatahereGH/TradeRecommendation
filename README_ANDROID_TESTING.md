# Android Studio Testing & Run Guide

This document explains how to reliably build, install, and test the Weekly Stock Scanner Android app in a secure, repeatable way.

## 1. Prerequisites
- Android Studio (Giraffe or later)
- Android SDK Platform 34, Build-Tools 34.x, Platform Tools
- At least one AVD (e.g. Pixel 6, API 33 or 34)
- JDK 17 (the project pins Gradle to this)

## 2. One-Time Setup
1. Clone repo & open root in Android Studio.
2. Let Gradle sync. Confirm no sync errors.
3. (Optional) Verify environment diagnostics:
   ```bash
   ./gradlew envDiagnostics
   ```
4. Create an emulator if none exist: Tools > Device Manager.

## 3. Start an Emulator (Script Option)
From PowerShell:
```powershell
pwsh -File .\scripts\start-emulator.ps1  # or specify -AvdName MyPixelApi34
```
Or from Android Studio (Device Manager > Run). Wait until fully booted (home screen responsive).

## 4. Build Variants
- Debug (default active variant)
- Release (shrinks + obfuscates)

Switch via Build Variants tool window if needed.

## 5. Install & Launch
```powershell
# Fast path (fails fast if no device) – run the check first
adb devices
./gradlew :app:installDebug
```
If you added the helper task:
```powershell
./gradlew :app:checkConnectedDevice :app:installDebug
```

## 6. Run Tests
### JVM Unit Tests
```powershell
./gradlew :app:testDebugUnitTest
```
Focused:
```powershell
./gradlew :app:testDebugUnitTest --tests *EMACalculationTest
```

### Instrumented Tests (Requires Emulator/Device)
```powershell
./gradlew :app:connectedDebugAndroidTest
```
If no device is present it will fail; start one first.

### Combined CI Helper
```powershell
./gradlew ciFullTest
```
This runs unit tests and only runs instrumentation tests if a device is detected.

## 7. Debugging Common Issues
| Symptom | Likely Cause | Fix |
|--------|--------------|-----|
| `No connected devices!` | Emulator not running | Start AVD or plug device, rerun install |
| `unauthorized` device | RSA prompt not accepted | Accept prompt on device, rerun `adb devices` |
| jlink / transform error | JDK mismatch or stale daemon | Project pins JDK 17; run `./gradlew --stop` then rebuild |
| Slow first build | Configuration cache warm-up | Subsequent builds should be faster |

## 8. Security & Secrets
Do NOT hardcode API keys. Use secure storage (planned) or environment variables / local.properties. Database is SQLCipher-encrypted; pulling it should produce unreadable binary content.

## 9. Manual Smoke Checklist
1. Launch app, navigate between Main and Configuration screens.
2. Enter sample tickers and save.
3. Start a scan (mock behavior until real data wired). Ensure no crash or ANR.
4. Rotate device; state should remain stable.

## 10. Performance Quick Pass
- Cold start: Launch 2–3 times, confirm reasonable startup.
- Watch Logcat for warnings: Filter `AndroidRuntime` or `StockScanner` once logging tags are added.

## 11. Clean & Rebuild
```powershell
./gradlew clean :app:assembleDebug
```

## 12. Release Build Dry Run
```powershell
./gradlew :app:assembleRelease
```
Produces an AAB/APK (signing placeholder until keystore configured).

## 13. Updating Toolchains
- Keep AGP at 8.1.x until upgrading all plugins.
- When moving to Java 21, remove extra `--add-opens` flags only after confirming KSP/Hilt compatibility.

## 14. Next Steps (Planned Enhancements)
- Biometric enrollment UI
- API fallback & rate limit handling
- Empty-result email report formatting tests
- Key rotation & session resume logic

---
Maintained by: Weekly Stock Scanner Dev Automation
