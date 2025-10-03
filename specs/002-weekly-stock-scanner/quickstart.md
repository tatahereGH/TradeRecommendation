# Quick Start Guide: Weekly Stock Scanner Mobile Application

**Version**: 1.0.0  
**Target Audience**: Developers implementing the Weekly Stock Scanner  
**Prerequisites**: Flutter/Dart development environment, device testing capability

## 5-Minute Setup

### 1. Environment Setup
```bash
# Verify Flutter installation
flutter doctor

# Clone and navigate to project
cd weekly-stock-scanner

# Install dependencies
flutter pub get

# Verify device connection
flutter devices
```

### 2. Configuration Files
Create essential configuration files:

```yaml
# pubspec.yaml - Key dependencies
dependencies:
  flutter_secure_storage: ^9.0.0    # Encrypted local storage
  sqflite_sqlcipher: ^2.0.0         # Database with encryption
  http: ^1.1.0                      # API client
  mailer: ^6.0.1                    # SMTP email functionality

dev_dependencies:
  flutter_test: ^3.0.0
  mockito: ^5.4.0                   # Mock testing
```

```dart
// lib/config/app_config.dart
class AppConfig {
  static const String alphaVantageBaseUrl = 'https://www.alphavantage.co/query';
  static const String yahooFinanceBaseUrl = 'https://query1.finance.yahoo.com/v7/finance/quote';
  static const int maxWatchlistSize = 50;
  static const int apiRateLimitPerMinute = 5;
  static const Duration sessionTimeout = Duration(hours: 24);
}
```

### 3. Database Schema Setup
```dart
// lib/data/database_helper.dart
class DatabaseHelper {
  static const String _databaseName = 'stock_scanner.db';
  static const int _databaseVersion = 1;
  
  // Initialize encrypted database
  static Future<Database> _initDatabase() async {
    String path = join(await getDatabasesPath(), _databaseName);
    String password = await _getEncryptionKey();
    
    return await openDatabase(
      path,
      version: _databaseVersion,
      password: password,  // SQLCipher encryption
      onCreate: _createTables,
    );
  }
}
```

## Core Implementation Flow

### Phase 1: Authentication & Security (Week 1)

```dart
// lib/services/auth_service.dart
class AuthService {
  static const _storage = FlutterSecureStorage();
  
  Future<AuthResult> authenticateUser() async {
    // Use device biometrics or PIN for authentication
    final credentials = await _getDeviceCredentials();
    
    // Generate JWT session token
    final sessionToken = await _generateSessionToken(credentials);
    
    // Store encrypted session
    await _storage.write(
      key: 'session_token', 
      value: sessionToken,
    );
    
    return AuthResult.success(sessionToken);
  }
}
```

**Testing Checkpoint**:
```bash
flutter test test/services/auth_service_test.dart
# Verify: User authentication, session management, secure storage
```

### Phase 2: Configuration Management (Week 1)

```dart
// lib/services/config_service.dart
class ConfigService {
  Future<void> saveConfiguration(UserConfig config) async {
    // Validate email and ticker formats
    final validationResult = await _validateConfiguration(config);
    
    // Encrypt sensitive data
    final encryptedConfig = await _encryptConfiguration(config);
    
    // Store in encrypted database
    await _database.insert('configurations', encryptedConfig.toMap());
    
    // Log audit trail
    await _auditLogger.logConfigChange(config.userId, 'UPDATE');
  }
}
```

**Testing Checkpoint**:
```bash
flutter test test/services/config_service_test.dart
# Verify: Configuration persistence, email validation, ticker validation
```

### Phase 3: Data Fetching & API Integration (Week 2)

```dart
// lib/services/market_data_service.dart
class MarketDataService {
  final ApiRateLimiter _rateLimiter = ApiRateLimiter();
  
  Future<StockData> fetchStockData(String ticker) async {
    // Check rate limits
    await _rateLimiter.waitForSlot();
    
    try {
      // Primary: Alpha Vantage
      return await _fetchFromAlphaVantage(ticker);
    } catch (e) {
      // Fallback: Yahoo Finance
      return await _fetchFromYahooFinance(ticker);
    }
  }
}
```

**Testing Checkpoint**:
```bash
flutter test test/services/market_data_service_test.dart
# Verify: API integration, rate limiting, fallback logic
```

### Phase 4: Technical Analysis Engine (Week 2)

```dart
// lib/calculations/technical_indicators.dart
class TechnicalIndicators {
  static double calculateEMA(List<double> prices, int periods) {
    final multiplier = 2.0 / (periods + 1);
    double ema = prices.first;
    
    for (int i = 1; i < prices.length; i++) {
      ema = (prices[i] * multiplier) + (ema * (1 - multiplier));
    }
    
    return ema;
  }
  
  static MACDResult calculateMACD(List<double> prices) {
    final fastEMA = calculateEMA(prices, 100);
    final slowEMA = calculateEMA(prices, 200);
    final macdLine = fastEMA - slowEMA;
    
    // Calculate signal line (50-period EMA of MACD line)
    final signalLine = calculateEMA([macdLine], 50);
    final histogram = macdLine - signalLine;
    
    return MACDResult(fastEMA, slowEMA, macdLine, signalLine, histogram);
  }
}
```

**Testing Checkpoint**:
```bash
flutter test test/calculations/technical_indicators_test.dart
# Verify: EMA accuracy, MACD calculations, buy signal logic
```

### Phase 5: Asynchronous Scanning (Week 3)

```dart
// lib/services/scanner_service.dart
class ScannerService {
  Stream<ScanProgress> executeScan(String configId) async* {
    final config = await _configService.getConfiguration(configId);
    final tickers = config.tickerSymbols;
    
    yield ScanProgress(phase: 'VALIDATING', percentComplete: 0);
    
    for (int i = 0; i < tickers.length; i++) {
      final ticker = tickers[i];
      
      try {
        // Fetch data asynchronously
        final stockData = await _marketDataService.fetchStockData(ticker);
        
        // Calculate indicators
        final analysis = await _performTechnicalAnalysis(stockData);
        
        // Update progress
        yield ScanProgress(
          phase: 'CALCULATING',
          tickersProcessed: i + 1,
          totalTickers: tickers.length,
          percentComplete: ((i + 1) / tickers.length * 100).round(),
        );
        
      } catch (e) {
        // Handle individual ticker errors gracefully
        _handleTickerError(ticker, e);
      }
    }
    
    yield ScanProgress(phase: 'COMPLETED', percentComplete: 100);
  }
}
```

**Testing Checkpoint**:
```bash
flutter test test/services/scanner_service_test.dart
# Verify: Async progress reporting, error handling, buy signal detection
```

### Phase 6: User Interface (Week 3)

```dart
// lib/screens/main_screen.dart
class MainScreen extends StatefulWidget {
  @override
  _MainScreenState createState() => _MainScreenState();
}

class _MainScreenState extends State<MainScreen> {
  bool _scanInProgress = false;
  ScanProgress? _currentProgress;
  
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text('Stock Scanner'),
        actions: [
          Text('User: ${_authService.currentUser?.displayName}'),
        ],
      ),
      body: Column(
        children: [
          if (_scanInProgress) _buildProgressIndicator(),
          ElevatedButton(
            onPressed: _scanInProgress ? null : _startScan,
            child: Text('RUN WEEKLY SCAN'),
          ),
          _buildNavigationButton(),
        ],
      ),
    );
  }
  
  void _startScan() async {
    setState(() => _scanInProgress = true);
    
    await for (final progress in _scannerService.executeScan(_currentConfigId)) {
      setState(() => _currentProgress = progress);
      
      if (progress.phase == 'COMPLETED') {
        setState(() => _scanInProgress = false);
        _showScanComplete();
      }
    }
  }
}
```

### Phase 7: Email Reporting (Week 4)

```dart
// lib/services/email_service.dart
class EmailService {
  Future<void> sendReport(ScanResults results, String recipientEmail) async {
    final htmlContent = await _generateHTMLReport(results);
    
    final smtpServer = SmtpServer(
      _smtpConfig.host,
      port: _smtpConfig.port,
      ssl: _smtpConfig.secure,
      username: _smtpConfig.username,
      password: await _getDecryptedPassword(),
    );
    
    final message = Message()
      ..from = Address(_smtpConfig.fromEmail)
      ..recipients.add(recipientEmail)
      ..subject = 'Weekly Stock Scanner Results - ${DateTime.now().toIso8601String().split('T')[0]}'
      ..html = htmlContent;
    
    try {
      await send(message, smtpServer);
      await _logSuccessfulDelivery(results.scanId, recipientEmail);
    } catch (e) {
      await _handleEmailError(e, results.scanId);
    }
  }
}
```

## Development Workflow

### Daily Development Cycle
```bash
# 1. Start development session
git pull origin main
flutter pub get

# 2. Run tests before changes
flutter test

# 3. Implement features with TDD approach
flutter test --watch test/path/to/specific_test.dart

# 4. Manual testing on device
flutter run --debug

# 5. End session with clean commit
git add .
git commit -m "feat: implement [feature] per constitution requirements"
git push origin feature-branch
```

### Testing Strategy
```bash
# Unit tests (run continuously during development)
flutter test

# Integration tests (run before commits)
flutter test integration_test/

# Widget tests (UI components)
flutter test test/widgets/

# Manual testing checklist
flutter run --profile  # Test performance
flutter run --release  # Test production build
```

## Debugging Tools

### Common Issues & Solutions

**Database Encryption Issues**:
```bash
# Check if SQLCipher is properly configured
flutter doctor -v
# Verify: SQLCipher plugin installed correctly
```

**API Rate Limiting**:
```dart
// Add debug logging for rate limit monitoring
class ApiRateLimiter {
  void logRateLimit(String message) {
    if (kDebugMode) {
      print('Rate Limit: $message');
    }
  }
}
```

**Authentication Failures**:
```bash
# Test secure storage functionality
flutter test test/services/secure_storage_test.dart
# Check device biometric setup
```

### Performance Monitoring
```dart
// Add performance tracking in development
class PerformanceTracker {
  static void trackScanPerformance(String operation, Duration duration) {
    if (kDebugMode) {
      print('Performance: $operation took ${duration.inMilliseconds}ms');
    }
  }
}
```

## Production Deployment

### Release Checklist
- [ ] All unit tests passing (`flutter test`)
- [ ] Integration tests verified on physical devices
- [ ] Security audit completed (encrypted storage, API keys)
- [ ] Performance testing with large watchlists
- [ ] Email delivery tested with major providers (Gmail, Outlook)
- [ ] Constitution compliance verified
- [ ] User acceptance testing completed

### Build Commands
```bash
# Android release build
flutter build apk --release

# iOS release build (requires macOS)
flutter build ios --release

# Generate app signing keys
keytool -genkey -v -keystore release-key.keystore -alias key-alias -keyalg RSA -keysize 2048 -validity 10000
```

## Next Steps

1. **Complete Phase 1-2** (Week 1): Authentication and configuration management
2. **Implement Phase 3-4** (Week 2): API integration and technical analysis
3. **Build Phase 5-6** (Week 3): Async scanning and UI
4. **Finalize Phase 7** (Week 4): Email reporting and testing
5. **Production Deployment** (Week 5): Release builds and app store submission

## Support Resources

- **Flutter Documentation**: https://docs.flutter.dev/
- **SQLCipher Integration**: https://pub.dev/packages/sqflite_sqlcipher
- **Secure Storage**: https://pub.dev/packages/flutter_secure_storage
- **Email Service**: https://pub.dev/packages/mailer

**Emergency Contacts**: Development team leads for architecture questions and constitution compliance verification.