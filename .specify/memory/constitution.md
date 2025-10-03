<!--
Sync Impact Report:
Version Change: Initial → 1.0.0
Added Sections: Core Principles (5), Security Requirements, Development Standards, Governance
Modified Principles: N/A (Initial creation)
Templates Status:
- plan-template.md: ✅ Constitution Check gates updated
- spec-template.md: ✅ Aligned with mobile app requirements  
- tasks-template.md: ✅ Updated for security and async patterns
Follow-up TODOs: None
-->

# Weekly Stock Scanner Constitution

## Core Principles

### I. Security-First (NON-NEGOTIABLE)
Financial data requires maximum security protection using Android best practices. All user authentication must use Android Keystore for credential storage with biometric authentication support. Personal data storage (watchlists, email addresses) MUST be encrypted using SQLCipher database with AES-256 encryption. No hardcoded credentials or API keys - use Android Keystore exclusively. All external API calls must use HTTPS with certificate pinning and proper network security config. User sessions must implement proper timeout (30 minutes) and secure logout with encrypted session tokens.

**Rationale:** Financial applications handle sensitive personal and market data that requires Android's highest security standards including hardware-backed keystore, encrypted storage, and biometric authentication to protect user privacy and prevent unauthorized access.

### II. Simplicity-First Design
Application architecture MUST prioritize simplicity over complexity. Features should follow the principle of least surprise. Each screen serves one primary purpose with minimal cognitive load. Code structure must be straightforward and maintainable by any team member. Avoid over-engineering - implement only what the user story requires.

**Rationale:** Simple applications are more reliable, easier to maintain, and provide better user experience, especially for financial tools where clarity is critical.

### III. Clean Android Interface
User interface must follow Material Design 3 guidelines with dynamic color theming and proper component usage. Navigation between Configuration and Main screens must use Material navigation components (bottom navigation or navigation drawer). Status messages must use Material snackbars and proper elevation. Input validation must use Material text fields with error states and immediate feedback. The app must support all Android screen densities (ldpi to xxxhdpi), sizes (320dp+ phones, 600dp+ tablets), and orientations with proper safe area handling.

**Rationale:** Android users expect Material Design 3 interfaces that follow current platform conventions, support dynamic theming, and provide consistent experiences across all Android devices and form factors.

### IV. Asynchronous Operations (MANDATORY)
All data fetching, processing, and email operations MUST run asynchronously using Android WorkManager for background tasks and coroutines for UI operations to prevent blocking. Progress indicators must use Material Design progress components during long-running operations. Users must be able to navigate away from operations with proper Android lifecycle handling. Network operations must use OkHttp with proper timeouts (30 seconds) and exponential backoff retry mechanisms. Background processing must respect Android's execution limits and use foreground services when appropriate.

**Rationale:** Financial data processing can be time-intensive; Android's background execution limits and battery optimization require proper use of WorkManager, foreground services, and lifecycle-aware components to maintain professional user experience.

### V. Test-First Development
Critical path functionality (authentication, data persistence, calculation accuracy) requires comprehensive test coverage before implementation using Android testing frameworks. Each technical indicator calculation must have JUnit unit tests with MockK for dependencies and known inputs/outputs. Integration tests required using Room in-memory database for persistence and MockWebServer for API testing. Espresso UI tests required for navigation flows and accessibility testing with TalkBack. Minimum 80% code coverage for business logic with static analysis using Android Lint and SonarQube.

**Rationale:** Financial calculations and user data handling demand accuracy and reliability that can only be ensured through Android-specific testing approaches including instrumented tests, UI automation, and proper mocking of Android system dependencies.

## Security Requirements

All authentication mechanisms must integrate with device security features where available. Personal data encryption must use industry-standard algorithms. API communications must implement proper error handling without exposing sensitive details in logs or user messages. Security audit trails required for configuration changes and scan executions.

## Development Standards

### Android Architecture Requirements
Code must follow MVVM pattern with Repository abstraction and Android Architecture Components (ViewModel, LiveData, Room). Use Kotlin as primary language with proper coroutines for asynchronous operations. Configuration management must use Android's build variants and secure environment-specific settings in Android Keystore. Error handling must be comprehensive using sealed classes for state management and Material Design components for user feedback.

### Performance and Quality Standards
Performance optimization required for weekly dataset processing with memory-efficient data structures and proper Android lifecycle management. Cold app startup must be under 2 seconds, UI rendering at 60fps with <16ms frame times. Use BigDecimal for all financial calculations to ensure accuracy. Implement proper ProGuard/R8 obfuscation for release builds. Follow Android's background execution limits and battery optimization guidelines.

### Material Design Compliance
All UI components must use Material Design 3 library with proper theming, typography (Roboto), and dynamic colors. Minimum touch target size of 48dp for accessibility. Support dark/light theme switching and respect system theme preferences. Implement proper elevation and motion patterns according to Material Design specifications.

## Governance

### Android Platform Requirements
- **Minimum SDK**: Android 8.0 (API 26) for security and performance features
- **Target SDK**: Latest stable Android version for Play Store compliance
- **Architecture**: Single-activity with Navigation Component and MVVM pattern
- **Dependencies**: Jetpack libraries preferred, minimize third-party dependencies
- **Security**: Android Keystore, SQLCipher, certificate pinning, biometric authentication

### Quality Gates
- All code changes require peer review and automated testing
- Minimum 80% test coverage for business logic components
- Static analysis with Android Lint and security-focused rules
- Performance benchmarks: startup time, memory usage, UI responsiveness
- Accessibility compliance (minimum AA level) with TalkBack testing

### Release Requirements
- Use Android App Bundle (.aab) format for Play Store distribution
- Enable Play App Signing for secure key management
- Complete Play Console Data Safety declarations for financial app compliance
- Implement crash reporting (Firebase Crashlytics) and performance monitoring
- Follow semantic versioning and maintain proper release notes

This constitution supersedes all other development practices and guidelines. Any feature that cannot comply with these principles must be redesigned or rejected. Constitution amendments require documentation of rationale, impact analysis, and migration plan for existing code. All code reviews must explicitly verify compliance with security, simplicity, and asynchronous operation requirements.

**Version**: 1.0.0 | **Ratified**: 2025-09-28 | **Last Amended**: 2025-09-28