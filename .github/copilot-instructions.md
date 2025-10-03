# GitHub Copilot Instructions: Weekly Stock Scanner Mobile Application

## Project Overview

You are assisting with the development of a **Weekly Stock Scanner Mobile Application** built with Flutter/Dart. This is a cross-platform mobile app for investors to perform systematic technical analysis on stock watchlists and receive automated email reports.

## Constitutional Principles (MANDATORY)

All code suggestions and implementations MUST comply with these non-negotiable principles:

### I. Security-First (NON-NEGOTIABLE)
- **NO hardcoded credentials or API keys** - use secure environment storage only
- **Encrypt all personal data** (email addresses, watchlists) using SQLCipher and device keystore
- **HTTPS only** for all external API calls with certificate validation
- **Secure session management** with JWT tokens and proper timeout/logout
- **Input sanitization** for all user inputs to prevent injection attacks

### II. Simplicity-First Design
- **Prefer simple solutions** over complex architectures
- **Single responsibility** - each class/function should have one clear purpose
- **Minimal cognitive load** - code should be self-explanatory
- **No over-engineering** - implement only what the user story requires

### III. Clean Mobile Interface
- **Mobile-first design** - responsive across screen sizes and orientations
- **Intuitive navigation** between Configuration and Main screens
- **Clear status messages** and error feedback for users
- **Immediate input validation** with helpful error messages

### IV. Asynchronous Operations (MANDATORY)
- **ALL data fetching MUST be async** to prevent UI blocking
- **Progress indicators** for long-running operations
- **User can navigate away** from operations in progress
- **Graceful timeout handling** with retry mechanisms

### V. Test-First Development
- **Unit tests** for all calculation functions (EMA, MACD)
- **Integration tests** for data persistence and email delivery
- **Mock external services** for reliable testing
- **Test edge cases** including network failures and invalid data

## Architecture Guidelines

### Project Structure
```
lib/
├── config/          # App configuration and constants
├── data/           # Database models and repositories
├── services/       # Business logic (auth, scanner, email)
├── calculations/   # Technical analysis algorithms
├── screens/        # UI screens (Configuration, Main)
├── widgets/        # Reusable UI components
└── utils/          # Helper functions and utilities

test/
├── unit/           # Unit tests for calculations and services
├── widget/         # UI component tests
└── integration/    # End-to-end flow tests
```

### Key Dependencies
```yaml
dependencies:
  flutter_secure_storage: ^9.0.0    # Encrypted credential storage
  sqflite_sqlcipher: ^2.0.0         # Database with encryption
  http: ^1.1.0                      # API client for stock data
  mailer: ^6.0.1                    # SMTP email functionality
  
dev_dependencies:
  mockito: ^5.4.0                   # Mocking for tests
  flutter_test: ^3.0.0             # Testing framework
```

## Technical Analysis Requirements

### 200-Period EMA Calculation
```dart
// MUST use this exact formula
double calculateEMA200(List<double> prices) {
  const int periods = 200;
  final multiplier = 2.0 / (periods + 1);
  double ema = prices.first;
  
  for (int i = 1; i < prices.length; i++) {
    ema = (prices[i] * multiplier) + (ema * (1 - multiplier));
  }
  
  return ema;
}
```

### Custom MACD Parameters
- **Fast EMA**: 100 periods
- **Slow EMA**: 200 periods  
- **Signal EMA**: 50 periods
- **Histogram**: MACD Line - Signal Line

### Buy Signal Logic
```dart
bool evaluateBuySignal(double closePrice, double ema200, double macdHistogram) {
  return (closePrice > ema200) && (macdHistogram > 0);
}
```

## API Integration Requirements

### Alpha Vantage (Primary)
- **Endpoint**: `TIME_SERIES_WEEKLY`
- **Rate Limits**: 5 calls/minute, 500 calls/day (free tier)
- **Error Handling**: Implement exponential backoff retry

### Yahoo Finance (Fallback)
- **Use when**: Alpha Vantage rate limited or unavailable
- **Rate Limiting**: Conservative throttling (unofficial API)
- **Data Format**: Parse JSON response for OHLC data

### Rate Limiting Implementation
```dart
class ApiRateLimiter {
  static const int maxCallsPerMinute = 5;
  static const Duration rateLimitWindow = Duration(minutes: 1);
  
  // Implement queue-based rate limiting
  Future<void> waitForSlot() async {
    // Your implementation should respect rate limits
  }
}
```

## Data Model Guidelines

### Database Schema (SQLCipher)
```dart
// Use encrypted database for all persistent data
class DatabaseHelper {
  static const String _databaseName = 'stock_scanner.db';
  
  Future<Database> _initDatabase() async {
    String password = await _getEncryptionKey(); // From device keystore
    return await openDatabase(
      path,
      password: password,  // Enable SQLCipher encryption
      version: 1,
      onCreate: _createTables,
    );
  }
}
```

### Entity Relationships
- **User** (1:1) **Configuration** (1:n) **WatchlistItem**
- **Configuration** (1:n) **ScanResult** (1:1) **Report**

### Required Fields
- All entities MUST have `created_at` timestamps
- User PII (email) MUST be encrypted at field level
- Session tokens MUST use JWT with device binding

## UI/UX Requirements

### Configuration Screen
```dart
class ConfigurationScreen extends StatefulWidget {
  // MUST include:
  // - Text field for comma-separated tickers
  // - Email address input with validation
  // - "SAVE CONFIGURATION" button
  // - Navigation to Main Screen
  // - Pre-populate from saved configuration
}
```

### Main Screen
```dart
class MainScreen extends StatefulWidget {
  // MUST include:
  // - User ID display (from authentication)
  // - "RUN WEEKLY SCAN" button
  // - Progress indicator during scan
  // - Status message area
  // - Navigation to Configuration Screen
}
```

### Progress Indicators
```dart
// Use StreamBuilder for real-time progress updates
StreamBuilder<ScanProgress>(
  stream: scannerService.executeScan(configId),
  builder: (context, snapshot) {
    if (snapshot.hasData) {
      final progress = snapshot.data!;
      return LinearProgressIndicator(
        value: progress.percentComplete / 100.0,
      );
    }
    return CircularProgressIndicator();
  },
)
```

## Error Handling Patterns

### Network Errors
```dart
try {
  final response = await http.get(uri);
  return parseStockData(response.body);
} on SocketException {
  throw NetworkException('No internet connection');
} on TimeoutException {
  throw NetworkException('Request timeout');
} catch (e) {
  throw ApiException('Unexpected error: ${e.toString()}');
}
```

### User-Friendly Messages
- **Technical errors**: Show generic message, log detailed error
- **Network issues**: "Please check your internet connection"
- **Invalid data**: "Please verify your stock symbols and try again"
- **Rate limits**: "Too many requests. Please wait a moment and try again"

## Security Patterns

### Credential Storage
```dart
class SecureCredentialStorage {
  static const FlutterSecureStorage _storage = FlutterSecureStorage(
    aOptions: AndroidOptions(
      encryptedSharedPreferences: true,
    ),
    iOptions: IOSOptions(
      accessibility: IOSAccessibility.first_unlock_this_device,
    ),
  );
  
  Future<void> storeApiKey(String key) async {
    await _storage.write(key: 'api_key', value: key);
  }
}
```

### Data Encryption
```dart
// Always encrypt PII before database storage
class EncryptionService {
  Future<String> encryptEmail(String email) async {
    final key = await _getEncryptionKey();
    // Use AES encryption with device keystore
    return encryptAES(email, key);
  }
}
```

## Testing Requirements

### Unit Test Example
```dart
void main() {
  group('TechnicalIndicators', () {
    test('should calculate EMA200 correctly', () {
      final prices = [100.0, 102.0, 101.0, 103.0, 105.0];
      final ema = TechnicalIndicators.calculateEMA200(prices);
      expect(ema, closeTo(expectedValue, 0.01));
    });
    
    test('should detect buy signal when conditions met', () {
      final signal = TechnicalIndicators.evaluateBuySignal(105.0, 100.0, 0.5);
      expect(signal, isTrue);
    });
  });
}
```

### Mock Services
```dart
class MockMarketDataService extends Mock implements MarketDataService {}

void main() {
  late MockMarketDataService mockService;
  
  setUp(() {
    mockService = MockMarketDataService();
  });
  
  test('should handle API failures gracefully', () async {
    when(mockService.fetchStockData('INVALID'))
        .thenThrow(ApiException('Invalid symbol'));
    
    // Test error handling
  });
}
```

## Email Reporting Guidelines

### HTML Template Structure
```dart
String generateHTMLReport(ScanResults results) {
  return '''
    <!DOCTYPE html>
    <html>
    <head>
        <style>
            body { font-family: Arial, sans-serif; }
            .results-table { border-collapse: collapse; width: 100%; }
            th, td { border: 1px solid #ddd; padding: 8px; }
        </style>
    </head>
    <body>
        <h1>Weekly Stock Scanner Results</h1>
        ${_generateSummarySection(results)}
        ${_generateResultsTable(results)}
    </body>
    </html>
  ''';
}
```

### SMTP Configuration
```dart
final smtpServer = SmtpServer(
  'smtp.gmail.com',
  port: 587,
  ssl: false,
  tls: true,
  username: await _getDecryptedUsername(),
  password: await _getDecryptedPassword(),
);
```

## Performance Guidelines

### Memory Management
- **Stream processing** for large datasets
- **Dispose controllers** in widget lifecycle methods
- **Cache API responses** for 1 hour maximum
- **Limit concurrent operations** to prevent memory issues

### Background Processing
```dart
// Use Isolate for CPU-intensive calculations
Future<List<StockAnalysis>> processLargeWatchlist(List<String> tickers) async {
  return await compute(_calculateTechnicalAnalysis, tickers);
}
```

## Code Style Guidelines

### Naming Conventions
- **Classes**: `PascalCase` (e.g., `ScannerService`)
- **Methods**: `camelCase` (e.g., `executeScan`)
- **Constants**: `SCREAMING_SNAKE_CASE` (e.g., `MAX_WATCHLIST_SIZE`)
- **Files**: `snake_case` (e.g., `scanner_service.dart`)

### Documentation
```dart
/// Performs weekly technical analysis on a stock watchlist.
/// 
/// Takes a [configId] and returns a stream of [ScanProgress] updates.
/// Throws [UnauthorizedException] if session is invalid.
/// Throws [ConfigurationException] if config not found.
Stream<ScanProgress> executeScan(String configId) async* {
  // Implementation
}
```

## Common Pitfalls to Avoid

1. **Hardcoded API Keys**: Always use secure storage
2. **Blocking UI**: Use async/await for all network operations
3. **Unhandled Exceptions**: Wrap all API calls in try-catch
4. **Memory Leaks**: Dispose streams and controllers properly
5. **Insecure Storage**: Use SQLCipher and device keystore only
6. **Rate Limit Violations**: Implement proper throttling
7. **Plain Text Passwords**: Encrypt all credentials

## Clarified Requirements

Based on user clarifications:
- **Scale**: Configurable limits for watchlist size and performance
- **Data Source**: Alpha Vantage primary, Yahoo Finance fallback
- **Empty Results**: Always send email report, even if no stocks qualify
- **Performance**: Flexible timing with progress indicators (no hard targets)
- **Invalid Tickers**: Skip silently, process only valid symbols

Remember: Every code suggestion must align with these constitutional principles and technical requirements. When in doubt, prioritize security and simplicity over complexity.