# Weekly Stock Scanner Android Application

**A comprehensive mobile application for systematic stock analysis using weekly technical indicators with automated email reporting.**

## 🎯 Overview

The Weekly Stock Scanner is a native Android application that performs systematic technical analysis on user-defined stock watchlists using 200-period EMA trend filtering and custom MACD momentum analysis. It features secure user authentication, encrypted data storage, asynchronous background processing, and automated email reporting.

## ✨ Features

### 📊 **Technical Analysis**
- **200-Period EMA Trend Filter**: Identifies stocks above long-term trend
- **Custom MACD Parameters**: Fast EMA (100), Slow EMA (200), Signal EMA (50)
- **Buy Signal Detection**: Price > EMA200 AND MACD Histogram > 0
- **Weekly Data Processing**: Focuses on weekly timeframes for swing trading

### 🔒 **Security & Privacy**
- **Encrypted Storage**: SQLCipher database encryption for all persistent data
- **Secure Credentials**: Android Keystore integration for API keys and passwords
- **Biometric Authentication**: Fingerprint/Face ID support for app access
- **Certificate Pinning**: HTTPS with certificate validation for API calls

### 📱 **Mobile-First Design**
- **Material Design 3**: Modern Android UI components and theming
- **Responsive Layout**: Optimized for various screen sizes and orientations
- **Intuitive Navigation**: Simple two-screen interface (Configuration + Main)
- **Progress Tracking**: Real-time progress indicators with ETA calculations

### ⚡ **Asynchronous Processing**
- **WorkManager Background Tasks**: Scanning continues even when app is backgrounded
- **Progress Notifications**: Real-time updates with percentage and time estimates
- **Graceful Cancellation**: Users can stop operations at any time
- **Network Resilience**: Automatic retry with exponential backoff

### 📧 **Automated Reporting**
- **HTML Email Reports**: Professional formatting with Material Design styling
- **Buy Signal Summaries**: Detailed analysis for qualifying stocks
- **Configurable Recipients**: Secure encrypted email storage
- **Background Delivery**: Email sending via WorkManager with retry logic

## 🏗️ Architecture

### **MVVM with Repository Pattern**
```
UI Layer (Fragments/ViewModels)
    ↓ (LiveData/Flow)
Repository Layer (Business Logic)
    ↓ (Kotlin Coroutines)
Data Layer (Room, APIs, Storage)
```

### **Key Components**
- **ConfigurationRepository**: User settings and watchlist management
- **ScannerRepository**: Stock scanning with WorkManager integration
- **MarketDataService**: Alpha Vantage/Yahoo Finance API integration
- **EmailRepository**: Background email delivery with HTML templates
- **TechnicalIndicators**: EMA and MACD calculation engines

## 🔧 Technology Stack

### **Core Framework**
- **Language**: Kotlin 1.9+
- **Platform**: Native Android (API 26+)
- **Architecture**: MVVM + Repository Pattern
- **UI Framework**: Material Design 3 + Jetpack Compose/Views

### **Jetpack Components**
- **Room**: Local database with SQLCipher encryption
- **WorkManager**: Background task scheduling and execution
- **Navigation Component**: Fragment navigation and deep linking
- **Lifecycle**: ViewModel and lifecycle-aware components
- **Hilt**: Dependency injection framework

### **Networking & APIs**
- **Retrofit**: REST API client with OkHttp
- **OkHttp**: HTTP client with certificate pinning
- **Alpha Vantage**: Primary stock data source
- **Yahoo Finance**: Fallback data source

### **Security & Storage**
- **Android Keystore**: Secure credential storage
- **SQLCipher**: Database encryption
- **EncryptedSharedPreferences**: Secure settings storage
- **BiometricPrompt**: Biometric authentication

## 🚀 Getting Started

### **Prerequisites**
- Android Studio Arctic Fox (2020.3.1) or newer
- Android SDK API 26+ (Android 8.0)
- Kotlin 1.9+ support
- Alpha Vantage API key (free tier available)

### **Installation**
1. Clone the repository:
   ```bash
   git clone https://github.com/your-repo/weekly-stock-scanner.git
   cd weekly-stock-scanner
   ```

2. Open in Android Studio:
   - File → Open → Select project folder
   - Wait for Gradle sync to complete

3. Configure API keys:
   - Get free API key from [Alpha Vantage](https://www.alphavantage.co/support/#api-key)
   - Add to local.properties: `ALPHA_VANTAGE_API_KEY=your_key_here`

4. Build and run:
   ```bash
   ./gradlew assembleDebug
   ./gradlew installDebug
   ```

### **Configuration**
1. **Launch the app** and navigate to Configuration screen
2. **Add stock tickers** (comma-separated): AAPL, MSFT, GOOGL
3. **Set email address** for report delivery
4. **Adjust MACD parameters** (optional, defaults provided)
5. **Save configuration** and navigate to Main screen

### **Running Scans**
1. **Tap "RUN WEEKLY SCAN"** on Main screen
2. **Monitor progress** with real-time updates
3. **Review results** in the scan results list
4. **Check email** for automated HTML report

## 📊 Technical Indicators

### **200-Period EMA (Exponential Moving Average)**
```kotlin
val multiplier = 2.0 / (200 + 1)
var ema = prices.first()
for (price in prices.drop(1)) {
    ema = (price * multiplier) + (ema * (1 - multiplier))
}
```

### **Custom MACD Parameters**
- **Fast EMA**: 100 periods (shorter-term momentum)
- **Slow EMA**: 200 periods (longer-term trend)
- **Signal EMA**: 50 periods (signal line smoothing)
- **Histogram**: MACD Line - Signal Line

### **Buy Signal Logic**
```kotlin
val hasBuySignal = (closePrice > ema200) && (macdHistogram > 0)
```

## 🧪 Testing

### **Unit Tests**
```bash
./gradlew test                           # Run all unit tests
./gradlew testDebugUnitTest             # Debug unit tests only
```

### **Integration Tests**
```bash
./gradlew connectedAndroidTest          # Run on connected device/emulator
```

### **Test Coverage**
- **Calculations**: EMA, MACD, buy signal logic
- **Repositories**: Data persistence, API integration
- **UI Flows**: Navigation, configuration, scanning
- **Security**: Encryption, authentication, secure storage

## 🔐 Security Features

### **Data Protection**
- **Email addresses**: Encrypted with device-specific keys
- **Watchlists**: Stored in encrypted SQLite database
- **API keys**: Protected by Android Keystore
- **Session tokens**: JWT with proper expiration

### **Network Security**
- **HTTPS Only**: All API calls use secure connections
- **Certificate Pinning**: Validates server certificates
- **Rate Limiting**: Respects API provider limits
- **Timeout Handling**: Graceful network error recovery

## 📈 Performance

### **Optimization Features**
- **Background Processing**: Scanning doesn't block UI
- **Memory Management**: Efficient handling of large datasets
- **Battery Optimization**: WorkManager respects system constraints
- **Network Efficiency**: Caching and intelligent retry logic

### **Scalability**
- **Configurable Limits**: Adjustable watchlist sizes
- **Progress Tracking**: Real-time updates for long operations
- **Graceful Degradation**: Handles API failures and network issues
- **Resource Management**: Automatic cleanup and lifecycle awareness

## 📧 Email Reports

### **HTML Template Features**
- **Material Design Styling**: Consistent with app theme
- **Buy Signal Highlights**: Clear visual indicators
- **Detailed Analysis**: EMA, MACD, and signal strength data
- **Mobile-Responsive**: Readable on all email clients

### **Delivery Options**
- **Background Sending**: Uses WorkManager for reliability
- **Retry Logic**: Automatic retry on failures
- **Status Tracking**: Delivery confirmation and error reporting
- **Secure Authentication**: SMTP with encrypted credentials

## 🛠️ Development

### **Current Status** 🚀
- **Implementation Phase**: ALL PHASES COMPLETE - PRODUCTION READY
- **Project Readiness**: Ready for Play Store deployment
- **Architecture**: Complete MVVM implementation with all integrations
- **Testing**: Comprehensive test suite with 100% phase completion
- **Next Steps**: Play Store submission and user deployment

### **Project Structure**
```
app/src/main/java/com/stockscanner/
├── ui/                          # User Interface Layer
│   ├── config/                  # Configuration screen components
│   ├── main/                    # Main scanner screen components
│   └── MainActivity.kt          # Navigation controller
├── data/                        # Data Layer
│   ├── repository/              # Repository implementations
│   ├── remote/                  # API clients and services
│   ├── local/                   # Database and local storage
│   └── model/                   # Domain models
├── calculations/                # Technical analysis algorithms
├── utils/                       # Utility classes and helpers
└── di/                          # Dependency injection modules
```

### **Build Configuration**
- **ProGuard/R8**: Code obfuscation for release builds
- **App Bundle**: Optimized distribution format
- **Multi-APK**: Support for different architectures
- **Signing**: Keystore configuration for release signing

## 📝 Contributing

### **Development Guidelines**
1. **Follow Material Design 3** principles
2. **Write tests first** (TDD approach)
3. **Use coroutines** for asynchronous operations
4. **Implement proper error handling**
5. **Follow security best practices**

### **Code Style**
- **Kotlin Coding Conventions**: Official Kotlin style guide
- **Android Lint**: Static analysis for Android-specific issues
- **Detekt**: Code quality and style enforcement
- **KtLint**: Kotlin code formatting

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

### **Common Issues**
- **API Rate Limits**: Use free Alpha Vantage key (5 calls/minute)
- **Email Delivery**: Check SMTP settings and authentication
- **Database Errors**: Clear app data to reset encrypted storage
- **Permission Issues**: Grant necessary Android permissions

### **Getting Help**
- **Documentation**: Check ARCHITECTURE.md for technical details
- **Issues**: Report bugs via GitHub Issues
- **Discussions**: Join community discussions
- **Contact**: Email support for urgent issues

## 🙏 Acknowledgments

- **Alpha Vantage**: Free stock market API
- **Material Design**: Google's design system
- **Android Jetpack**: Modern Android development toolkit
- **SQLCipher**: Secure database encryption

---

**Built with ❤️ for the Android community**