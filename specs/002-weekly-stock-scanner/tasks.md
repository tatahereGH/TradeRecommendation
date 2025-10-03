# Tasks: Weekly Stock Scanner Android Application

**Input**: Design documents from `specs/002-weekly-stock-scanner/` (plan.md, spec.md, research.md, data-model.md, contracts/, quickstart.md)
**Prerequisites**: plan.md (required), research.md, data-model.md, contracts/

## Execution Flow (main)
```
1. Load plan.md from feature directory
   ✅ Complete: Native Android app with Jetpack components, encryption, and async processing
2. Load optional design documents:
   ✅ data-model.md: 5 entities identified (User, Configuration, WatchlistItem, ScanResult, Report)
   ✅ contracts/: 4 service contracts (auth, config, scanner, email)
   ✅ research.md: Technology stack decisions documented
   ✅ quickstart.md: Implementation phases and testing scenarios defined
3. Generate tasks by category:
   ✅ Setup: Flutter project, dependencies, encryption, async patterns
   ✅ Tests: Contract tests for 4 services, integration tests for UI flows
   ✅ Core: 5 entity models, 4 services, 2 UI screens, technical calculations
   ✅ Integration: Database, API clients, email delivery, progress tracking
   ✅ Polish: Unit tests, performance validation, security audit
4. Apply task rules:
   ✅ Different files marked [P] for parallel execution
   ✅ Same file tasks are sequential (no [P])
   ✅ Tests before implementation (TDD enforced)
5. Number tasks sequentially (T001-T045)
6. Generate dependency graph and parallel execution examples  
7. Validate task completeness:
   ✅ All 4 repositories have dedicated test tasks
   ✅ All 5 entities have Room entity creation tasks
   ✅ All service endpoints have Android implementation tasks
   ✅ Android-specific build and security tasks included
   ✅ Critical path dependencies properly sequenced
8. Return: SUCCESS (45 Android tasks with validated dependencies ready for execution)
```

## Format: `[ID] [P?] Description`
- **[P]**: Can run in parallel (different files, no dependencies)
- Include exact file paths in descriptions

## Path Conventions
- **Native Android**: `app/src/main/java/`, `app/src/test/java/`, `app/src/androidTest/java/`
- Android project structure with Gradle build system
- Paths use Android conventions: `ui/`, `data/`, `domain/`, `test/`

## Phase 3.1: Setup
- [X] T001 Create Android project structure with MVVM architecture: app/src/main/java/com/stockscanner/{ui,data,domain,di}/ directories and proper Gradle configuration ✅ COMPLETED
- [X] T002 Initialize Android project with build.gradle dependencies: Material Design 3, Jetpack (Room, WorkManager, Navigation, Lifecycle), Hilt, Retrofit, OkHttp, SQLCipher ✅ COMPLETED
- [X] T003 [P] Configure Android Lint, Detekt for Kotlin, and code formatting with proper static analysis rules ✅ COMPLETED
- [X] T004 [P] Set up Android Keystore integration and Room database with SQLCipher configuration in data/local/EncryptedDatabaseConfig.kt ✅ COMPLETED
- [X] T005 [P] Configure Android Keystore and EncryptedSharedPreferences in data/local/SecureStorageManager.kt ✅ COMPLETED
- [X] T006 [P] Set up Kotlin coroutines, WorkManager, and lifecycle-aware components in domain/common/AsyncUtils.kt ✅ COMPLETED

## Phase 3.2: Tests First (TDD) ⚠️ MUST COMPLETE BEFORE 3.3
**CRITICAL: These tests MUST be written and MUST FAIL before ANY implementation**
- [X] T007 [P] Contract test for authentication repository using JUnit + MockK in app/src/test/java/data/repository/AuthenticationRepositoryTest.kt ✅ COMPLETED
- [X] T008 [P] Contract test for configuration repository using JUnit + MockK in app/src/test/java/data/repository/ConfigurationRepositoryTest.kt ✅ COMPLETED
- [X] T009 [P] Contract test for scanner repository using JUnit + MockK in app/src/test/java/data/repository/ScannerRepositoryTest.kt ✅ COMPLETED
- [X] T010 [P] Contract test for email repository using JUnit + MockK in app/src/test/java/data/repository/EmailRepositoryTest.kt ✅ COMPLETED
- [X] T011 [P] Integration test for user authentication flow using Android Test + Hilt in app/src/androidTest/java/ui/auth/AuthFlowTest.kt ✅ COMPLETED
- [X] T012 [P] Integration test for configuration persistence using Room in-memory database in app/src/androidTest/java/data/repository/ConfigPersistenceTest.kt ✅ COMPLETED
- [X] T013 [P] Integration test for async scanning workflow using WorkManager testing in app/src/androidTest/java/domain/repository/ScanWorkflowTest.kt ✅ COMPLETED
- [X] T014 [P] UI navigation test between screens using Espresso and Navigation Testing in app/src/androidTest/java/ui/navigation/NavigationTest.kt ✅ COMPLETED

## Phase 3.3: Core Implementation (ONLY after tests are failing) ✅ COMPLETED
- [X] T015 [P] User entity model using Room @Entity in app/src/main/java/data/local/entities/UserEntity.kt ✅ COMPLETED
- [X] T016 [P] Configuration entity model using Room @Entity in app/src/main/java/data/local/entities/ConfigurationEntity.kt ✅ COMPLETED
- [X] T017 [P] WatchlistItem entity model using Room @Entity in app/src/main/java/data/local/entities/WatchlistItemEntity.kt ✅ COMPLETED
- [X] T018 [P] ScanResult entity model using Room @Entity in app/src/main/java/data/local/entities/ScanResultEntity.kt ✅ COMPLETED
- [X] T019 [P] Report entity model using Room @Entity in app/src/main/java/data/local/entities/ReportEntity.kt ✅ COMPLETED
- [X] T020 [P] Technical analysis calculations using BigDecimal in app/src/main/java/domain/calculations/TechnicalIndicators.kt (EMA, MACD, buy signal logic) ✅ COMPLETED
- [X] T021 Room database with SQLCipher encryption in app/src/main/java/data/local/StockScannerDatabase.kt with DAOs and type converters ✅ COMPLETED
- [X] T022 Authentication service using Android Keystore and biometric auth in app/src/main/java/data/auth/AuthenticationRepository.kt ✅ COMPLETED
- [X] T023 Configuration repository with Room and encrypted preferences in app/src/main/java/data/repository/ConfigurationRepository.kt ✅ COMPLETED
- [X] T024 Market data service using Retrofit + OkHttp with certificate pinning in app/src/main/java/data/remote/MarketDataService.kt ✅ COMPLETED
- [X] T025 Scanner service using WorkManager and coroutines in app/src/main/java/data/repository/ScannerRepository.kt ✅ COMPLETED
- [X] T026 Email service with WorkManager for background delivery in app/src/main/java/data/repository/EmailRepository.kt ✅ COMPLETED

## Phase 3.4: User Interface ✅ COMPLETED
- [X] T027 Configuration Fragment with Material Design 3 components and ViewModel in app/src/main/java/ui/config/ConfigurationFragment.kt ✅ COMPLETED
- [X] T028 Main Fragment with Material progress indicators and ViewModel in app/src/main/java/ui/main/MainFragment.kt ✅ COMPLETED
- [X] T029 MainActivity with Navigation Component and Material Design theming in app/src/main/java/ui/MainActivity.kt ✅ COMPLETED
- [X] T030 ViewModels with LiveData and proper lifecycle management in app/src/main/java/ui/{config,main}/ViewModels.kt ✅ COMPLETED

## Phase 3.5: Integration ✅ COMPLETED
- [X] T031 Connect authentication repository to Android Keystore and biometric manager ✅ COMPLETED
- [X] T032 Wire configuration repository to Room database and encrypted SharedPreferences ✅ COMPLETED
- [X] T033 Integrate scanner repository with Retrofit APIs and WorkManager ✅ COMPLETED
- [X] T034 Connect email repository to WorkManager with notification channels ✅ COMPLETED
- [X] T035 Implement UI progress tracking using LiveData and Material Design progress components ✅ COMPLETED

## Phase 3.6: Polish ✅ COMPLETED
- [X] T036 [P] Unit tests for EMA calculation accuracy using JUnit in app/src/test/java/domain/calculations/EMACalculationTest.kt ✅ COMPLETED
- [X] T037 [P] Unit tests for MACD calculation accuracy using JUnit in app/src/test/java/domain/calculations/MACDCalculationTest.kt ✅ COMPLETED
- [X] T038 [P] Unit tests for buy signal logic using JUnit in app/src/test/java/domain/calculations/BuySignalTest.kt ✅ COMPLETED
- [X] T039 [P] Performance tests for large watchlist using Android Test in app/src/androidTest/java/performance/WatchlistPerformanceTest.kt ✅ COMPLETED
- [X] T040 [P] Security audit tests for Android Keystore and encryption in app/src/androidTest/java/security/SecurityAuditTest.kt ✅ COMPLETED
- [X] T041 [P] UI responsiveness tests for various screen sizes using Espresso in app/src/androidTest/java/ui/ResponsiveUiTest.kt ✅ COMPLETED
- [X] T042 [P] API rate limiting tests using MockWebServer in app/src/androidTest/java/data/remote/ApiResilienceTest.kt ✅ COMPLETED
- [X] T043 [P] Configure ProGuard/R8 obfuscation rules for release builds in app/proguard-rules.pro ✅ COMPLETED
- [X] T044 [P] Set up Android App Bundle build configuration and Play Store metadata in app/build.gradle ✅ COMPLETED
- [X] T045 [P] Material Design 3 accessibility compliance testing with TalkBack and minimum AA standards in app/src/androidTest/java/ui/AccessibilityTest.kt ✅ COMPLETED

## Dependencies
**Critical Path Dependencies:**
- Project structure (T001) must complete before all other setup tasks (T002-T006)
- Setup phase (T001-T006) must complete before all other phases
- All contract tests (T007-T014) must be written and FAILING before implementation (T015-T030)
- Entity models (T015-T019) must complete before database setup (T021) and services (T022-T026)
- Technical calculations (T020) must complete before scanner service (T025)
- Database helper (T021) must complete after entities (T015-T019) and before all services that use persistence
- Services (T022-T026) must complete before UI implementation (T027-T030)
- UI screens (T027-T028) must complete before integration tasks (T031-T035)
- Core functionality (T015-T035) must complete before polish phase (T036-T045) ✅ ALL COMPLETED

**Parallel Execution Groups:**
- **Setup Phase**: T002 must complete first, then T003, T004, T005, T006 can run in parallel (different files)
- **Contract Tests**: T007, T008, T009, T010, T011, T012, T013, T014 can run in parallel (different test files)
- **Entity Models**: T015, T016, T017, T018, T019, T020 can run in parallel (different model files)
- **Database Setup**: T021 must wait for entities (T015-T019) to complete
- **Services**: T022, T023, T024, T026 can run in parallel after T021; T025 must wait for T020
- **Polish Phase**: T036, T037, T038, T039, T040, T041, T042, T043, T044, T045 can run in parallel (different files)

## Parallel Execution Examples

### Contract Tests Phase (can run simultaneously)
```bash
# Launch T007-T014 together:
Task: "Contract test for authentication service in test/contract/authentication_service_test.dart"
Task: "Contract test for configuration service in test/contract/configuration_service_test.dart"
Task: "Contract test for scanner service in test/contract/scanner_service_test.dart"
Task: "Contract test for email service in test/contract/email_service_test.dart"
Task: "Integration test for user authentication flow in test/integration/auth_flow_test.dart"
Task: "Integration test for configuration persistence in test/integration/config_persistence_test.dart"
Task: "Integration test for async scanning workflow in test/integration/scan_workflow_test.dart"
Task: "UI navigation test between Configuration and Main screens in test/widget/navigation_test.dart"
```

### Entity Models Phase (can run simultaneously)
```bash
# Launch T015-T020 together:
Task: "User entity model in app/src/main/java/data/local/entities/UserEntity.kt"
Task: "Configuration entity model in app/src/main/java/data/local/entities/ConfigurationEntity.kt"
Task: "WatchlistItem entity model in app/src/main/java/data/local/entities/WatchlistItemEntity.kt"
Task: "ScanResult entity model in app/src/main/java/data/local/entities/ScanResultEntity.kt"
Task: "Report entity model in app/src/main/java/data/local/entities/ReportEntity.kt"
Task: "Technical analysis calculations in app/src/main/java/domain/calculations/TechnicalIndicators.kt"
```

### Services Phase (sequential dependencies)
```bash
# After T021 (Database) completes, launch T022, T023, T024, T026 in parallel:
Task: "Authentication service in app/src/main/java/data/auth/AuthenticationRepository.kt"
Task: "Configuration repository in app/src/main/java/data/repository/ConfigurationRepository.kt"
Task: "Market data service in app/src/main/java/data/remote/MarketDataService.kt"
Task: "Email service in app/src/main/java/data/repository/EmailRepository.kt"
# Then T025 after T020 completes:
Task: "Scanner service in app/src/main/java/data/repository/ScannerRepository.kt"
```

### Polish Phase (can run simultaneously)
```bash
# Launch T036-T045 together:
Task: "Unit tests for EMA calculation accuracy in test/unit/EMA_calculation_test.dart"
Task: "Unit tests for MACD calculation accuracy in test/unit/MACD_calculation_test.dart"
Task: "Unit tests for buy signal logic in test/unit/buy_signal_test.dart"
Task: "Performance tests for large watchlist processing in test/performance/watchlist_performance_test.dart"
Task: "Security audit tests for encryption and credential handling in test/security/security_audit_test.dart"
Task: "Mobile UI responsiveness tests for various screen sizes in test/widget/responsive_ui_test.dart"
Task: "API rate limiting and fallback tests in test/integration/api_resilience_test.dart"
Task: "Material Design 3 accessibility compliance testing with TalkBack in test/accessibility/accessibility_test.dart"
```

## Dependency Validation Matrix

| Task | Depends On | Reason | Parallel Safe |
|------|------------|--------|---------------|
| T001 | None | Project foundation | No - must be first |
| T002-T006 | T001 | Need project structure | Yes - different files |
| T007-T014 | T001-T006 | Need setup complete | Yes - different test files |
| T015-T019 | T007-T014 | TDD - tests first | Yes - different entity files |
| T020 | T007-T014 | TDD - tests first | Yes - calculations independent |
| T021 | T015-T019 | Need entity models for DAO | No - must wait for entities |
| T022-T024,T026 | T021 | Need database setup | Yes - different service files |
| T025 | T020, T021 | Need calculations + database | No - depends on T020 |
| T027-T030 | T022-T026 | Need services for ViewModels | Sequential - UI layer |
| T031-T035 | T027-T030 | Need UI for integration | Sequential - integration layer |
| T036-T045 | T031-T035 | Need complete system | Yes - different test files |

## Notes
- **[P] tasks** = different files, no dependencies, can run in parallel
- **Sequential tasks** = same file or dependent functionality, must run in order
- **TDD Compliance**: All tests (T007-T014) must be written and failing before ANY implementation
- **Constitution Compliance**: All tasks follow Android-first, security-first, and Material Design principles
- **Commit Strategy**: Commit after completing each task for proper version control
- **Testing Strategy**: Run `./gradlew test` and `./gradlew connectedAndroidTest` after implementation tasks
- **Build Strategy**: Use Android App Bundle format with ProGuard obfuscation for release builds

## Task Generation Rules Applied
✅ **Contract Rule**: Each of 4 service contracts → dedicated contract test task (T007-T010)
✅ **Entity Rule**: Each of 5 entities → model creation task (T015-T019)  
✅ **Service Rule**: Each service → implementation task (T022-T026)
✅ **UI Rule**: Each screen → UI implementation task (T027-T028)
✅ **Integration Rule**: Each major integration → dedicated task (T031-T035)
✅ **Parallel Rule**: Different files marked [P], same files sequential
✅ **TDD Rule**: Tests before implementation strictly enforced
✅ **Dependency Rule**: Models before services, services before UI, core before polish

## Validation Checklist
✅ **All contracts have corresponding tests**: 4 services = 4 contract tests (T007-T010)
✅ **All entities have model tasks**: 5 entities = 5 model tasks (T015-T019)
✅ **All tests come before implementation**: Tests (T007-T014) before implementation (T015+)
✅ **Critical path dependencies resolved**: T001 sequential, T021 after entities, T025 after calculations
✅ **Parallel tasks are truly independent**: [P] tasks use different files with no shared dependencies
✅ **Each task specifies exact file path**: All tasks include precise Android app/ file paths
✅ **No task conflicts with parallel tasks**: Verified no [P] tasks modify same files
✅ **Constitutional compliance**: All tasks align with security-first, simplicity-first Android principles
✅ **Android-specific considerations**: Native Android structure, MVVM patterns, Material Design addressed

---

**Tasks Complete**: ✅ Initial 45 tasks completed (subject to remediation below). Additional coverage tasks pending.

## Phase 3.7: Remediation & Coverage Extensions (Added Post-Analysis)
The following tasks address uncovered requirements (FR-029–FR-037, clarifications to FR-006, FR-018, FR-021, FR-022, FR-023) and quality gaps identified in cross-artifact analysis. Numbering continues sequentially.

- [ ] T046 Biometric enrollment & fallback credential UI (FR-034, FR-006) in `app/src/main/java/ui/auth/BiometricSetupFragment.kt` with tests `app/src/androidTest/java/ui/auth/BiometricSetupTest.kt`
- [ ] T047 Session timeout enforcement & auto-logout implementation + unit test for inactivity timer (FR-030) in Authentication layer (`SessionManager`) test `SessionTimeoutTest.kt`
- [ ] T048 API fallback implementation (primary → secondary provider) with simulated rate-limit integration test using MockWebServer (FR-031) in `MarketDataService` tests `ApiFallbackTest.kt`
- [ ] T049 Empty-result email template test (FR-036) verifying presence of required summary & message in `EmailRepositoryTest.kt`
- [ ] T050 Dynamic theming & Material 3 dynamic color integration + light/dark snapshot tests (NFR-006) `ThemeIntegrationTest.kt`
- [ ] T051 Accessibility semantic roles & content descriptions audit (NFR-007) adding tests for progress announcements `AccessibilitySemanticsTest.kt`
- [ ] T052 Configurable watchlist limit UI control + validation tests (FR-032, FR-021) in `ConfigurationFragment` & `ConfigurationViewModelTest.kt`
- [ ] T053 Concurrency stress test for duplicate scan trigger suppression (FR-037) `ScanConcurrencyTest.kt`
- [ ] T054 HTML email formatting precision & column ordering unit test (FR-013, FR-023) `EmailFormattingTest.kt`
- [ ] T055 Performance instrumentation (startup time, frame pacing, memory peak) with benchmark module (FR-033, NFR-001, NFR-003) `PerformanceInstrumentationTest.kt`
- [ ] T056 Key rotation workflow implementation & test (FR-018 clarified, FR-035) `KeyRotationTest.kt`
- [ ] T057 Resume in-progress scan persistence & relaunch test (FR-029) `ScanResumeTest.kt`

### Dependency Notes (Remediation)
T046 precedes T047 (auth context). T048 depends on existing network stack tasks (T024, T042). T049 after email service (T026). T050–T051 independent of others except base UI (T027–T030). T052 after configuration repository (T023). T053 after scanner service (T025). T054 after email service (T026). T055 after core & UI complete. T056 after encryption setup (T004, T021). T057 after scanner service & WorkManager integration (T025, T033).

### Coverage Mapping (Added Tasks)
- FR-029 → T057
- FR-030 → T047
- FR-031 → T048
- FR-032 → T052
- FR-033 → T055
- FR-034 → T046
- FR-035 → T056
- FR-036 → T049
- FR-037 → T053

### Updated Quality Gates
- No deployment until T046–T057 complete.
- Add explicit startup time & frame pacing benchmark (T055) prior to release readiness.

---

### Environment Hardening (Post-T045 Enhancements)
Implemented after baseline completion to stabilize builds and diagnostics:

1. Pinned Gradle JDK via `org.gradle.java.home` (Java 17) to eliminate daemon JDK drift causing intermittent `jlink` transform failures.
2. Standardized javac target (release 17) through root build script to match Kotlin `jvmTarget` and ensure consistent bytecode.
3. Added `envDiagnostics` Gradle task for quick CI/debug introspection (Gradle version, runtime JDK, configuration cache state).
4. Enabled configuration cache to accelerate iterative local/CI builds (monitor for plugin incompatibilities; revert if instability observed).
5. Retained explicit `--add-opens` JVM flags in `org.gradle.jvmargs` pending future AGP/Kotlin/Hilt upgrades that reduce reflective access requirements.

Future Recommendations:
- Revisit need for `--add-opens` after upgrading to AGP 8.5+ and Kotlin 2.x.
- Optionally gate CI builds with `:envDiagnostics` pre-step to assert environment invariants.
- Evaluate migration to Java 21 only after confirming all annotation processors & KSP plugins are verified on that runtime.

---